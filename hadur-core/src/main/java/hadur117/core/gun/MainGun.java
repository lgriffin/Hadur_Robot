package hadur117.core.gun;

import hadur117.core.model.*;
import hadur117.core.physics.*;
import hadur117.core.knn.*;
import hadur117.core.gun.*;
import hadur117.core.move.*;

import java.awt.geom.Point2D;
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
 * The same view learns in melee ({@code meleeOn}), which is why it is the only gun used
 * with several opponents.</p>
 *
 * <p>Angles are absolute Robocode bearings in radians: 0 is north (+y), increasing
 * clockwise. {@link GunController} calls {@link #aim} on the aiming tick and for the
 * main gun's virtual bullet.</p>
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

    /** GUN-54: extra lead, pixels at the target, along its way round; 0 is off. */
    private double leadPx = 0;
    /** GUN-54: extra lead in ticks of the target's sideways speed; 0 is off. */
    private double leadTicks = 0;

    /** GUN-58: the weight of the round-phase features in views made after the call; 0 is off. */
    private double phase = 0;

    /** GUN-58: sets {@link #phase}. */
    public void setPhase(double w) {
        this.phase = w;
    }

    /** GUN-56: an aim past the target's reach is chosen again among the reachable spots. */
    private boolean hold = false;

    /** GUN-56: see {@link #hold}. */
    public void setHold(boolean on) {
        this.hold = on;
    }

    /** GUN-55: factor on the aim's offset from head-on, capped at the escape angle; 0 is off. */
    private double stretch = 0;

    /** GUN-55: stretches every aim's offset from head-on by {@code f}, held to the escape angle. */
    public void setStretch(double f) {
        this.stretch = f;
    }

    /** GUN-54: shifts every aim along the target's way round by {@code px} plus {@code ticks} of its sideways speed. */
    public void setLead(double px, double ticks) {
        this.leadPx = px;
        this.leadTicks = ticks;
    }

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
        return aimFrom(w, view.nearestNeighbors(w, true), myNextLocation, currentTime, null);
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
        List<KdTree.Entry<TimestampedFiringAngle>> neighbors = view.nearestNeighbors(w, true);
        Scored sc = new Scored();
        double angle = aimFrom(w, neighbors, myNextLocation, currentTime, sc);
        return new Aimed(angle, sc.angles == null ? null : massOf(sc, w, myNextLocation));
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

    /** What {@link #aimFrom} scored, kept for GUN-7's mass. */
    private static final class Scored {
        double[] angles;
        double[] weights;
        boolean[] valid;
    }

    /** The scored neighbours' angles and weights as GUN-7's mass; null when none is usable. */
    private static ShadowAim.Mass massOf(Scored sc, Wave w, Point2D.Double myNextLocation) {
        int n = sc.angles.length;
        double[] angles = new double[n];
        double[] weights = new double[n];
        int used = 0;
        for (int i = 0; i < n; i++) {
            if (!sc.valid[i]) continue;
            angles[used] = sc.angles[i];
            weights[used++] = sc.weights[i];
        }
        if (used == 0) return null;
        return ShadowAim.Mass.kernel(java.util.Arrays.copyOf(angles, used),
            java.util.Arrays.copyOf(weights, used),
            2.0 * DiaUtils.botWidthAimAngle(myNextLocation.distance(w.targetLocation)));
    }

    /** NG-2: the learned recall density for {@link #recallWave}, blended into the candidates' density; null: off. */
    double[] recall;
    Wave recallWave;

    /**
     * NG-2: a candidate's kernel density as a share of the view's total weight per target-width of guess-factor bins,
     * plus the learned density's share at the candidate's bin (weight {@code wt}).
     */
    static double recallBlend(double density, double totalWeight, double gfPlain, double bandwidth, double mea,
                              double[] learned, double wt) {
        double nb = bandwidth / mea / 0.04 + 1;
        double share = totalWeight > 0 ? density / (totalWeight * nb) : 0;
        int b = (int) Math.round((gfPlain + 1.2) / 0.04);
        double l = b >= 0 && b < learned.length ? learned[b] : 0;
        return share + wt * l;
    }

    private double aimFrom(Wave w, List<KdTree.Entry<TimestampedFiringAngle>> neighbors,
                           Point2D.Double myNextLocation, long currentTime, Scored keep) {
        int numScans = neighbors.size();
        double[] firingAngles = new double[numScans];
        boolean[] valid = new boolean[numScans];
        // ADAPT-3: a seeded neighbour counts for its seed's weight, a live one for 1.
        double[] weights = new double[numScans];
        boolean seeded = false;

        for (int i = 0; i < numScans; i++) {
            weights[i] = neighbors.get(i).value.weight();
            seeded |= weights[i] != 1.0;
            // RES-4: a faded seed is no longer a candidate angle.
            if (!(weights[i] > 0)) continue;
            Point2D.Double dispVector = neighbors.get(i).value.displacementVector;
            // Play the neighbour's movement forward from the target's state at the wave's
            // fire time, plus the ticks since then and the one until our bullet leaves,
            // until a bullet from our next position meets it. "Blind": the replay is a
            // straight line and ignores walls, hence the field test below.
            Point2D.Double projected = w.projectLocationBlind(
                myNextLocation, dispVector, currentTime);
            // A robot's centre stays 18 px inside the walls; a point outside can't happen.
            if (battleField.rectangle.contains(projected)) {
                firingAngles[i] = DiaUtils.absoluteBearing(myNextLocation, projected);
                valid[i] = true;
            }
        }

        if (hold) dropUnreachable(w, myNextLocation, firingAngles, valid);

        double bestAngle = 0;
        double bestDensity = Double.NEGATIVE_INFINITY;
        double[] densities = (spread && (peakK > 1 || sampleT > 0)) || hold ? new double[numScans] : null;
        // Twice the target's angular half-width (18 px over the distance): about one robot
        // width, so angles that would hit the same robot support each other.
        double bandwidth = 2.0 * DiaUtils.botWidthAimAngle(
            myNextLocation.distance(w.targetLocation));

        double[] learned = recall != null && recallWave == w ? recall : null;
        double totalWeight = 0;
        if (learned != null) for (int i = 0; i < numScans; i++) if (valid[i]) totalWeight += weights[i];
        double mea = w.maxEscapeAngle();
        for (int x = 0; x < numScans; x++) {
            if (!valid[x]) continue;
            double xAngle = firingAngles[x];
            // With seeds in play a candidate also counts its own weight, so a half-weight seed
            // never outranks the live sample it agrees with. All-live views skip this, and
            // score exactly as 1.20 did.
            double density = seeded ? weights[x] : 0;
            for (int y = 0; y < numScans; y++) {
                if (x != y && valid[y]) {
                    // Candidates are absolute bearings; take the short way round.
                    double ux = Angles.normalRelativeAngle(
                        xAngle - firingAngles[y]) / bandwidth;
                    density += weights[y] * Math.exp(-0.5 * ux * ux);
                }
            }
            if (learned != null && mea > 0) {
                double gf = w.orbitDirection * Angles.normalRelativeAngle(xAngle - w.absBearing) / mea;
                density = recallBlend(density + (seeded ? 0 : weights[x]), totalWeight, gf, bandwidth, mea, learned,
                    GunController.RECALL_WT);
            }
            if (densities != null) densities[x] = density;
            if (density > bestDensity) {
                bestAngle = xAngle;
                bestDensity = density;
            }
        }

        if (keep != null) {
            keep.angles = firingAngles;
            keep.weights = weights;
            keep.valid = valid;
        }
        // No candidate was valid: every neighbour faded or projected off the field.
        if (bestDensity == Double.NEGATIVE_INFINITY) return w.absBearing;
        if (!spread) {
            // GUN-36: the best candidate stands.
        } else if (sampleT > 0) {
            bestAngle = sampleAngle(firingAngles, valid, densities, bestDensity, w.fireTime, bestAngle);
        } else if (densities != null) {
            bestAngle = pickPeak(firingAngles, valid, densities, bandwidth, w.fireTime, bestAngle);
        }
        if (hold && densities != null) bestAngle = holdInside(w, myNextLocation, firingAngles, valid, densities, bestAngle);
        if (stretch > 0) {
            // From the line to the target now (the wave's own bearing is from where it was fired, ticks ago).
            double centre = holdEnemy != null ? DiaUtils.absoluteBearing(myNextLocation, holdEnemy) : w.absBearing;
            double off = Angles.normalRelativeAngle(bestAngle - centre) * stretch;
            double cap = w.maxEscapeAngle();
            if (cap > 0) off = Math.max(-cap, Math.min(cap, off));
            bestAngle = centre + off;
        }
        if (leadPx != 0 || leadTicks != 0) {
            double lat = Math.abs(w.targetVelocity * Math.sin(w.targetRelativeHeading));
            double dist = Math.max(50, myNextLocation.distance(w.targetLocation));
            bestAngle += w.orbitDirection * (leadPx + leadTicks * lat) / dist;
        }
        return Angles.normalAbsoluteAngle(bestAngle);
    }

    /** GUN-56: where the target is now (last scan), set before each aim; the hold's reach is measured round it. */
    private Point2D.Double holdEnemy;

    /** GUN-56: the target's latest position, the centre of the spots it can still reach. */
    public void setHoldEnemy(Point2D.Double p) {
        this.holdEnemy = p;
    }

    /**
     * GUN-56: the bearing from {@code me} to the target now and the most the target can get off it before the
     * bullet arrives: the classic escape angle plus half its body. Null when the hold is off or there is no scan.
     */
    private double[] reach(Wave w, Point2D.Double me) {
        if (!hold || holdEnemy == null) return null;
        double centre = DiaUtils.absoluteBearing(me, holdEnemy);
        double lim = w.maxEscapeAngle() + DiaUtils.botWidthAimAngle(me.distance(holdEnemy));
        return new double[] {centre, lim};
    }

    /**
     * GUN-56: candidates past what the target can reach stop counting, here and for GUN-7's choice among the
     * candidates; when none is reachable they all stay and {@link #holdInside} takes the edge.
     */
    private void dropUnreachable(Wave w, Point2D.Double me, double[] angles, boolean[] valid) {
        double[] r = reach(w, me);
        if (r == null) return;
        boolean[] keep = new boolean[valid.length];
        boolean any = false;
        for (int i = 0; i < valid.length; i++) {
            if (!valid[i]) continue;
            if (Math.abs(Angles.normalRelativeAngle(angles[i] - r[0])) <= r[1]) {
                keep[i] = true;
                any = true;
            }
        }
        if (any) System.arraycopy(keep, 0, valid, 0, valid.length);
    }

    /** GUN-56: whether the hold is on and {@code angle} is past what the target can reach. */
    boolean pastReach(Wave w, Point2D.Double me, double angle) {
        double[] r = reach(w, me);
        return r != null && Math.abs(Angles.normalRelativeAngle(angle - r[0])) > r[1];
    }

    /** GUN-56: an angle past the reach goes back to the strongest candidate inside it (the edge when none is). */
    private double holdInside(Wave w, Point2D.Double me, double[] angles, boolean[] valid,
                              double[] densities, double best) {
        double[] r = reach(w, me);
        if (r == null) return best;
        double off = Angles.normalRelativeAngle(best - r[0]);
        if (Math.abs(off) <= r[1]) return best;
        double pick = Double.NaN;
        double pickDensity = Double.NEGATIVE_INFINITY;
        for (int i = 0; i < angles.length; i++) {
            if (!valid[i]) continue;
            if (Math.abs(Angles.normalRelativeAngle(angles[i] - r[0])) <= r[1] && densities[i] > pickDensity) {
                pick = angles[i];
                pickDensity = densities[i];
            }
        }
        if (pick == pick) return pick;
        return r[0] + Math.signum(off) * r[1];
    }

    /**
     * GUN-34: the strongest {@link #peakK} candidates at least one bandwidth apart, then one of them by density
     * weight, keyed by the wave's fire time.
     */
    double pickPeak(double[] angles, boolean[] valid, double[] densities, double bandwidth,
                            long fireTime, double best) {
        double[] peakAngle = new double[peakK];
        double[] peakWeight = new double[peakK];
        int peaks = 0;
        boolean[] taken = new boolean[angles.length];
        while (peaks < peakK) {
            int top = -1;
            for (int i = 0; i < angles.length; i++) {
                if (!valid[i] || taken[i]) continue;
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
    double sampleAngle(double[] angles, boolean[] valid, double[] densities, double bestDensity,
                       long fireTime, double best) {
        if (!(bestDensity > 0)) return best;
        double inv = 1.0 / sampleT;
        double[] p = new double[angles.length];
        double total = 0;
        for (int i = 0; i < angles.length; i++) {
            if (!valid[i]) continue;
            p[i] = Math.pow(Math.max(densities[i], 0) / bestDensity, inv);
            total += p[i];
        }
        if (!(total > 0)) return best;
        double u = unitDraw(fireTime) * total;
        for (int i = 0; i < angles.length; i++) {
            if (!valid[i]) continue;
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
        return new KnnView<TimestampedFiringAngle>(new GunFormula(enemiesTotal, phase))
            .setK(kSize).setKDivisor(kDivisor)
            .visitsOn().virtualWavesOn().meleeOn()
            .setName(VIEW_NAME);
    }

    /** The main view's key in a {@link GunController} view map. */
    public static String viewName() {
        return VIEW_NAME;
    }
}
