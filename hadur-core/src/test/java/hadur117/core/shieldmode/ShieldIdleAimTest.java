package hadur117.core.shieldmode;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/**
 * SHIELD-66: with {@code shd.idle-aim=1} the main gun's aim search may be skipped while shield mode holds every
 * attack shot. The rule is asked of a shield mode that has scanned a listed opponent 300 px away.
 */
class ShieldIdleAimTest {

    private static ShieldMode scanned(String config, String design) {
        List<String> lines = new ArrayList<>(List.of("list.Target"));
        if (config != null) lines.add("config: " + config);
        ShieldMode mode = new ShieldMode(ShieldList.parse(lines), r -> { }, 35, ShieldDesign.parse(design));
        for (long t = 1; t <= 3; t++) {
            mode.onScan("list.Target 1.0", t, 400, 100, 0, 0, 400, 400, Math.PI / 2, 0);
        }
        return mode;
    }

    @Test
    @Tag("SHIELD-66")
    @DisplayName("SHIELD-66: the search is skipped only with the line, under the hold, against a living enemy")
    void skippedOnlyUnderTheHoldWithTheLine() {
        assertTrue(scanned("shd.idle-aim=1 list.Target", "hold,stay").attackHeld(100, 300), "line on, hold on");
        assertFalse(scanned(null, "hold,stay").attackHeld(100, 300), "no line: the search runs");
        assertFalse(scanned("shd.idle-aim=0 list.Target", "hold,stay").attackHeld(100, 300), "0 keeps the search");
        assertFalse(scanned("shd.idle-aim=1 other.Robot", "hold,stay").attackHeld(100, 300), "the line names another robot");
        assertFalse(scanned("shd.idle-aim=1 list.Target", "stay").attackHeld(100, 300), "no hold: attack shots are fired, so they are aimed");
        assertFalse(scanned("shd.idle-aim=1 list.Target", "hold,stay").attackHeld(0, 300), "a disabled enemy is shot at, so the shot is aimed");
    }

    @Test
    @Tag("SHIELD-66")
    @DisplayName("SHIELD-66: the knob is a whole number, 0 or 1, and off by default")
    void knobShape() {
        assertNotNull(OpponentConfig.parse("shd.idle-aim=1"));
        assertNotNull(OpponentConfig.parse("shd.idle-aim=0"));
        assertNull(OpponentConfig.parse("shd.idle-aim=2"));
        assertTrue(Knob.SHD_IDLE_AIM.whole);
        assertEquals(false, ShieldMode.IDLE_AIM_OFF, "ships off");
    }
}
