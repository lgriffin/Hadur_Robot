"""BENCH-665: tools/dodge_read.py applies the written rule for the new mover's cards."""
import contextlib
import io
import os
import sys
import tempfile
import unittest

sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
import dodge_read as d  # noqa: E402

WOBBLE = [-0.6, 0.4, 0.5, -0.3]


def write(path, robots, seeds):
    """robots: name -> {arm: gain over 60 points}; every battle wobbles a little, differently per arm."""
    with open(path, "w", encoding="utf-8") as f:
        f.write("arm\topponent\tseed\tok\tscore_share\tskippedTurns\n")
        for i, (name, arms) in enumerate(sorted(robots.items())):
            for k, (arm, gain) in enumerate(sorted(arms.items())):
                for s in range(1, seeds + 1):
                    share = 60 + gain + WOBBLE[(s + k * (1 + i % 3)) % 4]
                    f.write("%s\t%s\t%d\ttrue\t%.6f\t%d\n" % (arm, name, s, share / 100, 90 if "Slow" in name and arm == "pg" else 10))
    return path


def java(path, robots):
    with open(path, "w", encoding="utf-8") as f:
        f.write('class G {\n  List.of(new Group("clear-losers", false, LINE, losers()));\n  static String[] losers() {\n'
                '    return new String[] {\n%s\n    };\n  }\n}\n' % ",\n".join('        "%s"' % r for r in robots))
    return path


def configs(path, lines):
    with open(path, "w", encoding="utf-8") as f:
        f.write("class T {\n  static String[] configs() {\n    return new String[] {\n%s\n    };\n  }\n}\n"
                % ",\n".join('        "%s"' % r for r in lines))
    return path


def run(*args):
    out = io.StringIO()
    with contextlib.redirect_stdout(out):
        d.main(list(args))
    return out.getvalue()


# @Tag("BENCH-665")
class DodgeReadTest(unittest.TestCase):
    def setUp(self):
        self.dir = tempfile.mkdtemp()
        self.gains = {"a.R%02d 1.0" % i: 1.0 + (i % 5) for i in range(12)}
        self.gains.update({"b.Loser 1.0": -4.0, "b.Slow 1.0": 3.0, "b.Pair 1.0": 5.0, "b.Own 1.0": 5.0, "stelo.FretNano 1.0": 5.0})
        self.p = lambda n: os.path.join(self.dir, n)
        self.s1 = write(self.p("s1"), {r: {"c": 0, "aa": 0, "pd": g, "pg": g} for r, g in self.gains.items()}, 4)
        self.groups = java(self.p("G.java"), sorted(self.gains) + ["z.Unseen 1.0"])
        self.conf = configs(self.p("T.java"), ["mov.engine=1,mov.bank=1,gun.span=1 b.Pair 1.0", "pow.floor=1 b.Own 1.0"])
        self.base = ["--configs", self.conf, "--groups", self.groups]

    def stage2(self, gains, arm="pd"):
        return write(self.p("s2"), {r: {"c": 0, "aa": 0, arm: g} for r, g in gains.items()}, 24)

    def test_group_leaves_out_own_lines_losers_and_slow_robots(self):
        g = d.read_group(d.load(self.s1), "pg", d.group_members(self.groups)["clear-losers"], d.own_lines(self.conf))
        self.assertTrue(g["on"])
        self.assertEqual({"b.Loser 1.0", "b.Slow 1.0"}, {r for r, _ in g["out"]})
        self.assertEqual({"a.R%02d 1.0" % i for i in range(12)}, set(g["stay"]))
        self.assertEqual(["z.Unseen 1.0"], g["unseen"])

    def test_group_stays_off_when_the_gain_is_not_clear(self):
        flat = write(self.p("flat"), {r: {"c": 0, "aa": 0, "pg": (-1) ** i} for i, r in enumerate(sorted(self.gains))}, 4)
        g = d.read_group(d.load(flat), "pg", sorted(self.gains), {})
        self.assertFalse(g["on"])

    def test_copy_far_from_master_voids_the_group(self):
        bad = write(self.p("bad"), {r: {"c": 0, "aa": 2, "pg": 6} for r in self.gains}, 4)
        g = d.read_group(d.load(bad), "pg", sorted(self.gains), {})
        self.assertFalse(g["level"])
        self.assertFalse(g["on"])

    def test_pair_robot_moves_only_when_the_new_line_clearly_beats_the_pair(self):
        pair = write(self.p("p2"), {"b.Pair 1.0": {"c": 0, "aa": 0, "pr": 4.9}, "a.R01 1.0": {"c": 0, "aa": 0, "pr": 0}}, 24)
        p1 = write(self.p("p1"), {r: {"c": 0, "aa": 0, "pr": g} for r, g in self.gains.items()}, 4)
        extra = ["--pair-stage1", p1, "--pair-stage2", pair]
        near = run("--stage1", self.s1, "--stage2", "pd=" + self.stage2({"b.Pair 1.0": 5.0}), *self.base, *extra)
        self.assertIn("keeps the pair, by", near)
        self.assertIn("0 of 1 robots get a line", near)
        far = run("--stage1", self.s1, "--stage2", "pd=" + self.stage2({"b.Pair 1.0": 9.0}), *self.base, *extra)
        self.assertIn("HOLD, beats the pair", far)
        blind = run("--stage1", self.s1, "--stage2", "pd=" + self.stage2({"b.Pair 1.0": 9.0}), *self.base)
        self.assertIn("its card not given", blind)

    def test_a_robot_with_its_own_line_is_counted_once(self):
        got = run("--stage1", self.s1, "--stage2", "pd=" + self.stage2({"a.R04 1.0": 5.0, "a.R05 1.0": 0.0}), *self.base)
        self.assertIn("1 of 2 robots get a line", got)
        self.assertIn("| per-robot lines only | 1 |", got)
        self.assertIn("| the lines and group clear-losers | 13 |", got)
        self.assertIn("13 members with no line of their own were played", got)
        self.assertIn("| **everything the rule switches on** | 13 |", got)

    def test_shrinking_pulls_a_noisy_reading_to_the_panel(self):
        self.assertAlmostEqual(2.0, d.shrink((1.0, 1.0, 0.0), (3.0, 1.0))[0])
        self.assertEqual(1.0, d.shrink((1.0, 0.0, 0.0), (9.0, 1.0))[0])

    def test_two_runs_need_a_clear_difference(self):
        a, b = [3.0, 5.0, 4.0, 6.0], [2.0, 4.0, 3.0, 5.0]
        self.assertLess(d.beats_pair(a, b)[1], 0)
        self.assertGreater(d.beats_pair([x + 6 for x in a], b)[1], 0)
        wide = [-12.0, 20.0, 1.0, 7.0]  # one noisy run of four seeds: about 3 degrees of freedom, not 46
        self.assertLess(d.beats_pair([x + 9 for x in wide], [0.0, 0.1] * 12)[1], -7)

    def test_a_screen_file_cannot_pass_as_the_replay(self):
        with self.assertRaises(SystemExit) as e:
            run("--stage1", self.s1, "--stage2", "pd=" + self.s1, *self.base)
        self.assertIn("stage 2, arm pd: under 18 full seeds", str(e.exception))

    def test_lines_that_share_a_panel_mean_move_together(self):
        pri = (1.0, 1.0, 0.25)
        self.assertAlmostEqual(3.0, d.total([(1.0, 0.0, {pri: 1.0})] * 6)[1])
        self.assertAlmostEqual(0.0, d.total([(1.0, 0.0, {pri: 1.0}), (1.0, 0.0, {pri: -1.0})])[1])

    def test_no_gain_is_the_base(self):
        self.assertTrue(d.aps(0.0, 0.0).endswith("| 94.75"))


if __name__ == "__main__":
    unittest.main()
