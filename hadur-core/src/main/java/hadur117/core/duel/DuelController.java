package hadur117.core.duel;

import hadur117.core.knn.NeighbourMemories;
import hadur117.core.adapt.Opening;
import hadur117.core.adapt.OpeningBook;
import hadur117.core.adapt.SeedLoader;
import hadur117.core.adapt.SeedTrust;
import hadur117.core.gun.GunController;
import hadur117.core.gun.MainGun;
import hadur117.core.gun.ShadowValue;
import hadur117.core.ledger.EnergyLedger;
import hadur117.core.memory.Estimate;
import hadur117.core.memory.LineageKey;
import hadur117.core.memory.OpponentProfile;
import hadur117.core.memory.ProfileFolder;
import hadur117.core.memory.ProfileLibrary;
import hadur117.core.memory.Tiers;
import hadur117.core.model.*;
import hadur117.core.move.AimMembers;
import hadur117.core.move.NearDrive;
import hadur117.core.move.PathMover;
import hadur117.core.move.WallGlide;
import hadur117.core.move.ContactDensity;
import hadur117.core.move.ReversalTiming;
import hadur117.core.move.SimpleAimLock;
import hadur117.core.move.GunMimics;
import hadur117.core.move.StopAndGo;
import hadur117.core.physics.ShotDodger;
import hadur117.core.move.HitForensics;
import hadur117.core.move.MoveController;
import hadur117.core.move.OurBullet;
import hadur117.core.move.PlanInterval;
import hadur117.core.move.MirrorDrive;
import hadur117.core.move.ClinchBreak;
import hadur117.core.move.ContactSlide;
import hadur117.core.move.RamEscape;
import hadur117.core.move.ShotDodgePlanner;
import hadur117.core.move.SurfMover;
import hadur117.core.physics.*;
import hadur117.core.port.Telemetry;
import hadur117.core.policy.BattleHitRates;
import hadur117.core.policy.EnergyRace;
import hadur117.core.policy.Matchup;
import hadur117.core.policy.DistancePolicy;
import hadur117.core.policy.Endgame;
import hadur117.core.policy.EnemyGunHeat;
import hadur117.core.policy.EscapeTrial;
import hadur117.core.policy.HitWindow;
import hadur117.core.policy.MirrorDetector;
import hadur117.core.policy.MoveFlavour;
import hadur117.core.policy.PowerPolicy;
import hadur117.core.policy.RammerPolicy;
import hadur117.core.policy.TickBudget;
import hadur117.core.shield.AimJitter;
import hadur117.core.shield.EnemyStillness;
import hadur117.core.shield.ShieldDetector;
import hadur117.core.shieldmode.Knob;
import hadur117.core.shieldmode.OpponentConfig;
import hadur117.core.shieldmode.ShieldList;
import hadur117.core.shieldmode.ShieldMode;
import java.awt.geom.Point2D;
import java.util.ArrayList;
import java.util.List;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

/**
 * The Duel strand's brain (A2): everything Hadur does against one opponent, lifted out of
 * {@code HadurCore} as it stood, to stand beside the melee brain. It is the duel subsystems'
 * owner: the guns, the surf, the waves and state logs, the energy ledger, the shield, the
 * S4 opening and its seeds, the S5 and S6 policies, and the rammer and mirror responses.
 *
 * <p>It never decides which role drives, whom to focus on among several opponents, or
 * whether a bullet outcome is its own: the conductor's Duel seam answers those and passes
 * the answers in. It imports nothing from the melee brain; what a melee hands over arrives
 * as a {@link Baton}. Its shelves, the {@code .hp} library and the survivors' 1v1 profiles
 * read in a melee battle, are handed to it by the conductor by charter, or none.</p>
 *
 * <p>Per tick the conductor offers it the tick's events one at a time, then asks it to drive
 * if the Duel is the driving role. A scan's radar lock is held until {@link #drive}, which
 * writes it before the main body's own orders, exactly where the scan wrote it before
 * A2.</p>
 */
public final class DuelController {
    /** The field's walls, shared by every subsystem that predicts movement. */
    /** RAM-35: a bullet's crossing teaches the escape's density, where the knob is on. */
    private void observeDensity(Wave w, double bulletHeading) {
        ContactDensity d = ramEscape.density();
        if (d == null) return;
        double gf = Angles.normalRelativeAngle(bulletHeading - w.absBearing) / (w.orbitDirection * w.maxEscapeAngle());
        d.observe(gf, w.sourceLocation.distance(w.targetLocation), w.lateralVelocity());
    }

    private final BattleField battleField;
    /** Robocode's movement rules, run forward for precise prediction. */
    private final MovementPredictor predictor;
    /** The duel's guns: the main KNN gun, the anti-surfer gun and the virtual guns that rate them. */
    private final GunController gunController;
    /** The duel's enemy waves, their danger views, and our bullets' shadows on them (MOVE-1). */
    private final MoveController moveController;
    /** Turns the enemy waves' danger into movement orders, or rams (END-2). */
    private final SurfMover surfMover;
    /** CROWD-17: the path mover, driving in place of the surf when {@code mov.engine=2}. */
    private final PathMover pathMover;
    private boolean pathMoverOn;
    /** GLIDE-1: the movement beside a wall, off unless this robot's line sets it; whether it drives this tick. */
    private final WallGlide wallGlide;
    private boolean glideOn;
    private boolean gliding;
    /** GLIDE-1: whether the glide drove when this tick's gun wave was made, and when the queued aim's was. */
    private boolean waveGliding;
    private boolean aimGliding;
    /** GUN-7: the gun's view of the plan movement publishes (MOVE-8); the duel is the only seam. */
    private final ShadowAvoidance shadowAvoidance;
    /** Our gun waves, one per duel scan, broken as the enemy crosses them to teach the gun. */
    private final WaveManager gunWaveManager;
    /** Our own states at each duel scan, for the movement waves' features. */
    private final RobotStateLog myStateLog;
    /** The duel opponent's states at each scan, for the gun waves' features. */
    private final RobotStateLog enemyStateLog;
    /** Explains the enemy's energy changes so only bullets become waves (WAVE-1, WAVE-2). */
    private final EnergyLedger ledger;
    /** Where the line records go; the duel does no I/O itself (RES-6). */
    /** SURF-4: waves the surf looks ahead at full computation when mov.waves is set; 0 is off. */
    private int wavesAhead;
    private final Telemetry telemetry;
    /** Watches how our duel bullets end, for a bullet shielder (SHIELD-1). */
    private final ShieldDetector shieldDetector = new ShieldDetector();
    /** The deterministic anti-shield aim offset (SHIELD-2). */
    private final AimJitter aimJitter = new AimJitter();
    /** SHIELD-3, SHIELD-4: whether the enemy has moved since the round began and in the last 10 ticks. */
    private final EnemyStillness stillness = new EnemyStillness();
    /** SHIELD-3: whether a shielder verdict from SHIELD-3 or the profile has been announced, so a P record marks it once. */
    private boolean shieldAnnounced;
    /** END-4: the smallest bullet power the enemy has fired this battle, NaN before its first shot. */
    private double smallestEnemyPower = Double.NaN;
    /** END-4: whether the last shot decision held the shot, so a P record marks each change. */
    private boolean end4Holding;
    /** Whether the aim the gun is turning to carries the anti-shield offset (SHIELD-2). */
    private boolean aimCarriesJitter;
    /**
     * D5: Hadur's own bullet shield (SHIELD-5, SHIELD-6); null unless this is a battle of one
     * opponent and the shield list names someone, so a melee or an empty list costs nothing.
     */
    /** SHIELD-5: the battle's shield mode in a duel, else null. */
    private ShieldMode shield;
    /** The last survivor handed over, so a new one starts the dodger afresh. */
    private String endgameSurvivor;
    /**
     * SHIELD-5: the aim the shield tick turned the gun to for a shot at the enemy, the tick it
     * was ordered ({@link #shieldAimTime}); the shot goes out next tick if the gun is on it.
     */
    private double shieldAim = Double.NaN;
    private long shieldAimTime = Long.MIN_VALUE;
    /** The power that aim was made for. */
    private double shieldAimPower;
    /** The Duel's shelf: null when the battle keeps no 1v1 memory (no store, or not a duel charter). */
    private final ProfileLibrary library;
    /**
     * MMEM-2: reads a melee survivor's 1v1 profile for the duel's opening, and never saves:
     * melee rounds must not change a 1v1 profile. Null unless a melee charter with a store.
     */
    private final ProfileLibrary survivorLibrary;
    /** Survivors' 1v1 profiles read this battle, by lineage key, so each is read once. */
    private final Map<String, ProfileLibrary.Loaded> survivorProfiles = new LinkedHashMap<>();
    /** The survivor whose profile set the duel's opening, or null. */
    private String handOffOpening;
    /** Failures reading survivors' profiles this battle; the conductor adds them to melee memory's (RES-5). */
    private int survivorFailures;
    /** What the last hand-off injected and found, for the conductor's H record. */
    private int injected;
    private boolean found1v1;
    /** The battle field's width in px. */
    private final double fieldWidth;
    /** The battle field's height in px. */
    private final double fieldHeight;
    /** Opponents at the battle's start; a melee survivor's dead rivals' bullets are told apart by it. */
    private final int enemiesTotal;
    /** This battle's round observations for the profile (MEM-2); null without memory or before the first scan. */
    private ProfileFolder folder;
    /** Whether the store held a profile for this opponent's lineage (MEM-1). */
    private boolean profileFound;
    /** The exact name of the battle's first duel opponent, the one the profile is about. */
    private String opponentName;
    /** MOVE-23: carries the stack off-list (the shield list object holds both). */
    private final ShieldList stackList;
    /** MOVE-23: whether the stop-and-start stack applies to this opponent; true until it is named. */
    /** The distance to the duel opponent at its last scan, in px. */
    private double lastEnemyDistance;
    /** What the opening book chose (S4); {@link Opening#STRANGER} until a profile is read. */
    private Opening opening = Opening.STRANGER;
    /** Replays the profile's seeds a few a tick (ADAPT-3); null when there is nothing left to replay. */
    private SeedLoader seedLoader;
    /** Seed samples replayed so far this battle. */
    private int seedsReplayed;
    /** RES-4: null until a profile is opened. */
    private SeedTrust gunSeedTrust;
    /** RES-4: the surf seed's trust; null until a profile is opened. */
    private SeedTrust surfSeedTrust;
    /** Waves already checked against the profile: our virtual main-gun waves, their firing waves. */
    private double gunWavesChecked;
    /** Enemy firing waves already checked against the profile's hit rate (RES-4). */
    private int surfWavesChecked;
    /** Waves on which a seed's weight was lowered, battle total (RES-5). */
    private int seedDecays;
    /**
     * S5: our duel bullets' outcomes and their waves' outcomes, rolling, across rounds while
     * the duel opponent stays the same one.
     */
    /** POW-36 (bench only): log each real shot's gun hit chance and each outcome; a build-time constant, false in the repo. */
    private static final boolean CHANCE_LOG = false;
    private final HitWindow ourWindow = new HitWindow();
    /** S5: the outcomes of their firing waves as they break on us, rolling (DIST-1, POW-2). */
    private final HitWindow theirWindow = new HitWindow();
    /** POW-11: our resolved duel bullets over the whole battle, by power class. */
    private final BattleHitRates ourRates = new BattleHitRates();
    /** POW-11: their resolved bullets over the whole battle, by power class. */
    private final BattleHitRates theirRates = new BattleHitRates();
    /** MATCH-1: whether this battle's duel reads as won on the guns, as of the last tick driven. */
    private boolean matchWon;
    /** GUN-65: whether the span gun weighs cover against this opponent, which keeps the shadow term after the match reads as won. */
    private boolean spanCoverOn;
    /** ADAPT-5: whether the profile records POW-7's hit-rate condition as standing; false for a stranger. */
    private boolean leadVerdict;
    /** POW-7: whether the lead-aware regime was in force at the last scan, so a P record marks each change. */
    private boolean leadApplied;
    /** POW-10: the power of the shot that last left, which is the aimed power unless it was lowered to what we could pay. */
    private double lastFiredPower;
    /** S5: the distance controller (DIST-1, END-1); a stranger starts at 650 px. */
    private DistancePolicy distance = new DistancePolicy(OpeningBook.STRANGER_DISTANCE);
    /** Null until the first duel tick tells the cooling rate. */
    private EnemyGunHeat enemyGunHeat;
    /** S5: the endgame state as of the last duel tick (END-1, END-2). */
    private Endgame.State endgame = Endgame.State.NONE;
    /** S5: why the last scan's bullet power was chosen, so a P record marks each change (POW-1, POW-2). */
    private PowerPolicy.Reason powerReason = PowerPolicy.Reason.GUN;
    /** R2: whether END-3's kill-power override is active, so a P record marks each change. */
    private boolean end3Active;
    /** R2: whether RAM-1's power override is active (affordable, not just detected), ditto. */
    private boolean ram1Active;
    /** The robot the windows and the distance controller are about; null before a duel scan. */
    private String duelOpponent;
    /** R2: recognising and countering a charging rammer, no profile needed (RAM-1). */
    private final RammerPolicy rammer = new RammerPolicy();
    /** RAM-1: whether the rammer response is active, as of the last scan. */
    private boolean ramActive;
    /** RAM-2: whether the escape from a confirmed rammer is on, as of the last scan. */
    private boolean ramEscaping;
    /** RAM-3: whether escaping a confirmed rammer pays against this opponent, by its rounds. */
    private final EscapeTrial escapeTrial = new EscapeTrial();
    /** RAM-3: whether the rammer was confirmed when this round started, so it plays an arm. */
    private boolean trialRound;
    /** RAM-3: the arm this round plays, chosen at its start. */
    private EscapeTrial.Arm trialArm = EscapeTrial.Arm.FIGHT;
    /** RAM-40: never use the rammer escape (a per-robot line). */
    private boolean ramFight;
    /** RAM-41: the range inside which the near drive takes the escape's ticks, px; 0 off. */
    private double ramNear;
    private final NearDrive nearDrive;
    /** RAM-3: our energy at the last scan, for the round's margin. */
    private double lastOurEnergy = Double.NaN;
    /** RAM-2: the movement while the rammer response is active. */
    private final RamEscape ramEscape;
    /** MOVE-75: the drive that leaves contact with the enemy; used only while the switch is on. */
    private final ClinchBreak clinchBreak;
    private final ContactSlide contactSlide;
    /** RAM-2: the enemy as last scanned, for the escape's pursuit model; null before a scan. */
    private RobotState lastEnemyState;
    /** CONF-4: ticks ahead the orbit takes the enemy to be; 0 orbits where it was last seen. */
    private double orbitLead;
    /** MIR-1: recognising an enemy that drives to the mirror image of our position. */
    private final MirrorDetector mirror;
    /** MIR-1: the planned path that makes a mirror bot predictable. */
    private final MirrorDrive mirrorDrive;
    /** MIR-1: whether the mirror response is active, as of the last scan. */
    private boolean mirrorActive;
    /** MIR-1: whether the aim being held was taken from the mirror plan. */
    private boolean aimIsMirror;
    /** S6: the movement flavour and the evidence for the next change (MOVE-2). */
    private MoveFlavour flavour = MoveFlavour.stranger();

    /** The current round, from 0. */
    private int round;
    /** This round's counters, the conductor's; the duel fills in its own. */
    private RoundStats stats;
    /**
     * The gun wave made at the latest duel scan: where the enemy was, the power the gun would
     * fire, and the features the gun aims from. Null until the duel has scanned its opponent,
     * which is what tells the duel's main body it has something to work on.
     */
    private Wave lastGunWave;
    /** Where the duel opponent was at its last scan, in field px. */
    private Point2D.Double lastEnemyLocation;
    /** The duel opponent's energy at its last scan. */
    private double lastEnemyEnergy;
    /**
     * The sign of the enemy's and our last non-zero velocity: which way along its heading
     * each robot was going, kept through a stop so a guess factor's sign stays meaningful.
     */
    private int enemyVelocitySign;
    private int myVelocitySign;
    /** The enemy's and our velocity at the previous duel scan, in px/tick, for acceleration. */
    private double prevEnemyVelocity;
    private double prevMyVelocity;
    /**
     * Scans since the enemy's, and our, velocity last changed by more than 0.5 px/tick: a
     * KNN feature that tells steady movement from a robot that keeps changing speed.
     */
    private long enemyVchangeTime;
    private long myVchangeTime;
    /**
     * GUN-2: scans since the enemy's velocity last reversed sign (its direction along its
     * heading flipped), distinct from {@link #enemyVchangeTime} above, which resets on any
     * speed change over 0.5 px/tick, not only a direction change.
     */
    private long enemyTicksSinceReversal;
    /** GUN-63: scans since the enemy last slowed down, put on the gun's waves. */
    private long enemyScansThisRound;
    private long enemyLastForwardScan;
    private long enemyLastBackwardScan;
    private long enemyTicksSinceVelocityRose;
    private long enemyTicksSinceVelocityFell;
    /** MOVE-97: our own scans since our velocity's sign last flipped, put on the enemy's waves. */
    private long myTicksSinceReversal;
    /** MOVE-97: whether we have moved yet this round, so the first way we drive is not counted as a reversal. */
    private boolean myMoved;
    /**
     * GUN-2: the enemy's orbit direction (+1 or -1, as {@link hadur117.core.model.Wave#orbitDirection}
     * computes it) at each of the last 40 scans, oldest first, for counting direction
     * reversals over that window.
     */
    private final java.util.ArrayDeque<Integer> enemyOrbitHistory = new java.util.ArrayDeque<>(40);
    /**
     * The power of the shot the gun is turning to aim, taken from the previous tick's gun
     * wave. The aim depends on bullet speed, so the shot fired is the one that was aimed.
     */
    private double aimedBulletPower;
    /** GUN-38: the light power a planned shot may be swapped for (0: off), the least planned power, and the margin. */
    private double swapPower;
    private double swapMin = 1.0;
    private double swapMargin = 1.0;
    /** The tick of our last real duel shot, a gun-wave feature. */
    private long lastRealBulletFireTime;
    /** GUN-50: our real shots since our last bullet hit the enemy; kept over rounds. */
    private int shotsSinceOurHit;
    /** GUN-7: the tick the surf last published a plan on; -1 for none this round. */
    private long planTime = -1;
    /** The tick of the duel opponent's last scan (RADAR-1 reads its age). */
    private long lastScanTime;
    /** The duel opponent's absolute bearing at its last scan, radians. */
    private double lastEnemyAbsBearing;
    /** Whether the battle's first duel scan has been announced (MEM-1); never reset. */
    private boolean announced;
    /** The radar lock this tick's scan asked for, written first in {@link #drive}; NaN for none. */
    private double radarLock = Double.NaN;

    /**
     * @param fieldWidth the battle field's width in px
     * @param fieldHeight the battle field's height in px
     * @param enemiesTotal opponents at the battle's start, sentries excluded
     * @param telemetry where the line records go
     * @param library the Duel's {@code .hp} shelf, or null for none
     * @param survivorLibrary the shelf a melee survivor's 1v1 profile is read from, or null
     * @param stats the round's counters until the first {@link #newRound}
     * @param shieldList SHIELD-5: the opponents shield mode applies to; in a duel from the first scan; used only when
     *     {@code enemiesTotal} is 1 (the Duel charter), null or empty for none
     * @param rounds the battle's number of rounds, for SHIELD-6's budget; 0 when not known
     */
    public DuelController(double fieldWidth, double fieldHeight, int enemiesTotal, Telemetry telemetry,
                          ProfileLibrary library, ProfileLibrary survivorLibrary, RoundStats stats,
                          ShieldList shieldList, int rounds) {
        this.battleField = new BattleField(fieldWidth, fieldHeight);
        this.predictor = new MovementPredictor(battleField);
        this.gunController = new GunController(battleField, enemiesTotal);
        this.gunController.setFreeGun(GunDesign.FREE_GUN);
        this.gunController.setUndecayed(GunDesign.UNDECAYED);
        this.moveController = new MoveController(battleField, predictor);
        moveController.setFlattenerOff(duelOnly(MoveDesign.FLATTENER_OFF, enemiesTotal));
        // MOVE-33: the learning-gun mimics join the aim members when both switches are on.
        GunMimics memberMimics = duelOnly(MoveDesign.AIM_MEMBERS && MoveDesign.MIMIC_MEMBERS, enemiesTotal)
            ? new GunMimics() : null;
        this.moveController.setAimMembers(duelOnly(MoveDesign.AIM_MEMBERS, enemiesTotal)
            ? new AimMembers(memberMimics == null ? 0 : memberMimics.size()) : null);
        // MOVE-43: a gone bullet keeps the shadows it already cast.
        this.moveController.setKeepShadows(MoveDesign.KEEP_SHADOWS);
        this.moveController.setMemberMimics(memberMimics);
        this.surfMover = new SurfMover(battleField, predictor);
        this.pathMover = new PathMover(battleField, predictor);
        this.wallGlide = new WallGlide(battleField.width, battleField.height);
        this.nearDrive = new NearDrive(battleField, predictor);
        this.surfMover.setAesRecord(MoveDesign.AES_RECORD);
        this.surfMover.setOracleRecord(MoveDesign.ORACLE_RECORD);
        this.surfMover.setSurfKeyRecord(MoveDesign.SURF_KEY_RECORD);
        this.shadowAvoidance = new ShadowAvoidance(fieldWidth, fieldHeight);
        this.ramEscape = new RamEscape(battleField, predictor);
        this.clinchBreak = new ClinchBreak(battleField);
        this.contactSlide = new ContactSlide(battleField);
        this.mirror = new MirrorDetector(fieldWidth, fieldHeight);
        this.mirrorDrive = new MirrorDrive(battleField, predictor);
        this.gunWaveManager = new WaveManager();
        this.myStateLog = new RobotStateLog();
        this.enemyStateLog = new RobotStateLog();
        this.ledger = new EnergyLedger(fieldWidth, fieldHeight);
        this.telemetry = telemetry;
        this.enemiesTotal = enemiesTotal;
        this.library = library;
        this.survivorLibrary = survivorLibrary;
        this.fieldWidth = fieldWidth;
        this.fieldHeight = fieldHeight;
        this.stats = stats;
        this.stackList = shieldList == null ? ShieldList.NONE : shieldList;
        this.shield = enemiesTotal == 1 && shieldList != null && !shieldList.isEmpty()
            ? new ShieldMode(shieldList, telemetry, rounds) : null;
    }

    /**
     * MOVE-44: whether the body should never drive at exactly full speed or exactly zero this
     * battle, so an opponent's exact-velocity pattern matcher finds no match and falls back.
     *
     * @return true against an opponent the table names with a velocity-jitter line, one on one
     */
    public boolean velocityJitter() {
        return velJitterOn;
    }

    /**
     * MOVE-45: whether the body's full-speed orders should become a random top speed of 7 to 8 each tick this battle,
     * so an opponent's pattern matcher keyed on our rounded lateral velocity sees noise.
     *
     * @return true against an opponent the table names with a speed-band line, one on one
     */
    public boolean speedBand() {
        return speedBandOn;
    }

    /**
     * TMODE-67: the table whose config lines the last member of a team plays against the last enemy. Off a team,
     * or with none set, nothing changes. Only the config line is read from it; no other per-opponent switch.
     *
     * @param lines the robot's list, or null for none
     */
    public void teamLines(ShieldList lines) {
        this.teamLines = enemiesTotal > 1 ? lines : null;
    }

    /**
     * TMODE-67: the team's last member is (or stops being) alone against the last enemy. On the change, the
     * opponent's config line from {@link #teamLines} is laid over the duel's state, or taken off again.
     *
     * @param on true while no teammate lives, one enemy is left and the duel drives
     * @param time the tick, for the telemetry
     * @param ourEnergy our energy, for the telemetry
     */
    public void teamEnd(boolean on, long time, double ourEnergy) {
        if (teamLines == null) return;
        if (on && teamEndOn && time % 100 == 0) {
            telemetry.emit("TENDT," + round + "," + time + "," + (int) ourEnergy + "," + (int) lastEnemyEnergy);
        }
        String name = duelOpponent != null ? duelOpponent : opponentName;
        if (on && name == null) return;
        if (on == teamEndOn && (!on || name.equals(teamEndName))) return;
        teamEndOn = on;
        teamEndName = on ? name : null;
        if (on) {
            config = teamLines.configFor(name);
        } else {
            config = OpponentConfig.NONE;
            // The power settings a config line sets are not undone by an empty config.
            powerCap = Double.NaN;
            hardPower = Double.NaN;
            leadSlope = Double.NaN;
            richPower = Double.NaN;
            richEnergy = 50;
            idleLine = 0;
            baitOn = false;
            powerBand = null;
        }
        applyConfig(name == null ? "" : name);
        telemetry.emit("TEND," + round + "," + time + "," + (int) ourEnergy + "," + (int) lastEnemyEnergy + "," + (on ? 1 : 0) + "," + clean(name) + ",0," + config.toString().length());
    }

    /**
     * TMODE-67 telemetry: the first tick of a round with one enemy left on a team, with our energy, the enemy's last
     * known energy and the teammates alive. Records only.
     */
    public void onePhase(long time, double ourEnergy, int mates) {
        if (teamLines == null || onePhaseRound == round) return;
        onePhaseRound = round;
        telemetry.emit("ONE," + round + "," + time + "," + (int) ourEnergy + "," + (int) lastEnemyEnergy + "," + mates);
    }

    /** TMODE-67: whether the config's duel-only knobs act: a one-enemy battle, or a team's last member on the last enemy. */
    private boolean duelLike() {
        return enemiesTotal <= 1 || teamEndOn;
    }

    /**
     * PLAN-1: how the round that ended was decided, told before {@link #roundEnded(long, boolean)}.
     *
     * @param draw whether both robots went down on the same tick
     */
    public void roundDecided(boolean draw) {
        lastRoundDraw = draw;
    }

    /** MOVE-80: whether the surf leaves the flattener views out now, for tests. */
    boolean flattenerOff() {
        return moveController.flattenerOff();
    }

    /**
     * The movement's live per-opponent modes, for tests: which of the dodger, the dodge
     * planner, stop-and-go, heat-jit and shield mode are on now, comma-separated, "-" for none.
     */
    public String liveModes() {
        List<String> on = new ArrayList<>();
        if (moveController.shotDodger() != null) on.add("dodger");
        if (dodgePlanOn) on.add("plan");
        if (stopAndGo != null) on.add("stopgo");
        if (heatJitOn) on.add("heatjit");
        if (velJitterOn) on.add("veljit");
        if (speedBandOn) on.add("speedband");
        if (ramWaitOn) on.add("ramwait");
        if (steadyOrbitOn) on.add("orbit");
        if (flatOn) on.add("flat");
        if (gunMixOn) on.add("gunmix");
        if (holdFlatOn) on.add("holdflat");
        if (regimeSwitch >= 0) on.add("regime");
        if (mirrorOff) on.add("mirroff");
        if (mimicOn) on.add("mimic");
        if (patternMimic != null) on.add("pm");
        if (gunCopy != null) on.add("copy");
        if (fullOff) on.add("fulloff");
        if (x5Power) on.add("x5");
        if (racePower) on.add("race");
        if (ramCirc) on.add("ramcirc");
        if (ramHeavy) on.add("ramheavy");
        if (ramFan) on.add("ramfan");
        if (ramBend) on.add("rambend");
        if (ramLearn) on.add("ramlearn");
        if (ramKnown) on.add("ramknown");
        if (!Double.isNaN(powerCap)) on.add("cap");
        if (!config.isEmpty()) on.add("config" + config.size());
        if (shield != null && shield.active()) on.add("shield");
        return on.isEmpty() ? "-" : String.join(",", on);
    }

    /** GUN-35: the sampled aim's temperature from the config (0 off), and the first round it plays. */
    private double sampleT;
    private int sampleFrom;

    /** GUN-35: the main gun's sampling temperature in force this round (0: best angle). */
    double gunSampleT() {
        return gunController.sampleT();
    }

    /**
     * A new round: transient state goes, what was learned stays.
     *
     * @param round the round number, from 0
     * @param stats the round's counters
     */
    public void newRound(int round, RoundStats stats) {
        openShots = 0;
        openSum = 0;
        if (teamEndOn) teamEnd(false, 0, 0);
        this.round = round;
        // GUN-44: the bait pays only against a shield that reads it; with no shielder found by the end of the
        // first round, the gun goes back to its own aim and power for the rest of the battle.
        if (baitOn && round >= 1 && !shieldDetector.shielded()) {
            baitOn = false;
            baitDropped = true;
        }
        // GUN-35: the sampled aim plays from its config's first round (gun.sample-from), the best angle before.
        if (sampleT > 0) gunController.setSampleT(round >= sampleFrom ? sampleT : 0);
        this.stats = stats;
        // PLAN-1: a round counts when it was not a draw.
        boolean planCounts = planSwitch != null && round >= 1 && !lastRoundDraw && planRace;
        if (planCounts && planSwitch.update(lastRoundWon)) {
            // The plan just taken is watched too, so a plan that collapses after the change can be left; two changes at most.
            planSwitchesLeft--;
            if (planSwitchesLeft > 0) planSwitch = new PlanSwitch(planH, PLAN_GOOD, PLAN_BAD);
            if (planOnLine) {
                racePower = false;
                planOnLine = false;
                telemetry.emit("PLAN," + round + ",own");
            } else {
                racePower = true;
                planOnLine = true;
                telemetry.emit("PLAN," + round + ",line");
            }
        }
        roundTaken = 0;
        java.util.Arrays.fill(aimRingTime, -1);
        aimVelocityCount = 0;
        roundEnemyShot = Long.MIN_VALUE;
        moveController.lockTick(0, true);
        if (stopAndGo != null) stopAndGo.initRound();
        if (shield != null) shield.newRound(round);
        recover();
        // The history of the enemy's movement starts with the round; recover() marked it unknown.
        stillness.newRound();
        if (enemyGunHeat != null) enemyGunHeat.newRound();
        // RAM-3: a confirmed rammer's round plays one arm from its start.
        trialRound = rammer.confirmed();
        trialArm = trialRound ? escapeTrial.choose() : EscapeTrial.Arm.FIGHT;
        lastOurEnergy = Double.NaN;
        if (trialRound) {
            emitPolicy(round, 0, "ram-trial", escapeTrial.mean(EscapeTrial.Arm.FIGHT),
                escapeTrial.mean(EscapeTrial.Arm.ESCAPE), trialArm.name().toLowerCase(Locale.ROOT));
        }
    }

    /** RES-1: forgets this round's transient state (waves, logs, the last scan), keeping what was learned. */
    public void recover() {
        gunController.initRound();
        moveController.initRound();
        surfMover.initRound();
        gunWaveManager.initRound();
        aimCarriesJitter = false;
        resetTracking();
    }

    /** Forgets the duel's view of the enemy, at a round's start and when the Duel takes over mid-round. */
    public void resetTracking() {
        if (meleeGunSet) {
            meleeGunSet = false;
            gunController.setMainGun(gunK, gunKDiv, gunDataMin);
        }
        ledger.newRound();
        pathMover.reset();
        wallGlide.reset();
        gliding = false;
        aimGliding = false;
        nearDrive.reset();
        rammer.newRound();
        ramActive = false;
        ramEscaping = false;
        ramEscape.initRound();
        clinchBreak.initRound();
        contactSlide.initRound();
        fleeing = false;
        lastEnemyState = null;
        // MOVE-56: the history spans rounds, but a new round has no scan before its first.
        patternLastBearing = Double.NaN;
        patternLastDistance = Double.NaN;
        mirror.newRound();
        mirrorDrive.initRound();
        mirrorActive = false;
        aimIsMirror = false;
        end3Active = false;
        ram1Active = false;
        // What the enemy did before this is not known: neither SHIELD-3 nor SHIELD-4 may guess.
        stillness.forget();
        end4Holding = false;
        myStateLog.clear();
        enemyStateLog.clear();
        lastGunWave = null;
        lastEnemyLocation = null;
        enemyVelocitySign = 1;
        myVelocitySign = 1;
        enemyTicksSinceReversal = 0;
        enemyScansThisRound = 0;
        enemyLastForwardScan = 0;
        enemyLastBackwardScan = 0;
        enemyTicksSinceVelocityRose = 0;
        enemyTicksSinceVelocityFell = 0;
        myTicksSinceReversal = 0;
        myMoved = false;
        enemyOrbitHistory.clear();
        prevEnemyVelocity = 0;
        prevMyVelocity = 0;
        enemyVchangeTime = 0;
        myVchangeTime = 0;
        // The power the gun aims for before its first wave says otherwise.
        aimedBulletPower = 1.9;
        planTime = -1;
        moveController.clearPlan();
        lastRealBulletFireTime = 0;
        rhythmCount = 0; // POW-28: each round opens with a normal shot
        lastNormalHeavyFireTime = 0;
        ghost.reset();
        lastScanTime = 0;
        baitDamageTime = 0;
        lastEnemyAbsBearing = 0;
        reacquireRun = 0;
        radarLock = Double.NaN;
    }

    /** A tick begins: a lock asked for on a tick that never finished is dropped. */
    public void beginTick() {
        radarLock = Double.NaN;
    }

    /** The robot the Duel fights, or null before its first scan. */
    public String opponent() {
        return duelOpponent;
    }

    /**
     * MEND-6: whether this battle is a melee off a team, so its final duel may race for power.
     *
     * @param on true in a melee off a team
     */
    public void meleeCharter(boolean on) {
        meleeCharter = on;
        if (on) {
            race.minShots(0);
            race.swing(ENDGAME_RACE_SWING);
        }
    }

    /**
     * The Duel fights {@code name} from this scan on. A different robot from the last one
     * (a melee's survivor can change from round to round) means what the windows and the
     * distance controller learned was about another gun.
     */
    public void switchOpponent(String name) {
        // S5: the windows and the distance controller are about one robot's gun.
        if (duelOpponent != null && !duelOpponent.equals(name)) forgetDuelOpponent();
        duelOpponent = name;
    }

    /**
     * The scan of the Duel's opponent, after {@link #switchOpponent} (and, on a hand-off, after
     * {@link #take}). It drives the duel for this tick:
     *
     * <ul>
     * <li>both robots' states are logged, with the KNN features they feed (acceleration,
     *     time since the last velocity change, distance moved over the last 8, 20 and 40
     *     ticks);</li>
     * <li>the bullet power is chosen (the gun's rule, raised by POW-1 or POW-2), and a gun
     *     wave from us toward the enemy is made at that power, and the gun waves the enemy has
     *     crossed are broken to teach the gun;</li>
     * <li>a movement wave from the enemy toward us is made at a guessed power, a candidate
     *     for the enemy's next shot;</li>
     * <li>the energy ledger reads the enemy's energy; a corrected drop in [0.1, 3.0] marks
     *     the matching movement wave as a real, surfable one (WAVE-1, WAVE-2);</li>
     * <li>the radar lock is held for {@link #drive}.</li>
     * </ul>
     */
    public void scan(BotInput in, BotEvent.Scan e) {
        long time = in.time();
        Point2D.Double myPos = in.location();
        // The engine gives a bearing relative to our heading; add the heading for the absolute
        // one (0 = north, clockwise) and project the distance along it for the enemy's spot.
        double absBearing = Angles.normalAbsoluteAngle(in.heading() + e.bearing());
        Point2D.Double enemyPos = DiaUtils.project(myPos, absBearing, e.distance());
        long previousScanTime = lastScanTime;
        lastScanTime = time;
        reacquireRun = 0;
        lastEnemyAbsBearing = absBearing;
        lastEnemyLocation = enemyPos;
        lastEnemyEnergy = e.energy();
        lastEnemyDistance = e.distance();
        if (shield != null) {
            shield.onScan(e.name(), time, myPos.x, myPos.y, in.heading(), in.velocity(), enemyPos.x,
                enemyPos.y, e.heading(), e.velocity());
        }
        stats.distanceSum += e.distance();
        stats.distanceScans++;
        // MEM-1: the battle's first duel scan loads the profile before this tick's orders.
        if (!announced) {
            announced = true;
            announce(round, time, e.name());
        }
        if (folder != null) {
            // The enemy's lateral velocity, velocity * sin(heading - bearing): its speed across
            // the line from us to it, which is what a gun must predict.
            folder.enemyScanned(e.velocity(), e.velocity() * Math.sin(e.heading() - absBearing),
                enemyPos.x, enemyPos.y);
        }

        double enemyVel = e.velocity();
        double enemyHead = e.heading();
        double myVel = in.velocity();
        double myHead = in.heading();

        RobotState myState = RobotState.newBuilder()
            .setLocation(myPos).setHeading(myHead)
            .setVelocity(myVel).setTime(time).build();
        myStateLog.addState(myState);

        RobotState enemyState = RobotState.newBuilder()
            .setLocation(enemyPos).setHeading(enemyHead)
            .setVelocity(enemyVel).setTime(time).build();
        enemyStateLog.addState(enemyState);
        lastEnemyState = enemyState;
        stillness.scanned(time, enemyPos.x, enemyPos.y, enemyVel);
        checkMirror(round, time, enemyPos, in.energy(), e.energy());

        // A stopped robot keeps the direction it had, so its guess factors keep their side.
        int prevEnemySign = enemyVelocitySign;
        int prevMySign = myVelocitySign;
        if (enemyVel != 0) enemyVelocitySign = enemyVel > 0 ? 1 : -1;
        if (myVel != 0) myVelocitySign = myVel > 0 ? 1 : -1;
        // MOVE-97: the same count for us, which the reversal-timed prior reads off the enemy's waves.
        if (myVelocitySign != prevMySign && myMoved) myTicksSinceReversal = 0;
        else myTicksSinceReversal++;
        if (myVel != 0) myMoved = true;

        // GUN-2: a reversal is the sign itself flipping, not merely a speed change.
        if (enemyVelocitySign != prevEnemySign) enemyTicksSinceReversal = 0;
        else enemyTicksSinceReversal++;

        // GUN-2: the enemy's orbit direction this scan, the same formula Wave's constructor
        // uses, tracked over the last 40 scans to count how often it flips.
        double enemyEffectiveHeading = Angles.normalAbsoluteAngle(
            enemyHead + (enemyVelocitySign == 1 ? 0 : Math.PI));
        int enemyOrbitDirection = Angles.normalRelativeAngle(
            enemyEffectiveHeading - absBearing) < 0 ? -1 : 1;
        if (enemyOrbitHistory.size() == 40) enemyOrbitHistory.removeFirst();
        enemyOrbitHistory.addLast(enemyOrbitDirection);
        int enemyOrbitChanges40 = 0;
        Integer previousOrbit = null;
        for (int dir : enemyOrbitHistory) {
            if (previousOrbit != null && dir != previousOrbit) enemyOrbitChanges40++;
            previousOrbit = dir;
        }

        double enemyAccel = DiaUtils.accel(enemyVel, prevEnemyVelocity);
        double myAccel = DiaUtils.accel(myVel, prevMyVelocity);

        // GUN-63: scans since the enemy last slowed down.
        // Against the way it now drives: a velocity that fell while it drives forward, or rose while it backs.
        if (enemyVel > prevEnemyVelocity) enemyTicksSinceVelocityRose = 0;
        else enemyTicksSinceVelocityRose++;
        if (enemyVel < prevEnemyVelocity) enemyTicksSinceVelocityFell = 0;
        else enemyTicksSinceVelocityFell++;
        enemyScansThisRound++;
        if (enemyVel > 0) enemyLastForwardScan = enemyScansThisRound;
        else if (enemyVel < 0) enemyLastBackwardScan = enemyScansThisRound;
        long enemyLastOtherWay = enemyVelocitySign < 0 ? enemyLastForwardScan : enemyLastBackwardScan;
        long enemyTicksThisWay = enemyLastOtherWay == 0 ? enemyScansThisRound : enemyScansThisRound - enemyLastOtherWay - 1;
        long enemyTicksSinceBrake = enemyVelocitySign < 0 ? enemyTicksSinceVelocityRose : enemyTicksSinceVelocityFell;
        double enemySpeedChange = Math.abs(enemyVel - prevEnemyVelocity);
        if (Math.abs(enemyVel) < Math.abs(prevEnemyVelocity)) enemySpeedChange = -enemySpeedChange;

        // Counted in scans, which in a duel with a working lock are ticks.
        if (Math.abs(enemyVel - prevEnemyVelocity) > 0.5) enemyVchangeTime = 0;
        else enemyVchangeTime++;
        if (Math.abs(myVel - prevMyVelocity) > 0.5) myVchangeTime = 0;
        else myVchangeTime++;

        // How far each robot has got from where it was 8, 20 and 40 ticks ago: a small
        // displacement over a long time means an oscillating or stop-and-go movement.
        double eDl8 = enemyStateLog.getDisplacementDistance(enemyPos, time, 8);
        double eDl20 = enemyStateLog.getDisplacementDistance(enemyPos, time, 20);
        double eDl40 = enemyStateLog.getDisplacementDistance(enemyPos, time, 40);
        double mDl8 = myStateLog.getDisplacementDistance(myPos, time, 8);
        double mDl20 = myStateLog.getDisplacementDistance(myPos, time, 20);
        double mDl40 = myStateLog.getDisplacementDistance(myPos, time, 40);

        // POW-7 to POW-9, ADAPT-5: the lead-aware regime replaces the gun's power-down, and
        // only that, while both guns lose energy on every shot. Duel only: the gun's melee
        // power has no such rule.
        boolean leadApplies = enemiesTotal <= 1 && PowerPolicy.applies(leadVerdict,
            ourRates.estimate(), theirRates.estimate());
        if (leadApplies != leadApplied) {
            leadApplied = leadApplies;
            Estimate ours = ourRates.estimate();
            emitPolicy(round, time, "lead", ours.value(), ours.margin(), leadApplies ? "lead_on" : "lead_off");
        }
        PowerPolicy.Lead lead = PowerPolicy.lead(leadApplies, in.energy(), e.energy());
        double bulletPower = gunController.calculateBulletPower(
            e.distance(), in.energy(), e.energy(), in.others(), stakes(lead));
        // POW-5: cap the shot against a T3 gun beyond 500 px, unless a full-power rule below
        // applies - applied first so POW-1..4's Math.max can still override it upward.
        // POW-17: against the opponents the table names, once both sides have shots resolved, the
        // energy race picks the power in place of the gun's choice, POW-5 and POW-1 to POW-4;
        // SHIELD-4, END-3, RAM-1 and POW-10 below still apply to it.
        // MEND-6: a melee's final duel after the hand-off races too.
        boolean endgameRace = meleeCharter && enemiesTotal > 1 && in.others() == 1;
        boolean autoRace = autoRaceStart(AUTO_RACE, enemiesTotal, round, race.ourShots(), race.ourHits());
        // POW-36: with pow.value the race picks every duel shot, from the gun's own chance for the shot it is aimed for.
        boolean valueRace = valuePower && enemiesTotal <= 1;
        double racePick = (racePower && enemiesTotal <= 1) || endgameRace || autoRace || valueRace
            ? (valueRace ? race.choose(in.energy(), e.energy(), e.distance() <= VALUE_CHANCE_RANGE ? gunController.lastHitChance() : Double.NaN,
                lastGunWave == null ? Double.NaN : lastGunWave.bulletPower())
                : race.choose(in.energy(), e.energy())) : Double.NaN;
        boolean raceOn = !Double.isNaN(racePick);
        // POW-36: holding fire, at most 40 ticks in a row.
        raceHold = valueRace && valueHold && raceOn && race.holds() && raceHoldTicks < RACE_HOLD_MAX;
        raceHoldTicks = raceHold ? raceHoldTicks + 1 : 0;
        if (raceOn != raceApplied) {
            raceApplied = raceOn;
            emitPolicy(round, time, "race-power", raceOn ? racePick : Double.NaN, Double.NaN, raceOn ? "race_on" : "race_off");
        }
        if (raceOn) bulletPower = racePick;
        else bulletPower = PowerPolicy.capPower(opening.gunTier(), e.distance(), bulletPower, farRange, farCap);
        // POW-1, POW-2, POW-3, POW-4: full power where the profile, the range or this
        // battle's rates say it pays.
        PowerPolicy.Reason why = PowerPolicy.reason(opening.gunTier(), e.energy(), in.energy(),
            e.distance(), bulletPower, ourWindow.estimate(), theirWindow.estimate(), fullRange, ourRate, theirRate);
        // POW-15: the table keeps the gun's own power against the opponents it names.
        if (fullOff || raceOn) why = PowerPolicy.Reason.GUN;
        if (why != powerReason) {
            powerReason = why;
            Estimate ours = ourWindow.estimate();
            emitPolicy(round, time, "power", ours.value(), ours.margin(), why.name().toLowerCase(Locale.ROOT));
        }
        bulletPower = PowerPolicy.power(why, bulletPower, e.energy());
        // SHIELD-4: a bullet shielder standing still is shot at full power, jittered (SHIELD-2);
        // END-3 below still lowers it. Duel only, like the lead-aware regime.
        if (enemiesTotal <= 1) {
            bulletPower = PowerPolicy.shieldPower(shieldDetector.shielded(),
                stillness.stillForTenTicks(time), bulletPower, in.energy());
        }
        // END-3: a guaranteed kill costs no more energy than the least power that lands it,
        // so it only ever lowers what's already chosen, never raises it past what we can
        // already afford (a low reading from a low-energy gun stays fireable).
        double killPower = PowerPolicy.leastPowerThatKills(e.energy());
        boolean end3 = !Double.isNaN(killPower) && killPower < bulletPower;
        if (end3) bulletPower = killPower;
        if (end3 != end3Active) {
            end3Active = end3;
            emitPolicy(round, time, "power", bulletPower, Double.NaN,
                end3 ? "end_3" : why.name().toLowerCase(Locale.ROOT));
        }
        // RAM-1: a closing rammer's own speed toward us, not the raw change in distance (which
        // also moves with our own approach or retreat, and needs no per-tick division since
        // velocity already is one).
        double enemyClosingSpeed = -enemyVel * Math.cos(enemyHead - absBearing);
        ramActive = rammer.tick(e.distance(), enemyClosingSpeed);
        // RAM-2: the escape, once a charge has really reached us this battle.
        boolean wasEscaping = ramEscaping;
        // RAM-3: only in a round whose arm is the escape; the confirming round is fought.
        lastOurEnergy = in.energy();
        ramEscaping = rammer.escape(e.distance(), enemyClosingSpeed, in.energy(), e.energy())
            && trialRound && trialArm == EscapeTrial.Arm.ESCAPE;
        // RAM-15: a slow charger the table names (one that closes in under RAM-1's 6 px/tick, so it is never
        // confirmed) is backed away from at full speed while it closes in, by the same escape; the power stays RAM-1's.
        // RAM-40: a robot the escape costs keeps the surf in contact.
        if (ramFight) ramEscaping = false;
        boolean escapeByPolicy = ramEscaping;
        if (ramFleeOn) {
            if (e.distance() < fleeStart && enemyClosingSpeed >= fleeRate) fleeing = true;
            else if (e.distance() > fleeRelease) fleeing = false;
            ramEscaping = ramEscaping || fleeing;
        }
        if (ramFight) ramEscaping = false;
        if (ramEscaping != wasEscaping) {
            emitPolicy(round, time, "ram-escape", e.distance(), Double.NaN,
                ramEscaping ? "ram_2" : "off");
        }
        // Gated and capped exactly as the other full-power rules are (PowerPolicy#power):
        // never past our own energy's threshold, never past a quarter of theirs, never below
        // what was already chosen.
        boolean ram1 = (ramActive || escapeByPolicy) && in.energy() > PowerPolicy.MIN_OUR_ENERGY;
        if (ram1) bulletPower = Math.max(bulletPower, Math.min(RammerPolicy.POWER, e.energy() / 4.0));
        if (ram1 != ram1Active) {
            ram1Active = ram1;
            emitPolicy(round, time, "power", bulletPower, Double.NaN, ram1 ? "ram_1" : why.name().toLowerCase(Locale.ROOT));
        }
        // POW-10: a power our energy cannot pay for is lowered, not held. END-4 (D2) will be the
        // one rule that holds a shot we could pay for, and it holds where the shot leaves, in
        // fireIfGunTurned: every scan still makes its wave, which teaches the gun.
        // POW-18: against an opponent the table names, every shot is capped, after every rule above.
        // POW-32: where a config sets the cap lead, the cap does not hold while our energy leads the enemy's by that much.
        final double powerCap = !Double.isNaN(capLead) && in.energy() - e.energy() >= capLead ? Double.NaN : this.powerCap;
        if (!Double.isNaN(powerCap) && duelLike()) bulletPower = Math.min(bulletPower, powerCap);
        // POW-33: in a round whose enemy opened light (its first three shots average under 0.6), a second cap holds until our lead recovers.
        if (!Double.isNaN(loCap) && openShots >= 3 && openSum < 3 * LIGHT_OPENER && duelLike()
                && !(!Double.isNaN(loLead) && in.energy() - e.energy() >= loLead)) {
            bulletPower = Math.min(bulletPower, loCap);
        }
        // POW-19: against an opponent the table names, while our energy is high, never under its hard power (never
        // past the least power that kills): BeepBoop fires hard while its energy is high, light once it is low.
        if (!Double.isNaN(hardPower) && duelLike() && in.energy() >= hardEnergy) {
            bulletPower = Math.max(bulletPower, Double.isNaN(killPower) ? hardPower : Math.min(hardPower, killPower));
        }
        // POW-29: where a config sets the lead slope, the shot is never under a floor that rises with our energy lead
        // over the enemy, never past the least power that kills nor a POW-18 cap.
        if (!Double.isNaN(leadSlope) && duelLike()) {
            double floor = PowerPolicy.leadFloor(leadBase, leadSlope, in.energy(), e.energy());
            if (!Double.isNaN(killPower)) floor = Math.min(floor, killPower);
            if (!Double.isNaN(powerCap)) floor = Math.min(floor, powerCap);
            bulletPower = Math.max(bulletPower, floor);
        }
        // POW-34: while the enemy still holds the configured energy, the shot is never under the rich floor (never past
        // the least power that kills nor a POW-18 cap): what it holds is what our hits can still take.
        bulletPower = richFloor(bulletPower, in.energy(), e.energy(), killPower);
        // GUN-43: once the enemy has been silent for the configured ticks the shot goes at the idle power (never past the
        // least power that kills nor a POW-18 cap); the aim below then fires at the line.
        if (idleLine > 0 && duelLike() && idleNow(time)) {
            double ip = idlePower;
            if (!Double.isNaN(killPower)) ip = Math.min(ip, killPower);
            if (!Double.isNaN(powerCap)) ip = Math.min(ip, powerCap);
            bulletPower = Math.max(bulletPower, ip);
        }
        // POW-20: against an opponent the table names, while our energy is 20 or more, the power is scaled by its band's
        // multiplier (BeepBoop's power over ours there), kept within 0.1 to 3.0 and never raised past the least power
        // that kills nor past a POW-18 cap. Under 20 energy the endgame rules decide alone.
        if (powerBand != null && duelLike() && in.energy() >= 20) {
            double e0 = in.energy();
            double m = powerBand[e0 < 40 ? 0 : e0 < 60 ? 1 : e0 < 80 ? 2 : 3];
            double scaled = Math.max(0.1, Math.min(3.0, bulletPower * m));
            if (scaled > bulletPower && !Double.isNaN(killPower)) scaled = Math.max(bulletPower, Math.min(scaled, killPower));
            bulletPower = Double.isNaN(powerCap) ? scaled : Math.min(scaled, powerCap); // a POW-18 cap still holds
            // CONF-2: a config's floor stands over the band as over every older line: the band may raise the shot but
            // never takes it under the floor (which applyConfig holds at or under a cap, so the cap still holds).
            if (config.has(Knob.POW_FLOOR) && e0 >= hardEnergy) {
                bulletPower = Math.max(bulletPower, Double.isNaN(killPower) ? hardPower : Math.min(hardPower, killPower));
            }
        }
        // POW-34: a POW-20 band may scale the shot back down: the rich floor stands over it.
        bulletPower = richFloor(bulletPower, in.energy(), e.energy(), killPower);
        // POW-23: once this round has cost hardAt damage, the shot is capped (a config sets both).
        if (!Double.isNaN(hardCap) && enemiesTotal <= 1 && roundTaken >= hardAt) bulletPower = Math.min(bulletPower, hardCap);
        // POW-28: a rhythm shot is chosen here, before the aim, so the wave and the aim use its bullet speed.
        if (rhythmTiny > 0 && enemiesTotal <= 1 && rhythmCount % (rhythmTiny + 1) != 0) bulletPower = Math.min(bulletPower, 0.1);
        // GLIDE-1: a shot on a touch goes at full power.
        waveGliding = gliding;
        if (gliding) bulletPower = WallGlide.POWER;
        // GUN-44: every shot at the least power, whatever the rules above chose; GUN-45: at the spend power while
        // our energy is over the floor.
        if (baitOn) {
            bulletPower = baitPower(in.energy());
        }
        // POW-37: where a config line sets pow.lift, a planned power of 0.5 to 2.0 is raised, unless this robot has a power line
        // of its own, the race, a bait or rhythm plan or a ram plan chose the shot, or the energy lead is at risk.
        // Non-short-circuit '&' so the gate is one branch; every operand is a plain field read.
        if ((powerLift > 0) & duelLike() & !raceOn & !baitOn & !ram1 & Double.isNaN(powerCap) & Double.isNaN(hardPower)
                & (powerBand == null) & Double.isNaN(leadSlope) & (rhythmTiny <= 0) & (idleLine <= 0)
                & Double.isNaN(loCap) & Double.isNaN(hardCap) & !fullOff & !x5Power) {
            bulletPower = PowerPolicy.lifted(bulletPower, powerLift, in.energy(), e.energy(), killPower);
        }
        double payable = PowerPolicy.payable(bulletPower, in.energy());
        if (!Double.isNaN(payable)) bulletPower = payable;

        // Our gun wave: from us to the enemy at the power we would fire. Every scan makes
        // one; only those a real shot left from become firing waves, but all of them teach
        // the gun where the enemy went.
        lastGunWave = new Wave(e.name(), myPos, enemyPos,
            round, time, bulletPower,
            enemyHead, enemyVel, enemyVelocitySign,
            battleField, predictor);
        lastGunWave.setAccel(enemyAccel)
            .setDistance(e.distance())
            .setVchangeTime(enemyVchangeTime)
            .setDistanceLast8Ticks(eDl8)
            .setDistanceLast20Ticks(eDl20)
            .setDistanceLast40Ticks(eDl40)
            .setTicksSinceReversal(enemyTicksSinceReversal)
            .setTicksSinceBrake(enemyTicksSinceBrake)
            .setSpeedChange(enemySpeedChange)
            .setTicksThisWay(enemyTicksThisWay)
            .setDistanceLast12Ticks(enemyStateLog.getDisplacementDistance(enemyPos, time, 12))
            .setOrbitChanges40(enemyOrbitChanges40)
            .setTargetEnergy(e.energy())
            .setSourceEnergy(in.energy())
            .setGunHeat(in.gunHeat())
            .setEnemiesAlive(in.others())
            .setLastBulletFiredTime(lastRealBulletFireTime)
            .setShotsSinceHit(shotsSinceOurHit);
        lastGunWave.setWallDistances();
        gunWaveManager.addWave(lastGunWave);

        gunWaveManager.checkActiveWaves(time, enemyState,
            (w, bs) -> gunController.onWaveBreak(w, bs));
        checkGunSeed(time);

        // The enemy's possible wave: from the enemy to us, one per scan. Until a later scan's
        // energy drop says a bullet left from it, it is only a candidate, at the power of the
        // enemy's last detected shot (1.9 before the first).
        double guessPower = moveController.guessBulletPower();
        Wave moveWave = new Wave(e.name(), enemyPos, myPos,
            round, time, guessPower,
            myHead, myVel, myVelocitySign,
            battleField, predictor);
        moveWave.setAccel(myAccel)
            .setDistance(e.distance())
            .setVchangeTime(myVchangeTime)
            .setDistanceLast8Ticks(mDl8)
            .setDistanceLast20Ticks(mDl20)
            .setDistanceLast40Ticks(mDl40)
            .setTargetEnergy(in.energy())
            .setSourceEnergy(e.energy());
        // MOVE-97: only where the reversal-timed prior is on, so every other battle's waves stay as they were.
        if (surfMover.reversalTimingOn()) moveWave.setTicksSinceReversal(myTicksSinceReversal);
        moveWave.setWallDistances();
        // CROWD-6: with the danger crowd on, the wave carries what its inputs need of our last ticks.
        if (moveController.crowdBullets() >= 0) {
            moveController.tagCrowd(moveWave, time, myPos, myVel, enemyGunHeat(in).at(time) / in.gunCoolingRate());
        }
        // DODGE-1: what the simple aims read, only while the dodge is on (or RAM-20's shot model, which reads them too).
        if (moveController.shotDodger() != null || moveController.aimMembers() != null || ramEscape.learned() != null
                || moveController.crowdBullets() >= 0) {
            moveWave.aimStates = aimStates(time, myPos, myHead, myVel, enemyPos, enemyHead);
        }
        // MOVE-56: the mimic aims a shot from this tick with the history and geometry of the scan before;
        // then this scan's lateral velocity, seen from the enemy, joins its history.
        if (patternMimic != null) {
            if (!Double.isNaN(patternLastBearing)) {
                moveWave.patternMimic = patternMimic;
                moveWave.patternHistory = patternMimic.size();
                moveWave.patternBearing = patternLastBearing;
                moveWave.patternDistance = patternLastDistance;
            }
            double fromEnemy = DiaUtils.absoluteBearing(enemyPos, myPos);
            patternMimic.observe(myVel * Math.sin(myHead - fromEnemy));
            patternLastBearing = fromEnemy;
            patternLastDistance = e.distance();
        }
        // COPY-2: the wave's bullet as the bred copy fires it, aimed on this scan (its index in the copy's history).
        if (gunCopy != null) {
            moveWave.gunCopy = gunCopy;
            moveWave.copyIndex = gunCopy.size();
        }
        moveController.addWave(moveWave);

        // WAVE-1, WAVE-2: only the part of the drop the ledger can't explain is a shot.
        EnergyLedger.Reading reading = ledger.scan(time, e.energy(), enemyVel, enemyPos.x, enemyPos.y);
        if (reading.phantom()) stats.phantomWaves++;
        if (reading.hidden()) stats.hiddenShots++;
        // COPY-2: this scan, as the enemy saw us, joins the copy's history (with the power of a shot seen on it).
        if (gunCopy != null) {
            copyIndexByTime.put(time, gunCopy.size());
            gunCopy.tick(time);
            gunCopy.observe(round, myPos.x, myPos.y, myHead, myVel, enemyPos.x, enemyPos.y,
                reading.shot() ? reading.corrected() : 0);
        }
        // GUN-43: the same scan with the roles swapped (the enemy is the target, we are the gun) joins the pass gun.
        if (passGunOn && enemiesTotal <= 1) {
            if (passGun == null) {
                passGun = hadur117.core.physics.GunCopy.parse("pass;k=100;near=11;lag=1", battleField.width, battleField.height);
            }
            if (reading.shot()) passGun.ourShot();
            passIndexByTime.put(time, passGun.size());
            passGun.tick(time);
            passGun.observe(round, enemyPos.x, enemyPos.y, enemyHead, enemyVel, myPos.x, myPos.y, 0);
        }
        if (reading.shot()) {
            // The drop shows on the scan after the shot, so the bullet left on an earlier
            // tick: the latest movement wave from before this scan, back to the previous one,
            // becomes the firing wave, at the drop's power (which sets its speed).
            long fireTime = moveController.updateFiringWave(previousScanTime, time,
                reading.corrected(), reading.uncertain());
            stats.enemyShotsDetected++;
            // SHIELD-5: a shot whose wall hit was inferred on the same interval has no sure power.
            if (shield != null) {
                long shieldFire = shield.resolveFireTime(fireTime, previousScanTime, time);
                if (reading.uncertain()) {
                    // SHIELD-14: with the wall switch, an uncertain shot still builds a wave, at the ledger's guess.
                    if (shield.design().wall) shield.onEnemyShot(shieldFire, reading.guess(), true);
                    else shield.onEnemyFired();
                }
                else shield.onEnemyShot(shieldFire, reading.corrected());
            }
            // END-4: the smallest bullet the enemy has fired this battle.
            if (Double.isNaN(smallestEnemyPower) || reading.corrected() < smallestEnemyPower) {
                smallestEnemyPower = reading.corrected();
            }
            enemyGunHeat(in).shot(fireTime, reading.corrected());
            // COPY-2: a copy that learns from shots learns this one's wave, from the scan it was aimed on.
            if (gunCopy != null) {
                Integer at = copyIndexByTime.get(fireTime);
                if (at != null) gunCopy.shot(at, reading.corrected());
            }
            roundEnemyShot = fireTime;
            if (openShots < 3) { openShots++; openSum += reading.corrected(); }
            // RAM-5: the escape keeps each shot, aimed at us as we were the tick before it left; a
            // shot from before the logs begin (the round's first scans) has no such state and is left out.
            if (duelOnly(MoveDesign.RAM_BREAK, enemiesTotal)) {
                RobotState aimedAt = myStateLog.getState(fireTime - 1);
                RobotState from = enemyStateLog.getState(fireTime);
                if (aimedAt != null && from != null) {
                    // RAM-20: with the learned model on, the firing wave's simple aims give the shot its rays.
                    Wave fired = ramEscape.learned() == null ? null : moveController.lastFiringWave();
                    ramEscape.onEnemyShot(fireTime, from.location.x, from.location.y, reading.corrected(), aimedAt,
                        fired == null ? null : fired.simpleAims());
                }
            }
            if (folder != null) folder.enemyShot(e.distance(), reading.corrected(), myVel != 0);
            // EW,round,tick,waveId,fireTick,rawDrop,correctedDrop,power,distance: the wave is
            // named by its fire tick, and its power is the corrected drop.
            telemetry.emit(String.format(Locale.ROOT,
                "EW,%d,%d,%d,%d,%.4f,%.4f,%.4f,%.1f", round, time, fireTime, fireTime,
                reading.raw(), reading.corrected(), reading.corrected(), e.distance()));
        } else if (shield != null && shield.tiny() && !reading.uncertain()
                && reading.corrected() >= TINY_SHOT_MIN && reading.corrected() < EnergyLedger.MIN_SHOT - 1e-6) {
            // SHIELD-33: a drop under 0.1 the ledger cannot explain is a bullet fired from under 0.1
            // energy's worth; shield mode alone gets a wave for it (the surf and the ledger never see it).
            shield.onEnemyShot(previousScanTime, reading.corrected());
        }

        // The radar lock: turn twice the angle to the enemy, so the radar overshoots and its
        // sweep crosses the enemy again next tick wherever it has moved.
        radarLock = Angles.normalRelativeAngle(absBearing - in.radarHeading()) * radarGain;

        prevEnemyVelocity = enemyVel;
        prevMyVelocity = myVel;
    }

    /** ADAPT-3: a few seed samples a tick, so no one tick pays for the whole seed. */
    public void replaySeeds() {
        if (seedLoader != null) {
            seedsReplayed += seedLoader.step();
            if (seedLoader.done()) seedLoader = null;
        }
    }

    /**
     * The Duel's main body, once its opponent has been scanned; before that it only spins the
     * radar. TIME-1: the computation level sets how much of it runs (k shared out,
     * virtual guns, waves surfed and go-to surfing).
     *
     * @param in the tick's input
     * @param orders where the orders go
     * @param level the tick budget's level as it stands after the tick's events
     * @param mayFire WEAVE-3: whether a shot may leave this tick
     */
    public void drive(BotInput in, BotOrders.Builder orders, int level, boolean mayFire) {
        shieldDrove = false;
        // The lock a scan asked for this tick, where the scan used to write it.
        if (!Double.isNaN(radarLock)) orders.turnRadarRight(radarLock);
        if (lastGunWave == null) {
            // Nothing scanned yet (or duel tracking just reset): spin the radar to find it.
            orders.turnRadarRight(Double.POSITIVE_INFINITY);
            return;
        }
        gunController.setKShare(TickBudget.kShare(level));
        moveController.setKShare(TickBudget.kShare(level));
        // SHIELD-5, SHIELD-6: on a listed opponent the shield drives body and gun until it is left.
        shieldDrove = shield != null && shield.active() && shieldDrive(in, orders, level, mayFire);
        if (shieldDrove) return;
        // GHOST-1: against an opponent whose config line sets mov.ghost, the wall-bump drive holds body and gun.
        if (ghostOn && enemiesTotal <= 1 && ghostDrive(in, orders, mayFire)) return;
        // MATCH-1, MATCH-2: in a duel the guns already favour us, the route's shadow aim is
        // left out; it was built for the opponents that out-hit us.
        updateMatchup(in.time());
        // GLIDE-1: while the glide drives, a shot leaves only on a touch. An aim queued for the other kind of shot
        // (the glide has just taken hold, or let go) is not fired.
        wallGlide.setLeft(lastEnemyEnergy);
        gliding = glideOn && pathMoverOn && enemiesTotal <= 1 && lastEnemyState != null && lastEnemyEnergy > 0
            && moveController.crowdBullets() >= 0 && endgame != Endgame.State.RAM && !mirrorActive && !ramEscaping && stopAndGo == null && !baitOn
            && wallGlide.engage(currentState(in), in.energy(), lastEnemyState.location);
        double gunHeat = aimAndFire(in, orders, TickBudget.virtualGuns(level),
            TickBudget.shadowAim(level) && (!matchWon || spanCoverOn), mayFire && gliding == aimGliding && (!gliding || wallGlide.canTouch(currentState(in))));
        aimGliding = waveGliding;
        // Break the enemy waves that have passed us, before the policies read their outcomes.
        moveController.checkWaves(in.time(), in.location());
        checkSurfSeed(in.time());
        checkDistance(in, gunHeat);
        moveController.updateShadows(in.time());
        // MOVE-8: the plan is republished by the surf on each tick it drives.
        moveController.clearPlan();
        // MOVE-46: against the opponents the table names, a disabled enemy is rammed only once none
        // of its waves can still reach us; until then the surf keeps dodging its last bullets. A
        // disabled enemy fires no more, so MOVE-11's provisional wave is dropped first: only real
        // waves hold the ram.
        if (ramWaitOn && endgame == Endgame.State.RAM) moveController.setProvisionalReady(false, in.time());
        boolean wavesInAir = ramWaitOn
            && moveController.findSurfableWave(0, currentState(in)) != null;
        // MOVE-75: the latch reads every tick, so a tick another drive takes still releases it.
        boolean clinchOn = duelOnly(MoveDesign.CLINCH_BREAK, enemiesTotal) && lastEnemyLocation != null
            && clinchBreak.update(in.location().distance(lastEnemyLocation));
        // MOVE-78: against a listed charger the contact slide drives before the ram escape.
        boolean slideOn = contactSlideOn && lastEnemyLocation != null
            && contactSlide.update(in.location().distance(lastEnemyLocation));
        if (endgame == Endgame.State.RAM && !wavesInAir) {
            surfMover.ram(orders, currentState(in), lastEnemyLocation);
        } else if (mirrorActive) {
            // MIR-1: a planned path, so the gun knows where the mirror image will be. It
            // comes first: a mirror bot heading for our reflection can read as a charge,
            // but the plan keeps it at least twice the centre margin away.
            mirrorDrive.move(orders, currentState(in));
        } else if (slideOn) {
            // MOVE-78: in contact with a listed charger the ram escape holds us against it (still 30% of contact
            // ticks, episodes past 20 ticks); slide out sideways and hand back once clear.
            contactSlide.move(orders, currentState(in), lastEnemyLocation);
        } else if (ramEscaping && lastEnemyState != null) {
            // RAM-2: a charging rammer is kept out, not surfed or orbited.
            // DODGE-6: the planner drives first while it has the rammer's gun (it dodges and keeps away
            // at once); the escape takes every tick the planner declines.
            boolean planned = false;
            if (dodgePlanOn && ShotDodgePlanner.KEEP_AWAY && shotDodger.planActive()) {
                surfMover.setDodgeEnemy(lastEnemyState);
                planned = surfMover.tryDodgePlan(orders, currentState(in), moveController, TickBudget.goToAllowed(level));
            }
            // RAM-41: close in, the near drive takes the tick where a line sets it and the crowd is on.
            if (!planned && ramNear > 0 && currentState(in).location.distance(lastEnemyState.location) < ramNear) {
                moveController.setProvisionalReady(false, in.time());
                moveController.lockTick(in.time(), false);
                int ready = (int) Math.ceil(enemyGunHeat(in).at(in.time()) / in.gunCoolingRate() - 1e-9);
                planned = nearDrive.move(orders, currentState(in), moveController, lastEnemyState, ready,
                    Math.max(0.1, Math.min(moveController.guessBulletPower(), lastEnemyEnergy)));
                if (planned) stats.ramEscapeTicks++;
            }
            if (!planned) {
                stats.ramEscapeTicks++;
                ramEscape.setReady((int) Math.ceil(enemyGunHeat(in).at(in.time()) / in.gunCoolingRate() - 1e-9));
                ramEscape.move(orders, currentState(in), lastEnemyState, duelOnly(MoveDesign.RAM_BREAK, enemiesTotal));
            }
        } else if (clinchOn) {
            // MOVE-75: touching the enemy, nothing can be dodged; leave on the heading that ends furthest from it.
            clinchBreak.move(orders, currentState(in), lastEnemyLocation);
        } else if (stopAndGo != null) {
            // POISON-1: stop while the enemy's gun cools, go once it has fired; the waves still teach the views.
            stopAndGo.move(orders, currentState(in), lastEnemyLocation, enemyGunHeat(in).at(in.time()),
                in.gunCoolingRate(), roundEnemyShot);
        } else {
            // MOVE-11: the enemy's gun is cool by now or next tick, and the wave it will leave is surfed too.
            // MOVE-28: an opponent the table names gets heatjit (the gun-heat wave, no hold).
            moveController.setProvisionalHold(MoveDesign.HEAT_HOLD && !heatJitOn && heatKnob != 1 && heatKnob < 3);
            double enemyHeat = enemyGunHeat(in).at(in.time());
            boolean shotComing = (MoveDesign.HEAT_WAVE || heatJitOn || heatKnob > 0) && enemyHeat <= in.gunCoolingRate();
            moveController.setProvisionalReady(shotComing, in.time());
            // Form 4 waits for the enemy's first shot of the round, as a shot not yet seen has no power to go by.
            if (heatKnob == 4 && roundEnemyShot == Long.MIN_VALUE) {
                shotComing = false;
                moveController.setProvisionalReady(false, in.time());
            }
            if (shotComing && heatKnob >= 3 && lastEnemyState != null && lastEnemyEnergy > 0) {
                // The shot leaves on the tick the gun is cool: now, or a tick on from where the enemy will be then.
                boolean next = enemyHeat > 1e-4;
                Point2D.Double from = lastEnemyState.location;
                if (next) {
                    from = battleField.translateToField(DiaUtils.project(from, lastEnemyState.heading, lastEnemyState.velocity));
                }
                moveController.setProvisionalShot(from, in.time() + (next ? 1 : 0),
                    Math.max(0.1, Math.min(moveController.guessBulletPower(), lastEnemyEnergy)), heatKnob == 4);
            }
            if (dodgePlanOn) surfMover.setDodgeEnemy(lastEnemyState);
            moveController.lockTick(in.time(), false);
            Point2D.Double centre = orbitCentre();
            if (gliding && lastRealBulletFireTime == in.time() && gunHeat > in.gunHeat()) {
                wallGlide.touch(orders, currentState(in), pathMover, moveController);
            } else if (gliding) {
                wallGlide.move(orders, currentState(in), (int) Math.ceil(gunHeat / in.gunCoolingRate() - 1e-9), pathMover,
                    moveController, lastEnemyState);
            } else if (pathMoverOn && lastEnemyState != null && moveController.crowdBullets() >= 0) {
                // CROWD-17: the path mover takes the tick.
                pathMover.setWantedDistance(surfMover.desiredDistance());
                pathMover.move(orders, currentState(in), moveController, lastEnemyState);
            } else {
                surfMover.move(orders, currentState(in), moveController, centre,
                    wavesAhead > 0 && level < 1 ? wavesAhead : TickBudget.wavesToSurf(level), TickBudget.goToAllowed(level));
            }
            // AES-1: the decision records the surf made this tick (none unless the switch is on).
            for (String r : surfMover.drainAesRecords()) {
                telemetry.emit("AES," + round + "," + in.time() + "," + r);
            }
            // ORACLE-1: the views' neighbours the surf recorded this tick (none unless the switch is on).
            for (String r : surfMover.drainOracleRecords()) {
                telemetry.emit("ORC," + round + "," + in.time() + "," + r);
            }
            // SKEY-1: the waves' surf keys the surf recorded this tick (none unless the switch is on).
            for (String r : surfMover.drainSurfKeyRecords()) {
                telemetry.emit("SKN," + round + "," + in.time() + "," + r);
            }
        }
        // GUN-7: the next aim may read this plan, one tick on, if the surf published one.
        if (!moveController.planIntervals().isEmpty()) planTime = in.time();
        // RADAR-1: no scan this tick or the one before, so the lock has lost it.
        if (in.time() - lastScanTime > reacquireAfter) reacquire(in, orders);
    }

    /**
     * DODGE-1: records this tick's state and returns the states of this tick and the ticks
     * before it that the simple aims read (null for a tick with no scan).
     */
    private double[][] aimStates(long time, Point2D.Double myPos, double myHead, double myVel,
                                 Point2D.Double enemyPos, double enemyHead) {
        int slot = (int) (time % SimpleAims.LAGS);
        // A scan on tick 0 has no tick before it: floorMod keeps the slot in the ring.
        int prev = (int) Math.floorMod(time - 1, (long) SimpleAims.LAGS);
        double turn = time > 0 && aimRingTime[prev] == time - 1
            ? Angles.normalRelativeAngle(myHead - aimRing[prev][2]) : 0;
        aimVelocities[aimVelocityCount % AIM_AVERAGE_TICKS] = myVel;
        aimVelocityCount++;
        int n = Math.min(aimVelocityCount, AIM_AVERAGE_TICKS);
        double sum = 0;
        for (int i = 0; i < n; i++) sum += aimVelocities[i];
        aimRing[slot] = new double[] {myPos.x, myPos.y, myHead, myVel, turn, sum / n, enemyPos.x, enemyPos.y,
            enemyHead};
        aimRingTime[slot] = time;
        double[][] states = new double[SimpleAims.LAGS][];
        for (int lag = 0; lag < SimpleAims.LAGS; lag++) {
            long t = time - lag;
            if (t < 0) continue;
            int k = (int) (t % SimpleAims.LAGS);
            if (aimRingTime[k] == t) states[lag] = aimRing[k];
        }
        return states;
    }

    /** SHIELD-33: the smallest unexplained drop read as a sub-0.1 shot. */
    static final double TINY_SHOT_MIN = 0.005;

    /** A duel-only move switch: in effect only in a duel; melee and team endgames play as with it off. */
    static boolean duelOnly(boolean switchOn, int enemiesTotal) {
        return switchOn && enemiesTotal <= 1;
    }

    /**
     * DODGE-2: the simple aim the enemy's gun fires, counted across the battle's rounds like the
     * gun classifier; the surf asks it only when DODGE-3 turns it on for this opponent.
     */
    private final ShotDodger shotDodger = new ShotDodger();
    /** DODGE-6: whether the shot-dodge planner is on against this opponent. */
    private boolean dodgePlanOn;
    /** MOVE-28: the table names this opponent for stop-and-start. */
    private boolean heatJitOn;
    /** MOVE-11: the gun-heat wave by setting: 0 off, 1 afresh each tick, 2 held, 3 a wave of its own for the predicted shot, 4 that wave priced by the bullet-taught members alone. */
    private int heatKnob;
    /** MOVE-44: the table names this opponent for velocity jitter. */
    private boolean velJitterOn;
    /** MOVE-47: the surf's steady orbit is on against this opponent. */
    private boolean steadyOrbitOn;
    /** MOVE-78: whether the duel slides out of contact with this opponent before the ram escape drives. */
    private boolean contactSlideOn;
    /** MOVE-45: the table names this opponent for speed-band jitter. */
    private boolean speedBandOn;
    /** MOVE-46: whether the ram on a disabled enemy waits for its last waves this battle. */
    private boolean ramWaitOn;
    /** RAM-15: whether the table names this opponent for the slow-charger flee. */
    private boolean ramFleeOn;
    /** RAM-15: whether the flee is on this tick (starts inside {@link #FLEE_START}, ends past {@link #FLEE_RELEASE}). */
    private boolean fleeing;
    /** RAM-15: the range, in px, inside which a closing named charger starts the flee. */
    static final double FLEE_START = 200;
    /** RAM-15: the enemy's own closing speed, px/tick, that starts the flee. */
    static final double FLEE_RATE = 2.0;
    /** RAM-15: the range, in px, beyond which the flee stops. */
    static final double FLEE_RELEASE = 300;
    /** MOVE-32: the table turned the flattener views on for this opponent. */
    private boolean flatOn;
    /** MIR-2: the table turned MIR-1 off for this opponent. */
    private boolean mirrorOff;
    /** MOVE-34: whether the table put the learning-gun mimics among the aim members for this opponent. */
    private boolean mimicOn;
    /** MOVE-56: the pattern-matcher mimic, null unless the table names the opponent. */
    private PatternMimic patternMimic;
    /** COPY-2: the bred copy of the enemy's gun the table names; null when off. */
    private hadur117.core.physics.GunCopy gunCopy;

    /** GUN-43: the pass rule as our own gun (knob gun.pass); null until the first duel scan with the knob on. */
    private hadur117.core.physics.GunCopy passGun;
    private boolean passGunOn;
    /** GUN-43: the pass gun's history index of each recent scan, by tick. */
    private final java.util.LinkedHashMap<Long, Integer> passIndexByTime = new java.util.LinkedHashMap<Long, Integer>() {
        @Override
        protected boolean removeEldestEntry(java.util.Map.Entry<Long, Integer> eldest) {
            return size() > 160;
        }
    };
    /** GUN-43: our bullets in the air the pass gun is learning: {scan index, heading, power}. */
    private final java.util.ArrayList<double[]> passShots = new java.util.ArrayList<>();

    /**
     * GUN-43: one of our bullets is gone. With {@code spoil} (it hit the enemy or met a bullet) the pass gun does
     * not learn its wave; a miss only drops the record, so the list holds the bullets in the air alone.
     */
    private void passShotGone(double heading, double power, boolean spoil) {
        if (passGun == null) return;
        for (int i = 0; i < passShots.size(); i++) {
            double[] b = passShots.get(i);
            if (Math.abs(Angles.normalRelativeAngle(b[1] - heading)) < 1e-6 && Math.abs(b[2] - power) < 1e-6) {
                if (spoil) passGun.spoil((int) b[0]);
                passShots.remove(i);
                return;
            }
        }
    }

    /** COPY-3: tells the gun copy that this wave's bullet hit us or met ours. */
    private void spoilCopy(Wave wave) {
        if (gunCopy == null) return;
        Integer at = copyIndexByTime.get(wave.fireTime);
        if (at != null) gunCopy.spoil(at);
    }
    /** COPY-2: the copy's history index of each recent scan, by tick. */
    private final java.util.LinkedHashMap<Long, Integer> copyIndexByTime = new java.util.LinkedHashMap<Long, Integer>() {
        @Override
        protected boolean removeEldestEntry(java.util.Map.Entry<Long, Integer> eldest) {
            // COPY-3: long enough for the slowest bullet across the field, so a late hit still finds its scan.
            return size() > 160;
        }
    };
    /** MOVE-67: whether the table put the simple aim members at weight 1.0 for this opponent. */
    private boolean aimWeightOn;
    /** MOVE-91: the simple-gun detector, for the battle; null with the switch off. */
    private final SimpleAimLock simpleAimLock = MoveDesign.SIMPLE_LOCK ? new SimpleAimLock() : null;
    /** MOVE-91: bullet damage we dealt and took this battle, for the lock's dominance gate. */
    private double lockDealt;
    private double lockTaken;
    /** POW-23: bullet damage taken this round. */
    private double roundTaken;
    /** PLAN-1: the round win rate of a plan that is working, and of one that is not, for the count. */
    private static final double PLAN_GOOD = 0.6;
    private static final double PLAN_BAD = 0.3;
    /** PLAN-1: the most plan changes a battle makes. */
    private static final int PLAN_SWITCHES = 2;
    private double planH;
    private int planSwitchesLeft;
    /** POW-23: the cap on the power once this round has cost {@link #hardAt} damage; NaN is off. */
    private double hardCap = Double.NaN;
    /** POW-23: the damage a round must have cost before {@link #hardCap} holds. */
    private double hardAt = 40;
    /**
     * MOVE-71: the head-on floor's share against the opponents the table names: about the share of
     * their shots that the five head-on shooters of the B1 forensic fire head-on (44-53%).
     */
    static final double HEAD_ON_FLOOR_SHARE = 0.5;
    /** MOVE-56: the enemy's bearing to us and distance on the last scan, the tick its gun aimed a shot fired now. */
    private double patternLastBearing = Double.NaN;
    private double patternLastDistance = Double.NaN;
    /** POW-15: whether the table turned the full-power rules off for this opponent. */
    private boolean fullOff;
    /** POW-16: whether the table holds the duel's shots to x.x5 powers for this opponent. */
    private boolean x5Power;
    /** POW-17: the table names this opponent for the energy-race power pick. */
    private boolean racePower;
    /** POW-36: the race picks each duel shot's power from the gun's own hit chance for it (pow.value). */
    private boolean valuePower;
    /** POW-36: pow.value-hold; the race may hold a shot. */
    private boolean valueHold;
    /** POW-37: the raise on a planned power in 0.5 to 2.0 (0 when no config line sets pow.lift). */
    private double powerLift;
    private boolean raceHold;
    private int raceHoldTicks;
    static final int RACE_HOLD_MAX = 40;
    /** POW-36: the gun's chance feeds the race only inside this distance, px. */
    static final double VALUE_CHANCE_RANGE = 350;
    /** POW-36: pow.value-hold on for an opponent whose config does not set it; off, a test build flips it. */
    static final boolean VALUE_HOLD_DEFAULT = false;
    /** POW-36: whether pow.value is on for an opponent whose config does not set it. Off; a test build flips it to play the rule field-wide. */
    static final boolean VALUE_POWER_DEFAULT = false;
    /**
     * MEND-6: this battle is a melee off a team, set once by the core: its final duel (after the
     * hand-off) takes its power from the energy race, deciding from the race's priors at once.
     * A duel and a team never set it.
     */
    /**
     * MEND-7 (off): the score the melee final duel's energy race plays for. 80 is POW-17's own prize and what ships;
     * a melee's last duel pays about 140 for the round, so the arm mswing sets 150. Melee only: a 1v1 battle and a
     * team never reach {@link #meleeCharter}.
     */
    public static final double ENDGAME_RACE_SWING = 80.0;

    /**
     * POW-35: whether the energy race of POW-17 starts by itself in a 1v1: from round {@link #AUTO_RACE_ROUND} (the
     * fourth), once {@link #AUTO_RACE_SHOTS} of our shots have resolved, while fewer than 1 in 8 of them hit. Off
     * ({@code false}) as shipped; the arm {@code raceauto} (suffix {@code rg}) sets it. A race-power line still starts
     * the race for its opponent from 8 resolved shots a side.
     */
    public static final boolean AUTO_RACE = false;
    /** POW-35: the first round (0-based) the automatic race may start. */
    static final int AUTO_RACE_ROUND = 3;
    /** POW-35: our resolved shots needed before the hit rate decides. */
    static final double AUTO_RACE_SHOTS = 40;

    /**
     * POW-35: the automatic race start.
     *
     * @param on whether the switch is on
     * @param enemiesTotal the opponents at the battle's start
     * @param round the round, from 0
     * @param shots our resolved shots against this opponent
     * @param hits our hits among them
     * @return true in a 1v1, from the fourth round, with enough shots and under 1 in 8 of them hitting
     */
    public static boolean autoRaceStart(boolean on, int enemiesTotal, int round, double shots, double hits) {
        return on && enemiesTotal <= 1 && round >= AUTO_RACE_ROUND && shots >= AUTO_RACE_SHOTS && hits * 8 < shots;
    }

    /**
     * MEND-17: the wall smoothing's reach, px, the surf holds in a melee's final duel (the duel's own is 160); 0 leaves
     * it. The arm {@code mendwall} (suffix {@code wd}) sets 220.
     */
    public static final double MEND_WALL_STICK = 0.0;

    /**
     * MEND-18: the neighbours the duel's gun averages over in a melee's final duel; 0 keeps the gun's own. The duel
     * starts with a few shots of data of its own, so far-offset peaks rest on little; a wider average is the test.
     * The arm {@code mendk} (suffix {@code wk}) sets 200, the arm {@code mendd} (suffix {@code wm}) raises the data
     * threshold to 20.
     */
    public static final int MEND_GUN_K = 0;

    /** MEND-18: the points the duel's gun needs before it aims by its data in a melee's final duel; 0 keeps its own. */
    public static final int MEND_GUN_DATA_MIN = 0;

    /** MEND-18: whether the final duel's gun settings are in force, so the next round's start gives them back. */
    private boolean meleeGunSet;

    /** MEND-17: the surf's own wall smoothing reach, kept so a later round's duel with several opponents gets it back. */
    private double baseWallStick = Double.NaN;

    private boolean meleeCharter;
    /** RAM-11: whether this opponent has a {@code ram-circ:} line. */
    private boolean ramCirc;
    /** RAM-14: whether this opponent has a {@code ram-heavy:} line. */
    private boolean ramHeavy;
    /** RAM-17: whether this opponent has a {@code ram-fan:} line. */
    private boolean ramFan;
    /** RAM-18: whether this opponent has a {@code ram-bend:} line. */
    private boolean ramBend;
    /** RAM-20: whether this opponent has a {@code ram-learn:} line. */
    private boolean ramLearn;
    /** POW-28: ticks to hold fire after a heavy shot, 0 off. */
    private int baitTicks;
    /** POW-28: time of our last normal-fire heavy shot this round (0 none); shield and wall-bump shots never set it. */
    private long lastNormalHeavyFireTime;
    /** POW-28: tiny shots that follow each normal shot, 0 off. */
    private int rhythmTiny;
    /** POW-28: shots fired, for the rhythm. */
    private int rhythmCount;
    /** RAM-21: whether this opponent has a {@code ram-known:} line. */
    private boolean ramKnown;
    /** POW-18: the cap the table sets on our power against this opponent, NaN for none. */
    private double powerCap = Double.NaN;
    private double capLead = Double.NaN;
    /** POW-33: the light-opener cap, its lead lift, and this round's first three enemy shot powers. */
    private static final double LIGHT_OPENER = 0.6;
    private double loCap = Double.NaN;
    private double loLead = Double.NaN;
    private int openShots;
    private double openSum;
    /**
     * POW-18: the most the duel fires at an opponent the table names with a power-cap line. In a
     * long war of low-power shots where both guns hit about one bullet in eight, a heavier shot
     * of ours is dodged more often than a light one, so it returns less energy than it costs.
     */
    public static final double CAP_POWER = 0.2;
    /** POW-18: the softer cap of a power-cap5 line, for a robot where 0.2 starves the gun. */
    public static final double CAP_POWER_HALF = 0.5;
    /** POW-19: the hard-fire floor and the energy it needs. */
    public static final double HARD_POWER = 0.6;
    public static final double HARD_ENERGY = 60.0;
    private double hardPower = Double.NaN;
    /** CONF-2: the energy POW-19's floor needs against this opponent ({@link #HARD_ENERGY} unless its config sets it). */
    private double hardEnergy = HARD_ENERGY;
    /** POW-29: the lead-linked floor's slope (NaN: off) and its base. */
    private double leadSlope = Double.NaN;
    private double leadBase = 0.1;
    /**
     * POW-34: the shot raised to the rich floor while the enemy holds {@link #richEnergy} (never past the least power
     * that kills, a POW-18 cap, or the POW-33 light-opener cap while that holds).
     */
    private double richFloor(double power, double ownEnergy, double enemyEnergy, double killPower) {
        if (Double.isNaN(richPower) || !duelLike() || enemyEnergy < richEnergy) return power;
        double floor = richPower;
        if (!Double.isNaN(killPower)) floor = Math.min(floor, killPower);
        if (!Double.isNaN(powerCap)) floor = Math.min(floor, powerCap);
        if (!Double.isNaN(loCap) && openShots >= 3 && openSum < 3 * LIGHT_OPENER
                && !(!Double.isNaN(loLead) && ownEnergy - enemyEnergy >= loLead)) {
            floor = Math.min(floor, loCap);
        }
        return Math.max(power, floor);
    }

    /** POW-34: the floor while the enemy holds {@link #richEnergy} (NaN: off) and its energy threshold. */
    private double richPower = Double.NaN;
    private double richEnergy = 50;
    /** GUN-43: ticks of enemy silence after which we aim at the line (0 = off), and the power then. */
    private int idleLine = 0;
    /** GUN-45: our energy above which the bait shoots at the spend power (off when 0). */
    private double baitFloor = 0;
    /** GUN-45: the bait's power above the floor. */
    private double baitSpend = 1.0;
    /** GUN-46: ticks without bullet damage after which the bait pokes (off when 0). */
    private int baitPoke = 0;
    /** GUN-46: the last tick a bullet did damage either way this round. */
    private long baitDamageTime = 0;
    /** GUN-46: the side the next poke is laid to. */
    private int baitPokeSide = 1;
    /** GUN-46: spend shots go wide of the enemy, and only once the first round's shield trial is over. */
    private boolean baitDump = false;

    /** GUN-44, GUN-45: the bait's shot power at our energy. */
    private double baitPower(double energy) {
        return baitSpending(energy) ? baitSpend : Rules.MIN_BULLET_POWER;
    }

    /** GUN-45, GUN-46: whether the bait's next shot spends (over the floor; with dumping, never in the first round's trial). */
    private boolean baitSpending(double energy) {
        return baitFloor > 0 && energy > baitFloor && !(baitDump && round == 0 && lastScanTime <= 40);
    }

    /** GUN-44: the first round's ticks in which a shield still learning the bait is not judged on it. */
    private static final long BAIT_LEARN_TICKS = 400;
    /** GUN-44: the latest resolved bullets the bait is judged on. */
    private static final int BAIT_WINDOW = 20;
    /** GUN-44: the fates of those bullets, true where one was shot down, as a ring. */
    private final boolean[] baitFates = new boolean[BAIT_WINDOW];
    private int baitSize;
    private int baitNext;
    private int baitIntercepts;
    /** GUN-44: the least power at the line, every shot, with no anti-shield offset. */
    private boolean baitOn = false;
    /** GUN-44: set for the battle once a round has passed without the enemy found shooting our bullets down. */
    private boolean baitDropped = false;
    private double idlePower = 1.5;

    /**
     * GUN-44: the bait is dropped for the battle once fewer than a quarter of our last 20 resolved bullets were shot
     * down, so a shield that has stopped reading it (or never did) is fought with the opponent's other lines. Not
     * judged in the first round's first {@link #BAIT_LEARN_TICKS} ticks, while a shield is still learning the shot.
     */
    private void baitFate(boolean intercepted) {
        if (baitSize == BAIT_WINDOW && baitFates[baitNext]) baitIntercepts--;
        baitFates[baitNext] = intercepted;
        if (intercepted) baitIntercepts++;
        baitNext = (baitNext + 1) % BAIT_WINDOW;
        if (baitSize < BAIT_WINDOW) baitSize++;
        if (baitOn && (round >= 1 || lastScanTime >= BAIT_LEARN_TICKS)
                && baitSize == BAIT_WINDOW && 4 * baitIntercepts < BAIT_WINDOW) {
            baitOn = false;
            baitDropped = true;
        }
    }

    /** GUN-43: whether the enemy has not fired for {@code idleLine} ticks (a round with no enemy shot yet counts). */
    private boolean idleNow(long now) {
        return idleLine > 0 && (roundEnemyShot == Long.MIN_VALUE || now - roundEnemyShot >= idleLine);
    }
    /** CONF-1: this duel opponent's config line; {@link OpponentConfig#NONE} for none, and always off a duel. */
    private OpponentConfig config = OpponentConfig.NONE;
    /** CONF-2: the scans missed before the radar sweeps to find the enemy (1 unless the config sets it). */
    private int reacquireAfter = 1;
    /** CONF-2: the stop-and-go prefire in force, 0 for none (for tests). */
    private int stopGoTicks;
    /** CONF-2: the distance controller's band (DistancePolicy's own unless the config sets it). */
    private double distMin = DistancePolicy.FLOOR;
    private double distMax = DistancePolicy.CEILING;

    /** A distance controller from the opening's distance, held in the config's band. */
    private DistancePolicy newDistance(double start) {
        DistancePolicy d = new DistancePolicy(start);
        d.setBand(distMin, distMax);
        return d;
    }

    /** CONF-2: how many times the angle to the enemy the radar lock turns ({@link #RADAR_LOCK} unless the config sets it). */
    private double radarGain = RADAR_LOCK;
    /** CONF-2: POW-5's range and cap and POW-3's range for this opponent (the policy's own values unless a config sets them). */
    private double farRange = PowerPolicy.POW_5_RANGE;
    private double farCap = PowerPolicy.POW_5_CAP;
    private double fullRange = PowerPolicy.POW_3_RANGE;
    private double ourRate = PowerPolicy.OUR_RATE;
    private double theirRate = PowerPolicy.THEIR_RATE;
    private double closeRange = GunController.CLOSE_RANGE;
    private double closePower = GunController.CLOSE_POWER;
    private int gunK = MainGun.K_SIZE;
    private int gunKDiv = MainGun.K_DIVISOR;
    private int gunDataMin = GunController.DATA_THRESHOLD;
    /** The radar lock's turn, in angles to the enemy: twice, so the sweep crosses it again next tick wherever it moved. */
    static final double RADAR_LOCK = 2.0;
    /** CONF-2: RAM-15's three numbers against this opponent (the constants unless its config sets them). */
    private double fleeStart = FLEE_START;
    private double fleeRate = FLEE_RATE;
    private double fleeRelease = FLEE_RELEASE;
    /** POW-20: the power-band multipliers for this opponent, or null. */
    private double[] powerBand;
    /** CONF-2: END-1's enemy-energy ceiling and our-energy floor for this opponent. */
    private double finishAt = Endgame.FINISH_ENEMY_ENERGY;
    private double finishNeed = Endgame.FINISH_OUR_ENERGY;
    /** DIST-4: this duel opponent's pinned surf distance in px, or NaN. */
    private double distPin = Double.NaN;
    /** MOVE-79: whether {@link #distPin} is a hard pin (dist-pin-hard: line). */
    private boolean distPinHard;
    /** POW-21: the least gap between real shots against this opponent, in ticks; 0 for none. */
    private int fireGap;
    /** GHOST-1: whether the wall-bump drive holds body and gun against this opponent. */
    private boolean ghostOn;
    /** PLAN-1: the round-result count that changes plan (twice at most), or null when the line sets no threshold. */
    private PlanSwitch planSwitch;
    /** PLAN-1: whether the line's plan is the energy-race power. */
    private boolean planRace;
    /** PLAN-1: whether the line's plan (the race power) is the one being played now. */
    private boolean planOnLine;
    /** PLAN-1: whether the round just ended was won. */
    private boolean lastRoundWon;
    /** PLAN-1: whether the round just ended was a draw, which is neither a win nor a loss for the count. */
    private boolean lastRoundDraw;
    /** TMODE-67: the table the last member of a team reads its config line from (null: none). */
    private ShieldList teamLines;
    /** TMODE-67: whether the team's last member is dueling the last enemy now, so the config line is applied. */
    private boolean teamEndOn;
    private String teamEndName;
    private int onePhaseRound = -1;

    /** Whether shield mode gave this tick's orders. */
    private boolean shieldDrove;
    private final GhostDrive ghost = new GhostDrive();
    /** GUN-30: whether the duel gun mixes its main and anti-surfer guns against this opponent. */
    private boolean gunMixOn;
    /** MOVE-90: the opponent's table names it for a flattener held on only while the fire gap holds our shot. */
    private boolean holdFlatOn;
    /** MOVE-80: this opponent's movement regime length in ticks, 0 for a round, -1 for none. */
    private int regimeSwitch = -1;
    /** POW-17: whether the race picked the last power, for the P record on a change. */
    private boolean raceApplied;
    /** POW-17: the energy race, fed every resolved duel bullet whether or not it is on. */
    private final EnergyRace race = new EnergyRace();

    /** DODGE-5: the escape angle a bullet read is scored loosely at while the planner is on; NaN otherwise. */
    private double dodgeEscape(Wave w) {
        return dodgePlanOn ? w.maxEscapeAngle() : Double.NaN;
    }
    /** DODGE-1: our state and the enemy's position on the last ticks, by tick, for the simple aims. */
    private final double[][] aimRing = new double[SimpleAims.LAGS][];
    /** DODGE-1: the tick each {@link #aimRing} slot was taken on; -1 for none. */
    private final long[] aimRingTime = {-1, -1, -1};
    /** DODGE-1: our last velocities, for the averaged linear aim. */
    private final double[] aimVelocities = new double[AIM_AVERAGE_TICKS];
    /** DODGE-1: velocities recorded this round. */
    private int aimVelocityCount;
    /** POISON-2: stop-and-go against this opponent, or null when it is not played. */
    private StopAndGo stopAndGo;
    /** POISON-1: the fire tick of the enemy's last shot detected this round. */
    private long roundEnemyShot = Long.MIN_VALUE;
    /** DODGE-1: ticks the averaged linear aim averages our velocity over. */
    static final int AIM_AVERAGE_TICKS = 10;

    /**
     * One of our bullets hit a robot. Its shadow goes (MOVE-1); a duel bullet's outcome goes
     * to the shield detector and our window; and, if it hit the duel's enemy, the ledger is
     * told the damage it did so that drop is not read as a shot (WAVE-1).
     *
     * @param ownOutcome WORLD-5: the outcome is a Duel bullet's and the robot hit is the Duel's
     * @param foreign the robot hit is outside the duel (a sentry, or not the focus)
     * @param driving whether the Duel drove this tick
     */
    public void bulletHit(BotEvent.BulletHit e, boolean ownOutcome, boolean foreign, boolean driving) {
        // SHIELD-5: a bullet shot at an enemy bullet is no evidence about the enemy's aim.
        boolean shieldShot = shield != null && shield.ownBulletResolved(e.power(), e.bulletHeading());
        if (!shieldShot) moveController.ourBulletGone(e.bulletHeading(), e.power());
        passShotGone(e.bulletHeading(), e.power(), true);
        if (ownOutcome && !shieldShot) {
            shotsSinceOurHit = 0;
            gunController.ourBulletHit(e.power());
            shieldDetector.bulletHit();
            baitFate(false);
            ourWindow.record(true);
            if (CHANCE_LOG) telemetry.emit("SO," + round + "," + e.power() + "," + String.format(java.util.Locale.ROOT, "%.5f", e.bulletHeading()) + ",1");
            countOurs(e.power(), true);
        }
        if (foreign) return;
        lockDealt += Rules.getBulletDamage(e.power());
        baitDamageTime = lastScanTime;
        if (shield != null) shield.onOurBulletHit(e.power());
        if (folder != null && driving) folder.ourHit(lastEnemyDistance, Rules.getBulletDamage(e.power()));
        ledger.ourBulletHit(e.power());
    }

    /**
     * An enemy bullet hit us. For the duel's enemy the ledger books its refund of 3 x power
     * (WAVE-1), the wave that carried the bullet is found and logged as a hit for the surf's
     * danger views, and the profile records the hit.
     *
     * @param driving whether the Duel drove this tick
     * @param shooterDead whether the shooter died earlier this round
     */
    public void hitByBullet(BotInput in, BotEvent.HitByBullet e, boolean driving, boolean shooterDead) {
        // A dead robot's bullet: it explains none of the survivor's energy (MMEM-2).
        if (enemiesTotal >= 2 && driving && shooterDead) return;
        ledger.enemyBulletHitUs(e.power());
        moveController.lockHit(in.time(), e.power());
        lockTaken += Rules.getBulletDamage(e.power());
        baitDamageTime = in.time();
        roundTaken += Rules.getBulletDamage(e.power());
        // POW-11: the hit is certain from the event itself, whether or not a wave carried it
        // or later breaks with an outcome; counted here once (checkDistance skips hits), and only
        // while the Duel drives, as checkDistance's counts were.
        if (driving) countTheirs(e.power(), true);
        // SHIELD-6: its damage counts against the shield's budget, whoever drives.
        if (shield != null) shield.onHitByBullet(in.time(), e.power(), e.x(), e.y(), e.heading());
        // The firing wave of this robot and power whose front is closest to the bullet.
        Point2D.Double bulletLoc = new Point2D.Double(e.x(), e.y());
        Wave hitWave = moveController.findBulletWave(bulletLoc, in.time(), e.name(), e.power());
        // MOVE-9: why it got through, read before the hit teaches the views.
        if (enemiesTotal <= 1) hitForensics(in, e, hitWave, bulletLoc, driving);
        if (hitWave != null) {
            hitWave.hitByBullet = true;
            // COPY-3: a gun that learns only from its passes does not learn this one.
            spoilCopy(hitWave);
            // DODGE-2: the bullet's heading says which simple aim fired it.
            if (moveController.shotDodger() != null) shotDodger.observe(hitWave.simpleAims(), e.heading(), dodgeEscape(hitWave));
            // RAM-20: and teaches the escape's shot model, where the switch is on.
            if (ramEscape.learned() != null) ramEscape.learned().observe(hitWave.simpleAims(), e.heading());
            observeDensity(hitWave, e.heading());
            moveController.logBulletHit(hitWave, bulletLoc, round, in.time());
            readSimpleAims(hitWave, e.heading());
            learnReversalTiming(in.time(), hitWave, e.heading());
        }
        if (folder != null && driving) {
            // File the hit under the distance and movement at the wave's fire time when known.
            boolean found = hitWave != null;
            folder.hitByEnemy(found ? hitWave.targetDistance : lastEnemyDistance,
                (found ? hitWave.targetVelocity : in.velocity()) != 0,
                Rules.getBulletDamage(e.power()));
        }
    }

    /**
     * MOVE-9: the HF record of a bullet that hit us in a duel: its class, the guess factor it
     * came from, where a linear gun would have aimed, and how the danger views rated that angle
     * (see {@link HitForensics}). Measurement only; nothing it computes is kept.
     */
    private void hitForensics(BotInput in, BotEvent.HitByBullet e, Wave hitWave,
                              Point2D.Double bulletLoc, boolean driving) {
        if (hitWave == null) {
            telemetry.emit(HitForensics.record(round, in.time(), "nowave", Double.NaN, Double.NaN,
                Double.NaN, lastEnemyDistance, e.power(), driving, Double.NaN, Double.NaN, -1, "---", -1));
            return;
        }
        double gf = hitWave.guessFactor(bulletLoc);
        double linearGf = HitForensics.linearGuessFactor(hitWave.lateralVelocity(),
            hitWave.bulletSpeed(), hitWave.maxEscapeAngle());
        String cls = HitForensics.classify(gf, linearGf,
            HitForensics.tolerance(hitWave.targetDistance, hitWave.maxEscapeAngle()));
        PlanInterval plan = moveController.lastPlanFor(hitWave);
        long planTime = moveController.lastPlanTime(hitWave);
        long optionTime = moveController.lastOptionTime(hitWave);
        double hitAngle = DiaUtils.absoluteBearing(hitWave.sourceLocation, bulletLoc);
        telemetry.emit(HitForensics.record(round, in.time(), cls, gf, linearGf,
            moveController.dangerPercentile(hitWave, gf), hitWave.targetDistance, e.power(), driving,
            HitForensics.planOffset(plan, hitAngle),
            plan == null ? Double.NaN : plan.danger, planTime < 0 ? -1 : in.time() - planTime,
            HitForensics.optionFlags(moveController.lastOptionsFor(hitWave),
                moveController.lastChosenFor(hitWave), hitAngle),
            optionTime < 0 ? -1 : in.time() - optionTime));
    }

    /**
     * One of our bullets left the field: its shadow goes, and a duel bullet counts as a miss.
     *
     * @param ownOutcome WORLD-5: the outcome is a Duel bullet's
     */
    public void bulletMissed(BotEvent.BulletMissed e, boolean ownOutcome) {
        boolean shieldShot = shield != null && shield.ownBulletResolved(e.power(), e.bulletHeading());
        if (!shieldShot) moveController.ourBulletGone(e.bulletHeading(), e.power());
        passShotGone(e.bulletHeading(), e.power(), false);
        if (ownOutcome && !shieldShot) {
            shieldDetector.bulletMissed();
            baitFate(false);
            ourWindow.record(false);
            if (CHANCE_LOG) telemetry.emit("SO," + round + "," + e.power() + "," + String.format(java.util.Locale.ROOT, "%.5f", e.bulletHeading()) + ",0");
            countOurs(e.power(), false);
            gunController.ourBulletMissed(e.power());
        }
    }

    /**
     * One of our bullets met an enemy bullet: both are gone. Ours counts as a miss in our
     * window and as an intercept for the shield detector (SHIELD-1); the enemy's wave is
     * marked, so when it breaks it is left out of their hit rate and their rolling window: its
     * bullet never reached us, hit or miss.
     *
     * @param ownOutcome WORLD-5: the outcome is a Duel bullet's
     */
    public void bulletHitBullet(BotInput in, BotEvent.BulletHitBullet e, boolean ownOutcome) {
        // SHIELD-5: our own shield bullets are meant to meet theirs; that is not SHIELD-1's
        // evidence of an enemy shield, nor a miss, nor a bullet the shadows know of.
        boolean shieldShot = shield != null && shield.ownBulletResolved(e.power(), e.bulletHeading());
        if (shield != null) shield.onIntercepted(in.time(), e.enemyPower(), e.x(), e.y(), e.enemyHeading());
        if (!shieldShot) moveController.ourBulletGone(e.bulletHeading(), e.power());
        passShotGone(e.bulletHeading(), e.power(), true);
        // SHIELD-1: in a duel, a bullet that meets ours may be a shield.
        if (ownOutcome && !shieldShot) {
            // SHIELD-3: an enemy that has not moved since the round began is a shield at once.
            // Only the still-enemy rule's own latch is credited to SHIELD-3.
            // MATCH-2: not in a duel the guns already favour us, where a head-on shot meeting
            // ours is a coincidence more often than a shield.
            boolean byStillEnemy = shieldDetector.bulletIntercepted(
                enemiesTotal <= 1 && !stillness.movedThisRound() && !matchWon);
            baitFate(true);
            if (byStillEnemy && !shieldAnnounced) {
                shieldAnnounced = true;
                emitPolicy(round, in.time(), "shield", Double.NaN, Double.NaN, "shield_3");
            }
            ourWindow.record(false);
            if (CHANCE_LOG) telemetry.emit("SO," + round + "," + e.power() + "," + String.format(java.util.Locale.ROOT, "%.5f", e.bulletHeading()) + ",0");
            countOurs(e.power(), false);
            gunController.ourBulletMet(e.power());
        }
        Point2D.Double hitLoc = new Point2D.Double(e.x(), e.y());
        // No name: the event does not say whose bullet ours met, so the firing wave of that
        // power whose front is closest to the point is taken.
        Wave hitWave = moveController.findBulletWave(hitLoc, in.time(), null, e.enemyPower());
        if (hitWave != null) learnReversalTiming(in.time(), hitWave, e.enemyHeading());
        if (hitWave != null) {
            // POW-11: the shot never reached us, hit or miss: it cost the enemy its energy and
            // returned nothing, so it counts as a bullet that did not hit. Counted only when its
            // wave was found, so the wave's own break (which skips it) cannot count it twice.
            countTheirs(e.enemyPower(), false);
            // MOVE-1's check on itself: the bullet ours destroyed should have been in a shadow.
            if (!shieldShot
                    && hitWave.inShadow(DiaUtils.absoluteBearing(hitWave.sourceLocation, hitLoc), 1e-3)) {
                stats.interceptsShadowed++;
            }
            hitWave.bulletHitBullet = true;
            spoilCopy(hitWave);
            // MOVE-91: a shield catch was picked by our own prediction, so it is no evidence of their aim.
            if (!shieldShot) readSimpleAims(hitWave, e.enemyHeading());
            if (moveController.shotDodger() != null) shotDodger.observe(hitWave.simpleAims(), e.enemyHeading(), dodgeEscape(hitWave));
            if (ramEscape.learned() != null) ramEscape.learned().observe(hitWave.simpleAims(), e.enemyHeading());
            observeDensity(hitWave, e.enemyHeading());
            // MOVE-30: the bullet's angle scores the aim members, where the switch is on.
            if (MoveDesign.AIM_INTERCEPTS) moveController.scoreInterceptAims(hitWave, hitLoc);
            // MOVE-52: and teaches the danger views, where the switch is on.
            if (MoveDesign.INTERCEPT_VIEWS) moveController.learnInterceptViews(hitWave, hitLoc, e.owner(), round, in.time());
        }
    }

    /**
     * WAVE-5: our energy this tick, for the ledger's inactivity-drain correction. Called every
     * tick the duel is on, not only on scan ticks; never in a melee.
     *
     * @param in the tick's input
     * @param explained whether a shot of ours left or one of our energy events arrived
     */
    public void ourTick(BotInput in, boolean explained) {
        ledger.ourTick(in.time(), in.energy(), explained);
        // MEND-17: a melee's final duel keeps its wall smoothing's reach (off at 0).
        if (MEND_WALL_STICK > 0 && meleeCharter && enemiesTotal > 1) {
            if (Double.isNaN(baseWallStick)) baseWallStick = surfMover.wallStick();
            double stick = meleeEndWallStick(MEND_WALL_STICK, true, enemiesTotal, in.others(), baseWallStick);
            if (stick != surfMover.wallStick()) surfMover.setWallStick(stick);
        }
        // MEND-18: a melee's final duel aims with its own k and data threshold (off at 0).
        if (meleeEndGunApplies(MEND_GUN_K, MEND_GUN_DATA_MIN, meleeGunSet, meleeCharter, enemiesTotal, in.others())) {
            meleeGunSet = true;
            gunController.setMainGun(meleeEndGunK(MEND_GUN_K, gunK), gunKDiv, meleeEndGunK(MEND_GUN_DATA_MIN, gunDataMin));
        }
    }

    /**
     * MEND-17: the wall smoothing's reach the surf holds in a melee's final duel.
     *
     * @param reach the switch's reach in px; 0 is off
     * @param meleeCharter whether the battle is a melee off a team
     * @param enemiesTotal the opponents at the battle's start
     * @param others the opponents alive now
     * @param current the reach the surf holds now
     * @return {@code reach} once one of several opponents is left in a melee, otherwise {@code current}
     */
    public static double meleeEndWallStick(double reach, boolean meleeCharter, int enemiesTotal, int others, double current) {
        return reach > 0 && meleeCharter && enemiesTotal > 1 && others == 1 ? reach : current;
    }

    /**
     * MEND-18: whether the duel's gun settings change now.
     *
     * @param k the switch's neighbour count, 0 off
     * @param dataMin the switch's data threshold, 0 off
     * @param alreadySet whether the settings already changed this round
     * @param meleeCharter whether the battle is a melee off a team
     * @param enemiesTotal the opponents at the battle's start
     * @param others the opponents alive now
     * @return true once, when one of several opponents is left in a melee and either switch is on
     */
    public static boolean meleeEndGunApplies(int k, int dataMin, boolean alreadySet, boolean meleeCharter,
                                             int enemiesTotal, int others) {
        return (k > 0 || dataMin > 0) && !alreadySet && meleeCharter && enemiesTotal > 1 && others == 1;
    }

    /**
     * MEND-18: the value the final duel's gun takes for one setting.
     *
     * @param override the switch's value, 0 off
     * @param own the gun's own value
     * @return {@code override} when it is on, otherwise {@code own}
     */
    public static int meleeEndGunK(int override, int own) {
        return override > 0 ? override : own;
    }

    /** WAVE-1: a collision with the duel's enemy costs it energy too. */
    public void robotsCollided() {
        ledger.robotsCollided();
        // SHIELD-5: a rammer is no target for a shield.
        if (shield != null) shield.onRammed();
    }

    /**
     * The round is over: the Duel's counters go into the round's statistics and the round
     * into the opponent's profile (MEM-2). A failure here is counted, never thrown.
     *
     * @param tick the tick the round ended on
     * @param won whether Hadur won it
     */
    public void roundEnded(long tick, boolean won) {
        lastRoundWon = won;
        stats.targetDistance = distance.controllerTarget();
        stats.shadowedWaves = moveController.shadowedWaves();
        stats.flavourStep = flavour.step().ordinal();
        stats.seedDecays = seedDecays;
        // SHIELD-6: the round's record, and the budget is checked once more; the result of the
        // round does not move the budget, only the damage does.
        if (shield != null) shield.onRoundEnded(tick, won);
        // GUN-30: GM,round,tick,main,antiSurfer,hybrid,sampled,swapped: the round's mixed aims by gun.
        if (gunMixOn) telemetry.emit("GM," + round + "," + tick + "," + gunController.takeMixCounts());
        // DODGE-2: SD,round,tick,best,bestMatches,read,active, while the dodge is on.
        if (moveController.shotDodger() != null) {
            int best = shotDodger.best();
            telemetry.emit("SD," + round + "," + tick + "," + best + ","
                + (best < 0 ? 0 : shotDodger.matches(best)) + "," + shotDodger.read() + ","
                + (shotDodger.active() ? 1 : 0));
        }
        if (dodgePlanOn) {
            // DODGE-6: DP,round,tick,planBest,planScore,read,passes,contradictions,planActive,planTicks.
            int pb = shotDodger.planBest();
            telemetry.emit("DP," + round + "," + tick + "," + pb + ","
                + (pb < 0 ? "0" : String.format(java.util.Locale.ROOT, "%.2f", shotDodger.planScore(pb))) + ","
                + shotDodger.read() + "," + shotDodger.passes() + "," + (pb < 0 ? 0 : shotDodger.contradictions(pb)) + ","
                + (shotDodger.planActive() ? 1 : 0) + "," + surfMover.dodgePlanTicks());
        }
        // RAM-20: RL,round,tick,best,bestScore,read: what the escape's shot model has learned so far.
        if (ramEscape.learned() != null) {
            int lb = ramEscape.learned().best();
            telemetry.emit("RL," + round + "," + tick + "," + lb + ","
                + (lb < 0 ? "0" : String.format(java.util.Locale.ROOT, "%.2f", ramEscape.learned().score(lb))) + ","
                + ramEscape.learned().read());
        }
        if (stopAndGo != null) {
            // POISON-1: WP,round,tick,goTicks,stopTicks,reverseTicks.
            telemetry.emit("WP," + round + "," + tick + "," + stopAndGo.ticks(StopAndGo.Phase.GO) + ","
                + stopAndGo.ticks(StopAndGo.Phase.STOP) + "," + stopAndGo.ticks(StopAndGo.Phase.REVERSE));
        }
        // RAM-3: a round the rammer played, before its confirmation (fought) or after (its arm).
        if (trialRound || rammer.rammedThisRound()) {
            double ours = won ? lastOurEnergy : 0;
            double theirs = won ? 0 : lastEnemyEnergy;
            escapeTrial.record(trialRound && !ramFight ? trialArm : EscapeTrial.Arm.FIGHT, ours - theirs);
        }
        foldRound(tick, won);
    }

    /** Copies the library's battle totals into the round's statistics (MEM-3 to MEM-5, RES-5). */
    public void libraryStats() {
        if (library != null) {
            stats.profileLoadFailures = library.loadFailures();
            stats.profileSaveFailures = library.saveFailures() + library.skippedWrites();
            stats.seedsEvicted = library.seedsEvicted();
        }
    }

    /** The duel opponent's energy at its last scan, for the R record. */
    public double lastEnemyEnergy() {
        return lastEnemyEnergy;
    }

    /**
     * MOVE-91: reads one enemy bullet into the simple-gun detector; when it locks, the simple aim members take
     * SimpleAimLock.LOCK_PRIOR for the rest of the battle, their scores kept, once we lead the battle's bullet damage
     * by SimpleAimLock.DOMINANCE (an opponent we already beat). Duel only; a table's aim-weight line is left as is.
     */
    private void readSimpleAims(Wave wave, double bulletHeading) {
        if (simpleAimLock == null || enemiesTotal > 1 || aimWeightOn) return;
        simpleAimLock.observe(wave.simpleAims(), bulletHeading, wave.targetDistance);
        if (!simpleAimLock.locked() || !SimpleAimLock.dominant(lockDealt, lockTaken)) return;
        AimMembers members = moveController.aimMembers();
        if (members != null) moveController.setAimMembers(members.keepingScoresWithAimPrior(SimpleAimLock.LOCK_PRIOR));
        aimWeightOn = true;
    }

    /** MEM-2: the round's observations join the profile. A failure here is counted, never thrown. */
    private void foldRound(long tick, boolean won) {
        if (folder == null) return;
        try {
            // The virtual guns' ratings of this opponent's movement (the movement tier's
            // evidence) and their normalised hit rate on us (the gun tier's).
            double[] v = gunController.virtualGunScores(opponentName);
            folder.virtualGuns(v[0], v[1], v[2], v[3]);
            folder.normalised(moveController.enemyFiringWaves(), moveController.enemyWeightedHits());
            // ADAPT-5: the verdict the rule itself holds as the round ends; the last round's is the battle's end.
            folder.leadAware(PowerPolicy.applies(leadVerdict, ourRates.estimate(), theirRates.estimate()));
            // SHIELD-3: the shielder verdict as the round ends; the last round's is the battle's end.
            folder.shielder(shieldDetector.shielded());
            folder.fold(won);
        } catch (RuntimeException e) {
            stats.profileSaveFailures++;
            telemetry.emit("MEM," + round + "," + tick + ",fold-failed," + clean(e.toString()));
        }
    }

    /**
     * MEM-3, TIME-4: writes the profile, in full or its statistics only. Does nothing when
     * the Duel keeps no memory. Anything but a clean write is logged as a {@code MEM} record.
     *
     * @param tick the tick of the save, for the record
     * @param statsOnly whether to carry over the seeds already on disk (TIME-4, MEM-10)
     */
    public void save(long tick, boolean statsOnly) {
        if (library == null || folder == null) return;
        ProfileLibrary.Saved saved = statsOnly
            ? library.saveStatsOnly(folder.profile())
            : library.save(folder.profile());
        if (saved != ProfileLibrary.Saved.WRITTEN) {
            telemetry.emit("MEM," + round + "," + tick + "," + saved.name().toLowerCase(Locale.ROOT)
                + "," + clean(library.lastNote()));
        }
    }

    /** Gets the Duel's shelves ready before the battle's first tick. */
    public void prepare() {
        if (library != null) library.prepare();
        if (survivorLibrary != null) survivorLibrary.prepare();
    }

    /** The Duel shelf's failures this battle, for the health record (RES-8). */
    public int memoryFailures() {
        return library == null ? 0 : library.loadFailures() + library.saveFailures() + library.skippedWrites();
    }

    /** Failures reading melee survivors' 1v1 profiles this battle (RES-5). */
    public int survivorFailures() {
        return survivorFailures;
    }

    /**
     * MMEM-2: takes the melee's baton inside the survivor's first duel scan, after
     * {@link #switchOpponent} and before {@link #scan}. The survivor's recorded shots still
     * short of Hadur become firing waves (a failure is a {@code FAULT} record, never fatal),
     * and its 1v1 profile, read and never written, sets the duel's opening.
     *
     * @param in the tick's input
     * @param baton what the melee handed over; null when it could not be made
     * @param survivor the survivor's name
     * @param survivorEnergy its energy at this scan
     */
    public void take(BotInput in, Baton baton, String survivor, double survivorEnergy) {
        injected = 0;
        found1v1 = false;
        if (baton != null) {
            try {
                injected = injectWaves(in, baton, survivor, survivorEnergy);
            } catch (RuntimeException ex) {
                // A wave that cannot be built is a wave the duel will not surf; never fatal.
                telemetry.emit("FAULT," + round + "," + in.time() + ",handoff," + clean(ex.toString()));
            }
        }
        if (survivorLibrary != null) {
            try {
                ProfileLibrary.Loaded loaded = survivorProfile(in.time(), survivor);
                found1v1 = loaded.found();
                if (!survivor.equals(handOffOpening)) openForSurvivor(in.time(), survivor, loaded.profile());
            } catch (RuntimeException ex) {
                survivorFailures++;
                telemetry.emit("MEM," + round + "," + in.time() + ",handoff-failed," + clean(ex.toString()));
            }
        }
        if (enemiesTotal > 1) endgame(survivor);
    }

    /**
     * The endgame against the survivor starts from the plain duel, so a survivor never inherits
     * the last one's per-opponent settings; a new survivor also starts the dodger afresh.
     */
    private void endgame(String survivor) {
        boolean fresh = !survivor.equals(endgameSurvivor);
        endgameSurvivor = survivor;
        if (fresh) shotDodger.reset();
        if (fresh) ramEscape.forgetLearned();
        moveController.setShotDodger(null);
        moveController.setDodgePasses(false);
        surfMover.setDodgePlanner(false);
        dodgePlanOn = false;
        heatJitOn = false;
        velJitterOn = false;
        speedBandOn = false;
        ramWaitOn = false;
        ramFleeOn = false;
        steadyOrbitOn = false;
        contactSlideOn = false;
        surfMover.setSteadyOrbit(false);
        stopAndGo = null;
        gunController.setFreeGun(GunDesign.FREE_GUN);
        gunController.setUndecayed(GunDesign.UNDECAYED);
        gunController.setGunMix(false);
        gunMixOn = false;
        holdFlatOn = false;
        regimeSwitch = -1;
        shield = null;
    }

    /** The waves the last {@link #take} injected. */
    public int injected() {
        return injected;
    }

    /** Whether the last {@link #take} found the survivor's 1v1 profile. */
    public boolean found1v1() {
        return found1v1;
    }

    /**
     * Records a baton that could not be made: the hand-off's {@code FAULT} record.
     *
     * @param time the tick
     * @param ex what went wrong
     */
    public void batonFailed(long time, RuntimeException ex) {
        telemetry.emit("FAULT," + round + "," + time + ",handoff," + clean(ex.toString()));
    }

    /**
     * MEM-1: the first scan of the battle loads the opponent's profile before this tick's
     * orders are made. B records who it is and what memory said:
     * {@code B,round,tick,battle,exactName,lineageKey,found,tiers,gunSeed,surfSeed,level}.
     */
    private void announce(int round, long time, String name) {
        String battle = "-";
        String key = LineageKey.of(name);
        String tiers = "-";
        int gunSeed = 0;
        int surfSeed = 0;
        opponentName = name;
        // The per-opponent switches are a duel's: every one is duel-only.
        if (enemiesTotal == 1) duelModes(name);
        // RAM-21: a known rammer is confirmed now, and this round already plays RAM-3's arm.
        if (ramKnown && !rammer.confirmed()) {
            rammer.known();
            trialRound = true;
            trialArm = escapeTrial.choose();
            emitPolicy(round, time, "ram-trial", escapeTrial.mean(EscapeTrial.Arm.FIGHT),
                escapeTrial.mean(EscapeTrial.Arm.ESCAPE), trialArm.name().toLowerCase(Locale.ROOT));
        }
        // MOVE-32: a P record says the table turned the flattener views on for this opponent.
        if (flatOn) emitPolicy(round, time, "flat-on", Double.NaN, Double.NaN, "flat_on");
        // MIR-2: a P record says the table turned MIR-1 off for this opponent.
        if (mirrorOff) emitPolicy(round, time, "mirror-off", Double.NaN, Double.NaN, "mirror_off");
        // MOVE-34: a P record says the table put the mimics among the aim members for this opponent.
        if (mimicOn) emitPolicy(round, time, "mimic-on", Double.NaN, Double.NaN, "mimic_on");
        if (patternMimic != null) emitPolicy(round, time, "pm-mimic", Double.NaN, Double.NaN, "pm_mimic");
        // POW-15: a P record says the table turned the full-power rules off for this opponent.
        if (fullOff) emitPolicy(round, time, "full-off", Double.NaN, Double.NaN, "full_off");
        // Without memory the B record still goes out, with '-' for what memory would say.
        if (library != null) {
            // MEM-4: a missing or damaged profile loads as a stranger; load never throws.
            ProfileLibrary.Loaded loaded = library.load(name);
            folder = new ProfileFolder(loaded.profile(), fieldWidth, fieldHeight);
            profileFound = loaded.found();
            battle = String.valueOf(loaded.profile().lastFought());
            tiers = Tiers.label(loaded.profile());
            gunSeed = loaded.profile().gunSeedSize();
            surfSeed = loaded.profile().surfSeedSize();
            stats.profileLoadFailures = library.loadFailures();
            if (loaded.failure() != null) {
                telemetry.emit("MEM," + round + "," + time + ",load-failed," + clean(loaded.failure()));
            }
        }
        telemetry.emit("B," + round + "," + time + "," + battle + "," + clean(name) + ","
            + clean(key) + "," + (profileFound ? 1 : 0) + "," + tiers + "," + gunSeed + ","
            + surfSeed + "," + stats.computationLevel);
        if (folder != null) open(round, time, name);
    }

    /** The duel's per-opponent switches, decided now the opponent is named (MOVE-23, DODGE-3 to DODGE-6, MOVE-28, GUN-11, POISON-2). */
    private void duelModes(String name) {
        // SKEY-2: the opponent's surf key, duel only; none restores the defaults.
        moveController.setSurfKey(duelOnly(true, enemiesTotal) ? stackList.surfKeyFor(name) : null);
        // DODGE-3: the simple-aim dodge, forced for every opponent or for those the table names.
        // DODGE-4 to DODGE-6: the shot-dodge planner, forced or by the table's entry, primed with its shipped expert.
        int dodgePlan = stackList.dodgePlan(name);
        if (MoveDesign.SHOT_DODGE_PLAN && dodgePlan == ShieldList.NO_DODGE_PLAN) dodgePlan = -1;
        dodgePlanOn = duelOnly(dodgePlan >= -1, enemiesTotal);
        moveController.setShotDodger(duelOnly(MoveDesign.SHOT_DODGE || stackList.dodges(name), enemiesTotal) || dodgePlanOn
            ? shotDodger : null);
        moveController.setDodgePasses(dodgePlanOn);
        surfMover.setDodgePlanner(dodgePlanOn);
        if (dodgePlanOn) shotDodger.prime(dodgePlan);
        // MOVE-28: stop-and-start (MOVE-13) for the opponents the table names.
        heatJitOn = duelOnly(stackList.heatJit(name), enemiesTotal);
        // MIR-2: no mirror detection, drive or aim against the opponents the table names.
        mirrorOff = duelOnly(stackList.mirrorOff(name), enemiesTotal);
        // MOVE-32: the flattener views back on for the opponents the table names.
        if (duelOnly(stackList.flatOn(name), enemiesTotal)) {
            moveController.setFlattenerOff(false);
            flatOn = true;
        }
        // MOVE-34: the learning-gun mimics (MOVE-33) join the aim members for the opponents the table
        // names. Set once, at the battle's first scan, before any wave has passed us.
        if (duelOnly(MoveDesign.AIM_MEMBERS && stackList.mimicOn(name), enemiesTotal)
                && (moveController.aimMembers() == null || moveController.aimMembers().mimics() == 0)) {
            GunMimics mimics = new GunMimics();
            moveController.setAimMembers(new AimMembers(mimics.size()));
            moveController.setMemberMimics(mimics);
            mimicOn = true;
        }
        // MOVE-56: the pattern-matcher mimic joins the aim members for the opponents the table names.
        // Set once, at the battle's first scan, before any wave has passed us; its history runs across rounds.
        boolean megas = stackList.patternMegas(name);
        if (duelOnly(MoveDesign.AIM_MEMBERS && (stackList.patternMimic(name) || megas), enemiesTotal) && patternMimic == null) {
            AimMembers members = moveController.aimMembers();
            moveController.setAimMembers(new AimMembers(members == null ? 0 : members.mimics(), true));
            patternMimic = new PatternMimic(megas);
        }
        // COPY-2: a bred copy of the enemy's gun joins the aim members in the pattern mimic's place, for the
        // opponents the table names and only where no pattern mimic is on. Set once, at the battle's first scan.
        String copyGenome = stackList.copyFor(name);
        if (duelOnly(MoveDesign.AIM_MEMBERS && copyGenome != null, enemiesTotal) && gunCopy == null && patternMimic == null) {
            gunCopy = hadur117.core.physics.GunCopy.parse(copyGenome, battleField.width, battleField.height);
            if (gunCopy != null) {
                AimMembers members = moveController.aimMembers();
                moveController.setAimMembers(new AimMembers(members == null ? 0 : members.mimics(), true));
            }
        }
        // MOVE-67: the simple aim members stand at weight 1.0 for the opponents the table names. Set once, at the
        // battle's first scan, before any wave has passed us, keeping the mimics MOVE-34 and MOVE-56 put in.
        if (duelOnly(MoveDesign.AIM_MEMBERS && stackList.aimWeight(name), enemiesTotal) && !aimWeightOn) {
            AimMembers members = moveController.aimMembers();
            if (members != null) moveController.setAimMembers(members.withAimPrior(AimMembers.AIM_WEIGHT_PRIOR));
            aimWeightOn = true;
        }
        // MOVE-71: the head-on floor for the opponents the table names (duel only).
        moveController.setHeadOnFloor(duelOnly(stackList.headOnFloor(name), enemiesTotal) ? HEAD_ON_FLOOR_SHARE : 0.0);
        // POW-15: the full-power rules off for the opponents the table names.
        fullOff = duelOnly(stackList.fullOff(name), enemiesTotal);
        // POW-16: x.x5 powers for the opponents the table names.
        x5Power = duelOnly(stackList.x5Power(name), enemiesTotal);
        // POW-17: the energy-race power pick for the opponents the table names.
        racePower = duelOnly(stackList.racePower(name), enemiesTotal);
        // RAM-11: the rammer escape also dodges circular aims from the opponents the table names.
        ramCirc = duelOnly(stackList.ramCirc(name), enemiesTotal);
        ramEscape.setCircular(ramCirc);
        // RAM-14: the rammer escape weighs the shots of the opponents the table names twice as heavily.
        ramHeavy = duelOnly(stackList.ramHeavy(name), enemiesTotal);
        // RAM-17: a ram-fan line widens the escape's linear and circular aims to fans, at RAM-14's weight.
        ramFan = duelOnly(stackList.ramFan(name), enemiesTotal);
        ramEscape.setHeavy(ramHeavy || ramFan);
        ramEscape.setFan(ramFan);
        // RAM-18: a ram-bend line makes the escape leave its line of travel after each of the rammer's shots.
        ramBend = duelOnly(stackList.ramBend(name), enemiesTotal);
        ramEscape.setBend(ramBend);
        // RAM-20: a ram-learn line makes the escape dodge the aims learned from the rammer's own bullets.
        ramLearn = duelOnly(stackList.ramLearn(name), enemiesTotal);
        ramEscape.setLearned(ramLearn);
        // RAM-21: a ram-known line confirms the rammer at the battle's first scan, so its first rounds play the escape too.
        ramKnown = duelOnly(stackList.ramKnown(name) || RammerPolicy.FORCE_KNOWN, enemiesTotal);
        // POW-18: the power cap for the opponents the table names.
        powerCap = duelOnly(stackList.powerCap(name), enemiesTotal) ? CAP_POWER
            : duelOnly(stackList.powerCapHalf(name), enemiesTotal) ? CAP_POWER_HALF : Double.NaN;
        // POW-19: the hard-fire floor for the opponents the table names.
        hardPower = duelOnly(stackList.hardFire(name), enemiesTotal) ? HARD_POWER : Double.NaN;
        leadSlope = Double.NaN;
        leadBase = 0.1;
        richPower = Double.NaN;
        richEnergy = 50;
        idleLine = 0;
        idlePower = 1.5;
        baitOn = false;
        // MOVE-44: velocity jitter for the opponents the table names.
        velJitterOn = duelOnly(stackList.velocityJitter(name), enemiesTotal);
        // MOVE-45: speed-band jitter for the opponents the table names.
        speedBandOn = duelOnly(stackList.speedBand(name), enemiesTotal);
        // MOVE-46: ram a disabled enemy only after its last waves, for the opponents the table names.
        ramWaitOn = duelOnly(MoveDesign.RAM_WAIT_ALL || stackList.ramWait(name), enemiesTotal);
        // RAM-15: back away from a slow charger, for the opponents the table names.
        ramFleeOn = duelOnly(stackList.ramFlee(name), enemiesTotal);
        // MOVE-47: the steady orbit for the opponents the table names.
        steadyOrbitOn = duelOnly(stackList.steadyOrbit(name), enemiesTotal);
        // MOVE-78: the duel slides out of contact with the chargers the table names before the ram escape drives.
        contactSlideOn = duelOnly(stackList.contactSlide(name), enemiesTotal);
        surfMover.setSteadyOrbit(steadyOrbitOn);
        // POW-20: the power bands for the opponents the table names.
        powerBand = enemiesTotal <= 1 ? stackList.powerBandFor(name) : null;
        distPin = enemiesTotal <= 1 ? stackList.distPinFor(name) : Double.NaN;
        distPinHard = !Double.isNaN(distPin) && stackList.distPinHard(name);
        // POW-21: the least gap between real shots for the opponents the table names.
        fireGap = enemiesTotal <= 1 ? stackList.fireGapFor(name) : 0;
        ghostOn = false;
        // GUN-28: the static guess-factor gun for the opponents the table names (the gun keeps it 1v1-only).
        if (enemiesTotal <= 1) gunController.setStaticGf(stackList.staticGfFor(name));
        // GUN-11: the gun stack (GUN-9 and GUN-10) for the opponents the table names, never a shield-mode one;
        // the gun keeps them 1v1-only.
        if (duelOnly(stackList.gunStack(name) && !stackList.matches(name), enemiesTotal)) {
            gunController.setFreeGun(true);
            gunController.setUndecayed(true);
        }
        // GUN-12: free gun (GUN-9) alone for the opponents the table names (duel only).
        if (duelOnly(stackList.freeGun(name), enemiesTotal)) gunController.setFreeGun(true);
        // GUN-30: the main and anti-surfer guns mixed per wave for the opponents the table names (duel only).
        gunMixOn = duelOnly(stackList.gunMix(name), enemiesTotal);
        gunController.setGunMix(gunMixOn);
        // MOVE-80: alternating movement regimes for the opponents the table names (duel only).
        regimeSwitch = enemiesTotal <= 1 ? stackList.regimeSwitchFor(name) : -1;
        // MOVE-90: the flattener only while the fire gap holds our shot, for the opponents the table names (duel
        // only, and only with a POW-21 fire gap, which makes the hold).
        holdFlatOn = duelOnly(stackList.holdFlat(name), enemiesTotal) && fireGap > 0;
        // POISON-2: stop-and-go, forced or by the table's entry and its variant.
        int prefire = MoveDesign.STOP_AND_GO ? MoveDesign.STOP_AND_GO_PREFIRE : stackList.stopGo(name);
        stopAndGo = duelOnly(prefire > 0, enemiesTotal) ? new StopAndGo(battleField, prefire) : null;
        stopGoTicks = stopAndGo == null ? 0 : prefire;
        // CONF-2: the opponent's config line, read last so its values stand over the lines above (duel only).
        config = enemiesTotal <= 1 ? stackList.configFor(name) : OpponentConfig.NONE;
        applyConfig(name);
    }

    /**
     * CONF-2, for tests: the per-opponent values a config can set in the duel, as they stand now: power cap, power
     * floor, the floor's energy, fire gap, distance pin, hard pin, flee on, flee start, rate and release, drive-through,
     * gun mix, radar lock, POW-5's range and cap and POW-3's range (switches as 0 or 1, an unset cap, floor or pin as NaN).
     */
    double[] configValues() {
        return new double[] {powerCap, hardPower, hardEnergy, fireGap, distPin, distPinHard ? 1 : 0, ramFleeOn ? 1 : 0,
            fleeStart, fleeRate, fleeRelease, surfMover.driveThrough() ? 1 : 0, gunMixOn ? 1 : 0, radarGain,
            farRange, farCap, fullRange,
            moveController.flattenerThreshold(), moveController.decay(),
            ourRate, theirRate, closeRange, closePower,
            surfMover.wallStick(), surfMover.closeBase(), surfMover.reverseShare(), surfMover.flipBias(),
            gunK, gunKDiv, gunDataMin,
            finishAt, finishNeed,
            powerBand == null ? 1 : powerBand[0], powerBand == null ? 1 : powerBand[1],
            powerBand == null ? 1 : powerBand[2], powerBand == null ? 1 : powerBand[3],
            distMin, distMax, stopGoTicks, reacquireAfter,
            gunController.opening() == null ? 0 : gunController.opening() == GunController.Opening.MAIN ? 1 : 2,
            surfMover.planMode(), surfMover.planMargin(),
            ghostOn ? 1 : 0};
    }

    /** VISIT-1: the visit view's share of the surf's danger against this opponent; 0 when no line sets it. */
    double visitShare() {
        return moveController.visitShare();
    }

    /** VISIT-2: the crossings the visit view holds; 0 while it is off. */
    int visitCount() {
        return moveController.visitCount();
    }

    /** COUNTER-1: whether go-to surfing is forced against this opponent. */
    boolean goToAlways() {
        return surfMover.goToAlways();
    }

    /** COUNTER-2: the go-to surf's price on travel against this opponent; 0 when no line sets it. */
    double nearCost() {
        return surfMover.nearCost();
    }

    /** COUNTER-3: the size of the per-wave preference field against this opponent; 0 when no line sets it. */
    double mix() {
        return surfMover.mix();
    }

    /** COUNTER-4: the surf's second cruise speed against this opponent; 0 when no line sets it. */
    double gear() {
        return surfMover.gear();
    }

    /** COUNTER-5: the width of the surf's speed band against this opponent; 0 when no line sets it. */
    double flutter() {
        return surfMover.flutter();
    }

    /** CROWD-1: how many enemy bullets the danger crowd has seen against this opponent; -1 while it is off. */
    int crowdBullets() {
        return moveController.crowdBullets();
    }

    /**
     * CONF-2: lays the opponent's config over the per-opponent state {@link #duelModes} has just set. A knob the
     * config does not set leaves that state alone, so an opponent with no config line plays exactly as before.
     */
    private void applyConfig(String name) {
        OpponentConfig c = config;
        hardEnergy = c.get(Knob.POW_FLOOR_ENERGY, HARD_ENERGY);
        radarGain = c.get(Knob.RAD_LOCK, RADAR_LOCK);
        valuePower = c.on(Knob.POW_VALUE, VALUE_POWER_DEFAULT);
        valueHold = c.on(Knob.POW_VALUE_HOLD, VALUE_HOLD_DEFAULT);
        powerLift = c.get(Knob.POW_LIFT, 0);
        farRange = c.get(Knob.POW_FAR_RANGE, PowerPolicy.POW_5_RANGE);
        farCap = c.get(Knob.POW_FAR_CAP, PowerPolicy.POW_5_CAP);
        fullRange = c.get(Knob.POW_FULL_RANGE, PowerPolicy.POW_3_RANGE);
        ourRate = c.get(Knob.POW_OUR_RATE, PowerPolicy.OUR_RATE);
        theirRate = c.get(Knob.POW_THEIR_RATE, PowerPolicy.THEIR_RATE);
        closeRange = c.get(Knob.POW_CLOSE_RANGE, GunController.CLOSE_RANGE);
        closePower = c.get(Knob.POW_CLOSE_POWER, GunController.CLOSE_POWER);
        gunController.setCloseBand(closeRange, closePower);
        gunK = (int) c.get(Knob.GUN_K, MainGun.K_SIZE);
        gunKDiv = (int) c.get(Knob.GUN_K_DIV, MainGun.K_DIVISOR);
        gunDataMin = (int) c.get(Knob.GUN_DATA_MIN, GunController.DATA_THRESHOLD);
        gunController.setMainGun(gunK, gunKDiv, gunDataMin);
        // GUN-34: off (1) unless the line sets it.
        gunController.setPeakK((int) c.get(Knob.GUN_PEAK_K, 1));
        // GUN-43: off (0) unless the line sets it.
        passGunOn = c.get(Knob.GUN_PASS, 0) > 0;
        // GUN-35: off (0) unless the line sets it; from round 0 unless gun.sample-from names a later round.
        sampleT = c.get(Knob.GUN_SAMPLE_T, 0);
        sampleFrom = (int) c.get(Knob.GUN_SAMPLE_FROM, 0);
        gunController.setSampleT(round >= sampleFrom ? sampleT : 0);
        // GUN-36: off (0) unless the line sets it.
        gunController.setLearnGate(c.get(Knob.GUN_LEARN_GATE, 0));
        gunController.setGateLog(telemetry::emit);
        // GUN-37: off (0) unless the line sets it.
        shadowAvoidance.setCover((int) c.get(Knob.GUN_COVER, 0));
        shadowAvoidance.setCoverTrade(c.get(Knob.GUN_COVER_W, 1), c.get(Knob.GUN_COVER_KEEP, 0));
        shadowAvoidance.setCoverMaxPower(c.get(Knob.GUN_COVER_PMAX, 0));
        // GUN-54: off (0) unless the line sets it.
        shadowAvoidance.setCoverPick((int) c.get(Knob.GUN_COVER_PICK, 0),
            p -> moveController.dangerPeak(p.wave, p.low, p.high, 7));
        swapPower = c.get(Knob.GUN_SWAP, 0);
        swapMin = c.get(Knob.GUN_SWAP_MIN, 1.0);
        swapMargin = c.get(Knob.GUN_SWAP_MARGIN, 1.0);
        fleeStart = c.get(Knob.MOV_FLEE_START, FLEE_START);
        fleeRate = c.get(Knob.MOV_FLEE_RATE, FLEE_RATE);
        fleeRelease = Math.max(fleeStart, c.get(Knob.MOV_FLEE_RELEASE, FLEE_RELEASE));
        surfMover.setDriveThrough(c.on(Knob.MOV_DRIVE_THROUGH, false));
        // MOVE-102: the certain-shadow discount on the surf options' prices; off unless the line sets it.
        surfMover.setShadowDiscount(c.get(Knob.MOV_SHADOW_DISC, 0));
        orbitLead = 0;
        reacquireAfter = (int) c.get(Knob.RAD_REACQUIRE, 1);
        distMin = c.get(Knob.MOV_DIST_MIN, DistancePolicy.FLOOR);
        distMax = c.get(Knob.MOV_DIST_MAX, DistancePolicy.CEILING);
        distance.setBand(distMin, distMax);
        finishAt = c.get(Knob.POW_FINISH_AT, Endgame.FINISH_ENEMY_ENERGY);
        finishNeed = c.get(Knob.POW_FINISH_NEED, Endgame.FINISH_OUR_ENERGY);
        // KNN-1: read before the return below, so that an opponent with no line gets the setting too.
        int knnSetting = (int) c.get(Knob.KNN_ENGINE, 0.0);
        NeighbourMemories.Engine knnEngine = knnSetting == 2 ? NeighbourMemories.Engine.HADAK
            : knnSetting == 1 ? NeighbourMemories.Engine.HADAK_SMALL : NeighbourMemories.Engine.TREE;
        gunController.setKnnEngine(knnEngine);
        moveController.setKnnEngine(knnEngine);
        if (c.isEmpty()) return;
        // POW-20 by number: a band knob sets its multiplier over the older band line (or over 1.0 where there is none).
        Knob[] bands = {Knob.POW_B0, Knob.POW_B1, Knob.POW_B2, Knob.POW_B3};
        boolean anyBand = false;
        for (Knob b : bands) anyBand |= c.has(b);
        if (anyBand) {
            double[] merged = powerBand == null ? new double[] {1, 1, 1, 1} : powerBand.clone();
            for (int i = 0; i < bands.length; i++) merged[i] = c.get(bands[i], merged[i]);
            powerBand = merged;
        }
        powerCap = c.get(Knob.POW_CAP, powerCap);
        capLead = c.get(Knob.POW_CAP_LEAD, Double.NaN);
        loCap = c.get(Knob.POW_LO_CAP, Double.NaN);
        loLead = c.get(Knob.POW_LO_LEAD, Double.NaN);
        hardCap = c.get(Knob.POW_HARD_CAP, hardCap);
        hardAt = c.get(Knob.POW_HARD_AT, hardAt);
        hardPower = c.get(Knob.POW_FLOOR, hardPower);
        leadSlope = c.get(Knob.POW_LEAD_SLOPE, leadSlope);
        leadBase = c.get(Knob.POW_LEAD_BASE, leadBase);
        richPower = c.get(Knob.POW_RICH, richPower);
        richEnergy = c.get(Knob.POW_RICH_ENERGY, richEnergy);
        idleLine = (int) c.get(Knob.GUN_IDLE_LINE, idleLine);
        idlePower = c.get(Knob.GUN_IDLE_POWER, idlePower);
        baitOn = enemiesTotal <= 1 && c.on(Knob.GUN_BAIT, false) && !baitDropped;
        baitFloor = c.get(Knob.GUN_BAIT_FLOOR, 0);
        baitSpend = c.get(Knob.GUN_BAIT_SPEND, 1.0);
        baitPoke = (int) c.get(Knob.GUN_BAIT_POKE, 0);
        baitDump = c.on(Knob.GUN_BAIT_DUMP, false);
        // A floor above the cap would fire over the cap: where the config sets either, the cap wins.
        if (!Double.isNaN(powerCap) && !Double.isNaN(hardPower)) hardPower = Math.min(hardPower, powerCap);
        fireGap = (int) c.get(Knob.POW_GAP, fireGap);
        ghostOn = c.on(Knob.MOV_GHOST, false);
        // PLAN-1: mov.plan-race=1 makes the line's plan the energy-race power (POW-17); a line with mov.plan-h counts
        // round results of the plan being played, and on a long losing run the battle changes plan, twice at most.
        // mov.plan-start=0 starts on the duel's own drive and enters the race on lost rounds.
        planRace = enemiesTotal <= 1 && c.on(Knob.MOV_PLAN_RACE, false);
        planH = c.get(Knob.MOV_PLAN_H, 0);
        planSwitchesLeft = PLAN_SWITCHES;
        planSwitch = planRace && enemiesTotal <= 1 && planH > 0
                ? new PlanSwitch(planH, PLAN_GOOD, PLAN_BAD) : null;
        planOnLine = planRace;
        boolean planStartOnLine = c.get(Knob.MOV_PLAN_START, 1) >= 1;
        if (planSwitch != null && planRace) {
            racePower = planStartOnLine;
            planOnLine = planStartOnLine;
        }
        holdFlatOn = duelOnly(stackList.holdFlat(name), enemiesTotal) && fireGap > 0;
        distPin = c.get(Knob.MOV_DIST, distPin);
        distPinHard = !Double.isNaN(distPin) && c.on(Knob.MOV_DIST_HARD, distPinHard);
        if (c.has(Knob.MOV_HEAD_ON)) moveController.setHeadOnFloor(c.get(Knob.MOV_HEAD_ON, 0.0));
        if (c.has(Knob.MOV_FLAT_AT)) moveController.setFlattenerThreshold(c.get(Knob.MOV_FLAT_AT, 0.0));
        orbitLead = c.get(Knob.MOV_ORBIT_LEAD, 0.0);
        moveController.setLockBreak((int) c.get(Knob.MOV_LOCK_AT, 0), (int) c.get(Knob.MOV_LOCK_HOLD, 150));
        if (c.has(Knob.MOV_WALL_STICK)) surfMover.setWallStick(c.get(Knob.MOV_WALL_STICK, 0.0));
        if (c.has(Knob.MOV_CLOSE_COST)) surfMover.setCloseBase(c.get(Knob.MOV_CLOSE_COST, 0.0));
        if (c.has(Knob.MOV_REVERSE_SHARE)) surfMover.setReverseShare(c.get(Knob.MOV_REVERSE_SHARE, 0.0));
        surfMover.setOrbitHold(c.get(Knob.MOV_ORBIT_HOLD, 0.0));
        if (c.has(Knob.MOV_FLIP_BIAS)) surfMover.setFlipBias(c.get(Knob.MOV_FLIP_BIAS, 1.0));
        if (c.has(Knob.MOV_REV_PRIOR)) surfMover.setReversalPrior(c.get(Knob.MOV_REV_PRIOR, 0.0));
        if (c.has(Knob.MOV_REV_AUTO)) surfMover.setReversalAuto(c.get(Knob.MOV_REV_AUTO, 0.0));
        if (c.has(Knob.MOV_FEATURE_AIM) && surfMover.featureAim() == null) {
            surfMover.setFeatureAim(c.get(Knob.MOV_FEATURE_AIM, 0.0), (int) c.get(Knob.MOV_FEATURE_AIM_KEY, 1));
        }
        if (c.has(Knob.MOV_PLAN)) surfMover.setPlanMode((int) c.get(Knob.MOV_PLAN, 0));
        if (c.has(Knob.MOV_PLAN_MARGIN)) surfMover.setPlanMargin(c.get(Knob.MOV_PLAN_MARGIN, 0.1));
        if (c.has(Knob.MOV_PLAN_FLOOR)) surfMover.setPlanFloor(c.get(Knob.MOV_PLAN_FLOOR, 0.0));
        if (c.has(Knob.MOV_PLAN_PAD)) surfMover.setPlanPad(c.get(Knob.MOV_PLAN_PAD, 0.0));
        if (c.has(Knob.MOV_RAIL)) surfMover.setRail(c.get(Knob.MOV_RAIL, 0.0));
        if (c.has(Knob.MOV_WALL_VIEW)) moveController.addWallView(c.get(Knob.MOV_WALL_VIEW, 0.0));
        if (c.has(Knob.MOV_VIEW_LEARN)) moveController.setViewLearn(c.get(Knob.MOV_VIEW_LEARN, 0.0));
        // VISIT-1, VISIT-2: our own crossings as a share of the danger, from every wave or from bullets' waves only.
        // VISIT-1: set from every config, so an opponent with no line never plays on another's view.
        moveController.setVisitView(c.get(Knob.MOV_VISIT, 0.0), !c.on(Knob.MOV_VISIT_SHOTS, false));
        // COUNTER-1 to COUNTER-5: the counter-movements, each off unless this robot's line sets it.
        surfMover.setGoToAlways(c.on(Knob.MOV_GOTO, false));
        surfMover.setNearCost(c.get(Knob.MOV_NEAR, 0.0));
        surfMover.setMix(c.get(Knob.MOV_MIX, 0.0));
        surfMover.setGear(c.get(Knob.MOV_GEAR, 0.0));
        surfMover.setFlutter(c.get(Knob.MOV_FLUTTER, 0.0));
        // CROWD-1: the danger crowd, off unless this robot's line sets it. CROWD-28: with our copy of this enemy's
        // gun as a member, where the table has one and the line asks.
        moveController.setCrowd(c.on(Knob.MOV_ENGINE, false), (int) c.get(Knob.MOV_CROWD_CAP, 0.0), c.on(Knob.MOV_BANK, false),
            gunCopy == null ? 0 : c.get(Knob.MOV_CROWD_COPY, 0.0));
        pathMoverOn = (int) c.get(Knob.MOV_ENGINE, 0) == 2;
        pathMover.setShape(c.on(Knob.MOV_SHAPE, false), c.get(Knob.MOV_SHAPE_FAR, 0));
        pathMover.setParts((int) c.get(Knob.MOV_PATH, 0));
        pathMover.setSearch((int) c.get(Knob.MOV_SEARCH, 0));
        pathMover.setThirdLeg(c.on(Knob.MOV_THIRD, false));
        glideOn = c.on(Knob.MOV_GLIDE, false);
        wallGlide.setWalls(c.get(Knob.MOV_GLIDE_WALL, 0));
        surfMover.setWhole(c.on(Knob.MOV_WHOLE, false));
        surfMover.setSpot((int) c.get(Knob.MOV_SPOT, 0));
        surfMover.setPlain((int) c.get(Knob.MOV_PLAIN, 0));
        surfMover.setTouch((int) c.get(Knob.MOV_TOUCH, 0));
        heatKnob = (int) c.get(Knob.MOV_HEAT_WAVE, 0);
        if (c.has(Knob.MOV_ESCAPE_MUL)) surfMover.setEscapeMul(c.get(Knob.MOV_ESCAPE_MUL, 0.0));
        if (c.has(Knob.MOV_CRUISE)) surfMover.setCruise(c.get(Knob.MOV_CRUISE, 1.0));
        if (c.has(Knob.MOV_WAVE2)) surfMover.setWave2(c.get(Knob.MOV_WAVE2, 1.0));
        if (c.has(Knob.MOV_KERNEL)) moveController.setKernelScale(c.get(Knob.MOV_KERNEL, 1.0));
        if (c.has(Knob.MOV_VIEW_K)) moveController.scaleNeighbours(c.get(Knob.MOV_VIEW_K, 1.0));
        wavesAhead = c.has(Knob.MOV_WAVES) ? (int) c.get(Knob.MOV_WAVES, 2.0) : 0;
        surfMover.setPlanTrace(c.on(Knob.MOV_PLAN_TRACE, false) ? telemetry::emit : null);
        surfMover.setPlanTraceAll(c.get(Knob.MOV_PLAN_TRACE, 0) >= 2);
        if (c.has(Knob.MOV_DECAY)) moveController.setDecay(c.get(Knob.MOV_DECAY, 0.0));
        if (c.has(Knob.MOV_FLEE_START)) ramFleeOn = true;
        if (c.has(Knob.MOV_STOP_GO)) {
            int pre = (int) c.get(Knob.MOV_STOP_GO, 0);
            stopAndGo = pre > 0 ? new StopAndGo(battleField, pre) : null;
            stopGoTicks = pre;
        }
        if (stopAndGo != null && c.on(Knob.MOV_STOP_GO_ADAPT, false)) stopAndGo.setAdaptive(true);
        // POISON-5: each go runs a length drawn afresh for every enemy shot.
        if (stopAndGo != null && c.on(Knob.MOV_STOP_GO_LEN, false)) stopAndGo.setGoLengths(true);
        applyOpeningGun();
        if (c.has(Knob.GUN_FREE)) gunController.setFreeGun(c.on(Knob.GUN_FREE, false));
        gunController.setForceGun((int) c.get(Knob.GUN_FORCE, 0.0));
        gunController.setMainCap((int) c.get(Knob.GUN_CAP, 0.0));
        gunController.setMainWall(c.get(Knob.GUN_WALL, 0.0));
        gunController.setSpanCap((int) c.get(Knob.GUN_SPAN_CAP, 0.0));
        gunController.setSpan((int) c.get(Knob.GUN_SPAN, 0.0));
        // GUN-65: off (0) unless the line sets it; the covering angles come from the same seam as GUN-37's.
        int spanCover = (int) c.get(Knob.GUN_SPAN_COVER, 0.0);
        gunController.setSpanCover(spanCover > 0);
        // MATCH-2 drops the shadow aim once the guns favour us; the span gun's cover leans on the hit instead.
        spanCoverOn = spanCover > 0 && gunController.spanOn();
        shadowAvoidance.setLaterWeight(spanCoverOn ? 0.5 : 1.0);
        gunController.setSpanSaving(c.get(Knob.GUN_SPAN_SAVE, 1.0));
        gunController.setSpanTrade(c.get(Knob.GUN_SPAN_TRADE, 0.0));
        gunController.setSpanKeep(c.get(Knob.GUN_SPAN_KEEP, 0.0));
        if (spanCover > 0) shadowAvoidance.setCover(Math.max(spanCover, (int) c.get(Knob.GUN_COVER, 0)));
        if (c.has(Knob.GUN_UNDECAYED)) gunController.setUndecayed(c.on(Knob.GUN_UNDECAYED, false));
        if (c.has(Knob.GUN_MIX)) {
            gunMixOn = c.on(Knob.GUN_MIX, false);
            gunController.setGunMix(gunMixOn);
        }
        if (c.has(Knob.POW_BAIT)) baitTicks = (int) c.get(Knob.POW_BAIT, 0);
        if (c.has(Knob.POW_RHYTHM)) rhythmTiny = (int) c.get(Knob.POW_RHYTHM, 0);
        if (c.has(Knob.GUN_STATIC)) gunController.setStaticGf((int) c.get(Knob.GUN_STATIC, 0));
        // RAM-22, RAM-23, RAM-25: the rammer escape's arcs, wall margin and no-reversal range (off unless a line sets them).
        if (c.has(Knob.MOV_RAM_ARC)) ramEscape.setArc(c.get(Knob.MOV_RAM_ARC, 0.0));
        ramEscape.setDensityCost(c.has(Knob.MOV_RAM_GF) ? c.get(Knob.MOV_RAM_GF, 0.0) : 0.0, c.get(Knob.MOV_RAM_GF_SEG, 0) > 0);
        ramEscape.setArcOnly(c.get(Knob.MOV_RAM_ARC_ONLY, 0) > 0);
        if (c.has(Knob.MOV_RAM_WALL)) ramEscape.setWallPad(c.get(Knob.MOV_RAM_WALL, 0.0));
        if (c.has(Knob.MOV_RAM_NOREV)) ramEscape.setNoReverse(c.get(Knob.MOV_RAM_NOREV, 0.0));
        // RAM-40: the rammer escape is never used where a line sets mov.ram-fight=1.
        ramFight = c.on(Knob.MOV_RAM_FIGHT, false);
        // RAM-41: the near drive, off unless a line sets its range.
        ramNear = c.get(Knob.MOV_RAM_NEAR, 0);
        // RAM-42: its close shots priced by their plain aims, off unless a line says so.
        moveController.setChargerAims(ramNear > 0 && c.on(Knob.MOV_RAM_AIMS, false));
        // RAM-28: the timed swerve, off unless a line sets mov.ram-pre.
        ramEscape.setPre(c.has(Knob.MOV_RAM_PRE) ? (int) c.get(Knob.MOV_RAM_PRE, 0) : -1,
            c.get(Knob.MOV_RAM_PRE_RANGE, RamEscape.PRE_RANGE));
        ramEscape.setRule((int) c.get(Knob.MOV_RAM_RULE, 0));
    }

    /** The opening gun in force for the policy record: the config's where it sets one, else the book's. */
    private String openingGunName() {
        if (!config.has(Knob.GUN_OPEN)) return opening.gun().name().toLowerCase(Locale.ROOT);
        int g = (int) config.get(Knob.GUN_OPEN, 0);
        return g == 0 ? "live" : g == 1 ? "main" : "anti_surfer";
    }

    /** CONF-2: the config's opening gun (0 live, 1 main, 2 anti-surfer) over the opening book's, where it sets one. */
    private void applyOpeningGun() {
        if (!config.has(Knob.GUN_OPEN)) return;
        int g = (int) config.get(Knob.GUN_OPEN, 0);
        gunController.setOpening(g == 0 ? null : g == 1 ? GunController.Opening.MAIN : GunController.Opening.ANTI_SURFER);
    }

    /**
     * S4: the opening book reads the profile once, and its decisions go to the gun and the
     * surf through their own setters. P records say what it chose and on what evidence:
     * {@code P,round,tick,policy,value,margin,setting}.
     */
    private void open(int round, long time, String name) {
        opening = OpeningBook.read(folder.profile());
        // S5: a known gun tier starts closer than a stranger's 650 px.
        distance = newDistance(opening.distance());
        emitPolicy(round, time, "distance", Double.NaN, Double.NaN,
            opening.gunTier() + ":" + Math.round(distance.controllerTarget()));
        // ADAPT-5: the profile's verdict applies from the first shot, until this battle's rates contradict it.
        leadVerdict = opening.leadAware();
        // SHIELD-3: a profile that records a shielder starts the battle treating the enemy as one.
        if (opening.shielder()) {
            shieldDetector.knownShielder();
            shieldAnnounced = true;
            emitPolicy(round, time, "shield", Double.NaN, Double.NaN, "shield_3_profile");
        }
        gunController.setSampleSink(folder::gunSample);
        moveController.setSampleSink(folder::surfSample);
        // This battle's gun waves and hits on us go to the folder as samples, the profile's
        // next seeds (MEM-2).
        // ADAPT-1: a known movement tier picks the first gun; LIVE leaves it to the ratings.
        if (opening.gun() != Opening.Gun.LIVE) {
            gunController.setOpening(opening.gun() == Opening.Gun.ANTI_SURFER
                ? GunController.Opening.ANTI_SURFER : GunController.Opening.MAIN);
        }
        applyOpeningGun();
        // ADAPT-2: the profile's hit rate stands in for the live one while it is more certain,
        // and a T3 gun turns the flattener on from the first surfable wave.
        Estimate prior = opening.surfPrior();
        if (!Double.isNaN(prior.value())) moveController.setPrior(prior.value(), prior.margin());
        moveController.setFlattenerFirst(opening.flattenerFirst());
        // MOVE-2's baseline: the profile's raw hit rate on us, as hits over shots.
        OpponentProfile p = folder.profile();
        flavour = new MoveFlavour(p.theirShots() > 0
            ? Estimate.of(p.theirHitRate() * p.theirShots(), p.theirShots()) : Estimate.NONE);
        emitPolicy(round, time, "opening-gun", Double.NaN, Double.NaN,
            opening.moveTier() + ":" + openingGunName());
        emitPolicy(round, time, "surf-prior", prior.value(), prior.margin(),
            opening.gunTier() + ":" + (opening.flattenerFirst() ? "flattener" : Double.isNaN(prior.value()) ? "live" : "profile"));
        // Without a seed the weights start at 0; the trusts still watch the opening's evidence.
        SeedWeight gunWeight = new SeedWeight(opening.gunSeed().isEmpty() ? 0 : opening.seedWeight());
        SeedWeight surfWeight = new SeedWeight(opening.surfSeed().isEmpty() ? 0 : opening.seedWeight());
        gunSeedTrust = new SeedTrust(gunWeight, opening.mainGunRating());
        surfSeedTrust = new SeedTrust(surfWeight, opening.theirHitRate());
        // ADAPT-3: the seeds share one weight each, so a trust lowering it (RES-4) lowers every
        // seeded sample at once without touching the KNN trees.
        if (opening.gunSeed().isEmpty() && opening.surfSeed().isEmpty()) return;
        seedLoader = new SeedLoader(opening.gunSeed(), opening.surfSeed(),
            sample -> gunController.seed(name, sample, gunWeight),
            sample -> moveController.seed(sample, surfWeight));
    }

    /** The survivor's 1v1 profile, read once a battle; a load failure reads as a stranger (MEM-4). */
    private ProfileLibrary.Loaded survivorProfile(long time, String name) {
        String key = LineageKey.of(name);
        ProfileLibrary.Loaded loaded = survivorProfiles.get(key);
        if (loaded != null) return loaded;
        loaded = survivorLibrary.load(name);
        if (survivorProfiles.size() < 64) survivorProfiles.put(key, loaded);
        if (loaded.failure() != null) {
            survivorFailures++;
            telemetry.emit("MEM," + round + "," + time + ",load-failed," + clean(loaded.failure()));
        }
        return loaded;
    }

    /**
     * MMEM-2: the survivor's profile opens the duel as S4 would, except for what a melee
     * battle's duel cannot use or must not change: no seeds are replayed (the views are
     * shared by every survivor of the battle), no samples are kept (the profile is never
     * written), and the gun's opening is left alone (its virtual guns are 1v1-only). The
     * surf's prior still fades when the live rate disagrees (RES-4).
     */
    private void openForSurvivor(long time, String name, OpponentProfile p) {
        handOffOpening = name;
        opening = OpeningBook.read(p);
        leadVerdict = opening.leadAware();
        // SHIELD-3: the survivor's stored shielder verdict applies from the first duel shot.
        if (opening.shielder()) {
            shieldDetector.knownShielder();
            shieldAnnounced = true;
            emitPolicy(round, time, "shield", Double.NaN, Double.NaN, "shield_3_profile");
        }
        distance = newDistance(opening.distance());
        moveController.clearPrior();
        Estimate prior = opening.surfPrior();
        if (!Double.isNaN(prior.value())) moveController.setPrior(prior.value(), prior.margin());
        moveController.setFlattenerFirst(opening.flattenerFirst());
        flavour = new MoveFlavour(p.theirShots() > 0
            ? Estimate.of(p.theirHitRate() * p.theirShots(), p.theirShots()) : Estimate.NONE);
        surfSeedTrust = new SeedTrust(new SeedWeight(0), opening.theirHitRate());
        surfWavesChecked = moveController.enemyFiringWaves();
    }

    /**
     * MMEM-2: the survivor's recorded shots still short of Hadur, as firing waves in the
     * duel's movement, built as the duel builds its own from where Hadur was when each was
     * fired. A shot fired before the path's first state is left out. Returns how many.
     */
    private int injectWaves(BotInput in, Baton baton, String survivor, double survivorEnergy) {
        RobotStateLog path = baton.path();
        if (path == null) return 0;
        int injected = 0;
        for (Baton.Shot shot : baton.shots()) {
            if (!shot.shooter.equals(survivor)) continue;
            if (shot.travelled >= shot.source.distance(in.location()) - Wave.MAX_BOT_RADIUS) continue;
            RobotState me = path.getState(shot.fireTime, false);
            if (me == null) continue;
            RobotState before = path.getState(shot.fireTime - 1, false);
            int sign = me.velocity != 0 ? (me.velocity > 0 ? 1 : -1)
                : before != null && before.velocity < 0 ? -1 : 1;
            Wave w = new Wave(survivor, shot.source, me.location, round, shot.fireTime, shot.power,
                me.heading, me.velocity, sign, battleField, predictor);
            w.setAccel(before == null ? 0 : DiaUtils.accel(me.velocity, before.velocity))
                .setDistance(shot.source.distance(me.location))
                .setVchangeTime(ticksSinceVelocityChange(path, shot.fireTime))
                .setDistanceLast8Ticks(path.getDisplacementDistance(me.location, shot.fireTime, 8))
                .setDistanceLast20Ticks(path.getDisplacementDistance(me.location, shot.fireTime, 20))
                .setDistanceLast40Ticks(path.getDisplacementDistance(me.location, shot.fireTime, 40))
                .setTargetEnergy(in.energy())
                .setSourceEnergy(survivorEnergy);
            w.setWallDistances();
            w.setFiringWave(true);
            moveController.addWave(w);
            injected++;
        }
        return injected;
    }

    /** Ticks since Hadur's velocity last changed by more than 0.5 before {@code time}, as the duel counts it. */
    private static long ticksSinceVelocityChange(RobotStateLog path, long time) {
        long ticks = 0;
        for (long t = time; ticks < 100; t--, ticks++) {
            RobotState now = path.getState(t, false);
            RobotState before = path.getState(t - 1, false);
            if (now == null || before == null || Math.abs(now.velocity - before.velocity) > 0.5) break;
        }
        return ticks;
    }

    /**
     * RES-4: each of our virtual main-gun waves checks the gun seed against the live rating.
     * Once they disagree, the opening's gun choice goes too and live ratings pick the gun.
     */
    private void checkGunSeed(long time) {
        if (gunSeedTrust == null) return;
        // v[0] counts the main gun's virtual waves and v[1] its weighted hits, so the live
        // rating is an Estimate with its own margin (DIAL-1).
        double[] v = gunController.virtualGunScores(opponentName);
        Estimate live = Estimate.of(v[1], v[0]);
        boolean trusted = !gunSeedTrust.distrusted();
        // One observation per new wave: RES-4's decay is counted in waves (DIAL-2).
        for (; gunWavesChecked < v[0]; gunWavesChecked++) {
            if (gunSeedTrust.observe(live)) {
                seedDecays++;
                emitPolicy(round, time, "gun-seed", live.value() - opening.mainGunRating().value(),
                    Math.max(live.margin(), opening.mainGunRating().margin()),
                    String.format(Locale.ROOT, "%.2f", gunSeedTrust.weight().value()));
            }
        }
        if (trusted && gunSeedTrust.distrusted() && gunController.opening() != null) {
            gunController.setOpening(null);
            emitPolicy(round, time, "opening-gun", live.value(), live.margin(), "live");
        }
    }

    /**
     * RES-4: each enemy firing wave that breaks on us checks the surf seed against the live
     * normalised hit rate. Once they disagree, the surf's prior goes too.
     */
    private void checkSurfSeed(long time) {
        if (surfSeedTrust == null) return;
        int waves = moveController.enemyFiringWaves();
        Estimate live = Estimate.of(moveController.enemyWeightedHits(), waves);
        boolean trusted = !surfSeedTrust.distrusted();
        for (; surfWavesChecked < waves; surfWavesChecked++) {
            if (surfSeedTrust.observe(live)) {
                seedDecays++;
                emitPolicy(round, time, "surf-seed", live.value() - opening.theirHitRate().value(),
                    Math.max(live.margin(), opening.theirHitRate().margin()),
                    String.format(Locale.ROOT, "%.2f", surfSeedTrust.weight().value()));
            }
        }
        if (trusted && surfSeedTrust.distrusted() && !Double.isNaN(opening.surfPrior().value())) {
            moveController.clearPrior();
            emitPolicy(round, time, "surf-prior", live.value(), live.margin(), "live");
        }
    }

    /**
     * MIR-1: one scan for the mirror detector, from our logged positions over the last
     * {@link MirrorDetector#MAX_LAG} ticks; a P record marks each change.
     */
    private void checkMirror(int round, long time, Point2D.Double enemyPos, double ourEnergy,
                             double enemyEnergy) {
        // MIR-2: the table turned the mirror response off for this opponent; it never switches on.
        if (mirrorOff) return;
        int n = 0;
        double[] xs = new double[MirrorDetector.MAX_LAG + 1];
        double[] ys = new double[MirrorDetector.MAX_LAG + 1];
        for (; n <= MirrorDetector.MAX_LAG; n++) {
            RobotState s = myStateLog.getState(time - n);
            if (s == null) break;
            xs[n] = s.location.x;
            ys[n] = s.location.y;
        }
        if (n == 0) return;
        boolean now = mirror.tick(enemyPos.x, enemyPos.y,
            java.util.Arrays.copyOf(xs, n), java.util.Arrays.copyOf(ys, n), ourEnergy, enemyEnergy);
        if (now != mirrorActive) {
            mirrorActive = now;
            emitPolicy(round, time, "mirror", mirror.lag(), Double.NaN,
                now ? "mir_1" : "off");
        }
    }

    /**
     * S5, once a duel tick: feeds the enemy waves that broke this tick into their rolling
     * hit rate, steps the distance controller once for each (DIST-1), then reads the endgame
     * (END-1, END-2) and hands the surf its target distance. P records mark each change.
     */
    private void checkDistance(BotInput in, double gunHeat) {
        // Each wave's outcome in the order they broke; each one also counts toward MOVE-2.
        java.util.List<Boolean> outcomes = moveController.takeBrokenWaveOutcomes();
        java.util.List<Double> outcomePowers = moveController.takeBrokenWavePowers();
        for (int i = 0; i < outcomes.size(); i++) {
            boolean hit = outcomes.get(i);
            // POW-11: a hit was counted when its HitByBullet event arrived (hitByBullet), so
            // that one whose wave never yielded a precise intersection counts too; only the
            // misses are counted here, once, as their waves break.
            if (!hit) countTheirs(outcomePowers.get(i), false);
            theirWindow.record(hit);
            MoveFlavour.Step added = flavour.onWave(hit);
            if (added != null) changeFlavour(in, added);
            Estimate ours = ourWindow.estimate();
            Estimate theirs = theirWindow.estimate();
            // DIST-3: held at the opening distance, no walk in or out.
            if (distance.onWave(ours, theirs) != DistancePolicy.Step.HOLD) {
                // The gap's margin: the two estimates' margins combined in quadrature.
                emitPolicy(round, in.time(), "distance", ours.value() - theirs.value(),
                    Math.hypot(ours.margin(), theirs.margin()),
                    String.valueOf(Math.round(distance.controllerTarget())));
            }
        }

        // Our heat counts a shot fired this tick: that gun can't answer before theirs.
        Endgame.State now = Endgame.of(lastEnemyEnergy, in.energy(),
            enemyGunHeat(in).at(in.time()), gunHeat, finishAt, finishNeed);
        if (now != endgame) {
            endgame = now;
            emitPolicy(round, in.time(), "endgame", lastEnemyEnergy, Double.NaN,
                now.name().toLowerCase(Locale.ROOT));
        }
        if (now == Endgame.State.FINISH) stats.finishTicks++;
        if (now == Endgame.State.RAM) stats.ramTicks++;
        // END-1 overrides the controller's target with the finishing distance, 150 px, off a duel only (FINISH_KEEP).
        // DIST-4: a pinned opponent's surf holds its pinned distance instead of DIST-1's (not while finishing).
        surfMover.setDesiredDistance(!Double.isNaN(distPin) && now != Endgame.State.FINISH
            ? distPin : distance.target(now == Endgame.State.FINISH && !duelOnly(MoveDesign.FINISH_KEEP, enemiesTotal)));
        // MOVE-79: a hard pin holds the surf's danger and attack angles to it (not while finishing).
        surfMover.setHardPin(distPinHard && now != Endgame.State.FINISH);
        // RAM-1: the no-wave orbit takes the other side while a rammer is closing.
        surfMover.setRammerActive(ramActive);
        // MOVE-80: against a listed opponent the flattener views flip on alternate regimes (a whole round, or
        // blocks of the line's ticks), so a gun that learns our movement keeps meeting a distribution it has
        // not settled on. The first regime is the usual one.
        if (regimeSwitch >= 0) {
            boolean alternate = regimeSwitch == 0 ? (round & 1) == 1 : ((in.time() / regimeSwitch) & 1L) == 1L;
            moveController.setFlattenerOff(alternate == flatOn);
        } else if (holdFlatOn) {
            // MOVE-90: while the fire gap holds our shot (the enemy still alive, not finishing) the movement is
            // flattened, so a gun that learned the surf we show between our shots meets another one in the hold.
            boolean hold = gapHolds(in) && now != Endgame.State.FINISH;
            moveController.setFlattenerOff(!hold && !flatOn && MoveDesign.FLATTENER_OFF);
        }
    }

    /**
     * A different robot is now the duel opponent (a melee's survivor can change from round
     * to round): what the windows and the distance controller learned was about another gun.
     */
    private void forgetDuelOpponent() {
        shotsSinceOurHit = 0;
        if (handOffOpening != null) {
            // The last survivor's opening was about another robot.
            handOffOpening = null;
            opening = Opening.STRANGER;
            moveController.clearPrior();
            surfSeedTrust = null;
        }
        ourWindow.clear();
        theirWindow.clear();
        ourRates.clear();
        theirRates.clear();
        race.clear();
        leadVerdict = false;
        leadApplied = false;
        matchWon = false;
        smallestEnemyPower = Double.NaN;
        rammer.forget();
        escapeTrial.forget();
        mirror.forget();
        distance = newDistance(opening.distance());
        flavour = MoveFlavour.stranger();
        surfMover.setMode(SurfMover.Mode.OPTIONS);
    }

    /**
     * MOVE-2: their gun is doing better than the profile says; add the next flavour. The
     * surf takes a new mode at the next wave it surfs; the views and the band change now,
     * and the next surfable wave is the first scored with them.
     */
    private void changeFlavour(BotInput in, MoveFlavour.Step step) {
        stats.flavourChanges++;
        switch (step) {
            case FLATTENER:
                moveController.setFlattenerFirst(true);
                break;
            case GO_TO:
                surfMover.setMode(SurfMover.Mode.GO_TO);
                break;
            case FAR:
                distance.shiftOut(MoveFlavour.FAR_SHIFT);
                break;
            default:
                break;
        }
        Estimate live = flavour.trigger();
        emitPolicy(round, in.time(), "move-flavour", live.value(), live.margin(),
            step.name().toLowerCase(Locale.ROOT));
    }

    /**
     * The enemy's gun-heat estimate (END-1), made on first use because the cooling rate is
     * only known from a tick's input. It lasts the battle and restarts each round.
     */
    private EnemyGunHeat enemyGunHeat(BotInput in) {
        if (enemyGunHeat == null) enemyGunHeat = new EnemyGunHeat(in.gunCoolingRate());
        return enemyGunHeat;
    }

    /**
     * Aims, fires last tick's aimed shot if the gun got there, and returns the gun's heat after.
     *
     * <p>Robocode turns the gun during the tick and fires on a later one, so each tick fires
     * the shot aimed on the tick before (at the power that aim assumed) and then aims the
     * next. The aim is taken from where we will be next tick, since that is where a bullet
     * fired then would leave from.</p>
     */
    private double aimAndFire(BotInput in, BotOrders.Builder orders, boolean virtualGuns,
                              boolean shadowAim, boolean mayFire) {
        // Where our current velocity carries us in one tick.
        Point2D.Double myNext = predictor.nextLocation(currentState(in));
        // In 1.20, setFireBullet heated the gun at once (the engine's proxy adds the new
        // shot's heat to getGunHeat()), so the aim below saw the hot gun.
        double gunHeat = in.gunHeat();
        // The power this tick's wave was made for: the next aim's, whatever the shot below went
        // out at (a fired wave takes the fired power on, POW-10).
        double wavePower = lastGunWave.bulletPower();
        if (fireIfGunTurned(in, orders, aimedBulletPower, myNext, virtualGuns, mayFire)) {
            // The power the engine will actually fire: clamped to [0.1, 3.0] and to our
            // energy, as Robocode clamps it. Its heat is 1 + power / 5.
            double firedPower = Math.min(in.energy(), Math.min(
                Math.max(lastFiredPower, Rules.MIN_BULLET_POWER), Rules.MAX_BULLET_POWER));
            gunHeat += Rules.getGunHeat(firedPower);
            // MOVE-1: it leaves from here along the gun's heading this tick.
            moveController.ourBulletFired(new OurBullet(in.time(), in.location(), in.gunHeading(),
                firedPower));
            if (passGun != null) {
                Integer at = passIndexByTime.get(in.time());
                if (at != null) {
                    passGun.shot(at, firedPower);
                    passShots.add(new double[] {at, in.gunHeading(), firedPower});
                    if (passShots.size() > 40) passShots.remove(0);
                }
            }
            if (aimCarriesJitter) aimJitter.shotFired();
        }

        aimedBulletPower = wavePower;
        double aimAngle;
        // Head-on at a disabled enemy (it cannot move, so head-on is exact), and while the gun
        // is more than 3 ticks from cool, when no shot can use the real aim: the KNN search is
        // the gun's costly part and is run only for the aims that may be fired.
        if (lastGunWave.targetEnergy == 0 || ticksUntilGunCool(gunHeat, in) > 3
                || (enemiesTotal <= 1 && idleNow(in.time()))) {
            aimAngle = DiaUtils.absoluteBearing(myNext, lastGunWave.targetLocation);
        } else {
            // GUN-7: with a plan published on a wave in the air, the angle also weighs what the
            // bullet's shadows save us. Our own bullets' shadows are brought up to date first,
            // so a shot fired this tick already counts.
            ShadowValue shadow = null;
            // The plan is the one published on the tick before: the surf runs after the aim
            // within a tick, so it is the latest there is, and a plan older than that (a
            // tick the shield drove, or the surf did not publish) is not used.
            // TIME-1: shed at level 2 and up (unreached since TIME-15; a slow tick sheds to 1).
            if (GunController.SHADOW_AIM && shadowAim && planTime == in.time() - 1
                    && !moveController.planIntervals().isEmpty()) {
                moveController.updateShadows(in.time());
                shadow = shadowAvoidance.prepare(moveController.planIntervals(), myNext, in.time());
                stats.shadowAims++;
                if (gunController.spanOn()) gunController.setSpanLean(spanLean(wavePower));
            }
            if (swapPower > 0 && shadow != null && !gliding) {
                aimAngle = gunController.aimSwap(lastGunWave, myNext, in.time(), shadow, swapPower, swapMin, swapMargin);
                // GUN-38: the shot goes at the light power its angle was weighed at; the wave takes it on at the shot.
                if (gunController.swapChosen() > 0) {
                    aimedBulletPower = gunController.swapChosen();
                }
            } else {
                aimAngle = gunController.aim(lastGunWave, myNext, in.time(), shadow);
            }
            // GUN-43: the pass gun's answer for the bullet that leaves next tick, as an offset from the line to the
            // enemy, replaces the main gun's angle once it has learnt a pass.
            if (passGunOn && passGun != null && enemiesTotal <= 1 && !gunController.isGunForced()) {
                Integer at = passIndexByTime.get(in.time());
                double angle = at == null ? Double.NaN : passGun.aim(at + 1, aimedBulletPower);
                if (!Double.isNaN(angle)) {
                    Point2D.Double target = lastGunWave.targetLocation;
                    aimAngle = DiaUtils.absoluteBearing(myNext, target) + Angles.normalRelativeAngle(
                        angle - DiaUtils.absoluteBearing(in.location(), target));
                }
            }
        }
        // MIR-1: a mirror bot will be at the reflection of where our plan has us, a few
        // ticks late; the shot leaves next tick from myNext.
        aimIsMirror = false;
        if (mirrorActive && lastGunWave.targetEnergy > 0) {
            double angle = mirrorAim(in, myNext);
            if (!Double.isNaN(angle)) {
                aimAngle = angle;
                aimIsMirror = true;
            }
        }
        // Recorded with the aim, so the shot fired from it next tick knows whether it carries
        // the offset (the shielded check in fireIfGunTurned).
        // GUN-44: the line to the enemy from where we stand as the gun is laid (the bearing a shield reads first,
        // before it has learnt anything), with no offset.
        if (baitOn) {
            aimAngle = DiaUtils.absoluteBearing(in.location(), lastGunWave.targetLocation);
            aimedBulletPower = baitPower(in.energy());
            aimIsMirror = false;
            // GUN-46: past the quiet spell, at the floor, a shot laid inside the enemy's body but off the line
            // every predictor of a still robot reads, so it lands and restarts the inactivity count.
            if (baitDump && baitSpending(in.energy())) aimAngle += Math.PI / 2;
            else if (baitPoke > 0 && baitFloor > 0 && in.energy() <= baitFloor && in.time() - baitDamageTime > baitPoke) {
                double d = in.location().distance(lastGunWave.targetLocation);
                aimAngle += baitPokeSide * 0.6 * Math.atan(18.0 / Math.max(d, 36.0));
                baitPokeSide = -baitPokeSide;
            }
        }
        // GLIDE-2: at an enemy that stands still, a shot down the line between us meets the bullet it fires
        // back down the same line; laid to one side inside its body, then the other, ours goes by.
        if (gliding && Math.abs(lastEnemyState.velocity) <= 1.5) {
            aimAngle += ((stats.shotsFired & 1) == 0 ? 1 : -1) * Math.atan(9.0 / Math.max(36.0, myNext.distance(lastGunWave.targetLocation)));
        }
        aimCarriesJitter = shieldDetector.shielded() && !aimIsMirror && !baitOn;
        if (aimCarriesJitter) {
            // SHIELD-2: a shielder predicts our heading exactly; move it by an amount it can't.
            aimAngle += aimJitter.offset(myNext.distance(lastGunWave.targetLocation));
        }
        orders.turnGunRight(Angles.normalRelativeAngle(aimAngle - in.gunHeading()));
        return gunHeat;
    }

    /**
     * SHIELD-5, SHIELD-6: one tick of shield mode in place of the aim, fire and movement of
     * {@link #drive}: it sits still, shoots the enemy's bullets down and, in the slack,
     * shoots at the enemy with the main gun's aim and power. The scan, the waves and the
     * ledger ran before this as usual, so the duel's picture of the enemy stays current for
     * the moment the mode is left.
     *
     * @return false when the shield left the mode on this tick's own check, so the duel plays
     *     the tick without it
     */
    private boolean shieldDrive(BotInput in, BotOrders.Builder orders, int level, boolean mayFire) {
        Point2D.Double me = in.location();
        double aimAngle;
        // SHIELD-66: with the switch on, no aim search on a turn whose attack shot the shield holds anyway.
        if (lastGunWave.targetEnergy == 0 || ticksUntilGunCool(in.gunHeat(), in) > 3
                || shield.attackHeld(lastEnemyEnergy, me.distance(lastEnemyLocation))) {
            aimAngle = DiaUtils.absoluteBearing(me, lastGunWave.targetLocation);
        } else {
            aimAngle = gunController.aim(lastGunWave, me, in.time());
        }
        // The aim the gun holds now carries the anti-shield offset or not; the next one does if
        // the enemy is a shielder (SHIELD-2).
        boolean carried = aimCarriesJitter;
        boolean carries = shieldDetector.shielded();
        if (carries) aimAngle += aimJitter.offset(me.distance(lastGunWave.targetLocation));
        // The main gun fires the shot aimed on the tick before, once the gun has settled on that
        // aim. The same here: the shot that may go now is for the aim ordered last tick, so the
        // gun's heading is compared with that aim, and it goes at the power that aim assumed.
        // A gun that finished some other turn (a shield's) is not on target. SHIELD-2: the shot
        // aimed before a shield was found is held, as aimAndFire holds it.
        boolean heldAim = shieldAimTime == in.time() - 1 && !Double.isNaN(shieldAim);
        boolean onTarget = heldAim
            && Math.abs(Math.toDegrees(Angles.normalRelativeAngle(shieldAim - in.gunHeading()))) < 0.05
            && !(carries && !carried);
        double attackPower = onTarget ? shieldAimPower : lastGunWave.bulletPower();
        // END-4: shield mode's attack shots keep the last of our lead too (a shield shot is
        // not an attack and is never held: it is what keeps the lead).
        if (PowerPolicy.holdsShotAt(in.energy(), attackPower, 1, lastEnemyEnergy, smallestEnemyPower)) {
            attackPower = 0;
        }
        ShieldMode.Command c = shield.tick(new ShieldMode.Situation(in.time(), me.x, me.y,
            in.heading(), in.gunHeading(), in.gunHeat(), in.gunCoolingRate(), in.energy(),
            lastEnemyLocation.x, lastEnemyLocation.y, lastEnemyEnergy, aimAngle,
            attackPower, onTarget, mayFire, fieldWidth, fieldHeight));
        if (c == null) {
            shieldAim = Double.NaN;
            return false;
        }
        aimCarriesJitter = carries;
        // The aim is held for next tick's shot only when this tick's gun order is the turn to it.
        boolean turnsToAim = Math.abs(c.gunTurn - Angles.normalRelativeAngle(aimAngle - in.gunHeading())) < 1e-9;
        shieldAim = turnsToAim ? aimAngle : Double.NaN;
        shieldAimTime = in.time();
        shieldAimPower = lastGunWave.bulletPower();
        orders.maxVelocity(Rules.MAX_VELOCITY);
        orders.turnRight(c.bodyTurn);
        orders.ahead(c.ahead);
        orders.turnGunRight(c.gunTurn);
        if (c.firePower > 0) {
            // POW-16: a shield attack shot hides its speed too; an interception keeps the power it needs.
            double shot = c.attack && x5Power ? PowerPolicy.x5(c.firePower, in.energy()) : c.firePower;
            orders.fire(shot);
            if (c.attack) {
                lastGunWave.firingWave = true;
                lastGunWave.firedHeading = in.gunHeading();
                gunController.shotFired(lastGunWave);
                // GUN-5: rated in the class of the power the shield fired at, which it may
                // have cut from the wave's; the sampled gun's phase moves on as for any shot.
                double firedPower = Math.min(in.energy(), shot);
                gunController.shieldAttackFired(lastGunWave, me, in.time(), firedPower,
                    TickBudget.virtualGuns(level));
                lastRealBulletFireTime = in.time();
                shotsSinceOurHit++;
                stats.shotsFired++;
                if (shot >= PowerPolicy.FULL_POWER) stats.fullPowerShots++;
                if (carried) {
                    stats.jitteredShots++;
                    aimJitter.shotFired();
                }
                if (folder != null) folder.ourShot(lastEnemyDistance);
                if (gunCopy != null) gunCopy.ourShot();
                // MOVE-1: it leaves from here along the gun's heading this tick.
                moveController.ourBulletFired(new OurBullet(in.time(), me, in.gunHeading(),
                    firedPower));
            }
        }
        aimedBulletPower = lastGunWave.bulletPower();
        moveController.checkWaves(in.time(), me);
        drainShieldWaveOutcomes();
        if (in.time() - lastScanTime > reacquireAfter) reacquire(in, orders);
        return true;
    }

    /**
     * GHOST-1: one tick of the wall-bump drive. It backs off the nearest wall to a run-up, drives at it for four
     * ticks and fires a power 1.59 shot at the last scanned position at the end of the run-up. The gun's waves,
     * ratings and the surf's shadows are not fed: the drive holds body and gun for the battle. Returns false
     * (the duel drives as usual) while our energy cannot pay for a shot and no run is on.
     */
    private boolean ghostDrive(BotInput in, BotOrders.Builder orders, boolean mayFire) {
        if (in.energy() <= GhostDrive.POWER + 1 && ghost.run() == 0) return false;
        Point2D.Double me = in.location();
        double aimAngle = DiaUtils.absoluteBearing(me, lastGunWave.targetLocation);
        GhostDrive.Command c = ghost.tick(new GhostDrive.Situation(in.x(), in.y(), in.heading(), in.velocity(),
            in.energy(), in.gunHeat(), in.gunCoolingRate(), in.gunHeading(), in.gunTurnRemaining(), aimAngle,
            mayFire, fieldWidth, fieldHeight));
        orders.maxVelocity(c.maxVelocity);
        orders.turnRight(c.bodyTurn);
        orders.ahead(c.ahead);
        orders.turnGunRight(c.gunTurn);
        if (c.firePower > 0) {
            orders.fire(c.firePower);
            lastFiredPower = c.firePower;
            lastRealBulletFireTime = in.time();
            shotsSinceOurHit++;
            stats.shotsFired++;
            if (folder != null) folder.ourShot(lastEnemyDistance);
            if (gunCopy != null) gunCopy.ourShot();
            moveController.ourBulletFired(new OurBullet(in.time(), me, in.gunHeading(), c.firePower));
        }
        moveController.checkWaves(in.time(), me);
        drainShieldWaveOutcomes();
        if (in.time() - lastScanTime > reacquireAfter) reacquire(in, orders);
        return true;
    }

    /**
     * SHIELD-5: the waves that broke on us while shield mode drove, which checkDistance does
     * not see. Their misses are counted in the battle's hit rates, as checkDistance counts
     * them (POW-11: a hit rate is a battle-long fact about the enemy's gun, and the lead
     * regime reads it, so a shield that stays still must not make the enemy look worse at
     * hitting than it is). Their outcomes are then dropped: the rolling window, the
     * move-flavour policy and the distance controller learn how well our movement does, and
     * an outcome against a robot sitting still says nothing about that. Left in the queue they
     * would reach those policies in a lump when shield mode is left.
     */
    private void drainShieldWaveOutcomes() {
        java.util.List<Boolean> outcomes = moveController.takeBrokenWaveOutcomes();
        java.util.List<Double> powers = moveController.takeBrokenWavePowers();
        for (int i = 0; i < outcomes.size(); i++) {
            // A hit was counted when its HitByBullet event arrived.
            if (!outcomes.get(i)) countTheirs(powers.get(i), false);
        }
    }

    /**
     * MIR-1: the angle at the reflection of our planned position at the shot's arrival, the
     * detector's lag; NaN when the plan cannot answer.
     */
    private double mirrorAim(BotInput in, Point2D.Double myNext) {
        mirrorDrive.follow(currentState(in));
        double speed = Rules.getBulletSpeed(Math.max(aimedBulletPower, Rules.MIN_BULLET_POWER));
        // The shot leaves next tick from where the plan puts us, which turns and accelerates;
        // myNext, a straight-line guess, stands in when the plan has no answer, or when sentries
        // are about (GATE-3: the fence may replace the plan's drive after this aim).
        Point2D.Double planned = in.numSentries() > 0 ? null
            : mirrorDrive.plannedLocation(in.time() + 1);
        Point2D.Double from = planned != null ? planned : myNext;
        return mirrorDrive.aim(from, in.time() + 1, speed, mirror.lag(),
            p -> new Point2D.Double(MirrorDetector.mirrorX(p.x, battleField.width),
                MirrorDetector.mirrorY(p.y, battleField.height)),
            t -> {
                RobotState s = myStateLog.getState(t);
                return s == null ? null : s.location;
            });
    }

    /**
     * Fires if the gun is cool and on target; returns whether it fired. A shot marks the gun
     * wave it was aimed from as a firing wave (which is what the main gun learns from), fires
     * the virtual guns' bullets from the same wave unless the tick budget forbids it, and is
     * counted in the round's statistics and the profile's shot log. Without the conductor's
     * permission (WEAVE-3) no shot leaves.
     */
    private boolean fireIfGunTurned(BotInput in, BotOrders.Builder orders, double bulletPower,
                                    Point2D.Double myNext, boolean virtualGuns,
                                    boolean mayFire) {
        // 1.20 compared getGunTurnRemaining(), which is in degrees, with 0.05, so the gun
        // has to be within 0.05 degrees. Kept exactly as it was; S1 changes no behaviour.
        // SHIELD-2: once a shielder is found, hold the shot the gun settled on before, since
        // that aim is the predictable one. SHIELD-7: a mirror aim is never held.
        // GUN-44: the bait shot is meant to be read, so it is never held for that.
        boolean predictable = !baitOn && AimJitter.holdsShot(shieldDetector.shielded(), aimCarriesJitter, aimIsMirror);
        // POW-10: the shot goes at the aimed power, lowered to what our energy can pay for if a
        // hit on us since the aim has made it dear, and only held when no power can be paid for.
        // The holds that stay are intentional: SHIELD-2's (a shielder predicts the settled
        // aim), the conductor's fire permission (WEAVE-3) and a gun that is hot or off target.
        // END-4: the last of our lead is kept once the enemy can no longer fire.
        double firePower = PowerPolicy.payable(bulletPower, in.energy());
        // POW-16: an x.x5 power whose speed the opponent misreads from our energy drop, for an opponent the table names.
        // GLIDE-1: a shot on a touch keeps its full power.
        if (x5Power && !gliding && !Double.isNaN(firePower)) firePower = PowerPolicy.x5(firePower, in.energy());
        boolean end4 = !Double.isNaN(firePower) && PowerPolicy.holdsLastShot(in.energy(), firePower,
            lastEnemyEnergy, smallestEnemyPower);
        if (end4 != end4Holding) {
            end4Holding = end4;
            emitPolicy(round, in.time(), "power", firePower, Double.NaN, end4 ? "end_4" : "end_4_off");
        }
        // POW-21: against an opponent the table names, a shot waits until the gap since our last real shot is
        // spent (a disabled enemy is shot at once): fewer shots in a long low-power war where both hit rates sit
        // under 1/7, so each shot costs its shooter more energy than it takes.
        // GLIDE-1: the glide times each slide to end as the gun cools, so no gap is waited for.
        boolean gapHold = (gapHolds(in) && !gliding) || raceHold;
        // POW-28: bait holds fire for baitTicks after a heavy shot (the enemy copies the power of our last shot, so it
        // keeps firing heavy while no new shot comes); rhythm follows each normal shot by rhythmTiny tiny ones.
        if (baitTicks > 0 && lastNormalHeavyFireTime > 0 && lastEnemyEnergy > 0
                && in.time() >= lastNormalHeavyFireTime
                && in.time() - lastNormalHeavyFireTime < baitTicks && enemiesTotal <= 1) gapHold = true;
        if (in.gunHeat() == 0 && Math.abs(Math.toDegrees(in.gunTurnRemaining())) < 0.05
                && !Double.isNaN(firePower) && lastGunWave != null && !predictable
                && mayFire && !end4 && !gapHold) {
            orders.fire(firePower);
            if (CHANCE_LOG) {
                int pc = BattleHitRates.classOf(firePower);
                telemetry.emit("SC," + round + "," + in.time() + "," + String.format(java.util.Locale.ROOT, "%.3f,%.1f,%.5f,%.4f,%.4f,%d,%d",
                    firePower, lastGunWave.sourceLocation.distance(lastGunWave.targetLocation), in.gunHeading(), gunController.lastHitChance(),
                    ourRates.estimate(pc).value(), ourRates.shots(pc), pc));
            }
            lastFiredPower = firePower;
            rhythmCount++;
            lastNormalHeavyFireTime = firePower >= 1.5 ? in.time() : 0;
            lastGunWave.firingWave = true;
            lastGunWave.firedHeading = in.gunHeading();
            gunController.shotFired(lastGunWave, firePower);
            // POW-10: the wave carries the power really fired, so the virtual guns' bullets
            // and the learning use its speed and arrival, not the aimed power's.
            if (firePower != lastGunWave.bulletPower()) {
                lastGunWave.setBulletPower(firePower);
                lastGunWave.setWallDistances();
            }
            // TIME-1: at the lowest computation level the virtual guns are not scored.
            // GUN-5: the virtual guns are rated in the class of the power the bullet really
            // went at; the sampled gun's phase moves on with every real shot.
            if (virtualGuns) gunController.fireVirtualBullets(lastGunWave, myNext, in.time(), firePower);
            gunController.shotFired();
            lastRealBulletFireTime = in.time();
            shotsSinceOurHit++;
            stats.shotsFired++;
            if (firePower >= PowerPolicy.FULL_POWER) stats.fullPowerShots++;
            if (aimCarriesJitter) stats.jitteredShots++;
            if (aimIsMirror) stats.mirrorShots++;
            if (folder != null) folder.ourShot(lastEnemyDistance);
            if (gunCopy != null) gunCopy.ourShot();
            return true;
        }
        return false;
    }

    /**
     * POW-21: whether the fire gap holds our shot now: the gap since our last real shot is not spent and the
     * enemy is alive.
     */
    private boolean gapHolds(BotInput in) {
        return fireGap > 0 && lastEnemyEnergy > 0 && lastRealBulletFireTime > 0
            && in.time() >= lastRealBulletFireTime && in.time() - lastRealBulletFireTime < fireGap;
    }

    /**
     * RADAR-1: the lock only turns the radar when a scan arrives, so a missed scan (after a
     * skipped turn, say) could leave it still for the rest of the round, blind to every
     * shot. Sweep toward where the enemy was last seen until a scan comes back.
     *
     * <p>An infinite turn keeps the radar going at its full 45 degrees a tick, in the
     * shorter direction toward the last bearing, and the next scan's lock replaces it.</p>
     */
    private void reacquire(BotInput in, BotOrders.Builder orders) {
        double toEnemy = Angles.normalRelativeAngle(lastEnemyAbsBearing - in.radarHeading());
        boolean left = toEnemy < 0;
        // RADAR-2: the sweep turns back each time it passes the last bearing, so it only covers the 45 degrees
        // around it. An enemy that left that arc while turns were skipped is never found that way: after a few
        // sweeps with no scan the radar keeps its direction and goes all the way round. Not once the enemy is dead
        // (nothing is left to find), nor on a field with sentry robots, whose scans the Duel does not take.
        if (reacquireRun >= REACQUIRE_COMMIT && in.others() > 0 && in.numSentries() == 0) {
            left = reacquireLeft;
        } else {
            reacquireLeft = left;
        }
        reacquireRun++;
        orders.turnRadarRight(left ? Double.NEGATIVE_INFINITY : Double.POSITIVE_INFINITY);
        stats.radarReacquired++;
    }

    /** RADAR-2: the sweeps toward the last bearing before the radar keeps one direction. */
    static final int REACQUIRE_COMMIT = 4;
    /** RADAR-2: the reacquire ticks since the last scan. */
    private int reacquireRun;
    /** RADAR-2: the direction of the last free sweep, which the full turn keeps. */
    private boolean reacquireLeft;

    /**
     * The profile of this battle's opponent, or null before the first scan or without memory.
     *
     * @return the profile being folded into, including the rounds folded so far
     */
    public hadur117.core.memory.OpponentProfile profile() {
        return folder == null ? null : folder.profile();
    }

    /**
     * The battle's opening (S4); {@link Opening#STRANGER} before the first scan or without memory.
     *
     * @return what the opening book chose
     */
    public Opening opening() {
        return opening;
    }

    /**
     * The surf's danger views whose thresholds are met now (ADAPT-2, DIAL-1).
     *
     * @return the names of the views switched on
     */
    public java.util.List<String> dangerViewsOn() {
        return moveController.viewsOn();
    }

    /**
     * The gun seed's weight now (ADAPT-3, RES-4), or NaN without a profile.
     *
     * @return the weight of each seeded gun sample relative to a live one (1)
     */
    public double gunSeedWeight() {
        return gunSeedTrust == null ? Double.NaN : gunSeedTrust.weight().value();
    }

    /**
     * The surf seed's weight now, or NaN without a profile (ADAPT-3, RES-4).
     *
     * @return the weight of each seeded surf sample relative to a live one (1)
     */
    public double surfSeedWeight() {
        return surfSeedTrust == null ? Double.NaN : surfSeedTrust.weight().value();
    }

    /**
     * Whether seeds are still being replayed into the views.
     *
     * @return true while the seed loader has samples left
     */
    public boolean seedsLoading() {
        return seedLoader != null;
    }

    /**
     * Seed samples replayed into the views so far this battle (ADAPT-3).
     *
     * @return the count, gun and surf together
     */
    public int seedsReplayed() {
        return seedsReplayed;
    }

    /**
     * S5: the distance the surf is steering to now.
     *
     * @return the target distance in px (DIST-1, END-1)
     */
    public double targetDistance() {
        return surfMover.desiredDistance();
    }

    /**
     * S6: the movement flavour reached (MOVE-2).
     *
     * @return the last step added, {@code BASE} before any
     */
    public MoveFlavour.Step moveFlavour() {
        return flavour.step();
    }

    /**
     * S6: how the surf picks its spot for the wave being surfed.
     *
     * @return the three options, or go-to surfing (MOVE-2)
     */
    public SurfMover.Mode surfMode() {
        return surfMover.mode();
    }

    /**
     * S6: enemy firing waves one of our bullets has shadowed this round (MOVE-1).
     *
     * @return the number of shadowed waves
     */
    public int shadowedWaves() {
        return moveController.shadowedWaves();
    }

    /**
     * MOVE-1: how many times a wave's shadows were computed this round.
     *
     * @return the number of shadow computations, a cost measure
     */
    public int shadowComputations() {
        return moveController.shadowComputations();
    }

    /**
     * S5: the endgame state as of the last duel tick.
     *
     * @return none, finishing (END-1) or ramming (END-2)
     */
    public Endgame.State endgame() {
        return endgame;
    }

    /** GUN-65: how much cover counts against a hit now: their gun's expected damage a shot on the plan against ours. */
    private double spanLean(double ourPower) {
        double theirDamage = 0;
        int n = 0;
        for (PlanInterval p : moveController.planIntervals()) {
            theirDamage += Rules.getBulletDamage(p.wave.bulletPower());
            n++;
        }
        Estimate theirs = theirWindow.estimate();
        if (n == 0 || theirs == null || !(theirs.value() == theirs.value())) return 1.0;
        return hadur117.core.gun.SpanGun.coverLean(theirs.value(), theirDamage / n,
            gunController.spanHitRate(lastGunWave.botName), Rules.getBulletDamage(ourPower));
    }

    /**
     * S5: our rolling hit rate, over our last duel bullets (DIST-1, POW-2).
     *
     * @return the rate with its margin of error
     */
    public Estimate ourRollingHitRate() {
        return ourWindow.estimate();
    }

    /**
     * S5: their rolling hit rate, over their last firing waves to break on us (DIST-1, POW-2).
     *
     * @return the rate with its margin of error
     */
    public Estimate theirRollingHitRate() {
        return theirWindow.estimate();
    }

    /** POW-11: counts one resolved duel bullet of ours, in the battle's rates and the round's counters. */
    private void countOurs(double power, boolean hit) {
        ourRates.record(power, hit);
        race.ours(power, hit);
        int c = BattleHitRates.classOf(power);
        stats.ourShotsByClass[c]++;
        if (hit) stats.ourHitsByClass[c]++;
    }

    /** POW-11: counts one resolved enemy bullet, in the battle's rates and the round's counters. */
    private void countTheirs(double power, boolean hit) {
        theirRates.record(power, hit);
        race.theirs(power, hit);
        int c = BattleHitRates.classOf(power);
        stats.theirShotsByClass[c]++;
        if (hit) stats.theirHitsByClass[c]++;
    }

    /** The gun's reading of the regime's call (POW-7 to POW-9). */
    private static GunController.Stakes stakes(PowerPolicy.Lead lead) {
        switch (lead) {
            case CHAFF: return GunController.Stakes.CHAFF;
            case DEFAULT: return GunController.Stakes.DEFAULT;
            default: return GunController.Stakes.NORMAL;
        }
    }

    /**
     * POW-11: our battle-long counts by power class.
     *
     * @return the live counters
     */
    public BattleHitRates ourBattleRates() {
        return ourRates;
    }

    /**
     * POW-11: their battle-long counts by power class.
     *
     * @return the live counters
     */
    public BattleHitRates theirBattleRates() {
        return theirRates;
    }

    /**
     * Writes a {@code P,round,tick,policy,value,margin,setting} record; a NaN value or margin
     * is written as {@code -}.
     */
    /**
     * MATCH-1: re-reads whether the guns already favour us, from the battle-long rates, and
     * marks a change with a {@code P,...,match,...} record. Duel only: with others about the
     * rates mix opponents.
     */
    private void updateMatchup(long time) {
        boolean won = enemiesTotal <= 1 && Matchup.won(ourRates.estimate(), theirRates.estimate(), matchWon);
        if (won != matchWon) {
            matchWon = won;
            Estimate ours = ourRates.estimate();
            emitPolicy(round, time, "match", ours.value(), ours.margin(), won ? "match_won" : "match_open");
        }
    }

    /**
     * MATCH-1: whether this battle's duel reads as won on the guns.
     *
     * @return the reading as of the last tick driven
     */
    public boolean matchWon() {
        return matchWon;
    }

    /**
     * MOVE-98: an enemy bullet's heading teaches the reversal-timing detector, where it is on; a
     * change in whether the gun counts as reversal-timed is logged as policy {@code revtiming}.
     */
    private void learnReversalTiming(long time, Wave wave, double heading) {
        // MOVE-99: the feature-keyed aim learns from the same bullets.
        if (surfMover.featureAim() != null) surfMover.featureAim().observe(wave, wave.guessFactor(heading));
        if (!surfMover.reversalAutoLearning()) return;
        ReversalTiming timing = surfMover.reversalTiming();
        boolean was = timing.keyed();
        timing.observe(wave.targetTicksSinceReversal, wave.guessFactor(heading));
        if (timing.keyed() != was) {
            emitPolicy(round, time, "revtiming", timing.correlation(), timing.samples(), timing.keyed() ? "on" : "off");
        }
    }

    private void emitPolicy(int round, long time, String policy, double value, double margin,
                            String setting) {
        telemetry.emit(String.format(Locale.ROOT, "P,%d,%d,%s,%s,%s,%s", round, time, policy,
            Double.isNaN(value) ? "-" : String.format(Locale.ROOT, "%.4f", value),
            Double.isNaN(margin) ? "-" : String.format(Locale.ROOT, "%.4f", margin), setting));
    }

    /** Makes free text safe inside a CSV record: commas become ';' and line breaks spaces. */
    private static String clean(String s) {
        return s.replace(',', ';').replace('\n', ' ');
    }

    /** Ticks until a gun at {@code gunHeat} can fire, at the battle's cooling rate. */
    private static long ticksUntilGunCool(double gunHeat, BotInput in) {
        return Math.round(Math.ceil(gunHeat / in.gunCoolingRate()));
    }

    /**
     * CONF-4: where the no-wave orbit takes the enemy to be (a wave in the air is surfed from its own firing position): its last scanned position carried
     * {@link #orbitLead} ticks along its heading at its speed, kept inside the field a robot can reach.
     */
    private Point2D.Double orbitCentre() {
        if (orbitLead <= 0 || lastEnemyState == null || lastEnemyLocation == null) return lastEnemyLocation;
        double d = lastEnemyState.velocity * orbitLead;
        double x = lastEnemyLocation.x + Math.sin(lastEnemyState.heading) * d;
        double y = lastEnemyLocation.y + Math.cos(lastEnemyState.heading) * d;
        return new Point2D.Double(Math.max(18, Math.min(fieldWidth - 18, x)),
            Math.max(18, Math.min(fieldHeight - 18, y)));
    }

    /** Our state now, as the predictor and the surf take it. */
    private static RobotState currentState(BotInput in) {
        return RobotState.newBuilder()
            .setLocation(in.location())
            .setHeading(in.heading())
            .setVelocity(in.velocity())
            .setTime(in.time()).build();
    }
}
