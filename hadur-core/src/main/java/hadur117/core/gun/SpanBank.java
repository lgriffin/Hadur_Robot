package hadur117.core.gun;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * GUN-63: the span gun's settings as lines of text, so that every fitted number is data and a bench
 * build can swap the whole bank ({@code build-ablation.sh}).
 *
 * <p>Lines, in any order, {@code #} starting a comment:</p>
 * <ul>
 * <li>{@code space NAME falloff F near LEAST MOST per P cap N}: a space; a recalled point's weight is
 *     {@code exp(F * distance)}, a recall uses one point per {@code P} held, between {@code LEAST} and
 *     {@code MOST}, and the memory keeps {@code N} points.</li>
 * <li>{@code use NAME READING GAIN SHIFT BEND}: a reading of that space ({@link SpanInputs#NAMES}), in
 *     order, with its curve.</li>
 * <li>{@code net NAME LAYER V V ...}: one row of a layer of that space's net, rows in order; a layer's
 *     row count is the width of what feeds it.</li>
 * <li>{@code pick NAME below RATE early SHOTS wide Z narrow Z}: the space named aims while our hit
 *     rate, less {@code Z} standard errors ({@code wide} for the first {@code SHOTS} shots, {@code narrow}
 *     after), is at or under {@code RATE}; the first space aims otherwise.</li>
 * </ul>
 */
public final class SpanBank {

    private static final class Plan {
        String name;
        double falloff = -0.5;
        int least = 5;
        int most = 100;
        double per = 5;
        int cap = 50000;
        final List<Integer> reading = new ArrayList<>();
        final List<double[]> curve = new ArrayList<>();
        final List<List<double[]>> net = new ArrayList<>();
    }

    private final Map<String, Plan> plans = new LinkedHashMap<>();
    private String pickName;
    private double pickBelow;
    private int pickEarly;
    private double pickWide;
    private double pickNarrow;

    private SpanBank() { }

    /**
     * Reads a bank.
     *
     * @param text the bank's lines
     * @return the bank
     * @throws IllegalArgumentException when a line cannot be read, a space has no reading, or a net does
     *     not fit its space
     */
    public static SpanBank parse(String text) {
        SpanBank bank = new SpanBank();
        for (String raw : text.split("\n")) {
            String line = raw.trim();
            if (line.isEmpty() || line.startsWith("#")) continue;
            String[] t = line.split("\\s+");
            try {
                bank.take(t);
            } catch (RuntimeException e) {
                throw new IllegalArgumentException("span bank line not read: " + line, e);
            }
        }
        if (bank.plans.isEmpty()) throw new IllegalArgumentException("span bank has no space");
        for (Plan p : bank.plans.values()) bank.check(p);
        if (bank.pickName != null && !bank.plans.containsKey(bank.pickName)) {
            throw new IllegalArgumentException("span bank picks a space it does not have: " + bank.pickName);
        }
        return bank;
    }

    private void take(String[] t) {
        switch (t[0]) {
            case "space": {
                Plan p = new Plan();
                p.name = t[1];
                for (int i = 2; i < t.length; i++) {
                    switch (t[i]) {
                        case "falloff": p.falloff = Double.parseDouble(t[++i]); break;
                        case "near": p.least = Integer.parseInt(t[++i]); p.most = Integer.parseInt(t[++i]); break;
                        case "per": p.per = Double.parseDouble(t[++i]); break;
                        case "cap": p.cap = Integer.parseInt(t[++i]); break;
                        default: throw new IllegalArgumentException("unknown word " + t[i]);
                    }
                }
                if (p.least < 1 || p.most < p.least || !(p.per > 0) || p.cap < 1) {
                    throw new IllegalArgumentException("space out of range");
                }
                plans.put(p.name, p);
                break;
            }
            case "use": {
                Plan p = plan(t[1]);
                int index = SpanInputs.indexOf(t[2]);
                if (index < 0) throw new IllegalArgumentException("unknown reading " + t[2]);
                p.reading.add(index);
                p.curve.add(new double[] {Double.parseDouble(t[3]), Double.parseDouble(t[4]), Double.parseDouble(t[5])});
                break;
            }
            case "net": {
                Plan p = plan(t[1]);
                int layer = Integer.parseInt(t[2]);
                while (p.net.size() <= layer) p.net.add(new ArrayList<>());
                double[] row = new double[t.length - 3];
                for (int i = 3; i < t.length; i++) row[i - 3] = Double.parseDouble(t[i]);
                p.net.get(layer).add(row);
                break;
            }
            case "pick": {
                pickName = t[1];
                for (int i = 2; i < t.length; i++) {
                    switch (t[i]) {
                        case "below": pickBelow = Double.parseDouble(t[++i]); break;
                        case "early": pickEarly = Integer.parseInt(t[++i]); break;
                        case "wide": pickWide = Double.parseDouble(t[++i]); break;
                        case "narrow": pickNarrow = Double.parseDouble(t[++i]); break;
                        default: throw new IllegalArgumentException("unknown word " + t[i]);
                    }
                }
                break;
            }
            default:
                throw new IllegalArgumentException("unknown line " + t[0]);
        }
    }

    private Plan plan(String name) {
        Plan p = plans.get(name);
        if (p == null) throw new IllegalArgumentException("no space " + name);
        return p;
    }

    private void check(Plan p) {
        if (p.reading.isEmpty()) throw new IllegalArgumentException("span space without a reading: " + p.name);
        int width = p.reading.size();
        for (List<double[]> layer : p.net) {
            if (layer.size() != width) throw new IllegalArgumentException("span net does not fit: " + p.name);
            int out = layer.get(0).length;
            for (double[] row : layer) {
                if (row.length != out) throw new IllegalArgumentException("span net row lengths differ: " + p.name);
            }
            width = out;
        }
        if (!p.net.isEmpty() && width != p.reading.size()) {
            throw new IllegalArgumentException("span net must end at the space's width: " + p.name);
        }
    }

    /** The spaces' names, the first being the one that aims unless the pick line says otherwise. */
    public List<String> names() {
        return new ArrayList<>(plans.keySet());
    }

    /**
     * A new space of this bank, its memory empty.
     *
     * @param name one of {@link #names()}
     * @return the space
     */
    SpanSpace open(String name) {
        Plan p = plan(name);
        int n = p.reading.size();
        int[] reading = new int[n];
        double[] gain = new double[n];
        double[] shift = new double[n];
        double[] bend = new double[n];
        for (int i = 0; i < n; i++) {
            reading[i] = p.reading.get(i);
            gain[i] = p.curve.get(i)[0];
            shift[i] = p.curve.get(i)[1];
            bend[i] = p.curve.get(i)[2];
        }
        double[][][] net = new double[p.net.size()][][];
        for (int l = 0; l < net.length; l++) net[l] = p.net.get(l).toArray(new double[0][]);
        return new SpanSpace(p.name, reading, gain, shift, bend, net, p.falloff, p.least, p.most, p.per, p.cap);
    }

    /** The space the pick line names, or null when the bank has no pick line. */
    String pickName() {
        return pickName;
    }

    /**
     * Whether the picked space aims.
     *
     * @param hits our real bullets that hit
     * @param shots our real bullets that have resolved
     * @return true while the hit rate, less its allowance, is at or under the pick line's rate
     */
    boolean picks(int hits, int shots) {
        if (pickName == null) return false;
        double rate = shots > 0 ? (double) hits / shots : 0.0;
        double error = Math.sqrt(rate * (1.0 - rate) / Math.max(1, shots));
        return rate - (shots < pickEarly ? pickWide : pickNarrow) * error <= pickBelow;
    }

    /**
     * GUN-63: a bank's text with every space's memory held to at most {@code most} points. A space
     * that already keeps fewer is left as it is.
     *
     * @param text the bank's lines
     * @param most the most points a space may keep, 1 or more
     * @return the text with each {@code cap} lowered to {@code most} where it was higher
     */
    static String capped(String text, int most) {
        StringBuilder out = new StringBuilder();
        for (String line : text.split("\n")) {
            String[] t = line.trim().split("\\s+");
            if (t.length > 0 && t[0].equals("space")) {
                boolean seen = false;
                for (int k = 1; k + 1 < t.length; k++) {
                    if (t[k].equals("cap")) {
                        t[k + 1] = Integer.toString(Math.min(most, Integer.parseInt(t[k + 1])));
                        seen = true;
                    }
                }
                line = String.join(" ", t) + (seen ? "" : " cap " + Math.min(most, 50000));
            }
            out.append(line).append('\n');
        }
        return out.toString();
    }
}
