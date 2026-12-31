package hadur117.core.gun;

import hadur117.core.model.RobotState;
import hadur117.core.model.RobotStateLog;
import hadur117.core.model.Wave;
import hadur117.core.model.WaveManager;
import hadur117.core.physics.BattleField;
import hadur117.core.physics.DiaUtils;
import hadur117.core.physics.MovementPredictor;

import java.awt.geom.Point2D;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.zip.GZIPInputStream;

/**
 * Rebuilds the span gun's waves from a bench truth log: for every tick a gun wave from our robot at the
 * enemy, with the readings of {@link SpanInputs} and, when it has passed, the span of guess factors that hit.
 * Rows are written as big-endian floats: round, fire tick, break tick, real shot (0/1), power, the readings,
 * low, high. A second file, {@code OUT.q}, holds for every row what the aim of that shot read: the readings of the
 * wave a tick before, on which the gun aims while it turns, the shot's span in that wave's guess factors, and 1
 * where there is one.
 */
public final class SpanDump {

    static final int COLS = 5 + SpanInputs.NAMES.length + 2;

    /** Per row, what the aim itself read: the wave a tick before the shot's, and the shot's span in that wave's own guess factors. */
    static final int AIM_COLS = SpanInputs.NAMES.length + 3;

    /** The power of every real shot in a truth log, by round and by the tick it was ordered on. */
    static TreeMap<Long, Double> shotPowers(String in) throws Exception {
        TreeMap<Long, Double> shots = new TreeMap<>();
        Map<String, Integer> before = new HashMap<>();
        long round = -1, lastTick = -1;
        try (BufferedReader r = new BufferedReader(new InputStreamReader(new GZIPInputStream(new FileInputStream(in))))) {
            String line;
            while ((line = r.readLine()) != null) {
                if (!line.startsWith("T,")) continue;
                String[] t = line.split(",", -1);
                if (Long.parseLong(t[1]) != round) {
                    round = Long.parseLong(t[1]);
                    lastTick = -1;
                    before.clear();
                }
                Map<String, Integer> now = new HashMap<>();
                if (t.length > 13 && !t[13].isEmpty()) {
                    for (String b : t[13].trim().split(" ")) {
                        String[] f = b.split(":");
                        if (f[0].equals("H")) now.merge(f[3] + ":" + f[4], 1, Integer::sum);
                    }
                }
                for (Map.Entry<String, Integer> b : now.entrySet()) {
                    if (b.getValue() > before.getOrDefault(b.getKey(), 0) && lastTick >= 0) {
                        shots.put(round * 100000 + lastTick, Double.parseDouble(b.getKey().split(":")[1]));
                    }
                }
                before = now;
                lastTick = Long.parseLong(t[2]);
            }
        }
        return shots;
    }

    /**
     * The power the gun plans on a tick, as near as a truth log tells: that of the round's next real shot, or of
     * the last one when none follows. The live gun's plan can change before that shot leaves; against its own log
     * over four battles the flight reading was the same on 90% of the waves, with a correlation of 0.98.
     */
    static double planned(TreeMap<Long, Double> shots, long round, long tick, double last) {
        Map.Entry<Long, Double> next = shots.ceilingEntry(round * 100000 + tick);
        return next != null && next.getKey() / 100000 == round ? next.getValue() : last;
    }

    /**
     * A bearing as a guess factor of the wave the aim read, seen from where the bullet left. The live gun takes its
     * next place from a forecast a tick ahead; here it is the place it came to, and the two are the same but for a
     * tick's change of mind.
     */
    private static double aimFactor(Wave read, Point2D.Double from, double bearing) {
        double angle = Math.IEEEremainder(bearing - DiaUtils.absoluteBearing(from, read.targetLocation), 2 * Math.PI) * read.orbitDirection;
        return angle / read.preciseEscapeAngle(angle >= 0);
    }

    public static void main(String[] args) throws Exception {
        String in = args[0];
        String out = args[1];
        BattleField field = new BattleField(800, 600);
        MovementPredictor predictor = new MovementPredictor(field);
        WaveManager manager = new WaveManager();
        RobotStateLog enemyLog = new RobotStateLog();
        List<float[]> rows = new ArrayList<>();
        TreeMap<Long, Double> shots = shotPowers(in);
        Map<Wave, Wave> readBefore = new HashMap<>();
        List<float[]> aimRows = new ArrayList<>();
        Map<Wave, boolean[]> outcome = new HashMap<>();
        Map<Wave, Double> aimOf = new HashMap<>();
        List<Float> aims = new ArrayList<>();

        int round = -1;
        String[] prev = null;
        int sign = 1;
        double prevVel = 0;
        long scans = 0, lastFwd = 0, lastBack = 0, sinceRose = 0, sinceFell = 0;
        long lastShot = 0;
        double heat = 3.0;
        double plan = 1.9;
        Wave lastWave = null;
        Map<String, Integer> prevBullets = new HashMap<>();
        Map<String, double[]> prevPos = new HashMap<>();
        // real bullets in flight: key -> list of waves
        Map<String, List<Wave>> flying = new HashMap<>();
        final long[] now = new long[1];
        final int[] rnd = new int[1];

        try (BufferedReader r = new BufferedReader(new InputStreamReader(new GZIPInputStream(new FileInputStream(in))))) {
            String line;
            while ((line = r.readLine()) != null) {
                if (!line.startsWith("T,")) continue;
                String[] t = line.split(",", -1);
                int rd = Integer.parseInt(t[1]);
                long time = Long.parseLong(t[2]);
                if (rd != round) {
                    round = rd;
                    manager.initRound();
                    readBefore.clear();
                    enemyLog.clear();
                    sign = 1; prevVel = 0; scans = 0; lastFwd = 0; lastBack = 0; sinceRose = 0; sinceFell = 0;
                    lastShot = 0; heat = 3.0; lastWave = null;
                    prevBullets.clear(); prevPos.clear(); flying.clear();
                }
                Point2D.Double me = new Point2D.Double(Double.parseDouble(t[3]), Double.parseDouble(t[4]));
                double myEnergy = Double.parseDouble(t[7]);
                Point2D.Double en = new Point2D.Double(Double.parseDouble(t[8]), Double.parseDouble(t[9]));
                double eHead = Double.parseDouble(t[10]);
                double eVel = Double.parseDouble(t[11]);
                double eEnergy = Double.parseDouble(t[12]);

                // bullets this tick
                Map<String, Integer> bullets = new HashMap<>();
                Map<String, double[]> pos = new HashMap<>();
                List<double[]> enemyBullets = new ArrayList<>();
                if (t.length > 13 && !t[13].isEmpty()) {
                    for (String b : t[13].trim().split(" ")) {
                        String[] f = b.split(":");
                        if (f[0].equals("H")) {
                            String key = f[3] + ":" + f[4];
                            bullets.merge(key, 1, Integer::sum);
                            pos.put(key, new double[] {Double.parseDouble(f[1]), Double.parseDouble(f[2])});
                        } else {
                            enemyBullets.add(new double[] {Double.parseDouble(f[1]), Double.parseDouble(f[2])});
                        }
                    }
                }
                // new real bullets: ordered on the tick before
                for (Map.Entry<String, Integer> b : bullets.entrySet()) {
                    int had = prevBullets.getOrDefault(b.getKey(), 0);
                    if (b.getValue() > had && lastWave != null) {
                        double p = Double.parseDouble(b.getKey().split(":")[1]);
                        lastWave.firingWave = true;
                        if (p != lastWave.bulletPower()) {
                            lastWave.setBulletPower(p);
                            lastWave.setWallDistances();
                        }
                        plan = p;
                        lastShot = lastWave.fireTime;
                        heat = 1.0 + p / 5.0 - 0.1;
                        flying.computeIfAbsent(b.getKey(), k -> new ArrayList<>()).add(lastWave);
                        outcome.put(lastWave, new boolean[2]);
                        aimOf.put(lastWave, Double.parseDouble(b.getKey().split(":")[0]));
                    }
                }
                // bullets gone: hit, met or wall
                for (Map.Entry<String, Integer> b : prevBullets.entrySet()) {
                    int have = bullets.getOrDefault(b.getKey(), 0);
                    if (have < b.getValue()) {
                        List<Wave> ws = flying.get(b.getKey());
                        if (ws != null && !ws.isEmpty()) {
                            Wave w = ws.remove(0);
                            double[] at = prevPos.get(b.getKey());
                            double sp = w.bulletSpeed();
                            boolean hit = at != null && Point2D.distance(at[0], at[1], en.x, en.y) < sp + 45;
                            boolean met = false;
                            // met: an enemy bullet also went this tick near it (cheap test: the bullet ended far from walls and the enemy)
                            if (!hit && at != null) {
                                double mx = Math.min(Math.min(at[0], 800 - at[0]), Math.min(at[1], 600 - at[1]));
                                met = mx > sp + 2;
                            }
                            boolean[] o = outcome.get(w);
                            if (o != null) { o[0] = hit; o[1] = met; }
                        }
                    }
                }
                prevBullets = bullets;
                prevPos = pos;

                if (eEnergy <= 0 || myEnergy <= 0) { lastWave = null; continue; }

                RobotState enemyState = RobotState.newBuilder().setLocation(en).setHeading(eHead).setVelocity(eVel).setTime(time).build();
                enemyLog.addState(enemyState);
                if (eVel != 0) sign = eVel > 0 ? 1 : -1;
                if (eVel > prevVel) sinceRose = 0; else sinceRose++;
                if (eVel < prevVel) sinceFell = 0; else sinceFell++;
                scans++;
                if (eVel > 0) lastFwd = scans; else if (eVel < 0) lastBack = scans;
                long otherWay = sign < 0 ? lastFwd : lastBack;
                long thisWay = otherWay == 0 ? scans : scans - otherWay - 1;
                long sinceBrake = sign < 0 ? sinceRose : sinceFell;
                double speedChange = Math.abs(eVel - prevVel);
                if (Math.abs(eVel) < Math.abs(prevVel)) speedChange = -speedChange;

                Wave w = new Wave("e", me, en, round, time, planned(shots, round, time, plan), eHead, eVel, sign, field, predictor);
                w.setAccel(DiaUtils.accel(eVel, prevVel))
                    .setDistance(me.distance(en))
                    .setDistanceLast20Ticks(enemyLog.getDisplacementDistance(en, time, 20))
                    .setTicksSinceBrake(sinceBrake)
                    .setSpeedChange(speedChange)
                    .setTicksThisWay(thisWay)
                    .setDistanceLast12Ticks(enemyLog.getDisplacementDistance(en, time, 12))
                    .setTargetEnergy(eEnergy)
                    .setGunHeat(Math.max(0, heat))
                    .setLastBulletFiredTime(lastShot);
                w.setWallDistances();
                manager.addWave(w);
                if (lastWave != null && lastWave.fireTime == time - 1) readBefore.put(w, lastWave);
                lastWave = w;
                heat -= 0.1;
                prevVel = eVel;

                now[0] = time;
                rnd[0] = round;
                manager.checkActiveWaves(time, enemyState, (bw, states) -> {
                    Wave read = readBefore.remove(bw);
                    Wave.Intersection x = bw.preciseIntersection(states);
                    if (x == null || x.bandwidth <= 0) return;
                    double a = factor(bw, x.angle - x.bandwidth);
                    double b = factor(bw, x.angle + x.bandwidth);
                    double low = Math.max(-0.99999, Math.min(a, b));
                    double high = Math.min(0.99999, Math.max(a, b));
                    if (!(high >= low)) return;
                    boolean[] o = outcome.remove(bw);
                    double[] rd2 = SpanInputs.read(bw, false, 0, false, false);
                    float[] row = new float[COLS];
                    row[0] = rnd[0];
                    row[1] = bw.fireTime;
                    row[2] = now[0];
                    row[3] = bw.firingWave ? 1 : 0;
                    row[4] = (float) bw.bulletPower();
                    for (int i = 0; i < rd2.length; i++) row[5 + i] = (float) rd2[i];
                    if (o != null) { row[5 + 21] = o[0] ? 1 : 0; row[5 + 22] = o[1] ? 1 : 0; }
                    row[COLS - 2] = (float) low;
                    row[COLS - 1] = (float) high;
                    rows.add(row);
                    float[] aim = new float[AIM_COLS];
                    if (bw.firingWave && read != null) {
                        double[] seen = SpanInputs.read(read, true, 0, false, false);
                        for (int i = 0; i < seen.length; i++) aim[i] = (float) seen[i];
                        double c = aimFactor(read, bw.sourceLocation, x.angle - x.bandwidth);
                        double e = aimFactor(read, bw.sourceLocation, x.angle + x.bandwidth);
                        aim[seen.length] = (float) Math.min(c, e);
                        aim[seen.length + 1] = (float) Math.max(c, e);
                        aim[seen.length + 2] = 1;
                    }
                    aimRows.add(aim);
                    Double aimed = aimOf.remove(bw);
                    aims.add(aimed == null ? Float.NaN : (float) factor(bw, aimed));
                });
            }
        }
        try (DataOutputStream o = new DataOutputStream(new BufferedOutputStream(new FileOutputStream(out)))) {
            for (float[] row : rows) for (float v : row) o.writeFloat(v);
        }
        try (DataOutputStream o = new DataOutputStream(new BufferedOutputStream(new FileOutputStream(out + ".q")))) {
            for (float[] row : aimRows) for (float v : row) o.writeFloat(v);
        }
        // Optional third argument: for every row, the guess factor our real bullet on that wave was aimed at (NaN on a wave with none).
        if (args.length > 2) {
            try (DataOutputStream o = new DataOutputStream(new BufferedOutputStream(new FileOutputStream(args[2])))) {
                for (float v : aims) o.writeFloat(v);
            }
        }
        System.out.println(in + " rows " + rows.size());
    }

    private static double factor(Wave w, double bearing) {
        double angle = w.guessAngle(bearing);
        return angle / w.preciseEscapeAngle(angle >= 0);
    }
}
