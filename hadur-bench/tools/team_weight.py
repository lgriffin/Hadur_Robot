#!/usr/bin/env python3
"""How tightly the team dodge's shot profile pins an enemy bullet's true line (the shielding read's precision gate).

For each aimed (bullet, member) pair of profiled `tmprof` battles (the pairs tools/team_reach.py reads), the profile's
weight within +- HALF px of the bullet's true heading at the member; HALF in px is the first argument list.
Prints, per half-width, the share of pairs whose weight is at least 0.10, 0.50 and 0.90 and the mean weight.

    python3 tools/team_weight.py ROOT [HALF_PX ...]       (ROOT as for team_reach.py; default 18 6 2)
"""
import collections
import sys

import team_reach as t


def main():
    root = sys.argv[1]
    halves = [float(a) for a in sys.argv[2:]] or [18.0, 6.0, 2.0]
    orig = t.true_weight
    for half in halves:
        t.HALF = half
        vals = []

        def seen(heads, pos, src, heading):
            v = orig(heads, pos, src, heading)
            vals.append(v)
            return v

        t.true_weight = seen
        t.analyse(root, collections.defaultdict(collections.Counter))
        t.true_weight = orig
        n = max(1, len(vals))
        print('half-width %4.1f px: %d weight reads, mean %.3f, >= 0.10: %.1f%%, >= 0.50: %.1f%%, >= 0.90: %.1f%%' % (
            half, len(vals), sum(vals) / n, 100 * sum(v >= 0.10 for v in vals) / n,
            100 * sum(v >= 0.50 for v in vals) / n, 100 * sum(v >= 0.90 for v in vals) / n))


if __name__ == '__main__':
    main()
