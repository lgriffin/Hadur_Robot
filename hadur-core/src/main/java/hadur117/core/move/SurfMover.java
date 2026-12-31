/*
 * Parts of this file are an altered version of code in Diamond 1.8.22 by Voidious (voidious.move.SurfMover). It is not the
 * original software, and it has been changed from it. The notice of the original follows.
 *
 * Copyright (c) 2009-2012 - Voidious
 *
 * This software is provided 'as-is', without any express or implied
 * warranty. In no event will the authors be held liable for any damages
 * arising from the use of this software.
 *
 * Permission is granted to anyone to use this software for any purpose,
 * including commercial applications, and to alter it and redistribute it
 * freely, subject to the following restrictions:
 *
 *    1. The origin of this software must not be misrepresented; you must not
 *    claim that you wrote the original software.
 *
 *    2. Altered source versions must be plainly marked as such, and must not be
 *    misrepresented as being the original software.
 *
 *    3. This notice may not be removed or altered from any source
 *    distribution.
 */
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
    /** MOVE-102: each option's raw danger, for the traces, when the shadow discount rates the options. */
    private final Map<SurfOption, Double> surfOptionRaw = new HashMap<>();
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

    /** MOVE-47: whether the steady orbit is on. */
    public boolean steadyOrbit() {
        return steadyOrbit;
    }

    /** MOVE-92: whether the three-option surf scores a wave on the states that drive on through it. */
    private boolean driveThrough;
    /** CONF-3: wall smoothing's reach for the surf's and the orbit's heading, px ({@link #WALL_STICK} unless set). */
    private double wallStick = WALL_STICK;
    /** CONF-3: the base of the distancing factor ({@link #DISTANCING_DANGER_BASE} unless set). */
    private double closeBase = DISTANCING_DANGER_BASE;
    /** CONF-3: the steady orbit's reversal share ({@link #ORBIT_REVERSE_SHARE} unless set). */
    private double reverseShare = ORBIT_REVERSE_SHARE;
    /** CONF-3: the multiplier on the current way's danger when the three-option surf picks between the ways (1 unless set). */
    private double flipBias = 1.0;
    /** MOVE-93: the committed-plan surf's bit mask, 0 for the three-option surf as before. */
    private int planMode;
    /** MOVE-93 bench read: where the per-tick PLN record goes, null for none. */
    private java.util.function.Consumer<String> planTrace;
    /** MOVE-93 bench read: also record every family path's price and footprint the first tick a wave is surfed. */
    private boolean planTraceAll;
    private Wave planTraceAllWave;
    /** MOVE-93: the incumbent plan: kept from tick to tick unless a plan undercuts it by the margin, cleared on a new wave and each round. */
    private CommittedPlan plan;
    /** MOVE-93: how much less danger than the incumbent's an alternative needs, as a share of it. */
    private double planMargin = 0.1;
    /** MOVE-93: a path's score is the larger of its danger and this floor, so paths priced under it tie, the steady plan (first in the family) wins a tie among challengers and the incumbent keeps one (0 is off). */
    private double planFloor;
    /** MOVE-93: the half-width, as a share of the wave's escape angle, a plan's footprint is widened by when it is priced; 0 is off. */
    private double planPad;
    /** MOVE-100: how much cheaper the wall band prices a path while the enemy is at the target distance or further; 0 is off. */
    private double rail;
    /** CROWD-11: whether a plan is priced whole: its waves' shares of the picture, on a floor, times one factor for its place. */
    private boolean whole;
    /** CROWD-11: where the enemy is this tick. */
    private Point2D.Double wholeEnemy;

    /** CROWD-11: where the enemy is, as {@code move} files it each tick; for tests that price an option directly. */
    void wholeEnemy(Point2D.Double enemy) {
        this.wholeEnemy = enemy;
    }

    /** CROWD-11: turns the whole-plan price on or off. It reads the danger crowd's picture, so it needs the crowd on. */
    public void setWhole(boolean on) {
        this.whole = on;
    }

    /** CROWD-15: 1 prices the waves still passing over us on each option's own drive; 0 off. */
    private int touch;
    /** CROWD-15: how many states of an option's drive are predicted for a passing wave, the present one first; a wave is past the whole box within three ticks. */
    private static final int TOUCH_TICKS = 5;

    /**
     * CROWD-15: a wave leaves the surf when its front passes our centre, a tick or more before it has passed
     * all of us. With 1, each option of the three-option surf also pays for every such wave, on the ticks
     * the option really drives from the next one until the wave has gone.
     *
     * @param bits 1 on, 0 off
     */
    public void setTouch(int bits) {
        this.touch = bits;
    }

    /**
     * CROWD-15: what the waves still passing over us cost on {@code driven}, the states of a drive from now.
     * Each wave is priced on the stretch its bullet can still touch, with the weights of a wave one tick off.
     */
    private double passingPrice(MoveController moveCtrl, List<Wave> passing, List<RobotState> driven) {
        double price = 0;
        List<RobotState> under = new ArrayList<>(TOUCH_TICKS);
        for (Wave w : passing) {
            under.clear();
            // The present state is left out: this tick's bullet move meets the box as it stands, whatever is chosen.
            for (int i = 1; i < driven.size(); i++) {
                RobotState st = driven.get(i);
                if (w.checkWavePosition(st).isBreaking()) under.add(st);
            }
            if (under.isEmpty()) continue;
            Wave.Intersection stretch = w.preciseIntersection(under);
            if (stretch == null) continue;
            double viewScore = moveCtrl.getDangerScore(w, stretch, MoveController.PASSING_SLOT);
            if (wholeOn(moveCtrl)) {
                price += viewScore * (0.2 + w.bulletPower()) / Math.sqrt(4.0 + 1.0);
            } else {
                double part = moveCtrl.normalizedEnemyHitRate() * (1 - w.shadowedFraction(stretch)) + viewScore;
                part *= Rules.getBulletDamage(w.bulletPower());
                price += w.uncertain ? part * 0.5 : part;
            }
        }
        return price;
    }

    /** CROWD-14: bit 1 the round-the-enemy orbit, bit 2 the place search with no wave in the air, bit 4 the whole-plan price (as CROWD-11), bit 8 the end-place price alone, bit 16 the no-wave orbit without the stop; 0 off. */
    private int plain;
    /** CROWD-14: whether this tick's predictions and drive go round the enemy; set by the three-option surf and the no-wave search, cleared each tick. */
    private boolean roundEnemy;
    /** CROWD-14: how much harder the lean is with no wave in the air. */
    private static final double PLAIN_IDLE_LEAN = 1.5;
    /** CROWD-14: how many ticks ahead the no-wave search looks. */
    private static final int PLAIN_IDLE_TICKS = 5;
    /** CROWD-14: the lean this tick's predictions use: 1, or {@link #PLAIN_IDLE_LEAN} in the no-wave search. */
    private double roundLean = 1.0;

    /**
     * CROWD-14: the plain mover's parts, with the danger crowd on: bit 1 drives and predicts every leg as an
     * orbit round where the enemy is now, leaning away only inside the wanted distance; bit 2 picks, with no
     * wave in the air, the side or the stop whose place a few ticks on is best; bit 4 prices plans whole; bit 8
     * keeps the ordinary legs and wave prices but replaces the distancing and escape-room terms on each wave with
     * the plan factor for where the first leg ends.
     *
     * @param bits the parts that are on; 0 is off
     */
    public void setPlain(int bits) {
        this.plain = bits;
    }

    /** CROWD-14, a seam for tests: whether the next predictions go round the enemy. */
    void roundEnemy(boolean on) {
        this.roundEnemy = on;
    }

    /** CROWD-14: the heading of an orbit round the enemy on side {@code direction} from {@code location}, wall-smoothed. */
    private double roundHeading(Point2D.Double location, int direction) {
        double away = DiaUtils.absoluteBearing(wholeEnemy, location);
        double distance = wholeEnemy.distance(location);
        // Inside the wanted distance the orbit leans away in proportion; beyond it, it does not close in.
        double lean = Math.min(MAX_ATTACK_ANGLE,
            roundLean * Math.max(0.0, (desiredDistance - distance) / desiredDistance));
        return battleField.wallSmoothing(location, away + direction * (Math.PI / 2 - lean), direction, wallStick);
    }

    /**
     * CROWD-14: with no wave in the air, drives the side, or stays, whose place {@link #PLAIN_IDLE_TICKS}
     * ticks on scores best by the plan factor; a tie keeps the side driven last.
     */
    private void idleSearch(BotOrders.Builder orders, RobotState myState, long time,
                            MoveController moveCtrl, List<Wave> passing) {
        boolean placed = true;
        roundEnemy = true;
        roundLean = PLAIN_IDLE_LEAN;
        List<RobotState> driven = new ArrayList<>(PLAIN_IDLE_TICKS);
        SurfOption held = lastSurfOption == SurfOption.CLOCKWISE ? SurfOption.CLOCKWISE : SurfOption.COUNTER_CLOCKWISE;
        SurfOption best = held;
        boolean bestStop = false;
        double least = Double.POSITIVE_INFINITY;
        // Bit 16 is the wider orbit alone: the two sides, never the stop.
        int choices = (plain & 2) != 0 ? 3 : 2;
        for (int k = 0; k < choices; k++) {
            // The side held first, so that it wins a tie; then the other side; then the stop on the held side.
            SurfOption side = k == 1 ? (held == SurfOption.CLOCKWISE ? SurfOption.COUNTER_CLOCKWISE : SurfOption.CLOCKWISE) : held;
            double speed = k == 2 ? 0.0 : Rules.MAX_VELOCITY;
            RobotState at = myState;
            driven.clear();
            for (int t = 0; t < PLAIN_IDLE_TICKS; t++) {
                driven.add(at);
                at = predictSurfLocation(at, null, speed, side);
            }
            // CROWD-15: the waves still passing; CROWD-14: the place the drive ends at.
            double price = passing.isEmpty() ? 0.0 : passingPrice(moveCtrl, passing, driven);
            if (placed) {
                price = (PlanFactor.FLOOR + price)
                    * PlanFactor.factor(myState.location, at.location, wholeEnemy, PLAIN_IDLE_BULLET, battleField);
            }
            if (price < least) {
                least = price;
                best = side;
                bestStop = k == 2;
            }
        }
        sideKnown = true;
        lastSurfOption = best;
        orders.maxVelocity(bestStop ? 0.0 : flutterCap(time, Rules.MAX_VELOCITY));
        DiaUtils.setBackAsFront(orders, myState.heading, roundHeading(myState.location, best.direction));
        roundLean = 1.0;
    }

    /** CROWD-14: the bullet speed the no-wave search measures rooms for (a power 2 bullet). */
    private static final double PLAIN_IDLE_BULLET = 14.0;

    /** CROWD-19: 0 off; 1 adds spot legs with an arrival drawn once a wave; 2 with the arrival always a stop; 3 with arrival and place drawn afresh every tick. */
    private int spot;
    /** CROWD-19: the draw of a spot leg's arrival. */
    private long spotSeed = 0x5107L;

    /** CROWD-19: the next draw of a fixed sequence (the core holds no random source), at least 0 and below {@code bound}. */
    private int spotDraw(int bound) {
        spotSeed ^= spotSeed << 13;
        spotSeed ^= spotSeed >>> 7;
        spotSeed ^= spotSeed << 17;
        return (int) ((spotSeed >>> 11) % bound);
    }
    /** CROWD-19: the spot leg being rated by {@link #checkDanger} on the first wave, or null. */
    private SpotLeg spotRating;
    /** CROWD-19: the spot leg driven last tick, re-offered while its wave is surfed; null when an option was driven. */
    private SpotLeg spotKept;
    /** CROWD-19: how many ticks the surf has driven a spot leg, for the bench. */
    private int spotTicks;
    /** CROWD-19: the arrival drawn for the wave being surfed, one a side (by ordinal): true is a stop. Drawn once a wave, so the cheapest-wins choice cannot pick among draws. */
    private final boolean[] spotStops = new boolean[SurfOption.values().length];

    /**
     * CROWD-19: turns the spot legs on or off. A spot is found on the danger crowd's picture, so they need the crowd on.
     *
     * @param mode 0 off, 1 with an arrival drawn once a wave, 2 with the arrival always a stop, 3 with arrival and place drawn every tick
     */
    public void setSpot(int mode) {
        this.spot = mode;
    }

    /** CROWD-19, a seam for tests: the spot leg the next {@link #checkDanger} call rates on the first wave. */
    void rateSpotLeg(SpotLeg leg) {
        this.spotRating = leg;
    }

    /** CROWD-19: how many ticks the surf has driven a spot leg. */
    public int spotTicks() {
        return spotTicks;
    }

    /**
     * CROWD-19: an orbit of one side whose speed limit changes once: {@code before} until tick {@code change},
     * {@code after} from it on. Full then nothing stops at a place on the way; nothing then full, or one
     * lower limit throughout, is at that place when the wave arrives and still moving.
     */
    static final class SpotLeg {
        final SurfOption side;
        final double before;
        final double after;
        final long change;
        final Wave wave;
        double danger;
        List<PlanInterval> chain = List.of();

        SpotLeg(SurfOption side, double before, double after, long change, Wave wave) {
            this.side = side;
            this.before = before;
            this.after = after;
            this.change = change;
            this.wave = wave;
        }

        double limit(long time) {
            return time < change ? before : after;
        }
    }

    /** MOVE-108: the power of the escape-range share dividing a wave's danger (0 is off). */
    private double escapeMul;
    /** MOVE-100: the multiplier on the stop option's danger; 1 is off. */
    private double cruise = 1.0;
    /** SURF-1: the multiplier on the second wave's best danger that the first wave's price adds; 1 is off. */
    private double wave2 = 1.0;
    /** COUNTER-1: go-to surfing from the first wave on, whatever steps MOVE-2 has added. */
    private boolean goToAlways;
    /** COUNTER-2: the go-to surf's price on travel, as a share of the farthest candidate's; 0 is off. */
    private double nearCost;
    /** COUNTER-3: the size of the per-wave preference field on every option's danger; 0 is off. */
    private double mix;
    /** COUNTER-4: the second cruise speed of the three-option surf, in px a tick; 0 is off. */
    private double gear;
    /** COUNTER-4: the speed the orbit options are predicted and driven at on the first wave this tick. */
    private double cruiseSpeed = Rules.MAX_VELOCITY;
    /** COUNTER-4: the wave the second speed was last taken on, so the gear is held rather than hunted. */
    private Wave gearedWave;
    /** COUNTER-4: ticks driven on the second speed, for the bench read. */
    private long gearTicks;
    /** COUNTER-4: a change up to the second speed needs its best option under this share of the full-speed best. */
    static final double GEAR_MARGIN = 0.9;
    /** COUNTER-5: the width of the band under the cruise speed our speed cap is drawn in each tick, in px a tick; 0 is off. */
    private double flutter;
    /** COUNTER-5: whether the three-option surf is rating or driving, the only time the band applies to a prediction. */
    private boolean fluttering;
    /** COUNTER-5: changes each round, so two rounds do not show the same speeds on the same ticks. */
    private long flutterKey;
    /** MOVE-102: the weight of the certain-shadow discount on each option's price; 0 is off. */
    private double shadowDiscount;
    /** MOVE-102: the certain shadow share of the first wave's intersection on the last option rated. */
    private double firstWaveCover;
    /** MOVE-102 bench read: the shadowed share (certain and possible) of the first wave's footprint on the last option rated. */
    private double firstWaveShadowed;
    /** MOVE-102 bench read: each option's first-wave certain and shadowed shares, for the SRC trace record. */
    private final Map<SurfOption, double[]> surfOptionCover = new HashMap<>();
    /** The widening in force for the one wave being priced; 0 outside planDanger. */
    private double scorePad;
    /** MOVE-93: the plan surf's own chain of intervals, for the gun to read. */
    private List<PlanInterval> planChain = List.of();

    /** CONF-3: sets wall smoothing's reach for the surf's heading, in px. */
    public void setWallStick(double px) {
        wallStick = px;
    }

    /** CONF-3: the wall smoothing reach in force. */
    public double wallStick() {
        return wallStick;
    }

    /** CONF-3: sets the base of the distancing factor. */
    public void setCloseBase(double base) {
        closeBase = base;
    }

    /** CONF-3: the distancing base in force. */
    public double closeBase() {
        return closeBase;
    }

    /** CONF-3: sets the steady orbit's reversal share. */
    public void setReverseShare(double share) {
        reverseShare = share;
    }

    /** MOVE-101: sets the no-wave orbit's hold margin in radians (0, off, when not set). */
    public void setOrbitHold(double margin) {
        orbitHold = margin;
    }

    /** CONF-3: the reversal share in force. */
    public double reverseShare() {
        return reverseShare;
    }

    /**
     * CONF-3: sets the multiplier on the danger of the way the surf is going when it weighs the two ways:
     * over 1 the surf turns round sooner, under 1 it holds its way longer.
     */
    public void setFlipBias(double bias) {
        flipBias = bias;
    }

    /**
     * MOVE-97: the reversal-timed aim prior. Some guns aim by how long ago we last reversed: just after
     * a reversal they fire behind us (guess factor about -0.3), after a long run ahead (about +0.6).
     * Each enemy wave's danger is raised by up to this weight times a bell round the guess factor such
     * a gun would fire at, read off our scans since reversal when the wave left. 0 is off.
     *
     * @param weight the prior's weight, 0 off
     */
    public void setReversalPrior(double weight) {
        reversalPrior = weight;
        reversalPriorSet = true;
    }

    /**
     * MOVE-97: the reversal-timed prior's weight in force, 0 off. A set {@code mov.rev-prior}, 0
     * included, stands; otherwise MOVE-98's learned weight once its gun keys.
     */
    public double reversalPrior() {
        if (reversalPriorSet) return reversalPrior;
        return reversalAutoLearning() && reversalTiming.keyed() ? reversalAuto : 0;
    }

    /** MOVE-98: whether the detector decides the prior, i.e. it is set and no fixed prior stands over it. */
    public boolean reversalAutoLearning() {
        return reversalAuto > 0 && !reversalPriorSet;
    }

    /**
     * MOVE-98: the weight the reversal-timed prior takes once {@link ReversalTiming} finds the
     * enemy's gun keys on our reversals; 0 off. A set {@code mov.rev-prior} stands over it.
     *
     * @param weight the prior's weight when keyed, 0 off
     */
    public void setReversalAuto(double weight) {
        reversalAuto = weight;
    }

    /** MOVE-97 and MOVE-98: whether enemy waves need our scans since reversal. */
    public boolean reversalTimingOn() {
        return reversalPrior > 0 || reversalAutoLearning();
    }

    /**
     * MOVE-99: prices the enemy gun's learned aim for one feature of our movement, at {@code weight};
     * 0 is off.
     *
     * @param weight the prior's weight, 0 off
     * @param feature the feature that keys it, {@link FeatureAim#WALL_AHEAD} to {@link FeatureAim#ENERGY}
     */
    public void setFeatureAim(double weight, int feature) {
        featureAimWeight = weight;
        featureAim = weight > 0 ? new FeatureAim(feature) : null;
    }

    /** MOVE-99: the learned feature-keyed aim, or null when off. */
    public FeatureAim featureAim() {
        return featureAim;
    }

    private double featureAimWeight;
    private FeatureAim featureAim;

    /** MOVE-98: what the in-battle detector has learned of the enemy's gun. */
    public ReversalTiming reversalTiming() {
        return reversalTiming;
    }

    private double reversalAuto;
    private final ReversalTiming reversalTiming = new ReversalTiming();

    private double reversalPrior;
    private boolean reversalPriorSet;

    /** MOVE-97: the guess factor a reversal-timed gun fires at, {@code ticks} scans after our reversal. */
    static double reversalAimFactor(long ticks) {
        return -0.3 + 0.9 * (1 - Math.exp(-ticks / 18.0));
    }

    /** MOVE-97: the prior's spread, in guess factor. */
    static final double REV_PRIOR_SPREAD = 0.2;

    /** CONF-3: the flip bias in force. */
    public double flipBias() {
        return flipBias;
    }

    /** MOVE-93: sets the committed-plan surf's bit mask; 0 leaves the three-option surf as it was. */
    public void setPlanMode(int mode) {
        planMode = mode;
    }

    /** MOVE-93: the committed-plan surf's bit mask in force, 0 when it is off. */
    public int planMode() {
        return planMode;
    }

    /**
     * MOVE-92: the drive-through scoring. With it on, the states a wave is scored at keep the option's own
     * drive (full speed for an orbit) from the tick the wave first touches us, so they lie on the same
     * path as the state the next wave's leg starts from. Off, they brake from that tick, as before.
     *
     * @param on true against an opponent whose config line sets {@code mov.drive-through=1}
     */
    public void setDriveThrough(boolean on) {
        driveThrough = on;
    }

    /** MOVE-92: whether the drive-through scoring is on. */
    public boolean driveThrough() {
        return driveThrough;
    }

    /**
     * MOVE-47: the choice between the three options' dangers, with the steady orbit's rule when
     * {@code steady}: no stop, and a reversal only when the other way round is under
     * {@link #ORBIT_REVERSE_SHARE} of the current way's danger.
     *
     * @return the option taken
     */
    static SurfOption choose(double ccw, double stop, double cw, SurfOption current, boolean steady) {
        return choose(ccw, stop, cw, current, steady, ORBIT_REVERSE_SHARE);
    }

    /** CONF-3: {@link #choose(double, double, double, SurfOption, boolean)} with the steady orbit's reversal share given. */
    static SurfOption choose(double ccw, double stop, double cw, SurfOption current, boolean steady, double reverseShare) {
        return choose(ccw, stop, cw, current, steady, reverseShare, 1.0);
    }

    /**
     * CONF-3: {@link #choose(double, double, double, SurfOption, boolean, double)} with the multiplier on the
     * current way's danger given; with {@code flipBias} 1 it picks as before.
     */
    static SurfOption choose(double ccw, double stop, double cw, SurfOption current, boolean steady,
                             double reverseShare, double flipBias) {
        if (!steady) {
            if (stop <= ccw && stop <= cw) return SurfOption.STOP;
            double ccwWeighed = current == SurfOption.COUNTER_CLOCKWISE ? ccw * flipBias : ccw;
            double cwWeighed = current == SurfOption.CLOCKWISE ? cw * flipBias : cw;
            return cwWeighed < ccwWeighed ? SurfOption.CLOCKWISE : SurfOption.COUNTER_CLOCKWISE;
        }
        SurfOption way = current == SurfOption.CLOCKWISE ? SurfOption.CLOCKWISE : SurfOption.COUNTER_CLOCKWISE;
        double here = way == SurfOption.CLOCKWISE ? cw : ccw;
        double there = way == SurfOption.CLOCKWISE ? ccw : cw;
        if (there < reverseShare * here) {
            return way == SurfOption.CLOCKWISE ? SurfOption.COUNTER_CLOCKWISE : SurfOption.CLOCKWISE;
        }
        return way;
    }

    /** MOVE-47: the other way round must be under this share of the current way's danger to reverse. */
    static final double ORBIT_REVERSE_SHARE = 0.5;
    private boolean steadyOrbit;
    private double orbitHold;
    /** MOVE-101: whether this round has chosen a side yet (a wave surfed or an orbit tick), so the hold has a side to keep. */
    private boolean sideKnown;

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
        flutterKey += 0x632BE59BD9B4E019L;
        lastSurfDestination = null;
        stopDestination = null;
        lastWaveSurfed = null;
        plan = null;
        goToPoint = null;
        rammerActive = false;
        sideKnown = false;
        if (dodgePlanner != null) dodgePlanner.reset();
        dodgePlanTicks = 0;
        if (tree != null) tree.reset();
    }

    /** TREE-1: 0 off, 1 the path tree drives the surf, 2 with its position factor (TREE-4). */
    private int treeMode;
    private int treeWaves = 3;
    private double treeMargin;
    private boolean treePlain;
    private boolean treeWide;
    private PathTree tree;
    /** TREE-4: true while the tree prices with its own position factor. */
    private boolean treeBare;

    /**
     * TREE-1: switches the path tree on or off with its shape.
     *
     * @param mode 0 off, 1 on, 2 on with the position factor in place of the surf's distance, rail and escape terms
     * @param waves how many waves it looks at, 1 to 3
     * @param margin the share of the last plan's price another path must undercut
     * @param plain true leaves the timed legs out (TREE-2)
     * @param wide true gives every orbit a timed leg for each way of arriving (TREE-2)
     */
    public void setPathTree(int mode, int waves, double margin, boolean plain, boolean wide) {
        treeWide = wide;
        treePlain = plain;
        treeMode = mode;
        treeWaves = waves;
        treeMargin = margin;
        tree = null;
    }

    /** TREE-1: 0 off, 1 the path tree drives, 2 with its position factor. */
    public int treeMode() {
        return treeMode;
    }

    /** TREE-5: the tick the tree last drove on. */
    private long treeTick = Long.MIN_VALUE;

    /**
     * TREE-5: the path the tree chose on a tick, for the gun's cover.
     *
     * @param time the tick asked about
     * @return our predicted states from the next tick on; empty unless the tree drove on that tick
     */
    public List<RobotState> treePath(long time) {
        return tree == null || time != treeTick ? java.util.Collections.emptyList() : tree.path();
    }

    /** TREE-1: legs the last search ran (0 when off). */
    public int treeEvaluated() {
        return tree == null ? 0 : tree.evaluated();
    }

    private boolean treeMove(BotOrders.Builder orders, RobotState myState, MoveController moveCtrl,
                             Point2D.Double enemyLocation) {
        List<Wave> ws = new ArrayList<>();
        for (int i = 0; i < treeWaves; i++) {
            Wave w = moveCtrl.findSurfableWave(i, myState);
            if (w == null) break;
            ws.add(w);
        }
        if (ws.isEmpty()) {
            if (tree != null) tree.reset();
            return false;
        }
        if (tree == null) {
            tree = new PathTree(battleField, predictor, this::surfAttackAngle, wallStick, treeWaves, treeMargin,
                treeMode == 2, 117L);
            tree.setTimedLegs(!treePlain);
            tree.setWide(treeWide);
        }
        if (ws.get(0) != lastWaveSurfed) {
            moveCtrl.clearNeighborCache();
            lastWaveSurfed = ws.get(0);
            lastSurfDestination = null;
            stopDestination = null;
        }
        sideKnown = true;
        treeBare = treeMode == 2;
        PathTree.Step step;
        try {
            step = tree.search(myState, ws, enemyLocation, new PathTree.Pricer() {
                @Override
                public double crossing(int i, List<RobotState> crossing, Point2D.Double start, Point2D.Double passed) {
                    return waveDanger(myState, moveCtrl, ws.get(i), i, crossing, start, passed);
                }

                @Override
                public double spot(int i, Point2D.Double at) {
                    Wave w = ws.get(i);
                    double reach = Math.max(18.0, w.sourceLocation.distance(at));
                    return moveCtrl.getDangerScore(w, new Wave.Intersection(
                        DiaUtils.absoluteBearing(w.sourceLocation, at), Math.atan(18.0 / reach)), i);
                }
            });
        } finally {
            treeBare = false;
        }
        treeTick = myState.time;
        // MOVE-8: the tree's plan, published as the surf's is: where its path crosses each wave it searched.
        List<PlanInterval> crossings = new ArrayList<>(ws.size());
        for (Wave w : ws) {
            List<RobotState> in = new ArrayList<>();
            for (RobotState q : tree.path()) {
                Wave.WavePosition at = w.checkWavePosition(q);
                if (at != Wave.WavePosition.MIDAIR && at != Wave.WavePosition.GONE) in.add(q);
            }
            Wave.Intersection x = w.preciseIntersection(in);
            if (x != null) crossings.add(PlanInterval.of(w, x, moveCtrl.normalizedEnemyHitRate()));
        }
        moveCtrl.publishPlan(crossings);
        orders.maxVelocity(step.speed);
        DiaUtils.setBackAsFront(orders, myState.heading, tree.firstHeading());
        // The side held, also through a brake, so the surf picks up on it when the tree stands down.
        lastSurfOption = step.side > 0 ? SurfOption.CLOCKWISE : SurfOption.COUNTER_CLOCKWISE;
        return true;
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
        wholeEnemy = enemyLocation;
        roundEnemy = false;
        roundLean = 1.0;
        // COUNTER-4: the gear is chosen afresh by the three-option surf; every other surf runs at full speed.
        cruiseSpeed = Rules.MAX_VELOCITY;
        // COUNTER-5: only the three-option surf predicts with the band.
        fluttering = false;
        Wave surfWave = moveCtrl.findSurfableWave(0, myState);
        if (surfWave != null) sideKnown = true;
        if (surfWave == null) {
                // DODGE-6: with no wave, the planner keeps a close enemy away while the dodger has its gun.
            if (dodgePlanner != null && goToAllowed && dodgePlanner.surf(orders, myState, moveCtrl,
                    moveCtrl.shotDodger(), dodgeEnemy, desiredDistance)) {
                dodgePlanTicks++;
                return;
            }
            if (dodgePlanner != null) dodgePlanner.reset();
            if (enemyLocation != null && !rammerActive) {
                List<Wave> passing = (touch & 1) != 0 ? moveCtrl.passingWaves(myState) : List.of();
                // The place search is the plain mover's; without it the shipped orbit drives, passing wave or not.
                if ((plain & 18) != 0 && moveCtrl.crowdBullets() >= 0) {
                    idleSearch(orders, myState, myState.time, moveCtrl, passing);
                    return;
                }
            }
            orbit(orders, myState.heading, myState.location, enemyLocation, myState.time);
            return;
        }
        // TREE-1: the path tree, when on, drives in place of the surf while the tick budget allows.
        if (treeMode > 0 && goToAllowed && treeMove(orders, myState, moveCtrl, enemyLocation)) return;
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
        // COUNTER-1: with go-to forced, every wave is surfed by stop points.
        if (surfWave != lastWaveSurfed) mode = goToAlways ? Mode.GO_TO : nextMode;
        if ((planMode & PLAN_ON) != 0 && mode != Mode.GO_TO && goToAllowed) {
            planSurf(orders, myState, moveCtrl, surfWave, wavesToSurf);
        } else if (mode == Mode.GO_TO && goToAllowed) {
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
                       Point2D.Double enemyLocation, long time) {
        // COUNTER-5: the no-wave orbit shows the same band of speeds as the surf.
        orders.maxVelocity(flutterCap(time, Rules.MAX_VELOCITY));
        // The bearing from the enemy to us: the "straight away" direction.
        double orbitAbsBearing = DiaUtils.absoluteBearing(enemyLocation, myLocation);
        double retreatAngle = orbitAttackAngle(myLocation.distance(enemyLocation));

        // Perpendicular to that bearing plus the attack angle, on each side. A positive attack
        // angle (too far) turns both headings toward the enemy, a negative one away from it.

        double ccwAngle = orbitAbsBearing + SurfOption.COUNTER_CLOCKWISE.direction
            * (Math.PI / 2 + retreatAngle);
        ccwAngle = battleField.wallSmoothing(myLocation, ccwAngle,
            SurfOption.COUNTER_CLOCKWISE.direction, wallStick);

        double cwAngle = orbitAbsBearing + SurfOption.CLOCKWISE.direction
            * (Math.PI / 2 + retreatAngle);
        cwAngle = battleField.wallSmoothing(myLocation, cwAngle,
            SurfOption.CLOCKWISE.direction, wallStick);

        // Take the side whose heading, after wall smoothing, stays closer to straight away
        // from the enemy (a wall bends a heading toward it); ties go counter-clockwise.
        // RAM-1: while the rammer response is active, take the other side instead, so a
        // charging enemy meets a less predictable path than the same side every tick.
        boolean clockwise = Math.abs(Angles.normalRelativeAngle(cwAngle - orbitAbsBearing))
            < Math.abs(Angles.normalRelativeAngle(ccwAngle - orbitAbsBearing));
        if (rammerActive) clockwise = !clockwise;
        // MOVE-101: with a hold margin set, the side the last tick (or the last surf) took stays unless the
        // other side's smoothed heading is closer to straight away by more than the margin.
        if (orbitHold > 0 && !rammerActive && sideKnown) {
            double cwDev = Math.abs(Angles.normalRelativeAngle(cwAngle - orbitAbsBearing));
            double ccwDev = Math.abs(Angles.normalRelativeAngle(ccwAngle - orbitAbsBearing));
            boolean heldCw = lastSurfOption == SurfOption.CLOCKWISE;
            double heldDev = heldCw ? cwDev : ccwDev;
            double otherDev = heldCw ? ccwDev : cwDev;
            clockwise = heldDev <= otherDev + orbitHold ? heldCw : !heldCw;
        }
        sideKnown = true;
        if (planTrace != null) {
            // ORB,time,side (1 clockwise, 0 counter-clockwise): the no-wave orbit's side each tick
            planTrace.accept("ORB," + time + "," + (clockwise ? 1 : 0));
        }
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
            spotKept = null;
            if (spot > 0) {
                for (int i = 0; i < spotStops.length; i++) spotStops[i] = spot == 2 || spotDraw(2) == 0;
            }
        }

        // CROWD-14: the plain mover's orbit, for this tick's ratings and drive.
        roundEnemy = (plain & 1) != 0 && wholeEnemy != null && moveCtrl.crowdBullets() >= 0;
        boolean goingClockwise = lastSurfOption == SurfOption.CLOCKWISE;
        // AES-1: the wave's first rating is recorded, with every option's terms.
        double[][] captures = null;
        if (aesRecord && !moveCtrl.hasOptions(surfWave)) {
            captures = new double[SurfOption.values().length][];
            for (int o = 0; o < captures.length; o++) captures[o] = AesRecord.capture(moveCtrl.viewCount());
        }
        cruiseSpeed = Rules.MAX_VELOCITY;
        fluttering = flutter > 0;
        updateSurfDangers(myState, moveCtrl, wavesToSurf, goingClockwise,
            captures != null, captures);
        // COUNTER-4: the same two orbits at the second speed; kept when clearly cheaper.
        if (gear > 0) regear(myState, moveCtrl, wavesToSurf, goingClockwise, surfWave);

        double ccwDanger = surfOptionDangers.getOrDefault(SurfOption.COUNTER_CLOCKWISE, 0.0);
        double stopDanger = surfOptionDangers.getOrDefault(SurfOption.STOP, 0.0);
        double cwDanger = surfOptionDangers.getOrDefault(SurfOption.CLOCKWISE, 0.0);

        SurfOption pick = choose(ccwDanger, stopDanger, cwDanger, lastSurfOption, steadyOrbit, reverseShare, flipBias);
        if (planTrace != null) {
            // SRF,time,waveFireTime,ccwDanger,stopDanger,cwDanger,pick: always the raw prices (MOVE-102).
            planTrace.accept("SRF," + myState.time + "," + surfWave.fireTime + ","
                + String.format("%.5f", surfOptionRaw.getOrDefault(SurfOption.COUNTER_CLOCKWISE, 0.0)) + ","
                + String.format("%.5f", surfOptionRaw.getOrDefault(SurfOption.STOP, 0.0)) + ","
                + String.format("%.5f", surfOptionRaw.getOrDefault(SurfOption.CLOCKWISE, 0.0)) + "," + pick.name());
            // SRC,time,waveFireTime,ccw/stop/cw certain shadow share,ccw/stop/cw shadowed share: the first
            // wave's footprint of each option as our bullets' shadows cover it (MOVE-102 bench read).
            StringBuilder src = new StringBuilder("SRC," + myState.time + "," + surfWave.fireTime);
            SurfOption[] order = {SurfOption.COUNTER_CLOCKWISE, SurfOption.STOP, SurfOption.CLOCKWISE};
            for (int k = 0; k < 2; k++) {
                for (SurfOption o : order) {
                    double[] c = surfOptionCover.get(o);
                    src.append(',').append(String.format(java.util.Locale.ROOT, "%.3f", c == null ? 0.0 : c[k]));
                }
            }
            planTrace.accept(src.toString());
            // SRI,time,waveFireTime,then ccw/stop/cw low,high: the firing angles (absolute radians from the wave's
            // source) each option leaves hit on this wave, so a read can ask which option a fired bullet would have hit.
            StringBuilder sri = new StringBuilder("SRI," + myState.time + "," + surfWave.fireTime);
            for (SurfOption o : order) {
                List<PlanInterval> ch = surfOptionChains.get(o);
                PlanInterval pi = ch == null || ch.isEmpty() ? null : ch.get(0);
                if (pi == null || pi.wave != surfWave) sri.append(",,");
                else sri.append(',').append(String.format(java.util.Locale.ROOT, "%.5f,%.5f", pi.low, pi.high));
            }
            planTrace.accept(sri.toString());
        }
        boolean takeStop = pick == SurfOption.STOP;
        boolean takeClockwise = pick == SurfOption.CLOCKWISE;

        // CROWD-19: the spot legs, rated beside the three options; one is driven only when it is the cheapest of all.
        SpotLeg spotLeg = spot > 0 && moveCtrl.crowdBullets() >= 0
            ? bestSpotLeg(myState, moveCtrl, surfWave, wavesToSurf, goingClockwise,
                surfOptionRaw.getOrDefault(pick, 0.0))
            : null;
        spotKept = spotLeg;

        Point2D.Double surfDest;
        SurfOption chosen;
        if (spotLeg != null) {
            spotTicks++;
            chosen = spotLeg.side;
            lastSurfOption = chosen;
            orders.maxVelocity(capAt(myState.time, spotLeg.limit(myState.time)));
            lastSurfDestination = surfOptionDestinations.get(chosen);
            surfDest = lastSurfDestination;
            stopDestination = null;
            surfOptionChains.put(chosen, spotLeg.chain);
        } else if (takeStop) {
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
            // COUNTER-4: driven at the speed the options were rated at (full speed unless the gear was taken).
            // COUNTER-5: capped as the prediction capped this tick.
            orders.maxVelocity(capAt(myState.time, cruiseSpeed));
            if (cruiseSpeed < Rules.MAX_VELOCITY) gearTicks++;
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
                totals[o.ordinal()] = surfOptionRaw.getOrDefault(o, Double.NaN);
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
        double goAngle;
        if (roundEnemy) {
            goAngle = roundHeading(myState.location, lastSurfOption.direction);
        } else {
            goAngle = DiaUtils.absoluteBearing(myState.location, surfDest);
            goAngle = battleField.wallSmoothing(myState.location, goAngle,
                lastSurfOption.direction, wallStick);
        }
        DiaUtils.setBackAsFront(orders, myState.heading, goAngle);
    }

    /** CROWD-19: how many ticks short of the place a leg that is to stop there starts to brake. */
    private static final int SPOT_BRAKE_LEAD = 2;
    /** CROWD-19: the ticks lost getting from a standstill to full speed, and those lost braking to one from full speed. */
    private static final double SPOT_START_LOSS = 3.5;
    private static final double SPOT_BRAKE_LOSS = 2.5;

    /**
     * CROWD-19: rates the spot legs on the first wave and returns the cheapest when it is cheaper than
     * {@code toBeat}, the price of the option the surf would otherwise drive; null when none is.
     *
     * <p>A spot is, on one orbit, the place before the wave reaches us where a body would hold least of the
     * crowd's picture. One leg a side is made for it, its arrival drawn (or always a stop), and the leg driven
     * last tick is rated again, so a drawn leg lasts while it stays the cheapest.</p>
     */
    private SpotLeg bestSpotLeg(RobotState myState, MoveController moveCtrl, Wave surfWave, int wavesToSurf,
                                boolean goingClockwise, double toBeat) {
        List<SpotLeg> legs = new ArrayList<>(3);
        if (spotKept != null && spotKept.wave == surfWave) {
            legs.add(new SpotLeg(spotKept.side, spotKept.before, spotKept.after, spotKept.change, surfWave));
        }
        for (SurfOption side : new SurfOption[] {SurfOption.COUNTER_CLOCKWISE, SurfOption.CLOCKWISE}) {
            SpotLeg made = makeSpotLeg(myState, moveCtrl, surfWave, side);
            if (made != null) legs.add(made);
        }
        SpotLeg best = null;
        double bestDanger = toBeat;
        for (SpotLeg l : legs) {
            Point2D.Double kept = surfOptionDestinations.get(l.side);
            spotRating = l;
            l.danger = checkDanger(myState, moveCtrl, myState, l.side, goingClockwise, 0, wavesToSurf,
                Double.POSITIVE_INFINITY, new RobotStateLog());
            spotRating = null;
            l.chain = lastChain;
            if (kept != null) surfOptionDestinations.put(l.side, kept);
            if (l.danger < bestDanger) {
                bestDanger = l.danger;
                best = l;
            }
        }
        return best;
    }

    /**
     * CROWD-19: the spot leg of one side, or null when the cheapest place on that orbit is where we stand
     * (the stop) or where the orbit ends anyway (the orbit itself).
     */
    private SpotLeg makeSpotLeg(RobotState myState, MoveController moveCtrl, Wave surfWave, SurfOption side) {
        Point2D.Double dest = surfOptionDestinations.get(side);
        if (dest == null) return null;
        // The orbit's places until the wave's front reaches us, and what a body at each would hold.
        RobotState at = myState;
        int best = -1;
        int count = 0;
        double least = Double.POSITIVE_INFINITY;
        long bestTime = myState.time;
        while (count < 200 && surfWave.checkWavePosition(at) == Wave.WavePosition.MIDAIR) {
            double distance = Math.max(1.0, surfWave.sourceLocation.distance(at.location));
            double held = moveCtrl.getDangerScore(surfWave, new Wave.Intersection(
                DiaUtils.absoluteBearing(surfWave.sourceLocation, at.location), Math.atan(26.0 / distance)), 0);
            if (held < least) {
                least = held;
                best = count;
                bestTime = at.time;
            }
            at = predictSurfLocation(at, dest, capAt(at.time, Rules.MAX_VELOCITY), side);
            count++;
        }
        long arrival = at.time;
        boolean stop = spotStops[side.ordinal()];
        if (spot == 3) {
            // A fresh draw every tick, of the arrival and, half the time, of the place: over a wave's flight
            // many legs are tried, and the one driven is kept and rated again, so the best so far stays.
            stop = spotDraw(2) == 0;
            if (count > 2 && spotDraw(2) == 0) {
                best = 1 + spotDraw(count - 2);
                bestTime = myState.time + best;
            }
        }
        if (best <= 0 || best >= count - 1) return null;
        if (stop) {
            return new SpotLeg(side, Rules.MAX_VELOCITY, 0.0, Math.max(myState.time, bestTime - SPOT_BRAKE_LEAD), surfWave);
        }
        // Still moving when the wave comes: wait, then run, when there is time to get back to speed;
        // otherwise one lower limit all the way.
        double wait = (arrival - bestTime) - SPOT_START_LOSS - SPOT_BRAKE_LOSS * Math.abs(myState.velocity) / Rules.MAX_VELOCITY;
        if (wait >= 1.0) {
            return new SpotLeg(side, 0.0, Rules.MAX_VELOCITY, myState.time + Math.round(wait), surfWave);
        }
        double slow = Rules.MAX_VELOCITY * (bestTime - myState.time) / Math.max(1.0, arrival - myState.time);
        return new SpotLeg(side, slow, slow, myState.time, surfWave);
    }

    /**
     * COUNTER-4: rates both orbits again at the second cruise speed and keeps those ratings when their best
     * is under {@link #GEAR_MARGIN} of the best full-speed option (under all of it while the gear is already
     * in on this wave, so the gear is not hunted tick by tick). Otherwise the full-speed ratings are put
     * back. The stop is the same at either speed and is rated once.
     */
    private void regear(RobotState myState, MoveController moveCtrl, int wavesToSurf,
                        boolean goingClockwise, Wave surfWave) {
        SurfOption[] orbits = {SurfOption.COUNTER_CLOCKWISE, SurfOption.CLOCKWISE};
        double fullBest = Double.POSITIVE_INFINITY;
        for (SurfOption o : SurfOption.values()) {
            fullBest = Math.min(fullBest, surfOptionDangers.getOrDefault(o, Double.POSITIVE_INFINITY));
        }
        Map<SurfOption, Double> dangers = new EnumMap<>(SurfOption.class);
        Map<SurfOption, Double> raws = new EnumMap<>(SurfOption.class);
        Map<SurfOption, double[]> covers = new EnumMap<>(SurfOption.class);
        Map<SurfOption, List<PlanInterval>> chains = new EnumMap<>(SurfOption.class);
        Map<SurfOption, Point2D.Double> dests = new EnumMap<>(SurfOption.class);
        for (SurfOption o : orbits) {
            dangers.put(o, surfOptionDangers.get(o));
            raws.put(o, surfOptionRaw.get(o));
            covers.put(o, surfOptionCover.get(o));
            chains.put(o, surfOptionChains.get(o));
            dests.put(o, surfOptionDestinations.get(o));
        }
        cruiseSpeed = gear;
        double slowBest = Double.POSITIVE_INFINITY;
        for (SurfOption o : orbits) {
            firstWaveCover = 0;
            firstWaveShadowed = 0;
            double danger = checkDanger(myState, moveCtrl, myState, o, goingClockwise, 0, wavesToSurf,
                Double.POSITIVE_INFINITY, new RobotStateLog());
            double rated = shadowDiscount > 0 ? ShadowDiscount.apply(danger, firstWaveCover, shadowDiscount) : danger;
            surfOptionDangers.put(o, rated);
            surfOptionRaw.put(o, danger);
            if (planTrace != null) surfOptionCover.put(o, new double[] {firstWaveCover, firstWaveShadowed});
            surfOptionChains.put(o, lastChain);
            slowBest = Math.min(slowBest, rated);
        }
        double bar = gearedWave == surfWave ? 1.0 : GEAR_MARGIN;
        if (slowBest < bar * fullBest) {
            gearedWave = surfWave;
            return;
        }
        cruiseSpeed = Rules.MAX_VELOCITY;
        gearedWave = null;
        for (SurfOption o : orbits) {
            put(surfOptionDangers, o, dangers.get(o));
            put(surfOptionRaw, o, raws.get(o));
            put(surfOptionCover, o, covers.get(o));
            put(surfOptionChains, o, chains.get(o));
            put(surfOptionDestinations, o, dests.get(o));
        }
    }

    /** Puts {@code v} back under {@code k}, or clears the entry when there was none. */
    private static <V> void put(Map<SurfOption, V> m, SurfOption k, V v) {
        if (v == null) m.remove(k);
        else m.put(k, v);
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
            firstWaveCover = 0;
            firstWaveShadowed = 0;
            double danger = checkDanger(myState, moveCtrl, myState, option,
                goingClockwise, 0, wavesToSurf, bestDanger, new RobotStateLog());
            aesCapture = null;
            // MOVE-102: the option is chosen on its price less the certain-shadow discount, which can take
            // it under a cheaper option's, so no option is cut off on its raw price: each total is whole.
            double rated = shadowDiscount > 0 ? ShadowDiscount.apply(danger, firstWaveCover, shadowDiscount) : danger;
            surfOptionDangers.put(option, rated);
            surfOptionRaw.put(option, danger);
            if (planTrace != null) surfOptionCover.put(option, new double[] {firstWaveCover, firstWaveShadowed});
            surfOptionChains.put(option, lastChain);
            if (!complete && !(shadowDiscount > 0)) bestDanger = Math.min(bestDanger, danger);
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
        // CROWD-11: a whole plan's price is not its waves' sum, so no option is cut off on a part of it.
        if (wholeOn(moveCtrl)) cutoff = Double.POSITIVE_INFINITY;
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
        // COUNTER-4: the first wave's orbit runs at the speed being rated; later waves at full speed.
        double maxVelocity = option == SurfOption.STOP ? 0
            : surfWaveIndex == 0 ? cruiseSpeed : Rules.MAX_VELOCITY;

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
        // CROWD-11: a leg of a whole plan ends when its wave has passed all of us, not at our centre.
        boolean legFull = wholeOn(moveCtrl);
        // CROWD-19: the spot leg being rated, on the first wave only; the legs after it are the three options.
        SpotLeg leg = surfWaveIndex == 0 ? spotRating : null;
        spotRating = null;

        do {
            // The first tick the wave will reach our hit box within the tick (capping the test
            // at BREAKING_FRONT makes it answer "reaching us or not"): collect every state
            // from here until the wave is wholly past, predicted as if we brake to a stop
            // from this tick. Those states give the intersection the wave is scored at.
            // MOVE-92: with the drive-through on they keep the option's own drive instead, the path the
            // next wave's leg starts from (a stop's drive is the brake, so a stop is scored the same).
            // CROWD-11: the wave is priced on the states the leg really drives through, to the tick it has gone.
            if (legFull && surfWave.checkWavePosition(predicted,
                    Wave.WavePosition.BREAKING_FRONT) == Wave.WavePosition.BREAKING_FRONT) {
                if (surfWave.checkWavePosition(predicted, true) != Wave.WavePosition.GONE) dangerStates.add(predicted);
                waveHit = true;
            }
            if (!waveHit && surfWave.checkWavePosition(predicted,
                    Wave.WavePosition.BREAKING_FRONT) == Wave.WavePosition.BREAKING_FRONT) {
                RobotState ds = predicted;
                do {
                    dangerStates.add(ds);
                    // CROWD-19: a spot leg's drive-through keeps the leg's own limit for the tick.
                    double crossVelocity = !driveThrough ? 0 : leg == null ? maxVelocity : leg.limit(ds.time);
                    ds = predictSurfLocation(ds, surfDest, capAt(ds.time, crossVelocity), smoothOption);
                } while (surfWave.checkWavePosition(ds, true) != Wave.WavePosition.GONE);
                waveHit = true;
            }

            // Stop the leg once the wave reaches our centre: the next wave's leg starts here.
            Wave.WavePosition pos = surfWave.checkWavePosition(predicted, true);
            if ((!legFull && pos == Wave.WavePosition.BREAKING_CENTER)
                    || pos == Wave.WavePosition.GONE) {
                passedState = predicted;
                wavePassed = true;
                continue;
            }
            predictedLog.addState(predicted);
            // CROWD-19: a spot leg on the first wave drives at its own limit for the tick.
            double limit = leg == null ? maxVelocity : leg.limit(predicted.time);
            predicted = predictSurfLocation(predicted, surfDest, capAt(predicted.time, limit), smoothOption);
        } while (!wavePassed);

        double danger = waveDanger(myState, moveCtrl, surfWave, surfWaveIndex, dangerStates,
            startState.location, passedState.location);
        if (option == SurfOption.STOP) danger *= cruise;
        PlanInterval own = lastLeg;
        // CROWD-15: the option also pays for the waves still passing over us, on its own first ticks.
        if (surfWaveIndex == 0 && (touch & 1) != 0) {
            List<Wave> passing = moveCtrl.passingWaves(myState);
            if (!passing.isEmpty()) {
                List<RobotState> driven = new ArrayList<>(TOUCH_TICKS);
                RobotState at = startState;
                for (int t = 0; t < TOUCH_TICKS; t++) {
                    driven.add(at);
                    double limit = leg == null ? maxVelocity : leg.limit(at.time);
                    at = predictSurfLocation(at, surfDest, capAt(at.time, limit), smoothOption);
                }
                danger += passingPrice(moveCtrl, passing, driven);
            }
        }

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
            danger += surfWaveIndex == 0 ? nextMin * wave2 : nextMin;
            // MOVE-8: the plan goes on along the cheapest of the three (the first on a tie).
            nextChain = nextCcw == nextMin ? chainCcw : nextStop == nextMin ? chainStop : lastChain;
        }
        lastChain = chain(own, nextChain);
        // CROWD-11: the whole plan, on its floor, times the factor for where its first leg ends.
        if (surfWaveIndex == 0 && (plain & 8) != 0 && wholeEnemy != null && !wholeOn(moveCtrl)) {
            // CROWD-14: the same factor on the ordinary price, with the legs as they are.
            danger = (PlanFactor.FLOOR + danger) * PlanFactor.factor(myState.location, passedState.location,
                wholeEnemy, surfWave.bulletSpeed(), battleField);
        }
        if (surfWaveIndex == 0 && wholeOn(moveCtrl)) {
            danger = (PlanFactor.FLOOR + danger) * PlanFactor.factor(myState.location, passedState.location,
                wholeEnemy, surfWave.bulletSpeed(), battleField);
        }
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
        Wave.Intersection footprint = surfWave.preciseIntersection(dangerStates);
        // MOVE-93: a plan priced on a gap between data points looks free; pricing it on a wider footprint
        // takes in the data either side of the gap. The published leg keeps the true footprint.
        Wave.Intersection intersection = footprint != null && scorePad > 0 && surfWaveIndex == 0
            ? new Wave.Intersection(footprint.angle, footprint.bandwidth + scorePad * surfWave.maxEscapeAngle()) : footprint;
        // The enemy's normalised hit rate is added to the views' score, so every wave from a
        // gun that hits us often weighs more, even where the views see no danger.
        double hitRate = moveCtrl.normalizedEnemyHitRate();
        // MOVE-1: a bullet fired into a shadow dies on one of ours before it reaches us. The
        // views' score already counts only what the shadows let through (MOVE-3); the hit-rate
        // term, which has no angle, keeps 1 - (certain + possible / 2) of its weight.
        double shadowed = surfWave.shadowedFraction(intersection);
        if (surfWaveIndex == 0 && (shadowDiscount > 0 || planTrace != null)) {
            firstWaveCover = surfWave.certainShadowedFraction(intersection);
            firstWaveShadowed = shadowed;
        }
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
        // MOVE-8: what the gun is told about this wave, before the damage and timing scale it.
        lastLeg = footprint == null ? null : PlanInterval.of(surfWave, footprint, danger);
        if (treeBare || wholeOn(moveCtrl)) {
            // CROWD-11, TREE-4: the wave's share of the picture alone, heavier for a stronger and a nearer bullet.
            double ticks = Math.max(1.0, (myState.location.distance(surfWave.sourceLocation)
                - surfWave.distanceTraveled(myState.time)) / surfWave.bulletSpeed());
            return viewScore * (0.2 + surfWave.bulletPower()) / Math.sqrt(4.0 + ticks);
        }
        // MOVE-97: the reversal-timed gun's aim costs more where this option meets the wave. It only
        // ranks the options, so it is applied after the published leg, which the gun reads as a hit chance.
        double revWeight = reversalPrior();
        if (revWeight > 0 && intersection != null) {
            double aim = surfWave.firingAngle(reversalAimFactor(surfWave.targetTicksSinceReversal));
            double off = Math.abs(Angles.normalRelativeAngle(intersection.angle - aim)) - intersection.bandwidth;
            double gf = Math.max(0, off) / surfWave.maxEscapeAngle();
            danger *= 1 + revWeight * Math.exp(-gf * gf / (2 * REV_PRIOR_SPREAD * REV_PRIOR_SPREAD));
        }
        // MOVE-99: the same for the aim the gun has been seen to take at this wave's band of the keyed feature.
        if (featureAim != null && intersection != null) {
            double learned = featureAim.aim(surfWave);
            if (!Double.isNaN(learned)) {
                double aim = surfWave.firingAngle(learned);
                double off = Math.abs(Angles.normalRelativeAngle(intersection.angle - aim)) - intersection.bandwidth;
                double gf = Math.max(0, off) / surfWave.maxEscapeAngle();
                danger *= 1 + featureAimWeight * Math.exp(-gf * gf / (2 * REV_PRIOR_SPREAD * REV_PRIOR_SPREAD));
            }
        }
        // COUNTER-3: this wave's own preference over its firing angles. Like MOVE-97 it only ranks the
        // options, so the published leg above does not carry it.
        if (mix > 0 && intersection != null) danger *= 1 + mix * MixField.at(surfWave, intersection.angle);
        // Robocode's damage: 4 * power, plus 2 * (power - 1) above power 1.
        danger *= Rules.getBulletDamage(surfWave.bulletPower());
        // WAVE-3: a wave whose power came from an ambiguous wall-hit split is trusted at half.
        if (surfWave.uncertain) danger *= 0.5;

        // Ticks until the wave reaches our centre as we stand now, at least 1: a wave about
        // to arrive weighs more than one far off.
        double currentDist = myState.location.distance(surfWave.sourceLocation);
        double currentWaveDist = currentDist - surfWave.distanceTraveled(myState.time);
        double timeToImpact = Math.max(1.0, currentWaveDist / surfWave.bulletSpeed());
        if ((planMode & (PLAN_ON | PLAN_NO_TIME_WEIGHT)) != (PLAN_ON | PLAN_NO_TIME_WEIGHT)) danger /= timeToImpact;

        Point2D.Double distancingFrom = surfWave.sourceLocation;
        // CROWD-14: with the end-place price on, the plan pays once for where its first leg ends instead.
        // TREE-4: the tree's position factor, when on, stands in for the distance, rail and escape terms.
        boolean placed = (plain & 8) != 0 && wholeEnemy != null;
        if (!placed && !treeBare) {
            danger *= hardPin ? hardPinFactor(start, passed, distancingFrom, desiredDistance)
                : distancingDanger(start, passed, distancingFrom);
        }
        if (!treeBare) danger *= railFactor(dangerStates, surfWave.sourceLocation);
        double escape = placed || treeBare ? 1.0 : escapeFactor(passed, surfWave);
        danger *= escape;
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

    /**
     * MOVE-108: {@code share^-escapeMul}, where share is the in-field escape range at {@code passed} over the
     * open-field range. A point where the walls cut our room to dodge the wave costs more; 1 when off.
     */
    private double escapeFactor(Point2D.Double passed, Wave surfWave) {
        if (escapeMul <= 0) return 1.0;
        double share = hadur117.core.physics.EscapeRange.share(battleField.width, battleField.height, surfWave.sourceLocation, passed,
            surfWave.bulletSpeed());
        return Math.pow(share, -escapeMul);
    }

    /** MOVE-108: sets the power of the escape-range share on each wave's price (0 is off). */
    public void setEscapeMul(double power) {
        this.escapeMul = power;
    }

    /** MOVE-100: the wall band is the strip this near a wall, px. */
    static final double RAIL_BAND = 30.0;

    /**
     * MOVE-100: 1 less {@code rail} times the share of the states the wave crosses us in that lie inside
     * {@link #RAIL_BAND} of a wall, while the enemy is at the target distance or further when the wave breaks; 1 otherwise.
     */
    private double railFactor(List<RobotState> dangerStates, Point2D.Double source) {
        if (rail <= 0 || dangerStates.isEmpty()) return 1.0;
        int near = 0;
        int far = 0;
        for (RobotState st : dangerStates) {
            Point2D.Double l = st.location;
            if (source.distance(l) >= desiredDistance) far++;
            double wall = Math.min(Math.min(l.x, battleField.width - l.x), Math.min(l.y, battleField.height - l.y));
            if (wall < RAIL_BAND) near++;
        }
        if (far * 2 < dangerStates.size()) return 1.0;
        return 1.0 - rail * near / dangerStates.size();
    }

    // MOVE-93: the committed-plan surf.

    /** The plan surf is on; the other bits switch its parts. */
    public static final int PLAN_ON = 1;
    /** Waves are scored without the 1 / time-to-impact weight. */
    public static final int PLAN_NO_TIME_WEIGHT = 2;
    /** The plan is chosen again every tick, with no commitment (an ablation). */
    public static final int PLAN_NO_COMMIT = 32;
    /** The family holds plans with two reversals as well as one. */
    public static final int PLAN_TWO_FLIPS = 64;
    /** The family holds the two steady plans only, no reversal (an ablation: the plan surf's own base). */
    public static final int PLAN_STEADY_ONLY = 128;
    /** MOVE-93: the three-option surf's stop is rated beside the plans and taken when it is no worse. */
    public static final int PLAN_STOP = 256;
    /** Floor ties go to the plan on the current side with the fewest flips, and the stop must win strictly. */
    public static final int PLAN_TIE = 512;

    /** MOVE-93 bench read: {@code true} adds a PLA record per family path on the first tick of each surfed wave. */
    public void setPlanTraceAll(boolean all) {
        planTraceAll = all;
    }

    /** MOVE-93 bench read: sends a PLN record each tick the plan surf drives (null stops it). */
    public void setPlanTrace(java.util.function.Consumer<String> sink) {
        planTrace = sink;
    }

    /** MOVE-93: how much less danger than the incumbent's an alternative plan needs to replace it. */
    public void setPlanMargin(double margin) {
        planMargin = margin;
    }

    /** MOVE-93: sets the price floor: a path is scored by the larger of its danger and this (0 is off). */
    public void setPlanFloor(double floor) {
        planFloor = floor;
    }

    /** MOVE-100: price the wall band down by this share while the enemy is at the target distance or further. */
    public void setRail(double rail) {
        this.rail = rail;
    }

    /**
     * MOVE-102: rate the three options on their price times {@code exp(-k * cover^2)}, where cover is
     * the share of us our bullets certainly shadow on the first wave.
     *
     * @param k the weight; 0 or less switches it off
     */
    public void setShadowDiscount(double k) {
        this.shadowDiscount = Math.max(0, k);
    }

    /** SURF-1: multiply the second wave's best danger, as the first wave's price adds it, by this (1 is off). */
    public void setWave2(double wave2) {
        this.wave2 = Math.max(0, wave2);
    }

    /** MOVE-100: multiply the stop option's danger by this, so standing still costs more (over 1) or less. */
    public void setCruise(double cruise) {
        this.cruise = cruise;
    }

    /**
     * COUNTER-1 (Sidestep): surf every wave by stop points along both orbits, from the first wave on, so the
     * end of a dodge can be placed between the three options' ends.
     *
     * @param on whether go-to surfing is forced
     */
    public void setGoToAlways(boolean on) {
        goToAlways = on;
    }

    /** COUNTER-1: whether go-to surfing is forced. */
    public boolean goToAlways() {
        return goToAlways;
    }

    /**
     * COUNTER-2 (Matador): the go-to surf multiplies a candidate's first-wave danger by
     * {@code 1 + cost * travel / farthest}, where travel is the candidate's distance from us and farthest the
     * largest such distance among the candidates. Above 0 the nearer of two like-priced ends wins (a narrow
     * dodge); below 0 the farther one does.
     *
     * @param cost the share, -0.9 to 3; 0 is off
     */
    public void setNearCost(double cost) {
        nearCost = cost;
    }

    /** COUNTER-2: the go-to surf's price on travel. */
    public double nearCost() {
        return nearCost;
    }

    /**
     * COUNTER-3 (Shuffle): every option's danger on a wave is multiplied by {@code 1 + mix * field}, the
     * field being {@link MixField}'s draw for that wave at the option's firing angle.
     *
     * @param mix the field's size, 0 to 0.9; 0 is off
     */
    public void setMix(double mix) {
        this.mix = mix;
    }

    /** COUNTER-3: the size of the per-wave preference field. */
    public double mix() {
        return mix;
    }

    /**
     * COUNTER-4 (Gearbox): the three-option surf also rates both orbits at this cruise speed on the first
     * wave and drives the slower pair when its best is clearly cheaper, so a dodge can end between a stop and
     * a full-speed orbit without stopping.
     *
     * @param speed the second cruise speed in px a tick, 1 to 7.5; 0 is off
     */
    public void setGear(double speed) {
        gear = speed;
    }

    /** COUNTER-4: the second cruise speed; 0 when off. */
    public double gear() {
        return gear;
    }

    /** COUNTER-4: ticks driven on the second speed so far. */
    public long gearTicks() {
        return gearTicks;
    }

    /**
     * COUNTER-5 (Flutter): each tick the three-option surf and the no-wave orbit cap our speed at the cruise
     * speed less a share of this band, the share drawn from the tick by a fixed hash. The surf's predictions
     * use the same cap for every future tick, so the plan and the drive agree; to their gun our speed and
     * acceleration read differently from tick to tick whatever we mean to do.
     *
     * @param band the band's width in px a tick, 0 to 2; 0 is off
     */
    public void setFlutter(double band) {
        flutter = band;
    }

    /** COUNTER-5: the band's width; 0 when off. */
    public double flutter() {
        return flutter;
    }

    /**
     * COUNTER-5: the speed cap on {@code time} for a cruise speed of {@code speed}: the speed less the band
     * times a number in [0, 1) fixed by the tick and the round, never under 1 px a tick.
     *
     * @param time the tick the cap is ordered on
     * @param speed the cruise speed, in px a tick
     * @return the cap, in px a tick
     */
    double flutterCap(long time, double speed) {
        if (flutter <= 0 || speed <= 0) return speed;
        double share = MixField.unit(MixField.mix(time * 0x9E3779B97F4A7C15L + flutterKey));
        return Math.max(1.0, speed - flutter * share);
    }

    /** COUNTER-5: {@link #flutterCap} while the three-option surf rates or drives, the plain speed otherwise. */
    private double capAt(long time, double speed) {
        return fluttering ? flutterCap(time, speed) : speed;
    }

    /** COUNTER-4, a seam for tests: the speed the next {@link #checkDanger} call rates the first wave's orbits at. */
    void rateAt(double speed) {
        cruiseSpeed = speed;
    }

    /** COUNTER-4, a seam for tests: the speed the last surf rated and drove its orbit at. */
    double cruiseSpeed() {
        return cruiseSpeed;
    }

    /** MOVE-93: widen each plan's footprint on the wave by this share of the wave's escape angle when pricing it. */
    public void setPlanPad(double pad) {
        planPad = pad;
    }

    /** Lower is preferred: plans on the side we are driving now, then fewer flips. */
    private int tieRank(CommittedPlan p, long time) {
        int side = p.sideAt(time);
        boolean sameSide = lastSurfOption != null && side == lastSurfOption.direction;
        return (sameSide ? 0 : 10) + p.flipCount();
    }

    /** MOVE-93: the price floor in force. */
    public double planFloor() {
        return planFloor;
    }

    /** MOVE-93: the margin in force. */
    public double planMargin() {
        return planMargin;
    }

    /**
     * The committed-plan surf: each tick the incumbent plan is rated beside the whole family, and a plan
     * replaces it only by undercutting its danger by the margin, so a plan holds while it is nearly as good
     * as any other (a plan fixed until a trigger lost 29 points on the first bench: nothing could turn it
     * round when the wave's danger moved). The danger model, the predictor and the drive are the
     * three-option surf's own.
     */
    private void planSurf(BotOrders.Builder orders, RobotState myState,
                          MoveController moveCtrl, Wave surfWave, int wavesToSurf) {
        if (surfWave != lastWaveSurfed) {
            moveCtrl.clearNeighborCache();
            lastWaveSurfed = surfWave;
            lastSurfDestination = null;
            stopDestination = null;
            plan = null;
        }
        Point2D.Double destCw = planDestination(surfWave, myState, SurfOption.CLOCKWISE);
        Point2D.Double destCcw = planDestination(surfWave, myState, SurfOption.COUNTER_CLOCKWISE);

        boolean noCommit = (planMode & PLAN_NO_COMMIT) != 0;
        CommittedPlan chosen = plan;
        double chosenDanger = Double.NaN;
        List<PlanInterval> chosenChain = List.of();
        if (plan != null) {
            chosenDanger = planDanger(myState, moveCtrl, surfWave, plan, destCw, destCcw, wavesToSurf);
            chosenChain = lastChain;
        }
        int horizon = planHorizon(myState, surfWave, destCw);
        double bar = plan == null || noCommit ? Double.POSITIVE_INFINITY : Math.max(chosenDanger, planFloor) * (1 - planMargin);
        double best = Double.POSITIVE_INFINITY;
        CommittedPlan bestPlan = null;
        List<PlanInterval> bestChain = List.of();
        double bestSteady = Double.POSITIVE_INFINITY;
        double bestScore = Double.POSITIVE_INFINITY;
        for (CommittedPlan candidate : CommittedPlan.family(horizon, (planMode & PLAN_TWO_FLIPS) != 0, myState.time)) {
            if ((planMode & PLAN_STEADY_ONLY) != 0 && candidate.flipCount() > 0) continue;
            double d = planDanger(myState, moveCtrl, surfWave, candidate, destCw, destCcw, wavesToSurf);
            if (planTrace != null && planTraceAll && planTraceAllWave != surfWave) {
                // PLA,time,waveFireTime,firstSide,flips(;),price,low,high: the path's price and the firing angles it leaves hit
                StringBuilder fa = new StringBuilder();
                for (int f : candidate.flips()) fa.append(fa.length() == 0 ? "" : ";").append(f);
                PlanInterval pi = lastChain.isEmpty() ? null : lastChain.get(0);
                planTrace.accept("PLA," + myState.time + "," + surfWave.fireTime + "," + candidate.firstSide() + ","
                    + (fa.length() == 0 ? "-" : fa) + "," + String.format(java.util.Locale.ROOT, "%.5f", d) + ","
                    + (pi == null || pi.wave != surfWave ? "," : String.format(java.util.Locale.ROOT, "%.5f,%.5f", pi.low, pi.high)));
            }
            if (candidate.flipCount() == 0) bestSteady = Math.min(bestSteady, d);
            double score = Math.max(d, planFloor);
            boolean tieWin = (planMode & PLAN_TIE) != 0 && bestPlan != null && score == bestScore
                && tieRank(candidate, myState.time) < tieRank(bestPlan, myState.time);
            if (score < bestScore || tieWin) {
                bestScore = score;
                best = d;
                bestPlan = candidate;
                bestChain = lastChain;
            }
        }
        planTraceAllWave = surfWave;
        if (plan == null || noCommit ? bestPlan != null : bestScore < bar) {
            chosen = bestPlan;
            chosenChain = bestChain;
        }
        plan = chosen;
        planChain = chosenChain;

        if ((planMode & PLAN_STOP) != 0) {
            double planned = plan == null || chosen != bestPlan ? chosenDanger : best;
            // the floor prices the stop as it prices the plans: both under it tie, and the stop is taken
            boolean tie = (planMode & PLAN_TIE) != 0;
            if (tie) planned = Math.min(planned, best);
            if (!tie) planned = Math.max(planned, planFloor);
            // The stop is priced on the same widened footprint as the plans, for the wave being surfed.
            scorePad = planPad;
            double stopDanger;
            try {
                stopDanger = checkDanger(myState, moveCtrl, myState, SurfOption.STOP,
                    lastSurfOption == SurfOption.CLOCKWISE, 0, wavesToSurf, Math.nextUp(planned), new RobotStateLog());
            } finally {
                scorePad = 0;
            }
            List<PlanInterval> stopChain = lastChain;
            Point2D.Double held = surfOptionDestinations.get(SurfOption.STOP);
            boolean stopWins = tie ? Math.max(stopDanger, planFloor) < Math.max(planned, planFloor) : Math.max(stopDanger, planFloor) <= planned;
            if (stopWins && (stopDestination != null || held != null)) {
                if (stopDestination == null) stopDestination = held;
                if (planTrace != null) {
                    // STP,time,waveFireTime,stopDanger,bestPlanPrice (the tick the stop wins; PLN is only written when driving)
                    planTrace.accept("STP," + myState.time + "," + surfWave.fireTime + ","
                        + String.format(java.util.Locale.ROOT, "%.5f", stopDanger) + ","
                        + String.format(java.util.Locale.ROOT, "%.5f", best));
                }
                orders.maxVelocity(0.0);
                lastSurfDestination = null;
                moveCtrl.publishPlan(stopChain);
                double stopAngle = DiaUtils.absoluteBearing(myState.location, stopDestination);
                stopAngle = battleField.wallSmoothing(myState.location, stopAngle, lastSurfOption.direction, wallStick);
                DiaUtils.setBackAsFront(orders, myState.heading, stopAngle);
                return;
            }
        }

        int side = plan.sideAt(myState.time);
        SurfOption option = side > 0 ? SurfOption.CLOCKWISE : SurfOption.COUNTER_CLOCKWISE;
        Point2D.Double dest = side > 0 ? destCw : destCcw;
        if (planTrace != null) {
            // PLN,time,waveFireTime,origin,horizon,firstSide,flips(;),sideNow,destX,destY
            StringBuilder fl = new StringBuilder();
            for (int f : plan.flips()) fl.append(fl.length() == 0 ? "" : ";").append(f);
            double price = chosen == bestPlan ? best : chosenDanger;
            planTrace.accept("PLN," + myState.time + "," + surfWave.fireTime + "," + plan.origin() + "," + horizon + ","
                + plan.firstSide() + "," + (fl.length() == 0 ? "-" : fl) + "," + side + ","
                + Math.round(dest.x) + "," + Math.round(dest.y) + "," + String.format("%.5f", price) + ","
                + String.format("%.5f", bestSteady));
        }
        orders.maxVelocity(8.0);
        lastSurfOption = option;
        lastSurfDestination = dest;
        stopDestination = null;
        moveCtrl.publishPlan(planChain);
        double goAngle = DiaUtils.absoluteBearing(myState.location, dest);
        goAngle = battleField.wallSmoothing(myState.location, goAngle, option.direction, wallStick);
        DiaUtils.setBackAsFront(orders, myState.heading, goAngle);
    }

    /** The escape point on {@code option}'s side of the wave from where we stand. */
    private Point2D.Double planDestination(Wave surfWave, RobotState myState, SurfOption option) {
        double attackAngle = surfAttackAngle(surfWave.sourceLocation.distance(myState.location));
        return predictor.preciseEscapeAngle(option.direction, surfWave.sourceLocation, surfWave.fireTime,
            surfWave.bulletSpeed(), myState, attackAngle, MEA_WALL_STICK).location;
    }

    /** Ticks until the wave reaches our centre if we drive clockwise at full speed, at least 1. */
    private int planHorizon(RobotState myState, Wave surfWave, Point2D.Double dest) {
        RobotState state = myState;
        for (int t = 0; t < MAX_PREDICTION; t++) {
            Wave.WavePosition pos = surfWave.checkWavePosition(state, true);
            if (pos == Wave.WavePosition.BREAKING_CENTER || pos == Wave.WavePosition.GONE) return Math.max(1, t);
            state = predictSurfLocation(state, dest, 8.0, SurfOption.CLOCKWISE);
        }
        return MAX_PREDICTION;
    }

    /**
     * The danger of driving {@code candidate} against the first wave, with the three options' least danger
     * against the next wave from where it leaves us. The states the wave crosses keep the plan's own drive
     * (MOVE-92's drive-through); the plan's chain of intervals is left in {@code lastChain}.
     */
    private double planDanger(RobotState myState, MoveController moveCtrl, Wave surfWave,
                              CommittedPlan candidate, Point2D.Double destCw, Point2D.Double destCcw,
                              int wavesToSurf) {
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
                    ds = planStep(ds, candidate, destCw, destCcw);
                }
                waveHit = true;
            }
            Wave.WavePosition pos = surfWave.checkWavePosition(predicted, true);
            passed = predicted;
            if (pos == Wave.WavePosition.BREAKING_CENTER || pos == Wave.WavePosition.GONE) break;
            log.addState(predicted);
            predicted = planStep(predicted, candidate, destCw, destCcw);
        }
        scorePad = planPad;
        double danger;
        try {
            danger = waveDanger(myState, moveCtrl, surfWave, 0, dangerStates, myState.location, passed.location);
        } finally {
            scorePad = 0;
        }
        PlanInterval own = lastLeg;
        List<PlanInterval> nextChain = List.of();
        if (wavesToSurf > 1) {
            boolean clockwise = candidate.sideAt(passed.time) > 0;
            double nextCcw = checkDanger(myState, moveCtrl, passed, SurfOption.COUNTER_CLOCKWISE, clockwise,
                1, wavesToSurf, Double.POSITIVE_INFINITY, (RobotStateLog) log.clone());
            List<PlanInterval> chainCcw = lastChain;
            double nextStop = checkDanger(myState, moveCtrl, passed, SurfOption.STOP, clockwise,
                1, wavesToSurf, Double.POSITIVE_INFINITY, (RobotStateLog) log.clone());
            List<PlanInterval> chainStop = lastChain;
            double nextCw = checkDanger(myState, moveCtrl, passed, SurfOption.CLOCKWISE, clockwise,
                1, wavesToSurf, Double.POSITIVE_INFINITY, (RobotStateLog) log.clone());
            double nextMin = Math.min(nextCcw, Math.min(nextStop, nextCw));
            danger += nextMin;
            nextChain = nextCcw == nextMin ? chainCcw : nextStop == nextMin ? chainStop : lastChain;
        }
        lastChain = chain(own, nextChain);
        return danger;
    }

    /** CROWD-11: whether plans are priced whole this tick. */
    private boolean wholeOn(MoveController moveCtrl) {
        // The three-option surf only: the committed-plan and go-to surfs keep their own prices.
        return (whole || (plain & 4) != 0) && wholeEnemy != null && moveCtrl.crowdBullets() >= 0 && (planMode & PLAN_ON) == 0
            && mode != Mode.GO_TO;
    }

    /** One tick of {@code candidate}'s drive from {@code state}. */
    private RobotState planStep(RobotState state, CommittedPlan candidate,
                                Point2D.Double destCw, Point2D.Double destCcw) {
        int side = candidate.sideAt(state.time);
        return predictSurfLocation(state, side > 0 ? destCw : destCcw, 8.0,
            side > 0 ? SurfOption.CLOCKWISE : SurfOption.COUNTER_CLOCKWISE);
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
        // COUNTER-2: the price on travel, before the candidates are ranked.
        if (nearCost != 0) options = travelPriced(options, myState.location, nearCost);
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
     * COUNTER-2: the candidates with each first-wave danger multiplied by {@code 1 + cost * travel / farthest}.
     *
     * @param options the rated candidates
     * @param from where we stand, in px
     * @param cost the share; above 0 a nearer end is cheaper, below 0 a farther one
     * @return the same candidates, in the same order, re-priced
     */
    static List<GoToOption> travelPriced(List<GoToOption> options, Point2D.Double from, double cost) {
        double farthest = 0;
        for (GoToOption o : options) farthest = Math.max(farthest, o.point.distance(from));
        if (farthest <= 0) return options;
        List<GoToOption> out = new ArrayList<>(options.size());
        for (GoToOption o : options) {
            double factor = Math.max(0.0, 1 + cost * o.point.distance(from) / farthest);
            out.add(new GoToOption(o.point, o.danger * factor, o.passed, o.log, o.first));
        }
        return out;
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
    static final class GoToOption {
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
        // CROWD-14: the plain mover's legs go round the enemy; the destination is not used.
        double goAngle = roundEnemy ? roundHeading(state.location, smoothOption.direction)
            : battleField.wallSmoothing(state.location,
                DiaUtils.absoluteBearing(state.location, surfDest),
                smoothOption.direction, wallStick);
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
        return Math.pow(closeBase, quotient) / closeBase;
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
