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

/** BENCH-671: the path mover with the wall rule as one group line on 75 robots with no line, 16 seeds (plans/pc-wall-group.queue). */
class PcWallGroupPlanTest {

    private static List<String> rows(String file) throws IOException {
        return Files.readAllLines(Path.of(file)).stream().filter(l -> !l.isBlank() && !l.startsWith("#")).collect(Collectors.toList());
    }

    @Test
    @Tag("BENCH-671")
    @DisplayName("pc-wall-group: one group line on every panel robot v c and A/A, 16 seeds, a skip stop on the line arm, the group read and the left-out rule fixed in the card")
    void cardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-wall-group.queue"));
        String arms = "\n" + Files.readString(Path.of("plans/pc-wall-group.arms"));
        for (String a : List.of("c", "aa", "wg")) assertTrue(arms.contains("\n" + a + " | ") && arms.contains("bisect/hadur117.Hadur_3.27.3" + (a.equals("c") ? "" : a) + ".jar"), "arm " + a);
        assertTrue(queue.contains("set LINE = mov.bank=1,mov.engine=2,mov.heat-wave=4,mov.shape=1,mov.shape-far=560,gun.span=3,mov.crowd-copy=4,mov.search=1\n"), "the line is set in one place");
        assertTrue(queue.contains("grep -q \"MOV_SEARCH\"") && queue.contains("sweep_cfg.py panel-wall-group.txt \"${LINE}\" ${W}/cfg-wg.txt && python3 tools/wall_group.py check panel-wall-group.txt ${W}/cfg-wg.txt && CONFIG=${W}/cfg-wg.txt CONFIG_SUFFIX=wg bash ./build-ablation.sh cfglist > ${W}/build-wg.log 2>&1 && ! grep -q \"would be dropped\" ${W}/build-wg.log && test -f bisect/hadur117.Hadur_${V}wg.jar"), "prep checks, builds the line jar and stops on a key the code does not know");
        assertTrue(queue.contains("--set panel-wall-group.txt --seeds 16 --seed-base 5440000 --arms plans/pc-wall-group.arms --out ${W}-scan"), "16 seeds outside the cloud tests");
        assertTrue(queue.contains("read | python3 tools/fault_check.py ${W}-scan && ") && queue.contains("if (n[a] < 14) exit 1") && queue.contains("want=$((3 * N))"), "a fault stops the read; 14 of 16 battles a cell");
        assertTrue(queue.contains("python3 tools/wall_group.py read ${W}-scan/arms.tsv --host ${OUT}/pc-wall-group-host.md --out ${OUT}/pc-wall-group-read.md"), "the group read");
        assertTrue(queue.contains("GROUP READ") && queue.contains("LEFT OUT") && queue.contains("CREDIT") && queue.contains("The reading, fixed before the run"), "the rule is written in the card");
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-wall-group.queue", queue), "BENCH-245 timing rule");
        for (String after : List.of("prep", "livematch", "scan", "read")) assertTrue(queue.contains("  after: " + after), "chain after " + after);
        assertEquals(1, queue.split("  stop: skips 60 over 16 arms wg\n", -1).length - 1, "a skip stop on the line arm");
        assertTrue(queue.contains("open_results_pr.sh claude/pc-wall-group-results") && queue.contains("Why it could win, and the odds") && queue.contains("set ALERT = lgriffin"));
        List<String> panel = rows("panel-wall-group.txt");
        assertEquals(75, panel.size(), "the 75 robots");
        assertEquals(75, new HashSet<>(panel).size(), "no robot twice");
        assertTrue(queue.contains("watch: field=" + panel.size() + "\n  stop: fails 30\n  stop: dead 8\n  stop: skips 60"), "the scan step watches the panel's size");
    }
}
