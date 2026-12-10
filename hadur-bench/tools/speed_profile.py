#!/usr/bin/env python3
"""How each arm drives while an enemy bullet is in the air: speed, stops, braking and reversals, by outcome.

  python3 tools/speed_profile.py WORK CONTROL OUT.md [--arms A B ...] [--min-power 0.5] [--jobs 4] [--per-robot OUT.tsv]

WORK is a bench out dir (arms.tsv, battles/<opponent>-<seed>-<arm>/truth.log.gz). For every enemy bullet of at least
--min-power that hit us or missed (wall, or passed us) the truth log's velocity of ours is read from the tick it was fired
(tools/bullet_rows.py gives its fire tick and flight) to the tick it was gone:
  fire     our speed |v| the tick it was fired, px/tick
  mean     our mean speed over the flight
  full     the share of flight ticks at 7.5 or more, stopped the share under 1, brake the share where |v| fell by 0.5 or more
  rev      reversals (v changes sign, a stop between counting) per flight
  first5   our mean speed over the first five ticks of the flight, and the share of flights that brake or reverse in them
  pre      our mean speed over the ten ticks before the fire
OUT.md has one table per feature set: for each arm the mean over opponents (every opponent weighs the same) for all
bullets, for those that hit and for those that missed, and the arm's difference from CONTROL. The read says whether the
leaders drive our three options (full speed either way, stop) differently: a different mix of full speed, stops and brakes
and a different reversal rate. --per-robot also writes one row per opponent and arm: its flights and the mean of each
feature over all of them, for a read that needs a robot's own stops and speed (tools/posture_read.py). Battles the bench
marked failed or whose truth log cannot be read are left out; the tool stops with an error when the control or every
other arm has no bullets.
"""
import argparse
import collections
import csv
import gzip
import io
import multiprocessing
import os
import re
import sys

HERE = os.path.dirname(os.path.abspath(__file__))
PRE = 10
FEATURES = ["fire", "mean", "full", "stopped", "brake", "rev", "first5", "first5_change", "pre"]


def features(v, t0, flight):
    """Feature dict for a flight from the speed series v (tick -> signed velocity), or None without the ticks."""
    ticks = [t for t in range(t0, t0 + max(1, flight) + 1) if t in v]
    if len(ticks) < 2 or t0 not in v:
        return None
    sp = [abs(v[t]) for t in ticks]
    first = ticks[:6]  # the fire tick and the five after it
    pre = [abs(v[t]) for t in range(t0 - PRE, t0) if t in v]
    br = sum(1 for a, b in zip(ticks, ticks[1:]) if abs(v[b]) <= abs(v[a]) - 0.5)
    rev, last = 0, 0
    for t in ticks:
        if v[t] != 0:
            if last and v[t] * last < 0:
                rev += 1
            last = v[t]
    f5 = [abs(v[t]) for t in first[1:]] or [sp[0]]
    change = any(abs(abs(v[b]) - abs(v[a])) >= 0.5 or v[a] * v[b] < 0 for a, b in zip(first, first[1:]))
    n = len(ticks)
    return {"fire": sp[0], "mean": sum(sp) / n, "full": sum(1 for s in sp if s >= 7.5) / n,
            "stopped": sum(1 for s in sp if s < 1) / n, "brake": br / (n - 1), "rev": float(rev),
            "first5": sum(f5) / len(f5), "first5_change": 1.0 if change else 0.0,
            "pre": sum(pre) / len(pre) if pre else float("nan")}


def read_speeds(path):
    """{round: {tick: signed velocity of ours}} from a truth log."""
    out = collections.defaultdict(dict)
    with gzip.open(path, "rt") as f:
        for line in f:
            if not line.startswith("T,"):
                continue
            p = line.split(",", 8)
            out[int(p[1])][int(p[2])] = float(p[6])
    return out


def battle_features(job):
    path, arm, opp, min_power = job
    import bullet_rows
    buf = io.StringIO()
    buf.write("\t".join(bullet_rows.HDR) + "\n")
    try:
        bullet_rows.run(path, arm, opp, "0", buf)
        speeds = read_speeds(path)
    except (OSError, EOFError, ValueError, IndexError, KeyError) as e:
        sys.stderr.write("%s: %r (left out)\n" % (path, e))
        return []
    buf.seek(0)
    out = []
    for r in csv.DictReader(buf, delimiter="\t"):
        if r["why"] == "gone" or float(r["pow"]) < min_power:
            continue
        # t0 is the tick the bullet was first seen; it was fired the tick before
        f = features(speeds.get(int(r["round"]), {}), int(r["t0"]) - 1, int(float(r["flight"])) + 1)
        if f is not None:
            out.append((opp, arm, r["why"] == "hit", f))
    return out


def norm(name):
    return re.sub(r"[^A-Za-z0-9.]+", "_", name)  # as Opponent.slug()


def failed(work):
    bad = set()
    try:
        with open(os.path.join(work, "arms.tsv"), encoding="utf-8") as f:
            for r in csv.DictReader(f, delimiter="\t"):
                if r.get("ok") != "true":
                    bad.add((norm(r["opponent"]), r["seed"], r["arm"]))
    except OSError:
        pass
    return bad


def work_features(work, arms, min_power, jobs):
    bd = os.path.join(work, "battles")
    bad = failed(work)
    todo = []
    for name in sorted(os.listdir(bd)):
        m = re.match(r"(.*)-(\d+)-(\w+)$", name)
        path = os.path.join(bd, name, "truth.log.gz")
        if not m or (arms and m.group(3) not in arms) or (norm(m.group(1)), m.group(2), m.group(3)) in bad:
            continue
        if not os.path.exists(os.path.join(bd, name, "result.csv")) or not os.path.exists(path):
            continue
        todo.append((path, m.group(3), m.group(1), min_power))
    acc = collections.defaultdict(lambda: [0, 0.0])  # (opp, arm, outcome, feature) -> [n, sum]
    sys.path.insert(0, HERE)
    with multiprocessing.Pool(jobs) as pool:
        for rows in pool.imap_unordered(battle_features, todo, chunksize=2):
            for opp, arm, hit, f in rows:
                for outcome in ("all", "hit" if hit else "miss"):
                    for k, x in f.items():
                        if x == x:
                            a = acc[(opp, arm, outcome, k)]
                            a[0] += 1
                            a[1] += x
    return acc


def means(acc, arm, outcome, feature, opps, ctrl=None):
    """Mean over the opponents with data; with ctrl, only those where the control has data too (paired)."""
    def has(a, o):
        return acc.get((o, a, outcome, feature), [0])[0]
    v = [acc[(o, arm, outcome, feature)][1] / acc[(o, arm, outcome, feature)][0]
         for o in opps if has(arm, o) and (ctrl is None or has(ctrl, o))]
    return sum(v) / len(v) if v else None


def write_md(path, acc, ctrl):
    arms = sorted({k[1] for k in acc}, key=lambda a: (a != ctrl, a))
    by_arm = {a: {k[0] for k in acc if k[1] == a and k[3] == "fire" and k[2] == "all"} for a in arms}
    opps = sorted(set.intersection(*by_arm.values())) if arms else []
    lines = ["# Speed and stops while an enemy bullet is in the air", "",
             "Control %s. Mean over the %d opponents every arm has (each weighs the same; hit and miss columns use only the opponents where both the arm and the control have such bullets); speeds in px/tick, shares and "
             "rates per flight." % (ctrl, len(opps)), ""]
    for outcome in ("all", "hit", "miss"):
        head = ["feature"] + [a if a == ctrl else "%s | %s - %s" % (a, a, ctrl) for a in arms]
        lines += ["## %s bullets" % outcome, "", "| " + " | ".join(head) + " |",
                  "|---|" + "".join("---:|" if a == ctrl else "---:|---:|" for a in arms)]
        for feat in FEATURES:
            base = means(acc, ctrl, outcome, feat, opps)
            cells = []
            for a in arms:
                m = means(acc, a, outcome, feat, opps, None if a == ctrl else ctrl)
                if a != ctrl:
                    base = means(acc, ctrl, outcome, feat, opps, a)
                if m is None:
                    cells.append("-" if a == ctrl else "- | -")
                elif a == ctrl:
                    cells.append("%.3f" % m)
                else:
                    cells.append("%.3f | %+.3f" % (m, m - base) if base is not None else "%.3f | -" % m)
            lines.append("| %s | %s |" % (feat, " | ".join(cells)))
        lines.append("")
    with open(path, "w", encoding="utf-8") as f:
        f.write("\n".join(lines) + "\n")


def write_per_robot(path, acc):
    """One row per opponent and arm: flights, and the mean of each feature over all of that arm's flights."""
    keys = sorted({(k[0], k[1]) for k in acc if k[2] == "all"})
    with open(path, "w", encoding="utf-8", newline="") as f:
        w = csv.writer(f, delimiter="\t", lineterminator="\n")
        w.writerow(["opp", "arm", "flights"] + FEATURES)
        for opp, arm in keys:
            cells = []
            for feat in FEATURES:
                n, total = acc.get((opp, arm, "all", feat), [0, 0.0])
                cells.append("%.3f" % (total / n) if n else "")
            w.writerow([opp, arm, acc.get((opp, arm, "all", "fire"), [0])[0]] + cells)


def main():
    ap = argparse.ArgumentParser()
    ap.add_argument("work")
    ap.add_argument("control")
    ap.add_argument("out")
    ap.add_argument("--arms", nargs="*")
    ap.add_argument("--min-power", type=float, default=0.5)
    ap.add_argument("--jobs", type=int, default=4)
    ap.add_argument("--per-robot", help="also write one row per opponent and arm to this TSV")
    a = ap.parse_args()
    arms = list(a.arms) if a.arms else None
    if arms is not None and a.control not in arms:
        arms = [a.control] + arms
    acc = work_features(a.work, arms, a.min_power, a.jobs)
    have = {k[1] for k in acc}
    missing = [x for x in (arms or []) if x not in have]
    if missing or a.control not in have or len(have) < 2:
        sys.exit("no bullets for control %s or for requested arm(s) %s in %s (arms seen: %s)" % (
            a.control, ", ".join(missing) or "any", a.work, ", ".join(sorted(have)) or "none"))
    write_md(a.out, acc, a.control)
    if a.per_robot:
        write_per_robot(a.per_robot, acc)


if __name__ == "__main__":
    main()
