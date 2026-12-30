"""Tests for room_select.py and hold_read.py --all-arms (BENCH-619): python3 -m unittest discover -s hadur-bench/tools -p test_room_select.py"""
import os
import tempfile
import unittest

import hold_read
import room_select

HEADER = "arm\topponent\tseed\tok\tscore_share\tskippedTurns"
ARMS = """# s1
c | hadur117.Hadur 3.27.1 | bisect/hadur117.Hadur_3.27.1.jar
arm1 | hadur117.Hadur 3.27.1rm1 | bisect/hadur117.Hadur_3.27.1rm1.jar
arm2 | hadur117.Hadur 3.27.1rm2 | bisect/hadur117.Hadur_3.27.1rm2.jar
arm3 | hadur117.Hadur 3.27.1rm3 | bisect/hadur117.Hadur_3.27.1rm3.jar
"""


def write(d, name, text):
    p = os.path.join(d, name)
    with open(p, "w") as f:
        f.write(text)
    return p


def table(d, cells):
    rows = [HEADER]
    for arm, vals in cells.items():
        rows += ["\t".join(map(str, (arm, "r", i, "true", v / 100.0, 5))) for i, v in enumerate(vals, 1)]
    return write(d, "arms.tsv", "\n".join(rows) + "\n")


class RoomSelectTest(unittest.TestCase):
    def test_takes_the_two_best_above_the_floor(self):
        d = tempfile.mkdtemp()
        base = [50.0] * 16
        t = table(d, {"c": base, "arm1": [52.0] * 16, "arm2": [50.3] * 16, "arm3": [51.0] * 16})
        arms = write(d, "s1.arms", ARMS)
        self.assertEqual(0, room_select.main([t, "--arms", arms, "--out-arms", os.path.join(d, "o.arms"), "--out-tsv", os.path.join(d, "o.tsv")]))
        out = open(os.path.join(d, "o.arms")).read()
        self.assertIn("\nc | ", "\n" + out)
        self.assertIn("aa | hadur117.Hadur 3.27.1aa | bisect/hadur117.Hadur_3.27.1aa.jar", out)
        self.assertIn("arm1 | ", out)
        self.assertIn("arm3 | ", out)
        self.assertNotIn("arm2 | ", out, "a lead under 0.5 is not taken")
        self.assertIn("arm2\t16\t0.30\t16\tno", open(os.path.join(d, "o.tsv")).read())

    def test_no_pick_leaves_the_stage_empty(self):
        d = tempfile.mkdtemp()
        t = table(d, {"c": [50.0] * 16, "arm1": [49.0] * 16, "arm2": [50.0] * 16, "arm3": [50.2] * 16})
        arms = write(d, "s1.arms", ARMS)
        self.assertEqual(0, room_select.main([t, "--arms", arms, "--out-arms", os.path.join(d, "o.arms"), "--out-tsv", os.path.join(d, "o.tsv")]))
        self.assertEqual(0, os.path.getsize(os.path.join(d, "o.arms")))

    def test_an_arm_with_too_few_pairs_is_not_taken(self):
        d = tempfile.mkdtemp()
        t = table(d, {"c": [50.0] * 16, "arm1": [60.0] * 10, "arm2": [50.0] * 16, "arm3": [50.0] * 16})
        arms = write(d, "s1.arms", ARMS)
        room_select.main([t, "--arms", arms, "--out-arms", os.path.join(d, "o.arms"), "--out-tsv", os.path.join(d, "o.tsv")])
        self.assertEqual(0, os.path.getsize(os.path.join(d, "o.arms")))

    def test_count_check(self):
        d = tempfile.mkdtemp()
        t = table(d, {"c": [50.0] * 48, "aa": [50.0] * 48, "arm1": [50.0] * 43})
        arms = write(d, "s2.arms", ARMS.replace("arm2 |", "#x |").replace("arm3 |", "#y |"))
        self.assertEqual(1, room_select.main([t, "--count", "--arms", arms, "--seeds", "48", "--min-ok", "44"]))
        t = table(d, {"c": [50.0] * 48, "arm1": [50.0] * 45})
        self.assertEqual(0, room_select.main([t, "--count", "--arms", arms, "--seeds", "48", "--min-ok", "44"]))


class AllArmsTest(unittest.TestCase):
    def test_all_arms_and_the_99_level(self):
        d = tempfile.mkdtemp()
        noise = [0.4, -0.4, 0.8, -0.8] * 12
        c = [50.0] * 48
        aa = [50.0 + n for n in noise]
        good = [53.0 + n for n in noise]
        weak = [50.6 + n for n in noise]
        t = table(d, {"c": c, "aa": aa, "arm1": good, "arm2": weak})
        out = os.path.join(d, "hold.md")
        self.assertEqual(0, hold_read.main([t, "--all-arms", "--conf", "0.99", "--min-lead", "1.0", "--out", out]))
        text = open(out).read()
        self.assertIn("r / arm1 | 48 |", text)
        self.assertRegex(text, r"r / arm1 .*HOLD")
        self.assertRegex(text, r"r / arm2 .*\| no \|")
        self.assertIn("1 of 2 robots hold", text)
        self.assertGreater(hold_read.tcrit(47, "0.99"), hold_read.tcrit(47, "0.95"))


if __name__ == "__main__":
    unittest.main()


class ReviewFixTest(unittest.TestCase):
    def test_all_failed_arm_is_ranked_with_no_pairs(self):
        r = room_select.rank({"c": {"1": 50.0}, "arm1": {"1": 52.0}}, "c", ["arm1", "arm2"])
        self.assertIn(("arm2", 0, None, 0), r)

    def test_high_skips_block_hold(self):
        d = tempfile.mkdtemp()
        rows = [HEADER]
        for arm, v in (("c", 50.0), ("aa", 50.0), ("arm1", 55.0)):
            for i in range(1, 17):
                sk = 70 if arm == "arm1" else 5
                rows.append("\t".join(map(str, (arm, "r", i, "true", (v + (i % 3) * 0.1) / 100.0, sk))))
        t = write(d, "a.tsv", "\n".join(rows) + "\n")
        hold_read.main([t, "--all-arms", "--conf", "0.99", "--min-lead", "1.0", "--out", os.path.join(d, "o.md")])
        self.assertIn("| HOLD |", open(os.path.join(d, "o.md")).read())
        hold_read.main([t, "--all-arms", "--conf", "0.99", "--min-lead", "1.0", "--max-skips", "60", "--out", os.path.join(d, "o2.md")])
        self.assertNotIn("| HOLD |", open(os.path.join(d, "o2.md")).read())


class VerdictTest(unittest.TestCase):
    def test_a_rejected_arm_is_not_a_hold(self):
        import verdict
        hold = ("# every arm\n\nHOLD = x. 2 of 2 robots hold. Skips.\n\n| robot | a |\n|---|---|\n"
                "| r1 / arm1 | 16 | +3.00 | +1.00 | 16 | +3.00 | +1.00 | HOLD |\n"
                "| r1 / arm2 | 16 | +3.00 | +1.00 | 16 | +3.00 | +1.00 | HOLD |\n")
        host = "# Level\n\nNOT COUNTED: r1 arm arm2: the opponent skips 9.0 turns per 1,000 ticks against 1.0 for c.\n"
        out = verdict.apply(hold, verdict.rejected(host))
        self.assertIn("1 of 2 robots hold", out)
        self.assertIn("| r1 / arm2 | 16 | +3.00 | +1.00 | 16 | +3.00 | +1.00 | NOT COUNTED (opponent skips) |", out)
        self.assertIn("| r1 / arm1 | 16 | +3.00 | +1.00 | 16 | +3.00 | +1.00 | HOLD |", out)
