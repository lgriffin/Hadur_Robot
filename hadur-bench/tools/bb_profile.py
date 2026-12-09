#!/usr/bin/env python3
"""Where each robot plays: distance to the enemy, distance to the nearest wall and speed, per opponent and arm.

  python3 tools/bb_profile.py WORK OUT.tsv ARM [ARM ...]

WORK is a bench out dir with arms.tsv and battles/<opponent>-<seed>-<arm>/truth.log.gz. One row per opponent with, for
each arm, the mean distance (px), mean distance to the nearest wall (px), the share of ticks within 100 px of a wall,
and the mean speed (px a tick), over the ok battles of the arm. A read of existing truth logs: no battle runs.
An opponent is named as its battle folders name it (Opponent.slug(): every run of other characters than letters,
digits and dots becomes one underscore), so a name with a hyphen in it is matched to its arms.tsv rows too.
"""
import collections
import csv
import glob
import gzip
import math
import os
import re
import sys


def slug(name):
    """The opponent's name as the bench writes it into a battle folder's name (Opponent.slug())."""
    return re.sub(r"[^A-Za-z0-9.]+", "_", name)


def main():
    if len(sys.argv) < 4:
        sys.exit(__doc__)
    work, out, arms = sys.argv[1], sys.argv[2], sys.argv[3:]
    ok = set()
    with open(os.path.join(work, "arms.tsv")) as f:
        for r in csv.DictReader(f, delimiter="\t"):
            if r["ok"].lower() in ("1", "true"):
                ok.add((slug(r["opponent"]), r["seed"], r["arm"]))
    acc = collections.defaultdict(lambda: collections.defaultdict(list))
    for arm in arms:
        for d in sorted(glob.glob(os.path.join(work, "battles", "*-%s" % arm))):
            name, seed, _ = os.path.basename(d).rsplit("-", 2)
            tl = os.path.join(d, "truth.log.gz")
            if (name, seed, arm) not in ok or not os.path.exists(tl):
                continue
            n = ds = ws = sp = near = 0
            try:
                with gzip.open(tl, "rt") as f:
                    for line in f:
                        if not line.startswith("T,"):
                            continue
                        p = line.split(",")
                        x, y, v = float(p[3]), float(p[4]), abs(float(p[6]))
                        w = min(x, y, 800 - x, 600 - y)
                        ds += math.hypot(x - float(p[8]), y - float(p[9]))
                        ws += w
                        sp += v
                        near += w < 100
                        n += 1
            except (EOFError, ValueError, IndexError):
                pass
            if n:
                acc[name][arm].append((ds / n, ws / n, near / n, sp / n))
    if not acc:
        sys.exit("bb_profile: no truth log read under %s" % work)
    cols = ["dist", "wall", "near100", "speed"]
    with open(out, "w") as o:
        o.write("opp\t" + "\t".join("%s_%s" % (c, a) for a in arms for c in cols) + "\tbattles\n")
        for name in sorted(acc):
            cells = []
            for a in arms:
                rs = acc[name].get(a, [])
                for i in range(4):
                    cells.append("%.3f" % (sum(r[i] for r in rs) / len(rs)) if rs else "")
            o.write("%s\t%s\t%d\n" % (name, "\t".join(cells), min(len(acc[name].get(a, [])) for a in arms)))
    print("opponents %d" % len(acc))


if __name__ == "__main__":
    main()
