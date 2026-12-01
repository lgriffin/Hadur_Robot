package hadur.bench;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** BENCH-308: the per-member movement card (plans/pc-team-moves.queue), TMODE-66. */
class PcTeamMovesPlanTest {

    @Test
    @Tag("BENCH-308")
    @DisplayName("aa/bb/mv/mr: 8-seed pilots from 46000 with a stop below -0.30, a 12-seed whole-field screen from 46100 gated at +0.10 APS over 47 pairings, stop rules and a results PR")
    void cardIsComplete() throws IOException {
        String q = Files.readString(Path.of("plans/pc-team-moves.queue"));
        assertTrue(q.startsWith("# battle: team\n"), "a team card, outside the 1v1 live-match rule");
        assertTrue(q.contains("bash ./build-ablation.sh aa && bash ./build-ablation.sh bb && MOVES=styles bash ./build-ablation.sh tmmoves && MOVES=range bash ./build-ablation.sh tmmoves"));
        String pilot = Files.readString(Path.of("plans/team-moves-pilot.args"));
        assertTrue(pilot.contains("--team\ntrue\n--seeds\n8\n--seed-base\n46000\n--rounds\n12\n")
            && pilot.contains("--set\nplans/team-moves-pilot-set.txt\n")
            && pilot.contains("--robot\nhadur117.HadurTeam @V@@A@\n") && pilot.contains("--member\nhadur117.Hadur\n")
            && pilot.contains("--baseline-robot\nhadur117.HadurTeam @V@aa\n"));
        String screen = Files.readString(Path.of("plans/team-moves-screen.args"));
        assertTrue(screen.contains("--team\ntrue\n--seeds\n12\n--seed-base\n46100\n--rounds\n12\n")
            && screen.contains("--set\nteam-census46.txt\n") && screen.contains("--robot\nhadur117.HadurTeam @V@@A@\n"));
        for (String step : new String[] {"tvpmv", "tvpmr", "tvbb", "tvmv", "tvmr"}) {
            int at = q.indexOf("\n" + step + " | ");
            assertTrue(at > 0, step);
            int end = q.indexOf("\ntv", at + 1);
            String body = q.substring(at, end < 0 ? q.length() : end);
            assertTrue(body.contains("stop: fails 10") && body.contains("stop: stall 30m") && body.contains("stop: skips 60 over 200")
                && body.contains("  after: "), step);
        }
        assertTrue(q.contains("--stop-below=-0.30") && q.contains("--min-aps 0.10") && q.contains("--teams 47"));
        assertTrue(q.contains("open_results_pr.sh claude/pc-team-moves-results") && q.contains("set ALERT = lgriffin"));
        assertTrue(q.contains("# Why it should win:"));
    }

    @Test
    @Tag("BENCH-308")
    @Tag("TMODE-66")
    @DisplayName("tmmoves builds both movement teams and leaves a class the table does not name on the picked modes")
    void ablationKnowsTheMoves() throws IOException {
        String b = Files.readString(Path.of("build-ablation.sh"));
        assertTrue(b.contains("styles) version=\"${version}mv\"") && b.contains("range) version=\"${version}mr\""));
        assertTrue(b.contains("if (d == null) return base;"), "an unnamed class plays the picked modes unchanged");
        assertTrue(b.contains("MemberModes.apply(ownClass, TeamModes.against(alive))"));
    }
}
