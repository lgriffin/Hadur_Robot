#!/usr/bin/env python3
"""BENCH-611: the level of one jar on one host, from the per-battle result files of a bench run.

    python3 tools/host_level.py WORKDIR [--opponent "stelo.NeuroVortex 2.0"] [--out REPORT.md]

WORKDIR is a bench output directory (work/NAME): every battles/OPPONENT-SEED-ARM/result.csv is read. For each
arm (and opponent) the report prints the battles, the mean score share, the share of rounds won (firsts / rounds),
ticks a round, our and their hit rate, and our skipped turns a battle. Run on a cloud run and on a PC run of the
same arms and seeds, the two tables show where the hosts part (score, round length, hit rate) before any lever is
blamed. The opponent's skipped turns come from battles/*/their-skips.txt (BENCH-612), which only runs made after that change carry (n/a otherwise). Standard library only.
"""
import argparse
import collections
import csv
import glob
import os
import re
import statistics as st


def load(work):
    """Rows of one work directory. A multi-arm run names its battles OPPONENT-SEED-ARM; a single-arm run (one robot jar, one
    run an arm, as in the gauntlet cards) names them OPPONENT-SEED, and its arm is the last word of the directory name
    (work/pc-gauntlet-ct is arm ct)."""
    rows = []
    dir_arm = os.path.basename(os.path.normpath(work)).rsplit("-", 1)[-1]
    for d in sorted(glob.glob(os.path.join(work, "battles", "*"))):
        m = re.match(r"^(.*)-(\d+)-([^-]+)$", os.path.basename(d))
        if not m:
            m1 = re.match(r"^(.*)-(\d+)$", os.path.basename(d))
            m = m1 and type("M", (), {"group": lambda self, i, m1=m1: (m1.group(1), m1.group(2), dir_arm)[i - 1]})()
        res = os.path.join(d, "result.csv")
        if not (m and os.path.exists(res)):
            continue
        r = next(csv.DictReader(open(res, newline="", encoding="utf8")), None)
        if r and r.get("ok") == "true":
            ts = os.path.join(d, "their-skips.txt")
            r["theirSkips"] = open(ts).read().strip() if os.path.exists(ts) else ""
            rows.append((m.group(3), m.group(1), r))
    return rows


def f(r, k):
    try:
        return float(r[k])
    except (KeyError, ValueError):
        return float("nan")


def theirs(rs):
    v = [float(r["theirSkips"]) for r in rs if r.get("theirSkips", "") != ""]
    return f"{st.mean(v):.1f}" if v else "n/a"


def per1000(rs):
    v = [1000 * float(r["theirSkips"]) / f(r, "turns") for r in rs if r.get("theirSkips", "") != "" and f(r, "turns") > 0]
    return f"{st.mean(v):.2f}" if v else "n/a"


def corr(rs):
    """Pearson r, within one arm, of the opponent's skips per 1,000 ticks against our score share (n/a under 4 battles)."""
    pts = [(1000 * float(r["theirSkips"]) / f(r, "turns"), 100 * f(r, "score") / (f(r, "score") + f(r, "theirScore")))
           for r in rs if r.get("theirSkips", "") != "" and f(r, "turns") > 0]
    if len(pts) < 4:
        return "n/a"
    x, y = zip(*pts)
    sx, sy = st.pstdev(x), st.pstdev(y)
    if sx == 0 or sy == 0:
        return "n/a"
    mx, my = st.mean(x), st.mean(y)
    return f"{sum((a - mx) * (b - my) for a, b in pts) / len(pts) / (sx * sy):+.2f}"


def rates(rows, opponent=None):
    """Mean of the opponent's skipped turns per 1,000 ticks, per (opponent, arm). An arm with any battle that lacks its count is left out."""
    g = collections.defaultdict(list)
    bad = set()
    for arm, opp, r in rows:
        if opponent is not None and opp != opponent.replace(" ", "_"):
            continue
        if r.get("theirSkips", "") != "" and f(r, "turns") > 0:
            g[(opp, arm)].append(1000 * float(r["theirSkips"]) / f(r, "turns"))
        else:
            bad.add((opp, arm))
    return {k: st.mean(v) for k, v in g.items() if k not in bad}, {k for k in bad}


def rises(rows, control, max_rise=5.0, opponent=None):
    """BENCH-614: arms whose opponent skips more turns per 1,000 ticks than the control arm's, by more than max_rise.

    On a slow host a lead made by an arm that lengthens the rounds can come from the opponent running short of turns,
    which a faster host does not repeat: such a lead does not count on a cloud run. An arm (or its control) with a battle
    that has no count cannot be checked and is flagged too, with rate None. Returns [(opponent, arm, rate, control rate)].
    """
    r, missing = rates(rows, opponent)
    arms = {(opp, arm) for arm, opp, _ in rows if opponent is None or opp == opponent.replace(" ", "_")}
    out = []
    for (opp, arm) in sorted(arms):
        if arm == control:
            continue
        c = r.get((opp, control))
        x = r.get((opp, arm))
        if x is None or c is None:
            out.append((opp, arm, x, c))
        elif x - c > max_rise:
            out.append((opp, arm, x, c))
    return out


def table(rows, opponent=None):
    g = collections.defaultdict(list)
    for arm, opp, r in rows:
        if opponent is None or opp == opponent.replace(" ", "_"):
            g[(opp, arm)].append(r)
    out = ["| opponent | arm | battles | score share | rounds won | ticks a round | our hit rate | their hit rate | our skips a battle | their skips a battle | their skips per 1,000 ticks | r (their skips v our share) |",
           "|---|---|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|"]
    for (opp, arm), rs in sorted(g.items()):
        share = st.mean(100 * f(r, "score") / (f(r, "score") + f(r, "theirScore")) for r in rs)
        won = st.mean(100 * f(r, "firsts") / f(r, "rounds") for r in rs)
        ticks = st.mean(f(r, "turns") / f(r, "rounds") for r in rs)
        out.append(f"| {opp} | {arm} | {len(rs)} | {share:.1f} | {won:.1f}% | {ticks:.0f} | {st.mean(f(r, 'ourHitRate') for r in rs):.3f} "
                   f"| {st.mean(f(r, 'theirHitRate') for r in rs):.3f} | {st.mean(f(r, 'skippedTurns') for r in rs):.1f} "
                   f"| {theirs(rs)} | {per1000(rs)} | {corr(rs)} |")
    return "\n".join(out)


if __name__ == "__main__":
    p = argparse.ArgumentParser()
    p.add_argument("work", nargs="+", help="one or more work directories (a single-arm run's arm is the last word of its directory name)")
    p.add_argument("--opponent")
    p.add_argument("--out")
    p.add_argument("--control", help="control arm: flag every arm whose opponent skips more turns per 1,000 ticks than it does (BENCH-613)")
    p.add_argument("--max-rise", type=float, default=5.0, help="allowed rise in the opponent's skips per 1,000 ticks over the control (default 5)")
    a = p.parse_args()
    rows = [r for w in a.work for r in load(w)]
    text = "# Level of each arm on this host\n\n" + table(rows, a.opponent) + "\n"
    bad = rises(rows, a.control, a.max_rise, a.opponent) if a.control else []
    for opp, arm, x, c in bad:
        if x is None or c is None:
            text += (f"\nNOT COUNTED: {opp} arm {arm}: the opponent's skipped turns are missing for some battles of the arm or of {a.control}, "
                     "so the lead cannot be checked on this host; read it on the PC before it counts.\n")
        else:
            text += (f"\nNOT COUNTED: {opp} arm {arm}: the opponent skips {x:.1f} turns per 1,000 ticks against {c:.1f} for {a.control}. "
                     "A lead on this host may come from the opponent running short of turns; read it on the PC before it counts.\n")
    if a.out:
        open(a.out, "w", encoding="utf8").write(text)
    print(text)
    if bad:
        raise SystemExit(2)
