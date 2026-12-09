package hadur117.core.move;

import hadur117.core.physics.Angles;

/**
 * MOVE-98: a steady drift away from the enemy added to the drive the surf ordered. The velocity the surf asked for plus
 * a drift of {@code rate} px a tick straight away from the enemy, the drift fading to nothing as the way back nears a
 * wall (full 85 px off every wall, none at 40 px).
 */
public final class RetreatDrive {

    private RetreatDrive() {
    }

    /**
     * The blended drive.
     *
     * @param x our x
     * @param y our y
     * @param heading our heading, radians clockwise from north
     * @param enemyX the enemy's x
     * @param enemyY the enemy's y
     * @param turn the body turn the surf ordered, radians
     * @param ahead the distance the surf ordered, px (negative is backwards)
     * @param cap the speed cap the surf ordered
     * @param rate the drift's speed, px a tick
     * @param width the field's width
     * @param height the field's height
     * @return {turn, ahead, maxVelocity} to order instead, or null where the surf's drive stands
     */
    public static double[] blend(double x, double y, double heading, double enemyX, double enemyY,
                                 double turn, double ahead, double cap, double rate, double width, double height) {
        if (Double.isNaN(turn) || Double.isNaN(ahead) || ahead == 0 || Double.isNaN(cap) || cap <= 0) return null;
        if (Math.hypot(x - enemyX, y - enemyY) < 1) return null;
        double away = Math.atan2(x - enemyX, y - enemyY);
        double px = x + 60 * Math.sin(away);
        double py = y + 60 * Math.cos(away);
        double w = Math.min(Math.min(px, py), Math.min(width - px, height - py));
        double k = rate * Math.max(0.0, Math.min(1.0, (w - 40) / 45));
        if (k <= 0) return null;
        double dir = ahead >= 0 ? heading + turn : heading + turn + Math.PI;
        double speed = Math.min(8.0, cap);
        double vx = speed * Math.sin(dir) + k * Math.sin(away);
        double vy = speed * Math.cos(dir) + k * Math.cos(away);
        double bh = Math.atan2(vx, vy);
        double frontTurn = Angles.normalRelativeAngle(bh - heading);
        double backTurn = Angles.normalRelativeAngle(bh - heading - Math.PI);
        boolean front = Math.abs(frontTurn) <= Math.abs(backTurn);
        return new double[] {front ? frontTurn : backTurn, front ? 100.0 : -100.0, Math.min(8.0, Math.hypot(vx, vy))};
    }
}
