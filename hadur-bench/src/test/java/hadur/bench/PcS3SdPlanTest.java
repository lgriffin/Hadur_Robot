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

/** BENCH-396: the S3 screen of the danger plan (plans/pc-s3-sd.queue): c, its A/A copy and the shadow-discounted price on the 60-robot panel. */
class PcS3SdPlanTest {

    @Test
    @Tag("BENCH-396")
    @DisplayName("pc-s3-sd: three arms with traces, 60-robot panel x 12 seeds from 830000, live-match first, truth-log read, a results PR")
    void s3CardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-s3-sd.queue"));
        String arms = Files.readString(Path.of("plans/pc-s3-sd.arms"));
        assertTrue(arms.contains("\nc | ") && arms.contains("\naa | ") && arms.contains("\nsd | "), "c, aa and sd");
        assertTrue(queue.contains("--set panel-danger-s3.txt --seeds 12 --seed-base 830000 --arms plans/pc-s3-sd.arms"));
        assertTrue(queue.contains("CONFIG_SUFFIX=sd") && queue.contains("plans/danger-s3-sd-lines.txt"));
        assertTrue(queue.contains("panel-danger-s3.txt sd,c,aa "), "the read names the candidate arm sd");
        assertTrue(queue.contains("tools/s3_flights.py") && queue.contains("tools/s3_read.py"));
        assertTrue(queue.contains("  after: prep") && queue.contains("  after: livematch") && queue.contains("  after: scan") && queue.contains("  after: read"), "prep, livematch, scan, read, pr in a chain");
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-s3-sd.queue", queue), "BENCH-245 timing rule");
        assertTrue(queue.contains("open_results_pr.sh claude/pc-s3-sd-results"));
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
        String sd = Files.readString(Path.of("plans/danger-s3-sd-lines.txt"));
        String trace = Files.readString(Path.of("plans/danger-s3-trace-lines.txt"));
        assertEquals(60, sd.lines().filter(l -> l.startsWith("mov.shadow-disc=0.95,")).count(), "one sd line per panel robot");
        assertEquals(60, trace.lines().filter(l -> l.startsWith("mov.plan-trace=1 ")).count(), "one trace line per panel robot");
        assertEquals(60, Files.readAllLines(Path.of("panel-danger-s3.txt")).stream().filter(l -> l.contains("|")).count());
        assertTrue(Files.exists(Path.of("tools/s3_flights.py")) && Files.exists(Path.of("tools/s3_read.py")));
    }
}
