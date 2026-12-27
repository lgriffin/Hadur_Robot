package hadur.bench;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** BENCH-592: the pooled guess-factor card on OgiTeam (plans/pc-team-poolgf.queue). */
class PcTeamPoolGfPlanTest {

    @Test
    @Tag("BENCH-592")
    @DisplayName("pg and aa against bb (master) on OgiTeam: 36 seeds from 4640000, 12 rounds, live turn time, stop rules, a gate and a results PR")
    void cardIsComplete() throws IOException {
        String q = Files.readString(Path.of("plans/pc-team-poolgf.queue"));
        assertTrue(q.startsWith("# battle: team\n"), "a team card, outside the 1v1 live-match rule");
        assertTrue(q.contains("bash ./build-ablation.sh aa && bash ./build-ablation.sh bb && bash ./build-ablation.sh tmpoolgf"));
        String screen = Files.readString(Path.of("plans/team-poolgf-screen.args"));
        assertTrue(screen.contains("--team\ntrue\n--seeds\n36\n--seed-base\n4640000\n--rounds\n12\n")
            && screen.contains("--cpu-constant\nlive\n") && screen.contains("--set\nplans/team-poolgf-set.txt\n")
            && screen.contains("--robot\nhadur117.HadurTeam @V@@A@\n") && screen.contains("--baseline-robot\nhadur117.HadurTeam @V@bb\n"));
        for (String step : new String[] {"tppg", "tpaa"}) {
            int at = q.indexOf("\n" + step + " | ");
            assertTrue(at > 0, step);
            int end = q.indexOf("\ntp", at + 1);
            String body = q.substring(at, end < 0 ? q.length() : end);
            assertTrue(body.contains("stop: fails 10") && body.contains("stop: stall 30m") && body.contains("stop: skips 60 over 200")
                && body.contains("  after: "), step);
        }
        assertTrue(q.contains("--control ${OUT}/team-poolgf-aa.md") && q.contains("--seeds 36 --teams 47"));
        assertTrue(q.contains("open_results_pr.sh claude/pc-team-poolgf-results") && q.contains("set ALERT = lgriffin"));
        assertTrue(q.contains("# Diagnosed cause:") && q.contains("# Targets:") && q.contains("# Why it should win:"));
        String set = Files.readString(Path.of("plans/team-poolgf-set.txt"));
        for (String team : new String[] {"cz.libors.OgiTeam v1"}) {
            assertTrue(set.contains("\n" + team + " | "), team);
        }
    }

    @Test
    @Tag("BENCH-592")
    @DisplayName("tmpoolgf flips POOL_GF_ON and edits nothing else")
    void ablationFlipsTheSwitch() throws IOException {
        String b = Files.readString(Path.of("build-ablation.sh"));
        int at = b.indexOf("        tmpoolgf)\n");
        assertTrue(at > 0, "tmpoolgf");
        String arm = b.substring(at, b.indexOf(";;", at));
        assertTrue(arm.contains("POOL_GF_ON = false;") && arm.contains("POOL_GF_ON = true;"));
        assertTrue(arm.indexOf("edit ") == arm.lastIndexOf("edit "), "one edit");
    }
}
