package hadur117.core.knn;

import hadur117.core.model.Wave;

/**
 * The questions our feature spaces ask of a {@link Wave}, one method each: how long the bullet
 * flies, how fast and which way the target was going, how much wall room it had. Each answer is
 * scaled to about [0, 1], so a {@link DistanceFormula} is a list of these answers and a weight for
 * each, and two formulas that ask the same question always get the same number.
 *
 * <p>The wave's target is whoever the bullet is meant for: the enemy for a gun formula, us for a
 * surf formula.</p>
 *
 * <p>Credit: the features, their scales and most of the formulas' weights follow Diamond 1.8.22 by
 * Voidious. The code is our own.</p>
 */
public final class WaveFeatures {

    /** A flight this long, in ticks, or longer reads 1: about 1,000 px at the slowest bullet speed. */
    private static final double LONG_FLIGHT = 91.0;
    /** Speeds are lifted by this, so that a stop is a little above 0 and full speed is exactly 1. */
    private static final double SPEED_LIFT = 0.1;
    /** A robot's full speed, px/tick, with the lift. */
    private static final double LIFTED_FULL_SPEED = 8.1;

    private WaveFeatures() {
    }

    /** The bullet's flight time to where the target stood when it was fired, in ticks. */
    public static double flightTicks(Wave w) {
        return w.targetDistance / w.bulletSpeed();
    }

    /** {@link #flightTicks}, scaled: 1 for a flight of 91 ticks or more. */
    public static double flight(Wave w) {
        return Math.min(LONG_FLIGHT, flightTicks(w)) / LONG_FLIGHT;
    }

    /** The target's speed, whichever way it was driving: about 0 at a stop, 1 at full speed. */
    public static double speed(Wave w) {
        // The sign is the target's last direction of travel, so the product is never negative.
        double forward = (double) w.targetVelocitySign * w.targetVelocity;
        return liftedSpeed(forward);
    }

    /** The part of the target's speed that runs across the line of fire, scaled as {@link #speed}. */
    public static double speedAcross(Wave w) {
        return liftedSpeed(w.lateralVelocity());
    }

    private static double liftedSpeed(double pixelsPerTick) {
        return (pixelsPerTick + SPEED_LIFT) / LIFTED_FULL_SPEED;
    }

    /** How squarely the target's heading crosses the line of fire: 0 along it, 1 square across. */
    public static double headingAcross(Wave w) {
        return Math.sin(w.targetRelativeHeading);
    }

    /** How far the target's heading points away from the shooter: 0 straight at it, 1 straight away. */
    public static double headingAway(Wave w) {
        return fromSigned(Math.cos(w.targetRelativeHeading));
    }

    /**
     * What the target's speed was doing: 0 full braking, a half steady, 1 full acceleration. Robocode
     * lets a robot brake twice as hard as it accelerates, so braking counts half.
     */
    public static double acceleration(Wave w) {
        double a = w.targetAccel;
        return fromSigned(a < 0 ? a / 2.0 : a);
    }

    /** The share of the escape angle the target can reach before a wall, going on as it was. */
    public static double roomAhead(Wave w) {
        return atMostOne(w.targetWallDistance);
    }

    /** The share of the escape angle the target can reach before a wall, if it turns back. */
    public static double roomBehind(Wave w) {
        return atMostOne(w.targetRevWallDistance);
    }

    /** Ticks since the target's speed last changed by more than 0.5, as a share of the flight. */
    public static double sinceSpeedChange(Wave w) {
        return shareOfFlight(w.targetVchangeTime, w);
    }

    /** Ticks since the target last turned from forwards to backwards or back, as a share of the flight. */
    public static double sinceReversal(Wave w) {
        return shareOfFlight(w.targetTicksSinceReversal, w);
    }

    /**
     * How unlike a real shot the wave is: 0 for one that carried a bullet, and for a question about
     * the shot we are about to fire, which will.
     *
     * @param w the wave
     * @param aiming whether the point is such a question
     */
    public static double virtuality(Wave w, boolean aiming) {
        return aiming ? 0.0 : w.virtuality();
    }

    /** {@code share}, or 1 when it is more. */
    public static double atMostOne(double share) {
        return Math.min(1.0, share);
    }

    private static double shareOfFlight(double ticks, Wave w) {
        return atMostOne(ticks / flightTicks(w));
    }

    /** Maps [-1, 1] onto [0, 1]. */
    private static double fromSigned(double value) {
        return (value + 1.0) / 2.0;
    }
}
