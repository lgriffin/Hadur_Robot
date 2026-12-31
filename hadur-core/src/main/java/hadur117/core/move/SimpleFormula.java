package hadur117.core.move;

import static hadur117.core.knn.WaveFeatures.*;

import hadur117.core.knn.DistanceFormula;
import hadur117.core.model.Wave;

/**
 * The simplest danger space: bullet flight time, lateral velocity and acceleration, equally
 * weighted.
 *
 * <p>{@link MoveController}'s "simple" view is built on it. That view has no hit-rate
 * thresholds, so it is the one view a stranger's surf starts with (DIAL-1); every other
 * view waits until the enemy's hit rate on us clears its threshold. A stored surf sample keeps this formula's lateral-velocity value in
 * its own slot (index 11 of {@link MoveController#SAMPLE_WIDTH}), because it is not one of
 * {@link FlattenerFormula}'s dimensions.</p>
 *
 * <p>Credit: parts of this class (names, settings and a few statements) follow Diamond 1.8.22 by Voidious,
 * zlib licence. The rest is our own code.</p>
 */
public class SimpleFormula extends DistanceFormula {

    /** Sets the three dimension weights, all 1. */
    public SimpleFormula() {
        super(1, 1, 1);
    }

    /**
     * The three-value point for enemy wave {@code w}, each value in about [0, 1].
     *
     * @param w an enemy wave, fired at us
     * @param aiming unused: the surf uses the same point whether it is logging or searching
     * @return a new array of three values
     */
    @Override
    public double[] dataPointFromWave(Wave w, boolean aiming) {
        return new double[] {flight(w), speedAcross(w), acceleration(w)};
    }
}
