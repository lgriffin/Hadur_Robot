import csv, gzip, os, sys, tempfile, unittest

sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
import flight_export


def log(path, lines):
    os.makedirs(os.path.dirname(path), exist_ok=True)
    with open(path, "w") as f:
        f.write("\n".join(lines) + "\n")


def pln(rnd, t, wave, price, steady=0.0):
    return "%d,x,PLN,%d,%d,7,0,0,0,0,0,0,%s,%s" % (rnd, t, wave, price, steady)


def bullet(why, flight, **kw):
    r = dict(why=why, flight=str(flight), dist="400.0", vel="8.00", lat="7.00", adv="1.00", wall="120", sincerev="15",
             stopfrac="0.10")
    r["pow"] = "1.90"
    r.update(kw)
    return r


class FlightExportTest(unittest.TestCase):
    def work(self, ok="1"):
        d = tempfile.mkdtemp()
        with open(os.path.join(d, "arms.tsv"), "w") as f:
            f.write("opponent\tseed\tarm\tok\nA b 1\t5\tpla\t%s\n" % ok)
        return d

    def test_join(self):
        d = self.work()
        log(os.path.join(d, "battles", "A_b_1-5-pla", "hadur.log"), [
            pln(0, 100, 100, "0.5"), pln(0, 123, 100, "0.25", "1"),            # wave 100 flies to 125: a priced, moving flight
            pln(0, 200, 200, "0.1"),                                            # wave 200 flies to 260: last record 60 ticks early: the stop
            "0,x,STP,300,300,0.2,0.1",                                          # wave 300: stop records only, no plan record
        ])
        bl = {("pla", "A_b_1", "5", 0, 100): bullet("hit", 25),
              ("pla", "A_b_1", "5", 0, 200): bullet("miss", 60),
              ("pla", "A_b_1", "5", 0, 300): bullet("miss", 40),
              ("pla", "A_b_1", "5", 0, 400): bullet("miss", 30)}                # never traced
        rows = list(flight_export.export(d, "pla", bl))
        self.assertEqual(4, len(rows))
        a, b, c, u = rows
        self.assertEqual((0, 0, 1, 0, 1), (a["n"], a["npriced"], a["hit"], a["endstop"], a["traced"]))
        self.assertEqual("0.25000", a["price"])
        self.assertEqual("1.000", a["steady"])
        self.assertEqual(2, a["moves"])
        self.assertEqual((1, 1, 0, 1), (b["n"], b["npriced"], b["hit"], b["endstop"]))
        self.assertEqual("", c["price"])
        self.assertEqual((1, 1, 2), (c["endstop"], c["stops"], c["n"]))
        self.assertEqual(2, c["npriced"], "support counts priced flights only, as the baseline read does")
        self.assertEqual(("", 0, 0, 3, 2), (u["price"], u["traced"], u["endstop"], u["n"], u["npriced"]))
        self.assertEqual("400.0", a["dist"])

    def test_one_wave_one_bullet(self):
        d = self.work()
        log(os.path.join(d, "battles", "A_b_1-5-pla", "hadur.log"), [pln(0, 100, 101, "0.5")])
        bl = {("pla", "A_b_1", "5", 0, 100): bullet("hit", 25), ("pla", "A_b_1", "5", 0, 102): bullet("miss", 25)}
        rows = list(flight_export.export(d, "pla", bl))
        self.assertEqual([1, 0], [r["traced"] for r in rows])

    def test_failed_battle_skipped(self):
        d = self.work(ok="0")
        log(os.path.join(d, "battles", "A_b_1-5-pla", "hadur.log"), [pln(0, 100, 100, "0.5")])
        bl = {("pla", "A_b_1", "5", 0, 100): bullet("hit", 25)}
        self.assertEqual([], list(flight_export.export(d, "pla", bl)), "a failed battle leaks no rows")

    def test_battle_without_truth_is_reported(self):
        d = self.work()
        log(os.path.join(d, "battles", "A_b_1-5-pla", "hadur.log"), [pln(0, 100, 100, "0.5")])
        missing = []
        self.assertEqual([], list(flight_export.export(d, "pla", {}, missing)))
        self.assertEqual(["A_b_1-5-pla"], missing)


if __name__ == "__main__":
    unittest.main()
