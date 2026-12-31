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


SKIPS = defaultdict(list)


def read(path):
    cells = defaultdict(dict)
    SKIPS.clear()
    with open(path, newline="") as f:
        for row in csv.DictReader(f, delimiter="\t"):
            if row.get("ok") == "true":
                cells[row["opponent"]][(row["arm"], row["seed"])] = 100.0 * float(row["score_share"])
                if row.get("skippedTurns") not in (None, ""):
                    SKIPS[(row["opponent"], row["arm"])].append(float(row["skippedTurns"]))
    return cells


# two-sided 99% Student t (BENCH-619): the low end for a card that runs up to 20 tests
T99 = {1: 63.657, 2: 9.925, 3: 5.841, 4: 4.604, 5: 4.032, 6: 3.707, 7: 3.499, 8: 3.355, 9: 3.250, 10: 3.169,
       11: 3.106, 12: 3.055, 13: 3.012, 14: 2.977, 15: 2.947, 16: 2.921, 17: 2.898, 18: 2.878, 19: 2.861, 20: 2.845,
       21: 2.831, 22: 2.819, 23: 2.807, 24: 2.797, 25: 2.787, 26: 2.779, 27: 2.771, 28: 2.763, 29: 2.756, 30: 2.750}
CONF = {"0.95": (T95, 1.96), "0.99": (T99, 2.576)}


def tcrit(df, level):
    table, z = CONF[level]
    if df in table:
        return table[df]
    return z + (z ** 3 + z) / (4.0 * df) if df > 30 else z


def versus(cell, arm, base, level="0.95"):
    seeds = sorted({s for a, s in cell if a == arm} & {s for a, s in cell if a == base})
    d = [cell[(arm, s)] - cell[(base, s)] for s in seeds]
    n = len(d)
    if n < 2:
        return n, None, None
    mean = sum(d) / n
    se = math.sqrt(sum((x - mean) ** 2 for x in d) / (n - 1) / n)
    return n, mean, mean - tcrit(n - 1, level) * se


def rows(cells, arm, control, copy, level="0.95", min_lead=None, max_skips=None):
    out = []
    for robot in sorted(cells):
        nc, mc, lc = versus(cells[robot], arm, control, level)
        na, ma, la = versus(cells[robot], arm, copy, level)
        hold = lc is not None and la is not None and lc > 0 and la > 0
        if hold and min_lead is not None and not (mc >= min_lead and ma >= min_lead):
            hold = False
        sk = SKIPS.get((robot, arm))
        if hold and max_skips is not None and sk and sum(sk) / len(sk) >= max_skips:
            hold = False
        out.append((robot, nc, mc, lc, na, ma, la, hold))
    out.sort(key=lambda r: (not r[7], -(min(r[3], r[6]) if r[3] is not None and r[6] is not None else -999), r[0]))
    return out


def loses(r):
    """Both high ends (the mean as far above itself as the low end is below) are under zero."""
    return r[3] is not None and r[6] is not None and 2 * r[2] - r[3] < 0 and 2 * r[5] - r[6] < 0


def fmt(x):
    return "n/a" if x is None else "%+.2f" % x


def main(argv=None):
    ap = argparse.ArgumentParser(description=__doc__.splitlines()[0])
    ap.add_argument("arms")
    ap.add_argument("--arm", default="ln")
    ap.add_argument("--control", default="c")
    ap.add_argument("--copy", default="aa")
    ap.add_argument("--out", required=True)
    ap.add_argument("--conf", default="0.95", choices=sorted(CONF), help="two-sided level of the low end")
    ap.add_argument("--min-lead", type=float, default=None, help="a switch also needs this mean lead over both controls")
    ap.add_argument("--max-skips", type=float, default=None, help="no HOLD for an arm that skips this many turns a battle on average")
    ap.add_argument("--losers", action="store_true", help="also mark LOSE where the high end is below zero against both, and list those robots (BENCH-663)")
    ap.add_argument("--all-arms", action="store_true", help="read every arm that is not the control or the copy (BENCH-619)")
    a = ap.parse_args(argv)
    cells = read(a.arms)
    if a.all_arms:
        names = sorted({arm for c in cells.values() for arm, _ in c} - {a.control, a.copy})
        table = []
        for name in names:
            for r in rows(cells, name, a.control, a.copy, a.conf, a.min_lead, a.max_skips):
                if r[1] == 0:
                    continue
                table.append((r[0] + " / " + name,) + r[1:])
        table.sort(key=lambda r: (not r[7], r[0]))
    else:
        table = rows(cells, a.arm, a.control, a.copy, a.conf, a.min_lead, a.max_skips)
    held = sum(1 for r in table if r[7])
    lost = [r[0] for r in table if a.losers and loses(r)]
    with open(a.out, "w") as f:
        f.write("# %s against %s and %s, per robot\n\n" % ("every arm" if a.all_arms else a.arm, a.control, a.copy))
        f.write("HOLD = the %s%% low end is above zero against both%s. %d of %d robots hold. Skips and the opponent's skipped turns are read beside this table.\n\n" % (int(float(a.conf) * 100), " with a mean lead of %.1f or more" % a.min_lead if a.min_lead is not None else "", held, len(table)))
        f.write("| robot | pairs v %s | mean | low end | pairs v %s | mean | low end | rule |\n|---|---:|---:|---:|---:|---:|---:|---|\n" % (a.control, a.copy))
        for robot, nc, mc, lc, na, ma, la, hold in table:
            f.write("| %s | %d | %s | %s | %d | %s | %s | %s |\n" % (robot, nc, fmt(mc), fmt(lc), na, fmt(ma), fmt(la), "HOLD" if hold else "LOSE" if robot in lost else "no"))
        if a.losers:
            f.write("\nLOSE = the high end is below zero against both. %d of %d robots lose clearly%s\n" % (len(lost), len(table), ": " + ", ".join(lost) + "." if lost else "."))
    print("%d of %d robots hold" % (held, len(table)))
    if a.losers:
        print("%d of %d robots lose clearly" % (len(lost), len(table)))
    return 0


if __name__ == "__main__":
    sys.exit(main())
