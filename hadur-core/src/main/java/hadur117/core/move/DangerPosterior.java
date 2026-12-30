package hadur117.core.move;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/**
 * DANGER-1: where the enemy's next bullet will cross us, as a guess-factor density learned from every
 * wave that has broken, a miss included. Plain values only (no engine types), duel only, not wired
 * into the drive: the planner or an offline replay calls it.
 *
 * <p>A hit at guess factor g adds one count at g. A wave that did not hit adds one count spread over the
 * guess factors outside our window, in proportion to the density the estimate already held there, so the
 * estimate learns from the shots it never saw an angle for. Counts live in a global table and in one
 * table per context cell (lateral side and distance band); a cell's density is its counts blended with the
 * global density by a prior of {@value #PRIOR} counts. Every table fades by {@code decay} per wave.</p>
 */
public final class DangerPosterior {

    /** Guess-factor range kept: wall-limited shots stay inside it. */
    static final double LO = -1.7, HI = 1.7;
    static final int BINS = 68;
    static final double BIN = (HI - LO) / BINS;
    /** Counts of the global density a cell starts with. */
    static final double PRIOR = 3.0;
    /** Kernel half-width (guess factor) the density is smoothed with. */
    static final double SIGMA = 0.04;

    private final double decay;
    private final double[] global = new double[BINS];
    private final Map<Integer, double[]> cells = new HashMap<>();
    private double waves;

    /** @param decay per-wave fade of every count, 1 keeps all */
    public DangerPosterior(double decay) {
        this.decay = decay;
        Arrays.fill(global, 2.0 / BINS);
    }

    /** The cell of a fire situation: lateral side times three distance bands. */
    static int cell(double lateralSpeed, double distance) {
        return (lateralSpeed > 0 ? 3 : 0) + (distance < 250 ? 0 : distance < 450 ? 1 : 2);
    }

    /** The smoothed density over the bins for a fire situation. */
    double[] density(double lateralSpeed, double distance) {
        double[] g = normalise(global);
        double[] c = cells.get(cell(lateralSpeed, distance));
        double[] d = new double[BINS];
        double n = 0;
        if (c != null) for (double v : c) n += v;
        for (int i = 0; i < BINS; i++) d[i] = ((c == null ? 0 : c[i]) + PRIOR * g[i]) / (n + PRIOR);
        return smooth(d);
    }

    /**
     * The probability that the next bullet's guess factor lies in {@code [gfLow, gfHigh]} for a fire
     * situation: the planner's danger for an interval swept along a path.
     */
    public double mass(double lateralSpeed, double distance, double gfLow, double gfHigh) {
        return window(density(lateralSpeed, distance), gfLow, gfHigh);
    }

    /** 0 with no waves seen, rising toward 1 as the cell fills (its counts over counts plus the prior). */
    public double confidence(double lateralSpeed, double distance) {
        double[] c = cells.get(cell(lateralSpeed, distance));
        double n = 0;
        if (c != null) for (double v : c) n += v;
        return n / (n + PRIOR);
    }

    /**
     * Learns one wave. For a hit {@code gf} is the bullet's guess factor; for a miss it is ignored and
     * [gfLow, gfHigh] is our window at the crossing, which the bullet did not pass through.
     */
    public void update(double lateralSpeed, double distance, boolean hit, double gf, double gfLow, double gfHigh) {
        double[] d = density(lateralSpeed, distance);
        double[] add = new double[BINS];
        if (hit) {
            add[bin(gf)] = 1;
        } else {
            double total = 0;
            for (int i = 0; i < BINS; i++) {
                double lo = LO + i * BIN, hi = lo + BIN;
                double inside = Math.max(0, Math.min(hi, gfHigh) - Math.max(lo, gfLow)) / BIN;
                add[i] = d[i] * (1 - inside);
                total += add[i];
            }
            if (total <= 0) return;
            for (int i = 0; i < BINS; i++) add[i] /= total;
        }
        double[] c = cells.computeIfAbsent(cell(lateralSpeed, distance), k -> new double[BINS]);
        for (double[] other : cells.values()) {
            for (int i = 0; i < BINS; i++) other[i] *= decay;
        }
        for (int i = 0; i < BINS; i++) {
            global[i] = global[i] * decay + add[i];
            c[i] += add[i];
        }
        waves++;
    }

    /** Waves learned from so far. */
    public double waves() {
        return waves;
    }

    private static int bin(double gf) {
        return Math.min(BINS - 1, Math.max(0, (int) ((gf - LO) / BIN)));
    }

    private static double window(double[] p, double low, double high) {
        double m = 0;
        for (int i = 0; i < BINS; i++) {
            double lo = LO + i * BIN, hi = lo + BIN;
            double ov = Math.min(hi, high) - Math.max(lo, low);
            if (ov > 0) m += p[i] * ov / BIN;
        }
        return m;
    }

    private static double[] normalise(double[] c) {
        double t = 0;
        for (double v : c) t += v;
        double[] o = new double[BINS];
        for (int i = 0; i < BINS; i++) o[i] = c[i] / t;
        return o;
    }

    private static double[] smooth(double[] p) {
        double[] o = new double[BINS];
        int r = (int) (3 * SIGMA / BIN) + 1;
        for (int i = 0; i < BINS; i++) {
            for (int j = Math.max(0, i - r); j < Math.min(BINS, i + r + 1); j++) {
                double z = (j - i) * BIN / SIGMA;
                o[j] += p[i] * Math.exp(-0.5 * z * z);
            }
        }
        return normalise(o);
    }
}
