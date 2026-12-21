package hadur117.core.shieldmode;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/**
 * SHIELD-59: with shield fire on (a {@code shield-fire:} line), a config line's {@code shd.fire-idle=1} keeps only
 * the idle-path attack shots: none is squeezed in before the shield deadline of the enemy's next bullet. The opponent
 * stands still 400 px north of us and has not fired; its gun is cool at tick 30.
 */
class ShieldFireIdleTest {

    private static final double MY_X = 400, MY_Y = 100, ATTACK = 0.0, GUN = 0.0;

    private ShieldMode mode;

    private void mode(String config) {
        List<String> lines = new ArrayList<>(List.of("list.Target", "shield-fire: list.Target"));
        if (config != null) lines.add("config: " + config);
        mode = new ShieldMode(ShieldList.parse(lines), r -> { }, 35, ShieldDesign.parse("stay"));
    }

    /** The shot power shield mode fires at tick {@code t}, with the gun on the attack aim and cool. */
    private double fireAt(long t) {
        double ey = MY_Y + 400;
        mode.onScan("list.Target 1.0", t, MY_X, MY_Y, Math.PI / 2, 0, MY_X, ey, Math.PI, 0);
        ShieldMode.Command c = mode.tick(new ShieldMode.Situation(t, MY_X, MY_Y, Math.PI / 2, GUN, 0,
            0.1, 100, MY_X, ey, 100, ATTACK, 1.9, true, true, 800, 600));
        return c == null ? -1 : c.firePower;
    }

    @Test
    @Tag("SHIELD-59")
    @DisplayName("SHIELD-59: before the enemy has been silent IDLE_TICKS the shot waits; after it, the idle shot plays")
    void onlyIdleShots() {
        mode(null);
        assertEquals(1.9, fireAt(10), 1e-9, "shield fire squeezes a shot in before the deadline");
        mode("shd.fire-idle=1 list.Target");
        assertEquals(0, fireAt(10), 1e-9, "with the line it waits");
        mode("shd.fire-idle=1 list.Target");
        assertEquals(1.9, fireAt(ShieldMode.IDLE_TICKS + 3), 1e-9, "the idle-path shot plays");
    }

    @Test
    @Tag("SHIELD-59")
    @DisplayName("SHIELD-59: off for an opponent the line does not name; the knob is 0 or 1")
    void scopedAndRanged() {
        mode("shd.fire-idle=1 other.Robot");
        assertEquals(1.9, fireAt(10), 1e-9, "another robot's line leaves this one as master");
        assertNotNull(OpponentConfig.parse("shd.fire-idle=1"));
        assertNull(OpponentConfig.parse("shd.fire-idle=2"));
        assertTrue(Knob.SHD_FIRE_IDLE.whole);
    }
}
