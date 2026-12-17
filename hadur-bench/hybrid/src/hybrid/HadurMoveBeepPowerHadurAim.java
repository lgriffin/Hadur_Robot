package hybrid;

/** Bench-only pairing arm: Hadur's movement and aim with BeepBoop 2.0's bullet power (its wave bookkeeping runs, no surf). */
public class HadurMoveBeepPowerHadurAim extends HybridBase {
    @Override
    protected boolean beepMoves() {
        return false;
    }

    @Override
    protected boolean beepWavesOnly() {
        return true;
    }

    @Override
    protected boolean beepPowerForHadurGun() {
        return true;
    }

    @Override
    protected boolean beepAims() {
        return false;
    }
}
