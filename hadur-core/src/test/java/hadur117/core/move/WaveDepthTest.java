package hadur117.core.move;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import hadur117.core.model.RobotState;
import hadur117.core.model.RobotStateLog;
import hadur117.core.shieldmode.Knob;
import java.awt.geom.Point2D;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** MOVE-104: the wave-depth knob and the third wave's price. */
class WaveDepthTest {
    private static final Point2D.Double ME = new Point2D.Double(400, 100);

    private static double total(int waves) {
        MoveController moves = PlanPublishTest.moveController();
        SurfMover surf = new SurfMover(PlanPublishTest.FIELD, PlanPublishTest.PREDICTOR);
        moves.addWave(PlanPublishTest.firingWave(new Point2D.Double(400, 520), ME));
        moves.addWave(PlanPublishTest.firingWave(new Point2D.Double(300, 560), ME));
        moves.addWave(PlanPublishTest.firingWave(new Point2D.Double(500, 580), ME));
        RobotState now = PlanPublishTest.at(ME, 40);
        return surf.checkDanger(now, moves, now, SurfMover.SurfOption.CLOCKWISE, true, 0, waves,
            Double.POSITIVE_INFINITY, new RobotStateLog());
    }

    @Test
    @Tag("MOVE-104")
    @DisplayName("mov.wave-depth takes the whole numbers 2 and 3 only")
    void knobRange() {
        assertTrue(Knob.MOV_WAVE_DEPTH.accepts(3));
        assertTrue(Knob.MOV_WAVE_DEPTH.accepts(2));
        assertFalse(Knob.MOV_WAVE_DEPTH.accepts(4));
        assertFalse(Knob.MOV_WAVE_DEPTH.accepts(2.5));
        assertEquals(Knob.MOV_WAVE_DEPTH, Knob.of("mov.wave-depth"));
    }

    @Test
    @Tag("MOVE-104")
    @DisplayName("a third wave adds its danger to an option's total and never lowers it")
    void thirdWaveAddsDanger() {
        double two = total(2);
        double three = total(3);
        assertTrue(two > 0);
        assertTrue(three >= two, "three " + three + " two " + two);
    }
}
