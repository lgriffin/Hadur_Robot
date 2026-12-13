package hadur117.core.move;

import hadur117.core.model.RobotState;
import hadur117.core.physics.Angles;
import hadur117.core.physics.DiaUtils;

import java.util.Base64;

/**
 * RAM-27: driving away from a charger by example.
 *
 * <p>The table holds {@link RamImitateTable#ROWS} states of a robot with a charger within 220 px, each paired
 * with the direction that robot was travelling five ticks later, relative to the line to the charger. The
 * states are fitted from play logs of robots that score well against chargers. A query takes the 12
 * features of our state, finds the {@link #K} nearest rows and returns their directions averaged as unit vectors,
 * so the drive follows what such play did from a state like ours.</p>
 *
 * <p>The features are, in order: distance to the charger, the cosine and sine of our travel direction off the
 * line to the charger, the charger's velocity along and across that line, our speed, the free distance ahead
 * to a wall, ticks since the charger's last shot, and the cosine and sine of the last shot's head-on and
 * linear aims off our travel direction.</p>
 */
final class RamImitate {
    /** The number of features in a query. */
    static final int FEATURES = 12;
    /** The charger range, in px, inside which the table was fitted and is used. */
    static final double RANGE = 220.0;
    /** Neighbours averaged. */
    static final int K = 12;
    /** Longest free distance ahead, px, the wall feature saturates at. */
    static final double WALL_CAP = 250.0;
    /** Feature importance in the distance: distance, travel direction (2), charger velocity (2), speed, wall, shot timing, aims (4). */
    private static final double[] WEIGHT = {2, 2, 2, 1, 1, 0.5, 1, 0.7, 1, 1, 1, 1};
    /** Softening of the inverse-distance weight. */
    private static final double SOFT = 0.02;

    private static final int ROW = FEATURES + 2;
    private static byte[] table;

    private final double[] bestD = new double[K];
    private final int[] bestI = new int[K];
    private final double[] q = new double[FEATURES];

    private static synchronized byte[] table() {
        if (table == null) {
            StringBuilder sb = new StringBuilder();
            for (String s : RamImitateTable.DATA) sb.append(s);
            table = Base64.getDecoder().decode(sb.toString());
        }
        return table;
    }

    /**
     * The travel direction to drive, relative to the line from us to the charger.
     *
     * @param f the {@value #FEATURES} features (see the class comment), not modified
     * @return the direction in radians, relative to the bearing to the charger
     */
    double direction(double[] f) {
        byte[] t = table();
        int rows = t.length / ROW;
        for (int i = 0; i < FEATURES; i++) q[i] = f[i] * 100.0 * WEIGHT[i];
        int n = 0;
        double worst = Double.POSITIVE_INFINITY;
        for (int r = 0; r < rows; r++) {
            int o = r * ROW;
            double d = 0;
            for (int i = 0; i < FEATURES; i++) {
                double x = q[i] - t[o + i] * WEIGHT[i];
                d += x * x;
                if (d >= worst && n == K) break;
            }
            if (n < K) {
                bestD[n] = d;
                bestI[n++] = r;
                if (n == K) worst = max();
            } else if (d < worst) {
                int w = argMax();
                bestD[w] = d;
                bestI[w] = r;
                worst = max();
            }
        }
        double cx = 0;
        double cy = 0;
        for (int k = 0; k < n; k++) {
            double w = 1.0 / (bestD[k] / 10000.0 + SOFT);
            int o = bestI[k] * ROW;
            cx += w * t[o + FEATURES];
            cy += w * t[o + FEATURES + 1];
        }
        return Math.atan2(cy, cx);
    }

    private double max() {
        double m = bestD[0];
        for (int k = 1; k < K; k++) if (bestD[k] > m) m = bestD[k];
        return m;
    }

    private int argMax() {
        int w = 0;
        for (int k = 1; k < K; k++) if (bestD[k] > bestD[w]) w = k;
        return w;
    }

    /**
     * Fills the query for this tick.
     *
     * @param me our state
     * @param enemy the charger's state
     * @param shot the charger's last shot as {fire time, x, y, bullet speed, head-on aim, linear aim}, null if none
     * @param width the field width, px
     * @param height the field height, px
     * @param out the {@value #FEATURES} features, filled
     * @return the bearing from us to the charger, radians
     */
    static double features(RobotState me, RobotState enemy, double[] shot, double width, double height, double[] out) {
        double br = DiaUtils.absoluteBearing(me.location, enemy.location);
        double d = me.location.distance(enemy.location);
        double td = me.velocity < 0 ? me.heading + Math.PI : me.heading;
        double rel = Angles.normalRelativeAngle(td - br);
        double eh = Angles.normalRelativeAngle(enemy.heading - br);
        out[0] = Math.min(d / 250.0, 1.2);
        out[1] = Math.cos(rel);
        out[2] = Math.sin(rel);
        out[3] = enemy.velocity * Math.cos(eh) / 8.0;
        out[4] = enemy.velocity * Math.sin(eh) / 8.0;
        out[5] = Math.abs(me.velocity) / 8.0;
        out[6] = wallAhead(me.location.x, me.location.y, td, width, height) / WALL_CAP;
        if (shot == null) {
            out[7] = 1.0;
            out[8] = 0;
            out[9] = 0;
            out[10] = 0;
            out[11] = 0;
        } else {
            out[7] = Math.min(me.time - shot[0], 40) / 40.0;
            double ho = Angles.normalRelativeAngle(shot[4] - td);
            double la = Angles.normalRelativeAngle(shot[5] - td);
            out[8] = Math.cos(ho);
            out[9] = Math.sin(ho);
            out[10] = Math.cos(la);
            out[11] = Math.sin(la);
        }
        return br;
    }

    /** The free distance from (x, y) along the direction, to the legal-centre box, capped. */
    static double wallAhead(double x, double y, double dir, double width, double height) {
        double s = Math.sin(dir);
        double c = Math.cos(dir);
        double best = WALL_CAP;
        if (Math.abs(s) > 1e-9) {
            double t = ((s > 0 ? width - 18.0 : 18.0) - x) / s;
            if (t > 0 && t < best) best = t;
        }
        if (Math.abs(c) > 1e-9) {
            double t = ((c > 0 ? height - 18.0 : 18.0) - y) / c;
            if (t > 0 && t < best) best = t;
        }
        return best;
    }
}
