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

/** BENCH-619: close fire at 80 px, alone and with stay, on point-blank shield robots and controls (plans/pc-close-fire.queue). */
class PcCloseFirePlanTest {

    @Test
    @Tag("BENCH-619")
    @DisplayName("pc-close-fire: four arms, 9 robots (5 cf, 1 cfb, 3 ctl) x 48 seeds from 4570000, live-match first, group and per-robot reads, pass rule fixed, a results PR")
    void closeFireCardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-close-fire.queue"));
        String arms = Files.readString(Path.of("plans/pc-close-fire.arms"));
        List<String> lineArms = List.of("k8", "ks");
        for (String a : List.of("c", "aa", "k8", "ks")) assertTrue(arms.contains("\n" + a + " | "), "arm " + a);
        for (String a : lineArms) assertTrue(arms.contains("bisect/hadur117.Hadur_3.27.1" + a + ".jar"), "arms file names the jar prep builds for " + a);
        assertTrue(queue.contains("--set panel-close-fire.txt --seeds 48 --seed-base 4570000 --arms plans/pc-close-fire.arms"));
        assertTrue(queue.contains("for a in k8 ks; do CONFIG=plans/closefire-$a-lines.txt CONFIG_SUFFIX=$a bash ./build-ablation.sh cfglist"));
        assertTrue(queue.contains("test -f bisect/hadur117.Hadur_${V}$a.jar"), "prep checks the jar each suffix builds");
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-close-fire.queue", queue), "BENCH-245 timing rule");
        assertTrue(queue.contains("  after: prep") && queue.contains("  after: livematch") && queue.contains("  after: scan") && queue.contains("  after: read"), "prep, scan, read, pr in a chain");
        assertTrue(queue.contains("  stop: skips 60 over 24 arms k8 ks"), "a skip stop that counts the line arms alone");
        assertTrue(queue.contains("if (n[a] < 46) exit 1") && queue.contains("c == 36"), "the read needs 46 of 48 battles in each arm and robot cell");
        assertTrue(queue.contains("for g in cf ctl") && queue.contains("multiarm.py ${W}/arms-$g.tsv --require-aa") && queue.contains("pooled_read.py ${W}/arms-$g.tsv --arm $a --control c --copy aa"), "group reads for test robots and controls");
        assertTrue(queue.contains("arm_pair") && queue.contains("('ks', 'k8')"), "per-robot paired reads v c, v aa and ks v k8");
        assertTrue(queue.contains("PREDICTION") && Files.exists(Path.of("plans/pc-close-fire-approach.tsv")), "prediction written before the run");
        assertTrue(queue.contains("PASS RULE") && queue.contains("99.5% low end") && queue.contains("above -0.5"), "pass rule fixed in the card");
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
        String pr = queue.lines().filter(l -> l.startsWith("pr |")).findFirst().orElse("");
        assertTrue(pr.contains("open_results_pr.sh claude/pc-close-fire-results"));
        assertTrue(pr.contains("pc-close-fire-pairs.tsv") && pr.contains("pc-close-fire-pooled-cf-k8.md") && pr.contains("pc-close-fire-pooled-ctl-ks.md"), "results PR lists the paired and pooled reads");
        assertTrue(pr.contains("pc-close-fire-multiarm-cf.md") && pr.contains("pc-close-fire-multiarm-ctl.md") && pr.contains("pc-close-fire-skips.txt"));
        List<String> panel = Files.readAllLines(Path.of("panel-close-fire.txt")).stream().filter(l -> !l.isBlank() && !l.startsWith("#")).toList();
        assertEquals(5, panel.stream().filter(l -> l.contains(" | cf | ")).count(), "5 test robots");
        assertEquals(3, panel.stream().filter(l -> l.contains(" | ctl | ")).count(), "3 controls");
        assertEquals(1, panel.stream().filter(l -> l.startsWith("sheldor.nano.PointInLineRRAL 1.0.0 | cfb | ")).count(), "PointInLineRRAL on its own rule");
        for (String a : lineArms) {
            List<String> lines = Files.readAllLines(Path.of("plans/closefire-" + a + "-lines.txt")).stream().filter(l -> !l.isBlank()).toList();
            assertEquals(9, lines.size(), a + " has a line for every robot");
            for (String l : lines) {
                String name = l.substring(l.indexOf(' ') + 1);
                assertTrue(panel.stream().anyMatch(p -> p.startsWith(name + " | ")), "panel carries " + name);
                assertTrue(l.startsWith(a.equals("k8") ? "shd.close-fire=80 " : "shd.close-fire=80,shd.stay=2000 "), "line form " + l);
            }
        }
    }
}
