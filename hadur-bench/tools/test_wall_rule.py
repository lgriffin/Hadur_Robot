"""BENCH-669: tools/wall_rule.py builds the wall-rule arm, picks the second stage and applies the card's written rule."""
import os
import random
import sys
import unittest

sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
import wall_rule as w  # noqa: E402

TABLE = ('static String[] configs() {\n    return new String[] {\n        "mov.engine=2,mov.shape=1 a.Own 1.0",\n        "pow.cap=1 a.Own 1.0",\n'
         '        "pow.cap=1 a.Plain 1.0",\n    };\n  }\n')
GROUPS = ('new Group("g", "mov.engine=2,mov.shape=1,gun.span=3", true, m()));\n  private static String[] m() {\n    return new String[] {\n'
          '        "b.Member 1.0",\n        "b.Other 1.0",\n    };\n  }\n')


def table(gains, seeds=8, skip=5, first=1, sd=1.0):
    r = random.Random(7)
    return {n: {a: {str(s): (80 + (g if a == "wr" else 0) + r.gauss(0, sd), skip if a == "wr" else 5) for s in range(first, first + seeds)}
                for a in ("c", "aa", "wr")} for n, g in gains.items()}


# @Tag("BENCH-669")
class WallRuleTest(unittest.TestCase):
    def setUp(self):
        self.strong = ["s.S%02d 1" % i for i in range(30)]
        self.ordinary = ["o.O%02d 1" % i for i in range(20)]
        self.rows = [(n, "strong", "j") for n in self.strong] + [("p.Picked 1", "picked", "j")] + [(n, "ordinary", "j") for n in self.ordinary]

    def run_rule(self, strong, ordinary, stage2=None, skip=5, hosts=()):
        g = {n: strong for n in self.strong}
        g.update({n: ordinary for n in self.ordinary}, **{"p.Picked 1": 9.0})
        return w.decide(table(g, skip=skip), stage2 or {}, self.rows, hosts)

    def test_arm_keeps_the_settings_master_gives(self):
        rows = [("a.Own 1.0", "strong", "j"), ("b.Member 1.0", "ordinary", "j")]
        self.assertEqual(["mov.engine=2,mov.shape=1,pow.cap=1,mov.search=1 a.Own 1.0",
                          "mov.engine=2,mov.shape=1,gun.span=3,mov.search=1 b.Member 1.0"], w.cfg(rows, TABLE, GROUPS))
        with self.assertRaises(ValueError) as e:
            w.cfg(rows + [("a.Plain 1.0", "strong", "j")], TABLE, GROUPS)
        self.assertIn("a.Plain", str(e.exception))

    def test_three_verdicts(self):
        self.assertEqual("ON FOR EVERY PATH-MOVER ROBOT", self.run_rule(1.5, 0.2)["verdict"])
        self.assertEqual("ON FOR THE ROBOTS UNDER 90 ONLY", self.run_rule(1.5, -1.5)["verdict"])
        self.assertEqual("OFF", self.run_rule(0.0, 0.5)["verdict"])

    def test_picked_robots_are_not_pooled(self):
        self.assertEqual(30, self.run_rule(1.5, 0.2)["strong"]["n"])

    def test_skips_and_host(self):
        self.assertEqual("OFF", self.run_rule(1.5, 0.2, skip=20)["verdict"])
        d = self.run_rule(1.5, 0.2, hosts=["NOT COUNTED: OPPONENT arm wr: x\nNOT COUNTED: s.S00_1 arm wr: 9 v 2\n"])
        self.assertEqual(29, d["strong"]["n"])

    def test_skips_are_counted_against_master_alone(self):
        t = table({n: 1.5 for n in self.strong}, skip=17)
        for n in t:
            t[n]["aa"] = {s: (v, 9) for s, (v, _) in t[n]["aa"].items()}
        self.assertEqual(12, w.pooled(t, self.strong)["skips"])

    def test_copy_band_ignores_battles_only_the_arm_lost(self):
        t = table({n: 1.5 for n in self.strong}, seeds=16)
        before = w.pooled(t, self.strong)
        for n in t:
            del t[n]["wr"]["1"], t[n]["wr"]["2"]
        after = w.pooled(t, self.strong)
        self.assertEqual((before["copy"], before["band"]), (after["copy"], after["band"]))

    def test_level_ordinary_robots_pass(self):
        t = table({n: 1.5 for n in self.strong})
        t.update({n: {a: {str(s): (95.0, 5) for s in range(8)} for a in ("c", "aa", "wr")} for n in self.ordinary})
        d = w.decide(t, {}, self.rows)
        self.assertEqual("ON FOR EVERY PATH-MOVER ROBOT", d["verdict"])
        self.assertIn("90 or more +0.000 +-0.000", w.report(d, t))

    def test_second_stage_leaves_out_only_clear_losers(self):
        two = table({"s.S00 1": -3.0, "s.S01 1": 1.0}, seeds=24, first=100)
        d = self.run_rule(1.5, 0.2, stage2=two)
        self.assertEqual(["s.S00 1"], d["out"])
        self.assertIn("LEFT OUT", w.report(d, table({"p.Picked 1": 1.0})))

    def test_pick_takes_the_worst(self):
        t = table({n: (-4.0 if n == "s.S05 1" else 2.0) for n in self.strong})
        got = w.pick(t, self.rows, 3)
        self.assertEqual(("s.S05 1", 3), (got[0][0], len(got)))


if __name__ == "__main__":
    unittest.main()
