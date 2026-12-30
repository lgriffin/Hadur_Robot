#!/usr/bin/env python3
"""BENCH-650: write one config-line file for an arm of pc-removal-sweep: the arm's knob line laid on every robot of a set.

A line is `knob=value[,knob=value] <robot name> <version>`; build-ablation.sh cfglist merges it key by key over the
robot's shipped line. Usage: sweep_cfg.py SET "knob=value" OUT
"""
import sys


def main(argv=None):
    a = sys.argv[1:] if argv is None else argv
    if len(a) != 3:
        print(__doc__, file=sys.stderr)
        return 2
    panel, knob, out = a
    names = [l.split(" | ")[0].strip() for l in open(panel) if l.strip() and not l.startswith("#")]
    if not names or len(set(names)) != len(names):
        print("empty set or a robot twice: " + panel, file=sys.stderr)
        return 1
    with open(out, "w") as f:
        for n in names:
            f.write("%s %s\n" % (knob, n))
    print("%s: %d lines" % (out, len(names)))
    return 0


if __name__ == "__main__":
    sys.exit(main())
