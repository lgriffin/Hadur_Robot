package hadur.bench;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** BENCH-647: the pc-dg401-pk card (plans/pc-dg401-pk.queue): the main gun's peak pick at 1, 2 and 3 on DrussGT 4.0.1. */
class PcDg401PkPlanTest {

    @Test
    @Tag("BENCH-647")
    @DisplayName("pc-dg401-pk: master twice and the peak pick at 1, 2 and 3 on DrussGT 4.0.1, 24 fresh seeds at a 512M heap, a 99% bank rule and a results PR")
    void cardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-dg401-pk.queue"));
        String version = Files.readString(Path.of("../hadur-robot/pom.xml"))
            .replaceAll("(?s).*<robot.release>(.*?)</robot.release>.*", "$1");
        assertTrue(queue.contains("set V = " + version + "\n"), "the card builds the current release");
        String arms = Files.readString(Path.of("plans/pc-dg401-pk.arms"));
        for (String s : new String[] {"c|pc", "aa|pa", "k1|p1", "k2|p2", "k3|p3"}) {
            String[] p = s.split("\\|");
            assertTrue(arms.contains("\n" + p[0] + " | hadur117.Hadur " + version + p[1] + " |"), "arm " + p[0]);
        }
        for (int k = 1; k <= 3; k++) {
            String cfg = Files.readString(Path.of("plans/dg401pk" + k + ".cfg"));
            assertTrue(cfg.contains("\ngun.peak-k=" + k + " jk.mega.DrussGT 4.0.1\n"), "line " + k);
            assertTrue(queue.contains("CONFIG=plans/dg401pk$k.cfg CONFIG_SUFFIX=p$k bash ./build-ablation.sh cfglist"));
        }
        assertTrue(queue.contains("for s in pc pa; do CONFIG=plans/nv20-pre.cfg CONFIG_SUFFIX=$s bash ./build-ablation.sh cfglist"));
        String panel = Files.readString(Path.of("panel-dg401pk.txt"));
        assertEquals(1, panel.lines().filter(l -> !l.isBlank() && !l.startsWith("#")).count(), "DrussGT 4.0.1 alone");
        assertTrue(panel.contains("jk.mega.DrussGT 4.0.1 | dg401pk | jk.mega.DrussGT_4.0.1.jar"));
        assertTrue(queue.contains("set H = --skip-build --skip-fetch --rounds 35 --cpu-constant live --child-heap 512M\n")
            && queue.contains("scan | ./bench-top20.sh ${H} ${P}"), "the scan runs at the rumble client's heap");
        assertTrue(queue.contains("--set panel-dg401pk.txt --seeds 24 --seed-base 4960000 --arms plans/pc-dg401-pk.arms --out ${W}-scan --label pc-dg401-pk "));
        assertTrue(queue.contains("if (n[a] < 22) exit 1}; exit !(o && p && c == 5)"), "the read stops unless each of the 5 cells has 22 battles");
        assertTrue(queue.contains("python3 tools/hold_read.py ${W}-scan/arms.tsv --all-arms --control c --copy aa --conf 0.99 --max-skips 60"));
        assertTrue(queue.contains("python3 tools/skip_rate.py ${W}-scan --out ${OUT}/pc-dg401-pk-skips.md"));
        assertTrue(queue.contains("stop: skips 150 over 24"));
        assertEquals(java.util.List.of(), PcLiveMatchPlanTest.violations("pc-dg401-pk.queue", queue), "BENCH-245 timing rule");
        assertTrue(queue.contains("set W = work/pc-dg401-pk\n") && queue.contains("open_results_pr.sh claude/pc-dg401-pk-results"));
        assertTrue(queue.contains("Why it should win") && queue.contains("Bank rule, fixed here before the run") && queue.contains("set ALERT = lgriffin"));
    }
}
