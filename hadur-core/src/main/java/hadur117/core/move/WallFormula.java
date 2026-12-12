package hadur117.core.move;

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
        this.weights = new double[]{4, 2, 3, 2, 1.5, 1, 1, 0.5, 3, 1.5, 2, 1, 1};
    }

    @Override
    public double[] dataPointFromWave(Wave w, boolean aiming) {
        double[] wall = w.wallFeatures();
        double flight = w.targetDistance / w.bulletSpeed();
        return new double[]{
            Math.min(91.0, flight) / 91.0,
            ((double) w.targetVelocitySign * w.targetVelocity + 0.1) / 8.1,
            Math.sin(w.targetRelativeHeading),
            (Math.cos(w.targetRelativeHeading) + 1.0) / 2.0,
            (w.targetAccel / (w.targetAccel < 0 ? 2.0 : 1.0) + 1.0) / 2.0,
            Math.min(1.0, (double) w.targetVchangeTime / flight),
            Math.min(1.0, w.targetWallDistance),
            Math.min(1.0, w.targetRevWallDistance),
            Math.min(1.0, wall[0]),
            Math.min(1.0, wall[1]),
            wall[2],
            wall[3],
            Math.min(1.0, w.targetDl20t / 160.0)
        };
    }
}
