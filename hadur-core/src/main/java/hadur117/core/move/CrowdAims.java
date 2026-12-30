package hadur117.core.move;

import hadur117.core.physics.BattleField;

/**
 * CROWD-10: the crowd's own simple aims, for banks whose aim members name them: where a gun that leads us
 * by a plain rule would fire. Each reads our state on one tick as the wave carries it
 * ({@code {x, y, heading, velocity, turn, mean velocity, shooter x, shooter y, ...}}) and gives the absolute
 * angle from the shooter.
 */
final class CrowdAims {

    /** Walk on straight at our speed until the bullet would reach us; walls are not there. */
    static final int WALK = 0;
    /** As {@link #WALK}, stopping for good where we would leave the field. */
    static final int WALK_STOP = 1;
    /** As {@link #WALK_STOP}, turning each tick as we last turned, as far as a robot at that speed can. */
    static final int ARC_STOP = 2;
    /** As {@link #WALK}, at our mean speed of late. */
    static final int WALK_MEAN = 3;
    /** One line: the bearing plus the arcsine of our speed across it over a bullet speed of 13. */
    static final int FIXED = 4;
    /** The rules' names, as a bank writes them. */
    static final String[] NAMES = {"walk", "walk-stop", "arc-stop", "walk-mean", "fixed-linear"};
    /** A bank's aim index for a rule of ours is this plus {@code 10 * ticks back + rule}. */
    static final int BASE = 1000;
    /** The bullet speed {@link #FIXED} assumes. */
    private static final double FIXED_SPEED = 13.0;
    /** No walk runs longer than this. */
    private static final int LONGEST = 200;

    private CrowdAims() {
    }

    /**
     * One rule's angle.
     *
     * @param rule one of the constants above
     * @param s our state on the tick the gun aimed
     * @param bulletSpeed the bullet's speed, px a tick
     * @param field the field, for the rules that stop at a wall; null for no walls
     * @param meanSpeed our mean speed of late, for {@link #WALK_MEAN}
     * @return the absolute angle from the shooter, radians
     */
    static double angle(int rule, double[] s, double bulletSpeed, BattleField field, double meanSpeed) {
        double fromX = s[6];
        double fromY = s[7];
        double x = s[0];
        double y = s[1];
        double heading = s[2];
        if (rule == FIXED) {
            double across = s[3] * Math.sin(heading - Math.atan2(x - fromX, y - fromY));
            return Math.atan2(x - fromX, y - fromY) + Math.asin(Math.max(-1.0, Math.min(1.0, across / FIXED_SPEED)));
        }
        double speed = rule == WALK_MEAN ? meanSpeed : s[3];
        double turn = 0;
        if (rule == ARC_STOP) {
            double most = Math.PI / 18.0 - Math.abs(speed) * Math.PI / 240.0;
            turn = Math.max(-most, Math.min(most, s[4]));
        }
        boolean walls = rule == WALK_STOP || rule == ARC_STOP;
        for (int tick = 1; tick <= LONGEST && tick * bulletSpeed < Math.hypot(x - fromX, y - fromY); tick++) {
            heading += turn;
            x += Math.sin(heading) * speed;
            y += Math.cos(heading) * speed;
            if (walls && field != null && !field.rectangle.contains(x, y)) {
                x = Math.max(field.rectangle.getMinX(), Math.min(field.rectangle.getMaxX(), x));
                y = Math.max(field.rectangle.getMinY(), Math.min(field.rectangle.getMaxY(), y));
                break;
            }
        }
        return Math.atan2(x - fromX, y - fromY);
    }
}
