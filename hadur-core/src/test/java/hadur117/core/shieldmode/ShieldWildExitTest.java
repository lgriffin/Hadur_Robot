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
 * SHIELD-54: {@code shd.wild-exit=N} ends the crossing shield for the battle once N rounds were
 * left on wild hits. The opponent stands still 400 px north of us.
 */
class ShieldWildExitTest {

    private static final String ENEMY = "list.Target 1.0";
    private static final double MY_X = 400, MY_Y = 100, ENEMY_X = 400, ENEMY_Y = 500;

    private final List<String> records = new ArrayList<>();
    private ShieldMode mode;

    private void make(String line) {
        mode = new ShieldMode(ShieldList.parse(List.of("list.Target", "config: " + line + " list.Target")), records::add, 35);
    }

    private void scan(long time) {
        mode.onScan(ENEMY, time, MY_X, MY_Y, Math.PI / 2, 0, ENEMY_X, ENEMY_Y, Math.PI, 0);
    }

    private void hit(long fireTime, long hitTime, double power, double heading) {
        for (long t = fireTime - 1; t <= fireTime + 1; t++) scan(t);
        mode.onEnemyShot(fireTime, power);
        double travelled = (20 - 3 * power) * (hitTime - fireTime);
        mode.onHitByBullet(hitTime, power, ENEMY_X, ENEMY_Y - travelled, heading);
    }

    /** A round left on three wild hits (9 damage each, far under the battle exit). */
    private void wildRound(int round) {
        mode.newRound(round);
        scan(1);
        hit(30, 50, 2.0, Math.PI + 0.01);
        hit(60, 80, 2.0, Math.PI - 0.01);
        hit(90, 110, 2.0, Math.PI + 0.02);
        assertFalse(mode.active(), "round " + round + " is left on wild hits");
        mode.onRoundEnded(200, true);
    }

    @Test
    @Tag("SHIELD-54")
    @DisplayName("shd.wild-exit=2: the first round left on wild hits shields again next round, the second ends the shield for the battle")
    void secondWildRoundEndsTheBattle() {
        make("shd.cross=1,shd.wild-exit=2");
        wildRound(0);
        assertFalse(mode.battleOff(), "one wild round: the next round shields again");
        mode.newRound(1);
        scan(1);
        assertTrue(mode.active());
        mode.onRoundEnded(200, true);
        wildRound(2);
        assertTrue(mode.battleOff(), "two wild rounds: off for the battle");
        assertTrue(records.contains("SH,2,110,off,wilds"));
        mode.newRound(3);
        scan(1);
        assertFalse(mode.active(), "and stays off");
    }

    @Test
    @Tag("SHIELD-54")
    @DisplayName("without the knob, or with a higher count, wild rounds never end the battle; the knob needs the crossing shield and a whole 1 to 10")
    void offByDefault() {
        make("shd.cross=1");
        for (int r = 0; r < 5; r++) wildRound(r);
        assertFalse(mode.battleOff(), "no knob: every round shields again");
        make("shd.cross=1,shd.wild-exit=3");
        wildRound(0);
        wildRound(1);
        assertFalse(mode.battleOff());
        wildRound(2);
        assertTrue(mode.battleOff());
        assertNotNull(OpponentConfig.parse("shd.wild-exit=1"));
        assertNull(OpponentConfig.parse("shd.wild-exit=0"));
        assertNull(OpponentConfig.parse("shd.wild-exit=11"));
        assertNull(OpponentConfig.parse("shd.wild-exit=1.5"));
    }
}
