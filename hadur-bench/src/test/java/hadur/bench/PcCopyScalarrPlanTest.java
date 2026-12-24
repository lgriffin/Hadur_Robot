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

/** BENCH-457: the gun copy's pass family on ScalarR (plans/pc-copy-scalarr.queue): c, its A/A copy, the copy arm and the copy with its runner-up aim. */
class PcCopyScalarrPlanTest {

    @Test
    @Tag("BENCH-457")
    @DisplayName("pc-copy-scalarr: five arms, one robot x 24 seeds from 2210000, live-match first, per-robot reads v c and v A/A, a results PR")
    void copyScalarrCardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-copy-scalarr.queue"));
        String arms = Files.readString(Path.of("plans/pc-copy-scalarr.arms"));
        for (String a : List.of("c", "aa", "cp", "ca", "c2")) assertTrue(arms.contains("\n" + a + " | "), "arm " + a);
        assertTrue(queue.contains("--set panel-copy-scalarr.txt --seeds 24 --seed-base 2210000 --arms plans/pc-copy-scalarr.arms"));
        assertTrue(queue.contains("COPY_LIST=plans/copyscalarr-lines.txt bash ./build-ablation.sh copylist"));
        assertTrue(queue.contains("test -f bisect/hadur117.Hadur_${V}cpl.jar") && arms.contains("bisect/hadur117.Hadur_3.27.1cpl.jar"), "prep checks the jar the arms file names");
        assertTrue(queue.contains("COPY_LIST=plans/copyscalarr-alt-lines.txt COPY_SUFFIX=cal bash ./build-ablation.sh copylist"));
        assertTrue(queue.contains("test -f bisect/hadur117.Hadur_${V}cal.jar") && arms.contains("bisect/hadur117.Hadur_3.27.1cal.jar"), "prep checks the runner-up jar the arms file names");
        assertTrue(queue.contains("grep -q runnerUp ../hadur-core/src/main/java/hadur117/core/physics/PassCopy.java && grep -q MAX_ALTS ../hadur-core/src/main/java/hadur117/core/physics/GunCopy.java"), "prep needs a master with COPY-4's alt=<n>");
        assertTrue(queue.contains("COPY_LIST=plans/copyscalarr-alt2-lines.txt COPY_SUFFIX=ca2 bash ./build-ablation.sh copylist"));
        assertTrue(queue.contains("test -f bisect/hadur117.Hadur_${V}ca2.jar") && arms.contains("bisect/hadur117.Hadur_3.27.1ca2.jar"), "prep checks the two-aim jar the arms file names");
        assertEquals(1, Files.readAllLines(Path.of("plans/copyscalarr-alt2-lines.txt")).stream().filter(l -> l.startsWith("pass;k=100;near=11;lag=1;alt=2 aaa.r.ScalarR ")).count(), "one two-aim line");
        assertTrue(queue.contains("for a in cp ca c2; do"), "every copy arm is read");
        assertTrue(Files.readString(Path.of("build-ablation.sh")).contains("${COPY_SUFFIX:-cpl}"), "a second copy list builds under its own suffix");
        assertEquals(1, Files.readAllLines(Path.of("plans/copyscalarr-alt-lines.txt")).stream().filter(l -> l.startsWith("pass;k=100;near=11;lag=1;alt=1 aaa.r.ScalarR ")).count(), "one runner-up line");
        assertTrue(queue.contains("multiarm.py ${W}-scan/arms.tsv --require-aa") && queue.contains("arms-$a-vc.tsv") && queue.contains("arms-$a-vaa.tsv"));
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-copy-scalarr.queue", queue), "BENCH-245 timing rule");
        assertTrue(queue.contains("  after: prep") && queue.contains("  after: livematch") && queue.contains("  after: scan") && queue.contains("  after: read"), "prep, scan, read, pr in a chain");
        String pr = queue.lines().filter(l -> l.startsWith("pr |")).findFirst().orElse("");
        assertTrue(pr.contains("open_results_pr.sh claude/pc-copy-scalarr-results") && pr.contains("pc-copy-scalarr-per-robot-cp-vc.tsv") && pr.contains("pc-copy-scalarr-per-robot-cp-vaa.tsv") && pr.contains("pc-copy-scalarr-per-robot-ca-vc.tsv") && pr.contains("pc-copy-scalarr-per-robot-ca-vaa.tsv") && pr.contains("pc-copy-scalarr-per-robot-c2-vc.tsv") && pr.contains("pc-copy-scalarr-per-robot-c2-vaa.tsv"));
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
        assertEquals(1, Files.readString(Path.of("panel-copy-scalarr.txt")).lines().filter(l -> !l.isBlank() && !l.startsWith("#")).count(), "one robot");
        List<String> lines = Files.readAllLines(Path.of("plans/copyscalarr-lines.txt"));
        assertEquals(1, lines.stream().filter(l -> l.startsWith("pass;k=100;near=11;lag=1 aaa.r.ScalarR ")).count(), "one copy line");
    }
}
