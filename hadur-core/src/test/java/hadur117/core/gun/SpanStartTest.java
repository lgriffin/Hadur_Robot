package hadur117.core.gun;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** GUN-67: the span gun's starting memory and its tables. */
class SpanStartTest {

    /** One reading, one cut layer of one output, then the angles: output i is (i - 50) steps of the cut signal. */
    private static String[] small() {
        String[] out = new String[2 + SpanStart.ANGLES];
        out[0] = "reads speed 0.5 0.25";
        out[1] = "row 0 0.5 " + sign(2) + sign(0);
        for (int i = 0; i < SpanStart.ANGLES; i++) {
            out[2 + i] = "row 1 1 " + sign(i == 80 ? 3 : i == 20 ? 1 : 0) + sign(i == 20 ? 2 : 0);
        }
        return out;
    }

    private static char sign(int v) {
        return SpanStart.SIGNS.charAt(v + 45);
    }

    private static double[] speed(double v) {
        double[] out = new double[SpanInputs.NAMES.length];
        out[SpanInputs.indexOf("speed")] = v;
        return out;
    }

    @Test
    @Tag("GUN-67")
    @DisplayName("a table centres its readings, holds them in reach, cuts between layers and scores each angle")
    void scoresAreTheTablesArithmetic() {
        SpanStart s = SpanStart.parse(small());
        double[] fast = s.scores(speed(1.0));
        // (1 - 0.5) / 0.25 = 2, times a weight of 2 steps of 0.5.
        assertEquals(6.0, fast[80], 1e-12);
        assertEquals(4.0, fast[20], 1e-12);
        assertEquals(0.6, SpanStart.best(fast), 1e-12);
        double[] slow = s.scores(speed(0.0));
        assertEquals(0.0, slow[80], 1e-12, "a negative signal is cut to nothing");
        assertEquals(-0.6, SpanStart.best(slow), 1e-12);
        assertEquals(15.0, s.scores(speed(100))[80], 1e-12, "held at five spreads");
    }

    @Test
    @Tag("GUN-67")
    @DisplayName("a table that does not fit, or names no such reading, is refused")
    void badTablesAreRefused() {
        assertEquals(91, SpanStart.SIGNS.length());
        assertTrue(SpanStart.SIGNS.indexOf('"') < 0 && SpanStart.SIGNS.indexOf('\\') < 0);
        String[] unknown = small();
        unknown[0] = "reads nothing 0 1";
        assertThrows(IllegalArgumentException.class, () -> SpanStart.parse(unknown));
        String[] wide = small();
        wide[1] = "row 0 1 " + sign(1) + sign(1) + sign(1);
        assertThrows(IllegalArgumentException.class, () -> SpanStart.parse(wide));
        assertThrows(IllegalArgumentException.class, () -> SpanStart.parse(java.util.Arrays.copyOf(small(), 40)));
        assertThrows(IllegalArgumentException.class, () -> SpanStart.parse(new String[] {"rows 1"}));
    }

    @Test
    @Tag("GUN-67")
    @DisplayName("table 1 answers as the fit answered, and no number stands for no table")
    void firstTableIsTheFit() {
        assertNull(SpanStarts.open(0));
        assertNull(SpanStarts.open(98));
        SpanStart s = SpanStarts.open(1);
        assertNotNull(s);
        double[][] asked = {
            {0.03333334, 0, 0.1230075, 1, 0, 0, 0.4875286, 2.357579, 2.357579, 0, 0, 3.888701, 0.9999712, 0.9999712, 0, 0.7685583, 0, 0.784439, 1, 0, 0, 0, 0},
            {0.03333334, 0, 0.3207554, 0.5, 0, 0, 0.5166521, 0.6547045, 0, 0.4623788, 0.3990366, 3.451511, 0.9999712, 0.825645, 0, 0, 0, 0, 1, 1, 0, 0, 0},
            {0.03333334, 0, 0.1928133, 1, 1, 1, 0.5255545, 0.8298184, 1.141, 1.102666, 0.5424491, 4.443133, 0.9867522, 0.8541452, 0.07876861, 0.4532729, 0.1113197, 0.4207217, 0, 0, 0, 0, 0}};
        double[][] want = {{0.04, 4.489349}, {0.48, -1.362942}, {0.92, -1.029478}};
        for (int i = 0; i < asked.length; i++) {
            double[] scores = s.scores(asked[i]);
            double top = Double.NEGATIVE_INFINITY;
            for (double v : scores) top = Math.max(top, v);
            assertEquals(want[i][0], SpanStart.best(scores), 1e-9);
            assertEquals(want[i][1], top, 1e-3);
        }
    }
}
