#!/usr/bin/env python3
"""MOVE-93 execution gap: how far the path we drive drifts from the plan the plan surf chose.

  python3 tools/plan_exec.py WORK ARM OUT.tsv [--lag-window 20]

WORK is a bench out dir whose battles hold hadur.log and truth.log.gz; ARM is the arm suffix of the battle
directories (name-<seed>-<arm>). The arm must be built with the config line dbg.plan-trace=1 beside mov.plan,
so hadur.log carries one PLN record per tick the plan surf drives:
  round,turn,PLN,time,waveFireTime,origin,horizon,firstSide,flips,sideNow,destX,destY

A plan is the run of PLN ticks that share (round, wave, origin, flips). For each plan of at least 6 driven ticks the
truth log gives the side we actually moved on (the sign of our bearing change round the enemy, +1 clockwise) and:
  agree      share of the plan's ticks the actual side equals the planned side
  agree_lag  the same with the plan shifted by the best lag of 0 to 6 ticks (the drive follows the plan late)
  flips_exec share of planned reversals followed by an actual reversal within the window
  flip_lag   mean ticks from a planned reversal to the actual one
  unplanned  actual reversals not within 6 ticks of a planned one, per plan
  arrive_px  our distance at the plan's last tick from the destination it held
One row per opponent plus an ALL row; flights = plans.
"""
import argparse
import collections
import glob
import gzip
import math
import os
import sys


def norm(a):
    while a > math.pi:
        a -= 2 * math.pi
    while a < -math.pi:
        a += 2 * math.pi
    return a


def read_truth(path):
    """round -> {tick: (mx, my, ex, ey)}"""
    out = collections.defaultdict(dict)
    with gzip.open(path, "rt") as f:
        for line in f:
            if not line.startswith("T,"):
                continue
            p = line.split(",")
            try:
                out[int(p[1])][int(p[2])] = (float(p[3]), float(p[4]), float(p[9]), float(p[10]))
            except (ValueError, IndexError):
                pass
    return out


def read_plans(path):
    """(round, wave, origin, flips) -> list of (time, side, destX, destY, horizon)"""
    plans = collections.OrderedDict()
    with open(path, errors="replace") as f:
        for line in f:
            p = line.rstrip("\n").split(",")
            if len(p) < 13 or p[2] != "PLN":
                continue
            try:
                rnd = int(p[0])
                t = int(p[3])
                key = (rnd, int(p[4]), int(p[5]), p[8], int(p[7]))
                plans.setdefault(key, []).append((t, int(p[9]), float(p[10]), float(p[11]), int(p[6])))
            except ValueError:
                pass
    return plans


def actual_sides(tr, t0, t1):
    """tick -> +1/-1 (None when we are not moving round the enemy)"""
    sides = {}
    for t in range(t0, t1):
        a, b = tr.get(t), tr.get(t + 1)
        if not a or not b:
            continue
        b0 = math.atan2(a[0] - a[2], a[1] - a[3])
        b1 = math.atan2(b[0] - b[2], b[1] - b[3])
        d = norm(b1 - b0)
        dist = math.hypot(a[0] - a[2], a[1] - a[3])
        sides[t] = None if abs(d) * dist < 0.5 else (1 if d > 0 else -1)
    return sides


def flips_of(seq):
    """ticks at which the side turns round (None ticks skipped)"""
    out, prev = [], None
    for t, s in seq:
        if s is None:
            continue
        if prev is not None and s != prev:
            out.append(t)
        prev = s
    return out


def main():
    ap = argparse.ArgumentParser()
    ap.add_argument("work")
    ap.add_argument("arm")
    ap.add_argument("out")
    ap.add_argument("--lag-window", type=int, default=20)
    ap.add_argument("--sign", type=int, default=1, help="-1 when the plan's clockwise is the compass's anticlockwise")
    a = ap.parse_args()
    rows = collections.defaultdict(lambda: collections.defaultdict(float))
    dirs = sorted(glob.glob(os.path.join(a.work, "battles", "*-%s" % a.arm)))
    if not dirs:
        sys.exit("no battle directories for arm %s under %s" % (a.arm, a.work))
    for d in dirs:
        log, tl = os.path.join(d, "hadur.log"), os.path.join(d, "truth.log.gz")
        if not (os.path.exists(log) and os.path.exists(tl)):
            continue
        name = os.path.basename(d).rsplit("-", 2)[0]
        plans = read_plans(log)
        if not plans:
            continue
        truth = read_truth(tl)
        for (rnd, wave, origin, flips, first), ticks in plans.items():
            if len(ticks) < 6 or rnd not in truth:
                continue
            tr = truth[rnd]
            t0, t1 = ticks[0][0], ticks[-1][0]
            act = actual_sides(tr, t0, t1 + 8)
            planned = {t: s * a.sign for t, s, *_ in ticks}
            seq = [(t, act.get(t)) for t in sorted(planned)]
            valid = [(t, s) for t, s in seq if s is not None]
            if len(valid) < 4:
                continue
            ag = sum(1 for t, s in valid if s == planned[t]) / len(valid)
            best = 0.0
            for lag in range(0, 7):
                m = [(t, s) for t, s in valid if (t - lag) in planned]
                if m:
                    best = max(best, sum(1 for t, s in m if s == planned[t - lag]) / len(m))
            pf = flips_of([(t, planned[t]) for t in sorted(planned)])
            af = flips_of([(t, act.get(t)) for t in range(t0, t1 + a.lag_window + 1)])
            used, lags = set(), []
            for f in pf:
                cand = [x for x in af if f <= x <= f + a.lag_window and x not in used]
                if cand:
                    used.add(cand[0])
                    lags.append(cand[0] - f)
            unplanned = sum(1 for x in af if x <= t1 and not any(abs(x - f) <= 6 for f in pf))
            last = ticks[-1]
            pos = tr.get(last[0])
            arrive = math.hypot(pos[0] - last[2], pos[1] - last[3]) if pos else float("nan")
            for key in (name, "ALL"):
                r = rows[key]
                r["plans"] += 1
                r["agree"] += ag
                r["agree_lag"] += best
                r["planned_flips"] += len(pf)
                r["exec_flips"] += len(lags)
                r["lag_sum"] += sum(lags)
                r["unplanned"] += unplanned
                if arrive == arrive:
                    r["arrive"] += arrive
                    r["arrive_n"] += 1
    with open(a.out, "w") as o:
        o.write("opp\tplans\tagree\tagree_lag\tplanned_flips\tflips_exec\tflip_lag\tunplanned_per_plan\tarrive_px\n")
        for k in sorted(rows, key=lambda k: (k == "ALL", k)):
            r = rows[k]
            n = r["plans"]
            o.write("%s\t%d\t%.3f\t%.3f\t%d\t%.3f\t%.2f\t%.2f\t%.1f\n" % (
                k, n, r["agree"] / n, r["agree_lag"] / n, r["planned_flips"],
                r["exec_flips"] / r["planned_flips"] if r["planned_flips"] else float("nan"),
                r["lag_sum"] / r["exec_flips"] if r["exec_flips"] else float("nan"),
                r["unplanned"] / n, r["arrive"] / r["arrive_n"] if r["arrive_n"] else float("nan")))
    print(open(a.out).read().splitlines()[-1])


if __name__ == "__main__":
    main()
