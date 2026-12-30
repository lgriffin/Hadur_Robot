package hadur.bench;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** BENCH-640: the opening power floor card, TMODE-80 on AlephTeam (plans/pc-team-open.queue). */
class PcTeamOpenPlanTest {

    @Test
    @Tag("BENCH-640")
    @DisplayName("oa and aa against bb (master) on AlephTeam: 120 seeds from 4660000, 12 rounds, live turn time, stop rules, a gate and a results PR")
    void cardIsComplete() throws IOException {
        String q = Files.readString(Path.of("plans/pc-team-open.queue"));
        assertTrue(q.startsWith("# battle: team\n"), "a team card, outside the 1v1 live-match rule");
        assertTrue(q.contains("bash ./build-ablation.sh aa && bash ./build-ablation.sh bb && bash ./build-ablation.sh tmopenaleph"));
        String screen = Files.readString(Path.of("plans/team-open-screen.args"));
        assertTrue(screen.contains("--team\ntrue\n--seeds\n120\n--seed-base\n4660000\n--rounds\n12\n")
            && screen.contains("--cpu-constant\nlive\n") && screen.contains("--set\nplans/team-open-set.txt\n")
            && screen.contains("--robot\nhadur117.HadurTeam @V@@A@\n") && screen.contains("--baseline-robot\nhadur117.HadurTeam @V@bb\n"));
        for (String step : new String[] {"tooa", "toaa"}) {
            int at = q.indexOf("\n" + step + " | ");
            assertTrue(at > 0, step);
            int end = q.indexOf("\nto", at + 1);
            String body = q.substring(at, end < 0 ? q.length() : end);
            assertTrue(body.contains("stop: fails 10") && body.contains("stop: stall 30m") && body.contains("stop: skips 60 over 200")
                && body.contains("  after: "), step);
        }
        assertTrue(q.contains("--control ${OUT}/team-open-aa.md") && q.contains("--seeds 120 --teams 47"));
        assertTrue(q.contains("open_results_pr.sh claude/pc-team-open-results") && q.contains("set ALERT = lgriffin"));
        assertTrue(q.contains("# Why again") && q.contains("# Target:") && q.contains("# Pass bar, declared before the run:"));
        String set = Files.readString(Path.of("plans/team-open-set.txt"));
        assertTrue(set.contains("\nrz.AlephTeam 0.34 | ") && !set.contains("OgiTeam"));
    }

    @Test
    @Tag("BENCH-640")
    @DisplayName("tmopenaleph turns TMODE-80's Aleph switch on and edits nothing else")
    void ablationTurnsTheSwitchOn() throws IOException {
        String b = Files.readString(Path.of("build-ablation.sh"));
        int at = b.indexOf("        tmopenaleph)\n");
        assertTrue(at > 0, "tmopenaleph");
        String arm = b.substring(at, b.indexOf(";;", at));
        assertTrue(arm.contains("OPEN_POWER_ALEPH_ON = false;") && arm.contains("OPEN_POWER_ALEPH_ON = true;"));
        assertTrue(arm.indexOf("edit ") == arm.lastIndexOf("edit "), "one edit");
    }
}
