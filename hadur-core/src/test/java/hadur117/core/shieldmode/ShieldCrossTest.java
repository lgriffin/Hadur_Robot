package hadur117.core.shieldmode;

import static org.junit.jupiter.api.Assertions.assertEquals;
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
 * SHIELD-42: the crossing shield inside shield mode, switched on by a config line's
 * {@code shd.cross=1} for a shield-listed opponent. The opponent stands still 400 px north of us.
 */
class ShieldCrossTest {

    private static final String ENEMY = "list.Target 1.0";
    private static final double MY_X = 400, MY_Y = 100, ENEMY_X = 400, ENEMY_Y = 500;

    private final List<String> records = new ArrayList<>();
    private ShieldMode mode;

    private ShieldMode cross(String... more) {
        List<String> lines = new ArrayList<>(List.of("list.Target", "config: shd.cross=1 list.Target"));
        lines.addAll(List.of(more));
        mode = new ShieldMode(ShieldList.parse(lines), records::add, 35);
        return mode;
    }

    private void scan(long time) {
        mode.onScan(ENEMY, time, MY_X, MY_Y, Math.PI / 2, 0, ENEMY_X, ENEMY_Y, Math.PI, 0);
    }

    private ShieldMode.Situation situation(long time, double gunHeading, double gunHeat, double energy,
                                           double enemyY, double enemyEnergy) {
        return new ShieldMode.Situation(time, MY_X, MY_Y, Math.PI / 2, gunHeading, gunHeat, 0.1, energy,
            ENEMY_X, enemyY, enemyEnergy, 0, 1.9, true, true);
    }

    private void shot(long fireTime, double power) {
        for (long t = fireTime - 1; t <= fireTime + 1; t++) scan(t);
        mode.onEnemyShot(fireTime, power);
    }

    /** A bullet of {@code power} fired at {@code fireTime} hits us at {@code hitTime} flying along {@code heading}. */
    private void hit(long fireTime, long hitTime, double power, double heading) {
        shot(fireTime, power);
        double travelled = (20 - 3 * power) * (hitTime - fireTime);
        mode.onHitByBullet(hitTime, power, ENEMY_X, ENEMY_Y - travelled, heading);
    }

    @Test
    @Tag("SHIELD-42")
    @DisplayName("off by default: a shield-listed opponent with no shd.cross line, another opponent's line, and an unlisted opponent's own line all leave it off")
    void offByDefault() {
        mode = new ShieldMode(ShieldList.parse(List.of("list.Target")), records::add, 35);
        scan(1);
        assertFalse(mode.cross());
        mode = new ShieldMode(ShieldList.parse(List.of("list.Target", "config: shd.cross=1 other.Bot")), records::add, 35);
        scan(1);
        assertFalse(mode.cross());
        mode = new ShieldMode(ShieldList.parse(List.of("other.Bot", "config: shd.cross=1 list.Target")), records::add, 35);
        scan(1);
        assertFalse(mode.cross(), "the line alone does not shield an opponent off the shield list");
        assertFalse(mode.listed());
        mode = new ShieldMode(ShieldList.parse(List.of("list.Target", "config: shd.cross=0 list.Target")), records::add, 35);
        scan(1);
        assertFalse(mode.cross());
        cross();
        scan(1);
        assertTrue(mode.cross());
        assertNotNull(OpponentConfig.parse("shd.cross=1"));
        assertNull(OpponentConfig.parse("shd.cross=2"));
        assertNull(OpponentConfig.parse("shd.cross=0.5"));
    }

    /** The tick a shield shot is ordered for a bullet fired at tick 30, with the turn of {@code skipped} not run (0: none). */
    private long shieldShotTick(long skipped) {
        mode = new ShieldMode(ShieldList.parse(List.of("list.Target")), records::add, 35);
        shot(30, 2.0);
        double gun = 0;
        double x = MY_X;
        for (long t = 31; t < 60; t++) {
            if (t == skipped) continue;
            ShieldMode.Command c = mode.tick(new ShieldMode.Situation(t, x, MY_Y, Math.PI / 2, gun, 0, 0.1, 100,
                ENEMY_X, ENEMY_Y, 100, 0, 1.9, true, true));
            if (c == null) return -1;
            if (c.firePower > 0 && !c.attack) return t;
            x += c.ahead;
            gun += c.gunTurn;
        }
        return -1;
    }

    @Test
    @Tag("SHIELD-44")
    @DisplayName("a turn skipped on the tick a shield shot was planned for does not give the bullet up: it is planned again")
    void skippedFireTickIsPlannedAgain() {
        long planned = shieldShotTick(0);
        assertTrue(planned > 31, "the bullet is shielded when no turn is skipped: " + planned);
        long again = shieldShotTick(planned);
        assertTrue(again > planned, "the skipped tick's bullet still gets a shield shot, later: " + again);
    }

    @Test
    @Tag("SHIELD-42")
    @DisplayName("a head-on bullet is met: the plan steps 0.1 px aside, fires the least power on its tick and the shot truly crosses")
    void shootsAHeadOnBulletDown() {
        cross();
        shot(30, 2.0);
        double gun = 0;
        ShieldMode.Command fired = null;
        double x = MY_X;
        long firedAt = 0;
        for (long t = 31; t < 60 && fired == null; t++) {
            ShieldMode.Command c = mode.tick(new ShieldMode.Situation(t, x, MY_Y, Math.PI / 2, gun, 0, 0.1, 100,
                ENEMY_X, ENEMY_Y, 100, 0, 1.9, true, true));
            assertNotNull(c);
            if (c.firePower > 0) {
                fired = c;
                firedAt = t;
            } else {
                x += c.ahead; // heading east: a step ahead moves x
                gun += c.gunTurn;
            }
        }
        assertNotNull(fired, "a shield shot was fired");
        assertFalse(fired.attack);
        assertEquals(0.1, fired.firePower, 1e-9);
        assertEquals(0.1, Math.abs(x - MY_X), 1e-9, "it fired from the step aside");
        assertEquals(-(x - MY_X), fired.ahead, 1e-9, "and steps back on the firing tick");
        CrossShot.Flight b = new CrossShot.Flight(ENEMY_X, ENEMY_Y, 30, 14, Math.PI);
        long last = ShieldGeometry.lastTurnBeforeContact(ENEMY_X, ENEMY_Y, 30, 14, x, MY_Y);
        assertTrue(CrossShot.crosses(b, x, MY_Y, firedAt, gun, fired.firePower, last));
        assertEquals(1, mode.shieldShots());
    }

    @Test
    @Tag("SHIELD-42")
    @DisplayName("three wild hits among the round's last six bullets end the round's shielding; the next round shields again")
    void wildHitsEndTheRound() {
        cross();
        scan(1);
        hit(30, 50, 2.0, Math.PI + 0.01);
        hit(60, 80, 2.0, Math.PI - 0.01);
        assertTrue(mode.active(), "two wild hits stay");
        hit(90, 110, 2.0, Math.PI + 0.02);
        assertFalse(mode.active());
        assertTrue(records.contains("SH,0,110,exit,wild"));
        assertFalse(mode.battleOff());
        mode.newRound(1);
        scan(1);
        assertTrue(mode.active(), "the next round shields again");
        hit(30, 50, 2.0, Math.PI + 0.01);
        hit(60, 80, 2.0, Math.PI - 0.01);
        assertTrue(mode.active(), "the count starts again each round");
    }

    @Test
    @Tag("SHIELD-42")
    @DisplayName("weak hits, hits on the planned heading and bullets shot down are not wild; old wild hits fall out of the last six")
    void whatIsNotWild() {
        cross();
        scan(1);
        for (int i = 0; i < 5; i++) hit(30 + 30 * i, 50 + 30 * i, 0.5, Math.PI + 0.01 * (i + 1));
        assertTrue(mode.active(), "hits under power 1 never count");
        for (int i = 0; i < 5; i++) hit(200 + 30 * i, 220 + 30 * i, 2.0, Math.PI);
        assertTrue(mode.active(), "hits on the planned heading are not wild");
        mode.newRound(1);
        scan(1);
        hit(30, 50, 2.0, Math.PI + 0.01);
        hit(60, 80, 2.0, Math.PI - 0.01);
        for (int i = 0; i < 5; i++) {
            shot(100 + 30 * i, 2.0);
            mode.onIntercepted(110 + 30 * i, 2.0, ENEMY_X, ENEMY_Y - 140, Math.PI);
        }
        hit(300, 320, 2.0, Math.PI + 0.01);
        assertTrue(mode.active(), "the two early wild hits are older than the last six bullets");
    }

    @Test
    @Tag("SHIELD-42")
    @Tag("CONF-2")
    @DisplayName("shd.bail-hits sets the wild hits that end the round")
    void bailHitsSetsTheCount() {
        mode = new ShieldMode(ShieldList.parse(List.of("list.Target", "config: shd.cross=1,shd.bail-hits=2 list.Target")),
            records::add, 35);
        scan(1);
        hit(30, 50, 2.0, Math.PI + 0.01);
        assertTrue(mode.active());
        hit(60, 80, 2.0, Math.PI - 0.01);
        assertFalse(mode.active());
    }

    @Test
    @Tag("SHIELD-42")
    @DisplayName("the battle is never left on the budget or the 150 exit, only after 800 damage taken while shielding (or shd.stay's)")
    void battleExit() {
        cross();
        for (int r = 0; r < 20; r++) {
            mode.newRound(r);
            scan(1);
            // Two hits a round on the planned heading: 32 damage, never wild.
            hit(30, 50, 3.0, Math.PI);
            hit(60, 80, 3.0, Math.PI);
            mode.onRoundEnded(100, false);
        }
        assertTrue(mode.budget().exceeded(), "640 damage is far over SHIELD-6's budget");
        assertFalse(mode.battleOff(), "and under 800");
        for (int r = 20; r < 26; r++) {
            mode.newRound(r);
            scan(1);
            hit(30, 50, 3.0, Math.PI);
            hit(60, 80, 3.0, Math.PI);
        }
        assertTrue(mode.battleOff(), "past 800 it is off for the battle");
        mode = new ShieldMode(ShieldList.parse(List.of("list.Target", "config: shd.cross=1,shd.stay=100 list.Target")),
            records::add, 35);
        scan(1);
        for (int i = 0; i < 7; i++) hit(30 + 30 * i, 50 + 30 * i, 3.0, Math.PI);
        assertTrue(mode.battleOff(), "shd.stay=100 leaves after 112");
    }

    @Test
    @Tag("SHIELD-42")
    @DisplayName("inside 110 px the duel drives until the gap passes 160 px, and hits taken meanwhile do not count")
    void closeRangeHandOver() {
        cross();
        scan(1);
        assertNotNull(mode.tick(situation(2, 0, 0, 100, MY_Y + 120, 100)), "120 px: the shield keeps the drive");
        assertNull(mode.tick(situation(3, 0, 0, 100, MY_Y + 105, 100)), "inside 110 px the duel drives");
        assertTrue(mode.active(), "the round is not left");
        for (int i = 0; i < 4; i++) mode.onHitByBullet(10 + i, 3.0, MY_X, MY_Y + 18, Math.PI + 0.3);
        assertTrue(mode.active(), "hits while the duel drives are not the shield's");
        assertNull(mode.tick(situation(20, 0, 0, 100, MY_Y + 150, 100)), "still the duel's at 150 px");
        assertNotNull(mode.tick(situation(21, 0, 0, 100, MY_Y + 165, 100)), "past 160 px the shield is back");
    }

    @Test
    @Tag("SHIELD-42")
    @DisplayName("the round is left when our energy is under 0.3, and after 250 quiet ticks unless the enemy is behind on energy; never the battle")
    void spentAndQuiet() {
        cross();
        scan(1);
        assertNull(mode.tick(situation(5, 0, 0, 0.2, ENEMY_Y, 50)));
        assertTrue(records.contains("SH,0,5,exit,spent"));
        mode.newRound(1);
        scan(1);
        assertNotNull(mode.tick(situation(249, 0, 0, 100, ENEMY_Y, 100)));
        assertNull(mode.tick(situation(250, 0, 0, 100, ENEMY_Y, 100)));
        assertTrue(records.contains("SH,1,250,exit,quiet"));
        assertFalse(mode.battleOff(), "a silent enemy never ends the battle's shielding");
        mode.newRound(2);
        scan(1);
        assertNotNull(mode.tick(situation(400, 0, 0, 100, ENEMY_Y, 60)), "an enemy behind on energy is waited out");
        assertTrue(mode.active());
    }

    @Test
    @Tag("SHIELD-42")
    @DisplayName("the plan follows the guess the enemy's bullets fit: after bullets at a fixed offset the shot is planned against that offset")
    void plansAgainstTheLearnedGuess() {
        cross();
        scan(1);
        double offset = 0.004; // 1.6 px beside our centre at 400 px: weak bullets, so never wild
        for (int i = 0; i < 4; i++) hit(30 + 30 * i, 50 + 30 * i, 0.5, Math.PI + offset);
        shot(200, 2.0);
        ShieldMode.Command fired = null;
        double gun = 0;
        long firedAt = 0;
        for (long t = 201; t < 230 && fired == null; t++) {
            ShieldMode.Command c = mode.tick(situation(t, gun, 0, 100, ENEMY_Y, 100));
            assertNotNull(c);
            if (c.firePower > 0) {
                fired = c;
                firedAt = t;
            } else {
                assertEquals(0, c.ahead, 1e-12, "a bullet passing beside us needs no step aside");
                gun += c.gunTurn;
            }
        }
        assertNotNull(fired);
        CrossShot.Flight b = new CrossShot.Flight(ENEMY_X, ENEMY_Y, 200, 14, Math.PI + offset);
        long last = ShieldGeometry.lastTurnBeforeContact(ENEMY_X, ENEMY_Y, 200, 14, MY_X, MY_Y);
        assertTrue(CrossShot.crosses(b, MY_X, MY_Y, firedAt, gun, fired.firePower, last),
            "the shot crosses the offset bullet's true path");
    }

    @Test
    @Tag("SHIELD-42")
    @DisplayName("a hit is judged against the heading its shot was planned on, though the fit has moved since")
    void hitJudgedAgainstThePlannedHeading() {
        cross();
        scan(1);
        shot(30, 2.0);
        assertNotNull(mode.tick(situation(31, 0, 0, 100, ENEMY_Y, 100)), "planned on the first guess, head-on");
        // Weak bullets teach an offset while the first is in the air.
        for (int i = 0; i < 3; i++) {
            shot(32 + i, 0.5);
            mode.onIntercepted(40 + i, 0.5, ENEMY_X, ENEMY_Y - 18.5 * (8), Math.PI + 0.004);
        }
        for (int i = 0; i < 3; i++) {
            mode.onHitByBullet(50, 2.0, ENEMY_X, ENEMY_Y - 14 * 20, Math.PI);
            if (i < 2) {
                shot(60 + 30 * i, 2.0);
                mode.tick(situation(61 + 30 * i, 0, 0, 100, ENEMY_Y, 100));
            }
        }
        assertTrue(mode.active(), "the first hit flew where its shot was planned, so three wild hits were not reached");
    }

    @Test
    @Tag("SHIELD-42")
    @DisplayName("a bullet that passes us without a hit counts among the round's last six")
    void passedBulletsCount() {
        cross();
        scan(1);
        hit(30, 50, 2.0, Math.PI + 0.01);
        hit(60, 80, 2.0, Math.PI - 0.02);
        for (int i = 0; i < 5; i++) shot(100 + i, 2.0);
        assertNotNull(mode.tick(situation(200, 0, 5, 100, ENEMY_Y, 100)), "five bullets have long passed");
        hit(300, 320, 2.0, Math.PI + 0.03);
        assertTrue(mode.active(), "the two early wild hits are older than the last six bullets");
    }
}
