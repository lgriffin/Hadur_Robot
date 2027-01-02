package hadur.bench;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.stream.Collectors;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** BENCH-682: the searched third leg on 22 robots that do not play the glide, read on the PC on 32 seeds (plans/pc-third-leg.queue). */
class PcThirdLegPlanTest {

    private static List<String> rows(String file) throws IOException {
        return Files.readAllLines(Path.of(file)).stream().filter(l -> !l.isBlank() && !l.startsWith("#")).collect(Collectors.toList());
    }

    @Test
    @Tag("BENCH-682")
    @DisplayName("pc-third-leg: c = master, aa = its copy, tl = each robot's whole master line plus mov.third=1, 34 seeds, one share rule and the damage read beside it")
    void cardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-third-leg.queue"));
        String arms = "\n" + Files.readString(Path.of("plans/pc-third-leg.arms"));
        for (String a : List.of("c", "aa", "tl")) assertTrue(arms.contains("\n" + a + " | "), "arm " + a);
        assertTrue(arms.contains("bisect/hadur117.Hadur_3.27.4tl.jar") && arms.contains("bisect/hadur117.Hadur_3.27.4aa.jar") && arms.contains("bisect/hadur117.Hadur_3.27.4.jar"), "arms file names the jars prep builds");
        assertTrue(queue.contains("python3 tools/third_leg_lines.py panel-third-leg.txt plans/third-leg-lines.txt && CONFIG=plans/third-leg-lines.txt CONFIG_SUFFIX=tl bash ./build-ablation.sh cfglist > ${W}/build-tl.log 2>&1 && ! grep -q \"would be dropped\" ${W}/build-tl.log"), "prep writes the lines from master and builds tl");
        assertTrue(queue.contains("--set panel-third-leg.txt --seeds 34 --seed-base 5710000 --arms plans/pc-third-leg.arms --out ${W}-scan"), "34 seeds outside the cloud locks");
        assertTrue(queue.contains("read | python3 tools/fault_check.py ${W}-scan && "), "a fault stops the read");
        assertTrue(queue.contains("hold_read.py ${W}-scan/arms.tsv --arm tl --control c --copy aa --max-skips 60 --out ${OUT}/pc-third-leg-hold.md") && queue.contains("third_leg_read.py ${W}-scan/arms.tsv --arm tl --control c --copy aa") && queue.contains("host_level.py ${W}-scan --control c"), "share, damage and the host level are read");
        assertTrue(queue.contains("if (n[a] < 31) exit 1") && queue.contains("want=$((3 * N))"), "31 of 34 battles in each cell");
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-third-leg.queue", queue), "BENCH-245 timing rule");
        for (String after : List.of("prep", "livematch", "scan", "read")) assertTrue(queue.contains("  after: " + after), "chain after " + after);
        assertEquals(1, queue.split("  stop: skips 60 over 100 arms tl\n", -1).length - 1, "a skip stop on the third-leg arm");
        assertTrue(queue.contains("open_results_pr.sh claude/pc-third-leg-results") && queue.contains("Why it could win, and the odds") && queue.contains("set ALERT = lgriffin"));
        assertTrue(!queue.contains("Leigh") && !queue.contains("release trails"), "no names, and no claim that the release trails master");
        List<String> list = rows("plans/pc-run-list.txt");
        assertTrue(list.indexOf("pc-open-lines") < list.indexOf("pc-third-leg"), "after pc-open-lines");

        List<String> panel = rows("panel-third-leg.txt");
        assertEquals(20, panel.size(), "20 robots");
        assertTrue(queue.contains("watch: field=20\n  stop: fails 30\n  stop: dead 8\n  stop: skips 60"), "the scan step watches the panel's size");
        String glide = Files.readString(Path.of("plans/glide-wall-lines.txt")) + Files.readString(Path.of("panel-glide-wall.txt"));
        for (String p : panel) assertTrue(!glide.contains(p.substring(0, p.indexOf(" | "))), "already on a glide card: " + p);
        // every panel robot has a path-mover line on master, so that the third leg is not inert
        String table = Files.readString(Path.of("../hadur-robot/src/main/java/hadur117/ShieldTableData.java")) + Files.readString(Path.of("../hadur-robot/src/main/java/hadur117/ShieldGroupData.java"));
        for (String p : panel) assertTrue(table.contains(p.substring(0, p.indexOf(" | "))), "a line on master for " + p);
    }
}
