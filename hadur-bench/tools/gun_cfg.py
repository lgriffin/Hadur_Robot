#!/usr/bin/env python3
"""BENCH-652: write the config-line file for the forced-gun arm of pc-gun-force-short: each robot of a set gets
`gun.force=N`, N read from the set row's tag (`gun-force-1` main, `-2` anti-surfer, `-3` hybrid).

A set row is `name version | gun-force-N | jar`; build-ablation.sh cfglist merges each line key by key over the robot's
shipped line. Usage: gun_cfg.py SET OUT
"""
import re
import sys


def main(argv=None):
    a = sys.argv[1:] if argv is None else argv
    if len(a) != 2:
        print(__doc__, file=sys.stderr)
        return 2
    panel, out = a
    lines, seen = [], set()
    for l in open(panel):
        if not l.strip() or l.startswith("#"):
            continue
        parts = [p.strip() for p in l.split(" | ")]
        m = re.fullmatch(r"gun-force-([123])", parts[1]) if len(parts) >= 3 else None
        if not m or parts[0] in seen:
            print("bad row or a robot twice: " + l.strip(), file=sys.stderr)
            return 1
        seen.add(parts[0])
        lines.append("gun.force=%s %s" % (m.group(1), parts[0]))
    if not lines:
        print("empty set: " + panel, file=sys.stderr)
        return 1
    with open(out, "w") as f:
        f.write("\n".join(lines) + "\n")
    print("%s: %d lines" % (out, len(lines)))
    return 0


if __name__ == "__main__":
    sys.exit(main())
