package hadur117.core.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/** Reading equality compares every field; the string form names them all. */
class ReadingEqualityTest {

    private static EnergyLedger.Reading reading(double raw, double corrected, double wall,
                                                boolean shot, boolean phantom, boolean hidden,
                                                boolean uncertain, double guess) {
        return new EnergyLedger.Reading(raw, corrected, wall, shot, phantom, hidden, uncertain, guess);
    }

    @Test
    @DisplayName("a reading equals an identical one and differs when any single field differs")
    void everyField() {
        EnergyLedger.Reading a = reading(1, 2, 3, true, false, true, false, 2);
        assertEquals(a, a);
        assertEquals(a, reading(1, 2, 3, true, false, true, false, 2));
        assertEquals(a.hashCode(), reading(1, 2, 3, true, false, true, false, 2).hashCode());
        assertFalse(a.equals("reading"));
        assertFalse(a.equals(null));
        assertNotEquals(a, reading(9, 2, 3, true, false, true, false, 2));
        assertNotEquals(a, reading(1, 9, 3, true, false, true, false, 2));
        assertNotEquals(a, reading(1, 2, 9, true, false, true, false, 2));
        assertNotEquals(a, reading(1, 2, 3, false, false, true, false, 2));
        assertNotEquals(a, reading(1, 2, 3, true, true, true, false, 2));
        assertNotEquals(a, reading(1, 2, 3, true, false, false, false, 2));
        assertNotEquals(a, reading(1, 2, 3, true, false, true, true, 2));
        assertNotEquals(a, reading(1, 2, 3, true, false, true, false, 9));
    }

    @Test
    @DisplayName("the short constructor guesses the corrected power, and the string form lists the fields")
    void guessDefaultsAndString() {
        EnergyLedger.Reading r = new EnergyLedger.Reading(1, 2, 3, true, false, false, true);
        assertEquals(reading(1, 2, 3, true, false, false, true, 2), r);
        assertTrue(r.toString().startsWith("Reading[raw=1.0, corrected=2.0"));
        assertTrue(r.toString().contains("uncertain=true"));
    }
}
