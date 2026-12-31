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

    def test_pooled_needs_two_robots(self):
        with self.assertRaises(ValueError):
            older_surf.pooled({}, "os")


if __name__ == "__main__":
    unittest.main()
