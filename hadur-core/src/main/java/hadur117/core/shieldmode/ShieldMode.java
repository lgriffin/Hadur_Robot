package hadur117.core.shieldmode;

import hadur117.core.physics.Angles;
import hadur117.core.physics.Rules;
import hadur117.core.port.Telemetry;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/**
 * Hadur's own bullet shield (SHIELD-5, SHIELD-6): sit still and shoot the enemy's bullets
 * down.
 *
 * <p>Against a still target most guns fire head-on, so the heading of each enemy bullet can
 * be worked out from where the two robots stood. For each enemy wave that would hit us, the
 * mode plans a bullet, no stronger than the enemy's, that meets it in mid-air
 * ({@link ShieldGeometry}), stepping 0.1 px sideways on the tick before it fires so the two
 * paths are not collinear. Between shields it fires at the enemy only when its gun will be
 * cool again in time for the enemy's next shot. The heading is predicted by twelve
 * predictors: four head-on bases (from where the enemy stood on the tick before it fired,
 * from its firing point, from where its velocity was taking it, and at where we stood on the
 * firing tick), each plain, plus a learned offset, and plus a learned offset times our
 * lateral direction. The predictor that has matched the most enemy bullets exactly is used.</p>
 *
 * <p><b>When it is on (SHIELD-5).</b> {@link ShieldList} is asked once, with the opponent's
 * name at the first scan. For a listed opponent each round opens in shield mode. For anyone
 * else, and when the list is empty, the mode never starts and every method here returns at
 * once without a record: the duel plays exactly as it did before this class existed. Only
 * the Duel's brain makes one, and only for a battle of one opponent.</p>
 *
 * <p><b>When it is left.</b></p>
 * <ul>
 * <li>For the rest of the battle (SHIELD-6): the enemy's bullet damage has exceeded the
 *     {@link ShieldBudget}'s allowance, the amount that would hold our score share at 85%.</li>
 * <li>For the rest of the round, back on at the next round's start:
 *     <ul>
 *     <li>{@code close}: the enemy is within {@link #CLOSE_RANGE} px, so a rammer is on us;</li>
 *     <li>{@code rammed}: the enemy drove into us;</li>
 *     <li>{@code unpredicted}: {@link #MAX_UNPREDICTED_HITS} of its bullets hit us that no
 *         predictor had matched, so the predictions are failing;</li>
 *     <li>{@code outhit}: at least {@link #MIN_HITS_TO_JUDGE} of its bullets hit us and more
 *         than we shot down;</li>
 *     <li>{@code quiet}: it has fired nothing for {@link #QUIET_TICKS} ticks, so there is
 *         nothing to shield against and the gun is better used by the duel;</li>
 *     </ul></li>
 * </ul>
 *
 * <p>Records, written only when the opponent is listed: {@code SH,round,tick,on}, {@code
 * SH,round,tick,exit,reason} and {@code SH,round,tick,off,budget} as the mode changes, and
 * at each round's end {@code SR,round,tick,shieldShots,intercepts,hitsTaken,unpredicted,
 * attackShots,damageTaken,allowed,exit}.</p>
 *
 * <p><b>Toward Nullstride's shield (SHIELD-8 to SHIELD-12).</b> {@link ShieldDesign} switches
 * each difference from Nullstride 2.3.3's design on or off, so each can be benched on
 * its own; {@link ShieldDesign#NONE} has them all off, which is the mode described above.
 * {@link ShieldDesign#SHIPPED} (SHIELD-13, since 3.13) turns on hold, learn, mode and stay.</p>
 *
 * <p>For each enemy bullet that hits us while the opponent is listed, an {@code
 * SB,round,tick,class,ordinal,predicted,power} record says why it got through: {@code off}
 * (shield mode was not on), {@code nowave} (no wave of ours matched it), {@code missed} (a
 * shield bullet was fired at it), {@code first} (the round's first enemy bullet, with no shield
 * fired) or {@code unshielded} (no shield fired at a later bullet); {@code ordinal} counts the
 * round's enemy bullets from 0 and {@code predicted} is 1 when a predictor was exact.</p>
 *
 * <p><b>The crossing shield (SHIELD-42).</b> For a shield-listed opponent whose config line sets
 * {@code shd.cross=1}, the heading of each enemy bullet is the head-on guess its recent bullets
 * fit most tightly ({@link CrossAim}), the shot is the cheapest one whose path truly crosses the
 * bullet's ({@link CrossShot}), and the exits are the round's: inside {@link #CROSS_NEAR} px the
 * duel drives until {@link #CROSS_BACK} px; {@link #CROSS_WILD_HITS} wild hits among the last
 * {@link #CROSS_RECENT} enemy bullets ({@code wild}), {@link #CROSS_QUIET_TICKS} ticks with no
 * enemy shot while it is not behind on energy ({@code quiet}) or our energy under
 * {@link #CROSS_SPENT} ({@code spent}) hand the rest of the round to the duel. The battle is
 * left only after {@link #CROSS_STAY_DAMAGE} damage taken while shielding. Off for every
 * opponent no such line names.</p>
 *
 * <p>Plain Java and the engine's physics only; deterministic (CORE-2, RES-6), and every
 * list is bounded (RES-2).</p>
 */
public final class ShieldMode {
    /** Head-on bases for a bullet's heading; see {@link #onEnemyShot}. */
    public static final int BASES = 4;
    /** Head-on bases with SHIELD-12's body-turn base. */
    public static final int MAX_BASES = BASES + 1;
    /** How close a predicted heading must be to count as exact. */
    public static final double EXACT = 1e-5;
    /** SHIELD-45: a hit this far off the heading its shield shot was planned against is off the aim, radians. */
    static final double AIM_BAIL_ERROR = 0.003;
    /** SHIELD-45: only the round's first this many enemy bullets can count as off-aim hits. */
    static final int AIM_BAIL_WINDOW = 8;
    /** The sideways step taken on the tick before a shield fires. */
    public static final double WIGGLE = 0.1;
    /** SHIELD-22: the share of the widest shadow a cheaper plan needs to win with cheap on. */
    public static final double CHEAP_SHARE = 0.5;
    /** Bullets that hit us with no predictor exact, in one round, before the round's exit. */
    public static final int MAX_UNPREDICTED_HITS = 2;
    /** Hits taken in one round, outnumbering our interceptions, before the round's exit. */
    public static final int MIN_HITS_TO_JUDGE = 3;
    /** Closer than this, in px, the enemy is ramming or about to. */
    public static final double CLOSE_RANGE = 100;
    /** Ticks without an enemy shot after which the round leaves shield mode. */
    public static final int QUIET_TICKS = 120;
    /** SHIELD-27: the gap, px, a close start is opened to before the shield stands still. */
    public static final double BREAK_RANGE = 150;
    /** SHIELD-27: the last tick of a round the break-off may run; after it the shield stands. */
    public static final long BREAK_TICKS = 60;
    /** SHIELD-35: the gap, px, past which a yielded drive comes back to the shield. */
    public static final double YIELD_BACK = 250;
    /** Ticks without an enemy shot after which we fire at it anyway. */
    public static final int IDLE_TICKS = 32;
    /** SHIELD-42: inside this gap, px, the crossing shield hands the drive to the duel. */
    public static final double CROSS_NEAR = 110;
    /** SHIELD-42: the gap, px, past which the crossing shield takes the drive back. */
    public static final double CROSS_BACK = 160;
    /** SHIELD-42: the wild hits among the last {@link #CROSS_RECENT} enemy bullets that end the round's shielding. */
    public static final int CROSS_WILD_HITS = 3;
    /** SHIELD-42: the enemy bullets a wild hit is counted over. */
    public static final int CROSS_RECENT = 6;
    /** SHIELD-42: a hit is wild at this power or more, off the planned heading by more than {@link #CROSS_WILD_ERROR}. */
    public static final double CROSS_WILD_POWER = 1.0;
    /** SHIELD-42: the aim error, radians, past which a hit is wild. */
    public static final double CROSS_WILD_ERROR = 1e-3;
    /** SHIELD-42: ticks without an enemy shot after which the round's shielding ends, unless the enemy is behind on energy. */
    public static final int CROSS_QUIET_TICKS = 250;
    /** SHIELD-42: under this energy of ours the round's shielding ends. */
    public static final double CROSS_SPENT = 0.3;
    /** SHIELD-42: the damage taken while shielding after which the crossing shield is off for the battle. */
    public static final double CROSS_STAY_DAMAGE = 800;
    /** SHIELD-43: the range under which the duel has the drive, and the range that gives it back. */
    public static final double CROSSV_NEAR = 110;
    public static final double CROSSV_NEAR_BACK = 160;
    /** SHIELD-43: the enemy bullet damage after which the mode is off for the battle. */
    public static final double CROSSV_STAY = 800;
    /** SHIELD-43: ticks without enemy fire after which the round goes to the duel, unless we lead on energy. */
    public static final int CROSSV_STALL = 250;
    /** SHIELD-43: this many strong hits off the aim among the last six enemy bullets end the round's shield. */
    public static final int CROSSV_BURST_HITS = 3;
    static final double CROSSV_BURST_ERROR = 1e-3;
    static final double CROSSV_BURST_POWER = 1;
    /** SHIELD-43: how exactly the gun must sit on a planned angle, radians. */
    static final double CROSSV_GUN = 1e-5;

    /** SHIELD-17: the enemy's weight against one wall's in the opening drive's anti-gravity. */
    static final double MOVE_ENEMY_WEIGHT = 3;
    /** SHIELD-17: the distance ordered each tick of the opening drive, px. */
    static final double MOVE_AHEAD = 100;

    private static final int HISTORY = 8;
    private static final int MAX_WAVES = 16;
    private static final int MAX_OWN_BULLETS = 16;
    private static final double MAX_GUN_TURN = Math.toRadians(20);
    private static final int POWER_SAMPLES = 10;

    /** One tick's view of the duel. */
    public static final class Situation {
        final long time;
        final double x;
        final double y;
        final double heading;
        final double gunHeading;
        final double gunHeat;
        final double coolingRate;
        final double energy;
        final double enemyX;
        final double enemyY;
        final double enemyEnergy;
        final double attackAngle;
        final double attackPower;
        final boolean gunOnTarget;
        final boolean mayFire;
        final double fieldWidth;
        final double fieldHeight;

        /**
         * One tick's view of the duel. {@code attackAngle} and {@code attackPower} are what
         * the main gun would fire at the enemy; {@code gunOnTarget} says whether the gun
         * finished last tick's turn and may fire at that aim.
         *
         * @param time the tick
         * @param x our x, px
         * @param y our y, px
         * @param heading our body's heading, radians
         * @param gunHeading our gun's heading, radians
         * @param gunHeat the gun's heat
         * @param coolingRate the gun's cooling rate per tick
         * @param energy our energy
         * @param enemyX the enemy's x at the last scan, px
         * @param enemyY the enemy's y at the last scan, px
         * @param enemyEnergy the enemy's energy at the last scan
         * @param attackAngle the angle the main gun would aim at
         * @param attackPower the power the main gun would fire
         * @param gunOnTarget whether the gun may fire at the attack aim
         * @param mayFire whether the conductor lets a shot leave this tick (WEAVE-3)
         */
        public Situation(long time, double x, double y, double heading, double gunHeading,
                         double gunHeat, double coolingRate, double energy, double enemyX,
                         double enemyY, double enemyEnergy, double attackAngle,
                         double attackPower, boolean gunOnTarget, boolean mayFire) {
            this(time, x, y, heading, gunHeading, gunHeat, coolingRate, energy, enemyX, enemyY,
                enemyEnergy, attackAngle, attackPower, gunOnTarget, mayFire, Double.NaN, Double.NaN);
        }

        /**
         * One tick's view of the duel on a field of known size, which SHIELD-17's opening
         * drive needs; the other parameters are as above.
         *
         * @param time the tick
         * @param x our x, px
         * @param y our y, px
         * @param heading our body's heading, radians
         * @param gunHeading our gun's heading, radians
         * @param gunHeat the gun's heat
         * @param coolingRate the gun's cooling rate per tick
         * @param energy our energy
         * @param enemyX the enemy's x at the last scan, px
         * @param enemyY the enemy's y at the last scan, px
         * @param enemyEnergy the enemy's energy at the last scan
         * @param attackAngle the angle the main gun would aim at
         * @param attackPower the power the main gun would fire
         * @param gunOnTarget whether the gun may fire at the attack aim
         * @param mayFire whether the conductor lets a shot leave this tick (WEAVE-3)
         * @param fieldWidth the battlefield's width, px, or NaN when not known
         * @param fieldHeight the battlefield's height, px, or NaN when not known
         */
        public Situation(long time, double x, double y, double heading, double gunHeading,
                         double gunHeat, double coolingRate, double energy, double enemyX,
                         double enemyY, double enemyEnergy, double attackAngle,
                         double attackPower, boolean gunOnTarget, boolean mayFire,
                         double fieldWidth, double fieldHeight) {
            this.time = time;
            this.x = x;
            this.y = y;
            this.heading = heading;
            this.gunHeading = gunHeading;
            this.gunHeat = gunHeat;
            this.coolingRate = coolingRate;
            this.energy = energy;
            this.enemyX = enemyX;
            this.enemyY = enemyY;
            this.enemyEnergy = enemyEnergy;
            this.attackAngle = attackAngle;
            this.attackPower = attackPower;
            this.gunOnTarget = gunOnTarget;
            this.mayFire = mayFire;
            this.fieldWidth = fieldWidth;
            this.fieldHeight = fieldHeight;
        }
    }

    /** What to do this tick. {@code attack} marks a shot at the enemy rather than a shield. */
    public static final class Command {
        /** Body turn, radians, right positive. */
        public final double bodyTurn;
        /** Distance to drive ahead, px; the sideways step. */
        public final double ahead;
        /** Gun turn, radians, right positive. */
        public final double gunTurn;
        /** Power to fire, or 0 to hold fire. */
        public final double firePower;
        /** Whether a shot is at the enemy (true) or at one of its bullets (false). */
        public final boolean attack;

        Command(double bodyTurn, double ahead, double gunTurn, double firePower, boolean attack) {
            this.bodyTurn = bodyTurn;
            this.ahead = ahead;
            this.gunTurn = gunTurn;
            this.firePower = firePower;
            this.attack = attack;
        }
    }

    private static final class EnemyWave {
        long time;
        double ox;
        double oy;
        double power;
        double speed;
        final double[] headings = new double[MAX_BASES];
        /** SHIELD-42: the crossing shield's head-on guesses. */
        final double[] guesses = new double[CrossAim.CANDIDATES];
        /** SHIELD-42: the heading the wave's shot was last planned against; NaN before any plan. */
        double planned = Double.NaN;
        double direction = 1;
        boolean shieldTried;
        boolean shieldFired;
        boolean resolved;
        /** SHIELD-14: built from an uncertain shot; its power is a guess. */
        boolean uncertain;
        int ordinal;
        /** SHIELD-43: the four bases of the second aim picker. */
        final double[] crossv = new double[CrossShield.N];
    }

    private static final class Plan {
        EnemyWave wave;
        long fireTime;
        double x;
        double y;
        double wiggle;
        double angle;
        double width;
        double power;
        /** SHIELD-45: the enemy bullet's heading the plan's shadow was solved for; NaN on the crossing plans. */
        double heading = Double.NaN;
        /** SHIELD-52: planned under the body-edge bound. */
        boolean edge;
    }

    private final ShieldList list;
    private final Telemetry telemetry;
    private final ShieldBudget budget;
    private final ShieldDesign design;
    private final int bases;
    private final int predictors;

    private final long[] scanTime = new long[HISTORY];
    private final double[][] scan = new double[HISTORY][7];
    private int scans;
    private final List<EnemyWave> waves = new ArrayList<>();
    /** Our shield bullets in flight: {power, heading}, oldest first. */
    private final List<double[]> ownBullets = new ArrayList<>();
    private final int[] exactHits = new int[3 * MAX_BASES];
    private final double[] offsets = new double[MAX_BASES];
    private final double[] directionalOffsets = new double[MAX_BASES];
    private int offsetSamples;
    /** SHIELD-18: a shipped offset's weight in its base's running mean, as that many bullets. */
    private final int[] seedWeight = new int[MAX_BASES];
    private final int[] directionalSeedWeight = new int[MAX_BASES];
    /** SHIELD-10: the kept errors per base, plain and times the lateral direction. */
    private final ModalOffset[] modal = new ModalOffset[MAX_BASES];
    private final ModalOffset[] directionalModal = new ModalOffset[MAX_BASES];
    private double lateralDirection = 1;
    private Plan plan;
    private long enemyNextFire;
    /** SHIELD-48: whether the shield holds through skipped turns (shd.skip-fire). */
    private boolean skipFire;
    /** SHIELD-61: whether a late shot's aim is dated back by its lateness (shd.late-aim). */
    private boolean lateAim;
    /** SHIELD-66: no attack-aim search while the shield holds its attack, for this opponent. */
    private boolean idleAimOff = IDLE_AIM_OFF;
    /** SHIELD-61: the most ticks a shot may be late and still be dated back. */
    static final int LATE_AIM_MAX = 5;
    /** SHIELD-61: whether the enemy's last shot had a guessed power, so the tick its gun cooled is not known. */
    private boolean lastShotUncertain;
    /** SHIELD-49: the late-shot step, px; 0 off (shd.late-dodge). */
    private int lateDodge;
    /** SHIELD-52: the margin past the body box edge for the fallback meeting bound, px; NaN off (shd.edge). */
    private double edgeMargin = Double.NaN;
    /** SHIELD-52: true while a plan is sought, or checked, under the body-edge bound. */
    private boolean edgeNow;
    /** SHIELD-52: the bullet heading the body-edge bound is measured along, while edgeNow. */
    private double edgeHeading;

    /** The last turn a shield bullet may meet a wave in: the half-diagonal bound, or SHIELD-52's body-edge bound while it is in use. */
    private long lastTurn(double ox, double oy, long waveTime, double speed, double x, double y) {
        return edgeNow
            ? ShieldGeometry.lastTurnBeforeEdge(ox, oy, waveTime, speed, x, y, edgeHeading, edgeMargin)
            : ShieldGeometry.lastTurnBeforeContact(ox, oy, waveTime, speed, x, y);
    }
    /** SHIELD-49: the fire tick of the latest late enemy shot not yet stepped from; 0 none. */
    private long lateFire;
    /** SHIELD-49: the side of the step under way (+1 ahead, -1 back), 0 when none. */
    private double dodgeSide;
    /** SHIELD-49: the side of the last step; steps alternate. */
    private double lastDodge = 1;
    /** SHIELD-49: where the step under way started. */
    private double dodgeX;
    private double dodgeY;
    /** SHIELD-48: the wave whose planned fire tick was skipped, while it waits to be planned again. */
    private EnemyWave overdue;

    /**
     * SHIELD-48 (shd.skip-fire): the fire tick of a shot first seen on the scan at {@code now}, with the scan
     * before it at {@code prevScan}. The bullet left on a tick in [prevScan, now - 1]; across missed scans
     * the duel's guess is the newest wave it holds, which is the scan before the gap. With the knob on, the
     * tick the enemy's gun was next cool, held inside that span, stands in for it.
     */
    public long resolveFireTime(long guess, long prevScan, long now) {
        if (!listed || !skipFire || now - prevScan <= 1) return guess;
        return Math.max(prevScan, Math.min(now - 1, enemyNextFire));
    }
    private long lastEnemyShot;
    private double lastEnemyPower = 2.0;
    private double coolingRate = 0.1;
    private boolean enemyMoved;
    private int wiggleSide = 1;

    /** The opponent the list was asked about, and the answer. */
    private String decidedFor;
    /** SHIELD-11, SHIELD-19: this opponent's battle exit, from the shield list. */
    private double stayDamage = ShieldDesign.STAY_DAMAGE;
    /** SHIELD-33: waves for this opponent's sub-0.1 shots. */
    private boolean tiny;
    /** SHIELD-41: the sub-0.1 bullets that have hit us this battle, which switch the tiny-shot waves on by themselves. */
    private int tinyHits;
    /** SHIELD-41: the least sub-0.1 hits that switch the tiny-shot waves on against an opponent no line names. */
    static final int TINY_AUTO_HITS = 3;
    /** SHIELD-41: whether the hit count switches the waves on at all. On since the PC reads of rounds 53 and 54; the notinyauto bench arm turns it off. */
    private boolean tinyAuto = true;
    /** SHIELD-41: a bullet under this power is a tiny shot (the ledger's smallest real shot). */
    private static final double TINY_POWER = 0.1 - 1e-6;
    /** SHIELD-20, SHIELD-21: whether shot plans from where we stand come first against this opponent. */
    /** SHIELD-25: the least power of a shield shot against an enemy on the floor list. */
    public static final double FLOOR_POWER = 0.4;
    private boolean still;
    /** SHIELD-40: attack shots allowed while shielding against this opponent. */
    private boolean fire;
    /** SHIELD-56: the share of enemy shots off its cadence, in percent, from which the shield fires as on a fire line (0 = never). */
    private double fireLate;
    /** SHIELD-56: on master the rule is off unless a config line sets it. */
    static final double FIRE_LATE_DEFAULT = 0;
    /** SHIELD-56: the enemy shots the battle needs before the late share may turn the fire on. */
    static final int FIRE_LATE_MIN_SHOTS = 30;
    /** SHIELD-56: a shot this many ticks or more after the enemy's gun was cool is off its cadence (a pause counts; a steady one or two ticks does not). */
    static final int FIRE_LATE_TICKS = 3;
    /** SHIELD-56: the battle's enemy shots and those off its cadence (3 or more ticks after its gun was cool). */
    private int fireLateShots;
    private int fireLateCount;
    /** SHIELD-56: the late share has turned the shield fire on. */
    private boolean fireByLate;
    /** SHIELD-57: plan the heaviest crossing bullet first, not the earliest. */
    private boolean heavyFirst;
    /** SHIELD-25: no shield shot under {@link #FLOOR_POWER} against this enemy. */
    private boolean floor;
    /** SHIELD-27: break off a close start against this enemy (per-opponent list). */
    private boolean closeBreak;
    /** SHIELD-27: the gap has been at least {@link #BREAK_RANGE} px this round, or the break-off is over. */
    private boolean opened;
    /** SHIELD-35: yield the drive while this enemy is close (per-opponent list). */
    private boolean closeYield;
    /** SHIELD-35: the drive is yielded this tick (inside {@link #BREAK_RANGE} px, until past {@link #YIELD_BACK}). */
    private boolean yielded;
    /** SHIELD-36: leave the round after {@link #MAX_UNPREDICTED_HITS} unpredicted hits, with stay on (per-opponent list). */
    private boolean roundBail;
    /** SHIELD-45: off-aim hits among the round's first bullets that leave the round; 0 off. */
    private int aimBail;
    /** SHIELD-45: off-aim hits this round. */
    private int aimMissesThisRound;
    /** SHIELD-45: the round was left on off-aim hits, so its later hits are the duel's. */
    private boolean aimBailed;
    /** SHIELD-43: the second aim picker and shot planner, for an opponent a config line names. */
    private boolean crossv;
    private final CrossShield.Aim crossvAim = new CrossShield.Aim();
    /** SHIELD-43: one bit per ended enemy bullet this round, newest lowest: a strong hit the aim did not hold. */
    private int burst;
    /** SHIELD-38: the step aside before a shield shot, in px ({@link #WIGGLE} unless a line names the opponent). */
    private double step = WIGGLE;
    /** CONF-2: SHIELD-25's floor power and SHIELD-36's hit count for this opponent ({@link #FLOOR_POWER} and {@link #MAX_UNPREDICTED_HITS} unless a config sets them). */
    private double floorPower = FLOOR_POWER;
    private int bailHits = MAX_UNPREDICTED_HITS;
    /** SHIELD-42: the crossing shield plays against this opponent (a config line's {@code shd.cross=1} on a shield-listed opponent). */
    private boolean cross;
    /** SHIELD-42: which head-on guess this opponent's bullets follow. */
    private final CrossAim crossAim = new CrossAim();
    /** SHIELD-42: the wild hits that end a round's shielding ({@link #CROSS_WILD_HITS} unless a config sets {@code shd.bail-hits}). */
    private int crossWildHits = CROSS_WILD_HITS;
    /** SHIELD-50 (shd.cross-early): each crossing goes at the first tick that has one, so a gun as busy as the enemy's never falls behind it. */
    private boolean crossEarly;
    /** SHIELD-42: the bullet damage taken while the crossing shield was on, this battle. */
    private double crossTaken;
    /** SHIELD-42: whether each of the round's last enemy bullets was a wild hit, and how many are kept. */
    private final boolean[] crossWild = new boolean[CROSS_RECENT];
    private int crossSeen;
    private boolean listed;
    private boolean battleOff;
    private boolean roundOff;
    private String exitReason = "-";
    private String battleExit = "budget";
    private boolean announced;
    private int round;
    private long now;

    private int hitsThisRound;
    private int unpredictedThisRound;
    private int interceptsThisRound;
    private int shieldShotsThisRound;
    private int attackShotsThisRound;
    /** SHIELD-53: the range inside which the held gun fires the main gun's shot when no shield plan exists, px (0 off). */
    private double closeFire;
    /** SHIELD-67: 0 off, 1 hold a band shot that cannot be cool in time, 2 cut it to the most that can. */
    private int bandFire;
    private Situation bandSit;
    /** SHIELD-60: the gaps, px, at which a close-yield opponent's drive is handed to the duel and taken back. */
    private double yieldNear = BREAK_RANGE, yieldBack = YIELD_BACK;
    /** SHIELD-54: the rounds left on wild hits that end the crossing shield for the battle (0 = never). */
    private int wildExit;
    /** SHIELD-54: the battle's rounds left on wild hits so far. */
    private int wildRounds;
    /** SHIELD-55: the late enemy shots that end the crossing shield for the battle (0 = never). */
    private int lateExit;
    /** SHIELD-55: a shot more than this many ticks after the gun was cool is a pause, not a late shot. */
    private static final int LATE_EXIT_WINDOW = 11;
    /** SHIELD-55: the battle's late enemy shots so far. */
    private int lateShots;
    /** shd.miss-exit: hits taken from a bullet our shield shot missed, and the count that leaves the battle. */
    private int missExit;
    private int missHits;
    /** SHIELD-65: the cap on a shield shot's power, 0 when off. */
    private double capPower;
    /** SHIELD-58: ticks before the enemy's gun is cool from which, with no plan, the gun waits on the line to the enemy (0: off). */
    private int preAim;
    /** SHIELD-59: attack shots only on the idle path (a config line sets it). */
    private boolean fireIdle;
    /** SHIELD-55: the last round the late-shot exit may act in. */
    private int lateBy = Integer.MAX_VALUE;
    private int enemyShotsThisRound;
    private boolean enemyFiredThisRound;

    /** SHIELD-17: the opening drive is for this opponent (the move switch, or the list's move entry). */
    private boolean opening;
    /** SHIELD-17: ticks of opening drive this round, for the round's record. */
    private int openingTicks;

    /** SHIELD-15: the opponent is in shield mode only on trial (unlisted, trial switch on). */
    private boolean onTrial;
    private int trialShots;
    private double trialDamage;
    private int trialLost;
    private int trialDown;
    private int trialHits;

    /**
     * A shield mode for one battle.
     *
     * @param list the opponents it applies to; null or empty for none
     * @param telemetry where its records go
     */
    public ShieldMode(ShieldList list, Telemetry telemetry) {
        this(list, telemetry, 0);
    }

    /**
     * A shield mode for one battle of a known length.
     *
     * @param list the opponents it applies to; null or empty for none
     * @param telemetry where its records go
     * @param rounds the battle's number of rounds, for SHIELD-6's budget; 0 when not known
     */
    public ShieldMode(ShieldList list, Telemetry telemetry, int rounds) {
        this(list, telemetry, rounds, ShieldDesign.SHIPPED);
    }

    /**
     * A shield mode for one battle of a known length, with a chosen design.
     *
     * @param list the opponents it applies to; null or empty for none
     * @param telemetry where its records go
     * @param rounds the battle's number of rounds, for SHIELD-6's budget; 0 when not known
     * @param design which of SHIELD-8 to SHIELD-12 it takes; null for {@link ShieldDesign#NONE}
     */
    public ShieldMode(ShieldList list, Telemetry telemetry, int rounds, ShieldDesign design) {
        this.list = list == null ? ShieldList.NONE : list;
        this.telemetry = telemetry;
        this.budget = new ShieldBudget(rounds);
        this.design = design == null ? ShieldDesign.NONE : design;
        this.bases = this.design.bases();
        this.predictors = 3 * bases;
        if (this.design.mode) {
            for (int b = 0; b < MAX_BASES; b++) {
                modal[b] = new ModalOffset(ShieldDesign.KEPT_ERRORS, EXACT);
                directionalModal[b] = new ModalOffset(ShieldDesign.KEPT_ERRORS, EXACT);
            }
        }
        newRound(0);
    }

    /**
     * The design this mode runs.
     *
     * @return its SHIELD-8 to SHIELD-12 switches
     */
    public ShieldDesign design() {
        return design;
    }

    /**
     * Forgets the round's waves, scans and counters; keeps the predictor scores, the budget
     * and the battle's verdict. The round is on again unless the battle's verdict is off.
     *
     * @param round the round number, from 0
     */
    public void newRound(int round) {
        this.round = round;
        scans = 0;
        waves.clear();
        overdue = null;
        ownBullets.clear();
        plan = null;
        // Every gun starts a round at heat 3.0.
        enemyNextFire = (long) Math.ceil(3.0 / coolingRate);
        lastEnemyShot = 0;
        lastShotUncertain = false;
        lateFire = 0;
        dodgeSide = 0;
        enemyMoved = false;
        roundOff = false;
        aimMissesThisRound = 0;
        aimBailed = false;
        opened = false;
        yielded = false;
        burst = 0;
        exitReason = "-";
        announced = false;
        now = 0;
        hitsThisRound = 0;
        unpredictedThisRound = 0;
        interceptsThisRound = 0;
        shieldShotsThisRound = 0;
        attackShotsThisRound = 0;
        enemyShotsThisRound = 0;
        enemyFiredThisRound = false;
        openingTicks = 0;
        crossSeen = 0;
        java.util.Arrays.fill(crossWild, false);
    }

    /**
     * SHIELD-42: whether the crossing shield plays against this battle's opponent.
     *
     * @return true for a shield-listed opponent whose config line sets {@code shd.cross=1}
     */
    public boolean cross() {
        return cross;
    }

    /**
     * SHIELD-5: whether the opponent is on the list. False before the first scan.
     *
     * @return whether shield mode applies to this battle's opponent
     */
    public boolean listed() {
        return listed;
    }

    /**
     * SHIELD-5, SHIELD-6: whether shield mode is on now: the opponent is listed, the battle's
     * budget has not run out and the round has not left it.
     *
     * @return whether the mode drives this tick
     */
    public boolean active() {
        return listed && !battleOff && !roundOff;
    }

    /**
     * SHIELD-6: whether the mode has been left for the rest of the battle.
     *
     * @return true after the budget ran out
     */
    public boolean battleOff() {
        return battleOff;
    }

    /**
     * The budget's state, for tests and records.
     *
     * @return the battle's SHIELD-6 budget
     */
    public ShieldBudget budget() {
        return budget;
    }

    /**
     * The shield bullets fired this round.
     *
     * @return the count
     */
    public int shieldShots() {
        return shieldShotsThisRound;
    }

    /**
     * The enemy bullets of this round that our bullets met.
     *
     * @return the count
     */
    public int intercepts() {
        return interceptsThisRound;
    }

    /**
     * SHIELD-18: a shipped aim starts its predictor {@link ShieldDesign#AIM_PRIOR} exact matches
     * ahead, with its offset as that base's learned offset, weighted as {@code AIM_PRIOR} bullets
     * (kept that many times under SHIELD-10's mode, counted that many times in the mean), so one
     * learned bullet does not replace it; an aim for a predictor this design does not have is
     * ignored.
     */
    private void seedAim(double[] aim) {
        if (aim == null) return;
        int k = (int) aim[0];
        if (k < 0 || k >= predictors) return;
        exactHits[k] += ShieldDesign.AIM_PRIOR;
        int b = k % bases;
        int type = k / bases;
        if (type == 0) return;
        ModalOffset m = type == 1 ? modal[b] : directionalModal[b];
        if (m != null) {
            for (int i = 0; i < ShieldDesign.AIM_PRIOR; i++) m.add(aim[1]);
        }
        if (type == 1) {
            offsets[b] = aim[1];
            seedWeight[b] = ShieldDesign.AIM_PRIOR;
        } else {
            directionalOffsets[b] = aim[1];
            directionalSeedWeight[b] = ShieldDesign.AIM_PRIOR;
        }
    }

    /** SHIELD-18: the offset predictor {@code k} adds to its base. */
    private double offsetOf(int k) {
        int b = k % bases;
        switch (k / bases) {
            case 0: return 0;
            case 1: return offsets[b];
            default: return directionalOffsets[b];
        }
    }

    /**
     * SHIELD-17: whether the opening drive applies to this battle's opponent.
     *
     * @return true when the opponent is shielded and the move switch or the list's move entry is on
     */
    public boolean opening() {
        return opening;
    }

    /** The predictor that has matched the most enemy bullets exactly. */
    int bestPredictor() {
        int best = 0;
        for (int i = 1; i < predictors; i++) {
            if (exactHits[i] > exactHits[best]) best = i;
        }
        return best;
    }

    /**
     * One scan of the enemy. The first of the battle asks the list (SHIELD-5).
     *
     * @param name the enemy's name as the engine lists it
     * @param time the tick
     * @param myX our x
     * @param myY our y
     * @param myHeading our body's heading, radians
     * @param myVelocity our velocity
     * @param enemyX the enemy's x
     * @param enemyY the enemy's y
     * @param enemyHeading the enemy's heading, radians
     * @param enemyVelocity the enemy's velocity
     */
    public void onScan(String name, long time, double myX, double myY, double myHeading,
                       double myVelocity, double enemyX, double enemyY, double enemyHeading,
                       double enemyVelocity) {
        if (decidedFor == null || !decidedFor.equals(name)) {
            decidedFor = name;
            boolean onList = list.matches(name);
            onTrial = design.trial && !onList;
            listed = onList || onTrial;
            opening = listed && (design.move || list.moves(name));
            // CONF-2: a config line's shd.stay stands over the exit lines.
            stayDamage = list.configFor(name).get(Knob.SHD_STAY, list.stayDamage(name, ShieldDesign.STAY_DAMAGE));
            still = design.still || list.still(name);
            tiny = list.tiny(name);
            tinyHits = 0;
            floor = list.floor(name);
            closeBreak = list.closeBreak(name);
            closeYield = list.closeYield(name);
            fire = onList && list.shieldFire(name); // like a bail line, never on an opponent on trial
            roundBail = onList && list.roundBail(name); // a bail line acts only on a shield-listed opponent, never on one on trial
            double st = onList ? list.shieldStepFor(name) : Double.NaN; // SHIELD-38, shield-listed opponents only
            step = Double.isNaN(st) ? WIGGLE : st;
            // CONF-2: a config line's shd.floor, shd.step and shd.bail-hits stand over the lists.
            OpponentConfig cfg = list.configFor(name);
            // SHIELD-60: a config line's yield range stands over SHIELD-35's 150 / 250 px.
            yieldNear = cfg.get(Knob.SHD_YIELD_NEAR, BREAK_RANGE);
            yieldBack = Math.max(yieldNear, cfg.get(Knob.SHD_YIELD_BACK, YIELD_BACK));
            floorPower = cfg.get(Knob.SHD_FLOOR, FLOOR_POWER);
            if (cfg.has(Knob.SHD_FLOOR)) floor = true;
            step = cfg.get(Knob.SHD_STEP, step);
            if (cfg.has(Knob.SHD_OPEN) && onList) opening = cfg.on(Knob.SHD_OPEN, false);
            bailHits = (int) cfg.get(Knob.SHD_BAIL_HITS, MAX_UNPREDICTED_HITS);
            if (cfg.has(Knob.SHD_BAIL_HITS) && onList) roundBail = true;
            // SHIELD-42: the crossing shield, for a shield-listed opponent only; its own battle exit and wild-hit count.
            cross = onList && cfg.on(Knob.SHD_CROSS, false);
            crossEarly = false;
            if (cross) {
                stayDamage = cfg.get(Knob.SHD_STAY, CROSS_STAY_DAMAGE);
                crossWildHits = (int) cfg.get(Knob.SHD_BAIL_HITS, CROSS_WILD_HITS);
                crossEarly = cfg.on(Knob.SHD_CROSS_EARLY, false);
                int pick = (int) cfg.get(Knob.SHD_CROSS_PICK, 0);
                if (pick > 0) crossAim.prior(pick - 1);
            }
            crossv = onList && !cross && cfg.get(Knob.SHD_CROSSV, 0) > 0;
            aimBail = onList && !cross && !crossv ? (int) cfg.get(Knob.SHD_AIM_BAIL, 0) : 0;
            skipFire = onList && cfg.on(Knob.SHD_SKIP_FIRE, false); // never on an opponent on trial
            lateAim = onList && cfg.on(Knob.SHD_LATE_AIM, false);
            idleAimOff = onList ? cfg.on(Knob.SHD_IDLE_AIM, IDLE_AIM_OFF) : IDLE_AIM_OFF;
            lateDodge = onList ? (int) cfg.get(Knob.SHD_LATE_DODGE, 0) : 0;
            edgeMargin = onList && cfg.has(Knob.SHD_EDGE) ? cfg.get(Knob.SHD_EDGE, 0) : Double.NaN; // SHIELD-52
            edgeNow = false;
            closeFire = onList ? cfg.get(Knob.SHD_CLOSE_FIRE, 0) : 0;
            bandFire = cross ? (int) cfg.get(Knob.SHD_BAND_FIRE, 0) : 0;
            wildExit = cross ? (int) cfg.get(Knob.SHD_WILD_EXIT, 0) : 0;
            wildRounds = 0;
            lateExit = cross ? (int) cfg.get(Knob.SHD_LATE_EXIT, 0) : 0;
            lateShots = 0;
            missExit = onList ? (int) cfg.get(Knob.SHD_MISS_EXIT, 0) : 0;
            missHits = 0;
            capPower = onList ? cfg.get(Knob.SHD_CAP, 0) : 0; // SHIELD-65
            fireLate = onList ? cfg.get(Knob.SHD_FIRE_LATE, FIRE_LATE_DEFAULT) : 0; // never on an opponent on trial
            fireLateShots = 0;
            fireLateCount = 0;
            fireByLate = false;
            heavyFirst = onList && cfg.on(Knob.SHD_HEAVY_FIRST, false);
            preAim = onList ? (int) cfg.get(Knob.SHD_PRE_AIM, 0) : 0;
            fireIdle = onList && cfg.get(Knob.SHD_FIRE_IDLE, 0) > 0;
            lateBy = cfg.has(Knob.SHD_LATE_BY) ? (int) cfg.get(Knob.SHD_LATE_BY, 0) : Integer.MAX_VALUE;
            if (crossv && !cfg.has(Knob.SHD_STAY)) stayDamage = CROSSV_STAY;
            if (listed) seedAim(list.aimFor(name));
        }
        if (!listed) return;
        now = time;
        double lateral = myVelocity
            * Math.sin(myHeading - ShieldGeometry.bearing(enemyX, enemyY, myX, myY));
        if (Math.abs(lateral) > 1e-6) lateralDirection = Math.signum(lateral);
        int i = scans % HISTORY;
        scanTime[i] = time;
        double[] s = scan[i];
        s[0] = myX;
        s[1] = myY;
        s[2] = enemyX;
        s[3] = enemyY;
        s[4] = enemyHeading;
        s[5] = enemyVelocity;
        s[6] = lateralDirection;
        scans++;
        if (enemyVelocity != 0) enemyMoved = true;
        if (active() && !announced) {
            announced = true;
            telemetry.emit("SH," + round + "," + time + ",on");
        }
    }

    /**
     * SHIELD-48 (shd.skip-fire): our and the enemy's spots at {@code time}, straight between the scans either side
     * of it (heading, velocity and side from the earlier one), or null when no scan lies on both sides.
     */
    double[] stateAt(long time) {
        int a = scanSlotAtOrBefore(time);
        if (a < 0) return null;
        if (scanTime[a] == time) return scan[a].clone();
        int b = -1;
        for (int n = 0; n < Math.min(scans, HISTORY); n++) {
            int i = (scans - 1 - n) % HISTORY;
            if (scanTime[i] > time && (b < 0 || scanTime[i] < scanTime[b])) b = i;
        }
        if (b < 0) return null;
        double w = (double) (time - scanTime[a]) / (scanTime[b] - scanTime[a]);
        double[] out = scan[a].clone();
        for (int k = 0; k < 4; k++) out[k] = scan[a][k] + (scan[b][k] - scan[a][k]) * w;
        return out;
    }

    /** The slot of the latest scan taken at or before {@code time}, or -1 when there is none. */
    private int scanSlotAtOrBefore(long time) {
        int best = -1;
        for (int n = 0; n < Math.min(scans, HISTORY); n++) {
            int i = (scans - 1 - n) % HISTORY;
            if (scanTime[i] <= time && (best < 0 || scanTime[i] > scanTime[best])) best = i;
        }
        return best;
    }

    /**
     * The enemy fired a bullet whose power is not sure (a wall hit inferred on the same scan
     * interval): no wave is built from it, but the enemy is not silent (SHIELD-11).
     */
    /** SHIELD-41: switches the hit-count rule on, for the tests. */
    void tinyAuto(boolean on) {
        tinyAuto = on;
    }

    /** SHIELD-33: whether the duel should pass this opponent's sub-0.1 drops as shots. */
    public boolean tiny() {
        return listed && (tiny || tinyAuto && !onTrial && tinyHits >= TINY_AUTO_HITS);
    }

    /** SHIELD-40: whether shield mode keeps its attack shots (the hold lifted) against this opponent. */
    public boolean fire() {
        return listed && (fire || fireByLate);
    }

    public void onEnemyFired() {
        if (!listed) return;
        enemyFiredThisRound = true;
        if (onTrial) trialShots++;
    }

    /**
     * An enemy bullet of {@code power} fired in the enemy's tick {@code fireTime}, from where
     * it stood at that tick. Its heading is predicted four ways, all head-on at where we
     * stood on the tick before: from where the enemy stood then (0), from its firing point
     * (1), from where its velocity was taking it (2), and at where we stood on the firing
     * tick (3).
     *
     * @param fireTime the tick the bullet left
     * @param power the bullet's power
     */
    public void onEnemyShot(long fireTime, double power) {
        onEnemyShot(fireTime, power, false);
    }

    /**
     * As {@link #onEnemyShot(long, double)}; {@code uncertain} marks a power that is the
     * ledger's best guess (SHIELD-14), so the wave matches a hit or interception by distance
     * and time and not by power.
     *
     * @param fireTime the tick the bullet left
     * @param power the bullet's power, or the ledger's guess
     * @param uncertain whether the power is a guess
     */
    public void onEnemyShot(long fireTime, double power, boolean uncertain) {
        if (!listed) return;
        // SHIELD-61: how many ticks after its gun was cool the shot came; a robot that skipped turns fires the aim
        // it worked out that many ticks earlier.
        long late = lastShotUncertain ? 0 : fireTime - enemyNextFire;
        lastShotUncertain = uncertain;
        // SHIELD-49: a shot two or more ticks after the enemy's gun was cool.
        if (lastEnemyShot > 0 && fireTime > enemyNextFire + 1) {
            lateFire = fireTime;
            // SHIELD-55: late shots mean the enemy skips turns (a slow host); its off-centre shots then beat the shield.
            if (lateExit > 0 && fireTime - enemyNextFire <= LATE_EXIT_WINDOW && ++lateShots >= lateExit && !battleOff && round <= lateBy) {
                leaveBattle(fireTime, "late");
            }
        }
        // SHIELD-56: an enemy whose shots come late often enough is fired at from the shield.
        if (fireLate > 0) {
            if (lastEnemyShot > 0) {
                fireLateShots++;
                if (fireTime >= enemyNextFire + FIRE_LATE_TICKS) fireLateCount++;
            }
            fireByLate = fireLateShots >= FIRE_LATE_MIN_SHOTS && fireLateCount * 100.0 >= fireLate * fireLateShots;
        }
        lastEnemyShot = fireTime;
        enemyFiredThisRound = true;
        if (onTrial) trialShots++;
        lastEnemyPower = power;
        enemyNextFire = fireTime + (long) Math.ceil((1 + power / 5) / coolingRate - 1e-9);
        if (!active()) return;
        // The scans of the firing tick and the tick before it are what the predictors want. A
        // scan the radar missed (a skipped turn, a gap in the lock) must not lose the shot: the
        // latest scan at or before the firing tick stands in for the first, projected along the
        // enemy's own velocity to the firing tick, and the latest one before that for the second.
        int atSlot = scanSlotAtOrBefore(fireTime);
        if (atSlot < 0) return;
        int beforeSlot = scanSlotAtOrBefore(scanTime[atSlot] - 1);
        if (beforeSlot < 0) return;
        double[] at = scan[atSlot].clone();
        double[] before = scan[beforeSlot];
        long gap = fireTime - scanTime[atSlot];
        if (skipFire && (gap > 0 || scanTime[beforeSlot] != fireTime - 1)) {
            // SHIELD-48 (shd.skip-fire): across missed scans, both spots come from the scans either side of the tick.
            double[] a2 = stateAt(fireTime);
            double[] b2 = stateAt(fireTime - 1);
            if (a2 != null && b2 != null) {
                at = a2;
                before = b2;
                gap = 0;
            }
        }
        if (lateAim && !uncertain && late >= 1 && late <= LATE_AIM_MAX) {
            int staleSlot = scanSlotAtOrBefore(fireTime - 1 - late);
            if (staleSlot >= 0 && scanTime[staleSlot] == fireTime - 1 - late) before = scan[staleSlot];
        }
        if (gap > 0) {
            at[2] += Math.sin(at[4]) * at[5] * gap;
            at[3] += Math.cos(at[4]) * at[5] * gap;
        }
        EnemyWave w = new EnemyWave();
        w.time = fireTime;
        w.ox = at[2];
        w.oy = at[3];
        w.power = power;
        w.uncertain = uncertain;
        w.speed = 20 - 3 * power;
        w.headings[0] = ShieldGeometry.bearing(before[2], before[3], before[0], before[1]);
        w.headings[1] = ShieldGeometry.bearing(at[2], at[3], before[0], before[1]);
        double projX = before[2] + Math.sin(before[4]) * before[5];
        double projY = before[3] + Math.cos(before[4]) * before[5];
        w.headings[2] = ShieldGeometry.bearing(projX, projY, before[0], before[1]);
        w.headings[3] = ShieldGeometry.bearing(at[2], at[3], at[0], at[1]);
        // SHIELD-12: the firing-point base turned by the enemy's body turn on the firing tick;
        // SHIELD-16: Saguaro's, the base from the tick before turned the same way.
        w.headings[4] = Angles.normalAbsoluteAngle(w.headings[design.prior ? 0 : 1]
            + Angles.normalRelativeAngle(at[4] - before[4]));
        // SHIELD-42: all head-on at where we stood on the tick before: from the enemy's spot that tick,
        // the same turned by its body turn on the firing tick, from its firing point, and from where
        // its velocity was taking it.
        w.guesses[0] = w.headings[0];
        w.guesses[1] = Angles.normalAbsoluteAngle(w.headings[0] + Angles.normalRelativeAngle(at[4] - before[4]));
        w.guesses[2] = w.headings[1];
        w.guesses[3] = w.headings[2];
        w.crossv[CrossShield.PREV] = w.headings[0];
        w.crossv[CrossShield.PREV_TURN] = w.headings[0] + Angles.normalRelativeAngle(at[4] - before[4]);
        w.crossv[CrossShield.FIRE] = w.headings[1];
        w.crossv[CrossShield.PROJ] = w.headings[2];
        w.direction = before[6];
        w.ordinal = enemyShotsThisRound++;
        if (waves.size() >= MAX_WAVES) waves.remove(0);
        waves.add(w);
    }

    /**
     * An enemy bullet hit us: its damage goes to SHIELD-6's budget, and its heading scores
     * the predictors.
     *
     * @param time the tick
     * @param power the bullet's power
     * @param x where it hit, x
     * @param y where it hit, y
     * @param heading the bullet's heading, radians
     */
    public void onHitByBullet(long time, double power, double x, double y, double heading) {
        if (!listed) return;
        // SHIELD-41: tiny shots that get through switch the tiny-shot waves on, for an opponent no line names too.
        if (power < TINY_POWER) tinyHits++;
        now = time;
        boolean wasActive = active();
        EnemyWave w = findWave(time, power, x, y);
        boolean predicted = false;
        // SHIELD-42: how far the bullet flew from the heading the shot was planned against, before it teaches anything.
        double aimError = w == null ? Double.POSITIVE_INFINITY
            : Math.abs(Angles.normalRelativeAngle(heading - (cross && !Double.isNaN(w.planned) ? w.planned : aimHeading(w))));
        boolean wild = false;
        if (w != null) {
            w.resolved = true;
            wild = crossv && power >= CROSSV_BURST_POWER
                && Math.abs(Angles.normalRelativeAngle(heading - aimed(w))) > CROSSV_BURST_ERROR;
            predicted = learn(w, heading);
        }
        telemetry.emit(String.format(Locale.ROOT, "SB,%d,%d,%s,%d,%d,%.2f", round, time,
            hitClass(wasActive, w), w == null ? -1 : w.ordinal, predicted ? 1 : 0, power));
        // SHIELD-27: a hit taken while the break-off has the drive is the duel's, not the shield's.
        if (closeBreak && !opened && time <= BREAK_TICKS) return;
        // SHIELD-35: so is a hit taken while the drive is yielded.
        if (yielded) return;
        // SHIELD-45: so is a hit taken after off-aim hits handed the round to the duel.
        if (aimBailed && !wasActive) return;
        // SHIELD-43: only hits taken while shielding count towards its battle exit.
        if (crossv && !wasActive) return;
        budget.damageTaken(power);
        if (cross) {
            crossHit(time, power, predicted, aimError);
            return;
        }
        if (onTrial && !battleOff) {
            trialDamage += Rules.getBulletDamage(power);
            trialHits++;
            if (trialFailed(time)) return;
        }
        if (!battleOff && !crossv && budget.exceeded()) {
            leaveBattle(time, "budget");
            return;
        }
        if (!battleOff && design.stay && budget.taken() > stayDamage) {
            leaveBattle(time, "damage");
            return;
        }
        if (missExit > 0 && !battleOff && wasActive && w != null && w.shieldFired && ++missHits >= missExit) {
            leaveBattle(time, "miss");
            return;
        }
        if (!active()) return;
        // SHIELD-45: hits off the shot's planned heading among the round's first bullets mean the enemy aims off
        // centre this round, which one shot cannot cover: the duel has the rest of the round.
        if (aimBail > 0 && w != null && w.shieldFired && !Double.isNaN(w.planned) && w.ordinal < AIM_BAIL_WINDOW
                && Math.abs(Angles.normalRelativeAngle(heading - w.planned)) > AIM_BAIL_ERROR
                && ++aimMissesThisRound >= aimBail) {
            aimBailed = true;
            hitsThisRound++;
            if (!predicted) unpredictedThisRound++;
            leaveRound(time, "aim");
            return;
        }
        if (crossv) {
            // SHIELD-43: a run of strong hits the aim did not hold hands the round to the duel.
            burst = (burst << 1 | (wild ? 1 : 0)) & 63;
            if (Integer.bitCount(burst) >= CROSSV_BURST_HITS) {
                hitsThisRound++;
                if (!predicted) unpredictedThisRound++;
                leaveRound(time, "burst");
                return;
            }
        }
        // SHIELD-11: no exit inside the round, unless SHIELD-36 names the opponent: then its
        // unpredicted hits hand the rest of the round to the duel, and the next round shields again.
        if (design.stay) {
            hitsThisRound++;
            if (!predicted) unpredictedThisRound++;
            if (roundBail && unpredictedThisRound >= bailHits) leaveRound(time, "unpredicted");
            return;
        }
        hitsThisRound++;
        if (!predicted) unpredictedThisRound++;
        if (unpredictedThisRound >= bailHits) {
            leaveRound(time, "unpredicted");
        } else if (hitsThisRound >= MIN_HITS_TO_JUDGE && hitsThisRound > interceptsThisRound) {
            leaveRound(time, "outhit");
        }
    }

    /**
     * SHIELD-42: a hit while the crossing shield plays. Only a hit taken while shielding counts.
     * The battle is left once such hits have done more than the stay damage, never on SHIELD-6's
     * budget; the round is left once {@link #crossWildHits} of the last {@link #CROSS_RECENT}
     * enemy bullets were wild hits, and the next round shields again.
     */
    private void crossHit(long time, double power, boolean predicted, double aimError) {
        if (!active()) return;
        hitsThisRound++;
        if (!predicted) unpredictedThisRound++;
        crossTaken += Rules.getBulletDamage(power);
        if (crossTaken > stayDamage) {
            leaveBattle(time, "damage");
            return;
        }
        crossBullet(power >= CROSS_WILD_POWER && aimError > CROSS_WILD_ERROR);
        int wild = 0;
        for (int i = 0; i < Math.min(crossSeen, CROSS_RECENT); i++) if (crossWild[i]) wild++;
        if (wild >= crossWildHits) {
            leaveRound(time, "wild");
            // SHIELD-54: wild hits round after round mean the enemy's shots come late and off-centre; fight instead.
            if (wildExit > 0 && ++wildRounds >= wildExit) leaveBattle(time, "wilds");
        }
    }

    /** SHIELD-42: one more of the round's enemy bullets has ended, as a wild hit or not. */
    private void crossBullet(boolean wild) {
        crossWild[crossSeen++ % CROSS_RECENT] = wild;
    }

    /** SHIELD-42: the heading a wave's bullet is planned against: the trusted guess, or the best predictor's. */
    private double aimHeading(EnemyWave w) {
        return cross ? crossAim.heading(w.guesses) : predicted(w, bestPredictor());
    }

    /** Why a bullet that hit us got through, for its {@code SB} record. */
    private static String hitClass(boolean wasActive, EnemyWave w) {
        if (!wasActive) return "off";
        if (w == null) return "nowave";
        if (w.shieldFired) return "missed";
        return w.ordinal == 0 ? "first" : "unshielded";
    }

    /**
     * The true heading of one of the enemy's bullets scores the predictors that were exact
     * for it and teaches the offsets.
     *
     * @return whether any predictor was exact
     */
    private boolean learn(EnemyWave w, double heading) {
        boolean predicted = false;
        boolean held = crossv && Math.abs(Angles.normalRelativeAngle(heading - aimed(w))) < EXACT;
        if (crossv) crossvAim.learn(w.crossv, heading);
        for (int i = 0; i < predictors; i++) {
            if (Math.abs(Angles.normalRelativeAngle(heading - predicted(w, i))) < EXACT) {
                exactHits[i]++;
                predicted = true;
            }
        }
        for (int b = 0; b < bases; b++) {
            double err = Angles.normalRelativeAngle(heading - w.headings[b]);
            if (design.mode) {
                // SHIELD-10: the error that recurs most often, not the mean.
                offsets[b] = modal[b].add(err);
                directionalOffsets[b] = directionalModal[b].add(err * w.direction);
            } else {
                int n = offsetSamples + seedWeight[b];
                int dn = offsetSamples + directionalSeedWeight[b];
                offsets[b] = (offsets[b] * n + err) / (n + 1);
                directionalOffsets[b] = (directionalOffsets[b] * dn + err * w.direction) / (dn + 1);
            }
        }
        offsetSamples++;
        if (cross) crossAim.add(w.guesses, heading);
        return crossv ? held : predicted;
    }

    /** The heading the mode expects of wave {@code w}: the best predictor's, or SHIELD-43's aim picker's. */
    private double aimed(EnemyWave w) {
        return crossv ? crossvAim.predict(w.crossv) : aimHeading(w);
    }

    /** SHIELD-5, SHIELD-6: predictor {@code i}'s heading for wave {@code w}. */
    private double predicted(EnemyWave w, int i) {
        int b = i % bases;
        switch (i / bases) {
            case 0: return w.headings[b];
            case 1: return w.headings[b] + offsets[b];
            default: return w.headings[b] + w.direction * directionalOffsets[b];
        }
    }

    /**
     * One of our bullets met an enemy bullet.
     *
     * @param time the tick
     * @param enemyPower the enemy bullet's power
     * @param x where they met, x
     * @param y where they met, y
     */
    public void onIntercepted(long time, double enemyPower, double x, double y) {
        onIntercepted(time, enemyPower, x, y, Double.NaN);
    }

    /**
     * One of our bullets met an enemy bullet whose heading is known. With SHIELD-9 on, that
     * heading teaches the predictors as a hit's does.
     *
     * @param time the tick
     * @param enemyPower the enemy bullet's power
     * @param x where they met, x
     * @param y where they met, y
     * @param enemyHeading the enemy bullet's heading, radians, or NaN when unknown
     */
    public void onIntercepted(long time, double enemyPower, double x, double y, double enemyHeading) {
        if (!listed) return;
        now = time;
        EnemyWave w = findWave(time, enemyPower, x, y);
        if (w != null) {
            w.resolved = true;
            if (design.learn && !Double.isNaN(enemyHeading)) learn(w, enemyHeading);
        }
        if (active()) interceptsThisRound++;
        if (cross && active()) crossBullet(false);
        if (crossv) burst = (burst << 1) & 63;
        if (onTrial && !battleOff) {
            trialDown++;
            trialFailed(time);
        }
    }

    /**
     * One of our bullets hit the enemy: the damage is ours in SHIELD-6's budget.
     *
     * @param power our bullet's power
     */
    public void onOurBulletHit(double power) {
        if (listed) budget.damageDealt(power);
    }

    /** The enemy drove into us, or we into it: a rammer is no target for a shield. */
    public void onRammed() {
        // SHIELD-15: a rammer ends the trial; the shield is no defence against a body.
        if (onTrial && !battleOff) {
            leaveBattle(now, "trial-rammed");
            return;
        }
        if (active() && !design.stay) leaveRound(now, "rammed");
    }

    /**
     * A round ended: the round's record is written and the budget is checked. The result of
     * the round plays no part: the budget counts damage, not wins (SHIELD-6).
     *
     * @param tick the tick the round ended on
     */
    public void onRoundEnded(long tick) {
        onRoundEnded(tick, true);
    }

    /**
     * A round ended, with its result: as {@link #onRoundEnded(long)}, and a round lost in shield
     * mode counts against SHIELD-15's trial.
     *
     * @param tick the tick the round ended on
     * @param won whether Hadur won it
     */
    public void onRoundEnded(long tick, boolean won) {
        if (!listed) return;
        if (onTrial && !battleOff && !won && !roundOff) {
            trialLost++;
            trialFailed(tick);
        }
        telemetry.emit(String.format(Locale.ROOT, "SR,%d,%d,%d,%d,%d,%d,%d,%.1f,%.1f,%s",
            round, tick, shieldShotsThisRound, interceptsThisRound, hitsThisRound,
            unpredictedThisRound, attackShotsThisRound, budget.taken(), budget.allowed(),
            battleOff ? battleExit : exitReason));
        if (design.rec) {
            // SHIELD-18: what a shipped aim is built from.
            int k = bestPredictor();
            telemetry.emit(String.format(Locale.ROOT, "SP,%d,%d,%d,%d,%.9f,%d,%d,%d",
                round, tick, bases, k, offsetOf(k), exactHits[k], offsetSamples, openingTicks));
        }
        if (!battleOff && !cross && !crossv && budget.exceeded()) leaveBattle(tick, "budget");
    }

    /**
     * Whether a bullet of ours that has just hit, missed or met a bullet is one this mode shot
     * at an enemy bullet, and so no evidence about the enemy's aim (not SHIELD-1's detector's,
     * not the hit rate's). A bullet is told by its power and its heading, the gun's heading on
     * the tick it left, which the engine's event carries; an attack bullet of the same power
     * left along another heading and is not taken for it. With no heading (NaN, from an older
     * transcript) the oldest shield bullet of that power is taken. The shield bullet found is
     * taken off the list.
     *
     * @param power the bullet's power
     * @param heading the bullet's absolute heading, radians, or NaN when unknown
     * @return whether it was a shield bullet
     */
    public boolean ownBulletResolved(double power, double heading) {
        for (int i = 0; i < ownBullets.size(); i++) {
            double[] b = ownBullets.get(i);
            if (Math.abs(b[0] - power) >= 1e-6) continue;
            if (!Double.isNaN(heading)
                    && Math.abs(Angles.normalRelativeAngle(b[1] - heading)) >= 1e-6) continue;
            ownBullets.remove(i);
            return true;
        }
        return false;
    }

    /** SHIELD-15: whether the opponent is in shield mode on trial, not from the list. */
    public boolean onTrial() {
        return onTrial;
    }

    /** SHIELD-15: leaves the mode for the battle once the trial has failed; whether it has. */
    private boolean trialFailed(long time) {
        if (!ShieldDesign.trialFails(trialDamage, trialShots, trialLost, trialDown, trialHits)) {
            return false;
        }
        leaveBattle(time, "trial");
        return true;
    }

    /** SHIELD-6, SHIELD-11: off for the rest of the battle. */
    private void leaveBattle(long time, String reason) {
        battleOff = true;
        plan = null;
        battleExit = reason;
        telemetry.emit("SH," + round + "," + time + ",off," + reason);
    }

    private void leaveRound(long time, String reason) {
        roundOff = true;
        plan = null;
        exitReason = reason;
        telemetry.emit("SH," + round + "," + time + ",exit," + reason);
    }

    private EnemyWave findWave(long time, double power, double x, double y) {
        EnemyWave best = null;
        double bestErr = Double.POSITIVE_INFINITY;
        for (EnemyWave w : waves) {
            if (w.resolved) continue;
            double speed = w.speed;
            if (w.uncertain) {
                // SHIELD-14: the wave's power is a guess; judge it by the hit's own speed.
                speed = 20 - 3 * power;
            } else if (Math.abs(w.power - power) > 0.001) {
                continue;
            }
            double err = Math.abs(Math.hypot(x - w.ox, y - w.oy) - speed * (time - w.time));
            if (err < bestErr) {
                bestErr = err;
                best = w;
            }
        }
        if (best == null) return null;
        double tolerance = 1.5 * (best.uncertain ? 20 - 3 * power : best.speed);
        return bestErr <= tolerance ? best : null;
    }

    /**
     * One tick of shield mode. Returns null when the tick's own check has just ended the
     * mode for the round ({@code close} or {@code quiet}); the duel then plays the tick as it
     * would without shield mode.
     *
     * @param s the tick's view
     * @return what to do, or null if the mode has been left
     */
    public Command tick(Situation s) {
        now = s.time;
        coolingRate = s.coolingRate;
        if (breaking(s)) return null;
        // SHIELD-11: no exit inside the round; an enemy that has not fired by tick 300 ends
        // the mode for the battle. Checked before a SHIELD-35 yield so a yield never defers it.
        if (cross) {
            // SHIELD-42: the round's exits; the battle is never left for a silent enemy.
            if (s.energy < CROSS_SPENT) {
                leaveRound(s.time, "spent");
                return null;
            }
            if (s.time - lastEnemyShot >= CROSS_QUIET_TICKS && s.enemyEnergy >= s.energy) {
                leaveRound(s.time, "quiet");
                return null;
            }
        } else if (crossv) {
            // SHIELD-43: a quiet enemy that is not behind on energy, or our own energy gone, ends the round's shield.
            if (s.time - Math.max(lastEnemyShot, 30) > CROSSV_STALL && s.enemyEnergy >= s.energy) {
                leaveRound(s.time, "stall");
                return null;
            }
            if (s.energy < 0.3) {
                leaveRound(s.time, "energy");
                return null;
            }
        } else if (design.stay && !enemyFiredThisRound && s.time >= ShieldDesign.SILENT_TICKS) {
            leaveBattle(s.time, "silent");
            return null;
        }
        if (yielding(s)) {
            bandSit = s;
            return null;
        }
        if (lateDodge > 0) {
            Command d = lateDodge(s);
            if (d != null) return d;
        }
        if (!design.stay) {
            if (Math.hypot(s.enemyX - s.x, s.enemyY - s.y) < CLOSE_RANGE) {
                leaveRound(s.time, "close");
                return null;
            }
            if (s.time - lastEnemyShot >= QUIET_TICKS) {
                leaveRound(s.time, "quiet");
                return null;
            }
        }
        prune(s);
        if (opening && !enemyFiredThisRound && plan == null && waves.isEmpty()
                && s.time < enemyNextFire - ShieldDesign.MOVE_STOP_TICKS
                && !Double.isNaN(s.fieldWidth) && !Double.isNaN(s.fieldHeight)) {
            // SHIELD-17: Saguaro's moving shield, the opening drive while the enemy's gun cools.
            openingTicks++;
            return openingDrive(s);
        }
        double back = 0;

        if (plan != null && s.time == plan.fireTime) {
            Plan p = plan;
            plan = null;
            p.wave.shieldTried = true;
            if (canFire(p, s)) {
                shieldShotsThisRound++;
                p.wave.shieldFired = true;
                // SHIELD-45: judged against the heading the shot was planned for, not a later prediction.
                if (aimBail > 0) p.wave.planned = Double.isNaN(p.heading) ? aimHeading(p.wave) : p.heading;
                if (ownBullets.size() >= MAX_OWN_BULLETS) ownBullets.remove(0);
                ownBullets.add(new double[] {p.power, s.gunHeading});
                wiggleSide = -wiggleSide;
                return new Command(0, -p.wiggle,
                    Angles.normalRelativeAngle(s.attackAngle - s.gunHeading), p.power, false);
            }
            // No shot: still step back to where the enemy is aiming.
            back = -p.wiggle;
            // SHIELD-42: a crossing that failed on its tick is planned again while there is time.
            if (cross) p.wave.shieldTried = false;
        } else if (plan != null && s.time > plan.fireTime) {
            // SHIELD-48 (shd.skip-fire): a plan whose fire tick was skipped is planned again while there is time.
            if (!skipFire) plan.wave.shieldTried = true;
            else overdue = plan.wave;
            plan = null;
        }

        EnemyWave threat = nextThreat(s);
        if (threat != null && heavyFirst && !cross && !crossv) {
            // SHIELD-57: the earliest crossing bullet holds the plan only while no heavier one behind it
            // can be met; a light bullet with no plan no longer leaves the heavy one unmet.
            plan = null;
            for (EnemyWave t : threatsHeaviestFirst(s)) {
                plan = buildPlan(t, s);
                if (plan != null) break;
            }
        } else if (threat != null) plan = buildPlan(threat, s);
        if (plan == null && threat != null && threat == overdue) {
            // SHIELD-48: a skipped shot that can no longer be planned gives way to the next threat.
            threat.shieldTried = true;
            overdue = null;
            threat = nextThreat(s);
            if (threat != null) plan = buildPlan(threat, s);
        }
        if (plan != null) {
            double gunTurn = Angles.normalRelativeAngle(plan.angle - s.gunHeading);
            if (s.time == plan.fireTime - 1) {
                // Commit: step aside and point the gun; no body turn, so the step is exact.
                return new Command(0, plan.wiggle, gunTurn, 0, false);
            }
            return new Command(towardParallel(s), back, gunTurn, 0, false);
        }

        double gunTurn = Angles.normalRelativeAngle(s.attackAngle - s.gunHeading);
        double power = attackPower(s);
        // SHIELD-58: an enemy shot is due and no plan holds the gun: wait on the line to the enemy, so a close
        // shot can be met the tick after it leaves instead of after a turn of more than a tick's reach.
        if (preAim > 0 && s.time >= enemyNextFire - preAim && s.enemyEnergy > 0) {
            double line = ShieldGeometry.bearing(s.x, s.y, s.enemyX, s.enemyY);
            return new Command(towardParallel(s), back, Angles.normalRelativeAngle(line - s.gunHeading), 0, false);
        }
        if (power > 0) {
            attackShotsThisRound++;
            return new Command(towardParallel(s), back, gunTurn, power, true);
        }
        return new Command(towardParallel(s), back, gunTurn, 0, false);
    }

    /**
     * SHIELD-27: whether the break-off keeps the drive this tick: against an enemy on the
     * per-opponent list, a round that starts inside {@link #BREAK_RANGE} px, until the gap first
     * opens past it or {@link #BREAK_TICKS} pass. At point blank no interception flies in time.
     */
    private boolean breaking(Situation s) {
        if (!closeBreak || opened) return false;
        if (s.time <= BREAK_TICKS && Math.hypot(s.enemyX - s.x, s.enemyY - s.y) < BREAK_RANGE) return true;
        opened = true;
        return false;
    }

    /**
     * SHIELD-35: whether the drive is yielded to the duel this tick: against an enemy on the
     * per-opponent list, from the tick the gap falls under {@link #BREAK_RANGE} px until it
     * passes {@link #YIELD_BACK} px. At that range no interception flies in time.
     */
    private boolean yielding(Situation s) {
        if (!closeYield && !cross && !crossv) return yielded = false;
        double gap = Math.hypot(s.enemyX - s.x, s.enemyY - s.y);
        // SHIELD-42, SHIELD-43: the crossing shields hand over later and take the drive back sooner.
        boolean second = crossv && !closeYield;
        if (gap < (cross ? CROSS_NEAR : second ? CROSSV_NEAR : yieldNear)) yielded = true;
        else if (gap > (cross ? CROSS_BACK : second ? CROSSV_NEAR_BACK : yieldBack)) yielded = false;
        return yielded;
    }

    private boolean canFire(Plan p, Situation s) {
        if (!s.mayFire || s.gunHeat > 0 || s.energy <= p.power) return false;
        if (cross) {
            // SHIELD-42: fire only when the bullet, from here at this gun heading, truly crosses.
            long last = lastTurn(p.wave.ox, p.wave.oy, p.wave.time, p.wave.speed, s.x, s.y);
            return CrossShot.crosses(flight(p.wave), s.x, s.y, s.time, s.gunHeading, p.power, last);
        }
        if (Math.hypot(s.x - p.x, s.y - p.y) < 1e-6) {
            return Math.abs(Angles.normalRelativeAngle(s.gunHeading - p.angle)) <= p.width / 2;
        }
        // We are not quite where the plan put us: check the gun against the shadow from here.
        edgeNow = p.edge;
        edgeHeading = aimed(p.wave);
        ShieldGeometry.Shadow shadow = shadow(p.wave, s.x, s.y, s.time, p.power);
        edgeNow = false;
        return shadow != null
            && Math.abs(Angles.normalRelativeAngle(s.gunHeading - shadow.fireAngle)) <= shadow.width / 2;
    }

    private void prune(Situation s) {
        for (int i = waves.size() - 1; i >= 0; i--) {
            EnemyWave w = waves.get(i);
            if (w.speed * (s.time - w.time)
                    <= Math.hypot(s.x - w.ox, s.y - w.oy) + ShieldGeometry.BODY_HALF_DIAGONAL + 2 * w.speed) continue;
            // SHIELD-42: a bullet that passed us without a hit or a meeting is one of the round's last bullets too.
            if (cross && !w.resolved && active()) crossBullet(false);
            waves.remove(i);
        }
        if (plan != null && !waves.contains(plan.wave)) plan = null;
    }

    /**
     * SHIELD-57: every enemy wave still in flight whose predicted heading crosses our body, heaviest first;
     * waves of equal power keep their order, earliest first.
     */
    private java.util.List<EnemyWave> threatsHeaviestFirst(Situation s) {
        int k = bestPredictor();
        java.util.List<EnemyWave> out = new java.util.ArrayList<>();
        for (EnemyWave w : waves) {
            if (w.resolved || w.shieldTried) continue;
            if (w.speed * (s.time - w.time) > Math.hypot(s.x - w.ox, s.y - w.oy)) continue;
            if (crossesBody(w.ox, w.oy, predicted(w, k), s.x, s.y)) out.add(w);
        }
        out.sort((a, b) -> Double.compare(b.power, a.power));
        return out;
    }

    /** The power of the bullet the current shield plan meets, or NaN with no plan (for tests). */
    double planWavePower() {
        return plan == null ? Double.NaN : plan.wave.power;
    }

    /** The earliest enemy wave still in flight whose predicted heading crosses our body. */
    private EnemyWave nextThreat(Situation s) {
        int k = bestPredictor();
        for (EnemyWave w : waves) {
            if (w.resolved || w.shieldTried) continue;
            if (w.speed * (s.time - w.time) > Math.hypot(s.x - w.ox, s.y - w.oy)) continue;
            if (crossesBody(w.ox, w.oy, cross || crossv ? aimed(w) : predicted(w, k), s.x, s.y)) return w;
        }
        return null;
    }

    private static boolean crossesBody(double ox, double oy, double heading, double x, double y) {
        double d = Math.hypot(x - ox, y - oy);
        double off = Math.abs(Angles.normalRelativeAngle(heading - ShieldGeometry.bearing(ox, oy, x, y)));
        return off < Math.PI / 2 && d * Math.sin(off) < ShieldGeometry.BODY_HALF_DIAGONAL;
    }

    private ShieldGeometry.Shadow shadow(EnemyWave w, double x, double y, long fireTime, double power) {
        long last = lastTurn(w.ox, w.oy, w.time, w.speed, x, y);
        return ShieldGeometry.solve(w.ox, w.oy, w.time, w.speed, aimed(w),
            x, y, fireTime, 20 - 3 * power, last);
    }

    /** SHIELD-42: a wave's bullet along the heading it is planned against. */
    private CrossShot.Flight flight(EnemyWave w) {
        return new CrossShot.Flight(w.ox, w.oy, w.time, w.speed, aimHeading(w));
    }

    /**
     * SHIELD-42: the crossing shield's plan for a wave: the best-scoring shot from where we stand
     * over the ticks the gun could fire in. The step aside is tried only when no shot from here
     * forgives {@link CrossShot#FORGIVEN_ENOUGH} of aim error, kept clear of the ticks the enemy
     * aims its next shot from, and taken only when it scores higher.
     */
    private Plan crossPlan(EnemyWave w, Situation s) {
        CrossShot.Limits lim = new CrossShot.Limits();
        lim.minPower = floor ? floorPower : 0.1;
        lim.maxPower = Math.min(3.0, s.energy - 0.1);
        if (lim.maxPower < lim.minPower) return null;
        lim.now = s.time;
        lim.earliest = s.time + Math.max(1, ticksUntilCool(s.gunHeat, s.coolingRate));
        lim.lastTurn = lastTurn(w.ox, w.oy, w.time, w.speed, s.x, s.y);
        lim.gunHeading = s.gunHeading;
        lim.affordable = Math.max(0.1, w.power * s.energy / Math.max(s.enemyEnergy, 0.1));
        lim.coolingRate = s.coolingRate;
        // The enemy's next bullet is seen the tick after it leaves, and a shot at it goes the tick after that.
        lim.coolBy = enemyNextFire + 2;
        lim.earliestFirst = crossEarly;
        CrossShot.Flight b = flight(w);
        w.planned = aimHeading(w);
        CrossShot.Shot pick = CrossShot.best(b, s.x, s.y, lim);
        double wiggle = 0;
        if (pick == null || pick.forgiven < CrossShot.FORGIVEN_ENOUGH) {
            double side = wiggleSide * step;
            lim.blockedFrom = enemyNextFire - 3;
            lim.blockedTo = enemyNextFire;
            CrossShot.Shot aside = CrossShot.best(b, s.x + Math.sin(s.heading) * side,
                s.y + Math.cos(s.heading) * side, lim);
            if (aside != null && (pick == null || aside.score > pick.score)) {
                pick = aside;
                wiggle = side;
            }
        }
        if (pick == null) return null;
        Plan p = new Plan();
        p.wave = w;
        p.fireTime = pick.fireTime;
        p.x = pick.x;
        p.y = pick.y;
        p.wiggle = wiggle;
        p.angle = pick.angle;
        p.width = 2 * pick.forgiven;
        p.power = pick.power;
        return p;
    }

    private Plan buildPlan(EnemyWave w, Situation s) {
        if (cross) return crossPlan(w, s);
        if (crossv) return crossvPlan(w, s);
        long earliest = s.time + Math.max(1, ticksUntilCool(s.gunHeat, s.coolingRate));
        long last = lastTurn(w.ox, w.oy, w.time, w.speed, s.x, s.y);
        for (long fireTime = earliest; fireTime < last; fireTime++) {
            // The step aside is seen by the enemy's radar. A gun that leads a moving target
            // would aim its next shot off our centre, so keep the step clear of the ticks
            // the enemy aims that shot from.
            if (fireTime + 1 >= enemyNextFire - 2 && fireTime <= enemyNextFire) continue;
            Plan p = buildPlan(w, s, fireTime);
            if (p != null) return p;
        }
        return Double.isNaN(edgeMargin) ? null : edgePlan(w, s, earliest);
    }

    /**
     * SHIELD-52: with no plan under the half-diagonal bound, the same search with the meeting
     * allowed up to the body box edge along the bullet's line (plus the margin), so a close
     * bullet keeps its last meeting turn.
     */
    private Plan edgePlan(EnemyWave w, Situation s, long earliest) {
        edgeNow = true;
        edgeHeading = aimed(w);
        long last = lastTurn(w.ox, w.oy, w.time, w.speed, s.x, s.y);
        Plan found = null;
        for (long fireTime = earliest; fireTime < last && found == null; fireTime++) {
            if (fireTime + 1 >= enemyNextFire - 2 && fireTime <= enemyNextFire) continue;
            found = buildPlan(w, s, fireTime);
        }
        edgeNow = false;
        if (found != null) found.edge = true;
        return found;
    }

    /**
     * SHIELD-43: the planner's shot from where we stand, and from a step aside when that crossing
     * is too close to collinear and the step's is better.
     */
    private Plan crossvPlan(EnemyWave w, Situation s) {
        double heading = aimed(w);
        if (Double.isNaN(heading)) return null;
        CrossShield.View v = new CrossShield.View();
        v.now = s.time;
        v.coolingRate = s.coolingRate;
        v.gunHeading = s.gunHeading;
        v.energy = s.energy;
        v.enemyEnergy = s.enemyEnergy;
        v.earliest = s.time + Math.max(1, ticksUntilCool(s.gunHeat, s.coolingRate));
        long enemyReady = Math.max(s.time, enemyNextFire);
        v.enemyAim = enemyReady - 1;
        v.enemyPeriod = CrossShield.coolTicks(1 + lastEnemyPower / 5, s.coolingRate);
        double gap = Math.hypot(s.enemyX - s.x, s.enemyY - s.y);
        v.readyBy = enemyReady + Math.max(2, (int) ((gap - 120) / 14) - 5);
        v.fieldWidth = s.fieldWidth;
        v.fieldHeight = s.fieldHeight;
        CrossShield.Shot home = CrossShield.plan(w.ox, w.oy, w.time, w.power, heading, s.x, s.y, false, v);
        double wiggle = 0;
        CrossShield.Shot shot = home;
        if (home == null || home.tolerance < CrossShield.TOLERANCE) {
            int side = CrossShield.stepSide(w.ox, w.oy, heading, s.x, s.y, s.heading, step, wiggleSide, v);
            double x = s.x + Math.sin(s.heading) * side * step;
            double y = s.y + Math.cos(s.heading) * side * step;
            CrossShield.Shot aside = CrossShield.plan(w.ox, w.oy, w.time, w.power, heading, x, y, true, v);
            if (aside != null && (home == null || aside.tolerance > home.tolerance)) {
                shot = aside;
                wiggle = side * step;
            }
        }
        if (shot == null) return null;
        Plan p = new Plan();
        p.wave = w;
        p.fireTime = shot.fireTime;
        p.wiggle = wiggle;
        p.x = s.x + Math.sin(s.heading) * wiggle;
        p.y = s.y + Math.cos(s.heading) * wiggle;
        p.angle = shot.angle;
        p.width = 2 * CROSSV_GUN;
        p.power = shot.power;
        return p;
    }

    private Plan buildPlan(EnemyWave w, Situation s, long fireTime) {
        double maxPower = Math.min(3.0, s.energy - 0.1);
        if (enemyMoved) maxPower = Math.min(maxPower, Math.max(0.1, w.power - 0.01));
        else maxPower = Math.min(maxPower, 0.1);
        // SHIELD-23: no dearer than the enemy's bullet scaled by the energy ratio, so the side
        // behind on energy spends less on each crossing.
        double pref = Math.max(0.1, Math.min(maxPower, w.power * s.energy / Math.max(s.enemyEnergy, 0.1)));
        if (design.ratio) maxPower = Math.min(maxPower, pref);
        // SHIELD-25: an enemy that copies a power under 0.4 (CassiusClay's Bee gun) fires its
        // cheapest bullets back at a 0.1 shield; at the floor it keeps firing its own, dearer ones.
        double minPower = 0.1;
        if (floor) {
            maxPower = Math.max(maxPower, Math.min(floorPower, s.energy - 0.1));
            minPower = floorPower;
            if (maxPower < floorPower) return null;
        }
        // SHIELD-65: the cap binds last, so neither the ratio nor the floor lifts a shot over it, and
        // it never lifts a plan the energy rules already refused.
        if (capPower > 0) {
            maxPower = Math.min(maxPower, capPower);
            minPower = Math.min(minPower, maxPower);
        }
        if (maxPower < 0.1) return null;
        Plan best = null;
        // SHIELD-22: with cheap, every plan is kept, so the cheapest one wide enough can win
        // over the widest.
        java.util.List<Plan> spot = design.cheap ? new java.util.ArrayList<>() : null;
        // SHIELD-20: an enemy that aims a few ticks before it fires sees the step aside, and its
        // next bullet is head-on to where we stood mid-step, which no predictor holds. With the
        // still switch, a plan from where we stand wins whenever there is one.
        double[] wiggles = still ? new double[] {0, wiggleSide * step} : new double[] {wiggleSide * step, 0};
        for (double wiggle : wiggles) {
            if (still && best != null) break;
            double x = s.x + Math.sin(s.heading) * wiggle;
            double y = s.y + Math.cos(s.heading) * wiggle;
            for (int i = 0; i < POWER_SAMPLES; i++) {
                double power = minPower * Math.pow(maxPower / minPower, i / (double) (POWER_SAMPLES - 1));
                if (i > 0 && maxPower <= minPower) break;
                ShieldGeometry.Shadow sh = shadow(w, x, y, fireTime, power);
                if (sh == null) continue;
                double turn = Math.abs(Angles.normalRelativeAngle(sh.fireAngle - s.gunHeading));
                if (turn > MAX_GUN_TURN * (fireTime - s.time) + 1e-9) continue;
                boolean wider = best == null || sh.width > best.width;
                if (spot == null && !wider) continue;
                Plan p = new Plan();
                p.wave = w;
                p.fireTime = fireTime;
                p.x = x;
                p.y = y;
                p.wiggle = wiggle;
                p.angle = sh.fireAngle;
                p.width = sh.width;
                p.power = power;
                p.heading = aimed(w);
                if (spot != null) spot.add(p);
                if (wider) best = p;
            }
        }
        if (spot != null && best != null) return cheapest(spot, best);
        return best;
    }

    /**
     * SHIELD-22: the rival's crossing power. Of the plans from the widest plan's spot, the cheapest
     * whose shadow is at least {@link #CHEAP_SHARE} of the widest (the widest itself qualifies).
     */
    private static Plan cheapest(java.util.List<Plan> plans, Plan widest) {
        Plan pick = widest;
        for (Plan p : plans) {
            if (p.wiggle != widest.wiggle || p.width < CHEAP_SHARE * widest.width) continue;
            if (p.power < pick.power) pick = p;
        }
        return pick;
    }

    /** SHIELD-66: whether an opponent with no {@code shd.idle-aim} line skips the idle attack-aim search (off: a bench build turns it on). */
    public static final boolean IDLE_AIM_OFF = false;

    /**
     * SHIELD-67: the power the duel's main gun may fire this tick inside the yield band: the asked power when the
     * gun is cool again in time to meet the enemy's next bullet (SHIELD-59's deadline), or the enemy is idle; else
     * the most that is (mode 2) or NaN, a held shot (mode 1). Asked outside the band, or with the knob off, it is
     * returned as it came.
     */
    public double bandPower(double power, long time, double coolingRate) {
        if (bandFire == 0 || !yielded || bandSit == null || bandSit.time != time || Double.isNaN(power)
                || bandSit.enemyEnergy <= 0) return power;
        Situation s = bandSit;
        if (s.time - lastEnemyShot >= IDLE_TICKS && s.time >= enemyNextFire) return power;
        long deadline = latestShieldTimeForNextShot(s);
        for (double p = power; p >= 0.1 - 1e-9; p -= (bandFire == 2 ? 0.1 : power)) {
            if (s.time + ticksUntilCool(1 + p / 5, coolingRate) + 2 <= deadline) return p;
        }
        return Double.NaN;
    }

    /**
     * SHIELD-66: whether the main gun's aim search may be skipped this turn: the switch is on for this opponent and
     * the shield holds every attack shot now (SHIELD-8's hold with no fire line, no late-shot rule, the enemy alive
     * and outside any close-fire range), so the aim would never be fired.
     */
    public boolean attackHeld(double enemyEnergy, double distance) {
        boolean closeNow = closeFire > 0 && distance < closeFire;
        return idleAimOff && design.hold && !fire && !fireByLate && enemyEnergy > 0 && !closeNow;
    }

    /**
     * The power to fire at the enemy now, or 0. Only with the gun cool and on target, no
     * unshielded threat in flight, and either the enemy idle for {@link #IDLE_TICKS} or our
     * gun cool again in time to shield its next possible shot.
     */
    private double attackPower(Situation s) {
        // SHIELD-8: no shot at a living enemy while shielding; a disabled one cannot fire back.
        // SHIELD-53: at close range no shield plan flies in time; a silent gun loses the round without a shot.
        boolean closeNow = closeFire > 0 && Math.hypot(s.enemyX - s.x, s.enemyY - s.y) < closeFire;
        if (design.hold && !fire && !fireByLate && s.enemyEnergy > 0 && !closeNow) return 0;
        if (!s.mayFire || s.gunHeat > 0 || !s.gunOnTarget || s.attackPower < 0.1) return 0;
        double power = Math.min(s.attackPower, s.energy - 1);
        if (power < 0.1) return 0;
        if (closeNow) return power;
        if (nextThreat(s) != null) return 0;
        if (s.time - lastEnemyShot >= IDLE_TICKS && s.time >= enemyNextFire) return power;
        // SHIELD-59: a shot squeezed in before the shield deadline can meet the next enemy bullet on the line.
        if (fireIdle) return 0;
        long deadline = latestShieldTimeForNextShot(s);
        for (double p = power; p >= 0.1 - 1e-9; p -= 0.1) {
            long cool = ticksUntilCool(1 + p / 5, s.coolingRate);
            if (s.time + cool + 2 <= deadline) return p;
        }
        return 0;
    }

    /** The latest tick we could fire a 0.1 shield at a head-on shot fired at the earliest. */
    private long latestShieldTimeForNextShot(Situation s) {
        long waveTime = Math.max(s.time, enemyNextFire);
        double speed = 20 - 3 * lastEnemyPower;
        double heading = ShieldGeometry.bearing(s.enemyX, s.enemyY, s.x, s.y);
        long last = lastTurn(s.enemyX, s.enemyY, waveTime, speed, s.x, s.y);
        double x = s.x + Math.sin(s.heading) * step;
        double y = s.y + Math.cos(s.heading) * step;
        for (long f = last - 1; f > s.time; f--) {
            if (ShieldGeometry.solve(s.enemyX, s.enemyY, waveTime, speed, heading, x, y, f, 19.7,
                    last) != null) {
                return f;
            }
        }
        return Long.MIN_VALUE;
    }

    /**
     * SHIELD-17: away from the four walls and the enemy, each pushing by the inverse square of
     * its distance (the enemy {@link #MOVE_ENEMY_WEIGHT} times a wall), driving forward or
     * back, whichever needs the smaller body turn. The gun turns to the main gun's aim and holds.
     */
    static Command openingDrive(Situation s) {
        double fx = 0, fy = 0;
        double left = Math.max(1, s.x), right = Math.max(1, s.fieldWidth - s.x);
        double bottom = Math.max(1, s.y), top = Math.max(1, s.fieldHeight - s.y);
        fx += 1 / (left * left) - 1 / (right * right);
        fy += 1 / (bottom * bottom) - 1 / (top * top);
        double dx = s.x - s.enemyX, dy = s.y - s.enemyY;
        double d2 = Math.max(1, dx * dx + dy * dy);
        double d = Math.sqrt(d2);
        fx += MOVE_ENEMY_WEIGHT * dx / (d * d2);
        fy += MOVE_ENEMY_WEIGHT * dy / (d * d2);
        double gunTurn = Angles.normalRelativeAngle(s.attackAngle - s.gunHeading);
        if (fx == 0 && fy == 0) return new Command(0, 0, gunTurn, 0, false);
        double turn = Angles.normalRelativeAngle(Math.atan2(fx, fy) - s.heading);
        double ahead = MOVE_AHEAD;
        if (Math.abs(turn) > Math.PI / 2) {
            turn = Angles.normalRelativeAngle(turn + Math.PI);
            ahead = -ahead;
        }
        return new Command(turn, ahead, gunTurn, 0, false);
    }

    /**
     * SHIELD-49 (shd.late-dodge): a shot fired two or more ticks after the enemy's gun was cool is the
     * one some shield-listed guns aim off our centre, to either side, which no single crossing covers.
     * Step {@link #lateDodge} px sideways at once (sides alternate, turned back from a wall), and stop
     * again three ticks before the enemy's gun is next cool, so its next shot is head-on again. Not
     * taken when the bullet arrives within 10 ticks or the enemy's gun cools within 6.
     *
     * @return the step's command, or null when no step is under way
     */
    private Command lateDodge(Situation s) {
        double gunTurn = Angles.normalRelativeAngle(s.attackAngle - s.gunHeading);
        if (dodgeSide == 0) {
            if (lateFire <= 0 || s.time - lateFire > 3) return null;
            long fired = lateFire;
            lateFire = 0;
            double gap = Math.hypot(s.enemyX - s.x, s.enemyY - s.y);
            double flight = gap / (20 - 3 * lastEnemyPower) - (s.time - fired);
            if (flight < 10 || s.time >= enemyNextFire - 6) return null;
            double side = -lastDodge;
            if (!fits(s, side)) side = -side;
            if (!fits(s, side)) return null;
            lastDodge = side;
            dodgeSide = side;
            dodgeX = s.x;
            dodgeY = s.y;
            plan = null;
            telemetry.emit("SH," + round + "," + s.time + ",late-step," + Math.round(gap));
        }
        double moved = Math.hypot(s.x - dodgeX, s.y - dodgeY);
        if (moved >= lateDodge - 1 || s.time >= enemyNextFire - 3) {
            dodgeSide = 0;
            return null;
        }
        return new Command(0, dodgeSide * (lateDodge - moved), gunTurn, 0, false);
    }

    /** SHIELD-49: whether a step of {@link #lateDodge} px to this side ends 30 px or more inside the field. */
    private boolean fits(Situation s, double side) {
        if (Double.isNaN(s.fieldWidth) || Double.isNaN(s.fieldHeight)) return true;
        double tx = s.x + Math.sin(s.heading) * side * lateDodge;
        double ty = s.y + Math.cos(s.heading) * side * lateDodge;
        return tx >= 30 && ty >= 30 && tx <= s.fieldWidth - 30 && ty <= s.fieldHeight - 30;
    }

    /** Turns the body side-on to the enemy, so a step ahead is a step sideways. */
    private static double towardParallel(Situation s) {
        double across = ShieldGeometry.bearing(s.x, s.y, s.enemyX, s.enemyY) + Math.PI / 2;
        double turn = Angles.normalRelativeAngle(across - s.heading);
        if (Math.abs(turn) > Math.PI / 2) turn = Angles.normalRelativeAngle(turn + Math.PI);
        return turn;
    }

    /** Ticks until a gun at {@code heat} can fire, erring late when the division is near whole. */
    static long ticksUntilCool(double heat, double coolingRate) {
        if (heat <= 0) return 0;
        double q = heat / coolingRate;
        long n = (long) Math.ceil(q);
        long r = Math.round(q);
        if (Math.abs(q - r) <= 1e-6) n = Math.max(n, r + 1);
        return n;
    }
}
