import os, tempfile, unittest
import rebuild_arms


def row(arm, opp, seed, ok="true"):
    c = [arm, "r.jar", opp, "band", str(seed), "1", "1", ok, "35"] + ["0"] * (len(rebuild_arms.HEADER.split("\t")) - 9)
    return "\t".join(c)


class RebuildTest(unittest.TestCase):
    def make(self, d, rows):
        for i, r in enumerate(rows):
            p = os.path.join(d, "battles", "b%d" % i)
            os.makedirs(p)
            open(os.path.join(p, "arm-row.tsv"), "w").write(r + "\n")

    def test_rebuilds_sorted_and_counts(self):
        with tempfile.TemporaryDirectory() as d:
            self.make(d, [row("c", "z", 1), row("aa", "a", 2, "false")])
            open(os.path.join(d, "battles", "b0", "arm-row.stale.tsv"), "w").write("junk\n")
            self.assertEqual(rebuild_arms.main([d, "--expect", "2"]), 0)
            lines = open(os.path.join(d, "arms.tsv")).read().splitlines()
            self.assertEqual(lines[0], rebuild_arms.HEADER)
            self.assertTrue(lines[1].startswith("aa\t") and lines[2].startswith("c\t"))

    def test_wrong_count_writes_nothing(self):
        with tempfile.TemporaryDirectory() as d:
            self.make(d, [row("c", "z", 1)])
            self.assertEqual(rebuild_arms.main([d, "--expect", "2"]), 2)
            self.assertFalse(os.path.exists(os.path.join(d, "arms.tsv")))


if __name__ == "__main__":
    unittest.main()
