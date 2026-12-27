#!/usr/bin/env python3
"""BENCH-597: skipped turns a battle and per 1,000 ticks, by arm, split by whether the energy race
(POW-17) was choosing the power at the time.

Reads each battle directory under WORK/battles/<opponent>-<seed>-<arm>/: rounds.tsv for the ticks
of each round, hadur.log for the engine's "skipped turn" lines (round,turn,...) and the race-power
policy lines (round,tick,P,...,race_on|race_off).

Usage: skip_rate.py WORK [--out FILE.md]
"""
import argparse
import csv
import glob
import os
import re
import sys
from collections import defaultdict


def battle_arm(path):
    """The arm is the part of the battle directory's name after its last '-'."""
    return os.path.basename(path.rstrip("/")).rsplit("-", 1)[-1]


def round_ticks(rounds_tsv):
    ticks = {}
    with open(rounds_tsv, newline="") as fh:
        for row in csv.DictReader(fh, delimiter="\t"):
            try:
                ticks[int(row["round"])] = int(row["ticks"])
            except (KeyError, ValueError):
                continue
    return ticks


def read_log(log_path):
    """Returns (skips, race_spans): skips as (round, turn); race_spans as round -> list of [start, end) ticks."""
    skips = []
    events = defaultdict(list)
    with open(log_path, errors="replace") as fh:
        for line in fh:
            parts = line.rstrip("\n").split(",")
            if len(parts) < 3:
                continue
            try:
                rnd, tick = int(parts[0]), int(parts[1])
            except ValueError:
                continue
            if "skipped turn" in line:
                skips.append((rnd, tick))
            elif parts[2] == "P" and "race-power" in parts:
                if parts[-1] == "race_on":
                    events[rnd].append((tick, True))
                elif parts[-1] == "race_off":
                    events[rnd].append((tick, False))
    return skips, events


def race_ticks(events, rnd, length):
    """Ticks of round rnd with the race on, and a test for whether a tick is in the race."""
    spans = []
    start = None
    for tick, on in sorted(events.get(rnd, [])):
        if on and start is None:
            start = tick
        elif not on and start is not None:
            spans.append((start, tick))
            start = None
    if start is not None:
        spans.append((start, length))
    total = sum(max(0, min(e, length) - s) for s, e in spans)
    return total, (lambda t: any(s <= t < e for s, e in spans))


def summarise(work):
    arms = defaultdict(lambda: {"battles": 0, "ticks": 0, "skips": 0, "race_ticks": 0, "race_skips": 0})
    for d in sorted(glob.glob(os.path.join(work, "battles", "*"))):
        rt, log = os.path.join(d, "rounds.tsv"), os.path.join(d, "hadur.log")
        if not (os.path.isfile(rt) and os.path.isfile(log)):
            continue
        ticks = round_ticks(rt)
        if not ticks:
            continue
        skips, events = read_log(log)
        a = arms[battle_arm(d)]
        a["battles"] += 1
        a["ticks"] += sum(ticks.values())
        a["skips"] += len(skips)
        in_race = {}
        for rnd, length in ticks.items():
            total, test = race_ticks(events, rnd, length)
            a["race_ticks"] += total
            in_race[rnd] = test
        a["race_skips"] += sum(1 for rnd, t in skips if rnd in in_race and in_race[rnd](t))
    return dict(arms)


def per_k(skips, ticks):
    return 1000.0 * skips / ticks if ticks else float("nan")


def table(arms):
    out = ["| Arm | Battles | Ticks a battle | Skips a battle | Skips per 1,000 ticks | Race ticks | Skips per 1,000 race ticks | Skips per 1,000 other ticks |",
           "|---|---:|---:|---:|---:|---:|---:|---:|"]
    for name in sorted(arms):
        a = arms[name]
        n = a["battles"]
        other_t, other_s = a["ticks"] - a["race_ticks"], a["skips"] - a["race_skips"]
        out.append("| %s | %d | %.0f | %.1f | %.2f | %.0f%% | %.2f | %.2f |" % (
            name, n, a["ticks"] / n, a["skips"] / n, per_k(a["skips"], a["ticks"]),
            100.0 * a["race_ticks"] / a["ticks"] if a["ticks"] else 0,
            per_k(a["race_skips"], a["race_ticks"]), per_k(other_s, other_t)))
    return "\n".join(out)


def main(argv=None):
    ap = argparse.ArgumentParser()
    ap.add_argument("work")
    ap.add_argument("--out")
    args = ap.parse_args(argv)
    arms = summarise(args.work)
    if not arms:
        sys.exit("no battles with rounds.tsv and hadur.log under %s" % args.work)
    text = "# Skipped turns by arm\n\nFiles: `%s`\n\n%s\n" % (args.work, table(arms))
    if args.out:
        with open(args.out, "w") as fh:
            fh.write(text)
    print(text)


if __name__ == "__main__":
    main()
