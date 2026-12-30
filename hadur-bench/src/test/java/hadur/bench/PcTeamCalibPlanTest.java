package hadur.bench;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** BENCH-560: the calibrated-profile card, TMODE-76 on the learner teams (plans/pc-team-calib.queue). */
class PcTeamCalibPlanTest {

    @Test
    @Tag("BENCH-560")
    @DisplayName("ca and aa against bb (master) on the six learner teams: 48 seeds from 4500000, 12 rounds, live turn time, stop rules, a gate and a results PR")
    void cardIsComplete() throws IOException {
        String q = Files.readString(Path.of("plans/pc-team-calib.queue"));
        assertTrue(q.startsWith("# battle: team\n"), "a team card, outside the 1v1 live-match rule");
        assertTrue(q.contains("bash ./build-ablation.sh aa && bash ./build-ablation.sh bb && bash ./build-ablation.sh tmcalib"));
        String screen = Files.readString(Path.of("plans/team-calib-screen.args"));
        assertTrue(screen.contains("--team\ntrue\n--seeds\n48\n--seed-base\n4500000\n--rounds\n12\n")
            && screen.contains("--cpu-constant\nlive\n") && screen.contains("--set\nplans/team-calib-set.txt\n")
            && screen.contains("--robot\nhadur117.HadurTeam @V@@A@\n") && screen.contains("--baseline-robot\nhadur117.HadurTeam @V@bb\n"));
        for (String step : new String[] {"tcca", "tcaa"}) {
            int at = q.indexOf("\n" + step + " | ");
            assertTrue(at > 0, step);
            int end = q.indexOf("\ntc", at + 1);
            String body = q.substring(at, end < 0 ? q.length() : end);
            assertTrue(body.contains("stop: fails 10") && body.contains("stop: stall 30m") && body.contains("stop: skips 60 over 200")
                && body.contains("  after: "), step);
        }
        assertTrue(q.contains("--control ${OUT}/team-calib-aa.md") && q.contains("--seeds 48 --teams 47"));
        assertTrue(q.contains("open_results_pr.sh claude/pc-team-calib-results") && q.contains("set ALERT = lgriffin"));
        assertTrue(q.contains("# Diagnosed cause:") && q.contains("# Targets:") && q.contains("# Why it should win:"));
        String set = Files.readString(Path.of("plans/team-calib-set.txt"));
        for (String team : new String[] {"cz.libors.OgiTeam v1", "mn.CombatTeam 3.25.0", "cb.fire.FirestarterTeam 2.0", "abc.ShadowTeam 3.83", "rz.AlephTeam 0.34", "florent.XSeries.Xmen 0.9"}) {
            assertTrue(set.contains("\n" + team + " | "), team);
        }
    }

    @Test
    @Tag("BENCH-560")
    @DisplayName("tmcalib turns TMODE-76's switch on and edits nothing else")
    void ablationTurnsTheSwitchOn() throws IOException {
        String b = Files.readString(Path.of("build-ablation.sh"));
        int at = b.indexOf("        tmcalib)\n");
        assertTrue(at > 0, "tmcalib");
        String arm = b.substring(at, b.indexOf(";;", at));
        assertTrue(arm.contains("CALIB_ON = false;") && arm.contains("CALIB_ON = true;"));
        assertTrue(arm.indexOf("edit ") == arm.lastIndexOf("edit "), "one edit");
    }
}
