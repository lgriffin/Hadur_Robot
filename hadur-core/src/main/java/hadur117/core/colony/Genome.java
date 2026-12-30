package hadur117.core.colony;

import java.util.Arrays;

/**
 * COLONY-1: a cell's genes. The receptor is a low and a high bound on a few of the inputs; the cell is awake
 * in a situation that lies inside every bound. The other genes are how long its belief remembers, how wide
 * it draws an outcome, which kinds of outcome it learns from, and how much of the outcomes it holds its
 * belief to speak for. Immutable.
 */
public final class Genome {

    /** A diet of rehearsals only. */
    public static final int REHEARSAL = 1;
    /** A diet of truth only. */
    public static final int TRUTH = 2;
    /** A diet of both. */
    public static final int BOTH = 3;

    /** The inputs the receptor bounds, in rising order. */
    final int[] dims;
    /** The low bound of each bounded input. */
    final double[] lo;
    /** The high bound of each bounded input. */
    final double[] hi;
    /** Outcomes learned until an old one counts half; infinity never forgets. */
    final double halfLife;
    /** The half-width, in guess factor, an outcome is drawn at. */
    final double width;
    /** Which outcomes teach the cell: {@link #REHEARSAL}, {@link #TRUTH} or {@link #BOTH}. */
    final int diet;
    /**
     * COLONY-10: how much of the outcomes the cell holds its belief to speak for, in (0, 1]: the rest it
     * takes to fall anywhere. 1 is the whole of them.
     */
    final double trust;

    Genome(int[] dims, double[] lo, double[] hi, double halfLife, double width, int diet) {
        this(dims, lo, hi, halfLife, width, diet, 1.0);
    }

    Genome(int[] dims, double[] lo, double[] hi, double halfLife, double width, int diet, double trust) {
        this.dims = dims;
        this.lo = lo;
        this.hi = hi;
        this.halfLife = halfLife;
        this.width = width;
        this.diet = diet;
        this.trust = trust;
    }

    /** These genes with another trust. */
    Genome withTrust(double other) {
        return other == trust ? this : new Genome(dims, lo, hi, halfLife, width, diet, other);
    }

    /** A genome with no bounds: awake everywhere. */
    static Genome open(double halfLife, double width, int diet) {
        return new Genome(new int[0], new double[0], new double[0], halfLife, width, diet);
    }

    /** A genome bounding one input. */
    static Genome on(int dim, double lo, double hi, double halfLife, double width, int diet) {
        return new Genome(new int[] {dim}, new double[] {lo}, new double[] {hi}, halfLife, width, diet);
    }

    /** Whether the receptor holds a situation. */
    public boolean holds(double[] x) {
        for (int i = 0; i < dims.length; i++) {
            double v = x[dims[i]];
            if (v < lo[i] || v > hi[i]) return false;
        }
        return true;
    }

    /** How many inputs the receptor bounds. */
    public int bounds() {
        return dims.length;
    }

    /** Whether outcomes of a channel (0 rehearsal, 1 truth) teach the cell. */
    public boolean eats(int channel) {
        return (diet & (1 << channel)) != 0;
    }

    /** COLONY-10: how much of the outcomes the cell holds its belief to speak for, in (0, 1]. */
    public double trust() {
        return trust;
    }

    /** The memory half-life in outcomes; infinity never forgets. */
    public double halfLife() {
        return halfLife;
    }

    /** The diet: {@link #REHEARSAL}, {@link #TRUTH} or {@link #BOTH}. */
    public int diet() {
        return diet;
    }

    /** The bound on input {@code dim} as {low, high}, or null when the receptor leaves it open. */
    public double[] bound(int dim) {
        int i = Arrays.binarySearch(dims, dim);
        return i < 0 ? null : new double[] {lo[i], hi[i]};
    }

    /** The genes as one line, bounds to two places: equal genomes give equal lines. */
    public String describe(String[] names) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < dims.length; i++) {
            if (i > 0) sb.append('+');
            sb.append(names == null ? "x" + dims[i] : names[dims[i]]).append('[')
                .append(Math.round(lo[i] * 100)).append(':').append(Math.round(hi[i] * 100)).append(']');
        }
        if (dims.length == 0) sb.append("any");
        sb.append(" h=").append(Double.isInfinite(halfLife) ? "inf" : String.valueOf(Math.round(halfLife)));
        sb.append(" w=").append(Math.round(width * 1000));
        sb.append(diet == REHEARSAL ? " rehearsal" : diet == TRUTH ? " truth" : " both");
        if (trust != 1.0) sb.append(" t=").append(Math.round(trust * 1000));
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Genome)) return false;
        Genome g = (Genome) o;
        return diet == g.diet && Double.compare(halfLife, g.halfLife) == 0 && Double.compare(width, g.width) == 0
            && Double.compare(trust, g.trust) == 0
            && Arrays.equals(dims, g.dims) && Arrays.equals(lo, g.lo) && Arrays.equals(hi, g.hi);
    }

    @Override
    public int hashCode() {
        int h = Arrays.hashCode(dims);
        h = 31 * h + Arrays.hashCode(lo);
        h = 31 * h + Arrays.hashCode(hi);
        h = 31 * h + Double.hashCode(halfLife);
        h = 31 * h + Double.hashCode(width);
        h = 31 * h + Double.hashCode(trust);
        return 31 * h + diet;
    }
}
