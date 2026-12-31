package hadur117.core.move;

/**
 * CROWD-2: what one nearest-neighbour member of the danger crowd remembers: points in its own view of our
 * situation, each with the guess factor that followed. It keeps the newest {@code cap} of them and finds
 * the nearest by looking at every one, leaving a point as soon as it is plainly too far, which needs no tree
 * to keep in step. The distance is the sum of the inputs' differences
 * (city-block) or the straight-line one, as the bank asks; the member's weights are already in the points.
 */
final class CrowdStore {

    private final int dims;
    private final int cap;
    private final boolean cityBlock;
    private final double[] points;
    private final double[] values;
    /** CROWD-25: how much each point counts; made only once a point is filed at other than 1. */
    private double[] counts;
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
        this.points = new double[cap * dims];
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
        return measure(query, point, 0);
    }

    /** The distance from {@code query} to the point the next one filed will go over; only when {@link #full}. */
    double distanceToOldest(double[] query) {
        return measure(query, points, next * dims);
    }

    private double measure(double[] query, double[] from, int at) {
        double d = 0;
        if (cityBlock) {
            for (int i = 0; i < dims; i++) d += Math.abs(from[at + i] - query[i]);
            return d;
        }
        for (int i = 0; i < dims; i++) {
            double diff = from[at + i] - query[i];
            d += diff * diff;
        }
        return Math.sqrt(d);
    }

    /** Files a point with its guess factor, over the oldest once full. */
    void add(double[] point, double value) {
        add(point, value, 1.0);
    }

    /** CROWD-25: files a point that counts {@code count} times a plain one in a say. */
    void add(double[] point, double value, double count) {
        if (counts == null && count != 1.0) {
            counts = new double[cap];
            java.util.Arrays.fill(counts, 1.0);
        }
        if (counts != null) counts[next] = count;
        System.arraycopy(point, 0, points, next * dims, dims);
        values[next] = value;
        next = (next + 1) % cap;
        if (size < cap) size++;
    }

    /**
     * The nearest points to {@code query}.
     *
     * @param query the point asked about
     * @param k the most neighbours wanted
     * @param distances filled with the neighbours' distances, nearest first; at least {@code k} long
     * @param found filled with their guess factors, in the same order
     * @return how many were found: {@code k}, or every point when there are fewer
     */
    int nearest(double[] query, int k, double[] distances, double[] found) {
        return nearest(query, k, distances, found, null);
    }

    /** CROWD-25: whether any point was filed at other than 1. */
    boolean counted() {
        return counts != null;
    }

    /** CROWD-25: {@link #nearest(double[], int, double[], double[])}, with each neighbour's count in {@code heavy} when given. */
    int nearest(double[] query, int k, double[] distances, double[] found, double[] heavy) {
        int kept = 0;
        for (int p = 0; p < size; p++) {
            int at = p * dims;
            double d = 0;
            // Once k are held, a point is done with as soon as its running distance passes the k-th: the sum
            // only grows, so the answer is the same and most points cost a few inputs.
            double limit = kept == k ? distances[kept - 1] : Double.POSITIVE_INFINITY;
            if (cityBlock) {
                for (int i = 0; i < dims && d < limit; i++) d += Math.abs(points[at + i] - query[i]);
            } else {
                for (int i = 0; i < dims && d < limit; i++) {
                    double diff = points[at + i] - query[i];
                    d += diff * diff;
                }
            }
            if (kept == k && d >= distances[kept - 1]) continue;
            // Insertion into the short sorted list: k is a few dozen at most.
            int slot = kept < k ? kept++ : k - 1;
            while (slot > 0 && distances[slot - 1] > d) {
                distances[slot] = distances[slot - 1];
                found[slot] = found[slot - 1];
                if (heavy != null) heavy[slot] = heavy[slot - 1];
                slot--;
            }
            distances[slot] = d;
            found[slot] = values[p];
            if (heavy != null) heavy[slot] = counts == null ? 1.0 : counts[p];
        }
        if (!cityBlock) {
            for (int i = 0; i < kept; i++) distances[i] = Math.sqrt(distances[i]);
        }
        return kept;
    }
}
