"""Tests for melee_draw.py: does a melee robot's own firing draw enemy fire onto it, read from a melee trace."""

import collections
import gzip
import math
import os
import tempfile
import unittest

import melee_draw

A, B, C = "a.A 1", "b.B 1", "c.C 1"


def rec(rnd, turn, robots, bullets):
    return "T,%d,%d,%s,%s\n" % (rnd, turn, ",".join("%s:%.1f:%.1f:%.4f:%.1f:%.1f:%d" % r for r in robots),
                                "|".join("%s:%.1f:%.1f:%.4f:%.2f" % b for b in bullets))


class MeleeDrawTest(unittest.TestCase):
    def test_a_shot_at_a_robot_that_fired_within_four_turns_counts_in_the_first_bin(self):
        robots = [(A, 100, 100, 0, 0, 100, 1), (B, 100, 600, 0, 0, 100, 1), (C, 900, 100, 0, 0, 100, 1)]
        # Turn 1: C fires west (at A, 800 px away); turn 2: A fires north at B and B fires south at A.
        text = rec(0, 1, robots, [(C, 889.0, 100.0, -math.pi / 2, 3.0)])
        text += rec(0, 2, robots, [(C, 878.0, 100.0, -math.pi / 2, 3.0), (A, 100.0, 111.0, 0.0, 3.0),
                                   (B, 100.0, 589.0, math.pi, 3.0)])
        with tempfile.TemporaryDirectory() as d:
            path = os.path.join(d, "trace.log.gz")
            with gzip.open(path, "wt", encoding="utf-8") as f:
                f.write(text)
            stats = collections.defaultdict(lambda: collections.defaultdict(lambda: collections.Counter()))
            melee_draw.battle(path, stats)
        # B's shot at A: A stood nearest to B and had been first seen firing on turn 2 itself (fired within 4 turns).
        self.assertEqual(1, stats["a.A"][(0, 0)]["aimed"])
        self.assertEqual(1, stats["a.A"][(0, 0)]["n"])

    def test_bin_of_edges(self):
        self.assertEqual(0, melee_draw.bin_of(4))
        self.assertEqual(1, melee_draw.bin_of(5))
        self.assertEqual(1, melee_draw.bin_of(12))
        self.assertEqual(2, melee_draw.bin_of(13))


if __name__ == "__main__":
    unittest.main()
