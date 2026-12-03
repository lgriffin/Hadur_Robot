package hadur117.core.move;

import hadur117.core.model.BotOrders;
import hadur117.core.model.RobotState;
import hadur117.core.physics.BattleField;
import hadur117.core.physics.DiaUtils;

import java.awt.geom.Point2D;

/**
 * MOVE-79: getting out of a wall pin against a close enemy.
 *
 * <p>Bench truth logs of the 24 robots both we and BeepBoop surf (2026-12-02): bullets fired while our centre is
 * within 80 px of a wall and the enemy is within 300 px hit 6.35% against 3.5% at the same range in the open, and
 * on Ares, Tyr, Oranges and Ender 19%. Inside that cell the hits sit where we have almost no lateral speed
 * (about 10% under 3 px a tick against 4% over 6): we are held against the wall, not running along it.</p>
 *
 * <p>While active the drive is {@link ClinchBreak}'s heading, the one that ends furthest from the enemy. It starts
 * when the centre is within {@link #WALL_START} px of a wall, the enemy within {@link #START} px and our lateral
 * speed under {@link #LATERAL}; it ends past {@link #WALL_RELEASE} px from the wall or {@link #RELEASE} px from the
 * enemy. It drives only where the surf would, after the ram escape, the mirror drive, the contact slide, MOVE-75's
 * break and the stop-and-go mover.</p>
 */
public final class WallPin {

    /** Wall distance, px, under which the pin starts. */
    public static final double WALL_START = 80.0;
    /** Wall distance, px, past which the pin ends. */
    public static final double WALL_RELEASE = 110.0;
    /** Enemy distance, px, under which the pin starts. */
    public static final double START = 300.0;
    /** Enemy distance, px, past which the pin ends. */
    public static final double RELEASE = 340.0;
    /** Lateral speed, px a tick, under which we count as held. */
    public static final double LATERAL = 3.0;

    private final BattleField battleField;
    private final ClinchBreak drive;
    private boolean active;

    /** @param battleField the field */
    public WallPin(BattleField battleField) {
        this.battleField = battleField;
        this.drive = new ClinchBreak(battleField);
    }

    /** A new round: not pinned. */
    public void initRound() {
        active = false;
    }

    /**
     * Reads this tick and latches.
     *
     * @param me our state
     * @param enemy the enemy's centre, px
     * @return whether the pin drive runs this tick
     */
    public boolean update(RobotState me, Point2D.Double enemy) {
        double wall = Math.min(Math.min(me.location.x, battleField.width - me.location.x),
            Math.min(me.location.y, battleField.height - me.location.y));
        double distance = me.location.distance(enemy);
        if (wall > WALL_RELEASE || distance > RELEASE) {
            active = false;
        } else if (!active && wall < WALL_START && distance < START) {
            double bearing = DiaUtils.absoluteBearing(me.location, enemy);
            double lateral = Math.abs(me.velocity * Math.sin(me.heading - bearing));
            if (lateral < LATERAL) active = true;
        }
        return active;
    }

    /**
     * Writes this tick's drive.
     *
     * @param orders the orders to write into
     * @param me our state
     * @param enemy the enemy's centre, px
     */
    public void move(BotOrders.Builder orders, RobotState me, Point2D.Double enemy) {
        drive.move(orders, me, enemy);
    }
}
