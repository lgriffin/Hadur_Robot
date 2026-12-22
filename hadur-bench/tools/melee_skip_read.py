#!/usr/bin/env python3
"""Where a melee arm's skipped turns land, from the hadur.log files a bench run already wrote.

  python3 melee_skip_read.py --out READ.md LABEL=RUN_DIR [LABEL=RUN_DIR ...]

RUN_DIR is a bench output folder (F*/battles/*/hadur.log). Per arm it counts, per battle:
  skips        the core's "WARNING: Turn skipped" lines
  by round     the same split by round: 0-4, 5-14, 15-24, 25+
  start        skips in the first 10 turns of a round (round-start work)
  slow ticks   TIME-1 budget raises (P records to level 1): ticks over 70% of the 3 ms allowance
Used by pc-melee-skips to tell a steady per-tick cost (skips spread over every round, slow ticks up)
from one that grows with the battle (skips rising by round) or a round-start cost.
"""
import argparse
import glob
import os
import sys
from collections import defaultdict

BUCKETS = ((0, 4, "0-4"), (5, 14, "5-14"), (15, 24, "15-24"), (25, 10 ** 6, "25+"))


def bucket(rnd):
    for lo, hi, name in BUCKETS:
        if lo <= rnd <= hi:
            return name
    return BUCKETS[-1][2]


def read_log(path):
    out = defaultdict(int)
    rounds = set()
    for line in open(path, errors="replace"):
        parts = line.rstrip("\n").split(",", 2)
        if len(parts) < 3:
            continue
        try:
            rnd, turn = int(parts[0]), int(parts[1])
        except ValueError:
            continue
        rounds.add(rnd)
        body = parts[2]
        if body.startswith("WARNING: Turn skipped"):
            out["skips"] += 1
            out["r" + bucket(rnd)] += 1
            if turn <= 10:
                out["start"] += 1
        elif body.startswith("P,") and ",budget,1.0000," in body:
            out["slow"] += 1
    for lo, hi, name in BUCKETS:
        out["n" + name] += sum(1 for r in rounds if lo <= r <= hi)
    return out


def read_arm(run_dir):
    logs = sorted(glob.glob(os.path.join(run_dir, "F*", "battles", "*", "hadur.log")))
    tot = defaultdict(int)
    for p in logs:
        for k, v in read_log(p).items():
            tot[k] += v
    return len(logs), tot


def main(argv=None):
    ap = argparse.ArgumentParser()
    ap.add_argument("--out", required=True)
    ap.add_argument("arms", nargs="+", help="LABEL=RUN_DIR")
    a = ap.parse_args(argv)
    rows = []
    for spec in a.arms:
        label, _, run_dir = spec.partition("=")
        n, t = read_arm(run_dir)
        if n == 0:
            print("no hadur.log under " + run_dir, file=sys.stderr)
            return 1
        per_round = []
        for _, _, name in BUCKETS:
            r = t["n" + name]
            per_round.append("%.2f" % (t["r" + name] / r) if r else "-")
        rows.append("| %s | %d | %.1f | %s | %.1f | %.1f |" % (
            label, n, t["skips"] / n, " / ".join(per_round), t["start"] / n, t["slow"] / n))
    with open(a.out, "w") as f:
        f.write("# Melee skipped turns by round and slow ticks\n\n")
        f.write("Per battle: skips, skips per round in rounds 0-4 / 5-14 / 15-24 / 25+, skips in a round's first 10 turns, "
                "and slow ticks (TIME-1 budget raises: a tick over 70% of the 3 ms allowance).\n\n")
        f.write("| Arm | Battles | Skips | Skips a round by rounds | Start skips | Slow ticks |\n")
        f.write("|---|---|---|---|---|---|\n")
        f.write("\n".join(rows) + "\n")
    return 0


if __name__ == "__main__":
    sys.exit(main())
