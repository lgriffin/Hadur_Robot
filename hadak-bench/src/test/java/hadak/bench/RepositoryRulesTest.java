/*
 * Hadak. Copyright (c) 2026 Leigh Griffin. Released under RWPCL 1.1, see LICENSE.
 * Written for this project from its specification and published algorithms; see docs/hadak/PROVENANCE.md.
 */
package hadak.bench;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.tngtech.archunit.core.domain.JavaClasses;
import com.tngtech.archunit.core.importer.ClassFileImporter;
import com.tngtech.archunit.core.importer.ImportOption;
import com.tngtech.archunit.lang.syntax.ArchRuleDefinition;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import org.junit.jupiter.api.Assumptions;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** The repository rules of K0, as tests. */
class RepositoryRulesTest {
    private static final Path ROOT = Path.of("..").toAbsolutePath().normalize();
    private static final Path CORE_SRC = ROOT.resolve("hadak-core/src/main/java");
    private static final Path BENCH_SRC = ROOT.resolve("hadak-bench/src/main/java");

    private static List<Path> javaFiles(Path dir) throws IOException {
        try (Stream<Path> s = Files.walk(dir)) {
            return s.filter(p -> p.toString().endsWith(".java")).sorted().collect(Collectors.toList());
        }
    }

    @Test
    @Tag("OWN-2")
    void everyFileHasTheNoticeAndAProvenanceRow() throws IOException {
        String prov = Files.readString(ROOT.resolve("docs/hadak/PROVENANCE.md"));
        for (Path dir : List.of(CORE_SRC, BENCH_SRC)) {
            for (Path f : javaFiles(dir)) {
                String text = Files.readString(f);
                assertTrue(text.startsWith("/*\n * Hadak. Copyright (c)"), "notice missing: " + f);
                String name = f.getFileName().toString();
                assertTrue(prov.contains(name) || (name.equals("package-info.java") && prov.contains("package-info")),
                        "no provenance row for " + name);
            }
        }
    }

    @Test
    @Tag("PURE-1")
    void shippedCodeImportsOnlyHadakAndArrays() throws IOException {
        Pattern imp = Pattern.compile("^import\\s+(static\\s+)?([\\w.]+);", Pattern.MULTILINE);
        for (Path f : javaFiles(CORE_SRC)) {
            var m = imp.matcher(Files.readString(f));
            while (m.find()) {
                String what = m.group(2);
                assertTrue(what.startsWith("hadak.") || what.equals("java.util.Arrays"), f + " imports " + what);
            }
        }
    }

    @Test
    @Tag("PURE-2")
    void shippedCodeHasNoClockRandomnessThreadsReflectionOrIo() throws IOException {
        Pattern bad = Pattern.compile(
                "System\\.(nanoTime|currentTimeMillis)|Math\\.random|java\\.util\\.Random|java\\.lang\\.reflect|java\\.io\\.|java\\.nio\\.|Thread");
        for (Path f : javaFiles(CORE_SRC)) {
            assertTrue(!bad.matcher(Files.readString(f)).find(), "impure: " + f);
        }
    }

    @Test
    @Tag("OWN-4")
    void shippedClassesNeverReachTheBench() {
        JavaClasses core = new ClassFileImporter()
                .withImportOption(ImportOption.Predefined.DO_NOT_INCLUDE_TESTS)
                .importPackages("hadak");
        ArchRuleDefinition.noClasses().that().resideOutsideOfPackage("hadak.bench..")
                .should().dependOnClassesThat().resideInAPackage("hadak.bench..")
                .check(core);
    }

    @Test
    @Tag("OWN-3")
    void nothingThatShipsRepeatsTheTreeItReplaced() throws Exception {
        Path corpus = Files.createTempDirectory("hadak-sealed");
        // From the last commit that carried it, as bytes for the fingerprint tool; nobody reads it.
        Process past;
        try {
            past = new ProcessBuilder("git", "-C", ROOT.toString(), "show",
                    "e8c52a89eab:hadur-core/src/main/java/hadur117/core/knn/KdTree.java")
                    .redirectOutput(corpus.resolve("KdTree.java").toFile())
                    .redirectError(ProcessBuilder.Redirect.DISCARD).start();
        } catch (IOException e) {
            past = null;
        }
        Assumptions.assumeTrue(past != null && past.waitFor() == 0, "this clone does not reach back to the tree");
        Process p;
        try {
            p = new ProcessBuilder("python3", "-I", ROOT.resolve("tools/hadak-fingerprint.py").toString(),
                    "--ours", CORE_SRC.toString(), "--corpus", corpus.toString(),
                    "--allow", ROOT.resolve("tools/hadak-fingerprint-allow.txt").toString())
                    .redirectErrorStream(true).start();
        } catch (IOException e) {
            throw new AssertionError("python3 is required for the ownership check and could not be started", e);
        }
        String out = new String(p.getInputStream().readAllBytes());
        assertEquals(0, p.waitFor(), out);
    }

    @Test
    @Tag("OWN-1")
    void fingerprintToolCatchesAPlantedCopy() throws Exception {
        Path tool = ROOT.resolve("tools/hadak-fingerprint.py");
        Process p;
        try {
            p = new ProcessBuilder("python3", "-I", tool.toString(), "--self-test").redirectErrorStream(true).start();
        } catch (IOException e) {
            throw new AssertionError("python3 is required for the ownership check and could not be started", e);
        }
        String out = new String(p.getInputStream().readAllBytes());
        assertEquals(0, p.waitFor(), out);
    }
}
