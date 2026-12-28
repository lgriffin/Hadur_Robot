package hadur.bench;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** BENCH-632: the pc-nv23b card (plans/pc-nv23b.queue): 250,000 against the shipped 125,000 on the compact tree. */
class PcNv23bPlanTest {

    @Test
    @Tag("BENCH-632")
    @DisplayName("pc-nv23b: master twice at 125,000 and master at 250,000, 48 fresh seeds at a 512M heap, the bank test and a results PR")
    void cardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-nv23b.queue"));
        String version = Files.readString(Path.of("../hadur-robot/pom.xml"))
            .replaceAll("(?s).*<robot.release>(.*?)</robot.release>.*", "$1");
        assertTrue(queue.contains("set V = " + version + "\n"), "the card builds the current release");
        String arms = Files.readString(Path.of("plans/pc-nv23b.arms"));
        assertTrue(arms.contains("\nc | hadur117.Hadur " + version + "bc |") && arms.contains("\naa | hadur117.Hadur " + version + "ba |")
            && arms.contains("\nam | hadur117.Hadur " + version + "bm |"));
        assertTrue(Files.readString(Path.of("plans/nv23-mem.cfg")).contains("\nmov.ref-aim-mem=250000 stelo.NeuroVortex 2.3\n"));
        assertTrue(queue.contains("grep -q \"REF-35\" ../hadur-robot/src/main/java/hadur117/ref/utils/KdTree.java"), "prep checks the compact tree is on master");
        assertTrue(queue.contains("for s in bc ba; do CONFIG=plans/nv20-pre.cfg CONFIG_SUFFIX=$s bash ./build-ablation.sh cfglist")
            && queue.contains("CONFIG=plans/nv23-mem.cfg CONFIG_SUFFIX=bm bash ./build-ablation.sh cfglist"));
        assertTrue(queue.contains("set H = --skip-build --skip-fetch --rounds 35 --cpu-constant live --child-heap 512M\n")
            && queue.contains("scan | ./bench-top20.sh ${H} ${P}"), "the scan runs at the rumble client's heap");
        assertTrue(queue.contains("--set panel-nv23.txt --seeds 48 --seed-base 2810000 --arms plans/pc-nv23b.arms --out ${W}-scan --label pc-nv23b "));
        assertTrue(queue.contains("for a in ('c','aa','am')") && queue.contains("under 46 of 48 finished battles"));
        assertTrue(queue.contains("python3 tools/round_halves.py ${W}-scan --arm am --controls c,aa --skips 60 --out ${OUT}/pc-nv23b-read.md"));
        assertTrue(queue.contains("python3 tools/skip_rate.py ${W}-scan --out ${OUT}/pc-nv23b-skips.md"));
        assertTrue(queue.contains("stop: skips 150 over 24"));
        assertEquals(java.util.List.of(), PcLiveMatchPlanTest.violations("pc-nv23b.queue", queue), "BENCH-245 timing rule");
        assertTrue(queue.contains("set W = work/pc-nv23b\n") && queue.contains("open_results_pr.sh claude/pc-nv23b-results"));
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
    }
}
