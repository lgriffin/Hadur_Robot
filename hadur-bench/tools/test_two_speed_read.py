"""Tests for two_speed_read.py (BENCH-624): python3 -m unittest discover -s hadur-bench/tools -p test_two_speed_read.py"""
import os
import tempfile
import unittest

import two_speed_read

HEADER = "arm\topponent\tseed\tok\tscore_share"


def table(d, name, robots):
    p = os.path.join(d, name)
    with open(p, "w") as f:
        f.write(HEADER + "\n")
        for robot, (c, aa, cr) in robots.items():
            for arm, vals in (("c", c), ("aa", aa), ("cr", cr)):
                for i, v in enumerate(vals, 1):
                    f.write("\t".join(map(str, (arm, robot, i, "true", v))) + "\n")
    return p


class TwoSpeedReadTest(unittest.TestCase):
    def run_read(self, live, half):
        d = tempfile.mkdtemp()
        out = os.path.join(d, "o.md")
        args = ["--out", out, "--min-pairs", "4"]
        if live:
            args += ["--live", table(d, "l.tsv", live)]
        if half:
            args += ["--half", table(d, "h.tsv", half)]
        self.assertEqual(0, two_speed_read.main(args))
        with open(out) as f:
            return f.read()

    def test_bank_needs_a_lead_at_one_speed_and_no_point_lost_at_the_other(self):
        base = [0.80, 0.81, 0.80, 0.81]
        win = [0.85, 0.86, 0.85, 0.86]
        lose = [0.78, 0.79, 0.78, 0.79]
        live = {"a.A 1": (base, base, win), "b.B 1": (base, base, win), "c.C 1": (base, base, base)}
        half = {"a.A 1": (base, base, base), "b.B 1": (base, base, lose)}
        text = self.run_read(live, half)
        self.assertIn("| a.A 1 | BANK |", text)
        self.assertIn("| b.B 1 | no |", text)
        self.assertIn("| c.C 1 | no", text)

    def test_a_robot_read_at_one_speed_only_is_not_banked(self):
        base = [0.80, 0.81, 0.80, 0.81]
        win = [0.85, 0.86, 0.85, 0.86]
        text = self.run_read(None, {"p.P 1": (base, base, win)})
        self.assertNotIn("| p.P 1 | BANK |", text)
        self.assertIn("| p.P 1 | no (a speed missing", text)

    def test_short_pairs_are_not_banked(self):
        base = [0.80, 0.81, 0.80, 0.81]
        win = [0.85, 0.86, 0.85, 0.86]
        d = tempfile.mkdtemp()
        out = os.path.join(d, "o.md")
        live = table(d, "l.tsv", {"a.A 1": (base, base, win)})
        self.assertEqual(0, two_speed_read.main(["--live", live, "--half", live, "--out", out]))
        with open(out) as f:
            self.assertIn("| a.A 1 | no (a speed missing or short of pairs) |", f.read())


if __name__ == "__main__":
    unittest.main()
