"""BENCH-690: tools/day_lines.py against the committed card and the tables of this checkout."""
import sys
import unittest
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent))
import aps_split  # noqa: E402
import day_lines  # noqa: E402
import own_tables_cfg  # noqa: E402

BENCH = Path(__file__).resolve().parent.parent


class DayLinesTest(unittest.TestCase):
    def test_drops(self):
        panel = ["a.A 1 | holder | a.jar", "b.B 1 | pass | b.jar", "c.C 1 | pass | c.jar", "d.D 1 | holder | d.jar"]
        keys = day_lines.keys_of(["x=1 a.A 1", "gun.pass=1 b.B 1", "gun.pass=1 c.C 1", "x=1 d.D 1"])
        master = {aps_split.bare(n): d for n, d in (("a.A 1", {"x": "1"}), ("b.B 1", {"mov.engine": "2"}), ("d.D 1", {"mov.engine": "2"}))}
        keep, out = day_lines.choose(panel, keys, master)
        self.assertEqual([panel[2], panel[3]], keep)
        self.assertEqual(["a.A 1", "b.B 1"], [n for n, _ in out])
        self.assertEqual(["mov.engine=2,x=1 d.D 1"], day_lines.lines(["d.D 1"], keys, master))

    def test_panel_and_settings_must_match(self):
        with self.assertRaises(ValueError):
            day_lines.choose(["a.A 1 | pass | a.jar"], day_lines.keys_of(["x=1 b.B 1"]), {})

    def test_only_the_settings_differ_on_this_checkout(self):
        t, g = [(BENCH.parent / p).read_text() for p in (aps_split.TABLE, aps_split.GROUPS)]
        _, resolved = own_tables_cfg.table(t, g)
        keys = day_lines.keys_of(day_lines.rows(BENCH / "plans/lines-jan2-keys.txt"))
        keep, _ = day_lines.choose(day_lines.rows(BENCH / "panel-lines-jan2.txt"), keys, resolved)
        names = [l.split(" | ")[0] for l in keep]
        new = day_lines.lines(names, keys, resolved)
        if names:
            day_lines.check(names, keys, new, t, g)
            with self.assertRaises(ValueError):
                day_lines.check(names, keys, new + ["gun.pass=1 no.such.Robot 1.0"], t, g)


if __name__ == "__main__":
    unittest.main()
