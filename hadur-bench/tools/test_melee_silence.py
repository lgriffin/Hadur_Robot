"""Tests for melee_silence.py: a melee's final duels by survivor and build, read from the arms' reports (BENCH-366)."""

import os
import tempfile
import unittest

import melee_silence


def report(arm, fields):
    """A MeleeRunner report with one section a field: (name, aps, share, [(opponent, rounds, won)])."""
    out = ["# Melee bench", ""]
    for name, aps, share, duels in fields:
        out += ["## Melee bench: %s" % name, "",
                "hadur117.Hadur 3.26%s against 9 opponents at once, 35 rounds per battle, 12 battles, 1000x1000." % arm,
                "", "| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |",
                "|---|---|---|---|---|---|",
                "| %.1f | 90.1 | 240 / 420 | 1.90 | %.1f%% | 66540 |" % (aps, share), "",
                "| Robot | Mean place | Mean score share | Firsts |", "|---|---|---|---|",
                "| hadur117.Hadur 3.26%s | 1.2 | %.1f%% | 240 |" % (arm, share), "",
                "Rounds that ended as a duel (Hadur and one other left):", "",
                "| Last opponent | Rounds | Hadur won |", "|---|---|---|"]
        out += ["| %s | %d | %d%% |" % d for d in duels]
        out += ["", "Hadur died in 180 of 420 rounds, at a mean tick of 1389.", ""]
    return "\n".join(out) + "\n"


class MeleeSilenceTest(unittest.TestCase):

    def setUp(self):
        self.dir = tempfile.TemporaryDirectory()
        self.addCleanup(self.dir.cleanup)

    def write(self, arm, fields):
        path = os.path.join(self.dir.name, "melee-silence-%s.md" % arm)
        with open(path, "w", encoding="utf-8") as f:
            f.write(report(arm, fields))
        return path

    def test_reads_each_field_and_its_duel_table(self):
        path = self.write("aa", [("F04", 69.5, 18.6, [("aaa.r.ScalarR 0.005g.047", 270, 30), ("mz.Other 1", 9, 89)]),
                                 ("F01", 69.7, 19.2, [("voidious.Diamond 1.8.28", 264, 64)])])
        fields = melee_silence.read_report(path)
        self.assertEqual(sorted(fields), ["F01", "F04"])
        self.assertEqual(fields["F04"]["duels"]["aaa.r.ScalarR 0.005g.047"], (270, 30.0))
        self.assertAlmostEqual(fields["F04"]["aps"], 69.5)
        self.assertAlmostEqual(fields["F01"]["share"], 19.2)
        self.assertNotIn("hadur117.Hadur 3.26aa", fields["F04"]["duels"])

    def test_a_survivor_matches_by_name_without_its_version(self):
        fields = melee_silence.read_report(self.write("aa", [
            ("F31", 66.7, 17.2, [("abc.Shadow 3.84i", 130, 61), ("abc.ShadowTeam 1.0", 4, 50)])]))
        self.assertEqual(melee_silence.find(fields, "abc.Shadow"), ("F31", "abc.Shadow 3.84i", 130, 61.0))
        self.assertIsNone(melee_silence.find(fields, "ags.Glacier"))

    def test_rows_pair_the_arms_and_pool_the_wins(self):
        aa = self.write("aa", [("F04", 69.5, 18.6, [("aaa.r.ScalarR 0.005g.047", 200, 30)]),
                               ("F01", 69.7, 19.2, [("voidious.Diamond 1.8.28", 100, 60)])])
        qh = self.write("qh", [("F04", 70.5, 18.1, [("aaa.r.ScalarR 0.005g.047", 200, 45)]),
                               ("F01", 69.0, 18.5, [("voidious.Diamond 1.8.28", 100, 60)])])
        reports = {"aa": melee_silence.read_report(aa), "qh": melee_silence.read_report(qh)}
        table, pooled = melee_silence.rows(reports, ["aaa.r.ScalarR", "voidious.Diamond", "ags.Glacier"])
        self.assertEqual(len(table), 6)
        self.assertEqual(table[1][:5], ("aaa.r.ScalarR 0.005g.047", "F04", "qh", 200, 45.0))
        self.assertEqual(table[4][1:4], ("-", "aa", 0))
        self.assertEqual(pooled["aa"][0], 300)
        self.assertAlmostEqual(pooled["aa"][1], 120.0)
        self.assertAlmostEqual(pooled["qh"][1], 150.0)

    def test_the_written_read_names_every_arm_and_the_pooled_difference(self):
        aa = self.write("aa", [("F04", 69.5, 18.6, [("aaa.r.ScalarR 0.005g.047", 200, 30)])])
        qh = self.write("qh", [("F04", 70.5, 18.1, [("aaa.r.ScalarR 0.005g.047", 200, 45)])])
        out = os.path.join(self.dir.name, "duels.md")
        self.assertEqual(melee_silence.main(["--arm", "aa=" + aa, "--arm", "qh=" + qh,
                                             "--survivors", "aaa.r.ScalarR", "--out", out, "--title", "T"]), 0)
        with open(out, encoding="utf-8") as f:
            text = f.read()
        self.assertTrue(text.startswith("# T\n"))
        self.assertIn("| aaa.r.ScalarR 0.005g.047 | F04 | qh | 200 | 45% | 70.5 | 18.1% |", text)
        self.assertIn("| aa | 200 | 30.0% | - |", text)
        self.assertIn("| qh | 200 | 45.0% | +15.0 |", text)


if __name__ == "__main__":
    unittest.main()
