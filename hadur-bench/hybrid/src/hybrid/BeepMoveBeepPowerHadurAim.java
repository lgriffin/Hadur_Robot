package hybrid;

/** Bench-only pairing-bisect arm; see hadur-bench/hybrid/README.md. */
public class BeepMoveBeepPowerHadurAim extends HybridBase {
    @Override
    protected boolean beepMoves() {
        return true;
    }

    @Override
    protected boolean beepPowerForHadurGun() {
        return true;
    }
}
