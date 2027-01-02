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
        final Track ours = new Track();
        /** Our last state while a tick of it is played. */
        private final double[] us = new double[6];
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
            goOn(from);
        }

        void goOn(Run from) {
            ours.clear().add(from.ours, from.ours.n - 1);
            ex = from.ex;
            ey = from.ey;
            eh = from.eh;
            ev = from.ev;
            touching = 0;
        }

        void start(RobotState me) {
            ours.clear().add(me.location.x, me.location.y, me.heading, me.velocity, me.time);
            touching = 0;
        }

        /** Our state {@code i} ticks along. */
        RobotState at(int i) {
            return RobotState.newBuilder().setLocation(new Point2D.Double(ours.x[i], ours.y[i]))
                .setHeading(ours.heading[i]).setVelocity(ours.velocity[i]).setTime(ours.time[i]).build();
        }

        RobotState last() {
            return at(ours.n - 1);
        }

        /** Our states as a list. */
        List<RobotState> states() {
            List<RobotState> out = new ArrayList<>(ours.n);
            for (int i = 0; i < ours.n; i++) out.add(at(i));
            return out;
        }

        /** How far apart the two are at the end. */
        double gap() {
            return Point2D.distance(ours.x[ours.n - 1], ours.y[ours.n - 1], ex, ey);
        }
    }

    /** A first leg driven, the shot fired at its end, and what each wave in the air does over it, worked out when first asked. */
    private static final class Opening {
        final Order order;
        final Run run;
        final Wave shot;
        final Swept[] under;

        Opening(Order order, Run run, Wave shot, int waves) {
            this.order = order;
            this.run = run;
            this.shot = shot;
            this.under = new Swept[waves];
        }
    }

    /** The firing angles that hit us under one wave, over the states looked at so far. */
    static final class Swept {
        final Wave.HitAngles angles = new Wave.HitAngles();
        /** Whether the wave's front was on us in any of them. */
        boolean any;

        void from(Swept o) {
            angles.from(o.angles);
            any = o.any;
        }

        /** Adds states {@code from} and on. */
        void add(Wave w, Track t, int from) {
            for (int i = from; i < t.n; i++) {
                if (!w.checkWavePosition(t.x[i], t.y[i], t.time[i], false, null).isBreaking()) continue;
                w.cross(angles, t.x[i], t.y[i], t.time[i]);
                any = true;
            }
        }
    }

    /** A driven plan and the part of its price that needs no crowd. */
    private static final class Plan {
        final Opening opening;
        final Order first;
        final Order second;
        final Run two;
        final double touch;
        /** The chance of a hit where it ends, were no wall near, and its cost. */
        final double openChance;
        final double open;
        final double least;

        Plan(Opening opening, Order second, Run two, double touch, double openChance, double open) {
            this.opening = opening;
            this.first = opening.order == null ? second : opening.order;
            this.second = second;
            this.two = two;
            this.touch = touch;
            this.openChance = openChance;
            this.open = open;
            this.least = touch + open;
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
    private final Point2D.Double from = new Point2D.Double();
    private final Swept swept = new Swept();
    /** Runs of the last ticks, filled again. */
    private final List<Run> runs = new ArrayList<>();
    private int used;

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

        used = 0;
        Run start = run();
        start.start(me);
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
        double sine = Math.asin(8.0 / Rules.getBulletSpeed(power));
        for (Order first : firsts) {
            Run one = run();
            one.goOn(start);
            for (int t = 0; t < lead; t++) step(one, first);
            RobotState turn = one.last();
            Wave shot = !due ? null : ctrl.shotAhead(turn, new Point2D.Double(one.ex, one.ey), power);
            Opening opening = new Opening(first, one, shot, air.size());
            for (Order second : orders(turn.location, one.ex, one.ey, SECOND, lead == 0 ? heldFirst : heldSecond)) {
                Run two = run();
                two.goOn(one);
                Track way = two.ours;
                for (int t = 0; t < SECOND_CAP && (shot == null || shot.checkWavePosition(way.x[way.n - 1], way.y[way.n - 1],
                    way.time[way.n - 1], false, null) != Wave.WavePosition.GONE); t++) {
                    step(two, second);
                }
                double chance = openChance(two.gap(), sine);
                plans.add(new Plan(opening, second, two, TOUCH * (one.touching + two.touching), chance,
                    AFTER * damage * chance));
            }
        }
        // Last tick's plan, when there is one, is most often the best again: priced first, it spares most of the others.
        Plan held = heldFirst != null && (lead == 0 || heldSecond != null) ? plans.get(0) : null;
        plans.sort(java.util.Comparator.comparingDouble(p -> p.least));
        if (held != null) plans.add(0, held);
        for (int i = 0; i < plans.size(); i++) {
            Plan plan = plans.get(i);
            if (i > 0 && plan == held) continue;
            // In the open field the chance of a hit is the least it can be, and it is quick to work out.
            if (plan.least >= least) break;
            double price = plan.touch + AFTER * damage * chance(plan.two, plan.openChance, power);
            Opening opening = plan.opening;
            for (int k = 0; k < air.size(); k++) {
                if (price >= least) break;
                Wave w = air.get(k);
                if (opening.under[k] == null) {
                    opening.under[k] = new Swept();
                    opening.under[k].add(w, opening.run.ours, 0);
                }
                swept.from(opening.under[k]);
                // The second leg's first state is the first leg's last.
                swept.add(w, plan.two.ours, 1);
                price += Rules.getBulletDamage(w.bulletPower()) * mass(ctrl.crowd(), ctrl.chargerAims(), w, swept, plan.two.ours);
            }
            if (price >= least) continue;
            Wave shot = opening.shot;
            if (shot != null) {
                if (!shots.contains(shot)) {
                    if (shots.size() >= PICTURES) continue;
                    shots.add(shot);
                    ctrl.readAhead(shot, opening.run.states(), air);
                }
                price += damage * mass(ctrl.crowd(), ctrl.chargerAims(), shot, plan.two.ours);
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
        DiaUtils.setBackAsFront(orders, me.heading, going(me.location, bestFirst));
        return true;
    }

    /** The next kept run, to be filled afresh. */
    private Run run() {
        if (used == runs.size()) runs.add(new Run());
        return runs.get(used++);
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

    private double going(Point2D.Double at, Order o) {
        return o.stop ? o.heading : field.wallSmoothing(at, o.heading, o.side, STICK);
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
        Track ours = run.ours;
        int now = ours.n - 1;
        from.x = ours.x[now];
        from.y = ours.y[now];
        double[] us = run.us;
        us[0] = from.x;
        us[1] = from.y;
        us[2] = ours.heading[now];
        us[3] = ours.velocity[now];
        predictor.nextLocation(us, order.stop ? 0 : FULL, going(from, order), false);
        double gap = Math.hypot(from.x - run.ex, from.y - run.ey);
        // It steers for where we will be by the time it has covered the gap, by the way we move now.
        double reach = gap / FULL;
        double aimX = us[0] + Math.sin(us[2]) * us[3] * reach;
        double aimY = us[1] + Math.cos(us[2]) * us[3] * reach;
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
        if (Math.abs(us[0] - ex) < BODY && Math.abs(us[1] - ey) < BODY) {
            // They meet: whoever was driving into the other stays where it was, stopped.
            run.touching++;
            boolean weClose = Point2D.distance(us[0], us[1], run.ex, run.ey) < gap;
            boolean itCloses = Math.hypot(from.x - ex, from.y - ey) < gap;
            if (weClose) {
                us[0] = from.x;
                us[1] = from.y;
                us[3] = 0;
            }
            if (itCloses) {
                ex = run.ex;
                ey = run.ey;
                run.ev = 0;
            }
        }
        run.ex = ex;
        run.ey = ey;
        ours.add(us[0], us[1], us[2], us[3], ours.time[now] + 1);
    }

    /** The plain chance of a hit from where the plan ends: a body's width over the angles we could still reach. */
    double chance(Run end, double power) {
        return chance(end, openChance(end.gap(), Math.asin(8.0 / Rules.getBulletSpeed(power))), power);
    }

    private double chance(Run end, double open, double power) {
        int last = end.ours.n - 1;
        double room = PlanFactor.room(end.ex, end.ey, end.ours.x[last], end.ours.y[last], Rules.getBulletSpeed(power), field);
        return Math.min(1.0, open / room);
    }

    /** The same with no wall near, {@code gap} px off with {@code sine} the widest escape there: never more than {@link #chance}. */
    private static double openChance(double gap, double sine) {
        return Math.min(1.0, arc(18.0 / Math.max(18.0, gap)) / sine);
    }

    /** {@link #mass(DangerCrowd, ChargerAims, Wave, Swept, Track)} over one leg. */
    static double mass(DangerCrowd crowd, Wave w, Track way) {
        return mass(crowd, null, w, way);
    }

    private static double mass(DangerCrowd crowd, ChargerAims aims, Wave w, Track way) {
        Swept swept = new Swept();
        swept.add(w, way, 0);
        return mass(crowd, aims, w, swept, way);
    }

    /**
     * The crowd's mass on the angles the body sweeps while the wave's front is on it. A wave still short of the body
     * at the plan's end is met where the plan ends: running from a bullet does not lose it.
     *
     * @param swept what the wave sweeps over the whole plan
     * @param way the plan's last leg
     */
    private static double mass(DangerCrowd crowd, ChargerAims aims, Wave w, Swept swept, Track way) {
        if (!swept.any) {
            double x = way.x[way.n - 1];
            double y = way.y[way.n - 1];
            if (w.checkWavePosition(x, y, way.time[way.n - 1], false, null) != Wave.WavePosition.MIDAIR) return 0;
            double at = Math.atan2(x - w.sourceLocation.x, y - w.sourceLocation.y);
            double half = Math.atan(18.0 / Math.max(18.0, w.sourceLocation.distance(x, y)));
            return window(crowd, aims, w, at - half, at + half);
        }
        Wave.Intersection span = swept.angles.span();
        return span == null ? 0 : window(crowd, aims, w, span.angle - span.bandwidth, span.angle + span.bandwidth);
    }

    /** RAM-42: a close shot is read by the plain aims it was seen to use, any other by the crowd. */
    private static double window(DangerCrowd crowd, ChargerAims aims, Wave w, double low, double high) {
        double mass = crowd.window(w, low, high);
        return aims == null || !ChargerAims.close(w) ? mass : aims.mass(w, low, high, mass);
    }
}
