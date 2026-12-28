#!/usr/bin/env python3
"""BENCH-629: the robots a one-seed screen did not send to stage 2, less those whose one seed lost by more than --floor.

Reads the screen's stage-1 table (robot, pairs, mean_lead, seeds_ahead, picked) and its panel (name | role | jar) and writes
the panel lines of every robot that was read (a numeric lead), was not picked, and led by --floor share points or more.
Stops with a clear message, exit 2, when the table is not there: the first card's results are not on master yet.
"""
import argparse
import csv
import os
import sys


def pick(table_rows, panel_lines, floor):
    keep = {}
    for r in table_rows:
        try:
            lead = float(r["mean_lead"])
        except ValueError:
            continue
        if r["picked"] == "no" and lead >= floor:
            keep[r["robot"]] = lead
    return [l for l in panel_lines if l.split(" | ")[0] in keep]


def main(argv=None):
    ap = argparse.ArgumentParser(description=__doc__.splitlines()[0])
    ap.add_argument("table")
    ap.add_argument("--panel", required=True)
    ap.add_argument("--floor", type=float, default=-8.0)
    ap.add_argument("--out", required=True)
    a = ap.parse_args(argv)
    if not os.path.isfile(a.table):
        print("STOP: %s is not there. The first card's results (pc-new-form-screen) are not on master yet: run it first, merge its results PR, then git pull and rerun this card." % a.table, file=sys.stderr)
        return 2
    with open(a.table, newline="") as f:
        rows = list(csv.DictReader(f, delimiter="\t"))
    with open(a.panel) as f:
        panel = [l.rstrip("\n") for l in f if l.strip() and not l.startswith("#")]
    lines = pick(rows, panel, a.floor)
    with open(a.out, "w") as f:
        f.write("# stage 1 of pc-new-form-screen2: %d robots the first screen did not pick, one seed not below %.1f\n" % (len(lines), a.floor))
        f.write("\n".join(lines) + "\n")
    print("stage 1: %d of %d panel robots" % (len(lines), len(panel)))
    return 0 if lines else 1


if __name__ == "__main__":
    sys.exit(main())
