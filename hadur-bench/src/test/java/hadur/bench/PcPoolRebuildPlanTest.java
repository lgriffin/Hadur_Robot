package hadur.bench;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashSet;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** BENCH-462: the pc-pool-rebuild card (REF-2's pair with the KD-tree rebuild, and the rebuild alone, on the surfed-learner pool), plans/pc-pool-rebuild.queue. */
class PcPoolRebuildPlanTest {

    private static List<String> names(String file) throws IOException {
        return Files.readAllLines(Path.of(file)).stream()
            .filter(l -> !l.isBlank() && !l.startsWith("#")).map(l -> l.split("\\|")[0].trim()).toList();
    }

    @Test
    @Tag("BENCH-462")
    @DisplayName("pc-pool-rebuild: a pair line for every pool robot; master, its A/A copy, the pair and the rebuild alone built from the rebuild source on 12 fresh seeds after the live-match check; the pooled gate on both arms; a results PR")
    void cardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-pool-rebuild.queue"));
        String version = Files.readString(Path.of("../hadur-robot/pom.xml"))
            .replaceAll("(?s).*<robot.release>(.*?)</robot.release>.*", "$1");
        assertTrue(queue.contains("set V = " + version + "\n"), "the card builds the current release");
        assertTrue(queue.matches("(?s).*\nset REF = [0-9a-f]{10,40}\n.*"), "the rebuild source is pinned to a commit");
        List<String> panel = names("panel-surfed-pool.txt");
        assertEquals(156, panel.size());
        assertEquals(panel.size(), new HashSet<>(panel).size(), "no robot twice");
        List<String> lines = Files.readAllLines(Path.of("plans/poolrb-pair.cfg")).stream().filter(l -> !l.isBlank()).toList();
        assertEquals(panel.stream().map(n -> "mov.ref=1,mov.ref-aim=1 " + n).toList(), lines, "one pair line per pool robot");
        String arms = Files.readString(Path.of("plans/pc-pool-rebuild.arms"));
        for (String a : new String[] {"c", "aa", "pp", "pq", "rb"}) {
            String sfx = a.equals("c") ? "" : a;
            assertTrue(arms.contains("\n" + a + " | hadur117.Hadur " + version + sfx + " |"), a);
        }
        assertTrue(queue.contains("CONFIG=plans/poolrb-pair.cfg CONFIG_SUFFIX=pq bash ./build-ablation.sh --ref ${REF} cfglist"));
        assertTrue(queue.contains("CONFIG=plans/poolrb-pair.cfg CONFIG_SUFFIX=pp bash ./build-ablation.sh cfglist"), "the pair without the rebuild builds from master");
        assertTrue(queue.contains("stop: skips 200 over 24 arms c aa pq rb"), "pp skips by design and is not watched");
        assertTrue(queue.contains("CONFIG=plans/poolrb-core.cfg CONFIG_SUFFIX=rb bash ./build-ablation.sh --ref ${REF} cfglist"));
        assertTrue(queue.contains("--set panel-surfed-pool.txt --seeds 12 --seed-base 1500000 --arms plans/pc-pool-rebuild.arms --out ${W} "));
        assertTrue(queue.contains("pool_gate.py ${W}/arms.tsv --panel panel-surfed-pool.txt --seeds 12 --arm $a"), "the pooled gate");
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-pool-rebuild.queue", queue), "BENCH-245 timing rule");
        assertTrue(queue.contains("set W = work/pc-pool-rebuild") && queue.contains("open_results_pr.sh claude/pc-pool-rebuild-results"));
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
    }
}
