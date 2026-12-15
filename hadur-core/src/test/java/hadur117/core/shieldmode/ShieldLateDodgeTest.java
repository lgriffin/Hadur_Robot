package hadur117.core.shieldmode;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/**
 * SHIELD-49: a config line's {@code shd.late-dodge=D} steps D px sideways after an enemy shot fired two
 * or more ticks after its gun was cool, and stops again before the enemy's next shot. The opponent stands
 * still 400 px north of us and fires power 3 bullets (16 ticks of gun heat at 0.1 a tick).
 */
class ShieldLateDodgeTest {

    private static final String ENEMY = "list.Target 1.0";
    private static final double MY_Y = 100, ENEMY_X = 400, ENEMY_Y = 500;

    private final List<String> records = new ArrayList<>();
    private ShieldMode mode;
    private double x = 400;
    private double v;

    private void mode(String config) {
        List<String> lines = new ArrayList<>(List.of("list.Target"));
        if (config != null) lines.add("config: " + config);
        mode = new ShieldMode(ShieldList.parse(lines), records::add, 35, ShieldDesign.parse("stay"));
    }

    /** Plays ticks {@code from} to {@code to}, moving as each command asks (accelerate 1, brake 2, top speed 8); returns the furthest step asked for. */
    private double play(long from, long to) {
        double most = 0;
        for (long t = from; t <= to; t++) {
            mode.onScan(ENEMY, t, x, MY_Y, Math.PI / 2, v, ENEMY_X, ENEMY_Y, Math.PI, 0);
            ShieldMode.Command c = mode.tick(new ShieldMode.Situation(t, x, MY_Y, Math.PI / 2, 0, 0,
                0.1, 100, ENEMY_X, ENEMY_Y, 100, 0, 1.9, false, true, 800, 600));
            double ahead = c == null ? 0 : c.ahead;
            if (Math.abs(ahead) > Math.abs(most)) most = ahead;
            double want = Math.signum(ahead) * Math.min(8, Math.sqrt(2 * 2 * Math.abs(ahead)));
            v = want > v ? Math.min(want, v + 1) : Math.max(want, v - 2);
            if (Math.abs(ahead) < 1e-9 && Math.abs(v) <= 2) v = 0;
            x += v;
        }
        return most;
    }

    /** Two shots on the enemy's cadence, then a third three ticks after its gun was cool; the step asked for after the third. */
    private double lateShot() {
        play(1, 30);
        mode.onEnemyShot(30, 3.0);
        play(31, 46);
        mode.onEnemyShot(46, 3.0);
        assertTrue(Math.abs(play(47, 65)) < 1, "a shot on cadence asks for no step (only the shield's own 0.1 px step aside)");
        mode.onEnemyShot(65, 3.0);
        return play(66, 66);
    }

    @Test
    @Tag("SHIELD-49")
    @DisplayName("SHIELD-49: a late shot starts a sideways step of the line's px")
    void lateShotSteps() {
        mode("shd.late-dodge=36 list.Target");
        assertEquals(36, Math.abs(lateShot()), 1e-9);
        assertTrue(records.stream().anyMatch(r -> r.contains(",late-step,")), "the step is recorded");
    }

    @Test
    @Tag("SHIELD-49")
    @DisplayName("SHIELD-49: the step ends, stopped, before the enemy's gun is cool again")
    void stepStopsBeforeNextShot() {
        mode("shd.late-dodge=36 list.Target");
        lateShot();
        double start = 400;
        play(67, 78);
        assertTrue(Math.abs(x - start) > 20, "moved sideways: " + x);
        assertEquals(0, v, 1e-9, "stopped three ticks before the enemy's gun is cool");
    }

    @Test
    @Tag("SHIELD-49")
    @DisplayName("SHIELD-49: no step without the line, nor for a bullet about to arrive")
    void offWithoutLine() {
        mode(null);
        assertTrue(Math.abs(lateShot()) < 1, "no step without the line");
        mode("shd.late-dodge=36 list.Target");
        x = 400;
        v = 0;
        play(1, 30);
        mode.onEnemyShot(30, 3.0);
        play(31, 46);
        mode.onEnemyShot(46, 3.0);
        play(47, 65);
        // The enemy moves to 100 px away before its late shot: the bullet arrives within 10 ticks.
        mode.onScan(ENEMY, 66, x, MY_Y, Math.PI / 2, 0, ENEMY_X, MY_Y + 100, Math.PI, 0);
        mode.onEnemyShot(66, 3.0);
        ShieldMode.Command c = mode.tick(new ShieldMode.Situation(67, x, MY_Y, Math.PI / 2, 0, 0,
            0.1, 100, ENEMY_X, MY_Y + 100, 100, 0, 1.9, false, true, 800, 600));
        assertTrue(c == null || Math.abs(c.ahead) < 1, "no step for a bullet about to arrive");
    }

    @Test
    @Tag("SHIELD-49")
    @DisplayName("SHIELD-49: no step where both sides would end within 30 px of a wall; a zero line is skipped")
    void noStepWhenBothSidesHitWalls() {
        mode("shd.late-dodge=120 list.Target");
        // A field 200 px wide: a 120 px step from x = 400 - 300 = 100 ends at -20 or 220, both outside.
        x = 100;
        v = 0;
        for (long t = 1; t <= 65; t++) {
            if (t == 30 || t == 46) mode.onEnemyShot(t, 3.0);
            mode.onScan(ENEMY, t, x, MY_Y, Math.PI / 2, 0, 100, ENEMY_Y, Math.PI, 0);
            mode.tick(new ShieldMode.Situation(t, x, MY_Y, Math.PI / 2, 0, 0,
                0.1, 100, 100, ENEMY_Y, 100, 0, 1.9, false, true, 200, 600));
        }
        mode.onEnemyShot(65, 3.0);
        mode.onScan(ENEMY, 66, x, MY_Y, Math.PI / 2, 0, 100, ENEMY_Y, Math.PI, 0);
        ShieldMode.Command c = mode.tick(new ShieldMode.Situation(66, x, MY_Y, Math.PI / 2, 0, 0,
            0.1, 100, 100, ENEMY_Y, 100, 0, 1.9, false, true, 200, 600));
        assertTrue(c == null || Math.abs(c.ahead) < 1, "no step into a wall");
        records.clear();
        mode("shd.late-dodge=0 list.Target");
        x = 400;
        v = 0;
        assertTrue(Math.abs(lateShot()) < 1, "a zero line is out of range and skipped");
    }
}
