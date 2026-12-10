#!/usr/bin/env python3
"""Shield hold read (pc-shield-hold): how often the shield holds a battle, by CPU constant, robot by robot.

    python3 tools/shield_hold.py OUT.tsv LABEL=WORK/arms.tsv [LABEL=WORK/arms.tsv ...] [--arm c] [--held 85] [--broke 75]

Each LABEL is one CPU constant (the same arm, robots and seeds fought at each constant). A battle is held when its score
share is at least --held points and broke when it is under --broke; the points between are neither. The first label is the
reference. Per robot and label the TSV gives battles, mean score, held and broke shares, mean skipped turns a battle; then
for each later label the change in held share and in mean score against the reference. The summary printed (and written
to OUT's .md) gives the means over robots and counts the robots whose held share drops by 25 points or more.
A robot with fewer than --min-battles finished at any label is left out. Only battles arms.tsv lists as ok are read.
"""
import argparse
import collections
import csv
import sys


def load(path, arm):
    out = collections.defaultdict(list)
    for r in csv.DictReader(open(path, newline=""), delimiter="\t"):
        if r.get("ok") != "true" or r.get("arm") != arm:
            continue
        out[r["opponent"]].append((float(r["score_share"]) * 100.0, float(r.get("skippedTurns") or 0)))
    return out


def stats(rows, held, broke):
    n = len(rows)
    return {"n": n, "mean": sum(s for s, _ in rows) / n,
            "held": 100.0 * sum(1 for s, _ in rows if s >= held) / n,
            "broke": 100.0 * sum(1 for s, _ in rows if s < broke) / n,
            "skips": sum(k for _, k in rows) / n}


def main(argv=None):
    ap = argparse.ArgumentParser(description=__doc__, formatter_class=argparse.RawDescriptionHelpFormatter)
    ap.add_argument("out")
    ap.add_argument("runs", nargs="+")
    ap.add_argument("--arm", default="c")
    ap.add_argument("--held", type=float, default=85.0)
    ap.add_argument("--broke", type=float, default=75.0)
    ap.add_argument("--min-battles", type=int, default=3)
    a = ap.parse_args(argv)
    labels, data = [], []
    for spec in a.runs:
        label, path = spec.split("=", 1)
        labels.append(label)
        data.append(load(path, a.arm))
    robots = sorted(set.intersection(*[{o for o, v in d.items() if len(v) >= a.min_battles} for d in data]))
    cols = ["opp"]
    for l in labels:
        cols += [l + "_n", l + "_mean", l + "_held", l + "_broke", l + "_skips"]
    for l in labels[1:]:
        cols += [l + "_d_held", l + "_d_mean"]
    table = []
    for o in robots:
        st = [stats(d[o], a.held, a.broke) for d in data]
        row = [o]
        for s in st:
            row += ["%d" % s["n"], "%.1f" % s["mean"], "%.0f" % s["held"], "%.0f" % s["broke"], "%.1f" % s["skips"]]
        for s in st[1:]:
            row += ["%.0f" % (s["held"] - st[0]["held"]), "%.1f" % (s["mean"] - st[0]["mean"])]
        table.append((o, st, row))
    with open(a.out, "w", newline="") as f:
        w = csv.writer(f, delimiter="\t", lineterminator="\n")
        w.writerow(cols)
        for _, _, row in sorted(table, key=lambda t: t[1][-1]["held"] - t[1][0]["held"]):
            w.writerow(row)
    lines = ["Shield hold by CPU constant: %d robots, held = score share of %g or more, broke = under %g." % (len(robots), a.held, a.broke), ""]
    lines.append("| constant | mean score | held % | broke % | skipped turns a battle |")
    lines.append("|---|---:|---:|---:|---:|")
    for i, l in enumerate(labels):
        m = lambda k: sum(t[1][i][k] for t in table) / max(1, len(table))
        lines.append("| %s | %.2f | %.1f | %.1f | %.1f |" % (l, m("mean"), m("held"), m("broke"), m("skips")))
    for i, l in enumerate(labels[1:], 1):
        drop = [t for t in table if t[1][i]["held"] - t[1][0]["held"] <= -25]
        lines.append("")
        lines.append("%s against %s: %d robots lose 25 or more points of held share (%s)." % (
            l, labels[0], len(drop), ", ".join(t[0] for t in drop[:12]) + (" ..." if len(drop) > 12 else "")))
    text = "\n".join(lines) + "\n"
    open(a.out.rsplit(".", 1)[0] + ".md", "w").write(text)
    print(text)
    return 0


if __name__ == "__main__":
    sys.exit(main())
