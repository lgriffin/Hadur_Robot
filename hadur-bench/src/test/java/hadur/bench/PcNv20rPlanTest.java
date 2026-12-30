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

/** BENCH-604: the pc-nv20r card (plans/pc-nv20r.queue): REF-30 and the NeuroVortex energy race on 2.0 and 1.8, alone and together. */
class PcNv20rPlanTest {

    @Test
    @Tag("BENCH-604")
    @DisplayName("pc-nv20r: master before REF-30 twice, REF-30 alone, the race line alone and both on 24 fresh seeds against 2.0 and 1.8, a skips table and a results PR")
    void cardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-nv20r.queue"));
        String version = Files.readString(Path.of("../hadur-robot/pom.xml"))
            .replaceAll("(?s).*<robot.release>(.*?)</robot.release>.*", "$1");
        assertTrue(queue.contains("set V = " + version + "\n"), "the card builds the current release");
        String arms = Files.readString(Path.of("plans/pc-nv20r.arms"));
        assertTrue(arms.contains("\nc | hadur117.Hadur " + version + "rc |") && arms.contains("\naa | hadur117.Hadur " + version + "ra |"));
        assertTrue(arms.contains("\nfx | hadur117.Hadur " + version + " |"), "fx is master");
        assertTrue(arms.contains("\nrs | hadur117.Hadur " + version + "rs |") && arms.contains("\nfr | hadur117.Hadur " + version + "fr |"));
        assertEquals("stelo.NeuroVortex 2.0\n", Files.readString(Path.of("plans/nv20-race.txt")));
        assertTrue(Files.readString(Path.of("plans/nv20-pre.cfg")).endsWith("\nzz.none=1 nobody\n"), "the pre-fix copies change nothing");
        List<String> panel = Files.readAllLines(Path.of("panel-nv20.txt")).stream()
            .filter(l -> !l.isBlank() && !l.startsWith("#")).map(l -> l.split("\\|")[0].trim()).toList();
        assertEquals(List.of("stelo.NeuroVortex 2.0", "stelo.NeuroVortex 1.8"), panel);
        String urls = Files.readString(Path.of("opponent-urls.txt"));
        assertTrue(urls.contains("\nstelo.NeuroVortex_2.0.jar https://") && urls.contains("\nstelo.NeuroVortex_1.8.jar https://"), "the jars have URLs");
        assertTrue(queue.contains("grep -q \"slowStepWallDamage\" ../hadur-robot/src/main/java/hadur117/ref/game/GameState.java"), "prep checks master carries REF-30");
        assertTrue(queue.contains("RACE_POWER=plans/nv20-race.txt RACE_POWER_SUFFIX=rs bash ./build-ablation.sh --ref d8c7851e236 rplist") && queue.contains("RACE_POWER=plans/nv20-race.txt RACE_POWER_SUFFIX=fr bash ./build-ablation.sh rplist"));
        assertTrue(queue.contains("for s in rc ra; do CONFIG=plans/nv20-pre.cfg CONFIG_SUFFIX=$s bash ./build-ablation.sh --ref d8c7851e236 cfglist"));
        assertTrue(queue.contains("test -f opponents/stelo.NeuroVortex_2.0.jar && test -f opponents/stelo.NeuroVortex_1.8.jar"), "prep fetches both robots");
        assertTrue(queue.contains("--set panel-nv20.txt --seeds 24 --seed-base 2690000 --arms plans/pc-nv20r.arms"));
        assertTrue(queue.contains("under 22 of 24 finished battles on an arm") && queue.indexOf("under 22 of 24") < queue.indexOf("multiarm.py"));
        assertTrue(queue.contains("multiarm.py ${W}-scan/arms.tsv --require-aa") && queue.contains("for a in fx rs fr; do") && queue.contains("arms-$a-vc.tsv") && queue.contains("arms-$a-vaa.tsv"));
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-nv20r.queue", queue), "BENCH-245 timing rule");
        assertTrue(queue.contains("set W = work/pc-nv20r") && queue.contains("open_results_pr.sh claude/pc-nv20r-results"));
        assertTrue(queue.contains("python3 tools/skip_rate.py ${W}-scan --out ${OUT}/pc-nv20r-skips.md") && queue.contains("${OUT}/pc-nv20r-skips.md\n"), "the read writes the skip rates and the PR carries them");
        assertTrue(queue.contains("stop: skips 150 over 24"), "the skips stop allows the longer rounds");
        assertTrue(queue.contains("Why it is run") && queue.contains("set ALERT = lgriffin"));
    }
}
