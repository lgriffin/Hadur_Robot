#!/usr/bin/env python3
"""BENCH-688: the day's panel and lines of pc-span-class, the span gun in place of the older guns.

Usage: span_class.py PANEL --out-panel FILE --out-lines FILE [--root ROOT] [--min 120].

A robot is dropped when master as of this checkout already fires the span gun on it (`gun.span` above 0), plays the wall glide or
the path mover on it, or has it on the shield list: there the arm would change nothing, or not the gun alone. Under --min robots
left the tool exits 1. The rest get their whole resolved line plus `gun.span=3`, because a line of its own takes a robot off its
group's line; `check` then proves that nothing but the gun differs. Standard library only.
"""
import argparse
import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent))
import aps_split  # noqa: E402
import own_tables_cfg  # noqa: E402

SHIELD = "hadur-robot/src/main/java/hadur117/ShieldListData.java"


def fires_older_gun(d):
    return d.get("gun.span", "0") == "0" and d.get("mov.glide", "0") == "0" and d.get("mov.engine", "0") != "2"


def choose(rows, resolved, shielded):
    """(rows kept, [(name, why dropped)])."""
    keep, out = [], []
    for l in rows:
        name = l.split(" | ")[0].strip()
        if '"%s"' % name in shielded:
            out.append((name, "on the shield list"))
        elif not fires_older_gun(resolved.get(aps_split.bare(name), {})):
            out.append((name, "no longer on the older gun and mover"))
        else:
            keep.append(l)
    return keep, out


def lines(names, resolved):
    out = []
    for n in names:
        d = dict(resolved.get(aps_split.bare(n), {}))
        d["gun.span"] = "3"
        out.append(",".join(k + "=" + v for k, v in d.items()) + " " + n)
    return out


def check(names, new, table_src, group_src):
    """Raises ValueError unless each panel robot's settings change in gun.span alone and no other robot changes."""
    _, before = own_tables_cfg.table(table_src, group_src)
    _, after = own_tables_cfg.table(table_src, group_src, new)
    mine = {aps_split.bare(n) for n in names}
    bad = []
    for b in sorted(set(before) | set(after)):
        want = dict(before.get(b, {}))
        if b in mine:
            want["gun.span"] = "3"
        if after.get(b, {}) != want:
            bad.append(b)
    if bad:
        raise ValueError("more than the gun differs on: " + ", ".join(bad))


def main():
    ap = argparse.ArgumentParser()
    ap.add_argument("panel")
    ap.add_argument("--out-panel", required=True)
    ap.add_argument("--out-lines", required=True)
    ap.add_argument("--root", default=str(Path(__file__).resolve().parent.parent.parent))
    ap.add_argument("--min", type=int, default=120)
    a = ap.parse_args()
    root = Path(a.root)
    tsrc, gsrc = (root / aps_split.TABLE).read_text(), (root / aps_split.GROUPS).read_text()
    _, resolved = own_tables_cfg.table(tsrc, gsrc)
    rows = [l.rstrip("\n") for l in open(a.panel) if l.strip() and not l.startswith("#")]
    keep, out = choose(rows, resolved, (root / SHIELD).read_text())
    for n, why in out:
        print("dropped, %s: %s" % (why, n))
    print("%d of %d robots play" % (len(keep), len(rows)))
    if len(keep) < a.min:
        print("under %d robots left: the card stops" % a.min)
        return 1
    names = [l.split(" | ")[0].strip() for l in keep]
    new = lines(names, resolved)
    check(names, new, tsrc, gsrc)
    Path(a.out_panel).write_text("\n".join(keep) + "\n")
    Path(a.out_lines).write_text("\n".join(new) + "\n")
    return 0


if __name__ == "__main__":
    sys.exit(main())
