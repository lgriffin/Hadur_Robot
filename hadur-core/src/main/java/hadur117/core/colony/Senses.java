package hadur117.core.colony;

import hadur117.core.model.Wave;

/**
 * COLONY-6, COLONY-8: what a cell can sense of a wave's target as it stood when the wave left, each as a
 * number in [0, 1]. The same thirteen serve the gun's pack (the target is the enemy) and the surf's watch
 * (the target is us, as their gun sees us); each user adds its own after them.
 */
public final class Senses {

    /** The names of the shared inputs, in order. */
    private static final String[] NAMES = {
        "flight", "speed", "lateral", "advance", "accel", "wall-ahead", "wall-behind", "steady",
        "moved-8", "moved-20", "moved-40", "energy", "lead",
    };

    /** How many shared inputs {@link #read} writes. */
    public static final int COUNT = NAMES.length;

    private Senses() {
    }

    /** The shared inputs' names followed by a user's own. */
    public static String[] names(String... own) {
        String[] all = new String[COUNT + own.length];
        System.arraycopy(NAMES, 0, all, 0, COUNT);
        System.arraycopy(own, 0, all, COUNT, own.length);
        return all;
    }

    /**
     * Writes the shared inputs of a wave into the first {@link #COUNT} places of {@code x}: the bullet's
     * flight time; the target's speed, its part across the line of fire and its part along it (1 straight at
     * the source); its acceleration; the room to orbit before a wall, ahead and behind; how long its speed
     * had been steady, in flight times; how far it had moved in 8, 20 and 40 ticks; its energy; and its
     * energy lead over the source.
     *
     * @param w the wave
     * @param x the situation, written
     */
    public static void read(Wave w, double[] x) {
        double flight = Math.max(1.0, w.targetDistance / w.bulletSpeed());
        double speed = Math.abs(w.targetVelocity) / 8.0;
        x[0] = Math.min(91.0, flight) / 91.0;
        x[1] = unit(speed);
        x[2] = unit(speed * Math.sin(w.targetRelativeHeading));
        x[3] = unit((1.0 - speed * Math.cos(w.targetRelativeHeading)) / 2.0);
        x[4] = unit((w.targetAccel / (w.targetAccel < 0 ? 2.0 : 1.0) + 1.0) / 2.0);
        x[5] = unit(w.targetWallDistance / 1.5);
        x[6] = unit(w.targetRevWallDistance / 1.5);
        x[7] = unit(w.targetVchangeTime / flight);
        x[8] = unit(w.targetDl8t / 64.0);
        x[9] = unit(w.targetDl20t / 160.0);
        x[10] = unit(w.targetDl40t / 320.0);
        x[11] = unit(w.targetEnergy / 100.0);
        x[12] = unit((w.targetEnergy - w.sourceEnergy) / 200.0 + 0.5);
    }

    /** A number held to [0, 1]; not-a-number reads as 0. */
    public static double unit(double v) {
        return v > 0.0 ? Math.min(1.0, v) : 0.0;
    }

    /** A guess factor in [-1, 1] as a number in [0, 1]. */
    public static double fromGf(double gf) {
        return unit((gf + 1.0) / 2.0);
    }
}
