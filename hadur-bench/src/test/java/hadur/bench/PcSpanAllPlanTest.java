package hadur.bench;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashSet;
import java.util.List;
import java.util.stream.Collectors;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** BENCH-658: the span gun (GUN-63) on every robot whose line carried the removed play, pooled and per robot (plans/pc-span-all.queue). */
class PcSpanAllPlanTest {

    @Test
    @Tag("BENCH-658")
    @DisplayName("pc-span-all: gun.span=1 on the 298-robot panel v c and v A/A on 6 fresh seeds, the pooled read with the copy in its band, both low ends per robot, a skip stop on the gun arm")
    void cardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-span-all.queue"));
        String arms = Files.readString(Path.of("plans/pc-span-all.arms"));
        for (String a : List.of("c", "aa", "sp")) assertTrue(arms.contains("\n" + a + " | "), "arm " + a);
        assertTrue(arms.contains("bisect/hadur117.Hadur_3.27.3sp.jar"), "arms file names the jar prep builds");
        assertTrue(queue.contains("--set panel-span-all.txt --seeds 6 --seed-base 5210000 --arms plans/pc-span-all.arms --out ${W}-scan"), "6 fresh seeds");
        assertTrue(queue.contains("python3 tools/sweep_cfg.py panel-span-all.txt \"gun.span=1\" ${W}/cfg-sp.txt && CONFIG=${W}/cfg-sp.txt CONFIG_SUFFIX=sp bash ./build-ablation.sh cfglist")
                && queue.contains("test -f bisect/hadur117.Hadur_${V}sp.jar"), "prep lays the switch on every panel robot and checks the jar");
        assertTrue(queue.contains("multiarm.py ${W}-scan/arms.tsv --require-aa") && queue.contains("host_level.py ${W}-scan --control c"));
        assertTrue(queue.contains("hold_read.py ${W}-scan/arms.tsv --arm sp --control c --copy aa --max-skips 60 --out ${OUT}/pc-span-all-hold.md"), "both low ends are read");
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-span-all.queue", queue), "BENCH-245 timing rule");
        for (String after : List.of("prep", "livematch", "scan", "read")) assertTrue(queue.contains("  after: " + after), "chain after " + after);
        assertTrue(queue.contains("open_results_pr.sh claude/pc-span-all-results"));
        assertEquals(1, queue.split("  stop: skips 60 over 24 arms sp", -1).length - 1, "a skip stop on the gun arm alone");
        assertTrue(queue.contains("Why it could win, and the odds") && queue.contains("set ALERT = lgriffin"));
        assertTrue(queue.contains("by luck alone"), "the chance count is stated");
        assertTrue(queue.contains("if (n[a] < 5) exit 1") && queue.contains("want=$((3 * N))"), "5 of 6 battles in each cell");

        List<String> panel = Files.readAllLines(Path.of("panel-span-all.txt")).stream()
            .filter(l -> !l.isBlank() && !l.startsWith("#")).map(l -> l.substring(0, l.indexOf(" | "))).collect(Collectors.toList());
        assertEquals(298, panel.size());
        assertEquals(298, new HashSet<>(panel).size(), "no robot twice");
        List<String> census = Files.readAllLines(Path.of("census-live.txt"));
        for (String name : panel) assertTrue(census.stream().anyMatch(l -> l.startsWith(name + " | ")), "in the live census: " + name);
    }
}
