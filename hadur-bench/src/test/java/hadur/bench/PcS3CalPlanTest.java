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

/** BENCH-394: the S3 screen of the danger plan (plans/pc-s3-cal.queue): c, its A/A copy and the calibrated price on the 60-robot panel. */
class PcS3CalPlanTest {

    @Test
    @Tag("BENCH-394")
    @DisplayName("pc-s3-cal: three arms with traces, 60-robot panel x 12 seeds from 830000, live-match first, truth-log read, a results PR")
    void s3CardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-s3-cal.queue"));
        String arms = Files.readString(Path.of("plans/pc-s3-cal.arms"));
        assertTrue(arms.contains("\nc | ") && arms.contains("\naa | ") && arms.contains("\ncal | "), "c, aa and cal");
        assertTrue(queue.contains("--set panel-danger-s3.txt --seeds 12 --seed-base 830000 --arms plans/pc-s3-cal.arms"));
        assertTrue(queue.contains("CONFIG_SUFFIX=cal") && queue.contains("plans/danger-s3-cal-lines.txt"));
        assertTrue(queue.contains("tools/s3_flights.py") && queue.contains("tools/s3_read.py"));
        assertTrue(queue.contains("  after: prep") && queue.contains("  after: livematch") && queue.contains("  after: scan") && queue.contains("  after: read"), "prep, livematch, scan, read, pr in a chain");
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-s3-cal.queue", queue), "BENCH-245 timing rule");
        assertTrue(queue.contains("open_results_pr.sh claude/pc-s3-cal-results"));
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
        String cal = Files.readString(Path.of("plans/danger-s3-cal-lines.txt"));
        String trace = Files.readString(Path.of("plans/danger-s3-trace-lines.txt"));
        assertEquals(60, cal.lines().filter(l -> l.startsWith("mov.cal=1,")).count(), "one cal line per panel robot");
        assertEquals(60, trace.lines().filter(l -> l.startsWith("mov.plan-trace=1 ")).count(), "one trace line per panel robot");
        assertEquals(60, Files.readAllLines(Path.of("panel-danger-s3.txt")).stream().filter(l -> l.contains("|")).count());
        assertTrue(Files.exists(Path.of("tools/s3_flights.py")) && Files.exists(Path.of("tools/s3_read.py")));
    }
}
