package hadur117.ref.model;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** REF-29: the shipped points of the reference drive's hit-fed danger stores, and their recorder. */
@Tag("REF-29")
class RefSeedTest {

    private static WaveKNN<Double> store(int width) {
        String[] features = new String[width];
        double[][] params = new double[width][];
        for (int i = 0; i < width; i++) {
            features[i] = "f" + i;
            params[i] = new double[] {1};
        }
        return new WaveKNN.Builder<Double>().features(features).params(params).distanceScale(-2)
            .neighborhoodSizeDivider(2).maxNeighbors(50).maxTreeSize(3000).build();
    }

    @AfterEach
    void forget() {
        RefSeed.reset();
    }

    @Test
    @DisplayName("a recording reads back as written, and two laid end to end keep each store's rows in order")
    void roundTrip() {
        Map<String, List<float[]>> a = new LinkedHashMap<>();
        a.put("Simple", new ArrayList<>(List.of(new float[] {1, 2, 0.5f}, new float[] {3, 4, -0.25f})));
        a.put("Thorn", new ArrayList<>(List.of(new float[] {5, 6, 7, 8, 0.75f})));
        Map<String, List<float[]>> b = new LinkedHashMap<>();
        b.put("Simple", new ArrayList<>(List.of(new float[] {9, 10, 1f})));
        byte[] one = RefSeed.encode(a);
        byte[] two = RefSeed.encode(b);
        byte[] both = new byte[one.length + two.length];
        System.arraycopy(one, 0, both, 0, one.length);
        System.arraycopy(two, 0, both, one.length, two.length);
        Map<String, List<float[]>> read = RefSeed.decode(both);
        assertEquals(List.of("Simple", "Thorn"), new ArrayList<>(read.keySet()));
        assertEquals(3, read.get("Simple").size());
        assertArrayEquals(new float[] {1, 2, 0.5f}, read.get("Simple").get(0));
        assertArrayEquals(new float[] {9, 10, 1f}, read.get("Simple").get(2), "the second recording's row comes last");
        assertArrayEquals(new float[] {5, 6, 7, 8, 0.75f}, read.get("Thorn").get(0));
        assertTrue(RefSeed.decode(new byte[] {0, 0, 0, 1, 0}).isEmpty(), "a damaged set gives no points");
    }

    @Test
    @DisplayName("a store takes its own points once; a point of another width and a wave-fed store take none")
    void loadsOnceByNameAndWidth() {
        Map<String, List<float[]>> points = new LinkedHashMap<>();
        points.put("Simple", new ArrayList<>(List.of(new float[] {1, 2, 0.5f}, new float[] {3, 4, 5, 0.1f})));
        points.put("Other", new ArrayList<>(List.of(new float[] {1, 2, 0.5f})));
        Map<String, WaveKNN<Double>> stores = new LinkedHashMap<>();
        WaveKNN<Double> simple = store(2);
        stores.put("Simple", simple);
        assertEquals(1, RefSeed.load(points, stores), "the row of the store's width");
        assertEquals(1, simple.size());

        RefSeed.reset();
        WaveKNN<Double> fed = store(5);
        WaveKNN<Double> flat = store(5);
        RefSeed.register("Simple", fed);
        RefSeed.register("FlattenerSimple", flat);
        int added = RefSeed.load("nn.PokerFace 1.9.1");
        assertEquals(RefSeed.shipped().get("Simple").size(), added, "only the registered hit-fed store is loaded");
        assertEquals(added, fed.size());
        assertEquals(0, flat.size(), "a wave-fed store takes none");
        assertEquals(0, RefSeed.load("nn.PokerFace 1.9.1"), "a second call adds nothing");
        assertEquals(added, fed.size());

        RefSeed.reset();
        WaveKNN<Double> other = store(5);
        RefSeed.register("Simple", other);
        assertEquals(0, RefSeed.load("a.Other 1.0"), "the set is one robot's: another robot's line adds nothing");
        assertEquals(0, other.size());
    }

    @Test
    @DisplayName("the shipped set holds 900 points for each of the ten hit-fed stores")
    void shippedSet() {
        Map<String, List<float[]>> shipped = RefSeed.shipped();
        assertEquals(10, shipped.size());
        for (Map.Entry<String, List<float[]>> e : shipped.entrySet()) {
            assertEquals(900, e.getValue().size(), e.getKey());
            assertFalse(e.getKey().startsWith("Flattener"), e.getKey());
            for (float[] row : e.getValue()) {
                float gf = row[row.length - 1];
                assertTrue(gf >= -1.5f && gf <= 1.5f, e.getKey() + " guess factor " + gf);
            }
        }
    }

    @Test
    @DisplayName("hits are recorded only while the recorder is on, up to the cap a store, and read back")
    void recorder() {
        RefSeed.record("Simple", new double[] {1, 2}, 0.5);
        assertEquals(0, RefSeed.recorded().length, "nothing before the load asks for it");
        RefSeed.load("nn.PokerFace 1.9.1");
        RefSeed.record("Simple", new double[] {1, 2}, 0.5);
        assertEquals(0, RefSeed.recorded().length, "value 1 records nothing");
        RefSeed.setRecording(true);
        assertTrue(RefSeed.recording());
        for (int i = 0; i < RefSeed.RECORD_CAP + 20; i++) RefSeed.record("Simple", new double[] {i, 2}, 0.5);
        RefSeed.record("FlattenerSimple", new double[] {1, 2}, 0.5);
        RefSeed.setRecording(false);
        RefSeed.record("Thorn", new double[] {1, 2}, 0.5);
        Map<String, List<float[]>> read = RefSeed.decode(RefSeed.recorded());
        assertEquals(List.of("Simple"), new ArrayList<>(read.keySet()));
        assertEquals(RefSeed.RECORD_CAP, read.get("Simple").size());
        assertArrayEquals(new float[] {0, 2, 0.5f}, read.get("Simple").get(0));
    }
}
