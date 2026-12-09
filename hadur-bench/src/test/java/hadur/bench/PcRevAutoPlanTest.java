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

/** BENCH-353: the pc-revauto card (MOVE-98's reversal-timing detector on every opponent, read only) (plans/pc-revauto.queue). */
class PcRevAutoPlanTest {

    @Test
    @Tag("BENCH-353")
    @DisplayName("pc-revauto: c, aa and ra on the six-reference panel, a pilot stop, 3 fresh seeds, a detector read and a results PR")
    void cardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-revauto.queue"));
        String version = Files.readString(Path.of("../hadur-robot/pom.xml"))
            .replaceAll("(?s).*<robot.release>(.*?)</robot.release>.*", "$1");
        assertTrue(queue.contains("set V = " + version + "\n"), "the card builds the current release");
        List<String> arms = Files.readAllLines(Path.of("plans/pc-revauto.arms")).stream()
            .filter(l -> !l.isBlank() && !l.startsWith("#")).toList();
        assertEquals(List.of("c", "aa", "ra"), arms.stream().map(l -> l.split(" \\| ")[0]).toList());
        assertTrue(arms.get(2).contains("hadur117.Hadur " + version + "ra8 |"), "the detector arm");
        assertTrue(queue.contains("sed \"s/^/mov.rev-auto=8 /\" > ${W}-prep/ra.txt"), "a detector line for every panel robot");
        assertTrue(queue.contains("CONFIG=${W}-prep/ra.txt CONFIG_SUFFIX=ra8 bash ./build-ablation.sh cfglist"));
        assertTrue(queue.contains("--seeds 1 --seed-base 640900 --arms plans/pc-revauto.arms --out ${W}-pilot "), "the pilot");
        assertTrue(queue.contains("pilot ra - c under -0.5: stop"), "the pilot's stop rule");
        assertTrue(queue.contains("--set panel-sixref.txt --seeds 3 --seed-base 641000 --arms plans/pc-revauto.arms --out ${W}-scan "));
        assertTrue(queue.contains("tools/revtiming_read.py ${W}-scan ${W}-scan/arms.tsv"), "where the detector switched on");
        assertTrue(Files.exists(Path.of("tools/revtiming_read.py")));
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-revauto.queue", queue), "BENCH-245 timing rule");
        assertTrue(queue.contains("set W = work/pc-revauto") && queue.contains("open_results_pr.sh claude/pc-revauto-results"));
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
    }
}
