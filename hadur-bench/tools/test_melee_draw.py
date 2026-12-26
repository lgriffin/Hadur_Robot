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
        # Turn 1: A fires north at B; turn 2: B fires south at A, so A last fired one turn before B's shot.
        text = rec(0, 1, robots, [(A, 100.0, 111.0, 0.0, 3.0)])
        text += rec(0, 2, robots, [(A, 100.0, 122.0, 0.0, 3.0), (B, 100.0, 589.0, math.pi, 3.0)])
        with tempfile.TemporaryDirectory() as d:
            path = os.path.join(d, "trace.log.gz")
            with gzip.open(path, "wt", encoding="utf-8") as f:
                f.write(text)
            stats = collections.defaultdict(lambda: collections.defaultdict(lambda: collections.Counter()))
            melee_draw.battle(path, stats)
        # B's shot at A: A stood nearest to B and had fired the turn before (fired within 4 turns).
        self.assertEqual(1, stats["a.A"][(0, 0)]["aimed"])
        self.assertEqual(1, stats["a.A"][(0, 0)]["n"])

    def test_a_shot_outside_the_aim_cutoff_still_counts_in_every_denominator(self):
        robots = [(A, 100, 100, 0, 0, 100, 1), (B, 100, 600, 0, 0, 100, 1), (C, 900, 100, 0, 0, 100, 1)]
        text = rec(0, 1, robots, [(C, 100.0, 100.0 + 11.0, math.pi, 3.0)])
        text += rec(0, 2, robots, [(C, 100.0, 100.0, math.pi, 3.0), (C, 900.0, 111.0, 0.0, 3.0)])
        with tempfile.TemporaryDirectory() as d:
            path = os.path.join(d, "trace.log.gz")
            with gzip.open(path, "wt", encoding="utf-8") as f:
                f.write(text)
            stats = collections.defaultdict(lambda: collections.defaultdict(lambda: collections.Counter()))
            melee_draw.battle(path, stats)
        total = sum(c["n"] for per in stats.values() for c in per.values())
        self.assertGreaterEqual(total, 2)

    def test_crossing_bullets_of_one_owner_are_not_new_shots(self):
        old = [("c.C 1", 100.0, 100.0, 0.0, 3.0), ("c.C 1", 100.0, 111.0, math.pi, 3.0)]
        now = [melee_draw.step(b) for b in old]
        self.assertEqual([], melee_draw.fires(old, now))

    def test_bin_of_edges(self):
        self.assertEqual(0, melee_draw.bin_of(4))
        self.assertEqual(1, melee_draw.bin_of(5))
        self.assertEqual(1, melee_draw.bin_of(12))
        self.assertEqual(2, melee_draw.bin_of(13))


if __name__ == "__main__":
    unittest.main()
