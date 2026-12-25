package hadur117.core.policy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** POW-17: the energy race's power pick. */
class EnergyRaceTest {

    private static EnergyRace race(int ourShots, int ourHits, double ourPower,
                                   int theirShots, int theirHits, double theirPower) {
        EnergyRace r = new EnergyRace();
        for (int k = 0; k < ourShots; k++) r.ours(ourPower, k < ourHits);
        for (int k = 0; k < theirShots; k++) r.theirs(theirPower, k < theirHits);
        r.converge();
        return r;
    }

    @Test
    @Tag("POW-17")
    @DisplayName("POW-17: until both sides have enough resolved shots the race does not decide")
    void notReady() {
        EnergyRace r = race(EnergyRace.MIN_SHOTS - 1, 2, 2.0, 30, 3, 2.0);
        assertTrue(Double.isNaN(r.choose(100, 100)));
        r.ours(2.0, false);
        r.converge();
        assertTrue(!Double.isNaN(r.choose(100, 100)));
    }

    @Test
    @Tag("MEND-6")
    @DisplayName("MEND-6: a lower shot count lets the race decide sooner, from the priors at zero")
    void minShotsLowered() {
        EnergyRace r = new EnergyRace();
        assertTrue(Double.isNaN(r.choose(60, 60)));
        r.minShots(0);
        double p = Double.NaN;
        for (int i = 0; i < 200 && Double.isNaN(p); i++) p = r.choose(60, 60);
        assertTrue(!Double.isNaN(p) && p < 60, "pick " + p);
        r.clear();
        assertTrue(r.ready(), "a new opponent keeps the lowered count");
    }

    @Test
    @Tag("POW-17")
    @DisplayName("POW-17: a gun that hits far more than theirs fires heavy")
    void winningGunFiresHeavy() {
        EnergyRace r = race(200, 80, 1.95, 200, 10, 1.95);
        assertTrue(r.choose(100, 100) >= 2.5);
    }

    @Test
    @Tag("POW-17")
    @DisplayName("POW-17: against an equal gun at equal energies, choosing the power is worth at least matching theirs")
    void choosingNeverLosesToMatching() {
        EnergyRace r = race(200, 25, 1.95, 200, 25, 1.95);
        for (double e : new double[] {10, 30, 60, 100}) {
            assertTrue(r.valueAt(e, e) >= -1.0, e + ": " + r.valueAt(e, e));
        }
    }

    @Test
    @Tag("POW-17")
    @DisplayName("POW-17: the pick is always one we can pay for")
    void payable() {
        EnergyRace r = race(100, 30, 2.0, 100, 10, 2.0);
        for (double e = 0.15; e < 5; e += 0.2) {
            double p = r.choose(e, 50);
            assertTrue(Double.isNaN(p) || p < e, "energy " + e + " power " + p);
        }
        assertTrue(Double.isNaN(r.choose(0.1, 50)), "nothing payable at 0.1");
    }

    @Test
    @Tag("POW-17")
    @DisplayName("POW-17: more energy than them is worth more, and the values stay within the round's stakes")
    void values() {
        EnergyRace r = race(100, 15, 2.0, 100, 12, 2.0);
        double ahead = r.valueAt(100, 20);
        double behind = r.valueAt(20, 100);
        assertTrue(ahead > 0 && behind < 0 && ahead > behind);
        for (double eu : EnergyRace.GRID) {
            for (double et : EnergyRace.GRID) {
                double v = r.valueAt(eu, et);
                assertTrue(Math.abs(v) <= EnergyRace.ROUND_SWING + 130, eu + "/" + et + " " + v);
            }
        }
    }

    @Test
    @Tag("MEND-7")
    @DisplayName("MEND-7: a larger prize raises the value of leading, and a repeated prize leaves the solve alone")
    void swingRaisesTheValueOfALead() {
        EnergyRace shipped = new EnergyRace();
        shipped.minShots(0);
        shipped.converge();
        EnergyRace rich = new EnergyRace();
        rich.minShots(0);
        rich.swing(150.0);
        rich.converge();
        assertTrue(rich.valueAt(80, 20) > shipped.valueAt(80, 20), "a lead is worth more when the round pays more");
        assertTrue(rich.valueAt(20, 80) < shipped.valueAt(20, 80), "and a deficit costs more");
        rich.swing(0.0);
        rich.swing(Double.NaN);
        assertTrue(rich.valueAt(80, 20) > shipped.valueAt(80, 20), "a prize that is not above 0 changes nothing");
    }

    @Test
    @Tag("POW-34")
    @DisplayName("POW-34: off as shipped; with one shot class the mix picks as the single mean does, and it still decides")
    void shotMixEqualsMeanOnOneClass() {
        assertTrue(!EnergyRace.SHOT_MIX);
        EnergyRace plain = race(20, 2, 1.95, 30, 3, 2.0);
        EnergyRace mix = new EnergyRace();
        mix.shotMix(true);
        for (int k = 0; k < 20; k++) mix.ours(1.95, k < 2);
        for (int k = 0; k < 30; k++) mix.theirs(2.0, k < 3);
        mix.converge();
        assertTrue(plain.choose(60, 60) == mix.choose(60, 60), "all their shots in one class: the same pick");
        EnergyRace two = new EnergyRace();
        two.shotMix(true);
        for (int k = 0; k < 20; k++) two.ours(1.95, k < 2);
        for (int k = 0; k < 30; k++) two.theirs(k % 2 == 0 ? 0.1 : 2.95, k % 5 == 0);
        two.converge();
        assertTrue(!Double.isNaN(two.choose(60, 60)));
    }
}
