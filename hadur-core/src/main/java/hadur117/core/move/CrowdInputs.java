package hadur117.core.move;

import hadur117.core.model.Wave;
import hadur117.core.physics.BattleField;
import hadur117.core.physics.DiaUtils;

/**
 * CROWD-6: our situation on an enemy wave's fire tick, as the danger crowd's members read it: eighteen
 * inputs, each scaled to about [0, 1]. A member reads a chosen few of them (CROWD-2), so a bank of members
 * is a table of input names and weights.
 *
 * <p>Half of the inputs come from the wave itself (the bullet's flight time, our speed and its parts along
 * and across the line of fire, the walls each way). The other half need our last ticks, which this class
 * keeps: how long since our speed last changed, since we last reversed, since our speed last fell along
 * the way we go now, how far we are from where we were 12 and 20 ticks ago and how much our speed
 * changed this tick. Those are worked out once, on the
 * tick the wave is made, and the crowd keeps them for the wave ({@link DangerCrowd#tag}) with the enemy's
 * shot count, how far the tick is from a real shot and where we stood on the nearest wave.</p>
 *
 * <p>Credit: the choice of the eighteen inputs and their scales follows BeepBoop by Kev (RWPCL). How each
 * is worked out here is our own: the wall inputs are the core's (MOVE-109), and the timers are running
 * counts kept tick by tick.</p>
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
    /** How far we moved in the last 10 ticks, over 80 px. */
    static final int MOVED_10 = 8;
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
        "flight", "speed", "lateral", "accel", "advance", "speed-change", "reversal", "brake", "moved-10",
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
    /** Kept for a wave: px from where we were {@link #SHORT_SPAN} ticks ago. */
    static final int RAW_MOVED_10 = 4;
    /** Kept for a wave: px moved in the last 20 ticks. */
    static final int RAW_MOVED_20 = 5;
    /** Kept for a wave: the enemy's shots so far this battle. */
    static final int RAW_SHOTS = 6;
    /** Kept for a wave: ticks between the wave's tick and a real shot, were it not one. */
    static final int RAW_VIRTUALITY = 7;
    /** Kept for a wave: our guess factor on the nearest enemy wave when this one was made. */
    static final int RAW_HERE = 8;
    /** Kept for a wave: how many ticks of our movement the crowd had been given when its inputs were read (CROWD-9). */
    static final int RAW_TICK = 9;
    /** Kept for a wave: our mean speed over its span of ticks, the newest counting most (CROWD-10). */
    static final int RAW_MEAN_SPEED = 10;
    /** Kept for a wave: its span, the ticks back that our late movement is read over (CROWD-9, CROWD-10). */
    static final int RAW_SPAN = 11;
    /** How many values are kept for a wave. */
    static final int RAW = 12;

    /** How many of our last places are kept: enough to look 20 ticks back. */
    static final int KEPT = 21;
    /** A timer never reads more than this many ticks. */
    static final double TIMER_CAP = 70.0;
    /** Two speeds nearer than this are the same speed. */
    private static final double SAME_SPEED = 0.01;
    /** How many places back the shorter of the two distances looks: the bank's weights are set for this span. */
    static final int SHORT_SPAN = 12;
    /** How many places back the longer distance looks. */
    static final int LONG_SPAN = 20;
    /** A count that has not started: the thing it waits for has not happened this round. */
    private static final int NEVER = -1;

    /**
     * Our running state after a tick. Every count is kept for both ways at once (index 0 forward, 1 back),
     * because a timer is read against the way we go on the tick it is asked for, not the way we went
     * when the thing happened: after a turn, speeding up the old way counts as having slowed along the new.
     */
    private static final class Run {
        double velocity;
        /** +1 or -1, the sign of our last speed that was not zero; 0 before we have moved. */
        int way;
        /** How much our speed changed this tick; negative when the new speed is the smaller. */
        double gained;
        /** Ticks recorded this round, this one included. */
        int ticks;
        /** Ticks since our speed last changed, or NEVER. */
        int sinceChange = NEVER;
        /** Ticks since we last went each way, or NEVER. */
        final int[] sinceGoing = {NEVER, NEVER};
        /** Ticks since our speed last fell as seen from each way, or NEVER. */
        final int[] sinceFell = {NEVER, NEVER};

        void start(double v) {
            velocity = v;
            way = v > 0 ? 1 : v < 0 ? -1 : 0;
            gained = 0;
            ticks = 1;
            sinceChange = NEVER;
            sinceGoing[0] = v > 0 ? 0 : NEVER;
            sinceGoing[1] = v < 0 ? 0 : NEVER;
            sinceFell[0] = sinceFell[1] = NEVER;
        }

        void copy(Run from) {
            velocity = from.velocity;
            way = from.way;
            gained = from.gained;
            ticks = from.ticks;
            sinceChange = from.sinceChange;
            System.arraycopy(from.sinceGoing, 0, sinceGoing, 0, 2);
            System.arraycopy(from.sinceFell, 0, sinceFell, 0, 2);
        }

        private static int on(int count) {
            return count == NEVER ? NEVER : count + 1;
        }

        /** One tick on from {@code before}, now at {@code v}. */
        void step(Run before, double v) {
            double change = v - before.velocity;
            velocity = v;
            way = v > 0 ? 1 : v < 0 ? -1 : before.way;
            gained = Math.abs(change) * (Math.abs(v) < Math.abs(before.velocity) ? -1 : 1);
            ticks = before.ticks + 1;
            sinceChange = Math.abs(change) > SAME_SPEED ? 0 : on(before.sinceChange);
            sinceGoing[0] = v > 0 ? 0 : on(before.sinceGoing[0]);
            sinceGoing[1] = v < 0 ? 0 : on(before.sinceGoing[1]);
            sinceFell[0] = change < 0 ? 0 : on(before.sinceFell[0]);
            sinceFell[1] = change > 0 ? 0 : on(before.sinceFell[1]);
        }

        /** A count as a timer reads it: the whole round so far when the thing has not happened. */
        private int read(int count) {
            return count == NEVER ? ticks : count;
        }

        int sinceSpeedChange() {
            return read(sinceChange);
        }

        /** Ticks we have gone the way we go now: counted from the tick after we last went the other way. */
        int sinceReversal() {
            if (way == 0) return ticks;
            int other = sinceGoing[way > 0 ? 1 : 0];
            return other == NEVER ? ticks : other - 1;
        }

        /** Ticks since our speed last fell along the way we go now. */
        int sinceBrake() {
            return way == 0 ? ticks : read(sinceFell[way > 0 ? 0 : 1]);
        }
    }

    /** The longest span of ticks a wave's late movement is read over, and the shortest once that many are held. */
    static final int SPAN_MOST = 71;
    static final int SPAN_LEAST = 32;
    /** Each tick further back counts this much of the one after it in the mean speed. */
    private static final double MEAN_KEEP = 0.95;
    private final double[] speeds = new double[SPAN_MOST];
    private int speedHead = -1;

    private final double[] xs = new double[KEPT];
    private final double[] ys = new double[KEPT];
    private int head = -1;
    private int count;
    private long lastTime = Long.MIN_VALUE;
    /** Our state after the newest tick, and after the one before it (a tick recorded twice is worked out again from that). */
    private final Run now = new Run();
    private final Run before = new Run();

    /** A new round: our last ticks are forgotten. */
    void newRound() {
        speedHead = -1;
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
        boolean first = head < 0;
        if (first || time != lastTime) {
            head = (head + 1) % KEPT;
            if (count < KEPT) count++;
            speedHead = (speedHead + 1) % SPAN_MOST;
            before.copy(now);
        }
        lastTime = time;
        xs[head] = x;
        ys[head] = y;
        speeds[speedHead] = velocity;
        if (first || count == 1) {
            // The round's first tick: nothing has happened yet, so every timer reads the one tick there is.
            now.start(velocity);
            before.copy(now);
        } else {
            now.step(before, velocity);
        }
    }

    /** RAM-41: a copy that can be carried on along a predicted path without touching this one. */
    CrowdInputs copy() {
        CrowdInputs c = new CrowdInputs();
        System.arraycopy(speeds, 0, c.speeds, 0, SPAN_MOST);
        System.arraycopy(xs, 0, c.xs, 0, KEPT);
        System.arraycopy(ys, 0, c.ys, 0, KEPT);
        c.speedHead = speedHead;
        c.head = head;
        c.count = count;
        c.lastTime = lastTime;
        c.now.copy(now);
        c.before.copy(before);
        return c;
    }

    /** How many of our places are kept. */
    int kept() {
        return count;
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
        r[RAW_ACCEL] = now.gained;
        r[RAW_SPEED_CHANGE] = now.sinceSpeedChange();
        r[RAW_REVERSAL] = now.sinceReversal();
        r[RAW_BRAKE] = now.sinceBrake();
        r[RAW_MOVED_10] = moved(SHORT_SPAN);
        r[RAW_MOVED_20] = moved(LONG_SPAN);
        // The span: back past the oldest of the three changes the timers wait for, but never fewer than
        // SPAN_LEAST ticks nor more than SPAN_MOST or than this round holds.
        int reach = Math.max(now.sinceSpeedChange(), Math.max(now.sinceReversal(), now.sinceBrake())) + 2;
        int span = Math.min(Math.min(SPAN_MOST, now.ticks), Math.max(SPAN_LEAST, reach));
        double sum = 0;
        double weights = 0;
        double weight = 1;
        for (int back = 0; back < span; back++) {
            sum += weight * speeds[((speedHead - back) % SPAN_MOST + SPAN_MOST) % SPAN_MOST];
            weights += weight;
            weight *= MEAN_KEEP;
        }
        r[RAW_MEAN_SPEED] = sum / weights;
        r[RAW_SPAN] = span;
        return r;
    }

    /** How far we are from where we were {@code ticks} ago, or from the oldest place kept. */
    private double moved(int ticks) {
        int back = Math.min(ticks, count - 1);
        int then = ((head - back) % KEPT + KEPT) % KEPT;
        return Math.hypot(xs[head] - xs[then], ys[head] - ys[then]);
    }

    /**
     * The eighteen inputs for an enemy wave whose state is its own: {@link #of(Wave, Wave, double[])} with
     * the wave as both.
     *
     * @param w the wave, whose target is us
     * @param raw what was kept for the wave ({@link #raw}), or null
     * @return a new array, indexed by the constants above
     */
    static double[] of(Wave w, double[] raw) {
        return of(w, w, raw);
    }

    /**
     * The eighteen inputs for an enemy wave, at its present bullet speed. Our state is read from
     * {@code state}, the wave made the tick before: a gun aims on what it saw then, and the bullet leaves
     * a tick later.
     *
     * @param state the wave whose fields say where we were and how we moved
     * @param w the wave the inputs are for: its bullet speed, and whether it is a real shot's
     * @param raw what was kept for the wave ({@link #raw}), or null: the inputs that need our last ticks
     *     then read as nothing having changed
     * @return a new array, indexed by the constants above
     */
    static double[] of(Wave state, Wave w, double[] raw) {
        double[] in = new double[COUNT];
        double flight = Math.max(1.0, state.targetDistance / w.bulletSpeed());
        double speed = Math.abs(state.targetVelocity);
        in[FLIGHT] = flight / 100.0;
        in[SPEED] = speed / 8.0;
        in[LATERAL] = speed * Math.abs(Math.sin(state.targetRelativeHeading)) / 8.0;
        in[ADVANCE] = (Math.cos(state.targetRelativeHeading) + 1.0) / 2.0;
        double open = Math.asin(8.0 / w.bulletSpeed());
        in[ORBIT_AHEAD] = orbitWall(state, state.orbitDirection, open) / 1.5;
        in[ORBIT_BEHIND] = orbitWall(state, -state.orbitDirection, open) / 1.5;
        double[] walls = state.wallFeatures(w.bulletSpeed());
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
        in[MOVED_10] = raw[RAW_MOVED_10] / 80.0;
        in[MOVED_20] = raw[RAW_MOVED_20] / 160.0;
        in[SHOTS] = raw[RAW_SHOTS] / 1000.0;
        in[VIRTUALITY] = w.firingWave ? 0.0 : raw[RAW_VIRTUALITY] / 5.0;
        return in;
    }

    /** How many times the orbit-wall reading narrows its span. */
    private static final int ORBIT_STEPS = 12;

    /**
     * The wall along our orbit one way, as the bank's members read it: in escape angles, 0 to 1.5. The
     * span from 0 to just over 1.5 escape angles is narrowed {@link #ORBIT_STEPS} times about its middle,
     * to the near part when the point at the middle (at our distance from the shooter) is in the field and
     * to the far part when it is not, and the last middle is the reading. So it is near 0 with open field
     * three quarters of the way round and climbs towards 1.5 as the wall closes in: a wall-near reading,
     * not the room left. The bank's weights are set for it.
     */
    static double orbitWall(Wave state, int way, double open) {
        BattleField field = state.field();
        if (field == null) return 0.0;
        double bearing = DiaUtils.absoluteBearing(state.sourceLocation, state.targetLocation);
        double radius = state.sourceLocation.distance(state.targetLocation);
        double near = 0.0;
        double far = 1.5 * open + 0.01;
        double middle = 0.0;
        for (int step = 0; step < ORBIT_STEPS; step++) {
            middle = (near + far) / 2.0;
            double at = bearing + way * middle;
            boolean inside = field.rectangle.contains(state.sourceLocation.x + Math.sin(at) * radius,
                state.sourceLocation.y + Math.cos(at) * radius);
            if (inside) far = middle;
            else near = middle;
        }
        return Math.min(1.5, middle / open);
    }

    /** The index of the input a bank calls {@code name}; -1 when there is none. */
    static int index(String name) {
        for (int i = 0; i < COUNT; i++) {
            if (NAMES[i].equals(name)) return i;
        }
        return -1;
    }
}
