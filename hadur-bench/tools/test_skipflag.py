import csv, os, sys, tempfile, unittest

sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
import pairing_read as pr
import skipflag

HEAD = ["arm", "robot", "opponent", "role", "seed", "ok", "score_share", "firsts", "skippedTurns"]
SHARE = dict(c=60, aa=60, bm=60, bp=60, bq=60, bb=70)


def write(path, skips):
    """skips: opponent -> {arm: skipped turns}; unlisted arms skip 20."""
    with open(path, "w", newline="") as f:
        w = csv.writer(f, delimiter="\t")
        w.writerow(HEAD)
        for opp, over in skips.items():
            for arm, share in SHARE.items():
                for s in range(1, 7):
                    w.writerow([arm, "x", opp, "r", s, "true", (share + 0.1 * s) / 100, 30, over.get(arm, 20)])


class SkipFlagTest(unittest.TestCase):
    def setUp(self):
        self.p = os.path.join(tempfile.mkdtemp(), "a.tsv")

    def test_flags_only_the_robot_with_a_runaway_hybrid_arm(self):
        write(self.p, {"ok": {}, "bad": {"bm": 441}, "edge": {"bq": 70}})
        f = skipflag.flagged(self.p, pr.HYBRIDS)
        self.assertEqual(set(f), {"bad"})

    def test_pairing_read_leaves_the_flagged_robot_out_and_lists_it(self):
        write(self.p, {"ok": {}, "ok2": {}, "bad": {"bm": 441}})
        out = os.path.join(os.path.dirname(self.p), "r.md")
        self.assertEqual(pr.main([self.p, "--out", out, "--min-seeds", "5"]), 0)
        text = open(out).read()
        self.assertIn("2 robots with every arm", text)
        self.assertIn("Robots left out", text)
        self.assertIn("bad", text.split("Robots left out")[1])

    def test_all_flagged_exits_2_not_a_crash(self):
        write(self.p, {"bad": {"bm": 441}, "bad2": {"bq": 441}})
        self.assertEqual(pr.main([self.p, "--min-seeds", "5"]), 2)

    def test_incomplete_flagged_robot_does_not_count_toward_coverage(self):
        write(self.p, {"ok": {}, "bad": {"bm": 441}})
        with open(self.p, newline="") as f:
            rows = [r for r in csv.reader(f, delimiter="\t")]
        rows = [r for r in rows if not (r[2] == "bad" and r[0] == "bb")]
        with open(self.p, "w", newline="") as f:
            csv.writer(f, delimiter="\t").writerows(rows)
        self.assertEqual(pr.main([self.p, "--min-seeds", "5", "--expect-panel", "2"]), 2)

    def test_filtered_table_drops_the_flagged_robot(self):
        write(self.p, {"ok": {}, "ok2": {}, "bad": {"bm": 441}})
        dst = os.path.join(os.path.dirname(self.p), "f.tsv")
        self.assertEqual(pr.main([self.p, "--min-seeds", "5", "--filtered-out", dst]), 0)
        opps = {r["opponent"] for r in csv.DictReader(open(dst), delimiter="\t")}
        self.assertEqual(opps, {"ok", "ok2"})


if __name__ == "__main__":
    unittest.main()
