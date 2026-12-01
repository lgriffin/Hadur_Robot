package hadur117.core.duel;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import hadur117.core.HadurCore;
import hadur117.core.model.BattleFacts;
import hadur117.core.model.BotEvent;
import hadur117.core.model.BotInput;
import hadur117.core.shieldmode.ShieldList;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** MOVE-90 through the whole core: the flattener is on only while a listed duel opponent's fire gap holds our shot. */
class HoldFlatTest {

    private static final String ENEMY = "a.B 1.0";

    /** The flattener states seen over one round, and the live modes at its end. */
    private record Seen(Set<Boolean> flattenerOff, String modes) { }

    private static Seen play(List<String> lines, int enemies) {
        BattleFacts facts = new BattleFacts(800, 600, enemies, List.of(), "", 100, 0, 1);
        HadurCore core = new HadurCore(facts, r -> { }, null, null, ShieldList.parse(lines));
        Set<Boolean> seen = new HashSet<>();
        core.newRound(0);
        for (long t = 1; t <= 300; t++) {
            List<BotEvent> events = new ArrayList<>();
            events.add(new BotEvent.Scan(ENEMY, Math.PI / 2, 400, 100, 8, 0));
            if (enemies > 1) events.add(new BotEvent.Scan("c.D 1.0", -Math.PI / 2, 300, 100, 0, 0));
            // The gun is hot for the first 20 ticks, so the round starts before any shot.
            core.tick(new BotInput(t, 0, 200, 300, 0, 0, 100, t <= 20 ? 1.0 : 0, 0.1, 0, 0, Math.PI / 2, enemies, events));
            seen.add(core.duel().flattenerOff());
        }
        return new Seen(seen, core.duel().liveModes());
    }

    @Test
    @Tag("MOVE-90")
    @DisplayName("with a fire gap the flattener is on while the gap holds our shot and off before our first shot")
    void flattensOnlyInTheHold() {
        Seen s = play(List.of("fire-gap: 100 a.B", "hold-flat: a.B"), 1);
        assertTrue(s.modes().contains("holdflat"), s.modes());
        assertTrue(s.flattenerOff().contains(false), "the hold turns the flattener on: " + s.flattenerOff());
        assertTrue(s.flattenerOff().contains(true), "before the first shot it is off as usual: " + s.flattenerOff());
    }

    @Test
    @Tag("MOVE-90")
    @DisplayName("without the line, or without a fire gap, the duel flattener stays off")
    void offWithoutItsLines() {
        Seen gapOnly = play(List.of("fire-gap: 100 a.B"), 1);
        assertFalse(gapOnly.flattenerOff().contains(false), gapOnly.flattenerOff().toString());
        Seen noGap = play(List.of("hold-flat: a.B"), 1);
        assertFalse(noGap.modes().contains("holdflat"), "no fire gap, no hold: " + noGap.modes());
        assertFalse(noGap.flattenerOff().contains(false), noGap.flattenerOff().toString());
    }

    @Test
    @Tag("MOVE-90")
    @DisplayName("it never acts in melee, even against a listed opponent")
    void notInMelee() {
        Seen s = play(List.of("fire-gap: 100 a.B", "hold-flat: a.B"), 2);
        assertFalse(s.modes().contains("holdflat"), s.modes());
    }
}
