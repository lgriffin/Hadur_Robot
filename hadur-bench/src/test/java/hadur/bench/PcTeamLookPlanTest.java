package hadur.bench;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** BENCH-575: the look-ahead card, TMODE-79 on the five leading teams (plans/pc-team-look.queue). */
class PcTeamLookPlanTest {

    @Test
    @Tag("BENCH-575")
    @DisplayName("lk and aa against bb (master) on the five leading teams: 36 seeds from 4620000, 12 rounds, live turn time, stop rules, a gate and a results PR")
    void cardIsComplete() throws IOException {
        String q = Files.readString(Path.of("plans/pc-team-look.queue"));
        assertTrue(q.startsWith("# battle: team\n"), "a team card, outside the 1v1 live-match rule");
        assertTrue(q.contains("bash ./build-ablation.sh aa && bash ./build-ablation.sh bb && bash ./build-ablation.sh tmlook"));
        String screen = Files.readString(Path.of("plans/team-look-screen.args"));
        assertTrue(screen.contains("--team\ntrue\n--seeds\n36\n--seed-base\n4620000\n--rounds\n12\n")
            && screen.contains("--cpu-constant\nlive\n") && screen.contains("--set\nplans/team-look-set.txt\n")
            && screen.contains("--robot\nhadur117.HadurTeam @V@@A@\n") && screen.contains("--baseline-robot\nhadur117.HadurTeam @V@bb\n"));
        for (String step : new String[] {"tllk", "tlaa"}) {
            int at = q.indexOf("\n" + step + " | ");
            assertTrue(at > 0, step);
            int end = q.indexOf("\ntl", at + 1);
            String body = q.substring(at, end < 0 ? q.length() : end);
            assertTrue(body.contains("stop: fails 10") && body.contains("stop: stall 30m") && body.contains("stop: skips 60 over 200")
                && body.contains("  after: "), step);
        }
        assertTrue(q.contains("--control ${OUT}/team-look-aa.md") && q.contains("--seeds 36 --teams 47"));
        assertTrue(q.contains("open_results_pr.sh claude/pc-team-look-results") && q.contains("set ALERT = lgriffin"));
        assertTrue(q.contains("# Diagnosed cause:") && q.contains("# Targets:") && q.contains("# Why it should win:"));
        String set = Files.readString(Path.of("plans/team-look-set.txt"));
        for (String team : new String[] {"cz.libors.OgiTeam v1", "mn.CombatTeam 3.25.0", "cb.fire.FirestarterTeam 2.0", "abc.ShadowTeam 3.83", "rz.AlephTeam 0.34"}) {
            assertTrue(set.contains("\n" + team + " | "), team);
        }
    }

    @Test
    @Tag("BENCH-575")
    @DisplayName("tmlook turns TMODE-79's switch on and edits nothing else")
    void ablationTurnsTheSwitchOn() throws IOException {
        String b = Files.readString(Path.of("build-ablation.sh"));
        int at = b.indexOf("        tmlook)\n");
        assertTrue(at > 0, "tmlook");
        String arm = b.substring(at, b.indexOf(";;", at));
        assertTrue(arm.contains("LOOK_AHEAD = false;") && arm.contains("LOOK_AHEAD = true;"));
        assertTrue(arm.indexOf("edit ") == arm.lastIndexOf("edit "), "one edit");
    }
}
