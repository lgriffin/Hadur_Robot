package hadur117.core.move;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.awt.geom.Point2D;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class HardPinTest {

    private static final Point2D.Double ENEMY = new Point2D.Double(400, 300);

    private static Point2D.Double at(double distance) {
        return new Point2D.Double(400 + distance, 300);
    }

    @Test
    @Tag("MOVE-79")
    @DisplayName("a hard pin scales danger by 2.5 per 40 px of change in error to the pin")
    void factorFollowsErrorToPin() {
        assertEquals(1.0, SurfMover.hardPinFactor(at(500), at(500), ENEMY, 500), 1e-9, "holding the pin");
        assertEquals(1 / 2.5, SurfMover.hardPinFactor(at(420), at(460), ENEMY, 500), 1e-9, "40 px toward the pin");
        assertEquals(2.5, SurfMover.hardPinFactor(at(460), at(420), ENEMY, 500), 1e-9, "40 px away from the pin");
        assertEquals(1 / 2.5, SurfMover.hardPinFactor(at(580), at(540), ENEMY, 500), 1e-9, "closing in from too far");
        assertEquals(1.0, SurfMover.hardPinFactor(at(480), at(520), ENEMY, 500), 1e-9, "crossing the pin, same error");
    }

    @Test
    @Tag("MOVE-79")
    @DisplayName("unlike the distancing factor, a hard pin rewards closing in when too far out")
    void differsFromDistancing() {
        SurfMover mover = new SurfMover(null, null);
        assertTrue(mover.distancingDanger(at(600), at(560), ENEMY) > 1, "the soft factor punishes closing in");
        assertTrue(SurfMover.hardPinFactor(at(600), at(560), ENEMY, 450) < 1, "the hard pin rewards it");
    }

    @Test
    @Tag("MOVE-79")
    @DisplayName("the shot-dodge planner's orbit points steer with the hard gain when asked")
    void plannerHardGain() {
        double soft = ShotDodgePlanner.attackAngle(400, 500);
        double hard = ShotDodgePlanner.attackAngle(400, 500, SurfMover.HARD_PIN_GAIN);
        assertEquals(-0.12, soft, 1e-9);
        assertEquals(-0.6, hard, 1e-9);
    }

    @Test
    @Tag("MOVE-79")
    @DisplayName("the surf's and orbit's attack angles use the hard gain only while the pin is hard, planner or not")
    void moverGains() {
        hadur117.core.physics.BattleField field = new hadur117.core.physics.BattleField(800, 600);
        SurfMover mover = new SurfMover(field, new hadur117.core.physics.MovementPredictor(field));
        mover.setDesiredDistance(500);
        assertEquals(-0.12, mover.surfAttackAngle(400), 1e-9);
        assertEquals(-0.33, mover.orbitAttackAngle(400), 1e-9);
        mover.setHardPin(true);
        assertEquals(-0.6, mover.surfAttackAngle(400), 1e-9);
        assertEquals(-0.6, mover.orbitAttackAngle(400), 1e-9);
        mover.setDodgePlanner(true);
        mover.setHardPin(false);
        assertEquals(-0.12, mover.surfAttackAngle(400), 1e-9);
        mover.setDodgePlanner(false);
        mover.setHardPin(true);
        assertEquals(-0.6, mover.orbitAttackAngle(400), 1e-9);
    }
}
