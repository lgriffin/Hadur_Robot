package hadur.bench;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** BENCH-303: the droid family confirm card (plans/pc-team-family2.queue), TMODE-65. */
class PcTeamFamily2PlanTest {

    @Test
    @Tag("BENCH-303")
    @DisplayName("aa/bb/fd/f4: an 8-seed f4 pilot from 45800 with a stop below -0.30, a 12-seed whole-field confirm from 45900 gated at +0.10 APS over 47 pairings, stop rules and a results PR")
    void cardIsComplete() throws IOException {
        String q = Files.readString(Path.of("plans/pc-team-family2.queue"));
        assertTrue(q.startsWith("# battle: team\n"), "a team card, outside the 1v1 live-match rule");
        assertTrue(q.contains("bash ./build-ablation.sh aa && bash ./build-ablation.sh bb && FAMILY=droids bash ./build-ablation.sh tmfamily && FAMILY=droids4 bash ./build-ablation.sh tmfamily"));
        String pilot = Files.readString(Path.of("plans/team-family2-pilot.args"));
        assertTrue(pilot.contains("--team\ntrue\n--seeds\n8\n--seed-base\n45800\n--rounds\n12\n")
            && pilot.contains("--set\nplans/team-family-pilot-set.txt\n")
            && pilot.contains("--out\nwork/team-family2-@V@-pep-@A@\n")
            && pilot.contains("--baseline-robot\nhadur117.HadurTeam @V@aa\n"));
        String screen = Files.readString(Path.of("plans/team-family2-screen.args"));
        assertTrue(screen.contains("--team\ntrue\n--seeds\n12\n--seed-base\n45900\n--rounds\n12\n")
            && screen.contains("--set\nteam-census46.txt\n") && screen.contains("--out\nwork/team-family2-@V@-@A@\n"));
        for (String step : new String[] {"tgpf4", "tgbb", "tgfd", "tgf4"}) {
            int at = q.indexOf("\n" + step + " | ");
            assertTrue(at > 0, step);
            int end = q.indexOf("\ntg", at + 1);
            String body = q.substring(at, end < 0 ? q.length() : end);
            assertTrue(body.contains("stop: fails 10") && body.contains("stop: stall 30m") && body.contains("stop: skips 60 over 200")
                && body.contains("  after: "), step);
        }
        assertTrue(q.contains("--stop-below=-0.30") && q.contains("--min-aps 0.10") && q.contains("--teams 47"));
        assertTrue(q.contains("open_results_pr.sh claude/pc-team-family2-results") && q.contains("set ALERT = lgriffin"));
        assertTrue(q.contains("# Why it should win:"));
    }

    @Test
    @Tag("BENCH-303")
    @Tag("TMODE-65")
    @DisplayName("tmfamily builds droids4 (f4): the leader is the only radar, four Droids")
    void ablationKnowsDroids4() throws IOException {
        String b = Files.readString(Path.of("build-ablation.sh"));
        assertTrue(b.contains("droids4) version=\"${version}f4\"; family=(); droids=(HadurDroidB HadurDroidC HadurDroidD HadurDroidE) ;;"));
    }
}
