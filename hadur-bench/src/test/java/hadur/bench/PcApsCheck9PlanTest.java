package hadur.bench;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** BENCH-667: the pc-aps-check9 card (plans/pc-aps-check9.queue), master against the v3.27.3 release asset and its renamed copy over the 31 Dec field. */
class PcApsCheck9PlanTest {

    @Test
    @Tag("BENCH-667")
    @DisplayName("pc-aps-check9: the release asset by hash (c), its renamed copy (aa), master renamed (m) on the 31 Dec field, 2 fresh seeds, after the live-match check; sick-machine skip rules; a read with no bar; a results PR")
    void cardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-aps-check9.queue"));
        String arms = Files.readString(Path.of("plans/pc-aps-check9.arms"));
        assertTrue(arms.contains("\nc | hadur117.Hadur 3.27.3 | bisect/aps9/hadur117.Hadur_3.27.3.jar\n"), "c plays under the live name");
        assertTrue(arms.contains("\naa | hadur117.Hadur 3.27.3aa | bisect/aps9/hadur117.Hadur_3.27.3aa.jar\n"));
        assertTrue(arms.contains("\nm | hadur117.Hadur 3.27.3m | bisect/aps9/hadur117.Hadur_3.27.3m.jar\n"));
        String jars = Files.readString(Path.of("tools/aps9_jars.sh"));
        assertTrue(jars.contains("REL_SHA=1a36c08e53d2943345821534d620dfd3c8823e255b0f1f7ad7a921bb5da15219"), "the release asset is checked by its hash");
        assertTrue(jars.contains("releases/download/v${REL_V}/hadur117.Hadur_${REL_V}.jar"));
        assertTrue(jars.contains("git rev-parse HEAD > \"$D/m-commit.txt\""), "the commit m was built from is kept");
        assertTrue(jars.contains("hadur117/ref/ --lacks") && jars.contains("hadur117/ref/ --has"));
        assertTrue(queue.contains("(cd .. && mvn -q -DskipTests package) && bash tools/aps9_jars.sh &&"), "m is built from master when the card starts");
        assertTrue(queue.contains("./fetch-opponents.sh --set census-live-31dec.txt &&"), "every jar is fetched before the battles");
        assertTrue(queue.contains("--set census-live-31dec.txt --seeds 2 --seed-base 3930000 --arms plans/pc-aps-check9.arms --out ${W} "));
        assertTrue(queue.contains("--shuffle-jobs\n  after: livematch\n"), "the field waits for the live-match check");
        for (String r : List.of("stop: fails 30", "stop: dead 8", "stop: stall 30m", "stop: aa after 20%",
                "stop: skips 200 over 400 arms c aa m", "stop: skips 80 over 400 rise 2 arms c aa m")) {
            assertTrue(queue.contains("  " + r + "\n"), r);
        }
        assertFalse(queue.contains("stop: skips 60 over 200"), "check 8's level rule stopped a sound run");
        assertFalse(queue.contains("--bar"), "a measurement: no bar");
        assertTrue(queue.contains("multiarm.py") && queue.contains("per_robot.py") && queue.contains("aps_split.py")
            && queue.contains("--prior -0.86") && queue.contains("--commit bisect/aps9/m-commit.txt"));
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-aps-check9.queue", queue), "BENCH-245 timing rule");
        assertTrue(queue.contains("open_results_pr.sh claude/pc-aps-check9-results"));
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
        long field = Files.readAllLines(Path.of("census-live-31dec.txt")).stream()
            .filter(l -> !l.startsWith("#") && !l.isBlank()).count();
        assertEquals(1219, field);
        assertTrue(queue.contains("watch: field=" + field + "\n"));
        String own = Files.readString(Path.of("plans/pc-aps-check9-own.arms"));
        assertTrue(own.contains("\nm | hadur117.Hadur 3.27.3m | bisect/aps9/hadur117.Hadur_3.27.3m.jar\n"));
        assertTrue(own.contains("\no | hadur117.Hadur 3.27.3o | bisect/hadur117.Hadur_3.27.3o.jar\n"));
        assertTrue(queue.contains("python3 tools/own_tables_cfg.py --census census-live-31dec.txt --out-cfg work/aps9-own.cfg --out-set work/aps9-own-panel.txt && CONFIG=$(pwd)/work/aps9-own.cfg CONFIG_SUFFIX=o bash ./build-ablation.sh cfglist &&"),
            "the own-tables lines come from master's source when the card starts, checked, then built");
        assertTrue(queue.contains("--set work/aps9-own-panel.txt --seeds 2 --seed-base 3932000 --arms plans/pc-aps-check9-own.arms --out ${W}-own "));
        assertTrue(queue.contains("--own ${W}-own/arms.tsv --own-panel work/aps9-own-panel.txt"), "the read prices the borrowed tables over the planned panel");
        assertTrue(queue.indexOf("\npr | ") < queue.indexOf("\nown | ") && queue.contains("\n  after: pr\n"),
            "the main results PR comes before the own-tables step, so cutting that step loses nothing else");
        String census = Files.readString(Path.of("census-live-31dec.txt"));
        assertTrue(census.contains("\nfnh.mega.DumDum 2.0 | ") && !census.contains("\nhadur117.Hadur "));
    }
}
