#!/usr/bin/env python3
"""BENCH-669: the wall rule (mov.search=1, ORBIT-4) card pc-wall-rule: its arm, its second stage and its verdict.

    wall_rule.py cfg PANEL OUT_CFG [--root ..]
        one cfglist line a robot: the settings master gives it (own lines or its group's) with mov.search=1 added.
        Stops when a robot is not on the path mover with the orbit shape, already has the rule, or does not
        resolve to its master settings plus the rule.
    wall_rule.py pick ARMS PANEL OUT_SET [--n 16]
        the N robots that look worst for the rule in stage 1, for 24 fresh seeds.
    wall_rule.py read ARMS PANEL --stage2 ARMS2 --host HOST.md [--host HOST2.md] --out FILE.md
        the rule fixed in plans/pc-wall-rule.queue: on for every path-mover robot, on for the robots under 90 only,
        or off, and the robots left out.

PANEL rows are `name | role | jar` with role strong, picked (the rule was chosen on it: read apart) or ordinary.
Standard library only.
"""
import argparse
import math
import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent))
import aps_split  # noqa: E402
import own_tables_cfg  # noqa: E402
from dodge_read import BATTLE_SD, estimates, interval, leads, load, skips  # noqa: E402
from verdict import norm, rejected  # noqa: E402

ARM = "wr"
PAIRINGS = 1219       # census-live-31dec.txt, as pc-aps-check9 counts it
KEY = "mov.search"
NEED = {"mov.engine": "2", "mov.shape": "1"}
MAX_SKIPS = 60.0       # a battle, any robot
MAX_EXTRA_SKIPS = 10.0  # a battle over master, mean of the strong robots
ORDINARY_FLOOR = -0.3  # share points, mean of the ordinary robots
OUT_AT = -0.5          # share points on 24 fresh seeds
FIELD = {"strong": 101, "ordinary": 165}  # path-mover robots on master under 90 share, and at 90 or more


def panel(path):
    rows = [l.strip().split(" | ") for l in open(path, encoding="utf-8") if l.strip() and not l.startswith("#")]
    return [(r[0], r[1], r[2]) for r in rows]


def cfg(rows, table_src, groups_src):
    """The cfglist lines; raises ValueError with every robot that does not fit."""
    _, before = own_tables_cfg.table(table_src, groups_src)
    lines, bad = [], []
    for name, _, _ in rows:
        d = before.get(aps_split.bare(name), {})
        if any(d.get(k) != v for k, v in NEED.items()) or KEY in d:
            bad.append("%s: master plays '%s'" % (name, own_tables_cfg.unparse(d)))
            continue
        lines.append("%s %s" % (own_tables_cfg.unparse({**d, KEY: "1"}), name))
    _, after = own_tables_cfg.table(table_src, groups_src, lines)
    mine = {aps_split.bare(n) for n, _, _ in rows}
    for b in sorted(set(before) | set(after)):
        want = {**before.get(b, {}), KEY: "1"} if b in mine else before.get(b, {})
        if after.get(b, {}) != want and not any(x.startswith(b + " ") for x in bad):
            bad.append("%s: the arm plays '%s'" % (b, own_tables_cfg.unparse(after.get(b, {}))))
    if bad:
        raise ValueError("the wall-rule arm does not resolve as meant:\n  " + "\n  ".join(bad))
    return lines


def pick(table, rows, n):
    est = estimates(table, ARM)
    known = [r for r in rows if r[0] in est]
    return sorted(known, key=lambda r: (est[r[0]][0] / math.sqrt(max(est[r[0]][1], 1e-9)), r[0]))[:n]


def pooled(table, names):
    """Mean over robots of the arm's lead over master, over the copy and over both, and of the copy over master."""
    use = [n for n in names if n in table and len(leads(table[n], ARM, None)) >= 2]
    if len(use) < 2:
        raise ValueError("under two robots to pool")
    mean = lambda v: sum(v) / len(v)  # noqa: E731
    out = {k: interval([mean(leads(table[n], ARM, b)) for n in use]) for k, b in (("c", "c"), ("aa", "aa"), ("ref", None))}
    out["copy"] = mean([mean(leads(table[n], "aa", "c")) for n in use])
    seeds = mean([len(leads(table[n], ARM, None)) for n in use])
    out["band"] = 2.58 * BATTLE_SD * math.sqrt(2 / seeds) / math.sqrt(len(use))
    out["skips"] = mean([skips(table[n], ARM) - (skips(table[n], "c") + skips(table[n], "aa")) / 2 for n in use])
    out["n"] = len(use)
    return out


def decide(stage1, stage2, rows, hosts=()):
    bad = set()
    for h in hosts:
        bad |= {r for r, a in rejected(h) if a == ARM}
    role = {k: [n for n, r, _ in rows if r == k and norm(n) not in bad] for k in ("strong", "picked", "ordinary")}
    s, o = pooled(stage1, role["strong"]), pooled(stage1, role["ordinary"])
    s["pass"] = (s["c"][1] > 0 and s["aa"][1] > 0 and abs(s["copy"]) <= s["band"] and s["skips"] <= MAX_EXTRA_SKIPS)
    o["pass"] = o["ref"][0] >= ORDINARY_FLOOR and o["ref"][2] > 0
    second = []
    for n, r, _ in rows:
        if n not in stage2:
            continue
        a = stage2[n]
        c, x, m = (interval(leads(a, ARM, b)) for b in ("c", "aa", None))
        second.append((n, r, c, x, m, c[0] < 0 and x[0] < 0 and m[0] <= OUT_AT))
    out = {n for n, *_, gone in second if gone}
    out |= {n for n, _, _ in rows if n in stage1 and skips(stage1[n], ARM) > MAX_SKIPS}
    verdict = "OFF" if not s["pass"] else "ON FOR EVERY PATH-MOVER ROBOT" if o["pass"] else "ON FOR THE ROBOTS UNDER 90 ONLY"
    return {"strong": s, "ordinary": o, "picked": role["picked"], "second": second, "out": sorted(out),
            "verdict": verdict, "rejected": sorted(bad)}


def rng(i):
    return "%+.2f (%+.2f..%+.2f)" % i[:3]


def report(d, stage1):
    s, o = d["strong"], d["ordinary"]
    t = ["# pc-wall-rule: the wall rule (mov.search=1) on the path mover", "", "**%s.**" % d["verdict"]]
    if d["verdict"] != "OFF":
        t[-1] += " Left out: %s." % (", ".join(d["out"]) or "none")
    t += ["", "Share points, mean over robots, 95% interval over robots, 16 seeds under 90 and 8 at 90 or more.", "",
          "| robots | n | v master | v copy | v both | copy v master (band) | extra skips a battle | |",
          "|---|---:|---:|---:|---:|---:|---:|---|"]
    for k, p in (("strong (under 90)", s), ("ordinary (90 or more)", o)):
        t.append("| %s | %d | %s | %s | %s | %+.2f (%.2f) | %+.1f | %s |" % (
            k, p["n"], rng(p["c"]), rng(p["aa"]), rng(p["ref"]), p["copy"], p["band"], p["skips"], "PASS" if p["pass"] else "FAIL"))
    aps = [(FIELD[k] * p["ref"][0] / PAIRINGS, FIELD[k] * p["ref"][3] / PAIRINGS) for k, p in (("strong", s), ("ordinary", o))]
    t += ["", "APS before any robot is left out: under 90 %+.3f +-%.3f, 90 or more %+.3f +-%.3f." % (
        aps[0][0], 1.96 * aps[0][1], aps[1][0], 1.96 * aps[1][1])]
    if d["rejected"]:
        t += ["", "Not pooled, the opponent skipped more turns with the arm: %s." % ", ".join(d["rejected"])]
    t += ["", "Robots the rule was chosen on, read apart: " + ("; ".join(
        "%s %s" % (n, rng(interval(leads(stage1[n], ARM, None)))) for n in d["picked"] if n in stage1) or "none") + "."]
    t += ["", "## Second stage, 24 fresh seeds alone", "", "| robot | role | v master | v copy | v both | |", "|---|---|---:|---:|---:|---|"]
    t += ["| %s | %s | %s | %s | %s | %s |" % (n, r, rng(c), rng(x), rng(m), "LEFT OUT" if g else "stays")
          for n, r, c, x, m, g in d["second"]]
    return "\n".join(t) + "\n"


def main(argv=None):
    ap = argparse.ArgumentParser()
    sub = ap.add_subparsers(dest="cmd", required=True)
    p = sub.add_parser("cfg")
    p.add_argument("panel"), p.add_argument("out"), p.add_argument("--root", default="..")
    p = sub.add_parser("pick")
    p.add_argument("arms"), p.add_argument("panel"), p.add_argument("out"), p.add_argument("--n", type=int, default=16)
    p = sub.add_parser("read")
    p.add_argument("arms"), p.add_argument("panel"), p.add_argument("--stage2", required=True)
    p.add_argument("--host", action="append", default=[]), p.add_argument("--out", required=True)
    a = ap.parse_args(argv)
    rows = panel(a.panel)
    if a.cmd == "cfg":
        root = Path(a.root)
        try:
            lines = cfg(rows, (root / aps_split.TABLE).read_text(), (root / aps_split.GROUPS).read_text())
        except ValueError as e:
            sys.exit(str(e))
        Path(a.out).write_text("\n".join(lines) + "\n", encoding="utf-8")
        print("%d robots, each on master's settings plus %s=1" % (len(lines), KEY))
    elif a.cmd == "pick":
        got = pick(load(a.arms), rows, a.n)
        Path(a.out).write_text("".join(" | ".join(r) + "\n" for r in got), encoding="utf-8")
        print("second stage: " + ", ".join(r[0] for r in got))
    else:
        one = load(a.arms)
        text = report(decide(one, load(a.stage2), rows, [Path(h).read_text() for h in a.host]), one)
        Path(a.out).write_text(text, encoding="utf-8")
        print(text)


if __name__ == "__main__":
    main()
