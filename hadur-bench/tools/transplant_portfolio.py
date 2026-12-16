#!/usr/bin/env python3
"""Per-robot read and held-out portfolio read of a transplant run (pc-transplant-2).

Arms: c (master), aa (its A/A copy), bm (the reference's movement under our gun, power and radar),
bb (the reference played whole). Reads arms.tsv from bench-top20.sh.

Per robot: bm and bb against c and against aa, paired by seed, with the 95% low end
(mean - 1.96 sd / sqrt(n)). A robot "holds" for an arm when its low end is above 0 against both c and aa.

Portfolio (the gate): the pick rule is applied on two seeds and scored on a third that took no part in
the pick. For every held-out seed h and every pair of other seeds, an arm X is picked for a robot when X
leads c and the other control copy by at least MARGIN share points on the two pick seeds; the gain is
X - c on the held-out seed. The gain per panel robot is the sum over picked robots divided by the panel
size, averaged over every (h, pair). The interval is a bootstrap over robots. The same rule run with aa as X
is the control: it must read near 0.

Gate for bm: gain per panel robot above GATE (0.15) with the low end above 0.

Usage: transplant_portfolio.py ARMS.tsv [--out REPORT.md] [--tsv PER_ROBOT.tsv] [--margin 2] [--gate 0.15]
                               [--min-seeds 6] [--expect-panel N [--coverage 0.95]]
The read refuses (exit 2) when fewer than COVERAGE of the planned panel have every arm on MIN-SEEDS seeds,
so missing battles cannot change the denominator unnoticed; the report names the count it used.
       transplant_portfolio.py ARMS.tsv --validate [--expect-opps N] [--expect-seeds S]
"""
import argparse
import csv
import itertools
import math
import random
import sys
from collections import defaultdict

sys.path.insert(0, __import__('os').path.dirname(__import__('os').path.abspath(__file__)))
import skipflag  # noqa: E402

ARMS = ("c", "aa", "bm", "bb")


def load(path):
    data = defaultdict(lambda: defaultdict(dict))  # opp -> arm -> seed -> share points
    with open(path, newline="") as f:
        for r in csv.DictReader(f, delimiter="\t"):
            if r.get("ok") != "true":
                continue
            data[r["opponent"]][r["arm"]][r["seed"]] = 100.0 * float(r["score_share"])
    return data


def complete(data, min_seeds):
    """Opponents with every arm on at least min_seeds common seeds; returns {opp: sorted seeds}."""
    out = {}
    for o, arms in data.items():
        if not all(a in arms for a in ARMS):
            continue
        common = set.intersection(*(set(arms[a]) for a in ARMS))
        if len(common) >= min_seeds:
            out[o] = sorted(common)
    return out


def paired(data, opp, x, ref, seeds):
    d = [data[opp][x][s] - data[opp][ref][s] for s in seeds]
    n = len(d)
    m = sum(d) / n
    sd = math.sqrt(sum((v - m) ** 2 for v in d) / (n - 1)) if n > 1 else 0.0
    return m, m - 1.96 * sd / math.sqrt(n)


def per_robot(data, opps):
    rows = []
    for o, seeds in sorted(opps.items()):
        row = {"opponent": o, "seeds": len(seeds), "c": sum(data[o]["c"][s] for s in seeds) / len(seeds)}
        for x in ("bm", "bb"):
            for ref in ("c", "aa"):
                m, lo = paired(data, o, x, ref, seeds)
                row["%s_v_%s" % (x, ref)] = m
                row["%s_v_%s_lo" % (x, ref)] = lo
            row[x + "_holds"] = row[x + "_v_c_lo"] > 0 and row[x + "_v_aa_lo"] > 0
        rows.append(row)
    return rows


def portfolio(data, opps, x, margin, rng_seed=1):
    """Per-robot expected held-out gain of the pick rule for arm x; returns {opp: g}."""
    others = [a for a in ("c", "aa") if a != x]
    g = {}
    for o, seeds in opps.items():
        tot, cnt = 0.0, 0
        for h in seeds:
            rest = [s for s in seeds if s != h]
            for pair in itertools.combinations(rest, 2):
                mx = sum(data[o][x][s] for s in pair) / 2
                if all(mx - sum(data[o][a][s] for s in pair) / 2 >= margin for a in others):
                    tot += data[o][x][h] - data[o]["c"][h]
                cnt += 1
        g[o] = tot / cnt
    return g


def picked_share(data, opps, x, margin):
    """Mean number of robots picked per (h, pair), for the report."""
    others = [a for a in ("c", "aa") if a != x]
    n, t = 0, 0
    for o, seeds in opps.items():
        for h in seeds:
            rest = [s for s in seeds if s != h]
            for pair in itertools.combinations(rest, 2):
                mx = sum(data[o][x][s] for s in pair) / 2
                t += 1
                if all(mx - sum(data[o][a][s] for s in pair) / 2 >= margin for a in others):
                    n += 1
    return n / t * len(opps) if t else 0.0


def boot(values, n, rng):
    k = len(values)
    means = sorted(sum(values[rng.randrange(k)] for _ in range(k)) / k for _ in range(n))
    return means[int(0.025 * n)], means[int(0.975 * n)]


def validate(data, expect_opps, expect_seeds, require_hp=False):
    opps = complete(data, expect_seeds)
    problems = []
    if len(opps) < expect_opps:
        problems.append("only %d of %d opponents have every arm on %d seeds" % (len(opps), expect_opps, expect_seeds))
        return problems
    c = sum(sum(data[o]["c"][s] for s in sd) / len(sd) for o, sd in opps.items()) / len(opps)
    aa = sum(sum(data[o]["aa"][s] for s in sd) / len(sd) for o, sd in opps.items()) / len(opps)
    bm = sum(sum(data[o]["bm"][s] for s in sd) / len(sd) for o, sd in opps.items()) / len(opps)
    if abs(aa - c) > 2.5:
        problems.append("aa is %.2f from c (limit 2.5)" % (aa - c))
    if require_hp:
        missing = [o for o, sd in opps.items() if not all(s in data[o].get("hp", {}) for s in sd)]
        if missing:
            problems.append("hp (the wrapper control) is missing on %d of %d pilot robots, e.g. %s" % (len(missing), len(opps), missing[0]))
            return problems
    hp_opps = [o for o in opps if "hp" in data[o]]
    if hp_opps:
        hp = sum(sum(data[o]["hp"][s] for s in opps[o]) / len(opps[o]) for o in hp_opps) / len(hp_opps)
        if abs(hp - sum(sum(data[o]["c"][s] for s in opps[o]) / len(opps[o]) for o in hp_opps) / len(hp_opps)) > 2.5:
            problems.append("hp (Hadur built the hybrids' way) is %.2f from c (limit 2.5): the wrapper changes play" % (hp - c))
    if bm < 0.75 * c:
        problems.append("bm scores %.1f, under 75%% of c's %.1f: the hybrid is unsound" % (bm, c))
    return problems


def main(argv=None):
    ap = argparse.ArgumentParser(description=__doc__, formatter_class=argparse.RawDescriptionHelpFormatter)
    ap.add_argument("arms")
    ap.add_argument("--out")
    ap.add_argument("--tsv")
    ap.add_argument("--filtered-out", help="write the arms table without the flagged robots, for later steps")
    ap.add_argument("--margin", type=float, default=2.0)
    ap.add_argument("--gate", type=float, default=0.15)
    ap.add_argument("--min-seeds", type=int, default=6)
    ap.add_argument("--expect-panel", type=int, default=0, help="planned panel size; the read fails under --coverage of it")
    ap.add_argument("--coverage", type=float, default=0.95)
    ap.add_argument("--boot", type=int, default=2000)
    ap.add_argument("--validate", action="store_true")
    ap.add_argument("--require-hp", action="store_true", help="with --validate: the pilot stops unless hp has every seed of every robot")
    ap.add_argument("--expect-opps", type=int, default=40)
    ap.add_argument("--expect-seeds", type=int, default=2)
    a = ap.parse_args(argv)
    data = load(a.arms)
    if a.validate:
        problems = validate(data, a.expect_opps, a.expect_seeds, a.require_hp)
        for p in problems:
            print("PILOT STOP: " + p, file=sys.stderr)
        return 3 if problems else 0
    flags = skipflag.flagged(a.arms, ("bm",))
    flags_read = [o for o in flags if o in complete(data, a.min_seeds)]
    if a.filtered_out:
        skipflag.write_filtered(a.arms, a.filtered_out, flags)
    for o in flags:
        data.pop(o, None)
    opps = complete(data, a.min_seeds)
    if not opps:
        print("no opponent has every arm on %d seeds" % a.min_seeds, file=sys.stderr)
        return 2
    if a.expect_panel and len(opps) + len(flags_read) < a.coverage * a.expect_panel:
        print("coverage: only %d of %d planned robots have every arm on %d or more seeds (need %.0f%%); not reading" % (
            len(opps), a.expect_panel, a.min_seeds, 100 * a.coverage), file=sys.stderr)
        return 2
    rows = per_robot(data, opps)
    rng = random.Random(7)
    res = {}
    for x in ("bm", "bb", "aa"):
        g = portfolio(data, opps, x, a.margin)
        vals = list(g.values())
        lo, hi = boot(vals, a.boot, rng)
        res[x] = (sum(vals) / len(vals), lo, hi, picked_share(data, opps, x, a.margin))
    lines = ["# Transplant rerun: per robot and held-out portfolio", "",
             "%d%s robots with every arm on %d or more seeds. Pick rule: X leads the controls by %.1f or more on two seeds, scored on a third." % (len(opps), (" of %d planned" % a.expect_panel) if a.expect_panel else "", a.min_seeds, a.margin), "",
             "| Arm picked | Robots picked a round (mean) | Gain per panel robot | 95% (bootstrap over robots) |", "|---|---:|---:|---|"]
    names = {"bm": "bm (BeepBoop's mover under our gun)", "bb": "bb (BeepBoop whole)", "aa": "aa (A/A control)"}
    for x in ("bm", "bb", "aa"):
        m, lo, hi, n = res[x]
        lines.append("| %s | %.1f | %+.3f | %+.3f to %+.3f |" % (names[x], n, m, lo, hi))
    m, lo, hi, _ = res["bm"]
    gate = m > a.gate and lo > 0
    lines += ["", "Gate (bm gain per panel robot above %+.2f with a low end above 0): **%s**." % (a.gate, "PASSED" if gate else "NOT MET"), ""]
    for x in ("bm", "bb"):
        held = [r for r in rows if r[x + "_holds"]]
        lines += ["## %s: robots whose low end is above 0 against c and aa (%d of %d)" % (x, len(held), len(rows)), "",
                  "| Robot | seeds | c share | v c | low | v aa | low |", "|---|---:|---:|---:|---:|---:|---:|"]
        for r in sorted(held, key=lambda r: -r[x + "_v_c"]):
            lines.append("| %s | %d | %.1f | %+.2f | %+.2f | %+.2f | %+.2f |" % (
                r["opponent"], r["seeds"], r["c"], r[x + "_v_c"], r[x + "_v_c_lo"], r[x + "_v_aa"], r[x + "_v_aa_lo"]))
        lines.append("")
    text = "\n".join(lines) + "\n" + skipflag.section(flags)
    if a.out:
        with open(a.out, "w") as f:
            f.write(text)
    else:
        print(text)
    if a.tsv:
        keys = list(rows[0])
        with open(a.tsv, "w", newline="") as f:
            w = csv.DictWriter(f, fieldnames=keys, delimiter="\t")
            w.writeheader()
            w.writerows(rows)
    return 0


if __name__ == "__main__":
    sys.exit(main())
