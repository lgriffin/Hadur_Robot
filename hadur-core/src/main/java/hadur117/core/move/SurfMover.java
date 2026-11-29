package hadur117.core.move;

import hadur117.core.model.*;
import hadur117.core.physics.*;
import hadur117.core.knn.*;
import hadur117.core.gun.*;
import hadur117.core.move.*;

import java.awt.geom.Point2D;
import java.util.*;

/**
 * The duel's wave surfing: each tick, decides where to drive so that the enemy's next
 * bullets are least likely to hit us, and writes the body's turn, distance and speed into
 * the orders.
 *
 * <p><b>Where it sits in the tick.</b> {@code HadurCore} calls {@link #move} once a duel
 * tick, after {@link MoveController} has broken passed waves and updated the bullet shadows,
 * or {@link #ram} instead while the enemy is disabled (END-2). The distance policy sets
 * {@link #setDesiredDistance} every tick (DIST-1, END-1) and the movement flavour sets
 * {@link #setMode} (MOVE-2). With no firing wave in the air it orbits the enemy.</p>
 *
 * <p><b>How a wave is surfed.</b> For the first surfable wave, each option (orbit
 * counter-clockwise, stop, orbit clockwise, or in go-to mode a spread of stop points) is
 * simulated tick by tick with the engine's own movement rules ({@link MovementPredictor})
 * until the wave passes our centre. The states in which the wave is crossing us give the
 * precise intersection: the firing angles that would hit us. Its danger is the views'
 * score there ({@link MoveController#getDangerScore}, which counts only the part our
 * bullets do not shadow, MOVE-1 and MOVE-3), times the bullet's damage, over the ticks until impact, and scaled by whether
 * the move takes us closer to the enemy. With two waves to surf, the second wave's best
 * option from where the first leaves us is added, so the choice for the first wave does not
 * corner us for the next. The cheapest option wins.</p>
 *
 * <p><b>Orbit and distance.</b> Each orbit heads perpendicular to the line from the enemy,
 * bent by an attack angle toward the enemy when we are further than the desired distance
 * and away when nearer, capped at 0.45 pi. Near a wall the heading is wall-smoothed: turned
 * along the wall, keeping the orbit's direction, so neither the prediction nor the drive
 * heads into it.</p>
 *
 * <p>Angles are radians on Robocode's compass (0 north, clockwise); distances in px; times
 * in ticks. {@link SurfOption#direction} is +1 for clockwise, -1 for counter-clockwise, as
 * seen from above with y up. State kept between ticks is the option and destination
 * chosen for the wave being surfed, so the choice does not flicker; it resets when a new wave
 * is surfed and at each round.</p>
 */
public class SurfMover {

    /** 1.20's fixed distance; the distance policy moves it from S5 (DIST-1, END-1). */
    public static final double DEFAULT_DISTANCE = 650.0;
    /**
     * Wall smoothing's reach, in px, for the surf's and the orbit's heading: the heading is
     * turned until a point this far along it stays 18 px (half a robot) inside the field.
     */
    private static final double WALL_STICK = 160.0;
    /** Wall smoothing's reach, in px, when predicting an orbit's escape point. */
    private static final double MEA_WALL_STICK = 100.0;
    /**
     * The base of the distancing factor {@code base^(d0 / d1) / base}: 1 when a move keeps
     * the distance to the source, above 1 when it closes in, below 1 when it backs off.
     */
    private static final double DISTANCING_DANGER_BASE = 2.5;
    /** The largest attack angle, in radians: 0.45 pi, 81 degrees off perpendicular. */
    private static final double MAX_ATTACK_ANGLE = Math.PI * 0.45;
    /**
     * MOVE-79: with a hard pin, the attack angles' gain on the relative distance error, for the
     * surf and the no-wave orbit alike (the soft pin's are 0.6 and 1.65).
     */
    static final double HARD_PIN_GAIN = 3.0;
    /**
     * MOVE-79: with a hard pin, the px of change in the error to the pin that scales a wave's
     * danger by {@link #DISTANCING_DANGER_BASE}: moving this far toward the pin divides it by 2.5.
     */
    static final double HARD_PIN_SCALE = 40.0;

    private final BattleField battleField;
    private final MovementPredictor predictor;

    /** The way round the three-option surf went last; a stop keeps it, for its smoothing side. */
    private SurfOption lastSurfOption = SurfOption.CLOCKWISE;
    /** The orbit destination chosen for the wave being surfed; null while stopped or unset. */
    private Point2D.Double lastSurfDestination;
    /** The point a stop steers toward, fixed from the first tick the stop was chosen. */
    private Point2D.Double stopDestination;
    /** This tick's danger for each of the three options. */
    private final Map<SurfOption, Double> surfOptionDangers = new HashMap<>();
    /** This tick's destination for each of the three options, on the first wave. */
    private final Map<SurfOption, Point2D.Double> surfOptionDestinations = new HashMap<>();
    /** The wave surfed last tick; a different one resets the destinations and the cache. */
    private Wave lastWaveSurfed;
    /** AES-1: whether each wave's first three-option rating is recorded (bench builds only; off by default). */
    private boolean aesRecord;
    /** AES-1: while an option is rated for the record, where its first wave's terms go; else null. */
    private double[] aesCapture;
    /** AES-1: records made since the last {@link #drainAesRecords}. */
    private final List<String> aesRecords = new ArrayList<>();
    /** ORACLE-1: whether each wave's first three-option rating also records the views' neighbours (bench builds only; off by default). */
    private boolean oracleRecord;
    /** ORACLE-1: records made since the last {@link #drainOracleRecords}. */
    private final List<String> oracleRecords = new ArrayList<>();
    /** SKEY-1: whether each wave's first three-option rating also records the wave's surf key (bench builds only; off by default). */
    private boolean surfKeyRecord;
    /** SKEY-1: records made since the last {@link #drainSurfKeyRecords}. */
    private final List<String> surfKeyRecords = new ArrayList<>();
    /** SKEY-1: the surf sample's feature space, of which the hit views' space is the first nine values. */
    private final FlattenerFormula surfKeyFormula = new FlattenerFormula();
    /** DODGE-6: the shot-dodge planner, or null while it is off (the default). */
    private ShotDodgePlanner dodgePlanner;
    /** DODGE-6: the enemy's last scanned state, for the planner's distance term; null when unknown. */
    private RobotState dodgeEnemy;
    /** DODGE-6: the ticks the planner drove this round. */
    private int dodgePlanTicks;

    /** DODGE-6: the ticks the planner drove this round, for the DP record. */
    public int dodgePlanTicks() {
        return dodgePlanTicks;
    }

    /**
     * MOVE-47: the steady orbit. The three-option surf never takes the stop and keeps its way
     * round unless the other way is under {@link #ORBIT_REVERSE_SHARE} of its danger, so a
     * known bullet or a wall still turns it.
     *
     * @param on true against an opponent the table names with a steady-orbit line
     */
    public void setSteadyOrbit(boolean on) {
        steadyOrbit = on;
    }

    /**
     * MOVE-83: the flight-end tie-break. Among the options whose danger is within {@code margin}
     * (a share of the least danger) of the best, the surf takes the one whose first wave ends
     * furthest, in angle from the wave's source, from where the enemy's linear and circular aims
     * send that wave's bullet. NaN turns it off (the default).
     *
     * @param margin the share, 0 to 1, or NaN
     */
    public void setFlightEndMargin(double margin) {
        flightEndMargin = margin;
    }

    /** MOVE-83: the flight-end tie-break's margin, NaN when off. */
    public double flightEndMargin() {
        return flightEndMargin;
    }

    /** MOVE-83: the flight-end tie-break's margin, NaN when off. */
    private double flightEndMargin = Double.NaN;

    /**
     * MOVE-84: the mid-flight reversal. Besides the three options, the surf rates going on the
     * current way round for {@link #MID_REVERSE_TICKS} ticks and then turning round until the
     * first wave passes; when the best such plan's danger is under {@code share} of the best
     * option's, it keeps the current way this tick (the plan is rated again next tick, so the
     * turn comes when the danger says). NaN turns it off (the default).
     *
     * @param share the share, above 0 and at most 1, or NaN
     */
    public void setMidReverseShare(double share) {
        midReverseShare = share;
    }

    /** MOVE-84: the mid-flight reversal's share, NaN when off. */
    public double midReverseShare() {
        return midReverseShare;
    }

    /** MOVE-84: the mid-flight reversal's share, NaN when off. */
    private double midReverseShare = Double.NaN;

    /**
     * MOVE-85: the linear and circular price. Each wave's danger gains {@code price} times how
     * near the hit range at its flight end lies to the enemy's linear and circular aims
     * ({@link #linCirNearness}), so a run those aims would follow costs what they would hit.
     * The price is the robot's linear and circular share of fire times a weight. NaN turns it
     * off (the default).
     *
     * @param price the price, above 0 and at most 1, or NaN
     */
    public void setLinCirPrice(double price) {
        linCirPrice = price;
    }

    /** MOVE-85: the linear and circular price, NaN when off. */
    public double linCirPrice() {
        return linCirPrice;
    }

    /** MOVE-85: the linear and circular price, NaN when off. */
    private double linCirPrice = Double.NaN;

    /**
     * MOVE-85: how near a hit range lies to the nearest linear or circular aim (every lag): 1 when
     * an aim falls inside it, falling straight to 0 at a full range's width outside it.
     *
     * @param angle the hit range's centre, absolute radians
     * @param bandwidth its half width, radians
     * @param aims the wave's {@link SimpleAims#angles}, or null
     * @return the nearness, 0 to 1, or NaN when no aim is known
     */
    static double linCirNearness(double angle, double bandwidth, double[] aims) {
        double clear = aimClearance(new PlanInterval(null, angle - bandwidth, angle + bandwidth, 0), aims);
        if (Double.isNaN(clear)) return Double.NaN;
        if (clear <= 0) return 1;
        double width = Math.max(2 * bandwidth, 1e-6);
        return Math.max(0, 1 - clear / width);
    }
    /** MOVE-84: the ticks into the first wave's leg at which a mid-flight reversal plan turns round. */
    static final int[] MID_REVERSE_TICKS = {4, 8, 12, 16, 22};
    /** MOVE-84: the tick of the first wave's leg at which checkDanger's orbit turns round; -1 never. */
    private int splitAt = -1;
    /** MOVE-84: the ticks this round on which the mid-flight reversal plan drove. */
    private int midReverseTicks;

    /** MOVE-84: the ticks this round the mid-flight reversal plan drove. */
    public int midReverseTicks() {
        return midReverseTicks;
    }

    /**
     * MOVE-84: whether the best mid-flight reversal plan beats the options: its danger is under
     * {@code share} times the least of theirs.
     */
    static boolean takeMidReverse(double splitBest, double optionsBest, double share) {
        return splitBest < share * optionsBest;
    }

    /**
     * MOVE-83: how far {@code leg}, the range of firing angles that would hit us at the wave's
     * flight end, lies from the nearest linear or circular aim (every lag), radians: the angle
     * from the aim to the range's nearer edge, negative when the aim falls inside it.
     *
     * @param leg the first wave's interval for one option, or null
     * @param aims the wave's {@link SimpleAims#angles}, or null
     * @return the clearance, or NaN when either is missing or no aim is known
     */
    static double aimClearance(PlanInterval leg, double[] aims) {
        if (leg == null || aims == null || aims.length < SimpleAims.COUNT) return Double.NaN;
        double centre = (leg.low + leg.high) / 2, half = (leg.high - leg.low) / 2;
        double least = Double.NaN;
        for (int lag = 0; lag < SimpleAims.LAGS; lag++) {
            for (int type : new int[] {SimpleAims.LINEAR, SimpleAims.CIRCULAR}) {
                double a = aims[lag * SimpleAims.TYPES + type];
                if (Double.isNaN(a)) continue;
                double c = Math.abs(Angles.normalRelativeAngle(a - centre)) - half;
                if (Double.isNaN(least) || c < least) least = c;
            }
        }
        return least;
    }

    /**
     * MOVE-83: the option taken once the flight-end tie-break has looked at the options near the
     * best: those whose danger is at most the least danger times {@code 1 + margin}. Of them, the
     * one with the greatest clearance; {@code pick} when it is among the greatest, or when any of
     * them has no clearance.
     *
     * @param dangers each option's danger, by ordinal
     * @param clearances each option's {@link #aimClearance}, by ordinal
     * @param pick the option the usual rule took
     * @param margin the share
     * @return the option taken
     */
    static SurfOption flightEndTie(double[] dangers, double[] clearances, SurfOption pick, double margin) {
        double best = Double.POSITIVE_INFINITY;
        for (double d : dangers) best = Math.min(best, d);
        if (!(best >= 0) || Double.isInfinite(best)) return pick;
        double bar = best * (1 + margin) + 1e-12;
        SurfOption take = pick;
        double takeClear = dangers[pick.ordinal()] <= bar ? clearances[pick.ordinal()] : Double.NEGATIVE_INFINITY;
        for (SurfOption o : SurfOption.values()) {
            if (dangers[o.ordinal()] > bar) continue;
            double c = clearances[o.ordinal()];
            if (Double.isNaN(c)) return pick;
            if (c > takeClear) {
                take = o;
                takeClear = c;
            }
        }
        return take;
    }

    /** MOVE-47: whether the steady orbit is on. */
    public boolean steadyOrbit() {
        return steadyOrbit;
    }

    /**
     * MOVE-47: the choice between the three options' dangers, with the steady orbit's rule when
     * {@code steady}: no stop, and a reversal only when the other way round is under
     * {@link #ORBIT_REVERSE_SHARE} of the current way's danger.
     *
     * @return the option taken
     */
    static SurfOption choose(double ccw, double stop, double cw, SurfOption current, boolean steady) {
        if (!steady) {
            if (stop <= ccw && stop <= cw) return SurfOption.STOP;
            return cw < ccw ? SurfOption.CLOCKWISE : SurfOption.COUNTER_CLOCKWISE;
        }
        SurfOption way = current == SurfOption.CLOCKWISE ? SurfOption.CLOCKWISE : SurfOption.COUNTER_CLOCKWISE;
        double here = way == SurfOption.CLOCKWISE ? cw : ccw;
        double there = way == SurfOption.CLOCKWISE ? ccw : cw;
        if (there < ORBIT_REVERSE_SHARE * here) {
            return way == SurfOption.CLOCKWISE ? SurfOption.COUNTER_CLOCKWISE : SurfOption.CLOCKWISE;
        }
        return way;
    }

    /** MOVE-47: the other way round must be under this share of the current way's danger to reverse. */
    static final double ORBIT_REVERSE_SHARE = 0.5;
    private boolean steadyOrbit;

    /**
     * DODGE-6: whether the shot-dodge planner ({@link ShotDodgePlanner}) drives the surfed ticks
     * the tick budget allows go-to on, while the duel's dodger has an expert. With it on, the
     * three-option surf leaves DODGE-2's danger out and keeps its views. Off by default.
     *
     * @param on whether the planner is used
     */
    public void setDodgePlanner(boolean on) {
        this.dodgePlanner = on ? new ShotDodgePlanner(battleField, predictor) : null;
        if (dodgePlanner != null) dodgePlanner.setHardPin(hardPin);
    }

    /** DODGE-6: the enemy's last scanned state for the planner; null when unknown. */
    public void setDodgeEnemy(RobotState enemy) {
        this.dodgeEnemy = enemy;
    }

    /** The distance, in px, the attack angles steer toward. */
    private double desiredDistance = DEFAULT_DISTANCE;
    /** MOVE-79: whether {@link #desiredDistance} is a hard pin, which the danger and the attack angles hold to. */
    private boolean hardPin;
    /** The surf mode for the wave being surfed, and the one the next wave starts with (MOVE-2). */
    private Mode mode = Mode.OPTIONS;
    private Mode nextMode = Mode.OPTIONS;
    /** Go-to surfing: the point chosen on the last tick, for the SD record. */
    private Point2D.Double goToPoint;
    /** RAM-1: while true, the no-wave orbit takes the side it would otherwise not have. */
    private boolean rammerActive;
    /** MOVE-8: the interval the last {@link #waveDanger} scored; null when it had no intersection. */
    private PlanInterval lastLeg;
    /** MOVE-8: the intervals of the last {@link #checkDanger} leg and the best legs after it, nearest wave first. */
    private List<PlanInterval> lastChain = List.of();
    /** MOVE-8: this tick's plan for each of the three options, from {@link #lastChain}. */
    private final Map<SurfOption, List<PlanInterval>> surfOptionChains = new HashMap<>();

    /**
     * A surf on {@code battleField}, in the three-option mode, at {@link #DEFAULT_DISTANCE}.
     *
     * @param battleField the field, for wall smoothing
     * @param predictor the engine's movement rules, for predicting each option
     */
    public SurfMover(BattleField battleField, MovementPredictor predictor) {
        this.battleField = battleField;
        this.predictor = predictor;
    }

    /**
     * The distance the surf's and the orbit's attack angles steer toward. The distance
     * policy keeps it in [400, 650] px (DIST-1) and sets 150 px to finish (END-1); this
     * class takes whatever it is given.
     *
     * @param desiredDistance the target distance, in px
     */
    public void setDesiredDistance(double desiredDistance) {
        this.desiredDistance = desiredDistance;
    }

    /**
     * MOVE-79: whether the desired distance is a hard pin. While it is, each wave's danger is
     * scaled for the move's change in error to the pin ({@link #hardPinFactor}) in place of the
     * distancing factor, and the attack angles use {@link #HARD_PIN_GAIN}. Off by default.
     *
     * @param hardPin true to hold the desired distance hard
     */
    public void setHardPin(boolean hardPin) {
        this.hardPin = hardPin;
        if (dodgePlanner != null) dodgePlanner.setHardPin(hardPin);
    }

    /**
     * AES-1: whether each wave's first three-option rating is recorded (see {@link AesRecord}).
     * The rating is then made without the cutoff, so every option's total is whole; the
     * option taken is the same, since the cutoff only skips options already worse.
     */
    public void setAesRecord(boolean on) {
        this.aesRecord = on;
    }

    /** AES-1: the records made since the last call, oldest first; the list is then emptied. */
    public List<String> drainAesRecords() {
        if (aesRecords.isEmpty()) return List.of();
        List<String> out = new ArrayList<>(aesRecords);
        aesRecords.clear();
        return out;
    }

    /**
     * ORACLE-1 (K0): whether each wave's first three-option rating also prints an {@link OracleRecord}
     * with every danger view's neighbours on the wave, for the enemy-gun oracle. Read-only on the
     * views and on the surf: the option taken is the same with it on or off.
     */
    public void setOracleRecord(boolean on) {
        this.oracleRecord = on;
    }

    /**
     * SKEY-1 (measurement): whether each wave's first three-option rating also prints an {@code SKN}
     * record with the wave's surf key, the {@link FlattenerFormula} point whose first nine values are
     * the {@link MoveFormula} point the hit views search on, for the per-opponent surf-key fit
     * ({@code data/tools/surf_key_fit.py}). Read-only: the option taken is the same with it on or off.
     *
     * @param on true to record
     */
    public void setSurfKeyRecord(boolean on) {
        this.surfKeyRecord = on;
    }

    /** SKEY-1: the records made since the last call, oldest first; the list is then emptied. */
    public List<String> drainSurfKeyRecords() {
        if (surfKeyRecords.isEmpty()) return List.of();
        List<String> out = new ArrayList<>(surfKeyRecords);
        surfKeyRecords.clear();
        return out;
    }

    /** ORACLE-1: the records made since the last call, oldest first; the list is then emptied. */
    public List<String> drainOracleRecords() {
        if (oracleRecords.isEmpty()) return List.of();
        List<String> out = new ArrayList<>(oracleRecords);
        oracleRecords.clear();
        return out;
    }

    /** The target distance, in px, last set. */
    public double desiredDistance() {
        return desiredDistance;
    }

    /**
     * How to pick where to be when a wave breaks. The mode changes only when a new wave is
     * surfed (MOVE-2's "at the next surfable wave"), never under a wave half-dodged.
     */
    public enum Mode {
        /** 1.20's three options: orbit counter-clockwise, stop, orbit clockwise. */
        OPTIONS,
        /** Go-to surfing: a spread of stop points along both orbits; drive to the safest. */
        GO_TO
    }

    /**
     * The mode for the next wave surfed (MOVE-2's "at the next surfable wave"); the wave
     * being surfed keeps its mode.
     *
     * @param mode the new mode
     */
    public void setMode(Mode mode) {
        this.nextMode = mode;
    }

    /** The mode surfing the current wave. */
    public Mode mode() {
        return mode;
    }

    /**
     * RAM-1: while active, the no-wave orbit ({@link #orbit}) picks the side it would
     * otherwise reject, rather than whichever wall-smoothed heading points more directly
     * away from the enemy. A charging rammer rarely leaves a real firing wave to surf, so
     * only the plain orbit is affected.
     *
     * @param active whether the rammer response is active this tick
     */
    public void setRammerActive(boolean active) {
        this.rammerActive = active;
    }

    /**
     * END-2: drive straight at the enemy at full speed, front or back first, whichever needs
     * less turning. A disabled robot cannot shoot, so there is nothing to surf.
     *
     * @param orders the orders to write the drive into
     * @param myState our state this tick
     * @param enemyLocation the enemy's last known position, in px
     */
    public void ram(BotOrders.Builder orders, RobotState myState, Point2D.Double enemyLocation) {
        orders.maxVelocity(8.0);
        DiaUtils.setBackAsFront(orders, myState.heading,
            DiaUtils.absoluteBearing(myState.location, enemyLocation));
        // A surf resumed after ramming starts fresh.
        if (dodgePlanner != null) dodgePlanner.reset();
        lastSurfDestination = null;
        stopDestination = null;
    }

    /** Forgets the wave surfed and its destinations; the mode and distance are kept. */
    public void initRound() {
        lastSurfDestination = null;
        stopDestination = null;
        lastWaveSurfed = null;
        goToPoint = null;
        rammerActive = false;
        if (dodgePlanner != null) dodgePlanner.reset();
        dodgePlanTicks = 0;
        midReverseTicks = 0;
    }

    /**
     * DODGE-6: lets the planner, when on, drive this tick outside the surf (RAM-2's escape asks it first).
     *
     * @return whether the planner wrote the orders; false leaves them untouched
     */
    public boolean tryDodgePlan(BotOrders.Builder orders, RobotState myState, MoveController moveCtrl,
                                boolean goToAllowed) {
        if (dodgePlanner == null || !goToAllowed) return false;
        if (dodgePlanner.surf(orders, myState, moveCtrl, moveCtrl.shotDodger(), dodgeEnemy, desiredDistance)) {
            dodgePlanTicks++;
            return true;
        }
        dodgePlanner.reset();
        return false;
    }

    /**
     * Surfs the first surfable wave (and {@code wavesToSurf - 1} behind it), or orbits when
     * there is none. {@code goToAllowed} is false while the tick budget is short (TIME-1):
     * go-to surfing then falls back to the three options.
     *
     * @param orders the orders to write the drive into
     * @param myState our state this tick
     * @param moveCtrl the waves and danger views
     * @param enemyLocation the enemy's last known position, in px, for orbiting
     * @param wavesToSurf how many waves to look ahead: 2 at full computation, 1 when the
     *     tick budget is short (TIME-1)
     * @param goToAllowed whether go-to surfing may run this tick
     */
    public void move(BotOrders.Builder orders, RobotState myState,
                     MoveController moveCtrl, Point2D.Double enemyLocation,
                     int wavesToSurf, boolean goToAllowed) {
        Wave surfWave = moveCtrl.findSurfableWave(0, myState);
        if (surfWave == null) {
                // DODGE-6: with no wave, the planner keeps a close enemy away while the dodger has its gun.
            if (dodgePlanner != null && goToAllowed && dodgePlanner.surf(orders, myState, moveCtrl,
                    moveCtrl.shotDodger(), dodgeEnemy, desiredDistance)) {
                dodgePlanTicks++;
                return;
            }
            if (dodgePlanner != null) dodgePlanner.reset();
            orbit(orders, myState.heading, myState.location, enemyLocation);
            return;
        }
        // DODGE-6: the planner, when on, takes the tick while the dodger has an expert for the wave.
        if (dodgePlanner != null) {
            if (goToAllowed && dodgePlanner.surf(orders, myState, moveCtrl, moveCtrl.shotDodger(),
                    dodgeEnemy, desiredDistance)) {
                dodgePlanTicks++;
                        lastWaveSurfed = null;
                lastSurfDestination = null;
                stopDestination = null;
                return;
            }
            dodgePlanner.reset();
        }
        // The mode changes only between waves, never under a wave half-dodged (MOVE-2).
        if (surfWave != lastWaveSurfed) mode = nextMode;
        if (mode == Mode.GO_TO && goToAllowed) {
            goToSurf(orders, myState, moveCtrl, surfWave, wavesToSurf);
        } else {
            surf(orders, myState, moveCtrl, surfWave, wavesToSurf);
        }
    }

    /**
     * {@link #move(BotOrders.Builder, RobotState, MoveController, Point2D.Double, int, boolean)}
     * with go-to surfing allowed.
     *
     * @param orders the orders to write the drive into
     * @param myState our state this tick
     * @param moveCtrl the waves and danger views
     * @param enemyLocation the enemy's last known position, in px
     * @param wavesToSurf how many waves to look ahead
     */
    public void move(BotOrders.Builder orders, RobotState myState,
                     MoveController moveCtrl, Point2D.Double enemyLocation,
                     int wavesToSurf) {
        move(orders, myState, moveCtrl, enemyLocation, wavesToSurf, true);
    }

    /**
     * With no wave to surf: full speed round the enemy, on whichever side's wall-smoothed
     * heading points more directly away from it.
     */
    private void orbit(BotOrders.Builder orders, double heading, Point2D.Double myLocation,
                       Point2D.Double enemyLocation) {
        orders.maxVelocity(8.0);
        // The bearing from the enemy to us: the "straight away" direction.
        double orbitAbsBearing = DiaUtils.absoluteBearing(enemyLocation, myLocation);
        double retreatAngle = orbitAttackAngle(myLocation.distance(enemyLocation));

        // Perpendicular to that bearing plus the attack angle, on each side. A positive attack
        // angle (too far) turns both headings toward the enemy, a negative one away from it.

        double ccwAngle = orbitAbsBearing + SurfOption.COUNTER_CLOCKWISE.direction
            * (Math.PI / 2 + retreatAngle);
        ccwAngle = battleField.wallSmoothing(myLocation, ccwAngle,
            SurfOption.COUNTER_CLOCKWISE.direction, WALL_STICK);

        double cwAngle = orbitAbsBearing + SurfOption.CLOCKWISE.direction
            * (Math.PI / 2 + retreatAngle);
        cwAngle = battleField.wallSmoothing(myLocation, cwAngle,
            SurfOption.CLOCKWISE.direction, WALL_STICK);

        // Take the side whose heading, after wall smoothing, stays closer to straight away
        // from the enemy (a wall bends a heading toward it); ties go counter-clockwise.
        // RAM-1: while the rammer response is active, take the other side instead, so a
        // charging enemy meets a less predictable path than the same side every tick.
        boolean clockwise = Math.abs(Angles.normalRelativeAngle(cwAngle - orbitAbsBearing))
            < Math.abs(Angles.normalRelativeAngle(ccwAngle - orbitAbsBearing));
        if (rammerActive) clockwise = !clockwise;
        if (clockwise) {
            lastSurfOption = SurfOption.CLOCKWISE;
            DiaUtils.setBackAsFront(orders, heading, cwAngle);
        } else {
            lastSurfOption = SurfOption.COUNTER_CLOCKWISE;
            DiaUtils.setBackAsFront(orders, heading, ccwAngle);
        }
    }

    /**
     * The three-option surf: rates orbiting counter-clockwise, stopping and orbiting
     * clockwise against the waves ahead, and drives the cheapest. A stop wins ties, then
     * counter-clockwise over clockwise.
     */
    private void surf(BotOrders.Builder orders, RobotState myState,
                      MoveController moveCtrl, Wave surfWave, int wavesToSurf) {
        // A new wave: its neighbours differ and last wave's destinations no longer apply.
        if (surfWave != lastWaveSurfed) {
            moveCtrl.clearNeighborCache();
            lastWaveSurfed = surfWave;
            lastSurfDestination = null;
            stopDestination = null;
        }

        boolean goingClockwise = lastSurfOption == SurfOption.CLOCKWISE;
        // AES-1: the wave's first rating is recorded, with every option's terms.
        double[][] captures = null;
        if (aesRecord && !moveCtrl.hasOptions(surfWave)) {
            captures = new double[SurfOption.values().length][];
            for (int o = 0; o < captures.length; o++) captures[o] = AesRecord.capture(moveCtrl.viewCount());
        }
        // MOVE-83: the tie-break compares whole totals, so no option is cut off.
        boolean flightEnd = !Double.isNaN(flightEndMargin);
        updateSurfDangers(myState, moveCtrl, wavesToSurf, goingClockwise,
            captures != null || flightEnd, captures);

        double ccwDanger = surfOptionDangers.getOrDefault(SurfOption.COUNTER_CLOCKWISE, 0.0);
        double stopDanger = surfOptionDangers.getOrDefault(SurfOption.STOP, 0.0);
        double cwDanger = surfOptionDangers.getOrDefault(SurfOption.CLOCKWISE, 0.0);

        SurfOption pick = choose(ccwDanger, stopDanger, cwDanger, lastSurfOption, steadyOrbit);
        // MOVE-84: going on this way and turning round mid-flight, rated at a few turn ticks.
        if (!Double.isNaN(midReverseShare) && lastSurfOption != SurfOption.STOP) {
            double optionsBest = Math.min(ccwDanger, Math.min(stopDanger, cwDanger));
            double splitBest = Double.POSITIVE_INFINITY;
            for (int k : MID_REVERSE_TICKS) {
                splitAt = k;
                double d = checkDanger(myState, moveCtrl, myState, lastSurfOption,
                    goingClockwise, 0, wavesToSurf, Double.POSITIVE_INFINITY, new RobotStateLog());
                splitAt = -1;
                splitBest = Math.min(splitBest, d);
            }
            if (takeMidReverse(splitBest, optionsBest, midReverseShare)) {
                pick = lastSurfOption;
                midReverseTicks++;
            }
        }
        if (flightEnd) {
            SurfOption[] all = SurfOption.values();
            double[] dangers = new double[all.length];
            double[] clearances = new double[all.length];
            double[] aims = surfWave.simpleAims();
            for (SurfOption o : all) {
                // The steady orbit (MOVE-47) never stops.
                dangers[o.ordinal()] = steadyOrbit && o == SurfOption.STOP ? Double.POSITIVE_INFINITY
                    : surfOptionDangers.getOrDefault(o, 0.0);
                List<PlanInterval> c = surfOptionChains.getOrDefault(o, List.of());
                clearances[o.ordinal()] = c.isEmpty() || c.get(0).wave != surfWave ? Double.NaN
                    : aimClearance(c.get(0), aims);
            }
            pick = flightEndTie(dangers, clearances, pick, flightEndMargin);
        }
        boolean takeStop = pick == SurfOption.STOP;
        boolean takeClockwise = pick == SurfOption.CLOCKWISE;

        Point2D.Double surfDest;
        SurfOption chosen;
        if (takeStop) {
            chosen = SurfOption.STOP;
            // Stop: speed 0, still turned toward the last orbit's destination. The point is
            // fixed while the stop lasts, so the stop predicted next tick is the same stop.
            if (stopDestination == null) {
                stopDestination = surfOptionDestinations.get(lastSurfOption);
            }
            surfDest = stopDestination;
            orders.maxVelocity(0.0);
            lastSurfDestination = null;
        } else {
            orders.maxVelocity(8.0);
            lastSurfOption = takeClockwise
                ? SurfOption.CLOCKWISE : SurfOption.COUNTER_CLOCKWISE;
            chosen = lastSurfOption;
            lastSurfDestination = surfOptionDestinations.get(lastSurfOption);
            surfDest = lastSurfDestination;
            stopDestination = null;
        }

        // MOVE-8: the plan just chosen, for the gun to read.
        moveCtrl.publishPlan(surfOptionChains.getOrDefault(chosen, List.of()));
        // MOVE-10: what each option planned on this wave, for the hit forensics.
        PlanInterval[] firsts = new PlanInterval[SurfOption.values().length];
        for (SurfOption o : SurfOption.values()) {
            List<PlanInterval> c = surfOptionChains.getOrDefault(o, List.of());
            if (!c.isEmpty() && c.get(0).wave == surfWave) firsts[o.ordinal()] = c.get(0);
        }
        boolean first = moveCtrl.publishOptions(firsts, chosen.ordinal());
        if (first && captures != null) {
            SurfOption[] all = SurfOption.values();
            boolean[] present = new boolean[all.length];
            double[] totals = new double[all.length];
            for (SurfOption o : all) {
                present[o.ordinal()] = firsts[o.ordinal()] != null;
                totals[o.ordinal()] = surfOptionDangers.getOrDefault(o, Double.NaN);
            }
            aesRecords.add(AesRecord.line(surfWave, chosen.ordinal(), moveCtrl.viewCount(),
                present, totals, captures));
        }

        // ORACLE-1: the views' neighbours on the wave, once, at the same first rating.
        if (first && oracleRecord) {
            oracleRecords.add(OracleRecord.line(surfWave, chosen.ordinal(), firsts,
                moveCtrl.viewCount(), moveCtrl.oracleNeighbours(surfWave)));
        }

        // SKEY-1: the wave's surf key, once, at the same first rating.
        if (first && surfKeyRecord) {
            surfKeyRecords.add(SurfKeyRecord.line(surfWave, surfKeyFormula.dataPointFromWave(surfWave)));
        }

        // Drive the same way the prediction did: toward the destination, wall-smoothed on
        // the orbit's side, reversing rather than turning more than 90 degrees.
        double goAngle = DiaUtils.absoluteBearing(myState.location, surfDest);
        goAngle = battleField.wallSmoothing(myState.location, goAngle,
            lastSurfOption.direction, WALL_STICK);
        DiaUtils.setBackAsFront(orders, myState.heading, goAngle);
    }

    /**
     * Rates the three options from where we stand. Each option's total is passed on as the
     * cutoff for the next, so an option already worse than the best so far is not looked
     * at beyond its first wave; with {@code complete} (MOVE-14) none is cut off, so every
     * option's total is whole. With {@code captures} (AES-1, one per option by ordinal), each
     * option's first-wave terms are written to its capture.
     */
    private void updateSurfDangers(RobotState myState, MoveController moveCtrl,
                                    int wavesToSurf, boolean goingClockwise, boolean complete,
                                    double[][] captures) {
        double bestDanger = Double.POSITIVE_INFINITY;
        for (SurfOption option : SurfOption.values()) {
            // AES-1: the first wave's terms go to this option's capture, if recording.
            aesCapture = captures == null ? null : captures[option.ordinal()];
            double danger = checkDanger(myState, moveCtrl, myState, option,
                goingClockwise, 0, wavesToSurf, bestDanger, new RobotStateLog());
            aesCapture = null;
            surfOptionDangers.put(option, danger);
            surfOptionChains.put(option, lastChain);
            if (!complete) bestDanger = Math.min(bestDanger, danger);
        }
    }

    /**
     * The danger of taking {@code option} against the {@code surfWaveIndex}-th surfable wave
     * from {@code startState}, plus (while {@code surfWaveIndex + 1 < numWaves} and this
     * wave's danger is under {@code cutoff}) the least danger of the three options against
     * the next wave from where this one leaves us.
     *
     * <p>The drive is simulated tick by tick toward the option's destination, at full speed
     * (or 0 for a stop), until the wave reaches our centre. From the first tick the wave's
     * front touches our hit box, the states are also played forward as if we braked there,
     * until the wave has wholly passed: those are the states the wave can hit, and their
     * precise intersection is what {@link #waveDanger} scores.</p>
     *
     * @param myState our real state now, which fixes which waves are surfable and their
     *     time to impact
     * @param moveCtrl the waves and danger views
     * @param startState where this leg of the prediction starts
     * @param option the option to simulate
     * @param prevClockwise the orbit side a stop is smoothed along
     * @param surfWaveIndex which surfable wave, 0 the first
     * @param numWaves how many waves to look ahead in all
     * @param cutoff the best total so far; the next wave is skipped when this one alone is
     *     not below it
     * @param predictedLog the states predicted on earlier legs, to replay against a later
     *     wave that was already crossing us during them; this leg's states are added to it
     * @return the danger, 0 when there is no such wave or it has already passed
     */
    double checkDanger(RobotState myState, MoveController moveCtrl,
                       RobotState startState, SurfOption option,
                       boolean prevClockwise, int surfWaveIndex,
                       int numWaves, double cutoff, RobotStateLog predictedLog) {
        // MOVE-8: nothing planned on this wave unless the leg below scores it.
        lastChain = List.of();
        Wave surfWave = moveCtrl.findSurfableWave(surfWaveIndex, myState);
        if (surfWave == null) return 0;

        List<RobotState> dangerStates = new ArrayList<>();
        Wave.WavePosition startPos = surfWave.checkWavePosition(startState);

        // A later wave may already be crossing us before this leg starts: the states from
        // the earlier legs in which it was breaking count against it too.
        if (surfWaveIndex > 0 && startPos != Wave.WavePosition.MIDAIR) {
            dangerStates.addAll(replaySurfStates(surfWave, predictedLog));
        }
        if (startPos == Wave.WavePosition.GONE && dangerStates.isEmpty()) {
            return 0;
        }

        // A stop keeps the side it was on (for wall smoothing and its destination); an
        // orbit takes its own.
        boolean predictClockwise = option == SurfOption.STOP
            ? prevClockwise : (option == SurfOption.CLOCKWISE);
        SurfOption smoothOption = option == SurfOption.STOP
            ? (predictClockwise ? SurfOption.CLOCKWISE : SurfOption.COUNTER_CLOCKWISE)
            : option;
        double maxVelocity = option == SurfOption.STOP ? 0 : 8.0;

        // The destination: a stop already under way keeps its point; otherwise the precise
        // escape point for this side (see surfDestination).
        Point2D.Double surfDest;
        if (surfWaveIndex == 0 && option == SurfOption.STOP && stopDestination != null) {
            surfDest = stopDestination;
        } else {
            surfDest = surfDestination(surfWave, surfWaveIndex, startState, smoothOption);
        }
        if (surfWaveIndex == 0) {
            surfOptionDestinations.put(option, surfDest);
        }

        RobotState predicted = startState;
        RobotState passedState = startState;
        boolean wavePassed = false;
        boolean waveHit = false;
        // MOVE-84: on the first wave of a mid-flight reversal plan, the orbit turns round after splitAt ticks.
        int splitTicks = surfWaveIndex == 0 && option != SurfOption.STOP ? splitAt : -1;
        int ticks = 0;

        do {
            if (ticks++ == splitTicks && !waveHit) {
                predictClockwise = !predictClockwise;
                smoothOption = predictClockwise ? SurfOption.CLOCKWISE : SurfOption.COUNTER_CLOCKWISE;
                surfDest = surfDestination(surfWave, surfWaveIndex, predicted, smoothOption);
            }
            // The first tick the wave will reach our hit box within the tick (capping the test
            // at BREAKING_FRONT makes it answer "reaching us or not"): collect every state
            // from here until the wave is wholly past, predicted as if we brake to a stop
            // from this tick. Those states give the intersection the wave is scored at.
            if (!waveHit && surfWave.checkWavePosition(predicted,
                    Wave.WavePosition.BREAKING_FRONT) == Wave.WavePosition.BREAKING_FRONT) {
                RobotState ds = predicted;
                do {
                    dangerStates.add(ds);
                    ds = predictSurfLocation(ds, surfDest, 0, smoothOption);
                } while (surfWave.checkWavePosition(ds, true) != Wave.WavePosition.GONE);
                waveHit = true;
            }

            // Stop the leg once the wave reaches our centre: the next wave's leg starts here.
            Wave.WavePosition pos = surfWave.checkWavePosition(predicted, true);
            if (pos == Wave.WavePosition.BREAKING_CENTER
                    || pos == Wave.WavePosition.GONE) {
                passedState = predicted;
                wavePassed = true;
                continue;
            }
            predictedLog.addState(predicted);
            predicted = predictSurfLocation(predicted, surfDest, maxVelocity, smoothOption);
        } while (!wavePassed);

        double danger = waveDanger(myState, moveCtrl, surfWave, surfWaveIndex, dangerStates,
            startState.location, passedState.location);
        PlanInterval own = lastLeg;

        // Look one wave further, from where this leg ends. Each branch gets its own copy of
        // the log, so the options do not see each other's states.
        List<PlanInterval> nextChain = List.of();
        if (surfWaveIndex + 1 < numWaves && danger < cutoff) {
            double nextCcw = checkDanger(myState, moveCtrl, passedState,
                SurfOption.COUNTER_CLOCKWISE, predictClockwise, surfWaveIndex + 1,
                numWaves, cutoff, (RobotStateLog) predictedLog.clone());
            List<PlanInterval> chainCcw = lastChain;
            double nextStop = checkDanger(myState, moveCtrl, passedState,
                SurfOption.STOP, predictClockwise, surfWaveIndex + 1,
                numWaves, cutoff, (RobotStateLog) predictedLog.clone());
            List<PlanInterval> chainStop = lastChain;
            double nextCw = checkDanger(myState, moveCtrl, passedState,
                SurfOption.CLOCKWISE, predictClockwise, surfWaveIndex + 1,
                numWaves, cutoff, (RobotStateLog) predictedLog.clone());
            double nextMin = Math.min(nextCcw, Math.min(nextStop, nextCw));
            danger += nextMin;
            // MOVE-8: the plan goes on along the cheapest of the three (the first on a tie).
            nextChain = nextCcw == nextMin ? chainCcw : nextStop == nextMin ? chainStop : lastChain;
        }
        lastChain = chain(own, nextChain);
        return danger;
    }

    /**
     * The danger of being where {@code dangerStates} say when {@code surfWave} breaks: the
     * views' score at that intersection, less the share our bullets shadow (MOVE-1), scaled
     * by the bullet's damage, how soon it arrives and how much closer the move takes us.
     *
     * @param myState our real state now, for the time to impact
     * @param moveCtrl the danger views and hit rate
     * @param surfWave the wave
     * @param surfWaveIndex its index among the surfable waves, for the neighbour cache
     * @param dangerStates the predicted states in which the wave crosses us
     * @param start where the move starts, in px
     * @param passed where the move is when the wave reaches our centre, in px
     * @return the danger, 0 or more
     */
    private double waveDanger(RobotState myState, MoveController moveCtrl, Wave surfWave,
                              int surfWaveIndex, List<RobotState> dangerStates,
                              Point2D.Double start, Point2D.Double passed) {
        Wave.Intersection intersection = surfWave.preciseIntersection(dangerStates);
        // The enemy's normalised hit rate is added to the views' score, so every wave from a
        // gun that hits us often weighs more, even where the views see no danger.
        double hitRate = moveCtrl.normalizedEnemyHitRate();
        // MOVE-1: a bullet fired into a shadow dies on one of ours before it reaches us. The
        // views' score already counts only what the shadows let through (MOVE-3); the hit-rate
        // term, which has no angle, keeps 1 - (certain + possible / 2) of its weight.
        double shadowed = surfWave.shadowedFraction(intersection);
        // AES-1: the first wave's terms, when this option is being recorded.
        double[] cap = surfWaveIndex == 0 ? aesCapture : null;
        double[] parts = cap == null ? null : new double[2 * moveCtrl.viewCount() + 1];
        double viewScore = moveCtrl.getDangerScore(surfWave, intersection, surfWaveIndex, parts);
        // DODGE-2: against a gun that fires one simple aim, the danger is whether that aim's
        // bullet crosses us here; the views only break ties between the options it misses, and
        // a floor keeps the distancing and escape terms in play among the safe ones (with a
        // danger of nearly 0 they scaled nothing, and the surf drove into the enemy).
        ShotDodger dodger = dodgePlanner == null ? moveCtrl.shotDodger() : null;
        if (dodger != null && intersection != null) {
            double dodged = dodger.danger(surfWave.simpleAims(), intersection.angle, intersection.bandwidth);
            if (!Double.isNaN(dodged)) {
                viewScore = dodged + ShotDodger.FLOOR + ShotDodger.VIEW_WEIGHT * viewScore;
                hitRate = 0;
            }
        }
        double danger = hitRate * (1 - shadowed) + viewScore;
        // MOVE-85: the price of ending the flight where the linear and circular aims send the bullet.
        if (!Double.isNaN(linCirPrice) && intersection != null) {
            double near = linCirNearness(intersection.angle, intersection.bandwidth, surfWave.simpleAims());
            if (!Double.isNaN(near)) danger += linCirPrice * near * (1 - shadowed);
        }
        // MOVE-8: what the gun is told about this wave, before the damage and timing scale it.
        lastLeg = intersection == null ? null : PlanInterval.of(surfWave, intersection, danger);
        // Robocode's damage: 4 * power, plus 2 * (power - 1) above power 1.
        danger *= Rules.getBulletDamage(surfWave.bulletPower());
        // WAVE-3: a wave whose power came from an ambiguous wall-hit split is trusted at half.
        if (surfWave.uncertain) danger *= 0.5;

        // Ticks until the wave reaches our centre as we stand now, at least 1: a wave about
        // to arrive weighs more than one far off.
        double currentDist = myState.location.distance(surfWave.sourceLocation);
        double currentWaveDist = currentDist - surfWave.distanceTraveled(myState.time);
        double timeToImpact = Math.max(1.0, currentWaveDist / surfWave.bulletSpeed());
        danger /= timeToImpact;

        Point2D.Double distancingFrom = surfWave.sourceLocation;
        danger *= hardPin ? hardPinFactor(start, passed, distancingFrom, desiredDistance)
            : distancingDanger(start, passed, distancingFrom);
        double escape = 1.0;
        if (cap != null) {
            cap[AesRecord.LOW] = intersection == null ? Double.NaN : intersection.angle - intersection.bandwidth;
            cap[AesRecord.HIGH] = intersection == null ? Double.NaN : intersection.angle + intersection.bandwidth;
            cap[AesRecord.FIRST] = danger;
            cap[AesRecord.HIT_RATE] = hitRate;
            cap[AesRecord.SHADOWED] = shadowed;
            cap[AesRecord.VIEW_SCORE] = viewScore;
            cap[AesRecord.DAMAGE] = Rules.getBulletDamage(surfWave.bulletPower());
            cap[AesRecord.UNCERTAIN] = surfWave.uncertain ? 1 : 0;
            cap[AesRecord.TIME_TO_IMPACT] = timeToImpact;
            cap[AesRecord.DISTANCE_QUOTIENT] = distancingFrom.distance(start) / distancingFrom.distance(passed);
            cap[AesRecord.ESCAPE] = escape;
            System.arraycopy(parts, 0, cap, AesRecord.FIXED, parts.length);
        }
        return danger;
    }

    // Go-to surfing (S6's A/B against the three options).

    /*
     * Go-to surfing picks a point and drives to it and stops, instead of committing to an
     * orbit direction or a stop. It is MOVE-2's second flavour, not the default: in S6's A/B
     * it lost to the three options (docs/strategy-evolution.md). It costs the most, so the
     * tick budget turns it off from computation level 1 (TIME-1).
     */

    /** Candidate stop points are taken every this many ticks along each orbit. */
    static final int GO_TO_SPACING = 2;
    /** Candidates whose first-wave danger is lowest get the second wave's danger added. */
    static final int GO_TO_SECOND_WAVE = 3;
    /**
     * The most ticks any go-to prediction runs, a bound on its loops. At
     * the slowest bullet speed, 11 px a tick, 150 ticks is 1,650 px, more than a
     * 1,000 x 1,000 field's diagonal.
     */
    private static final int MAX_PREDICTION = 150;

    /**
     * Go-to surfing: rates every candidate point against the first wave, adds the second
     * wave's best danger for the {@link #GO_TO_SECOND_WAVE} best of them when surfing two
     * waves, and drives to the cheapest.
     */
    private void goToSurf(BotOrders.Builder orders, RobotState myState, MoveController moveCtrl,
                          Wave surfWave, int wavesToSurf) {
        if (surfWave != lastWaveSurfed) {
            moveCtrl.clearNeighborCache();
            lastWaveSurfed = surfWave;
            lastSurfDestination = null;
            stopDestination = null;
        }
        // The candidate list always holds our own position, so options is never empty.
        List<Point2D.Double> candidates = goToCandidates(myState, surfWave);
        List<GoToOption> options = new ArrayList<>();
        for (Point2D.Double c : candidates) {
            options.add(goToDanger(myState, moveCtrl, surfWave, c));
        }
        options.sort(Comparator.comparingDouble(o -> o.danger));
        GoToOption best = options.get(0);
        List<PlanInterval> bestPlan = chain(best.first, List.of());
        if (wavesToSurf > 1) {
            double bestTotal = Double.POSITIVE_INFINITY;
            for (int i = 0; i < Math.min(GO_TO_SECOND_WAVE, options.size()); i++) {
                GoToOption o = options.get(i);
                // A candidate is judged on the second wave from where it leaves us when the
                // first passes, along its own way round (GoToSurfTest, MOVE-2).
                double total = o.danger + secondWaveDanger(myState, moveCtrl, o,
                    orbitSide(surfWave, myState, o.point), bestTotal);
                if (total < bestTotal) {
                    bestTotal = total;
                    best = o;
                    bestPlan = chain(o.first, lastChain);
                }
            }
        }
        goToPoint = best.point;
        // MOVE-8: the plan the pick implies on the first wave and, when looked at, the second.
        moveCtrl.publishPlan(bestPlan);
        // Recorded so a later three-option wave, or a stop, starts on this side.
        lastSurfOption = orbitSide(surfWave, myState, best.point);
        goTo(orders, myState, best.point);
    }

    /**
     * The way round the wave's source that driving to {@code point} goes: clockwise when the
     * point's bearing from the source is clockwise of ours, counter-clockwise otherwise
     * (our own position counts as clockwise).
     *
     * @param surfWave the wave, for its source
     * @param myState our state, for our bearing from the source
     * @param point the candidate
     * @return {@link SurfOption#CLOCKWISE} or {@link SurfOption#COUNTER_CLOCKWISE}, never STOP
     */
    static SurfOption orbitSide(Wave surfWave, RobotState myState, Point2D.Double point) {
        double side = Angles.normalRelativeAngle(
            DiaUtils.absoluteBearing(surfWave.sourceLocation, point)
                - DiaUtils.absoluteBearing(surfWave.sourceLocation, myState.location));
        return side < 0 ? SurfOption.COUNTER_CLOCKWISE : SurfOption.CLOCKWISE;
    }

    /**
     * The stop points: where we stand, and every few ticks along both orbits until the wave passes.
     *
     * <p>Each orbit is predicted at full speed toward that side's precise escape point (the
     * furthest round the source we could get before the wave arrives, with the attack angle
     * toward the desired distance), wall-smoothed; a point is taken every
     * {@link #GO_TO_SPACING} ticks and at the tick the wave reaches our centre, which is
     * where the orbit ends. So the candidates span everything from standing still to going
     * all out either way.</p>
     *
     * @param myState our state now
     * @param surfWave the wave being surfed
     * @return the candidates, our own position first
     */
    List<Point2D.Double> goToCandidates(RobotState myState, Wave surfWave) {
        List<Point2D.Double> candidates = new ArrayList<>();
        candidates.add(myState.location);
        for (SurfOption option : new SurfOption[] {SurfOption.COUNTER_CLOCKWISE, SurfOption.CLOCKWISE}) {
            double attackAngle = surfAttackAngle(surfWave.sourceLocation.distance(myState.location));
            Point2D.Double dest = predictor.preciseEscapeAngle(option.direction,
                surfWave.sourceLocation, surfWave.fireTime, surfWave.bulletSpeed(), myState,
                attackAngle, MEA_WALL_STICK).location;
            RobotState state = myState;
            for (int t = 1; t <= MAX_PREDICTION; t++) {
                state = predictSurfLocation(state, dest, 8.0, option);
                Wave.WavePosition pos = surfWave.checkWavePosition(state, true);
                boolean passed = pos == Wave.WavePosition.BREAKING_CENTER
                    || pos == Wave.WavePosition.GONE;
                if (t % GO_TO_SPACING == 0 || passed) candidates.add(state.location);
                if (passed) break;
            }
        }
        return candidates;
    }

    /**
     * The first wave's danger for driving to {@code point} and stopping there: the same
     * scoring as {@link #checkDanger}, but the states the wave crosses keep driving to the
     * point rather than braking where the wave first touches us. Also keeps where we are
     * when the wave reaches our centre, and the states before, for the second wave.
     */
    private GoToOption goToDanger(RobotState myState, MoveController moveCtrl, Wave surfWave,
                                  Point2D.Double point) {
        RobotStateLog log = new RobotStateLog();
        List<RobotState> dangerStates = new ArrayList<>();
        RobotState predicted = myState;
        RobotState passed = myState;
        boolean waveHit = false;
        for (int t = 0; t < MAX_PREDICTION; t++) {
            if (!waveHit && surfWave.checkWavePosition(predicted,
                    Wave.WavePosition.BREAKING_FRONT) == Wave.WavePosition.BREAKING_FRONT) {
                RobotState ds = predicted;
                for (int u = 0; u < MAX_PREDICTION
                        && surfWave.checkWavePosition(ds, true) != Wave.WavePosition.GONE; u++) {
                    dangerStates.add(ds);
                    ds = goToStep(ds, point);
                }
                waveHit = true;
            }
            Wave.WavePosition pos = surfWave.checkWavePosition(predicted, true);
            passed = predicted;
            if (pos == Wave.WavePosition.BREAKING_CENTER || pos == Wave.WavePosition.GONE) break;
            log.addState(predicted);
            predicted = goToStep(predicted, point);
        }
        // No state met the wave within MAX_PREDICTION ticks: nothing to score.
        lastLeg = null;
        double danger = dangerStates.isEmpty() ? 0
            : waveDanger(myState, moveCtrl, surfWave, 0, dangerStates, myState.location,
                passed.location);
        return new GoToOption(point, danger, passed, log, lastLeg);
    }

    /**
     * The second wave's danger after reaching {@code o}; a STOP there is predicted along
     * {@code side}, the way this candidate goes round, not the last surf's.
     *
     * @param myState our real state now
     * @param moveCtrl the waves and danger views
     * @param o the candidate, with its state when the first wave passes and its log
     * @param side the candidate's way round
     * @param cutoff passed on to {@link #checkDanger}
     * @return the least danger of the three options against the second wave
     */
    private double secondWaveDanger(RobotState myState, MoveController moveCtrl, GoToOption o,
                                    SurfOption side, double cutoff) {
        boolean clockwise = side == SurfOption.CLOCKWISE;
        double best = Double.POSITIVE_INFINITY;
        List<PlanInterval> bestChain = List.of();
        for (SurfOption option : SurfOption.values()) {
            double d = checkDanger(myState, moveCtrl, o.passed, option, clockwise, 1, 2,
                cutoff, (RobotStateLog) o.log.clone());
            if (d < best) bestChain = lastChain;
            best = Math.min(best, d);
        }
        // MOVE-8: read by goToSurf for the candidate it keeps.
        lastChain = bestChain;
        return best;
    }

    /**
     * One tick of driving to {@code point} and stopping there, front or back first.
     *
     * @param state the state before the tick
     * @param point where to stop, in px
     * @return the state after the tick, by the engine's movement rules
     */
    RobotState goToStep(RobotState state, Point2D.Double point) {
        double dist = state.location.distance(point);
        // Within half a pixel: there already, just brake.
        if (dist < 0.5) return predictor.predict(state, 0, 0, 8.0, 1, false);
        double turn = Angles.normalRelativeAngle(
            DiaUtils.absoluteBearing(state.location, point) - state.heading);
        double distance = dist;
        // Back as front: a point behind us is reached reversing, with less than 90 degrees
        // of turn, since Robocode robots drive as well backward as forward.
        if (Math.abs(turn) > Math.PI / 2) {
            turn -= Math.signum(turn) * Math.PI;
            distance = -dist;
        }
        return predictor.predict(state, distance, turn, 8.0, 1, false);
    }

    /**
     * The orders that drive to {@code point} and stop there, matching {@link #goToStep}: the
     * engine brakes so as to stop on the given distance.
     */
    private static void goTo(BotOrders.Builder orders, RobotState state, Point2D.Double point) {
        orders.maxVelocity(8.0);
        double dist = state.location.distance(point);
        if (dist < 0.5) {
            orders.turnRight(0);
            orders.ahead(0);
            return;
        }
        double turn = Angles.normalRelativeAngle(
            DiaUtils.absoluteBearing(state.location, point) - state.heading);
        double distance = dist;
        if (Math.abs(turn) > Math.PI / 2) {
            turn -= Math.signum(turn) * Math.PI;
            distance = -dist;
        }
        orders.turnRight(turn);
        orders.ahead(distance);
    }

    /**
     * Go-to surfing's pick on the last tick; null in the three-option mode.
     *
     * @return the point, in px, or null
     */
    public Point2D.Double goToPoint() {
        return mode == Mode.GO_TO ? goToPoint : null;
    }

    /** A go-to candidate with its first-wave danger and what the second wave needs from it. */
    private static final class GoToOption {
        final Point2D.Double point;
        final double danger;
        final RobotState passed;
        final RobotStateLog log;
        /** MOVE-8: the interval its first-wave score used; null when there was none. */
        final PlanInterval first;

        GoToOption(Point2D.Double point, double danger, RobotState passed, RobotStateLog log,
                   PlanInterval first) {
            this.point = point;
            this.danger = danger;
            this.passed = passed;
            this.log = log;
            this.first = first;
        }
    }

    /** MOVE-8, a seam for tests: the plan the last {@link #checkDanger} call scored, nearest wave first. */
    List<PlanInterval> lastPlan() {
        return lastChain;
    }

    /** MOVE-8: {@code first} (when there is one) followed by {@code rest}. */
    private static List<PlanInterval> chain(PlanInterval first, List<PlanInterval> rest) {
        if (first == null) return rest;
        if (rest.isEmpty()) return List.of(first);
        List<PlanInterval> out = new ArrayList<>(rest.size() + 1);
        out.add(first);
        out.addAll(rest);
        return out;
    }

    /** The logged predicted states in which {@code surfWave} is crossing our hit box. */
    private List<RobotState> replaySurfStates(Wave surfWave, RobotStateLog log) {
        List<RobotState> dangerStates = new ArrayList<>();
        log.forAllStates(state -> {
            if (surfWave.checkWavePosition(state).isBreaking()) {
                dangerStates.add(state);
            }
        });
        return dangerStates;
    }

    /**
     * Where an orbit option drives: the precise maximum escape point on that side, the
     * furthest round the wave's source we could reach before the wave does, orbiting at
     * the surf's attack angle and wall-smoothed. For the first wave, the orbit already being
     * driven keeps its destination for the rest of that wave, so it does not drift.
     */
    private Point2D.Double surfDestination(Wave surfWave, int surfWaveIndex,
                                            RobotState startState, SurfOption option) {
        if (surfWaveIndex == 0 && lastSurfOption == option && lastSurfDestination != null) {
            return lastSurfDestination;
        }
        double attackAngle = surfAttackAngle(
            surfWave.sourceLocation.distance(startState.location));
        MaxEscapeTarget meaTarget = predictor.preciseEscapeAngle(
            option.direction, surfWave.sourceLocation, surfWave.fireTime,
            surfWave.bulletSpeed(), startState, attackAngle, MEA_WALL_STICK);
        return meaTarget.location;
    }

    /**
     * One predicted tick of the surf's drive: toward {@code surfDest}, wall-smoothed on
     * {@code smoothOption}'s side, at up to {@code maxVelocity}, as {@link #surf} orders it.
     *
     * @param state the state before the tick
     * @param surfDest the destination, in px
     * @param maxVelocity 8 to drive, 0 to brake
     * @param smoothOption the side to wall-smooth along (not STOP)
     * @return the state after the tick
     */
    RobotState predictSurfLocation(RobotState state, Point2D.Double surfDest,
                                    double maxVelocity, SurfOption smoothOption) {
        double goAngle = battleField.wallSmoothing(state.location,
            DiaUtils.absoluteBearing(state.location, surfDest),
            smoothOption.direction, WALL_STICK);
        return predictor.nextLocation(state, maxVelocity, goAngle, false);
    }

    /**
     * How much a move from {@code start} to {@code predicted} scales a wave's danger for
     * its change in distance to {@code enemy}: {@code 2.5^(d0 / d1) / 2.5}, where d0 is the
     * distance before and d1 after. Holding the distance gives 1; halving it gives 2.5;
     * doubling it about 0.63. So among equally safe moves the surf prefers the ones that do
     * not close in.
     *
     * @param start where the move starts, in px
     * @param predicted where it ends, in px
     * @param enemy the wave's source, in px
     * @return the factor, above 0
     */
    double distancingDanger(Point2D.Double start, Point2D.Double predicted,
                            Point2D.Double enemy) {
        double distToEnemy = enemy.distance(start);
        double predictedDist = enemy.distance(predicted);
        double quotient = distToEnemy / predictedDist;
        return Math.pow(DISTANCING_DANGER_BASE, quotient) / DISTANCING_DANGER_BASE;
    }

    /**
     * MOVE-79: how much a move from {@code start} to {@code predicted} scales a wave's danger
     * under a hard pin at {@code pin} px: {@code 2.5^((|d1 - pin| - |d0 - pin|) / 40)}, where d0
     * is the distance to {@code enemy} before and d1 after. Holding the error gives 1; closing
     * 40 px of it divides the danger by 2.5; opening 40 px multiplies it by 2.5.
     *
     * @param start where the move starts, in px
     * @param predicted where it ends, in px
     * @param enemy the wave's source, in px
     * @param pin the pinned distance, in px
     * @return the factor, above 0
     */
    static double hardPinFactor(Point2D.Double start, Point2D.Double predicted,
                                Point2D.Double enemy, double pin) {
        double before = Math.abs(enemy.distance(start) - pin);
        double after = Math.abs(enemy.distance(predicted) - pin);
        return Math.pow(DISTANCING_DANGER_BASE, (after - before) / HARD_PIN_SCALE);
    }

    /**
     * The surf's attack angle at {@code distance}: 0.6 times the relative error
     * {@code (distance - desired) / desired}, in radians, capped at
     * {@link #MAX_ATTACK_ANGLE} either way. Positive (too far) turns the orbit toward the
     * source, negative away.
     */
    double surfAttackAngle(double distance) {
        double factor = (distance - desiredDistance) / desiredDistance;
        return DiaUtils.limit(-MAX_ATTACK_ANGLE, factor * (hardPin ? HARD_PIN_GAIN : 0.6), MAX_ATTACK_ANGLE);
    }

    /**
     * The orbit's attack angle: as {@link #surfAttackAngle}, but 1.65 times the relative
     * error, so with no wave to dodge the distance is corrected faster.
     */
    double orbitAttackAngle(double distance) {
        double factor = (distance - desiredDistance) / desiredDistance;
        return DiaUtils.limit(-MAX_ATTACK_ANGLE, factor * (hardPin ? HARD_PIN_GAIN : 1.65), MAX_ATTACK_ANGLE);
    }

    /** The three-option surf's choices; {@link #direction} is the orbit sign. */
    public enum SurfOption {
        /** Orbit counter-clockwise round the source at full speed. */
        COUNTER_CLOCKWISE(-1),
        /** Brake and stay. */
        STOP(0),
        /** Orbit clockwise round the source at full speed. */
        CLOCKWISE(1);

        /**
         * +1 clockwise, -1 counter-clockwise, 0 for a stop: the sign that turns the bearing
         * from the source into the orbit's heading ({@code bearing + direction * pi / 2}),
         * and the side wall smoothing turns to.
         */
        public final int direction;

        SurfOption(int direction) {
            this.direction = direction;
        }
    }
}
