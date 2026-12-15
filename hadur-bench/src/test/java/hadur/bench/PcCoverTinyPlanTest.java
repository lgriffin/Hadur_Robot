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

/** BENCH-432: the pc-cover-tiny card (covering angles on tiny shots only, Incognito 1.1) (plans/pc-cover-tiny.queue). */
class PcCoverTinyPlanTest {

    @Test
    @Tag("BENCH-432")
    @DisplayName("pc-cover-tiny: c, aa and the tn arm on Incognito, 48 seeds after the live-match check, a results PR")
    void cardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-cover-tiny.queue"));
        String arms = Files.readString(Path.of("plans/pc-cover-tiny.arms"));
        String lines = Files.readString(Path.of("plans/cover-tiny-tn-lines.txt")).trim();
        assertEquals("gun.cover=3,gun.cover-keep=0.5,gun.cover-pmax=0.7 frst.Incognito 1.1", lines);
        assertTrue(arms.contains("\nc | ") && arms.contains("\naa | ") && arms.contains("\ntn | "), "three arms");
        assertTrue(queue.contains("--set panel-cover-tiny.txt --seeds 48 --seed-base 1670000 --arms plans/pc-cover-tiny.arms"));
        assertTrue(queue.contains("CONFIG=plans/cover-tiny-$a-lines.txt") && queue.contains("for a in tn;"));
        assertTrue(queue.contains("set W = work/pc-cover-tiny") && queue.contains("open_results_pr.sh claude/pc-cover-tiny-results"));
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-cover-tiny.queue", queue), "BENCH-245 timing rule");
    }
}
