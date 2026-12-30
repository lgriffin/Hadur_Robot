"""verdict.py on a single-arm hold report whose rows name the robot alone (BENCH-650): python3 -m unittest discover -s hadur-bench/tools -p test_verdict_sweep.py"""
import unittest

import verdict

HOLD = """# wa against c and aa, per robot

HOLD = the 95% low end is above zero against both. 2 of 3 robots hold. Skips and the opponent's skipped turns are read beside this table.

| robot | pairs v c | mean | low end | pairs v aa | mean | low end | rule |
|---|---:|---:|---:|---:|---:|---:|---|
| ary.micro.Weak 1.2 | 24 | +3.1 | +1.2 | 24 | +2.9 | +1.0 | HOLD |
| kinsen.nano.Senticous 1.0 | 24 | +2.0 | +0.5 | 24 | +2.2 | +0.4 | HOLD |
| a.B 1 | 24 | +0.1 | -1.0 | 24 | +0.0 | -1.1 | no |
"""
HOST = "# Level\n\nNOT COUNTED: kinsen.nano.Senticous_1.0 arm wa: the opponent skips 9.0 turns per 1,000 ticks against 2.0 for c.\n"


class VerdictSweepTest(unittest.TestCase):
    def test_host_rejection_reaches_a_robot_only_row(self):
        out = verdict.apply(HOLD, verdict.rejected(HOST))
        self.assertIn("| kinsen.nano.Senticous 1.0 | 24 | +2.0 | +0.5 | 24 | +2.2 | +0.4 | NOT COUNTED (opponent skips) |", out)
        self.assertIn("| ary.micro.Weak 1.2 | 24 | +3.1 | +1.2 | 24 | +2.9 | +1.0 | HOLD |", out)
        self.assertIn("1 of 3 robots hold", out)


if __name__ == "__main__":
    unittest.main()
