package hadur117.core.gun;

/**
 * GUN-62: one of the span gun's spaces: which readings it places a wave by, the curve each reading is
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

    private static final double FLOOR = 1e-4;

    final String name;
    private final int[] reading;
    private final double[] gain;
    private final double[] shift;
    private final double[] bend;
    /** {@code net[layer][from][to]}; empty for no net. */
    private final double[][][] net;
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
        this.reading = reading;
        this.gain = gain;
        this.shift = shift;
        this.bend = bend;
        this.net = net;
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
        int n = reading.length;
        double[] at = new double[n];
        for (int i = 0; i < n; i++) {
            at[i] = gain[i] * Math.pow(FLOOR + shift[i] + readings[reading[i]], bend[i]);
        }
        if (net.length == 0) return at;
        double[] signal = at;
        for (int layer = 0; layer < net.length; layer++) {
            double[][] m = net[layer];
            double[] next = new double[m[0].length];
            for (int a = 0; a < signal.length; a++) {
                double s = signal[a];
                if (s == 0) continue;
                double[] row = m[a];
                for (int b = 0; b < next.length; b++) next[b] += row[b] * s;
            }
            if (layer + 1 < net.length) {
                for (int b = 0; b < next.length; b++) {
                    if (next[b] < 0) next[b] = 0;
                }
            }
            signal = next;
        }
        for (int i = 0; i < n; i++) at[i] *= signal[i];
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
        int held = memory.size();
        if (held == 0) return null;
        int want = Math.min(mostNear, Math.max(leastNear, (int) (held / pointsPerNear)));
        int n = memory.nearest(place(readings), Math.min(want, held), slots, gaps);
        double nearest = Double.POSITIVE_INFINITY;
        for (int i = 0; i < n; i++) nearest = Math.min(nearest, gaps[i]);
        for (int i = 0; i < n; i++) {
            from[i] = memory.from(slots[i]);
            to[i] = memory.to(slots[i]);
            weight[i] = Math.exp(falloff * (gaps[i] - nearest));
        }
        return SpanShape.of(from, to, weight, n);
    }
}
