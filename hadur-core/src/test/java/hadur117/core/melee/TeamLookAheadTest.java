package hadur117.core.melee;

import static hadur117.core.melee.Fixtures.pt;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import hadur117.core.world.EnemyShot;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** TMODE-79: the team dodge's look-ahead; a wave that arrives after the usual 30 ticks is priced inside 60. */
class TeamLookAheadTest {

    /** A drive that stands at ({@code x}, {@code y}) for {@code ticks} ticks. */
    private static double[][] hold(double x, double y, int ticks) {
        double[][] path = new double[ticks][];
        for (int t = 0; t < ticks; t++) path[t] = new double[] {x, y};
        return path;
    }

    @Test
    @Tag("TMODE-79")
    @DisplayName("TMODE-79: a wave 45 ticks away costs nothing over 30 ticks and its aimed share over 60; a spot off its line stays cheap")
    void laterWaveIsPriced() {
        // Fired north from (600, 100) on tick 0 at power 3 (11 px a tick): it reaches y = 600 near tick 45.
        EnemyShot shot = new EnemyShot("e", pt(600, 100), 0, 3.0);
        VirtualBullet head = new VirtualBullet(shot, VirtualBullet.Aim.HEAD_ON, 0.0);
        List<MinimumRiskMovement.Wave> waves = MinimumRiskMovement.Wave.of(List.of(head));
        double[][] inLine = hold(600, 600, MinimumRiskMovement.TEAM_WAVE_TICKS);
        double[][] aside = hold(800, 600, MinimumRiskMovement.TEAM_WAVE_TICKS);
        assertEquals(0.0, MinimumRiskMovement.waveDamage(inLine, 0, waves, MinimumRiskMovement.WAVE_TICKS), 0.0);
        assertEquals(0.0, MinimumRiskMovement.waveDamage(inLine, 0, waves), 0.0, "the three-argument form keeps the 30 ticks");
        double far = MinimumRiskMovement.waveDamage(inLine, 0, waves, MinimumRiskMovement.TEAM_WAVE_TICKS);
        double off = MinimumRiskMovement.waveDamage(aside, 0, waves, MinimumRiskMovement.TEAM_WAVE_TICKS);
        assertTrue(far > 0, "in line " + far);
        // The straight-line form (a drive without momentum) takes the same look-ahead.
        assertEquals(0.0, MinimumRiskMovement.waveDamage(pt(600, 600), pt(600, 600), 0, waves), 0.0);
        assertTrue(MinimumRiskMovement.waveDamage(pt(600, 600), pt(600, 600), 0, waves, MinimumRiskMovement.TEAM_WAVE_TICKS) > 0);
        assertTrue(off < 0.2 * far, "aside " + off + " v in line " + far);
    }

    @Test
    @Tag("TMODE-79")
    @DisplayName("TMODE-79: the switch is off in the shipped build and the look-ahead is twice the usual")
    void offByDefault() {
        assertFalse(TeamModes.LOOK_AHEAD);
        assertEquals(60, MinimumRiskMovement.TEAM_WAVE_TICKS);
        assertEquals(30, MinimumRiskMovement.WAVE_TICKS);
    }
}
