package hadur.bench;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assumptions.assumeTrue;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

/** BENCH-367: the opponent fetch keeps only real jars and replaces a page left where a jar should be. */
class FetchOpponentsTest {

    private static int fetch(Path work, Path mirror, Path out) throws IOException, InterruptedException {
        Path set = work.resolve("set.txt");
        Files.writeString(set, "good 1 | opp | good_1.jar\nbad 1 | opp | bad_1.jar\n");
        ProcessBuilder pb = new ProcessBuilder("sh", Path.of("fetch-opponents.sh").toAbsolutePath().toString(),
            "--set", set.toString(), "--dir", out.toString());
        pb.environment().put("HADUR_OPPONENT_URL", mirror.toUri().toString().replaceAll("/$", ""));
        pb.redirectErrorStream(true);
        Process p = pb.start();
        p.getInputStream().readAllBytes();
        return p.waitFor();
    }

    @Test
    @Tag("BENCH-367")
    @DisplayName("a downloaded page is not kept as a jar, a jar left as a page is fetched again, and a real jar stays")
    void onlyRealJarsAreKept(@TempDir Path work) throws Exception {
        try {
            assumeTrue(new ProcessBuilder("sh", "-c", "command -v curl").start().waitFor() == 0, "needs sh and curl");
        } catch (IOException e) {
            assumeTrue(false, "needs sh and curl");
        }
        Path mirror = Files.createDirectory(work.resolve("mirror"));
        try (ZipOutputStream z = new ZipOutputStream(Files.newOutputStream(mirror.resolve("good_1.jar")))) {
            z.putNextEntry(new ZipEntry("a.txt"));
            z.write("x".getBytes(StandardCharsets.UTF_8));
            z.closeEntry();
        }
        Files.writeString(mirror.resolve("bad_1.jar"), "<!DOCTYPE html><html>reload in 5 seconds</html>");
        Path out = Files.createDirectory(work.resolve("opponents"));
        Files.writeString(out.resolve("good_1.jar"), "<!DOCTYPE html><html>an earlier run's page</html>");

        assertEquals(1, fetch(work, mirror, out), "the page behind bad_1.jar is a failure");
        assertFalse(Files.exists(out.resolve("bad_1.jar")), "no page is kept as a jar");
        assertFalse(Files.exists(out.resolve("bad_1.jar.part")), "and no part file is left");
        byte[] good = Files.readAllBytes(out.resolve("good_1.jar"));
        assertTrue(good.length > 2 && good[0] == 'P' && good[1] == 'K', "the page left as good_1.jar is replaced by the jar");
    }
}
