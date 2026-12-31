"""Tests for older_surf.py (BENCH-670): python3 -m unittest discover -s hadur-bench/tools -p test_older_surf.py"""
import os
import tempfile
import unittest

import older_surf

HEADER = "arm\topponent\tseed\tok\tscore_share"
TABLE = '''
            "mov.engine=1,mov.bank=1,gun.span=3 a.Old 1.0",
            "gun.pass=1 b.Gun 2.0",
            "mov.engine=2,mov.bank=1 c.New 1.0",
'''
GROUPS = ""
LINE = "mov.bank=1,mov.engine=2,mov.search=1 "


class OlderSurfTest(unittest.TestCase):
    def test_pooled_reads_each_control(self):
        d = tempfile.mkdtemp()
        p = os.path.join(d, "arms.tsv")
        rows = []
        for robot, c, aa, os_ in (("a.A 1", 0.50, 0.50, 0.55), ("b.B 1", 0.60, 0.60, 0.62)):
            for arm, v in (("c", c), ("aa", aa), ("os", os_)):
                for s in (1, 2, 3):
                    rows.append((arm, robot, s, "true", v + 0.001 * s))
        with open(p, "w") as f:
            f.write(HEADER + "\n" + "\n".join("\t".join(map(str, r)) for r in rows) + "\n")
        use, out = older_surf.pooled(older_surf.load(p), "os")
        self.assertEqual(2, len(use))
        self.assertAlmostEqual(3.5, out["master"][0], places=3)
        self.assertAlmostEqual(3.5, out["mean of both"][0], places=3)

    def table(self, robots):
        d = tempfile.mkdtemp()
        p = os.path.join(d, "arms.tsv")
        rows = []
        for robot, c, aa, os_, skip in robots:
            for arm, v in (("c", c), ("aa", aa), ("os", os_)):
                for s in range(1, 9):
                    rows.append((arm, robot, s, "true", v + (0.004 if s % 2 else -0.004) * (1 if arm == "os" else 0.1), skip if arm == "os" else 5))
        with open(p, "w") as f:
            f.write(HEADER + "\tskippedTurns\n" + "\n".join("\t".join(map(str, r)) for r in rows) + "\n")
        return older_surf.load(p)

    def test_group_passes_then_banks_every_robot_ahead_of_both_under_the_skip_limit(self):
        t = self.table([("a.A 1", 0.50, 0.50, 0.56, 4), ("b.B 1", 0.50, 0.50, 0.55, 4), ("c.C 1", 0.50, 0.50, 0.49, 4),
                        ("d.D 1", 0.50, 0.50, 0.56, 70), ("e.E 1", 0.50, 0.50, 0.57, 4), ("f.F 1", 0.50, 0.50, 0.56, 4)])
        passed, use, rows, per, bad = older_surf.decide(t, need=8)
        self.assertTrue(passed)
        banked = {n for n, _, _, _, b, _, _ in per if b}
        self.assertIn("CREDIT: the group mean over all 6 pooled robots", older_surf.report(passed, use, rows, per, bad))
        self.assertEqual({"a.A 1", "b.B 1", "e.E 1", "f.F 1"}, banked)

    def test_group_misses_then_only_robots_that_hold_alone(self):
        t = self.table([("a.A 1", 0.50, 0.50, 0.60, 4), ("b.B 1", 0.50, 0.50, 0.49, 4), ("c.C 1", 0.50, 0.50, 0.495, 4)])
        passed, use, rows, per, bad = older_surf.decide(t, need=8)
        self.assertFalse(passed)
        self.assertEqual({"a.A 1"}, {n for n, _, _, _, b, _, _ in per if b})

    def test_read_refuses_an_incomplete_table(self):
        t = self.table([("a.A 1", 0.50, 0.50, 0.56, 4), ("b.B 1", 0.50, 0.50, 0.55, 4)])
        with self.assertRaises(ValueError):
            older_surf.decide(t)

    def test_pooled_needs_two_robots(self):
        with self.assertRaises(ValueError):
            older_surf.pooled({}, "os")


if __name__ == "__main__":
    unittest.main()
