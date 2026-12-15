package hadur117.core.shieldmode;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** SHIELD-42: the head-on guess an enemy's bullets fit most tightly. */
class CrossAimTest {

    /** Four guesses spread a little around a base heading. */
    private static double[] guesses(double base) {
        return new double[] {base, base + 0.002, base - 0.003, base + 0.005};
    }

    @Test
    @Tag("SHIELD-42")
    @DisplayName("with nothing learned the first guess stands with no offset")
    void startsOnTheFirstGuess() {
        CrossAim aim = new CrossAim();
        assertEquals(0, aim.pick());
        assertEquals(0, aim.offset());
        assertEquals(1.25, aim.heading(guesses(1.25)));
    }

    @Test
    @Tag("SHIELD-42")
    @DisplayName("the guess whose errors land on one value is trusted, though its geometry differs shot by shot")
    void trustsTheTightestGuess() {
        CrossAim aim = new CrossAim();
        for (int i = 0; i < 6; i++) {
            double base = 0.4 + 0.1 * i;
            double[] g = {base, base + 0.001 * (i + 1), base - 0.002 * (i + 1), base + 0.0007 * (i * i + 1)};
            aim.add(g, g[2]);
        }
        assertEquals(2, aim.pick());
        assertEquals(0, aim.offset());
        assertEquals(6, aim.bunch());
    }

    @Test
    @Tag("SHIELD-42")
    @DisplayName("a guess the bullets follow at a fixed offset is trusted with that offset")
    void learnsAFixedOffset() {
        CrossAim aim = new CrossAim();
        for (int i = 0; i < 5; i++) {
            double base = 0.4 + 0.1 * i;
            double[] g = {base, base + 0.001 * (i + 1), base - 0.002 * (i + 1), base + 0.0007 * (i * i + 1)};
            aim.add(g, g[1] + 0.0031);
        }
        assertEquals(1, aim.pick());
        assertEquals(0.0031, aim.offset(), 1e-9);
        assertEquals(2.0 + 0.0031, aim.heading(new double[] {1, 2.0, 3, 4}), 1e-9);
    }

    @Test
    @Tag("SHIELD-42")
    @DisplayName("wild early bullets are outvoted once the gun turns exact, and only the last 48 bullets are kept")
    void exactBulletsOutvoteWildOnes() {
        CrossAim aim = new CrossAim();
        for (int i = 0; i < 8; i++) aim.add(guesses(1.0), 1.0 + 0.001 * (i + 1));
        assertEquals(1, aim.bunch(), "wild bullets bunch nowhere");
        for (int i = 0; i < 3; i++) aim.add(guesses(1.0 + i), 1.0 + i);
        assertEquals(0, aim.pick());
        assertEquals(0, aim.offset());
        assertEquals(3, aim.bunch());
        for (int i = 0; i < 100; i++) aim.add(guesses(2.0), 2.0);
        assertEquals(CrossAim.KEPT, aim.size());
        assertEquals(CrossAim.KEPT, aim.bunch());
    }

    @Test
    @Tag("SHIELD-42")
    @DisplayName("a bunch on zero is taken before an equal bunch at an offset")
    void zeroWinsATie() {
        CrossAim aim = new CrossAim();
        double[] g = {1.0, 5.0, 5.0, 5.0};
        aim.add(g, 1.0);
        aim.add(g, 1.0);
        aim.add(g, 1.01);
        aim.add(g, 1.01);
        assertEquals(0, aim.pick());
        assertEquals(0, aim.offset());
    }

    @Test
    @Tag("SHIELD-42")
    @DisplayName("a bunch is no wider than 4e-5 rad from end to end, and of equal bunches off zero the tighter is taken")
    void bunchWidthAndTightness() {
        CrossAim aim = new CrossAim();
        double[] g = {1.0, 5.0, 5.0, 5.0};
        aim.add(g, 1.01000);
        aim.add(g, 1.01003);
        aim.add(g, 1.01006);
        assertEquals(2, aim.bunch(), "the ends are 6e-5 apart: two of the three bunch");
        aim = new CrossAim();
        aim.add(g, 1.01000);
        aim.add(g, 1.01003);
        aim.add(g, 1.02000);
        aim.add(g, 1.02001);
        assertEquals(2, aim.bunch());
        assertEquals(0.020005, aim.offset(), 1e-9, "the later, tighter pair");
    }

    @Test
    @Tag("SHIELD-51")
    @DisplayName("a prior guess is trusted with no offset before two bullets agree, and gives way once they do")
    void priorHoldsUntilTwoBulletsAgree() {
        CrossAim aim = new CrossAim();
        aim.prior(2);
        assertEquals(2, aim.pick());
        assertEquals(1.247, aim.heading(guesses(1.25)), 1e-12);
        double[] g = {0.4, 0.401, 0.398, 0.405};
        aim.add(g, 0.4123);
        assertEquals(2, aim.pick(), "one bullet's error is not copied");
        assertEquals(0, aim.offset());
        double[] h = {0.9, 0.903, 0.8955, 0.902};
        aim.add(h, 0.903);
        aim.add(new double[] {1.1, 1.104, 1.0951, 1.107}, 1.104);
        assertEquals(1, aim.pick(), "two bullets on the second guess's error take over");
        assertEquals(0, aim.offset(), 1e-12);
    }

    @Test
    @Tag("SHIELD-51")
    @DisplayName("without a prior, one bullet's error is copied as before")
    void noPriorCopiesTheFirstError() {
        CrossAim aim = new CrossAim();
        aim.add(new double[] {0.4, 0.401, 0.398, 0.405}, 0.4123);
        assertEquals(0.0123, aim.offset(), 1e-9);
    }
}
