import os
import tempfile
import unittest

import group_read

HEAD = "arm\trobot\topponent\tseed\tok\tscore_share\tskippedTurns\n"


class GroupReadTest(unittest.TestCase):
    def read(self, rows, skip_n=10):
        d = tempfile.mkdtemp()
        panel, arms, out = (os.path.join(d, n) for n in ("panel.txt", "arms.tsv", "out.md"))
        open(panel, "w").write("a.A 1 | restore-mover | a.jar\nb.B 1 | restore-mover | b.jar\nc.C 1 | restore-pair | c.jar\nd.D 1 | restore-pair | d.jar\n")
        lines = [HEAD]
        for robot, lead in rows:
            for seed in "12345":
                s = int(seed)
                for arm, v in (("c", 0.40), ("aa", 0.40), ("n", 0.40 + lead)):
                    lines.append("%s\tx\t%s 1\t%s\ttrue\t%.4f\t%d\n" % (arm, robot, seed, v, skip_n if arm == "n" else 10))
        open(arms, "w").write("".join(lines))
        self.assertEqual(0, group_read.main([arms, panel, "--out", out]))
        return {l.split("|")[1].strip(): l for l in open(out) if l.startswith("|") and "mover" in l or "| pair " in l}

    def test_group_holds_on_a_clear_lead_and_not_on_none(self):
        t = self.read([("a.A", 0.05), ("b.B", 0.052), ("c.C", 0.0), ("d.D", 0.0)])
        self.assertIn("HOLD", t["mover"])
        self.assertTrue(t["pair"].rstrip().endswith("no |"))

    def test_skip_rise_refuses_a_hold(self):
        t = self.read([("a.A", 0.05), ("b.B", 0.052), ("c.C", 0.0), ("d.D", 0.0)], skip_n=30)
        self.assertTrue(t["mover"].rstrip().endswith("no |"))


if __name__ == "__main__":
    unittest.main()
