#!/usr/bin/env python3
"""Screen read (pc-plan-screen, pc-flip-screen): each knob arm against master and its A/A copy, battle for battle.

Reads a multi-arm arms.tsv from bench-top20.sh whose arms include the controls c (master) and aa (its A/A copy)
and any number of knob arms. Only (opponent, seed) battles every arm finished are compared; per opponent each arm's
seeds are averaged, then the arms are compared on the opponents. For each knob arm and each control:

  share   score share, arm minus control, in points (higher is better)
  taken   bullet damage taken a round, arm over control, as a percent change (lower is better; the aim of the
          movement rebuild is to get hit less)
  dealt   bullet damage dealt a round, arm over control, as a percent change

The 95% interval is a bootstrap over opponents (paired). A per-robot TSV lists every opponent with the arm minus
each control, and the robot's own A/A spread (aa minus c), which a per-robot gain must clear.

  --pilot   (with --expect-opps and --expect-seeds) exits 3 when fewer than --coverage of the planned battles are paired
            across every arm, or when no knob arm is within --tol score-share points of c (the screen is not worth its hours),
            or when an arm finished under --coverage of the best arm's battles (a dead or failing arm).

Decision rule printed in the report (the next step, not an automatic gate): an arm goes forward only when its
damage-taken change has a 95% upper end under zero against BOTH controls and its score-share difference is not under
zero by more than the interval against either.

Usage: plan_read.py ARMS.tsv [--out REPORT.md] [--tsv PER_ROBOT.tsv] [--label TEXT] [--pilot] [--boot 2000]
"""
import argparse
import os
import random
import statistics
import sys

sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
from transplant_read import load  # noqa: E402

CONTROLS = ("c", "aa")


def mean(xs):
    xs = list(xs)
    return sum(xs) / len(xs) if xs else float("nan")


def stat(data, opps, arm, ref, key):
    """Points for share, percent change for the damage keys, over the opponents given."""
    if key == "share":
        return mean(data[arm][o]["share"] - data[ref][o]["share"] for o in opps)
    base = sum(data[ref][o][key] for o in opps)
    return 100.0 * (sum(data[arm][o][key] for o in opps) / base - 1.0) if base else float("nan")


def interval(data, opps, arm, ref, key, n, rng):
    vals = []
    for _ in range(n):
        s = [opps[rng.randrange(len(opps))] for _ in opps]
        v = stat(data, s, arm, ref, key)
        if v == v:
            vals.append(v)
    vals.sort()
    if not vals:
        return float("nan"), float("nan")
    return vals[int(0.025 * len(vals))], vals[max(0, int(0.975 * len(vals)) - 1)]


def counts(path):
    import csv
    n = {}
    with open(path, newline="", encoding="utf-8") as f:
        for r in csv.DictReader(f, delimiter="\t"):
            if r.get("ok") == "true":
                n[r["arm"]] = n.get(r["arm"], 0) + 1
    return n


def main(argv=None):
    ap = argparse.ArgumentParser(description=__doc__, formatter_class=argparse.RawDescriptionHelpFormatter)
    ap.add_argument("arms")
    ap.add_argument("--out")
    ap.add_argument("--tsv")
    ap.add_argument("--label", default="")
    ap.add_argument("--pilot", action="store_true")
    ap.add_argument("--tol", type=float, default=3.0)
    ap.add_argument("--expect-opps", type=int, default=0)
    ap.add_argument("--expect-seeds", type=int, default=0)
    ap.add_argument("--coverage", type=float, default=0.9)
    ap.add_argument("--boot", type=int, default=2000)
    a = ap.parse_args(argv)

    fought = counts(a.arms)
    data = load(a.arms)
    paired, dropped = data.pop("_paired", 0), data.pop("_dropped", 0)
    for c in CONTROLS:
        if c not in data:
            print("arm %s missing from %s" % (c, a.arms), file=sys.stderr)
            return 2
    knobs = [x for x in data if x not in CONTROLS]
    opps = sorted(set.intersection(*[set(data[x]) for x in data]))
    if not opps or not knobs:
        print("no knob arm or no common opponents", file=sys.stderr)
        return 2
    rng = random.Random(7)

    lines = ["# %s" % (a.label or "Screen read"), "",
             "%d opponents, %d paired battles every arm finished (%d dropped). Controls: c master, aa its A/A copy." %
             (len(opps), paired, dropped), "",
             "Battles finished per arm: " + ", ".join("%s %d" % (k, fought.get(k, 0)) for k in sorted(fought)), "",
             "| arm | vs | share (points) | 95% | taken (% change) | 95% | dealt (% change) | 95% |",
             "|---|---|---|---|---|---|---|---|"]
    verdict = {}
    for arm in knobs:
        ok = True
        for ref in CONTROLS:
            cells = []
            res = {}
            for key in ("share", "taken", "dealt"):
                v = stat(data, opps, arm, ref, key)
                lo, hi = interval(data, opps, arm, ref, key, a.boot, rng)
                res[key] = (v, lo, hi)
                cells += ["%+.2f" % v, "%+.2f to %+.2f" % (lo, hi)]
            lines.append("| %s | %s | %s |" % (arm, ref, " | ".join(cells)))
            if not (res["taken"][2] < 0 and res["share"][2] > 0):
                ok = False
        verdict[arm] = ok
    lines += ["", "Forward on the decision rule (taken's upper end under zero and share's upper end over zero against both controls; "
              "a screen read, the next step is a bigger card): " +
              (", ".join(k for k in knobs if verdict[k]) or "none"), ""]

    lines += ["Skipped turns a battle (mean over opponents; the two-reversal family is the costly one): " +
              ", ".join("%s %.1f" % (k, mean(data[k][o]["skips"] for o in opps)) for k in ["c", "aa"] + knobs), ""]
    spread = [data["aa"][o]["share"] - data["c"][o]["share"] for o in opps]
    sd = statistics.pstdev(spread) if len(spread) > 1 else float("nan")
    lines += ["A/A spread of the per-robot share (aa minus c): mean %+.2f, sd %.2f points over %d robots." %
              (mean(spread), sd, len(opps)), ""]

    if a.tsv:
        with open(a.tsv, "w", encoding="utf-8") as f:
            cols = []
            for k in knobs:
                for ref in CONTROLS:
                    cols += ["%s_vs_%s_share" % (k, ref), "%s_vs_%s_taken_pct" % (k, ref), "%s_vs_%s_dealt_pct" % (k, ref)]
            f.write("opponent\taa_minus_c_share\t" + "\t".join(cols) + "\n")
            for o in opps:
                row = [o, "%.2f" % (data["aa"][o]["share"] - data["c"][o]["share"])]
                for k in knobs:
                    for ref in CONTROLS:
                        t, d = data[ref][o]["taken"], data[ref][o]["dealt"]
                        row += ["%.2f" % (data[k][o]["share"] - data[ref][o]["share"]),
                                "%.2f" % (100.0 * (data[k][o]["taken"] / t - 1.0) if t else float("nan")),
                                "%.2f" % (100.0 * (data[k][o]["dealt"] / d - 1.0) if d else float("nan"))]
                f.write("\t".join(row) + "\n")
    report = "\n".join(lines) + "\n"
    if a.out:
        with open(a.out, "w", encoding="utf-8") as f:
            f.write(report)
    print(report)

    if a.pilot:
        best = max(fought.get(k, 0) for k in fought)
        short = [k for k in fought if fought[k] < a.coverage * best]
        if short:
            print("STOP: arm(s) %s finished under %.0f%% of the best arm's battles" % (", ".join(short), 100 * a.coverage))
            return 3
        if a.expect_opps and a.expect_seeds and paired < a.expect_opps * a.expect_seeds * a.coverage:
            print("STOP: only %d battles paired across every arm, of %d planned" % (paired, a.expect_opps * a.expect_seeds))
            return 3
        gaps = [stat(data, opps, k, "c", "share") for k in knobs]
        if max(gaps) < -a.tol:
            print("STOP: every knob arm is more than %.1f share points under master" % a.tol)
            return 3
    return 0


if __name__ == "__main__":
    sys.exit(main())
