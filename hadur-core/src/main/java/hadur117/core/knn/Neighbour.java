package hadur117.core.knn;

/**
 * One answer of a {@link NeighbourMemory}: a value and how far its point lies from the question.
 *
 * @param <T> what is filed with each point
 */
public final class Neighbour<T> {
    /** The weighted squared distance. */
    public final double distance;
    /** What was filed with the point. */
    public final T value;

    public Neighbour(double distance, T value) {
        this.distance = distance;
        this.value = value;
    }
}
