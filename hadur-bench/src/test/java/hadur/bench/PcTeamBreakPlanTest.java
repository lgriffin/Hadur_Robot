package hadur.bench;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** BENCH-513: the team break-off card (plans/pc-team-break.queue), TMODE-67 on Polylunar against its own removal. */
class PcTeamBreakPlanTest {

    @Test
    @Tag("BENCH-513")
    @DisplayName("aa and bb against nb (BREAK removed) on Polylunar: 24 seeds from 4340000, 12 rounds, stop rules and a results PR")
    void cardIsComplete() throws IOException {
        String q = Files.readString(Path.of("plans/pc-team-break.queue"));
        assertTrue(q.startsWith("# battle: team\n"), "a team card, outside the 1v1 live-match rule");
        assertTrue(q.contains("bash ./build-ablation.sh aa && bash ./build-ablation.sh bb && bash ./build-ablation.sh tmnobreak"));
        assertTrue(Files.readString(Path.of("build-ablation.sh")).contains("        tmnobreak)\n"));
        String screen = Files.readString(Path.of("plans/team-break-screen.args"));
        assertTrue(screen.contains("--team\ntrue\n--seeds\n24\n--seed-base\n4340000\n--rounds\n12\n") && screen.contains("--set\nplans/team-break-set.txt\n")
            && screen.contains("--robot\nhadur117.HadurTeam @V@@A@\n") && screen.contains("--baseline-robot\nhadur117.HadurTeam @V@nb\n"));
        for (String step : new String[] {"tbaa", "tbbb"}) {
            int at = q.indexOf("\n" + step + " | ");
            assertTrue(at > 0, step);
            int end = q.indexOf("\ntb", at + 1);
            String body = q.substring(at, end < 0 ? q.length() : end);
            assertTrue(body.contains("stop: fails 10") && body.contains("stop: stall 30m") && body.contains("stop: skips 60 over 200")
                && body.contains("  after: "), step);
        }
        assertTrue(q.contains("open_results_pr.sh claude/pc-team-break-results") && q.contains("set ALERT = lgriffin"));
        assertTrue(q.contains("# Why it should win:"));
        assertTrue(Files.readString(Path.of("plans/team-break-set.txt")).contains("ags.polylunar.Polylunar 1.6 | team-7 |"));
    }
}
