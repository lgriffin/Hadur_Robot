package hadur117.core.move;

import hadur117.core.model.BotOrders;
import hadur117.core.model.RobotState;
import hadur117.core.physics.Angles;
import hadur117.core.physics.BattleField;
import hadur117.core.physics.DiaUtils;
import hadur117.core.physics.MovementPredictor;
import hadur117.core.physics.Rules;

import java.awt.geom.Point2D;

/**
 * RAM-2: keeping a charging rammer at arm's length.
 *
 * <p>A rammer drives straight at us and, at point-blank range, fires full power shots it
 * rarely misses (the RoboRumble's rammers mostly fire only inside 100 px). Neither the surf
 * (those shots leave no room to dodge) nor the plain orbit (it holds a distance, it does not
 * run) keeps it out, so while {@code policy.RammerPolicy} says one is charging, the movement
 * is this instead: the heading that keeps it furthest away over the next
 * {@link #HORIZON} ticks.</p>
 *
 * <p>Each candidate is one of {@link #HEADINGS} absolute headings, wall-smoothed every tick
 * on either side (so a candidate that meets a wall slides along it rather than stopping),
 * and is played forward with the engine's own movement rules. The rammer is played forward
 * alongside as pure pursuit: it accelerates to full speed and turns, at the engine's turn
 * rate, toward where we will be. The candidate scored best is the one whose closest approach
 * over the horizon is furthest; ties go to the larger mean distance, then to the candidate
 * closest to the last choice, so the heading does not flicker between equals.</p>
 *
 * <p>Deterministic and cheap: at most {@value #HEADINGS} x 2 candidates of
 * {@value #HORIZON} ticks each, run only while a rammer is charging. A candidate stops being
 * played once it comes closer than the best so far already has, and the second orientation
 * is skipped when no wall bent the first, since it would drive the same path.</p>
 */
public final class RamEscape {

    /** Absolute headings tried, evenly spaced. */
    static final int HEADINGS = 24;
    /** Ticks each candidate is played forward. */
    static final int HORIZON = 20;
    /** RAM-22: the start headings the arcs are tried from, evenly spaced. */
    static final int ARC_HEADINGS = 12;
    /** The wall-smoothing stick, in px: the same as the surf's. */
    private static final double WALL_STICK = 160.0;
    /** Closest approaches within this many px of each other count as equal. */
    private static final double TIE = 4.0;

    private final BattleField battleField;
    private final MovementPredictor predictor;
    /** The heading chosen last tick, NaN when there is none. */
    private double lastHeading = Double.NaN;
    /** RAM-5: a candidate path loses this many px of closest approach for each aim one of the rammer's shots would hit it with. */
    static final double HIT_COST = 60.0;
    /** RAM-5: a bullet within this many px of our centre on both axes counts as a hit (half a robot, plus slack). */
    static final double HIT_BOX = 22.0;
    /** RAM-5: ticks a candidate is played for the shots: a shot chasing a fleeing robot takes long to reach it. */
    static final int SHOT_HORIZON = 45;
    /** RAM-5: the most shots in flight kept. */
    static final int MAX_SHOTS = 4;
    /** RAM-5: the rammer's shots in flight, each {fire tick, x, y, speed, head-on angle, linear angle}. */
    private final java.util.ArrayDeque<double[]> shots = new java.util.ArrayDeque<>();
    /** RAM-5: whether the escape scores paths against the shots in flight. */
    private boolean dodge;
    /**
     * TIME-14: the shots in flight as an array for this tick's {@link #choose}, which reads them about two thousand
     * times a tick; {@link #shotCount} of them are live. Filled once a tick, so the deque is not walked per step.
     */
    private final double[][] shotArray = new double[MAX_SHOTS][];
    /** TIME-14: {@link #play}'s stepped state and the point it hands the wall smoothing, reused every step. */
    private final double[] step = new double[6];
    private final Point2D.Double stepAt = new Point2D.Double();
    private int shotCount;
    /** TIME-14: whether any shot this tick carries the fixed aims (RAM-5) or the learned rays (RAM-20). */
    private boolean anyFixed;
    private boolean anyLearned;
    /** TIME-14: slack on the exact quick-reject distances, px, far above any rounding. */
    private static final double REJECT_SLACK = 1.0;
    /**
     * RAM-11: a third aim per shot, circular: the rammers that lead us (RammingC, MaxRisk and their kind) extrapolate
     * our turn rate, and the escape's smooth wall-smoothed arcs are exactly what that aim predicts. On per opponent
     * ({@code ram-circ:} lines, {@link #setCircular}); this forces it on every rammer, for the bench's screen only.
     */
    static final boolean FORCE_CIRCULAR = false;
    /** RAM-11: whether this opponent's shots are also dodged as circular aims. */
    private boolean circular;
    /** RAM-11: our heading at the last move, for the turn rate a circular aim extrapolates; NaN before the first. */
    private double prevHeading = Double.NaN;
    /** RAM-11: the tick of {@link #prevHeading}. */
    private long prevTime;
    /** RAM-11: our turn rate at the last move, radians a tick, averaged over the ticks since the move before. */
    private double turnRate;
    /**
     * RAM-20: every rammer's shots are dodged by the learned shot model, for the bench's screen only; in the robot
     * the table's {@code ram-learn:} lines turn it on per opponent ({@link #setLearned}).
     */
    static final boolean FORCE_LEARNED = false;
    /** RAM-20: the closest approach a path loses for a shot the learned model is sure hits it squarely, px. */
    static final double LEARNED_COST = 240.0;
    /** RAM-20: each learned ray is tested as three, itself and this far either side, radians. */
    static final double LEARNED_FAN = Math.toRadians(3);
    /** RAM-20: where a learned shot's record keeps its rays' sines and cosines, three rays an aim. */
    private static final int RAY_BASE = 10;
    /** RAM-20: the learned shot model, null while the switch is off for this opponent. */
    private ShotModel model;
    /** RAM-20: a learned ray counts as hitting a path when it passes within this many px of our centre on both axes. */
    static final double LEARNED_BOX = 22.0;

    /**
     * @param battleField the field, for wall smoothing
     * @param predictor the engine's movement rules
     */
    public RamEscape(BattleField battleField, MovementPredictor predictor) {
        this.battleField = battleField;
        this.predictor = predictor;
    }

    /** RAM-28: the range in px the timed swerve holds inside unless a line sets another. */
    public static final double PRE_RANGE = 100.0;
    /** RAM-28: ticks after the timed swerve for which its side is held, so the shot's own reaction does not swerve again. */
    static final int PRE_HOLD = 4;
    /** RAM-28: ticks before the charger's gun is cool at which the escape swerves, -1 for off. */
    private int preTicks = -1;
    private double preRange = PRE_RANGE;
    /** MOVE-139: no timed swerve while the charger is closer than this (0 off). */
    private double preMin;

    public void setPreMin(double px) {
        preMin = px;
    }
    /** RAM-28: ticks until the charger's gun is cool, as the duel's heat estimate gives them. */
    private int ready = Integer.MAX_VALUE;
    /** RAM-28: the side of the charger's bearing the escape must stay on (+1 or -1), 0 for either. */
    private int sideWant;
    private int holdSide;
    private long holdUntil = Long.MIN_VALUE;
    /** RAM-28: the countdown and tick of the last escape move, to see it fall into the lead. */
    private int lastReady = Integer.MAX_VALUE;
    private long readyTime = Long.MIN_VALUE;

    /**
     * RAM-28: swerve to the other side of the charger's bearing {@code ticks} before its gun is cool, while it is
     * within {@code range} px, and hold that side until its shot has been read (its config line's
     * {@code mov.ram-pre}).
     *
     * @param ticks ticks before the gun is cool, 0 for the cool tick itself, -1 for off
     * @param range the range in px inside which the swerve is timed
     */
    public void setPre(int ticks, double range) {
        preTicks = ticks;
        preRange = range;
    }

    /** RAM-28: the ticks until the charger's gun is cool on this tick, set before {@link #move}. */
    public void setReady(int ticks) {
        ready = ticks;
    }

    /** A new round: no heading carried over. */
    public void initRound() {
        holdSide = 0;
        holdUntil = Long.MIN_VALUE;
        ruleSide = 0;
        latchHead = Double.NaN;
        ruleSwerved = false;
        ruleShotSeen = false;
        lastHeading = Double.NaN;
        shots.clear();
        shotMeta.clear();
        bendFrom = Double.NaN;
        bendUntil = Long.MIN_VALUE;
        prevHeading = Double.NaN;
        turnRate = 0;
    }

    /** The heading chosen on the last {@link #move}, NaN before the first. */
    public double lastHeading() {
        return lastHeading;
    }

    /**
     * Writes this tick's escape drive into {@code orders}: full speed along the chosen
     * heading, back-as-front.
     *
     * @param orders the orders to write the drive into
     * @param me our state this tick
     * @param enemy the rammer's state this tick (its location, heading and velocity)
     */
    public void move(BotOrders.Builder orders, RobotState me, RobotState enemy) {
        move(orders, me, enemy, false);
    }

    /**
     * RAM-5: as {@link #move(BotOrders.Builder, RobotState, RobotState)}; with {@code dodge} on, a
     * path one of the rammer's shots in flight would hit, aimed head-on or linear, loses
     * {@link #HIT_COST} px of closest approach for each aim that hits it.
     */
    public void move(BotOrders.Builder orders, RobotState me, RobotState enemy, boolean dodge) {
        this.dodge = dodge;
        // Another driver may have moved us since the last escape move: average the turn over the ticks between.
        if (!Double.isNaN(prevHeading) && me.time > prevTime) {
            turnRate = Angles.normalRelativeAngle(me.heading - prevHeading) / (me.time - prevTime);
        }
        prevHeading = me.heading;
        prevTime = me.time;
        // A shot that has flown past the field's diagonal can hit nothing more.
        while (!shots.isEmpty() && (me.time - shots.peekFirst()[0]) * shots.peekFirst()[3] > 1000) {
            shots.removeFirst();
            if (!shotMeta.isEmpty()) shotMeta.removeFirst();
        }
        boolean ruleOn = ruleMode > 0 && preTicks >= 0
            && (ruleMode == 1 || me.location.distance(enemy.location) < preRange);
        if (!ruleOn) ruleSide = 0;
        if (ruleOn && sim > 0) {
            // MOVE-156: plan against a simulated charger every tick (six plans: ahead/back/halt x turn-away side).
            if (ramSim == null) ramSim = new RamSim(battleField, sim > 1 ? sim : RamSim.HORIZON);
            ramSim.setAimMask(simAim);
            for (java.util.Iterator<double[]> rit = ramSim.real.iterator(); rit.hasNext();) {
                double[] rb = rit.next();
                rb[4] = me.time - (long) rb[5];
                if (rb[4] < 0 || rb[3] * rb[4] > 1000) rit.remove();
            }
            ramSim.hysteresis = simHys;
            int fireIn = simLastFire < 0 ? 5 : (int) Math.max(0, simLastFire + Math.round((1.0 + simLastPower / 5.0) / 0.1) - me.time);
            double[] pl = ramSim.plan(new RamSim.S(me.location.x, me.location.y, me.heading, me.velocity),
                new RamSim.S(enemy.location.x, enemy.location.y, enemy.heading, enemy.velocity), fireIn, simLastPower);
            int dir = (int) pl[0];
            double target = pl[1];
            if (trace != null) trace.accept(String.format(java.util.Locale.ROOT, "SIM,%d,%.0f,%d,%.1f,%.0f,%.0f,%.0f,%.0f", me.time, me.location.distance(enemy.location), dir, me.velocity, Math.toDegrees(me.heading), Math.toDegrees(target), me.location.x, me.location.y));
            orders.maxVelocity(8.0);
            orders.turnRight(Angles.normalRelativeAngle(target - me.heading));
            orders.ahead(dir == 0 ? 0.0001 : dir * 100.0);
            return;
        }
        double heading = ruleOn ? ruleHeading(me, enemy) : choose(me, enemy);
        if (!ruleOn && openMode > 0 && ruleMode > 0 && me.location.distance(enemy.location) >= preRange) {
            // MOVE-155: the reference's opening, read from its round starts: from the start it heads for the middle of the
            // field and meets the charger there (11 ticks sooner, 107 px from a wall) where we run to a wall. Before the rule's
            // range the drive is a straight run at the field's centre (or, mode 2, at the point between the centre and the charger).
            double cx = battleField.width / 2.0;
            double cy = battleField.height / 2.0;
            if (openMode == 2) {
                cx = 0.5 * (cx + enemy.location.x);
                cy = 0.5 * (cy + enemy.location.y);
            }
            double toC = DiaUtils.absoluteBearing(me.location, new java.awt.geom.Point2D.Double(cx, cy));
            int side = Angles.normalRelativeAngle(toC - me.heading) >= 0 ? 1 : -1;
            double want = battleField.wallSmoothing(me.location, toC, side, WALL_STICK);
            int dir = me.velocity < -1.0 ? -1 : 1;
            orders.maxVelocity(8.0);
            orders.turnRight(Angles.normalRelativeAngle((dir > 0 ? want : want + Math.PI) - me.heading));
            orders.ahead(dir * 100.0);
            return;
        }
        if (ruleOn && weave > 0) {
            // MOVE-143: the driven heading weaves a few degrees either side over twelve ticks at full speed, so a shot led
            // along our heading at its fire tick is led along a heading we have already left.
            heading += Math.toRadians(weave) * Math.sin(me.time * Math.PI / 6.0);
        }
        double cap = 8.0;
        if (ruleOn && arm > 0 && ruleSide != 0) {
            // MOVE-152: the measured approach of the reference mover: from 300 px in, one steady arc away from the charger,
            // the angle off the bearing opening from 110 to 140 degrees as it closes, speed 4.5 rising to 6.3, never reversing.
            double dist = me.location.distance(enemy.location);
            double toEnemy = DiaUtils.absoluteBearing(me.location, enemy.location);
            double f = Math.max(0.0, Math.min(1.0, (300.0 - dist) / 255.0));
            double off = Math.toRadians(110.0 + 30.0 * f);
            double want = battleField.wallSmoothing(me.location, toEnemy + ruleSide * off, ruleSide, WALL_STICK);
            double g = Math.max(0.0, Math.min(1.0, (250.0 - dist) / 180.0));
            orders.maxVelocity(4.5 + 1.8 * g);
            int dir = me.velocity < -1.0 ? -1 : 1;
            double target = dir > 0 ? want : want + Math.PI;
            orders.turnRight(Angles.normalRelativeAngle(target - me.heading));
            orders.ahead(dir * 100.0);
            return;
        }
        if (ruleOn && wiggle > 0 && me.location.distance(enemy.location) < wigglePx) {
            // MOVE-154: the reference's measured turning: the side of the run flips every `wiggle` ticks, the drive keeps one
            // direction and full speed (the engine's turn rate does the bending), so the charger's aim keeps changing sides.
            double toEnemy = DiaUtils.absoluteBearing(me.location, enemy.location);
            if (wigDir == 0) wigDir = me.velocity < -1.0 ? -1 : 1;
            if (wigSide == 0) wigSide = ruleSide != 0 ? ruleSide : 1;
            double want = battleField.wallSmoothing(me.location, toEnemy + wigSide * Math.toRadians(126.0), wigSide, WALL_STICK);
            double target = wigDir > 0 ? want : want + Math.PI;
            double err = Angles.normalRelativeAngle(target - me.heading);
            // Inside 40 degrees of the run heading the turn alternates sign every `wiggle` ticks (the reference's 18% flips a
            // tick); outside it turns back toward the run heading at the engine's rate.
            double wallGap = Math.min(Math.min(me.location.x, battleField.width - me.location.x), Math.min(me.location.y, battleField.height - me.location.y));
            double turn = Math.abs(err) > Math.toRadians(40.0) || wallGap < 90.0 ? err : (wiggle >= 10 ? 0.0 : 0.5 * err) + wigSign * Math.toRadians(wiggle >= 10 ? 10.0 : 4.0);
            int per = wiggle >= 10 ? wiggle - 10 : wiggle;
            if ((me.time / per) % 2 == 0) wigSign = 1; else wigSign = -1;
            orders.maxVelocity(8.0);
            orders.turnRight(turn);
            orders.ahead(wigDir * 100.0);
            return;
        }
        if (ruleOn && wiggle > 0) {
            wigDir = 0;
            wigSide = 0;
        }
        if (ruleOn && ripple > 0) {
            // MOVE-142: the top speed changes every third tick between 8 and 8 - ripple, in a fixed pseudo-random order, so
            // a shot led on our speed at its fire tick is led on a speed we no longer hold.
            long k = me.time / 3;
            long h = (k * 2654435761L) >>> 7;
            cap = 8.0 - ripple * ((h & 1023) / 1023.0);
        }
        orders.maxVelocity(cap);
        if (trace != null && me.location.distance(enemy.location) < 90) {
            trace.accept(String.format(java.util.Locale.ROOT, "RAT,%d,%.1f,%d,%d,%d,%.1f,%.1f,%.1f,%.0f,%.0f",
                me.time, me.location.distance(enemy.location), ruleOn ? 1 : 0, ruleSide, ready,
                Math.toDegrees(me.heading), Math.toDegrees(heading), me.velocity,
                me.location.x, me.location.y));
        }
        if (ruleOn && exitTicks > 0) {
            // MOVE-151: from first contact (inside 45 px) for exitTicks ticks the drive never reverses: it keeps the direction
            // it was travelling, turns toward the rule's heading at the engine's turn rate and runs ahead at full speed.
            if (me.time >= exitUntil && me.time > exitCool && me.location.distance(enemy.location) < exitPx) {
                exitUntil = me.time + exitTicks;
                exitCool = exitUntil + 30;
                exitDir = Math.cos(Angles.normalRelativeAngle(heading - me.heading)) >= 0 ? 1 : -1;
            }
            if (me.time < exitUntil) {
                double target = exitDir > 0 ? heading : heading + Math.PI;
                orders.turnRight(Angles.normalRelativeAngle(target - me.heading));
                orders.ahead(exitDir * 100.0);
                return;
            }
        }
        if (ruleOn && keepDeg > 0 && Math.abs(me.velocity) >= 1.0) {
            // MOVE-147: keep the direction of travel unless the order is more than 90 + keepDeg off it; turn the long way.
            double travel = me.velocity < 0 ? me.heading + Math.PI : me.heading;
            double d = Angles.normalRelativeAngle(heading - travel);
            if (Math.abs(d) <= Math.PI / 2 + Math.toRadians(keepDeg)) {
                orders.turnRight(d);
                orders.ahead(me.velocity < 0 ? -100.0 : 100.0);
                return;
            }
        }
        DiaUtils.setBackAsFront(orders, me.heading, heading);
    }

    /** RAM-29: the angle off the bearing to the charger the rule runs along, 144 degrees. */
    static final double RULE_ANGLE = Math.PI * 0.8;
    /** RAM-29: the heading the rule last drove, for tests. */
    private double ruleLast = Double.NaN;

    double lastHeadingForRule() {
        return ruleLast;
    }

    /** RAM-29: whether the timed rule replaces the search. */
    private int ruleMode;
    private double ruleAngle = RULE_ANGLE;
    /** RAM-29: the side of the line to the charger the rule runs on, +1 or -1, 0 before the first move of a round. */
    private int ruleSide;

    /** MOVE-142: the top-speed ripple in px a tick while the rule drives (0 off). */
    private double ripple;
    private double weave;
    private double latchPx;
    private double contactDeg;
    private double contactPx = 60.0;

    public void setContact(double deg, double px) {
        contactDeg = deg;
        contactPx = px;
    }
    private double latchHead = Double.NaN;
    private int latchSide;

    /** MOVE-146: per-tick contact trace sink (null off). */
    private java.util.function.Consumer<String> trace;

    /** MOVE-147: degrees past 90 off the travel direction before a reverse is ordered inside the rule (0 off). */
    private double keepDeg;

    /** MOVE-151: ticks after first contact the drive never reverses (0 off). */
    private int openMode;

    public void setOpen(int mode) {
        openMode = mode;
    }

    private int wiggle;
    private double wigglePx = 200.0;
    private int wigDir;
    private int sim;
    private long simLastFire = -1;
    private double simLastPower = 3.0;
    private RamSim ramSim;

    private int simAim = 7;
    private double simHys = 0.10;

    public void setSimHys(double h) {
        simHys = h;
    }

    public void setSimAim(int mask) {
        simAim = mask;
    }

    public void setSim(int on) {
        sim = on;
    }
    private int wigSide;
    private int wigSign = 1;
    private long wigAt;

    public void setWiggle(int ticks, double px) {
        wiggle = ticks;
        wigglePx = px;
    }

    private int exitTicks;
    private long exitUntil = -1;
    private long exitCool = -1;
    private int exitDir = 1;
    /** MOVE-152: 1 drives the measured approach arc while the rule is on. */
    private int arm;

    public void setArm(int a) {
        arm = a;
    }
    private double exitPx = 45.0;

    public void setExitPx(double px) {
        exitPx = px;
    }

    public void setExit(int ticks) {
        exitTicks = ticks;
    }

    public void setKeep(double d) {
        keepDeg = d;
    }

    /** MOVE-148: ticks the rule heading chosen at first contact (inside 50 px) is held (0 off). */
    private int holdTicks;
    private long fcUntil = -1;
    private long fcCool = -1;
    private int fcSide;
    private double fcHead;

    public void setHold(double n) {
        holdTicks = (int) n;
    }

    /** MOVE-149: rule angle ramps to this many degrees over 14 ticks after first contact (inside 45 px), window 30 ticks (0 off). */
    private double leaveDeg;
    private long leaveFrom = -1000;
    private long leaveCool = -1;

    public void setLeave(double d) {
        leaveDeg = d;
    }

    public void setTrace(java.util.function.Consumer<String> t) {
        trace = t;
    }

    public void setLatch(double px) {
        latchPx = px;
    }

    public void setWeave(double deg) {
        weave = deg;
    }

    public void setRipple(double px) {
        ripple = px;
    }

    /** MOVE-141: ticks after a charger shot at which the escape swerves back (0 off); the leg after the first swerve is no longer one straight line. */
    private int postTicks;
    private long postFlipAt = Long.MIN_VALUE;

    public void setPost(int ticks) {
        postTicks = ticks;
    }

    /** MOVE-140: rule angle in degrees off the bearing, overriding the mode's angle when above 0. */
    public void setRuleDegrees(double deg) {
        if (deg > 0) ruleAngle = Math.toRadians(deg);
    }
    /** RAM-29: whether the swerve for the coming shot is already done, and a shot seen outside range awaits its swerve. */
    private boolean ruleSwerved;
    private boolean ruleShotSeen;

    /** RAM-29: drive by the timed rule (its config line's {@code mov.ram-rule}); needs {@link #setPre}. */
    public void setRule(int mode) {
        ruleMode = mode;
        ruleAngle = mode == 3 ? Math.PI * 0.9 : mode == 4 ? Math.PI * 0.7 : mode == 5 ? Math.PI * 0.6 : RULE_ANGLE;
    }

    /**
     * RAM-29: the charger fires on the first tick its gun is cool and aims from our velocity that tick, so inside range
     * the rule swerves to the mirror line {@code preTicks} before the gun cools, and outside it on the tick after its
     * shot shows, never both for one shot; between swerves it holds full speed along the line 144 degrees off the
     * bearing to the charger, wall-smoothed.
     */
    /** MOVE-137: px from a wall inside which a rule 4 side change is skipped when the new side heads into the wall, 0 off. */
    private double wallKeep;

    /** MOVE-137: sets the wall margin (0 is off). */
    public void setWallKeep(double px) {
        this.wallKeep = px;
    }

    /** MOVE-137: whether the side change would run us within wallKeep of a wall over the next 5 ticks. */
    private boolean flipIntoWall(RobotState me, double toEnemy) {
        if (wallKeep <= 0) return false;
        double h = toEnemy - ruleSide * ruleAngle;
        double x = me.location.x + Math.sin(h) * 40.0;
        double y = me.location.y + Math.cos(h) * 40.0;
        double d = Math.min(Math.min(x, battleField.width - x), Math.min(y, battleField.height - y));
        double d0 = Math.min(Math.min(me.location.x, battleField.width - me.location.x), Math.min(me.location.y, battleField.height - me.location.y));
        return d < wallKeep && d < d0;
    }

    /** MOVE-138: degrees the rule heading turns toward open floor while within wallBendPx of a wall and the charger is 120+ px away, 0 off. */
    private double wallBend;
    private double wallBendPx = 90.0;

    /** MOVE-138: sets the wall bend (0 is off) and the wall distance it starts at. */
    public void setWallBend(double deg, double px) {
        this.wallBend = deg;
        this.wallBendPx = px;
    }

    private double bendFromWall(RobotState me, RobotState enemy, double want) {
        if (wallBend <= 0 || me.location.distance(enemy.location) < 120.0) return want;
        double x = me.location.x;
        double y = me.location.y;
        double w = battleField.width;
        double h = battleField.height;
        double dl = x;
        double dr = w - x;
        double db = y;
        double dt = h - y;
        double m = Math.min(Math.min(dl, dr), Math.min(db, dt));
        if (m >= wallBendPx) return want;
        double away = m == dl ? Math.PI / 2 : m == dr ? -Math.PI / 2 : m == db ? 0.0 : Math.PI;
        double d = Angles.normalRelativeAngle(away - want);
        double step = Math.min(Math.toRadians(wallBend), Math.abs(d));
        return want + Math.signum(d) * step;
    }

    private double ruleHeading(RobotState me, RobotState enemy) {
        double toEnemy = DiaUtils.absoluteBearing(me.location, enemy.location);
        if (ruleSide == 0) {
            double travel = Angles.normalAbsoluteAngle(me.velocity < 0 ? me.heading + Math.PI : me.heading);
            ruleSide = Angles.normalRelativeAngle(travel - toEnemy) >= 0 ? 1 : -1;
        }
        boolean falling = me.time == readyTime + 1 && lastReady > ready;
        boolean inside = me.location.distance(enemy.location) < preRange;
        if (inside) {
            if (ready == preTicks && falling && !ruleSwerved && me.location.distance(enemy.location) >= preMin) {
                if (!flipIntoWall(me, toEnemy)) ruleSide = -ruleSide;
                ruleSwerved = true;
            }
            ruleShotSeen = false;
        } else if (ruleShotSeen) {
            if (!flipIntoWall(me, toEnemy)) ruleSide = -ruleSide;
            ruleShotSeen = false;
        }
        if (postTicks > 0 && me.time == postFlipAt && inside && !flipIntoWall(me, toEnemy)) ruleSide = -ruleSide;
        lastReady = ready;
        readyTime = me.time;
        double angle = ruleAngle;
        // MOVE-145: inside contactPx of the charger the rule runs contactDeg off the bearing instead, further away.
        if (contactDeg > 0 && me.location.distance(enemy.location) < contactPx) angle = Math.toRadians(contactDeg);
        if (leaveDeg > 0) {
            double dl = me.location.distance(enemy.location);
            if (dl < 45 && me.time > leaveCool) {
                leaveFrom = me.time;
                leaveCool = me.time + 70;
            }
            long age = me.time - leaveFrom;
            if (age >= 0 && age <= 30) {
                double f = Math.min(1.0, age / 14.0);
                angle = angle + (Math.toRadians(leaveDeg) - angle) * f;
            }
        }
        double want = bendFromWall(me, enemy, toEnemy + ruleSide * angle);
        if (latchPx > 0) {
            // MOVE-144: inside latchPx of the charger the heading is held where it was when it came that close, so the
            // bearing swinging round a charger at contact no longer turns the target past 90 degrees and reverses us;
            // a swerve (a side change) or the charger moving off lets it go.
            double dnow = me.location.distance(enemy.location);
            if (dnow < latchPx && ruleSide == latchSide && !Double.isNaN(latchHead)) {
                want = latchHead;
            } else if (dnow < latchPx) {
                latchHead = want;
                latchSide = ruleSide;
            } else if (dnow > latchPx + 30) {
                latchHead = Double.NaN;
            }
        }
        if (holdTicks > 0) {
            double dd = me.location.distance(enemy.location);
            if (me.time < fcUntil && ruleSide == fcSide) {
                want = fcHead;
            } else if (dd < 50 && me.time > fcCool) {
                fcHead = want;
                fcSide = ruleSide;
                fcUntil = me.time + holdTicks;
                fcCool = fcUntil + 10;
            }
        }
        ruleLast = want;
        return battleField.wallSmoothing(me.location, want, ruleSide, WALL_STICK);
    }

    /**
     * RAM-5: the rammer fired. The shot is kept with the two aims a nano rammer uses: head-on at
     * where we were, and linear, leading our heading and speed then.
     *
     * @param fireTime the tick the bullet left
     * @param enemyX the rammer's x when it fired
     * @param enemyY the rammer's y when it fired
     * @param power the shot's power
     * @param me our state when it fired (or as near as is known)
     */
    public void onEnemyShot(long fireTime, double enemyX, double enemyY, double power, RobotState me) {
        onEnemyShot(fireTime, enemyX, enemyY, power, me, null);
    }

    /**
     * RAM-20: as {@link #onEnemyShot(long, double, double, double, RobotState)}; with the learned model on and
     * ready, the shot is kept as the model's rays for the firing wave's simple aims instead of the fixed aims.
     *
     * @param aims the firing wave's simple aims ({@code Wave.simpleAims()}), null when it carries none
     */
    public void onEnemyShot(long fireTime, double enemyX, double enemyY, double power, RobotState me, double[] aims) {
        if (ruleMode > 0) {
            // RAM-29: the shot is out; a swerve already made for it stands, otherwise it is swerved from on seeing it.
            if (!ruleSwerved) ruleShotSeen = true;
            ruleSwerved = false;
            if (postTicks > 0) postFlipAt = fireTime + postTicks;
        }
        simLastFire = fireTime;
        simLastPower = power;
        if (ramSim == null) ramSim = new RamSim(battleField, sim > 1 ? sim : RamSim.HORIZON);
        boolean allModes = (simAim & 64) != 0;
        for (int rm = 0; rm < 3; rm++) {
            if (!allModes && rm != 2) continue;
            ramSim.real.add(new double[] {enemyX, enemyY,
                ramSim.aimAt(enemyX, enemyY, new RamSim.S(me.location.x, me.location.y, me.heading, me.velocity), power, rm),
                Rules.getBulletSpeed(power), me.time - fireTime, fireTime, allModes ? 1.0 / 3.0 : 1.0});
        }
        double speed = Rules.getBulletSpeed(power);
        double headOn = Math.atan2(me.location.x - enemyX, me.location.y - enemyY);
        double tx = me.location.x;
        double ty = me.location.y;
        for (int k = 1; k < 100; k++) {
            tx = DiaUtils.limit(18.0, me.location.x + Math.sin(me.heading) * me.velocity * k, battleField.width - 18.0);
            ty = DiaUtils.limit(18.0, me.location.y + Math.cos(me.heading) * me.velocity * k, battleField.height - 18.0);
            if (Point2D.distance(enemyX, enemyY, tx, ty) <= speed * k) break;
        }
        double circAim = Double.NaN;
        if (FORCE_CIRCULAR || circular) {
            double cx = me.location.x;
            double cy = me.location.y;
            double ch = me.velocity < 0 ? me.heading + Math.PI : me.heading;
            double cv = Math.abs(me.velocity);
            for (int k = 1; k < 100; k++) {
                ch += turnRate;
                cx = DiaUtils.limit(18.0, cx + Math.sin(ch) * cv, battleField.width - 18.0);
                cy = DiaUtils.limit(18.0, cy + Math.cos(ch) * cv, battleField.height - 18.0);
                if (Point2D.distance(enemyX, enemyY, cx, cy) <= speed * k) break;
            }
            circAim = Math.atan2(cx - enemyX, cy - enemyY);
        }
        if (bend) {
            bendFrom = Angles.normalAbsoluteAngle(me.velocity < 0 ? me.heading + Math.PI : me.heading);
            bendUntil = fireTime + BEND_TICKS;
        }
        if (shots.size() >= MAX_SHOTS) {
            shots.removeFirst();
            if (!shotMeta.isEmpty()) shotMeta.removeFirst();
        }
        double travelDir = me.velocity < 0 ? me.heading + Math.PI : me.heading;
        shotMeta.addLast(new double[] {Angles.normalRelativeAngle(travelDir - headOn) < 0 ? -1 : 1,
            Point2D.distance(enemyX, enemyY, me.location.x, me.location.y),
            Math.abs(me.velocity) * Math.sin(Angles.normalRelativeAngle(travelDir - headOn))});
        double[] rays = model == null ? null : model.rays(aims);
        if (rays != null) {
            // RAM-20: the learned rays, each with its weight; the last entry marks the shot as learned.
            double[] shot = new double[RAY_BASE + 6 * ShotModel.TOP];
            shot[0] = fireTime;
            shot[1] = enemyX;
            shot[2] = enemyY;
            shot[3] = speed;
            for (int a = 0; a < ShotModel.TOP; a++) {
                shot[4 + a] = rays[2 * a];
                shot[7 + a] = rays[2 * a + 1];
                for (int k = -1; k <= 1; k++) {
                    double angle = rays[2 * a] + k * LEARNED_FAN;
                    shot[RAY_BASE + 6 * a + 2 * (k + 1)] = Math.sin(angle);
                    shot[RAY_BASE + 6 * a + 2 * (k + 1) + 1] = Math.cos(angle);
                }
            }
            shots.addLast(shot);
            return;
        }
        shots.addLast(new double[] {fireTime, enemyX, enemyY, speed, headOn, Math.atan2(tx - enemyX, ty - enemyY), circAim});
    }

    /**
     * RAM-20: dodge this opponent's shots by the aims learned from its own bullets (its {@code ram-learn:} line).
     * The model lasts the battle; turning the switch off drops it.
     *
     * @param on whether the table names this opponent
     */
    public void setLearned(boolean on) {
        if (!(on || FORCE_LEARNED)) model = null;
        else if (model == null) model = new ShotModel();
    }

    /** RAM-20: a new opponent: what the model learned is forgotten. */
    public void forgetLearned() {
        if (model != null) model = new ShotModel();
        if (density != null) density = new ContactDensity(densityBySpeed);
    }

    /** RAM-20: the learned shot model, null while the switch is off. */
    public ShotModel learned() {
        return model;
    }

    /**
     * RAM-11: dodge this opponent's shots as circular aims too (its {@code ram-circ:} line).
     *
     * @param on true for an opponent the table names
     */
    public void setCircular(boolean on) {
        circular = on;
    }

    /**
     * RAM-17: the half-width of the fan a linear or circular aim is widened to, in radians. The point-blank rammers'
     * guns lag our state by a tick and turn at a limited rate, so their bullets scatter a few degrees about the aim.
     */
    static final double FAN = Math.toRadians(4);
    /** RAM-17: whether the linear and circular aims are dodged as fans. */
    private boolean fan;

    /**
     * RAM-17: dodge this opponent's linear and circular aims as +-{@link #FAN} fans (its {@code ram-fan:} line). The
     * line also weighs its shots as RAM-14 does, the pairing that held on the cloud.
     *
     * @param on whether the table names this opponent
     */
    public void setFan(boolean on) {
        fan = on;
    }

    /**
     * RAM-18: after a shot, the escape keeps this far, in radians, off the line it was travelling when the rammer
     * fired. Nano rammers aim linear (the bench's truth logs: under 150 px a linear aim would hit 32% of our escape
     * paths against 10% of BB's); a fixed escape heading is exactly the path that aim predicts.
     */
    static final double BEND = Math.toRadians(25);
    /** RAM-18: ticks after a shot for which the bend holds; a point-blank shot lands in about 15. */
    static final int BEND_TICKS = 10;
    /** RAM-18: whether this opponent's shots bend the escape. */
    private boolean bend;
    /** RAM-18: our direction of travel when the rammer last fired, NaN when there is none. */
    private double bendFrom = Double.NaN;
    /** RAM-18: the last tick the bend holds. */
    private long bendUntil = Long.MIN_VALUE;

    /**
     * RAM-18: bend the escape off its line of travel after each of this opponent's shots (its {@code ram-bend:} line).
     *
     * @param on whether the table names this opponent
     */
    public void setBend(boolean on) {
        bend = on;
    }

    /** RAM-14: the closest-approach cost of each kept aim that hits a path; {@link #HIT_COST} unless doubled. */
    private double hitCost = HIT_COST;

    /**
     * RAM-22: the escape also tries arcs, headings that keep turning at this many radians a tick either way, as well
     * as the straight headings (0: off).
     */
    private double arc;
    /** RAM-22: whether the straight headings are left out, so the escape only ever arcs. */
    private boolean arcOnly;
    /** RAM-23: px from a wall inside which a path is charged half the shortfall off its closest approach, 0 off. */
    private double wallPad;
    /** RAM-25: no path that turns us round (past a quarter turn off our travel) while the charger is this close, px; 0 off. */
    private double noReverse;

    /** RAM-22: leave the straight headings out when true. */
    public void setArcOnly(boolean on) {
        arcOnly = on;
    }

    /** RAM-22: the turn rate, radians a tick, of the arcs; 0 switches them off. */
    public void setArc(double radiansPerTick) {
        arc = radiansPerTick;
    }

    /** RAM-23: charge the paths that come within {@code px} of a wall. */
    public void setWallPad(double px) {
        wallPad = Math.max(0.0, px);
    }

    /** RAM-25: no reversal within {@code px} of the charger. */
    public void setNoReverse(double px) {
        noReverse = Math.max(0.0, px);
    }

    /**
     * RAM-14: weigh this opponent's shots twice as heavily, {@code 2 * HIT_COST} px of closest approach for each aim
     * that hits a path (its {@code ram-heavy:} line).
     *
     * @param on whether the table names this opponent
     */
    public void setHeavy(boolean on) {
        hitCost = on ? 2 * HIT_COST : HIT_COST;
    }

    /** RAM-11: the newest shot's circular aim minus its linear aim, NaN when it carries none; for tests. */
    double lastCircularLead() {
        double[] s = shots.peekLast();
        return s == null ? Double.NaN : Angles.normalRelativeAngle(s[6] - s[5]);
    }

    /** RAM-5: the shots in flight, for tests. */
    int shotsInFlight() {
        return shots.size();
    }

    /**
     * The heading, wall-smoothed for this tick, that keeps the rammer furthest away.
     *
     * @param me our state this tick
     * @param enemy the rammer's state this tick
     * @return the absolute heading to drive, in radians
     */
    double choose(RobotState me, RobotState enemy) {
        shotCount = 0;
        int mi = 0;
        for (double[] m : shotMeta) metaArray[mi++] = m;
        anyFixed = false;
        anyLearned = false;
        for (double[] s : shots) {
            shotArray[shotCount++] = s;
            if (s.length > 7) anyLearned = true;
            else anyFixed = true;
        }
        // RAM-18: while a bend holds, the candidates on the line the rammer's last shot was aimed along are left out;
        // when every candidate is, the escape chooses as it would without the bend.
        boolean bending = bend && !Double.isNaN(bendFrom) && me.time <= bendUntil;
        boolean hold = noReverse > 0 && me.location.distance(enemy.location) < noReverse;
        sideWant = 0;
        if (preTicks >= 0) {
            // The trigger is the tick the countdown reaches the lead, seen falling into it on consecutive ticks, so a
            // gun that stays cool (a zero countdown) or a first tick in range cannot trigger again.
            boolean falling = me.time == readyTime + 1 && lastReady > ready;
            if (me.time <= holdUntil) {
                sideWant = holdSide;
            } else if (ready == preTicks && falling && me.location.distance(enemy.location) < preRange
                && me.location.distance(enemy.location) >= preMin) {
                double bearing = DiaUtils.absoluteBearing(enemy.location, me.location);
                double travelNow = Angles.normalAbsoluteAngle(me.velocity < 0 ? me.heading + Math.PI : me.heading);
                int now = (int) Math.signum(Angles.normalRelativeAngle(travelNow - bearing));
                if (now != 0) {
                    holdSide = -now;
                    holdUntil = me.time + PRE_HOLD;
                    sideWant = holdSide;
                }
            }
            lastReady = ready;
            readyTime = me.time;
        }
        preBearing = DiaUtils.absoluteBearing(enemy.location, me.location);
        double heading = choose(me, enemy, bending, hold);
        if (Double.isNaN(heading) && hold) heading = choose(me, enemy, bending, false);
        if (Double.isNaN(heading) && sideWant != 0) {
            sideWant = 0;
            heading = choose(me, enemy, bending, hold);
            if (Double.isNaN(heading) && hold) heading = choose(me, enemy, bending, false);
        }
        sideWant = 0;
        return Double.isNaN(heading) ? choose(me, enemy, false, false) : heading;
    }

    /** RAM-35: px of closest approach a path loses per unit of learned density where a shot crosses it (0: off). */
    private double gfCost;
    /** RAM-35: the learned crossing density, null while the knob is off. */
    private ContactDensity density;
    /** RAM-35: per shot in flight, {orbit direction, range fired from}. */
    private final java.util.ArrayDeque<double[]> shotMeta = new java.util.ArrayDeque<>();
    private final double[][] metaArray = new double[MAX_SHOTS][];

    /** RAM-35: price the paths by where the learned density says a shot crosses them. */
    public void setDensityCost(double cost, boolean bySpeed) {
        gfCost = cost;
        densityBySpeed = bySpeed;
        if (cost > 0 && density == null) density = new ContactDensity(bySpeed);
        if (cost <= 0) density = null;
    }

    /** RAM-35: whether the density is split by our lateral speed at fire. */
    private boolean densityBySpeed;

    /** RAM-35: the learned crossing density, null while the knob is off. */
    public ContactDensity density() {
        return density;
    }

    /** RAM-28: the bearing from the charger to us this tick. */
    private double preBearing;

    private double choose(RobotState me, RobotState enemy, boolean bending, boolean hold) {
        boolean found = false;
        double bestMin = Double.NEGATIVE_INFINITY;
        double bestMean = Double.NEGATIVE_INFINITY;
        double bestTurn = Double.POSITIVE_INFINITY;
        double bestHeading = DiaUtils.absoluteBearing(enemy.location, me.location);
        double travel = Angles.normalAbsoluteAngle(me.velocity < 0 ? me.heading + Math.PI : me.heading);
        int arcs = arc > 0 ? 2 * ARC_HEADINGS : 0;
        for (int i = arcOnly && arcs > 0 ? HEADINGS : 0; i < HEADINGS + arcs; i++) {
            double curv = 0;
            double raw = 2 * Math.PI * i / HEADINGS;
            if (i >= HEADINGS) {
                int j = i - HEADINGS;
                raw = 2 * Math.PI * (j / 2) / ARC_HEADINGS;
                curv = j % 2 == 0 ? arc : -arc;
            }
            for (int orientation = 1; orientation >= -1; orientation -= 2) {
                double[] score = play(me, enemy, raw, orientation, bestMin - TIE, curv);
                if (score == null) {
                    // Pruned: it came closer than the best's closest approach already.
                    continue;
                }
                if (score[2] == 0 && orientation == 1) {
                    // No wall touched this run, so the other orientation would drive the same.
                    orientation = -1;
                }
                double first = battleField.wallSmoothing(me.location, raw + curv, orientation, WALL_STICK);
                if (bending && Math.abs(Angles.normalRelativeAngle(first - bendFrom)) < BEND) continue;
                // RAM-28: the timed swerve (and its hold) keeps the path on one side of the charger's bearing.
                if (sideWant != 0 && Math.signum(Angles.normalRelativeAngle(first - preBearing)) != sideWant) continue;
                // RAM-25: close to the charger, a path that turns us round is left out.
                if (hold && Math.abs(Angles.normalRelativeAngle(first - travel)) > Math.PI / 2) continue;
                double turn = Double.isNaN(lastHeading) ? 0
                    : Math.abs(Angles.normalRelativeAngle(first - lastHeading));
                boolean better;
                if (score[0] > bestMin + TIE) better = true;
                else if (score[0] < bestMin - TIE) better = false;
                else if (score[1] > bestMean + TIE) better = true;
                else if (score[1] < bestMean - TIE) better = false;
                else better = turn < bestTurn;
                if (better) {
                    found = true;
                    // Keep the best closest approach, not the tied one, so ties cannot drift.
                    bestMin = Math.max(bestMin, score[0]);
                    bestMean = score[1];
                    bestTurn = turn;
                    bestHeading = first;
                }
            }
        }
        if (!found && (bending || hold || sideWant != 0)) return Double.NaN;
        lastHeading = bestHeading;
        return bestHeading;
    }

    /**
     * Plays one candidate forward.
     *
     * @param floor a closest approach below which the candidate cannot win: play stops there
     * @return {closest approach, mean distance, 1 if a wall bent the heading else 0} over the
     *     horizon, in px; null once the closest approach falls below {@code floor}
     */
    private double[] play(RobotState me, RobotState enemy, double raw0, int orientation,
                          double floor, double curv) {
        // TIME-14: our state as {x, y, heading, velocity} plus the predictor's two scratch slots, stepped in place.
        double[] us = step;
        us[0] = me.location.x;
        us[1] = me.location.y;
        us[2] = me.heading;
        us[3] = me.velocity;
        Point2D.Double at = stepAt;
        double ex = enemy.location.x;
        double ey = enemy.location.y;
        // The direction of travel: a robot driving backward travels opposite its heading.
        double eh = enemy.velocity < 0 ? Angles.normalAbsoluteAngle(enemy.heading + Math.PI)
            : enemy.heading;
        double ev = Math.abs(enemy.velocity);
        double min = Double.POSITIVE_INFINITY;
        double sum = 0;
        double bent = 0;
        int hits = 0;
        long learned = 0;
        // TIME-14: the penalty the bits so far already cost; a path's closest approach only falls and its penalty
        // only grows, so once closest approach less penalty is under the floor the path cannot win (the same
        // verdict the full play gives, reached sooner).
        int penHits = 0;
        long penLearned = 0;
        double penalty = 0;
        double wallShort = 0;
        int ticks = dodge && !shots.isEmpty() ? SHOT_HORIZON : HORIZON;
        // RAM-35: shots whose wave has already passed us cross nothing more; the rest are priced where they cross.
        boolean gfOn = gfCost > 0 && density.ready() && dodge;
        int crossed = 0;
        double gfPenalty = 0;
        if (gfOn) {
            for (int i = 0; i < shotCount; i++) {
                double[] sh = shotArray[i];
                if (sh.length > 7 || Point2D.distance(sh[1], sh[2], me.location.x, me.location.y) <= (me.time - sh[0]) * sh[3]) {
                    crossed |= 1 << i;
                }
            }
        }
        for (int t = 0; t < ticks; t++) {
            at.x = us[0];
            at.y = us[1];
            double raw = raw0 + curv * (t + 1);
            double go = battleField.wallSmoothing(at, raw, orientation, WALL_STICK);
            if (go != raw) bent = 1;
            double px = us[0];
            double py = us[1];
            predictor.nextLocation(us, 8.0, go, false);
            // Pure pursuit: turn toward where we are now, at the engine's rate, then move.
            double want = Math.atan2(us[0] - ex, us[1] - ey);
            double maxTurn = Rules.getTurnRateRadians(ev);
            eh += DiaUtils.limit(-maxTurn, Angles.normalRelativeAngle(want - eh), maxTurn);
            ev = Math.min(8.0, ev + 1.0);
            ex = DiaUtils.limit(18.0, ex + Math.sin(eh) * ev, battleField.width - 18.0);
            ey = DiaUtils.limit(18.0, ey + Math.cos(eh) * ev, battleField.height - 18.0);
            if (gfOn && crossed != (1 << shotCount) - 1) {
                for (int i = 0; i < shotCount; i++) {
                    if ((crossed & (1 << i)) != 0) continue;
                    double[] sh = shotArray[i];
                    if (Point2D.distance(sh[1], sh[2], us[0], us[1]) > (me.time + t + 1 - sh[0]) * sh[3]) continue;
                    crossed |= 1 << i;
                    double esc = Math.asin(Math.min(1.0, 8.0 / sh[3]));
                    double gf = Angles.normalRelativeAngle(Math.atan2(us[0] - sh[1], us[1] - sh[2]) - sh[4])
                        / (metaArray[i][0] * esc);
                    gfPenalty += gfCost * density.weight(gf, metaArray[i][1], metaArray[i][2]);
                }
                penalty = hitPenalty(penHits) + learnedPenalty(penLearned) + gfPenalty;
            }
            if (dodge) {
                if (anyFixed) hits |= hits(us[0], us[1], me.time + t + 1);
                if (model != null && anyLearned) learned |= learnedHits(me.time + t + 1, px, py);
                if (hits != penHits || learned != penLearned) {
                    penHits = hits;
                    penLearned = learned;
                    penalty = hitPenalty(hits) + learnedPenalty(learned) + gfPenalty;
                }
            }
            if (t >= HORIZON) {
                if (min - penalty < floor) return null;
                continue;
            }
            if (wallPad > 0) {
                double wd = Math.min(Math.min(us[0], battleField.width - us[0]), Math.min(us[1], battleField.height - us[1]));
                wallShort = Math.max(wallShort, 0.5 * (wallPad - wd));
            }
            double d = Point2D.distance(us[0], us[1], ex, ey);
            min = Math.min(min, d);
            if (min < floor || min - penalty - wallShort < floor) return null;
            sum += d;
        }
        return new double[] {min - hitPenalty(hits) - learnedPenalty(learned) - gfPenalty - wallShort, sum / HORIZON, bent};
    }

    /**
     * RAM-20: whether a ray from {@code (ox, oy)} along the direction {@code (sin, cos)}, between {@code from} and
     * {@code to} px out, passes within {@link #LEARNED_BOX} px of {@code (x, y)} on both axes.
     */
    static boolean crosses(double ox, double oy, double sin, double cos, double from, double to, double x, double y) {
        double lo = Math.max(0, from);
        double hi = to;
        double dx = x - ox;
        double dy = y - oy;
        if (Math.abs(sin) < 1e-9) {
            if (Math.abs(dx) >= LEARNED_BOX) return false;
        } else {
            double a = (dx - LEARNED_BOX) / sin;
            double b = (dx + LEARNED_BOX) / sin;
            lo = Math.max(lo, Math.min(a, b));
            hi = Math.min(hi, Math.max(a, b));
        }
        if (Math.abs(cos) < 1e-9) {
            if (Math.abs(dy) >= LEARNED_BOX) return false;
        } else {
            double a = (dy - LEARNED_BOX) / cos;
            double b = (dy + LEARNED_BOX) / cos;
            lo = Math.max(lo, Math.min(a, b));
            hi = Math.min(hi, Math.max(a, b));
        }
        return lo <= hi;
    }

    /** RAM-5: the closest approach a path loses for the fixed aims that hit it. */
    private double hitPenalty(int bits) {
        if (bits == 0) return 0;
        double cost = 0;
        int i = 0;
        for (double[] s : shots) {
            for (int a = 0; a < 3; a++) {
                if ((bits & (1 << (3 * i + a))) != 0) cost += hitCost;
            }
            i++;
        }
        return cost;
    }

    /**
     * RAM-20: which learned rays of the shots in flight pass through us this tick, nine bits a shot (three rays an
     * aim). A ray is tested as the engine tests a bullet: the stretch it flies this tick against where we stood
     * before this tick's move.
     */
    private long learnedHits(long time, double px, double py) {
        long bits = 0;
        for (int i = 0; i < shotCount; i++) {
            double[] s = shotArray[i];
            double flown = (time - s[0]) * s[3];
            // TIME-14: every point a ray can hit with lies within LEARNED_BOX * sqrt 2 of (px, py) and between
            // flown - speed and flown from the shot's origin; a shot whose stretch misses that ring hits nothing.
            double d = Point2D.distance(s[1], s[2], px, py);
            double reach = LEARNED_BOX * Math.sqrt(2) + REJECT_SLACK;
            if (flown < d - reach || flown - s[3] > d + reach) continue;
            if (flown > 0 && s.length > 7) {
                for (int a = 0; a < ShotModel.TOP; a++) {
                    if (Double.isNaN(s[4 + a])) continue;
                    for (int k = 0; k < 3; k++) {
                        if (crosses(s[1], s[2], s[RAY_BASE + 6 * a + 2 * k], s[RAY_BASE + 6 * a + 2 * k + 1],
                                flown - s[3], flown, px, py)) {
                            bits |= 1L << (9 * i + 3 * a + k);
                        }
                    }
                }
            }
        }
        return bits;
    }

    /**
     * RAM-20: the closest approach a path loses for the learned rays that hit it: {@link #LEARNED_COST} by the
     * aim's weight, half for the aim itself and a quarter for each ray beside it, so that where no path is clear
     * the one furthest from the aims' centres still scores best.
     */
    private double learnedPenalty(long bits) {
        if (bits == 0) return 0;
        double cost = 0;
        int i = 0;
        for (double[] s : shots) {
            if (s.length > 7) {
                for (int a = 0; a < ShotModel.TOP; a++) {
                    for (int k = 0; k < 3; k++) {
                        if ((bits & (1L << (9 * i + 3 * a + k))) != 0) cost += LEARNED_COST * s[7 + a] * (k == 1 ? 0.5 : 0.25);
                    }
                }
            }
            i++;
        }
        return cost;
    }

    /**
     * RAM-5: which of the shots in flight would hit us at {@code (x, y)} on {@code time}, two bits
     * a shot (head-on, linear and, with RAM-11, circular).
     */
    private int hits(double x, double y, long time) {
        int bits = 0;
        for (int i = 0; i < shotCount; i++) {
            double[] s = shotArray[i];
            double flown = (time - s[0]) * s[3];
            // TIME-14: each aim's bullet is flown px from the shot's origin, and a hit is within HIT_BOX * sqrt 2 of
            // (x, y): a shot whose distance misses that by more hits with no aim.
            if (Math.abs(Point2D.distance(s[1], s[2], x, y) - flown) > HIT_BOX * Math.sqrt(2) + REJECT_SLACK) continue;
            if (flown > 0 && s.length <= 7) {
                for (int a = 0; a < 3; a++) {
                    if (Double.isNaN(s[4 + a])) continue;
                    // RAM-17: with a fan, the linear and circular aims are each three rays, the aim and +-FAN.
                    int rays = fan && a > 0 ? 1 : 0;
                    for (int k = -rays; k <= rays; k++) {
                        double angle = s[4 + a] + k * FAN;
                        double bx = s[1] + Math.sin(angle) * flown;
                        double by = s[2] + Math.cos(angle) * flown;
                        if (Math.abs(bx - x) < HIT_BOX && Math.abs(by - y) < HIT_BOX) bits |= 1 << (3 * i + a);
                    }
                }
            }
        }
        return bits;
    }
}
