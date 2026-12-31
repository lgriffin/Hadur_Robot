package hadur117.core.knn;

import java.util.ArrayList;
import java.util.List;

/**
 * The current tree behind the port, with its answers put in the port's order: nearest first, the
 * older point first among equal distances.
 */
final class TreeMemory<T> implements NeighbourMemory<T> {
    /** A value with the order it was filed in. */
    private static final class Filed<T> {
        final long order;
        final T value;

        Filed(long order, T value) {
            this.order = order;
            this.value = value;
        }
    }

    private final KdTree<Filed<T>> tree;
    private long filed;

    TreeMemory(int axes, int limit) {
        tree = new KdTree<>(axes, limit);
    }

    @Override
    public void setWeights(double[] weights) {
        tree.setWeights(weights);
    }

    @Override
    public void add(double[] point, T value) {
        tree.addPoint(point, new Filed<>(filed++, value));
    }

    @Override
    public int size() {
        return tree.size();
    }

    @Override
    public List<KdTree.Entry<T>> nearest(double[] at, int k) {
        List<KdTree.Entry<Filed<T>>> found = tree.nearestNeighbor(at, k);
        int n = found.size();
        List<KdTree.Entry<Filed<T>>> sorted = new ArrayList<>(found);
        sorted.sort((a, b) -> {
            int c = Double.compare(a.distance, b.distance);
            return c != 0 ? c : Long.compare(a.value.order, b.value.order);
        });
        List<KdTree.Entry<T>> out = new ArrayList<>(n);
        for (KdTree.Entry<Filed<T>> e : sorted) {
            out.add(new KdTree.Entry<>(e.distance, e.value.value));
        }
        return out;
    }
}
