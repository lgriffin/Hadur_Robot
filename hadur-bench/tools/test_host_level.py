"""BENCH-613: the opponent's skips per 1,000 ticks rule of tools/host_level.py."""
import unittest

import host_level as h


def row(arm, skips, turns=1000, opp="stelo.NeuroVortex_2.0"):
    return (arm, opp, {"theirSkips": str(skips), "turns": str(turns)})


class RiseRule(unittest.TestCase):
    def test_flags_an_arm_that_starves_the_opponent(self):
        rows = [row("c", 5), row("c", 7), row("fr", 40), row("fr", 36)]
        bad = h.rises(rows, "c")
        self.assertEqual([(b[0], b[1]) for b in bad], [("stelo.NeuroVortex_2.0", "fr")])

    def test_quiet_arm_passes(self):
        self.assertEqual(h.rises([row("c", 5), row("fr", 8)], "c"), [])

    def test_rate_is_per_thousand_ticks(self):
        # same count over twice the ticks is half the rate: 40 / 4000 ticks = 10 per 1,000 against 5
        self.assertEqual(h.rises([row("c", 5), row("fr", 40, 4000)], "c"), [])
        self.assertEqual(len(h.rises([row("c", 5), row("fr", 40, 4000)], "c", max_rise=4.0)), 1)

    def test_missing_counts_cannot_pass(self):
        # no data at all, a missing candidate, a missing control and a partly missing arm are all flagged
        self.assertEqual(len(h.rises([row("c", ""), row("fr", "")], "c")), 1)
        self.assertEqual(len(h.rises([row("c", 5), row("fr", "")], "c")), 1)
        self.assertEqual(len(h.rises([row("c", ""), row("fr", 5)], "c")), 1)
        self.assertEqual(len(h.rises([row("c", 5), row("fr", 5), row("fr", "")], "c")), 1)


if __name__ == "__main__":
    unittest.main()


class SingleArmDirectories(unittest.TestCase):
    def test_single_arm_run_takes_its_arm_from_the_directory_name(self):
        import os
        import tempfile
        with tempfile.TemporaryDirectory() as t:
            w = os.path.join(t, "pc-gauntlet-ct")
            d = os.path.join(w, "battles", "stelo.NeuroVortex_2.0-3")
            os.makedirs(d)
            open(os.path.join(d, "result.csv"), "w").write("ok,score,theirScore,rounds,firsts,turns,ourHitRate,theirHitRate,skippedTurns\ntrue,60,40,35,20,3500,0.1,0.2,4\n")
            open(os.path.join(d, "their-skips.txt"), "w").write("7\n")
            rows = h.load(w)
            self.assertEqual([(r[0], r[1], r[2]["theirSkips"]) for r in rows], [("ct", "stelo.NeuroVortex_2.0", "7")])
