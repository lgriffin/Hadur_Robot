package hybrid;

import hadur117.core.HybridHooks;

/** Bench-only: BeepBoop's Aimer calls this on its selected power, so Hadur's power policy can replace it. */
public final class PowerHook {
    private PowerHook() {
    }

    /** True: BeepBoop's aim fires at the power Hadur's policy chose this scan. */
    public static volatile boolean useHadur;

    public static double power(double beepPower) {
        double h = HybridHooks.hadurPower;
        if (!useHadur || Double.isNaN(h)) return beepPower;
        return Math.max(0.1, Math.min(3.0, h));
    }
}
