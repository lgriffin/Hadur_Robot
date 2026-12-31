/*
 * Hadak. Copyright (c) 2026 Leigh Griffin. Released under RWPCL 1.1, see LICENSE.
 * Written for this project from its specification and published algorithms; see docs/hadak/PROVENANCE.md.
 */
package hadak.bench;

import java.io.PrintStream;

/**
 * The dependency-free check: runs with plain {@code java}, on hosts that cannot reach Maven Central.
 * Stage K0 ships it empty; stage K1 fills it with the seeded comparison of every search against the oracle.
 */
public final class SelfCheck {
    private SelfCheck() { }

    /** Runs every check for a seed; returns the number of failures. */
    public static int run(long seed, PrintStream out) {
        int checks = 0;
        int failures = 0;
        out.println("hadak self-check: seed " + seed + ", " + checks + " checks, " + failures + " failures");
        return failures;
    }

    public static void main(String[] args) {
        long seed = args.length > 0 ? Long.parseLong(args[0]) : 1L;
        System.exit(run(seed, System.out) == 0 ? 0 : 1);
    }
}
