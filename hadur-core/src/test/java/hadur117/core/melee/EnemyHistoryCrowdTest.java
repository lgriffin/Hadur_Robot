package hadur117.core.melee;

import static hadur117.core.melee.Fixtures.field;
import static org.junit.jupiter.api.Assertions.assertEquals;

import hadur117.core.physics.BattleField;
import java.awt.geom.Point2D;
import java.util.Arrays;
import java.util.Collections;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** MGUN-31: the crowd attributes that join the melee gun's five. */
class EnemyHistoryCrowdTest {

    private final BattleField field = field(1000, 1000);
    private final double[] base = {0.1, 0.2, 0.3, 0.4, 0.5};

    @Test
    @Tag("MGUN-31")
    @DisplayName("MGUN-31: on a team (no crowd) the crowd attributes are all 0")
    void noCrowdIsZero() {
        double[] a = EnemyHistory.withCrowd(base, 500, 500, 0, 8, 1, field, null);
        assertEquals(15, a.length);
        for (int i = 0; i < 5; i++) assertEquals(base[i], a[i], 1e-12);
        for (int i = 5; i < 15; i++) assertEquals(0, a[i], 1e-12);
    }

    @Test
    @Tag("MGUN-31")
    @DisplayName("MGUN-31: nearest robot, walls along the motion, acceleration and the crowd's centre")
    void crowdAttributes() {
        // Heading north at (500, 500); one robot 200 px east, one 600 px south.
        double[] a = EnemyHistory.withCrowd(base, 500, 500, 0, 8, 1, field,
            Arrays.asList(new Point2D.Double(700, 500), new Point2D.Double(500, -100)));
        assertEquals(200 / 800.0, a[5], 1e-9);       // nearest distance
        assertEquals(0, a[6], 1e-9);                  // cos of 90 degrees right
        assertEquals(1, a[7], 1e-9);                  // sin of 90 degrees right
        assertEquals(1, a[8], 1e-9);                  // wall ahead 482 px, capped at 400
        assertEquals(1, a[9], 1e-9);                  // wall behind 482 px, capped
        assertEquals(0.5, a[10], 1e-9);               // acceleration 1 / 2
        assertEquals(0.25, a[11], 1e-9);              // one robot within 300 px
        assertEquals(2 / 9.0, a[12], 1e-9);           // two others
        double b = Math.atan2(100, -300);             // centre (600, 200) from (500, 500)
        assertEquals(Math.cos(b), a[13], 1e-9);
        assertEquals(Math.sin(b), a[14], 1e-9);
    }

    @Test
    @Tag("MGUN-31")
    @DisplayName("MGUN-31: driving backwards turns the motion round, and walls are measured along it")
    void backwardsMotion() {
        double[] a = EnemyHistory.withCrowd(base, 500, 100, 0, -8, 0, field, Collections.emptyList());
        assertEquals(1, a[5], 1e-9);                  // no other robot
        assertEquals(82 / 400.0, a[8], 1e-9);         // moving south: 100 - 18 px to the wall
        assertEquals(1, a[9], 1e-9);                  // behind (north): 882 px, capped
    }
}
