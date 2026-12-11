package hadur117.core.model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** TIME-12: {@link TickMap} holds and iterates exactly as {@code HashMap<Long, RobotState>}. */
class TickMapTest {

    private static RobotState at(long t) {
        return RobotState.newBuilder().setTime(t).build();
    }

    private static List<Long> order(TickMap m) {
        List<Long> out = new ArrayList<>();
        m.forEach((k, v) -> out.add(k));
        return out;
    }

    private static void same(Map<Long, RobotState> ref, TickMap m) {
        assertEquals(new ArrayList<>(ref.keySet()), order(m));
        assertEquals(ref.size(), m.size());
        List<RobotState> vals = new ArrayList<>();
        m.forEach((k, v) -> vals.add(v));
        assertEquals(new ArrayList<>(ref.values()), vals);
    }

    @Test
    @Tag("TIME-12")
    void randomOperationsMatchHashMap() {
        for (int seed = 0; seed < 200; seed++) {
            Random r = new Random(seed);
            Map<Long, RobotState> ref = new HashMap<>();
            TickMap m = new TickMap();
            // Mostly runs of ticks, as the logs see, with jumps, repeats, removals and clears.
            long t = r.nextInt(3) == 0 ? r.nextInt(70_000) : 0;
            int ops = 50 + r.nextInt(12_000);
            for (int i = 0; i < ops; i++) {
                int op = r.nextInt(100);
                if (op < 80) {
                    t += r.nextInt(10) == 0 ? r.nextInt(400) - 100 : 1;
                    if (t < 0) t = 0;
                    RobotState s = at(t);
                    ref.put(t, s);
                    m.put(t, s);
                } else if (op < 92 && !ref.isEmpty()) {
                    long k = r.nextBoolean() ? m.minKey() : t - r.nextInt(50);
                    if (r.nextBoolean()) assertEquals(java.util.Collections.min(ref.keySet()), m.minKey());
                    ref.remove(k);
                    m.remove(k);
                } else if (op < 99) {
                    long k = t - r.nextInt(60);
                    assertEquals(ref.get(k), m.get(k));
                } else {
                    ref.clear();
                    m.clear();
                    t = 0;
                }
            }
            same(ref, m);
        }
    }

    @Test
    @Tag("TIME-12")
    void collidingChainsResizeAsHashMapDoes() {
        // Keys 16 apart share a bucket in a small table: a chain of 8 resizes a table under 64.
        Map<Long, RobotState> ref = new HashMap<>();
        TickMap m = new TickMap();
        for (long k = 0; k < 20; k++) {
            RobotState s = at(k * 16);
            ref.put(k * 16, s);
            m.put(k * 16, s);
            same(ref, m);
        }
    }

    @Test
    @Tag("TIME-12")
    void largeKeysSpreadAsHashMapDoes() {
        Map<Long, RobotState> ref = new HashMap<>();
        TickMap m = new TickMap();
        for (long k = 60_000; k < 70_000; k += 3) {
            RobotState s = at(k);
            ref.put(k, s);
            m.put(k, s);
        }
        same(ref, m);
    }

    /** One step of a random script: put, remove or clear, keyed near a running tick. */
    private static long step(TickMap m, Random r, long t) {
        int op = r.nextInt(100);
        if (op < 85) {
            t += r.nextInt(10) == 0 ? r.nextInt(400) - 100 : 1;
            if (t < 0) t = 0;
            m.put(t, at(t));
        } else if (op < 99) {
            if (m.size() > 0) m.remove(r.nextBoolean() ? m.minKey() : t - r.nextInt(50));
        } else {
            m.clear();
            t = 0;
        }
        return t;
    }

    /** Each value's tick, in iteration order (values must sit under their own key). */
    private static List<Long> states(TickMap m) {
        List<Long> out = new ArrayList<>();
        m.forEach((k, v) -> out.add(v.time));
        return out;
    }

    @Test
    @Tag("TIME-16")
    void copyGoesOnExactlyAsTheSourceWould() {
        for (int seed = 0; seed < 200; seed++) {
            Random r = new Random(seed);
            int ops = 20 + r.nextInt(8_000);
            int cut = r.nextInt(ops);
            // The same script twice: once straight through, once copied part way.
            TickMap whole = new TickMap();
            Random a = new Random(seed * 31L + 7);
            long ta = 0;
            for (int i = 0; i < ops; i++) ta = step(whole, a, ta);

            TickMap source = new TickMap();
            Random b = new Random(seed * 31L + 7);
            long tb = 0;
            for (int i = 0; i < cut; i++) tb = step(source, b, tb);
            TickMap copy = source.copy();
            assertEquals(order(source), order(copy));
            assertEquals(states(source), states(copy));
            List<Long> atCut = order(source);

            // Changing the copy leaves the source alone, and the reverse.
            for (int i = cut; i < ops; i++) tb = step(copy, b, tb);
            assertEquals(atCut, order(source));
            assertEquals(order(whole), order(copy));
            assertEquals(states(whole), states(copy));
            assertEquals(whole.size(), copy.size());
            source.put(1_000_000L, at(1_000_000L));
            source.clear();
            assertEquals(order(whole), order(copy));
        }
    }

    @Test
    @Tag("TIME-16")
    void copyOfAPutOnlyMapMatchesPuttingEachEntry() {
        // A surf log is only ever put to: its copy must iterate, now and after more puts, as
        // the entry-by-entry copy it replaces did.
        for (int seed = 0; seed < 200; seed++) {
            Random r = new Random(seed);
            TickMap source = new TickMap();
            long t = r.nextInt(3) == 0 ? r.nextInt(70_000) : r.nextInt(100);
            int n = r.nextInt(300);
            for (int i = 0; i < n; i++) {
                t += r.nextInt(8) == 0 ? r.nextInt(200) : 1;
                source.put(t, at(t));
            }
            TickMap copy = source.copy();
            TickMap byPut = new TickMap();
            source.forEach(byPut::put);
            assertEquals(order(byPut), order(copy));
            for (int i = 0; i < 300; i++) {
                t += r.nextInt(8) == 0 ? r.nextInt(200) : 1;
                RobotState s = at(t);
                copy.put(t, s);
                byPut.put(t, s);
            }
            assertEquals(order(byPut), order(copy));
            assertEquals(states(byPut), states(copy));
        }
    }

    @Test
    @Tag("TIME-16")
    void clonedLogIsIndependent() {
        RobotStateLog log = new RobotStateLog();
        for (long t = 0; t < 40; t++) log.addState(at(t));
        RobotStateLog copy = (RobotStateLog) log.clone();
        assertEquals(40, copy.size());
        for (long t = 40; t < 90; t++) copy.addState(at(t));
        log.addState(at(500));
        assertEquals(41, log.size());
        assertEquals(90, copy.size());
    }
}
