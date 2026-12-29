package hadur117;

import hadur117.core.Guard;
import hadur117.core.HadurCore;
import hadur117.core.model.BattleFacts;
import hadur117.core.model.BotEvent;
import hadur117.core.model.BotInput;
import hadur117.core.model.BotOrders;
import hadur117.core.port.ProfileStore;
import hadur117.core.role.Charter;
import hadur117.core.role.RoleId;
import hadur117.core.shieldmode.ShieldList;
import hadur117.ref.RefDrive;
import java.awt.Color;
import java.io.IOException;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.EnumSet;
import java.util.List;
import java.util.Set;
import robocode.*;

/**
 * The Robocode adapter. It turns engine events and getters into a {@link BotInput},
 * hands it to the core through the {@link Guard}, and applies the {@link BotOrders} that
 * come back. All strategy lives in {@code hadur117.core}; this class only translates.
 *
 * <p>The core is static so what it learns survives from round to round, as Robocode
 * creates a new robot instance each round.</p>
 *
 * <p>From A4 the adapter is a {@code TeamRobot}, so one class plays all three ladders and
 * one memory serves them: it passes the roster into the battle's facts, hands teammates'
 * messages to the core and broadcasts the core's. Off a team {@code getTeammates()} is null,
 * no message arrives and none is sent, so it behaves as the {@code AdvancedRobot} it was.</p>
 *
 * <p>One turn, as the engine runs it:</p>
 * <ol>
 * <li>During {@code execute()} the engine delivers the turn's events, in its own priority
 *     order, to the handlers below; each becomes a {@link BotEvent} in {@code pending}.</li>
 * <li>The run loop puts the last core tick's duration first, as a
 *     {@link BotEvent.TickTime} (TIME-1), then builds a {@link BotInput} from the getters
 *     and the pending events.</li>
 * <li>{@link Guard#tick} runs the core. If the core throws, the guard returns the safe
 *     order set for this tick and records the fault (RES-1), so this loop always has
 *     orders to apply.</li>
 * <li>{@code apply} turns the orders into setter calls, and {@code execute()} ends the
 *     turn.</li>
 * </ol>
 *
 * <p>Round and battle ends go to the core too: {@code roundEnded} once per round for the
 * R record (RES-5), a profile checkpoint when the round ends with Hadur alive and a final
 * save at the battle's end (MEM-3). The three {@code protected} hooks exist for
 * {@link HadurRecorder}; the robot itself does nothing in them.</p>
 *
 * <p>The adapter holds mutable statics ({@code core}, {@code guard}, {@code console}).
 * CORE-2's ban on them covers {@code hadur117.core} only, and here they are the point: a
 * static survives the new robot instance Robocode creates each round.</p>
 */
public class Hadur extends TeamRobot {

    /** The brain for the whole battle; built on the first round's {@code run()}. */
    private static HadurCore core;
    /** Wraps every core tick (RES-1); lives as long as the core. */
    private static Guard guard;
    /** This round's console; telemetry goes to whichever round is running. */
    private static PrintStream console;
    /** Whether this battle is a team's (A5): fixed with the core on the first round. */
    private static boolean team;
    /** RES-8: rounds fought this battle, for the health record. */
    private static int battleRounds;
    /** RES-8: rounds this battle that were not a loss. */
    private static int battleRoundsSurvived;
    /** RES-8: faults this battle, summed over every round's {@link Guard#faultsThisRound()}. */
    private static int battleFaults;
    /** RES-8: engine-skipped-turn events this battle. */
    private static int battleSkippedTurns;
    /**
     * The per-turn time the tick budget assumes (TIME-1). A robot cannot read the engine's
     * CPU constant, so this is a fixed guess: the bench machine's constant is about 3 ms.
     * The core's tick budget drops a computation level after a tick that used more than 70%
     * of it.
     */
    static final long TICK_ALLOWANCE_NANOS = 3_000_000L;
    /** RES-15: the battle's set-up time in milliseconds, before its first turn. */
    private static int setupMillis;
    /** RES-15: the turn of round 0's first tick; 1 when the set-up fit the engine's start grace. */
    private static long firstTurn;
    /** RES-15: the longest run of consecutive skipped turns this battle, and the run in progress. */
    private static int longestSkipRun, skipRun;
    private static long lastSkippedTurn;

    /** RES-15's start-up fields as the health record takes them, for the recorder's transcript. */
    static String startupFields() {
        return setupMillis + "," + firstTurn + "," + longestSkipRun;
    }

    /** Events delivered since the last tick, in delivery order; cleared as each input is built. */
    private final List<BotEvent> pending = new ArrayList<>();
    /** Whether this round's R record has been emitted; the round's end can arrive by several events. */
    private boolean roundReported;
    /** How long the core's last tick took; negative before the round's first. */
    private long lastTickNanos = -1;

    /**
     * The robot's main loop: sets up the battle on the first round, starts the round, then
     * runs one core tick per turn until the engine stops the thread.
     */
    @Override
    public void run() {
        // Each round's robot has its own console stream; telemetry closures read the static.
        console = out;
        if (core == null) {
            long setupStart = System.nanoTime();
            // RES-8: fresh battle totals for the health record.
            battleRounds = 0;
            battleRoundsSurvived = 0;
            battleFaults = 0;
            battleSkippedTurns = 0;
            firstTurn = -1;
            longestSkipRun = 0;
            skipRun = 0;
            lastSkippedTurn = -2;
            // TIME-5: warm up class loading and JIT compilation on a throwaway core before
            // the real one's first tick pays for it.
            warmUp(getBattleFieldWidth(), getBattleFieldHeight(), getOthers());
            // REF-22: the reference drive's tables too, in a duel (a mov.ref line is only read in one).
            if (getOthers() == 1) {
                String refFailure = RefDrive.prepare(this);
                if (refFailure != null) console.println("REFPREP,failed," + refFailure);
            }
            long warmed = System.nanoTime();
            // First round of the battle. The telemetry lambdas go through the static
            // console rather than capturing this round's `out`.
            // ROLE-1: the battle's facts before the first tick fix its charter. As a
            // TeamRobot (A4) Hadur can ask for its teammates; off a team there are none.
            BattleFacts facts = facts();
            core = new HadurCore(facts, line -> console.println(line), profileStore(), null, shieldList());
            long built = System.nanoTime();
            // File I/O and class loading now, not in the first scan's turn.
            core.prepareMemory();
            // TIME-8: how long each part of the set-up took, before the engine's first turn.
            long setupEnd = System.nanoTime();
            setupMillis = (int) Math.min(Integer.MAX_VALUE, (setupEnd - setupStart) / 1_000_000L);
            console.println(setupRecord(warmed - setupStart, built - warmed, setupEnd - built));
            // WEAVE-5: on a team the guard's safe orders hold fire.
            team = core.charter() == Charter.TEAM;
            guard = new Guard(core::tick, core::recover, line -> console.println(line), team);
            battleStarted(facts);
        }
        core.newRound(getRoundNum());
        guard.newRound();
        roundStarted(getRoundNum());

        setBodyColor(new Color(139, 0, 0));
        setGunColor(new Color(218, 165, 32));
        setRadarColor(new Color(178, 34, 34));
        setBulletColor(new Color(255, 69, 0));
        setScanColor(new Color(255, 140, 0));

        // Turn gun, radar and body independently: the core computes each turn separately,
        // so a body turn must not drag the gun, nor a gun turn the radar.
        setAdjustGunForRobotTurn(true);
        setAdjustRadarForGunTurn(true);

        while (true) {
            long turnTop = TURN_LOG ? System.nanoTime() : 0;
            if (firstTurn < 0) firstTurn = getTime();
            // TIME-1: the last tick's duration goes in first, ahead of the engine's events.
            // The core never reads a clock (RES-6), so a replay sees the same time (CORE-2).
            if (lastTickNanos >= 0) pending.add(0, new BotEvent.TickTime(lastTickNanos, TICK_ALLOWANCE_NANOS));
            BotInput in = input();
            // Only the guarded core call is timed: that is what the budget can change.
            if (core != null && core.duel() != null && core.duel().refPlan()) core.duel().refPlanPut(RefDrive.takePlan());
            if (core != null && core.duel() != null && core.duel().refPowerAlone()) core.duel().refPowerPut(RefDrive.alonePower(getRoundNum()));
            long start = System.nanoTime();
            BotOrders orders = guard.tick(in);
            lastTickNanos = System.nanoTime() - start;
            ticked(in, orders);
            // REF-1: against an opponent a mov.ref line names, the reference drive orders the body (see execute()).
            if (RefDrive.faulted() && core != null && core.duel() != null) core.duel().dropRefDrive();
            RefDrive.setActive(core != null && core.duel() != null && core.duel().refDrive());
            RefDrive.setAim(core != null && core.duel() != null && core.duel().refAim());
            RefDrive.setYield(core != null && core.duel() != null && core.duel().refYield());
            RefDrive.setLean(core != null && core.duel() != null && core.duel().refLean());
            RefDrive.setPowerAlone(core != null && core.duel() != null && core.duel().refPowerAlone());
            RefDrive.setPowerSwap(core != null && core.duel() != null && core.duel().refPowerSwap());
            RefDrive.setShieldBody(core != null && core.duel() != null && core.duel().refBodyShield());
            RefDrive.setKeepBody(core != null && core.duel() != null && core.duel().refKeepBody());
            RefDrive.setPortedPower(core != null && core.duel() != null && core.duel().refPow());
            RefDrive.setPlan(core != null && core.duel() != null && core.duel().refPlan());
            RefDrive.setSeed(core != null && core.duel() != null ? core.duel().refSeed() : 0);
            if (core != null && core.duel() != null) hadur117.ref.utils.TreeCap.set(core.duel().refCap());
            if (core != null && core.duel() != null) hadur117.ref.utils.TreeCap.setAim(core.duel().refAimMem());
            hadur117.ref.move.PathSurfer.setFarHeavy(core != null && core.duel() != null ? core.duel().refFarHeavy() : 0);
            apply(orders);
            if (TURN_LOG) turnLog(turnTop);
            execute();
        }
    }

    /**
     * TIME-5: runs one tick for each role of the charter through a throwaway core and guard
     * before the real battle begins, so that class loading and JIT warm-up land here rather
     * than on the first real tick a role drives. No store (nothing is read or written) and no
     * telemetry from the throwaway core itself; the core, guard and result are all discarded,
     * and nothing they do reaches the real core.
     *
     * <p>Each tick carries a synthetic scan, not just a bare one: a tick with no scan takes
     * only the "enemy not seen yet" branch, which never reaches the aiming, movement and
     * memory-adjacent code the real first scan will actually run, so it would warm little
     * of what needs it. In a melee the Melee drives the first tick with every opponent
     * alive, and the Duel the second with one left, the hand-off included (A3). A failure
     * here is logged, not silent: it never stops the battle (a cold real tick still runs
     * correctly), but it is worth knowing about.</p>
     *
     * @return the roles that drove a warm-up tick
     */
    static Set<RoleId> warmUp(double width, double height, int others) {
        Set<RoleId> driven = EnumSet.noneOf(RoleId.class);
        try {
            List<String> lines = new ArrayList<>();
            HadurCore warm = new HadurCore(width, height, others, lines::add, null);
            warm.newRound(0);
            Guard warmGuard = new Guard(warm::tick, warm::recover, line -> {});
            List<Integer> counts = new ArrayList<>();
            if (warm.charter().has(RoleId.MELEE)) counts.add(others);
            counts.add(1);
            long time = 0;
            for (int left : counts) {
                // The engine's cooling rate: a rate of 0 is refused, and faults the tick.
                warmGuard.tick(new BotInput(time++, 0, width / 2, height / 2, 0, 0, 100, 0, 0.1, 0, 0, 0, left,
                    List.of(new BotEvent.Scan("warmup.Enemy", 0, width / 4, 100, 0, 0))));
            }
            for (String line : lines) {
                if (line.startsWith("ROLE,")) driven.add(RoleId.valueOf(line.split(",")[3]));
            }
            if (warmGuard.faultsThisRound() > 0 && console != null) {
                console.println("WARM,0,0,fault," + warmGuard.faultsThisRound());
            }
        } catch (RuntimeException e) {
            if (console != null) console.println("WARM,0,0,exception," + e);
        }
        return driven;
    }

    /**
     * TIME-8: {@code SETUP,0,0,warm,core,memory,total} in milliseconds: the warm-up ticks, the
     * core's construction (facts, shield list, store) and the memory's preparation, all of which
     * run before the battle's first {@code execute()}.
     */
    static String setupRecord(long warmNanos, long coreNanos, long memoryNanos) {
        return String.format(java.util.Locale.ROOT, "SETUP,0,0,%.1f,%.1f,%.1f,%.1f", warmNanos / 1e6,
            coreNanos / 1e6, memoryNanos / 1e6, (warmNanos + coreNanos + memoryNanos) / 1e6);
    }

    /**
     * SHIELD-5: Hadur's own shield list, from {@link ShieldListData} in the robot jar. It is a
     * class, not a text resource, because Robocode's sandbox refuses a robot the read of its
     * own jar (a resource stream raises a security violation and the robot is killed); class
     * loading is the one way a robot's jar content reaches it. The core does no I/O and takes
     * only the lines. A list that cannot be read is an empty list, with a {@code SH} line:
     * shield mode then never starts and Hadur fights as it did before the list existed.
     */
    private ShieldList shieldList() {
        try {
            return ShieldList.parse(shieldListLines());
        } catch (RuntimeException | LinkageError e) {
            out.println("SH," + getRoundNum() + "," + getTime() + ",list-failed," + e);
            return ShieldList.NONE;
        }
    }

    /**
     * The shipped shield list and mode table as {@link ShieldList#parse} takes them, for
     * {@link #shieldList()} and for the bench's tick-time replay (TIME-11), which must build
     * the core exactly as the robot does.
     *
     * @return the list's lines, each marked with its table's prefix
     */
    static java.util.List<String> shieldListLines() {
        java.util.List<String> lines = new java.util.ArrayList<>(Arrays.asList(ShieldListData.lines()));
        // SHIELD-17, SHIELD-18: mode table part 2's opening drive and shipped aims, marked the same way.
        for (String name : ShieldTableData.moves()) lines.add(ShieldList.MOVE_PREFIX + " " + name);
        for (String aim : ShieldTableData.aims()) lines.add(ShieldList.AIM_PREFIX + " " + aim);
        // DODGE-3: the mode table's simple-aim dodge entries.
        for (String name : ShieldTableData.dodges()) lines.add(ShieldList.DODGE_PREFIX + " " + name);
        // DODGE-4: the shot-dodge planner's entries, each with its shipped expert.
        for (String plan : ShieldTableData.dodgePlans()) lines.add(ShieldList.DODGE_PLAN_PREFIX + " " + plan);
        // POISON-2: the mode table's stop-and-go entries, by variant.
        for (String name : ShieldTableData.stopGos()) lines.add(ShieldList.STOP_GO_PREFIX + " " + name);
        for (String name : ShieldTableData.stopGoShifts()) lines.add(ShieldList.STOP_GO_SHIFT_PREFIX + " " + name);
        // MOVE-28, GUN-11: the factorial's per-opponent switches.
        for (String name : ShieldTableData.heatJits()) lines.add(ShieldList.HEAT_JIT_PREFIX + " " + name);
        for (String name : ShieldTableData.gunStacks()) lines.add(ShieldList.GUN_STACK_PREFIX + " " + name);
        // SHIELD-19: per-opponent battle exits for SHIELD-11.
        for (String name : ShieldTableData.exitLates()) lines.add(ShieldList.EXIT_LATE_PREFIX + " " + name);
        for (String name : ShieldTableData.exitOffs()) lines.add(ShieldList.EXIT_OFF_PREFIX + " " + name);
        // SHIELD-21: per-opponent still shot plans (SHIELD-20).
        for (String name : ShieldTableData.stills()) lines.add(ShieldList.STILL_PREFIX + " " + name);
        for (String name : ShieldTableData.tinies()) lines.add(ShieldList.TINY_PREFIX + " " + name);
        // SHIELD-25: per-opponent shield power floor.
        for (String name : ShieldTableData.shieldFloors()) lines.add(ShieldList.FLOOR_PREFIX + " " + name);
        // SHIELD-27: per-opponent close-start break-off.
        for (String name : ShieldTableData.closeBreaks()) lines.add(ShieldList.CLOSE_BREAK_PREFIX + " " + name);
        for (String name : ShieldTableData.roundBails()) lines.add(ShieldList.ROUND_BAIL_PREFIX + " " + name);
        // SHIELD-38: per-opponent shield step aside.
        for (String step : ShieldTableData.shieldSteps()) lines.add(ShieldList.SHIELD_STEP_PREFIX + " " + step);
        // SHIELD-35: per-opponent close-range yield.
        for (String name : ShieldTableData.closeYields()) lines.add(ShieldList.CLOSE_YIELD_PREFIX + " " + name);
        for (String name : ShieldTableData.shieldFires()) lines.add(ShieldList.SHIELD_FIRE_PREFIX + " " + name);
        for (String name : ShieldTableData.contactSlides()) lines.add(ShieldList.CONTACT_SLIDE_PREFIX + " " + name);
        // POW-18: per-opponent power cap.
        for (String name : ShieldTableData.powerCaps()) lines.add(ShieldList.POWER_CAP_PREFIX + " " + name);
        for (String name : ShieldTableData.powerCapHalves()) lines.add(ShieldList.POWER_CAP5_PREFIX + " " + name);
        // POW-19: per-opponent hard fire while our energy is high.
        for (String name : ShieldTableData.hardFires()) lines.add(ShieldList.HARD_FIRE_PREFIX + " " + name);
        // MOVE-44: per-opponent velocity jitter against exact-velocity pattern matchers.
        for (String name : ShieldTableData.velocityJitters()) lines.add(ShieldList.VEL_JITTER_PREFIX + " " + name);
        // MOVE-45: per-opponent speed-band jitter.
        for (String name : ShieldTableData.speedBands()) lines.add(ShieldList.SPEED_BAND_PREFIX + " " + name);
        // MOVE-46: per-opponent ram wait on a disabled enemy.
        for (String name : ShieldTableData.ramWaits()) lines.add(ShieldList.RAM_WAIT_PREFIX + " " + name);
        for (String name : ShieldTableData.ramFlees()) lines.add(ShieldList.RAM_FLEE_PREFIX + " " + name);
        // MOVE-47: per-opponent steady orbit.
        for (String name : ShieldTableData.steadyOrbits()) lines.add(ShieldList.STEADY_ORBIT_PREFIX + " " + name);
        // DIST-4: per-opponent pinned duel distance.
        for (String pin : ShieldTableData.distPins()) lines.add(ShieldList.DIST_PIN_PREFIX + " " + pin);
        // MOVE-79: per-opponent hard distance pins.
        for (String pin : ShieldTableData.hardDistPins()) lines.add(ShieldList.DIST_PIN_HARD_PREFIX + " " + pin);
        for (String gap : ShieldTableData.fireGaps()) lines.add(ShieldList.FIRE_GAP_PREFIX + " " + gap);
        // GUN-28: per-opponent static guess-factor gun.
        for (String sgf : ShieldTableData.staticGfs()) lines.add(ShieldList.STATIC_GF_PREFIX + " " + sgf);
        // POW-20: per-opponent power bands.
        for (String band : ShieldTableData.powerBands()) lines.add(ShieldList.POWER_BAND_PREFIX + " " + band);
        // MOVE-32: per-opponent flattener views on.
        for (String name : ShieldTableData.flatOns()) lines.add(ShieldList.FLAT_ON_PREFIX + " " + name);
        // MIR-2: per-opponent MIR-1 off.
        for (String name : ShieldTableData.mirrorOffs()) lines.add(ShieldList.MIRROR_OFF_PREFIX + " " + name);
        // MOVE-34: per-opponent learning-gun mimics as aim members.
        for (String name : ShieldTableData.mimicOns()) lines.add(ShieldList.MIMIC_ON_PREFIX + " " + name);
        // POW-15: per-opponent full-power rules off.
        for (String name : ShieldTableData.fullOffs()) lines.add(ShieldList.FULL_OFF_PREFIX + " " + name);
        // POW-16: per-opponent x.x5 powers.
        for (String name : ShieldTableData.x5Powers()) lines.add(ShieldList.X5_POWER_PREFIX + " " + name);
        // POW-17: per-opponent energy-race power.
        for (String name : ShieldTableData.racePowers()) lines.add(ShieldList.RACE_POWER_PREFIX + " " + name);
        for (String name : ShieldTableData.ramCircs()) lines.add(ShieldList.RAM_CIRC_PREFIX + " " + name);
        // RAM-14: per-opponent heavy rammer dodge.
        for (String name : ShieldTableData.ramHeavies()) lines.add(ShieldList.RAM_HEAVY_PREFIX + " " + name);
        // RAM-17: per-opponent fan rammer dodge.
        for (String name : ShieldTableData.ramFans()) lines.add(ShieldList.RAM_FAN_PREFIX + " " + name);
        // RAM-18: per-opponent escape bend.
        for (String name : ShieldTableData.ramBends()) lines.add(ShieldList.RAM_BEND_PREFIX + " " + name);
        // RAM-20: per-opponent learned shot model.
        for (String name : ShieldTableData.ramLearns()) lines.add(ShieldList.RAM_LEARN_PREFIX + " " + name);
        // RAM-21: per-opponent known rammer.
        for (String name : ShieldTableData.ramKnowns()) lines.add(ShieldList.RAM_KNOWN_PREFIX + " " + name);
        // MOVE-56: per-opponent pattern-matcher mimic.
        for (String name : ShieldTableData.patternMimics()) lines.add(ShieldList.PATTERN_MIMIC_PREFIX + " " + name);
        for (String name : ShieldTableData.patternMegas()) lines.add(ShieldList.PATTERN_MEGAS_PREFIX + " " + name);
        // MOVE-67: per-opponent aim weight.
        for (String name : ShieldTableData.aimWeights()) lines.add(ShieldList.AIM_WEIGHT_PREFIX + " " + name);
        // MOVE-71: per-opponent head-on floor.
        for (String name : ShieldTableData.headOnFloors()) lines.add(ShieldList.HEAD_ON_FLOOR_PREFIX + " " + name);
        // GUN-12: per-opponent free gun.
        for (String name : ShieldTableData.freeGuns()) lines.add(ShieldList.FREE_GUN_PREFIX + " " + name);
        for (String name : ShieldTableData.gunMixes()) lines.add(ShieldList.GUN_MIX_PREFIX + " " + name);
        for (String name : ShieldTableData.holdFlats()) lines.add(ShieldList.HOLD_FLAT_PREFIX + " " + name);
        for (String line : ShieldTableData.regimeSwitches()) lines.add(ShieldList.REGIME_SWITCH_PREFIX + " " + line);
        // SKEY-2: per-opponent surf keys.
        for (String key : ShieldTableData.surfKeys()) lines.add(ShieldList.SURF_KEY_PREFIX + " " + key);
        // COPY-2: per-opponent bred gun copies.
        for (String copy : ShieldTableData.copies()) lines.add(ShieldList.COPY_PREFIX + " " + copy);
        // CONF-1: per-opponent config lines, last so their values stand over the lists above.
        for (String config : ShieldTableData.configs()) lines.add(ShieldList.CONFIG_PREFIX + " " + config);
        return lines;
    }

    /**
     * Opponent memory lives in the data directory; without one, Hadur fights as a stranger.
     * A failure here is printed as a {@code MEM} line and leaves the core without a store,
     * never stops the robot (MEM-4).
     */
    private ProfileStore profileStore() {
        try {
            return FileProfileStore.forRobot(this);
        } catch (RuntimeException e) {
            out.println("MEM," + getRoundNum() + "," + getTime() + ",no-store," + e);
            return null;
        }
    }

    // Hooks for the bench's recorder, which captures replay fixtures (CORE-2).
    // The robot itself does nothing in them.

    /**
     * The engine's facts before the first tick (ROLE-1): the field, the others, the roster
     * ({@code getTeammates()} is null off a team), our name, our starting energy, which says
     * whether we lead, and the sentry border.
     */
    private BattleFacts facts() {
        String[] teammates = getTeammates();
        return new BattleFacts(getBattleFieldWidth(), getBattleFieldHeight(), getOthers(),
            teammates == null ? List.of() : Arrays.asList(teammates), getName(), getEnergy(),
            getNumSentries() > 0 ? getSentryBorderSize() : 0, getNumRounds());
    }

    /**
     * Called once per battle, after the core is built.
     *
     * @param facts the facts the core was built from: the field, the others at the start
     *     (sentries excluded, as {@code getOthers()} counts), and on a team the roster, our
     *     name, our starting energy and the sentry border
     */
    protected void battleStarted(BattleFacts facts) {}

    /**
     * Called at the start of every round, after the core's and guard's {@code newRound}.
     *
     * @param round the round number, from 0
     */
    protected void roundStarted(int round) {}

    /**
     * Called every turn after the core's tick, before the orders are applied.
     *
     * @param in the input the core was given
     * @param orders the orders it returned (or the guard's safe orders)
     */
    protected void ticked(BotInput in, BotOrders orders) {}

    /**
     * This turn's {@link BotInput}: the getters (headings in radians, 0 = north, clockwise;
     * position in px from the bottom-left corner) and the events queued since the last
     * turn, which are then cleared.
     */
    private BotInput input() {
        BotInput in = new BotInput(getTime(), getRoundNum(), getX(), getY(),
            getHeadingRadians(), getVelocity(), getEnergy(), getGunHeat(),
            getGunCoolingRate(), getGunHeadingRadians(), getGunTurnRemainingRadians(),
            getRadarHeadingRadians(), getOthers(), pending, getNumSentries(),
            // The border size has a default even without sentries; it only matters with them.
            getNumSentries() > 0 ? getSentryBorderSize() : 0);
        pending.clear();
        return in;
    }

    /** MOVE-44: the last max velocity the core asked for (the engine's default is full speed). */
    private double lastMaxVelocity = Rules.MAX_VELOCITY;

    /**
     * Turns the core's orders into Robocode setter calls. A NaN field means "leave the
     * previous setting in place", exactly as not calling that setter; a fire power of 0 (or
     * less) holds fire. The setters only queue the orders; {@code execute()} carries them
     * out.
     */
    private void apply(BotOrders o) {
        if (!Double.isNaN(o.maxVelocity())) lastMaxVelocity = o.maxVelocity();
        // MOVE-44: against a table-named exact-velocity pattern matcher, never drive at exactly 8 or exactly 0.
        boolean jitter = core != null && core.duel() != null && core.duel().velocityJitter();
        // MOVE-45: against a table-named rounded-velocity pattern matcher, a full-speed order becomes a random 7 to 8.
        boolean band = core != null && core.duel() != null && core.duel().speedBand();
        // The offset is 1e-12 to 2e-12: far above the double spacing at 8 (1.8e-15), so it never rounds back to 8.
        if (band && lastMaxVelocity >= Rules.MAX_VELOCITY) {
            setMaxVelocity(Rules.MAX_VELOCITY - Math.random());
        } else if (jitter && lastMaxVelocity >= Rules.MAX_VELOCITY) {
            setMaxVelocity(Rules.MAX_VELOCITY - (1 + Math.random()) / 1e12);
        } else if (jitter && lastMaxVelocity <= 0) {
            // A stop order (max velocity 0) becomes a crawl too small to move us but never exactly 0.
            setMaxVelocity((1 + Math.random()) / 1e12);
        } else if (!Double.isNaN(o.maxVelocity())) {
            setMaxVelocity(o.maxVelocity());
        }
        if (!Double.isNaN(o.bodyTurn())) setTurnRightRadians(o.bodyTurn());
        if (!Double.isNaN(o.ahead())) setAhead(jitter && o.ahead() == 0 ? (Math.random() - 0.5) / 1e12 : o.ahead());
        if (!Double.isNaN(o.gunTurn())) setTurnGunRightRadians(o.gunTurn());
        if (!Double.isNaN(o.radarTurn())) setTurnRadarRightRadians(o.radarTurn());
        if (o.firePower() > 0) setFire(o.firePower());
        // A4: the tick's reports to teammates; the engine delivers them on the next tick.
        for (byte[] message : o.messages()) {
            try {
                broadcastMessage(message);
            } catch (IOException | RuntimeException e) {
                if (console != null) console.println("LINK," + getRoundNum() + "," + getTime() + ",send-failed," + e);
            }
        }
    }

    // REF-1: while the reference drive (hadur117.ref) is on, its turn runs before the engine carries the turn's
    // orders out, and each order channel takes the orders of the one that owns it. With the drive off every
    // override below passes its order straight on.

    /** Runs the reference drive's turn, if it is on, then carries the turn's orders out. */
    @Override
    public void execute() {
        if (RefDrive.aiming() && core != null && core.duel() != null) RefDrive.setHadurPower(core.duel().refPower());
        RefDrive.turn(this);
        super.execute();
    }

    @Override
    public void setAhead(double distance) {
        if (RefDrive.passBody()) super.setAhead(distance);
    }

    @Override
    public void setBack(double distance) {
        if (RefDrive.passBody()) super.setBack(distance);
    }

    @Override
    public void setTurnRightRadians(double radians) {
        if (RefDrive.passBody()) super.setTurnRightRadians(radians);
    }

    @Override
    public void setTurnLeftRadians(double radians) {
        if (RefDrive.passBody()) super.setTurnLeftRadians(radians);
    }

    @Override
    public void setMaxVelocity(double v) {
        if (RefDrive.passBody()) super.setMaxVelocity(v);
    }

    @Override
    public void setTurnGunRightRadians(double radians) {
        if (RefDrive.passGun()) super.setTurnGunRightRadians(radians);
    }

    @Override
    public void setTurnRadarRightRadians(double radians) {
        if (RefDrive.passRadar()) super.setTurnRadarRightRadians(radians);
    }

    @Override
    public void setFire(double power) {
        if (!RefDrive.active()) {
            super.setFire(power);
            return;
        }
        if (!RefDrive.passGun()) return;
        if (RefDrive.aiming() && core != null && core.duel() != null && !core.duel().refMayFire()) return;
        double x = getX();
        double y = getY();
        double heading = getGunHeadingRadians();
        Bullet b = setFireBullet(RefDrive.swapPower(power, getRoundNum()));
        if (b != null) RefDrive.shotFired(getTime(), x, y, heading, b.getPower());
        if (b != null && RefDrive.aiming() && core != null && core.duel() != null) {
            core.duel().refShotFired(getTime(), new java.awt.geom.Point2D.Double(x, y), heading, b.getPower());
        }
    }

    // Events arrive during execute(), in the engine's priority order, and are handed to
    // the core with the next tick's input.

    /** A scan: bearing relative to our heading (radians), distance (px), and the robot's state. */
    @Override
    public void onScannedRobot(ScannedRobotEvent e) {
        pending.add(new BotEvent.Scan(e.getName(), e.getBearingRadians(), e.getDistance(),
            e.getEnergy(), e.getHeadingRadians(), e.getVelocity(), e.isSentryRobot()));
        RefDrive.onScanned(e);
    }

    /** An enemy bullet hit us: the shooter, its power, where it hit and its heading. */
    @Override
    public void onHitByBullet(HitByBulletEvent e) {
        Bullet b = e.getBullet();
        pending.add(new BotEvent.HitByBullet(e.getName(), e.getPower(), b.getX(), b.getY(),
            e.getHeadingRadians()));
        RefDrive.onHitByBullet(e);
    }

    /**
     * One of our bullets hit a robot. The victim's energy and our bullet's power let the
     * ledger subtract our damage from the enemy's next energy drop (WAVE-1); the heading
     * names the bullet for the shadows (MOVE-1).
     */
    @Override
    public void onBulletHit(BulletHitEvent e) {
        pending.add(new BotEvent.BulletHit(e.getName(), e.getBullet().getPower(), e.getEnergy(),
            e.getBullet().getHeadingRadians()));
        RefDrive.onBulletHit(e);
    }

    /**
     * One of our bullets met an enemy bullet: our power, where they met, the enemy
     * bullet's power, our bullet's heading (SHIELD-1, MOVE-1) and the enemy bullet's (SHIELD-9).
     */
    @Override
    public void onBulletHitBullet(BulletHitBulletEvent e) {
        Bullet hit = e.getHitBullet();
        pending.add(new BotEvent.BulletHitBullet(e.getBullet().getPower(), hit.getX(), hit.getY(),
            hit.getPower(), e.getBullet().getHeadingRadians(), hit.getName(),
            hit.getHeadingRadians()));
        RefDrive.onBulletHitBullet(e);
    }

    /**
     * A teammate's message (A4). Hadur's reports are byte arrays; anything else is passed on
     * as no bytes, which the core's link codec refuses and counts (LINK-2).
     */
    @Override
    public void onMessageReceived(MessageEvent e) {
        Object message = e.getMessage();
        pending.add(new BotEvent.Message(e.getSender(),
            message instanceof byte[] ? (byte[]) message : new byte[0]));
    }

    /** One of our bullets reached a wall. */
    @Override
    public void onBulletMissed(BulletMissedEvent e) {
        pending.add(new BotEvent.BulletMissed(e.getBullet().getPower(),
            e.getBullet().getHeadingRadians()));
    }

    /** We drove into a wall; the bearing is relative to our heading. */
    @Override
    public void onHitWall(HitWallEvent e) {
        pending.add(new BotEvent.HitWall(e.getBearingRadians()));
    }

    /**
     * We collided with a robot: the energy ledger takes the collision damage out of the
     * enemy's next energy drop before classifying it as a shot (WAVE-1).
     */
    @Override
    public void onHitRobot(HitRobotEvent e) {
        pending.add(new BotEvent.HitRobot(e.getName(), e.getBearingRadians(), e.getEnergy(),
            e.isMyFault()));
        RefDrive.onHitRobot(e);
    }

    /** A robot died; melee drops it within the tick (MSENSE-1). */
    @Override
    public void onRobotDeath(RobotDeathEvent e) {
        pending.add(new BotEvent.RobotDeath(e.getName()));
    }

    /** The engine skipped one of our turns: the core counts it and sheds nothing (TIME-15). */
    /**
     * BENCH-617: a bench build writes each long turn's wall time to the robot's console, so a run can tell a turn of
     * ours held up while it computes from a stall outside it. Off in every release.
     */
    static final boolean TURN_LOG = false;
    private static long turnLogTurns;
    private static long turnLogMicros;

    /** BENCH-617: TURNT for a turn over 0.8 ms (round, turn, wall clock ms, turn us, core call us); TURNS every 500 turns (turns, total us). */
    private void turnLog(long top) {
        long micros = (System.nanoTime() - top) / 1000;
        turnLogTurns++;
        turnLogMicros += micros;
        if (micros > 800) {
            out.println("TURNT," + getRoundNum() + "," + getTime() + "," + System.currentTimeMillis() + "," + micros + "," + lastTickNanos / 1000);
        }
        if (turnLogTurns % 500 == 0) out.println("TURNS," + getRoundNum() + "," + getTime() + "," + turnLogTurns + "," + turnLogMicros);
    }

    @Override
    public void onSkippedTurn(SkippedTurnEvent e) {
        pending.add(new BotEvent.SkippedTurn(e.getSkippedTurn()));
        battleSkippedTurns++;
        // RES-15: the engine disables a robot after more than 30 consecutive skipped turns.
        skipRun = e.getSkippedTurn() == lastSkippedTurn + 1 ? skipRun + 1 : 1;
        lastSkippedTurn = e.getSkippedTurn();
        longestSkipRun = Math.max(longestSkipRun, skipRun);
        RefDrive.onSkippedTurn(e);
    }

    /** We won the round. No file I/O here; the save waits for {@link #onRoundEnded}. */
    @Override
    public void onWin(WinEvent e) {
        reportRound("win");
    }

    /** We died. No file I/O here, and no save for a dead robot (see {@link #onRoundEnded}). */
    @Override
    public void onDeath(DeathEvent e) {
        reportRound("loss");
        RefDrive.onDeath(e);
    }

    /** The round is over: report it if nothing else has, then checkpoint the profile. */
    @Override
    public void onRoundEnded(RoundEndedEvent e) {
        // The engine can deliver this before WinEvent in the round's last batch.
        if (!team) {
            reportRound(getEnergy() <= 0 ? "loss" : getOthers() == 0 ? "win" : "draw");
        } else if (getEnergy() > 0) {
            // A5: a living teammate keeps getOthers() above 0, so on a team a member alive
            // at the round's end is on the winning side. At energy 0 the win or death event
            // that follows in the same batch says which it was.
            reportRound("win");
        }
        // A checkpoint: the robot may not get to the battle's end (MEM-3), and TIME-4
        // caps what each one writes. File I/O is safe here, unlike in onWin and onDeath.
        // Only when alive: a dead robot's thread that stops to write keeps it in the
        // round, where the enemy goes on shooting it and its last bullets still refund it
        // energy (the S3 bench saw this).
        if (core != null && getEnergy() > 0) core.checkpoint(getTime());
    }

    /** REF-29: under {@code mov.ref-seed=2}, the hits the reference drive's danger stores took go to a data file. */
    private void saveRefSeed() {
        byte[] seed = hadur117.ref.model.RefSeed.recorded();
        if (seed.length == 0) return;
        try (RobocodeFileOutputStream out = new RobocodeFileOutputStream(getDataFile("refseed.bin"))) {
            out.write(seed);
        } catch (IOException | RuntimeException ex) {
            out.println("REF,seed," + ex);
        }
    }

    /** The battle is over: the final profile save (MEM-3) and the health record (RES-8). */
    @Override
    public void onBattleEnded(BattleEndedEvent e) {
        saveRefSeed();
        if (core == null) return;
        core.battleEnded(getTime());
        core.writeBattleHealth(battleRounds, battleRoundsSurvived, battleFaults, battleSkippedTurns, setupMillis,
            firstTurn, longestSkipRun);
    }

    /** One R record per round (RES-5), from whichever end-of-round event comes first. */
    private void reportRound(String result) {
        if (roundReported || core == null) return;
        roundReported = true;
        // RES-8: battle totals for the health record; a draw counts as survived, only a
        // loss does not.
        battleRounds++;
        if (!"loss".equals(result)) battleRoundsSurvived++;
        battleFaults += guard.faultsThisRound();
        core.roundEnded(getTime(), result, getEnergy(), guard.faultsThisRound());
    }
}
