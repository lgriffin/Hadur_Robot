package hadur117.core.move;

import hadur117.core.model.BotOrders;
import hadur117.core.model.RobotState;
import hadur117.core.model.Wave;
import hadur117.core.physics.Angles;
import hadur117.core.physics.BattleField;

import java.awt.geom.Point2D;
import java.util.List;
import java.util.Random;

/**
 * MOVE-97: the shuffle dodge. We stay in a tight patch of the field, 250 to 650 px from the enemy, and
 * move only when a shot is in the air: each tick we roll the body forward under nine drives (standing
 * still and the eight compass directions) with the engine's acceleration and turn limits, and take the
 * one that keeps our path furthest from where a shot aimed at us at fire time would pass, off the walls
 * and inside the range. With no shot in the air we stand, and change the way we face now and then so a
 * learning gun sees no steady pattern.
 *
 * <p>The danger line is the head-on line: from the enemy's position at fire time through ours. A late
 * sidestep out of that line, about 80 px clear of it, is the whole of the dodge; the surf's views are not read.
 * Deterministic from the round's seed. {@link #initRound} clears the state.</p>
 */
public final class ShuffleDodge {

    /** Ticks the plan rolls forward. */
    static final int HORIZON = 60;
    /** Ticks between our decision and the body acting on it. */
    static final int LATENCY = 2;
    /** A bullet this close to our centre is a hit, px. */
    static final double HIT = 26.0;
    /** Inside this clearance from the danger line a path is penalised, px. */
    static final double CLEAR = 80.0;
    static final double RANGE_MIN = 250.0;
    static final double RANGE_MAX = 650.0;
    static final double WALL = 40.0;
    /** Compass drives: none, then N, NE, E, SE, S, SW, W, NW as (dx, dy). */
    private static final double[][] DIRS = {
        {0, 0}, {0, 1}, {1, 1}, {1, 0}, {1, -1}, {0, -1}, {-1, -1}, {-1, 0}, {-1, 1}};

    private final BattleField field;
    private final Random rnd = new Random();
    private int current;
    private int hold;

    /** @param field the battlefield, for the wall and range terms */
    public ShuffleDodge(BattleField field) {
        this.field = field;
        initRound();
    }

    /** A new round: standing still, the random stream restarted. */
    public void initRound() {
        rnd.setSeed(7);
        current = 0;
        hold = 0;
    }

    /**
     * Writes this tick's drive into {@code orders}.
     *
     * @param orders the orders to write into
     * @param me our state this tick
     * @param enemy the enemy's location
     * @param waves the enemy's shots in the air, nearest first (none: stand)
     * @param now this tick
     */
    public void move(BotOrders.Builder orders, RobotState me, Point2D.Double enemy, List<Wave> waves, long now) {
        hold--;
        double best = Double.MAX_VALUE;
        int pick = current;
        for (int o = 0; o < DIRS.length; o++) {
            double c = cost(me, enemy, waves, now, o);
            if (o == current) c -= 4;
            if (c < best) {
                best = c;
                pick = o;
            }
        }
        if (waves.isEmpty()) {
            // Nothing to dodge: hold still, and now and then lean a step so the patch is not fixed.
            if (hold <= 0) {
                current = rnd.nextInt(3) == 0 ? 1 + rnd.nextInt(8) : 0;
                hold = 8 + rnd.nextInt(14);
            }
        } else if (pick != current && (hold <= 0 || best < 1e6)) {
            current = pick;
            hold = 8 + rnd.nextInt(14);
        }
        drive(orders, me, DIRS[current]);
    }

    /** The orders that follow compass direction {@code dir}: turn the shorter way, drive forward or back. */
    private static void drive(BotOrders.Builder orders, RobotState me, double[] dir) {
        orders.maxVelocity(8.0);
        if (dir[0] == 0 && dir[1] == 0) {
            orders.turnRight(0);
            orders.ahead(0);
            return;
        }
        double err = Angles.normalRelativeAngle(Math.atan2(dir[0], dir[1]) - me.heading);
        double side = 1;
        if (Math.abs(err) > Math.PI / 2) {
            err = Angles.normalRelativeAngle(err + Math.PI);
            side = -1;
        }
        orders.turnRight(err);
        orders.ahead(side * 1000);
    }

    private double cost(RobotState me, Point2D.Double enemy, List<Wave> waves, long now, int option) {
        double x = me.location.x, y = me.location.y, h = me.heading, v = me.velocity;
        double total = 0;
        double[] minD = new double[waves.size()];
        java.util.Arrays.fill(minD, 1e9);
        for (int k = 1; k <= HORIZON; k++) {
            double[] st = step(x, y, h, v, DIRS[k <= LATENCY ? current : option]);
            x = st[0];
            y = st[1];
            h = st[2];
            v = st[3];
            for (int i = 0; i < waves.size(); i++) {
                Wave w = waves.get(i);
                double radius = (now - w.fireTime + k) * w.bulletSpeed();
                double bx = w.sourceLocation.x + Math.sin(w.absBearing) * radius;
                double by = w.sourceLocation.y + Math.cos(w.absBearing) * radius;
                double d = Math.hypot(bx - x, by - y);
                if (d < minD[i]) minD[i] = d;
            }
            double wall = Math.min(Math.min(x, field.width - x), Math.min(y, field.height - y));
            if (wall < WALL) total += (WALL - wall) * 2;
            double range = Math.hypot(enemy.x - x, enemy.y - y);
            if (range < RANGE_MIN) total += (RANGE_MIN - range) * 0.5;
            else if (range > RANGE_MAX) total += (range - RANGE_MAX) * 0.2;
        }
        for (double m : minD) {
            if (m < HIT) total += 1e6;
            else if (m < CLEAR) total += (CLEAR - m) * (CLEAR - m) * 0.4;
        }
        return total;
    }

    /** One tick of the engine's body physics under a compass drive (zero vector: brake to a stop). */
    static double[] step(double x, double y, double h, double v, double[] dir) {
        double maxTurn = Math.toRadians(10 - 0.75 * Math.abs(v));
        if (dir[0] == 0 && dir[1] == 0) {
            v = Math.abs(v) <= 2 ? 0 : v - Math.signum(v) * 2;
        } else {
            double err = Angles.normalRelativeAngle(Math.atan2(dir[0], dir[1]) - h);
            double side = 1;
            if (Math.abs(err) > Math.PI / 2) {
                err = Angles.normalRelativeAngle(err + Math.PI);
                side = -1;
            }
            h += Math.max(-maxTurn, Math.min(maxTurn, err));
            v += v * side >= 0 ? side : side * 2;
            v = Math.max(-8, Math.min(8, v));
        }
        return new double[] {x + Math.sin(h) * v, y + Math.cos(h) * v, h, v};
    }
}
