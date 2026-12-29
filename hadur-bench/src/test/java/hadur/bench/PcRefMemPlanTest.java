package hadur.bench;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** BENCH-635: the pc-ref-mem card (plans/pc-ref-mem.queue): 250,000 points a tree on DrussGT 4.0.0 and PokerFace 1.9.1. */
class PcRefMemPlanTest {

    @Test
    @Tag("BENCH-635")
    @DisplayName("pc-ref-mem: master twice and master at 250,000 on two robots, 48 fresh seeds at a 512M heap, a per-robot bank rule and a results PR")
    void cardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-ref-mem.queue"));
        String version = Files.readString(Path.of("../hadur-robot/pom.xml"))
            .replaceAll("(?s).*<robot.release>(.*?)</robot.release>.*", "$1");
        assertTrue(queue.contains("set V = " + version + "\n"), "the card builds the current release");
        String arms = Files.readString(Path.of("plans/pc-ref-mem.arms"));
        assertTrue(arms.contains("\nc | hadur117.Hadur " + version + "rc |") && arms.contains("\naa | hadur117.Hadur " + version + "ra |")
            && arms.contains("\nam | hadur117.Hadur " + version + "rm |"));
        String cfg = Files.readString(Path.of("plans/refmem.cfg"));
        assertTrue(cfg.contains("\nmov.ref-aim-mem=250000 jk.mega.DrussGT 4.0.0\n") && cfg.contains("\nmov.ref-aim-mem=250000 nn.PokerFace 1.9.1\n"));
        String panel = Files.readString(Path.of("panel-refmem.txt"));
        assertEquals(2, panel.lines().filter(l -> !l.isBlank() && !l.startsWith("#")).count(), "keyed to the two robots only");
        assertTrue(queue.contains("grep -q \"REF-35\" ../hadur-robot/src/main/java/hadur117/ref/utils/KdTree.java"), "prep checks the compact tree is on master");
        assertTrue(queue.contains("for s in rc ra; do CONFIG=plans/nv20-pre.cfg CONFIG_SUFFIX=$s bash ./build-ablation.sh cfglist")
            && queue.contains("CONFIG=plans/refmem.cfg CONFIG_SUFFIX=rm bash ./build-ablation.sh cfglist"));
        assertTrue(queue.contains("set H = --skip-build --skip-fetch --rounds 35 --cpu-constant live --child-heap 512M\n")
            && queue.contains("scan | ./bench-top20.sh ${H} ${P}"), "the scan runs at the rumble client's heap");
        assertTrue(queue.contains("--set panel-refmem.txt --seeds 48 --seed-base 2850000 --arms plans/pc-ref-mem.arms --out ${W}-scan --label pc-ref-mem "));
        assertTrue(queue.contains("if (n[a] < 46) exit 1}; exit !(o && p && c == 6)"), "the read stops unless each of the 6 cells has 46 battles");
        assertTrue(queue.contains("python3 tools/hold_read.py ${W}-scan/arms.tsv --arm am --control c --copy aa --conf 0.95 --max-skips 60"));
        assertTrue(queue.contains("python3 tools/skip_rate.py ${W}-scan --out ${OUT}/pc-ref-mem-skips.md"));
        assertTrue(queue.contains("stop: skips 150 over 24"));
        assertEquals(java.util.List.of(), PcLiveMatchPlanTest.violations("pc-ref-mem.queue", queue), "BENCH-245 timing rule");
        assertTrue(queue.contains("set W = work/pc-ref-mem\n") && queue.contains("open_results_pr.sh claude/pc-ref-mem-results"));
        assertTrue(queue.contains("Why it should win") && queue.contains("Bank rule, fixed here before the run") && queue.contains("set ALERT = lgriffin"));
    }
}
