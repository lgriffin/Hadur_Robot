package hadur117.core.move;

import hadur117.core.model.RobotState;
import hadur117.core.model.Wave;
import hadur117.core.physics.Angles;
import hadur117.core.physics.BattleField;
import hadur117.core.physics.MovementPredictor;

import java.awt.geom.Point2D;
import java.util.ArrayList;
import java.util.List;
import java.util.function.DoubleUnaryOperator;

/**
 * SEARCH-1: the movement planner that searches whole paths against every bullet in the air at once.
 *
 * <p>A path is a short chain of segments, each {@code seg} ticks long, and each segment one of five
 * drives: orbit the enemy either way at full or half speed, or brake. The search tries every chain of
 * {@code depth} segments depth first, carrying the robot's state down the tree with the engine's own
 * movement rules, runs the last drive on until every wave considered has passed, and prices the whole
 * path as the sum of what each wave would cost at the states the path has it cross us in. Only the
 * first segment is driven; the search runs again next tick (a receding horizon), and the chain the last
 * search picked, moved up one tick, is the incumbent a challenger must beat by {@code margin}.</p>
 *
 * <p>The search knows nothing of danger: each wave's price comes from the {@link Pricer} it is given.
 * It uses only the model and physics packages and the JDK.</p>
 */
public final class PathSearch {

    /** What a path's states cost against one wave. */
    public interface Pricer {
        /**
         * @param waveIndex the wave's index among those searched, nearest first
         * @param crossing the path's states while the wave crosses us, in order (not empty)
         * @param start where the path stands when the previous wave has passed (our position now for the first wave)
         * @param passed where the path stands when the wave reaches our centre
         * @return the wave's cost, 0 or more
         */
        double price(int waveIndex, List<RobotState> crossing, Point2D.Double start, Point2D.Double passed);
    }

    /** One segment's drive. */
    public enum Drive {
        /** Orbit counter-clockwise at full speed. */
        CCW(-1, 8.0),
        /** Orbit counter-clockwise at half speed. */
        CCW_SLOW(-1, 4.0),
        /** Brake, holding the side last driven. */
        STOP(0, 0.0),
        /** Orbit clockwise at half speed. */
        CW_SLOW(1, 4.0),
        /** Orbit clockwise at full speed. */
        CW(1, 8.0);

        final int side;
        final double speed;

        Drive(int side, double speed) {
            this.side = side;
            this.speed = speed;
        }

        /** @return the speed cap this drive orders, px a tick */
        public double speed() {
            return speed;
        }

        /** @return +1 clockwise, -1 counter-clockwise, 0 for a brake */
        public int side() {
            return side;
        }
    }

    /** The most ticks the last drive is run on past the chain to let the waves pass. */
    private static final int TAIL_CAP = 60;

    private final BattleField field;
    private final MovementPredictor predictor;
    private final DoubleUnaryOperator attackAngle;
    private final double wallStick;
    private final int seg;
    private final int depth;
    private final double margin;
    private final Drive[] drives;

    /** The chain the last search picked and how far into its first segment we are. */
    private Drive[] incumbent;
    private int rem = 0;

    private Point2D.Double enemy;
    private List<Wave> waves;
    private Pricer pricer;
    private final List<RobotState> trail = new ArrayList<>();
    private Drive[] bestChain;
    private double bestCost;
    private final Drive[] chain;
    private int evaluated;

    /** TRACE-2: when set, each leaf's first-wave crossing is also rated by this (views only). */
    private Pricer probe;
    private double leafProbe;
    private double bestProbe;
    private double heldProbe;
    private double probeMin;
    private double probeSum;
    private int probeN;

    /** TRACE-2: sets the probe for the next search, or null for none. */
    public void setProbe(Pricer p) {
        probe = p;
    }

    /** @return {chosen path's probe, lowest probe over all leaves, mean probe over leaves}, or null with no probe */
    public double[] probeResult(boolean heldChosen) {
        if (probe == null || probeN == 0) return null;
        return new double[] {heldChosen ? heldProbe : bestProbe, probeMin, probeSum / probeN};
    }

    /** @return whether the last search kept the incumbent chain */
    public boolean keptIncumbent() {
        return keptHeld;
    }

    private boolean keptHeld;

    /**
     * @param field the battlefield, for wall smoothing
     * @param predictor the engine's movement rules
     * @param attackAngle the angle off the tangent the orbit leans by at a given distance to the enemy
     * @param wallStick the wall smoothing stick length, px
     * @param seg ticks in a segment
     * @param depth segments in a chain
     * @param margin the share of the incumbent's cost a challenger must undercut to replace it
     * @param threeDrives true to search only the clockwise, brake and counter-clockwise drives at full speed
     */
    public PathSearch(BattleField field, MovementPredictor predictor, DoubleUnaryOperator attackAngle,
                      double wallStick, int seg, int depth, double margin, boolean threeDrives) {
        this.field = field;
        this.predictor = predictor;
        this.attackAngle = attackAngle;
        this.wallStick = wallStick;
        this.seg = Math.max(2, seg);
        this.depth = Math.max(1, depth);
        this.margin = margin;
        this.drives = threeDrives
            ? new Drive[] {Drive.CCW, Drive.STOP, Drive.CW} : Drive.values();
        this.chain = new Drive[this.depth];
    }

    /** Forgets the incumbent: a new round, or a tick the search did not drive. */
    public void reset() {
        incumbent = null;
        rem = 0;
    }

    /** @return how many chains the last search priced */
    public int evaluated() {
        return evaluated;
    }

    /**
     * Searches and returns the drive for this tick.
     *
     * @param me our state now
     * @param searched the waves to search, nearest first (at least one)
     * @param enemyLocation the enemy's position, the orbit's centre
     * @param price how each wave is priced
     * @return the drive for this tick
     */
    public Drive search(RobotState me, List<Wave> searched, Point2D.Double enemyLocation, Pricer price) {
        this.enemy = enemyLocation;
        this.waves = searched;
        this.pricer = price;
        this.evaluated = 0;
        memo.clear();
        probeMemo.clear();
        this.bestChain = null;
        this.bestCost = Double.POSITIVE_INFINITY;
        probeMin = Double.POSITIVE_INFINITY;
        probeSum = 0;
        probeN = 0;
        bestProbe = Double.NaN;
        heldProbe = Double.NaN;

        int firstLen = incumbent == null ? seg : Math.max(1, rem);
        int startSide = heldSide(null, me);
        double incumbentCost = Double.POSITIVE_INFINITY;
        Drive[] held = null;
        if (incumbent != null) {
            held = incumbent.clone();
            trail.clear();
            trail.add(me);
            incumbentCost = price(me, held, firstLen, startSide);
            heldProbe = leafProbe;
        }
        trail.clear();
        trail.add(me);
        descend(me, 0, firstLen, startSide);

        Drive[] pick = bestChain;
        keptHeld = held != null && bestCost > incumbentCost * (1 - margin);
        if (keptHeld) pick = held;
        Drive first = pick[0];
        rem = firstLen - 1;
        if (rem <= 0) {
            Drive[] next = new Drive[depth];
            System.arraycopy(pick, 1, next, 0, depth - 1);
            next[depth - 1] = pick[depth - 1];
            pick = next;
            rem = seg;
        }
        incumbent = pick;
        return first;
    }

    /** The heading to drive on this tick for a drive; the engine's orders follow it. */
    public double goAngle(RobotState s, Drive d, int heldSide) {
        int side = d.side == 0 ? heldSide : d.side;
        double bearing = Math.atan2(s.location.x - enemy.x, s.location.y - enemy.y);
        double dist = s.location.distance(enemy);
        double angle = bearing + side * (Math.PI / 2 + attackAngle.applyAsDouble(dist));
        return field.wallSmoothing(s.location, angle, side, wallStick);
    }

    /** The side a drive holds when it is a brake: the last orbit side, or the one we are moving along. */
    public int heldSide(Drive last, RobotState s) {
        if (last != null && last.side != 0) return last.side;
        double bearing = Math.atan2(s.location.x - enemy.x, s.location.y - enemy.y);
        double rel = Angles.normalRelativeAngle(s.heading - bearing);
        double along = Math.sin(rel) * Math.signum(s.velocity == 0 ? 1 : s.velocity);
        return along >= 0 ? 1 : -1;
    }

    private RobotState drive(RobotState s, Drive d, int side) {
        return predictor.nextLocation(s, d.speed, goAngle(s, d, side), false);
    }

    private void descend(RobotState s, int level, int firstLen, int heldSide) {
        if (level == depth) {
            double cost = leaf(s, chain[depth - 1], heldSideOf(chain[depth - 1], heldSide));
            evaluated++;
            if (cost < bestCost) {
                bestCost = cost;
                bestChain = chain.clone();
                bestProbe = leafProbe;
            }
            return;
        }
        int len = level == 0 ? firstLen : seg;
        int mark = trail.size();
        for (Drive d : drives) {
            chain[level] = d;
            int side = heldSideOf(d, heldSide);
            RobotState t = s;
            for (int k = 0; k < len; k++) {
                t = drive(t, d, side);
                trail.add(t);
            }
            descend(t, level + 1, firstLen, side);
            while (trail.size() > mark) trail.remove(trail.size() - 1);
        }
    }

    private static int heldSideOf(Drive d, int held) {
        return d.side == 0 ? held : d.side;
    }

    /** Prices one given chain from scratch (the incumbent). */
    private double price(RobotState me, Drive[] c, int firstLen, int startSide) {
        RobotState s = me;
        int side = startSide;
        Drive last = null;
        for (int level = 0; level < depth; level++) {
            int len = level == 0 ? firstLen : seg;
            side = heldSideOf(c[level], side);
            for (int k = 0; k < len; k++) {
                s = drive(s, c[level], side);
                trail.add(s);
            }
            last = c[level];
        }
        evaluated++;
        return leaf(s, last, side);
    }

    /** Runs the last drive on until the waves have passed, then prices the trail. */
    private double leaf(RobotState end, Drive last, int side) {
        leafProbe = Double.NaN;
        int mark = trail.size();
        RobotState s = end;
        for (int k = 0; k < TAIL_CAP && !allGone(s); k++) {
            s = drive(s, last, side);
            trail.add(s);
        }
        double total = 0;
        Point2D.Double start = trail.get(0).location;
        for (int w = 0; w < waves.size(); w++) {
            Wave wave = waves.get(w);
            List<RobotState> crossing = new ArrayList<>();
            Point2D.Double passed = null;
            for (RobotState t : trail) {
                Wave.WavePosition pos = wave.checkWavePosition(t);
                if (pos == Wave.WavePosition.GONE) {
                    if (!crossing.isEmpty()) break;
                    continue;
                }
                if (pos == Wave.WavePosition.MIDAIR) continue;
                crossing.add(t);
                if (passed == null && pos == Wave.WavePosition.BREAKING_CENTER) passed = t.location;
            }
            if (crossing.isEmpty()) continue;
            if (passed == null) passed = crossing.get(crossing.size() - 1).location;
            total += memoPrice(w, crossing, start, passed);
            if (w == 0 && probe != null) {
                leafProbe = probePrice(crossing, start, passed);
                if (!Double.isNaN(leafProbe)) {
                    probeMin = Math.min(probeMin, leafProbe);
                    probeSum += leafProbe;
                    probeN++;
                }
            }
            start = passed;
        }
        while (trail.size() > mark) trail.remove(trail.size() - 1);
        return total;
    }

    private final java.util.HashMap<Long, Double> probeMemo = new java.util.HashMap<>();

    private double probePrice(List<RobotState> crossing, Point2D.Double start, Point2D.Double passed) {
        RobotState a = crossing.get(0);
        RobotState z = crossing.get(crossing.size() - 1);
        long h = q(a.location.x);
        h = h * 1000003L + q(a.location.y);
        h = h * 1000003L + q(z.location.x);
        h = h * 1000003L + q(z.location.y);
        h = h * 1000003L + crossing.size();
        Double hit = probeMemo.get(h);
        if (hit != null) return hit;
        double v = probe.price(0, crossing, start, passed);
        probeMemo.put(h, v);
        return v;
    }

    private final java.util.HashMap<Long, Double> memo = new java.util.HashMap<>();

    /** The price of a crossing, remembered by where it starts and ends: leaves that share a prefix share it. */
    private double memoPrice(int w, List<RobotState> crossing, Point2D.Double start, Point2D.Double passed) {
        RobotState a = crossing.get(0);
        RobotState z = crossing.get(crossing.size() - 1);
        long h = w;
        h = h * 1000003L + q(a.location.x);
        h = h * 1000003L + q(a.location.y);
        h = h * 1000003L + q(z.location.x);
        h = h * 1000003L + q(z.location.y);
        h = h * 1000003L + crossing.size();
        h = h * 1000003L + q(start.x);
        h = h * 1000003L + q(start.y);
        h = h * 1000003L + q(passed.x);
        h = h * 1000003L + q(passed.y);
        Double hit = memo.get(h);
        if (hit != null) return hit;
        double v = pricer.price(w, crossing, start, passed);
        memo.put(h, v);
        return v;
    }

    private static long q(double v) {
        return Math.round(v * 4);
    }

    private boolean allGone(RobotState s) {
        for (Wave w : waves) {
            if (w.checkWavePosition(s, true) != Wave.WavePosition.GONE) return false;
        }
        return true;
    }
}
