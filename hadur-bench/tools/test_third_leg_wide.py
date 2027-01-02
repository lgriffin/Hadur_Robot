"""BENCH-683: the start rule and the day's panel of tools/third_leg_wide.py."""
import os
import tempfile
import unittest

import third_leg_wide as w


def scan(robots, gain):
    f = tempfile.NamedTemporaryFile("w", suffix=".tsv", delete=False)
    f.write("arm\topponent\tseed\tok\tscore_share\n")
    for r in range(robots):
        for s in range(4):
            wob = 0.001 * ((r + s) % 3)
            for arm, x in (("c", 0.0), ("aa", 0.001), ("tl", gain + wob)):
                f.write("%s\tr.R%d 1\t%d\ttrue\t%.4f\n" % (arm, r, s, 0.8 + x))
    f.close()
    return f.name


class ThirdLegWideTest(unittest.TestCase):
    def verdict(self, robots, gain):
        p = scan(robots, gain)
        try:
            return w.clearly_worse(p)[0]
        finally:
            os.unlink(p)

    def test_a_clear_loss_stops_the_card(self):
        self.assertTrue(self.verdict(20, -0.02))

    def test_a_level_read_or_a_gain_plays(self):
        self.assertFalse(self.verdict(20, 0.0))
        self.assertFalse(self.verdict(20, 0.02))

    def test_no_scan_or_a_handful_of_robots_is_no_evidence(self):
        self.assertFalse(w.clearly_worse("/no/such/arms.tsv")[0])
        self.assertFalse(self.verdict(9, -0.02))

    def test_only_the_path_mover_plays_the_third_leg(self):
        self.assertTrue(w.plays_third_leg({"mov.engine": "2"}))
        self.assertTrue(w.plays_third_leg({"mov.engine": "2", "mov.stop-go": "0"}))
        for d in ({}, {"mov.engine": "1"}, {"mov.engine": "2", "mov.glide": "1"}, {"mov.engine": "2", "mov.stop-go": "1"}, {"mov.engine": "2", "mov.ghost": "1"}):
            self.assertFalse(w.plays_third_leg(d))


if __name__ == "__main__":
    unittest.main()
