"""BENCH-357: tools/arm_cause.py pairs battles and tabulates what each arm changed."""
import os
import sys
import unittest

sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
import arm_cause as ac  # noqa: E402


def row(arm, seed, ok="true", share="0.9", dmg="100"):
    return {"arm": arm, "opponent": "o.A 1", "seed": seed, "ok": ok, "score_share": share, "firsts": "30", "rounds": "35",
            "bulletDamage": "50", "theirBulletDamage": dmg, "skippedTurns": "0"}


class ArmCauseTest(unittest.TestCase):
    def test_failed_battle_drops_the_seed_from_every_arm(self):
        rows = [row("c", "1"), row("cp2", "1"), row("c", "2"), row("cp2", "2", ok="false")]
        keep, n = ac.paired(rows)
        self.assertEqual(n, 1)
        self.assertEqual({(r["arm"], r["seed"]) for r in keep}, {("c", "1"), ("cp2", "1")})

    def test_report_has_the_difference_from_control(self):
        rows = [row("c", "1", dmg="100"), row("cp2", "1", dmg="60")]
        text = ac.report(rows, "c")
        self.assertIn("## theirBulletDamage", text)
        self.assertIn("| o.A 1 | 100 | 60 | -40 |", text)


if __name__ == "__main__":
    unittest.main()
