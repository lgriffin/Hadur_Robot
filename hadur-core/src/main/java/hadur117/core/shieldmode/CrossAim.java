package hadur117.core.shieldmode;

/**
 * SHIELD-42: which head-on guess an enemy's bullets follow, read from how tightly each guess's
 * recent errors bunch.
 *
 * <p>Every enemy bullet whose true heading becomes known (it hit us, or our bullet met it) gives
 * each of the {@link #CANDIDATES} guesses an error, the true heading less the guess. A gun that
 * aims by one of the guesses leaves that guess's errors on one value, to the engine's last bits,
 * whether the value is zero or a fixed offset; the other guesses' errors wander with the
 * geometry of each shot. So the guess to trust is the one whose kept errors hold the largest
 * bunch no wider than {@link #BUNCH} from end to end, and the heading to plan against is that guess plus
 * the bunch's centre. A bunch on zero is taken before an equal one elsewhere, and equal bunches
 * go to the tighter one, then to the earlier guess. With nothing learned the first guess stands
 * with no offset.</p>
 *
 * <p>Battle state: bounded at {@link #KEPT} errors a guess (RES-2), deterministic (CORE-2).</p>
 */
final class CrossAim {

    /** The head-on guesses a wave carries. */
    static final int CANDIDATES = 4;
    /** The errors kept for each guess. */
    static final int KEPT = 48;
    /** The widest a bunch of errors may be from end to end, radians. */
    static final double BUNCH = 4e-5;

    private final double[][] errors = new double[CANDIDATES][KEPT];
    private int size;
    private int next;
    private int pick;
    private double offset;
    private int bunch;
    /** SHIELD-51: the guess trusted, with no offset, until two or more bullets bunch on one; -1 for none. */
    private int prior = -1;

    /**
     * One enemy bullet's true heading against each guess.
     *
     * @param guesses the wave's guessed headings, radians, {@link #CANDIDATES} of them
     * @param heading the bullet's true heading, radians
     */
    void add(double[] guesses, double heading) {
        for (int c = 0; c < CANDIDATES; c++) {
            errors[c][next] = hadur117.core.physics.Angles.normalRelativeAngle(heading - guesses[c]);
        }
        next = (next + 1) % KEPT;
        if (size < KEPT) size++;
        refit();
    }

    /**
     * SHIELD-51: the guess to trust, with no offset, until two or more of the enemy's bullets bunch
     * on one guess's error.
     *
     * @param c the guess, from 0
     */
    void prior(int c) {
        prior = c;
        if (bunch < 2) {
            pick = c;
            offset = 0;
        }
    }

    /** The guess trusted now, from 0. */
    int pick() {
        return pick;
    }

    /** The offset added to the trusted guess, radians. */
    double offset() {
        return offset;
    }

    /** How many kept errors of the trusted guess lie in its bunch; 0 with nothing learned. */
    int bunch() {
        return bunch;
    }

    /** How many bullets are kept. */
    int size() {
        return size;
    }

    /**
     * The heading to plan against for a wave.
     *
     * @param guesses the wave's guessed headings
     * @return the trusted guess plus its offset, radians
     */
    double heading(double[] guesses) {
        return guesses[pick] + offset;
    }

    private void refit() {
        int bestCount = 0;
        double bestSpread = Double.POSITIVE_INFINITY;
        double[] sorted = new double[size];
        for (int c = 0; c < CANDIDATES; c++) {
            System.arraycopy(errors[c], 0, sorted, 0, size);
            java.util.Arrays.sort(sorted);
            // The bunch on zero first: a plain head-on gun needs no offset.
            int count = 0;
            double spread = 0;
            for (int j = 0; j < size; j++) {
                if (Math.abs(sorted[j]) <= BUNCH / 2) {
                    count++;
                    spread += Math.abs(sorted[j]);
                }
            }
            if (count > 0) spread /= count;
            double centre = 0;
            // Every window of sorted errors no wider than BUNCH from end to end; a larger one wins,
            // and of equal ones off zero the tighter.
            boolean onZero = count > 0;
            for (int lo = 0, hi = 0; lo < size; lo++) {
                if (hi < lo) hi = lo;
                while (hi + 1 < size && sorted[hi + 1] - sorted[lo] <= BUNCH) hi++;
                int n = hi - lo + 1;
                if (n < count || (n == count && onZero)) continue;
                double sum = 0;
                for (int j = lo; j <= hi; j++) sum += sorted[j];
                double mean = sum / n;
                double dev = 0;
                for (int j = lo; j <= hi; j++) dev += Math.abs(sorted[j] - mean);
                dev /= n;
                if (n == count && dev >= spread) continue;
                count = n;
                centre = mean;
                spread = dev;
                onZero = false;
            }
            if (count > bestCount || (count == bestCount && count > 0 && spread < bestSpread - 1e-12)) {
                bestCount = count;
                bestSpread = spread;
                pick = c;
                offset = centre;
            }
        }
        bunch = bestCount;
        if (prior >= 0 && bestCount < 2) {
            pick = prior;
            offset = 0;
        }
    }
}
