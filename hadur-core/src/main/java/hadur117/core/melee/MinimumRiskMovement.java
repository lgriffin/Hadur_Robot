package hadur117.core.melee;

import static hadur117.core.melee.TeamRisk.*;

import hadur117.core.world.EnemyInfo;
import hadur117.core.world.EnemyShot;
import hadur117.core.world.Roster;
import hadur117.core.model.RobotState;
import hadur117.core.model.RobotStateLog;
import hadur117.core.physics.Angles;
import hadur117.core.physics.BattleField;
import hadur117.core.physics.DiaUtils;
import java.awt.geom.Point2D;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.ToDoubleFunction;

/**
 * Melee movement: minimum risk (MMOVE-1..4), the HawkOnFire and Diamond shape.
 *
 * <p>Each tick {@link #CANDIDATES} points on a ring around Hadur are scored and the least
 * risky becomes the destination; the current destination is kept until a point
 * {@link #SWITCH_GAIN} safer turns up or it is reached. The ring is capped at
 * {@link #NEAREST_FRACTION} of the distance to the nearest opponent, so Hadur never runs
 * into anyone. Risk is in units of one full-energy opponent 100 px away, the sum of:</p>
 *
 * <ul>
 * <li>each opponent's energy (relative to Hadur's) over distance squared, doubled where
 *     Hadur would be that opponent's closest robot and half again for an opponent that hit
 *     Hadur in the last {@link #RECENT_HIT_TICKS} ticks (MMOVE-2), and higher for points
 *     that run straight at or away from it rather than across it;</li>
 * <li>the virtual bullets: a head-on and a linear aim for every shot an energy drop showed,
 *     scored where they would be when Hadur gets to the point (MMOVE-3);</li>
 * <li>a pull off the middle of the field, a push off the walls' last few pixels, Hadur's
 *     recent positions, and a fixed per-round noise field, so the path is no pattern;</li>
 * <li>the melee strategy's posture (MMOVE-5).</li>
 * </ul>
 *
 * <p>On a team (T1) each living teammate whose position is fresh adds a term that rises with
 * the inverse square of its distance from the point, taken where the teammate is predicted
 * to be when Hadur gets there, and a term for a path that crosses its predicted track
 * (MMOVE-6, MMOVE-7); the ring is capped by the nearest such teammate as by the nearest
 * opponent; and each member's noise field and opening spot are shifted by its place in the
 * roster (MMOVE-8), so five copies of this function do not choose one destination. Off a
 * team none of this applies and the scoring is what it was.</p>
 *
 * <p>For the first {@link #OPENING_TICKS} ticks the closest-robot term doubles again and a
 * pull heads for the nearest wall-adjacent spot away from the corners. With two opponents
 * left the ring shrinks and the lateral weight rises (MMOVE-4), so the movement already
 * orbits when the duel takes over. Everything is deterministic: the noise is a hash.</p>
 */
public class MinimumRiskMovement {

    static final int ANGLES = 32;
    static final int RINGS = 5;
    /** Points scored per decision (MMOVE-1). */
    public static final int CANDIDATES = ANGLES * RINGS;
    static final double RING_MIN = 100, RING_MAX = 300;
    static final double ENDGAME_RING_MIN = 80, ENDGAME_RING_MAX = 200;
    /** Candidates keep this far from the walls: the robot's half-width and a little. */
    static final double WALL_MARGIN = 20;
    static final double NEAREST_FRACTION = 0.8;

    static final double CLOSEST_FACTOR = 2.0;
    static final double RECENT_HIT_FACTOR = 1.5;
    static final long RECENT_HIT_TICKS = 100;
    static final long OPENING_TICKS = 30;
    static final double LATERAL = 0.5;
    static final double ENDGAME_LATERAL = 1.2;
    /** Energy ratio cap: an opponent far stronger than Hadur is no more than twice the danger. */
    static final double ENERGY_RATIO_CAP = 2.0;

    /** A virtual bullet within this of a point, when Hadur would be there, is a hit. */
    static final double HIT_RADIUS = 26;
    static final double HIT_WINDOW = 2;
    static final double BULLET_K = 1.0;
    /** Hadur's rough speed to a point, for when it would be there. */
    static final double TRAVEL_SPEED = 7.0;
    static final int MAX_BULLETS = 128;
    /** MMOVE-15: the learned aims a melee shot keeps, its nearest samples'. */
    static final int SURF_AIMS = 4;

    static final double CENTRE_K = 0.25;
    static final double WALL_K = 0.3;
    static final double WALL_RANGE = 50;
    static final double CORNER_K = 0.5;
    static final double CORNER_RANGE = 120;
    static final double OPENING_K = 1.0;
    static final double OPENING_WALL_GAP = 60;
    static final double OPENING_CORNER_GAP = 250;
    static final double PAST_K = 0.02;
    static final int PAST_POSITIONS = 40;
    static final long PAST_EVERY = 5;
    static final double NOISE_K = 0.05;
    static final double NOISE_CELL = 25;
    /** MMOVE-8: how far apart, along its wall, the opening spots of two members in the roster are. */
    static final double MATE_FAN = 120;
    /** TMODE-2: a shot's weight is 1/(1+k)^2 for k teammates nearer its shooter; under this it makes no bullets. */
    static final double SOFT_FLOOR = 0.1;
    static final double SWITCH_GAIN = 0.9;
    static final double REACHED = 20;

    /**
     * MMOVE-15 (arm msurf), the melee surfer: off a team, the top three's way. Each seen shot is
     * a wave weighed by who else is nearer its shooter ({@link #crowdWeight}); once Hadur's log of
     * that shooter's hits holds {@link TeamDanger#MIN_SAMPLES}, its bullets are the learned aims
     * (MMOVE-10's log, fed off a team by Hadur's own hits) in place of head-on and linear; and the
     * destination is chosen by the wave check (TMODE-11): the {@link #WAVE_RERANK} least risky
     * candidates driven to, scored by risk and the waves' damage on the way. On from 3.21
     * (pc-melee-surf: +0.99 +- 0.19 census APS, PR #462).
     */
    public static final boolean MELEE_SURF = true;
    /**
     * MMOVE-22 (arm mdmg), inspired by Diamond's melee movement: off a team, each opponent's risk
     * term weighs by the damage its bullets have done to Hadur over the whole battle, plus
     * {@link #DAMAGE_BASE}, times its mean distance from Hadur (a gun that hits from afar is the
     * more dangerous), the weights scaled to average 1 over the living opponents. Without it a hit
     * is remembered for {@link #RECENT_HIT_TICKS} ticks only. On from 3.21: pc-melee-dia dm
     * +0.43 ± 0.17 with the low end +0.26, endgame wins +0.7, others outlived +0.5, skips +8%
     * (PR #503).
     */
    public static final boolean MELEE_DAMAGE_MEMORY = true;
    static final double DAMAGE_BASE = 10;
    /** MMOVE-22: the mean distance taken for an opponent never scanned. */
    static final double DAMAGE_DISTANCE_START = 500;
    static final double PERIPHERY_K = 0.2;
    static final double CUTOFF_K = 0.4;
    static final double FIGHT_K = 0.4;
    static final double FIGHT_WEIGHT = 2.0;
    static final double CUTOFF_DISTANCE = 220.0;
    static final double FIGHT_CLEARANCE = 350.0;
    static final double FINISH_RANGE = 550.0;

    static final double UNIT = 100.0 * 100.0;
    /**
     * A robot's top speed, and the most drift an unseen opponent's position is given beyond
     * the usual {@link #SWEEP_TICKS} between scans, which every position shares.
     */
    static final double MAX_SPEED = 8.0;
    static final double MAX_DRIFT = 400.0;
    static final long SWEEP_TICKS = 10;
    /** Opponents whose data has gone stale do not cap the ring. */
    static final long CAP_MAX_AGE = EnemyInfo.STALE_TICKS;
    /** TMODE-11: the lowest-risk candidates driven to, the ticks each drive is checked, and the damage term's weight. */
    static final int WAVE_RERANK = 8;
    static final int WAVE_TICKS = 30;
    static final double WAVE_DAMAGE_K = 3.0;
    /** TMODE-11: the share of a shot spread evenly over its escape angle, and the least median damage. */
    static final double WAVE_UNIFORM = 0.3;
    static final double WAVE_MEDIAN_FLOOR = 0.1;
    /** TMODE-76: on a calibrated wave the uniform share's standard deviation about head-on, as a share of the escape angle. */
    static final double CALIB_SPREAD = 0.4;
    /** TMODE-11: a robot's half-width, px: a wave hits the box it crosses. */
    static final double WAVE_HALF = 18;
    /** The ring never shrinks below a robot's width, so Hadur can always move. */
    static final double MIN_RING = 36.0;
    /** TMODE-45: an armed enemy this near and closing is a chaser. */
    static final double QUARTERS_RANGE = 200.0;
    /** TMODE-45: a destination nearer the chaser than this pays. */
    static final double QUARTERS_KEEP = 150.0;
    /** TMODE-45: what a destination on the chaser pays; it falls to nothing at {@link #QUARTERS_KEEP}. */
    static final double QUARTERS_K = 10.0;

    /** What the movement sees this tick. */
    /**
     * MMOVE-31: off a team with three or more opponents, the fire lanes. Each opponent fires
     * mostly at its nearest robots, and a shot that misses flies on past its target. Every
     * opponent S and each other opponent T it may aim at make a lane: the ray from S through T,
     * as wide as S's escape angle at that distance. A candidate inside a lane pays the chance S
     * aims at T ({@code 1/(1+k)^2} by T's nearness rank k from S, Hadur counted, normalised)
     * times the share of the lane Hadur's width covers, times {@link #LANE_K}. Hadur's own lane
     * is left to the surfer. Scored at the destination only. Off: the screen arm {@code mlane}.
     */
    public static final boolean FIRE_LANES = false;
    static final double LANE_K = 1.0;
    /** MMOVE-31: the crowd shot the lanes assume, for the escape angle. */
    static final double LANE_POWER = 2.0;
    static final double LANE_HALF_WIDTH = 18.0;
    /**
     * MMOVE-38: off a team with three or more opponents, the time-resolved lane price. A reranked
     * destination's drive is checked against the shots each opponent could fire down each of its
     * {@link #lanes} on any of {@link #LANE_PATH_FIRES} ticks of the next {@link #WAVE_TICKS}: the
     * shot is a bullet flying the lane at {@link #LANE_POWER}'s speed, and it counts where Hadur's box
     * is on it on the tick it passes. The expected hits, times {@link #LANE_PATH_DAMAGE} and the
     * lane's weight, join the drive's wave damage. A candidate that crosses a lane at a time no shot
     * can be there pays nothing, one that drives along it pays. Off: the screen arm {@code mlpath}.
     */
    public static final boolean LANE_PATH = false;
    /**
     * MMOVE-40: with {@link #LANE_PATH}, off a team with three or more opponents, the reranked
     * destinations are spread: walking the candidates from least risk up, one whose bearing from Hadur
     * is within {@link #POOL_SPREAD} of one already taken is passed over, so the drives the wave and
     * lane checks choose among head different ways. Short of {@link #WAVE_RERANK} spread picks, the
     * passed-over candidates fill in by risk. Off: the screen arm {@code mlpool}.
     */
    public static final boolean LANE_POOL = false;
    static final double POOL_SPREAD = 0.6;
    /**
     * MMOVE-70: off a team, the wave check prices each reranked destination along the drive the robot really
     * flies ({@link Momentum#drive}: its heading and velocity, the engine's turn rate, the brake, the 4 px a tick
     * cap through a turn over 45 degrees) in place of a straight drive from a standstill already pointed at it.
     * A destination behind the robot then costs the turn and the brake it needs. TMODE-49 does this on a team.
     * Not applied while {@link #TWO_LEG} or {@link #LANE_PATH} is on: those price from a standstill and the drives would disagree.
     * Off: the screen arm {@code mmomentum}.
     */
    public static final boolean MOMENTUM_SOLO = false;
    /**
     * MMOVE-69: off a team with three or four opponents alive, a destination within {@link #KEEP_RANGE} px of
     * an opponent pays {@link #KEEP_K} x (1 - d / range)^2 for it, scaled by what that opponent can do: its gun
     * counts in full when the cooling of its last shot the tracker inferred (at the latest tick it could have
     * fired) ends within {@link #KEEP_READY} ticks (or none was seen) and a {@link #KEEP_COLD} share otherwise, and by its energy over {@link #KEEP_ENERGY}
     * (at most 1; nothing at 0.1 or less). MMOVE-47's flat pull cut damage taken a fifth and left APS level.
     * Off: the screen arm {@code mkeep}.
     */
    public static final boolean KEEP_APART = false;
    static final double KEEP_RANGE = 450;
    static final double KEEP_K = 1.0;
    static final int KEEP_READY = 12;
    static final double KEEP_COLD = 0.3;
    static final double KEEP_ENERGY = 50;

    /**
     * MMOVE-71: off a team with three or more opponents alive, the enemy part of a destination's risk is cut near a
     * wall while no opponent stands near the destination, in place of the always-on perimeter pull the ledger row for
     * {@code mperim} closed (it also cut the risk next to shooters, which raised the aimed fire taken).
     * The cut is {@link #WALL_GATE_K} x how close the point is to a wall x how far its nearest opponent is
     * (nothing inside {@link #WALL_GATE_NEAR}, all of it from {@link #WALL_GATE_FAR}). Off: screen arm {@code mwallgate}.
     */
    public static final boolean WALL_GATE = false;
    static final double WALL_GATE_K = 0.2;
    static final double WALL_GATE_EDGE = 150;
    static final double WALL_GATE_NEAR = 250;
    static final double WALL_GATE_FAR = 500;
    /**
     * MMOVE-68: off a team with three or more opponents, the destinations driven to also include up to
     * {@link #BEHIND_MAX} points just behind another opponent as seen from the opponent nearest Hadur
     * ({@link #BEHIND_OFFSET} px past it on that line), taken by least risk and always among the reranked
     * destinations, so the wave check can choose a spot whose nearest shooter has another robot in its line.
     * The ring candidates the lane prices (MMOVE-38 to 46) chose among differed too little to separate.
     * Off: the screen arm {@code mbehind}.
     */
    public static final boolean BEHIND = false;
    /**
     * MMOVE-72: off a team with three or more opponents alive, up to {@link #WALL_PTS_MAX} points
     * {@link #WALL_PTS_GAP} px off the nearest wall (straight out from Hadur and {@link #WALL_PTS_ALONG} px along the wall
     * either way) join the destinations driven, by least risk, when that wall is within {@link #WALL_PTS_REACH} px and
     * no opponent is within {@link #WALL_PTS_NEAR} px of the point. The ring never offers a point at the wall, and the
     * wall cut that priced it instead (MMOVE-71) left the wall distance where it was. Only the melee surfer's wave check (rerankBest) offers them, as for {@link #BEHIND}. Off: the screen arm {@code mwallpts}.
     */
    public static final boolean WALL_POINTS = false;
    static final int WALL_PTS_MAX = 2;
    static final double WALL_PTS_GAP = 50;
    static final double WALL_PTS_ALONG = 150;
    static final double WALL_PTS_REACH = 350;
    static final double WALL_PTS_NEAR = 250;
    static final int BEHIND_MAX = 2;
    static final double BEHIND_OFFSET = 80;
    static final double BEHIND_RANGE = 450;
    /**
     * MMOVE-41: with {@link #LANE_POOL}, the damage term of the wave score weighs {@link #POOL_DAMAGE_K}
     * in place of {@link #WAVE_DAMAGE_K}, so the aimed shots in flight price as heavily against the lane
     * term as they do against risk. Off: the screen arm {@code mlpoolk}.
     */
    public static final boolean LANE_POOL_K = false;
    /**
     * MMOVE-42: with {@link #LANE_PATH}, each reranked destination is also priced with the drive held back
     * {@link #TIMED_HOLD} ticks (the lane shots in flight go by before it moves). When a held drive scores
     * least, Hadur stays where it is this tick and decides again next tick. Off: the screen arm
     * {@code mltimed}.
     */
    public static final boolean LANE_TIMED = false;
    static final int TIMED_HOLD = 10;
    /**
     * MMOVE-43: with {@link #LANE_TIMED}, the held drive slides {@link #SIDE_STEP} px to the side of the
     * line to its destination (the side whose lane price is less) for the held ticks in place of standing
     * still, and Hadur drives to that spot when the held drive scores least. Off: the screen arm
     * {@code mlside}.
     */
    public static final boolean LANE_SIDE = false;
    static final double SIDE_STEP = 80;
    /**
     * MMOVE-44: with {@link #LANE_TIMED}, a held drive is priced only while every opponent is at least
     * {@link #FAR_HOLD} px away, so the held ticks give no near shooter a settled target. Off: the screen
     * arm {@code mlfar}.
     */
    public static final boolean LANE_FAR = false;
    static final double FAR_HOLD = 350;
    /**
     * MMOVE-46: with {@link #LANE_TIMED}, a held drive also costs the aimed fire a still target draws: per
     * opponent that has Hadur for its nearest robot, the shots its gun fires over the held ticks, times
     * {@link #HOLD_NEAR} for the chance it aims at Hadur and {@link #HOLD_HIT} for a still target being hit,
     * at {@link #LANE_PATH_DAMAGE} a hit. Off: the screen arm {@code mlholdk}.
     */
    public static final boolean LANE_HOLDK = false;
    static final double HOLD_NEAR = 0.44;
    static final double HOLD_HIT = 0.5;
    /**
     * MMOVE-45: with {@link #LANE_TIMED}, a held drive is not priced while a shot fired in the last
     * {@link #LIFT_AGE} ticks is in flight at Hadur: Hadur is the shooter's nearest robot, or the shot's
     * assumed heading is within {@link #LIFT_ARC} rad of the line from the shooter to Hadur. Off: the
     * screen arm {@code mllift}.
     */
    public static final boolean LANE_LIFT = false;
    static final int LIFT_AGE = 20;
    static final double LIFT_ARC = 0.25;
    static final double POOL_DAMAGE_K = 4.5;
    /**
     * MMOVE-39: with {@link #LANE_PATH}, a shooter's shots fire when its gun is ready, in place of any of
     * {@link #LANE_PATH_FIRES} ticks: from its last seen shot, power p heats the gun 1 + p/5 and the
     * default cooling takes 10 + 2p ticks to clear it; the next shot comes within {@link #READY_SLACK}
     * ticks of that and the one after a cooling later, over the drive's ticks. A shooter with no shot
     * seen is ready now. Off: the screen arm {@code mlready}.
     */
    public static final boolean LANE_PATH_READY = false;
    static final int READY_SLACK = 6;
    static final int READY_STEP = 3;
    static final int LANE_PATH_FIRES = 6;
    static final int LANE_PATH_STEP = 5;
    static final double LANE_PATH_DAMAGE = 8.0;
    /**
     * MMOVE-32: off a team with two opponents left, the line-up. In the traced census (BENCH-362)
     * Hadur takes 2.25 times the damage a tick when the two enemies stand more than 90 degrees apart
     * as it does when they stand within 45: two shooters in one direction can be dodged as one. A
     * candidate pays the angle the two enemies make at it, as a share of a half turn, times
     * {@link #LINEUP_K}, discounted by the staler of the two scans. Scored at the destination only.
     * Off: the screen arm {@code mline}.
     */
    public static final boolean LINE_UP = false;
    static final double LINEUP_K = 1.0;

    /**
     * MMOVE-33: off a team, each opponent's term weighs by how likely Hadur is its target, in place of
     * the closest-robot doubling: (the distance from the opponent to its nearest other robot over its
     * distance to Hadur at the candidate) squared, from {@link #TARGET_MIN} to 1, times the closest
     * factor. Hadur is the likely target where nobody else is nearer; a far shooter with a neighbour
     * close by is likely aiming at the neighbour. Off: the screen arm {@code mtarget}.
     */
    public static final boolean TARGET_WEIGHT = false;

    /**
     * MMOVE-34: off a team, the wave check prices a second leg. Each of the {@link #WAVE_RERANK}
     * destinations is driven to and then, for {@link #TWO_LEG_TICKS} ticks in all, on to the safest of
     * stopping there or eight points {@link #TWO_LEG_STEP} px from it (one the risk sum does not
     * make worse by more than {@link #TWO_LEG_SLACK}); the waves' damage along both legs is that
     * destination's damage. Master prices one straight leg for {@link #WAVE_TICKS} ticks. Melee only:
     * the duel never reaches this class. Off: the screen arm {@code mtwoleg}.
     */
    public static final boolean TWO_LEG = false;
    /**
     * MMOVE-35: with {@link #TWO_LEG} on, a destination's risk is the mean of its own risk sum and its
     * chosen second-leg point's, so the second leg is priced from its own destination risk and not only
     * by the waves on the way. Off: the arm {@code mtwolegp} (suffix tk) turns both on.
     */
    public static final boolean TWO_LEG_PRICE = false;
    /**
     * MMOVE-36: with {@link #TWO_LEG} on, the second leg is driven. The point the wave check chose for the
     * picked destination is remembered, and on the first decision after Hadur reaches that destination it
     * becomes the destination, in place of a fresh pick from the ring. Off: the arm {@code mtwolegd}
     * (suffix tj) turns it on with TWO_LEG.
     */
    public static final boolean TWO_LEG_DRIVE = false;
    private Point2D.Double firstLeg, secondLeg, lastSecond;
    static final int TWO_LEG_TICKS = 50;
    static final double TWO_LEG_STEP = 140;
    static final double TWO_LEG_SLACK = 0.5;
    static final double TWO_LEG_MARGIN = 36;
    static final double TARGET_MIN = 0.12;

    /** MMOVE-33: the likelihood weight, (nearestOther / d)^2 clamped to {@link #TARGET_MIN}..1. */
    static double targetWeight(double nearestOther, double d) {
        double q = nearestOther / Math.max(1.0, d);
        return Math.min(1.0, Math.max(TARGET_MIN, q * q));
    }

    public static final class View {
        final Point2D.Double me;
        final double energy;
        final long now;
        final int others;
        final List<EnemyInfo> enemies;
        final List<VirtualBullet> bullets;
        final MeleeStrategy.Plan plan;
        /** Per enemy: the distance to its nearest other opponent. */
        final double[] nearestOther;
        /** MMOVE-6: the living teammates whose position is fresh; empty off a team. */
        final List<Roster.Mate> mates;
        /** TMODE-3, TMODE-4: the point this decision is drawn to, or null; only on a team. */
        Pull pull;
        /** TMODE-9: the teammates' bullets in flight this decision weighs; empty unless MATEFIRE. */
        List<VirtualBullet> mateBullets = List.of();
        /** TMODE-25: the teammates' bullets in flight each candidate's drive is checked against; empty unless PATH. */
        List<VirtualBullet> pathBullets = List.of();
        /** TMODE-33: whether the enemy terms count every robot between an enemy and the point; only on a team. */
        boolean concord;
        /** TMODE-45: the enemy closing inside {@link #QUARTERS_RANGE}, or null; only on a team under QUARTERS. */
        EnemyInfo chaser;
        /** TMODE-49: whether each candidate's drive is simulated from the member's heading and velocity; only on a team under MOMENTUM. */
        boolean momentum;
        /** TMODE-49: whether the drive keeps full speed through a sharp turn (QUARTERS with a chaser, TMODE-45). */
        boolean fullSpeed;
        /** TMODE-83: the speed limit of the slow candidate drives, or 0 for none. */
        double slowCap;
        /** TMODE-85: the damage weight of the wave score under HEAVY, or 0 for the shipped weight. */
        double damageK;
        /** TMODE-49: the member's body heading and velocity this tick. */
        double heading, velocity;
        /** MMOVE-31: per opponent, its lanes (bearing, weight) to each other opponent; built on first use. */
        double[][] laneBearing, laneWeight;
        /** TIME-18: {@link #bullets} and {@link #mateBullets} laid out for scoring many points; built on first use. */
        private ShotTerm shots, mateShots;
        private List<VirtualBullet> mateShotsOf;

        /** The bullets' danger at {@code p} (MMOVE-3). */
        double shotRisk(Point2D.Double p) {
            if (shots == null) shots = new ShotTerm(bullets);
            return shots.at(p, me, now);
        }

        /** The teammates' bullets' danger at {@code p} (TMODE-9). */
        double mateShotRisk(Point2D.Double p) {
            if (mateShotsOf != mateBullets) {
                mateShots = new ShotTerm(mateBullets);
                mateShotsOf = mateBullets;
            }
            return mateShots.at(p, me, now);
        }

        View(Point2D.Double me, double energy, long now, int others, List<EnemyInfo> enemies,
             List<VirtualBullet> bullets, MeleeStrategy.Plan plan) {
            this(me, energy, now, others, enemies, bullets, plan, List.of());
        }

        View(Point2D.Double me, double energy, long now, int others, List<EnemyInfo> enemies,
             List<VirtualBullet> bullets, MeleeStrategy.Plan plan, List<Roster.Mate> mates) {
            this.mates = mates;
            this.me = me;
            this.energy = energy;
            this.now = now;
            this.others = others;
            this.enemies = enemies;
            this.bullets = relevant(bullets, me, now);
            this.plan = plan;
            this.nearestOther = new double[enemies.size()];
            for (int i = 0; i < enemies.size(); i++) {
                double best = Double.POSITIVE_INFINITY;
                for (int j = 0; j < enemies.size(); j++) {
                    if (i == j) continue;
                    // A neighbour unseen for a while may have moved away: take it as far as it
                    // could be, so an old position never hides Hadur being the closest.
                    EnemyInfo o = enemies.get(j);
                    double drift = Math.min(MAX_DRIFT, MAX_SPEED * Math.max(0, o.age(now) - SWEEP_TICKS));
                    best = Math.min(best, enemies.get(i).location.distance(o.location) + drift);
                }
                nearestOther[i] = best;
            }
        }
    }

    private final BattleField field;
    private final Point2D.Double centre;
    /** TMODE-45: whether the last decision had a chaser. */
    private boolean quartered;
    /** TMODE-49: the member's body heading and velocity, set by the controller each tick. */
    private double heading, velocity;
    private final Deque<VirtualBullet> bullets = new ArrayDeque<>();
    /** TMODE-9: the teammates' bullets from their reports, oldest first. */
    private final Deque<VirtualBullet> mateBullets = new ArrayDeque<>();
    private final Set<EnemyShot> seenShots =
        Collections.newSetFromMap(new IdentityHashMap<EnemyShot, Boolean>());
    /** MMOVE-26: the crowd weight the surfer gave each shot it processed, for the hit record. */
    private final Map<EnemyShot, Weighed> weighed = new IdentityHashMap<>();

    /** MMOVE-26: what the surfer saw of a shot when it first processed it. */
    public static final class Weighed {
        /** Living opponents nearer the shooter than Hadur was when it fired. */
        public final int nearer;
        /** The crowd weight given; under {@link #SOFT_FLOOR} the shot made no bullets. */
        public final double weight;

        Weighed(int nearer, double weight) {
            this.nearer = nearer;
            this.weight = weight;
        }
    }

    /** MMOVE-26: what the surfer saw of {@code shot} when it processed it, or null if it never did. */
    public Weighed weighed(EnemyShot shot) {
        return shot == null ? null : weighed.get(shot);
    }
    private final Deque<Point2D.Double> past = new ArrayDeque<>();
    private Point2D.Double destination;
    private Point2D.Double openingSpot;
    private long round = -1;
    /** MMOVE-15: whether this movement surfs off a team. */
    private boolean surf = MELEE_SURF;
    /** MMOVE-22: whether this movement remembers the damage each gun has done. */
    private boolean damageMemory = MELEE_DAMAGE_MEMORY;
    /** MMOVE-22: this tick's weight per opponent, averaging 1; empty when the switch is off. */
    private Map<String, Double> damageWeight = Map.of();
    public boolean damageMemory() {
        return damageMemory;
    }

    /** MMOVE-22: sets the damage memory, for tests. */
    void damageMemory(boolean on) {
        this.damageMemory = on;
    }

    /** MMOVE-22: the weights this decision's enemy terms carry, from {@link #damageWeights}. */
    public void damageWeights(Map<String, Double> weights) {
        this.damageWeight = weights == null ? Map.of() : weights;
    }

    /**
     * MMOVE-22: each living opponent's weight, (its damage to Hadur + {@link #DAMAGE_BASE}) x its
     * mean distance, scaled so the weights average 1; an opponent without a scan takes
     * {@link #DAMAGE_DISTANCE_START}.
     */
    public static Map<String, Double> damageWeights(List<EnemyInfo> alive, ToDoubleFunction<String> damage,
                                                    ToDoubleFunction<String> meanDistance) {
        if (alive.isEmpty()) return Map.of();
        Map<String, Double> raw = new HashMap<>();
        double sum = 0;
        for (EnemyInfo e : alive) {
            double d = meanDistance.applyAsDouble(e.name);
            if (!(d > 0)) d = DAMAGE_DISTANCE_START;
            double w = (Math.max(0, damage.applyAsDouble(e.name)) + DAMAGE_BASE) * d;
            raw.put(e.name, w);
            sum += w;
        }
        double mean = sum / alive.size();
        Map<String, Double> out = new HashMap<>();
        for (Map.Entry<String, Double> x : raw.entrySet()) out.put(x.getKey(), x.getValue() / mean);
        return out;
    }
    private int lastCandidates;
    /** MMOVE-8: this member's place in the team's roster, or -1 off a team. */
    private int teamIndex = -1;
    /** This member's name on a team (TMODE-13); null off one. */
    private String teamName;
    /** MMOVE-8: XORed into the noise field's hash; 0 off a team, so the field is MMOVE-1's. */
    private long salt;
    /** TMODE-27: Ogi's dodge, its shot profiles and aim experts; read only while it plays. */
    private final TeamDodge dodge;

    public MinimumRiskMovement(BattleField field) {
        this.field = field;
        this.centre = new Point2D.Double(field.width / 2, field.height / 2);
        this.dodge = new TeamDodge(field);
    }

    /** TMODE-27: the dodge's profiles and experts. */
    TeamDodge dodge() {
        return dodge;
    }

    /** TMODE-27: drops every virtual bullet, when the dodge's profiles stand in for them. */
    void clearBullets() {
        bullets.clear();
        seenShots.clear();
        weighed.clear();
    }

    /**
     * MMOVE-8: this member's place in the team's roster, 0 up; a negative index is off a team.
     * It salts the noise field and fans the opening spots out along the walls.
     */
    public void team(int index) {
        teamIndex = index < 0 ? -1 : index;
        salt = index < 0 ? 0 : mix(index + 1L);
    }

    /** MMOVE-8 with this member's own name, by which TMODE-13 orders the team. */
    public void team(int index, String name) {
        team(index);
        teamName = name;
    }

    /** Whether this member is on a team: a roster place, or a living teammate in sight (MEND-3 reads it). */
    private boolean onTeam(List<Roster.Mate> mates) {
        return teamIndex >= 0 || !mates.isEmpty();
    }

    public void newRound() {
        destination = null;
        firstLeg = null;
        secondLeg = null;
        openingSpot = null;
        bullets.clear();
        mateBullets.clear();
        seenShots.clear();
        weighed.clear();
        past.clear();
        dodge.newRound();
        round++;
    }

    /** MMOVE-15: sets the melee surfer, for tests. */
    void surf(boolean on) {
        this.surf = on;
    }

    /** TMODE-49: the member's body heading (radians) and velocity this tick, for MOMENTUM's simulated drive. */
    public void motion(double heading, double velocity) {
        this.heading = heading;
        this.velocity = velocity;
    }

    /**
     * TMODE-49: the member's positions driving to {@code to} for {@code ticks} ticks from its
     * heading and velocity ({@link Momentum#drive}).
     */
    double[][] drivePath(View v, Point2D.Double to, int ticks) {
        return drivePath(v, to, ticks, Momentum.MAX_VELOCITY);
    }

    /** TMODE-83: as above with the drive's speed held to {@code speedCap}. */
    double[][] drivePath(View v, Point2D.Double to, int ticks, double speedCap) {
        return Momentum.drive(v.me.x, v.me.y, v.heading, v.velocity, to.x, to.y, ticks, v.fullSpeed, speedCap,
            field.width, field.height);
    }

    /** TMODE-83: the speed limit the last destination was chosen to be driven at, or 0 for none. */
    public double chosenCap() {
        return chosenCap;
    }

    private double chosenCap;

    /** TMODE-25, TMODE-49: the teammates' bullets met driving to {@code to}, simulated under MOMENTUM, else from a standstill. */
    double pathDamageFor(View v, Point2D.Double to, List<VirtualBullet> bullets) {
        if (bullets.isEmpty()) return 0;
        return v.momentum ? TeamRisk.pathDamage(drivePath(v, to, TeamRisk.PATH_TICKS), v.now, bullets)
            : TeamRisk.pathDamage(v.me, to, v.now, bullets);
    }

    /** MMOVE-15: whether this movement surfs off a team. */
    public boolean surfing() {
        return surf;
    }

    /**
     * Off a team: {@link #updateBullets(List, RobotStateLog, Point2D.Double, long)}, MMOVE-3.
     * {@code enemies} are the living opponents.
     */
    public void updateMeleeBullets(List<EnemyShot> shots, RobotStateLog myPath, Point2D.Double me,
                                   long now, List<EnemyInfo> enemies) {
        updateMeleeBullets(shots, myPath, me, now, enemies, null);
    }

    /**
     * As above, where with MMOVE-15 each shot also weighs by its {@link #crowdWeight} and a
     * shooter whose log in {@code danger} is deep enough makes its learned aims.
     */
    public void updateMeleeBullets(List<EnemyShot> shots, RobotStateLog myPath, Point2D.Double me,
                                   long now, List<EnemyInfo> enemies, TeamDanger danger) {
        boolean learn = surf && danger != null;
        if (!learn) {
            updateBullets(shots, myPath, me, now);
            return;
        }
        for (EnemyShot s : shots) {
            if (!seenShots.add(s)) continue;
            RobotState at = myPath.getState(s.fireTime);
            if (at == null) at = myPath.getState(s.fireTime + 1);
            Point2D.Double target = at == null ? me : at.location;
            int k = nearer(s, target, enemies);
            double w = crowdWeight(s, target, enemies);
            weighed.put(s, new Weighed(k, w));
            if (w < SOFT_FLOOR) continue;
            List<TeamDanger.Aim> aims = at != null ? danger.aims(s, at) : null;
            if (aims != null) {
                // The SURF_AIMS nearest aims carry the shot's whole weight: melee has many shots
                // in flight, and every bullet costs each candidate's risk sum.
                int n = Math.min(SURF_AIMS, aims.size());
                double all = 0, top = 0;
                for (int i = 0; i < aims.size(); i++) {
                    all += aims.get(i).weight;
                    if (i < n) top += aims.get(i).weight;
                }
                for (int i = 0; i < n; i++) {
                    TeamDanger.Aim a = aims.get(i);
                    add(new VirtualBullet(s, VirtualBullet.Aim.LEARNED, a.heading, w * a.weight * all / top));
                }
                continue;
            }
            addGuesses(s, at, target, w);
        }
        double reach = Math.hypot(field.width, field.height);
        for (Iterator<VirtualBullet> it = bullets.iterator(); it.hasNext(); ) {
            if (it.next().passed(me, now, reach)) it.remove();
        }
        seenShots.retainAll(shots);
        weighed.keySet().retainAll(shots);
    }

    private void addGuesses(EnemyShot s, RobotState at, Point2D.Double target, double w) {
        double hot = DiaUtils.absoluteBearing(s.source, target);
        double linear = at == null ? hot : VirtualBullet.linearHeading(s.source, target,
            at.heading, at.velocity, s.speed(), field.width, field.height);
        add(new VirtualBullet(s, VirtualBullet.Aim.HEAD_ON, hot, w));
        add(new VirtualBullet(s, VirtualBullet.Aim.LINEAR, linear, w));
    }

    /**
     * MMOVE-15: the share of {@code shot} aimed at Hadur, standing at {@code me} when it was
     * fired: 1/(1+k)^2 for the k living opponents other than its shooter nearer its source.
     */
    static double crowdWeight(EnemyShot shot, Point2D.Double me, List<EnemyInfo> enemies) {
        int k = nearer(shot, me, enemies);
        return 1.0 / ((1 + k) * (1 + k));
    }

    /** The k of {@link #crowdWeight}: living opponents other than the shooter nearer {@code shot}'s source than {@code me}. */
    static int nearer(EnemyShot shot, Point2D.Double me, List<EnemyInfo> enemies) {
        double mine = shot.source.distance(me);
        int k = 0;
        for (EnemyInfo e : enemies) {
            if (e.location == null || e.name.equals(shot.shooter)) continue;
            if (shot.source.distance(e.location) < mine) k++;
        }
        return k;
    }

    /**
     * TMODE-9: a teammate's bullet, from its report: fired from {@code at} on {@code tick}
     * along {@code heading}. Kept whether or not MATEFIRE is on; read only when it is.
     */
    public void mateShot(String mate, Point2D.Double at, long tick, double heading, double power) {
        while (mateBullets.size() >= MATE_BULLETS) mateBullets.removeFirst();
        mateBullets.addLast(new VirtualBullet(new EnemyShot(mate, at, tick, power, 0), VirtualBullet.Aim.HEAD_ON, heading));
    }

    /** TMODE-9: the teammates' bullets that have not yet passed {@code me}; the rest are dropped. */
    List<VirtualBullet> mateBullets(Point2D.Double me, long now) {
        double reach = Math.hypot(field.width, field.height);
        mateBullets.removeIf(b -> b.passed(me, now, reach));
        return new ArrayList<>(mateBullets);
    }

    /** Virtual bullets in flight, for tests and the bench. */
    public List<VirtualBullet> bullets() {
        return new ArrayList<>(bullets);
    }

    /** Candidates the last decision scored (MMOVE-1). */
    public int lastCandidates() {
        return lastCandidates;
    }

    /**
     * Turns newly recorded shots into a head-on and a linear virtual bullet each, aimed at
     * where Hadur was when they were fired, and drops the bullets that have passed Hadur
     * (MMOVE-3).
     */
    public void updateBullets(List<EnemyShot> shots, RobotStateLog myPath, Point2D.Double me,
                              long now) {
        for (EnemyShot s : shots) {
            if (!seenShots.add(s)) continue;
            RobotState at = myPath.getState(s.fireTime);
            if (at == null) at = myPath.getState(s.fireTime + 1);
            Point2D.Double target = at == null ? me : at.location;
            double hot = DiaUtils.absoluteBearing(s.source, target);
            double linear = at == null ? hot : VirtualBullet.linearHeading(s.source, target,
                at.heading, at.velocity, s.speed(), field.width, field.height);
            add(new VirtualBullet(s, VirtualBullet.Aim.HEAD_ON, hot));
            add(new VirtualBullet(s, VirtualBullet.Aim.LINEAR, linear));
        }
        double reach = Math.hypot(field.width, field.height);
        for (Iterator<VirtualBullet> it = bullets.iterator(); it.hasNext(); ) {
            VirtualBullet b = it.next();
            if (b.passed(me, now, reach)) {
                it.remove();
            }
        }
        // Forget only the shots the tracker no longer holds, so each one turns into bullets once.
        seenShots.retainAll(shots);
    }

    /**
     * On a team (T6): as above, where {@code mates} are the living teammates' positions. With
     * {@code nearest} (TMODE-20 OWN) a shot whose source was nearer a teammate than Hadur makes
     * no bullets (MMOVE-9's rule); with {@code only} (TMODE-21 HEADON, TMODE-22 LINEAR) each shot
     * makes one virtual bullet, on that aim, at {@link TeamRisk#ONE_AIM_WEIGHT}: the team's code aims no
     * other way. With neither, or no teammate, this is
     * {@link #updateBullets(List, RobotStateLog, Point2D.Double, long)}.
     */
    public void updateBullets(List<EnemyShot> shots, RobotStateLog myPath, Point2D.Double me,
                              long now, List<Point2D.Double> mates, boolean nearest, VirtualBullet.Aim only) {
        if (mates.isEmpty() || (!nearest && only == null)) {
            updateBullets(shots, myPath, me, now);
            return;
        }
        int cap = MAX_BULLETS;
        for (EnemyShot s : shots) {
            if (!seenShots.add(s)) continue;
            RobotState at = myPath.getState(s.fireTime);
            if (at == null) at = myPath.getState(s.fireTime + 1);
            Point2D.Double target = at == null ? me : at.location;
            if (nearest && !TeamDanger.aimedAtMe(s, target, mates)) continue;
            double hot = DiaUtils.absoluteBearing(s.source, target);
            if (only == VirtualBullet.Aim.HEAD_ON) {
                add(new VirtualBullet(s, VirtualBullet.Aim.HEAD_ON, hot, ONE_AIM_WEIGHT), cap);
                continue;
            }
            double linear = at == null ? hot : VirtualBullet.linearHeading(s.source, target,
                at.heading, at.velocity, s.speed(), field.width, field.height);
            if (only == VirtualBullet.Aim.LINEAR) {
                add(new VirtualBullet(s, VirtualBullet.Aim.LINEAR, linear, ONE_AIM_WEIGHT), cap);
                continue;
            }
            add(new VirtualBullet(s, VirtualBullet.Aim.HEAD_ON, hot, 1.0), cap);
            add(new VirtualBullet(s, VirtualBullet.Aim.LINEAR, linear, 1.0), cap);
        }
        double reach = Math.hypot(field.width, field.height);
        for (Iterator<VirtualBullet> it = bullets.iterator(); it.hasNext(); ) {
            if (it.next().passed(me, now, reach)) it.remove();
        }
        seenShots.retainAll(shots);
    }

    private void add(VirtualBullet b) {
        add(b, MAX_BULLETS);
    }

    private void add(VirtualBullet b, int cap) {
        while (bullets.size() >= cap) bullets.removeFirst();
        bullets.addLast(b);
    }

    /** Picks this tick's destination. */
    public Point2D.Double chooseDestination(Point2D.Double me, double energy, int others,
                                            List<EnemyInfo> enemies, long now,
                                            MeleeStrategy.Plan plan) {
        return chooseDestination(me, energy, others, enemies, now, plan, List.of());
    }

    /** As above, on a team: the living teammates {@code mates} add their terms (MMOVE-6, MMOVE-7). */
    public Point2D.Double chooseDestination(Point2D.Double me, double energy, int others,
                                            List<EnemyInfo> enemies, long now,
                                            MeleeStrategy.Plan plan, List<Roster.Mate> mates) {
        return chooseDestination(me, energy, others, enemies, now, plan, mates, TeamModes.NONE);
    }

    /**
     * As above, with the team's {@code modes} against this team (T7): {@link TeamModes.Mode#GANG}
     * and {@link TeamModes.Mode#FINISH} draw the decision to a point (TMODE-3, TMODE-4). With
     * no teammate the modes are not read.
     */
    public Point2D.Double chooseDestination(Point2D.Double me, double energy, int others,
                                            List<EnemyInfo> enemies, long now,
                                            MeleeStrategy.Plan plan, List<Roster.Mate> mates,
                                            Set<TeamModes.Mode> modes) {
        remember(me, now);
        chosenCap = 0;
        if (openingSpot == null) openingSpot = openingSpot(me);
        View v = new View(me, energy, now, others, enemies, new ArrayList<>(bullets), plan, mates);
        if (!mates.isEmpty() && !modes.isEmpty()) v.pull = pull(me, teamName, energy, others, enemies, now, mates, modes, field);
        if (!mates.isEmpty() && modes.contains(TeamModes.Mode.MATEFIRE)) v.mateBullets = relevant(mateBullets(me, now), me, now);
        v.concord = TeamConcord.MOVE && TeamConcord.RISK && !mates.isEmpty() && modes.contains(TeamModes.Mode.CONCORD);
        // TMODE-45: a chaser no longer caps the ring, so the far rings are there to flee to.
        v.chaser = !mates.isEmpty() && modes.contains(TeamModes.Mode.QUARTERS) ? chaser(me, enemies, now) : null;
        quartered = v.chaser != null;
        if (!mates.isEmpty() && modes.contains(TeamModes.Mode.MOMENTUM)) {
            v.momentum = true;
            v.heading = heading;
            v.velocity = velocity;
            v.fullSpeed = quartered;
            if (modes.contains(TeamModes.Mode.SLOW)) v.slowCap = TeamModes.SLOW_CAP;
            if (modes.contains(TeamModes.Mode.HEAVY)) v.damageK = TeamModes.HEAVY_K;
        }
        // Not with the two-leg or lane prices (MMOVE-34 to 46): they price from a standstill, so the two drives would disagree.
        if (MOMENTUM_SOLO && !TWO_LEG && !LANE_PATH && surf && !onTeam(mates)) {
            v.momentum = true;
            v.heading = heading;
            v.velocity = velocity;
            v.fullSpeed = false;
        }
        List<Point2D.Double> candidates = candidates(me, others, quartered ? without(enemies, v.chaser) : enemies, now, mates);
        lastCandidates = candidates.size();
        if (surf && !onTeam(mates)) {
            // MMOVE-15: the melee surfer picks by the wave check.
            if (TWO_LEG_DRIVE && TWO_LEG && secondLeg != null && firstLeg != null && me.distance(firstLeg) <= REACHED) {
                destination = secondLeg;
                firstLeg = null;
                secondLeg = null;
                return destination;
            }
            destination = waveBest(candidates, v);
            return destination;
        }
        if (!mates.isEmpty() && modes.contains(TeamModes.Mode.DODGE)) {
            v.pathBullets = mateBullets(me, now);
            if (!TeamDodge.OWN_FIRE) v.mateBullets = List.of();
            destination = dodgeBest(candidates, v, dodge.waves());
            return destination;
        }
        if (!mates.isEmpty() && modes.contains(TeamModes.Mode.PATH)) {
            v.pathBullets = mateBullets(me, now);
            if (!v.pathBullets.isEmpty()) {
                destination = TeamRisk.pathBest(this, destination, candidates, v);
                return destination;
            }
        }
        Point2D.Double best = null;
        double bestRisk = Double.POSITIVE_INFINITY;
        double[] risks = risks(candidates, v);
        for (int i = 0; i < risks.length; i++) {
            if (risks[i] < bestRisk) {
                bestRisk = risks[i];
                best = candidates.get(i);
            }
        }
        if (destination != null && destination.distance(me) > REACHED
                && bestRisk >= SWITCH_GAIN * risk(destination, v)) {
            return destination;
        }
        destination = best;
        return destination;
    }

    /**
     * {@link #CANDIDATES} points on rings around {@code me}, capped at
     * {@link #NEAREST_FRACTION} of the nearest opponent's distance and moved inside the
     * field's margin (MMOVE-1). With two opponents left the ring is the endgame one (MMOVE-4).
     */
    public List<Point2D.Double> candidates(Point2D.Double me, int others, List<EnemyInfo> enemies) {
        return candidates(me, others, enemies, Long.MIN_VALUE);
    }

    /**
     * As {@link #candidates(Point2D.Double, int, List)}, where only opponents scanned within
     * {@link #CAP_MAX_AGE} ticks of {@code now} cap the ring, and the cap is never below
     * {@link #MIN_RING}: an old position must not pin Hadur where the opponent used to be.
     */
    public List<Point2D.Double> candidates(Point2D.Double me, int others, List<EnemyInfo> enemies,
                                           long now) {
        return candidates(me, others, enemies, now, List.of());
    }

    /**
     * As above, where the nearest of {@code mates} caps the ring like the nearest opponent
     * (MMOVE-7); {@code mates} are the living teammates whose position is fresh at {@code now}.
     */
    public List<Point2D.Double> candidates(Point2D.Double me, int others, List<EnemyInfo> enemies,
                                           long now, List<Roster.Mate> mates) {
        boolean endgame = others == 2;
        double min = endgame ? ENDGAME_RING_MIN : RING_MIN;
        double max = endgame ? ENDGAME_RING_MAX : RING_MAX;
        double nearest = Double.POSITIVE_INFINITY;
        for (EnemyInfo e : enemies) {
            if (now != Long.MIN_VALUE && e.age(now) >= CAP_MAX_AGE) continue;
            nearest = Math.min(nearest, e.location.distance(me));
        }
        for (Roster.Mate m : mates) nearest = Math.min(nearest, m.at(now).distance(me));
        double cap = Math.max(MIN_RING, NEAREST_FRACTION * nearest);
        List<Point2D.Double> out = new ArrayList<>(CANDIDATES);
        for (int ring = 0; ring < RINGS; ring++) {
            double d = min + (max - min) * ring / (RINGS - 1);
            d = Math.min(d, cap);
            // Stagger the rings so their points do not line up.
            double offset = ring % 2 == 0 ? 0 : Math.PI / ANGLES;
            for (int i = 0; i < ANGLES; i++) {
                Point2D.Double p = DiaUtils.project(me, offset + i * 2 * Math.PI / ANGLES, d);
                out.add(clip(p));
            }
        }
        return out;
    }

    /** MMOVE-72: points at the nearest wall that no opponent stands near, least risk first. */
    List<Point2D.Double> wallPoints(View v) {
        double w = field.width, h = field.height;
        double dl = v.me.x, dr = w - v.me.x, db = v.me.y, dt = h - v.me.y;
        double m = Math.min(Math.min(dl, dr), Math.min(db, dt));
        List<Point2D.Double> out = new ArrayList<>();
        if (m > WALL_PTS_REACH) return out;
        double[][] raw;
        if (m == dl) raw = new double[][] {{WALL_PTS_GAP, v.me.y}, {WALL_PTS_GAP, v.me.y + WALL_PTS_ALONG}, {WALL_PTS_GAP, v.me.y - WALL_PTS_ALONG}};
        else if (m == dr) raw = new double[][] {{w - WALL_PTS_GAP, v.me.y}, {w - WALL_PTS_GAP, v.me.y + WALL_PTS_ALONG}, {w - WALL_PTS_GAP, v.me.y - WALL_PTS_ALONG}};
        else if (m == db) raw = new double[][] {{v.me.x, WALL_PTS_GAP}, {v.me.x + WALL_PTS_ALONG, WALL_PTS_GAP}, {v.me.x - WALL_PTS_ALONG, WALL_PTS_GAP}};
        else raw = new double[][] {{v.me.x, h - WALL_PTS_GAP}, {v.me.x + WALL_PTS_ALONG, h - WALL_PTS_GAP}, {v.me.x - WALL_PTS_ALONG, h - WALL_PTS_GAP}};
        for (double[] r : raw) {
            Point2D.Double p = clip(new Point2D.Double(r[0], r[1]));
            boolean near = false;
            for (EnemyInfo e : v.enemies) {
                if (e.age(v.now) >= CAP_MAX_AGE) continue;
                if (e.location.distance(p) < WALL_PTS_NEAR) {
                    near = true;
                    break;
                }
            }
            boolean same = false;
            for (Point2D.Double q : out) same |= q.distance(p) < 1;
            if (!near && !same && p.distance(v.me) > REACHED) out.add(p);
        }
        out.sort(java.util.Comparator.comparingDouble(p -> risk(p, v)));
        return out.size() > WALL_PTS_MAX ? new ArrayList<>(out.subList(0, WALL_PTS_MAX)) : out;
    }

    /** MMOVE-68: points just behind another opponent as seen from the opponent nearest Hadur, least risk first. */
    private List<Point2D.Double> behindPoints(View v) {
        EnemyInfo s0 = null;
        double nearest = Double.POSITIVE_INFINITY;
        for (EnemyInfo e : v.enemies) {
            if (e.age(v.now) >= CAP_MAX_AGE) continue;
            double d = e.location.distance(v.me);
            if (d < nearest) {
                nearest = d;
                s0 = e;
            }
        }
        List<Point2D.Double> out = new ArrayList<>();
        if (s0 == null) return out;
        for (EnemyInfo t : v.enemies) {
            if (t == s0 || t.age(v.now) >= CAP_MAX_AGE) continue;
            if (t.location.distance(v.me) > BEHIND_RANGE) continue;
            double a = DiaUtils.absoluteBearing(s0.location, t.location);
            out.add(clip(DiaUtils.project(t.location, a, BEHIND_OFFSET)));
        }
        out.sort(java.util.Comparator.comparingDouble(p -> risk(p, v)));
        return out.size() > BEHIND_MAX ? new ArrayList<>(out.subList(0, BEHIND_MAX)) : out;
    }

    /** MMOVE-69: the keep-apart pull, weighed by each opponent's gun readiness and energy. */
    private double keepApartRisk(Point2D.Double p, View v) {
        double total = 0;
        for (EnemyInfo e : v.enemies) {
            if (e.age(v.now) >= CAP_MAX_AGE || e.energy <= 0.1) continue;
            double d = p.distance(e.location);
            if (d >= KEEP_RANGE) continue;
            // The tracker's own last fire event, at the latest tick it could have fired (the gun is not ready sooner).
            double ready = e.lastFireTime < 0 ? 0
                : Math.max(0, e.lastFireTime + e.lastFireWindow + 10 + 2 * e.lastFirePower - v.now);
            double gun = ready <= KEEP_READY ? 1.0 : KEEP_COLD;
            double near = 1 - d / KEEP_RANGE;
            total += KEEP_K * near * near * gun * Math.min(1.0, e.energy / KEEP_ENERGY);
        }
        return total;
    }

    Point2D.Double clip(Point2D.Double p) {
        return new Point2D.Double(
            DiaUtils.limit(WALL_MARGIN, p.x, field.width - WALL_MARGIN),
            DiaUtils.limit(WALL_MARGIN, p.y, field.height - WALL_MARGIN));
    }

    /**
     * TMODE-11, Ogi's wave check: the {@link #WAVE_RERANK} lowest-risk candidates, and the
     * destination held if not reached, are each driven to for {@link #WAVE_TICKS} ticks, and
     * every shot in flight that crosses Hadur's box on the way counts the share of it aimed
     * there. A shot is a profile that sums to its aimed-at weight, not a certain bullet: its
     * virtual bullets' headings share {@code 1 - }{@link #WAVE_UNIFORM} of it, and the rest is
     * spread over its escape angle. The score is {@code risk / median(risk) + 3 x damage /
     * max(0.1, median(damage))}, each risk measured from the least of them (the posture term
     * can make risks negative), times {@link #SWITCH_GAIN} for the held destination.
     */
    Point2D.Double waveBest(List<Point2D.Double> candidates, View v) {
        return rerankBest(candidates, v, WAVE_RERANK, Wave.of(v.bullets), List.of(), false, TWO_LEG);
    }

    /**
     * TMODE-27, Ogi's dodge: the {@link TeamDodge#RERANK} lowest-risk candidates, and the
     * destination held if not reached, are each driven to through the shot profiles
     * {@code waves} for {@link #WAVE_TICKS} ticks and through the teammates' bullets for
     * {@link TeamRisk#PATH_TICKS}; scored as {@link #waveScores}, the held destination times
     * {@link #SWITCH_GAIN}.
     */
    Point2D.Double dodgeBest(List<Point2D.Double> candidates, View v, List<Wave> waves) {
        int rerank = TeamModes.FORCE_CLOSERERANK && closeWave(v.me, v.now, waves) ? TeamDodge.CLOSE_RERANK : TeamDodge.RERANK;
        return rerankBest(candidates, v, rerank, waves, v.pathBullets, TeamDodge.OWN_FIRE);
    }

    /** TMODE-52: whether a wave's front reaches {@code me} within {@link TeamDodge#CLOSE_TICKS} ticks. */
    static boolean closeWave(Point2D.Double me, long now, List<Wave> waves) {
        for (Wave w : waves) {
            double left = me.distance(w.source) - w.speed * (now - w.fireTime);
            if (left > 0 && left <= w.speed * TeamDodge.CLOSE_TICKS) return true;
        }
        return false;
    }

    /**
     * TMODE-11, TMODE-27: the {@code rerank} lowest-risk candidates, and the destination held if
     * not reached, each driven to through the {@code waves} for {@link #WAVE_TICKS} ticks and
     * through the teammates' {@code bullets} for {@link TeamRisk#PATH_TICKS}; scored as
     * {@link #waveScores}, the held destination times {@link #SWITCH_GAIN}. With
     * {@code ownFire} the teammates' bullets add {@link TeamRisk#PATH_K} times their damage to the
     * risk, as PATH scores them, instead of joining the waves' damage.
     */
    Point2D.Double rerankBest(List<Point2D.Double> candidates, View v, int rerank, List<Wave> waves,
                              List<VirtualBullet> mateBullets, boolean ownFire) {
        return rerankBest(candidates, v, rerank, waves, mateBullets, ownFire, false);
    }

    /** As above; {@code twoLeg} (MMOVE-34) is set only by the off-team melee surfer, never by a team's dodge. */
    Point2D.Double rerankBest(List<Point2D.Double> candidates, View v, int rerank, List<Wave> waves,
                              List<VirtualBullet> mateBullets, boolean ownFire, boolean twoLeg) {
        List<Point2D.Double> pool = new ArrayList<>(candidates);
        int ringCount = pool.size();
        if (BEHIND && v.others >= 3 && !onTeam(v.mates)) pool.addAll(behindPoints(v));
        if (WALL_POINTS && v.others >= 3 && !onTeam(v.mates)) pool.addAll(wallPoints(v));
        int behindCount = pool.size() - ringCount;
        boolean hold = destination != null && destination.distance(v.me) > REACHED;
        if (hold) pool.add(destination);
        double[] risk = risks(pool, v);
        Integer[] order = new Integer[pool.size()];
        for (int i = 0; i < pool.size(); i++) order[i] = i;
        java.util.Arrays.sort(order, (a, b) -> Double.compare(risk[a], risk[b]));
        List<Integer> picked = new ArrayList<>();
        if (LANE_POOL && LANE_PATH && v.others >= 3 && !onTeam(v.mates)) {
            for (int i = 0; i < order.length && picked.size() < rerank; i++) {
                double b = DiaUtils.absoluteBearing(v.me, pool.get(order[i]));
                boolean near = false;
                for (int k : picked) {
                    if (Math.abs(DiaUtils.normalizeAngle(b - DiaUtils.absoluteBearing(v.me, pool.get(k)), 0)) < POOL_SPREAD) {
                        near = true;
                        break;
                    }
                }
                if (!near) picked.add(order[i]);
            }
        }
        for (int i = 0; i < order.length && picked.size() < rerank; i++) {
            if (!picked.contains(order[i])) picked.add(order[i]);
        }
        for (int b = ringCount; b < ringCount + behindCount; b++) if (!picked.contains(b)) picked.add(b);
        if (hold && !picked.contains(pool.size() - 1)) picked.add(pool.size() - 1);
        boolean timed = LANE_TIMED && LANE_PATH && v.others >= 3 && !onTeam(v.mates) && (!LANE_FAR || farFrom(v)) && (!LANE_LIFT || !shotAtMe(v));
        int n = picked.size();
        boolean slow = v.slowCap > 0 && v.momentum && !timed && !twoLeg;
        double[] damage = new double[n * (timed || slow ? 2 : 1)];
        double[] r = new double[damage.length];
        Point2D.Double[] sideTo = new Point2D.Double[picked.size()];
        Point2D.Double[] seconds = new Point2D.Double[picked.size()];
        for (int k = 0; k < picked.size(); k++) {
            Point2D.Double p = pool.get(picked.get(k));
            r[k] = risk[picked.get(k)];
            // TMODE-79: on a team with the look-ahead on, the drive is priced against the waves of the next TEAM_WAVE_TICKS.
            int look = TeamModes.LOOK_AHEAD && onTeam(v.mates) ? TEAM_WAVE_TICKS : WAVE_TICKS;
            double[][] path = v.momentum ? drivePath(v, p, Math.max(look, TeamRisk.PATH_TICKS)) : null;
            damage[k] = path != null ? waveDamage(path, v.now, waves, look) : waveDamage(v.me, p, v.now, waves, look);
            if (twoLeg && path == null && !waves.isEmpty()) {
                double[] second = new double[1];
                damage[k] = twoLegDamage(v, p, r[k], waves, second);
                seconds[k] = lastSecond;
                if (TWO_LEG_PRICE && !Double.isNaN(second[0])) r[k] = 0.5 * (r[k] + second[0]);
            }
            if (LANE_PATH && v.others >= 3 && !onTeam(v.mates)) {
                if (timed) {
                    int h = picked.size() + k;
                    r[h] = r[k];
                    if (LANE_SIDE) {
                        double a = DiaUtils.absoluteBearing(v.me, p);
                        Point2D.Double left = clip(DiaUtils.project(v.me, a - Math.PI / 2, SIDE_STEP));
                        Point2D.Double right = clip(DiaUtils.project(v.me, a + Math.PI / 2, SIDE_STEP));
                        double dl = lanePathDamage(v, p, TIMED_HOLD, left), dr = lanePathDamage(v, p, TIMED_HOLD, right);
                        sideTo[k] = dl <= dr ? left : right;
                        damage[h] = damage[k] + Math.min(dl, dr);
                    } else {
                        damage[h] = damage[k] + lanePathDamage(v, p, TIMED_HOLD, null);
                    }
                    if (LANE_HOLDK) damage[h] += holdAimed(v);
                }
                damage[k] += lanePathDamage(v, p, 0, null);
            }
            if (mateBullets.isEmpty()) continue;
            if (timed) damage[picked.size() + k] += pathDamage(v.me, p, v.now, mateBullets);
            double own = path != null ? TeamRisk.pathDamage(path, v.now, mateBullets) : pathDamage(v.me, p, v.now, mateBullets);
            if (ownFire) r[k] += PATH_K * own;
            else damage[k] += own;
        }
        if (slow) {
            // TMODE-83: each candidate again, driven at the slow cap, its wave damage priced at SLOW_DAMAGE.
            int look = TeamModes.LOOK_AHEAD && onTeam(v.mates) ? TEAM_WAVE_TICKS : WAVE_TICKS;
            for (int k = 0; k < n; k++) {
                Point2D.Double p = pool.get(picked.get(k));
                double[][] path = drivePath(v, p, Math.max(look, TeamRisk.PATH_TICKS), v.slowCap);
                r[n + k] = risk[picked.get(k)];
                damage[n + k] = TeamModes.SLOW_DAMAGE * waveDamage(path, v.now, waves, look);
                if (!mateBullets.isEmpty()) {
                    double own = TeamRisk.pathDamage(path, v.now, mateBullets);
                    if (ownFire) r[n + k] += PATH_K * own;
                    else damage[n + k] += own;
                }
            }
        }
        double[] score = LANE_POOL_K && LANE_POOL && LANE_PATH && v.others >= 3 && !onTeam(v.mates)
            ? waveScores(r, damage, POOL_DAMAGE_K) : waveScores(r, damage, v.damageK > 0 ? v.damageK : WAVE_DAMAGE_K);
        if (logDecisions && v.momentum && !timed && !twoLeg && !waves.isEmpty()) {
            logDecision(v, pool, picked, risk, r, damage, score, waves, hold);
        }
        Point2D.Double best = null;
        Point2D.Double bestSecond = null;
        double bestScore = Double.POSITIVE_INFINITY;
        if (timed) {
            double least = Double.POSITIVE_INFINITY;
            for (int k = 0; k < picked.size(); k++) {
                least = Math.min(least, hold && picked.get(k) == pool.size() - 1 ? score[k] * SWITCH_GAIN : score[k]);
            }
            for (int k = 0; k < picked.size(); k++) {
                if (score[picked.size() + k] < least) {
                    if (twoLeg && TWO_LEG_DRIVE) {
                        firstLeg = null;
                        secondLeg = null;
                    }
                    return LANE_SIDE && sideTo[k] != null ? sideTo[k] : v.me;
                }
            }
        }
        for (int k = 0; k < (slow ? 2 * n : n); k++) {
            int c = k % n;
            double sc = score[k];
            if (hold && picked.get(c) == pool.size() - 1) sc *= SWITCH_GAIN;
            if (sc < bestScore) {
                bestScore = sc;
                best = pool.get(picked.get(c));
                bestSecond = seconds[c];
                chosenCap = k >= n ? v.slowCap : 0;
            }
        }
        if (twoLeg && TWO_LEG_DRIVE) {
            firstLeg = bestSecond == null ? null : best;
            secondLeg = bestSecond;
        }
        return best;
    }

    /** TMODE-84: the decision records since the last drain (only filled while {@link #logDecisions} is on). */
    private final List<String> decisions = new ArrayList<>();
    /** TMODE-84: whether the decision records are written; {@link TeamModes#LOG_PROFILES}, or set by a test. */
    boolean logDecisions = TeamModes.LOG_PROFILES;

    /** TMODE-84: the decision records of the ticks since the last drain. */
    public List<String> drainDecisions() {
        if (decisions.isEmpty()) return java.util.Collections.emptyList();
        List<String> out = new ArrayList<>(decisions);
        decisions.clear();
        return out;
    }

    private static boolean held(boolean hold, List<Integer> picked, List<Point2D.Double> pool, int k) {
        return hold && picked.get(k) == pool.size() - 1;
    }

    /**
     * TMODE-84, read only: a record for a tick on which the waves price the member's own place, saying why the pick stayed
     * in or left a priced lane: {@code DD,now,meX,meY,pool,picked,stay,chosenDamage,chosenRisk,chosenScore,hold,
     * poolMin,poolClear,pickedClear,bestClearScore,bestClearRisk,bestClearDamage}. A candidate is clear when its wave
     * damage is a tenth of staying's or less.
     */
    private void logDecision(View v, List<Point2D.Double> pool, List<Integer> picked, double[] risk, double[] r,
                             double[] damage, double[] score, List<Wave> waves, boolean hold) {
        int look = TeamModes.LOOK_AHEAD && onTeam(v.mates) ? TEAM_WAVE_TICKS : WAVE_TICKS;
        double[][] stayPath = new double[look][];
        for (int t = 0; t < look; t++) stayPath[t] = new double[] {v.me.x, v.me.y};
        double stay = waveDamage(stayPath, v.now, waves, look);
        if (stay < 0.05) return;
        double clear = 0.1 * stay;
        int n = picked.size();
        int chosen = 0;
        // the pick as rerankBest makes it: the held destination's score takes SWITCH_GAIN, the first least wins ties
        double chosenScore = held(hold, picked, pool, 0) ? score[0] * SWITCH_GAIN : score[0];
        for (int k = 1; k < n; k++) {
            double sc = held(hold, picked, pool, k) ? score[k] * SWITCH_GAIN : score[k];
            if (sc < chosenScore) {
                chosenScore = sc;
                chosen = k;
            }
        }
        int poolClear = 0;
        double poolMin = Double.POSITIVE_INFINITY;
        for (int i = 0; i < pool.size(); i++) {
            double dm = waveDamage(drivePath(v, pool.get(i), look), v.now, waves, look);
            poolMin = Math.min(poolMin, dm);
            if (dm <= clear) poolClear++;
        }
        int pickedClear = 0;
        int bestClear = -1;
        for (int k = 0; k < n; k++) {
            if (damage[k] <= clear) {
                pickedClear++;
                if (bestClear < 0 || score[k] < score[bestClear]) bestClear = k;
            }
        }
        decisions.add(String.format(java.util.Locale.ROOT, "DD,%d,%d,%d,%d,%d,%.3f,%.3f,%.3f,%.3f,%d,%.3f,%d,%d,%.3f,%.3f,%.3f",
            v.now, Math.round(v.me.x), Math.round(v.me.y), pool.size(), n, stay, damage[chosen], r[chosen], score[chosen],
            hold && picked.get(chosen) == pool.size() - 1 ? 1 : 0, poolMin, poolClear, pickedClear,
            bestClear < 0 ? -1 : score[bestClear], bestClear < 0 ? -1 : r[bestClear], bestClear < 0 ? -1 : damage[bestClear]));
    }

    /**
     * TMODE-11: each destination's score from its risk and wave damage. The posture term may
     * make a risk negative, so each risk is measured from the least of them, which keeps the
     * order and gives the median a positive scale.
     */
    static double[] waveScores(double[] risk, double[] damage) {
        return waveScores(risk, damage, WAVE_DAMAGE_K);
    }

    static double[] waveScores(double[] risk, double[] damage, double damageK) {
        double least = Double.POSITIVE_INFINITY;
        for (double x : risk) least = Math.min(least, x);
        double[] shifted = new double[risk.length];
        for (int k = 0; k < risk.length; k++) shifted[k] = risk[k] - least;
        double riskMedian = Math.max(1e-9, median(shifted));
        double damageMedian = Math.max(WAVE_MEDIAN_FLOOR, median(damage));
        double[] out = new double[risk.length];
        for (int k = 0; k < risk.length; k++) {
            out[k] = shifted[k] / riskMedian + damageK * damage[k] / damageMedian;
        }
        return out;
    }

    static double median(double[] xs) {
        double[] s = xs.clone();
        java.util.Arrays.sort(s);
        int n = s.length;
        if (n == 0) return 0;
        return n % 2 == 1 ? s[n / 2] : (s[n / 2 - 1] + s[n / 2]) / 2;
    }

    /**
     * TMODE-11: the damage the {@code waves} are expected to do Hadur driving from {@code me}
     * straight to {@code to} (accelerating 1 px a tick to 8, stopping there) for
     * {@link #WAVE_TICKS} ticks. Each wave counts once, on the tick its front crosses the box.
     */
    static double waveDamage(Point2D.Double me, Point2D.Double to, long now, List<Wave> waves) {
        return waveDamage(me, to, now, waves, WAVE_TICKS);
    }

    /** TMODE-79: as above, over {@code ticks} ticks. */
    static double waveDamage(Point2D.Double me, Point2D.Double to, long now, List<Wave> waves, int ticks) {
        if (waves.isEmpty()) return 0;
        boolean[] done = new boolean[waves.size()];
        double total = 0;
        double x = me.x, y = me.y, speed = 0;
        for (int t = 1; t <= ticks; t++) {
            double left = Math.hypot(to.x - x, to.y - y);
            if (left > 0.5) {
                speed = Math.min(MAX_SPEED, Math.min(speed + 1, left));
                x += (to.x - x) / left * speed;
                y += (to.y - y) / left * speed;
            }
            total += waveHits(x, y, now + t, waves, done);
        }
        return total;
    }

    /**
     * MMOVE-34: the least damage the {@code waves} do Hadur driving from {@code v.me} to {@code p}
     * and on, to stopping at {@code p} or to a point {@link #TWO_LEG_STEP} px from it, for
     * {@link #TWO_LEG_TICKS} ticks. A second-leg point is allowed only if its risk is within
     * {@link #TWO_LEG_SLACK} of {@code pRisk}'s size above it.
     */
    double twoLegDamage(View v, Point2D.Double p, double pRisk, List<Wave> waves) {
        return twoLegDamage(v, p, pRisk, waves, new double[1]);
    }

    /** As above; {@code qRisk[0]} gets the chosen second-leg point's risk, NaN where stopping at {@code p} was least. */
    double twoLegDamage(View v, Point2D.Double p, double pRisk, List<Wave> waves, double[] qRisk) {
        qRisk[0] = Double.NaN;
        lastSecond = null;
        double best = legsDamage(v.me, p, null, v.now, waves);
        double limit = pRisk + TWO_LEG_SLACK * (Math.abs(pRisk) + 1e-9);
        for (int a = 0; a < 8; a++) {
            double ang = a * Math.PI / 4;
            double qx = Math.min(field.width - TWO_LEG_MARGIN, Math.max(TWO_LEG_MARGIN, p.x + TWO_LEG_STEP * Math.sin(ang)));
            double qy = Math.min(field.height - TWO_LEG_MARGIN, Math.max(TWO_LEG_MARGIN, p.y + TWO_LEG_STEP * Math.cos(ang)));
            Point2D.Double q = new Point2D.Double(qx, qy);
            double rq = q.distance(p) < 40 ? Double.NaN : risk(q, v);
            if (Double.isNaN(rq) || rq > limit) continue;
            double d = legsDamage(v.me, p, q, v.now, waves);
            if (d < best) {
                best = d;
                qRisk[0] = rq;
                lastSecond = q;
            }
        }
        return best;
    }

    /** MMOVE-34: the waves' damage driving {@code me} to {@code a} and then {@code b} (if not null), {@link #TWO_LEG_TICKS} ticks, speed carried over the corner. */
    static double legsDamage(Point2D.Double me, Point2D.Double a, Point2D.Double b, long now, List<Wave> waves) {
        boolean[] done = new boolean[waves.size()];
        double total = 0;
        double x = me.x, y = me.y, speed = 0;
        Point2D.Double to = a;
        for (int t = 1; t <= TWO_LEG_TICKS; t++) {
            double left = Math.hypot(to.x - x, to.y - y);
            if (left <= 0.5 && to == a && b != null) {
                to = b;
                left = Math.hypot(to.x - x, to.y - y);
            }
            if (left > 0.5) {
                speed = Math.min(MAX_SPEED, Math.min(speed + 1, left));
                x += (to.x - x) / left * speed;
                y += (to.y - y) / left * speed;
            }
            total += waveHits(x, y, now + t, waves, done);
        }
        return total;
    }

    /** TMODE-49: as {@link #waveDamage(Point2D.Double, Point2D.Double, long, List)} along a simulated {@code path} ({@link Momentum#drive}), up to {@link #WAVE_TICKS} ticks. */
    static double waveDamage(double[][] path, long now, List<Wave> waves) {
        return waveDamage(path, now, waves, WAVE_TICKS);
    }

    /** TMODE-79: the ticks a team member's drive is checked against the waves while {@link TeamModes#LOOK_AHEAD} is on. */
    static final int TEAM_WAVE_TICKS = 60;

    /** TMODE-79: as above, up to {@code ticks} ticks of the {@code path}; a path that has reached its end holds there. */
    static double waveDamage(double[][] path, long now, List<Wave> waves, int ticks) {
        if (waves.isEmpty()) return 0;
        boolean[] done = new boolean[waves.size()];
        double total = 0;
        for (int t = 1; t <= Math.min(ticks, path.length); t++) {
            total += waveHits(path[t - 1][0], path[t - 1][1], now + t, waves, done);
        }
        return total;
    }

    /** The mass of the {@code waves} not yet {@code done} whose front crosses Hadur's box at ({@code x}, {@code y}) on {@code tick}; marks them done. */
    private static double waveHits(double x, double y, long tick, List<Wave> waves, boolean[] done) {
        double total = 0;
        for (int i = 0; i < waves.size(); i++) {
            if (done[i]) continue;
            Wave w = waves.get(i);
            double d = Math.hypot(x - w.source.x, y - w.source.y);
            double front = w.speed * (tick - w.fireTime);
            if (front < d - WAVE_HALF) continue;
            done[i] = true;
            if (front - w.speed > d + WAVE_HALF) continue;
            double bearing = Math.atan2(x - w.source.x, y - w.source.y);
            double half = Math.atan(WAVE_HALF / Math.max(d, WAVE_HALF));
            total += w.mass(bearing, half);
        }
        return total;
    }

    /** TMODE-11: one shot in flight as a profile over its headings. */
    static final class Wave {
        final Point2D.Double source;
        final String shooter;
        final long fireTime;
        final double speed;
        final double damage;
        /** The aimed-at weight: the most the wave can do, as a share of one bullet. */
        final double aimed;
        final double[] headings;
        final double[] shares;
        final double centre;
        final double escape;
        /** TMODE-76: priced with the wider kernel, the uniform part thickest at {@link #centre}. */
        final boolean calibrated;

        Wave(EnemyShot shot, List<VirtualBullet> bullets) {
            calibrated = false;
            source = shot.source;
            shooter = shot.shooter;
            fireTime = shot.fireTime;
            speed = shot.speed();
            damage = 4 * shot.power + Math.max(0, 2 * (shot.power - 1));
            double sum = 0, max = 0;
            boolean learned = false;
            for (VirtualBullet b : bullets) {
                sum += b.weight;
                max = Math.max(max, b.weight);
                learned |= b.aim == VirtualBullet.Aim.LEARNED;
            }
            aimed = Math.min(1.0, learned ? sum : max);
            headings = new double[bullets.size()];
            shares = new double[bullets.size()];
            double c = Double.NaN;
            for (int i = 0; i < bullets.size(); i++) {
                VirtualBullet b = bullets.get(i);
                headings[i] = b.heading;
                shares[i] = sum > 0 ? b.weight / sum : 1.0 / bullets.size();
                if (b.aim == VirtualBullet.Aim.HEAD_ON || Double.isNaN(c)) c = b.heading;
            }
            centre = c;
            escape = Math.asin(Math.min(1.0, MAX_SPEED / speed));
        }

        /**
         * TMODE-27: a shot's profile given outright: {@code headings} with their {@code shares}
         * (summing to 1), {@code aimed} the share of the shot meant for Hadur, and the uniform
         * part centred on {@code centre}, the head-on heading.
         */
        Wave(EnemyShot shot, double aimed, double[] headings, double[] shares, double centre) {
            this(shot, aimed, headings, shares, centre, false);
        }

        /** TMODE-76: as above, {@code calibrated} choosing how {@link #mass} spreads the profile. */
        Wave(EnemyShot shot, double aimed, double[] headings, double[] shares, double centre, boolean calibrated) {
            this.calibrated = calibrated;
            source = shot.source;
            shooter = shot.shooter;
            fireTime = shot.fireTime;
            speed = shot.speed();
            damage = 4 * shot.power + Math.max(0, 2 * (shot.power - 1));
            this.aimed = Math.min(1.0, aimed);
            this.headings = headings.clone();
            this.shares = shares.clone();
            this.centre = centre;
            escape = Math.asin(Math.min(1.0, MAX_SPEED / speed));
        }

        /** The waves of {@code bullets}, one for each shot, in the order first seen. */
        static List<Wave> of(List<VirtualBullet> bullets) {
            IdentityHashMap<EnemyShot, List<VirtualBullet>> by = new IdentityHashMap<>();
            List<EnemyShot> order = new ArrayList<>();
            for (VirtualBullet b : bullets) {
                List<VirtualBullet> l = by.get(b.shot);
                if (l == null) {
                    l = new ArrayList<>();
                    by.put(b.shot, l);
                    order.add(b.shot);
                }
                l.add(b);
            }
            List<Wave> out = new ArrayList<>(order.size());
            for (EnemyShot s : order) out.add(new Wave(s, by.get(s)));
            return out;
        }

        /** The expected damage to a box at {@code bearing} from the source, {@code half} radians each side. */
        double mass(double bearing, double half) {
            double m = 0;
            double sigma = Math.max(1e-3, calibrated ? half : half / 2);
            for (int i = 0; i < headings.length; i++) {
                double off = Angles.normalRelativeAngle(bearing - headings[i]);
                m += shares[i] * (phi((off + half) / sigma) - phi((off - half) / sigma));
            }
            m *= 1 - WAVE_UNIFORM;
            double off = Math.abs(Angles.normalRelativeAngle(bearing - centre));
            if (calibrated) {
                double sd = CALIB_SPREAD * escape;
                return aimed * (m + WAVE_UNIFORM * (phi((off + half) / sd) - phi((off - half) / sd))) * damage;
            }
            double lo = Math.max(off - half, -escape), hi = Math.min(off + half, escape);
            if (hi > lo) m += WAVE_UNIFORM * (hi - lo) / (2 * escape);
            return aimed * m * damage;
        }
    }

    /** The standard normal distribution function (Abramowitz and Stegun 7.1.26). */
    static double phi(double z) {
        double x = Math.abs(z) / Math.sqrt(2);
        double t = 1 / (1 + 0.3275911 * x);
        double erf = 1 - ((((1.061405429 * t - 1.453152027) * t + 1.421413741) * t - 0.284496736) * t
            + 0.254829592) * t * Math.exp(-x * x);
        return z >= 0 ? 0.5 * (1 + erf) : 0.5 * (1 - erf);
    }

    /**
     * TIME-18: the {@link #risk} of each point. Where the ring cap folds two rings of the same
     * stagger onto each other the later point is the earlier one, so it takes its risk.
     */
    double[] risks(List<Point2D.Double> points, View v) {
        double[] out = new double[points.size()];
        for (int i = 0; i < out.length; i++) {
            Point2D.Double p = points.get(i);
            Point2D.Double q = i < 2 * ANGLES ? null : points.get(i - 2 * ANGLES);
            out[i] = q != null && p.x == q.x && p.y == q.y ? out[i - 2 * ANGLES] : risk(p, v);
        }
        return out;
    }

    /** The whole risk of {@code p}. */
    public double risk(Point2D.Double p, View v) {
        double r = 0;
        for (int i = 0; i < v.enemies.size(); i++) {
            EnemyInfo e = v.enemies.get(i);
            double w = 1.0;
            if (v.plan.fight != null && (e == v.plan.fight[0] || e == v.plan.fight[1])) {
                w = FIGHT_WEIGHT;
            }
            r += w * enemyRisk(p, v, i);
        }
        if (WALL_GATE && v.others >= 3 && !onTeam(v.mates)) r *= wallGateFactor(p, v);
        // TMODE-13: a pull that leaves the bullets alone adds them after it scales the rest.
        boolean apart = v.pull != null && !v.pull.scalesBullets;
        double shots = 0;
        if (apart) {
            shots = v.shotRisk(p);
            if (!v.mateBullets.isEmpty()) shots += v.mateShotRisk(p);
        } else {
            r += v.shotRisk(p);
            if (!v.mateBullets.isEmpty()) r += v.mateShotRisk(p);
        }
        r += centreRisk(p) + wallRisk(p) + cornerRisk(p) + pastRisk(p) + noise(p);
        if (FIRE_LANES && v.others >= 3 && !onTeam(v.mates)) r += laneRisk(p, v);
        if (KEEP_APART && v.others >= 3 && v.others <= 4 && !onTeam(v.mates)) r += keepApartRisk(p, v);
        if (lineUpApplies(LINE_UP, v.others, onTeam(v.mates))) r += lineUpRisk(p, v);
        if (v.now < OPENING_TICKS && openingSpot != null) {
            r += OPENING_K * p.distance(openingSpot) / 500.0;
        }
        if (!v.mates.isEmpty()) r += TeamRisk.teammateRisk(p, v);
        // TMODE-3, TMODE-4: the pull scales every term but the posture's, which may be negative.
        if (v.pull != null) r *= v.pull.factor(v.me, p);
        if (apart) r += shots;
        // TMODE-45: after the pull, so FINISH and GANG cannot scale the chaser's term away.
        if (v.chaser != null) r += quartersRisk(p, v.chaser);
        return r + postureRisk(p, v.enemies, v.plan);
    }

    /**
     * TMODE-45: the nearest armed enemy scanned within {@link #CAP_MAX_AGE} ticks that is inside
     * {@link #QUARTERS_RANGE} of {@code me} and driving toward it, or null. An enemy with no
     * energy cannot fire, and one standing still or backing off is not closing.
     */
    static EnemyInfo chaser(Point2D.Double me, List<EnemyInfo> enemies, long now) {
        EnemyInfo best = null;
        double bestD = QUARTERS_RANGE;
        for (EnemyInfo e : enemies) {
            if (e.energy <= 0 || e.age(now) >= CAP_MAX_AGE) continue;
            double d = e.location.distance(me);
            if (d >= bestD) continue;
            double closing = e.velocity * Math.cos(e.heading - DiaUtils.absoluteBearing(e.location, me));
            if (closing <= 0) continue;
            best = e;
            bestD = d;
        }
        return best;
    }

    /** TMODE-45: what {@code p} pays for ending inside {@link #QUARTERS_KEEP} of the chaser. */
    static double quartersRisk(Point2D.Double p, EnemyInfo chaser) {
        double d = p.distance(chaser.location);
        return d >= QUARTERS_KEEP ? 0 : QUARTERS_K * (1 - d / QUARTERS_KEEP);
    }

    private static List<EnemyInfo> without(List<EnemyInfo> enemies, EnemyInfo one) {
        List<EnemyInfo> out = new ArrayList<>(enemies.size());
        for (EnemyInfo e : enemies) {
            if (e != one) out.add(e);
        }
        return out;
    }

    /** TMODE-45: whether the last decision had a chaser; the drive then keeps full speed through a turn. */
    public boolean quartered() {
        return quartered;
    }

    /** MMOVE-31: what {@code p} pays for standing in the other opponents' fire lanes. */
    /** MMOVE-32: whether the line-up term is scored: the switch on, two opponents alive, off a team. */
    static boolean lineUpApplies(boolean on, int others, boolean team) {
        return on && others == 2 && !team;
    }

    /** MMOVE-32: the angle the two live opponents make at {@code p}, as a share of a half turn, times the weight. */
    double lineUpRisk(Point2D.Double p, View v) {
        EnemyInfo a = null, b = null;
        for (int i = 0; i < v.enemies.size(); i++) {
            EnemyInfo e = v.enemies.get(i);
            if (a == null) a = e; else if (b == null) b = e; else return 0;
        }
        if (a == null || b == null || p.distance(a.location) < 1 || p.distance(b.location) < 1) return 0;
        double gap = Math.abs(DiaUtils.normalizeAngle(DiaUtils.absoluteBearing(p, a.location)
            - DiaUtils.absoluteBearing(p, b.location), 0));
        return LINEUP_K * gap / Math.PI * Math.min(a.freshness(v.now), b.freshness(v.now));
    }

    /**
     * MMOVE-38: the expected damage of lane shots met driving from {@code v.me} straight to
     * {@code to} (1 px a tick up to 8) for {@link #WAVE_TICKS} ticks: per lane, the share of the
     * {@link #LANE_PATH_FIRES} fire ticks whose bullet is inside Hadur's box on some tick, times the
     * lane's weight and {@link #LANE_PATH_DAMAGE}.
     */
    boolean shotAtMe(View v) {
        for (VirtualBullet b : v.bullets) {
            if (v.now - b.shot.fireTime > LIFT_AGE) continue;
            double d = b.shot.source.distance(v.me);
            double off = Math.abs(DiaUtils.normalizeAngle(b.heading - DiaUtils.absoluteBearing(b.shot.source, v.me), 0));
            boolean nearest = true;
            for (EnemyInfo e : v.enemies) {
                if (!e.name.equals(b.shot.shooter) && e.location.distance(b.shot.source) < d) {
                    nearest = false;
                    break;
                }
            }
            if (nearest || off < LIFT_ARC) return true;
        }
        return false;
    }

    double holdAimed(View v) {
        double shots = TIMED_HOLD / (10 + 2 * LANE_POWER);
        double total = 0;
        for (EnemyInfo e : v.enemies) {
            double d = e.location.distance(v.me);
            boolean nearest = true;
            for (EnemyInfo o : v.enemies) {
                if (o != e && o.location.distance(e.location) < d) {
                    nearest = false;
                    break;
                }
            }
            if (nearest) total += e.freshness(v.now);
        }
        return LANE_PATH_DAMAGE * total * shots * HOLD_NEAR * HOLD_HIT;
    }

    boolean farFrom(View v) {
        for (EnemyInfo e : v.enemies) {
            if (e.location.distance(v.me) < FAR_HOLD) return false;
        }
        return true;
    }

    double lanePathDamage(View v, Point2D.Double to) {
        return lanePathDamage(v, to, 0, null);
    }

    double lanePathDamage(View v, Point2D.Double to, int delay, Point2D.Double via) {
        if (v.laneBearing == null) lanes(v);
        double[] px = new double[WAVE_TICKS + 1], py = new double[WAVE_TICKS + 1];
        double x = v.me.x, y = v.me.y, speed = 0;
        px[0] = x;
        py[0] = y;
        for (int t = 1; t <= WAVE_TICKS; t++) {
            Point2D.Double aim = t <= delay ? via : to;
            double left = aim == null ? 0 : Math.hypot(aim.x - x, aim.y - y);
            if (left > 0.5) {
                speed = Math.min(MAX_SPEED, Math.min(speed + 1, left));
                x += (aim.x - x) / left * speed;
                y += (aim.y - y) / left * speed;
            }
            px[t] = x;
            py[t] = y;
        }
        double bulletSpeed = 20 - 3 * LANE_POWER;
        double total = 0;
        int[] ready = new int[v.enemies.size()], cool = new int[v.enemies.size()];
        for (int s = 0; s < v.enemies.size(); s++) {
            cool[s] = (int) Math.round(10 + 2 * LANE_POWER);
            if (!LANE_PATH_READY) continue;
            VirtualBullet last = null;
            for (VirtualBullet b : v.bullets) {
                if (b.shot.shooter.equals(v.enemies.get(s).name) && (last == null || b.shot.fireTime > last.shot.fireTime)) last = b;
            }
            if (last != null) {
                cool[s] = (int) Math.round(10 + 2 * last.shot.power);
                ready[s] = (int) Math.max(0, last.shot.fireTime + cool[s] - v.now);
            }
        }
        for (int s = 0; s < v.enemies.size(); s++) {
            double[] bearing = v.laneBearing[s];
            if (bearing == null) continue;
            EnemyInfo shooter = v.enemies.get(s);
            double fresh = shooter.freshness(v.now);
            for (int j = 0; j < bearing.length; j++) {
                double w = v.laneWeight[s][j];
                if (w <= 0) continue;
                double sx = Math.sin(bearing[j]), sy = Math.cos(bearing[j]);
                int hits = 0;
                for (int f = 0; f < LANE_PATH_FIRES || LANE_PATH_READY; f++) {
                    int fire = f * LANE_PATH_STEP;
                    if (LANE_PATH_READY) {
                        int cycle = f / (READY_SLACK / READY_STEP);
                        fire = ready[s] + f % (READY_SLACK / READY_STEP) * READY_STEP + cycle * cool[s];
                        if (fire >= WAVE_TICKS || cycle > 2) break;
                    }
                    for (int t = fire + 1; t <= WAVE_TICKS; t++) {
                        double run = bulletSpeed * (t - fire);
                        double dx = px[t] - (shooter.location.x + sx * run);
                        double dy = py[t] - (shooter.location.y + sy * run);
                        if (Math.abs(dx) < WAVE_HALF + bulletSpeed / 2 && Math.abs(dy) < WAVE_HALF + bulletSpeed / 2
                            && dx * dx + dy * dy < (WAVE_HALF + bulletSpeed / 2) * (WAVE_HALF + bulletSpeed / 2)) {
                            hits++;
                            break;
                        }
                    }
                }
                if (LANE_PATH_READY) total += fresh * w * hits / (double) (READY_SLACK / READY_STEP);
                else total += fresh * w * hits / LANE_PATH_FIRES;
            }
        }
        return LANE_PATH_DAMAGE * total;
    }

    double laneRisk(Point2D.Double p, View v) {
        if (v.laneBearing == null) lanes(v);
        double mea = Math.asin(MAX_SPEED / (20 - 3 * LANE_POWER));
        double r = 0;
        for (int s = 0; s < v.enemies.size(); s++) {
            double[] bearing = v.laneBearing[s];
            if (bearing == null) continue;
            EnemyInfo shooter = v.enemies.get(s);
            double d = p.distance(shooter.location);
            if (d < 1) continue;
            double half = Math.atan(LANE_HALF_WIDTH / d);
            double b = DiaUtils.absoluteBearing(shooter.location, p);
            double cover = Math.min(1.0, half / mea);
            double sum = 0;
            for (int t = 0; t < bearing.length; t++) {
                if (Math.abs(DiaUtils.normalizeAngle(b - bearing[t], 0)) < mea + half) sum += v.laneWeight[s][t];
            }
            r += shooter.freshness(v.now) * cover * sum;
        }
        return LANE_K * r;
    }

    /**
     * MMOVE-31: each armed opponent's lanes to every other opponent, weighted by
     * {@code 1/(1+k)^2} of that target's nearness rank k from the shooter, Hadur at {@code v.me}
     * counted among the targets, so the weights over the others leave Hadur's share out; each
     * lane is then discounted by its target's scan freshness.
     */
    static void lanes(View v) {
        int n = v.enemies.size();
        v.laneBearing = new double[n][];
        v.laneWeight = new double[n][];
        for (int s = 0; s < n; s++) {
            EnemyInfo shooter = v.enemies.get(s);
            if (shooter.energy <= 0 || n < 2) continue;
            double[] dist = new double[n];
            for (int t = 0; t < n; t++) dist[t] = t == s ? Double.NaN : shooter.location.distance(v.enemies.get(t).location);
            double toMe = shooter.location.distance(v.me);
            double[] w = new double[n - 1];
            double[] bearing = new double[n - 1];
            double total = 1.0 / Math.pow(1 + rank(toMe, dist, toMe, s), 2);
            int j = 0;
            for (int t = 0; t < n; t++) {
                if (t == s) continue;
                w[j] = 1.0 / Math.pow(1 + rank(dist[t], dist, toMe, s), 2);
                bearing[j] = DiaUtils.absoluteBearing(shooter.location, v.enemies.get(t).location);
                total += w[j];
                j++;
            }
            // A target's lane is only as good as its last scan: discount it by the target's freshness,
            // after the normalising, so a stale target's share goes to no other lane.
            j = 0;
            for (int t = 0; t < n; t++) {
                if (t == s) continue;
                w[j] = w[j] / total * v.enemies.get(t).freshness(v.now);
                j++;
            }
            v.laneBearing[s] = bearing;
            v.laneWeight[s] = w;
        }
    }

    /** MMOVE-31: how many of the shooter {@code s}'s other targets (Hadur at {@code toMe} among them) are nearer than {@code d}. */
    private static int rank(double d, double[] dist, double toMe, int s) {
        int k = toMe < d ? 1 : 0;
        for (int t = 0; t < dist.length; t++) {
            if (t != s && dist[t] < d) k++;
        }
        return k;
    }

    /** Opponent {@code i}'s term: energy over distance squared, with the closest-robot factor (MMOVE-2). */
    double enemyRisk(Point2D.Double p, View v, int i) {
        EnemyInfo e = v.enemies.get(i);
        double d = Math.max(1.0, p.distance(e.location));
        double energy = Math.min(Math.max(e.energy, 1.0) / Math.max(v.energy, 1.0), ENERGY_RATIO_CAP);
        double r = UNIT * e.freshness(v.now) * energy / (d * d);
        r *= v.concord ? concordFactor(p, e, v, i) : closestFactor(p, e, v.nearestOther[i], v.now, v.others, onTeam(v.mates));
        // MMOVE-22: the guns that have hurt Hadur this battle weigh more, the harmless ones less.
        if (damageMemory && !onTeam(v.mates)) r *= damageWeight.getOrDefault(e.name, 1.0);
        if (p.distance(v.me) > 1) {
            double lateral = v.others == 2 ? ENDGAME_LATERAL : LATERAL;
            double a = DiaUtils.absoluteBearing(p, e.location) - DiaUtils.absoluteBearing(v.me, p);
            r *= 1.0 + lateral * Math.abs(Math.cos(a));
        }
        return r;
    }

    /**
     * 2 where Hadur at {@code p} would be {@code e}'s closest robot, 4 in the opening, and
     * half again if {@code e} hit Hadur lately (MMOVE-2).
     */
    double closestFactor(Point2D.Double p, EnemyInfo e, double nearestOther, long now) {
        return closestFactor(p, e, nearestOther, now, 0, false);
    }

    /** As above with {@code others} opponents left; MEND-3 may raise the factor off a team. */
    double closestFactor(Point2D.Double p, EnemyInfo e, double nearestOther, long now, int others, boolean onTeam) {
        return closestFactor(p, e, nearestOther, now, others, onTeam, TARGET_WEIGHT);
    }

    /** As above; {@code target} is MMOVE-33's switch, passed for tests. */
    double closestFactor(Point2D.Double p, EnemyInfo e, double nearestOther, long now, int others, boolean onTeam,
                         boolean target) {
        double c = 1.0;
        double d = p.distance(e.location);
        if (target && !onTeam) {
            c = MeleeEndgame.closestFactor(CLOSEST_FACTOR, others, onTeam, MeleeEndgame.THREE_FAR)
                * targetWeight(nearestOther, d);
            if (d < nearestOther && now < OPENING_TICKS) c *= 2;
        } else if (d < nearestOther) {
            c = MeleeEndgame.closestFactor(CLOSEST_FACTOR, others, onTeam,
                MeleeEndgame.THREE_FAR);
            if (now < OPENING_TICKS) c *= 2;
        }
        if (e.lastHitHadur >= 0 && now - e.lastHitHadur <= RECENT_HIT_TICKS) c *= RECENT_HIT_FACTOR;
        return c;
    }

    /**
     * The virtual bullets' danger at {@code p}: a bullet that passes within {@link #HIT_RADIUS}
     * of it within {@link #HIT_WINDOW} ticks of Hadur arriving, widened by the uncertainty of
     * the shot's fire tick, is a hit. The route there is deliberately not scored: virtual
     * bullets are guesses (two per shot), and counting every guessed path Hadur would cross
     * hems it in. Scoring the route, sampled or in closed form, cost 3 to 5 APS on the
     * reference field with no rise in skipped turns (docs/bench/m4-gates.md); the destination
     * is re-scored every tick as Hadur moves. Each bullet counts once, at its
     * nearest point, weighted by its damage; nearer misses count for less (MMOVE-3).
     */
    /**
     * The bullets that can come near any candidate: every candidate and every point on the way
     * to it is within {@link #RING_MAX} of Hadur, so a bullet that stays further than that
     * plus three hit radii from Hadur until the furthest candidate is reached adds nothing
     * worth the time it takes to score (TIME-1).
     */
    static List<VirtualBullet> relevant(List<VirtualBullet> bullets, Point2D.Double me, long now) {
        List<VirtualBullet> out = new ArrayList<>(bullets.size());
        double horizon = now + RING_MAX / TRAVEL_SPEED + HIT_WINDOW;
        for (VirtualBullet b : bullets) {
            double to = horizon + b.shot.window;
            if (b.closestApproach(me, now, to) <= RING_MAX + 3 * HIT_RADIUS) out.add(b);
        }
        return out;
    }

    public static double bulletRisk(Point2D.Double p, Point2D.Double me,
                                    List<VirtualBullet> bullets, long now) {
        return bullets.isEmpty() ? 0 : new ShotTerm(bullets).at(p, me, now);
    }

    double centreRisk(Point2D.Double p) {
        double reach = Math.min(field.width, field.height) / 2;
        return CENTRE_K * Math.max(0, 1 - p.distance(centre) / reach);
    }

    /** MMOVE-71: the factor on the enemy risk at {@code p}: under 1 near a wall when no opponent is close. */
    double wallGateFactor(Point2D.Double p, View v) {
        double wall = Math.min(Math.min(p.x, field.width - p.x), Math.min(p.y, field.height - p.y));
        double edge = DiaUtils.limit(0, 1 - wall / WALL_GATE_EDGE, 1);
        if (edge <= 0) return 1;
        double near = Double.POSITIVE_INFINITY;
        for (int i = 0; i < v.enemies.size(); i++) {
            EnemyInfo e = v.enemies.get(i);
            if (e.age(v.now) >= CAP_MAX_AGE) continue;
            near = Math.min(near, p.distance(e.location));
        }
        double gate = DiaUtils.limit(0, (near - WALL_GATE_NEAR) / (WALL_GATE_FAR - WALL_GATE_NEAR), 1);
        return 1 - WALL_GATE_K * edge * gate;
    }

    double wallRisk(Point2D.Double p) {
        return wallTerm(p.x) + wallTerm(field.width - p.x)
            + wallTerm(p.y) + wallTerm(field.height - p.y);
    }

    static double wallTerm(double d) {
        return d >= WALL_RANGE ? 0 : WALL_K * (1 - d / WALL_RANGE);
    }

    double cornerRisk(Point2D.Double p) {
        double d = Math.min(
            Math.min(p.distance(0, 0), p.distance(field.width, 0)),
            Math.min(p.distance(0, field.height), p.distance(field.width, field.height)));
        return d >= CORNER_RANGE ? 0 : CORNER_K * (1 - d / CORNER_RANGE);
    }

    double pastRisk(Point2D.Double p) {
        double r = 0;
        for (Point2D.Double q : past) {
            double d = Math.max(50.0, p.distance(q));
            r += PAST_K * 2500.0 / (d * d);
        }
        return r;
    }

    /**
     * A fixed pseudo-random field over the battlefield, different every round, and on a team
     * different for each member (MMOVE-8).
     */
    double noise(Point2D.Double p) {
        long cx = (long) Math.floor(p.x / NOISE_CELL);
        long cy = (long) Math.floor(p.y / NOISE_CELL);
        return NOISE_K * unit(mix(round * 0x9E3779B97F4A7C15L ^ (cx << 20) ^ cy ^ salt));
    }

    static long mix(long z) {
        z = (z ^ (z >>> 30)) * 0xBF58476D1CE4E5B9L;
        z = (z ^ (z >>> 27)) * 0x94D049BB133111EBL;
        return z ^ (z >>> 31);
    }

    static double unit(long z) {
        return (z >>> 11) * 0x1.0p-53;
    }

    private void remember(Point2D.Double me, long now) {
        if (now % PAST_EVERY != 0) return;
        if (past.size() >= PAST_POSITIONS) past.removeFirst();
        past.addLast(new Point2D.Double(me.x, me.y));
    }

    /**
     * The opening's goal: the nearest wall's spot {@link #OPENING_WALL_GAP} px off it, at
     * least {@link #OPENING_CORNER_GAP} px from either corner.
     */
    Point2D.Double openingSpot(Point2D.Double me) {
        double left = me.x, right = field.width - me.x, bottom = me.y, top = field.height - me.y;
        double m = Math.min(Math.min(left, right), Math.min(bottom, top));
        double gapX = Math.min(OPENING_CORNER_GAP, field.width / 2);
        double gapY = Math.min(OPENING_CORNER_GAP, field.height / 2);
        double alongX = DiaUtils.limit(gapX, me.x, field.width - gapX);
        double alongY = DiaUtils.limit(gapY, me.y, field.height - gapY);
        // MMOVE-8: on a team the spots fan out along the wall by the member's place (centred on
        // a roster of five), still clear of the corners; off a team there is no shift.
        if (teamIndex >= 0) {
            double fan = (teamIndex - 2) * MATE_FAN;
            alongX = DiaUtils.limit(gapX, alongX + fan, field.width - gapX);
            alongY = DiaUtils.limit(gapY, alongY + fan, field.height - gapY);
        }
        if (m == left) return new Point2D.Double(OPENING_WALL_GAP, alongY);
        if (m == right) return new Point2D.Double(field.width - OPENING_WALL_GAP, alongY);
        if (m == bottom) return new Point2D.Double(alongX, OPENING_WALL_GAP);
        return new Point2D.Double(alongX, field.height - OPENING_WALL_GAP);
    }

    /** Where the opening heads this round, once the first decision is made. */
    public Point2D.Double openingSpot() {
        return openingSpot;
    }

    double postureRisk(Point2D.Double p, List<EnemyInfo> enemies, MeleeStrategy.Plan plan) {
        switch (plan.posture) {
            case LOW_PROFILE: {
                Point2D.Double c = centroid(enemies);
                return c == null ? 0 : -PERIPHERY_K * Math.min(p.distance(c), 500) / 500;
            }
            case AGGRESSIVE:
                if (plan.preferredTarget == null) return 0;
                return CUTOFF_K * p.distance(cutOffPoint(plan.preferredTarget)) / 500;
            case LET_THEM_FIGHT: {
                if (plan.fight == null) return 0;
                Point2D.Double mid = new Point2D.Double(
                    (plan.fight[0].location.x + plan.fight[1].location.x) / 2,
                    (plan.fight[0].location.y + plan.fight[1].location.y) / 2);
                double r = FIGHT_K * Math.max(0, FIGHT_CLEARANCE - p.distance(mid)) / FIGHT_CLEARANCE;
                if (plan.preferredTarget != null) {
                    double d = p.distance(plan.preferredTarget.location);
                    r += FIGHT_K * Math.max(0, d - FINISH_RANGE) / FINISH_RANGE;
                }
                return r;
            }
            default:
                return 0;
        }
    }

    /** The spot between {@code target} and open space: holding it pins the target to the walls. */
    public Point2D.Double cutOffPoint(EnemyInfo target) {
        double toCentre = DiaUtils.absoluteBearing(target.location, centre);
        double d = Math.min(CUTOFF_DISTANCE, target.location.distance(centre));
        return field.translateToField(DiaUtils.project(target.location, toCentre, d));
    }

    static Point2D.Double centroid(List<EnemyInfo> enemies) {
        if (enemies.isEmpty()) return null;
        double x = 0, y = 0;
        for (EnemyInfo e : enemies) {
            x += e.location.x;
            y += e.location.y;
        }
        return new Point2D.Double(x / enemies.size(), y / enemies.size());
    }

    /** A view for scoring points outside a decision, as tests and the bench do. */
    public View view(Point2D.Double me, double energy, long now, int others,
                     List<EnemyInfo> enemies, MeleeStrategy.Plan plan) {
        return new View(me, energy, now, others, enemies, new ArrayList<>(bullets), plan);
    }

    /** As above with the living teammates a team member sees (MMOVE-6). */
    public View view(Point2D.Double me, double energy, long now, int others,
                     List<EnemyInfo> enemies, MeleeStrategy.Plan plan, List<Roster.Mate> mates) {
        return new View(me, energy, now, others, enemies, new ArrayList<>(bullets), plan, mates);
    }
}
