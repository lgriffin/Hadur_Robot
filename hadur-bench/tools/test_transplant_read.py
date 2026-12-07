"""BENCH-328: tools/transplant_read.py --validate stops the card when a hybrid is far below master."""
import os
import sys
import tempfile
import unittest

sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
import transplant_read  # noqa: E402

HEAD = "arm\topponent\tseed\tok\trounds\tscore_share\tbulletDamage\ttheirBulletDamage\tsurvival_share\tskippedTurns\n"


def write(shares):
    d = tempfile.mkdtemp()
    tsv = os.path.join(d, "arms.tsv")
    with open(tsv, "w", encoding="utf-8") as f:
        f.write(HEAD)
        for arm, share in shares.items():
            for o in ("x.A 1", "x.B 1"):
                for seed in (1, 2):
                    f.write("%s\t%s\t%d\ttrue\t35\t%s\t700\t700\t0.5\t0\n" % (arm, o, seed, share))
    return tsv


class ValidateTest(unittest.TestCase):
    def run_validate(self, shares):
        return transplant_read.main([write(shares), "--validate", "--expect-opps", "2", "--expect-seeds", "2"])

    def test_sound_hybrids_pass(self):
        self.assertEqual(0, self.run_validate({"c": 0.70, "aa": 0.70, "hp": 0.70, "bm": 0.66, "mb": 0.62, "bb": 0.78}))

    def test_a_broken_movement_hybrid_stops_the_card(self):
        self.assertEqual(3, self.run_validate({"c": 0.70, "aa": 0.70, "hp": 0.70, "bm": 0.49, "mb": 0.62, "bb": 0.78}))

    def test_a_broken_gun_hybrid_stops_the_card(self):
        self.assertEqual(3, self.run_validate({"c": 0.70, "aa": 0.70, "hp": 0.70, "bm": 0.66, "mb": 0.45, "bb": 0.78}))


if __name__ == "__main__":
    unittest.main()
