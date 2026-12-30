package hadur117.core.move;

import hadur117.core.model.Wave;

import java.util.IdentityHashMap;
import java.util.Locale;
import java.util.Map;

/**
 * COLONY-11 to COLONY-13: the herd, a small population of driving habits that is selected inside the battle.
 * A habit is three genes of the three-option surf, each about the state we are in when their gun fires and
 * not about where we cross a wave: a second cruise speed (COUNTER-4's gear), the size of the per-wave
 * preference field (COUNTER-3's mix) and a speed band (COUNTER-5's flutter). One habit is in force from one
 * enemy shot to the next, and the shot that ends its turn is the one it answers for.
 *
 * <p>A habit's wealth falls with what its shots cost and rises with what they spared: a cost is the real
 * outcome (1 for a bullet on the range we crossed at, 0 otherwise) mixed with the watch's chance for that
 * range as it stood when the wave was made, the watch counting for as much as its own evidence has earned
 * (nothing while the watch is off). Each shot's habit is drawn in proportion to wealth, a tenth of the draws
 * shared equally. At a round's start the two poorest tried habits give way to children of richer ones, one
 * gene moved a step. The first habit is the shipped drive, all genes off; it is never removed, so the herd
 * always holds its own control.</p>
 *
 * <p>Every draw comes from the herd's own seeded sequence (RES-6).</p>
 */
final class DriveHerd {

    /** The habits kept. */
    static final int SIZE = 12;
    /** The steps each gene may take: a second cruise speed in px a tick, the preference field's size, the speed band's width. */
    static final double[] GEARS = {0.0, 4.0, 5.5, 7.0};
    static final double[] MIXES = {0.0, 0.15, 0.3};
    static final double[] FLUTTERS = {0.0, 1.0};
    /** How hard a shot's cost moves its habit's wealth. */
    static final double RATE = 0.5;
    /** The part of every draw shared equally among the habits, and of every payout handed back. */
    static final double SHARED = 0.1, TAX = 0.001;
    /** Shots a habit must have answered for before it can be replaced or bred from. */
    static final int TRIED = 20;
    /** What an old shot counts for in the running mean cost after one more. */
    private static final double KEEP = 0.995;
    /** Waves whose owners are remembered. */
    private static final int KEPT = 64;

    private final int[][] genes = new int[SIZE][3];
    private final double[] wealth = new double[SIZE];
    private final int[] shots = new int[SIZE];
    private final int[] hits = new int[SIZE];
    private final Map<Wave, Integer> owners = new IdentityHashMap<>();
    private final java.util.ArrayDeque<Wave> order = new java.util.ArrayDeque<>();
    private long rng = 0x4E7D5EEDL;
    private int current;
    private int round;
    private int settled;
    private int born;
    private double meanCost = Double.NaN;
    private boolean even;

    DriveHerd() {
        int n = 0;
        genes[n++] = new int[] {0, 0, 0};
        for (int g = 1; g < GEARS.length; g++) {
            for (int m = 0; m < MIXES.length; m++) genes[n++] = new int[] {g, m, 0};
        }
        genes[n++] = new int[] {0, 0, 1};
        genes[n] = new int[] {2, 1, 1};
        java.util.Arrays.fill(wealth, 1.0);
    }

    /**
     * The control arm: the first twelve habits drawn evenly, outcomes counted but never paid, no births.
     *
     * @param even true for the control
     */
    void setEven(boolean even) {
        this.even = even;
    }

    /** The genes of the habit in force: {second cruise speed, preference field, speed band}. */
    double[] habit() {
        return values(current);
    }

    private double[] values(int i) {
        return new double[] {GEARS[genes[i][0]], MIXES[genes[i][1]], FLUTTERS[genes[i][2]]};
    }

    int current() {
        return current;
    }

    double wealth(int i) {
        return wealth[i];
    }

    int shots(int i) {
        return shots[i];
    }

    int settled() {
        return settled;
    }

    int born() {
        return born;
    }

    /**
     * COLONY-11: their gun fired. The habit in force answers for this shot, and the next one is drawn: in
     * proportion to wealth, a tenth of the draws shared equally.
     */
    void fired(Wave w) {
        if (owners.put(w, current) == null) {
            order.add(w);
            while (order.size() > KEPT) owners.remove(order.poll());
        }
        double total = 0;
        for (double v : wealth) total += v;
        double u = unit();
        double acc = 0;
        int pick = SIZE - 1;
        for (int i = 0; i < SIZE; i++) {
            acc += (1.0 - SHARED) * wealth[i] / total + SHARED / SIZE;
            if (u < acc) {
                pick = i;
                break;
            }
        }
        current = pick;
    }

    /**
     * COLONY-12: a shot's wave passed us. Its habit's wealth is multiplied by e to the minus {@value #RATE}
     * times the shot's cost less the running mean cost, a thousandth of the wealth is handed back equally, and
     * the wealth is brought back to a mean of 1.
     *
     * @param onRange whether the bullet was on the range we crossed at
     * @param chance the watch's chance for that range as believed when the wave was made; ignored at trust 0
     * @param trust how much the watch's chance counts against the real outcome, in [0, 1]
     */
    void settle(Wave w, boolean onRange, double chance, double trust) {
        Integer owner = owners.remove(w);
        if (owner == null) return;
        double t = Double.isNaN(chance) ? 0.0 : Math.max(0.0, Math.min(1.0, trust));
        double cost = (1.0 - t) * (onRange ? 1.0 : 0.0) + t * (Double.isNaN(chance) ? 0.0 : chance);
        if (Double.isNaN(meanCost)) meanCost = cost;
        if (!even) wealth[owner] *= Math.exp(-RATE * (cost - meanCost));
        meanCost = KEEP * meanCost + (1.0 - KEEP) * cost;
        shots[owner]++;
        if (onRange) hits[owner]++;
        settled++;
        double total = 0;
        for (double v : wealth) total += v;
        for (int i = 0; i < SIZE; i++) wealth[i] = ((1.0 - TAX) * wealth[i] + TAX * total / SIZE) * SIZE / total;
    }

    /**
     * COLONY-13: a round starts. The two poorest habits that have answered for {@value #TRIED} shots, the
     * first habit apart, are each replaced by a child of the richer of two tried habits drawn at random: its
     * genes with one moved a step, half the mean wealth, and no record. Nothing while fewer than four habits
     * are tried or a child would repeat a habit kept.
     */
    void onRound() {
        round++;
        owners.clear();
        order.clear();
        int tried = 0;
        for (int i = 0; i < SIZE; i++) if (shots[i] >= TRIED) tried++;
        if (tried < 4 || even) return;
        for (int k = 0; k < 2; k++) {
            int worst = -1;
            for (int i = 1; i < SIZE; i++) {
                if (shots[i] >= TRIED && (worst < 0 || wealth[i] < wealth[worst])) worst = i;
            }
            int a = drawTried();
            int b = drawTried();
            int parent = wealth[a] >= wealth[b] ? a : b;
            if (worst < 0 || parent == worst) return;
            int[] child = genes[parent].clone();
            int gene = draw(3);
            int top = (gene == 0 ? GEARS.length : gene == 1 ? MIXES.length : FLUTTERS.length) - 1;
            child[gene] = child[gene] == 0 ? 1 : child[gene] == top ? top - 1 : child[gene] + (unit() < 0.5 ? -1 : 1);
            boolean kept = false;
            for (int i = 0; i < SIZE; i++) kept |= i != worst && java.util.Arrays.equals(genes[i], child);
            if (kept) continue;
            genes[worst] = child;
            wealth[worst] = 0.5;
            shots[worst] = 0;
            hits[worst] = 0;
            born++;
        }
    }

    private int drawTried() {
        for (int tries = 0; tries < 64; tries++) {
            int i = draw(SIZE);
            if (shots[i] >= TRIED) return i;
        }
        return 0;
    }

    /**
     * The herd's state as one log line: {@code HERD,<round>,<shots settled>,<habits born>,<the shipped drive's
     * share of the wealth>,<its shots>,<its hits>,<the richest habit's gear>,<mix>,<flutter>,<its share of the
     * wealth>,<its shots>,<its hits>,<the wealth-weighted mean gear>,<mean mix>,<mean flutter>}.
     */
    String report() {
        int best = 0;
        double total = 0;
        double[] mean = new double[3];
        for (int i = 0; i < SIZE; i++) {
            total += wealth[i];
            if (wealth[i] > wealth[best]) best = i;
            double[] v = values(i);
            for (int g = 0; g < 3; g++) mean[g] += wealth[i] * v[g];
        }
        double[] b = values(best);
        return String.format(Locale.ROOT, "HERD,%d,%d,%d,%.3f,%d,%d,%.1f,%.2f,%.1f,%.3f,%d,%d,%.2f,%.3f,%.3f",
            round, settled, born, wealth[0] / total, shots[0], hits[0], b[0], b[1], b[2], wealth[best] / total,
            shots[best], hits[best], mean[0] / total, mean[1] / total, mean[2] / total);
    }

    private double unit() {
        rng += 0x9E3779B97F4A7C15L;
        long z = rng;
        z = (z ^ (z >>> 30)) * 0xBF58476D1CE4E5B9L;
        z = (z ^ (z >>> 27)) * 0x94D049BB133111EBL;
        return ((z ^ (z >>> 31)) >>> 11) * 0x1.0p-53;
    }

    private int draw(int n) {
        return Math.min(n - 1, (int) (unit() * n));
    }
}
