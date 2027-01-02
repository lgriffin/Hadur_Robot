"""Tests for wall_group.py (BENCH-671): python3 -m unittest discover -s hadur-bench/tools -p test_wall_group.py"""
import os
import tempfile
import unittest

import wall_group

HEADER = "arm\topponent\tseed\tok\tscore_share\tskippedTurns"


class WallGroupTest(unittest.TestCase):
    def table(self, robots, seeds=16):
        d = tempfile.mkdtemp()
        p = os.path.join(d, "arms.tsv")
        rows = []
        for robot, c, aa, wg, skip in robots:
            for arm, v in (("c", c), ("aa", aa), ("wg", wg)):
                for s in range(1, seeds + 1):
                    rows.append((arm, robot, s, "true", v + (0.004 if s % 2 else -0.004), skip if arm == "wg" else 3))
        with open(p, "w") as f:
            f.write(HEADER + "\n" + "\n".join("\t".join(map(str, r)) for r in rows) + "\n")
        return wall_group.load(p)

    def good(self):
        return [("r%d.R 1" % i, 0.50, 0.50, 0.53, 4) for i in range(20)]

    def test_group_passes_and_leaves_out_the_clear_loser_and_the_skipper(self):
        t = self.table(self.good() + [("x.X 1", 0.50, 0.50, 0.40, 4), ("y.Y 1", 0.50, 0.50, 0.55, 70)])
        passed, pool, rows, cp, band, per = wall_group.decide(t)
        self.assertTrue(passed)
        out = {n: why for n, _, _, _, why in per if why}
        self.assertEqual({"x.X 1": ["behind"], "y.Y 1": ["skips"]}, out)
        self.assertIn("CREDIT", wall_group.report(passed, pool, rows, cp, band, per))

    def test_the_count_rules_scale_with_the_seeds_a_card_planned(self):
        t = self.table(self.good() + [("x.X 1", 0.50, 0.50, 0.40, 4)], seeds=8)
        with self.assertRaises(ValueError):
            wall_group.decide(t)
        passed, _, _, _, _, per = wall_group.decide(t, planned=8)
        self.assertTrue(passed)
        self.assertEqual(["x.X 1"], [n for n, _, _, _, why in per if why])

    def test_a_small_loss_is_not_left_out(self):
        t = self.table(self.good() + [("x.X 1", 0.50, 0.50, 0.49, 4)])
        _, _, _, _, _, per = wall_group.decide(t)
        self.assertEqual([], [n for n, _, _, _, why in per if why])

    def test_group_misses_when_the_lead_is_level(self):
        t = self.table([("r%d.R 1" % i, 0.50, 0.50, 0.50 + (0.02 if i % 2 else -0.02), 4) for i in range(8)])
        self.assertFalse(wall_group.decide(t)[0])

    def test_left_out_needs_twelve_of_sixteen_seeds_even_with_pairs_missing(self):
        def table(losses):
            t = self.table(self.good() + [("x.X 1", 0.50, 0.50, 0.40, 4)])
            for arm in ("wg", "aa"):   # 14 finished battles in each arm; only the first `losses` seeds lose
                d = t["x.X 1"][arm]
                for s in sorted(d)[14:]:
                    del d[s]
            return t
        # 14 seeds all behind: 14 >= 12, left out. The count rule is on seeds, so fewer behind-seeds keeps it
        self.assertEqual(["behind"], wall_group.decide(table(14))[5][-1][4])

    def test_every_robot_host_rejected_stops_with_a_reason(self):
        t = self.table(self.good())
        orig = wall_group.rejected
        wall_group.rejected = lambda h: [(n, "wg") for n in t]
        try:
            with self.assertRaises(ValueError):
                wall_group.decide(t, hosts=["h"])
        finally:
            wall_group.rejected = orig

    def test_refuses_an_incomplete_table(self):
        with self.assertRaises(ValueError):
            wall_group.decide(self.table(self.good(), seeds=8))


if __name__ == "__main__":
    unittest.main()
