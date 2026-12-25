package hadur.bench;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** BENCH-561: the formula-gun card, the dodge always on with fitted aims (plans/pc-team-formula.queue). */
class PcTeamFormulaPlanTest {

    @Test
    @Tag("BENCH-561")
    @DisplayName("fm and aa against bb (master) on the four formula-gun teams: 48 seeds from 4600000, 12 rounds, live turn time, stop rules, a gate and a results PR")
    void cardIsComplete() throws IOException {
        String q = Files.readString(Path.of("plans/pc-team-formula.queue"));
        assertTrue(q.startsWith("# battle: team\n"), "a team card, outside the 1v1 live-match rule");
        assertTrue(q.contains("bash ./build-ablation.sh aa && bash ./build-ablation.sh bb && bash ./build-ablation.sh tmform"));
        String screen = Files.readString(Path.of("plans/team-formula-screen.args"));
        assertTrue(screen.contains("--team\ntrue\n--seeds\n48\n--seed-base\n4600000\n--rounds\n12\n")
            && screen.contains("--cpu-constant\nlive\n") && screen.contains("--set\nplans/team-formula-set.txt\n")
            && screen.contains("--robot\nhadur117.HadurTeam @V@@A@\n") && screen.contains("--baseline-robot\nhadur117.HadurTeam @V@bb\n"));
        for (String step : new String[] {"tffm", "tfaa"}) {
            int at = q.indexOf("\n" + step + " | ");
            assertTrue(at > 0, step);
            int end = q.indexOf("\ntf", at + 1);
            String body = q.substring(at, end < 0 ? q.length() : end);
            assertTrue(body.contains("stop: fails 10") && body.contains("stop: stall 30m") && body.contains("stop: skips 60 over 200")
                && body.contains("  after: "), step);
        }
        assertTrue(q.contains("--control ${OUT}/team-formula-aa.md") && q.contains("--seeds 48 --teams 47"));
        assertTrue(q.contains("open_results_pr.sh claude/pc-team-formula-results") && q.contains("set ALERT = lgriffin"));
        assertTrue(q.contains("# Diagnosed cause:") && q.contains("# Targets:") && q.contains("# Why it should win:"));
        String set = Files.readString(Path.of("plans/team-formula-set.txt"));
        for (String team : new String[] {"ustimaw.NightmareTeam 3.3", "mn.nano.perceptual.ImpactTeam 1.3.0", "amz.TeamDeathTeam 1", "lxx.ConceptATeam 0.8"}) {
            assertTrue(set.contains("\n" + team + " | "), team);
        }
    }

    @Test
    @Tag("BENCH-561")
    @DisplayName("tmform gives the droid and ImpactTeam the dodge and every target class a fitted aim")
    void ablationNamesEveryClass() throws IOException {
        String b = Files.readString(Path.of("build-ablation.sh"));
        int at = b.indexOf("        tmform)\n");
        assertTrue(at > 0, "tmform");
        String arm = b.substring(at, b.indexOf(";;", at));
        for (String c : new String[] {"ustimaw.Nightmare", "ustimaw.NigitmareDroid", "mn.nano.perceptual.Impact", "amz.TeamDeath", "lxx.ConceptA"}) {
            assertTrue(arm.contains("t.put(\"" + c + "\", new FittedAim("), c);
        }
        assertTrue(arm.contains("Mode\\.DODGE"));
    }
}
