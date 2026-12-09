package hadur117.core.move;

import hadur117.core.model.Wave;

/**
 * MOVE-99: learns in battle where the enemy's gun aims for each band of one feature of our
 * movement when it fires, so the surf can price that aim like MOVE-97's reversal-timed one.
 *
 * <p>Each enemy bullet whose heading we learn (it hit us, or met one of ours) adds its guess factor
 * to the band its wave's feature fell in. A band with at least {@link #MIN_SAMPLES} bullets offers
 * their mean guess factor as the gun's expected aim. The data lasts the battle.</p>
 */
public final class FeatureAim {

    /** Feature 1: the share of the escape angle we could orbit forward before a wall. */
    public static final int WALL_AHEAD = 1;
    /** Feature 2: the enemy's distance from us. */
    public static final int DISTANCE = 2;
    /** Feature 3: our acceleration. */
    public static final int ACCEL = 3;
    /** Feature 4: our scans since our velocity last changed by more than 0.5 (the surf key's count). */
    public static final int VCHANGE = 4;
    /** Feature 5: our energy. */
    public static final int ENERGY = 5;

    /** Bullets a band needs before its mean aim is used. */
    static final int MIN_SAMPLES = 5;

    private static final double[][] EDGES = {
        {},
        {0.2, 0.4, 0.6, 0.8, 1.0},
        {250, 350, 450, 550, 650},
        {-0.5, 0.5},
        {4, 11, 26, 51},
        {20, 40, 60, 80},
    };

    private final int feature;
    private final int[] n;
    private final double[] sum;

    /**
     * @param feature which feature keys the aim, 1 to 5
     */
    public FeatureAim(int feature) {
        if (feature < 1 || feature >= EDGES.length) throw new IllegalArgumentException("feature " + feature);
        this.feature = feature;
        n = new int[EDGES[feature].length + 1];
        sum = new double[n.length];
    }

    /** The feature's value for an enemy wave, as we stood when it was fired. */
    static double value(int feature, Wave w) {
        switch (feature) {
            case WALL_AHEAD: return w.targetWallDistance;
            case DISTANCE: return w.targetDistance;
            case ACCEL: return w.targetAccel;
            case VCHANGE: return w.targetVchangeTime;
            default: return w.targetEnergy;
        }
    }

    /** The band a value falls in. */
    int band(double v) {
        double[] e = EDGES[feature];
        int b = 0;
        while (b < e.length && v >= e[b]) b++;
        return b;
    }

    /**
     * Adds one bullet.
     *
     * @param w the enemy wave it left on
     * @param guessFactor the guess factor it was fired at
     */
    public void observe(Wave w, double guessFactor) {
        if (Double.isNaN(guessFactor) || Math.abs(guessFactor) > 1.5) return;
        int b = band(value(feature, w));
        n[b]++;
        sum[b] += guessFactor;
    }

    /** The bullets learned in the band of {@code w}'s feature. */
    public int samples(Wave w) {
        return n[band(value(feature, w))];
    }

    /** The gun's expected guess factor at {@code w}, NaN while its band has too few bullets. */
    public double aim(Wave w) {
        int b = band(value(feature, w));
        return n[b] < MIN_SAMPLES ? Double.NaN : sum[b] / n[b];
    }
}
