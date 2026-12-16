package hadur117.core.shieldmode;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/**
 * SHIELD-53: a config line's {@code shd.close-fire=R} lets shield mode, with no shield plan and the
 * enemy inside R px, lift its hold and fire the main gun's shot. The opponent stands still straight
 * north of us and fires one power 3 bullet at tick 30; the main gun offers 1.9 at it.
 */
class ShieldCloseFireTest {

    private static final double MY_X = 400, MY_Y = 100;

    private final List<String> records = new ArrayList<>();
    private ShieldMode mode;

    private void mode(String config) {
        List<String> lines = new ArrayList<>(List.of("list.Target"));
        if (config != null) lines.add("config: " + config);
        mode = new ShieldMode(ShieldList.parse(lines), records::add, 35, ShieldDesign.parse("stay"));
    }

    /** The first shot fired from tick 31 on against an enemy {@code gap} px away: {power, 1 if an attack shot}, or null. */
    double[] firstShot(double gap) {
        double ey = MY_Y + gap;
        double x = MY_X;
        double gun = 0;
        for (long t = 1; t <= 45; t++) {
            if (t == 30) mode.onEnemyShot(30, 3.0);
            mode.onScan("list.Target 1.0", t, x, MY_Y, Math.PI / 2, 0, MY_X, ey, Math.PI, 0);
            ShieldMode.Command c = mode.tick(new ShieldMode.Situation(t, x, MY_Y, Math.PI / 2, gun, 0,
                0.1, 100, MY_X, ey, 100, 0, 1.9, true, true, 800, 600));
            if (c == null) continue;
            if (t > 30 && c.firePower > 0) return new double[] {c.firePower, c.attack ? 1 : 0};
            gun += c.gunTurn;
            x += c.ahead;
        }
        return null;
    }

    @Test
    @Tag("SHIELD-53")
    @DisplayName("SHIELD-53: a bullet from 51 px gets no shot without the line and the main gun's shot with it")
    void closeStartFiresBack() {
        mode(null);
        assertEquals(null, firstShot(51), "no plan and the hold: the gun stays silent");
        mode("shd.close-fire=100 list.Target");
        double[] shot = firstShot(51);
        assertTrue(shot != null && shot[1] == 1, "an attack shot");
        assertEquals(1.9, shot[0], 1e-9, "at the main gun's power");
    }

    @Test
    @Tag("SHIELD-53")
    @DisplayName("SHIELD-53: outside the range, or with a plan, the shield shot plays as before")
    void shieldShotsUnchanged() {
        for (double gap : new double[] {90, 300}) {
            mode(null);
            double[] plain = firstShot(gap);
            mode("shd.close-fire=100 list.Target");
            double[] withLine = firstShot(gap);
            assertTrue(plain != null && plain[1] == 0, "gap " + gap + " is shielded");
            assertEquals(plain[0], withLine[0], 1e-9, "gap " + gap);
            assertFalse(withLine[1] == 1, "gap " + gap + " still a shield shot");
        }
    }
}
