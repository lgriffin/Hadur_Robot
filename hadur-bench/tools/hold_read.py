#!/usr/bin/env python3
"""BENCH-616: per robot, a line arm against the control and against the A/A copy with the 95% low end of each.

Pairs the arms by seed on every robot of an arms table and prints the mean difference in share points, its 95% low
end (Student t on the paired differences) and HOLD when both low ends are above zero, which is the bank rule of the
lines cards. Standard library only.
"""
import argparse
import csv
import math
import sys
from collections import defaultdict

# two-sided 95% Student t by degrees of freedom; 1.96 past the table
T95 = {1: 12.706, 2: 4.303, 3: 3.182, 4: 2.776, 5: 2.571, 6: 2.447, 7: 2.365, 8: 2.306, 9: 2.262, 10: 2.228,
       11: 2.201, 12: 2.179, 13: 2.160, 14: 2.145, 15: 2.131, 16: 2.120, 17: 2.110, 18: 2.101, 19: 2.093, 20: 2.086,
       21: 2.080, 22: 2.074, 23: 2.069, 24: 2.064, 25: 2.060, 26: 2.056, 27: 2.052, 28: 2.048, 29: 2.045, 30: 2.042}


def read(path):
    cells = defaultdict(dict)
    with open(path, newline="") as f:
        for row in csv.DictReader(f, delimiter="\t"):
            if row.get("ok") == "true":
                cells[row["opponent"]][(row["arm"], row["seed"])] = 100.0 * float(row["score_share"])
    return cells


def versus(cell, arm, base):
    seeds = sorted({s for a, s in cell if a == arm} & {s for a, s in cell if a == base})
    d = [cell[(arm, s)] - cell[(base, s)] for s in seeds]
    n = len(d)
    if n < 2:
        return n, None, None
    mean = sum(d) / n
    se = math.sqrt(sum((x - mean) ** 2 for x in d) / (n - 1) / n)
    return n, mean, mean - T95.get(n - 1, 1.96) * se


def rows(cells, arm, control, copy):
    out = []
    for robot in sorted(cells):
        nc, mc, lc = versus(cells[robot], arm, control)
        na, ma, la = versus(cells[robot], arm, copy)
        hold = lc is not None and la is not None and lc > 0 and la > 0
        out.append((robot, nc, mc, lc, na, ma, la, hold))
    out.sort(key=lambda r: (not r[7], -(min(r[3], r[6]) if r[3] is not None and r[6] is not None else -999), r[0]))
    return out


def fmt(x):
    return "n/a" if x is None else "%+.2f" % x


def main(argv=None):
    ap = argparse.ArgumentParser(description=__doc__.splitlines()[0])
    ap.add_argument("arms")
    ap.add_argument("--arm", default="ln")
    ap.add_argument("--control", default="c")
    ap.add_argument("--copy", default="aa")
    ap.add_argument("--out", required=True)
    a = ap.parse_args(argv)
    table = rows(read(a.arms), a.arm, a.control, a.copy)
    held = sum(1 for r in table if r[7])
    with open(a.out, "w") as f:
        f.write("# %s against %s and %s, per robot\n\n" % (a.arm, a.control, a.copy))
        f.write("HOLD = the 95%% low end is above zero against both. %d of %d robots hold. Skips and the opponent's skipped turns are read beside this table.\n\n" % (held, len(table)))
        f.write("| robot | pairs v %s | mean | 95%% low end | pairs v %s | mean | 95%% low end | rule |\n|---|---:|---:|---:|---:|---:|---:|---|\n" % (a.control, a.copy))
        for robot, nc, mc, lc, na, ma, la, hold in table:
            f.write("| %s | %d | %s | %s | %d | %s | %s | %s |\n" % (robot, nc, fmt(mc), fmt(lc), na, fmt(ma), fmt(la), "HOLD" if hold else "no"))
    print("%d of %d robots hold" % (held, len(table)))
    return 0


if __name__ == "__main__":
    sys.exit(main())
