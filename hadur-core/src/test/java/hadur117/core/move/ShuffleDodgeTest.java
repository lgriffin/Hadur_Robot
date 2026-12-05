package hadur117.core.move;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import hadur117.core.model.BotOrders;
import hadur117.core.model.RobotState;
import hadur117.core.model.Wave;
import hadur117.core.physics.BattleField;
import hadur117.core.physics.MovementPredictor;
import java.awt.geom.Point2D;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** MOVE-97's shuffle dodge on an 800 x 600 field. */
class ShuffleDodgeTest {

    static final BattleField FIELD = new BattleField(800, 600);
    static final MovementPredictor PREDICTOR = new MovementPredictor(FIELD);
    static final Point2D.Double ENEMY = new Point2D.Double(400, 520);
    static final Point2D.Double ME = new Point2D.Double(400, 100);

    private static RobotState state(Point2D.Double at) {
        return RobotState.newBuilder().setLocation(at).setHeading(0).setVelocity(0).setTime(100).build();
    }

    @Test
    @Tag("MOVE-97")
    @DisplayName("with no shot in the air the body stands")
    void standsWithNoShot() {
        ShuffleDodge s = new ShuffleDodge(FIELD);
        BotOrders.Builder b = BotOrders.builder();
        s.move(b, state(ME), ENEMY, List.of(), 100);
        BotOrders o = b.build();
        assertEquals(0, o.ahead(), 0.0);
    }

    @Test
    @Tag("MOVE-97")
    @DisplayName("a shot aimed head-on at a standing body makes it move out of the line")
    void sidestepsAHeadOnShot() {
        ShuffleDodge s = new ShuffleDodge(FIELD);
        Wave w = new Wave("a.B 1.0", ENEMY, ME, 0, 100, 3.0, 0, 0, 1, FIELD, PREDICTOR);
        BotOrders.Builder b = BotOrders.builder();
        s.move(b, state(ME), ENEMY, List.of(w), 100);
        BotOrders o = b.build();
        assertNotEquals(0, o.ahead(), "it drives");
        assertTrue(Math.abs(o.bodyTurn()) > Math.toRadians(30), "and turns to leave the line: " + o.bodyTurn());
    }

    @Test
    @Tag("MOVE-97")
    @DisplayName("the same round replays tick for tick: the choice is deterministic")
    void deterministic() {
        ShuffleDodge a = new ShuffleDodge(FIELD);
        ShuffleDodge b = new ShuffleDodge(FIELD);
        for (int t = 0; t < 80; t++) {
            BotOrders.Builder x = BotOrders.builder();
            BotOrders.Builder y = BotOrders.builder();
            a.move(x, state(ME), ENEMY, List.of(), 100 + t);
            b.move(y, state(ME), ENEMY, List.of(), 100 + t);
            assertEquals(x.build(), y.build());
        }
    }
}
