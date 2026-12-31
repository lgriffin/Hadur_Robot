/*
 * Hadak. Copyright (c) 2026 Leigh Griffin. Released under RWPCL 1.1, see LICENSE.
 * Written for this project from its specification and published algorithms; see docs/hadak/PROVENANCE.md.
 */
package hadak.bench;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import hadak.FaultMode;
import hadak.MissingPolicy;
import hadak.Norm;
import hadak.Precision;
import hadak.Query;
import hadak.Result;
import hadak.Store;
import hadak.StoreConfig;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** The store, the query contract and the scan's small cases, worked by hand. */
class StoreTest {
    private static Store store(int dims, int cap) {
        return new Store(new StoreConfig(dims, cap).faultMode(FaultMode.THROW));
    }

    private static Query query(double[] p, double[] s, int k) {
        return new Query(p.length).set(p, s, k);
    }

    @Test
    @Tag("STORE-1")
    void aStoreNeverHoldsMoreThanItsCapacity() {
        Store s = store(2, 5);
        for (int i = 0; i < 50; i++) {
            s.add(new double[] {i, -i});
            assertTrue(s.size() <= 5);
        }
        assertEquals(5, s.size());
        assertEquals(5, s.highWater());
        assertEquals(5, s.capacity());
    }

    @Test
    @Tag("STORE-2")
    void aFullStoreEvictsItsOldestAndReusesTheSlot() {
        Store s = store(1, 3);
        for (int i = 0; i < 3; i++) {
            assertEquals(i, s.add(new double[] {i}));
        }
        assertEquals(0, s.add(new double[] {10}));
        assertEquals(1, s.add(new double[] {11}));
        assertEquals(10.0, s.coordinate(0, 0));
        assertEquals(2.0, s.coordinate(2, 0));
    }

    @Test
    @Tag("STORE-2")
    void aRemovedSlotStaysEmptyUntilTheRingComesRound() {
        Store s = store(1, 3);
        for (int i = 0; i < 3; i++) {
            s.add(new double[] {i});
        }
        assertTrue(s.remove(1));
        assertEquals(0, s.add(new double[] {10}), "the ring's next slot, which holds the oldest, is taken");
        assertEquals(2, s.size());
        assertEquals(1, s.add(new double[] {11}), "the removed slot is reached in its turn");
        assertEquals(3, s.size());
    }

    @Test
    @Tag("STORE-2")
    void everyEvictionHitsTheLowestLiveSequence() {
        java.util.Random rnd = new java.util.Random(11);
        for (int run = 0; run < 3000; run++) {
            int cap = 1 + rnd.nextInt(6);
            Store s = store(1, cap);
            for (int op = 0; op < 40; op++) {
                if (rnd.nextInt(4) == 0 && s.highWater() > 0) {
                    s.remove(rnd.nextInt(s.highWater()));
                    continue;
                }
                long oldest = Long.MAX_VALUE;
                for (int slot = 0; slot < s.highWater(); slot++) {
                    if (s.isLive(slot)) {
                        oldest = Math.min(oldest, s.sequence(slot));
                    }
                }
                int before = s.size();
                int slot = s.add(new double[] {op});
                boolean oldestStillLive = false;
                for (int other = 0; other < s.highWater(); other++) {
                    oldestStillLive |= s.isLive(other) && s.sequence(other) == oldest;
                }
                if (before > 0 && s.size() == before) {
                    assertTrue(!oldestStillLive, "an add that evicts must evict the oldest");
                } else if (before > 0) {
                    assertTrue(oldestStillLive, "an add that evicts nothing must keep every sample");
                }
                assertTrue(slot >= 0 && slot < cap);
            }
        }
    }

    @Test
    @Tag("NORM-1")
    void aZeroScaleOnHugeCoordinatesNeverMakesNotANumber() {
        Store s = store(2, 4);
        s.add(new double[] {Double.MAX_VALUE / 4, -Double.MAX_VALUE / 4});
        Result r = new Result(1);
        s.search(query(new double[] {-Double.MAX_VALUE / 4, Double.MAX_VALUE / 4}, new double[] {0, 0}, 1), r);
        assertEquals(0.0, r.distance(0));
        Store c = new Store(new StoreConfig(1, 2));
        assertEquals(-1, c.add(new double[] {Double.MAX_VALUE}), "beyond a quarter of the largest number is refused");
    }

    @Test
    @Tag("STORE-3")
    void aSlotAndSequencePairNeverNamesTwoSamples() {
        Store s = store(1, 2);
        s.add(new double[] {1});
        long first = s.sequence(0);
        s.add(new double[] {2});
        s.add(new double[] {3});
        assertNotEquals(first, s.sequence(0), "a reused slot carries a new sequence number");
        assertTrue(s.sequence(0) > first);
        s.clear();
        s.add(new double[] {4});
        assertTrue(s.sequence(0) > first, "sequence numbers keep rising after clear");
    }

    @Test
    @Tag("STORE-4")
    void aNonFiniteCoordinateIsRefusedAndCounted() {
        Store s = new Store(new StoreConfig(2, 4));
        assertEquals(-1, s.add(new double[] {1, Double.NaN}));
        assertEquals(-1, s.add(new double[] {Double.POSITIVE_INFINITY, 0}));
        assertEquals(2, s.faults());
        assertEquals(0, s.size());
        Store t = store(2, 4);
        assertThrows(IllegalArgumentException.class, () -> t.add(new double[] {Double.NaN, 0}));
        Store f = new Store(new StoreConfig(1, 4).precision(Precision.FLOAT));
        assertEquals(-1, f.add(new double[] {1e300}), "a value that rounds to infinity is refused");
    }

    @Test
    @Tag("STORE-6")
    void underSkipAxisANanCoordinateAddsNothingOnEitherSide() {
        Store s = new Store(new StoreConfig(2, 8).missing(MissingPolicy.SKIP_AXIS).faultMode(FaultMode.THROW));
        s.add(new double[] {0, 0});
        s.add(new double[] {3, 3});
        s.add(new double[] {Double.NaN, 5});
        Result r = new Result(3);
        s.search(query(new double[] {1, 1}, new double[] {1, 1}, 3), r);
        assertEquals(0, r.slot(0));
        assertEquals(16.0, r.distance(2));
        s.search(query(new double[] {Double.NaN, 1}, new double[] {1, 1}, 3), r);
        assertEquals(1.0, r.distance(0));
        assertEquals(0, r.slot(0));
        s.search(query(new double[] {Double.NaN, Double.NaN}, new double[] {1, 1}, 3), r);
        assertEquals(0.0, r.distance(2), "with every axis skipped all samples are at distance zero");
        assertThrows(IllegalArgumentException.class, () -> s.add(new double[] {Double.POSITIVE_INFINITY, 0}),
                "infinity is still refused");
    }

    @Test
    @Tag("STORE-5")
    void aFloatStoreRoundsOnEntryOnce() {
        Store f = new Store(new StoreConfig(1, 4).precision(Precision.FLOAT));
        double x = 0.1;
        f.add(new double[] {x});
        assertEquals((double) (float) x, f.coordinate(0, 0));
        Store d = new Store(new StoreConfig(1, 4));
        d.add(new double[] {x});
        assertEquals(x, d.coordinate(0, 0));
    }

    @Test
    @Tag("NORM-1")
    void theDistanceIsTheSumOverAxesOfScaleTimesDifferenceSquared() {
        Store s = store(3, 4);
        s.add(new double[] {1, 2, 3});
        Result r = new Result(1);
        s.search(query(new double[] {0, 0, 0}, new double[] {1, 2, 0.5}, 1), r);
        // (1*1)^2 + (2*2)^2 + (0.5*3)^2 = 1 + 16 + 2.25
        assertEquals(19.25, r.distance(0));
        Store c = new Store(new StoreConfig(3, 4).norm(Norm.CITY_BLOCK));
        c.add(new double[] {1, 2, 3});
        c.search(query(new double[] {0, 0, 0}, new double[] {1, 2, 0.5}, 1), r);
        assertEquals(1 + 4 + 1.5, r.distance(0));
    }

    @Test
    @Tag("NORM-2")
    void everyQueryMayCarryDifferentScales() {
        Store s = store(2, 4);
        s.add(new double[] {0, 10});
        s.add(new double[] {10, 0});
        Result r = new Result(1);
        Query q = new Query(2);
        q.set(new double[] {0, 0}, new double[] {1, 0}, 1);
        s.search(q, r);
        assertEquals(0, r.slot(0));
        q.set(new double[] {0, 0}, new double[] {0, 1}, 1);
        s.search(q, r);
        assertEquals(1, r.slot(0));
    }

    @Test
    @Tag("NORM-3")
    void resultsAreOrderedByDistanceThenSlot() {
        Store s = store(1, 8);
        for (double v : new double[] {5, 1, 1, 3, 1, 3}) {
            s.add(new double[] {v});
        }
        Result r = new Result(6);
        s.search(query(new double[] {0}, new double[] {1}, 6), r);
        int[] slots = new int[6];
        for (int i = 0; i < 6; i++) {
            slots[i] = r.slot(i);
        }
        assertArrayEquals(new int[] {1, 2, 4, 3, 5, 0}, slots);
        s.search(query(new double[] {0}, new double[] {1}, 2), r);
        assertEquals(1, r.slot(0));
        assertEquals(2, r.slot(1), "a tie at the k-th place keeps the lower slot");
    }

    @Test
    @Tag("NORM-4")
    void aBadScaleReturnsNothingAndCountsAFault() {
        Store s = new Store(new StoreConfig(2, 4));
        s.add(new double[] {1, 1});
        Result r = new Result(2);
        for (double bad : new double[] {-1, Double.NaN, Double.POSITIVE_INFINITY}) {
            s.search(query(new double[] {0, 0}, new double[] {1, bad}, 1), r);
            assertEquals(0, r.count());
            assertTrue(r.faulted());
        }
        assertEquals(3, s.faults());
        Store t = store(2, 4);
        assertThrows(IllegalArgumentException.class,
                () -> t.search(query(new double[] {0, 0}, new double[] {-1, 1}, 1), new Result(1)));
    }

    @Test
    @Tag("SCAN-2")
    void fewerLiveSamplesThanKReturnsThemAllFlaggedShort() {
        Store s = store(1, 10);
        s.add(new double[] {2});
        s.add(new double[] {1});
        Result r = new Result(5);
        s.search(query(new double[] {0}, new double[] {1}, 5), r);
        assertEquals(2, r.count());
        assertTrue(r.isShort());
        assertEquals(1, r.slot(0));
        s.search(query(new double[] {0}, new double[] {1}, 2), r);
        assertFalse(r.isShort());
        Store empty = store(1, 3);
        empty.search(query(new double[] {0}, new double[] {1}, 2), r);
        assertEquals(0, r.count());
        assertTrue(r.isShort());
    }

    @Test
    @Tag("LOAD-3")
    void everySearchReportsPointsAndBlocks() {
        Store s = store(1, 1000);
        for (int i = 0; i < 600; i++) {
            s.add(new double[] {i});
        }
        s.remove(3);
        Result r = new Result(4);
        s.search(query(new double[] {0}, new double[] {1}, 4), r);
        assertEquals(599, r.points());
        assertEquals(3, r.blocks(), "600 slots are read in blocks of 256");
    }

    @Test
    @Tag("API-1")
    void theEngineKeepsNoReferenceToArraysPassedToIt() {
        Store s = store(2, 4);
        double[] x = {1, 1};
        s.add(x);
        x[0] = 99;
        assertEquals(1.0, s.coordinate(0, 0));
        double[] p = {1, 1};
        double[] sc = {1, 1};
        Query q = new Query(2).set(p, sc, 1);
        p[0] = 50;
        sc[0] = -7;
        Result r = new Result(1);
        s.search(q, r);
        assertFalse(r.faulted());
        assertEquals(0.0, r.distance(0));
    }

    @Test
    @Tag("API-2")
    void inCountModeAFaultIsNeutralAndNeverThrows() {
        Store s = new Store(new StoreConfig(2, 4));
        s.add(new double[] {1, 1});
        Result r = new Result(1);
        s.search(new Query(2).set(new double[] {Double.NaN, 0}, new double[] {1, 1}, 1), r);
        assertEquals(0, r.count());
        s.search(new Query(2).set(new double[] {0, 0}, new double[] {1, 1}, 9), r);
        assertTrue(r.faulted(), "k above the result's room is refused");
        assertEquals(-1, s.add(new double[] {1}));
        assertEquals(3, s.faults());
    }

    @Test
    @Tag("API-3")
    void slotsStayValidUntilTheNextChange() {
        Store s = store(1, 4);
        s.add(new double[] {5});
        s.add(new double[] {7});
        Result r = new Result(2);
        s.search(query(new double[] {6}, new double[] {1}, 2), r);
        int a = r.slot(0);
        int b = r.slot(1);
        assertEquals(1.0, Math.abs(s.coordinate(a, 0) - 6.0));
        assertEquals(1.0, r.distance(0));
        assertTrue(s.isLive(a) && s.isLive(b));
        long seqA = s.sequence(a);
        s.search(query(new double[] {6}, new double[] {1}, 2), r);
        assertEquals(seqA, s.sequence(a), "a search changes nothing");
    }

    @Test
    @Tag("PURE-3")
    void sameCallsGiveTheSameResultsBitForBit() {
        double[] sums = new double[2];
        for (int run = 0; run < 2; run++) {
            java.util.Random rnd = new java.util.Random(5);
            Store s = new Store(new StoreConfig(4, 300).precision(Precision.FLOAT));
            Result r = new Result(20);
            double acc = 0;
            for (int i = 0; i < 1000; i++) {
                s.add(new double[] {rnd.nextDouble(), rnd.nextDouble(), rnd.nextDouble(), rnd.nextDouble()});
                if (i % 5 == 0) {
                    s.search(new Query(4).set(new double[] {rnd.nextDouble(), 0.5, 0.5, 0.5}, new double[] {1, 2, 3, 4}, 20), r);
                    for (int j = 0; j < r.count(); j++) {
                        acc += r.distance(j) * (r.slot(j) + 1);
                    }
                }
            }
            sums[run] = acc;
        }
        assertEquals(Double.doubleToLongBits(sums[0]), Double.doubleToLongBits(sums[1]));
    }

    @Test
    void aConfigChangedAfterConstructionDoesNotChangeTheStore() {
        StoreConfig c = new StoreConfig(2, 4).payload(1).faultMode(FaultMode.COUNT);
        Store st = new Store(c);
        c.payload(5).faultMode(FaultMode.THROW).precision(Precision.FLOAT).norm(Norm.CITY_BLOCK);
        assertEquals(1, st.payloadWidth());
        assertEquals(Precision.DOUBLE, st.precision());
        assertEquals(Norm.SQUARED, st.norm());
        assertTrue(st.add(new double[] {1, 2}, new double[] {7}, 1L, 0.0) >= 0);
        assertEquals(-1, st.add(new double[] {1}, new double[] {7}, 1L, 0.0));
    }
}
