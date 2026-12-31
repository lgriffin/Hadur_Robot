/*
 * Hadak. Copyright (c) 2026 Leigh Griffin. Released under RWPCL 1.1, see LICENSE.
 * Written for this project from its specification and published algorithms; see docs/hadak/PROVENANCE.md.
 */
package hadak.bench.baseline;

import hadak.bench.Backend;
import hadur117.core.knn.KdTree;
import java.util.Arrays;
import java.util.List;

/**
 * Hadur's current public-library tree, timed as a black box through its public calls only:
 * the constructor, setWeights, addPoint, nearestNeighbor and the two fields of an entry.
 * Never shipped.
 */
public final class KdTreeBackend implements Backend {
    private final KdTree<Integer> tree;
    private final int dims;
    private int added;
    private double[] lastScales;

    public KdTreeBackend(int dims, int capacity) {
        this.tree = new KdTree<>(dims, capacity);
        this.dims = dims;
    }

    @Override
    public String name() {
        return "current-kdtree";
    }

    @Override
    public void add(double[] x) {
        tree.addPoint(x.clone(), added++);
    }

    @Override
    public int search(double[] point, double[] scales, int k, double[] distances) {
        if (lastScales == null || !Arrays.equals(lastScales, scales)) {
            lastScales = scales.clone();
            tree.setWeights(lastScales);
        }
        List<KdTree.Entry<Integer>> hits = tree.nearestNeighbor(point, k);
        int n = hits.size();
        for (int i = 0; i < n; i++) {
            distances[i] = hits.get(i).distance;
        }
        Arrays.sort(distances, 0, n);
        return n;
    }
}
