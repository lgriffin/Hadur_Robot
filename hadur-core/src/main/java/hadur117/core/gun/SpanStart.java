package hadur117.core.gun;

/**
 * GUN-67: a starting memory for the span gun: what our own recorded battles against one opponent say of where
 * it goes, held as a small fitted net instead of the battles themselves. It reads the situation the span gun
 * already reads ({@link SpanInputs}) and answers with a score for each of {@value #ANGLES} guess factors from
 * -1 to 1, the higher the likelier a bullet there hits. It does not learn during a battle.
 *
 * <p>A table is lines of text, fitted by {@code data/tools/span_fit/start_fit.py}:</p>
 * <ul>
 * <li>{@code reads NAME MEAN SPREAD ...}: the readings it takes, in order. Each is centred, divided by its
 *     spread and held within five spreads.</li>
 * <li>{@code row LAYER STEP SIGNS}: one output of a layer: a sign for each input's weight and one for the
 *     constant. A sign is a whole number from -45 to 45 ({@link #SIGNS}), and the weight is that many steps.</li>
 * </ul>
 */
final class SpanStart {

    /** The guess factors a table scores, evenly from -1 to 1. */
    static final int ANGLES = 101;
    /** The signs of a row, the lowest number first; no quote and no backslash, so a row can stand in a string. */
    static final String SIGNS = signs();
    private static final int MIDDLE = 45;
    private static final double REACH = 5.0;

    private final int[] reading;
    private final double[] mean;
    private final double[] spread;
    /** {@code weight[layer][output][input]}, the constant last. */
    private final double[][][] weight;

    private SpanStart(int[] reading, double[] mean, double[] spread, double[][][] weight) {
        this.reading = reading;
        this.mean = mean;
        this.spread = spread;
        this.weight = weight;
    }

    private static String signs() {
        StringBuilder out = new StringBuilder();
        for (char c = '#'; c <= '~'; c++) {
            if (c != '\\') out.append(c);
        }
        return out.toString();
    }

    /**
     * Reads a table.
     *
     * @param lines its lines
     * @return the starting memory
     * @throws IllegalArgumentException when a line cannot be read or the layers do not fit each other
     */
    static SpanStart parse(String[] lines) {
        int[] reading = null;
        double[] mean = null;
        double[] spread = null;
        java.util.List<java.util.List<double[]>> layers = new java.util.ArrayList<>();
        for (String line : lines) {
            String[] t = line.trim().split("\\s+");
            if (t[0].equals("reads") && t.length > 1 && t.length % 3 == 1) {
                int n = t.length / 3;
                reading = new int[n];
                mean = new double[n];
                spread = new double[n];
                for (int i = 0; i < n; i++) {
                    reading[i] = SpanInputs.indexOf(t[3 * i + 1]);
                    mean[i] = Double.parseDouble(t[3 * i + 2]);
                    spread[i] = Double.parseDouble(t[3 * i + 3]);
                    if (reading[i] < 0 || !(spread[i] > 0)) throw new IllegalArgumentException("start table reading: " + t[3 * i + 1]);
                }
            } else if (t[0].equals("row") && t.length == 4) {
                int layer = Integer.parseInt(t[1]);
                while (layers.size() <= layer) layers.add(new java.util.ArrayList<>());
                double step = Double.parseDouble(t[2]);
                double[] row = new double[t[3].length()];
                for (int i = 0; i < row.length; i++) {
                    int at = SIGNS.indexOf(t[3].charAt(i));
                    if (at < 0) throw new IllegalArgumentException("start table sign: " + line);
                    row[i] = (at - MIDDLE) * step;
                }
                layers.get(layer).add(row);
            } else {
                throw new IllegalArgumentException("start table line not read: " + line);
            }
        }
        if (reading == null || layers.isEmpty()) throw new IllegalArgumentException("start table without readings or rows");
        double[][][] weight = new double[layers.size()][][];
        int width = reading.length;
        for (int l = 0; l < weight.length; l++) {
            weight[l] = layers.get(l).toArray(new double[0][]);
            for (double[] row : weight[l]) {
                if (row.length != width + 1) throw new IllegalArgumentException("start table layer " + l + " does not fit");
            }
            width = weight[l].length;
        }
        if (width != ANGLES) throw new IllegalArgumentException("start table must end at " + ANGLES + " angles");
        return new SpanStart(reading, mean, spread, weight);
    }

    /**
     * The score of every guess factor in a situation, as log odds that a bullet there hits.
     *
     * @param readings every reading of the wave ({@link SpanInputs#read})
     * @return {@value #ANGLES} scores, the first at guess factor -1 and the last at 1
     */
    double[] scores(double[] readings) {
        double[] signal = new double[reading.length];
        for (int i = 0; i < signal.length; i++) {
            double x = (readings[reading[i]] - mean[i]) / spread[i];
            signal[i] = Math.max(-REACH, Math.min(REACH, x));
        }
        for (int l = 0; l < weight.length; l++) {
            double[] next = new double[weight[l].length];
            for (int o = 0; o < next.length; o++) {
                double[] row = weight[l][o];
                double sum = row[signal.length];
                for (int i = 0; i < signal.length; i++) sum += row[i] * signal[i];
                next[o] = l + 1 < weight.length && sum < 0 ? 0 : sum;
            }
            signal = next;
        }
        return signal;
    }

    /**
     * The guess factor with the best score, the lowest of equals.
     *
     * @param scores the answer of {@link #scores}
     * @return a guess factor in [-1, 1]
     */
    static double best(double[] scores) {
        int top = 0;
        for (int i = 1; i < scores.length; i++) {
            if (scores[i] > scores[top]) top = i;
        }
        return -1.0 + 2.0 * top / (scores.length - 1);
    }
}
