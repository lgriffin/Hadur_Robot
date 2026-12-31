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
BASE_APS = 94.75
BATTLE_SD = 4.0  # the --battle-sd both cards give multiarm.py for the copy check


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


def total(parts):
    """Sum of gains and its standard error. A part is (gain, variance, {panel prior: weight}); parts that lean on the
    same panel mean move together, so their weights are added before that mean's own error counts."""
    lean = defaultdict(float)
    for _, _, w in parts:
        for pri, k in w.items():
            lean[pri] += k
    return sum(p[0] for p in parts), math.sqrt(sum(p[1] for p in parts) + sum(k * k * pri[2] for pri, k in lean.items()))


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
    return bool(line) and "mov.engine=1" in line and "mov.bank=1" in line and ("gun.span=1" in line or "gun.span=3" in line)


def hold(arms, arm):
    """The bank test of the card's stage 2: v master and v copy, mean and low end, with the skips."""
    c, x = leads(arms, arm, "c"), leads(arms, arm, "aa")
    ic, ix = interval(c), interval(x)
    return ic, ix, skips(arms, arm), ic[1] > 0 and ix[1] > 0 and skips(arms, arm) <= MAX_SKIPS


def loses(arms, arm):
    c, x = leads(arms, arm, "c"), leads(arms, arm, "aa")
    return len(c) > 1 and len(x) > 1 and interval(c)[2] < 0 and interval(x)[2] < 0


def beats_pair(new, pair):
    """The new line's stage-2 leads less the pair's, two separate runs: mean and Welch's 95% low end."""
    a, b = st.variance(new) / len(new), st.variance(pair) / len(pair)
    m = sum(new) / len(new) - sum(pair) / len(pair)
    if a + b <= 0:
        return m, m
    df = (a + b) ** 2 / (a * a / (len(new) - 1) + b * b / (len(pair) - 1))
    return m, m - tcrit(max(1, int(df)), "0.95") * math.sqrt(a + b)


def copy_level(table):
    """The card's own copy check over its whole panel: (copy less master, 1% band), as multiarm.py --require-aa."""
    d = [leads(a, "aa", "c") for a in table.values()]
    d = [v for v in d if v]
    seeds = sum(len(v) for v in d) / len(d)
    return sum(sum(v) / len(v) for v in d) / len(d), 2.58 * BATTLE_SD * math.sqrt(2 / seeds) / math.sqrt(len(d))


def check(table, arm, least, what):
    """Stops unless every robot has at least `least` seeds with master, copy and the arm all finished."""
    short = ["%s %d" % (r, len(leads(a, arm, None))) for r, a in sorted(table.items()) if len(leads(a, arm, None)) < least]
    if short or not table:
        sys.exit("dodge_read: %s, arm %s: under %d full seeds on %s" % (what, arm, least, "; ".join(short) or "every robot"))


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
    aa = copy_level(table)
    level = abs(aa[0]) <= aa[1]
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
    d, e = s / PAIRINGS, 1.96 * se / PAIRINGS
    return "%+.3f (%+.3f to %+.3f) | %.2f" % (d, d - e, d + e, BASE_APS + d)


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
    p.add_argument("--least1", type=int, default=2, help="fewest full seeds a robot needs in stage 1 (of 4)")
    p.add_argument("--least2", type=int, default=18, help="the same for stage 2; the queue asks 22 of 24 of each arm")
    p.add_argument("--least-wide", type=int, default=5, help="the same for the wide card; the queue asks 7 of 8 of each arm")
    p.add_argument("--out")
    a = p.parse_args(argv)
    own = own_lines(a.configs)
    groups = group_members(a.groups) if a.stage1 or a.wide else {}
    o = ["# Reading of the new mover's PC cards", "", "Rule: docs/bench/reading-pc-dodge.md. Shares in points; APS = points / %d." % PAIRINGS, ""]
    pair = {}
    if a.pair_stage1 and a.pair_stage2:
        p2 = load(a.pair_stage2)
        check(p2, a.pair_arm, a.least2, "pair stage 2")
        got, ppri = two_stage(load(a.pair_stage1), p2, a.pair_arm)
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
            check(s1, arm, a.least1, "stage 1")
            s2 = load(path)
            check(s2, arm, a.least2, "stage 2")
            res, pri = two_stage(s1, s2, arm)
            second[arm] = {r: v[2] for r, v in res.items()}
            tested += len(res)
            for r, ((vc, vx, sk, ok), cell, e2) in sorted(res.items(), key=lambda t: -t[1][1][0]):
                gain, word = cell[0], "HOLD" if ok else "no"
                part = (cell[0], cell[1], {pri: cell[2]})
                if ok and is_pair(own.get(bare(r))):
                    if r not in pair:
                        ok, word = False, "keeps the pair (its card not given)"
                    else:
                        d, low = beats_pair(leads(s2[r], arm, None), leads(p2[r], a.pair_arm, None))
                        ok = low > 0
                        pc = pair[r][1]
                        gain -= pc[0]
                        part = (gain, cell[1] + pc[1], {pri: cell[2], ppri: -pc[2]})
                        word = "%s the pair, by %+.2f (low %+.2f)" % ("HOLD, beats" if ok else "keeps", d, low)
                if ok:
                    held[r] = part
                o.append("| %s | %s | %+.2f (low %+.2f) | %+.2f (low %+.2f) | %.0f | %+.2f | %s |"
                         % (r, arm, vc[0], vc[1], vx[0], vx[1], sk, gain, word))
        o += ["", "%d of %d robots get a line (at most %.1f expected by luck)." % (len(held), tested, 0.025 * tested), ""]
        options.append(("per-robot lines only", list(held.values())))
    fates = []
    for path, arm, name in ((a.stage1, a.group_arm, a.group), (a.wide, a.wide_arm, a.wide_group)):
        if not path:
            continue
        if name not in groups:
            sys.exit("dodge_read: no group %s in %s" % (name, a.groups))
        table = load(path)
        check(table, arm, a.least1 if path == a.stage1 else a.least_wide, name)
        g = read_group(table, arm, groups[name], set(own) | {bare(r) for r in held}, second.get(arm))
        o += ["## Group %s" % name, ""]
        if g is None:
            o += ["No read: under two members with battles.", ""]
            continue
        o += ["**%s.** %d members with no line of their own were played." % ("GOES ON" if g["on"] else "STAYS OFF", g["n"]), "",
              "- v master %s; v copy %s; v their mean %s" % (fmt(g["vc"]), fmt(g["vx"]), fmt(g["vb"])),
              "- copy v master over the whole panel %+.2f, band %.2f: %s" % (*g["aa"], "level" if g["level"] else "OUT OF BAND, no read"),
              "- true gains across the panel: mean %+.2f, spread %.2f" % (g["prior"][0], math.sqrt(g["prior"][1])),
              "- left out: %s" % ("; ".join("%s (%s)" % x for x in g["out"]) or "none"),
              "- members never played on the card, counted at the panel mean: %d" % len(g["unseen"]), ""]
        parts = [(c[0], c[1], {g["prior"]: c[2]}) for c in g["stay"].values()]
        parts += [(g["prior"][0], g["prior"][1], {g["prior"]: 1.0})] * len(g["unseen"])
        options.append(("the lines and group %s%s" % (name, "" if g["on"] else " (rule says off)"), list(held.values()) + parts))
        if g["on"]:
            fates += parts
    options.append(("**everything the rule switches on**", list(held.values()) + fates))
    o += ["## APS of each option", "", "| option | robots | points | APS gained (95%) | on 94.75 |", "|---|---:|---:|---:|---:|"]
    for name, parts in options:
        s, se = total(parts)
        o.append("| %s | %d | %+.1f | %s |" % (name, len(parts), s, aps(s, se)))
    text = "\n".join(o) + "\n"
    if a.out:
        with open(a.out, "w", encoding="utf-8") as f:
            f.write(text)
    print(text, end="")
    return 0


if __name__ == "__main__":
    sys.exit(main())
