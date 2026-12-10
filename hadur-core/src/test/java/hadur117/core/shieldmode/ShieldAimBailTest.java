package hadur117.core.shieldmode;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/**
 * SHIELD-45: a config line's {@code shd.aim-bail} hands a round to the duel once that many of its
 * first enemy bullets hit us off the heading their shield shot was planned against, and the round's
 * later hits do not count towards the battle's exit. The opponent stands still 400 px north of us.
 */
class ShieldAimBailTest {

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
    @Tag("SHIELD-45")
    @DisplayName("one hit off the planned heading ends the round at shd.aim-bail=1; one on it does not")
    void offAimHitEndsTheRound() {
        mode("shd.aim-bail=1 list.Target");
        shieldedHit(6, Math.PI);
        assertTrue(mode.active(), "a hit on the planned heading is not evidence of an off-centre aim");
        shieldedHit(40, Math.PI + 0.02);
        assertFalse(mode.active(), "a hit 0.02 rad off it ends the round");
        assertTrue(records.stream().anyMatch(r -> r.endsWith(",exit,aim")), "the exit is recorded as aim");
    }

    @Test
    @Tag("SHIELD-45")
    @DisplayName("shd.aim-bail=2 needs two off-aim hits")
    void countsToK() {
        mode("shd.aim-bail=2 list.Target");
        shieldedHit(6, Math.PI + 0.02);
        assertTrue(mode.active());
        shieldedHit(40, Math.PI - 0.02);
        assertFalse(mode.active());
    }

    @Test
    @Tag("SHIELD-45")
    @DisplayName("the round's hits after the bail do not count towards the battle's damage exit")
    void laterHitsAreTheDuels() {
        mode("shd.aim-bail=1 list.Target");
        shieldedHit(6, Math.PI + 0.02);
        for (int i = 0; i < 20; i++) mode.onHitByBullet(100 + 10 * i, 3.0, MY_X, MY_Y, Math.PI);
        assertFalse(mode.battleOff(), "320 damage taken while the duel had the round");
    }

    @Test
    @Tag("SHIELD-45")
    @DisplayName("without the line an off-aim hit leaves the shield on, as before")
    void offByDefault() {
        mode(null);
        shieldedHit(6, Math.PI + 0.02);
        assertTrue(mode.active());
        mode("shd.aim-bail=1 other.Bot");
        shieldedHit(6, Math.PI + 0.02);
        assertTrue(mode.active(), "another opponent's line changes nothing");
    }

    /** An enemy shot at {@code fireTime}, a shield bullet fired at it, and ticks on to {@code until} with no meeting. */
    private void unmet(long fireTime, long until) {
        for (long t = fireTime - 5; t <= fireTime; t++) scan(t);
        mode.onEnemyShot(fireTime, 1.0);
        double gun = 0;
        double x = MY_X;
        for (long t = fireTime + 1; t <= until; t++) {
            ShieldMode.Command c = mode.tick(new ShieldMode.Situation(t, x, MY_Y, Math.PI / 2, gun, 0,
                0.1, 100, ENEMY_X, ENEMY_Y, 100, 0, 1.9, false, true));
            if (c == null) return;
            gun += c.gunTurn;
            x += c.ahead;
        }
    }

    @Test
    @Tag("SHIELD-45")
    @DisplayName("with shd.aim-early=1 a shield shot that passed its meeting tick unmet ends the round before the bullet lands")
    void unmetShotEndsTheRoundEarly() {
        mode("shd.aim-bail=1,shd.aim-early=1 list.Target");
        unmet(6, 28);
        assertTrue(mode.active(), "the round's first bullet never counts");
        unmet(40, 62);
        assertFalse(mode.active(), "the meeting tick of the second passed with no interception");
        mode("shd.aim-bail=1 list.Target");
        unmet(6, 28);
        assertTrue(mode.active(), "without aim-early only a hit counts");
    }
}
