package hadur117.core.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import hadur117.core.memory.Estimate;
import hadur117.core.memory.Tiers;
import hadur117.core.physics.Rules;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;

/** POW-1, POW-2, POW-3, POW-4, POW-5, END-3 and their guards. */
class PowerPolicyTest {

    static final Estimate NONE = Estimate.NONE;
    /** A distance and gun power that play no part in the tests that don't care about them. */
    static final double ANY_DISTANCE = 200;
    static final double ANY_GUN_POWER = 1.0;

    @Test
    @Tag("POW-1")
    @DisplayName("POW-1: a T0 gun with more than 12 energy gets power 3.0, whatever the gun chose")
    void t0GetsFullPower() {
        PowerPolicy.Reason r = PowerPolicy.reason(Tiers.Gun.T0, 12.5, 80,
            ANY_DISTANCE, ANY_GUN_POWER, NONE, NONE);
        assertEquals(PowerPolicy.Reason.POW_1, r);
        assertEquals(3.0, PowerPolicy.power(r, 1.95, 12.5));
        assertEquals(3.0, PowerPolicy.power(r, 0.3, 90), "even where the gun powered down");
    }

    @ParameterizedTest
    @EnumSource(value = Tiers.Gun.class, names = {"UNKNOWN", "T2", "T3"})
    @Tag("POW-1")
    @DisplayName("POW-1: no other tier but T1 (POW-3) gets it")
    void otherTiersKeepTheGun(Tiers.Gun tier) {
        assertEquals(PowerPolicy.Reason.GUN,
            PowerPolicy.reason(tier, 80, 80, ANY_DISTANCE, ANY_GUN_POWER, NONE, NONE));
    }

    @Test
    @Tag("POW-1")
    @DisplayName("POW-1: at 12 enemy energy or less, or 12 of our own, the gun's own power stands")
    void guards() {
        assertEquals(PowerPolicy.Reason.GUN,
            PowerPolicy.reason(Tiers.Gun.T0, 12, 80, ANY_DISTANCE, ANY_GUN_POWER, NONE, NONE));
        assertEquals(PowerPolicy.Reason.GUN,
            PowerPolicy.reason(Tiers.Gun.T0, 80, 12, ANY_DISTANCE, ANY_GUN_POWER, NONE, NONE));
        assertEquals(1.2, PowerPolicy.power(PowerPolicy.Reason.GUN, 1.2, 80));
    }

    @Test
    @Tag("POW-2")
    @DisplayName("POW-2: a certain 20%+ against a certain sub-10% gets full power, capped at a quarter of their energy")
    void liveLead() {
        Estimate ours = Estimate.of(40, 100);
        Estimate theirs = Estimate.of(3, 100);
        PowerPolicy.Reason r = PowerPolicy.reason(Tiers.Gun.UNKNOWN, 8, 80,
            ANY_DISTANCE, ANY_GUN_POWER, ours, theirs);
        assertEquals(PowerPolicy.Reason.POW_2, r);
        assertEquals(2.0, PowerPolicy.power(r, 1.95, 8), 1e-12, "a quarter of 8 kills");
        assertEquals(1.95, PowerPolicy.power(r, 1.95, 4), 1e-12, "never below the gun's choice");
    }

    @Test
    @Tag("POW-2")
    @Tag("DIAL-1")
    @DisplayName("DIAL-1: POW-2 keeps the gun's power while either rate is within its margin of the bound")
    void uncertainLeadKeepsTheGun() {
        // 30% of 20 shots could be 20%; 5% of 20 could be 10%.
        assertEquals(PowerPolicy.Reason.GUN, PowerPolicy.reason(Tiers.Gun.UNKNOWN, 80, 80,
            ANY_DISTANCE, ANY_GUN_POWER, Estimate.of(6, 20), Estimate.of(3, 100)));
        assertEquals(PowerPolicy.Reason.GUN, PowerPolicy.reason(Tiers.Gun.UNKNOWN, 80, 80,
            ANY_DISTANCE, ANY_GUN_POWER, Estimate.of(40, 100), Estimate.of(1, 20)));
        assertEquals(PowerPolicy.Reason.GUN, PowerPolicy.reason(Tiers.Gun.UNKNOWN, 80, 80,
            ANY_DISTANCE, ANY_GUN_POWER, NONE, Estimate.of(1, 100)));
    }

    @Test
    @Tag("POW-3")
    @DisplayName("POW-3: a T1 gun within 450 px and more than 12 energy gets power 3.0")
    void t1WithinRangeGetsFullPower() {
        PowerPolicy.Reason r = PowerPolicy.reason(Tiers.Gun.T1, 12.5, 80,
            450, ANY_GUN_POWER, NONE, NONE);
        assertEquals(PowerPolicy.Reason.POW_3, r);
        assertEquals(3.0, PowerPolicy.power(r, 0.3, 90));
    }

    @Test
    @Tag("POW-3")
    @DisplayName("POW-3: a T1 gun beyond 450 px keeps the gun's own power")
    void t1BeyondRangeKeepsTheGun() {
        assertEquals(PowerPolicy.Reason.GUN,
            PowerPolicy.reason(Tiers.Gun.T1, 12.5, 80, 450.01, ANY_GUN_POWER, NONE, NONE));
    }

    /**
     * Certain enough for POW-4's gate at a full, realistic {@link HitWindow} (100 outcomes):
     * its Agresti-Coull margin peaks at about 0.096 at a 50% rate, so {@link PowerPolicy#POW_4_MARGIN}
     * (0.10) must clear a full window everywhere, not just at the extremes a wider, unrealistic
     * window (as the old, narrower margin needed) would have required.
     */
    static Estimate hitWindowEstimate(int hits, int of) {
        HitWindow w = new HitWindow(100);
        for (int i = 0; i < of; i++) w.record(i < hits);
        return w.estimate();
    }

    static final Estimate CERTAIN_40_PERCENT = hitWindowEstimate(40, 100);
    static final Estimate CERTAIN_20_PERCENT = hitWindowEstimate(20, 100);
    static final Estimate CERTAIN_5_PERCENT = hitWindowEstimate(5, 100);

    @Test
    @Tag("POW-4")
    @DisplayName("POW-4: a full, realistic HitWindow can actually reach the gate")
    void aFullHitWindowReachesTheGate() {
        assertTrue(CERTAIN_40_PERCENT.within(PowerPolicy.POW_4_MARGIN));
        assertTrue(CERTAIN_20_PERCENT.within(PowerPolicy.POW_4_MARGIN));
    }

    @Test
    @Tag("POW-4")
    @DisplayName("POW-4: a high enough hit rate favours full power over the gun's own choice")
    void highHitRateFavoursFullPower() {
        // 40% hit rate: damage(3.0)=16, 0.4*16-3=3.4; damage(0.5)=2, 0.4*2-0.5=0.3. Full power wins.
        PowerPolicy.Reason r = PowerPolicy.reason(Tiers.Gun.UNKNOWN, 80, 80,
            ANY_DISTANCE, 0.5, CERTAIN_40_PERCENT, CERTAIN_20_PERCENT);
        assertEquals(PowerPolicy.Reason.POW_4, r);
        assertEquals(3.0, PowerPolicy.power(r, 0.5, 80));
    }

    @Test
    @Tag("POW-4")
    @DisplayName("POW-4: a low hit rate keeps the gun's own choice, spending no extra energy")
    void lowHitRateKeepsTheGun() {
        // 5% hit rate: damage(3.0)=16, 0.05*16-3=-2.2; damage(1.9)=9.4, 0.05*9.4-1.9=-1.43. Gun's choice wins.
        assertEquals(PowerPolicy.Reason.GUN, PowerPolicy.reason(Tiers.Gun.UNKNOWN, 80, 80,
            ANY_DISTANCE, 1.9, CERTAIN_5_PERCENT, CERTAIN_20_PERCENT));
    }

    @Test
    @Tag("POW-4")
    @Tag("DIAL-1")
    @DisplayName("POW-4: a rate uncertain past the margin keeps the gun's own choice")
    void uncertainRateKeepsTheGunForPow4() {
        // A window with too few outcomes for the margin leaves the comparison untrusted.
        assertEquals(PowerPolicy.Reason.GUN, PowerPolicy.reason(Tiers.Gun.UNKNOWN, 80, 80,
            ANY_DISTANCE, 0.5, Estimate.of(4, 10), CERTAIN_20_PERCENT));
        assertEquals(PowerPolicy.Reason.GUN, PowerPolicy.reason(Tiers.Gun.UNKNOWN, 80, 80,
            ANY_DISTANCE, 0.5, CERTAIN_40_PERCENT, Estimate.of(2, 10)));
    }

    @Test
    @Tag("POW-4")
    @DisplayName("POW-4: never below the gun's own choice even when GUN wins the comparison")
    void neverBelowGunPower() {
        assertEquals(1.9, PowerPolicy.power(PowerPolicy.Reason.GUN, 1.9, 80));
    }

    @Test
    @Tag("POW-5")
    @DisplayName("POW-5: a T3 gun beyond 500 px caps the shot at 1.7")
    void t3BeyondRangeIsCapped() {
        assertEquals(1.7, PowerPolicy.capPower(Tiers.Gun.T3, 500.01, 1.95), 1e-12);
        assertEquals(1.7, PowerPolicy.capPower(Tiers.Gun.T3, 800, 3.0), 1e-12);
    }

    @Test
    @Tag("POW-5")
    @DisplayName("POW-5: never raises the power, only lowers it")
    void t3CapNeverRaisesThePower() {
        assertEquals(0.5, PowerPolicy.capPower(Tiers.Gun.T3, 800, 0.5), 1e-12,
            "a gun choice already below the cap is left alone");
    }

    @ParameterizedTest
    @EnumSource(value = Tiers.Gun.class, names = {"UNKNOWN", "T0", "T1", "T2"})
    @Tag("POW-5")
    @DisplayName("POW-5: any tier but T3 keeps the gun's own power, whatever the distance")
    void onlyT3IsCapped(Tiers.Gun tier) {
        assertEquals(1.95, PowerPolicy.capPower(tier, 800, 1.95), 1e-12);
    }

    @Test
    @Tag("POW-5")
    @DisplayName("POW-5: at 500 px or closer, a T3 gun keeps the gun's own power")
    void t3WithinRangeIsNotCapped() {
        assertEquals(1.95, PowerPolicy.capPower(Tiers.Gun.T3, 500, 1.95), 1e-12);
        assertEquals(1.95, PowerPolicy.capPower(Tiers.Gun.T3, 100, 1.95), 1e-12);
    }

    @Test
    @Tag("POW-5")
    @DisplayName("POW-5: a full-power rule overrides the cap upward, as \"unless\" requires")
    void fullPowerRuleOverridesTheCap() {
        // The order HadurCore uses: capPower first, then reason/power. A T0 gun (POW-1) at
        // long range against a T3-rated enemy can't both be true of the same profile reading,
        // but the composition itself - power()'s Math.max against the capped value - is what
        // matters here, and it must win regardless of how the cap got there.
        double capped = PowerPolicy.capPower(Tiers.Gun.T3, 800, 1.95);
        assertEquals(3.0, PowerPolicy.power(PowerPolicy.Reason.POW_1, capped, 80));
    }

    @Test
    @Tag("END-3")
    @DisplayName("END-3: the least power that kills, at the boundary and either side of power 1")
    void leastPowerThatKills() {
        assertEquals(0.1, PowerPolicy.leastPowerThatKills(0.05), 1e-12, "never below the minimum power");
        assertEquals(1.0, PowerPolicy.leastPowerThatKills(4.0), 1e-12, "4 damage needs exactly power 1");
        assertEquals(0.5, PowerPolicy.leastPowerThatKills(2.0), 1e-12, "2 damage needs power 0.5, below 1");
        assertEquals(2.0, PowerPolicy.leastPowerThatKills(10.0), 1e-12, "10 damage needs power 2, above 1");
        assertEquals(3.0, PowerPolicy.leastPowerThatKills(16.0), 1e-12, "16 damage needs exactly full power");
    }

    @Test
    @Tag("END-3")
    @DisplayName("END-3: more energy than a full-power bullet can do is not a one-shot kill")
    void tooMuchEnergyIsNotAKillShot() {
        assertTrue(Double.isNaN(PowerPolicy.leastPowerThatKills(16.01)));
        assertTrue(Double.isNaN(PowerPolicy.leastPowerThatKills(80)));
    }

    @Test
    @Tag("POW-16")
    @DisplayName("POW-16: an x.x5 power at or below the chosen one whose speed, read back from the energy drop, rounds apart")
    void x5PowerHidesTheSpeed() {
        for (double energy : new double[] {100.0, 87.3, 64.15, 33.33, 12.7}) {
            for (double power : new double[] {3.0, 2.5, 1.96, 1.2, 0.5}) {
                double p = PowerPolicy.x5(power, energy);
                assertTrue(p <= power, p + " above " + power);
                if (p != power) {
                    assertEquals(0.5, Math.abs(p * 30 - Math.floor(p * 30)), 1e-9, p + " is not an x.x5 power");
                    assertTrue(power - p < 0.45, "at most four steps of 0.1 below: " + p);
                    double read = energy - (energy - p);
                    assertTrue(Math.round(Rules.getBulletSpeed(read) * 10) != Math.round(Rules.getBulletSpeed(p) * 10),
                        "the speed read from the drop rounds apart from the bullet's at " + p + ", energy " + energy);
                }
            }
        }
        assertEquals(0.1, PowerPolicy.x5(0.1, 50.0), 0.0, "below 0.15 the power stands");
        assertEquals(2.45, PowerPolicy.x5(2.45, 2.0), 0.0, "no x.x5 power our energy can pay for: the shot keeps its own");
    }

    @Test
    @Tag("CONF-2")
    @DisplayName("POW-5's range and cap and POW-3's range can be set per call, and the plain calls keep the policy's own")
    void rangesAndCapCanBeSet() {
        assertEquals(1.7, PowerPolicy.capPower(Tiers.Gun.T3, 600, 3.0), 1e-12);
        assertEquals(1.2, PowerPolicy.capPower(Tiers.Gun.T3, 600, 3.0, 400, 1.2), 1e-12);
        assertEquals(3.0, PowerPolicy.capPower(Tiers.Gun.T3, 600, 3.0, 650, 1.2), 1e-12, "inside the range, no cap");
        assertEquals(3.0, PowerPolicy.capPower(Tiers.Gun.T2, 900, 3.0, 400, 1.2), 1e-12, "only a T3 gun is capped");
        Estimate none = Estimate.NONE;
        assertEquals(PowerPolicy.Reason.GUN, PowerPolicy.reason(Tiers.Gun.T1, 50, 50, 500, 1.9, none, none));
        assertEquals(PowerPolicy.Reason.POW_3, PowerPolicy.reason(Tiers.Gun.T1, 50, 50, 500, 1.9, none, none, 550));
        assertEquals(PowerPolicy.Reason.POW_3, PowerPolicy.reason(Tiers.Gun.T1, 50, 50, 400, 1.9, none, none));
    }

    @Test
    @Tag("POW-2")
    @DisplayName("POW-2's two rates can be set: a stricter one withholds full power, a looser one grants it")
    void ratesCanBeSet() {
        double any = ANY_DISTANCE;
        assertEquals(PowerPolicy.Reason.POW_2, PowerPolicy.reason(Tiers.Gun.UNKNOWN, 80, 80, any, 1.9,
            Estimate.of(40, 100), Estimate.of(3, 100), PowerPolicy.POW_3_RANGE, PowerPolicy.OUR_RATE, PowerPolicy.THEIR_RATE));
        assertNotEquals(PowerPolicy.Reason.POW_2, PowerPolicy.reason(Tiers.Gun.UNKNOWN, 80, 80, any, 1.9,
            Estimate.of(40, 100), Estimate.of(3, 100), PowerPolicy.POW_3_RANGE, 0.45, PowerPolicy.THEIR_RATE));
        assertNotEquals(PowerPolicy.Reason.POW_2, PowerPolicy.reason(Tiers.Gun.UNKNOWN, 80, 80, any, 1.9,
            Estimate.of(40, 100), Estimate.of(3, 100), PowerPolicy.POW_3_RANGE, PowerPolicy.OUR_RATE, 0.03));
    }

    @Test
    @Tag("POW-37")
    @DisplayName("POW-37: a planned power in 0.5 to 2.0 is raised while energy and lead allow, never past 3.0 or the kill")
    void liftRaisesWithinTheBand() {
        assertEquals(1.15, PowerPolicy.lifted(1.0, 0.15, 60, 60, Double.NaN), 1e-9);
        assertEquals(1.0, PowerPolicy.lifted(1.0, 0, 60, 60, Double.NaN), 1e-9, "no lift set");
        assertEquals(0.4, PowerPolicy.lifted(0.4, 0.3, 60, 60, Double.NaN), 1e-9, "under the band");
        assertEquals(2.4, PowerPolicy.lifted(2.4, 0.3, 60, 60, Double.NaN), 1e-9, "over the band");
        assertEquals(3.0, PowerPolicy.lifted(2.0, 1.0, 60, 60, Double.NaN), 1e-9, "never past 3.0");
        assertEquals(1.0, PowerPolicy.lifted(1.0, 0.3, 25, 20, Double.NaN), 1e-9, "low energy");
        assertEquals(1.0, PowerPolicy.lifted(1.0, 0.3, 50, 80, Double.NaN), 1e-9, "lead at risk");
        assertEquals(1.2, PowerPolicy.lifted(1.0, 0.3, 60, 60, 1.2), 1e-9, "not past the kill");
        assertEquals(1.0, PowerPolicy.lifted(1.0, 0.3, 60, 60, 0.6), 1e-9, "a kill under the plan leaves the plan");
    }
}
