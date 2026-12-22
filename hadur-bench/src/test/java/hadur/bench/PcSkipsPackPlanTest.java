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

/** BENCH-512: skipped turns of the pair lines after the one-pass pattern search and the packed leaves, against master before them (plans/pc-skips-pack.queue). */
class PcSkipsPackPlanTest {

    @Test
    @Tag("BENCH-512")
    @DisplayName("pc-skips-pack: master, its A/A copy and master before the two load fixes on fourteen pair robots x 8 seeds from 3680000, skips beside the score")
    void skipsPackCardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-skips-pack.queue"));
        String arms = Files.readString(Path.of("plans/pc-skips-pack.arms"));
        for (String a : List.of("c", "aa", "pf")) assertTrue(arms.contains("\n" + a + " | "), "arm " + a);
        assertTrue(queue.contains("--set panel-skips-pack.txt --seeds 8 --seed-base 3680000 --arms plans/pc-skips-pack.arms"));
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-skips-pack.queue", queue), "BENCH-245 timing rule");
        assertTrue(queue.contains("  after: prep") && queue.contains("  after: livematch") && queue.contains("  after: scan") && queue.contains("  after: read"), "prep, scan, read, pr in a chain");
        assertTrue(queue.contains("open_results_pr.sh claude/pc-skips-pack-results"));
        assertTrue(queue.contains("  stop: skips 300 over 24"), "a skip stop sized for the panel's heaviest skipper");
        java.util.regex.Matcher v = java.util.regex.Pattern.compile("(?m)^set V = (\\S+)$").matcher(queue);
        assertTrue(v.find(), "the queue sets the version");
        String ver = v.group(1);
        assertTrue(arms.contains("\nc | hadur117.Hadur " + ver + " | bisect/hadur117.Hadur_" + ver + ".jar")
            && arms.contains("\naa | hadur117.Hadur " + ver + "aa | bisect/hadur117.Hadur_" + ver + "aa.jar")
            && arms.contains("\npf | hadur117.Hadur " + ver + "qpf | bisect/hadur117.Hadur_" + ver + "qpf.jar"), "every arm is the queue's version");
        assertTrue(queue.contains("test -f bisect/hadur117.Hadur_${V}qpf.jar"), "prep builds the jar the arms file names");
        assertTrue(queue.matches("(?s).*! git show ([0-9a-f]{40}):hadur-robot/src/main/java/hadur117/ref/utils/KdTree.java \\| grep -q 'packedDist' && ! git cat-file -e \\1:hadur-robot/src/main/java/hadur117/ref/move/models/PrefixSearch.java 2>/dev/null && git show \\1:hadur-robot/pom.xml \\| grep -q \"<robot.release>\\$\\{V\\}</robot.release>\" && CONFIG=plans/linesn-pf-lines.txt CONFIG_SUFFIX=qpf bash ./build-ablation.sh --ref \\1 cfglist.*"), "the control's commit has neither fix and the same version");
        assertTrue(queue.matches("(?s).*CONFIG=plans/linesn-pf-lines.txt CONFIG_SUFFIX=qpf bash ./build-ablation.sh --ref [0-9a-f]{40} cfglist.*"), "master before the fixes is built from a pinned commit");
        assertTrue(queue.contains("grep -q 'packedDist' ../hadur-robot/src/main/java/hadur117/ref/utils/KdTree.java")
            && queue.contains("test -f ../hadur-robot/src/main/java/hadur117/ref/move/models/PrefixSearch.java"), "prep checks master has both fixes");
        assertTrue(queue.contains("if (n[a] < 103) exit 1") && queue.contains("c == 3"), "the read needs 103 of 112 battles in each arm");
        assertTrue(queue.contains("multiarm.py ${W}-scan/arms.tsv --require-aa ") && queue.contains("pc-skips-pack-skips.txt") && queue.contains("(limit 60: %s)"), "score table and skips by arm and robot against the limit of 60");
        assertTrue(queue.contains("pf-vc.tsv") && queue.contains("pf-vaa.tsv"), "master before the fixes read against c and against the A/A copy apart");
        String pr = queue.lines().filter(l -> l.startsWith("pr |")).findFirst().orElse("");
        assertTrue(pr.contains("pc-skips-pack-skips.txt") && pr.contains("pc-skips-pack-per-robot-pf-vc.tsv") && pr.contains("pc-skips-pack-per-robot-pf-vaa.tsv") && pr.contains("pc-skips-pack-arms.tsv.gz"), "results PR lists the card's files");
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
        assertEquals(14, Files.readString(Path.of("panel-skips-pack.txt")).lines().filter(l -> !l.isBlank() && !l.startsWith("#")).count(), "fourteen robots");
        String shipped = Files.readString(Path.of("../hadur-robot/src/main/java/hadur117/ShieldTableData.java"));
        for (String l : Files.readAllLines(Path.of("plans/linesn-pf-lines.txt"))) assertTrue(shipped.contains("\"" + l + "\""), "the pre-change arm's line is one master carries: " + l);
    }
}
