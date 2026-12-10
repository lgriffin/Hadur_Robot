"""Tests for melee_silence.py: a melee's final duels by survivor and build, read from the arms' reports (BENCH-366)."""

import os
import tempfile
import unittest

import melee_silence


def report(arm, fields):
    """A MeleeRunner report with one section a field: (name, aps, share, [(opponent, rounds, won)][, failed[, asked]])."""
    out = ["# Melee bench", ""]
    for name, aps, share, duels, *more in fields:
        failed = more[0] if more else 0
        asked = more[1] if len(more) > 1 else 12
        out += ["## Melee bench: %s" % name, "",
                "hadur117.Hadur 3.26%s against 9 opponents at once, 35 rounds per battle, %d battles, 1000x1000."
                % (arm, asked), ""]
        if failed:
            out += ["**%d battle(s) failed.**" % failed, ""]
        out += ["| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |",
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
        self.assertIn("| aaa.r.ScalarR 0.005g.047 | F04 | qh | 12 | 200 | 45% | 70.5 | 18.1% |", text)
        self.assertIn("| aa | 12 | 200 | 30.0% | - |", text)
        self.assertIn("| qh | 12 | 200 | 45.0% | +15.0 |", text)
        self.assertNotIn("Not battle for battle", text)

    def test_a_report_says_how_many_battles_a_field_finished(self):
        fields = melee_silence.read_report(self.write("qh", [
            ("F05", 60.0, 15.0, [("cb.fire.Firestarter 2.0f", 80, 40), ("justin.DemonicRage 3.20d", 50, 50)], 2),
            ("F04", 69.5, 18.6, [("aaa.r.ScalarR 0.005g.047", 200, 30)])]))
        self.assertEqual(melee_silence.finished(fields["F05"]), (10, 12))
        self.assertEqual(melee_silence.finished(fields["F04"]), (12, 12))
        # A field that holds two survivors is counted once.
        fought = melee_silence.battles({"qh": fields}, ["cb.fire.Firestarter", "justin.DemonicRage", "aaa.r.ScalarR"])
        self.assertEqual(fought["qh"], {"F05": (10, 12), "F04": (12, 12)})

    def test_an_arm_that_lost_battles_has_its_difference_marked_and_named(self):
        aa = self.write("aa", [("F04", 69.5, 18.6, [("aaa.r.ScalarR 0.005g.047", 200, 30)]),
                               ("F01", 69.7, 19.2, [("voidious.Diamond 1.8.28", 100, 60)])])
        bb = self.write("bb", [("F04", 69.9, 18.7, [("aaa.r.ScalarR 0.005g.047", 200, 31)]),
                               ("F01", 69.1, 19.0, [("voidious.Diamond 1.8.28", 100, 62)])])
        qh = self.write("qh", [("F04", 70.5, 18.1, [("aaa.r.ScalarR 0.005g.047", 180, 45)], 1),
                               ("F01", 69.0, 18.5, [("voidious.Diamond 1.8.28", 100, 60)])])
        reports = {arm: melee_silence.read_report(path) for arm, path in (("aa", aa), ("bb", bb), ("qh", qh))}
        text = melee_silence.render("T", reports, ["aaa.r.ScalarR", "voidious.Diamond"])
        self.assertIn("| aaa.r.ScalarR 0.005g.047 | F04 | qh | 11 of 12 | 180 | 45% | 70.5 | 18.1% |", text)
        self.assertIn("| qh | 23 | 280 | 50.4% | +10.4 * |", text)
        self.assertIn("| bb | 24 | 300 | 41.3% | +1.3 |", text)
        self.assertIn("\\* Not battle for battle: qh finished 11 of 12 on F04.", text)
        self.assertNotIn("bb finished", text)

    def test_battles_the_reference_lost_mark_every_other_arm(self):
        aa = self.write("aa", [("F04", 69.5, 18.6, [("aaa.r.ScalarR 0.005g.047", 180, 30)], 1)])
        qh = self.write("qh", [("F04", 70.5, 18.1, [("aaa.r.ScalarR 0.005g.047", 200, 45)])])
        qr = self.write("qr", [("F04", 70.5, 18.1, [("aaa.r.ScalarR 0.005g.047", 180, 50)], 1)])
        reports = {arm: melee_silence.read_report(path) for arm, path in (("aa", aa), ("qh", qh), ("qr", qr))}
        notes = melee_silence.uneven(melee_silence.battles(reports, ["aaa.r.ScalarR"]), "aa")
        self.assertEqual(notes["qh"], ["aa finished 11 of 12 on F04"])
        # The same count on both sides is still unpaired: each may have lost a different seed.
        self.assertEqual(notes["qr"], ["qr finished 11 of 12 on F04", "aa finished 11 of 12 on F04"])
        text = melee_silence.render("T", reports, ["aaa.r.ScalarR"])
        self.assertIn("| qh | 12 | 200 | 45.0% | +15.0 * |", text)
        self.assertIn("| qr | 11 | 180 | 50.0% | +20.0 * |", text)

    def test_an_arm_with_no_duel_on_a_field_is_still_counted_there(self):
        aa = self.write("aa", [("F04", 69.5, 18.6, [("aaa.r.ScalarR 0.005g.047", 200, 30)])])
        # qh lost battles on F04 and never reached a duel with the survivor there; qr has no F04 section at all
        qh = self.write("qh", [("F04", 60.0, 15.0, [("mz.Other 1", 9, 89)], 5)])
        qr = self.write("qr", [("F01", 69.0, 18.5, [("voidious.Diamond 1.8.28", 100, 60)])])
        reports = {arm: melee_silence.read_report(path) for arm, path in (("aa", aa), ("qh", qh), ("qr", qr))}
        fought = melee_silence.battles(reports, ["aaa.r.ScalarR"])
        self.assertEqual(fought, {"aa": {"F04": (12, 12)}, "qh": {"F04": (7, 12)}, "qr": {"F04": (0, 12)}})
        notes = melee_silence.uneven(fought, "aa")
        self.assertEqual(notes["qh"], ["qh finished 7 of 12 on F04"])
        self.assertEqual(notes["qr"], ["qr finished 0 of 12 on F04"])
        text = melee_silence.render("T", reports, ["aaa.r.ScalarR"])
        self.assertIn("| qh | 7 | 0 | - | - |", text)
        self.assertIn("a failed battle's saved rounds still count in its arm's duels", text)

    def test_unequal_battles_asked_are_named_too(self):
        aa = self.write("aa", [("F04", 69.5, 18.6, [("aaa.r.ScalarR 0.005g.047", 200, 30)])])
        qh = self.write("qh", [("F04", 70.5, 18.1, [("aaa.r.ScalarR 0.005g.047", 100, 45)], 0, 6)])
        reports = {"aa": melee_silence.read_report(aa), "qh": melee_silence.read_report(qh)}
        notes = melee_silence.uneven(melee_silence.battles(reports, ["aaa.r.ScalarR"]), "aa")
        self.assertEqual(notes, {"qh": ["qh finished 6 on F04 and aa finished 12"]})

    def test_a_report_without_a_battle_count_marks_nothing(self):
        path = os.path.join(self.dir.name, "old.md")
        with open(path, "w", encoding="utf-8") as f:
            f.write("## Melee bench: F04\n\nRounds that ended as a duel (Hadur and one other left):\n\n"
                    "| Last opponent | Rounds | Hadur won |\n|---|---|---|\n| aaa.r.ScalarR 0.005g.047 | 200 | 30% |\n")
        fields = melee_silence.read_report(path)
        self.assertEqual(melee_silence.finished(fields["F04"]), (None, None))
        text = melee_silence.render("T", {"aa": fields, "qh": fields}, ["aaa.r.ScalarR"])
        self.assertIn("| aaa.r.ScalarR 0.005g.047 | F04 | qh | - | 200 | 30% | - | - |", text)
        self.assertIn("| qh | - | 200 | 30.0% | +0.0 |", text)
        self.assertNotIn("Not battle for battle", text)


if __name__ == "__main__":
    unittest.main()
