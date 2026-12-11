import csv
import os
import subprocess
import sys
import tempfile
import unittest

TOOL = os.path.join(os.path.dirname(__file__), "ghost_probe.py")
HEAD = ["arm", "opponent", "side", "battles", "rounds", "bump_shots", "bump_hit_pct", "score_share"]


class GhostProbeTest(unittest.TestCase):
    def test_ranks_robots_that_are_hit(self):
        d = tempfile.mkdtemp()
        with open(d + "/cells.tsv", "w", newline="", encoding="utf8") as f:
            w = csv.writer(f, delimiter="\t")
            w.writerow(HEAD)
            w.writerows([["gall", "A", "us", 1, 8, 240, 76.9, 77.5], ["c", "A", "us", 1, 8, 0, "", 36.0],
                         ["gall", "B", "us", 1, 8, 72, 3.0, 2.0], ["c", "B", "us", 1, 8, 0, "", 42.0],
                         ["gall", "C", "us", 1, 8, 8, 90.0, 50.0], ["c", "C", "us", 1, 8, 0, "", 50.0],
                         ["gall", "D", "us", 1, 8, 240, 80.0, 70.0],
                         ["gall", "E", "us", 2, 16, 480, 80.0, 70.0], ["c", "E", "us", 1, 8, 0, "", 40.0]])
        out = subprocess.run([sys.executable, TOOL, d + "/cells.tsv", d + "/read"], capture_output=True, text=True)
        self.assertEqual(0, out.returncode, out.stderr)
        rows = list(csv.DictReader(open(d + "/read.tsv"), delimiter="\t"))
        self.assertEqual("A", rows[0]["opponent"], "the candidate is first")
        self.assertEqual("True", rows[0]["candidate"])
        self.assertEqual("False", rows[1]["candidate"], "a robot that dodges is no candidate")
        self.assertEqual("False", rows[2]["candidate"], "a hit rate on under 3 shots a round is no candidate")
        d_row = [r for r in rows if r["opponent"] == "D"][0]
        self.assertEqual("False", d_row["candidate"], "no master battle, no candidate")
        self.assertEqual("False", d_row["paired"])
        e_row = [r for r in rows if r["opponent"] == "E"][0]
        self.assertEqual("False", e_row["candidate"], "unequal battle counts are no candidate")
        self.assertIn("no master battle", open(d + "/read.md").read())


if __name__ == "__main__":
    unittest.main()
