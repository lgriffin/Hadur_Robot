package hadur117.ref.utils;

/**
 * REF-34: the range offset {@code mov.ref-range} sets on the reference drive's preference for distance from the
 * enemy. The drive scores a path end by exp(start distance / end distance); a shift of 60 multiplies that by
 * exp(-0.004 x (end distance - start distance)), so a path that ends farther scores better when the shift is
 * positive and worse when it is negative, in proportion to the shift. 0 leaves the ported score as it was.
 */
public final class RangeShift {
    private static volatile double shift;

    private RangeShift() {
    }

    /** @param px the offset in px, 0 for none */
    public static void set(double px) {
        shift = px;
    }

    /** @return the offset in force, 0 for none */
    public static double current() {
        return shift;
    }
}
