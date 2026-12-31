package hadur117.core.move;

import static hadur117.core.knn.WaveFeatures.*;

import hadur117.core.knn.DistanceFormula;
import hadur117.core.model.Wave;

/**
 * The flattener's feature space: {@link MoveFormula}'s nine attributes of our movement
 * when an enemy wave was fired, plus our displacement over the last 20 and 40 ticks, with
 * its own weights.
 *
 * <p>A flattener view logs where we were when every enemy wave broke, not only the waves
 * that hit us, so its danger is high wherever we tend to be when waves break: surfing
 * away from it spreads our visits out, leaving a gun that learns them no peak to aim at. The two longer displacement dimensions
 * let it tell apart movements that look the same over 8 ticks. {@link MoveController}
 * builds the "flattener" and "flattener2" views on it; they are the views ADAPT-2 and
 * MOVE-2 turn on.</p>
 *
 * <p>It is also the layout of a stored surf sample: {@link MoveController#logBulletHit}
 * writes this formula's eleven values as the first eleven of a
 * {@link MoveController#SAMPLE_WIDTH}-value sample, so a seeded sample can be cut to the
 * first nine for {@link MoveFormula} views (ADAPT-3). The {@link #weights} are tuning
 * values, not derived.</p>
 *
 * <p>Credit: parts of this class (names, settings and a few statements) follow Diamond 1.8.22 by Voidious,
 * zlib licence. The rest is our own code.</p>
 */
public class FlattenerFormula extends DistanceFormula {

    /** Sets the eleven dimension weights. */
    public FlattenerFormula() {
        super(3, 4, 3, 5, 1, 4, 3, 3, 2, 2, 2);
    }

    /**
     * The eleven-value point for enemy wave {@code w}: {@link MoveFormula}'s nine, scaled
     * the same way (see the comments there), then the 20- and 40-tick displacements.
     *
     * @param w an enemy wave, fired at us
     * @param aiming unused: the surf uses the same point whether it is logging or searching
     * @return a new array of eleven values
     */
    @Override
    public double[] dataPointFromWave(Wave w, boolean aiming) {
        return new double[] {
            flight(w), speed(w), headingAcross(w), headingAway(w), acceleration(w),
            roomAhead(w), roomBehind(w), sinceSpeedChange(w),
            // How far we got in 8, 20 and 40 ticks, as shares of what full speed covers.
            w.targetDl8t / MoveFormula.FULL_SPEED_8, w.targetDl20t / 160.0, w.targetDl40t / 320.0
        };
    }
}
