#!/usr/bin/env python3
"""Posture read (pc-posture-read): which of the robots master scores under a line gets which posture.

    python3 tools/posture_read.py --check PC_APS_CHECK3_PER_ROBOT.tsv --ledger field-ledger.tsv \
        --trace LEADER_TRACE.tsv [LEADER_TRACE.tsv ...] --path PATH_COMPARE.per-robot.tsv [...] \
        --bins PATH_COMPARE.tsv [...] --shield ShieldListData.java --out OUT.tsv [--below 90] [--rail-share 0.3]

Reads existing tables only; no battle runs. The group is every opponent whose control (master) score on the APS check
is under --below. For each, from the leader trace (master c, BeepBoop bb, DrussGT dg, one row an opponent) it takes
score share and bullet damage taken by arm, from the path comparison the hit-rate gap of each leader to master split
into the part that is where we stand (wall and distance bins, 'place') and the part that is being hit less in the
same place ('in place'), and from the bin table each arm's share of bullets met within 60 px of a wall and from 450 px
or more (path_compare's bins cannot resolve 500; the anchor a line copies, so read it as a floor). The posture follows the rules of the plan, first match wins:

  SHIELD    the robot's name is on the shield list: the shield stays and the posture is its fall-back
  KEEP-OUT  the field ledger classes it close
  HOLD      master takes no more damage than either leader and scores no less than either
  RAIL      the better leader's gap is mostly place: the larger of its wall and distance position parts is at least --rail-share of its gap (a gap that is not a gain, the leader hit as often or more, reads as in place)
  TEMPO     otherwise (the leader's edge is stops, reversals, habit)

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


def classify(rec, shield, rail_share):
    if rec["shield"]:
        return "SHIELD"
    if rec["cls"] == "close":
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
    trace = {}
    for p in args.trace:
        for r in read_tsv(p):
            trace[fold(r["opp"])] = r
    path = collections.defaultdict(dict)
    for p in args.path:
        for r in read_tsv(p):
            path[fold(r["opp"])].setdefault(r["arm"], r)  # the first file to name a robot and arm wins
    anc = {}
    for p in args.bins:
        for o, d in anchors(read_tsv(p)).items():
            for arm, v in d.items():
                anc.setdefault(o, {}).setdefault(arm, v)  # first file wins, as for the path rows
    out = []
    for key, r in check.items():
        c = num(r["control"])
        if c is None or c >= args.below:
            continue
        t = trace.get(key)
        rec = {"opp": r["opponent"], "score_check": c, "cls": (ledger.get(key) or {}).get("cls", ""),
               "shield": is_shield(shield, r["opponent"]), "dmg_c": None, "score_c": None, "dmg_bb": None, "dmg_dg": None,
               "score_bb": None, "score_dg": None, "best": "", "gap_best": None, "place_share": None, "path": "",
               "place_part": None, "wall_c": None, "wall_best": None, "far450_c": None, "far450_best": None}
        if t:
            for arm in ("c", "bb", "dg"):
                rec["dmg_" + arm] = num(t.get("dmg_taken_" + arm))
                rec["score_" + arm] = num(t.get("score_" + arm))
            d = {a: rec["dmg_" + a] for a in ("bb", "dg") if rec["dmg_" + a] is not None}
            if d:
                rec["best"] = min(d, key=d.get)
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
        "best", "gap_best", "place_part", "place_share", "path", "wall_c", "wall_best", "far450_c", "far450_best"]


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
    return 0


if __name__ == "__main__":
    sys.exit(main())
