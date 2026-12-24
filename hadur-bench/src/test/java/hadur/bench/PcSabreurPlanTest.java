package hadur.bench;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** BENCH-427: the timed charger escape out to 250 px (Sabreur) and 150 px (SabreuseNano) at 126 degrees on the two Sabreur nano rammers (plans/pc-sabreur.queue): c, its A/A copy and one RAM-29 arm. */
class PcSabreurPlanTest {

    @Test
    @Tag("BENCH-427")
    @DisplayName("pc-sabreur: three arms, one robot x 48 seeds from 972000, live-match first, per-robot reads v c and v A/A, a results PR")
    void sabreurCardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-sabreur.queue"));
        String arms = Files.readString(Path.of("plans/pc-sabreur.arms"));
        for (String a : List.of("c", "aa", "rs")) assertTrue(arms.contains("\n" + a + " | "), "arm " + a);
        assertTrue(queue.contains("--set panel-sabreur.txt --seeds 48 --seed-base 972000 --arms plans/pc-sabreur.arms"));
        assertTrue(queue.contains("for a in rs") && queue.contains("plans/sabreur-$a-lines.txt") && queue.contains("CONFIG_SUFFIX=q$a"));
        assertTrue(queue.contains("multiarm.py ${W}-scan/arms.tsv --require-aa") && queue.contains("arms-$a-vc.tsv") && queue.contains("arms-$a-vaa.tsv"));
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-sabreur.queue", queue), "BENCH-245 timing rule");
        assertTrue(queue.contains("  after: prep") && queue.contains("  after: livematch") && queue.contains("  after: scan") && queue.contains("  after: read"), "prep, scan, read, pr in a chain");
        assertTrue(queue.contains("open_results_pr.sh claude/pc-sabreur-results"));
        String pr = queue.lines().filter(l -> l.startsWith("pr |")).findFirst().orElse("");
        assertTrue(pr.contains("pc-sabreur-per-robot-rs-vc.tsv") && pr.contains("pc-sabreur-per-robot-rs-vaa.tsv") && pr.contains("antiram"), "results PR lists the arm and the hit-rate read");
        assertTrue(queue.contains("test -f bisect/hadur117.Hadur_${V}q$a.jar"), "prep checks the jar its suffix builds");
        assertTrue(arms.contains("bisect/hadur117.Hadur_3.27.1qrs.jar"), "arms file names the jar prep builds");
        assertTrue(queue.contains("arm_pair.py ${W}-scan/arms.tsv --candidate rs --baseline $b --robots Sabreur SabreuseNano") && pr.contains("pc-sabreur-pairs.md"), "paired intervals for the pass rule, published");
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
        long robots = Files.readString(Path.of("panel-sabreur.txt")).lines().filter(l -> !l.isBlank() && !l.startsWith("#")).count();
        assertEquals(2, robots, "two robots");
        List<String> lines = Files.readAllLines(Path.of("plans/sabreur-rs-lines.txt"));
        assertEquals(robots, lines.stream().filter(l -> l.startsWith("mov.ram-rule=4,mov.ram-pre=1,mov.ram-pre-range=")).count(), "one line per robot");
    }
}
