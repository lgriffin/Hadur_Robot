package hadur117.ref.model;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * REF-29: points shipped in the jar for the reference drive's hit-fed danger stores, and the recorder that makes
 * them.
 *
 * <p>The danger stores learn where an opponent's bullets land from the hits of the battle, so the first rounds
 * are played on few points. Under a {@code mov.ref-seed} line each store starts the battle with the points
 * recorded in earlier bench battles against that opponent, added before the battle's own hits in the order they
 * were recorded. A point is the store's own embedding of the wave with the guess factor that hit, so a store
 * takes only points of its own width.
 */
public final class RefSeed {
  /** The most hits a recording keeps for a store: a recording has to fit the robot's data file allowance. */
  static final int RECORD_CAP = 450;
  /** Stores whose name starts with this are fed by every wave, not by hits, and take no shipped points. */
  private static final String UNFED = "Flattener";

  private static final Map<String, WaveKNN<Double>> STORES = new LinkedHashMap<>();
  private static final Map<String, List<float[]>> RECORD = new LinkedHashMap<>();
  private static Map<String, List<float[]>> shipped;
  private static boolean loaded;
  private static boolean recording;

  private RefSeed() {}

  /** A new set of stores is about to be built: forgets the last set and any recording. */
  public static void reset() {
    STORES.clear();
    RECORD.clear();
    loaded = false;
    recording = false;
  }

  /**
   * Names a hit-fed danger store as it is built.
   *
   * @param name the danger model's name
   * @param knn its store
   */
  public static void register(String name, WaveKNN<Double> knn) {
    if (!name.startsWith(UNFED)) STORES.put(name, knn);
  }

  /**
   * Adds the shipped points to the stores built last, once for that set, when they were recorded against this
   * opponent; against any other robot nothing is added.
   *
   * @param opponent the opponent's name, with or without its version
   * @return the points added by this call, 0 on every call after the first
   */
  public static int load(String opponent) {
    if (loaded) return 0;
    loaded = true;
    if (opponent == null || !opponent.startsWith(RefSeedData.ROBOT)) return 0;
    return load(shipped(), STORES);
  }

  /**
   * Turns the recorder on or off; set every turn from the current opponent's line, so a change of opponent
   * changes it.
   *
   * @param on true while hits are to be recorded for {@link #recorded}
   */
  public static void setRecording(boolean on) {
    recording = on;
  }

  /** Adds each store's points in the order given; a point of another width is left out. */
  static int load(Map<String, List<float[]>> points, Map<String, WaveKNN<Double>> stores) {
    int added = 0;
    for (Map.Entry<String, WaveKNN<Double>> e : stores.entrySet()) {
      List<float[]> rows = points.get(e.getKey());
      if (rows == null) continue;
      for (float[] row : rows) {
        double[] embedding = new double[row.length - 1];
        for (int i = 0; i < embedding.length; i++) embedding[i] = row[i];
        if (e.getValue().addEmbedded(embedding, (double) row[row.length - 1])) added++;
      }
    }
    return added;
  }

  /**
   * Whether hits are being recorded.
   *
   * @return true while {@link #setRecording} has it on
   */
  public static boolean recording() {
    return recording;
  }

  /**
   * Records one hit of a store, up to {@link #RECORD_CAP} a store.
   *
   * @param name the danger model's name
   * @param embedding the store's embedding of the wave
   * @param value the guess factor that hit
   */
  public static void record(String name, double[] embedding, double value) {
    if (!recording || name.startsWith(UNFED)) return;
    List<float[]> rows = RECORD.computeIfAbsent(name, k -> new ArrayList<>());
    if (rows.size() >= RECORD_CAP) return;
    float[] row = new float[embedding.length + 1];
    for (int i = 0; i < embedding.length; i++) row[i] = (float) embedding[i];
    row[embedding.length] = (float) value;
    rows.add(row);
  }

  /**
   * The recording, in the form {@link RefSeedData} ships.
   *
   * @return the bytes, empty when nothing was recorded
   */
  public static byte[] recorded() {
    return RECORD.isEmpty() ? new byte[0] : encode(RECORD);
  }

  /** One recording: the store count, then each store's name, row count, row width and rows. */
  static byte[] encode(Map<String, List<float[]>> points) {
    try {
      ByteArrayOutputStream bytes = new ByteArrayOutputStream();
      DataOutputStream out = new DataOutputStream(bytes);
      out.writeInt(points.size());
      for (Map.Entry<String, List<float[]>> e : points.entrySet()) {
        List<float[]> rows = e.getValue();
        out.writeUTF(e.getKey());
        out.writeInt(rows.size());
        out.writeInt(rows.isEmpty() ? 0 : rows.get(0).length);
        for (float[] row : rows) for (float x : row) out.writeFloat(x);
      }
      out.flush();
      return bytes.toByteArray();
    } catch (IOException ex) {
      return new byte[0];
    }
  }

  /** Reads recordings laid end to end; a store named in several keeps its rows in that order. */
  static Map<String, List<float[]>> decode(byte[] data) {
    Map<String, List<float[]>> points = new LinkedHashMap<>();
    try {
      DataInputStream in = new DataInputStream(new ByteArrayInputStream(data));
      while (in.available() > 0) {
        int stores = in.readInt();
        for (int s = 0; s < stores; s++) {
          String name = in.readUTF();
          int rows = in.readInt();
          int width = in.readInt();
          List<float[]> list = points.computeIfAbsent(name, k -> new ArrayList<>());
          for (int r = 0; r < rows; r++) {
            float[] row = new float[width];
            for (int k = 0; k < width; k++) row[k] = in.readFloat();
            list.add(row);
          }
        }
      }
    } catch (IOException | RuntimeException ex) {
      // A damaged set is worth nothing: the stores start empty, as without the line.
      return Collections.emptyMap();
    }
    return points;
  }

  /** Decodes the shipped set ahead of the turn that loads it. */
  public static void warm() {
    shipped();
  }

  /** The shipped points by store, read once. */
  static Map<String, List<float[]>> shipped() {
    if (shipped == null) {
      StringBuilder text = new StringBuilder();
      for (String chunk : RefSeedData.B64) text.append(chunk);
      try {
        shipped = decode(Base64.getDecoder().decode(text.toString()));
      } catch (IllegalArgumentException ex) {
        shipped = Collections.emptyMap();
      }
    }
    return shipped;
  }
}
