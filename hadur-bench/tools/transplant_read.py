#!/usr/bin/env python3
"""Transplant read (pc-transplant): how much of a reference's dodging sits in its movement code.

Reads a multi-arm arms.tsv from bench-top20.sh with these arms (plans/transplant.arms):
  c   master                         aa  master's A/A copy
  hp  HadurPlain, master built the hybrids' way (the wrapper control)
  bm  the reference's movement with Hadur's gun, power and radar
  mb  Hadur's movement with the reference's gun and power
  bb  the reference robot played whole
All arms meet the same opponents and seeds. Per opponent each arm's seeds are averaged, then the arms are
compared on the opponents every arm finished.

Recovery of the movement gap, on damage taken a round (lower is better): (c - bm) / (c - bb). 1.0 means the
reference's movement in our body takes as little damage as the whole reference; 0 means no better than master.
The same on score share, and the gun's recovery (mb - c) / (bb - c) on damage dealt a round. The 95% interval
is a bootstrap over opponents (paired).

  --validate  checks the hybrids are sound before the long run, and exits 3 when they are not:
              hp within --hp-tol score-share points of c and bm above --floor of c's score share (mb only warns).
  gate        exit 0 always in the read; the plan's gate is in the report: recovery >= 0.6 means the gap is
              movement code, < 0.3 means it lies elsewhere (power, radar, shield, how we play).

Usage: transplant_read.py ARMS.tsv [--validate] [--out REPORT.md] [--ref bb] [--boot 2000]
"""
import argparse
import csv
import random
import sys
from collections import defaultdict


def load(path):
    per = defaultdict(lambda: defaultdict(dict))  # arm -> opp -> seed -> row
    with open(path, newline="") as f:
        for r in csv.DictReader(f, delimiter="\t"):
            if r.get("ok") != "true":
                continue
            try:
                rounds = float(r["rounds"])
                row = dict(
                    share=100.0 * float(r["score_share"]),
                    taken=float(r["theirBulletDamage"]) / rounds,
                    dealt=float(r["bulletDamage"]) / rounds,
                    surv=100.0 * float(r["survival_share"]),
                    skips=float(r["skippedTurns"]),
                )
            except (KeyError, ValueError, ZeroDivisionError):
                continue
            per[r["arm"]][r["opponent"]][r["seed"]] = row
    # Only (opponent, seed) battles every arm finished are compared, so the arms are paired battle for battle.
    arms = list(per)
    keys = None
    for arm in arms:
        k = {(o, sd) for o, seeds in per[arm].items() for sd in seeds}
        keys = k if keys is None else keys & k
    keys = keys or set()
    total = sum(len(seeds) for seeds in per[arms[0]].values()) if arms else 0
    out = {}
    for arm in arms:
        by = defaultdict(list)
        for o, sd in keys:
            by[o].append(per[arm][o][sd])
        out[arm] = {o: {k2: sum(x[k2] for x in rows) / len(rows) for k2 in rows[0]} for o, rows in by.items()}
    out["_paired"] = len(keys)
    out["_dropped"] = max(0, max((sum(len(s2) for s2 in per[a].values()) for a in arms), default=0) - len(keys))
    return out


def mean(xs):
    xs = list(xs)
    return sum(xs) / len(xs) if xs else float("nan")


def ratio(data, opps, num, den, key, sign):
    """(base - arm) / (base - ref) with sign +1 for lower-is-better metrics, -1 for higher-is-better."""
    n = mean(sign * (data["c"][o][key] - data[num][o][key]) for o in opps)
    d = mean(sign * (data["c"][o][key] - data[den][o][key]) for o in opps)
    return n / d if d else float("nan")


def boot(data, opps, arm, ref, key, sign, n, rng):
    vals = []
    for _ in range(n):
        s = [opps[rng.randrange(len(opps))] for _ in opps]
        r = ratio(data, s, arm, ref, key, sign)
        if r == r:
            vals.append(r)
    vals.sort()
    if not vals:
        return float("nan"), float("nan")
    return vals[int(0.025 * len(vals))], vals[int(0.975 * len(vals)) - 1]


def main():
    ap = argparse.ArgumentParser(description=__doc__, formatter_class=argparse.RawDescriptionHelpFormatter)
    ap.add_argument("arms")
    ap.add_argument("--out")
    ap.add_argument("--ref", default="bb")
    ap.add_argument("--validate", action="store_true")
    ap.add_argument("--hp-tol", type=float, default=2.5)
    ap.add_argument("--floor", type=float, default=0.5)
    ap.add_argument("--expect-opps", type=int, default=40)
    ap.add_argument("--expect-seeds", type=int, default=2)
    ap.add_argument("--coverage", type=float, default=0.9)
    ap.add_argument("--boot", type=int, default=2000)
    a = ap.parse_args()

    data = load(a.arms)
    paired, dropped = data.pop("_paired", 0), data.pop("_dropped", 0)
    need = ["c", "hp", "bm", "mb", a.ref]
    missing = [x for x in need if x not in data or not data[x]]
    if missing:
        print("missing arms or no finished battles:", ", ".join(missing), file=sys.stderr)
        return 2
    arms = [x for x in ["c", "aa", "hp", "bm", "mb", a.ref] if x in data]
    opps = sorted(set.intersection(*[set(data[x]) for x in arms]))
    if not opps:
        print("no opponent finished by every arm", file=sys.stderr)
        return 2
    lines = [f"# Transplant read: {len(opps)} opponents, {paired} battles paired across arms ({dropped} finished battles left out), arms {', '.join(arms)}", "",
             "Damage is bullet damage (ram damage is not in arms.tsv); opponents that ram read low on both sides.", ""]
    lines += ["| arm | score share | damage taken/rd | damage dealt/rd | survival share | skipped turns/battle |",
              "|---|---:|---:|---:|---:|---:|"]
    for x in arms:
        lines.append("| %s | %.2f | %.1f | %.1f | %.1f | %.1f |" % (
            x, mean(data[x][o]["share"] for o in opps), mean(data[x][o]["taken"] for o in opps),
            mean(data[x][o]["dealt"] for o in opps), mean(data[x][o]["surv"] for o in opps),
            mean(data[x][o]["skips"] for o in opps)))
    c_share = mean(data["c"][o]["share"] for o in opps)
    hp_gap = mean(data["hp"][o]["share"] for o in opps) - c_share
    ok = True
    if a.validate:
        need_n = int(a.expect_opps * a.expect_seeds * a.coverage)
        lines += ["", "## Validation", "",
                  "paired battles %d against %d required (%d opponents x %d seeds x %.0f%%)" % (paired, need_n, a.expect_opps, a.expect_seeds, 100 * a.coverage)]
        if paired < need_n:
            ok = False
            lines.append("FAIL: too few paired battles finished for the pilot to say anything.")
        lines += ["",
                  "hp minus c score share: %+.2f (tolerance +-%.1f)" % (hp_gap, a.hp_tol)]
        if abs(hp_gap) > a.hp_tol:
            ok = False
            lines.append("FAIL: the control does not score as master does; the wrapper changes play.")
        for x in ("bm", "mb"):
            sh = mean(data[x][o]["share"] for o in opps)
            lines.append("%s score share %.2f against floor %.2f (%.0f%% of c)" % (x, sh, a.floor * c_share, 100 * a.floor))
            if sh < a.floor * c_share:
                if x == "bm":
                    ok = False
                    lines.append("FAIL: bm is far below master; the hybrid is probably broken, not a verdict on movement.")
                else:
                    lines.append("WARNING: mb is far below master; read its gun recovery as unsound (the movement read does not use it).")
        lines.append("PASS" if ok else "STOP")
    else:
        rng = random.Random(12345)
        lines += ["", "## Recovery of the reference's advantage", "",
                  "| question | recovery | 95% interval |", "|---|---:|---|"]
        rows = [
            ("movement, damage taken (c-bm)/(c-%s)" % a.ref, "bm", "taken", 1),
            ("movement, score share (bm-c)/(%s-c)" % a.ref, "bm", "share", -1),
            ("gun, damage dealt (mb-c)/(%s-c)" % a.ref, "mb", "dealt", -1),
            ("gun, score share (mb-c)/(%s-c)" % a.ref, "mb", "share", -1),
        ]
        for label, arm, key, sign in rows:
            r = ratio(data, opps, arm, a.ref, key, sign)
            lo, hi = boot(data, opps, arm, a.ref, key, sign, a.boot, rng)
            lines.append("| %s | %.2f | %.2f to %.2f |" % (label, r, lo, hi))
        lines += ["", "Gate: movement recovery on damage taken at or above 0.60 means the gap is movement code and CPS goes on;",
                  "below 0.30 means the gap lies in how we play around the movement (power, radar, shield) and CPS is re-planned.",
                  "Between: read per opponent class before deciding."]
    text = "\n".join(lines) + "\n"
    if a.out:
        with open(a.out, "w") as f:
            f.write(text)
    print(text)
    return 0 if ok else 3


if __name__ == "__main__":
    sys.exit(main())
