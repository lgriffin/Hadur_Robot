#!/usr/bin/env python3
"""Paired share v c and aa from a bench log: python3 tools/arm_vs.py LOG ARM [ARM...]"""
import re, sys, collections, statistics as st
d = collections.defaultdict(lambda: collections.defaultdict(dict))
for l in open(sys.argv[1]):
    m = re.search(r'^(.*?) seed (\d+) (\w+): score share ([\d.]+)%', l)
    if m: d[m[1].split()[0]][m[3]][int(m[2])] = float(m[4])
for o in d:
    print(o, {a: (len(v), round(st.mean(v.values()), 1)) for a, v in d[o].items()})
    for a in sys.argv[2:]:
        for ref in ('c', 'aa'):
            x = [d[o][a][s] - d[o][ref][s] for s in d[o][a] if s in d[o][ref]]
            if len(x) > 2: print('  ', a, 'v', ref, len(x), round(st.mean(x), 1), '+-', round(1.96 * st.stdev(x) / len(x) ** .5, 1))
