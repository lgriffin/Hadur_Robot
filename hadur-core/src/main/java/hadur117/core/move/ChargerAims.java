package hadur117.core.move;

import hadur117.core.model.Wave;
import hadur117.core.physics.SimpleAims;

/**
 * RAM-42: the danger of a charger's close shot, read from the plain aims it uses there and not from the danger crowd.
 *
 * <p>Two aims explain most of a charger's shots from beside us: straight at where we stood, and where we would be had we
 * kept going. The crowd spreads its danger over all it has learned at every range, so close in it sees no sharp line to
 * step off. Here each aim keeps a count of the close bullets it explained, and a shot's danger is the share of the aims
 * whose line our body would be on, with a part left to the crowd for the shots no aim explains.</p>
 */
final class ChargerAims {

    /** The aims looked at, by {@link SimpleAims} type. */
    private static final int[] TYPES = {SimpleAims.HEAD_ON, SimpleAims.LINEAR, SimpleAims.ASIN_LINEAR};
    /** On the wave's tick and the tick before it. */
    private static final int LAGS = 2;
    /** A shot fired from further off than this teaches nothing here and is priced by the crowd. */
    static final double RANGE = 200.0;
    /** The crowd's part of the price. */
    static final double REST = 0.25;
    /** What an aim starts with, in bullets: head-on and linear alike, as a gun reads them a tick before it fires. */
    private static final double START = 1.5;
    private static final double START_OTHER = 0.25;
    /** How far past a bullet's line an aim may fall and still explain it, px at our place; and the blur of its line. */
    private static final double MATCH = 8.0;
    private static final double BLUR = 5.0;
    /** A robot beside us is never read as nearer than this, px. */
    private static final double NEAREST = 40.0;

    private final double[] count = new double[LAGS * TYPES.length];

    ChargerAims() {
        for (int i = 0; i < count.length; i++) {
            count[i] = i / TYPES.length == 1 && i % TYPES.length < 2 ? START : START_OTHER;
        }
    }

    private static double away(Wave w) {
        return Math.max(NEAREST, w.sourceLocation.distance(w.targetLocation));
    }

    /** Whether the wave is a close shot whose aims are known. */
    static boolean close(Wave w) {
        return away(w) < RANGE && w.simpleAims() != null;
    }

    private static double angle(double[] aims, int i) {
        return aims[(i / TYPES.length) * SimpleAims.TYPES + TYPES[i % TYPES.length]];
    }

    /** A bullet of the wave's was seen on {@code angle}: one count, shared by the aims that explain it. */
    void onBullet(Wave w, double angle) {
        if (w == null || !close(w)) return;
        double[] aims = w.simpleAims();
        double[] fit = new double[count.length];
        double sum = 0;
        for (int i = 0; i < fit.length; i++) {
            double a = angle(aims, i);
            if (Double.isNaN(a)) continue;
            double off = Math.IEEEremainder(a - angle, 2 * Math.PI) * away(w) / MATCH;
            fit[i] = off * off > 9 ? 0 : Math.exp(-off * off / 2);
            sum += fit[i];
        }
        if (sum <= 0) return;
        // A bullet that fits an aim only loosely counts for less.
        double whole = Math.min(1.0, sum);
        for (int i = 0; i < fit.length; i++) count[i] += whole * fit[i] / sum;
    }

    /** An aim's part of the counts. */
    double part(int i) {
        double sum = 0;
        for (double c : count) sum += c;
        return count[i] / sum;
    }

    /**
     * The chance that the wave's bullet leaves between two angles.
     *
     * @param w a wave {@link #close} holds for
     * @param low the lower firing angle that meets our body, absolute radians
     * @param high the upper one
     * @param crowd the crowd's mass between the same angles
     */
    double mass(Wave w, double low, double high, double crowd) {
        double[] aims = w.simpleAims();
        double blur = BLUR / away(w);
        double middle = (low + high) / 2;
        double half = Math.abs(high - low) / 2;
        double on = 0;
        double sum = 0;
        for (int i = 0; i < count.length; i++) {
            double a = angle(aims, i);
            if (Double.isNaN(a)) continue;
            double off = Math.abs(Math.IEEEremainder(a - middle, 2 * Math.PI));
            on += count[i] / (1 + Math.exp((off - half) / (blur * 0.55)));
            sum += count[i];
        }
        return sum <= 0 ? crowd : (1 - REST) * on / sum + REST * crowd;
    }
}
