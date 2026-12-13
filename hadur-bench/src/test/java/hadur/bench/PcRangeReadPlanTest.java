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

/** BENCH-420: master, its A/A copy and BeepBoop played whole with truth logs on the 192 target robots, reduced to range tables (plans/pc-range-read.queue). */
class PcRangeReadPlanTest {

    @Test
    @Tag("BENCH-420")
    @DisplayName("pc-range-read: c, aa and bb with truth logs on the 192-robot panel, 12 seeds from 1100000, live-match first, range_read then a results PR")
    void rangeReadCardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-range-read.queue"));
        String arms = Files.readString(Path.of("plans/pc-range-read.arms"));
        for (String a : List.of("c", "aa", "bb")) assertTrue(arms.contains("\n" + a + " | "), "arm " + a);
        assertTrue(queue.contains("--set panel-range-read.txt --seeds 12 --seed-base 1100000 --arms plans/pc-range-read.arms"));
        String scan = queue.lines().filter(l -> l.startsWith("scan |")).findFirst().orElse("");
        assertTrue(!scan.contains("--no-truth-log"), "the scan keeps truth logs");
        assertTrue(queue.contains("stop: skips 60 over 200 arms c"), "BeepBoop skips by design: watch arm c only");
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-range-read.queue", queue), "BENCH-245 timing rule");
        assertTrue(queue.contains("bash ./build-ablation.sh aa && test -f bisect/hadur117.Hadur_${V}aa.jar"), "the A/A jar is built and checked in prep");
        assertTrue(queue.contains("  after: prep") && queue.contains("  after: livematch") && queue.contains("  after: scan") && queue.contains("  after: read") && queue.contains("  after: pr"), "prep, scan, read, pr, clean in a chain");
        assertTrue(queue.contains("tools/range_read.py ${W}-scan ${OUT}/pc-range-read --jobs 8 --arms c,aa,bb"));
        String pr = queue.lines().filter(l -> l.startsWith("pr |")).findFirst().orElse("");
        assertTrue(pr.contains("open_results_pr.sh claude/pc-range-read-results"));
        for (String f : List.of("livematch.md", "occ.tsv.gz", "bullets.tsv.gz", "rounds.tsv", "battles.tsv", "arms.tsv.gz")) assertTrue(pr.contains("pc-range-read-" + f), "results PR lists " + f);
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
        List<String> panel = Files.readAllLines(Path.of("panel-range-read.txt")).stream().filter(l -> !l.isBlank() && !l.startsWith("#")).toList();
        assertEquals(192, panel.size(), "the 192-robot danger target set");
        assertEquals(panel.size(), panel.stream().map(l -> l.split("\\|")[0].trim()).distinct().count(), "no robot twice");
        assertTrue(Files.exists(Path.of("tools/range_read.py")) && Files.exists(Path.of("tools/bullet_outcomes.py")));
    }
}
