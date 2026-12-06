"""BENCH-330: tools/plan_read.py compares knob arms with both controls and stops a pilot when nothing is worth the hours."""
import os
import sys
import tempfile
import unittest

sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
import plan_read  # noqa: E402

HEAD = "arm\topponent\tseed\tok\trounds\tscore_share\tbulletDamage\ttheirBulletDamage\tsurvival_share\tskippedTurns\n"


def write(rows):
    d = tempfile.mkdtemp()
    tsv = os.path.join(d, "arms.tsv")
    with open(tsv, "w", encoding="utf-8") as f:
        f.write(HEAD)
        for arm, opp, seed, share, dealt, taken in rows:
            f.write("%s\t%s\t%d\ttrue\t35\t%s\t%s\t%s\t0.5\t0\n" % (arm, opp, seed, share, dealt, taken))
    return d, tsv


def rows(knob_share, knob_taken):
    out = []
    for o in ("x.A 1", "x.B 1", "x.C 1", "x.D 1"):
        for s in (1, 2):
            out += [("c", o, s, 0.80, 700, 700), ("aa", o, s, 0.80, 700, 700),
                    ("k", o, s, knob_share, 700, knob_taken)]
    return out


class PlanReadTest(unittest.TestCase):
    def test_gain_is_forwarded(self):
        d, tsv = write(rows(0.85, 600))
        md = os.path.join(d, "r.md")
        self.assertEqual(0, plan_read.main([tsv, "--out", md, "--tsv", os.path.join(d, "r.tsv"), "--boot", "200"]))
        self.assertIn("Forward on the decision rule", open(md, encoding="utf-8").read())
        self.assertIn("k_vs_c_share", open(os.path.join(d, "r.tsv"), encoding="utf-8").read())

    def test_pilot_stops_when_every_arm_is_far_under_master(self):
        d, tsv = write(rows(0.60, 900))
        self.assertEqual(3, plan_read.main([tsv, "--pilot", "--boot", "50"]))

    def test_pilot_passes_a_level_arm(self):
        d, tsv = write(rows(0.79, 700))
        self.assertEqual(0, plan_read.main([tsv, "--pilot", "--boot", "50"]))

    def test_pilot_stops_when_disjoint_failures_leave_too_few_pairs(self):
        r = rows(0.80, 700)
        # each knob/control row for a different (opponent, seed) is missing: 8 pairs planned, 4 survive
        keep = [x for x in r if not (x[0] == "k" and x[1] in ("x.A 1", "x.B 1") and x[2] == 1) and not (x[0] == "c" and x[1] in ("x.C 1", "x.D 1") and x[2] == 2)]
        d, tsv = write(keep)
        self.assertEqual(3, plan_read.main([tsv, "--pilot", "--expect-opps", "4", "--expect-seeds", "2", "--boot", "50"]))

    def test_per_robot_tsv_has_damage_columns_against_both_controls(self):
        d, tsv = write(rows(0.85, 600))
        out = os.path.join(d, "r.tsv")
        plan_read.main([tsv, "--tsv", out, "--boot", "50"])
        head = open(out, encoding="utf-8").readline().split("\t")
        for col in ("k_vs_c_dealt_pct", "k_vs_aa_taken_pct"):
            self.assertIn(col, head)


if __name__ == "__main__":
    unittest.main()
