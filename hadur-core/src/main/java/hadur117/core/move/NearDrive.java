package hadur117.core.move;

import hadur117.core.model.BotOrders;
import hadur117.core.model.RobotState;
import hadur117.core.model.Wave;
import hadur117.core.physics.Angles;
import hadur117.core.physics.BattleField;
import hadur117.core.physics.DiaUtils;
import hadur117.core.physics.MovementPredictor;
import hadur117.core.physics.Rules;

import java.awt.geom.Point2D;
import java.util.ArrayList;
import java.util.List;

/**
 * RAM-41: the drive inside a short range of a robot that charges us, in place of {@link RamEscape} there.
 *
 * <p>A charger does its damage with the shots it fires from a body's length or two away, each on the tick
 * its gun is cool. So a plan here has two legs that change over on that tick. The first leg sets up the
 * shot: it decides where the charger will stand when it fires, how far off, and how we will be moving when
 * it aims. The second leg dodges the bullet once it is out. Every plan plays the charger forward beside us,
 * chasing the place we are heading for at the engine's own speeds and turn rates, and two robots that
 * touch stop each other.</p>
 *
 * <p>Plans are priced in damage. A bullet in the air, and the shot still to come, cost their damage times
 * the danger crowd's mass on what our body sweeps under them; the coming shot has a wave of its own for
 * each first leg, fired from where the charger will be at the state that leg leaves us in, so a first leg is
 * worth what its best dodge is worth. Each tick in contact costs the engine's collision damage. The place
 * the plan ends in costs the plain chance of a hit from there: a body's width over the room we would have
 * to dodge in, for the shots that follow.</p>
 */
public final class NearDrive {

    /** First-leg headings, evenly spaced from straight away from the charger. */
    static final int FIRST = 8;
    /** Second-leg headings, spaced the same way. */
    static final int SECOND = 8;
    /** No first leg is longer than this many ticks. */
    static final int FIRST_CAP = 16;
    /** Nor a second. */
    static final int SECOND_CAP = 18;
    /** The coming shot is pictured for this many first legs a tick, the likeliest to win: a picture is the dear part. */
    static final int PICTURES = 4;
    /** The wall stick, px: short, since near a charger the way out is often along a wall. */
    private static final double STICK = 120.0;
    /** How many shots like the next one the place a plan ends in stands for. */
    static final double AFTER = 2.0;
    /** Damage of one tick in contact. */
    static final double TOUCH = 0.6;
    /** Two bodies touch when their centres are nearer than this on both axes. */
    private static final double BODY = 36.0;
    private static final double FULL = 8.0;
    /** A scan older than this many ticks says no more than one this old. */
    private static final int OLDEST = 5;

    /** One leg's order: a heading held off the walls on one side, or a stop. */
    static final class Order {
        final double heading;
        final int side;
        final boolean stop;

        Order(double heading, int side, boolean stop) {
            this.heading = heading;
            this.side = side;
            this.stop = stop;
        }
    }

    /** The two robots along a plan, tick by tick; the charger's place at the last state. */
    static final class Run {
        final List<RobotState> ours = new ArrayList<>(24);
        double ex;
        double ey;
        /** The charger's direction of travel and speed along it, negative when it backs. */
        double eh;
        double ev;
        int touching;

        Run() {
        }

        /** A run going on from the end of {@code from}: only its last state is carried. */
        Run(Run from) {
            ours.add(from.last());
            ex = from.ex;
            ey = from.ey;
            eh = from.eh;
            ev = from.ev;
        }

        RobotState last() {
            return ours.get(ours.size() - 1);
        }
    }

    /** A driven plan and the part of its price that needs no crowd. */
    private static final class Plan {
        final Order first;
        final Order second;
        final Run one;
        final Run two;
        final Wave shot;
        final double touch;
        final double open;

        Plan(Order first, Order second, Run one, Run two, Wave shot, double touch, double open) {
            this.first = first;
            this.second = second;
            this.one = one;
            this.two = two;
            this.shot = shot;
            this.touch = touch;
            this.open = open;
        }
    }

    private final BattleField field;
    private final MovementPredictor predictor;
    private Order keptFirst;
    private Order keptSecond;
    private long keptChange = Long.MIN_VALUE;
    private long keptTick = Long.MIN_VALUE;
    private double lastPrice = Double.NaN;
    /** The charger's state while a tick of it is played. */
    private final double[] charger = new double[6];

    /**
     * @param field the field
     * @param predictor the engine's movement rules
     */
    public NearDrive(BattleField field, MovementPredictor predictor) {
        this.field = field;
        this.predictor = predictor;
    }

    /** A new round: no plan is carried over. */
    public void reset() {
        keptFirst = null;
        keptSecond = null;
        keptChange = Long.MIN_VALUE;
        keptTick = Long.MIN_VALUE;
        lastPrice = Double.NaN;
    }

    /** What the last plan driven was priced at, in damage; NaN before one. */
    public double lastPrice() {
        return lastPrice;
    }

    /**
     * Writes this tick's drive.
     *
     * @param orders the orders to write into
     * @param me our state
     * @param ctrl the waves and the danger crowd
     * @param enemy the charger's state
     * @param ready ticks until its gun is cool, 0 when it is
     * @param power the power its next shot is taken to have
     * @return false, with nothing written, when there is no crowd to price with
     */
    public boolean move(BotOrders.Builder orders, RobotState me, MoveController ctrl, RobotState enemy, int ready,
                        double power) {
        if (ctrl.crowd() == null) return false;
        List<Wave> air = ctrl.wavesInAir(me);
        int lead = Math.min(FIRST_CAP, Math.max(0, ready));
        // A gun that is hot past the longest first leg fires after the plan: only what is in the air is dodged.
        boolean due = ready <= FIRST_CAP;
        boolean fresh = keptTick != me.time - 1;
        Order heldFirst = fresh ? null : me.time < keptChange ? keptFirst : keptSecond;
        Order heldSecond = fresh || me.time >= keptChange ? null : keptSecond;

        Run start = new Run();
        start.ours.add(me);
        place(start, enemy, me.time - enemy.time);

        double least = Double.POSITIVE_INFINITY;
        Order bestFirst = null;
        Order bestSecond = null;
        double damage = Rules.getBulletDamage(power);
        // With the gun cool already the shot leaves from here whatever we do: one empty first leg.
        List<Order> firsts = lead == 0 ? new ArrayList<>(java.util.Collections.singletonList((Order) null))
            : orders(me.location, start.ex, start.ey, FIRST, heldFirst);
        // Every plan is driven first and priced on what costs nothing to ask: contact and the place it ends in. The
        // crowd is then asked plan by plan, cheapest first, and never once what is left cannot win.
        List<Plan> plans = new ArrayList<>(firsts.size() * (SECOND + 2));
        List<Wave> shots = new ArrayList<>(PICTURES);
        for (Order first : firsts) {
            Run one = new Run(start);
            for (int t = 0; t < lead; t++) step(one, first);
            Wave shot = !due ? null : ctrl.shotAhead(one.last(), new Point2D.Double(one.ex, one.ey), power);
            RobotState turn = one.last();
            for (Order second : orders(turn.location, one.ex, one.ey, SECOND, lead == 0 ? heldFirst : heldSecond)) {
                Run two = new Run(one);
                for (int t = 0; t < SECOND_CAP
                    && (shot == null || shot.checkWavePosition(two.last()) != Wave.WavePosition.GONE); t++) {
                    step(two, second);
                }
                plans.add(new Plan(first == null ? second : first, second, one, two, shot,
                    TOUCH * (one.touching + two.touching), AFTER * damage * openChance(two, power)));
            }
        }
        // Last tick's plan, when there is one, is most often the best again: priced first, it spares most of the others.
        Plan held = heldFirst != null && (lead == 0 || heldSecond != null) ? plans.get(0) : null;
        plans.sort(java.util.Comparator.comparingDouble(p -> p.touch + p.open));
        if (held != null) plans.add(0, held);
        for (int i = 0; i < plans.size(); i++) {
            Plan plan = plans.get(i);
            if (i > 0 && plan == held) continue;
            // In the open field the chance of a hit is the least it can be, and it is quick to work out.
            if (plan.touch + plan.open >= least) break;
            double price = plan.touch + AFTER * damage * chance(plan.two, power);
            for (Wave w : air) {
                if (price >= least) break;
                price += Rules.getBulletDamage(w.bulletPower()) * mass(ctrl.crowd(), w, plan.one.ours, plan.two.ours);
            }
            if (price >= least) continue;
            if (plan.shot != null) {
                if (!shots.contains(plan.shot)) {
                    if (shots.size() >= PICTURES) continue;
                    shots.add(plan.shot);
                    ctrl.readAhead(plan.shot, plan.one.ours, air);
                }
                price += damage * mass(ctrl.crowd(), plan.shot, plan.two.ours, null);
            }
            if (price < least) {
                least = price;
                bestFirst = plan.first;
                bestSecond = plan.second;
            }
        }
        for (Wave shot : shots) ctrl.crowd().forget(shot);
        if (bestFirst == null) return false;
        keptFirst = bestFirst;
        keptSecond = bestSecond;
        keptChange = me.time + lead;
        keptTick = me.time;
        lastPrice = least;
        ctrl.publishPlan(List.of());
        orders.maxVelocity(bestFirst.stop ? 0 : FULL);
        DiaUtils.setBackAsFront(orders, me.heading, going(me, bestFirst));
        return true;
    }

    /**
     * Puts the charger where it is now: a scan can be missed close in, and it has then driven on the way it was going.
     *
     * @param run the run to start
     * @param enemy its state at the last scan
     * @param age how many ticks ago that was
     */
    void place(Run run, RobotState enemy, long age) {
        charger[0] = enemy.location.x;
        charger[1] = enemy.location.y;
        charger[2] = enemy.heading;
        charger[3] = enemy.velocity;
        double way = enemy.velocity < 0 ? enemy.heading + Math.PI : enemy.heading;
        for (long t = 0; t < Math.min(age, OLDEST); t++) {
            predictor.nextLocation(charger, Math.abs(enemy.velocity), way, false);
        }
        run.ex = charger[0];
        run.ey = charger[1];
        run.eh = charger[2];
        run.ev = charger[3];
    }

    /** The orders offered from a place: last tick's first, so that it wins a tie, then the headings, then a stop. */
    List<Order> orders(Point2D.Double at, double ex, double ey, int count, Order held) {
        List<Order> out = new ArrayList<>(count + 2);
        if (held != null) out.add(held);
        double away = Math.atan2(at.x - ex, at.y - ey);
        for (int i = 0; i < count; i++) {
            double heading = away + 2 * Math.PI * i / count;
            out.add(new Order(heading, easySide(at, heading), false));
        }
        out.add(new Order(away, 1, true));
        return out;
    }

    /** The side the walls turn a heading least on, looked at from a few ticks along it. */
    private int easySide(Point2D.Double at, double heading) {
        Point2D.Double on = field.translateToField(DiaUtils.project(at, heading, 40));
        double one = Math.abs(Angles.normalRelativeAngle(field.wallSmoothing(on, heading, 1, STICK) - heading));
        double other = Math.abs(Angles.normalRelativeAngle(field.wallSmoothing(on, heading, -1, STICK) - heading));
        return one <= other ? 1 : -1;
    }

    private double going(RobotState at, Order o) {
        return o.stop ? o.heading : field.wallSmoothing(at.location, o.heading, o.side, STICK);
    }

    /** The arctangent of a number from 0 to 1, within 0.0003 rad: a plan asks for thousands a tick. */
    static double arc(double x) {
        return x * (Math.PI / 4 + (1 - x) * (0.2447 + 0.0663 * x));
    }

    /** The bearing of (dx, dy), 0 north and clockwise, by {@link #arc}. */
    static double bearing(double dx, double dy) {
        double ax = Math.abs(dx);
        double ay = Math.abs(dy);
        if (ax + ay == 0) return 0;
        double a = ax <= ay ? arc(ax / ay) : Math.PI / 2 - arc(ay / ax);
        if (dy < 0) a = Math.PI - a;
        return dx < 0 ? -a : a;
    }

    /** One tick of both robots. */
    void step(Run run, Order order) {
        RobotState from = run.last();
        RobotState to = predictor.nextLocation(from, order.stop ? 0 : FULL, going(from, order), false);
        double gap = Math.hypot(from.location.x - run.ex, from.location.y - run.ey);
        // It steers for where we will be by the time it has covered the gap, by the way we move now.
        double reach = gap / FULL;
        double aimX = to.location.x + Math.sin(to.heading) * to.velocity * reach;
        double aimY = to.location.y + Math.cos(to.heading) * to.velocity * reach;
        double want = Angles.normalRelativeAngle(bearing(aimX - run.ex, aimY - run.ey) - run.eh);
        // The engine's own tick, walls included: it turns the short way round, backing where that is nearer.
        charger[0] = run.ex;
        charger[1] = run.ey;
        charger[2] = run.eh;
        charger[3] = run.ev;
        predictor.nextLocation(charger, FULL, run.eh + want, false);
        double ex = charger[0];
        double ey = charger[1];
        run.eh = charger[2];
        run.ev = charger[3];
        if (Math.abs(to.location.x - ex) < BODY && Math.abs(to.location.y - ey) < BODY) {
            // They meet: whoever was driving into the other stays where it was, stopped.
            run.touching++;
            boolean weClose = to.location.distance(run.ex, run.ey) < gap;
            boolean itCloses = Math.hypot(from.location.x - ex, from.location.y - ey) < gap;
            if (weClose) {
                to = RobotState.newBuilder().setLocation(from.location).setHeading(to.heading).setVelocity(0)
                    .setTime(to.time).build();
            }
            if (itCloses) {
                ex = run.ex;
                ey = run.ey;
                run.ev = 0;
            }
        }
        run.ex = ex;
        run.ey = ey;
        run.ours.add(to);
    }

    /** The plain chance of a hit from where the plan ends: a body's width over the angles we could still reach. */
    double chance(Run end, double power) {
        double room = PlanFactor.room(new Point2D.Double(end.ex, end.ey), end.last().location,
            Rules.getBulletSpeed(power), field);
        return Math.min(1.0, openChance(end, power) / room);
    }

    /** The same with no wall near: never more than {@link #chance}. */
    private static double openChance(Run end, double power) {
        double gap = end.last().location.distance(end.ex, end.ey);
        return Math.min(1.0, arc(18.0 / Math.max(18.0, gap)) / Math.asin(8.0 / Rules.getBulletSpeed(power)));
    }

    /**
     * The crowd's mass on the angles the body sweeps while the wave's front is on it, over one leg or two. A wave
     * still short of the body at the plan's end is met where the plan ends: running from a bullet does not lose it.
     */
    static double mass(DangerCrowd crowd, Wave w, List<RobotState> one, List<RobotState> two) {
        List<RobotState> under = new ArrayList<>(8);
        for (RobotState s : one) {
            if (w.checkWavePosition(s).isBreaking()) under.add(s);
        }
        if (two != null) {
            for (RobotState s : two) {
                if (s != one.get(one.size() - 1) && w.checkWavePosition(s).isBreaking()) under.add(s);
            }
        }
        if (under.isEmpty()) {
            RobotState end = two != null ? two.get(two.size() - 1) : one.get(one.size() - 1);
            if (w.checkWavePosition(end) != Wave.WavePosition.MIDAIR) return 0;
            double at = DiaUtils.absoluteBearing(w.sourceLocation, end.location);
            double half = Math.atan(18.0 / Math.max(18.0, w.sourceLocation.distance(end.location)));
            return crowd.window(w, at - half, at + half);
        }
        Wave.Intersection swept = w.preciseIntersection(under);
        return swept == null ? 0 : crowd.window(w, swept.angle - swept.bandwidth, swept.angle + swept.bandwidth);
    }
}
