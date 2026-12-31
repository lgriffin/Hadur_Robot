package hadur117.core.move;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** CROWD-18: the second bank is well formed and builds a crowd. */
class CrowdBankTextTest {

    @Test
    @Tag("CROWD-18")
    @DisplayName("CROWD-18: the second bank builds a crowd")
    void theSecondBankBuildsACrowd() {
        assertNotNull(CrowdBank.second(0));
        assertNotNull(CrowdBank.second(500));
    }

    @Test
    @Tag("CROWD-18")
    @DisplayName("CROWD-18: the second bank holds one settings line and no comment")
    void theBankHoldsOneSettingsLineAndMembers() {
        int settings = 0;
        for (String line : CrowdBankText.REFERENCE) {
            assertFalse(line.startsWith("#"), line);
            if (line.startsWith("crowd settings ")) settings++;
        }
        assertEquals(1, settings);
        assertTrue(CrowdBankText.REFERENCE.length > 10);
    }

    @Test
    @Tag("CROWD-18")
    @DisplayName("CROWD-18: the second bank is not our own bank")
    void ourOwnBankIsAnotherBank() {
        assertFalse(java.util.Arrays.equals(CrowdBank.OURS, CrowdBankText.REFERENCE));
    }
}
