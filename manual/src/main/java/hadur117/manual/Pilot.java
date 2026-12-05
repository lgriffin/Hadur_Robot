package hadur117.manual;

import java.awt.Dimension;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.event.InputEvent;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import robocode.control.events.BattleAdaptor;
import robocode.control.events.RoundStartedEvent;
import robocode.control.events.TurnEndedEvent;
import robocode.control.snapshot.BulletState;
import robocode.control.snapshot.IBulletSnapshot;
import robocode.control.snapshot.IRobotSnapshot;
import robocode.control.snapshot.ITurnSnapshot;
import robocode.control.snapshot.RobotState;

/**
 * A stand-in for a person's hands: watches the battle through the engine's snapshots and presses
 * W A S D on the real window with {@link java.awt.Robot}, so {@link hadur117.Manual} sees the same
 * key events a person would send. Each turn it tries nine moves (eight directions
 * and standing still), rolls our body forward under each with the engine's acceleration and turn
 * rules, and presses the move whose path stays furthest from the enemy bullets in the air,
 * away from the walls and inside a comfortable range of the enemy. It fires only when told to, by holding
 * space, which has {@link hadur117.Manual} fire its automatic gun whenever the gun is cool.
 */
final class Pilot extends BattleAdaptor {

    private static final double[][] DIRS = {
        {0, 0}, {0, 1}, {1, 1}, {1, 0}, {1, -1}, {0, -1}, {-1, -1}, {-1, 0}, {-1, 1}};
    /** Turns between the pilot's decision and the robot acting on it. */
    private static final int LATENCY = 2;
    private static final int HORIZON = 60;
    private static final double W = 800, H = 600;

    private final Robot hands;
    private final String us;
    private final boolean fire;
    private boolean trigger;
    private volatile boolean done;
    /** Plan against the head-on line of each shot, as a robot that cannot see bullets must, instead of the bullet's true heading. */
    private final boolean blind;
    private final java.util.Map<Integer, Double> headOn = new java.util.HashMap<>();
    private final Random rnd = new Random(7);
    private boolean w, a, s, d;
    private boolean armed;
    private int current;
    private int hold;

    Pilot(String us, boolean fire, boolean blind) throws java.awt.AWTException {
        this.us = us;
        this.fire = fire;
        this.blind = blind;
        this.hands = new Robot();
    }

    @Override
    public void onRoundStarted(RoundStartedEvent e) {
        // The robot clears its keys at a round start, so the keys must be pressed afresh.
        set(false, false, false, false);
        hands.keyRelease(KeyEvent.VK_SPACE);
        trigger = false;
        if (fire) tap(KeyEvent.VK_1); // power 1, a sensible price per shot
        current = 0;
        hold = 0;
        if (!armed) {
            armed = true;
            java.awt.Point at = battleView();
            hands.mouseMove(at.x, at.y);
            hands.delay(200);
            hands.mousePress(InputEvent.BUTTON1_DOWN_MASK);
            hands.mouseRelease(InputEvent.BUTTON1_DOWN_MASK);
            hands.delay(200);
            tap(KeyEvent.VK_M); // screen steering
        }
    }

    /** The middle of the largest showing window of this JVM (the battle window), else of the screen. */
    private static java.awt.Point battleView() {
        java.awt.Window best = null;
        for (java.awt.Window w : java.awt.Window.getWindows()) {
            if (!w.isShowing()) continue;
            if (best == null || w.getWidth() * w.getHeight() > best.getWidth() * best.getHeight()) best = w;
        }
        if (best != null) {
            java.awt.Point p = best.getLocationOnScreen();
            return new java.awt.Point(p.x + best.getWidth() / 2, p.y + best.getHeight() / 2);
        }
        Dimension sz = Toolkit.getDefaultToolkit().getScreenSize();
        return new java.awt.Point(sz.width / 2, sz.height / 2 - 40);
    }

    /** No key stays held once the battle is over. */
    @Override
    public void onBattleCompleted(robocode.control.events.BattleCompletedEvent e) {
        release();
    }

    /** Lets go of every key for good; a turn that ends after this presses nothing. */
    synchronized void release() {
        done = true;
        set(false, false, false, false);
        hands.keyRelease(KeyEvent.VK_SPACE);
        trigger = false;
    }

    @Override
    public void onTurnEnded(TurnEndedEvent e) {
        ITurnSnapshot snap = e.getTurnSnapshot();
        IRobotSnapshot me = null, en = null;
        for (IRobotSnapshot r : snap.getRobots()) {
            if (r.getName().startsWith(us)) me = r; else en = r;
        }
        if (done || me == null || en == null || me.getState() == RobotState.DEAD) return;
        if (fire) {
            // Hold the trigger only while we are not behind on energy, as Hadur's own fire rule does.
            boolean want = me.getEnergy() > en.getEnergy() - 2 || en.getEnergy() < 4;
            if (want != trigger) { key(KeyEvent.VK_SPACE, want); trigger = want; }
        }
        List<double[]> bullets = new ArrayList<>(); // x, y, heading, speed
        for (IBulletSnapshot b : snap.getBullets()) {
            if (b.getOwnerIndex() == me.getRobotIndex()) continue;
            if (b.getState() != BulletState.FIRED && b.getState() != BulletState.MOVING) continue;
            double heading = b.getHeading();
            if (blind) {
                // The first sighting fixes the line: from the bullet's place back to where we stood.
                final double mx = me.getX(), my = me.getY(), bx = b.getX(), by = b.getY();
                heading = headOn.computeIfAbsent(b.getBulletId(), id -> Math.atan2(mx - bx, my - by));
            }
            bullets.add(new double[] {b.getX(), b.getY(), heading, 20 - 3 * b.getPower()});
        }
        hold--;
        double best = Double.MAX_VALUE;
        int pick = current;
        for (int o = 0; o < DIRS.length; o++) {
            double c = cost(me, en, bullets, o);
            if (o == current) c -= 4;
            if (c < best) { best = c; pick = o; }
        }
        if (pick != current && (hold <= 0 || best < 1e6 && bullets.size() > 0)) {
            current = pick;
            hold = 8 + rnd.nextInt(14);
            double[] v = DIRS[pick];
            set(v[1] > 0, v[1] < 0, v[0] < 0, v[0] > 0);
        }
    }

    private double cost(IRobotSnapshot me, IRobotSnapshot en, List<double[]> bullets, int option) {
        double x = me.getX(), y = me.getY(), h = me.getBodyHeading(), v = me.getVelocity();
        double total = 0;
        double[] minD = new double[bullets.size()];
        java.util.Arrays.fill(minD, 1e9);
        for (int k = 1; k <= HORIZON; k++) {
            double[] dir = DIRS[k <= LATENCY ? current : option];
            double[] st = step(x, y, h, v, dir);
            x = st[0]; y = st[1]; h = st[2]; v = st[3];
            for (int i = 0; i < bullets.size(); i++) {
                double[] b = bullets.get(i);
                double bx = b[0] + Math.sin(b[2]) * b[3] * k, by = b[1] + Math.cos(b[2]) * b[3] * k;
                double dd = Math.hypot(bx - x, by - y);
                if (dd < minD[i]) minD[i] = dd;
            }
            double wall = Math.min(Math.min(x, W - x), Math.min(y, H - y));
            if (wall < 40) total += (40 - wall) * 2;
            double range = Math.hypot(en.getX() - x, en.getY() - y);
            if (range < 250) total += (250 - range) * 0.5;
            else if (range > 650) total += (range - 650) * 0.2;
        }
        for (double m : minD) {
            if (m < 26) total += 1e6;
            else if (m < 80) total += (80 - m) * (80 - m) * 0.4;
        }
        return total;
    }

    /** One turn of the engine's body physics under a screen direction (zero vector: stop). */
    private static double[] step(double x, double y, double h, double v, double[] dir) {
        double maxTurn = Math.toRadians(10 - 0.75 * Math.abs(v));
        double target;
        if (dir[0] == 0 && dir[1] == 0) {
            target = 0;
            v = Math.abs(v) <= 2 ? 0 : v - Math.signum(v) * 2;
        } else {
            double want = Math.atan2(dir[0], dir[1]);
            double err = norm(want - h);
            double side = 1;
            if (Math.abs(err) > Math.PI / 2) { err = norm(err + Math.PI); side = -1; }
            h += Math.max(-maxTurn, Math.min(maxTurn, err));
            if (v * side >= 0) v += side; else v += side * 2;
            v = Math.max(-8, Math.min(8, v));
        }
        double nx = Math.max(18, Math.min(W - 18, x + Math.sin(h) * v));
        double ny = Math.max(18, Math.min(H - 18, y + Math.cos(h) * v));
        if (nx != x + Math.sin(h) * v || ny != y + Math.cos(h) * v) v = 0; // the engine stops a body at a wall
        return new double[] {nx, ny, h, v};
    }

    private static double norm(double a) {
        while (a > Math.PI) a -= 2 * Math.PI;
        while (a < -Math.PI) a += 2 * Math.PI;
        return a;
    }

    private void set(boolean nw, boolean ns, boolean na, boolean nd) {
        if (nw != w) { key(KeyEvent.VK_W, nw); w = nw; }
        if (ns != s) { key(KeyEvent.VK_S, ns); s = ns; }
        if (na != a) { key(KeyEvent.VK_A, na); a = na; }
        if (nd != d) { key(KeyEvent.VK_D, nd); d = nd; }
    }

    private void key(int code, boolean down) {
        if (down) hands.keyPress(code); else hands.keyRelease(code);
    }

    private void tap(int code) {
        hands.keyPress(code);
        hands.keyRelease(code);
    }
}
