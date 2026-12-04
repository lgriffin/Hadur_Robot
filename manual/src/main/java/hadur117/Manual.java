package hadur117;

import java.awt.event.KeyEvent;
import robocode.AdvancedRobot;
import robocode.Rules;
import robocode.ScannedRobotEvent;
import robocode.util.Utils;

/**
 * A robot a person drives by hand, to try out movement against a real opponent.
 *
 * <p>The body is yours; the gun and radar are automatic so attention stays on where to stand.
 * Keys, with the battle view focused:</p>
 * <ul>
 *   <li>W, S: drive forward or back; A, D: turn left or right (car mode), or in screen mode
 *       drive towards the screen's up, down, left or right and let the robot pick the shorter turn</li>
 *   <li>M: switch between car and screen mode</li>
 *   <li>Space: fire at the current power (held fires every time the gun is cool)</li>
 *   <li>1, 2, 3: bullet power 1, 2 or 3</li>
 * </ul>
 *
 * <p>Every change of keys, power or mode prints one {@code K} line (see {@code record}), which the
 * bench's console log keeps beside the true positions. Nothing here touches Hadur's play.</p>
 */
public class Manual extends AdvancedRobot {

    /** Bits of {@link #keys}. */
    static final int FWD = 1, BACK = 2, LEFT = 4, RIGHT = 8, FIRE = 16;
    /** A distance larger than any wall run, so the engine keeps accelerating until told otherwise. */
    private static final double FAR = 10_000;

    private static volatile int keys;
    private static volatile double power = 2;
    private static volatile boolean screenMode;

    private double enemyX, enemyY, enemyHeading, enemyVelocity;
    private boolean enemySeen;
    private String lastRecorded = "";

    @Override
    public void run() {
        setAdjustGunForRobotTurn(true);
        setAdjustRadarForGunTurn(true);
        setAdjustRadarForRobotTurn(true);
        enemySeen = false;
        keys = 0; // a key held across the round break has no new press event to count
        lastRecorded = "";
        record();
        while (true) {
            steer();
            if (!enemySeen) {
                setTurnRadarRightRadians(Double.POSITIVE_INFINITY);
            }
            fireIfAsked();
            record();
            execute();
        }
    }

    @Override
    public void onScannedRobot(ScannedRobotEvent e) {
        double bearing = getHeadingRadians() + e.getBearingRadians();
        enemyX = getX() + e.getDistance() * Math.sin(bearing);
        enemyY = getY() + e.getDistance() * Math.cos(bearing);
        enemyHeading = e.getHeadingRadians();
        enemyVelocity = e.getVelocity();
        enemySeen = true;
        // Radar: swing past the enemy so it stays in the beam.
        setTurnRadarRightRadians(2 * Utils.normalRelativeAngle(bearing - getRadarHeadingRadians()));
        // Gun: aim where a target holding its heading and speed will be when the bullet arrives.
        double bulletSpeed = Rules.getBulletSpeed(power);
        double px = enemyX, py = enemyY;
        for (int i = 0; i < 60; i++) {
            double travel = Math.hypot(px - getX(), py - getY()) / bulletSpeed;
            px = clamp(enemyX + Math.sin(enemyHeading) * enemyVelocity * travel, 18, getBattleFieldWidth() - 18);
            py = clamp(enemyY + Math.cos(enemyHeading) * enemyVelocity * travel, 18, getBattleFieldHeight() - 18);
        }
        double aim = Math.atan2(px - getX(), py - getY());
        setTurnGunRightRadians(Utils.normalRelativeAngle(aim - getGunHeadingRadians()));
    }

    private void steer() {
        int k = keys;
        if (screenMode) {
            steerScreen(k);
            return;
        }
        setAhead((k & FWD) != 0 ? FAR : (k & BACK) != 0 ? -FAR : 0);
        setTurnRight((k & RIGHT) != 0 ? FAR : (k & LEFT) != 0 ? -FAR : 0);
    }

    /** W up, S down, A left, D right on the screen; opposite keys cancel; two keys make a diagonal. */
    private void steerScreen(int k) {
        double dx = ((k & RIGHT) != 0 ? 1 : 0) - ((k & LEFT) != 0 ? 1 : 0);
        double dy = ((k & FWD) != 0 ? 1 : 0) - ((k & BACK) != 0 ? 1 : 0);
        if (dx == 0 && dy == 0) {
            setAhead(0);
            setTurnRightRadians(0);
            return;
        }
        double want = Math.atan2(dx, dy);
        double err = Utils.normalRelativeAngle(want - getHeadingRadians());
        double side = 1;
        if (Math.abs(err) > Math.PI / 2) {
            err = Utils.normalRelativeAngle(err + Math.PI);
            side = -1;
        }
        setTurnRightRadians(err);
        setAhead(side * FAR);
    }

    private void fireIfAsked() {
        if ((keys & FIRE) != 0 && enemySeen && getGunHeat() == 0
                && Math.abs(getGunTurnRemainingRadians()) < Math.toRadians(4)) {
            setFire(power);
        }
    }

    /**
     * Prints {@code K,time,keys,power,mode} when any of them changed. Keys read as letters in the
     * order W S A D and F for fire, "-" for none.
     */
    private void record() {
        int k = keys;
        String letters = ((k & FWD) != 0 ? "W" : "") + ((k & BACK) != 0 ? "S" : "")
            + ((k & LEFT) != 0 ? "A" : "") + ((k & RIGHT) != 0 ? "D" : "") + ((k & FIRE) != 0 ? "F" : "");
        String now = (letters.isEmpty() ? "-" : letters) + "," + power + "," + (screenMode ? "screen" : "car");
        if (!now.equals(lastRecorded)) {
            lastRecorded = now;
            out.println("K," + getTime() + "," + now);
        }
    }

    @Override
    public void onKeyPressed(KeyEvent e) {
        switch (e.getKeyCode()) {
            case KeyEvent.VK_W: keys |= FWD; break;
            case KeyEvent.VK_S: keys |= BACK; break;
            case KeyEvent.VK_A: keys |= LEFT; break;
            case KeyEvent.VK_D: keys |= RIGHT; break;
            case KeyEvent.VK_SPACE: keys |= FIRE; break;
            case KeyEvent.VK_1: power = 1; break;
            case KeyEvent.VK_2: power = 2; break;
            case KeyEvent.VK_3: power = 3; break;
            case KeyEvent.VK_M: screenMode = !screenMode; break;
            default: break;
        }
    }

    @Override
    public void onKeyReleased(KeyEvent e) {
        switch (e.getKeyCode()) {
            case KeyEvent.VK_W: keys &= ~FWD; break;
            case KeyEvent.VK_S: keys &= ~BACK; break;
            case KeyEvent.VK_A: keys &= ~LEFT; break;
            case KeyEvent.VK_D: keys &= ~RIGHT; break;
            case KeyEvent.VK_SPACE: keys &= ~FIRE; break;
            default: break;
        }
    }

    private static double clamp(double v, double lo, double hi) {
        return Math.max(lo, Math.min(hi, v));
    }
}
