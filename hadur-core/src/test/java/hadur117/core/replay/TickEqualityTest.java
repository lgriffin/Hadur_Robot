package hadur117.core.replay;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import hadur117.core.model.BotOrders;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/** Tick equality compares its line and each of its three parts, nulls included. */
class TickEqualityTest {

    @Test
    @DisplayName("a tick equals one with the same line and parts, and differs on the line or on any part")
    void equality() {
        BotOrders orders = BotOrders.builder().build();
        Replay.Tick a = new Replay.Tick(4, null, null, null);
        assertEquals(a, a);
        assertEquals(a, new Replay.Tick(4, null, null, null));
        assertEquals(a.hashCode(), new Replay.Tick(4, null, null, null).hashCode());
        assertFalse(a.equals("tick"));
        assertNotEquals(a, new Replay.Tick(5, null, null, null));
        assertNotEquals(a, new Replay.Tick(4, null, orders, null));
        assertNotEquals(a, new Replay.Tick(4, null, null, orders));
        assertEquals(4, a.line());
        assertTrue(a.toString().startsWith("Tick[line=4"));
    }
}
