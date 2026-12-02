"""BENCH-244: lock_prep.py turns a screen's picks into a lock panel, lock arms and per-arm rebuilds."""
import os
import sys
import tempfile
import unittest

sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
import lock_prep  # noqa: E402


class LockPrepTest(unittest.TestCase):
    def setUp(self):
        self.d = tempfile.mkdtemp()
        self.panel = os.path.join(self.d, "panel.txt")
        with open(self.panel, "w") as f:
            f.write("# head\na.A 1 | r | a.A_1.jar\nb.B 2 | r | b.B_2.jar\nc.C 3 | r | c.C_3.jar\n")
        self.arms = os.path.join(self.d, "base.arms")
        with open(self.arms, "w") as f:
            f.write("# arms\n" + "".join("%s | hadur117.Hadur 3.22%s | x\n" % (a, "" if a == "c" else a)
                                         for a in ("c", "aa", "mtzl", "fq", "gl")))

    def run_prep(self, rows):
        pick = os.path.join(self.d, "pick.tsv")
        if rows is not None:
            with open(pick, "w") as f:
                f.write("".join("\t".join(r) + "\n" for r in rows))
        out = os.path.join(self.d, "out")
        self.assertEqual(0, lock_prep.main(pick, self.panel, self.arms, out))
        return out

    def test_picks_make_panel_arms_and_builds(self):
        out = self.run_prep([("robot", "arm", "gain"), ("a.A 1", "mtzl", "6.1"), ("c.C 3", "gl", "4.0")])
        self.assertEqual(["a.A 1 | r | a.A_1.jar\n", "c.C 3 | r | c.C_3.jar\n"], open(os.path.join(out, "picks-panel.txt")).readlines())
        arms = [l.split("|")[0].strip() for l in open(os.path.join(out, "lock.arms")) if not l.startswith("#")]
        self.assertEqual(["c", "aa", "mtzl", "gl"], arms)
        self.assertEqual("a.A 1\n", open(os.path.join(out, "mtzl.list")).read())
        build = open(os.path.join(out, "build.sh")).read()
        posix = lambda name: os.path.join(out, name).replace(os.sep, "/")  # build.sh runs in bash, Windows too
        self.assertIn("SHIELD_ADD=%s SHIELD_STILL=%s bash ./build-ablation.sh slistadd,szlist" % ((posix("mtzl.list"),) * 2), build)
        self.assertIn("GUN_STACK=%s bash ./build-ablation.sh gslist" % posix("gl.list"), build)
        self.assertNotIn("\\", build, "no backslash path reaches bash")
        self.assertNotIn("fllist", build)

    def test_restrict_keeps_only_each_robots_own_pick(self):
        out = self.run_prep([("a.A 1", "mtzl", "6.1"), ("c.C 3", "gl", "4.0")])
        arms = os.path.join(self.d, "arms.tsv")
        rows = [("c", "a.A 1"), ("aa", "c.C 3"), ("mtzl", "a.A 1"), ("mtzl", "c.C 3"), ("gl", "a.A 1"), ("gl", "c.C 3")]
        with open(arms, "w") as f:
            f.write("arm\trobot\topponent\n" + "".join("%s\tH\t%s\n" % r for r in rows))
        picked = os.path.join(self.d, "picked.tsv")
        self.assertEqual(0, lock_prep.restrict(arms, out, picked))
        kept = [tuple(l.rstrip("\n").split("\t")[::2]) for l in open(picked)][1:]
        self.assertEqual([("c", "a.A 1"), ("aa", "c.C 3"), ("mtzl", "a.A 1"), ("gl", "c.C 3")], kept)

    def test_half_power_cap_pick_builds_its_list(self):
        # POW-18: a 0.5 power-cap pick (arm p5) gets its own list and a pcap5list rebuild.
        with open(self.arms, "a") as f:
            f.write("p5 | hadur117.Hadur 3.22p5 | x\n")
        out = self.run_prep([("b.B 2", "p5", "5.7")])
        self.assertEqual("b.B 2\n", open(os.path.join(out, "p5.list")).read())
        posix = os.path.join(out, "p5.list").replace(os.sep, "/")
        self.assertIn("POWER_CAP5=%s bash ./build-ablation.sh pcap5list" % posix, open(os.path.join(out, "build.sh")).read())

    def test_ram_wait_pick_builds_its_list(self):
        # MOVE-46: a ram-wait pick (arm rwl) gets its own list and an rwlist rebuild.
        with open(self.arms, "a") as f:
            f.write("rwl | hadur117.Hadur 3.22rwl | x\n")
        out = self.run_prep([("b.B 2", "rwl", "1.2")])
        self.assertEqual("b.B 2\n", open(os.path.join(out, "rwl.list")).read())
        posix = os.path.join(out, "rwl.list").replace(os.sep, "/")
        self.assertIn("RAM_WAIT=%s bash ./build-ablation.sh rwlist" % posix, open(os.path.join(out, "build.sh")).read())

    def test_ram_fan_pick_builds_its_list(self):
        # RAM-17: a ram-fan pick (arm rfn) gets its own list and an rfanlist rebuild.
        with open(self.arms, "a") as f:
            f.write("rfn | hadur117.Hadur 3.23rfn | x\n")
        out = self.run_prep([("b.B 2", "rfn", "1.4")])
        self.assertEqual("b.B 2\n", open(os.path.join(out, "rfn.list")).read())
        posix = os.path.join(out, "rfn.list").replace(os.sep, "/")
        self.assertIn("RAM_FAN=%s bash ./build-ablation.sh rfanlist" % posix, open(os.path.join(out, "build.sh")).read())

    def test_steady_orbit_pick_builds_its_list(self):
        # MOVE-47: a steady-orbit pick (arm or) gets its own list and an orlist rebuild.
        with open(self.arms, "a") as f:
            f.write("or | hadur117.Hadur 3.23or | x\n")
        out = self.run_prep([("d.D 1", "or", "3.1")])
        self.assertEqual("d.D 1\n", open(os.path.join(out, "or.list")).read())
        posix = os.path.join(out, "or.list").replace(os.sep, "/")
        self.assertIn("STEADY_ORBIT=%s bash ./build-ablation.sh orlist" % posix, open(os.path.join(out, "build.sh")).read())

    def test_shield_add_pick_builds_its_list(self):
        # SHIELD-17: a plain shield-add pick (arm mt) gets its own list and an slistadd rebuild.
        with open(self.arms, "a") as f:
            f.write("mt | hadur117.Hadur 3.22mt | x\n")
        out = self.run_prep([("c.C 1", "mt", "2.8")])
        self.assertEqual("c.C 1\n", open(os.path.join(out, "mt.list")).read())
        posix = os.path.join(out, "mt.list").replace(os.sep, "/")
        self.assertIn("SHIELD_ADD=%s bash ./build-ablation.sh slistadd" % posix, open(os.path.join(out, "build.sh")).read())

    def test_close_yield_pick_builds_its_list(self):
        # SHIELD-35: a close-range yield pick (arm ky) gets its own list and a syldlist rebuild.
        with open(self.arms, "a") as f:
            f.write("ky | hadur117.Hadur 3.24ky | x\n")
        out = self.run_prep([("a.A 1", "ky", "7.3")])
        self.assertEqual("a.A 1\n", open(os.path.join(out, "ky.list")).read())
        posix = os.path.join(out, "ky.list").replace(os.sep, "/")
        self.assertIn("SHIELD_YIELD=%s bash ./build-ablation.sh syldlist" % posix, open(os.path.join(out, "build.sh")).read())

    def test_round_bail_with_exit_late_builds_both_lists(self):
        # SHIELD-36 with SHIELD-19: a round-bail pick (arm rbx4) names the robot in both lists and rebuilds with both flavours.
        with open(self.arms, "a") as f:
            f.write("rbx4 | hadur117.Hadur 3.25rbx4 | x\n")
        out = self.run_prep([("b.B 2", "rbx4", "8.5")])
        build = open(os.path.join(out, "build.sh")).read()
        self.assertIn("bash ./build-ablation.sh srblist,sx4list", build)
        self.assertIn("SHIELD_BAIL=", build)
        self.assertIn("SHIELD_EXIT4=", build)

    def test_shield_fire_with_list_exit_and_bail_builds_all_four_lists(self):
        # SHIELD-40: an sfr pick adds the robot to the shield list with SHIELD-19's 400 exit, SHIELD-36's bail and shield fire.
        with open(self.arms, "a") as f:
            f.write("sfr | hadur117.Hadur 3.25sfr | x\n")
        out = self.run_prep([("c.C 4", "sfr", "5.5")])
        build = open(os.path.join(out, "build.sh")).read()
        self.assertIn("bash ./build-ablation.sh slistadd,sx4list,srblist,sfirelist", build)
        for var in ("SHIELD_ADD=", "SHIELD_EXIT4=", "SHIELD_BAIL=", "SHIELD_FIRE="):
            self.assertIn(var, build)

    def test_config_picks_build_one_cfglist_arm_and_restrict_to_it(self):
        with open(self.arms, "a") as f:
            f.write("kdt | hadur117.Hadur 3.22kdt | x\n")
        out = self.run_prep([("a.A 1", "kdt", "mov.drive-through=1"), ("c.C 3", "kdt", "mov.drive-through=1")])
        self.assertEqual("a.A 1\nc.C 3\n", open(os.path.join(out, "kdt.list")).read())
        self.assertEqual("mov.drive-through=1 a.A 1\nmov.drive-through=1 c.C 3\n", open(os.path.join(out, "kdt.cfg")).read())
        build = open(os.path.join(out, "build.sh")).read()
        self.assertIn("CONFIG=%s CONFIG_SUFFIX=kdt bash ./build-ablation.sh cfglist" % os.path.join(out, "kdt.cfg").replace(os.sep, "/"), build)
        arms = os.path.join(self.d, "arms.tsv")
        with open(arms, "w") as f:
            f.write("arm\trobot\topponent\n" + "".join("%s\tH\t%s\n" % r for r in [("kdt", "a.A 1"), ("kdt", "b.B 2")]))
        picked = os.path.join(self.d, "picked.tsv")
        lock_prep.restrict(arms, out, picked)
        self.assertEqual(2, len(open(picked).readlines()))

    def test_restrict_ignores_a_leftover_list_of_an_arm_no_longer_picked(self):
        out = self.run_prep([("a.A 1", "mtzl", "6.1")])
        with open(os.path.join(out, "gl.list"), "w") as f:  # left by an earlier prep in the same folder
            f.write("b.B 2\n")
        arms = os.path.join(self.d, "arms.tsv")
        with open(arms, "w") as f:
            f.write("arm\trobot\topponent\n" + "".join("%s\tH\t%s\n" % r for r in [("mtzl", "a.A 1"), ("gl", "b.B 2")]))
        picked = os.path.join(self.d, "picked.tsv")
        lock_prep.restrict(arms, out, picked)
        self.assertEqual(2, len(open(picked).readlines()))

    def test_no_pick_leaves_an_empty_panel(self):
        for rows in ([], None):
            out = self.run_prep(rows)
            self.assertEqual("", open(os.path.join(out, "picks-panel.txt")).read())
            self.assertEqual("set -e\n", open(os.path.join(out, "build.sh")).read())

    def test_power_band_picks_carry_their_fitted_lines(self):
        lines = os.path.join(self.d, "pb.txt")
        with open(lines, "w") as f:
            f.write("# fitted\n0.40 0.30 0.30 0.30 a.A 1\n1.0 1.0 1.0 2.0 b.B 2\n")
        with open(self.arms, "a") as f:
            f.write("pb | hadur117.Hadur 3.22pb | x\n")
        old, lock_prep.PB_LINES = lock_prep.PB_LINES, lines
        try:
            out = self.run_prep([("a.A 1", "pb", "8.0")])
            self.assertEqual("0.40 0.30 0.30 0.30 a.A 1\n", open(os.path.join(out, "pb.list")).read())
            self.assertIn("POWER_BAND=%s bash ./build-ablation.sh pblist" % os.path.join(out, "pb.list").replace(os.sep, "/"),
                          open(os.path.join(out, "build.sh")).read())
            arms = os.path.join(self.d, "arms.tsv")
            with open(arms, "w") as f:
                f.write("arm\trobot\topponent\npb\tH\ta.A 1\npb\tH\tb.B 2\n")
            picked = os.path.join(self.d, "picked.tsv")
            lock_prep.restrict(arms, out, picked)
            self.assertEqual(["pb\tH\ta.A 1\n"], open(picked).readlines()[1:])
            with self.assertRaises(SystemExit):
                self.run_prep([("c.C 3", "pb", "5.0")])
        finally:
            lock_prep.PB_LINES = old

    def test_fire_gap_picks_carry_their_gap_lines(self):
        lines = os.path.join(self.d, "fg.txt")
        with open(lines, "w") as f:
            f.write("# gaps\n45 a.A 1\n60 b.B 2\n")
        with open(self.arms, "a") as f:
            f.write("fgp | hadur117.Hadur 3.22fgp | x\n")
        old, lock_prep.FG_LINES = lock_prep.FG_LINES, lines
        try:
            out = self.run_prep([("a.A 1", "fgp", "12.0")])
            self.assertEqual("45 a.A 1\n", open(os.path.join(out, "fgp.list")).read())
            self.assertIn("FIRE_GAP=%s bash ./build-ablation.sh fgaplist" % os.path.join(out, "fgp.list").replace(os.sep, "/"),
                          open(os.path.join(out, "build.sh")).read())
            arms = os.path.join(self.d, "arms.tsv")
            with open(arms, "w") as f:
                f.write("arm\trobot\topponent\nfgp\tH\ta.A 1\nfgp\tH\tb.B 2\n")
            picked = os.path.join(self.d, "picked.tsv")
            lock_prep.restrict(arms, out, picked)
            self.assertEqual(["fgp\tH\ta.A 1\n"], open(picked).readlines()[1:])
            with self.assertRaises(SystemExit):
                self.run_prep([("c.C 3", "fgp", "5.0")])
        finally:
            lock_prep.FG_LINES = old

    def test_static_gf_picks_carry_their_wave_lines(self):
        lines = os.path.join(self.d, "sgf.txt")
        with open(lines, "w") as f:
            f.write("# waves\n40 a.A 1\n60 b.B 2\n")
        with open(self.arms, "a") as f:
            f.write("sgf | hadur117.Hadur 3.22sgf | x\n")
        old, lock_prep.SGF_LINES = lock_prep.SGF_LINES, lines
        try:
            out = self.run_prep([("a.A 1", "sgf", "12.0")])
            self.assertEqual("40 a.A 1\n", open(os.path.join(out, "sgf.list")).read())
            self.assertIn("STATIC_GF=%s bash ./build-ablation.sh sgflist" % os.path.join(out, "sgf.list").replace(os.sep, "/"),
                          open(os.path.join(out, "build.sh")).read())
            with self.assertRaises(SystemExit):
                self.run_prep([("c.C 3", "sgf", "5.0")])
        finally:
            lock_prep.SGF_LINES = old

    def test_shield_step_picks_carry_their_step_lines(self):
        # SHIELD-38: an stp pick writes its whole "px name" line, and restrict() reads the name back.
        lines = os.path.join(self.d, "st.txt")
        with open(lines, "w") as f:
            f.write("# steps\n1.0 a.A 1\n0.5 b.B 2\n")
        with open(self.arms, "a") as f:
            f.write("stp | hadur117.Hadur 3.25stp | x\n")
        old, lock_prep.ST_LINES = lock_prep.ST_LINES, lines
        try:
            out = self.run_prep([("a.A 1", "stp", "6.0")])
            self.assertEqual("1.0 a.A 1\n", open(os.path.join(out, "stp.list")).read())
            self.assertIn("SHIELD_STEP=%s bash ./build-ablation.sh ssteplist" % os.path.join(out, "stp.list").replace(os.sep, "/"),
                          open(os.path.join(out, "build.sh")).read())
            arms = os.path.join(self.d, "arms.tsv")
            with open(arms, "w") as f:
                f.write("arm\trobot\topponent\nstp\tH\ta.A 1\nstp\tH\tb.B 2\n")
            picked = os.path.join(self.d, "picked.tsv")
            lock_prep.restrict(arms, out, picked)
            self.assertEqual(["stp\tH\ta.A 1\n"], open(picked).readlines()[1:])
            with self.assertRaises(SystemExit):
                self.run_prep([("c.C 3", "stp", "5.0")])
        finally:
            lock_prep.ST_LINES = old

    def test_line_drop_picks_carry_their_drop_lines(self):
        lines = os.path.join(self.d, "td.txt")
        with open(lines, "w") as f:
            f.write("# drops\nstopGoShifts\ta.A 1\naims\t0 0.000000000 b.B 2\n")
        with open(self.arms, "a") as f:
            f.write("td | hadur117.Hadur 3.22td | x\n")
        old, lock_prep.TD_LINES = lock_prep.TD_LINES, lines
        try:
            out = self.run_prep([("a.A 1", "td", "2.0"), ("b.B 2", "td", "1.0")])
            self.assertEqual("stopGoShifts\ta.A 1\naims\t0 0.000000000 b.B 2\n", open(os.path.join(out, "td.list")).read())
            self.assertIn("LINE_DROP=%s bash ./build-ablation.sh tdrop" % os.path.join(out, "td.list").replace(os.sep, "/"),
                          open(os.path.join(out, "build.sh")).read())
            arms = os.path.join(self.d, "arms.tsv")
            with open(arms, "w") as f:
                f.write("arm\trobot\topponent\ntd\tH\ta.A 1\ntd\tH\tb.B 2\ntd\tH\tc.C 3\n")
            picked = os.path.join(self.d, "picked.tsv")
            lock_prep.restrict(arms, out, picked)
            self.assertEqual(["td\tH\ta.A 1\n", "td\tH\tb.B 2\n"], open(picked).readlines()[1:])
            with self.assertRaises(SystemExit):
                self.run_prep([("c.C 3", "td", "5.0")])
        finally:
            lock_prep.TD_LINES = old

    def test_race_power_with_bands_builds_both_lists(self):
        lines = os.path.join(self.d, "pb.txt")
        with open(lines, "w") as f:
            f.write("0.77 0.73 0.41 0.12 a.A 1\n")
        with open(self.arms, "a") as f:
            f.write("rppb | hadur117.Hadur 3.22rppb | x\n")
        old, lock_prep.PB_LINES = lock_prep.PB_LINES, lines
        try:
            out = self.run_prep([("a.A 1", "rppb", "10.0")])
            self.assertEqual("a.A 1\n", open(os.path.join(out, "rppb.list")).read())
            self.assertEqual("0.77 0.73 0.41 0.12 a.A 1\n", open(os.path.join(out, "rppb-pb.list")).read())
            fwd = lambda n: os.path.join(out, n).replace(os.sep, "/")
            self.assertIn("RACE_POWER=%s POWER_BAND=%s bash ./build-ablation.sh rplist,pblist" % (fwd("rppb.list"), fwd("rppb-pb.list")),
                          open(os.path.join(out, "build.sh")).read())
            arms = os.path.join(self.d, "arms.tsv")
            with open(arms, "w") as f:
                f.write("arm\trobot\topponent\nrppb\tH\ta.A 1\nrppb\tH\tb.B 2\n")
            picked = os.path.join(self.d, "picked.tsv")
            lock_prep.restrict(arms, out, picked)
            self.assertEqual(["rppb\tH\ta.A 1\n"], open(picked).readlines()[1:])
        finally:
            lock_prep.PB_LINES = old

if __name__ == "__main__":
    unittest.main()
