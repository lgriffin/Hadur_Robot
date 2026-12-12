package hadur117.core.move;

import hadur117.core.shieldmode.Knob;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class FlipStackTest {

    @Test
    @Tag("MOVE-106")
    void knobRange() {
        assertEquals("mov.flip-stack", Knob.MOV_FLIP_STACK.key);
    }

    @Test
    @Tag("MOVE-106")
    void biasAboveOneTurnsRoundSooner() {
        SurfMover.SurfOption hold = SurfMover.choose(10, 99, 11, SurfMover.SurfOption.COUNTER_CLOCKWISE, false, 0.5, 1.0);
        SurfMover.SurfOption turn = SurfMover.choose(10, 99, 11, SurfMover.SurfOption.COUNTER_CLOCKWISE, false, 0.5, 1.5);
        assertEquals(SurfMover.SurfOption.COUNTER_CLOCKWISE, hold);
        assertEquals(SurfMover.SurfOption.CLOCKWISE, turn);
    }
}
