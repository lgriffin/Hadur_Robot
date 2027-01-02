package hadur.bench;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** BENCH-676: Hadak in place of the tree, turn time and skipped turns first (plans/pc-hadak.queue). */
class PcHadakPlanTest {

    private static String text(String file) throws IOException {
        return Files.readString(Path.of(file));
    }

    @Test
    @Tag("BENCH-676")
    @DisplayName("pc-hadak: 30 robots on 12 seeds, master and its copy and Hadak all with the turn log, a rule fixed before the run")
    void cardIsComplete() throws IOException {
        String queue = text("plans/pc-hadak.queue");
        String arms = text("plans/pc-hadak.arms");
        for (String jar : List.of("tl", "aatl", "hktl")) {
            assertTrue(arms.contains("bisect/hadur117.Hadur_3.27.4" + jar + ".jar"), "arms: " + jar);
            assertTrue(queue.contains("test -f bisect/hadur117.Hadur_${V}" + jar + ".jar"), "prep builds: " + jar);
        }
        for (String build : List.of("build-ablation.sh turnlog", "build-ablation.sh aa,turnlog", "build-ablation.sh hadak,turnlog")) {
            assertTrue(queue.contains(build), build);
        }
        assertTrue(queue.contains("# Pass rule, fixed here before the run") && queue.contains("at most 3% above")
            && queue.contains("above -1.0 against c AND against aa"), "the header states the rule");
        assertTrue(queue.contains("--set panel-hadak.txt --seeds 12 --seed-base 5480000") && queue.contains("c == 90"), "the scan and its count");
        assertTrue(queue.contains("turn_log_read.py ${W}-scan --by-robot hk --controls c,aa") && queue.contains("pooled_read.py ${W}-scan/arms.tsv --arm hk"), "the reads");
        assertFalse(queue.contains("stop: skips"), "skips are what the card measures");
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-hadak.queue", queue), "BENCH-245 timing rule");
        List<String> list = text("plans/pc-run-list.txt").lines().map(String::trim).toList();
        assertTrue(list.indexOf("pc-aps-check10") < list.indexOf("pc-hadak"), "after the APS check");
        List<String> panel = text("panel-hadak.txt").lines().filter(l -> !l.isBlank() && !l.startsWith("#")).toList();
        assertEquals(30, panel.size());
        for (String heavy : List.of("rsalesc.mega.Knight 0.6.28", "stelo.NeuroVortex 2.5", "lxx.Tomcat 3.68",
                "oog.mega.saguaro.Saguaro 1.1.4", "oog.micro.MagicD3 0.41")) {
            assertTrue(panel.stream().anyMatch(l -> l.startsWith(heavy + " | ")), heavy);
        }
        assertEquals(30, panel.stream().distinct().count(), "no robot twice");
    }

    @Test
    @Tag("BENCH-676")
    @DisplayName("the hadak ablation edits the one line of the duel that reads knn.engine")
    void ablationFitsTheSource() throws IOException {
        String duel = text("../hadur-core/src/main/java/hadur117/core/duel/DuelController.java");
        String line = "c.get(Knob.KNN_ENGINE, 0.0)";
        assertTrue(text("build-ablation.sh").contains(line));
        assertEquals(duel.indexOf(line), duel.lastIndexOf(line));
        assertTrue(duel.contains(line));
    }
}
