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
 * bunch within {@link #BUNCH} of each other, and the heading to plan against is that guess plus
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
    /** How close two errors lie to count as one bunch, radians. */
    static final double BUNCH = 4e-5;

    private final double[][] errors = new double[CANDIDATES][KEPT];
    private int size;
    private int next;
    private int pick;
    private double offset;
    private int bunch;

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
        for (int c = 0; c < CANDIDATES; c++) {
            double[] e = errors[c];
            // The bunch on zero first: a plain head-on gun needs no offset.
            int count = 0;
            double sum = 0;
            double spread = 0;
            for (int j = 0; j < size; j++) {
                if (Math.abs(e[j]) <= BUNCH) {
                    count++;
                    spread += Math.abs(e[j]);
                }
            }
            double centre = 0;
            for (int i = 0; i < size; i++) {
                int n = 0;
                sum = 0;
                for (int j = 0; j < size; j++) {
                    if (Math.abs(e[j] - e[i]) <= BUNCH) {
                        n++;
                        sum += e[j];
                    }
                }
                if (n <= count) continue;
                double mean = sum / n;
                double dev = 0;
                for (int j = 0; j < size; j++) {
                    if (Math.abs(e[j] - e[i]) <= BUNCH) dev += Math.abs(e[j] - mean);
                }
                count = n;
                centre = mean;
                spread = dev;
            }
            double meanSpread = count == 0 ? Double.POSITIVE_INFINITY : spread / count;
            if (count > bestCount || (count == bestCount && count > 0 && meanSpread < bestSpread - 1e-12)) {
                bestCount = count;
                bestSpread = meanSpread;
                pick = c;
                offset = centre;
            }
        }
        bunch = bestCount;
    }
}
