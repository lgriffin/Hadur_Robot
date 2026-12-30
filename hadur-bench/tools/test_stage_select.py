"""Tests for stage_select.py (BENCH-616): python3 -m unittest discover -s hadur-bench/tools -p test_stage_select.py"""
import os
import tempfile
import unittest

import stage_select

HEADER = "arm\topponent\tseed\tok\tscore_share"


class StageSelectTest(unittest.TestCase):
    def setUp(self):
        self.d = tempfile.mkdtemp()

    def path(self, name, text):
        p = os.path.join(self.d, name)
        with open(p, "w") as f:
            f.write(text)
        return p

    def arms(self, rows):
        return self.path("arms.tsv", HEADER + "\n" + "\n".join("\t".join(map(str, r)) for r in rows) + "\n")

    def rows(self, robot, control, line, ok="true"):
        out = []
        for i, (c, l) in enumerate(zip(control, line), 1):
            out.append(("c", robot, i, "true", c))
            out.append(("ln", robot, i, ok, l))
        return out

    def run_tool(self, rows, extra=()):
        panel = self.path("panel.txt", "# panel\na.A 1 | x | a.jar\nb.B 1 | x | b.jar\nc.C 1 | x | c.jar\nd.D 1 | x | d.jar\n")
        direct = self.path("direct.txt", "# direct\nz.Z 1 | x | z.jar\nb.B 1 | x | b.jar\n")
        out_set, out_tsv = os.path.join(self.d, "s2.txt"), os.path.join(self.d, "s1.tsv")
        code = stage_select.main([self.arms(rows), "--panel", panel, "--direct", direct, "--out-set", out_set, "--out-tsv", out_tsv, *extra])
        with open(out_set) as f:
            lines = [l.strip() for l in f if l.strip() and not l.startswith("#")]
        with open(out_tsv) as f:
            table = f.read()
        return code, lines, table

    def test_picks_by_mean_lead_and_seeds_ahead_then_adds_direct(self):
        rows = (self.rows("a.A 1", [0.90] * 4, [0.93, 0.92, 0.93, 0.89])      # +1.75, 3 of 4 ahead: picked
                + self.rows("b.B 1", [0.90] * 4, [0.95, 0.94, 0.93, 0.94])    # +4.0: picked first, not doubled by direct
                + self.rows("c.C 1", [0.90] * 4, [0.99, 0.89, 0.89, 0.89])    # +1.5 but one seed ahead: out
                + self.rows("d.D 1", [0.90] * 4, [0.903, 0.903, 0.903, 0.903]))  # +0.3: out
        code, lines, table = self.run_tool(rows)
        self.assertEqual(0, code)
        self.assertEqual(["b.B 1 | x | b.jar", "a.A 1 | x | a.jar", "z.Z 1 | x | z.jar"], lines)
        self.assertIn("c.C 1\t4\t1.50\t1\tno", table)

    def test_a_robot_with_an_unfinished_pair_is_not_picked(self):
        rows = self.rows("a.A 1", [0.90] * 4, [0.95] * 4, ok="false") + self.rows("b.B 1", [0.90] * 3, [0.95] * 3)
        code, lines, _ = self.run_tool(rows)
        self.assertEqual(0, code)
        code, lines, table = self.run_tool(rows)
        self.assertEqual(["z.Z 1 | x | z.jar", "b.B 1 | x | b.jar"], lines)
        self.assertIn("a.A 1\t0\tn/a\t0\tno", table, "a robot with no finished pair stays in the ranking")
        self.assertIn("d.D 1\t0\tn/a\t0\tno", table, "a panel robot with no battle at all stays in the ranking")

    def test_a_small_lead_on_every_seed_is_picked(self):
        rows = self.rows("a.A 1", [0.90] * 4, [0.906, 0.907, 0.908, 0.907]) + self.rows("d.D 1", [0.90] * 4, [0.903] * 4)
        _, lines, _ = self.run_tool(rows)
        self.assertIn("a.A 1 | x | a.jar", lines)
        self.assertNotIn("d.D 1 | x | d.jar", lines)

    def test_cap_keeps_the_largest_leads(self):
        rows = self.rows("a.A 1", [0.90] * 4, [0.93] * 4) + self.rows("b.B 1", [0.90] * 4, [0.95] * 4)
        _, lines, _ = self.run_tool(rows, ("--max", "1"))
        self.assertEqual("b.B 1 | x | b.jar", lines[0])
        self.assertNotIn("a.A 1 | x | a.jar", lines)


if __name__ == "__main__":
    unittest.main()
