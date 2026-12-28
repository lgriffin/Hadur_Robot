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

/** BENCH-627: the pc-nv23 card (plans/pc-nv23.queue): the reference aim's memory at 250,000 points on NeuroVortex 2.3. */
class PcNv23PlanTest {

    @Test
    @Tag("BENCH-627")
    @DisplayName("pc-nv23: master twice and master with mov.ref-aim-mem=250000, 48 fresh seeds against 2.3, the bank test by halves and a results PR")
    void cardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-nv23.queue"));
        String version = Files.readString(Path.of("../hadur-robot/pom.xml"))
            .replaceAll("(?s).*<robot.release>(.*?)</robot.release>.*", "$1");
        assertTrue(queue.contains("set V = " + version + "\n"), "the card builds the current release");
        String arms = Files.readString(Path.of("plans/pc-nv23.arms"));
        assertTrue(arms.contains("\nc | hadur117.Hadur " + version + "mc |") && arms.contains("\naa | hadur117.Hadur " + version + "ma |"));
        assertTrue(arms.contains("\nam | hadur117.Hadur " + version + "am |"));
        assertTrue(Files.readString(Path.of("plans/nv23-mem.cfg")).contains("\nmov.ref-aim-mem=250000 stelo.NeuroVortex 2.3\n"),
            "the line names the robot; lines match every version by name");
        List<String> panel = Files.readAllLines(Path.of("panel-nv23.txt")).stream()
            .filter(l -> !l.isBlank() && !l.startsWith("#")).map(l -> l.split("\\|")[0].trim()).toList();
        assertEquals(List.of("stelo.NeuroVortex 2.3"), panel);
        assertTrue(Files.readString(Path.of("opponent-urls.txt")).contains("\nstelo.NeuroVortex_2.3.jar https://"), "the jar has a URL");
        assertTrue(queue.contains("grep -q \"MOV_REF_AIM_MEM\""), "prep checks the switch is on master");
        assertTrue(queue.contains("for s in mc ma; do CONFIG=plans/nv20-pre.cfg CONFIG_SUFFIX=$s bash ./build-ablation.sh cfglist"));
        assertTrue(queue.contains("CONFIG=plans/nv23-mem.cfg CONFIG_SUFFIX=am bash ./build-ablation.sh cfglist"));
        assertTrue(queue.contains("test -f opponents/stelo.NeuroVortex_2.3.jar"), "prep fetches the robot");
        assertTrue(queue.contains("--set panel-nv23.txt --seeds 48 --seed-base 2790000 --arms plans/pc-nv23.arms"));
        assertTrue(queue.contains("under 46 of 48 finished battles") && queue.indexOf("under 46 of 48") < queue.indexOf("python3 tools/round_halves.py"));
        assertTrue(queue.contains("python3 tools/round_halves.py ${W}-scan --arm am --controls c,aa --skips 60 --out ${OUT}/pc-nv23-read.md"));
        assertTrue(queue.contains("python3 tools/skip_rate.py ${W}-scan --out ${OUT}/pc-nv23-skips.md"));
        assertTrue(queue.contains("stop: skips 150 over 24"));
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-nv23.queue", queue), "BENCH-245 timing rule");
        assertTrue(queue.contains("set W = work/pc-nv23") && queue.contains("open_results_pr.sh claude/pc-nv23-results"));
        assertTrue(queue.contains("${OUT}/pc-nv23-read.md ${OUT}/pc-nv23-multiarm.md ${OUT}/pc-nv23-skips.md\n"));
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
    }
}
