package hadur117.core.link;

import java.util.List;
import java.util.Objects;

/**
 * One member's report for one tick (LINK-4): its own state, what its radar saw fresh, the
 * deaths it knows of this round and the bullets it fired. A report states the tick it was
 * built on; the engine delivers it on the next. Positions are px, angles radians (0 = north,
 * clockwise), as everywhere in the core.
 */
public final class Report {

    /** Where a robot stood when one of us scanned it, and when. */
    public static final class Sighting {
        public final String name;
        public final long tick;
        public final double x;
        public final double y;
        public final double heading;
        public final double velocity;
        public final double energy;

        public Sighting(String name, long tick, double x, double y, double heading, double velocity,
                        double energy) {
            this.name = Objects.requireNonNull(name);
            this.tick = tick;
            this.x = x;
            this.y = y;
            this.heading = heading;
            this.velocity = velocity;
            this.energy = energy;
        }

        @Override
        public boolean equals(Object o) {
            if (!(o instanceof Sighting)) return false;
            Sighting s = (Sighting) o;
            return name.equals(s.name) && tick == s.tick && Double.compare(x, s.x) == 0
                && Double.compare(y, s.y) == 0 && Double.compare(heading, s.heading) == 0
                && Double.compare(velocity, s.velocity) == 0 && Double.compare(energy, s.energy) == 0;
        }

        @Override
        public int hashCode() {
            return Objects.hash(name, tick, x, y, heading, velocity, energy);
        }

        @Override
        public String toString() {
            return "Sighting[" + name + "@" + tick + " " + x + "," + y + "]";
        }
    }

    /** A bullet the member fired: from where, on which heading, at what power and when. */
    public static final class Shot {
        public final long tick;
        public final double x;
        public final double y;
        public final double heading;
        public final double power;

        public Shot(long tick, double x, double y, double heading, double power) {
            this.tick = tick;
            this.x = x;
            this.y = y;
            this.heading = heading;
            this.power = power;
        }

        @Override
        public boolean equals(Object o) {
            if (!(o instanceof Shot)) return false;
            Shot s = (Shot) o;
            return tick == s.tick && Double.compare(x, s.x) == 0 && Double.compare(y, s.y) == 0
                && Double.compare(heading, s.heading) == 0 && Double.compare(power, s.power) == 0;
        }

        @Override
        public int hashCode() {
            return Objects.hash(tick, x, y, heading, power);
        }

        @Override
        public String toString() {
            return "Shot[" + tick + " " + power + "]";
        }
    }

    /**
     * MMOVE-10 (T6): an enemy bullet that hit the member, as a sample of that enemy's gun: the
     * member's situation when it was fired (four features) and the guess factor it took.
     */
    public static final class Dodge {
        public final String shooter;
        public final double distance;
        public final double lateral;
        public final double advancing;
        public final double wallAhead;
        public final double gf;
        /** TMODE-27: how far off each aim expert was, in bot widths; empty when the member scored none. */
        private final double[] experts;

        public Dodge(String shooter, double distance, double lateral, double advancing, double wallAhead,
                     double gf) {
            this(shooter, distance, lateral, advancing, wallAhead, gf, new double[0]);
        }

        public Dodge(String shooter, double distance, double lateral, double advancing, double wallAhead,
                     double gf, double[] experts) {
            this.shooter = Objects.requireNonNull(shooter);
            this.distance = distance;
            this.lateral = lateral;
            this.advancing = advancing;
            this.wallAhead = wallAhead;
            this.gf = gf;
            this.experts = experts.clone();
        }

        /** TMODE-27: the aim experts' errors, a copy; empty when none were scored. */
        public double[] experts() {
            return experts.clone();
        }

        @Override
        public boolean equals(Object o) {
            if (!(o instanceof Dodge)) return false;
            Dodge d = (Dodge) o;
            return shooter.equals(d.shooter) && Double.compare(distance, d.distance) == 0
                && Double.compare(lateral, d.lateral) == 0 && Double.compare(advancing, d.advancing) == 0
                && Double.compare(wallAhead, d.wallAhead) == 0 && Double.compare(gf, d.gf) == 0
                && java.util.Arrays.equals(experts, d.experts);
        }

        @Override
        public int hashCode() {
            return 31 * Objects.hash(shooter, distance, lateral, advancing, wallAhead, gf) + java.util.Arrays.hashCode(experts);
        }

        @Override
        public String toString() {
            return "Dodge[" + shooter + " gf " + gf + "]";
        }
    }

    /**
     * TMODE-81: the shooter's own view of a shot it fired on the report's tick: the
     * target, the bearing to it and its lateral sign at the shot, and the shot's situation.
     */
    public static final class GfShot {
        public final String target;
        public final double bearing;
        public final double sign;
        private final float[] situation;

        public GfShot(String target, double bearing, double sign, float[] situation) {
            this.target = Objects.requireNonNull(target);
            this.bearing = bearing;
            this.sign = sign;
            this.situation = situation.clone();
        }

        public float[] situation() {
            return situation.clone();
        }

        @Override
        public boolean equals(Object o) {
            if (!(o instanceof GfShot)) return false;
            GfShot g = (GfShot) o;
            return target.equals(g.target) && Double.compare(bearing, g.bearing) == 0
                && Double.compare(sign, g.sign) == 0 && java.util.Arrays.equals(situation, g.situation);
        }

        @Override
        public int hashCode() {
            return Objects.hash(target, bearing, sign) * 31 + java.util.Arrays.hashCode(situation);
        }
    }

    /** The highest round a report can carry: the wire gives the round 16 bits. */
    public static final int MAX_ROUND = 0xFFFF;
    private List<GfShot> gfShots = List.of();

    /** TMODE-81: this report with {@code g} as its shooter's views of its shots. */
    public Report withGfShots(List<GfShot> g) {
        Report r = new Report(round, tick, x, y, heading, velocity, energy, sightings, deaths, shots, dodges, aim);
        r.gfShots = List.copyOf(g);
        return r;
    }

    public List<GfShot> gfShots() {
        return gfShots;
    }

    private final int round;
    private final long tick;
    private final double x;
    private final double y;
    private final double heading;
    private final double velocity;
    private final double energy;
    private final List<Sighting> sightings;
    private final List<String> deaths;
    private final List<Shot> shots;
    private final List<Dodge> dodges;
    /** TMODE-19: the member's gun heading and heat on that tick, or null when it does not state them. */
    private final Aim aim;

    /** TMODE-19: where a member's gun points and how hot it is, so its teammates keep off the line. */
    public static final class Aim {
        public final double gunHeading;
        public final double gunHeat;

        public Aim(double gunHeading, double gunHeat) {
            this.gunHeading = gunHeading;
            this.gunHeat = gunHeat;
        }

        @Override
        public boolean equals(Object o) {
            if (!(o instanceof Aim)) return false;
            Aim a = (Aim) o;
            return Double.compare(gunHeading, a.gunHeading) == 0 && Double.compare(gunHeat, a.gunHeat) == 0;
        }

        @Override
        public int hashCode() {
            return Objects.hash(gunHeading, gunHeat);
        }

        @Override
        public String toString() {
            return "Aim[" + gunHeading + " heat " + gunHeat + "]";
        }
    }

    /**
     * @param round the round, from 0 to 65535 (the wire's 16 bits)
     * @param tick the tick the report was built on
     * @param x the member's x
     * @param y the member's y
     * @param heading the member's body heading
     * @param velocity the member's velocity
     * @param energy the member's energy
     * @param sightings robots it scanned fresh
     * @param deaths every robot it knows died this round
     * @param shots the bullets it fired on that tick
     */
    public Report(int round, long tick, double x, double y, double heading, double velocity, double energy,
                  List<Sighting> sightings, List<String> deaths, List<Shot> shots) {
        this(round, tick, x, y, heading, velocity, energy, sightings, deaths, shots, List.of());
    }

    /** As above, with {@code dodges}: the enemy bullets that hit the member on that tick (MMOVE-10). */
    public Report(int round, long tick, double x, double y, double heading, double velocity, double energy,
                  List<Sighting> sightings, List<String> deaths, List<Shot> shots, List<Dodge> dodges) {
        this(round, tick, x, y, heading, velocity, energy, sightings, deaths, shots, dodges, null);
    }

    /** As above, with the member's {@code aim} (TMODE-19), or null for none. */
    public Report(int round, long tick, double x, double y, double heading, double velocity, double energy,
                  List<Sighting> sightings, List<String> deaths, List<Shot> shots, List<Dodge> dodges, Aim aim) {
        if (round < 0 || round > MAX_ROUND) throw new IllegalArgumentException("round " + round + " is not 0 to " + MAX_ROUND);
        this.round = round;
        this.tick = tick;
        this.x = x;
        this.y = y;
        this.heading = heading;
        this.velocity = velocity;
        this.energy = energy;
        this.sightings = List.copyOf(sightings);
        this.deaths = List.copyOf(deaths);
        this.shots = List.copyOf(shots);
        this.dodges = List.copyOf(dodges);
        this.aim = aim;
    }

    public int round() {
        return round;
    }

    public long tick() {
        return tick;
    }

    public double x() {
        return x;
    }

    public double y() {
        return y;
    }

    public double heading() {
        return heading;
    }

    public double velocity() {
        return velocity;
    }

    public double energy() {
        return energy;
    }

    public List<Sighting> sightings() {
        return sightings;
    }

    public List<String> deaths() {
        return deaths;
    }

    public List<Shot> shots() {
        return shots;
    }

    public List<Dodge> dodges() {
        return dodges;
    }

    /** TMODE-19: the member's aim, or null. */
    public Aim aim() {
        return aim;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Report)) return false;
        Report r = (Report) o;
        return round == r.round && tick == r.tick && Double.compare(x, r.x) == 0
            && Double.compare(y, r.y) == 0 && Double.compare(heading, r.heading) == 0
            && Double.compare(velocity, r.velocity) == 0 && Double.compare(energy, r.energy) == 0
            && sightings.equals(r.sightings) && deaths.equals(r.deaths) && shots.equals(r.shots)
            && dodges.equals(r.dodges) && Objects.equals(aim, r.aim) && gfShots.equals(r.gfShots);
    }

    @Override
    public int hashCode() {
        return Objects.hash(round, tick, x, y, heading, velocity, energy, sightings, deaths, shots, dodges, aim);
    }

    @Override
    public String toString() {
        return "Report[round=" + round + ", tick=" + tick + ", sightings=" + sightings.size()
            + ", deaths=" + deaths + ", shots=" + shots.size() + "]";
    }
}
