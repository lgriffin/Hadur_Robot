package hadur117.ref;

import java.awt.geom.Point2D;

import hadur117.ref.model.RefSeed;
import hadur117.ref.aim.Aimer;
import hadur117.ref.aim.BulletPowerSelector;
import hadur117.ref.aim.wave.AimWave;
import hadur117.ref.game.BattleField;
import hadur117.ref.game.GameState;
import hadur117.ref.move.Mover;
import hadur117.ref.shared.Strategy;
import hadur117.ref.shared.WaveManager;
import hadur117.ref.shield.Shielder;
import hadur117.ref.utils.Painter;
import hadur117.ref.utils.TreeCap;
import hadur117.ref.wave.Bullet;
import robocode.AdvancedRobot;
import robocode.BulletHitBulletEvent;
import robocode.BulletHitEvent;
import robocode.DeathEvent;
import robocode.HitByBulletEvent;
import robocode.HitRobotEvent;
import robocode.Rules;
import robocode.ScannedRobotEvent;
import robocode.SkippedTurnEvent;

/**
 * REF-1: runs the ported BeepBoop movement (see {@code package-info}) beside Hadur against the opponents a
 * {@code mov.ref} config line names. Each tick Hadur's core still runs first and its gun, power and radar
 * orders pass; its body orders are dropped while the drive is on, and the ported movement's turn runs in
 * {@link #turn(AdvancedRobot)} (state update, strategy, then its mover or, where its strategy picks it, its
 * bullet shield), its body orders passing in their place.
 *
 * <p>Hadur's own shots are registered with the ported wave bookkeeping (their shadows on its enemy waves, and
 * an aim wave each, as BeepBoop's own aimer does when it fires), so its movement sees them as it would its own.
 * Nothing here is touched while the drive is off: every method returns at once and every order passes.</p>
 *
 * <p>The state is static: the ported subsystems are built once per battle and keep the first round's robot
 * object, whose setters still run Hadur's overrides, so the channel flags they read are static too.</p>
 */
public final class RefDrive {
    private RefDrive() {
    }

    /** Whether the drive owns the body this battle (set each tick from the duel's {@code refDrive()}). */
    private static boolean active;
    /** REF-18: while Hadur's shield drives, body and gun orders are Hadur's even with the drive on. */
    private static boolean yieldToShield;
    /** REF-33: on a yielding tick the ported search and aim are left out. */
    private static boolean lean;
    /** REF-25: the duel's own drive keeps the body; only the gun is the ported code's. */
    private static boolean keepBody;
    /** REF-26: the ported shield owns the body on the ticks it shields. */
    private static boolean shieldBody;
    /** REF-27: own body and gun; the ported selector sets the power. */
    private static boolean powerAlone;
    private static double alonePower = Double.NaN;
    private static boolean powerSwap;
    private static int aloneRound = -1;
    /** True only while the ported code runs inside {@link #turn}: its orders pass, Hadur's do not. */
    private static boolean inRef;

    private static GameState gs;
    private static WaveManager waveManager;
    private static Strategy strategy;
    private static Mover mover;
    private static Shielder shielder;
    private static Aimer aimer;
    /** REF-2: the ported aimer fires too (a {@code mov.ref-aim} line), at {@link #hadurPower}. */
    private static boolean aimOn;
    /** REF-2: the bullet power Hadur's policy chose on the last scan; NaN when none. */
    private static double hadurPower = Double.NaN;
    /** REF-17: the pair fires at the ported selector's power ({@code mov.ref-pow}). */
    private static boolean portedPower;

    public static void setPortedPower(boolean on) {
        portedPower = on;
    }

    /** The round whose start the ported subsystems have seen. */
    private static int roundSeen = -1;
    private static boolean hasWon;
    private static boolean hasDied;
    private static ScannedRobotEvent lastScan;
    /** Hadur's shot of this tick, waiting for the ported turn: {time, x, y, heading, power}. */
    private static double[] pendingShot;

    /**
     * REF-18: whether Hadur's shield drives this tick, so the drive's body and gun orders hold back.
     *
     * @param on true while the shield is active on a {@code mov.ref-yield} line
     */
    public static void setPowerAlone(boolean on) {
        powerAlone = on;
        if (!on) alonePower = Double.NaN;
    }

    /**
     * REF-28: whether only the bullet takes the ported power this battle.
     *
     * @param on true while a {@code mov.ref-pow=3} line holds
     */
    public static void setPowerSwap(boolean on) {
        powerSwap = on;
    }

    /**
     * REF-28: the power the bullet leaves at under {@code mov.ref-pow=3}: the ported selector's, else the duel's.
     *
     * @param own the power the duel chose
     * @param round the round now running
     * @return the ported power while it holds and is current and at least 0.1, else {@code own}
     */
    public static double swapPower(double own, int round) {
        double p = alonePower(round);
        return powerSwap && !Double.isNaN(p) && p >= 0.1 ? Math.min(3.0, p) : own;
    }

    /**
     * REF-27: the ported selector's latest power for the duel's own gun.
     *
     * @param round the round now running; a power made in an earlier round is not current
     * @return the power the last turn chose while {@code mov.ref-pow=2} or {@code 3} holds; NaN when none is
     *     current, and below 0.1 when the selector declined to fire
     */
    public static double alonePower(int round) {
        return active && powerAlone && aloneRound == round ? alonePower : Double.NaN;
    }

    public static void setShieldBody(boolean on) {
        shieldBody = on;
    }

    public static void setKeepBody(boolean on) {
        keepBody = on;
    }

    public static void setYield(boolean on) {
        yieldToShield = on;
    }

    /**
     * REF-33: whether the ported search and aim are left out on yielding ticks.
     *
     * @param on true on a {@code mov.ref-lean} line
     */
    public static void setLean(boolean on) {
        lean = on;
    }

    /**
     * Sets whether the drive owns the body, from the duel's setting for this opponent.
     *
     * @param on true while a {@code mov.ref} line holds
     */
    public static void setActive(boolean on) {
        active = on;
    }

    /**
     * REF-2: whether the ported aimer fires this battle.
     *
     * @param on true while a {@code mov.ref-aim} line holds
     */
    public static void setAim(boolean on) {
        aimOn = on;
    }

    /** REF-3: the drive leaves its plan's wave intervals for the duel's gun each turn. */
    private static boolean planOn;
    private static double[][] pendingPlan = new double[0][];

    /** REF-3: the plan the last turn left, taken once for the core. */
    public static double[][] takePlan() {
        double[][] p = pendingPlan;
        pendingPlan = new double[0][];
        return p;
    }

    /**
     * REF-3: whether the drive publishes its plan to Hadur's gun (a {@code mov.ref-plan} line, Hadur's gun firing).
     *
     * @param on true while the plan goes to the gun
     */
    public static void setPlan(boolean on) {
        planOn = on;
    }

    /** REF-29: the opponent's {@code mov.ref-seed} value. */
    private static int seedMode;

    /**
     * REF-29: whether the hit-fed danger stores start with the shipped points (1), and also record the battle's
     * next hits (2).
     *
     * @param mode the opponent's {@code mov.ref-seed} value, 0 when it has none
     */
    public static void setSeed(int mode) {
        seedMode = mode;
    }

    /**
     * REF-3: the intervals the ported plan occupies on each wave in the air, as {@code {fireTime, power, low,
     * high}} with the bearing interval in absolute radians, nearest wave first.
     */
    private static void publishPlan() {
        java.util.Map<hadur117.ref.move.wave.MovementWave, hadur117.ref.utils.Range> ranges =
            mover.surfer.planVisitRanges.ranges;
        java.util.List<double[]> out = new java.util.ArrayList<>();
        for (java.util.Map.Entry<hadur117.ref.move.wave.MovementWave, hadur117.ref.utils.Range> e : ranges.entrySet()) {
            hadur117.ref.move.wave.MovementWave w = e.getKey();
            hadur117.ref.utils.Range gf = e.getValue();
            if (w.isVirtual || gf.start > gf.end) continue;
            double a = w.absoluteBearing + w.getOffset(gf.start);
            double b = w.absoluteBearing + w.getOffset(gf.end);
            out.add(new double[] {w.fireTime, w.power, Math.min(a, b), Math.max(a, b)});
        }
        out.sort((x, y) -> Double.compare(x[0], y[0]));
        pendingPlan = out.toArray(new double[0][]);
    }

    /**
     * REF-2: the power Hadur's policy chose, for the ported aimer.
     *
     * @param power the power, NaN for none
     */
    public static void setHadurPower(double power) {
        hadurPower = power;
    }

    /**
     * REF-2: the power the ported aimer fires at: Hadur's choice while the pair is on, the ported selector's otherwise.
     *
     * @param ported the ported selector's power
     * @return the power
     */
    public static double power(double ported) {
        if (!aimOn || portedPower || Double.isNaN(hadurPower)) return ported;
        return Math.max(0.1, Math.min(3.0, hadurPower));
    }

    /**
     * Whether the ported aim fires this battle.
     *
     * @return true while a {@code mov.ref-aim} line holds
     */
    public static boolean aiming() {
        return active && aimOn;
    }

    /**
     * Whether the drive is on.
     *
     * @return true while a {@code mov.ref} line holds
     */
    public static boolean active() {
        return active;
    }

    /**
     * Whether a body order (move, turn, top speed) goes through now: the ported movement's while the drive is
     * on, Hadur's otherwise.
     *
     * @return true if the order passes
     */
    public static boolean passBody() {
        if (active && powerAlone) return !inRef;
        if (active && keepBody) return shieldBody && strategy != null && strategy.shield ? inRef : !inRef;
        if (active && yieldToShield) return !inRef;
        return inRef == active;
    }

    /**
     * Whether a gun order goes through now: Hadur's, except while the ported strategy shields (its shield is
     * body and gun together).
     *
     * @return true if the order passes
     */
    public static boolean passGun() {
        if (active && powerAlone) return !inRef;
        if (active && yieldToShield) return !inRef;
        if (active && aimOn) return inRef;
        return inRef == (active && strategy != null && strategy.shield);
    }

    /**
     * Whether a radar order goes through now: only Hadur's.
     *
     * @return true if the order passes
     */
    public static boolean passRadar() {
        return !inRef;
    }

    /**
     * A shot just fired through the robot's {@code setFire}: Hadur's waits for the ported turn, the ported
     * code's own is registered at once.
     *
     * @param time the tick
     * @param x our x when the shot was ordered
     * @param y our y
     * @param heading the gun heading, radians
     * @param power the bullet's power
     */
    public static void shotFired(long time, double x, double y, double heading, double power) {
        if (!active) return;
        double[] shot = {time, x, y, heading, power};
        if (inRef) {
            registerShot(shot, false, false);
        } else {
            pendingShot = shot;
        }
    }

    /**
     * The ported turn, run once a tick after Hadur's orders are applied and before the engine executes them.
     *
     * @param bot the robot
     */
    public static void turn(AdvancedRobot bot) {
        if (!active) {
            // REF-22: the first scan has named an opponent with no reference line.
            if (spare && lastScan != null) release();
            return;
        }
        // REF-22: trees fix their size when made, so a set built under another cap than this opponent's
        // (mov.ref-cap), or another aim memory (mov.ref-aim-mem, REF-34), is let go and the round start below builds it under the right one, as before.
        if (spare && (builtCap != TreeCap.current() || builtAim != TreeCap.currentAim())) release();
        spare = false;
        // The ported run loop ends every turn with Painter.paint, which empties its per-tick shape lists; this
        // robot's loop never calls it, so without this they pile up until memory runs out. With painting off
        // the graphics argument is never touched, so null is safe.
        Painter.paint(null, false);
        if (roundSeen != bot.getRoundNum()) {
            startRound(bot);
        }
        // REF-29: once per built set, on the first turn the opponent's line is known.
        if (seedMode > 0 && lastScan != null) RefSeed.load(lastScan.getName());
        RefSeed.setRecording(seedMode >= 2);
        if (gs == null || lastScan == null || hasDied) {
            pendingShot = null;
            return;
        }
        inRef = true;
        try {
            if (bot.getOthers() == 0 && !hasWon) {
                hasWon = true;
                gs.onRoundEnd(true);
            }
            if (lastScan.getTime() == bot.getTime()) {
                gs.update(lastScan);
            } else {
                gs.updateWithoutScan();
            }
            strategy.strategize();
            if (powerAlone) {
                alonePower = BulletPowerSelector.bestBulletPower(gs, strategy);
                aloneRound = bot.getRoundNum();
            }
            if (strategy.shield) {
                shielder.shield();
                // REF-18: while it gives way, Hadur's shield fires instead; its shot still counts in the ported state.
                if ((yieldToShield || powerAlone) && pendingShot != null) registerShot(pendingShot, true, false);
            } else if (lean && yieldToShield) {
                // REF-33: Hadur's shield owns body and gun this tick, so the ported search and aim are left out;
                // its waves and learning go on.
                mover.moveLean();
                if (aimOn && aimer != null) aimer.aimLean();
                // Its shot still counts in the ported state, and with the ported aimer off duty it gets its own aim
                // wave here, so later enemy waves carry its shadow.
                if (!aimOn) ageAimWaves();
                leanShot();
            } else {
                mover.move();
                if (planOn && !aimOn) publishPlan();
                if (aimOn && aimer != null) {
                    aimer.aim();
                } else {
                    hadurFires();
                }
            }
            streak = 0;
        } catch (RuntimeException ex) {
            if (++streak >= MAX_STREAK) faulted = true;
            bot.out.println("REF,turn," + bot.getRoundNum() + "," + bot.getTime() + "," + ex
                + (ex.getStackTrace().length > 0 ? " at " + ex.getStackTrace()[0] : ""));
        } finally {
            inRef = false;
            pendingShot = null;
        }
    }

    /** Builds the ported subsystems for the battle. */
    private static void build(AdvancedRobot bot) {
        builtCap = TreeCap.current();
        builtAim = TreeCap.currentAim();
        RefSeed.reset();
        BattleField.INSTANCE.onBattleStart(bot);
        gs = new GameState(bot);
        waveManager = new WaveManager();
        strategy = new Strategy(bot, gs, waveManager, true);
        mover = new Mover(bot, strategy);
        shielder = new Shielder(bot, gs, waveManager.movementWaves);
        aimer = new Aimer(bot, strategy, mover, false);
    }

    /** REF-22: the subsystems were built before the battle's first turn and no opponent has claimed them yet. */
    private static boolean spare;
    /** REF-22: the tree cap (REF-8) the subsystems were built under. */
    private static int builtCap;
    /** REF-34: the aim tree size the battle's subsystems were built under. */
    private static int builtAim;

    /**
     * REF-22, for tests: the tree cap the battle's subsystems were built under.
     *
     * @return the cap, 0 for none
     */
    static int builtCap() {
        return builtCap;
    }

    /**
     * REF-34, for tests: the aim tree size the battle's subsystems were built under.
     *
     * @return the size, 0 for the aim's own
     */
    static int builtAim() {
        return builtAim;
    }

    /**
     * REF-22: builds the battle's ported subsystems before its first turn. Built on the first scanned turn,
     * their tables cost a run of skipped turns there. They are the same objects the first scanned turn would
     * have built, so the drive plays as before; against an opponent with no {@code mov.ref} line they are let
     * go at its first scan.
     *
     * @param bot the robot, in the first round of a duel
     * @return null when they are built, else the failure, for the robot's log
     */
    public static String prepare(AdvancedRobot bot) {
        release();
        roundSeen = -1;
        lastScan = null;
        try {
            build(bot);
            // REF-29: the shipped set is decoded here, before the first turn, so a load costs that turn only the adds.
            RefSeed.warm();
            spare = true;
            return null;
        } catch (RuntimeException ex) {
            // The first scanned turn builds them, as it did before.
            release();
            return ex.toString();
        }
    }

    /**
     * REF-22, for tests: whether subsystems built ahead of the first turn are waiting for an opponent.
     *
     * @return true between {@link #prepare} and the first turn that claims or releases them
     */
    static boolean prepared() {
        return spare && gs != null;
    }

    /** REF-22: lets the subsystems go; a later round with the drive on builds its own. */
    private static void release() {
        spare = false;
        gs = null;
        waveManager = null;
        strategy = null;
        mover = null;
        shielder = null;
        aimer = null;
    }

    private static void startRound(AdvancedRobot bot) {
        roundSeen = bot.getRoundNum();
        hasWon = false;
        hasDied = false;
        lastScan = null;
        alonePower = Double.NaN;
        if (gs == null) build(bot);
        gs.onRoundStart();
        waveManager.onRoundStart();
        mover.onRoundStart();
        if (aimer != null) aimer.onRoundStart();
        if (strategy.shield) shielder.onRoundStart();
    }

    /**
     * Hadur's gun fires, not the ported aimer: the ported aim waves still age and break (they are the source
     * of its shadows and of its shot count), and Hadur's shot of this tick is registered.
     */
    private static void hadurFires() {
        ageAimWaves();
        if (pendingShot != null) registerShot(pendingShot, true, false);
    }

    /** Ages Hadur's shot waves, once a tick the ported aimer is off duty. */
    private static void ageAimWaves() {
        for (AimWave w : waveManager.aimWaves.update(gs.enemyState)) {
            // The ported aimer counts each passed shot; it does not run here, so its hit rate would count hits
            // only and read near 1.
            if (gs.enemyIsAlive && !w.didHit && (w.hasBullet || (w.virtuality == 0 && w.didCollide))) {
                gs.myHitRateTracker.logShotPassed(w.power);
            }
        }
    }

    /** REF-33: Hadur's shot of a lean tick, counted in the ported state with its own aim wave. */
    static void leanShot() {
        if (pendingShot != null) registerShot(pendingShot, true, true);
    }

    private static int registeredShots;

    /** @return how many shots {@link #registerShot} has taken since the class loaded, for the seam test */
    static int registeredShots() {
        return registeredShots;
    }

    /**
     * @param energyCounted true for Hadur's own shot: {@code setFire} takes the energy at once, so the ported
     *        state of this tick, read after it, already shows the shot; the ported setFire comes after its
     *        state update and has not. Without the correction the shot is deducted twice and the next tick
     *        reads the gap as an enemy shot (a phantom wave, and a real shot of that tick hidden).
     * @param ownWave true when no ported aimer runs this tick, so the shot gets its aim wave even with the ported aim on
     */
    private static void registerShot(double[] shot, boolean energyCounted, boolean ownWave) {
        double heading = shot[3];
        double fired = shot[4];
        if (gs == null) return;
        registeredShots++;
        gs.onFire(fired);
        if (energyCounted) gs.myState.energy += fired;
        if (strategy.shield) return;
        // The bullet's shadows on the enemy waves in the air.
        waveManager.onFire(new Bullet(new Point2D.Double(shot[1], shot[2]), heading,
            Rules.getBulletSpeed(fired), (long) shot[0]));
        // Hadur's shot becomes an aim wave, so later enemy waves get its shadow too (the ported aimer adds its own).
        if ((!aimOn || ownWave) && gs.myHistory.size() > 0 && gs.enemyHistory.size() > 0) {
            waveManager.aimWaves.add((AimWave) new AimWave.Builder()
                .gunHeading(heading)
                .waves(waveManager.aimWaves)
                .myHistory(gs.myHistory)
                .enemyHistory(gs.enemyHistory)
                .power(fired)
                .hasBullet(true)
                .build());
        }
    }

    /** An event handler of the ported code failed: the robot's turn goes on, and the first few failures are told. */
    private static void fault(String where, RuntimeException ex) {
        if (faults++ < 5) {
            System.err.println("REF," + where + "," + ex
                + (ex.getStackTrace().length > 0 ? " at " + ex.getStackTrace()[0] : ""));
        }
    }

    private static int faults;
    /** Consecutive turns the ported movement failed in; reset by a turn that ran. */
    private static int streak;
    /** Latched after {@link #MAX_STREAK} failed turns in a row: the drive hands the body back to Hadur. */
    private static boolean faulted;
    private static final int MAX_STREAK = 10;

    /**
     * Whether the ported movement has failed too often to steer: the robot then stops using it, and Hadur's own
     * movement takes the body again for the rest of the battle.
     *
     * @return true once latched
     */
    public static boolean faulted() {
        return faulted;
    }

    // ---- events, as the ported movement handles them, after Hadur's own ---------------------------

    /**
     * A scan.
     *
     * @param e the event
     */
    public static void onScanned(ScannedRobotEvent e) {
        lastScan = e;
    }

    /**
     * Our bullet hit the enemy.
     *
     * @param e the event
     */
    public static void onBulletHit(BulletHitEvent e) {
        if (!active || gs == null) return;
        try {
            gs.onBulletHit(e);
            if (aimOn && aimer != null && !strategy.shield) aimer.onBulletHit(e);
        } catch (RuntimeException ex) {
            fault("bullet-hit", ex);
        }
    }

    /**
     * An enemy bullet hit us.
     *
     * @param e the event
     */
    public static void onHitByBullet(HitByBulletEvent e) {
        if (!active || gs == null) return;
        try {
            gs.onHitByBullet(e);
            if (strategy.shield) shielder.onHitByBullet(e);
            else mover.onHitByBullet(e);
        } catch (RuntimeException ex) {
            fault("hit-by-bullet", ex);
        }
    }

    /**
     * Two bullets met.
     *
     * @param e the event
     */
    public static void onBulletHitBullet(BulletHitBulletEvent e) {
        if (!active || gs == null) return;
        try {
            if (strategy.shield) {
                shielder.onBulletHitBullet(e);
                return;
            }
            waveManager.onBulletHitBullet();
            mover.onBulletHitBullet(e);
            if (aimOn && aimer != null) aimer.onBulletHitBullet(e);
        } catch (RuntimeException ex) {
            fault("bullet-hit-bullet", ex);
        }
    }

    /**
     * We rammed or were rammed.
     *
     * @param e the event
     */
    public static void onHitRobot(HitRobotEvent e) {
        if (!active || gs == null) return;
        try {
            gs.onHitRobot(e);
        } catch (RuntimeException ex) {
            fault("hit-robot", ex);
        }
    }

    /**
     * A turn was skipped.
     *
     * @param e the event
     */
    public static void onSkippedTurn(SkippedTurnEvent e) {
        // Before the round's first scan the ported state has no enemy to age; the next scanned turn updates it.
        if (!active || gs == null || lastScan == null) return;
        try {
            gs.updateWithoutScan();
        } catch (RuntimeException ex) {
            fault("skipped-turn", ex);
        }
    }

    /**
     * We died.
     *
     * @param e the event
     */
    public static void onDeath(DeathEvent e) {
        if (!active || gs == null) return;
        hasDied = true;
        try {
            if (!hasWon) gs.onRoundEnd(false);
        } catch (RuntimeException ex) {
            fault("death", ex);
        }
    }
}
