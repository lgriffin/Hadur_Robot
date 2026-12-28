#!/usr/bin/env python3
"""BENCH-617: a switch arm against the control and the A/A copy pooled over a panel, with a per-robot loser flag.

Each robot's mean paired difference (by seed) is one observation. The pooled answer is the mean of those with its 95%
low end (Student t over robots); PASS when the low end is above zero against both the control and the copy. A robot
is flagged LOSES when the arm trails both by at least --lose points on average: a candidate for a per-robot opt-out,
to be reread on fresh seeds before any line. Skipped turns a battle are printed per arm. Standard library only.
"""
import argparse
import csv
import math
import sys
from collections import defaultdict

import hold_read


def skips(path):
    total, n = defaultdict(float), defaultdict(int)
    with open(path, newline="") as f:
        for row in csv.DictReader(f, delimiter="\t"):
            if row.get("ok") == "true" and row.get("skippedTurns", "") != "":
                total[row["arm"]] += float(row["skippedTurns"])
                n[row["arm"]] += 1
    return {a: total[a] / n[a] for a in n}


def pooled(means):
    n = len(means)
    if n < 2:
        return n, None, None
    mean = sum(means) / n
    se = math.sqrt(sum((x - mean) ** 2 for x in means) / (n - 1) / n)
    return n, mean, mean - hold_read.T95.get(n - 1, 1.96) * se


def main(argv=None):
    ap = argparse.ArgumentParser(description=__doc__.splitlines()[0])
    ap.add_argument("arms")
    ap.add_argument("--arm", required=True)
    ap.add_argument("--control", default="c")
    ap.add_argument("--copy", default="aa")
    ap.add_argument("--min-pairs", type=int, default=3, help="pairs a robot needs against each to count")
    ap.add_argument("--lose", type=float, default=2.0, help="points behind both that flag a robot")
    ap.add_argument("--out", required=True)
    a = ap.parse_args(argv)
    cells = hold_read.read(a.arms)
    table, short = [], []
    for robot in sorted(cells):
        nc, mc, _ = hold_read.versus(cells[robot], a.arm, a.control)
        na, ma, _ = hold_read.versus(cells[robot], a.arm, a.copy)
        if mc is None or ma is None or nc < a.min_pairs or na < a.min_pairs:
            short.append(robot)
            continue
        table.append((robot, nc, mc, na, ma, mc <= -a.lose and ma <= -a.lose))
    n, pc, lc = pooled([r[2] for r in table])
    _, pa, la = pooled([r[4] for r in table])
    ok = lc is not None and la is not None and lc > 0 and la > 0
    losers = [r for r in table if r[5]]
    sk = skips(a.arms)
    fmt = hold_read.fmt
    with open(a.out, "w") as f:
        f.write("# %s against %s and %s, pooled over %d robots\n\n" % (a.arm, a.control, a.copy, n))
        f.write("Pooled v %s: %s (95%% low end %s). Pooled v %s: %s (95%% low end %s). Verdict: %s (PASS = both low ends above zero).\n\n"
                % (a.control, fmt(pc), fmt(lc), a.copy, fmt(pa), fmt(la), "PASS" if ok else "NOT PASSED"))
        f.write("Skipped turns a battle: %s.\n\n" % ", ".join("%s %.1f" % (k, sk[k]) for k in sorted(sk)))
        f.write("Robots flagged LOSES (at least %.1f behind both; reread before any opt-out line): %d. Robots left out for under %d pairs: %d%s.\n\n"
                % (a.lose, len(losers), a.min_pairs, len(short), (" (" + ", ".join(short) + ")") if short else ""))
        f.write("| robot | pairs v %s | mean | pairs v %s | mean | flag |\n|---|---:|---:|---:|---:|---|\n" % (a.control, a.copy))
        for robot, nc, mc, na, ma, lose in sorted(table, key=lambda r: min(r[2], r[4])):
            f.write("| %s | %d | %s | %d | %s | %s |\n" % (robot, nc, fmt(mc), na, fmt(ma), "LOSES" if lose else ""))
    print("%s: pooled v %s %s (low %s), v %s %s (low %s), %d flagged" % ("PASS" if ok else "NOT PASSED", a.control, fmt(pc), fmt(lc), a.copy, fmt(pa), fmt(la), len(losers)))
    return 0


if __name__ == "__main__":
    sys.exit(main())
