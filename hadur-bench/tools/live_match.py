#!/usr/bin/env python3
"""BENCH-245 live-match check: does this bench, at this turn time, keep the gap between us and BeepBoop, and BeepBoop's own level, where live has them? (Our own level is reported as a note only; the verdict does not gate it.)

Reads a multi-arm arms.tsv holding our arm (default c) and BeepBoop's arm (default bb) on the same opponents
and seeds, and the live LiteRumble scores per opponent (plans/live-1v1-*.tsv: robot, hadur, beepboop). On the
opponents both cover it compares, paired by robot:
  - our bench level with our live level, BeepBoop's bench level with its live level;
  - the bench gap (BeepBoop minus us) with the live gap;
  - BeepBoop's and our skipped turns a battle.
A bench that is harsher than live costs BeepBoop more than us (it is the heavier robot), so the gap shrinks
and every Hadur-only A/B on that bench under-reads CPU-heavy play. That is what 1488498 ns with 16 workers did
(docs/bench/local/2026-11-14_night.md, section 5): BeepBoop skipped ~500 turns a battle and the gap read 9.7
against 17.4 live.

The check PASSES when the 95% interval of the paired gap difference reaches within --gap-tol points of live,
that of BeepBoop's level within --level-tol points of its live level, and BeepBoop skips at most --bb-skips turns
a battle. A point estimate past a tolerance whose interval still reaches it is reported as marginal, not failed:
on 2 seeds the gap reads +- 2.4, and the pc-locks round 18 check failed at -4.08 on seed noise (issue #989). Battles are paired by opponent AND
seed: a seed one arm finished and the other did not is left out, and every robot of --panel (default
panel-r31.txt; "none" to skip) must keep at least one paired seed, or the check fails. It exits 3 on FAIL
(any other non-zero exit is an error), so a queue step that runs it halts every step after it.

Usage: live_match.py ARMS.tsv [--live plans/live-1v1-2026-11-13.tsv] [--panel panel-r31.txt] [--us c] [--bb bb]
                     [--out REPORT.md]
"""
import argparse
import csv
import math
import sys
from collections import defaultdict
from pathlib import Path

HERE = Path(__file__).resolve().parent.parent
DEFAULT_LIVE = HERE / "plans" / "live-1v1-2026-11-13.tsv"
DEFAULT_PANEL = HERE / "panel-r31.txt"
FAIL_EXIT = 3


def base_name(robot):
    """'abc.Shadow 3.83c' -> 'abc.Shadow' (live rows carry no version)."""
    return robot.strip().split(" ")[0]


def read_live(path):
    live = {}
    with open(path, newline="") as f:
        rows = (line for line in f if not line.startswith("#"))
        for r in csv.DictReader(rows, delimiter="\t"):
            try:
                live[r["robot"].strip()] = (float(r["hadur"]), float(r["beepboop"]))
            except (KeyError, ValueError, TypeError):
                continue
    return live


def read_panel(path):
    """Base names of a set file's robots (name | rank | jar)."""
    names = []
    for line in open(path):
        if line.strip() and not line.startswith("#"):
            names.append(base_name(line.split("|")[0]))
    return names


def read_arms(path, us, bb):
    """Per arm, per opponent base name, per seed: (score share in points, skipped turns). Seeds an arm did not
    finish are absent; read_arms keeps only seeds BOTH arms finished."""
    out = {us: defaultdict(dict), bb: defaultdict(dict)}
    with open(path, newline="") as f:
        for r in csv.DictReader(f, delimiter="\t"):
            if r.get("arm") not in out or r.get("ok", "true").lower() != "true":
                continue
            try:
                share = float(r["score_share"]) * 100.0
            except (KeyError, ValueError):
                continue
            try:
                skips = float(r.get("skippedTurns") or 0)
            except ValueError:
                skips = 0.0
            out[r["arm"]][base_name(r["opponent"])][r.get("seed", "1")] = (share, skips)
    paired = {us: defaultdict(list), bb: defaultdict(list)}
    for opp, seeds in out[us].items():
        for seed in sorted(set(seeds) & set(out[bb].get(opp, {}))):
            paired[us][opp].append(out[us][opp][seed])
            paired[bb][opp].append(out[bb][opp][seed])
    return paired


def mean_ci(xs):
    n = len(xs)
    if n == 0:
        return float("nan"), float("nan")
    m = sum(xs) / n
    if n < 2:
        return m, float("nan")
    sd = math.sqrt(sum((x - m) ** 2 for x in xs) / (n - 1))
    return m, 1.96 * sd / math.sqrt(n)


def check(arms, live, us, bb, gap_tol, level_tol, bb_skip_max, panel=None):
    missing = [r for r in (panel or []) if r not in live or not arms[us].get(r)]
    robots = sorted(r for r in live if arms[us].get(r) and arms[bb].get(r))
    rows = []
    for r in robots:
        u = [s for s, _ in arms[us][r]]
        b = [s for s, _ in arms[bb][r]]
        lu, lb = live[r]
        rows.append({"robot": r, "us": sum(u) / len(u), "bb": sum(b) / len(b), "live_us": lu, "live_bb": lb})
    skips = {a: [k for v in arms[a].values() for _, k in v] for a in (us, bb)}
    res = {"robots": rows, "n": len(rows)}
    if not rows:
        res.update(verdict="FAIL", reasons=["no opponent is in both the bench and the live file"])
        return res
    res["us"], _ = mean_ci([x["us"] for x in rows])
    res["bb"], _ = mean_ci([x["bb"] for x in rows])
    res["live_us"], _ = mean_ci([x["live_us"] for x in rows])
    res["live_bb"], _ = mean_ci([x["live_bb"] for x in rows])
    res["d_us"] = mean_ci([x["us"] - x["live_us"] for x in rows])
    res["d_bb"] = mean_ci([x["bb"] - x["live_bb"] for x in rows])
    res["d_gap"] = mean_ci([(x["bb"] - x["us"]) - (x["live_bb"] - x["live_us"]) for x in rows])
    res["skips_us"] = sum(skips[us]) / max(1, len(skips[us]))
    res["skips_bb"] = sum(skips[bb]) / max(1, len(skips[bb]))
    reasons = []
    if missing:
        reasons.append(f"{len(missing)} panel robots have no seed both arms finished, or no live score: "
                       + ", ".join(missing[:8]) + (" ..." if len(missing) > 8 else ""))
    notes = []
    for key, tol, what in (("d_gap", gap_tol, "gap off live"), ("d_bb", level_tol, "BeepBoop off its live level")):
        d, ci = res[key]
        ci = 0.0 if math.isnan(ci) else ci
        if abs(d) - ci > tol:
            reasons.append(f"{what} by {d:+.2f} +- {ci:.2f} points (tolerance {tol}, the whole 95% interval outside it)")
        elif abs(d) > tol:
            notes.append(f"{what} by {d:+.2f} +- {ci:.2f} points: past the tolerance {tol}, but the 95% interval reaches it, so seed noise")
    res["notes"] = notes
    if res["skips_bb"] > bb_skip_max:
        reasons.append(f"BeepBoop skips {res['skips_bb']:.0f} turns a battle (at most {bb_skip_max})")
    res["verdict"] = "FAIL" if reasons else "PASS"
    res["reasons"] = reasons
    return res


def report(res, arms_path, us, bb):
    def pm(t):
        return f"{t[0]:+.2f} +- {t[1]:.2f}" if not math.isnan(t[1]) else f"{t[0]:+.2f}"
    lines = [f"# Live-match check (BENCH-245): {res['verdict']}", "",
             f"Bench `{arms_path}`, our arm `{us}`, BeepBoop's arm `{bb}`, {res['n']} opponents paired with live.", ""]
    if res["n"]:
        lines += ["| | Us | BeepBoop | Gap |", "|---|---:|---:|---:|",
                  f"| Bench | {res['us']:.1f} | {res['bb']:.1f} | {res['bb'] - res['us']:+.2f} |",
                  f"| Live | {res['live_us']:.1f} | {res['live_bb']:.1f} | {res['live_bb'] - res['live_us']:+.2f} |",
                  f"| Bench minus live, paired | {pm(res['d_us'])} | {pm(res['d_bb'])} | {pm(res['d_gap'])} |",
                  f"| Skipped turns a battle | {res['skips_us']:.1f} | {res['skips_bb']:.1f} | |", ""]
    if res["reasons"]:
        lines += ["Why it fails:", ""] + [f"- {r}" for r in res["reasons"]] + [""]
    if res.get("notes"):
        lines += ["Marginal:", ""] + [f"- {r}" for r in res["notes"]] + [""]
    if not res["reasons"]:
        lines += ["The gap between the two robots on the bench is within tolerance of the live gap, so a lead over master on this bench is read as a lead over master live.", ""]
    if res["n"] > 1 and not math.isnan(res["d_us"][1]):
        # mean_ci uses 1.96; widen to the Student-t critical value for n-1 degrees of freedom (two-sided 95%)
        t95 = {1: 12.71, 2: 4.30, 3: 3.18, 4: 2.78, 5: 2.57, 6: 2.45, 7: 2.36, 8: 2.31, 9: 2.26, 10: 2.23, 15: 2.13, 20: 2.09, 30: 2.04}
        df = res["n"] - 1
        t = t95.get(df) or next((t95[k] for k in sorted(t95) if k >= df), 1.96)
        if abs(res["d_us"][0]) - res["d_us"][1] / 1.96 * t > 0:
            lines += [f"Level, not checked by the verdict: our own score on the bench is {pm(res['d_us'])} points off live (the whole Student-t 95% interval is off zero), so the bench reads our absolute level "
                      f"{'above' if res['d_us'][0] > 0 else 'below'} live; trust differences against master on the same host, not the level. "
                      "If the opponents were chosen for a low live score (the pc-r31 panel was chosen for a live gap), part of the offset is live noise on a few battles, not a lighter bench.", ""]
    return "\n".join(lines)


def main(argv=None):
    ap = argparse.ArgumentParser(description=__doc__.split("\n")[0])
    ap.add_argument("arms")
    ap.add_argument("--live", default=str(DEFAULT_LIVE))
    ap.add_argument("--panel", default=str(DEFAULT_PANEL))
    ap.add_argument("--us", default="c")
    ap.add_argument("--bb", default="bb")
    ap.add_argument("--gap-tol", type=float, default=4.0)
    ap.add_argument("--level-tol", type=float, default=3.0)
    ap.add_argument("--bb-skips", type=float, default=100.0)
    ap.add_argument("--out")
    a = ap.parse_args(argv)
    panel = None if a.panel == "none" else read_panel(a.panel)
    res = check(read_arms(a.arms, a.us, a.bb), read_live(a.live), a.us, a.bb, a.gap_tol, a.level_tol, a.bb_skips, panel)
    text = report(res, a.arms, a.us, a.bb)
    if a.out:
        Path(a.out).parent.mkdir(parents=True, exist_ok=True)
        Path(a.out).write_text(text + "\n")
    print(text)
    return 0 if res["verdict"] == "PASS" else FAIL_EXIT


if __name__ == "__main__":
    sys.exit(main())
