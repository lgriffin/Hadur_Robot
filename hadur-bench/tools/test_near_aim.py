"""BENCH-355: tools/near_aim.py counts bullets that pass near the aimed guess factor."""
import os
import sys
import tempfile
import unittest

sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
import near_aim as na  # noqa: E402


def row(why, g, a, power="2.0"):
    return {"why": why, "gfme": str(g), "gf": str(a), "pow": power}


class NearAimTest(unittest.TestCase):
    def test_counts(self):
        rows = [row("hit", 0.5, 0.5), row("wall", 0.55, 0.5), row("wall", -0.5, 0.5),
                row("bhb", 0.5, 0.5), row("hit", 0.5, 0.5, "0.3"), row("wall", "nan", 0.5)]
        self.assertEqual(na.count(rows, 0.15, 0.5), [3, 2, 1])

    def test_markdown(self):
        total = {("o.A_1", "c"): [100, 20, 8], ("o.A_1", "kn"): [100, 10, 5]}
        path = os.path.join(tempfile.mkdtemp(), "out.md")
        na.write_md(path, total, "c", 0.15)
        with open(path, encoding="utf-8") as f:
            text = f.read()
        self.assertIn("| o.A_1 | 20.0 / 8.00 / 100 | 10.0 / 5.00 / 100 |", text)
        self.assertIn("| mean over the 1 robots every arm has | 20.0 / 8.00 | 10.0 / 5.00 |", text)


if __name__ == "__main__":
    unittest.main()
