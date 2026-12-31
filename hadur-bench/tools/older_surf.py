#!/usr/bin/env python3
"""BENCH-670: the card pc-older-surf: the check that its line lands only where meant, and the pooled share lead.

    older_surf.py check PANEL LINES [--root ..]
        stops unless every panel robot, on master, plays the older surf (no mov.engine=2, no mov.search) and its line
        (LINES, merged key by key over its master settings) resolves to those settings plus the line, with every other
        robot unchanged.
    older_surf.py read ARMS --out FILE.md [--arm os] [--host HOST.md ...]
        the rule fixed in plans/pc-older-surf.queue: the group read, then who is banked (see GROUP_RULE below).
    older_surf.py pooled ARMS --out FILE.md [--arm os]
        the mean share lead of the arm over the robots, v master, v its A/A copy and v their mean, each with its 95%
        interval over robots. Information only: it banks nothing.
Standard library only.
"""
import argparse
import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent))
import aps_split  # noqa: E402
import own_tables_cfg  # noqa: E402
from dodge_read import interval, leads, load, skips  # noqa: E402
from verdict import norm, rejected  # noqa: E402

PAIRINGS = 1219  # census-live-31dec.txt, as pc-wall-rule counts it
NEED = 22  # finished battles in each arm of each robot, as the queue's count rule
MAX_SKIPS = 60.0  # a battle: a robot at or over it is never banked
ARM = "os"
GROUP_RULE = (
    "GROUP READ: the mean share lead over all the robots (those the host check did not reject) has its 95% low end above zero "
    "against master AND against the A/A copy. PASSED: every robot whose own mean lead is above zero against both and whose arm "
    "skips under 60 turns a battle is banked. MISSED: only a robot whose own 95% low end is above zero against both, and skips under 60, is banked. "
    "A robot over the skip limit, or one the host check rejected, is never banked. "
    "CREDIT: the group mean over all pooled robots x the banked count / 1,219 APS.")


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
        if d.get("mov.engine") == "2" or "mov.search" in d:
            bad.append("%s: master already plays '%s'" % (n, own_tables_cfg.unparse(d)))
        elif after.get(n, {}) != {**d, **add[n]}:
            bad.append("%s: the arm plays '%s'" % (n, own_tables_cfg.unparse(after.get(n, {}))))
    for b in sorted((set(before) | set(after)) - mine):
        if after.get(b, {}) != before.get(b, {}):
            bad.append("%s: changed though off the panel" % b)
    if bad:
        raise ValueError("the older-surf arm does not resolve as meant:\n  " + "\n  ".join(bad))


def pooled(table, arm):
    use = [n for n in sorted(table) if len(leads(table[n], arm, None)) >= 2]
    if len(use) < 2:
        raise ValueError("under two robots to pool")
    mean = lambda v: sum(v) / len(v)  # noqa: E731
    rows = {k: interval([mean(leads(table[n], arm, b)) for n in use])
            for k, b in (("master", "c"), ("copy", "aa"), ("mean of both", None))}
    return use, rows


def decide(table, hosts=(), arm=ARM, need=NEED):
    short = ["%s (%s %d)" % (n, a, len(table[n].get(a, {}))) for n in sorted(table) for a in ("c", "aa", arm) if len(table[n].get(a, {})) < need]
    if short:
        raise ValueError("under %d finished battles in an arm: %s" % (need, ", ".join(short)))
    bad = set()
    for h in hosts:
        bad |= {r for r, a in rejected(h) if a == arm}
    names = [n for n in sorted(table) if len(leads(table[n], arm, None)) >= 2]
    pool = [n for n in names if norm(n) not in bad]
    use, rows = pooled({n: table[n] for n in pool}, arm)
    passed = rows["master"][1] > 0 and rows["copy"][1] > 0
    per = []
    for n in names:
        c, x = interval(leads(table[n], arm, "c")), interval(leads(table[n], arm, "aa"))
        sk = skips(table[n], arm)
        ok = norm(n) not in bad and sk < MAX_SKIPS
        lead = c[0] > 0 and x[0] > 0
        alone = c[1] > 0 and x[1] > 0
        per.append((n, c, x, sk, ok and (lead if passed else alone), alone, norm(n) in bad))
    return passed, use, rows, per, sorted(bad)


def report(passed, use, rows, per, bad):
    t = "%s\n\nGROUP READ over %d robots: **%s**\n\n| against | lead | low | high |\n|---|---|---|---|\n" % (GROUP_RULE, len(use), "PASSED" if passed else "MISSED")
    t += "".join("| %s | %+.2f | %+.2f | %+.2f |\n" % ((k,) + v[:3]) for k, v in rows.items())
    t += "\n| robot | v master | v copy | skips a battle | alone | banked |\n|---|---|---|---|---|---|\n"
    for n, c, x, sk, banked, alone, rej in per:
        t += "| %s | %+.2f (%+.2f..%+.2f) | %+.2f (%+.2f..%+.2f) | %.1f | %s | %s |\n" % (
            n, c[0], c[1], c[2], x[0], x[1], x[2], sk, "yes" if alone else "no", "NOT COUNTED (host)" if rej else "BANK" if banked else "no")
    n = sum(1 for p in per if p[4])
    m = rows["mean of both"]
    t += "\n%d of %d robots banked.\n" % (n, len(per))
    t += ("\nCREDIT: the group mean over all %d pooled robots (dropped ones stay in as a cost) x the banked count / %d = %+.3f APS (%+.3f to %+.3f). "
          "Not the banked robots' own mean, which the pick biases upward.\n" % (len(use), PAIRINGS, m[0] * n / PAIRINGS, m[1] * n / PAIRINGS, m[2] * n / PAIRINGS))
    return t


def main(argv=None):
    ap = argparse.ArgumentParser(description=__doc__, formatter_class=argparse.RawDescriptionHelpFormatter)
    sub = ap.add_subparsers(dest="cmd", required=True)
    p = sub.add_parser("check")
    p.add_argument("panel"), p.add_argument("lines"), p.add_argument("--root", default="..")
    p = sub.add_parser("read")
    p.add_argument("arms"), p.add_argument("--out", required=True), p.add_argument("--arm", default=ARM)
    p.add_argument("--host", action="append", default=[])
    p = sub.add_parser("pooled")
    p.add_argument("arms"), p.add_argument("--out", required=True), p.add_argument("--arm", default="os")
    a = ap.parse_args(argv)
    if a.cmd == "check":
        root = Path(a.root)
        lines = [l.strip() for l in open(a.lines, encoding="utf-8") if l.strip() and not l.startswith("#")]
        try:
            check(panel(a.panel), lines, (root / aps_split.TABLE).read_text(), (root / aps_split.GROUPS).read_text())
        except ValueError as e:
            sys.exit(str(e))
        print("%d robots, each on master's settings plus its line" % len(lines))
        return 0
    if a.cmd == "read":
        try:
            text = report(*decide(load(a.arms), [Path(h).read_text() for h in a.host], a.arm))
        except ValueError as e:
            sys.exit(str(e))
        Path(a.out).write_text(text, encoding="utf-8")
        print(text)
        return 0
    use, rows = pooled(load(a.arms), a.arm)
    text = ("Pooled share lead of %s over %d robots (share points; mean over robots, 95%% interval over robots). "
            "Information only: it banks nothing.\n\n| against | lead | low | high |\n|---|---|---|---|\n" % (a.arm, len(use)))
    text += "".join("| %s | %+.2f | %+.2f | %+.2f |\n" % ((k,) + v[:3]) for k, v in rows.items())
    Path(a.out).write_text(text, encoding="utf-8")
    print(text)
    return 0


if __name__ == "__main__":
    sys.exit(main())
