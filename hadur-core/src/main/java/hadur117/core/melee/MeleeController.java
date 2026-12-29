package hadur117.core.melee;

import hadur117.core.world.EnemyTracker;
import hadur117.core.world.EnemyInfo;
import hadur117.core.world.EnemyShot;
import hadur117.core.world.Roster;
import hadur117.core.model.RobotState;
import hadur117.core.model.RobotStateLog;
import hadur117.core.physics.Angles;
import hadur117.core.physics.BattleField;
import hadur117.core.physics.DiaUtils;
import hadur117.core.physics.Rules;
import java.awt.geom.Point2D;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * Runs Hadur's melee subsystems for one tick and returns what the robot should do.
 * {@link hadur117.core.HadurCore} hands it every event and, while two or more opponents are
 * alive, asks it for the tick's orders. What it learns about each opponent
 * ({@link OpponentStatsBook}) lasts the whole battle; everything else is per round.
 */
public class MeleeController {

    /** Scans older than this are too stale to fire on. */
    static final long MAX_FIRE_AGE = 5;

    /** What Hadur knows about itself this tick. */
    public static final class Situation {
        public final Point2D.Double me;
        public final double gunHeading, radarHeading, energy;
        public final long time;
        public final int others;
        /** Hadur's body heading and velocity, for the aims opponents may take at it. */
        public final double heading, velocity;
        /** The gun's heat, for the targeting waves' cycles (MGUN-4). */
        public final double gunHeat;
        /** T1: the living teammates whose position is fresh; empty off a team (MMOVE-6). */
        public final List<Roster.Mate> teammates;

        public Situation(Point2D.Double me, double gunHeading, double radarHeading,
                         double energy, long time, int others) {
            this(me, gunHeading, radarHeading, energy, time, others, 0, 0);
        }

        public Situation(Point2D.Double me, double gunHeading, double radarHeading,
                         double energy, long time, int others, double heading, double velocity) {
            this(me, gunHeading, radarHeading, energy, time, others, heading, velocity, 0);
        }

        public Situation(Point2D.Double me, double gunHeading, double radarHeading,
                         double energy, long time, int others, double heading, double velocity,
                         double gunHeat) {
            this(me, gunHeading, radarHeading, energy, time, others, heading, velocity, gunHeat, List.of());
        }

        public Situation(Point2D.Double me, double gunHeading, double radarHeading,
                         double energy, long time, int others, double heading, double velocity,
                         double gunHeat, List<Roster.Mate> teammates) {
            this.teammates = teammates;
            this.me = me;
            this.gunHeading = gunHeading;
            this.radarHeading = radarHeading;
            this.energy = energy;
            this.time = time;
            this.others = others;
            this.heading = heading;
            this.velocity = velocity;
            this.gunHeat = gunHeat;
        }
    }

    /** A weak target the radar rescans often and the gun finishes (MGUN-2's threshold). */
    static final double FINISHER_ENERGY = MeleeEnergyPolicy.FINISHER_ENERGY;

    /** What Hadur should do this tick. */
    public static final class Command {
        public double radarTurn;
        public double gunTurn;
        public double firePower;
        public Point2D.Double destination;
        public String target;
        public MeleeStrategy.Posture posture;
        /** Whether the aim came from learned movement rather than circular or linear prediction. */
        public boolean learnedAim;
        /** TMODE-45: a chaser is inside close quarters: the drive keeps full speed through a turn. */
        public boolean quarters;
        /** TMODE-82: the drive's speed limit this tick, or 0 for none. */
        public double speedCap;
    }

    public final EnemyTracker tracker;
    private final OpponentStatsBook book = new OpponentStatsBook();
    private final MeleeRadar radar = new MeleeRadar();
    private final MinimumRiskMovement mover;
    private final FieldGun gun;
    private final MeleeWaves waves = new MeleeWaves();
    /** This round's observations for each opponent's melee profile block (MMEM-1). */
    private final MeleeProfileFolder profiles = new MeleeProfileFolder();
    /** The opponent the gun aimed at last tick, for the radar's finisher rescans. */
    private String lastTarget;
    private final MeleeStrategy strategy = new MeleeStrategy();
    /** Where Hadur has been this round, to tell head-on shooters from leading ones. */
    private final RobotStateLog myPath = new RobotStateLog();
    private long ghostsDropped;
    /** T6: the team's log of each enemy's gun (MMOVE-9, MMOVE-10); untouched off a team. */
    private final TeamDanger danger;
    /** Whether the last tick had a living teammate. */
    private boolean onTeam;
    /** MGUN-31: Hadur's place and whether it has a living teammate, as of this tick's scans. */
    private Point2D.Double scanMe;
    private boolean scanOnTeam;
    /** T7: the team's modes against this team (TMODE-1) as of the last tick; none off a team. */
    private Set<TeamModes.Mode> modes = TeamModes.NONE;
    /**
     * TMODE-81: the pooled guess-factor gun and whether it plays this tick; the view of the
     * shot the last command would fire, and the view of the shot that did fire, for the report.
     */
    private final TeamGfGun teamGf = new TeamGfGun();
    private boolean poolGf;
    private ShotView gfCommand;
    private ShotView gfPending;

    /** TMODE-81: one shot as its shooter saw it: target, bearing and lateral sign at the shot, and its situation. */
    public static final class ShotView {
        public final String target;
        public final double bearing;
        public final double sign;
        private final float[] situation;

        public ShotView(String target, double bearing, double sign, float[] situation) {
            this.target = target;
            this.bearing = bearing;
            this.sign = sign;
            this.situation = situation.clone();
        }

        public float[] situation() {
            return situation.clone();
        }
    }
    /** TMODE-33: the team brain's battle-long state; read only while CONCORD plays. */
    private final TeamConcord concord = new TeamConcord();
    private final BattleField field;
    /**
     * MMOVE-19 (arm mcross), inspired by ScalarR: with the surfer on, off a team, an opponent's
     * energy loss to someone other than Hadur that one other opponent's shot explains (its damage,
     * its wave at the victim between the victim's last two scans) teaches that shooter's aim, as a
     * hit on Hadur does (MMOVE-15). Off.
     */
    public static final boolean MELEE_CROSS = true;
    /** MMOVE-19: how far, energy, a loss may be from a shot's damage (losses are kept to 0.01). */
    static final double CROSS_SLACK = 0.02;
    private boolean cross = MELEE_CROSS;
    /** MMOVE-19: each opponent's scanned path this round; empty with the switch off. */
    private final Map<String, RobotStateLog> paths = new HashMap<>();

    public MeleeController(BattleField field) {
        this(field, new EnemyTracker(field));
    }

    /**
     * A melee brain reading {@code world}, the core's one model of the field (A3, WORLD-1).
     * The core feeds the World before it offers the melee an event, so the {@code scanned},
     * {@code bulletHit}, {@code hitByBullet} and {@code died} handlers below leave it alone;
     * the {@code on...} handlers feed it themselves, for a melee brain on its own.
     */
    public MeleeController(BattleField field, EnemyTracker world) {
        this.tracker = world;
        this.field = field;
        this.mover = new MinimumRiskMovement(field);
        this.gun = new FieldGun(field);
        this.danger = new TeamDanger(field);
    }

    public void newRound() {
        scanMe = null;
        scanOnTeam = false;
        tracker.newRound();
        radar.newRound();
        mover.newRound();
        gun.newRound();
        teamGf.newRound();
        gfCommand = null;
        gfPending = null;
        waves.newRound();
        lastTarget = null;
        myPath.clear();
        paths.clear();
    }

    public OpponentStatsBook book() { return book; }

    /**
     * This round's observations for the melee profile blocks (MMEM-1). Unlike the rest of
     * the per-round state it is not cleared by {@link #newRound}, which the core also calls
     * to recover from a fault mid-round; the core clears it when a round starts.
     */
    public MeleeProfileFolder profiles() { return profiles; }

    /** An opponent was scanned at {@code location}, {@code distance} from Hadur. */
    public EnemyInfo onScan(String name, Point2D.Double location, double distance,
                            double energy, double heading, double velocity, long time) {
        EnemyInfo info = tracker.onScan(name, location, energy, heading, velocity, time, distance);
        scanned(info, tracker.lastScanShot(), distance, velocity, time);
        return info;
    }

    /**
     * The World has taken a scan ({@code info}, and the shot it inferred, or null); the
     * melee's own books take it now.
     */
    public void scanned(EnemyInfo info, EnemyShot shot, double distance, double velocity, long time) {
        String name = info.name;
        profiles.scanned(name, distance);
        if (shot != null) profiles.shotInferred(name, shot.power);
        book.get(name).recordScan(distance, velocity, info.turnRate());
        gun.onScan(info, distance, time, (EnemyHistory.CROWD_AIM || EnemyHistory.SEQ_AIM) && !scanOnTeam ? crowdAround(info) : null);
        waves.onScan(info, time);
        if (cross && !onTeam && mover.surfing()) crossHit(info, time);
    }

    /**
     * MGUN-31: Hadur's place and whether it has a living teammate this tick, set before the
     * tick's scans reach {@link #scanned}, so the crowd around each scan is this tick's.
     */
    public void scanContext(Point2D.Double me, boolean onTeamNow) {
        this.scanMe = me;
        this.scanOnTeam = onTeamNow;
    }

    /** MGUN-31: every other robot's last known place around {@code info}, Hadur's included. */
    List<Point2D.Double> crowdAround(EnemyInfo info) {
        List<Point2D.Double> out = new ArrayList<>();
        for (EnemyInfo o : tracker.alive()) {
            if (o != info) out.add(o.location);
        }
        if (scanMe != null) out.add(scanMe);
        return out;
    }

    /** MMOVE-19: sets the switch, for tests. */
    void cross(boolean on) {
        this.cross = on;
    }

    /**
     * MMOVE-19: logs {@code victim}'s scan and, when it shows a loss to someone other than Hadur,
     * learns the aim of the one other opponent's shot that explains it: the shot whose damage the
     * loss matches and whose wave reached the victim between its last two scans; with two or more
     * such shots it learns nothing. The aim is the heading from the shot's source to where the victim
     * was as the wave reached it. Only losses over 3 energy are seen: a smaller one cannot be told
     * from the victim's own shot.
     */
    void crossHit(EnemyInfo victim, long now) {
        RobotStateLog path = paths.computeIfAbsent(victim.name, k -> new RobotStateLog());
        path.addState(RobotState.newBuilder().setLocation(victim.location).setHeading(victim.heading)
            .setVelocity(victim.velocity).setTime(now).build());
        double loss = victim.externalLossAt(now);
        if (loss <= 0) return;
        long since = victim.previousScanTime() < 0 ? 1 : Math.max(1, now - victim.previousScanTime());
        EnemyShot best = null;
        for (EnemyShot shot : tracker.shots(now)) {
            if (shot.shooter.equals(victim.name)) continue;
            if (Math.abs(Rules.getBulletDamage(shot.power) - loss) > CROSS_SLACK) continue;
            double d = shot.source.distance(victim.location);
            double slack = LEARN_SLACK + shot.window * shot.speed();
            double far = shot.travelled(now), near = far - (since - 1) * shot.speed();
            if (d > far + slack || d < near - slack) continue;
            // Two shots that could both explain the loss teach nothing: either may be wrong.
            if (best != null) return;
            best = shot;
        }
        if (best == null) return;
        RobotState at = path.getState(best.fireTime);
        if (at == null) return;
        // Where the victim was as the wave reached it, between its last two scans.
        long arrival = Math.max(now - since, Math.min(now,
            best.fireTime + Math.round(best.source.distance(victim.location) / best.speed())));
        RobotState hit = path.getState(arrival);
        Point2D.Double struck = hit == null ? victim.location : hit.location;
        danger.add(danger.sample(best, at, DiaUtils.absoluteBearing(best.source, struck)));
    }

    /**
     * MGUN-8: a teammate saw {@code name} at {@code time}; only the field gun's history of its
     * movement takes it. The World already has it, and the profiles, the danger book and the
     * targeting waves keep to Hadur's own radar.
     */
    public void mateSighting(String name, long time, double x, double y, double heading, double velocity,
                             double distance, double turnRate) {
        gun.onSighting(name, time, x, y, heading, velocity, distance, turnRate);
    }

    /** One of Hadur's bullets of {@code power} hit {@code name}. */
    public void onBulletHit(String name, double power) {
        tracker.onBulletHit(name, Rules.getBulletDamage(power));
        bulletHit(name, power);
    }

    /** The World has booked Hadur's hit on {@code name}; the melee's own books take it. */
    public void bulletHit(String name, double power) {
        book.get(name).recordDamageDealt(Rules.getBulletDamage(power));
        gun.hitOn(name);
    }

    /**
     * {@code name}'s bullet of {@code power}, travelling at {@code heading}, hit Hadur at
     * {@code me}. Logs the damage, and whether the shooter aimed head-on or led the shot.
     */
    public void onHitByBullet(String name, double power, double heading,
                              Point2D.Double me, long now) {
        EnemyInfo shooter = tracker.get(name);
        if (shooter != null) shooter.recordHitOnHadur(now);
        hitByBullet(name, power, heading, me, now);
    }

    /**
     * MMOVE-26: a hit on Hadur off a team, as the melee surfer saw the shot that made it:
     * {@code seen} when a shot the World inferred matches it (MMOVE-10's test), then the k
     * living opponents that were nearer its shooter than Hadur when it was fired and the
     * crowd weight 1/(1+k)^2 the surfer gave it (MMOVE-15). Read once by the seam.
     */
    public static final class Hit {
        public final String shooter;
        /** The bullet's damage, no more than Hadur's energy at the last tick; the distance from the shot's source. */
        public final double damage, distance;
        public final boolean seen;
        public final int nearer;
        public final double weight;
        /** Living opponents when the hit landed. */
        public final int alive;

        Hit(String shooter, double damage, double distance, boolean seen, int nearer, double weight, int alive) {
            this.shooter = shooter;
            this.damage = damage;
            this.distance = distance;
            this.seen = seen;
            this.nearer = nearer;
            this.weight = weight;
            this.alive = alive;
        }

        /** The record's fields after {@code MH,round,tick,shooter}: damage, distance, seen, nearer, weight, alive. */
        public String fields() {
            return fmt(damage) + "," + (Double.isNaN(distance) ? "-" : String.valueOf(Math.round(distance))) + ","
                + (seen ? 1 : 0) + "," + nearer + "," + fmt(weight) + "," + alive;
        }

        private static String fmt(double v) {
            return String.format(java.util.Locale.ROOT, "%.3f", v);
        }
    }

    /** MMOVE-26: the last hit on Hadur, or null; cleared as it is read. */
    private Hit lastHit;
    /** MMOVE-26: Hadur's energy at the last tick, the most a hit can take. */
    private double lastEnergy = 100;

    /** MMOVE-26: the last hit on Hadur off a team, once; null when none since the last call. */
    public Hit takeHit() {
        Hit h = lastHit;
        lastHit = null;
        return h;
    }

    /** The World has booked {@code name}'s hit on Hadur; the melee's own books take it. */
    public void hitByBullet(String name, double power, double heading,
                            Point2D.Double me, long now) {
        OpponentStats stats = book.get(name);
        double damage = Rules.getBulletDamage(power);
        EnemyInfo shooter = tracker.get(name);
        if (!onTeam) {
            // MMOVE-26: what the surfer saw of the shot that hit, for the MH record. The shot is
            // matched first: a dead shooter's bullet still flies, and its shot is still tracked.
            EnemyShot shot = match(name, power, me, now);
            MinimumRiskMovement.Weighed w = mover.weighed(shot);
            int nearer = w != null ? w.nearer : -1;
            double weight = w != null ? w.weight : 0;
            if (w == null && shot != null) {
                // Inferred but never processed by the surfer: as it would have weighed it, now.
                RobotState at = myPath.getState(shot.fireTime);
                Point2D.Double target = at != null ? at.location : me;
                nearer = MinimumRiskMovement.nearer(shot, target, tracker.alive());
                weight = MinimumRiskMovement.crowdWeight(shot, target, tracker.alive());
            }
            double distance = shot != null ? shot.source.distance(me)
                : shooter != null ? shooter.location.distance(me) : Double.NaN;
            // A killing bullet takes no more than the energy Hadur had.
            lastHit = new Hit(name, Math.min(damage, lastEnergy), distance, shot != null, nearer, weight,
                tracker.alive().size());
        }
        if (shooter == null) {
            stats.recordDamageReceived(damage, Double.NaN, 0);
            profiles.hitOnHadur(name, null);
            return;
        }
        double distance = shooter.location.distance(me);
        long flight = Math.round(distance / Rules.getBulletSpeed(power));
        RobotState atFire = myPath.getState(now - flight);
        if (atFire == null) {
            stats.recordDamageReceived(damage, Double.NaN, 0);
            profiles.hitOnHadur(name, null);
            return;
        }
        double headOn = DiaUtils.absoluteBearing(shooter.location, atFire.location);
        double botWidth = DiaUtils.botWidthAimAngle(distance);
        stats.recordDamageReceived(damage, heading - headOn, botWidth);
        if (onTeam && modes.contains(TeamModes.Mode.DODGE)) {
            learn(name, power, heading, me, now);
        } else if (!onTeam && mover.surfing()) {
            // MMOVE-15: the melee surfer learns each shooter's aim from the hits on Hadur.
            learn(name, power, heading, me, now, false);
        }
        // The same test OpponentStats uses: within Hadur's width of head-on, else led.
        profiles.hitOnHadur(name, Math.abs(Angles.normalRelativeAngle(heading - headOn)) <= botWidth
            ? MeleeProfile.AimClass.HEAD_ON : MeleeProfile.AimClass.LINEAR);
    }

    /**
     * MMOVE-10: the shot of {@code name} that this hit ended, found among the shots the World
     * inferred: the same power, its bullet's flight from its source to {@code me} matching the
     * ticks since it was fired. Its sample is logged and kept for the report. A hit no shot
     * explains teaches nothing.
     */
    void learn(String name, double power, double heading, Point2D.Double me, long now) {
        learn(name, power, heading, me, now, true);
    }

    /** As above; off a team ({@code report} false) the sample is logged, not kept for a report. */
    void learn(String name, double power, double heading, Point2D.Double me, long now, boolean report) {
        EnemyShot best = match(name, power, me, now);
        if (best == null) return;
        RobotState at = myPath.getState(best.fireTime);
        if (at == null) return;
        TeamDanger.Sample sample = danger.sample(best, at, heading);
        if (report && modes.contains(TeamModes.Mode.DODGE)) {
            // TMODE-27: score every aim expert on this hit, the learned one before it learns it.
            double[] predicted = AimExperts.headings(best, at, myPath, field);
            predicted[AimExperts.Expert.LEARNED.ordinal()] = AimExperts.strongest(danger.aims(best, at));
            double[] errors = AimExperts.errors(best, at, predicted, heading);
            mover.dodge().experts().observe(name, errors);
            sample = sample.withExperts(errors);
        }
        if (report) danger.own(sample);
        else danger.add(sample);
    }

    /**
     * MMOVE-10: the shot of {@code name} among those the World inferred that a hit on Hadur at
     * {@code me} on {@code now} ends: the same power, its bullet's flight from its source
     * matching the ticks since it was fired, the closest such; null when none explains it.
     */
    EnemyShot match(String name, double power, Point2D.Double me, long now) {
        EnemyShot best = null;
        double bestErr = Double.POSITIVE_INFINITY;
        for (EnemyShot shot : tracker.shots(now)) {
            if (!shot.shooter.equals(name) || Math.abs(shot.power - power) > 0.01) continue;
            double err = Math.abs(shot.source.distance(me) - shot.travelled(now));
            if (err > LEARN_SLACK + shot.window * shot.speed()) continue;
            if (err < bestErr) {
                bestErr = err;
                best = shot;
            }
        }
        return best;
    }

    /** MMOVE-10: how far, px, a hit may be from where its shot's bullet should be: a robot's reach and a tick's flight. */
    static final double LEARN_SLACK = 40;

    /** MMOVE-10: a teammate's sample, from its report. */
    public void mateSample(TeamDanger.Sample s) {
        danger.add(s);
        // TMODE-27: a teammate's hit scores the aim experts here too.
        if (s.experts.length == AimExperts.COUNT) mover.dodge().experts().observe(s.shooter, s.experts);
    }

    /** TMODE-81: this tick's shot as Hadur saw it, for the team report; empty unless the pooled gun plays and fires. */
    public List<ShotView> takeGfShots() {
        ShotView g = gfPending;
        gfPending = null;
        return g == null ? List.of() : List.of(g);
    }

    /** TMODE-81: a teammate's shot as the teammate saw it, for the pooled guess-factor gun. */
    public void mateGf(Point2D.Double at, long tick, double power, String target, double bearing, double sign,
                       float[] situation) {
        teamGf.firedView(target, at, tick, power, bearing, sign, situation);
    }

    /** TMODE-9: a teammate's bullet, from its report. */
    public void mateShot(String mate, Point2D.Double at, long tick, double heading, double power) {
        mover.mateShot(mate, at, tick, heading, power);
    }

    /** MMOVE-10: Hadur's own samples since the last report, for the next one. */
    public List<TeamDanger.Sample> takeSamples() {
        return danger.takeOutgoing();
    }

    public TeamDanger danger() { return danger; }

    public void onRobotDeath(String name) {
        onRobotDeath(name, false);
    }

    /** A robot died; a {@code sentry} takes no place in the melee's standings (GATE-5). */
    public void onRobotDeath(String name, boolean sentry) {
        tracker.onRobotDeath(name);
        died(name, sentry);
    }

    /** The World has marked {@code name} dead; the melee's own books take it. */
    public void died(String name, boolean sentry) {
        profiles.died(name, sentry);
        waves.onRobotDeath(name);
        if (name.equals(lastTarget)) lastTarget = null;
    }

    public MinimumRiskMovement mover() { return mover; }

    /** TMODE-75: the team dodge's profile records since the last call (empty unless {@link TeamModes#LOG_PROFILES}). */
    public java.util.List<String> drainProfileProbe() {
        java.util.List<String> out = new java.util.ArrayList<>(mover.dodge().drainProbe());
        out.addAll(mover.drainDecisions());
        return out;
    }

    /** Opponents dropped as dead without a death event, this battle (MSENSE-1). */
    public long ghostsDropped() { return ghostsDropped; }

    /** Where Hadur has been this round, tick by tick. */
    public RobotStateLog myPath() { return myPath; }
    public FieldGun gun() { return gun; }
    public MeleeWaves waves() { return waves; }

    public MeleeStrategy strategy() { return strategy; }

    /** MMOVE-8: this member's place in its team's roster (negative off a team). */
    public void team(int index) {
        mover.team(index);
    }

    /** MMOVE-8 with this member's own name (TMODE-13 orders the team by name). */
    public void team(int index, String name) {
        mover.team(index, name);
    }

    public Command tick(Situation s) {
        lastEnergy = s.energy;
        myPath.addState(RobotState.newBuilder().setLocation(s.me).setHeading(s.heading)
            .setVelocity(s.velocity).setTime(s.time).build());
        Command c = new Command();
        ghostsDropped += tracker.pruneGhosts(s.others, s.time, s.me);
        EnemyInfo last = tracker.get(lastTarget);
        String finisher = last != null && last.energy <= FINISHER_ENERGY ? last.name : null;
        List<EnemyInfo> alive = tracker.alive();
        onTeam = !s.teammates.isEmpty();
        // T7 (TMODE-1): the modes against this team; off a team, none.
        modes = onTeam ? TeamModes.against(alive) : TeamModes.NONE;
        MeleeStrategy.Plan plan = strategy.evaluate(tracker, s.me, s.energy, s.others, s.time);
        c.posture = plan.posture;
        if (onTeam) {
            // TMODE-27: the dodge reads one learned-aim log per enemy class.
            boolean dodging = modes.contains(TeamModes.Mode.DODGE);
            danger.pool(dodging);
            // T6 (MMOVE-9, MMOVE-10): where each teammate stands, for whom a shot was aimed at.
            List<Point2D.Double> mates = new ArrayList<>(s.teammates.size());
            for (Roster.Mate m : s.teammates) mates.add(m.at(s.time));
            if (modes.contains(TeamModes.Mode.CONCORD)) {
                // TMODE-33: the team brain's gang watch and modes.
                concord.watch(s.me, mates, alive, s.time);
                modes = concord.modes(modes);
            }
            c.radarTurn = radar.radarTurn(s.me, s.radarHeading, tracker, s.others, finisher, s.time);
            if (dodging) {
                // TMODE-27: each shot profiled once; the virtual bullets stand down.
                mover.dodge().update(tracker.shots(s.time), myPath, s.me, s.time, mates, danger,
                    TeamModes.owns(modes), TeamModes.onlyAim(modes));
                mover.clearBullets();
            } else {
                // TMODE-20..22: shot ownership and the one aim, for a team whose code is read.
                mover.updateBullets(tracker.shots(s.time), myPath, s.me, s.time, mates,
                    TeamModes.owns(modes), TeamModes.onlyAim(modes));
            }
        } else {
            // MRADAR-4, banked for melee off a team only.
            c.radarTurn = radar.radarTurn(s.me, s.radarHeading, tracker, s.others, finisher, s.time,
                MeleeRadar.SWEEP_ALL || MeleeRadar.SWEEP_OFF_TEAM);
            mover.updateMeleeBullets(tracker.shots(s.time), myPath, s.me, s.time, alive, danger);
        }
        if (!onTeam && mover.damageMemory()) {
            // MMOVE-22: the battle's book of who has hit Hadur, and from how far, weighs the enemy terms.
            mover.damageWeights(MinimumRiskMovement.damageWeights(alive,
                n -> book.get(n).damageReceivedFrom(), n -> book.get(n).averageDistance()));
        }
        mover.motion(s.heading, s.velocity);
        c.destination = alive.isEmpty() ? null
            : mover.chooseDestination(s.me, s.energy, s.others, alive, s.time, plan, s.teammates, modes);
        c.quarters = c.destination != null && mover.quartered();
        c.speedCap = Math.max(TeamModes.speedCap(modes, s.time), mover.chosenCap());
        gun.onTeam(!s.teammates.isEmpty());
        gun.openFloor(TeamModes.openingFloor(modes, s.time));
        gun.concord(TeamConcord.GUN && modes.contains(TeamModes.Mode.CONCORD));
        waves.tick(s.me, s.time, s.gunHeat, alive, gun, s.energy, s.others);

        // MGUN-1: the peak of every opponent's firing solutions.
        FieldGun.Aim aim = gun.aim(s.me, s.energy, s.others, alive, s.time);
        lastTarget = aim == null ? null : aim.target;
        poolGf = onTeam && modes.contains(TeamModes.Mode.POOLGF);
        gfCommand = null;
        if (poolGf) teamGf.tick(s.time, alive);
        if (aim == null) return c;
        EnemyInfo target = tracker.get(aim.target);
        c.target = aim.target;
        c.learnedAim = aim.learned;
        c.gunTurn = Angles.normalRelativeAngle(aim.angle - s.gunHeading);
        EnemyHistory targetHistory = poolGf ? gun.history(aim.target) : null;
        double[] targetAttributes = targetHistory == null ? null : targetHistory.current();
        if (poolGf) {
            // TMODE-81: the pooled guess-factor aim at the field gun's target and power, once it has learned enough.
            double gfAim = teamGf.aim(s.me, target, Math.min(aim.power, MeleeEnergyPolicy.killPower(target.energy)),
                targetAttributes, alive);
            if (!Double.isNaN(gfAim)) c.gunTurn = Angles.normalRelativeAngle(gfAim - s.gunHeading);
        }

        // MGUN-5: the energy table's power stands whatever the posture; the posture shapes
        // where Hadur goes, never whether or how hard it fires.
        double power = Math.min(aim.power, MeleeEnergyPolicy.killPower(target.energy));
        boolean hold = target.age(s.time) > MAX_FIRE_AGE
            || s.energy < MeleeEnergyPolicy.MIN_OWN_ENERGY
            || s.energy <= power + 0.1;
        c.firePower = hold ? 0 : power;
        if (poolGf && !hold) {
            float[] situation = TeamGfGun.situation(s.me, target, power, targetAttributes, alive);
            if (situation != null) {
                gfCommand = new ShotView(target.name,
                    DiaUtils.absoluteBearing(s.me, target.location), TeamGfGun.sign(s.me, target), situation);
            }
        }
        return c;
    }

    /** MGUN-32 on or off for this brain's gun (tests of MGUN-1's weights off a team). */
    void damageTargets(boolean on) {
        gun.damageTargets(on);
    }

    /** A shot left from {@code at} on {@code time} along {@code gunHeading}, at the last target. */
    public void shotFired(Point2D.Double at, long time, double gunHeading, double power) {
        shotFired(at, time, gunHeading, power, lastTarget);
    }

    /** As above, the shot aimed at {@code target} by the command that fired it (or null). */
    public void shotFired(Point2D.Double at, long time, double gunHeading, double power, String target) {
        // TMODE-33: counted for the team brain's power, whatever plays.
        gun.shotAt(target);
        // TMODE-81: the shot that left is the last command's, so its view goes in the report.
        if (poolGf) gfPending = gfCommand != null && gfCommand.target.equals(target) ? gfCommand : null;
        if (poolGf && target != null) {
            EnemyInfo t = tracker.get(target);
            EnemyHistory h = gun.history(target);
            if (t != null) teamGf.fired(at, time, power, t, h == null ? null : h.current(), tracker.alive());
        }
    }
}
