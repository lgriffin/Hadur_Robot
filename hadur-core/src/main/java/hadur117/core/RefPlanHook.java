package hadur117.core;

/**
 * REF-3: the hand-over from the reference drive (robot shell) to the duel. Each tick the drive leaves the
 * intervals its plan occupies on the enemy waves in the air; the duel takes them once and publishes them to
 * the movement controller, where the gun's shadow and cover aim read them.
 *
 * <p>Each record is {@code {fireTime, power, low, high}}: the wave's fire tick and bullet power (to find the
 * wave again), and the absolute bearing interval, in radians from the wave's source, that the plan occupies
 * when the wave arrives.</p>
 */
public final class RefPlanHook {

    private static volatile double[][] records;

    private RefPlanHook() {
    }

    /**
     * Leaves this tick's records.
     *
     * @param recs {@code {fireTime, power, low, high}} a wave, nearest first; null or empty for none
     */
    public static void put(double[][] recs) {
        records = recs;
    }

    /**
     * Takes the records left since the last take.
     *
     * @return the records, empty when none
     */
    public static double[][] take() {
        double[][] r = records;
        records = null;
        return r == null ? new double[0][] : r;
    }
}
