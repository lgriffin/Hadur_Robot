#!/usr/bin/env python3
"""BENCH-650: pick, for each robot of a many-arm stage 1, the one arm that goes to stage 2, with a bar set by the controls.

Stage 1 runs the control (c), its A/A copy (aa) and the setting arms on every robot, a few paired seeds each. Per robot the
copy's lead over the control is pure noise, so the bar is taken from it: the larger of --min-bar share points and --sd-mult
times the standard deviation, over the robots, of the copy's mean lead over the control. A robot's best arm (largest mean
lead over the control on its paired seeds) is picked when that mean reaches the bar, the arm leads on at least --min-wins of
the seeds, and every one of the --seeds pairs of the arm, the control and the copy finished. Picks are ranked by mean lead
and cut at --max. One stage-2 set file is written for each arm (the panel lines of the robots that arm won). The ranking of every robot and
arm goes into the tsv. Stage 1 is a filter and credits nothing.
"""
import argparse
import csv
import math
import sys
from collections import defaultdict


def read(path):
    cells = defaultdict(dict)
    with open(path, newline="") as f:
        for row in csv.DictReader(f, delimiter="\t"):
            if row.get("ok") == "true":
                cells[row["opponent"]][(row["arm"], row["seed"])] = 100.0 * float(row["score_share"])
    return cells


def lead(c, arm, control, seeds):
    common = sorted({s for a, s in c if a == arm} & {s for a, s in c if a == control})
    return [c[(arm, s)] - c[(control, s)] for s in common] if len(common) >= seeds else []


def bar(copy_means, min_bar, sd_mult):
    n = len(copy_means)
    if n < 2:
        return min_bar
    m = sum(copy_means) / n
    sd = math.sqrt(sum((x - m) ** 2 for x in copy_means) / (n - 1))
    return max(min_bar, sd_mult * sd)


def pick(cells, arms, control, copy, seeds, min_bar, sd_mult, min_wins, cap, rank_spread=False):
    copy_means = []
    for c in cells.values():
        d = lead(c, copy, control, seeds)
        if d:
            copy_means.append(sum(d) / len(d))
    b = bar(copy_means, min_bar, sd_mult)
    spread = {}
    if rank_spread:
        for robot, c in cells.items():
            d = lead(c, copy, control, seeds)
            if len(d) >= 2:
                m = sum(d) / len(d)
                spread[robot] = math.sqrt(sum((x - m) ** 2 for x in d) / (len(d) - 1))
        ordered = sorted(spread.values())
        floor = 0.5 * ordered[len(ordered) // 2] if ordered else 0.0
        floor = max(floor, 1e-6)
    table, picks = {}, []
    for robot, c in cells.items():
        if not lead(c, copy, control, seeds):
            table[robot] = None
            continue
        row = {}
        for arm in arms:
            d = lead(c, arm, control, seeds)
            if d:
                row[arm] = (sum(d) / len(d), sum(1 for x in d if x > 0))
        table[robot] = row
        if row:
            best = max(row, key=lambda a: (row[a][0], a))
            mean, wins = row[best]
            if mean >= b and wins >= min_wins:
                picks.append((mean, robot, best))
    if rank_spread:
        picks.sort(key=lambda p: (-p[0] / max(spread.get(p[1], 0.0), floor), p[1]))
    else:
        picks.sort(key=lambda p: (-p[0], p[1]))
    return b, picks[:cap], table, copy_means


def left_out(table, b, min_wins, picked):
    """The robots whose best arm met the bar and the seed count but fell to the --max cut, best lead first."""
    out = []
    for robot, row in table.items():
        if not row or robot in picked:
            continue
        mean, wins = max(row.values())
        if mean >= b and wins >= min_wins:
            out.append((mean, robot))
    return [r for _, r in sorted(out, key=lambda x: (-x[0], x[1]))]


def set_lines(path):
    with open(path) as f:
        return [l.rstrip("\n") for l in f if l.strip() and not l.startswith("#")]


def main(argv=None):
    ap = argparse.ArgumentParser(description=__doc__.splitlines()[0])
    ap.add_argument("arms_tsv")
    ap.add_argument("--panel", required=True)
    ap.add_argument("--arms", required=True, help="comma list of setting arms")
    ap.add_argument("--control", default="c")
    ap.add_argument("--copy", default="aa")
    ap.add_argument("--seeds", type=int, default=3)
    ap.add_argument("--min-bar", type=float, default=1.0)
    ap.add_argument("--sd-mult", type=float, default=1.0)
    ap.add_argument("--min-wins", type=int, default=2)
    ap.add_argument("--max", type=int, default=60)
    ap.add_argument("--rank-spread", action="store_true", help="when more pass than --max, keep those with the largest lead over the spread of the copy's own per-seed lead (floored at half the median), not the largest raw lead")
    ap.add_argument("--out-prefix", required=True, help="writes <prefix>-<arm>.txt for each arm with picks")
    ap.add_argument("--out-tsv", required=True)
    a = ap.parse_args(argv)
    arms = a.arms.split(",")
    cells = read(a.arms_tsv)
    b, picks, table, copy_means = pick(cells, arms, a.control, a.copy, a.seeds, a.min_bar, a.sd_mult, a.min_wins, a.max, a.rank_spread)
    panel = {l.split(" | ")[0]: l for l in set_lines(a.panel)}
    missing = [r for _, r, _ in picks if r not in panel]
    if missing:
        print("picked robots not in the panel: " + ", ".join(sorted(missing)), file=sys.stderr)
        return 1
    by_arm = defaultdict(list)
    for _, r, arm in picks:
        by_arm[arm].append(panel[r])
    for arm in arms:
        with open("%s-%s.txt" % (a.out_prefix, arm), "w") as f:
            f.write("# stage 2, arm %s: %d picked from stage 1\n" % (arm, len(by_arm[arm])))
            f.write("".join(l + "\n" for l in by_arm[arm]))
    picked = {r: arm for _, r, arm in picks}
    cut = left_out(table, b, a.min_wins, picked)
    with open(a.out_tsv, "w") as f:
        f.write("# bar %.2f share points (copy sd over %d robots %.2f, floor %.2f); %d picked\n" % (
            b, len(copy_means), (b / a.sd_mult) if a.sd_mult else 0, a.min_bar, len(picks)))
        if cut:
            f.write("# %d more met the bar and were left out by the cut at %d: %s\n" % (len(cut), a.max, ", ".join(cut)))
        f.write("robot\tbest_arm\tbest_mean_lead\tbest_seeds_ahead\tpicked\t" + "\t".join(arms) + "\n")
        for robot in sorted(panel, key=lambda r: (-(max((v[0] for v in (table.get(r) or {}).values()), default=-999)), r)):
            row = table.get(robot)
            if not row:
                f.write("%s\tn/a\tn/a\t0\tno\t%s\n" % (robot, "\t".join("n/a" for _ in arms)))
                continue
            best = max(row, key=lambda x: (row[x][0], x))
            f.write("%s\t%s\t%.2f\t%d\t%s\t%s\n" % (robot, best, row[best][0], row[best][1], "yes" if robot in picked else "no",
                    "\t".join("%.2f" % row[x][0] if x in row else "n/a" for x in arms)))
    print("bar %.2f; stage 2: %d robots (%s)" % (b, len(picks), ", ".join("%s %d" % (x, len(by_arm[x])) for x in arms)))
    if cut:
        print("%d more met the bar and were left out by the cut at %d: %s" % (len(cut), a.max, ", ".join(cut)))
    return 0  # no picks is a result: empty stage-2 sets, and the card goes on to its results PR


if __name__ == "__main__":
    sys.exit(main())
