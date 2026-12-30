#!/usr/bin/env python3
"""BENCH-657: pooled read of a restore arm by form group (mover, pair, pair+power) against the control and its A/A copy.

Per robot the paired mean difference over its seeds (tools/hold_read.py), then per group the mean of those robot means
and its 95% low end (Student t over the robots of the group). A group HOLDS when both low ends are above zero and the
arm's skipped turns a battle are at most `--max-skip-rise` above the control's. Robots are not banked from this read:
the holding groups get a second card with more seeds a robot. Usage: group_read.py ARMS PANEL --out FILE
"""
import argparse
import math
import re
import sys
from collections import defaultdict

import hold_read

FORMS = {"mover": "mover", "pair": "pair", "pairpower": "pair+power"}


def groups(panel):
    g = {}
    for l in open(panel):
        if not l.strip() or l.startswith("#"):
            continue
        p = [x.strip() for x in l.split(" | ")]
        m = re.fullmatch(r"restore-(mover|pair|pairpower)", p[1]) if len(p) >= 3 else None
        if m:
            g[p[0]] = FORMS[m.group(1)]
    return g


def pooled(means):
    n = len(means)
    if n < 2:
        return n, None, None
    m = sum(means) / n
    se = math.sqrt(sum((x - m) ** 2 for x in means) / (n - 1) / n)
    return n, m, m - hold_read.tcrit(n - 1, "0.95") * se


def main(argv=None):
    ap = argparse.ArgumentParser(description=__doc__.splitlines()[0])
    ap.add_argument("arms")
    ap.add_argument("panel")
    ap.add_argument("--arm", default="n")
    ap.add_argument("--control", default="c")
    ap.add_argument("--copy", default="aa")
    ap.add_argument("--max-skip-rise", type=float, default=5.0)
    ap.add_argument("--out", required=True)
    a = ap.parse_args(argv)
    form = groups(a.panel)
    cells = hold_read.read(a.arms)
    vc, va, rise = defaultdict(list), defaultdict(list), defaultdict(list)
    for robot, cell in cells.items():
        f = form.get(robot)
        if f is None:
            continue
        _, mc, _ = hold_read.versus(cell, a.arm, a.control)
        _, ma, _ = hold_read.versus(cell, a.arm, a.copy)
        if mc is None or ma is None:
            continue
        vc[f].append(mc)
        va[f].append(ma)
        sa, sc = hold_read.SKIPS.get((robot, a.arm)), hold_read.SKIPS.get((robot, a.control))
        if sa and sc:
            rise[f].append(sum(sa) / len(sa) - sum(sc) / len(sc))
    held = 0
    with open(a.out, "w") as f:
        f.write("# %s against %s and %s, by form group\n\n" % (a.arm, a.control, a.copy))
        f.write("A group HOLDS when both 95%% low ends are above zero and the arm skips at most %.1f turns a battle more than the control. Each robot counts once (its mean over its seeds).\n\n" % a.max_skip_rise)
        f.write("| group | robots | mean v %s | low end | mean v %s | low end | skips over control | rule |\n|---|---:|---:|---:|---:|---:|---:|---|\n" % (a.control, a.copy))
        for g in ("mover", "pair", "pair+power"):
            n, mc, lc = pooled(vc[g])
            _, ma, la = pooled(va[g])
            r = sum(rise[g]) / len(rise[g]) if rise[g] else None
            hold = lc is not None and la is not None and lc > 0 and la > 0 and (r is None or r <= a.max_skip_rise)
            held += hold
            f.write("| %s | %d | %s | %s | %s | %s | %s | %s |\n" % (g, n, hold_read.fmt(mc), hold_read.fmt(lc), hold_read.fmt(ma), hold_read.fmt(la), hold_read.fmt(r), "HOLD" if hold else "no"))
    print("%d of 3 groups hold" % held)
    return 0


if __name__ == "__main__":
    sys.exit(main())
