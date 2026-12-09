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

/** BENCH-355: the danger-kernel width screen on the six robots with the largest near-aim deficit (plans/pc-near-aim.queue). */
class PcNearAimPlanTest {

    @Test
    @Tag("BENCH-355")
    @DisplayName("pc-near-aim: four arms on six robots, kernel keys for those robots only, truth logs on, near_aim and multiarm reads, a results PR")
    void nearAimCardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-near-aim.queue"));
        String version = Files.readString(Path.of("../hadur-robot/pom.xml"))
            .replaceAll("(?s).*<robot.release>(.*?)</robot.release>.*", "$1");
        assertTrue(queue.contains("set V = " + version + "\n"), "the card builds the current release");
        List<String> arms = Files.readAllLines(Path.of("plans/pc-near-aim.arms")).stream()
            .filter(l -> !l.isBlank() && !l.startsWith("#")).toList();
        assertEquals(List.of("c", "aa", "kn", "kw"), arms.stream().map(l -> l.split(" \\| ")[0]).toList());
        List<String> panel = Files.readAllLines(Path.of("panel-near-aim6.txt")).stream()
            .filter(l -> !l.isBlank() && !l.startsWith("#")).toList();
        assertEquals(6, panel.size());
        for (String file : List.of("near-aim-keys-narrow.txt", "near-aim-keys-wide.txt")) {
            List<String> keys = Files.readAllLines(Path.of(file)).stream()
                .filter(l -> !l.isBlank() && !l.startsWith("#")).toList();
            assertEquals(6, keys.size(), file);
            for (String k : keys) {
                String[] p = k.split(" ", 11);
                assertEquals(11, p.length, k);
                assertTrue(panel.stream().anyMatch(l -> l.startsWith(p[10] + " |")), "key names a panel robot: " + k);
            }
        }
        String shipped = Files.readString(Path.of("../hadur-robot/src/main/java/hadur117/ShieldTableData.java"));
        for (String[] k : new String[][] {{"voidious.Diamond 1.8.22", "1.4"}, {"pc.Wavelet 1.5", "1"}}) {
            String line = shipped.lines().filter(l -> l.trim().startsWith("\"") && l.contains(" " + k[0] + "\"")).findFirst().orElseThrow();
            String[] sp = line.trim().replace("\"", "").replace(",", "").split(" ", 11);
            for (String[] f : new String[][] {{"near-aim-keys-narrow.txt", "0.6"}, {"near-aim-keys-wide.txt", "1.6"}}) {
                String key = Files.readAllLines(Path.of(f[0])).stream().filter(l -> l.endsWith(" " + k[0])).findFirst().orElseThrow();
                String[] kp = key.split(" ", 11);
                assertEquals(String.join(" ", java.util.Arrays.copyOfRange(sp, 0, 9)), String.join(" ", java.util.Arrays.copyOfRange(kp, 0, 9)), "weights master ships kept: " + k[0]);
                assertEquals(Double.parseDouble(sp[9]) * Double.parseDouble(f[1]), Double.parseDouble(kp[9]), 1e-9, "shipped width scaled: " + k[0]);
            }
        }
        assertTrue(queue.contains("SURF_KEY=near-aim-keys-narrow.txt bash ./build-ablation.sh sklist ")
            && queue.contains("SURF_KEY=near-aim-keys-wide.txt bash ./build-ablation.sh sklist,aa"), "both key builds");
        assertTrue(queue.contains("--set panel-near-aim6.txt --seeds 12 --seed-base 640000") && !queue.contains("--no-truth-log --set panel-near-aim6.txt"), "truth logs stay on");
        assertTrue(queue.contains("tools/near_aim.py ${W} c") && queue.contains("data/tools/multiarm.py ${W}/arms.tsv"));
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-near-aim.queue", queue), "BENCH-245 timing rule");
        assertTrue(queue.contains("open_results_pr.sh claude/pc-near-aim-results"));
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
    }
}
