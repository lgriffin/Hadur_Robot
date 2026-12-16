package hybrid;

/** Bench-only pairing-bisect arm; see hadur-bench/hybrid/README.md. */
public class HadurMoveBeepAimHadurPower extends HybridBase {
    @Override
    protected boolean beepMoves() {
        return false;
    }

    @Override
    protected boolean beepWavesOnly() {
        return true;
    }

    @Override
    protected boolean hadurPowerForBeepGun() {
        return true;
    }
}
