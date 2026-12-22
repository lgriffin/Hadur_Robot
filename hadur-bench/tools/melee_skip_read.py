#!/usr/bin/env python3
"""Where a melee arm's skipped turns land, from the hadur.log files a bench run already wrote.

  python3 melee_skip_read.py --out READ.md LABEL=RUN_DIR [LABEL=RUN_DIR ...]

RUN_DIR is a bench output folder (F*/battles/*/hadur.log). Per arm it counts, per battle:
  skips        the skippedTurns column of rounds.csv, summed over the battle's rounds
  by round     the same split by round: 0-4, 5-14, 15-24, 25+, per completed round (rounds.csv rows)
  start        skips at turn 10 or earlier of a round, by the turn each "WARNING: Turn skipped at N" names
  raises       TIME-1 budget raises (P records to level 1): the start of each run of ticks over 70% of
               the 3 ms allowance; a run of slow ticks counts once
Used by pc-melee-skips to tell a steady per-tick cost (skips spread over every round, budget raises up)
from one that grows with the battle (skips rising by round) or a round-start cost.
"""
import argparse
import csv
import glob
import os
import re
import sys
from collections import defaultdict

BUCKETS = ((0, 4, "0-4"), (5, 14, "5-14"), (15, 24, "15-24"), (25, 10 ** 6, "25+"))


def bucket(rnd):
    for lo, hi, name in BUCKETS:
        if lo <= rnd <= hi:
            return name
    return BUCKETS[-1][2]


def read_log(path):
    """Start skips and budget raises from one hadur.log."""
    out = defaultdict(int)
    for line in open(path, errors="replace"):
        parts = line.rstrip("\n").split(",", 2)
        if len(parts) < 3:
            continue
        body = parts[2]
        if body.startswith("WARNING: Turn skipped at "):
            try:
                turn = int(body.rsplit(" ", 1)[1])
            except ValueError:
                continue
            if turn <= 10:
                out["start"] += 1
        elif body.startswith("P,") and ",budget,1.0000," in body:
            out["raises"] += 1
    return out


def read_rounds(path):
    """Skips by round bucket and completed rounds per bucket from one rounds.csv."""
    out = defaultdict(int)
    with open(path, newline="") as f:
        for row in csv.DictReader(f):
            try:
                rnd, sk = int(row["round"]), int(row["skippedTurns"])
            except (KeyError, ValueError):
                continue
            name = bucket(rnd)
            out["n" + name] += 1
            out["r" + name] += sk
            out["skips"] += sk
    return out


def slot(path):
    """The seed slot of a melee battle folder (melee-<slot>), or None."""
    m = re.match(r"melee-(\d+)$", os.path.basename(path))
    return int(m.group(1)) if m else None


def battle_dirs(run_dir, max_slot=None):
    """Battle folders of a run: <run>/battles/* for one field, <run>/F*/battles/* for a suite; with
    max_slot, only melee-<slot> folders with slot <= max_slot (the first max_slot seeds)."""
    found = glob.glob(os.path.join(run_dir, "battles", "*")) + glob.glob(os.path.join(run_dir, "F*", "battles", "*"))
    out = [d for d in found if os.path.isfile(os.path.join(d, "rounds.csv"))]
    if max_slot is not None:
        out = [d for d in out if slot(d) is not None and slot(d) <= max_slot]
    return sorted(out)


def read_arm(run_dir, max_slot=None):
    dirs = battle_dirs(run_dir, max_slot)
    tot = defaultdict(int)
    for d in dirs:
        for k, v in read_rounds(os.path.join(d, "rounds.csv")).items():
            tot[k] += v
        log = os.path.join(d, "hadur.log")
        if os.path.isfile(log):
            for k, v in read_log(log).items():
                tot[k] += v
    return len(dirs), tot


def main(argv=None):
    ap = argparse.ArgumentParser()
    ap.add_argument("--out", required=True)
    ap.add_argument("--max-slot", type=int, default=None,
                    help="read only melee-<slot> battles with slot <= this (the first seeds of each run)")
    ap.add_argument("--same-battles", action="store_true",
                    help="fail unless every arm read the same number of battles")
    ap.add_argument("arms", nargs="+", help="LABEL=RUN_DIR")
    a = ap.parse_args(argv)
    rows = []
    for spec in a.arms:
        label, _, run_dir = spec.partition("=")
        n, t = read_arm(run_dir, a.max_slot)
        if n == 0:
            print("no battles with rounds.csv under " + run_dir, file=sys.stderr)
            return 1
        per_round = []
        for _, _, name in BUCKETS:
            r = t["n" + name]
            per_round.append("%.2f" % (t["r" + name] / r) if r else "-")
        rows.append("| %s | %d | %.1f | %s | %.1f | %.1f |" % (
            label, n, t["skips"] / n, " / ".join(per_round), t["start"] / n, t["raises"] / n))
    counts = sorted({int(r.split("|")[2]) for r in rows})
    if a.same_battles and len(counts) > 1:
        print("arms read different battle counts: " + ", ".join(r.split("|")[1].strip() + " " + r.split("|")[2].strip() for r in rows), file=sys.stderr)
        return 1
    with open(a.out, "w") as f:
        f.write("# Melee skipped turns by round and slow ticks\n\n")
        f.write("Per battle: skips (rounds.csv), skips per completed round in rounds 0-4 / 5-14 / 15-24 / 25+, skips in a round's first 10 turns, "
                "and TIME-1 budget raises (the start of each run of ticks over 70% of the 3 ms allowance).\n\n")
        f.write("| Arm | Battles | Skips | Skips a round by rounds | Start skips | Budget raises |\n")
        f.write("|---|---|---|---|---|---|\n")
        f.write("\n".join(rows) + "\n")
    return 0


if __name__ == "__main__":
    sys.exit(main())
