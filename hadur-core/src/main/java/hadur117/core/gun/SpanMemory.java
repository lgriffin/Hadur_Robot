package hadur117.core.gun;

/**
 * GUN-63: the span gun's memory: a bounded ring of points, each with the span of guess factors that hit,
 * and a search for the points nearest a query by city-block distance (the sum of the coordinate gaps).
 *
 * <p>The points sit in one flat array and the search reads them in order, dropping a point as soon as
 * its running sum passes the worst distance kept so far. Before it starts, the search measures the points
 * its last answer named: no fewer than {@code want} points lie within the farthest of those, so a point
 * past it is dropped from the first, and when one question is much like the last (the gun asks every tick)
 * most points cost a coordinate or two. It also remembers, for every point, a distance the point was at
 * least from the last question: the point is no nearer this one than that less how far the question has
 * moved, which drops most points on one comparison. The points found are the same ({@link #nearestByScan}). Nothing is
 * built per search but the answer. The oldest point is overwritten once the ring is full (RES-2).</p>
 */
final class SpanMemory {

    private final int width;
    private final int capacity;
    private final float[] coords;
    private final float[] low;
    private final float[] high;
    private int count;
    private int cursor;
    /** The slots the last search found. */
    private int[] last = new int[0];
    private int lastFound;
    /** The coordinates in the order the search looks through them first: the ones the points differ most in. */
    private final int[] spreadFirst;
    /** The last question, and for every slot a distance its point was known to be at least from it; 0 knows nothing. */
    private final double[] asked;
    private final float[] atLeast;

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
        this.asked = new double[width];
        this.atLeast = new float[this.capacity];
        this.spreadFirst = new int[width];
        for (int d = 0; d < width; d++) spreadFirst[d] = d;
    }

    /** Orders the coordinates by how far the points kept lie from their mean in each, widest first. */
    private void orderBySpread() {
        double[] mean = new double[width];
        double[] spread = new double[width];
        for (int slot = 0; slot < count; slot++) {
            for (int d = 0; d < width; d++) mean[d] += coords[slot * width + d];
        }
        for (int slot = 0; slot < count; slot++) {
            for (int d = 0; d < width; d++) spread[d] += Math.abs(coords[slot * width + d] - mean[d] / count);
        }
        for (int i = 1; i < width; i++) {
            int d = spreadFirst[i];
            int k = i;
            while (k > 0 && spread[spreadFirst[k - 1]] < spread[d]) {
                spreadFirst[k] = spreadFirst[k - 1];
                k--;
            }
            spreadFirst[k] = d;
        }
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
        atLeast[cursor] = 0;
        low[cursor] = (float) from;
        high[cursor] = (float) to;
        cursor = (cursor + 1) % capacity;
        if (count < capacity) {
            count++;
            // Early, and once more when there is enough to judge by; never on a full memory, where it would cost a turn.
            if (count == 256 || count == 4096) orderBySpread();
        }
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
     * @param slots filled with the slots found, nearest first
     * @param gaps filled with their distances, slot for slot
     * @return how many were found
     */
    int nearest(double[] query, int want, int[] slots, double[] gaps) {
        // The farthest of the points the last answer named: at least `want` points are no farther.
        double within = Double.POSITIVE_INFINITY;
        if (lastFound >= want) {
            within = 0;
            for (int i = 0; i < lastFound; i++) {
                int base = last[i] * width;
                double sum = 0;
                for (int d = 0; d < width; d++) sum += Math.abs(coords[base + d] - query[d]);
                if (sum > within) within = sum;
            }
        }
        // How far this question lies from the last one.
        double moved = 0;
        for (int d = 0; d < width; d++) moved += Math.abs(query[d] - asked[d]);
        moved = moved * (1 + 1e-9) + 1e-9;
        System.arraycopy(query, 0, asked, 0, width);
        int found = 0;
        int whole = width & ~3;
        // gaps[0..found) is a heap with the worst distance on top once it holds `want` points.
        for (int slot = 0; slot < count; slot++) {
            int base = slot * width;
            boolean filling = found < want;
            double limit = filling ? within : gaps[0];
            double over = limit * (1 + 1e-9) + 1e-9;
            // No nearer than it was known to be from the last question, less how far the question has moved.
            double known = atLeast[slot] - moved;
            if (known > over) {
                atLeast[slot] = Math.nextDown((float) known);
                continue;
            }
            // A first look through the coordinates that spread the points most, four at a time: a point whose
            // sum over some of them is already clearly past the limit is past it over all of them.
            double rough = 0;
            int j = 0;
            for (; j < whole && rough <= over; j += 4) {
                int a = spreadFirst[j];
                int b = spreadFirst[j + 1];
                int c = spreadFirst[j + 2];
                int e = spreadFirst[j + 3];
                rough += Math.abs(coords[base + a] - query[a]) + Math.abs(coords[base + b] - query[b])
                    + Math.abs(coords[base + c] - query[c]) + Math.abs(coords[base + e] - query[e]);
            }
            for (; j < width && rough <= over; j++) {
                int a = spreadFirst[j];
                rough += Math.abs(coords[base + a] - query[a]);
            }
            if (rough > over) {
                atLeast[slot] = Math.nextDown((float) (rough * (1 - 1e-9)));
                continue;
            }
            // The distance itself, summed in the coordinates' own order as the plain search sums it.
            double sum = 0;
            for (int d = 0; d < width; d++) sum += Math.abs(coords[base + d] - query[d]);
            atLeast[slot] = Math.nextDown((float) (sum * (1 - 1e-9)));
            if (filling) {
                if (sum > within) continue;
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
                if (sum >= limit) continue;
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
        if (last.length < found) last = new int[Math.max(found, slots.length)];
        System.arraycopy(slots, 0, last, 0, found);
        lastFound = found;
        nearestFirst(slots, gaps, found);
        return found;
    }

    /** Puts an answer nearest first, the older slot first of two as near: one order whatever the search dropped on the way. */
    private static void nearestFirst(int[] slots, double[] gaps, int n) {
        for (int i = n / 2 - 1; i >= 0; i--) sink(slots, gaps, i, n);
        for (int end = n - 1; end > 0; end--) {
            double gap = gaps[0];
            int slot = slots[0];
            gaps[0] = gaps[end];
            slots[0] = slots[end];
            gaps[end] = gap;
            slots[end] = slot;
            sink(slots, gaps, 0, end);
        }
    }

    private static void sink(int[] slots, double[] gaps, int i, int n) {
        double gap = gaps[i];
        int slot = slots[i];
        while (true) {
            int child = 2 * i + 1;
            if (child >= n) break;
            if (child + 1 < n && after(gaps[child + 1], slots[child + 1], gaps[child], slots[child])) child++;
            if (!after(gaps[child], slots[child], gap, slot)) break;
            gaps[i] = gaps[child];
            slots[i] = slots[child];
            i = child;
        }
        gaps[i] = gap;
        slots[i] = slot;
    }

    private static boolean after(double gapA, int slotA, double gapB, int slotB) {
        return gapA > gapB || (gapA == gapB && slotA > slotB);
    }

    /**
     * The same points by the plain search, with no help from the last answer: what {@link #nearest} is
     * checked against. The points come in another order.
     */
    int nearestByScan(double[] query, int want, int[] slots, double[] gaps) {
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
