/*
 * Hadak. Copyright (c) 2026 Leigh Griffin. Released under RWPCL 1.1, see LICENSE.
 * Written for this project from its specification and published algorithms; see docs/hadak/PROVENANCE.md.
 */
package hadak.bench;

import static org.junit.jupiter.api.Assertions.assertNull;

import hadak.Precision;
import net.jqwik.api.ForAll;
import net.jqwik.api.Property;
import net.jqwik.api.Tag;
import net.jqwik.api.constraints.IntRange;

/** SCAN-1 over any shape of store. */
class ScanProperties {
    @Property(tries = 300)
    @Tag("SCAN-1")
    void anyShapeOfStoreAgreesWithTheOracle(
            @ForAll @IntRange(min = 1, max = 24) int dims,
            @ForAll @IntRange(min = 1, max = 700) int capacity,
            @ForAll @IntRange(min = 0, max = 1500) int adds,
            @ForAll @IntRange(min = 1, max = 60) int k,
            @ForAll boolean useFloat,
            @ForAll boolean cityBlock,
            @ForAll long seed) {
        java.util.Random rnd = new java.util.Random(seed);
        hadak.Store s = new hadak.Store(new hadak.StoreConfig(dims, capacity)
                .precision(useFloat ? Precision.FLOAT : Precision.DOUBLE)
                .norm(cityBlock ? hadak.Norm.CITY_BLOCK : hadak.Norm.SQUARED)
                .faultMode(hadak.FaultMode.THROW));
        double[] x = new double[dims];
        for (int i = 0; i < adds; i++) {
            for (int a = 0; a < dims; a++) {
                x[a] = rnd.nextInt(3) == 0 ? rnd.nextInt(3) : rnd.nextDouble();
            }
            s.add(x);
            if (rnd.nextInt(9) == 0 && s.highWater() > 0) {
                s.remove(rnd.nextInt(s.highWater()));
            }
        }
        double[] p = new double[dims];
        double[] sc = new double[dims];
        for (int a = 0; a < dims; a++) {
            p[a] = rnd.nextDouble();
            sc[a] = rnd.nextInt(4) == 0 ? 0.0 : rnd.nextDouble() * 2;
        }
        hadak.Query q = new hadak.Query(dims).set(p, sc, k);
        hadak.Result r = new hadak.Result(k);
        assertNull(SelfCheck.compare(s, q, r, p, sc, k));
    }
}
