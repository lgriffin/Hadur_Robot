package hybrid;

/**
 * Hybrid 2 with BeepBoop's Mover also run each tick for its wave bookkeeping (body orders dropped).
 * Bench only. See hadur-bench/hybrid/README.md.
 */
public class HadurMoveBeepGunW extends HybridBase {
    @Override
    protected boolean beepMoves() {
        return false;
    }

    @Override
    protected boolean beepWaves() {
        return true;
    }
}
