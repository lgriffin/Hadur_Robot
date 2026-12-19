package hadur117.core.shieldmode;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/**
 * SHIELD-56: {@code shd.fire-late=P} fires from the shield, as a fire line does, once at least
 * {@link ShieldMode#FIRE_LATE_MIN_SHOTS} enemy shots have been seen and P percent of them came 3 or more
 * ticks after the enemy's gun was cool. A power-3 gun is cool 16 ticks after a shot.
 */
class ShieldFireLateTest {

    private static final String ENEMY = "list.Target 1.0";

    private ShieldMode mode;

    private void make(String line) {
        List<String> lines = line == null ? List.of("list.Target") : List.of("list.Target", "config: " + line + " list.Target");
        mode = new ShieldMode(ShieldList.parse(lines), r -> { }, 35);
        mode.onScan(ENEMY, 1, 400, 100, Math.PI / 2, 0, 400, 500, Math.PI, 0);
    }

    /** Shots of power 3, each {@code late} ticks after the gun was cool; returns the next tick. */
    private long shots(long t, int n, int late) {
        for (int i = 0; i < n; i++) {
            mode.onEnemyShot(t, 3.0);
            t += 16 + late;
        }
        return t;
    }

    @Test
    @Tag("SHIELD-56")
    @DisplayName("shd.fire-late=5: off before the shot count, on once 5% of the shots came late")
    void lateShareTurnsTheFireOn() {
        make("shd.fire-late=5");
        assertFalse(mode.fire());
        long t = shots(20, 2, 4); // the second shot is late
        assertFalse(mode.fire(), "too few shots yet");
        t = shots(t, 26, 0);
        assertFalse(mode.fire(), "one late shot in 27 is under 5%");
        t = shots(t, 2, 4);
        t = shots(t, 2, 0);
        assertTrue(mode.fire(), "3 late shots in 31 is over 5%");
        shots(t, 80, 0);
        assertFalse(mode.fire(), "the share falls under 5% again and the fire stops");
    }

    @Test
    @Tag("SHIELD-56")
    @DisplayName("no knob, or shots on cadence or a steady 1 to 2 ticks late, leave the shield's hold; pauses count; the knob is 0.5 to 50")
    void otherwiseTheHoldStays() {
        make(null);
        shots(20, 40, 5);
        assertFalse(mode.fire(), "no knob: late shots never fire");
        make("shd.fire-late=1");
        long t = shots(20, 20, 0);
        t = shots(t, 20, 2);
        assertFalse(mode.fire(), "on cadence and a steady two ticks late are not off cadence");
        shots(t, 2, 20);
        assertTrue(mode.fire(), "pauses count");
        assertNotNull(OpponentConfig.parse("shd.fire-late=0.5"));
        assertNull(OpponentConfig.parse("shd.fire-late=0.4"));
        assertNull(OpponentConfig.parse("shd.fire-late=51"));
    }
}
