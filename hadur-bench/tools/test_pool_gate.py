import os, random, tempfile, unittest
import pool_gate


def table(effect, n=40, noise=0.3, tail=0.0):
    rng = random.Random(1)
    rows = ["opponent\tarm\tscore_share\tok"]
    for i in range(n):
        base = 0.6 + rng.random() * 0.2
        e = effect + (tail if i < n // 10 else 0)
        for arm, shift in (("c", 0), ("aa", rng.gauss(0, noise) / 100), ("x", e / 100 + rng.gauss(0, noise) / 100)):
            for s in range(3):
                rows.append("r%d\t%s\t%.4f\ttrue" % (i, arm, base + shift + rng.gauss(0, .002)))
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


if __name__ == "__main__":
    unittest.main()
