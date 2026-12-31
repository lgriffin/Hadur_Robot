package hadur117.core.move;

import hadur117.core.physics.SimpleAims;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * CROWD-7: a bank: the danger crowd's settings and members written as lines of text, so that everything
 * fitted is data and one engine runs any bank. A line is a kind, a name and {@code key=value} pairs:
 *
 * <pre>
 * crowd settings bins=121 lambda=12 trust=1 renorm=0 keep=0.95 power=2 proven=1.5 floor=0.0001 gain=0
 *       body=1 scale=open|reach metric=line|block margin=1.28,0.84,50 idle=1 middle=0.1,5
 * aim   NAME band=0:1 factor=0.5 spread=0 centre=0 say=head-on@1:1,linear@1:0.5
 * here  NAME band=0.08:1 factor=1 mirror=0.5
 * knn   NAME taught=bullets|visits band=0:1 factor=1 k=40 least=1 over=3 cap=20000 fall=6
 *       in=flight:4,lateral:4,advance:1
 * pattern NAME band=0.06:1 factor=0.5 ahead=64 longest=40 places=10 cap=30000
 * </pre>
 *
 * <p>Any member line may carry {@code open=2}: a further factor while the enemy's bullets keep to the middle
 * (CROWD-8). A pattern member plays a gun that matches patterns in how we move (CROWD-9).</p>
 *
 * <p>{@code band} is the enemy hit rates, as shares of its shots, between which the member is on (CROWD-4).
 * An aim is one of {@code head-on, linear, circular, average-linear, simple-linear, asin-linear}, aimed
 * {@code @0}, {@code @1} or {@code @2} ticks before the wave's own, with its share of the member's say;
 * or one of the crowd's own rules (CROWD-10): {@code walk, walk-stop, arc-stop, walk-mean, fixed-linear}.
 * An input is one of {@link CrowdInputs#NAMES} with its weight. A key left out keeps its default.</p>
 */
final class CrowdBank {

    private static final String[] AIMS = {"head-on", "linear", "circular", "average-linear", "simple-linear", "asin-linear"};

    // BANK-BEGIN (the bench swaps the lines between these two marks to try another bank)
    /** Our own bank: set by hand, until the one fitted on our logs replaces it. */
    static final String[] OURS = {
        "crowd settings bins=121 lambda=12 trust=1 renorm=0 keep=0.95 power=2 proven=1.5 floor=0.0001 gain=0"
            + " scale=open metric=line margin=1.28,0.84,50 idle=1",
        "aim head-on band=0:1 factor=0.5 say=head-on@1:1",
        "aim linear band=0:1 factor=0.5 say=linear@1:1",
        "aim circular band=0:1 factor=0.5 say=circular@1:1",
        "knn near taught=bullets band=0:1 k=40 over=3 cap=20000 fall=6 in=flight:4,lateral:4,advance:1",
        "knn walls taught=bullets band=0:1 k=40 over=3 cap=20000 fall=6"
            + " in=flight:3,lateral:3,escape-ahead:3,escape-behind:2",
        "knn timers taught=bullets band=0:1 k=40 over=3 cap=20000 fall=6"
            + " in=flight:3,lateral:2,accel:3,speed-change:3,moved-10:2",
        "knn turns taught=bullets band=0:1 k=40 over=3 cap=20000 fall=6"
            + " in=flight:3,speed:2,reversal:3,brake:2,moved-20:2",
        "knn full taught=bullets band=0:1 k=40 over=3 cap=20000 fall=6"
            + " in=flight:3,lateral:4,advance:2,accel:2,escape-ahead:4,escape-behind:2,speed-change:3,reversal:2",
        "knn visits-near taught=visits band=0.08:1 k=40 over=3 cap=20000 fall=6 in=flight:4,lateral:4,advance:1",
        "knn visits-full taught=visits band=0.08:1 k=40 over=3 cap=20000 fall=6"
            + " in=flight:3,lateral:4,advance:2,accel:2,escape-ahead:4,escape-behind:2,speed-change:3,reversal:2",
    };
    // BANK-END

    private CrowdBank() {
    }

    /** A crowd built from our own bank. */
    static DangerCrowd ours() {
        return build(OURS);
    }

    /**
     * CROWD-18: a crowd built from the second bank ({@link CrowdBankText#REFERENCE}), every member's store held
     * to at most {@code limit} outcomes.
     *
     * @param limit the most outcomes a member keeps; 0 or less leaves the bank's own caps
     */
    static DangerCrowd second(int limit) {
        return build(CrowdBankText.REFERENCE, limit);
    }

    /**
     * CROWD-12: our own bank with every member's store held to at most {@code limit} outcomes (a pattern
     * member to eight times that many ticks), so that a long battle cannot make each look-up cost the turn.
     *
     * @param limit the most outcomes a member keeps; 0 or less leaves the bank's own caps
     */
    static DangerCrowd ours(int limit) {
        return build(OURS, limit);
    }

    /**
     * A crowd built from a bank's lines.
     *
     * @param lines the bank; blank lines and lines starting with {@code #} are skipped
     * @return the crowd, with nothing learned
     * @throws IllegalArgumentException if a line cannot be read, naming the line
     */
    static DangerCrowd build(String[] lines) {
        return build(lines, 0);
    }

    /**
     * CROWD-12: a crowd built from a bank's lines, every member's store held to at most {@code limit}
     * outcomes (a pattern member to eight times that many ticks, and never under what it needs to look back).
     *
     * @param lines the bank
     * @param limit the most outcomes a member keeps; 0 or less leaves the bank's own caps
     * @return the crowd, with nothing learned
     */
    static DangerCrowd build(String[] lines, int limit) {
        DangerCrowd.Settings settings = new DangerCrowd.Settings();
        boolean cityBlock = false;
        List<String[]> memberLines = new ArrayList<>();
        for (String line : lines) {
            String text = line.trim();
            if (text.isEmpty() || text.startsWith("#")) continue;
            String[] parts = text.split("\\s+");
            if (parts.length < 2) throw new IllegalArgumentException("bank line needs a kind and a name: " + text);
            if (parts[0].equals("crowd")) {
                Map<String, String> kv = pairs(parts, text);
                settings.bins = (int) number(kv, "bins", settings.bins, text);
                settings.lambda = number(kv, "lambda", settings.lambda, text);
                settings.trust = number(kv, "trust", settings.trust, text);
                settings.renorm = number(kv, "renorm", settings.renorm ? 1 : 0, text) != 0;
                settings.keep = number(kv, "keep", settings.keep, text);
                settings.power = number(kv, "power", settings.power, text);
                settings.proven = number(kv, "proven", settings.proven, text);
                settings.floor = number(kv, "floor", settings.floor, text);
                settings.gain = number(kv, "gain", settings.gain, text);
                settings.body = number(kv, "body", settings.body, text);
                if (kv.containsKey("middle")) {
                    String[] m = kv.remove("middle").split(",");
                    if (m.length != 2) throw new IllegalArgumentException("middle=guess factor,rounds: " + text);
                    settings.middle = parse(m[0], text);
                    settings.middleRounds = (int) parse(m[1], text);
                }
                settings.flattenIdle = number(kv, "idle", settings.flattenIdle ? 1 : 0, text) != 0;
                settings.reach = choice(kv, "scale", "open", "reach", settings.reach, text);
                cityBlock = choice(kv, "metric", "line", "block", cityBlock, text);
                if (kv.containsKey("margin")) {
                    String[] m = kv.remove("margin").split(",");
                    if (m.length != 3) throw new IllegalArgumentException("margin=early,late,from: " + text);
                    settings.early = parse(m[0], text);
                    settings.late = parse(m[1], text);
                    settings.lateFrom = (int) parse(m[2], text);
                }
                if (!kv.isEmpty()) throw new IllegalArgumentException("unknown key " + kv.keySet() + ": " + text);
            } else {
                memberLines.add(parts);
            }
        }
        List<CrowdMember> members = new ArrayList<>();
        for (String[] parts : memberLines) members.add(member(parts, cityBlock, limit));
        if (members.isEmpty()) throw new IllegalArgumentException("a bank needs a member");
        return new DangerCrowd(settings, members);
    }

    private static CrowdMember member(String[] parts, boolean cityBlock, int limit) {
        String text = String.join(" ", parts);
        String name = parts[1];
        Map<String, String> kv = pairs(parts, text);
        double min = 0;
        double max = 1;
        if (kv.containsKey("band")) {
            String[] b = kv.remove("band").split(":");
            if (b.length != 2) throw new IllegalArgumentException("band=low:high: " + text);
            min = parse(b[0], text);
            max = parse(b[1], text);
        }
        double factor = number(kv, "factor", 1.0, text);
        double opening = number(kv, "open", 1.0, text);
        CrowdMember made;
        switch (parts[0]) {
            case "aim": {
                double spread = number(kv, "spread", 0.0, text);
                double centre = number(kv, "centre", 0.0, text);
                String[] says = kv.containsKey("say") ? kv.remove("say").split(",") : new String[0];
                int[] aims = new int[says.length];
                double[] shares = new double[says.length];
                for (int i = 0; i < says.length; i++) {
                    String[] s = says[i].split("[@:]");
                    int type = java.util.Arrays.asList(AIMS).indexOf(s[0]);
                    int own = java.util.Arrays.asList(CrowdAims.NAMES).indexOf(s[0]);
                    if (s.length != 3 || (type < 0 && own < 0)) throw new IllegalArgumentException("say=aim@ticks:share: " + text);
                    int lag = (int) parse(s[1], text);
                    if (lag < 0 || lag >= SimpleAims.LAGS) throw new IllegalArgumentException("an aim is 0 to 2 ticks back: " + text);
                    aims[i] = type >= 0 ? lag * SimpleAims.TYPES + type : CrowdAims.BASE + 10 * lag + own;
                    shares[i] = parse(s[2], text);
                }
                if (says.length == 0 && !(centre > 0)) throw new IllegalArgumentException("an aim member needs a say: " + text);
                made = new CrowdMember.Aim(name, min, max, factor, aims, shares, spread, centre);
                break;
            }
            case "here":
                made = new CrowdMember.Here(name, min, max, factor, number(kv, "mirror", 0.5, text));
                break;
            case "knn": {
                boolean bullets = !choice(kv, "taught", "bullets", "visits", false, text);
                int most = (int) number(kv, "k", 40, text);
                int least = (int) number(kv, "least", 1, text);
                double over = number(kv, "over", 3, text);
                int cap = (int) number(kv, "cap", 20_000, text);
                if (limit > 0) cap = Math.min(cap, limit);
                double fall = number(kv, "fall", 6.0, text);
                if (!kv.containsKey("in")) throw new IllegalArgumentException("a knn member needs in=: " + text);
                String[] ins = kv.remove("in").split(",");
                int[] inputs = new int[ins.length];
                double[] weights = new double[ins.length];
                for (int i = 0; i < ins.length; i++) {
                    int colon = ins[i].lastIndexOf(':');
                    inputs[i] = colon < 0 ? -1 : CrowdInputs.index(ins[i].substring(0, colon));
                    if (inputs[i] < 0) throw new IllegalArgumentException("in=input:weight, no input " + ins[i] + ": " + text);
                    weights[i] = parse(ins[i].substring(colon + 1), text);
                }
                made = new CrowdMember.Knn(name, bullets, min, max, factor, inputs, weights, most, least, over, fall,
                    cap, cityBlock);
                break;
            }
            case "pattern": {
                int ahead = (int) number(kv, "ahead", 64, text);
                int longest = (int) number(kv, "longest", 40, text);
                int cap = (int) number(kv, "cap", 30_000, text);
                if (limit > 0) cap = Math.min(cap, Math.max(ahead + longest + 1, 8 * limit));
                made = new CrowdMember.Pattern(name, min, max, factor, ahead, longest,
                    (int) number(kv, "places", 10, text), cap);
                break;
            }
            default:
                throw new IllegalArgumentException("unknown kind " + parts[0] + ": " + text);
        }
        made.opening = opening;
        if (!kv.isEmpty()) throw new IllegalArgumentException("unknown key " + kv.keySet() + ": " + text);
        return made;
    }

    private static Map<String, String> pairs(String[] parts, String text) {
        Map<String, String> kv = new LinkedHashMap<>();
        for (int i = 2; i < parts.length; i++) {
            int eq = parts[i].indexOf('=');
            if (eq < 1) throw new IllegalArgumentException("key=value expected at " + parts[i] + ": " + text);
            if (kv.put(parts[i].substring(0, eq), parts[i].substring(eq + 1)) != null) {
                throw new IllegalArgumentException("key given twice at " + parts[i] + ": " + text);
            }
        }
        return kv;
    }

    private static double number(Map<String, String> kv, String key, double fallback, String text) {
        String v = kv.remove(key);
        return v == null ? fallback : parse(v, text);
    }

    private static boolean choice(Map<String, String> kv, String key, String no, String yes, boolean fallback, String text) {
        String v = kv.remove(key);
        if (v == null) return fallback;
        if (v.equals(yes)) return true;
        if (v.equals(no)) return false;
        throw new IllegalArgumentException(key + "=" + no + "|" + yes + ": " + text);
    }

    private static double parse(String value, String text) {
        try {
            double d = Double.parseDouble(value);
            if (Double.isNaN(d) || Double.isInfinite(d)) throw new NumberFormatException(value);
            return d;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("not a number, " + value + ": " + text);
        }
    }
}
