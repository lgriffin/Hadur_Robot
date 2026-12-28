#!/usr/bin/env python3
"""BENCH-619: stage selection and count check of the pc-room card.

  room_select.py ARMS_TSV --arms S1_ARMS --control c --seeds 16 --min-pairs 14 --min-lead 0.5 --take 2 --out-arms OUT --out-tsv OUT
      Ranks every non-control arm of one robot's stage-1 table by its mean paired lead over the control (share
      points); an arm needs at least --min-pairs finished pairs and a mean lead of --min-lead or more. The best
      --take go to stage 2: OUT.arms holds the control and the A/A copy rows of the stage-1 arms file and the picks'
      rows; with no pick OUT.arms is left empty so that the stage-2 step is skipped. The ranking of every arm goes to
      the tsv. Stage 1 credits nothing; the rule is fixed in the card.
  room_select.py --count ARMS_TSV --arms S2_ARMS --seeds 48 --min-ok 44
      Exits 1 unless every arm row of S2_ARMS has at least --min-ok finished battles in ARMS_TSV.
"""
import argparse
import csv
import sys
from collections import defaultdict


def arm_rows(path):
    rows = {}
    with open(path) as f:
        for line in f:
            if line.strip() and not line.startswith("#"):
                rows[line.split(" | ")[0].strip()] = line.rstrip("\n")
    return rows


def paired(path):
    cells = defaultdict(dict)
    with open(path, newline="") as f:
        for row in csv.DictReader(f, delimiter="\t"):
            if row.get("ok") == "true":
                cells[row["arm"]][row["seed"]] = 100.0 * float(row["score_share"])
    return cells


def rank(cells, control, arms=()):
    out = []
    cells = dict(cells)
    for arm in arms:
        cells.setdefault(arm, {})
    for arm, c in cells.items():
        if arm == control:
            continue
        seeds = sorted(set(c) & set(cells.get(control, {})))
        d = [c[s] - cells[control][s] for s in seeds]
        out.append((arm, len(d), sum(d) / len(d) if d else None, sum(1 for x in d if x > 0)))
    out.sort(key=lambda r: (-(r[2] if r[2] is not None else -999), r[0]))
    return out


def count(path, arms, seeds, min_ok):
    cells = paired(path)
    bad = []
    for arm in arms:
        n = len(cells.get(arm, {}))
        if n < min_ok:
            bad.append("%s %d of %d" % (arm, n, seeds))
    return bad


def main(argv=None):
    ap = argparse.ArgumentParser(description=__doc__.splitlines()[0])
    ap.add_argument("tsv")
    ap.add_argument("--arms", required=True)
    ap.add_argument("--control", default="c")
    ap.add_argument("--copy", default="aa")
    ap.add_argument("--seeds", type=int, default=16)
    ap.add_argument("--min-pairs", type=int, default=14)
    ap.add_argument("--min-lead", type=float, default=0.5)
    ap.add_argument("--take", type=int, default=2)
    ap.add_argument("--min-ok", type=int, default=44)
    ap.add_argument("--count", action="store_true")
    ap.add_argument("--out-arms")
    ap.add_argument("--out-tsv")
    a = ap.parse_args(argv)
    rows = arm_rows(a.arms)
    if a.count:
        bad = count(a.tsv, list(rows), a.seeds, a.min_ok)
        if bad:
            print("too few finished battles: " + "; ".join(bad), file=sys.stderr)
            return 1
        return 0
    ranked = rank(paired(a.tsv), a.control, [x for x in rows if x not in (a.control, a.copy)])
    picks = [r for r in ranked if r[1] >= a.min_pairs and r[2] is not None and r[2] >= a.min_lead][:a.take]
    names = {r[0] for r in picks}
    with open(a.out_tsv, "w") as f:
        f.write("arm\tpairs\tmean_lead\tseeds_ahead\tpicked\n")
        for arm, n, mean, ahead in ranked:
            f.write("%s\t%d\t%s\t%d\t%s\n" % (arm, n, "%.2f" % mean if mean is not None else "n/a", ahead, "yes" if arm in names else "no"))
    with open(a.out_arms, "w") as f:
        if picks:
            f.write("# stage 2 of one robot: master, its A/A copy and the %d picked switches\n" % len(picks))
            ctl = rows[a.control]
            name, role, jar = [x.strip() for x in ctl.split(" | ")]
            copy = "%s | %saa | %s" % (a.copy, role, jar.replace(".jar", "aa.jar"))
            f.write("\n".join([ctl, copy] + [rows[p[0]] for p in picks]) + "\n")
    print("%d of %d switches go to stage 2" % (len(picks), len(ranked)))
    return 0


if __name__ == "__main__":
    sys.exit(main())
