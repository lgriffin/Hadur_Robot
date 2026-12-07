package hadur.bench;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

/** The removed rival robot is only ever called "the rival": its name must appear in no tracked file. */
class RivalNameAbsentTest {

    @Test
    void noTrackedFileNamesTheRival() throws Exception {
        String needle = ("um" + "bra").toLowerCase();
        Path root = Path.of("..").toAbsolutePath().normalize();
        Process p = new ProcessBuilder("git", "ls-files", "-z").directory(root.toFile()).redirectErrorStream(true).start();
        byte[] out;
        try (InputStream in = p.getInputStream()) {
            out = in.readAllBytes();
        }
        p.waitFor();
        List<String> hits = new ArrayList<>();
        for (String name : new String(out, StandardCharsets.UTF_8).split("\0")) {
            if (name.isEmpty()) {
                continue;
            }
            Path f = root.resolve(name);
            if (!Files.isRegularFile(f)) {
                continue;
            }
            if (name.toLowerCase().contains(needle)
                    || new String(Files.readAllBytes(f), StandardCharsets.ISO_8859_1).toLowerCase().contains(needle)) {
                hits.add(name);
            }
        }
        assertEquals(List.of(), hits, "files naming the removed rival");
    }
}
