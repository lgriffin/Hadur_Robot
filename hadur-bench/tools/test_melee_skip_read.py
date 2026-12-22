import os
import sys
import tempfile
import unittest

sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
import melee_skip_read as m


def write_log(root, field, lines):
    d = os.path.join(root, field, "battles", "melee-1")
    os.makedirs(d)
    with open(os.path.join(d, "hadur.log"), "w") as f:
        f.write("\n".join(lines) + "\n")


class MeleeSkipReadTest(unittest.TestCase):
    def test_counts_by_round_start_and_slow(self):
        with tempfile.TemporaryDirectory() as t:
            write_log(t, "F01", [
                "0,5,WARNING: Turn skipped at 5",
                "0,40,WARNING: Turn skipped at 40",
                "0,41,P,0,41,budget,1.0000,-,level-1",
                "0,42,P,0,42,budget,0.0000,-,level-0",
                "30,3,WARNING: Turn skipped at 3",
            ])
            n, tot = m.read_arm(t)
            self.assertEqual(n, 1)
            self.assertEqual(tot["skips"], 3)
            self.assertEqual(tot["r0-4"], 2)
            self.assertEqual(tot["r25+"], 1)
            self.assertEqual(tot["start"], 2)
            self.assertEqual(tot["slow"], 1)
            self.assertEqual(tot["n0-4"], 1)
            self.assertEqual(tot["n25+"], 1)

    def test_writes_table_and_fails_on_empty(self):
        with tempfile.TemporaryDirectory() as t:
            write_log(t, "F01", ["0,50,WARNING: Turn skipped at 50"])
            out = os.path.join(t, "r.md")
            self.assertEqual(m.main(["--out", out, "aa=" + t]), 0)
            self.assertIn("| aa | 1 | 1.0 |", open(out).read())
            self.assertEqual(m.main(["--out", out, "x=" + os.path.join(t, "none")]), 1)


if __name__ == "__main__":
    unittest.main()
