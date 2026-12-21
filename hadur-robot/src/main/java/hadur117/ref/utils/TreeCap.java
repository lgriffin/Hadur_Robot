package hadur117.ref.utils;

/** REF-8: the size cap {@code mov.ref-cap} sets on the reference drive's learning trees, read when a tree is made. */
public final class TreeCap {
    private static volatile int cap;

    private TreeCap() {
    }

    /** @param size the most points the cap allows, 0 for none */
    public static void set(int size) {
        cap = size;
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
