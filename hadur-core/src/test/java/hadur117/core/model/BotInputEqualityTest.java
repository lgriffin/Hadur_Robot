package hadur117.core.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/** Input equality compares every field and the event list (CORE-2). */
class BotInputEqualityTest {

    /** An input where field {@code k} (0-15) is nudged; -1 leaves all as the base. */
    private static BotInput input(int k) {
        int d = 1;
        return new BotInput(
            10 + (k == 0 ? d : 0), 2 + (k == 1 ? d : 0),
            100 + (k == 2 ? d : 0), 200 + (k == 3 ? d : 0), 1.5 + (k == 4 ? d : 0),
            4 + (k == 5 ? d : 0), 90 + (k == 6 ? d : 0), 0.5 + (k == 7 ? d : 0),
            0.1 + (k == 8 ? d : 0), 1.0 + (k == 9 ? d : 0), 0.2 + (k == 10 ? d : 0),
            2.0 + (k == 11 ? d : 0), 1 + (k == 12 ? d : 0),
            k == 13 ? List.of(new BotEvent.Scan("x", 2, 3, 4, 5, 6)) : List.of(),
            0 + (k == 14 ? d : 0), 0.0 + (k == 15 ? d : 0));
    }

    @Test
    @DisplayName("an input equals an identical one and differs when any single field differs")
    void everyField() {
        BotInput a = input(-1);
        assertEquals(a, a);
        assertEquals(a, input(-1));
        assertEquals(a.hashCode(), input(-1).hashCode());
        assertFalse(a.equals("input"));
        assertFalse(a.equals(null));
        for (int k = 0; k < 16; k++) assertNotEquals(a, input(k), "field " + k);
        assertTrue(a.toString().startsWith("BotInput[time=10, round=2"));
    }
}
