"""BENCH-353: where MOVE-98's detector switched the reversal-timed prior on, per robot.

Reads the ra arm's battles (hadur.log policy lines P,round,tick,revtiming,corr,samples,on|off) and the
arms table, and writes a TSV: robot, battles, battles where the prior was on at any point, the first
round it came on (median), ra - c and ra - aa share (points), so a gain or a loss can be tied to the
detector actually firing.

usage: revtiming_read.py WORKDIR ARMS.tsv --out OUT.tsv
"""
import argparse
import csv
import glob
import os
import re
import statistics
from collections import defaultdict


def on_rounds(log):
    first = None
    with open(log, errors="ignore") as f:
        for line in f:
            p = line.rstrip("\n").split(",")
            if len(p) >= 9 and p[2] == "P" and p[5] == "revtiming" and p[8] == "on":
                first = int(p[0])
                break
    return first


def main():
    ap = argparse.ArgumentParser()
    ap.add_argument("workdir")
    ap.add_argument("arms")
    ap.add_argument("--out", required=True)
    a = ap.parse_args()
    share = defaultdict(lambda: defaultdict(dict))
    for r in csv.DictReader(open(a.arms), delimiter="\t"):
        if r.get("ok") == "true":
            share[r["opponent"]][r["arm"]][r["seed"]] = float(r["score_share"])
    battles = defaultdict(list)
    for d in glob.glob(os.path.join(a.workdir, "battles", "*-ra")):
        log = os.path.join(d, "hadur.log")
        if not os.path.exists(log):
            continue
        key = re.sub(r"-\d+-ra$", "", os.path.basename(d))
        battles[key].append(on_rounds(log))
    with open(a.out, "w") as out:
        out.write("robot\tbattles\ton_battles\tfirst_round_median\tra_minus_c\tra_minus_aa\n")
        for robot in sorted(share):
            key = re.sub(r"[^A-Za-z0-9.]+", "_", robot.strip())
            firsts = battles.get(key, [])
            on = [x for x in firsts if x is not None]

            def delta(ctl):
                s = share[robot]
                seeds = set(s.get("ra", {})) & set(s.get(ctl, {}))
                return 100 * statistics.mean(s["ra"][k] - s[ctl][k] for k in seeds) if seeds else float("nan")

            out.write("%s\t%d\t%d\t%s\t%.2f\t%.2f\n" % (robot, len(firsts), len(on),
                      ("%g" % statistics.median(on)) if on else "-", delta("c"), delta("aa")))


if __name__ == "__main__":
    main()
