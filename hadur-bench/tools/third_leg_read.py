#!/usr/bin/env python3
"""BENCH-682: what the third-leg arm did to the damage taken from bullets, beside the share read of hold_read.py.

Usage: third_leg_read.py ARMS_TSV --arm tl --control c --copy aa --out FILE. A hit costs about four times its power, so the
damage taken from bullets a round stands for hits (the PC runs keep no truth logs). Per robot and pooled, the mean paired difference
(arm less control, arm less copy) with its 95% interval over the paired seeds; a gain needs the HIGH end below zero. Skipped turns
a battle are printed for all three arms. Standard library only.
"""
import argparse
import csv
import math
from collections import defaultdict

T95 = {1: 12.706, 2: 4.303, 3: 3.182, 4: 2.776, 5: 2.571, 6: 2.447, 7: 2.365, 8: 2.306, 9: 2.262, 10: 2.228, 15: 2.131, 20: 2.086, 30: 2.042, 40: 2.021, 60: 2.0}


def t(df):
    return T95.get(df) or next((v for k, v in sorted(T95.items()) if k >= df), 1.96)


def interval(v):
    n = len(v)
    m = sum(v) / n
    if n < 2:
        return m, m, m
    sd = math.sqrt(sum((x - m) ** 2 for x in v) / (n - 1))
    h = t(n - 1) * sd / math.sqrt(n)
    return m, m - h, m + h


def main():
    ap = argparse.ArgumentParser()
    ap.add_argument("arms")
    ap.add_argument("--arm", required=True)
    ap.add_argument("--control", required=True)
    ap.add_argument("--copy", required=True)
    ap.add_argument("--out", required=True)
    a = ap.parse_args()
    dmg = defaultdict(dict)
    skip = defaultdict(lambda: defaultdict(list))
    for r in csv.DictReader(open(a.arms, newline=""), delimiter="\t"):
        if r.get("ok") != "true":
            continue
        rounds = float(r["rounds"] or 0)
        if rounds <= 0:
            continue
        dmg[r["opponent"]][(r["arm"], r["seed"])] = float(r["theirBulletDamage"]) / rounds
        skip[r["opponent"]][r["arm"]].append(float(r.get("skippedTurns") or 0))
    lines = ["| robot | pairs | damage taken a round: arm - control (95%) | arm - copy (95%) | skips a battle control / copy / arm |", "|---|---|---|---|---|"]
    pooled = {a.control: [], a.copy: []}
    for bot in sorted(dmg):
        d = dmg[bot]
        seeds = sorted({s for (x, s) in d if x == a.arm and (a.control, s) in d and (a.copy, s) in d})
        if not seeds:
            continue
        row = []
        for base in (a.control, a.copy):
            v = [d[(a.arm, s)] - d[(base, s)] for s in seeds]
            pooled[base] += v
            m, lo, hi = interval(v)
            row.append("%+.2f (%+.2f..%+.2f)" % (m, lo, hi))
        sk = ["%.1f" % (sum(skip[bot][x]) / max(1, len(skip[bot][x]))) for x in (a.control, a.copy, a.arm)]
        lines.append("| %s | %d | %s | %s | %s |" % (bot, len(seeds), row[0], row[1], " / ".join(sk)))
    tail = []
    for base, name in ((a.control, "control"), (a.copy, "copy")):
        if pooled[base]:
            m, lo, hi = interval(pooled[base])
            tail.append("Pooled %d pairs, arm less %s: %+.2f (%+.2f..%+.2f); fewer bullet damage needs the high end below zero." % (len(pooled[base]), name, m, lo, hi))
    open(a.out, "w").write("\n".join(lines + [""] + tail) + "\n")
    print("\n".join(tail))


if __name__ == "__main__":
    main()
