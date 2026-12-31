/*
 * Hadak. Copyright (c) 2026 Leigh Griffin. Released under RWPCL 1.1, see LICENSE.
 * Written for this project from its specification and published algorithms; see docs/hadak/PROVENANCE.md.
 */
package hadak.bench;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Set;
import java.util.TreeSet;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Stream;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** PROOF-1: every active requirement is named by a test. */
class TraceabilityTest {
    private static final Path ROOT = Path.of("..").toAbsolutePath().normalize();
    /** Stages built so far. Rows of later stages are not yet active. */
    private static final Set<String> ACTIVE_STAGES = Set.of("K0", "K1");

    private static boolean isTestFile(Path p) {
        String name = p.toString();
        return name.contains("hadak-") && (name.endsWith("Test.java") || name.endsWith("Properties.java"));
    }

    @Test
    @Tag("PROOF-1")
    void everyActiveRequirementIsNamedByATest() throws IOException {
        Set<String> active = new TreeSet<>();
        Pattern row = Pattern.compile("^\\| ([A-Z]+-\\d+) \\|.*\\| (K\\d) \\|\\s*$");
        for (String line : Files.readAllLines(ROOT.resolve("docs/hadak/requirements.md"))) {
            Matcher m = row.matcher(line);
            if (m.matches() && ACTIVE_STAGES.contains(m.group(2))) {
                active.add(m.group(1));
            }
        }
        assertTrue(active.size() >= 8, "requirement table not read: " + active.size());
        Set<String> named = new TreeSet<>();
        Pattern tag = Pattern.compile("@Tag\\(\"([A-Z]+-\\d+)\"\\)");
        try (Stream<Path> s = Files.walk(ROOT)) {
            for (Path f : (Iterable<Path>) s.filter(TraceabilityTest::isTestFile)::iterator) {
                Matcher m = tag.matcher(Files.readString(f));
                while (m.find()) {
                    named.add(m.group(1));
                }
            }
        }
        Set<String> missing = new TreeSet<>(active);
        missing.removeAll(named);
        assertTrue(missing.isEmpty(), "named by no test: " + missing);
    }
}
