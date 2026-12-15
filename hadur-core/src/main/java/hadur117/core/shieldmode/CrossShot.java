package hadur117.core.shieldmode;

import hadur117.core.physics.Angles;

/**
 * SHIELD-42: the cheapest shot whose path truly crosses an enemy bullet's.
 *
 * <p>The engine moves every bullet once a turn along a straight piece and destroys two bullets
 * whose pieces for that turn cross. A bullet of ours fired in tick {@code f} at speed {@code v}
 * covers, in turn {@code k}, the distances {@code v * (k - 1 - f)} to {@code v * (k - f)} from
 * the firing point along one bearing. The enemy bullet covers a known piece of its line in the
 * same turn. The two cross when our bearing passes through the part of the enemy's piece that
 * lies between those two distances; seen from the firing point that part spans a small angle,
 * and firing at its middle forgives an aim error of half the span.</p>
 *
 * <p>For each tick the gun could fire and each turn the bullets could meet, the planner takes
 * the fastest (so cheapest) speed at which our turn's reach and the enemy's piece overlap by
 * {@link #MIN_OVERLAP} px, so a bullet that would otherwise step over the enemy's between two
 * turns is slowed until it does not. Each such shot is scored by {@link #score}; the best one
 * is the plan. Pure geometry: no state, deterministic (CORE-2).</p>
 */
final class CrossShot {

    /** The least length, px, of the enemy's piece our bullet's turn must cover. */
    static final double MIN_OVERLAP = 8;
    /** How far ahead, in ticks, a shot is planned. */
    static final int LOOK_AHEAD = 15;
    /** A meeting closer to the firing point than this, px, is not planned. */
    static final double MIN_REACH = 30;
    /** The aim error, radians, past which more forgiveness earns nothing. */
    static final double FORGIVEN_ENOUGH = 5e-6;
    /** The score for a shot no dearer than the enemy's bullet scaled by the energy ratio. */
    static final double AFFORDABLE_BONUS = 0.5;
    /** The score for a shot that leaves the gun cool again for the enemy's next bullet. */
    static final double RECOOL_BONUS = 0.5;
    /** The score a point of bullet power costs. */
    static final double POWER_COST = 0.05;
    /** The score a tick of waiting costs. */
    static final double DELAY_COST = 0.004;
    /** The widest gun turn in a tick, radians. */
    static final double MAX_GUN_TURN = Math.toRadians(20);

    private CrossShot() {
    }

    /** One planned shot. */
    static final class Shot {
        /** The tick to fire in. */
        long fireTime;
        /** The turn the bullets meet in. */
        long meetTurn;
        /** The gun heading to fire at, radians. */
        double angle;
        /** The aim error either way that still crosses, radians. */
        double forgiven;
        /** The power to fire. */
        double power;
        /** Where the shot leaves from. */
        double x;
        double y;
        /** Its score; higher is better. */
        double score;
    }

    /** An enemy bullet in flight: where and when it left, its speed and its heading. */
    static final class Flight {
        final double ox;
        final double oy;
        final long time;
        final double speed;
        final double dx;
        final double dy;

        Flight(double ox, double oy, long time, double speed, double heading) {
            this.ox = ox;
            this.oy = oy;
            this.time = time;
            this.speed = speed;
            this.dx = Math.sin(heading);
            this.dy = Math.cos(heading);
        }
    }

    /** What bounds a plan: the clock, the gun and the two robots' energy. */
    static final class Limits {
        /** The tick now. */
        long now;
        /** The first tick the gun can fire in. */
        long earliest;
        /** The last turn the bullets may meet in (before the enemy's bullet can touch us). */
        long lastTurn;
        /** The gun's heading now, radians. */
        double gunHeading;
        /** The least and most power a shot may have. */
        double minPower;
        double maxPower;
        /** The power at or under which a shot is affordable (the enemy's, scaled by the energy ratio). */
        double affordable;
        /** The gun's cooling rate a tick. */
        double coolingRate;
        /** The tick by which the gun should be cool again, or {@link Long#MAX_VALUE} for no such need. */
        long coolBy;
        /** SHIELD-50: take the best shot of the earliest fire tick that has any, never a later tick's. */
        boolean earliestFirst;
        /** Ticks a shot may not be fired in ({@code from} to {@code to}), or an empty range. */
        long blockedFrom = 1;
        long blockedTo;
    }

    /**
     * The best shot at a bullet from a firing point, or null when none crosses.
     *
     * @param b the enemy bullet
     * @param x the firing point's x
     * @param y the firing point's y
     * @param lim the limits
     * @return the best-scoring shot, or null
     */
    static Shot best(Flight b, double x, double y, Limits lim) {
        Shot best = null;
        long lastFire = Math.min(lim.lastTurn - 1, lim.now + LOOK_AHEAD);
        double vMax = 20 - 3 * lim.minPower;
        double vMin = 20 - 3 * lim.maxPower;
        for (long f = lim.earliest; f <= lastFire; f++) {
            if (f >= lim.blockedFrom && f <= lim.blockedTo) continue;
            for (long k = Math.max(f, b.time) + 1; k <= lim.lastTurn; k++) {
                double ax = b.ox + b.dx * b.speed * (k - 1 - b.time);
                double ay = b.oy + b.dy * b.speed * (k - 1 - b.time);
                double bx = b.ox + b.dx * b.speed * (k - b.time);
                double by = b.oy + b.dy * b.speed * (k - b.time);
                double dA = Math.hypot(ax - x, ay - y);
                double dB = Math.hypot(bx - x, by - y);
                // Going away from the firing point: it has passed, and no later turn is better.
                if (dB > dA) break;
                long n = k - f;
                // The fastest speed whose turn still reaches back over the enemy's piece.
                double v = n > 1 ? Math.min(vMax, (dA - MIN_OVERLAP) / (n - 1)) : vMax;
                if (v < vMin - 1e-12 || v * n < dB + MIN_OVERLAP) continue;
                v = Math.max(v, vMin);
                Shot s = cross(ax, ay, bx, by, x, y, v * (n - 1), v * n);
                if (s == null) continue;
                double turn = Math.abs(Angles.normalRelativeAngle(s.angle - lim.gunHeading));
                if (turn > MAX_GUN_TURN * (f - lim.now) + 1e-9) continue;
                s.fireTime = f;
                s.meetTurn = k;
                s.power = v >= vMax ? lim.minPower : (20 - v) / 3;
                s.x = x;
                s.y = y;
                s.score = score(s.forgiven, s.power, f - lim.now, lim);
                if (best == null || s.score > best.score) best = s;
            }
            if (lim.earliestFirst && best != null) return best;
        }
        return best;
    }

    /**
     * A shot's score: the share of {@link #FORGIVEN_ENOUGH} its aim forgives, the bonuses for an
     * affordable power and for a gun cool again in time, less the costs of power and of waiting.
     *
     * @param forgiven the aim error that still crosses, radians
     * @param power the shot's power
     * @param delay ticks from now to the shot
     * @param lim the limits the bonuses are judged by
     * @return the score
     */
    static double score(double forgiven, double power, long delay, Limits lim) {
        double score = Math.min(1, forgiven / FORGIVEN_ENOUGH);
        if (power <= lim.affordable + 1e-9) score += AFFORDABLE_BONUS;
        long cool = ShieldMode.ticksUntilCool(1 + power / 5, lim.coolingRate);
        if (lim.coolBy == Long.MAX_VALUE || lim.now + delay + cool <= lim.coolBy) score += RECOOL_BONUS;
        return score - POWER_COST * power - DELAY_COST * delay;
    }

    /**
     * The aim through the part of the piece A to B that lies between {@code rIn} and {@code rOut}
     * of P, or null when that part is shorter than {@link #MIN_OVERLAP}, nearer than
     * {@link #MIN_REACH} or spans no angle (P is on the enemy's line).
     */
    static Shot cross(double ax, double ay, double bx, double by, double px, double py,
                      double rIn, double rOut) {
        double sx = bx - ax;
        double sy = by - ay;
        double len = Math.hypot(sx, sy);
        if (len < 1e-9) return null;
        double fx = ax - px;
        double fy = ay - py;
        double a = sx * sx + sy * sy;
        double h = fx * sx + fy * sy;
        double c0 = fx * fx + fy * fy;
        // |P to A + t (B - A)|^2 = a t^2 + 2 h t + c0, a bowl in t.
        double discOut = h * h - a * (c0 - rOut * rOut);
        if (discOut < 0) return null;
        double rootOut = Math.sqrt(discOut);
        double lo = Math.max(0, (-h - rootOut) / a);
        double hi = Math.min(1, (-h + rootOut) / a);
        double discIn = h * h - a * (c0 - rIn * rIn);
        if (rIn > 0 && discIn > 0) {
            // Inside the inner ring between u1 and u2: keep the longer part outside it.
            double rootIn = Math.sqrt(discIn);
            double u1 = (-h - rootIn) / a;
            double u2 = (-h + rootIn) / a;
            double before = Math.min(hi, u1) - lo;
            double after = hi - Math.max(lo, u2);
            if (before >= after) hi = Math.min(hi, u1);
            else lo = Math.max(lo, u2);
        }
        if ((hi - lo) * len < MIN_OVERLAP - 1e-6) return null;
        double x1 = ax + lo * sx;
        double y1 = ay + lo * sy;
        double x2 = ax + hi * sx;
        double y2 = ay + hi * sy;
        double mx = (x1 + x2) / 2;
        double my = (y1 + y2) / 2;
        if (Math.hypot(mx - px, my - py) < MIN_REACH) return null;
        double a1 = ShieldGeometry.bearing(px, py, x1, y1);
        double a2 = ShieldGeometry.bearing(px, py, x2, y2);
        double span = Angles.normalRelativeAngle(a1 - a2);
        if (Math.abs(span) < 1e-12) return null;
        Shot s = new Shot();
        s.angle = Angles.normalAbsoluteAngle(a2 + span / 2);
        s.forgiven = Math.abs(span) / 2;
        return s;
    }

    /**
     * Whether a bullet fired now truly crosses the enemy's: in some turn up to {@code lastTurn}
     * the two pieces intersect.
     *
     * @param b the enemy bullet
     * @param x the firing point's x
     * @param y the firing point's y
     * @param fireTime the tick the shot leaves in
     * @param heading the gun's heading, radians
     * @param power the shot's power
     * @param lastTurn the last turn the bullets may meet in
     * @return whether the paths cross in time
     */
    static boolean crosses(Flight b, double x, double y, long fireTime, double heading, double power,
                           long lastTurn) {
        double v = 20 - 3 * power;
        double ux = Math.sin(heading);
        double uy = Math.cos(heading);
        for (long k = Math.max(fireTime, b.time) + 1; k <= lastTurn; k++) {
            double ax = b.ox + b.dx * b.speed * (k - 1 - b.time);
            double ay = b.oy + b.dy * b.speed * (k - 1 - b.time);
            double bx = b.ox + b.dx * b.speed * (k - b.time);
            double by = b.oy + b.dy * b.speed * (k - b.time);
            double r1 = v * (k - 1 - fireTime);
            double r2 = v * (k - fireTime);
            if (intersect(x + ux * r1, y + uy * r1, x + ux * r2, y + uy * r2, ax, ay, bx, by)) return true;
        }
        return false;
    }

    /** Whether the pieces P1 to P2 and Q1 to Q2 intersect. */
    static boolean intersect(double p1x, double p1y, double p2x, double p2y,
                             double q1x, double q1y, double q2x, double q2y) {
        double d1 = side(q1x, q1y, q2x, q2y, p1x, p1y);
        double d2 = side(q1x, q1y, q2x, q2y, p2x, p2y);
        double d3 = side(p1x, p1y, p2x, p2y, q1x, q1y);
        double d4 = side(p1x, p1y, p2x, p2y, q2x, q2y);
        return d1 * d2 < 0 && d3 * d4 < 0;
    }

    private static double side(double ax, double ay, double bx, double by, double px, double py) {
        return (bx - ax) * (py - ay) - (by - ay) * (px - ax);
    }
}
