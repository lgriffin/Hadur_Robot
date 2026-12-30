#!/usr/bin/env python3
"""Fail when any battle of a bench run logged a fault.

A robot that faults carries on with safe orders or with its ordinary play, which is right in a rumble but
makes the battle no test of the arm it was played for (a bank that will not load, for one). Each battle
keeps the robot's own lines in battles/<battle>/hadur.log as round,tick,text; a fault is a text that
starts FAULT.

  fault_check.py RUN_DIR [RUN_DIR ...]

Prints each battle with a fault and its first one, and exits 1 if there is any, 2 if a run holds no logs.
"""
import glob
import os
import sys


def first_fault(path):
    with open(path, encoding="utf-8", errors="replace") as f:
        for line in f:
            parts = line.rstrip("\n").split(",", 2)
            if len(parts) == 3 and parts[2].startswith("FAULT"):
                return line.strip()
    return None


def main(argv):
    if len(argv) < 2:
        print(__doc__)
        return 2
    bad = 0
    for run in argv[1:]:
        logs = sorted(glob.glob(os.path.join(run, "battles", "*", "hadur.log")))
        if not logs:
            print("fault_check: no battle logs under %s" % run)
            return 2
        faults = [(os.path.basename(os.path.dirname(p)), first_fault(p)) for p in logs]
        faults = [f for f in faults if f[1]]
        for battle, line in faults:
            print("FAULT %s/%s: %s" % (run, battle, line[:200]))
        print("fault_check: %s: %d of %d battles logged a fault" % (run, len(faults), len(logs)))
        bad += len(faults)
    return 1 if bad else 0


if __name__ == "__main__":
    sys.exit(main(sys.argv))
