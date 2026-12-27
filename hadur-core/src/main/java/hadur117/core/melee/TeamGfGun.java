package hadur117.core.melee;

import hadur117.core.physics.Angles;
import hadur117.core.physics.DiaUtils;
import hadur117.core.world.EnemyInfo;
import java.awt.geom.Point2D;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 * TMODE-81 (OGI-CTX), the pooled guess-factor gun: a memory of every member's shots. Each wave
 * our team fires (Hadur's own, and each teammate's as the teammate saw it, from its report) is
 * followed until it crosses its target, the target's place at that tick taken between its two
 * nearest scans, and the guess factor there is stored with the situation at the shot: the field
 * gun's attributes, four plain inputs (lateral speed, advancing speed, distance, power) and the
 * side of the target's run its nearest enemy teammate lies on. The aim is the peak of a kernel
 * density over the guess factors of the {@link #K} nearest stored situations. Plays only while
 * {@link TeamModes.Mode#POOLGF} does: OgiTeam's table entry, where {@link TeamModes#POOL_GF_ON}
 * is set.
 */
final class TeamGfGun {

    static final int K = 64;
    static final double BANDWIDTH = 0.12;
    static final double SIDE_WEIGHT = 0.5;
    static final int MAX_MEMORY = 6000;
    static final long MAX_FLIGHT = 150;
    private static final int GRID = 121;
    private static final double GF_LIMIT = 1.5;

    private static final class Wave {
        final String target;
        final double x, y, hb, mea, sign, speed;
        final long time;
        final float[] situation;

        Wave(String target, double x, double y, double hb, double mea, double sign, double speed, long time,
             float[] situation) {
            this.target = target;
            this.x = x;
            this.y = y;
            this.hb = hb;
            this.mea = mea;
            this.sign = sign;
            this.speed = speed;
            this.time = time;
            this.situation = situation;
        }
    }

    private final List<Wave> flying = new ArrayList<>();
    private final List<float[]> situations = new ArrayList<>();
    private final List<Float> factors = new ArrayList<>();
    private long resolved;
    /** The waves in the air end with the round; what was learned stays for the battle. */
    void newRound() {
        flying.clear();
        tracks.clear();
    }

    int size() {
        return situations.size();
    }

    long resolved() {
        return resolved;
    }

    /** The lateral sign of {@code e} seen from {@code from}: +1 when its lateral speed is 0 or more. */
    static double sign(Point2D.Double from, EnemyInfo e) {
        double hb = DiaUtils.absoluteBearing(from, e.location);
        return e.velocity * Math.sin(e.heading - hb) >= 0 ? 1 : -1;
    }

    static double mea(double power) {
        return Math.asin(8.0 / (20 - 3 * power));
    }

    /** The situation of a shot at {@code e} from {@code from} at {@code power}, or null without attributes. */
    static float[] situation(Point2D.Double from, EnemyInfo e, double power, double[] attributes,
                             List<EnemyInfo> alive) {
        if (attributes == null) return null;
        double hb = DiaUtils.absoluteBearing(from, e.location);
        double lat = e.velocity * Math.sin(e.heading - hb);
        double sign = lat >= 0 ? 1 : -1;
        double adv = -e.velocity * Math.cos(e.heading - hb);
        double d = from.distance(e.location);
        EnemyInfo mate = null;
        double md = Double.MAX_VALUE;
        for (EnemyInfo o : alive) {
            if (o == e || o.name.equals(e.name) || o.location == null) continue;
            double od = o.location.distance(e.location);
            if (od < md) {
                md = od;
                mate = o;
            }
        }
        double side = mate == null ? 0
            : Math.sin(DiaUtils.absoluteBearing(e.location, mate.location) - hb) * sign;
        float[] out = new float[attributes.length + 5];
        for (int i = 0; i < attributes.length; i++) out[i] = (float) attributes[i];
        int at = attributes.length;
        out[at] = (float) (Math.abs(lat) / 8);
        out[at + 1] = (float) (adv / 16 + 0.5);
        out[at + 2] = (float) (Math.min(d, 1200) / 1200);
        out[at + 3] = (float) (power / 3);
        out[at + 4] = (float) (SIDE_WEIGHT * side);
        return out;
    }

    /** A wave of ours left {@code from} at {@code time} toward {@code e}. */
    void fired(Point2D.Double from, long time, double power, EnemyInfo e, double[] attributes, List<EnemyInfo> alive) {
        if (e == null || e.location == null || power <= 0) return;
        float[] s = situation(from, e, power, attributes, alive);
        if (s == null) return;
        flying.add(new Wave(e.name, from.x, from.y, DiaUtils.absoluteBearing(from, e.location), mea(power),
            sign(from, e), 20 - 3 * power, time, s));
    }

    /** A teammate's shot as the teammate saw it: target, bearing and lateral sign at the shot, and its situation. */
    void firedView(String target, Point2D.Double from, long time, double power, double bearing, double sign,
                   float[] situation) {
        if (power <= 0 || situation == null) return;
        flying.add(new Wave(target, from.x, from.y, bearing, mea(power), sign, 20 - 3 * power, time, situation));
    }

    private final java.util.Map<String, List<double[]>> tracks = new java.util.HashMap<>();

    /** The place of {@code name} at {@code tick}, between its two nearest scans, or null outside them. */
    private double[] placeAt(List<double[]> tr, long tick) {
        for (int i = tr.size() - 1; i > 0; i--) {
            double[] b = tr.get(i), a = tr.get(i - 1);
            if (a[0] <= tick && tick <= b[0]) {
                double f = b[0] == a[0] ? 0 : (tick - a[0]) / (b[0] - a[0]);
                return new double[] {a[1] + f * (b[1] - a[1]), a[2] + f * (b[2] - a[2])};
            }
        }
        return null;
    }

    /** Ends every wave that has crossed its target, storing the guess factor there. */
    void tick(long now, List<EnemyInfo> alive) {
        for (EnemyInfo o : alive) {
            if (o.location == null || o.lastScanTime < 0) continue;
            List<double[]> tr = tracks.computeIfAbsent(o.name, k -> new ArrayList<>());
            if (tr.isEmpty() || tr.get(tr.size() - 1)[0] < o.lastScanTime) {
                tr.add(new double[] {o.lastScanTime, o.location.x, o.location.y});
                while (tr.size() > 2 && tr.get(0)[0] < now - 2 * MAX_FLIGHT) tr.remove(0);
            }
        }
        for (Iterator<Wave> it = flying.iterator(); it.hasNext(); ) {
            Wave w = it.next();
            if (now - w.time > MAX_FLIGHT) {
                it.remove();
                continue;
            }
            List<double[]> tr = tracks.get(w.target);
            if (tr == null || tr.isEmpty()) continue;
            long last = (long) tr.get(tr.size() - 1)[0];
            double[] at = null;
            for (long k = w.time + 1; k <= last; k++) {
                double[] q = placeAt(tr, k);
                if (q == null) continue;
                if (w.speed * (k - w.time) >= Math.hypot(q[0] - w.x, q[1] - w.y)) {
                    at = q;
                    break;
                }
            }
            if (at == null) continue;
            double lx = at[0], ly = at[1];
            double b = DiaUtils.absoluteBearing(new Point2D.Double(w.x, w.y), new Point2D.Double(lx, ly));
            double gf = Angles.normalRelativeAngle(b - w.hb) / w.mea * w.sign;
            situations.add(w.situation);
            factors.add((float) Math.max(-GF_LIMIT, Math.min(GF_LIMIT, gf)));
            if (situations.size() > MAX_MEMORY) {
                situations.remove(0);
                factors.remove(0);
            }
            resolved++;
            it.remove();
        }
    }

    /** The aim at {@code e} from {@code from} at {@code power}, or NaN until the memory holds more than {@link #K}. */
    double aim(Point2D.Double from, EnemyInfo e, double power, double[] attributes, List<EnemyInfo> alive) {
        if (situations.size() <= K || e == null || e.location == null) return Double.NaN;
        float[] q = situation(from, e, power, attributes, alive);
        if (q == null) return Double.NaN;
        int n = situations.size();
        double[] best = new double[K];
        int[] idx = new int[K];
        int have = 0;
        for (int i = 0; i < n; i++) {
            float[] s = situations.get(i);
            if (s.length != q.length) continue;
            double dist = 0;
            for (int j = 0; j < q.length; j++) {
                double dd = s[j] - q[j];
                dist += dd * dd;
            }
            if (have < K) {
                best[have] = dist;
                idx[have++] = i;
                for (int m = have - 1; m > 0 && best[m] < best[m - 1]; m--) swap(best, idx, m);
            } else if (dist < best[K - 1]) {
                best[K - 1] = dist;
                idx[K - 1] = i;
                for (int m = K - 1; m > 0 && best[m] < best[m - 1]; m--) swap(best, idx, m);
            }
        }
        if (have < K) return Double.NaN;
        double top = -1, gfBest = 0;
        for (int g = 0; g < GRID; g++) {
            double x = -GF_LIMIT + 2 * GF_LIMIT * g / (GRID - 1);
            double dens = 0;
            for (int m = 0; m < K; m++) {
                double z = (x - factors.get(idx[m])) / BANDWIDTH;
                dens += Math.exp(-0.5 * z * z) / (1e-3 + Math.sqrt(best[m]));
            }
            if (dens > top) {
                top = dens;
                gfBest = x;
            }
        }
        double hb = DiaUtils.absoluteBearing(from, e.location);
        return Angles.normalAbsoluteAngle(hb + gfBest * sign(from, e) * mea(power));
    }

    private static void swap(double[] d, int[] i, int m) {
        double t = d[m];
        d[m] = d[m - 1];
        d[m - 1] = t;
        int u = i[m];
        i[m] = i[m - 1];
        i[m - 1] = u;
    }
}
