package hadur117.core.move;

/**
 * MOVE-103: whether an enemy gun has landed heavy bullets in quick succession, the state in which its next
 * heavy bullets hit more often than its average. A heavy hit is remembered for {@code hold} ticks; the monitor is
 * tripped while at least {@code at} heavy hits are remembered.
 */
final class LockMonitor {
    /** Bullets at or above this power are heavy: they are half of the bullets and most of the damage. */
    static final double HEAVY_POWER = 1.5;
    private static final int KEEP = 8;

    private final int at;
    private final int hold;
    private final long[] hits = new long[KEEP];
    private int count;

    LockMonitor(int at, int hold) {
        this.at = at;
        this.hold = hold;
    }

    /** A bullet of {@code power} hit us at tick {@code time}; lighter ones are not counted. */
    void hit(long time, double power) {
        if (power < HEAVY_POWER) return;
        hits[count++ % KEEP] = time;
    }

    /** Whether at least {@code at} heavy hits fall in the {@code hold} ticks up to {@code time}. */
    boolean tripped(long time) {
        int n = 0;
        for (int i = 0; i < Math.min(count, KEEP); i++) {
            if (time - hits[i] <= hold && time >= hits[i]) n++;
        }
        return n >= at;
    }

    /** A new round starts: the gun's state is not carried across it. */
    void reset() {
        count = 0;
    }
}
