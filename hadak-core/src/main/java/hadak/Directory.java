/*
 * Hadak. Copyright (c) 2026 Leigh Griffin. Released under RWPCL 1.1, see LICENSE.
 * Written for this project from its specification and published algorithms; see docs/hadak/PROVENANCE.md.
 */
package hadak;

import java.util.Arrays;

/**
 * A block directory over a store: the live samples kept in blocks of nearby samples, each block packed side
 * by side with a box around it, and the blocks paired into groups with boxes of their own. A search opens the
 * nearer box first and passes one by only when the least distance any sample in it could have is strictly more
 * than the current k-th distance, so the answer is exactly the scan's.
 *
 * <p>It is kept up to date one sample at a time: a new sample goes into its block at once, a full block is cut
 * in two, and an evicted sample leaves its block. So no search meets samples outside it and no turn pays
 * for a whole rebuild, save when churn has used up every block, at most twice for each full turnover of the
 * ring. The blocks hold the only copy of the samples, and every table here starts small and grows, so no one
 * sample pays for a large copy either. Double precision only. One thread uses it.
 */
final class Directory {
    private static final int NONE = -1;

    private final Store store;
    private final int leaf;
    private final int dims;
    private final int maxLeaves;

    /** Block b holds axis a of its i-th sample at [b][a * leaf + i]. Its array is made when the block is first used. */
    private final double[][] packed;
    private final int[][] held;
    private final int[] size;
    private final int[] gaps;
    private final int[] owner;
    private final int[] freeLeaf;
    private int freeLeaves;
    /** Blocks from here on have never been used; the same for nodes. They cost nothing until they are. */
    private int freshLeaf;

    /** Groups and blocks as nodes; a node with a block has no halves. Its box is lo then hi, side by side. */
    private final int[] near;
    private final int[] far;
    private final int[] parent;
    private final int[] block;
    private final int[] axis;
    private final int[] total;
    private final double[] cut;
    private double[] box;
    private final int[] freeNode;
    private int freeNodes;
    private int freshNode;
    private int root = NONE;

    private int[] leafOf;
    private int[] placeOf;

    private final double[] acc;
    /** One sample on its way from one block to another. */
    private final double[] one;
    /** The samples being cut, axis by axis: a full block's on a split, every live one's on a rebuild. */
    private final double[][] cutting;
    private double[] key;
    private int[] order;
    private int[] slots;
    /** What one unit of each axis counted for in the last search: blocks are cut where it matters most. */
    private final double[] reach;

    private final int[] on;
    private final double[] onPoint;
    private final double[] onScale;
    private int active;
    private int[] last = new int[0];
    private int lastCount;
    private long points;
    private long visited;
    private int rebuilds;

    Directory(Store store, int leaf) {
        this.store = store;
        this.leaf = leaf;
        this.dims = store.dims;
        int cap = store.capacity;
        maxLeaves = (int) Math.min(cap + 1L, 3L * cap / leaf + 4);
        int nodes = 2 * maxLeaves;
        packed = new double[maxLeaves][];
        held = new int[maxLeaves][];
        size = new int[maxLeaves];
        gaps = new int[maxLeaves];
        owner = new int[maxLeaves];
        freeLeaf = new int[maxLeaves];
        near = new int[nodes];
        far = new int[nodes];
        parent = new int[nodes];
        block = new int[nodes];
        axis = new int[nodes];
        total = new int[nodes];
        cut = new double[nodes];
        box = new double[Math.min(nodes, 8) * 2 * dims];
        freeNode = new int[nodes];
        leafOf = new int[store.room()];
        placeOf = new int[store.room()];
        acc = new double[leaf];
        one = new double[dims];
        cutting = new double[dims][leaf];
        key = new double[leaf];
        order = new int[leaf];
        slots = new int[leaf];
        reach = new double[dims];
        Arrays.fill(reach, 1.0);
        on = new int[dims];
        onPoint = new double[dims];
        onScale = new double[dims];
        clear();
    }

    void clear() {
        root = NONE;
        lastCount = 0;
        freeLeaves = 0;
        freshLeaf = 0;
        freeNodes = 0;
        freshNode = 0;
    }

    private int takeNode() {
        return freeNodes > 0 ? freeNode[--freeNodes] : freshNode++;
    }

    private int takeLeaf() {
        return freeLeaves > 0 ? freeLeaf[--freeLeaves] : freshLeaf++;
    }

    /** The store has grown to this many slots. */
    void makeRoom(int slots) {
        leafOf = Arrays.copyOf(leafOf, slots);
        placeOf = Arrays.copyOf(placeOf, slots);
    }

    /** Whole rebuilds so far. */
    int rebuilds() {
        return rebuilds;
    }

    /** A coordinate of the live sample in a slot. */
    double coordinate(int slot, int a) {
        return packed[leafOf[slot]][a * leaf + placeOf[slot]];
    }

    /** Files the sample that now has this slot of the store. */
    void added(int slot, double[] x) {
        if (root == NONE) {
            root = newBlockNode(NONE);
        }
        int n = root;
        while (true) {
            total[n]++;
            widen(n, x);
            if (block[n] != NONE) {
                break;
            }
            double v = rank(x[axis[n]]);
            boolean left = v < cut[n] || (v == cut[n] && total[near[n]] <= total[far[n]]);
            n = left ? near[n] : far[n];
        }
        put(block[n], slot, x);
        if (size[block[n]] == leaf) {
            if (freeLeaves + maxLeaves - freshLeaf == 0 || freeNodes + near.length - freshNode < 2) {
                rebuild();
            } else {
                split(n);
            }
        }
    }

    /** Takes out the sample in a slot, which the store is about to overwrite or has removed. */
    void removed(int slot) {
        int b = leafOf[slot];
        int end = --size[b];
        int at = placeOf[slot];
        int[] in = held[b];
        if (gaps[b] > 0 && missing(b, at)) {
            gaps[b]--;
        }
        if (at != end) {
            int mover = in[end];
            in[at] = mover;
            placeOf[mover] = at;
            double[] own = packed[b];
            for (int a = 0, p = 0; a < dims; a++, p += leaf) {
                own[p + at] = own[p + end];
            }
        }
        int n = owner[b];
        for (int m = n; m != NONE; m = parent[m]) {
            total[m]--;
        }
        if (end == 0) {
            dropNode(n);
        }
    }

    /** An emptied block goes, and its other half takes the place of the group they made. */
    private void dropNode(int n) {
        freeLeaf[freeLeaves++] = block[n];
        int p = parent[n];
        freeNode[freeNodes++] = n;
        if (p == NONE) {
            root = NONE;
            return;
        }
        int other = near[p] == n ? far[p] : near[p];
        int up = parent[p];
        parent[other] = up;
        if (up == NONE) {
            root = other;
        } else if (near[up] == p) {
            near[up] = other;
        } else {
            far[up] = other;
        }
        freeNode[freeNodes++] = p;
    }

    private int newBlockNode(int up) {
        int n = takeNode();
        int b = takeLeaf();
        if (packed[b] == null) {
            packed[b] = new double[dims * leaf];
            held[b] = new int[leaf];
        }
        size[b] = 0;
        gaps[b] = 0;
        owner[b] = n;
        block[n] = b;
        parent[n] = up;
        total[n] = 0;
        int end = (n + 1) * 2 * dims;
        if (end > box.length) {
            box = Arrays.copyOf(box, Math.min(near.length * 2 * dims, 2 * box.length));
        }
        shut(n);
        return n;
    }

    /** An empty box, which the first sample opens. */
    private void shut(int n) {
        int p = n * 2 * dims;
        Arrays.fill(box, p, p + dims, Double.POSITIVE_INFINITY);
        Arrays.fill(box, p + dims, p + 2 * dims, Double.NEGATIVE_INFINITY);
    }

    /** A missing coordinate adds nothing to a distance, so its box reaches everywhere on that axis. */
    private void widen(int n, double[] x) {
        int p = n * 2 * dims;
        for (int a = 0; a < dims; a++, p++) {
            double v = x[a];
            if (v != v) {
                box[p] = Double.NEGATIVE_INFINITY;
                box[p + dims] = Double.POSITIVE_INFINITY;
            } else {
                if (v < box[p]) {
                    box[p] = v;
                }
                if (v > box[p + dims]) {
                    box[p + dims] = v;
                }
            }
        }
    }

    private void put(int b, int slot, double[] x) {
        int at = size[b]++;
        held[b][at] = slot;
        leafOf[slot] = b;
        placeOf[slot] = at;
        boolean gap = false;
        double[] own = packed[b];
        for (int a = 0, p = at; a < dims; a++, p += leaf) {
            double v = x[a];
            own[p] = v;
            gap |= v != v;
        }
        if (gap) {
            gaps[b]++;
        }
    }

    private boolean missing(int b, int at) {
        double[] own = packed[b];
        for (int a = 0, p = at; a < dims; a++, p += leaf) {
            if (own[p] != own[p]) {
                return true;
            }
        }
        return false;
    }

    private static double rank(double v) {
        return v == v ? v : Double.NEGATIVE_INFINITY;
    }

    /** Cuts a full block at the middle sample of its widest axis, ties by place. */
    private void split(int n) {
        int b = block[n];
        int m = size[b];
        for (int a = 0; a < dims; a++) {
            System.arraycopy(packed[b], a * leaf, cutting[a], 0, m);
        }
        System.arraycopy(held[b], 0, slots, 0, m);
        for (int i = 0; i < m; i++) {
            order[i] = i;
        }
        freeLeaf[freeLeaves++] = b;
        halve(n, 0, m);
        fillBlock(near[n], 0, m / 2);
        fillBlock(far[n], m / 2, m);
    }

    /** Makes node n the group of two new block nodes, over order[from, to) with the lesser half first. */
    private void halve(int n, int from, int to) {
        int best = 0;
        double widest = -1.0;
        for (int a = 0; a < dims; a++) {
            double[] col = cutting[a];
            double lo = Double.POSITIVE_INFINITY;
            double hi = Double.NEGATIVE_INFINITY;
            for (int i = from; i < to; i++) {
                double v = col[order[i]];
                if (v < lo) {
                    lo = v;
                }
                if (v > hi) {
                    hi = v;
                }
            }
            double w = hi > lo ? (hi - lo) * reach[a] : 0.0;
            if (w > widest) {
                widest = w;
                best = a;
            }
        }
        double[] col = cutting[best];
        for (int i = from; i < to; i++) {
            key[i] = rank(col[order[i]]);
        }
        int mid = from + (to - from) / 2;
        select(from, to, mid);
        block[n] = NONE;
        axis[n] = best;
        cut[n] = key[mid];
        near[n] = newBlockNode(n);
        far[n] = newBlockNode(n);
    }

    private void load(int from) {
        for (int a = 0; a < dims; a++) {
            one[a] = cutting[a][from];
        }
    }

    private void fillBlock(int n, int from, int to) {
        for (int i = from; i < to; i++) {
            load(order[i]);
            widen(n, one);
            put(block[n], slots[order[i]], one);
        }
        total[n] = to - from;
    }

    /** Starts again from the live samples, in slot order. */
    private void rebuild() {
        rebuilds++;
        int live = store.size();
        if (order.length < live) {
            order = new int[live];
            slots = new int[live];
            key = new double[live];
            for (int a = 0; a < dims; a++) {
                cutting[a] = new double[live];
            }
        }
        int n = 0;
        for (int p = 0; p < store.highWater; p++) {
            if (store.seq[p] != 0) {
                for (int a = 0; a < dims; a++) {
                    cutting[a][n] = coordinate(p, a);
                }
                slots[n] = p;
                order[n] = n;
                n++;
            }
        }
        int keep = lastCount;
        clear();
        lastCount = keep;
        root = newBlockNode(NONE);
        grow(root, 0, n);
    }

    private void grow(int n, int from, int to) {
        if (to - from < leaf) {
            fillBlock(n, from, to);
            return;
        }
        for (int i = from; i < to; i++) {
            load(order[i]);
            widen(n, one);
        }
        total[n] = to - from;
        freeLeaf[freeLeaves++] = block[n];
        halve(n, from, to);
        int mid = from + (to - from) / 2;
        grow(near[n], from, mid);
        grow(far[n], mid, to);
    }

    /** Puts the element of rank {@code nth} (by key, then place) at nth, lesser ones before it. */
    private void select(int from, int to, int nth) {
        int l = from;
        int r = to - 1;
        while (l < r) {
            int middle = l + (r - l) / 2;
            double pk = key[middle];
            int ps = order[middle];
            int i = l;
            int j = r;
            while (i <= j) {
                while (less(key[i], order[i], pk, ps)) {
                    i++;
                }
                while (less(pk, ps, key[j], order[j])) {
                    j--;
                }
                if (i <= j) {
                    double tk = key[i];
                    key[i] = key[j];
                    key[j] = tk;
                    int ts = order[i];
                    order[i] = order[j];
                    order[j] = ts;
                    i++;
                    j--;
                }
            }
            if (nth <= j) {
                r = j;
            } else if (nth >= i) {
                l = i;
            } else {
                return;
            }
        }
    }

    private static boolean less(double k1, int s1, double k2, int s2) {
        return k1 < k2 || (k1 == k2 && s1 < s2);
    }

    /** Called with the result already begun and at least one live sample; leaves it ordered nearest first. */
    void search(Query q, Result r) {
        points = 0;
        visited = 0;
        active = 0;
        int corner = root * 2 * dims;
        for (int a = 0; a < dims; a++) {
            double v = q.point[a];
            double s = q.scales[a];
            reach[a] = s;
            // An axis that adds exactly nothing for any sample is left out.
            if (v == v && s != 0.0 && !(box[corner + a] == v && box[corner + dims + a] == v)) {
                on[active] = a;
                onPoint[active] = v;
                onScale[active++] = s;
            }
        }
        if (lastCount >= q.k) {
            r.within(farthestOfLast(q));
        }
        walk(root, r);
        r.addCounters(points, visited);
        r.finish(q.k);
        if (last.length < r.count()) {
            last = new int[r.maxK()];
        }
        lastCount = r.count();
        for (int i = 0; i < lastCount; i++) {
            last[i] = r.slot(i);
        }
    }

    /** No k-th neighbour is farther than the farthest of any k live samples: take the last answer's. */
    private double farthestOfLast(Query q) {
        double most = 0.0;
        for (int i = 0; i < q.k; i++) {
            int slot = last[i];
            if (store.seq[slot] == 0) {
                return Double.POSITIVE_INFINITY;
            }
            double d = 0.0;
            double[] own = packed[leafOf[slot]];
            int at = placeOf[slot];
            for (int j = 0; j < active; j++) {
                double x = own[on[j] * leaf + at];
                if (x == x) {
                    double t = store.squared ? onScale[j] * (onPoint[j] - x) : Math.abs(onPoint[j] - x);
                    d += store.squared ? t * t : onScale[j] * t;
                }
            }
            if (d > most) {
                most = d;
            }
        }
        return most;
    }

    private void walk(int n, Result r) {
        while (block[n] == NONE) {
            int a = near[n];
            int b = far[n];
            double da = gap(a);
            double db = gap(b);
            if (db < da) {
                int t = a;
                a = b;
                b = t;
                double d = da;
                da = db;
                db = d;
            }
            if (da > r.bound()) {
                return;
            }
            walk(a, r);
            if (db > r.bound()) {
                return;
            }
            n = b;
        }
        read(block[n], r);
    }

    /** The least distance from the query to anything in a node's box. Rounds no higher than any sample's own sum. */
    private double gap(int n) {
        int p = n * 2 * dims;
        double sum = 0.0;
        boolean squared = store.squared;
        for (int j = 0; j < active; j++) {
            double v = onPoint[j];
            int c = p + on[j];
            double below = box[c] - v;
            double above = v - box[c + dims];
            double g = below > above ? below : above;
            if (g > 0.0) {
                double t = onScale[j] * g;
                sum += squared ? t * t : t;
            }
        }
        return sum;
    }

    private void read(int b, Result r) {
        int m = size[b];
        int[] in = held[b];
        double[] own = packed[b];
        double[] d = acc;
        Arrays.fill(d, 0, m, 0.0);
        int j = 0;
        if (store.squared) {
            for (; j + 4 <= active; j += 4) {
                Kernel.addSq4(d, own, on[j] * leaf, on[j + 1] * leaf, on[j + 2] * leaf,
                        on[j + 3] * leaf, onPoint, onScale, j, m);
            }
            for (; j < active; j++) {
                Kernel.addSqAt(d, own, on[j] * leaf, onPoint[j], onScale[j], m);
            }
        } else {
            for (; j < active; j++) {
                Kernel.addAbsAt(d, own, on[j] * leaf, onPoint[j], onScale[j], m);
            }
        }
        if (gaps[b] > 0) {
            fill(own, m);
        }
        points += m;
        visited++;
        double bound = r.bound();
        for (int i = 0; i < m; i++) {
            if (d[i] <= bound) {
                r.offer(d[i], in[i]);
                bound = r.bound();
            }
        }
    }

    /** Sums again, in axis order, each sample that came out as NaN: a missing coordinate adds nothing. */
    private void fill(double[] own, int m) {
        for (int i = 0; i < m; i++) {
            if (acc[i] == acc[i]) {
                continue;
            }
            double sum = 0.0;
            for (int j = 0; j < active; j++) {
                double x = own[on[j] * leaf + i];
                if (x == x) {
                    double t = onPoint[j] - x;
                    if (store.squared) {
                        t *= onScale[j];
                        sum += t * t;
                    } else {
                        sum += onScale[j] * Math.abs(t);
                    }
                }
            }
            acc[i] = sum;
        }
    }
}
