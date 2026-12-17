package hadur117.core.shieldmode;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** RAM-40: the knob that keeps the surf in contact is named and bounded as a switch. */
class RamFightKnobTest {

    @Test
    @Tag("RAM-40")
    @DisplayName("RAM-40: mov.ram-fight is a 0-1 switch")
    void knobIsASwitch() {
        assertEquals(Knob.MOV_RAM_FIGHT, Knob.of("mov.ram-fight"));
        assertTrue(Knob.MOV_RAM_FIGHT.accepts(1));
        assertTrue(Knob.MOV_RAM_FIGHT.accepts(0));
        assertFalse(Knob.MOV_RAM_FIGHT.accepts(2));
    }
}
