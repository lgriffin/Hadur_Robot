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

/** BENCH-679: pc-hadak again on new seeds after the stores' slow single turns were removed (plans/pc-hadak-2.queue). */
class PcHadak2PlanTest {

    private static String text(String file) throws IOException {
        return Files.readString(Path.of(file));
    }

    @Test
    @Tag("BENCH-679")
    @DisplayName("pc-hadak-2: the first card's panel, size and rule, unchanged, on fresh seeds")
    void sameRuleNewSeeds() throws IOException {
        String first = text("plans/pc-hadak.queue");
        String queue = text("plans/pc-hadak-2.queue");
        for (String n : List.of("#   1. TIME: ", "#   2. SKIPS: ", "#   3. SHARE: ")) {
            String rule = first.lines().filter(l -> l.startsWith(n)).findFirst().orElseThrow();
            assertTrue(queue.contains(rule.replace("pc-hadak-", "pc-hadak-2-")), n);
        }
        assertTrue(queue.contains("--set panel-hadak.txt --seeds 12 --seed-base 5530000") && !queue.contains("5480000"), "fresh seeds");
        assertTrue(queue.contains("set W = work/pc-hadak-2\n") && queue.contains("claude/pc-hadak-2-results"), "its own work folder and results branch");
        assertTrue(queue.contains("--by-phase --by-robot hk --controls c,aa"), "the turn log reads");
        assertFalse(queue.contains("stop: skips"), "skips are what the card measures");
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-hadak-2.queue", queue), "BENCH-245 timing rule");
        String arms = text("plans/pc-hadak-2.arms");
        for (String jar : List.of("tl", "aatl", "hktl")) {
            assertTrue(queue.contains("test -f bisect/hadur117.Hadur_${V}" + jar + ".jar") && arms.contains(jar + ".jar"), jar);
        }
        assertTrue(text("plans/pc-run-list.txt").lines().anyMatch("pc-hadak-2"::equals), "listed");
    }

    @Test
    @Tag("BENCH-679")
    @DisplayName("prep looks for the growing stores it needs on master")
    void prepChecksForTheChange() throws IOException {
        assertTrue(text("../hadak-core/src/main/java/hadak/Directory.java").contains("private final double[][] cutting"));
    }
}
