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

    /** Four axes of a packed block at once, added in axis order as {@link #addSq} would one by one. */
    static void addSq4(double[] acc, double[] packed, int a0, int a1, int a2, int a3, double[] q, double[] s, int j,
            int count) {
        double q0 = q[j];
        double q1 = q[j + 1];
        double q2 = q[j + 2];
        double q3 = q[j + 3];
        double s0 = s[j];
        double s1 = s[j + 1];
        double s2 = s[j + 2];
        double s3 = s[j + 3];
        for (int i = 0; i < count; i++) {
            double t0 = s0 * (q0 - packed[a0 + i]);
            double t1 = s1 * (q1 - packed[a1 + i]);
            double t2 = s2 * (q2 - packed[a2 + i]);
            double t3 = s3 * (q3 - packed[a3 + i]);
            acc[i] = acc[i] + t0 * t0 + t1 * t1 + t2 * t2 + t3 * t3;
        }
    }

    static void addSqAt(double[] acc, double[] packed, int at, double q, double s, int count) {
        for (int i = 0; i < count; i++) {
            double t = s * (q - packed[at + i]);
            acc[i] += t * t;
        }
    }

    static void addAbsAt(double[] acc, double[] packed, int at, double q, double s, int count) {
        for (int i = 0; i < count; i++) {
            acc[i] += s * Math.abs(q - packed[at + i]);
        }
    }
}
