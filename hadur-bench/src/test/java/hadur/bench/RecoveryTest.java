package hadur.bench;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.FileSystemException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Stream;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

/** A hung or failed battle costs one battle, and leaves its error and threads behind. */
class RecoveryTest {

    @TempDir
    Path tmp;

    private Path dataDir() throws IOException {
        Path data = tmp.resolve(".data");
        Files.createDirectories(data.resolve("ak"));
        Files.writeString(data.resolve("ak/held.txt"), "x");
        return data;
    }

    @Test
    @Tag("BENCH-593")
    @DisplayName("a delete that fails twice is tried again and takes the whole tree")
    void deleteRetried() throws IOException {
        Path data = dataDir();
        AtomicInteger failures = new AtomicInteger(2);
        Recovery.deleteTree(data, f -> {
            if (f.endsWith("held.txt") && failures.getAndDecrement() > 0) {
                throw new FileSystemException(f.toString(), null, "in use");
            }
            Files.delete(f);
        }, 10, 1);
        assertFalse(Files.exists(data));
    }

    @Test
    @Tag("BENCH-593")
    @DisplayName("a delete that never works fails after its last try")
    void deleteGivesUp() throws IOException {
        Path data = dataDir();
        AtomicInteger tries = new AtomicInteger();
        assertThrows(FileSystemException.class, () -> Recovery.deleteTree(data, f -> {
            tries.incrementAndGet();
            throw new FileSystemException(f.toString(), null, "in use");
        }, 3, 1));
        assertEquals(3, tries.get());
    }

    @Test
    @Tag("BENCH-594")
    @DisplayName("each error is kept in full, with its trace, one after another")
    void errorsKept() throws IOException {
        String longMessage = "y".repeat(500) + " END";
        Recovery.logError(tmp, "first job", new IOException(longMessage));
        Recovery.logError(tmp, "second job", new IllegalStateException("boom"));
        String kept = Files.readString(tmp.resolve(Recovery.ERRORS));
        assertTrue(kept.contains("first job") && kept.contains(longMessage));
        assertTrue(kept.contains("second job") && kept.contains("IllegalStateException: boom"));
        assertTrue(kept.contains("at hadur.bench.RecoveryTest"));
    }

    @Test
    @Tag("BENCH-595")
    @DisplayName("a JVM is still killed when keeping its evidence is interrupted")
    void killedWhenEvidenceInterrupted() throws Exception {
        Path source = tmp.resolve("Sleep.java");
        Files.writeString(source, "class Sleep { public static void main(String[] a) throws Exception {"
            + " Thread.sleep(600_000); } }");
        Process p = new ProcessBuilder(Path.of(System.getProperty("java.home"), "bin", "java").toString(),
            source.toString()).start();
        assertThrows(InterruptedException.class, () -> Recovery.waitOrKill(p, 1, TimeUnit.MILLISECONDS, () -> {
            throw new InterruptedException("stop");
        }));
        assertFalse(p.isAlive(), "gone by the time the interruption reaches the caller");
    }

    @Test
    @Tag("BENCH-595")
    @DisplayName("only a jstack that finished cleanly is reported as a dump")
    void dumpReportedHonestly() {
        Path dump = tmp.resolve("d.txt");
        assertTrue(Recovery.dumpOutcome(true, 0, dump).contains("threads dumped"));
        assertTrue(Recovery.dumpOutcome(true, 1, dump).contains("failed (jstack exit 1)"));
        assertTrue(Recovery.dumpOutcome(false, -1, dump).contains("failed (jstack timed out)"));
    }

    @Test
    @Tag("BENCH-595")
    @DisplayName("a JVM past its timeout has its threads and log kept, then is killed")
    void hangKeptThenKilled() throws Exception {
        Path source = tmp.resolve("Sleep.java");
        Files.writeString(source, "class Sleep { public static void main(String[] a) throws Exception {"
            + " System.out.println(\"up\"); Thread.sleep(600_000); } }");
        Path log = tmp.resolve("engine.log");
        Process p = new ProcessBuilder(Path.of(System.getProperty("java.home"), "bin", "java").toString(),
            source.toString()).redirectErrorStream(true).redirectOutput(log.toFile()).start();
        long until = System.currentTimeMillis() + 60_000;
        while (!Files.readString(log).contains("up") && System.currentTimeMillis() < until) Thread.sleep(50);

        assertFalse(Recovery.waitOrKill(p, 1, TimeUnit.SECONDS, tmp, log));

        assertFalse(p.isAlive());
        try (Stream<Path> files = Files.list(tmp)) {
            List<String> names = files.map(f -> f.getFileName().toString())
                .filter(n -> n.startsWith("hang-")).sorted().toList();
            assertEquals(2, names.size(), names.toString());
            assertTrue(Files.readString(tmp.resolve(names.get(0))).contains("Sleep.main"));
            assertTrue(Files.readString(tmp.resolve(names.get(1))).contains("up"));
        }
    }
}
