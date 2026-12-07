#!/usr/bin/env python3
"""Stage 0b of the movement rebuild plan: the execution gap.

    python3 tools/exec_gap.py WORKDIR [--out REPORT.md] [--px 36]

WORKDIR is a bench run of `aesrec` builds with truth logs on. For every real wave whose AES record matches an
enemy bullet (aes_rank.join_battle), compare where the surf's first rating of the wave planned to be (the
chosen option's plan interval, as angles from the wave's source) with where we really stood when the bullet
arrived (the truth log's position at the tick the bullet's flight reaches us). The gap is how far outside the
planned interval we ended, in pixels at that range; a wave is a miss of the plan when it is more than --px
(a bot width, 36). Reports the share per opponent and overall, and the hit rate on waves we ended inside and
outside the plan. The first rating is made when the wave is first seen, so some of the gap is honest
re-planning; the number says how much the first plan is worth, not that the surf is wrong.
"""
import argparse
import gzip
import math
import os
import re
import sys
from collections import defaultdict

sys.path.insert(0, os.path.join(os.path.dirname(os.path.abspath(__file__)), "..", "..", "data", "tools"))
import aes_rank as A  # noqa: E402

ACOSE_LOW, ACOSE_HIGH = 0, 1


def read_track(path):
    """{(round, tick): (x, y)} of our robot from the truth log."""
    out = {}
    try:
        f = gzip.open(path, "rt", encoding="utf-8")
    except OSError:
        return out
    with f:
        try:
            for line in f:
                if line.startswith("T,"):
                    p = line.split(",", 8)
                    if len(p) >= 8:
                        out[(int(p[1]), int(p[2]))] = (float(p[3]), float(p[4]))
        except (EOFError, OSError, ValueError):
            pass
    return out


def norm(a):
    while a > math.pi:
        a -= 2 * math.pi
    while a < -math.pi:
        a += 2 * math.pi
    return a


def wave_gap(rec, heading, power, track):
    """(gap px outside the chosen plan interval, planned hit by the bullet, range px) or None."""
    opt = rec["options"][rec["chosen"]]
    if opt is None:
        return None
    lo, hi = opt[1][ACOSE_LOW], opt[1][ACOSE_HIGH]
    if lo != lo or hi != hi:
        return None
    if hi < lo:
        lo, hi = hi, lo
    speed = 20.0 - 3.0 * power
    sx, sy = rec["sx"], rec["sy"]
    for k in range(1, 120):
        t = rec["fire"] + 1 + k
        pos = track.get((rec["round"], t))
        if pos is None:
            return None
        d = math.hypot(pos[0] - sx, pos[1] - sy)
        if (k + 1) * speed >= d - 18:
            ang = math.atan2(pos[0] - sx, pos[1] - sy)
            mid = 0.5 * (lo + hi)
            half = 0.5 * (hi - lo)
            off = abs(norm(ang - mid))
            out = max(0.0, off - half)
            planned_hit = abs(norm(heading - mid)) <= half
            return out * d, planned_hit, d
    return None


def main():
    ap = argparse.ArgumentParser()
    ap.add_argument("work")
    ap.add_argument("--out")
    ap.add_argument("--px", type=float, default=36.0)
    a = ap.parse_args()
    base = os.path.join(a.work, "battles")
    per = defaultdict(lambda: [0, 0, 0, 0, 0])  # waves, outside, plan-hit among inside, inside, plan-hit among outside
    allgaps = []
    for name in sorted(os.listdir(base)):
        m = re.match(r"(.+)-(\d+)-aes$", name)
        if m is None:
            continue
        bid = (m.group(1), int(m.group(2)), False)
        d = os.path.join(base, name)
        rows, _ = A.join_battle(d)
        if not rows:
            continue
        track = read_track(os.path.join(d, "truth.log.gz"))
        for rec, heading, power in rows:
            g = wave_gap(rec, heading, power, track)
            if g is None:
                continue
            gap, phit, rng = g
            s = per[bid[0]]
            s[0] += 1
            allgaps.append(gap)
            if gap > a.px:
                s[1] += 1
                s[4] += 1 if phit else 0
            else:
                s[3] += 1
                s[2] += 1 if phit else 0
    lines = ["| opponent | waves | ended > %.0f px outside the plan | plan-hit when inside | plan-hit when outside |" % a.px,
             "|---|---:|---:|---:|---:|"]
    tot = [0, 0, 0, 0, 0]
    for o, s in sorted(per.items(), key=lambda kv: -kv[1][1] / max(1, kv[1][0])):
        lines.append("| %s | %d | %.0f%% | %.1f%% | %.1f%% |" % (
            o, s[0], 100.0 * s[1] / s[0], 100.0 * s[2] / max(1, s[3]), 100.0 * s[4] / max(1, s[1])))
        for i in range(5):
            tot[i] += s[i]
    allgaps.sort()
    med = allgaps[len(allgaps) // 2] if allgaps else float("nan")
    head = ("All %d waves: %.1f%% end more than %.0f px outside the first plan (median gap %.1f px); plan-hit when "
            "inside %.1f%%, when outside %.1f%%.\n\n" % (
                tot[0], 100.0 * tot[1] / max(1, tot[0]), a.px, med, 100.0 * tot[2] / max(1, tot[3]),
                100.0 * tot[4] / max(1, tot[1])))
    text = head + "\n".join(lines) + "\n"
    if a.out:
        open(a.out, "w").write(text)
    print(text)


if __name__ == "__main__":
    main()
