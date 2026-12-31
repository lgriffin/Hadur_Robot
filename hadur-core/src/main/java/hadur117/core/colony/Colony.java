package hadur117.core.colony;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

/**
 * COLONY-1 to COLONY-5: a population of cells that predicts an outcome (a guess factor) from a situation
 * (numbers in [0, 1]) and changes its own make-up as it goes.
 *
 * <p>A cell is awake in the situations its receptor holds. When a situation is opened, each awake cell's
 * belief is copied ({@link #open}); the colony's answer is the awake beliefs summed by wealth
 * ({@link #mixture}). When the outcome is known, the copies are paid ({@link #settle}): on truth the awake
 * cells' wealth is shared out again in proportion to what each had put on the outcome, so wealth is kept
 * among them and a cell gains only by beating its awake peers; on a rehearsal the same comparison only
 * feeds the breeding record. Then every cell that holds the situation learns the outcome ({@link #learn}).</p>
 *
 * <p>The make-up changes three ways. Every few opened situations, up to a round's allowance, two awake cells
 * breed a child whose receptor still holds that situation, taught from the shared memory before it bets, and
 * the weakest removable cell makes room. At each round's start the richest cells become elders and a few
 * cells with random receptors arrive. And when the colony's own score has dropped against its long average,
 * the next round may breed twice as many and takes more arrivals.</p>
 *
 * <p>Every draw comes from the colony's own seeded sequence (RES-6), so the same outcomes in the same order
 * breed the same cells.</p>
 */
public final class Colony {

    /** The channel of a rehearsal: dense, teaches, counts towards breeding only. */
    public static final int REHEARSAL = 0;
    /** The channel of truth: sparse, teaches, pays wealth. */
    public static final int TRUTH = 1;

    /** The memory half-lives a mutation steps through; infinity never forgets. */
    private static final double[] LIVES = {16, 32, 64, 128, 256, 512, 1024, 2048, Double.POSITIVE_INFINITY};
    /** The memory half-lives of the cells the colony starts with. */
    private static final double[] FIRST_LIVES = {32, 256, Double.POSITIVE_INFINITY};
    /** The memory half-lives an arriving cell may have. */
    private static final double[] ARRIVAL_LIVES = {32, 128, 512, Double.POSITIVE_INFINITY};
    /** The kernel half-widths an arriving cell may have. */
    private static final double[] ARRIVAL_WIDTHS = {0.04, 0.08, 0.15};
    /** The kernel half-width of the cells the colony starts with. */
    private static final double FIRST_WIDTH = 0.08;
    /** The narrowest and widest kernel a mutation may reach. */
    private static final double MIN_WIDTH = 0.02, MAX_WIDTH = 0.3;
    /** COLONY-10: the least a trust gene may fall to. */
    private static final double MIN_TRUST = 1.0 / 16.0;
    /** The narrowest bound a receptor may have, each side of the situation. */
    private static final double MIN_REACH = 0.02;
    /** A guided bound's test: the fewest episodes each side of a cut. */
    private static final int GUIDE_LEAST = 8;
    /** The least share of the variance a cut must remove for a guided bound to go there. */
    private static final double GUIDE_GAIN = 0.03;
    /** The rates of the colony's own short and long score. */
    private static final double FAST_RATE = 1.0 / 20.0, SLOW_RATE = 1.0 / 200.0;
    /** Truth outcomes before the stress test reads the two scores. */
    private static final int STRESS_MIN = 100;
    /** Richest first. */
    private static final Comparator<Cell> BY_WEALTH = (a, b) -> Double.compare(b.wealth, a.wealth);

    /** The colony's numbers. All are hand-set; none is fitted to any robot. */
    public static final class Settings {
        /** Bins of guess factor in a belief. */
        public int bins = 61;
        /** The most cells alive at once. */
        public int cells = 128;
        /** The most cells awake in one situation, the richest first. */
        public int awake = 64;
        /** Outcomes the shared memory keeps. */
        public int memory = 4096;
        /** The diets a cell may have; the cells the colony starts with take them in this order. */
        public int[] diets = {Genome.BOTH, Genome.TRUTH};
        /** The power a payout is raised to: 1 is Bayes' rule, less trusts one outcome less. */
        public double pay = 0.6;
        /** The share of every payout handed back equally among the awake cells. */
        public double tax = 0.01;
        /** COLONY-10: the tax on the payout for a truth that was only ruled out of a range; such truths are many and each says little. */
        public double absentTax = 0.001;
        /** What one more outcome counts for in a cell's rolling records of its payouts. */
        public double record = 1.0 / 30.0;
        /**
         * COLONY-10: the trust genes the colony's first cells and its arrivals carry, a list for each of
         * {@code diets}: the first cells of a diet take its list's values in turn, an arrival one drawn from
         * it. Null is 1 for all.
         */
        public double[][] trusts;
        /** COLONY-10: the part of the changes to a cell's kernel that change its trust instead (halved or doubled, held to a sixteenth and 1); 0 never. */
        public double trustOdds;
        /** The least a cell is taken to have put on an outcome, as a share of a flat guess. */
        public double floor = 0.05;
        /** Outcomes' worth of a flat guess mixed into every belief. */
        public double prior = 2.0;
        /** One birth per this many opened situations, until the round's births are used up. */
        public int birthEvery = 12;
        /** The most births in one round, usually and under stress: a round is a generation, however long it runs. */
        public int roundBirths = 32, stressBirths = 64;
        /** Outcomes a cell is awake for before it may breed or be removed. */
        public int grace = 30;
        /** The share of its wealth a parent hands its child. */
        public double childShare = 0.25;
        /** How many of the richest cells become elders at a round's start, and for how many rounds. */
        public int elders = 8, elderRounds = 3;
        /** Cells with random receptors arriving at a round's start, usually and under stress. */
        public int immigrants = 4, stressImmigrants = 12;
        /** How far the colony's short score must fall under its long one, in nats, to call stress. */
        public double stressDrop = 0.15;
        /** The most inputs a receptor may bound. */
        public int maxBounds = 4;
        /** What each bound costs a cell's record, in nats: a bound must earn its keep. */
        public double boundCost = 0.02;
        /** How often a new bound goes on the input the shared memory says sharpens most, not on a drawn one. */
        public double guided = 0.7;
        /** The newest episodes of the shared memory a guided bound reads. */
        public int guideDepth = 1024;
        /** The start of the colony's sequence of draws. */
        public long seed = 0x5EEDC0107EL;
    }

    /** An opened situation: the awake cells and a copy of each one's belief as it stood. */
    public static final class Ticket {
        private double[] x;
        private Cell[] cells;
        private double[] w0;
        private float[] block;
        private int n;

        /** How many cells were awake. */
        public int awake() {
            return n;
        }
    }

    private final Settings s;
    private final String[] names;
    private final int dims;
    private final List<Cell> cells = new ArrayList<>();
    private final Episodes memory;
    private final ArrayDeque<Ticket> pool = new ArrayDeque<>();
    private final Cell[] scratch;
    private final double[] scratchMass;
    private final double[] scratchX;
    private final int[] scratchIndex;
    private final int firstCells;
    private long rng;
    private int nextId;
    private int round;
    private boolean started;
    private long opened;
    private int birthsAllowed;
    private int roundBirths;
    private int births;
    private int deaths;
    private int arrivals;
    private int truths;
    private int absences;
    private double fast;
    private double slow;
    private boolean stressed;
    private long version;

    /**
     * A colony over the named inputs, holding the cells every colony starts with: for each diet three cells
     * awake everywhere (a short, a middling and an endless memory), then, while they fit in four fifths of
     * the room, three cells on each input (its low, middle and high third).
     *
     * @param names the inputs' names, one per dimension of a situation
     * @param settings the colony's numbers
     */
    public Colony(String[] names, Settings settings) {
        this.s = settings;
        this.names = names.clone();
        this.dims = names.length;
        this.memory = new Episodes(dims, s.memory);
        this.scratch = new Cell[s.cells];
        this.scratchMass = new double[s.cells];
        this.scratchX = new double[dims];
        this.scratchIndex = new int[s.cells];
        this.rng = s.seed;
        this.birthsAllowed = s.roundBirths;
        int[] made = new int[s.diets.length];
        for (int k = 0; k < s.diets.length; k++) {
            int diet = s.diets[k];
            for (double life : FIRST_LIVES) add(Genome.open(life, FIRST_WIDTH, diet).withTrust(trustInTurn(k, made[k]++)));
        }
        for (int k = 0; k < s.diets.length; k++) {
            int diet = s.diets[k];
            if (cells.size() + 3 * dims > 0.8 * s.cells) break;
            for (int d = 0; d < dims; d++) {
                add(Genome.on(d, 0.0, 0.34, 256, FIRST_WIDTH, diet).withTrust(trustInTurn(k, made[k]++)));
                add(Genome.on(d, 0.33, 0.67, 256, FIRST_WIDTH, diet).withTrust(trustInTurn(k, made[k]++)));
                add(Genome.on(d, 0.66, 1.0, 256, FIRST_WIDTH, diet).withTrust(trustInTurn(k, made[k]++)));
            }
        }
        this.firstCells = cells.size();
    }

    /** COLONY-10: the trust the {@code n}-th first cell of the {@code k}-th diet carries: its list's values in turn. */
    private double trustInTurn(int k, int n) {
        if (s.trusts == null || k >= s.trusts.length || s.trusts[k].length == 0) return 1.0;
        return s.trusts[k][n % s.trusts[k].length];
    }

    /** COLONY-10: a trust for a cell that arrives in a diet or changes to it: one drawn from the diet's list (no draw for a list of one). */
    private double trustDrawn(int diet) {
        if (s.trusts == null) return 1.0;
        int k = indexOf(s.diets, diet);
        if (k >= s.trusts.length || s.trusts[k].length == 0) return 1.0;
        return s.trusts[k].length == 1 ? s.trusts[k][0] : s.trusts[k][draw(s.trusts[k].length)];
    }

    /**
     * COLONY-10: of the wealth the cells awake on a ticket held when it was opened, the share held by cells
     * of one diet, each cell's wealth counted at its trust gene.
     *
     * @param t the ticket
     * @param diet {@link Genome#REHEARSAL}, {@link Genome#TRUTH} or {@link Genome#BOTH}
     * @return the share, in [0, 1]; 0 when no cell was awake
     */
    public double trusted(Ticket t, int diet) {
        double all = 0;
        double held = 0;
        for (int i = 0; i < t.n; i++) {
            all += t.w0[i];
            if (t.cells[i].genome.diet == diet) held += t.w0[i] * t.cells[i].genome.trust;
        }
        return all > 0 ? held / all : 0.0;
    }

    private Cell add(Genome g) {
        Cell c = new Cell(g, nextId++, round, s.bins);
        cells.add(c);
        return c;
    }

    // ---- a wave's life ----

    /**
     * Opens a situation: wakes the cells whose receptors hold it (the richest {@code awake} of them) and
     * copies each one's belief. Every {@code birthEvery}-th call also breeds one child in this situation
     * while the round has births left, after the copies are taken, so the child is not among them.
     *
     * @param x the situation, one number per input; each is held to [0, 1]
     * @return the ticket to read the answer from and to settle when the outcome is known
     */
    public Ticket open(double[] x) {
        Ticket t = pool.isEmpty() ? newTicket() : pool.pop();
        for (int d = 0; d < dims; d++) t.x[d] = (float) Senses.unit(x[d]);
        int n = 0;
        for (Cell c : cells) {
            if (c.genome.holds(t.x)) scratch[n++] = c;
        }
        if (n > s.awake) {
            Arrays.sort(scratch, 0, n, BY_WEALTH);
            n = s.awake;
        }
        for (int i = 0; i < n; i++) {
            Cell c = scratch[i];
            t.cells[i] = c;
            t.w0[i] = c.wealth;
            c.density(t.block, i * s.bins, s.prior);
        }
        t.n = n;
        if (++opened % s.birthEvery == 0 && roundBirths < birthsAllowed) breed(t);
        return t;
    }

    private Ticket newTicket() {
        Ticket t = new Ticket();
        t.x = new double[dims];
        t.cells = new Cell[s.awake];
        t.w0 = new double[s.awake];
        t.block = new float[s.awake * s.bins];
        return t;
    }

    /** Hands a ticket back once nothing more will be settled on it. */
    public void release(Ticket t) {
        if (t == null) return;
        Arrays.fill(t.cells, 0, t.n, null);
        t.n = 0;
        pool.push(t);
    }

    /**
     * The colony's answer on a ticket: the copied beliefs summed by the cells' wealth now, as a distribution
     * over the bins. Flat when no cell was awake.
     *
     * @param t the ticket
     * @param out {@code bins} values, written
     */
    public void mixture(Ticket t, double[] out) {
        Arrays.fill(out, 0, s.bins, 0.0);
        double weight = 0;
        for (int i = 0; i < t.n; i++) {
            Cell c = t.cells[i];
            if (!c.alive) continue;
            double w = c.wealth;
            int at = i * s.bins;
            for (int b = 0; b < s.bins; b++) out[b] += w * t.block[at + b];
            weight += w;
        }
        flatOrScale(out, weight);
    }

    /**
     * COLONY-6: the colony's answer on a ticket as an agreement and not a sum: the weighted geometric mean of the
     * copied beliefs of the {@code voices} richest awake cells, the weights their shares of those cells'
     * wealth, scaled to a distribution. Where the sum keeps every cell's bump, the agreement keeps what the
     * cells do not rule out between them, which is how two cells that each bound one input stand in for a
     * cell that bounds both. Flat when no cell was awake.
     *
     * @param t the ticket
     * @param voices the most cells that speak, richest first
     * @param out {@code bins} values, written
     */
    public void agreement(Ticket t, int voices, double[] out) {
        int n = 0;
        for (int i = 0; i < t.n; i++) {
            if (t.cells[i].alive) scratchIndex[n++] = i;
        }
        // The richest few: a partial selection sort, since voices is small.
        int k = Math.min(voices, n);
        double weight = 0;
        for (int a = 0; a < k; a++) {
            int best = a;
            for (int b = a + 1; b < n; b++) {
                if (t.cells[scratchIndex[b]].wealth > t.cells[scratchIndex[best]].wealth) best = b;
            }
            int swap = scratchIndex[a];
            scratchIndex[a] = scratchIndex[best];
            scratchIndex[best] = swap;
            weight += t.cells[scratchIndex[a]].wealth;
        }
        if (k == 0 || !(weight > 0)) {
            Arrays.fill(out, 0, s.bins, 1.0 / s.bins);
            return;
        }
        Arrays.fill(out, 0, s.bins, 0.0);
        for (int a = 0; a < k; a++) {
            int i = scratchIndex[a];
            double w = t.cells[i].wealth / weight;
            int at = i * s.bins;
            for (int b = 0; b < s.bins; b++) out[b] += w * Math.log(Math.max(t.block[at + b], 1e-12f));
        }
        double sum = 0;
        for (int b = 0; b < s.bins; b++) {
            out[b] = Math.exp(out[b]);
            sum += out[b];
        }
        flatOrScale(out, sum);
    }

    /**
     * The colony's answer for a situation as the cells believe now, with no ticket: for a price that is read
     * again and again while a wave flies.
     *
     * @param x the situation
     * @param out {@code bins} values, written
     * @return how many cells were awake
     */
    public int believe(double[] x, double[] out) {
        for (int d = 0; d < dims; d++) scratchX[d] = (float) Senses.unit(x[d]);
        Arrays.fill(out, 0, s.bins, 0.0);
        double weight = 0;
        int n = 0;
        for (Cell c : cells) {
            if (!c.genome.holds(scratchX)) continue;
            float[] shape = c.shape(s.prior);
            double w = c.wealth;
            for (int b = 0; b < s.bins; b++) out[b] += w * shape[b];
            weight += w;
            n++;
        }
        flatOrScale(out, weight);
        return n;
    }

    private void flatOrScale(double[] out, double weight) {
        if (weight > 0) {
            for (int b = 0; b < s.bins; b++) out[b] /= weight;
        } else {
            Arrays.fill(out, 0, s.bins, 1.0 / s.bins);
        }
    }

    /**
     * Pays a ticket for an outcome that lay between two guess factors. On {@link #TRUTH} the awake cells'
     * wealth is shared out again in proportion to the mass each copy had put on the range (raised to
     * {@code pay}, never under {@code floor} of a flat guess), the tax is handed back, and each cell's income
     * record moves. On {@link #REHEARSAL} only the breeding credit of the cells that learn from rehearsals
     * moves. A ticket may be settled more than once.
     *
     * @param t the ticket
     * @param a one end of the range the outcome covered
     * @param b the other end
     * @param channel {@link #REHEARSAL} or {@link #TRUTH}
     * @return the mass the colony's answer put on the range when the ticket was opened; 0 for an empty range
     */
    public double settle(Ticket t, double a, double b, int channel) {
        return settle(t, a, b, channel, false);
    }

    /**
     * The mass the colony's answer put on a range when a ticket was opened: the copied beliefs summed by the
     * cells' wealth as it stood then. Reads only; a flat guess's mass when no cell was awake.
     *
     * @param t the ticket
     * @param a one end of the range
     * @param b the other end
     * @return the mass; 0 for an empty range
     */
    public double massAtOpening(Ticket t, double a, double b) {
        double lo = Bins.clamp(Math.min(a, b));
        double hi = Bins.clamp(Math.max(a, b));
        double flat = (hi - lo) / 2.0;
        if (!(flat > 0)) return 0.0;
        double answer = 0;
        double weight = 0;
        for (int i = 0; i < t.n; i++) {
            answer += t.w0[i] * Bins.mass(t.block, i * s.bins, s.bins, lo, hi);
            weight += t.w0[i];
        }
        return weight > 0 ? answer / weight : flat;
    }

    /**
     * COLONY-10: pays a ticket for a truth that did not lie between two guess factors: a shot that missed a
     * target of that width. The awake cells' wealth is shared out again in proportion to the mass each copy
     * had left outside the range (raised to {@code pay}, never under {@code floor}), {@code absentTax} is
     * handed back, and each cell's income record moves. A cell that had put much on a range the outcome
     * kept out of so loses to one that had put little there.
     *
     * @param t the ticket
     * @param a one end of the range the outcome was not in
     * @param b the other end
     * @return the mass the colony's answer put on the range when the ticket was opened; 0 for an empty range
     */
    public double settleAbsent(Ticket t, double a, double b) {
        return settle(t, a, b, TRUTH, true);
    }

    private double settle(Ticket t, double a, double b, int channel, boolean absent) {
        double lo = Bins.clamp(Math.min(a, b));
        double hi = Bins.clamp(Math.max(a, b));
        double flat = (hi - lo) / 2.0;
        if (!(flat > 0) || t.n == 0) return flat > 0 ? flat : 0.0;
        double least = absent ? s.floor : s.floor * flat;
        double answer = 0;
        double answerWeight = 0;
        double weight = 0;
        double paid = 0;
        int k = 0;
        for (int i = 0; i < t.n; i++) {
            double m = Bins.mass(t.block, i * s.bins, s.bins, lo, hi);
            answer += t.w0[i] * m;
            answerWeight += t.w0[i];
            Cell c = t.cells[i];
            scratchMass[i] = Double.NaN;
            if (!c.alive || (channel == REHEARSAL && !c.genome.eats(REHEARSAL))) continue;
            double l = Math.pow(Math.max(absent ? 1.0 - m : m, least), s.pay);
            scratchMass[i] = l;
            weight += c.wealth;
            paid += c.wealth * l;
            k++;
        }
        double mass = answerWeight > 0 ? answer / answerWeight : flat;
        if (k == 0 || !(weight > 0) || !(paid > 0)) return mass;
        double mean = paid / weight;
        double tax = absent ? s.absentTax : s.tax;
        for (int i = 0; i < t.n; i++) {
            double l = scratchMass[i];
            if (Double.isNaN(l)) continue;
            Cell c = t.cells[i];
            double gain = Math.log(l / mean);
            if (channel == TRUTH) {
                c.wealth = (1.0 - tax) * c.wealth * l / mean + tax * weight / k;
                c.income += s.record * (gain - c.income);
                c.bets++;
            } else {
                c.credit += s.record * (gain - c.credit);
                c.rehearsals++;
            }
        }
        if (channel == TRUTH && absent) {
            absences++;
            version++;
        } else if (channel == TRUTH) {
            double score = Math.log(Math.max(mass, least) / flat);
            if (truths == 0) {
                fast = score;
                slow = score;
            } else {
                fast += FAST_RATE * (score - fast);
                slow += SLOW_RATE * (score - slow);
            }
            truths++;
            version++;
        }
        return mass;
    }

    /**
     * Teaches the colony an outcome: it joins the shared memory, and every cell that holds the situation and
     * whose diet takes the channel adds it to its belief.
     *
     * @param x the situation the outcome came in
     * @param gf the outcome
     * @param channel {@link #REHEARSAL} or {@link #TRUTH}
     */
    public void learn(double[] x, double gf, int channel) {
        for (int d = 0; d < dims; d++) scratchX[d] = (float) Senses.unit(x[d]);
        double g = (float) Bins.clamp(gf);
        memory.add(scratchX, g, channel);
        for (Cell c : cells) {
            if (c.genome.eats(channel) && c.genome.holds(scratchX)) c.learn(g);
        }
        version++;
    }

    /**
     * COLONY-10: teaches the colony a truth known only to lie outside a range: it joins the shared memory as
     * that range, and every cell that holds the situation and learns from truth moves its belief off the
     * range ({@link Cell#learnAbsent}).
     *
     * @param x the situation the outcome came in
     * @param a one end of the range the outcome was not in
     * @param b the other end
     */
    public void learnAbsent(double[] x, double a, double b) {
        double lo = Bins.clamp(Math.min(a, b));
        double hi = Bins.clamp(Math.max(a, b));
        if (!(hi > lo)) return;
        for (int d = 0; d < dims; d++) scratchX[d] = (float) Senses.unit(x[d]);
        memory.addAbsent(scratchX, (float) ((lo + hi) / 2.0), (float) ((hi - lo) / 2.0));
        for (Cell c : cells) {
            if (c.genome.eats(TRUTH) && c.genome.holds(scratchX)) c.learnAbsent(lo, hi, s.prior);
        }
        version++;
    }

    // ---- births and deaths ----

    /** One birth among the cells awake on a ticket; nothing when none is old enough or no room can be made. */
    private void breed(Ticket t) {
        int n = 0;
        for (int i = 0; i < t.n; i++) {
            Cell c = t.cells[i];
            if (c.alive && c.bets + c.rehearsals >= s.grace) scratch[n++] = c;
        }
        if (n == 0) return;
        int diet = scratch[draw(n)].genome.diet;
        int m = 0;
        for (int i = 0; i < n; i++) {
            if (scratch[i].genome.diet == diet) scratch[m++] = scratch[i];
        }
        Cell first = tournament(m);
        Cell second = unit() < 0.5 ? tournament(m) : first;
        Genome child = null;
        for (int attempt = 0; attempt < 3 && child == null; attempt++) {
            Genome g = mutate(cross(first.genome, second.genome), t.x);
            if (!has(g)) child = g;
        }
        if (child == null) return;
        if (cells.size() >= s.cells) {
            Cell out = weakest(first, second);
            if (out == null) return;
            remove(out);
        }
        Cell c = add(child);
        memory.teach(c, s.prior);
        double gift = s.childShare * first.wealth;
        c.wealth = gift;
        first.wealth -= gift;
        births++;
        roundBirths++;
        version++;
    }

    /** What breeding and removal read: a cell's recent earnings less the cost of its bounds. */
    private double record(Cell c) {
        return c.fitness() - s.boundCost * c.genome.dims.length;
    }

    /** The fittest of three draws from the first {@code m} cells of the scratch list. */
    private Cell tournament(int m) {
        Cell best = scratch[draw(m)];
        for (int i = 0; i < 2; i++) {
            Cell c = scratch[draw(m)];
            if (record(c) > record(best)) best = c;
        }
        return best;
    }

    /** Each input's bound from one parent or the other; the memory and kernel genes likewise. */
    private Genome cross(Genome a, Genome b) {
        if (a == b) return a;
        int[] d = new int[dims];
        double[] lo = new double[dims];
        double[] hi = new double[dims];
        int n = 0;
        for (int dim = 0; dim < dims; dim++) {
            double[] bound = (unit() < 0.5 ? a : b).bound(dim);
            if (bound == null) continue;
            d[n] = dim;
            lo[n] = bound[0];
            hi[n] = bound[1];
            n++;
        }
        while (n > s.maxBounds) {
            int drop = draw(n);
            for (int i = drop; i < n - 1; i++) {
                d[i] = d[i + 1];
                lo[i] = lo[i + 1];
                hi[i] = hi[i + 1];
            }
            n--;
        }
        double life = unit() < 0.5 ? a.halfLife : b.halfLife;
        double width = unit() < 0.5 ? a.width : b.width;
        // COLONY-10: the trust gene is drawn only in a colony whose cells can differ in it.
        double trust = s.trustOdds > 0 && unit() < 0.5 ? b.trust : a.trust;
        return new Genome(Arrays.copyOf(d, n), Arrays.copyOf(lo, n), Arrays.copyOf(hi, n), life, width, a.diet, trust);
    }

    /**
     * One change to a genome, after which the receptor still holds {@code x}: a bound added (three in ten),
     * narrowed towards the situation (one), widened (one and a half), dropped (one) or shifted (a half); or
     * the memory (one and a half), the kernel (one; in a colony with {@code trustOdds}, that part of these
     * changes the trust gene instead) or the diet (a half) changed.
     */
    private Genome mutate(Genome g, double[] x) {
        double u = unit();
        int n = g.dims.length;
        int[] d = Arrays.copyOf(g.dims, n);
        double[] lo = Arrays.copyOf(g.lo, n);
        double[] hi = Arrays.copyOf(g.hi, n);
        double life = g.halfLife;
        double width = g.width;
        int diet = g.diet;
        double trust = g.trust;
        if (u >= 0.95 && s.diets.length < 2) u = 0.9;
        if (u >= 0.30 && u < 0.70 && n == 0) u = 0.0;
        if (u < 0.30) {
            // A new bound. COLONY-4: mostly where the shared memory says a cut sharpens this cell most here.
            double[] sharp = unit() < s.guided ? memory.sharpest(g, x, s.guideDepth, GUIDE_LEAST) : null;
            if (sharp != null && sharp[3] >= GUIDE_GAIN) {
                int dim = (int) sharp[0];
                int at = Arrays.binarySearch(d, dim);
                if (at >= 0) {
                    lo[at] = sharp[1];
                    hi[at] = sharp[2];
                } else {
                    d = insert(d, -at - 1, dim);
                    lo = insert(lo, -at - 1, sharp[1]);
                    hi = insert(hi, -at - 1, sharp[2]);
                }
            } else {
                int dim = n >= s.maxBounds ? d[draw(n)] : draw(dims);
                int at = Arrays.binarySearch(d, dim);
                if (at >= 0) {
                    narrow(lo, hi, at, x[dim]);
                } else {
                    double reach = 0.05 * Math.pow(2.0, 2.6 * unit());
                    d = insert(d, -at - 1, dim);
                    lo = insert(lo, -at - 1, Math.max(0.0, x[dim] - reach));
                    hi = insert(hi, -at - 1, Math.min(1.0, x[dim] + reach));
                }
            }
        } else if (u < 0.40) {
            int k = draw(n);
            narrow(lo, hi, k, x[d[k]]);
        } else if (u < 0.55) {
            int k = draw(n);
            lo[k] = Math.max(0.0, lo[k] - (0.03 + 0.17 * unit()));
            hi[k] = Math.min(1.0, hi[k] + (0.03 + 0.17 * unit()));
        } else if (u < 0.65) {
            int k = draw(n);
            d = remove(d, k);
            lo = remove(lo, k);
            hi = remove(hi, k);
        } else if (u < 0.70) {
            int k = draw(n);
            double by = 0.2 * unit() - 0.1;
            lo[k] = Math.min(Math.max(0.0, lo[k] + by), x[d[k]]);
            hi[k] = Math.max(Math.min(1.0, hi[k] + by), x[d[k]]);
        } else if (u < 0.85) {
            int at = 0;
            for (int i = 0; i < LIVES.length; i++) {
                if (LIVES[i] == life) at = i;
            }
            at = Math.max(0, Math.min(LIVES.length - 1, at + (unit() < 0.5 ? -1 : 1)));
            life = LIVES[at];
        } else if (u < 0.85 + 0.10 * s.trustOdds) {
            // COLONY-10: the trust gene, halved or doubled.
            trust = Math.max(MIN_TRUST, Math.min(1.0, trust * (unit() < 0.5 ? 0.5 : 2.0)));
        } else if (u < 0.95) {
            width = Math.max(MIN_WIDTH, Math.min(MAX_WIDTH, width * (unit() < 0.5 ? Math.sqrt(0.5) : Math.sqrt(2.0))));
            width = Math.round(width * 1000.0) / 1000.0;
        } else {
            int other = s.diets[draw(s.diets.length)];
            diet = other != diet ? other : s.diets[(indexOf(s.diets, diet) + 1) % s.diets.length];
            // COLONY-10: a cell that changes diet starts from one of that diet's trusts.
            if (s.trusts != null) trust = trustDrawn(diet);
        }
        for (int i = 0; i < d.length; i++) {
            lo[i] = Math.floor(lo[i] * 100.0) / 100.0;
            hi[i] = Math.ceil(hi[i] * 100.0) / 100.0;
        }
        return new Genome(d, lo, hi, life, width, diet, trust);
    }

    /** Moves bound {@code k}'s two ends part of the way towards the situation's value, never nearer than {@link #MIN_REACH}. */
    private void narrow(double[] lo, double[] hi, int k, double at) {
        lo[k] += 0.6 * unit() * Math.max(0.0, at - MIN_REACH - lo[k]);
        hi[k] -= 0.6 * unit() * Math.max(0.0, hi[k] - at - MIN_REACH);
    }

    private static int indexOf(int[] a, int v) {
        for (int i = 0; i < a.length; i++) {
            if (a[i] == v) return i;
        }
        return 0;
    }

    private static int[] insert(int[] a, int at, int v) {
        int[] r = new int[a.length + 1];
        System.arraycopy(a, 0, r, 0, at);
        r[at] = v;
        System.arraycopy(a, at, r, at + 1, a.length - at);
        return r;
    }

    private static double[] insert(double[] a, int at, double v) {
        double[] r = new double[a.length + 1];
        System.arraycopy(a, 0, r, 0, at);
        r[at] = v;
        System.arraycopy(a, at, r, at + 1, a.length - at);
        return r;
    }

    private static int[] remove(int[] a, int at) {
        int[] r = new int[a.length - 1];
        System.arraycopy(a, 0, r, 0, at);
        System.arraycopy(a, at + 1, r, at, a.length - at - 1);
        return r;
    }

    private static double[] remove(double[] a, int at) {
        double[] r = new double[a.length - 1];
        System.arraycopy(a, 0, r, 0, at);
        System.arraycopy(a, at + 1, r, at, a.length - at - 1);
        return r;
    }

    private boolean has(Genome g) {
        for (Cell c : cells) {
            if (c.genome.equals(g)) return true;
        }
        return false;
    }

    /**
     * The cell that makes room. A newcomer (under its grace of outcomes and under two rounds old) and an
     * elder never go. Of the rest, a cell that has stayed under its grace for two rounds goes first, the
     * idlest first; then the cell with the worst recent record ({@link #record}). Null when none may go.
     */
    private Cell weakest(Cell keepA, Cell keepB) {
        Cell out = null;
        double least = Double.POSITIVE_INFINITY;
        for (Cell c : cells) {
            if (c == keepA || c == keepB || c.elder(round)) continue;
            int events = c.bets + c.rehearsals;
            double worth;
            if (events < s.grace) {
                if (round - c.born < 2) continue;
                worth = -1e6 + events;
            } else {
                worth = record(c);
            }
            if (worth < least) {
                least = worth;
                out = c;
            }
        }
        return out;
    }

    private void remove(Cell c) {
        c.alive = false;
        cells.remove(c);
        deaths++;
    }

    /**
     * A round starts. The first call only marks the start. Every later one turns the colony over: the
     * richest cells become elders, the stress test is read (the short score under the long one by
     * {@code stressDrop}), the round's births are allowed afresh, and cells with random receptors, drawn
     * around situations from the shared memory, arrive in the room the weakest removable cells make.
     */
    public void onRound() {
        if (!started) {
            started = true;
            return;
        }
        round++;
        int n = cells.size();
        for (int i = 0; i < n; i++) scratch[i] = cells.get(i);
        Arrays.sort(scratch, 0, n, BY_WEALTH);
        double mean = 0;
        for (int i = 0; i < n; i++) {
            mean += scratch[i].wealth / n;
            if (i < s.elders) scratch[i].elderUntil = round + s.elderRounds - 1;
        }
        stressed = truths >= STRESS_MIN && fast < slow - s.stressDrop;
        birthsAllowed = stressed ? s.stressBirths : s.roundBirths;
        roundBirths = 0;
        int want = stressed ? s.stressImmigrants : s.immigrants;
        double[] at = new double[dims];
        for (int i = 0; i < want && memory.size() > 0; i++) {
            memory.situation(draw(memory.size()), at);
            int bounds = unit() < 0.5 ? 1 : 2;
            int[] d = new int[0];
            double[] lo = new double[0];
            double[] hi = new double[0];
            for (int b = 0; b < bounds; b++) {
                int dim = draw(dims);
                int ins = Arrays.binarySearch(d, dim);
                if (ins >= 0) continue;
                double reach = 0.08 + 0.22 * unit();
                d = insert(d, -ins - 1, dim);
                lo = insert(lo, -ins - 1, Math.floor(Math.max(0.0, at[dim] - reach) * 100.0) / 100.0);
                hi = insert(hi, -ins - 1, Math.ceil(Math.min(1.0, at[dim] + reach) * 100.0) / 100.0);
            }
            Genome g = new Genome(d, lo, hi, ARRIVAL_LIVES[draw(ARRIVAL_LIVES.length)],
                ARRIVAL_WIDTHS[draw(ARRIVAL_WIDTHS.length)], s.diets[draw(s.diets.length)]);
            g = g.withTrust(trustDrawn(g.diet));
            if (has(g)) continue;
            if (cells.size() >= s.cells) {
                Cell out = weakest(null, null);
                if (out == null) break;
                remove(out);
            }
            Cell c = add(g);
            memory.teach(c, s.prior);
            c.wealth = 0.25 * mean;
            arrivals++;
        }
        version++;
    }

    // ---- the colony's own draws (RES-6) ----

    /** SplitMix64: the next 64 bits of the colony's sequence. */
    private long next() {
        rng += 0x9E3779B97F4A7C15L;
        long z = rng;
        z = (z ^ (z >>> 30)) * 0xBF58476D1CE4E5B9L;
        z = (z ^ (z >>> 27)) * 0x94D049BB133111EBL;
        return z ^ (z >>> 31);
    }

    private double unit() {
        return (next() >>> 11) * 0x1.0p-53;
    }

    private int draw(int n) {
        return Math.min(n - 1, (int) (unit() * n));
    }

    // ---- what the users and the log read ----

    /**
     * The mass an answer ({@link #mixture} or {@link #believe}) puts on a range of guess factors, a part bin
     * counting for its part.
     *
     * @param answer the distribution over the bins
     * @param a one end of the range
     * @param b the other end
     * @return the mass, 0 for an empty range
     */
    public static double mass(double[] answer, double a, double b) {
        return Bins.mass(answer, answer.length, a, b);
    }

    /** The mass a flat guess puts on a range of guess factors. */
    public static double flat(double a, double b) {
        return (Bins.clamp(Math.max(a, b)) - Bins.clamp(Math.min(a, b))) / 2.0;
    }

    /** Bins of guess factor in a belief. */
    public int bins() {
        return s.bins;
    }

    /** The inputs a situation is made of. */
    public int inputs() {
        return dims;
    }

    /** The cells alive. */
    public int cells() {
        return cells.size();
    }

    /** The cells alive, as a copy, richest first. */
    public List<Cell> richest() {
        List<Cell> out = new ArrayList<>(cells);
        out.sort(BY_WEALTH);
        return out;
    }

    /** Children bred so far. */
    public int births() {
        return births;
    }

    /** Cells removed so far. */
    public int deaths() {
        return deaths;
    }

    /** Cells that arrived with random receptors so far. */
    public int arrivals() {
        return arrivals;
    }

    /** Rounds turned over so far: the colony's generation. */
    public int round() {
        return round;
    }

    /** Truth outcomes settled so far. */
    public int truths() {
        return truths;
    }

    /** COLONY-10: the truths settled that were only ruled out of a range. */
    public int absences() {
        return absences;
    }

    /**
     * The standard normal's distribution function (Abramowitz and Stegun 26.2.17, good to 7.5e-8): the chance
     * that a lead of {@code z} standard errors is a real one.
     */
    public static double normal(double z) {
        double t = 1.0 / (1.0 + 0.2316419 * Math.abs(z));
        double tail = Math.exp(-0.5 * z * z) / Math.sqrt(2.0 * Math.PI)
            * t * (0.319381530 + t * (-0.356563782 + t * (1.781477937 + t * (-1.821255978 + t * 1.330274429))));
        return z >= 0 ? 1.0 - tail : tail;
    }

    /** Whether the last round start called stress. */
    public boolean stressed() {
        return stressed;
    }

    /** A number that changes whenever the colony's answer may have. */
    public long version() {
        return version;
    }

    /** The colony's short score: the rolling mean of the log of its mass on truth over a flat guess's. */
    public double score() {
        return fast;
    }

    /** The share of all wealth held by cells the colony did not start with. */
    public double bredShare() {
        double all = 0;
        double bred = 0;
        for (Cell c : cells) {
            all += c.wealth;
            if (c.id >= firstCells) bred += c.wealth;
        }
        return all > 0 ? bred / all : 0.0;
    }

    /** One cell's genes in words, with the inputs' names. */
    public String describe(Cell c) {
        return c.genome.describe(names);
    }
}
