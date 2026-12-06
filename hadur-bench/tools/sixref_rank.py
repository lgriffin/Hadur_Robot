#!/usr/bin/env python3
"""BENCH-323 six-reference field read.

Reads a multi-arm arms.tsv in which master (arm c) and each reference robot (the other arms) play the same
opponents and seeds. For every opponent it takes each arm's mean score share (points of 100), the gap of each
reference to master, and ranks the opponents by the APS at stake: the best reference's lead over master,
shrunk by one standard error so that a single lucky seed cannot top the list (the winner's-curse guard the
lock gates use), divided by the field size. Also writes the top-N opponents as a set file for the follow-up
battles with truth logs.

Usage: sixref_rank.py ARMS.tsv --panel panel-sixref.txt [--us c] [--field 1213] [--top 40]
                      [--out REPORT.md] [--tsv RANK.tsv] [--top-set panel-sixref-top.txt]
"""
import argparse
import csv
import math
import sys
from collections import defaultdict


def mean_se(xs):
    n = len(xs)
    if n == 0:
        return float("nan"), float("nan")
    m = sum(xs) / n
    if n < 2:
        return m, float("nan")
    sd = math.sqrt(sum((x - m) ** 2 for x in xs) / (n - 1))
    return m, sd / math.sqrt(n)


def read(path):
    data = defaultdict(lambda: defaultdict(dict))  # arm -> opponent -> seed -> share
    with open(path, newline="") as f:
        for r in csv.DictReader(f, delimiter="\t"):
            if r.get("ok", "true").lower() != "true":
                continue
            try:
                data[r["arm"]][r["opponent"]][r["seed"]] = float(r["score_share"]) * 100.0
            except (KeyError, ValueError):
                continue
    return data


def main():
    ap = argparse.ArgumentParser()
    ap.add_argument("arms")
    ap.add_argument("--panel", required=True)
    ap.add_argument("--us", default="c")
    ap.add_argument("--field", type=int, default=1213)
    ap.add_argument("--top", type=int, default=40)
    ap.add_argument("--out")
    ap.add_argument("--tsv")
    ap.add_argument("--top-set")
    a = ap.parse_args()
    data = read(a.arms)
    if a.us not in data:
        sys.exit("no battles for arm " + a.us)
    refs = sorted(k for k in data if k != a.us)
    rows = []
    for opp, seeds in data[a.us].items():
        row = {"opponent": opp}
        cm = []
        per = {}
        for ref in refs:
            common = sorted(set(seeds) & set(data[ref].get(opp, {})))
            if not common:
                continue
            per[ref] = [data[ref][opp][s] - seeds[s] for s in common]
            cm += [seeds[s] for s in common]
        if not per:
            continue
        row["c"] = sum(seeds.values()) / len(seeds)
        gaps = {r: mean_se(v) for r, v in per.items()}
        row["gaps"] = gaps
        ranked = sorted(gaps.items(), key=lambda kv: kv[1][0], reverse=True)
        best, (bg, bse) = ranked[0]
        row["best"], row["gap_best"] = best, bg
        row["se"] = 10.0 if math.isnan(bse) else bse  # one seed: no spread to read, so shrink hard
        row["gap_second"] = ranked[1][1][0] if len(ranked) > 1 else float("nan")
        row["n_beat"] = sum(1 for _, (g, _) in ranked if g > 0)
        row["key"] = max(0.0, bg - row["se"])
        rows.append(row)
    rows.sort(key=lambda r: r["key"], reverse=True)
    n = len(rows)
    lines = ["# Six-reference field read (BENCH-323)", "",
             f"{n} opponents, master arm `{a.us}`, references {', '.join(refs)}. Gaps are points of 100 per pairing, reference minus master; "
             f"APS at stake = shrunk best lead / {a.field}.", "",
             "## Whole field, each reference alone", "", "| ref | mean gap to master | APS vs master | opponents it beats master on |", "|---|---:|---:|---:|"]
    for ref in refs:
        g = [r["gaps"][ref][0] for r in rows if ref in r["gaps"]]
        m = sum(g) / len(g)
        lines.append(f"| {ref} | {m:+.2f} | {m * n / a.field:+.3f} | {sum(1 for x in g if x > 0)} of {len(g)} |")
    best_all = sum(max(0.0, r["gap_best"]) for r in rows) / a.field
    shrunk = sum(r["key"] for r in rows) / a.field
    two = sum(max(0.0, r["gap_second"]) for r in rows if not math.isnan(r["gap_second"])) / a.field
    lines += ["", f"Best reference per opponent (oracle, biased upward by picking the max): {best_all:+.3f} APS. "
              f"Shrunk by one standard error: {shrunk:+.3f} APS. Second-best reference only (robust, two references agree): {two:+.3f} APS.", "",
              "## Top opponents by APS at stake", "",
              "| # | opponent | master | best ref | lead | se | 2nd lead | refs ahead | APS at stake |", "|---:|---|---:|---|---:|---:|---:|---:|---:|"]
    for i, r in enumerate(rows[:a.top * 2], 1):
        lines.append(f"| {i} | {r['opponent']} | {r['c']:.1f} | {r['best']} | {r['gap_best']:+.1f} | {r['se']:.1f} | {r['gap_second']:+.1f} | {r['n_beat']} | {r['key'] / a.field:.4f} |")
    if a.out:
        open(a.out, "w").write("\n".join(lines) + "\n")
    else:
        print("\n".join(lines))
    if a.tsv:
        with open(a.tsv, "w") as f:
            f.write("rank\topponent\tc\tbest\tgap_best\tse\tgap_second\tn_beat\taps_at_stake\t" + "\t".join("gap_" + r for r in refs) + "\n")
            for i, r in enumerate(rows, 1):
                f.write(f"{i}\t{r['opponent']}\t{r['c']:.2f}\t{r['best']}\t{r['gap_best']:.2f}\t{r['se']:.2f}\t{r['gap_second']:.2f}\t{r['n_beat']}\t{r['key'] / a.field:.5f}\t"
                        + "\t".join(f"{r['gaps'][x][0]:.2f}" if x in r["gaps"] else "" for x in refs) + "\n")
    if a.top_set:
        names = {r["opponent"] for r in rows[:a.top]}
        out = [l for l in open(a.panel) if l.strip() and not l.startswith("#")
               and l.split("|")[0].strip() in names]
        open(a.top_set, "w").write(f"# BENCH-323: the {len(out)} opponents with the most APS at stake from the six-reference scan.\n" + "".join(out))


if __name__ == "__main__":
    main()
