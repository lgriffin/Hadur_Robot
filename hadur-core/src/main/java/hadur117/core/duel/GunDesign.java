package hadur117.core.duel;

/** Duel-side switches for gun experiments; the gun package never reads them. All ship off. */
final class GunDesign {
    /**
     * GUN-9: the live gun verdict is the highest-rated candidate with no margin test (Diamond's
     * bestGun), in both power classes. The hybrid gun's gate is unchanged.
     */
    static final boolean FREE_GUN = false;

    /**
     * GUN-10: a gun's rating is its lifetime hits over shots, without GUN-1's 100-shot
     * half-life (Diamond's GunStats).
     */
    static final boolean UNDECAYED = false;

    private GunDesign() { }
}
