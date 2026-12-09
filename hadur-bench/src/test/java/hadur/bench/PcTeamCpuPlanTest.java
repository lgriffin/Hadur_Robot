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

/** BENCH-363: the pc-team-cpu card (master and OgiTeam at three turn times on twelve teams) is complete before it reaches the PC. */
class PcTeamCpuPlanTest {

    @Test
    @Tag("BENCH-363")
    @DisplayName("master and its A/A copy fight twelve teams at auto, then master at live and 2660000 ns and OgiTeam at auto and live on the same 12 seeds from 47000, team_cpu.py reads them, and the read goes out as a results PR")
    void cardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-team-cpu.queue"));
        assertTrue(queue.startsWith("# battle: team\n"), "a team card, outside the 1v1 live-match rule");
        String[] steps = {"tcprep", "tcpc", "tcbb", "tclive", "tcclient", "tcogipc", "tcogilive", "tcread", "tcpr"};
        for (int i = 1; i < steps.length; i++) {
            int at = queue.indexOf("\n" + steps[i] + " ");
            assertTrue(at >= 0, steps[i]);
            int next = queue.indexOf("\ntc", at + 1);
            String body = queue.substring(at, next < 0 ? queue.length() : next);
            assertTrue(body.contains("after: " + steps[i - 1]), steps[i]);
            if (i >= 1 && i <= 6) {
                assertTrue(body.contains("watch: battles=") && body.contains(".args\" || test $? -eq 1"), steps[i]);
                assertTrue(body.contains("stop: fails 20") && body.contains("stop: stall 30m"), steps[i]);
                assertFalse(body.contains("stop: skips"), steps[i] + ": the skips are the measurement");
            }
        }
        assertTrue(queue.contains("<robot.release>") && !queue.matches("(?s).*HadurTeam_3\\.\\d.*"), "the version comes from the pom");
        assertTrue(queue.contains("bash ./build-ablation.sh aa"));
        assertTrue(queue.contains("tools/team_cpu.py --arm pc=") && queue.contains("--ref pc") && queue.contains("--ref ogipc"));
        assertTrue(queue.contains("open_results_pr.sh claude/pc-team-cpu-results") && queue.contains("set ALERT = lgriffin"));
        assertTrue(queue.contains("What the result decides"));
        String[][] arms = {{"pc", "auto", "plans/team-cpu-set.txt"}, {"bb", "auto", "plans/team-cpu-set.txt"}, {"live", "live", "plans/team-cpu-set.txt"},
            {"client", "2660000", "plans/team-cpu-set.txt"}, {"ogipc", "auto", "plans/team-cpu-set-ogi.txt"},
            {"ogilive", "live", "plans/team-cpu-set-ogi.txt"}};
        for (String[] a : arms) {
            String args = Files.readString(Path.of("plans/team-cpu-" + a[0] + ".args"));
            assertTrue(args.contains("--team\ntrue\n--seeds\n12\n--seed-base\n47000\n--rounds\n12\n"), a[0]);
            assertTrue(args.contains("--cpu-constant\n" + a[1] + "\n"), a[0]);
            assertTrue(args.contains("--set\n" + a[2] + "\n"), a[0]);
            assertFalse(args.contains("--baseline"), a[0]);
            assertTrue(args.contains("--out\nwork/team-cpu-@V@-" + a[0] + "\n"), a[0]);
        }
        assertTrue(Files.readString(Path.of("plans/team-cpu-ogipc.args")).contains("--member\ncz.libors.Ogi\n"));
        List<String> set = Files.readAllLines(Path.of("plans/team-cpu-set.txt"));
        List<String> ogi = Files.readAllLines(Path.of("plans/team-cpu-set-ogi.txt"));
        assertTrue(set.stream().filter(l -> !l.startsWith("#") && !l.isBlank()).count() == 12, "twelve teams");
        assertTrue(ogi.stream().filter(l -> !l.startsWith("#") && !l.isBlank()).count() == 11, "eleven without OgiTeam");
        assertFalse(ogi.stream().anyMatch(l -> l.startsWith("cz.libors.OgiTeam")), "Ogi is the subject there");
        List<String> census = Files.readAllLines(Path.of("team-census46.txt"));
        for (String l : set) {
            if (!l.startsWith("#") && !l.isBlank()) assertTrue(census.contains(l), l + " is a census team");
        }
        assertTrue(Files.exists(Path.of("tools/team_cpu.py")));
    }
}
