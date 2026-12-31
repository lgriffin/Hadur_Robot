/*
 * Hadak. Copyright (c) 2026 Leigh Griffin. Released under RWPCL 1.1, see LICENSE.
 * Written for this project from its specification and published algorithms; see docs/hadak/PROVENANCE.md.
 */
package hadak.bench;

/**
 * Something that answers k-nearest-neighbour questions, as the benchmark sees it. Every backend is
 * filled with the same samples and asked the same questions with the same scales.
 */
public interface Backend {
    String name();

    void add(double[] x);

    /** Fills {@code distances} with the k nearest distances, ascending; returns how many. Order of ties is the backend's own. */
    int search(double[] point, double[] scales, int k, double[] distances);
}
