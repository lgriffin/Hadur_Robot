package hadur117.core.move;

import hadur117.core.model.RobotState;
import hadur117.core.model.Wave;
import hadur117.core.physics.BattleField;
import hadur117.core.physics.DiaUtils;
import hadur117.core.physics.MovementPredictor;

import java.awt.geom.Point2D;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Collections;
import java.util.function.DoubleUnaryOperator;

/**
 * TREE-1 to TREE-5: the movement planner that searches a tree of legs, one level for each wave in the air.
 *
 * <p>A leg is what we drive from the moment one wave has passed until the next has: one drive (orbit the
 * enemy either way, or brake), or one drive changed for another after a counted number of ticks. At each
 * level the tree tries the leg the last search chose, both full orbits and the brake, and for each orbit
 * one timed leg that is at the cheapest spot the orbit passes when the wave arrives: stopped there, coming
 * up to speed there, or coming back through it. Every leg is run with the engine's own movement rules until
 * its wave has passed and is priced on the states the wave crosses us in. The last wave of three is priced
 * coarsely, as the cheapest spot either orbit could still reach, at a discount. A branch is dropped once its
 * price so far, with what the waves still to come cost at their cheapest in the last search, cannot beat the
 * best path found. Only the first tick of the best path is driven; the search runs again next tick with
 * that path as the one to beat.</p>
 *
 * <p>The tree knows nothing of danger: prices come from the {@link Pricer} it is given. With the position
 * factor on (TREE-4), a path's whole price is multiplied by how its first leg leaves us placed: nearer the
 * enemy costs more, less room for us to escape in costs more, and less room for the enemy costs less.</p>
 *
 * <p>It grew from {@code PathSearch} (SEARCH-1), which tries every chain of fixed-length segments. Credit for
 * ideas: BeepBoop by Kevin Clark (https://robowiki.net/wiki/BeepBoop), as the README credits; the code is
 * ours.</p>
 */
public final class PathTree {

    /** What the tree asks of the danger estimate. */
    public interface Pricer {
        /**
         * @param waveIndex the wave's index among those searched, nearest first
         * @param crossing the path's states while the wave crosses us, in order (not empty)
         * @param start where the path stands when the wave before has passed (our position now for the first)
         * @param passed where the path stands when the wave reaches our centre
         * @return the wave's price on this crossing, 0 or more
         */
        double crossing(int waveIndex, List<RobotState> crossing, Point2D.Double start, Point2D.Double passed);

        /**
         * @param waveIndex the wave's index among those searched, nearest first
         * @param at a place we could be standing when the wave arrives
         * @return a cheap price of the wave there, 0 or more; only compared with other spots of the same wave
         */
        double spot(int waveIndex, Point2D.Double at);

        /**
         * TREE-8: what a spot price of a wave is multiplied by to stand beside the crossing prices of the others.
         *
         * @param waveIndex the wave's index among those searched, nearest first
         * @return the weight, above 0; 1 where the two prices are already on one scale
         */
        default double weight(int waveIndex) {
            return 1.0;
        }
    }

    /** One tick's order: the orbit side to steer by and the speed cap. */
    public static final class Step {
        /** +1 clockwise, -1 counter-clockwise; never 0 (a brake keeps the side it holds). */
        public final int side;
        /** The speed cap, px a tick; 0 brakes. */
        public final double speed;

        Step(int side, double speed) {
            this.side = side;
            this.speed = speed;
        }
    }

    /** A leg: a drive, and maybe a second it changes to after {@code turn} ticks. Side 0 brakes. */
    static final class Leg {
        static final int NEVER = Integer.MAX_VALUE;
        final int side;
        final int turn;
        final int side2;

        Leg(int side, int turn, int side2) {
            this.side = side;
            this.turn = turn;
            this.side2 = side2;
        }

        static Leg plain(int side) {
            return new Leg(side, NEVER, side);
        }

        int sideAt(int tick) {
            return tick < turn ? side : side2;
        }

        /** The leg as it stands one tick into it. */
        Leg advanced() {
            if (turn == NEVER) return this;
            return turn <= 1 ? plain(side2) : new Leg(side, turn - 1, side2);
        }

        boolean same(Leg o) {
            if (turn == NEVER || side == side2) return (o.turn == NEVER || o.side == o.side2) && o.side == side;
            return o.side == side && o.turn == turn && o.side2 == side2;
        }
    }

    /** A leg run from a node: where it ends and what its wave costs on it. */
    private static final class Child {
        Leg leg;
        boolean onPlan;
        List<RobotState> states;
        double[] progress;
        int heldAfter;
        double price;
        Point2D.Double passed;
        double factor;
        double go0;
    }

    /** How a timed leg arrives at its spot. */
    private enum Arrival { STOPPED, RISING, RETURNING }

    /** Full speed, px a tick. */
    private static final double FULL = 8.0;
    /** The most ticks one leg is run, whatever its wave. */
    private static final int LEG_CAP = 130;
    /** A leg is run this many ticks past the tick its wave would reach us where we stand. */
    private static final int LEG_SLACK = 10;
    /** Added to every path's price, so the position factor still ranks paths no wave prices. */
    private static final double FLOOR = 0.001;
    /** What the cheapest price of a later wave in the last search is trusted at as a bound. */
    private static final double BOUND_TRUST = 0.9;
    /** Waves passing within this many ticks of each other are priced together, and no bound is used. */
    private static final int CLOSE_TICKS = 3;
    /** The coarse price of the last wave counts this much. */
    private static final double COARSE_WEIGHT = 0.75;
    /** Spots sampled across the reach on the coarse wave. */
    private static final int COARSE_SPOTS = 7;
    /** Half the robot's width, px. */
    private static final double HALF_BODY = 18.0;

    private final BattleField field;
    private final MovementPredictor predictor;
    private final DoubleUnaryOperator attackAngle;
    private final double wallStick;
    private final int maxWaves;
    private final double margin;
    private final boolean position;
    private final long seed;
    /** TREE-2: false leaves the timed legs out, so a level holds only the plan's leg, the orbits and the brake. */
    private boolean timedLegs = true;
    private boolean wide;
    /** TREE-6: true draws how each timed leg arrives afresh at every node of every search. */
    private boolean fresh;
    /** TREE-6: the state of the fresh draw's own sequence. */
    private long drawn;
    /** TREE-6: the most legs one search runs once it holds a path; 0 for no limit. */
    private int budget;
    /** TREE-7: true drives every leg on the orbit round the enemy in place of the run at the far reach point. */
    private boolean orbit;
    /** TREE-10: the level whose leg's end the position factor is taken at. */
    private int placed;
    /** TREE-10: whether that leg's wave is already at our centre, so the leg runs on past it. */
    private boolean runOn;
    /** TREE-10: how many ticks such a leg runs at least, so the place it ends at differs between paths. */
    private static final int RUN_ON_TICKS = 5;
    /** TREE-7: true leans the orbit away from the enemy by range alone, never toward it. */
    private boolean awayOnly;
    /** TREE-7: the range at which the lean away reaches nothing, px. */
    private static final double LEAN_RANGE = 650.0;
    /** TREE-8: true multiplies the coarse wave's price by the pricer's weight for it. */
    private boolean weighted;
    /** TREE-9: true offers a leg that leaves and comes back where the cheapest spot of a side is where we stand. */
    private boolean here;

    /** The legs the last search chose, already moved one tick on, and the waves they were for. */
    private Leg[] planLegs = new Leg[0];
    private Wave[] planWaves = new Wave[0];
    /** The cheapest price each wave took at any node of the last search. */
    private Map<Wave, Double> cheapest = new IdentityHashMap<>();
    private Map<Wave, Double> cheapestNow = new IdentityHashMap<>();
    private int lastSide = 1;

    private Point2D.Double enemy;
    private List<Wave> waves;
    private Pricer pricer;
    private RobotState origin;
    private int levels;
    private boolean coarseLast;
    private double[] bound;
    private final List<RobotState> trail = new ArrayList<>();
    private Leg[] current;
    private Leg[] bestLegs;
    private List<RobotState> bestPath = Collections.emptyList();
    private double best;
    private boolean bestIsPlan;
    private int evaluated;
    private int pruned;

    /**
     * @param field the battlefield, for wall smoothing and escape room
     * @param predictor the engine's movement rules
     * @param attackAngle the angle off the tangent the orbit leans by at a given distance to the enemy
     * @param wallStick the wall smoothing stick length, px
     * @param maxWaves how many waves the tree looks at, 1 to 3; the third is priced coarsely
     * @param margin the share of the last plan's price another path must undercut to replace it
     * @param position whether a path's price is multiplied by the position factor of its first leg
     * @param seed the seed of the draw that picks how each timed leg arrives
     */
    public PathTree(BattleField field, MovementPredictor predictor, DoubleUnaryOperator attackAngle,
                    double wallStick, int maxWaves, double margin, boolean position, long seed) {
        this.field = field;
        this.predictor = predictor;
        this.attackAngle = attackAngle;
        this.wallStick = wallStick;
        this.maxWaves = Math.max(1, Math.min(3, maxWaves));
        this.margin = Math.max(0, margin);
        this.position = position;
        this.seed = seed;
        this.drawn = seed;
    }

    /**
     * TREE-2: turns the timed legs on or off.
     *
     * @param on false searches only the plan's leg, both orbits and the brake at each level
     */
    public void setTimedLegs(boolean on) {
        timedLegs = on;
    }

    /**
     * TREE-2: whether every orbit gets a timed leg for each way of arriving, in place of one drawn way.
     *
     * @param on true tries all three
     */
    public void setWide(boolean on) {
        wide = on;
    }

    /**
     * TREE-6: whether the way a timed leg arrives is drawn afresh at every node of every search, so that over a
     * wave's flight many legs are tried and the kept plan holds the cheapest of them.
     *
     * @param on true draws afresh; false holds one draw for a wave and side
     * @param legs the most legs a search runs once it holds a path, 0 for no limit; the plan's path is run first
     */
    public void setFresh(boolean on, int legs) {
        fresh = on;
        budget = Math.max(0, legs);
    }

    /**
     * TREE-7: whether legs are driven on the orbit round the enemy.
     *
     * @param mode 0 runs at the side's far reach point; 1 orbits with the surf's lean, which closes to its
     *     wanted range from beyond it; 2 orbits with a lean that only ever opens the range, by how far inside
     *     {@value #LEAN_RANGE} px we are, and leaves the range beyond that to the position factor
     */
    public void setOrbit(int mode) {
        orbit = mode > 0;
        awayOnly = mode > 1;
    }

    /**
     * TREE-8: whether the coarse wave's price carries its wave's weight.
     *
     * @param on true weighs it
     */
    public void setWeighted(boolean on) {
        weighted = on;
    }

    /**
     * TREE-9: whether a side whose cheapest spot is where we stand gets a leg that leaves and comes back.
     *
     * @param on true offers it
     */
    public void setHere(boolean on) {
        here = on;
    }

    /** Forgets the last plan: a new round, or a tick the tree did not drive. */
    public void reset() {
        kept.clear();
        planLegs = new Leg[0];
        planWaves = new Wave[0];
        cheapest.clear();
        bestPath = Collections.emptyList();
        lastSide = 1;
    }

    /**
     * TREE-5: the path the last search chose, for readers outside the movement (the gun's cover).
     *
     * @return our predicted states tick by tick from the tick after the search, until the last wave a leg was
     *     run for has passed; empty before a search and after a reset. The list cannot be changed.
     */
    public List<RobotState> path() {
        return bestPath;
    }

    /** @return how many legs the last search ran */
    public int evaluated() {
        return evaluated;
    }

    /** @return the price of the path the last search chose: its waves' prices plus the floor, times its position factor */
    public double bestPrice() {
        return best;
    }

    /** @return how many branches the last search dropped on the bound */
    public int pruned() {
        return pruned;
    }

    /**
     * Searches and returns this tick's order.
     *
     * @param me our state now
     * @param searched the waves in the air, nearest first (at least one)
     * @param enemyLocation the enemy's position, the orbit's centre
     * @param price the danger estimate
     * @return the side to steer by and the speed cap for this tick
     */
    public Step search(RobotState me, List<Wave> searched, Point2D.Double enemyLocation, Pricer price) {
        enemy = enemyLocation;
        waves = searched.size() > maxWaves ? searched.subList(0, maxWaves) : searched;
        pricer = price;
        origin = me;
        evaluated = 0;
        pruned = 0;
        coarseLast = waves.size() >= 3;
        levels = coarseLast ? waves.size() - 1 : waves.size();
        // TREE-10: the position factor is taken where the leg of the first wave not yet at our centre ends;
        // when every wave is at our centre, where the last one's leg ends, run on for a few ticks.
        int atCentre = 0;
        while (atCentre < levels && waves.get(atCentre).checkWavePosition(me, Wave.WavePosition.BREAKING_CENTER)
                == Wave.WavePosition.BREAKING_CENTER) atCentre++;
        runOn = levels > 0 && atCentre >= levels;
        placed = Math.max(0, Math.min(atCentre, levels - 1));
        bound = bounds(me);
        cheapestNow = new IdentityHashMap<>();
        current = new Leg[levels];
        bestLegs = null;
        best = Double.POSITIVE_INFINITY;
        bestIsPlan = false;
        trail.clear();
        trail.add(me);

        descend(0, me, heldSide(me), 0.0, 1.0, true, me.location);

        Leg first = bestLegs[0];
        int side = first.sideAt(0);
        Step step = new Step(side == 0 ? heldSide(me) : side, side == 0 ? 0.0 : FULL);
        lastSide = step.side;
        planLegs = bestLegs.clone();
        planLegs[0] = first.advanced();
        planWaves = waves.subList(0, levels).toArray(new Wave[0]);
        cheapest = cheapestNow;
        return step;
    }

    /**
     * The heading to drive on for an orbit side from a state; the engine's orders follow it.
     *
     * @param s the state driven from
     * @param side +1 clockwise, -1 counter-clockwise
     * @return the wall-smoothed heading, radians
     */
    public double heading(RobotState s, int side) {
        double bearing = Math.atan2(s.location.x - enemy.x, s.location.y - enemy.y);
        double range = s.location.distance(enemy);
        double lean = awayOnly ? -Math.max(0.0, (LEAN_RANGE - range) / LEAN_RANGE) : attackAngle.applyAsDouble(range);
        return field.wallSmoothing(s.location, bearing + side * (Math.PI / 2 + lean), side, wallStick);
    }

    /**
     * TREE-4: how a first leg ending at {@code to} leaves us placed, as a factor on the path's price.
     *
     * @param from where we stand now
     * @param to where the first leg ends
     * @param bulletSpeed the speed of the enemy's bullets, px a tick
     * @return e to the power (distance now over distance then, less 1), times the share of the enemy's
     *     escape range the walls leave it, over the square of the share they leave us
     */
    double positionFactor(Point2D.Double from, Point2D.Double to, double bulletSpeed) {
        return PlanFactor.factor(from, to, enemy, bulletSpeed, field);
    }

    /** A repeatable draw in [0, 1) from a key: the same battle, wave and side always give the same value. */
    static double draw(long key) {
        long z = key + 0x9E3779B97F4A7C15L;
        z = (z ^ (z >>> 30)) * 0xBF58476D1CE4E5B9L;
        z = (z ^ (z >>> 27)) * 0x94D049BB133111EBL;
        z ^= z >>> 31;
        return (z >>> 11) / (double) (1L << 53);
    }

    /** What every path's price stands on: the shared plan floor with the position factor on. */
    private double floor() {
        return position ? PlanFactor.FLOOR : FLOOR;
    }

    private int heldSide(RobotState s) {
        if (Math.abs(s.velocity) < 0.5) return lastSide;
        double go = heading(s, 1);
        double along = Math.cos(s.heading - go) * s.velocity;
        return along >= 0 ? 1 : -1;
    }

    /** What the waves after each level cost at their cheapest in the last search. */
    private double[] bounds(RobotState me) {
        double[] out = new double[waves.size() + 1];
        long last = Long.MIN_VALUE;
        for (Wave w : waves) {
            long eta = Math.round((w.sourceLocation.distance(me.location) - w.distanceTraveled(me.time)) / w.bulletSpeed());
            if (last != Long.MIN_VALUE && eta - last <= CLOSE_TICKS) return out;
            last = eta;
        }
        for (int k = waves.size() - 1; k >= 1; k--) {
            Double seen = cheapest.get(waves.get(k));
            out[k - 1] = out[k] + (seen == null ? 0.0 : BOUND_TRUST * seen);
        }
        return out;
    }

    private void descend(int level, RobotState s, int held, double cost, double factor, boolean onPlan,
                         Point2D.Double start) {
        if (level == levels) {
            double total = cost;
            if (coarseLast) {
                double far = COARSE_WEIGHT * coarse(level, s, held) * (weighted ? pricer.weight(level) : 1.0);
                note(waves.get(level), far);
                total += far;
            }
            total = (floor() + total) * factor;
            double bar = bestIsPlan ? best * (1.0 - margin) : best;
            if (bestLegs == null || total < bar) {
                best = total;
                bestLegs = current.clone();
                bestGo = go0Now;
                bestIsPlan = onPlan;
                bestPath = Collections.unmodifiableList(new ArrayList<>(trail.subList(1, trail.size())));
            }
            return;
        }
        if (budget > 0 && bestLegs != null && evaluated >= budget) {
            pruned++;
            return;
        }
        Wave wave = waves.get(level);
        List<Child> kids = new ArrayList<>(6);
        Leg plan = onPlan ? planLeg(wave) : null;
        if (plan != null) add(kids, run(plan, level, s, held, start), true);
        Child cw = add(kids, run(Leg.plain(1), level, s, held, start), false);
        Child ccw = add(kids, run(Leg.plain(-1), level, s, held, start), false);
        add(kids, run(Leg.plain(0), level, s, held, start), false);
        for (int side = 1; side >= -1; side -= 2) {
            Child sweep = side > 0 ? cw : ccw;
            if (sweep == null) sweep = find(kids, side);
            if (sweep == null || !timedLegs) continue;
            for (Arrival how : arrivals(level, side)) {
                Leg timed = timedLeg(level, s, sweep, side, how);
                if (timed != null && !known(kids, timed)) add(kids, run(timed, level, s, held, start), false);
            }
        }
        // The plan's leg first, then the cheapest: a good path early makes the bound bite.
        kids.sort((a, b) -> a.onPlan != b.onPlan ? (a.onPlan ? -1 : 1) : Double.compare(a.price, b.price));
        int mark = trail.size();
        for (Child kid : kids) {
            note(wave, kid.price);
            double f = level == placed ? kid.factor : factor;
            if (bestLegs != null && level >= placed && (floor() + cost + kid.price + bound[level]) * f >= best) {
                pruned++;
                continue;
            }
            current[level] = kid.leg;
            if (level == 0) go0Now = kid.go0;
            trail.addAll(kid.states);
            descend(level + 1, kid.states.get(kid.states.size() - 1), kid.heldAfter, cost + kid.price, f,
                kid.onPlan, kid.passed);
            while (trail.size() > mark) trail.remove(trail.size() - 1);
        }
    }

    private void note(Wave wave, double price) {
        Double seen = cheapestNow.get(wave);
        if (seen == null || price < seen) cheapestNow.put(wave, price);
    }

    private Leg planLeg(Wave wave) {
        for (int i = 0; i < planWaves.length; i++) {
            if (planWaves[i] == wave) return planLegs[i];
        }
        return null;
    }

    private static Child add(List<Child> kids, Child kid, boolean onPlan) {
        if (known(kids, kid.leg)) return null;
        kid.onPlan = onPlan;
        kids.add(kid);
        return kid;
    }

    private static boolean known(List<Child> kids, Leg leg) {
        for (Child k : kids) {
            if (k.leg.same(leg)) return true;
        }
        return false;
    }

    private static Child find(List<Child> kids, int side) {
        Leg plain = Leg.plain(side);
        for (Child k : kids) {
            if (k.leg.same(plain)) return k;
        }
        return null;
    }

    /** Runs a leg from a node until its wave has passed, and prices the wave on the whole path so far. */
    /** The stick the far reach point is found with, px. */
    private static final double REACH_STICK = 100.0;
    /** TREE-1: the first wave's reach point for each side, kept while that wave is first. */
    private final Map<Wave, Point2D.Double[]> kept = new IdentityHashMap<>();
    private double bestGo = Double.NaN;
    private double go0Now;

    /**
     * TREE-1: where a leg on a side drives to: the farthest point that side can reach before the wave, as the
     * surf's options drive. The first wave's points are kept while it is first, so the drive holds from tick to tick.
     */
    private Point2D.Double destination(Wave wave, int level, RobotState from, int side) {
        int di = side > 0 ? 1 : 0;
        Point2D.Double[] k = level == 0 ? kept.computeIfAbsent(wave, w -> new Point2D.Double[2]) : null;
        if (k != null && k[di] != null) return k[di];
        Point2D.Double d = predictor.preciseEscapeAngle(side, wave.sourceLocation, wave.fireTime, wave.bulletSpeed(), from,
            attackAngle.applyAsDouble(wave.sourceLocation.distance(from.location)), REACH_STICK).location;
        if (k != null) k[di] = d;
        return d;
    }

    /** @return the heading of the first tick of the path the last search chose, rad */
    public double firstHeading() {
        return bestGo;
    }

    private Child run(Leg leg, int level, RobotState from, int held, Point2D.Double start) {
        Wave wave = waves.get(level);
        Child c = new Child();
        c.leg = leg;
        c.states = new ArrayList<>(32);
        c.progress = new double[LEG_CAP + 1];
        RobotState t = from;
        int side = held;
        double gone = 0;
        Point2D.Double[] dests = new Point2D.Double[2];
        int cap = legTicks(wave, from);
        for (int k = 0; k < cap; k++) {
            int order = leg.sideAt(k);
            if (order != 0) side = order;
            int di = side > 0 ? 1 : 0;
            double go;
            if (orbit) {
                go = heading(t, side);
            } else {
                if (dests[di] == null) dests[di] = destination(wave, level, from, side);
                go = field.wallSmoothing(t.location, DiaUtils.absoluteBearing(t.location, dests[di]), side, wallStick);
            }
            if (k == 0) c.go0 = go;
            RobotState n = predictor.nextLocation(t, order == 0 ? 0.0 : FULL, go, false);
            gone += (n.location.x - t.location.x) * Math.sin(go) + (n.location.y - t.location.y) * Math.cos(go);
            c.progress[k + 1] = gone;
            c.states.add(n);
            t = n;
            if (wave.checkWavePosition(t, true) == Wave.WavePosition.GONE
                    && !(runOn && level == placed && k + 1 < RUN_ON_TICKS)) break;
        }
        c.heldAfter = side;
        evaluated++;

        List<RobotState> crossing = new ArrayList<>();
        Point2D.Double passed = gather(wave, trail, crossing, null);
        passed = gather(wave, c.states, crossing, passed);
        if (crossing.isEmpty()) {
            c.passed = t.location;
            c.price = 0;
        } else {
            c.passed = passed != null ? passed : crossing.get(crossing.size() - 1).location;
            c.price = pricer.crossing(level, crossing, start, c.passed);
        }
        c.factor = level == placed && position ? positionFactor(origin.location, t.location, wave.bulletSpeed()) : 1.0;
        return c;
    }

    /** How long a leg for a wave may run: until the wave would reach us where we stand, and a little more. */
    private static int legTicks(Wave wave, RobotState from) {
        double left = wave.sourceLocation.distance(from.location) - wave.distanceTraveled(from.time);
        int eta = (int) Math.ceil(Math.max(0.0, left) / wave.bulletSpeed());
        return Math.max(LEG_SLACK, Math.min(LEG_CAP, eta + LEG_SLACK));
    }

    private static Point2D.Double gather(Wave wave, List<RobotState> states, List<RobotState> crossing,
                                         Point2D.Double passed) {
        for (RobotState t : states) {
            Wave.WavePosition pos = wave.checkWavePosition(t);
            if (pos == Wave.WavePosition.MIDAIR || pos == Wave.WavePosition.GONE) continue;
            crossing.add(t);
            if (passed == null && pos == Wave.WavePosition.BREAKING_CENTER) passed = t.location;
        }
        return passed;
    }

    /**
     * TREE-2: the leg that puts us on the cheapest spot an orbit passes, when the wave gets there.
     *
     * @return the leg, or null when the cheapest spot is the orbit's own end or its start
     */
    private Leg timedLeg(int level, RobotState from, Child sweep, int side, Arrival how) {
        int ticks = sweep.states.size();
        if (ticks < 4) return null;
        // The cheapest spot; where a run of spots is as cheap, its middle, so a leg a little off still lands in it.
        int at = -1;
        int runEnd = -1;
        double low = pricer.spot(level, from.location);
        for (int i = 1; i < ticks; i += 2) {
            double p = pricer.spot(level, sweep.states.get(i).location);
            if (p < low) {
                low = p;
                at = i;
                runEnd = i;
            } else if (p == low && runEnd == i - 2) {
                runEnd = i;
            }
        }
        if (at > 0) at = (at + runEnd) / 2;
        if (at < 0 && here && how != Arrival.STOPPED) return awayAndBack(alongSpeed(from, side), side, ticks - 2);
        if (at < 0 || at >= ticks - 2) return null;
        double target = sweep.progress[at + 1];
        int first = how == Arrival.RISING ? 0 : side;
        int second = how == Arrival.STOPPED ? 0 : how == Arrival.RISING ? side : -side;

        // Run the first drive and change at the first tick the second would still land on the spot.
        RobotState t = from;
        double gone = 0;
        double speed = alongSpeed(from, side);
        for (int k = 0; k < ticks; k++) {
            int left = ticks - k;
            boolean change;
            switch (how) {
                case STOPPED: change = gone + coast(speed) >= target; break;
                case RISING: change = gone + reach(speed, left - 1) < target; break;
                default: change = gone - reach(-speed, left) >= target; break;
            }
            if (change) return k == 0 ? null : new Leg(first, k, second);
            double go = heading(t, side);
            RobotState n = predictor.nextLocation(t, first == 0 ? 0.0 : FULL, go, false);
            speed = (n.location.x - t.location.x) * Math.sin(go) + (n.location.y - t.location.y) * Math.cos(go);
            gone += speed;
            t = n;
        }
        return null;
    }

    /**
     * TREE-9: the leg that drives away on a side and turns back so as to be where it started when the wave comes:
     * the longest way out that still gets back.
     *
     * @param speed our speed along the side now, px a tick
     * @param side the side driven first
     * @param ticks the ticks until the wave arrives
     * @return the leg, or null when there is no time to leave at all
     */
    static Leg awayAndBack(double speed, int side, int ticks) {
        Leg found = null;
        for (int out = 1; out < ticks; out++) {
            double v = speed;
            double at = 0;
            for (int i = 0; i < ticks; i++) {
                if (i < out) v = v < 0 ? Math.min(v + 2.0, 1.0) : Math.min(v + 1.0, FULL);
                else v = v > 0 ? Math.max(v - 2.0, -1.0) : Math.max(v - 1.0, -FULL);
                at += v;
            }
            if (at > 0) break;
            found = new Leg(side, out, -side);
        }
        return found;
    }

    /** TREE-2: how the timed legs of a level and side arrive: every way when wide, else one drawn for the wave. */
    private Arrival[] arrivals(int level, int side) {
        if (wide) return Arrival.values();
        if (fresh) {
            // TREE-6: the tree's own sequence, a step a draw, so no two nodes or ticks share one.
            drawn += 0x9E3779B97F4A7C15L;
            double d = draw(drawn);
            return new Arrival[] {d < 0.5 ? Arrival.STOPPED : d < 0.75 ? Arrival.RISING : Arrival.RETURNING};
        }
        // One draw a wave and side, so the arrival holds from tick to tick while the wave is in the air.
        double draw = draw(seed + 31L * waves.get(level).fireTime + side);
        return new Arrival[] {draw < 0.5 ? Arrival.STOPPED : draw < 0.75 ? Arrival.RISING : Arrival.RETURNING};
    }

    private double alongSpeed(RobotState s, int side) {
        return Math.cos(s.heading - heading(s, side)) * s.velocity;
    }

    /** How far we still roll along the orbit once braking from a speed. */
    static double coast(double speed) {
        double d = 0;
        for (double v = speed - 2.0; v > 0; v -= 2.0) d += v;
        return d;
    }

    /** How far full throttle along the orbit takes us in a number of ticks from a speed along it. */
    static double reach(double speed, int ticks) {
        double d = 0;
        double v = speed;
        for (int i = 0; i < ticks; i++) {
            v = v < 0 ? Math.min(v + 2.0, 1.0) : Math.min(v + 1.0, FULL);
            d += v;
        }
        return d;
    }

    /** TREE-3: the last wave, priced as the cheapest of a few spots between where the two orbits meet it. */
    private double coarse(int level, RobotState from, int held) {
        Wave wave = waves.get(level);
        Point2D.Double a = meet(wave, from, 1);
        Point2D.Double b = meet(wave, from, -1);
        Point2D.Double src = wave.sourceLocation;
        double angA = Math.atan2(a.x - src.x, a.y - src.y);
        double turn = Math.atan2(b.x - src.x, b.y - src.y) - angA;
        while (turn > Math.PI) turn -= 2 * Math.PI;
        while (turn < -Math.PI) turn += 2 * Math.PI;
        double ra = src.distance(a);
        double rb = src.distance(b);
        double low = Double.POSITIVE_INFINITY;
        for (int i = 0; i < COARSE_SPOTS; i++) {
            double u = i / (double) (COARSE_SPOTS - 1);
            double ang = angA + u * turn;
            double r = ra + u * (rb - ra);
            double x = Math.max(HALF_BODY, Math.min(field.width - HALF_BODY, src.x + Math.sin(ang) * r));
            double y = Math.max(HALF_BODY, Math.min(field.height - HALF_BODY, src.y + Math.cos(ang) * r));
            low = Math.min(low, pricer.spot(level, new Point2D.Double(x, y)));
        }
        return low;
    }

    /** Where a full orbit from a state stands when the wave reaches it. */
    private Point2D.Double meet(Wave wave, RobotState from, int side) {
        RobotState t = from;
        for (int k = 0; k < LEG_CAP; k++) {
            double reached = wave.distanceTraveled(t.time);
            if (wave.sourceLocation.distance(t.location) <= reached) break;
            t = predictor.nextLocation(t, FULL, heading(t, side), false);
        }
        evaluated++;
        return t.location;
    }
}
