package hadur117.core.gun;

import static hadur117.core.knn.WaveFeatures.*;

import hadur117.core.knn.DistanceFormula;
import hadur117.core.model.Wave;
import hadur117.core.physics.BattleField;
import java.util.Arrays;

/**
 * The main gun's feature space: ten features of the target's situation when a gun wave
 * was fired, each scaled to about [0, 1].
 *
 * <p>The features, in order (weights in brackets), all read from the {@link Wave}, whose
 * target is the enemy and whose source is us:</p>
 * <ol start="0">
 * <li>Bullet flight time: distance over bullet speed, in ticks, capped at 91 and divided
 *     by 91 [3].</li>
 * <li>Speed: the target's speed in px/tick (0 to 8) plus 0.1, over 8.1 [4].</li>
 * <li>Lateral share of its heading: the sine of its heading relative to the line from us,
 *     0 moving straight toward or away, 1 moving square across [3].</li>
 * <li>Advancing or retreating: that angle's cosine, mapped to [0, 1]; 1 is straight away
 *     from us, 0 straight at us [2].</li>
 * <li>Acceleration: speed change in px/tick per tick. Robocode accelerates by 1 and
 *     brakes by 2, so braking is halved to put both in [-1, 1], then mapped to [0, 1] [2].</li>
 * <li>Wall ahead: how far the target could orbit us in its direction of travel, at its
 *     present distance, before leaving the field, as a fraction of the maximum escape
 *     angle, capped at 1 [4].</li>
 * <li>Wall behind: the same against its direction of travel [2].</li>
 * <li>Time since its speed last changed by more than 0.5, over the flight time, capped at
 *     1 [3].</li>
 * <li>Virtuality: 0 for a wave that carried a real bullet (and for an aiming query); for a
 *     virtual wave, the ticks since our last real bullet or until the gun is next cool,
 *     whichever is fewer, over 8 (capped at 1 only before our first shot). Waves fired
 *     close to a real bullet so look most like one [2].</li>
 * <li>Crowd: the square root of (opponents alive - 1) / (opponents at the start - 1), so 1
 *     at a melee's start and 0 with one left; always 0 in a duel [2].</li>
 * </ol>
 *
 * <p>The first ten values of a gun seed sample are this point
 * ({@link GunController#SAMPLE_WIDTH}); {@link AntiSurferFormula} uses the first nine.</p>
 */
public class GunFormula extends DistanceFormula {

    /** What the ten features count for, in the order above. */
    private static final double[] TEN = {3, 4, 3, 2, 2, 4, 2, 3, 2, 2};
    /** GUN-62: a target this far from every wall, px, or farther reads 1. */
    private static final double FAR_FROM_WALLS = 300.0;

    /** How many opponents could have left since the battle started, at least 1. */
    private final int couldLeave;
    /** GUN-62: the field whose walls the eleventh feature measures to; null without that feature. */
    private final BattleField walls;

    /**
     * The main gun's formula.
     *
     * @param enemiesTotal the opponents at the start of the battle
     */
    public GunFormula(int enemiesTotal) {
        this(enemiesTotal, 0, null);
    }

    /**
     * GUN-62: the main gun's formula with an eleventh feature, the target's distance to the nearest wall (over 300 px,
     * capped at 1), at {@code wallWeight}. With a weight of 0 or less it is the ten-feature formula.
     *
     * @param enemiesTotal the opponents at the start of the battle
     * @param wallWeight the weight of the wall-distance feature, 0 for none
     * @param field the battlefield, for the wall distance
     */
    public GunFormula(int enemiesTotal, double wallWeight, BattleField field) {
        super(wallWeight > 0 ? with(TEN, wallWeight) : TEN.clone());
        couldLeave = Math.max(enemiesTotal - 1, 1);
        walls = wallWeight > 0 ? field : null;
    }

    @Override
    public double[] dataPointFromWave(Wave w, boolean aiming) {
        double[] ten = {
            flight(w), speed(w), headingAcross(w), headingAway(w), acceleration(w),
            roomAhead(w), roomBehind(w), sinceSpeedChange(w), virtuality(w, aiming), crowd(w)
        };
        return walls == null ? ten : with(ten, fromWalls(w));
    }

    private double crowd(Wave w) {
        return Math.sqrt((double) (w.enemiesAlive - 1) / couldLeave);
    }

    private double fromWalls(Wave w) {
        double acrossRoom = Math.min(w.targetLocation.x, walls.width - w.targetLocation.x);
        double upRoom = Math.min(w.targetLocation.y, walls.height - w.targetLocation.y);
        return atMostOne(Math.max(0.0, Math.min(acrossRoom, upRoom)) / FAR_FROM_WALLS);
    }

    /** A copy of {@code values} with {@code last} after them. */
    private static double[] with(double[] values, double last) {
        double[] longer = Arrays.copyOf(values, values.length + 1);
        longer[values.length] = last;
        return longer;
    }
}
