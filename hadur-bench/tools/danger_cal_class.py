#!/usr/bin/env python3
"""MOVE-102: write hadur-robot's DangerCalData from a fitted price table.

The robot cannot read a resource from its own jar (Robocode's sandbox), so the
table ships as a class. Usage:

    python3 hadur-bench/tools/danger_cal_class.py TABLE.tsv [OUT.java]

TABLE.tsv needs a header naming price_lo and hit_rate, one row per band.
Commit the class and rebuild: build-ablation builds from git HEAD.
"""
import csv
import sys

OUT = "hadur-robot/src/main/java/hadur117/DangerCalData.java"

HEAD = '''package hadur117;

/**
 * MOVE-102: the fitted price recalibration table, one {@code "<price floor> <hit rate>"} row per band.
 * A class, not a resource, for the reason {@link ShieldListData} gives. Written by
 * {@code hadur-bench/tools/danger_cal_class.py} from %s; the table is in use only where a config
 * line sets {@code mov.cal=1}.
 */
final class DangerCalData {

    private DangerCalData() {
    }

    /**
     * The table's rows.
     *
     * @return a fresh array of rows
     */
    static String[] rows() {
        return new String[] {
'''

TAIL = '''        };
    }
}
'''


def main(argv):
    if len(argv) < 2:
        sys.exit(__doc__)
    src, out = argv[1], argv[2] if len(argv) > 2 else OUT
    with open(src, newline="") as f:
        rows = list(csv.DictReader(f, delimiter="\t"))
    bands = sorted((float(r["price_lo"]), float(r["hit_rate"])) for r in rows)
    if not bands:
        sys.exit("no rows in " + src)
    body = "".join('            "%.6g %.6g",\n' % b for b in bands)
    name = src.replace("\\", "/").rsplit("/", 1)[-1]
    with open(out, "w", newline="\n") as f:
        f.write(HEAD % name + body + TAIL)
    print("wrote %d bands to %s" % (len(bands), out))


if __name__ == "__main__":
    main(sys.argv)
