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

/** BENCH-365: the pc-team-anatomy card (master and OgiTeam on the whole team field at one setting, read three ways) is complete before it reaches the PC. */
class PcTeamAnatomyPlanTest {

    @Test
    @Tag("BENCH-365")
    @DisplayName("master fights the 45 census teams and OgiTeam the 44 without itself at the same 12 seeds from 47100 at the live turn time, three readers read both, and the read goes out as a results PR")
    void cardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-team-anatomy.queue"));
        assertTrue(queue.startsWith("# battle: team\n"));
        String[] steps = {"taprep", "tahad", "taogi", "taread", "tapr"};
        for (int i = 1; i < steps.length; i++) {
            int at = queue.indexOf("\n" + steps[i] + " ");
            assertTrue(at >= 0, steps[i]);
            int next = queue.indexOf("\nta", at + 1);
            String body = queue.substring(at, next < 0 ? queue.length() : next);
            assertTrue(body.contains("after: " + steps[i - 1]), steps[i]);
            if (steps[i].equals("tahad") || steps[i].equals("taogi")) {
                assertTrue(body.contains("watch: battles=" + (steps[i].equals("tahad") ? 540 : 528)) && body.contains(".args\" || test $? -eq 1"), steps[i]);
                for (String rule : List.of("stop: fails 20", "stop: stall 30m", "stop: skips 60 over 200")) {
                    assertTrue(body.contains(rule), steps[i] + " declares " + rule);
                }
            }
        }
        assertTrue(queue.contains("bash ./build-ablation.sh aa") && !queue.matches("(?s).*HadurTeam_3\\.\\d.*"));
        for (String tool : List.of("tools/team_tempo.py", "tools/team_gun.py", "tools/team_phases.py")) {
            assertTrue(queue.contains(tool) && Files.exists(Path.of(tool)), tool);
        }
        assertTrue(queue.contains("open_results_pr.sh claude/pc-team-anatomy-results") && queue.contains("set ALERT = lgriffin"));
        assertTrue(queue.contains("What the result decides"));
        for (String a : List.of("hadur", "ogi")) {
            String args = Files.readString(Path.of("plans/team-anatomy-" + a + ".args"));
            assertTrue(args.contains("--team\ntrue\n--seeds\n12\n--seed-base\n47100\n--rounds\n12\n"), a);
            assertTrue(args.contains("--cpu-constant\nlive\n") && !args.contains("--baseline"), a);
            assertTrue(args.contains("--out\nwork/team-anatomy-@V@-" + a + "\n"), a);
        }
        assertTrue(Files.readString(Path.of("plans/team-anatomy-ogi.args")).contains("--set\nplans/team-anatomy-set-ogi.txt\n"));
        assertTrue(Files.readString(Path.of("plans/team-anatomy-hadur.args")).contains("--set\nteam-census46.txt\n"));
        List<String> ogi = Files.readAllLines(Path.of("plans/team-anatomy-set-ogi.txt"));
        List<String> census = Files.readAllLines(Path.of("team-census46.txt"));
        long field = census.stream().filter(l -> !l.startsWith("#") && !l.isBlank()).count();
        assertTrue(field == 45, "45 census teams");
        assertTrue(ogi.stream().filter(l -> !l.startsWith("#") && !l.isBlank()).count() == field - 1, "the census without OgiTeam");
        assertFalse(ogi.stream().anyMatch(l -> l.startsWith("cz.libors.OgiTeam")), "Ogi is the subject there");
    }
}
