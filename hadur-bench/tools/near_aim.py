#!/usr/bin/env python3
"""How often each arm's pass lands near the enemy's aimed guess factor, and how often it is hit.

  python3 tools/near_aim.py WORK CONTROL OUT.md [--near 0.15] [--min-power 0.5] [--jobs 4]

WORK is a bench out dir (arms.tsv, battles/<opponent>-<seed>-<arm>/truth.log.gz). For every enemy bullet of at least
--min-power that hit us or missed (wall, or passed us) the distance |gfme - gf| between our guess factor at its pass and the
guess factor it was aimed at is read (gfme is the guess factor at the bullet's nearest approach, the same moment the other path reads use) (tools/bullet_rows.py). OUT.md has one row per opponent and arm: the share
passing within --near of the aim, the hit rate and the bullets. A surf that avoids where the gun aims has a lower near-aim
share, and the hit rate follows it. Battles the bench marked failed, or whose truth log cannot be read, are left out; the
tool stops with an error when the control or every other arm has no bullets.
"""
import argparse
import collections
import csv
import io
import multiprocessing
import os
import re
import sys

HERE = os.path.dirname(os.path.abspath(__file__))


def count(rows, near, min_power):
    """[bullets, near-aim bullets, hits] from bullet_rows records."""
    c = [0, 0, 0]
    for r in rows:
        if r["why"] not in ("hit", "wall") or float(r["pow"]) < min_power:
            continue
        g, a = float(r["gfme"]), float(r["gf"])
        if g != g or a != a:
            continue
        c[0] += 1
        c[1] += abs(g - a) < near
        c[2] += r["why"] == "hit"
    return c


def battle_counts(job):
    path, arm, opp, near, min_power = job
    import bullet_rows
    buf = io.StringIO()
    buf.write("\t".join(bullet_rows.HDR) + "\n")
    try:
        bullet_rows.run(path, arm, opp, "0", buf)
    except (OSError, EOFError, ValueError, IndexError, KeyError) as e:
        sys.stderr.write("%s: %r (left out)\n" % (path, e))
        return (opp, arm, [0, 0, 0])
    buf.seek(0)
    return (opp, arm, count(list(csv.DictReader(buf, delimiter="\t")), near, min_power))


def failed(work):
    bad = set()
    try:
        with open(os.path.join(work, "arms.tsv"), encoding="utf-8") as f:
            for r in csv.DictReader(f, delimiter="\t"):
                if r.get("ok") != "true":
                    bad.add((r["opponent"].replace(" ", "_"), r["seed"], r["arm"]))
    except OSError:
        pass
    return bad


def work_counts(work, near, min_power, jobs):
    bd = os.path.join(work, "battles")
    bad = failed(work)
    todo = []
    for name in sorted(os.listdir(bd)):
        m = re.match(r"(.*)-(\d+)-(\w+)$", name)
        path = os.path.join(bd, name, "truth.log.gz")
        if not m or (m.group(1), m.group(2), m.group(3)) in bad:
            continue
        if not os.path.exists(os.path.join(bd, name, "result.csv")) or not os.path.exists(path):
            continue
        todo.append((path, m.group(3), m.group(1), near, min_power))
    total = collections.defaultdict(lambda: [0, 0, 0])
    sys.path.insert(0, HERE)
    with multiprocessing.Pool(jobs) as pool:
        for opp, arm, c in pool.imap_unordered(battle_counts, todo, chunksize=2):
            t = total[(opp, arm)]
            for i in range(3):
                t[i] += c[i]
    return total


def write_md(path, total, ctrl, near):
    arms = sorted({k[1] for k in total})
    opps = sorted({k[0] for k in total})
    lines = ["# Near-aim share (pass within %g of the aimed guess factor) and hit rate" % near, "",
             "Control %s. Each cell: near-aim share %% / hit rate %% / bullets." % ctrl, "",
             "| opponent | " + " | ".join(arms) + " |", "|---|" + "---:|" * len(arms)]
    pooled = {a: [0.0, 0.0, 0] for a in arms}
    common = {o for o in opps if all(total.get((o, a), [0])[0] for a in arms)}
    for o in opps:
        cells = []
        for a in arms:
            n, nr, h = total.get((o, a), [0, 0, 0])
            if n == 0:
                cells.append("-")
                continue
            cells.append("%.1f / %.2f / %d" % (100 * nr / n, 100 * h / n, n))
            if o not in common:
                continue
            p = pooled[a]
            p[0] += nr / n
            p[1] += h / n
            p[2] += 1
        lines.append("| %s | %s |" % (o, " | ".join(cells)))
    lines.append("| mean over the %d robots every arm has | " % len(common) + "" + " | ".join(
        "-" if not pooled[a][2] else "%.1f / %.2f" % (100 * pooled[a][0] / pooled[a][2], 100 * pooled[a][1] / pooled[a][2])
        for a in arms) + " |")
    with open(path, "w", encoding="utf-8") as f:
        f.write("\n".join(lines) + "\n")


def main():
    ap = argparse.ArgumentParser()
    ap.add_argument("work")
    ap.add_argument("control")
    ap.add_argument("out")
    ap.add_argument("--near", type=float, default=0.15)
    ap.add_argument("--min-power", type=float, default=0.5)
    ap.add_argument("--jobs", type=int, default=4)
    a = ap.parse_args()
    total = work_counts(a.work, a.near, a.min_power, a.jobs)
    have = {k[1] for k, v in total.items() if v[0]}
    if a.control not in have or len(have) < 2:
        sys.exit("no bullets for control %s or for any other arm in %s (arms seen: %s)" % (
            a.control, a.work, ", ".join(sorted(have)) or "none"))
    write_md(a.out, total, a.control, a.near)


if __name__ == "__main__":
    main()
