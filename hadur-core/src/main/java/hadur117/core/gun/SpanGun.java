package hadur117.core.gun;

import hadur117.core.model.Wave;
import hadur117.core.physics.Angles;
import hadur117.core.physics.DiaUtils;

import java.awt.geom.Point2D;
import java.util.ArrayDeque;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * GUN-63: the span gun. Every gun wave that passes the target, real or virtual, is remembered as the
 * whole span of guess factors a bullet on it would have hit with, placed by the target's situation when
 * the wave left. To aim, the gun recalls the spans of the situations most like the present one, lays
 * them over each other by weight, and fires at the middle of the deepest stretch: the angle that would
 * have hit in the largest share of those situations.
 *
 * <p>It keeps one memory in each space of its {@link SpanBank}. One space is for robots that do not
 * react to our bullets; the bank may name another for robots that dodge them, which takes over while our
 * hit rate is low. The second space can also tell a wave next to a bullet that hit, or that met one of
 * the enemy's, from one that was not.</p>
 *
 * <p>The design is read from BeepBoop 2.0 by Kevin Clark, whose robot publishes its source; the code
 * here is our own (see the README's credits). The gun sees no clock and no randomness (CORE-2).</p>
 */
public final class SpanGun {

    /** How near in fire time a virtual wave must be to a real bullet to share its outcome, ticks. */
    private static final int BESIDE = 3;
    private static final int OUTCOMES_KEPT = 48;
    private static final double EDGE = 0.99999;

    private final SpanBank bank;
    private final Map<String, SpanSpace> spaces = new LinkedHashMap<>();
    private final SpanSpace first;
    private final SpanSpace picked;
    /** GUN-67: the opponent's starting memory, which aims in place of the spaces; null for none. */
    private final SpanStart start;
    private double startDepth = Double.NaN;
    /** GUN-67: the share of the two aims' ratings that one more shot replaces; 0 while the starting memory always aims. */
    private final double swap;
    private double startRate;
    private double ownRate;
    private boolean startAimed;
    /** GUN-67: the last aim's two bearings, from the starting memory and from the gun's own. */
    private double[] lastPair;
    /** GUN-67: the two bearings of each real shot still in the air, by {round, fire time}. */
    private final ArrayDeque<double[]> pairs = new ArrayDeque<>();

    /** A real bullet in the air or lately resolved: {round, fire time, power bits, hit, met, resolved}. */
    private final ArrayDeque<long[]> bullets = new ArrayDeque<>();
    private int shots;
    private int resolved;
    private int hits;
    private SpanSpace lastAimed;
    private SpanShape lastShape;

    /**
     * A span gun for one opponent, its memories empty.
     *
     * @param bank the settings
     */
    public SpanGun(SpanBank bank) {
        this(bank, null, 0);
    }

    /**
     * GUN-67: a span gun that aims from a starting memory, always or while that has done at least as well
     * lately as the gun's own memories, which fill either way.
     *
     * @param bank the settings
     * @param start the starting memory, or null for a gun that aims from its own
     * @param swapShots the shots over which the two aims are compared, 0 for no comparison
     */
    SpanGun(SpanBank bank, SpanStart start, int swapShots) {
        this.bank = bank;
        this.start = start;
        this.swap = start == null || swapShots <= 0 ? 0 : 1.0 / swapShots;
        for (String name : bank.names()) spaces.put(name, bank.open(name));
        this.first = spaces.values().iterator().next();
        this.picked = bank.pickName() == null ? null : spaces.get(bank.pickName());
    }

    /** The gun's name in the logs. */
    public String getLabel() {
        return "Span Gun";
    }

    /**
     * A real bullet left on this wave.
     *
     * @param w its wave, its power set to the power fired
     */
    public void shot(Wave w) {
        shot(w, w.bulletPower());
    }

    /**
     * A real bullet left on this wave at a power the wave may not carry yet.
     *
     * @param w its wave
     * @param power the power the bullet really left at, which its outcome will name
     */
    public void shot(Wave w, double power) {
        shots++;
        if (lastPair != null) {
            pairs.addLast(new double[] {w.fireRound, w.fireTime, lastPair[0], lastPair[1]});
            while (pairs.size() > OUTCOMES_KEPT) pairs.removeFirst();
        }
        bullets.addLast(new long[] {w.fireRound, w.fireTime, Double.doubleToLongBits(power), 0, 0, 0});
        while (bullets.size() > OUTCOMES_KEPT) bullets.removeFirst();
    }

    /**
     * One of our bullets hit the enemy.
     *
     * @param power its power
     */
    public void bulletHit(double power) {
        long[] b = oldestOpen(power);
        if (b != null) {
            b[3] = 1;
            b[5] = 1;
        }
        hits++;
    }

    /**
     * One of our bullets met one of the enemy's.
     *
     * @param power its power
     */
    public void bulletMet(double power) {
        long[] b = oldestOpen(power);
        if (b != null) {
            b[4] = 1;
            b[5] = 1;
        }
    }

    /**
     * One of our bullets left the field without hitting anything.
     *
     * @param power its power
     */
    public void bulletMissed(double power) {
        long[] b = oldestOpen(power);
        if (b != null) b[5] = 1;
    }

    /** The earliest bullet of that power with no outcome yet: bullets of one power arrive in the order fired. */
    private long[] oldestOpen(double power) {
        long bits = Double.doubleToLongBits(power);
        for (long[] b : bullets) {
            if (b[2] == bits && b[5] == 0) return b;
        }
        return null;
    }

    /**
     * A gun wave has passed the target: its span joins every space's memory.
     *
     * @param w the wave
     * @param in the angles from the wave's source that would have hit, or null for none
     */
    public void learn(Wave w, Wave.Intersection in) {
        if (w.targetEnergy <= 0) return;
        // Every real bullet whose wave has passed counts against the hits, with or without a span to learn.
        if (w.firingWave) resolved++;
        if (w.firingWave && swap > 0) rate(w, in);
        if (in == null || in.bandwidth <= 0) return;
        double a = factor(w, in.angle - in.bandwidth);
        double b = factor(w, in.angle + in.bandwidth);
        double low = Math.max(-EDGE, Math.min(a, b));
        double high = Math.min(EDGE, Math.max(a, b));
        if (!(high >= low)) return;
        boolean hit = false;
        boolean met = false;
        if (!w.firingWave) {
            for (long[] bullet : bullets) {
                if (bullet[0] == w.fireRound && Math.abs(bullet[1] - w.fireTime) <= BESIDE) {
                    hit |= bullet[3] != 0;
                    met |= bullet[4] != 0;
                }
            }
        }
        double[] readings = SpanInputs.read(w, false, shots, hit, met);
        for (SpanSpace space : spaces.values()) space.learn(readings, low, high);
    }

    /** GUN-67: a real shot's wave has passed: each of its two aims counts as a hit or a miss in that aim's rating. */
    private void rate(Wave w, Wave.Intersection in) {
        for (java.util.Iterator<double[]> i = pairs.iterator(); i.hasNext();) {
            double[] p = i.next();
            if (p[0] != w.fireRound || p[1] != w.fireTime) continue;
            i.remove();
            startRate += swap * ((covers(in, p[2]) ? 1 : 0) - startRate);
            ownRate += swap * ((covers(in, p[3]) ? 1 : 0) - ownRate);
            return;
        }
    }

    private static boolean covers(Wave.Intersection in, double bearing) {
        return in != null && Math.abs(Angles.normalRelativeAngle(bearing - in.angle)) <= in.bandwidth;
    }

    /** GUN-67: the two aims' ratings, as {starting memory, own memories}. */
    double[] rates() {
        return new double[] {startRate, ownRate};
    }

    /** The guess factor of an absolute bearing, each side over its own precise escape angle. */
    private static double factor(Wave w, double bearing) {
        double angle = w.guessAngle(bearing);
        return angle / w.preciseEscapeAngle(angle >= 0);
    }

    /**
     * The absolute bearing to fire along, in radians.
     *
     * @param w the gun wave for the shot, at the power it will go at
     * @param myNextLocation where we will be when the bullet leaves, the next tick
     * @return the bearing in [0, 2pi); straight at the target while the memory is empty
     */
    public double aim(Wave w, Point2D.Double myNextLocation) {
        double line = DiaUtils.absoluteBearing(myNextLocation, w.targetLocation);
        if (start == null) return ownAim(w, line);
        double[] scores = start.scores(SpanInputs.read(w, true, shots, false, false));
        double top = Double.NEGATIVE_INFINITY;
        for (double s : scores) top = Math.max(top, s);
        startDepth = 1.0 / (1.0 + Math.exp(-top));
        double fromStart = Angles.normalAbsoluteAngle(line + bearingOffset(w, SpanStart.best(scores)));
        startAimed = true;
        if (!(swap > 0)) return fromStart;
        double fromOwn = ownAim(w, line);
        lastPair = new double[] {fromStart, fromOwn};
        startAimed = startRate >= ownRate;
        return startAimed ? fromStart : fromOwn;
    }

    /** The bearing the gun's own memories give; along {@code line} while they are empty. */
    private double ownAim(Wave w, double line) {
        SpanSpace space = picked != null && bank.picks(hits, resolved) ? picked : first;
        SpanShape shape = space.recall(SpanInputs.read(w, true, shots, false, false));
        lastAimed = space;
        lastShape = shape;
        if (shape == null) return Angles.normalAbsoluteAngle(line);
        double gf = shape.best();
        return Angles.normalAbsoluteAngle(line + bearingOffset(w, gf));
    }

    /**
     * The turn from the line of fire that a guess factor stands for on a wave.
     *
     * @param w the wave
     * @param gf the guess factor
     * @return the signed angle, radians, clockwise positive
     */
    static double bearingOffset(Wave w, double gf) {
        return w.orbitDirection * gf * w.preciseEscapeAngle(gf >= 0);
    }

    /** GUN-65: how many of the deepest stretches the last recall offers a shot that may also cover us. */
    static final int TOPS = 5;
    /** GUN-65: the least distance between two offered stretches, in guess factors. */
    static final double TOP_GAP = 0.08;
    /** GUN-65: a stretch at least this wide, in guess factors, also offers a point towards each end. */
    static final double SIDE_WIDTH = 0.04;
    /** GUN-65: where those points sit, as a share of the stretch's width in from each end. */
    static final double SIDE_AT = 0.15;
    /** GUN-65: the hit rate the gun's own rate starts from, and the shots it counts for. */
    static final double PRIOR_RATE = 0.12;
    static final double PRIOR_SHOTS = 25;

    /**
     * GUN-65: the bearings of the deepest stretches of the last recall, the fired one first.
     *
     * @param w the wave of the last {@link #aim}
     * @param myNextLocation where the bullet leaves from
     * @return absolute bearings, radians; empty when the last aim recalled nothing
     */
    public double[] lastTops(Wave w, Point2D.Double myNextLocation) {
        if (lastShape == null) return new double[0];
        double line = DiaUtils.absoluteBearing(myNextLocation, w.targetLocation);
        double[] gfs = lastShape.tops(TOPS, TOP_GAP);
        // Each stretch's middle, then two points towards its ends: the chance is the same along a stretch,
        // the shadows are not. The middles come first, the fired one first of all.
        double[] out = new double[3 * gfs.length];
        int n = 0;
        for (double gf : gfs) out[n++] = Angles.normalAbsoluteAngle(line + bearingOffset(w, gf));
        for (double gf : gfs) {
            double[] ends = lastShape.stretch(gf);
            double width = ends[1] - ends[0];
            if (!(width >= SIDE_WIDTH)) continue;
            out[n++] = Angles.normalAbsoluteAngle(line + bearingOffset(w, ends[0] + SIDE_AT * width));
            out[n++] = Angles.normalAbsoluteAngle(line + bearingOffset(w, ends[1] - SIDE_AT * width));
        }
        return n == out.length ? out : java.util.Arrays.copyOf(out, n);
    }

    /**
     * GUN-65: the gun's chance that a bullet along a bearing hits: its real hit rate so far at the deepest
     * stretch of the last recall, and less in the share the recall is shallower at the bearing's guess factor.
     *
     * @param w the wave of the last {@link #aim}
     * @param myNextLocation where the bullet leaves from
     * @param bearing an absolute bearing, radians
     * @return a chance in [0, 1]; 0 when the last aim recalled nothing
     */
    public double chanceAt(Wave w, Point2D.Double myNextLocation, double bearing) {
        if (lastShape == null || !(lastShape.bestDepth() > 0)) return 0;
        double line = DiaUtils.absoluteBearing(myNextLocation, w.targetLocation);
        double turn = Angles.normalRelativeAngle(bearing - line) * w.orbitDirection;
        double gf = turn / w.preciseEscapeAngle(turn >= 0);
        return hitRate() * lastShape.depthAt(gf) / lastShape.bestDepth();
    }

    /** GUN-65: our real hit rate with this gun, started from {@link #PRIOR_RATE}. */
    double hitRate() {
        return Math.min(1.0, (hits + PRIOR_RATE * PRIOR_SHOTS) / (Math.max(resolved, hits) + PRIOR_SHOTS));
    }

    /**
     * GUN-65: how much a shot's cover counts against its hit: 1 when the two guns threaten alike, more when
     * theirs hits more often or harder than ours, less when ours does, as the square root of the ratio of
     * expected damage a shot, kept within {@code [0.7, 1.6]}.
     *
     * @param theirRate their hit rate on us, 0 to 1
     * @param theirDamage the damage of one of their bullets
     * @param ourRate our hit rate on them, 0 to 1
     * @param ourDamage the damage of the bullet being aimed
     * @return the factor; 1 when either side has nothing to compare
     */
    public static double coverLean(double theirRate, double theirDamage, double ourRate, double ourDamage) {
        double theirs = theirRate * theirDamage;
        double ours = ourRate * ourDamage;
        if (!(theirs > 0) || !(ours > 0)) return 1.0;
        return Math.max(0.7, Math.min(1.6, Math.sqrt(theirs / ours)));
    }

    /** The space that aimed last, for the logs; null before the first aim. */
    public String lastSpace() {
        if (startAimed) return "start";
        return lastAimed == null ? null : lastAimed.name;
    }

    /** The gun's own chance that its last aim hits: the depth of the stretch it fired at; NaN before a recall. */
    public double lastDepth() {
        if (startAimed) return startDepth;
        return lastShape == null ? Double.NaN : lastShape.bestDepth();
    }

    /** The points in the first space's memory. */
    public int size() {
        return first.size();
    }

    /** Our real bullets that hit, and those that have resolved, as {hits, resolved}. */
    public int[] tally() {
        return new int[] {hits, resolved};
    }
}
