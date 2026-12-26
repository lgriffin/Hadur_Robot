"""Does a melee robot's own firing draw enemy fire onto it? Read from a melee run fought with --melee-trace true.

For every enemy bullet first seen with three or more robots alive, the robot it was aimed at is read as in
melee_states.py (the living robot, not the owner, nearest its heading within 25 degrees). For each other robot X in
that crowd, the shooter's choice of X is counted against two things known on the firing turn: whether X itself fired
within the last WINDOW turns, and how near X stood to the shooter (rank among the shooter's other targets: nearest,
second, third or farther). Within a rank, the aimed share when X fired recently against when it did not is the pull
of X's own fire on the shooter's aim; ranks keep the closeness of X, which also draws fire, out of that comparison.

Usage: python3 tools/melee_draw.py RUN [RUN...] [--ours hadur117.Hadur] --out report.md
"""
import argparse
import collections
import math
import os
import sys

import melee_states
from melee_states import base, records

RANKS = ("nearest", "second", "third or farther")
BINS = ((0, 4, "fired within 4 turns"), (5, 12, "5 to 12 turns ago"), (13, 10 ** 9, "over 12 turns ago"))


def bin_of(since):
    for i, (lo, hi, _) in enumerate(BINS):
        if lo <= since <= hi:
            return i
    return len(BINS) - 1


def speed(power):
    return 20.0 - 3.0 * power


def step(b):
    owner, x, y, h, p = b
    s = speed(p)
    return owner, x + math.sin(h) * s, y + math.cos(h) * s, h, p


def fires(prev_bullets, bullets):
    """Bullets of this turn that are not last turn's bullets stepped on: the shots fired the turn before.

    A current bullet continues an old one only when owner, heading and power agree and the position is within 3 px;
    of several candidates the nearest takes it, so crossing bullets of one owner are not mistaken for new shots."""
    expected = [step(b) for b in prev_bullets]
    out = []
    for c in bullets:
        hit, best = None, None
        for i, e in enumerate(expected):
            if c[0] != e[0] or abs(c[3] - e[3]) > 1e-3 or abs(c[4] - e[4]) > 1e-3:
                continue
            d = math.hypot(c[1] - e[1], c[2] - e[2])
            if d < 3 and (best is None or d < best):
                hit, best = i, d
        if hit is None:
            out.append(c)
        else:
            expected.pop(hit)
    return out


def back(b):
    """The bullet one turn earlier, where it left the gun."""
    owner, x, y, h, p = b
    s = speed(p)
    return owner, x - math.sin(h) * s, y - math.cos(h) * s, h, p


def battle(path, stats):
    last_fire = {}
    prev_bullets = []
    prev_robots = None
    rnd_now = None
    for rnd, turn, robots, bullets in records(path):
        if rnd != rnd_now:
            rnd_now, last_fire, prev_bullets, prev_robots = rnd, {}, [], None
        new = fires(prev_bullets, bullets)
        prev_bullets = bullets
        # A shot is first seen one turn after it was fired: read it against the robots and bullet as of the firing turn.
        fired_at = [r for r in (prev_robots if prev_robots is not None else robots) if r[6]]
        before = dict(last_fire)
        for b in new:
            owner = b[0]
            if len(fired_at) >= 3:
                shot = back(b)
                aimed = melee_states.aim(shot, fired_at)
                shooter = next((r for r in fired_at if r[0] == owner), None)
                if shooter is not None:
                    ranked = sorted((r for r in fired_at if r[0] != owner),
                                    key=lambda r: math.hypot(r[1] - shooter[1], r[2] - shooter[2]))
                    for k, r in enumerate(ranked):
                        s = stats[base(r[0])][(min(k, 2), bin_of(turn - before.get(r[0], -10 ** 9)))]
                        s["n"] += 1
                        if aimed is not None and aimed[0] == r[0]:
                            s["aimed"] += 1
        for b in new:
            last_fire[b[0]] = turn
        prev_robots = robots


def report(stats, ours, out):
    lines = ["# Does a melee robot's own firing draw fire onto it?", "",
             "Share of the other robots' shots (three or more alive) aimed at the robot, by how near it stood to the "
             "shooter and how long ago it last fired.", "",
             "| Robot | Nearness to the shooter | " + " | ".join(b[2] for b in BINS) + " | Difference, first against last |",
             "|---|---|" + "---:|" * (len(BINS) + 1)]
    names = sorted(stats, key=lambda n: (n != ours, -sum(c["n"] for c in stats[n].values())))
    for n in names:
        if sum(c["n"] for c in stats[n].values()) < 4000:
            continue
        for rank in range(3):
            cells, share = [], []
            for i in range(len(BINS)):
                c = stats[n][(rank, i)]
                share.append(c["aimed"] / c["n"] if c["n"] >= 100 else None)
                cells.append("%.3f (%d)" % (c["aimed"] / c["n"], c["n"]) if c["n"] >= 100 else "- (%d)" % c["n"])
            diff = "%+.3f" % (share[0] - share[-1]) if share[0] is not None and share[-1] is not None else "-"
            lines.append("| %s | %s | %s | %s |" % (n, RANKS[rank], " | ".join(cells), diff))
    with open(out, "w", encoding="utf-8") as f:
        f.write("\n".join(lines) + "\n")
    print("\n".join(lines))


def main(argv=None):
    ap = argparse.ArgumentParser()
    ap.add_argument("runs", nargs="+")
    ap.add_argument("--ours", default="hadur117.Hadur")
    ap.add_argument("--out", required=True)
    a = ap.parse_args(argv)
    stats = collections.defaultdict(lambda: collections.defaultdict(lambda: collections.Counter()))
    for run in a.runs:
        for root, _, files in os.walk(run):
            for fn in files:
                if fn == "trace.log.gz":
                    battle(os.path.join(root, fn), stats)
    report(stats, a.ours, a.out)


if __name__ == "__main__":
    main()
