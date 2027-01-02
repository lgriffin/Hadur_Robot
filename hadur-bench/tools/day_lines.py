#!/usr/bin/env python3
"""BENCH-690: the day's panel and lines of a card whose arm lays a few settings over each robot's line as master has it that day.

Usage: day_lines.py PANEL KEYS --out-panel FILE --out-lines FILE [--root ROOT] [--min-group 12].

PANEL rows are `name | role | jar`, KEYS rows are `settings name`, one for each panel robot. Each robot gets its whole resolved line
as of this checkout with its settings laid over it, because a line of its own takes a robot off its group's line; `check` then proves
that nothing but those settings differs and that no other robot changes. A robot that master already plays on its settings is dropped;
so is a robot of the group read (role `pass`) that has moved to the path mover, where the older guns were not picked. Under
--min-group robots left in the group the tool exits 1. Standard library only.
"""
import argparse
import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent))
import aps_split  # noqa: E402
import own_tables_cfg  # noqa: E402

GROUP = "pass"


def rows(path):
    return [l.strip() for l in open(path, encoding="utf-8") if l.strip() and not l.startswith("#")]


def keys_of(key_rows):
    return {l.split(" ", 1)[1]: own_tables_cfg.parse(l.split(" ", 1)[0]) for l in key_rows}


def choose(panel, keys, resolved):
    """(rows kept, [(name, why dropped)]). Raises ValueError when the panel and the settings name different robots."""
    names = [l.split(" | ")[0] for l in panel]
    if sorted(names) != sorted(keys):
        raise ValueError("panel and settings differ on: " + ", ".join(sorted(set(names) ^ set(keys))))
    keep, out = [], []
    for l in panel:
        name, role = l.split(" | ")[:2]
        d = resolved.get(aps_split.bare(name), {})
        if all(d.get(k) == v for k, v in keys[name].items()):
            out.append((name, "master plays these settings already"))
        elif role == GROUP and d.get("mov.engine") == "2":
            out.append((name, "on the path mover now"))
        else:
            keep.append(l)
    return keep, out


def lines(names, keys, resolved):
    return [",".join(k + "=" + v for k, v in {**resolved.get(aps_split.bare(n), {}), **keys[n]}.items()) + " " + n for n in names]


def check(names, keys, new, table_src, group_src):
    """Raises ValueError unless each panel robot plays master's settings with its own over them and no other robot changes."""
    _, before = own_tables_cfg.table(table_src, group_src)
    _, after = own_tables_cfg.table(table_src, group_src, new)
    mine = {aps_split.bare(n): keys[n] for n in names}
    bad = [b for b in sorted(set(before) | set(after)) if after.get(b, {}) != {**before.get(b, {}), **mine.get(b, {})}]
    if bad:
        raise ValueError("more than the card's settings differs on: " + ", ".join(bad))


def main(argv=None):
    ap = argparse.ArgumentParser()
    ap.add_argument("panel")
    ap.add_argument("keys")
    ap.add_argument("--out-panel", required=True)
    ap.add_argument("--out-lines", required=True)
    ap.add_argument("--root", default=str(Path(__file__).resolve().parent.parent.parent))
    ap.add_argument("--min-group", type=int, default=12)
    a = ap.parse_args(argv)
    root = Path(a.root)
    tsrc, gsrc = (root / aps_split.TABLE).read_text(), (root / aps_split.GROUPS).read_text()
    _, resolved = own_tables_cfg.table(tsrc, gsrc)
    panel, keys = rows(a.panel), keys_of(rows(a.keys))
    keep, out = choose(panel, keys, resolved)
    for n, why in out:
        print("dropped, %s: %s" % (why, n))
    group = sum(1 for l in keep if l.split(" | ")[1] == GROUP)
    print("%d of %d robots play, %d in the group" % (len(keep), len(panel), group))
    if group < a.min_group:
        print("under %d robots left in the group: the card stops" % a.min_group)
        return 1
    names = [l.split(" | ")[0] for l in keep]
    new = lines(names, keys, resolved)
    check(names, keys, new, tsrc, gsrc)
    for n in names:
        b = resolved.get(aps_split.bare(n), {})
        print("%s: %s" % (n, ", ".join("%s %s to %s" % (k, b.get(k, "unset"), v) for k, v in keys[n].items() if b.get(k) != v)))
    Path(a.out_panel).write_text("\n".join(keep) + "\n")
    Path(a.out_lines).write_text("\n".join(new) + "\n")
    return 0


if __name__ == "__main__":
    sys.exit(main())
