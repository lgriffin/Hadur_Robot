import csv, os, subprocess, sys, tempfile, unittest
import numpy as np

HERE = os.path.dirname(os.path.abspath(__file__))
sys.path.insert(0, HERE)
import danger_shuffle as ds


def write(rows, path):
    with open(path, "w", newline="") as f:
        w = csv.writer(f, delimiter="\t")
        w.writerow("arm opp why pow dist gf gfme".split())
        w.writerows(rows)


class DangerShuffleTest(unittest.TestCase):
    def rows(self, dodge):
        rng = np.random.default_rng(3)
        out = []
        for _ in range(4000):
            gf = rng.uniform(-1, 1)
            if dodge:  # stands away from where the bullet goes
                me = gf + rng.choice([-1, 1]) * rng.uniform(0.25, 1.0)
            else:
                me = rng.uniform(-1, 1)
            out.append(("c", "x", "wall", 1.5, 400, gf, me))
        return out

    def test_independent_position_gives_ratio_one(self):
        with tempfile.TemporaryDirectory() as d:
            p = os.path.join(d, "r.tsv"); write(self.rows(False), p)
            rows, _, _, _ = ds.read(p)
            obs, exp, _, _ = ds.ratio(rows[("c", "x")])
            self.assertAlmostEqual(obs / exp, 1.0, delta=0.15)

    def test_dodging_position_gives_ratio_below_one(self):
        with tempfile.TemporaryDirectory() as d:
            p = os.path.join(d, "r.tsv"); write(self.rows(True), p)
            rows, _, _, _ = ds.read(p)
            obs, exp, _, _ = ds.ratio(rows[("c", "x")])
            self.assertLess(obs / exp, 0.4)

    def test_shot_down_bullets_are_counted_apart(self):
        with tempfile.TemporaryDirectory() as d:
            p = os.path.join(d, "r.tsv")
            write(self.rows(False) + [("c", "x", "bhb", 1.5, 400, 0.0, 0.0)] * 100, p)
            rows, shot, total, _ = ds.read(p)
            self.assertEqual(len(rows[("c", "x")]), 4000)
            self.assertEqual(shot[("c", "x")], 100)


if __name__ == "__main__":
    unittest.main()
