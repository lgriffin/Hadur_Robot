#!/usr/bin/env python3
"""Posture read (BENCH-369): on each hard opponent, which reference takes less bullet damage than master, what that
edge is made of, and the posture that follows.

  python3 tools/posture_read.py --field FIELD.tsv --ledger LEDGER.tsv --chargers PANEL.txt
      --source LABEL TRACE.tsv PROFILE.tsv PATH.tsv [--source ...] [--speed SPEED.tsv ...]
      --out OUT.tsv [--md OUT.md] [--under 90] [--control c] [--refs bb dg] [--rounds 35] [--seeds 4]
      [--reference-robots NAME ...] [--place-share 0.5] [--title TITLE]

It reads tables only, no truth log and no battle:
  FIELD    master's score on every opponent (pc-aps-check3-per-robot.tsv: opponent, control, m_minus_c; master is their
           sum). The read covers the opponents master scores under --under against.
  LEDGER   field-ledger.tsv: each robot's class (close, mid, low) and status (shield, lever, surfkey, untouched).
  PANEL    the charger panel (panel-antiram.txt, name | tag | jar).
  a source is one traced bench run, as three tables of the control and the references on the same opponents:
    TRACE    tools/leader_trace.py: bullet damage taken a battle and the hit rate on each arm;
    PROFILE  tools/bb_profile.py: mean distance, the share of ticks within 100 px of a wall, mean speed, battles read;
    PATH     tools/path_compare.py's bins table (OUT.tsv; OUT.per-robot.tsv is read from beside it): bullets and hits by
             wall and distance bin, bullets fired and shot down, and the hit-rate gap split by where the arm stood.
  A robot in several sources is read from the last one that has it, so a fresh scan given after the tables on record
  replaces them for the robots it fought.
  SPEED    tools/speed_profile.py --per-robot tables (stops and reversals a flight); optional, later files win.

For every robot the reference that takes the least bullet damage a round is its exemplar, and the edge is master's
damage a round less the exemplar's. Damage a round is four things multiplied: the bullets the enemy fires a round, the
share of them that reach us (the rest are shot down), the share of those that hit, and the damage a hit. The edge is
split over the four (a logarithmic-mean split, so the parts add up to the edge):
  fired   the enemy fires fewer bullets at the exemplar: its rounds end sooner or it starves the enemy
  shield  the exemplar shoots more of them down
  hits    the exemplar is hit less often: split again by path_compare into place (it stood in other wall or distance
          bins, the larger of the two position effects) and in place (hit less in the same bins)
  power   the hits on the exemplar do less damage: the enemy fires weaker bullets at it
The posture, by the first rule that applies:
  reference the robot is a reference itself, and is not read against itself
  unread    no source has it for the control and a reference, or its edge cannot be split
  hold      master takes no more damage a round than either reference: today's line stays
  KEEP-OUT  the ledger classes it close, or it is on the charger panel
  SHIELD    the largest part of the edge is bullets shot down: a shield line gives that, no posture does
  FIRE      the largest part is bullets fired: a power line gives that, no posture does
            (where an arm has no hit to split the edge by, SHIELD when under half as many of the exemplar's bullets
            reach it as master's, FIRE when the enemy fires under half as many at it, else by the hit-rate gap)
  RAIL      the largest part is hits and at least --place-share of the hit-rate gap is where the exemplar stood, or the
            largest part is power (range lowers the power that reaches it)
  TEMPO     the largest part is hits and they come in the same place
A robot whose ledger status is shield keeps its shield line; its posture is the fall-back when the shield bails.

OUT.tsv has one row a robot. OUT.md counts the postures with the damage edge each holds and its four parts, and gives
each posture's anchors: the medians, over its robots, of where the exemplar stood and how it moved beside master's.
"""
import argparse
import collections
import csv
import math
import os
import re
import statistics
import sys

PARTS = ("fired", "shield", "hits", "power")
COLUMNS = ["opp", "master", "cls", "status", "source", "battles", "dmg_c", "ref", "dmg_ref", "edge",
           "fired", "shield", "hits", "power", "shots_c", "shots_ref", "reach_c", "reach_ref",
           "hit_c", "hit_ref", "gap", "place", "in_place", "place_feature",
           "dist_c", "dist_ref", "far_c", "far_ref", "wall30_c", "wall30_ref", "near100_c", "near100_ref",
           "speed_c", "speed_ref", "revs_c", "revs_ref", "stopped_c", "stopped_ref", "posture", "why"]
ORDER = ["RAIL", "TEMPO", "KEEP-OUT", "SHIELD", "FIRE", "hold", "unread", "reference"]
ANCHORS = [("dist", "Range, px", 0), ("far", "Bullets met from 450 px or more", 2),
           ("wall30", "Bullets met inside 30 px of a wall", 2), ("near100", "Ticks within 100 px of a wall", 2),
           ("speed", "Mean speed, px a tick", 2), ("revs", "Reversals a flight", 2),
           ("stopped", "Flight ticks stopped", 2)]


def slug(name):
    """A robot's name as the bench writes it into a battle folder's name (Opponent.slug())."""
    return re.sub(r"[^A-Za-z0-9.]+", "_", name.strip())


def num(text):
    try:
        return float(text)
    except (TypeError, ValueError):
        return float("nan")


def known(*values):
    return all(v == v for v in values)


def table(path):
    with open(path, encoding="utf-8", newline="") as f:
        return list(csv.DictReader(f, delimiter="\t"))


def read_field(path, under):
    """{slug: (name, master's score)} of the opponents master scores under the bar against."""
    out = {}
    for r in table(path):
        score = num(r.get("score")) if "score" in r else num(r.get("control")) + num(r.get("m_minus_c"))
        if known(score) and score < under:
            out[slug(r["opponent"])] = (r["opponent"], score)
    return out


def read_panel(path):
    with open(path, encoding="utf-8") as f:
        return {slug(line.split("|")[0]) for line in f if "|" in line and not line.startswith("#")}


def read_source(label, trace, profile, path):
    """One traced run: {"label", "trace": {opp: row}, "profile": {opp: row}, "bins": {(opp, arm): {feature: {bin:
    (bullets, hits)}}}, "split": {(opp, arm): row}}."""
    bins = collections.defaultdict(lambda: collections.defaultdict(dict))
    for r in table(path):
        bins[(slug(r["opp"]), r["arm"])][r["feature"]][r["bin"]] = (int(r["bullets"]), int(r["hits"]))
    split = {(slug(r["opp"]), r["arm"]): r for r in table(os.path.splitext(path)[0] + ".per-robot.tsv")}
    return {"label": label, "trace": {slug(r["opp"]): r for r in table(trace)},
            "profile": {slug(r["opp"]): r for r in table(profile)}, "bins": bins, "split": split}


def read_speed(paths):
    out = {}
    for path in paths:
        for r in table(path):
            out[(slug(r["opp"]), r["arm"])] = r
    return out


def exposure(source, opp, arm, battles, rounds):
    """(bullets the enemy fires at the arm a round, the share of them not shot down), NaN without the bullets."""
    down = source["bins"].get((opp, arm), {}).get("shotdown", {}).get("all")
    if not down or not down[0] or not battles:
        return float("nan"), float("nan")
    return down[0] / (battles * rounds), 1.0 - down[1] / down[0]


def factors(source, opp, arm, damage, battles, rounds):
    """(bullets fired a round, share that reach us, hit rate, damage a hit) of one arm, or None without the bullets."""
    fired, reach = exposure(source, opp, arm, battles, rounds)
    wall = source["bins"].get((opp, arm), {}).get("wall", {})
    met = sum(n for n, _ in wall.values())
    hits = sum(h for _, h in wall.values())
    if not known(fired) or not reach > 0 or not met or not hits or not damage > 0:
        return None
    rate = hits / met
    return fired, reach, rate, damage / (fired * reach * rate)


def split_edge(control, exemplar, damage_c, damage_ref):
    """The edge's four parts (fired, shield, hits, power), damage a round, adding up to damage_c - damage_ref."""
    if control is None or exemplar is None or damage_c == damage_ref:
        return None
    weight = (damage_c - damage_ref) / math.log(damage_c / damage_ref)
    return [weight * math.log(control[i] / exemplar[i]) for i in range(4)]


def share(feature, labels):
    """The share of an arm's bullets met in the named bins of a feature, or NaN without bullets."""
    total = sum(n for n, _ in feature.values())
    return sum(feature.get(b, (0, 0))[0] for b in labels) / total if total else float("nan")


def read_robot(opp, sources, speed, a):
    """The row of one robot as a dict of the COLUMNS it could fill (no posture yet), or None when no source has it."""
    control, refs = a.control, a.refs
    for source in reversed(sources):
        t = source["trace"].get(opp)
        if t is None or not known(num(t.get("dmg_taken_" + control))):
            continue
        damage = {arm: num(t.get("dmg_taken_" + arm)) / a.rounds for arm in [control] + refs}
        led = [arm for arm in refs if known(damage[arm])]
        if not led:
            continue
        ref = min(led, key=lambda arm: damage[arm])
        p = source["profile"].get(opp, {})
        battles = int(num(p.get("battles"))) if known(num(p.get("battles"))) else a.seeds
        row = {"source": source["label"], "battles": battles, "dmg_c": damage[control], "ref": ref,
               "dmg_ref": damage[ref], "edge": damage[control] - damage[ref],
               "hit_c": num(t.get("hit_pct_" + control)), "hit_ref": num(t.get("hit_pct_" + ref)),
               "revs_c": num(t.get("revs_per_flight_" + control)), "revs_ref": num(t.get("revs_per_flight_" + ref))}
        parts = split_edge(factors(source, opp, control, damage[control], battles, a.rounds),
                           factors(source, opp, ref, damage[ref], battles, a.rounds), damage[control], damage[ref])
        for i, name in enumerate(PARTS):
            row[name] = parts[i] if parts else float("nan")
        s = source["split"].get((opp, ref))
        if s is not None and known(num(s.get("gap"))):
            row["gap"] = num(s["gap"])
            effects = [(num(s.get(f + "_pos")), f) for f in ("wall", "dist") if known(num(s.get(f + "_pos")))]
            if effects:
                row["place"], row["place_feature"] = min(effects)
                row["in_place"] = row["gap"] - row["place"]
        for arm, tag in ((control, "c"), (ref, "ref")):
            feature = source["bins"].get((opp, arm), {})
            row["shots_" + tag], row["reach_" + tag] = exposure(source, opp, arm, battles, a.rounds)
            row["far_" + tag] = share(feature.get("dist", {}), ("450-550", ">=550"))
            row["wall30_" + tag] = share(feature.get("wall", {}), ("<30",))
            for column in ("dist", "near100", "speed"):
                row[column + "_" + tag] = num(p.get(column + "_" + arm))
            row["stopped_" + tag] = num(speed.get((opp, arm), {}).get("stopped"))
        return row
    return None


def posture(row, cls, charger, place_share):
    """(posture, why) of a read robot, by the first rule that applies."""
    if not row["edge"] > 0:
        return "hold", "master takes no more damage a round than either reference"
    if cls == "close" or charger:
        return "KEEP-OUT", "on the charger panel" if charger else "close class"
    parts = [row.get(name, float("nan")) for name in PARTS]
    gap, place = row.get("gap", float("nan")), row.get("place", float("nan"))
    if known(*parts):
        largest = PARTS[max(range(4), key=lambda i: parts[i])]
    elif row.get("reach_ref", float("nan")) < 0.5 * row.get("reach_c", float("nan")):
        largest = "shield"  # the split needs a hit on both arms; an exemplar that shoots nearly all down has none
    elif row.get("shots_ref", float("nan")) < 0.5 * row.get("shots_c", float("nan")):
        largest = "fired"
    elif known(gap) and gap < 0:
        largest = "hits"
    else:
        return "unread", "no bullets to split the edge by"
    if largest == "shield":
        return "SHIELD", "the exemplar shoots the bullets down"
    if largest == "fired":
        return "FIRE", "the enemy fires fewer bullets at the exemplar"
    if largest == "power":
        return "RAIL", "the hits on the exemplar are weaker"
    if known(gap, place) and gap < 0 and place <= place_share * gap:
        return "RAIL", "hit less by where it stands (%s)" % row.get("place_feature", "")
    return "TEMPO", "hit less in the same place"


def rows(field, ledger, chargers, sources, speed, a):
    references = {slug(name) for name in a.reference_robots}
    out = []
    for opp in sorted(field, key=lambda o: field[o][1]):
        name, score = field[opp]
        entry = ledger.get(opp, {})
        row = {"opp": name, "master": score, "cls": entry.get("cls", ""), "status": entry.get("status", "")}
        if opp in references:
            row.update(posture="reference", why="a reference is not read against itself")
        else:
            read = read_robot(opp, sources, speed, a)
            if read is None:
                row.update(posture="unread", why="no source has it")
            else:
                row.update(read)
                row["posture"], row["why"] = posture(row, row["cls"], opp in chargers, a.place_share)
        out.append(row)
    return out


def cell(row, column):
    value = row.get(column, "")
    if isinstance(value, float):
        if value != value:
            return ""
        return "%.1f" % value if column in ("master", "dist_c", "dist_ref") else "%.3f" % value
    return str(value)


def write_tsv(path, table_rows):
    with open(path, "w", encoding="utf-8", newline="") as f:
        w = csv.writer(f, delimiter="\t", lineterminator="\n")
        w.writerow(COLUMNS)
        for row in table_rows:
            w.writerow([cell(row, c) for c in COLUMNS])


def median(values, places):
    values = [v for v in values if isinstance(v, float) and v == v]
    return ("%." + str(places) + "f") % statistics.median(values) if values else "-"


def render(title, table_rows, a):
    by = collections.defaultdict(list)
    for row in table_rows:
        by[row["posture"]].append(row)
    labels = collections.Counter(row["source"] for row in table_rows if row.get("source"))
    lines = ["# " + title, "",
             "%d opponents master scores under %g against. Read from: %s. A row is read from the last source that has it."
             % (len(table_rows), a.under, ", ".join("%s %d" % kv for kv in sorted(labels.items())) or "no source"), "",
             "Damage is bullet damage taken a round. The exemplar is the reference that takes the least, and the edge is "
             "master's damage less the exemplar's, split into the bullets the enemy fires, the bullets shot down, the "
             "hit rate and the damage a hit.", "",
             "| Posture | Robots | Shield line | Edge a round, summed | Fired | Shot down | Hit rate | Damage a hit |",
             "|---|---:|---:|---:|---:|---:|---:|---:|"]
    for name in ORDER:
        group = by.get(name, [])
        if not group:
            continue
        edged = [r for r in group if isinstance(r.get("edge"), float)]
        split = [r for r in edged if known(*[r.get(p, float("nan")) for p in PARTS])]
        cells = ["%+.1f" % sum(r[p] for r in split) if split else "-" for p in PARTS]
        lines.append("| %s | %d | %d | %s | %s |" % (
            name, len(group), sum(1 for r in group if r.get("status") == "shield"),
            "%+.1f" % sum(r["edge"] for r in edged) if edged else "-", " | ".join(cells)))
    lines += ["", "The four parts are summed over the robots whose edge could be split, so they can fall short of the "
              "edge column. Shield line counts the robots whose ledger status is shield: they keep that line, and the "
              "posture is the fall-back when the shield bails.", "", "## Anchors", "",
              "Medians over each posture's robots: master, then the exemplar.", "",
              "| Posture | Robots | " + " | ".join(label for _, label, _ in ANCHORS) + " |",
              "|---|---:|" + "---:|" * len(ANCHORS)]
    for name in ("RAIL", "TEMPO", "KEEP-OUT"):
        group = by.get(name, [])
        if not group:
            continue
        cells = ["%s, %s" % (median([r.get(key + "_c") for r in group], places),
                             median([r.get(key + "_ref") for r in group], places)) for key, _, places in ANCHORS]
        lines.append("| %s | %d | %s |" % (name, len(group), " | ".join(cells)))
    short = [r for r in table_rows if isinstance(r.get("battles"), int) and r["battles"] < a.seeds]
    notes = []
    for why in sorted({r["why"] for r in by.get("unread", [])}):
        notes.append("Not read (%s): %s." % (why, ", ".join(r["opp"] for r in by["unread"] if r["why"] == why)))
    if by.get("reference"):
        notes.append("References, not read against themselves: " + ", ".join(r["opp"] for r in by["reference"]) + ".")
    if short:
        notes.append("Read from fewer than %d battles an arm: %s." % (
            a.seeds, ", ".join("%s (%d)" % (r["opp"], r["battles"]) for r in short)))
    if not any(known(r.get("stopped_c", float("nan"))) for r in table_rows if isinstance(r.get("stopped_c"), float)):
        notes.append("No speed table was given, so the stopped column is empty.")
    if notes:
        lines += ["", "## Notes", ""] + ["- " + n for n in notes]
    lines += ["", "## The rule", "",
              "By the first that applies: a reference robot is not read; hold where master takes no more damage a round "
              "than either reference; KEEP-OUT where the ledger classes the robot close or it is on the charger panel; "
              "then by the largest part of the edge: SHIELD for bullets shot down, FIRE for bullets fired, RAIL for the "
              "damage a hit, and for the hit rate RAIL where at least %g of the hit-rate gap is where the exemplar stood "
              "(the larger of path_compare's wall and distance position effects) and TEMPO where it is not."
              % a.place_share]
    return "\n".join(lines) + "\n"


def parse(argv=None):
    p = argparse.ArgumentParser(description=__doc__.splitlines()[0])
    p.add_argument("--field", required=True)
    p.add_argument("--ledger", required=True)
    p.add_argument("--chargers", required=True)
    p.add_argument("--source", nargs=4, action="append", required=True, metavar=("LABEL", "TRACE", "PROFILE", "PATH"))
    p.add_argument("--speed", action="append", default=[])
    p.add_argument("--out", required=True)
    p.add_argument("--md")
    p.add_argument("--under", type=float, default=90.0)
    p.add_argument("--control", default="c")
    p.add_argument("--refs", nargs="+", default=["bb", "dg"])
    p.add_argument("--rounds", type=int, default=35)
    p.add_argument("--seeds", type=int, default=4)
    p.add_argument("--reference-robots", nargs="*", default=["kc.mega.BeepBoop 2.0", "jk.mega.DrussGT 3.1.20"])
    p.add_argument("--place-share", type=float, default=0.5)
    p.add_argument("--title", default="Posture read: master against the references on its hard opponents")
    return p.parse_args(argv)


def main(argv=None):
    a = parse(argv)
    field = read_field(a.field, a.under)
    ledger = {slug(r["name"]): r for r in table(a.ledger)}
    sources = [read_source(*spec) for spec in a.source]
    table_rows = rows(field, ledger, read_panel(a.chargers), sources, read_speed(a.speed), a)
    write_tsv(a.out, table_rows)
    if a.md:
        with open(a.md, "w", encoding="utf-8") as f:
            f.write(render(a.title, table_rows, a))
    counts = collections.Counter(r["posture"] for r in table_rows)
    print("posture_read: %d robots: %s" % (len(table_rows), ", ".join("%s %d" % (k, counts[k]) for k in ORDER if counts[k])))
    return 0


if __name__ == "__main__":
    sys.exit(main())
