import os, random, tempfile, unittest
import pool_gate


def table(effect, n=40, noise=0.3, tail=0.0):
    rng = random.Random(1)
    rows = ["opponent\tarm\tseed\tscore_share\tok"]
    for i in range(n):
        base = 0.6 + rng.random() * 0.2
        e = effect + (tail if i < n // 10 else 0)
        for arm, shift in (("c", 0), ("aa", rng.gauss(0, noise) / 100), ("x", e / 100 + rng.gauss(0, noise) / 100)):
            for s in range(3):
                rows.append("r%d\t%s\t%d\t%.4f\ttrue" % (i, arm, s + 1, base + shift + rng.gauss(0, .002)))
    return "\n".join(rows) + "\n"


def run(text, **kw):
    with tempfile.NamedTemporaryFile("w", suffix=".tsv", delete=False) as f:
        f.write(text)
    try:
        means = pool_gate.read(f.name)
    finally:
        os.unlink(f.name)
    return pool_gate.gate(means, "x", **kw)


class PoolGateTest(unittest.TestCase):
    def test_clear_gain_passes(self):
        r, _ = run(table(3.0))
        self.assertTrue(r["pass"])

    def test_flat_fails(self):
        r, _ = run(table(0.0))
        self.assertFalse(r["pass"])

    def test_gain_with_a_collapsing_tenth_fails_worst(self):
        r, _ = run(table(3.0, tail=-20.0))
        self.assertFalse(r["pass_worst"])

    def test_thin_table_is_not_judged(self):
        r, why = run(table(3.0, n=5))
        self.assertIsNone(r)
        self.assertIn("only 5", why)


class PanelCoverageTest(unittest.TestCase):
    def test_a_missing_robot_is_too_thin(self):
        with tempfile.TemporaryDirectory() as d:
            t = os.path.join(d, "a.tsv"); pn = os.path.join(d, "p.txt")
            open(t, "w").write(table(3.0, n=30))
            open(pn, "w").write("".join("r%d | surfed | x.jar\n" % i for i in range(31)))
            self.assertEqual(pool_gate.main([t, "--panel", pn, "--seeds", "3", "--arm", "x"]), 2)
            open(pn, "w").write("".join("r%d | surfed | x.jar\n" % i for i in range(30)))
            self.assertEqual(pool_gate.main([t, "--panel", pn, "--seeds", "3", "--arm", "x"]), 0)
            self.assertEqual(pool_gate.main([t, "--panel", pn, "--seeds", "4", "--arm", "x"]), 2)

    def test_repeated_seed_does_not_stand_for_a_missing_one(self):
        with tempfile.TemporaryDirectory() as d:
            t = os.path.join(d, "a.tsv"); pn = os.path.join(d, "p.txt"); out = os.path.join(d, "r.md")
            lines = table(3.0, n=30).splitlines()
            lines = [l for l in lines if not (l.startswith("r0\tx\t3\t"))] + [l for l in lines if l.startswith("r0\tx\t2\t")]
            open(t, "w").write("\n".join(lines) + "\n")
            open(pn, "w").write("".join("r%d | surfed | x.jar\n" % i for i in range(30)))
            open(out, "w").write("old pass")
            self.assertEqual(pool_gate.main([t, "--panel", pn, "--seeds", "3", "--arm", "x", "--out", out]), 2)
            self.assertIn("Too thin", open(out).read())


if __name__ == "__main__":
    unittest.main()
