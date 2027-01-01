package hadur.bench;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.stream.Collectors;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** BENCH-619: per-robot switches on ten robots with a proven rival lead, in two stages (plans/pc-room.queue). */
class PcRoomPlanTest {

    private static List<String> rows(String file) throws IOException {
        return Files.readAllLines(Path.of(file)).stream().filter(l -> !l.isBlank() && !l.startsWith("#")).collect(Collectors.toList());
    }

    @Test
    @Tag("BENCH-619")
    @DisplayName("pc-room: ten robots, 82 robot-switch cells, stage 1 on 16 seeds, the best two a robot to stage 2 on 48 fresh seeds v c and v A/A, rule fixed in the header")
    void twoStageCardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-room.queue"));
        List<String> robots = rows("panel-room.txt");
        assertEquals(10, robots.size(), "ten robots");
        int cells = 0;
        for (String l : robots) {
            String name = l.substring(0, l.indexOf(" | "));
            String key = switch (name) {
                case "synapse.Geomancy 15" -> "geomancy";
                case "cf.OldMan.OldManXP 0.1" -> "oldmanxp";
                case "strider.Festis 1.2.1" -> "festis";
                case "dans.Cinnamon 1.2" -> "cinnamon";
                case "non.mega.NaN 0.1" -> "nan";
                case "stelo.Mirror 1.1" -> "mirror";
                case "mn.micro.perceptual.Mimic 1.0.0" -> "mimic";
                case "ntc.Swim 0.9" -> "swim";
                case "nat.Samekh 0.4" -> "samekh";
                case "suh.mega.WaveSurferPG 1.06" -> "wavesurferpg";
                default -> throw new AssertionError("unknown robot " + name);
            };
            List<String> arms = rows("plans/pc-room-s1-" + key + ".arms");
            assertTrue(arms.get(0).startsWith("c | hadur117.Hadur 3.27.4 | "), "master first: " + key);
            assertTrue(arms.size() >= 2 && arms.stream().noneMatch(a -> a.startsWith("aa | ")), "stage 1 has no A/A copy: " + key);
            cells += arms.size() - 1;
            for (String a : arms.subList(1, arms.size())) {
                String jar = a.substring(a.lastIndexOf(" | bisect/") + 3);
                assertTrue(queue.contains(jar.replace("bisect/hadur117.Hadur_3.27.4", "test -f bisect/hadur117.Hadur_${V}").replace(".jar", ".jar")) , "prep checks " + jar);
            }
            assertTrue(queue.contains("--arms plans/pc-room-s1-" + key + ".arms --out ${W}-s1-" + key), "stage 1 of " + key);
            assertTrue(queue.contains("--seeds 16 --seed-base 4620000 --arms plans/pc-room-s1-" + key + ".arms"), "16 seeds from 4620000");
            assertTrue(queue.contains("--seeds 48 --seed-base 4630000 --arms ${W}/" + key + "-s2.arms --out ${W}-s2-" + key), "stage 2 of " + key + " on fresh seeds");
            assertTrue(queue.contains("room_select.py ${W}-s1-" + key + "/arms.tsv --arms plans/pc-room-s1-" + key + ".arms --control c --seeds 16 --min-pairs 14 --min-lead 0.5 --take 2 --out-arms ${W}/" + key + "-s2.arms"), "the selection rule is fixed in the card");
        }
        assertEquals(82, cells, "robot-switch cells");
        for (String f : List.of("rm1", "rm2", "rm3", "rm4", "rm5", "rm6", "rm7", "rm8", "rm9", "rm10", "rm11", "sp2"))
            assertTrue(Files.exists(Path.of("plans/lineroom-" + f + "-lines.txt")), "line file " + f);
        for (String l : rows("plans/lineroom-rm1-lines.txt")) assertTrue(l.startsWith("gun.peak-k=5 "), l);
        assertTrue(queue.contains("CONFIG=plans/lineroom-rm1-lines.txt CONFIG_SUFFIX=rm1 bash ./build-ablation.sh cfglist") && queue.contains("SHOT_DODGE_PLAN=plans/lineroom-sp2-lines.txt bash ./build-ablation.sh sdplanlist"), "prep builds every arm jar");
        assertTrue(queue.contains("# Selection rule, fixed here") && queue.contains("# Bank rule, fixed here for at most 20 tests") && queue.contains("two-sided 99% Student t"), "the header states both rules");
        assertTrue(queue.contains("hold_read.py ${W}-s2-$r/arms.tsv --all-arms --conf 0.99 --min-lead 1.0 --max-skips 60 --control c --copy aa"), "the read prints both low ends");
        assertTrue(queue.contains("room_select.py --count ${W}-s2-$r/arms.tsv --arms ${W}/$r-s2.arms --seeds 48 --min-ok 44"), "count check");
        assertTrue(queue.contains("over 24 arms c aa ?arm1") && queue.contains("tools/verdict.py ${OUT}/pc-room-$r-hold.md ${OUT}/pc-room-$r-host.md"), "stage-2 skip rule watches every switch arm it may hold, and a switch the host check rejects is no HOLD");
        assertTrue(queue.contains("host_level.py ${W}-s2-$r --control c"), "the opponent's skipped turns are read by arm");
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-room.queue", queue), "BENCH-245 timing rule");
        assertTrue(queue.contains("  after: prep") && queue.contains("  after: read") && queue.contains("open_results_pr.sh claude/pc-room-results"));
        assertTrue(queue.contains("set ALERT = lgriffin") && queue.contains("Why it should win"));
        assertTrue(!queue.contains("skips 60 over 24 arms ln"), "no stale arm names");
    }
}
