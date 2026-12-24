package hadur.bench;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** BENCH-545, BENCH-546: the two read-only team cards of the per-team plan (pc-team-forensics, pc-team-slowclock). */
class PcTeamReadCardsPlanTest {

    @Test
    @Tag("BENCH-545")
    @DisplayName("pc-team-forensics: the tmprof build on the 45 teams of the census, 6 seeds from 4400000, a read, a results PR")
    void forensicsCardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-team-forensics.queue"));
        String args = Files.readString(Path.of("plans/team-forensics-pr.args"));
        assertTrue(queue.contains("build-ablation.sh tmprof") && queue.contains("bisect/hadur117.HadurTeam_\"$V\"pr.jar"));
        assertTrue(args.contains("--seeds\n6\n--seed-base\n4400000\n--rounds\n12") && args.contains("--set\nteam-census46.txt"));
        assertTrue(queue.contains("watch: battles=270") && queue.contains("stop: fails 20") && queue.contains("stop: stall 30m"));
        assertTrue(queue.contains("tools/team_forensics.py") && queue.contains("tools/team_aimfit.py hadur117"));
        assertTrue(queue.contains("open_results_pr.sh claude/pc-team-forensics-results") && queue.contains("set ALERT = lgriffin"));
        assertTrue(queue.contains("  after: tfprep") && queue.contains("  after: tfrun") && queue.contains("  after: tfread"));
        long teams = Files.readAllLines(Path.of("team-census46.txt")).stream().filter(l -> !l.isBlank() && !l.startsWith("#")).count();
        assertEquals(45, teams, "45 teams x 6 seeds = 270 battles");
    }

    @Test
    @Tag("BENCH-546")
    @DisplayName("pc-team-slowclock: A/A copy at 3272413 and 900000 and a second copy as the band, 12 teams x 12 seeds, a results PR")
    void slowclockCardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-team-slowclock.queue"));
        assertTrue(Files.readString(Path.of("plans/team-slowclock-live.args")).contains("--cpu-constant\n3272413"));
        assertTrue(Files.readString(Path.of("plans/team-slowclock-slow.args")).contains("--cpu-constant\n900000"));
        assertTrue(Files.readString(Path.of("plans/team-slowclock-bb.args")).contains("HadurTeam_@V@bb.jar"));
        for (String a : new String[] {"live", "slow", "bb"}) {
            assertTrue(Files.readString(Path.of("plans/team-slowclock-" + a + ".args")).contains("--seeds\n12\n--seed-base\n4410000"), a);
        }
        assertTrue(queue.contains("tools/team_cpu.py --arm live=") && queue.contains("--arm slow=") && queue.contains("--arm bb="));
        assertTrue(queue.contains("open_results_pr.sh claude/pc-team-slowclock-results") && queue.contains("stop: fails 20"));
        long teams = Files.readAllLines(Path.of("plans/team-cpu-set.txt")).stream().filter(l -> !l.isBlank() && !l.startsWith("#")).count();
        assertEquals(12, teams);
    }
}
