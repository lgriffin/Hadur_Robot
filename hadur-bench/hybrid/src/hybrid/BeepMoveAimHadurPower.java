package hybrid;

/** Bench-only pairing arm: BeepBoop 2.0's movement and aim, fired at the power Hadur's policy chose. */
public class BeepMoveAimHadurPower extends HybridBase {
    @Override
    protected boolean beepMoves() {
        return true;
    }

    @Override
    protected boolean beepAims() {
        return true;
    }

    @Override
    protected boolean hadurPowerForBeepGun() {
        return true;
    }
}
