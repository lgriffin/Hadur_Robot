package hadur117.core.colony;

/**
 * COLONY-2: the colony's shared memory, the last {@code cap} outcomes with the situation each came in. A
 * newborn cell is taught from it, oldest first, so it starts with what the colony has seen in its niche.
 * COLONY-10: an outcome known only to lie outside a range is kept as that range.
 */
final class Episodes {

    private final int dims;
    private final int cap;
    private final float[] inputs;
    private final float[] gf;
    private final byte[] channel;
    /** For an {@link #ABSENT} episode, half the width of the range the outcome was ruled out of; else unused. */
    private final float[] half;
    /** The channel code of a truth known only to lie outside {@code gf} plus or minus {@code half}. */
    static final int ABSENT = 2;
    private int size;
    private int next;
    /** The guided cut's working sums, one per input and part, kept so a birth allocates nothing here. */
    private final double[] cutCount;
    private final double[] cutSums;
    private final double[] cutSquares;

    Episodes(int dims, int cap) {
        this.dims = dims;
        this.cap = cap;
        this.cutCount = new double[dims * CUTS];
        this.cutSums = new double[dims * CUTS];
        this.cutSquares = new double[dims * CUTS];
        this.inputs = new float[dims * cap];
        this.gf = new float[cap];
        this.channel = new byte[cap];
        this.half = new float[cap];
    }

    void add(double[] x, double outcome, int ch) {
        int at = next * dims;
        for (int d = 0; d < dims; d++) inputs[at + d] = (float) x[d];
        gf[next] = (float) outcome;
        channel[next] = (byte) ch;
        next = (next + 1) % cap;
        if (size < cap) size++;
    }

    /** Keeps a truth known only to lie outside {@code centre} plus or minus {@code halfWidth}. */
    void addAbsent(double[] x, double centre, double halfWidth) {
        half[next] = (float) halfWidth;
        add(x, centre, ABSENT);
    }

    int size() {
        return size;
    }

    /** The slot of the {@code i}-th episode kept, 0 the oldest. */
    private int slot(int i) {
        return size < cap ? i : (next + i) % cap;
    }

    /**
     * Teaches a cell every episode its receptor holds and its diet takes, oldest first; a truth that was only
     * ruled out of a range teaches a cell that learns from truth as {@link Cell#learnAbsent} does.
     *
     * @param prior the flat guess's worth of outcomes a belief is read with
     */
    void teach(Cell cell, double prior) {
        Genome g = cell.genome;
        for (int i = 0; i < size; i++) {
            int s = slot(i);
            boolean absent = channel[s] == ABSENT;
            if (!g.eats(absent ? Colony.TRUTH : channel[s])) continue;
            int at = s * dims;
            boolean held = true;
            for (int k = 0; k < g.dims.length; k++) {
                float v = inputs[at + g.dims[k]];
                if (v < g.lo[k] || v > g.hi[k]) {
                    held = false;
                    break;
                }
            }
            if (!held) continue;
            if (absent) cell.learnAbsent(gf[s] - half[s], gf[s] + half[s], prior);
            else cell.learn(gf[s]);
        }
    }

    /** The parts each input's range is cut into when a guided bound looks for the best place to cut. */
    private static final int CUTS = 8;

    /**
     * COLONY-4: where one more cut would most sharpen a receptor's outcomes. Over the newest {@code newest}
     * episodes that the genome's receptor holds and its diet takes, every input is cut at each eighth of its
     * range (a bounded input only inside its bound); the cut that leaves the least pooled variance of the
     * outcomes on its two sides, against the variance of all of them, wins, and the side the situation lies
     * on is the bound.
     *
     * @param g the genome whose receptor and diet choose the episodes
     * @param x the situation
     * @param newest how many of the newest episodes to read
     * @param least the fewest episodes each side of the cut must hold
     * @return {the input, the bound's low end, its high end, the share of the variance the cut removes}, or
     *     null when no cut removes any
     */
    double[] sharpest(Genome g, double[] x, int newest, int least) {
        int n = Math.min(newest, size);
        double[] count = cutCount;
        double[] sums = cutSums;
        double[] squares = cutSquares;
        java.util.Arrays.fill(count, 0.0);
        java.util.Arrays.fill(sums, 0.0);
        java.util.Arrays.fill(squares, 0.0);
        double all = 0;
        double sum = 0;
        double sq = 0;
        for (int i = size - n; i < size; i++) {
            int s = slot(i);
            // An outcome only ruled out of a range has no place to take a variance of.
            if (channel[s] == ABSENT || !g.eats(channel[s])) continue;
            int at = s * dims;
            boolean held = true;
            for (int k = 0; k < g.dims.length; k++) {
                float v = inputs[at + g.dims[k]];
                if (v < g.lo[k] || v > g.hi[k]) {
                    held = false;
                    break;
                }
            }
            if (!held) continue;
            double o = gf[s];
            all++;
            sum += o;
            sq += o * o;
            for (int d = 0; d < dims; d++) {
                int part = d * CUTS + Math.min(CUTS - 1, (int) (inputs[at + d] * CUTS));
                count[part]++;
                sums[part] += o;
                squares[part] += o * o;
            }
        }
        if (all < 2 * least) return null;
        double variance = sq / all - (sum / all) * (sum / all);
        if (!(variance > 1e-9)) return null;
        double[] best = null;
        double bestGain = 0;
        for (int d = 0; d < dims; d++) {
            double[] bound = g.bound(d);
            double low = bound == null ? 0.0 : bound[0];
            double high = bound == null ? 1.0 : bound[1];
            double a = 0;
            double as = 0;
            double aq = 0;
            for (int cut = 1; cut < CUTS; cut++) {
                int part = d * CUTS + cut - 1;
                a += count[part];
                as += sums[part];
                aq += squares[part];
                double at = (double) cut / CUTS;
                // A bounded input may be cut again, but only inside its bound and clear of its ends.
                if (at <= low + 0.02 || at >= high - 0.02) continue;
                double b = all - a;
                if (a < least || b < least) continue;
                double va = aq / a - (as / a) * (as / a);
                double vb = (sq - aq) / b - ((sum - as) / b) * ((sum - as) / b);
                double gain = 1.0 - (a * Math.max(0.0, va) + b * Math.max(0.0, vb)) / (all * variance);
                if (gain > bestGain) {
                    bestGain = gain;
                    best = x[d] <= at ? new double[] {d, low, at, gain} : new double[] {d, at, high, gain};
                }
            }
        }
        return best;
    }

    /** Copies the situation of the {@code i}-th episode kept (0 the oldest) into {@code out}. */
    void situation(int i, double[] out) {
        int at = slot(i) * dims;
        for (int d = 0; d < dims; d++) out[d] = inputs[at + d];
    }
}
