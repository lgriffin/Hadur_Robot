package hadur117.core.gun;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import hadur117.core.model.SeedWeight;
import hadur117.core.model.Wave;
import hadur117.core.physics.Angles;
import hadur117.core.physics.DiaUtils;
import java.util.function.DoubleUnaryOperator;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** GUN-7: the angle is chosen by the damage of a hit plus the damage the bullet's shadows avoid. */
class ShadowAimTest {

    static final double HALF = 0.04;
    static final double BAND = 2 * HALF;

    /** A shadow term made of a function of the angle; its ceiling is {@code max}. */
    static ShadowValue shadow(boolean active, double max, DoubleUnaryOperator avoided) {
        return new ShadowValue() {
            @Override public boolean active() { return active; }
            @Override public double ceiling(double power) { return max; }
            @Override public double avoided(double angle, double power) { return avoided.applyAsDouble(angle); }
        };
    }

    @Test
    @Tag("GUN-7")
    @DisplayName("with nothing to shadow the gun's own angle is fired, exactly")
    void inactiveShadowKeepsTheGunsAngle() {
        ShadowAim.Mass mass = ShadowAim.Mass.around(1.0, BAND);
        assertEquals(1.0, ShadowAim.choose(1.0, mass, HALF, 1.95, null), 0.0);
        assertEquals(1.0, ShadowAim.choose(1.0, mass, HALF, 1.95, shadow(false, 5, a -> 5)), 0.0);
    }

    @Test
    @Tag("GUN-7")
    @DisplayName("a shadow worth nothing keeps the gun's angle, which wins every tie")
    void tiesKeepTheGunsAngle() {
        // Hit values equal at every candidate (a flat mass) and no shadow anywhere.
        double[] angles = {1.0, 1.01, 0.99, 1.02};
        double[] hits = {0.1, 0.1, 0.1, 0.1};
        assertEquals(0, ShadowAim.pick(angles, hits, 4, 1.95, shadow(true, 1, a -> 0)));
        assertEquals(0, ShadowAim.pick(angles, hits, 4, 1.95, shadow(true, 1, a -> 0.3)),
            "equal shadow value at every candidate is a tie too");
    }

    @Test
    @Tag("GUN-7")
    @DisplayName("when hit values tie, the candidate that shadows more of a dangerous interval wins")
    void theBiggerShadowWinsAtEqualHitValue() {
        double[] angles = {1.0, 1.01, 0.99};
        double[] hits = {0.1, 0.1, 0.1};
        // The third candidate shadows most of the interval, the second some.
        ShadowValue s = shadow(true, 2, a -> a < 0.995 ? 1.5 : a > 1.005 ? 0.6 : 0.1);
        assertEquals(2, ShadowAim.pick(angles, hits, 3, 1.95, s));
    }

    @Test
    @Tag("GUN-7")
    @DisplayName("a shadow does not buy a worse shot than it is worth")
    void aBigHitLossIsNotBoughtBackBySmallShadows() {
        double[] angles = {1.0, 1.02};
        double[] hits = {0.20, 0.02};
        // Hit values 0.2 * 7.8 = 1.56 against 0.02 * 7.8 = 0.156; the shadow is worth 0.5 only.
        assertEquals(0, ShadowAim.pick(angles, hits, 2, 1.95, shadow(true, 0.5, a -> a > 1.01 ? 0.5 : 0)));
        // Worth 2, it is.
        assertEquals(1, ShadowAim.pick(angles, hits, 2, 1.95, shadow(true, 2, a -> a > 1.01 ? 2 : 0)));
    }

    @Test
    @Tag("GUN-7")
    @DisplayName("hit value is the probability mass times the damage of the power")
    void hitValueIsMassTimesDamage() {
        // Candidate 1's mass is half of candidate 0's, and the shadow term favours 1 by exactly
        // half of 0's hit value: a tie, which the gun's angle wins; a hair more and 1 wins.
        double[] angles = {1.0, 1.02};
        double[] hits = {0.2, 0.1};
        double damage = 4 * 1.95 + 2 * 0.95;
        double gap = 0.1 * damage;
        assertEquals(0, ShadowAim.pick(angles, hits, 2, 1.95, shadow(true, 9, a -> a > 1.01 ? gap : 0)));
        assertEquals(1, ShadowAim.pick(angles, hits, 2, 1.95, shadow(true, 9, a -> a > 1.01 ? gap + 1e-6 : 0)));
    }

    @Test
    @Tag("GUN-7")
    @DisplayName("candidates are the gun's angle, four offsets inside the bot's width and kernel samples nearby")
    void candidatesAreBounded() {
        // Neighbours spread over two bot widths: 40 samples. The shadow likes a far angle, which is
        // no candidate, so the gun's angle stays; and it likes everything the offsets reach.
        double[] pool = new double[40];
        double[] weights = new double[40];
        for (int i = 0; i < 40; i++) {
            pool[i] = 1.0 + (i - 20) * 0.01;
            weights[i] = 1;
        }
        ShadowAim.Mass mass = ShadowAim.Mass.kernel(pool, weights, BAND);
        int[] calls = {0};
        ShadowValue count = shadow(true, 100, a -> {
            calls[0]++;
            return 0;
        });
        ShadowAim.choose(1.0, mass, HALF, 1.95, count);
        assertTrue(calls[0] <= 1 + ShadowAim.OFFSETS.length + ShadowAim.MAX_SAMPLES, "calls " + calls[0]);
        double chosen = ShadowAim.choose(1.0, mass, HALF, 1.95, shadow(true, 100, a -> a > 1.3 ? 50 : 0));
        assertEquals(1.0, chosen, 0.0);
    }

    @Test
    @Tag("GUN-7")
    @DisplayName("an offset candidate shifts the aim by less than a bot width, keeping a hit")
    void offsetStaysWithinTheBotsWidth() {
        ShadowAim.Mass mass = ShadowAim.Mass.around(1.0, BAND);
        double chosen = ShadowAim.choose(1.0, mass, HALF, 1.95, shadow(true, 100, a -> a > 1.0 ? 50 : 0));
        assertTrue(chosen > 1.0 && chosen <= 1.0 + 0.9 * HALF + 1e-12, "chosen " + chosen);
    }

    @Test
    @Tag("GUN-7")
    @DisplayName("the mass is a probability: at most 1, at its peak over the points, nothing without weight")
    void massIsAProbability() {
        ShadowAim.Mass one = ShadowAim.Mass.around(2.0, BAND);
        assertEquals(ShadowAim.FALLBACK_PEAK, one.at(2.0), 1e-12);
        assertTrue(one.at(2.0 + BAND) < one.at(2.0));
        assertEquals(one.at(2.0 + 0.3), one.at(2.0 - 0.3), 1e-12);
        ShadowAim.Mass none = ShadowAim.Mass.kernel(new double[] {1.0}, new double[] {0.0}, BAND);
        assertEquals(0.0, none.at(1.0), 0.0);
        ShadowAim.Mass dense = ShadowAim.Mass.kernel(new double[] {1.0, 1.0}, new double[] {1, 1}, BAND);
        assertEquals(ShadowAim.KERNEL_SCALE, dense.at(1.0), 1e-12);
    }

    // The controller, with a seeded main gun.

    private static GunController seeded() {
        GunController g = new GunController(GunOpeningTest.FIELD, 1);
        Wave w = GunOpeningTest.wave();
        for (int i = 0; i < 100; i++) {
            g.seed(w.botName, GunOpeningTest.sample(w, 0.5, 0, 0), new SeedWeight(0.5));
        }
        return g;
    }

    @Test
    @Tag("GUN-7")
    @DisplayName("with no enemy wave to shadow the gun aims exactly as before D4")
    void noWavesIsD3sAim() {
        GunController g = seeded();
        Wave w = GunOpeningTest.wave();
        double plain = g.aim(w, GunOpeningTest.ME, 30);
        assertEquals(plain, g.aim(w, GunOpeningTest.ME, 30, null), 0.0);
        assertEquals(plain, g.aim(w, GunOpeningTest.ME, 30, shadow(false, 9, a -> 9)), 0.0);
    }

    @Test
    @Tag("GUN-7")
    @DisplayName("with a shadow term the gun's choice moves only within about a bot width of its own aim")
    void controllerAimStaysNearTheGun() {
        GunController g = seeded();
        Wave w = GunOpeningTest.wave();
        double plain = g.aim(w, GunOpeningTest.ME, 30);
        double half = DiaUtils.botWidthAimAngle(GunOpeningTest.ME.distance(w.targetLocation));
        // The shadow prizes angles clockwise of the gun's: the aim moves that way, inside two half-widths.
        double shifted = g.aim(w, GunOpeningTest.ME, 30,
            shadow(true, 100, a -> Angles.normalRelativeAngle(a - plain) > 0 ? 50 : 0));
        double d = Angles.normalRelativeAngle(shifted - plain);
        assertTrue(d > 0 && d <= ShadowAim.SAMPLE_REACH * half + 1e-9, "shift " + d + " half-width " + half);
        // A shadow worth nothing leaves it where it was.
        assertEquals(plain, g.aim(w, GunOpeningTest.ME, 30, shadow(true, 0, a -> 0)), 0.0);
    }

    @Test
    @Tag("GUN-7")
    @DisplayName("the shadow term can be switched off by a constant, and ships on")
    void shippedOn() {
        assertTrue(GunController.SHADOW_AIM);
    }

    /** A shadow term that also offers covering angles. */
    static ShadowValue covering(double max, DoubleUnaryOperator avoided, double... cover) {
        return new ShadowValue() {
            @Override public boolean active() { return true; }
            @Override public double ceiling(double power) { return max; }
            @Override public double avoided(double angle, double power) { return avoided.applyAsDouble(angle); }
            @Override public double[] coverAngles(double power) { return cover; }
        };
    }

    @Test
    @Tag("GUN-37")
    @DisplayName("gun.cover-pmax offers covering angles only up to that bullet power")
    void coverStopsAtTheMaxPower() {
        ShadowAim.Mass mass = ShadowAim.Mass.around(1.0, BAND);
        double coverAt = 1.5;
        DoubleUnaryOperator saved = a -> Math.abs(a - coverAt) < 1e-6 ? 2.0 : 0.0;
        ShadowValue capped = new ShadowValue() {
            @Override public boolean active() { return true; }
            @Override public double ceiling(double power) { return 2; }
            @Override public double avoided(double angle, double power) { return saved.applyAsDouble(angle); }
            @Override public double[] coverAngles(double power) { return new double[] {coverAt}; }
            @Override public double coverMaxPower() { return 0.7; }
        };
        assertEquals(coverAt, ShadowAim.choose(1.0, mass, HALF, 0.5, capped), 1e-12, "a tiny shot is covered");
        assertEquals(1.0, ShadowAim.choose(1.0, mass, HALF, 1.95, capped), 0.0, "a full-power shot is not");
    }

    @Test
    @Tag("GUN-38")
    @DisplayName("the value of a shot is its hit chance times its damage plus what its bullet saves")
    void valueIsHitPlusSaved() {
        ShadowAim.Mass mass = ShadowAim.Mass.around(1.0, BAND);
        ShadowValue sv = shadow(true, 2, a -> 0.5);
        double heavy = ShadowAim.value(1.0, mass, 1.95, sv);
        double light = ShadowAim.value(1.0, mass, 0.1, sv);
        assertEquals(mass.at(1.0) * hadur117.core.physics.Rules.getBulletDamage(1.95) + 0.5, heavy, 1e-12);
        assertEquals(mass.at(1.0) * hadur117.core.physics.Rules.getBulletDamage(0.1) + 0.5, light, 1e-12);
    }

    @Test
    @Tag("GUN-38")
    @DisplayName("a swap needs the knob, shadows, an aim and a planned power above the floor and the light power")
    void swapGates() {
        assertTrue(ShadowAim.swapAllowed(0.1, 1.95, 1.0, true, true));
        assertFalse(ShadowAim.swapAllowed(0, 1.95, 1.0, true, true), "knob off");
        assertFalse(ShadowAim.swapAllowed(0.1, 1.95, 1.0, false, true), "no shadows");
        assertFalse(ShadowAim.swapAllowed(0.1, 1.95, 1.0, true, false), "no aim");
        assertFalse(ShadowAim.swapAllowed(0.1, 0.5, 1.0, true, true), "below the floor");
        assertFalse(ShadowAim.swapAllowed(0.1, 0.1, 0.1, true, true), "already light");
    }

    @Test
    @Tag("GUN-38")
    @DisplayName("the light shot wins only above margin times the planned value and above zero")
    void swapWinsOnMargin() {
        assertTrue(ShadowAim.swapWins(3, 2, 1));
        assertFalse(ShadowAim.swapWins(3, 2, 2));
        assertFalse(ShadowAim.swapWins(2, 2, 1), "a tie keeps the planned shot");
        assertFalse(ShadowAim.swapWins(0, -1, 1), "a worthless light shot is not fired");
    }

    @Test
    @Tag("GUN-37")
    @DisplayName("a covering angle far from the gun's mass is fired when what it saves beats the hit it gives up")
    void coverAngleIsACandidate() {
        ShadowAim.Mass mass = ShadowAim.Mass.around(1.0, BAND);
        double coverAt = 1.5;
        DoubleUnaryOperator saved = a -> Math.abs(a - coverAt) < 1e-6 ? 2.0 : 0.0;
        // Without the offer nothing reaches 1.5: the gun's own angle is kept.
        assertEquals(1.0, ShadowAim.choose(1.0, mass, HALF, 1.95, shadow(true, 2, saved)), 0.0);
        assertEquals(coverAt, ShadowAim.choose(1.0, mass, HALF, 1.95, covering(2, saved, coverAt)), 1e-12);
    }

    @Test
    @Tag("GUN-37")
    @DisplayName("a covering angle that saves less than the hit it gives up is not fired")
    void worthlessCoverKeepsTheGunsAngle() {
        ShadowAim.Mass mass = ShadowAim.Mass.around(1.0, BAND);
        // The gun's angle is worth 0.15 * damage(1.95); the cover saves less than that.
        double hitValue = ShadowAim.FALLBACK_PEAK * hadur117.core.physics.Rules.getBulletDamage(1.95);
        DoubleUnaryOperator saved = a -> Math.abs(a - 1.5) < 1e-6 ? hitValue * 0.5 : 0.0;
        assertEquals(1.0, ShadowAim.choose(1.0, mass, HALF, 1.95, covering(2, saved, 1.5)), 0.0);
        assertEquals(1.0, ShadowAim.choose(1.0, mass, HALF, 1.95, covering(2, a -> 0, 1.5, Double.NaN)), 0.0);
    }

    @Test
    @Tag("GUN-55")
    @DisplayName("a hit value falls by the chance an enemy bullet stops ours first, so a clear neighbour is fired")
    void reachPriceMovesTheAimOffAStoppedLine() {
        ShadowAim.Mass mass = ShadowAim.Mass.around(1.0, BAND);
        double stopped = 1.0;
        ShadowValue off = reachTerm(0.0, stopped);
        ShadowValue on = reachTerm(1.0, stopped);
        // Off, the gun's own angle stands whatever the chance of being stopped.
        assertEquals(1.0, ShadowAim.choose(1.0, mass, HALF, 1.95, off), 0.0);
        // On, the gun's angle is worth 20% of its hit and a clear neighbour keeps nearly all of its own.
        double picked = ShadowAim.choose(1.0, mass, HALF, 1.95, on);
        assertTrue(Math.abs(picked - stopped) > 1e-6 && Math.abs(picked - 1.0) < 2 * HALF, "a neighbour: " + picked);
        assertEquals(0.2, ShadowAim.reached(1.0, stopped, 1.95, 1.0, on), 1e-12);
        assertEquals(1.0, ShadowAim.reached(1.0, 2.0, 1.95, 1.0, on), 1e-12);
        assertEquals(0.0, ShadowAim.reached(0.0, stopped, 1.95, 1.0, on), 0.0);
    }

    /** A shadow term with a reach weight; the bullet along {@code stopped} is stopped with chance 0.8, any other never. */
    static ShadowValue reachTerm(double weight, double stopped) {
        return new ShadowValue() {
            @Override public boolean active() { return true; }
            @Override public double ceiling(double power) { return 0; }
            @Override public double avoided(double angle, double power) { return 0; }
            @Override public double reachWeight() { return weight; }
            @Override public double stopChance(double angle, double power) {
                return Math.abs(angle - stopped) < 1e-9 ? 0.8 : 0.0;
            }
        };
    }

    /** A covering shadow term with a weight and a kept hit share. */
    static ShadowValue traded(double weight, double keep, DoubleUnaryOperator avoided, double... cover) {
        return new ShadowValue() {
            @Override public boolean active() { return true; }
            @Override public double ceiling(double power) { return 10; }
            @Override public double avoided(double angle, double power) { return avoided.applyAsDouble(angle); }
            @Override public double[] coverAngles(double power) { return cover; }
            @Override public double coverWeight() { return weight; }
            @Override public double coverKeep() { return keep; }
        };
    }

    @Test
    @Tag("GUN-37")
    @DisplayName("the cover weight scales what a covering angle saves, and the kept share bars angles off the gun's mass")
    void coverWeightAndKeep() {
        ShadowAim.Mass mass = ShadowAim.Mass.around(1.0, BAND);
        double hitValue = ShadowAim.FALLBACK_PEAK * hadur117.core.physics.Rules.getBulletDamage(1.95);
        // Far from the mass, saving 1.5 hit values: fired in full, not at a weight of a half.
        DoubleUnaryOperator far = a -> Math.abs(a - 1.5) < 1e-6 ? hitValue * 1.5 : 0.0;
        assertEquals(1.5, ShadowAim.choose(1.0, mass, HALF, 1.95, traded(1.0, 0, far, 1.5)), 1e-12);
        assertEquals(1.0, ShadowAim.choose(1.0, mass, HALF, 1.95, traded(0.5, 0, far, 1.5)), 0.0);
        // A kept share of a half bars it however much it saves, and lets a near angle through.
        DoubleUnaryOperator big = a -> Math.abs(a - 1.0) > 1e-6 ? 5.0 : 0.0;
        double near = 1.0 + 0.3 * BAND;
        DoubleUnaryOperator onlyCover = a -> Math.abs(a - 1.5) < 1e-6 || Math.abs(a - near) < 1e-9 ? 5.0 : 0.0;
        assertEquals(1.0, ShadowAim.choose(1.0, mass, HALF, 1.95, traded(1.0, 0.5, onlyCover, 1.5)), 0.0);
        assertEquals(near, ShadowAim.choose(1.0, mass, HALF, 1.95, traded(1.0, 0.5, onlyCover, 1.5, near)), 1e-12);
        assertTrue(big.applyAsDouble(2.0) > 0);
    }

    @Test
    @Tag("GUN-37")
    @DisplayName("a covering angle that cannot beat the best so far is not scored")
    void hopelessCoverIsSkipped() {
        ShadowAim.Mass mass = ShadowAim.Mass.around(1.0, BAND);
        int[] calls = {0};
        ShadowValue s = new ShadowValue() {
            @Override public boolean active() { return true; }
            @Override public double ceiling(double power) { return 1e-6; }
            @Override public double avoided(double angle, double power) {
                if (Math.abs(angle - 1.5) < 1e-6) calls[0]++;
                return 0;
            }
            @Override public double[] coverAngles(double power) { return new double[] {1.5}; }
        };
        assertEquals(1.0, ShadowAim.choose(1.0, mass, HALF, 1.95, s), 0.0);
        assertEquals(0, calls[0], "its geometry is never asked for");
    }
}
