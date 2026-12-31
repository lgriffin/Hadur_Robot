package hadur117.core.knn;

/**
 * Makes the memory behind a view, by engine. Nothing here is shared: each view holds the engine it was
 * given, so two cores never share a setting.
 */
public final class NeighbourMemories {
    /** The engines a memory can be made with. */
    public enum Engine {
        /** The tree the robot has always used. */
        TREE,
        /** Hadak, our own engine, for the small memories; the big ones keep the tree until Hadak's block directory is built. */
        HADAK_SMALL,
        /** Hadak for every memory. */
        HADAK
    }

    /** The most points a memory may hold to be answered by Hadak under {@link Engine#HADAK_SMALL}. */
    public static final int SMALL = 4000;

    private NeighbourMemories() { }

    /**
     * A new, empty memory.
     *
     * @param engine which engine answers
     * @param axes number of axes of a point
     * @param limit the most points kept; the oldest goes first
     */
    public static <T> NeighbourMemory<T> create(Engine engine, int axes, int limit) {
        boolean hadak = engine == Engine.HADAK || (engine == Engine.HADAK_SMALL && limit <= SMALL);
        return hadak ? new HadakMemory<T>(axes, limit) : new TreeMemory<T>(axes, limit);
    }
}
