#!/usr/bin/env python3
"""Shield-live card read: live-clock leg v pinned-clock leg, per opponent, master and its A/A copy.

    python3 tools/shield_live_read.py LIVE_ARMS.tsv PINNED_ARMS.tsv [--drop 8] [--bound 4] [--out FILE]

A robot is a REAL COLLAPSE (rule set before the run) when all of these hold:
  1. the live-leg mean (master and A/A copy pooled) is at least --drop points under the pinned-leg mean;
  2. the 90% upper bound of that difference (normal, per-battle spread of each cell) is under -(--bound);
  3. master and its A/A copy each sit at least half of --drop under the pinned mean on the live leg
     (so one arm's bad luck does not count).
A robot with the live mean within --bound of the pinned mean is NOISE. Anything between is UNSETTLED
and needs fresh seeds. Skips a battle are printed beside each mean. Standard library only.
"""
import argparse, collections, csv, math, statistics


def load(path):
    d = collections.defaultdict(list); sk = collections.defaultdict(list)
    for r in csv.DictReader(open(path, newline="", encoding="utf-8"), delimiter="\t"):
        if r.get("ok", "true") != "true":
            continue
        d[(r["opponent"], r["arm"])].append(100 * float(r["score_share"]))
        sk[(r["opponent"], r["arm"])].append(float(r["skippedTurns"] or 0))
    return d, sk


def pooled(d, o):
    v = d.get((o, "c"), []) + d.get((o, "aa"), [])
    return v


def main():
    ap = argparse.ArgumentParser()
    ap.add_argument("live"); ap.add_argument("pinned")
    ap.add_argument("--drop", type=float, default=8.0)
    ap.add_argument("--bound", type=float, default=4.0)
    ap.add_argument("--out")
    a = ap.parse_args()
    L, Ls = load(a.live); P, Ps = load(a.pinned)
    opps = sorted({o for o, _ in L} & {o for o, _ in P})
    lines = ["robot | live n | pinned n | live c / aa | pinned mean | live-pinned | upper90 | skips live / pinned | verdict"]
    for o in opps:
        lv, pv = pooled(L, o), pooled(P, o)
        if len(lv) < 4 or len(pv) < 4:
            lines.append("%s | %d | %d | too few battles | | | | | UNSETTLED" % (o, len(lv), len(pv))); continue
        diff = statistics.mean(lv) - statistics.mean(pv)
        se = math.sqrt(statistics.variance(lv) / len(lv) + statistics.variance(pv) / len(pv))
        up = diff + 1.645 * se
        lc = statistics.mean(L.get((o, "c"), [0])); la = statistics.mean(L.get((o, "aa"), [0]))
        pm = statistics.mean(pv)
        if diff <= -a.drop and up < -a.bound and lc <= pm - a.drop / 2 and la <= pm - a.drop / 2:
            v = "REAL COLLAPSE"
        elif diff > -a.bound:
            v = "noise"
        else:
            v = "UNSETTLED"
        sl = statistics.mean(Ls[(o, "c")] + Ls[(o, "aa")]); sp = statistics.mean(Ps[(o, "c")] + Ps[(o, "aa")])
        lines.append("%s | %d | %d | %.1f / %.1f | %.1f | %+.1f | %+.1f | %.0f / %.0f | %s" % (o, len(lv), len(pv), lc, la, pm, diff, up, sl, sp, v))
    text = "\n".join(lines) + "\n"
    if a.out:
        open(a.out, "w").write(text)
    print(text)


if __name__ == "__main__":
    main()
