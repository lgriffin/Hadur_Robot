import contextlib, csv, io, os, sys, tempfile, unittest

sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
import posture_read


def w(path, header, rows):
    with open(path, "w", newline="") as f:
        wr = csv.writer(f, delimiter="\t", lineterminator="\n")
        wr.writerow(header)
        wr.writerows(rows)


class PostureReadTest(unittest.TestCase):
    def test_postures(self):
        d = tempfile.mkdtemp()
        check = os.path.join(d, "check.tsv")
        w(check, ["opponent", "control", "control_n", "m_minus_c", "m_n"],
          [["a.Rail 1", 80, 4, 0, 2], ["b.Tempo 1", 80, 4, 0, 2], ["c.Close 1", 80, 4, 0, 2], ["d.Shield 1", 80, 4, 0, 2],
           ["e.Hold 1", 80, 4, 0, 2], ["f.None 1", 80, 4, 0, 2], ["g.Easy 1", 95, 4, 0, 2]])
        ledger = os.path.join(d, "ledger.tsv")
        w(ledger, ["name", "cls"], [["a.Rail 1", "mid"], ["b.Tempo 1", "mid"], ["c.Close 1", "close"], ["e.Hold 1", "mid"]])
        th = ["opp", "score_c", "dmg_taken_c", "score_bb", "dmg_taken_bb", "score_dg", "dmg_taken_dg"]
        trace = os.path.join(d, "trace.tsv")
        w(trace, th, [["a.Rail_1", 70, 900, 80, 700, 75, 850], ["b.Tempo_1", 70, 900, 80, 700, 75, 850],
                      ["c.Close_1", 70, 900, 80, 700, 75, 850], ["d.Shield_1", 70, 900, 80, 700, 75, 850],
                      ["e.Hold_1", 85, 500, 80, 700, 75, 850]])
        ph = ["opp", "arm", "gap", "wall_pos", "dist_pos"]
        path = os.path.join(d, "path.tsv")
        w(path, ph, [["a.Rail_1", "bb", -2.0, -1.2, -0.1], ["b.Tempo_1", "bb", -2.0, -0.1, -0.2],
                     ["e.Hold_1", "bb", -1.0, -0.5, 0]])
        bins = os.path.join(d, "bins.tsv")
        w(bins, ["opp", "arm", "feature", "bin", "bullets", "hits"],
          [["a.Rail_1", "bb", "wall", "<30", 60, 3], ["a.Rail_1", "bb", "wall", "90-130", 40, 5],
           ["a.Rail_1", "bb", "dist", ">=550", 20, 1], ["a.Rail_1", "bb", "dist", "250-350", 80, 8]])
        shield = os.path.join(d, "Shield.java")
        open(shield, "w").write('  "d.Shield 1",\n')
        nc = os.path.join(d, "nc.txt")
        open(nc, "w").write("# x\nc.Close 1 | long-range learner\n")
        out = os.path.join(d, "out.tsv")
        posture_read.main(["--check", check, "--ledger", ledger, "--trace", trace, "--path", path, "--bins", bins,
                           "--shield", shield, "--not-close", nc, "--out", out])
        moved = {r["opp"]: r["posture"] for r in csv.DictReader(open(out), delimiter="\t")}
        self.assertNotEqual("KEEP-OUT", moved["c.Close 1"])
        out = os.path.join(d, "out.tsv")
        posture_read.main(["--check", check, "--ledger", ledger, "--trace", trace, "--path", path, "--bins", bins,
                           "--shield", shield, "--out", out])
        rows = {r["opp"]: r for r in csv.DictReader(open(out), delimiter="\t")}
        self.assertEqual(
            {"a.Rail 1": "RAIL", "b.Tempo 1": "TEMPO", "c.Close 1": "KEEP-OUT", "d.Shield 1": "SHIELD",
             "e.Hold 1": "HOLD", "f.None 1": "NOTRACE"},
            {k: v["posture"] for k, v in rows.items()})
        self.assertNotIn("g.Easy 1", rows)
        self.assertEqual("ok", rows["a.Rail 1"]["path"])
        self.assertEqual("none", rows["d.Shield 1"]["path"] if rows["d.Shield 1"]["best"] else "none")
        self.assertEqual("0.600", rows["a.Rail 1"]["wall_best"])
        self.assertEqual("0.200", rows["a.Rail 1"]["far450_best"])

    def run_read(self, d, check_rows, trace_rows=(), bin_rows=()):
        """Run the tool on small tables in folder d; returns ({opp: row}, what it printed)."""
        check, ledger, trace = os.path.join(d, "check.tsv"), os.path.join(d, "ledger.tsv"), os.path.join(d, "trace.tsv")
        path, bins, out = os.path.join(d, "path.tsv"), os.path.join(d, "bins.tsv"), os.path.join(d, "out.tsv")
        w(check, ["opponent", "control", "control_n", "m_minus_c", "m_n"], check_rows)
        w(ledger, ["name", "cls"], [])
        w(trace, ["opp", "score_c", "dmg_taken_c", "score_bb", "dmg_taken_bb", "score_dg", "dmg_taken_dg"], trace_rows)
        w(path, ["opp", "arm", "gap", "wall_pos", "dist_pos"], [])
        w(bins, ["opp", "arm", "feature", "bin", "bullets", "hits"], bin_rows)
        said = io.StringIO()
        with contextlib.redirect_stdout(said):
            posture_read.main(["--check", check, "--ledger", ledger, "--trace", trace, "--path", path, "--bins", bins,
                               "--out", out])
        with open(out, newline="") as f:
            return {r["opp"]: r for r in csv.DictReader(f, delimiter="\t")}, said.getvalue()

    def test_master_score_is_the_control_plus_its_difference(self):
        # the check's control column is the released robot: master is 8 up on the first and 10 down on the second
        rows, said = self.run_read(tempfile.mkdtemp(), [["h.Up 1", 85, 4, 8, 2], ["i.Down 1", 95, 4, -10, 2],
                                                         ["j.NoMaster 1", 70, 4, "", 0]])
        self.assertEqual(["i.Down 1"], list(rows))
        self.assertEqual("85.000", rows["i.Down 1"]["score_check"])
        self.assertIn("robots under 90: 1", said)

    def test_the_edge_splits_into_what_makes_damage(self):
        def arm(opp, a, fired, down, hits):
            met = fired - down
            return [[opp, a, "shotdown", "all", fired, down], [opp, a, "wall", "<30", met // 2, hits // 2],
                    [opp, a, "wall", "90-130", met - met // 2, hits - hits // 2]]
        bins = (arm("a.Shot_1", "c", 5000, 500, 450) + arm("a.Shot_1", "bb", 5000, 3500, 150)   # bb shoots two in three down
                + arm("b.Hit_1", "c", 5000, 500, 450) + arm("b.Hit_1", "bb", 5000, 500, 300)      # bb is hit a third less
                + arm("c.Few_1", "c", 6000, 600, 540) + arm("c.Few_1", "bb", 4000, 400, 360)      # the enemy fires a third fewer at bb
                + arm("d.Soft_1", "c", 5000, 500, 450) + arm("d.Soft_1", "bb", 5000, 500, 450)    # the same bullets, weaker hits
                + arm("e.Worse_1", "c", 5000, 500, 300) + arm("e.Worse_1", "bb", 5000, 500, 450))
        trace = [["a.Shot_1", 70, 900, 80, 300, 60, 950], ["b.Hit_1", 70, 900, 80, 600, 60, 950],
                 ["c.Few_1", 70, 900, 80, 600, 60, 950], ["d.Soft_1", 70, 900, 80, 600, 60, 950],
                 ["e.Worse_1", 80, 600, 70, 900, 60, 950], ["f.NoBins_1", 70, 900, 80, 600, 60, 950]]
        names = ["a.Shot 1", "b.Hit 1", "c.Few 1", "d.Soft 1", "e.Worse 1", "f.NoBins 1"]
        rows, said = self.run_read(tempfile.mkdtemp(), [[n, 80, 4, 0, 2] for n in names], trace, bins)
        self.assertEqual({"a.Shot 1": "shot_down", "b.Hit 1": "hits", "c.Few 1": "fired", "d.Soft 1": "power",
                          "e.Worse 1": "", "f.NoBins 1": ""}, {n: rows[n]["edge_lead"] for n in names})
        for n in names[:5]:
            parts = [float(rows[n]["edge_" + k]) for k in posture_read.PARTS]
            self.assertAlmostEqual(sum(parts), float(rows[n]["edge"]), places=2, msg=n)
        self.assertEqual(["0.000", "600.000", "0.000", "0.000"], [rows["a.Shot 1"]["edge_" + k] for k in posture_read.PARTS])
        self.assertEqual(("-300.000", ""), (rows["e.Worse 1"]["edge"], rows["e.Worse 1"]["edge_lead"]))
        self.assertEqual(("300.000", ""), (rows["f.NoBins 1"]["edge"], rows["f.NoBins 1"]["edge_fired"]))
        # no path rows here, so each traced robot reads TEMPO: two of the four the leader leads on are not a posture's to win
        self.assertIn("on the 4 robots where it takes less and the edge splits: 1500 a battle", said)
        self.assertIn("fired 20%, shot down 40%, hits 20%, power 20%", said)
        self.assertIn("2 RAIL or TEMPO robots have an edge led by bullets shot down or fired", said)

    def test_the_panel_is_the_robots_that_need_a_trace(self):
        """Master under 90 on the check, no committed leader trace, not shield-listed, not close, not a reference."""
        bench = os.path.join(os.path.dirname(os.path.abspath(__file__)), "..")
        local = os.path.join(bench, "..", "docs", "bench", "local")
        fold = posture_read.fold
        ledger = {fold(r["name"]): r for r in posture_read.read_tsv(os.path.join(bench, "field-ledger.tsv"))}
        shield = posture_read.shield_names(os.path.join(bench, "..", "hadur-robot", "src", "main", "java", "hadur117",
                                                        "ShieldListData.java"))
        traced = {fold(r["opp"]) for r in posture_read.read_tsv(os.path.join(local, "pc-leader-trace-per-robot.tsv"))}
        need = set()
        for r in posture_read.read_tsv(os.path.join(local, "pc-aps-check3-per-robot.tsv")):
            key = fold(r["opponent"])
            if float(r["control"]) + float(r["m_minus_c"]) >= 90 or key in traced or key in (fold("kc.mega.BeepBoop 2.0"), fold("jk.mega.DrussGT 3.1.20")):
                continue
            if posture_read.is_shield(shield, r["opponent"]) or (ledger.get(key) or {}).get("cls") == "close":
                continue
            need.add(key)
        with open(os.path.join(bench, "panel-posture-gap.txt"), encoding="utf-8") as f:
            panel = [fold(line.split(" | ")[0]) for line in f if " | " in line and not line.startswith("#")]
        self.assertEqual(len(panel), len(set(panel)))
        self.assertEqual(need, set(panel))


if __name__ == "__main__":
    unittest.main()
