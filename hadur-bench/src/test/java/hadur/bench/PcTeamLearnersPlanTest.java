package hadur.bench;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** BENCH-533: the learner-team break-off card (plans/pc-team-learners.queue), BREAK on six learner teams against master. */
class PcTeamLearnersPlanTest {

    @Test
    @Tag("BENCH-533")
    @DisplayName("tbl and aa against bb (master) on the six learner teams: 24 seeds from 4350000, 12 rounds, stop rules and a results PR")
    void cardIsComplete() throws IOException {
        String q = Files.readString(Path.of("plans/pc-team-learners.queue"));
        assertTrue(q.startsWith("# battle: team\n"), "a team card, outside the 1v1 live-match rule");
        assertTrue(q.contains("bash ./build-ablation.sh aa && bash ./build-ablation.sh bb && bash ./build-ablation.sh tmbrklrn"));
        assertTrue(Files.readString(Path.of("build-ablation.sh")).contains("        tmbrklrn)\n"));
        String screen = Files.readString(Path.of("plans/team-learners-screen.args"));
        assertTrue(screen.contains("--team\ntrue\n--seeds\n24\n--seed-base\n4350000\n--rounds\n12\n") && screen.contains("--set\nplans/team-learners-set.txt\n")
            && screen.contains("--robot\nhadur117.HadurTeam @V@@A@\n") && screen.contains("--baseline-robot\nhadur117.HadurTeam @V@bb\n"));
        for (String step : new String[] {"tltbl", "tlaa"}) {
            int at = q.indexOf("\n" + step + " | ");
            assertTrue(at > 0, step);
            int end = q.indexOf("\ntl", at + 1);
            String body = q.substring(at, end < 0 ? q.length() : end);
            assertTrue(body.contains("stop: fails 10") && body.contains("stop: stall 30m") && body.contains("stop: skips 500 over 200")
                && body.contains("  after: "), step);
        }
        assertTrue(q.contains("open_results_pr.sh claude/pc-team-learners-results") && q.contains("set ALERT = lgriffin"));
        assertTrue(q.contains("# Why it should win:"));
        String set = Files.readString(Path.of("plans/team-learners-set.txt"));
        assertTrue(set.contains("cz.libors.OgiTeam v1 | team-0 |") && set.contains("rz.AlephTeam 0.34 | team-4 |"));
    }
}
