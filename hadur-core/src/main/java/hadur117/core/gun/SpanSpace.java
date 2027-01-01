package hadur117.core.gun;

/**
 * GUN-63: one of the span gun's spaces: which readings it places a wave by, the curve each reading is
 * bent through, an optional net that reweighs the coordinates by the situation, and the memory of spans
 * placed in it. Every number is data from a {@link SpanBank}.
 *
 * <p>A reading {@code x} becomes the coordinate {@code gain * (shift + x) ^ bend}, so a reading can
 * matter more in one part of its range than another. With a net, the coordinates are fed through it
 * (a matrix, a cut at zero, a matrix) and each coordinate is multiplied by the net's answer for it: the
 * situation itself says which readings count. Likeness is the city-block distance between coordinates;
 * a recalled point's weight falls off with that distance by {@code exp(falloff * distance)}, relative
 * to the nearest.</p>
 */
final class SpanSpace {

    /** Added to every reading's shift, so a reading of zero can still be bent by a negative power. */
    private static final double FLOOR = 1e-4;

    /** One coordinate: the reading it comes from and that reading's curve. */
    private static final class Axis {
        final int reading;
        final double gain;
        final double lift;
        final double bend;

        Axis(int reading, double gain, double shift, double bend) {
            this.reading = reading;
            this.gain = gain;
            this.lift = FLOOR + shift;
            this.bend = bend;
        }

        double of(double[] readings) {
            return gain * Math.pow(lift + readings[reading], bend);
        }
    }

    final String name;
    private final Axis[] axes;
    /** Null for a space whose coordinates count the same everywhere. */
    private final SpanNet net;
    private final double falloff;
    private final int leastNear;
    private final int mostNear;
    private final double pointsPerNear;
    private final SpanMemory memory;

    private final int[] slots;
    private final double[] gaps;
    private final double[] from;
    private final double[] to;
    private final double[] weight;

    /**
     * A space with an empty memory.
     *
     * @param name its name in the bank and the logs
     * @param reading the index of each reading it uses ({@link SpanInputs#NAMES})
     * @param gain each reading's gain
     * @param shift each reading's shift
     * @param bend each reading's bend
     * @param net the reweighing net's layers, {@code [layer][from][to]}, or an empty array
     * @param falloff how fast a recalled point's weight falls with distance (negative)
     * @param leastNear the fewest points one recall uses
     * @param mostNear the most
     * @param pointsPerNear the points in memory for each point recalled
     * @param capacity the most points the memory keeps
     */
    SpanSpace(String name, int[] reading, double[] gain, double[] shift, double[] bend, double[][][] net,
              double falloff, int leastNear, int mostNear, double pointsPerNear, int capacity) {
        this.name = name;
        this.axes = new Axis[reading.length];
        for (int i = 0; i < axes.length; i++) axes[i] = new Axis(reading[i], gain[i], shift[i], bend[i]);
        this.net = net.length == 0 ? null : new SpanNet(net);
        this.falloff = falloff;
        this.leastNear = leastNear;
        this.mostNear = mostNear;
        this.pointsPerNear = pointsPerNear;
        this.memory = new SpanMemory(reading.length, capacity);
        this.slots = new int[mostNear];
        this.gaps = new double[mostNear];
        this.from = new double[mostNear];
        this.to = new double[mostNear];
        this.weight = new double[mostNear];
    }

    /** The points in the memory. */
    int size() {
        return memory.size();
    }

    /**
     * Where a wave sits in this space.
     *
     * @param readings every reading of the wave ({@link SpanInputs#read})
     * @return its coordinates
     */
    double[] place(double[] readings) {
        double[] at = new double[axes.length];
        for (int i = 0; i < at.length; i++) at[i] = axes[i].of(readings);
        if (net != null) net.reweigh(at);
        return at;
    }

    /**
     * Remembers the span of guess factors that hit in a situation.
     *
     * @param readings every reading of the wave
     * @param low the low end of the span
     * @param high the high end
     */
    void learn(double[] readings, double low, double high) {
        memory.keep(place(readings), low, high);
    }

    /**
     * Recalls the spans of the situations most like this one.
     *
     * @param readings every reading of the shot's wave
     * @return their shape, or null while the memory is empty
     */
    SpanShape recall(double[] readings) {
        int n = memory.nearest(place(readings), asked(), slots, gaps);
        if (n == 0) return null;
        for (int i = 0; i < n; i++) {
            from[i] = memory.from(slots[i]);
            to[i] = memory.to(slots[i]);
            // The memory answers nearest first, so the first point always weighs one.
            weight[i] = Math.exp(falloff * (gaps[i] - gaps[0]));
        }
        return SpanShape.of(from, to, weight, n);
    }

    /** How many points a recall asks for: a fixed share of those held, within the space's limits. */
    private int asked() {
        int held = memory.size();
        int share = (int) (held / pointsPerNear);
        if (share > mostNear) share = mostNear;
        if (share < leastNear) share = leastNear;
        return Math.min(share, held);
    }
}
