package hadur117.core.gun;

/**
 * GUN-63: the small net a {@link SpanSpace} may carry, which reads a situation's coordinates and answers how
 * much each of them counts there. Its numbers are data from a {@link SpanBank}.
 *
 * <p>The net is kept as one row of units, the coordinates first and then layer after layer, with every
 * value in one array. Each unit sums what the units of the layer before feed it; a unit that feeds others
 * passes nothing on while its sum is negative. The last layer's units are the answer.</p>
 */
final class SpanNet {

    /** One unit: the first unit that feeds it, the weight of each, and whether it is an answer. */
    private static final class Unit {
        final int feeder;
        final double[] weight;
        final boolean answers;

        Unit(int feeder, double[] weight, boolean answers) {
            this.feeder = feeder;
            this.weight = weight;
            this.answers = answers;
        }

        double sum(double[] value) {
            double sum = 0;
            for (int k = 0; k < weight.length; k++) sum += weight[k] * value[feeder + k];
            return answers || sum > 0 ? sum : 0;
        }
    }

    private final int inputs;
    private final Unit[] units;
    private final double[] value;

    /**
     * A net over a bank's layers.
     *
     * @param layers the weights, {@code [layer][from][to]}, at least one layer, each as wide as what feeds it
     */
    SpanNet(double[][][] layers) {
        inputs = layers[0].length;
        int count = 0;
        for (double[][] layer : layers) count += layer[0].length;
        units = new Unit[count];
        value = new double[inputs + count];
        int made = 0;
        int feeder = 0;
        for (double[][] layer : layers) {
            boolean answers = layer == layers[layers.length - 1];
            for (int to = 0; to < layer[0].length; to++) {
                double[] weight = new double[layer.length];
                for (int k = 0; k < weight.length; k++) weight[k] = layer[k][to];
                units[made++] = new Unit(feeder, weight, answers);
            }
            feeder += layer.length;
        }
    }

    /**
     * Multiplies each coordinate by the net's answer for it.
     *
     * @param at the coordinates, changed in place
     */
    void reweigh(double[] at) {
        System.arraycopy(at, 0, value, 0, inputs);
        for (int u = 0; u < units.length; u++) value[inputs + u] = units[u].sum(value);
        int answers = value.length - at.length;
        for (int i = 0; i < at.length; i++) at[i] *= value[answers + i];
    }
}
