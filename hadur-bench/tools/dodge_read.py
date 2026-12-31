#!/usr/bin/env python3
"""BENCH-665: reads pc-dodge and pc-dodge-wide by the rule in docs/bench/reading-pc-dodge.md.

Usage:
  dodge_read.py --stage1 ARMS --stage2 ARM=ARMS [--stage2 ARM=ARMS] [--group-arm pg] [--group clear-losers]
                [--wide ARMS --wide-arm pw --wide-group dodge-wide]
                [--pair-stage1 ARMS --pair-stage2 ARMS --pair-arm pr]
                [--configs ShieldTableData.java] [--groups ShieldGroupData.java] [--out FILE.md]

ARMS is a bench arms.tsv, plain or gzipped. Prints the per-robot lines to bank, whether each group goes on and
which members stay out, and the APS of each option after shrinking. Standard library only.
"""
import argparse
import csv
import gzip
import math
import re
import statistics as st
import sys
from collections import defaultdict

from hold_read import tcrit

PAIRINGS = 1217
MAX_SKIPS = 60.0
KEEP_OUT = {"stelo.FretNano", "tornyil.bottomup.BottomUp", "dam.MogBot", "cb.mega.RandomBot"}
PRIOR_DF = 4


def bare(name):
    return name.split(" ", 1)[0]


def load(path):
    """Robot -> arm -> seed -> (share points, skipped turns), finished battles only."""
    out = defaultdict(lambda: defaultdict(dict))
    op = gzip.open if path.endswith(".gz") else open
    with op(path, "rt", newline="", encoding="utf-8") as f:
        for r in csv.DictReader(f, delimiter="\t"):
            if r.get("ok") == "true":
                out[r["opponent"]][r["arm"]][r["seed"]] = (100.0 * float(r["score_share"]),
                                                           float(r.get("skippedTurns") or 0))
    return out


def interval(xs):
    """Mean, low and high end of the 95% interval, standard error; no interval under two values."""
    m = sum(xs) / len(xs)
    if len(xs) < 2:
        return m, -math.inf, math.inf, math.inf
    se = st.stdev(xs) / math.sqrt(len(xs))
    h = tcrit(len(xs) - 1, "0.95") * se
    return m, m - h, m + h, se


def leads(arms, arm, base):
    """Paired differences by seed: base is an arm name, or None for the mean of master and its copy."""
    a, c, x = arms.get(arm, {}), arms.get("c", {}), arms.get("aa", {})
    if base:
        b = arms.get(base, {})
        return [a[s][0] - b[s][0] for s in sorted(a) if s in b]
    return [a[s][0] - (c[s][0] + x[s][0]) / 2 for s in sorted(a) if s in c and s in x]


def skips(arms, arm):
    v = [x[1] for x in arms.get(arm, {}).values()]
    return sum(v) / len(v) if v else 0.0


def estimates(table, arm):
    """Robot -> (mean lead, squared standard error), each robot's variance pulled toward the panel's."""
    d = {r: leads(a, arm, None) for r, a in table.items()}
    d = {r: v for r, v in d.items() if len(v) >= 2}
    if not d:
        return {}
    pool = sum(st.variance(v) * (len(v) - 1) for v in d.values()) / sum(len(v) - 1 for v in d.values())
    out = {}
    for r, v in d.items():
        df = len(v) - 1
        out[r] = (sum(v) / len(v), (st.variance(v) * df + pool * PRIOR_DF) / (df + PRIOR_DF) / len(v))
    return out


def prior(est):
    """Mean and variance of the true gains over a panel nobody picked, and the mean's squared error."""
    m = [e[0] for e in est.values()]
    mu = sum(m) / len(m)
    tau2 = max(0.0, (st.variance(m) if len(m) > 1 else 0.0) - sum(e[1] for e in est.values()) / len(est))
    return mu, tau2, (st.variance(m) / len(m) if len(m) > 1 else 0.0)


def shrink(pri, *reads):
    """Posterior mean, variance and the weight left on the panel mean, from the prior and every read given."""
    mu, tau2, _ = pri
    if tau2 <= 0:
        return mu, 0.0, 1.0
    p = 1 / tau2
    num, den = mu * p, p
    for est, v in (r for r in reads if r):
        num += est / max(v, 1e-9)
        den += 1 / max(v, 1e-9)
    return num / den, 1 / den, p / den


def total(cells, pri):
    """Sum of shrunk gains and its standard error; cells are shrink() results that share one panel mean."""
    s = sum(c[0] for c in cells)
    return s, math.sqrt(sum(c[1] for c in cells) + sum(c[2] for c in cells) ** 2 * pri[2])


def own_lines(path):
    """Robot (no version) -> its settings joined, from the configs() table."""
    with open(path, encoding="utf-8") as f:
        s = f.read()
    s = s[s.index("String[] configs()"):]
    out = defaultdict(list)
    for k, n in re.findall(r'^\s+"([a-z][a-z0-9.\-]*=[^ "]+) ([^"]+)"', s, re.M):
        out[bare(n)].append(k)
    return {n: ",".join(k) for n, k in out.items()}


def group_members(path):
    """Group name -> robots, from ShieldGroupData: each group names the method that lists its members."""
    with open(path, encoding="utf-8") as f:
        s = f.read()
    out = {}
    for name, method in re.findall(r'new Group\("([^"]+)",[^;]*?(\w+)\(\)\)', s):
        i = s.index("String[] %s()" % method)
        out[name] = re.findall(r'^\s+"([^"]+)"', s[i:s.index("};", i)], re.M)
    return out


def is_pair(line):
    return bool(line) and "mov.engine=1" in line and "mov.bank=1" in line and "gun.span=1" in line


def hold(arms, arm):
    """The bank test of the card's stage 2: v master and v copy, mean and low end, with the skips."""
    c, x = leads(arms, arm, "c"), leads(arms, arm, "aa")
    ic, ix = interval(c), interval(x)
    return ic, ix, skips(arms, arm), ic[1] > 0 and ix[1] > 0 and skips(arms, arm) <= MAX_SKIPS


def loses(arms, arm):
    c, x = leads(arms, arm, "c"), leads(arms, arm, "aa")
    return len(c) > 1 and len(x) > 1 and interval(c)[2] < 0 and interval(x)[2] < 0


def beats_pair(dodge, pair):
    """The new line's stage-2 gain less the pair's, two separate runs: mean and 95% low end."""
    m = dodge[0] - pair[0]
    return m, m - 2.01 * math.sqrt(dodge[1] + pair[1])


def read_group(table, arm, members, own, est2=None):
    """The group gate and each member's fate. est2: robot -> the second stage's estimate for this arm."""
    names = {bare(m) for m in members}
    est = estimates(table, arm)
    pri = prior(est)
    line = [r for r in sorted(table) if bare(r) in names and bare(r) not in own and bare(r) not in KEEP_OUT and r in est]
    if len(line) < 2:
        return None
    mean = lambda base: interval([sum(v) / len(v) for v in (leads(table[r], arm, base) for r in line) if v])
    vc, vx, vb = mean("c"), mean("aa"), mean(None)
    aa = interval([sum(v) / len(v) for v in (leads(table[r], "aa", "c") for r in line) if v])
    level = abs(aa[0]) <= 2.58 * aa[3]
    out, stay = [], {}
    for r in line:
        cell = shrink(pri, est[r], (est2 or {}).get(r))
        why = ("clearly loses" if loses(table[r], arm) else "skips %.0f" % skips(table[r], arm)
               if skips(table[r], arm) > MAX_SKIPS else "shrunk gain %.1f" % cell[0] if cell[0] < 0 else None)
        if why:
            out.append((r, why))
        else:
            stay[r] = cell
    seen = {bare(r) for r in table}
    unseen = [m for m in members if bare(m) not in seen and bare(m) not in own and bare(m) not in KEEP_OUT]
    return {"on": vc[1] > 0 and vx[1] > 0 and level, "vc": vc, "vx": vx, "vb": vb, "aa": aa, "level": level, "n": len(line),
            "out": out, "stay": stay, "unseen": unseen, "prior": pri}


def two_stage(stage1, stage2, arm):
    """Each replayed robot: (hold tuple, shrunk gain, stage-2 estimate). Stage 1 picked the robot and its gun, so it
    gives only the panel's spread; the gain rests on the fresh seeds alone."""
    e1, e2 = estimates(stage1, arm), estimates(stage2, arm)
    pri = prior(e1)
    return {r: (hold(stage2[r], arm), shrink(pri, e2[r]), e2[r]) for r in e2}, pri


def fmt(i):
    return "%+.2f (%+.2f to %+.2f)" % i[:3]


def aps(s, se):
    return "%+.3f (%+.3f to %+.3f)" % (s / PAIRINGS, (s - 1.96 * se) / PAIRINGS, (s + 1.96 * se) / PAIRINGS)


def main(argv=None):
    p = argparse.ArgumentParser(description=__doc__, formatter_class=argparse.RawDescriptionHelpFormatter)
    p.add_argument("--stage1")
    p.add_argument("--stage2", action="append", default=[])
    p.add_argument("--group-arm", default="pg")
    p.add_argument("--group", default="clear-losers")
    p.add_argument("--wide")
    p.add_argument("--wide-arm", default="pw")
    p.add_argument("--wide-group", default="dodge-wide")
    p.add_argument("--pair-stage1")
    p.add_argument("--pair-stage2")
    p.add_argument("--pair-arm", default="pr")
    p.add_argument("--configs", default="../hadur-robot/src/main/java/hadur117/ShieldTableData.java")
    p.add_argument("--groups", default="../hadur-robot/src/main/java/hadur117/ShieldGroupData.java")
    p.add_argument("--out")
    a = p.parse_args(argv)
    own = own_lines(a.configs)
    groups = group_members(a.groups) if a.stage1 or a.wide else {}
    o = ["# Reading of the new mover's PC cards", "", "Rule: docs/bench/reading-pc-dodge.md. Shares in points; APS = points / %d." % PAIRINGS, ""]
    pair = {}
    if a.pair_stage1 and a.pair_stage2:
        got, _ = two_stage(load(a.pair_stage1), load(a.pair_stage2), a.pair_arm)
        pair = {r: v for r, v in got.items() if v[0][3]}
        s = sum(v[1][0] for v in pair.values())
        low = sum(min(v[0][0][0], v[0][1][0]) for v in pair.values())
        o += ["Pair card as a check on the method: %d holders, lower readings sum %+.1f points, shrunk %+.1f (%+.3f APS)."
              % (len(pair), low, s, s / PAIRINGS), ""]
    held, options, second = {}, [], {}
    if a.stage1:
        s1 = load(a.stage1)
        arms = dict(x.split("=", 1) for x in a.stage2)
        tested = 0
        o += ["## Per-robot lines", "", "| robot | arm | v master | v copy | skips | shrunk gain | verdict |", "|---|---|---:|---:|---:|---:|---|"]
        for arm, path in sorted(arms.items()):
            res, pri = two_stage(s1, load(path), arm)
            second[arm] = {r: v[2] for r, v in res.items()}
            tested += len(res)
            for r, ((vc, vx, sk, ok), cell, e2) in sorted(res.items(), key=lambda t: -t[1][1][0]):
                gain, word = cell[0], "HOLD" if ok else "no"
                if ok and is_pair(own.get(bare(r))):
                    if r not in pair:
                        ok, word = False, "keeps the pair (its card not given)"
                    else:
                        d, low = beats_pair(e2, pair[r][2])
                        ok = low > 0
                        gain -= pair[r][1][0]
                        word = "%s the pair, by %+.2f (low %+.2f)" % ("HOLD, beats" if ok else "keeps", d, low)
                if ok:
                    held[r] = (arm, gain, cell[1] + (pair[r][1][1] if is_pair(own.get(bare(r))) else 0.0))
                o.append("| %s | %s | %+.2f (low %+.2f) | %+.2f (low %+.2f) | %.0f | %+.2f | %s |"
                         % (r, arm, vc[0], vc[1], vx[0], vx[1], sk, gain, word))
        s, se = sum(h[1] for h in held.values()), math.sqrt(sum(h[2] for h in held.values()))
        o += ["", "%d of %d robots get a line (at most %.1f expected by luck)." % (len(held), tested, 0.025 * tested), ""]
        options.append(("per-robot lines only", len(held), s, se))
    fates = []
    for path, arm, name in ((a.stage1, a.group_arm, a.group), (a.wide, a.wide_arm, a.wide_group)):
        if not path:
            continue
        if name not in groups:
            sys.exit("dodge_read: no group %s in %s" % (name, a.groups))
        g = read_group(load(path), arm, groups[name], own, second.get(arm))
        o += ["## Group %s" % name, ""]
        if g is None:
            o += ["No read: under two members with battles.", ""]
            continue
        o += ["**%s.** %d members with no line of their own were played." % ("GOES ON" if g["on"] else "STAYS OFF", g["n"]), "",
              "- v master %s; v copy %s; v their mean %s" % (fmt(g["vc"]), fmt(g["vx"]), fmt(g["vb"])),
              "- copy v master %s: %s" % (fmt(g["aa"]), "level" if g["level"] else "OUT OF BAND, no read"),
              "- true gains across the panel: mean %+.2f, spread %.2f" % (g["prior"][0], math.sqrt(g["prior"][1])),
              "- left out: %s" % ("; ".join("%s (%s)" % x for x in g["out"]) or "none"),
              "- members never played on the card, counted at the panel mean: %d" % len(g["unseen"]), ""]
        cells = [c for r, c in g["stay"].items() if r not in held]
        n = len(cells) + len(g["unseen"])
        cells += [(g["prior"][0], g["prior"][1], 1.0)] * len(g["unseen"])
        s, se = total(cells, g["prior"])
        options.append(("group %s, beside those lines%s" % (name, "" if g["on"] else " (rule says off)"), n, s, se))
        if g["on"]:
            fates.append((n, s, se))
    o += ["## APS of each option", "", "| option | robots | points | APS (95%) |", "|---|---:|---:|---:|"]
    for name, n, s, se in options:
        o.append("| %s | %d | %+.1f | %s |" % (name, n, s, aps(s, se)))
    if a.stage1 or fates:
        base = [(x[1], x[2], x[3]) for x in options if x[0] == "per-robot lines only"]
        rows = base + fates
        s, se, n = sum(r[1] for r in rows), math.sqrt(sum(r[2] ** 2 for r in rows)), sum(r[0] for r in rows)
        o.append("| **everything the rule switches on** | %d | %+.1f | %s |" % (n, s, aps(s, se)))
    text = "\n".join(o) + "\n"
    if a.out:
        with open(a.out, "w", encoding="utf-8") as f:
            f.write(text)
    print(text, end="")
    return 0


if __name__ == "__main__":
    sys.exit(main())
