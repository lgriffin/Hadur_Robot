package hadur117.core.move;

import hadur117.core.model.*;
import hadur117.core.physics.*;

import java.awt.geom.Point2D;

/**
 * POISON-1: stop-and-go against an opponent whose gun learns from where we are when it fires,
 * as Saguaro's WavePoison and WavePoisonShift play it.
 *
 * <p>We crawl (half a pixel a tick along the orbit) while the enemy's gun cools, so it always
 * fires at a robot that is all but stopped; one or two ticks before its gun is ready we crawl
 * back the other way, so its velocity reading is the wrong way round too. Once it has fired, we
 * go: full speed along the orbit, toward a point 140 px ahead and pushed out to 250 px from the
 * enemy, until there is just time to brake before its gun is ready again. A gun that aims from
 * our velocity at fire time sees the same still robot every shot, and the bullet arrives where
 * that robot no longer is. The orbit direction is kept and turned round only when the wall
 * smoothing would steer us within 45 degrees of the enemy.</p>
 *
 * <p>Deterministic; state is the orbit direction, the last enemy shot seen, and whether one has
 * been seen this round. {@link #initRound} clears it.</p>
 */
public final class StopAndGo {

    /** WavePoison: the reverse crawl comes one tick before the enemy's gun is ready. */
    public static final int PREFIRE_TICKS = 1;
    /** WavePoisonShift: two ticks before. */
    public static final int PREFIRE_TICKS_SHIFT = 2;
    /** The crawl while the enemy's gun cools, px a tick. */
    static final double CRAWL = 0.5;
    /** How far ahead along the orbit the go phase steers, px. */
    static final double WAYPOINT = 140.0;
    /** Inside this distance the go point is pushed out from the enemy, px. */
    static final double DISTANCE = 250.0;
    /** The most the go point is pushed out, px. */
    static final double MAX_PUSH = 90.0;
    /** The wall-smoothing stick, px. */
    static final double WALL_STICK = 160.0;
    /** A smoothed heading nearer the enemy's bearing than this turns the orbit round, radians. */
    static final double MIN_WALL_OFFSET = Math.toRadians(45.0);

    /** POISON-3: the earliest and latest lateness kept, ticks past the heat model's ready tick. */
    static final int LATE_MIN = -2;
    static final int LATE_MAX = 8;
    /** POISON-3: the longest gap kept, ticks. */
    static final int GAP_MAX = 200;
    /** POISON-3: gaps of one heat needed before their most common value stands in for the model. */
    static final int GAP_NEEDED = 3;
    /** POISON-3: shots needed before a lateness is trusted. */
    static final int LATE_NEEDED = 3;

    private final BattleField battleField;
    private final int prefireTicks;
    private int direction;
    private long lastShot = Long.MIN_VALUE;
    private boolean moving;
    private final int[] phaseTicks = new int[Phase.values().length];
    /** POISON-3: whether the ready tick is the enemy's own measured lateness added to the heat model's. */
    private boolean adaptive;
    /** POISON-3: the fire tick and the heat just after the shot before the last one, this round. */
    private long prevShot = Long.MIN_VALUE;
    private double prevHeat;
    /** POISON-3: how many shots came {@code index - LATE_MIN} ticks after the heat model said the gun was ready. */
    private final int[] lateCounts = new int[LATE_MAX - LATE_MIN + 1];
    /** POISON-3: for each shot heat (in hundredths) the gaps seen after a shot of that heat, tick by tick. */
    private final java.util.Map<Integer, int[]> gapCounts = new java.util.HashMap<>();

    /** POISON-5: the go lengths drawn from, in ticks of full drive ({@link #GO_FULL}: until the brake point, as POISON-1). */
    static final int GO_FULL = Integer.MAX_VALUE;
    static final int[] GO_LENGTHS = {0, 3, 5, GO_FULL};
    /** POISON-5: whether the go lengths are drawn, and the running mix of the play so far that they are drawn from. */
    private boolean goDrawn;
    private long goMix = 0x9E3779B97F4A7C15L;
    /** POISON-5: the go ticks allowed after the last enemy shot, and those used. */
    private int goLimit = GO_FULL;
    private int goUsed;

    /**
     * @param battleField the field, for wall smoothing
     * @param prefireTicks ticks before the enemy's gun is ready that the reverse crawl comes
     */
    public StopAndGo(BattleField battleField, int prefireTicks) {
        this.battleField = battleField;
        this.prefireTicks = prefireTicks;
    }

    /** A new round: no direction, no shot seen. */
    public void initRound() {
        direction = 0;
        lastShot = Long.MIN_VALUE;
        moving = false;
        goLimit = GO_FULL;
        goUsed = 0;
        prevShot = Long.MIN_VALUE;
        java.util.Arrays.fill(phaseTicks, 0);
    }

    /**
     * POISON-3: time the reverse crawl from the enemy's measured lateness, not the heat model alone. Some guns
     * fire a tick or two after they are cool; the shot-to-shot gaps show it, and the crawl follows.
     *
     * @param on whether the ready tick adds the mode of the lateness seen this battle
     */
    public void setAdaptive(boolean on) {
        adaptive = on;
    }

    /**
     * POISON-5: draw the length of each go afresh for every enemy shot, so the go no longer ends at one spot.
     * The crawl, the reverse crawl and their timing stay as they are.
     *
     * The draw is a mix of the battle's own play (shot ticks and both robots' places), so the core stays
     * deterministic: the same play gives the same draws.
     *
     * @param on whether the lengths are drawn; off, every go runs in full
     */
    public void setGoLengths(boolean on) {
        goDrawn = on;
    }

    /** POISON-5: the next draw, an index into {@link #GO_LENGTHS}, from the mix moved on by this shot's facts. */
    private int draw(long shot, Point2D.Double me, Point2D.Double enemy) {
        long z = goMix + shot * 0xBF58476D1CE4E5B9L + Double.doubleToLongBits(me.x) + 31 * Double.doubleToLongBits(me.y)
            + 131 * Double.doubleToLongBits(enemy.x) + 524287 * Double.doubleToLongBits(enemy.y);
        z = (z ^ (z >>> 30)) * 0xBF58476D1CE4E5B9L;
        z = (z ^ (z >>> 27)) * 0x94D049BB133111EBL;
        goMix = z ^ (z >>> 31);
        return (int) Math.floorMod(goMix >>> 20, (long) GO_LENGTHS.length);
    }

    /** POISON-3: the lateness in force, ticks past the heat model's ready tick (0 until {@link #LATE_NEEDED} shots). */
    public int lateness() {
        int total = 0;
        int best = 0;
        for (int i = 0; i < lateCounts.length; i++) {
            total += lateCounts[i];
            if (lateCounts[i] > lateCounts[best]) best = i;
        }
        return total < LATE_NEEDED ? 0 : best + LATE_MIN;
    }

    /** POISON-3: notes the shot just found at {@code shot}, with the heat the model gives now, and learns the gap's lateness. */
    private void learn(long shot, double heatNow, double coolingRate, long now) {
        double heatAfter = heatNow + coolingRate * Math.max(0, now - shot);
        if (prevShot != Long.MIN_VALUE) {
            long gap = shot - prevShot;
            long cool = coolingRate > 0 ? (long) Math.ceil(prevHeat / coolingRate - 1e-9) : 0;
            // A gap that spans a shot we did not see (another drive held the tick) is not one of the gun's own.
            if (gap > 0 && gap < GAP_MAX && gap - cool >= LATE_MIN && gap - cool <= LATE_MAX) {
                gapCounts.computeIfAbsent((int) Math.round(prevHeat * 100), k -> new int[GAP_MAX])[(int) gap]++;
            }
        }
        if (prevShot != Long.MIN_VALUE && coolingRate > 0) {
            long late = (shot - prevShot) - (long) Math.ceil(prevHeat / coolingRate - 1e-9);
            if (late >= LATE_MIN && late <= LATE_MAX) lateCounts[(int) late - LATE_MIN]++;
        }
        prevShot = shot;
        prevHeat = heatAfter;
    }

    /** Ticks this round spent in {@code phase}, for the round's {@code WP} record. */
    public int ticks(Phase phase) {
        return phaseTicks[phase.ordinal()];
    }

    /** The phase of the last {@link #move}: the next one's input decides it. */
    public enum Phase { STOP, GO, REVERSE }

    /**
     * Writes this tick's drive into {@code orders} and returns its phase.
     *
     * @param orders the orders to write into
     * @param me our state this tick
     * @param enemy the enemy's location
     * @param enemyGunHeat the enemy gun's heat now, estimated
     * @param coolingRate gun heat lost a tick
     * @param lastEnemyShot the fire tick of the enemy's last detected shot
     */
    public Phase move(BotOrders.Builder orders, RobotState me, Point2D.Double enemy, double enemyGunHeat,
                      double coolingRate, long lastEnemyShot) {
        if (lastEnemyShot > lastShot) {
            if (adaptive) learn(lastEnemyShot, enemyGunHeat, coolingRate, me.time);
            lastShot = lastEnemyShot;
            moving = true;
            goUsed = 0;
            goLimit = goDrawn ? GO_LENGTHS[draw(lastEnemyShot, me.location, enemy)] : GO_FULL;
        }
        if (direction == 0) direction = roomier(me.location, enemy);
        if (tooSharp(me.location, enemy, direction) && !tooSharp(me.location, enemy, -direction)) direction = -direction;
        double heading = smoothed(me.location, enemy, direction);
        int ready = enemyGunHeat <= 0 || coolingRate <= 0 ? 0 : (int) Math.ceil(enemyGunHeat / coolingRate - 1e-9);
        if (adaptive && prevShot != Long.MIN_VALUE && coolingRate > 0 && prevShot == lastShot) {
            // POISON-3: the heat model's ready tick, moved by how late this gun has been.
            long readyAt = prevShot + (long) Math.ceil(prevHeat / coolingRate - 1e-9) + lateness();
            int[] gaps = gapCounts.get((int) Math.round(prevHeat * 100));
            int modal = 0;
            int seen = 0;
            if (gaps != null) {
                for (int g = 1; g < GAP_MAX; g++) {
                    seen += gaps[g];
                    if (gaps[g] > gaps[modal]) modal = g;
                }
            }
            // The gap this heat has most often left, once seen enough; the lateness is the fall-back.
            if (seen >= GAP_NEEDED && modal > 0) readyAt = prevShot + modal;
            ready = (int) Math.max(0, readyAt - me.time);
        }
        int braking = Math.max(2, (int) Math.ceil(Math.abs(me.velocity) / 2.0) + 1);
        if (ready == prefireTicks) {
            // The crawl turned round: the gun reads a robot backing the other way.
            crawl(orders, me.heading, heading, -CRAWL);
            return count(Phase.REVERSE);
        }
        if (moving && ready > braking + 1 && goUsed < goLimit) {
            goUsed++;
            orders.maxVelocity(8.0);
            DiaUtils.setBackAsFront(orders, me.heading, heading);
            return count(Phase.GO);
        }
        crawl(orders, me.heading, heading, CRAWL);
        return count(Phase.STOP);
    }

    private Phase count(Phase phase) {
        phaseTicks[phase.ordinal()]++;
        return phase;
    }

    /** The orbit direction last used: +1 clockwise, -1 counter-clockwise, 0 before the first move. */
    public int direction() {
        return direction;
    }

    /** Drives {@code distance} px along {@code heading}, turning the nearer end toward it. */
    private static void crawl(BotOrders.Builder orders, double myHeading, double heading, double distance) {
        double turn = Angles.normalRelativeAngle(heading - myHeading);
        double d = distance;
        if (Math.abs(turn) > Math.PI / 2) {
            turn = Angles.normalRelativeAngle(turn + Math.PI);
            d = -d;
        }
        orders.maxVelocity(8.0);
        orders.turnRight(turn);
        orders.ahead(d);
    }

    /** The orbit's go point: {@link #WAYPOINT} along the perpendicular, pushed out from the enemy inside {@link #DISTANCE}. */
    double[] goPoint(Point2D.Double me, Point2D.Double enemy, int dir, double ahead) {
        double toEnemy = Math.atan2(enemy.x - me.x, enemy.y - me.y);
        // The surf's convention: the bearing from the enemy plus dir quarter turns.
        double along = toEnemy + Math.PI + dir * Math.PI / 2;
        double push = Math.max(0, Math.min(MAX_PUSH, DISTANCE - me.distance(enemy)));
        return new double[] {me.x + Math.sin(along) * ahead - Math.sin(toEnemy) * push,
            me.y + Math.cos(along) * ahead - Math.cos(toEnemy) * push};
    }

    /** The heading to the go point, wall-smoothed on the orbit's side. */
    double smoothed(Point2D.Double me, Point2D.Double enemy, int dir) {
        double[] p = goPoint(me, enemy, dir, WAYPOINT);
        double raw = Math.atan2(p[0] - me.x, p[1] - me.y);
        return battleField.wallSmoothing(me, Angles.normalAbsoluteAngle(raw), dir, WALL_STICK);
    }

    /** Whether the smoothed heading turns us within {@link #MIN_WALL_OFFSET} of the enemy, nearer than the orbit would. */
    boolean tooSharp(Point2D.Double me, Point2D.Double enemy, int dir) {
        double toEnemy = Math.atan2(enemy.x - me.x, enemy.y - me.y);
        double orbit = Math.PI / 2;
        double smooth = Math.abs(Angles.normalRelativeAngle(smoothed(me, enemy, dir) - toEnemy));
        return smooth < MIN_WALL_OFFSET && smooth < orbit - 1e-9;
    }

    /** The direction whose point 80 px along the orbit is further from the walls. */
    int roomier(Point2D.Double me, Point2D.Double enemy) {
        double cw = wallRoom(goPoint(me, enemy, 1, 80));
        double ccw = wallRoom(goPoint(me, enemy, -1, 80));
        return ccw > cw + 1e-9 ? -1 : 1;
    }

    private double wallRoom(double[] p) {
        return Math.min(Math.min(p[0] - 26, battleField.width - 26 - p[0]),
            Math.min(p[1] - 26, battleField.height - 26 - p[1]));
    }
}
