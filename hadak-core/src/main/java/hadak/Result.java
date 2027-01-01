/*
 * Hadak. Copyright (c) 2026 Leigh Griffin. Released under RWPCL 1.1, see LICENSE.
 * Written for this project from its specification and published algorithms; see docs/hadak/PROVENANCE.md.
 */
package hadak;

/**
 * The neighbours of one search, nearest first, ties by slot. Built once with room for {@code maxK}
 * neighbours and reused, so a search allocates nothing.
 */
public final class Result {
    private double most = Double.POSITIVE_INFINITY;
    private final int[] slots;
    private final double[] dists;
    private int count;
    private int want;
    private boolean shortResult;
    private boolean faulted;
    private long points;
    private long blocks;

    public Result(int maxK) {
        if (maxK < 1) {
            throw new IllegalArgumentException("maxK");
        }
        this.slots = new int[maxK];
        this.dists = new double[maxK];
    }

    public int maxK() {
        return slots.length;
    }

    /** Neighbours found. */
    public int count() {
        return count;
    }

    /** The slot of the i-th nearest neighbour. */
    public int slot(int i) {
        return slots[i];
    }

    /** The distance of the i-th nearest neighbour, in the store's arithmetic. */
    public double distance(int i) {
        return dists[i];
    }

    /** True when fewer than k samples were live, so every live sample is here. */
    public boolean isShort() {
        return shortResult;
    }

    /** True when the query was refused; the result is then empty. */
    public boolean faulted() {
        return faulted;
    }

    /** Live samples whose distance was evaluated. */
    public long points() {
        return points;
    }

    /** Blocks of the store that were read. */
    public long blocks() {
        return blocks;
    }

    void begin(int k) {
        most = Double.POSITIVE_INFINITY;
        count = 0;
        want = k;
        shortResult = false;
        faulted = false;
        points = 0;
        blocks = 0;
    }

    void fault() {
        count = 0;
        shortResult = false;
        faulted = true;
        points = 0;
        blocks = 0;
    }

    /** Says that the k-th distance is known to be no more than {@code d}. */
    void within(double d) {
        most = d;
    }

    /** The k-th distance so far, or the most it can be while fewer than k are held. */
    double bound() {
        return count < want ? most : dists[0];
    }

    /** Offers a candidate. The heap keeps the k smallest by (distance, slot), the largest at index 0. */
    void offer(double d, int slot) {
        if (count < want) {
            int i = count++;
            while (i > 0) {
                int parent = (i - 1) >>> 1;
                if (!above(d, slot, dists[parent], slots[parent])) {
                    break;
                }
                dists[i] = dists[parent];
                slots[i] = slots[parent];
                i = parent;
            }
            dists[i] = d;
            slots[i] = slot;
        } else if (above(dists[0], slots[0], d, slot)) {
            siftDown(d, slot, 0, count);
        }
    }

    private static boolean above(double d1, int s1, double d2, int s2) {
        return d1 > d2 || (d1 == d2 && s1 > s2);
    }

    private void siftDown(double d, int slot, int from, int size) {
        int i = from;
        int half = size >>> 1;
        while (i < half) {
            int child = 2 * i + 1;
            int right = child + 1;
            if (right < size && above(dists[right], slots[right], dists[child], slots[child])) {
                child = right;
            }
            if (!above(dists[child], slots[child], d, slot)) {
                break;
            }
            dists[i] = dists[child];
            slots[i] = slots[child];
            i = child;
        }
        dists[i] = d;
        slots[i] = slot;
    }

    /** Orders the heap nearest first, in place. */
    void finish(int k) {
        shortResult = count < k;
        for (int end = count - 1; end > 0; end--) {
            double d = dists[end];
            int s = slots[end];
            dists[end] = dists[0];
            slots[end] = slots[0];
            siftDown(d, s, 0, end);
        }
    }

    void addCounters(long p, long b) {
        points += p;
        blocks += b;
    }
}
