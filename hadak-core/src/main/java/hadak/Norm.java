/*
 * Hadak. Copyright (c) 2026 Leigh Griffin. Released under RWPCL 1.1, see LICENSE.
 * Written for this project from its specification and published algorithms; see docs/hadak/PROVENANCE.md.
 */
package hadak;

/** The distance form. Both sum, in axis order, one term for each axis. */
public enum Norm {
    /** The sum of (scale times difference) squared. */
    SQUARED,
    /** The sum of scale times the absolute difference. */
    CITY_BLOCK
}
