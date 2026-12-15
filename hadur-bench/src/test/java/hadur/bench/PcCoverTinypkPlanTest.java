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

/** BENCH-440: the pc-cover-tinypk card (tiny-shot covering angles over the peak pick on four learners) (plans/pc-cover-tinypk.queue). */
class PcCoverTinypkPlanTest {

    @Test
    @Tag("BENCH-440")
    @DisplayName("pc-cover-tinypk: c, aa and the tp arm on four learners, 24 seeds after the live-match check, a results PR")
    void cardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-cover-tinypk.queue"));
        String arms = Files.readString(Path.of("plans/pc-cover-tinypk.arms"));
        String lines = Files.readString(Path.of("plans/cover-tinypk-tp-lines.txt")).trim();
        assertEquals(4, lines.split("\n").length);
        assertTrue(lines.startsWith("gun.cover=3,gun.cover-keep=0.5,gun.cover-pmax=0.7,gun.peak-k=5 "));
        assertTrue(arms.contains("\nc | ") && arms.contains("\naa | ") && arms.contains("\ntp | "), "three arms");
        assertTrue(queue.contains("--set panel-cover-tinypk.txt --seeds 24 --seed-base 1900000 --arms plans/pc-cover-tinypk.arms"));
        assertTrue(queue.contains("CONFIG=plans/cover-tinypk-$a-lines.txt") && queue.contains("for a in tp;"));
        assertTrue(queue.contains("set W = work/pc-cover-tinypk") && queue.contains("open_results_pr.sh claude/pc-cover-tinypk-results"));
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-cover-tinypk.queue", queue), "BENCH-245 timing rule");
    }
}
