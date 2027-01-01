/*
 * Hadak. Copyright (c) 2026 Leigh Griffin. Released under RWPCL 1.1, see LICENSE.
 * Written for this project from its specification and published algorithms; see docs/hadak/PROVENANCE.md.
 */
package hadak;

import java.util.Arrays;

/**
 * A ring of samples and an exact search over it. The samples are held in one array for each axis, or in the
 * blocks of a {@link Directory} when the config asks for one.
 *
 * <p>A store holds at most its capacity. A full store overwrites its oldest sample. Every sample has
 * a slot and a sequence number, and a (slot, sequence) pair never names two samples. Storage starts
 * small and doubles as the store fills, never past the capacity, so a large store that holds little costs
 * little to make; searching allocates nothing. One thread uses a store.
 */
public final class Store {
    /** Slots a block of the scan covers. */
    static final int BLOCK = 256;
    /** Slots a new store has room for. */
    private static final int FIRST_ROOM = 64;

    private final Precision precision;
    private final Norm norm;
    private final int payloadWidth;
    private final FaultMode faultMode;
    final int dims;
    final int capacity;
    private final boolean isFloat;
    final boolean squared;
    final double[][] cols;
    private final float[][] fcols;
    private double[] acc;
    private float[] facc;
    long[] seq;
    /** Made when a sample first brings one that is not zero. */
    private long[] stamp;
    private double[] penalty;
    private final double[][] payload;
    private final float[] fq;
    private final float[] fs;
    private final boolean skipAxis;
    boolean[] missing;
    int missingCount;
    /** Slots the arrays have room for now. */
    private int room;

    private final double limit;

    long nextSeq = 1;
    int cursor;
    int highWater;
    private int live;
    private long faults;
    /** Keeps the samples in place of the columns, which a store with a directory does not have. */
    private final Directory directory;

    public Store(StoreConfig config) {
        this.precision = config.precision;
        this.norm = config.norm;
        this.payloadWidth = config.payload;
        this.faultMode = config.faultMode;
        this.dims = config.dims;
        this.capacity = config.capacity;
        this.isFloat = config.precision == Precision.FLOAT;
        this.squared = config.norm == Norm.SQUARED;
        this.limit = (config.precision == Precision.FLOAT ? Float.MAX_VALUE : Double.MAX_VALUE) / 4.0;
        this.skipAxis = config.missing == MissingPolicy.SKIP_AXIS;
        boolean blocks = config.directoryLeaf > 0 && config.precision == Precision.DOUBLE;
        this.room = Math.min(capacity, FIRST_ROOM);
        this.missing = skipAxis ? new boolean[room] : null;
        this.seq = new long[room];
        this.payload = new double[config.payload][room];
        if (isFloat) {
            fcols = new float[dims][room];
            facc = new float[room];
            fq = new float[dims];
            fs = new float[dims];
            cols = null;
            acc = null;
        } else {
            cols = blocks ? null : new double[dims][room];
            acc = blocks ? null : new double[room];
            fcols = null;
            facc = null;
            fq = null;
            fs = null;
        }
        this.directory = blocks ? new Directory(this, config.directoryLeaf) : null;
    }

    public int dims() {
        return dims;
    }

    public int capacity() {
        return capacity;
    }

    public Precision precision() {
        return precision;
    }

    public Norm norm() {
        return norm;
    }

    public int payloadWidth() {
        return payloadWidth;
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
        return slot >= room && slot < capacity ? 0 : seq[slot];
    }

    public long stamp(int slot) {
        return stamp == null ? 0L : stamp[slot];
    }

    public double penalty(int slot) {
        return penalty == null ? 0.0 : penalty[slot];
    }

    public double payload(int slot, int index) {
        return payload[index][slot];
    }

    /** A live sample's coordinate as stored, widened to double. A float store returns the float it rounded to. */
    public double coordinate(int slot, int axis) {
        return directory != null ? directory.coordinate(slot, axis)
                : isFloat ? fcols[axis][slot] : cols[axis][slot];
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
        if (x.length != dims || (payloadValues == null ? payloadWidth != 0 : payloadValues.length != payloadWidth)) {
            return fault("sample has the wrong number of values");
        }
        boolean hasMissing = false;
        for (int a = 0; a < dims; a++) {
            double v = isFloat ? (double) (float) x[a] : x[a];
            if (Double.isNaN(v) && skipAxis) {
                hasMissing = true;
            } else if (Double.isNaN(v) || Math.abs(v) > limit) {
                return fault("non-finite coordinate on axis " + a);
            }
        }
        if (Double.isNaN(penaltyValue) || penaltyValue < 0.0) {
            return fault("penalty must be zero or more");
        }
        int slot = cursor;
        if (slot >= room) {
            makeRoom();
        }
        cursor = cursor + 1 == capacity ? 0 : cursor + 1;
        if (seq[slot] != 0) {
            live--;
            if (directory != null) {
                directory.removed(slot);
            }
        }
        if (slot >= highWater) {
            highWater = slot + 1;
        }
        for (int a = 0; a < dims; a++) {
            if (isFloat) {
                fcols[a][slot] = (float) x[a];
            } else if (directory == null) {
                cols[a][slot] = x[a];
            }
        }
        for (int j = 0; j < payloadWidth; j++) {
            payload[j][slot] = payloadValues[j];
        }
        if (skipAxis) {
            if (missing[slot] != hasMissing) {
                missingCount += hasMissing ? 1 : -1;
                missing[slot] = hasMissing;
            }
        }
        if (stamp == null && stampValue != 0L) {
            stamp = new long[room];
        }
        if (stamp != null) {
            stamp[slot] = stampValue;
        }
        if (penalty == null && penaltyValue != 0.0) {
            penalty = new double[room];
        }
        if (penalty != null) {
            penalty[slot] = penaltyValue;
        }
        seq[slot] = nextSeq++;
        live++;
        if (directory != null) {
            directory.added(slot, x);
        }
        return slot;
    }

    /** Doubles the arrays, up to the capacity. */
    private void makeRoom() {
        room = (int) Math.min(capacity, 2L * room);
        seq = Arrays.copyOf(seq, room);
        if (stamp != null) {
            stamp = Arrays.copyOf(stamp, room);
        }
        if (penalty != null) {
            penalty = Arrays.copyOf(penalty, room);
        }
        if (skipAxis) {
            missing = Arrays.copyOf(missing, room);
        }
        for (int j = 0; j < payloadWidth; j++) {
            payload[j] = Arrays.copyOf(payload[j], room);
        }
        for (int a = 0; a < dims; a++) {
            if (isFloat) {
                fcols[a] = Arrays.copyOf(fcols[a], room);
            } else if (directory == null) {
                cols[a] = Arrays.copyOf(cols[a], room);
            }
        }
        // The running sums hold nothing between searches.
        if (isFloat) {
            facc = new float[room];
        } else if (directory == null) {
            acc = new double[room];
        }
        if (directory != null) {
            directory.makeRoom(room);
        }
    }

    /** Slots there is room for before the arrays next grow. */
    int room() {
        return room;
    }

    /** Removes the sample in a slot. The slot stays empty until the ring comes round to it. */
    public boolean remove(int slot) {
        if (!isLive(slot)) {
            return false;
        }
        seq[slot] = 0;
        live--;
        if (directory != null) {
            directory.removed(slot);
        }
        return true;
    }

    /** Whether searches are answered through a block directory. */
    public boolean indexed() {
        return directory != null;
    }

    /** Times the block directory has been rebuilt whole; 0 for a store without one. */
    public int rebuilds() {
        return directory == null ? 0 : directory.rebuilds();
    }

    /** Removes every sample. Sequence numbers keep rising, so an old reference never names a new sample. */
    public void clear() {
        Arrays.fill(seq, 0, highWater, 0L);
        if (skipAxis) {
            Arrays.fill(missing, 0, highWater, false);
            missingCount = 0;
        }
        live = 0;
        cursor = 0;
        highWater = 0;
        if (directory != null) {
            directory.clear();
        }
    }

    private int fault(String why) {
        faults++;
        if (faultMode == FaultMode.THROW) {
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
            if (faultMode == FaultMode.THROW) {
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
        if (directory != null) {
            directory.search(q, r);
            return;
        }
        long blocks = 0;
        for (int from = 0; from < highWater; from += BLOCK) {
            int to = Math.min(from + BLOCK, highWater);
            blocks++;
            if (isFloat) {
                scanFloat(q, from, to, r);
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
            if (Double.isNaN(p) && skipAxis) {
                p = 0.0;
            }
            if (Double.isNaN(p) || Math.abs(p) > limit || Double.isNaN(s) || Double.isInfinite(s) || s < 0.0) {
                return false;
            }
            if (isFloat && (Float.isInfinite((float) p) || Float.isInfinite((float) s))) {
                return false;
            }
        }
        return true;
    }

    /**
     * Recomputes, exactly and in axis order, the distance of each live sample in the block that has a
     * missing coordinate: the vector loops add NaN for it, and it must add nothing.
     */
    void fixMissing(Query q, int from, int to) {
        for (int p = from; p < to; p++) {
            if (!missing[p] || seq[p] == 0) {
                continue;
            }
            if (isFloat) {
                float sum = 0.0f;
                for (int axis = 0; axis < dims; axis++) {
                    float x = fcols[axis][p];
                    if (x == x && fq[axis] == fq[axis]) {
                        if (squared) {
                            float t = fs[axis] * (fq[axis] - x);
                            sum += t * t;
                        } else {
                            sum += fs[axis] * Math.abs(fq[axis] - x);
                        }
                    }
                }
                facc[p] = sum;
            } else {
                double sum = 0.0;
                for (int axis = 0; axis < dims; axis++) {
                    double x = cols[axis][p];
                    double qa = q.point[axis];
                    if (x == x && qa == qa) {
                        if (squared) {
                            double t = q.scales[axis] * (qa - x);
                            sum += t * t;
                        } else {
                            sum += q.scales[axis] * Math.abs(qa - x);
                        }
                    }
                }
                acc[p] = sum;
            }
        }
    }

    void scanDouble(Query q, int from, int to, Result r) {
        double[] a = acc;
        Arrays.fill(a, from, to, 0.0);
        if (squared) {
            for (int axis = 0; axis < dims; axis++) {
                if (q.point[axis] == q.point[axis]) {
                    Kernel.addSq(a, cols[axis], q.point[axis], q.scales[axis], from, to);
                }
            }
        } else {
            for (int axis = 0; axis < dims; axis++) {
                if (q.point[axis] == q.point[axis]) {
                    Kernel.addAbs(a, cols[axis], q.point[axis], q.scales[axis], from, to);
                }
            }
        }
        if (missingCount > 0) {
            fixMissing(q, from, to);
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

    private void scanFloat(Query q, int from, int to, Result r) {
        float[] a = facc;
        Arrays.fill(a, from, to, 0.0f);
        if (squared) {
            for (int axis = 0; axis < dims; axis++) {
                if (fq[axis] == fq[axis]) {
                    Kernel.addSq(a, fcols[axis], fq[axis], fs[axis], from, to);
                }
            }
        } else {
            for (int axis = 0; axis < dims; axis++) {
                if (fq[axis] == fq[axis]) {
                    Kernel.addAbs(a, fcols[axis], fq[axis], fs[axis], from, to);
                }
            }
        }
        if (missingCount > 0) {
            fixMissing(q, from, to);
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
