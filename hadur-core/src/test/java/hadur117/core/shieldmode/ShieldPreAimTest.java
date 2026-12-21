package hadur117.core.shieldmode;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/**
 * SHIELD-58: a config line's {@code shd.pre-aim=K} turns the gun onto the line to the enemy, with no shot,
 * from K ticks before the enemy's gun is cool while no shield plan holds the gun. The opponent stands still
 * straight north of us, 51 px away, and has not fired; its gun is cool at tick 30. The attack aim is 0.5 rad.
 */
class ShieldPreAimTest {

    private static final double MY_X = 400, MY_Y = 100, ATTACK = 0.5, GUN = 1.0;

    private ShieldMode mode;

    private void mode(String config) {
        List<String> lines = new ArrayList<>(List.of("list.Target"));
        if (config != null) lines.add("config: " + config);
        mode = new ShieldMode(ShieldList.parse(lines), r -> { }, 35, ShieldDesign.parse("stay"));
    }

    /** The command at tick {@code t}, with the gun at {@link #GUN} rad. */
    private ShieldMode.Command at(long t) {
        double ey = MY_Y + 51;
        mode.onScan("list.Target 1.0", t, MY_X, MY_Y, Math.PI / 2, 0, MY_X, ey, Math.PI, 0);
        return mode.tick(new ShieldMode.Situation(t, MY_X, MY_Y, Math.PI / 2, GUN, 0,
            0.1, 100, MY_X, ey, 100, ATTACK, 1.9, false, true, 800, 600));
    }

    @Test
    @Tag("SHIELD-58")
    @DisplayName("SHIELD-58: from K ticks before the enemy's gun is cool, the gun turns onto the line to the enemy and holds fire")
    void gunWaitsOnTheLine() {
        mode("shd.pre-aim=2 list.Target");
        ShieldMode.Command c = at(28);
        assertNotNull(c);
        assertEquals(-GUN, c.gunTurn, 1e-9, "onto the line north, bearing 0");
        assertEquals(0, c.firePower, 1e-9, "no shot");
        mode("shd.pre-aim=2 list.Target");
        c = at(27);
        assertNotNull(c);
        assertEquals(ATTACK - GUN, c.gunTurn, 1e-9, "before K ticks the attack aim holds");
    }

    @Test
    @Tag("SHIELD-58")
    @DisplayName("SHIELD-58: without the line the attack aim plays; the knob is 1 to 6")
    void offWithoutTheLine() {
        mode(null);
        ShieldMode.Command c = at(28);
        assertNotNull(c);
        assertEquals(ATTACK - GUN, c.gunTurn, 1e-9);
        assertNotNull(OpponentConfig.parse("shd.pre-aim=6"));
        assertNull(OpponentConfig.parse("shd.pre-aim=7"));
        assertNull(OpponentConfig.parse("shd.pre-aim=0"));
    }
}
