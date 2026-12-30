"""Tests for pooled_read.py (BENCH-617): python3 -m unittest discover -s hadur-bench/tools -p test_pooled_read.py"""
import os
import tempfile
import unittest

import pooled_read

HEADER = "arm\topponent\tseed\tok\tscore_share\tskippedTurns"


class PooledReadTest(unittest.TestCase):
    def run_read(self, rows):
        d = tempfile.mkdtemp()
        p = os.path.join(d, "arms.tsv")
        with open(p, "w") as f:
            f.write(HEADER + "\n" + "\n".join("\t".join(map(str, r)) for r in rows) + "\n")
        out = os.path.join(d, "pooled.md")
        self.assertEqual(0, pooled_read.main([p, "--arm", "si", "--out", out]))
        with open(out) as f:
            return f.read()

    def battles(self, robot, c, aa, si, skips=(20, 20, 10)):
        out = []
        for (arm, vals), sk in zip((("c", c), ("aa", aa), ("si", si)), skips):
            out += [(arm, robot, i, "true", v, sk) for i, v in enumerate(vals, 1)]
        return out

    def test_passes_when_both_pooled_low_ends_are_above_zero_and_flags_a_loser(self):
        rows = []
        for k, lead in enumerate([0.02, 0.03, 0.02, 0.03, 0.025] * 4):
            rows += self.battles("r%d.R 1" % k, [0.95] * 3, [0.95] * 3, [0.95 + lead] * 3)
        rows += self.battles("bad.B 1", [0.95] * 3, [0.96] * 3, [0.92] * 3)
        text = self.run_read(rows)
        self.assertIn("Verdict: PASS", text)
        self.assertIn("pooled over 21 robots", text)
        self.assertRegex(text, r"\| bad\.B 1 \| 3 \| -3\.00 \| 3 \| -4\.00 \| LOSES \|")
        self.assertIn("LOSES (at least 2.0 behind both; reread before any opt-out line): 1.", text)
        self.assertIn("Skipped turns a battle: aa 20.0, c 20.0, si 10.0.", text)

    def test_not_passed_when_the_lead_is_only_against_one_control(self):
        rows = []
        for k in range(5):
            rows += self.battles("r%d.R 1" % k, [0.93] * 3, [0.96 + 0.001 * k] * 3, [0.96] * 3)
        self.assertIn("Verdict: NOT PASSED", self.run_read(rows))

    def test_a_robot_with_too_few_pairs_is_left_out_and_named(self):
        rows = self.battles("a.A 1", [0.9] * 3, [0.9] * 3, [0.93] * 3) + self.battles("b.B 1", [0.9] * 3, [0.9] * 3, [0.92] * 3)
        rows += [("c", "few.F 1", 1, "true", 0.9, 5), ("aa", "few.F 1", 1, "true", 0.9, 5), ("si", "few.F 1", 1, "true", 0.9, 5)]
        text = self.run_read(rows)
        self.assertIn("pooled over 2 robots", text)
        self.assertIn("under 3 pairs: 1 (few.F 1)", text)


if __name__ == "__main__":
    unittest.main()
