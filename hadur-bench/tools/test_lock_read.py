import csv, gzip, os, random, subprocess, sys, tempfile, unittest

HERE = os.path.dirname(os.path.abspath(__file__))
sys.path.insert(0, HERE)
import lock_read


def rows(path, spec):
    """spec: list of (opp, round, t, hit, power); hits and misses alike share one stratum."""
    with gzip.open(path, "wt") as f:
        w = csv.writer(f, delimiter="\t")
        w.writerow("arm opp seed round t0 why pow dist wall".split())
        for opp, rnd, t, hit, power in spec:
            w.writerow(["c", opp, "1", rnd, t, "hit" if hit else "wall", power, 400, 100])


class LockReadTest(unittest.TestCase):
    """The after-hit excess."""
    # @Tag("BENCH-400")

    def test_excess_is_positive_when_hits_cluster(self):
        # Half the rounds are hot (every bullet lands), half cold (none does): a hit predicts the next.
        spec = []
        for rnd in range(40):
            for k in range(8):
                spec.append(("a.B", rnd, 10 * k, int(rnd % 2 == 0), 2.0))
        with tempfile.TemporaryDirectory() as d:
            p = os.path.join(d, "r.tsv.gz")
            rows(p, spec)
            data = lock_read.load(p, None, 1.5)
            n, res = lock_read.read_opp(data[("c", "a.B")], 6)
        self.assertEqual(n, 320)
        self.assertGreater(res[1][0], 0.5)

    def test_light_bullets_are_ignored(self):
        with tempfile.TemporaryDirectory() as d:
            p = os.path.join(d, "r.tsv.gz")
            rows(p, [("a.B", 0, t, 1, 1.0) for t in range(10)])
            self.assertEqual(len(lock_read.load(p, None, 1.5)), 0)

    def test_no_clustering_reads_near_zero(self):
        rng = random.Random(1)
        spec = []
        for rnd in range(2000):
            for k in range(8):
                spec.append(("a.B", rnd, 10 * k, int(rng.random() < 0.2), 2.0))
        with tempfile.TemporaryDirectory() as d:
            p = os.path.join(d, "r.tsv.gz")
            rows(p, spec)
            data = lock_read.load(p, None, 1.5)
            _, res = lock_read.read_opp(data[("c", "a.B")], 6)
        self.assertLess(abs(res[1][0]), 0.03)


if __name__ == "__main__":
    unittest.main()
