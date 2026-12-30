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

/** PLAN-1: a line's plan changes (twice at most) on lost rounds; draws do not count. */
class PlanSeamTest {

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
}
