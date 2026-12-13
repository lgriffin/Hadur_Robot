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

/** BENCH-417: master v BeepBoop truth logs on the robots the first Stage 0 read lacked, plus the chargers (plans/pc-stage0-ext.queue). */
class PcStage0ExtPlanTest {

    @Test
    @Tag("BENCH-417")
    @DisplayName("pc-stage0-ext: c and bb with truth logs on the extension panel, 6 seeds from 990000, live-match first, extract then a results PR")
    void stage0ExtensionCardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-stage0-ext.queue"));
        String arms = Files.readString(Path.of("plans/pc-stage0-ext.arms"));
        for (String a : List.of("c", "bb")) assertTrue(arms.contains("\n" + a + " | "), "arm " + a);
        assertTrue(!arms.contains("\naa | "), "two arms only");
        assertTrue(queue.contains("--set panel-stage0-ext.txt --seeds 6 --seed-base 990000 --arms plans/pc-stage0-ext.arms"));
        String scan = queue.lines().filter(l -> l.startsWith("scan |")).findFirst().orElse("");
        assertTrue(!scan.contains("--no-truth-log"), "the scan keeps truth logs");
        assertTrue(queue.contains("stop: skips 60 over 200 arms c"), "BeepBoop skips by design: watch arm c only");
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-stage0-ext.queue", queue), "BENCH-245 timing rule");
        assertTrue(queue.contains("  after: prep") && queue.contains("  after: livematch") && queue.contains("  after: scan") && queue.contains("  after: read"), "prep, scan, read, pr in a chain");
        assertTrue(queue.contains("tools/stage0_extract.py ${W}-scan ${OUT}/pc-stage0-ext --jobs 8 && gzip -c ${W}-scan/arms.tsv > ${OUT}/pc-stage0-ext-arms.tsv.gz"));
        String pr = queue.lines().filter(l -> l.startsWith("pr |")).findFirst().orElse("");
        assertTrue(pr.contains("open_results_pr.sh claude/pc-stage0-ext-results"));
        for (String f : List.of("livematch.md", "cells.tsv.gz", "miss.tsv.gz", "battles.tsv", "arms.tsv.gz")) assertTrue(pr.contains("pc-stage0-ext-" + f), "results PR lists " + f);
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
        List<String> panel = Files.readAllLines(Path.of("panel-stage0-ext.txt")).stream().filter(l -> !l.isBlank() && !l.startsWith("#")).toList();
        assertEquals(150, panel.size(), "139 target robots and 11 further chargers");
        assertEquals(14, panel.stream().filter(l -> l.contains("| charger |")).count() + 3, "the 14 chargers, 3 of them already in the target set");
        assertEquals(panel.size(), panel.stream().map(l -> l.split("\\|")[0].trim()).distinct().count(), "no robot twice");
        assertTrue(Files.exists(Path.of("tools/stage0_extract.py")));
    }
}
