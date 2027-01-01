package hadur117.core.knn;

import hadak.MissingPolicy;
import hadak.Query;
import hadak.Result;
import hadak.Store;
import hadak.StoreConfig;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/** Hadak behind the port: double precision, squared form, skip-axis, oldest evicted when full. */
final class HadakMemory<T> implements NeighbourMemory<T> {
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

    HadakMemory(int axes, int limit) {
        StoreConfig shape = new StoreConfig(axes, limit).missing(MissingPolicy.SKIP_AXIS);
        if (limit > NeighbourMemories.SMALL) {
            shape.directory(BLOCK);
        }
        store = new Store(shape);
        this.limit = limit;
        values = new Object[Math.min(limit, 1024)];
        query = new Query(axes);
        result = new Result(Math.min(limit, 32));
        weights = new double[axes];
        Arrays.fill(weights, 1.0);
        point = new double[axes];
    }

    @Override
    public void setWeights(double[] each) {
        // The tree squares the weighted difference, so the sign of a weight never mattered there.
        for (int i = 0; i < weights.length; i++) {
            weights[i] = Math.abs(each[i]);
        }
    }

    @Override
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

    /** The tree accepts an infinite coordinate; the store refuses it. A huge finite one stands in, NaN stays missing. */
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

    @Override
    public int size() {
        return store.size();
    }

    @Override
    @SuppressWarnings("unchecked")
    public List<KdTree.Entry<T>> nearest(double[] at, int k) {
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
        // The store breaks ties by slot; the port breaks them by age, which differs only after the ring wraps.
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
        List<KdTree.Entry<T>> out = new ArrayList<>(n);
        for (int i = 0; i < n; i++) {
            out.add(new KdTree.Entry<>(distBuf[i], (T) values[slotBuf[i]]));
        }
        return out;
    }
}
