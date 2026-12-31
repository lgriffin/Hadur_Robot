/*
 * Hadak. Copyright (c) 2026 Leigh Griffin. Released under RWPCL 1.1, see LICENSE.
 * Written for this project from its specification and published algorithms; see docs/hadak/PROVENANCE.md.
 */
package hadak.bench;

import hadak.Kernel;

/**
 * LOAD-2: how much faster the accumulate kernel runs than a scalar reference doing the same work.
 * The reference carries a running sum from one sample to the next, which no JIT can pack; the kernel
 * is the shape the JIT packs. Both touch the same bytes and do the same multiplications and additions.
 */
public final class KernelCanary {
    private static final int BLOCK = 256;

    private KernelCanary() { }

    static void scalarReference(double[] acc, double[] column, double q, double s, int from, int to) {
        double run = 0.0;
        for (int p = from; p < to; p++) {
            double t = s * (q - column[p]);
            run += t * t;
            acc[p] = run;
        }
    }

    /** Best-of-N nanoseconds a sample for the kernel and for the reference; returns reference / kernel. */
    public static double ratio(int reps, int rounds) {
        double[] acc = new double[BLOCK];
        double[] col = new double[BLOCK];
        for (int i = 0; i < BLOCK; i++) {
            col[i] = (i * 0.37) % 1.0;
        }
        long bestKernel = Long.MAX_VALUE;
        long bestScalar = Long.MAX_VALUE;
        double sink = 0;
        for (int r = 0; r < rounds; r++) {
            long t0 = System.nanoTime();
            for (int i = 0; i < reps; i++) {
                Kernel.addSq(acc, col, 0.3, 1.1, 0, BLOCK);
            }
            bestKernel = Math.min(bestKernel, System.nanoTime() - t0);
            sink += acc[7];
            t0 = System.nanoTime();
            for (int i = 0; i < reps; i++) {
                scalarReference(acc, col, 0.3, 1.1, 0, BLOCK);
            }
            bestScalar = Math.min(bestScalar, System.nanoTime() - t0);
            sink += acc[9];
        }
        if (sink == 1.5) {
            System.out.print("");
        }
        return (double) bestScalar / bestKernel;
    }

    public static void main(String[] args) {
        System.out.printf("kernel canary: scalar reference takes %.2f times the kernel's time (must be at least 1.6)%n",
                ratio(100_000, 25));
    }
}
