package hadur117.core.melee;

import hadur117.core.model.RobotState;
import hadur117.core.model.RobotStateLog;
import hadur117.core.physics.Angles;
import hadur117.core.physics.BattleField;
import hadur117.core.physics.DiaUtils;
import hadur117.core.world.EnemyShot;
import java.awt.geom.Point2D;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

/**
 * TMODE-27, Ogi's dodge as one piece: the team movement that replaces the virtual bullets of
 * MMOVE-3 and every switch laid on them (SOFT, LEARN, POOL, WAVES) while it plays.
 *
 * <ol>
 * <li><b>Who it was for.</b> A detected shot counts for Hadur by 1/(1+k)^2 for the k
 *     teammates nearer its source (TMODE-2), or by MMOVE-9's nearest rule where the table
 *     says the team shoots its closest enemy (TMODE-20).</li>
 * <li><b>Where it went.</b> When a shot is first seen it is turned once into a profile: each
 *     of {@link AimExperts}' simple aims at Hadur's state when it was fired, and the team's
 *     learned aims pooled by class, each carrying its expert's weight against that enemy
 *     class. Profiles are made once a shot, never per candidate, which is what kept the
 *     learned aims (LEARN with WAVES) from costing skipped turns.</li>
 * <li><b>Where to go.</b> The base risk ranks the candidates without any bullet in it
 *     the {@link #RERANK} safest and the held destination are each
 *     driven to for 30 ticks through every profile and, for 15, through the teammates' bullets
 *     (TMODE-25), and the score is Ogi's {@code risk/median + 3 x damage/median}.</li>
 * </ol>
 *
 * <p>Team-only, like every mode: the controller reaches it only with a living teammate.</p>
 */
final class TeamDodge {

    /**
     * TMODE-29, on since TMODE-30 (ablation tmnoof turns it off): our own fire as PATH weighs it. The base ranking keeps
     * MATEFIRE's teammate-bullet risk, and the teammates' bullets crossed on each drive add to
     * the risk at {@link TeamRisk#PATH_K} rather than to the median-scaled damage.
     */
    static final boolean OWN_FIRE = true;
    /** Candidates driven through the waves: more than WAVES' 8, since the base ranking no longer sees bullets. */
    static final int RERANK = 12;
    /**
     * TMODE-52: candidates driven through the waves while one lands within {@link #CLOSE_TICKS}. Against the
     * gap teams our members took 23% of the shots that land inside 30 ticks where OgiTeam took 16%, at the same
     * speed and range (level beyond 50 ticks); the {@link #RERANK} lowest-risk candidates seldom hold the escape.
     */
    static final int CLOSE_RERANK = 40;
    /** TMODE-52: ticks to arrival under which a wave counts as close. */
    static final int CLOSE_TICKS = 35;
    /** Past this, px, beyond Hadur a wave is gone. */
    static final double GONE = 100;

    private final BattleField field;
    private final AimExperts experts = new AimExperts();
    /**
     * Each shot's profile, made the tick it was first seen; null for a shot meant for others.
     * In the order first seen (EnemyShot keeps identity equality), so the waves are summed in
     * the same order every run (CORE-2).
     */
    private final Map<EnemyShot, MinimumRiskMovement.Wave> profiles = new LinkedHashMap<>();

    /** TMODE-73: per shooter class, where our members stood (guess-factor bins) when its waves reached them, across the battle. */
    private final Map<String, double[]> visits = new java.util.HashMap<>();
    /** TMODE-73: per profiled shot, the wave's centre bearing, our lateral direction at fire, the most we could escape, and whether it is counted. */
    private final Map<EnemyShot, double[]> flatInfo = new IdentityHashMap<>();
    static final int FLAT_BINS = 15;

    private static String flatKey(String shooter) {
        return shooter == null ? "" : shooter.replaceAll("\\s*\\(\\d+\\)$", "");
    }

    TeamDodge(BattleField field) {
        this.field = field;
    }

    AimExperts experts() {
        return experts;
    }

    void newRound() {
        profiles.clear();
        flatInfo.clear();
    }

    /**
     * Profiles the shots not seen before and drops those gone past Hadur: {@code mates} where
     * the teammates stand, {@code own} for the nearest rule, {@code only} the one aim a team
     * whose code is read takes (or null).
     */
    void update(List<EnemyShot> shots, RobotStateLog path, Point2D.Double me, long now,
                List<Point2D.Double> mates, TeamDanger danger, boolean own, VirtualBullet.Aim only) {
        update(shots, me, now, s -> profile(s, path, me, mates, danger, own, only));
    }

    private void update(List<EnemyShot> shots, Point2D.Double me, long now,
                        Function<EnemyShot, MinimumRiskMovement.Wave> maker) {
        IdentityHashMap<EnemyShot, Boolean> live = new IdentityHashMap<>();
        for (EnemyShot s : shots) {
            live.put(s, Boolean.TRUE);
            if (profiles.containsKey(s)) continue;
            profiles.put(s, maker.apply(s));
        }
        if (TeamModes.FLATTEN_SHARE > 0) recordCrossings(me, now);
        for (Iterator<Map.Entry<EnemyShot, MinimumRiskMovement.Wave>> it = profiles.entrySet().iterator(); it.hasNext(); ) {
            Map.Entry<EnemyShot, MinimumRiskMovement.Wave> e = it.next();
            EnemyShot s = e.getKey();
            if (!live.containsKey(s)
                    || Math.max(0, now - (s.fireTime + s.window)) * s.speed() > s.source.distance(me) + GONE) {
                it.remove();
                flatInfo.remove(s);
            }
        }
    }

    /** TMODE-73: counts each profiled shot once, on the tick its front reaches {@code me}, into its shooter class's bins. */
    private void recordCrossings(Point2D.Double me, long now) {
        for (Map.Entry<EnemyShot, double[]> e : flatInfo.entrySet()) {
            double[] f = e.getValue();
            if (f[3] != 0) continue;
            EnemyShot s = e.getKey();
            if (s.speed() * (now - s.fireTime) < s.source.distance(me)) continue;
            f[3] = 1;
            double off = Angles.normalRelativeAngle(DiaUtils.absoluteBearing(s.source, me) - f[0]);
            double gf = Math.max(-1, Math.min(1, off * f[1] / f[2]));
            int bin = (int) Math.round((gf + 1) / 2 * (FLAT_BINS - 1));
            visits.computeIfAbsent(flatKey(s.shooter), k -> new double[FLAT_BINS])[bin] += 1;
        }
    }

    /** TMODE-73: {@code wave} with the bins our members were found in, as headings, at {@link TeamModes#FLATTEN_SHARE} of its mass. */
    private MinimumRiskMovement.Wave withFlat(MinimumRiskMovement.Wave wave, EnemyShot s, double hot, double dir, double esc) {
        double[] bins = visits.get(flatKey(s.shooter));
        if (bins == null) return wave;
        double total = 0;
        int used = 0;
        for (double b : bins) {
            total += b;
            if (b > 0) used++;
        }
        if (total < 3 || used == 0) return wave;
        int n = wave.headings.length;
        double[] headings = java.util.Arrays.copyOf(wave.headings, n + used);
        double[] shares = new double[n + used];
        double keep = 1 - TeamModes.FLATTEN_SHARE;
        for (int i = 0; i < n; i++) shares[i] = wave.shares[i] * keep;
        int k = n;
        for (int b = 0; b < FLAT_BINS; b++) {
            if (bins[b] <= 0) continue;
            double gf = b * 2.0 / (FLAT_BINS - 1) - 1;
            headings[k] = hot + gf * dir * esc;
            shares[k++] = TeamModes.FLATTEN_SHARE * bins[b] / total;
        }
        return new MinimumRiskMovement.Wave(s, wave.aimed, headings, shares, wave.centre);
    }

    private static RobotState at(RobotStateLog path, EnemyShot s) {
        RobotState at = path.getState(s.fireTime);
        return at == null ? path.getState(s.fireTime + 1) : at;
    }

    /** The waves in flight that may still reach Hadur. */
    List<MinimumRiskMovement.Wave> waves() {
        List<MinimumRiskMovement.Wave> out = new ArrayList<>(profiles.size());
        for (MinimumRiskMovement.Wave w : profiles.values()) if (w != null) out.add(w);
        return out;
    }

    MinimumRiskMovement.Wave profile(EnemyShot s, RobotStateLog path, Point2D.Double me,
                                     List<Point2D.Double> mates, TeamDanger danger,
                                     boolean own, VirtualBullet.Aim only) {
        RobotState at = at(path, s);
        Point2D.Double target = at == null ? me : at.location;
        double aimed = own ? (TeamDanger.aimedAtMe(s, target, mates) ? 1.0 : 0.0)
            : TeamRisk.softWeight(s, target, mates);
        return profile(s, at, target, aimed, path, danger, only);
    }

    /** The profile of {@code s}, aimed at Hadur in state {@code at} (or null) by the share {@code aimed}; null under the floor. */
    MinimumRiskMovement.Wave profile(EnemyShot s, RobotState at, Point2D.Double target, double aimed,
                                     RobotStateLog path, TeamDanger danger, VirtualBullet.Aim only) {
        if (aimed < MinimumRiskMovement.SOFT_FLOOR) return null;
        double hot = DiaUtils.absoluteBearing(s.source, target);
        if (TeamModes.FLATTEN_SHARE > 0 && at != null) {
            double lat = at.velocity * Math.sin(at.heading - hot);
            double dir = lat < 0 ? -1 : 1;
            double esc = Math.asin(Math.min(1.0, 8.0 / s.speed()));
            flatInfo.put(s, new double[] {hot, dir, esc, 0});
            MinimumRiskMovement.Wave base = profileBase(s, at, target, aimed, path, danger, only, hot);
            return withFlat(base, s, hot, dir, esc);
        }
        return profileBase(s, at, target, aimed, path, danger, only, hot);
    }

    private MinimumRiskMovement.Wave profileBase(EnemyShot s, RobotState at, Point2D.Double target, double aimed,
                                                 RobotStateLog path, TeamDanger danger, VirtualBullet.Aim only, double hot) {
        if (at == null) return new MinimumRiskMovement.Wave(s, aimed, new double[] {hot}, new double[] {1.0}, hot);
        double[] h = AimExperts.headings(s, at, path, field);
        TeamModes.FittedAim fit = TeamModes.fitted(s.shooter);
        if (only != null) {
            double one = only == VirtualBullet.Aim.HEAD_ON ? h[AimExperts.Expert.HEAD_ON.ordinal()]
                : h[AimExperts.Expert.LINEAR.ordinal()];
            return withFitted(new MinimumRiskMovement.Wave(s, aimed, new double[] {one}, new double[] {1.0}, hot),
                fit, s, at, path);
        }
        List<TeamDanger.Aim> learned = danger.aims(s, at);
        boolean[] available = new boolean[AimExperts.COUNT];
        for (int e = 0; e < AimExperts.COUNT; e++) available[e] = !Double.isNaN(h[e]);
        int li = AimExperts.Expert.LEARNED.ordinal();
        available[li] = learned != null && !learned.isEmpty();
        double[] w = experts.weights(s.shooter, available);
        int n = 0;
        for (int e = 0; e < AimExperts.COUNT; e++) if (e != li && available[e]) n++;
        int size = n + (available[li] ? learned.size() : 0);
        double[] headings = new double[size];
        double[] shares = new double[size];
        int k = 0;
        for (int e = 0; e < AimExperts.COUNT; e++) {
            if (e == li || !available[e]) continue;
            headings[k] = h[e];
            shares[k++] = w[e];
        }
        if (available[li]) {
            double total = 0;
            for (TeamDanger.Aim a : learned) total += a.weight;
            for (TeamDanger.Aim a : learned) {
                headings[k] = a.heading;
                shares[k++] = w[li] * (total > 0 ? a.weight / total : 1.0 / learned.size());
            }
        }
        return withFitted(new MinimumRiskMovement.Wave(s, aimed, headings, shares, hot), fit, s, at, path);
    }

    /**
     * TMODE-50: {@code wave} with the class's fitted aim added at its share, the other aims scaled to
     * the rest; {@code wave} itself when there is none.
     */
    private static MinimumRiskMovement.Wave withFitted(MinimumRiskMovement.Wave wave, TeamModes.FittedAim fit,
                                                       EnemyShot s, RobotState at, RobotStateLog path) {
        if (fit == null) return wave;
        int n = wave.headings.length;
        double[] headings = java.util.Arrays.copyOf(wave.headings, n + 1);
        double[] shares = new double[n + 1];
        for (int i = 0; i < n; i++) shares[i] = wave.shares[i] * (1 - fit.share);
        headings[n] = fittedHeading(fit, s, at, path);
        shares[n] = fit.share;
        return new MinimumRiskMovement.Wave(s, wave.aimed, headings, shares, wave.centre);
    }

    /** TMODE-50: where {@code fit} aims {@code s} at the member, {@code at} its state at the fire tick. */
    static double fittedHeading(TeamModes.FittedAim fit, EnemyShot s, RobotState at, RobotStateLog path) {
        RobotState then = path == null ? null : path.getState(at.time - fit.lag);
        if (then == null) then = at;
        double bearing = DiaUtils.absoluteBearing(s.source, then.location);
        double lateral = then.velocity * Math.sin(then.heading - bearing);
        double speed = fit.speed > 0 ? fit.speed : s.speed();
        double f = fit.a + fit.b * s.source.distance(then.location) / 1200.0;
        return bearing + f * Math.asin(Math.max(-1, Math.min(1, lateral / speed)));
    }
}
