package hybrid;

/**
 * Hybrid 2 with only BeepBoop's enemy-wave bookkeeping run each tick (no surf), so its enemy hit rate
 * counts misses and its power selector reads the same hit rate as in BeepBoop. Bench only.
 */
public class HadurMoveBeepGunV extends HybridBase {
    @Override
    protected boolean beepMoves() {
        return false;
    }

    @Override
    protected boolean beepWavesOnly() {
        return true;
    }
}
