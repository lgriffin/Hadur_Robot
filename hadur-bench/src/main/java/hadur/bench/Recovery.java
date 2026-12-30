package hadur.bench;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.StandardOpenOption;
import java.util.Comparator;
import java.util.concurrent.TimeUnit;
import java.util.stream.Stream;

/** What the bench does around a hung or failed battle so that it costs one battle, and leaves evidence. */
final class Recovery {

    /** BENCH-593: tries at deleting a data directory before the failure stands. */
    static final int DELETE_ATTEMPTS = 10;

    /** BENCH-593: the pause between two tries. */
    static final long DELETE_PAUSE_MILLIS = 1000;

    /** BENCH-594: the file in a run's output directory that keeps each error in full. */
    static final String ERRORS = "bench-errors.txt";

    /** One file's deletion, so a test can make it fail. */
    interface Deleter {
        void delete(Path file) throws IOException;
    }

    /** What is kept from a hung JVM before it is killed. */
    interface Evidence {
        void keep() throws InterruptedException;
    }

    private Recovery() {}

    /**
     * BENCH-593: deletes {@code dir} and everything in it, walking it again after a failure: a
     * file a just-killed battle JVM still holds is released a moment later.
     */
    static void deleteTree(Path dir, Deleter deleter, int attempts, long pauseMillis) throws IOException {
        for (int n = 1; ; n++) {
            if (!Files.exists(dir)) return;
            try (Stream<Path> files = Files.walk(dir)) {
                for (Path f : (Iterable<Path>) files.sorted(Comparator.reverseOrder())::iterator) {
                    try {
                        deleter.delete(f);
                    } catch (NoSuchFileException gone) {
                        // Already what was asked for.
                    }
                }
                return;
            } catch (IOException | UncheckedIOException e) {
                if (n >= attempts) throw e;
                System.out.println("  delete failed, try " + n + " of " + attempts + ": " + e);
                try {
                    Thread.sleep(pauseMillis);
                } catch (InterruptedException interrupted) {
                    Thread.currentThread().interrupt();
                    throw new InterruptedIOException("interrupted while deleting " + dir);
                }
            }
        }
    }

    /**
     * BENCH-594: prints {@code error} with its whole stack trace and appends it to {@link #ERRORS}
     * under {@code out}, which the queue's cut log lines and a later run of the step leave whole.
     */
    static synchronized void logError(Path out, String what, Throwable error) {
        StringWriter trace = new StringWriter();
        error.printStackTrace(new PrintWriter(trace));
        String entry = java.time.LocalDateTime.now() + " " + what + System.lineSeparator() + trace;
        System.out.println(entry);
        try {
            Files.createDirectories(out);
            Files.writeString(out.resolve(ERRORS), entry, StandardCharsets.UTF_8,
                StandardOpenOption.CREATE, StandardOpenOption.APPEND);
        } catch (IOException e) {
            System.out.println("  could not write " + out.resolve(ERRORS) + ": " + e);
        }
    }

    /**
     * Waits for a battle JVM. One still running after the timeout has its threads dumped and its
     * log copied into {@code dir} (BENCH-595), and is then killed.
     *
     * @return whether it finished on its own
     */
    static boolean waitOrKill(Process p, long timeout, TimeUnit unit, Path dir, Path log)
            throws InterruptedException {
        return waitOrKill(p, timeout, unit, () -> keepEvidence(p, dir, log));
    }

    /** As above; the JVM is killed even when {@code evidence} is interrupted or throws. */
    static boolean waitOrKill(Process p, long timeout, TimeUnit unit, Evidence evidence)
            throws InterruptedException {
        if (p.waitFor(timeout, unit)) return true;
        try {
            evidence.keep();
        } finally {
            p.destroyForcibly();
            // Gone before its files are read or a retry reuses its directory, also when unwinding.
            p.waitFor(1, TimeUnit.MINUTES);
        }
        return false;
    }

    /** The line a thread dump ends with: only a jstack that finished and exited 0 took one. */
    static String dumpOutcome(boolean finished, int exit, Path dump) {
        if (finished && exit == 0) return "  hung battle: threads dumped to " + dump;
        return "  hung battle: thread dump failed (" + (finished ? "jstack exit " + exit : "jstack timed out")
            + "), see " + dump;
    }

    /** BENCH-595: {@code hang-<time>.jstack.txt} and {@code .log}, names a retry does not write over. */
    private static void keepEvidence(Process p, Path dir, Path log) throws InterruptedException {
        String stem = "hang-" + System.currentTimeMillis();
        Path dump = dir.resolve(stem + ".jstack.txt");
        try {
            String jstack = Path.of(System.getProperty("java.home"), "bin", "jstack").toString();
            Process j = new ProcessBuilder(jstack, "-l", String.valueOf(p.pid()))
                .redirectErrorStream(true).redirectOutput(dump.toFile()).start();
            try {
                boolean finished = j.waitFor(1, TimeUnit.MINUTES);
                System.out.println(dumpOutcome(finished, finished ? j.exitValue() : -1, dump));
            } finally {
                j.destroyForcibly();
            }
        } catch (IOException e) {
            System.out.println("  hung battle: no thread dump: " + e);
        }
        try {
            if (Files.exists(log)) {
                Files.copy(log, dir.resolve(stem + ".log"), StandardCopyOption.REPLACE_EXISTING);
            }
        } catch (IOException e) {
            System.out.println("  hung battle: log not copied: " + e);
        }
    }
}
