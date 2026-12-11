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

/** BENCH-392: the dodge read card (plans/pc-dodge-shuffle.queue): a read-only pass over the pc-leader-trace truth logs by tools/bullet_rows.py and tools/danger_shuffle.py. */
class PcDodgeShufflePlanTest {

    @Test
    @Tag("BENCH-392")
    @DisplayName("pc-dodge-shuffle: no battles, a work-dir check, bullet rows then the shuffle read with the groups file, a results PR")
    void dodgeShuffleCardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-dodge-shuffle.queue"));
        assertFalse(queue.contains("bench-top20.sh") || queue.contains("exec:java"), "no battle is fought");
        assertTrue(queue.contains("truth.log.gz"), "the check step needs the truth logs");
        assertTrue(queue.contains("test -d ${W}/battles") && queue.contains("set W = work/pc-leader-trace-scan"), "the check step needs the leader-trace work dir");
        assertTrue(queue.contains("tools/bullet_rows.py ${W} work/pc-dodge-shuffle-rows.tsv"));
        assertTrue(queue.contains("tools/danger_shuffle.py work/pc-dodge-shuffle-rows.tsv --groups danger-groups-11dec.tsv"));
        assertTrue(queue.contains("  after: check") && queue.contains("  after: rows") && queue.contains("  after: shuffle"), "check, rows, shuffle, pr in a chain");
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-dodge-shuffle.queue", queue), "BENCH-245 timing rule");
        assertTrue(queue.contains("open_results_pr.sh claude/pc-dodge-shuffle-results"));
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
        assertTrue(Files.exists(Path.of("danger-groups-11dec.tsv")) && Files.exists(Path.of("tools/danger_shuffle.py")));
    }
}
