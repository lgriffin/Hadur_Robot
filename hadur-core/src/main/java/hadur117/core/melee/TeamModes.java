package hadur117.core.melee;

import hadur117.core.world.EnemyInfo;
import java.util.Collections;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * T7, the team's mode table (TMODE-1): which team movement modes HadurTeam plays against
 * each opposing team, as the 1v1 mode table picks a mode per opponent.
 *
 * <p>The table is keyed by an opposing member's class ({@link #key}): a team's members
 * share their team's entry, and a team of two classes has an entry for each. A team the
 * table does not name plays every mode forced on ({@code FORCE_...}; MATEFIRE and HUNT in the
 * shipped build), so an ablation build plays a mode against the whole field and one bench of it
 * scores that mode against every team. The modes act only while Hadur has a living teammate:
 * off a team, or as the last member alive, the controller never asks.</p>
 */
public final class TeamModes {

    /** A team movement mode. */
    public enum Mode {
        /** TMODE-3: a member near two or more enemies is drawn to a teammate; a free one to a ganged teammate. */
        GANG,
        /** TMODE-67: a member with two or more enemies inside 250 px steps 220 px away from them instead of closing on a teammate (Polylunar). */
        BREAK,
        /** TMODE-4: against the last enemy, with energy to spare, close in. */
        FINISH,
        /** TMODE-9: the teammates' bullets in flight count as danger, as an enemy's do (CombatTeam). */
        MATEFIRE,
        /** TMODE-13: packs of two or three assigned per enemy, each member at a fixed 350 px round its prey (NightmareTeam). */
        HUNT,
        /**
         * TMODE-20: shot ownership, for a team whose code shoots its closest enemy: a shot makes
         * virtual bullets only for the member it was aimed at (MMOVE-9's nearest rule). Only
         * through the table.
         */
        OWN,
        /** TMODE-21: the team aims only head-on: one head-on virtual bullet per shot. Only through the table. */
        HEADON,
        /** TMODE-22: the team aims only linear: one linear virtual bullet per shot. Only through the table. */
        LINEAR,
        /** TMODE-25: each candidate's drive is checked tick by tick against the teammates' bullets in flight (Firestarter). */
        PATH,
        /**
         * TMODE-27: Ogi's dodge as one piece ({@link TeamDodge}): shot profiles from aim experts
         * weighted per enemy class, driven through on the safest candidates. It stands in for
         * the virtual bullets while it plays.
         */
        DODGE,
        /**
         * TMODE-33, the team brain after Ogi's design, in our own code ({@link TeamConcord}): the
         * whole team plays one picture instead of switches laid on the free-for-all movement. Its
         * enemy risk counts every robot, teammates included, between an enemy and the point; it
         * plays FINISH, and a GANG that turns itself on once the battle shows ganging; the gun
         * pools its situations by enemy class and fires lighter unless close or reading that
         * class well.
         */
        CONCORD,
        /**
         * TMODE-42: HUNT's place is {@link TeamRisk#HUNT_CLOSE} px from the prey, not 350. On
         * every team since pc-team-close (PR #696): +0.56 ± 0.42 APS over 45 teams at 12 seeds,
         * GrofGroup +5.2 ± 2.6 the one team clear on its own; own-member bullet hits +4.2 ± 1.7 a
         * battle, accepted. Off through {@link #FORCE_CLOSE} (ablation tmnoclose).
         */
        CLOSE,
        /**
         * TMODE-45, close quarters: while an armed enemy is inside
         * {@link MinimumRiskMovement#QUARTERS_RANGE} px and closing, it no longer caps the
         * member's ring, a destination inside {@link MinimumRiskMovement#QUARTERS_KEEP} px of it
         * pays, and a sharp turn is driven at full speed. Only through the table, per team:
         * NightmareTeam since pc-team-quarters (PR #759). On every team through {@link #FORCE_QUARTERS}
         * (ablation tmquarters).
         */
        QUARTERS,
        /**
         * TMODE-69, opening hold: HUNT's place is {@link TeamRisk#HOLD_RADIUS} px from the prey for the first
         * {@link TeamRisk#HOLD_TICKS} ticks of a round, then the usual place. Off in the shipped build (ablation tmhold).
         */
        HOLD,
        /**
         * TMODE-70, opening spread: members that share a prey sit {@link TeamRisk#OPEN_SPREAD} apart round it, not
         * {@link TeamRisk#PACK_SPREAD}, for the first {@link TeamRisk#HOLD_TICKS} ticks of a round. Off in the shipped build (ablation tmspread).
         */
        SPREAD,
        /**
         * TMODE-71, opening focus: for the first {@link TeamRisk#HOLD_TICKS} ticks of a round every member takes the same
         * prey (HUNT's crowd factor is off), then the usual groups of two or three. Off in the shipped build (ablation tmfocus).
         */
        FOCUS,
        /**
         * TMODE-47, last enemy: with one enemy left and a teammate alive the members keep the
         * melee role (spacing, teammates' bullets, PATH, DODGE) instead of each handing over to
         * the duel, and close on it to {@link TeamRisk#FINISH_FLOOR}. The last member alone still
         * duels. On every team since pc-team-guard (PR #790): +0.41 ± 0.44 APS over 45 teams at
         * 12 seeds, own-member bullet hits down from 86 to 50 a battle. Off through
         * {@link #FORCE_LAST} (ablation tmnolast).
         */
        LAST,
        /**
         * TMODE-49, momentum: each candidate's drive through the shot profiles and the teammates'
         * bullets is simulated with the engine's rules from the member's real heading and velocity
         * (turn rate, deceleration 2, acceleration 1, backwards when shorter), not from a standstill
         * pointed at the spot. Our own design after the 2026-11-15 read of OgiTeam, whose wave check
         * drives the robot's real physics. On every team since pc-team-momentum (PR #826): +0.44 ±
         * 0.43 APS over 45 teams at 12 fresh seeds. Off through {@link #FORCE_MOMENTUM} (ablation
         * tmnomomentum).
         */
        MOMENTUM,
        /**
         * TMODE-59, tight pack: HUNT's pull to its place is {@link TeamRisk#HUNT_TIGHT_PULL}, not
         * {@link TeamRisk#HUNT_PULL}, so the members reach and hold their place round the prey and
         * fire from it instead of from across the field. Only through the table, per team: the
         * five teams that held on 12 fresh cloud seeds each (OgiTeam, ShadowTeam, Xmen, AlephTeam,
         * DemoniacNimrods), and ArmyOfShiz since pc-team-pack3. Means nothing without HUNT, and
         * nothing where {@link #TIGHT_ON} is off.
         */
        TIGHT,
        /**
         * TMODE-60, near place: HUNT's place is {@link TeamRisk#HUNT_NEAR} px from the prey, nearer
         * than CLOSE's, for a team whose guns gain little at that range while ours gain much. Only
         * through the table, per team (DemoniacNimrods). Means nothing without HUNT.
         */
        NEAR,
        /**
         * TMODE-80, opening power: for the first {@link #OPEN_POWER_TICKS} ticks of a round the member's
         * fire power is at least {@link #OPEN_POWER}. Only through the table and only where {@link #OPEN_POWER_ON}
         * is set (ablation tmopenpow): AlephTeam, CombatTeam and ShadowTeam, whose early shots are heavier than ours.
         */
        OPENPOW,
        /**
         * TMODE-81, the pooled guess-factor gun ({@link TeamGfGun}): each member aims at the field gun's target by
         * a guess-factor memory of all five members' shots, each shot's view carried in its report. Only through the
         * table and only where {@link #POOL_GF_ON} is set (ablation tmpoolgf): OgiTeam, +5.89 ± 3.70 share points v
         * master and +7.46 ± 3.71 v its copy on 16 fresh cloud seeds; it cost CombatTeam, ShadowTeam and
         * FirestarterTeam 6-8 points, so no other team carries it.
         */
        POOLGF,
        /**
         * TMODE-82, pause pulse: the member's drive is held to {@link #PAUSE_CAP} px a tick for the first
         * {@link #PAUSE_TICKS} ticks of every {@link #PAUSE_PERIOD}. Only through the table and only where
         * {@link #PAUSE_ON} is set (ablation tmpause): OgiTeam, whose shots hit a slow member less often.
         */
        PAUSE,
        /**
         * TMODE-83, slow candidates: the team dodge prices each of its candidate drives a second time at a
         * speed held to {@link #SLOW_CAP}, the wave damage scaled by {@link #SLOW_DAMAGE}, and drives slowly
         * when that variant scores lowest. Only through the table and only where {@link #SLOW_ON} is set
         * (ablation tmslow): OgiTeam. Means nothing without DODGE and MOMENTUM.
         */
        SLOW,
        /**
         * TMODE-85, heavy damage weight: the team dodge's score weighs the waves' damage {@link #HEAVY_K} times its
         * risk scale instead of 3. Only through the table and only where {@link #HEAVY_ON} is set (ablation tmheavy):
         * the five leading teams.
         */
        HEAVY
    }

    /** TMODE-85: the heavy damage weight is laid on the table's five leading teams; off in the shipped build. */
    public static final boolean HEAVY_ON = false;
    /** TMODE-85: the damage weight of the team dodge's score under HEAVY (the shipped weight is 3). */
    public static final double HEAVY_K = 6.0;

    /** TMODE-83: the slow candidates are laid on the table's OgiTeam entry; off in the shipped build. */
    public static final boolean SLOW_ON = false;
    /** TMODE-83: the speed limit of a slow candidate drive. */
    public static final double SLOW_CAP = 2.0;
    /** TMODE-83: the share of wave damage a slow candidate is priced at (OgiTeam hit a slow member 0.68 to 0.98 against 1.35 a shot). */
    public static final double SLOW_DAMAGE = 0.7;

    /** TMODE-82: the pause pulse is laid on the table's OgiTeam entry; off in the shipped build. */
    public static final boolean PAUSE_ON = false;
    /** TMODE-82: the speed limit while a pause holds. */
    public static final double PAUSE_CAP = 2.0;
    /** TMODE-82: ticks of each period the pause holds. */
    public static final long PAUSE_TICKS = 6;
    /** TMODE-82: the length of the pause cycle in ticks. */
    public static final long PAUSE_PERIOD = 16;

    /** TMODE-82: the drive's speed limit this tick under PAUSE, or 0 for none. */
    static double speedCap(Set<Mode> modes, long time) {
        return modes.contains(Mode.PAUSE) && time % PAUSE_PERIOD < PAUSE_TICKS ? PAUSE_CAP : 0;
    }

    /** TMODE-81: the pooled guess-factor gun is laid on the table's OgiTeam entry; on in the shipped build (ablation tmnopoolgf turns it off). */
    public static final boolean POOL_GF_ON = true;

    /** TMODE-80: the opening-power floor is laid on the table's Aleph, Combat and Shadow entries; off in the shipped build. */
    public static final boolean OPEN_POWER_ON = false;
    /** TMODE-80: the opening-power floor on the table's Aleph entry alone; off in the shipped build (ablation tmopenaleph). */
    public static final boolean OPEN_POWER_ALEPH_ON = false;
    /** TMODE-80: the power floor of the opening. */
    public static final double OPEN_POWER = 2.3;
    /** TMODE-80: ticks of a round the opening-power floor holds. */
    public static final long OPEN_POWER_TICKS = 300;

    /**
     * Ablation switches: the mode for every team the table does not name. MATEFIRE is on in
     * the shipped build since team step C (TMODE-12): with WEAVE-9's narrow lane, teammates'
     * bullets fly near more often, and the pair benched +2.9 share points against 3.16.
     */
    public static final boolean FORCE_MATEFIRE = true;
    public static final boolean FORCE_HUNT = true;
    public static final boolean FORCE_PATH = true;
    public static final boolean FORCE_DODGE = true;
    public static final boolean FORCE_CONCORD = true;
    /** TMODE-42: CLOSE on every team, as pc-team-close measured it (PR #696). */
    public static final boolean FORCE_CLOSE = true;
    /** TMODE-45: QUARTERS on every team; off in the shipped build (ablation tmquarters turns it on). */
    public static final boolean FORCE_QUARTERS = false;
    /** TMODE-47: LAST on every team, as pc-team-guard measured it (PR #790). */
    public static final boolean FORCE_LAST = true;

    /**
     * TMODE-67: the last member of a team, alone against the last enemy, plays the 1v1 config line of that
     * enemy's robot (ablation tmend turns it on). Off in the shipped build; duel and melee never read it.
     */
    public static final boolean FORCE_END_LINES = false;
    /**
     * TMODE-75: the team dodge writes one {@code PR} record for every shot it profiles (ablation tmprof turns it on), for the
     * forensic read of each hit on a member against what the dodge priced. Off in the shipped build; changes no play.
     */
    public static final boolean LOG_PROFILES = false;
    /**
     * TMODE-78, droid first: HUNT's prey cost of NightmareTeam's droid is a quarter of an enemy's ({@link TeamRisk#DROID_PREY_COST}),
     * so the members hunt it until it is dead and then play the usual packs. Off in the shipped build (ablation tmdroid).
     */
    public static final boolean DROID_FIRST = false;
    /**
     * TMODE-79: the team dodge prices each candidate drive against the waves that arrive within
     * {@link MinimumRiskMovement#TEAM_WAVE_TICKS} (60) ticks, not {@link MinimumRiskMovement#WAVE_TICKS} (30). Off in the shipped
     * build (ablation tmlook turns it on).
     */
    public static final boolean LOOK_AHEAD = false;

    /**
     * TMODE-76: against the {@link #CALIBRATED} classes the team dodge prices a shot with half its aims' weight spread evenly
     * over them, a kernel as wide as the robot and the rest thickest at head-on. On in the shipped build, as pc-team-calib measured it
     * (+0.19 +- 0.13 APS over the 47 teams); ablation tmcalib is now a no-op.
     */
    public static final boolean CALIB_ON = true;
    /** TMODE-49: MOMENTUM on every team, as pc-team-momentum measured it (PR #826). */
    public static final boolean FORCE_MOMENTUM = true;

    /** TMODE-59: whether TIGHT in a table entry plays; on as pc-team-tight measured it (PR #1016; ablation tmnotight turns it off). */
    public static final boolean TIGHT_ON = true;

    /**
     * TMODE-50: the fitted enemy aims ({@link #FITTED}) join the dodge's profile. On since pc-team-fitted
     * (PR #865: +0.32 +- 0.10 APS over 46 pairings at 24 fresh seeds); ablation tmnofitted turns it off.
     */
    public static final boolean FORCE_FITTED = true;
    /** TMODE-52: the dodge drives {@link TeamDodge#CLOSE_RERANK} candidates while a wave is close; on since PR #919 (ablation tmnocloserr turns it off). */
    public static final boolean FORCE_CLOSERERANK = true;

    /**
     * TMODE-50: one enemy class's gun, read from its code and fitted on bench bullet logs: it fires at
     * bearing(source, P) + f(d) asin(v_lat / s), P and v_lat the member's position and lateral velocity
     * {@code lag} ticks before the shot's fire tick, s {@code speed} (0: the bullet's own speed) and
     * f(d) = {@code a} + {@code b} d / 1200. The aim takes {@code share} of the shot's profile.
     */
    static final class FittedAim {
        final int lag;
        final double speed, a, b, share;

        FittedAim(int lag, double speed, double a, double b, double share) {
            this.lag = lag;
            this.speed = speed;
            this.a = a;
            this.b = b;
            this.share = share;
        }
    }

    /** TMODE-50: opposing member class to its fitted aim. */
    static final Map<String, FittedAim> FITTED = fittedAims();

    private static Map<String, FittedAim> fittedAims() {
        Map<String, FittedAim> t = new HashMap<>();
        // Cloud mirror of 3.23 against OgiTeam (2026-11-16, 2 seeds from 22200, OgiTeam's battles): the aim that
        // explains most of each team's shots within half a bot width, beside a 0.25 rad null control.
        // Shiz: head-on at the spot 6 ticks back (its spinning radar), 70% of shots (null 4%, head-on now 33%).
        t.put("kawigi.micro.Shiz", new FittedAim(6, 0, 0.0, 0.0, 0.65));
        // GrofGroupMember: its nano lead atan2(v cos, 14 + sin), linear at 15 px a tick, 2 back: 60% (linear now 25%).
        t.put("gh.nano.GrofGroupMember", new FittedAim(2, 15, 1.0, 0.0, 0.6));
        // DoctorBobTeam: linear at the bullet's speed, 2 back: 67% (linear now 49%).
        t.put("radnor.DoctorBobTeam", new FittedAim(2, 0, 1.0, 0.0, 0.65));
        // HOFMember: linear at 13 px a tick scaled by (1 - d / 1200), 5 back: 51% (linear now 12%).
        t.put("rz.HOFMember", new FittedAim(5, 13, 1.0, -1.0, 0.45));
        // TMNR: head-on 3 back: 54% (head-on now 46%).
        for (String m : new String[] {"Donatello", "Giovanni", "Leonardo", "Michelangelo", "Raphael"}) {
            t.put("tmnr." + m, new FittedAim(3, 0, 0.0, 0.0, 0.45));
        }
        // Polylunar: linear at the bullet's speed, 2 back: 77% (null 36% at its close range; linear now 66%).
        for (String m : new String[] {"Luna", "Phobos", "Io", "Europa", "Charon"}) {
            t.put("ags.polylunar." + m, new FittedAim(2, 0, 1.0, 0.0, 0.6));
        }
        // Read-across (3.23 alone, 1 seed from 22400): TroodonPack head-on 5 back explains 80% (control 4%, head-on now
        // 39%); FourProphetsAndADiscliple linear at 13 px at the fire tick 62% (5%; linear now 34%).
        t.put("myl.micro.Troodon", new FittedAim(5, 0, 0.0, 0.0, 0.7));
        t.put("myl.micro.TroodonDroid", new FittedAim(5, 0, 0.0, 0.0, 0.7));
        t.put("jeremyreeder.collective.Prophet", new FittedAim(0, 13, 1.0, 0.0, 0.6));
        t.put("jeremyreeder.collective.Disciple", new FittedAim(0, 13, 1.0, 0.0, 0.6));
        // pc-team-formula (BENCH-561), 48 fresh seeds a team: fitted aims for the four formula-gun teams whose classes had none
        // (the fit explains NightmareTeam 57% of shots, ImpactTeam 74%, TeamDeathTeam 75%, ConceptATeam 90%), with DODGE on for
        // the Nightmare droid and Impact below: +0.11 +- 0.05 APS over the 47 teams, low end above zero.
        t.put("ustimaw.Nightmare", new FittedAim(2, 0, 1.0, 0.0, 0.5));
        t.put("ustimaw.NigitmareDroid", new FittedAim(2, 0, 1.0, 0.0, 0.5));
        t.put("mn.nano.perceptual.Impact", new FittedAim(1, 0, 1.0, 0.0, 0.6));
        t.put("amz.TeamDeath", new FittedAim(1, 17, 1.0, 0.0, 0.6));
        t.put("lxx.ConceptA", new FittedAim(6, 0, 0.0, 0.0, 0.7));
        return Collections.unmodifiableMap(t);
    }

    /** TMODE-76: the member classes of the six learner teams whose hits the dodge had an aim near but priced low. */
    static final Set<String> CALIBRATED = Set.of("cz.libors.Ogi", "mn.Combat", "abc.Shadow", "cb.fire.Firestarter",
        "rz.Aleph", "florent.XSeries.X2");

    /** TMODE-76: whether {@code shooter}'s shots take the calibrated profile. */
    static boolean calibrated(String shooter) {
        return CALIB_ON && CALIBRATED.contains(key(shooter));
    }

    /** TMODE-50: the fitted aim of {@code shooter}'s class, or null (none, or FITTED off). */
    static FittedAim fitted(String shooter) {
        return FORCE_FITTED ? FITTED.get(key(shooter)) : null;
    }

    /** TMODE-80: the power floor while OPENPOW plays and the round is young, or 0. */
    static double openingFloor(Set<Mode> modes, long time) {
        return modes.contains(Mode.OPENPOW) && time < OPEN_POWER_TICKS ? OPEN_POWER : 0;
    }

    /** No modes: today's team movement. */
    public static final Set<Mode> NONE = Collections.unmodifiableSet(EnumSet.noneOf(Mode.class));

    /** The modes for teams the table does not name. */
    static final Set<Mode> DEFAULT = of(
        FORCE_MATEFIRE ? Mode.MATEFIRE : null, FORCE_HUNT ? Mode.HUNT : null, FORCE_PATH ? Mode.PATH : null,
        FORCE_DODGE ? Mode.DODGE : null, FORCE_CONCORD ? Mode.CONCORD : null, FORCE_CLOSE ? Mode.CLOSE : null,
        FORCE_QUARTERS ? Mode.QUARTERS : null, FORCE_LAST ? Mode.LAST : null,
        FORCE_MOMENTUM ? Mode.MOMENTUM : null);

    /** Opposing member class to its team's modes; filled from the per-team screens. */
    static final Map<String, Set<Mode>> TABLE = table();

    private TeamModes() {
    }

    /** The set of {@code modes}, nulls left out; the table's entries are written with it. */
    static Set<Mode> of(Mode... modes) {
        EnumSet<Mode> s = EnumSet.noneOf(Mode.class);
        for (Mode m : modes) {
            if (m != null) s.add(m);
        }
        return Collections.unmodifiableSet(s);
    }

    private static Map<String, Set<Mode>> table() {
        Map<String, Set<Mode>> t = new HashMap<>();
        // Every entry plays CONCORD on top (TMODE-34), as pc-team-concord measured it (PR #494),
        // but the four teams it lost to (TMODE-35), CLOSE (TMODE-42) since pc-team-close (PR #696),
        // LAST (TMODE-47) since pc-team-guard (PR #790), and MOMENTUM (TMODE-49) since pc-team-momentum (PR #826).
        // pc-team-counters (PR #370), 16 fresh seeds: TroodonPack +4.7 ± 3.8, GrofGroup +2.5 ± 3.0.
        t.put("gh.nano.GrofGroupMember", of(Mode.MATEFIRE, Mode.HUNT, Mode.OWN, Mode.LINEAR, Mode.PATH, Mode.DODGE, Mode.CONCORD, Mode.CLOSE, Mode.LAST, Mode.MOMENTUM));
        t.put("myl.micro.Troodon", of(Mode.MATEFIRE, Mode.HUNT, Mode.OWN, Mode.HEADON, Mode.PATH, Mode.DODGE, Mode.CONCORD, Mode.CLOSE, Mode.LAST, Mode.MOMENTUM));
        t.put("myl.micro.TroodonDroid", of(Mode.MATEFIRE, Mode.HUNT, Mode.OWN, Mode.HEADON, Mode.PATH, Mode.DODGE, Mode.CONCORD, Mode.CLOSE, Mode.LAST, Mode.MOMENTUM));
        // pc-team-nododge (PR #465), 24 fresh seeds: DODGE off, NightmareTeam +3.9 ± 3.2, ImpactTeam +3.1 ± 1.4.
        // pc-team-noconcord (PR #538), 24 fresh seeds: CONCORD off too (TMODE-35), NightmareTeam +2.4 ± 4.3.
        // pc-team-quarters (PR #759): QUARTERS (TMODE-45), NightmareTeam +4.0 ± 3.2 on 24 seeds and +4.3 ± 3.7 on
        // 16 fresh ones, aimed damage from under 150 px down 25%; the other four teams screened did not move.
        // pc-team-nmdodge (PR #1030), 48 fresh seeds with the tight pack on: DODGE back against the Nightmare class,
        // NightmareTeam +3.1 ± 1.9 (+2.5 ± 2.1 after the A/A), rounds won 442 to 496 of 576.
        // pc-team-pack4 (PR #1042), 24 fresh seeds, +0.12 ± 0.10 APS over the four teams (+1.3 ± 1.0 score share points
        // pooled): NEAR (TMODE-60) against the Nightmare class, +1.4 ± 2.7 there and +3.3 ± 1.7 on 48 cloud seeds;
        // QUARTERS against ImpactTeam, +0.9 ± 1.6.
        t.put("ustimaw.Nightmare", of(Mode.MATEFIRE, Mode.HUNT, Mode.NEAR, Mode.PATH, Mode.DODGE, Mode.CLOSE, Mode.QUARTERS, Mode.LAST, Mode.MOMENTUM));
        t.put("ustimaw.NigitmareDroid", of(Mode.MATEFIRE, Mode.HUNT, Mode.NEAR, Mode.PATH, Mode.DODGE, Mode.CLOSE, Mode.QUARTERS, Mode.LAST, Mode.MOMENTUM));
        t.put("mn.nano.perceptual.Impact", of(Mode.MATEFIRE, Mode.HUNT, Mode.PATH, Mode.DODGE, Mode.CONCORD, Mode.CLOSE, Mode.QUARTERS, Mode.LAST, Mode.MOMENTUM));
        // pc-team-pack4 (PR #1042): the default modes with QUARTERS against Polylunar, +1.6 ± 2.6 on 24 seeds and
        // +3.3 ± 1.8 on 48 cloud seeds, and against TeamDeathTeam, +1.4 ± 1.2 (+1.3 ± 1.3 after the A/A).
        t.put("ags.polylunar.Charon", of(Mode.GANG, Mode.BREAK, Mode.MATEFIRE, Mode.HUNT, Mode.PATH, Mode.DODGE, Mode.CONCORD, Mode.CLOSE, Mode.QUARTERS, Mode.LAST, Mode.MOMENTUM));
        t.put("ags.polylunar.Europa", of(Mode.GANG, Mode.BREAK, Mode.MATEFIRE, Mode.HUNT, Mode.PATH, Mode.DODGE, Mode.CONCORD, Mode.CLOSE, Mode.QUARTERS, Mode.LAST, Mode.MOMENTUM));
        t.put("ags.polylunar.Io", of(Mode.GANG, Mode.BREAK, Mode.MATEFIRE, Mode.HUNT, Mode.PATH, Mode.DODGE, Mode.CONCORD, Mode.CLOSE, Mode.QUARTERS, Mode.LAST, Mode.MOMENTUM));
        t.put("ags.polylunar.Luna", of(Mode.GANG, Mode.BREAK, Mode.MATEFIRE, Mode.HUNT, Mode.PATH, Mode.DODGE, Mode.CONCORD, Mode.CLOSE, Mode.QUARTERS, Mode.LAST, Mode.MOMENTUM));
        t.put("ags.polylunar.Phobos", of(Mode.GANG, Mode.BREAK, Mode.MATEFIRE, Mode.HUNT, Mode.PATH, Mode.DODGE, Mode.CONCORD, Mode.CLOSE, Mode.QUARTERS, Mode.LAST, Mode.MOMENTUM));
        t.put("amz.TeamDeath", of(Mode.MATEFIRE, Mode.HUNT, Mode.PATH, Mode.DODGE, Mode.CONCORD, Mode.CLOSE, Mode.QUARTERS, Mode.LAST, Mode.MOMENTUM));
        // pc-team-noconcord (PR #538), 24 fresh seeds: CONCORD off (TMODE-35), OgiTeam +4.2 ± 3.0,
        // CombatTeam +2.6 ± 3.8, FirestarterTeam +1.7 ± 3.3; +0.24 ± 0.16 APS with NightmareTeam.
        t.put("cz.libors.Ogi", of(Mode.MATEFIRE, Mode.HUNT, Mode.TIGHT, Mode.PATH, Mode.DODGE, Mode.CLOSE, Mode.LAST, Mode.MOMENTUM));
        // CombatTeam plays CONCORD again with the tight pack on: +4.6 ± 2.1 on 36 cloud seeds, rounds won 98 to 121 of 288
        // on pc-team-pack3 (PR #1033).
        t.put("mn.Combat", of(Mode.MATEFIRE, Mode.HUNT, Mode.PATH, Mode.DODGE, Mode.CONCORD, Mode.CLOSE, Mode.LAST, Mode.MOMENTUM));
        // pc-team-pack5 (PR #1087): FirestarterTeam joins the tight pack, +6.0 ± 2.1 on 48 seeds (+6.5 ± 2.5 after the A/A).
        t.put("cb.fire.Firestarter", of(Mode.MATEFIRE, Mode.HUNT, Mode.TIGHT, Mode.PATH, Mode.DODGE, Mode.CLOSE, Mode.LAST, Mode.MOMENTUM));
        // TMODE-59, tight pack: the default modes with TIGHT, written out as the bench's table reader needs, for the teams it held against on 12 fresh
        // cloud seeds each beside the same box's baseline (score share points): ShadowTeam +12.1 ± 4.2,
        // Xmen +9.3 ± 4.7, AlephTeam +6.2 ± 5.5, DemoniacNimrods +5.6 ± 4.4; OgiTeam above +7.4 ± 5.7.
        t.put("abc.Shadow", of(Mode.MATEFIRE, Mode.HUNT, Mode.TIGHT, Mode.PATH, Mode.DODGE, Mode.CONCORD, Mode.CLOSE, Mode.LAST, Mode.MOMENTUM));
        t.put("florent.XSeries.X2", of(Mode.MATEFIRE, Mode.HUNT, Mode.TIGHT, Mode.PATH, Mode.DODGE, Mode.CONCORD, Mode.CLOSE, Mode.LAST, Mode.MOMENTUM));
        t.put("rz.Aleph", of(Mode.MATEFIRE, Mode.HUNT, Mode.TIGHT, Mode.PATH, Mode.DODGE, Mode.CONCORD, Mode.CLOSE, Mode.LAST, Mode.MOMENTUM));
        // TMODE-60, near place: DemoniacNimrods with the tight pull, +3.3 ± 1.9 on pc-team-pack3 (PR #1033, 24 seeds; +3.4 ± 2.1
        // after the A/A), +3.5 ± 2.2 on 24 cloud seeds.
        t.put("cx.mini.Nimrod", of(Mode.MATEFIRE, Mode.HUNT, Mode.TIGHT, Mode.NEAR, Mode.PATH, Mode.DODGE, Mode.CONCORD, Mode.CLOSE, Mode.LAST, Mode.MOMENTUM));
        // pc-team-pack3 (PR #1033): ArmyOfShiz joins the tight pack, +2.6 ± 1.2 on 24 seeds (+2.6 ± 1.3 after the A/A).
        t.put("kawigi.micro.Shiz", of(Mode.MATEFIRE, Mode.HUNT, Mode.TIGHT, Mode.PATH, Mode.DODGE, Mode.CONCORD, Mode.CLOSE, Mode.LAST, Mode.MOMENTUM));
        if (HEAVY_ON) {
            for (String k : new String[] {"cz.libors.Ogi", "mn.Combat", "abc.Shadow", "cb.fire.Firestarter", "rz.Aleph"}) {
                EnumSet<Mode> m = EnumSet.copyOf(t.get(k));
                m.add(Mode.HEAVY);
                t.put(k, Collections.unmodifiableSet(m));
            }
        }
        if (SLOW_ON) {
            EnumSet<Mode> m = EnumSet.copyOf(t.get("cz.libors.Ogi"));
            m.add(Mode.SLOW);
            t.put("cz.libors.Ogi", Collections.unmodifiableSet(m));
        }
        if (PAUSE_ON) {
            EnumSet<Mode> m = EnumSet.copyOf(t.get("cz.libors.Ogi"));
            m.add(Mode.PAUSE);
            t.put("cz.libors.Ogi", Collections.unmodifiableSet(m));
        }
        if (OPEN_POWER_ON || OPEN_POWER_ALEPH_ON) {
            for (String k : OPEN_POWER_ON ? new String[] {"mn.Combat", "abc.Shadow", "rz.Aleph"} : new String[] {"rz.Aleph"}) {
                EnumSet<Mode> m = EnumSet.copyOf(t.get(k));
                m.add(Mode.OPENPOW);
                t.put(k, Collections.unmodifiableSet(m));
            }
        }
        if (POOL_GF_ON) {
            EnumSet<Mode> m = EnumSet.copyOf(t.get("cz.libors.Ogi"));
            m.add(Mode.POOLGF);
            t.put("cz.libors.Ogi", Collections.unmodifiableSet(m));
        }
        return Collections.unmodifiableMap(t);
    }

    /**
     * A member's class: its name without the engine's trailing " (n)" duplicate markers or
     * the version after the first space, as {@code "cz.libors.Ogi 1.0 (2)"} to
     * {@code "cz.libors.Ogi"}.
     */
    static String key(String name) {
        String s = name.trim();
        while (s.endsWith(")")) {
            int open = s.lastIndexOf(" (");
            if (open < 0 || open + 2 >= s.length() - 1) break;
            boolean digits = true;
            for (int i = open + 2; i < s.length() - 1; i++) digits &= Character.isDigit(s.charAt(i));
            if (!digits) break;
            s = s.substring(0, open).trim();
        }
        int space = s.indexOf(' ');
        return space < 0 ? s : s.substring(0, space);
    }

    /** TMODE-20: whether a shot counts only for the member it was aimed at (MMOVE-9's nearest rule). */
    static boolean owns(Set<Mode> modes) {
        return modes.contains(Mode.OWN);
    }

    /** TMODE-21, TMODE-22: the one aim the team's shots make a virtual bullet on, or null for both. */
    static VirtualBullet.Aim onlyAim(Set<Mode> modes) {
        if (modes.contains(Mode.HEADON)) return VirtualBullet.Aim.HEAD_ON;
        if (modes.contains(Mode.LINEAR)) return VirtualBullet.Aim.LINEAR;
        return null;
    }

    /** The modes against {@code enemies}: the first one the table names, else the default. */
    public static Set<Mode> against(List<EnemyInfo> enemies) {
        return against(enemies, TABLE, DEFAULT);
    }

    static Set<Mode> against(List<EnemyInfo> enemies, Map<String, Set<Mode>> table, Set<Mode> fallback) {
        for (EnemyInfo e : enemies) {
            Set<Mode> m = table.get(key(e.name));
            if (m != null) return m;
        }
        return fallback;
    }
}
