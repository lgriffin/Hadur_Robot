package hadur117.core.shieldmode;

import hadur117.core.physics.ShotDodger;

import java.util.Collections;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;

/**
 * The opponents shield mode applies to (SHIELD-5): Hadur's own list, read by the adapter from
 * a class in the robot jar and handed to the core as lines of text. The core does no I/O
 * (RES-6), so this class only parses and matches.
 *
 * <p>One robot per line; blank lines and lines starting with {@code #} are ignored. A line is
 * a robot's name as Robocode lists it, {@code package.Class version}, or the name alone
 * without the version. Every line matches every version of its robot (SHIELD-26): the version
 * a line carries records the version it was benched on, and a line carries over when the
 * robot ships a new version, because a robot's name never changes while its version does
 * ({@code apv.test.Virus 0.6.1} and {@code apv.test.Virus} both match {@code apv.test.Virus
 * 0.6.2}). Matching is exact and case-sensitive: never a prefix, so
 * {@code apv.test.Virus} does not match {@code apv.test.VirusX}. Runs of white space in a
 * line count as one space.</p>
 *
 * <p>Two more kinds of line, matched by the same rule (SHIELD-17, SHIELD-18):
 * {@code shield-move: name} names an opponent the shield's opening drive is for, and
 * {@code shield-aim: predictor offset name} gives an opponent's shipped aim, its best predictor
 * (from 0) and that predictor's offset in radians. A malformed aim line is skipped.</p>
 *
 * <p>At most {@link #MAX_ENTRIES} entries of each kind are kept (RES-2).</p>
 */
public final class ShieldList {

    /** The most entries a list keeps. DrussGT's own list has 357. */
    public static final int MAX_ENTRIES = 4096;

    /** The list with nobody on it: shield mode never starts. */
    public static final ShieldList NONE = new ShieldList(Collections.<String>emptySet(),
        Collections.<String>emptySet(), Collections.<String, double[]>emptyMap(), Collections.<String>emptySet(),
        Collections.<String, Integer>emptyMap());

    /** SHIELD-17: a line starting with this names an opponent for the shield's opening drive. */
    public static final String MOVE_PREFIX = "shield-move:";
    /** SHIELD-18: a line starting with this gives an opponent's shipped aim. */
    public static final String AIM_PREFIX = "shield-aim:";
    /** DODGE-3: a line starting with this names an opponent the duel surf dodges simple aims against. */
    public static final String DODGE_PREFIX = "shot-dodge:";
    /**
     * DODGE-4: a line starting with this, {@code shot-dodge2: expert name}, names an opponent the
     * shot-dodge planner (DODGE-6) is for, with the expert shipped for it (DODGE-2's index), or -1
     * to learn it in the battle.
     */
    public static final String DODGE_PLAN_PREFIX = "shot-dodge2:";
    /** POISON-2: a line starting with this names an opponent the duel plays stop-and-go against (WavePoison). */
    public static final String STOP_GO_PREFIX = "stop-go:";
    /** POISON-2: the same with the reverse crawl two ticks before the enemy's gun is ready (WavePoisonShift). */
    public static final String STOP_GO_SHIFT_PREFIX = "stop-go2:";

    /** MOVE-28: a line starting with this names an opponent the duel plays MOVE-13's stop-and-start against. */
    public static final String HEAT_JIT_PREFIX = "heat-jit:";
    /** GUN-11: a line starting with this names an opponent the duel gun aims at with GUN-8 to GUN-10 on. */
    public static final String GUN_STACK_PREFIX = "gun-stack:";
    /** SHIELD-19: a line starting with this names an opponent SHIELD-11 leaves the battle against at 400 damage. */
    public static final String EXIT_LATE_PREFIX = "shield-exit4:";
    /** SHIELD-19: a line starting with this names an opponent SHIELD-11 takes no damage exit against. */
    public static final String EXIT_OFF_PREFIX = "shield-exit0:";
    /** SHIELD-21: a line starting with this names an opponent shield mode plans its shots still against (SHIELD-20). */
    public static final String STILL_PREFIX = "shield-still:";
    /** SHIELD-33: a line starting with this names an opponent whose sub-0.1 shots shield mode builds waves for. */
    public static final String TINY_PREFIX = "shield-tiny:";
    /** SHIELD-27: a line starting with this names an opponent shield mode breaks off a close start against. */
    public static final String CLOSE_BREAK_PREFIX = "shield-break:";
    /** SHIELD-36: a line starting with this names an opponent shield mode leaves the round against after unpredicted hits. */
    public static final String ROUND_BAIL_PREFIX = "shield-bail:";
    /** SHIELD-35: a line starting with this names an opponent shield mode yields the drive to inside 150 px. */
    public static final String CLOSE_YIELD_PREFIX = "shield-yield:";
    /** SHIELD-40: a line starting with this names an opponent shield mode keeps its attack shots against. */
    public static final String SHIELD_FIRE_PREFIX = "shield-fire:";
    /** MOVE-78: a line starting with this names a charger whose contact the duel slides out of before the ram escape drives. */
    public static final String CONTACT_SLIDE_PREFIX = "contact-slide:";
    /** GUN-12: a line starting with this names an opponent the duel gun fires against with free gun on (GUN-9). */
    public static final String FREE_GUN_PREFIX = "free-gun:";
    /** GUN-30: a line starting with this names an opponent the duel gun aims at with the main and anti-surfer guns mixed. */
    public static final String GUN_MIX_PREFIX = "gun-mix:";
    /** MOVE-90: a line starting with this names an opponent the duel flattens its movement against only while a POW-21 fire gap holds our shot. */
    public static final String HOLD_FLAT_PREFIX = "hold-flat:";
    /**
     * MOVE-80: a line starting with this gives an opponent's movement regime length, in ticks (0 for a round),
     * then the name ({@code "ticks name"}). Held to 0 or [{@link #REGIME_MIN}, {@link #REGIME_MAX}].
     */
    public static final String REGIME_SWITCH_PREFIX = "regime-switch:";
    /**
     * CONF-1: a line starting with this gives an opponent's settings, then the name
     * ({@code "key=value,key=value name"}); {@link Knob} lists the keys and {@link OpponentConfig} the form.
     * Lines for one opponent add up, a later line's value winning where two set one knob.
     */
    public static final String CONFIG_PREFIX = "config:";
    /** MOVE-102: a row of the fitted price recalibration table, {@code "<price floor> <hit rate>"}. */
    public static final String DANGER_CAL_PREFIX = "danger-cal:";
    /** MOVE-80: the shortest regime a line may ask for, in ticks. */
    public static final int REGIME_MIN = 100;
    /** MOVE-80: the longest regime a line may ask for, in ticks. */
    public static final int REGIME_MAX = 5000;
    /** MOVE-32: a line starting with this names an opponent the duel surfs with the flattener views on (MOVE-24 undone). */
    public static final String FLAT_ON_PREFIX = "flat-on:";
    /** MOVE-34: a line starting with this names an opponent the duel surfs with the learning-gun mimics as aim members (MOVE-33). */
    public static final String MIMIC_ON_PREFIX = "mimic-on:";
    /** POW-15: a line starting with this names an opponent the duel never fires the full-power rules (POW-1 to POW-4) at. */
    public static final String FULL_OFF_PREFIX = "full-off:";
    /** POW-16: a line starting with this names an opponent the duel fires only x.x5 powers at. */
    public static final String X5_POWER_PREFIX = "x5-power:";
    /** POW-17: a line starting with this names an opponent the duel picks its power against by the energy race. */
    public static final String RACE_POWER_PREFIX = "race-power:";
    /** RAM-11: the prefix of a line naming an opponent whose shots the rammer escape also dodges as circular aims. */
    public static final String RAM_CIRC_PREFIX = "ram-circ:";
    /** RAM-14: a line starting with this names a rammer whose shots the escape weighs twice as heavily (HIT_COST 120 px, not 60). */
    public static final String RAM_HEAVY_PREFIX = "ram-heavy:";
    /** MIR-2: a line starting with this names an opponent the duel never runs MIR-1 against. */
    public static final String MIRROR_OFF_PREFIX = "mirror-off:";
    /** SHIELD-25: a line starting with this names an opponent shield mode never fires a shot under {@link ShieldMode#FLOOR_POWER} at. */
    public static final String FLOOR_PREFIX = "shield-floor:";
    /** POW-18: a line starting with this names an opponent the duel's main gun never fires above {@code DuelController.CAP_POWER} at (shield interceptions keep their own power). */
    public static final String POWER_CAP_PREFIX = "power-cap:";
    /** POW-18: a line starting with this names an opponent the main gun never fires above {@code DuelController.CAP_POWER_HALF} at. */
    public static final String POWER_CAP5_PREFIX = "power-cap5:";
    /** POW-19: a line starting with this names an opponent the duel fires at least {@code DuelController.HARD_POWER} at while our energy is high. */
    public static final String HARD_FIRE_PREFIX = "hard-fire:";
    /** MOVE-44: a line starting with this names an opponent whose exact-velocity pattern matcher the duel defeats by never driving at exactly full speed or exactly zero. */
    public static final String VEL_JITTER_PREFIX = "velocity-jitter:";
    /** MOVE-45: a line starting with this names an opponent whose rounded-velocity pattern matcher the duel defeats by a random top speed of 7 to 8 each tick. */
    public static final String SPEED_BAND_PREFIX = "speed-band:";
    /** MOVE-46: a line starting with this names an opponent the duel rams, once disabled, only after its last waves have passed. */
    public static final String RAM_WAIT_PREFIX = "ram-wait:";
    /** MOVE-47: the prefix of a per-opponent steady-orbit line. */
    public static final String STEADY_ORBIT_PREFIX = "steady-orbit:";
    /** RAM-15: a line starting with this names a slow charger the duel backs away from at full speed while it closes in. */
    public static final String RAM_FLEE_PREFIX = "ram-flee:";
    /** RAM-17: a line starting with this names a rammer whose shots the escape dodges as +-4 degree fans at RAM-14's weight. */
    public static final String RAM_FAN_PREFIX = "ram-fan:";
    /** RAM-18: a line starting with this names a rammer the escape bends away from its own line of travel after each of its shots. */
    public static final String RAM_BEND_PREFIX = "ram-bend:";
    /** RAM-20: a line starting with this names a rammer whose shots the escape dodges by the aims learned from its own bullets. */
    public static final String RAM_LEARN_PREFIX = "ram-learn:";
    /** RAM-21: a line starting with this names a rammer confirmed from the battle's first scan. */
    public static final String RAM_KNOWN_PREFIX = "ram-known:";
    /** MOVE-56: a line starting with this names an opponent whose truncated-lateral-velocity pattern matcher a mimic joins the danger for. */
    public static final String PATTERN_MIMIC_PREFIX = "pm-mimic:";
    /** MOVE-58: a line starting with this names an opponent whose cw.megas-form pattern matcher a mimic joins the danger for. */
    public static final String PATTERN_MEGAS_PREFIX = "pm-megas:";
    /** MOVE-67: a line starting with this names an opponent against which the simple aim members stand at weight 1.0. */
    public static final String AIM_WEIGHT_PREFIX = "aim-weight:";
    /** MOVE-71: a line starting with this names a mostly head-on shooter whose fire bearing gets a danger floor. */
    public static final String HEAD_ON_FLOOR_PREFIX = "head-on-floor:";
    /**
     * SKEY-2: a line starting with this gives an opponent's surf key: nine multipliers on the hit
     * views' key weights, one on the kernel width, then the name ({@code "m1 ... m9 bw name"}).
     */
    public static final String SURF_KEY_PREFIX = "surf-key:";
    /**
     * COPY-2: a line starting with this names an opponent the duel runs a bred copy of the gun against:
     * the genome ({@code family;gene=value;...}, no spaces) then the name.
     */
    public static final String COPY_PREFIX = "copy:";
    /** SKEY-2: the numbers a surf-key line carries before the name. */
    public static final int SURF_KEY_VALUES = 10;
    /**
     * POW-20: a line starting with this gives an opponent's power bands: four multipliers on the duel's chosen power
     * while our energy is 20-40, 40-60, 60-80 and 80 or more, then the name ({@code "m1 m2 m3 m4 name"}).
     */
    public static final String POWER_BAND_PREFIX = "power-band:";
    /** POW-20: the numbers a power-band line carries before the name. */
    public static final int POWER_BAND_VALUES = 4;
    /**
     * DIST-4: a line starting with this pins an opponent's duel distance: the surf's desired
     * distance in px, then the name ({@code "px name"}). Held to [{@link #DIST_PIN_MIN}, {@link #DIST_PIN_MAX}].
     */
    public static final String DIST_PIN_PREFIX = "dist-pin:";
    /**
     * MOVE-79: as {@link #DIST_PIN_PREFIX} ({@code "px name"}), but the pin is hard: the surf's danger and attack
     * angles hold to it. A hard line for a name replaces any soft one.
     */
    public static final String DIST_PIN_HARD_PREFIX = "dist-pin-hard:";
    /**
     * POW-21: a line starting with this gives an opponent's least gap between the duel's real shots, in ticks, then the
     * name ({@code "ticks name"}). Held to [{@link #FIRE_GAP_MIN}, {@link #FIRE_GAP_MAX}].
     */
    public static final String FIRE_GAP_PREFIX = "fire-gap:";
    /** POW-21: the shortest gap a line may ask for, in ticks (about the gun's own cooling at 0.1 power). */
    public static final int FIRE_GAP_MIN = 12;
    /** POW-21: the longest gap a line may ask for, in ticks. */
    public static final int FIRE_GAP_MAX = 200;
    /**
     * GUN-28: a line starting with this names an opponent the duel aims at with the static guess-factor histogram,
     * after the given number of broken firing waves ({@code "waves name"}). Held to [{@link #STATIC_GF_MIN},
     * {@link #STATIC_GF_MAX}].
     */
    public static final String STATIC_GF_PREFIX = "static-gf:";
    /** GUN-28: the fewest broken firing waves a line may ask for before the histogram aims. */
    public static final int STATIC_GF_MIN = 10;
    /** GUN-28: the most broken firing waves a line may ask for before the histogram aims. */
    public static final int STATIC_GF_MAX = 500;
    /**
     * SHIELD-38: a line starting with this sets how far shield mode steps aside on the tick
     * before a shield shot at an opponent, in px, then the name ({@code "px name"}). Held to
     * [{@link #SHIELD_STEP_MIN}, {@link #SHIELD_STEP_MAX}].
     */
    public static final String SHIELD_STEP_PREFIX = "shield-step:";
    /** SHIELD-38: the shortest step a line may ask for, in px. */
    public static final double SHIELD_STEP_MIN = 0.05;
    /** SHIELD-38: the longest step a line may ask for, in px: one tick's acceleration from a stand. */
    public static final double SHIELD_STEP_MAX = 1.0;
    /** DIST-4: the closest a pin may ask for, in px. */
    public static final double DIST_PIN_MIN = 150;
    /** DIST-4: the furthest a pin may ask for, in px. */
    public static final double DIST_PIN_MAX = 900;
    /** MOVE-28: the per-opponent switch's bit in {@link #switches}. */
    static final int HEAT_JIT = 1;
    /** GUN-11: the per-opponent switch's bit in {@link #switches}. */
    static final int GUN_STACK = 2;
    /** SHIELD-19: the per-opponent switches' bits in {@link #switches}. */
    static final int EXIT_LATE = 4;
    static final int EXIT_OFF = 8;
    /** SHIELD-21: the per-opponent still switch's bit in {@link #switches}. */
    static final int STILL = 16;
    /** MOVE-32: the per-opponent flattener switch's bit in {@link #switches}. */
    static final int FLAT_ON = 32;
    /** MOVE-34: the per-opponent mimic switch's bit in {@link #switches}. */
    static final int MIMIC_ON = 64;
    /** POW-15: the per-opponent full-power-off switch's bit in {@link #switches}. */
    static final int FULL_OFF = 128;
    /** POW-16: the per-opponent x.x5 power switch's bit in {@link #switches}. */
    static final int X5_POWER = 256;
    /** POW-17: the per-opponent energy-race power switch's bit in {@link #switches}. */
    static final int RACE_POWER = 1024;
    /** MIR-2: the per-opponent mirror-off switch's bit in {@link #switches}. */
    static final int MIRROR_OFF = 2048;
    /** SHIELD-25: the per-opponent power-floor switch's bit in {@link #switches}. */
    static final int FLOOR = 4096;
    /** POW-18: the per-opponent power-cap switch's bit in {@link #switches}. */
    static final int POWER_CAP = 8192;
    /** POW-18: the per-opponent 0.5 power-cap switch's bit in {@link #switches}. */
    static final int POWER_CAP5 = 16384;
    /** RAM-11: the per-opponent circular-aim dodge switch's bit in {@link #switches}. */
    static final int RAM_CIRC = 32768;
    /** POW-19: the per-opponent hard-fire switch's bit in {@link #switches}. */
    static final int HARD_FIRE = 65536;
    /** MOVE-44: the per-opponent velocity-jitter switch's bit in {@link #switches}. */
    static final int VEL_JITTER = 131072;
    /** MOVE-45: the per-opponent speed-band jitter switch's bit in {@link #switches}. */
    static final int SPEED_BAND = 262144;
    /** RAM-14: the per-opponent heavy rammer-dodge switch's bit in {@link #switches}. */
    static final int RAM_HEAVY = 524288;
    /** MOVE-46: the per-opponent ram-wait switch's bit in {@link #switches}. */
    static final int RAM_WAIT = 1048576;
    /** MOVE-47: the per-opponent steady-orbit switch's bit in {@link #switches}. */
    static final int STEADY_ORBIT = 2097152;
    /** RAM-15: the per-opponent ram-flee switch's bit in {@link #switches}. */
    static final int RAM_FLEE = 4194304;
    /** RAM-17: the per-opponent fan rammer-dodge switch's bit in {@link #switches}. */
    static final int RAM_FAN = 8388608;
    /** RAM-18: the per-opponent escape-bend switch's bit in {@link #switches}. */
    static final int RAM_BEND = 16777216;
    /** RAM-20: the per-opponent learned-shot-model switch's bit in {@link #switches}. */
    static final int RAM_LEARN = 67108864;
    /** RAM-21: the per-opponent known-rammer switch's bit in {@link #switches}. */
    static final int RAM_KNOWN = 134217728;
    /** MOVE-56: the per-opponent pattern-matcher mimic's bit in {@link #switches}. */
    static final int PATTERN_MIMIC = 33554432;
    /** SHIELD-33: the per-opponent tiny-shot wave switch's bit in {@link #switches}. */
    static final int TINY = 268435456;
    /** MOVE-58: the cw.megas-form mimic's bit. */
    static final int PATTERN_MEGAS = 536870912;
    /** MOVE-67: the aim-weight bit. */
    static final int AIM_WEIGHT = 1073741824;
    /** MOVE-71: the head-on floor bit. */
    static final int HEAD_ON_FLOOR = 512;

    private final Set<String> entries;
    /** SHIELD-17: the opening-drive list. */
    private final Set<String> moves;
    /** SHIELD-18: name to {predictor, offset}. */
    private final Map<String, double[]> aims;
    /** DODGE-3: the simple-aim dodge list. */
    private final Set<String> dodges;
    /** POISON-2: name to the reverse crawl's ticks before the enemy's gun is ready (1 or 2). */
    private final Map<String, Integer> stopGo;
    /** DODGE-4: name to the shipped expert, -1 for none. */
    private Map<String, Integer> dodgePlans = Collections.emptyMap();
    /** MOVE-28, GUN-11: name to the per-opponent switches' bits. */
    private Map<String, Integer> switches = Collections.emptyMap();
    /** SKEY-2: name to its surf key (nine weight multipliers, then the kernel width's). */
    private Map<String, double[]> surfKeys = Collections.emptyMap();
    /** COPY-2: the bred gun copies' genomes by name. */
    private Map<String, String> copies = Collections.emptyMap();
    /** POW-20: name to its four power-band multipliers. */
    private Map<String, double[]> powerBands = Collections.emptyMap();
    /** DIST-4: name to its pinned duel distance, in px. */
    private Map<String, Double> distPins = Collections.emptyMap();
    /** SHIELD-38: name to its shield step aside, in px. */
    private Map<String, Double> shieldSteps = Collections.emptyMap();
    /** MOVE-79: the opponents, by name without version, whose {@link #distPins} entry is hard. */
    private Set<String> hardPins = Collections.emptySet();
    /** POW-21: name to its least gap between real shots, in ticks. */
    private Map<String, Integer> fireGaps = Collections.emptyMap();
    /** GUN-28: name to the broken firing waves before the static histogram aims. */
    private Map<String, Integer> staticGfs = Collections.emptyMap();
    /** SHIELD-27: the opponents, by name without version, shield mode breaks off a close start against (every int switch bit is taken). */
    private Set<String> closeBreaks = Collections.emptySet();
    /** SHIELD-35: the opponents, by name without version, shield mode yields the drive to while they are close. */
    private Set<String> closeYields = Collections.emptySet();
    private Set<String> shieldFires = Collections.emptySet();
    /** MOVE-78: the chargers, by name without version, whose contact the duel slides out of first. */
    private Set<String> contactSlides = Collections.emptySet();
    /** SHIELD-36: the opponents, by name without version, shield mode leaves the round against after unpredicted hits. */
    private Set<String> roundBails = Collections.emptySet();
    /** GUN-12: the opponents, by name without version, the duel gun fires against with free gun on. */
    private Set<String> freeGuns = Collections.emptySet();
    /** GUN-30: the opponents, by name without version, the duel gun mixes its main and anti-surfer guns against. */
    private Set<String> gunMixes = Collections.emptySet();
    /** MOVE-90: the opponents, by name without version, the duel flattens against while its fire gap holds. */
    private Set<String> holdFlats = Collections.emptySet();
    /** MOVE-80: name to its movement regime length, in ticks (0 for a round). */
    private Map<String, Integer> regimeSwitches = Collections.emptyMap();
    /** CONF-1: name without version to its settings. */
    private Map<String, OpponentConfig> configs = Collections.emptyMap();
    private hadur117.core.move.DangerCalibration priceCalibration;

    private ShieldList(Set<String> entries, Set<String> moves, Map<String, double[]> aims,
                       Set<String> dodges, Map<String, Integer> stopGo) {
        this.entries = entries;
        this.moves = moves;
        this.aims = aims;
        this.dodges = dodges;
        this.stopGo = stopGo;
    }

    /**
     * Reads a list from its lines.
     *
     * @param lines the list's lines, comments and blanks included
     * @return the list; {@link #NONE} when no line names a robot
     */
    public static ShieldList parse(Iterable<String> lines) {
        Set<String> entries = new TreeSet<>();
        Set<String> moves = new TreeSet<>();
        Map<String, double[]> aims = new TreeMap<>();
        Set<String> dodges = new TreeSet<>();
        Map<String, Integer> stopGo = new TreeMap<>();
        Map<String, Integer> dodgePlans = new TreeMap<>();
        Map<String, Integer> switches = new TreeMap<>();
        Map<String, double[]> surfKeys = new TreeMap<>();
        Map<String, String> copies = new TreeMap<>();
        Map<String, double[]> powerBands = new TreeMap<>();
        Map<String, Double> distPins = new TreeMap<>();
        Map<String, Double> shieldSteps = new TreeMap<>();
        Set<String> hardPins = new TreeSet<>();
        Map<String, Integer> fireGaps = new TreeMap<>();
        Map<String, Integer> staticGfs = new TreeMap<>();
        Set<String> closeBreaks = new TreeSet<>();
        Set<String> closeYields = new TreeSet<>();
        Set<String> shieldFires = new TreeSet<>();
        Set<String> contactSlides = new TreeSet<>();
        Set<String> roundBails = new TreeSet<>();
        Set<String> freeGuns = new TreeSet<>();
        Set<String> gunMixes = new TreeSet<>();
        Set<String> holdFlats = new TreeSet<>();
        Map<String, Integer> regimeSwitches = new TreeMap<>();
        Map<String, OpponentConfig> configs = new TreeMap<>();
        java.util.List<String> calRows = new java.util.ArrayList<>();
        if (lines != null) {
            for (String line : lines) {
                if (line == null) continue;
                String entry = line.trim().replaceAll("\\s+", " ");
                if (entry.isEmpty() || entry.startsWith("#")) continue;
                int bit = entry.startsWith(HEAT_JIT_PREFIX) ? HEAT_JIT : entry.startsWith(GUN_STACK_PREFIX) ? GUN_STACK
                    : entry.startsWith(EXIT_LATE_PREFIX) ? EXIT_LATE : entry.startsWith(EXIT_OFF_PREFIX) ? EXIT_OFF
                    : entry.startsWith(STILL_PREFIX) ? STILL : entry.startsWith(TINY_PREFIX) ? TINY : entry.startsWith(FLAT_ON_PREFIX) ? FLAT_ON
                    : entry.startsWith(MIMIC_ON_PREFIX) ? MIMIC_ON
                    : entry.startsWith(FULL_OFF_PREFIX) ? FULL_OFF
                    : entry.startsWith(X5_POWER_PREFIX) ? X5_POWER
                    : entry.startsWith(RACE_POWER_PREFIX) ? RACE_POWER
                    : entry.startsWith(RAM_CIRC_PREFIX) ? RAM_CIRC
                    : entry.startsWith(RAM_HEAVY_PREFIX) ? RAM_HEAVY
                    : entry.startsWith(MIRROR_OFF_PREFIX) ? MIRROR_OFF
                    : entry.startsWith(FLOOR_PREFIX) ? FLOOR
                    : entry.startsWith(POWER_CAP5_PREFIX) ? POWER_CAP5
                    : entry.startsWith(HARD_FIRE_PREFIX) ? HARD_FIRE
                    : entry.startsWith(VEL_JITTER_PREFIX) ? VEL_JITTER
                    : entry.startsWith(SPEED_BAND_PREFIX) ? SPEED_BAND
                    : entry.startsWith(RAM_WAIT_PREFIX) ? RAM_WAIT
                    : entry.startsWith(STEADY_ORBIT_PREFIX) ? STEADY_ORBIT
                    : entry.startsWith(RAM_FLEE_PREFIX) ? RAM_FLEE
                    : entry.startsWith(RAM_FAN_PREFIX) ? RAM_FAN
                    : entry.startsWith(RAM_BEND_PREFIX) ? RAM_BEND
                    : entry.startsWith(RAM_LEARN_PREFIX) ? RAM_LEARN
                    : entry.startsWith(RAM_KNOWN_PREFIX) ? RAM_KNOWN
                    : entry.startsWith(PATTERN_MIMIC_PREFIX) ? PATTERN_MIMIC
                    : entry.startsWith(PATTERN_MEGAS_PREFIX) ? PATTERN_MEGAS
                    : entry.startsWith(AIM_WEIGHT_PREFIX) ? AIM_WEIGHT
                    : entry.startsWith(HEAD_ON_FLOOR_PREFIX) ? HEAD_ON_FLOOR
                    : entry.startsWith(POWER_CAP_PREFIX) ? POWER_CAP : 0;
                if (bit != 0) {
                    String name = withoutVersion(entry.substring(entry.indexOf(':') + 1).trim());
                    if (!name.isEmpty() && (switches.containsKey(name) || switches.size() < MAX_ENTRIES)) {
                        switches.merge(name, bit, (a, b) -> a | b);
                    }
                    continue;
                }
                if (entry.startsWith(GUN_MIX_PREFIX)) {
                    String name = withoutVersion(entry.substring(GUN_MIX_PREFIX.length()).trim());
                    if (!name.isEmpty() && gunMixes.size() < MAX_ENTRIES) gunMixes.add(name);
                    continue;
                }
                if (entry.startsWith(HOLD_FLAT_PREFIX)) {
                    String name = withoutVersion(entry.substring(HOLD_FLAT_PREFIX.length()).trim());
                    if (!name.isEmpty() && holdFlats.size() < MAX_ENTRIES) holdFlats.add(name);
                    continue;
                }
                if (entry.startsWith(REGIME_SWITCH_PREFIX)) {
                    String[] p = entry.substring(REGIME_SWITCH_PREFIX.length()).trim().split(" ", 2);
                    if (p.length == 2 && !p[1].isEmpty() && regimeSwitches.size() < MAX_ENTRIES) {
                        try {
                            int ticks = Integer.parseInt(p[0]);
                            if (ticks == 0 || (ticks >= REGIME_MIN && ticks <= REGIME_MAX)) {
                                regimeSwitches.put(withoutVersion(p[1]), ticks);
                            }
                        } catch (NumberFormatException e) {
                            // A malformed regime-switch line is skipped.
                        }
                    }
                    continue;
                }
                if (entry.startsWith(FREE_GUN_PREFIX)) {
                    String name = withoutVersion(entry.substring(FREE_GUN_PREFIX.length()).trim());
                    if (!name.isEmpty() && freeGuns.size() < MAX_ENTRIES) freeGuns.add(name);
                    continue;
                }
                if (entry.startsWith(CONTACT_SLIDE_PREFIX)) {
                    String name = withoutVersion(entry.substring(CONTACT_SLIDE_PREFIX.length()).trim());
                    if (!name.isEmpty() && contactSlides.size() < MAX_ENTRIES) contactSlides.add(name);
                    continue;
                }
                if (entry.startsWith(SHIELD_FIRE_PREFIX)) {
                    String name = withoutVersion(entry.substring(SHIELD_FIRE_PREFIX.length()).trim());
                    if (!name.isEmpty() && shieldFires.size() < MAX_ENTRIES) shieldFires.add(name);
                    continue;
                }
                if (entry.startsWith(CLOSE_YIELD_PREFIX)) {
                    String name = withoutVersion(entry.substring(CLOSE_YIELD_PREFIX.length()).trim());
                    if (!name.isEmpty() && closeYields.size() < MAX_ENTRIES) closeYields.add(name);
                    continue;
                }
                if (entry.startsWith(ROUND_BAIL_PREFIX)) {
                    String name = withoutVersion(entry.substring(ROUND_BAIL_PREFIX.length()).trim());
                    if (!name.isEmpty() && roundBails.size() < MAX_ENTRIES) roundBails.add(name);
                    continue;
                }
                if (entry.startsWith(CLOSE_BREAK_PREFIX)) {
                    String name = withoutVersion(entry.substring(CLOSE_BREAK_PREFIX.length()).trim());
                    if (!name.isEmpty() && closeBreaks.size() < MAX_ENTRIES) closeBreaks.add(name);
                    continue;
                }
                if (entry.startsWith(DANGER_CAL_PREFIX)) {
                    if (calRows.size() < MAX_ENTRIES) calRows.add(entry.substring(DANGER_CAL_PREFIX.length()));
                    continue;
                }
                if (entry.startsWith(CONFIG_PREFIX)) {
                    String[] p = entry.substring(CONFIG_PREFIX.length()).trim().split(" ", 2);
                    // A malformed config line is skipped whole (OpponentConfig.parse answers null).
                    OpponentConfig c = p.length == 2 && !p[1].isEmpty() ? OpponentConfig.parse(p[0]) : null;
                    if (c != null) {
                        String name = withoutVersion(p[1]);
                        OpponentConfig had = configs.get(name);
                        if (had != null) configs.put(name, had.with(c));
                        else if (configs.size() < MAX_ENTRIES) configs.put(name, c);
                    }
                    continue;
                }
                if (entry.startsWith(STATIC_GF_PREFIX)) {
                    String[] p = entry.substring(STATIC_GF_PREFIX.length()).trim().split(" ", 2);
                    if (p.length == 2 && !p[1].isEmpty() && staticGfs.size() < MAX_ENTRIES) {
                        try {
                            int waves = Integer.parseInt(p[0]);
                            if (waves >= STATIC_GF_MIN && waves <= STATIC_GF_MAX) staticGfs.put(withoutVersion(p[1]), waves);
                        } catch (NumberFormatException e) {
                            // A malformed static-gf line is skipped.
                        }
                    }
                    continue;
                }
                if (entry.startsWith(FIRE_GAP_PREFIX)) {
                    String[] p = entry.substring(FIRE_GAP_PREFIX.length()).trim().split(" ", 2);
                    if (p.length == 2 && !p[1].isEmpty() && fireGaps.size() < MAX_ENTRIES) {
                        try {
                            int ticks = Integer.parseInt(p[0]);
                            if (ticks >= FIRE_GAP_MIN && ticks <= FIRE_GAP_MAX) fireGaps.put(withoutVersion(p[1]), ticks);
                        } catch (NumberFormatException e) {
                            // A malformed fire-gap line is skipped.
                        }
                    }
                    continue;
                }
                if (entry.startsWith(SHIELD_STEP_PREFIX)) {
                    String[] p = entry.substring(SHIELD_STEP_PREFIX.length()).trim().split(" ", 2);
                    if (p.length == 2 && !p[1].isEmpty() && shieldSteps.size() < MAX_ENTRIES) {
                        try {
                            double px = Double.parseDouble(p[0]);
                            if (px >= SHIELD_STEP_MIN && px <= SHIELD_STEP_MAX) shieldSteps.put(withoutVersion(p[1]), px);
                        } catch (NumberFormatException e) {
                            // A malformed shield-step line is skipped.
                        }
                    }
                    continue;
                }
                boolean hard = entry.startsWith(DIST_PIN_HARD_PREFIX);
                if (hard || entry.startsWith(DIST_PIN_PREFIX)) {
                    String prefix = hard ? DIST_PIN_HARD_PREFIX : DIST_PIN_PREFIX;
                    String[] p = entry.substring(prefix.length()).trim().split(" ", 2);
                    if (p.length == 2 && !p[1].isEmpty() && distPins.size() < MAX_ENTRIES) {
                        try {
                            double px = Double.parseDouble(p[0]);
                            String name = withoutVersion(p[1]);
                            if (px >= DIST_PIN_MIN && px <= DIST_PIN_MAX && (hard || !hardPins.contains(name))) {
                                distPins.put(name, px);
                                if (hard) hardPins.add(name);
                            }
                        } catch (NumberFormatException e) {
                            // A malformed dist-pin line is skipped.
                        }
                    }
                    continue;
                }
                if (entry.startsWith(POWER_BAND_PREFIX)) {
                    String[] p = entry.substring(POWER_BAND_PREFIX.length()).trim().split(" ", POWER_BAND_VALUES + 1);
                    if (p.length == POWER_BAND_VALUES + 1 && !p[POWER_BAND_VALUES].isEmpty() && powerBands.size() < MAX_ENTRIES) {
                        try {
                            double[] band = new double[POWER_BAND_VALUES];
                            boolean ok = true;
                            for (int i = 0; i < POWER_BAND_VALUES; i++) {
                                band[i] = Double.parseDouble(p[i]);
                                ok &= band[i] > 0 && !Double.isInfinite(band[i]);
                            }
                            if (ok) powerBands.put(withoutVersion(p[POWER_BAND_VALUES]), band);
                        } catch (NumberFormatException e) {
                            // A malformed power-band line is skipped.
                        }
                    }
                    continue;
                }
                if (entry.startsWith(COPY_PREFIX)) {
                    String[] p = entry.substring(COPY_PREFIX.length()).trim().split(" ", 2);
                    if (p.length == 2 && !p[0].isEmpty() && !p[1].isEmpty() && copies.size() < MAX_ENTRIES) {
                        copies.put(withoutVersion(p[1]), p[0]);
                    }
                    continue;
                }
                if (entry.startsWith(SURF_KEY_PREFIX)) {
                    String[] p = entry.substring(SURF_KEY_PREFIX.length()).trim().split(" ", SURF_KEY_VALUES + 1);
                    if (p.length == SURF_KEY_VALUES + 1 && !p[SURF_KEY_VALUES].isEmpty() && surfKeys.size() < MAX_ENTRIES) {
                        try {
                            double[] key = new double[SURF_KEY_VALUES];
                            boolean ok = true;
                            for (int i = 0; i < SURF_KEY_VALUES; i++) {
                                key[i] = Double.parseDouble(p[i]);
                                ok &= key[i] > 0 && !Double.isInfinite(key[i]);
                            }
                            if (ok) surfKeys.put(withoutVersion(p[SURF_KEY_VALUES]), key);
                        } catch (NumberFormatException e) {
                            // A malformed surf-key line is skipped.
                        }
                    }
                    continue;
                }
                if (entry.startsWith(MOVE_PREFIX)) {
                    String name = entry.substring(MOVE_PREFIX.length()).trim();
                    if (!name.isEmpty() && moves.size() < MAX_ENTRIES) moves.add(withoutVersion(name));
                    continue;
                }
                // The shift prefix first: "stop-go2:" also starts with "stop-go".
                if (entry.startsWith(STOP_GO_SHIFT_PREFIX) || entry.startsWith(STOP_GO_PREFIX)) {
                    boolean shift = entry.startsWith(STOP_GO_SHIFT_PREFIX);
                    String name = entry.substring((shift ? STOP_GO_SHIFT_PREFIX : STOP_GO_PREFIX).length()).trim();
                    if (!name.isEmpty() && stopGo.size() < MAX_ENTRIES) stopGo.put(withoutVersion(name), shift ? 2 : 1);
                    continue;
                }
                // Before the dodge prefix: "shot-dodge2:" does not start with "shot-dodge:", but keep the order safe.
                if (entry.startsWith(DODGE_PLAN_PREFIX)) {
                    String[] p = entry.substring(DODGE_PLAN_PREFIX.length()).trim().split(" ", 2);
                    if (p.length == 2 && !p[1].isEmpty() && dodgePlans.size() < MAX_ENTRIES) {
                        try {
                            int expert = Integer.parseInt(p[0]);
                            if (expert >= -1 && expert < ShotDodger.EXPERTS) dodgePlans.put(withoutVersion(p[1]), expert);
                        } catch (NumberFormatException e) {
                            // A malformed plan line is skipped.
                        }
                    }
                    continue;
                }
                if (entry.startsWith(DODGE_PREFIX)) {
                    String name = entry.substring(DODGE_PREFIX.length()).trim();
                    if (!name.isEmpty() && dodges.size() < MAX_ENTRIES) dodges.add(withoutVersion(name));
                    continue;
                }
                if (entry.startsWith(AIM_PREFIX)) {
                    String[] p = entry.substring(AIM_PREFIX.length()).trim().split(" ", 3);
                    if (p.length == 3 && aims.size() < MAX_ENTRIES) {
                        try {
                            int predictor = Integer.parseInt(p[0]);
                            double offset = Double.parseDouble(p[1]);
                            if (predictor >= 0 && !Double.isNaN(offset) && !Double.isInfinite(offset)) {
                                aims.put(withoutVersion(p[2]), new double[] {predictor, offset});
                            }
                        } catch (NumberFormatException e) {
                            // A malformed aim line is skipped.
                        }
                    }
                    continue;
                }
                if (entries.size() >= MAX_ENTRIES) continue;
                entries.add(withoutVersion(entry));
            }
        }
        if (entries.isEmpty() && moves.isEmpty() && aims.isEmpty() && dodges.isEmpty()
            && stopGo.isEmpty() && dodgePlans.isEmpty() && switches.isEmpty() && surfKeys.isEmpty() && copies.isEmpty()
            && powerBands.isEmpty() && distPins.isEmpty() && shieldSteps.isEmpty() && fireGaps.isEmpty() && staticGfs.isEmpty() && closeBreaks.isEmpty()
            && closeYields.isEmpty() && shieldFires.isEmpty() && roundBails.isEmpty() && contactSlides.isEmpty() && freeGuns.isEmpty()
            && gunMixes.isEmpty() && holdFlats.isEmpty() && regimeSwitches.isEmpty() && configs.isEmpty()
            && calRows.isEmpty()) return NONE;
        ShieldList list = new ShieldList(Collections.unmodifiableSet(entries),
            Collections.unmodifiableSet(moves), Collections.unmodifiableMap(aims), Collections.unmodifiableSet(dodges),
            Collections.unmodifiableMap(stopGo));
        list.dodgePlans = Collections.unmodifiableMap(dodgePlans);
        list.switches = Collections.unmodifiableMap(switches);
        list.surfKeys = Collections.unmodifiableMap(surfKeys);
        list.copies = Collections.unmodifiableMap(copies);
        list.powerBands = Collections.unmodifiableMap(powerBands);
        list.distPins = Collections.unmodifiableMap(distPins);
        list.shieldSteps = Collections.unmodifiableMap(shieldSteps);
        list.hardPins = Collections.unmodifiableSet(hardPins);
        list.fireGaps = Collections.unmodifiableMap(fireGaps);
        list.staticGfs = Collections.unmodifiableMap(staticGfs);
        list.closeBreaks = Collections.unmodifiableSet(closeBreaks);
        list.closeYields = Collections.unmodifiableSet(closeYields);
        list.shieldFires = Collections.unmodifiableSet(shieldFires);
        list.contactSlides = Collections.unmodifiableSet(contactSlides);
        list.roundBails = Collections.unmodifiableSet(roundBails);
        list.freeGuns = Collections.unmodifiableSet(freeGuns);
        list.gunMixes = Collections.unmodifiableSet(gunMixes);
        list.holdFlats = Collections.unmodifiableSet(holdFlats);
        list.regimeSwitches = Collections.unmodifiableMap(regimeSwitches);
        list.configs = Collections.unmodifiableMap(configs);
        list.priceCalibration = hadur117.core.move.DangerCalibration.parse(calRows);
        return list;
    }

    /**
     * MOVE-102: the fitted price recalibration table the mode table carries.
     *
     * @return the table, or null when the list carries none
     */
    public hadur117.core.move.DangerCalibration priceCalibration() {
        return priceCalibration;
    }

    /**
     * Whether {@code robotName}, as the engine names a scanned robot ({@code package.Class
     * version}), is on the list: its full name is, or its name without the version is.
     *
     * @param robotName the scanned robot's name, or null
     * @return whether shield mode applies to it
     */
    public boolean matches(String robotName) {
        if (robotName == null || entries.isEmpty()) return false;
        String name = robotName.trim().replaceAll("\\s+", " ");
        return entries.contains(name) || entries.contains(withoutVersion(name));
    }

    /**
     * SHIELD-17: whether the shield's opening drive is for {@code robotName}, by the rule of
     * {@link #matches}.
     *
     * @param robotName the scanned robot's name, or null
     * @return whether it is on the opening-drive list
     */
    public boolean moves(String robotName) {
        if (robotName == null || moves.isEmpty()) return false;
        String name = robotName.trim().replaceAll("\\s+", " ");
        return moves.contains(name) || moves.contains(withoutVersion(name));
    }

    /**
     * POW-21: {@code robotName}'s least gap between the duel's real shots, by the rule of {@link #matches}.
     *
     * @param robotName the scanned robot's name, or null
     * @return the gap in ticks, or 0 when none is shipped
     */
    public int fireGapFor(String robotName) {
        if (robotName == null || fireGaps.isEmpty()) return 0;
        String name = robotName.trim().replaceAll("\\s+", " ");
        Integer ticks = fireGaps.get(name);
        if (ticks == null) ticks = fireGaps.get(withoutVersion(name));
        return ticks == null ? 0 : ticks;
    }

    /**
     * CONF-1: {@code robotName}'s settings from the {@code config:} lines, by the rule of {@link #matches}.
     *
     * @param robotName the scanned robot's name, or null
     * @return its config; {@link OpponentConfig#NONE} when no line names it
     */
    public OpponentConfig configFor(String robotName) {
        if (robotName == null || configs.isEmpty()) return OpponentConfig.NONE;
        String name = robotName.trim().replaceAll("\\s+", " ");
        OpponentConfig c = configs.get(name);
        if (c == null) c = configs.get(withoutVersion(name));
        return c == null ? OpponentConfig.NONE : c;
    }

    /**
     * GUN-28: the broken firing waves before the static histogram aims at {@code robotName}, by the rule of
     * {@link #matches}.
     *
     * @param robotName the scanned robot's name, or null
     * @return the wave count, or 0 when none is shipped
     */
    public int staticGfFor(String robotName) {
        if (robotName == null || staticGfs.isEmpty()) return 0;
        String name = robotName.trim().replaceAll("\\s+", " ");
        Integer waves = staticGfs.get(name);
        if (waves == null) waves = staticGfs.get(withoutVersion(name));
        return waves == null ? 0 : waves;
    }

    /**
     * DIST-4: {@code robotName}'s pinned duel distance, by the rule of {@link #matches}.
     *
     * @param robotName the scanned robot's name, or null
     * @return the pinned distance in px, or NaN when none is shipped
     */
    public double distPinFor(String robotName) {
        if (robotName == null || distPins.isEmpty()) return Double.NaN;
        String name = robotName.trim().replaceAll("\\s+", " ");
        Double px = distPins.get(name);
        if (px == null) px = distPins.get(withoutVersion(name));
        return px == null ? Double.NaN : px;
    }

    /**
     * MOVE-79: whether {@code robotName}'s pinned duel distance is hard, by the rule of {@link #matches}.
     *
     * @param robotName the scanned robot's name, or null
     */
    public boolean distPinHard(String robotName) {
        if (robotName == null || hardPins.isEmpty()) return false;
        String name = robotName.trim().replaceAll("\\s+", " ");
        return hardPins.contains(name) || hardPins.contains(withoutVersion(name));
    }

    /**
     * POW-20: {@code robotName}'s power bands, by the rule of {@link #matches}.
     *
     * @param robotName the scanned robot's name, or null
     * @return a fresh array of the four band multipliers, or null when none is shipped
     */
    public double[] powerBandFor(String robotName) {
        if (robotName == null || powerBands.isEmpty()) return null;
        String name = robotName.trim().replaceAll("\\s+", " ");
        double[] k = powerBands.get(name);
        if (k == null) k = powerBands.get(withoutVersion(name));
        return k == null ? null : k.clone();
    }

    /**
     * COPY-2: {@code robotName}'s bred gun copy, by the rule of {@link #matches}: the full name's
     * entry, else the name's without the version.
     *
     * @param robotName the scanned robot's name, or null
     * @return the genome, or null when none is shipped
     */
    public String copyFor(String robotName) {
        if (robotName == null || copies.isEmpty()) return null;
        String name = robotName.trim().replaceAll("\\s+", " ");
        String g = copies.get(name);
        return g != null ? g : copies.get(withoutVersion(name));
    }

    /**
     * SKEY-2: {@code robotName}'s surf key, by the rule of {@link #matches}: the full name's entry,
     * else the name's without the version.
     *
     * @param robotName the scanned robot's name, or null
     * @return a fresh array of nine weight multipliers and the kernel width's, or null when none is shipped
     */
    public double[] surfKeyFor(String robotName) {
        if (robotName == null || surfKeys.isEmpty()) return null;
        String name = robotName.trim().replaceAll("\\s+", " ");
        double[] k = surfKeys.get(name);
        if (k == null) k = surfKeys.get(withoutVersion(name));
        return k == null ? null : k.clone();
    }

    /**
     * SHIELD-18: {@code robotName}'s shipped aim, by the rule of {@link #matches}: the full name's
     * entry, else the name's without the version.
     *
     * @param robotName the scanned robot's name, or null
     * @return a fresh {predictor, offset}, or null when none is shipped
     */
    public double[] aimFor(String robotName) {
        if (robotName == null || aims.isEmpty()) return null;
        String name = robotName.trim().replaceAll("\\s+", " ");
        double[] a = aims.get(name);
        if (a == null) a = aims.get(withoutVersion(name));
        return a == null ? null : a.clone();
    }

    /**
     * DODGE-3: whether the duel surf dodges simple aims against {@code robotName}, by the rule of
     * {@link #matches}.
     *
     * @param robotName the scanned robot's name, or null
     * @return whether it is on the dodge list
     */
    public boolean dodges(String robotName) {
        if (robotName == null || dodges.isEmpty()) return false;
        String name = robotName.trim().replaceAll("\\s+", " ");
        return dodges.contains(name) || dodges.contains(withoutVersion(name));
    }

    /**
     * DODGE-4: the shot-dodge planner's entry for {@code robotName}, by the rule of
     * {@link #matches}: the shipped expert, -1 to learn it, or {@link #NO_DODGE_PLAN} when it is
     * not listed.
     *
     * @param robotName the scanned robot's name, or null
     */
    public int dodgePlan(String robotName) {
        if (robotName == null || dodgePlans.isEmpty()) return NO_DODGE_PLAN;
        String name = robotName.trim().replaceAll("\\s+", " ");
        Integer e = dodgePlans.get(name);
        if (e == null) e = dodgePlans.get(withoutVersion(name));
        return e == null ? NO_DODGE_PLAN : e;
    }

    /** DODGE-4: {@link #dodgePlan} for an opponent not listed. */
    public static final int NO_DODGE_PLAN = -2;

    /**
     * POISON-2: the stop-and-go variant for {@code robotName}, by the rule of {@link #matches}: the
     * reverse crawl's ticks before the enemy's gun is ready, 1 or 2; 0 when it is not listed.
     *
     * @param robotName the scanned robot's name, or null
     */
    public int stopGo(String robotName) {
        if (robotName == null || stopGo.isEmpty()) return 0;
        String name = robotName.trim().replaceAll("\\s+", " ");
        Integer v = stopGo.get(name);
        if (v == null) v = stopGo.get(withoutVersion(name));
        return v == null ? 0 : v;
    }

    /**
     * MOVE-28: whether the duel plays MOVE-13's stop-and-start against {@code robotName}, by the
     * rule of {@link #matches}.
     *
     * @param robotName the scanned robot's name, or null
     */
    public boolean heatJit(String robotName) {
        return (switchBits(robotName) & HEAT_JIT) != 0;
    }

    /**
     * GUN-11: whether the duel gun aims at {@code robotName} with GUN-8 to GUN-10 on, by the rule of
     * {@link #matches}.
     *
     * @param robotName the scanned robot's name, or null
     */
    public boolean gunStack(String robotName) {
        return (switchBits(robotName) & GUN_STACK) != 0;
    }

    /**
     * SHIELD-19: the damage the enemy's bullets must pass before SHIELD-11 leaves the battle against
     * {@code robotName}, by the rule of {@link #matches}: no damage exit for an {@code shield-exit0:}
     * entry, 400 for an {@code shield-exit4:} entry (the former when both), else {@code standard}.
     *
     * @param robotName the scanned robot's name, or null
     * @param standard the exit for an opponent not named
     */
    public double stayDamage(String robotName, double standard) {
        int bits = switchBits(robotName);
        if ((bits & EXIT_OFF) != 0) return Double.MAX_VALUE;
        if ((bits & EXIT_LATE) != 0) return ShieldDesign.STAY_DAMAGE_LATE;
        return standard;
    }

    /**
     * SHIELD-21: whether shield mode plans its shots still (SHIELD-20) against {@code robotName},
     * by the rule of {@link #matches}.
     *
     * @param robotName the scanned robot's name, or null
     */
    public boolean still(String robotName) {
        return (switchBits(robotName) & STILL) != 0;
    }

    /**
     * SHIELD-33: whether shield mode builds waves for {@code robotName}'s shots under 0.1 power.
     *
     * @param robotName the scanned robot's name, or null
     */
    public boolean tiny(String robotName) {
        return (switchBits(robotName) & TINY) != 0;
    }

    /**
     * SHIELD-25: whether shield mode fires no shot under {@link ShieldMode#FLOOR_POWER} at
     * {@code robotName}, by the rule of {@link #matches}.
     *
     * @param robotName the scanned robot's name, or null
     */
    public boolean floor(String robotName) {
        return (switchBits(robotName) & FLOOR) != 0;
    }

    /**
     * SHIELD-27: whether shield mode breaks off a round that starts with {@code robotName}
     * close, by the rule of {@link #matches}.
     *
     * @param robotName the scanned robot's name, or null
     */
    public boolean closeBreak(String robotName) {
        if (robotName == null || closeBreaks.isEmpty()) return false;
        String name = robotName.trim().replaceAll("\\s+", " ");
        return closeBreaks.contains(name) || closeBreaks.contains(withoutVersion(name));
    }

    /**
     * SHIELD-38: how far shield mode steps aside before a shield shot at {@code robotName}, by the
     * rule of {@link #matches}.
     *
     * @param robotName the scanned robot's name, or null
     * @return the step in px, or NaN when no line names it
     */
    public double shieldStepFor(String robotName) {
        if (robotName == null || shieldSteps.isEmpty()) return Double.NaN;
        String name = robotName.trim().replaceAll("\\s+", " ");
        Double px = shieldSteps.get(name);
        if (px == null) px = shieldSteps.get(withoutVersion(name));
        return px == null ? Double.NaN : px;
    }

    /**
     * SHIELD-36: whether shield mode leaves the round against {@code robotName} once its
     * unpredicted hits reach {@link ShieldMode#MAX_UNPREDICTED_HITS}, with SHIELD-11 on, by the
     * rule of {@link #matches}.
     *
     * @param robotName the scanned robot's name, or null
     */
    public boolean roundBail(String robotName) {
        if (robotName == null || roundBails.isEmpty()) return false;
        String name = robotName.trim().replaceAll("\\s+", " ");
        return roundBails.contains(name) || roundBails.contains(withoutVersion(name));
    }

    /**
     * SHIELD-35: whether shield mode yields the drive to the duel while {@code robotName} is
     * close, by the rule of {@link #matches}.
     *
     * @param robotName the scanned robot's name, or null
     */
    public boolean closeYield(String robotName) {
        if (robotName == null || closeYields.isEmpty()) return false;
        String name = robotName.trim().replaceAll("\\s+", " ");
        return closeYields.contains(name) || closeYields.contains(withoutVersion(name));
    }

    /**
     * SHIELD-40: whether shield mode keeps its attack shots (SHIELD-8's hold off) against {@code robotName}.
     *
     * @param robotName the scanned robot's name, or null
     */
    public boolean shieldFire(String robotName) {
        if (robotName == null || shieldFires.isEmpty()) return false;
        String name = robotName.trim();
        return shieldFires.contains(name) || shieldFires.contains(withoutVersion(name));
    }

    /**
     * MOVE-78: whether the duel slides out of contact with {@code robotName} before the ram escape drives,
     * by the rule of {@link #matches}.
     *
     * @param robotName the scanned robot's name, or null
     */
    public boolean contactSlide(String robotName) {
        if (robotName == null || contactSlides.isEmpty()) return false;
        String name = robotName.trim().replaceAll("\\s+", " ");
        return contactSlides.contains(name) || contactSlides.contains(withoutVersion(name));
    }

    /**
     * GUN-12: whether a {@code free-gun:} line names {@code robotName}, by the rule of {@link #matches}.
     *
     * @param robotName the scanned robot's name, or null
     */
    public boolean freeGun(String robotName) {
        if (robotName == null || freeGuns.isEmpty()) return false;
        String name = robotName.trim().replaceAll("\\s+", " ");
        return freeGuns.contains(name) || freeGuns.contains(withoutVersion(name));
    }

    /**
     * GUN-30: whether a {@code gun-mix:} line names {@code robotName}, by the rule of {@link #matches}.
     *
     * @param robotName the scanned robot's name, or null
     * @return true when the duel gun mixes its main and anti-surfer guns against it
     */
    public boolean gunMix(String robotName) {
        if (robotName == null || gunMixes.isEmpty()) return false;
        String name = robotName.trim().replaceAll("\\s+", " ");
        return gunMixes.contains(name) || gunMixes.contains(withoutVersion(name));
    }

    /**
     * MOVE-90: whether a {@code hold-flat:} line names {@code robotName}, by the rule of {@link #matches}.
     *
     * @param robotName the scanned robot's name, or null
     * @return true when the duel flattens its movement against it only while its fire gap holds a shot
     */
    public boolean holdFlat(String robotName) {
        if (robotName == null || holdFlats.isEmpty()) return false;
        String name = robotName.trim().replaceAll("\\s+", " ");
        return holdFlats.contains(name) || holdFlats.contains(withoutVersion(name));
    }

    /**
     * MOVE-80: {@code robotName}'s movement regime length, by the rule of {@link #matches}.
     *
     * @param robotName the scanned robot's name, or null
     * @return the regime in ticks, 0 for a round, or -1 when none is shipped
     */
    public int regimeSwitchFor(String robotName) {
        if (robotName == null || regimeSwitches.isEmpty()) return -1;
        String name = robotName.trim().replaceAll("\\s+", " ");
        Integer ticks = regimeSwitches.get(name);
        if (ticks == null) ticks = regimeSwitches.get(withoutVersion(name));
        return ticks == null ? -1 : ticks;
    }

    /**
     * MIR-2: whether the duel never runs MIR-1 (mirror detection, its drive and its aim) against
     * {@code robotName}, by the rule of {@link #matches}.
     *
     * @param robotName the scanned robot's name, or null
     */
    public boolean mirrorOff(String robotName) {
        return (switchBits(robotName) & MIRROR_OFF) != 0;
    }

    /**
     * MOVE-32: whether the duel surfs {@code robotName} with the flattener views on, by the rule of
     * {@link #matches}.
     *
     * @param robotName the scanned robot's name, or null
     */
    public boolean flatOn(String robotName) {
        return (switchBits(robotName) & FLAT_ON) != 0;
    }

    /**
     * MOVE-34: whether the duel surfs {@code robotName} with MOVE-33's learning-gun mimics as aim
     * members, by the rule of {@link #matches}.
     *
     * @param robotName the scanned robot's name, or null
     */
    public boolean mimicOn(String robotName) {
        return (switchBits(robotName) & MIMIC_ON) != 0;
    }

    /**
     * POW-15: whether the duel keeps the gun's own power against {@code robotName}, never a
     * full-power rule (POW-1 to POW-4), by the rule of {@link #matches}.
     *
     * @param robotName the scanned robot's name, or null
     */
    public boolean fullOff(String robotName) {
        return (switchBits(robotName) & FULL_OFF) != 0;
    }

    /**
     * POW-16: whether the duel fires only x.x5 powers at {@code robotName}, by the rule of {@link #matches}.
     *
     * @param robotName the scanned robot's name, or null
     */
    public boolean x5Power(String robotName) {
        return (switchBits(robotName) & X5_POWER) != 0;
    }

    /**
     * POW-18: whether the table names this opponent with a {@link #POWER_CAP_PREFIX} line: the duel
     * never fires above {@code DuelController.CAP_POWER} at it.
     *
     * @param robotName the robot's name as scanned
     * @return true when its power is capped
     */
    public boolean powerCap(String robotName) {
        return (switchBits(robotName) & POWER_CAP) != 0;
    }

    /**
     * POW-18: whether the table names this opponent with a {@link #POWER_CAP5_PREFIX} line: the main
     * gun never fires above {@code DuelController.CAP_POWER_HALF} at it.
     *
     * @param robotName the robot's name as scanned
     * @return true when its power is capped at 0.5
     */
    public boolean powerCapHalf(String robotName) {
        return (switchBits(robotName) & POWER_CAP5) != 0;
    }

    /**
     * POW-19: whether the table names this opponent with a {@link #HARD_FIRE_PREFIX} line.
     *
     * @param robotName the opponent's name as Robocode lists it
     * @return true when a {@code hard-fire:} line matches it
     */
    public boolean hardFire(String robotName) {
        return (switchBits(robotName) & HARD_FIRE) != 0;
    }

    /**
     * MOVE-44: whether the table names this opponent with a {@link #VEL_JITTER_PREFIX} line.
     *
     * @param robotName the opponent's name as Robocode lists it
     * @return true when a {@code velocity-jitter:} line matches it
     */
    public boolean velocityJitter(String robotName) {
        return (switchBits(robotName) & VEL_JITTER) != 0;
    }

    /**
     * MOVE-45: whether the table names this opponent with a {@link #SPEED_BAND_PREFIX} line.
     *
     * @param robotName the opponent's name as Robocode lists it
     * @return true when a {@code speed-band:} line matches it
     */
    public boolean speedBand(String robotName) {
        return (switchBits(robotName) & SPEED_BAND) != 0;
    }

    /**
     * MOVE-46: whether the table names this opponent with a {@link #RAM_WAIT_PREFIX} line.
     *
     * @param robotName the opponent's name as Robocode lists it
     * @return true when a {@code ram-wait:} line matches it
     */
    public boolean ramWait(String robotName) {
        return (switchBits(robotName) & RAM_WAIT) != 0;
    }

    /**
     * RAM-15: whether the table names this opponent with a {@link #RAM_FLEE_PREFIX} line.
     *
     * @param robotName the opponent's name as Robocode lists it
     * @return true when a {@code ram-flee:} line matches it
     */
    public boolean ramFlee(String robotName) {
        return (switchBits(robotName) & RAM_FLEE) != 0;
    }

    /**
     * MOVE-47: whether the table names this opponent with a {@link #STEADY_ORBIT_PREFIX} line.
     *
     * @param robotName the opponent's name as Robocode lists it
     * @return true when a {@code steady-orbit:} line matches it
     */
    public boolean steadyOrbit(String robotName) {
        return (switchBits(robotName) & STEADY_ORBIT) != 0;
    }

    /**
     * POW-17: whether the table names this opponent for the energy-race power pick.
     *
     * @param robotName the opponent's name as Robocode lists it
     * @return true when a {@code race-power:} line matches it
     */
    public boolean racePower(String robotName) {
        return (switchBits(robotName) & RACE_POWER) != 0;
    }

    /**
     * RAM-11: whether the table names this opponent for the rammer escape's circular-aim dodge.
     *
     * @param robotName the opponent's name as Robocode lists it
     * @return true when a {@code ram-circ:} line matches it
     */
    public boolean ramCirc(String robotName) {
        return (switchBits(robotName) & RAM_CIRC) != 0;
    }

    /**
     * RAM-14: whether the table names this rammer with a {@link #RAM_HEAVY_PREFIX} line.
     *
     * @param robotName the opponent's name as Robocode lists it
     * @return true when a {@code ram-heavy:} line matches it
     */
    public boolean ramHeavy(String robotName) {
        return (switchBits(robotName) & RAM_HEAVY) != 0;
    }

    /**
     * RAM-17: whether the table names this rammer with a {@link #RAM_FAN_PREFIX} line.
     *
     * @param robotName the opponent's name as Robocode lists it
     * @return true when a {@code ram-fan:} line matches it
     */
    public boolean ramFan(String robotName) {
        return (switchBits(robotName) & RAM_FAN) != 0;
    }

    /**
     * RAM-18: whether the table names this rammer with a {@link #RAM_BEND_PREFIX} line.
     *
     * @param robotName the opponent's name as Robocode lists it
     * @return true when a {@code ram-bend:} line matches it
     */
    public boolean ramBend(String robotName) {
        return (switchBits(robotName) & RAM_BEND) != 0;
    }

    /**
     * RAM-20: whether the table names this rammer with a {@link #RAM_LEARN_PREFIX} line.
     *
     * @param robotName the opponent's name as Robocode lists it
     * @return true when a {@code ram-learn:} line matches it
     */
    public boolean ramLearn(String robotName) {
        return (switchBits(robotName) & RAM_LEARN) != 0;
    }

    /**
     * RAM-21: whether the table names this rammer with a {@link #RAM_KNOWN_PREFIX} line.
     *
     * @param robotName the opponent's name as Robocode lists it
     * @return true when a {@code ram-known:} line matches it
     */
    public boolean ramKnown(String robotName) {
        return (switchBits(robotName) & RAM_KNOWN) != 0;
    }

    /**
     * MOVE-56: whether the table names this opponent with a {@link #PATTERN_MIMIC_PREFIX} line.
     *
     * @param robotName the opponent's name as Robocode lists it
     * @return true when a {@code pm-mimic:} line matches it
     */
    public boolean patternMimic(String robotName) {
        return (switchBits(robotName) & PATTERN_MIMIC) != 0;
    }

    /** MOVE-58: whether a {@code pm-megas:} line names this opponent. */
    public boolean patternMegas(String robotName) {
        return (switchBits(robotName) & PATTERN_MEGAS) != 0;
    }

    /** MOVE-67: whether an {@code aim-weight:} line names this opponent. */
    public boolean aimWeight(String robotName) {
        return (switchBits(robotName) & AIM_WEIGHT) != 0;
    }

    /** MOVE-71: whether a {@code head-on-floor:} line names this opponent. */
    public boolean headOnFloor(String robotName) {
        return (switchBits(robotName) & HEAD_ON_FLOOR) != 0;
    }

    private int switchBits(String robotName) {
        if (robotName == null || switches.isEmpty()) return 0;
        String name = robotName.trim().replaceAll("\\s+", " ");
        return switches.getOrDefault(name, 0) | switches.getOrDefault(withoutVersion(name), 0);
    }

    /** Whether nobody is on the (shield) list. */
    public boolean isEmpty() {
        return entries.isEmpty();
    }

    /** How many entries the list holds. */
    public int size() {
        return entries.size();
    }

    /** The name before its first space: Robocode's class names hold none, so what follows is the version. */
    static String withoutVersion(String name) {
        int space = name.indexOf(' ');
        return space < 0 ? name : name.substring(0, space);
    }
}
