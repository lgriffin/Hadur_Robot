package hadur117.core.knn;

import java.util.List;

/**
 * A bounded memory of points, each filed with a value, that answers with the points nearest to a place.
 * It is the one port the views reach a nearest-neighbour engine through, so the engine behind it can
 * change with the play unchanged.
 *
 * <p>The distance of a point to a query is the sum over axes of (weight times difference) squared, in
 * doubles and in axis order, with no square root; an axis where either side is NaN adds nothing. A
 * memory forgets its oldest point when it is full. An answer is a fresh list. Hadak answers nearest first,
 * the older point first among equal distances; the tree behind the port answers in the order it always
 * has, which promises none. Callers add up in list order, so changing engine can move the last bit of
 * an aim or a danger.</p>
 *
 * @param <T> what is filed with each point
 */
public interface NeighbourMemory<T> {
    /** Sets what each axis counts for. Points already held are read with the new weights. */
    void setWeights(double[] weights);

    /** Files a point. The memory may keep the array, so the caller lets go of it. */
    void add(double[] point, T value);

    /** The points held, after eviction. */
    int size();

    /**
     * The {@code k} points nearest to {@code at}, or all of them while fewer are held.
     *
     * @return a new list the caller may keep
     */
    List<KdTree.Entry<T>> nearest(double[] at, int k);
}
