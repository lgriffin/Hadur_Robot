package hadur117.core.teamport;

import hadur117.core.melee.WavePricer;
import hadur117.core.model.RobotState;
import hadur117.core.model.Wave;
import hadur117.core.move.MoveController;
import hadur117.core.physics.BattleField;
import hadur117.core.physics.MovementPredictor;
import hadur117.core.world.EnemyShot;

import java.awt.geom.Point2D;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.function.Consumer;
import java.util.Map;

/**
 * TMODE-74: the 1v1 wave-danger pricing for the team dodge. One {@link MoveController} per shooter
 * class learns, from every shot's wave as it passes Hadur, where Hadur was on it (the duel's own
 * views, features of Hadur's movement when the shot was fired). {@link #mass} then prices a box on a
 * shot's front as the controller's danger there. Touches nothing in the duel code: the controller is
 * built and fed as the duel feeds it. Off unless TeamModes.WAVE_PORT is set; the conductor hands it to the team dodge.
 */
public final class TeamSurfPrice implements WavePricer {

    private final BattleField field;
    private final MovementPredictor predictor;
    private final Map<String, MoveController> byClass = new HashMap<>();
    private final Map<EnemyShot, Wave> waves = new IdentityHashMap<>();
    private int round;

    /** TMODE-74d: where a sample line goes for each hit on a member, or null (measurement only). */
    private final Consumer<String> sampleLog;

    public TeamSurfPrice(BattleField field) {
        this(field, null);
    }

    public TeamSurfPrice(BattleField field, Consumer<String> sampleLog) {
        this.field = field;
        this.sampleLog = sampleLog;
        this.predictor = new MovementPredictor(field);
    }

    @Override
    public void newRound() {
        round++;
        waves.clear();
        grids.clear();
        for (MoveController c : byClass.values()) c.initRound();
    }

    private static String classOf(String shooter) {
        int i = shooter.indexOf(" (");
        return i < 0 ? shooter : shooter.substring(0, i);
    }

    private MoveController controller(String shooter) {
        return byClass.computeIfAbsent(classOf(shooter), k -> {
            MoveController c = new MoveController(field, predictor);
            if (sampleLog != null) {
                c.setSampleSink(v -> {
                    StringBuilder b = new StringBuilder("PS,").append(k);
                    for (double x : v) b.append(',').append(Math.round(x * 1e5) / 1e5);
                    sampleLog.accept(b.toString());
                });
            }
            return c;
        });
    }

    /** Registers shot {@code s}, fired while Hadur was in state {@code at} (null: not priced). */
    @Override
    public void register(EnemyShot s, RobotState at) {
        if (at == null || waves.containsKey(s)) return;
        int sign = at.velocity < 0 ? -1 : 1;
        Wave w = new Wave(classOf(s.shooter), s.source, at.location, round, s.fireTime, s.power,
            at.heading, at.velocity, sign, field, predictor);
        w.setFiringWave(true);
        controller(s.shooter).addWave(w);
        waves.put(s, w);
    }

    /** Lets every controller break the waves that have passed {@code me} by {@code now}. */
    @Override
    public void tick(long now, Point2D.Double me) {
        for (MoveController c : byClass.values()) c.checkWaves(now, me);
    }

    /** Whether the class's views hold at least {@code min} samples, so the price is worth using. */
    @Override
    public void hit(EnemyShot s, Point2D.Double at, long now) {
        Wave w = waves.get(s);
        if (w == null) return;
        w.hitByBullet = true;
        controller(s.shooter).logBulletHit(w, at, round, now);
    }

    @Override
    public boolean ready(EnemyShot s, int min) {
        MoveController c = byClass.get(classOf(s.shooter));
        if (c == null) return false;
        return c.enemyFiringWaves() >= min;
    }

    /** TMODE-74c: bins across a wave's escape range; each wave is priced once, on first ask, then read from its grid. */
    static final int GRID = 33;
    private final Map<EnemyShot, double[]> grids = new IdentityHashMap<>();

    private double[] gridOf(EnemyShot s, Wave w) {
        double[] g = grids.get(s);
        if (g != null) return g;
        g = new double[GRID];
        double esc = Math.asin(Math.min(1.0, 8.0 / s.speed()));
        double half = Math.atan(18.0 / Math.max(18.0, s.source.distance(w.targetLocation)));
        MoveController c = controller(s.shooter);
        for (int i = 0; i < GRID; i++) {
            double off = esc * (2.0 * i / (GRID - 1) - 1.0);
            g[i] = c.getDangerScore(w, new Wave.Intersection(w.absBearing + off, half), 0);
        }
        grids.put(s, g);
        return g;
    }

    /** The danger, in [0, 1], on shot {@code s} for a box at {@code bearing}, {@code half} radians each side; NaN if not priced. */
    @Override
    public double danger(EnemyShot s, double bearing, double half) {
        Wave w = waves.get(s);
        if (w == null) return Double.NaN;
        double[] g = gridOf(s, w);
        double esc = Math.asin(Math.min(1.0, 8.0 / s.speed()));
        double off = hadur117.core.physics.Angles.normalRelativeAngle(bearing - w.absBearing);
        double x = (off / esc + 1.0) * 0.5 * (GRID - 1);
        if (x < 0 || x > GRID - 1) return 0;
        int i = (int) Math.floor(x);
        int j = Math.min(GRID - 1, i + 1);
        double f = x - i;
        return g[i] * (1 - f) + g[j] * f;
    }
}
