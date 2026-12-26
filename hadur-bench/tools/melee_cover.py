"""Bullets that meet bullets in the melee crowd, from a melee run fought with --melee-trace true.

The melee rows on stray fire put Hadur's gap to the reference in damage from bullets aimed at other robots, and the
1v1 ledger (C10) found the reference's own bullets stop more of the enemy shots on course to it. This tool counts,
for every robot, how often its bullets meet another robot's bullet in flight, and how often the bullet it meets was
on course to it.

A bullet is followed from one turn to the next by its speed (20 - 3 * power) along its heading. A bullet that is gone
the next turn, with no wall within WALL_PX, and another owner's bullet that is gone on the same turn within MEET_PX
of it, is a meeting; the report also says how many of them were within HIT_PX of another robot (a hit and a
meeting can look alike there), and the ledger reads with and without them. Only turns with three or more robots alive
count (the crowd). A meeting is "on course" for robot X when the other bullet's line, run forward from where it met,
passes within COURSE_PX of X's position on the turn it is gone and X is not its owner.

Usage: python3 tools/melee_cover.py RUN [RUN...] [--ours hadur117.Hadur] --out report.md
"""
import argparse
import collections
import math
import os
import sys

import melee_states
from melee_states import base, records

HIT_PX = 40.0
WALL_PX = 20.0
MEET_PX = 30.0
COURSE_PX = 36.0
FIELD = 1000.0


def speed(power):
    return 20.0 - 3.0 * power


def step(b):
    owner, x, y, h, p = b
    s = speed(p)
    return owner, x + math.sin(h) * s, y + math.cos(h) * s, h, p


def near_wall(x, y):
    return x < WALL_PX or y < WALL_PX or x > FIELD - WALL_PX or y > FIELD - WALL_PX


def course(b, robots, victim):
    """True when bullet b, run forward, passes within COURSE_PX of the victim's position."""
    owner, x, y, h, p = b
    for name, rx, ry, _, _, _, alive in robots:
        if name != victim:
            continue
        dx, dy = rx - x, ry - y
        along = dx * math.sin(h) + dy * math.cos(h)
        if along < 0:
            return False
        across = abs(dx * math.cos(h) - dy * math.sin(h))
        return across <= COURSE_PX
    return False


def battle(path, stats):
    prev = None
    rnd_now = None
    for rnd, turn, robots, bullets in records(path):
        alive = [r for r in robots if r[6]]
        if rnd != rnd_now:
            rnd_now, prev = rnd, None
        if prev is not None and len(prev[0]) >= 3:
            p_alive, p_bullets, p_robots = prev
            for r in p_alive:
                stats[base(r[0])]["ticks"] += 1
            expected = [step(b) for b in p_bullets]
            have = list(bullets)
            gone = []
            for e in expected:
                match = None
                for i, c in enumerate(have):
                    if c[0] == e[0] and abs(c[1] - e[1]) < 3 and abs(c[2] - e[2]) < 3:
                        match = i
                        break
                if match is None:
                    gone.append(e)
                else:
                    have.pop(match)
            loose = [g for g in gone if not near_wall(g[1], g[2])]
            used = set()
            for i, a in enumerate(loose):
                for j in range(i + 1, len(loose)):
                    b = loose[j]
                    if i in used or j in used or a[0] == b[0]:
                        continue
                    if math.hypot(a[1] - b[1], a[2] - b[2]) <= MEET_PX:
                        used.add(i)
                        used.add(j)
                        near = any(math.hypot(r[1] - a[1], r[2] - a[2]) < HIT_PX or math.hypot(r[1] - b[1], r[2] - b[2]) < HIT_PX
                                   for r in robots if r[0] not in (a[0], b[0]))
                        for me, other in ((a, b), (b, a)):
                            s = stats[base(me[0])]
                            s["meet"] += 1
                            if near:
                                s["near_robot"] += 1
                            if course(other, robots, me[0]):
                                s["on_course"] += 1
                            else:
                                s["stray"] += 1
        prev = (alive, bullets, robots) if len(alive) >= 3 else None


def report(stats, ours, out):
    names = sorted(stats, key=lambda n: (n != ours, -stats[n]["ticks"]))
    lines = ["# Bullets that meet bullets in the melee crowd", "",
             "Per 100 crowd ticks of the robot: its bullets that met another robot's bullet, and of those the other "
             "bullet was on course to the robot or not.", "",
             "| Robot | Crowd ticks | Meetings | Per 100 ticks | On course to it | Not on course | Of the meetings, within 40 px of another robot |",
             "|---|---:|---:|---:|---:|---:|---:|"]
    for n in names:
        s = stats[n]
        if s["ticks"] < 2000:
            continue
        per = 100.0 * s["meet"] / s["ticks"]
        lines.append("| %s | %d | %d | %.2f | %.2f | %.2f | %d |" % (
            n, s["ticks"], s["meet"], per,
            100.0 * s["on_course"] / s["ticks"], 100.0 * s["stray"] / s["ticks"], s["near_robot"]))
    with open(out, "w", encoding="utf-8") as f:
        f.write("\n".join(lines) + "\n")
    print("\n".join(lines))


def main(argv=None):
    ap = argparse.ArgumentParser()
    ap.add_argument("runs", nargs="+")
    ap.add_argument("--ours", default="hadur117.Hadur")
    ap.add_argument("--out", required=True)
    a = ap.parse_args(argv)
    stats = collections.defaultdict(lambda: collections.Counter())
    for run in a.runs:
        for root, _, files in os.walk(run):
            for fn in files:
                if fn == "trace.log.gz":
                    battle(os.path.join(root, fn), stats)
    report(stats, a.ours, a.out)


if __name__ == "__main__":
    main()
