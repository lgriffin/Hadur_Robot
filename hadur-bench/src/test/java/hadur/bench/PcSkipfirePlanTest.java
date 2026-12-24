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

/** BENCH-428: shd.skip-fire=1 at a 1.5M turn time on nine shield robots (plans/pc-skipfire.queue): c, its A/A copy and one knob arm. */
class PcSkipfirePlanTest {

    @Test
    @Tag("BENCH-428")
    @DisplayName("pc-skipfire: three arms, nine robots x 48 seeds from 976000, live-match first, per-robot reads v c and v A/A, a results PR")
    void skipfireCardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-skipfire.queue"));
        String arms = Files.readString(Path.of("plans/pc-skipfire.arms"));
        for (String a : List.of("c", "aa", "sf")) assertTrue(arms.contains("\n" + a + " | "), "arm " + a);
        assertTrue(queue.contains("--set panel-skipfire.txt --seeds 48 --seed-base 976000 --arms plans/pc-skipfire.arms"));
        assertTrue(queue.contains("for a in sf") && queue.contains("plans/skipfire-$a-lines.txt") && queue.contains("CONFIG_SUFFIX=q$a"));
        assertTrue(queue.contains("multiarm.py ${W}-scan/arms.tsv --require-aa") && queue.contains("arms-$a-vc.tsv") && queue.contains("arms-$a-vaa.tsv"));
        assertTrue(queue.contains("--cpu-constant 1500000 --no-truth-log --set panel-skipfire.txt") && queue.contains("\nlivematch | ./bench-top20.sh ${C} --cpu-constant live"), "scan at the tight constant on purpose, live-match check at live");
        assertTrue(queue.contains("  after: prep") && queue.contains("  after: livematch") && queue.contains("  after: scan") && queue.contains("  after: read"), "prep, scan, read, pr in a chain");
        assertTrue(queue.contains("open_results_pr.sh claude/pc-skipfire-results"));
        String pr = queue.lines().filter(l -> l.startsWith("pr |")).findFirst().orElse("");
        assertTrue(pr.contains("pc-skipfire-per-robot-sf-vc.tsv") && pr.contains("pc-skipfire-per-robot-sf-vaa.tsv"), "results PR lists the arm and the hit-rate read");
        assertTrue(queue.contains("test -f bisect/hadur117.Hadur_${V}q$a.jar"), "prep checks the jar its suffix builds");
        assertTrue(arms.contains("bisect/hadur117.Hadur_3.27.1qsf.jar"), "arms file names the jar prep builds");
        assertTrue(queue.contains("arm_pair.py ${W}-scan/arms.tsv --candidate sf --baseline $b --robots R2d2 Pantheist Fuatisha MatchupWS Chiva Exupery Warlord Entangled Mjolnir") && pr.contains("pc-skipfire-pairs.md"), "paired intervals for the pass rule, published");
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
        long robots = Files.readString(Path.of("panel-skipfire.txt")).lines().filter(l -> !l.isBlank() && !l.startsWith("#")).count();
        assertEquals(9, robots, "nine robots");
        List<String> lines = Files.readAllLines(Path.of("plans/skipfire-sf-lines.txt"));
        assertEquals(robots, lines.stream().filter(l -> l.startsWith("shd.skip-fire=1 ")).count(), "one line per robot");
    }
}
