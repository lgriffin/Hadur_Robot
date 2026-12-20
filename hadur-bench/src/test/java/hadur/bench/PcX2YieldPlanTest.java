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

/** BENCH-496: shield first, then the aim pair, on X2 (plans/pc-x2-yield.queue): c, its A/A copy and one line arm on one robot. */
class PcX2YieldPlanTest {

    @Test
    @Tag("BENCH-496")
    @DisplayName("pc-x2-yield: three arms, one robot x 24 seeds from 4260000, live-match first, per-robot reads v c and v A/A, a results PR")
    void x2YieldCardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-x2-yield.queue"));
        String arms = Files.readString(Path.of("plans/pc-x2-yield.arms"));
        for (String a : List.of("c", "aa", "py")) assertTrue(arms.contains("\n" + a + " | "), "arm " + a);
        assertTrue(queue.contains("--set panel-x2-yield.txt --seeds 24 --seed-base 4260000 --arms plans/pc-x2-yield.arms"));
        assertTrue(queue.contains("for a in py") && queue.contains("plans/x2yield-$a-lines.txt") && queue.contains("CONFIG_SUFFIX=q$a"));
        assertTrue(queue.contains("MOV_REF_YIELD(\"mov.ref-yield\"") && Files.exists(Path.of("../hadur-core/src/main/java/hadur117/core/shieldmode/Knob.java")), "prep checks master has REF-18");
        assertTrue(queue.contains("> ${W}/arms-paired.tsv") && queue.contains("pc-x2-yield-paired.txt") && queue.contains("n>=22"), "the read keeps only seeds finished in all three arms");
        assertTrue(queue.contains("multiarm.py ${W}/arms-paired.tsv --require-aa") && queue.contains("pc-x2-yield-skips.txt") && queue.contains("arms-$a-vc.tsv") && queue.contains("arms-$a-vaa.tsv"));
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-x2-yield.queue", queue), "BENCH-245 timing rule");
        assertTrue(queue.contains("  after: prep") && queue.contains("  after: livematch") && queue.contains("  after: scan") && queue.contains("  after: read"), "prep, scan, read, pr in a chain");
        assertTrue(queue.contains("open_results_pr.sh claude/pc-x2-yield-results"));
        String pr = queue.lines().filter(l -> l.startsWith("pr |")).findFirst().orElse("");
        assertTrue(pr.contains("pc-x2-yield-per-robot-py-vc.tsv") && pr.contains("pc-x2-yield-per-robot-py-vaa.tsv"), "results PR lists arm py");
        assertTrue(queue.contains("test -f bisect/hadur117.Hadur_${V}q$a.jar"), "prep checks the jar its suffix builds");
        assertTrue(arms.contains("bisect/hadur117.Hadur_3.26qpy.jar"), "arms file names the jar prep builds");
        assertTrue(queue.contains("  stop: skips 60 over 24\n") && queue.contains("  stop: skips 60 over 24 arms py"), "skip limits");
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
        long robots = Files.readString(Path.of("panel-x2-yield.txt")).lines().filter(l -> !l.isBlank() && !l.startsWith("#")).count();
        assertEquals(1, robots, "one robot");
        List<String> lines = Files.readAllLines(Path.of("plans/x2yield-py-lines.txt"));
        assertEquals(List.of("mov.ref=1,mov.ref-aim=1,mov.ref-yield=1 florent.XSeries.X2 0.17"), lines);
    }
}
