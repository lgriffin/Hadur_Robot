package hadur.bench;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** BENCH-357: a power cap on five shield-class robots (plans/pc-shield-fire.queue). */
class PcShieldFirePlanTest {

    @Test
    @Tag("BENCH-357")
    @DisplayName("pc-shield-fire: four arms, a cap line for each of the five robots, live match first, a results PR")
    void shieldPowerCardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-shield-fire.queue"));
        String arms = Files.readString(Path.of("plans/pc-shield-fire.arms"));
        for (String a : new String[] {"c |", "aa |", "cp2 |", "cp5 |"}) {
            assertTrue(arms.contains("\n" + a), "arm " + a);
        }
        for (String f : new String[] {"plans/shield-fire-cp2.txt", "plans/shield-fire-cp5.txt"}) {
            long lines = Files.readAllLines(Path.of(f)).stream().filter(l -> !l.startsWith("#") && !l.isBlank()).count();
            assertEquals(5, lines, f);
            String cap = f.endsWith("cp2.txt") ? "0.2" : "0.5";
            java.util.Set<String> names = new java.util.TreeSet<>();
            for (String l : Files.readAllLines(Path.of(f))) {
                if (l.startsWith("#") || l.isBlank()) continue;
                assertTrue(l.startsWith("pow.cap=" + cap + " "), f + ": " + l);
                names.add(l.substring(l.indexOf(' ') + 1));
            }
            assertEquals(java.util.Set.of("cuoq.Kakera 1.0", "ers.nano.meroka.Meroka 1.8a", "oog.micro.MagicD3 0.41",
                "stelo.MatchupWS 1.2c", "suh.micro.MirrorPM 1.00"), names, f);
        }
        assertTrue(Files.readString(Path.of("plans/pc-shield-fire.queue")).contains("tools/arm_cause.py"), "paired cause table");
        assertTrue(queue.contains("--seeds 12 --seed-base 660000") && queue.contains("panel-shield-fire5.txt"));
        assertTrue(queue.contains("plans/livematch.arms") && queue.contains("  after: livematch"), "live match first");
        assertTrue(queue.contains("stop: skips 60 over 40 arms c"));
        assertTrue(queue.contains("open_results_pr.sh claude/pc-shield-fire-results"));
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
    }
}
