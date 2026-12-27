"""Tests for gauntlet_gate.py (BENCH-610): python3 -m unittest discover -s hadur-bench/tools -p test_gauntlet_gate.py"""
import os
import tempfile
import unittest

import gauntlet_gate

HEAD = "ok,rounds,score,theirScore,skippedTurns\n"


class GauntletGateTest(unittest.TestCase):
    def run_dir(self, shares, skips=5):
        d = tempfile.mkdtemp()
        for (opp, seed), s in shares.items():
            b = os.path.join(d, "battles", "%s-%d" % (opp, seed))
            os.makedirs(b)
            with open(os.path.join(b, "result.csv"), "w") as f:
                f.write(HEAD + "true,35,%d,%d,%d\n" % (s * 10, (100 - s) * 10, skips))
        return d

    def test_family_passes_only_if_every_version_clears_both_controls(self):
        seeds = range(1, 9)
        ctl, c, aa = {}, {}, {}
        for opp, gain in (("a.Nv_1.8", 20), ("a.Nv_2.1", 20), ("b.Dd_1.7", 20), ("b.Dd_1.9", 0)):
            for s in seeds:
                wob = (s % 3) - 1
                c[(opp, s)] = 40 + wob
                aa[(opp, s)] = 41 - wob
                ctl[(opp, s)] = 40 + gain + wob
        out = os.path.join(tempfile.mkdtemp(), "g.md")
        gauntlet_gate.main([out, self.run_dir(c), self.run_dir(aa), self.run_dir(ctl)])
        text = open(out).read()
        self.assertIn("| a.Nv | 2 | PASS |", text)
        self.assertIn("| b.Dd | 2 | FAIL (1 of 2) |", text)

    def test_failed_and_skipped_battles_are_left_out(self):
        d = self.run_dir({("a.Nv_1.8", 1): 50}, skips=150)
        self.assertEqual({}, gauntlet_gate.battles(d))
        d2 = self.run_dir({("a.Nv_1.8", 1): 50})
        self.assertEqual({("a.Nv_1.8", 1): (50.0, 5.0)}, gauntlet_gate.battles(d2))

    def test_t_value_interpolates(self):
        self.assertAlmostEqual(1.746, gauntlet_gate.t95(16))
        self.assertTrue(1.684 > gauntlet_gate.t95(50) > 1.671)


if __name__ == "__main__":
    unittest.main()
