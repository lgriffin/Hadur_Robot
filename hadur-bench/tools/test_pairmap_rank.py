import os
import tempfile
import unittest

import pairmap_rank as pr


def battle(root, name, n, share_score, early_wins, late_wins, losses_energy=()):
    d = os.path.join(root, "battles", "%s-%d" % (name, n))
    os.makedirs(d)
    open(os.path.join(d, "result.csv"), "w").write(
        "ok,rounds,score,theirScore,skippedTurns\ntrue,35,%d,%d,3\n" % (share_score, 1000 - share_score))
    with open(os.path.join(d, "rounds.tsv"), "w") as f:
        f.write("build\topponent\tseed\tround\twon\n")
        for r in range(35):
            won = (r < early_wins) if r < 5 else (r - 5 < late_wins)
            f.write("b\t%s 1\t1\t%d\t%d\n" % (name, r, 1 if won else 0))
    with open(os.path.join(d, "hadur.log"), "w") as f:
        for r in range(35):
            won = (r < early_wins) if r < 5 else (r - 5 < late_wins)
            if not won:
                f.write("%d,9,R,%d,9,loss,0.00,%.2f\n" % (r, r, 30.0 if r in losses_energy else 5.0))


class PairmapRankTest(unittest.TestCase):
    def test_cutoffs_and_ranking(self):
        with tempfile.TemporaryDirectory() as root:
            for i in range(8):   # bimodal share, weak start, many rounds lost
                battle(root, "bimodal", i, 800 if i % 2 else 300, 1, 20)
            for i in range(8):   # steady, strong
                battle(root, "steady", i, 900 + i, 5, 30)
            out = [os.path.join(root, x) for x in ("a.md", "b.tsv", "c.tsv")]
            pr.main(["x", root] + out)
            rs = {r["robot"]: r for r in pr.per_robot([b for b in (pr.read_battle(p) for p in
                  [os.path.join(root, "battles", d) for d in sorted(os.listdir(os.path.join(root, "battles")))]) if b])}
            self.assertEqual({"energy": True, "spread": True, "start": True}, pr.passes(rs["bimodal 1"]))
            self.assertEqual({"energy": False, "spread": False, "start": False}, pr.passes(rs["steady 1"]))
            text = open(out[0]).read()
            self.assertIn("1 of 2 robots pass", text)
            self.assertEqual(16, len(open(out[1]).read().strip().split("\n")) - 1)

    def test_blank_outcome_is_not_a_loss(self):
        with tempfile.TemporaryDirectory() as root:
            battle(root, "gap", 0, 600, 5, 30)
            path = os.path.join(root, "battles", "gap-0")
            rows = open(os.path.join(path, "rounds.tsv")).read().split("\n")
            rows = [r.rsplit("\t", 1)[0] + "\t" if i in (3, 10) else r for i, r in enumerate(rows)]   # rounds 2 and 9 blank
            open(os.path.join(path, "rounds.tsv"), "w").write("\n".join(rows))
            b = pr.read_battle(path)
            self.assertEqual(33, b["rounds"])
            self.assertEqual(0, b["lost"])

    def test_too_few_battles_is_not_ranked(self):
        with tempfile.TemporaryDirectory() as root:
            for i in range(5):
                battle(root, "few", i, 500, 3, 20)
            bs = [pr.read_battle(os.path.join(root, "battles", d)) for d in os.listdir(os.path.join(root, "battles"))]
            self.assertEqual([], pr.per_robot(bs))


if __name__ == "__main__":
    unittest.main()
