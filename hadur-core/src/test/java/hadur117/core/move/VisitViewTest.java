package hadur117.core.move;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import hadur117.core.model.Wave;
import hadur117.core.physics.BattleField;
import hadur117.core.physics.MovementPredictor;
import java.awt.geom.Point2D;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** VISIT-1, VISIT-2: the surf's view of our own crossings of every enemy wave. */
class VisitViewTest {

    private static final BattleField FIELD = new BattleField(800, 600);

    /** Where we stand in every test: 300 px south of the enemy. */
    private static final Point2D.Double ME = new Point2D.Double(400, 200);

    private static MoveController controller() {
        return new MoveController(FIELD, new MovementPredictor(FIELD));
    }

    /** An enemy wave from 300 px north of us, in one fixed situation, fired on {@code fireTime}. */
    private static Wave wave(long fireTime) {
        Point2D.Double enemy = new Point2D.Double(400, 500);
        Wave w = new Wave("abc.Shadow 3.83c", enemy, ME, 0, fireTime, 2.0, Math.PI / 2, 8, 1, FIELD,
            new MovementPredictor(FIELD));
        w.setAccel(0).setDistance(ME.distance(enemy)).setVchangeTime(10).setTargetEnergy(100)
            .setSourceEnergy(100).setGunHeat(0).setEnemiesAlive(1).setLastBulletFiredTime(0);
        w.setWallDistances();
        return w;
    }

    /** Lets {@code count} waves fired a tick apart pass us while we stand still; returns the next free tick. */
    private static long pass(MoveController m, long from, int count, boolean bullets) {
        long t = from;
        for (int i = 0; i < count; i++, t++) {
            Wave w = wave(t);
            w.firingWave = bullets;
            m.addWave(w);
            m.checkWaves(t, ME);
        }
        for (long end = t + 40; t < end; t++) m.checkWaves(t, ME);
        return t;
    }

    /** The danger of the intersection centred on guess factor {@code gf}, one body wide. */
    private static double dangerAt(MoveController m, Wave w, double gf) {
        m.clearNeighborCache();
        return m.getDangerScore(w, new Wave.Intersection(w.firingAngle(gf), 18.0 / 300), 0);
    }

    @Test
    @Tag("VISIT-1")
    @DisplayName("with no line the view does not exist: nothing is filed and the danger is the views' own")
    void offByDefault() {
        MoveController plain = controller();
        MoveController zero = controller();
        zero.setVisitView(0, true);
        long t = pass(plain, 1, 200, false);
        pass(zero, 1, 200, false);
        assertEquals(0, plain.visitCount());
        assertEquals(0, zero.visitCount(), "a share of 0 builds no view");
        Wave w = wave(t);
        assertEquals(dangerAt(plain, w, 0.0), dangerAt(zero, w, 0.0), 0.0);
        assertEquals(dangerAt(plain, w, 0.8), dangerAt(zero, w, 0.8), 0.0);
    }

    @Test
    @Tag("VISIT-1")
    @DisplayName("once the view holds its minimum, its density is high where we have crossed and near zero where we have not")
    void densityFollowsOurCrossings() {
        MoveController all = controller();
        all.setVisitView(1.0, true);
        long t = pass(all, 1, MoveController.VISIT_MIN + 50, false);
        assertTrue(all.visitCount() >= MoveController.VISIT_MIN, "crossings filed: " + all.visitCount());
        Wave w = wave(t);
        // We stood still, so every crossing sits at guess factor 0, and at share 1 only the view speaks.
        double here = dangerAt(all, w, 0.0);
        double away = dangerAt(all, w, 0.8);
        assertTrue(here > 0.9 && here <= 1.0 + 1e-9, "a body-wide window on our habit holds nearly all of it: " + here);
        assertTrue(away < 0.01, "an angle we never cross: " + away);
    }

    @Test
    @Tag("VISIT-1")
    @DisplayName("the danger is the other views' score times 1 less the share plus the share times the view's density")
    void shareMixesTheTwo() {
        MoveController plain = controller();
        MoveController half = controller();
        MoveController all = controller();
        half.setVisitView(0.5, true);
        all.setVisitView(1.0, true);
        long t = pass(plain, 1, MoveController.VISIT_MIN + 50, false);
        pass(half, 1, MoveController.VISIT_MIN + 50, false);
        pass(all, 1, MoveController.VISIT_MIN + 50, false);
        Wave w = wave(t);
        for (double gf : new double[] {0.0, 0.3, 0.8}) {
            assertEquals(0.5 * dangerAt(plain, w, gf) + 0.5 * dangerAt(all, w, gf), dangerAt(half, w, gf), 1e-9,
                "guess factor " + gf);
        }
        all.setVisitView(7, true);
        assertEquals(1.0, all.visitShare(), 0.0, "the share is held at 1");
    }

    @Test
    @Tag("VISIT-1")
    @DisplayName("below its minimum the view files crossings but leaves the danger alone")
    void waitsForItsMinimum() {
        MoveController plain = controller();
        MoveController visit = controller();
        visit.setVisitView(0.5, true);
        long t = pass(plain, 1, MoveController.VISIT_MIN - 20, false);
        pass(visit, 1, MoveController.VISIT_MIN - 20, false);
        assertTrue(visit.visitCount() > 0 && visit.visitCount() < MoveController.VISIT_MIN);
        Wave w = wave(t);
        assertEquals(dangerAt(plain, w, 0.0), dangerAt(visit, w, 0.0), 0.0);
    }

    @Test
    @Tag("VISIT-2")
    @DisplayName("every wave teaches the view; with the shots-only line only a bullet's wave does")
    void everyWaveOrBulletsOnly() {
        MoveController every = controller();
        MoveController shots = controller();
        every.setVisitView(0.5, true);
        shots.setVisitView(0.5, false);
        long t = pass(every, 1, 60, false);
        pass(shots, 1, 60, false);
        assertEquals(60, every.visitCount(), "a wave with no bullet is filed");
        assertEquals(0, shots.visitCount(), "shots only: a wave with no bullet is not");
        pass(every, t, 5, true);
        pass(shots, t, 5, true);
        assertEquals(65, every.visitCount(), "a bullet's wave is filed once");
        assertEquals(5, shots.visitCount());
    }
}
