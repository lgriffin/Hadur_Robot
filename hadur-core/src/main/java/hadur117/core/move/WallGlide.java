package hadur117.core.move;

import hadur117.core.model.BotOrders;
import hadur117.core.model.RobotState;
import hadur117.core.physics.Angles;
import java.awt.geom.Point2D;
import java.util.ArrayList;
import java.util.List;

/**
 * GLIDE-1: a duel movement that lives beside a wall. Between two shots the body slides along the wall, as far as
 * it likes and either way, and each slide ends on the wall on the tick the gun is cool: the shot and the touch
 * leave together. Each tick the slides that can still end so are played out and the cheapest one under the
 * danger of the bullets in the air is driven ({@link PathMover#glidePrice}).
 *
 * <p>The place along the wall and the speed are planned on whole ticks by the engine's speed rule. The gap to the
 * wall is held by a law of its own ({@link #tilt}), from the turn the body can make at its speed.</p>
 */
public final class WallGlide {

    /** The power of a shot on a touch. */
    public static final double POWER = 3.0;
    /** The top speed on the tick of the shot: just over 2, so the touch costs a hundredth of energy. */
    static final double TOUCH_SPEED = 2.02;
    /** The speed a slide ends at, one tick before the touch. */
    static final double END_SPEED = 2.0;
    /** The gap a slide holds to the wall, px. */
    static final double GAP = 0.2;
    /** Under this gap the body is on the wall's lane and slides are planned. */
    static final double LANE = 3.0;
    /** The glide lets go with the enemy nearer than this, and takes hold again past {@link #HOLD}. */
    static final double RELEASE = 150.0;
    static final double HOLD = 220.0;
    /** Under this energy a shot at full power cannot be paid for twice, and the usual duel drives. */
    static final double ENERGY = 4.0;
    private static final double HALF = 18.0;
    /** A slide stays this far from the corners, px from the body's end stop. */
    private static final double CORNER = 6.0;
    private static final double FULL = 8.0;
    /** The ticks after the touch that the second slide is played for, its own touch left out: a full-power shot cools in 16. */
    private static final int NEXT = 15;
    /** The dearest slides are dropped before the second slide is tried on each. */
    private static final int CARRY = 6;
    /** The ticks the way to the wall is played for. */
    private static final int APPROACH = 40;
    /** A slide is driven on for this many ticks before it is priced against the others again, unless a wave comes or goes. */
    private static final int KEEP = 4;
    /** The paces of the first slide and the ticks it may change them on; the second slide's are fewer, as it is only a look ahead. */
    private static final double[] FIRST_PACES = {FULL, -FULL, 4, -4, 0};
    static final int[] FIRST_CHANGES = {0, 4, 8, 12};
    private static final double[] SECOND_PACES = {FULL, -FULL, 0};
    private static final int[] SECOND_CHANGES = {0, 8};

    /** GLIDE-3: the tick rate of the reach along the wall that a hit chance is read on, px a tick, and the body's width. */
    private static final double REACH = 4.0;
    private static final double BODY = 36.0;
    /** GLIDE-3: the hit chance taken for the way to another wall, the ticks lost turning to it, and the least gain, in hit-ticks. */
    private static final double WAY_CHANCE = 0.16;
    private static final double WAY_TURN = 18;
    private static final double WAY_PACE = 5;
    private static final double WAY_GAIN = 1.0;
    /** GLIDE-3: a wall is kept for three shots at the least, and the enemy is looked at where it is and where it heads. */
    private static final int WAY_STAY = 46;
    private static final int WAY_AHEAD = 30;
    /** GLIDE-3: the ticks a point of the enemy's energy lasts under our shots. */
    private static final double WAY_LEFT = 2.0;
    /** GLIDE-3: the gun has to be this many ticks from cool for a wall to be left. */
    private static final int WAY_TICKS = 11;

    private final double width;
    private final double height;
    /** GLIDE-3: the ticks a better wall is counted for, 0 to stay. */
    private double walls;
    /** 0 north, 1 east, 2 south, 3 west; -1 none. */
    private int wall = -1;
    private boolean on;
    /** The slide being driven, the tick its first speed was for, and when it was priced against which waves. */
    private double[] held;
    private long heldFrom;
    private long pricedAt;
    private int heldWaves;
    /** GLIDE-3: the tick the body came to its wall on, -1 on the way, and the enemy's energy. */
    private long came = -1;
    private double left = 100;

    public WallGlide(double width, double height) {
        this.width = width;
        this.height = height;
    }

    /** GLIDE-3: the ticks a better wall is counted for, 0 for the glide that keeps its wall. */
    public void setWalls(double ticks) {
        walls = ticks;
    }

    /** A new round. */
    public void reset() {
        came = -1;
        left = 100;
        wall = -1;
        on = false;
        held = null;
    }

    /** GLIDE-3: the enemy's energy, which bounds the ticks a better wall is counted for. */
    public void setLeft(double energy) {
        left = energy;
    }

    /** Whether the glide drives this tick, from our energy and the enemy's place. */
    public boolean engage(RobotState me, double energy, Point2D.Double enemy) {
        double apart = me.location.distance(enemy);
        on = energy > ENERGY && apart > (on ? RELEASE : HOLD);
        if (!on) wall = -1;
        else if (wall < 0) wall = walls > 0 ? better(me.location, enemy, enemy, 14, -1) : choose(me.location, enemy);
        return on;
    }

    /** Whether an order given now can put the body on the wall at the touch speed. */
    public boolean canTouch(RobotState me) {
        if (!on || Math.abs(Math.abs(me.velocity) - END_SPEED) > 1e-6) return false;
        return TOUCH_SPEED * Math.sin(touchLean(me)) > gap(me.location) + 0.02;
    }

    /** How far the body leans to the wall, the way it goes, once it has taken the touch's turn. */
    private double touchLean(RobotState me) {
        double lean = Math.signum(me.velocity) * tiltNow(me);
        double turn = turnRate(me.velocity);
        return clamp(Math.PI / 4, lean - turn, lean + turn);
    }

    /** The touch: straight on at the touch speed, turned to the wall as far as the body turns. */
    public void touch(BotOrders.Builder orders, RobotState me, PathMover mover, MoveController ctrl) {
        mover.glideWaves(me, ctrl);
        double way = Math.signum(me.velocity);
        orders.maxVelocity(TOUCH_SPEED);
        orders.ahead(way * 1000);
        orders.turnRight(turnOrder(me, way * touchLean(me)));
        held = null;
    }

    /**
     * One tick of the drive with no touch.
     *
     * @param ticks the ticks until the gun is cool, 0 when it is
     * @param mover prices the slides
     */
    public void move(BotOrders.Builder orders, RobotState me, int ticks, PathMover mover, MoveController ctrl, RobotState enemy) {
        if (gap(me.location) > LANE) came = -1;
        else if (came < 0) came = me.time;
        if (walls > 0 && ticks >= WAY_TICKS && me.velocity == 0 && came >= 0 && me.time - came >= WAY_STAY) {
            Point2D.Double ahead = new Point2D.Double(
                clamp(enemy.location.x + WAY_AHEAD * enemy.velocity * Math.sin(enemy.heading), HALF, width - HALF),
                clamp(enemy.location.y + WAY_AHEAD * enemy.velocity * Math.cos(enemy.heading), HALF, height - HALF));
            int to = better(me.location, enemy.location, ahead, 20 - 3 * ctrl.guessBulletPower(), wall);
            if (to != wall) {
                wall = to;
                held = null;
            }
        }
        double gap = gap(me.location);
        double next;
        if (gap > LANE) {
            next = approach(me, mover, ctrl, enemy);
            held = null;
        } else {
            next = plan(me, Math.max(1, ticks), mover, ctrl, enemy);
        }
        // A body that cannot turn off the wall this tick waits for its turn.
        if (Math.abs(next) * Math.sin(Math.signum(next) * tilt(gap, next, me)) > gap) {
            next = speed(me.velocity, 0);
            held = null;
        }
        // GLIDE-3: just off a wall it has left, the body does not go back into it.
        if (walls > 0 && gap > LANE && meets(me, next)) {
            next = speed(me.velocity, next > 0 ? -FULL : FULL);
            if (meets(me, next)) next = speed(me.velocity, 0);
        }
        orders.maxVelocity(Math.abs(next));
        orders.ahead(next < 0 ? -1000 : 1000);
        orders.turnRight(turnOrder(me, tilt(gap, next, me)));
    }

    /** Whether a tick at this speed takes the body into a wall that is not its own. */
    private boolean meets(RobotState me, double next) {
        double most = turnRate(me.velocity);
        double heading = me.heading + clamp(turnOrder(me, tilt(gap(me.location), next, me)), -most, most);
        Point2D.Double to = new Point2D.Double(me.location.x + next * Math.sin(heading), me.location.y + next * Math.cos(heading));
        for (int i = 0; i < 4; i++) {
            if (i != wall && gap(i, to) < 0) return true;
        }
        return false;
    }

    /** The speed to take towards the wall: the cheapest of five paces along it, and with no bullet in the air the full one that leads from the enemy. */
    private double approach(RobotState me, PathMover mover, MoveController ctrl, RobotState enemy) {
        double s = along(me.location);
        double away = s >= (wall % 2 == 0 ? enemy.location.x : enemy.location.y) ? 1 : -1;
        if (away > 0 && s > length() - HALF - 90) away = -1;
        else if (away < 0 && s < HALF + 90) away = 1;
        double full = away * facing(me) * FULL;
        if (mover.glideWaves(me, ctrl) == 0) return safe(me, speed(me.velocity, full));
        double[] paces = {full, -full, full / 2, -full / 2, 0};
        mover.glideStart(enemy, paces.length);
        double least = Double.POSITIVE_INFINITY;
        double best = full;
        for (int i = 0; i < paces.length; i++) {
            double pace = paces[i];
            Track t = mover.track();
            RobotState at = me;
            t.add(at.location.x, at.location.y, at.heading, at.velocity, at.time);
            for (int k = 0; k < APPROACH; k++) {
                at = step(at, pace);
                t.add(at.location.x, at.location.y, at.heading, at.velocity, at.time);
            }
            double price = mover.glidePrice(i, mover.glideUnder(t), null, Double.POSITIVE_INFINITY)
                * (1 + gap(at.location) / (walls > 0 ? 50 : 150) + (gap(at.location) > LANE ? 0.3 : 0));
            if (price < least) {
                least = price;
                best = pace;
            }
        }
        return safe(me, speed(me.velocity, best));
    }

    /**
     * The speed, or the brake where at that speed the body could not turn along the wall before it meets it, or
     * could not stop before the wall at the end of this one.
     */
    private double safe(RobotState me, double next) {
        double v = Math.abs(next);
        if (v < 1e-9) return next;
        double way = facing(me) * next;
        double room = (way > 0 ? length() - HALF - along(me.location) : along(me.location) - HALF) - CORNER / 2;
        double stop = 0;
        for (double k = v; k > 0; k -= 2) stop += k;
        if (stop > room) return speed(me.velocity, 0);
        double gap = gap(me.location);
        double lean = Math.signum(next) * tilt(gap, next, me);
        if (lean <= 0) return next;
        double back = turnRate(next);
        return v * lean * (lean / (2 * back) + 0.5) > gap - 0.05 ? speed(me.velocity, 0) : next;
    }

    /** One tick of the way to the wall at a pace. */
    private RobotState step(RobotState me, double pace) {
        double gap = gap(me.location);
        double next = safe(me, speed(me.velocity, pace));
        double turn = turnOrder(me, tilt(gap, next, me));
        double most = turnRate(me.velocity);
        double heading = me.heading + clamp(turn, -most, most);
        double x = clamp(me.location.x + next * Math.sin(heading), HALF, width - HALF);
        double y = clamp(me.location.y + next * Math.cos(heading), HALF, height - HALF);
        return RobotState.newBuilder().setLocation(new Point2D.Double(x, y)).setHeading(heading).setVelocity(next).setTime(me.time + 1).build();
    }

    /** The speed of the coming tick on the cheapest slide. */
    private double plan(RobotState me, int ticks, PathMover mover, MoveController ctrl, RobotState enemy) {
        int waves = mover.glideWaves(me, ctrl);
        int at = (int) (me.time - heldFrom);
        // The held slide goes on while it still ends as the gun cools, off the corner, and nothing new is in the air.
        if (held != null && at > 0 && waves == heldWaves && me.time - pricedAt < KEEP && at < held.length - 1 && held.length - 1 - at == ticks
                && Math.abs(me.velocity - held[at - 1]) < 1e-6) {
            return held[at];
        }
        List<double[]> firsts = List.of();
        for (int r = ticks; r < ticks + 12 && firsts.isEmpty(); r++) {
            firsts = slides(me.velocity, r, facing(me), along(me.location), length(), FIRST_PACES, FIRST_CHANGES);
        }
        held = null;
        if (firsts.isEmpty()) return speed(me.velocity, 0);
        mover.glideStart(enemy, firsts.size());
        double s0 = along(me.location);
        List<Track> paths = new ArrayList<>(firsts.size());
        Track[][] under = new Track[firsts.size()][];
        double[] cost = new double[firsts.size()];
        Integer[] order = new Integer[firsts.size()];
        for (int i = 0; i < firsts.size(); i++) {
            Track t = mover.track();
            t.add(me.location.x, me.location.y, me.heading, me.velocity, me.time);
            lay(t, me, s0, firsts.get(i), me.time);
            paths.add(t);
            under[i] = mover.glideUnder(t);
            cost[i] = mover.glidePrice(i, under[i], null, Double.POSITIVE_INFINITY);
            order[i] = i;
        }
        java.util.Arrays.sort(order, java.util.Comparator.comparingDouble(i -> cost[i]));
        double least = Double.POSITIVE_INFINITY;
        int best = order[0];
        Track tail = mover.track();
        for (int n = 0; n < Math.min(CARRY, order.length); n++) {
            int i = order[n];
            // A slide dearer alone than the best pair is taken to stay so: where the next one ends seldom changes that.
            if (cost[i] >= least) break;
            Track head = paths.get(i);
            int end = head.n - 1;
            double s = along(new Point2D.Double(head.x[end], head.y[end]));
            for (double[] second : slides(0, NEXT, facing(me), s, length(), SECOND_PACES, SECOND_CHANGES)) {
                lay(tail.clear(), me, s, second, head.time[end]);
                double price = mover.glidePrice(i, under[i], tail, least);
                if (price < least) {
                    least = price;
                    best = i;
                }
            }
        }
        mover.glideDone(paths.get(best));
        held = firsts.get(best);
        heldFrom = me.time;
        pricedAt = me.time;
        heldWaves = waves;
        return held[0];
    }

    /** Adds the ticks of a slide to {@code t}, on the wall's lane. */
    private void lay(Track t, RobotState me, double s, double[] speeds, long time) {
        double facing = facing(me);
        for (int k = 0; k < speeds.length; k++) {
            s += facing * speeds[k];
            Point2D.Double p = at(s);
            t.add(p.x, p.y, me.heading, speeds[k], time + k + 1);
        }
    }

    /**
     * The speeds of the slides of {@code ticks} ticks that end at the end speed, with the touch as one tick more:
     * one way or the other at the paces given, straight or changed for another once.
     */
    static List<double[]> slides(double from, int ticks, double facing, double s, double length, double[] paces, int[] changes) {
        List<double[]> out = new ArrayList<>(64);
        for (double second : paces) {
            for (int change : changes) {
                if (change >= ticks) break;
                for (double first : paces) {
                    if (change == 0 && first != paces[0]) break;
                    if (change > 0 && first == second) continue;
                    double[] v = play(from, ticks, first, second, change);
                    if (v == null || !inside(v, facing, s, length)) continue;
                    if (!holds(out, v)) out.add(v);
                }
            }
        }
        return out;
    }

    private static boolean holds(List<double[]> slides, double[] v) {
        for (double[] o : slides) if (java.util.Arrays.equals(o, v)) return true;
        return false;
    }

    /** One slide's speeds, tick by tick, the touch last; null when it cannot end at the end speed. */
    private static double[] play(double from, int ticks, double first, double second, int change) {
        double[] v = new double[ticks + 1];
        double at = from;
        for (int k = 0; k < ticks; k++) {
            int left = ticks - k - 1;
            double want = speed(at, k < change ? first : second);
            if (need(want) > left) {
                // Out of time for that pace: towards the end speed, the way we are going (or the pace's, at rest).
                double way = at != 0 ? Math.signum(at) : (k < change ? first : second) < 0 ? -1 : 1;
                want = speed(at, way * END_SPEED);
                if (need(want) > left) return null;
            }
            v[k] = want;
            at = want;
        }
        if (Math.abs(Math.abs(at) - END_SPEED) > 1e-9) return null;
        v[ticks] = Math.signum(at) * TOUCH_SPEED;
        return v;
    }

    /** The least ticks from speed {@code v} to the end speed, going the same way (either way from rest). */
    private static int need(double v) {
        double a = Math.abs(v);
        return (int) Math.ceil((a > END_SPEED ? (a - END_SPEED) / 2 : END_SPEED - a) - 1e-9);
    }

    private static boolean inside(double[] v, double facing, double s, double length) {
        double at = s;
        for (double x : v) {
            at += facing * x;
            if (at < HALF + CORNER && facing * x < 0 || at > length - HALF - CORNER && facing * x > 0) return false;
        }
        return true;
    }

    /** The engine's next speed from {@code v} when {@code want} is asked for. */
    static double speed(double v, double want) {
        if (want < 0) return 0 - speed(0 - v, 0 - want);
        if (v >= 0) return Math.max(v - 2, Math.min(want, v + 1));
        double rest = Math.min(1, -v / 2);
        return Math.min(want, v + (rest >= 1 ? 2 : rest * 2 + (1 - rest)));
    }

    /**
     * The tilt to the wall to be on after this tick's turn, for the speed {@code next} of the tick: what moves the
     * gap to its place, less where the body could not turn back in time.
     */
    private double tilt(double gap, double next, RobotState me) {
        double now = tiltNow(me);
        double turn = turnRate(me.velocity);
        double v = Math.abs(next);
        double way = next < 0 ? -1 : 1;
        if (v < 1e-9) return clamp(0, now - turn, now + turn);
        double over = gap - GAP;
        // On the way the lean is the one for full speed, so that a slow body turns along the wall and does not face it.
        double pace = gap > LANE ? FULL : v;
        double want = Math.asin(clamp((gap > LANE ? over / 3 : over) / pace, -1, 1));
        if (over > 0) {
            // What the body still drifts while it turns back to the wall's line, this tick's move with it, has to fit in the gap.
            double back = turnRate(next);
            if (gap > LANE) back = turnRate(FULL);
            want = Math.min(want, Math.min(Math.PI / 2, back * (Math.sqrt(0.25 + 2 * over / (pace * back)) - 0.5)));
        }
        want = clamp(want, way * now - turn, way * now + turn);
        // Never into the wall on a tick with no shot.
        double most = Math.asin(clamp((gap - 0.02) / v, -1, 1));
        return way * Math.max(Math.min(want, most), way * now - turn);
    }

    /** The turn order that takes the body to {@code tilt}. */
    private double turnOrder(RobotState me, double tilt) {
        return facing(me) * handed() * (tilt - tiltNow(me));
    }

    /** The body's tilt towards the wall off the wall's line, positive where going ahead nears the wall. */
    private double tiltNow(RobotState me) {
        double towards = wall * Math.PI / 2;
        return Math.asin(clamp(Math.cos(Angles.normalRelativeAngle(me.heading - towards)), -1, 1));
    }

    /** 1 where the body faces the way the wall's coordinate grows, -1 where it faces back. */
    private double facing(RobotState me) {
        return (wall % 2 == 0 ? Math.sin(me.heading) : Math.cos(me.heading)) >= 0 ? 1 : -1;
    }

    /** The sign that turns a facing into a turn to the wall: a right turn from the growing way nears east and south. */
    private double handed() {
        return wall == 1 || wall == 2 ? 1 : -1;
    }

    private double length() {
        return wall % 2 == 0 ? width : height;
    }

    private double along(Point2D.Double p) {
        return wall % 2 == 0 ? p.x : p.y;
    }

    private Point2D.Double at(double s) {
        double c = clamp(s, HALF, length() - HALF);
        switch (wall) {
            case 0: return new Point2D.Double(c, height - HALF - GAP);
            case 1: return new Point2D.Double(width - HALF - GAP, c);
            case 2: return new Point2D.Double(c, HALF + GAP);
            default: return new Point2D.Double(HALF + GAP, c);
        }
    }

    private double gap(Point2D.Double p) {
        return gap(wall, p);
    }

    private double gap(int side, Point2D.Double p) {
        switch (side) {
            case 0: return height - HALF - p.y;
            case 1: return width - HALF - p.x;
            case 2: return p.y - HALF;
            default: return p.x - HALF;
        }
    }

    /**
     * GLIDE-3: the chance that a bullet aimed anywhere a slide can take us meets the body: its width over the sweep
     * of angles that the reach along the wall gives, both seen from the enemy. It is high where the enemy looks
     * along the wall and where a corner cuts the reach.
     */
    double chance(int side, double s, Point2D.Double enemy, double bullet) {
        double length = side % 2 == 0 ? width : height;
        double foot = side % 2 == 0 ? enemy.x : enemy.y;
        double off = Math.max(1, gap(side, enemy));
        double apart = Math.hypot(off, s - foot);
        double reach = REACH * apart / bullet;
        double sweep = Math.atan2(Math.min(length - HALF, s + reach) - foot, off) - Math.atan2(Math.max(HALF, s - reach) - foot, off);
        double body = BODY * (off + Math.abs(s - foot)) / (apart * apart);
        return body / (body + Math.max(0, sweep));
    }

    /**
     * GLIDE-3: the wall with the least hits to come: the lowest chance near where the body would meet it over the
     * ticks counted, and the hits taken on the way. {@code from} is kept unless another is better by a margin.
     */
    int better(Point2D.Double me, Point2D.Double enemy, Point2D.Double ahead, double bullet, int from) {
        double ticks = Math.min(walls, WAY_LEFT * left);
        int best = from;
        double least = Double.POSITIVE_INFINITY;
        for (int i = 0; i < 4; i++) {
            double gap = gap(i, me);
            double length = i % 2 == 0 ? width : height;
            double s = i % 2 == 0 ? me.x : me.y;
            double wide = 60 + gap / 2;
            double low = 1;
            for (int k = -2; k <= 2; k++) {
                double at = clamp(s + k * wide / 2, HALF + CORNER, length - HALF - CORNER);
                low = Math.min(low, (chance(i, at, enemy, bullet) + chance(i, at, ahead, bullet)) / 2);
            }
            double hits = ticks * low + (i == from ? -WAY_GAIN : WAY_CHANCE * (gap / WAY_PACE + WAY_TURN));
            if (hits < least) {
                least = hits;
                best = i;
            }
        }
        return best;
    }

    /** The wall soonest reached, one the enemy stands near only when it is much the nearest. */
    private int choose(Point2D.Double me, Point2D.Double enemy) {
        int best = 0;
        double least = Double.POSITIVE_INFINITY;
        for (int i = 0; i < 4; i++) {
            double cost = gap(i, me) + Math.max(0, 300 - gap(i, enemy));
            if (cost < least) {
                least = cost;
                best = i;
            }
        }
        return best;
    }

    private static double turnRate(double velocity) {
        return Math.toRadians(10 - 0.75 * Math.abs(velocity));
    }

    private static double clamp(double v, double low, double high) {
        return Math.max(low, Math.min(high, v));
    }
}
