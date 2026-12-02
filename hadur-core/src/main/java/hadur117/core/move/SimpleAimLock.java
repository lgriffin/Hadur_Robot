package hadur117.core.move;

import hadur117.core.physics.SimpleAims;

/**
 * MOVE-91: a duel detector for a simple gun. Each enemy bullet that hits us, or that one of ours
 * destroys, is matched against the simple aims of its wave ({@link SimpleAims}: head-on, linear,
 * circular and their variants, at each lag): it matches when one of them points within a robot's
 * half width of the bullet's heading at the wave's distance. Once {@link #MIN_HITS} bullets are
 * read and at least {@link #SHARE} of them matched, the lock holds for the rest of the battle and the
 * surf gives the simple aim members their full standing weight (MOVE-67's, for every opponent the
 * detector picks out). A learning gun's bullets rarely match, so against one the lock stays off.
 *
 * <p>Pure: no engine types, no clock, no randomness.</p>
 */
public final class SimpleAimLock {
    /** Bullets read before the lock may close. */
    public static final int MIN_HITS = 4;
    /** The share of bullets read that must match a simple aim. */
    public static final double SHARE = 0.6;
    /** A robot's half width, px: the miss a match allows at the wave's distance. */
    static final double HALF = 18.0;
    /** The smallest angle a match allows, radians. */
    static final double MIN_TOLERANCE = 0.02;

    private int read;
    private int matched;
    private boolean locked;

    /**
     * Reads one enemy bullet.
     *
     * @param aims its wave's simple aims ({@link SimpleAims#COUNT} entries), or null when unknown
     * @param heading the bullet's heading, radians on Robocode's compass
     * @param distance the wave's distance to us at fire time, px
     */
    public void observe(double[] aims, double heading, double distance) {
        if (locked || aims == null) return;
        read++;
        if (matches(aims, heading, distance)) matched++;
        if (read >= MIN_HITS && matched >= SHARE * read) locked = true;
    }

    /** Whether one of the angle aims points within a half width of {@code heading} at {@code distance}. */
    static boolean matches(double[] aims, double heading, double distance) {
        double tolerance = Math.max(MIN_TOLERANCE, Math.atan(HALF / Math.max(HALF, distance)));
        for (int lag = 0; lag < SimpleAims.LAGS; lag++) {
            for (int t = 0; t < SimpleAims.ANGLES; t++) {
                int i = lag * SimpleAims.TYPES + t;
                if (i >= aims.length || Double.isNaN(aims[i])) continue;
                double d = Math.abs(Math.IEEEremainder(aims[i] - heading, 2 * Math.PI));
                if (d <= tolerance) return true;
            }
        }
        return false;
    }

    /** Whether the lock has closed. */
    public boolean locked() {
        return locked;
    }

    /** Bullets read so far. */
    public int read() {
        return read;
    }

    /** Bullets read that matched a simple aim. */
    public int matched() {
        return matched;
    }
}
