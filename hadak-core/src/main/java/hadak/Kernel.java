/*
 * Hadak. Copyright (c) 2026 Leigh Griffin. Released under RWPCL 1.1, see LICENSE.
 * Written for this project from its specification and published algorithms; see docs/hadak/PROVENANCE.md.
 */
package hadak;

/**
 * The accumulate loops, public so the bench can time them against a scalar reference. Each has the one shape the JIT packs: the accumulator and the column are
 * indexed by the same variable, one axis at a time. Nothing is fused or reordered, so a sum equals
 * the plain sum over axes in axis order.
 */
public final strictfp class Kernel {
    private Kernel() { }

    public static void addSq(double[] acc, double[] column, double q, double s, int from, int to) {
        for (int p = from; p < to; p++) {
            double t = s * (q - column[p]);
            acc[p] += t * t;
        }
    }

    public static void addSq(float[] acc, float[] column, float q, float s, int from, int to) {
        for (int p = from; p < to; p++) {
            float t = s * (q - column[p]);
            acc[p] += t * t;
        }
    }

    public static void addAbs(double[] acc, double[] column, double q, double s, int from, int to) {
        for (int p = from; p < to; p++) {
            acc[p] += s * Math.abs(q - column[p]);
        }
    }

    public static void addAbs(float[] acc, float[] column, float q, float s, int from, int to) {
        for (int p = from; p < to; p++) {
            acc[p] += s * Math.abs(q - column[p]);
        }
    }
}
