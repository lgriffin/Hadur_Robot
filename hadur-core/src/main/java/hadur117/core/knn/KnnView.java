package hadur117.core.knn;

import hadur117.core.model.SeedWeight;
import hadur117.core.model.Timestamped;
import hadur117.core.model.Wave;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * One memory of past waves, and the rules it is read by. Each wave that broke is filed under its
 * point in the view's feature space ({@link DistanceFormula}) with what happened: a firing angle for
 * the gun, a guess factor for the surf. Asked about a wave, the view answers with the filed ones most
 * like it.
 *
 * <p>The gun keeps a main view and the anti-surfer and hybrid guns' views for each opponent
 * ({@code hadur117.core.gun.GunController}), the surf its danger and flattener views
 * ({@code hadur117.core.move.MoveController}). Both describe a view as they make it:</p>
 *
 * <pre>new KnnView&lt;T&gt;("recent", formula).closest(7, 4).onAbove(2.5).fadeBy(1.8).learnsHits()</pre>
 *
 * <p>A view forgets its oldest points beyond {@link #maxDataPoints} (RES-2). Points replayed from an
 * opponent's profile share a {@link SeedWeight} (ADAPT-3), and stop counting towards
 * {@link #effectiveSize()} when it reaches 0 (RES-4).</p>
 *
 * <p>Credit: reading an opponent through several such views, with these settings, follows Diamond 1.8.22
 * by Voidious. The code is our own.</p>
 *
 * @param <T> what is filed with each wave
 */
public class KnnView<T> {
    /** Points kept by a view that sets no limit (RES-2): more than a 35-round battle collects. */
    public static final int DEFAULT_MAX_DATA_POINTS = 50_000;
    /** The {@link #decayRate} of a view that counts old and new alike. */
    public static final double NO_DECAY = 0.0;

    /** What the owner knows the view by, and its label in the logs. */
    public final String name;
    /** The feature space. The tree below reads the same weights array. */
    public DistanceFormula formula;

    /** An answer holds at most this many neighbours. */
    public int kSize = 1;
    /**
     * And at most one for this many points held, so a young view answers with few. The anti-surfer gun
     * does not ask a view that holds fewer points than this.
     */
    public int kDivisor = 1;
    /** TIME-1: the share of the neighbours looked up while a turn is short of time. */
    private double kShare = 1.0;
    /** The most points kept, set by {@link #remember}; 0 for {@link #DEFAULT_MAX_DATA_POINTS}. */
    public int maxDataPoints;
    /** What the view's answer counts for beside the owner's other views. */
    public double weight = 1.0;
    /** Each step back in time divides a neighbour's say by this ({@link #getDecayWeights}). */
    public double decayRate = NO_DECAY;

    /** The surf files the bullets that hit us here. */
    public boolean logBulletHits;
    /** The owner files every wave that passes its target here, not only hits. */
    public boolean logVisits;
    /** Among those, waves no bullet rode. */
    public boolean logVirtual;
    /** Among those, waves of a battle with several opponents. */
    public boolean logMelee;

    /** The enemy's hit percentage from which the surf reads this view. */
    public double hitThreshold;
    /** The same for the percentage less its margin of error (DIAL-1). */
    public double paddedHitThreshold;

    /**
     * Answers the surf has already had, by the index of the wave it asked about: it rates many places
     * against one wave. Emptied by {@link #clearCache()} when the waves change and at each round's start.
     */
    public final Map<Integer, List<KdTree.Entry<T>>> cachedNeighbors = new HashMap<>();

    private NeighbourMemory<T> memory;
    private NeighbourMemories.Engine engine = NeighbourMemories.Engine.TREE;
    /** Points filed since the tree was made, those the limit has pushed out included. */
    private long added;
    /** How many of them were seeds (ADAPT-3), and the weight they share; null while there are none. */
    private int seeds;
    private SeedWeight seedWeight;

    /**
     * The last two neighbour lists {@link #getDecayWeights} weighed, newest first, with their
     * weights and the decay rate they were weighed at. Callers only read the weights.
     */
    private List<?> decayFor0, decayFor1;
    private double[] decay0, decay1;
    private double decayRate0, decayRate1;

    /**
     * An empty view that answers with one neighbour, learns from nothing yet and is always on.
     *
     * @param name what the owner knows it by
     * @param formula its feature space
     */
    public KnnView(String name, DistanceFormula formula) {
        this.name = name;
        this.formula = formula;
        remember(0);
    }

    /**
     * Keeps the last {@code points} points. The view starts empty again, so this is part of making one.
     *
     * @param points the limit (RES-2); 0 for {@link #DEFAULT_MAX_DATA_POINTS}
     * @return this view
     */
    public final KnnView<T> remember(int points) {
        maxDataPoints = points;
        memory = NeighbourMemories.create(engine, formula.weights.length, points > 0 ? points : DEFAULT_MAX_DATA_POINTS);
        memory.setWeights(formula.weights);
        added = 0;
        seeds = 0;
        seedWeight = null;
        return this;
    }

    /**
     * Answers from this engine from now on. A view that holds points keeps the engine it has, so the
     * choice must come before the first point is filed.
     *
     * @param which the engine
     * @return this view
     */
    public KnnView<T> engine(NeighbourMemories.Engine which) {
        if (which != engine && memory.size() == 0) {
            engine = which;
            remember(maxDataPoints);
        }
        return this;
    }

    /**
     * Answers with the closest {@code most} points, or fewer while the view holds under
     * {@code most * pointsEach}: one for every {@code pointsEach} held, and never none.
     *
     * @param most the most neighbours in an answer
     * @param pointsEach the points held for each neighbour
     * @return this view
     */
    public KnnView<T> closest(int most, int pointsEach) {
        kSize = most;
        kDivisor = pointsEach;
        return this;
    }

    /** Sets what the answer counts for beside the owner's other views, 1 unless set; returns this view. */
    public KnnView<T> weighing(double share) {
        weight = share;
        return this;
    }

    /** Divides a neighbour's say by {@code divisor} for each newer one in the answer; returns this view. */
    public KnnView<T> fadeBy(double divisor) {
        decayRate = divisor;
        return this;
    }

    /** Learns from the bullets that hit us; returns this view. */
    public KnnView<T> learnsHits() {
        logBulletHits = true;
        return this;
    }

    /**
     * Learns from every wave that passes its target.
     *
     * @param virtual whether waves no bullet rode count too
     * @param melee whether waves of a battle with several opponents count too
     * @return this view
     */
    public KnnView<T> learnsVisits(boolean virtual, boolean melee) {
        logVisits = true;
        logVirtual = virtual;
        logMelee = melee;
        return this;
    }

    /** Whether a wave that passed its target belongs here, by whether a bullet rode it and the battle. */
    public boolean learnsFrom(boolean realShot, boolean melee) {
        return logVisits && (realShot || logVirtual) && (logMelee || !melee);
    }

    /** Reads this view only once the enemy hits us with {@code percent} of its bullets; returns this view. */
    public KnnView<T> onAbove(double percent) {
        hitThreshold = percent;
        return this;
    }

    /** As {@link #onAbove}, for the hit rate less its margin of error (DIAL-1); returns this view. */
    public KnnView<T> onSurelyAbove(double percent) {
        paddedHitThreshold = percent;
        return this;
    }

    /**
     * Whether the enemy hits us often enough for the surf to read this view.
     *
     * @param percent the enemy's hit rate, 0 to 100
     * @param margin how far off that estimate may be, in percentage points
     */
    public boolean thresholdsMet(double percent, double margin) {
        double sure = Math.max(0, percent - margin);
        return sure >= paddedHitThreshold && percent >= hitThreshold;
    }

    /** TIME-1: looks up only this share of the neighbours, in (0, 1], until set again; returns this view. */
    public KnnView<T> setKShare(double share) {
        kShare = share;
        return this;
    }

    /** Files a wave that has broken with what happened to it. */
    public void logWave(Wave w, T outcome) {
        logDataPoint(formula.dataPointFromWave(w, false), outcome);
    }

    /** Files a point of this view's space. The view keeps the array, so the caller must let go of it. */
    public void logDataPoint(double[] point, T outcome) {
        memory.add(point, outcome);
        added++;
    }

    /**
     * Files a point from an opponent's profile (ADAPT-3). All of a view's seeds share one weight.
     *
     * @param point the point, which the caller keeps: the view files a copy, as the tree drops old
     *     points by their array
     * @param outcome what happened, carrying the same weight
     * @param shared the seeds' weight
     * @throws IllegalArgumentException if the point is of another space
     */
    public void logSeed(double[] point, T outcome, SeedWeight shared) {
        int axes = formula.weights.length;
        if (point.length != axes) throw new IllegalArgumentException(name + " takes " + axes + " dimensions");
        logDataPoint(point.clone(), outcome);
        seedWeight = shared;
        seeds++;
    }

    /** Drops the answers kept in {@link #cachedNeighbors}. */
    public void clearCache() {
        cachedNeighbors.clear();
    }

    /** Changes what each feature counts for, in the formula and in this view's tree. */
    public void setWeights(double[] each) {
        memory.setWeights(formula.weights = each);
    }

    /** The points held, seeds included, after eviction; at most the cap (RES-2). */
    public int size() {
        return memory.size();
    }

    /**
     * Samples that still carry weight: {@link #size()} less the seeds once their weight has
     * fallen to zero (RES-4). The tree evicts oldest first and seeds go in first, so evicted
     * points are counted against the seeds.
     *
     * <p>The gun reads this for its warm-up thresholds, so a faded seed leaves the gun as
     * cold as it would be without one.</p>
     *
     * @return the number of points that still count, never negative
     */
    public int effectiveSize() {
        if (seedWeight == null || seedWeight.value() > 0) return size();
        // Seeds are the oldest points, so the first evictions took seeds: whatever seeds
        // were not evicted are still in the tree, and count for nothing.
        long evicted = added - size();
        long deadSeeds = Math.max(0, seeds - evicted);
        return (int) Math.max(0, size() - deadSeeds);
    }

    /**
     * The filed waves most like {@code w}, as many as {@link #closest} and {@link #setKShare} allow.
     *
     * @param w the wave asked about
     * @param aiming true when it carries the shot we are about to fire
     * @return the neighbours, in no order
     */
    public List<KdTree.Entry<T>> nearestNeighbors(Wave w, boolean aiming) {
        int count = Math.max(1, Math.min(size() / kDivisor, kSize));
        return nearestNeighbors(w, aiming, Math.max(1, (int) (count * kShare)));
    }

    /** The {@code count} filed waves most like {@code w}, or all while there are fewer, in no order. */
    public List<KdTree.Entry<T>> nearestNeighbors(Wave w, boolean aiming, int count) {
        return memory.nearest(formula.dataPointFromWave(w, aiming), count);
    }

    /**
     * Time-decay weights for a neighbour list: the newest entry weighs 1 and each older one
     * {@link #decayRate} times less than the next newer; with {@link #NO_DECAY} every entry
     * weighs 1. Entries are ordered by round, then tick, so seeds (filed under
     * {@link Timestamped#SEED_ROUND}) count as the oldest.
     *
     * <p>The weights come back as an array beside the list, not a map, so a call allocates
     * two small arrays rather than a node and a boxed double per neighbour: the surf calls
     * this for every view on every wave it rates, and it was the core's largest source of
     * garbage. The weights are bit for bit the map's: the same stable order, the same
     * divisions in the same order, and an entry whose value appears twice in the list takes
     * the weight the map kept for it, the oldest position's.</p>
     *
     * @param entries the neighbours, as a search returned them
     * @return each entry's weight, at the entry's index; shared, so read it, never write it
     */
    public double[] getDecayWeights(List<? extends KdTree.Entry<? extends Timestamped>> entries) {
        // The surf rates many positions against one wave's cached neighbour list, so the same
        // list comes back many times in a row: the last two lists' weights are kept.
        if (entries == decayFor0 && decayRate == decayRate0) return decay0;
        if (entries == decayFor1 && decayRate == decayRate1) return decay1;
        double[] weights = decayWeights(entries);
        decayFor1 = decayFor0;
        decay1 = decay0;
        decayRate1 = decayRate0;
        decayFor0 = entries;
        decay0 = weights;
        decayRate0 = decayRate;
        return weights;
    }

    /** {@link #getDecayWeights} without the cache. */
    private double[] decayWeights(List<? extends KdTree.Entry<? extends Timestamped>> entries) {
        int n = entries.size();
        double[] weights = new double[n];
        if (decayRate == 0.0) {
            Arrays.fill(weights, 1.0);
            return weights;
        }
        // The entries' indices in a stable order of their values, oldest first. A stable sort
        // has one answer, so this is the order Arrays.sort gave the values themselves.
        int[] order = new int[n];
        for (int i = 0; i < n; i++) order[i] = i;
        sortStable(order, entries);
        // The newest weighs 1 and each older one decayRate times less. Walking from the
        // newest repeats 1.20's divisions in the same order, so the weights are
        // bit-identical, in linear time rather than quadratic.
        double w = 1.0;
        for (int i = n - 1; i >= 0; i--) {
            weights[order[i]] = w;
            w /= decayRate;
        }
        // The same value twice is one map key, which kept the weight of its oldest position
        // (the last one written). Copies sort next to each other, among entries of equal age.
        for (int i = 0; i < n; ) {
            int end = i + 1;
            Timestamped v = entries.get(order[i]).value;
            while (end < n && entries.get(order[end]).value.compareTo(v) == 0) end++;
            for (int a = i; a < end; a++) {
                Timestamped va = entries.get(order[a]).value;
                for (int b = a + 1; b < end; b++) {
                    if (entries.get(order[b]).value == va) weights[order[b]] = weights[order[a]];
                }
            }
            i = end;
        }
        return weights;
    }

    /** Insertion sort of {@code order} by the entries' values: stable, and quick for a neighbour list. */
    private static void sortStable(int[] order, List<? extends KdTree.Entry<? extends Timestamped>> entries) {
        for (int i = 1; i < order.length; i++) {
            int idx = order[i];
            Timestamped v = entries.get(idx).value;
            int j = i - 1;
            while (j >= 0 && entries.get(order[j]).value.compareTo(v) > 0) {
                order[j + 1] = order[j];
                j--;
            }
            order[j + 1] = idx;
        }
    }
}
