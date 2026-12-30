package hadur117.core.gun;

import hadur117.core.model.Wave;

/**
 * GUN-62: the readings of the target's situation the span gun's spaces are built from, each by name so
 * a bank line can pick it. All are read from the gun {@link Wave} (its source is us, its target the
 * enemy) and scaled to about 0 to 1.
 */
final class SpanInputs {

    /** The names a bank line may use, in the order {@link #read} fills them. */
    static final String[] NAMES = {
        "power", "virtuality", "flight", "accel", "speed", "fullSpeed", "advance", "sinceTurn", "sinceBrake",
        "moved8", "moved20", "mirror", "reachAhead", "reachBehind", "stickAhead", "stickBehind",
        "headStickAhead", "headStickBehind", "stickAheadZero", "stickBehindZero", "shots", "hit", "met"};

    private SpanInputs() { }

    /**
     * The index of a reading.
     *
     * @param name one of {@link #NAMES}
     * @return its index, or -1 when there is no such reading
     */
    static int indexOf(String name) {
        for (int i = 0; i < NAMES.length; i++) {
            if (NAMES[i].equals(name)) return i;
        }
        return -1;
    }

    /**
     * Every reading for a wave.
     *
     * @param w the gun wave
     * @param query true for the shot being aimed, which is a real bullet with no outcome yet
     * @param shots our real shots so far in the battle
     * @param hit whether a real bullet fired within three ticks of this wave hit (never for a query)
     * @param met whether such a bullet met one of the enemy's (never for a query)
     * @return the readings, in the order of {@link #NAMES}
     */
    static double[] read(Wave w, boolean query, int shots, boolean hit, boolean met) {
        double flight = Math.max(1.0, w.targetDistance / w.bulletSpeed());
        double speed = Math.abs(w.targetVelocity);
        double[] wall = w.wallFeatures();
        double[] stick = w.headingSticks();
        double[] out = new double[NAMES.length];
        out[0] = w.bulletPower() / 3.0;
        out[1] = query || w.firingWave ? 0.0 : ticksFromRealShot(w) / 5.0;
        out[2] = flight / 100.0;
        out[3] = Math.max(0.0, 2.0 + w.targetSpeedChange) / 2.0;
        out[4] = speed / 8.0;
        out[5] = speed > 7.9 ? 1.0 : 0.0;
        out[6] = (Math.cos(w.targetRelativeHeading) + 1.0) / 2.0;
        out[7] = Math.min(w.targetTicksSinceReversal, 70) / flight;
        out[8] = Math.min(w.targetTicksSinceBrake, 70) / flight;
        out[9] = w.targetDl8t / 64.0;
        out[10] = w.targetDl20t / 160.0;
        out[11] = w.centreAngle() + Math.PI;
        out[12] = wall[0];
        out[13] = wall[1];
        out[14] = wall[2];
        out[15] = wall[3];
        out[16] = stick[0];
        out[17] = stick[1];
        out[18] = wall[2] < 0.001 ? 1.0 : 0.0;
        out[19] = wall[3] < 0.001 ? 1.0 : 0.0;
        out[20] = shots / 1000.0;
        out[21] = !query && hit ? 1.0 : 0.0;
        out[22] = !query && met ? 1.0 : 0.0;
        return out;
    }

    /**
     * How far a wave with no bullet sits from a real shot, in ticks: the whole ticks until the gun is cool
     * (the next shot) or one more than the ticks since the last shot, whichever is nearer. With no shot yet
     * this round the count runs from the round's start.
     */
    private static double ticksFromRealShot(Wave w) {
        long untilCool = (long) (Math.max(0.0, w.gunHeat) / 0.1);
        long sinceShot = w.fireTime - Math.max(0L, w.lastBulletFiredTime);
        return Math.min(untilCool, 1 + sinceShot);
    }
}
