package hadur117.core.move;

/**
 * START-1: a fixed starting belief about where an enemy bullet's guess factor lies, for the first rounds of a battle,
 * before the views have learned anything. Fitted on our own recorded shots of 19 other robots (guess factor of every
 * bullet that reached us, by distance band, smoothed); it holds no per-robot value. Plain values: no state.
 */
public final class StartPrior {
    static final double LO = -1.7;
    static final double HI = 1.7;
    static final int BINS = 68;
    private static final double WIDTH = (HI - LO) / BINS;
    /** The nearest distance, px, at which the prior applies. */
    public static final double MIN_DISTANCE = 300;
    private static final double SPLIT = 500;

    private static final float[] NEAR = {
        0.00031f, 0.00016f, 0.00000f, 0.00000f, 0.00000f, 0.00001f, 0.00002f, 0.00001f,
        0.00001f, 0.00002f, 0.00002f, 0.00002f, 0.00003f, 0.00006f, 0.00012f, 0.00025f,
        0.00052f, 0.00135f, 0.00357f, 0.00686f, 0.00962f, 0.01110f, 0.01172f, 0.01286f,
        0.01514f, 0.01768f, 0.02011f, 0.02238f, 0.02424f, 0.02557f, 0.02635f, 0.02663f,
        0.02791f, 0.03222f, 0.03495f, 0.03308f, 0.03248f, 0.03453f, 0.03694f, 0.03903f,
        0.03984f, 0.03961f, 0.03866f, 0.03724f, 0.03633f, 0.03562f, 0.03351f, 0.03034f,
        0.02870f, 0.03095f, 0.03804f, 0.04476f, 0.03689f, 0.01648f, 0.00349f, 0.00065f,
        0.00014f, 0.00008f, 0.00006f, 0.00005f, 0.00005f, 0.00004f, 0.00002f, 0.00001f,
        0.00001f, 0.00001f, 0.00018f, 0.00034f,
    };
    private static final float[] FAR = {
        0.00006f, 0.00003f, 0.00001f, 0.00001f, 0.00001f, 0.00001f, 0.00001f, 0.00002f,
        0.00002f, 0.00002f, 0.00002f, 0.00002f, 0.00004f, 0.00007f, 0.00011f, 0.00021f,
        0.00052f, 0.00160f, 0.00360f, 0.00543f, 0.00643f, 0.00716f, 0.00819f, 0.00974f,
        0.01196f, 0.01459f, 0.01768f, 0.02149f, 0.02535f, 0.02821f, 0.02948f, 0.02919f,
        0.02912f, 0.03516f, 0.04144f, 0.03791f, 0.03501f, 0.03738f, 0.03932f, 0.04094f,
        0.04197f, 0.04207f, 0.04112f, 0.03974f, 0.03922f, 0.03914f, 0.03694f, 0.03157f,
        0.02655f, 0.02619f, 0.03214f, 0.03851f, 0.03095f, 0.01236f, 0.00197f, 0.00062f,
        0.00035f, 0.00023f, 0.00017f, 0.00012f, 0.00009f, 0.00007f, 0.00006f, 0.00005f,
        0.00003f, 0.00004f, 0.00008f, 0.00010f,
    };

    private StartPrior() {
    }

    /**
     * The belief's mass inside a window of guess factors.
     *
     * @param distance enemy-to-target distance at the shot, px
     * @param low the window's low guess factor
     * @param high the window's high guess factor
     * @return the share of bullets expected in the window, 0 to 1
     */
    public static double mass(double distance, double low, double high) {
        float[] t = distance < SPLIT ? NEAR : FAR;
        double lo = Math.max(LO, low);
        double hi = Math.min(HI, high);
        if (!(hi > lo)) return 0;
        double sum = 0;
        int first = (int) Math.floor((lo - LO) / WIDTH);
        int last = Math.min(BINS - 1, (int) Math.floor((hi - LO) / WIDTH));
        for (int i = first; i <= last; i++) {
            double a = Math.max(lo, LO + i * WIDTH);
            double b = Math.min(hi, LO + (i + 1) * WIDTH);
            if (b > a) sum += t[i] * (b - a) / WIDTH;
        }
        return Math.min(1.0, sum);
    }

    /**
     * How much the prior counts in round {@code round} (counted from 0) when it fades over {@code rounds} rounds.
     *
     * @param round the round of the wave
     * @param rounds the rounds it fades over; 0 turns it off
     * @return a weight from 0 to 1
     */
    public static double weight(int round, int rounds) {
        if (rounds <= 0 || round >= rounds) return 0;
        return 1.0 - (double) round / rounds;
    }
}
