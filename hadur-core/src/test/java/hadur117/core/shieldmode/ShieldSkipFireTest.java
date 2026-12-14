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
 * SHIELD-48: a config line's {@code shd.skip-fire=1} keeps the shield through skipped turns. A shot seen
 * across missed scans is dated by the enemy's gun heat, its spots are drawn between the scans either side
 * of the gap, and a shield shot whose fire tick was skipped is planned again. The opponent stands still
 * 400 px north of us.
 */
class ShieldSkipFireTest {

    private static final String ENEMY = "list.Target 1.0";
    private static final double MY_X = 400, MY_Y = 100, ENEMY_X = 400, ENEMY_Y = 500;

    private final List<String> records = new ArrayList<>();
    private ShieldMode mode;

    private void mode(String config) {
        List<String> lines = new ArrayList<>(List.of("list.Target"));
        if (config != null) lines.add("config: " + config);
        mode = new ShieldMode(ShieldList.parse(lines), records::add, 35, ShieldDesign.parse("stay"));
    }

    private void scan(long time, double enemyX) {
        mode.onScan(ENEMY, time, MY_X, MY_Y, 0, 0, enemyX, ENEMY_Y, Math.PI, 0);
    }

    private ShieldMode.Command tick(long t, double x, double gun) {
        return mode.tick(new ShieldMode.Situation(t, x, MY_Y, Math.PI / 2, gun, 0,
            0.1, 100, ENEMY_X, ENEMY_Y, 100, 0, 1.9, false, true));
    }

    /** The tick a shield bullet leaves for a shot at {@code fireTime}, skipping our turn at {@code skip}; -1 when none. */
    private long shieldShot(long fireTime, long skip) {
        for (long t = fireTime - 5; t <= fireTime; t++) scan(t, ENEMY_X);
        mode.onEnemyShot(fireTime, 1.0);
        double gun = 0;
        double x = MY_X;
        for (long t = fireTime + 1; t < fireTime + 34; t++) {
            if (t == skip) continue;
            ShieldMode.Command c = tick(t, x, gun);
            gun += c.gunTurn;
            x += c.ahead;
            if (c.firePower > 0 && !c.attack) return t;
        }
        return -1;
    }

    @Test
    @Tag("SHIELD-48")
    @DisplayName("across missed scans the shot is dated by the enemy's gun heat; off, or with no gap, the guess stands")
    void datesByGunHeat() {
        mode("shd.skip-fire=1 list.Target");
        scan(1, ENEMY_X);
        // The round's gun heat of 3 cools at 0.1 a tick: the enemy can first fire on tick 30.
        assertEquals(30, mode.resolveFireTime(28, 28, 32), "held at the cool tick inside [28, 31]");
        assertEquals(22, mode.resolveFireTime(18, 18, 23), "never past the tick before the scan");
        assertEquals(31, mode.resolveFireTime(31, 31, 32), "no gap: the guess stands");
        mode(null);
        scan(1, ENEMY_X);
        assertEquals(28, mode.resolveFireTime(28, 28, 32), "off: the guess stands");
    }

    @Test
    @Tag("SHIELD-48")
    @DisplayName("a missed scan's spots are drawn straight between the scans either side")
    void interpolatesAcrossTheGap() {
        mode("shd.skip-fire=1 list.Target");
        scan(10, 300);
        scan(13, 330);
        double[] s = mode.stateAt(11);
        assertNotNull(s);
        assertEquals(310, s[2], 1e-9, "a third of the way from 300 to 330");
        assertEquals(ENEMY_Y, s[3], 1e-9);
        assertEquals(MY_X, s[0], 1e-9);
        assertEquals(330, mode.stateAt(13)[2], 1e-9, "a scanned tick is its own scan");
        assertNull(mode.stateAt(14), "no scan after it: nothing to draw between");
    }

    @Test
    @Tag("SHIELD-48")
    @DisplayName("a shield shot whose fire tick was skipped is planned again; off, the bullet goes unshielded")
    void replansASkippedFireTick() {
        mode(null);
        long planned = shieldShot(6, -1);
        assertTrue(planned > 6, "a shield bullet leaves when no turn is skipped");

        mode(null);
        assertEquals(-1, shieldShot(6, planned), "off: skipping the fire tick loses the shot");

        mode("shd.skip-fire=1 list.Target");
        long again = shieldShot(6, planned);
        assertTrue(again > planned, "on: the shot is planned again and leaves after the skipped tick");
    }

    /** A shot at {@code fireTime} with the scans of {@code missing} lost; the tick its shield bullet leaves, -1 when none. */
    private long shotAcrossGap(long fireTime, long lastScan, long... missing) {
        for (long t = 1; t <= lastScan; t++) {
            boolean lost = false;
            for (long m : missing) lost |= m == t;
            if (!lost) scan(t, ENEMY_X);
        }
        mode.onEnemyShot(fireTime, 1.0);
        double gun = 0;
        double x = MY_X;
        for (long t = lastScan + 1; t < fireTime + 34; t++) {
            ShieldMode.Command c = tick(t, x, gun);
            gun += c.gunTurn;
            x += c.ahead;
            if (c.firePower > 0 && !c.attack) return t;
        }
        return -1;
    }

    @Test
    @Tag("SHIELD-48")
    @DisplayName("a shot whose firing scans were missed is still shielded from the spots either side")
    void shieldsAcrossMissedScans() {
        mode("shd.skip-fire=1 list.Target");
        assertTrue(shotAcrossGap(6, 7, 5, 6) > 7, "scans 5 and 6 lost: drawn between 4 and 7");
        mode("shd.skip-fire=1 list.Target");
        assertTrue(shotAcrossGap(8, 7, 7) > 7, "no scan after the firing tick: the latest scan stands in");
    }
}
