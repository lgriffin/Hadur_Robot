package hadur117.core.melee;

import hadur117.core.knn.KdTree;
import hadur117.core.physics.BattleField;
import java.awt.geom.Point2D;
import java.util.ArrayList;
import java.util.List;

/**
 * One opponent's movement for the {@link FieldGun}: the scans of this round, and a battle-long
 * kd-tree of situations (the melee attribute set) each paired with how the opponent moved
 * over the next {@link #HORIZON} ticks, relative to its heading then (MGUN-1).
 *
 * <p>A situation joins the tree once a scan {@link #HORIZON} ticks later has arrived, or at
 * the round's end with whatever followed it. Each trajectory is stored as the later scans'
 * (ticks, forward, sideways) offsets, so the gun plays it forward by interpolation. The tree
 * is the melee gun's own; the duel's trees never see melee data.</p>
 */
public final class EnemyHistory {

    /** Ticks of movement a situation records: a slow bullet's flight across 1000 px. */
    static final int HORIZON = 90;
    /** Situations kept per opponent (RES-2). */
    static final int TREE_LIMIT = 2000;
    /** Scans kept per round (RES-2). */
    static final int MAX_SCANS = 2500;
    /**
     * MGUN-31 (off): crowd attributes join the five, off a team: the nearest other robot's
     * distance and bearing from the opponent's motion, the wall distance ahead and behind along
     * it, its acceleration, the robots within 300 px and the robots alive, and the bearing of
     * the others' centre. On a team the crowd attributes stay 0, so distances are the five's.
     */
    public static final boolean CROWD_AIM = true;
    static final int CROWD_DIMENSIONS = 10;
    /**
     * MGUN-35 (on since the pc-melee-fast card): the opponent's own recent speed and turning join the attributes, off a team: its
     * speed and turn per tick at the scans in force now and 4, 8 and 12 ticks ago, so situations match on
     * the shape of a speed change as well as its state.
     */
    public static final boolean SEQ_AIM = true;
    static final int SEQ_SAMPLES = 4;
    static final int SEQ_GAP = 4;
    static final int SEQ_DIMENSIONS = 2 * SEQ_SAMPLES;
    /**
     * MGUN-40 (on since the pc-melee-fast card): the neighbour search runs over a flat list of the tree's points, the last
     * {@link #TREE_LIMIT} situations, instead of the k-d tree. It finds the same k nearest by the same
     * weighted distance (only an exact tie at the k-th place may settle on another point), at a cost that
     * does not grow as the situations crowd onto a few values, as MGUN-35's speed and turn do late in a battle.
     */
    public static final boolean FLAT_SEARCH = true;
    static final int DIMENSIONS = 5 + (CROWD_AIM ? CROWD_DIMENSIONS : 0) + (SEQ_AIM ? SEQ_DIMENSIONS : 0);
    /** Attribute weights: distance, speed, turn rate, time since reversing, wall distance (then MGUN-31's, then MGUN-35's). */
    static final double[] WEIGHTS = weights();

    private static double[] weights() {
        double[] five = {1.0, 1.5, 1.2, 0.8, 1.0};
        double[] crowd = {1.0, 0.7, 0.7, 1.0, 0.5, 0.8, 0.6, 0.6, 0.6, 0.6};
        double[] w = new double[DIMENSIONS];
        System.arraycopy(five, 0, w, 0, 5);
        int at = 5;
        if (CROWD_AIM) {
            System.arraycopy(crowd, 0, w, at, CROWD_DIMENSIONS);
            at += CROWD_DIMENSIONS;
        }
        if (SEQ_AIM) {
            for (int k = 0; k < SEQ_SAMPLES; k++) {
                w[at++] = 1.0;
                w[at++] = 0.7;
            }
        }
        return w;
    }
    /** MGUN-31: the speed at the previous scan, and its time, for the acceleration. */
    private double prevSpeed = Double.NaN;
    private long prevSpeedTime = -1;

    /** One scan of the opponent. */
    static final class Scan {
        final long time;
        final double x, y, heading, velocity;
        final double[] attributes;

        Scan(long time, double x, double y, double heading, double velocity, double[] attributes) {
            this.time = time;
            this.x = x;
            this.y = y;
            this.heading = heading;
            this.velocity = velocity;
            this.attributes = attributes;
        }

        /** The direction it is moving: its heading, turned round when driving backwards. */
        double motion() {
            return velocity < 0 ? heading + Math.PI : heading;
        }
    }

    private final KdTree<float[]> tree = new KdTree<>(DIMENSIONS, TREE_LIMIT);
    /**
     * MGUN-40: the tree's points packed end to end, {@link #DIMENSIONS} to a point, the oldest overwritten
     * first; searched only with {@link #FLAT_SEARCH}, and null without it (or a test's ask).
     */
    private final double[] flatPacked;
    private final float[][] flatValue;
    private int flatCount;
    private int flatNext;
    private final List<Scan> scans = new ArrayList<>();
    /** Index of the first scan whose situation is not yet in the tree. */
    private int pending;
    private long lastReverse = -1;
    private double lastSign;

    /** TMODE-33: the tree of this robot's class, which every committed situation joins too; null for none. */
    private final KdTree<float[]> pool;

    public EnemyHistory() {
        this(null);
    }

    /** As above, where each committed situation also joins {@code pool}, its class's tree (TMODE-33). */
    EnemyHistory(KdTree<float[]> pool) {
        this(pool, FLAT_SEARCH);
    }

    /** MGUN-40: as above, keeping the flat list of situations when {@code flat}, as the switch does. */
    EnemyHistory(KdTree<float[]> pool, boolean flat) {
        tree.setWeights(WEIGHTS);
        this.pool = pool;
        this.flatPacked = flat ? new double[TREE_LIMIT * DIMENSIONS] : null;
        this.flatValue = flat ? new float[TREE_LIMIT][] : null;
    }

    /** TMODE-33: a tree for a class of robots, weighted as each robot's own. */
    static KdTree<float[]> classTree() {
        KdTree<float[]> t = new KdTree<>(DIMENSIONS, CLASS_TREE_LIMIT);
        t.setWeights(WEIGHTS);
        return t;
    }

    /** TMODE-33: a class tree holds up to five robots' worth of situations. */
    static final int CLASS_TREE_LIMIT = 5 * TREE_LIMIT;

    /** Situations with a known future. */
    public int size() {
        return tree.size();
    }

    /**
     * Takes a scan at {@code time}; {@code distance} is to Hadur and {@code turnRate} the
     * opponent's heading change per tick (NaN while unknown).
     */
    public void onScan(long time, double x, double y, double heading, double velocity,
                       double distance, double turnRate, BattleField field) {
        onScan(time, x, y, heading, velocity, distance, turnRate, field, null);
    }

    /**
     * As above; with MGUN-31 on, {@code others} holds every other robot's last known place,
     * Hadur's included (null on a team, where the crowd attributes stay 0).
     */
    public void onScan(long time, double x, double y, double heading, double velocity,
                       double distance, double turnRate, BattleField field, List<Point2D.Double> others) {
        double sign = Math.signum(velocity);
        if (sign != 0 && sign != lastSign) {
            if (lastSign != 0) lastReverse = time;
            lastSign = sign;
        }
        if (lastReverse < 0 && scans.isEmpty()) lastReverse = time;
        double[] a = attributes(distance, velocity, turnRate,
            lastReverse < 0 ? 0 : time - lastReverse, wallDistance(x, y, field));
        if (CROWD_AIM) {
            double acc = Double.isNaN(prevSpeed) || time <= prevSpeedTime ? 0
                : (Math.abs(velocity) - prevSpeed) / (time - prevSpeedTime);
            a = withCrowd(a, x, y, heading, velocity, acc, field, others);
            prevSpeed = Math.abs(velocity);
            prevSpeedTime = time;
        }
        if (SEQ_AIM) a = withSequence(a, time, heading, velocity, others == null);
        if (scans.size() >= MAX_SCANS) {
            scans.remove(0);
            pending = Math.max(0, pending - 1);
        }
        scans.add(new Scan(time, x, y, heading, velocity, a));
        while (pending < scans.size() - 1 && time - scans.get(pending).time >= HORIZON) {
            commit(pending++);
        }
    }

    /**
     * MGUN-35: {@code a} followed by the speed (over 8) and turn per tick (over 10 degrees, within +-1) at the
     * scan in force now and {@link #SEQ_GAP}, 2 and 3 gaps ago; 0 where no scan is in force, and all 0 on a
     * team ({@code team}).
     */
    double[] withSequence(double[] a, long time, double heading, double velocity, boolean team) {
        double[] out = java.util.Arrays.copyOf(a, a.length + SEQ_DIMENSIONS);
        if (team) return out;
        int at = a.length;
        for (int k = 0; k < SEQ_SAMPLES; k++, at += 2) {
            long when = time - (long) SEQ_GAP * k;
            double v, h;
            long t;
            int i = scans.size() - 1;
            if (k == 0) {
                v = velocity;
                h = heading;
                t = time;
            } else {
                while (i >= 0 && scans.get(i).time > when) i--;
                if (i < 0) continue;
                v = scans.get(i).velocity;
                h = scans.get(i).heading;
                t = scans.get(i).time;
            }
            // The scan before the one in force gives its turn per tick.
            int j = k == 0 ? scans.size() - 1 : i - 1;
            double turn = 0;
            if (j >= 0 && t > scans.get(j).time) {
                turn = hadur117.core.physics.Angles.normalRelativeAngle(h - scans.get(j).heading)
                    / (t - scans.get(j).time);
            }
            out[at] = Math.abs(v) / 8.0;
            out[at + 1] = Math.max(-1, Math.min(1, turn / Math.toRadians(10)));
        }
        return out;
    }

    /** The attributes of the latest scan, or null before any. */
    public double[] current() {
        return scans.isEmpty() ? null : scans.get(scans.size() - 1).attributes;
    }

    /** Commits every situation that has any future, and forgets the round's scans. */
    public void newRound() {
        for (; pending < scans.size() - 1; pending++) commit(pending);
        scans.clear();
        pending = 0;
        lastReverse = -1;
        lastSign = 0;
        prevSpeed = Double.NaN;
        prevSpeedTime = -1;
    }

    private void commit(int i) {
        Scan s = scans.get(i);
        double m = s.motion();
        double sin = Math.sin(m), cos = Math.cos(m);
        List<float[]> points = new ArrayList<>();
        for (int j = i + 1; j < scans.size(); j++) {
            Scan n = scans.get(j);
            long dt = n.time - s.time;
            if (dt > HORIZON) break;
            double dx = n.x - s.x, dy = n.y - s.y;
            // Forward along its motion, and sideways to the right of it.
            double forward = dx * sin + dy * cos;
            double side = dx * cos - dy * sin;
            points.add(new float[]{dt, (float) forward, (float) side});
        }
        if (points.isEmpty()) return;
        float[] t = new float[points.size() * 3];
        for (int k = 0; k < points.size(); k++) System.arraycopy(points.get(k), 0, t, 3 * k, 3);
        tree.addPoint(s.attributes, t);
        if (flatPacked != null) {
            System.arraycopy(s.attributes, 0, flatPacked, flatNext * DIMENSIONS, DIMENSIONS);
            flatValue[flatNext] = t;
            flatNext = (flatNext + 1) % TREE_LIMIT;
            if (flatCount < TREE_LIMIT) flatCount++;
        }
        version++;
        if (pool != null) pool.addPoint(s.attributes, t);
    }

    /** The {@code k} situations most like {@code attributes}, nearest first. */
    public List<KdTree.Entry<float[]>> neighbours(double[] attributes, int k) {
        if (tree.size() == 0) return new ArrayList<>();
        // MGUN-33: the tree changes only on a commit, and the attributes only on a scan, so
        // between this opponent's scans every query is the last one: answer it from the cache.
        if (attributes == cachedAttributes && k == cachedK && version == cachedVersion) {
            return new ArrayList<>(cachedNear);
        }
        List<KdTree.Entry<float[]>> near = FLAT_SEARCH
            ? flatNearest(attributes, Math.min(k, tree.size()))
            : tree.nearestNeighbor(attributes, Math.min(k, tree.size()), true);
        cachedAttributes = attributes;
        cachedK = k;
        cachedVersion = version;
        cachedNear = new ArrayList<>(near);
        return near;
    }

    /** The {@code k} nearest by the k-d tree, whatever MGUN-40's switch says: the reference the flat search is tested against. */
    List<KdTree.Entry<float[]>> treeNearest(double[] at, int k) {
        if (tree.size() == 0) return new ArrayList<>();
        return tree.nearestNeighbor(at, Math.min(k, tree.size()), true);
    }

    /**
     * MGUN-40: the {@code k} nearest of the flat list by the tree's weighted squared distance (NaN axes
     * skipped), oldest first among equals. A point's sum stops once it reaches the k-th best, since it can
     * then only tie, and the tree keeps a tie out too.
     */
    List<KdTree.Entry<float[]>> flatNearest(double[] at, int k) {
        if (k <= 0 || flatPacked == null) return new ArrayList<>();
        double[] w = WEIGHTS;
        double[] dist = new double[k];
        int[] index = new int[k];
        int held = 0;
        int start = flatCount < TREE_LIMIT ? 0 : flatNext;
        for (int n = 0; n < flatCount; n++) {
            int i = start + n;
            if (i >= TREE_LIMIT) i -= TREE_LIMIT;
            double[] p = flatPacked;
            int o = i * DIMENSIONS;
            double limit = held < k ? Double.POSITIVE_INFINITY : dist[0];
            double d = 0;
            for (int a = 0; a < DIMENSIONS && d < limit; a++) {
                double diff = (p[o + a] - at[a]) * w[a];
                if (diff == diff) d += diff * diff;
            }
            if (d >= limit) continue;
            if (held < k) {
                // A max-heap on distance: the worst kept is at 0.
                int c = held++;
                dist[c] = d;
                index[c] = i;
                while (c > 0 && dist[c] > dist[(c - 1) / 2]) {
                    int q = (c - 1) / 2;
                    swap(dist, index, c, q);
                    c = q;
                }
            } else {
                dist[0] = d;
                index[0] = i;
                int q = 0;
                for (int c = 1; c < held; c = 2 * q + 1) {
                    if (c + 1 < held && dist[c] < dist[c + 1]) c++;
                    if (dist[q] >= dist[c]) break;
                    swap(dist, index, q, c);
                    q = c;
                }
            }
        }
        List<KdTree.Entry<float[]>> out = new ArrayList<>(held);
        for (int n = 0; n < held; n++) out.add(new KdTree.Entry<>(dist[n], flatValue[index[n]]));
        return out;
    }

    private static void swap(double[] d, int[] x, int a, int b) {
        double t = d[a];
        d[a] = d[b];
        d[b] = t;
        int u = x[a];
        x[a] = x[b];
        x[b] = u;
    }

    /** MGUN-33: the last query's answer, and the tree's version it was made on. */
    private double[] cachedAttributes;
    private int cachedK = -1;
    private long cachedVersion = -1;
    private List<KdTree.Entry<float[]>> cachedNear;
    /** MGUN-33: commits since the history was made; the tree's version. */
    private long version;

    static double[] attributes(double distance, double velocity, double turnRate,
                               long sinceReverse, double wallDistance) {
        double turn = Double.isNaN(turnRate) ? 0 : Math.abs(turnRate);
        return new double[]{
            Math.min(distance, 1200) / 800.0,
            Math.abs(velocity) / 8.0,
            Math.min(turn, Math.toRadians(10)) / Math.toRadians(10),
            Math.min(sinceReverse, 100) / 100.0,
            Math.min(wallDistance, 400) / 400.0,
        };
    }

    /** MGUN-31: the five attributes followed by the crowd's (all 0 without {@code others}). */
    static double[] withCrowd(double[] base, double x, double y, double heading, double velocity,
                              double acc, BattleField field, List<Point2D.Double> others) {
        double[] a = new double[base.length + CROWD_DIMENSIONS];
        System.arraycopy(base, 0, a, 0, base.length);
        if (others == null) return a;
        int i = base.length;
        double m = velocity < 0 ? heading + Math.PI : heading;
        double nearest = Double.MAX_VALUE, nearBearing = 0, cx = 0, cy = 0;
        int within = 0;
        for (Point2D.Double o : others) {
            double d = Math.hypot(o.x - x, o.y - y);
            if (d < nearest) {
                nearest = d;
                nearBearing = Math.atan2(o.x - x, o.y - y) - m;
            }
            if (d < 300) within++;
            cx += o.x;
            cy += o.y;
        }
        if (others.isEmpty()) {
            a[i] = 1;
        } else {
            a[i] = Math.min(nearest, 800) / 800.0;
            a[i + 1] = Math.cos(nearBearing);
            a[i + 2] = Math.sin(nearBearing);
        }
        a[i + 3] = Math.min(wallAhead(x, y, m, field), 400) / 400.0;
        a[i + 4] = Math.min(wallAhead(x, y, m + Math.PI, field), 400) / 400.0;
        a[i + 5] = Math.max(-1, Math.min(1, acc / 2));
        a[i + 6] = Math.min(within, 4) / 4.0;
        a[i + 7] = others.size() / 9.0;
        if (!others.isEmpty()) {
            double b = Math.atan2(cx / others.size() - x, cy / others.size() - y) - m;
            a[i + 8] = Math.cos(b);
            a[i + 9] = Math.sin(b);
        }
        return a;
    }

    /** MGUN-31: how far along {@code m} from (x, y) a robot's centre can go before a wall. */
    static double wallAhead(double x, double y, double m, BattleField field) {
        double s = Math.sin(m), c = Math.cos(m), best = Double.MAX_VALUE;
        if (s > 1e-9) best = Math.min(best, (field.width - 18 - x) / s);
        if (s < -1e-9) best = Math.min(best, (18 - x) / s);
        if (c > 1e-9) best = Math.min(best, (field.height - 18 - y) / c);
        if (c < -1e-9) best = Math.min(best, (18 - y) / c);
        return Math.max(0, best);
    }

    static double wallDistance(double x, double y, BattleField field) {
        return Math.min(Math.min(x, field.width - x), Math.min(y, field.height - y));
    }

    /**
     * Offset (forward, sideways) {@code dt} ticks into trajectory {@code t}, interpolated
     * between its samples; past the last sample it holds the last offset.
     */
    static double[] offset(float[] t, double dt) {
        return offset(t, dt, new double[2]);
    }

    /** {@link #offset(float[], double)} written into {@code out} (TIME-12). */
    static double[] offset(float[] t, double dt, double[] out) {
        double pt = 0, pf = 0, ps = 0;
        for (int k = 0; k < t.length; k += 3) {
            double nt = t[k], nf = t[k + 1], ns = t[k + 2];
            if (dt <= nt) {
                double f = nt == pt ? 1 : (dt - pt) / (nt - pt);
                out[0] = pf + f * (nf - pf);
                out[1] = ps + f * (ns - ps);
                return out;
            }
            pt = nt;
            pf = nf;
            ps = ns;
        }
        out[0] = pf;
        out[1] = ps;
        return out;
    }
}
