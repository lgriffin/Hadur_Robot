"""Tests for sweep_cfg.py and sweep_select.py (BENCH-650): python3 -m unittest discover -s hadur-bench/tools -p test_sweep_select.py"""
import os
import tempfile
import unittest

import sweep_cfg
import sweep_select

HEADER = "arm\topponent\tseed\tok\tscore_share"


class SweepTest(unittest.TestCase):
    def setUp(self):
        self.d = tempfile.mkdtemp()

    def path(self, name, text):
        p = os.path.join(self.d, name)
        with open(p, "w") as f:
            f.write(text)
        return p

    def table(self, per_robot):
        rows = []
        for robot, arms in per_robot.items():
            for arm, shares in arms.items():
                for i, s in enumerate(shares, 1):
                    rows.append("\t".join(map(str, (arm, robot, i, "true", s / 100.0))))
        return self.path("arms.tsv", HEADER + "\n" + "\n".join(rows) + "\n")

    def run_select(self, per_robot, extra=()):
        panel = self.path("panel.txt", "# p\n" + "".join("%s | x | %s.jar\n" % (r, r[:1]) for r in per_robot))
        prefix, tsv = os.path.join(self.d, "s2"), os.path.join(self.d, "s1.tsv")
        code = sweep_select.main([self.table(per_robot), "--panel", panel, "--arms", "x,y", "--seeds", "3", "--out-prefix", prefix, "--out-tsv", tsv, *extra])
        sets = {}
        for a in "xy":
            with open("%s-%s.txt" % (prefix, a)) as f:
                sets[a] = [l.split(" | ")[0] for l in f if l.strip() and not l.startswith("#")]
        with open(tsv) as f:
            return code, sets, f.read()

    def test_best_arm_per_robot_over_the_bar(self):
        per = {
            "a.A 1": {"c": [50, 50, 50], "aa": [50.4, 49.7, 50.1], "x": [53, 52, 54], "y": [51, 51, 51]},
            "b.B 1": {"c": [60, 60, 60], "aa": [60.2, 59.8, 60.1], "x": [60.5, 60.2, 60.3], "y": [63, 62, 64]},
            "c.C 1": {"c": [70, 70, 70], "aa": [70.1, 69.9, 70.0], "x": [70.5, 70.4, 70.6], "y": [70.2, 70.1, 70.0]},
        }
        code, sets, table = self.run_select(per)
        self.assertEqual(0, code)
        self.assertEqual({"x": ["a.A 1"], "y": ["b.B 1"]}, sets)
        self.assertIn("\tyes\t", table.split("a.A 1")[1].splitlines()[0])

    def test_cut_by_lead_over_spread_keeps_the_steady_robot(self):
        # both lead by about 5 on 3 seeds; the noisy robot's copy scatters by 4 a seed, the steady one's by 0.2
        per = {
            "n.Noisy 1": {"c": [50, 50, 50], "aa": [54, 46, 50], "x": [57, 53, 55], "y": [50, 50, 50]},
            "s.Steady 1": {"c": [50, 50, 50], "aa": [50.2, 49.9, 50.1], "x": [55, 54.8, 55.2], "y": [50, 50, 50]},
            "z.Flat 1": {"c": [50, 50, 50], "aa": [50.1, 50, 49.9], "x": [50, 50, 50], "y": [50, 50, 50]},
        }
        code, sets, table = self.run_select(per, ["--max", "1", "--min-bar", "1.0", "--sd-mult", "0", "--rank-spread"])
        self.assertEqual(0, code)
        self.assertEqual({"x": ["s.Steady 1"], "y": []}, sets)
        code, sets, table = self.run_select(per, ["--max", "1", "--min-bar", "1.0", "--sd-mult", "0"])
        self.assertEqual({"x": ["n.Noisy 1"], "y": []}, sets, "by raw lead the noisy robot is first")

    def test_bar_follows_the_noise_of_the_copy(self):
        # copy leads over the control scatter widely (sd about 3), so a +2.5 lead is under the bar
        per = {"r%d.R 1" % i: {"c": [50, 50, 50], "aa": [50 + v] * 3, "x": [52.5] * 3, "y": [50] * 3} for i, v in enumerate([-4, -2, 0, 2, 4, 3, -3])}
        code, sets, table = self.run_select(per)
        self.assertEqual(0, code)
        self.assertEqual({"x": [], "y": []}, sets)
        self.assertTrue(table.startswith("# bar 3."), table.splitlines()[0])

    def test_unfinished_pairs_and_losses_are_not_picked(self):
        per = {
            "a.A 1": {"c": [50, 50, 50], "aa": [50, 50, 50], "x": [55, 55], "y": [50, 50, 50]},
            "b.B 1": {"c": [50, 50, 50], "aa": [50, 50, 50], "x": [58, 49, 49], "y": [49, 49, 49]},
            "c.C 1": {"c": [50, 50, 50], "aa": [50, 50, 50], "x": [56, 56, 56], "y": [50, 50, 50]},
        }
        code, sets, _ = self.run_select(per)
        self.assertEqual({"x": ["c.C 1"], "y": []}, sets)

    def test_cap_keeps_the_largest_leads(self):
        per = {"r%d.R 1" % i: {"c": [50] * 3, "aa": [50] * 3, "x": [52 + i] * 3, "y": [50] * 3} for i in range(4)}
        code, sets, tsv = self.run_select(per, ["--max", "2"])
        self.assertEqual({"x": ["r3.R 1", "r2.R 1"], "y": []}, sets)
        self.assertIn("# 2 more met the bar and were left out by the cut at 2: r1.R 1, r0.R 1\n", tsv)

    def test_no_cut_line_when_every_pass_is_picked(self):
        per = {"r%d.R 1" % i: {"c": [50] * 3, "aa": [50] * 3, "x": [52 + i] * 3, "y": [50] * 3} for i in range(4)}
        code, sets, tsv = self.run_select(per, ["--max", "9"])
        self.assertNotIn("left out", tsv)

    def test_cfg_lines(self):
        panel = self.path("panel.txt", "# p\na.A 1.0 | t | a.jar\nb.B 2 | t | b.jar\n")
        out = os.path.join(self.d, "o.cfg")
        self.assertEqual(0, sweep_cfg.main([panel, "mov.view-learn=1.5", out]))
        with open(out) as f:
            self.assertEqual(["mov.view-learn=1.5 a.A 1.0", "mov.view-learn=1.5 b.B 2"], f.read().splitlines())


if __name__ == "__main__":
    unittest.main()
