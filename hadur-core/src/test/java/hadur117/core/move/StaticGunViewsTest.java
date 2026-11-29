package hadur117.core.move;

import static org.junit.jupiter.api.Assertions.assertEquals;

import hadur117.core.physics.BattleField;
import hadur117.core.physics.MovementPredictor;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** MOVE-86: the fixed-gun view weights. */
class StaticGunViewsTest {

    private static final BattleField FIELD = new BattleField(800, 600);

    @Test
    @Tag("MOVE-86")
    @DisplayName("against a fixed lead gun the stable views lead the danger, and off restores every default weight")
    void staticGunWeights() {
        MoveController m = new MoveController(FIELD, new MovementPredictor(FIELD));
        assertEquals(3.0, m.viewWeight("simple"));
        assertEquals(40.0, m.viewWeight("normal"));
        assertEquals(100.0, m.viewWeight("recent1"));
        double flat = m.viewWeight("lightFlattener");

        m.setStaticGun(true);
        assertEquals(MoveController.STATIC_SIMPLE_WEIGHT, m.viewWeight("simple"));
        assertEquals(MoveController.STATIC_NORMAL_WEIGHT, m.viewWeight("normal"));
        for (int i = 1; i <= 6; i++) assertEquals(MoveController.STATIC_RECENT_WEIGHT, m.viewWeight("recent" + i));
        assertEquals(flat, m.viewWeight("lightFlattener"), "the visit views keep their weight");

        m.setStaticGun(false);
        assertEquals(3.0, m.viewWeight("simple"));
        assertEquals(40.0, m.viewWeight("normal"));
        assertEquals(100.0, m.viewWeight("recent6"));
        assertEquals(Double.NaN, m.viewWeight("no such view"));
    }
}
