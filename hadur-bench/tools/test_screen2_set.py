import os
import tempfile
import unittest

import screen2_set as s


ROWS = [
    {"robot": "a", "mean_lead": "5.0", "picked": "yes"},
    {"robot": "b", "mean_lead": "2.9", "picked": "no"},
    {"robot": "c", "mean_lead": "-8.0", "picked": "no"},
    {"robot": "d", "mean_lead": "-8.1", "picked": "no"},
    {"robot": "e", "mean_lead": "n/a", "picked": "no"},
]
PANEL = ["%s | newform2 | %s.jar" % (n, n) for n in "abcde"]


class Screen2SetTest(unittest.TestCase):
    def test_drops_picked_failed_and_far_below(self):
        self.assertEqual(["b | newform2 | b.jar", "c | newform2 | c.jar"], s.pick(ROWS, PANEL, -8.0))

    def test_missing_table_stops_with_two(self):
        with tempfile.TemporaryDirectory() as d:
            self.assertEqual(2, s.main([os.path.join(d, "none.tsv"), "--panel", "p", "--out", os.path.join(d, "o")]))


if __name__ == "__main__":
    unittest.main()
