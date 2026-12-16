package hadur117.core.memory;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.function.Consumer;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/** Equality over every stored field, and the battle outcome's share arithmetic and edge cases. */
class ProfileEqualityTest {

    private static OpponentProfile base() {
        return Profiles.sample("a.B", 7, 3, 2);
    }

    private static void assertDiffers(Consumer<OpponentProfile> change) {
        OpponentProfile a = base();
        OpponentProfile b = base();
        assertEquals(a, b);
        change.accept(b);
        assertNotEquals(a, b);
    }

    @Test
    @DisplayName("a profile equals its twin and nothing of another type")
    void identity() {
        OpponentProfile a = base();
        assertEquals(a, base());
        assertFalse(a.equals("a.B"));
        assertFalse(a.equals(null));
    }

    @Test
    @DisplayName("a change to any one stored field breaks equality")
    void everyField() {
        assertDiffers(p -> p.battles++);
        assertDiffers(p -> p.rounds++);
        assertDiffers(p -> p.lastFought++);
        assertDiffers(p -> p.outcomes.add(new OpponentProfile.BattleOutcome(1, 1, 1f, 1f)));
        assertDiffers(p -> p.shotsAtUs[0] += 1);
        assertDiffers(p -> p.hitsOnUs[0] += 1);
        assertDiffers(p -> p.shotsByMotion[0] += 1);
        assertDiffers(p -> p.hitsByMotion[0] += 1);
        assertDiffers(p -> p.powerHistogram[0] += 1);
        assertDiffers(p -> p.normalised[0] += 1);
        assertDiffers(p -> p.leadAware = !p.leadAware);
        assertDiffers(p -> p.shielder = !p.shielder);
        assertDiffers(p -> p.virtualFired[0] += 1);
        assertDiffers(p -> p.virtualHits[0] += 1);
        assertDiffers(p -> p.ourShots[0] += 1);
        assertDiffers(p -> p.ourHits[0] += 1);
        assertDiffers(p -> p.motion[0] += 1);
        assertDiffers(p -> p.gunSeed.add(new short[] {1}));
        assertDiffers(p -> p.surfSeed.add(new short[] {1}));
        assertDiffers(p -> p.gunSeed.get(0)[0] += 1);
        assertDiffers(p -> p.surfSeed.get(0)[0] += 1);
        assertDiffers(p -> p.startBattle("c.D", 7));
    }

    @Test
    @DisplayName("battle outcome equality compares each field and hashes alike when equal")
    void outcomeEquality() {
        OpponentProfile.BattleOutcome o = new OpponentProfile.BattleOutcome(10, 6, 300f, 200f);
        assertEquals(o, new OpponentProfile.BattleOutcome(10, 6, 300f, 200f));
        assertEquals(o.hashCode(), new OpponentProfile.BattleOutcome(10, 6, 300f, 200f).hashCode());
        assertFalse(o.equals("x"));
        assertNotEquals(o, new OpponentProfile.BattleOutcome(11, 6, 300f, 200f));
        assertNotEquals(o, new OpponentProfile.BattleOutcome(10, 5, 300f, 200f));
        assertNotEquals(o, new OpponentProfile.BattleOutcome(10, 6, 301f, 200f));
        assertNotEquals(o, new OpponentProfile.BattleOutcome(10, 6, 300f, 201f));
    }

    @Test
    @DisplayName("shares are a half with nothing to go on, and follow wins and damage otherwise")
    void shares() {
        OpponentProfile.BattleOutcome empty = new OpponentProfile.BattleOutcome(0, 0, 0f, 0f);
        assertEquals(0.5, empty.survivalShare(), 1e-9);
        assertEquals(0.5, empty.bulletDamageShare(), 1e-9);
        assertEquals(0.5, empty.estimatedScoreShare(), 1e-9);
        OpponentProfile.BattleOutcome o = new OpponentProfile.BattleOutcome(10, 6, 300f, 100f);
        assertEquals(0.6, o.survivalShare(), 1e-9);
        assertEquals(0.75, o.bulletDamageShare(), 1e-9);
        assertEquals((360.0 + 300) / (360.0 + 300 + 240 + 100), o.estimatedScoreShare(), 1e-9);
        assertTrue(o.estimatedScoreShare() > 0.5);
    }
}
