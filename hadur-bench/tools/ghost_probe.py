#!/usr/bin/env python3
"""Ghost probe read (pc-ghost-probe): which robots fall for the wall-bump shot.

    python3 tools/ghost_probe.py LEDGER.cells.tsv OUT_PREFIX [--arm gall] [--ref c] [--min-shots 3] [--min-hit 25]

LEDGER.cells.tsv is tools/duel_ledger.py's output for a run with the ghost drive on for every robot (arm gall) beside master (c).
The ledger marks the drive's own shots (bump_shots: power 1.59 fired at speed up to 4.1 within 22 px of a wall), so shield and ordinary shots of the same power band are not counted. These count resolved shots only (bullets still in the air at a round end are left out), so a min-shots of 3 is a little strict.
For each opponent shots a round and hit rate say whether it dodges the shot. A robot that falls for it is hit far more often than the 5 to 10 percent of an ordinary shot.
A robot is a candidate when the drive fires at least --min-shots a round and lands at least --min-hit percent. Candidates are ranked by hit
rate; every robot is listed with the drive's score share beside master's. Writes OUT_PREFIX.tsv and OUT_PREFIX.md. Standard library only.
"""
import argparse
import csv


def num(s):
    try:
        return float(s)
    except (TypeError, ValueError):
        return float("nan")


def main():
    ap = argparse.ArgumentParser()
    ap.add_argument("cells")
    ap.add_argument("out")
    ap.add_argument("--arm", default="gall")
    ap.add_argument("--ref", default="c")
    ap.add_argument("--min-shots", type=float, default=3.0)
    ap.add_argument("--min-hit", type=float, default=25.0)
    a = ap.parse_args()
    cells = {}
    with open(a.cells, newline="", encoding="utf8") as f:
        for r in csv.DictReader(f, delimiter="\t"):
            if r["side"] == "us":
                cells[(r["arm"], r["opponent"])] = r
    rows = []
    for (arm, opp), r in cells.items():
        if arm != a.arm:
            continue
        ref = cells.get((a.ref, opp))
        rounds = num(r["rounds"])
        shots = num(r["bump_shots"]) / rounds if rounds else float("nan")
        hit = num(r["bump_hit_pct"])
        share, ref_share = num(r["score_share"]), num(ref["score_share"]) if ref else float("nan")
        rows.append({"opponent": opp, "ghost_shots_a_round": shots, "ghost_hit_pct": hit, "ghost_share": share,
                     "master_share": ref_share, "gain": share - ref_share,
                     "battles": r["battles"], "paired": ref is not None and ref["battles"] == r["battles"],
                     "candidate": shots >= a.min_shots and hit >= a.min_hit
                     and ref is not None and ref["battles"] == r["battles"]})
    key = lambda x: (not x["candidate"], -(x["ghost_hit_pct"] if x["ghost_hit_pct"] == x["ghost_hit_pct"] else -1))
    rows.sort(key=key)
    cols = ["opponent", "ghost_shots_a_round", "ghost_hit_pct", "ghost_share", "master_share", "gain", "battles", "paired", "candidate"]
    with open(a.out + ".tsv", "w", encoding="utf8") as f:
        f.write("\t".join(cols) + "\n")
        for x in rows:
            f.write("\t".join(("%.1f" % x[c]) if isinstance(x[c], float) else str(x[c]) for c in cols) + "\n")
    n = sum(1 for x in rows if x["candidate"])
    unpaired = [x["opponent"] for x in rows if not x["paired"]]
    with open(a.out + ".md", "w", encoding="utf8") as f:
        f.write("# Ghost probe\n\n%d of %d robots fall for the wall-bump shot (at least %.0f shots a round at %.0f%% or more).\n\n" % (n, len(rows), a.min_shots, a.min_hit))
        if unpaired:
            f.write("%d robots have no master battle or a different battle count (never ranked as candidates): %s\n\n" % (len(unpaired), ", ".join(unpaired[:40])))
        f.write("| Robot | Ghost shots a round | Ghost hit % | Ghost share | Master share | Gain |\n|---|---:|---:|---:|---:|---:|\n")
        for x in rows[:60]:
            f.write("| %s | %.1f | %.1f | %.1f | %.1f | %+.1f |\n" % (x["opponent"], x["ghost_shots_a_round"], x["ghost_hit_pct"], x["ghost_share"], x["master_share"], x["gain"]))
    print("ghost_probe: %d candidates of %d robots -> %s.*" % (n, len(rows), a.out))


if __name__ == "__main__":
    main()
