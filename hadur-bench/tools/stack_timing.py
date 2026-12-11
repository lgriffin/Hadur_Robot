#!/usr/bin/env python3
"""When each arm reverses relative to the pass of the first, middle and last wave of a stack (read-only, no battles).

Usage: python3 tools/stack_timing.py ROWS.tsv BATTLES_DIR [--arms bb c] [--groups danger-classes-11dec.tsv] [--min-stack 3] [--lo -30 --hi 10] [--out F]

ROWS.tsv is tools/bullet_rows.py output; BATTLES_DIR holds <opp>-<seed>-<arm>/truth.log.gz as the bench writes them.
A wave is a bullet that reached us (why hit or wall). Its pass tick is t0 + flight. For each wave, the waves of the same
round whose in-air intervals overlap it form its stack; with at least --min-stack waves the wave is ranked first, middle
or last by pass tick. For each rank and arm it prints, per wave, the share with one of our reversals (our velocity changes
sign through a tick with movement either side) at each offset from the pass, in 5-tick bins, our mean |speed| at the pass,
and the share of waves with no reversal in the 30 ticks before the pass. Offsets are reversal tick minus pass tick.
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


def main():
    ap = argparse.ArgumentParser()
    ap.add_argument("rows"); ap.add_argument("battles")
    ap.add_argument("--arms", nargs="+", default=["bb", "c"]); ap.add_argument("--min-stack", type=int, default=3)
    ap.add_argument("--groups"); ap.add_argument("--lo", type=int, default=-30); ap.add_argument("--hi", type=int, default=10); ap.add_argument("--out")
    a = ap.parse_args()
    groups = {}
    if a.groups:
        for r in csv.DictReader(open(a.groups, newline=""), delimiter="\t"):
            groups[r["opp"].replace(" ", "_")] = r["group"]
    waves = collections.defaultdict(list); revs_of = {}
    with open(a.rows, newline="") as f:
        for r in csv.DictReader(f, delimiter="\t"):
            if r["arm"] not in a.arms or r["why"] not in ("hit", "wall"):
                continue
            if groups and r["opp"].replace(" ", "_") not in groups:
                continue
            t0 = int(r["t0"]); w = (t0, t0 + int(r["flight"]), r["why"] == "hit")
            waves[(r["arm"], r["opp"], r["seed"], r["round"])].append(w); revs_of[(r["arm"], r["opp"], r["seed"], r["round"], w)] = float(r["revs"])
    edges = list(range(a.lo, a.hi + 1, 5))
    nr = collections.defaultdict(lambda: [0, 0, 0, 0]); revpf = collections.defaultdict(list)
    hist = {}; spd = collections.defaultdict(list); norev = collections.defaultdict(list); hit = collections.defaultdict(list)
    cache = {}
    for (arm, opp, seed, rnd), ws in sorted(waves.items()):
        if len(ws) < a.min_stack:
            continue
        key = (arm, opp, seed)
        if key not in cache:
            p = os.path.join(a.battles, "%s-%s-%s" % (opp, seed, arm), "truth.log.gz")
            if not os.path.exists(p):
                cache[key] = None
            else:
                v = load_vel(p); cache[key] = v
        v = cache[key]
        if v is None or int(rnd) not in v:
            continue
        vt = v[int(rnd)]; rev = reversals(vt)
        for t0, tp, h in ws:
            stack = sorted(w for w in ws if w[0] <= tp and w[1] >= t0)
            if len(stack) < a.min_stack:
                continue
            order = sorted(stack, key=lambda w: w[1])
            rank = order.index((t0, tp, h))
            pos = "first" if rank == 0 else "last" if rank == len(order) - 1 else "middle"
            offs = [t - tp for t in rev if a.lo <= t - tp <= a.hi]
            hh = hist.setdefault((pos, arm), np.zeros(len(edges)))
            hist.setdefault((pos, arm, "n"), [0])[0] += 1
            for o in offs:
                hh[min((o - a.lo) // 5, len(edges) - 1)] += 1
            if tp in vt: spd[(pos, arm)].append(abs(vt[tp]))
            norev[(pos, arm)].append(not any(-30 <= o < 0 for o in offs))
            hit[(pos, arm)].append(h)
            revpf[(pos, arm)].append(revs_of[(arm, opp, seed, rnd, (t0, tp, h))])
            quiet = not any(-30 <= o < 0 for o in offs)
            for lab in ("all", groups.get(opp, "-")):
                c = nr[(lab, arm)]
                if quiet: c[0] += 1; c[1] += h
                else: c[2] += 1; c[3] += h
    out = ["bins are reversal tick minus pass tick, 5 ticks wide from %d; cells are reversals per wave in the bin" % a.lo]
    out.append("%-7s %-4s %6s " % ("rank", "arm", "waves") + " ".join("%6d" % e for e in edges) + "   |spd|  norev30  hit")
    for pos in ("first", "middle", "last"):
        for arm in a.arms:
            if (pos, arm, "n") not in hist: continue
            n = hist[(pos, arm, "n")][0]
            out.append("%-7s %-4s %6d " % (pos, arm, n) + " ".join("%6.3f" % (x / n) for x in hist[(pos, arm)]) +
                       "   %5.2f  %6.3f  %.3f" % (np.mean(spd[(pos, arm)]), np.mean(norev[(pos, arm)]), np.mean(hit[(pos, arm)])))
    out.append("")
    out.append("reversals per flight (rows' revs, whole flight) by stack position: " + "  ".join(
        "%s/%s %.2f" % (pos, arm, np.mean(revpf[(pos, arm)])) for pos in ("first", "middle", "last") for arm in a.arms if revpf[(pos, arm)]))
    out.append("hit rate of waves in a stack, no reversal in the 30 ticks before the pass (quiet) against with one; n in brackets")
    out.append("%-8s %-4s %20s %20s" % ("set", "arm", "quiet", "reversed"))
    for lab in ["all"] + sorted({g for g in groups.values()}):
        for arm in a.arms:
            c = nr[(lab, arm)]
            if c[0] + c[2] == 0: continue
            out.append("%-8s %-4s %12.4f [%5d] %12.4f [%5d]" % (lab, arm, c[1] / max(c[0], 1), c[0], c[3] / max(c[2], 1), c[2]))
    print("\n".join(out))
    if a.out: open(a.out, "w").write("\n".join(out) + "\n")


if __name__ == "__main__":
    main()
