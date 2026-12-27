#!/usr/bin/env python3
"""Shield-live card read: live-turn-time leg (BASE) v half-turn-time leg (TIGHT), per opponent, master and its A/A copy.

    python3 tools/shield_live_read.py BASE_ARMS.tsv TIGHT_ARMS.tsv [--panel FILE --expect-base 10 --expect-tight 6] [--drop 8] [--bound 4] [--out FILE]

A robot is a REAL COLLAPSE (rule set before the run) when all of these hold:
  1. the tight-leg mean (master and A/A copy pooled) is at least --drop points under the base-leg mean;
  2. the 90% upper bound of that difference (normal, per-battle spread of each cell) is under -(--bound);
  3. master and its A/A copy each sit at least half of --drop under the base mean on the tight leg
     (so one arm's bad luck does not count).
A robot with the tight mean within --bound of the base mean is NOT TURN-TIME SENSITIVE. Anything between is UNSETTLED
and needs fresh seeds. With --panel, every planned robot is listed; a cell (robot, arm, leg) with fewer than expected-2 finished battles withholds the verdict (INCOMPLETE). Skips a battle are printed beside each mean. Standard library only.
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
    ap.add_argument("--panel"); ap.add_argument("--expect-base", type=int, default=0); ap.add_argument("--expect-tight", type=int, default=0)
    ap.add_argument("--out")
    a = ap.parse_args()
    L, Ls = load(a.live); P, Ps = load(a.pinned)
    opps = sorted({o for o, _ in L} | {o for o, _ in P})
    if a.panel:
        planned = [l.split(" | ")[0].strip() for l in open(a.panel) if l.strip() and not l.startswith("#")]
        opps = sorted(set(opps) | set(planned))
    lines = ["robot | base n | tight n | tight c / aa | base mean | tight-base | upper90 | skips tight / base | verdict"]
    for o in opps:
        lv, pv = pooled(L, o), pooled(P, o)
        short = [("%s %s" % (leg, arm)) for leg, dd, want in (("base", L, a.expect_base), ("tight", P, a.expect_tight)) for arm in ("c", "aa") if len(dd.get((o, arm), [])) < max(2, want - 2)]
        if short or len(lv) < 4 or len(pv) < 4:
            lines.append("%s | base %d | tight %d | | | | | | INCOMPLETE (%s)" % (o, len(lv), len(pv), ", ".join(short) or "too few")); continue
        diff = statistics.mean(pv) - statistics.mean(lv)
        se = math.sqrt(statistics.variance(lv) / len(lv) + statistics.variance(pv) / len(pv))
        up = diff + 1.645 * se
        lc = statistics.mean(P[(o, "c")]); la = statistics.mean(P[(o, "aa")])
        pm = statistics.mean(lv)
        if diff <= -a.drop and up < -a.bound and lc <= pm - a.drop / 2 and la <= pm - a.drop / 2:
            v = "REAL COLLAPSE"
        elif diff > -a.bound:
            v = "not turn-time sensitive"
        else:
            v = "UNSETTLED"
        sl = statistics.mean(Ps[(o, "c")] + Ps[(o, "aa")]); sp = statistics.mean(Ls[(o, "c")] + Ls[(o, "aa")])
        lines.append("%s | %d | %d | %.1f / %.1f | %.1f | %+.1f | %+.1f | %.0f / %.0f | %s" % (o, len(lv), len(pv), lc, la, pm, diff, up, sl, sp, v))
    text = "\n".join(lines) + "\n"
    if a.out:
        open(a.out, "w").write(text)
    print(text)


if __name__ == "__main__":
    main()
