/*
 * Hadak. Copyright (c) 2026 Leigh Griffin. Released under RWPCL 1.1, see LICENSE.
 * Written for this project from its specification and published algorithms; see docs/hadak/PROVENANCE.md.
 */
package hadak.bench;

import hadak.FaultMode;
import hadak.MissingPolicy;
import hadak.Norm;
import hadak.Precision;
import hadak.Query;
import hadak.Result;
import hadak.Store;
import hadak.StoreConfig;
import java.lang.management.ManagementFactory;
import java.io.PrintStream;
import java.util.List;
import java.util.Random;
import java.util.TreeSet;

/**
 * The dependency-free check: runs with plain {@code java}, on hosts that cannot reach Maven Central.
 * It drives seeded random sequences of add, remove, clear and search against a store and compares every
 * search with the {@link Oracle}, bit for bit, then checks that a warm search allocates nothing.
 */
public final class SelfCheck {
    private static final int[] DIMS = {1, 2, 3, 5, 11, 20};
    private static final int[] CAPS = {1, 2, 7, 100, 300, 513, 1024};

    private SelfCheck() { }

    /** Compares one search with the oracle; returns null when equal, else what differs. */
    public static String compare(Store store, Query q, Result r, double[] point, double[] scales, int k) {
        store.search(q, r);
        List<Oracle.Hit> want = Oracle.search(store, point, scales, k);
        if (r.faulted()) {
            return "faulted";
        }
        if (r.count() != want.size()) {
            return "count " + r.count() + " v " + want.size();
        }
        if (r.isShort() != (store.size() < k)) {
            return "short flag";
        }
        if (r.points() != store.size()) {
            return "points " + r.points() + " v live " + store.size();
        }
        for (int i = 0; i < want.size(); i++) {
            if (r.slot(i) != want.get(i).slot) {
                return "slot " + i + ": " + r.slot(i) + " v " + want.get(i).slot;
            }
            if (Double.doubleToLongBits(r.distance(i)) != Double.doubleToLongBits(want.get(i).distance)) {
                return "distance " + i + ": " + r.distance(i) + " v " + want.get(i).distance;
            }
        }
        return null;
    }

    /** A random coordinate: continuous, a coarse grid (many ties and duplicates), or one constant. */
    static double coordinate(Random rnd, int mode) {
        switch (mode) {
            case 0:
                return rnd.nextDouble() * 2.0 - 1.0;
            case 1:
                return rnd.nextInt(4);
            default:
                return 0.5;
        }
    }

    /** Runs every check for a seed; returns the number of failures. */
    public static int run(long seed, PrintStream out) {
        int checks = 0;
        int failures = 0;
        Random rnd = new Random(seed);
        for (int scenario = 0; scenario < 240; scenario++) {
            int dims = DIMS[rnd.nextInt(DIMS.length)];
            int cap = CAPS[rnd.nextInt(CAPS.length)];
            Precision prec = rnd.nextBoolean() ? Precision.FLOAT : Precision.DOUBLE;
            Norm norm = rnd.nextBoolean() ? Norm.SQUARED : Norm.CITY_BLOCK;
            int mode = rnd.nextInt(3);
            boolean skip = rnd.nextInt(3) == 0;
            Store store = new Store(new StoreConfig(dims, cap).precision(prec).norm(norm).faultMode(FaultMode.THROW)
                    .missing(skip ? MissingPolicy.SKIP_AXIS : MissingPolicy.REJECT));
            int maxK = 1 + rnd.nextInt(Math.max(1, cap + 3));
            Query q = new Query(dims);
            Result r = new Result(maxK);
            double[] x = new double[dims];
            double[] point = new double[dims];
            double[] scales = new double[dims];
            int ops = 80 + rnd.nextInt(3 * cap + 80);
            for (int op = 0; op < ops; op++) {
                int roll = rnd.nextInt(100);
                if (roll < 62) {
                    for (int a = 0; a < dims; a++) {
                        x[a] = skip && rnd.nextInt(6) == 0 ? Double.NaN : coordinate(rnd, mode);
                    }
                    store.add(x);
                } else if (roll < 68 && store.highWater() > 0) {
                    store.remove(rnd.nextInt(store.highWater()));
                } else if (roll < 69) {
                    store.clear();
                } else {
                    int k = 1 + rnd.nextInt(maxK);
                    for (int a = 0; a < dims; a++) {
                        point[a] = skip && rnd.nextInt(8) == 0 ? Double.NaN : coordinate(rnd, mode);
                        int sm = rnd.nextInt(5);
                        scales[a] = sm == 0 ? 0.0 : sm == 1 ? 1.0 : rnd.nextDouble() * 3.0;
                    }
                    q.set(point, scales, k);
                    String bad = compare(store, q, r, point, scales, k);
                    checks++;
                    if (bad != null) {
                        failures++;
                        out.println("FAIL scenario " + scenario + " op " + op + " dims " + dims + " cap " + cap + " " + prec
                                + " " + norm + (skip ? " skip" : "") + ": " + bad);
                    }
                }
            }
        }
        checks++;
        String alloc = allocationCheck();
        if (alloc != null) {
            failures++;
            out.println("FAIL allocation: " + alloc);
        }
        out.println("hadak self-check: seed " + seed + ", " + checks + " checks, " + failures + " failures");
        return failures;
    }

    /** LOAD-1: a warm search allocates nothing. Returns null when it holds or cannot be measured. */
    public static String allocationCheck() {
        if (!(ManagementFactory.getThreadMXBean() instanceof com.sun.management.ThreadMXBean)) {
            return null;
        }
        com.sun.management.ThreadMXBean mx = (com.sun.management.ThreadMXBean) ManagementFactory.getThreadMXBean();
        long id = Thread.currentThread().getId();
        Random rnd = new Random(7);
        for (Precision prec : Precision.values()) {
            Store s = new Store(new StoreConfig(11, 2000).precision(prec));
            double[] x = new double[11];
            for (int i = 0; i < 2000; i++) {
                for (int a = 0; a < 11; a++) {
                    x[a] = rnd.nextDouble();
                }
                s.add(x);
            }
            Query q = new Query(11);
            double[] p = new double[11];
            double[] sc = new double[11];
            java.util.Arrays.fill(sc, 1.0);
            Result r = new Result(50);
            for (int a = 0; a < 11; a++) {
                p[a] = rnd.nextDouble();
            }
            q.set(p, sc, 50);
            for (int i = 0; i < 10_000; i++) {
                s.search(q, r);
            }
            long used = Long.MAX_VALUE;
            // A one-off allocation by the JIT or the test runner is not a search's; a search that
            // allocates shows in every attempt.
            for (int attempt = 0; attempt < 6 && used != 0; attempt++) {
                long overhead = mx.getThreadAllocatedBytes(id);
                overhead = mx.getThreadAllocatedBytes(id) - overhead;
                long before = mx.getThreadAllocatedBytes(id);
                for (int i = 0; i < 10_000; i++) {
                    s.search(q, r);
                }
                used = mx.getThreadAllocatedBytes(id) - before - overhead;
            }
            if (used != 0) {
                return prec + " store allocated " + used + " bytes in 10000 searches";
            }
        }
        return null;
    }

    public static void main(String[] args) {
        long seed = args.length > 0 ? Long.parseLong(args[0]) : 1L;
        System.exit(run(seed, System.out) == 0 ? 0 : 1);
    }
}
