"""MOVE-93: tools/path_compare.py bins enemy bullets by where our path stood and splits an arm's hit-rate gap."""
import os
import sys
import tempfile
import unittest

sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
import path_compare as pc  # noqa: E402


def row(arm, hit, wall, dist=400, gf=0.2, revs=1, since=12, power=2.0, opp="x.A_1"):
    return {"arm": arm, "opp": opp, "why": "hit" if hit else "wall", "pow": str(power), "wall": str(wall),
            "dist": str(dist), "gfme": str(gf), "revs": str(revs), "sincerev": str(since), "habit": "0.08", "aimden": "0.08"}


def rows():
    out = []
    # the control stands mid-board (wall 100) and at the wall (wall 20) and is hit 1 in 4 in both; the arm stands at
    # the wall only and is hit 1 in 8 there
    for i in range(40):
        out.append(row("c", i < 10, 100))
        out.append(row("c", i < 10, 20))
        out.append(row("a", i < 5, 20))
    return out


class PathCompareTest(unittest.TestCase):
    def test_bins(self):
        self.assertEqual(pc.bin_of(10, [30, 60]), 0)
        self.assertEqual(pc.bin_of(30, [30, 60]), 1)
        self.assertEqual(pc.bin_of(80, [30, 60]), 2)
        self.assertEqual(pc.label([30, 60], 0), "<30")
        self.assertEqual(pc.label([30, 60], 1), "30-60")
        self.assertEqual(pc.label([30, 60], 2), ">=60")

    def test_power_floor_and_misses(self):
        counts = pc.count([row("c", True, 20, power=0.3), row("c", False, 20), {**row("c", False, 20), "why": "end"}], 0.5)
        self.assertEqual(counts[("x.A_1", "c", "wall", 0)], [1, 0])

    def test_split_is_position_not_within_bin(self):
        counts = pc.count(rows(), 0.5)
        pos, within, unsup, cunsup = pc.split(counts, "x.A_1", "a", "c", "wall")
        self.assertAlmostEqual(unsup, 0.0, places=6)
        self.assertAlmostEqual(cunsup, 0.5, places=6)
        # the control is hit 25 % at the wall and 25 % mid-board, so where the arm stands changes nothing (position 0)
        # and the whole gap (12.5 % against 25 %) is within the bin
        self.assertAlmostEqual(pos, 0.0, places=6)
        self.assertAlmostEqual(pos + within, -12.5, places=6)

    def test_shot_down_is_not_a_miss_and_unsupported_share(self):
        rs = [row("c", True, 20), row("c", False, 20), {**row("c", False, 20), "why": "bhb"},
              row("a", False, 20), row("a", False, 100)]
        counts = pc.count(rs, 0.5)
        self.assertEqual(counts[("x.A_1", "c", "wall", 0)], [2, 1])
        self.assertEqual(counts[("x.A_1", "c", "shotdown", 0)], [3, 1])
        pos, within, unsup, cunsup = pc.split(counts, "x.A_1", "a", "c", "wall")
        self.assertAlmostEqual(unsup, 0.5, places=6)
        self.assertAlmostEqual(cunsup, 0.0, places=6)

    def test_per_robot_rows(self):
        counts = pc.count(rows(), 0.5)
        d = tempfile.mkdtemp()
        path = os.path.join(d, "out.per-robot.tsv")
        pc.write_per_robot(path, counts, ["c", "a"], "c")
        with open(path, encoding="utf-8") as f:
            lines = f.read().splitlines()
        self.assertEqual(len(lines), 2)
        cells = lines[1].split("\t")
        self.assertEqual(cells[:2], ["x.A_1", "a"])
        self.assertEqual(cells[4], "-12.500")

    def test_densities(self):
        batch = [{"round": "0", "t0": str(i), "gfme": "0.5" if i % 2 else "-0.5", "gf": "0.5", "pow": "2.0",
                  "dist": "400", "flight": "0"} for i in range(40)]
        pc.add_densities(batch)
        self.assertEqual(batch[19]["habit"], "")
        # from the 21st wave on, half of the history stood on the same side, and every aimed shot was there
        self.assertAlmostEqual(float(batch[31]["habit"]), 0.5, places=1)
        self.assertAlmostEqual(float(batch[31]["aimden"]), 1.0, places=1)

    def test_markdown_and_totals(self):
        counts = pc.count(rows(), 0.5)
        d = tempfile.mkdtemp()
        path = os.path.join(d, "out.md")
        pc.write_md(path, counts, ["c", "a"], "c")
        with open(path, encoding="utf-8") as f:
            text = f.read()
        self.assertIn("## wall", text)
        self.assertIn("x.A_1 | a | 12.50 | -12.50", text)


if __name__ == "__main__":
    unittest.main()
