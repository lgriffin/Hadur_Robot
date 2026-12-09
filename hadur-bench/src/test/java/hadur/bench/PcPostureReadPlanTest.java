package hadur.bench;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Stream;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/**
 * BENCH-369: the posture read (plans/pc-posture-read.queue): master, BeepBoop and DrussGT on the hard robots that have no
 * table on record, truth logs on, then one row a robot with the posture its read gives it.
 */
class PcPostureReadPlanTest {

    private static final Path QUEUE = Path.of("plans/pc-posture-read.queue");
    private static final Path LOCAL = Path.of("../docs/bench/local");
    private static final List<String> REFERENCES = List.of("kc.mega.BeepBoop 2.0", "jk.mega.DrussGT 3.1.20");

    /** A robot's name as the bench writes it into a battle folder's name, which is how the read's tables spell it. */
    private static String slug(String name) {
        return name.trim().replaceAll("[^A-Za-z0-9.]+", "_");
    }

    /** A tab-separated table as one map a row, keyed by its header. */
    private static List<Map<String, String>> table(Path file) throws IOException {
        List<String> lines = Files.readAllLines(file);
        String[] head = lines.get(0).split("\t", -1);
        List<Map<String, String>> rows = new ArrayList<>();
        for (String line : lines.subList(1, lines.size())) {
            if (line.isBlank()) continue;
            String[] cells = line.split("\t", -1);
            Map<String, String> row = new LinkedHashMap<>();
            for (int i = 0; i < head.length; i++) row.put(head[i], i < cells.length ? cells[i] : "");
            rows.add(row);
        }
        return rows;
    }

    /** The opponents master scores under 90 against on pc-aps-check3: the control's score plus the master arm's difference. */
    private static Map<String, String> under90() throws IOException {
        Map<String, String> out = new LinkedHashMap<>();
        for (Map<String, String> r : table(LOCAL.resolve("pc-aps-check3-per-robot.tsv"))) {
            if (r.get("control").isEmpty() || r.get("m_minus_c").isEmpty()) continue;
            if (Double.parseDouble(r.get("control")) + Double.parseDouble(r.get("m_minus_c")) < 90) {
                out.put(slug(r.get("opponent")), r.get("opponent"));
            }
        }
        return out;
    }

    private static List<String[]> panel() throws IOException {
        List<String[]> rows = new ArrayList<>();
        for (String line : Files.readAllLines(Path.of("panel-posture-read.txt"))) {
            if (line.isBlank() || line.startsWith("#")) continue;
            String[] f = line.split(" \\| ");
            assertEquals(3, f.length);
            rows.add(f);
        }
        return rows;
    }

    private static String step(String queue, String name) {
        int at = queue.indexOf("\n" + name + " | ");
        assertTrue(at >= 0, name);
        int end = queue.indexOf("\n\n", at + 1);
        return queue.substring(at + 1, end < 0 ? queue.length() : end);
    }

    @Test
    @Tag("BENCH-369")
    @DisplayName("pc-posture-read: three arms on the panel, truth logs on, behind the live-match check, four tables, the read, a results PR")
    void cardIsComplete() throws IOException {
        String queue = Files.readString(QUEUE);
        String version = Files.readString(Path.of("../hadur-robot/pom.xml"))
            .replaceAll("(?s).*<robot.release>(.*?)</robot.release>.*", "$1");
        assertTrue(queue.contains("set V = " + version + "\n"), "the card builds the current release");
        List<String> arms = Files.readAllLines(Path.of("plans/pc-posture-read.arms")).stream()
            .filter(l -> !l.isBlank() && !l.startsWith("#")).toList();
        assertEquals(List.of("c", "bb", "dg"), arms.stream().map(l -> l.split(" \\| ")[0]).toList());
        assertEquals("c | hadur117.Hadur " + version + " | bisect/hadur117.Hadur_" + version + ".jar", arms.get(0));
        for (int i = 0; i < REFERENCES.size(); i++) {
            assertEquals(REFERENCES.get(i), arms.get(i + 1).split(" \\| ")[1]);
        }
        String scan = step(queue, "scan");
        assertTrue(scan.contains("--set panel-posture-read.txt --seeds 4 --seed-base 712000 --arms plans/pc-posture-read.arms"
            + " --out ${W}-scan ") && !scan.contains("--no-truth-log"), "truth logs stay on");
        assertTrue(scan.contains("\n  watch: field=" + panel().size() + "\n"), "the watch knows the panel's size");
        assertTrue(scan.contains("  stop: skips 60 over 200 arms c\n"), "the references skip by design, so only c is watched");
        String[] order = {"prep", "livematch", "scan", "tables", "stops", "read", "pr"};
        for (int i = 1; i < order.length; i++) {
            assertTrue(step(queue, order[i]).contains("\n  after: " + order[i - 1]), order[i] + " after " + order[i - 1]);
        }
        String tables = step(queue, "tables");
        assertTrue(tables.contains("python3 tools/leader_trace.py ${W}-scan ${OUT}/pc-posture-read-trace.tsv c bb dg"));
        assertTrue(tables.contains("python3 tools/bb_profile.py ${W}-scan ${OUT}/pc-posture-read-profile.tsv c bb dg"));
        assertTrue(tables.contains("python3 tools/path_compare.py ${W}-scan c ${OUT}/pc-posture-read-path.tsv --arms c bb dg"));
        assertTrue(tables.contains("python3 tools/speed_profile.py ${W}-scan c ${OUT}/pc-posture-read-speed.md --arms c bb dg"
            + " --jobs 16 --per-robot ${OUT}/pc-posture-read-speed.tsv"));
        assertTrue(tables.startsWith("tables | rm -f ${OUT}/pc-posture-read.tsv "), "no table of an earlier run is read");
        assertTrue(step(queue, "stops").startsWith("stops | if test -d work/pc-leader-trace-scan/battles; then "),
            "the leader trace's logs are read only where the PC still has them");
        String read = step(queue, "read");
        int record = read.indexOf("--source trace ${OUT}/pc-leader-trace-per-robot.tsv ${OUT}/pc-bb-profile-per-robot.tsv"
            + " ${OUT}/pc-path-compare-leaders.tsv");
        int fresh = read.indexOf("--source scan ${OUT}/pc-posture-read-trace.tsv ${OUT}/pc-posture-read-profile.tsv"
            + " ${OUT}/pc-posture-read-path.tsv");
        assertTrue(record > 0 && fresh > record, "the scan is given last, so it replaces a table on record");
        assertTrue(read.contains("python3 tools/posture_read.py --field ${OUT}/pc-aps-check3-per-robot.tsv"
            + " --ledger field-ledger.tsv --chargers panel-antiram.txt "));
        assertTrue(read.contains(" --out ${OUT}/pc-posture-read.tsv --md ${OUT}/pc-posture-read.md "));
        for (String file : List.of("pc-aps-check3-per-robot.tsv", "pc-leader-trace-per-robot.tsv",
                "pc-bb-profile-per-robot.tsv", "pc-path-compare-leaders.tsv", "pc-path-compare-leaders.per-robot.tsv")) {
            assertTrue(Files.exists(LOCAL.resolve(file)), file + " is on record");
        }
        for (String file : List.of("field-ledger.tsv", "panel-antiram.txt", "tools/posture_read.py",
                "tools/leader_trace.py", "tools/bb_profile.py", "tools/path_compare.py", "tools/speed_profile.py")) {
            assertTrue(Files.exists(Path.of(file)), file);
        }
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-posture-read.queue", queue), "BENCH-245 timing rule");
        assertTrue(queue.contains("open_results_pr.sh claude/pc-posture-read-results"));
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
    }

    @Test
    @Tag("BENCH-369")
    @DisplayName("the panel is every under-90 robot with no table on record, none of the references, on seeds no other card uses")
    void panelIsTheUntracedHardRobots() throws IOException {
        Map<String, String> under = under90();
        assertEquals(227, under.size());
        Set<String> traced = new HashSet<>();
        for (Map<String, String> r : table(LOCAL.resolve("pc-leader-trace-per-robot.tsv"))) traced.add(slug(r.get("opp")));
        Set<String> census = new HashSet<>(Files.readAllLines(Path.of("census-live.txt")).stream()
            .filter(l -> !l.startsWith("#") && l.split(" \\| ").length == 3)
            .map(l -> l.split(" \\| ")[0] + " | " + l.split(" \\| ")[2].trim()).toList());
        Set<String> scanned = new HashSet<>();
        for (String[] f : panel()) {
            String key = slug(f[0]);
            assertTrue(census.contains(f[0] + " | " + f[2]), f[0] + " keeps its registered name and jar");
            assertTrue(under.containsKey(key), f[0] + " is one of the 227");
            assertFalse(REFERENCES.contains(f[0]), f[0] + " is an arm, not an opponent");
            assertTrue(f[1].equals("scan") || f[1].equals("rescan"), f[1]);
            assertEquals(f[1].equals("rescan"), traced.contains(key));
            assertTrue(scanned.add(key), f[0] + " is listed once");
        }
        for (Map.Entry<String, String> e : under.entrySet()) {
            if (traced.contains(e.getKey()) || REFERENCES.contains(e.getValue())) continue;
            assertTrue(scanned.contains(e.getKey()), e.getValue() + " has no table on record, so the card traces it");
        }
        try (Stream<Path> plans = Files.list(Path.of("plans"))) {
            for (Path p : plans.sorted().toList()) {
                String f = p.getFileName().toString();
                if (f.equals("pc-posture-read.queue") || !(f.endsWith(".queue") || f.endsWith(".args"))) continue;
                assertFalse(Files.readString(p).contains("712000"), f + " uses the card's seed base");
            }
        }
    }

    @Test
    @Tag("BENCH-369")
    @DisplayName("the counts the card's header quotes are those of the read of the tables on record")
    void headerQuotesTheRecord() throws IOException {
        Map<String, Integer> counts = new LinkedHashMap<>();
        for (Map<String, String> r : table(LOCAL.resolve("posture-read-on-record.tsv"))) {
            counts.merge(r.get("posture"), 1, Integer::sum);
        }
        String quoted = "TEMPO " + counts.get("TEMPO") + ", RAIL " + counts.get("RAIL") + ", hold " + counts.get("hold")
            + ", SHIELD " + counts.get("SHIELD") + ", KEEP-OUT " + counts.get("KEEP-OUT") + ", FIRE " + counts.get("FIRE");
        String queue = Files.readString(QUEUE);
        assertTrue(queue.contains(quoted), quoted);
        int placed = counts.values().stream().mapToInt(Integer::intValue).sum() - counts.get("unread") - counts.get("reference");
        assertTrue(queue.contains("place " + placed + " of them already"), placed + " placed");
        assertEquals(panel().stream().filter(f -> f[1].equals("scan")).count(), (long) counts.get("unread"));
    }
}
