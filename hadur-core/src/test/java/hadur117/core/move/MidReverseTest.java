package hadur117.core.move;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@Tag("MOVE-84")
class MidReverseTest {

    @Test
    @DisplayName("a mid-flight reversal plan is kept only when it beats the share of the best option's danger")
    void share() {
        assertTrue(SurfMover.takeMidReverse(0.5, 1.0, 0.8));
        assertFalse(SurfMover.takeMidReverse(0.85, 1.0, 0.8), "not enough better");
        assertFalse(SurfMover.takeMidReverse(0.0, 0.0, 0.8), "nothing to beat when the options are safe");
        assertFalse(SurfMover.takeMidReverse(Double.POSITIVE_INFINITY, 1.0, 1.0));
    }

    @Test
    @DisplayName("the turn ticks rise and stay inside a flight")
    void turnTicks() {
        int last = 0;
        for (int k : SurfMover.MID_REVERSE_TICKS) {
            assertTrue(k > last && k < 30);
            last = k;
        }
    }
}
