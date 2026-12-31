package hadur117.core.model;

import java.awt.geom.Point2D;

/**
 * What a target did about one of our gun waves: the outcome the guns' memories file with the wave when
 * it breaks, or replay from a gun seed. It is kept both ways the guns read it.
 */
public class TimestampedFiringAngle extends Timestamped {
    /**
     * Its movement, px a tick, averaged over the wave's flight: y along the heading it had when the wave
     * was made, x to that heading's clockwise side, mirrored by the orbit direction
     * ({@link Wave#displacementVector}). The main gun plays it on from where the target is now
     * ({@link Wave#projectLocationBlind}).
     */
    public final Point2D.Double displacementVector;
    /**
     * Where the wave met it, as a share of how far it could have got on that side, about [-1, 1]
     * ({@link Wave#guessFactorPrecise}). The anti-surfer and hybrid guns stretch it to the present
     * target's reach.
     */
    public final double guessFactor;

    /**
     * An outcome seen in this battle.
     *
     * @param round the round the wave was fired in
     * @param time the tick it broke
     * @param guessFactor see {@link #guessFactor}
     * @param displacementVector see {@link #displacementVector}
     */
    public TimestampedFiringAngle(int round, long time, double guessFactor,
                                  Point2D.Double displacementVector) {
        this(round, time, guessFactor, displacementVector, null);
    }

    /**
     * An outcome, from an opponent's profile when {@code seed} is not null (ADAPT-3).
     *
     * @param round the round the wave was fired in, or {@link Timestamped#SEED_ROUND}
     * @param time the tick it broke, or the seed's place in the order they were loaded
     * @param guessFactor see {@link #guessFactor}
     * @param displacementVector see {@link #displacementVector}
     * @param seed the weight all seeds share, or null
     */
    public TimestampedFiringAngle(int round, long time, double guessFactor,
                                  Point2D.Double displacementVector, SeedWeight seed) {
        super(round, time, seed);
        this.displacementVector = displacementVector;
        this.guessFactor = guessFactor;
    }
}
