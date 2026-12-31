package hadur117.core.physics;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.awt.geom.Point2D;
import org.junit.jupiter.api.Test;

/**
 * Pins what {@link BattleField#wallSmoothing} returns for a fixed set of starting points on an 800 x 600 field.
 * The expected headings were taken from the method before it was rewritten; the tolerance leaves room for
 * the last-digit differences Java allows in {@code Math.sin} and friends between machines.
 */
class WallSmoothingKeepsItsNumbersTest {
    // x, y, start heading, orientation, stick length, expected heading
    private static final double[][] ROWS = {
        {762.2, 53.0, 4.568, -1, 157.7, 4.568},
        {222.2, 581.5, 3.241, -1, 91.1, 3.241},
        {707.1, 263.7, -1.5, 1, 153.1, -1.5},
        {776.3, 398.9, 0.166, -1, 137.5, 0.04096642777560411},
        {270.0, 585.8, -2.774, -1, 76.0, -2.774},
        {472.1, 375.8, 3.129, -1, 87.1, 3.129},
        {38.6, 23.1, 5.502, 1, 146.5, 6.142603420292289},
        {520.5, 18.7, 3.591, -1, 72.8, 1.5799118595825057},
        {686.3, 336.3, -0.095, 1, 62.6, -0.095},
        {35.5, 373.1, -4.772, 1, 126.0, -4.772},
        {68.7, 599.8, 3.865, -1, 189.0, 3.412672764781731},
        {90.5, 194.7, -0.701, 1, 62.1, -0.701},
        {12.9, 462.0, -1.796, -1, 176.8, 9.395427804940907},
        {790.4, 581.5, 3.043, -1, 75.7, -1.5646912589534796},
        {647.9, 99.2, 4.3, 1, 194.1, 4.3},
        {10.8, 445.6, -4.953, 1, 163.3, -4.953},
        {103.7, 579.6, 1.228, 1, 80.1, 1.5413292949991972},
        {578.3, 26.9, -5.06, 1, 107.4, -5.06},
        {777.7, 560.5, 5.755, 1, 161.1, 3.1153979872778033},
        {151.2, 8.1, -1.131, 1, 92.6, -1.131},
        {549.5, 380.1, -1.762, 1, 82.9, -1.762},
        {27.1, 3.8, -1.304, -1, 143.3, 7.754225929130726},
        {360.7, 31.7, -6.128, -1, 134.7, -6.128},
        {371.9, 436.1, 3.617, -1, 132.2, 3.617},
    };

    @Test
    void sameHeadingsAsBefore() {
        BattleField field = new BattleField(800, 600);
        for (double[] row : ROWS) {
            double got = field.wallSmoothing(new Point2D.Double(row[0], row[1]), row[2], (int) row[3], row[4]);
            assertEquals(row[5], got, 1e-9, "start " + row[0] + "," + row[1] + " heading " + row[2]);
        }
    }
}
