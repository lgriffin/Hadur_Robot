#!/usr/bin/env python3
"""Rebuild arms.tsv from the per-battle rows a scan kept, without fighting anything.

    python3 tools/rebuild_arms.py work/NAME-scan [--expect N] [--out work/NAME-scan/arms.tsv]

The bench keeps each finished battle's row in battles/*/arm-row.tsv (BENCH-95) and writes arms.tsv only when
every job has returned. When a run ends without it (a hung job, a killed process), the rows are all still
there. This writes the same table the bench would: the header, then the rows sorted, one per battle.
Rows moved aside as stale (arm-row.stale.tsv) are not read. Exit 2 when --expect is given and the count differs.
Standard library only.
"""
import argparse
import glob
import os
import sys

HEADER = "\t".join(["arm", "robot", "opponent", "role", "seed", "worker", "position", "ok", "rounds", "score",
                    "theirScore", "score_share", "survival_share", "bullet_share", "firsts", "survival", "theirSurvival",
                    "bulletDamage", "theirBulletDamage", "skippedTurns", "turnMaxMs", "engineDisables", "duressTicks",
                    "hostCpuMean", "errors"])


def rebuild(scan_dir):
    rows, bad = [], 0
    for f in glob.glob(os.path.join(scan_dir, "battles", "*", "arm-row.tsv")):
        with open(f, encoding="utf-8") as fh:
            row = fh.read().rstrip("\r\n")
        if len(row.split("\t")) != len(HEADER.split("\t")):
            bad += 1
            continue
        rows.append(row)
    rows.sort()
    return rows, bad


def main(argv=None):
    ap = argparse.ArgumentParser(description=__doc__, formatter_class=argparse.RawDescriptionHelpFormatter)
    ap.add_argument("scan_dir")
    ap.add_argument("--expect", type=int)
    ap.add_argument("--out")
    a = ap.parse_args(argv)
    rows, bad = rebuild(a.scan_dir)
    ok = sum(1 for r in rows if r.split("\t")[7] == "true")
    print("%d battle rows (%d ok, %d failed), %d unreadable" % (len(rows), ok, len(rows) - ok, bad))
    if a.expect is not None and len(rows) != a.expect:
        print("expected %d: not written" % a.expect)
        return 2
    out = a.out or os.path.join(a.scan_dir, "arms.tsv")
    with open(out, "w", encoding="utf-8", newline="\n") as f:
        f.write(HEADER + "\n" + "\n".join(rows) + "\n")
    print("wrote", out)
    return 0


if __name__ == "__main__":
    sys.exit(main())
