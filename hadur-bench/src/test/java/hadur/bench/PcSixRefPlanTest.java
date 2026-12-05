package hadur.bench;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** BENCH-323: the six-reference field card (plans/pc-sixref.queue): master and six reference robots across the live field. */
class PcSixRefPlanTest {

    private static List<String> rows(String file) throws IOException {
        return Files.readAllLines(Path.of(file)).stream().filter(l -> !l.isBlank() && !l.startsWith("#")).toList();
    }

    @Test
    @Tag("BENCH-323")
    @DisplayName("pc-sixref: master and six references on the live field, two seeds, then a top-40 replay with truth logs and the head to head, a results PR")
    void sixReferenceCardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-sixref.queue"));
        String version = Files.readString(Path.of("../hadur-robot/pom.xml"))
            .replaceAll("(?s).*<robot.release>(.*?)</robot.release>.*", "$1");
        assertTrue(queue.contains("set V = " + version + "\n"), "the card builds the current release");
        List<String> arms = rows("plans/sixref.arms");
        assertEquals(6, arms.size(), "master and five references; prep adds the removed rival");
        assertTrue(arms.get(0).equals("c | hadur117.Hadur " + version + " | bisect/hadur117.Hadur_" + version + ".jar"));
        List<String> field = rows("panel-sixref.txt").stream().map(l -> l.split("\\|")[0].trim()).toList();
        assertEquals(field.size(), new HashSet<>(field).size(), "no robot twice");
        Set<String> broken = Broken.names(Path.of(Broken.FILE));
        for (String n : field) assertTrue(!broken.contains(n), n + " loads on the bench engine (BENCH-267)");
        for (String ref : List.of("kc.mega.BeepBoop", "jk.mega.DrussGT", "oog.mega.saguaro.Saguaro", "frst.Incognito")) {
            assertTrue(field.stream().noneMatch(n -> n.startsWith(ref)), ref + " is an arm, not a field opponent");
        }
        assertEquals(5, rows("panel-sixref-h2h.txt").size());
        assertTrue(!queue.contains("Umbra") && !Files.readString(Path.of("plans/sixref.arms")).contains("Umbra"), "the removed rival is not named");
        assertTrue(queue.contains("--set panel-sixref.txt --seeds 2 --seed-base 420000 --arms work/pc-sixref.arms"));
        assertTrue(queue.contains("--no-truth-log --set panel-sixref.txt"), "the scan runs without truth logs");
        assertTrue(!queue.contains("set P = --parallel 16 --no-truth-log"), "the top-40 replay and head to head keep their truth logs");
        assertTrue(queue.contains("tools/sixref_rank.py") && queue.contains("--top-set"));
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-sixref.queue", queue), "BENCH-245 timing rule");
        assertTrue(queue.contains("set W = work/pc-sixref") && queue.contains("open_results_pr.sh claude/pc-sixref-results"));
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
    }
}
