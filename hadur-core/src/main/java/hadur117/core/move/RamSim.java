package hadur117.core.move;

import hadur117.core.physics.BattleField;

/**
 * MOVE-156: a charger-simulating drive. Each tick it plays six plans (ahead, back or halt, each turning away on either
 * side) forward against a charger simulated as pure pursuit of where we will be, and drives the first tick of the plan
 * whose end is furthest from the charger and from a wall.
 */
final class RamSim {
    /** Ticks each plan is played. */
    static final int HORIZON = 20;
    private static final double R = 18.0;

    private final BattleField bf;

    private final int horizon;

    private int aimMask = 7;
    boolean restrictOn = true;
    double hysteresis = 0.10;
    private int lastDir = 0;
    private int lastSide = 0;

    void setAimMask(int mask) {
        aimMask = mask;
    }

    RamSim(BattleField bf, int horizon) {
        this.bf = bf;
        this.horizon = horizon;
    }

    /** One simulated bot: location, heading (radians clockwise from north) and velocity. */
    static final class S {
        double x, y, h, v;

        S(double x, double y, double h, double v) {
            this.x = x;
            this.y = y;
            this.h = h;
            this.v = v;
        }

        S copy() {
            return new S(x, y, h, v);
        }
    }

    private static double norm(double a) {
        while (a > Math.PI) a -= 2 * Math.PI;
        while (a < -Math.PI) a += 2 * Math.PI;
        return a;
    }

    private static double bearing(double fx, double fy, double tx, double ty) {
        return Math.atan2(tx - fx, ty - fy);
    }

    /** The engine's step: direction -1, 0 or 1 sets the velocity ramp; the heading turns up to the engine's rate. */
    private void step(S s, int dir, double turn) {
        double maxTurn = Math.toRadians(10.0 - 0.75 * Math.abs(s.v));
        s.h += Math.max(-maxTurn, Math.min(maxTurn, turn));
        if (dir == 0) {
            double dv = Math.min(2.0, Math.abs(s.v));
            s.v -= Math.signum(s.v) * dv;
        } else if (s.v * dir >= 0) {
            s.v = Math.max(-8.0, Math.min(8.0, s.v + dir));
        } else {
            s.v += dir * 2.0;
        }
        double nx = s.x + s.v * Math.sin(s.h);
        double ny = s.y + s.v * Math.cos(s.h);
        double cx = Math.max(R, Math.min(bf.width - R, nx));
        double cy = Math.max(R, Math.min(bf.height - R, ny));
        if (cx != nx || cy != ny) s.v = 0;
        s.x = cx;
        s.y = cy;
    }

    private void stepCharger(S e, S me, boolean contact) {
        double ram = bearing(e.x, e.y, me.x, me.y);
        ram += me.v * Math.sin(me.h - ram) / 15.0;
        double turn = norm(ram - e.h);
        int dir = 1;
        if (turn < -Math.PI / 2) {
            turn += Math.PI;
            dir = -1;
        } else if (turn > Math.PI / 2) {
            turn -= Math.PI;
            dir = -1;
        }
        step(e, dir, contact ? 0 : turn);
        if (contact) e.v = 0;
    }

    /** The aim of a linear (0), circular (1) or fixed-speed linear (2) charger: where we are when its bullet arrives. */
    private double aim(double ex, double ey, S me, int mode, double bspeed, double turnRate) {
        double x = me.x;
        double y = me.y;
        double h = me.h;
        double v = mode == 2 ? (me.v < 0 ? -8.0 : 8.0) : me.v;
        for (int k = 1; k < 100; k++) {
            if (mode == 1) h += turnRate;
            x = Math.max(R, Math.min(bf.width - R, x + Math.sin(h) * v));
            y = Math.max(R, Math.min(bf.height - R, y + Math.cos(h) * v));
            if (Math.hypot(x - ex, y - ey) <= bspeed * k) break;
        }
        return bearing(ex, ey, x, y);
    }

    /**
     * The reference's wall restriction of the charger's max escape angle: how much of the lateral room a bot at target has,
     * seen from source against a bullet of the given speed, as a share of the open-field angle (1 = unrestricted, small in a corner).
     */
    double wallRestriction(double sx, double sy, double tx, double ty, double bspeed) {
        double bear = bearing(sx, sy, tx, ty);
        double open = Math.asin(Math.min(1.0, 8.0 / bspeed));
        double[] best = {0.001, 0.001};
        for (int sd = 0; sd < 2; sd++) {
            double sign = sd == 0 ? -1 : 1;
            for (int k = 1; k <= 10; k++) {
                double th = open * k / 10.0;
                boolean ok = false;
                for (double rho = 20; rho <= 900 && !ok; rho += 20) {
                    double px = sx + Math.sin(bear + sign * th) * rho;
                    double py = sy + Math.cos(bear + sign * th) * rho;
                    if (px < R || py < R || px > bf.width - R || py > bf.height - R) break;
                    if (Math.hypot(px - tx, py - ty) <= 8.0 * rho / bspeed) ok = true;
                }
                if (ok) best[sd] = Math.max(best[sd], th);
            }
        }
        return (best[0] + best[1]) / (2 * open);
    }

    private double wallDist(double x, double y) {
        return Math.min(Math.min(x, bf.width - x), Math.min(y, bf.height - y));
    }

    /**
     * Plans the next tick.
     *
     * @return {direction (-1, 0, 1), absolute heading to turn toward} of the best plan's first tick
     */
    double[] plan(S me0, S en0, int fireIn, double power) {
        int cool = (int) Math.max(4, Math.round((1.0 + power / 5.0) / 0.1));
        double bspeed = 20.0 - 3.0 * power;
        double d0 = Math.hypot(me0.x - en0.x, me0.y - en0.y);
        double best = Double.POSITIVE_INFINITY;
        double[] out = {1, me0.h};
        int bestDir = 1;
        int bestSide = 1;
        for (int dir = -1; dir <= 1; dir++) {
            if (dir == 0) continue; // the reference's halt plan carries nothing (ablation), and a halted target dodges a lead aim
            for (int side = -1; side <= 1; side += 2) {
                if (dir == 0 && side == 1) continue;
                S me = me0.copy();
                S en = en0.copy();
                boolean contact = false;
                double firstHeading = me.h;
                java.util.ArrayList<double[]> bullets = new java.util.ArrayList<>();
                int nextFire = Math.max(0, fireIn);
                double hits = 0;
                double lastTurn = 0;
                int nz = dir != 0 ? dir : (me0.v < 0 ? -1 : 1);
                for (int t = 0; t < horizon; t++) {
                    if (t == nextFire) {
                        for (int mode = 0; mode < 3; mode++) {
                            if ((aimMask & (1 << mode)) == 0) continue;
                            bullets.add(new double[] {en.x, en.y, aim(en.x, en.y, me, mode, bspeed, lastTurn), t});
                        }
                        nextFire += cool;
                    }
                    stepCharger(en, me, contact);
                    double bear = bearing(en.x, en.y, me.x, me.y);
                    double dist = Math.hypot(me.x - en.x, me.y - en.y);
                    double want = bear + side * Math.max(0.7, 1.5 - dist / 400.0);
                    // smooth the heading the body TRAVELS along (the nose is opposite when backing)
                    want = bf.wallSmoothing(new java.awt.geom.Point2D.Double(me.x, me.y), want, side, 160.0);
                    if (nz < 0) want += Math.PI;
                    double hBefore = me.h;
                    step(me, dir, norm(want - me.h));
                    lastTurn = norm(me.h - hBefore);
                    if (t == 0) firstHeading = want;
                    for (java.util.Iterator<double[]> it = bullets.iterator(); it.hasNext();) {
                        double[] b = it.next();
                        double travelled = bspeed * (t + 1 - b[3]);
                        double bx = b[0] + Math.sin(b[2]) * travelled;
                        double by = b[1] + Math.cos(b[2]) * travelled;
                        if (Math.hypot(me.x - bx, me.y - by) < 26.0) {
                            hits += 1.0 / Integer.bitCount(aimMask);
                            it.remove();
                        }
                    }
                    contact = Math.hypot(me.x - en.x, me.y - en.y) < 36.0;
                    if (contact) me.v = 0;
                }
                double dEnd = Math.hypot(me.x - en0.x, me.y - en0.y);
                double dPred = Math.hypot(me.x - en.x, me.y - en.y);
                double score = Math.exp(d0 / Math.max(1.0, dEnd)) / Math.sqrt(Math.max(1.0, dPred))
                    / Math.sqrt(18.0 + wallDist(me.x, me.y))
                    / Math.max(0.05, restrictOn ? wallRestriction(en0.x, en0.y, me.x, me.y, 9.0) : 1.0);
                score *= 1.0 + hits;
                if (lastDir != 0 && (dir != lastDir || side != lastSide)) score *= 1.0 + hysteresis;
                if (score < best) {
                    best = score;
                    out[0] = dir;
                    out[1] = firstHeading;
                    bestDir = dir;
                    bestSide = side;
                }
            }
        }
        lastDir = bestDir;
        lastSide = bestSide;
        return out;
    }
}
