/*
 * Hadak. Copyright (c) 2026 Leigh Griffin. Released under RWPCL 1.1, see LICENSE.
 * Written for this project from its specification and published algorithms; see docs/hadak/PROVENANCE.md.
 */
package hadak;

/**
 * The fixed shape of a store. A config is read once, when the store is built, and may be reused.
 */
public final class StoreConfig {
    final int dims;
    final int capacity;
    Precision precision = Precision.DOUBLE;
    Norm norm = Norm.SQUARED;
    int payload;
    FaultMode faultMode = FaultMode.COUNT;
    MissingPolicy missing = MissingPolicy.REJECT;
    int directoryLeaf;
    int directoryEvery;

    /**
     * @param dims     number of axes, at least 1
     * @param capacity most samples held, at least 1
     */
    public StoreConfig(int dims, int capacity) {
        if (dims < 1 || capacity < 1) {
            throw new IllegalArgumentException("dims and capacity must be at least 1");
        }
        this.dims = dims;
        this.capacity = capacity;
    }

    public StoreConfig precision(Precision p) {
        this.precision = p;
        return this;
    }

    public StoreConfig norm(Norm n) {
        this.norm = n;
        return this;
    }

    /** Number of payload values kept with every sample. */
    public StoreConfig payload(int width) {
        if (width < 0) {
            throw new IllegalArgumentException("payload width");
        }
        this.payload = width;
        return this;
    }

    public StoreConfig missing(MissingPolicy m) {
        this.missing = m;
        return this;
    }

    /**
     * Asks for a block directory over the live samples: blocks of at most {@code leaf} samples, rebuilt by
     * maintain once {@code every} samples have been added since the last build. Double precision only.
     */
    public StoreConfig directory(int leaf, int every) {
        if (leaf < 8 || every < 1) {
            throw new IllegalArgumentException("directory shape");
        }
        this.directoryLeaf = leaf;
        this.directoryEvery = every;
        return this;
    }

    public StoreConfig faultMode(FaultMode m) {
        this.faultMode = m;
        return this;
    }

    public int dims() {
        return dims;
    }

    public int capacity() {
        return capacity;
    }

    /** Bytes the store will allocate for these settings, to the nearest few. */
    public long bytes() {
        long unit = precision == Precision.FLOAT ? 4 : 8;
        long perSlot = unit * dims + unit /* accumulator */ + 8 /* sequence */ + 8 /* stamp */ + 8 /* penalty */
                + 8L * payload + (missing == MissingPolicy.SKIP_AXIS ? 1 : 0);
        return perSlot * capacity;
    }
}
