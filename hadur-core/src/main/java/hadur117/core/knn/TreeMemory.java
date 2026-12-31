package hadur117.core.knn;

import java.util.List;

/**
 * The current tree behind the port, unchanged: its answers come back in the order it has always given
 * them, so play behind this engine is bit for bit what it was before the port.
 */
final class TreeMemory<T> implements NeighbourMemory<T> {
    private final KdTree<T> tree;

    TreeMemory(int axes, int limit) {
        tree = new KdTree<>(axes, limit);
    }

    @Override
    public void setWeights(double[] weights) {
        tree.setWeights(weights);
    }

    @Override
    public void add(double[] point, T value) {
        tree.addPoint(point, value);
    }

    @Override
    public int size() {
        return tree.size();
    }

    @Override
    public List<KdTree.Entry<T>> nearest(double[] at, int k) {
        return tree.nearestNeighbor(at, k);
    }
}
