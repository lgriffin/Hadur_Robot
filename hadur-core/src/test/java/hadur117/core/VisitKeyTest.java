package hadur117.core;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

import hadur117.core.gun.GunFormula;
import hadur117.core.model.Wave;
import hadur117.core.move.VisitFormula;
import hadur117.core.physics.BattleField;
import hadur117.core.physics.MovementPredictor;
import java.awt.geom.Point2D;
import java.util.Arrays;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/**
 * VISIT-1: the visit view files us as the main gun files a target. The gun and the movement may not
 * depend on each other, so each spells out its own formula; this test, outside both, holds them together.
 */
class VisitKeyTest {

    private static final BattleField FIELD = new BattleField(800, 600);

    private static Wave wave(double heading, double velocity, int sign, double accel, int vchange) {
        Point2D.Double source = new Point2D.Double(150, 480);
        Point2D.Double target = new Point2D.Double(520, 140);
        Wave w = new Wave("abc.Shadow 3.83c", source, target, 0, 30, 1.9, heading, velocity, sign, FIELD,
            new MovementPredictor(FIELD));
        w.setAccel(accel).setDistance(target.distance(source)).setVchangeTime(vchange).setTargetEnergy(80)
            .setSourceEnergy(60).setGunHeat(0).setEnemiesAlive(1).setLastBulletFiredTime(0);
        w.setWallDistances();
        return w;
    }

    @Test
    @Tag("VISIT-1")
    @DisplayName("the visit view's eight values and weights are the main gun's first eight")
    void visitKeyIsTheGunsFirstEight() {
        Wave[] waves = {wave(0.4, 8, 1, 0, 12), wave(2.9, -3.5, -1, -2, 1), wave(4.6, 0, 1, 1, 40)};
        for (Wave w : waves) {
            double[] gun = new GunFormula(1).dataPointFromWave(w, true);
            double[] visit = new VisitFormula().dataPointFromWave(w, false);
            assertEquals(8, visit.length);
            assertArrayEquals(Arrays.copyOf(gun, 8), visit, 0.0);
        }
        assertArrayEquals(Arrays.copyOf(new GunFormula(1).weights, 8), new VisitFormula().weights, 0.0);
    }
}
