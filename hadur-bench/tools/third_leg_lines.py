#!/usr/bin/env python3
"""BENCH-682: one config line a robot for the third-leg arm: the robot's whole line on master as of this checkout, plus `mov.third=1`.

Usage: third_leg_lines.py PANEL OUT [ROOT]. A line of its own takes a robot off its group's line, so the whole resolved line is carried
(group and own lines, merged the way the robot builds them). Stops when a panel robot has no path-mover line (`mov.engine=2`): the
third leg would be inert there. Standard library only.
"""
import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent))
import aps_split  # noqa: E402
import own_tables_cfg  # noqa: E402


def lines(panel_rows, root):
    tsrc = (root / aps_split.TABLE).read_text()
    gsrc = (root / aps_split.GROUPS).read_text()
    _, resolved = own_tables_cfg.table(tsrc, gsrc)
    out = []
    for name in panel_rows:
        d = dict(resolved.get(aps_split.bare(name), {}))
        if d.get("mov.engine") != "2":
            raise SystemExit("no path-mover line on master for " + name + ": the third leg would do nothing")
        d["mov.third"] = "1"
        out.append(",".join(k + "=" + v for k, v in d.items()) + " " + name)
    return out


def main():
    a = sys.argv[1:]
    if len(a) not in (2, 3):
        print(__doc__, file=sys.stderr)
        return 2
    root = Path(a[2]) if len(a) == 3 else Path(__file__).resolve().parent.parent.parent
    names = [l.split(" | ")[0].strip() for l in open(a[0]) if l.strip() and not l.startswith("#")]
    Path(a[1]).write_text("\n".join(lines(names, root)) + "\n")
    print("%s: %d lines" % (a[1], len(names)))
    return 0


if __name__ == "__main__":
    sys.exit(main())
