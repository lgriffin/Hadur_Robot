package hadur117.core.move;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** MOVE-98: the drift away from a close enemy. */
class RetreatDriveTest {

    @Test
    @Tag("MOVE-98")
    @DisplayName("sideways drive gains a component away from the enemy, and keeps the 8 px cap")
    void sidewaysDriveDriftsAway() {
        // we at (400, 300) facing east (heading pi/2) drive east at 8; the enemy sits at (400, 200), south of us
        double[] d = RetreatDrive.blend(400, 300, Math.PI / 2, 400, 200, 0, 100, 8, 2, 800, 600);
        assertNotNull(d);
        // away is north (heading 0): the blended heading is between east and north, so a left turn
        assertTrue(d[0] < 0 && d[0] > -Math.PI / 2, "turns toward away: " + d[0]);
        assertEquals(100.0, d[1], 1e-9);
        assertEquals(8.0, d[2], 1e-9);
    }

    @Test
    @Tag("MOVE-98")
    @DisplayName("no drift with a wall 60 px behind, a stop stands, and the drive backwards is kept")
    void guards() {
        assertNull(RetreatDrive.blend(400, 580, Math.PI / 2, 400, 480, 0, 100, 8, 2, 800, 600), "away is the north wall");
        assertNull(RetreatDrive.blend(400, 300, Math.PI / 2, 400, 200, 0, 100, 0, 2, 800, 600), "the surf stopped");
        double[] back = RetreatDrive.blend(400, 300, Math.PI / 2, 400, 200, Math.PI, -100, 8, 2, 800, 600);
        assertNotNull(back);
        assertTrue(back[1] != 0);
    }
}
