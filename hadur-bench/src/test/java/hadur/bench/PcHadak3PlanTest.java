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

/** BENCH-686: pc-hadak-2 on robots with no settings line (plans/pc-hadak-3.queue). */
class PcHadak3PlanTest {

    private static String text(String file) throws IOException {
        return Files.readString(Path.of(file));
    }

    @Test
    @Tag("BENCH-686")
    @DisplayName("pc-hadak-3: pc-hadak-2's size and rule, unchanged, on robots with no settings line and fresh seeds")
    void sameRuleNewSeeds() throws IOException {
        String first = text("plans/pc-hadak-2.queue");
        String queue = text("plans/pc-hadak-3.queue");
        for (String n : List.of("#   1. TIME: ", "#   2. SKIPS: ", "#   3. SHARE: ")) {
            String rule = first.lines().filter(l -> l.startsWith(n)).findFirst().orElseThrow();
            assertTrue(queue.contains(rule.replace("pc-hadak-2-", "pc-hadak-3-")), n);
        }
        assertTrue(queue.contains("--set panel-hadak-plain.txt --seeds 12 --seed-base 5910000") && !queue.contains("5530000"), "fresh seeds");
        assertTrue(queue.contains("set W = work/pc-hadak-3\n") && queue.contains("claude/pc-hadak-3-results"), "its own work folder and results branch");
        assertTrue(queue.contains("--by-phase --by-robot hk --controls c,aa"), "the turn log reads");
        assertTrue(queue.contains("tools/fault_check.py ${W}-scan"), "faults are listed");
        assertFalse(queue.contains("stop: skips"), "skips are what the card measures");
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-hadak-3.queue", queue), "BENCH-245 timing rule");
        String arms = text("plans/pc-hadak-3.arms");
        for (String jar : List.of("tl", "aatl", "hktl")) {
            assertTrue(queue.contains("test -f bisect/hadur117.Hadur_${V}" + jar + ".jar") && arms.contains(jar + ".jar"), jar);
        }
        assertEquals(30, text("panel-hadak-plain.txt").lines().filter(l -> !l.isBlank() && !l.startsWith("#")).count(), "the panel");
        assertTrue(text("plans/pc-run-list.txt").lines().anyMatch("pc-hadak-3"::equals), "listed");
    }

    @Test
    @Tag("BENCH-686")
    @DisplayName("knn.engine is read before the duel's early return for an opponent with no settings line")
    void settingIsReadForEveryOpponent() throws IOException {
        String duel = text("../hadur-core/src/main/java/hadur117/core/duel/DuelController.java");
        int read = duel.indexOf("KNN-1: read before the return below");
        int set = duel.indexOf("c.get(Knob.KNN_ENGINE, ");
        int early = duel.indexOf("if (c.isEmpty()) return;");
        assertTrue(read > 0 && read < set && set < early, "the order prep's check relies on");
    }
}
