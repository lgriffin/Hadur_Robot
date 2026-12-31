"""Tests for crowd_bank.py (BENCH-655): python3 -m unittest discover -s hadur-bench/tools -p test_crowd_bank.py

The sources below are made up in the layout the tool reads; no name or number in them is a real robot's."""
import os
import tempfile
import unittest
import zipfile

import crowd_bank

MODELS = '''package kc.mega.move.models;

public class DangerModels {
  public static DangerModel hot(GFBins bins) {
    return new SimpleDangerModels.HOTModel(bins);
  }

  public static DangerModel alpha(GFBins bins) {
    return new KNNDangerModel("Alpha", bins, new WaveKNN.Builder<Double>()
        .features(new String[] {"bft", "latVel"})
        .params(new double[][] {{2.5}, {4.0}})
        .distanceScale(-3.0)
        .neighborhoodSizeDivider(4.0)
        .maxNeighbors(30)
        .maxTreeSize(1000)
        .build());
  }

  public static DangerModel beta(GFBins bins) {
    return new KNNDangerModel("Beta", bins, new WaveKNN.Builder<Double>()
        .features(new String[] {"virtuality", "stickWallAhead", "vel"})
        .params(new double[][] {{1.0}, {0.125}, {7}})
        .distanceScale(-0.5)
        .neighborhoodSizeDivider(2.0)
        .maxNeighbors(40)
        .maxTreeSize(2000)
        .build());
  }

  public static DangerModel mystery(GFBins bins) {
    return new SomethingElse(bins);
  }
}
'''

ESTIMATOR = '''package kc.mega.move;

public class DangerEstimator {
  private static final double KERNEL_LAMBDA = 9; // width
  private static final double SHADOW_DISCOUNT = 0.8;
  private static final double WEIGHT_ROLLING = 0.5;
  private static final double FORCE_ACTIVE_WEIGHT = 2.0;
  private static final double WEIGHT_POWER = 2;

  public DangerEstimator() {
    estimators = Arrays.asList(
        new Estimator(DangerModels.hot(bins), 0, 1.5),
        new Estimator(DangerModels.alpha(bins), 0.05, 0.9, 1.25),
        new Estimator(DangerModels.beta(bins), 0.1, 2.0, false),
        new Estimator(DangerModels.mystery(bins), 0.2, 1.0, false)
    );
  }
}
'''

WAVE = "public class Wave {\n  public static final GFBins BINS = new GFBins(99);\n}\n"

OURS_JAVA = '''final class CrowdBank {
    // BANK-BEGIN (the bench swaps the lines between these two marks to try another bank)
    /** Ours. */
    static final String[] OURS = {
        "crowd settings bins=121 lambda=12 gain=0"
            + " scale=open metric=line idle=1",
        "aim head-on band=0:1 factor=0.5 say=head-on@1:1",
        "knn near taught=bullets band=0:1 k=40 in=flight:4,lateral:4",
    };
    // BANK-END
}
'''


class CrowdBankTest(unittest.TestCase):
    def test_reference_is_written_in_our_line_format(self):
        lines, skipped = crowd_bank.reference_lines(MODELS, ESTIMATOR, WAVE)
        self.assertEqual(["mystery"], skipped, "a rule member with no member of ours is left out and named")
        self.assertEqual("crowd settings bins=99 lambda=9 trust=0.8 renorm=1 keep=0.5 power=2 proven=2 "
                         + crowd_bank.SETTINGS_FIXED, lines[0])
        self.assertEqual("aim hot band=0:1 factor=1.5 open=2 spread=0 centre=0.01 say=head-on@1:2,head-on@0:0.5", lines[1])
        self.assertEqual("knn alpha taught=bullets band=0.05:0.9 factor=1.25 k=30 least=5 over=4 cap=1000 fall=3 "
                         "in=flight:2.5,lateral:4", lines[2])
        self.assertEqual("knn beta taught=visits band=0.1:1 factor=2 k=40 least=5 over=2 cap=2000 fall=0.5 "
                         "in=virtuality:1,stick-ahead:0.125,speed:7", lines[3])
        self.assertEqual(4, len(lines))

    def test_what_it_cannot_carry_is_refused(self):
        with self.assertRaises(SystemExit):   # an input we have no name for
            crowd_bank.reference_lines(MODELS.replace('"latVel"', '"mirrorOffset"'), ESTIMATOR, WAVE)
        with self.assertRaises(SystemExit):   # a say that grows with distance
            crowd_bank.reference_lines(MODELS.replace(".distanceScale(-3.0)", ".distanceScale(3.0)"), ESTIMATOR, WAVE)
        with self.assertRaises(SystemExit):   # a net on the inputs
            crowd_bank.reference_lines(MODELS.replace(".maxTreeSize(1000)", ".maxTreeSize(1000)\n        .nn(NET)"), ESTIMATOR, WAVE)
        with self.assertRaises(SystemExit):   # a constant gone
            crowd_bank.reference_lines(MODELS, ESTIMATOR.replace("WEIGHT_POWER", "WEIGHT_POW"), WAVE)
        with self.assertRaises(SystemExit):   # no bin count
            crowd_bank.reference_lines(MODELS, ESTIMATOR, "public class Wave {}")
        with self.assertRaises(SystemExit):   # the layout changed: nothing found
            crowd_bank.reference_lines("class DangerModels {}", ESTIMATOR.replace("new Estimator(", "new Est("), WAVE)

    def test_our_lines_are_read_from_the_java_source(self):
        lines = crowd_bank.our_lines(OURS_JAVA)
        self.assertEqual(["crowd settings bins=121 lambda=12 gain=0 scale=open metric=line idle=1",
                          "aim head-on band=0:1 factor=0.5 say=head-on@1:1",
                          "knn near taught=bullets band=0:1 k=40 in=flight:4,lateral:4"], lines)
        with self.assertRaises(SystemExit):
            crowd_bank.our_lines("final class CrowdBank { }")

    def test_the_committed_bank_is_readable(self):
        here = os.path.dirname(os.path.abspath(__file__))
        path = os.path.join(here, "..", "..", "hadur-core", "src", "main", "java", "hadur117", "core", "move", "CrowdBank.java")
        lines = crowd_bank.our_lines(crowd_bank.read_text(path))
        self.assertTrue(lines[0].startswith("crowd settings "))
        self.assertTrue(all(l.split()[0] in ("crowd", "aim", "here", "knn") for l in lines))
        self.assertGreater(len(lines), 5)

    def test_cross_takes_one_sides_settings_and_the_others_members(self):
        ours = crowd_bank.our_lines(OURS_JAVA)
        ref, _ = crowd_bank.reference_lines(MODELS, ESTIMATOR, WAVE)
        ks = crowd_bank.cross(ours, ref, "reference", "ours")
        self.assertEqual(ours[1:], ks[1:], "our members")
        self.assertIn("bins=99", ks[0])
        self.assertIn("scale=reach", ks[0])
        self.assertIn("metric=line", ks[0], "the distance goes with the members")
        self.assertNotIn("metric=block", ks[0])
        km = crowd_bank.cross(ours, ref, "ours", "reference")
        self.assertEqual(ref[1:], km[1:], "the reference's members")
        self.assertIn("bins=121", km[0])
        self.assertIn("metric=block", km[0])
        self.assertEqual(ours, crowd_bank.cross(ours, ref, "ours", "ours"))

    def test_command_line_reads_a_jar_and_marks_the_output(self):
        d = tempfile.mkdtemp()
        jar = os.path.join(d, "x.jar")
        with zipfile.ZipFile(jar, "w") as z:
            z.writestr(crowd_bank.MODELS, MODELS)
            z.writestr(crowd_bank.ESTIMATOR, ESTIMATOR)
            z.writestr(crowd_bank.WAVE, WAVE)
        out = os.path.join(d, "bank-kr.txt")
        self.assertEqual(0, crowd_bank.main(["reference", "--jar", jar, "--out", out]))
        text = crowd_bank.read_text(out).split("\n")
        self.assertTrue(text[0].startswith("# the numbers are Kevin Clark"), "the file carries the credit")
        self.assertTrue(text[1].startswith("crowd settings bins=99 "))
        ours = os.path.join(d, "CrowdBank.java")
        with open(ours, "w", encoding="utf-8") as f:
            f.write(OURS_JAVA)
        crossed = os.path.join(d, "bank-ks.txt")
        self.assertEqual(0, crowd_bank.main(["cross", "--ours", ours, "--reference", out, "--settings", "reference",
                                             "--members", "ours", "--out", crossed]))
        self.assertEqual(3, len(crowd_bank.read_lines(crossed)), "the settings line and our two members")
        empty = os.path.join(d, "empty.jar")
        with zipfile.ZipFile(empty, "w") as z:
            z.writestr("readme.txt", "nothing")
        with self.assertRaises(SystemExit):
            crowd_bank.main(["reference", "--jar", empty, "--out", out])


class FaultCheckTest(unittest.TestCase):
    def test_a_faulted_battle_fails_the_run(self):
        import fault_check
        d = tempfile.mkdtemp()
        self.assertEqual(2, fault_check.main(["fault_check.py", d]), "no logs is not a pass")
        for name, text in (("a", "0,1,Round 1 of 35\n0,9,EW,1,2\n"), ("b", "0,1,P,FAULT is only a word here\n")):
            os.makedirs(os.path.join(d, "battles", name))
            with open(os.path.join(d, "battles", name, "hadur.log"), "w", encoding="utf-8") as f:
                f.write(text)
        self.assertEqual(0, fault_check.main(["fault_check.py", d]))
        with open(os.path.join(d, "battles", "b", "hadur.log"), "a", encoding="utf-8") as f:
            f.write("0,8,FAULT,0,8,IllegalArgumentException:no such input\n")
        self.assertEqual(1, fault_check.main(["fault_check.py", d]))
        self.assertEqual(2, fault_check.main(["fault_check.py"]))


if __name__ == "__main__":
    unittest.main()
