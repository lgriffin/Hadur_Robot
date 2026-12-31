/*
 * Hadak. Copyright (c) 2026 Leigh Griffin. Released under RWPCL 1.1, see LICENSE.
 * Written for this project from its specification and published algorithms; see docs/hadak/PROVENANCE.md.
 */
package hadak;

import java.util.Arrays;

/**
 * One question to a store: a point, the scales, and how many neighbours. The caller owns it and
 * reuses it; arrays handed to {@link #set} are copied.
 */
public final class Query {
    final int dims;
    final double[] point;
    final double[] scales;
    int k;

    public Query(int dims) {
        if (dims < 1) {
            throw new IllegalArgumentException("dims");
        }
        this.dims = dims;
        this.point = new double[dims];
        this.scales = new double[dims];
        Arrays.fill(scales, 1.0);
        this.k = 1;
    }

    /** Copies the arguments. Scales are checked when the query runs, not here. */
    public Query set(double[] pointValues, double[] scaleValues, int neighbours) {
        if (pointValues.length != dims || scaleValues.length != dims) {
            throw new IllegalArgumentException("length must be " + dims);
        }
        System.arraycopy(pointValues, 0, point, 0, dims);
        System.arraycopy(scaleValues, 0, scales, 0, dims);
        this.k = neighbours;
        return this;
    }

    public int dims() {
        return dims;
    }

    public int k() {
        return k;
    }
}
