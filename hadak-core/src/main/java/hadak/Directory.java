/*
 * Hadak. Copyright (c) 2026 Leigh Griffin. Released under RWPCL 1.1, see LICENSE.
 * Written for this project from its specification and published algorithms; see docs/hadak/PROVENANCE.md.
 */
package hadak;

import java.util.Arrays;

/**
 * A block directory over a store: the live samples cut into blocks of nearby samples, each block with a
 * box around it. A search visits blocks nearest box first and skips a block only when the least
 * distance any sample in its box could have is strictly more than the current k-th distance, so
 * the answer is exactly the scan's. Samples added since the last build are read by the plain scan; samples
 * evicted or removed since are told apart by their sequence number. Rebuilt only inside {@link #maintain()}.
 * Double precision only. One thread uses it.
 */
final class Directory {
    private final Store store;
    private final int leaf;
    private final int every;
    private final int dims;

    /** Packed copies of the indexed samples, a block's samples side by side. */
    private final double[][] pcols;
    private final int[] pslot;
    private final long[] pseq;
    private final double[] pacc;
    private final int[] order;
    private final double[] key;
    private final int[] stackLo;
    private final int[] stackHi;

    private final int[] bstart;
    private final int[] bend;
    private final double[] lo;
    private final double[] hi;
    private final boolean[] hasNan;
    private final boolean[] blockMissing;
    private final double[] bbound;
    private final int[] heap;
    private final double[] spread;

    private final int maxBlocks;
    private int blocks;
    private int packedEnd;
    private boolean ready;
    private long builtSeq;
    private long coveredSeq;
    private int tailStart;

    Directory(Store store, int leaf, int every) {
        this.store = store;
        this.leaf = leaf;
        this.every = every;
        this.dims = store.dims;
        int cap = store.capacity;
        maxBlocks = 2 * cap / Math.max(1, leaf / 2) + 8;
        pcols = new double[dims][2 * cap];
        pslot = new int[2 * cap];
        pseq = new long[2 * cap];
        pacc = new double[2 * cap];
        order = new int[2 * cap];
        key = new double[2 * cap];
        stackLo = new int[maxBlocks + 64];
        stackHi = new int[maxBlocks + 64];
        bstart = new int[maxBlocks];
        bend = new int[maxBlocks];
        lo = new double[maxBlocks * dims];
        hi = new double[maxBlocks * dims];
        hasNan = new boolean[maxBlocks * dims];
        blockMissing = new boolean[maxBlocks];
        bbound = new double[maxBlocks];
        heap = new int[maxBlocks];
        spread = new double[dims];
    }

    boolean ready() {
        return ready;
    }

    void invalidate() {
        ready = false;
    }

    /** Rebuilds when enough samples have arrived since the last build, or on the first call with enough samples. */
    void maintain() {
        long added = store.nextSeq - 1 - builtSeq;
        long newer = Math.min(store.nextSeq - 1 - coveredSeq, store.capacity);
        if (!ready ? store.size() >= 2 * leaf : added >= every || packedEnd + newer + leaf > 2L * store.capacity
                || blocks + newer / Math.max(1, leaf) + 2 >= maxBlocks) {
            build();
        } else if (ready && store.nextSeq - 1 - coveredSeq >= leaf) {
            seal();
        }
    }

    private void build() {
        int n = 0;
        for (int p = 0; p < store.highWater; p++) {
            if (store.seq[p] != 0) {
                order[n++] = p;
            }
        }
        builtSeq = store.nextSeq - 1;
        coveredSeq = builtSeq;
        tailStart = store.cursor;
        packedEnd = 0;
        blocks = 0;
        if (n == 0) {
            ready = false;
            return;
        }
        for (int a = 0; a < dims; a++) {
            double mn = Double.POSITIVE_INFINITY;
            double mx = Double.NEGATIVE_INFINITY;
            double[] col = store.cols[a];
            for (int i = 0; i < n; i++) {
                double v = col[order[i]];
                if (v == v) {
                    mn = Math.min(mn, v);
                    mx = Math.max(mx, v);
                }
            }
            spread[a] = mx > mn ? mx - mn : 1.0;
        }
        // Cut by position: split the widest axis (against its whole spread) at the median, ties by slot.
        int sp = 0;
        stackLo[sp] = 0;
        stackHi[sp++] = n;
        int out = 0;
        while (sp > 0) {
            sp--;
            int from = stackLo[sp];
            int to = stackHi[sp];
            int m = to - from;
            if (m <= leaf) {
                out = emit(from, to, out);
                continue;
            }
            int best = 0;
            double bestWidth = -1.0;
            for (int a = 0; a < dims; a++) {
                double mn = Double.POSITIVE_INFINITY;
                double mx = Double.NEGATIVE_INFINITY;
                double[] col = store.cols[a];
                for (int i = from; i < to; i++) {
                    double v = col[order[i]];
                    if (v == v) {
                        mn = Math.min(mn, v);
                        mx = Math.max(mx, v);
                    }
                }
                double w = mx > mn ? (mx - mn) / spread[a] : 0.0;
                if (w > bestWidth) {
                    bestWidth = w;
                    best = a;
                }
            }
            double[] col = store.cols[best];
            for (int i = from; i < to; i++) {
                double v = col[order[i]];
                key[i] = v == v ? v : Double.NEGATIVE_INFINITY;
            }
            int mid = from + m / 2;
            select(from, to, mid);
            // Push the later half first so blocks come out in a stable left-to-right order.
            stackLo[sp] = mid;
            stackHi[sp++] = to;
            stackLo[sp] = from;
            stackHi[sp++] = mid;
            if (sp + 2 >= stackLo.length) {
                throw new IllegalStateException("directory stack");
            }
        }
        blocks = out;
        packedEnd = n;
        ready = true;
    }

    /**
     * Puts the samples added since the last build or seal into blocks of their own, in the order they arrived.
     * Cheap, and their boxes are looser than a build's, so a full build still follows every {@code every} adds.
     */
    private void seal() {
        int newer = (int) Math.min(store.nextSeq - 1 - coveredSeq, store.capacity);
        int n = 0;
        int slot = tailStart;
        for (int i = 0; i < newer; i++) {
            if (store.seq[slot] != 0) {
                order[packedEnd + n++] = slot;
            }
            slot = slot + 1 == store.capacity ? 0 : slot + 1;
        }
        int from = packedEnd;
        int end = packedEnd + n;
        int b = blocks;
        while (from < end) {
            int to = Math.min(end, from + leaf);
            b = emit(from, to, b);
            from = to;
        }
        blocks = b;
        packedEnd = end;
        coveredSeq = store.nextSeq - 1;
        tailStart = store.cursor;
    }

    /** Turns order[from, to) into one block, packing copies of its samples. Returns the next block number. */
    private int emit(int from, int to, int b) {
        bstart[b] = from;
        bend[b] = to;
        boolean miss = false;
        for (int a = 0; a < dims; a++) {
            double mn = Double.POSITIVE_INFINITY;
            double mx = Double.NEGATIVE_INFINITY;
            boolean nan = false;
            double[] col = store.cols[a];
            double[] dst = pcols[a];
            for (int i = from; i < to; i++) {
                double v = col[order[i]];
                dst[i] = v;
                if (v == v) {
                    mn = Math.min(mn, v);
                    mx = Math.max(mx, v);
                } else {
                    nan = true;
                }
            }
            lo[b * dims + a] = mn;
            hi[b * dims + a] = mx;
            hasNan[b * dims + a] = nan || mn > mx;
            miss |= nan;
        }
        blockMissing[b] = miss;
        for (int i = from; i < to; i++) {
            int slot = order[i];
            pslot[i] = slot;
            pseq[i] = store.seq[slot];
        }
        return b + 1;
    }

    /** Puts the element of rank {@code nth} (by key, then slot) at nth, smaller ones before it. */
    private void select(int from, int to, int nth) {
        int l = from;
        int r = to - 1;
        while (l < r) {
            int pi = l + (r - l) / 2;
            double pk = key[pi];
            int ps = order[pi];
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

    /** Called with the result already begun and at least one live sample. */
    void search(Query q, Result r) {
        long points = 0;
        long visited = 0;
        double[] pt = q.point;
        double[] sc = q.scales;
        boolean squared = store.squared;
        int h = 0;
        for (int b = 0; b < blocks; b++) {
            double bound = 0.0;
            int base = b * dims;
            for (int a = 0; a < dims; a++) {
                double v = pt[a];
                if (v != v || hasNan[base + a]) {
                    continue;
                }
                double gap = 0.0;
                if (v < lo[base + a]) {
                    gap = lo[base + a] - v;
                } else if (v > hi[base + a]) {
                    gap = v - hi[base + a];
                }
                if (squared) {
                    double t = sc[a] * gap;
                    bound += t * t;
                } else {
                    bound += sc[a] * gap;
                }
            }
            bbound[b] = bound;
            heap[h++] = b;
        }
        // Visit blocks nearest box first, until the next box is strictly farther than the k-th distance.
        for (int i = h / 2 - 1; i >= 0; i--) {
            down(i, h);
        }
        while (h > 0) {
            int b = heap[0];
            if (bbound[b] > r.bound()) {
                break;
            }
            h--;
            heap[0] = heap[h];
            if (h > 1) {
                down(0, h);
            }
            visited++;
            scanBlock(q, b, r);
            points += bend[b] - bstart[b];
        }
        // The unindexed samples come last: the blocks have already tightened the k-th distance, so few of them
        // are offered. Samples added since the build: the slots from tailStart on, one for each sequence number past builtSeq.
        long newer = Math.min(store.nextSeq - 1 - coveredSeq, store.capacity);
        int from = tailStart;
        int left = (int) newer;
        while (left > 0) {
            int to = Math.min(store.capacity, from + left);
            for (int s = from; s < to; s += Store.BLOCK) {
                int e = Math.min(to, s + Store.BLOCK);
                store.scanDouble(q, s, e, r);
                points += e - s;
                visited++;
            }
            left -= to - from;
            from = 0;
        }
        r.addCounters(points, visited);
    }

    private void down(int i, int size) {
        int b = heap[i];
        double d = bbound[b];
        int half = size >>> 1;
        while (i < half) {
            int c = 2 * i + 1;
            if (c + 1 < size && bbound[heap[c + 1]] < bbound[heap[c]]) {
                c++;
            }
            if (bbound[heap[c]] >= d) {
                break;
            }
            heap[i] = heap[c];
            i = c;
        }
        heap[i] = b;
    }

    private void scanBlock(Query q, int b, Result r) {
        int from = bstart[b];
        int to = bend[b];
        double[] a = pacc;
        Arrays.fill(a, from, to, 0.0);
        if (store.squared) {
            for (int axis = 0; axis < dims; axis++) {
                if (q.point[axis] == q.point[axis]) {
                    Kernel.addSq(a, pcols[axis], q.point[axis], q.scales[axis], from, to);
                }
            }
        } else {
            for (int axis = 0; axis < dims; axis++) {
                if (q.point[axis] == q.point[axis]) {
                    Kernel.addAbs(a, pcols[axis], q.point[axis], q.scales[axis], from, to);
                }
            }
        }
        if (blockMissing[b]) {
            fixPacked(q, from, to);
        }
        double bound = r.bound();
        long[] seq = store.seq;
        for (int p = from; p < to; p++) {
            double d = a[p];
            if (d <= bound) {
                int slot = pslot[p];
                if (seq[slot] == pseq[p]) {
                    r.offer(d, slot);
                    bound = r.bound();
                }
            }
        }
    }

    /** As the store does for its own slots: a missing coordinate adds nothing, summed in axis order. */
    private void fixPacked(Query q, int from, int to) {
        for (int p = from; p < to; p++) {
            boolean any = false;
            for (int axis = 0; axis < dims && !any; axis++) {
                any = pcols[axis][p] != pcols[axis][p];
            }
            if (!any) {
                continue;
            }
            double sum = 0.0;
            for (int axis = 0; axis < dims; axis++) {
                double x = pcols[axis][p];
                double qa = q.point[axis];
                if (x == x && qa == qa) {
                    if (store.squared) {
                        double t = q.scales[axis] * (qa - x);
                        sum += t * t;
                    } else {
                        sum += q.scales[axis] * Math.abs(qa - x);
                    }
                }
            }
            pacc[p] = sum;
        }
    }
}
