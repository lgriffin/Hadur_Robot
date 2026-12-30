#!/usr/bin/env python3
"""BENCH-657: write the config-line file of the `n` arm of pc-restore: each robot of a set gets the settings of its form.

A set row is `name version | restore-FORM | jar`, FORM mover, pair or pairpower. The settings file has one line a form,
`FORM = knob=val,knob=val`. While any setting still holds the word PLACEHOLDER (the rewrite has not named its final
settings) this refuses to write, so the card cannot run on guesses. build-ablation.sh cfglist merges each line key by
key over the robot's shipped line. Usage: restore_cfg.py SET SETTINGS OUT
"""
import re
import sys


def settings(path):
    out = {}
    for l in open(path):
        if not l.strip() or l.startswith("#"):
            continue
        k, _, v = l.partition("=")
        out[k.strip()] = v.strip()
    return out


def main(argv=None):
    a = sys.argv[1:] if argv is None else argv
    if len(a) != 3:
        print(__doc__, file=sys.stderr)
        return 2
    panel, setfile, out = a
    s = settings(setfile)
    for form, v in s.items():
        if "PLACEHOLDER" in v or not v:
            print("settings of %s are not final: %s" % (form, v or "empty"), file=sys.stderr)
            return 3
    lines, seen = [], set()
    for l in open(panel):
        if not l.strip() or l.startswith("#"):
            continue
        parts = [p.strip() for p in l.split(" | ")]
        m = re.fullmatch(r"restore-(mover|pair|pairpower)", parts[1]) if len(parts) >= 3 else None
        if not m or parts[0] in seen or m.group(1) not in s:
            print("bad row, a robot twice or a form without settings: " + l.strip(), file=sys.stderr)
            return 1
        seen.add(parts[0])
        lines.append("%s %s" % (s[m.group(1)], parts[0]))
    if not lines:
        print("empty set: " + panel, file=sys.stderr)
        return 1
    with open(out, "w") as f:
        f.write("\n".join(lines) + "\n")
    print("%s: %d lines" % (out, len(lines)))
    return 0


if __name__ == "__main__":
    sys.exit(main())
