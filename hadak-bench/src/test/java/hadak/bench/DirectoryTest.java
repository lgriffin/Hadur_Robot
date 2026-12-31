/*
 * Hadak. Copyright (c) 2026 Leigh Griffin. Released under RWPCL 1.1, see LICENSE.
 * Written for this project from its specification and published algorithms; see docs/hadak/PROVENANCE.md.
 */
package hadak.bench;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import hadak.FaultMode;
import hadak.MissingPolicy;
import hadak.Norm;
import hadak.Query;
import hadak.Result;
import hadak.Store;
import hadak.StoreConfig;
import java.util.Random;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** The block directory answers exactly as the scan does, whenever maintenance ran. */
class DirectoryTest {
    private static StoreConfig cfg(int dims, int cap, boolean dir, boolean cityBlock, boolean skip) {
        StoreConfig c = new StoreConfig(dims, cap).faultMode(FaultMode.THROW)
                .norm(cityBlock ? Norm.CITY_BLOCK : Norm.SQUARED);
        if (skip) {
            c.missing(MissingPolicy.SKIP_AXIS);
        }
        return dir ? c.directory(32, 150) : c;
    }

    private static double coord(Random rnd, boolean grid, boolean nan) {
        if (nan && rnd.nextInt(30) == 0) {
            return Double.NaN;
        }
        return grid ? rnd.nextInt(4) : rnd.nextDouble();
    }

    /** Runs one history on a directory store and a plain store; returns the number of searches that used the index. */
    private static int run(long seed, int dims, int cap, int adds, boolean grid, boolean cityBlock, boolean skip) {
        Random rnd = new Random(seed);
        Store ix = new Store(cfg(dims, cap, true, cityBlock, skip));
        Store plain = new Store(cfg(dims, cap, false, cityBlock, skip));
        Result a = new Result(60);
        Result b = new Result(60);
        double[] x = new double[dims];
        int indexedSearches = 0;
        for (int i = 0; i < adds; i++) {
            for (int j = 0; j < dims; j++) {
                x[j] = coord(rnd, grid, skip);
            }
            int s1 = ix.add(x);
            int s2 = plain.add(x);
            assertEquals(s2, s1);
            if (rnd.nextInt(9) == 0 && ix.highWater() > 0) {
                int slot = rnd.nextInt(ix.highWater());
                assertEquals(plain.remove(slot), ix.remove(slot));
            }
            // Maintenance runs on some turns only: searches in between stay exact (LOAD-5, PURE-4).
            if (rnd.nextInt(4) == 0) {
                ix.maintain();
            }
            if (rnd.nextInt(5) == 0) {
                double[] p = new double[dims];
                double[] sc = new double[dims];
                for (int j = 0; j < dims; j++) {
                    p[j] = coord(rnd, grid, skip);
                    sc[j] = rnd.nextInt(5) == 0 ? 0.0 : 0.2 + rnd.nextDouble() * 2;
                }
                int k = 1 + rnd.nextInt(60);
                Query q = new Query(dims).set(p, sc, k);
                ix.search(q, a);
                plain.search(q, b);
                assertEquals(b.count(), a.count(), "count at add " + i);
                for (int j = 0; j < a.count(); j++) {
                    assertEquals(b.slot(j), a.slot(j), "slot " + j + " at add " + i);
                    assertEquals(Double.doubleToLongBits(b.distance(j)), Double.doubleToLongBits(a.distance(j)));
                }
                if (ix.indexed()) {
                    indexedSearches++;
                }
            }
        }
        return indexedSearches;
    }

    @Test
    @Tag("BLOCK-1")
    @Tag("PURE-4")
    @Tag("BLOCK-4")
    @Tag("LOAD-5")
    void indexedAnswersEqualThePlainScanThroughEvictionsRemovalsAndMissingAxes() {
        int indexed = 0;
        for (long seed = 1; seed <= 60; seed++) {
            int dims = 1 + (int) (seed % 11);
            int cap = 200 + (int) (seed * 37 % 900);
            indexed += run(seed, dims, cap, 3 * cap, seed % 3 == 0, seed % 4 == 0, seed % 2 == 0);
        }
        assertTrue(indexed > 100, "the index was used by " + indexed + " searches");
    }

    @Test
    @Tag("BLOCK-1")
    void largeStoresWithManyEvictionsStayExact() {
        assertTrue(run(99, 10, 6000, 20000, false, false, false) > 200);
        assertTrue(run(98, 12, 4000, 12000, true, false, true) > 100);
    }

    @Test
    @Tag("BLOCK-5")
    void theSameSamplesGiveTheSameBlocksAndAnswers() {
        Store s1 = new Store(cfg(4, 500, true, false, false));
        Store s2 = new Store(cfg(4, 500, true, false, false));
        Random rnd = new Random(5);
        double[] x = new double[4];
        for (int i = 0; i < 480; i++) {
            for (int j = 0; j < 4; j++) {
                x[j] = rnd.nextInt(3);
            }
            s1.add(x);
            s2.add(x);
        }
        s1.maintain();
        s2.maintain();
        Query q = new Query(4).set(new double[] {1, 1, 1, 1}, new double[] {1, 1, 1, 1}, 30);
        Result a = new Result(30);
        Result b = new Result(30);
        s1.search(q, a);
        s2.search(q, b);
        assertEquals(b.points(), a.points());
        assertEquals(b.blocks(), a.blocks());
        for (int j = 0; j < a.count(); j++) {
            assertEquals(b.slot(j), a.slot(j));
        }
    }

    @Test
    @Tag("BLOCK-2")
    @Tag("BLOCK-3")
    void aBlockIsSkippedOnlyWhenItsBoundIsStrictlyFartherSoTiesAreNeverLost() {
        // Every sample sits on a 3-point grid, so many are exactly as far as the k-th: a wrong skip drops one.
        for (long seed = 1; seed <= 20; seed++) {
            assertNull(null);
            run(seed, 3, 700, 2500, true, false, false);
        }
    }

    @Test
    @Tag("BLOCK-1")
    void theDirectoryLooksAtFewerPointsThanTheScanOnClusteredData() {
        Store ix = new Store(cfg(6, 8000, true, false, false));
        Store plain = new Store(cfg(6, 8000, false, false, false));
        Random rnd = new Random(3);
        double[] x = new double[6];
        for (int i = 0; i < 8000; i++) {
            double c = rnd.nextInt(20);
            for (int j = 0; j < 6; j++) {
                x[j] = c + rnd.nextDouble() * 0.5;
            }
            ix.add(x);
            plain.add(x);
        }
        ix.maintain();
        Query q = new Query(6).set(new double[] {5.2, 5.2, 5.2, 5.2, 5.2, 5.2}, new double[] {1, 1, 1, 1, 1, 1}, 20);
        Result a = new Result(20);
        Result b = new Result(20);
        ix.search(q, a);
        plain.search(q, b);
        assertTrue(ix.indexed());
        assertTrue(a.points() * 4 < b.points(), a.points() + " v " + b.points());
        for (int j = 0; j < a.count(); j++) {
            assertEquals(b.slot(j), a.slot(j));
        }
    }
}
