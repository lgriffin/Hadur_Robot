"""Tests for cover_read.py: python3 -m unittest discover -s hadur-bench/tools -p test_cover_read.py"""
import math
import unittest

import cover_read


def bullet(born, x, y, heading, power):
    return {'born': born, 'path': [(born, x, y)], 'h': heading, 'p': power}


class CoverErrorTest(unittest.TestCase):
    def test_a_shot_aimed_at_the_meeting_point_has_no_error(self):
        enemy = bullet(0, 0.0, 0.0, 0.0, 0.1)            # flies north at 19.7 px a tick
        ours = bullet(2, 197.0, 236.4, -math.pi / 2, 0.1)  # due east of its tick-12 point, 10 ticks away
        err, tick = cover_read.cover_error(enemy, [ours], 20)
        self.assertEqual(2, tick)
        self.assertLess(err, 0.02)

    def test_a_meeting_after_the_enemy_bullet_ended_does_not_count(self):
        enemy = bullet(0, 0.0, 0.0, 0.0, 0.1)
        ours = bullet(2, 197.0, 236.4, -math.pi / 2, 0.1)   # meets it at tick 12
        self.assertIsNone(cover_read.cover_error(enemy, [ours], 8))
        self.assertIsNotNone(cover_read.cover_error(enemy, [ours], 12))

    def test_a_shot_from_before_the_enemy_bullet_is_ignored(self):
        enemy = bullet(5, 0.0, 0.0, 0.0, 0.1)
        ours = bullet(2, 197.0, 236.4, -math.pi / 2, 0.1)
        self.assertIsNone(cover_read.cover_error(enemy, [ours], 40))


class MovementTest(unittest.TestCase):
    def setUp(self):
        cover_read.STATE.clear()

    def flight(self, states):
        """We sit due north of the origin; states are (heading, velocity) a tick, east being positive lateral."""
        tb = {}
        for t, (h, v) in enumerate(states):
            cover_read.STATE[(0, t)] = (h, v)
            tb[t] = ((0.0, 300.0), (0.0, 0.0))
        return tb

    def reversals(self, states):
        tb = self.flight(states)
        return cover_read.movement(bullet(0, 0.0, 0.0, 0.0, 0.1), 0, tb, None, len(states) - 1)

    def test_a_radial_tick_between_two_sideways_ticks_is_not_a_reversal(self):
        east, north = math.pi / 2, 0.0
        rev, drift = self.reversals([(east, 8), (north, 8), (east, 8)])
        self.assertEqual(0, rev)
        self.assertIsNone(drift)

    def test_a_change_of_side_is_one_reversal(self):
        east = math.pi / 2
        self.assertEqual(1, self.reversals([(east, 8), (east, 0), (east, -8), (east, -8)])[0])

    def test_reversals_are_counted_without_a_shot_of_ours(self):
        east = math.pi / 2
        self.assertEqual(2, self.reversals([(east, 8), (east, -8), (east, 8)])[0])


class BattleIntervalTest(unittest.TestCase):
    def test_mean_and_two_standard_errors(self):
        mean, half = cover_read.battle_interval([20.0, 24.0, 28.0])
        self.assertAlmostEqual(24.0, mean)
        self.assertAlmostEqual(2.0 * 4.0 / math.sqrt(3), half)

    def test_one_battle_has_no_interval(self):
        mean, half = cover_read.battle_interval([20.0])
        self.assertEqual(20.0, mean)
        self.assertTrue(math.isnan(half))


if __name__ == '__main__':
    unittest.main()
