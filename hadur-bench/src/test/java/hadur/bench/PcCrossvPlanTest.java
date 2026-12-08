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

/** BENCH-335: the crossing shield and a second build of it on fresh seeds (plans/pc-crossv.queue). */
class PcCrossvPlanTest {

    private static List<String> names(String file) throws IOException {
        return Files.readAllLines(Path.of(file)).stream()
            .filter(l -> !l.isBlank() && !l.startsWith("#")).map(l -> l.split("\\|")[0].trim()).toList();
    }

    @Test
    @Tag("BENCH-335")
    @DisplayName("pc-crossv: pc-cross's 53 robots on 12 fresh seeds with c/aa, the crossing shield, SHIELD-43's second build of it and the removed rival, after the live-match check and a pilot; a results PR")
    void crossvCardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-crossv.queue"));
        String version = Files.readString(Path.of("../hadur-robot/pom.xml"))
            .replaceAll("(?s).*<robot.release>(.*?)</robot.release>.*", "$1");
        assertTrue(queue.contains("set V = " + version + "\n"), "the card builds the current release");
        assertEquals(53, names("panel-starve.txt").size());
        String arms = Files.readString(Path.of("plans/pc-crossv.arms"));
        assertTrue(arms.contains("\nc | hadur117.Hadur " + version + " |"));
        assertTrue(arms.contains("\naa | hadur117.Hadur " + version + "aa |"));
        assertTrue(arms.contains("\ncx | hadur117.Hadur " + version + "mtcx |"));
        assertTrue(arms.contains("\ncv | hadur117.Hadur " + version + "mtcv | bisect/hadur117.Hadur_" + version + "mtcv.jar"));
        assertEquals(4, names("plans/pc-crossv.arms").size(), "prep adds the fifth arm from the jar placed by hand");
        assertTrue(queue.contains("SHIELD_ADD=plans/starve-names.txt CONFIG=plans/cross-lines.txt CONFIG_SUFFIX=cx bash ./build-ablation.sh slistadd,cfglist"));
        assertTrue(queue.contains("SHIELD_ADD=plans/starve-names.txt CONFIG=plans/crossv-lines.txt CONFIG_SUFFIX=cv bash ./build-ablation.sh slistadd,cfglist"));
        assertEquals(names("panel-starve.txt").stream().map(n -> "shd.crossv=1 " + n).toList(), names("plans/crossv-lines.txt"),
            "every panel robot gets the second build, and only it");
        assertTrue(queue.contains("--set panel-starve.txt --seeds 12 --seed-base 579000 --arms work/pc-crossv.arms --out ${W}-screen "));
        assertTrue(Files.readString(Path.of("plans/pc-cross.queue")).contains("--seeds 12 --seed-base 576000 "), "fresh seeds");
        assertTrue(queue.contains("\npilot | ") && queue.substring(queue.indexOf("\nscreen | ")).contains("  after: pilot\n"),
            "the screen waits for the pilot");
        assertTrue(queue.contains("if m['cv'] < m['c']-8"), "the pilot's stop rule reads the second build");
        assertTrue(queue.contains("per_robot.py ${W}-screen/arms.tsv --arms cx cv ru"));
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-crossv.queue", queue), "BENCH-245 timing rule");
        assertTrue(queue.contains("set W = work/pc-crossv") && queue.contains("open_results_pr.sh claude/pc-crossv-results"));
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
    }
}
