package hadur117.core.move;

/**
 * MOVE-98: learns in battle whether the enemy's gun aims by how long ago we last reversed.
 *
 * <p>Each enemy bullet whose heading we learn (it hit us, or met one of ours) gives a pair: our
 * scans since our last reversal when it was fired, capped at {@link #CAP}, and the guess factor
 * it was fired at. Once {@link #MIN_SAMPLES} pairs are in, the gun counts as reversal-timed while
 * their correlation is at least {@link #KEYED}. The data lasts the battle.</p>
 */
public final class ReversalTiming {

    /** Scans since reversal above which a run counts as long; the aim has levelled off by then. */
    static final int CAP = 90;
    /** Pairs needed before the gun can count as reversal-timed. */
    static final int MIN_SAMPLES = 15;
    /** The correlation at or above which the gun counts as reversal-timed. */
    static final double KEYED = 0.4;

    private int n;
    private double sx, sy, sxx, syy, sxy;

    /**
     * Adds one bullet.
     *
     * @param ticksSinceReversal our scans since reversal when it was fired
     * @param guessFactor the guess factor it was fired at
     */
    public void observe(long ticksSinceReversal, double guessFactor) {
        if (Double.isNaN(guessFactor) || Math.abs(guessFactor) > 1.5) return;
        double x = Math.min(ticksSinceReversal, CAP);
        n++;
        sx += x;
        sy += guessFactor;
        sxx += x * x;
        syy += guessFactor * guessFactor;
        sxy += x * guessFactor;
    }

    /** The pairs seen. */
    public int samples() {
        return n;
    }

    /** The correlation of guess factor on scans since reversal, 0 with too few pairs or no spread. */
    public double correlation() {
        if (n < 2) return 0;
        double vx = n * sxx - sx * sx;
        double vy = n * syy - sy * sy;
        if (vx <= 0 || vy <= 0) return 0;
        return (n * sxy - sx * sy) / Math.sqrt(vx * vy);
    }

    /** Whether the gun counts as reversal-timed. */
    public boolean keyed() {
        return n >= MIN_SAMPLES && correlation() >= KEYED;
    }
}
