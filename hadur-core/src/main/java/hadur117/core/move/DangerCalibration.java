package hadur117.core.move;

import java.util.ArrayList;
import java.util.List;

/**
 * MOVE-102: a fitted recalibration of the three-option surf's price. The raw danger of an option is
 * mapped to the hit rate measured offline for its price band (a table of band floors and hit rates the
 * robot carries as rows of its mode table), then discounted by the share of us our own bullets
 * certainly shadow: {@code value = rate(band(price)) * exp(-k * cover^2)}.
 *
 * <p>Each row is {@code "<price floor> <hit rate>"}. A price below the lowest floor takes the first
 * band, one above the highest floor the last band.</p>
 */
public final class DangerCalibration {
    private final double[] floors;
    private final double[] rates;

    private DangerCalibration(double[] floors, double[] rates) {
        this.floors = floors;
        this.rates = rates;
    }

    /**
     * Builds a table from its rows; a malformed row is skipped.
     *
     * @param rows {@code "<floor> <rate>"} rows, in any order
     * @return the calibration, or null when no row is usable
     */
    public static DangerCalibration parse(List<String> rows) {
        if (rows == null) return null;
        List<double[]> bands = new ArrayList<>();
        for (String row : rows) {
            if (row == null) continue;
            String[] p = row.trim().split("\\s+");
            if (p.length < 2) continue;
            try {
                double f = Double.parseDouble(p[0]);
                double v = Double.parseDouble(p[1]);
                if (Double.isFinite(f) && Double.isFinite(v) && v >= 0) bands.add(new double[] {f, v});
            } catch (NumberFormatException e) {
                // A malformed row is skipped.
            }
        }
        if (bands.isEmpty()) return null;
        bands.sort((a, b) -> Double.compare(a[0], b[0]));
        double[] floors = new double[bands.size()];
        double[] rates = new double[bands.size()];
        for (int i = 0; i < bands.size(); i++) {
            floors[i] = bands.get(i)[0];
            rates[i] = bands.get(i)[1];
        }
        return new DangerCalibration(floors, rates);
    }

    /**
     * The hit rate of the band the raw price falls in.
     *
     * @param price the option's raw danger
     * @return the band's hit rate
     */
    public double rate(double price) {
        int band = 0;
        for (int i = 1; i < floors.length; i++) {
            if (price >= floors[i]) band = i;
        }
        return rates[band];
    }

    /**
     * The calibrated value of an option.
     *
     * @param price the option's raw danger
     * @param cover the share of us our bullets certainly shadow on the first wave, in [0, 1]
     * @param k the shadow exponent's weight
     * @return the value, 0 or more
     */
    public double value(double price, double cover, double k) {
        return discount(rate(price), cover, k);
    }

    /**
     * The shadow discount alone: {@code value * exp(-k * cover^2)}, cover held to [0, 1].
     *
     * @param value the price or rate to discount
     * @param cover the certain shadow share
     * @param k the weight
     * @return the discounted value
     */
    public static double discount(double value, double cover, double k) {
        double c = Math.max(0, Math.min(1, cover));
        return value * Math.exp(-k * c * c);
    }

    /** @return the number of bands */
    public int bands() {
        return floors.length;
    }
}
