package hadur117.core.move;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StartPriorTest {
    @Test
    void wholeRangeHoldsAllMass() {
        assertEquals(1.0, StartPrior.mass(400, -1.7, 1.7), 0.02);
        assertEquals(1.0, StartPrior.mass(700, -1.7, 1.7), 0.02);
    }

    @Test
    void forwardSideCarriesMoreThanFarBackAndNothingBeyondOne() {
        assertTrue(StartPrior.mass(400, 0.2, 0.4) > StartPrior.mass(400, -1.0, -0.8));
        assertTrue(StartPrior.mass(400, 1.2, 1.7) < 0.01);
    }

    @Test
    void emptyOrReversedWindowIsZero() {
        assertEquals(0.0, StartPrior.mass(400, 0.3, 0.3), 0.0);
        assertEquals(0.0, StartPrior.mass(400, 0.5, 0.1), 0.0);
    }

    @Test
    void weightFadesOverTheGivenRoundsAndZeroIsOff() {
        assertEquals(1.0, StartPrior.weight(0, 5), 1e-9);
        assertEquals(0.2, StartPrior.weight(4, 5), 1e-9);
        assertEquals(0.0, StartPrior.weight(5, 5), 0.0);
        assertEquals(0.0, StartPrior.weight(0, 0), 0.0);
    }
}
