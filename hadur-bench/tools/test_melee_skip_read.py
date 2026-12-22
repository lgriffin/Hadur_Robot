import os
import sys
import tempfile
import unittest

sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
import melee_skip_read as m

HEAD = "round,place,fielded,duelOpponent,duelWon,sentryHitsTaken,sentryHitsGiven,skippedTurns,deathTick"


def battle(root, rel, rounds, log_lines):
    d = os.path.join(root, rel)
    os.makedirs(d)
    with open(os.path.join(d, "rounds.csv"), "w") as f:
        f.write(HEAD + "\n" + "\n".join("%d,3,10,-,-,0,0,%d,500" % r for r in rounds) + "\n")
    with open(os.path.join(d, "hadur.log"), "w") as f:
        f.write("\n".join(log_lines) + "\n")


class MeleeSkipReadTest(unittest.TestCase):
    def test_suite_layout_rounds_start_and_raises(self):
        with tempfile.TemporaryDirectory() as t:
            # round 1 has no console lines at all and still counts as a completed round
            battle(t, "F01/battles/melee-1", [(0, 2), (1, 0), (30, 1)], [
                "0,12,WARNING: Turn skipped at 5",      # harvested at turn 12, skipped turn 5: a start skip
                "0,40,WARNING: Turn skipped at 40",
                "0,41,P,0,41,budget,1.0000,-,level-1",
                "0,42,P,0,42,budget,0.0000,-,level-0",
                "30,11,WARNING: Turn skipped at 11",     # turn 11: not a start skip
            ])
            n, tot = m.read_arm(t)
            self.assertEqual(n, 1)
            self.assertEqual(tot["skips"], 3)
            self.assertEqual(tot["r0-4"], 2)
            self.assertEqual(tot["n0-4"], 2)
            self.assertEqual(tot["r25+"], 1)
            self.assertEqual(tot["n25+"], 1)
            self.assertEqual(tot["start"], 1)
            self.assertEqual(tot["raises"], 1)

    def test_single_field_layout_table_and_empty(self):
        with tempfile.TemporaryDirectory() as t:
            battle(t, "battles/melee-1", [(0, 1)], ["0,50,WARNING: Turn skipped at 50"])
            out = os.path.join(t, "r.md")
            self.assertEqual(m.main(["--out", out, "aa=" + t]), 0)
            self.assertIn("| aa | 1 | 1.0 | 1.00 / - / - / - | 0.0 | 0.0 |", open(out).read())
            self.assertEqual(m.main(["--out", out, "x=" + os.path.join(t, "none")]), 1)


class SlotFilterTest(unittest.TestCase):
    def test_max_slot_and_same_battles(self):
        with tempfile.TemporaryDirectory() as t:
            old = os.path.join(t, "old")
            new = os.path.join(t, "new")
            for k in (1, 2, 3, 4):
                battle(old, "F01/battles/melee-%d" % k, [(0, k)], [])
            for k in (1, 2):
                battle(new, "F01/battles/melee-%d" % k, [(0, 0)], [])
            n, tot = m.read_arm(old, 2)
            self.assertEqual(n, 2)
            self.assertEqual(tot["skips"], 3)
            out = os.path.join(t, "r.md")
            self.assertEqual(m.main(["--out", out, "--same-battles", "now=" + new, "before=" + old]), 1)
            self.assertEqual(m.main(["--out", out, "--same-battles", "--max-slot", "2", "now=" + new, "before=" + old]), 0)
            self.assertIn("| before | 2 | 1.5 |", open(out).read())


if __name__ == "__main__":
    unittest.main()
