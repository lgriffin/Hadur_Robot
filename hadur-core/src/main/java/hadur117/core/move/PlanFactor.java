package hadur117.core.move;

import hadur117.core.physics.BattleField;
import hadur117.core.physics.EscapeRange;

import java.awt.geom.Point2D;

/**
 * CROWD-11: what a whole plan's danger is multiplied by for where its first leg ends. One number for the
 * plan, not one a wave: ending nearer the enemy than we started costs more, ending where the walls cut our
 * room to dodge costs more (squared), and ending where the walls cut the enemy's room costs less.
 */
public final class PlanFactor {

    /** What a plan's summed wave danger stands on before the factor, so a plan no wave prices still has a price. */
    public static final double FLOOR = 0.01;
    /** The least room counted, as a share of the open field's. */
    private static final double LEAST_ROOM = 0.03;

    private PlanFactor() {
    }

    /**
     * The factor.
     *
     * @param start where we are now
     * @param end where the plan's first leg ends
     * @param enemy where the enemy is now
     * @param bulletSpeed the speed of the bullets the rooms are measured for, px a tick
     * @param field the field
     * @return the factor, above 0
     */
    public static double factor(Point2D.Double start, Point2D.Double end, Point2D.Double enemy, double bulletSpeed,
                                BattleField field) {
        double closing = Math.exp(start.distance(enemy) / Math.max(1.0, end.distance(enemy)));
        double theirs = room(end, enemy, bulletSpeed, field);
        double ours = room(enemy, end, bulletSpeed, field);
        return closing * theirs / (ours * ours);
    }

    /** The share of the open field's escape range that {@code target} keeps from a gun at {@code source}. */
    static double room(Point2D.Double source, Point2D.Double target, double bulletSpeed, BattleField field) {
        return room(source.x, source.y, target.x, target.y, bulletSpeed, field);
    }

    /** {@link #room(Point2D.Double, Point2D.Double, double, BattleField)} on plain numbers. */
    static double room(double sx, double sy, double tx, double ty, double bulletSpeed, BattleField field) {
        if (Point2D.distance(sx, sy, tx, ty) < 1.0) return 1.0;
        double speed = Math.max(8.5, bulletSpeed);
        double[] reach = EscapeRange.reaches(field.width, field.height, sx, sy, tx, ty, speed);
        return Math.max(LEAST_ROOM, Math.min(1.0, (reach[0] + reach[1]) / (2.0 * Math.asin(8.0 / speed))));
    }
}
