package hybrid;

import hadur117.Hadur;
import hadur117.core.HybridHooks;
import kc.mega.aim.Aimer;
import kc.mega.aim.BulletPowerSelector;
import kc.mega.aim.wave.AimWave;
import kc.mega.game.BattleField;
import kc.mega.game.GameState;
import kc.mega.move.Mover;
import kc.mega.move.wave.MovementWave;
import kc.mega.shared.Strategy;
import kc.mega.shared.WaveManager;
import kc.mega.shield.Shielder;
import kc.mega.utils.Painter;
import kc.mega.wave.Bullet;

import java.awt.geom.Point2D;

import robocode.BulletHitBulletEvent;
import robocode.BulletHitEvent;
import robocode.DeathEvent;
import robocode.HitByBulletEvent;
import robocode.HitRobotEvent;
import robocode.ScannedRobotEvent;
import robocode.SkippedTurnEvent;

/**
 * Bench-only reference robot: Hadur's shell and core with BeepBoop 2.0's subsystems (by Kevin
 * Clark, https://robowiki.net/wiki/BeepBoop) beside it, each owning one channel. Never released,
 * uploaded or entered in a rumble; see hadur-bench/hybrid/README.md.
 *
 * <p>Hadur's core ticks first and its orders are applied; the setter overrides below drop the
 * orders for the channel BeepBoop owns. Then, inside {@link #execute()}, BeepBoop's turn runs as
 * in BeepBoop.doTurn (state update, strategy, then its mover, aimer or shielder), and its orders
 * pass for the channels it owns. Hadur's radar is the one radar.</p>
 */
public abstract class HybridBase extends Hadur {
    /** True: BeepBoop drives the body (and may shield). False: Hadur's movement drives it. */
    protected abstract boolean beepMoves();

    /**
     * Hybrid 2 only: also run BeepBoop's Mover each tick, its body orders dropped, so BeepBoop's enemy
     * waves, enemy hit rate (shots passed) and shadow scorer are fed as in BeepBoop. Without it the
     * enemy hit rate counts hits but never misses, and the bullet power selector reads a near-certain hit.
     */
    protected boolean beepWaves() {
        return false;
    }

    /** True: BeepBoop's aimer fires (BeepBoop moves and aims; Hadur's gun still aims and learns, silently). */
    protected boolean beepAims() {
        return !beepMoves();
    }

    /** Hybrid 1: Hadur's gun fires at BeepBoop's selected bullet power (state one tick old). */
    protected boolean beepPowerForHadurGun() {
        return false;
    }

    /** Hybrid 2: BeepBoop's aim fires at the power Hadur's policy chose this scan. */
    protected boolean hadurPowerForBeepGun() {
        return false;
    }

    /** Hybrid 2: only BeepBoop's enemy-wave bookkeeping (waves made and aged, shots passed counted), no surf. */
    protected boolean beepWavesOnly() {
        return false;
    }

    /** Hybrid 1 only: keep BeepBoop's aim waves (the source of its shadows) ageing and registering Hadur's shots. */
    protected boolean beepAimWaves() {
        return true;
    }

    private static GameState gs;
    private static WaveManager waveManager;
    private static Strategy strategy;
    private static Mover mover;
    private static Aimer aimer;
    private static Shielder shielder;

    /**
     * Whether BeepBoop's code is the caller of the setters right now. Static: BeepBoop's subsystems
     * keep the first round's robot object (they are built once), so their orders arrive on that old
     * instance, whose own flag would never be set.
     */
    private static boolean inBeep;
    private boolean hasWon;
    private boolean hasDied;
    private ScannedRobotEvent lastScanEvent;

    @Override
    public void run() {
        HybridHooks.externalMove = beepMoves();
        HybridHooks.externalGun = beepAims();
        PowerHook.useHadur = hadurPowerForBeepGun();
        HybridHooks.POWER = !beepPowerForHadurGun() ? null : p -> {
            if (gs == null || strategy == null || gs.myState == null || gs.enemyState == null) return p;
            double b = BulletPowerSelector.bestBulletPower(gs, strategy);
            return b < 0.1 ? 0.1 : Math.min(3.0, b);
        };
        if (gs == null) {
            BattleField.INSTANCE.onBattleStart(this);
            gs = new GameState(this);
            waveManager = new WaveManager();
            // BeepBoop shields only where it owns the body.
            strategy = new Strategy(this, gs, waveManager, beepMoves());
            mover = new Mover(this, strategy);
            aimer = beepAims() ? new Aimer(this, strategy, mover, false) : null;
            shielder = beepMoves() ? new Shielder(this, gs, waveManager.movementWaves) : null;
        }
        gs.onRoundStart();
        waveManager.onRoundStart();
        mover.onRoundStart();
        if (aimer != null) aimer.onRoundStart();
        if (shielder != null && strategy.shield) shielder.onRoundStart();
        HybridHooks.FIRED.clear();
        super.run();
    }

    // ---- channel ownership -------------------------------------------------------------

    private boolean beepOwnsBody() {
        return beepMoves();
    }

    private boolean beepOwnsGun() {
        // Hybrid 1: Hadur's gun, except while BeepBoop shields (its shield is body and gun).
        // Hybrid 2: BeepBoop's gun, except while Hadur's shield drives (likewise).
        if (beepMoves() && beepAims()) return true;
        // Hadur moves and aims; BeepBoop only supplies the bullet power.
        if (!beepMoves() && !beepAims()) return false;
        return beepMoves() ? strategy != null && strategy.shield : !HybridHooks.shieldDriving;
    }

    private boolean bodyPass() {
        return inBeep == beepOwnsBody();
    }

    private boolean gunPass() {
        return inBeep == beepOwnsGun();
    }

    @Override
    public void setAhead(double distance) {
        if (bodyPass()) super.setAhead(distance);
    }

    @Override
    public void setBack(double distance) {
        if (bodyPass()) super.setBack(distance);
    }

    @Override
    public void setTurnRightRadians(double radians) {
        if (bodyPass()) super.setTurnRightRadians(radians);
    }

    @Override
    public void setTurnLeftRadians(double radians) {
        if (bodyPass()) super.setTurnLeftRadians(radians);
    }

    @Override
    public void setMaxVelocity(double v) {
        if (bodyPass()) super.setMaxVelocity(v);
    }

    @Override
    public void setTurnGunRightRadians(double radians) {
        if (gunPass()) super.setTurnGunRightRadians(radians);
    }

    @Override
    public void setTurnRadarRightRadians(double radians) {
        // Hadur's radar only.
        if (!inBeep) super.setTurnRadarRightRadians(radians);
    }

    @Override
    public void setFire(double power) {
        if (!gunPass()) return;
        double x = getX(), y = getY(), heading = getGunHeadingRadians();
        robocode.Bullet b = setFireBullet(power);
        if (b == null) return;
        double[] shot = {getTime(), x, y, heading, b.getPower()};
        if (inBeep) {
            registerShot(shot, false);
        } else {
            // Hadur fired from its orders, before BeepBoop's state took this tick's scan:
            // registered in BeepBoop's turn, after the update, as BeepBoop's Aimer would.
            pendingShot = shot;
        }
    }

    /** Hybrid 1: Hadur's shot of this tick, waiting for BeepBoop's turn. */
    private static double[] pendingShot;

    /**
     * @param energyCounted true for Hadur's own shot: setFire takes the energy at once, so BeepBoop's state of
     *        this tick, read after it, already shows the shot; BeepBoop's own setFire comes after its state
     *        update and has not. Without the correction the shot is deducted twice and the next tick reads
     *        the gap as an enemy shot (a phantom wave, and a real shot of that tick hidden).
     */
    private void registerShot(double[] shot, boolean energyCounted) {
        double heading = shot[3], fired = shot[4];
        if (gs == null) return;
        gs.onFire(fired);
        if (energyCounted) gs.myState.energy += fired;
        boolean shieldShot = beepMoves() ? strategy.shield : HybridHooks.shieldDriving;
        if (shieldShot) return;
        // BeepBoop's own setFire: the bullet's shadows on the enemy waves in the air.
        waveManager.onFire(new Bullet(new Point2D.Double(shot[1], shot[2]), heading,
            robocode.Rules.getBulletSpeed(fired), (long) shot[0]));
        if (beepMoves() && !beepAims()) {
            // Hybrid 1: Hadur's shot becomes a BeepBoop aim wave, so later enemy waves get its
            // shadow too (BeepBoop's Aimer adds the same wave when it fires).
            if (beepAimWaves() && gs.myHistory.size() > 0 && gs.enemyHistory.size() > 0) {
                waveManager.aimWaves.add((AimWave) new AimWave.Builder()
                    .gunHeading(heading)
                    .waves(waveManager.aimWaves)
                    .myHistory(gs.myHistory)
                    .enemyHistory(gs.enemyHistory)
                    .power(fired)
                    .hasBullet(true)
                    .build());
            }
        } else {
            // Hybrid 2: the real bullet goes to Hadur's shadows (the duel drains it next tick).
            HybridHooks.FIRED.add(shot);
        }
    }

    // ---- BeepBoop's turn -----------------------------------------------------------------

    @Override
    public void execute() {
        beepTurn();
        super.execute();
    }

    /** Waves-only bookkeeping: BeepBoop's enemy waves are made and aged and passed shots counted, no orders. */
    private void waveBookkeeping() {
        if (gs.enemyFiredThisRound) mover.makeMovementWave();
        for (MovementWave w : mover.movementWaves.update(gs.myState)) {
            if (!w.didHit && !w.isVirtual && (w.hasBullet || w.didCollide)) {
                gs.enemyHitRateTracker.logShotPassed(w.power);
            }
        }
    }

    private void beepTurn() {
        // BeepBoop's own run loop ends every turn with Painter.paint, which marks painting inactive and empties
        // its per-tick shape lists; Hadur's loop never calls it, so without this the debug shapes pile up
        // (20 million circles by round 13, then OutOfMemoryError). With shouldBeActive false, BeepBoop 2.0's
        // Painter.paint never touches its graphics argument (checked in its source), so null is safe.
        Painter.paint(null, false);
        if (gs == null || lastScanEvent == null || hasDied) {
            pendingShot = null;
            return;
        }
        // BeepBoop's own run loop ends every turn with Painter.paint, which marks painting inactive and empties
        // its per-tick shape lists; Hadur's loop never calls it, so without this the debug shapes pile up
        // (20 million circles by round 13, then OutOfMemoryError).
        Painter.paint(null, false);
        inBeep = true;
        try {
            if (getOthers() == 0 && !hasWon) {
                hasWon = true;
                gs.onRoundEnd(true);
            }
            if (lastScanEvent.getTime() == getTime()) {
                gs.update(lastScanEvent);
            } else {
                gs.updateWithoutScan();
            }
            strategy.strategize();
            if (beepMoves()) {
                if (strategy.shield) {
                    shielder.shield();
                } else {
                    mover.move();
                    if (beepAims()) {
                        aimer.aim();
                        return;
                    }
                    hadurFires();
                }
            } else if (!HybridHooks.shieldDriving) {
                if (beepWaves()) mover.move();
                else if (beepWavesOnly()) waveBookkeeping();
                if (aimer != null) {
                    aimer.aim();
                } else {
                    hadurFires();
                }
            } else if (beepWaves() || beepWavesOnly()) {
                // Hadur's shield drives: BeepBoop's body and gun orders stay off, its enemy waves still age.
                waveBookkeeping();
            }
        } catch (RuntimeException ex) {
            out.println("HYBRID,beep-turn," + getRoundNum() + "," + getTime() + "," + ex);
        } finally {
            inBeep = false;
            pendingShot = null;
        }
    }

    /** Hadur's gun fires; BeepBoop's aim waves (its shadows' source and its shot count) still age and break. */
    private void hadurFires() {
        // Hadur fires; BeepBoop's aim waves (its shadows' source) still age and break.
        for (AimWave w : beepAimWaves() ? waveManager.aimWaves.update(gs.enemyState) : java.util.Collections.<AimWave>emptyList()) {
            // BeepBoop's Aimer counts each passed shot; it does not run here, so its hit rate would
            // count hits only and read near 1.
            if (gs.enemyIsAlive && !w.didHit && (w.hasBullet || (w.virtuality == 0 && w.didCollide))) {
                gs.myHitRateTracker.logShotPassed(w.power);
            }
        }
        if (pendingShot != null) registerShot(pendingShot, true);
    }

    // ---- events, as BeepBoop handles them, after Hadur's own --------------------------------

    @Override
    public void onScannedRobot(ScannedRobotEvent e) {
        super.onScannedRobot(e);
        lastScanEvent = e;
    }

    @Override
    public void onBulletHit(BulletHitEvent e) {
        super.onBulletHit(e);
        if (gs == null) return;
        gs.onBulletHit(e);
        if (aimer != null && !HybridHooks.shieldDriving && !(beepMoves() && strategy.shield)) aimer.onBulletHit(e);
    }

    @Override
    public void onHitByBullet(HitByBulletEvent e) {
        super.onHitByBullet(e);
        if (gs == null) return;
        gs.onHitByBullet(e);
        if (beepMoves()) {
            if (strategy.shield) shielder.onHitByBullet(e);
            else mover.onHitByBullet(e);
        } else if (beepWaves() || beepWavesOnly()) {
            // The wave this bullet came from must read as a hit, or it is counted again as a passed shot.
            mover.onHitByBullet(e);
        }
    }

    @Override
    public void onBulletHitBullet(BulletHitBulletEvent e) {
        super.onBulletHitBullet(e);
        if (gs == null) return;
        if (beepMoves() && strategy.shield) {
            shielder.onBulletHitBullet(e);
            return;
        }
        waveManager.onBulletHitBullet();
        if (beepMoves() || beepWaves() || beepWavesOnly()) mover.onBulletHitBullet(e);
        if (aimer != null && !HybridHooks.shieldDriving) aimer.onBulletHitBullet(e);
    }

    @Override
    public void onHitRobot(HitRobotEvent e) {
        super.onHitRobot(e);
        if (gs != null) gs.onHitRobot(e);
    }

    @Override
    public void onSkippedTurn(SkippedTurnEvent e) {
        super.onSkippedTurn(e);
        if (gs != null) gs.updateWithoutScan();
    }

    @Override
    public void onDeath(DeathEvent e) {
        super.onDeath(e);
        hasDied = true;
        if (gs != null && !hasWon) gs.onRoundEnd(false);
    }
}
