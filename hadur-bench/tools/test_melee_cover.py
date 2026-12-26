"""Tests for melee_cover.py: bullets that meet bullets in the melee crowd, read from a melee trace."""

import collections
import gzip
import math
import os
import tempfile
import unittest

import melee_cover

A, B, C = "a.A 1", "b.B 1", "c.C 1"


def rec(rnd, turn, robots, bullets):
    return "T,%d,%d,%s,%s\n" % (rnd, turn, ",".join("%s:%.1f:%.1f:%.4f:%.1f:%.1f:%d" % r for r in robots),
                                "|".join("%s:%.1f:%.1f:%.4f:%.2f" % b for b in bullets))


class MeleeCoverTest(unittest.TestCase):
    def read(self, text):
        with tempfile.TemporaryDirectory() as d:
            path = os.path.join(d, "trace.log.gz")
            with gzip.open(path, "wt", encoding="utf-8") as f:
                f.write(text)
            stats = collections.defaultdict(lambda: collections.Counter())
            melee_cover.battle(path, stats)
            return stats

    def test_two_bullets_gone_together_mid_field_are_a_meeting_and_on_course_when_aimed_at_the_other(self):
        robots = [(A, 100, 500, 0, 0, 100, 1), (B, 900, 500, 0, 0, 100, 1), (C, 500, 100, 0, 0, 100, 1)]
        # A fires east at B, B fires west at A, both power 3 (speed 11); they close from 40 px apart and vanish.
        b1 = (A, 480.0, 500.0, math.pi / 2, 3.0)
        b2 = (B, 520.0, 500.0, -math.pi / 2, 3.0)
        text = rec(0, 1, robots, [b1, b2]) + rec(0, 2, robots, [])
        s = self.read(text)
        self.assertEqual(1, s["a.A"]["meet"])
        self.assertEqual(1, s["b.B"]["meet"])
        # B's bullet runs on towards A, whose position it passes: on course for A; A's likewise for B.
        self.assertEqual(1, s["a.A"]["on_course"])

    def test_a_bullet_that_reaches_a_robot_is_not_a_meeting(self):
        robots = [(A, 100, 500, 0, 0, 100, 1), (B, 500, 500, 0, 0, 100, 1), (C, 500, 100, 0, 0, 100, 1)]
        b1 = (A, 480.0, 500.0, math.pi / 2, 3.0)
        b2 = (C, 520.0, 520.0, math.pi / 2, 3.0)
        s = self.read(rec(0, 1, robots, [b1, b2]) + rec(0, 2, robots, []))
        self.assertEqual(0, s["a.A"]["meet"])


if __name__ == "__main__":
    unittest.main()
