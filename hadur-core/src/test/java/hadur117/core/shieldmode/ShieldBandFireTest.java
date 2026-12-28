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
 * SHIELD-67: a config line's {@code shd.band-fire} timed the main gun's shot inside the crossing shield's yield band.
 * The opponent stands 100 px north of us (inside the band) and fired one power 3 bullet at tick 30.
 */
class ShieldBandFireTest {

    private static final double MY_X = 400, MY_Y = 100, ENEMY_Y = 200;

    /** The band's answer at tick {@code t} to an asked power of 2.0. */
    private static double asked(String config, long t) {
        List<String> lines = new ArrayList<>(List.of("list.Target"));
        if (config != null) lines.add("config: " + config);
        ShieldMode mode = new ShieldMode(ShieldList.parse(lines), r -> { }, 35, ShieldDesign.parse("stay"));
        double answer = Double.NaN;
        for (long tick = 1; tick <= t; tick++) {
            if (tick == 30) mode.onEnemyShot(30, 3.0);
            mode.onScan("list.Target 1.0", tick, MY_X, MY_Y, Math.PI / 2, 0, MY_X, ENEMY_Y, Math.PI, 0);
            mode.tick(new ShieldMode.Situation(tick, MY_X, MY_Y, Math.PI / 2, 0, 0, 0.1, 100, MY_X, ENEMY_Y, 100,
                0, 2.0, true, true, 800, 600));
            if (tick == t) answer = mode.bandPower(2.0, tick, 0.1);
        }
        return answer;
    }

    @Test
    @Tag("SHIELD-67")
    @DisplayName("SHIELD-67: without the line the asked power comes back as it is")
    void offWithoutTheLine() {
        assertEquals(2.0, asked("shd.cross=1 list.Target", 31), 0);
        assertEquals(2.0, asked("shd.band-fire=1 list.Target", 31), 0, "the knob needs the crossing shield");
    }

    @Test
    @Tag("SHIELD-67")
    @DisplayName("SHIELD-67: with the line the answer is the asked power, a lower one (2) or a held shot (1), never more")
    void neverMoreThanAsked() {
        for (long t : new long[] {31, 33, 36}) {
            double hold = asked("shd.cross=1,shd.band-fire=1 list.Target", t);
            assertTrue(Double.isNaN(hold) || hold == 2.0, "1 keeps or holds, at " + t);
            double cut = asked("shd.cross=1,shd.band-fire=2 list.Target", t);
            assertTrue(Double.isNaN(cut) || (cut >= 0.1 - 1e-9 && cut <= 2.0 + 1e-9), "2 cuts, at " + t);
            if (!Double.isNaN(hold)) assertEquals(2.0, cut, 1e-9, "a shot that is allowed whole is not cut");
        }
    }

    @Test
    @Tag("SHIELD-67")
    @DisplayName("SHIELD-67: the knob is a whole number, 1 or 2")
    void knobShape() {
        assertNotNull(OpponentConfig.parse("shd.band-fire=1"));
        assertNotNull(OpponentConfig.parse("shd.band-fire=2"));
        assertNull(OpponentConfig.parse("shd.band-fire=0"));
        assertNull(OpponentConfig.parse("shd.band-fire=3"));
    }
}
