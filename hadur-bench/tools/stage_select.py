#!/usr/bin/env python3
"""BENCH-616: pick the stage-2 robots of a two-stage card from its stage-1 arms table.

A robot is picked when the line arm leads the control arm by --min-lead share points or more on the mean of its
paired seeds and leads on at least --min-wins of those seeds, or leads on every seed with a mean of --all-lead or
more, and every one of its --seeds pairs finished. The picks are
ranked by mean lead and cut at --max. The ranking lists every robot of the panel, with 0 pairs for one whose
battles all failed. The rule is fixed in the card; stage 1 is a filter and credits nothing.
"""
import argparse
import csv
import sys
from collections import defaultdict


def leads(path, control, arm):
    cells = defaultdict(dict)
    with open(path, newline="") as f:
        for row in csv.DictReader(f, delimiter="\t"):
            if row.get("ok") != "true" or row["arm"] not in (control, arm):
                continue
            cells[row["opponent"]][(row["arm"], row["seed"])] = 100.0 * float(row["score_share"])
    out = {}
    for robot, c in cells.items():
        seeds = sorted({s for a, s in c if a == arm} & {s for a, s in c if a == control})
        out[robot] = [c[(arm, s)] - c[(control, s)] for s in seeds]
    return out


def select(diffs, seeds, min_lead, min_wins, cap, all_lead=None):
    picks = []
    for robot, d in diffs.items():
        if len(d) < seeds:
            continue
        mean = sum(d) / len(d)
        ahead = sum(1 for x in d if x > 0)
        steady = all_lead is not None and ahead == len(d) and mean >= all_lead
        if (mean >= min_lead and ahead >= min_wins) or steady:
            picks.append((mean, robot))
    picks.sort(key=lambda p: (-p[0], p[1]))
    return picks[:cap]


def set_lines(path):
    with open(path) as f:
        return [l.rstrip("\n") for l in f if l.strip() and not l.startswith("#")]


def main(argv=None):
    ap = argparse.ArgumentParser(description=__doc__.splitlines()[0])
    ap.add_argument("arms")
    ap.add_argument("--panel", required=True, help="stage-1 set file")
    ap.add_argument("--direct", help="set file of robots that enter stage 2 whatever stage 1 shows")
    ap.add_argument("--control", default="c")
    ap.add_argument("--arm", default="ln")
    ap.add_argument("--seeds", type=int, default=4)
    ap.add_argument("--min-lead", type=float, default=1.0)
    ap.add_argument("--min-wins", type=int, default=3)
    ap.add_argument("--all-lead", type=float, default=0.5, help="mean lead that picks a robot ahead on every seed")
    ap.add_argument("--max", type=int, default=30)
    ap.add_argument("--out-set", required=True)
    ap.add_argument("--out-tsv", required=True)
    a = ap.parse_args(argv)
    diffs = leads(a.arms, a.control, a.arm)
    picks = select(diffs, a.seeds, a.min_lead, a.min_wins, a.max, a.all_lead)
    picked = {r for _, r in picks}
    panel = {l.split(" | ")[0]: l for l in set_lines(a.panel)}
    direct = set_lines(a.direct) if a.direct else []
    missing = [r for r in picked if r not in panel]
    if missing:
        print("picked robots not in the panel: " + ", ".join(sorted(missing)), file=sys.stderr)
        return 1
    with open(a.out_tsv, "w") as f:
        f.write("robot\tpairs\tmean_lead\tseeds_ahead\tpicked\n")
        every = {r: diffs.get(r, []) for r in list(panel) + list(diffs)}
        for robot in sorted(every, key=lambda r: (-(sum(every[r]) / len(every[r]) if every[r] else -999), r)):
            d = every[robot]
            mean = "%.2f" % (sum(d) / len(d)) if d else "n/a"
            f.write("%s\t%d\t%s\t%d\t%s\n" % (robot, len(d), mean, sum(1 for x in d if x > 0), "yes" if robot in picked else "no"))
    lines = [panel[r] for _, r in picks] + [l for l in direct if l.split(" | ")[0] not in picked]
    with open(a.out_set, "w") as f:
        f.write("# stage 2: %d picked from stage 1, %d direct\n" % (len(picks), len(lines) - len(picks)))
        f.write("\n".join(lines) + "\n")
    print("stage 2: %d robots (%d picked of %d read, %d direct)" % (len(lines), len(picks), len(diffs), len(lines) - len(picks)))
    return 0 if lines else 1


if __name__ == "__main__":
    sys.exit(main())
