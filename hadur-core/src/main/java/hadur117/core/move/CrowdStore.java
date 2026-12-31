package hadur117.core.move;

import hadur117.core.knn.BoxTree;

/**
 * CROWD-2: what one nearest-neighbour member of the danger crowd remembers: points in its own view of our
 * situation, each with the guess factor that followed. It keeps the newest {@code cap} of them and finds
 * the nearest with a {@link BoxTree}. The distance is the sum of the inputs' differences
 * (city-block) or the straight-line one, as the bank asks; the member's weights are already in the points.
 */
final class CrowdStore {

    private final int dims;
    private final int cap;
    private final boolean cityBlock;
    private final BoxTree tree;
    private final double[] values;
    private int[] at = new int[0];
    private int size;
    private int next;

    /**
     * @param dims how many inputs a point has
     * @param cap the most points kept; the oldest goes first
     * @param cityBlock true for the sum of differences, false for the straight-line distance
     */
    CrowdStore(int dims, int cap, boolean cityBlock) {
        if (dims < 1 || cap < 1) throw new IllegalArgumentException("a point and a place for it");
        this.dims = dims;
        this.cap = cap;
        this.cityBlock = cityBlock;
        this.tree = new BoxTree(dims, cap, cityBlock);
        this.values = new double[cap];
    }

    /** How many points it holds. */
    int size() {
        return size;
    }

    /** Whether the next point filed goes over the oldest. */
    boolean full() {
        return size == cap;
    }

    /** The distance between two points, as {@link #nearest} measures it. */
    double distance(double[] query, double[] point) {
        double d = 0;
        if (cityBlock) {
            for (int i = 0; i < dims; i++) d += Math.abs(point[i] - query[i]);
            return d;
        }
        for (int i = 0; i < dims; i++) {
            double diff = point[i] - query[i];
            d += diff * diff;
        }
        return Math.sqrt(d);
    }

    /** The distance from {@code query} to the point the next one filed will go over; only when {@link #full}. */
    double distanceToOldest(double[] query) {
        return tree.distance(query, next);
    }

    /** Files a point with its guess factor, over the oldest once full. */
    void add(double[] point, double value) {
        tree.put(next, point);
        values[next] = value;
        next = (next + 1) % cap;
        if (size < cap) size++;
    }

    /**
     * The nearest points to {@code query}.
     *
     * @param query the point asked about
     * @param k the most neighbours wanted
     * @param distances filled with the neighbours' distances, nearest first, the lower place first of two as near; at least {@code k} long
     * @param found filled with their guess factors, in the same order
     * @return how many were found: {@code k}, or every point when there are fewer
     */
    int nearest(double[] query, int k, double[] distances, double[] found) {
        if (at.length < k) at = new int[k];
        int kept = tree.nearest(query, k, at, distances);
        for (int i = 0; i < kept; i++) found[i] = values[at[i]];
        return kept;
    }
}
