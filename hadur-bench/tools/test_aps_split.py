"""BENCH-667: tools/aps_split.py and tools/own_tables_cfg.py on small hand-made tables."""
import unittest

import aps_split
import own_tables_cfg

TABLE = '''
    static String[] configs() {
        return new String[] {
            "mov.dist=300 a.One 1.0", // a comment
            // "mov.bank=1 z.Commented 1.0",
            "mov.engine=1,mov.bank=1,gun.span=1 b.Two 2.0",
            "pow.cap=0.5 b.Two 2.0",
            "gun.span=1 c.Three x",
        };
    }
'''
GROUPS = '''
    static Group[] groups() {
        return new Group[] {
            new Group("g", "mov.bank=1,gun.span=3", true, gm()),
            new Group("off", "mov.bank=1", false, om()),
        };
    }
    private static String[] gm() {
        return new String[] {
            "d.Four 1",
            "b.Two 1",
        };
    }
    private static String[] om() {
        return new String[] {
            "e.Five 1",
        };
    }
'''


class ApsSplitTest(unittest.TestCase):
    def test_resolved_reads_own_lines_and_switched_on_groups(self):
        r = aps_split.resolved(TABLE, GROUPS)
        self.assertEqual(r["b.Two"], "mov.engine=1,mov.bank=1,gun.span=1,pow.cap=0.5")
        self.assertEqual(r["d.Four"], "mov.bank=1,gun.span=3")
        self.assertNotIn("e.Five", r)
        self.assertNotIn("z.Commented", r)

    def test_own_tables_swap_lays_keys_over_own_lines_and_whole_lines_for_groups(self):
        own, res = own_tables_cfg.table(TABLE, GROUPS)
        self.assertEqual(res["b.Two"], {"mov.engine": "1", "mov.bank": "1", "gun.span": "1", "pow.cap": "0.5"})
        lines = ["mov.bank=0,gun.span=3 b.Two 2.0", "gun.span=3 c.Three x", "mov.bank=0,gun.span=3 d.Four 1"]
        _, after = own_tables_cfg.table(TABLE, GROUPS, lines)
        for b in ("b.Two", "c.Three", "d.Four"):
            self.assertEqual(after[b], own_tables_cfg.swapped(res[b]))
            self.assertFalse(own_tables_cfg.borrowed(after[b]))
        self.assertEqual(after["a.One"], res["a.One"])
        # A group robot given only the swapped keys would leave its group and lose the rest of the line.
        _, wrong = own_tables_cfg.table(TABLE, GROUPS, ["mov.bank=0 d.Four 1"])
        self.assertNotEqual(wrong["d.Four"], own_tables_cfg.swapped(res["d.Four"]))

    def test_borrowed_report_prices_m_minus_the_arm_over_the_field(self):
        main = {("r1", "m"): [80.0, 82.0], ("r2", "m"): [90.0, 90.0]}
        own = {("r1", "m"): [81.0, 81.0], ("r1", "o"): [79.0, 77.0], ("r2", "m"): [90.0, 92.0], ("r2", "o"): [90.0, 91.0]}
        text = "\n".join(aps_split.borrowed_report(main, own, field=100))
        # r1: m 81.0 - o 78.0 = +3; r2: m 90.5 - o 90.5 = 0; sum 3 points over 100 robots = +0.030 APS.
        self.assertIn("Borrowed data = +0.030", text)


if __name__ == "__main__":
    unittest.main()
