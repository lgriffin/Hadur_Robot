package hadur117.core.move;

import hadur117.core.model.Wave;

/**
 * COUNTER-3: a smooth preference over a wave's firing angles, drawn once per wave. The surf multiplies an
 * option's danger on the wave by {@code 1 + mix * at(wave, angle)}, so of two options priced nearly alike
 * the one taken changes from wave to wave in a way their gun cannot read from our state, while an option
 * that is clearly cheaper still wins.
 *
 * <p>The field is a cosine over the firing angle with one to two periods across the wave's escape range.
 * Period and phase come from the wave's fire time and source through a SplitMix finaliser: fixed for the
 * wave's whole flight (the surf re-rates every tick and must not change its mind for no reason), smooth
 * (neighbouring end points get neighbouring values) and the same in a replay (RES-6: no unseeded randomness
 * in the core).</p>
 */
final class MixField {

    private MixField() {
    }

    /**
     * The field's value where an option meets the wave.
     *
     * @param w the wave
     * @param angle the absolute firing angle from the wave's source, in radians
     * @return a value in [-1, 1]
     */
    static double at(Wave w, double angle) {
        long z = mix(key(w));
        double periods = 1.0 + unit(z);
        double phase = 2.0 * Math.PI * unit(mix(z));
        return Math.cos(Math.PI * periods * angle / w.maxEscapeAngle() + phase);
    }

    /** The wave's own key: fire time and where it was fired from, so two rounds do not repeat each other. */
    static long key(Wave w) {
        return w.fireTime * 0x9E3779B97F4A7C15L
            + Double.doubleToLongBits(w.sourceLocation.x) + 31L * Double.doubleToLongBits(w.sourceLocation.y);
    }

    /** SplitMix64's finaliser. */
    static long mix(long z) {
        z += 0x9E3779B97F4A7C15L;
        z = (z ^ (z >>> 30)) * 0xBF58476D1CE4E5B9L;
        z = (z ^ (z >>> 27)) * 0x94D049BB133111EBL;
        return z ^ (z >>> 31);
    }

    /** The top 53 bits as a number in [0, 1). */
    static double unit(long z) {
        return (z >>> 11) * 0x1.0p-53;
    }
}
