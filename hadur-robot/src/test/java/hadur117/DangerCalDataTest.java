package hadur117;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import hadur117.core.move.DangerCalibration;
import hadur117.core.shieldmode.ShieldList;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** MOVE-102: the shipped price table reaches the core through the mode table's lines. */
class DangerCalDataTest {

    @Test
    @Tag("MOVE-102")
    @DisplayName("every shipped row parses, and the robot's list carries the whole table")
    void shipped() {
        DangerCalibration c = ShieldList.parse(Hadur.shieldListLines()).priceCalibration();
        assertNotNull(c);
        assertEquals(DangerCalData.rows().length, c.bands());
    }
}
