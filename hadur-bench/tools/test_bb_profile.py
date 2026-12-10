"""BENCH-340: tools/bb_profile.py reads where each arm plays from the truth logs of a bench run."""
import gzip
import os
import sys
import tempfile
import unittest
from unittest import mock

sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
import bb_profile  # noqa: E402


def battle(work, folder, ticks):
    """A battle folder with a truth log of T rows: (x, y, velocity, enemy x, enemy y) a tick."""
    d = os.path.join(work, "battles", folder)
    os.makedirs(d)
    with gzip.open(os.path.join(d, "truth.log.gz"), "wt") as f:
        f.write("H,ignored\n")
        for t, (x, y, v, ex, ey) in enumerate(ticks):
            f.write("T,0,%d,%s,%s,0,%s,0,%s,%s\n" % (t, x, y, v, ex, ey))


class BbProfileTest(unittest.TestCase):
    def run_tool(self, work, arms):
        out = os.path.join(work, "out.tsv")
        with mock.patch.object(sys, "argv", ["bb_profile.py", work, out] + arms), \
                mock.patch("builtins.print"):
            bb_profile.main()
        with open(out, encoding="utf-8") as f:
            rows = [line.rstrip("\n").split("\t") for line in f]
        return rows

    def test_a_name_with_a_hyphen_is_matched_to_its_battle_folder(self):
        work = tempfile.mkdtemp()
        with open(os.path.join(work, "arms.tsv"), "w", encoding="utf-8") as f:
            f.write("opponent\tseed\tarm\tok\n")
            f.write("aaa.r.ScalarR 0.005h.053-noshield\t1\tc\ttrue\n")
            f.write("aaa.r.ScalarR 0.005h.053-noshield\t1\tbb\ttrue\n")
            f.write("o.Plain 1.0\t1\tc\ttrue\n")
            f.write("o.Plain 1.0\t1\tbb\tfalse\n")
        # the bench names a battle folder by Opponent.slug(): the hyphen is an underscore there
        battle(work, "aaa.r.ScalarR_0.005h.053_noshield-1-c", [(400, 300, 8, 400, 500), (400, 300, 0, 400, 500)])
        battle(work, "aaa.r.ScalarR_0.005h.053_noshield-1-bb", [(50, 300, 8, 650, 300), (50, 300, 8, 650, 300)])
        battle(work, "o.Plain_1.0-1-c", [(400, 300, 4, 400, 100)])
        battle(work, "o.Plain_1.0-1-bb", [(400, 300, 4, 400, 100)])
        rows = self.run_tool(work, ["c", "bb"])
        self.assertEqual(rows[0], ["opp", "dist_c", "wall_c", "near100_c", "speed_c",
                                   "dist_bb", "wall_bb", "near100_bb", "speed_bb", "battles"])
        by = {r[0]: r for r in rows[1:]}
        scalar = by["aaa.r.ScalarR_0.005h.053_noshield"]
        self.assertEqual(scalar[1:5], ["200.000", "300.000", "0.000", "4.000"])
        self.assertEqual(scalar[5:9], ["600.000", "50.000", "1.000", "8.000"])
        self.assertEqual(scalar[9], "1")
        # a battle arms.tsv does not list as ok feeds nothing: bb has no cells and the row's battles is 0
        self.assertEqual(by["o.Plain_1.0"][5:], ["", "", "", "", "0"])


if __name__ == "__main__":
    unittest.main()
