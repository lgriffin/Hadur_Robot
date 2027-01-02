"""BENCH-689: the day's panel and lines of tools/near_lines.py."""
import unittest
from pathlib import Path

import aps_split
import near_lines as s
import own_tables_cfg

ROOT = Path(__file__).resolve().parent.parent.parent


class NearLinesTest(unittest.TestCase):
    def test_glide_robots_and_robots_with_the_price_are_dropped(self):
        rows = ["a.A 1 | new | a.jar", "b.B 1 | new | b.jar", "c.C 1 | near | c.jar"]
        keep, out = s.choose(rows, {"b.B": {"mov.glide": "1"}, "c.C": {"mov.ram-aims": "1"}})
        self.assertEqual(rows[:1], keep)
        self.assertEqual(["b.B 1", "c.C 1"], [n for n, _ in out])

    def test_on_this_checkout_only_the_near_drive_differs(self):
        t, g = (ROOT / aps_split.TABLE).read_text(), (ROOT / aps_split.GROUPS).read_text()
        _, resolved = own_tables_cfg.table(t, g)
        rows = [l.strip() for l in open(ROOT / "hadur-bench/panel-ram-aims.txt") if not l.startswith("#")]
        names = [l.split(" | ")[0] for l in s.choose(rows, resolved)[0]]
        new = s.lines(names, resolved)
        s.check(names, new, t, g)
        group = [n for n in names if "mov.crowd-copy" in resolved.get(aps_split.bare(n), {})]
        bare = ",".join(k + "=" + v for k, v in s.NEAR.items())
        for n in group:  # a line of its own takes the robot off its group's line
            with self.assertRaises(ValueError):
                s.check(names, [l for l in new if not l.endswith(" " + n)] + [bare + " " + n], t, g)


if __name__ == "__main__":
    unittest.main()
