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
        main = {("r1", "m"): {"1": 80.0, "2": 82.0}, ("r2", "m"): {"1": 90.0, "2": 90.0}}
        own = {("r1", "m"): {"1": 81.0, "2": 81.0}, ("r1", "o"): {"1": 79.0, "2": 77.0},
               ("r2", "m"): {"1": 90.0, "2": 92.0}, ("r2", "o"): {"1": 90.0, "2": 91.0}}
        text = "\n".join(aps_split.borrowed_report(main, own, field=100))
        # r1: m 81.0 - o 78.0 = +3; r2: m 90.5 - o 90.5 = 0; sum 3 points over 100 robots = +0.030 APS.
        self.assertIn("Borrowed data = +0.030 ±", text)
        self.assertNotIn("Partial", text)

    def test_a_panel_robot_with_failed_arm_battles_is_listed_not_counted_as_unchanged(self):
        main = {("r1", "m"): {"1": 80.0}, ("r2", "m"): {"1": 90.0}}
        own = {("r1", "m"): {"1": 81.0}, ("r1", "o"): {"1": 79.0}, ("r2", "m"): {"1": 90.0}}
        text = "\n".join(aps_split.borrowed_report(main, own, field=100, panel=["r1", "r2"]))
        self.assertIn("Partial:** 1 of the 2 robots", text)
        self.assertIn("r2", text.split("Partial")[1])

    def test_pairing_narrows_the_interval_when_m_and_o_move_together(self):
        own_tied = {("r", "m"): {"1": 70.0, "2": 90.0, "3": 80.0}, ("r", "o"): {"1": 69.0, "2": 89.0, "3": 79.0}}
        own_free = {("r", "m"): {"1": 70.0, "2": 90.0, "3": 80.0}, ("r", "o"): {"1": 89.0, "2": 69.0, "3": 79.0}}
        half = lambda own: float(  # noqa: E731
            "\n".join(aps_split.borrowed_report({}, own, field=1)).split("± ")[1].split(" ")[0])
        self.assertLess(half(own_tied), half(own_free) / 5)

    def test_levels_use_only_seeds_every_arm_finished(self):
        shares = {("r", "c"): {"1": 50.0, "2": 90.0}, ("r", "m"): {"1": 52.0}}
        level = aps_split.common_levels(shares, ["c", "m"])
        self.assertEqual((level["c"]["r"], level["m"]["r"]), (50.0, 52.0))

    def test_prior_label_names_the_check_it_was_read_on(self):
        shares = {(r, a): {"1": v, "2": v} for r in ("r1", "r2") for a, v in (("c", 80.0), ("aa", 80.0), ("m", 79.0))}
        text = "\n".join(aps_split.report(shares, ["c", "aa", "m"], {}, -0.335, 2, "check 9"))
        self.assertIn("Against check 9: m - c now", text)
        self.assertIn("check 9 read -0.34", text)
        self.assertNotIn("check 8", text)
        old = "\n".join(aps_split.report(shares, ["c", "aa", "m"], {}, -0.86, 2))
        self.assertIn("Against check 8:", old)


if __name__ == "__main__":
    unittest.main()
