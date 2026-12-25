package hadur117.core.melee;

import static hadur117.core.melee.Fixtures.*;


import static org.junit.jupiter.api.Assertions.*;

import hadur117.core.world.EnemyTracker;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** MMOVE-38: the time-resolved lane price of a drive. */
@Tag("MMOVE-38")
class LanePathTest {

    private final MinimumRiskMovement move = new MinimumRiskMovement(field(1000, 1000));

    private MinimumRiskMovement.View view(EnemyTracker tracker, double x, double y) {
        return new MinimumRiskMovement.View(pt(x, y), 100, 10, 3, tracker.alive(), List.of(),
            MeleeStrategy.Plan.normal());
    }

    private EnemyTracker crowd() {
        EnemyTracker tracker = new EnemyTracker();
        scan(tracker, "a", 100, 500, 100, 10);
        scan(tracker, "b", 900, 500, 100, 10);
        scan(tracker, "c", 500, 100, 100, 10);
        return tracker;
    }

    @Test
    @DisplayName("MMOVE-38: a drive along a lane, ahead of the shooter, pays; a drive well clear of every lane pays nothing")
    void alongPaysClearDoesNot() {
        MinimumRiskMovement.View v = view(crowd(), 300, 500);
        double along = move.lanePathDamage(v, pt(500, 500));
        double clear = move.lanePathDamage(view(crowd(), 500, 900), pt(520, 900));
        assertTrue(along > 0, "along: " + along);
        assertEquals(0.0, clear, 1e-9);
    }

    @Test
    @DisplayName("MMOVE-38: the lane price is off by default, so the melee mover plays as before")
    void offByDefault() {
        assertFalse(MinimumRiskMovement.LANE_PATH);
    }

    private EnemyTracker faraway() {
        EnemyTracker tracker = new EnemyTracker();
        scan(tracker, "a", 900, 900, 100, 10);
        scan(tracker, "b", 900, 600, 100, 10);
        scan(tracker, "c", 600, 900, 100, 10);
        return tracker;
    }

    @Test
    @Tag("MMOVE-71")
    @DisplayName("MMOVE-71: the enemy-risk factor is under 1 at a wall with no opponent near, and 1 mid-field or with one near")
    void wallGateFactor() {
        assertTrue(move.wallGateFactor(pt(60, 100), view(faraway(), 60, 100)) < 1);
        assertEquals(1.0, move.wallGateFactor(pt(500, 500), view(faraway(), 500, 500)), 1e-9);
        assertEquals(1.0, move.wallGateFactor(pt(60, 500), view(crowd(), 60, 500)), 1e-9);
    }

    @Test
    @Tag("MMOVE-73")
    @DisplayName("MMOVE-73: the wall-hold state enters near a wall with no opponent close, holds a line along it, and leaves when one closes")
    void wallHold() {
        assertFalse(MinimumRiskMovement.WALL_HOLD);
        MinimumRiskMovement m = new MinimumRiskMovement(field(1000, 1000));
        EnemyTracker far = faraway();
        List<java.awt.geom.Point2D.Double> line = m.holdLine(pt(120, 300), far.alive(), 10);
        assertNotNull(line);
        for (java.awt.geom.Point2D.Double p : line) assertEquals(50, p.x, 1e-9);
        EnemyTracker close = new EnemyTracker();
        scan(close, "a", 300, 300, 100, 10);
        scan(close, "b", 900, 900, 100, 10);
        scan(close, "c", 900, 600, 100, 10);
        assertNull(m.holdLine(pt(120, 300), close.alive(), 11));
        assertNull(new MinimumRiskMovement(field(1000, 1000)).holdLine(pt(500, 500), far.alive(), 10));
        MinimumRiskMovement m2 = new MinimumRiskMovement(field(1000, 1000));
        assertNotNull(m2.holdLine(pt(500, 120), far.alive(), 10));
        assertNotNull(new MinimumRiskMovement(field(1000, 1000)).holdLine(pt(900, 100), far.alive(), 10));
        assertNotNull(new MinimumRiskMovement(field(1000, 1000)).holdLine(pt(100, 880), far.alive(), 10));
    }

    @Test
    @Tag("MMOVE-72")
    @DisplayName("MMOVE-72: wall points are offered near a wall with no opponent near them, and not mid-field or beside a shooter")
    void wallPoints() {
        List<java.awt.geom.Point2D.Double> pts = move.wallPoints(view(faraway(), 100, 200));
        assertFalse(pts.isEmpty());
        for (java.awt.geom.Point2D.Double p : pts) assertEquals(50, p.x, 1e-9);
        assertTrue(move.wallPoints(view(faraway(), 500, 500)).isEmpty());
        assertTrue(move.wallPoints(view(crowd(), 100, 500)).isEmpty());
        assertFalse(move.wallPoints(view(faraway(), 900, 200)).isEmpty());
        assertFalse(move.wallPoints(view(faraway(), 200, 100)).isEmpty());
        assertFalse(move.wallPoints(view(faraway(), 200, 860)).isEmpty());
    }

    @Test
    @Tag("MMOVE-72")
    @DisplayName("MMOVE-72: the wall-side destinations are off by default")
    void wallPointsOffByDefault() {
        assertFalse(MinimumRiskMovement.WALL_POINTS);
    }

    @Test
    @Tag("MMOVE-71")
    @DisplayName("MMOVE-71: the wall cut gated on the nearest opponent is off by default")
    void wallGateOffByDefault() {
        assertFalse(MinimumRiskMovement.WALL_GATE);
    }

    @Test
    @Tag("MMOVE-70")
    @DisplayName("MMOVE-70: the real-drive wave check off a team is off by default")
    void momentumSoloOffByDefault() {
        assertFalse(MinimumRiskMovement.MOMENTUM_SOLO);
    }

    @Test
    @Tag("MMOVE-69")
    @DisplayName("MMOVE-69: the gun-ready keep-apart pull is off by default")
    void keepApartOffByDefault() {
        assertFalse(MinimumRiskMovement.KEEP_APART);
    }

    @Test
    @Tag("MMOVE-68")
    @DisplayName("MMOVE-68: the behind-an-opponent destinations are off by default")
    void behindOffByDefault() {
        assertFalse(MinimumRiskMovement.BEHIND);
    }

    @Test
    @Tag("MMOVE-40")
    @DisplayName("MMOVE-40: the spread rerank set is off by default")
    void poolOffByDefault() {
        assertFalse(MinimumRiskMovement.LANE_POOL);
    }

    @Test
    @Tag("MMOVE-39")
    @DisplayName("MMOVE-39: the gun-ready lane timing is off by default")
    void readyOffByDefault() {
        assertFalse(MinimumRiskMovement.LANE_PATH_READY);
    }

    @Test
    @Tag("MMOVE-41")
    @DisplayName("MMOVE-41: the heavier damage weight is off by default, and weighs the damage term more when given")
    void damageWeight() {
        assertFalse(MinimumRiskMovement.LANE_POOL_K);
        double[] risk = {1, 2, 3};
        double[] damage = {0, 1, 2};
        double[] a = MinimumRiskMovement.waveScores(risk, damage);
        double[] b = MinimumRiskMovement.waveScores(risk, damage, 4.5);
        assertEquals(a[0], b[0], 1e-9);
        assertTrue(b[2] > a[2]);
    }

    @Test
    @Tag("MMOVE-42")
    @DisplayName("MMOVE-42: the timed route price is off by default")
    void timedOffByDefault() {
        assertFalse(MinimumRiskMovement.LANE_TIMED);
    }

    @Test
    @Tag("MMOVE-43")
    @DisplayName("MMOVE-43: the sideways held drive is off by default")
    void sideOffByDefault() {
        assertFalse(MinimumRiskMovement.LANE_SIDE);
    }

    @Test
    @Tag("MMOVE-44")
    @DisplayName("MMOVE-44: the far-only timed route is off by default")
    void farOffByDefault() {
        assertFalse(MinimumRiskMovement.LANE_FAR);
    }

    @Test
    @Tag("MMOVE-45")
    @DisplayName("MMOVE-45: the in-flight lift of the timed route is off by default")
    void liftOffByDefault() {
        assertFalse(MinimumRiskMovement.LANE_LIFT);
    }

    @Test
    @Tag("MMOVE-46")
    @DisplayName("MMOVE-46: the aimed-fire cost of a held drive is off by default")
    void holdAimedOffByDefault() {
        assertFalse(MinimumRiskMovement.LANE_HOLDK);
    }
}
