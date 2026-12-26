"""Hit rate of a melee robot's own shots by fire distance, from a melee run fought with --melee-trace true.

melee_states.py keys its tables by the robot aimed at (how often a robot is hit); this tool keys by the shooter: for
the shots a robot fired in the crowd (three or more alive), the distance to the robot it aimed at on the firing turn,
whether the bullet hit that robot (or any robot), and the damage dealt, in distance bands.

Limits: a crowd here is three or more robots alive (the per-round bullet log counts five or more, so the two are not
the same shots); the bands hold only shots aimed within 25 degrees of a robot, and the shots outside that cutoff are
counted in the "unaimed" columns; a hit is inferred from the victim's energy falling by the bullet's full damage, so a
lethal hit on a robot with less energy than that, or a hit on a turn the victim also gains energy back, is missed, and a
bullet that meets another bullet beside a robot that was hit by a third shot can be credited with that hit.

Usage: python3 tools/melee_shooter.py RUN [RUN...] [--ours hadur117.Hadur] --out report.md
"""
import argparse
import collections
import math
import os

import melee_states
from melee_states import HIT_PX, aim, base, damage, records

BANDS = (0, 50, 80, 110, 150, 250, 350, 500, 1e9)
LABELS = ("under 50", "50-80", "80-110", "110-150", "150-250", "250-350", "350-500", "over 500")


def band(d):
    for i in range(len(LABELS)):
        if BANDS[i] <= d < BANDS[i + 1]:
            return i
    return len(LABELS) - 1


def battle(path, stats):
    """Adds one trace's crowd shots to stats: {shooter: Counter} (shots, aimed hits, hit damage, by band)."""
    live, rnd_now, prev = {}, None, None
    for rnd, _turn, robots, bullets in records(path):
        if rnd != rnd_now:
            live, rnd_now, prev = {}, rnd, None
        then = prev if prev is not None else robots
        energy_then = {r[0]: r[5] for r in then}
        alive = [r for r in then if r[6]]
        seen = collections.defaultdict(list)
        for b in bullets:
            key = (b[0], round(b[3], 3), b[4])
            speed = 20.0 - 3.0 * b[4]
            match = None
            for shot in live.get(key, []):
                if any(shot is s for s in seen[key]):
                    continue
                ex, ey = shot["at"][0] + speed * math.sin(b[3]), shot["at"][1] + speed * math.cos(b[3])
                d = math.hypot(b[1] - ex, b[2] - ey)
                if d <= speed and (match is None or d < match[0]):
                    match = (d, shot)
            if match:
                match[1]["at"] = (b[1], b[2])
                seen[key].append(match[1])
                continue
            step = speed if prev is not None else 0.0
            fired = (b[0], b[1] - step * math.sin(b[3]), b[2] - step * math.cos(b[3]), b[3], b[4])
            crowd = len(alive) >= 3
            shot = {"at": (b[1], b[2]), "aim": aim(fired, then) if crowd else None, "crowd": crowd}
            live.setdefault(key, []).append(shot)
            seen[key].append(shot)
            if shot["aim"]:
                s = stats[base(b[0])]
                s["shots"] += 1
                s["shots b%d" % band(shot["aim"][1])] += 1
            elif crowd:
                stats[base(b[0])]["unaimed shots"] += 1
        alive_then = {r[0] for r in alive}
        for key in list(live):
            gone = [shot for shot in live[key] if not any(shot is s for s in seen[key])]
            live[key] = [shot for shot in live[key] if any(shot is s for s in seen[key])]
            if not live[key]:
                del live[key]
            for shot in gone:
                if not shot["crowd"]:
                    continue
                owner, heading, power = key
                speed = 20.0 - 3.0 * power
                nx, ny = shot["at"][0] + speed * math.sin(heading), shot["at"][1] + speed * math.cos(heading)
                victim = None
                for name, rx, ry, _, _, e, _alive in robots:
                    if name == owner or name not in alive_then:
                        continue
                    d = math.hypot(rx - nx, ry - ny)
                    fell = energy_then.get(name, e) - e
                    if d <= HIT_PX and fell >= damage(power) - 0.05 and (victim is None or d < victim[0]):
                        victim = (d, name)
                if victim is None:
                    continue
                s = stats[base(owner)]
                if not shot["aim"]:
                    s["unaimed hits"] += 1
                    continue
                b = band(shot["aim"][1])
                s["damage b%d" % b] += damage(power)
                s["hits b%d" % b] += 1
                if shot["aim"][0] == victim[1]:
                    s["aimed hits b%d" % b] += 1
        prev = robots


def report(stats, ours, out, min_shots):
    lines = ["# Hit rate of a robot's own crowd shots by the distance to the robot aimed at", "",
             "Share of shots that hit any robot, shots counted in (), and damage a shot.", "",
             "| Shooter | " + " | ".join(LABELS) + " | Unaimed (hit rate) |", "|---|" + "---:|" * (len(LABELS) + 1)]
    for n in sorted(stats, key=lambda n: (n != ours, -stats[n]["shots"])):
        s = stats[n]
        if s["shots"] < min_shots:
            continue
        cells = []
        for i in range(len(LABELS)):
            k = s["shots b%d" % i]
            cells.append("%.1f%% (%d), %.2f" % (100.0 * s["hits b%d" % i] / k, k, s["damage b%d" % i] / k) if k >= 100 else "- (%d)" % k)
        u = s["unaimed shots"]
        cells.append("%d (%.1f%%)" % (u, 100.0 * s["unaimed hits"] / u) if u else "0")
        lines.append("| %s | %s |" % (n, " | ".join(cells)))
    with open(out, "w", encoding="utf-8") as f:
        f.write("\n".join(lines) + "\n")
    print("\n".join(lines))


def main(argv=None):
    ap = argparse.ArgumentParser()
    ap.add_argument("runs", nargs="+")
    ap.add_argument("--ours", default="hadur117.Hadur")
    ap.add_argument("--min-shots", type=int, default=2000)
    ap.add_argument("--out", required=True)
    a = ap.parse_args(argv)
    stats = collections.defaultdict(collections.Counter)
    for run in a.runs:
        for root, _, files in os.walk(run):
            for fn in files:
                if fn == "trace.log.gz":
                    battle(os.path.join(root, fn), stats)
    report(stats, a.ours, a.out, a.min_shots)


if __name__ == "__main__":
    main()
