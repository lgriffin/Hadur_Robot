package hadur117.core.gun;

import static hadur117.core.knn.WaveFeatures.*;

import hadur117.core.knn.DistanceFormula;
import hadur117.core.model.Wave;
import java.util.Arrays;

/**
 * The anti-surfer views' feature space: the first nine features of {@link GunFormula},
 * computed the same way, without the melee crowd feature, plus three GUN-2 features aimed
 * squarely at a wave surfer: ticks since its last velocity reversal, its 20-tick
 * displacement and its orbit-direction changes over the last 40 ticks. The weights match the
 * main gun's for the first nine, except virtuality, which counts half as much (1 against 2);
 * the three new features start at a modest weight (2 each), between the main features and
 * virtuality.
 *
 * <p>A gun seed sample's first nine values are the first nine of this point, which is why
 * {@link GunController#seed} can still hand an old (pre-R3) seed sample to this view: the
 * three new features have no data in a sample recorded before GUN-2 and are seeded at
 * {@link #NEUTRAL_NEW_FEATURE} instead of guessed (see {@code GunController.seed}).</p>
 */
public class AntiSurferFormula extends DistanceFormula {

    /** How many of this formula's features a pre-R3 gun seed sample can supply. */
    public static final int LEGACY_FEATURES = 9;
    /** GUN-2: the value a legacy seed sample gives the three new features, the middle of [0, 1]. */
    public static final double NEUTRAL_NEW_FEATURE = 0.5;
    /** GUN-2: this many orbit-direction changes in 40 ticks, or more, read 1. */
    private static final double MAX_ORBIT_CHANGES = 8.0;
    /** GUN-2: the 20-tick displacement is capped over roughly the most a robot can cover in 20 ticks. */
    private static final double MAX_DL20 = 160.0;
    /**
     * GUN-50 test switch: a thirteenth attribute, our real shots since our last hit on the
     * target (over {@link #MAX_SHOTS_SINCE_HIT}, capped at 1). A surfer learns from our hits,
     * so how long its data has gone without one keys what it does next. Off by default.
     */
    public static final boolean SINCE_HIT_INPUT = false;
    private static final double MAX_SHOTS_SINCE_HIT = 16.0;
    private static final double SINCE_HIT_WEIGHT = 2;

    /** The anti-surfer formula, with its twelve weights. */
    public AntiSurferFormula() {
        super(SINCE_HIT_INPUT
            ? new double[] {3, 4, 3, 2, 2, 4, 2, 3, 1, 2, 2, 2, SINCE_HIT_WEIGHT}
            : new double[] {3, 4, 3, 2, 2, 4, 2, 3, 1, 2, 2, 2});
    }

    /** {@inheritDoc} See {@link GunFormula} for what the first nine values mean. */
    @Override
    public double[] dataPointFromWave(Wave w, boolean aiming) {
        double[] point = {
            flight(w), speed(w), headingAcross(w), headingAway(w), acceleration(w),
            roomAhead(w), roomBehind(w), sinceSpeedChange(w), virtuality(w, aiming),
            // GUN-2: what gives a wave surfer away: when it last reversed, how far it got in
            // 20 ticks, and how often it changed its orbit direction in 40.
            sinceReversal(w),
            atMostOne(w.targetDl20t / MAX_DL20),
            atMostOne(w.targetOrbitChanges40 / MAX_ORBIT_CHANGES)
        };
        if (SINCE_HIT_INPUT) {
            point = Arrays.copyOf(point, 13);
            point[12] = atMostOne(w.shotsSinceHit / MAX_SHOTS_SINCE_HIT);
        }
        return point;
    }
}
