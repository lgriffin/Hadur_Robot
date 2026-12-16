import csv, os, random, sys, tempfile, unittest

sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
import pairing_read as pr

HEAD = ["arm", "robot", "opponent", "role", "seed", "ok", "score_share", "firsts"]


def write(path, spec, seeds=6, noise=0.5):
    """spec: opponent -> {arm: (share, rounds won)}."""
    rng = random.Random(5)
    with open(path, "w", newline="") as f:
        w = csv.writer(f, delimiter="\t")
        w.writerow(HEAD)
        for opp, arms in spec.items():
            for arm, (share, won) in arms.items():
                for s in range(1, seeds + 1):
                    w.writerow([arm, "x", opp, "r", s, "true", (share + rng.uniform(-noise, noise)) / 100, won])


def card(**kw):
    base = dict(c=(60, 30), aa=(60, 30), bm=(60, 30), bp=(60, 30), bq=(60, 30), bb=(70, 33))
    base.update(kw)
    return base


class PairingTest(unittest.TestCase):
    def run_read(self, spec):
        d = tempfile.mkdtemp()
        p, out, tsv = (os.path.join(d, n) for n in ("a.tsv", "r.md", "r.tsv"))
        write(p, spec)
        rc = pr.main([p, "--out", out, "--tsv", tsv, "--min-seeds", "5"])
        return rc, open(out).read(), list(csv.DictReader(open(tsv), delimiter="\t"))

    def test_power_and_aim_effects_are_read_against_bm(self):
        spec = {"r%d" % i: card(bm=(58, 29), bp=(66, 32), bq=(59, 29)) for i in range(5)}
        rc, md, rows = self.run_read(spec)
        self.assertEqual(rc, 0)
        self.assertAlmostEqual(float(rows[0]["mover_share"]), -2, delta=0.6)
        self.assertAlmostEqual(float(rows[0]["power_share"]), 8, delta=0.6)
        self.assertAlmostEqual(float(rows[0]["aim_share"]), 1, delta=0.6)
        self.assertEqual(rows[0]["bp_holds"], "True")
        self.assertEqual(rows[0]["bq_holds"], "False")
        self.assertIn("power (bp - bm)", md)

    def test_pilot_stops_on_a_hybrid_that_loses_its_rounds(self):
        d = tempfile.mkdtemp()
        p = os.path.join(d, "a.tsv")
        write(p, {"r0": card(bq=(57, 17)), "r1": card(bq=(57, 17))})
        self.assertEqual(pr.main([p, "--validate", "--expect-opps", "2", "--expect-seeds", "5"]), 3)
        write(p, {"r0": card(), "r1": card()})
        self.assertEqual(pr.main([p, "--validate", "--expect-opps", "2", "--expect-seeds", "5"]), 0)

    def test_short_scan_is_refused(self):
        d = tempfile.mkdtemp()
        p = os.path.join(d, "a.tsv")
        write(p, {"r0": card()}, seeds=3)
        self.assertEqual(pr.main([p, "--min-seeds", "10", "--expect-panel", "1"]), 2)


if __name__ == "__main__":
    unittest.main()
