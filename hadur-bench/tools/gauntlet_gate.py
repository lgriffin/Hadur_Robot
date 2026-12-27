#!/usr/bin/env python3
"""BENCH-610 gate: the controller lines against master and its A/A copy on every version of a family.

  python3 tools/gauntlet_gate.py OUT.md CONTROL_DIR AA_DIR CONTROLLER_DIR PLAIN_DIR [PLAIN_DIR...]

Each DIR is one single-arm run of bench-top20.sh under one robot name (battles/*/result.csv). Battles are paired by
opponent and seed (the number after the last dash in the battle directory name). For each opponent: the share of
every arm, the controller v master and v its A/A copy with the 90% interval and its low end, each plain line v the
controller, and skipped turns a battle by arm. A family passes when the controller's low end over master AND over
its A/A copy is above 0 on every version of the family; a family is the robot name before the version, so every
NeuroVortex version and every DumDum version. Failed battles and battles with 150 or more skipped turns are left
out. Always exits 0 (the read decides, not the exit code)."""
import csv
import glob
import math
import os
import re
import sys

# One-sided 95% Student t (a 90% two-sided interval) by degrees of freedom; no scipy on the PC.
T95 = {1: 6.314, 2: 2.920, 3: 2.353, 4: 2.132, 5: 2.015, 6: 1.943, 7: 1.895, 8: 1.860, 9: 1.833, 10: 1.812, 11: 1.796,
       12: 1.782, 13: 1.771, 14: 1.761, 15: 1.753, 16: 1.746, 17: 1.740, 18: 1.734, 19: 1.729, 20: 1.725, 21: 1.721,
       22: 1.717, 23: 1.714, 24: 1.711, 25: 1.708, 26: 1.706, 27: 1.703, 28: 1.701, 29: 1.699, 30: 1.697, 40: 1.684,
       60: 1.671, 120: 1.658}


def t95(df):
    if df in T95:
        return T95[df]
    keys = sorted(T95)
    lo = max([k for k in keys if k < df], default=keys[0])
    hi = min([k for k in keys if k > df], default=None)
    return T95[lo] if hi is None else T95[lo] + (T95[hi] - T95[lo]) * (df - lo) / (hi - lo)


def battles(path):
    """{(opponent, seed): (share, skips)} for the finished battles of one run."""
    out = {}
    for f in glob.glob(os.path.join(path, "battles", "*", "result.csv")):
        rows = list(csv.DictReader(open(f)))
        if not rows or rows[0].get("ok") != "true":
            continue
        r = rows[0]
        try:
            skips = float(r.get("skippedTurns", 0) or 0)
            a, b = float(r["score"]), float(r["theirScore"])
        except (KeyError, ValueError):
            continue
        if skips >= 150 or a + b <= 0:
            continue
        name = re.sub(r"^.*battles[/\\]", "", os.path.dirname(f))
        m = re.match(r"^(.*)-(\d+)$", name)
        if not m:
            continue
        out[(m.group(1), int(m.group(2)))] = (100 * a / (a + b), skips)
    return out


def paired(x, y, opp):
    d = [x[k][0] - y[k][0] for k in x if k in y and k[0] == opp]
    n = len(d)
    if n < 2:
        return n, float("nan"), float("nan")
    m = sum(d) / n
    se = math.sqrt(sum((v - m) ** 2 for v in d) / (n - 1)) / math.sqrt(n)
    return n, m, m - t95(n - 1) * se


def mean(x, opp, i):
    v = [x[k][i] for k in x if k[0] == opp]
    return sum(v) / len(v) if v else float("nan")


def family(opp):
    return re.sub(r"_\d[\d.]*$", "", opp)


def main(argv):
    out, control, aa, ctl, *plains = argv
    arms = {"control": battles(control), "aa": battles(aa), "controller": battles(ctl)}
    names = [os.path.basename(p.rstrip("/\\")) for p in plains]
    for n, p in zip(names, plains):
        arms[n] = battles(p)
    opps = sorted({k[0] for k in arms["controller"]})
    lines = ["# Gauntlet read (BENCH-610)", "",
             "Share = score share a battle, paired by seed; interval 90% (one-sided 95% t); low end = mean - t x se.", "",
             "| Opponent | n | control | A/A | controller | v control | low | v A/A | low | plain line v controller | skips c / aa / ctl |",
             "|---|---|---|---|---|---|---|---|---|---|---|"]
    verdict = {}
    for o in opps:
        n1, m1, l1 = paired(arms["controller"], arms["control"], o)
        n2, m2, l2 = paired(arms["controller"], arms["aa"], o)
        plain = []
        for nm in names:
            n3, m3, _ = paired(arms[nm], arms["controller"], o)
            if n3 >= 2:
                plain.append("%s %+.1f (n %d)" % (nm, m3, n3))
        ok = l1 > 0 and l2 > 0
        verdict.setdefault(family(o), []).append(ok)
        lines.append("| %s | %d | %.1f | %.1f | %.1f | %+.1f | %+.1f | %+.1f | %+.1f | %s | %.0f / %.0f / %.0f |" % (
            o, min(n1, n2), mean(arms["control"], o, 0), mean(arms["aa"], o, 0), mean(arms["controller"], o, 0),
            m1, l1, m2, l2, "; ".join(plain) or "-", mean(arms["control"], o, 1), mean(arms["aa"], o, 1),
            mean(arms["controller"], o, 1)))
    lines += ["", "| Family | Versions | Pass (controller low end over control and A/A above 0 on every version) |", "|---|---|---|"]
    for fam, v in sorted(verdict.items()):
        lines.append("| %s | %d | %s |" % (fam, len(v), "PASS" if all(v) else "FAIL (%d of %d)" % (sum(v), len(v))))
    open(out, "w").write("\n".join(lines) + "\n")
    print("\n".join(lines))


if __name__ == "__main__":
    main(sys.argv[1:])
