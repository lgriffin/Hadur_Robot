#!/usr/bin/env python3
"""BENCH-604: skipped turns a battle and per 1,000 ticks, by arm, split by whether the energy race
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

SKIP = re.compile(r"skipped turn (\d+)")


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
    """Returns (skips, events): skips as (round, turn); events as round -> list of (tick, on).

    The turn of a skip is the one the engine names in its message, and a race record's round and
    tick are the record's own (fields 4 and 5), not the turn at which the log harvested the line.
    """
    skips = []
    events = defaultdict(list)
    with open(log_path, errors="replace") as fh:
        for line in fh:
            parts = line.rstrip("\n").split(",")
            if len(parts) < 3:
                continue
            try:
                rnd = int(parts[0])
            except ValueError:
                continue
            m = SKIP.search(line)
            if m:
                skips.append((rnd, int(m.group(1))))
            elif parts[2] == "P" and "race-power" in parts and parts[-1] in ("race_on", "race_off"):
                try:
                    rec_round, rec_tick = int(parts[3]), int(parts[4])
                except (IndexError, ValueError):
                    continue
                events[rec_round].append((rec_tick, parts[-1] == "race_on"))
    return skips, events


def race_spans(events, rounds):
    """Race-on spans per round as round -> list of (start, end) ticks.

    The duel keeps its race state across rounds and logs only changes, so each round starts in the
    state the previous round ended in.
    """
    spans = {}
    on = False
    for rnd in sorted(rounds):
        length = rounds[rnd]
        cur = []
        start = 0 if on else None
        for tick, now in sorted(events.get(rnd, [])):
            if now and start is None:
                start = tick
            elif not now and start is not None:
                cur.append((start, tick))
                start = None
            on = now
        if start is not None:
            cur.append((start, length))
        spans[rnd] = cur
    return spans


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
        spans = race_spans(events, ticks)
        for rnd, cur in spans.items():
            a["race_ticks"] += sum(max(0, min(e, ticks[rnd]) - b) for b, e in cur)
        a["race_skips"] += sum(1 for rnd, t in skips if any(b <= t < e for b, e in spans.get(rnd, [])))
    return dict(arms)


def per_k(skips, ticks):
    return 1000.0 * skips / ticks if ticks else float("nan")


def table(arms):
    out = ["| Arm | Battles | Ticks a battle | Skips a battle | Skips per 1,000 ticks | Race ticks a battle | Race share | Skips per 1,000 race ticks | Skips per 1,000 other ticks |",
           "|---|---:|---:|---:|---:|---:|---:|---:|---:|"]
    for name in sorted(arms):
        a = arms[name]
        n = a["battles"]
        other_t, other_s = a["ticks"] - a["race_ticks"], a["skips"] - a["race_skips"]
        out.append("| %s | %d | %.0f | %.1f | %.2f | %.0f | %.0f%% | %.2f | %.2f |" % (
            name, n, a["ticks"] / n, a["skips"] / n, per_k(a["skips"], a["ticks"]), a["race_ticks"] / n,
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
