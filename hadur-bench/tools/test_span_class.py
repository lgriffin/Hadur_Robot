"""BENCH-688: the day's panel and lines of tools/span_class.py."""
import unittest
from pathlib import Path

import aps_split
import own_tables_cfg
import span_class as s

ROOT = Path(__file__).resolve().parent.parent.parent


class SpanClassTest(unittest.TestCase):
    def test_who_still_fires_the_older_gun(self):
        for d in ({}, {"mov.stop-go": "1"}, {"gun.span": "0"}):
            self.assertTrue(s.fires_older_gun(d))
        for d in ({"gun.span": "3"}, {"gun.span": "1"}, {"mov.engine": "2"}, {"mov.glide": "1"}):
            self.assertFalse(s.fires_older_gun(d))

    def test_robots_that_moved_on_are_dropped_and_the_rest_keep_their_settings(self):
        rows = ["a.A 1 | span-class | a.jar", "b.B 1 | span-class | b.jar", "c.C 1 | span-class | c.jar"]
        keep, out = s.choose(rows, {"a.A": {"pow.cap": "2"}, "b.B": {"gun.span": "3"}}, '"c.C 1"')
        self.assertEqual(rows[:1], keep)
        self.assertEqual(["b.B 1", "c.C 1"], [n for n, _ in out])
        self.assertEqual(["pow.cap=2,gun.span=3 a.A 1"], s.lines(["a.A 1"], {"a.A": {"pow.cap": "2"}}))

    def test_on_this_checkout_only_the_gun_differs(self):
        t, g = (ROOT / aps_split.TABLE).read_text(), (ROOT / aps_split.GROUPS).read_text()
        _, resolved = own_tables_cfg.table(t, g)
        rows = [l.strip() for l in open(ROOT / "hadur-bench/panel-span-class.txt") if not l.startswith("#")]
        keep, _ = s.choose(rows, resolved, (ROOT / s.SHIELD).read_text())
        names = [l.split(" | ")[0] for l in keep]
        new = s.lines(names, resolved)
        s.check(names, new, t, g)
        with self.assertRaises(ValueError):
            s.check(names, ["pow.cap=1," + new[0]] + new[1:], t, g)


if __name__ == "__main__":
    unittest.main()
