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

/** BENCH-637: the pc-inc-lift card (plans/pc-inc-lift.queue): the 0.1 power cap lifted at a 30 and a 20 point energy lead, on Incognito 1.1. */
class PcIncLiftPlanTest {

    @Test
    @Tag("BENCH-637")
    @DisplayName("pc-inc-lift: master twice and master with the cap lifted at 30 and at 20 points, 48 fresh seeds against Incognito 1.1, the bank test by halves and a results PR")
    void cardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-inc-lift.queue"));
        String version = Files.readString(Path.of("../hadur-robot/pom.xml"))
            .replaceAll("(?s).*<robot.release>(.*?)</robot.release>.*", "$1");
        assertTrue(queue.contains("set V = " + version + "\n"), "the card builds the current release");
        String arms = Files.readString(Path.of("plans/pc-inc-lift.arms"));
        assertTrue(arms.contains("\nc | hadur117.Hadur " + version + "mc |") && arms.contains("\naa | hadur117.Hadur " + version + "ma |"));
        assertTrue(arms.contains("\nl3 | hadur117.Hadur " + version + "l3 |") && arms.contains("\nl2 | hadur117.Hadur " + version + "l2 |"));
        assertTrue(Files.readString(Path.of("plans/inc-lift-l30.cfg")).contains("\npow.cap-lead=30,pow.lead-slope=0.03,pow.lead-base=0.1 frst.Incognito 1.1\n")
            && Files.readString(Path.of("plans/inc-lift-l20.cfg")).contains("\npow.cap-lead=20,pow.lead-slope=0.03,pow.lead-base=0.1 frst.Incognito 1.1\n"),
            "the lines name the robot; lines match every version by name");
        assertTrue(queue.contains("set H = --skip-build --skip-fetch --rounds 35 --cpu-constant live --child-heap 512M\n")
            && queue.contains("scan | ./bench-top20.sh ${H} ${P}"), "the scan runs at the rumble client's heap");
        List<String> panel = Files.readAllLines(Path.of("panel-inc-lift.txt")).stream()
            .filter(l -> !l.isBlank() && !l.startsWith("#")).map(l -> l.split("\\|")[0].trim()).toList();
        assertEquals(List.of("frst.Incognito 1.1"), panel);
        assertTrue(queue.contains("grep -q \"POW_CAP_LEAD\""), "prep checks the switch is on master");
        assertTrue(queue.contains("CONFIG=plans/inc-lift-l30.cfg CONFIG_SUFFIX=l3 bash ./build-ablation.sh cfglist") && queue.contains("CONFIG=plans/inc-lift-l20.cfg CONFIG_SUFFIX=l2 bash ./build-ablation.sh cfglist"));
        assertTrue(queue.contains("test -f opponents/frst.Incognito_1.1.jar"), "prep fetches the robot");
        assertTrue(queue.contains("--set panel-inc-lift.txt --seeds 48 --seed-base 2810000 --arms plans/pc-inc-lift.arms"));
        assertTrue(queue.contains("under 46 of 48 finished battles") && queue.indexOf("under 46 of 48") < queue.indexOf("python3 tools/round_halves.py"));
        assertTrue(queue.contains("python3 tools/round_halves.py ${W}-scan --arm l3 --controls c,aa --skips 60 --out ${OUT}/pc-inc-lift-read-l3.md"));
        assertTrue(queue.contains("for a in ('c','aa','l3','l2')"));
        assertTrue(queue.contains("stop: skips 150 over 24"));
        assertTrue(queue.contains("scang | ./bench-top20.sh ${H} ${P} --set panel-grande-lift.txt --seeds 48 --seed-base 2820000 --arms plans/pc-grande-lift.arms")
            && queue.contains("python3 tools/round_halves.py ${W}-scang --arm l3 --controls c,aa --skips 60"), "Grande has its own scan and bank test");
        assertTrue(Files.readString(Path.of("plans/inc-lift-l30.cfg")).contains("\npow.cap-lead=30,pow.lead-slope=0.03,pow.lead-base=0.3 legrande.Grande 1.8\n"));
        assertEquals(List.of("legrande.Grande 1.8"), Files.readAllLines(Path.of("panel-grande-lift.txt")).stream()
            .filter(l -> !l.isBlank() && !l.startsWith("#")).map(l -> l.split("\\|")[0].trim()).toList());
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-inc-lift.queue", queue), "BENCH-245 timing rule");
        assertTrue(queue.contains("set W = work/pc-inc-lift") && queue.contains("open_results_pr.sh claude/pc-inc-lift-results"));
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
    }
}
