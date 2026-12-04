package hadur117.core.move;

import hadur117.core.model.BotOrders;
import hadur117.core.model.RobotState;
import hadur117.core.physics.BattleField;

import java.awt.geom.Point2D;

/**
 * RAM-26: holding a continuous circle against a charger, at full speed.
 *
 * <p>Bench truth logs of the field against 13 chargers (4 Dec 2026): nobody breaks contact (20 ticks after a charger
 * gets inside 100 px none of BeepBoop, ScalarR, JKHydra, DrussGT or master is past 200 px again), so the contact is
 * fought at 64-80 px. What separates the defenders hit on 28-31% of close shots from master (48%) is the path:
 * BeepBoop turns at 94% of the car's maximum turn rate for its speed, a continuous circle at full speed, and ScalarR,
 * JKHydra and DrussGT at 80-84%; master is at 52%, with 44% of its near ticks nearly straight, stands still on 11% of
 * them (95% of the shots fired then hit), and flips its acceleration 12.5 times in 100 ticks against 1.7-4.1. A
 * committed straight lap lost 12 points on the same chargers: linear aims hit it on 64% of shots.</p>
 *
 * <p>While the charger is inside {@link #start} px, the drive is full speed with a turn of {@link #turnShare} of the
 * most the car can turn at its speed, the same way every tick: a circle of about 125 px radius at full speed. The way
 * (right or left) is chosen on entry as the one whose circle fits the field and keeps the charger outside it; it turns
 * over only when its circle would leave the field and the other fits better, and not twice within {@value #HOLD}
 * ticks. It ends once the charger is past {@code start + } {@value #RELEASE_MARGIN} px.</p>
 */
public final class RamRun {

    /** The run ends this far past its start distance, px. */
    static final double RELEASE_MARGIN = 60.0;
    /** Ticks a way is kept after it turns over. */
    static final int HOLD = 20;
    /** The circle may touch within this of the robot-centre limit before it counts as leaving the field, px. */
    static final double SLACK = 10.0;
    /** Default start distance, px. */
    public static final double START = 200.0;
    /** Default share of the most the car can turn at its speed. */
    public static final double TURN = 0.92;

    private final BattleField battleField;
    private double start = START;
    private double turnShare = TURN;
    private boolean active;
    private int way;
    private int sinceFlip;

    public RamRun(BattleField battleField) {
        this.battleField = battleField;
    }

    /** The start distance, px, and the share of the most the car can turn. */
    public void configure(double start, double turnShare) {
        this.start = start;
        this.turnShare = turnShare;
    }

    /** A new round: not running. */
    public void initRound() {
        active = false;
        way = 0;
        sinceFlip = HOLD;
    }

    /**
     * @param distance the centre distance to the charger this tick, px
     * @return whether the run drives this tick
     */
    public boolean update(double distance) {
        if (distance < start) active = true;
        else if (distance > start + RELEASE_MARGIN) {
            active = false;
            way = 0;
        }
        return active;
    }

    /** The most the car turns in one tick at speed {@code v}, radians (Robocode: 10 - 0.75 |v| degrees). */
    static double maxTurn(double v) {
        return Math.toRadians(10.0 - 0.75 * Math.min(8.0, Math.abs(v)));
    }

    /** The radius, px, of the circle at full speed with this share of the most the car can turn. */
    double radius() {
        return 8.0 / (maxTurn(8.0) * turnShare);
    }

    /** The centre of the circle driven from {@code me} on {@code heading}, turning {@code way} (+1 right, -1 left). */
    Point2D.Double centre(Point2D.Double me, double heading, int way) {
        double r = radius();
        double a = heading + way * Math.PI / 2;
        return new Point2D.Double(me.x + Math.sin(a) * r, me.y + Math.cos(a) * r);
    }

    /** How far, px, the circle round {@code c} leaves the field the centre of a robot may be in; 0 when it fits. */
    double overshoot(Point2D.Double c) {
        double r = radius();
        double over = 0;
        over = Math.max(over, 18.0 + r - SLACK - c.x);
        over = Math.max(over, c.x + r + 18.0 - SLACK - battleField.width);
        over = Math.max(over, 18.0 + r - SLACK - c.y);
        over = Math.max(over, c.y + r + 18.0 - SLACK - battleField.height);
        return over;
    }

    /**
     * Chooses and keeps the way round: on entry the circle that fits the field best, then the charger outside it; later
     * it turns over only when the circle it is on leaves the field and the other fits better.
     *
     * @return +1 to turn right, -1 to turn left
     */
    int choose(Point2D.Double me, double heading, Point2D.Double enemy) {
        sinceFlip++;
        Point2D.Double right = centre(me, heading, 1);
        Point2D.Double left = centre(me, heading, -1);
        double or = overshoot(right);
        double ol = overshoot(left);
        if (way == 0) {
            if (Math.abs(or - ol) > 1e-9) way = or < ol ? 1 : -1;
            else way = right.distance(enemy) >= left.distance(enemy) ? 1 : -1;
            sinceFlip = 0;
        } else {
            double on = way == 1 ? or : ol;
            double other = way == 1 ? ol : or;
            if (on > 0 && other < on && sinceFlip >= HOLD) {
                way = -way;
                sinceFlip = 0;
            }
        }
        return way;
    }

    /**
     * Writes this tick's drive: full speed, forward, turning the same way by the set share of the most the car can.
     *
     * @param orders the orders to write the drive into
     * @param me our state this tick
     * @param enemy the charger's centre, px
     */
    public void move(BotOrders.Builder orders, RobotState me, Point2D.Double enemy) {
        int w = choose(me.location, me.heading, enemy);
        orders.maxVelocity(8.0);
        orders.turnRight(w * maxTurn(me.velocity) * turnShare);
        orders.ahead(100.0);
    }
}
