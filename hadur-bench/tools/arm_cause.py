#!/usr/bin/env python3
"""BENCH-357: pair a multi-arm run's battles by (opponent, seed), then report per opponent and arm what changed:
score share, rounds won, damage dealt, damage taken and skipped turns, each beside the control's.

    arm_cause.py ARMS.tsv OUT.md [--control c] [--paired-out PAIRED.tsv]

A (opponent, seed) counts only if every arm has an ok battle for it, so a failed battle never unpairs a comparison.
"""
import argparse
import collections
import csv

FIELDS = ["score_share", "firsts", "rounds", "bulletDamage", "theirBulletDamage", "skippedTurns"]


def paired(rows):
    arms = {r["arm"] for r in rows}
    seen = collections.defaultdict(set)
    for r in rows:
        if r.get("ok") == "true":
            seen[(r["opponent"], r["seed"])].add(r["arm"])
    keep = {k for k, a in seen.items() if a == arms}
    return [r for r in rows if r.get("ok") == "true" and (r["opponent"], r["seed"]) in keep], len(keep)


def report(rows, control):
    acc = collections.defaultdict(lambda: collections.defaultdict(list))
    for r in rows:
        for f in FIELDS:
            try:
                acc[(r["opponent"], r["arm"])][f].append(float(r[f]))
            except (KeyError, ValueError):
                pass
    opps = sorted({k[0] for k in acc})
    arms = sorted({k[1] for k in acc}, key=lambda a: (a != control, a))

    def mean(o, a, f):
        v = acc[(o, a)][f]
        return sum(v) / len(v) if v else float("nan")

    lines = ["# Cause table: what each arm changed against %s, battles paired by opponent and seed" % control, ""]
    for f in FIELDS:
        lines += ["## %s (mean a battle; the arms' difference from %s beside each)" % (f, control), "",
                  "| opponent | " + " | ".join(a if a == control else "%s | %s - %s" % (a, a, control) for a in arms) + " |",
                  "|---|" + "".join("---:|" if a == control else "---:|---:|" for a in arms)]
        for o in opps:
            base = mean(o, control, f)
            cells = []
            for a in arms:
                m = mean(o, a, f)
                cells.append("%.4g" % m if a == control else "%.4g | %+.4g" % (m, m - base))
            lines.append("| %s | %s |" % (o, " | ".join(cells)))
        lines.append("")
    return "\n".join(lines) + "\n"


def main():
    ap = argparse.ArgumentParser()
    ap.add_argument("arms")
    ap.add_argument("out")
    ap.add_argument("--control", default="c")
    ap.add_argument("--paired-out")
    a = ap.parse_args()
    with open(a.arms, encoding="utf-8") as f:
        rd = csv.DictReader(f, delimiter="\t")
        head, rows = rd.fieldnames, list(rd)
    keep, n = paired(rows)
    if not n:
        raise SystemExit("no (opponent, seed) has an ok battle in every arm of %s" % a.arms)
    if a.paired_out:
        with open(a.paired_out, "w", encoding="utf-8", newline="") as f:
            w = csv.DictWriter(f, fieldnames=head, delimiter="\t")
            w.writeheader()
            w.writerows(keep)
    with open(a.out, "w", encoding="utf-8") as f:
        f.write(report(keep, a.control))


if __name__ == "__main__":
    main()
