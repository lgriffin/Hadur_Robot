package hadur.bench;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** BENCH-612: the opponent's skipped turns are counted from the engine's lines in its own output. */
class TheirSkipsTest {

    @Test
    @Tag("BENCH-612")
    @DisplayName("countSkipLines counts the engine's skipped-turn lines and nothing else")
    void countsOnlyEngineLines() {
        assertEquals(0, LogHarvester.countSkipLines(null));
        assertEquals(0, LogHarvester.countSkipLines(""));
        assertEquals(2, LogHarvester.countSkipLines("SYSTEM: a.B 1.0 skipped turn 41\nR,1,2\nSYSTEM: a.B 1.0 skipped turn 42\n"));
        assertEquals(0, LogHarvester.countSkipLines("the robot said skipped turn\nSYSTEM: Robot disabled\nSYSTEM: x skipped turn soon"));
    }
}
