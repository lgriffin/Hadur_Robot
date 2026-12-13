package hadur117.core.move;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/** RAM-27: the imitation table decodes and answers with a finite direction. */
class RamImitateTest {
    @Test
    void tableHoldsEveryRow() {
        assertEquals(16000, RamImitateTable.ROWS);
    }

    @Test
    void directionIsFiniteAndBounded() {
        RamImitate im = new RamImitate();
        double[] f = {0.5, 1, 0, 0.2, 0.1, 0.8, 0.6, 1.0, 0.7, 0.7, 0.7, 0.7};
        double d = im.direction(f);
        assertTrue(Double.isFinite(d));
        assertTrue(Math.abs(d) <= Math.PI + 1e-9);
    }

    @Test
    void sameStateSameAnswer() {
        RamImitate im = new RamImitate();
        double[] f = {0.4, 0, 1, -0.3, 0.2, 0.9, 1.0, 0.5, 1, 0, 0, 1};
        assertEquals(im.direction(f), im.direction(f), 0.0);
    }
}
