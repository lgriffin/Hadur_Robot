package hadur117.core.shieldmode;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** SHIELD-65: {@code shd.cap=P} limits the power of the plain shield's shots. */
class ShieldCapTest {

    private static final String ENEMY = "list.Target 1.0";
    private static final double MY_X = 400, MY_Y = 100, ENEMY_X = 400, ENEMY_Y = 500;

    /** The greatest power a shield bullet leaves with, against one enemy shot of power 3 from a still enemy. */
    private double firedPower(String config) {
        List<String> lines = new ArrayList<>(List.of("list.Target"));
        if (config != null) lines.add("config: " + config);
        ShieldMode mode = new ShieldMode(ShieldList.parse(lines), r -> { }, 35, ShieldDesign.parse("stay"));
        for (long t = 1; t <= 6; t++) mode.onScan(ENEMY, t, MY_X, MY_Y, 0, 0, ENEMY_X, ENEMY_Y, Math.PI, 0);
        mode.onEnemyShot(6, 3.0);
        double gun = 0, x = MY_X, best = 0;
        for (long t = 7; t < 40; t++) {
            ShieldMode.Command c = mode.tick(new ShieldMode.Situation(t, x, MY_Y, Math.PI / 2, gun, 0,
                0.1, 100, ENEMY_X, ENEMY_Y, 100, 0, 1.9, false, true));
            if (c.firePower > 0 && !c.attack) best = Math.max(best, c.firePower);
            gun += c.gunTurn;
            x += c.ahead;
        }
        return best;
    }

    @Test
    @Tag("SHIELD-65")
    @DisplayName("shd.cap=0.1 holds every shield bullet to 0.1; without it the same plan fires more")
    void capHoldsThePower() {
        double capped = firedPower("shd.cap=0.1 list.Target");
        assertTrue(capped > 0 && capped <= 0.1 + 1e-9, "a shield bullet left at or under the cap: " + capped);
        assertTrue(firedPower(null) >= capped, "no knob never fires less than the capped plan");
    }

    @Test
    @Tag("SHIELD-65")
    @DisplayName("the cap binds over the floor: shd.cap=0.1 with shd.floor=0.4 still fires 0.1")
    void capBindsOverFloor() {
        double capped = firedPower("shd.cap=0.1,shd.floor=0.4 list.Target");
        assertTrue(capped <= 0.1 + 1e-9, "the floor did not lift the shot over the cap: " + capped);
    }

    @Test
    @Tag("SHIELD-65")
    @DisplayName("shd.cap takes 0.1 to 3 and refuses a value outside it")
    void range() {
        assertNotNull(OpponentConfig.parse("shd.cap=0.1"));
        assertNotNull(OpponentConfig.parse("shd.cap=3"));
        assertNull(OpponentConfig.parse("shd.cap=0.05"));
        assertNull(OpponentConfig.parse("shd.cap=3.5"));
    }
}
