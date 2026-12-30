package hadur117.core.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import hadur117.core.physics.BattleField;
import hadur117.core.physics.MovementPredictor;
import java.awt.geom.Point2D;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/**
 * TIME-22: the wave manager keeps one log of the target's states for all its waves in flight, where it
 * kept one log a wave. This runs the old per-wave logs beside the manager over random battles (waves
 * added before or after a tick's check, missed scans, round restarts, targets that stand still, run
 * or turn) and requires every broken wave to get the same states, bit for bit, in the same order.
 */
@Tag("TIME-22")
class WaveManagerSharedLogTest {

    /** The manager as it was before TIME-22: a {@link RobotStateLog} for each wave. */
    static final class PerWaveLogs {
        private final List<Wave> waves = new ArrayList<>();
        private final Map<Wave, RobotStateLog> logs = new HashMap<>();

        void initRound() {
            waves.clear();
            logs.clear();
        }

        void addWave(Wave w) {
            waves.add(w);
        }

        void check(long now, RobotState last, WaveManager.WaveBreakListener listener) {
            if (last.time != now) return;
            Iterator<Wave> it = waves.iterator();
            while (it.hasNext()) {
                Wave w = it.next();
                logs.computeIfAbsent(w, k -> new RobotStateLog()).addState(last);
                if (w.checkWavePosition(last) == Wave.WavePosition.GONE) {
                    List<RobotState> out = new ArrayList<>();
                    RobotStateLog log = logs.get(w);
                    for (long time = w.fireTime; time < now; time++) {
                        RobotState s = log.getState(time);
                        if (s != null && w.checkWavePosition(s).isBreaking()) out.add(s);
                    }
                    listener.onWaveBreak(w, out);
                    it.remove();
                    logs.remove(w);
                }
            }
        }

        int logCount() {
            return logs.size();
        }
    }

    private static Wave wave(Random r, BattleField field, MovementPredictor predictor, long t,
                             Point2D.Double source, Point2D.Double target) {
        return new Wave("enemy", source, target, 0, t,
            0.1 + r.nextDouble() * 2.9, r.nextDouble() * 6.28, r.nextDouble() * 16 - 8,
            r.nextBoolean() ? 1 : -1, field, predictor);
    }

    private static void sameStates(List<RobotState> a, List<RobotState> b, String where) {
        assertEquals(a.size(), b.size(), where + ": number of states");
        for (int i = 0; i < a.size(); i++) {
            RobotState x = a.get(i), y = b.get(i);
            assertEquals(x.time, y.time, where + ": time " + i);
            assertEquals(Double.doubleToLongBits(x.location.x), Double.doubleToLongBits(y.location.x), where);
            assertEquals(Double.doubleToLongBits(x.location.y), Double.doubleToLongBits(y.location.y), where);
            assertEquals(Double.doubleToLongBits(x.heading), Double.doubleToLongBits(y.heading), where);
            assertEquals(Double.doubleToLongBits(x.velocity), Double.doubleToLongBits(y.velocity), where);
            assertEquals(x.interpolated, y.interpolated, where + ": interpolated " + i);
        }
    }

    @Test
    @DisplayName("every wave that breaks gets the states its own log would have given it")
    void sameBreakStatesAsPerWaveLogs() {
        long broken = 0, interpolatedBreaks = 0;
        for (int seed = 0; seed < Integer.getInteger("waveSeeds", 300); seed++) {
            Random r = new Random(seed * 7919L + 13);
            int w = 400 + r.nextInt(800), h = 400 + r.nextInt(800);
            BattleField field = new BattleField(w, h);
            MovementPredictor predictor = new MovementPredictor(field);
            WaveManager now = new WaveManager();
            PerWaveLogs old = new PerWaveLogs();
            double missed = r.nextDouble() * 0.4;
            double stand = r.nextDouble();
            double x = 100 + r.nextDouble() * (w - 200), y = 100 + r.nextDouble() * (h - 200);
            double heading = r.nextDouble() * 6.28, velocity = 0;
            Point2D.Double source = new Point2D.Double(r.nextDouble() * w, r.nextDouble() * h);
            for (int round = 0; round < 3; round++) {
                now.initRound();
                old.initRound();
                long ticks = 150 + r.nextInt(300);
                List<List<RobotState>> gotNow = new ArrayList<>(), gotOld = new ArrayList<>();
                List<Wave> idsNow = new ArrayList<>(), idsOld = new ArrayList<>();
                for (long t = 0; t < ticks; t++) {
                    if (r.nextDouble() > stand) {
                        velocity = Math.max(-8, Math.min(8, velocity + r.nextDouble() * 4 - 2));
                        heading += r.nextDouble() * 0.3 - 0.15;
                        x = Math.max(18, Math.min(w - 18, x + velocity * Math.sin(heading)));
                        y = Math.max(18, Math.min(h - 18, y + velocity * Math.cos(heading)));
                    }
                    Point2D.Double target = new Point2D.Double(x, y);
                    boolean before = r.nextBoolean();
                    boolean fire = r.nextDouble() < 0.3;
                    long seedW = r.nextLong();
                    if (fire && before) {
                        add(now, old, field, predictor, new Random(seedW), t, source, target);
                    }
                    if (r.nextDouble() >= missed) {
                        RobotState s = RobotState.newBuilder().setLocation(target).setHeading(heading)
                            .setVelocity(velocity).setTime(t).build();
                        now.checkActiveWaves(t, s, (wv, st) -> gotNow.add(new ArrayList<>(st)));
                        old.check(t, s, (wv, st) -> gotOld.add(new ArrayList<>(st)));
                    }
                    if (fire && !before) {
                        add(now, old, field, predictor, new Random(seedW), t, source, target);
                    }
                    assertEquals(old.logCount(), now.stateLogCount(), "logs held, seed " + seed);
                    assertEquals(old.waves.size(), now.size(), "waves in flight, seed " + seed);
                }
                assertEquals(gotOld.size(), gotNow.size(), "waves broken, seed " + seed);
                for (int i = 0; i < gotOld.size(); i++) {
                    sameStates(gotOld.get(i), gotNow.get(i), "seed " + seed + " round " + round + " wave " + i);
                    broken++;
                    for (RobotState s : gotNow.get(i)) if (s.interpolated) { interpolatedBreaks++; break; }
                }
            }
        }
        assertTrue(broken > 5_000, "waves broken: " + broken);
        assertTrue(interpolatedBreaks > 100, "breaks that needed interpolated states: " + interpolatedBreaks);
    }

    private static void add(WaveManager now, PerWaveLogs old, BattleField field, MovementPredictor predictor,
                            Random r, long t, Point2D.Double source, Point2D.Double target) {
        long state = r.nextLong();
        now.addWave(wave(new Random(state), field, predictor, t, source, target));
        old.addWave(wave(new Random(state), field, predictor, t, source, target));
    }
}
