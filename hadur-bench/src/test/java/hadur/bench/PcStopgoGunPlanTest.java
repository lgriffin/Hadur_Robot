package hadur.bench;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** BENCH-358: master gun knobs on two stop-and-go robots (plans/pc-stopgo-gun.queue). */
class PcStopgoGunPlanTest {

    @Test
    @Tag("BENCH-358")
    @DisplayName("pc-stopgo-gun: six arms, one gun knob each on two robots, live match first, a results PR")
    void shieldPowerCardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-stopgo-gun.queue"));
        String arms = Files.readString(Path.of("plans/pc-stopgo-gun.arms"));
        for (String a : new String[] {"c |", "aa |", "gt |", "gf |", "gm |", "gk |"}) {
            assertTrue(arms.contains("\n" + a), "arm " + a);
        }
        String[][] knobs = {{"gt", "gun.trip=1"}, {"gf", "gun.free=1"}, {"gm", "gun.mix=1"}, {"gk", "gun.k=30"}};
        for (String[] k : knobs) {
            String f = "plans/stopgo-gun-" + k[0] + ".txt";
            java.util.Set<String> names = new java.util.TreeSet<>();
            long lines = 0;
            for (String l : Files.readAllLines(Path.of(f))) {
                if (l.startsWith("#") || l.isBlank()) continue;
                lines++;
                assertTrue(l.startsWith(k[1] + " "), f + ": " + l);
                names.add(l.substring(l.indexOf(' ') + 1));
            }
            assertEquals(2, lines, f);
            assertEquals(java.util.Set.of("cf.OldMan.OldManXP 0.1", "non.mega.NaN 0.1"), names, f);
        }
        assertTrue(queue.contains("tools/arm_cause.py"), "paired cause table");
        assertTrue(queue.contains("--seeds 24 --seed-base 667000") && queue.contains("panel-stopgo-gun2.txt"));
        assertTrue(queue.contains("plans/livematch.arms") && queue.contains("  after: livematch"), "live match first");
        assertTrue(queue.contains("stop: skips 60 over 40 arms c"));
        assertTrue(queue.contains("open_results_pr.sh claude/pc-stopgo-gun-results"));
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
    }
}
