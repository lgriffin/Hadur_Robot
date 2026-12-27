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

/** BENCH-606: the pc-dd19 card (plans/pc-dd19.queue): the reference pair with a hand-back on DumDum 1.9, cap 0.5 and 1.0. */
class PcDd19PlanTest {

    @Test
    @Tag("BENCH-606")
    @DisplayName("pc-dd19: master, its A/A copy and the hand-back at cap 0.5 and 1.0 on 36 fresh seeds against DumDum 1.9, a paired gate and a results PR")
    void cardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-dd19.queue"));
        String version = Files.readString(Path.of("../hadur-robot/pom.xml"))
            .replaceAll("(?s).*<robot.release>(.*?)</robot.release>.*", "$1");
        assertTrue(queue.contains("set V = " + version + "\n"), "the card builds the current release");
        assertEquals("mov.ref=1,mov.ref-aim=1,mov.ref-bail=60 fnh.mega.DumDum 1.9\n", Files.readString(Path.of("plans/dd19-bail.cfg")));
        assertEquals("mov.ref=1,mov.ref-aim=1,mov.ref-bail=60,pow.cap=1.0 fnh.mega.DumDum 1.9\n", Files.readString(Path.of("plans/dd19-bailcap.cfg")));
        assertEquals("fnh.mega.DumDum 1.9 | live-1.9 | fnh.mega.DumDum_1.9.jar\n", Files.readString(Path.of("panel-dd19.txt")));
        String urls = Files.readString(Path.of("opponent-urls.txt"));
        assertTrue(urls.contains("\nfnh.mega.DumDum_1.9.jar https://"), "the 1.9 jar has a URL, so a clean checkout can fetch it");
        assertTrue(queue.contains("./fetch-opponents.sh --set panel-dd19.txt") && queue.contains("test -f opponents/fnh.mega.DumDum_1.9.jar"), "prep fetches 1.9");
        assertTrue(queue.contains("hashlib.sha256(open('opponents/fnh.mega.DumDum_1.9.jar','rb').read()).hexdigest()=='94ec1024839f449d4974464f02b56783ac5b919fb0e76947729ac8fb04c50b86'"), "prep checks the jar's sha256");
        assertTrue(urls.contains("/94ec1024839f449d4974464f02b56783ac5b919fb0e76947729ac8fb04c50b86.jar"), "the URL names the same hash");
        for (String arm : List.of("co", "ca", "po", "pc")) {
            assertTrue(queue.contains("--robot-jar bisect/plain-" + arm + ".jar"), "arm " + arm);
        }
        assertEquals(4, queue.split("--seeds 36 --seed-base 4460000", -1).length - 1, "four runs on the same 36 seeds");
        assertTrue(queue.contains("tools/plain_gate.py ${OUT}/pc-dd19-gate.md ${W}-c ${W}-aa ${W}-po ${W}-pc"));
        assertTrue(queue.contains("--cpu-constant live"), "the live turn time");
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-dd19.queue", queue), "BENCH-245 timing rule");
        assertTrue(queue.contains("set W = work/pc-dd19") && queue.contains("open_results_pr.sh claude/pc-dd19-results"));
        assertTrue(queue.contains("stop: skips 60 over 24") && queue.contains("set ALERT = lgriffin"));
        assertTrue(Files.readString(Path.of("plans/pc-dd18-bail.queue")).contains("Replaced by pc-dd19"), "the old card says which one replaces it");
    }
}
