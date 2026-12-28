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

/** BENCH-615: the pc-pairmap card (plans/pc-pairmap.queue): master on the reference-pair robots, three rankings. */
class PcPairmapPlanTest {

    @Test
    @Tag("BENCH-615")
    @DisplayName("pc-pairmap: master on 146 pair robots, 8 fresh seeds each, three rankings with cut-offs fixed in the card and a results PR")
    void cardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-pairmap.queue"));
        String version = Files.readString(Path.of("../hadur-robot/pom.xml"))
            .replaceAll("(?s).*<robot.release>(.*?)</robot.release>.*", "$1");
        assertTrue(queue.contains("set V = " + version + "\n"), "the card builds the current release");
        List<String> panel = Files.readAllLines(Path.of("panel-pairmap.txt")).stream().filter(l -> !l.startsWith("#")).toList();
        assertEquals(146, panel.size(), "the panel lists 146 robots");
        for (String line : panel) {
            String[] cols = line.split(" \\| ");
            assertEquals(3, cols.length, line);
            assertEquals(cols[0].replace(' ', '_') + ".jar", cols[2], "the jar is named from the robot");
            assertFalse(cols[0].contains("NeuroVortex") || cols[0].contains("DumDum"), "left out: " + cols[0]);
        }
        assertEquals(1, queue.split("--seeds 8 --seed-base 4600000", -1).length - 1, "one run, 8 seeds");
        assertTrue(queue.contains("--robot-jar bisect/plain-pm.jar") && queue.contains("--set panel-pairmap.txt"));
        assertTrue(queue.contains("--cpu-constant live"), "the live turn time");
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-pairmap.queue", queue), "BENCH-245 timing rule");
        assertTrue(queue.contains("set W = work/pc-pairmap") && queue.contains("open_results_pr.sh claude/pc-pairmap-results"));
        assertTrue(queue.contains("stop: skips 60 over 24") && queue.contains("set ALERT = lgriffin"));
        assertTrue(queue.contains("python3 tools/pairmap_rank.py ${W}-map"), "the rank step runs on the map run");
        String tool = Files.readString(Path.of("tools/pairmap_rank.py"));
        assertTrue(tool.contains("ENERGY_CUT = 9.0") && tool.contains("SD_CUT, GAP_CUT, RATIO_CUT = 8.0, 12.0, 4.0")
            && tool.contains("EARLY_CUT, LIFT_CUT = 60.0, 12.0"), "the cut-offs in the tool");
        assertTrue(queue.contains("9.0% or more of rounds") && queue.contains("sd 8.0 or more") && queue.contains("at least 12 points higher"),
            "the same cut-offs are written in the card");
    }
}
