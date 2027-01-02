package hadur117.core.move;

import hadur117.core.model.BotOrders;
import hadur117.core.model.RobotState;
import hadur117.core.model.Wave;
import hadur117.core.physics.Angles;
import hadur117.core.physics.BattleField;
import hadur117.core.physics.DiaUtils;
import hadur117.core.physics.MovementPredictor;

import java.awt.geom.Point2D;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.List;

/**
 * CROWD-17: the path mover, a whole movement of its own beside the three-option surf ({@code mov.engine=2}).
 *
 * <p>Each tick it lists the enemy's waves that can still touch us, soonest first, and searches two-leg
 * paths from where we stand. A leg is a drive: an orbit one way round the enemy, the other way, or a
 * brake, changed at most once for another of the three. The first leg runs until the first wave has
 * passed all of our body, the second from the state the first really ends in until the next wave has.
 * At each level the drives offered are the one kept from last tick's plan, the orbit on, the orbit back,
 * the brake, and for each orbit a run to the place on it where a body is cheapest under the leg's wave,
 * timed to arrive there stopped, at speed, or coming back, by a draw. Every leg is run tick by tick with
 * the engine's own movement rules, orbiting where the enemy will be as it brakes, leaning away only
 * inside the wanted distance, and smoothed off the walls.</p>
 *
 * <p>A path has one price: the danger crowd's mass on everything the body sweeps while each wave's front
 * is on it, along the whole path, each wave weighed by its power and how soon it arrives; a third wave
 * roughly, on the cheapest body-wide place the path could still reach, at a discount; all on a small
 * floor, times the plan factor ({@link PlanFactor}) for where the first leg ends. The kept plan is priced
 * first and wins a tie. With no wave in the air the orbits and the brake are compared on the factor
 * alone, a few ticks on, with a harder lean.</p>
 *
 * <p>A wave's firing angles that have really crossed our body hold no bullet any more and are left out
 * of every price. The search tries the first legs cheapest first and leaves one unsearched when what it
 * costs alone is already over the best path; the third wave's rough price is worked out only for a path
 * that could still win. None of that changes the path chosen ({@link #setPruning}).</p>
 *
 * <p>The draws hang on a seed, the round, the tick and the run they are for, so a choice can be
 * repeated. Credit for ideas: BeepBoop by Kevin Clark (https://robowiki.net/wiki/BeepBoop), as the
 * README credits; the code is ours.</p>
 */
public final class PathMover {

    /** Where a leg's drive came from. */
    public enum Kind { KEPT, ON, BACK, BRAKE, SPOT }

    /** A leg's drive: an orbit side (+1 clockwise, -1 counter-clockwise) and a speed limit, changed once at a tick. */
    static final class Drive {
        final Kind kind;
        final int side;
        final double limit;
        final long change;
        final int side2;
        final double limit2;

        Drive(Kind kind, int side, double limit) {
            this(kind, side, limit, Long.MAX_VALUE, side, limit);
        }

        Drive(Kind kind, int side, double limit, long change, int side2, double limit2) {
            this.kind = kind;
            this.side = side;
            this.limit = limit;
            this.change = change;
            this.side2 = side2;
            this.limit2 = limit2;
        }

        int sideAt(long time) {
            return time < change ? side : side2;
        }

        double limitAt(long time) {
            return time < change ? limit : limit2;
        }

        Drive as(Kind other) {
            return kind == other ? this : new Drive(other, side, limit, change, side2, limit2);
        }

        /** Whether the two give the same orders from {@code time} on. */
        boolean sameFrom(Drive o, long time) {
            if (sideAt(time) != o.sideAt(time) || limitAt(time) != o.limitAt(time)) return false;
            boolean flat = time >= change || (side == side2 && limit == limit2);
            boolean otherFlat = time >= o.change || (o.side == o.side2 && o.limit == o.limit2);
            if (flat || otherFlat) return flat && otherFlat;
            return change == o.change && side2 == o.side2 && limit2 == o.limit2;
        }
    }

    /** {@link #setParts}: the kept plan is carried as its orders, whatever waves they were made for. */
    public static final int PLAN_AS_ORDERS = 1;
    /** {@link #setParts}: the foreseen enemy keeps the turn it made last tick while it brakes. */
    public static final int ENEMY_TURNS = 2;
    /** {@link #setParts}: with no wave in the air a stop is priced dearer. */
    public static final int DEAR_IDLE_STOP = 4;
    /** {@link #setParts}: the firing angles of a wave that have really crossed us are left out of its price. */
    public static final int LEAVE_CROSSED = 8;
    /**
     * {@link #setParts}, with {@link #LEAVE_CROSSED}: the slice of a passing wave's front that meets our body
     * on the present tick counts as crossed. It meets the body where it stands now, before this tick's order
     * moves it, so no path can change it and it is the same for every path.
     */
    public static final int PRESENT_SLICE = 16;

    /** {@link #setSearch}: how a leg is steered: the orbit shape's wall rule looks a step on (ORBIT-4). */
    public static final int SEARCH_STEER = 1;

    private static final double FULL = 8.0;
    /** The enemy hit rate on us under which the orbit shape looks far ahead for walls. */
    private static final double LONG_LOOK_RATE = 0.03;
    /** The price every path stands on, so that the place factor ranks paths the waves do not tell apart. */
    private static final double FLOOR = PlanFactor.FLOOR;
    /** The discount on the third wave's rough price. */
    private static final double THIRD = 0.75;
    /** How many places the third wave's rough price tries across what the path can still reach. */
    private static final int THIRD_PLACES = 9;
    /** How much harder the lean is with no wave in the air. */
    private static final double IDLE_LEAN = 1.5;
    /** How many ticks a leg with no wave to run to lasts. */
    private static final int IDLE_TICKS = 5;
    /** How much dearer a stop is with no wave in the air. */
    private static final double IDLE_STOP = 1.2;
    /** The longest leg simulated, in ticks. */
    private static final int LEG_CAP = 110;
    /** Half a body, in px. */
    private static final double HALF_BODY = 18.0;
    /** The longest timed run a spot drive is made for, in ticks. */
    private static final int RUN_CAP = 50;
    /** How much a missed arrival speed counts against a missed distance, px for each px a tick. */
    private static final double SPEED_WORTH = 3.0;
    /** What the closed sums of a timed run may be off by in rounding, with much to spare, in px. */
    private static final double MISS_SLACK = 1e-6;
    /** A heavier bullet is surfed ahead of a lighter one this many ticks earlier for each point of power. */
    private static final double POWER_LEAD = 1.0 / 3.0;

    private final BattleField field;
    private final MovementPredictor predictor;
    private double wantedDistance = 650.0;
    private double wallStick = 160.0;
    private boolean spots = true;
    /** ORBIT-1: the orbit shape the headings come from, or null for the plain stick. */
    private OrbitShape shape;
    /** ORBIT-2: whether the shape looks far ahead for walls this tick: only while the enemy rarely hits us. */
    private boolean longLook;
    private long seed = 0x9E3779B97F4A7C15L;

    private MoveController ctrl;
    private RobotState now;
    /** Where the enemy will be each tick from now as it brakes; the last entry holds from then on. */
    private final List<Point2D.Double> enemyPath = new ArrayList<>(6);
    private double lean = 1.0;
    private double factorSpeed = 14.0;

    private final Drive[] kept = new Drive[2];
    /** The tick each kept leg was planned to end on; a leg whose tick has come is dropped and the next moves up. */
    private final long[] keptEnd = new long[2];
    /** The wave each kept leg was made for, read only while the plan is tied to its waves. */
    private final Wave[] keptWaves = new Wave[2];
    /** The later parts that are on, as a sum: see {@link #setParts}. */
    private int parts;
    /** The search parts that are on, as a sum: see {@link #setSearch}. */
    private int search;
    /** The enemy's heading on the tick before, for its turn rate, and that tick. */
    private double enemyHeadingBefore;
    private long enemySeen = -2;
    private int heldSide = 1;
    private Kind lastKind = Kind.ON;
    private double lastPrice;
    private int priced;
    /** TIME-27: how many times the paths were taken up cheapest first, by {@link #bestFirst}. */
    private long cheapestFirst;
    private long stillTicks;
    private long ticks;
    private final long[] kindTicks = new long[Kind.values().length];

    /** Whether first legs that cannot win are left unsearched; the choice is the same either way. */
    private boolean pruning = true;
    /** Rounds seen, so that a round's draws differ from the last one's. */
    private int round;
    private long lastTick = Long.MIN_VALUE;
    /** Our real states on the past ticks each wave in the air was on our body. */
    private final IdentityHashMap<Wave, List<RobotState>> underReal = new IdentityHashMap<>();
    /** The firing angles of each wave that have really crossed our body: no bullet is left in them. */
    private final IdentityHashMap<Wave, Wave.Intersection> crossed = new IdentityHashMap<>();
    /** The draws of the run being made. */
    private long stream = 1;
    /** Whether prices are read off the crowd's running sum; off only while the audit re-runs a search on the full read. */
    private boolean quick = true;

    /** THIRD-LEG: whether the third wave is priced on the cheapest third leg searched, not on the rough place. */
    private boolean thirdLeg;
    private final double[] headingsOn = new double[LEG_CAP];
    private final double[] headingsBack = new double[LEG_CAP];
    /** The state of a run played on plain numbers ({@link #reach}), and its place. */
    private final double[] walk = new double[6];
    private final Point2D.Double walkedTo = new Point2D.Double();
    /** LAST-TICK BOUND: whether paths are left out on what the waves ahead cost at the least last tick. */
    private boolean bound;
    private static final double BOUND_TRUST = 0.9;
    private static final double BOUND_APART = 3.0;
    /** The angles of each wave that the paths priced this tick, and last tick, swept: low and high, near the wave's bearing. */
    private final IdentityHashMap<Wave, double[]> rangeNow = new IdentityHashMap<>();
    private final IdentityHashMap<Wave, double[]> rangeLast = new IdentityHashMap<>();
    private long rangeTick = Long.MIN_VALUE;
    /** Measuring only: every search is run again whole, and the ticks counted where the first leg differs. */
    private boolean audit;
    private long auditTicks;
    private long auditChanged;
    private double auditDearer;
    /** The third wave the path last summed still owes a rough price on, or null. */
    private Wave roughWave;

    /** The tracks this tick's search has filled, and how many of them it has taken: they are all free again on the next. */
    private final List<Track> tracks = new ArrayList<>();
    private int taken;
    private final Track under = new Track();
    private final Wave.HitAngles sweptAngles = new Wave.HitAngles();
    /** TIME-26: what a first leg's own states sweep under each wave, kept once for all of its second legs; a node's row is {@code node * waves + wave}. */
    private Wave.HitAngles[] headBank = new Wave.HitAngles[0];
    private boolean[] headDone = new boolean[0];
    private int headWaves;
    private final Point2D.Double endAt = new Point2D.Double();

    Track track() {
        if (taken == tracks.size()) tracks.add(new Track());
        return tracks.get(taken++).clear();
    }

    /** A drive run from a node, with the states it drives through (the node's own state left out). */
    private static final class Leg {
        final Drive drive;
        final Track states;

        Leg(Drive drive, Track states) {
            this.drive = drive;
            this.states = states;
        }
    }

    /**
     * @param field the field
     * @param predictor the engine's movement rules
     */
    public PathMover(BattleField field, MovementPredictor predictor) {
        this.field = field;
        this.predictor = predictor;
    }

    /** Forgets the plan; call at the start of a round. */
    public void reset() {
        kept[0] = null;
        kept[1] = null;
        keptWaves[0] = null;
        keptWaves[1] = null;
        enemySeen = -2;
        heldSide = 1;
    }

    /**
     * Switches the later parts on, as a sum of {@link #PLAN_AS_ORDERS}, {@link #ENEMY_TURNS},
     * {@link #DEAR_IDLE_STOP}, {@link #LEAVE_CROSSED} and {@link #PRESENT_SLICE}; 0, the default, is the mover as
     * first battled.
     *
     * @param bits the parts that are on
     */
    public void setParts(int bits) {
        this.parts = bits;
    }

    /**
     * CROWD-32: switches the search parts on, as a sum of the {@code SEARCH_} numbers; 0, the
     * default, is the mover as shipped.
     *
     * @param bits the parts that are on
     */
    public void setSearch(int bits) {
        this.search = bits;
        if (shape != null) shape.setEarly(searches(SEARCH_STEER));
    }

    /**
     * THIRD-LEG: prices the third wave on a searched third leg when on; off, the default, it is priced on the rough place.
     *
     * @param on whether the third leg is searched
     */
    public void setThirdLeg(boolean on) {
        this.thirdLeg = on;
    }

    /** Whether the third wave is priced on a searched third leg. */
    boolean thirdLeg() {
        return thirdLeg;
    }

    /** Whether the search part {@code part} is on. */
    boolean searches(int part) {
        return (search & part) != 0;
    }

    /** Sets where the draws start, so that a run can be repeated. */
    public void setSeed(long seed) {
        this.seed = seed == 0 ? 1 : seed;
    }

    /** The distance from the enemy inside which a leg leans away, in px. */
    public void setWantedDistance(double px) {
        this.wantedDistance = px;
    }

    /** The wall stick the legs are smoothed with, in px. */
    public void setWallStick(double px) {
        this.wallStick = px;
    }

    /** Whether the runs to a chosen place are made. */
    public void setSpots(boolean on) {
        this.spots = on;
    }

    /**
     * Whether first legs whose own price already loses are left unsearched. Off, every path is priced;
     * the path chosen is the same, which is what the switch is for checking.
     */
    public void setPruning(boolean on) {
        this.pruning = on;
    }

    /**
     * LAST-TICK BOUND: also leaves a path out when its price so far, plus the least the waves it has
     * not met cost last tick (on the cheapest place last tick's paths reached, a tenth off), is over
     * the best. Much less is searched; the bound is last tick's, so the path chosen can differ.
     */
    public void setBound(boolean on) {
        this.bound = on;
    }

    /** Measuring only: runs every search a second time whole and counts the ticks where the first leg differs. */
    public void setAudit(boolean on) {
        this.audit = on;
    }

    /** The searches audited, those whose first leg differed, and the summed share by which the chosen path was dearer. */
    public double[] audited() {
        return new double[] {auditTicks, auditChanged, auditDearer};
    }

    /** The firing angles of {@code w} that have really crossed our body, or null if none have. */
    Wave.Intersection crossed(Wave w) {
        return crossed.get(w);
    }

    /** Where the first leg driven last tick came from. */
    public Kind lastKind() {
        return lastKind;
    }

    /** The price of the path driven last tick. */
    public double lastPrice() {
        return lastPrice;
    }

    /** TIME-27: how many times the paths were taken up cheapest first, whatever their first leg. */
    long cheapestFirst() {
        return cheapestFirst;
    }

    /** How many paths the last tick priced. */
    public int priced() {
        return priced;
    }

    /** The share of ticks the mover ordered a speed of 0. */
    public double stillShare() {
        return ticks == 0 ? 0 : (double) stillTicks / ticks;
    }

    /** How many ticks each kind of first leg has driven, in {@link Kind}'s order. */
    public long[] kindTicks() {
        return kindTicks.clone();
    }

    /**
     * Chooses this tick's drive and writes it into {@code orders}.
     *
     * @param orders the orders to write
     * @param me our state now
     * @param moveCtrl the waves and the danger crowd
     * @param enemy the enemy's state as last seen (place, heading, speed)
     */
    public void move(BotOrders.Builder orders, RobotState me, MoveController moveCtrl, RobotState enemy) {
        ctrl = moveCtrl;
        now = me;
        priced = 0;
        foresee(enemy);
        // A kept leg whose planned end has come is done: the leg after it moves up.
        while ((parts & PLAN_AS_ORDERS) != 0 && kept[0] != null && me.time >= keptEnd[0]) {
            kept[0] = kept[1];
            keptEnd[0] = keptEnd[1];
            kept[1] = null;
        }
        longLook = moveCtrl.normalizedEnemyHitRate() < LONG_LOOK_RATE;
        factorSpeed = 20.0 - 3.0 * moveCtrl.guessBulletPower();
        List<Wave> waves = moveCtrl.wavesInAir(me);
        waves.sort(java.util.Comparator.comparingDouble(w -> ticksAway(w) - POWER_LEAD * w.bulletPower()));
        lean = waves.isEmpty() ? IDLE_LEAN : 1.0;
        Drive best = waves.isEmpty() ? idle() : search(waves);
        // No path with a price that can be compared: keep orbiting the way we are going.
        if (best == null) best = new Drive(Kind.ON, heldSide, FULL);
        int side = best.sideAt(me.time);
        double limit = best.limitAt(me.time);
        heldSide = side;
        lastKind = best.kind;
        kindTicks[best.kind.ordinal()]++;
        ticks++;
        if (limit == 0) stillTicks++;
        orders.maxVelocity(limit);
        DiaUtils.setBackAsFront(orders, me.heading, heading(me, side));
        lean = 1.0;
    }

    private List<Wave> glideWaves = List.of();

    /**
     * GLIDE-1: takes the waves in the air, and what of each has crossed us, once a tick.
     *
     * @return a number that stays the same while the same waves are in the air, 0 with none
     */
    int glideWaves(RobotState me, MoveController moveCtrl) {
        ctrl = moveCtrl;
        now = me;
        glideWaves = moveCtrl.wavesInAir(me);
        glideWaves.sort(java.util.Comparator.comparingDouble(w -> ticksAway(w) - POWER_LEAD * w.bulletPower()));
        noteCrossed(glideWaves);
        int sum = 0;
        for (Wave w : glideWaves) sum += System.identityHashCode(w);
        return sum;
    }

    /** GLIDE-1: readies the coming calls of {@link #glidePrice} for {@code n} first slides, after this tick's {@link #glideWaves}. */
    void glideStart(RobotState enemy, int n) {
        readyHeads(n, glideWaves.size());
        foresee(enemy);
        factorSpeed = 20.0 - 3.0 * ctrl.guessBulletPower();
        taken = 0;
    }

    /** GLIDE-1: the states of a path that each wave's front is on the body at. */
    Track[] glideUnder(Track path) {
        return underEach(path, glideWaves);
    }

    /**
     * GLIDE-1: the danger of a slide and the one after it, times the factor for where the second ends.
     *
     * @param node the first slide's number, from 0
     * @param head its states under each wave
     * @param tail the second slide's states, or null for the first slide alone, with no factor
     * @param best the least price so far: a dearer pair may come back at any price over it
     */
    double glidePrice(int node, Track[] head, Track tail, double best) {
        if (tail == null) return FLOOR + waveSum(node, head, null, glideWaves, Double.POSITIVE_INFINITY, false);
        endAt.setLocation(tail.x[tail.n - 1], tail.y[tail.n - 1]);
        double factor = PlanFactor.factor(now.location, endAt, enemyPath.get(0), factorSpeed, field);
        return (FLOOR + waveSum(node, head, tail, glideWaves, best / factor - FLOOR, false)) * factor;
    }

    /** GLIDE-1: the path the glide drives, for the gun. */
    void glideDone(Track path) {
        ctrl.publishPlan(plan(path, glideWaves));
    }

    /** Where the enemy will be on the coming ticks if it brakes on its heading. */
    private void foresee(RobotState enemy) {
        enemyPath.clear();
        Point2D.Double at = enemy.location;
        double speed = enemy.velocity;
        // It keeps the turn it made on the last tick, when we saw that tick too.
        double turn = (parts & ENEMY_TURNS) != 0 && enemy.time == enemySeen + 1 ? Angles.normalRelativeAngle(enemy.heading - enemyHeadingBefore) : 0;
        if (enemy.time != enemySeen) {
            enemyHeadingBefore = enemy.heading;
            enemySeen = enemy.time;
        }
        double heading = enemy.heading;
        enemyPath.add(at);
        while (Math.abs(speed) > 0 && enemyPath.size() < 6) {
            speed = speed > 0 ? Math.max(0, speed - 2) : Math.min(0, speed + 2);
            heading += turn;
            at = field.translateToField(DiaUtils.project(at, heading, speed));
            enemyPath.add(at);
        }
    }

    private Point2D.Double enemyAt(long time) {
        int i = (int) Math.max(0, Math.min(enemyPath.size() - 1, time - now.time));
        return enemyPath.get(i);
    }

    /** With no wave in the air: short legs priced on the place they end in alone. */
    private Drive idle() {
        Drive keptHere = (parts & PLAN_AS_ORDERS) != 0 || keptWaves[0] == null ? kept[0] : null;
        List<Drive> options = offers(now, heldSide, keptHere);
        Drive best = options.get(0);
        double least = Double.POSITIVE_INFINITY;
        for (Drive d : options) {
            RobotState at = now;
            for (int t = 0; t < IDLE_TICKS; t++) at = step(at, d);
            double price = FLOOR * PlanFactor.factor(now.location, at.location, enemyPath.get(0), factorSpeed, field);
            // A stop ends where we stand, so it wins by a hair wherever the place is fair, and would then be kept.
            if ((parts & DEAR_IDLE_STOP) != 0 && d.limitAt(now.time) == 0) price *= IDLE_STOP;
            priced++;
            if (price < least) {
                least = price;
                best = d;
            }
        }
        kept[0] = best;
        keptEnd[0] = now.time + IDLE_TICKS;
        kept[1] = null;
        keptWaves[0] = null;
        keptWaves[1] = null;
        lastPrice = least;
        ctrl.publishPlan(List.of());
        return best;
    }

    /** The drives offered from {@code from}: kept first, then on, back and brake; none twice. */
    private List<Drive> offers(RobotState from, int side, Drive keptHere) {
        List<Drive> out = new ArrayList<>(6);
        if (keptHere != null) out.add(keptHere.as(Kind.KEPT));
        add(out, new Drive(Kind.ON, side, FULL), from.time);
        add(out, new Drive(Kind.BACK, -side, FULL), from.time);
        add(out, new Drive(Kind.BRAKE, side, 0), from.time);
        return out;
    }

    private static void add(List<Drive> out, Drive d, long time) {
        if (d == null) return;
        for (Drive o : out) {
            if (o.sameFrom(d, time)) return;
        }
        out.add(d);
    }

    /** With waves in the air: the cheapest path's first leg. */
    private Drive search(List<Wave> waves) {
        noteCrossed(waves);
        Wave first = waves.get(0);
        if ((parts & PLAN_AS_ORDERS) == 0 && keptWaves[0] != first) {
            // Tied to its waves, the kept plan moves up when the wave its first leg ran to has gone, and is
            // dropped when the first wave is any other.
            kept[0] = keptWaves[1] == first ? kept[1] : null;
            keptWaves[0] = kept[0] == null ? null : first;
            kept[1] = null;
            keptWaves[1] = null;
        }
        if (rangeTick != now.time - 1) rangeNow.clear();
        rangeTick = now.time;
        rangeLast.clear();
        rangeLast.putAll(rangeNow);
        rangeNow.clear();
        taken = 0;
        // The angles the priced paths sweep are only wanted by the next tick's bound.
        Pick pick = pick(waves, bound, bound);
        if (audit) {
            quick = false;
            Pick whole = pick(waves, false, false);
            quick = true;
            auditTicks++;
            boolean same = pick.first < 0 ? whole.first < 0 : whole.first >= 0
                && pick.firsts.get(pick.first).drive.sameFrom(whole.firsts.get(whole.first).drive, now.time);
            if (!same) {
                auditChanged++;
                if (whole.least > 0 && pick.first >= 0) auditDearer += Math.abs(pick.least / whole.least - 1);
            }
        }
        List<Leg> firsts = pick.firsts;
        List<Track> paths = pick.paths;
        int bestFirst = pick.first;
        Leg bestSecond = pick.second;
        double least = pick.least;
        if (bestFirst < 0) {
            // No path had a price that could be compared (none was finite): nothing is chosen or kept.
            ctrl.publishPlan(List.of());
            return null;
        }
        Track won = paths.get(bestFirst);
        int firstLegSize = won.n;
        if (bestSecond != null) won.addAll(bestSecond.states);
        Drive best = firsts.get(bestFirst).drive;
        kept[0] = best;
        keptEnd[0] = won.time[firstLegSize - 1];
        kept[1] = bestSecond == null ? null : bestSecond.drive;
        keptEnd[1] = won.time[won.n - 1];
        keptWaves[0] = first;
        keptWaves[1] = bestSecond == null ? null : nextWave(waves, won, firstLegSize - 1);
        lastPrice = least;
        ctrl.publishPlan(plan(won, waves));
        return best;
    }

    /** What a search chose: the first legs offered with their paths, the first leg and second leg of the cheapest path, and its price. */
    private static final class Pick {
        List<Leg> firsts;
        List<Track> paths;
        int first = -1;
        Leg second;
        double least;
    }

    /**
     * Prices the two-leg paths from where we stand and picks the cheapest.
     *
     * @param useBound whether paths are also left out on the last tick's least prices of the waves ahead
     * @param record whether the angles the priced paths sweep are kept for the next tick's bound
     */
    private Pick pick(List<Wave> waves, boolean useBound, boolean record) {
        Wave first = waves.get(0);
        // The kept plan is its orders, whatever waves they were made for: it outlives a wave that is hit,
        // a predicted shot turning real, and a tick with no wave.
        Drive keptFirst = kept[0];
        double[] ahead = useBound ? leastAhead(waves) : null;
        Track here = track();
        here.add(now.location.x, now.location.y, now.heading, now.velocity, now.time);
        List<Leg> firsts = legs(here, 0, heldSide, first, keptFirst, 0);
        int n = firsts.size();
        List<Track> paths = new ArrayList<>(n);
        Track[][] under = new Track[n][];
        double[] factor = new double[n];
        double[] own = new double[n];
        int[] side = new int[n];
        Wave[] next = new Wave[n];
        Integer[] order = new Integer[n];
        readyHeads(n, waves.size());
        for (int i = 0; i < n; i++) {
            Leg leg = firsts.get(i);
            Track path = track();
            path.add(here, 0);
            path.addAll(leg.states);
            int end = path.n - 1;
            paths.add(path);
            endAt.setLocation(path.x[end], path.y[end]);
            factor[i] = PlanFactor.factor(now.location, endAt, enemyPath.get(0), factorSpeed, field);
            side[i] = leg.drive.sideAt(Math.max(now.time, path.time[end] - 1));
            next[i] = nextWave(waves, path, end);
            // With no second leg this is the path's price; with one, what the first leg costs whatever follows.
            under[i] = underEach(path, waves);
            if (next[i] == null) {
                double sum = waveSum(i, under[i], null, waves, Double.POSITIVE_INFINITY, record);
                if (roughWave != null) sum += third(roughWave, path, end, side[i]);
                own[i] = (FLOOR + sum) * factor[i];
            } else {
                own[i] = (FLOOR + firstSum(i, under[i], waves, record)) * factor[i];
            }
            order[i] = i;
        }
        if (thirdLeg && pruning && ahead == null && !record) return bestFirst(waves, firsts, paths, under, factor, own, side, next);
        // Cheapest first leg first, so that the best price falls early; the tie rule below keeps the choice the same.
        java.util.Arrays.sort(order, java.util.Comparator.comparingDouble(i -> own[i]));
        double least = Double.POSITIVE_INFINITY;
        int bestKey = Integer.MAX_VALUE;
        int bestFirst = -1;
        Leg bestSecond = null;
        for (int i : order) {
            // A second leg only adds to what the first costs, so a first leg dearer than the best path cannot win.
            if (pruning && own[i] > least * (1 + 1e-9)) continue;
            // LAST-TICK BOUND: what the waves this leg has not met cost at the least last tick, added on trust.
            if (ahead != null && own[i] + aheadOf(under[i], waves, ahead) * factor[i] > least) continue;
            if (next[i] == null) {
                if (own[i] < least || (own[i] == least && i * 8 < bestKey)) {
                    least = own[i];
                    bestKey = i * 8;
                    bestFirst = i;
                    bestSecond = null;
                }
                continue;
            }
            Drive d = firsts.get(i).drive;
            Track path = paths.get(i);
            int end = path.n - 1;
            Drive keptSecond = d.kind == Kind.KEPT && kept[1] != null
                && ((parts & PLAN_AS_ORDERS) != 0 || keptWaves[1] == next[i]) ? kept[1] : null;
            List<Leg> seconds = legs(path, end, side[i], next[i], keptSecond, 1 + i);
            int m = seconds.size();
            double[] sums = new double[m];
            Wave[] owed = new Wave[m];
            Integer[] turn = new Integer[m];
            for (int j = 0; j < m; j++) {
                // What the waves may still cost before this path has lost to the best so far.
                double room = pruning ? least * (1 + 1e-9) / factor[i] - FLOOR : Double.POSITIVE_INFINITY;
                sums[j] = waveSum(i, under[i], seconds.get(j).states, waves, room, record);
                owed[j] = roughWave;
                turn[j] = j;
            }
            // The third wave's rough price only adds, so it is worked out cheapest path first, and not for
            // a path that has lost without it.
            if (pruning) java.util.Arrays.sort(turn, java.util.Comparator.comparingDouble(j -> sums[j]));
            for (int j : turn) {
                Leg s = seconds.get(j);
                if (pruning && (FLOOR + sums[j]) * factor[i] > least * (1 + 1e-9)) continue;
                if (ahead != null && owed[j] != null
                    && (FLOOR + sums[j] + THIRD * ahead[waves.indexOf(owed[j])]) * factor[i] > least) continue;
                double sum = sums[j];
                if (owed[j] != null) {
                    Track on = s.states.n == 0 ? path : s.states;
                    int last = on.n - 1;
                    int sideAfter = s.drive.sideAt(Math.max(path.time[end], on.time[last] - 1));
                    sum += thirdLeg ? thirdLeg(owed[j], on, last, sideAfter, 64 + i * 8 + j)
                        : third(owed[j], on, last, sideAfter);
                }
                double price = (FLOOR + sum) * factor[i];
                int key = i * 8 + 1 + j;
                if (price < least || (price == least && key < bestKey)) {
                    least = price;
                    bestKey = key;
                    bestFirst = i;
                    bestSecond = s;
                }
            }
        }
        Pick out = new Pick();
        out.firsts = firsts;
        out.paths = paths;
        out.first = bestFirst;
        out.second = bestSecond;
        out.least = least;
        return out;
    }

    /** TIME-27: a path not yet priced whole, with the least it can still cost: a first leg ({@code j} -1) or a first and a second. */
    private static final class Open {
        final double bound;
        final int i;
        final int j;
        final double sum;
        final Leg second;
        final Wave owed;

        Open(double bound, int i, int j, double sum, Leg second, Wave owed) {
            this.bound = bound;
            this.i = i;
            this.j = j;
            this.sum = sum;
            this.second = second;
            this.owed = owed;
        }
    }

    /**
     * TIME-27: the rest of {@link #pick} while the third leg is searched. That leg is the dear part of a price, so
     * the path that can still be cheapest is always taken up next, whatever its first leg, and the search ends
     * when the best price found is under all that is left. The path chosen is the one {@link #pick} chooses: the
     * same prices, the same slack, and the same rule for a tie. It is not used while the priced paths' angles are
     * kept for the next tick's bound, since it prices fewer of them.
     */
    private Pick bestFirst(List<Wave> waves, List<Leg> firsts, List<Track> paths, Track[][] under, double[] factor,
                           double[] own, int[] side, Wave[] next) {
        List<Open> open = new ArrayList<>(36);
        for (int i = 0; i < firsts.size(); i++) open.add(new Open(own[i], i, -1, 0, null, null));
        Pick out = new Pick();
        out.firsts = firsts;
        out.paths = paths;
        out.least = Double.POSITIVE_INFINITY;
        int bestKey = Integer.MAX_VALUE;
        cheapestFirst++;
        while (!open.isEmpty()) {
            // A plain scan for the least, on purpose: there are about 36 paths at most, and a tie goes to the first.
            int at = 0;
            for (int k = 1; k < open.size(); k++) {
                if (Double.compare(open.get(k).bound, open.get(at).bound) < 0) at = k;
            }
            Open o = open.remove(at);
            if (o.bound > out.least * (1 + 1e-9)) break;
            int i = o.i;
            Track path = paths.get(i);
            int end = path.n - 1;
            if (o.j < 0 && next[i] != null) {
                Drive keptSecond = firsts.get(i).drive.kind == Kind.KEPT && kept[1] != null
                    && ((parts & PLAN_AS_ORDERS) != 0 || keptWaves[1] == next[i]) ? kept[1] : null;
                List<Leg> seconds = legs(path, end, side[i], next[i], keptSecond, 1 + i);
                for (int j = 0; j < seconds.size(); j++) {
                    double room = out.least * (1 + 1e-9) / factor[i] - FLOOR;
                    double sum = waveSum(i, under[i], seconds.get(j).states, waves, room, false);
                    open.add(new Open((FLOOR + sum) * factor[i], i, j, sum, seconds.get(j), roughWave));
                }
                continue;
            }
            double price = o.bound;
            if (o.owed != null) {
                Track on = o.second.states.n == 0 ? path : o.second.states;
                int last = on.n - 1;
                int sideAfter = o.second.drive.sideAt(Math.max(path.time[end], on.time[last] - 1));
                price = (FLOOR + (o.sum + thirdLeg(o.owed, on, last, sideAfter, 64 + i * 8 + o.j))) * factor[i];
            }
            int key = i * 8 + 1 + o.j;
            if (price < out.least || (price == out.least && key < bestKey)) {
                out.least = price;
                bestKey = key;
                out.first = i;
                out.second = o.second;
            }
        }
        return out;
    }

    /**
     * LAST-TICK BOUND: for each wave, the least it can be expected to cost: its weight on the cheapest
     * body-wide place within the angles that any path priced last tick swept on it, a tenth off. All 0
     * when no path met it last tick, and when two waves arrive within three ticks of each other.
     */
    private double[] leastAhead(List<Wave> waves) {
        double[] out = new double[waves.size()];
        DangerCrowd crowd = ctrl.crowd();
        if (crowd == null) return out;
        for (int i = 0; i + 1 < waves.size(); i++) {
            if (Math.abs(ticksAway(waves.get(i + 1)) - ticksAway(waves.get(i))) < BOUND_APART) return out;
        }
        for (int i = 0; i < waves.size(); i++) {
            Wave w = waves.get(i);
            double[] range = rangeLast.get(w);
            if (range == null) continue;
            double half = Math.atan(HALF_BODY / Math.max(HALF_BODY, now.location.distance(w.sourceLocation)));
            double least = Double.POSITIVE_INFINITY;
            for (double centre = range[0] + half; ; centre += half / 2) {
                double at = Math.min(centre, range[1] - half);
                least = Math.min(least, crowd.window(w, at - half, at + half));
                if (centre >= range[1] - half) break;
            }
            out[i] = BOUND_TRUST * weight(w) * least;
        }
        return out;
    }

    /** The bound for a first leg: the second wave's and the third's (at its discount), where the leg has not met them. */
    private static double aheadOf(Track[] head, List<Wave> waves, double[] ahead) {
        double sum = 0;
        if (waves.size() > 1 && head[1].n == 0) sum += ahead[1];
        if (waves.size() > 2 && head[2].n == 0 && waves.get(2).firingWave) sum += THIRD * ahead[2];
        return sum;
    }

    /** Widens the angles of {@code w} that this tick's priced paths have swept. */
    private void noteSwept(Wave w, Wave.Intersection swept) {
        double centre = DiaUtils.normalizeAngle(swept.angle, w.absBearing);
        double[] range = rangeNow.get(w);
        if (range == null) {
            rangeNow.put(w, new double[] {centre - swept.bandwidth, centre + swept.bandwidth});
        } else {
            range[0] = Math.min(range[0], centre - swept.bandwidth);
            range[1] = Math.max(range[1], centre + swept.bandwidth);
        }
    }


    /**
     * Notes which firing angles of each wave in the air have really crossed our body, from our real
     * states on the ticks before this one, and with {@link #PRESENT_SLICE} on this one too, and forgets the
     * waves that have gone.
     */
    private void noteCrossed(List<Wave> waves) {
        if (now.time <= lastTick) {
            round++;
            underReal.clear();
        }
        lastTick = now.time;
        underReal.keySet().removeIf(w -> !waves.contains(w));
        crossed.clear();
        for (int i = 0; i < waves.size(); i++) {
            Wave w = waves.get(i);
            // The crowd makes a wave's distribution when it is first asked, and may then drop the others'
            // to make room. Asking for every wave here keeps each one the same through the whole search.
            ctrl.getDangerScore(w, new Wave.Intersection(w.absBearing, 1e-6), Math.min(i, MoveController.PASSING_SLOT));
            boolean onUs = w.checkWavePosition(now).isBreaking();
            boolean presentToo = (parts & PRESENT_SLICE) != 0;
            // CROWD-17: with the present slice counted, where we stand now joins the real states first.
            if (onUs && presentToo) underReal.computeIfAbsent(w, k -> new ArrayList<>(8)).add(now);
            List<RobotState> real = underReal.get(w);
            if (real != null) {
                Wave.Intersection gone = w.preciseIntersection(real);
                if (gone != null) crossed.put(w, gone);
            }
            // Otherwise this tick's slice of the front is still to come; it counts as crossed from the next tick on.
            if (onUs && !presentToo) underReal.computeIfAbsent(w, k -> new ArrayList<>(8)).add(now);
        }
    }

    /**
     * The drives offered from state {@code at} of {@code track} with the states each drives through until {@code wave} has
     * passed: kept first, then on, back, brake, and the two runs to a place; none twice. The two orbits
     * are run once and serve both as legs and as the lines the runs to a place are measured along.
     *
     * @param key the node's number this tick, which the runs' draws hang on
     */
    private List<Leg> legs(Track track, int at, int side, Wave wave, Drive keptHere, int key) {
        long start = track.time[at];
        Drive onDrive = new Drive(Kind.ON, side, FULL);
        Drive backDrive = new Drive(Kind.BACK, -side, FULL);
        // A node's two orbits are finished with before the next node's are run, so the two arrays serve every node.
        double[] onHeadings = headingsOn;
        double[] backHeadings = headingsBack;
        Track on = drive(track, at, onDrive, wave, onHeadings);
        Track back = drive(track, at, backDrive, wave, backHeadings);
        List<Drive> drives = new ArrayList<>(6);
        if (keptHere != null) drives.add(keptHere.as(Kind.KEPT));
        add(drives, onDrive, start);
        add(drives, backDrive, start);
        add(drives, new Drive(Kind.BRAKE, side, 0), start);
        if (spots) {
            add(drives, spot(track, at, side, wave, on, onHeadings, 2 * key), start);
            add(drives, spot(track, at, -side, wave, back, backHeadings, 2 * key + 1), start);
        }
        List<Leg> out = new ArrayList<>(drives.size());
        for (Drive d : drives) {
            Track states = d.sameFrom(onDrive, start) ? on
                : d.sameFrom(backDrive, start) ? back : drive(track, at, d, wave, null);
            out.add(new Leg(d, states));
        }
        return out;
    }

    /**
     * The states {@code drive} goes through from state {@code at} of {@code from} until {@code wave} has passed all of the body.
     *
     * @param headings null, or where to keep the heading each step was driven on, the step from
     *     there first
     */
    private Track drive(Track from, int at, Drive drive, Wave wave, double[] headings) {
        Track out = track();
        double[] st = stand(from, at);
        long time = from.time[at];
        for (int t = 0; t < LEG_CAP; t++) {
            if (wave.checkWavePosition(st[0], st[1], time, false, null) == Wave.WavePosition.GONE) break;
            double heading = heading(st, time, drive.sideAt(time));
            if (headings != null) headings[t] = heading;
            predictor.nextLocation(st, drive.limitAt(time), heading, false);
            time++;
            out.add(st[0], st[1], st[2], st[3], time);
        }
        return out;
    }

    /** Puts a track's state into {@link #walk}, for a run played on from it. */
    private double[] stand(Track from, int at) {
        walk[0] = from.x[at];
        walk[1] = from.y[at];
        walk[2] = from.heading[at];
        walk[3] = from.velocity[at];
        return walk;
    }

    /** The wave a leg starting at state {@code at} of {@code from} runs to: the soonest after the first that has not yet passed all of the body there. */
    private static Wave nextWave(List<Wave> waves, Track from, int at) {
        for (int i = 1; i < waves.size(); i++) {
            Wave w = waves.get(i);
            if (w.checkWavePosition(from.x[at], from.y[at], from.time[at], false, null) != Wave.WavePosition.GONE) return w;
        }
        return null;
    }

    /** One tick of a drive, by the engine's rules. */
    private RobotState step(RobotState at, Drive drive) {
        return predictor.nextLocation(at, drive.limitAt(at.time), heading(at, drive.sideAt(at.time)), false);
    }

    /** The heading of an orbit on {@code side} round where the enemy will be: square to it, leaning away inside the wanted distance, off the walls. */
    double heading(RobotState at, int side) {
        if (shape != null) return shape.heading(at, side, enemyAt(at.time), lean, longLook);
        return orbitHeading(field, at.location, enemyAt(at.time), side, lean, wantedDistance, wallStick);
    }

    /**
     * ORBIT-1: takes the legs' headings from the orbit shape, with its own wall rules, in place of the
     * plain stick.
     *
     * @param on whether the shape is used
     */
    public void setShape(boolean on) {
        setShape(on, 0);
    }

    /**
     * ORBIT-1: as {@link #setShape(boolean)}, with the range the shape's retreat starts inside.
     *
     * @param on whether the shape is used
     * @param far the range, in px; 0 for the shape's own
     */
    public void setShape(boolean on, double far) {
        shape = on ? new OrbitShape(field) : null;
        if (shape != null) {
            shape.setFar(far);
            shape.setEarly(searches(SEARCH_STEER));
        }
    }

    /**
     * The orbit's heading on its own, for use outside the mover.
     *
     * @param field the field
     * @param at our place
     * @param centre the place orbited, where the enemy is that tick
     * @param side +1 clockwise, -1 counter-clockwise
     * @param lean 1 with a wave in the air, more with none
     * @param wantedDistance the distance inside which the orbit leans away, in px
     * @param wallStick the wall stick, in px
     * @return the heading to travel on, absolute radians
     */
    public static double orbitHeading(BattleField field, Point2D.Double at, Point2D.Double centre, int side,
                                      double lean, double wantedDistance, double wallStick) {
        double away = DiaUtils.absoluteBearing(centre, at);
        double tilt = lean * Math.max(0.0, (wantedDistance - centre.distance(at)) / wantedDistance);
        return field.wallSmoothing(at, away + side * (Math.PI / 2 - Math.min(Math.PI / 2, tilt)), side, wallStick);
    }

    /** Our states of {@code path} each wave's front is on the body at, wave by wave in {@code waves}' order. */
    private Track[] underEach(Track path, List<Wave> waves) {
        Track[] out = new Track[waves.size()];
        for (int i = 0; i < out.length; i++) {
            out[i] = track();
            addUnder(waves.get(i), path, out[i]);
        }
        return out;
    }

    /** Adds to {@code under} the states of {@code path} the wave's front is on the body at. */
    private static void addUnder(Wave w, Track path, Track under) {
        for (int i = 0; i < path.n; i++) {
            if (w.checkWavePosition(path.x[i], path.y[i], path.time[i], false, null).isBreaking()) under.add(path, i);
        }
    }

    /** TIME-26: room for what {@code n} first legs sweep under each of the waves, none worked out yet. */
    private void readyHeads(int n, int waves) {
        headWaves = waves;
        if (headBank.length < n * headWaves) {
            headBank = java.util.Arrays.copyOf(headBank, n * headWaves);
            headDone = new boolean[headBank.length];
        }
        java.util.Arrays.fill(headDone, 0, n * headWaves, false);
    }

    /** The angles the states of a first leg's {@code head} sweep under {@code w}, worked out the first time they are asked for. */
    private Wave.HitAngles headAngles(int node, int wave, Wave w, Track head) {
        int at = node * headWaves + wave;
        Wave.HitAngles angles = headBank[at];
        if (angles == null) headBank[at] = angles = new Wave.HitAngles();
        if (!headDone[at]) {
            angles.clear();
            for (int s = 0; s < head.n; s++) w.cross(angles, head.x[s], head.y[s], head.time[s]);
            headDone[at] = true;
        }
        return angles;
    }

    private Wave.Intersection swept(Wave w, Track under) {
        return w.preciseIntersection(under.x, under.y, under.time, under.n, sweptAngles);
    }

    /**
     * Every wave's weighed mass on what a path's body sweeps under it. The path is a first leg, given by
     * its states under each wave, and the states of a second leg, or null for none. A third wave the path
     * does not meet is left in {@link #roughWave}: its rough price ({@link #third}) is the dear part, and
     * is owed only by a path that could still win without it.
     *
     * @param room once the sum is over this the path has lost, and what is returned is only known to be over it
     */
    private double waveSum(int node, Track[] head, Track tail, List<Wave> waves, double room,
                           boolean record) {
        priced++;
        roughWave = null;
        double sum = 0;
        int met = 0;
        for (int i = 0; i < waves.size(); i++) {
            Wave w = waves.get(i);
            // TIME-26: the first leg's states are crossed once; each second leg goes on from there, in the same order.
            Wave.HitAngles gathered = headAngles(node, i, w, head[i]);
            if (tail != null) {
                sweptAngles.from(gathered);
                for (int s = 0; s < tail.n; s++) {
                    if (w.checkWavePosition(tail.x[s], tail.y[s], tail.time[s], false, null).isBreaking()) {
                        w.cross(sweptAngles, tail.x[s], tail.y[s], tail.time[s]);
                    }
                }
                gathered = sweptAngles;
            }
            {
                Wave.Intersection swept = gathered.span();
                if (swept != null) {
                    met++;
                    if (record) noteSwept(w, swept);
                    sum += weight(w) * mass(w, swept, Math.min(i, MoveController.PASSING_SLOT));
                    if (sum > room) return sum;
                    continue;
                }
            }
            if (met >= 2 && w.firingWave) {
                roughWave = w;
                break;
            }
        }
        return sum;
    }

    /**
     * What a first leg costs whatever follows it: the weighed mass of the waves its own states sweep,
     * up to the first wave it does not meet. A longer path sweeps no less of each, and every other part
     * of a price is at least 0, so no path that starts with this leg is cheaper.
     */
    private double firstSum(int node, Track[] head, List<Wave> waves, boolean record) {
        double sum = 0;
        for (int i = 0; i < waves.size(); i++) {
            Wave w = waves.get(i);
            Wave.Intersection swept = headAngles(node, i, w, head[i]).span();
            if (swept == null) break;
            if (record) noteSwept(w, swept);
            sum += weight(w) * mass(w, swept, Math.min(i, MoveController.PASSING_SLOT));
        }
        return sum;
    }

    /**
     * The crowd's mass on {@code swept}, less the part of it that has really crossed our body already:
     * a bullet in those angles would have hit us by now.
     */
    double mass(Wave w, Wave.Intersection swept, int slot) {
        double low = swept.angle - swept.bandwidth;
        double high = swept.angle + swept.bandwidth;
        Wave.Intersection gone = (parts & LEAVE_CROSSED) != 0 ? crossed.get(w) : null;
        if (gone == null) return stretch(w, low, high, slot);
        double centre = DiaUtils.normalizeAngle(gone.angle, swept.angle);
        double goneLow = centre - gone.bandwidth;
        double goneHigh = centre + gone.bandwidth;
        if (goneHigh <= low || goneLow >= high) return stretch(w, low, high, slot);
        double sum = 0;
        if (goneLow > low) sum += stretch(w, low, goneLow, slot);
        if (goneHigh < high) sum += stretch(w, goneHigh, high, slot);
        return sum;
    }

    /** The crowd's mass between two firing angles: off its running sum, which makes nothing new, where there is a crowd. */
    private double stretch(Wave w, double low, double high, int slot) {
        DangerCrowd crowd = quick ? ctrl.crowd() : null;
        if (crowd != null) return crowd.window(w, low, high);
        return ctrl.getDangerScore(w, new Wave.Intersection((low + high) / 2, (high - low) / 2), slot);
    }

    /** The firing angles of {@code w} the path's body is in while its front is on the body, or null if they never meet. */
    private Wave.Intersection sweptBy(Wave w, Track path) {
        addUnder(w, path, under.clear());
        return swept(w, under);
    }

    /** A third wave's part of a price: its weight on the cheapest place the path could still reach, at a discount. */
    private double third(Wave w, Track on, int end, int side) {
        return THIRD * weight(w) * roughly(w, on, end, side);
    }

    /** THIRD-LEG: a third wave's part of a price on the cheapest third leg searched from state {@code end} of {@code on}, at the same discount. */
    private double thirdLeg(Wave w, Track on, int end, int side, int key) {
        // TIME-27: the drives of legs(), but only their states under the wave are kept: nothing else of a third leg is asked for.
        long start = on.time[end];
        Drive onDrive = new Drive(Kind.ON, side, FULL);
        Drive backDrive = new Drive(Kind.BACK, -side, FULL);
        Drive brake = new Drive(Kind.BRAKE, side, 0);
        Track onStates = drive(on, end, onDrive, w, headingsOn);
        Track backStates = drive(on, end, backDrive, w, headingsBack);
        double least = Math.min(massOr(w, sweptBy(w, onStates)), massOr(w, sweptBy(w, backStates)));
        least = Math.min(least, massOr(w, sweptRunning(w, on, end, brake)));
        if (spots) {
            for (int k = 0; k < 2; k++) {
                Drive spot = k == 0 ? spot(on, end, side, w, onStates, headingsOn, 2 * key)
                    : spot(on, end, -side, w, backStates, headingsBack, 2 * key + 1);
                if (spot == null || spot.sameFrom(onDrive, start) || spot.sameFrom(backDrive, start) || spot.sameFrom(brake, start)) continue;
                least = Math.min(least, massOr(w, sweptRunning(w, on, end, spot)));
            }
        }
        if (least == Double.POSITIVE_INFINITY) return third(w, on, end, side);
        return THIRD * weight(w) * least;
    }

    /** The mass on {@code swept} under a third wave, or infinite where there is none. */
    private double massOr(Wave w, Wave.Intersection swept) {
        return swept == null ? Double.POSITIVE_INFINITY : mass(w, swept, Math.min(2, MoveController.PASSING_SLOT));
    }

    /**
     * TIME-27: the firing angles of {@code w} that {@code drive} from state {@code at} of {@code from} sweeps, run on
     * plain numbers. The states are those of {@link #drive(Track, int, Drive, Wave, double[])}; a body that has come
     * to rest and is not asked to move again stays where it is, so its steps are not worked out.
     */
    private Wave.Intersection sweptRunning(Wave w, Track from, int at, Drive drive) {
        double[] st = stand(from, at);
        long time = from.time[at];
        under.clear();
        for (int t = 0; t <= LEG_CAP; t++) {
            Wave.WavePosition on = w.checkWavePosition(st[0], st[1], time, false, null);
            if (on == Wave.WavePosition.GONE) break;
            if (t > 0 && on.isBreaking()) under.add(st[0], st[1], st[2], st[3], time);
            if (t == LEG_CAP) break;
            boolean atRest = st[3] == 0 && (time >= drive.change ? drive.limit2 == 0 : drive.limit == 0 && drive.change == Long.MAX_VALUE);
            if (!atRest) predictor.nextLocation(st, drive.limitAt(time), heading(st, time, drive.sideAt(time)), false);
            time++;
        }
        return swept(w, under);
    }

    /** The cheapest body-wide place on {@code w} between where the two orbits from state {@code end} of {@code on} would meet it. */
    private double roughly(Wave w, Track on, int end, int side) {
        double a = reach(w, on, end, new Drive(Kind.ON, side, FULL));
        double b = a + Angles.normalRelativeAngle(reach(w, on, end, new Drive(Kind.BACK, -side, FULL)) - a);
        DangerCrowd crowd = quick ? ctrl.crowd() : null;
        double least = Double.POSITIVE_INFINITY;
        double half = Math.atan(HALF_BODY / Math.max(HALF_BODY, w.sourceLocation.distance(on.x[end], on.y[end])));
        for (int k = 0; k < THIRD_PLACES; k++) {
            double angle = a + (b - a) * k / (THIRD_PLACES - 1);
            least = Math.min(least, crowd != null ? crowd.window(w, angle - half, angle + half)
                : ctrl.getDangerScore(w, new Wave.Intersection(angle, half), MoveController.PASSING_SLOT));
        }
        return least;
    }

    /** The bearing from the wave's source of where {@code drive} from state {@code start} of {@code from} stands when the wave reaches it. */
    private double reach(Wave w, Track from, int start, Drive drive) {
        // TIME-23: only where it ends is wanted, so the steps are played on plain numbers: two such runs a path.
        double[] at = stand(from, start);
        long time = from.time[start];
        for (int t = 0; t < LEG_CAP
                && w.checkWavePosition(at[0], at[1], time, false, null) == Wave.WavePosition.MIDAIR; t++, time++) {
            predictor.nextLocation(at, drive.limitAt(time), heading(at, time, drive.sideAt(time)), false);
        }
        walkedTo.setLocation(at[0], at[1]);
        return DiaUtils.absoluteBearing(w.sourceLocation, walkedTo);
    }

    /** {@link #heading(RobotState, int)} from {@code {x, y, heading, velocity}} at {@code time}. */
    private double heading(double[] at, long time, int side) {
        if (shape != null) return shape.heading(at[0], at[1], at[2], at[3], side, enemyAt(time), lean, longLook);
        walkedTo.setLocation(at[0], at[1]);
        return orbitHeading(field, walkedTo, enemyAt(time), side, lean, wantedDistance, wallStick);
    }

    /** A wave's weight: heavier for a stronger bullet and for one that arrives sooner. */
    private double weight(Wave w) {
        return weight(w.bulletPower(), ticksAway(w));
    }

    /**
     * A wave's weight on its own, for use outside the mover.
     *
     * @param power the bullet's power
     * @param ticksAway the ticks until the wave reaches us now, at least 1
     * @return the weight
     */
    public static double weight(double power, double ticksAway) {
        return (0.2 + power) / Math.sqrt(4.0 + Math.max(1.0, ticksAway));
    }

    /**
     * A path's price from its parts, for use outside the mover.
     *
     * @param weighedMass the sum over the path's waves of weight times the mass swept
     * @param factor the plan factor for where the first leg ends ({@link PlanFactor#factor})
     * @return the price
     */
    public static double price(double weighedMass, double factor) {
        return (FLOOR + weighedMass) * factor;
    }

    /** The whole ticks until the wave's front reaches the nearest point of our body as it stands now, at least 1. */
    private double ticksAway(Wave w) {
        double dx = Math.max(0.0, Math.abs(w.sourceLocation.x - now.location.x) - HALF_BODY);
        double dy = Math.max(0.0, Math.abs(w.sourceLocation.y - now.location.y) - HALF_BODY);
        return Math.max(1.0, Math.floor(Math.hypot(dx, dy) / w.bulletSpeed()) - (now.time - w.fireTime));
    }

    /** What the gun is told: the first two waves' swept stretches on the path, with the hit-rate floor and the crowd's mass. */
    private List<PlanInterval> plan(Track path, List<Wave> waves) {
        List<PlanInterval> out = new ArrayList<>(2);
        for (int i = 0; i < waves.size() && out.size() < 2; i++) {
            Wave w = waves.get(i);
            Wave.Intersection stretch = sweptBy(w, path);
            if (stretch == null) continue;
            double mass = ctrl.getDangerScore(w, stretch, Math.min(i, MoveController.PASSING_SLOT));
            out.add(PlanInterval.of(w, stretch, ctrl.normalizedEnemyHitRate() + mass));
        }
        return out;
    }

    /**
     * A run along {@code side}'s orbit from state {@code start} of {@code from} to the place on it where a body is cheapest under
     * {@code wave}, timed to be there as the wave passes: stopped (half the draws), at full speed, or
     * coming back at full speed (a quarter each). The run is one drive, or one changed for another once.
     *
     * @param orbit the states the plain orbit on {@code side} drives through from there
     * @param headings the heading each of the orbit's steps was driven on
     * @param key the run's number this tick, which its draws hang on
     */
    private Drive spot(Track from, int start, int side, Wave wave, Track orbit, double[] headings, int key) {
        DangerCrowd crowd = ctrl.crowd();
        double gone = 0;
        double bestGone = 0;
        double bestDistance = Double.NaN;
        double least = Double.POSITIVE_INFINITY;
        // The places looked at: where we stand and every state of the orbit but its last, where the wave has passed.
        for (int t = 0; t < orbit.n; t++) {
            Track on = t == 0 ? from : orbit;
            int i = t == 0 ? start : t - 1;
            walkedTo.setLocation(on.x[i], on.y[i]);
            double distance = walkedTo.distance(wave.sourceLocation);
            double bearing = DiaUtils.absoluteBearing(wave.sourceLocation, walkedTo);
            double half = Math.atan(HALF_BODY / Math.max(HALF_BODY, distance));
            // Many body-wide windows on one wave: read off the crowd's running sum, the same mass to rounding.
            double mass = crowd != null ? crowd.window(wave, bearing - half, bearing + half)
                : ctrl.getDangerScore(wave, new Wave.Intersection(bearing, half), 0);
            if (mass < least) {
                least = mass;
                bestDistance = distance;
                bestGone = gone;
            }
            // Signed along the orbit: the ticks spent slowing from the other way take us back, not on.
            gone += along(orbit, t, t + 1 < orbit.n ? headings[t + 1] : heading(stand(orbit, t), orbit.time[t], side));
        }
        if (Double.isNaN(bestDistance)) return null;
        // The ticks from the leg's start until the wave has passed a body at that place, less one.
        int run = (int) Math.ceil((bestDistance + HALF_BODY * Math.sqrt(2)
            - wave.distanceTraveled(from.time[start])) / wave.bulletSpeed()) - 1;
        if (run < 1 || run > RUN_CAP) return null;
        startDraws(now.time, key);
        return timed(from.time[start], side, along(from, start, headings[0]), run, bestGone, arrival(draw(4)));
    }

    /** Our speed along an orbit whose heading at {@code at} is {@code orbitHeading}: forward if we are going its way. */
    private static double along(Track on, int at, double orbitHeading) {
        return Math.cos(Angles.normalRelativeAngle(on.heading[at] - orbitHeading)) * on.velocity[at];
    }

    /** The speed a run arrives at for a draw of 0 to 3: stopped for two of the four, on and coming back for one each. */
    static double arrival(int draw) {
        return draw < 2 ? 0 : draw == 2 ? FULL : -FULL;
    }

    /**
     * Starts the draws of one run. They hang on the seed, the round, the tick and the run's number and
     * on nothing else, so that leaving a path unsearched does not change another path's draws.
     */
    void startDraws(long time, int key) {
        long z = seed + 0x9E3779B97F4A7C15L * (time * 64 + key) + 0xD1B54A32D192ED03L * round;
        z = (z ^ (z >>> 30)) * 0xBF58476D1CE4E5B9L;
        z = (z ^ (z >>> 27)) * 0x94D049BB133111EBL;
        z ^= z >>> 31;
        stream = z == 0 ? 1 : z;
    }

    /**
     * The drive of at most one change that, from a speed of {@code along} on the orbit, in {@code run}
     * ticks comes nearest to covering {@code distance} and ending at speed {@code arrive}; ties fall to
     * the draw.
     */
    private Drive timed(long start, int side, double along, int run, double distance, double arrive) {
        double least = Double.POSITIVE_INFINITY;
        int bestFirst = 1;
        int bestSecond = 1;
        int bestChange = run;
        for (int first = -1; first <= 1; first++) {
            double v = along;
            double x = 0;
            for (int change = 0; change <= run; change++) {
                // The first order held for `change` ticks (v and x say where that leaves us), then each second order.
                for (int second = -1; second <= 1; second++) {
                    if (second == first && change < run) continue;
                    long drawn = nextDraw();
                    // TIME-27: most runs miss by more than the best so far, which their sums tell without playing them.
                    if (missOf(v, x, second, run - change, distance, arrive) - MISS_SLACK >= least) continue;
                    double v2 = v;
                    double x2 = x;
                    for (int t = change; t < run; t++) {
                        double was = v2;
                        v2 = speedAfter(v2, second);
                        x2 += v2;
                        if (v2 == was) {
                            // The speed has settled: the rest of the run is the same step again.
                            x2 += v2 * (run - 1 - t);
                            break;
                        }
                    }
                    double miss = SPEED_WORTH * Math.abs(v2 - arrive) + Math.abs(x2 - distance) + 1e-3 * (int) (drawn % 1000);
                    if (miss < least) {
                        least = miss;
                        bestFirst = first;
                        bestSecond = second;
                        bestChange = change;
                    }
                }
                v = speedAfter(v, first);
                x += v;
            }
        }
        return new Drive(Kind.SPOT, bestFirst == 0 ? side : side * bestFirst, bestFirst == 0 ? 0 : FULL,
            start + bestChange, bestSecond == 0 ? side : side * bestSecond, bestSecond == 0 ? 0 : FULL);
    }

    /**
     * TIME-27: what {@link #timed} counts a run as missing by, its draw left out, from the closed sums of the speed
     * rule ({@link #speedAfter}): {@code n} ticks of {@code order} from speed {@code v} and place {@code x}. The same
     * as the run played tick by tick but for rounding.
     */
    static double missOf(double v, double x, int order, int n, double distance, double arrive) {
        double end;
        double gone;
        if (order == 0) {
            double m = Math.abs(v);
            int k = Math.min(n, (int) (m / 2));
            end = Math.copySign(Math.max(0, m - 2.0 * n), v);
            gone = Math.copySign(k * (m - k - 1), v);
        } else {
            double u = v * order;
            double sum = 0;
            int left = n;
            if (u < 0 && left > 0) {
                int k = Math.min(left, (int) (-u / 2));
                sum = k * (u + k + 1);
                u += 2.0 * k;
                left -= k;
                if (u < 0 && left > 0) {
                    u = 1 + u / 2;
                    sum += u;
                    left--;
                }
            }
            if (left > 0) {
                int k = Math.min(left, (int) (FULL - u));
                sum += k * u + k * (k + 1) / 2.0;
                u += k;
                if (left > k) {
                    u = FULL;
                    sum += FULL * (left - k);
                }
            }
            end = u * order;
            gone = sum * order;
        }
        return SPEED_WORTH * Math.abs(end - arrive) + Math.abs(x + gone - distance);
    }

    /**
     * The timed run on its own, for use outside the mover: the orders, one a tick (+1 on along the orbit,
     * -1 back, 0 brake), of the run {@link #timed} chooses.
     *
     * @param along our speed along the orbit now, signed
     * @param run the ticks the run has
     * @param distance the distance along the orbit to cover, in px
     * @param arrive the speed to end at, signed
     * @return the orders, {@code run} of them
     */
    public int[] timedOrders(double along, int run, double distance, double arrive) {
        Drive d = timed(0, 1, along, run, distance, arrive);
        int[] orders = new int[run];
        for (int t = 0; t < run; t++) orders[t] = d.limitAt(t) == 0 ? 0 : d.sideAt(t);
        return orders;
    }

    /** The engine's speed rule along a line: an order of +1, -1 or 0 (brake) from speed {@code v}. */
    static double speedAfter(double v, int order) {
        if (order == 0) return v > 0 ? Math.max(0, v - 2) : Math.min(0, v + 2);
        double mine = v * order;
        if (mine >= 0) return order * Math.min(FULL, mine + 1);
        // Braking first; what is left of the tick after reaching 0 speeds up the other way.
        return order * (mine <= -2 ? mine + 2 : 1 + mine / 2);
    }

    /** The next draw of the run being made, at least 0 and below {@code bound}. */
    int draw(int bound) {
        return (int) (nextDraw() % bound);
    }

    private long nextDraw() {
        stream ^= stream << 13;
        stream ^= stream >>> 7;
        stream ^= stream << 17;
        return stream >>> 11;
    }
}
