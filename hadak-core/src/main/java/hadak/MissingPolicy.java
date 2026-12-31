/*
 * Hadak. Copyright (c) 2026 Leigh Griffin. Released under RWPCL 1.1, see LICENSE.
 * Written for this project from its specification and published algorithms; see docs/hadak/PROVENANCE.md.
 */
package hadak;

/** What a store does with a coordinate that is not a number. */
public enum MissingPolicy {
    /** A sample with a NaN or infinite coordinate is refused, and a fault counted. */
    REJECT,
    /**
     * A NaN coordinate is accepted and adds nothing to the distance on that axis, whichever side of the
     * comparison it is on: a sample's, or the query's. Infinite coordinates are still refused.
     */
    SKIP_AXIS
}
