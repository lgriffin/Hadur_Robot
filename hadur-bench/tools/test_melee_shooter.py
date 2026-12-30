"""Tests for melee_shooter.py: a robot's own crowd shots by fire distance, read from a melee trace."""

import collections
import gzip
import math
import os
import tempfile
import unittest

import melee_shooter

A, B, C = "a.A 1", "b.B 1", "c.C 1"


def rec(rnd, turn, robots, bullets):
    return "T,%d,%d,%s,%s\n" % (rnd, turn, ",".join("%s:%.1f:%.1f:%.4f:%.1f:%.1f:%d" % r for r in robots),
                                "|".join("%s:%.1f:%.1f:%.4f:%.2f" % b for b in bullets))


class MeleeShooterTest(unittest.TestCase):
    def test_a_shot_is_counted_for_its_shooter_in_the_band_of_its_target_distance(self):
        robots = [(A, 100, 100, 0, 0, 100, 1), (B, 100, 400, 0, 0, 100, 1), (C, 900, 900, 0, 0, 100, 1)]
        # Turn 1: A fires north at B, 300 px away; the bullet is first seen one turn later.
        text = rec(0, 1, robots, [(A, 100.0, 111.0, 0.0, 3.0)])
        text += rec(0, 2, robots, [(A, 100.0, 122.0, 0.0, 3.0)])
        with tempfile.TemporaryDirectory() as d:
            path = os.path.join(d, "trace.log.gz")
            with gzip.open(path, "wt", encoding="utf-8") as f:
                f.write(text)
            stats = collections.defaultdict(collections.Counter)
            melee_shooter.battle(path, stats)
        self.assertEqual(1, stats["a.A"]["shots"])
        self.assertEqual(1, stats["a.A"]["shots b%d" % melee_shooter.band(300)])
        self.assertEqual(0, stats["b.B"]["shots"])

    def test_band_edges(self):
        self.assertEqual(0, melee_shooter.band(49.9))
        self.assertEqual(1, melee_shooter.band(50))
        self.assertEqual(7, melee_shooter.band(10000))


if __name__ == "__main__":
    unittest.main()
