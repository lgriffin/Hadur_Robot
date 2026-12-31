package hadur117.core.gun;

import java.util.Arrays;

/**
 * GUN-63: what the span gun recalls for one shot: the weighted spans of guess factors that hit in the
 * situations most like this one, laid over each other. The depth at a guess factor is the share of the
 * recalled weight whose span covers it, which is the gun's own chance that a bullet there hits.
 */
final class SpanShape {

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
        // End 2i opens span i, end 2i + 1 closes it. At the same guess factor an opening comes first, so
        // two spans that only touch still count as meeting there.
        int[] order = order(from, to, n);
        double[] cuts = new double[2 * n];
        double[] depth = new double[2 * n];
        double running = 0;
        double top = -1;
        double topWidth = -1;
        int topAt = 0;
        for (int i = 0; i < 2 * n; i++) {
            int end = order[i];
            int span = end >> 1;
            cuts[i] = (end & 1) == 0 ? from[span] : to[span];
            running += (end & 1) == 0 ? weight[span] : -weight[span];
            depth[i] = Math.max(0, running) / total;
        }
        for (int i = 0; i + 1 < 2 * n; i++) {
            double w = cuts[i + 1] - cuts[i];
            // The deepest stretch; of two as deep, the wider, which forgives more error in the aim.
            if (depth[i] > top + 1e-12 || (depth[i] > top - 1e-12 && w > topWidth)) {
                top = depth[i];
                topWidth = w;
                topAt = i;
            }
        }
        double best = (cuts[topAt] + cuts[Math.min(topAt + 1, 2 * n - 1)]) / 2.0;
        return new SpanShape(cuts, depth, best, top);
    }

    /** The ends in order of guess factor, openings before closings and lower spans before higher where they meet. */
    private static int[] order(double[] from, double[] to, int n) {
        int[] order = new int[2 * n];
        int[] other = new int[2 * n];
        for (int i = 0; i < 2 * n; i++) order[i] = i;
        // Runs are merged two by two, each pass from one array to the other.
        for (int run = 1; run < 2 * n; run *= 2) {
            for (int start = 0; start < 2 * n; start += 2 * run) {
                int middle = Math.min(start + run, 2 * n);
                int stop = Math.min(start + 2 * run, 2 * n);
                int a = start;
                int b = middle;
                for (int k = start; k < stop; k++) {
                    boolean second = a == middle || (b < stop && before(from, to, order[b], order[a]));
                    other[k] = second ? order[b++] : order[a++];
                }
            }
            int[] swap = order;
            order = other;
            other = swap;
        }
        return order;
    }

    private static boolean before(double[] from, double[] to, int a, int b) {
        double ga = (a & 1) == 0 ? from[a >> 1] : to[a >> 1];
        double gb = (b & 1) == 0 ? from[b >> 1] : to[b >> 1];
        return ga < gb || (ga == gb && (a & 1) < (b & 1));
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
