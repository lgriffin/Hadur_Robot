package hadur117.core.gun;

import hadur117.core.model.Wave;

import java.util.Arrays;

/**
 * GUN-63: the readings of the target's situation the span gun's spaces are built from, each by name so
 * a bank line can pick it. All are read from the gun {@link Wave} (its source is us, its target the
 * enemy) and scaled to about 0 to 1.
 */
final class SpanInputs {

    /**
     * The scale of one reading: what is measured is moved up by {@code add}, kept within {@code least} and
     * {@code most}, and divided by {@code over}; a time is divided by the bullet's flight time as well.
     */
    private static final class Scale {
        final String name;
        double add;
        double least = Double.NEGATIVE_INFINITY;
        double most = Double.POSITIVE_INFINITY;
        final double over;
        boolean time;

        Scale(String name, double over) {
            this.name = name;
            this.over = over;
        }

        Scale add(double by) {
            add = by;
            return this;
        }

        Scale least(double l) {
            least = l;
            return this;
        }

        /** A time, in ticks, that stops counting at {@code longest}. */
        Scale time(double longest) {
            most = longest;
            time = true;
            return this;
        }

        double of(double measured, double flight) {
            double kept = Math.min(most, Math.max(least, measured + add));
            return kept / (time ? over * flight : over);
        }
    }

    /** Every reading and its scale, in the order {@link #measure} lists them. The scales belong to the fitted banks. */
    private static final Scale[] SCALES = {
        new Scale("power", 3),
        new Scale("virtuality", 5),
        new Scale("flight", 100),
        new Scale("accel", 2).add(2).least(0),
        new Scale("speed", 8),
        new Scale("fullSpeed", 1),
        new Scale("advance", 2).add(1),
        new Scale("sinceTurn", 1).time(70),
        new Scale("sinceBrake", 1).time(70),
        new Scale("moved12", 80),
        new Scale("moved20", 160),
        new Scale("mirror", 1).add(Math.PI),
        new Scale("reachAhead", 1),
        new Scale("reachBehind", 1),
        new Scale("stickAhead", 1),
        new Scale("stickBehind", 1),
        new Scale("headStickAhead", 1),
        new Scale("headStickBehind", 1),
        new Scale("stickAheadZero", 1),
        new Scale("stickBehindZero", 1),
        new Scale("shots", 1000),
        new Scale("hit", 1),
        new Scale("met", 1),
    };

    /** The names a bank line may use, in the order {@link #read} fills them. */
    static final String[] NAMES = Arrays.stream(SCALES).map(s -> s.name).toArray(String[]::new);

    private static final double FULL_SPEED = 7.9;
    private static final double UNBENT = 0.001;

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
        double[] out = measure(w, flight, query || w.firingWave ? 0 : ticksFromRealShot(w), shots, !query && hit, !query && met);
        for (int i = 0; i < out.length; i++) out[i] = SCALES[i].of(out[i], flight);
        return out;
    }

    /** What is measured for each reading, before its scale. */
    private static double[] measure(Wave w, double flight, double fromShot, int shots, boolean hit, boolean met) {
        double speed = Math.abs(w.targetVelocity);
        double[] wall = w.wallFeatures();
        double[] heading = w.headingSticks();
        return new double[] {
            w.bulletPower(), fromShot, flight,
            w.targetSpeedChange, speed, flag(speed > FULL_SPEED), Math.cos(w.targetRelativeHeading),
            w.targetTicksThisWay, w.targetTicksSinceBrake, w.targetDl12t, w.targetDl20t,
            w.centreAngle(), wall[0], wall[1], wall[2], wall[3], heading[0], heading[1],
            flag(wall[2] < UNBENT), flag(wall[3] < UNBENT),
            shots, flag(hit), flag(met)};
    }

    private static double flag(boolean is) {
        return is ? 1.0 : 0.0;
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
