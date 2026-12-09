"""BENCH-369: tools/posture_read.py places each hard opponent on a posture from the tables of a traced run."""
import collections
import csv
import os
import sys
import tempfile
import unittest
from unittest import mock

sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
import posture_read as pr  # noqa: E402

HERE = os.path.dirname(os.path.abspath(__file__))
LOCAL = os.path.join(HERE, "..", "..", "docs", "bench", "local")
BATTLES, ROUNDS = 4, 35
ARMS = ("c", "bb", "dg")

# An arm on a robot: bullets fired a round, the share that reach it, the hit rate, the damage a hit.
Arm = collections.namedtuple("Arm", "shots reach rate power wall30 far dist")
PLAIN = Arm(shots=40.0, reach=0.9, rate=0.10, power=6.0, wall30=0.05, far=0.5, dist=450.0)


def write(path, head, rows):
    with open(path, "w", encoding="utf-8", newline="") as f:
        w = csv.writer(f, delimiter="\t", lineterminator="\n")
        w.writerow(head)
        w.writerows(rows)


class Tables:
    """The three tables of one traced run, built from what each arm's bullets did."""

    def __init__(self, folder, label):
        self.folder, self.label = folder, label
        self.trace, self.profile, self.bins, self.split = [], [], [], []

    def robot(self, name, c, bb, dg, gap=None, wall_pos=0.0, dist_pos=0.0, battles=BATTLES):
        """Add a robot as the tools spell it; gap, wall_pos and dist_pos are path_compare's for the better reference."""
        arms = dict(zip(ARMS, (c, bb, dg)))
        damage, rate = {}, {}
        for arm, a in arms.items():
            fired = round(a.shots * battles * ROUNDS)
            down = round(fired * (1 - a.reach))
            met = fired - down
            hits = round(met * a.rate)
            at_wall = round(met * a.wall30)
            far = round(met * a.far)
            self.bins += [[name, arm, "shotdown", "all", fired, down],
                          [name, arm, "wall", "<30", at_wall, round(hits * a.wall30)],
                          [name, arm, "wall", "90-130", met - at_wall, hits - round(hits * a.wall30)],
                          [name, arm, "dist", ">=550", far, 0], [name, arm, "dist", "350-450", met - far, 0]]
            damage[arm] = hits * a.power / battles
            rate[arm] = 100.0 * hits / met if met else 0.0
        self.trace.append([name] + [x for arm in ARMS for x in ("%.0f" % damage[arm], "%.2f" % rate[arm], "1.20")])
        self.profile.append([name] + [x for arm in ARMS for x in ("%.1f" % arms[arm].dist, "0.5", "5.0")] + [battles])
        for arm in ("bb", "dg"):
            g = rate[arm] - rate["c"] if gap is None else gap
            self.split.append([name, arm, "%.3f" % rate["c"], "%.3f" % rate[arm], "%.3f" % g,
                               "%.3f" % wall_pos, "%.3f" % dist_pos])

    def spec(self):
        base = os.path.join(self.folder, self.label)
        write(base + "-trace.tsv", ["opp"] + [c + arm for arm in ARMS
                                              for c in ("dmg_taken_", "hit_pct_", "revs_per_flight_")], self.trace)
        write(base + "-profile.tsv", ["opp"] + [c + arm for arm in ARMS for c in ("dist_", "near100_", "speed_")]
              + ["battles"], self.profile)
        write(base + "-path.tsv", ["opp", "arm", "feature", "bin", "bullets", "hits"], self.bins)
        write(base + "-path.per-robot.tsv", ["opp", "arm", "hit_ctrl", "hit_arm", "gap", "wall_pos", "dist_pos"],
              self.split)
        return [self.label, base + "-trace.tsv", base + "-profile.tsv", base + "-path.tsv"]


class PostureReadTest(unittest.TestCase):

    def setUp(self):
        self.dir = tempfile.mkdtemp()
        self.field = os.path.join(self.dir, "field.tsv")
        self.ledger = os.path.join(self.dir, "ledger.tsv")
        self.panel = os.path.join(self.dir, "panel.txt")
        self.ledger_rows = []
        with open(self.panel, "w", encoding="utf-8") as f:
            f.write("# chargers\no.Charger 1.0 | rank1 | o.Charger_1.0.jar\n")

    def read(self, field, sources, extra=()):
        """Run the tool; field is [(name, control, m_minus_c)]. Returns ({name: row}, the markdown)."""
        write(self.field, ["opponent", "control", "control_n", "m_minus_c", "m_n"],
              [[n, c, 4, d, 2] for n, c, d in field])
        write(self.ledger, ["name", "cls", "status"], self.ledger_rows)
        out, md = os.path.join(self.dir, "out.tsv"), os.path.join(self.dir, "out.md")
        argv = ["--field", self.field, "--ledger", self.ledger, "--chargers", self.panel, "--out", out, "--md", md]
        for source in sources:
            argv += ["--source"] + source.spec()
        with mock.patch("builtins.print"):
            self.assertEqual(pr.main(argv + list(extra)), 0)
        with open(out, encoding="utf-8", newline="") as f:
            rows = {r["opp"]: r for r in csv.DictReader(f, delimiter="\t")}
        with open(md, encoding="utf-8") as f:
            return rows, f.read()

    def test_the_edge_splits_into_four_parts_that_add_up(self):
        control = (40.0, 0.9, 0.10, 6.0)
        exemplar = (36.0, 0.6, 0.08, 6.0)
        dc = control[0] * control[1] * control[2] * control[3]
        dr = exemplar[0] * exemplar[1] * exemplar[2] * exemplar[3]
        parts = pr.split_edge(control, exemplar, dc, dr)
        self.assertAlmostEqual(sum(parts), dc - dr)
        self.assertEqual(pr.PARTS[max(range(4), key=lambda i: parts[i])], "shield")
        self.assertAlmostEqual(parts[3], 0.0)
        self.assertIsNone(pr.split_edge(control, None, dc, dr))
        self.assertIsNone(pr.split_edge(control, control, dc, dc))

    def test_each_rule_places_its_robot(self):
        t = Tables(self.dir, "scan")
        less_hit = PLAIN._replace(rate=0.07)
        t.robot("o.Hold_1.0", PLAIN, PLAIN._replace(rate=0.12), PLAIN._replace(rate=0.11))
        t.robot("o.Close_1.0", PLAIN, less_hit, PLAIN)
        t.robot("o.Charger_1.0", PLAIN, PLAIN, less_hit)
        t.robot("o.Shield_1.0", PLAIN, PLAIN._replace(reach=0.3), PLAIN)
        t.robot("o.Fire_1.0", PLAIN, PLAIN._replace(shots=25.0), PLAIN)
        t.robot("o.Power_1.0", PLAIN, PLAIN._replace(power=4.0, dist=540.0), PLAIN)
        t.robot("o.Place_1.0", PLAIN, less_hit._replace(wall30=0.4), PLAIN, gap=-3.0, wall_pos=-1.6, dist_pos=-0.2)
        t.robot("o.Same_1.0", PLAIN, less_hit, PLAIN, gap=-3.0, wall_pos=-0.4, dist_pos=-1.4)
        self.ledger_rows = [["o.Close 1.0", "close", "untouched"], ["o.Place 1.0", "mid", "shield"],
                            ["o.Same 1.0", "mid", "lever"]]
        names = ["o.Hold 1.0", "o.Close 1.0", "o.Charger 1.0", "o.Shield 1.0", "o.Fire 1.0", "o.Power 1.0",
                 "o.Place 1.0", "o.Same 1.0", "o.Untraced 1.0", "kc.mega.BeepBoop 2.0", "o.Easy 1.0"]
        rows, md = self.read([(n, 60.0 if n != "o.Easy 1.0" else 95.0, 1.5) for n in names], [t])
        self.assertNotIn("o.Easy 1.0", rows, "master scores 90 or more against it")
        got = {n: (rows[n]["posture"], rows[n]["why"]) for n in rows}
        self.assertEqual(got["o.Hold 1.0"], ("hold", "master takes no more damage a round than either reference"))
        self.assertEqual(got["o.Close 1.0"], ("KEEP-OUT", "close class"))
        self.assertEqual(got["o.Charger 1.0"], ("KEEP-OUT", "on the charger panel"))
        self.assertEqual(got["o.Shield 1.0"], ("SHIELD", "the exemplar shoots the bullets down"))
        self.assertEqual(got["o.Fire 1.0"], ("FIRE", "the enemy fires fewer bullets at the exemplar"))
        self.assertEqual(got["o.Power 1.0"], ("RAIL", "the hits on the exemplar are weaker"))
        self.assertEqual(got["o.Place 1.0"], ("RAIL", "hit less by where it stands (wall)"))
        self.assertEqual(got["o.Same 1.0"], ("TEMPO", "hit less in the same place"))
        self.assertEqual(got["o.Untraced 1.0"], ("unread", "no source has it"))
        self.assertEqual(got["kc.mega.BeepBoop 2.0"], ("reference", "a reference is not read against itself"))
        # the exemplar is the reference that takes least, and the row carries what it did beside master
        place = rows["o.Place 1.0"]
        self.assertEqual((place["ref"], place["place_feature"], place["status"]), ("bb", "wall", "shield"))
        self.assertEqual((place["gap"], place["place"], place["in_place"]), ("-3.000", "-1.600", "-1.400"))
        self.assertEqual((place["wall30_c"], place["wall30_ref"]), ("0.050", "0.400"))
        self.assertEqual(rows["o.Charger 1.0"]["ref"], "dg")
        self.assertEqual((rows["o.Power 1.0"]["dist_c"], rows["o.Power 1.0"]["dist_ref"]), ("450.0", "540.0"))
        self.assertEqual(rows["o.Shield 1.0"]["reach_ref"], "0.300")
        for name in ("o.Shield 1.0", "o.Fire 1.0", "o.Power 1.0", "o.Same 1.0"):
            r = rows[name]
            self.assertAlmostEqual(sum(float(r[p]) for p in pr.PARTS), float(r["edge"]), places=2, msg=name)
        self.assertEqual(rows["o.Hold 1.0"]["master"], "61.5", "control and its difference make master's score")
        # the summary counts each posture and the shield lines among them, and gives the anchors
        self.assertIn("| RAIL | 2 | 1 |", md)
        self.assertIn("| TEMPO | 1 | 0 |", md)
        self.assertIn("| KEEP-OUT | 2 | 0 |", md)
        self.assertIn("Not read (no source has it): o.Untraced 1.0.", md)
        self.assertIn("References, not read against themselves: kc.mega.BeepBoop 2.0.", md)
        self.assertIn("No speed table was given", md)

    def test_the_place_share_is_a_setting(self):
        t = Tables(self.dir, "scan")
        t.robot("o.Third_1.0", PLAIN, PLAIN._replace(rate=0.07), PLAIN, gap=-3.0, wall_pos=-1.0, dist_pos=-0.2)
        field = [("o.Third 1.0", 60.0, 0.0)]
        self.assertEqual(self.read(field, [t])[0]["o.Third 1.0"]["posture"], "TEMPO")
        self.assertEqual(self.read(field, [t], ["--place-share", "0.3"])[0]["o.Third 1.0"]["posture"], "RAIL")

    def test_a_later_source_replaces_an_earlier_one_for_the_robots_it_has(self):
        old, new = Tables(self.dir, "trace"), Tables(self.dir, "scan")
        old.robot("o.Both_1.0", PLAIN, PLAIN._replace(rate=0.07), PLAIN)
        old.robot("o.Old_1.0", PLAIN, PLAIN._replace(rate=0.07), PLAIN)
        new.robot("o.Both_1.0", PLAIN._replace(rate=0.06), PLAIN._replace(rate=0.07), PLAIN)
        rows, md = self.read([("o.Both 1.0", 60.0, 0.0), ("o.Old 1.0", 61.0, 0.0)], [old, new])
        self.assertEqual((rows["o.Both 1.0"]["source"], rows["o.Both 1.0"]["posture"]), ("scan", "hold"))
        self.assertEqual((rows["o.Old 1.0"]["source"], rows["o.Old 1.0"]["posture"]), ("trace", "TEMPO"))
        self.assertIn("Read from: scan 1, trace 1.", md)

    def test_a_name_joins_however_each_table_spells_it(self):
        t = Tables(self.dir, "scan")
        # leader_trace writes a hyphen as an underscore; the field table keeps the registered name
        t.robot("aaa.r.ScalarR_0.005h.053_noshield", PLAIN, PLAIN._replace(rate=0.07), PLAIN)
        rows, _ = self.read([("aaa.r.ScalarR 0.005h.053-noshield", 37.5, 0.0)], [t])
        self.assertEqual(rows["aaa.r.ScalarR 0.005h.053-noshield"]["posture"], "TEMPO")

    def test_an_exemplar_no_bullet_hits_is_a_shield_not_a_gap_in_the_read(self):
        t = Tables(self.dir, "scan")
        t.robot("o.Wall_1.0", PLAIN, PLAIN._replace(reach=0.004, rate=0.0), PLAIN, gap=5.0)
        t.robot("o.Starved_1.0", PLAIN, PLAIN._replace(shots=10.0, rate=0.0), PLAIN, gap=-10.0)
        rows, _ = self.read([("o.Wall 1.0", 60.0, 0.0), ("o.Starved 1.0", 60.0, 0.0)], [t])
        self.assertEqual(rows["o.Wall 1.0"]["posture"], "SHIELD")
        self.assertEqual(rows["o.Wall 1.0"]["shield"], "", "no hit on the exemplar, so the edge is not split")
        self.assertEqual(rows["o.Starved 1.0"]["posture"], "FIRE")

    def test_fewer_battles_than_asked_are_named(self):
        t = Tables(self.dir, "scan")
        t.robot("o.Short_1.0", PLAIN, PLAIN._replace(rate=0.07), PLAIN, battles=3)
        rows, md = self.read([("o.Short 1.0", 60.0, 0.0)], [t])
        self.assertEqual(rows["o.Short 1.0"]["battles"], "3")
        self.assertAlmostEqual(float(rows["o.Short 1.0"]["shots_c"]), 40.0, places=1)
        self.assertIn("Read from fewer than 4 battles an arm: o.Short 1.0 (3).", md)

    def test_a_speed_table_fills_the_stops(self):
        t = Tables(self.dir, "scan")
        t.robot("o.Same_1.0", PLAIN, PLAIN._replace(rate=0.07), PLAIN)
        speed = os.path.join(self.dir, "speed.tsv")
        write(speed, ["opp", "arm", "flights", "stopped"], [["o.Same_1.0", "c", 900, "0.400"],
                                                            ["o.Same_1.0", "bb", 900, "0.350"]])
        rows, md = self.read([("o.Same 1.0", 60.0, 0.0)], [t], ["--speed", speed])
        self.assertEqual((rows["o.Same 1.0"]["stopped_c"], rows["o.Same 1.0"]["stopped_ref"]), ("0.400", "0.350"))
        self.assertNotIn("No speed table was given", md)
        self.assertIn("0.40, 0.35 |", md)

    def test_the_tables_on_record_place_131_of_the_227(self):
        """The read the card's header quotes: the leader trace of 8 December, as committed."""
        argv = ["--field", os.path.join(LOCAL, "pc-aps-check3-per-robot.tsv"),
                "--ledger", os.path.join(HERE, "..", "field-ledger.tsv"),
                "--chargers", os.path.join(HERE, "..", "panel-antiram.txt"),
                "--source", "trace", os.path.join(LOCAL, "pc-leader-trace-per-robot.tsv"),
                os.path.join(LOCAL, "pc-bb-profile-per-robot.tsv"), os.path.join(LOCAL, "pc-path-compare-leaders.tsv"),
                "--out", os.path.join(self.dir, "record.tsv")]
        with mock.patch("builtins.print"):
            pr.main(argv)
        with open(os.path.join(self.dir, "record.tsv"), encoding="utf-8", newline="") as f:
            rows = list(csv.DictReader(f, delimiter="\t"))
        self.assertEqual(len(rows), 227)
        counts = collections.Counter(r["posture"] for r in rows)
        self.assertEqual(counts, {"TEMPO": 57, "RAIL": 22, "hold": 20, "SHIELD": 16, "KEEP-OUT": 11, "FIRE": 5,
                                  "unread": 94, "reference": 2})
        split = [r for r in rows if r["posture"] in ("RAIL", "TEMPO", "SHIELD", "FIRE")]
        self.assertEqual(len(split), 100)
        total = sum(float(r["edge"]) for r in split)
        parts = {p: sum(float(r[p]) for r in split) for p in pr.PARTS}
        self.assertAlmostEqual(total, 431.4, places=0)
        self.assertEqual({p: round(100 * parts[p] / total) for p in pr.PARTS},
                         {"fired": 1, "shield": 36, "hits": 54, "power": 9})
        # the committed copy of this read is what the tool writes today
        with open(os.path.join(LOCAL, "posture-read-on-record.tsv"), encoding="utf-8", newline="") as f:
            self.assertEqual(list(csv.DictReader(f, delimiter="\t")), rows)


if __name__ == "__main__":
    unittest.main()
