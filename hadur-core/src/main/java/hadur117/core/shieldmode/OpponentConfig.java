package hadur117.core.shieldmode;

import java.util.Collections;
import java.util.EnumMap;
import java.util.Map;

/**
 * CONF-1: one opponent's settings from the mode table's {@code config:} lines, a value for each
 * {@link Knob} a line names and nothing for the rest. A knob with no value leaves the robot as
 * it plays without the line, so the empty config changes nothing.
 *
 * <p>The settings of a line are {@code key=value} pairs joined by commas, with no space:
 * {@code pow.cap=1.2,mov.dist=450}. A line is taken whole or not at all: an unknown key, a value
 * that is not a number, one outside its knob's range, a fraction for a whole knob or a key named
 * twice refuses the line, so a typing slip never half-applies.</p>
 */
public final class OpponentConfig {

    /** The config with no knob set. */
    public static final OpponentConfig NONE = new OpponentConfig(Collections.<Knob, Double>emptyMap());

    private final Map<Knob, Double> values;

    public String dump() { return values.toString(); }

    private OpponentConfig(Map<Knob, Double> values) {
        this.values = values;
    }

    /**
     * Reads the settings of one line.
     *
     * @param settings the {@code key=value} pairs, comma-joined
     * @return the config, or null when the settings are malformed
     */
    public static OpponentConfig parse(String settings) {
        if (settings == null || settings.isEmpty()) return null;
        Map<Knob, Double> values = new EnumMap<>(Knob.class);
        for (String pair : settings.split(",", -1)) {
            int eq = pair.indexOf('=');
            if (eq <= 0 || eq == pair.length() - 1) return null;
            Knob knob = Knob.of(pair.substring(0, eq));
            if (knob == null || values.containsKey(knob)) return null;
            double value;
            try {
                value = Double.parseDouble(pair.substring(eq + 1));
            } catch (NumberFormatException e) {
                return null;
            }
            if (!knob.accepts(value)) return null;
            values.put(knob, value);
        }
        return new OpponentConfig(Collections.unmodifiableMap(values));
    }

    /**
     * This config with another's values laid over it: where both set a knob, the other's wins.
     *
     * @param over the later line's config
     * @return the merged config
     */
    public OpponentConfig with(OpponentConfig over) {
        if (over == null || over.values.isEmpty()) return this;
        if (values.isEmpty()) return over;
        Map<Knob, Double> merged = new EnumMap<>(Knob.class);
        merged.putAll(values);
        merged.putAll(over.values);
        return new OpponentConfig(Collections.unmodifiableMap(merged));
    }

    /**
     * Whether a line set the knob.
     *
     * @param knob the knob
     * @return whether it has a value
     */
    public boolean has(Knob knob) {
        return values.containsKey(knob);
    }

    /**
     * The knob's value.
     *
     * @param knob the knob
     * @param unset what to answer when no line set it
     * @return the value, or {@code unset}
     */
    public double get(Knob knob, double unset) {
        Double v = values.get(knob);
        return v == null ? unset : v;
    }

    /**
     * A switch knob's value.
     *
     * @param knob the knob
     * @param unset what to answer when no line set it
     * @return whether the line set it to 1, or {@code unset}
     */
    public boolean on(Knob knob, boolean unset) {
        Double v = values.get(knob);
        return v == null ? unset : v != 0.0;
    }

    /** Whether no knob is set. */
    public boolean isEmpty() {
        return values.isEmpty();
    }

    /** How many knobs are set. */
    public int size() {
        return values.size();
    }
}
