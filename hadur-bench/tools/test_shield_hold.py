import csv, os, sys, tempfile, unittest

sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
import shield_hold


def arms(path, rows):
    with open(path, "w", newline="") as f:
        w = csv.writer(f, delimiter="\t", lineterminator="\n")
        w.writerow(["arm", "opponent", "seed", "ok", "score_share", "skippedTurns"])
        for o, shares, skips in rows:
            for i, s in enumerate(shares):
                w.writerow(["c", o, i, "true", s, skips])


class ShieldHoldTest(unittest.TestCase):
    def test_drop(self):
        d = tempfile.mkdtemp()
        hi, lo = os.path.join(d, "hi.tsv"), os.path.join(d, "lo.tsv")
        arms(hi, [("A", [0.95, 0.9, 0.92, 0.9], 2), ("B", [0.9, 0.9, 0.9], 1)])
        arms(lo, [("A", [0.95, 0.7, 0.65, 0.7], 20), ("B", [0.9, 0.9, 0.9], 1)])
        out = os.path.join(d, "o.tsv")
        shield_hold.main([out, "hi=" + hi, "lo=" + lo])
        rows = {r["opp"]: r for r in csv.DictReader(open(out), delimiter="\t")}
        self.assertEqual("100", rows["A"]["hi_held"])
        self.assertEqual("25", rows["A"]["lo_held"])
        self.assertEqual("75", rows["A"]["lo_broke"])
        self.assertEqual("-75", rows["A"]["lo_d_held"])
        self.assertEqual("0", rows["B"]["lo_d_held"])
        self.assertIn("1 robots lose 25", open(out[:-4] + ".md").read())


if __name__ == "__main__":
    unittest.main()
