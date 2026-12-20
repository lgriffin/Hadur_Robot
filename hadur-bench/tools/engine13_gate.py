#!/usr/bin/env python3
"""pc-engine13 (BENCH-490): gate and short read of master on Robocode 1.12.0 v 1.13.0.

  python3 tools/engine13_gate.py RUN112/arms.tsv RUN113/arms.tsv --panel panel-engine13.txt [--min 10] [--out FILE.md]

Each run holds two arms of the same two jars (an A/A pair): c12/aa12 on 1.12.0, c13/aa13 on 1.13.0. Exits 1 when a
robot has fewer than --min finished battles on an arm. Prints, per class (the panel's role column) and per robot,
the mean score share per engine over both arms and the engine difference, with a 95% interval over the robot's seeds
(per class: over robots), and the A/A gap inside each engine for scale. The full read is data/tools/multiarm.py.
"""
import argparse, csv, math, sys, collections


def load(path):
    rows = []
    with open(path) as f:
        for r in csv.DictReader(f, delimiter="\t"):
            if r.get("ok") == "true":
                rows.append(r)
    return rows


def ci(xs):
    n = len(xs)
    if n < 2:
        return float("nan")
    m = sum(xs) / n
    sd = math.sqrt(sum((x - m) ** 2 for x in xs) / (n - 1))
    return 1.96 * sd / math.sqrt(n)


def main():
    ap = argparse.ArgumentParser()
    ap.add_argument("run112")
    ap.add_argument("run113")
    ap.add_argument("--panel", required=True)
    ap.add_argument("--min", type=int, default=10)
    ap.add_argument("--out")
    a = ap.parse_args()
    panel = {}
    for line in open(a.panel):
        if line.strip() and not line.startswith("#"):
            p = [x.strip() for x in line.split("|")]
            panel[p[0]] = p[1]
    runs = {"112": load(a.run112), "113": load(a.run113)}
    arms = {"112": ("c12", "aa12"), "113": ("c13", "aa13")}
    share = collections.defaultdict(list)  # (engine, arm, opponent) -> shares
    for e, rows in runs.items():
        for r in rows:
            share[(e, r["arm"], r["opponent"])].append(100.0 * float(r["score_share"]))
    bad = [(e, arm, n, len(share[(e, arm, n)])) for e in arms for arm in arms[e] for n in panel
           if len(share[(e, arm, n)]) < a.min]
    if bad:
        sys.exit("a robot has under %d finished battles on an arm: %s" % (a.min, bad))
    out = ["# pc-engine13: master on Robocode 1.12.0 v 1.13.0", "",
           "Score share in points, both arms of an engine pooled. Diff = 1.13.0 minus 1.12.0. Interval is 95% over the robot's seeds (per class: over robots).", "",
           "| Robot | Class | 1.12.0 | 1.13.0 | Diff | +- | A/A gap 1.12.0 | A/A gap 1.13.0 |", "|---|---|---|---|---|---|---|---|"]
    byclass = collections.defaultdict(list)
    for n, cls in panel.items():
        v = {e: [x for arm in arms[e] for x in share[(e, arm, n)]] for e in arms}
        m = {e: sum(v[e]) / len(v[e]) for e in v}
        d = m["113"] - m["112"]
        h = math.sqrt(ci(v["112"]) ** 2 + ci(v["113"]) ** 2)
        g = {e: sum(share[(e, arms[e][0], n)]) / len(share[(e, arms[e][0], n)])
                - sum(share[(e, arms[e][1], n)]) / len(share[(e, arms[e][1], n)]) for e in arms}
        byclass[cls].append((d, g["112"], g["113"]))
        out.append("| %s | %s | %.2f | %.2f | %+.2f | %.2f | %+.2f | %+.2f |" % (n, cls, m["112"], m["113"], d, h, g["112"], g["113"]))
    out += ["", "| Class | Robots | Engine diff (mean) | +- | Mean abs A/A gap 1.12.0 | Mean abs A/A gap 1.13.0 |", "|---|---|---|---|---|---|"]
    for cls, xs in byclass.items():
        ds = [x[0] for x in xs]
        out.append("| %s | %d | %+.2f | %.2f | %.2f | %.2f |" % (cls, len(xs), sum(ds) / len(ds), ci(ds),
                   sum(abs(x[1]) for x in xs) / len(xs), sum(abs(x[2]) for x in xs) / len(xs)))
    text = "\n".join(out) + "\n"
    print(text)
    if a.out:
        open(a.out, "w").write(text)


if __name__ == "__main__":
    main()
