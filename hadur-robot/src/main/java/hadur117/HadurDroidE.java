package hadur117;

import robocode.Droid;

/**
 * A Droid member of the team: the same Hadur with no radar of its own, aiming and dodging on its teammates' sightings, on 120 energy instead of 100. It adds no code of its own; the team file lists it beside {@link Hadur}.
 * Robocode keeps a robot's data in a folder per class; only {@code Hadur}, the leader, writes the
 * health record (SHELF-2).
 */
public class HadurDroidE extends Hadur implements Droid {}
