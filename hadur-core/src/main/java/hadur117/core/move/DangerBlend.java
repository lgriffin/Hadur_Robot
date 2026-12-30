package hadur117.core.move;

import hadur117.core.model.Wave;
import hadur117.core.physics.BattleField;

import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Map;

/**
 * SEARCH-2: where the enemy's next bullet will cross us, as a probability over guess factors, from what the game shows:
 * a bullet that hit gives its real guess factor, a bullet that did not gives only our window at the crossing.
 *
 * <p>It averages two estimates. The first is a density over guess factors kept per fire situation (our side of travel and
 * three distance bands) and globally, learning every wave that breaks: a hit adds a count at its guess factor and a miss
 * adds one count spread over the guess factors outside our window in proportion to what the estimate held there; counts
 * fade by {@link #DECAY} a wave. The second is a ridge regression of the guess factor on the state at fire (lateral speed,
 * distance, acceleration, wall room) learned from hits only, which gives a centre and a width. Both are blended with a flat
 * guess while they have little data. The mass of the window the path would sit in is the danger of that path.</p>
 *
 * <p>The search prices with it in place of the views' score; the views and this class never mix.</p>
 */
public final class DangerBlend {

    /** Per-wave fade of every count. */
    static final double DECAY = 0.98;
    private static final double LO = -1.3, HI = 1.5;
    private static final int BINS = 48;
    private static final double BIN = (HI - LO) / BINS;
    /** Counts of the global density a cell starts with. */
    private static final double PRIOR = 3.0;
    /** Kernel half-width of the density, in guess factor. */
    private static final double SIGMA = 0.04;
    private static final int N = 5;

    private final BattleField field;
    private final double[] global = new double[BINS];
    private final Map<Integer, double[]> cells = new HashMap<>();
    private final IdentityHashMap<Wave, Double> hitGf = new IdentityHashMap<>();
    /** Where we have been when waves broke, as a density over guess factors: what a gun that learns our visits aims at. */
    private final double[] visits = new double[BINS];
    private final Map<Integer, double[]> visitCells = new HashMap<>();

    private final double[][] a = new double[N][N];
    private final double[] b = new double[N];
    private double[] theta = new double[N];
    private double sse;
    private double n;

    /** @param field the battlefield, for the wall room at fire */
    public DangerBlend(BattleField field) {
        this.field = field;
        java.util.Arrays.fill(global, 2.0 / BINS);
        for (int i = 0; i < N; i++) a[i][i] = 1;
    }

    /** Notes that the bullet of {@code w} hit us at guess factor {@code gf}; the next break teaches it. */
    public void noteHit(Wave w, double gf) {
        hitGf.put(w, gf);
    }

    /** Learns a firing wave that has passed us; {@code x} is the range of angles that would have hit us. */
    public void learn(Wave w, Wave.Intersection x) {
        double mea = w.maxEscapeAngle();
        double c = w.guessFactor(x.angle);
        double half = x.bandwidth / mea;
        double lat = w.lateralVelocity();
        double dist = w.targetDistance;
        Double hit = hitGf.remove(w);
        double[] vc = visitCells.computeIfAbsent(cellOf(lat, dist), k -> new double[BINS]);
        for (int i = 0; i < BINS; i++) { visits[i] *= DECAY; vc[i] *= DECAY; }
        visits[bin(c)] += 1;
        vc[bin(c)] += 1;
        double[] d = density(lat, dist);
        double[] add = new double[BINS];
        if (hit != null) {
            add[bin(hit)] = 1;
        } else {
            double total = 0;
            for (int i = 0; i < BINS; i++) {
                double lo = LO + i * BIN, hi = lo + BIN;
                double inside = Math.max(0, Math.min(hi, c + half) - Math.max(lo, c - half)) / BIN;
                add[i] = d[i] * (1 - inside);
                total += add[i];
            }
            if (total > 0) for (int i = 0; i < BINS; i++) add[i] /= total;
            else add = null;
        }
        if (add != null) {
            double[] cell = cells.computeIfAbsent(cellOf(lat, dist), k -> new double[BINS]);
            for (int i = 0; i < BINS; i++) {
                global[i] = global[i] * DECAY + add[i];
                cell[i] = cell[i] * DECAY + add[i];
            }
        }
        if (hit != null) regress(features(w), hit);
    }

    /**
     * The danger of being inside {@code x} when {@code w} breaks: the blend's probability that the bullet's guess factor
     * lies in our window, in [0, 1].
     */
    public double mass(Wave w, Wave.Intersection x) {
        double mea = w.maxEscapeAngle();
        double c = w.guessFactor(x.angle);
        double half = x.bandwidth / mea;
        double lo = c - half, hi = c + half;
        double post = window(density(w.lateralVelocity(), w.targetDistance), lo, hi);
        double[] f = features(w);
        double mu = dot(theta, f);
        double sd = Math.max(0.2, n < 5 ? 0.6 : Math.sqrt(sse / n));
        double m = cdf((hi - mu) / sd) - cdf((lo - mu) / sd);
        double flat = Math.min(1, (hi - lo) / 2.4);
        double wgt = n / (n + 10);
        double reg = wgt * m + (1 - wgt) * flat;
        double vis = window(visitDensity(w.lateralVelocity(), w.targetDistance), lo, hi);
        return (post + reg + vis) / 3;
    }

    private double[] features(Wave w) {
        double wall = Math.min(Math.min(w.targetLocation.x, field.width - w.targetLocation.x),
            Math.min(w.targetLocation.y, field.height - w.targetLocation.y));
        return new double[] {1, Math.abs(w.lateralVelocity()) / 8, w.targetDistance / 600, w.targetAccel / 2, wall / 300};
    }

    private void regress(double[] x, double gf) {
        double pred = dot(theta, x);
        sse = sse * DECAY + (gf - pred) * (gf - pred);
        n = n * DECAY + 1;
        for (int i = 0; i < N; i++) {
            b[i] = b[i] * DECAY + x[i] * gf;
            for (int j = 0; j < N; j++) a[i][j] = a[i][j] * DECAY + x[i] * x[j];
        }
        theta = solve();
    }

    private double[] solve() {
        double[][] m = new double[N][N + 1];
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) m[i][j] = a[i][j] + (i == j ? 0.5 : 0);
            m[i][N] = b[i];
        }
        for (int c = 0; c < N; c++) {
            int p = c;
            for (int r = c + 1; r < N; r++) if (Math.abs(m[r][c]) > Math.abs(m[p][c])) p = r;
            double[] t = m[c];
            m[c] = m[p];
            m[p] = t;
            for (int r = 0; r < N; r++) {
                if (r == c) continue;
                double q = m[r][c] / m[c][c];
                for (int k = c; k <= N; k++) m[r][k] -= q * m[c][k];
            }
        }
        double[] th = new double[N];
        for (int i = 0; i < N; i++) th[i] = m[i][N] / m[i][i];
        return th;
    }

    private static int cellOf(double lat, double dist) {
        return (lat > 0 ? 3 : 0) + (dist < 250 ? 0 : dist < 450 ? 1 : 2);
    }

    private double[] visitDensity(double lat, double dist) {
        double[] g = normalise(withFloor(visits));
        double[] c = visitCells.get(cellOf(lat, dist));
        double count = 0;
        if (c != null) for (double v : c) count += v;
        double[] d = new double[BINS];
        for (int i = 0; i < BINS; i++) d[i] = ((c == null ? 0 : c[i]) + PRIOR * g[i]) / (count + PRIOR);
        return smooth(d);
    }

    private static double[] withFloor(double[] v) {
        double[] o = new double[BINS];
        for (int i = 0; i < BINS; i++) o[i] = v[i] + 2.0 / BINS;
        return o;
    }

    private double[] density(double lat, double dist) {
        double[] g = normalise(global);
        double[] c = cells.get(cellOf(lat, dist));
        double count = 0;
        if (c != null) for (double v : c) count += v;
        double[] d = new double[BINS];
        for (int i = 0; i < BINS; i++) d[i] = ((c == null ? 0 : c[i]) + PRIOR * g[i]) / (count + PRIOR);
        return smooth(d);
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

    private static double dot(double[] p, double[] q) {
        double s = 0;
        for (int i = 0; i < p.length; i++) s += p[i] * q[i];
        return s;
    }

    private static double cdf(double z) {
        double t = 1 / (1 + 0.3275911 * Math.abs(z / Math.sqrt(2)));
        double zz = z / Math.sqrt(2);
        double y = 1 - (((((1.061405429 * t - 1.453152027) * t) + 1.421413741) * t - 0.284496736) * t + 0.254829592) * t * Math.exp(-zz * zz);
        return 0.5 * (1 + (zz >= 0 ? y : -y));
    }
}
