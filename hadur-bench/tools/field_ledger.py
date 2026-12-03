#!/usr/bin/env python3
"""The 1v1 field ledger: one row per robot, joining what three sources say about it.

- the name ledger (tools/name_ledger.py: Hadur's live score and eight rivals' against every shared robot);
- a whole-field trace read against BeepBoop (data/tools/learn_trace.py's per-opponent table: the hit rate and
  damage a round on Hadur and on BeepBoop, and the rank band);
- what master ships for the robot (ShieldListData.java: the shield list; ShieldTableData.java: every per-robot table).

Each robot gets a class from the trace (close: its bullets hit Hadur 10% of the time or more; mid: 5 to 10%; low:
under 5%), a status (shield, lever, surfkey, untouched) and one route by its gap to BeepBoop and its class:

  R1 rebuild    BeepBoop leads by 10 points or more: worked one robot at a time
  R5 hold       the gap is under 0.5 or Hadur leads: the guard set, no route may lose here
  R2 chaser     close class            R3 keys   mid class            R4 portfolio   low class or no trace row

Rows are sorted by the gap to BeepBoop, largest first. aps_bb is the gap over the robots in the ledger.
Refresh it after each release, once name-ledger.tsv is rebuilt from the new live pages. The scores and the status
then follow the release, but the class, band, hit rates and damage are whatever --trace measured: give it a trace
read of the released build (a pc-learn-trace run) or the classes stay those of the build the old trace fought with.
The command that built the file in the repo (Hadur 3.21, traced 2026-11-10):

  python3 tools/field_ledger.py --names name-ledger.tsv \\
      --trace ../docs/bench/local/2026-11-10_learn-trace-field-read.md \\
      --tables ../hadur-robot/src/main/java/hadur117/ShieldTableData.java \\
      --shield ../hadur-robot/src/main/java/hadur117/ShieldListData.java --out field-ledger.tsv

The config column says where the config-lines plan stands for each robot: a banked line, 'screened-none <card>'
(from --screened), 'at-ceiling' (Hadur scores 99 or more) or 'not-screened'. To refresh only that column:

  python3 tools/field_ledger.py --annotate field-ledger.tsv --tables ... --shield ... [--screened screened.tsv]

Standard library only.
"""
import argparse
import csv
import re
import sys
from collections import Counter, defaultdict

RIVALS = ("bb", "ds", "sg", "sr", "ns", "dm", "jh", "og")
COLUMNS = ["name", "route", "status", "levers", "cls", "band", "battles", "hadur", "bb", "best", "best_rival", "median8",
           "gap_bb", "gap_best", "gap_median", "aps_bb", "hit_us", "hit_bb", "dmg_us", "dmg_bb", "config"]
CEILING = 99.0


def tables(tables_java, shield_java):
    """{table name: [the quoted strings of its method]}; the shield list as table 'shield'."""
    out = {}
    src = open(tables_java, encoding="utf-8").read()
    for m in re.finditer(r"static String\[\] (\w+)\(\) \{(.*?)\n    \}", src, re.S):
        out[m.group(1)] = re.findall(r'"([^"]+)"', m.group(2))
    shield = open(shield_java, encoding="utf-8").read().split("static String[] lines()", 1)
    out["shield"] = re.findall(r'"([^"]+)"', shield[1]) if len(shield) > 1 else []
    return out


def robot_in(line, names):
    """The ledger robot a table line names: a line is 'name version', with values before it (surf keys) or after."""
    t = line.split()
    for k in (2, 3, 1):
        for cand in (" ".join(t[-k:]), " ".join(t[:k])):
            if cand in names:
                return cand
    return None


def trace(path):
    """{opponent slug: band, hit rate and damage a round on Hadur (c) and on BeepBoop (bb)} from the per-opponent table."""
    out, inside = {}, False
    for line in open(path, encoding="utf-8"):
        if line.startswith("## Per opponent"):
            inside = True
            continue
        if inside and line.startswith("## "):
            break
        if inside and line.startswith("| ") and not line.startswith("| opponent"):
            f = [x.strip() for x in line.strip().strip("|").split("|")]
            try:
                out[f[0]] = {"band": int(f[1]), "hit_us": float(f[3]), "hit_bb": float(f[4]),
                             "dmg_us": float(f[8]), "dmg_bb": float(f[9])}
            except (ValueError, IndexError):
                pass
    return out


def slug(name):
    """'a.B c 1.0' -> 'a.B_c_1.0', as the bench names a robot's folder."""
    return re.sub(r"[^A-Za-z0-9.]+", "_", name)


def status(shield, levers):
    if shield:
        return "shield"
    if any(x != "surfKeys" for x in levers):
        return "lever"
    return "surfkey" if levers else "untouched"


def route(gap, cls):
    if gap >= 10:
        return "R1 rebuild"
    if gap < 0.5:
        return "R5 hold"
    return {"close": "R2 chaser", "mid": "R3 keys"}.get(cls, "R4 portfolio")


def base_name(name):
    """A robot's name without its version, as the runtime keys a config line (a name holds no space)."""
    return name.split(" ", 1)[0]


def config_state(name, hadur, lines, screened):
    """The config-lines column (docs/plan-config-lines.md): the banked line, or 'screened-none <card>' when a card
    found no knob that holds, 'at-ceiling' for a robot Hadur already scores 99 or more against, else 'not-screened'.
    A banked line wins over everything, then the ceiling; cards are keyed by name without version, as lines are."""
    banked = lines.get(base_name(name))
    if banked:
        return "banked " + "; ".join(banked)
    if hadur >= CEILING:
        return "at-ceiling"
    card = screened.get(base_name(name))
    return "screened-none " + card if card else "not-screened"


def config_lines(tables_java, shield_java):
    """{robot: [its config: lines]} from ShieldTableData.configs()."""
    names_by_line = {}
    for line in tables(tables_java, shield_java).get("configs", []):
        if " " not in line:
            continue
        settings, robot = line.split(" ", 1)
        names_by_line.setdefault(base_name(robot), []).append(settings)
    return names_by_line


def read_screened(path):
    """{robot: card} from a two-column TSV (name, card); empty when no file is given."""
    if not path:
        return {}
    return {base_name(r[0]): r[1] for r in csv.reader(open(path, encoding="utf-8"), delimiter="\t") if len(r) >= 2}


def kept_cards(ledger_tsv):
    """{robot: card} for the 'screened-none <card>' values an existing ledger already records (empty if it has none)."""
    try:
        rows = list(csv.DictReader(open(ledger_tsv, encoding="utf-8"), delimiter="\t"))
    except OSError:
        return {}
    return {base_name(r["name"]): r["config"].split(" ", 1)[1] for r in rows if r.get("config", "").startswith("screened-none ")}


def annotate(ledger_tsv, tables_java, shield_java, screened=None, out=None):
    """Add or refresh the config column of an existing ledger without touching its other columns.
    A recorded 'screened-none <card>' stays unless the screened file names the robot again or a line is banked."""
    rows = list(csv.DictReader(open(ledger_tsv, encoding="utf-8"), delimiter="\t"))
    lines = config_lines(tables_java, shield_java)
    kept = kept_cards(ledger_tsv)
    for r in rows:
        r["config"] = config_state(r["name"], float(r["hadur"]), lines, {**kept, **(screened or {})})
    cols = [c for c in COLUMNS if c != "config"] + ["config"]
    with open(out or ledger_tsv, "w", newline="", encoding="utf-8") as f:
        w = csv.DictWriter(f, fieldnames=cols, delimiter="\t", lineterminator="\n")
        w.writeheader()
        w.writerows(rows)
    return rows


def build(names_tsv, trace_md, tables_java, shield_java, min_cover=0.5, screened=None):
    led = list(csv.DictReader(open(names_tsv, encoding="utf-8"), delimiter="\t"))
    names = {r["name"] for r in led}
    carried = defaultdict(list)
    for table, lines in tables(tables_java, shield_java).items():
        for line in lines:
            n = robot_in(line, names)
            if n:
                carried[n].append(table)
    tr = trace(trace_md)
    cfg = config_lines(tables_java, shield_java)
    found = sum(1 for r in led if slug(r["name"]) in tr)
    if found < min_cover * len(led):
        sys.exit("field_ledger.py: %s has a trace row for %d of %d robots (under %.0f%%): not a per-opponent trace "
                 "read of this field, so no ledger is written" % (trace_md, found, len(led), 100 * min_cover))
    rows = []
    for r in led:
        name = r["name"]
        t = tr.get(slug(name))
        hadur, bb, best = float(r["hadur"]), float(r["bb"]), float(r["best"])
        ranked = sorted((float(r[k]) for k in RIVALS), reverse=True)
        median = (ranked[3] + ranked[4]) / 2
        has = carried.get(name, [])
        cls = "-"
        if t:
            cls = "close" if t["hit_us"] >= 0.10 else "mid" if t["hit_us"] >= 0.05 else "low"
        gap = round(bb - hadur, 1)
        rows.append({
            "name": name, "route": route(gap, cls), "status": status("shield" in has, [x for x in has if x != "shield"]),
            "levers": ",".join(x for x in has if x != "shield"), "cls": cls, "band": t["band"] if t else "",
            "battles": int(r["battles"]), "hadur": hadur, "bb": bb, "best": best, "best_rival": r["best_rival"],
            "median8": round(median, 1), "gap_bb": gap, "gap_best": round(best - hadur, 1),
            "gap_median": round(median - hadur, 1), "aps_bb": round(gap / len(led), 4),
            "hit_us": t["hit_us"] if t else "", "hit_bb": t["hit_bb"] if t else "",
            "dmg_us": t["dmg_us"] if t else "", "dmg_bb": t["dmg_bb"] if t else "",
            "config": config_state(name, hadur, cfg, screened or {})})
    rows.sort(key=lambda r: -r["gap_bb"])
    return rows


def main(argv=None):
    ap = argparse.ArgumentParser()
    ap.add_argument("--names", help="name-ledger.tsv")
    ap.add_argument("--trace", help="the whole-field trace read (learn_trace.py), markdown")
    ap.add_argument("--tables", required=True, help="ShieldTableData.java")
    ap.add_argument("--shield", required=True, help="ShieldListData.java")
    ap.add_argument("--screened", help="TSV of robots a config card screened with no line held: name, card")
    ap.add_argument("--annotate", help="an existing field-ledger.tsv: only add or refresh its config column")
    ap.add_argument("--out")
    ap.add_argument("--min-cover", type=float, default=0.5,
                    help="stop unless the trace has a row for this share of the ledger's robots")
    a = ap.parse_args(argv)
    screened = read_screened(a.screened)
    if a.annotate:
        rows = annotate(a.annotate, a.tables, a.shield, screened, a.out)
        print("%d robots; config: %s" % (len(rows), dict(Counter(r["config"].split(" ")[0] for r in rows))), file=sys.stderr)
        return
    if not (a.names and a.trace and a.out):
        ap.error("--names, --trace and --out are required unless --annotate is given")
    screened = {**kept_cards(a.out), **screened}  # a rebuild keeps the cards the ledger it replaces records
    rows = build(a.names, a.trace, a.tables, a.shield, a.min_cover, screened)
    with open(a.out, "w", newline="", encoding="utf-8") as f:
        w = csv.DictWriter(f, fieldnames=COLUMNS, delimiter="\t", lineterminator="\n")
        w.writeheader()
        w.writerows(rows)
    n = len(rows)
    by = Counter(r["route"] for r in rows)
    print("%d robots; BeepBoop leads by %+.2f APS; %s" % (
        n, sum(r["gap_bb"] for r in rows) / n,
        ", ".join("%s %d (%+.2f)" % (k, by[k], sum(r["gap_bb"] for r in rows if r["route"] == k) / n) for k in sorted(by))),
        file=sys.stderr)


if __name__ == "__main__":
    main()
