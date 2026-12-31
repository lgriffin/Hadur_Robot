package hadur117.core.colony;

/**
 * COLONY-1: the guess-factor scale a belief is kept on: {@code n} equal bins across [-1, 1]. All methods are
 * pure; a guess factor outside the scale counts at its nearer end.
 */
final class Bins {

    private Bins() {
    }

    /** The width of one of {@code n} bins. */
    static double width(int n) {
        return 2.0 / n;
    }

    /** The centre of bin {@code i} of {@code n}. */
    static double centre(int i, int n) {
        return -1.0 + (i + 0.5) * width(n);
    }

    /** A guess factor held to the scale. */
    static double clamp(double gf) {
        return gf < -1.0 ? -1.0 : gf > 1.0 ? 1.0 : gf;
    }

    /**
     * The mass a distribution puts on a range of guess factors, a part bin counting for its part.
     *
     * @param p the distribution, {@code n} values from {@code off}
     * @param off where it starts in {@code p}
     * @param n the bins
     * @param a one end of the range
     * @param b the other end (either order)
     * @return the mass, 0 for an empty range
     */
    static double mass(float[] p, int off, int n, double a, double b) {
        double lo = clamp(Math.min(a, b));
        double hi = clamp(Math.max(a, b));
        if (!(hi > lo)) return 0.0;
        double w = width(n);
        double from = (lo + 1.0) / w;
        double to = (hi + 1.0) / w;
        int first = Math.min(n - 1, (int) from);
        int last = Math.min(n - 1, (int) to);
        if (first == last) return p[off + first] * (to - from);
        double sum = p[off + first] * (first + 1 - from) + p[off + last] * (to - last);
        for (int i = first + 1; i < last; i++) sum += p[off + i];
        return sum;
    }

    /** {@link #mass(float[], int, int, double, double)} for a distribution held as doubles, all of it. */
    static double mass(double[] p, int n, double a, double b) {
        double lo = clamp(Math.min(a, b));
        double hi = clamp(Math.max(a, b));
        if (!(hi > lo)) return 0.0;
        double w = width(n);
        double from = (lo + 1.0) / w;
        double to = (hi + 1.0) / w;
        int first = Math.min(n - 1, (int) from);
        int last = Math.min(n - 1, (int) to);
        if (first == last) return p[first] * (to - from);
        double sum = p[first] * (first + 1 - from) + p[last] * (to - last);
        for (int i = first + 1; i < last; i++) sum += p[i];
        return sum;
    }

    /**
     * Adds one outcome to a belief as a triangular bump of the given half-width, at least one bin wide, its
     * total {@code amount} whatever part of it the ends of the scale cut off.
     *
     * @param h the belief's bins
     * @param gf the outcome
     * @param halfWidth the bump's half-width in guess factor
     * @param amount the bump's total
     */
    static void bump(double[] h, double gf, double halfWidth, double amount) {
        int n = h.length;
        double w = width(n);
        double g = clamp(gf);
        double reach = Math.max(halfWidth, w);
        int first = Math.max(0, (int) Math.floor((g - reach + 1.0) / w));
        int last = Math.min(n - 1, (int) Math.floor((g + reach + 1.0) / w));
        double sum = 0;
        for (int i = first; i <= last; i++) sum += Math.max(0.0, 1.0 - Math.abs(centre(i, n) - g) / reach);
        if (!(sum > 0)) {
            h[Math.min(n - 1, Math.max(0, (int) ((g + 1.0) / w)))] += amount;
            return;
        }
        for (int i = first; i <= last; i++) {
            h[i] += amount * Math.max(0.0, 1.0 - Math.abs(centre(i, n) - g) / reach) / sum;
        }
    }
}
