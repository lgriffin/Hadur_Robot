package hadur117.core.move;

import java.util.ArrayList;
import java.util.List;

/**
 * MOVE-93: one committed plan of the plan surf: a way round the wave's source and up to two
 * reversals placed at chosen ticks, which the surf keeps until a re-plan trigger or a better
 * plan replaces it. A plan is judged and followed by the clock, so the same plan stays the
 * same plan from tick to tick.
 */
final class CommittedPlan {

    /** The reversals are placed on this grid of ticks after the plan starts. */
    static final int GRID = 4;
    /** Two reversals of one plan are at least this many ticks apart. */
    static final int MIN_GAP = 8;
    /** The reversals of a wall plan (MOVE-107) are on this coarser grid. */
    static final int WALL_GRID = 12;

    private final int firstSide;
    private final int[] flips;
    private final long origin;
    private final boolean wall;

    /**
     * @param firstSide +1 for clockwise, -1 for counter-clockwise, the way the plan opens
     * @param flips the ticks after {@code origin} at which the way turns round, ascending
     * @param origin the game time the plan starts
     */
    CommittedPlan(int firstSide, int[] flips, long origin) {
        this(firstSide, flips, origin, false);
    }

    /**
     * @param wall whether the plan runs along the nearest wall (MOVE-107) instead of round the wave's source
     */
    CommittedPlan(int firstSide, int[] flips, long origin, boolean wall) {
        this.firstSide = firstSide;
        this.flips = flips.clone();
        this.origin = origin;
        this.wall = wall;
    }

    /** Whether the plan runs along the nearest wall (MOVE-107). */
    boolean wall() {
        return wall;
    }

    /** The way the plan drives at {@code time}: +1 clockwise, -1 counter-clockwise. */
    int sideAt(long time) {
        long k = time - origin;
        int side = firstSide;
        for (int f : flips) if (k >= f) side = -side;
        return side;
    }

    /** The game time the plan starts. */
    long origin() {
        return origin;
    }

    /** How many reversals the plan holds. */
    int flipCount() {
        return flips.length;
    }

    /** The way the plan opens. */
    int firstSide() {
        return firstSide;
    }

    /** The ticks the plan reverses at, after its origin. */
    int[] flips() {
        return flips.clone();
    }

    /**
     * The family of plans from {@code origin}: each way, with no reversal, with one, and (when asked)
     * with two, the reversals on the {@link #GRID} and at least {@link #MIN_GAP} apart, none within
     * a grid step of the end of the horizon.
     *
     * @param horizon ticks until the wave reaches us
     * @param twoFlips whether plans with two reversals are in the family
     * @param origin the game time the plans start
     * @return the plans, steady ones first
     */
    static List<CommittedPlan> family(int horizon, boolean twoFlips, long origin) {
        return family(horizon, twoFlips, origin, false);
    }

    /** {@link #family(int, boolean, long)}, with each plan's wall twin as well when {@code withWall} (MOVE-107). */
    static List<CommittedPlan> family(int horizon, boolean twoFlips, long origin, boolean withWall) {
        List<CommittedPlan> plans = new ArrayList<>();
        for (int side : new int[] {-1, 1}) plans.add(new CommittedPlan(side, new int[0], origin));
        int last = horizon - GRID;
        for (int side : new int[] {-1, 1}) {
            for (int a = GRID; a <= last; a += GRID) {
                plans.add(new CommittedPlan(side, new int[] {a}, origin));
                if (!twoFlips) continue;
                for (int b = a + MIN_GAP; b <= last; b += GRID) {
                    plans.add(new CommittedPlan(side, new int[] {a, b}, origin));
                }
            }
        }
        if (withWall) {
            // The wall twins are priced on a coarser grid (WALL_GRID), a third of the candidates: the family's
            // price in turns is what the plan surf has to keep within.
            for (int side : new int[] {-1, 1}) plans.add(new CommittedPlan(side, new int[0], origin, true));
            for (int side : new int[] {-1, 1}) {
                for (int a = WALL_GRID; a <= last; a += WALL_GRID) {
                    plans.add(new CommittedPlan(side, new int[] {a}, origin, true));
                }
            }
        }
        return plans;
    }
}
