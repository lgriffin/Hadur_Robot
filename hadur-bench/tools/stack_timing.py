#!/usr/bin/env python3
"""When each arm reverses relative to the pass of the first, middle and last wave of a stack (read-only, no battles).

Usage: python3 tools/stack_timing.py ROWS.tsv BATTLES_DIR [--arms bb c] [--groups danger-classes-11dec.tsv] [--min-stack 3]
                                      [--lo -30 --hi 10] [--max-missing 0.05] [--out F]

ROWS.tsv is tools/bullet_rows.py output; BATTLES_DIR holds <opp>-<seed>-<arm>/truth.log.gz as the bench writes them.
Wave: a bullet that reached us (why hit or wall). Its pass tick is t0 - 1 + round(dist / speed) (t0 is the first tick the bullet is seen): when the expanding wave
reaches our distance at the near-fire snapshot, the same for hits and misses (the row's flight ends at the bullet's
disappearance, which for a miss is long after the pass). On hits the script prints how far that estimate sits from the
recorded end of the flight. A wave is in the air from t0 to its pass tick. Stack: for each wave, the tick of its life
with the most waves in the air; if that count is at least --min-stack, the waves in the air then form its stack. The wave
is FIRST if no wave of the stack passes strictly earlier, LAST if none passes strictly later, MIDDLE otherwise (ties
share the rank; a wave that is both is dropped). Reversal: our velocity changes sign over a tick pair with movement
either side. Offsets are reversal tick minus pass tick, in half-open 5-tick bins [lo, hi). A wave is QUIET when none of
our reversals falls in [pass-30, pass), whatever the chart bounds are. Opponents missing from either arm are dropped,
logs missing for more than --max-missing of the (arm, opponent, seed) battles stop the read with exit status 2.
"""
import argparse, collections, csv, gzip, os, sys
import numpy as np


def load_vel(path):
    v = collections.defaultdict(dict)
    with gzip.open(path, "rt") as f:
        for line in f:
            if not line.startswith("T,"):
                continue
            p = line.split(",", 8)
            v[int(p[1])][int(p[2])] = float(p[6])
    return v


def reversals(vt):
    out = []; prev = 0
    for t in sorted(vt):
        s = 1 if vt[t] > 0.01 else -1 if vt[t] < -0.01 else 0
        if s and prev and s != prev:
            out.append(t)
        if s:
            prev = s
    return out


def ranks(ws, min_stack):
    """ws: list of (t0, tpass, hit, revs). Returns {index: 'first'|'middle'|'last'} for waves in a stack of >= min_stack."""
    ev = sorted(set(w[0] for w in ws))
    best = {}
    for i, (t0, tp, _, _) in enumerate(ws):
        cnt = -1; at = None
        for t in [t0] + [e for e in ev if t0 < e <= tp]:
            act = [j for j, w in enumerate(ws) if w[0] <= t <= w[1]]
            if len(act) > cnt:
                cnt, at = len(act), act
        best[i] = at if cnt >= min_stack else None
    out = {}
    for i, st in best.items():
        if st is None:
            continue
        tp = ws[i][1]
        earlier = any(ws[j][1] < tp for j in st); later = any(ws[j][1] > tp for j in st)
        if not earlier and not later:
            continue
        out[i] = "first" if not earlier else "last" if not later else "middle"
    return out


def main():
    ap = argparse.ArgumentParser()
    ap.add_argument("rows"); ap.add_argument("battles")
    ap.add_argument("--arms", nargs="+", default=["bb", "c"]); ap.add_argument("--min-stack", type=int, default=3)
    ap.add_argument("--groups"); ap.add_argument("--lo", type=int, default=-30); ap.add_argument("--hi", type=int, default=10)
    ap.add_argument("--max-missing", type=float, default=0.05); ap.add_argument("--out")
    a = ap.parse_args()
    groups = {}
    if a.groups:
        for r in csv.DictReader(open(a.groups, newline=""), delimiter="\t"):
            groups[r["opp"].replace(" ", "_")] = r["group"]
    waves = collections.defaultdict(list); diff = []; seen_seed = set(); seen_opp = set()
    with open(a.rows, newline="") as f:
        for r in csv.DictReader(f, delimiter="\t"):
            if r["arm"] in a.arms and (not groups or r["opp"].replace(" ", "_") in groups):
                seen_seed.add(r["seed"]); seen_opp.add(r["opp"])
            if r["arm"] not in a.arms or r["why"] not in ("hit", "wall"):
                continue
            if groups and r["opp"].replace(" ", "_") not in groups:
                continue
            t0 = int(r["t0"]); vb = 20 - 3 * float(r["pow"])
            tp = t0 - 1 + int(round(float(r["dist"]) / vb))  # t0 is the first tick the bullet is seen, one speed step after the fire tick
            if r["why"] == "hit":
                diff.append(abs(t0 + int(r["flight"]) - tp))
            waves[(r["arm"], r["opp"], r["seed"], r["round"])].append((t0, tp, r["why"] == "hit", float(r["revs"])))
    opps = {arm: {k[1] for k in waves if k[0] == arm} for arm in a.arms}
    common = set.intersection(*opps.values()) if all(opps.values()) else set()
    dropped = set.union(*opps.values()) - common if opps else set()
    waves = {k: v for k, v in waves.items() if k[1] in common}
    # an opponent with no usable log at all in one arm leaves the paired set
    for o in list(common):
        for arm in a.arms:
            if not any(os.path.exists(os.path.join(a.battles, "%s-%s-%s" % (o, sd, arm), "truth.log.gz")) for sd in seen_seed):
                common.discard(o); dropped.add(o); break
    waves = {k: v for k, v in waves.items() if k[1] in common}
    battles = sorted((arm, o, sd) for arm in a.arms for o in seen_opp for sd in seen_seed)  # roster: every opponent and seed the rows file mentions, in every arm
    missing = [b for b in battles if not os.path.exists(os.path.join(a.battles, "%s-%s-%s" % (b[1], b[2], b[0]), "truth.log.gz"))]
    out = ["coverage: %d opponents in both arms (%d dropped for one arm only), %d (arm, opponent, seed) battles, %d without a truth log" % (
        len(common), len(dropped), len(battles), len(missing))]
    if diff:
        out.append("pass tick estimate v recorded end of flight on hits: mean abs difference %.2f ticks, share within 2 ticks %.3f" % (np.mean(diff), np.mean(np.array(diff) <= 2)))
    if battles and len(missing) / len(battles) > a.max_missing:
        print("\n".join(out)); print("too many missing truth logs: finish the upstream scan first", file=sys.stderr); sys.exit(2)
    edges = list(range(a.lo, a.hi, 5))
    acc = collections.defaultdict(lambda: {"n": 0, "hist": np.zeros(len(edges)), "spd": [], "revpf": [], "quiet": [0, 0, 0, 0]})
    cur_key = None; vel = None
    for (arm, opp, seed, rnd), ws in sorted(waves.items()):
        if len(ws) < a.min_stack:
            continue
        if (arm, opp, seed) != cur_key:
            cur_key = (arm, opp, seed)
            p = os.path.join(a.battles, "%s-%s-%s" % (opp, seed, arm), "truth.log.gz")
            vel = load_vel(p) if os.path.exists(p) else None
        if vel is None or int(rnd) not in vel:
            continue
        vt = vel[int(rnd)]; rev = reversals(vt)
        for i, pos in ranks(ws, a.min_stack).items():
            t0, tp, h, rv = ws[i]
            offs = [t - tp for t in rev]
            quiet = not any(-30 <= o < 0 for o in offs)
            for lab in ("all", groups.get(opp, "-")):
                c = acc[(lab, pos, arm)]
                c["n"] += 1
                for o in offs:
                    if a.lo <= o < a.hi:
                        c["hist"][(o - a.lo) // 5] += 1
                if tp in vt: c["spd"].append(abs(vt[tp]))
                c["revpf"].append(rv)
                q = c["quiet"]
                if quiet: q[0] += 1; q[1] += h
                else: q[2] += 1; q[3] += h
    labs = ["all"] + sorted(set(groups.values()))
    for lab in labs:
        out.append("")
        out.append("== %s: reversals per wave in 5-tick bins [start, start+5), clipped at the chart end, of reversal tick minus pass tick" % lab)
        out.append("%-7s %-4s %6s " % ("rank", "arm", "waves") + " ".join("%6d" % e for e in edges) + "   |spd| revs/flt   hit  quiet")
        for pos in ("first", "middle", "last"):
            for arm in a.arms:
                c = acc.get((lab, pos, arm))
                if not c or not c["n"]: continue
                out.append("%-7s %-4s %6d " % (pos, arm, c["n"]) + " ".join("%6.3f" % (x / c["n"]) for x in c["hist"]) +
                           "   %5.2f  %5.2f  %.4f  %.3f" % (np.mean(c["spd"]) if c["spd"] else float("nan"), np.mean(c["revpf"]),
                                                          (c["quiet"][1] + c["quiet"][3]) / c["n"], c["quiet"][0] / c["n"]))
        out.append("hit rate of stack waves, quiet (no reversal in the 30 ticks before the pass) v reversed, [n]")
        for arm in a.arms:
            q = [0, 0, 0, 0]
            for pos in ("first", "middle", "last"):
                c = acc.get((lab, pos, arm))
                if c: q = [x + y for x, y in zip(q, c["quiet"])]
            if q[0] + q[2]:
                out.append("  %-4s quiet %.4f [%d]  reversed %.4f [%d]" % (arm, q[1] / max(q[0], 1), q[0], q[3] / max(q[2], 1), q[2]))
    print("\n".join(out))
    if a.out:
        open(a.out, "w").write("\n".join(out) + "\n")


if __name__ == "__main__":
    main()
