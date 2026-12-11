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
    def test_join(self):
        d = tempfile.mkdtemp()
        with open(os.path.join(d, "arms.tsv"), "w") as f:
            f.write("opponent\tseed\tarm\tok\nA b 1\t5\tpla\t1\n")
        log(os.path.join(d, "battles", "A_b_1-5-pla", "hadur.log"), [
            pln(0, 100, 100, "0.5"), pln(0, 123, 100, "0.25", "1"),            # wave 100 flies to 125: a priced, moving flight
            pln(0, 200, 200, "0.1"),                                            # wave 200 flies to 260: last record 60 ticks early: the stop
            "0,x,STP,300,300,0.2,0.1",                                          # wave 300: stop records only, no plan record
        ])
        bl = {("pla", "A_b_1", "5", 0, 100): bullet("hit", 25),
              ("pla", "A_b_1", "5", 0, 200): bullet("miss", 60),
              ("pla", "A_b_1", "5", 0, 300): bullet("miss", 40)}
        rows = list(flight_export.export(d, "pla", bl))
        self.assertEqual(3, len(rows))
        a, b, c = rows
        self.assertEqual((0, 1, 0), (a["n"], a["hit"], a["endstop"]))
        self.assertEqual("0.25000", a["price"])
        self.assertEqual("1.000", a["steady"])
        self.assertEqual(2, a["moves"])
        self.assertEqual((1, 0, 1), (b["n"], b["hit"], b["endstop"]))
        self.assertEqual("", c["price"])
        self.assertEqual((1, 1), (c["endstop"], c["stops"]))
        self.assertEqual("400.0", a["dist"])

    def test_missing_battle_skipped(self):
        d = tempfile.mkdtemp()
        with open(os.path.join(d, "arms.tsv"), "w") as f:
            f.write("opponent\tseed\tarm\tok\nA b 1\t5\tpla\t0\n")
        log(os.path.join(d, "battles", "A_b_1-5-pla", "hadur.log"), [pln(0, 100, 100, "0.5")])
        self.assertEqual([], list(flight_export.export(d, "pla", {})))


if __name__ == "__main__":
    unittest.main()
