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

/** BENCH-605: the pc-nv21 card (plans/pc-nv21.queue): the NeuroVortex energy-race line with and without REF-30 on 2.1 and 1.9. */
class PcNv21PlanTest {

    @Test
    @Tag("BENCH-605")
    @DisplayName("pc-nv21: master twice, the race line on master and on the pre-REF-30 build, 16 fresh seeds against 2.1 and 1.9, a skips table and a results PR")
    void cardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-nv21.queue"));
        String version = Files.readString(Path.of("../hadur-robot/pom.xml"))
            .replaceAll("(?s).*<robot.release>(.*?)</robot.release>.*", "$1");
        assertTrue(queue.contains("set V = " + version + "\n"), "the card builds the current release");
        String arms = Files.readString(Path.of("plans/pc-nv21.arms"));
        assertTrue(arms.contains("\nc | hadur117.Hadur " + version + "mc |") && arms.contains("\naa | hadur117.Hadur " + version + "ma |"));
        assertTrue(arms.contains("\nfr | hadur117.Hadur " + version + "fr |") && arms.contains("\nrs | hadur117.Hadur " + version + "rs |"));
        assertEquals("stelo.NeuroVortex 2.0\n", Files.readString(Path.of("plans/nv20-race.txt")), "the line matches every version by name");
        List<String> panel = Files.readAllLines(Path.of("panel-nv21.txt")).stream()
            .filter(l -> !l.isBlank() && !l.startsWith("#")).map(l -> l.split("\\|")[0].trim()).toList();
        assertEquals(List.of("stelo.NeuroVortex 2.1", "stelo.NeuroVortex 1.9"), panel);
        String urls = Files.readString(Path.of("opponent-urls.txt"));
        assertTrue(urls.contains("\nstelo.NeuroVortex_2.1.jar https://") && urls.contains("\nstelo.NeuroVortex_1.9.jar https://"), "the jars have URLs");
        assertTrue(queue.contains("for s in mc ma; do CONFIG=plans/nv20-pre.cfg CONFIG_SUFFIX=$s bash ./build-ablation.sh cfglist"));
        assertTrue(queue.contains("RACE_POWER=plans/nv20-race.txt RACE_POWER_SUFFIX=fr bash ./build-ablation.sh rplist")
            && queue.contains("RACE_POWER=plans/nv20-race.txt RACE_POWER_SUFFIX=rs bash ./build-ablation.sh --ref d8c7851e236 rplist"));
        assertTrue(queue.contains("test -f opponents/stelo.NeuroVortex_2.1.jar && test -f opponents/stelo.NeuroVortex_1.9.jar"), "prep fetches both robots");
        assertTrue(queue.contains("--set panel-nv21.txt --seeds 16 --seed-base 2700000 --arms plans/pc-nv21.arms"));
        assertTrue(queue.contains("under 15 of 16 finished battles on an arm") && queue.indexOf("under 15 of 16") < queue.indexOf("multiarm.py"));
        assertTrue(queue.contains("multiarm.py ${W}/arms-paired.tsv --require-aa") && queue.contains("for a in fr rs; do") && queue.contains("${W}/arms-paired.tsv"));
        assertTrue(queue.contains("python3 tools/skip_rate.py ${W}-scan --out ${OUT}/pc-nv21-skips.md") && queue.contains("${OUT}/pc-nv21-skips.md\n"));
        assertTrue(queue.contains("stop: skips 150 over 24"));
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-nv21.queue", queue), "BENCH-245 timing rule");
        assertTrue(queue.contains("set W = work/pc-nv21") && queue.contains("open_results_pr.sh claude/pc-nv21-results"));
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
    }
}
