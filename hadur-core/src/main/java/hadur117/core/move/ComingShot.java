package hadur117.core.move;

import hadur117.core.model.Wave;
import java.awt.geom.Point2D;
import java.util.List;

/**
 * COVER-1: the coming shot's cover, as a movement term. Our next shot leaves from where we
 * stand when the gun fires, and its path across an enemy wave in the air stops the enemy
 * bullets inside its shadow ({@link BulletShadows}). Where on the field we fire from moves that
 * shadow, so a small shift of the firing place (a few ticks of braking, at most
 * {@link #MAX_SHIFT} px) can put the shadow over the angles that would hit us. This class
 * prices that: for each speed cap the move may take over the ticks left before the shot it
 * simulates where we fire from, casts the shot's shadow on the plan's intervals
 * ({@link ShadowGain}) and answers the cap whose shadow stops the most of the danger.
 *
 * <p><b>What it does not do.</b> It never picks a path: the surf or the path tree has chosen one
 * and this only lowers the speed along it over the last few ticks, as the gun's own cover
 * (GUN-7) leaves the movement alone and picks the angle. A cap is taken only when its gain
 * clears {@link #minGain} over the speed the path already has, so with no wave in the air or no
 * gain the path is untouched. The class is stateless: the caller passes everything in, so the shipped
 * surf and the path tree call it the same way.</p>
 *
 * <p><b>Units.</b> Positions in px, headings in radians on Robocode's compass (0 north,
 * clockwise), speeds in px per tick, times in ticks. The body is moved straight along its heading
 * for the few ticks (the turn in so short a time moves the place by less than the tolerance the
 * shadow has), under the engine's acceleration (1) and braking (2) limits.</p>
 */
public final class ComingShot {

    /** The furthest the firing place may move from where the path puts it, px. */
    public static final double MAX_SHIFT = 24.0;
    /** The speed caps tried, as fractions of the speed the path already has. */
    private static final double[] FRACTIONS = {1.0, 0.75, 0.5, 0.25, 0.0};

    /** What the choice came to: the cap to drive at and what it gains. */
    public static final class Choice {
        /** The speed cap, px per tick; the path's own speed when nothing is gained. */
        public final double cap;
        /** The danger-weighted share the cap's shadow adds over the path's own (0 when none). */
        public final double gain;
        /** Where the shot would leave from at that cap. */
        public final Point2D.Double place;

        Choice(double cap, double gain, Point2D.Double place) {
            this.cap = cap;
            this.gain = gain;
            this.place = place;
        }
    }

    private final double minGain;
    private final double fieldWidth;
    private final double fieldHeight;

    /**
     * @param minGain the least danger-weighted share a slower cap must add over the path's own
     * @param fieldWidth the battle field's width, px
     * @param fieldHeight the battle field's height, px
     */
    public ComingShot(double minGain, double fieldWidth, double fieldHeight) {
        this.minGain = minGain;
        this.fieldWidth = fieldWidth;
        this.fieldHeight = fieldHeight;
    }

    /**
     * Where we are after {@code ticks} ticks of driving along {@code heading} at no more than
     * {@code cap} (signed by the direction of travel), from a start at {@code velocity}.
     *
     * @param from where we are now
     * @param heading our body's heading
     * @param velocity our signed velocity now
     * @param direction +1 to drive ahead, -1 backwards
     * @param cap the most speed to hold, px per tick, 0 or more
     * @param ticks how many moves
     * @return a new point
     */
    static Point2D.Double after(Point2D.Double from, double heading, double velocity, int direction,
                                double cap, int ticks) {
        double v = velocity;
        double x = from.x;
        double y = from.y;
        for (int t = 0; t < ticks; t++) {
            double want = direction * cap;
            // Braking (towards zero, or through it) changes speed by up to 2 a tick, speeding up by 1.
            double step = v * want < 0 || Math.abs(want) < Math.abs(v) ? 2.0 : 1.0;
            v += Math.max(-step, Math.min(step, want - v));
            x += Math.sin(heading) * v;
            y += Math.cos(heading) * v;
        }
        return new Point2D.Double(x, y);
    }

    /**
     * The cap to drive at over the {@code ticksToShot} ticks left before the shot leaves.
     *
     * @param me where we are now
     * @param heading our body's heading
     * @param velocity our signed velocity now
     * @param direction +1 when the path drives ahead, -1 backwards
     * @param pathCap the speed the path drives at, px per tick, 0 or more
     * @param ticksToShot ticks of driving before the shot leaves, 1 to 6
     * @param aimPoint where the shot is aimed, px (the enemy's place the gun holds)
     * @param power the shot's power
     * @param fireTime the tick the shot leaves on
     * @param plans the intervals the path occupies on the enemy waves in the air
     * @return the choice; its cap is {@code pathCap} when no slower one gains {@link #minGain}
     */
    public Choice choose(Point2D.Double me, double heading, double velocity, int direction, double pathCap,
                         int ticksToShot, Point2D.Double aimPoint, double power, long fireTime,
                         List<PlanInterval> plans) {
        Point2D.Double home = after(me, heading, velocity, direction, pathCap, ticksToShot);
        if (plans.isEmpty() || ticksToShot < 1) return new Choice(pathCap, 0, home);
        double base = value(home, aimPoint, power, fireTime, plans);
        Choice best = new Choice(pathCap, 0, home);
        for (double f : FRACTIONS) {
            if (f >= 1.0) continue;
            double cap = pathCap * f;
            Point2D.Double place = after(me, heading, velocity, direction, cap, ticksToShot);
            if (place.distance(home) > MAX_SHIFT) continue;
            double gain = value(place, aimPoint, power, fireTime, plans) - base;
            if (gain > minGain && gain > best.gain) best = new Choice(cap, gain, place);
        }
        return best;
    }

    /**
     * The danger-weighted share of the plan intervals that a shot from {@code place} stops over
     * and above what is stopped already.
     */
    double value(Point2D.Double place, Point2D.Double aimPoint, double power, long fireTime,
                 List<PlanInterval> plans) {
        double heading = Math.atan2(aimPoint.x - place.x, aimPoint.y - place.y);
        OurBullet shot = new OurBullet(fireTime, place, heading, power);
        double total = 0;
        for (PlanInterval p : plans) {
            Wave w = p.wave;
            if (w == null || p.danger <= 0) continue;
            total += p.danger * ShadowGain.shares(p, shot, fieldWidth, fieldHeight)[1];
        }
        return total;
    }
}
