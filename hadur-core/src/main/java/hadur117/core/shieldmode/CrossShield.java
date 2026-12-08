/*
 * SHIELD-43. The aim picker and the shot planner in this file are adapted, with changes, from the
 * shield module of another Robocode robot, which its author released under the zlib licence. This
 * is an altered version and is marked as such. The notice of the original follows.
 *
 * This software is provided 'as-is', without any express or implied warranty. In no event will the authors be held
 * liable for any damages arising from the use of this software.
 *
 * Permission is granted to anyone to use this software for any purpose, including commercial applications, and to
 * alter it and redistribute it freely, subject to the following restrictions:
 *
 * 1. The origin of this software must not be misrepresented; you must not claim that you wrote the original
 *    software. If you use this software in a product, an acknowledgment in the product documentation would be
 *    appreciated but is not required.
 * 2. Altered source versions must be plainly marked as such, and must not be misrepresented as being the original
 *    software.
 * 3. This notice may not be removed or altered from any source distribution.
 */
package hadur117.core.shieldmode;

import hadur117.core.physics.Angles;

/**
 * SHIELD-43: a second way to aim and plan a shield shot, switched on per opponent
 * ({@link Knob#SHD_CROSSV}) and off for everyone else.
 *
 * <p>The aim picker keeps, for each of four head-on bases, the exact errors of the enemy's
 * recent bullets and trusts the base whose errors cluster most tightly, with the cluster's
 * centre as its offset. The planner looks for the cheapest bullet whose path for one turn
 * overlaps the enemy bullet's path for that turn, aims at the middle of the overlap, and scores
 * a plan by how much angular error the crossing forgives. A step aside is only asked for when
 * the crossing from where we stand is too close to collinear.</p>
 */
final class CrossShield {

    /** Head-on from the enemy on the tick before it fired to us then. */
    static final int PREV = 0;
    /** {@link #PREV} turned by the enemy's body turn on the firing tick. */
    static final int PREV_TURN = 1;
    /** Head-on from the firing point to us on the tick before. */
    static final int FIRE = 2;
    /** From the enemy's place on the tick before, moved one tick along its velocity. */
    static final int PROJ = 3;
    /** The number of bases. */
    static final int N = 4;

    /** The errors kept per base. */
    static final int KEPT = 48;
    /** How close two errors must be to share a cluster, radians. */
    static final double CLUSTER = 4e-5;
    /** The tie-break between bases of equal support. */
    private static final double[] PRIOR = {0.004, 0.003, 0.002, 0.001};

    /** The crossing tolerance, radians at the enemy, under which a plan wants the step aside, and over which it is robust. */
    static final double TOLERANCE = 5e-6;
    /** The closest the enemy bullet's end point may come to our centre in the meeting turn, px. */
    static final double SAFE = 30;
    /** The least overlap of the two bullets' paths along the line in the meeting turn, px. */
    static final double OVERLAP = 8;
    /** The score a plan loses when the enemy's next aim tick falls while we stand off our spot. */
    static final double AIM_OFF_SPOT = 0.3;
    /** How far ahead of the earliest firing tick a plan may fire. */
    static final int FIRE_WINDOW = 15;
    private static final double GUN_RATE = Math.toRadians(20);
    private static final double TOP_SPEED = 19.7 - 1e-9;

    private CrossShield() {
    }

    /** The aim picker: one opponent's bullet errors against each base. */
    static final class Aim {
        private final double[][] errors = new double[N][KEPT];
        private final int[] count = new int[N];

        /** The exact heading of a bullet whose wave had these bases (NaN where a base is unknown). */
        void learn(double[] base, double heading) {
            for (int i = 0; i < N; i++) {
                if (Double.isNaN(base[i])) continue;
                errors[i][count[i] % KEPT] = Angles.normalRelativeAngle(heading - base[i]);
                count[i]++;
            }
        }

        /** The heading predicted for a wave with these bases, or NaN when it has none. */
        double predict(double[] base) {
            int best = -1;
            double bestScore = -1;
            double bestOffset = 0;
            double[] c = new double[2];
            for (int i = 0; i < N; i++) {
                if (Double.isNaN(base[i])) continue;
                int m = Math.min(count[i], KEPT);
                double support = 0;
                double offset = 0;
                if (m > 0) {
                    cluster(errors[i], m, c);
                    offset = c[0];
                    support = c[1] / m;
                }
                double score = support + PRIOR[i];
                if (score > bestScore) {
                    bestScore = score;
                    best = i;
                    bestOffset = offset;
                }
            }
            return best < 0 ? Double.NaN : base[best] + bestOffset;
        }

        /** The densest cluster of e[0..m): c[0] its offset (0 when the raw base fits as well), c[1] its size. */
        private static void cluster(double[] e, int m, double[] c) {
            int bestCount = 0;
            double bestCentre = 0;
            for (int j = 0; j < m; j++) {
                int n = 0;
                for (int i = 0; i < m; i++) {
                    if (Math.abs(e[i] - e[j]) <= CLUSTER) n++;
                }
                if (n > bestCount || (n == bestCount && Math.abs(e[j]) < Math.abs(bestCentre))) {
                    bestCount = n;
                    bestCentre = e[j];
                }
            }
            int raw = 0;
            double sum = 0;
            int k = 0;
            for (int i = 0; i < m; i++) {
                if (Math.abs(e[i]) <= CLUSTER) raw++;
                if (Math.abs(e[i] - bestCentre) <= CLUSTER) {
                    sum += e[i];
                    k++;
                }
            }
            if (raw >= bestCount) {
                c[0] = 0;
                c[1] = raw;
            } else {
                c[0] = sum / k;
                c[1] = bestCount;
            }
        }
    }

    /** A planned shot: the tick to fire on, its power and angle, and the tolerance of its crossing. */
    static final class Shot {
        long fireTime;
        double power;
        double angle;
        double tolerance;
    }

    /** What the planner needs to know about the tick besides the wave. */
    static final class View {
        long now;
        double coolingRate;
        double gunHeading;
        double energy;
        double enemyEnergy;
        /** The earliest tick our gun can fire on. */
        long earliest;
        /** The tick the enemy next aims on, and the ticks between its shots. */
        long enemyAim;
        long enemyPeriod;
        /** The tick by which our gun should be free again for the enemy's next bullet. */
        long readyBy;
        double fieldWidth;
        double fieldHeight;
    }

    /**
     * The best shot from ({@code ox}, {@code oy}) at an enemy bullet fired on {@code waveTime}
     * from ({@code sx}, {@code sy}) along {@code heading}, or null when there is none.
     * {@code offSpot} says the firing point is a step aside from where we stand.
     */
    static Shot plan(double sx, double sy, long waveTime, double enemyPower, double heading,
                     double ox, double oy, boolean offSpot, View v) {
        double ux = Math.sin(heading);
        double uy = Math.cos(heading);
        double ve = 20 - 3 * enemyPower;
        double back = heading + Math.PI;
        double cap = Math.min(3, v.energy - 0.05);
        if (cap < 0.1) return null;
        double preferred = Math.max(0.1,
            Math.min(enemyPower - 0.001, enemyPower * v.energy / Math.max(v.enemyEnergy, 0.1)));
        double reach = Math.hypot(sx - ox, sy - oy) + 40;
        double bestScore = Double.NEGATIVE_INFINITY;
        Shot best = null;
        for (long k = v.earliest; k <= v.earliest + FIRE_WINDOW; k++) {
            double r1 = ve * (k + 1 - waveTime);
            if (Math.hypot(sx + ux * r1 - ox, sy + uy * r1 - oy) < SAFE || r1 > reach) break;
            for (long t = k + 1;; t++) {
                double rEnd = ve * (t - waveTime);
                if (rEnd > reach || Math.hypot(sx + ux * rEnd - ox, sy + uy * rEnd - oy) < SAFE) break;
                double rBeg = rEnd - ve;
                if (rBeg <= 0) continue;
                double dBeg = Math.hypot(ox - (sx + ux * rBeg), oy - (sy + uy * rBeg));
                double dEnd = Math.hypot(ox - (sx + ux * rEnd), oy - (sy + uy * rEnd));
                double lo = Math.min(dBeg, dEnd);
                double hi = Math.max(dBeg, dEnd);
                long m = t - k;
                // The cheapest speed whose path in turn t overlaps the enemy bullet's.
                if (TOP_SPEED * m < lo + OVERLAP) continue;
                double speed = m > 1 ? Math.min(TOP_SPEED, (hi - OVERLAP) / (m - 1)) : TOP_SPEED;
                if (speed < 11 + 1e-9) break;
                double p = Math.max(0.1, (20 - speed) / 3);
                speed = 20 - 3 * p;
                if (p > cap) continue;
                // Cross at the middle of the overlap.
                double dc = (Math.max(lo, speed * (m - 1)) + Math.min(hi, speed * m)) / 2;
                double f0 = Math.abs(dEnd - dBeg) > 1e-9
                    ? Math.max(0.05, Math.min(0.95, (dc - dBeg) / (dEnd - dBeg))) : 0.5;
                double rMid = rBeg + f0 * ve;
                double mx = sx + ux * rMid;
                double my = sy + uy * rMid;
                double b = Math.hypot(ox - mx, oy - my) / speed - (m - 1);
                if (b < 0.02 || b > 0.98 || !inField(mx, my, 2, v)) continue;
                double angle = Math.atan2(mx - ox, my - oy);
                if (Math.abs(Angles.normalRelativeAngle(angle - v.gunHeading)) > GUN_RATE * (k - v.now) - 1e-9) continue;
                double alpha = Math.abs(Angles.normalRelativeAngle(angle - back));
                double tolerance = Math.sin(alpha)
                    * Math.min(Math.min(b, 1 - b) * speed, Math.min(f0, 1 - f0) * ve) / rMid;
                double score = Math.min(tolerance, TOLERANCE) / TOLERANCE;
                if (p <= preferred) score += 0.5;
                if (k + coolTicks(1 + p / 5, v.coolingRate) <= v.readyBy) score += 0.5;
                score -= 0.02 * p + 0.01 * (k - v.earliest);
                if (offSpot && k + 2 >= v.enemyAim && Math.floorMod(v.enemyAim - k, Math.max(1, v.enemyPeriod)) <= 2) {
                    score -= AIM_OFF_SPOT;
                }
                if (score > bestScore) {
                    bestScore = score;
                    if (best == null) best = new Shot();
                    best.fireTime = k;
                    best.power = p;
                    best.angle = angle;
                    best.tolerance = tolerance;
                }
            }
        }
        return best;
    }

    /** Which way along {@code heading} a step takes us off the bullet's line: 1 ahead, -1 back. */
    static int stepSide(double sx, double sy, double bulletHeading, double ox, double oy,
                        double heading, double step, int tieSide, View v) {
        double ux = Math.sin(bulletHeading);
        double uy = Math.cos(bulletHeading);
        double hx = Math.sin(heading);
        double hy = Math.cos(heading);
        double c = ux * (oy - sy) - uy * (ox - sx);
        double cw = ux * hy - uy * hx;
        int s = Math.abs(c) < 0.05 ? tieSide : c * cw >= 0 ? 1 : -1;
        return inField(ox + hx * s * step, oy + hy * s * step, 18.5, v) ? s : -s;
    }

    /** Ticks until a gun at this heat may fire, by the engine's own cooling arithmetic. */
    static int coolTicks(double heat, double rate) {
        int n = 0;
        while (heat > 0 && n < 400) {
            heat -= rate;
            n++;
        }
        return n;
    }

    private static boolean inField(double x, double y, double margin, View v) {
        if (Double.isNaN(v.fieldWidth) || Double.isNaN(v.fieldHeight)) return true;
        return x >= margin && y >= margin && x <= v.fieldWidth - margin && y <= v.fieldHeight - margin;
    }
}
