#!/usr/bin/env python3
"""Tests for duel_ledger.py on a hand-made truth log: one of our bullets that hits, one of theirs that leaves the wall, a bump shot."""
import csv, gzip, os, sys, tempfile, unittest

sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
import duel_ledger


def tick(r, t, me, en, bl):
    return "T,%d,%d,%s,%s,%s" % (r, t, ",".join(map(str, me)), ",".join(map(str, en)), " ".join(bl))


class DuelLedgerTest(unittest.TestCase):
    def build(self, d, x0=18):
        os.makedirs(os.path.join(d, "battles", "Foe_1.0-5-c"))
        lines = ["V,1"]
        me, en = (x0, 100, 0, 0, 100), (x0, 300, 0, 0, 100)
        # our power 1.0 bullet (speed 17) from tick 2 north to the enemy at y 300; theirs power 1.59 from tick 3 toward the east wall
        ours = [(2, 117), (3, 134), (4, 151), (5, 168), (6, 185), (7, 202), (8, 219), (9, 236), (10, 253), (11, 270), (12, 287)]
        for t in range(0, 60):
            bl = ["H:%d:%d:0.0:1.0" % (x0, y) for (tt, y) in ours if tt == t]
            if t >= 3:
                x = x0 + 15.23 * (t - 3)
                if x < 790:
                    bl.append("E:%.2f:300:1.5708:1.59" % x)
            lines.append(tick(1, t, me, en, bl))
        with gzip.open(os.path.join(d, "battles", "Foe_1.0-5-c", "truth.log.gz"), "wt") as f:
            f.write("\n".join(lines) + "\n")
        with open(os.path.join(d, "battles", "Foe_1.0-5-c", "result.csv"), "w") as f:
            f.write("bulletDamageBonus,theirBulletDamageBonus,lastSurvivorBonus,theirLastSurvivorBonus\n7,0,10,0\n")
        hdr = ["arm", "opponent", "seed", "ok", "score_share", "survival", "theirSurvival", "bulletDamage", "theirBulletDamage",
               "bulletDamageBonus", "theirBulletDamageBonus", "lastSurvivorBonus", "theirLastSurvivorBonus", "skippedTurns"]
        with open(os.path.join(d, "arms.tsv"), "w", newline="") as f:
            w = csv.writer(f, delimiter="\t")
            w.writerow(hdr)
            w.writerow(["c", "Foe 1.0", "5", "true", "0.6", "50", "0", "40", "0", "0", "0", "10", "0", "2"])

    def test_cell_rows(self):
        with tempfile.TemporaryDirectory() as d:
            self.build(d)
            out = os.path.join(d, "led")
            duel_ledger.main([d, out])
            rows = list(csv.DictReader(open(out + ".cells.tsv", newline=""), delimiter="\t"))
            us = [r for r in rows if r["side"] == "us"][0]
            them = [r for r in rows if r["side"] == "them"][0]
            self.assertEqual("1.0", us["shots_a_round"])
            self.assertEqual("1.000", us["mean_power"])
            self.assertEqual("100.00", us["hit_pct_all"])
            self.assertEqual("100.00", us["hit_pct_1.0-1.7"])
            self.assertEqual("60.0", us["score_share"])
            self.assertEqual("40.0", them["score_share"])
            self.assertEqual("1.0", them["shots_a_round"])
            self.assertEqual("1", them["bump_shots"])
            self.assertEqual("7.0", us["damage_bonus"])
            self.assertEqual("10.0", us["last_bonus"])

    def test_bump_needs_the_wall_line(self):
        with tempfile.TemporaryDirectory() as d:
            self.build(d, x0=60)
            out = os.path.join(d, "led")
            duel_ledger.main([d, out])
            rows = list(csv.DictReader(open(out + ".cells.tsv", newline=""), delimiter="\t"))
            self.assertEqual("0", [r for r in rows if r["side"] == "them"][0]["bump_shots"])

    def test_power_table(self):
        with tempfile.TemporaryDirectory() as d:
            self.build(d)
            out = os.path.join(d, "led")
            duel_ledger.main([d, out])
            rows = list(csv.DictReader(open(out + ".power.tsv", newline=""), delimiter="\t"))
            self.assertTrue(any(r["side"] == "us" and r["energy"] == "e>80" and r["lead"] == "lead-3..3" for r in rows))


if __name__ == "__main__":
    unittest.main()
