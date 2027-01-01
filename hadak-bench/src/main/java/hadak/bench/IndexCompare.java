/*
 * Hadak. Copyright (c) 2026 Leigh Griffin. Released under RWPCL 1.1, see LICENSE.
 * Written for this project from its specification and published algorithms; see docs/hadak/PROVENANCE.md.
 */
package hadak.bench;

import hadak.Precision;
import java.util.Random;

/**
 * The block index beside the plain full scan and the current tree, on full stores that go on evicting. Every
 * answer is compared, distance by distance and bit for bit, before any time is printed.
 */
public final class IndexCompare {
    private static final int DIMS = 10;
    private static final int K = 99;
    private static final String[] KINDS = {"smooth", "repeats", "missing"};

    private IndexCompare() {
    }

    /** One walk in ten axes: neighbours in time are neighbours in space, and it comes back to old ground. */
    private static double[][] samples(String kind, int n, long seed) {
        Random rnd = new Random(seed);
        double[][] out = new double[n][DIMS];
        double[] at = new double[DIMS];
        for (int i = 0; i < n; i++) {
            for (int a = 0; a < DIMS; a++) {
                at[a] = rnd.nextInt(60) == 0 ? rnd.nextDouble()
                        : Math.max(0.0, Math.min(1.0, at[a] + rnd.nextGaussian() * 0.04));
                double v = at[a];
                if (kind.equals("repeats")) {
                    v = Math.rint(v * 5) / 5;
                } else if (kind.equals("missing") && rnd.nextInt(25) == 0) {
                    v = Double.NaN;
                }
                out[i][a] = v;
            }
        }
        return out;
    }

    /** Runs one store size and kind; returns microseconds a search for each backend, then microseconds an add. */
    public static double[] run(String kind, int cap, int searches, Backend[] backends) {
        int fill = cap + cap / 2;
        double[][] x = samples(kind, fill + 3 * searches, 7L * cap + kind.length());
        double[][] d = new double[backends.length][K];
        long[] nanos = new long[2 * backends.length];
        int[] counts = new int[backends.length];
        double[] scales = new double[DIMS];
        Random rnd = new Random(cap);
        for (int a = 0; a < DIMS; a++) {
            scales[a] = a == DIMS - 1 ? 0.0 : 0.5 + 3 * rnd.nextDouble();
        }
        int measured = searches / 2;
        for (int s = -fill; s < searches; s++) {
            if (s < 0) {
                for (Backend b : backends) {
                    b.add(x[s + fill]);
                }
                continue;
            }
            int from = fill + 3 * s;
            for (int b = 0; b < backends.length; b++) {
                long t0 = System.nanoTime();
                backends[b].add(x[from]);
                backends[b].add(x[from + 1]);
                long t1 = System.nanoTime();
                counts[b] = backends[b].search(x[from + 2], scales, K, d[b]);
                long t2 = System.nanoTime();
                if (s >= searches - measured) {
                    nanos[b] += t2 - t1;
                    nanos[backends.length + b] += t1 - t0;
                }
            }
            for (int b = 1; b < backends.length; b++) {
                if (counts[b] != counts[0]) {
                    throw new IllegalStateException(backends[b].name() + " found " + counts[b] + ", not " + counts[0]);
                }
                for (int i = 0; i < counts[0]; i++) {
                    if (Double.doubleToLongBits(d[b][i]) != Double.doubleToLongBits(d[0][i])) {
                        throw new IllegalStateException(backends[b].name() + " differs from " + backends[0].name()
                                + " on " + kind + " " + cap + " search " + s + " place " + i + ": " + d[b][i] + " v "
                                + d[0][i]);
                    }
                }
            }
        }
        double[] out = new double[nanos.length];
        for (int i = 0; i < out.length; i++) {
            out[i] = nanos[i] / 1000.0 / measured / (i < backends.length ? 1 : 2);
        }
        return out;
    }

    public static void main(String[] args) throws Exception {
        int searches = args.length > 0 ? Integer.parseInt(args[0]) : 2000;
        System.out.println("kind       stored    scan    tree   index us a search |   scan    tree   index us an add");
        for (String kind : KINDS) {
            for (int cap : new int[] {4000, 6000, 12000, 25000, 50000}) {
                Backend tree = (Backend) Class.forName("hadak.bench.baseline.KdTreeBackend")
                        .getConstructor(int.class, int.class).newInstance(DIMS, cap);
                double[] t = run(kind, cap, searches, new Backend[] {
                    new HadakBackend(DIMS, cap, K, Precision.DOUBLE), tree,
                    new HadakBackend(DIMS, cap, K, Precision.DOUBLE, 128)});
                System.out.printf("%-9s %7d %7.1f %7.1f %7.1f             | %6.2f %7.2f %7.2f%n", kind, cap, t[0], t[1],
                        t[2], t[3], t[4], t[5]);
            }
        }
    }
}
