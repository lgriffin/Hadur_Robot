package hadur117.core.gun;

/**
 * GUN-62: the span gun's memory: a bounded ring of points, each with the span of guess factors that hit,
 * and a search for the points nearest a query by city-block distance (the sum of the coordinate gaps).
 *
 * <p>The points sit in one flat array and the search reads them in order, dropping a point as soon as
 * its running sum passes the worst distance kept so far. Nothing is built per search but the answer. The
 * oldest point is overwritten once the ring is full (RES-2).</p>
 */
final class SpanMemory {

    private final int width;
    private final int capacity;
    private final float[] coords;
    private final float[] low;
    private final float[] high;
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
        this.coords = new float[this.capacity * width];
        this.low = new float[this.capacity];
        this.high = new float[this.capacity];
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
        int base = cursor * width;
        for (int d = 0; d < width; d++) coords[base + d] = (float) point[d];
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
     * @param slots filled with the slots found, in no order
     * @param gaps filled with their distances, slot for slot
     * @return how many were found
     */
    int nearest(double[] query, int want, int[] slots, double[] gaps) {
        int found = 0;
        // gaps[0..found) is a heap with the worst distance on top once it holds `want` points.
        for (int slot = 0; slot < count; slot++) {
            double limit = found < want ? Double.POSITIVE_INFINITY : gaps[0];
            int base = slot * width;
            double sum = 0;
            for (int d = 0; d < width && sum < limit; d++) {
                sum += Math.abs(coords[base + d] - query[d]);
            }
            if (sum >= limit) continue;
            if (found < want) {
                int i = found++;
                while (i > 0) {
                    int parent = (i - 1) >> 1;
                    if (gaps[parent] >= sum) break;
                    gaps[i] = gaps[parent];
                    slots[i] = slots[parent];
                    i = parent;
                }
                gaps[i] = sum;
                slots[i] = slot;
            } else {
                int i = 0;
                while (true) {
                    int child = 2 * i + 1;
                    if (child >= found) break;
                    if (child + 1 < found && gaps[child + 1] > gaps[child]) child++;
                    if (gaps[child] <= sum) break;
                    gaps[i] = gaps[child];
                    slots[i] = slots[child];
                    i = child;
                }
                gaps[i] = sum;
                slots[i] = slot;
            }
        }
        return found;
    }
}
