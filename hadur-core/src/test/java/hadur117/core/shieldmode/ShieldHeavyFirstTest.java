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
 * SHIELD-57: a config line's {@code shd.heavy-first=1} plans the heaviest crossing enemy bullet first,
 * not the earliest. The opponent stands still 400 px north of us and fires a power-0.1 bullet, then a
 * power-3 one a tick later.
 */
class ShieldHeavyFirstTest {

    private static final String ENEMY = "list.Target 1.0";
    private static final double MY_X = 400, MY_Y = 100, ENEMY_X = 400, ENEMY_Y = 500;

    private ShieldMode mode;

    private void mode(String config) {
        List<String> lines = new ArrayList<>(List.of("list.Target"));
        if (config != null) lines.add("config: " + config);
        mode = new ShieldMode(ShieldList.parse(lines), r -> { }, 35, ShieldDesign.parse("stay"));
    }

    private void scan(long time) {
        mode.onScan(ENEMY, time, MY_X, MY_Y, 0, 0, ENEMY_X, ENEMY_Y, Math.PI, 0);
    }

    private void tick(long t) {
        mode.tick(new ShieldMode.Situation(t, MY_X, MY_Y, Math.PI / 2, 0, 0,
            0.1, 100, ENEMY_X, ENEMY_Y, 100, 0, 1.9, false, true));
    }

    /** The power of the bullet planned for on the first tick with both shots in the air. */
    private double plannedAfterTwoShots() {
        for (long t = 25; t <= 30; t++) scan(t);
        mode.onEnemyShot(30, 0.1);
        scan(31);
        mode.onEnemyShot(31, 3.0);
        scan(32);
        tick(32);
        return mode.planWavePower();
    }

    @Test
    @Tag("SHIELD-57")
    @DisplayName("shd.heavy-first=1 plans the power-3 bullet behind the power-0.1 one; off, the earliest keeps the plan")
    void heaviestBulletGetsThePlan() {
        mode("shd.heavy-first=1 list.Target");
        assertEquals(3.0, plannedAfterTwoShots(), 1e-9);
        mode(null);
        assertEquals(0.1, plannedAfterTwoShots(), 1e-9);
    }

    @Test
    @Tag("SHIELD-57")
    @DisplayName("the knob is 0 or 1")
    void knobRange() {
        assertNotNull(OpponentConfig.parse("shd.heavy-first=1"));
        assertNotNull(OpponentConfig.parse("shd.heavy-first=0"));
        assertNull(OpponentConfig.parse("shd.heavy-first=2"));
    }
}
