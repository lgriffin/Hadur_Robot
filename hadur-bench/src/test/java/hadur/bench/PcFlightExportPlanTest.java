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

/** BENCH-390: the flight export card (plans/pc-flight-export.queue): a read-only export of the plan-surf flight tables the PC holds, for the offline danger scorer. */
class PcFlightExportPlanTest {

    @Test
    @Tag("BENCH-390")
    @DisplayName("pc-flight-export: no battles, a work-dir check, two exports through tools/flight_export.py, a results PR")
    void flightExportCardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-flight-export.queue"));
        assertFalse(queue.contains("bench-top20.sh") || queue.contains("exec:java"), "no battle is fought");
        assertTrue(queue.contains("test -d work/pc-plan-stp-scan/battles") && queue.contains("test -d work/pc-plan-tie-scan/battles"), "the check step needs both work dirs");
        assertTrue(queue.contains("tools/flight_export.py work/pc-plan-stp-scan pla ") && queue.contains("tools/flight_export.py work/pc-plan-tie-scan pla "));
        assertTrue(queue.contains("stp | ") && queue.contains("  after: check") && queue.contains("  after: stp") && queue.contains("  after: tie"), "check, stp, tie, pr in a chain");
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-flight-export.queue", queue), "BENCH-245 timing rule");
        assertTrue(queue.contains("open_results_pr.sh claude/pc-flight-export-results"));
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
        assertTrue(Files.exists(Path.of("tools/flight_export.py")));
    }
}
