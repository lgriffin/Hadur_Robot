#!/usr/bin/env python3
"""BENCH-689: the day's panel and lines of pc-ram-aims, the near drive with a charger's close shots priced by its plain aims.

Usage: near_lines.py PANEL --out-panel FILE --out-lines FILE [--root ROOT] [--min 18].

Each robot gets its whole resolved line as of this checkout with the keys of NEAR laid over it, because a line of its own takes a
robot off its group's line; `check` then proves that nothing but those keys differs. A robot that plays the wall glide, or has the
new price already, is dropped. Under --min robots left the tool exits 1. Standard library only.
"""
import argparse
import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent))
import aps_split  # noqa: E402
import own_tables_cfg  # noqa: E402

NEAR = {"mov.engine": "2", "mov.heat-wave": "4", "mov.shape": "1", "mov.shape-far": "560", "gun.span": "3", "mov.bank": "1",
        "mov.ram-near": "120", "mov.ram-aims": "1"}


def choose(rows, resolved):
    """(rows kept, [(name, why dropped)])."""
    keep, out = [], []
    for l in rows:
        name = l.split(" | ")[0].strip()
        d = resolved.get(aps_split.bare(name), {})
        if d.get("mov.glide", "0") != "0":
            out.append((name, "plays the wall glide"))
        elif d.get("mov.ram-aims", "0") != "0":
            out.append((name, "has the new price already"))
        else:
            keep.append(l)
    return keep, out


def lines(names, resolved):
    return [",".join(k + "=" + v for k, v in {**resolved.get(aps_split.bare(n), {}), **NEAR}.items()) + " " + n for n in names]


def check(names, new, table_src, group_src):
    """Raises ValueError unless each panel robot plays master's settings with NEAR over them and no other robot changes."""
    _, before = own_tables_cfg.table(table_src, group_src)
    _, after = own_tables_cfg.table(table_src, group_src, new)
    mine = {aps_split.bare(n) for n in names}
    bad = [b for b in sorted(set(before) | set(after))
           if after.get(b, {}) != {**before.get(b, {}), **(NEAR if b in mine else {})}]
    if bad:
        raise ValueError("more than the near drive differs on: " + ", ".join(bad))


def main():
    ap = argparse.ArgumentParser()
    ap.add_argument("panel")
    ap.add_argument("--out-panel", required=True)
    ap.add_argument("--out-lines", required=True)
    ap.add_argument("--root", default=str(Path(__file__).resolve().parent.parent.parent))
    ap.add_argument("--min", type=int, default=18)
    a = ap.parse_args()
    root = Path(a.root)
    tsrc, gsrc = (root / aps_split.TABLE).read_text(), (root / aps_split.GROUPS).read_text()
    _, resolved = own_tables_cfg.table(tsrc, gsrc)
    rows = [l.rstrip("\n") for l in open(a.panel) if l.strip() and not l.startswith("#")]
    keep, out = choose(rows, resolved)
    for n, why in out:
        print("dropped, %s: %s" % (why, n))
    print("%d of %d robots play" % (len(keep), len(rows)))
    if len(keep) < a.min:
        print("under %d robots left: the card stops" % a.min)
        return 1
    names = [l.split(" | ")[0].strip() for l in keep]
    new = lines(names, resolved)
    check(names, new, tsrc, gsrc)
    for n in names:
        b = resolved.get(aps_split.bare(n), {})
        print("%s: %s" % (n, ", ".join("%s %s to %s" % (k, b.get(k, "unset"), v) for k, v in NEAR.items() if b.get(k) != v)))
    Path(a.out_panel).write_text("\n".join(keep) + "\n")
    Path(a.out_lines).write_text("\n".join(new) + "\n")
    return 0


if __name__ == "__main__":
    sys.exit(main())
