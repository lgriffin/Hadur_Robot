package hadur117.core.duel;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import hadur117.core.HadurCore;
import hadur117.core.model.BattleFacts;
import hadur117.core.model.BotEvent;
import hadur117.core.model.BotInput;
import hadur117.core.shieldmode.ShieldList;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** GUN-30 and MOVE-80 through the whole core: a listed duel opponent turns the modes on, melee never does. */
class RegimeAndGunMixTest {

    private static final String ENEMY = "a.B 1.0";

    /** Plays {@code rounds} rounds of {@code ticks} scans of the enemy (and a second robot in melee). */
    private static DuelController play(List<String> lines, int enemies, int rounds, int ticks) {
        BattleFacts facts = new BattleFacts(800, 600, enemies, List.of(), "", 100, 0, rounds);
        HadurCore core = new HadurCore(facts, r -> { }, null, null, ShieldList.parse(lines));
        for (int round = 0; round < rounds; round++) {
            core.newRound(round);
            for (long t = 1; t <= ticks; t++) {
                List<BotEvent> events = new ArrayList<>();
                events.add(new BotEvent.Scan(ENEMY, Math.PI / 2, 400, 100, 8, 0));
                if (enemies > 1) events.add(new BotEvent.Scan("c.D 1.0", -Math.PI / 2, 300, 100, 0, 0));
                core.tick(new BotInput(t, round, 200, 300, 0, 0, 100, 0, 0.1, 0, 0, Math.PI / 2, enemies, events));
            }
            core.roundEnded(ticks, "loss", 0, 0);
        }
        return core.duel();
    }

    @Test
    @Tag("GUN-30")
    @Tag("MOVE-80")
    @DisplayName("a gun-mix and a tick regime line turn both modes on against the listed duel opponent")
    void tickRegimeAndGunMixInADuel() {
        String modes = play(List.of("gun-mix: a.B", "regime-switch: 100 a.B"), 1, 1, 260).liveModes();
        assertTrue(modes.contains("gunmix"), modes);
        assertTrue(modes.contains("regime"), modes);
    }

    @Test
    @Tag("MOVE-80")
    @DisplayName("a round regime line alternates by round and stays on across rounds")
    void roundRegimeInADuel() {
        String modes = play(List.of("regime-switch: 0 a.B"), 1, 2, 40).liveModes();
        assertTrue(modes.contains("regime"), modes);
        assertFalse(modes.contains("gunmix"), modes);
    }

    @Test
    @Tag("GUN-30")
    @Tag("MOVE-80")
    @DisplayName("neither mode acts in melee, even against a listed opponent")
    void neitherInMelee() {
        String modes = play(List.of("gun-mix: a.B", "regime-switch: 100 a.B"), 2, 1, 60).liveModes();
        assertFalse(modes.contains("gunmix"), modes);
        assertFalse(modes.contains("regime"), modes);
    }
}
