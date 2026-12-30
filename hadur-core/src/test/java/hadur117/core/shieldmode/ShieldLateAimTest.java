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
 * SHIELD-61: with {@code shd.late-aim=1} an enemy shot fired N ticks after its gun was cool is taken as aimed
 * N ticks earlier. We stand still; the enemy drives east at 8 px a tick, 300 px north of us, and fires power 3
 * at tick 40 and again at tick 58, two ticks after its gun cooled, along the head-on line it had two ticks
 * before its usual aim. The second bullet's hit reports whether a predictor held its heading exactly.
 */
class ShieldLateAimTest {

    private static final double MY_X = 400, MY_Y = 100, EY = 400;

    private final List<String> records = new ArrayList<>();

    private static double enemyX(long t) {
        return 60 + 8.0 * t;
    }

    /** Plays the two shots and returns the SB record of the second bullet's hit. */
    private String secondHit(String config, long secondFire, int staleTicks) {
        records.clear();
        List<String> lines = new ArrayList<>(List.of("list.Target"));
        if (config != null) lines.add("config: " + config);
        ShieldMode mode = new ShieldMode(ShieldList.parse(lines), records::add, 35, ShieldDesign.parse("stay"));
        long hitAt = -1;
        double heading = Double.NaN;
        for (long t = 1; t <= secondFire + 40; t++) {
            mode.onScan("list.Target 1.0", t, MY_X, MY_Y, 0, 0, enemyX(t), EY, Math.PI / 2, 8);
            if (t == 41) mode.onEnemyShot(40, 3.0);
            if (t == secondFire + 1) {
                mode.onEnemyShot(secondFire, 3.0);
                long aimedAt = secondFire - 1 - staleTicks;
                heading = ShieldGeometry.bearing(enemyX(aimedAt), EY, MY_X, MY_Y);
                double gap = Math.hypot(enemyX(secondFire) - MY_X, EY - MY_Y);
                hitAt = secondFire + Math.round(gap / 11.0);
            }
            if (t == hitAt) {
                mode.onHitByBullet(t, 3.0, MY_X, MY_Y, heading);
                break;
            }
        }
        String last = null;
        for (String r : records) {
            if (r.startsWith("SB,")) last = r;
        }
        assertNotNull(last, "the hit was recorded");
        return last;
    }

    private static boolean predicted(String sb) {
        return sb.split(",")[5].equals("1");
    }

    @Test
    @Tag("SHIELD-61")
    @DisplayName("SHIELD-61: a shot two ticks late is predicted from the aim two ticks earlier, only with the line")
    void lateShotIsDatedBack() {
        assertTrue(predicted(secondHit("shd.late-aim=1 list.Target", 58, 2)), "the stale aim is exact with the knob on");
        assertEquals(false, predicted(secondHit(null, 58, 2)), "without the line no predictor holds the stale aim");
        assertEquals(false, predicted(secondHit("shd.late-aim=1 other.Robot", 58, 2)), "the line names another robot");
    }

    @Test
    @Tag("SHIELD-61")
    @DisplayName("SHIELD-61: a shot on its cadence, or more than five ticks late, keeps the usual aim")
    void onCadenceAndVeryLateShotsAreUntouched() {
        assertTrue(predicted(secondHit("shd.late-aim=1 list.Target", 56, 0)), "on cadence the usual head-on base holds");
        assertTrue(predicted(secondHit("shd.late-aim=1 list.Target", 56 + 6, 0)), "six ticks late is a pause, not a skipped turn");
        assertNotNull(OpponentConfig.parse("shd.late-aim=1"));
        assertNull(OpponentConfig.parse("shd.late-aim=2"));
        assertTrue(Knob.SHD_LATE_AIM.whole);
    }
}
