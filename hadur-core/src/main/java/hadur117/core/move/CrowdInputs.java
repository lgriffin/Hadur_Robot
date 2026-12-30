package hadur117.core.move;

import hadur117.core.model.Wave;

/**
 * CROWD-6: our situation on an enemy wave's fire tick, as the danger crowd's members read it: eighteen
 * inputs, each scaled to about [0, 1]. A member reads a chosen few of them (CROWD-2), so a bank of members
 * is a table of input names and weights.
 *
 * <p>Half of the inputs come from the wave itself (the bullet's flight time, our speed and its parts along
 * and across the line of fire, the walls each way). The other half need our last ticks, which this class
 * keeps: how long since our speed last changed, since we last reversed, since we last braked, how far we
 * moved in the last 12 and 20 ticks and how hard we were accelerating. Those are worked out once, on the
 * tick the wave is made, and the crowd keeps them for the wave ({@link DangerCrowd#tag}) with the enemy's
 * shot count, how far the tick is from a real shot and where we stood on the nearest wave.</p>
 *
 * <p>The choice of inputs follows the ones BeepBoop by Kev (RWPCL) gives its danger models, read for the
 * idea; the code is ours and several inputs reuse what the wave already knew (MOVE-109's wall inputs).</p>
 */
final class CrowdInputs {

    /** The bullet's flight time to us, in hundreds of ticks. */
    static final int FLIGHT = 0;
    /** Our speed, as a share of full speed. */
    static final int SPEED = 1;
    /** Our speed across the line of fire, as a share of full speed. */
    static final int LATERAL = 2;
    /** Our acceleration: 0 braking hard, 1 steady, 1.5 speeding up. */
    static final int ACCEL = 3;
    /** Which way we go along the line of fire: 0 straight at the enemy, 1 straight away. */
    static final int ADVANCE = 4;
    /** Ticks since our speed last changed (70 at most), over the flight time. */
    static final int SPEED_CHANGE = 5;
    /** Ticks since we last reversed (70 at most), over the flight time. */
    static final int REVERSAL = 6;
    /** Ticks since we last braked (70 at most), over the flight time. */
    static final int BRAKE = 7;
    /** How far we moved in the last 12 ticks, over 80 px. */
    static final int MOVED_12 = 8;
    /** How far we moved in the last 20 ticks, over 160 px. */
    static final int MOVED_20 = 9;
    /** The orbit room before a wall the way we are going: 1 is one and a half open escape angles or more. */
    static final int ORBIT_AHEAD = 10;
    /** The same the other way. */
    static final int ORBIT_BEHIND = 11;
    /** The escape angle the field leaves us ahead, as a share of the open one. */
    static final int ESCAPE_AHEAD = 12;
    /** The same behind. */
    static final int ESCAPE_BEHIND = 13;
    /** How far a 160 px wall stick bends our orbit ahead, as a share of a quarter turn. */
    static final int STICK_AHEAD = 14;
    /** The same behind. */
    static final int STICK_BEHIND = 15;
    /** The enemy's shots so far this battle, in thousands. */
    static final int SHOTS = 16;
    /** How far the wave's tick is from a real shot, in fives of ticks: 0 for a bullet's own wave. */
    static final int VIRTUALITY = 17;
    /** How many inputs there are. */
    static final int COUNT = 18;

    /** The inputs' names, as a bank writes them, in the order of the constants above. */
    static final String[] NAMES = {
        "flight", "speed", "lateral", "accel", "advance", "speed-change", "reversal", "brake", "moved-12",
        "moved-20", "orbit-ahead", "orbit-behind", "escape-ahead", "escape-behind", "stick-ahead",
        "stick-behind", "shots", "virtuality",
    };

    /** Kept for a wave: our acceleration, px per tick per tick, negative when slowing. */
    static final int RAW_ACCEL = 0;
    /** Kept for a wave: ticks since our speed last changed. */
    static final int RAW_SPEED_CHANGE = 1;
    /** Kept for a wave: ticks since we last reversed. */
    static final int RAW_REVERSAL = 2;
    /** Kept for a wave: ticks since we last braked. */
    static final int RAW_BRAKE = 3;
    /** Kept for a wave: px moved in the last 12 ticks. */
    static final int RAW_MOVED_12 = 4;
    /** Kept for a wave: px moved in the last 20 ticks. */
    static final int RAW_MOVED_20 = 5;
    /** Kept for a wave: the enemy's shots so far this battle. */
    static final int RAW_SHOTS = 6;
    /** Kept for a wave: ticks between the wave's tick and a real shot, were it not one. */
    static final int RAW_VIRTUALITY = 7;
    /** Kept for a wave: our guess factor on the nearest enemy wave when this one was made. */
    static final int RAW_HERE = 8;
    /** How many values are kept for a wave. */
    static final int RAW = 9;

    /** How many of our last ticks are kept. */
    static final int KEPT = 72;
    /** A timer never reads more than this many ticks. */
    static final double TIMER_CAP = 70.0;

    private final double[] xs = new double[KEPT];
    private final double[] ys = new double[KEPT];
    private final double[] speeds = new double[KEPT];
    private int head = -1;
    private int count;
    private long lastTime = Long.MIN_VALUE;

    /** A new round: our last ticks are forgotten. */
    void newRound() {
        head = -1;
        count = 0;
        lastTime = Long.MIN_VALUE;
    }

    /**
     * Our state this tick. A second call on the same tick replaces the first.
     *
     * @param time the tick
     * @param x where we are, px
     * @param y where we are, px
     * @param velocity our velocity, px per tick, signed as the engine gives it
     */
    void record(long time, double x, double y, double velocity) {
        if (time != lastTime || head < 0) {
            head = (head + 1) % KEPT;
            if (count < KEPT) count++;
        }
        lastTime = time;
        xs[head] = x;
        ys[head] = y;
        speeds[head] = velocity;
    }

    /** How many ticks are kept. */
    int kept() {
        return count;
    }

    private int at(int ago) {
        return ((head - ago) % KEPT + KEPT) % KEPT;
    }

    /**
     * What the crowd keeps for a wave made this tick.
     *
     * @param enemyShots the enemy's shots so far this battle
     * @param virtuality ticks between this tick and a real shot
     * @param here our guess factor on the nearest enemy wave, 0 with none
     * @return the values, indexed by the RAW constants
     */
    double[] raw(int enemyShots, double virtuality, double here) {
        double[] r = new double[RAW];
        r[RAW_SHOTS] = enemyShots;
        r[RAW_VIRTUALITY] = virtuality;
        r[RAW_HERE] = here;
        if (count == 0) return r;
        double now = speeds[at(0)];
        double before = count > 1 ? speeds[at(1)] : now;
        r[RAW_ACCEL] = Math.abs(now - before) * (Math.abs(now) < Math.abs(before) ? -1 : 1);
        // Walk back through our ticks; each timer stops at the first change it is waiting for.
        int speedChange = count;
        int reversal = count;
        int brake = count;
        int way = (int) Math.signum(now);
        for (int ago = 0; ago < count; ago++) {
            double v = speeds[at(ago)];
            double newer = ago > 0 ? speeds[at(ago - 1)] : v;
            if (speedChange == count && Math.abs(v - newer) > 0.01) speedChange = ago - 1;
            if (v != 0) {
                // Standing still now: the way we go is the way we last went.
                if (way == 0) way = (int) Math.signum(v);
                else if (reversal == count && (int) Math.signum(v) != way) reversal = ago - 1;
            }
            if (brake == count && way != 0 && newer * way < v * way) brake = ago - 1;
        }
        r[RAW_SPEED_CHANGE] = speedChange;
        r[RAW_REVERSAL] = reversal;
        r[RAW_BRAKE] = brake;
        r[RAW_MOVED_12] = moved(12);
        r[RAW_MOVED_20] = moved(20);
        return r;
    }

    private double moved(int ticks) {
        int then = at(Math.min(ticks, count - 1));
        return Math.hypot(xs[at(0)] - xs[then], ys[at(0)] - ys[then]);
    }

    /**
     * The eighteen inputs for an enemy wave, at its present bullet speed.
     *
     * @param w the wave, whose target is us
     * @param raw what was kept for the wave ({@link #raw}), or null: the inputs that need our last ticks
     *     then read as nothing having changed
     * @return a new array, indexed by the constants above
     */
    static double[] of(Wave w, double[] raw) {
        double[] in = new double[COUNT];
        double flight = Math.max(1.0, w.targetDistance / w.bulletSpeed());
        double speed = Math.abs(w.targetVelocity);
        in[FLIGHT] = flight / 100.0;
        in[SPEED] = speed / 8.0;
        in[LATERAL] = speed * Math.abs(Math.sin(w.targetRelativeHeading)) / 8.0;
        in[ADVANCE] = (Math.cos(w.targetRelativeHeading) + 1.0) / 2.0;
        in[ORBIT_AHEAD] = w.targetWallDistance / 1.5;
        in[ORBIT_BEHIND] = w.targetRevWallDistance / 1.5;
        double[] walls = w.wallFeatures();
        in[ESCAPE_AHEAD] = walls[0];
        in[ESCAPE_BEHIND] = walls[1];
        in[STICK_AHEAD] = walls[2];
        in[STICK_BEHIND] = walls[3];
        if (raw == null) {
            in[ACCEL] = 1.0;
            in[SPEED_CHANGE] = in[REVERSAL] = in[BRAKE] = TIMER_CAP / flight;
            return in;
        }
        in[ACCEL] = Math.max(0.0, 2.0 + raw[RAW_ACCEL]) / 2.0;
        in[SPEED_CHANGE] = Math.min(raw[RAW_SPEED_CHANGE], TIMER_CAP) / flight;
        in[REVERSAL] = Math.min(raw[RAW_REVERSAL], TIMER_CAP) / flight;
        in[BRAKE] = Math.min(raw[RAW_BRAKE], TIMER_CAP) / flight;
        in[MOVED_12] = raw[RAW_MOVED_12] / 80.0;
        in[MOVED_20] = raw[RAW_MOVED_20] / 160.0;
        in[SHOTS] = raw[RAW_SHOTS] / 1000.0;
        in[VIRTUALITY] = w.firingWave ? 0.0 : raw[RAW_VIRTUALITY] / 5.0;
        return in;
    }

    /** The index of the input a bank calls {@code name}; -1 when there is none. */
    static int index(String name) {
        for (int i = 0; i < COUNT; i++) {
            if (NAMES[i].equals(name)) return i;
        }
        return -1;
    }
}
