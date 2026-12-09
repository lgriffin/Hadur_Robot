"""BENCH-356: tools/speed_profile.py reads our speed while an enemy bullet is in the air."""
import os
import sys
import tempfile
import unittest

sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
import speed_profile as sp  # noqa: E402


class SpeedProfileTest(unittest.TestCase):
    def test_features(self):
        # full speed, then brakes to a stop, then reverses
        v = {t: x for t, x in enumerate([8, 8, 8, 6, 4, 2, 0, -2, -4, -6, -8])}
        f = sp.features(v, 2, 8)
        self.assertEqual(f["fire"], 8)
        self.assertEqual(f["rev"], 1.0)
        self.assertEqual(f["first5_change"], 1.0)
        self.assertAlmostEqual(f["full"], 2 / 9)
        self.assertAlmostEqual(f["stopped"], 1 / 9)
        self.assertAlmostEqual(f["pre"], 8.0)

    def test_steady_flight_does_not_change(self):
        v = {t: 8.0 for t in range(30)}
        f = sp.features(v, 10, 12)
        self.assertEqual((f["rev"], f["first5_change"], f["brake"], f["full"]), (0.0, 0.0, 0.0, 1.0))

    def test_acceleration_and_two_samples(self):
        v = {t: x for t, x in enumerate([0, 0, 2, 4, 6, 8, 8, 8])}
        self.assertEqual(sp.features(v, 1, 6)["first5_change"], 1.0)
        self.assertIsNotNone(sp.features({4: 8.0, 5: 8.0}, 4, 1))

    def test_first5_excludes_fire_tick(self):
        v = {t: x for t, x in enumerate([8, 0, 0, 0, 0, 0, 0, 0])}
        f = sp.features(v, 0, 7)
        self.assertEqual(f["first5"], 0.0)
        self.assertEqual(f["fire"], 8)

    def test_paired_means(self):
        acc = {("a", "c", "hit", "mean"): [1, 1.0], ("b", "c", "hit", "mean"): [1, 9.0],
               ("a", "bb", "hit", "mean"): [1, 3.0]}
        self.assertEqual(sp.means(acc, "bb", "hit", "mean", ["a", "b"], "c"), 3.0)
        self.assertEqual(sp.means(acc, "c", "hit", "mean", ["a", "b"], "bb"), 1.0)

    def test_missing_ticks(self):
        self.assertIsNone(sp.features({0: 8.0}, 0, 5))

    def test_markdown(self):
        acc = {}
        for arm, x in (("c", 4.0), ("bb", 5.0)):
            for outcome in ("all", "hit", "miss"):
                for feat in sp.FEATURES:
                    acc[("o.A_1", arm, outcome, feat)] = [10, 10 * x]
        path = os.path.join(tempfile.mkdtemp(), "out.md")
        sp.write_md(path, acc, "c")
        with open(path, encoding="utf-8") as f:
            text = f.read()
        self.assertIn("| mean | 4.000 | 5.000 | +1.000 |", text)


if __name__ == "__main__":
    unittest.main()
