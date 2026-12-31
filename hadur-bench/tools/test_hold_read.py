"""Tests for hold_read.py (BENCH-616): python3 -m unittest discover -s hadur-bench/tools -p test_hold_read.py"""
import os
import tempfile
import unittest

import hold_read

HEADER = "arm\topponent\tseed\tok\tscore_share"


class HoldReadTest(unittest.TestCase):
    def table(self, rows):
        d = tempfile.mkdtemp()
        p = os.path.join(d, "arms.tsv")
        with open(p, "w") as f:
            f.write(HEADER + "\n" + "\n".join("\t".join(map(str, r)) for r in rows) + "\n")
        out = os.path.join(d, "hold.md")
        self.assertEqual(0, hold_read.main([p, "--out", out]))
        with open(out) as f:
            return f.read()

    def battles(self, robot, c, aa, ln):
        out = []
        for arm, vals in (("c", c), ("aa", aa), ("ln", ln)):
            out += [(arm, robot, i, "true", v) for i, v in enumerate(vals, 1)]
        return out

    def test_holds_only_with_both_low_ends_above_zero(self):
        rows = (self.battles("a.A 1", [0.90, 0.91, 0.90, 0.91], [0.90, 0.90, 0.91, 0.91], [0.93, 0.94, 0.93, 0.94])
                + self.battles("b.B 1", [0.90, 0.91, 0.90, 0.91], [0.93, 0.94, 0.93, 0.94], [0.93, 0.94, 0.93, 0.94]))
        text = self.table(rows)
        self.assertIn("1 of 2 robots hold", text)
        self.assertIn("| a.A 1 | 4 | +3.00 | +3.00 | 4 | +3.00 |", text)
        self.assertRegex(text, r"\| a\.A 1 \|.*\| HOLD \|")
        self.assertRegex(text, r"\| b\.B 1 \|.*\| no \|")

    def test_losers_are_listed_only_with_both_high_ends_below_zero(self):
        rows = (self.battles("a.A 1", [0.93, 0.94, 0.93, 0.94], [0.93, 0.94, 0.94, 0.93], [0.90, 0.91, 0.90, 0.91])
                + self.battles("b.B 1", [0.93, 0.94, 0.93, 0.94], [0.90, 0.91, 0.90, 0.91], [0.90, 0.91, 0.90, 0.91]))
        d = tempfile.mkdtemp()
        p = os.path.join(d, "arms.tsv")
        with open(p, "w") as f:
            f.write(HEADER + "\n" + "\n".join("\t".join(map(str, r)) for r in rows) + "\n")
        out = os.path.join(d, "hold.md")
        self.assertEqual(0, hold_read.main([p, "--out", out, "--losers"]))
        with open(out) as f:
            text = f.read()
        self.assertRegex(text, r"\| a\.A 1 \|.*\| LOSE \|")
        self.assertRegex(text, r"\| b\.B 1 \|.*\| no \|")
        self.assertIn("1 of 2 robots lose clearly: a.A 1.", text)
        self.assertNotIn("LOSE", self.table(rows))

    def test_low_end_uses_student_t_on_paired_differences(self):
        n, mean, low = hold_read.versus({("ln", "1"): 92.0, ("ln", "2"): 94.0, ("ln", "3"): 93.0,
                                         ("c", "1"): 90.0, ("c", "2"): 90.0, ("c", "3"): 90.0}, "ln", "c")
        self.assertEqual(3, n)
        self.assertAlmostEqual(3.0, mean)
        self.assertAlmostEqual(3.0 - 4.303 * (1.0 / 3 ** 0.5), low, places=3)

    def test_failed_battles_are_left_out_and_one_pair_gives_no_low_end(self):
        rows = [("c", "a.A 1", 1, "true", 0.9), ("ln", "a.A 1", 1, "true", 0.95), ("c", "a.A 1", 2, "false", 0.1), ("ln", "a.A 1", 2, "true", 0.95),
                ("aa", "a.A 1", 1, "true", 0.9)]
        self.assertRegex(self.table(rows), r"\| a\.A 1 \| 1 \| n/a \| n/a \| 1 \| n/a \| n/a \| no \|")


if __name__ == "__main__":
    unittest.main()
