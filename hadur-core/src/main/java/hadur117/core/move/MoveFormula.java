package hadur117.core.move;

import static hadur117.core.knn.WaveFeatures.*;

import hadur117.core.knn.DistanceFormula;
import hadur117.core.model.Wave;

/**
 * The surf's main feature space: nine attributes of our own movement when an enemy wave was
 * fired, each scaled to about [0, 1], that the danger views' KD-trees search for the
 * enemy's past firing situations most like the one being surfed.
 *
 * <p>The wave passed in is an enemy wave (source: the enemy; target: us), so every
 * {@code target*} field describes Hadur as the enemy saw it on the fire tick. The
 * {@link #weights} multiply each dimension's difference in the KD-tree's distance, so
 * they say how much a mismatch in each attribute counts; they are tuning values, not
 * derived. {@link MoveController} builds the "normal", "recent" and "lightFlattener" views
 * on this formula. Its dimensions are the first nine of {@link FlattenerFormula}'s, which
 * is what lets a stored surf sample ({@link MoveController#SAMPLE_WIDTH}) be cut down to
 * either space (ADAPT-3).</p>
 *
 * <p>Dimensions, in order: bullet flight time, speed, lateral and advancing components of
 * our heading relative to the shooter, acceleration, room to the wall ahead and behind on
 * the orbit, time since our velocity last changed (relative to the flight time), and how
 * far we moved in the last 8 ticks.</p>
 *
 * <p>Credit: parts of this class (names, settings and a few statements) follow Diamond 1.8.22 by Voidious,
 * zlib licence. The rest is our own code.</p>
 */
public class MoveFormula extends DistanceFormula {

    /** How far a robot at full speed goes in 8 ticks, px. */
    static final double FULL_SPEED_8 = 64.0;

    /** Sets the nine dimension weights. */
    public MoveFormula() {
        super(4, 3, 3, 3, 2, 4, 1, 3, 2);
    }

    /**
     * The nine-value point for enemy wave {@code w}. Every value is scaled to about [0, 1].
     *
     * @param w an enemy wave, fired at us
     * @param aiming unused: the surf uses the same point whether it is logging or searching
     * @return a new array of nine values
     */
    @Override
    public double[] dataPointFromWave(Wave w, boolean aiming) {
        return new double[] {
            flight(w), speed(w), headingAcross(w), headingAway(w), acceleration(w),
            roomAhead(w), roomBehind(w), sinceSpeedChange(w), w.targetDl8t / FULL_SPEED_8
        };
    }
}
