package hadur117.core.knn;

import hadur117.core.model.Wave;

/**
 * A feature space for a {@link KnnView}: which features of a {@link Wave} make up its point, and how
 * much each of them counts when two points are compared.
 *
 * <p>A view files a wave under {@link #dataPointFromWave(Wave)} when it breaks, and looks for waves
 * like the present one with {@link #dataPointFromWave(Wave, boolean)}. Most features come from
 * {@link WaveFeatures} and lie in about [0, 1], so the weights alone say what matters.</p>
 *
 * <p>A point has one value per weight. The view's {@link NeighbourMemory} is sized from the weights and reads
 * both by position.</p>
 *
 * <p>Credit: parts of this class (names, settings and a few statements) follow Diamond 1.8.22 by Voidious,
 * zlib licence. The rest is our own code.</p>
 */
public abstract class DistanceFormula {
    /**
     * What each feature counts for. The tree multiplies a difference by its weight before it squares
     * it, so twice the weight is four times the squared distance. The view's tree holds this same
     * array: replace it through {@link KnnView#setWeights(double[])}, never edit it in place.
     */
    public double[] weights;

    /**
     * A space with one feature per weight.
     *
     * @param weights what each feature counts for, in the order of the point's values
     */
    protected DistanceFormula(double... weights) {
        this.weights = weights;
    }

    /**
     * The wave's point in this space.
     *
     * @param w the wave, as it was when fired
     * @param aiming true to ask about the shot we are about to fire, false to file a wave that has
     *     broken; only the gun formulas tell the two apart
     * @return a new array, one value per weight
     */
    public abstract double[] dataPointFromWave(Wave w, boolean aiming);

    /**
     * The point a broken wave is filed under.
     *
     * @param w the wave, as it was when fired
     * @return a new array, one value per weight
     */
    public double[] dataPointFromWave(Wave w) {
        return dataPointFromWave(w, false);
    }
}
