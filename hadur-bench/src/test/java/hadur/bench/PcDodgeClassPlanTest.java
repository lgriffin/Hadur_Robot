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

/** BENCH-395: the dodge-by-class read card (plans/pc-dodge-class.queue): a read-only pass over the rows pc-dodge-shuffle wrote. */
class PcDodgeClassPlanTest {

    @Test
    @Tag("BENCH-395")
    @DisplayName("pc-dodge-class: no battles, a rows-file check, the shuffle read by class, the flight read, a results PR")
    void dodgeClassCardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-dodge-class.queue"));
        assertFalse(queue.contains("bench-top20.sh") || queue.contains("exec:java"), "no battle is fought");
        assertTrue(queue.contains("set ROWS = work/pc-dodge-shuffle-rows.tsv") && queue.contains("test -s ${ROWS} && test -s ${OUT}/pc-dodge-shuffle.txt"), "the check step needs the rows file");
        assertTrue(queue.contains("tools/danger_shuffle.py ${ROWS} --groups danger-classes-11dec.tsv"));
        assertTrue(queue.contains("tools/flight_behaviour.py ${ROWS} --groups danger-classes-11dec.tsv --lead-from-shuffle"));
        assertTrue(queue.contains("  after: check") && queue.contains("  after: classes") && queue.contains("  after: flight"), "check, classes, flight, pr in a chain");
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-dodge-class.queue", queue), "BENCH-245 timing rule");
        assertTrue(queue.contains("open_results_pr.sh claude/pc-dodge-class-results"));
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
        assertTrue(Files.exists(Path.of("danger-classes-11dec.tsv")) && Files.exists(Path.of("tools/flight_behaviour.py")));
    }
}
