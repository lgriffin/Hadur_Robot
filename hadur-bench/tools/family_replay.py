#!/usr/bin/env python3
"""Stage 0c of the movement rebuild plan: family replay.

    python3 tools/family_replay.py WORKDIR --arm aes [--every 6] [--jobs 8] [--out REPORT.md]

WORKDIR is a bench run of `aesrec` builds with truth logs on. For a sample of real waves (each matched to its
bullet, aes_rank.join_battle) it starts from our true state at the surf's first rating of the wave (position,
heading, velocity from the truth log) and simulates, with Robocode's own acceleration and turn limits, two sets
of plans over the bullet's flight:
  three options: orbit clockwise, orbit counter-clockwise, brake and stop (what the surf chooses between today);
  the family: a first direction, then up to two reversals at ticks placed every 4 ticks inside the flight and at
  least 8 apart, driving at impact (the CPS design; the three orbit/stop options are members).
Each plan ends at some angle from the wave's source. A plan is scored by a kernel density of the guess-factors of
the bullets this opponent fired earlier in the same battle (a lower density means safer), the plan with the least
density in each set is chosen, and it is a plan-hit when the real bullet's heading lies within a bot's half width
of where that plan ends. Reported per opponent: plan-hit rate of the three-option choice and of the family choice,
and of the best plan in each set with hindsight (the ceiling on what any scorer could do).

Limits, in the spirit of the plan: the enemy's aim is held fixed (it was shaped by our real movement), so a gain
here is an upper bound; one view only; walls clip a plan (the surf bends along them); a single wave is scored,
not two. Read ratios between the sets, not the absolute rates.
"""
import argparse
import gzip
import math
import os
import re
import sys
from collections import defaultdict
from multiprocessing import Pool

sys.path.insert(0, os.path.join(os.path.dirname(os.path.abspath(__file__)), "..", "..", "data", "tools"))
import aes_rank as A  # noqa: E402

W, H, MARGIN = 800.0, 600.0, 18.0
HALF_BOT = 18.0
BW = 0.12  # kernel width in guess-factor units


def norm(a):
    while a > math.pi:
        a -= 2 * math.pi
    while a < -math.pi:
        a += 2 * math.pi
    return a


def read_states(path):
    """{(round, tick): (x, y, heading_rad, velocity)} of us."""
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
                        out[(int(p[1]), int(p[2]))] = (float(p[3]), float(p[4]), math.radians(float(p[5])),
                                                       float(p[6]))
        except (EOFError, OSError, ValueError):
            pass
    return out


def step(x, y, h, v, sx, sy, want_lat):
    """One tick: steer to the orbit tangent, accelerate towards want_lat * 8 (signed along the tangent)."""
    theta = math.atan2(x - sx, y - sy)
    tan = theta + math.pi / 2
    fwd = math.cos(norm(h - tan)) >= 0
    target_h = tan if fwd else tan + math.pi
    sign = 1.0 if fwd else -1.0  # v > 0 along target_h is clockwise when fwd
    desired = want_lat * 8.0 * sign if want_lat != 0 else 0.0
    # steering
    tr = math.radians(10.0 - 0.75 * abs(v))
    d = norm(target_h - h)
    h += max(-tr, min(tr, d))
    # velocity: Robocode's limits. Speeding up adds 1 a tick, braking removes 2; reversing brakes to zero and the
    # time left over in the tick is spent accelerating the other way.
    if desired > v:
        if v >= 0:
            v = min(desired, v + 1.0)
        else:
            if v + 2.0 <= 0:
                v += 2.0
            else:
                t = -v / 2.0
                v = min(desired, 1.0 * (1.0 - t))
    elif desired < v:
        if v <= 0:
            v = max(desired, v - 1.0)
        else:
            if v - 2.0 >= 0:
                v = max(desired, v - 2.0)
            else:
                t = v / 2.0
                v = max(desired, -1.0 * (1.0 - t))
    nx = x + v * math.sin(h)
    ny = y + v * math.cos(h)
    if not (MARGIN <= nx <= W - MARGIN and MARGIN <= ny <= H - MARGIN):
        # stop where the heading meets the wall, as the movement predictor does
        f = 1.0
        if v * math.sin(h) > 0 and nx > W - MARGIN:
            f = min(f, (W - MARGIN - x) / (nx - x))
        if v * math.sin(h) < 0 and nx < MARGIN:
            f = min(f, (MARGIN - x) / (nx - x))
        if v * math.cos(h) > 0 and ny > H - MARGIN:
            f = min(f, (H - MARGIN - y) / (ny - y))
        if v * math.cos(h) < 0 and ny < MARGIN:
            f = min(f, (MARGIN - y) / (ny - y))
        f = max(0.0, f)
        nx, ny = x + (nx - x) * f, y + (ny - y) * f
        v = 0.0
    x, y = nx, ny
    return x, y, h, v


def plan_end(state, src, speed, lat_of_tick, elapsed=0):
    """Ending (angle from source, distance) of a plan on a bullet of the given speed."""
    x, y, h, v = state
    sx, sy = src
    t0 = 0
    for k in range(1, 100):
        x, y, h, v = step(x, y, h, v, sx, sy, lat_of_tick(k))
        d = math.hypot(x - sx, y - sy)
        if (k + elapsed) * speed >= d - 18:
            return math.atan2(x - sx, y - sy), d, k
    return math.atan2(x - sx, y - sy), math.hypot(x - sx, y - sy), 99


def family(T):
    """The three-option set and the family as lists of lat(k) functions, as (name, fn)."""
    opts = [("cw", lambda k: 1), ("ccw", lambda k: -1), ("stop", lambda k: 0)]
    fam = []
    for first in (1, -1):
        for t1 in range(4, T, 4):
            fam.append((first, (t1,)))
            for t2 in range(t1 + 8, T, 4):
                fam.append((first, (t1, t2)))
    plans = []
    for first, ts in fam:
        def fn(k, first=first, ts=ts):
            return first * (-1) ** sum(1 for t in ts if k > t)
        plans.append(fn)
    return opts, plans


def kernel(prior, gf):
    s = 0.0
    for g in prior:
        z = (gf - g) / BW
        s += math.exp(-0.5 * z * z)
    return s


def work(args):
    dirpath, slug, every = args
    rows, _ = A.join_battle(dirpath)
    states = read_states(os.path.join(dirpath, "truth.log.gz"))
    prior = []
    out = []
    for n, (rec, heading, power) in enumerate(rows):
        key = (rec["round"], rec["tick"])
        st = states.get(key)
        speed = 20.0 - 3.0 * power
        if st is None:
            continue
        sx, sy = rec["sx"], rec["sy"]
        d0 = math.hypot(st[0] - sx, st[1] - sy)
        base = math.atan2(st[0] - sx, st[1] - sy)
        mea = math.asin(min(1.0, 8.0 / speed))
        # lateral direction of motion now (sign of d(angle)/dt)
        vlat = st[3] * math.sin(st[2] - base)
        dirn = 1.0 if vlat >= 0 else -1.0
        off_b = norm(heading - base)
        gf_b = max(-1.5, min(1.5, off_b / mea * dirn))
        if len(prior) >= 6 and n % every == 0:
            opts, plans = family(max(8, int(d0 / speed)))
            res = []
            for name, fn in opts + [("fam", p) for p in plans]:
                ang, d, k = plan_end(st[:4], (sx, sy), speed, fn, max(0, rec["tick"] - rec["fire"]))
                off = norm(ang - base)
                gf = max(-1.5, min(1.5, off / mea * dirn))
                hit = abs(norm(heading - ang)) * d <= HALF_BOT
                res.append((name, kernel(prior, gf), hit))
            o3 = res[:3]
            fa = res[:3] + res[3:]
            c3 = min(o3, key=lambda r: r[1])
            cf = min(fa, key=lambda r: r[1])
            out.append((slug, c3[2], cf[2], not all(r[2] for r in o3), not all(r[2] for r in fa),
                        0, 0))
        prior.append(gf_b)
    return out


def main():
    ap = argparse.ArgumentParser()
    ap.add_argument("work")
    ap.add_argument("--arm", default="aes")
    ap.add_argument("--every", type=int, default=6)
    ap.add_argument("--jobs", type=int, default=4)
    ap.add_argument("--out")
    a = ap.parse_args()
    base = os.path.join(a.work, "battles")
    tasks = []
    for name in sorted(os.listdir(base)):
        m = re.match(r"(.+)-(\d+)-%s$" % re.escape(a.arm), name)
        if m:
            tasks.append((os.path.join(base, name), m.group(1), a.every))
    per = defaultdict(lambda: [0, 0, 0, 0, 0])
    with Pool(a.jobs) as pool:
        for rows in pool.imap_unordered(work, tasks):
            for slug, h3, hf, avoid3, avoidf, _, _ in rows:
                s = per[slug]
                s[0] += 1
                s[1] += 1 if h3 else 0
                s[2] += 1 if hf else 0
                s[3] += 1 if avoid3 else 0   # waves where some three-option plan avoids the bullet (hindsight)
                s[4] += 1 if avoidf else 0   # same for the family
    lines = ["| opponent | waves | plan-hit, three options | plan-hit, family | cut | hindsight avoidable 3 / family |",
             "|---|---:|---:|---:|---:|---:|"]
    tot = [0] * 5
    for o, s in sorted(per.items()):
        n = max(1, s[0])
        lines.append("| %s | %d | %.1f%% | %.1f%% | %+.0f%% | %.0f%% / %.0f%% |" % (
            o, s[0], 100.0 * s[1] / n, 100.0 * s[2] / n, 100.0 * (s[2] - s[1]) / max(1, s[1]),
            100.0 * s[3] / n, 100.0 * s[4] / n))
        for i in range(5):
            tot[i] += s[i]
    n = max(1, tot[0])
    head = ("All %d sampled waves: plan-hit three options %.1f%%, family %.1f%% (change %+.0f%%); a plan that avoids "
            "the real bullet exists in hindsight on %.0f%% of waves for the three options, %.0f%% for the family.\n\n"
            % (tot[0], 100.0 * tot[1] / n, 100.0 * tot[2] / n, 100.0 * (tot[2] - tot[1]) / max(1, tot[1]),
               100.0 * tot[3] / n, 100.0 * tot[4] / n))
    text = head + "\n".join(lines) + "\n"
    if a.out:
        open(a.out, "w").write(text)
    print(text)


if __name__ == "__main__":
    main()
