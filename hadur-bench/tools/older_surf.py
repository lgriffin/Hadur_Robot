#!/usr/bin/env python3
"""BENCH-670: the card pc-older-surf: the check that its line lands only where meant, and the pooled share lead.

    older_surf.py check PANEL LINES [--root ..]
        stops unless every panel robot, on master, plays the older surf (no mov.engine=2, no mov.search) and its line
        (LINES, merged key by key over its master settings) resolves to those settings plus the line, with every other
        robot unchanged.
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
from dodge_read import interval, leads, load  # noqa: E402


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


def main(argv=None):
    ap = argparse.ArgumentParser(description=__doc__, formatter_class=argparse.RawDescriptionHelpFormatter)
    sub = ap.add_subparsers(dest="cmd", required=True)
    p = sub.add_parser("check")
    p.add_argument("panel"), p.add_argument("lines"), p.add_argument("--root", default="..")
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
    use, rows = pooled(load(a.arms), a.arm)
    text = ("Pooled share lead of %s over %d robots (share points; mean over robots, 95%% interval over robots). "
            "Information only: it banks nothing.\n\n| against | lead | low | high |\n|---|---|---|---|\n" % (a.arm, len(use)))
    text += "".join("| %s | %+.2f | %+.2f | %+.2f |\n" % ((k,) + v[:3]) for k, v in rows.items())
    Path(a.out).write_text(text, encoding="utf-8")
    print(text)
    return 0


if __name__ == "__main__":
    sys.exit(main())
