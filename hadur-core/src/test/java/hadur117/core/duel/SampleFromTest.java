package hadur117.core.duel;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

import hadur117.core.HadurCore;
import hadur117.core.model.BattleFacts;
import hadur117.core.model.BotEvent;
import hadur117.core.model.BotInput;
import hadur117.core.shieldmode.OpponentConfig;
import hadur117.core.shieldmode.ShieldList;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** GUN-35: the sampled aim plays from the round its config's gun.sample-from names. */
class SampleFromTest {

    private static final String ENEMY = "a.B 1.0";

    /** Plays {@code rounds} short rounds against one enemy and returns the duel as the last round left it. */
    private static DuelController play(List<String> lines, int rounds) {
        BattleFacts facts = new BattleFacts(800, 600, 1, List.of(), "", 100, 0, rounds);
        HadurCore core = new HadurCore(facts, r -> { }, null, null, ShieldList.parse(lines));
        for (int round = 0; round < rounds; round++) {
            core.newRound(round);
            for (long t = 1; t <= 40; t++) {
                List<BotEvent> events = new ArrayList<>();
                events.add(new BotEvent.Scan(ENEMY, Math.PI / 2, 400, 100, 8, 0));
                core.tick(new BotInput(t, round, 200, 300, 0, 0, 100, 0, 0.1, 0, 0, Math.PI / 2, 1, events));
            }
            if (round < rounds - 1) core.roundEnded(40, "loss", 0, 0);
        }
        return core.duel();
    }

    @Test
    @Tag("GUN-35")
    @DisplayName("with gun.sample-from the sampled aim is off before that round and on from it")
    void sampleFromGatesTheRound() {
        List<String> line = List.of("config: gun.sample-t=0.35,gun.sample-from=3 a.B");
        assertEquals(0, play(line, 1).gunSampleT(), 1e-12, "round 0 aims at the best angle");
        assertEquals(0, play(line, 3).gunSampleT(), 1e-12, "round 2 still aims at the best angle");
        assertEquals(0.35, play(line, 4).gunSampleT(), 1e-12, "round 3 samples");
        assertEquals(0.35, play(line, 6).gunSampleT(), 1e-12, "and every round after");
    }

    @Test
    @Tag("GUN-35")
    @DisplayName("without gun.sample-from the sampled aim is on from round 0, and the knob keeps its range")
    void sampleFromUnsetIsRoundZero() {
        assertEquals(0.2, play(List.of("config: gun.sample-t=0.2 a.B"), 1).gunSampleT(), 1e-12);
        assertEquals(0, play(List.of("config: gun.sample-from=3 a.B"), 4).gunSampleT(), 1e-12, "no temperature, no sampling");
        assertNotNull(OpponentConfig.parse("gun.sample-t=0.35,gun.sample-from=34"));
        assertNull(OpponentConfig.parse("gun.sample-from=35"), "over the range");
        assertNull(OpponentConfig.parse("gun.sample-from=2.5"), "a whole number only");
    }
}
