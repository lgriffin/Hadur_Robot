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
        this.bank = bank;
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
        shots++;
        bullets.addLast(new long[] {w.fireRound, w.fireTime, Double.doubleToLongBits(w.bulletPower()), 0, 0, 0});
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

    /** The space that aimed last, for the logs; null before the first aim. */
    public String lastSpace() {
        return lastAimed == null ? null : lastAimed.name;
    }

    /** The gun's own chance that its last aim hits: the depth of the stretch it fired at; NaN before a recall. */
    public double lastDepth() {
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
