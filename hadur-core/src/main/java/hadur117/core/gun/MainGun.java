package hadur117.core.gun;

import hadur117.core.model.*;
import hadur117.core.physics.*;
import hadur117.core.knn.*;
import hadur117.core.gun.*;
import hadur117.core.move.*;

import java.awt.geom.Point2D;
import java.util.Arrays;
import java.util.List;

/**
 * The main gun: a KNN displacement-vector gun with a kernel-density choice of angle.
 *
 * <p>Each past wave in its view stores where the target went as a displacement vector: its
 * average movement per tick while the wave was in flight, in a frame turned to the target's
 * heading and mirrored by its orbit direction (see {@link Wave#displacementVector}). To
 * aim, the gun finds the waves most like the present one, replays each neighbour's vector
 * from the target's position and heading when the wave was made (normally this tick's
 * scan) until a bullet fired from our next position would reach it, and takes the bearing
 * to each projected point. It fires at the neighbour
 * angle with the most other neighbour angles near it.</p>
 *
 * <p>Replaying movement rather than a guess factor keeps the field's walls in the
 * picture: a projected point outside the field is an impossible outcome and is dropped.
 * The same view learns in melee ({@link KnnView#learnsVisits}), which is why it is the only gun used
 * with several opponents.</p>
 *
 * <p>Angles are absolute Robocode bearings in radians: 0 is north (+y), increasing
 * clockwise. {@link GunController} calls {@link #aim} on the aiming tick and for the
 * main gun's virtual bullet.</p>
 *
 * <p>Credit: parts of this class (names, settings and a few statements) follow Diamond 1.8.22 by Voidious,
 * zlib licence. The rest is our own code.</p>
 */
public class MainGun {

    private static final String VIEW_NAME = "Main";
    /** The most neighbours one aim uses. */
    public static final int K_SIZE = 100;
    /** One neighbour per ten points in the view, up to {@link #K_SIZE}. */
    public static final int K_DIVISOR = 10;

    private int kSize = K_SIZE;
    private int kDivisor = K_DIVISOR;
    /** GUN-34: the density peaks a shot picks among; 1 is the best peak only. */
    private int peakK = 1;
    /** GUN-35: the sampling temperature over the candidates' density; 0 aims at the best only. */
    private double sampleT = 0;
    /** GUN-36: false makes this aim deterministic (the best candidate), whatever peak-k and sample-t say. */
    private boolean spread = true;

    /** GUN-36: whether this aim may spread its fired angle (peak-k, sample-t); false gives the best candidate. */
    public void setSpread(boolean on) {
        this.spread = on;
    }

    /**
     * GUN-34: picks among the {@code k} strongest density peaks at least one bandwidth apart, by weight, with a
     * per-wave key, so a surfer that learns where our shots go learns a wider spread.
     *
     * @param k the peaks to pick among, 1 for the best only
     */
    public void setPeakK(int k) {
        this.peakK = Math.max(1, k);
    }

    /** GUN-35: the sampling temperature (0: best angle). */
    public double sampleT() {
        return sampleT;
    }

    /**
     * GUN-35: draws the shot from the candidates themselves with weight {@code (density / best) ^ (1 / t)}, keyed
     * by the wave's fire time, so only the high-density mass can be picked and a surfer has no single angle to
     * learn. It takes the place of {@link #setPeakK} when on.
     *
     * @param t the temperature, 0 for the best candidate only
     */
    public void setSampleT(double t) {
        this.sampleT = Math.max(0, t);
    }

    /**
     * CONF-2: the neighbours one aim uses ({@code gun.k}) and the points per neighbour ({@code gun.k-div}), for
     * views made after the call.
     *
     * @param k the most neighbours
     * @param divisor the points in the view per neighbour
     */
    public void setNeighbours(int k, int divisor) {
        this.kSize = k;
        this.kDivisor = divisor;
    }

    /** For the field test on projected points (the rectangle is inset 18 px, half a robot). */
    private final BattleField battleField;

    /**
     * The main gun for a field.
     *
     * @param battleField the battle field, whose inset rectangle bounds where a robot can be
     */
    public MainGun(BattleField battleField) {
        this.battleField = battleField;
    }

    /** The gun's name in the logs. */
    public String getLabel() {
        return "Main Gun";
    }

    /**
     * The absolute bearing to fire along, in radians.
     *
     * <p>Each neighbour's projected angle is a candidate. A candidate's score is the sum over
     * the other valid neighbours of {@code weight * exp(-u^2 / 2)}, a Gaussian kernel with
     * {@code u} the angle between them in units of the bandwidth; the bandwidth is twice
     * {@code 18 / distance}, about the target's angular width. The best-scoring candidate
     * wins; the first on a tie.</p>
     *
     * @param w the gun wave for the shot, fired from our present position
     * @param view the main view for the target
     * @param myNextLocation where we will be when the bullet leaves, the next tick
     * @param currentTime the present tick
     * @return the winning bearing in [0, 2pi), or {@code w.absBearing} (head-on from the
     *     wave's source, as {@code atan2} gives it) when the view is empty or no neighbour
     *     gives a usable angle
     */
    public double aim(Wave w, KnnView<TimestampedFiringAngle> view,
                      Point2D.Double myNextLocation, long currentTime) {
        if (view.size() == 0) return w.absBearing;
        return choose(w, replay(w, view.nearestNeighbors(w, true), myNextLocation, currentTime),
            bandwidth(w, myNextLocation));
    }

    /**
     * GUN-7: {@link #aim} and the probability mass of the same aim, from one neighbour
     * search: the angle is exactly {@code aim}'s, and the mass is the kernel density of the
     * neighbours that {@code aim} scored (valid ones, with their weights).
     *
     * @param w the gun wave for the shot
     * @param view the main view for the target
     * @param myNextLocation where we will be when the bullet leaves, the next tick
     * @param currentTime the present tick
     * @return the angle and the mass; the mass is null when no neighbour is usable, in which
     *     case the angle is head-on
     */
    public Aimed aimWithMass(Wave w, KnnView<TimestampedFiringAngle> view,
                             Point2D.Double myNextLocation, long currentTime) {
        if (view.size() == 0) return new Aimed(w.absBearing, null);
        Candidates c = replay(w, view.nearestNeighbors(w, true), myNextLocation, currentTime);
        double bandwidth = bandwidth(w, myNextLocation);
        return new Aimed(choose(w, c, bandwidth),
            c.count == 0 ? null : ShadowAim.Mass.kernel(c.bearings, c.weights, bandwidth));
    }

    /** An angle and the mass behind it, see {@link #aimWithMass}. */
    public static final class Aimed {
        /** The bearing to fire along, absolute radians. */
        public final double angle;
        /** The probability mass over firing angles, or null when none. */
        public final ShadowAim.Mass mass;

        Aimed(double angle, ShadowAim.Mass mass) {
            this.angle = angle;
            this.mass = mass;
        }
    }

    /** The bearings one aim chooses from, one for each neighbour whose movement stays on the field. */
    private static final class Candidates {
        double[] bearings;
        /** What each neighbour's own opinion counts for: 1, or its seed's weight (ADAPT-3). */
        double[] weights;
        int count;
        /** Whether any neighbour, usable or not, was a seed that does not count in full. */
        boolean seeded;
    }

    /**
     * Plays each neighbour's movement on from where the target was at the wave's fire time, up to the
     * tick a bullet fired from our next position meets it, and keeps the bearings of the places where a
     * robot can be. The replay runs in a straight line and does not see the walls itself.
     */
    private Candidates replay(Wave w, List<KdTree.Entry<TimestampedFiringAngle>> neighbors,
                              Point2D.Double muzzle, long currentTime) {
        Candidates c = new Candidates();
        c.bearings = new double[neighbors.size()];
        c.weights = new double[neighbors.size()];
        for (KdTree.Entry<TimestampedFiringAngle> n : neighbors) {
            double weight = n.value.weight();
            c.seeded |= weight != 1.0;
            // RES-4: a faded seed is no longer a candidate angle.
            if (!(weight > 0)) continue;
            Point2D.Double met = w.projectLocationBlind(muzzle, n.value.displacementVector, currentTime);
            if (!battleField.rectangle.contains(met)) continue;
            c.bearings[c.count] = DiaUtils.absoluteBearing(muzzle, met);
            c.weights[c.count++] = weight;
        }
        c.bearings = Arrays.copyOf(c.bearings, c.count);
        c.weights = Arrays.copyOf(c.weights, c.count);
        return c;
    }

    /** Twice the target's angular half-width: bearings that would hit the same robot back each other. */
    private static double bandwidth(Wave w, Point2D.Double muzzle) {
        return 2.0 * DiaUtils.botWidthAimAngle(muzzle.distance(w.targetLocation));
    }

    /**
     * How much the other candidates back candidate {@code i}, each by a bell curve of the angle between
     * them. With seeds about it also counts its own weight, so that a half-weight seed never outranks the
     * live sample it agrees with; views with none skip that and score as 1.20 did.
     */
    private static double backing(Candidates c, int i, double bandwidth) {
        double sum = c.seeded ? c.weights[i] : 0;
        for (int other = 0; other < c.count; other++) {
            if (other == i) continue;
            double gap = Angles.normalRelativeAngle(c.bearings[i] - c.bearings[other]) / bandwidth;
            sum += c.weights[other] * Math.exp(-0.5 * gap * gap);
        }
        return sum;
    }

    private double choose(Wave w, Candidates c, double bandwidth) {
        // Every neighbour faded, or left the field.
        if (c.count == 0) return w.absBearing;
        double[] backing = new double[c.count];
        int best = -1;
        for (int i = 0; i < c.count; i++) {
            backing[i] = backing(c, i, bandwidth);
            if (backing[i] > (best < 0 ? Double.NEGATIVE_INFINITY : backing[best])) best = i;
        }
        if (best < 0) return w.absBearing;
        double bearing = c.bearings[best];
        // GUN-36: with spread off the best candidate stands.
        if (spread && sampleT > 0) {
            bearing = sampleAngle(c.bearings, backing, backing[best], w.fireTime, bearing);
        } else if (spread && peakK > 1) {
            bearing = pickPeak(c.bearings, backing, bandwidth, w.fireTime, bearing);
        }
        return Angles.normalAbsoluteAngle(bearing);
    }

    /**
     * GUN-34: the strongest {@link #peakK} candidates at least one bandwidth apart, then one of them by density
     * weight, keyed by the wave's fire time.
     */
    double pickPeak(double[] angles, double[] densities, double bandwidth, long fireTime, double best) {
        double[] peakAngle = new double[peakK];
        double[] peakWeight = new double[peakK];
        int peaks = 0;
        boolean[] taken = new boolean[angles.length];
        while (peaks < peakK) {
            int top = -1;
            for (int i = 0; i < angles.length; i++) {
                if (taken[i]) continue;
                if (top < 0 || densities[i] > densities[top]) top = i;
            }
            if (top < 0) break;
            taken[top] = true;
            boolean apart = true;
            for (int p = 0; p < peaks; p++) {
                if (Math.abs(Angles.normalRelativeAngle(angles[top] - peakAngle[p])) < bandwidth) apart = false;
            }
            if (!apart) continue;
            peakAngle[peaks] = angles[top];
            peakWeight[peaks++] = Math.max(densities[top], 1e-9);
        }
        if (peaks < 2) return best;
        double total = 0;
        for (int p = 0; p < peaks; p++) total += peakWeight[p];
        double u = unitDraw(fireTime) * total;
        for (int p = 0; p < peaks; p++) {
            u -= peakWeight[p];
            if (u <= 0) return peakAngle[p];
        }
        return peakAngle[peaks - 1];
    }

    /**
     * GUN-35: one candidate drawn with weight {@code (density / best) ^ (1 / sampleT)}, keyed by the fire time.
     */
    double sampleAngle(double[] angles, double[] densities, double bestDensity, long fireTime, double best) {
        if (!(bestDensity > 0)) return best;
        double inv = 1.0 / sampleT;
        double[] p = new double[angles.length];
        double total = 0;
        for (int i = 0; i < angles.length; i++) {
            p[i] = Math.pow(Math.max(densities[i], 0) / bestDensity, inv);
            total += p[i];
        }
        if (!(total > 0)) return best;
        double u = unitDraw(fireTime) * total;
        for (int i = 0; i < angles.length; i++) {
            u -= p[i];
            if (u <= 0) return angles[i];
        }
        return best;
    }

    /** A fixed mix of the fire time in [0, 1), so a pick repeats on a replay but not in a way the enemy can read. */
    static double unitDraw(long fireTime) {
        long h = (fireTime + 0x632BE59BD9B4E019L) * 0x9E3779B97F4A7C15L;
        h ^= h >>> 31;
        h *= 0xBF58476D1CE4E5B9L;
        h ^= h >>> 29;
        return (h >>> 11) * 0x1.0p-53;
    }

    /**
     * A new main view: the {@link GunFormula} space, k up to 100 at one neighbour per ten
     * points, learning from every wave, virtual waves and melee waves included. It sets no
     * size cap of its own, so it keeps {@link KnnView#DEFAULT_MAX_DATA_POINTS} (RES-2).
     *
     * @param enemiesTotal the opponents at the start of the battle, for the crowd feature
     * @return the view, named {@link #viewName()}
     */
    public KnnView<TimestampedFiringAngle> createView(int enemiesTotal) {
        return createView(enemiesTotal, 0, null);
    }

    /**
     * As {@link #createView(int)}, with GUN-62's wall-distance feature at {@code wallWeight} (0 for the ten-feature view).
     *
     * @param enemiesTotal the opponents at the start of the battle, for the crowd feature
     * @param wallWeight the weight of the wall-distance feature, 0 for none
     * @param field the battlefield, for the wall distance
     * @return the view, named {@link #viewName()}
     */
    public KnnView<TimestampedFiringAngle> createView(int enemiesTotal, double wallWeight, BattleField field) {
        return new KnnView<TimestampedFiringAngle>(VIEW_NAME, new GunFormula(enemiesTotal, wallWeight, field))
            .closest(kSize, kDivisor).learnsVisits(true, true);
    }

    /** The main view's key in a {@link GunController} view map. */
    public static String viewName() {
        return VIEW_NAME;
    }
}
