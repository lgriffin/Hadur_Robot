// Ported from BeepBoop 2.0 by Kevin Clark (https://robowiki.net/wiki/BeepBoop); credit: package-info.java of hadur117.ref.
package hadur117.ref.model;

import hadur117.ref.utils.MathUtils;
import hadur117.ref.wave.WaveWithFeatures;

import java.util.ArrayList;
import java.util.List;

import hadur117.ref.utils.KdTree;
import hadur117.ref.utils.KdTree.Entry;
import hadur117.ref.utils.FastTrig;

/** KNN lookup for featurized waves built on top of Rednaxela's KD Tree implementation. */
public class WaveKNN<T> {
  private final KdTree<T> tree;
  private final String[] features;
  private final int[] featureIndex;
  private final double[] scratch = new double[FEATURE_NAMES.length];  // refilled in full by every embed
  private final double[][] params;
  private final double distanceScale;
  private final int maxNeighbors;
  private final double neighborhoodSizeDivider;
  private final List<double[][]> neuralNet;
  private final List<double[]> activations;

  public static class Builder<T> {
    private String[] features;
    private double[][] params;
    private double distanceScale;
    private double neighborhoodSizeDivider;
    private int maxNeighbors;
    private int maxTreeSize = 50000;
    private String neuralNet;

    public Builder<T> features(String[] val) {features = val; return this;}
    public Builder<T> params(double[][] val) {params = val; return this;}
    public Builder<T> distanceScale(double val) {distanceScale = val; return this;}
    public Builder<T> neighborhoodSizeDivider(double val) {neighborhoodSizeDivider = val; return this;}
    public Builder<T> maxNeighbors(int val) {maxNeighbors = val; return this;}
    public Builder<T> maxTreeSize(int val) {maxTreeSize = val; return this;}
    public Builder<T> nn(String val) {neuralNet = val; return this;}
    public WaveKNN<T> build() {return new WaveKNN<T>(this);}
  }

  public WaveKNN(Builder<T> builder) {
    tree = new KdTree.Manhattan<>(builder.features.length, hadur117.ref.utils.TreeCap.apply(builder.maxTreeSize));
    this.features = builder.features;
    featureIndex = new int[features.length];
    for (int i = 0; i < features.length; i++) {
      featureIndex[i] = java.util.Arrays.asList(FEATURE_NAMES).indexOf(features[i]);
      if (featureIndex[i] < 0) {
        throw new NullPointerException("unknown feature " + features[i]);
      }
    }
    this.params = builder.params;
    this.distanceScale = builder.distanceScale;
    this.maxNeighbors = builder.maxNeighbors;
    this.neighborhoodSizeDivider = builder.neighborhoodSizeDivider;
    neuralNet = new ArrayList<>();
    activations = new ArrayList<>();
    if (builder.neuralNet != null) {
      for (String matrixData: builder.neuralNet.split("\n")) {
        String[] rows = matrixData.split(",");
        double[][] M = new double[rows.length][rows[0].split(" ").length];
        for (int i = 0; i < rows.length; i++) {
          String[] row = rows[i].strip().split(" ");
          for (int j = 0; j < row.length; j++) {
            M[i][j] = Double.valueOf(row[j]);
          }
        }
        neuralNet.add(M);
        activations.add(new double[M[0].length]);
      }
    }
  }

  public void addPoint(WaveWithFeatures w, T value) {
    tree.addPoint(embed(w), value);
  }

  /**
   * REF-29: how many points the store holds.
   *
   * @return the tree's size
   */
  public int size() {
    return tree.size();
  }

  /**
   * REF-29: adds a point by the embedding it was stored under.
   *
   * @param embedding the point, as {@link #embed} gave it when it was recorded
   * @param value the value stored with it
   * @return false when the embedding is not this store's width, and nothing is added
   */
  public boolean addEmbedded(double[] embedding, T value) {
    if (embedding.length != features.length) return false;
    tree.addPoint(embedding, value);
    return true;
  }

  public List<Entry<T>> getNeighbors(WaveWithFeatures w) {
    return tree.nearestNeighbor(embed(w), getNumNeighbors(), false);
  }

  public List<Entry<T>> getNeighbors(WaveWithFeatures w, int numNeighbors) {
    return tree.nearestNeighbor(embed(w), numNeighbors, false);
  }

  public int getNumNeighbors() {
    return Math.min(maxNeighbors, Math.max(5, (int)(tree.size() / neighborhoodSizeDivider)));
  }

  public boolean isEmpty() {
    return tree.size() > 0;
  }

  public double[] embed(WaveWithFeatures w) {
    normalizedFeatures(w, scratch);
    return embed(scratch);
  }

  private double[] embed(double[] normalizedFeatures) {
    double[] embedding = new double[features.length];
    for (int i = 0; i < features.length; i++) {
      double featureVal = normalizedFeatures[featureIndex[i]];
      embedding[i] = params[i].length == 1 ? params[i][0] * featureVal :
        params[i][0] * Math.pow(1e-4 + params[i][1] + featureVal, params[i][2]);
    }

    if (!neuralNet.isEmpty()) {
      // simple MLP neural network
      double[] h = embedding;
      for (int layer = 0; layer < neuralNet.size(); layer++) {
        double[][] M = neuralNet.get(layer);
        double[] newH = activations.get(layer);
        for (int i = 0; i < h.length; i++) {
          for (int j = 0; j < newH.length; j++) {
            if (i == 0) {
              newH[j] = M[i][j] * h[i];
            } else {
              newH[j] += M[i][j] * h[i];
            }
          }
        }
        // ReLU activation
        if (layer != neuralNet.size() - 1) {
          for (int i = 0; i < newH.length; i++) {
            newH[i] = Math.max(0, newH[i]);
          }
        }
        h = newH;
      }
      for (int i = 0; i < embedding.length; i++) {
        embedding[i] *= h[i];
      }
    }

    return embedding;
  }

  public double[] getWeights(List<Entry<T>> neighbors) {
    // softmax-rescaled distances to neighbors
    double[] weights = new double[neighbors.size()];
    double maxLogit = Double.NEGATIVE_INFINITY;
    for (int i = 0; i < neighbors.size(); i++) {
      double distance = neighbors.get(i).distance;
      double logit = distance * distanceScale;
      weights[i] = logit;
      maxLogit = Math.max(logit, maxLogit);
    }
    MathUtils.softmax(weights, maxLogit);
    return weights;
  }

  static final String[] FEATURE_NAMES = {
      "virtuality",
      "power",
      "bft",
      "accel",
      "accelSign",
      "latVel",
      "vel",
      "vel=8",
      "advVel",
      "advDir",
      "vChangeTimer",
      "dirChangeTimer",
      "decelTimer",
      "distanceLast10",
      "distanceLast20",
      "mirrorOffset",
      "orbitalWallAhead",
      "orbitalWallReverse",
      "maeWallAhead",
      "maeWallReverse",
      "stickWallAhead",
      "stickWallReverse",
      "stickWallAhead2",
      "stickWallReverse2",
      "stickWallAhead=0",
      "stickWallReverse=0",
      "gameTime",
      "shotsFired",
      "currentGF",
      "didHit",
      "didCollide",
  };

  /** Writes the normalized features of {@code w} into {@code out}, at the positions of {@link #FEATURE_NAMES}. */
  static void normalizedFeatures(WaveWithFeatures w, double[] out) {
    double bft = w.distance / w.speed;
    double latVel = w.velocity * FastTrig.sin(w.relativeHeading);
    double advVel = w.velocity * FastTrig.cos(w.relativeHeading);
    double advDir = w.moveDirection * FastTrig.cos(w.relativeHeading);
    out[0] = w.virtuality / 5;  // virtuality
    out[1] = w.power / 3;  // power
    out[2] = bft / 100;  // bft
    out[3] = Math.max(2 + w.accel, 0) / 2;  // accel
    out[4] = Math.signum(w.accel);  // accelSign
    out[5] = Math.abs(latVel) / 8;  // latVel
    out[6] = Math.abs(w.velocity) / 8;  // vel
    out[7] = Math.abs(w.velocity) > 7.9 ? 1.0 : 0.0;  // vel=8
    out[8] = (advVel + 16) / 8;  // advVel
    out[9] = (advDir + 1) / 2;  // advDir
    out[10] = Math.min(w.vChangeTimer, 70) / bft;  // vChangeTimer
    out[11] = Math.min(w.dirChangeTimer, 70) / bft;  // dirChangeTimer
    out[12] = Math.min(w.decelTimer, 70) / bft;  // decelTimer
    out[13] = w.distanceLast10 / 80;  // distanceLast10
    out[14] = w.distanceLast20 / 160;  // distanceLast20
    out[15] = w.mirrorOffset + Math.PI;  // mirrorOffset
    out[16] = w.orbitalWallAhead / 1.5;  // orbitalWallAhead
    out[17] = w.orbitalWallReverse / 1.5;  // orbitalWallReverse
    out[18] = w.maeWallAhead;  // maeWallAhead
    out[19] = w.maeWallReverse;  // maeWallReverse
    out[20] = w.stickWallAhead / (Math.PI / 2);  // stickWallAhead
    out[21] = w.stickWallReverse / (Math.PI / 2);  // stickWallReverse
    out[22] = w.stickWallAhead2 / (Math.PI / 2);  // stickWallAhead2
    out[23] = w.stickWallReverse2 / (Math.PI / 2);  // stickWallReverse2
    out[24] = w.stickWallAhead < 0.001 ? 1.0 : 0.0;  // stickWallAhead=0
    out[25] = w.stickWallReverse < 0.001 ? 1.0 : 0.0;  // stickWallReverse=0
    out[26] = w.fireTime / 500.0;  // gameTime
    out[27] = w.shotsFired / 1000.0;  // shotsFired
    out[28] = (1 + w.currentGF) / 2;  // currentGF
    out[29] = w.didHit ? 1.0 : 0.0;  // didHit
    out[30] = w.didCollide ? 1.0 : 0.0;  // didCollide
  }
}
