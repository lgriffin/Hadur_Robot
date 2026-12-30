package hadur117.core.move;

/**
 * CROWD-5: the guess-factor bins the danger crowd keeps a wave's danger in: equal bins over [-1, 1], as
 * many as the bank asks for. A distribution is an array of one value a bin; these are the few operations
 * the crowd needs on one.
 */
final class CrowdBins {

    /** How many bins there are across the guess factors -1 to 1. */
    final int n;
    /** One bin's width in guess factor. */
    final double width;

    /** @param n how many bins, at least 3 */
    CrowdBins(int n) {
        if (n < 3) throw new IllegalArgumentException("at least three bins");
        this.n = n;
        this.width = 2.0 / n;
    }

    /** The bin holding {@code gf}; guess factors outside [-1, 1] fall in the end bins. */
    int bin(double gf) {
        int i = (int) Math.floor((gf + 1.0) / width);
        return Math.max(0, Math.min(n - 1, i));
    }

    /** The guess factor at the middle of bin {@code i}. */
    double centre(int i) {
        return -1.0 + (i + 0.5) * width;
    }

    /**
     * The share of a distribution lying between two guess factors, counting a bin by the part of it inside.
     *
     * @param dist the distribution
     * @param low the lower guess factor
     * @param high the upper guess factor
     * @return the sum over the interval, 0 when it is empty
     */
    double mass(double[] dist, double low, double high) {
        double lo = Math.max(-1.0, Math.min(low, high));
        double hi = Math.min(1.0, Math.max(low, high));
        if (!(hi > lo)) return 0;
        double sum = 0;
        for (int i = bin(lo); i <= bin(hi); i++) {
            double left = -1.0 + i * width;
            double inside = Math.min(hi, left + width) - Math.max(lo, left);
            if (inside > 0) sum += dist[i] * inside / width;
        }
        return sum;
    }

    /**
     * A distribution spread by a two-sided exponential kernel: each bin's value reaches its neighbours at
     * {@code exp(-lambda x distance in guess factor)}. Two passes, so it costs one visit a bin each way.
     *
     * @param raw the distribution to spread
     * @param lambda the kernel's rate; the reach is about 1 / lambda of a guess factor
     * @return a new array; its sum is not kept, so normalise it after
     */
    double[] smooth(double[] raw, double lambda) {
        double step = Math.exp(-lambda * width);
        double[] out = new double[n];
        double run = 0;
        for (int i = 0; i < n; i++) {
            run = raw[i] + step * run;
            out[i] = run;
        }
        run = 0;
        for (int i = n - 1; i >= 0; i--) {
            out[i] += step * run;
            run = raw[i] + step * run;
        }
        return out;
    }

    /**
     * One bin of {@link #smooth}: what the kernel gathers at {@code bin} from the whole of {@code raw}.
     *
     * @param raw the distribution
     * @param bin the bin asked about
     * @param lambda the kernel's rate
     * @return the same value {@code smooth(raw, lambda)[bin]} holds
     */
    double smoothedAt(double[] raw, int bin, double lambda) {
        double sum = 0;
        for (int i = 0; i < n; i++) {
            if (raw[i] != 0) sum += raw[i] * Math.exp(-lambda * width * Math.abs(i - bin));
        }
        return sum;
    }

    /**
     * Adds {@code value}, spread by the kernel, round a guess factor: {@code value x exp(-rate x distance)}
     * at each bin's centre. A rate of 0 puts it all in the guess factor's own bin.
     */
    void addSpread(double[] into, double gf, double rate, double value) {
        if (!(rate > 0)) {
            into[bin(gf)] += value;
            return;
        }
        for (int i = 0; i < n; i++) into[i] += value * Math.exp(-rate * Math.abs(centre(i) - gf));
    }

    /** Scales {@code dist} in place to sum to 1; an all-zero one is left as it is. Returns its sum before. */
    static double normalise(double[] dist) {
        double sum = 0;
        for (double v : dist) sum += v;
        if (sum > 0) {
            for (int i = 0; i < dist.length; i++) dist[i] /= sum;
        }
        return sum;
    }
}
