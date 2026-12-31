/*
 * Hadak. Copyright (c) 2026 Leigh Griffin. Released under RWPCL 1.1, see LICENSE.
 * Written for this project from its specification and published algorithms; see docs/hadak/PROVENANCE.md.
 */
package hadak.bench;

import hadak.Precision;
import hadak.Query;
import hadak.Result;
import hadak.Store;
import hadak.StoreConfig;

/** The engine itself behind the benchmark's face. */
public final class HadakBackend implements Backend {
    private final Store store;
    private final Query query;
    private final Result result;
    private final String label;
    public long points;
    public long blocksRead;

    public HadakBackend(int dims, int capacity, int maxK, Precision precision) {
        this(dims, capacity, maxK, precision, 0, 0);
    }

    /** With a block directory when {@code leaf} is above zero; the directory is rebuilt every {@code every} adds. */
    public HadakBackend(int dims, int capacity, int maxK, Precision precision, int leaf, int every) {
        StoreConfig c = new StoreConfig(dims, capacity).precision(precision).missing(hadak.MissingPolicy.SKIP_AXIS);
        if (leaf > 0) {
            c.directory(leaf, every);
        }
        this.store = new Store(c);
        this.query = new Query(dims);
        this.result = new Result(maxK);
        this.label = leaf > 0 ? "index-" + leaf : "scan-" + precision.name().toLowerCase();
    }

    @Override
    public String name() {
        return label;
    }

    @Override
    public void add(double[] x) {
        store.add(x);
        store.maintain();
    }

    @Override
    public int search(double[] point, double[] scales, int k, double[] distances) {
        query.set(point, scales, k);
        store.search(query, result);
        points += result.points();
        blocksRead += result.blocks();
        for (int i = 0; i < result.count(); i++) {
            distances[i] = result.distance(i);
        }
        return result.count();
    }
}
