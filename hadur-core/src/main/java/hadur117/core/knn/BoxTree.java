package hadur117.core.knn;

import java.util.Arrays;

/**
 * A bounded memory of points and an exact search for the ones nearest a question (CROWD-2, GUN-63).
 *
 * <p>The points sit in the leaves of a tree, up to {@value #LEAF} in each. A full leaf is cut in two across
 * the coordinate its points differ most in, so a leaf's points are alike in all of them. Every node keeps the
 * box round its points. The gaps from a question to a box are no more than the distance to any point in it, so
 * a node whose box lies past the farthest answer still wanted is left out whole. The search goes into the
 * nearer of two boxes first, which finds good answers early and leaves out most of the rest.</p>
 *
 * <p>A point has a slot, 0 to the capacity less one; putting one at a slot that is taken replaces the point
 * there, so the owner runs its slots as a ring. The answer is every search's own order: nearest first, the
 * lower slot first of two as near. That is what looking at every point would give, bit for bit: the leaves and
 * boxes hold the coordinates rounded to floats, which only decides, with a margin for the rounding, which
 * points are out, and the distance of one that is not is summed from the coordinates as they were given. Nothing is made anew by a search, and the storage grows in pages, so a filling memory never
 * copies itself.</p>
 */
public final class BoxTree {

    /** The most points in a leaf. */
    private static final int LEAF = 64;
    /** Nodes, or buckets, in a page of storage. */
    private static final int PAGE_BITS = 6;
    private static final int PAGE = 1 << PAGE_BITS;
    private static final int NONE = -1;
    /** The most a float is off, as a share of the number it stands for, with something to spare. */
    private static final double FLOAT_OFF = 1.2e-7;

    private final int dims;
    private final boolean cityBlock;

    /** Where each slot's point is: its leaf, and its place in the leaf. */
    private final int[] leafOf;
    private final byte[] placeOf;

    /** The points as they were given, slot by slot, in pages that are made as the slots fill. */
    private final double[][] exact;
    /** The greatest size of any coordinate put in, which the floats' rounding hangs on. */
    private double greatest;

    // A node is a number; what is kept of it is in pages of PAGE nodes each.
    /** The box: the least value of every coordinate, then the greatest. */
    private float[][] box = new float[4][];
    // A leaf's points are in a bucket; buckets too are numbers, in pages of PAGE each.
    /** A bucket's points, one after the other. */
    private float[][] points = new float[4][];
    /** The slots of a bucket's points. */
    private int[][] slots = new int[4][];
    private int buckets;
    private int[] freeBuckets = new int[PAGE];
    private int freeBucketCount;
    /** Each leaf's bucket. */
    private int[] bucket = new int[4 * PAGE];
    private int[] low = new int[4 * PAGE];
    private int[] high = new int[4 * PAGE];
    private int[] parent = new int[4 * PAGE];
    private int[] count = new int[4 * PAGE];
    private int[] cutDim = new int[4 * PAGE];
    private float[] cutAt = new float[4 * PAGE];
    private int nodes;
    /** Nodes given back, chained through {@link #parent}. */
    private int free = NONE;
    private int root = NONE;

    private int[] stack = new int[64];
    private double[] stackFar = new double[64];
    private final float[] rough = new float[LEAF];
    private long[] likely = new long[4 * LEAF];
    private final float[] cutting = new float[LEAF];
    private final int[] cutOrder = new int[LEAF];
    /** The point being put in, and one being moved, as floats. */
    private final float[] point;
    private final float[] moving;

    /**
     * An empty tree.
     *
     * @param dims the coordinates of a point
     * @param capacity the slots
     * @param cityBlock true for the sum of the coordinates' gaps, false for the straight-line distance
     */
    public BoxTree(int dims, int capacity, boolean cityBlock) {
        if (dims < 1 || capacity < 1) throw new IllegalArgumentException("a point and a place for it");
        this.dims = dims;
        this.cityBlock = cityBlock;
        this.leafOf = new int[capacity];
        this.placeOf = new byte[capacity];
        this.point = new float[dims];
        this.moving = new float[dims];
        this.exact = new double[(capacity + PAGE - 1) >> PAGE_BITS][];
        Arrays.fill(leafOf, NONE);
    }

    /** The points held. */
    public int size() {
        return root == NONE ? 0 : count[root];
    }

    /** The distance from a question to the point at a slot. */
    public double distance(double[] query, int slot) {
        double sum = sum(query, slot);
        return cityBlock ? sum : Math.sqrt(sum);
    }

    private static int first(int bucket) {
        return (bucket & (PAGE - 1)) * LEAF;
    }

    /**
     * Where the first coordinate of a bucket's first point is; the next point's is next to it, the next
     * coordinate's {@link #LEAF} on.
     */
    private int at(int bucket) {
        return (bucket & (PAGE - 1)) * LEAF * dims;
    }

    /** The sum behind a distance (squared, by the straight line), added up over the coordinates as given, in their own order. */
    private double sum(double[] query, int slot) {
        double[] page = exact[slot >> PAGE_BITS];
        int at = (slot & (PAGE - 1)) * dims;
        double sum = 0;
        if (cityBlock) {
            for (int d = 0; d < dims; d++) sum += Math.abs(page[at + d] - query[d]);
        } else {
            for (int d = 0; d < dims; d++) {
                double gap = page[at + d] - query[d];
                sum += gap * gap;
            }
        }
        return sum;
    }

    /**
     * {@link #sum} for every point of a bucket at once, from their floats: coordinate by coordinate, each a plain
     * loop over the points that the processor does many at a time.
     */
    private void roughly(double[] query, float[] page, int at) {
        float[] sums = rough;
        gaps(sums, page, at, (float) query[0], cityBlock);
        for (int d = 1; d < dims; d++) {
            at += LEAF;
            if (cityBlock) addGaps(sums, page, at, (float) query[d]);
            else addSquares(sums, page, at, (float) query[d]);
        }
    }

    private static void gaps(float[] sums, float[] page, int at, float q, boolean plain) {
        for (int i = 0; i < LEAF; i++) sums[i] = Math.abs(page[at + i] - q);
        if (!plain) {
            for (int i = 0; i < LEAF; i++) sums[i] *= sums[i];
        }
    }

    private static void addGaps(float[] sums, float[] page, int at, float q) {
        for (int i = 0; i < LEAF; i++) sums[i] += Math.abs(page[at + i] - q);
    }

    private static void addSquares(float[] sums, float[] page, int at, float q) {
        for (int i = 0; i < LEAF; i++) {
            float gap = page[at + i] - q;
            sums[i] += gap * gap;
        }
    }

    /**
     * How far a node's box is from a question at least (squared, by the straight line), given up once it is
     * past {@code bar}.
     */
    private double away(double[] query, int node, double bar) {
        float[] page = box[node >> PAGE_BITS];
        int from = (node & (PAGE - 1)) * 2 * dims;
        int to = from + dims;
        double sum = 0;
        for (int d = 0; d < dims; d++) {
            double q = query[d];
            double gap = page[from + d] - q;
            if (gap <= 0) {
                gap = q - page[to + d];
                if (gap <= 0) continue;
            }
            sum += cityBlock ? gap : gap * gap;
            if (sum > bar) return sum;
        }
        return sum;
    }

    /** What a sum over floats is held against, so that nothing within {@code limit} (squared, by the straight line) is past it. */
    private double bar(double limit) {
        double off = 2 * FLOAT_OFF * greatest;
        if (cityBlock) return (limit + dims * off) * (1 + dims * FLOAT_OFF);
        double far = Math.sqrt(limit) + Math.sqrt(dims) * off;
        return far * far * (1 + (dims + 2) * FLOAT_OFF);
    }

    /**
     * The nearest points to a question.
     *
     * @param query the question
     * @param want the most points wanted
     * @param found filled with their slots, nearest first; at least {@code want} long
     * @param gaps filled with their distances, slot for slot
     * @return how many were found: {@code want}, or every point when there are fewer
     */
    public int nearest(double[] query, int want, int[] found, double[] gaps) {
        if (root == NONE || want < 1) return 0;
        // The search runs on the floats' sums alone: near[0..held) holds every point that may still be in the
        // answer, its sum above its slot in one number, so that numbers in order are points in order.
        int held = 0;
        int full = want + Math.max(8, want >> 2);
        double bar = Double.POSITIVE_INFINITY;
        int depth = 0;
        stack[depth] = root;
        stackFar[depth++] = 0;
        while (depth > 0) {
            int node = stack[--depth];
            if (stackFar[depth] > bar) continue;
            while (low[node] != NONE) {
                int near = low[node];
                int other = high[node];
                double nearFar = away(query, near, bar);
                double otherFar = away(query, other, bar);
                if (otherFar < nearFar) {
                    int n = near;
                    near = other;
                    other = n;
                    double f = nearFar;
                    nearFar = otherFar;
                    otherFar = f;
                }
                if (nearFar > bar) {
                    near = NONE;
                } else if (otherFar <= bar) {
                    if (depth == stack.length) {
                        stack = Arrays.copyOf(stack, 2 * depth);
                        stackFar = Arrays.copyOf(stackFar, 2 * depth);
                    }
                    stack[depth] = other;
                    stackFar[depth++] = otherFar;
                }
                node = near;
                if (node == NONE) break;
            }
            if (node == NONE) continue;
            float[] page = points[bucket[node] >> PAGE_BITS];
            int[] in = slots[bucket[node] >> PAGE_BITS];
            int first = first(bucket[node]);
            roughly(query, page, at(bucket[node]));
            if (held + LEAF > likely.length) likely = Arrays.copyOf(likely, Math.max(2 * likely.length, held + LEAF));
            long[] to = likely;
            float[] sums = rough;
            for (int i = 0, n = count[node]; i < n; i++) {
                if (sums[i] <= bar) to[held++] = (long) Float.floatToRawIntBits(sums[i]) << 32 | in[first + i];
            }
            if (held >= full || (held >= want && bar == Double.POSITIVE_INFINITY)) {
                bar = Math.min(bar, bar(most(Float.intBitsToFloat((int) (select(to, held, want - 1) >>> 32)))));
                int kept = 0;
                for (int i = 0; i < held; i++) {
                    if (Float.intBitsToFloat((int) (to[i] >>> 32)) <= bar) to[kept++] = to[i];
                }
                held = kept;
                // Many points as near as each other can all stay: wait for as many again before the next look.
                full = Math.max(full, held + Math.max(8, want >> 2));
            }
        }
        // Then the sums from the coordinates as given, for the few that are left. They come nearly in order.
        long[] left = likely;
        Arrays.sort(left, 0, held);
        int answers = 0;
        double limit = Double.POSITIVE_INFINITY;
        for (int i = 0; i < held; i++) {
            if (answers == want && Float.intBitsToFloat((int) (left[i] >>> 32)) > bar(limit)) break;
            int slot = (int) left[i];
            double sum = sum(query, slot);
            int k = answers;
            if (answers == want) {
                if (!after(gaps[want - 1], found[want - 1], sum, slot)) continue;
                k--;
            } else {
                answers++;
            }
            while (k > 0 && after(gaps[k - 1], found[k - 1], sum, slot)) {
                gaps[k] = gaps[k - 1];
                found[k] = found[k - 1];
                k--;
            }
            gaps[k] = sum;
            found[k] = slot;
            if (answers == want) limit = gaps[want - 1];
        }
        if (!cityBlock) {
            for (int i = 0; i < answers; i++) gaps[i] = Math.sqrt(gaps[i]);
        }
        return answers;
    }

    /** The most a sum over the coordinates as given can be (squared, by the straight line) when the one over their floats is {@code rough}. */
    private double most(double rough) {
        double off = 2 * FLOAT_OFF * greatest;
        if (cityBlock) return (rough + dims * off) * (1 + 2 * dims * FLOAT_OFF);
        double far = Math.sqrt(rough) * (1 + (dims + 2) * FLOAT_OFF) + Math.sqrt(dims) * off;
        return far * far * (1 + FLOAT_OFF);
    }

    /** The number that would be at {@code k} were the first {@code n} in order; moves them about so that none before it is greater. */
    private static long select(long[] of, int n, int k) {
        int from = 0;
        int to = n - 1;
        while (from < to) {
            int middle = (from + to) >>> 1;
            long a = of[from];
            long b = of[middle];
            long c = of[to];
            long pivot = a < b ? (b < c ? b : Math.max(a, c)) : (a < c ? a : Math.max(b, c));
            int i = from;
            int j = to;
            while (i <= j) {
                while (of[i] < pivot) i++;
                while (of[j] > pivot) j--;
                if (i <= j) {
                    long swap = of[i];
                    of[i++] = of[j];
                    of[j--] = swap;
                }
            }
            if (k <= j) to = j;
            else if (k >= i) from = i;
            else return of[k];
        }
        return of[k];
    }

    /** Whether the first point comes after the second in an answer. */
    private static boolean after(double gapA, int slotA, double gapB, int slotB) {
        return gapA > gapB || (gapA == gapB && slotA > slotB);
    }

    /**
     * Puts a point at a slot, over the one there if there is one.
     *
     * @param slot the slot
     * @param coordinates the point; copied
     */
    public void put(int slot, double[] coordinates) {
        if (leafOf[slot] != NONE) take(slot);
        if (root == NONE) {
            root = node();
            parent[root] = NONE;
        }
        if (exact[slot >> PAGE_BITS] == null) exact[slot >> PAGE_BITS] = new double[PAGE * dims];
        System.arraycopy(coordinates, 0, exact[slot >> PAGE_BITS], (slot & (PAGE - 1)) * dims, dims);
        for (int d = 0; d < dims; d++) {
            point[d] = (float) coordinates[d];
            greatest = Math.max(greatest, Math.abs(coordinates[d]));
        }
        int node = root;
        while (true) {
            widen(node, point);
            count[node]++;
            if (low[node] == NONE) {
                if (count[node] <= LEAF) break;
                count[node]--;
                cut(node);
                count[node]++;
            }
            float v = point[cutDim[node]];
            // Points the cut does not tell apart go to the side with fewer, so that many alike still make a shallow tree.
            boolean lower = v < cutAt[node] || (v == cutAt[node] && count[low[node]] < count[high[node]]);
            node = lower ? low[node] : high[node];
        }
        file(node, count[node] - 1, slot, point);
    }

    private void file(int leaf, int place, int slot, float[] from) {
        int b = bucket[leaf];
        float[] page = points[b >> PAGE_BITS];
        for (int d = 0, at = at(b) + place; d < dims; d++, at += LEAF) page[at] = from[d];
        slots[b >> PAGE_BITS][first(b) + place] = slot;
        leafOf[slot] = leaf;
        placeOf[slot] = (byte) place;
    }

    /** Copies a leaf's point out. */
    private void lift(int leaf, int place, float[] to) {
        int b = bucket[leaf];
        float[] page = points[b >> PAGE_BITS];
        for (int d = 0, at = at(b) + place; d < dims; d++, at += LEAF) to[d] = page[at];
    }

    private void widen(int node, float[] by) {
        float[] page = box[node >> PAGE_BITS];
        int from = (node & (PAGE - 1)) * 2 * dims;
        for (int d = 0; d < dims; d++) {
            if (by[d] < page[from + d]) page[from + d] = by[d];
            if (by[d] > page[from + dims + d]) page[from + dims + d] = by[d];
        }
    }

    /** Takes the point at a slot out, and draws the boxes above it in again. */
    private void take(int slot) {
        int leaf = leafOf[slot];
        int place = placeOf[slot];
        int last = --count[leaf];
        int b = bucket[leaf];
        if (place != last) {
            lift(leaf, last, moving);
            file(leaf, place, slots[b >> PAGE_BITS][first(b) + last], moving);
        }
        leafOf[slot] = NONE;
        int up = parent[leaf];
        if (last == 0) {
            // An empty leaf goes, and its parent with it: the other child takes the parent's place.
            if (up == NONE) {
                root = NONE;
                giveBack(leaf);
                return;
            }
            int other = low[up] == leaf ? high[up] : low[up];
            int above = parent[up];
            parent[other] = above;
            if (above == NONE) root = other;
            else if (low[above] == up) low[above] = other;
            else high[above] = other;
            giveBack(leaf);
            giveBack(up);
            up = above;
        } else {
            empty(leaf);
            for (int i = 0; i < last; i++) {
                lift(leaf, i, moving);
                widen(leaf, moving);
            }
        }
        for (; up != NONE; up = parent[up]) {
            count[up]--;
            float[] mine = box[up >> PAGE_BITS];
            float[] lower = box[low[up] >> PAGE_BITS];
            float[] upper = box[high[up] >> PAGE_BITS];
            int at = (up & (PAGE - 1)) * 2 * dims;
            int atLower = (low[up] & (PAGE - 1)) * 2 * dims;
            int atUpper = (high[up] & (PAGE - 1)) * 2 * dims;
            for (int d = 0; d < dims; d++) {
                mine[at + d] = Math.min(lower[atLower + d], upper[atUpper + d]);
                mine[at + dims + d] = Math.max(lower[atLower + dims + d], upper[atUpper + dims + d]);
            }
        }
    }

    /** Makes a full leaf the parent of two half full ones. */
    private void cut(int leaf) {
        float[] page = points[bucket[leaf] >> PAGE_BITS];
        int first = at(bucket[leaf]);
        int widest = 0;
        double most = -1;
        for (int d = 0; d < dims; d++) {
            double mean = 0;
            for (int i = 0; i < LEAF; i++) mean += page[first + d * LEAF + i];
            mean /= LEAF;
            double spread = 0;
            for (int i = 0; i < LEAF; i++) spread += Math.abs(page[first + d * LEAF + i] - mean);
            if (spread > most) {
                most = spread;
                widest = d;
            }
        }
        for (int i = 0; i < LEAF; i++) {
            float v = page[first + widest * LEAF + i];
            int k = i;
            while (k > 0 && cutting[k - 1] > v) {
                cutting[k] = cutting[k - 1];
                cutOrder[k] = cutOrder[k - 1];
                k--;
            }
            cutting[k] = v;
            cutOrder[k] = i;
        }
        int[] in = slots[bucket[leaf] >> PAGE_BITS];
        int a = node();
        int b = node();
        for (int i = 0; i < LEAF; i++) {
            int to = i < LEAF / 2 ? a : b;
            lift(leaf, cutOrder[i], moving);
            widen(to, moving);
            file(to, count[to]++, in[first(bucket[leaf]) + cutOrder[i]], moving);
        }
        parent[a] = leaf;
        parent[b] = leaf;
        low[leaf] = a;
        high[leaf] = b;
        cutDim[leaf] = widest;
        cutAt[leaf] = cutting[LEAF / 2];
        giveBackBucket(leaf);
    }

    private void empty(int node) {
        float[] page = box[node >> PAGE_BITS];
        int from = (node & (PAGE - 1)) * 2 * dims;
        Arrays.fill(page, from, from + dims, Float.POSITIVE_INFINITY);
        Arrays.fill(page, from + dims, from + 2 * dims, Float.NEGATIVE_INFINITY);
    }

    private void giveBackBucket(int leaf) {
        if (freeBucketCount == freeBuckets.length) freeBuckets = Arrays.copyOf(freeBuckets, 2 * freeBucketCount);
        freeBuckets[freeBucketCount++] = bucket[leaf];
        bucket[leaf] = NONE;
    }

    /** A leaf or a node whose bucket is gone is free for the next. */
    private void giveBack(int node) {
        if (bucket[node] != NONE) giveBackBucket(node);
        parent[node] = free;
        free = node;
    }

    /** A new empty leaf. */
    private int node() {
        int node = free;
        if (node != NONE) {
            free = parent[node];
        } else {
            node = nodes++;
            int page = node >> PAGE_BITS;
            if (page == box.length) {
                box = Arrays.copyOf(box, 2 * page);
                low = Arrays.copyOf(low, 2 * page * PAGE);
                high = Arrays.copyOf(high, 2 * page * PAGE);
                parent = Arrays.copyOf(parent, 2 * page * PAGE);
                count = Arrays.copyOf(count, 2 * page * PAGE);
                cutDim = Arrays.copyOf(cutDim, 2 * page * PAGE);
                cutAt = Arrays.copyOf(cutAt, 2 * page * PAGE);
                bucket = Arrays.copyOf(bucket, 2 * page * PAGE);
            }
            if (box[page] == null) box[page] = new float[PAGE * 2 * dims];
        }
        low[node] = NONE;
        high[node] = NONE;
        count[node] = 0;
        empty(node);
        bucket[node] = freeBucketCount > 0 ? freeBuckets[--freeBucketCount] : newBucket();
        return node;
    }

    private int newBucket() {
        int page = buckets >> PAGE_BITS;
        if (page == points.length) {
            points = Arrays.copyOf(points, 2 * page);
            slots = Arrays.copyOf(slots, 2 * page);
        }
        if (points[page] == null) {
            points[page] = new float[PAGE * LEAF * dims];
            slots[page] = new int[PAGE * LEAF];
        }
        return buckets++;
    }
}
