package hadur117.core.duel;

import static org.junit.jupiter.api.Assertions.assertEquals;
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

/** PLAN-1: a line's plan changes (twice at most) on lost rounds; draws, unplayed rounds and a plan another exit dropped do not count. */
class PlanSeamTest {

    private static final String LINE = "config: mov.ref=1,mov.plan-h=1.5 a.B";

    private static HadurCore start(List<String> lines) {
        BattleFacts facts = new BattleFacts(800, 600, 1, List.of(), "", 100, 0, 1);
        return new HadurCore(facts, r -> { }, null, null, ShieldList.parse(lines));
    }

    /** Plays one round of a few ticks and ends it with the result. */
    private static void round(HadurCore core, int round, String result) {
        core.newRound(round);
        for (long t = 1; t <= 4; t++) {
            List<BotEvent> events = new ArrayList<>();
            events.add(new BotEvent.Scan("a.B 1.0", Math.PI / 2, 400, 100, 8, 0));
            core.tick(new BotInput(t, 0, 200, 300, 0, 0, 100, t <= 2 ? 1.0 : 0, 0.1, 0, 0, 0, 1, events));
        }
        core.roundEnded(4, result, 0, 0);
    }

    private static boolean racing(HadurCore core) {
        return core.duel().liveModes().contains("race");
    }

    @Test
    @Tag("PLAN-1")
    @DisplayName("a line that starts on the reference drive leaves it after lost rounds, and wins on the own drive keep it there")
    void leavesTheLineOnLosses() {
        HadurCore core = start(List.of(LINE));
        round(core, 0, "loss");
        assertTrue(core.duel().refDrive(), "the first round only counts after it ends");
        int left = -1;
        int r = 1;
        for (; r <= 8 && left < 0; r++) {
            round(core, r, "loss");
            if (!core.duel().refDrive()) left = r;
        }
        assertTrue(left > 0 && left <= 4, "left at round " + left);
        for (int w = 0; w < 6; w++) round(core, r++, "win");
        assertFalse(core.duel().refDrive(), "wins on the own drive do not send it back");
    }

    @Test
    @Tag("PLAN-1")
    @DisplayName("a line that wins its rounds keeps the reference drive")
    void stays() {
        HadurCore core = start(List.of(LINE));
        for (int r = 0; r < 12; r++) round(core, r, "win");
        assertTrue(core.duel().refDrive());
    }

    @Test
    @Tag("PLAN-1")
    @DisplayName("draws are neither wins nor losses for the count")
    void drawsDoNotCount() {
        HadurCore core = start(List.of(LINE));
        for (int r = 0; r < 12; r++) round(core, r, "draw");
        assertTrue(core.duel().refDrive());
    }

    @Test
    @Tag("PLAN-1")
    @DisplayName("mov.plan-start=0 starts on the own drive, enters the line's plan on lost rounds, and leaves it if it collapses; two changes at most")
    void entersTheLine() {
        HadurCore core = start(List.of("config: mov.ref=1,mov.plan-h=1.5,mov.plan-start=0 a.B"));
        round(core, 0, "win");
        assertFalse(core.duel().refDrive(), "starts on the own drive");
        int entered = -1;
        int left = -1;
        for (int r = 1; r <= 40; r++) {
            round(core, r, "loss");
            boolean on = core.duel().refDrive();
            if (on && entered < 0) entered = r;
            if (!on && entered > 0 && left < 0) left = r;
        }
        assertTrue(entered > 0 && entered <= 5, "entered at round " + entered);
        assertTrue(left > entered, "left at round " + left);
        assertFalse(core.duel().refDrive(), "two changes at most: it stays on the own drive");
    }

    @Test
    @Tag("PLAN-1")
    @DisplayName("a plan another exit dropped is not counted again")
    void droppedElsewhere() {
        HadurCore core = start(List.of(LINE));
        round(core, 0, "loss");
        core.duel().dropRefDrive();
        for (int r = 1; r <= 6; r++) round(core, r, "loss");
        assertFalse(core.duel().refDrive());
    }

    @Test
    @Tag("PLAN-1")
    @DisplayName("a round the line's plan did not play does not count (the shield holds the drive off)")
    void unplayedRoundsDoNotCount() {
        HadurCore core = start(List.of("a.B 1.0", "config: mov.ref=1,mov.ref-yield=2,mov.plan-h=1.5 a.B"));
        for (int r = 0; r <= 8; r++) round(core, r, "loss");
        assertFalse(core.duel().refDrive(), "shield still holds the body");
        core.duel().dropRefDrive();
        assertEquals(false, core.duel().refDrive());
    }

    @Test
    @Tag("PLAN-1")
    @DisplayName("with mov.plan-race the race power plays from round 0 and ends after lost rounds; start 0 enters it")
    void racePlan() {
        HadurCore line = start(List.of("config: mov.plan-race=1,mov.plan-h=1.5 a.B"));
        round(line, 0, "loss");
        assertTrue(racing(line), "start on the race");
        int left = -1;
        for (int r = 1; r <= 6 && left < 0; r++) {
            round(line, r, "loss");
            if (!racing(line)) left = r;
        }
        assertTrue(left > 0 && left <= 4, "left the race at round " + left);

        HadurCore own = start(List.of("config: mov.plan-race=1,mov.plan-h=1.5,mov.plan-start=0 a.B"));
        round(own, 0, "loss");
        assertFalse(racing(own), "starts on the own power");
        int entered = -1;
        for (int r = 1; r <= 6 && entered < 0; r++) {
            round(own, r, "loss");
            if (racing(own)) entered = r;
        }
        assertTrue(entered > 0 && entered <= 4, "entered the race at round " + entered);
    }

    @Test
    @Tag("PLAN-1")
    @DisplayName("a line with mov.plan-race plays the race power on top of the reference drive it also sets, and leaving the race keeps that drive")
    void racePlanRidesOnTheReferenceDrive() {
        HadurCore core = start(List.of("config: mov.ref=1,mov.plan-race=1,mov.plan-h=1.5 a.B"));
        round(core, 0, "win");
        assertTrue(racing(core), "race power plays");
        assertTrue(core.duel().refDrive(), "the reference drive runs beside it");
        for (int r = 1; r <= 8 && racing(core); r++) round(core, r, "loss");
        assertFalse(racing(core), "left the race");
        assertTrue(core.duel().refDrive(), "the drive stays after the race ends");
    }
}
