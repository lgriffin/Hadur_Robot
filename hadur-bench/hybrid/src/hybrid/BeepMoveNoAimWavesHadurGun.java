package hybrid;

/**
 * Cost probe (bench only): BeepMoveHadurGun without BeepBoop's aim waves, so no shadows of Hadur's
 * bullets reach BeepBoop's surf. Used to see what the aim waves cost in skipped turns.
 */
public class BeepMoveNoAimWavesHadurGun extends HybridBase {
    @Override
    protected boolean beepMoves() {
        return true;
    }

    @Override
    protected boolean beepAimWaves() {
        return false;
    }
}
