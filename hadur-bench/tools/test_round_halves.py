"""BENCH-627: tools/round_halves.py reads battle folders by arm and prints the bank test."""
import os
import sys
import tempfile
import unittest

sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
import round_halves  # noqa: E402


def write(root, name, score, theirs, skips, their, wins, ok="true"):
    d = os.path.join(root, "battles", name)
    os.makedirs(d)
    with open(os.path.join(d, "result.csv"), "w") as f:
        f.write("ok,score,theirScore,skippedTurns\n%s,%s,%s,%s\n" % (ok, score, theirs, skips))
    if wins is not None:
        with open(os.path.join(d, "rounds.tsv"), "w") as f:
            f.write("build\topponent\tseed\tround\twon\n")
            for i, w in enumerate(wins):
                f.write("b\to\t1\t%d\t%d\n" % (i, w))
    with open(os.path.join(d, "their-skips.txt"), "w") as f:
        f.write("%d\n" % their)


class RoundHalvesTest(unittest.TestCase):
    def test_bank_line_and_halves(self):
        root = tempfile.mkdtemp()
        for s in range(1, 5):
            write(root, "x.A_1-%d-c" % s, 50 + s, 50 - s, 10, 40, [1] * 15 + [0] * 20)
            write(root, "x.A_1-%d-aa" % s, 51 + s, 49 - s, 12, 41, [1] * 15 + [0] * 20)
            write(root, "x.A_1-%d-am" % s, 70 + s, 30 - s, 20, 42, [1] * 35)
        write(root, "x.A_1-9-c", 0, 0, 0, 0, [], ok="false")  # a failed battle is left out
        write(root, "x.A_1-9-aa", 52, 48, 12, 41, None)  # no round file: counted in share, not in rounds
        md = os.path.join(root, "r.md")
        self.assertEqual(0, round_halves.main([root, "--arm", "am", "--controls", "c,aa", "--out", md]))
        text = open(md).read()
        self.assertIn("| c | 4 | 52.5 |", text)
        self.assertIn("| am | 4 | 72.5 | 0.6 | 4 | 100% | 100% | 20.0 | 42.0 |", text)
        self.assertIn("| c | 4 | 52.5 | 0.6 | 4 | 100% | 0% |", text)
        self.assertIn("| aa | 5 | ", text)
        self.assertIn(" | 4 | 100% | 0% | 12.0 | 41.0 |", text)
        self.assertIn("| c | lower half |", text)
        self.assertIn(": PASS (skips 20.0)", text)
        self.assertEqual(0, round_halves.main([root, "--arm", "am", "--skips", "15", "--out", md]))
        self.assertIn(": FAIL (skips 20.0)", open(md).read())


if __name__ == "__main__":
    unittest.main()
