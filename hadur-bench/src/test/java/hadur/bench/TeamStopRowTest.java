package hadur.bench;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** BENCH-572: a bullet that ends on another bullet is written as an X row. */
class TeamStopRowTest {

    @Test
    @Tag("BENCH-572")
    @DisplayName("the X row names the round, turn, bullet, owner and power")
    void stopRowFormat() {
        assertEquals("3,412,X,77,hadur117.Hadur 3.27 (2),1.90\n",
            TeamHarvester.stopRow(3, 412, 77, "hadur117.Hadur 3.27 (2)", 1.9).replace("\r\n", "\n"));
    }
}
