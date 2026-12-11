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

    def test_a_hit_still_in_flight_does_not_count(self):
        # Every bullet hits, each in flight for 100 ticks while the next is fired 10 ticks later: none has landed yet.
        with tempfile.TemporaryDirectory() as d:
            p = os.path.join(d, "r.tsv.gz")
            with gzip.open(p, "wt") as f:
                w = csv.writer(f, delimiter="\t")
                w.writerow("arm opp seed round t0 why pow dist wall flight".split())
                for k in range(8):
                    w.writerow(["c", "a.B", "1", 0, 10 * k, "hit", 2.0, 400, 100, 100])
            data = lock_read.load(p, None, 1.5)
            _, res = lock_read.read_opp(data[("c", "a.B")], 6)
        self.assertEqual(res[1][1], 0)

    def test_interval_uses_students_t_by_degrees_of_freedom(self):
        xs = [1.0, -1.0] * 5
        m, lo, hi = lock_read.interval(xs)
        sd = (sum(x * x for x in xs) / 9) ** 0.5
        self.assertAlmostEqual(hi - m, 2.262 * sd / 10 ** 0.5, places=3)

    def test_arm_filter_on_an_armless_export_is_refused(self):
        with tempfile.TemporaryDirectory() as d:
            p = os.path.join(d, "f.tsv.gz")
            with gzip.open(p, "wt") as f:
                f.write("opp\tseed\tround\twave\thit\tpower\tdist\twall\nx\t1\t0\t5\t1\t2.0\t400\t100\n")
            with self.assertRaises(SystemExit):
                lock_read.load(p, ["pla"], 1.5)


if __name__ == "__main__":
    unittest.main()
