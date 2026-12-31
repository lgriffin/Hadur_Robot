package hadur117.core.colony;

/**
 * COLONY-1, COLONY-2: one agent of the colony. It has genes ({@link Genome}), a belief (where the target ends
 * up, as bins of guess factor, in the situations its receptor holds), wealth won on its bets, and a record of
 * how it has done lately. Nothing outside the colony changes a cell.
 */
public final class Cell {

    /** Past this the belief's working scale is folded back into its bins. */
    private static final double RESCALE = 1e100;

    final Genome genome;
    /** The cell's number, in birth order across the colony's life. */
    final int id;
    /** The round the cell was born in. */
    final int born;
    /** The belief's bins, in working units ({@link #scale} times real ones). */
    final double[] belief;
    /** The belief's total, in working units. */
    double total;
    /** Working units per real unit: it grows as the belief forgets, so forgetting touches no bin. */
    double scale = 1.0;
    /** What an old outcome counts for after one more, from the half-life gene. */
    final double keep;
    /** What the cell's bets have won; its weight in the colony's answer. */
    double wealth = 1.0;
    /** Rolling mean of the log of its payout over its awake peers' mean, on truth. */
    double income;
    /** The same on rehearsals; it counts towards breeding only. */
    double credit;
    /** Truth outcomes it was awake for, absences included. */
    int bets;
    /** Rehearsals it was awake for and learns from. */
    int rehearsals;
    /** The last round it is protected as an elder; -1 never. */
    int elderUntil = -1;
    boolean alive = true;

    Cell(Genome genome, int id, int born, int bins) {
        this.genome = genome;
        this.id = id;
        this.born = born;
        this.belief = new double[bins];
        this.keep = Double.isInfinite(genome.halfLife) ? 1.0 : Math.pow(0.5, 1.0 / genome.halfLife);
    }

    /** The belief as a distribution, kept until the cell next learns, and the flat share it was made with. */
    private float[] shape;
    private double shapePrior = Double.NaN;

    /** Adds one outcome to the belief, older ones fading by the half-life gene. */
    void learn(double gf) {
        shapePrior = Double.NaN;
        scale /= keep;
        Bins.bump(belief, gf, genome.width, scale);
        total += scale;
        fold();
    }

    /**
     * COLONY-10: adds one outcome known only to lie outside a range, a shot that missed a target of that
     * width. Its count is shared over the bins outside the range in proportion to what the belief (with
     * {@code prior} outcomes' worth of a flat guess mixed in) holds there: the step that fits a distribution
     * to outcomes of which some are seen and the rest only ruled out of a range. So the belief's mass on a
     * range comes to the share of the outcomes that fell in it, not the share of those seen. Older outcomes
     * fade as for {@link #learn}. Nothing when the belief leaves no room outside the range.
     */
    void learnAbsent(double lo, double hi, double prior) {
        int n = belief.length;
        float[] q = shape(prior);
        double outside = 1.0 - Bins.mass(q, 0, n, lo, hi);
        if (!(hi > lo) || !(outside > 1e-6)) return;
        double w = Bins.width(n);
        double from = (lo + 1.0) / w;
        double to = (hi + 1.0) / w;
        scale /= keep;
        double unit = scale / outside;
        for (int i = 0; i < n; i++) {
            double covered = Math.min(i + 1.0, to) - Math.max((double) i, from);
            if (covered < 1.0) belief[i] += unit * q[i] * (1.0 - Math.max(0.0, covered));
        }
        total += scale;
        shapePrior = Double.NaN;
        fold();
    }

    /** Folds the working scale back into the bins once it has grown large. */
    private void fold() {
        if (scale > RESCALE) {
            for (int i = 0; i < belief.length; i++) belief[i] /= scale;
            total /= scale;
            scale = 1.0;
        }
    }

    /**
     * The belief as a distribution: the bins over their total, with {@code prior} outcomes' worth of a flat
     * guess mixed in, so a cell that has seen little says little; then, for a cell whose trust gene is under
     * 1 (COLONY-10), that share of it with a flat guess for the rest. Worked out once after each outcome
     * learned and kept, since a tick reads it several times.
     */
    float[] shape(double prior) {
        if (shape != null && prior == shapePrior) return shape;
        int n = belief.length;
        if (shape == null) shape = new float[n];
        double per = 1.0 / scale;
        double over = 1.0 / (total * per + prior);
        double flat = prior / n;
        for (int i = 0; i < n; i++) shape[i] = (float) ((belief[i] * per + flat) * over);
        if (genome.trust < 1.0) {
            float rest = (float) ((1.0 - genome.trust) / n);
            float held = (float) genome.trust;
            for (int i = 0; i < n; i++) shape[i] = held * shape[i] + rest;
        }
        shapePrior = prior;
        return shape;
    }

    /** Copies {@link #shape} into {@code out} from {@code off}. */
    void density(float[] out, int off, double prior) {
        System.arraycopy(shape(prior), 0, out, off, belief.length);
    }

    /** The outcomes the belief holds, faded ones counting for their part. */
    public double seen() {
        return total / scale;
    }

    /** The cell's genes. */
    public Genome genome() {
        return genome;
    }

    /** The cell's wealth. */
    public double wealth() {
        return wealth;
    }

    /** The cell's number, in birth order. */
    public int id() {
        return id;
    }

    /** The round the cell was born in; 0 for the cells the colony starts with. */
    public int born() {
        return born;
    }

    /** Truth outcomes the cell was awake for. */
    public int bets() {
        return bets;
    }

    /** Whether the cell is protected as an elder in {@code round}. */
    public boolean elder(int round) {
        return elderUntil >= round;
    }

    /** What breeding picks on: recent earnings on truth plus, for a cell that learns from them, on rehearsals. */
    double fitness() {
        return income + credit;
    }
}
