package hadur117.core.physics;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.awt.geom.Point2D;
import org.junit.jupiter.api.Test;

/** MOVE-108: the in-field escape share. */
class EscapeRangeTest {

    @Test
    void openFieldKeepsTheWholeRange() {
        double share = EscapeRange.share(2000, 2000, new Point2D.Double(1000, 1400), new Point2D.Double(1000, 1000), 14);
        assertEquals(1.0, share, 0.06);
    }

    @Test
    void aWallBesideUsCutsTheRange() {
        double open = EscapeRange.share(800, 600, new Point2D.Double(400, 550), new Point2D.Double(400, 300), 14);
        double wall = EscapeRange.share(800, 600, new Point2D.Double(400, 550), new Point2D.Double(25, 60), 14);
        assertTrue(wall < open - 0.1, "wall " + wall + " open " + open);
        assertTrue(wall >= 0.15);
    }
}
