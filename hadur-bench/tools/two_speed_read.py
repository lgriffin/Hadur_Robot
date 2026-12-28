#!/usr/bin/env python3
"""BENCH-624: per robot, an arm against the control and the A/A copy at two turn speeds.

A robot is banked when the arm leads both controls at one speed with the 95% low end of each above zero and is not
behind either control by 1.0 share point or more at the other speed. A robot with no cells at a speed is read at the
speed it has. Standard library only.
"""
import argparse
import sys

import hold_read as h


def speed_read(path, robot_arm, control, copy):
    if path is None:
        return {}
    cells = h.read(path)
    out = {}
    for robot, cell in cells.items():
        _, mc, lc = h.versus(cell, robot_arm, control)
        _, ma, la = h.versus(cell, robot_arm, copy)
        if mc is not None and ma is not None:
            out[robot] = (mc, lc, ma, la)
    return out


def leads(r):
    return r[1] > 0 and r[3] > 0


def behind(r):
    return r[0] <= -1.0 or r[2] <= -1.0


def verdict(live, half):
    seen = [r for r in (live, half) if r is not None]
    if not seen:
        return "no"
    if any(leads(r) for r in seen) and not any(behind(r) for r in seen if not leads(r)):
        return "BANK"
    return "no"


def main(argv=None):
    ap = argparse.ArgumentParser(description=__doc__.splitlines()[0])
    ap.add_argument("--live", help="arms table of the live turn time leg")
    ap.add_argument("--half", help="arms table of the half turn time leg")
    ap.add_argument("--arm", default="cr")
    ap.add_argument("--control", default="c")
    ap.add_argument("--copy", default="aa")
    ap.add_argument("--out", required=True)
    a = ap.parse_args(argv)
    live = speed_read(a.live, a.arm, a.control, a.copy)
    half = speed_read(a.half, a.arm, a.control, a.copy)
    names = sorted(set(live) | set(half))
    with open(a.out, "w") as f:
        f.write("# %s against %s and %s at two turn speeds\n\n" % (a.arm, a.control, a.copy))
        f.write("BANK = the 95%% low end of both leads is above zero at one speed and neither control leads by 1.0 or more at the other.\n\n")
        f.write("| robot | speed | v %s | low | v %s | low |\n|---|---|---:|---:|---:|---:|\n" % (a.control, a.copy))
        for n in names:
            for label, d in (("live", live), ("half", half)):
                if n in d:
                    mc, lc, ma, la = d[n]
                    f.write("| %s | %s | %s | %s | %s | %s |\n" % (n, label, h.fmt(mc), h.fmt(lc), h.fmt(ma), h.fmt(la)))
        f.write("\n| robot | rule |\n|---|---|\n")
        for n in names:
            f.write("| %s | %s |\n" % (n, verdict(live.get(n), half.get(n))))
    print(", ".join("%s %s" % (n, verdict(live.get(n), half.get(n))) for n in names))
    return 0


if __name__ == "__main__":
    sys.exit(main())
