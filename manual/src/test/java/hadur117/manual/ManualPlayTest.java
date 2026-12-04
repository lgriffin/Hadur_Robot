package hadur117.manual;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class ManualPlayTest {

    @Test
    void optionsPairUp() {
        Map<String, String> m = ManualPlay.parse(new String[] {"--opponent", "a.B", "--rounds", "5"});
        assertEquals("a.B", m.get("opponent"));
        assertEquals("5", m.get("rounds"));
    }

    @Test
    void anOptionWithoutDashesIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> ManualPlay.parse(new String[] {"opponent", "a.B"}));
    }

    @Test
    void anOpponentNameFindsTheNewestJarOfThatName(@TempDir Path dir) throws IOException {
        Files.createFile(dir.resolve("abc.Shadow_3.83c.jar"));
        Files.createFile(dir.resolve("abc.Shadow_3.84.jar"));
        Files.createFile(dir.resolve("other.Bot_1.0.jar"));
        assertEquals("abc.Shadow_3.84.jar", ManualPlay.findOpponent("abc.Shadow", dir).getFileName().toString());
    }

    @Test
    void anExactJarNameBeatsALongerPrefixMatch(@TempDir Path dir) throws IOException {
        Files.createFile(dir.resolve("abc.Shadow_3.83c.jar"));
        Files.createFile(dir.resolve("abc.Shadow_3.83cX.jar"));
        assertEquals("abc.Shadow_3.83c.jar", ManualPlay.findOpponent("abc.Shadow_3.83c", dir).getFileName().toString());
    }

    @Test
    void aMissingOpponentIsAnError(@TempDir Path dir) {
        assertThrows(IOException.class, () -> ManualPlay.findOpponent("nobody.Here", dir));
    }
}
