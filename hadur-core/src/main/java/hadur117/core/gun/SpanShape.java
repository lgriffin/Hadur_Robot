package hadur117.core.gun;

import java.util.Arrays;

/**
 * GUN-63: what the span gun recalls for one shot: the weighted spans of guess factors that hit in the
 * situations most like this one, laid over each other. The depth at a guess factor is the share of the
 * recalled weight whose span covers it, which is the gun's own chance that a bullet there hits.
 */
final class SpanShape {

    /** Two depths this near each other count as the same. */
    private static final double EVEN = 1e-12;

    /** The cut points, ascending: every end of a recalled span. */
    private final double[] cuts;
    /** The depth between cut {@code i} and cut {@code i + 1}, as a share of the weight. */
    private final double[] depth;
    private final double best;
    private final double bestDepth;

    private SpanShape(double[] cuts, double[] depth, double best, double bestDepth) {
        this.cuts = cuts;
        this.depth = depth;
        this.best = best;
        this.bestDepth = bestDepth;
    }

    /**
     * Lays the spans over each other.
     *
     * @param from each span's low end
     * @param to each span's high end
     * @param weight each span's weight, positive
     * @param n how many spans
     * @return the shape, or null when there is no span or no weight
     */
    static SpanShape of(double[] from, double[] to, double[] weight, int n) {
        double total = 0;
        for (int i = 0; i < n; i++) total += weight[i];
        if (n == 0 || !(total > 0)) return null;
        // Two queues, the spans by where they open and the spans by where they close. Walking the guess factors
        // upwards, whichever queue's head comes first is the next cut: an opening where both are at the same
        // place, so two spans that only touch still count as meeting there.
        int[] opening = ascending(from, n);
        int[] closing = ascending(to, n);
        double[] cuts = new double[2 * n];
        double[] depth = new double[2 * n];
        double carried = 0;
        int opened = 0;
        int closed = 0;
        while (opened + closed < cuts.length) {
            int at = opened + closed;
            if (opened < n && (closed == n || from[opening[opened]] <= to[closing[closed]])) {
                int span = opening[opened++];
                cuts[at] = from[span];
                carried += weight[span];
            } else {
                int span = closing[closed++];
                cuts[at] = to[span];
                carried -= weight[span];
            }
            // Taking weights away again can leave a hair less than nothing.
            depth[at] = carried > 0 ? carried / total : 0;
        }
        int best = 0;
        for (int i = 1; i < cuts.length - 1; i++) {
            if (better(depth[i], cuts[i + 1] - cuts[i], depth[best], cuts[best + 1] - cuts[best])) best = i;
        }
        return new SpanShape(cuts, depth, (cuts[best] + cuts[best + 1]) / 2.0, depth[best]);
    }

    /** Whether a stretch is worth more than another: the deeper; of two as deep the wider, which forgives more error in the aim. */
    private static boolean better(double depth, double width, double otherDepth, double otherWidth) {
        if (depth > otherDepth + EVEN) return true;
        return depth > otherDepth - EVEN && width > otherWidth;
    }

    /** The places of {@code key}'s first {@code n} numbers from the least up, the lower place first of two equal. */
    private static int[] ascending(double[] key, int n) {
        int[] place = new int[n];
        int[] spare = new int[n];
        for (int i = 0; i < n; i++) place[i] = i;
        // Runs are merged two by two, each pass from one array to the other.
        for (int run = 1; run < n; run *= 2) {
            for (int start = 0; start < n; start += 2 * run) {
                int middle = Math.min(start + run, n);
                int stop = Math.min(start + 2 * run, n);
                int a = start;
                int b = middle;
                for (int k = start; k < stop; k++) {
                    boolean second = a == middle || (b < stop && key[place[b]] < key[place[a]]);
                    spare[k] = second ? place[b++] : place[a++];
                }
            }
            int[] swap = place;
            place = spare;
            spare = swap;
        }
        return place;
    }

    /** The guess factor in the middle of the deepest stretch. */
    double best() {
        return best;
    }

    /** The depth at {@link #best()}: the share of the recalled weight a bullet there would have hit. */
    double bestDepth() {
        return bestDepth;
    }

    /**
     * GUN-65: the middles of the deepest stretches, deepest first, no two within {@code gap} of each other.
     * The first is {@link #best()}.
     *
     * @param most how many to return at most
     * @param gap the least distance between two of them, in guess factors
     * @return up to {@code most} guess factors; never empty
     */
    double[] tops(int most, double gap) {
        double[] out = new double[Math.max(1, most)];
        int n = 0;
        out[n++] = best;
        boolean[] taken = new boolean[cuts.length];
        while (n < out.length) {
            int at = -1;
            for (int i = 0; i + 1 < cuts.length; i++) {
                if (taken[i] || !(depth[i] > 0) || !(cuts[i + 1] > cuts[i])) continue;
                if (at < 0 || depth[i] > depth[at]) at = i;
            }
            if (at < 0) break;
            taken[at] = true;
            double mid = (cuts[at] + cuts[at + 1]) / 2.0;
            boolean near = false;
            for (int j = 0; j < n && !near; j++) near = Math.abs(mid - out[j]) < gap;
            if (!near) out[n++] = mid;
        }
        return n == out.length ? out : Arrays.copyOf(out, n);
    }

    /**
     * GUN-65: the stretch around a guess factor over which the depth stays what it is there.
     *
     * @param gf a guess factor
     * @return its low and high ends; both {@code gf} outside every span
     */
    double[] stretch(double gf) {
        if (cuts.length == 0 || gf < cuts[0] || gf > cuts[cuts.length - 1]) return new double[] {gf, gf};
        int lo = 0;
        int hi = cuts.length - 1;
        while (lo < hi) {
            int mid = (lo + hi + 1) >>> 1;
            if (cuts[mid] <= gf) lo = mid; else hi = mid - 1;
        }
        return new double[] {cuts[lo], cuts[Math.min(lo + 1, cuts.length - 1)]};
    }

    /**
     * The depth at a guess factor.
     *
     * @param gf the guess factor
     * @return the share of the recalled weight whose span covers it, 0 to 1
     */
    double depthAt(double gf) {
        if (cuts.length == 0 || gf < cuts[0] || gf > cuts[cuts.length - 1]) return 0;
        int lo = 0;
        int hi = cuts.length - 1;
        while (lo < hi) {
            int mid = (lo + hi + 1) >>> 1;
            if (cuts[mid] <= gf) lo = mid; else hi = mid - 1;
        }
        return depth[lo];
    }
}
