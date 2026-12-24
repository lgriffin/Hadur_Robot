package hadur117.core.melee;

import static hadur117.core.melee.Fixtures.*;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import hadur117.core.world.EnemyInfo;
import hadur117.core.world.EnemyTracker;
import java.awt.geom.Point2D;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** MGUN-34: wall-crossing paths in the melee gun. */
class FieldGunWallPathsTest {

    private final FieldGun gun = new FieldGun(field(1000, 1000));
    private final Point2D.Double me = pt(500, 300);

    /** A path straight ahead along the motion at {@code speed} px a tick for 90 ticks. */
    private static float[] straight(double speed) {
        float[] t = new float[90 * 3];
        for (int k = 0; k < 90; k++) {
            t[3 * k] = k + 1;
            t[3 * k + 1] = (float) (speed * (k + 1));
            t[3 * k + 2] = 0;
        }
        return t;
    }

    @Test
    @Tag("MGUN-34")
    @DisplayName("a path driven into the wall before the bullet meets it is marked as leaving the field, and clamped")
    void pathIntoWallLeavesField() {
        EnemyInfo e = scan(new EnemyTracker(), "a", 500, 940, 100, 0, 8, 10);
        Point2D.Double p = gun.playForward(me, e, straight(8), 2.0, 10);
        assertTrue(gun.leftField());
        assertEquals(1000 - 18, p.y, 1e-9);
    }

    @Test
    @Tag("MGUN-34")
    @DisplayName("a path along the wall stays inside the field")
    void pathAlongWallStaysInside() {
        EnemyInfo e = scan(new EnemyTracker(), "a", 300, 940, 100, Math.PI / 2, 8, 10);
        gun.playForward(me, e, straight(8), 2.0, 10);
        assertFalse(gun.leftField());
    }

    @Test
    @Tag("MGUN-34")
    @DisplayName("on on master since pc-melee-fast")
    void onOnMaster() {
        assertTrue(FieldGun.WALL_PATHS);
    }
}
