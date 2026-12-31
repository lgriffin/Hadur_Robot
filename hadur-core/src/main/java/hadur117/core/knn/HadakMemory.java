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
    private final Object[] values;
    private final Query query;
    private Result result;
    private final double[] weights;
    private final double[] point;

    HadakMemory(int axes, int limit) {
        store = new Store(new StoreConfig(axes, limit).missing(MissingPolicy.SKIP_AXIS));
        values = new Object[limit];
        query = new Query(axes);
        result = new Result(Math.min(limit, 32));
        weights = new double[axes];
        Arrays.fill(weights, 1.0);
        point = new double[axes];
    }

    @Override
    public void setWeights(double[] each) {
        System.arraycopy(each, 0, weights, 0, weights.length);
    }

    @Override
    public void add(double[] at, T value) {
        int slot = store.add(at);
        if (slot >= 0) {
            values[slot] = value;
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
        query.set(point, weights, want);
        store.search(query, result);
        int n = result.count();
        // The store breaks ties by slot; the port breaks them by age, which differs only after the ring wraps.
        for (int i = 1; i < n; i++) {
            int slot = result.slot(i);
            double d = result.distance(i);
            long age = store.sequence(slot);
            int j = i - 1;
            while (j >= 0 && result.distance(j) == d && store.sequence(result.slot(j)) > age) {
                j--;
            }
            if (j != i - 1) {
                result.moveBefore(i, j + 1);
            }
        }
        List<KdTree.Entry<T>> out = new ArrayList<>(n);
        for (int i = 0; i < n; i++) {
            out.add(new KdTree.Entry<>(result.distance(i), (T) values[result.slot(i)]));
        }
        return out;
    }
}
