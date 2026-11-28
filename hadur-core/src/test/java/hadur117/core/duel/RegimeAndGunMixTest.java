package hadur117.core.duel;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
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
        return play(lines, enemies, rounds, ticks, new ArrayList<>());
    }

    private static DuelController play(List<String> lines, int enemies, int rounds, int ticks, List<String> records) {
        BattleFacts facts = new BattleFacts(800, 600, enemies, List.of(), "", 100, 0, rounds);
        HadurCore core = new HadurCore(facts, records::add, null, null, ShieldList.parse(lines));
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
    @Tag("GUN-30")
    @DisplayName("each round of a gun-mix duel writes a GM record of its mixed aims by gun")
    void gunMixWritesItsRecord() {
        List<String> records = new ArrayList<>();
        play(List.of("gun-mix: a.B"), 1, 2, 400, records);
        List<String> gm = records.stream().filter(r -> r.startsWith("GM,")).toList();
        assertEquals(2, gm.size(), records.stream().filter(r -> r.startsWith("GM")).toList().toString());
        for (String r : gm) assertEquals(8, r.split(",").length, r);
        List<String> none = new ArrayList<>();
        play(List.of("# nobody"), 1, 1, 100, none);
        assertFalse(none.stream().anyMatch(r -> r.startsWith("GM,")), "no record without the line");
    }

    @Test
    @Tag("MOVE-80")
    @DisplayName("a round regime line alternates by round and stays on across rounds")
    void roundRegimeInADuel() {
        String modes = play(List.of("regime-switch: 0 a.B"), 1, 2, 40).liveModes();
        assertTrue(modes.contains("regime"), modes);
        assertFalse(modes.contains("gunmix"), modes);
    }

    /** The flattener state at the end of each round, a 1-round regime against the same battle with {@code base} only. */
    private static void assertRoundRegimes(List<String> base) {
        List<String> listed = new ArrayList<>(base);
        listed.add("regime-switch: 0 a.B");
        for (int rounds = 1; rounds <= 2; rounds++) {
            boolean usual = playLive(base, rounds).flattenerOff();
            boolean regime = playLive(listed, rounds).flattenerOff();
            if (rounds == 1) assertEquals(usual, regime, "round 0 keeps the usual regime");
            else assertNotEquals(usual, regime, "round 1 flips it");
        }
    }

    /** Like {@link #play}, but the last round is left running, so its regime is still set. */
    private static DuelController playLive(List<String> lines, int rounds) {
        BattleFacts facts = new BattleFacts(800, 600, 1, List.of(), "", 100, 0, rounds);
        HadurCore core = new HadurCore(facts, r -> { }, null, null, ShieldList.parse(lines));
        for (int round = 0; round < rounds; round++) {
            core.newRound(round);
            for (long t = 1; t <= 40; t++) {
                core.tick(new BotInput(t, round, 200, 300, 0, 0, 100, 0, 0.1, 0, 0, Math.PI / 2, 1,
                    List.of(new BotEvent.Scan(ENEMY, Math.PI / 2, 400, 100, 8, 0))));
            }
            if (round < rounds - 1) core.roundEnded(40, "loss", 0, 0);
        }
        return core.duel();
    }

    @Test
    @Tag("MOVE-80")
    @DisplayName("the first regime of a battle is the usual one, with or without a flat-on line, and the next is flipped")
    void firstRegimeIsTheUsualOne() {
        assertRoundRegimes(List.of("# nobody"));
        assertRoundRegimes(List.of("flat-on: a.B"));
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
