import csv
import os
import subprocess
import sys
import tempfile
import unittest

TOOL = os.path.join(os.path.dirname(__file__), "ghost_gate.py")


def run_dir(rows):
    d = tempfile.mkdtemp()
    with open(d + "/arms.tsv", "w", newline="", encoding="utf8") as f:
        w = csv.writer(f, delimiter="\t")
        w.writerow(["arm", "opponent", "seed", "ok"])
        w.writerows(rows)
    return d


class GhostGateTest(unittest.TestCase):
    def gate(self, rows, seeds=10):
        return subprocess.run([sys.executable, TOOL, run_dir(rows), str(seeds), "c,g1", "Beep"], capture_output=True, text=True)

    def test_full_run_passes(self):
        rows = [(a, "kc.mega.BeepBoop 2.0", s, "true") for a in ("c", "g1") for s in range(10)]
        self.assertEqual(0, self.gate(rows).returncode)

    def test_disjoint_failures_fail_the_pair(self):
        rows = [("c", "Beep", s, "true") for s in range(8)] + [("g1", "Beep", s, "true") for s in range(2, 10)]
        out = self.gate(rows)
        self.assertEqual(1, out.returncode, out.stdout)
        self.assertIn("share 6 of 10", out.stdout)

    def test_missing_arm_fails(self):
        rows = [("c", "Beep", s, "true") for s in range(10)]
        self.assertEqual(1, self.gate(rows).returncode)


if __name__ == "__main__":
    unittest.main()
