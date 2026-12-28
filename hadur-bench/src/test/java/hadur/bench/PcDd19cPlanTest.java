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

/** BENCH-631: the pc-dd19c card (plans/pc-dd19c.queue): a power cap of 0.3 in rounds whose enemy opens light, on DumDum 1.9. */
class PcDd19cPlanTest {

    @Test
    @Tag("BENCH-631")
    @DisplayName("pc-dd19c: master twice and master with pow.lo-cap=0.3, 48 fresh seeds against DumDum 1.9, the bank test by halves and a results PR")
    void cardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-dd19c.queue"));
        String version = Files.readString(Path.of("../hadur-robot/pom.xml"))
            .replaceAll("(?s).*<robot.release>(.*?)</robot.release>.*", "$1");
        assertTrue(queue.contains("set V = " + version + "\n"), "the card builds the current release");
        String arms = Files.readString(Path.of("plans/pc-dd19c.arms"));
        assertTrue(arms.contains("\nc | hadur117.Hadur " + version + "mc |") && arms.contains("\naa | hadur117.Hadur " + version + "ma |"));
        assertTrue(arms.contains("\nlc | hadur117.Hadur " + version + "lc |"));
        assertTrue(Files.readString(Path.of("plans/dd19c-cap.cfg")).contains("\npow.lo-cap=0.3,pow.lo-lead=10 fnh.mega.DumDum 1.9\n"),
            "the line names the robot; lines match every version by name");
        assertTrue(queue.contains("set H = --skip-build --skip-fetch --rounds 35 --cpu-constant live --child-heap 512M\n")
            && queue.contains("scan | ./bench-top20.sh ${H} ${P}"), "the scan runs at the rumble client's heap");
        List<String> panel = Files.readAllLines(Path.of("panel-dd19.txt")).stream()
            .filter(l -> !l.isBlank() && !l.startsWith("#")).map(l -> l.split("\\|")[0].trim()).toList();
        assertEquals(List.of("fnh.mega.DumDum 1.9"), panel);
        assertTrue(queue.contains("grep -q \"POW_LO_CAP\""), "prep checks the switch is on master");
        assertTrue(queue.contains("CONFIG=plans/dd19c-cap.cfg CONFIG_SUFFIX=lc bash ./build-ablation.sh cfglist"));
        assertTrue(queue.contains("test -f opponents/fnh.mega.DumDum_1.9.jar"), "prep fetches the robot");
        assertTrue(queue.contains("--set panel-dd19.txt --seeds 48 --seed-base 2800000 --arms plans/pc-dd19c.arms"));
        assertTrue(queue.contains("under 46 of 48 finished battles") && queue.indexOf("under 46 of 48") < queue.indexOf("python3 tools/round_halves.py"));
        assertTrue(queue.contains("python3 tools/round_halves.py ${W}-scan --arm lc --controls c,aa --skips 60 --out ${OUT}/pc-dd19c-read.md"));
        assertTrue(queue.contains("for a in ('c','aa','lc')"));
        assertTrue(queue.contains("stop: skips 150 over 24"));
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-dd19c.queue", queue), "BENCH-245 timing rule");
        assertTrue(queue.contains("set W = work/pc-dd19c") && queue.contains("open_results_pr.sh claude/pc-dd19c-results"));
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
    }
}
