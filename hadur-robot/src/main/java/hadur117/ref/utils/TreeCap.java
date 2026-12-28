package hadur117.ref.utils;

/** REF-8: the size cap {@code mov.ref-cap} sets on the reference drive's learning trees, read when a tree is made. */
public final class TreeCap {
    private static volatile int cap;
    /** REF-34: the reference aim's tree size from {@code mov.ref-aim-mem}, 0 for its own. */
    private static volatile int aimMem;

    private TreeCap() {
    }

    /** @param size the most points the cap allows, 0 for none */
    public static void set(int size) {
        cap = size;
    }

    /** @param size REF-34: the reference aim's tree size, 0 for its own */
    public static void setAim(int size) {
        aimMem = size;
    }

    /** @return REF-34: the aim tree size in force, 0 for the aim's own */
    public static int currentAim() {
        return aimMem;
    }

    /**
     * REF-34: the size of one of the reference aim's trees, before the cap.
     *
     * @param size the size the reference code asked for
     * @return the {@code mov.ref-aim-mem} size where one is set, else the size asked for
     */
    public static int aim(int size) {
        int m = aimMem;
        return m > 0 ? m : size;
    }

    /** @return the cap in force, 0 for none */
    public static int current() {
        return cap;
    }

    /**
     * @param size the size the reference code asked for
     * @return the size, or the cap where that is lower
     */
    public static int apply(int size) {
        int c = cap;
        return c > 0 ? Math.min(size, c) : size;
    }
}
