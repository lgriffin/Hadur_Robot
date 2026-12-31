package hadur117.core.move;

import static hadur117.core.knn.WaveFeatures.*;

import hadur117.core.knn.DistanceFormula;
import hadur117.core.model.Wave;

/**
 * MOVE-109: the feature space of a hit view that reads our walls the way the strong learning guns
 * do. Beside the speed, heading and timing of {@link MoveFormula} it holds the in-field escape angle
 * and the wall-stick bend ahead and behind, which those guns segment on and the other views cannot see.
 *
 * <p>Dimensions, in order: bullet flight time, speed, lateral and advancing components of our heading
 * relative to the shooter, acceleration, time since our velocity last changed, room to the wall on the
 * orbit ahead and behind, in-field escape angle ahead and behind, wall-stick bend ahead and behind, and
 * how far we moved in the last 20 ticks.</p>
 */
public class WallFormula extends DistanceFormula {

    /** Sets the thirteen dimension weights. */
    public WallFormula() {
        super(4, 2, 3, 2, 1.5, 1, 1, 0.5, 3, 1.5, 2, 1, 1);
    }

    @Override
    public double[] dataPointFromWave(Wave w, boolean aiming) {
        double[] wall = w.wallFeatures();
        return new double[] {
            flight(w), speed(w), headingAcross(w), headingAway(w), acceleration(w),
            sinceSpeedChange(w), roomAhead(w), roomBehind(w),
            atMostOne(wall[0]), atMostOne(wall[1]), wall[2], wall[3],
            atMostOne(w.targetDl20t / 160.0)
        };
    }
}
