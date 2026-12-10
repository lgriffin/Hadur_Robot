package hadur.bench;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import hadur117.core.shieldmode.OpponentConfig;
import hadur117.core.shieldmode.ShieldList;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** BENCH-373: the stop-go table audit (plans/pc-stopgo-audit.queue): c/aa and an off arm (mov.stop-go=0) on the 90 stop-go table robots, 16 fresh seeds. */
class PcStopGoAuditPlanTest {

    private static List<String> names(String file) throws IOException {
        return Files.readAllLines(Path.of(file)).stream()
            .filter(l -> !l.isBlank() && !l.startsWith("#")).map(l -> l.split("\\|")[0].trim()).toList();
    }

    @Test
    @Tag("BENCH-373")
    @DisplayName("pc-stopgo-audit: own panel and arms; c/aa/off on 16 fresh seeds after the live-match check; a per-robot gate; a results PR")
    void auditCardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-stopgo-audit.queue"));
        String version = Files.readString(Path.of("../hadur-robot/pom.xml"))
            .replaceAll("(?s).*<robot.release>(.*?)</robot.release>.*", "$1");
        assertTrue(queue.contains("set V = " + version + "\n"), "the card builds the current release");
        List<String> panel = names("panel-stopgo-audit.txt");
        assertEquals(panel.size(), new HashSet<>(panel).size(), "no robot twice");
        assertTrue(panel.size() >= 12, "12+ robots for the A/A check");
        Set<String> broken = Broken.names(Path.of(Broken.FILE));
        for (String n : panel) assertTrue(!broken.contains(n), n + " loads on the bench engine (BENCH-267)");
        String arms = Files.readString(Path.of("plans/pc-stopgo-audit.arms"));
        assertTrue(arms.contains("\nc | hadur117.Hadur " + version + " |") && arms.contains("\naa | hadur117.Hadur " + version + "aa |"));
        assertTrue(arms.contains("\noff | hadur117.Hadur " + version + "off |"));
        assertTrue(queue.contains("hadur117.Hadur_${V}off.jar"), "the off jar is checked in prep");
        assertTrue(queue.contains("--set panel-stopgo-audit.txt --seeds 16 --seed-base 236000 --arms plans/pc-stopgo-audit.arms --out ${W}-aud "));
        assertTrue(!queue.contains("per_robot.py") && queue.contains("-table.md --require-aa") && queue.contains("rm -f ${OUT}/*_pc-stopgo-audit-*.md ${OUT}/pc-stopgo-audit-paired.tsv") && queue.contains("--out-tsv ${OUT}/pc-stopgo-audit-paired.tsv"), "paired per-robot tables only, the aa band checked by multiarm --require-aa, old reports cleared before the gate writes");
        assertTrue(queue.contains("arm_pair.py ${W}-aud/arms.tsv --candidate off --baseline $k --out"), "paired seed-by-seed intervals against c and aa");
        assertTrue(queue.contains("an arm lost over 10 percent of its battles"), "the gate checks the battles finished");
        assertTrue(queue.substring(queue.indexOf("\ngate | ")).contains("  after: audit\n"), "the gate waits for the audit");
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-stopgo-audit.queue", queue), "BENCH-245 timing rule");
        List<String> lines = names("plans/stopgo-audit-off.txt");
        assertEquals(panel.size(), lines.size(), "the off list has a line for every panel robot");
        ShieldList list = ShieldList.parse(lines.stream().map(l -> ShieldList.CONFIG_PREFIX + " " + l).toList());
        for (String n : panel) {
            assertEquals(OpponentConfig.parse("mov.stop-go=0").size(), list.configFor(n).size(), "off reaches " + n);
        }
        assertTrue(queue.contains("CONFIG=plans/stopgo-audit-off.txt CONFIG_SUFFIX=off bash ./build-ablation.sh cfglist"));
        assertTrue(queue.contains("set W = work/pc-stopgo-audit") && queue.contains("open_results_pr.sh claude/pc-stopgo-audit-results"));
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
    }
}
