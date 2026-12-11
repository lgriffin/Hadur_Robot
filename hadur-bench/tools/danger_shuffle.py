#!/usr/bin/env python3
"""S0 dodge read: do we dodge by prediction, or is our spot at wave break independent of where the bullet goes?

    python3 hadur-bench/tools/danger_shuffle.py ROWS.tsv [--groups GROUPS.tsv --group-col COL] [--out OUT.tsv] [--boot 2000]

ROWS.tsv is dodge-study/bullet_rows.py output (one row per enemy bullet, any arms). Per arm and opponent,
on the bullets that reached our wave (why hit or wall; bullet-hit-bullet 'bhb' rows are counted apart):
  observed  hit share, a bullet hits when the guess factor we stood at when the wave reached us (gfw; older
            files only have gfme, our closest approach to the bullet, which is chosen with the bullet's own
            heading and so flatters the observed share) lies within our half width
            of the bullet's (gf): |gf - gfme| <= atan(18 / dist) / asin(8 / speed)
  expected  the same share if our spot were independent of the bullet: each bullet paired with every other
            bullet's spot of the same opponent, power band and distance band (an exact permutation mean)
  ratio     observed / expected. 1.0 = position carries no information about the bullet; below 1 = we
            dodge by prediction. Pooled and per-robot means with a bootstrap over opponents; paired
            differences of ratio against a control arm.
Also per arm: the share of bullets shot down on the way (bhb), and the plain hit share (why == hit).
"""
import argparse, collections, csv, math, sys
import numpy as np


def read(path):
    rows = collections.defaultdict(list)
    shot = collections.Counter(); total = collections.Counter(); plain = collections.Counter()
    with open(path, newline="") as f:
        for r in csv.DictReader(f, delimiter="\t"):
            key = (r["arm"], r["opp"])
            total[key] += 1
            if "agf" in r:  # feature rows (nullstride-study/bullets.tsv.gz): agf = our guess factor, hw in guess-factor units
                gf, me, hw = float(r["gf"]), float(r["agf"]), float(r["hw"])
                rows[key].append((gf, me, hw, float(r["pow"]), float(r["dist"]), abs(gf - me) <= hw))
                plain[key] += abs(gf - me) <= hw
                continue
            if r["why"] == "bhb":
                shot[key] += 1
                continue
            if r["why"] not in ("hit", "wall"):
                continue
            try:
                gf, gfme, pw, dist = float(r["gf"]), float(r.get("gfw") or r["gfme"]), float(r["pow"]), float(r["dist"])
            except ValueError:
                continue
            if gfme != gfme:
                continue
            plain[key] += r["why"] == "hit"
            speed = 20 - 3 * pw
            hw = math.atan(18.0 / max(dist, 18.0)) / math.asin(min(1.0, 8.0 / speed))
            rows[key].append((gf, gfme, hw, pw, dist, r["why"] == "hit"))
    return rows, shot, total, plain


def ratio(a):
    a = np.array(a, dtype=float)
    gf, me, hw, pw, dist, hit = a.T
    obs = np.abs(gf - me) <= hw
    key = np.digitize(pw, [0.5, 1.0, 2.0]) * 10 + np.digitize(dist, [250, 400, 550])
    exp = np.zeros(len(a))
    for k in np.unique(key):
        idx = np.where(key == k)[0]
        if len(idx) < 2:
            exp[idx] = obs[idx].mean(); continue
        h = np.abs(gf[idx][:, None] - me[idx][None, :]) <= hw[idx][:, None]
        exp[idx] = (h.sum(1) - np.diag(h)) / (len(idx) - 1)
    return obs.mean(), exp.mean(), hit.mean(), len(a)


def usable(per, arm, o):
    return per[arm][o][1] > 0


def boot(num, den, rng, n):
    num, den = np.asarray(num), np.asarray(den)
    out = [num[i].mean() / den[i].mean() for i in (rng.integers(0, len(num), len(num)) for _ in range(n))]
    return np.percentile(out, 2.5), np.percentile(out, 97.5)


def main():
    ap = argparse.ArgumentParser()
    ap.add_argument("rows"); ap.add_argument("--groups"); ap.add_argument("--group-col", default="group")
    ap.add_argument("--out"); ap.add_argument("--boot", type=int, default=2000); ap.add_argument("--control", default="c")
    ap.add_argument("--min-bullets", type=int, default=200)
    a = ap.parse_args()
    rows, shot, total, plain = read(a.rows)
    groups = {}
    if a.groups:
        for r in csv.DictReader(open(a.groups, newline=""), delimiter="\t"):
            groups[r["opp"].replace(" ", "_")] = r[a.group_col]
    rng = np.random.default_rng(1)
    per = collections.defaultdict(dict)
    for (arm, opp), v in sorted(rows.items()):
        if len(v) < a.min_bullets: continue
        o, e, h, n = ratio(v)
        per[arm][opp] = (o, e, h, n, shot[(arm, opp)] / max(1, total[(arm, opp)]))
    out = []
    def line(arm, label, opps):
        opps = [o for o in opps if usable(per, arm, o)]
        ob = [per[arm][o][0] for o in opps]; ex = [per[arm][o][1] for o in opps]
        lo, hi = boot(ob, ex, rng, a.boot)
        r = "%-8s %-14s robots %3d obs %.4f exp %.4f ratio %.3f [%.3f, %.3f]  mean per-robot ratio %.3f  shot down %.1f%%  plain hit %.2f%%" % (
            arm, label, len(opps), np.mean(ob), np.mean(ex), np.mean(ob) / np.mean(ex), lo, hi,
            np.mean([x / y for x, y in zip(ob, ex)]), 100 * np.mean([per[arm][o][4] for o in opps]),
            100 * np.mean([per[arm][o][2] for o in opps]))
        print(r); out.append(r)
    splits = {"all": sorted({o for p in per.values() for o in p})}
    for g in sorted(set(groups.values())):
        splits[g] = [o for o in splits["all"] if groups.get(o) == g]
    for label, opps in splits.items():
        for arm in sorted(per):
            use = [o for o in opps if o in per[arm]]
            if use: line(arm, label, use)
    for label, opps in splits.items():
        for arm in sorted(per):
            if arm == a.control or a.control not in per: continue
            k = [o for o in opps if o in per[arm] and o in per[a.control] and usable(per, arm, o) and usable(per, a.control, o)]
            if len(k) < 3: continue
            d = np.array([per[arm][o][0] / per[arm][o][1] - per[a.control][o][0] / per[a.control][o][1] for o in k])
            bs = [d[rng.integers(0, len(d), len(d))].mean() for _ in range(a.boot)]
            r = "%-8s minus %s [%s]: per-robot ratio %+.3f boot [%+.3f, %+.3f], lower on %d of %d" % (
                arm, a.control, label, d.mean(), np.percentile(bs, 2.5), np.percentile(bs, 97.5), (d < 0).sum(), len(d))
            print(r); out.append(r)
    if a.out:
        open(a.out, "w").write("\n".join(out) + "\n")


if __name__ == "__main__":
    main()
