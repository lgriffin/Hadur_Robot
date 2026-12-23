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

    public TeamSurfPrice(BattleField field) {
        this.field = field;
        this.predictor = new MovementPredictor(field);
    }

    @Override
    public void newRound() {
        round++;
        waves.clear();
        for (MoveController c : byClass.values()) c.initRound();
    }

    private static String classOf(String shooter) {
        int i = shooter.indexOf(" (");
        return i < 0 ? shooter : shooter.substring(0, i);
    }

    private MoveController controller(String shooter) {
        return byClass.computeIfAbsent(classOf(shooter), k -> new MoveController(field, predictor));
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

    /** The danger, in [0, 1], on shot {@code s} for a box at {@code bearing}, {@code half} radians each side; NaN if not priced. */
    @Override
    public double danger(EnemyShot s, double bearing, double half) {
        Wave w = waves.get(s);
        if (w == null) return Double.NaN;
        return controller(s.shooter).getDangerScore(w, new Wave.Intersection(bearing, half), 0);
    }
}
