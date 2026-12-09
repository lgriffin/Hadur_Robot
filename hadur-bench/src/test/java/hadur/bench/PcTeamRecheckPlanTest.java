package hadur.bench;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** BENCH-364: the pc-team-recheck card (master against master without its team table and fitted aims, on the 18 teams they name) is complete before it reaches the PC. */
class PcTeamRecheckPlanTest {

    @Test
    @Tag("BENCH-364")
    @DisplayName("bb and tmnotable fight the 18 teams the shipped lines name at 24 seeds from 47500 at the live turn time, each paired with master, the gate reads nt against both baselines, and the read goes out as a results PR")
    void cardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-team-recheck.queue"));
        assertTrue(queue.startsWith("# battle: team\n"));
        String[] steps = {"trprep", "trbb", "trnt", "trgate", "trpr"};
        for (int i = 1; i < steps.length; i++) {
            int at = queue.indexOf("\n" + steps[i] + " ");
            assertTrue(at >= 0, steps[i]);
            int next = queue.indexOf("\ntr", at + 1);
            String body = queue.substring(at, next < 0 ? queue.length() : next);
            assertTrue(body.contains("after: " + steps[i - 1]), steps[i]);
            if (steps[i].equals("trbb") || steps[i].equals("trnt")) {
                assertTrue(body.contains("watch: battles=432"), steps[i]);
                for (String rule : List.of("stop: fails 10", "stop: stall 30m", "stop: skips 60 over 200")) {
                    assertTrue(body.contains(rule), steps[i] + " declares " + rule);
                }
            }
        }
        assertTrue(queue.contains("bash ./build-ablation.sh aa") && queue.contains("bash ./build-ablation.sh bb") && queue.contains("bash ./build-ablation.sh tmnotable"));
        assertFalse(queue.matches("(?s).*HadurTeam_3\\.\\d.*"), "no robot version is hard-coded");
        assertTrue(queue.contains("${T} gate --report ${OUT}/team-recheck-nt.md --control ${OUT}/team-recheck-bb.md --set plans/team-recheck-set.txt --seeds 24 --teams 47 --min-aps 0"));
        assertTrue(queue.contains("open_results_pr.sh claude/pc-team-recheck-results") && queue.contains("set ALERT = lgriffin"));
        for (String a : List.of("bb", "nt")) {
            String args = Files.readString(Path.of("plans/team-recheck-" + a + ".args"));
            assertTrue(args.contains("--team\ntrue\n--seeds\n24\n--seed-base\n47500\n--rounds\n12\n"), a);
            assertTrue(args.contains("--cpu-constant\nlive\n") && args.contains("--set\nplans/team-recheck-set.txt\n"), a);
            assertTrue(args.contains("--baseline\nbisect/hadur117.HadurTeam_@V@aa.jar\n"), a);
        }
        List<String> set = Files.readAllLines(Path.of("plans/team-recheck-set.txt"));
        assertTrue(set.stream().filter(l -> !l.startsWith("#") && !l.isBlank()).count() == 18, "the 14 table teams and 4 fitted-only teams");
        List<String> census = Files.readAllLines(Path.of("team-census46.txt"));
        for (String l : set) {
            if (!l.startsWith("#") && !l.isBlank()) assertTrue(census.contains(l), l + " is a census team");
        }
        String build = Files.readString(Path.of("build-ablation.sh"));
        assertTrue(build.contains("        tmnotable)\n") && build.contains("tmnofitted, tmnotable, tmnomomentum"), "the ablation exists and is listed");
    }
}
