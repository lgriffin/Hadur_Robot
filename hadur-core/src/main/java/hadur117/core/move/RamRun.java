package hadur117.core.move;

import hadur117.core.model.BotOrders;
import hadur117.core.model.RobotState;
import hadur117.core.physics.Angles;
import hadur117.core.physics.BattleField;
import hadur117.core.physics.DiaUtils;

import java.awt.geom.Point2D;

/**
 * RAM-26: running from a charger on a committed lap, without reversing.
 *
 * <p>Bench truth logs of the field against 18 chargers (4 Dec 2026): inside 150 px the chargers hit us on 48% of
 * their shots, and BeepBoop, ScalarR and JKHydra on 28-31%. We reverse direction on 10.6% of the ticks a charger is
 * inside 150 px; those three on 0.2-0.6%, holding one run (BeepBoop and ScalarR drive away at full speed on 65-70%
 * of those ticks). We are also shot at 72 px from a wall, against 92-130 px for them. Every reversal of the surf or of the
 * ram escape is a stop the charger closes on, and a wall behind a straight run ends it.</p>
 *
 * <p>While the charger is inside {@link #start} px, the drive is a lap of a rectangle {@link #inset} px inside the
 * walls: the point {@link #LOOK} px along the lap from where we are, in the direction chosen on entry (the one whose
 * point is farther from the charger). The direction is kept; it flips only when the charger stands nearer to that point
 * than to us, inside {@value #CORNERED} px, and not twice within {@value #HOLD} ticks. It ends once the charger is past
 * {@code start + } {@value #RELEASE_MARGIN} px.</p>
 */
public final class RamRun {

    /** Look-ahead along the lap, px. */
    static final double LOOK = 150.0;
    /** The charger is this much nearer to the look-ahead point than we are, px, before the lap turns round. */
    static final double NEARER = 20.0;
    /** The lap turns round only with the charger inside this, px. */
    static final double CORNERED = 160.0;
    /** Ticks a direction is kept after a flip. */
    static final int HOLD = 30;
    /** The run ends this far past its start distance, px. */
    static final double RELEASE_MARGIN = 60.0;
    /** Default start distance, px. */
    public static final double START = 200.0;
    /** Default inset of the lap from the walls, px. */
    public static final double INSET = 90.0;

    private final BattleField battleField;
    private double start = START;
    private double inset = INSET;
    private boolean active;
    private int dir;
    private int sinceFlip;

    public RamRun(BattleField battleField) {
        this.battleField = battleField;
    }

    /** The start distance and the inset of the lap, px. */
    public void configure(double start, double inset) {
        this.start = start;
        this.inset = inset;
    }

    /** A new round: not running. */
    public void initRound() {
        active = false;
        dir = 0;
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
            dir = 0;
        }
        return active;
    }

    private double x0() { return inset; }
    private double y0() { return inset; }
    private double x1() { return battleField.width - inset; }
    private double y1() { return battleField.height - inset; }

    /** The length of the lap, px. */
    double perimeter() {
        return 2.0 * ((x1() - x0()) + (y1() - y0()));
    }

    /** The lap coordinate of the lap point nearest {@code p}; it grows clockwise (up the left side, along the top). */
    double project(Point2D.Double p) {
        double x = Math.max(x0(), Math.min(x1(), p.x));
        double y = Math.max(y0(), Math.min(y1(), p.y));
        double w = x1() - x0();
        double h = y1() - y0();
        double dl = x - x0();
        double dr = x1() - x;
        double db = y - y0();
        double dt = y1() - y;
        double m = Math.min(Math.min(dl, dr), Math.min(db, dt));
        if (m == dl) return y - y0();
        if (m == dt) return h + (x - x0());
        if (m == dr) return h + w + (y1() - y);
        return 2 * h + w + (x1() - x);
    }

    /** The lap point at coordinate {@code s} (wrapped). */
    Point2D.Double at(double s) {
        double w = x1() - x0();
        double h = y1() - y0();
        double p = perimeter();
        s = ((s % p) + p) % p;
        if (s < h) return new Point2D.Double(x0(), y0() + s);
        s -= h;
        if (s < w) return new Point2D.Double(x0() + s, y1());
        s -= w;
        if (s < h) return new Point2D.Double(x1(), y1() - s);
        s -= h;
        return new Point2D.Double(x1() - s, y0());
    }

    /**
     * The point to drive to, choosing and keeping the direction round the lap.
     *
     * @param me our centre, px
     * @param enemy the charger's centre, px
     */
    public Point2D.Double target(Point2D.Double me, Point2D.Double enemy) {
        double s = project(me);
        Point2D.Double cw = at(s + LOOK);
        Point2D.Double ccw = at(s - LOOK);
        sinceFlip++;
        if (dir == 0) {
            dir = cw.distance(enemy) >= ccw.distance(enemy) ? 1 : -1;
            sinceFlip = 0;
        } else {
            Point2D.Double ahead = dir == 1 ? cw : ccw;
            double here = me.distance(enemy);
            if (here < CORNERED && ahead.distance(enemy) < here - NEARER && sinceFlip >= HOLD) {
                dir = -dir;
                sinceFlip = 0;
            }
        }
        return dir == 1 ? cw : ccw;
    }

    /**
     * Writes this tick's drive: full speed toward the look-ahead point, the end needing less turn leading.
     *
     * @param orders the orders to write the drive into
     * @param me our state this tick
     * @param enemy the charger's centre, px
     */
    public void move(BotOrders.Builder orders, RobotState me, Point2D.Double enemy) {
        Point2D.Double t = target(me.location, enemy);
        double go = DiaUtils.absoluteBearing(me.location, t);
        double frontTurn = Angles.normalRelativeAngle(go - me.heading);
        double backTurn = Angles.normalRelativeAngle(go - me.heading - Math.PI);
        boolean front = Math.abs(frontTurn) <= Math.abs(backTurn);
        orders.maxVelocity(8.0);
        orders.turnRight(front ? frontTurn : backTurn);
        orders.ahead(front ? 100.0 : -100.0);
    }
}
