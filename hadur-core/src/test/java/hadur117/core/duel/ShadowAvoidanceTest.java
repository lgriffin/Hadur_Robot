package hadur117.core.duel;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import hadur117.core.gun.GunController;
import hadur117.core.model.Wave;
import hadur117.core.move.PlanInterval;
import hadur117.core.physics.BattleField;
import hadur117.core.physics.MovementPredictor;
import hadur117.core.physics.Rules;
import java.awt.geom.Point2D;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/**
 * GUN-7 through the duel's seam: a plan interval from movement (MOVE-8) and a candidate
 * bullet of ours give the damage the bullet's shadow would save us.
 */
class ShadowAvoidanceTest {

    static final BattleField FIELD = new BattleField(800, 600);
    static final Point2D.Double ENEMY = new Point2D.Double(400, 550);
    static final Point2D.Double ME = new Point2D.Double(400, 100);

    /** The enemy's firing wave at tick 30, power 1.95, aimed at us from straight above. */
    static Wave wave() {
        Wave w = new Wave("enemy", ENEMY, ME, 0, 30, 1.95, 0, 0, 1, FIELD, new MovementPredictor(FIELD));
        w.firingWave = true;
        return w;
    }

    /** The bearing from the enemy to us, straight south. */
    static final double DOWN = Math.PI;

    static PlanInterval interval(Wave w, double danger) {
        return new PlanInterval(w, DOWN - 0.05, DOWN + 0.05, danger);
    }

    static ShadowAvoidance seam(PlanInterval... plan) {
        // At tick 33: the wave has flown 3 turns, the shot would leave on 34 from where we are.
        return new ShadowAvoidance(800, 600).prepare(List.of(plan), ME, 33);
    }

    /**
     * The heading, scanned in 0.005 rad steps either side of straight at the enemy, whose
     * bullet saves the most. Exactly collinear bullets shadow a single bearing, which has no
     * width; a slightly oblique path sweeps a narrow range of bearings as the two close.
     */
    static double bestHeading(ShadowAvoidance s) {
        double best = 0;
        double bestSaved = -1;
        for (int i = -80; i <= 80; i++) {
            double h = i * 0.005;
            double saved = s.avoided(h, 1.95);
            if (saved > bestSaved) {
                bestSaved = saved;
                best = h;
            }
        }
        return best;
    }

    @Test
    @Tag("GUN-7")
    @DisplayName("a bullet fired close to the line at the enemy meets the enemy's bullet on its way down")
    void nearHeadOnBulletSavesDamage() {
        ShadowAvoidance s = seam(interval(wave(), 0.2));
        double heading = bestHeading(s);
        double saved = s.avoided(heading, 1.95);
        assertTrue(saved > 0, "saved " + saved + " at " + heading);
        // At most the whole interval's danger times the bullet's damage.
        assertTrue(saved <= 0.2 * Rules.getBulletDamage(1.95) + 1e-12, "saved " + saved);
        assertEquals(0.2 * Rules.getBulletDamage(1.95), s.ceiling(1.95), 1e-12);
    }

    @Test
    @Tag("GUN-7")
    @DisplayName("a bullet fired away from the interval saves nothing")
    void sideBulletSavesNothing() {
        ShadowAvoidance s = seam(interval(wave(), 0.2));
        assertEquals(0.0, s.avoided(Math.PI / 2, 1.95), 0.0);
        assertEquals(0.0, s.avoided(Math.PI, 1.95), 0.0, "fired away from the enemy, it never meets the wave");
    }

    @Test
    @Tag("GUN-7")
    @DisplayName("what the wave's shadows already stop is not counted twice")
    void alreadyShadowedIsNotCountedAgain() {
        Wave w = wave();
        PlanInterval p = interval(w, 0.2);
        double heading = bestHeading(seam(p));
        double fresh = seam(p).avoided(heading, 1.95);
        assertTrue(fresh > 0);
        // A certain shadow over the whole interval: nothing is left to stop.
        w.setShadows(List.of(new double[] {DOWN - 0.1, DOWN + 0.1}));
        assertEquals(0.0, seam(p).avoided(heading, 1.95), 0.0);
    }

    @Test
    @Tag("GUN-7")
    @DisplayName("the saving scales with the surf's chance of a hit there and the enemy bullet's damage")
    void savingScalesWithDangerAndDamage() {
        Wave w = wave();
        double heading = bestHeading(seam(interval(w, 0.1)));
        double base = seam(interval(w, 0.1)).avoided(heading, 1.95);
        assertTrue(base > 0);
        assertEquals(2 * base, seam(interval(w, 0.2)).avoided(heading, 1.95), 1e-12);
        assertEquals(0.0, seam(interval(w, 0.0)).avoided(heading, 1.95), 0.0);
        Wave light = wave();
        light.setBulletPower(0.5);
        light.firingWave = true;
        assertTrue(seam(interval(light, 0.1)).ceiling(1.95) < seam(interval(w, 0.1)).ceiling(1.95));
    }

    @Test
    @Tag("GUN-7")
    @DisplayName("a wave of uncertain power counts half, as in the surf (WAVE-3)")
    void uncertainWaveCountsHalf() {
        Wave sure = wave();
        Wave unsure = wave();
        unsure.uncertain = true;
        double heading = bestHeading(seam(interval(sure, 0.2)));
        double full = seam(interval(sure, 0.2)).avoided(heading, 1.95);
        assertTrue(full > 0);
        assertEquals(full / 2, seam(interval(unsure, 0.2)).avoided(heading, 1.95), 1e-12);
    }

    @Test
    @Tag("GUN-7")
    @DisplayName("a wave that has already passed us is dropped, and with no wave the seam is inactive")
    void passedWavesAreDropped() {
        Wave w = wave();
        // 500 px at 14.15 a turn: past us by tick 70.
        ShadowAvoidance late = new ShadowAvoidance(800, 600).prepare(List.of(interval(w, 0.2)), ME, 70);
        assertFalse(late.active());
        assertTrue(seam(interval(w, 0.2)).active());
        assertFalse(new ShadowAvoidance(800, 600).prepare(List.of(), ME, 33).active());
        assertEquals(0.0, late.ceiling(1.95), 0.0);
    }

    @Test
    @Tag("GUN-7")
    @DisplayName("the shadow term is on in the release")
    void shippedOn() {
        assertTrue(GunController.SHADOW_AIM);
    }

    @Test
    @Tag("GUN-37")
    @DisplayName("no covering angles are offered unless the knob is set")
    void coverIsOffByDefault() {
        ShadowAvoidance s = seam(interval(wave(), 0.2));
        assertEquals(0, s.coverAngles(1.95).length);
        s.setCover(3);
        assertEquals(3, s.coverAngles(1.95).length);
        s.setCover(99);
        assertEquals(ShadowAvoidance.MAX_COVER, s.coverAngles(1.95).length, "clamped");
        s.setCover(0);
        assertEquals(0, s.coverAngles(1.95).length);
    }

    @Test
    @Tag("GUN-37")
    @DisplayName("a bullet fired along a covering angle meets the enemy bullet it was aimed to stop")
    void coverAngleMeetsTheEnemyBullet() {
        Wave w = wave();
        // We leave from off the line of fire, so the two flights cross at an angle.
        Point2D.Double from = new Point2D.Double(330, 120);
        long now = 33;
        double enemyAngle = DOWN + 0.02;
        for (double power : new double[] {0.1, 1.95, 3.0}) {
            double speed = Rules.getBulletSpeed(power);
            double a = ShadowAvoidance.coverAngle(ENEMY, w.bulletSpeed(), w.distanceTraveled(now + 1),
                enemyAngle, from, speed);
            assertTrue(a >= 0 && a < 2 * Math.PI, "angle " + a);
            // Fly both and find their closest approach.
            double closest = Double.MAX_VALUE;
            for (double t = 0; t < 60; t += 0.01) {
                double ex = ENEMY.x + (w.distanceTraveled(now + 1) + w.bulletSpeed() * t) * Math.sin(enemyAngle);
                double ey = ENEMY.y + (w.distanceTraveled(now + 1) + w.bulletSpeed() * t) * Math.cos(enemyAngle);
                double ox = from.x + speed * t * Math.sin(a);
                double oy = from.y + speed * t * Math.cos(a);
                closest = Math.min(closest, Math.hypot(ex - ox, ey - oy));
            }
            assertTrue(closest < 0.2, "power " + power + " closest " + closest);
        }
    }

    @Test
    @Tag("GUN-37")
    @DisplayName("a covering angle saves damage the seam counts, where the gun's fixed offsets save none")
    void coverAngleSavesDamage() {
        Wave w = wave();
        Point2D.Double from = new Point2D.Double(330, 120);
        ShadowAvoidance s = new ShadowAvoidance(800, 600).prepare(List.of(interval(w, 0.2)), from, 33);
        s.setCover(3);
        double[] cover = s.coverAngles(1.95);
        assertEquals(3, cover.length);
        double best = 0;
        for (double a : cover) best = Math.max(best, s.avoided(a, 1.95));
        assertTrue(best > 0, "saved " + best);
        // Straight at the enemy from here crosses none of the interval's bullets in time.
        double atEnemy = Math.atan2(ENEMY.x - from.x, ENEMY.y - from.y);
        assertTrue(best > s.avoided(atEnemy + 0.3, 1.95));
    }

    @Test
    @Tag("GUN-54")
    @DisplayName("the danger peak's covering angle replaces or joins the evenly spaced ones, and without a peak nothing changes")
    void coverPickAimsAtThePeak() {
        Wave w = wave();
        Point2D.Double from = new Point2D.Double(330, 120);
        PlanInterval p = interval(w, 0.2);
        ShadowAvoidance s = new ShadowAvoidance(800, 600).prepare(List.of(p), from, 33);
        s.setCover(3);
        double[] even = s.coverAngles(1.95);
        double peak = p.low + 0.8 * (p.high - p.low);
        s.setCoverPick(1, x -> peak);
        double[] only = s.coverAngles(1.95);
        assertEquals(1, only.length, "the peak alone");
        // Independent check: fly both bullets along their own lines; ours must reach the enemy
        // bullet that left along the peak heading, and a different heading gives a different aim.
        assertTrue(closestApproach(w, from, only[0], peak) < 0.5, "meets the bullet along the peak");
        double other = p.low + 0.2 * (p.high - p.low);
        s.setCoverPick(1, x -> other);
        double[] elsewhere = s.coverAngles(1.95);
        assertTrue(closestApproach(w, from, elsewhere[0], other) < 0.5, "meets the bullet along the other heading");
        assertTrue(closestApproach(w, from, elsewhere[0], peak) > 0.5, "the other aim does not meet the peak bullet");
        s.setCoverPick(1, x -> peak);
        s.setCoverPick(2, x -> peak);
        double[] both = s.coverAngles(1.95);
        assertEquals(4, both.length, "the peak and the evenly spaced angles");
        assertEquals(only[0], both[0], 1e-12);
        for (int i = 0; i < 3; i++) assertEquals(even[i], both[i + 1], 1e-12);
        s.setCoverPick(1, x -> Double.NaN);
        assertEquals(3, s.coverAngles(1.95).length, "no peak: the evenly spaced angles");
        s.setCoverPick(0, x -> peak);
        assertEquals(3, s.coverAngles(1.95).length, "off");
        s.setCoverPick(1, null);
        assertEquals(3, s.coverAngles(1.95).length, "no finder: off");
    }

    /** Closest distance, over the next 200 ticks, between our bullet (angle, power 1.95) and an enemy bullet on a heading. */
    private static double closestApproach(Wave w, Point2D.Double from, double ourAngle, double enemyAngle) {
        double ours = Rules.getBulletSpeed(1.95);
        double travelled = w.distanceTraveled(34);
        double best = Double.MAX_VALUE;
        for (double t = 0; t <= 200; t += 0.01) {
            double ox = from.x + ours * t * Math.sin(ourAngle);
            double oy = from.y + ours * t * Math.cos(ourAngle);
            double ex = w.sourceLocation.x + (travelled + w.bulletSpeed() * t) * Math.sin(enemyAngle);
            double ey = w.sourceLocation.y + (travelled + w.bulletSpeed() * t) * Math.cos(enemyAngle);
            best = Math.min(best, Math.hypot(ox - ex, oy - ey));
        }
        return best;
    }

    @Test
    @Tag("GUN-37")
    @DisplayName("an enemy bullet that cannot be caught gives no covering angle")
    void noCoverForABulletFlyingAway() {
        // The enemy bullet is past us and faster than ours: it is never met.
        double a = ShadowAvoidance.coverAngle(new Point2D.Double(400, 550), 19.7, 600, DOWN,
            new Point2D.Double(400, 100), 11.0);
        assertTrue(Double.isNaN(a));
    }

    @Test
    @Tag("GUN-37")
    @DisplayName("bullets of equal speed meet only when the enemy's is closing, and the trade settings are kept in range")
    void equalSpeedsAndTradeRange() {
        Point2D.Double from = new Point2D.Double(330, 120);
        // Same speed, closing: one meeting; same speed, flying away: none.
        double closing = ShadowAvoidance.coverAngle(ENEMY, 14.0, 42, DOWN + 0.02, from, 14.0);
        assertTrue(closing >= 0 && closing < 2 * Math.PI, "angle " + closing);
        assertTrue(Double.isNaN(ShadowAvoidance.coverAngle(ENEMY, 14.0, 42, 0.0, from, 14.0)));
        // Slower than the enemy bullet and behind it: no real meeting time.
        assertTrue(Double.isNaN(ShadowAvoidance.coverAngle(ENEMY, 19.7, 42, 0.0, from, 11.0)));
        ShadowAvoidance s = seam(interval(wave(), 0.2));
        assertEquals(1.0, s.coverWeight(), 0.0);
        assertEquals(0.0, s.coverKeep(), 0.0);
        s.setCoverTrade(0.5, 0.4);
        assertEquals(0.5, s.coverWeight(), 0.0);
        assertEquals(0.4, s.coverKeep(), 0.0);
        s.setCoverTrade(7, 3);
        assertEquals(1.0, s.coverWeight(), 0.0, "out of range reads as in full");
        assertEquals(1.0, s.coverKeep(), 0.0, "clamped");
        s.setCoverTrade(-1, -1);
        assertEquals(1.0, s.coverWeight(), 0.0);
        assertEquals(0.0, s.coverKeep(), 0.0);
    }
}
