#!/usr/bin/env python3
"""BENCH-671: the card pc-wall-group: the check that its group line lands only where meant, and the group read.

    wall_group.py check PANEL LINES [--root ..]
        stops unless every panel robot plays no line, group or mover on master (no mov.engine=2, no mov.search, and no
        settings at all) and its line resolves to the line alone, with every other robot unchanged.
    wall_group.py read ARMS --out FILE.md [--arm wg] [--host HOST.md ...]
        the rule fixed in plans/pc-wall-group.queue (GROUP_RULE below).
Standard library only.
"""
import argparse
import math
import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent))
import aps_split  # noqa: E402
import own_tables_cfg  # noqa: E402
from dodge_read import BATTLE_SD, interval, leads, load, skips  # noqa: E402
from verdict import norm, rejected  # noqa: E402

ARM = "wg"
PAIRINGS = 1219  # census-live-31dec.txt, as pc-wall-rule counts it
NEED = 14        # finished battles in each arm of each robot (of 16)
MAX_SKIPS = 60.0
BEHIND = -1.5    # share points, behind BOTH controls on the mean
GROUP_RULE = (
    "GROUP READ: the mean share lead of the arm over the robots (none the host check rejected) has its 95%% low end above zero "
    "against master AND against the A/A copy, and the copy sits inside its band against master. PASSED: the line goes in as a group "
    "(a later PR) for every robot except those left out. MISSED: nothing goes in and the class is closed. A robot is LEFT OUT when its "
    "mean lead is %.1f or more behind BOTH master and the copy AND it is behind on at least three quarters of its seeds against each, "
    "when its arm skips %d or more turns a battle, or when the host check rejected it. "
    "CREDIT: the group mean over all pooled robots x the number kept / %d APS." % (-BEHIND, MAX_SKIPS, PAIRINGS))


def panel(path):
    return [l.strip().split(" | ")[0] for l in open(path, encoding="utf-8") if l.strip() and not l.startswith("#")]


def check(names, lines, table_src, groups_src):
    """Raises ValueError listing every robot that does not fit."""
    _, before = own_tables_cfg.table(table_src, groups_src)
    _, after = own_tables_cfg.table(table_src, groups_src, lines)
    bad, add = [], {}
    for l in lines:
        settings, name = l.split(" ", 1)
        add[aps_split.bare(name)] = own_tables_cfg.parse(settings)
    mine = {aps_split.bare(n) for n in names}
    for n in sorted(mine - set(add)):
        bad.append("%s: no line" % n)
    for n in sorted(set(add) - mine):
        bad.append("%s: a line but not on the panel" % n)
    for n in sorted(mine & set(add)):
        d = before.get(n, {})
        # a setting master already plays at the line's own value (gun.span=3 on the three that fired TripHammer) changes nothing
        if any(add[n].get(k) != v for k, v in d.items()):
            bad.append("%s: master already plays '%s'" % (n, own_tables_cfg.unparse(d)))
        elif after.get(n, {}) != add[n]:
            bad.append("%s: the arm plays '%s'" % (n, own_tables_cfg.unparse(after.get(n, {}))))
    for b in sorted((set(before) | set(after)) - mine):
        if after.get(b, {}) != before.get(b, {}):
            bad.append("%s: changed though off the panel" % b)
    if bad:
        raise ValueError("the wall-group arm does not resolve as meant:\n  " + "\n  ".join(bad))


SEEDS = 16
BEHIND_SEEDS = 12   # three quarters of the 16 scheduled seeds, whatever number of pairs finished


def share_behind(table, arm, base, seeds=SEEDS):
    return sum(1 for x in leads(table, arm, base) if x < 0) >= BEHIND_SEEDS * seeds / SEEDS


def decide(table, hosts=(), arm=ARM, need=None, planned=SEEDS):
    need = NEED * planned // SEEDS if need is None else need
    short = ["%s (%s %d)" % (n, a, len(table[n].get(a, {}))) for n in sorted(table) for a in ("c", "aa", arm) if len(table[n].get(a, {})) < need]
    if short:
        raise ValueError("under %d finished battles in an arm: %s" % (need, ", ".join(short)))
    bad = set()
    for h in hosts:
        bad |= {r for r, a in rejected(h) if a == arm}
    names = [n for n in sorted(table) if len(leads(table[n], arm, None)) >= 2]
    pool = [n for n in names if norm(n) not in bad]
    if not pool:
        raise ValueError("the host check rejected every robot: the group cannot be read; no group goes in and nothing is credited")
    mean = lambda v: sum(v) / len(v)  # noqa: E731
    rows = {k: interval([mean(leads(table[n], arm, b)) for n in pool]) for k, b in (("master", "c"), ("copy", "aa"), ("mean of both", None))}
    cp = mean([mean(leads(table[n], "aa", "c")) for n in pool])
    seeds = mean([len(leads(table[n], "aa", "c")) for n in pool])
    band = 2.58 * BATTLE_SD * math.sqrt(2 / seeds) / math.sqrt(len(pool))
    passed = rows["master"][1] > 0 and rows["copy"][1] > 0 and abs(cp) <= band
    per = []
    for n in names:
        c, x = mean(leads(table[n], arm, "c")), mean(leads(table[n], arm, "aa"))
        sk = skips(table[n], arm)
        why = []
        if norm(n) in bad:
            why.append("host")
        if sk >= MAX_SKIPS:
            why.append("skips")
        if c <= BEHIND and x <= BEHIND and share_behind(table[n], arm, "c", planned) and share_behind(table[n], arm, "aa", planned):
            why.append("behind")
        per.append((n, c, x, sk, why))
    return passed, pool, rows, cp, band, per


def report(passed, pool, rows, cp, band, per):
    kept = [p for p in per if not p[4]]
    m = rows["mean of both"]
    t = "%s\n\nGROUP READ over %d robots: **%s** (copy v master %+.2f, band +-%.2f)\n\n" % (GROUP_RULE, len(pool), "PASSED" if passed else "MISSED", cp, band)
    t += "| against | lead | low | high |\n|---|---|---|---|\n" + "".join("| %s | %+.2f | %+.2f | %+.2f |\n" % ((k,) + v[:3]) for k, v in rows.items())
    t += "\n| robot | v master | v copy | skips a battle | left out |\n|---|---|---|---|---|\n"
    for n, c, x, sk, why in per:
        t += "| %s | %+.2f | %+.2f | %.1f | %s |\n" % (n, c, x, sk, ", ".join(why) or "no")
    t += "\n%d of %d robots kept%s.\n" % (len(kept), len(per), "" if passed else " (the group missed: none goes in)")
    n = len(kept) if passed else 0
    t += "\nCREDIT: the group mean over all %d pooled robots x %d kept / %d = %+.3f APS (%+.3f to %+.3f).\n" % (
        len(pool), n, PAIRINGS, m[0] * n / PAIRINGS, m[1] * n / PAIRINGS, m[2] * n / PAIRINGS)
    return t


def main(argv=None):
    ap = argparse.ArgumentParser(description=__doc__, formatter_class=argparse.RawDescriptionHelpFormatter)
    sub = ap.add_subparsers(dest="cmd", required=True)
    p = sub.add_parser("check")
    p.add_argument("panel"), p.add_argument("lines"), p.add_argument("--root", default="..")
    p = sub.add_parser("read")
    p.add_argument("arms"), p.add_argument("--out", required=True), p.add_argument("--arm", default=ARM)
    p.add_argument("--host", action="append", default=[])
    p.add_argument("--seeds", type=int, default=SEEDS, help="seeds the card planned; the count rules scale with it")
    a = ap.parse_args(argv)
    if a.cmd == "check":
        root = Path(a.root)
        lines = [l.strip() for l in open(a.lines, encoding="utf-8") if l.strip() and not l.startswith("#")]
        try:
            check(panel(a.panel), lines, (root / aps_split.TABLE).read_text(), (root / aps_split.GROUPS).read_text())
        except ValueError as e:
            sys.exit(str(e))
        print("%d robots, each on its line alone" % len(lines))
        return 0
    try:
        text = report(*decide(load(a.arms), [Path(h).read_text() for h in a.host], a.arm, planned=a.seeds))
    except ValueError as e:
        sys.exit(str(e))
    Path(a.out).write_text(text, encoding="utf-8")
    print(text)
    return 0


if __name__ == "__main__":
    sys.exit(main())
