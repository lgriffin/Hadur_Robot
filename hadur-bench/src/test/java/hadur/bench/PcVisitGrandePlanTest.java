package hadur.bench;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.stream.Collectors;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** BENCH-654: the visit view (VISIT-1) on Grande 1.8 alone, one stage on 24 seeds (plans/pc-visit-grande.queue). */
class PcVisitGrandePlanTest {

    private static List<String> rows(String file) throws IOException {
        return Files.readAllLines(Path.of(file)).stream().filter(l -> !l.isBlank() && !l.startsWith("#")).collect(Collectors.toList());
    }

    @Test
    @Tag("BENCH-654")
    @DisplayName("pc-visit-grande: the visit line on Grande on 24 seeds v c and v A/A, a skip stop on the line arm, the 95% low ends read against both controls")
    void cardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-visit-grande.queue"));
        String arms = Files.readString(Path.of("plans/pc-visit-grande.arms"));
        for (String a : List.of("c", "aa", "vg")) assertTrue(arms.contains("\n" + a + " | "), "arm " + a);
        assertTrue(arms.contains("bisect/hadur117.Hadur_3.27.4vg.jar"), "arms file names the jar prep builds");
        assertTrue(queue.contains("--set panel-visit-grande.txt --seeds 24 --seed-base 4990000 --arms plans/pc-visit-grande.arms --out ${W}-scan"), "24 fresh seeds");
        assertTrue(queue.contains("CONFIG=plans/visit-grande-lines.txt CONFIG_SUFFIX=vg bash ./build-ablation.sh cfglist") && queue.contains("test -f bisect/hadur117.Hadur_${V}vg.jar"),
            "prep builds the line arm from the lines file");
        assertTrue(queue.contains("multiarm.py ${W}-scan/arms.tsv --require-aa") && queue.contains("host_level.py ${W}-scan --control c"));
        assertTrue(queue.contains("hold_read.py ${W}-scan/arms.tsv --arm vg --control c --copy aa --max-skips 60 --out ${OUT}/pc-visit-grande-hold.md"), "both low ends are read");
        assertTrue(queue.contains("verdict.py ${OUT}/pc-visit-grande-hold.md ${OUT}/pc-visit-grande-host.md"), "a hold the host check rejects is not published as held");
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-visit-grande.queue", queue), "BENCH-245 timing rule");
        for (String after : List.of("prep", "livematch", "scan", "read")) assertTrue(queue.contains("  after: " + after), "chain after " + after);
        assertTrue(queue.contains("open_results_pr.sh claude/pc-visit-grande-results"));
        assertEquals(1, queue.split("  stop: skips 60 over 24 arms vg", -1).length - 1, "a skip stop on the line arm alone");
        assertTrue(queue.contains("Why it could win, and the odds") && queue.contains("set ALERT = lgriffin"));
        assertTrue(queue.contains("if (n[a] < 22) exit 1") && queue.contains("want=$((3 * N))"), "22 of 24 battles in each cell");

        List<String> panel = rows("panel-visit-grande.txt");
        List<String> lines = rows("plans/visit-grande-lines.txt");
        assertEquals(List.of("legrande.Grande 1.8 | learner | legrande.Grande_1.8.jar"), panel, "Grande alone");
        assertEquals(List.of("mov.visit=0.5 legrande.Grande 1.8"), lines, "the visit view at share 0.5 on the panel's robot");
    }
}
