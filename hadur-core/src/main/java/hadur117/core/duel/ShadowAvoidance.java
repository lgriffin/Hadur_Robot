package hadur117.core.duel;

import hadur117.core.gun.ShadowValue;
import hadur117.core.move.OurBullet;
import hadur117.core.move.PlanInterval;
import hadur117.core.move.ShadowGain;
import hadur117.core.physics.Rules;
import java.awt.geom.Point2D;
import java.util.ArrayList;
import java.util.List;

/**
 * The duel's seam between movement and gun for GUN-7: what a firing angle's bullet would
 * save us, from the intervals movement publishes (MOVE-8). The gun and movement may not see
 * each other, so the duel, which owns both, builds the gun's {@link ShadowValue} from
 * movement's {@link PlanInterval}s and our bullets' shadow geometry ({@link ShadowGain}).
 *
 * <p>For each wave in the air with a published interval, a candidate bullet is fired from
 * where the gun will be, along the angle, at the tick the shot would leave; the share of the
 * interval it newly stops, taken of what was not stopped already, times the chance a bullet
 * fired inside the interval hits us ({@link PlanInterval#danger}, which the surf computed
 * with the shadows then in place), times the enemy bullet's damage, is what it saves. The
 * danger is taken as spread evenly over the part of the interval nothing yet stops. A wave
 * whose power came from an ambiguous split counts half, as the surf counts it (WAVE-3).</p>
 *
 * <p>One instance is reused: {@link #prepare} points it at the tick's plan. Work is bounded
 * by the number of published intervals, at most the surf's look-ahead (two waves).</p>
 */
final class ShadowAvoidance implements ShadowValue {

    private final double fieldWidth;
    private final double fieldHeight;
    private final List<PlanInterval> plan = new ArrayList<>();
    private Point2D.Double source = new Point2D.Double();
    private long fireTime;
    /** GUN-37: how many covering angles each published interval offers (0: none). */
    private int cover;

    /**
     * A seam for a battle field.
     *
     * @param fieldWidth the field's width, in px
     * @param fieldHeight the field's height, in px
     */
    ShadowAvoidance(double fieldWidth, double fieldHeight) {
        this.fieldWidth = fieldWidth;
        this.fieldHeight = fieldHeight;
    }

    /**
     * Points the seam at this tick's plan. Intervals on waves that have already passed the
     * place the shot would leave from are dropped: a bullet fired now cannot meet them.
     *
     * @param published movement's published intervals
     * @param from where the gun will be when the shot leaves, in px
     * @param now the present tick; the shot leaves on the next
     * @return this
     */
    ShadowAvoidance prepare(List<PlanInterval> published, Point2D.Double from, long now) {
        plan.clear();
        this.source = from;
        this.fireTime = now + 1;
        for (PlanInterval p : published) {
            // The wave's front has passed us: nothing of ours can meet it any more.
            if (p.wave.distanceTraveled(fireTime) > p.wave.sourceLocation.distance(from) + 18) continue;
            plan.add(p);
        }
        return this;
    }

    /**
     * GUN-37: sets how many covering angles each published interval offers the gun.
     *
     * @param perInterval 0 for none (the default), else the number of evenly spaced enemy
     *     firing angles across each interval that a candidate is aimed to stop
     */
    void setCover(int perInterval) {
        this.cover = Math.max(0, Math.min(MAX_COVER, perInterval));
    }

    /** GUN-37: the weight of a covering angle's saving, and the hit share it must keep. */
    private double coverWeight = 1.0;
    private double coverKeep;

    /**
     * GUN-37: sets how a covering angle is weighed.
     *
     * @param weight the share of its saving that counts, (0, 1]; out of range reads as 1
     * @param keep the least share of the gun's own hit chance it must keep, [0, 1]
     */
    void setCoverTrade(double weight, double keep) {
        this.coverWeight = weight > 0 && weight <= 1 ? weight : 1.0;
        this.coverKeep = keep > 0 ? Math.min(1.0, keep) : 0.0;
    }

    @Override
    public double coverWeight() {
        return coverWeight;
    }

    @Override
    public double coverKeep() {
        return coverKeep;
    }

    private double coverMaxPower;

    /**
     * GUN-37: limits covering angles to bullets up to this power.
     *
     * @param maxPower the heaviest power that gets covering angles, [0, 3]; 0 reads as any
     */
    void setCoverMaxPower(double maxPower) {
        this.coverMaxPower = maxPower > 0 ? Math.min(3.0, maxPower) : 0.0;
    }

    @Override
    public double coverMaxPower() {
        return coverMaxPower;
    }

    /** GUN-54: 0 for the evenly spaced covering angles, 1 for the interval's danger peak alone, 2 for both. */
    private int pick;
    private java.util.function.ToDoubleFunction<PlanInterval> peak;

    /**
     * GUN-54: sets whether a covering angle is aimed at where the enemy's gun most likely fired within each interval.
     *
     * @param mode 0 for the evenly spaced angles only (the default), 1 for the peak's angle in their place, 2 for the
     *     peak's angle as well as theirs
     * @param finder the firing angle of an interval's danger peak, NaN when there is none
     */
    void setCoverPick(int mode, java.util.function.ToDoubleFunction<PlanInterval> finder) {
        this.pick = finder == null ? 0 : Math.max(0, Math.min(2, mode));
        this.peak = finder;
    }

    /** The most covering angles one interval offers. */
    static final int MAX_COVER = 5;

    @Override
    public double[] coverAngles(double power) {
        if (cover == 0 || plan.isEmpty()) return NO_ANGLES;
        double[] out = new double[plan.size() * (cover + 1)];
        int n = 0;
        double speed = Rules.getBulletSpeed(power);
        for (PlanInterval p : plan) {
            if (pick > 0) {
                double at = peak.applyAsDouble(p);
                if (at == at) {
                    double a = coverAngle(p.wave.sourceLocation, p.wave.bulletSpeed(),
                        p.wave.distanceTraveled(fireTime), at, source, speed);
                    if (a == a) out[n++] = a;
                    if (pick == 1) continue;
                }
            }
            for (int i = 0; i < cover; i++) {
                double enemyAngle = p.low + (i + 0.5) / cover * (p.high - p.low);
                double a = coverAngle(p.wave.sourceLocation, p.wave.bulletSpeed(),
                    p.wave.distanceTraveled(fireTime), enemyAngle, source, speed);
                if (a == a) out[n++] = a;
            }
        }
        return n == out.length ? out : java.util.Arrays.copyOf(out, n);
    }

    /**
     * The angle to fire along so that our bullet meets an enemy bullet: both fly straight at
     * constant speed, so the meeting time solves a quadratic.
     *
     * @param enemySource where the enemy bullet was fired from, in px
     * @param enemySpeed its speed, px a tick
     * @param enemyTravelled how far it has flown when ours leaves, in px
     * @param enemyAngle its heading, an absolute bearing in radians
     * @param from where ours leaves from, in px
     * @param speed our bullet's speed, px a tick
     * @return the absolute bearing, or NaN when the two cannot meet after ours leaves
     */
    static double coverAngle(Point2D.Double enemySource, double enemySpeed, double enemyTravelled,
                             double enemyAngle, Point2D.Double from, double speed) {
        double dx = Math.sin(enemyAngle);
        double dy = Math.cos(enemyAngle);
        // The enemy bullet's place, relative to our muzzle, when our shot leaves.
        double ax = enemySource.x + enemyTravelled * dx - from.x;
        double ay = enemySource.y + enemyTravelled * dy - from.y;
        // |a + enemySpeed * t * d| = speed * t
        double qa = enemySpeed * enemySpeed - speed * speed;
        double qb = 2 * enemySpeed * (ax * dx + ay * dy);
        double qc = ax * ax + ay * ay;
        double t;
        if (Math.abs(qa) < 1e-9) {
            if (!(qb < 0)) return Double.NaN;
            t = -qc / qb;
        } else {
            double disc = qb * qb - 4 * qa * qc;
            if (!(disc >= 0)) return Double.NaN;
            double root = Math.sqrt(disc);
            double t1 = (-qb - root) / (2 * qa);
            double t2 = (-qb + root) / (2 * qa);
            double lo = Math.min(t1, t2);
            double hi = Math.max(t1, t2);
            t = lo > 0 ? lo : hi;
        }
        if (!(t > 0)) return Double.NaN;
        double mx = ax + enemySpeed * t * dx;
        double my = ay + enemySpeed * t * dy;
        double a = Math.atan2(mx, my);
        return a < 0 ? a + 2 * Math.PI : a;
    }

    @Override
    public boolean active() {
        return !plan.isEmpty();
    }

    @Override
    public double ceiling(double power) {
        double sum = 0;
        for (PlanInterval p : plan) sum += weight(p);
        return sum;
    }

    /** GUN-55: how much of the hit value the chance of being stopped takes away; 0 is off. */
    private double reach;

    /**
     * GUN-55: sets {@link #reachWeight()}.
     *
     * @param weight 0 (off, the default) to 1 (the hit value falls by the whole chance of being stopped first)
     */
    public void setCoverReach(double weight) {
        this.reach = weight > 0 ? Math.min(1.0, weight) : 0.0;
    }

    @Override
    public double reachWeight() {
        return reach;
    }

    @Override
    public double stopChance(double angle, double power) {
        OurBullet candidate = new OurBullet(fireTime, source, angle, power);
        double pass = 1.0;
        for (PlanInterval p : plan) {
            double[] shares = ShadowGain.shares(p, candidate, fieldWidth, fieldHeight);
            double remaining = 1 - shares[0];
            if (!(remaining > 1e-9) || !(shares[1] > 0)) continue;
            pass *= 1 - Math.min(1.0, shares[1] / remaining);
        }
        return 1 - pass;
    }

    @Override
    public double avoided(double angle, double power) {
        OurBullet candidate = new OurBullet(fireTime, source, angle, power);
        double sum = 0;
        for (PlanInterval p : plan) {
            double[] shares = ShadowGain.shares(p, candidate, fieldWidth, fieldHeight);
            double remaining = 1 - shares[0];
            if (!(remaining > 1e-9) || !(shares[1] > 0)) continue;
            sum += weight(p) * Math.min(1.0, shares[1] / remaining);
        }
        return sum;
    }

    /** The damage the enemy bullet would do us if the whole interval were its aim, with its chance. */
    private static double weight(PlanInterval p) {
        double damage = Rules.getBulletDamage(p.wave.bulletPower());
        return p.danger * damage * (p.wave.uncertain ? 0.5 : 1.0);
    }
}
