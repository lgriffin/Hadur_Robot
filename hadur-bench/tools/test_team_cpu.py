import os
import tempfile
import unittest

import team_cpu

REP = """# Team bench

| Opponent team | Battles | Score share | Rounds won | Survival | Faults | Skipped | LINK rejects |
|---|---|---|---|---|---|---|---|
| a.One 1 | 12 | %s%% | 10/144 | 5.0%% | 0 | %d | 0 |
| b.Two 2 | 12 | %s%% | 20/144 | 9.0%% | 0 | %d | 0 |
| c.Three 3 | 12 | %s%% | 30/144 | 9.0%% | 0 | %d | 0 |

## Paired A/B: x vs y

| Opponent team | Candidate share |
|---|---|
| a.One 1 | 99.0%% | 9/9 | 9.0%% | 0 | 999 | 0 |
"""


def write(d, name, vals):
    p = os.path.join(d, name)
    with open(p, "w") as f:
        f.write(REP % vals)
    return p


class TeamCpuTest(unittest.TestCase):
    def test_read_stops_at_the_paired_table(self):
        with tempfile.TemporaryDirectory() as d:
            r = team_cpu.read(write(d, "a.md", ("50.0", 120, "60.0", 240, "70.0", 12)))
        self.assertEqual(set(r), {"a.One 1", "b.Two 2", "c.Three 3"})
        self.assertEqual(r["a.One 1"], (12, 50.0, 10, 144, 120))

    def test_report_differences_and_pool(self):
        with tempfile.TemporaryDirectory() as d:
            ref = team_cpu.read(write(d, "r.md", ("50.0", 240, "60.0", 240, "70.0", 240)))
            live = team_cpu.read(write(d, "l.md", ("52.0", 24, "63.0", 24, "71.0", 24)))
        text = team_cpu.report({"pc": ref, "live": live}, "pc")
        self.assertIn("| live | +2.00 | ± ", text)
        self.assertIn("-18.0", text)
        self.assertIn("3/3", text)

    def test_pooled_single_team_has_no_interval(self):
        self.assertEqual(team_cpu.pooled([3.0])[0], 3.0)
        self.assertEqual(team_cpu.pooled([]), (0.0, 0.0))


if __name__ == "__main__":
    unittest.main()
