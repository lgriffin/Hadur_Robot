/*
 * Hadak. Copyright (c) 2026 Leigh Griffin. Released under RWPCL 1.1, see LICENSE.
 * Written for this project from its specification and published algorithms; see docs/hadak/PROVENANCE.md.
 */
package hadak.bench;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import hadak.Precision;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.List;
import net.jqwik.api.ForAll;
import net.jqwik.api.Property;
import net.jqwik.api.constraints.IntRange;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

/** The scan against the oracle, and the bench's own guards. */
class ScanOracleTest {
    @ParameterizedTest
    @ValueSource(longs = {1, 2, 3, 4, 5, 6, 7, 8})
    @Tag("SCAN-1")
    @Tag("NORM-1")
    void everySearchOfASeededSequenceEqualsTheOracleBitForBit(long seed) {
        ByteArrayOutputStream log = new ByteArrayOutputStream();
        int failures = SelfCheck.run(seed, new PrintStream(log));
        assertEquals(0, failures, log.toString());
    }

    @Test
    @Tag("LOAD-1")
    void aWarmSearchAllocatesNothing() {
        assertNull(SelfCheck.allocationCheck());
    }

    @Test
    @Tag("LOAD-2")
    void theKernelIsAtLeastOnePointSixTimesItsScalarReference() {
        double best = 0;
        for (int attempt = 0; attempt < 3 && best < 1.6; attempt++) {
            best = Math.max(best, KernelCanary.ratio(50_000, 25));
        }
        assertTrue(best >= 1.6, "kernel only " + best + " times its scalar reference");
    }

    @Test
    @Tag("PROOF-3")
    void theBenchChecksAnswersAgreeBeforeItTimes() {
        Bench.Workload w = new Bench.Workload("tiny", 300, 4, 5);
        java.util.Random rnd = new java.util.Random(1);
        double[][] x = Bench.samples(w, rnd);
        Backend good = new HadakBackend(4, 300, 5, Precision.DOUBLE);
        Backend other = new HadakBackend(4, 300, 5, Precision.DOUBLE);
        Backend wrong = new HadakBackend(4, 299, 5, Precision.DOUBLE);
        for (double[] s : x) {
            good.add(s);
            other.add(s);
        }
        for (int i = 0; i < 299; i++) {
            double[] moved = x[i].clone();
            moved[0] += 0.3;
            wrong.add(moved);
        }
        double[][] queries = {x[7], x[100]};
        double[] scales = {1, 1, 1, 1};
        assertNull(Bench.agree(List.of(good, other), queries, scales, 5, 1e-12));
        assertNotNull(Bench.agree(List.of(good, wrong), queries, scales, 5, 1e-12));
    }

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
