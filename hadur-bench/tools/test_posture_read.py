import csv, os, sys, tempfile, unittest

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


if __name__ == "__main__":
    unittest.main()
