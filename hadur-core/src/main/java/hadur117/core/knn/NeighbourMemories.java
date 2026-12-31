package hadur117.core.knn;

/**
 * Makes the memory behind a view, by engine. Nothing here is shared: each view holds the engine it was
 * given, so two cores never share a setting.
 */
public final class NeighbourMemories {
    /** The engines a memory can be made with. */
    public enum Engine {
        /** The tree the robot has always used, answers put in the port's order. */
        TREE,
        /** Hadak, our own engine. */
        HADAK
    }

    private NeighbourMemories() { }

    /**
     * A new, empty memory.
     *
     * @param engine which engine answers
     * @param axes number of axes of a point
     * @param limit the most points kept; the oldest goes first
     */
    public static <T> NeighbourMemory<T> create(Engine engine, int axes, int limit) {
        return engine == Engine.HADAK ? new HadakMemory<T>(axes, limit) : new TreeMemory<T>(axes, limit);
    }
}
