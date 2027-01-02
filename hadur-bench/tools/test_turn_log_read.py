"""Tests for turn_log_read.py (BENCH-617): python3 -m unittest discover -s hadur-bench/tools -p test_turn_log_read.py"""
import os
import tempfile
import unittest

import turn_log_read as t


class TurnLogReadTest(unittest.TestCase):
    LOG = [
        "0,10,TURNT,0,10,1000,3200,3100",            # long in the core call
        "0,11,SYSTEM: Hadur 1.0 skipped turn 11",
        "0,12,SYSTEM: Hadur 1.0 skipped turn 12",     # same run: not a first skip
        "0,40,TURNT,0,40,2000,4000,300",              # long outside the core call
        "0,41,SYSTEM: Hadur 1.0 skipped turn 41",
        "1,7,SYSTEM: Hadur 1.0 skipped turn 7",       # nothing long logged
        "1,9,TURNT,1,9,3000,900,850",                 # over 0.8 ms but not long
        "1,500,TURNS,1,500,1000,150000",
    ]

    def test_first_skips_are_classed_and_runs_counted_once(self):
        turns, micros, over, skips, kinds = t.battle(self.LOG)
        self.assertEqual((1000, 150000, 2, 4), (turns, micros, over, skips))
        self.assertEqual({t.CORE: 1, t.OUTSIDE: 1, t.STALL: 1}, dict(kinds))

    def test_table_per_arm_from_a_work_directory(self):
        d = tempfile.mkdtemp()
        for name, arm in (("x-1-cl", "cl"), ("x-1-sl", "sl"), ("x-2-c", "c")):
            b = os.path.join(d, "battles", name)
            os.makedirs(b)
            with open(os.path.join(b, "arm-row.tsv"), "w") as f:
                f.write(arm + "\trobot\topp\n")
            with open(os.path.join(b, "hadur.log"), "w") as f:
                f.write("\n".join(self.LOG if arm != "c" else ["0,1,V,1"]) + "\n")
        out = os.path.join(d, "turns.md")
        self.assertEqual(0, t.main([d, "--out", out]))
        with open(out) as f:
            text = f.read()
        self.assertIn("| cl | 1 | 150 | 2.0 | 4.0 | 3 | 33% | 33% | 33% |", text)
        self.assertIn("| sl | 1 |", text)
        self.assertNotIn("| c |", text)

    def test_by_robot_compares_the_arm_with_the_slower_control(self):
        d = tempfile.mkdtemp()
        for opp, arm, micros in (("A", "c", 100000), ("A", "aa", 200000), ("A", "hk", 220000), ("B", "c", 100000)):
            b = os.path.join(d, "battles", opp + arm)
            os.makedirs(b)
            with open(os.path.join(b, "arm-row.tsv"), "w") as f:
                f.write(arm + "\trobot\t" + opp + "\n")
            with open(os.path.join(b, "hadur.log"), "w") as f:
                f.write("1,500,TURNS,1,500,1000,%d\n" % micros)
        out = os.path.join(d, "turns.md")
        self.assertEqual(0, t.main([d, "--out", out, "--by-robot", "hk", "--controls", "c,aa"]))
        with open(out) as f:
            text = f.read()
        self.assertIn("| A | 100 | 200 | 220 | +10.0% |", text)
        self.assertIn("Left out for a missing arm: 1.", text)

    def test_skips_are_split_by_when_they_fell(self):
        at = [(0, 5), (0, 6), (0, 90)] + [(2, t) for t in range(10, 16)] + [(3, 8)]
        self.assertEqual([2, 1, 1, 6], t.phase(["%d,1,SYSTEM: Hadur 1.0 skipped turn %d" % a for a in at]))


if __name__ == "__main__":
    unittest.main()
