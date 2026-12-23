#!/usr/bin/env python3
"""Paired read of one robot's arms against c and aa from a multi-arm run's arms.tsv.

  python3 tools/pair_gate.py ARMS.tsv OUT.md ARM [ARM...]

For every ARM: mean share difference v c and v aa over the seeds both fought, with the 95% interval and its
low end. Battles with 150 or more skipped turns are left out (a loaded host). Always exits 0."""
import csv, math, sys, collections

rows = list(csv.DictReader(open(sys.argv[1]), delimiter="\t"))
share = collections.defaultdict(dict)
for r in rows:
    if r.get("ok") != "true":
        continue
    try:
        if float(r.get("skipped", r.get("skippedTurns", 0)) or 0) >= 150:
            continue
        a, b = float(r["score"]), float(r["theirScore"])
    except (KeyError, ValueError):
        continue
    share[r["arm"]][(r.get("opponent", ""), r.get("seed", ""))] = 100 * a / (a + b)


def paired(x, y):
    p = [share[x][s] - share[y][s] for s in share[x] if s in share[y]]
    n = len(p)
    if n < 3:
        return None
    m = sum(p) / n
    se = (sum((q - m) ** 2 for q in p) / (n - 1)) ** 0.5 / math.sqrt(n)
    return m, m - 1.96 * se, m + 1.96 * se, n


with open(sys.argv[2], "w") as out:
    out.write("| Arm | v c | low | v aa | low | n (c / aa) |\n|---|---:|---:|---:|---:|---:|\n")
    for arm in sys.argv[3:]:
        c, a = paired(arm, "c"), paired(arm, "aa")
        if c and a:
            out.write("| %s | %+.2f | %+.2f | %+.2f | %+.2f | %d / %d |\n" % (arm, c[0], c[1], a[0], a[1], c[3], a[3]))
        else:
            out.write("| %s | insufficient paired battles (v c %s, v aa %s) | | | | |\n" % (arm, c[3] if c else 0, a[3] if a else 0))
    out.write("\nA/A (aa v c): %s\n" % (paired("aa", "c"),))
print(open(sys.argv[2]).read())
