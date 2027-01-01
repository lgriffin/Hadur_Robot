#!/usr/bin/env python3
"""BENCH-617: what the skipped turns of a turn-log build are, per arm.

Reads every battle folder of a work directory whose robot was built with the turnlog ablation: TURNT lines (a turn over
0.8 ms: round, turn, wall clock ms, turn microseconds, core call microseconds), TURNS lines (running totals) and the
engine's skipped-turn lines in hadur.log, and the arm from arm-row.tsv. The first skipped turn of each run is put in
one class: the turn before it was long and so was its core call (our turn held up while it computes), the turn was
long outside the core call, or no long turn of ours was logged (a stall outside our code). Standard library only.
"""
import argparse
import glob
import os
import re
import sys
from collections import Counter, defaultdict

TURNT = re.compile(r"TURNT,(\d+),(\d+),\d+,(\d+),(-?\d+)")
TURNS = re.compile(r"TURNS,\d+,\d+,(\d+),(\d+)")
SKIP = re.compile(r"^(\d+),\d+,SYSTEM: .* skipped turn (\d+)")
LONG_US = 2500

CORE, OUTSIDE, STALL = "our turn long in the core call", "our turn long outside the core call", "no long turn of ours (stall outside our code)"


def battle(lines):
    """Returns (turns, total microseconds, turns over 3 ms, skips, Counter of first-skip classes)."""
    long_turn, skipped = {}, []
    turns = micros = over = 0
    for line in lines:
        m = SKIP.match(line)
        if m:
            skipped.append((int(m.group(1)), int(m.group(2))))
            continue
        m = TURNT.search(line)
        if m:
            r, t, wall, core = (int(g) for g in m.groups())
            long_turn[(r, t)] = (wall, core)
            over += wall > 3000
            continue
        m = TURNS.search(line)
        if m:
            turns, micros = int(m.group(1)), int(m.group(2))
    kinds = Counter()
    seen = set(skipped)
    for r, t in skipped:
        if (r, t - 1) in seen:
            continue
        cause = next((long_turn[(r, t - d)] for d in (1, 0, 2) if (r, t - d) in long_turn and long_turn[(r, t - d)][0] > LONG_US), None)
        kinds[STALL if cause is None else CORE if cause[1] > LONG_US else OUTSIDE] += 1
    return turns, micros, over, len(skipped), kinds


def by_robot(f, robots, arm, controls):
    """Mean turn by opponent for each arm, and the arm over the slower control, the slowest ratio first."""
    f.write("\n## Mean turn by robot, us\n\n| robot | %s | %s | %s v the slower |\n|---|%s---:|---:|\n"
            % (" | ".join(controls), arm, arm, "---:|" * len(controls)))
    rows = []
    for name, cells in robots.items():
        if any(k not in cells for k in controls + [arm]):
            continue
        mean = {k: cells[k][1] / cells[k][0] for k in controls + [arm]}
        rows.append((100.0 * (mean[arm] / max(mean[k] for k in controls) - 1), name, mean))
    for over, name, mean in sorted(rows, key=lambda r: (-r[0], r[1])):
        f.write("| %s | %s | %.0f | %+.1f%% |\n" % (name, " | ".join("%.0f" % mean[k] for k in controls), mean[arm], over))
    if len(rows) < len(robots):
        f.write("\nLeft out for a missing arm: %d.\n" % (len(robots) - len(rows)))


PHASES = ("first 30 turns", "rest of round 1", "later, runs of 1 to 4", "later, runs of 5 or more")


def phase(lines):
    """Skipped turns of one battle in each of PHASES."""
    at = [(int(m.group(1)), int(m.group(2))) for m in map(SKIP.match, lines) if m]
    out, i = [0, 0, 0, 0], 0
    while i < len(at):
        j = i + 1
        while j < len(at) and at[j] == (at[i][0], at[i][1] + j - i):
            j += 1
        r, t = at[i]
        out[(0 if t <= 30 else 1) if r == 0 else 2 if j - i < 5 else 3] += j - i
        i = j
    return out


def by_phase(f, phases):
    f.write("\n## Skips a battle by when they fell\n\nA run of skips counts whole where it starts.\n\n| arm | %s | median battle |\n|---|%s---:|\n" % (" | ".join(PHASES), "---:|" * len(PHASES)))
    for arm in sorted(phases):
        rows = phases[arm]
        total = sorted(map(sum, rows))
        f.write("| %s | %s | %d |\n" % (arm, " | ".join("%.1f" % (sum(r[i] for r in rows) / len(rows)) for i in range(4)), total[len(total) // 2]))


def main(argv=None):
    ap = argparse.ArgumentParser(description=__doc__.splitlines()[0])
    ap.add_argument("work", help="a bench work directory with battles/*/hadur.log")
    ap.add_argument("--out", required=True)
    ap.add_argument("--by-phase", action="store_true", help="add a table of skips a battle by when in the battle they fell")
    ap.add_argument("--by-robot", metavar="ARM", help="add a table of mean turn time by opponent, this arm over the slower control")
    ap.add_argument("--controls", default="c,aa", help="the arms --by-robot compares with")
    a = ap.parse_args(argv)
    arms = defaultdict(lambda: [0, 0, 0, 0, 0, Counter()])
    robots = defaultdict(lambda: defaultdict(lambda: [0, 0]))
    phases = defaultdict(list)
    for d in sorted(glob.glob(os.path.join(a.work, "battles", "*"))):
        try:
            with open(os.path.join(d, "arm-row.tsv")) as f:
                row = f.read().rstrip("\n").split("\t")
                arm = row[0]
            with open(os.path.join(d, "hadur.log"), errors="ignore") as f:
                lines = f.readlines()
            turns, micros, over, skips, kinds = battle(lines)
        except OSError:
            continue
        if turns == 0:
            continue
        s = arms[arm]
        s[0] += 1
        s[1] += turns
        s[2] += micros
        s[3] += over
        s[4] += skips
        s[5].update(kinds)
        phases[arm].append(phase(lines))
        if len(row) > 2:
            cell = robots[row[2]][arm]
            cell[0] += turns
            cell[1] += micros
    with open(a.out, "w") as f:
        f.write("# Turn log: what the skipped turns are, per arm\n\n")
        f.write("| arm | battles | mean turn us | turns over 3 ms a battle | skips a battle | first skips | %s | %s | %s |\n|---|---:|---:|---:|---:|---:|---:|---:|---:|\n" % (CORE, OUTSIDE, STALL))
        for arm in sorted(arms):
            n, turns, micros, over, skips, kinds = arms[arm]
            first = sum(kinds.values())
            share = lambda k: "n/a" if first == 0 else "%.0f%%" % (100.0 * kinds[k] / first)
            f.write("| %s | %d | %.0f | %.1f | %.1f | %d | %s | %s | %s |\n" % (arm, n, micros / turns, over / n, skips / n, first, share(CORE), share(OUTSIDE), share(STALL)))
        if not arms:
            f.write("No battle with a turn log was found.\n")
        if a.by_phase:
            by_phase(f, phases)
        if a.by_robot:
            by_robot(f, robots, a.by_robot, a.controls.split(","))
    print("turn log: %d arms" % len(arms))
    return 0


if __name__ == "__main__":
    sys.exit(main())
