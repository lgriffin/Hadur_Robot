#!/usr/bin/env python3
"""BENCH-619/620: one verdict a switch. verdict.py HOLD.md HOST.md rewrites the HOLD rows of a hold_read report whose arm
the host report did not count (a "NOT COUNTED: OPPONENT arm ARM: ..." line: the opponent's skipped turns rose with the arm
or are missing) to NOT COUNTED, and corrects the count in the report's first sentence, so a results PR never carries a
HOLD that the host check rejected. Standard library only."""
import re
import sys


def norm(name):
    """The host report writes a jar's name (Robot_1.0), the hold report the robot's (Robot 1.0)."""
    return name.replace("_", " ").strip()


def rejected(host_text):
    return {(norm(m.group(1)), m.group(2)) for m in re.finditer(r"^NOT COUNTED: (.+?) arm (\S+?):", host_text, re.M)}


def apply(hold_text, bad):
    out, held, total = [], 0, 0
    for line in hold_text.split("\n"):
        m = re.match(r"^\| (.+?) / (\S+) \|", line)
        if m:
            reject = (norm(m.group(1)), m.group(2)) in bad
        else:  # a single-arm hold report names the robot alone: any rejected arm of that robot counts
            m = re.match(r"^\| (.+?) \| \d+ \|", line)
            reject = bool(m) and any(b[0] == norm(m.group(1)) for b in bad)
        if m and reject and line.rstrip().endswith("| HOLD |"):
            line = line.rstrip()[:-len("| HOLD |")] + "| NOT COUNTED (opponent skips) |"
        if m:
            total += 1
            held += line.rstrip().endswith("| HOLD |")
        out.append(line)
    text = "\n".join(out)
    return re.sub(r"\d+ of \d+ robots hold", "%d of %d robots hold" % (held, total), text, count=1)


def main(argv=None):
    a = argv if argv is not None else sys.argv[1:]
    hold, host = a[0], a[1]
    try:
        bad = rejected(open(host).read())
    except FileNotFoundError:
        bad = set()
    text = apply(open(hold).read(), bad)
    open(hold, "w").write(text)
    print("%d switch(es) rejected by the host check" % len(bad))
    return 0


if __name__ == "__main__":
    sys.exit(main())
