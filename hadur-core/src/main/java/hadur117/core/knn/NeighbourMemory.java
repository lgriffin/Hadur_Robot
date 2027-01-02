package hadur117.core.knn;

import hadak.MissingPolicy;
import hadak.Query;
import hadak.Result;
import hadak.Store;
import hadak.StoreConfig;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * A bounded memory of points, each filed with a value, that answers with the points nearest to a place.
 * The guns, the surf and the melee gun reach Hadak, our nearest-neighbour engine, through it.
 *
 * <p>The distance of a point to a query is the sum over axes of (weight times difference) squared, in
 * doubles and in axis order, with no square root; an axis where either side is NaN adds nothing. A
 * memory forgets its oldest point when it is full. An answer is a fresh list, nearest first, the older
 * point first among equal distances. Which points are kept of those tied at the {@code k}-th place depends
 * only on the order they were filed in.</p>
 *
 * @param <T> what is filed with each point
 */
public final class NeighbourMemory<T> {
    /** The most points a memory may hold to be searched without a directory. */
    static final int SCANNED = 4000;
    private final Store store;
    private final int limit;
    private Object[] values;
    private final Query query;
    private Result result;
    private final double[] weights;
    private final double[] point;
    /** Samples in a block of a big memory's directory. */
    private static final int BLOCK = 128;

    private int[] slotBuf = new int[0];
    private double[] distBuf = new double[0];

    /**
     * An empty memory with every weight 1.
     *
     * @param axes number of axes of a point
     * @param limit the most points kept; the oldest goes first
     */
    public NeighbourMemory(int axes, int limit) {
        StoreConfig shape = new StoreConfig(axes, limit).missing(MissingPolicy.SKIP_AXIS);
        if (limit > SCANNED) {
            shape.directory(BLOCK);
        }
        store = new Store(shape);
        this.limit = limit;
        values = new Object[Math.min(limit, 64)];
        query = new Query(axes);
        result = new Result(Math.min(limit, 32));
        weights = new double[axes];
        Arrays.fill(weights, 1.0);
        point = new double[axes];
    }

    /** Sets what each axis counts for. Points already held are read with the new weights. */
    public void setWeights(double[] each) {
        // The weighted difference is squared, so the sign of a weight does not matter.
        for (int i = 0; i < weights.length; i++) {
            weights[i] = Math.abs(each[i]);
        }
    }

    /** Files a point; the array is copied. */
    public void add(double[] at, T value) {
        System.arraycopy(at, 0, point, 0, point.length);
        clamp(point);
        int slot = store.add(point);
        if (slot >= 0) {
            if (slot >= values.length) {
                values = Arrays.copyOf(values, (int) Math.min(limit, 2L * values.length));
            }
            values[slot] = value;
        }
    }

    /** The store refuses an infinite coordinate. A huge finite one stands in, NaN stays missing. */
    private static void clamp(double[] v) {
        final double big = Double.MAX_VALUE / 4.0;
        for (int i = 0; i < v.length; i++) {
            if (v[i] > big) {
                v[i] = big;
            } else if (v[i] < -big) {
                v[i] = -big;
            }
        }
    }

    /** The points held, after eviction. */
    public int size() {
        return store.size();
    }

    /**
     * The {@code k} points nearest to {@code at}, or all of them while fewer are held.
     *
     * @return a new list the caller may keep
     */
    @SuppressWarnings("unchecked")
    public List<Neighbour<T>> nearest(double[] at, int k) {
        int want = Math.min(k, store.size());
        if (want < 1) {
            return new ArrayList<>(0);
        }
        if (want > result.maxK()) {
            result = new Result(Math.min(store.capacity(), Math.max(want, 2 * result.maxK())));
        }
        System.arraycopy(at, 0, point, 0, point.length);
        clamp(point);
        query.set(point, weights, want);
        store.search(query, result);
        int n = result.count();
        if (slotBuf.length < n) {
            slotBuf = new int[result.maxK()];
            distBuf = new double[result.maxK()];
        }
        for (int i = 0; i < n; i++) {
            slotBuf[i] = result.slot(i);
            distBuf[i] = result.distance(i);
        }
        // The store breaks ties by slot; an answer breaks them by age, which differs only after the ring wraps.
        for (int i = 1; i < n; i++) {
            int slot = slotBuf[i];
            double d = distBuf[i];
            long age = store.sequence(slot);
            int j = i;
            while (j > 0 && distBuf[j - 1] == d && store.sequence(slotBuf[j - 1]) > age) {
                slotBuf[j] = slotBuf[j - 1];
                j--;
            }
            slotBuf[j] = slot;
        }
        List<Neighbour<T>> out = new ArrayList<>(n);
        for (int i = 0; i < n; i++) {
            out.add(new Neighbour<>(distBuf[i], (T) values[slotBuf[i]]));
        }
        return out;
    }
}
