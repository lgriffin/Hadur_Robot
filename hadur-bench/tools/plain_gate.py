#!/usr/bin/env python3
"""Paired read of single-arm runs that share one robot name (battles/*/result.csv, one out dir per arm).

  python3 tools/plain_gate.py OUT.md CONTROL_DIR AA_DIR ARM_DIR [ARM_DIR...]

Battles are paired by opponent and seed (the number after the last dash in the battle directory).
For each ARM_DIR: mean share difference v the control and v its A/A twin, with the 95% interval and its low
end. Failed battles (ok not true) and battles with 150 or more skipped turns are left out. Always exits 0."""
import csv, glob, math, os, re, sys


def shares(path):
    out = {}
    for f in glob.glob(os.path.join(path, "battles", "*", "result.csv")):
        rows = list(csv.DictReader(open(f)))
        if not rows:
            continue
        r = rows[0]
        if r.get("ok") != "true":
            continue
        try:
            if float(r.get("skippedTurns", r.get("skipped", 0)) or 0) >= 150:
                continue
            a, b = float(r["score"]), float(r["theirScore"])
            if a + b <= 0:
                continue
        except (KeyError, ValueError):
            continue
        key = re.sub(r"^.*battles[/\\]", "", os.path.dirname(f))
        out[key] = 100 * a / (a + b)
    return out


# Two-sided 95% Student t by degrees of freedom (no scipy on the PC): the low end uses it, not 1.96, so a small set of seeds is not read as a large one.
T975 = {1: 12.706, 2: 4.303, 3: 3.182, 4: 2.776, 5: 2.571, 6: 2.447, 7: 2.365, 8: 2.306, 9: 2.262, 10: 2.228, 11: 2.201, 12: 2.179,
        13: 2.160, 14: 2.145, 15: 2.131, 16: 2.120, 17: 2.110, 18: 2.101, 19: 2.093, 20: 2.086, 21: 2.080, 22: 2.074, 23: 2.069,
        24: 2.064, 25: 2.060, 26: 2.056, 27: 2.052, 28: 2.048, 29: 2.045, 30: 2.042, 40: 2.021, 60: 2.000, 120: 1.980}


def t975(df):
    if df in T975:
        return T975[df]
    keys = sorted(T975)
    lo = max([k for k in keys if k < df], default=keys[0])
    hi = min([k for k in keys if k > df], default=None)
    return T975[lo] if hi is None else T975[lo] + (T975[hi] - T975[lo]) * (df - lo) / (hi - lo)


def paired(x, y):
    d = [x[k] - y[k] for k in x if k in y]
    n = len(d)
    if n < 2:
        return n, float("nan"), float("nan"), float("nan")
    m = sum(d) / n
    se = math.sqrt(sum((v - m) ** 2 for v in d) / (n - 1)) / math.sqrt(n)
    return n, m, se, m - t975(n - 1) * se


out, control, aa, *arms = sys.argv[1:]
c, a = shares(control), shares(aa)
lines = ["# Paired read, single-arm runs under one robot name", "",
         "| Arm | Battles | Share | v control | low end | v A/A | low end |", "|---|---|---|---|---|---|---|"]
for d in [control, aa] + arms:
    s = shares(d)
    row = "| %s | %d | %.1f |" % (os.path.basename(d.rstrip("/\\")), len(s), sum(s.values()) / max(len(s), 1))
    if d in arms:
        n1, m1, e1, l1 = paired(s, c)
        n2, m2, e2, l2 = paired(s, a)
        row += " %+.1f (se %.1f, n %d) | %+.1f | %+.1f (se %.1f, n %d) | %+.1f |" % (m1, e1, n1, l1, m2, e2, n2, l2)
    else:
        row += " | | | |"
    lines.append(row)
open(out, "w").write("\n".join(lines) + "\n")
print("\n".join(lines))
