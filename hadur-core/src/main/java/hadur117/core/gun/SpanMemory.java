package hadur117.core.gun;

import hadur117.core.knn.BoxTree;

/**
 * GUN-63: the span gun's memory: a bounded ring of points, each with the span of guess factors that hit,
 * and a search for the points nearest a query by city-block distance (the sum of the coordinate gaps),
 * which a {@link BoxTree} answers without looking at most of them. The oldest point is overwritten once the
 * ring is full (RES-2).
 */
final class SpanMemory {

    private final int width;
    private final int capacity;
    private final BoxTree tree;
    private final float[] low;
    private final float[] high;
    private final double[] kept;
    private int count;
    private int cursor;

    /**
     * An empty memory.
     *
     * @param width the coordinates of a point
     * @param capacity the most points kept
     */
    SpanMemory(int width, int capacity) {
        this.width = width;
        this.capacity = Math.max(1, capacity);
        this.tree = new BoxTree(width, this.capacity, true);
        this.low = new float[this.capacity];
        this.high = new float[this.capacity];
        this.kept = new double[width];
    }

    /** The points held. */
    int size() {
        return count;
    }

    /**
     * Keeps a point, over the oldest once full.
     *
     * @param point its coordinates
     * @param from the low end of the span that hit, a guess factor
     * @param to the high end
     */
    void keep(double[] point, double from, double to) {
        // Kept to a float's precision, as the numbers behind the bank were fitted.
        for (int d = 0; d < width; d++) kept[d] = (float) point[d];
        tree.put(cursor, kept);
        low[cursor] = (float) from;
        high[cursor] = (float) to;
        cursor = (cursor + 1) % capacity;
        if (count < capacity) count++;
    }

    /** The low end of the span kept at {@code slot}. */
    double from(int slot) {
        return low[slot];
    }

    /** The high end of the span kept at {@code slot}. */
    double to(int slot) {
        return high[slot];
    }

    /**
     * The {@code want} points nearest {@code query}.
     *
     * @param query the coordinates searched for
     * @param want the most points to return
     * @param slots filled with the slots found, nearest first, the lower slot first of two as near
     * @param gaps filled with their distances, slot for slot
     * @return how many were found
     */
    int nearest(double[] query, int want, int[] slots, double[] gaps) {
        return tree.nearest(query, want, slots, gaps);
    }
}
