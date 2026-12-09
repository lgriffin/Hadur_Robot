"""Tests for melee_scene.py: where Hadur loses its melee rounds, read from a melee trace."""

import gzip
import os
import tempfile
import unittest

import melee_scene

US, A, B = "hadur117.Hadur 3.26", "a.A 1", "b.B 1"


def rec(rnd, turn, robots, bullets=()):
    return "T,%d,%d,%s,%s\n" % (rnd, turn, ",".join("%s:%.1f:%.1f:%.4f:%.1f:%.1f:%d" % r for r in robots),
                                "|".join("%s:%.1f:%.1f:%.4f:%.2f" % b for b in bullets))


def run(lines, top=None):
    with tempfile.TemporaryDirectory() as d:
        os.makedirs(os.path.join(d, "b1"))
        with gzip.open(os.path.join(d, "b1", "trace.log.gz"), "wt") as f:
            f.write("".join(lines))
        import collections
        st = collections.Counter()
        melee_scene.battle(os.path.join(d, "b1", "trace.log.gz"), "hadur117.Hadur", top, st)
        return st


class MeleeSceneTest(unittest.TestCase):
    def test_angle_between_the_enemies(self):
        me = (US, 500, 500, 0, 0, 100, True)
        self.assertAlmostEqual(90.0, melee_scene.angle_between(me, (A, 700, 500), (B, 500, 700)), places=6)
        self.assertEqual(0, melee_scene.band_of(10))
        self.assertEqual(2, melee_scene.band_of(120))

    def test_a_round_won_after_a_duel_and_a_death_with_two_left(self):
        # Round 1: Hadur outlives both, the duel starts with A left at tick 2. Round 2: Hadur dies with A and B alive.
        lines = [
            rec(1, 1, [(US, 100, 100, 0, 0, 80, True), (A, 300, 100, 0, 0, 50, True), (B, 100, 300, 0, 0, 40, True)]),
            rec(1, 2, [(US, 100, 100, 0, 0, 80, True), (A, 300, 100, 0, 0, 50, True), (B, 100, 300, 0, 0, 0, False)]),
            rec(1, 3, [(US, 100, 100, 0, 0, 80, True), (A, 300, 100, 0, 0, 0, False), (B, 100, 300, 0, 0, 0, False)]),
            rec(2, 1, [(US, 100, 100, 0, 0, 5, True), (A, 300, 100, 0, 0, 50, True), (B, 100, 300, 0, 0, 40, True)]),
            rec(2, 2, [(US, 100, 100, 0, 0, 0, False), (A, 300, 100, 0, 0, 50, True), (B, 100, 300, 0, 0, 40, True)]),
        ]
        st = run(lines)
        self.assertEqual(2, st["rounds"])
        self.assertEqual(1, st["won"])
        self.assertEqual(1, st["lost_three"])
        self.assertEqual(1, st["duel_n_a.A"])
        self.assertEqual(1, st["duel_won_a.A"])
        self.assertEqual(80.0, st["duel_me_a.A"])
        self.assertEqual(2, st["ticks2"], "two ticks with the enemies 90 degrees apart")

    def test_report_reads_the_premise(self):
        import collections
        st = collections.Counter({"rounds": 10, "ticks0": 1000, "dmg0": 10.0, "ticks2": 1000, "dmg2": 20.0})
        text = melee_scene.report(st, 1, "hadur117.Hadur")
        self.assertIn("**MET** (ratio 2.00)", text)
        st["dmg2"] = 11.0
        self.assertIn("**NOT MET**", melee_scene.report(st, 1, "hadur117.Hadur"))

    def test_zero_narrow_damage_is_still_a_verdict(self):
        import collections
        st = collections.Counter({"rounds": 10, "ticks0": 1000, "dmg0": 0.0, "ticks2": 1000, "dmg2": 20.0})
        self.assertIn("**MET**", melee_scene.report(st, 1, "hadur117.Hadur"))
        st["dmg2"] = 0.0
        self.assertIn("no signal", melee_scene.report(st, 1, "hadur117.Hadur"))

    def test_a_round_that_ends_with_others_alive_is_its_own_fate(self):
        lines = [rec(1, 1, [(US, 100, 100, 0, 0, 80, True), (A, 300, 100, 0, 0, 50, True)]),
                 rec(1, 2, [(US, 100, 100, 0, 0, 80, True), (A, 300, 100, 0, 0, 50, True)])]
        st = run(lines)
        self.assertEqual(1, st["ended_alive"])
        self.assertEqual(0, st["won"])


if __name__ == "__main__":
    unittest.main()
