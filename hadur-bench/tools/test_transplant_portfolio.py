import csv, os, random, sys, tempfile, unittest

sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
import transplant_portfolio as tp

HEAD = ["arm", "robot", "opponent", "role", "seed", "ok", "score_share"]


def write(path, spec, seeds=6, noise=0.5):
    """spec: opponent -> {arm: base share}."""
    rng = random.Random(3)
    with open(path, "w", newline="") as f:
        w = csv.writer(f, delimiter="\t")
        w.writerow(HEAD)
        for opp, arms in spec.items():
            for arm, base in arms.items():
                for s in range(1, seeds + 1):
                    w.writerow([arm, "x", opp, "r", s, "true", (base + rng.uniform(-noise, noise)) / 100])


class PortfolioTest(unittest.TestCase):
    def run_card(self, spec, **kw):
        d = tempfile.mkdtemp()
        p, out, tsv = (os.path.join(d, n) for n in ("a.tsv", "r.md", "r.tsv"))
        write(p, spec, **kw)
        rc = tp.main([p, "--out", out, "--tsv", tsv, "--boot", "200"])
        return rc, open(out).read(), list(csv.DictReader(open(tsv), delimiter="\t"))

    def test_gain_where_the_mover_leads_and_nothing_on_aa(self):
        spec = {"w%d" % i: dict(c=60, aa=60, bm=68, bb=70) for i in range(7)}
        spec.update({"b.Flat": dict(c=70, aa=70, bm=70, bb=71), "c.Lose": dict(c=70, aa=70, bm=60, bb=80),
                     "d.Flat": dict(c=50, aa=50, bm=50, bb=50)})
        rc, md, rows = self.run_card(spec)
        self.assertEqual(rc, 0)
        held = {r["opponent"]: r["bm_holds"] for r in rows}
        self.assertEqual(held["w0"], "True")
        self.assertEqual(held["c.Lose"], "False")
        self.assertEqual(held["b.Flat"], "False")
        # bm picks the seven winners (+8 each) of ten robots: 56 / 10 = 5.6
        self.assertRegex(md, r"bm \(BeepBoop's mover under our gun\) \| \d+\.\d \| \+5\.[4-8]")
        self.assertIn("PASSED", md)
        self.assertRegex(md, r"aa \(A/A control\) \| [\d.]+ \| [+-]0\.0")

    def test_gate_not_met_when_nothing_leads(self):
        spec = {"a": dict(c=60, aa=60, bm=60, bb=60), "b": dict(c=70, aa=70, bm=69, bb=70)}
        rc, md, _ = self.run_card(spec)
        self.assertIn("NOT MET", md)

    def test_too_few_seeds_is_an_error(self):
        d = tempfile.mkdtemp()
        p = os.path.join(d, "a.tsv")
        write(p, {"a": dict(c=60, aa=60, bm=60, bb=60)}, seeds=3)
        self.assertEqual(tp.main([p, "--out", os.path.join(d, "r.md")]), 2)

    def test_short_scan_is_refused(self):
        d = tempfile.mkdtemp()
        p = os.path.join(d, "a.tsv")
        write(p, {"a": dict(c=60, aa=60, bm=60, bb=60), "b": dict(c=60, aa=60, bm=60, bb=60)})
        self.assertEqual(tp.main([p, "--out", os.path.join(d, "r.md"), "--expect-panel", "10"]), 2)
        self.assertEqual(tp.main([p, "--out", os.path.join(d, "r.md"), "--expect-panel", "2", "--boot", "50"]), 0)

    def test_validate_stops_a_wrapper_that_changes_play(self):
        d = tempfile.mkdtemp()
        p = os.path.join(d, "a.tsv")
        spec = {o: dict(c=80, aa=80, hp=70, bm=79, bb=80) for o in ("a", "b")}
        write(p, spec, seeds=2)
        self.assertEqual(tp.main([p, "--validate", "--expect-opps", "2", "--expect-seeds", "2"]), 3)

    def test_validate_requires_the_wrapper_control_when_asked(self):
        d = tempfile.mkdtemp()
        p = os.path.join(d, "a.tsv")
        write(p, {o: dict(c=80, aa=80, bm=79, bb=80) for o in ("a", "b")}, seeds=2)
        self.assertEqual(tp.main([p, "--validate", "--expect-opps", "2", "--expect-seeds", "2"]), 0)
        self.assertEqual(tp.main([p, "--validate", "--require-hp", "--expect-opps", "2", "--expect-seeds", "2"]), 3)
        # one hp seed missing on one robot: a stop, not a crash
        write(p, {o: dict(c=80, aa=80, hp=80, bm=79, bb=80) for o in ("a", "b")}, seeds=2)
        rows = open(p).read().split("\n")
        i = next(k for k, l in enumerate(rows) if l.startswith("hp\t") and "\ta\t" in l)
        del rows[i]
        open(p, "w").write("\n".join(rows))
        self.assertEqual(tp.main([p, "--validate", "--require-hp", "--expect-opps", "2", "--expect-seeds", "2"]), 3)
        write(p, {o: dict(c=80, aa=80, hp=80, bm=79, bb=80) for o in ("a", "b")}, seeds=2)
        self.assertEqual(tp.main([p, "--validate", "--require-hp", "--expect-opps", "2", "--expect-seeds", "2"]), 0)

    def test_validate_stops_an_unsound_hybrid(self):
        d = tempfile.mkdtemp()
        p = os.path.join(d, "a.tsv")
        write(p, {"a": dict(c=80, aa=80, bm=50, bb=80), "b": dict(c=80, aa=80, bm=50, bb=80)}, seeds=2)
        self.assertEqual(tp.main([p, "--validate", "--expect-opps", "2", "--expect-seeds", "2"]), 3)
        write(p, {"a": dict(c=80, aa=80, bm=79, bb=80), "b": dict(c=80, aa=81, bm=78, bb=80)}, seeds=2)
        self.assertEqual(tp.main([p, "--validate", "--expect-opps", "2", "--expect-seeds", "2"]), 0)


if __name__ == "__main__":
    unittest.main()
