package hadur117.core.melee;

import static hadur117.core.melee.Fixtures.pt;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import hadur117.core.world.EnemyShot;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** TMODE-76: the calibrated shot profile against the learner teams. */
class TeamCalibTest {

    private static final double HALF = 0.04;

    private static MinimumRiskMovement.Wave wave(boolean calibrated) {
        EnemyShot shot = new EnemyShot("cz.libors.Ogi v1 (1)", pt(600, 100), 50, 2.0);
        return new MinimumRiskMovement.Wave(shot, 1.0, new double[] {0.3}, new double[] {1.0}, 0.0, calibrated);
    }

    @Test
    @Tag("TMODE-76")
    @DisplayName("TMODE-76: on in the shipped build; the table holds the six learner teams' member classes")
    void onInShippedBuild() {
        assertTrue(TeamModes.CALIB_ON);
        assertTrue(TeamModes.calibrated("cz.libors.Ogi v1 (1)"));
        assertEquals(6, TeamModes.CALIBRATED.size());
        for (String c : TeamModes.CALIBRATED) {
            assertTrue(TeamModes.TABLE.get(c).contains(TeamModes.Mode.DODGE), c + " plays the dodge");
        }
    }

    @Test
    @Tag("TMODE-77")
    @DisplayName("TMODE-77: the formula-gun teams carry a fitted aim, and the Nightmare droid and Impact play the dodge")
    void formulaTeamsFitted() {
        for (String c : new String[] {"ustimaw.Nightmare", "ustimaw.NigitmareDroid", "mn.nano.perceptual.Impact", "amz.TeamDeath", "lxx.ConceptA"}) {
            assertTrue(TeamModes.FITTED.containsKey(c), c + " has a fitted aim");
        }
        assertTrue(TeamModes.TABLE.get("ustimaw.NigitmareDroid").contains(TeamModes.Mode.DODGE));
        assertTrue(TeamModes.TABLE.get("mn.nano.perceptual.Impact").contains(TeamModes.Mode.DODGE));
    }

    @Test
    @Tag("TMODE-76")
    @DisplayName("TMODE-76: half the weight is spread evenly over the aims, and the shares still sum to 1")
    void floorsShares() {
        assertArrayEquals(new double[] {0.625, 0.125, 0.125, 0.125}, TeamDodge.floored(new double[] {1, 0, 0, 0}), 1e-12);
    }

    @Test
    @Tag("TMODE-76")
    @DisplayName("TMODE-76: a calibrated wave prices less on its aim, more beside it, and most of the uniform part near head-on")
    void widerKernel() {
        MinimumRiskMovement.Wave shipped = wave(false), calibrated = wave(true);
        assertTrue(calibrated.mass(0.3, HALF) < shipped.mass(0.3, HALF), "on the aim");
        assertTrue(calibrated.mass(0.3 + 2 * HALF, HALF) > shipped.mass(0.3 + 2 * HALF, HALF), "beside the aim");
        assertTrue(calibrated.mass(0.0, HALF) > calibrated.mass(-0.4, HALF), "thickest at head-on");
        assertEquals(shipped.mass(0.0, HALF), shipped.mass(-0.4, HALF), 1e-6, "the shipped uniform part is flat");
    }

    @Test
    @Tag("TMODE-76")
    @DisplayName("TMODE-76: the shorter constructor builds the shipped wave")
    void defaultIsShipped() {
        EnemyShot shot = new EnemyShot("cz.libors.Ogi v1 (1)", pt(600, 100), 50, 2.0);
        MinimumRiskMovement.Wave w = new MinimumRiskMovement.Wave(shot, 1.0, new double[] {0.3}, new double[] {1.0}, 0.0);
        assertFalse(w.calibrated);
        for (double b = -0.6; b <= 0.6; b += 0.05) assertEquals(wave(false).mass(b, HALF), w.mass(b, HALF), 0);
    }
}
