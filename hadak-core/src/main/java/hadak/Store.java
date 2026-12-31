/*
 * Hadak. Copyright (c) 2026 Leigh Griffin. Released under RWPCL 1.1, see LICENSE.
 * Written for this project from its specification and published algorithms; see docs/hadak/PROVENANCE.md.
 */
package hadak;

import java.util.Arrays;

/**
 * A ring of samples with one array for each axis, and an exact search over it.
 *
 * <p>A store holds at most its capacity. A full store overwrites its oldest sample. Every sample has
 * a slot and a sequence number, and a (slot, sequence) pair never names two samples. All storage is
 * allocated here, in the constructor; adding and searching allocate nothing. One thread uses a store.
 */
public final class Store {
    /** Slots a block of the scan covers. */
    static final int BLOCK = 256;

    private final StoreConfig cfg;
    private final int dims;
    private final int capacity;
    private final boolean isFloat;
    private final boolean squared;
    private final double[][] cols;
    private final float[][] fcols;
    private final double[] acc;
    private final float[] facc;
    private final long[] seq;
    private final long[] stamp;
    private final double[] penalty;
    private final double[][] payload;
    private final float[] fq;
    private final float[] fs;

    private int holes;
    private final double limit;

    private long nextSeq = 1;
    private int cursor;
    private int highWater;
    private int live;
    private long faults;

    public Store(StoreConfig config) {
        this.cfg = config;
        this.dims = config.dims;
        this.capacity = config.capacity;
        this.isFloat = config.precision == Precision.FLOAT;
        this.squared = config.norm == Norm.SQUARED;
        this.limit = (config.precision == Precision.FLOAT ? Float.MAX_VALUE : Double.MAX_VALUE) / 4.0;
        this.seq = new long[capacity];
        this.stamp = new long[capacity];
        this.penalty = new double[capacity];
        this.payload = new double[config.payload][capacity];
        if (isFloat) {
            fcols = new float[dims][capacity];
            facc = new float[capacity];
            fq = new float[dims];
            fs = new float[dims];
            cols = null;
            acc = null;
        } else {
            cols = new double[dims][capacity];
            acc = new double[capacity];
            fcols = null;
            facc = null;
            fq = null;
            fs = null;
        }
    }

    public int dims() {
        return dims;
    }

    public int capacity() {
        return capacity;
    }

    public Precision precision() {
        return cfg.precision;
    }

    public Norm norm() {
        return cfg.norm;
    }

    public int payloadWidth() {
        return cfg.payload;
    }

    /** Live samples. */
    public int size() {
        return live;
    }

    /** One more than the highest slot ever used; slots at or above it have never held a sample. */
    public int highWater() {
        return highWater;
    }

    /** Faults counted so far, in either fault mode. */
    public long faults() {
        return faults;
    }

    public boolean isLive(int slot) {
        return slot >= 0 && slot < highWater && seq[slot] != 0;
    }

    /** Sequence number of the sample in a slot; 0 when the slot holds none. */
    public long sequence(int slot) {
        return seq[slot];
    }

    public long stamp(int slot) {
        return stamp[slot];
    }

    public double penalty(int slot) {
        return penalty[slot];
    }

    public double payload(int slot, int index) {
        return payload[index][slot];
    }

    /** A coordinate as stored, widened to double. A float store returns the float it rounded to. */
    public double coordinate(int slot, int axis) {
        return isFloat ? fcols[axis][slot] : cols[axis][slot];
    }

    /** Adds a sample with no stamp, penalty or payload. */
    public int add(double[] x) {
        return add(x, null, 0L, 0.0);
    }

    /**
     * Adds a sample, overwriting the oldest when full. The arrays are read, not kept.
     *
     * @return its slot, or -1 when it was refused (and a fault counted)
     */
    public int add(double[] x, double[] payloadValues, long stampValue, double penaltyValue) {
        if (x.length != dims || (payloadValues == null ? cfg.payload != 0 : payloadValues.length != cfg.payload)) {
            return fault("sample has the wrong number of values");
        }
        for (int a = 0; a < dims; a++) {
            double v = isFloat ? (double) (float) x[a] : x[a];
            if (Double.isNaN(v) || Math.abs(v) > limit) {
                return fault("non-finite coordinate on axis " + a);
            }
        }
        if (Double.isNaN(penaltyValue) || penaltyValue < 0.0) {
            return fault("penalty must be zero or more");
        }
        int slot;
        if (holes > 0) {
            // A removed sample left a free slot: fill it, so only a full store evicts (STORE-2).
            slot = cursor;
            while (seq[slot] != 0) {
                slot = slot + 1 == capacity ? 0 : slot + 1;
            }
            holes--;
            if (slot == cursor) {
                cursor = cursor + 1 == capacity ? 0 : cursor + 1;
            }
        } else {
            slot = cursor;
            cursor = cursor + 1 == capacity ? 0 : cursor + 1;
            if (seq[slot] != 0) {
                live--;
            }
        }
        if (slot >= highWater) {
            highWater = slot + 1;
        }
        for (int a = 0; a < dims; a++) {
            if (isFloat) {
                fcols[a][slot] = (float) x[a];
            } else {
                cols[a][slot] = x[a];
            }
        }
        for (int j = 0; j < cfg.payload; j++) {
            payload[j][slot] = payloadValues[j];
        }
        stamp[slot] = stampValue;
        penalty[slot] = penaltyValue;
        seq[slot] = nextSeq++;
        live++;
        return slot;
    }

    /** Removes the sample in a slot. The slot is not reused until the ring comes round to it. */
    public boolean remove(int slot) {
        if (!isLive(slot)) {
            return false;
        }
        seq[slot] = 0;
        live--;
        holes++;
        return true;
    }

    /** Removes every sample. Sequence numbers keep rising, so an old reference never names a new sample. */
    public void clear() {
        Arrays.fill(seq, 0, highWater, 0L);
        live = 0;
        cursor = 0;
        highWater = 0;
        holes = 0;
    }

    private int fault(String why) {
        faults++;
        if (cfg.faultMode == FaultMode.THROW) {
            throw new IllegalArgumentException(why);
        }
        return -1;
    }

    /**
     * Finds the k nearest live samples to the query, exactly, in distance then slot order. When fewer
     * than k are live all of them are returned and the result is flagged short. A refused query leaves
     * the result empty and flagged as faulted.
     */
    public void search(Query q, Result r) {
        int k = q.k;
        if (q.dims != dims || k < 1 || k > r.maxK() || !validQuery(q)) {
            faults++;
            r.fault();
            if (cfg.faultMode == FaultMode.THROW) {
                throw new IllegalArgumentException("query refused");
            }
            return;
        }
        r.begin(k);
        if (live == 0) {
            r.finish(k);
            return;
        }
        if (isFloat) {
            for (int a = 0; a < dims; a++) {
                fq[a] = (float) q.point[a];
                fs[a] = (float) q.scales[a];
            }
        }
        long blocks = 0;
        for (int from = 0; from < highWater; from += BLOCK) {
            int to = Math.min(from + BLOCK, highWater);
            blocks++;
            if (isFloat) {
                scanFloat(from, to, r);
            } else {
                scanDouble(q, from, to, r);
            }
        }
        r.addCounters(live, blocks);
        r.finish(k);
    }

    private boolean validQuery(Query q) {
        for (int a = 0; a < dims; a++) {
            double p = q.point[a];
            double s = q.scales[a];
            if (Double.isNaN(p) || Math.abs(p) > limit || Double.isNaN(s) || Double.isInfinite(s) || s < 0.0) {
                return false;
            }
            if (isFloat && (Float.isInfinite((float) p) || Float.isInfinite((float) s))) {
                return false;
            }
        }
        return true;
    }

    private void scanDouble(Query q, int from, int to, Result r) {
        double[] a = acc;
        Arrays.fill(a, from, to, 0.0);
        if (squared) {
            for (int axis = 0; axis < dims; axis++) {
                Kernel.addSq(a, cols[axis], q.point[axis], q.scales[axis], from, to);
            }
        } else {
            for (int axis = 0; axis < dims; axis++) {
                Kernel.addAbs(a, cols[axis], q.point[axis], q.scales[axis], from, to);
            }
        }
        double bound = r.bound();
        for (int p = from; p < to; p++) {
            double d = a[p];
            if (d <= bound && seq[p] != 0) {
                r.offer(d, p);
                bound = r.bound();
            }
        }
    }

    private void scanFloat(int from, int to, Result r) {
        float[] a = facc;
        Arrays.fill(a, from, to, 0.0f);
        if (squared) {
            for (int axis = 0; axis < dims; axis++) {
                Kernel.addSq(a, fcols[axis], fq[axis], fs[axis], from, to);
            }
        } else {
            for (int axis = 0; axis < dims; axis++) {
                Kernel.addAbs(a, fcols[axis], fq[axis], fs[axis], from, to);
            }
        }
        double bound = r.bound();
        for (int p = from; p < to; p++) {
            double d = a[p];
            if (d <= bound && seq[p] != 0) {
                r.offer(d, p);
                bound = r.bound();
            }
        }
    }
}
