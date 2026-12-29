package hadur117.ref.utils;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** REF-35: the compact tree is the old tree node for node, and every search returns the same entries in the same order. */
class KdTreeCompactTest {

    private static double[] point(Random rnd, int dims, double[][] repeats) {
        int kind = rnd.nextInt(10);
        if (kind == 0) return repeats[rnd.nextInt(repeats.length)].clone();
        double[] p = new double[dims];
        int c = rnd.nextInt(6);
        for (int i = 0; i < dims; i++) {
            p[i] = kind == 1 ? Math.round(rnd.nextGaussian()) : (c * 0.37 * (i + 1)) % 3 + rnd.nextGaussian() * 0.3;
            if (kind == 2 && rnd.nextInt(5) == 0) p[i] = Double.NaN;
        }
        return p;
    }

    private static void run(long seed, int dims, Integer limit, int adds, int every) {
        Random rnd = new Random(seed);
        double[][] repeats = new double[12][];
        for (int i = 0; i < repeats.length; i++) repeats[i] = point(new Random(seed + i), dims, new double[][] {{0}});
        for (int i = 0; i < repeats.length; i++) if (repeats[i].length != dims) repeats[i] = new double[dims];
        KdTree<Integer> neu = new KdTree.Manhattan<>(dims, limit);
        KdTreeOld<Integer> old = new KdTreeOld.Manhattan<>(dims, limit);
        Integer[] values = new Integer[adds];
        for (int n = 0; n < adds; n++) {
            double[] p = point(rnd, dims, repeats);
            values[n] = n;
            neu.addPoint(p.clone(), values[n]);
            old.addPoint(p, values[n]);
            assertEquals(old.size(), neu.size(), "size after " + (n + 1));
            if (n % every == 0) {
                double[] q = point(rnd, dims, repeats);
                int k = 1 + rnd.nextInt(120);
                List<KdTreeOld.Entry<Integer>> want = old.nearestNeighbor(q, k, false);
                List<KdTree.Entry<Integer>> got = neu.nearestNeighbor(q, k, false);
                String where = "seed " + seed + " dims " + dims + " limit " + limit + " after " + (n + 1) + " k " + k;
                assertEquals(want.size(), got.size(), where);
                for (int i = 0; i < want.size(); i++) {
                    assertEquals(Double.doubleToRawLongBits(want.get(i).distance),
                        Double.doubleToRawLongBits(got.get(i).distance), where + " entry " + i);
                    assertSame(want.get(i).value, got.get(i).value, where + " entry " + i);
                }
            }
            if (n % (every * 7) == 0) {
                StringBuilder a = new StringBuilder();
                StringBuilder b = new StringBuilder();
                old.describe(a);
                neu.describe(b);
                assertEquals(a.toString(), b.toString(), "tree after " + (n + 1));
            }
        }
        assertEquals(old.wholeRebuilds, neu.wholeRebuilds, "rebuilds in one go");
    }

    @Test
    @Tag("REF-35")
    @DisplayName("REF-35: size-limited trees through many evictions, shadow trees and rebuilds")
    void limitedTreesMatch() {
        run(3500001L, 3, 30, 4000, 3);
        run(3500002L, 5, 200, 12000, 5);
        run(3500003L, 20, 1000, 9000, 11);
        run(3500004L, 17, 1000, 9000, 11);
        run(3500005L, 2, 24, 3000, 1);
        run(3500006L, 4, 1, 500, 1);
    }

    @Test
    @Tag("REF-35")
    @DisplayName("REF-35: trees with no size limit")
    void unlimitedTreesMatch() {
        run(3500011L, 3, null, 6000, 7);
        run(3500012L, 20, null, 4000, 13);
    }

    @Test
    @Tag("REF-35")
    @DisplayName("REF-35: a rebuild in one go gives the same tree as the old rebuild")
    void oneShotRebuildsMatch() {
        Random rnd = new Random(3500021L);
        KdTree<Integer> neu = new KdTree.Manhattan<>(4, 300);
        KdTreeOld<Integer> old = new KdTreeOld.Manhattan<>(4, 300);
        neu.oneShotRebuild = true;
        old.oneShotRebuild = true;
        double[][] repeats = {{1, 2, 3, 4}, {0, 0, 0, 0}};
        for (int n = 0; n < 5000; n++) {
            double[] p = point(rnd, 4, repeats);
            neu.addPoint(p.clone(), n);
            old.addPoint(p, n);
            if (n % 211 == 0) {
                StringBuilder a = new StringBuilder();
                StringBuilder b = new StringBuilder();
                old.describe(a);
                neu.describe(b);
                assertEquals(a.toString(), b.toString(), "tree after " + (n + 1));
            }
        }
        assertEquals(old.wholeRebuilds, neu.wholeRebuilds);
    }
}
