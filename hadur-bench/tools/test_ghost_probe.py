import csv
import os
import subprocess
import sys
import tempfile
import unittest

TOOL = os.path.join(os.path.dirname(__file__), "ghost_probe.py")
HEAD = ["arm", "opponent", "side", "shots_1.0-1.7", "hit_pct_1.0-1.7", "score_share"]


class GhostProbeTest(unittest.TestCase):
    def test_ranks_robots_that_are_hit(self):
        d = tempfile.mkdtemp()
        with open(d + "/cells.tsv", "w", newline="", encoding="utf8") as f:
            w = csv.writer(f, delimiter="\t")
            w.writerow(HEAD)
            w.writerows([["gall", "A", "us", 30, 76.9, 77.5], ["c", "A", "us", 0.1, "", 36.0],
                         ["gall", "B", "us", 9, 3.0, 2.0], ["c", "B", "us", 0.1, "", 42.0],
                         ["gall", "C", "us", 1, 90.0, 50.0], ["c", "C", "us", 0.1, "", 50.0]])
        out = subprocess.run([sys.executable, TOOL, d + "/cells.tsv", d + "/read"], capture_output=True, text=True)
        self.assertEqual(0, out.returncode, out.stderr)
        rows = list(csv.DictReader(open(d + "/read.tsv"), delimiter="\t"))
        self.assertEqual("A", rows[0]["opponent"], "the candidate is first")
        self.assertEqual("True", rows[0]["candidate"])
        self.assertEqual("False", rows[1]["candidate"], "a robot that dodges is no candidate")
        self.assertEqual("False", rows[2]["candidate"], "a hit rate on under 3 shots a round is no candidate")


if __name__ == "__main__":
    unittest.main()
