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
 * <p>The draws come from a fixed sequence that can be seeded, so a choice can be repeated. Credit for
 * ideas: BeepBoop by Kevin Clark (https://robowiki.net/wiki/BeepBoop), as the README credits; the code
 * is ours.</p>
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
    /** The longest leg simulated, in ticks. */
    private static final int LEG_CAP = 110;
    /** Half a body, in px. */
    private static final double HALF_BODY = 18.0;
    /** The longest timed run a spot drive is made for, in ticks. */
    private static final int RUN_CAP = 50;
    /** How much a missed arrival speed counts against a missed distance, px for each px a tick. */
    private static final double SPEED_WORTH = 3.0;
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
    private final Wave[] keptWaves = new Wave[2];
    private int heldSide = 1;
    private Kind lastKind = Kind.ON;
    private double lastPrice;
    private int priced;
    private long stillTicks;
    private long ticks;
    private final long[] kindTicks = new long[Kind.values().length];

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
        heldSide = 1;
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

    /** Where the first leg driven last tick came from. */
    public Kind lastKind() {
        return lastKind;
    }

    /** The price of the path driven last tick. */
    public double lastPrice() {
        return lastPrice;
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

    /** Where the enemy will be on the coming ticks if it brakes on its heading. */
    private void foresee(RobotState enemy) {
        enemyPath.clear();
        Point2D.Double at = enemy.location;
        double speed = enemy.velocity;
        enemyPath.add(at);
        while (Math.abs(speed) > 0 && enemyPath.size() < 6) {
            speed = speed > 0 ? Math.max(0, speed - 2) : Math.min(0, speed + 2);
            at = field.translateToField(DiaUtils.project(at, enemy.heading, speed));
            enemyPath.add(at);
        }
    }

    private Point2D.Double enemyAt(long time) {
        int i = (int) Math.max(0, Math.min(enemyPath.size() - 1, time - now.time));
        return enemyPath.get(i);
    }

    /** With no wave in the air: short legs priced on the place they end in alone. */
    private Drive idle() {
        Drive keptHere = kept[0] != null && keptWaves[0] == null ? kept[0] : null;
        List<Drive> options = offers(now, heldSide, null, keptHere, null);
        Drive best = options.get(0);
        double least = Double.POSITIVE_INFINITY;
        for (Drive d : options) {
            RobotState at = now;
            for (int t = 0; t < IDLE_TICKS; t++) at = step(at, d);
            double price = FLOOR * PlanFactor.factor(now.location, at.location, enemyPath.get(0), factorSpeed, field);
            priced++;
            if (price < least) {
                least = price;
                best = d;
            }
        }
        kept[0] = best;
        kept[1] = null;
        keptWaves[0] = null;
        keptWaves[1] = null;
        lastPrice = least;
        ctrl.publishPlan(List.of());
        return best;
    }

    /** The drives offered from {@code from}: kept first, then on, back, brake, and the two runs to a place; none twice. */
    private List<Drive> offers(RobotState from, int side, Wave wave, Drive keptHere, List<RobotState> scratch) {
        List<Drive> out = new ArrayList<>(6);
        if (keptHere != null) out.add(keptHere.as(Kind.KEPT));
        add(out, new Drive(Kind.ON, side, FULL), from.time);
        add(out, new Drive(Kind.BACK, -side, FULL), from.time);
        add(out, new Drive(Kind.BRAKE, side, 0), from.time);
        if (spots && wave != null) {
            add(out, spot(from, side, wave), from.time);
            add(out, spot(from, -side, wave), from.time);
        }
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
        Wave first = waves.get(0);
        // The kept plan moves up when the wave its first leg ran to has gone.
        if (keptWaves[0] != first) {
            kept[0] = keptWaves[1] == first ? kept[1] : null;
            keptWaves[0] = kept[0] == null ? null : first;
            kept[1] = null;
            keptWaves[1] = null;
        }
        List<RobotState> path = new ArrayList<>(128);
        Drive best = null;
        Drive bestSecond = null;
        Wave bestSecondWave = null;
        double least = Double.POSITIVE_INFINITY;
        List<PlanInterval> bestPlan = List.of();
        Drive keptFirst = kept[0] != null && keptWaves[0] == first ? kept[0] : null;
        for (Drive d : offers(now, heldSide, first, keptFirst, null)) {
            path.clear();
            RobotState end = runLeg(now, d, first, path);
            int legOne = path.size();
            double factor = PlanFactor.factor(now.location, end.location, enemyPath.get(0), factorSpeed, field);
            int side = d.sideAt(Math.max(now.time, end.time - 1));
            Wave next = nextWave(waves, end);
            if (next == null) {
                double price = (FLOOR + waveSum(path, waves, end, side)) * factor;
                if (price < least) {
                    least = price;
                    best = d;
                    bestSecond = null;
                    bestSecondWave = null;
                    bestPlan = plan(path, waves);
                }
                continue;
            }
            Drive keptSecond = d.kind == Kind.KEPT && kept[1] != null && keptWaves[1] == next ? kept[1] : null;
            for (Drive s : offers(end, side, next, keptSecond, null)) {
                while (path.size() > legOne) path.remove(path.size() - 1);
                RobotState last = runLeg(end, s, next, path);
                double price = (FLOOR + waveSum(path, waves, last, s.sideAt(Math.max(end.time, last.time - 1)))) * factor;
                if (price < least) {
                    least = price;
                    best = d;
                    bestSecond = s;
                    bestSecondWave = next;
                    bestPlan = plan(path, waves);
                }
            }
        }
        kept[0] = best;
        keptWaves[0] = first;
        kept[1] = bestSecond;
        keptWaves[1] = bestSecondWave;
        lastPrice = least;
        ctrl.publishPlan(bestPlan);
        return best;
    }

    /** The wave a leg starting at {@code from} runs to: the soonest after the first that has not yet passed all of the body there. */
    private static Wave nextWave(List<Wave> waves, RobotState from) {
        for (int i = 1; i < waves.size(); i++) {
            Wave w = waves.get(i);
            if (w.checkWavePosition(from) != Wave.WavePosition.GONE) return w;
        }
        return null;
    }

    /**
     * Runs {@code drive} from {@code from} until {@code wave} has passed all of the body, adding every
     * state driven through to {@code path} ({@code from} itself only when the path is empty).
     *
     * @return the state the leg ends in, which the next leg starts from
     */
    private RobotState runLeg(RobotState from, Drive drive, Wave wave, List<RobotState> path) {
        RobotState at = from;
        if (path.isEmpty()) path.add(at);
        for (int t = 0; t < LEG_CAP; t++) {
            if (wave.checkWavePosition(at) == Wave.WavePosition.GONE) break;
            at = step(at, drive);
            path.add(at);
        }
        return at;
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
        shape = on ? new OrbitShape(field) : null;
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

    /** Every wave's weighed mass on what the path's body sweeps under it; a third wave the path does not meet, roughly. */
    private double waveSum(List<RobotState> path, List<Wave> waves, RobotState end, int side) {
        priced++;
        double sum = 0;
        int met = 0;
        List<RobotState> under = new ArrayList<>(8);
        for (int i = 0; i < waves.size(); i++) {
            Wave w = waves.get(i);
            Wave.Intersection swept = swept(w, path, under);
            if (swept != null) {
                met++;
                sum += weight(w) * ctrl.getDangerScore(w, swept, Math.min(i, MoveController.PASSING_SLOT));
            } else if (met >= 2 && w.firingWave) {
                sum += THIRD * weight(w) * roughly(w, end, side);
                break;
            }
        }
        return sum;
    }

    /** The firing angles of {@code w} the path's body is in while its front is on the body, or null if they never meet. */
    private static Wave.Intersection swept(Wave w, List<RobotState> path, List<RobotState> under) {
        under.clear();
        for (RobotState st : path) {
            if (w.checkWavePosition(st).isBreaking()) under.add(st);
        }
        return under.isEmpty() ? null : w.preciseIntersection(under);
    }

    /** The cheapest body-wide place on {@code w} between where the two orbits from {@code end} would meet it. */
    private double roughly(Wave w, RobotState end, int side) {
        double a = reach(w, end, new Drive(Kind.ON, side, FULL));
        double b = a + Angles.normalRelativeAngle(reach(w, end, new Drive(Kind.BACK, -side, FULL)) - a);
        double least = Double.POSITIVE_INFINITY;
        double half = Math.atan(HALF_BODY / Math.max(HALF_BODY, end.location.distance(w.sourceLocation)));
        for (int k = 0; k < THIRD_PLACES; k++) {
            double angle = a + (b - a) * k / (THIRD_PLACES - 1);
            least = Math.min(least, ctrl.getDangerScore(w, new Wave.Intersection(angle, half), MoveController.PASSING_SLOT));
        }
        return least;
    }

    /** The bearing from the wave's source of where {@code drive} from {@code from} stands when the wave reaches it. */
    private double reach(Wave w, RobotState from, Drive drive) {
        RobotState at = from;
        for (int t = 0; t < LEG_CAP && w.checkWavePosition(at) == Wave.WavePosition.MIDAIR; t++) at = step(at, drive);
        return DiaUtils.absoluteBearing(w.sourceLocation, at.location);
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
    private List<PlanInterval> plan(List<RobotState> path, List<Wave> waves) {
        List<PlanInterval> out = new ArrayList<>(2);
        List<RobotState> under = new ArrayList<>(8);
        for (int i = 0; i < waves.size() && out.size() < 2; i++) {
            Wave w = waves.get(i);
            Wave.Intersection stretch = swept(w, path, under);
            if (stretch == null) continue;
            double mass = ctrl.getDangerScore(w, stretch, Math.min(i, MoveController.PASSING_SLOT));
            out.add(PlanInterval.of(w, stretch, ctrl.normalizedEnemyHitRate() + mass));
        }
        return out;
    }

    /**
     * A run along {@code side}'s orbit from {@code from} to the place on it where a body is cheapest under
     * {@code wave}, timed to be there as the wave passes: stopped (half the draws), at full speed, or
     * coming back at full speed (a quarter each). The run is one drive, or one changed for another once.
     */
    private Drive spot(RobotState from, int side, Wave wave) {
        Drive orbit = new Drive(Kind.ON, side, FULL);
        RobotState at = from;
        double gone = 0;
        double bestGone = 0;
        RobotState bestAt = null;
        double least = Double.POSITIVE_INFINITY;
        for (int t = 0; t < LEG_CAP && wave.checkWavePosition(at) != Wave.WavePosition.GONE; t++) {
            double distance = Math.max(HALF_BODY, at.location.distance(wave.sourceLocation));
            double mass = ctrl.getDangerScore(wave, new Wave.Intersection(
                DiaUtils.absoluteBearing(wave.sourceLocation, at.location), Math.atan(HALF_BODY / distance)), 0);
            if (mass < least) {
                least = mass;
                bestAt = at;
                bestGone = gone;
            }
            at = step(at, orbit);
            gone += Math.abs(at.velocity);
        }
        if (bestAt == null) return null;
        // The ticks from the leg's start until the wave has passed a body at that place, less one.
        int run = (int) Math.ceil((bestAt.location.distance(wave.sourceLocation) + HALF_BODY * Math.sqrt(2)
            - wave.distanceTraveled(from.time)) / wave.bulletSpeed()) - 1;
        if (run < 1 || run > RUN_CAP) return null;
        int way = draw(4);
        double arrive = way < 2 ? 0 : way == 2 ? FULL : -FULL;
        // Our speed along this orbit: forward if we are already going its way.
        double going = Math.cos(Angles.normalRelativeAngle(from.heading - heading(from, side))) * from.velocity;
        return timed(from.time, side, going, run, bestGone, arrive);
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
                    double v2 = v;
                    double x2 = x;
                    for (int t = change; t < run; t++) {
                        v2 = speedAfter(v2, second);
                        x2 += v2;
                    }
                    double miss = SPEED_WORTH * Math.abs(v2 - arrive) + Math.abs(x2 - distance) + 1e-3 * draw(1000);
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

    /** The next draw, at least 0 and below {@code bound}. */
    private int draw(int bound) {
        seed ^= seed << 13;
        seed ^= seed >>> 7;
        seed ^= seed << 17;
        return (int) ((seed >>> 11) % bound);
    }
}
