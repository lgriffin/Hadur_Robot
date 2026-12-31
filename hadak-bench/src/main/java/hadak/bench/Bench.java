/*
 * Hadak. Copyright (c) 2026 Leigh Griffin. Released under RWPCL 1.1, see LICENSE.
 * Written for this project from its specification and published algorithms; see docs/hadak/PROVENANCE.md.
 */
package hadak.bench;

import hadak.Precision;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

/**
 * Times backends on the same samples, queries, scales and neighbour counts (PROOF-3), after checking
 * that their answers agree. Run: {@code java -cp ... hadak.bench.Bench [quick]}.
 */
public final class Bench {
    /** One workload of the specification's table. */
    public static final class Workload {
        final String name;
        final int points;
        final int dims;
        final int k;

        public Workload(String name, int points, int dims, int k) {
            this.name = name;
            this.points = points;
            this.dims = dims;
            this.k = k;
        }
    }

    public static final Workload[] WORKLOADS = {
        new Workload("surf view", 500, 9, 35),
        new Workload("melee history", 2000, 15, 24),
        new Workload("flattener", 4000, 11, 50),
        new Workload("main gun early", 16000, 11, 100),
        new Workload("main gun full", 50000, 11, 100),
        new Workload("heavy aim", 50000, 20, 200),
        new Workload("whole battle", 250000, 11, 100),
    };

    private Bench() { }

    /** Samples like a robot's: some axes uniform, some clumped on a few values, some drifting. */
    static double[][] samples(Workload w, Random rnd) {
        double[][] x = new double[w.points][w.dims];
        for (int i = 0; i < w.points; i++) {
            for (int a = 0; a < w.dims; a++) {
                switch (a % 3) {
                    case 0:
                        x[i][a] = rnd.nextDouble();
                        break;
                    case 1:
                        x[i][a] = rnd.nextInt(5) * 0.25 + rnd.nextDouble() * 0.02;
                        break;
                    default:
                        x[i][a] = Math.min(1.0, Math.max(0.0, (i % 500) / 500.0 + rnd.nextGaussian() * 0.1));
                        break;
                }
            }
        }
        return x;
    }

    /** Returns null when the backends agree on every query, else the first disagreement. */
    static String agree(List<Backend> backends, double[][] queries, double[] scales, int k, double tolerance) {
        double[] ref = new double[k];
        double[] got = new double[k];
        for (double[] q : queries) {
            int nr = backends.get(0).search(q, scales, k, ref);
            for (int b = 1; b < backends.size(); b++) {
                int n = backends.get(b).search(q, scales, k, got);
                if (n != nr) {
                    return backends.get(b).name() + " returned " + n + " v " + nr;
                }
                for (int i = 0; i < n; i++) {
                    if (Math.abs(got[i] - ref[i]) > tolerance * Math.max(1.0, Math.abs(ref[i]))) {
                        return backends.get(b).name() + " distance " + i + ": " + got[i] + " v " + ref[i];
                    }
                }
            }
        }
        return null;
    }

    /** Median microseconds a search. */
    static double time(Backend b, double[][] queries, double[] scales, int k, int rounds) {
        double[] out = new double[k];
        long sink = 0;
        long warmUntil = System.nanoTime() + 400_000_000L;
        for (int i = 0; i < 20 || System.nanoTime() < warmUntil; i++) {
            sink += b.search(queries[i % queries.length], scales, k, out);
        }
        double[] us = new double[rounds];
        for (int r = 0; r < rounds; r++) {
            long t0 = System.nanoTime();
            for (double[] q : queries) {
                sink += b.search(q, scales, k, out);
            }
            us[r] = (System.nanoTime() - t0) / 1000.0 / queries.length;
        }
        if (sink == 42) {
            System.out.print("");
        }
        Arrays.sort(us);
        return us[rounds / 2];
    }

    /** The backends of a workload: the engine in both precisions, and the baseline when it is on the class path. */
    static List<Backend> backends(Workload w) {
        List<Backend> list = new ArrayList<>();
        try {
            Class<?> c = Class.forName("hadak.bench.baseline.KdTreeBackend");
            list.add((Backend) c.getConstructor(int.class, int.class).newInstance(w.dims, w.points));
        } catch (ReflectiveOperationException | LinkageError e) {
            // baseline not on the class path: time the engine alone
        }
        list.add(new HadakBackend(w.dims, w.points, w.k, Precision.DOUBLE));
        list.add(new HadakBackend(w.dims, w.points, w.k, Precision.FLOAT));
        return list;
    }

    public static void main(String[] args) {
        boolean quick = args.length > 0 && args[0].equals("quick");
        Random rnd = new Random(20261231L);
        System.out.println("workload (points x axes, K) | median microseconds a search, with answers checked first");
        for (Workload w : WORKLOADS) {
            if (quick && w.points > 50000) {
                continue;
            }
            double[][] x = samples(w, rnd);
            double[][] queries = new double[quick ? 20 : 60][];
            for (int i = 0; i < queries.length; i++) {
                queries[i] = x[rnd.nextInt(w.points)].clone();
                for (int a = 0; a < w.dims; a++) {
                    queries[i][a] = Math.min(1.0, Math.max(0.0, queries[i][a] + rnd.nextGaussian() * 0.05));
                }
            }
            double[] scales = new double[w.dims];
            for (int a = 0; a < w.dims; a++) {
                scales[a] = 0.5 + rnd.nextDouble() * 1.5;
            }
            List<Backend> backends = backends(w);
            for (Backend b : backends) {
                for (double[] s : x) {
                    b.add(s);
                }
            }
            // float stores round the coordinates, so they are compared to a looser tolerance
            String bad = agree(backends.subList(0, backends.size() - 1), queries, scales, w.k, 1e-9);
            String badFloat = agree(List.of(backends.get(backends.size() - 2), backends.get(backends.size() - 1)),
                    queries, scales, w.k, 1e-3);
            StringBuilder line = new StringBuilder(String.format("%-15s %6d x %2d, K %3d |", w.name, w.points, w.dims, w.k));
            if (bad != null || badFloat != null) {
                line.append(" ANSWERS DISAGREE: ").append(bad != null ? bad : badFloat);
                System.out.println(line);
                continue;
            }
            for (Backend b : backends) {
                line.append(String.format(" %s %.1f |", b.name(), time(b, queries, scales, w.k, quick ? 5 : 9)));
            }
            System.out.println(line);
        }
    }
}
