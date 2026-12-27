package hadur117.core.shieldmode;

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
 * SHIELD-64: {@code shd.miss-exit=N} ends the shield for the battle once N enemy bullets that our
 * shield shot missed have hit us. The opponent stands still 400 px north of us.
 */
class ShieldMissExitTest {

    private static final String ENEMY = "list.Target 1.0";
    private static final double MY_X = 400, MY_Y = 100, ENEMY_X = 400, ENEMY_Y = 500;

    private final List<String> records = new ArrayList<>();
    private ShieldMode mode;

    private void mode(String config) {
        List<String> lines = new ArrayList<>(List.of("list.Target"));
        if (config != null) lines.add("config: " + config);
        mode = new ShieldMode(ShieldList.parse(lines), records::add, 35, ShieldDesign.parse("stay"));
    }

    private void scan(long time) {
        mode.onScan(ENEMY, time, MY_X, MY_Y, 0, 0, ENEMY_X, ENEMY_Y, Math.PI, 0);
    }

    /** An enemy shot at {@code fireTime}, a shield bullet fired at it, and the bullet's hit at {@code heading}. */
    private void shieldedHit(long fireTime, double heading) {
        for (long t = fireTime - 5; t <= fireTime; t++) scan(t);
        mode.onEnemyShot(fireTime, 1.0);
        double gun = 0;
        double x = MY_X;
        boolean fired = false;
        for (long t = fireTime + 1; t < fireTime + 34 && !fired; t++) {
            ShieldMode.Command c = mode.tick(new ShieldMode.Situation(t, x, MY_Y, Math.PI / 2, gun, 0,
                0.1, 100, ENEMY_X, ENEMY_Y, 100, 0, 1.9, false, true));
            fired = c.firePower > 0 && !c.attack;
            gun += c.gunTurn;
            x += c.ahead;
        }
        assertTrue(fired, "a shield bullet left");
        long hitTime = fireTime + 23;
        mode.onHitByBullet(hitTime, 1.0, MY_X, ENEMY_Y - 17 * 23, heading);
    }

    @Test
    @Tag("SHIELD-64")
    @DisplayName("shd.miss-exit=2: the second hit by a bullet our shield shot missed ends the battle; the first does not")
    void missedShotsEndTheBattle() {
        mode("shd.miss-exit=2 list.Target");
        shieldedHit(6, Math.PI + 0.02);
        assertFalse(mode.battleOff(), "one missed shot is not enough");
        shieldedHit(40, Math.PI + 0.02);
        assertTrue(mode.battleOff(), "the second ends it");
    }

    @Test
    @Tag("SHIELD-64")
    @DisplayName("without the knob a missed shot never ends the battle; the value is a whole 1 to 20")
    void offByDefaultAndRange() {
        mode("shd.aim-bail=9 list.Target");
        shieldedHit(6, Math.PI + 0.02);
        shieldedHit(40, Math.PI + 0.02);
        assertFalse(mode.battleOff());
        assertNotNull(OpponentConfig.parse("shd.miss-exit=1"));
        assertNotNull(OpponentConfig.parse("shd.miss-exit=20"));
        assertNull(OpponentConfig.parse("shd.miss-exit=0"));
        assertNull(OpponentConfig.parse("shd.miss-exit=21"));
        assertNull(OpponentConfig.parse("shd.miss-exit=2.5"));
    }
}
