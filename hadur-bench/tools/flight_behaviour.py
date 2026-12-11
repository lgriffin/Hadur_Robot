#!/usr/bin/env python3
"""Flight behaviour of two arms on the same robots, from dodge-study bullet_rows output (read-only, no battles).

Usage: python3 tools/flight_behaviour.py ROWS.tsv --arm bb --control c --groups danger-classes-11dec.tsv [--lead-from-shuffle] [--out F]

Per (arm, robot) it takes the mean over enemy bullets that reached us (why hit/wall/bhb) of: flight length, reversals per
flight, share of the flight spent stopped, our distance from the nearest wall when the bullet ended, and whether our own
bullet was in the air. Then per class: the paired per-robot difference arm minus control with a bootstrap interval over
robots. With --lead-from-shuffle the robots are split into those where the arm's observed/shuffled ratio is below the
control's ("lead") and the rest, using the same ratio as danger_shuffle.py.
"""
import argparse, collections, csv, sys, os
import numpy as np
sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
import danger_shuffle as D

FIELDS = ["flight", "revs", "stopfrac", "wall", "ours", "vel", "lat", "pow", "dist"]


def main():
    ap = argparse.ArgumentParser()
    ap.add_argument("rows"); ap.add_argument("--arm", default="bb"); ap.add_argument("--control", default="c")
    ap.add_argument("--groups"); ap.add_argument("--min-bullets", type=int, default=200)
    ap.add_argument("--lead-from-shuffle", action="store_true"); ap.add_argument("--out"); ap.add_argument("--boot", type=int, default=2000)
    a = ap.parse_args()
    acc = collections.defaultdict(lambda: collections.defaultdict(list))
    with open(a.rows, newline="") as f:
        for r in csv.DictReader(f, delimiter="\t"):
            if r["arm"] not in (a.arm, a.control) or r["why"] not in ("hit", "wall"):  # same bullets as danger_shuffle.py: shot-down (bhb) flights are cut short and left out
                continue
            try:
                v = {k: float(r[k]) for k in FIELDS}
            except ValueError:
                continue
            v["ours"] = 1.0 if v["ours"] > 0 else 0.0
            v["abs_vel"] = abs(v["vel"]); v["abs_lat"] = abs(v["lat"])
            k = (r["arm"], r["opp"])
            for kk, x in v.items():
                acc[k][kk].append(x)
            acc[k]["n"].append(1.0)
    cols = ["flight", "revs", "stopfrac", "wall", "ours", "abs_vel", "abs_lat", "pow", "dist"]
    mean = {k: {c: float(np.mean(v[c])) for c in cols} for k, v in acc.items() if len(v["n"]) >= a.min_bullets}
    # revs per 100 ticks of flight
    for k, m in mean.items():
        m["rev100"] = 100 * m["revs"] / (m["flight"] + 1)  # bullet_rows counts transitions over flight + 1 ticks
    groups = {}
    if a.groups:
        for r in csv.DictReader(open(a.groups, newline=""), delimiter="\t"):
            groups[r["opp"].replace(" ", "_")] = r["group"]
    lead = {}
    if a.lead_from_shuffle:
        rows, shot, total, plain = D.read(a.rows)
        rr = {}
        for (arm, opp), v in rows.items():
            if arm in (a.arm, a.control) and len(v) >= a.min_bullets:
                o, e, h, n = D.ratio(v)
                if e > 0: rr[(arm, opp)] = o / e
        for (arm, opp), x in rr.items():
            if arm == a.arm and (a.control, opp) in rr:
                lead[opp] = x < rr[(a.control, opp)]
    opps = sorted({o for (arm, o) in mean if arm == a.arm and (a.control, o) in mean})
    rng = np.random.default_rng(2)
    out = []
    show = cols + ["rev100"]
    out.append("%-22s %5s " % ("set", "n") + " ".join("%14s" % c for c in show))
    sets = {"all": opps}
    for g in sorted(set(groups.values())):
        sets[g] = [o for o in opps if groups.get(o) == g]
    if lead:
        sets["lead"] = [o for o in opps if lead.get(o)]
        sets["notlead"] = [o for o in opps if o in lead and not lead[o]]
        for g in sorted(set(groups.values())):
            sets["lead/" + g] = [o for o in sets["lead"] if groups.get(o) == g]
    for label, use in sets.items():
        if len(use) < 3:
            continue
        cells = []
        for c in show:
            d = np.array([mean[(a.arm, o)][c] - mean[(a.control, o)][c] for o in use])
            bs = [d[rng.integers(0, len(d), len(d))].mean() for _ in range(a.boot)]
            lo, hi = np.percentile(bs, [2.5, 97.5])
            mark = "*" if lo > 0 or hi < 0 else " "
            cells.append("%+6.2f%s[%+.2f,%+.2f]" % (d.mean(), mark, lo, hi) if False else "%+7.3f%s(%+.2f)" % (d.mean(), mark, (hi - lo) / 2))
        out.append("%-22s %5d " % (label, len(use)) + " ".join("%14s" % x for x in cells))
    out.append("cells: mean per-robot difference (%s minus %s), * = 95%% bootstrap interval excludes 0, (half width). rev100 = reversals per 100 flight ticks; stopfrac = share of flight stopped; wall = distance to the nearest wall at the near-fire snapshot (two ticks before the enemy bullet appears), not at the end of the flight; ours = share with our own bullet in the air at that snapshot; flights exclude shot-down bullets." % (a.arm, a.control))
    print("\n".join(out))
    if a.out:
        open(a.out, "w").write("\n".join(out) + "\n")


if __name__ == "__main__":
    main()
