package hadur117.ref.utils;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class TreeCapTest {
    @AfterEach
    void drop() {
        TreeCap.set(0);
        TreeCap.setAim(0);
    }

    @Test
    @Tag("REF-34")
    @DisplayName("the aim memory replaces the aim trees' own size, and the tree cap still applies over it")
    void aimMemoryThenCap() {
        assertEquals(50000, TreeCap.apply(TreeCap.aim(50000)), "no line: the aim's own size");
        TreeCap.setAim(250000);
        assertEquals(250000, TreeCap.apply(TreeCap.aim(50000)), "the line's size");
        assertEquals(5000, TreeCap.apply(5000), "other trees keep their own size");
        TreeCap.set(2000);
        assertEquals(2000, TreeCap.apply(TreeCap.aim(50000)), "the cap is lower and wins");
    }
}
