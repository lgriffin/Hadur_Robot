import contextlib, io, json, os, sys, tempfile, unittest
import matrix

SPEC = {"version": "1", "factors": {"R": {"ablation": "raceauto"}, "O": {"line": "mov.ref-aim=0"}},
        "cells": {"a": ["R"], "b": ["R", "O"]}}


class Args:
    def __init__(self, run, factors, lines):
        self.run, self.factors, self.lines, self.control, self.copy = run, factors, lines, "c", "aa"


class MatrixLines(unittest.TestCase):
    def setUp(self):
        self.d = tempfile.mkdtemp()
        self.pre = os.path.join(self.d, "m")
        self.fac = os.path.join(self.d, "f.json")
        json.dump(SPEC, open(self.fac, "w"))
        with open(self.pre + "-b.cfg", "w") as f:
            f.write("mov.ref-aim=0 x.Alpha\nmov.ref-aim=0 y.Beta\n")
        self.run = os.path.join(self.d, "arms.tsv")
        with open(self.run, "w") as f:
            f.write("opponent\tarm\tseed\tscore_share\tok\n")
            for o in ("x.Alpha 1.0", "z.Gamma 2.1"):
                for arm in ("c", "aa", "a", "b"):
                    f.write(f"{o}\t{arm}\t1\t0.5\ttrue\n")

    def test_missing_robot_is_named_per_line_cell(self):
        self.assertEqual({"b": ["z.Gamma"]}, matrix.uncovered(SPEC, self.pre, {"x.Alpha 1.0", "z.Gamma 2.1"}))

    def test_cell_with_only_switches_needs_no_config_file(self):
        self.assertEqual({}, matrix.uncovered(SPEC, self.pre, {"x.Alpha 1.0", "y.Beta 3"}))

    def test_read_refuses_before_printing_when_a_robot_has_no_line(self):
        out = io.StringIO()
        with contextlib.redirect_stdout(out), self.assertRaises(SystemExit) as e:
            matrix.read(Args(self.run, self.fac, self.pre))
        self.assertIn("z.Gamma", str(e.exception))
        self.assertEqual("", out.getvalue())

    def test_read_without_lines_still_prints(self):
        out = io.StringIO()
        with contextlib.redirect_stdout(out):
            matrix.read(Args(self.run, self.fac, None))
        self.assertIn("cell\tfactors", out.getvalue())


if __name__ == "__main__":
    unittest.main()
