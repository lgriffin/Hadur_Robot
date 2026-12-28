#!/usr/bin/env python3
"""BENCH-627: score, rounds won by battle half and both sides' skips by arm, with a bank test.

Reads each battle directory WORK/battles/<opponent>-<seed>-<arm>/ (result.csv, rounds.tsv and
their-skips.txt, as the bench writes them). For each arm: battles, mean score share and its
standard error, rounds won in rounds 0-14 and 15+, our skipped turns a battle and the opponent's.
For the candidate arm against each control: the difference of means, unpaired, with its standard
error and 95% low end, on all seeds and on each half of the seeds (lowest half and highest half
of the seed numbers). The bank line passes when the low end is above zero against every control
and the candidate's skips stay under the limit.

Usage: round_halves.py WORK --arm X --controls c,aa [--skips 60] [--out FILE.md]
"""
import argparse
import csv
import glob
import math
import os
import statistics
import sys

SPLIT = 15


def battle(path):
    name = os.path.basename(path.rstrip("/"))
    rest, arm = name.rsplit("-", 1)
    seed = int(rest.rsplit("-", 1)[1])
    try:
        with open(os.path.join(path, "result.csv"), newline="") as fh:
            r = next(csv.DictReader(fh))
        if r.get("ok", "true") != "true":
            return None
        ours, theirs = float(r["score"]), float(r["theirScore"])
        share = 100.0 * ours / (ours + theirs) if ours + theirs > 0 else 0.0
        skips = float(r.get("skippedTurns") or 0)
    except (OSError, StopIteration, KeyError, ValueError):
        return None
    won = [[0, 0], [0, 0]]
    has_rounds = False
    try:
        with open(os.path.join(path, "rounds.tsv"), newline="") as fh:
            for x in csv.DictReader(fh, delimiter="\t"):
                if not x.get("won"):
                    continue
                h = 0 if int(x["round"]) < SPLIT else 1
                won[h][0] += int(x["won"])
                won[h][1] += 1
                has_rounds = True
    except OSError:
        pass
    their = None
    try:
        with open(os.path.join(path, "their-skips.txt")) as fh:
            their = float(fh.read().split()[0])
    except (OSError, IndexError, ValueError):
        pass
    return {"arm": arm, "seed": seed, "share": share, "skips": skips, "their": their, "won": won, "rounds": has_rounds}


def mean_se(v):
    if not v:
        return float("nan"), float("nan")
    if len(v) < 2:
        return statistics.mean(v), float("nan")
    return statistics.mean(v), statistics.stdev(v) / math.sqrt(len(v))


def diff(a, b):
    if len(a) < 2 or len(b) < 2:
        return float("nan"), float("nan"), float("nan")
    d = statistics.mean(a) - statistics.mean(b)
    se = math.sqrt(statistics.variance(a) / len(a) + statistics.variance(b) / len(b))
    return d, se, d - 1.96 * se


def pct(w):
    return 100.0 * w[0] / w[1] if w[1] else float("nan")


def main(argv=None):
    ap = argparse.ArgumentParser()
    ap.add_argument("work")
    ap.add_argument("--arm", required=True)
    ap.add_argument("--controls", default="c,aa")
    ap.add_argument("--skips", type=float, default=60.0)
    ap.add_argument("--out")
    a = ap.parse_args(argv)
    rows = [b for b in (battle(p) for p in glob.glob(os.path.join(a.work, "battles", "*"))) if b]
    controls = [c for c in a.controls.split(",") if c]
    arms = controls + [a.arm]
    by = {k: [r for r in rows if r["arm"] == k] for k in arms}
    out = ["| arm | battles | share | se | battles with rounds | rounds won 0-%d | rounds won %d+ | our skips | their skips |" % (SPLIT - 1, SPLIT),
           "|---|---|---|---|---|---|---|---|---|"]
    for k in arms:
        v = [r["share"] for r in by[k]]
        m, se = mean_se(v)
        w0 = [sum(r["won"][0][i] for r in by[k]) for i in (0, 1)]
        w1 = [sum(r["won"][1][i] for r in by[k]) for i in (0, 1)]
        th = [r["their"] for r in by[k] if r["their"] is not None]
        out.append("| %s | %d | %.1f | %.1f | %d | %.0f%% | %.0f%% | %.1f | %s |" % (
            k, len(v), m, se, sum(1 for r in by[k] if r["rounds"]), pct(w0), pct(w1), statistics.mean([r["skips"] for r in by[k]]) if v else float("nan"),
            "%.1f" % statistics.mean(th) if th else "-"))
    seeds = sorted({r["seed"] for r in rows})
    cut = seeds[len(seeds) // 2] if seeds else 0
    out += ["", "| %s against | seeds | difference | se | 95%% low end |" % a.arm, "|---|---|---|---|---|"]
    passed = True
    for c in controls:
        for label, keep in (("all", lambda s: True), ("lower half", lambda s: s < cut), ("upper half", lambda s: s >= cut)):
            x = [r["share"] for r in by[a.arm] if keep(r["seed"])]
            y = [r["share"] for r in by[c] if keep(r["seed"])]
            d, se, lo = diff(x, y)
            out.append("| %s | %s | %+.2f | %.2f | %+.2f |" % (c, label, d, se, lo))
            if label == "all" and not lo > 0:
                passed = False
    sk = [r["skips"] for r in by[a.arm]]
    sk_mean = statistics.mean(sk) if sk else float("inf")
    if not sk_mean < a.skips:
        passed = False
    out += ["", "Bank test (95%% low end above zero against %s, skips a battle under %g): %s (skips %.1f)" % (
        " and ".join(controls), a.skips, "PASS" if passed else "FAIL", sk_mean)]
    text = "\n".join(out) + "\n"
    if a.out:
        with open(a.out, "w", encoding="utf-8") as fh:
            fh.write(text)
    sys.stdout.write(text)
    return 0


if __name__ == "__main__":
    sys.exit(main())
