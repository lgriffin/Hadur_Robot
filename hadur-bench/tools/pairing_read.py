#!/usr/bin/env python3
"""Per-robot and pooled read of the pairing bisect (pc-pairing).

Arms (arms.tsv from bench-top20.sh): c master, aa its A/A copy, bm BeepBoop's mover under our aim and power,
bp BeepBoop's mover and bullet power under our aim, bq BeepBoop's mover and aim with our bullet power,
bb BeepBoop played whole. All but bb are Hadur built the hybrids' way (hadur-bench/hybrid).

Effects, each a paired difference by seed, in share points and in rounds won of 35:
  mover  = bm - c      what BeepBoop's mover does under our aim and power
  power  = bp - bm     what BeepBoop's bullet power adds once its mover is in
  aim    = bq - bm     what BeepBoop's aim adds once its mover is in (our power)
  whole  = bb - c      the whole gap
Per robot with a 95% interval over seeds, and pooled over robots (interval over robots). A robot
"holds" an arm when its low end against both c and aa is above 0 in share.

Usage: pairing_read.py ARMS.tsv [--out REPORT.md] [--tsv PER_ROBOT.tsv] [--min-seeds 10] [--expect-panel N]
       pairing_read.py ARMS.tsv --validate [--expect-opps N] [--expect-seeds S]
--validate (the pilot): exit 3 when the hybrids are unsound: aa more than 2.5 share points from c, or bm/bq
winning under 75% of c's rounds (bp under 50%: it plays BeepBoop's power, which can cost rounds on a power-copy robot) (a wiring fault such as the reverse hybrid's 17 of 35 against 30).
"""
import argparse
import csv
import math
import sys
from collections import defaultdict

sys.path.insert(0, __import__('os').path.dirname(__import__('os').path.abspath(__file__)))
import skipflag  # noqa: E402

ARMS = ("c", "aa", "bm", "bp", "bq", "bb")
HYBRIDS = ("bm", "bp", "bq")


def load(path):
    data = defaultdict(lambda: defaultdict(dict))  # opp -> arm -> seed -> (share points, rounds won)
    with open(path, newline="") as f:
        for r in csv.DictReader(f, delimiter="\t"):
            if r.get("ok") != "true":
                continue
            data[r["opponent"]][r["arm"]][r["seed"]] = (100.0 * float(r["score_share"]), float(r.get("firsts") or 0))
    return data


def complete(data, min_seeds):
    out = {}
    for o, arms in data.items():
        if not all(a in arms for a in ARMS):
            continue
        common = set.intersection(*(set(arms[a]) for a in ARMS))
        if len(common) >= min_seeds:
            out[o] = sorted(common)
    return out


def mean_sd(v):
    n = len(v)
    m = sum(v) / n
    sd = math.sqrt(sum((x - m) ** 2 for x in v) / (n - 1)) if n > 1 else 0.0
    return m, sd


def diff(data, opp, x, y, seeds, k):
    """Paired x - y over seeds: (mean, low, high) of component k (0 share, 1 rounds won)."""
    d = [data[opp][x][s][k] - data[opp][y][s][k] for s in seeds]
    m, sd = mean_sd(d)
    h = 1.96 * sd / math.sqrt(len(d)) if len(d) > 1 else 0.0
    return m, m - h, m + h


def level(data, opp, arm, seeds, k):
    return sum(data[opp][arm][s][k] for s in seeds) / len(seeds)


EFFECTS = (("mover", "bm", "c"), ("power", "bp", "bm"), ("aim", "bq", "bm"), ("whole", "bb", "c"))


def per_robot(data, comp):
    rows = []
    for o, seeds in sorted(comp.items()):
        r = {"opponent": o, "seeds": len(seeds)}
        for a in ARMS:
            r[a + "_share"] = level(data, o, a, seeds, 0)
            r[a + "_won"] = level(data, o, a, seeds, 1)
        for name, x, y in EFFECTS:
            r[name + "_share"] = diff(data, o, x, y, seeds, 0)[0]
            r[name + "_won"] = diff(data, o, x, y, seeds, 1)[0]
        for x in ("bm", "bp", "bq", "bb"):
            lo_c = diff(data, o, x, "c", seeds, 0)[1]
            lo_a = diff(data, o, x, "aa", seeds, 0)[1]
            r[x + "_holds"] = bool(lo_c > 0 and lo_a > 0)
        rows.append(r)
    return rows


def pooled(rows, key):
    v = [r[key] for r in rows]
    m, sd = mean_sd(v)
    h = 1.96 * sd / math.sqrt(len(v)) if len(v) > 1 else 0.0
    return m, m - h, m + h


def validate(data, expect_opps, expect_seeds):
    comp = complete(data, expect_seeds or 1)
    problems = []
    if expect_opps and len(comp) < expect_opps:
        problems.append("only %d of %d robots have every arm" % (len(comp), expect_opps))
    rows = per_robot(data, comp)
    if rows:
        c = sum(r["c_share"] for r in rows) / len(rows)
        aa = sum(r["aa_share"] for r in rows) / len(rows)
        if abs(aa - c) > 2.5:
            problems.append("aa is %.1f share points from c" % (aa - c))
        cw = sum(r["c_won"] for r in rows) / len(rows)
        for a in HYBRIDS:
            w = sum(r[a + "_won"] for r in rows) / len(rows)
            floor = 0.5 if a == "bp" else 0.75  # bp plays BeepBoop's bullet power: a real effect, so only a collapse is a fault
            if cw > 0 and w < floor * cw:
                problems.append("%s wins %.1f rounds against c's %.1f" % (a, w, cw))
    return problems


def report(rows, panel):
    out = ["# Pairing bisect: which half of BeepBoop carries its lead", "",
           "%d robots with every arm on the required seeds (planned %s)." % (len(rows), panel or "n/a"), "",
           "## Pooled over robots (mean, 95% interval over robots)", "",
           "| effect | share points | rounds won of 35 |", "|---|---:|---:|"]
    for name, x, y in EFFECTS:
        s, w = pooled(rows, name + "_share"), pooled(rows, name + "_won")
        out.append("| %s (%s - %s) | %+.2f (%+.2f to %+.2f) | %+.2f (%+.2f to %+.2f) |" % ((name, x, y) + s + w))
    out += ["", "## Arms pooled", "", "| arm | share | rounds won |", "|---|---:|---:|"]
    for a in ARMS:
        out.append("| %s | %.2f | %.1f |" % (a, sum(r[a + "_share"] for r in rows) / len(rows), sum(r[a + "_won"] for r in rows) / len(rows)))
    out += ["", "## Per robot (share points; held = low end above 0 against c and aa)", "",
            "| robot | c | mover | power | aim | whole | bm | bp | bq | bb held |", "|---|---:|---:|---:|---:|---:|---|---|---|---|"]
    for r in rows:
        out.append("| %s | %.1f | %+.1f | %+.1f | %+.1f | %+.1f | %s | %s | %s | %s |" % (
            r["opponent"], r["c_share"], r["mover_share"], r["power_share"], r["aim_share"], r["whole_share"],
            "yes" if r["bm_holds"] else "", "yes" if r["bp_holds"] else "", "yes" if r["bq_holds"] else "", "yes" if r["bb_holds"] else ""))
    return "\n".join(out) + "\n"


def main(argv=None):
    ap = argparse.ArgumentParser()
    ap.add_argument("arms")
    ap.add_argument("--out")
    ap.add_argument("--tsv")
    ap.add_argument("--filtered-out", help="write the arms table without the flagged robots, for later steps")
    ap.add_argument("--min-seeds", type=int, default=10)
    ap.add_argument("--expect-panel", type=int, default=0)
    ap.add_argument("--validate", action="store_true")
    ap.add_argument("--expect-opps", type=int, default=0)
    ap.add_argument("--expect-seeds", type=int, default=0)
    a = ap.parse_args(argv)
    data = load(a.arms)
    if a.validate:
        problems = validate(data, a.expect_opps, a.expect_seeds)
        for p in problems:
            print("pilot: " + p, file=sys.stderr)
        return 3 if problems else 0
    flags = skipflag.flagged(a.arms, HYBRIDS)
    full = complete(data, a.min_seeds)
    flags_read = [o for o in flags if o in full]
    if a.filtered_out:
        skipflag.write_filtered(a.arms, a.filtered_out, flags)
    for o in flags:
        data.pop(o, None)
    comp = complete(data, a.min_seeds)
    if not comp:
        print("pairing_read: no robot left with every arm on %d seeds" % a.min_seeds, file=sys.stderr)
        return 2
    if a.expect_panel and len(comp) + len(flags_read) < 0.95 * a.expect_panel:
        print("pairing_read: only %d of %d robots have every arm on %d seeds" % (len(comp), a.expect_panel, a.min_seeds), file=sys.stderr)
        return 2
    rows = per_robot(data, comp)
    md = report(rows, a.expect_panel) + skipflag.section(flags)
    if a.out:
        open(a.out, "w").write(md)
    else:
        print(md)
    if a.tsv:
        with open(a.tsv, "w", newline="") as f:
            w = csv.DictWriter(f, fieldnames=list(rows[0].keys()), delimiter="\t")
            w.writeheader()
            w.writerows(rows)
    return 0


if __name__ == "__main__":
    sys.exit(main())
