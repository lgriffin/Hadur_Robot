#!/usr/bin/env python3
"""Posture read (pc-posture-read): which of the robots master scores under a line gets which posture.

    python3 tools/posture_read.py --check PC_APS_CHECK3_PER_ROBOT.tsv --ledger field-ledger.tsv \
        --trace LEADER_TRACE.tsv [LEADER_TRACE.tsv ...] --path PATH_COMPARE.per-robot.tsv [...] \
        --bins PATH_COMPARE.tsv [...] --shield ShieldListData.java --out OUT.tsv [--below 90] [--rail-share 0.3]

Reads existing tables only; no battle runs. The group is every opponent master scores under --below against on the APS
check. That table's control column is the released robot the check compared master with, and m_minus_c is master's
score less it, so master's score is their sum (on pc-aps-check3 the control is 3.25, mean 93.81, and master 94.26).
For each, from the leader trace (master c, BeepBoop bb, DrussGT dg, one row an opponent) it takes
score share and bullet damage taken by arm, from the path comparison the hit-rate gap of each leader to master split
into the part that is where we stand (wall and distance bins, 'place') and the part that is being hit less in the
same place ('in place'), and from the bin table each arm's share of bullets met within 60 px of a wall and from 450 px
or more (path_compare's bins cannot resolve 500; the anchor a line copies, so read it as a floor). The posture follows the rules of the plan, first match wins:

  SHIELD    the robot's name is on the shield list: the shield stays and the posture is its fall-back
  KEEP-OUT  the field ledger classes it close, unless --not-close names it (a long-range learner the ledger put in the close class)
  HOLD      master takes no more damage than either leader and scores no less than either
  RAIL      the better leader's gap is mostly place: the larger of its wall and distance position parts is at least --rail-share of its gap (a gap that is not a gain, the leader hit as often or more, reads as in place)
  TEMPO     otherwise (the leader's edge is stops, reversals, habit)

The better leader's damage edge (master's bullet damage a battle less the leader's) is also split over what makes
damage, from the bin table's shot-down row and wall bins: the bullets the enemy fires, the share of them not shot
down, the share of those that hit, and the damage a hit. The four parts (edge_fired, edge_shot_down, edge_hits,
edge_power) add up to the edge, and edge_lead names the largest where the leader takes less. A posture can move the
hit rate and, by range, the damage a hit; it cannot shoot bullets down or make the enemy fire fewer, so a RAIL or
TEMPO robot whose edge_lead is shot_down or fired is one for a shield or power line, and the summary counts them.
The fired part compares bullet totals, so it assumes both arms finished the same battles. The damage a hit is what
is left of the damage ratio, so it also carries the damage of the bullets path_compare leaves out (under its power
floor, or still in the air at a round's end).

A robot with no trace row is listed as NOTRACE and a robot with a trace row but no path row as NOPATH (posture from
damage alone: HOLD or TEMPO). The better leader is the one with the lower damage taken. Opponent names are matched
with spaces, dashes and underscores folded together.
"""
import argparse
import collections
import csv
import math
import re
import sys


def fold(name):
    return re.sub(r"[ _\-]", "", name or "")


def read_tsv(path):
    with open(path, newline="") as f:
        return list(csv.DictReader(f, delimiter="\t"))


def num(x, default=None):
    try:
        v = float(x)
    except (TypeError, ValueError):
        return default
    return v if math.isfinite(v) else default


def shield_names(path):
    """Names quoted on the shield list's lines (the part before any ' | ' or the whole string)."""
    out = set()
    if not path:
        return out
    for m in re.finditer(r'^\s*"([^"]+)"', open(path).read(), re.M):
        out.add(fold(m.group(1)))
        out.add(fold(m.group(1).rsplit(" ", 1)[0]))  # the list matches with or without the version
    return out


def is_shield(shield, name):
    return fold(name) in shield or fold(name.rsplit(" ", 1)[0]) in shield


def anchors(rows):
    """{fold(opp): {arm: (share within 60 px of wall, share from 500 px or more)}} from path_compare's bin table."""
    wall = collections.defaultdict(lambda: collections.defaultdict(lambda: [0, 0]))
    dist = collections.defaultdict(lambda: collections.defaultdict(lambda: [0, 0]))
    for r in rows:
        o, a, b = fold(r["opp"]), r["arm"], r["bin"]
        n = num(r["bullets"], 0)
        if r["feature"] == "wall":
            wall[(o, a)]["all"][0] += n
            if b in ("<30", "30-60"):
                wall[(o, a)]["near"][0] += n
        elif r["feature"] == "dist":
            dist[(o, a)]["all"][0] += n
            if b in ("450-550", ">=550"):  # path_compare's bins start at 450 and 550: 450 px is the finest cut it holds
                dist[(o, a)]["far"][0] += n
    out = collections.defaultdict(dict)
    for (o, a), d in wall.items():
        tot = d["all"][0]
        near = d["near"][0] / tot if tot else None
        dd = dist.get((o, a))
        far = dd["far"][0] / dd["all"][0] if dd and dd["all"][0] else None
        out[o][a] = (near, far)
    return out


def bullets(rows):
    """{fold(opp): {arm: [fired, shot down, met, hits]}} from path_compare's bin table: its 'shotdown' row counts every
    resolved bullet and those our own bullets shot down, and the wall bins hold the rest by hit or miss."""
    out = collections.defaultdict(lambda: collections.defaultdict(lambda: [0, 0, 0, 0]))
    for r in rows:
        v = out[fold(r["opp"])][r["arm"]]
        if r["feature"] == "shotdown":
            v[0] += num(r["bullets"], 0)
            v[1] += num(r["hits"], 0)
        elif r["feature"] == "wall":
            v[2] += num(r["bullets"], 0)
            v[3] += num(r["hits"], 0)
    return out


PARTS = ("fired", "shot_down", "hits", "power")


def edge_parts(dmg_c, dmg_best, c, best):
    """[fired, shot down, hits, power]: master's damage less the leader's, split by a logarithmic mean over
    bullets fired x share not shot down x hit rate x damage a hit, so the parts add up to the edge.

    c and best are bullets() rows. None when an arm has no bullets, no hit or no damage, or the damages are equal."""
    if not c or not best or dmg_c is None or dmg_best is None or dmg_c <= 0 or dmg_best <= 0 or dmg_c == dmg_best:
        return None
    if min(c[0], best[0], c[2], best[2], c[3], best[3]) <= 0 or c[1] >= c[0] or best[1] >= best[0]:
        return None
    logs = [math.log(c[0] / best[0]),
            math.log((1 - c[1] / c[0]) / (1 - best[1] / best[0])),
            math.log((c[3] / c[2]) / (best[3] / best[2]))]
    total = math.log(dmg_c / dmg_best)
    logs.append(total - sum(logs))
    weight = (dmg_c - dmg_best) / total
    return [weight * x for x in logs]


def classify(rec, shield, rail_share):
    if rec["shield"]:
        return "SHIELD"
    if rec["cls"] == "close" and not rec.get("not_close"):
        return "KEEP-OUT"
    if rec["dmg_c"] is None:
        return "NOTRACE"
    d = [x for x in (rec["dmg_bb"], rec["dmg_dg"]) if x is not None]
    s = [x for x in (rec["score_bb"], rec["score_dg"]) if x is not None]
    if d and s and rec["dmg_c"] <= min(d) and rec["score_c"] >= max(s):
        return "HOLD"
    if rec["gap_best"] is None:
        return "TEMPO" if d else "NOTRACE"
    if rec["place_share"] is not None and rec["place_share"] >= rail_share:
        return "RAIL"
    return "TEMPO"


def build(args):
    check = {fold(r["opponent"]): r for r in read_tsv(args.check)}
    ledger = {fold(r["name"]): r for r in read_tsv(args.ledger)}
    shield = shield_names(args.shield)
    not_close = set()
    if args.not_close:
        for l in open(args.not_close):
            if l.strip() and not l.startswith("#"):
                not_close.add(fold(l.split("|")[0].strip()))
    trace = {}
    for p in args.trace:
        for r in read_tsv(p):
            trace[fold(r["opp"])] = r
    path = collections.defaultdict(dict)
    for p in args.path:
        for r in read_tsv(p):
            path[fold(r["opp"])].setdefault(r["arm"], r)  # the first file to name a robot and arm wins
    anc, shots = {}, {}
    for p in args.bins:
        bin_rows = read_tsv(p)
        for o, d in anchors(bin_rows).items():
            for arm, v in d.items():
                anc.setdefault(o, {}).setdefault(arm, v)  # first file wins, as for the path rows
        for o, d in bullets(bin_rows).items():
            for arm, v in d.items():
                shots.setdefault(o, {}).setdefault(arm, v)
    out = []
    for key, r in check.items():
        control, lift = num(r["control"]), num(r.get("m_minus_c"))
        if control is None or lift is None:
            continue  # the check has no master score for it
        c = control + lift  # master's score: the control column is the released robot master was checked against
        if c >= args.below:
            continue
        t = trace.get(key)
        rec = {"opp": r["opponent"], "score_check": c, "cls": (ledger.get(key) or {}).get("cls", ""),
               "shield": is_shield(shield, r["opponent"]), "not_close": fold(r["opponent"]) in not_close, "dmg_c": None, "score_c": None, "dmg_bb": None, "dmg_dg": None,
               "score_bb": None, "score_dg": None, "best": "", "gap_best": None, "place_share": None, "path": "",
               "place_part": None, "wall_c": None, "wall_best": None, "far450_c": None, "far450_best": None,
               "edge": None, "edge_fired": None, "edge_shot_down": None, "edge_hits": None, "edge_power": None,
               "edge_lead": ""}
        if t:
            for arm in ("c", "bb", "dg"):
                rec["dmg_" + arm] = num(t.get("dmg_taken_" + arm))
                rec["score_" + arm] = num(t.get("score_" + arm))
            d = {a: rec["dmg_" + a] for a in ("bb", "dg") if rec["dmg_" + a] is not None}
            if d:
                rec["best"] = min(d, key=d.get)
            if rec["best"] and rec["dmg_c"] is not None:
                rec["edge"] = rec["dmg_c"] - d[rec["best"]]
                parts = edge_parts(rec["dmg_c"], d[rec["best"]], shots.get(key, {}).get("c"),
                                   shots.get(key, {}).get(rec["best"]))
                if parts:
                    for name, part in zip(PARTS, parts):
                        rec["edge_" + name] = part
                    if rec["edge"] > 0:
                        rec["edge_lead"] = PARTS[parts.index(max(parts))]
            pr = path.get(key, {}).get(rec["best"]) if rec["best"] else None
            if pr:
                gap = num(pr["gap"])
                place = min(num(pr["wall_pos"], 0.0), num(pr["dist_pos"], 0.0))  # gap is leader less master: a gain is negative
                rec["gap_best"] = gap
                rec["place_part"] = place
                if gap and gap < 0:
                    rec["place_share"] = place / gap
                elif gap and gap > 0:
                    rec["place_share"] = 0.0
            a = anc.get(key, {})
            if "c" in a:
                rec["wall_c"], rec["far450_c"] = a["c"]
            if rec["best"] in a:
                rec["wall_best"], rec["far450_best"] = a[rec["best"]]
        rec["path"] = "ok" if rec["gap_best"] is not None else ("none" if rec["best"] else "")
        rec["posture"] = classify(rec, shield, args.rail_share)
        out.append(rec)
    return out


COLS = ["opp", "posture", "cls", "score_check", "score_c", "score_bb", "score_dg", "dmg_c", "dmg_bb", "dmg_dg",
        "best", "gap_best", "place_part", "place_share", "path", "wall_c", "wall_best", "far450_c", "far450_best",
        "edge", "edge_fired", "edge_shot_down", "edge_hits", "edge_power", "edge_lead"]


def fmt(v):
    if v is None:
        return ""
    if isinstance(v, float):
        return "%.3f" % v
    return str(v)


def main(argv=None):
    ap = argparse.ArgumentParser(description=__doc__, formatter_class=argparse.RawDescriptionHelpFormatter)
    ap.add_argument("--check", required=True)
    ap.add_argument("--ledger", required=True)
    ap.add_argument("--trace", nargs="+", required=True)
    ap.add_argument("--path", nargs="+", required=True)
    ap.add_argument("--bins", nargs="*", default=[])
    ap.add_argument("--shield")
    ap.add_argument("--not-close", help="file of opponent names (name | reason) the ledger classes close that are not")
    ap.add_argument("--out", required=True)
    ap.add_argument("--below", type=float, default=90.0)
    ap.add_argument("--rail-share", type=float, default=0.3)
    args = ap.parse_args(argv)
    rows = build(args)
    order = {"RAIL": 0, "TEMPO": 1, "KEEP-OUT": 2, "SHIELD": 3, "HOLD": 4, "NOTRACE": 5}
    rows.sort(key=lambda r: (order.get(r["posture"], 9), r["score_check"]))
    with open(args.out, "w", newline="") as f:
        w = csv.writer(f, delimiter="\t", lineterminator="\n")
        w.writerow(COLS)
        for r in rows:
            w.writerow([fmt(r[c]) for c in COLS])
    count = collections.Counter(r["posture"] for r in rows)
    print("robots under %g: %d" % (args.below, len(rows)))
    nopath = sum(1 for r in rows if r["path"] == "none")
    if nopath:
        print("  %d traced robots have no path row for their better leader (posture from damage alone)" % nopath)
    for k in order:
        if count.get(k):
            print("  %-9s %d" % (k, count[k]))
    split = [r for r in rows if r["edge_lead"]]
    total = sum(r["edge"] for r in split)
    if split and total > 0:
        print("the better leader's damage edge on the %d robots where it takes less and the edge splits: %.0f a battle"
              % (len(split), total))
        print("  " + ", ".join("%s %.0f%%" % (name.replace("_", " "), 100 * sum(r["edge_" + name] for r in split) / total)
                               for name in PARTS))
        off = sum(1 for r in split if r["posture"] in ("RAIL", "TEMPO") and r["edge_lead"] in ("fired", "shot_down"))
        print("  %d RAIL or TEMPO robots have an edge led by bullets shot down or fired, which no posture gives" % off)
    return 0


if __name__ == "__main__":
    sys.exit(main())
