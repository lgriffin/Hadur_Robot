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
 * SHIELD-55: {@code shd.late-exit=K} ends the crossing shield for the battle once the enemy has
 * fired K shots 2 to 11 ticks after its gun was cool. A power-3 gun is cool 16 ticks after a shot.
 */
class ShieldLateExitTest {

    private static final String ENEMY = "list.Target 1.0";

    private final List<String> records = new ArrayList<>();
    private ShieldMode mode;

    private void make(String line) {
        mode = new ShieldMode(ShieldList.parse(List.of("list.Target", "config: " + line + " list.Target")), records::add, 35);
        mode.onScan(ENEMY, 1, 400, 100, Math.PI / 2, 0, 400, 500, Math.PI, 0);
    }

    /** Shots of power 3, each {@code late} ticks after the gun was cool, from tick 20; returns the next tick. */
    private long shots(long t, int n, int late) {
        for (int i = 0; i < n; i++) {
            mode.onEnemyShot(t, 3.0);
            t += 16 + late;
        }
        return t;
    }

    @Test
    @Tag("SHIELD-55")
    @DisplayName("shd.late-exit=3: shots 2 to 11 ticks late count, and the third ends the shield for the battle")
    void lateShotsEndTheBattle() {
        make("shd.cross=1,shd.late-exit=3");
        long t = shots(20, 5, 0);
        t = shots(t, 2, 4); // the first shot of this run is on cadence; the next counts
        assertTrue(mode.active());
        t = shots(t, 1, 11);
        assertTrue(mode.active(), "two late shots so far");
        shots(t, 2, 0);
        assertFalse(mode.active(), "the third late shot ends it");
        assertTrue(mode.battleOff());
        assertTrue(records.stream().anyMatch(r -> r.endsWith(",off,late")));
    }

    @Test
    @Tag("SHIELD-55")
    @DisplayName("on-cadence shots, one tick late and pauses over 11 ticks never count; no knob, no exit; a whole 2 to 100")
    void otherShotsDoNotCount() {
        make("shd.cross=1,shd.late-exit=2");
        long t = shots(20, 4, 0);
        t = shots(t, 4, 1);
        t = shots(t, 4, 20);
        assertTrue(mode.active(), "on cadence, one tick late and pauses are not late shots");
        make("shd.cross=1");
        shots(20, 10, 5);
        assertFalse(mode.battleOff(), "no knob: late shots never end the battle");
        make("shd.late-exit=2");
        assertFalse(mode.cross(), "the knob alone does not play the crossing shield");
        assertNotNull(OpponentConfig.parse("shd.late-exit=2"));
        assertNull(OpponentConfig.parse("shd.late-exit=1"));
        assertNull(OpponentConfig.parse("shd.late-exit=101"));
        assertNull(OpponentConfig.parse("shd.late-exit=2.5"));
    }
    @Test
    @Tag("SHIELD-55")
    @DisplayName("shd.late-by=R: late shots after round R never end the shield; up to R they do; a whole 1 to 34")
    void lateByCapsTheRound() {
        make("shd.cross=1,shd.late-exit=2,shd.late-by=14");
        mode.newRound(15);
        mode.onScan(ENEMY, 1, 400, 100, Math.PI / 2, 0, 400, 500, Math.PI, 0);
        shots(20, 10, 5);
        assertFalse(mode.battleOff(), "after round 14 the late shots do not end the battle");
        make("shd.cross=1,shd.late-exit=2,shd.late-by=14");
        mode.newRound(14);
        mode.onScan(ENEMY, 1, 400, 100, Math.PI / 2, 0, 400, 500, Math.PI, 0);
        shots(20, 4, 5);
        assertTrue(mode.battleOff(), "in round 14 they still do");
        assertNotNull(OpponentConfig.parse("shd.late-by=1"));
        assertNotNull(OpponentConfig.parse("shd.late-by=34"));
        assertNull(OpponentConfig.parse("shd.late-by=0"));
        assertNull(OpponentConfig.parse("shd.late-by=35"));
    }
}
