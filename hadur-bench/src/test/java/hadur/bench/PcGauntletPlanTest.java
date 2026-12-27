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

/** BENCH-610: the pc-gauntlet card (plans/pc-gauntlet.queue): the version-proof controller on every NeuroVortex and DumDum version. */
class PcGauntletPlanTest {

    @Test
    @Tag("BENCH-610")
    @DisplayName("pc-gauntlet: master, its A/A copy, the controller lines and the plain race and hand-back lines on 16 fresh seeds, a family gate and a results PR")
    void cardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-gauntlet.queue"));
        String version = Files.readString(Path.of("../hadur-robot/pom.xml"))
            .replaceAll("(?s).*<robot.release>(.*?)</robot.release>.*", "$1");
        assertTrue(queue.contains("set V = " + version + "\n"), "the card builds the current release");
        List<String> ctl = Files.readAllLines(Path.of("plans/gauntlet-ctl.cfg"));
        assertEquals(7, ctl.size(), "one line a version");
        for (String v : List.of("1.8", "1.9", "2.0", "2.1")) {
            assertTrue(ctl.contains("mov.plan-race=1,mov.plan-h=4 stelo.NeuroVortex " + v), "NeuroVortex " + v);
        }
        for (String v : List.of("1.7", "1.8", "1.9")) {
            assertTrue(ctl.contains("mov.ref=1,mov.ref-aim=1,mov.ref-bail=60,mov.plan-h=4 fnh.mega.DumDum " + v), "DumDum " + v);
        }
        assertEquals(List.of("mov.ref=1,mov.ref-aim=1,mov.ref-bail=60 fnh.mega.DumDum 1.7",
            "mov.ref=1,mov.ref-aim=1,mov.ref-bail=60 fnh.mega.DumDum 1.8",
            "mov.ref=1,mov.ref-aim=1,mov.ref-bail=60 fnh.mega.DumDum 1.9"), Files.readAllLines(Path.of("plans/gauntlet-hb.cfg")));
        assertEquals(List.of("stelo.NeuroVortex 1.8", "stelo.NeuroVortex 1.9", "stelo.NeuroVortex 2.0", "stelo.NeuroVortex 2.1"),
            Files.readAllLines(Path.of("plans/gauntlet-race.txt")));
        assertEquals(7, Files.readAllLines(Path.of("panel-gauntlet.txt")).stream().filter(l -> !l.startsWith("#")).count());
        assertEquals(4, Files.readAllLines(Path.of("panel-gauntlet-nv.txt")).stream().filter(l -> !l.startsWith("#")).count());
        assertEquals(3, Files.readAllLines(Path.of("panel-gauntlet-dd.txt")).stream().filter(l -> !l.startsWith("#")).count());
        for (String arm : List.of("c", "aa", "ct", "rc", "hb")) {
            assertTrue(queue.contains("--robot-jar bisect/plain-" + arm + ".jar"), "arm " + arm);
        }
        assertEquals(5, queue.split("--seeds 16 --seed-base 4760000", -1).length - 1, "five runs on the same 16 seeds");
        assertTrue(queue.contains("set BASE = ") && queue.contains("git checkout -q ${BASE}") && queue.lines().filter(l -> l.startsWith("prep |")).noneMatch(l -> l.contains("git checkout -q master")) && queue.contains("&& git checkout -q master"), "every jar is built from a pinned commit, so a line banked on master later cannot move the master arm");
        assertTrue(queue.contains("--set panel-gauntlet.txt --seeds 16"), "master, A/A and controller on the full panel");
        assertTrue(queue.contains("tools/gauntlet_gate.py --panel panel-gauntlet.txt ${OUT}/pc-gauntlet-gate.md ${W}-c ${W}-aa ${W}-ct ${W}-rc ${W}-hb"));
        assertTrue(queue.contains("hashlib.sha256(open('opponents/fnh.mega.DumDum_1.9.jar','rb').read()).hexdigest()=='94ec1024839f449d4974464f02b56783ac5b919fb0e76947729ac8fb04c50b86'"), "prep checks the 1.9 jar's sha256");
        assertTrue(queue.contains("--cpu-constant live"), "the live turn time");
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-gauntlet.queue", queue), "BENCH-245 timing rule");
        assertTrue(queue.contains("set W = work/pc-gauntlet") && queue.contains("open_results_pr.sh claude/pc-gauntlet-results"));
        assertTrue(queue.contains("stop: skips 150 over 24") && queue.contains("stop: skips 60 over 24") && queue.contains("set ALERT = lgriffin"));
    }
}
