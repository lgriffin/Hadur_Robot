package hadur117.core.shieldmode;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/**
 * SHIELD-60: a config line's {@code shd.yield-near} and {@code shd.yield-back} move the gaps at which shield mode
 * hands a SHIELD-35 close-yield opponent's drive to the duel and takes it back. The opponent stands north of us
 * and has not fired; a yielded tick returns no command.
 */
class ShieldYieldRangeTest {

    private static final double MY_X = 400, MY_Y = 100;

    private ShieldMode mode;
    private long t;

    private void mode(String config) {
        List<String> lines = new ArrayList<>(List.of("list.Target", "shield-yield: list.Target"));
        if (config != null) lines.add("config: " + config);
        mode = new ShieldMode(ShieldList.parse(lines), r -> { }, 35, ShieldDesign.parse("stay"));
        t = 10;
    }

    /** Whether shield mode yields the drive with the enemy {@code gap} px north of us. */
    private boolean yieldsAt(double gap) {
        t++;
        double ey = MY_Y + gap;
        mode.onScan("list.Target 1.0", t, MY_X, MY_Y, Math.PI / 2, 0, MY_X, ey, Math.PI, 0);
        ShieldMode.Command c = mode.tick(new ShieldMode.Situation(t, MY_X, MY_Y, Math.PI / 2, 0, 0,
            0.1, 100, MY_X, ey, 100, 0, 1.9, true, true, 800, 600));
        return c == null;
    }

    @Test
    @Tag("SHIELD-60")
    @DisplayName("SHIELD-60: without the line the yield plays at 150 / 250 px; with it, at the line's gaps")
    void lineMovesTheGaps() {
        mode(null);
        assertEquals(List.of(true, true, false), List.of(yieldsAt(120), yieldsAt(200), yieldsAt(260)),
            "SHIELD-35: in under 150 px, back past 250 px");
        mode("shd.yield-near=90,shd.yield-back=160 list.Target");
        assertEquals(List.of(false, true, true, false), List.of(yieldsAt(120), yieldsAt(80), yieldsAt(140), yieldsAt(170)),
            "in under 90 px, held until past 160 px");
    }

    @Test
    @Tag("SHIELD-60")
    @DisplayName("SHIELD-60: another robot's line leaves this one at 150 / 250 px; the back gap is never under the near gap")
    void scopedAndBounded() {
        mode("shd.yield-near=90,shd.yield-back=160 other.Robot");
        assertEquals(true, yieldsAt(120), "the line names another robot");
        mode("shd.yield-near=200,shd.yield-back=120 list.Target");
        assertEquals(List.of(true, true, false), List.of(yieldsAt(190), yieldsAt(195), yieldsAt(205)),
            "a back gap under the near gap is raised to it");
        assertNotNull(OpponentConfig.parse("shd.yield-near=50"));
        assertNull(OpponentConfig.parse("shd.yield-near=40"));
        assertNull(OpponentConfig.parse("shd.yield-back=90"));
        assertFalse(Knob.SHD_YIELD_NEAR.whole);
    }
}
