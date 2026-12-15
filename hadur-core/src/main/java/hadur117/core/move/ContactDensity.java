package hadur117.core.move;

/**
 * RAM-35: where a close-range robot's bullets cross us, learned in the battle: a guess-factor histogram on the classic
 * scale (the bullet's offset from the head-on angle over the escape angle, signed by the way we were going), in three
 * distance bands, fed by the bullets that hit us or met ours.
 *
 * <p>The rammers with a pattern gun fire where they have found us, not at one simple aim, so the escape prices a
 * path where the bullet crosses it by how thick this density is there. Pure and bounded; no clock, no randomness.</p>
 */
public final class ContactDensity {

    /** Guess-factor bins over [-1, 1]. */
    static final int BINS = 21;
    /** Distance bands' upper edges, px; the last band is everything further. */
    static final double[] EDGES = {100.0, 200.0};
    /** The kernel's width, in bins. */
    static final double SIGMA = 1.5;
    /** Observations (all bands) before the density speaks. */
    static final int MIN_READ = 6;
    /** Uniform weight each bin starts with, so a thin read leans flat. */
    static final double PRIOR = 0.5;
    /** The most the density's ratio to uniform counts for. */
    static final double CAP = 3.0;

    /** Lateral speed at fire, px/tick, from which a shot is read in the fast segment (when segmenting by our speed). */
    static final double FAST = 4.0;

    private final boolean bySpeed;
    private final double[][] mass;
    private final double[] total;
    private int read;
    /** RAM-38: when true the density is the hit rate per visit, not the share of hits. */
    private boolean rate;
    private final double[][] visits;
    private final double[] visitTotal;

    /** @param bySpeed whether each range band is split by our lateral speed at fire (fast or slow) */
    public ContactDensity(boolean bySpeed) {
        this.bySpeed = bySpeed;
        int n = (EDGES.length + 1) * (bySpeed ? 2 : 1);
        mass = new double[n][BINS];
        total = new double[n];
        visits = new double[n][BINS];
        visitTotal = new double[n];
    }

    /** RAM-38: reads the density as hits per visit (needs {@link #visit} calls for the waves that missed). */
    public void setRate(boolean on) {
        rate = on;
    }

    /** RAM-38: a bullet passed us at this guess factor without hitting: a visit with no hit. */
    public void visit(double gf, double distance, double lateral) {
        if (Double.isNaN(gf)) return;
        addVisit(segment(distance, lateral), gf);
    }

    private void addVisit(int b, double gf) {
        double at = (Math.max(-1.0, Math.min(1.0, gf)) + 1.0) * 0.5 * (BINS - 1);
        for (int i = 0; i < BINS; i++) {
            double d = (i - at) / SIGMA;
            double w = Math.exp(-0.5 * d * d);
            visits[b][i] += w;
            visitTotal[b] += w;
        }
    }

    public ContactDensity() {
        this(false);
    }

    private int segment(double distance, double lateral) {
        int b = band(distance);
        return bySpeed ? 2 * b + (Math.abs(lateral) >= FAST ? 1 : 0) : b;
    }

    private static int band(double distance) {
        int b = 0;
        while (b < EDGES.length && distance >= EDGES[b]) b++;
        return b;
    }

    /**
     * One bullet's crossing read.
     *
     * @param gf its guess factor, clamped to [-1, 1]
     * @param distance the range it was fired from, px
     */
    public void observe(double gf, double distance) {
        observe(gf, distance, 0.0);
    }

    /**
     * One bullet's crossing read, with our lateral speed when it was fired (used when segmenting by speed).
     */
    public void observe(double gf, double distance, double lateral) {
        if (Double.isNaN(gf)) return;
        int b = segment(distance, lateral);
        double at = (Math.max(-1.0, Math.min(1.0, gf)) + 1.0) * 0.5 * (BINS - 1);
        for (int i = 0; i < BINS; i++) {
            double d = (i - at) / SIGMA;
            double w = Math.exp(-0.5 * d * d);
            mass[b][i] += w;
            total[b] += w;
        }
        if (rate) addVisit(b, gf);
        read++;
    }

    /** Whether enough bullets are read for the density to speak. */
    public boolean ready() {
        return read >= MIN_READ;
    }

    /**
     * The density where a bullet crosses, as a multiple of a flat one, in [0, {@link #CAP}].
     *
     * @param gf the guess factor the path crosses at
     * @param distance the range the bullet was fired from
     */
    public double weight(double gf, double distance) {
        return weight(gf, distance, 0.0);
    }

    /** As {@link #weight(double, double)}, in the segment of our lateral speed at fire. */
    public double weight(double gf, double distance, double lateral) {
        int b = segment(distance, lateral);
        double at = (Math.max(-1.0, Math.min(1.0, gf)) + 1.0) * 0.5 * (BINS - 1);
        int i = (int) Math.round(at);
        if (rate) {
            double hr = (total[b] + 1.0) / (visitTotal[b] + 1.0 * BINS);
            double r = (mass[b][i] + hr) / (visits[b][i] + 1.0);
            return Math.min(CAP, r / hr);
        }
        double flatTotal = total[b] + PRIOR * BINS;
        double w = (mass[b][i] + PRIOR) / flatTotal * BINS;
        return Math.min(CAP, w);
    }
}
