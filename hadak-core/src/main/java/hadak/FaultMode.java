/*
 * Hadak. Copyright (c) 2026 Leigh Griffin. Released under RWPCL 1.1, see LICENSE.
 * Written for this project from its specification and published algorithms; see docs/hadak/PROVENANCE.md.
 */
package hadak;

/** What a store does when it is handed something it must refuse. */
public enum FaultMode {
    /** Count the fault and return a neutral result. An exception in a battle ends the round, so this is the robot's mode. */
    COUNT,
    /** Throw {@link IllegalArgumentException}. For tests. */
    THROW
}
