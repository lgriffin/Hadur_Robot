package hadur117.core.move;

import hadur117.core.model.BotOrders;
import hadur117.core.model.RobotState;
import hadur117.core.physics.Angles;
import hadur117.core.physics.BattleField;
import hadur117.core.physics.DiaUtils;

import java.awt.geom.Point2D;

/**
 * MOVE-78: sliding out of contact with a charger.
 *
 * <p>Against a charger the ram escape holds us in contact: inside 45 px we stand still on about a third of
 * the ticks and a contact lasts past 20 ticks on 5-40% of episodes, where BeepBoop never stays 20 ticks and
 * stands still on 3-8% (bench truth logs, 9 chargers, 2026-11-28). Driving straight away (MOVE-75's break) runs into the wall
 * behind us and pins us there. BeepBoop leaves sideways, about 60 degrees off straight away.</p>
 *
 * <p>While active, the drive is the heading between {@link #MIN_OFF} and {@link #MAX_OFF} off straight away
 * with the longest free run before a wall (up to {@link #RUN}); the side chosen on entry is kept unless its
 * run falls under {@link #SHORT}. It starts inside {@link #START} px and ends past {@link #RELEASE}.</p>
 */
public final class ContactSlide {

    /** Centre distance, px, under which the slide starts (two robots touch at 36-51 px). */
    public static final double START = 50.0;
    /** Centre distance, px, past which the ram escape takes the drive back. */
    public static final double RELEASE = 80.0;
    static final double RUN = 200.0;
    static final double MIN_OFF = Math.toRadians(45);
    static final double MAX_OFF = Math.toRadians(105);
    static final double STEP = Math.toRadians(15);
    /** A side whose best run is under this, px, is given up for the other. */
    static final double SHORT = 40.0;

    private final BattleField battleField;
    private boolean active;
    private int side;

    public ContactSlide(BattleField battleField) {
        this.battleField = battleField;
    }

    /** A new round: not in contact. */
    public void initRound() {
        active = false;
        side = 0;
    }

    /**
     * @param distance the centre distance to the enemy this tick, px
     * @return whether the slide drives this tick
     */
    public boolean update(double distance) {
        if (distance < START) active = true;
        else if (distance > RELEASE) {
            active = false;
            side = 0;
        }
        return active;
    }

    /** The best heading on one side (+1 clockwise of straight away, -1 the other) and its run, px. */
    double[] best(Point2D.Double me, double away, int s) {
        double bh = away + s * MIN_OFF;
        double br = -1;
        for (double off = MIN_OFF; off <= MAX_OFF + 1e-9; off += STEP) {
            double h = away + s * off;
            double run = Math.min(RUN, wallRun(me, h));
            if (run > br + 1e-9) {
                br = run;
                bh = h;
            }
        }
        return new double[] {bh, br};
    }

    /**
     * The heading to slide out on.
     *
     * @param me our centre, px
     * @param enemy the enemy's centre, px
     * @return the absolute heading, radians
     */
    public double heading(Point2D.Double me, Point2D.Double enemy) {
        double away = DiaUtils.absoluteBearing(enemy, me);
        double[] cw = best(me, away, 1);
        double[] ccw = best(me, away, -1);
        if (side == 0 || (side == 1 ? cw[1] : ccw[1]) < SHORT) side = cw[1] >= ccw[1] ? 1 : -1;
        return side == 1 ? cw[0] : ccw[0];
    }

    /** How far a robot's centre can go from {@code from} along {@code heading} before a wall, px. */
    double wallRun(Point2D.Double from, double heading) {
        double sin = Math.sin(heading);
        double cos = Math.cos(heading);
        double run = Double.POSITIVE_INFINITY;
        if (sin > 1e-9) run = Math.min(run, (battleField.width - 18.0 - from.x) / sin);
        if (sin < -1e-9) run = Math.min(run, (18.0 - from.x) / sin);
        if (cos > 1e-9) run = Math.min(run, (battleField.height - 18.0 - from.y) / cos);
        if (cos < -1e-9) run = Math.min(run, (18.0 - from.y) / cos);
        return Math.max(0.0, run);
    }

    /**
     * Writes this tick's drive: full speed on {@link #heading}, the end needing less turn leading.
     *
     * @param orders the orders to write the drive into
     * @param me our state this tick
     * @param enemy the enemy's centre, px
     */
    public void move(BotOrders.Builder orders, RobotState me, Point2D.Double enemy) {
        double go = heading(me.location, enemy);
        double frontTurn = Angles.normalRelativeAngle(go - me.heading);
        double backTurn = Angles.normalRelativeAngle(go - me.heading - Math.PI);
        boolean front = Math.abs(frontTurn) <= Math.abs(backTurn);
        orders.maxVelocity(8.0);
        orders.turnRight(front ? frontTurn : backTurn);
        orders.ahead(front ? 100.0 : -100.0);
    }
}
