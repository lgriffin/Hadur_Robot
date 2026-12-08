#!/usr/bin/env python3
"""MOVE-93 execution gap: how far the path we drive drifts from the plan the plan surf chose.

  python3 tools/plan_exec.py WORK ARM OUT.tsv [--lag-window 20]

WORK is a bench out dir (with arms.tsv and battles/<opponent>-<seed>-<arm>/ holding hadur.log and truth.log.gz); ARM
is the arm suffix of the battle directories. The arm must be built with mov.plan-trace=1 beside mov.plan, so hadur.log
carries one PLN record per tick the plan surf drives:
  round,turn,PLN,time,waveFireTime,origin,horizon,firstSide,flips,sideNow,destX,destY

A plan is the run of PLN ticks that share (round, wave, origin, flips). The plan orbits the wave's source, which is
where the enemy stood when it fired, so every bearing is taken from that fixed point (the enemy's truth position at the
wave's fire tick), never from the enemy as it moves. For each plan with at least 6 measurable ticks:
  agree      share of its ticks on which the side we moved (+1 clockwise round the source) equals the planned side
  agree_lag  the same with the plan shifted by the best lag of 0 to 6 ticks
  A planned reversal is one of the plan's own flip ticks that the plan was driving when due. It is
    ontime  followed, within 8 ticks, by an actual reversal to the planned side
    late    reversed to the planned side 9 to 40 ticks after the plan's tick
    wrong   the first reversal after it went to the wrong side
    missed  none within 40 ticks
  flip_lag   mean ticks from a planned reversal to the matching actual one (on time and late)
  unplanned  actual reversals on consecutive driven ticks that no planned flip lies within 6 ticks of, per plan
  arrive_px  our distance at the plan's last driven tick from the destination it held
Plans are tagged hit or dodged by whether their wave's bullet hit us (tools/bullet_rows.py, run here). Battles the
bench marked failed are left out. One row per opponent and for ALL, each also as |hit and |dodged. A second file,
OUT.arms.tsv, lists every arm of the run (the control too) with its battles and mean score share.
"""
import argparse
import collections
import csv
import glob
import gzip
import math
import os
import subprocess
import sys
import tempfile

ONTIME = 8
LATE = 40


def norm(a):
    while a > math.pi:
        a -= 2 * math.pi
    while a < -math.pi:
        a += 2 * math.pi
    return a


def key_name(opponent):
    return opponent.replace(" ", "_")


def read_truth(path):
    """round -> {tick: (mx, my, ex, ey)}: T,round,tick,me(x,y,heading,vel,energy),enemy(x,y,heading,vel,energy)"""
    out = collections.defaultdict(dict)
    with gzip.open(path, "rt") as f:
        for line in f:
            if not line.startswith("T,"):
                continue
            p = line.split(",")
            try:
                out[int(p[1])][int(p[2])] = (float(p[3]), float(p[4]), float(p[8]), float(p[9]))
            except (ValueError, IndexError):
                pass
    return out


def read_plans(path):
    """(round, wave, origin, flips, firstSide) -> list of (time, side, destX, destY, horizon)"""
    plans = collections.OrderedDict()
    with open(path, errors="replace") as f:
        for line in f:
            p = line.rstrip("\n").split(",")
            if len(p) < 12 or p[2] != "PLN":
                continue
            try:
                key = (int(p[0]), int(p[4]), int(p[5]), p[8], int(p[7]))
                plans.setdefault(key, []).append((int(p[3]), int(p[9]), float(p[10]), float(p[11]), int(p[6])))
            except ValueError:
                pass
    return plans


def source_of(tr, wave):
    """The wave's source: the enemy's position at the tick it fired."""
    for k in (0, 1, -1, 2, -2):
        s = tr.get(wave + k)
        if s:
            return s[2], s[3]
    return None


def side_at(tr, src, t):
    """+1 / -1 for the way we move round the source between t and t+1, None when we hardly move round it."""
    a, b = tr.get(t), tr.get(t + 1)
    if not a or not b:
        return None
    b0 = math.atan2(a[0] - src[0], a[1] - src[1])
    b1 = math.atan2(b[0] - src[0], b[1] - src[1])
    d = norm(b1 - b0)
    dist = math.hypot(a[0] - src[0], a[1] - src[1])
    if abs(d) * dist < 0.5:
        return None
    return 1 if d > 0 else -1


def load_arms(work):
    """arms.tsv: the ok battles of each arm as {(opponent_key, seed, arm)}, and every arm's rows for the arm table."""
    path = os.path.join(work, "arms.tsv")
    if not os.path.exists(path):
        sys.exit("plan_exec: %s is missing, so failed battles cannot be left out" % path)
    ok, rows = set(), collections.defaultdict(list)
    with open(path) as f:
        for r in csv.DictReader(f, delimiter="\t"):
            rows[r["arm"]].append(r)
            if r["ok"].lower() in ("1", "true"):
                ok.add((key_name(r["opponent"]), r["seed"], r["arm"]))
    return ok, rows


def hit_map(work, arm):
    """(opponent_key, seed, round, fireTick) -> why, from tools/bullet_rows.py on the arm's battles."""
    here = os.path.dirname(os.path.abspath(__file__))
    with tempfile.TemporaryDirectory() as tmp:
        out = os.path.join(tmp, "bullets.tsv")
        subprocess.run([sys.executable, os.path.join(here, "bullet_rows.py"), work, out], check=True,
                       stdout=subprocess.DEVNULL)
        why = {}
        with open(out) as bf:
            hdr = bf.readline().rstrip("\n").split("\t")
            ix = {h: i for i, h in enumerate(hdr)}
            for line in bf:
                f = line.rstrip("\n").split("\t")
                if f[ix["arm"]] == arm:
                    why[(f[ix["opp"]], f[ix["seed"]], int(f[ix["round"]]), int(f[ix["t0"]]))] = f[ix["why"]]
    return why


def measure(plan_key, ticks, tr, window):
    """One plan's figures, or None when it cannot be measured."""
    rnd, wave, origin, flips, first = plan_key
    src = source_of(tr, wave)
    if src is None:
        return None
    planned = {t: s for t, s, *_ in ticks}
    driven = sorted(planned)
    act = {t: side_at(tr, src, t) for t in range(driven[0], driven[-1] + LATE + 1)}
    valid = [t for t in driven if act.get(t) is not None]
    if len(valid) < 6:
        return None
    agree = sum(1 for t in valid if act[t] == planned[t]) / len(valid)
    best = 0.0
    for lag in range(7):
        m = [t for t in valid if (t - lag) in planned]
        if len(m) >= 6:
            best = max(best, sum(1 for t in m if act[t] == planned[t - lag]) / len(m))
    # actual reversals: the side changes between two measurable ticks at most 3 apart (any tick, for the planned flips)
    seq = [(t, act[t]) for t in sorted(act) if act[t] is not None]
    actual = []
    for (t0, s0), (t1, s1) in zip(seq, seq[1:]):
        if s1 != s0 and t1 - t0 <= 3:
            actual.append((t1, s1))
    pf = [] if flips == "-" else [origin + int(x) for x in flips.split(";")]
    # planned side after each planned flip, from the plan's own steady side sequence
    side_after = {}
    side = first
    for f in pf:
        side = -side
        side_after[f] = side
    out = collections.Counter()
    lags = []
    due = [f for f in pf if f in planned]
    for f in due:
        nxt = [(t, s) for t, s in actual if t >= f - 2]
        if not nxt:
            out["missed"] += 1
            continue
        t, s = nxt[0]
        if s != side_after[f] or t - f > LATE:
            out["wrong" if s != side_after[f] and t - f <= LATE else "missed"] += 1
        elif t - f <= ONTIME:
            out["ontime"] += 1
            lags.append(max(0, t - f))
        else:
            out["late"] += 1
            lags.append(t - f)
    d_last = driven[-1]
    unplanned = sum(1 for t, _ in actual if t <= d_last and t in planned
                    and not any(abs(t - f) <= 6 for f in pf))
    pos = tr.get(d_last)
    arrive = math.hypot(pos[0] - ticks[-1][2], pos[1] - ticks[-1][3]) if pos else None
    return {"agree": agree, "agree_lag": best, "due": len(due), "ontime": out["ontime"], "late": out["late"],
            "wrong": out["wrong"], "missed": out["missed"], "lag_sum": sum(lags), "lag_n": len(lags),
            "unplanned": unplanned, "arrive": arrive}


def main():
    ap = argparse.ArgumentParser()
    ap.add_argument("work")
    ap.add_argument("arm")
    ap.add_argument("out")
    ap.add_argument("--lag-window", type=int, default=20, help="unused beyond the fixed on-time (8) and late (40) bands")
    a = ap.parse_args()
    ok, arm_rows = load_arms(a.work)
    dirs = sorted(glob.glob(os.path.join(a.work, "battles", "*-%s" % a.arm)))
    if not dirs:
        sys.exit("plan_exec: no battle directories for arm %s under %s" % (a.arm, a.work))
    why = hit_map(a.work, a.arm)
    rows = collections.defaultdict(lambda: collections.defaultdict(float))
    skipped_failed = untagged = 0
    for d in dirs:
        name, seed, _ = os.path.basename(d).rsplit("-", 2)
        if (name, seed, a.arm) not in ok:
            skipped_failed += 1
            continue
        log, tl = os.path.join(d, "hadur.log"), os.path.join(d, "truth.log.gz")
        if not (os.path.exists(log) and os.path.exists(tl)):
            continue
        plans = read_plans(log)
        if not plans:
            continue
        truth = read_truth(tl)
        for key, ticks in plans.items():
            rnd, wave = key[0], key[1]
            if rnd not in truth:
                continue
            m = measure(key, ticks, truth[rnd], a.lag_window)
            if m is None:
                continue
            w = next((why[(name, seed, rnd, wave + k)] for k in (0, -1, 1) if (name, seed, rnd, wave + k) in why), None)
            tag = None if w is None else ("hit" if w == "hit" else "dodged")
            if tag is None:
                untagged += 1
            for base in (name, "ALL"):
                for k in ([base] + ([base + "|" + tag] if tag else [])):
                    r = rows[k]
                    r["plans"] += 1
                    for f in ("agree", "agree_lag", "due", "ontime", "late", "wrong", "missed", "lag_sum", "lag_n",
                              "unplanned"):
                        r[f] += m[f]
                    if m["arrive"] is not None:
                        r["arrive"] += m["arrive"]
                        r["arrive_n"] += 1
    if not rows.get("ALL") or rows["ALL"]["plans"] == 0:
        sys.exit("plan_exec: no plan could be measured (%d battle dirs, %d failed): check that arm %s carries "
                 "mov.plan-trace=1 and the truth log is on" % (len(dirs), skipped_failed, a.arm))
    with open(a.out, "w") as o:
        o.write("opp\tplans\tagree\tagree_lag\tplanned_flips\tontime\tlate\twrong\tmissed\tflip_lag\tunplanned_per_plan\t"
                "arrive_px\n")
        for k in sorted(rows, key=lambda k: (k.startswith("ALL"), k)):
            r = rows[k]
            n, due = r["plans"], r["due"]
            nan = float("nan")
            o.write("%s\t%d\t%.3f\t%.3f\t%d\t%.3f\t%.3f\t%.3f\t%.3f\t%.2f\t%.2f\t%.1f\n" % (
                k, n, r["agree"] / n, r["agree_lag"] / n, due,
                r["ontime"] / due if due else nan, r["late"] / due if due else nan,
                r["wrong"] / due if due else nan, r["missed"] / due if due else nan,
                r["lag_sum"] / r["lag_n"] if r["lag_n"] else nan, r["unplanned"] / n,
                r["arrive"] / r["arrive_n"] if r["arrive_n"] else nan))
    with open(a.out.rsplit(".", 1)[0] + ".arms.tsv", "w") as o:
        o.write("arm\tbattles\tok\tmean_score_share\n")
        for arm, rs in sorted(arm_rows.items()):
            good = [r for r in rs if r["ok"].lower() in ("1", "true")]
            o.write("%s\t%d\t%d\t%.4f\n" % (arm, len(rs), len(good),
                                             sum(float(r["score_share"]) for r in good) / len(good) if good else float("nan")))
    print("plans %d, failed battles left out %d, untagged %d" % (rows["ALL"]["plans"], skipped_failed, untagged))


if __name__ == "__main__":
    main()
