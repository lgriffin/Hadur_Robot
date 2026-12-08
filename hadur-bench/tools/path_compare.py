#!/usr/bin/env python3
"""MOVE-93 plan choice: where each arm's path puts us when the enemy fires, and what that costs.

  python3 tools/path_compare.py WORK CONTROL OUT.tsv [--arms A B ...] [--min-power 0.5] [--jobs 4]

WORK is a bench out dir (arms.tsv, battles/<opponent>-<seed>-<arm>/truth.log.gz). Every enemy bullet of at least
--min-power is read from the truth logs (tools/bullet_rows.py) and put in a bin on five features of our path:
  wall      our distance to the nearest wall when the enemy fired, px
  dist      our distance to the enemy when it fired, px
  absgf     how far from the fire-time line we stood when the bullet passed, in units of the maximum escape angle
  revs      our reversals while the bullet was in the air
  sincerev  ticks since our last reversal when the enemy fired
  habit     the share of our last 150 passes in this battle that were within a bot half-width of where we stood
  aimden    the share of the enemy's last 150 aimed shots in this battle within a bot half-width of where we stood
A bullet that hit us counts as a hit; one that missed (wall, or passed us) as a miss.

OUT.tsv has one row per opponent, arm, feature and bin: bullets, hits. OUT.per-robot.tsv has one row per opponent and
arm other than CONTROL with the hit rates, the gap and each feature's two parts (below), and the feature with the
largest position part. OUT.md (beside it) holds
  1. the pooled table: for each feature and arm, the share of bullets in each bin and the hit rate in it
     (every opponent weighs the same);
  2. for each opponent and each arm other than CONTROL, the hit rate of the arm minus the control's and how much of
     it each feature explains: the position effect sum_b (share_arm - share_ctrl) * hit_ctrl, the arm standing in
     different places, and the within-bin effect sum_b share_arm * (hit_arm - hit_ctrl), the same places hit more
     or less often. Both are in hit-rate points.
Leaders are read the same way: pass them in --arms and read them as the control in a second run, or read the pooled
table. Battles the bench marked failed are left out. --jobs reads that many battles at once.
"""
import argparse
import collections
import csv
import io
import math
import multiprocessing
import os
import re
import sys

HERE = os.path.dirname(os.path.abspath(__file__))

FEATURES = collections.OrderedDict([
    ("wall", ("wall", [30, 60, 90, 130, 200])),
    ("dist", ("dist", [250, 350, 450, 550])),
    ("absgf", ("gfme", [0.1, 0.3, 0.5, 0.8])),
    ("revs", ("revs", [1, 2, 3])),
    ("sincerev", ("sincerev", [5, 10, 20, 40])),
    ("habit", ("habit", [0.03, 0.06, 0.10, 0.15])),
    ("aimden", ("aimden", [0.03, 0.06, 0.10, 0.15])),
])

HISTORY = 150
MIN_HISTORY = 20
HALF_WIDTH = 18.0


def add_densities(rows):
    """Add 'habit' and 'aimden' to the bullet rows of one battle (in place; '' where the history is too short).

    Both are a share of the last HISTORY waves of this battle (all rounds), counted within a bot half-width of where we
    stood at this wave's pass (gfme, in units of the maximum escape angle):
      habit   the share of our own earlier passes that were that close: how often we stand there
      aimden  the share of the enemy's earlier aimed shots (gf) that close: how often its gun has aimed there
    A path that keeps to places it has been, or where the gun has aimed, is one a learning gun can hit."""
    rows.sort(key=lambda r: (int(r["round"]), int(r["t0"])))
    ours, aimed = [], []
    for r in rows:
        g = float(r["gfme"])
        mea = math.asin(8.0 / (20 - 3 * float(r["pow"])))
        w = HALF_WIDTH / (mea * max(1.0, float(r["dist"])))
        if len(ours) >= MIN_HISTORY and g == g:
            r["habit"] = "%.4f" % (sum(1 for x in ours if abs(x - g) < w) / len(ours))
            r["aimden"] = "%.4f" % (sum(1 for x in aimed if abs(x - g) < w) / len(aimed))
        else:
            r["habit"] = r["aimden"] = ""
        if g == g:
            ours.append(g)
            aimed.append(float(r["gf"]))
            del ours[:-HISTORY], aimed[:-HISTORY]


def bin_of(x, edges):
    for i, e in enumerate(edges):
        if x < e:
            return i
    return len(edges)


def label(edges, b):
    if b == 0:
        return "<%g" % edges[0]
    if b == len(edges):
        return ">=%g" % edges[-1]
    return "%g-%g" % (edges[b - 1], edges[b])


def count(rows, min_power):
    """{(opp, arm, feature, bin): [bullets, hits]} from bullet_rows records."""
    out = collections.defaultdict(lambda: [0, 0])
    for r in rows:
        if r["why"] not in ("hit", "wall", "bhb") or float(r["pow"]) < min_power:
            continue
        hit = r["why"] == "hit"
        for name, (col, edges) in FEATURES.items():
            if r[col] == "":
                continue
            x = float(r[col])
            if name == "absgf":
                x = abs(x)
            c = out[(r["opp"], r["arm"], name, bin_of(x, edges))]
            c[0] += 1
            c[1] += hit
    return out


def battle_counts(job):
    """Counts of one battle directory, read from its truth log (bullet_rows run in this process)."""
    path, arm, opp, seed, min_power = job
    import bullet_rows
    buf = io.StringIO()
    buf.write("\t".join(bullet_rows.HDR) + "\n")
    try:
        bullet_rows.run(path, arm, opp, seed, buf)
    except (OSError, EOFError, ValueError, IndexError, KeyError) as e:
        sys.stderr.write("%s: %r (left out)\n" % (path, e))
        return {}
    buf.seek(0)
    rows = list(csv.DictReader(buf, delimiter="\t"))
    add_densities(rows)
    return dict(count(rows, min_power))


def work_counts(work, arms, min_power, jobs):
    """Counts over every finished battle of a bench out dir, restricted to arms (all when None)."""
    bd = os.path.join(work, "battles")
    todo = []
    for name in sorted(os.listdir(bd)):
        m = re.match(r"(.*)-(\d+)-(\w+)$", name)
        path = os.path.join(bd, name, "truth.log.gz")
        if not m or (arms and m.group(3) not in arms):
            continue
        if not os.path.exists(os.path.join(bd, name, "result.csv")) or not os.path.exists(path):
            continue
        todo.append((path, m.group(3), m.group(1), m.group(2), min_power))
    total = collections.defaultdict(lambda: [0, 0])
    sys.path.insert(0, HERE)
    with multiprocessing.Pool(jobs) as pool:
        for part in pool.imap_unordered(battle_counts, todo, chunksize=4):
            for k, (n, h) in part.items():
                total[k][0] += n
                total[k][1] += h
    return total


def rates(counts, opp, arm, feature):
    """([share per bin], [hit rate per bin or None]) for one opponent, arm and feature."""
    edges = FEATURES[feature][1]
    n = [counts.get((opp, arm, feature, b), [0, 0])[0] for b in range(len(edges) + 1)]
    h = [counts.get((opp, arm, feature, b), [0, 0])[1] for b in range(len(edges) + 1)]
    tot = sum(n)
    if not tot:
        return None
    return [x / tot for x in n], [(h[i] / n[i] if n[i] else None) for i in range(len(n))], sum(h) / tot


def split(counts, opp, arm, ctrl, feature):
    """(position effect, within-bin effect) of arm against ctrl on one feature, in hit-rate points."""
    a = rates(counts, opp, arm, feature)
    c = rates(counts, opp, ctrl, feature)
    if a is None or c is None:
        return None
    pos = within = 0.0
    for i in range(len(a[0])):
        ha, hc = a[1][i], c[1][i]
        if ha is None and hc is None:
            continue
        if hc is None:
            hc = ha
        if ha is None:
            ha = hc
        pos += (a[0][i] - c[0][i]) * hc
        within += a[0][i] * (ha - hc)
    return 100 * pos, 100 * within


def pooled(counts, arms, feature):
    """{arm: ([mean share per bin], [mean hit rate per bin], overall hit rate)}, each opponent weighing the same."""
    edges = FEATURES[feature][1]
    out = {}
    opps = sorted({k[0] for k in counts})
    for arm in arms:
        sh = [0.0] * (len(edges) + 1)
        hr = [[] for _ in sh]
        allh = []
        k = 0
        for o in opps:
            r = rates(counts, o, arm, feature)
            if r is None:
                continue
            k += 1
            allh.append(r[2])
            for i in range(len(sh)):
                sh[i] += r[0][i]
                if r[1][i] is not None:
                    hr[i].append(r[1][i])
        if k:
            out[arm] = ([x / k for x in sh], [sum(x) / len(x) if x else None for x in hr], sum(allh) / k)
    return out


def write_md(path, counts, arms, ctrl):
    opps = sorted({k[0] for k in counts})
    lines = ["# Path comparison", "",
             "Arms: %s; control %s. Opponents: %d." % (", ".join(arms), ctrl, len(opps)), ""]
    for feature, (col, edges) in FEATURES.items():
        p = pooled(counts, arms, feature)
        lines += ["## %s (share of bullets %% / hit rate %%, every opponent weighs the same)" % feature, "",
                  "| bin | " + " | ".join(arms) + " |", "|---|" + "---:|" * len(arms)]
        for b in range(len(edges) + 1):
            cells = []
            for a in arms:
                if a not in p:
                    cells.append("-")
                    continue
                s, h = p[a][0][b], p[a][1][b]
                cells.append("%.1f / %s" % (100 * s, "-" if h is None else "%.2f" % (100 * h)))
            lines.append("| %s | %s |" % (label(edges, b), " | ".join(cells)))
        lines.append("| all | " + " | ".join("-" if a not in p else "%.2f" % (100 * p[a][2]) for a in arms) + " |")
        lines.append("")
    lines += ["## Per opponent: hit-rate points of each arm over %s, and what each feature explains" % ctrl, "",
              "| opponent | arm | hit % | arm - ctrl | " + " | ".join(
                  "%s pos / in-bin" % f for f in FEATURES) + " |",
              "|---|---|---:|---:|" + "---:|" * len(FEATURES)]
    for o in opps:
        c = rates(counts, o, ctrl, "wall")
        for a in arms:
            if a == ctrl:
                continue
            r = rates(counts, o, a, "wall")
            if r is None or c is None:
                continue
            cells = []
            for f in FEATURES:
                s = split(counts, o, a, ctrl, f)
                cells.append("-" if s is None else "%+.2f / %+.2f" % s)
            lines.append("| %s | %s | %.2f | %+.2f | %s |" % (o, a, 100 * r[2], 100 * (r[2] - c[2]), " | ".join(cells)))
    with open(path, "w", encoding="utf-8") as f:
        f.write("\n".join(lines) + "\n")


def write_per_robot(path, counts, arms, ctrl):
    """One row per opponent and arm other than ctrl: hit rates, the gap, and each feature's position and in-bin parts."""
    opps = sorted({k[0] for k in counts})
    with open(path, "w", encoding="utf-8") as f:
        w = csv.writer(f, delimiter="\t", lineterminator="\n")
        head = ["opp", "arm", "hit_ctrl", "hit_arm", "gap"]
        for feat in FEATURES:
            head += [feat + "_pos", feat + "_within"]
        head.append("largest_pos")
        w.writerow(head)
        for o in opps:
            c = rates(counts, o, ctrl, "wall")
            for a in arms:
                r = rates(counts, o, a, "wall")
                if a == ctrl or r is None or c is None:
                    continue
                row = [o, a, "%.3f" % (100 * c[2]), "%.3f" % (100 * r[2]), "%.3f" % (100 * (r[2] - c[2]))]
                best = ("", 0.0)
                for feat in FEATURES:
                    sp = split(counts, o, a, ctrl, feat)
                    row += ["", ""] if sp is None else ["%.3f" % sp[0], "%.3f" % sp[1]]
                    if sp is not None and abs(sp[0]) > abs(best[1]):
                        best = (feat, sp[0])
                row.append(best[0])
                w.writerow(row)


def main():
    ap = argparse.ArgumentParser()
    ap.add_argument("work")
    ap.add_argument("control")
    ap.add_argument("out")
    ap.add_argument("--arms", nargs="*")
    ap.add_argument("--min-power", type=float, default=0.5)
    ap.add_argument("--jobs", type=int, default=4)
    a = ap.parse_args()
    arms = list(a.arms) if a.arms else None
    if arms is not None and a.control not in arms:
        arms = [a.control] + arms
    counts = work_counts(a.work, arms, a.min_power, a.jobs)
    arms = arms or sorted({k[1] for k in counts})
    with open(a.out, "w", encoding="utf-8") as f:
        w = csv.writer(f, delimiter="\t", lineterminator="\n")
        w.writerow(["opp", "arm", "feature", "bin", "bullets", "hits"])
        for (o, arm, feat, b), (n, h) in sorted(counts.items()):
            w.writerow([o, arm, feat, label(FEATURES[feat][1], b), n, h])
    write_md(os.path.splitext(a.out)[0] + ".md", counts, arms, a.control)
    write_per_robot(os.path.splitext(a.out)[0] + ".per-robot.tsv", counts, arms, a.control)


if __name__ == "__main__":
    main()
