#!/usr/bin/env bash
# Build Hadur with one or more behaviours switched off, for a paired A/B against the release
# it came from (the live-loser follow-up, docs/bench/local/2026-10-07_live-loser-bisect.md).
#
#   ./build-ablation.sh [--ref REF] ABLATION[,ABLATION...]
#   ./build-ablation.sh ram2            # bisect/hadur117.Hadur_3.8.5nr.jar, "hadur117.Hadur 3.8.5nr" (hadur2 before the rename)
#   ./build-ablation.sh mir1            # ... 3.8.5nm
#   ./build-ablation.sh ram2,mir1       # ... 3.8.5nrnm
#   ./build-ablation.sh shield-all      # ... 3.8.5sa
#   ./build-ablation.sh silent          # ... no gun at all, for the movement lab (lab variants: silent,<x>)
#   ./build-ablation.sh silent,heat     # ... 3.13sihw: the lab's silent Hadur with the MOVE-11 heat wave
#
# Ablations (each a one-line edit of the duel, checked to apply exactly once):
#   g24   melee Stage 2: the field gun takes 24 situations an opponent off a team (MGUN-7's 12). Suffix g4.
#   pogi   MGUN-13: off a team with 3+ opponents and 20+ energy, Ogi's power: 1.92, and 3 within 200 px.
#          Suffix po. Ships on since BENCH-118, so on master po is the robot as it is.
#   ogi300  MGUN-16: MGUN-13's power 3 out to 300 px, not 200. Suffix ow.
#   tmconcord (team only) TMODE-33: the team brain after Ogi's design on every team. Suffix cn.
#   tmconcordm / tmconcordg: one part of it alone (movement cnm, gun cng);
#   tmconcordp: the gun's pooling alone, power as shipped (cnp).
#   The brain's shipped parts (TeamConcord): movement and gun on, group radar off, hunt kept.
#   tmnoconcord (team only) TMODE-34 off: CONCORD on no team, as before it shipped. Suffix ncn.
#   mhard  MGUN-29: off a team with 7+ opponents alive and 50+ energy, non-finisher shots fire 3 with no
#          lead cap. Off on master. Suffix hd.
#   mfloor3 / mfloor3l MGUN-50: off a team with exactly two opponents alive, a non-finisher shot is raised to power 1.5 / 1.0
#          (capped by the kill power and a sixth of own energy; 20+ energy). Off on master. Suffix fa / fb.
#   mswing MEND-7: the melee final duel's energy race plays for 150 (a melee last duel's prize), not 80. Off on master. Suffix mz.
#   msmooth MGUN-30: off a team with 2+ opponents, power 1300 / closest robot's distance (max 3), capped by
#          own energy / 6, / 15 beyond 325 px, and the strongest opponent's energy. Off on master. Suffix smp.
#   mcrowd MGUN-31: off a team, crowd attributes (nearest robot, walls along the motion, acceleration,
#          crowd size and centre) join the melee gun's situations. On on master since pc-melee-on (no-op there). Suffix mc.
#   mtdmg  MGUN-32: off a team, each opponent's solutions weigh the damage of the power it would be shot at
#          times sqrt(100/distance), in place of 1/distance, energy lean and boosts. On on master since pc-melee-on (no-op there). Suffix dw.
#   mwall  MGUN-34: off a team, melee gun solutions whose played-forward path leaves the field get no
#          weight while another of that opponent's paths stays inside. Off on master. Suffix wq.
#   mseq   MGUN-35: off a team, the opponent's speed and turn per tick at the scans in force now and 4, 8
#          and 12 ticks back join the melee gun's situations. Off on master. Suffix sq.
#   mflat  MGUN-40: the melee gun's neighbour search runs over a flat list of the situations in place of
#          the k-d tree: the same neighbours at a cost that does not grow late in a battle. Off on master. Suffix fx.
#   msweep MRADAR-4: with 4+ opponents the radar turns to the opponent scanned longest ago in place of the
#          spin, spinning while that scan is over 10 ticks old. Off on master. Suffix rsw.
#   mlane  MMOVE-31: off a team with 3+ opponents, the mover avoids the fire lanes (shooter through its
#          likely target, as wide as the escape angle). Off on master. Suffix ml.
#   mtwolegd MMOVE-36: mtwoleg with the chosen second leg driven once the first is reached. Off on master. Suffix tj.
#   mtwolegp MMOVE-35: mtwoleg with the destination's risk the mean of its own and its second leg's. Off on master. Suffix tk.
#   mtwoleg MMOVE-34: off a team, the wave check prices a second leg (stay or one of eight points 140 px on) over 50 ticks. Off on master. Suffix tl.
#   mtarget MMOVE-33: off a team, the closest-robot doubling is replaced by the likelihood Hadur is the opponent's target. Off on master. Suffix mtg.
#   mline  MMOVE-32: off a team with 2 opponents left, the mover pays for the angle the two enemies make at a
#          candidate point, so it lines them up. Off on master. Suffix ln.
#   mdmg   MMOVE-22: each opponent's risk weighs by the damage it has done to Hadur this battle x its mean distance (Diamond). Suffix dm. Ships on from 3.21, so on master dm is the robot as it is.
#   e3far  MEND-3: with two opponents left off a team, the closest-robot factor 4 (not 2). Suffix ef.
#   aa    no change: the same robot under another name (suffix aa), the A/A arm of a multi-arm run
#         (BENCH-92, docs/plan-top5.md section 6.1), so a run prices its own noise.
#   bb    no change, suffix bb: a second A/A copy, for a run whose baseline is the aa build (card team-s2).
#   nowarm  TIME-5's warm-up on a throwaway core is skipped, so round 0 opens cold: the free-points
#         fix arm for start-up disables (docs/plan-top5.md, Stage F). Suffix xw.
#   ram2  RAM-2 off: never escape a confirmed rammer; RAM-1's full-power rule stays (3.4's play)
#   mir1  MIR-1 off: never recognise a mirror bot, so no mirror drive or mirror aim
#   flat  the flattener views never switch on (MOVE-5's threshold out of reach, ADAPT-2's forcing off): is the
#         flattener what lets simple guns hit us (docs/bench/plan-3.11.md, part 2)?
#   shield-all  the D5 shield list matches every opponent, so each 1v1 round opens in shield
#         mode (SHIELD-6 still takes it back where the enemy's bullets would hold the score
#         share under 85%). Issue #140, M2: is Nullstride's mid-table score a shielding score?
#   nodur  RES-9 duress never switches on: skipped turns still shed levels (TIME-2) but the
#         round never drops to the orbit-and-head-on fallback. 3.11 M4 (docs/plan-3.11-census.md):
#         the census lost 0.62 APS in battles with start-up duress.
#   fin   END-1 finishing keeps the controller's distance instead of closing to 150 px (END-2's
#         ram on a disabled enemy stays). 3.12 P1 (docs/plan-3.12.md): does closing in to finish
#         weak bots let their simple guns hit us?
#   rwall MOVE-46's ram wait against every duel opponent, not only the robots the table names: a disabled
#         enemy is rammed only after its last waves pass. Suffix rwa. The easy-robot dodge study
#         (docs/bench/easy-dodge-study.md): bullets fired just before the enemy ran dry hit the straight
#         charge, score, and hand it energy back.
#   burn  an enemy under 20 energy is shot at power 0.1 only, so it runs itself dry by firing. Suffix bo.
#         Screened with fin,rwall as the "let it burn out" endgame of the easy-robot dodge study.
#   slock  MOVE-91 on: once 40% of 3+ enemy bullets read match a simple aim, the simple aim members take
#         aim prior 4 (each aim 2/3 of the views' weight) for the rest of the battle, once our bullet damage leads 3:1 (150+). Suffix sk. The easy-robot dodge study, round 2: linear
#         guns at power 3 hit us 3x BeepBoop's rate, and the members learn a simple gun only from hits.
#   clinch  MOVE-75 on: within 62 px of the enemy the drive leaves on the heading that ends furthest from it,
#         until 110 px. Suffix cb. The easy-robot dodge study: we sit touching the enemy near walls.
#   clinch100  the same from 100 px until 160 px. Suffix cc.
#   clinch50  the same from 50 px until 90 px. Suffix cs.
#   clinchlong  from 62 px (as clinch) until 160 px. Suffix cl.
#   fl5   DIST-1 never walks in closer than 500 px (the floor is 400). 3.12 P1: does the walk-in
#         against bots we out-hit cost more bullets than it wins?
#   mfire SHIELD-2's hold of the settled aim skips a MIR-1 mirror aim, which carries no jitter and
#         so was never fired once a shield verdict latched. 3.12 P4 (docs/plan-3.12.md): the
#         silent battles against mirror bots.
#   away  "never close in" (3.12 P5): DIST-1 never steps in (the target stays at the opening's,
#         650 px for a stranger), END-1 keeps that distance, and the surf corrects being too
#         close with the orbit's 1.65 gain instead of 0.6.
#   heat  MOVE-11: the gun-heat wave is on: when the enemy's gun is about to be cool and fewer than two
#         firing waves are in the air, the surf also dodges the shot it has not fired yet. Suffix hw.
#   flt59  MOVE-5's flattener threshold 4.5% -> 5.9% (Diamond's). Suffix f5.
#   flt8  MOVE-5's flattener threshold 4.5% -> 8% (near DrussGT's 8-9%). Suffix f8.
#   rambrk  RAM-5: RAM-2's escape weighs its paths against the rammer's shots in flight (head-on and
#         linear aims). Suffix rk.
#   heatjit  MOVE-13: the gun-heat wave taken afresh each tick (the first MOVE-11 build): the surf
#         re-ranks every tick while the enemy's gun is ready and stops and starts. Suffix hj.
#   (thgun, GUN-8's TripHammer view, was removed with the gun.)
#   freegun  GUN-9: the live gun verdict is the highest-rated candidate with no margin test (Diamond's bestGun), in both
#         power classes; GUN-4's hybrid gate is unchanged. Sets only FREE_GUN. Suffix fg.
#   nodecay  GUN-10: gun ratings are lifetime hits over shots, without GUN-1's 100-shot half-life (Diamond's form). Sets
#         only UNDECAYED. Suffix nk (not nd: nodur has it). Suffixes follow the order given, so stack as freegun,
#         nodecay for fg, nk.
#   aesrec  AES-1 (measurement, docs/plan-aes.md): each wave's first three-option rating is printed as an AES
#         record with every term of each option's danger, for data/tools/aes_rank.py. Sets only AES_RECORD;
#         behaviour unchanged (the rating is made without the cutoff, which picks the same option). Suffix ar.
#   oracle ORACLE-1 (measurement, K0 of the road to king): each wave's first three-option rating also prints an ORC
#         record with every danger view's neighbours on the wave, for data/tools/gun_oracle.py. Sets only
#         ORACLE_RECORD; behaviour unchanged. Suffix or.
#   aimmem  MOVE-29 (K1 of the road to king): the three-option surf mixes the views' danger with the head-on, linear
#         and circular aims', each weighted by its rolling score at the bullets that hit us. Sets only AIM_MEMBERS.
#   noaim  MOVE-29 off (it ships on from 3.20): the three-option surf rates on the views alone. Suffix kx.
#   aimp3, aimp1  (with aimmem) MOVE-29's standing weight of each aim 0.1 -> 0.3 or 1.0. Suffix q3, q1.
#   shoff   BENCH-246: MOVE-43's shadow fix off (KEEP_SHADOWS false). Suffix so.
#   mimmem  MOVE-33: the six visit-trained learning-gun mimics (GunMimics) join the aim members. Suffix mm.
#         Suffix pf.
#   aimbhb  MOVE-30: an enemy bullet ours met also scores the aim members, as a hit does. Sets only AIM_INTERCEPTS.
#         Suffix ki.
#   aimwide  MOVE-31: the aim members read all six simple angles at all three lags (18 aims, the same 0.3 total
#         standing weight) in place of head-on, linear and circular one tick back. Sets only WIDE. Suffix kw.
#   icoff  MOVE-52 off: an enemy bullet our bullet met no longer teaches the danger views, the build before
#         MOVE-52 shipped (INTERCEPT_VIEWS). Suffix nic.
#   sgoff  MOVE-30 and MOVE-31 off (both on for the census after 3.20): the aim members are MOVE-29's three,
#         scored on hits only. Suffix kj.
#         Suffix km.
#   silent  the Duel never fires: drive() is entered with WEAVE-3's fire permission withdrawn (mayFire = false),
#         which both of the duel's fire sites (the aimed shot and the shield's) honour; the radar,
#         aim, waves and movement all still run. Hadur then scores only by survival, which is what
#         the movement lab measures (docs/bench/move-lab.md). Melee and team play are unchanged.
#         Suffix si. Lab variants are built as silent,<x>, e.g. ./build-ablation.sh silent,heat
#         (suffix sihw), and fought against lab-panel.txt.
#   tpost (team only) the melee posture is always NORMAL while Hadur has living teammates: on a team,
#         two enemies hit by our own members read as "fighting each other", so LET_THEM_FIGHT backs
#         this member away from its teammates' fight (docs/bench/team-lower-half.md).
#   tfocus (team only) every member's gun weights the lowest-energy enemy three times over, so
#         members that share eyes converge on one target (docs/bench/team-lower-half.md).
#   tfence (team only) the WEAVE-8 teammate fence never replaces a drive (members may collide):
#         does braking or reversing for a mate leave members standing in simple guns' fire?
#   tshots (team only, measurement) every scan a member takes is printed as
#         SC,round,tick,name,energy,shot (shot = the power MSENSE-2 inferred, or -), so the shots
#         a member detects can be matched to the engine's bullets (bullets.log); a teammate's sighting
#         merged over the link is printed the same way as SL. Behaviour unchanged.
#   tpow  (team only) a member with 30 energy or more fires power 3 (or what kills the target) at
#         every target: on ranks 21-33 HadurTeam fires mean power 1.35 against HOFSwarm's 1.93,
#         and its rounds last a third longer (docs/bench/team-lower-half.md section 10).
#   tpowb (team only) as tpow, but one power step: a member with 30 energy or more fires one power
#         above MGUN-3's table (at most 3, or what kills the target). Both replace the table's
#         result outright, so MGUN-3's lead cap and two-left duel row do not apply then.
#   mpow  (melee only) with three or more opponents left and 30 energy or more, fire power 3 (or what
#         kills the target) at every target: on the melee top-20 fields Hadur fires about 1.5 in the
#         crowd against the field's 2.4-2.8 and has the lowest bullet damage of all 21 robots
#         (docs/bench/melee-gap-3.13.md). The two-left row and the duel are untouched.
#   mpowb (melee only) as mpow, but one power step above MGUN-3's table (at most 3). mpow and mpowb
#         are alternatives and do not combine; either combines with mrate, mhold and the rest.
#   gtol  (melee only, 3+ opponents, no teammates) fire when the gun is within 2 degrees of last tick's
#         aim (about half a robot at 500 px) instead of 0.05: the bullet leaves along the gun's
#         heading, so a shot inside the target's width still hits, and a gun that never quite
#         settles on a moving peak stops holding fire (3.13's gun idles 21% of ticks).
#   gstick (melee only, 3+ opponents, no teammates) for the last three ticks before the gun is cool,
#         aim only at last tick's target, so the gun converges instead of chasing a new peak.
#   gwhy  (measurement) each tick the gun is cool, print GW,<why>: F fired, A gun still turning (past
#         the seam's tolerance, gtol's when combined), H the brain held fire at a target, T no target,
#         N no command yet, E too little energy, P the conductor withheld fire permission.
#   gwin  (melee only, 3+ opponents, no teammates) the fire window: on a tick the gun is cool, fire at
#         once along the gun's present heading when the firing solutions it covers hold 70% or more of
#         the peak's density (the target there fresh, energy to spare), instead of waiting for the gun
#         to settle on a peak that moves each tick (gwhy: "gun still turning" is half the idle ticks).
#   gk    (melee and team; sources before MGUN-7 only, so --ref v3.13) the field gun's kNN takes 12
#         situations per opponent, not 3. MGUN-7 ships it off a team.
#   tk12, tk21 (team only) T3, the field gun's kNN depth on a team: 12 or 21 situations per opponent,
#         not 3 (FieldGun.K is read only while a teammate lives; MGUN-7's 12 off a team stays).
#         CombatTeam takes 21 (CombatTeam's choice). MGUN-9 ships 21: use --ref v3.15.
#   tshare0 (team only) MGUN-8 off: teammates' sightings no longer reach the field gun's histories
#         (the World still takes them), so each member learns only from its own radar, as 3.13.
#   tlane0 (team only) T4, no fire lane: a member fires whatever teammates lie ahead, as CombatTeam does.
#   tlane4 (team only) T4, WEAVE-4's lane alone: a teammate's last known point still holds the shot,
#         its predicted track (WEAVE-7) no longer does.
#   tlaneo (team only) team step C, Ogi-style lane: the shot holds only for a
#         teammate nearer than the target (the nearest enemy within atan2(36, d) of the gun line) and
#         within atan2(30, d) of the gun line; no drift, no predicted track. Suffix lo.
#   tram  (team only) TR1, shoot rammers: the field gun no longer skips an enemy closing on the member
#         inside 100 px (FieldGun.rams). Off a team the skip stays. Three ramming teams take 1.6-2.1 APS
#         of the gap to 5th-6th (docs/plan-team-top5.md). Suffix rm. MGUN-10 ships it: use --ref v3.15.
#   tmfire (team only) T7, TMODE-9: MATEFIRE against every team (teammates' bullets as danger). Suffix mb.
#   thunt250, thunt200 (team only) TMODE-13's hunt place 250 / 200 px from the prey against every team
#         (both radii; FAR/FARTHER lost in pc-team-counters, PR #370). CLOSE ships 250 px on every team
#         (PR #700), so on master thunt250 is the shipped build and thunt200 the arm. Suffix hr25 / hr20.
#   tmpath (team only) TMODE-25: PATH against every team (Firestarter's path check: each candidate's drive
#         checked tick by tick against the teammates' bullets in flight); the teams the table names
#         play it on top of their entry. Suffix mp.
#   tmdodge (team only) TMODE-27: DODGE against every team (Ogi's dodge as one piece: shot profiles from
#         aim experts weighted per enemy class, the 12 safest candidates driven through them and the
#         teammates' bullets); the teams the table names play it on top of their entry. Suffix dg.
#   tmtab (team only) T7, TMODE-1: the screen's table, the t.put lines in $TEAM_MODE_TABLE (default
#         work/team-modes-screen.java, written by tools/team_modes.py pick). Suffix mt, or
#         $TEAM_MODE_SUFFIX (the per-opponent counter screens build ka, kb, kc).
#   tmclose (team only) TMODE-42: CLOSE on every team, the hunt place 250 px from the prey instead
#         of 350 (FORCE_CLOSE, and Mode.CLOSE on every shipped table entry). Suffix tc (pc-team-close).
#         Ships since PR #696, so on master it builds the robot as it is.
#   tmquarters (team only) TMODE-45: QUARTERS on every team (FORCE_QUARTERS, and Mode.QUARTERS on every
#         shipped table entry): a member with an armed enemy closing inside 200 px gets an uncapped
#         ring, a term against ending within 150 px of it, and full speed through a turn. Suffix qt
#         (pc-team-quarters, BENCH-225).
#   tmtight (team only) TMODE-59 on: the tight pack, hunt pull 1.0 against the five teams whose table entry
#              carries TIGHT (pc-team-tight, BENCH-275). Suffix tp. Ships since PR #1016, so on master
#              it builds the robot as it is.
#   tmnotight (team only) TMODE-59 off: the hunt pull is 0.3 against every team, the build before the tight
#              pack shipped. Suffix ntp.
#   tmnocloserr (team only) TMODE-52 off: the team dodge drives 12 candidates even against a close wave, the
#              build before the close rerank shipped (FORCE_CLOSERERANK). Suffix ncr.
#   tmnotable (team only) BENCH-364: the team mode table and the fitted aims both off, so every team plays the
#         default modes (TeamModes.TABLE emptied, FORCE_FITTED false). The pc-team-recheck card reads what the
#         shipped lines still earn on the droid roster. Suffix nt.
#   tmnofitted (team only) TMODE-50 off: the fitted enemy aims (TeamModes.FITTED) leave the dodge's profile,
#         the build before FITTED shipped (FORCE_FITTED). Suffix nfi.
#   tmnomomentum (team only) TMODE-49 off: each candidate's drive starts from a standstill pointed at it, the
#         build before MOMENTUM shipped (FORCE_MOMENTUM, and Mode.MOMENTUM off every shipped entry). Suffix nmo.
#   tmend (team only) TMODE-67: the last member of the team, alone against the last enemy, plays that robot's 1v1
#         config line (the table's power and gun lines). Off on master. Suffix en.
#   tmtightds (team only) BENCH-576: the tight pack against DiamondStealers' member classes (table entries). Suffix td.
#   tmlook (team only) TMODE-79: the team dodge prices drives against the waves of the next 60 ticks, not 30 (LOOK_AHEAD). Suffix lk.
#   tmdroid (team only) TMODE-78: the hunt takes NightmareTeam's droid first (DROID_FIRST). Suffix dr.
#   tmopenpow (team only) TMODE-80: AlephTeam, CombatTeam and ShadowTeam get a fire-power floor of 2.3 for the first 300 ticks (OPEN_POWER_ON). Suffix op.
#   tmopenaleph (team only) TMODE-80: the same floor on AlephTeam alone (OPEN_POWER_ALEPH_ON). Suffix oa.
#   tmpoolgf (team only) TMODE-81: OgiTeam's table entry gets the pooled guess-factor gun (POOL_GF_ON; on in master now, so a no-op there). Suffix pg.
#   tmnopoolgf (team only) TMODE-81 off: OgiTeam's table entry without the pooled guess-factor gun. Suffix np.
#   tmpause (team only) TMODE-82: OgiTeam's table entry gets a pause pulse, the drive held to 2 px a tick for 6 of every 16 ticks (PAUSE_ON). Suffix pz.
#   tmheavy (team only) TMODE-85: the five leading teams' dodge weighs wave damage 6 against its risk scale, not 3 (HEAVY_ON). Suffix hv.
#   tmslow (team only) TMODE-83: OgiTeam's dodge also prices each candidate drive at 2 px a tick, its wave damage at 0.7, and drives slowly when that scores lowest (SLOW_ON). Suffix sl.
#   tmcalib (team only) TMODE-76: the calibrated shot profile in the team dodge against the six learner teams' member classes. Suffix ca.
#   tmform (team only) BENCH-561: DODGE in the table entries of NightmareTeam's droid and of ImpactTeam, and fitted aims
#         (TMODE-50) for the member classes of NightmareTeam, ImpactTeam, TeamDeathTeam and ConceptATeam. Suffix fm.
#   tmprof (team only) TMODE-75: the team dodge writes one PR record (fire tick, shooter, power, the headings and shares it priced)
#         for every shot it profiles, for the hit forensics read. Changes no play. Suffix pr.
#   tmnolast (team only) TMODE-47 off: with one enemy left each member hands over to the duel,
#         the build before LAST shipped (FORCE_LAST, and Mode.LAST off every shipped entry). Suffix nla.
#   tmnoclose (team only) TMODE-42 off: the hunt place 350 px on every team, the build before CLOSE
#         shipped. Suffix ncl.
#   tmmoves (team only) T7, TMODE-66: each member of the family team plays its own movement modes, chosen by
#         its class and by $MOVES. The build writes a bench-only MemberModes class (a delta of modes per member
#         class on top of what TeamModes picks against the enemy team) and calls it where MeleeController takes
#         the modes; the shipped team, the solo robot, duel and melee are untouched. Needs the family roster.
#           styles  same range, five ways to move: Hadur as is, HadurB without DODGE (virtual bullets), HadurDroidC
#                   without PATH and MOMENTUM, HadurDroidD with CONCORD, HadurDroidE without MATEFIRE. Suffix mv.
#           range   five places in the fight: Hadur as is, HadurB without HUNT (the free melee movement),
#                   HadurDroidC with NEAR, HadurDroidD without CLOSE and TIGHT (the 350 px ring, loose),
#                   HadurDroidE with QUARTERS. Suffix mr.
#   tmlock (team only) the confirmed table, $TEAM_MODE_LOCKED (default work/team-modes-locked.java,
#         written by tools/team_modes.py lock). Suffix mk.
#   mrate (melee and team) fire more often: the controller fires on a scan up to 8 ticks old (was 5;
#         the field gun already aims on 8, the radar's sweep is 10-11), and with three or more
#         opponents left the lead cap (never drop below the target's energy) no longer holds or
#         shrinks a shot. 3.13's gun sits cool and unfired 21% of its ticks, the most of the
#         top-20 fields (docs/bench/melee-gap-3.13.md).
#   mhold (melee only) the passive theory: with three or more opponents left Hadur fires only to
#         finish a robot (16 energy or less), keeping its energy for the last two and the duel.
#   s50   SHIELD-1 needs 10 of the last 20 bullets intercepted, and half of them, not 4 and a
#         quarter. 3.12 P4: half of all census battles latch a shield verdict.
#   notier   warm study: the stored gun tier no longer raises shots to full power (POW-1, POW-3 off). Suffix nt.
#   lukewarm warm study: the stored gun tier still raises shots to full power (POW-1, POW-3) until this battle's
#         own hit rate on them is known within POW-4's margin, and from then only while POW-4's expected-value
#         comparison agrees. Suffix lw.
#   seedall  K3 ceiling: every opponent's KNN seeds are kept after one battle (MEM-8's battles and score-share gates
#         off), so a --cold-warm warm battle starts from a full prior. Measurement only. Suffix sa.
#   nostore  SHIELD-3 no longer starts a battle from the profile's stored shield verdict: each
#         battle decides from its own bullets (the verdict is still saved). 3.12 P6: live
#         clients carry a stored verdict for about 55% of their opponents, and 3.12 would load
#         3.11's.
#   shold  SHIELD-8 (docs/plan-90.md step 1): shield mode never fires at a living enemy.
#   slearn SHIELD-9: an intercepted enemy bullet's heading teaches the predictors.
#   smode  SHIELD-10: learned offsets are the most frequent error, not the mean.
#   sstay  SHIELD-11: no exit inside a round; off for the battle past 150 damage or a silent enemy.
#   sturn  SHIELD-12: the body-turn head-on base.
#   swall  SHIELD-14: a shot whose power the ledger is unsure of (a wall hit inferred on its scan
#         interval) builds a shield wave at the ledger's best-guess power instead of none. Suffix sw.
#   strial SHIELD-15: Ogi's shield trial. Every unlisted duel opponent starts in shield mode and
#         leaves it for the battle once the trial fails (35 damage plus 0.25 a shot, two lost
#         rounds, under half of 20 ended bullets shot down, six hits with none shot down, or
#         being rammed). Listed opponents play as shipped. Suffix sy.
#   sprior SHIELD-16: Saguaro's body-turn base (head-on from the enemy's position on the tick
#         before it fired, plus its body turn on the firing tick) as a fifth base. Suffix sq.
#   sdmg400  SHIELD-11's battle exit after 400 enemy bullet damage, not 150 (gap-to-2nd shield read:
#         listed robots leak ~150 by mid-battle, then the surf takes 3-5x more). Suffix s4.
#   sdmgoff  SHIELD-11's damage exit never fires (the silent exit and the budget stay). Suffix s0.
#   cfgdrop    the robots named in the file $CONFIG_DROP (one per line) lose every config line of ShieldTableData.configs(); other tables stay. Suffix cfd, or $CONFIG_SUFFIX.
#   slistdrop  the robots named in the file $SHIELD_DROP (one per line, or a pick TSV) leave the shield
#         list, so Hadur surfs them (the gap-to-2nd re-pick, docs/bench/gap-to-2nd.md). Suffix md.
#   slistadd  the robots named in the file $SHIELD_ADD (one per line, or a pick TSV) join the shield
#         list: the shield entries of the 1v1 mode table (docs/plan-shield-quality.md). Suffix mt.
#   smove  SHIELD-17: Saguaro's moving shield, the opening drive (away from walls and the enemy
#         while its gun cools) against every shielded opponent. Suffix sv.
#   srec   SHIELD-18: each shield round's end writes the predictors' state (SP), which saimlist's
#         file is built from. Changes no play. Suffix sk.
#   sstill SHIELD-20: a shield shot plan from where we stand wins whenever there is one; the 0.1 px
#         step aside only for a bullet no still plan meets (docs/bench/shield-step.md). Suffix sz.
#   scheap SHIELD-22: the rival's crossing power: the cheapest shot plan whose shadow is half the
#         widest's or more (docs/bench/shield-power.md). Suffix sc.
#   sratio SHIELD-23: shot plans capped at the enemy's bullet times our energy over its energy.
#         Suffix sr.
#   smovelist the robots named in $SHIELD_MOVE (one per line, or a pick TSV) get the opening drive
#         per opponent (ShieldTableData.moves()). Suffix mv.
#   saimlist  the lines of $SHIELD_AIM ("predictor offset name", from tools/shield_s2.py aims) become
#         shipped aims (ShieldTableData.aims()). Suffix ak.
#   sdodge DODGE-3: the duel surf dodges the enemy's simple aim (DODGE-1, DODGE-2) against every
#         opponent once one aim matches its bullets. Suffix sg.
#   sdodgelist the robots named in $SHOT_DODGE (one per line, or a pick TSV) get the dodge per
#         opponent (ShieldTableData.dodges()). Suffix dg.
#   sdplan DODGE-6: the shot-dodge planner (Saguaro's ShotDodger movement, DODGE-4 to DODGE-6) against
#         every duel opponent, once an expert stands out; writes DP records. Suffix sp.
#   sdkeep0 with sdplan: the planner neither keeps a close enemy away with no wave nor drives ahead of
#         RAM-2's escape. Suffix k0.
#   sdplanlist the lines of $SHOT_DODGE_PLAN ("expert name", or a name alone for -1, or a pick TSV)
#         get the planner per opponent (ShieldTableData.dodgePlans()). Suffix sp2 (dp until 16 Nov, when DIST-4 took dp).
#   sgo    POISON-2: stop-and-go (POISON-1, WavePoison: reverse crawl 1 tick before the enemy's gun
#         is ready) against every duel opponent. Suffix wp.
#   sgo2   the same, WavePoisonShift's variant (2 ticks). Suffix ws.
#   sgolist / sgo2list the robots named in $STOP_GO / $STOP_GO2 get stop-and-go per opponent
#         (ShieldTableData.stopGos() / stopGoShifts()). Suffix wl / wm.
#   hjlist / gslist the robots named in $HEAT_JIT / $GUN_STACK get MOVE-13 stop-and-start (MOVE-28) or the gun
#         stack GUN-8 to GUN-10 (GUN-11) per opponent. Suffixes hl, gl.
#   sx4list / sx0list the robots named in $SHIELD_EXIT4 / $SHIELD_EXIT0 get SHIELD-11's battle exit at 400
#         damage or none (SHIELD-19, ShieldTableData.exitLates() / exitOffs()). Suffixes x4, x0.
#   skrec  SKEY-1: each wave's first three-option rating also writes an SKN record with the wave's surf
#         key, for data/tools/surf_key_fit.py (measurement only; pair with oracle). Suffix kr.
#   sklist the lines of $SURF_KEY ("m1 ... m9 bw name", from data/tools/surf_key_fit.py) become per-opponent
#         surf keys (SKEY-2, ShieldTableData.surfKeys()). Suffix kl.
#   sfloorlist the robots named in $SHIELD_FLOOR get SHIELD-25's 0.4 shield power floor. Suffix sf.
#   pcaplist the robots named in $POWER_CAP get POW-18's 0.2 duel power cap. Suffix pk.
#   pcap5list the robots named in $POWER_CAP5 get POW-18's 0.5 duel power cap. Suffix p5.
#   hflist the robots named in $HARD_FIRE get POW-19's hard fire (0.6 floor while our energy is 60+). Suffix hf.
#   sblist the robots named in $SPEED_BAND get MOVE-45's speed band (a random top speed of 7 to 8 each tick against rounded-velocity pattern matchers). Suffix sb.
#   vjlist the robots named in $VEL_JITTER get MOVE-44's velocity jitter (never exactly 8 or 0 against exact-velocity pattern matchers). Suffix vj.
#   sbklist the robots named in $SHIELD_BREAK get SHIELD-27's close-start break-off. Suffix kb, or $SHIELD_BREAK_SUFFIX.
#   srblist the robots named in $SHIELD_BAIL get SHIELD-36's round bail (two unpredicted hits hand the round to the duel). Suffix rb, or $SHIELD_BAIL_SUFFIX.
#   sfirelist the robots named in $SHIELD_FIRE get SHIELD-40's shield fire (SHIELD-8's hold lifted: attack shots while shielding when no threat is in flight). Suffix sfi, or $SHIELD_FIRE_SUFFIX.
#   ssteplist the lines in $SHIELD_STEP ("px name") set SHIELD-38's step aside before a shield shot (0.05 to 1.0 px; shipped 0.1). Suffix stp, or $SHIELD_STEP_SUFFIX.
#   syldlist the robots named in $SHIELD_YIELD get SHIELD-35's close-range yield (the duel drives inside 150 px until 250 px). Suffix ky.
#   dplist the lines in $DIST_PIN ("px name") pin DIST-4's per-opponent duel distance. Suffix dn (dp is sdplanlist's), or $DIST_PIN_SUFFIX.
#   hplist the lines in $HARD_PIN ("px name") become MOVE-79 hard distance pins. Suffix hp, or $HARD_PIN_SUFFIX.
#   cslist the robots named in $CONTACT_SLIDE get MOVE-78: in contact, slide out sideways before the ram escape drives. Suffix ct (sl is slearn's), or $CONTACT_SLIDE_SUFFIX.
#   bank    CROWD-7, bench only: the bank lines in $CROWD_BANK replace CrowdBank's own lines (the danger crowd then runs that bank where a
#         config line sets mov.engine=1). Suffix bk, or $BANK_SUFFIX. With cfglist: ./build-ablation.sh cfglist,bank
#   cfglist the lines in $CONFIG ("key=value,key=value name") become CONF-1 config lines (ShieldTableData.configs()): one
#         opponent's values for any knobs of core/shieldmode/Knob.java (power, movement, gun, shield mode, radar), laid
#         over its other lines. Suffix cfg, or $CONFIG_SUFFIX (one suffix an arm, so a card builds several).
#   fgaplist the lines in $FIRE_GAP ("ticks name") set POW-21's least gap between real duel shots per opponent. Suffix fgp, or $FIRE_GAP_SUFFIX.
#   sgflist the lines in $STATIC_GF ("waves name") turn on GUN-28's static guess-factor gun per opponent after that many
#         broken firing waves. Suffix sgf, or $STATIC_GF_SUFFIX.
#   gmxlist the robots named in $GUN_MIX get GUN-30's main and anti-surfer gun mix in the duel. Suffix gmx, or $GUN_MIX_SUFFIX.
#   hfllist the robots named in $HOLD_FLAT get MOVE-90's flattener while a POW-21 fire gap holds our shot (they need a fire-gap line too). Suffix hfl, or $HOLD_FLAT_SUFFIX.
#   rslist the lines in $REGIME_SWITCH ("ticks name", 0 for a round) set MOVE-80's movement regimes per opponent. Suffix rs, or $REGIME_SWITCH_SUFFIX.
#   pblist the lines in $POWER_BAND ("m1 m2 m3 m4 name") become POW-20 power bands. Suffix pb.
#   stinylist the robots named in $SHIELD_TINY get SHIELD-33: shield mode builds waves for their sub-0.1 shots (ShieldTableData.tinies()). Suffix ty.
#   szlist the robots named in $SHIELD_STILL get SHIELD-20's still shot plans (SHIELD-21,
#         ShieldTableData.stills()). Suffix zl.
#   fllist the robots named in $FLAT_ON get the flattener views back on in the duel (MOVE-32,
#         ShieldTableData.flatOns()). Suffix fq.
#   mmlist the robots named in $MIMIC_ON get MOVE-33's learning-gun mimics among the aim members in
#         the duel (MOVE-34, ShieldTableData.mimicOns()). Suffix mq.
#   fplist the robots named in $FULL_OFF get the gun's own power, never a full-power rule (POW-15,
#         ShieldTableData.fullOffs()). Suffix fp.
#   x5list the robots named in $X5_POWER get, shot by shot, an x.x5 power whose speed they misread
#         from our energy drop (POW-16, ShieldTableData.x5Powers()). Suffix x5.
#   rclist the robots named in $RAM_CIRC get RAM-11, the rammer escape's circular-aim dodge (suffix rcl)
#   rflist the robots named in $RAM_FLEE get RAM-15's flee (back away at full speed from a charger). Suffix rf, or $RAM_FLEE_SUFFIX.
#   rwlist the robots named in $RAM_WAIT get MOVE-46's ram wait (a disabled enemy is rammed only after its last waves pass). Suffix rwl.
#   orlist the robots named in $STEADY_ORBIT get MOVE-47's steady orbit (no stop option, reversal only when the other way is under half as dangerous). Suffix or.
#   rhlist the robots named in $RAM_HEAVY get RAM-14, the rammer escape weighing their shots twice as heavily. Suffix rh.
#   pmlist the robots named in $PM_MIMIC get MOVE-56, a mimic of a truncated-lateral-velocity pattern matcher among the aim members. Suffix pm.
#   hoflist the robots named in $HEAD_ON_FLOOR get MOVE-71, a danger floor (half the kernel) on the head-on angle. Suffix hof.
#   fglist the robots named in $FREE_GUN_LIST get GUN-12, the duel gun with GUN-9's free gun on. Suffix fgl.
#   copylist the lines of $COPY_LIST ("genome name", as copy_breed.py writes them) give those robots COPY-2, a bred
#         copy of their gun among the aim members. Suffix cpl, or $COPY_SUFFIX.
#   aimwlist the robots named in $AIM_WEIGHT get MOVE-67, the simple aim members at standing weight 1.0 (aimp1's, MOVE-29's 0.1 otherwise). Suffix qw.
#   pmxlist the robots named in $PM_MEGAS get MOVE-58, a mimic of the cw.megas-form pattern matcher (rounded lateral-velocity symbols, flight-time gap, symbol rebuild) among the aim members. Suffix pmx.
#   ramlearn  RAM-20: the rammer escape dodges every rammer's shots by the aims learned in the battle from its own
#         bullets (ShotModel) in place of RAM-5's fixed head-on and linear pair. Suffix rl.
#   rlearnlist the robots named in $RAM_LEARN get RAM-20's learned shot model. Suffix rln.
#   ramknown  RAM-21: every duel opponent is a known rammer, confirmed at the first scan. Suffix rka (rk is rambrk's).
#   rknownlist the robots named in $RAM_KNOWN are known rammers (ShieldTableData.ramKnowns()). Suffix rkn.
#   rbendlist the robots named in $RAM_BEND get RAM-18, the rammer escape bending off its line of travel after each of their shots. Suffix rbd.
#   rfanlist the robots named in $RAM_FAN get RAM-17, the rammer escape dodging their linear/circular aims as +-4 deg fans at RAM-14's weight. Suffix rfn.
#   rplist the robots named in $RACE_POWER get the energy race's power pick (POW-17,
#         ShieldTableData.racePowers()). Suffix rp, or $RACE_POWER_SUFFIX.
#   turnlog BENCH-617: the robot logs each long turn's wall time and running totals. Suffix tl.
#   hadak  BENCH-676: every neighbour memory of the duel runs on Hadak (knn.engine=2) in place of the tree. Suffix hk.
#   sidle  SHIELD-66 for every shield opponent: no attack-aim search while the shield holds its attack. Suffix si.
#   snull  all five at once: Nullstride-style design.
#   strim (3.13) the 22 listed robots that 3.13 lost to in both plan90-gate runs come off the shield
#         list, so they are fought in normal mode: does the shield still pay against them
#         (docs/bench/local/2026-10-13_plan90-gate-read.md)? Suffix tr.
#         The shield switches combine: shold,slearn,smode is one build (suffix shslsm). Each
#         adds to SHIPPED, which since 3.13 holds hold, learn, mode and stay (SHIELD-13): from
#         3.13 on, only sturn changes the robot; use --ref v3.12 for the 3.12 ablations.
#
# The build runs in a temporary git worktree of REF (default HEAD), so the checkout is not
# touched. The robot version is REF's version plus one suffix per ablation (nr, nm), so the
# jar installs beside the release in the same Robocode home. Tests are skipped: the pins and
# fixtures would rightly fail on an edited duel. Needs git, mvn, python3 and bash (Git Bash
# on Windows).
set -euo pipefail

ref=HEAD
if [[ "${1:-}" == "--ref" ]]; then ref="$2"; shift 2; fi
[[ $# -eq 1 ]] || { sed -n '2,/^set -euo/{/^#/p}' "$0"; exit 2; }

here="$(cd "$(dirname "$0")" && pwd)"
repo="$(git -C "$here" rev-parse --show-toplevel)"
work="$(mktemp -d)"
trap 'git -C "$repo" worktree remove --force "$work/src" >/dev/null 2>&1 || true; rm -rf "$work"' EXIT
git -C "$repo" worktree add --detach "$work/src" "$ref" >/dev/null
# The jar is built from REF's commit, not from the working tree: code that is not committed is not in the jar,
# and a config key the committed code does not know is dropped with its whole line. Refuse the first rather
# than build a jar that silently lacks the change (ALLOW_DIRTY=1 to build the commit anyway).
if [[ "$ref" == HEAD && "${ALLOW_DIRTY:-}" != 1 ]]; then
    # Source and build files only: results, notes and the bench's own work folders do not enter the jar.
    # Untracked files count (a new source file is not in the commit either); no pipe, so pipefail cannot trip on it.
    dirty="$(git -C "$repo" status --porcelain --untracked-files=normal -- pom.xml hadur-core hadur-robot hadur-bench/pom.xml hadur-bench/src hadur-bench/build-ablation.sh)"
    if [[ -n "$dirty" ]]; then
        echo "uncommitted changes would not be in the jar (commit them, or ALLOW_DIRTY=1):" >&2
        printf '%s\n' "$dirty" | sed -n '1,5p' >&2
        exit 2
    fi
fi
src="$work/src"
# The robot's package: hadur117 since the 2026-10-27 rename, hadur2 in a --ref from before it.
pkg=hadur117
[[ -d "$src/hadur-core/src/main/java/hadur117" ]] || pkg=hadur2
duel="$src/hadur-core/src/main/java/$pkg/core/duel/DuelController.java"
move="$src/hadur-core/src/main/java/$pkg/core/move/MoveController.java"
book="$src/hadur-core/src/main/java/$pkg/core/adapt/OpeningBook.java"
shieldmode="$src/hadur-core/src/main/java/$pkg/core/shieldmode/ShieldMode.java"
shields="$src/hadur-core/src/main/java/$pkg/core/shieldmode/ShieldList.java"
design="$src/hadur-core/src/main/java/$pkg/core/shieldmode/ShieldDesign.java"
movedesign="$src/hadur-core/src/main/java/$pkg/core/duel/MoveDesign.java"
aimmembers="$src/hadur-core/src/main/java/$pkg/core/move/AimMembers.java"
gundesign="$src/hadur-core/src/main/java/$pkg/core/duel/GunDesign.java"
listdata="$src/hadur-robot/src/main/java/$pkg/ShieldListData.java"
tabledata="$src/hadur-robot/src/main/java/$pkg/ShieldTableData.java"
budget="$src/hadur-core/src/main/java/$pkg/core/policy/TickBudget.java"
dist="$src/hadur-core/src/main/java/$pkg/core/policy/DistancePolicy.java"
detector="$src/hadur-core/src/main/java/$pkg/core/shield/ShieldDetector.java"
surf="$src/hadur-core/src/main/java/$pkg/core/move/SurfMover.java"
mctl="$src/hadur-core/src/main/java/$pkg/core/melee/MeleeController.java"
tlink="$src/hadur-core/src/main/java/$pkg/core/TeamLink.java"
fgun="$src/hadur-core/src/main/java/$pkg/core/melee/FieldGun.java"
danger="$src/hadur-core/src/main/java/$pkg/core/melee/TeamDanger.java"
modes="$src/hadur-core/src/main/java/$pkg/core/melee/TeamModes.java"
dodge="$src/hadur-core/src/main/java/$pkg/core/melee/TeamDodge.java"
mrm="$src/hadur-core/src/main/java/$pkg/core/melee/MinimumRiskMovement.java"
trisk="$src/hadur-core/src/main/java/$pkg/core/melee/TeamRisk.java"
core="$src/hadur-core/src/main/java/$pkg/core/HadurCore.java"
mseam="$src/hadur-core/src/main/java/$pkg/core/MeleeSeam.java"
robot="$src/hadur-robot/src/main/java/$pkg/Hadur.java"

# Replace exactly one occurrence of $2 with $3 in file $1, or fail.
edit() {
    local n
    n="$(grep -cF -- "$2" "$1" || true)"
    [[ "$n" == 1 ]] || { echo "ablation does not apply: found '$2' $n times in $1" >&2; exit 1; }
    python3 -c 'import sys; p,a,b=sys.argv[1:]; s=open(p).read(); open(p,"w").write(s.replace(a,b,1))' "$1" "$2" "$3"
}

# edit_or_on FILE OLD NEW: like edit, but a no-op where NEW is already there (a switch master now ships on, such as
# MOVE-75's CLINCH_BREAK since PR #1141), so the flavour still builds on master and on older refs.
edit_or_on() {
    if [[ "$(grep -cF -- "$3" "$1" || true)" == 1 ]]; then return 0; fi
    edit "$1" "$2" "$3"
}

# edit_last FILE OLD NEW: replaces the last occurrence of OLD, for an anchor that closes more than one
# method (the team mode table is the last map TeamModes builds).
edit_last() {
    grep -qF -- "$2" "$1" || { echo "ablation does not apply: '$2' not found in $1" >&2; exit 1; }
    python3 -c 'import sys; p,a,b=sys.argv[1:]; s=open(p).read(); i=s.rindex(a); open(p,"w").write(s[:i]+b+s[i+len(a):])' "$1" "$2" "$3"
}

base="$(sed -n 's:.*<robot.release>\(.*\)</robot.release>.*:\1:p' "$src/hadur-robot/pom.xml")"
version="$base"
IFS=, read -ra list <<< "$1"
# The fire seam's turn tolerance, which gtol widens; gwhy reads the same one.
gtolerance="0.05"
[[ ",$1," == *,gtol,* ]] && gtolerance="(in.others() >= 3 && core.livingTeammates().isEmpty() ? 2.0 : 0.05)"
for a in "${list[@]}"; do
    case "$a" in
        aa)
            version="${version}aa" ;;
        bb)
            # A second A/A copy under its own name, for a run whose baseline is itself an aa build.
            version="${version}bb" ;;
        nowarm)
            edit "$robot" "            warmUp(getBattleFieldWidth(), getBattleFieldHeight(), getOthers());" \
                "            // nowarm ablation: TIME-5's warm-up skipped."
            version="${version}xw" ;;
        ram2)
            # Since RAM-3 (3.9) the escape line ends with the trial arm's condition; before it
            # (3.5 to 3.8.5) the call ends the line.
            ram3="&& trialRound && trialArm == EscapeTrial.Arm.ESCAPE;"
            if grep -qF -- "$ram3" "$duel"; then
                edit "$duel" "$ram3" "&& false;"
            else
                edit "$duel" "ramEscaping = rammer.escape(e.distance(), enemyClosingSpeed, in.energy(), e.energy());" \
                    "ramEscaping = rammer.escape(e.distance(), enemyClosingSpeed, in.energy(), e.energy()) && false;"
            fi
            version="${version}nr" ;;
        mir1)
            edit "$duel" "java.util.Arrays.copyOf(xs, n), java.util.Arrays.copyOf(ys, n), ourEnergy, enemyEnergy);" \
                "java.util.Arrays.copyOf(xs, n), java.util.Arrays.copyOf(ys, n), ourEnergy, enemyEnergy) && false;"
            version="${version}nm" ;;
        flat)
            edit "$move" "public static final double FLATTENER_THRESHOLD = 4.5;" \
                "public static final double FLATTENER_THRESHOLD = 1000.0;"
            edit "$move" "if (flattenerFirst && view.logVisits) return true;" \
                "if (false && flattenerFirst && view.logVisits) return true;"
            version="${version}nf" ;;
        shield-all)
            edit "$shields" "return entries.contains(name) || entries.contains(withoutVersion(name));"                 "return true;"
            version="${version}sa" ;;
        tinyauto)
            # SHIELD-41: on from master since the PC reads of rounds 53 and 54, so a no-op there; older refs lack the rule. Suffix ta.
            version="${version}ta" ;;
        notinyauto)
            # SHIELD-41: the hit-count rule off, as master played before it was banked. Suffix nta.
            edit "$shieldmode" "private boolean tinyAuto = true;" "private boolean tinyAuto = false;"
            version="${version}nta" ;;
        nodur)
            edit "$budget" "return skipsThisRound >= DURESS_SKIPS && now - lastSkip < DURESS_QUIET_TICKS;" \
                "return false && skipsThisRound >= DURESS_SKIPS && now - lastSkip < DURESS_QUIET_TICKS;"
            version="${version}nd" ;;
        fin)
            edit "$dist" "return finishing ? FINISH : target;" "return target;"
            version="${version}ne" ;;
        rwall)
            # On master since PR #1141 (MoveDesign.RAM_WAIT_ALL), so a no-op there; older refs take the edit.
            grep -qF "static final boolean RAM_WAIT_ALL = true;" "$movedesign" \
                || edit "$duel" "ramWaitOn = duelOnly(stackList.ramWait(name), enemiesTotal);" "ramWaitOn = duelOnly(true, enemiesTotal);"
            version="${version}rwa" ;;
        burn)
            edit "$duel" "        if (end3) bulletPower = killPower;" "        if (end3) bulletPower = killPower;
        if (enemiesTotal <= 1 && e.energy() > 0 && e.energy() < 20) bulletPower = Math.min(bulletPower, 0.1);"
            version="${version}bo" ;;
        slock)
            edit "$movedesign" "static final boolean SIMPLE_LOCK = false;" "static final boolean SIMPLE_LOCK = true;"
            version="${version}sk" ;;
        clinch)
            edit_or_on "$movedesign" "static final boolean CLINCH_BREAK = false;" "static final boolean CLINCH_BREAK = true;"
            version="${version}cb" ;;
        clinch50)
            edit_or_on "$movedesign" "static final boolean CLINCH_BREAK = false;" "static final boolean CLINCH_BREAK = true;"
            edit "$src/hadur-core/src/main/java/$pkg/core/move/ClinchBreak.java" "public static final double START = 62.0;" "public static final double START = 50.0;"
            edit "$src/hadur-core/src/main/java/$pkg/core/move/ClinchBreak.java" "public static final double RELEASE = 110.0;" "public static final double RELEASE = 90.0;"
            version="${version}cs" ;;
        clinchlong)
            edit_or_on "$movedesign" "static final boolean CLINCH_BREAK = false;" "static final boolean CLINCH_BREAK = true;"
            edit "$src/hadur-core/src/main/java/$pkg/core/move/ClinchBreak.java" "public static final double RELEASE = 110.0;" "public static final double RELEASE = 160.0;"
            version="${version}cl" ;;
        clinch100)
            edit_or_on "$movedesign" "static final boolean CLINCH_BREAK = false;" "static final boolean CLINCH_BREAK = true;"
            edit "$src/hadur-core/src/main/java/$pkg/core/move/ClinchBreak.java" "public static final double START = 62.0;" "public static final double START = 100.0;"
            edit "$src/hadur-core/src/main/java/$pkg/core/move/ClinchBreak.java" "public static final double RELEASE = 110.0;" "public static final double RELEASE = 160.0;"
            version="${version}cc" ;;
        fl5)
            edit "$dist" "target = Math.max(FLOOR, target - STEP);" "target = Math.max(Math.max(FLOOR, 500), target - STEP);"
            version="${version}f5" ;;
        mfire)
            edit "$duel" "boolean predictable = shieldDetector.shielded() && !aimCarriesJitter;" \
                "boolean predictable = shieldDetector.shielded() && !aimCarriesJitter && !aimIsMirror;"
            version="${version}mf" ;;
        away)
            edit "$dist" "if (gap >= GAP && certainLead(ours, theirs) && target > FLOOR) {" \
                "if (false && gap >= GAP && certainLead(ours, theirs) && target > FLOOR) {"
            edit "$dist" "return finishing ? FINISH : target;" "return target;"
            edit "$surf" "return DiaUtils.limit(-MAX_ATTACK_ANGLE, factor * 0.6, MAX_ATTACK_ANGLE);" \
                "return DiaUtils.limit(-MAX_ATTACK_ANGLE, factor * (factor < 0 ? 1.65 : 0.6), MAX_ATTACK_ANGLE);"
            version="${version}aw" ;;
        s50)
            edit "$detector" "public static final int MIN_INTERCEPTS = 4;" "public static final int MIN_INTERCEPTS = 10;"
            edit "$detector" "public static final double MIN_SHARE = 0.25;" "public static final double MIN_SHARE = 0.5;"
            version="${version}s5" ;;
        heat)
            edit "$movedesign" "static final boolean HEAT_WAVE = false;" "static final boolean HEAT_WAVE = true;"
            version="${version}hw" ;;
        flt59)
            edit "$move" "public static final double FLATTENER_THRESHOLD = 4.5;" "public static final double FLATTENER_THRESHOLD = 5.9;"
            version="${version}f5" ;;
        flt8)
            edit "$move" "public static final double FLATTENER_THRESHOLD = 4.5;" "public static final double FLATTENER_THRESHOLD = 8.0;"
            version="${version}f8" ;;
        flaton)
            # MOVE-24 off: 3.15's duel flattener-off undone (the flatteners as 3.14 plays them).
            edit "$movedesign" "static final boolean FLATTENER_OFF = true;" "static final boolean FLATTENER_OFF = false;"
            version="${version}fo" ;;
        nowall)
            # SHIELD-14 off: 3.15's shipped wall shot undone (the shield as 3.14 plays it).
            edit "$design" 'parse("wall,hold,learn,mode,stay")' 'parse("hold,learn,mode,stay")'
            version="${version}xs" ;;
        rambrk)
            edit "$movedesign" "static final boolean RAM_BREAK = false;" "static final boolean RAM_BREAK = true;"
            version="${version}rk" ;;
        heatjit)
            edit "$movedesign" "static final boolean HEAT_WAVE = false;" "static final boolean HEAT_WAVE = true;"
            edit "$movedesign" "static final boolean HEAT_HOLD = true;" "static final boolean HEAT_HOLD = false;"
            version="${version}hj" ;;
        freegun)
            edit "$gundesign" "static final boolean FREE_GUN = false;" "static final boolean FREE_GUN = true;"
            version="${version}fg" ;;
        nodecay)
            edit "$gundesign" "static final boolean UNDECAYED = false;" "static final boolean UNDECAYED = true;"
            version="${version}nk" ;;
        ramcirc)
            # RAM-11: the rammer escape also dodges a circular aim against every rammer (the cloud screen's arm).
            edit "$src/hadur-core/src/main/java/$pkg/core/move/RamEscape.java" "static final boolean FORCE_CIRCULAR = false;" "static final boolean FORCE_CIRCULAR = true;"
            version="${version}rc" ;;
        ramlearn)
            # RAM-20: the rammer escape dodges every rammer's shots by the aims learned from its bullets (the cloud screen's arm).
            edit "$src/hadur-core/src/main/java/$pkg/core/move/RamEscape.java" "static final boolean FORCE_LEARNED = false;" "static final boolean FORCE_LEARNED = true;"
            version="${version}rl" ;;
        ramknown)
            # RAM-21: every duel opponent is a known rammer: confirmed at the first scan, so rounds 1 and 2 play the escape (the cloud screen's arm).
            edit "$src/hadur-core/src/main/java/$pkg/core/policy/RammerPolicy.java" "public static final boolean FORCE_KNOWN = false;" "public static final boolean FORCE_KNOWN = true;"
            version="${version}rka" ;;
        shoff)
            # BENCH-246 pc-modes-check: MOVE-43's shadow fix off again, to read what it does to team and melee end games.
            edit "$movedesign" "static final boolean KEEP_SHADOWS = true;" "static final boolean KEEP_SHADOWS = false;"
            version="${version}so" ;;
        mimmem)
            # MOVE-33: the learning-gun mimics as aim members.
            edit "$movedesign" "static final boolean MIMIC_MEMBERS = false;" "static final boolean MIMIC_MEMBERS = true;"
            version="${version}mm" ;;
        aimmem)
            # Ships on from 3.20; the arm stays buildable for the older cards.
            grep -qF "static final boolean AIM_MEMBERS = true;" "$movedesign" \
                || edit "$movedesign" "static final boolean AIM_MEMBERS = false;" "static final boolean AIM_MEMBERS = true;"
            version="${version}km" ;;
        noaim)
            edit "$movedesign" "static final boolean AIM_MEMBERS = true;" "static final boolean AIM_MEMBERS = false;"
            version="${version}kx" ;;
        aimp3)
            edit "$aimmembers" "static final double AIM_PRIOR = 0.1;" "static final double AIM_PRIOR = 0.3;"
            version="${version}q3" ;;
        aimp1)
            edit "$aimmembers" "static final double AIM_PRIOR = 0.1;" "static final double AIM_PRIOR = 1.0;"
            version="${version}q1" ;;
        aimbhb)
            # On for the next census (PR #480); the arm stays buildable for the older cards.
            grep -qF "static final boolean AIM_INTERCEPTS = true;" "$movedesign" \
                || edit "$movedesign" "static final boolean AIM_INTERCEPTS = false;" "static final boolean AIM_INTERCEPTS = true;"
            version="${version}ki" ;;
        aimwide)
            grep -qF "static final boolean WIDE = true;" "$aimmembers" \
                || edit "$aimmembers" "static final boolean WIDE = false;" "static final boolean WIDE = true;"
            version="${version}kw" ;;
        icoff)
            # MOVE-52 off: enemy bullets ours met no longer teach the danger views. Suffix nic.
            edit "$movedesign" "static final boolean INTERCEPT_VIEWS = true;" "static final boolean INTERCEPT_VIEWS = false;"
            version="${version}nic" ;;
        sgoff)
            edit "$movedesign" "static final boolean AIM_INTERCEPTS = true;" "static final boolean AIM_INTERCEPTS = false;"
            edit "$aimmembers" "static final boolean WIDE = true;" "static final boolean WIDE = false;"
            version="${version}kj" ;;
        aesrec)
            edit "$movedesign" "static final boolean AES_RECORD = false;" "static final boolean AES_RECORD = true;"
            version="${version}ar" ;;
        oracle)
            edit "$movedesign" "static final boolean ORACLE_RECORD = false;" "static final boolean ORACLE_RECORD = true;"
            version="${version}or" ;;
        skrec)
            edit "$movedesign" "static final boolean SURF_KEY_RECORD = false;" "static final boolean SURF_KEY_RECORD = true;"
            version="${version}kr" ;;
        silent)
            edit "$duel" "public void drive(BotInput in, BotOrders.Builder orders, int level, boolean mayFire) {" \
                "public void drive(BotInput in, BotOrders.Builder orders, int level, boolean mayFire) { mayFire = false;"
            version="${version}si" ;;
        tpost)
            edit "$mctl" "MeleeStrategy.Plan plan = strategy.evaluate(tracker, s.me, s.energy, s.others, s.time);" \
                "MeleeStrategy.Plan plan = s.teammates.isEmpty() ? strategy.evaluate(tracker, s.me, s.energy, s.others, s.time) : MeleeStrategy.Plan.normal();"
            version="${version}tp" ;;
        tfocus)
            edit "$mctl" "FieldGun.Aim aim = gun.aim(s.me, s.energy, s.others, alive, s.time);" \
                "gun.teamFocus = !s.teammates.isEmpty(); FieldGun.Aim aim = gun.aim(s.me, s.energy, s.others, alive, s.time);"
            edit "$fgun" "static final double SHOOTER_BOOST = 1.5;" \
                "static final double SHOOTER_BOOST = 1.5; public boolean teamFocus;"
            edit "$fgun" "if (isolated(e, alive)) w *= ISOLATED_BOOST;" \
                "if (isolated(e, alive)) w *= ISOLATED_BOOST; if (teamFocus) { boolean low = true; for (EnemyInfo o : alive) if (o.energy < e.energy) low = false; if (low) w *= 3.0; }"
            version="${version}tf" ;;
        tfence)
            edit "$tlink" "if (living.isEmpty()) return built;" "if (true || living.isEmpty()) return built;"
            version="${version}tn" ;;
        tshots)
            edit "$core" "scanShot = world.lastScanShot();" \
                "scanShot = world.lastScanShot(); if (teamLink != null) telemetry.emit(\"SC,\" + round + \",\" + in.time() + \",\" + clean(scan.name()) + \",\" + scan.energy() + \",\" + (scanShot == null ? \"-\" : String.valueOf(scanShot.power)));"
            edit "$tlink" "world.onScan(s.name, at, s.energy, s.heading, s.velocity, s.tick, at.distance(in.x(), in.y()));" \
                "world.onScan(s.name, at, s.energy, s.heading, s.velocity, s.tick, at.distance(in.x(), in.y())); System.out.println(\"SL,\" + in.round() + \",\" + s.tick + \",\" + s.name + \",\" + s.energy + \",\" + (world.lastScanShot() == null ? \"-\" : String.valueOf(world.lastScanShot().power)));"
            version="${version}ts" ;;
        tpow|tpowb)
            edit "$mctl" "waves.tick(s.me, s.time, s.gunHeat, alive, gun, s.energy, s.others);" \
                "gun.teamPower = !s.teammates.isEmpty(); waves.tick(s.me, s.time, s.gunHeat, alive, gun, s.energy, s.others);"
            edit "$fgun" "public List<Solution> solutions(" "public boolean teamPower; public List<Solution> solutions("
            if [[ "$a" == tpow ]]; then raise="3.0"; version="${version}tw"; else raise="power + 1.0"; version="${version}tb"; fi
            edit "$fgun" "if (power <= 0) continue;" \
                "if (power <= 0) continue; if (teamPower && energy >= 30) power = Math.min(Math.min(3.0, $raise), MeleeEnergyPolicy.killPower(e.energy));"
            ;;
        gsincein)
            # GUN-50: our real shots since our last hit as a thirteenth anti-surfer attribute.
            version="${version}hx"
            edit "$src/hadur-core/src/main/java/$pkg/core/gun/AntiSurferFormula.java" \
                "public static final boolean SINCE_HIT_INPUT = false;" \
                "public static final boolean SINCE_HIT_INPUT = true;"
            ;;
        gtol)
            version="${version}gt"
            edit "$mseam" "&& Math.abs(Math.toDegrees(in.gunTurnRemaining())) < 0.05" \
                "&& Math.abs(Math.toDegrees(in.gunTurnRemaining())) < $gtolerance"
            ;;
        gstick)
            version="${version}gs"
            edit "$mctl" "FieldGun.Aim aim = gun.aim(s.me, s.energy, s.others, alive, s.time);" \
                "List<EnemyInfo> pool = alive; if (s.teammates.isEmpty() && s.others >= 3 && s.gunHeat > 0 && s.gunHeat <= 0.3 && last != null && alive.contains(last) && last.age(s.time) <= MAX_FIRE_AGE) pool = java.util.Collections.singletonList(last); FieldGun.Aim aim = gun.aim(s.me, s.energy, s.others, pool, s.time);"
            ;;
        gwhy)
            version="${version}gw"
            edit "$mseam" "        MeleeController.Command c = melee.tick(new MeleeController.Situation(" \
                "        if (in.gunHeat() == 0 && in.energy() > 0.1) System.out.println(\"GW,\" + (previous == null ? \"N\" : previous.firePower <= 0 ? (previous.target == null ? \"T\" : \"H\") : Math.abs(Math.toDegrees(in.gunTurnRemaining())) >= $gtolerance ? \"A\" : in.energy() <= previous.firePower ? \"E\" : !tick.mayFire() ? \"P\" : \"F\"));
        MeleeController.Command c = melee.tick(new MeleeController.Situation("
            ;;
        gwin)
            version="${version}gn"
            edit "$fgun" "static final double ISOLATED_RANGE = 350;" \
                "static final double ISOLATED_RANGE = 350; List<Solution> lastAll = new ArrayList<>(); public Aim at(double angle) { double density = 0; Map<String, Double> by = new LinkedHashMap<>(); Map<String, Double> pw = new LinkedHashMap<>(); for (Solution o : lastAll) { if (Math.abs(Angles.normalRelativeAngle(angle - o.angle)) <= o.tolerance) { density += o.weight; by.merge(o.target, o.weight, Double::sum); pw.put(o.target, o.power); } } String t = null; double top = -1; for (Map.Entry<String, Double> e : by.entrySet()) if (e.getValue() > top) { top = e.getValue(); t = e.getKey(); } return t == null ? null : new Aim(angle, pw.get(t), density, t, false); }"
            edit "$fgun" "List<Solution> all = solutions(me, energy, others, alive, now);" \
                "List<Solution> all = solutions(me, energy, others, alive, now); lastAll = all;"
            edit "$mctl" "public boolean learnedAim;" "public boolean learnedAim; public double fireNow;"
            edit "$mctl" "c.firePower = hold ? 0 : power;" \
                "c.firePower = hold ? 0 : power; if (s.teammates.isEmpty() && s.others >= 3 && s.gunHeat == 0) { FieldGun.Aim w = gun.at(s.gunHeading); if (w != null && w.density >= 0.7 * aim.density) { EnemyInfo wt = tracker.get(w.target); double wp = Math.min(w.power, MeleeEnergyPolicy.killPower(wt.energy)); if (wt.age(s.time) <= MAX_FIRE_AGE && s.energy >= MeleeEnergyPolicy.MIN_OWN_ENERGY && s.energy > wp + 0.1) c.fireNow = wp; } }"
            edit "$mseam" "MeleeController.Command previous = lastCommand;" "MeleeController.Command previous = lastCommand; boolean firedNow = false;"
            edit "$mseam" "orders.fire(previous.firePower);" "orders.fire(previous.firePower); firedNow = true;"
            edit "$mseam" "        if (c.target != null && core.diedThisRound(c.target)) ghostTicks++;" \
                "        if (!firedNow && c.fireNow > 0 && in.gunHeat() == 0 && in.energy() > c.fireNow && tick.mayFire()) { orders.fire(c.fireNow); stats.shotsFired++; core.meleeShotFired(); }
        if (c.target != null && core.diedThisRound(c.target)) ghostTicks++;"
            ;;
        tk12|tk21)
            k="${a#tk}"
            version="${version}k${k}"
            edit "$fgun" "public static final int K = 3;" "public static final int K = ${k};"
            ;;
        tshare0)
            version="${version}s0"
            edit "$core" "if (teamLink != null && meleeSeam != null) meleeSeam.mateSightings(teamLink.mateSightings());" \
                "if (false && teamLink != null && meleeSeam != null) meleeSeam.mateSightings(teamLink.mateSightings());"
            ;;
        tlane0)
            version="${version}l0"
            edit "$core" "boolean laneClear = teamLink == null || teamLink.laneClear(raw);" "boolean laneClear = true;"
            ;;
        tmfire)
            version="${version}mb"
            # TMODE-12 ships MATEFIRE since team step C; on older source (--ref) force it on.
            if ! grep -qF "public static final boolean FORCE_MATEFIRE = true;" "$modes"; then
            edit "$modes" "public static final boolean FORCE_MATEFIRE = false;" "public static final boolean FORCE_MATEFIRE = true;"
            fi
            ;;
        tmnofire)
            version="${version}nmb"
            edit "$modes" "public static final boolean FORCE_MATEFIRE = true;" "public static final boolean FORCE_MATEFIRE = false;"
            ;;
        tmhunt)
            version="${version}mh"
            # TMODE-14 ships HUNT; on older source (--ref) force it on.
            if ! grep -qF "public static final boolean FORCE_HUNT = true;" "$modes"; then
            edit "$modes" "public static final boolean FORCE_HUNT = false;" "public static final boolean FORCE_HUNT = true;"
            fi
            ;;
        tmnohunt)
            version="${version}nmh"
            edit "$modes" "public static final boolean FORCE_HUNT = true;" "public static final boolean FORCE_HUNT = false;"
            ;;
        thunt250|thunt200)
            # Both radii, since CLOSE ships on every team (PR #700) and the hunt reads HUNT_CLOSE:
            # on master thunt250 is the shipped build and thunt200 the 200 px arm.
            r="${a#thunt}"; version="${version}hr${r:0:2}"
            edit "$trisk" "static final double HUNT_RADIUS = 350;" "static final double HUNT_RADIUS = $r;"
            if grep -qF "static final double HUNT_CLOSE = 250;" "$trisk"; then
            edit "$trisk" "static final double HUNT_CLOSE = 250;" "static final double HUNT_CLOSE = $r;"
            fi
            ;;
        tmmoves)
            mv="${MOVES:-styles}"
            case "$mv" in
                styles) version="${version}mv"
                    rows='        t.put("HadurB", new Delta(of(Mode.DODGE), of()));
        t.put("HadurDroidC", new Delta(of(Mode.PATH, Mode.MOMENTUM), of()));
        t.put("HadurDroidD", new Delta(of(), of(Mode.CONCORD)));
        t.put("HadurDroidE", new Delta(of(Mode.MATEFIRE), of()));' ;;
                range) version="${version}mr"
                    rows='        t.put("HadurB", new Delta(of(Mode.HUNT), of()));
        t.put("HadurDroidC", new Delta(of(), of(Mode.NEAR)));
        t.put("HadurDroidD", new Delta(of(Mode.CLOSE, Mode.TIGHT), of()));
        t.put("HadurDroidE", new Delta(of(), of(Mode.QUARTERS)));' ;;
                *) echo "tmmoves: unknown MOVES $mv (styles, range)" >&2; exit 2 ;;
            esac
            grep -qF "$pkg.HadurDroidC" "$src/hadur-robot/src/team/HadurTeam.team" \
                || { echo "tmmoves: the team file has no family roster ($src)" >&2; exit 1; }
            printf '%s\n' "package $pkg.core.melee;" "" \
                "import java.util.Collections;" "import java.util.EnumSet;" "import java.util.HashMap;" \
                "import java.util.Map;" "import java.util.Set;" "import $pkg.core.melee.TeamModes.Mode;" "" \
                "/** TMODE-66 (bench build only): a member class's own modes, on top of the enemy team's. */" \
                "final class MemberModes {" \
                "    static final class Delta {" \
                "        final Set<Mode> off, on;" \
                "        Delta(Set<Mode> off, Set<Mode> on) { this.off = off; this.on = on; }" \
                "    }" \
                "    static final Map<String, Delta> TABLE = table();" \
                "    private MemberModes() { }" \
                "    private static Set<Mode> of(Mode... m) {" \
                "        Set<Mode> s = EnumSet.noneOf(Mode.class);" \
                "        Collections.addAll(s, m);" \
                "        return s;" \
                "    }" \
                "    private static Map<String, Delta> table() {" \
                "        Map<String, Delta> t = new HashMap<>();" \
                "$rows" \
                "        return t;" \
                "    }" \
                "    /** The modes this member plays: {@code base} less its off set, plus its on set. */" \
                "    static Set<Mode> apply(String own, Set<Mode> base) {" \
                "        Delta d = own == null ? null : TABLE.get(own.substring(own.lastIndexOf('.') + 1));" \
                "        if (d == null) return base;" \
                "        Set<Mode> s = EnumSet.noneOf(Mode.class);" \
                "        s.addAll(base);" \
                "        s.removeAll(d.off);" \
                "        s.addAll(d.on);" \
                "        return s;" \
                "    }" \
                "}" > "$src/hadur-core/src/main/java/$pkg/core/melee/MemberModes.java"
            edit "$mctl" "    private Set<TeamModes.Mode> modes = TeamModes.NONE;" \
                "    private Set<TeamModes.Mode> modes = TeamModes.NONE;
    private String ownClass;"
            edit "$mctl" "        mover.team(index, name);" "        mover.team(index, name);
        ownClass = TeamModes.key(name);"
            edit "$mctl" "modes = onTeam ? TeamModes.against(alive) : TeamModes.NONE;" \
                "modes = onTeam ? MemberModes.apply(ownClass, TeamModes.against(alive)) : TeamModes.NONE;"
            ;;
        tmtab|tmlock)
            if [[ "$a" == tmtab ]]; then table="${TEAM_MODE_TABLE:-$here/work/team-modes-screen.java}"; version="${version}${TEAM_MODE_SUFFIX:-mt}"
            else table="${TEAM_MODE_LOCKED:-$here/work/team-modes-locked.java}"; version="${version}mk"; fi
            [[ -f "$table" ]] || { echo "ablation $a: no table file $table" >&2; exit 1; }
            # After the shipped entries, so a picked line for a team the table already names wins
            # (team_modes.py --shipped keeps that entry's modes in the line).
            edit_last "$modes" "        return Collections.unmodifiableMap(t);" "$(cat "$table")
        return Collections.unmodifiableMap(t);"
            ;;
        tmpath)
            version="${version}mp"
            # TMODE-28 ships PATH; on older source (--ref) force it on.
            if ! grep -qF "public static final boolean FORCE_PATH = true;" "$modes"; then
            edit "$modes" "public static final boolean FORCE_PATH = false;" "public static final boolean FORCE_PATH = true;"
            # The teams the table already names play PATH on top of their entry.
            sed -i -E 's/^(        t\.put\("[^"]+", of\(.*)\)\);$/\1, Mode.PATH));/' "$modes"
            fi
            ;;
        tmnopath)
            version="${version}nmp"
            edit "$modes" "public static final boolean FORCE_PATH = true;" "public static final boolean FORCE_PATH = false;"
            # Wherever an earlier ablation (tmtnear) left PATH in a named entry.
            sed -i -E '/^        t\.put\(/s/, Mode\.PATH([,)])/\1/' "$modes"
            ;;
        tmdodge)
            version="${version}dg"
            # TMODE-30 ships DODGE; on older source (--ref) force it on.
            if ! grep -qF "public static final boolean FORCE_DODGE = true;" "$modes"; then
            edit "$modes" "public static final boolean FORCE_DODGE = false;" "public static final boolean FORCE_DODGE = true;"
            # The teams the table already names play DODGE on top of their entry.
            sed -i -E 's/^(        t\.put\("[^"]+", of\(.*)\)\);$/\1, Mode.DODGE));/' "$modes"
            fi
            ;;
        tmnododge)
            version="${version}ndg"
            edit "$modes" "public static final boolean FORCE_DODGE = true;" "public static final boolean FORCE_DODGE = false;"
            # Wherever an earlier ablation left DODGE in a named entry.
            sed -i -E '/^        t\.put\(/s/, Mode\.DODGE([,)])/\1/' "$modes"
            ;;
        tmdodgef)
            version="${version}of"
            # TMODE-30 ships OWN_FIRE; on older source force it on.
            grep -qF "static final boolean OWN_FIRE = true;" "$dodge" \
                || edit "$dodge" "static final boolean OWN_FIRE = false;" "static final boolean OWN_FIRE = true;"
            ;;
        tmnoof)
            version="${version}nof"
            edit "$dodge" "static final boolean OWN_FIRE = true;" "static final boolean OWN_FIRE = false;"
            ;;
        tram)
            version="${version}rm"
            edit "$fgun" "if (!finisher && rams(e, me)) continue;" "if (!finisher && !onTeam && rams(e, me)) continue;"
            ;;
        tlaneo)
            version="${version}lo"
            # WEAVE-9 ships since team step C; on older source (--ref) install Ogi's lane as step C benched it.
            if ! grep -qF "static final boolean NARROW_LANE = true;" "$tlink"; then
            edit "$tlink" "        double dx = Math.sin(in.gunHeading());" "        if (true) {
            double gun = in.gunHeading();
            double target = Double.POSITIVE_INFINITY;
            if (world != null) for (EnemyInfo e : world.alive()) {
                if (e.location == null) continue;
                double d = e.location.distance(in.x(), in.y());
                double off = Math.abs(Angles.normalRelativeAngle(Math.atan2(e.location.x - in.x(), e.location.y - in.y()) - gun));
                if (off <= Math.atan2(36, d) && d < target) target = d;
            }
            for (Roster.Mate m : roster.living(in.time())) {
                double d = Math.hypot(m.x() - in.x(), m.y() - in.y());
                if (d >= target) continue;
                double off = Math.abs(Angles.normalRelativeAngle(Math.atan2(m.x() - in.x(), m.y() - in.y()) - gun));
                if (off <= Math.atan2(30, d)) return false;
            }
            return true;
        }
        double dx = Math.sin(in.gunHeading());"
            fi
            ;;
        tlanew)
            version="${version}lw"
            edit "$tlink" "static final boolean NARROW_LANE = true;" "static final boolean NARROW_LANE = false;"
            ;;
        tlane4)
            version="${version}l4"
            edit "$tlink" "            if (across <= half) return false;" "            if (across <= half) return false;
            if (true) continue;"
            ;;
        gk)
            # MGUN-7 ships twelve situations off a team, so on its sources this would change
            # only the team's depth: the screen it stands for is 3.13's (--ref v3.13).
            grep -qF "MELEE_K" "$fgun" && { echo "gk applies to sources before MGUN-7 (use --ref v3.13)" >&2; exit 2; }
            version="${version}gk"
            edit "$fgun" "public static final int K = 3;" "public static final int K = 12;"
            ;;
        mrate)
            version="${version}mr"
            edit "$mctl" "static final long MAX_FIRE_AGE = 5;" "static final long MAX_FIRE_AGE = 8;"
            edit "$src/hadur-core/src/main/java/$pkg/core/melee/MeleeEnergyPolicy.java" \
                "if (ownEnergy > targetEnergy) {" "if (others <= 2 && ownEnergy > targetEnergy) {"
            ;;
        mhold)
            version="${version}mh"
            edit "$fgun" "if (!finisher && rams(e, me)) continue;" \
                "if (!finisher && rams(e, me)) continue; if (!onTeam && others >= 3 && !finisher) continue;"
            ;;
        mpow|mpowb)
            if [[ "$a" == mpow ]]; then raise="3.0"; version="${version}mw"; else raise="power + 1.0"; version="${version}mb"; fi
            edit "$fgun" "if (onTeam) power = MeleeEnergyPolicy.teamPower(power, energy, e.energy);" \
                "if (onTeam) power = MeleeEnergyPolicy.teamPower(power, energy, e.energy); if (!onTeam && others >= 3 && energy >= 30) power = Math.min(Math.min(3.0, $raise), MeleeEnergyPolicy.killPower(e.energy));"
            ;;
        notier)
            # Warm study (docs/bench/k3-warm.md): the stored gun tier no longer raises the shot to full power
            # (POW-1 for T0, POW-3 for T1); POW-2, POW-4 and the rest stand. Only a warm battle has a tier.
            pp="$src/hadur-core/src/main/java/$pkg/core/policy/PowerPolicy.java"
            edit "$pp" "if (gunTier == Tiers.Gun.T0 && enemyEnergy > MIN_ENEMY_ENERGY) return Reason.POW_1;" \
                "if (false && gunTier == Tiers.Gun.T0 && enemyEnergy > MIN_ENEMY_ENERGY) return Reason.POW_1;"
            edit "$pp" "if (gunTier == Tiers.Gun.T1 && enemyEnergy > MIN_ENEMY_ENERGY && enemyDistance <= pow3Range) {" \
                "if (false && gunTier == Tiers.Gun.T1 && enemyEnergy > MIN_ENEMY_ENERGY && enemyDistance <= pow3Range) {"
            version="${version}nt" ;;
        lukewarm)
            # Warm study (docs/bench/k3-warm.md): the stored tier opens the battle, then this battle's evidence decides.
            # Once our rolling hit rate is known within POW_4_MARGIN, POW-1 and POW-3 apply only where POW-4's
            # expected-value comparison would also pick full power; before that they apply as they do on master.
            pp="$src/hadur-core/src/main/java/$pkg/core/policy/PowerPolicy.java"
            edit "$pp" "if (gunTier == Tiers.Gun.T0 && enemyEnergy > MIN_ENEMY_ENERGY) return Reason.POW_1;" \
                "boolean liveSaysNo = !Double.isNaN(ours.value()) && ours.within(POW_4_MARGIN) && !(expectedValue(ours.value(), FULL_POWER) > expectedValue(ours.value(), gunPower)); if (!liveSaysNo && gunTier == Tiers.Gun.T0 && enemyEnergy > MIN_ENEMY_ENERGY) return Reason.POW_1;"
            edit "$pp" "if (gunTier == Tiers.Gun.T1 && enemyEnergy > MIN_ENEMY_ENERGY && enemyDistance <= pow3Range) {" \
                "if (!liveSaysNo && gunTier == Tiers.Gun.T1 && enemyEnergy > MIN_ENEMY_ENERGY && enemyDistance <= pow3Range) {"
            version="${version}lw" ;;
        seedall)
            # K3 ceiling (docs/bench/k3-warm.md): every opponent's seeds are kept after one battle, whatever its
            # score share, so a warm battle starts from a full KNN prior. A measurement build, never a candidate.
            lib="$src/hadur-core/src/main/java/$pkg/core/memory/ProfileLibrary.java"
            edit "$lib" "public static final int SEED_WORTHY_BATTLES = 2;" "public static final int SEED_WORTHY_BATTLES = 1;"
            edit "$lib" "public static final double SEED_WORTHY_SCORE_SHARE = 0.6;" "public static final double SEED_WORTHY_SCORE_SHARE = 2.0;"
            version="${version}sa" ;;
        nostore)
            edit "$book" "distance(gunTier), profile.leadAware(), profile.shielder());" \
                "distance(gunTier), profile.leadAware(), false);"
            version="${version}ns" ;;
        sdmg400)
            edit "$design" "public static final double STAY_DAMAGE = 150;" "public static final double STAY_DAMAGE = 400;"
            version="${version}s4" ;;
        sdmgoff)
            edit "$design" "public static final double STAY_DAMAGE = 150;" "public static final double STAY_DAMAGE = Double.MAX_VALUE;"
            version="${version}s0" ;;
        slistdrop)
            # Gap to 2nd re-pick: the robots named one per line in $SHIELD_DROP leave ShieldListData.
            [[ -n "${SHIELD_DROP:-}" && -f "$SHIELD_DROP" ]] || { echo "slistdrop needs SHIELD_DROP=<file>" >&2; exit 2; }
            # Matched by name alone (SHIELD-26): the entry may record another version of the robot.
            python3 -c 'import sys,re
p,f=sys.argv[1:]
names=[l.split("\t")[0].strip() for l in open(f) if l.strip() and not l.startswith("#")]
s=open(p).read()
for n in names:
    found=re.findall(r"^            \"%s(?: [^\"\n]*)?\",[^\n]*\n" % re.escape(n.split(" ",1)[0]), s, re.M)
    if len(found)!=1: sys.exit("slistdrop: %s is not on the shield list exactly once" % n)
    s=s.replace(found[0],"")
open(p,"w").write(s)' "$listdata" "$SHIELD_DROP" || exit 2
            version="${version}md" ;;
        cfgdrop)
            # Old-lines audit: every config line (ShieldTableData.configs()) of the robots named one per line in
            # $CONFIG_DROP is removed, so the robot plays as if it had no line. Other tables are left alone.
            [[ -n "${CONFIG_DROP:-}" && -f "$CONFIG_DROP" ]] || { echo "cfgdrop needs CONFIG_DROP=<file>" >&2; exit 2; }
            python3 -c 'import sys,re
p,f=sys.argv[1:]
names=[l.split("\t")[0].strip() for l in open(f) if l.strip() and not l.startswith("#")]
s=open(p).read()
a=s.index("static String[] configs()"); b=s.index("        };", a)
body=s[a:b]
for n in names:
    pat=re.compile(r"^            \"[^\" ]+ %s\",[^\n]*\n" % re.escape(n), re.M)
    if not pat.search(body): sys.exit("cfgdrop: %s has no config line" % n)
    body=pat.sub("", body)
open(p,"w").write(s[:a]+body+s[b:])' "$tabledata" "$CONFIG_DROP" || exit 2
            version="${version}${CONFIG_SUFFIX:-cfd}" ;;
        slistadd)
            # Mode table v1 (docs/plan-shield-quality.md): the robots named one per line in the file
            # $SHIELD_ADD (a pick TSV's first column; blank lines and # lines skipped) join the shield list.
            [[ -n "${SHIELD_ADD:-}" && -f "$SHIELD_ADD" ]] || { echo "slistadd needs SHIELD_ADD=<file>" >&2; exit 2; }
            add="$(python3 -c 'import sys,json
names=[l.split("\t")[0].strip() for l in open(sys.argv[1]) if l.strip() and not l.startswith("#")]
print("".join("            %s,\n" % json.dumps(n) for n in dict.fromkeys(names)), end="")' "$SHIELD_ADD")"
            [[ -n "$add" ]] || { echo "slistadd: $SHIELD_ADD names no robot" >&2; exit 2; }
            printf '%s' "$add" | python3 -c 'import sys; p=sys.argv[1]; a=sys.stdin.read(); s=open(p).read(); k=s.rindex("        };"); open(p,"w").write(s[:k]+a+s[k:])' "$listdata"
            version="${version}mt" ;;
        sdodge)
            edit "$movedesign" "static final boolean SHOT_DODGE = false;" "static final boolean SHOT_DODGE = true;"
            version="${version}sg" ;;
        sdplan)
            edit "$movedesign" "static final boolean SHOT_DODGE_PLAN = false;" "static final boolean SHOT_DODGE_PLAN = true;"
            version="${version}sp" ;;
        sdkeep0)
            edit "$src/hadur-core/src/main/java/$pkg/core/move/ShotDodgePlanner.java" "public static final boolean KEEP_AWAY = true;" "public static final boolean KEEP_AWAY = false;"
            version="${version}k0" ;;
        sdplanlist)
            # DODGE-4: per-opponent planner entries; a bare name learns its expert (-1).
            [[ -n "${SHOT_DODGE_PLAN:-}" && -f "$SHOT_DODGE_PLAN" ]] || { echo "sdplanlist needs SHOT_DODGE_PLAN=<file>" >&2; exit 2; }
            add="$(python3 -c 'import sys,json,re
out=[]
for l in open(sys.argv[1]):
    l=l.split("\t")[0].strip()
    if not l or l.startswith("#"): continue
    out.append(l if re.match(r"^-?\d+ ", l) else "-1 "+l)
print("".join("            %s,\n" % json.dumps(n) for n in dict.fromkeys(out)), end="")' "$SHOT_DODGE_PLAN")"
            [[ -n "$add" ]] || { echo "sdplanlist: $SHOT_DODGE_PLAN has no line" >&2; exit 2; }
            printf '%s' "$add" | python3 -c 'import sys; p,m=sys.argv[1:]; a=sys.stdin.read(); s=open(p).read(); k=s.index("        };", s.index("static String[] %s()" % m)); open(p,"w").write(s[:k]+a+s[k:])' "$tabledata" dodgePlans
            version="${version}sp2" ;;
        sgo|sgo2)
            edit "$movedesign" "static final boolean STOP_AND_GO = false;" "static final boolean STOP_AND_GO = true;"
            if [[ "$a" == sgo2 ]]; then
                edit "$movedesign" "static final int STOP_AND_GO_PREFIRE = 1;" "static final int STOP_AND_GO_PREFIRE = 2;"
                version="${version}ws"
            else version="${version}wp"; fi ;;
        smovelist|saimlist|sdodgelist|sgolist|sgo2list|hjlist|gslist|sx4list|sx0list|szlist|sklist|fllist|mmlist|fplist|x5list|rplist|rclist|mirofflist|sfloorlist|pcaplist|pcap5list|hflist|pblist|vjlist|sblist|dplist|hplist|fgaplist|sgflist|gmxlist|hfllist|rslist|cslist|rhlist|rwlist|orlist|rflist|rfanlist|rbendlist|rlearnlist|rknownlist|pmlist|pmxlist|aimwlist|hoflist|fglist|copylist|stinylist|sbklist|srblist|syldlist|ssteplist|sfirelist|cfglist)
            # Shield part 2 (docs/plan-shield-quality.md): per-opponent opening drive or shipped aims;
            # the mode table's simple-aim dodge (DODGE-3).
            if [[ "$a" == smovelist ]]; then file="${SHIELD_MOVE:-}"; method="moves"; version="${version}mv"
            elif [[ "$a" == saimlist ]]; then file="${SHIELD_AIM:-}"; method="aims"; version="${version}ak"
            elif [[ "$a" == sdodgelist ]]; then file="${SHOT_DODGE:-}"; method="dodges"; version="${version}dg"
            elif [[ "$a" == sgolist ]]; then file="${STOP_GO:-}"; method="stopGos"; version="${version}wl"
            elif [[ "$a" == hjlist ]]; then file="${HEAT_JIT:-}"; method="heatJits"; version="${version}hl"
            elif [[ "$a" == gslist ]]; then file="${GUN_STACK:-}"; method="gunStacks"; version="${version}gl"
            elif [[ "$a" == sx4list ]]; then file="${SHIELD_EXIT4:-}"; method="exitLates"; version="${version}x4"
            elif [[ "$a" == sx0list ]]; then file="${SHIELD_EXIT0:-}"; method="exitOffs"; version="${version}x0"
            elif [[ "$a" == stinylist ]]; then file="${SHIELD_TINY:-}"; method="tinies"; version="${version}ty"
            elif [[ "$a" == sbklist ]]; then file="${SHIELD_BREAK:-}"; method="closeBreaks"; version="${version}${SHIELD_BREAK_SUFFIX:-kb}"
            elif [[ "$a" == srblist ]]; then file="${SHIELD_BAIL:-}"; method="roundBails"; version="${version}${SHIELD_BAIL_SUFFIX:-rb}"
            elif [[ "$a" == sfirelist ]]; then file="${SHIELD_FIRE:-}"; method="shieldFires"; version="${version}${SHIELD_FIRE_SUFFIX:-sfi}"
            elif [[ "$a" == ssteplist ]]; then file="${SHIELD_STEP:-}"; method="shieldSteps"; version="${version}${SHIELD_STEP_SUFFIX:-stp}"
            elif [[ "$a" == syldlist ]]; then file="${SHIELD_YIELD:-}"; method="closeYields"; version="${version}ky"
            elif [[ "$a" == szlist ]]; then file="${SHIELD_STILL:-}"; method="stills"; version="${version}zl"
            elif [[ "$a" == sklist ]]; then file="${SURF_KEY:-}"; method="surfKeys"; version="${version}kl"
            elif [[ "$a" == fllist ]]; then file="${FLAT_ON:-}"; method="flatOns"; version="${version}fq"
            elif [[ "$a" == sfloorlist ]]; then file="${SHIELD_FLOOR:-}"; method="shieldFloors"; version="${version}sf"
            elif [[ "$a" == pcaplist ]]; then file="${POWER_CAP:-}"; method="powerCaps"; version="${version}pk"
            elif [[ "$a" == pcap5list ]]; then file="${POWER_CAP5:-}"; method="powerCapHalves"; version="${version}p5"
            elif [[ "$a" == hflist ]]; then file="${HARD_FIRE:-}"; method="hardFires"; version="${version}hf"
            elif [[ "$a" == pblist ]]; then file="${POWER_BAND:-}"; method="powerBands"; version="${version}pb"
            elif [[ "$a" == dplist ]]; then file="${DIST_PIN:-}"; method="distPins"; version="${version}${DIST_PIN_SUFFIX:-dn}"
            elif [[ "$a" == fgaplist ]]; then file="${FIRE_GAP:-}"; method="fireGaps"; version="${version}${FIRE_GAP_SUFFIX:-fgp}"
            elif [[ "$a" == sgflist ]]; then file="${STATIC_GF:-}"; method="staticGfs"; version="${version}${STATIC_GF_SUFFIX:-sgf}"
            elif [[ "$a" == hplist ]]; then file="${HARD_PIN:-}"; method="hardDistPins"; version="${version}${HARD_PIN_SUFFIX:-hp}"
            elif [[ "$a" == cslist ]]; then file="${CONTACT_SLIDE:-}"; method="contactSlides"; version="${version}${CONTACT_SLIDE_SUFFIX:-ct}"
            elif [[ "$a" == gmxlist ]]; then file="${GUN_MIX:-}"; method="gunMixes"; version="${version}${GUN_MIX_SUFFIX:-gmx}"
            elif [[ "$a" == hfllist ]]; then file="${HOLD_FLAT:-}"; method="holdFlats"; version="${version}${HOLD_FLAT_SUFFIX:-hfl}"
            elif [[ "$a" == rslist ]]; then file="${REGIME_SWITCH:-}"; method="regimeSwitches"; version="${version}${REGIME_SWITCH_SUFFIX:-rs}"
            elif [[ "$a" == vjlist ]]; then file="${VEL_JITTER:-}"; method="velocityJitters"; version="${version}vj"
            elif [[ "$a" == sblist ]]; then file="${SPEED_BAND:-}"; method="speedBands"; version="${version}sb"
            elif [[ "$a" == mirofflist ]]; then file="${MIRROR_OFF:-}"; method="mirrorOffs"; version="${version}mo"
            elif [[ "$a" == mmlist ]]; then file="${MIMIC_ON:-}"; method="mimicOns"; version="${version}mq"
            elif [[ "$a" == fplist ]]; then file="${FULL_OFF:-}"; method="fullOffs"; version="${version}fp"
            elif [[ "$a" == x5list ]]; then file="${X5_POWER:-}"; method="x5Powers"; version="${version}x5"
            elif [[ "$a" == rplist ]]; then file="${RACE_POWER:-}"; method="racePowers"; version="${version}${RACE_POWER_SUFFIX:-rp}"
            elif [[ "$a" == rclist ]]; then file="${RAM_CIRC:-}"; method="ramCircs"; version="${version}rcl"
            elif [[ "$a" == rhlist ]]; then file="${RAM_HEAVY:-}"; method="ramHeavies"; version="${version}rh"
            elif [[ "$a" == rfanlist ]]; then file="${RAM_FAN:-}"; method="ramFans"; version="${version}rfn"
            elif [[ "$a" == rbendlist ]]; then file="${RAM_BEND:-}"; method="ramBends"; version="${version}rbd"
            elif [[ "$a" == rlearnlist ]]; then file="${RAM_LEARN:-}"; method="ramLearns"; version="${version}rln"
            elif [[ "$a" == rknownlist ]]; then file="${RAM_KNOWN:-}"; method="ramKnowns"; version="${version}rkn"
            elif [[ "$a" == pmlist ]]; then file="${PM_MIMIC:-}"; method="patternMimics"; version="${version}pm"
            elif [[ "$a" == pmxlist ]]; then file="${PM_MEGAS:-}"; method="patternMegas"; version="${version}pmx"
            elif [[ "$a" == aimwlist ]]; then file="${AIM_WEIGHT:-}"; method="aimWeights"; version="${version}qw"
            elif [[ "$a" == hoflist ]]; then file="${HEAD_ON_FLOOR:-}"; method="headOnFloors"; version="${version}hof"
            elif [[ "$a" == fglist ]]; then file="${FREE_GUN_LIST:-}"; method="freeGuns"; version="${version}fgl"
            elif [[ "$a" == copylist ]]; then file="${COPY_LIST:-}"; method="copies"; version="${version}${COPY_SUFFIX:-cpl}"
            elif [[ "$a" == cfglist ]]; then file="${CONFIG:-}"; method="configs"; version="${version}${CONFIG_SUFFIX:-cfg}"
            elif [[ "$a" == rwlist ]]; then file="${RAM_WAIT:-}"; method="ramWaits"; version="${version}rwl"
            elif [[ "$a" == rflist ]]; then file="${RAM_FLEE:-}"; method="ramFlees"; version="${version}${RAM_FLEE_SUFFIX:-rf}"
            elif [[ "$a" == orlist ]]; then file="${STEADY_ORBIT:-}"; method="steadyOrbits"; version="${version}or"
            else file="${STOP_GO2:-}"; method="stopGoShifts"; version="${version}wm"; fi
            [[ -n "$file" && -f "$file" ]] || { echo "$a needs SHIELD_MOVE / SHIELD_AIM / SHOT_DODGE / STOP_GO / STOP_GO2 / HEAT_JIT / GUN_STACK / SHIELD_EXIT4 / SHIELD_EXIT0 / SHIELD_STILL / SURF_KEY / FLAT_ON / MIMIC_ON / FULL_OFF / X5_POWER / RACE_POWER / MIRROR_OFF / VEL_JITTER / SPEED_BAND / DIST_PIN / HARD_PIN / FIRE_GAP / STATIC_GF / CONTACT_SLIDE / RAM_HEAVY / RAM_FAN / RAM_BEND / PM_MIMIC / PM_MEGAS / AIM_WEIGHT / COPY_LIST / SHIELD_TINY / SHIELD_BAIL / SHIELD_STEP / SHIELD_FIRE / RAM_WAIT / STEADY_ORBIT / CONFIG=<file>" >&2; exit 2; }
            # Every key of every line must be a Knob of the committed code, or the line would be ignored.
            [[ "$a" != cfglist ]] || python3 - "$file" "$src/hadur-core/src/main/java/hadur117/core/shieldmode/Knob.java" <<'PYEOF' || exit 2
import re,sys
known=set(re.findall(r'^\s*[A-Z][A-Z0-9_]*\(\s*"([^"]+)"', open(sys.argv[2]).read(), re.M))
bad=[]
for l in open(sys.argv[1]):
    l=l.split("\t")[0].strip()
    if not l or l.startswith("#"): continue
    head=l.split(None,1)[0]
    for kv in head.split(","):
        k,eq,v=kv.partition("=")
        if not eq or not v or k not in known: bad.append((k or kv or "(empty)",l))
if bad:
    sys.stderr.write("cfglist: keys the committed code does not know (the line would be dropped): %s\n" % ", ".join(sorted({k for k,_ in bad})))
    sys.exit(1)
PYEOF
            # GROUP-1: a robot with any line of its own leaves its settings group whole, so a line holding only the tested
            # key puts a group robot back on the settings it had before the group. Said aloud, not refused: an arm may mean it.
            [[ "$a" != cfglist ]] || python3 - "$file" "$tabledata" <<'PYEOF'
import os,re,sys
group=os.path.join(os.path.dirname(sys.argv[2]),"ShieldGroupData.java")
if os.path.isfile(group):
    text=open(group).read()
    keys=set(re.findall(r'([a-z]+\.[a-z0-9-]+)=',"".join(re.findall(r'new Group\("[^"]*", "([^"]*)"',text))))
    members=set(re.findall(r'^\s*"([^"=]+)",?\s*$',text,re.M))
    table=open(sys.argv[2]).read()
    table=table[table.index("static String[] configs()"):]
    own={m.split(" ",1)[1] for m in re.findall(r'^\s*"([^" ]*=[^" ]* [^"]+)"',table,re.M)}
    given={}
    for l in open(sys.argv[1]):
        l=l.split("\t")[0].strip()
        if l and not l.startswith("#") and " " in l:
            head,name=l.split(None,1)
            given.setdefault(name,set()).update(kv.partition("=")[0] for kv in head.split(","))
    def named(n,s): return n in s or n.split(" ",1)[0] in s
    lost=sorted(n for n,k in given.items() if named(n,members) and not named(n,own) and not keys<=k)
    if lost:
        sys.stderr.write("cfglist: WARNING: %d robot(s) play a settings group and lose all of it to this line, which leaves out some of its keys (%s): %s%s\n"
            % (len(lost),", ".join(sorted(keys)),", ".join(lost[:5])," ..." if len(lost)>5 else ""))
PYEOF
            add="$(python3 -c 'import sys,json
lines=[l.split("\t")[0].strip() for l in open(sys.argv[1]) if l.strip() and not l.startswith("#")]
print("".join("            %s,\n" % json.dumps(n) for n in dict.fromkeys(lines)), end="")' "$file")"
            [[ -n "$add" ]] || { echo "$a: $file has no line" >&2; exit 2; }
            # The lines go in on stdin, not argv: a whole-field list (1,212 names, ~48 KB) is past Windows' 32 KB
            # command line, where Git Bash then fails the step with exit 126 (pc-tailor-field, 2026-11-05).
            printf '%s' "$add" | python3 -c 'import sys; p,m=sys.argv[1:]; a=sys.stdin.read(); s=open(p).read(); k=s.index("        };", s.index("static String[] %s()" % m)); open(p,"w").write(s[:k]+a+s[k:])' "$tabledata" "$method"
            ;;
        strim)
            # 3.13: the 22 robots 3.13's shield lost to in both gate runs leave the list.
            for r in "trab.Crusader 0.1.7" "kid.Toa .0.5" "mladjo.Grrrrr 0.9" "tw.Exterminator 1.0" "suh.micro.MirrorPM 1.00" "cf.proto.Shiva 2.2" "ary.SMG 1.01" "wilson.Chameleon 0.91" "cx.micro.Smoke 0.96" "davidalves.net.DuelistMicroMkII 1.1" "AIR.iRobot 1.0" "starpkg.StarViewerZ 1.26" "rcb.Vanessa03 0" "kawigi.mini.Coriantumr 1.1" "ary.mini.Nimi 1.0" "DM.mega.Bezier 1.618fprrr" "brainfade.Fallen 0.63" "stelo.Randomness 1.1" "simonton.micro.GFMicro 1.0" "apv.NanoLauLectrikTheCannibal 1.1" "mnt.AHEB 0.6a" "nat.Hikari dev0001"; do
                edit "$listdata" "\"$r\"," '"",'
            done
            version="${version}tr" ;;
        shold|slearn|smode|sstay|sturn|swall|strial|sprior|smove|srec|sstill|scheap|sratio|snull)
            # One switch of shieldmode.ShieldDesign (SHIELD-8 to SHIELD-12) added to SHIPPED.
            case "$a" in
                shold) flag=hold; suffix=sh ;;
                slearn) flag=learn; suffix=sl ;;
                smode) flag=mode; suffix=sm ;;
                sstay) flag=stay; suffix=ss ;;
                sturn) flag=turn; suffix=st ;;
                swall) flag=wall; suffix=sw ;;
                strial) flag=trial; suffix=sy ;;
                sprior) flag=prior; suffix=sq ;;
                smove) flag=move; suffix=sv ;;
                srec) flag=rec; suffix=sk ;;
                sstill) flag=still; suffix=sz ;;
                scheap) flag=cheap; suffix=sc ;;
                sratio) flag=ratio; suffix=sr ;;
                snull) flag=all; suffix=sn ;;
            esac
            edit "$design" 'public static final ShieldDesign SHIPPED = parse("' \
                "public static final ShieldDesign SHIPPED = parse(\"$flag,"
            version="${version}${suffix}" ;;
        turnlog)
            # BENCH-617: the robot writes each long turn's wall time (TURNT) and running totals (TURNS). Suffix tl.
            edit "$robot" "static final boolean TURN_LOG = false;" "static final boolean TURN_LOG = true;"
            version="${version}tl" ;;
        hadak)
            # BENCH-676: Hadak in place of the tree for every opponent with no knn.engine line. Suffix hk.
            edit "$duel" "c.get(Knob.KNN_ENGINE, 0.0)" "c.get(Knob.KNN_ENGINE, 2.0)"
            version="${version}hk" ;;
        sidle)
            # SHIELD-66 on for every shield opponent with no shd.idle-aim line: no attack-aim search while the
            # shield holds its attack. Suffix si.
            edit "$shieldmode" "public static final boolean IDLE_AIM_OFF = false;" "public static final boolean IDLE_AIM_OFF = true;"
            version="${version}si" ;;
        g24)
            # Melee Stage 2 (docs/plan-melee-top5.md): Ogi's 24 situations an opponent off a team,
            # not MGUN-7's 12. A team keeps its own K. Suffix g4.
            edit "$fgun" "public static final int MELEE_K = 12;" "public static final int MELEE_K = 24;"
            version="${version}g4" ;;
        pogi|ogi300)
            # Melee firepower (docs/plan-melee-top5.md, MGUN-13, MGUN-16): Ogi's crowd power and its
            # 300 px reach, off a team only; duel and team fixtures bit for bit. Both ship on (BENCH-118,
            # 3.19), so on master each builds the robot as it is.
            case "$a" in
                pogi) flag=CROWD_OGI; suffix=po ;;
                ogi300) flag=OGI_WIDE; suffix=ow ;;
            esac
            grep -q "public static final boolean $flag = true;" \
                "$src/hadur-core/src/main/java/$pkg/core/melee/MeleeEnergyPolicy.java" ||
            edit "$src/hadur-core/src/main/java/$pkg/core/melee/MeleeEnergyPolicy.java" \
                "public static final boolean $flag = false;" "public static final boolean $flag = true;"
            version="${version}${suffix}" ;;
        mdmg)
            # Diamond-inspired crowd movement (MMOVE-22 damage memory), off a team only; duel and team
            # fixtures bit for bit. MMOVE-22 ships on from 3.21 (pc-melee-dia dm +0.43 +- 0.17, PR #503),
            # so on master mdmg builds the robot as it is.
            flag=MELEE_DAMAGE_MEMORY; suffix=dm
            grep -q "public static final boolean $flag = true;" \
                "$src/hadur-core/src/main/java/$pkg/core/melee/MinimumRiskMovement.java" ||
            edit "$src/hadur-core/src/main/java/$pkg/core/melee/MinimumRiskMovement.java" \
                "public static final boolean $flag = false;" "public static final boolean $flag = true;"
            version="${version}${suffix}" ;;
        mcross)
            # ScalarR-inspired learning (MMOVE-19): the melee
            # surfer also learns each shooter's aim from its hits on other opponents, off a team
            # only; duel and team fixtures bit for bit. Suffix xh. Ships on from 3.21 (pc-melee-scal
            # +0.19 +- 0.14, PR #484), so on master xh builds the robot as it is.
            grep -q "public static final boolean MELEE_CROSS = true;" \
                "$src/hadur-core/src/main/java/$pkg/core/melee/MeleeController.java" ||
            edit "$src/hadur-core/src/main/java/$pkg/core/melee/MeleeController.java" \
                "public static final boolean MELEE_CROSS = false;" "public static final boolean MELEE_CROSS = true;"
            version="${version}xh" ;;
        mhard)
            # MGUN-29 hit harder while the field is full (docs/requirements/melee.md): off a team with
            # 7+ opponents alive and 50+ own energy, non-finisher shots fire 3 with no lead cap. Off on
            # master. Duel and team fixtures bit for bit. Suffix hd.
            edit "$src/hadur-core/src/main/java/$pkg/core/melee/MeleeEnergyPolicy.java" \
                "public static final boolean OPENING_HARD = false;" "public static final boolean OPENING_HARD = true;"
            version="${version}hd" ;;
        mendwall)
            # MEND-17 (docs/requirements/melee.md): the melee final duel's wall smoothing reaches 220 px, not the duel's
            # 160, so the duel stays off the walls. Off a team, after the hand-off only. Off on master (0).
            # Duel and team fixtures bit for bit. Suffix wd.
            edit "$src/hadur-core/src/main/java/$pkg/core/duel/DuelController.java" \
                "public static final double MEND_WALL_STICK = 0.0;" "public static final double MEND_WALL_STICK = 220.0;"
            version="${version}wd" ;;
        mendk)
            # MEND-18 (docs/requirements/melee.md): the melee final duel's gun averages over 200 neighbours, not its own.
            # Off a team, after the hand-off only. Off on master (0). Suffix wk.
            edit "$src/hadur-core/src/main/java/$pkg/core/duel/DuelController.java" \
                "public static final int MEND_GUN_K = 0;" "public static final int MEND_GUN_K = 200;"
            version="${version}wk" ;;
        mendd)
            # MEND-18: the melee final duel's gun needs 20 points before it aims by its data. Suffix wm.
            edit "$src/hadur-core/src/main/java/$pkg/core/duel/DuelController.java" \
                "public static final int MEND_GUN_DATA_MIN = 0;" "public static final int MEND_GUN_DATA_MIN = 20;"
            version="${version}wm" ;;
        mfloor3|mfloor3l)
            # MGUN-50 (docs/requirements/melee.md): off a team with exactly two opponents alive, a non-finisher
            # shot is raised to power 1.5 (mfloor3) or 1.0 (mfloor3l), capped by what kills the target and a
            # sixth of own energy, with 20+ own energy. Off on master. Duel and team fixtures bit for bit.
            # Suffix fa (1.5) or fb (1.0).
            edit "$src/hadur-core/src/main/java/$pkg/core/melee/MeleeEnergyPolicy.java" \
                "public static final boolean TWO_LEFT_FLOOR = false;" "public static final boolean TWO_LEFT_FLOOR = true;"
            if [ "$a" = "mfloor3l" ]; then
                edit "$src/hadur-core/src/main/java/$pkg/core/melee/MeleeEnergyPolicy.java" \
                    "static final double TWO_LEFT_POWER = 1.5;" "static final double TWO_LEFT_POWER = 1.0;"
                version="${version}fb"
            else
                version="${version}fa"
            fi ;;
        raceauto)
            # POW-35 (docs/requirements/duel.md): in a 1v1 the energy race of POW-17 starts by itself from round 3, once
            # 40 of our shots have resolved and fewer than 1 in 8 hit. Off on master. Suffix rg.
            edit "$src/hadur-core/src/main/java/$pkg/core/duel/DuelController.java" \
                "public static final boolean AUTO_RACE = false;" "public static final boolean AUTO_RACE = true;"
            version="${version}rg" ;;
        mswing)
            # MEND-7 (docs/requirements/melee.md): the melee final duel's energy race plays for 150, a melee
            # round's last duel, not 1v1's 80. Off a team, after the hand-off only. Off on master (80).
            # Duel and team fixtures bit for bit. Suffix mz.
            edit "$src/hadur-core/src/main/java/$pkg/core/duel/DuelController.java" \
                "public static final double ENDGAME_RACE_SWING = 80.0;" "public static final double ENDGAME_RACE_SWING = 150.0;"
            version="${version}mz" ;;
        msmooth)
            # MGUN-30 smooth power (docs/requirements/melee.md): off a team with two or more opponents,
            # a non-finisher shot fires 1300 / the closest robot's distance, capped by own energy / 6,
            # / 15 beyond 325 px and the strongest opponent's energy, in place of the band table. Off on
            # master. Duel and team fixtures bit for bit. Suffix smp.
            edit "$src/hadur-core/src/main/java/$pkg/core/melee/MeleeEnergyPolicy.java" \
                "public static final boolean SMOOTH_POWER = false;" "public static final boolean SMOOTH_POWER = true;"
            version="${version}smp" ;;
        mline)
            # MMOVE-32 line-up (docs/requirements/melee.md): off a team with two opponents left, the mover
            # pays for the angle the two enemies make at a point. Duel and team fixtures bit for bit. Suffix ln.
            edit "$src/hadur-core/src/main/java/$pkg/core/melee/MinimumRiskMovement.java" \
                "public static final boolean LINE_UP = false;" "public static final boolean LINE_UP = true;"
            version="${version}ln" ;;
        mclose)
            # Melee closest-robot factor 4 in place of 2 (MMOVE-37 ledger row, nearest-shooter read): a candidate
            # where Hadur would be an opponent's nearest robot pays double what master charges. The constant is
            # shared with the team's closest-robot risk, so a team fixture is NOT unchanged: use this arm on
            # melee benches only. Duel fixtures bit for bit. Suffix cq.
            edit "$src/hadur-core/src/main/java/$pkg/core/melee/MinimumRiskMovement.java" \
                "static final double CLOSEST_FACTOR = 2.0;" "static final double CLOSEST_FACTOR = 4.0;"
            version="${version}cq" ;;
        mlpath)
            # MMOVE-38 time-resolved lane price: off a team with three or more opponents, a reranked destination's
            # drive is checked against lane shots fired on each of six ticks (0-25) of the next 30; the expected
            # hits join its wave damage. Duel and team fixtures bit for bit. Suffix lp.
            edit_or_on "$src/hadur-core/src/main/java/$pkg/core/melee/MinimumRiskMovement.java" \
                "public static final boolean LANE_PATH = false;" "public static final boolean LANE_PATH = true;"
            version="${version}lp" ;;
        mwallpts)
            # MMOVE-72: off a team with three or more opponents alive, up to two points 50 px off the nearest wall (straight
            # out and 150 px along it either way, when the wall is within 350 px and no opponent within 250 px of the
            # point) join the destinations driven. Duel and team fixtures bit for bit. Suffix wpt.
            edit_or_on "$src/hadur-core/src/main/java/$pkg/core/melee/MinimumRiskMovement.java" \
                "public static final boolean WALL_POINTS = false;" "public static final boolean WALL_POINTS = true;"
            version="${version}wpt" ;;
        mwallpts2)
            # MMOVE-72 with the gated wall cut (MMOVE-71 at 60% within 250 px): the wall points join the destinations and
            # their enemy risk is cut while no opponent is near. Suffix wpq.
            for k in "WALL_POINTS" "WALL_GATE"; do
                edit_or_on "$src/hadur-core/src/main/java/$pkg/core/melee/MinimumRiskMovement.java" \
                    "public static final boolean $k = false;" "public static final boolean $k = true;"
            done
            edit "$src/hadur-core/src/main/java/$pkg/core/melee/MinimumRiskMovement.java" \
                "static final double WALL_GATE_K = 0.2;" "static final double WALL_GATE_K = 0.6;"
            edit "$src/hadur-core/src/main/java/$pkg/core/melee/MinimumRiskMovement.java" \
                "static final double WALL_GATE_EDGE = 150;" "static final double WALL_GATE_EDGE = 250;"
            version="${version}wpq" ;;
        mwallgate)
            # MMOVE-71: off a team with three or more opponents alive, the enemy part of a destination's risk is cut by up
            # to 20% near a wall while no opponent stands within 250 px of it (all of it from 500 px). Duel and team
            # fixtures bit for bit. Suffix wg.
            edit_or_on "$src/hadur-core/src/main/java/$pkg/core/melee/MinimumRiskMovement.java" \
                "public static final boolean WALL_GATE = false;" "public static final boolean WALL_GATE = true;"
            version="${version}wg" ;;
        mwallgate2)
            # MMOVE-71 stronger: the cut up to 60% within 250 px of a wall (the 20% / 150 px arm left the wall distance
            # where it was). Duel and team fixtures bit for bit. Suffix wh.
            edit_or_on "$src/hadur-core/src/main/java/$pkg/core/melee/MinimumRiskMovement.java" \
                "public static final boolean WALL_GATE = false;" "public static final boolean WALL_GATE = true;"
            edit "$src/hadur-core/src/main/java/$pkg/core/melee/MinimumRiskMovement.java" \
                "static final double WALL_GATE_K = 0.2;" "static final double WALL_GATE_K = 0.6;"
            edit "$src/hadur-core/src/main/java/$pkg/core/melee/MinimumRiskMovement.java" \
                "static final double WALL_GATE_EDGE = 150;" "static final double WALL_GATE_EDGE = 250;"
            version="${version}wh" ;;
        mmomentum)
            # MMOVE-70: off a team, the wave check prices each reranked destination along the drive the robot really
            # flies (heading, velocity, turn rate, brake, the 4 px a tick turn cap), in place of a straight drive from a
            # standstill. Duel and team fixtures bit for bit. Suffix mo.
            edit_or_on "$src/hadur-core/src/main/java/$pkg/core/melee/MinimumRiskMovement.java" \
                "public static final boolean MOMENTUM_SOLO = false;" "public static final boolean MOMENTUM_SOLO = true;"
            version="${version}mo" ;;
        mkeep)
            # MMOVE-69: off a team with three or four opponents alive, a destination within 450 px of an opponent pays
            # a pull scaled by that opponent's gun readiness (from the tracker's own last fire event) and energy. Duel and team fixtures bit for bit. Suffix kq.
            edit_or_on "$src/hadur-core/src/main/java/$pkg/core/melee/MinimumRiskMovement.java" \
                "public static final boolean KEEP_APART = false;" "public static final boolean KEEP_APART = true;"
            version="${version}kq" ;;
        mbehind)
            # MMOVE-68: off a team with three or more opponents, up to two points just behind another opponent as
            # seen from the nearest one join the reranked destinations. Duel and team fixtures bit for bit. Suffix bh.
            edit_or_on "$src/hadur-core/src/main/java/$pkg/core/melee/MinimumRiskMovement.java" \
                "public static final boolean BEHIND = false;" "public static final boolean BEHIND = true;"
            version="${version}bh" ;;
        mlpool)
            # MMOVE-40: the lane price (mlpath) over a spread rerank set: the reranked destinations are at least 0.6 rad
            # apart in bearing from Hadur where the pool allows. Duel and team fixtures bit for bit. Suffix lq.
            edit_or_on "$src/hadur-core/src/main/java/$pkg/core/melee/MinimumRiskMovement.java" \
                "public static final boolean LANE_PATH = false;" "public static final boolean LANE_PATH = true;"
            edit_or_on "$src/hadur-core/src/main/java/$pkg/core/melee/MinimumRiskMovement.java" \
                "public static final boolean LANE_POOL = false;" "public static final boolean LANE_POOL = true;"
            version="${version}lq" ;;
        mlready)
            # MMOVE-39: the time-resolved lane price (mlpath) with each shooter's shots timed from its last seen shot
            # and its gun cooling, in place of six uniform fire ticks. Duel and team fixtures bit for bit. Suffix lr.
            edit_or_on "$src/hadur-core/src/main/java/$pkg/core/melee/MinimumRiskMovement.java" \
                "public static final boolean LANE_PATH = false;" "public static final boolean LANE_PATH = true;"
            edit_or_on "$src/hadur-core/src/main/java/$pkg/core/melee/MinimumRiskMovement.java" \
                "public static final boolean LANE_PATH_READY = false;" "public static final boolean LANE_PATH_READY = true;"
            version="${version}lr" ;;
        mlpoolk)
            # MMOVE-41: the spread lane price (mlpool) with the wave score's damage weight 4.5 in place of 3. Duel and
            # team fixtures bit for bit. Suffix lk.
            for k in "LANE_PATH" "LANE_POOL"; do
                edit_or_on "$src/hadur-core/src/main/java/$pkg/core/melee/MinimumRiskMovement.java" \
                    "public static final boolean $k = false;" "public static final boolean $k = true;"
            done
            edit "$src/hadur-core/src/main/java/$pkg/core/melee/MinimumRiskMovement.java" \
                "public static final boolean LANE_POOL_K = false;" "public static final boolean LANE_POOL_K = true;"
            version="${version}lk" ;;
        mltimed)
            # MMOVE-42: the spread lane price (mlpool) with each destination also priced held back 10 ticks; a held drive
            # that scores least stays put this tick. Duel and team fixtures bit for bit. Suffix lt.
            for k in "LANE_PATH" "LANE_POOL"; do
                edit_or_on "$src/hadur-core/src/main/java/$pkg/core/melee/MinimumRiskMovement.java" \
                    "public static final boolean $k = false;" "public static final boolean $k = true;"
            done
            edit_or_on "$src/hadur-core/src/main/java/$pkg/core/melee/MinimumRiskMovement.java" \
                "public static final boolean LANE_TIMED = false;" "public static final boolean LANE_TIMED = true;"
            version="${version}lt" ;;
        mlside)
            # MMOVE-43: the timed route price (mltimed) with the held drive sliding 80 px to the cheaper side of the line to
            # its destination in place of standing still. Duel and team fixtures bit for bit. Suffix ls.
            for k in "LANE_PATH" "LANE_POOL" "LANE_TIMED"; do
                edit_or_on "$src/hadur-core/src/main/java/$pkg/core/melee/MinimumRiskMovement.java" \
                    "public static final boolean $k = false;" "public static final boolean $k = true;"
            done
            edit "$src/hadur-core/src/main/java/$pkg/core/melee/MinimumRiskMovement.java" \
                "public static final boolean LANE_SIDE = false;" "public static final boolean LANE_SIDE = true;"
            version="${version}ls" ;;
        mlfar)
            # MMOVE-44: the timed route price (mltimed) priced only while every opponent is 350 px or more away. Duel and
            # team fixtures bit for bit. Suffix lf.
            for k in "LANE_PATH" "LANE_POOL" "LANE_TIMED"; do
                edit_or_on "$src/hadur-core/src/main/java/$pkg/core/melee/MinimumRiskMovement.java" \
                    "public static final boolean $k = false;" "public static final boolean $k = true;"
            done
            edit "$src/hadur-core/src/main/java/$pkg/core/melee/MinimumRiskMovement.java" \
                "public static final boolean LANE_FAR = false;" "public static final boolean LANE_FAR = true;"
            version="${version}lf" ;;
        mlfar5)
            # The far-only timed route price (mlfar) with the held drive 5 ticks in place of 10. A build-script edit of
            # TIMED_HOLD only. Duel and team fixtures bit for bit. Suffix l5.
            for k in "LANE_PATH" "LANE_POOL" "LANE_TIMED" "LANE_FAR"; do
                edit_or_on "$src/hadur-core/src/main/java/$pkg/core/melee/MinimumRiskMovement.java" \
                    "public static final boolean $k = false;" "public static final boolean $k = true;"
            done
            edit "$src/hadur-core/src/main/java/$pkg/core/melee/MinimumRiskMovement.java" \
                "static final int TIMED_HOLD = 10;" "static final int TIMED_HOLD = 5;"
            version="${version}l5" ;;
        mllift)
            # MMOVE-45: the timed route price (mltimed) priced only while no recent shot is in flight at Hadur (Hadur is
            # the shooter's nearest, or the shot is within 0.25 rad of the line to Hadur). Duel and team fixtures bit for
            # bit. Suffix ll.
            for k in "LANE_PATH" "LANE_POOL" "LANE_TIMED"; do
                edit_or_on "$src/hadur-core/src/main/java/$pkg/core/melee/MinimumRiskMovement.java" \
                    "public static final boolean $k = false;" "public static final boolean $k = true;"
            done
            edit "$src/hadur-core/src/main/java/$pkg/core/melee/MinimumRiskMovement.java" \
                "public static final boolean LANE_LIFT = false;" "public static final boolean LANE_LIFT = true;"
            version="${version}ll" ;;
        mlholdk)
            # MMOVE-46: the far-only timed route price (mlfar) with the aimed fire a still target draws added to the held
            # drive's price. Duel and team fixtures bit for bit. Suffix lh.
            for k in "LANE_PATH" "LANE_POOL" "LANE_TIMED" "LANE_FAR"; do
                edit_or_on "$src/hadur-core/src/main/java/$pkg/core/melee/MinimumRiskMovement.java" \
                    "public static final boolean $k = false;" "public static final boolean $k = true;"
            done
            edit "$src/hadur-core/src/main/java/$pkg/core/melee/MinimumRiskMovement.java" \
                "public static final boolean LANE_HOLDK = false;" "public static final boolean LANE_HOLDK = true;"
            version="${version}lh" ;;
        mperim)
            # Melee perimeter pull (nearest-robot read): the centre term 0.25 -> 0.75 and the wall term 0.3 -> 0.15, so
            # the destination choice sits nearer the walls and away from the middle. The constants are shared with the
            # team's risk, so a team fixture is NOT unchanged: melee benches only. Duel fixtures bit for bit. Suffix pe.
            edit "$src/hadur-core/src/main/java/$pkg/core/melee/MinimumRiskMovement.java" \
                "static final double CENTRE_K = 0.25;" "static final double CENTRE_K = 0.75;"
            edit "$src/hadur-core/src/main/java/$pkg/core/melee/MinimumRiskMovement.java" \
                "static final double WALL_K = 0.3;" "static final double WALL_K = 0.15;"
            version="${version}pe" ;;
        mtwoleg)
            # MMOVE-34 (docs/requirements/melee.md): off a team, each reranked destination's wave damage is
            # the least over stopping there or a second leg of 140 px, 50 ticks in all. Duel and team fixtures
            # bit for bit. Suffix tl.
            edit_or_on "$src/hadur-core/src/main/java/$pkg/core/melee/MinimumRiskMovement.java" \
                "public static final boolean TWO_LEG = false;" "public static final boolean TWO_LEG = true;"
            version="${version}tl" ;;
        mtwolegp)
            # MMOVE-35 (docs/requirements/melee.md): MMOVE-34's two-leg wave check with the destination's risk
            # the mean of its own and its second-leg point's. Duel and team fixtures bit for bit. Suffix tk.
            edit_or_on "$src/hadur-core/src/main/java/$pkg/core/melee/MinimumRiskMovement.java" \
                "public static final boolean TWO_LEG = false;" "public static final boolean TWO_LEG = true;"
            edit "$src/hadur-core/src/main/java/$pkg/core/melee/MinimumRiskMovement.java" \
                "public static final boolean TWO_LEG_PRICE = false;" "public static final boolean TWO_LEG_PRICE = true;"
            version="${version}tk" ;;
        mtwolegd)
            # MMOVE-36 (docs/requirements/melee.md): MMOVE-34's two-leg wave check with the chosen second
            # leg driven once the first destination is reached. Duel and team fixtures bit for bit. Suffix tj.
            edit_or_on "$src/hadur-core/src/main/java/$pkg/core/melee/MinimumRiskMovement.java" \
                "public static final boolean TWO_LEG = false;" "public static final boolean TWO_LEG = true;"
            edit "$src/hadur-core/src/main/java/$pkg/core/melee/MinimumRiskMovement.java" \
                "public static final boolean TWO_LEG_DRIVE = false;" "public static final boolean TWO_LEG_DRIVE = true;"
            version="${version}tj" ;;
        mtarget)
            # MMOVE-33 (docs/requirements/melee.md): off a team, each opponent's risk weighs by how likely
            # Hadur is its target (nearest other / distance to Hadur, squared, 0.12 to 1), in place of the
            # closest-robot doubling. Duel and team fixtures bit for bit. Suffix mtg.
            edit "$src/hadur-core/src/main/java/$pkg/core/melee/MinimumRiskMovement.java" \
                "public static final boolean TARGET_WEIGHT = false;" "public static final boolean TARGET_WEIGHT = true;"
            version="${version}mtg" ;;
        mlane)
            # MMOVE-31 fire lanes (docs/requirements/melee.md): off a team with three or more opponents,
            # the mover pays for standing in a lane from an opponent through the robot it likely aims
            # at. Duel and team fixtures bit for bit. Suffix ml.
            edit "$src/hadur-core/src/main/java/$pkg/core/melee/MinimumRiskMovement.java" \
                "public static final boolean FIRE_LANES = false;" "public static final boolean FIRE_LANES = true;"
            version="${version}ml" ;;
        mseq)
            # MGUN-35 the opponent's recent speed and turn sequence in the melee gun's situations, off a team. Suffix sq.
            edit_or_on "$src/hadur-core/src/main/java/$pkg/core/melee/EnemyHistory.java" \
                "public static final boolean SEQ_AIM = false;" "public static final boolean SEQ_AIM = true;"
            version="${version}sq" ;;
        mflat)
            # MGUN-40 flat neighbour search in the melee gun. Suffix fx.
            edit_or_on "$src/hadur-core/src/main/java/$pkg/core/melee/EnemyHistory.java" \
                "public static final boolean FLAT_SEARCH = false;" "public static final boolean FLAT_SEARCH = true;"
            version="${version}fx" ;;
        msweep)
            # MRADAR-4 oldest-scan radar at any crowd size (spin while the stalest is over 10 ticks). Suffix rsw.
            edit "$src/hadur-core/src/main/java/$pkg/core/melee/MeleeRadar.java" \
                "public static final boolean SWEEP_ALL = false;" "public static final boolean SWEEP_ALL = true;"
            version="${version}rsw" ;;
        mwall)
            # MGUN-34 wall-crossing paths dropped in the melee gun, off a team. Suffix wq.
            edit_or_on "$src/hadur-core/src/main/java/$pkg/core/melee/FieldGun.java" \
                "public static final boolean WALL_PATHS = false;" "public static final boolean WALL_PATHS = true;"
            version="${version}wq" ;;
        mtdmg)
            # MGUN-32 damage-and-range target weight in the melee gun, off a team. Suffix dw.
            edit_or_on "$src/hadur-core/src/main/java/$pkg/core/melee/FieldGun.java" \
                "public static final boolean DAMAGE_TARGETS = false;" "public static final boolean DAMAGE_TARGETS = true;"
            version="${version}dw" ;;
        mcrowd)
            # MGUN-31 crowd attributes in the melee gun's situations, off a team. Suffix mc.
            edit_or_on "$src/hadur-core/src/main/java/$pkg/core/melee/EnemyHistory.java" \
                "public static final boolean CROWD_AIM = false;" "public static final boolean CROWD_AIM = true;"
            version="${version}mc" ;;
        msurf)
            # The melee surfer (MMOVE-15), off a team only; duel and team fixtures bit for bit. It ships
            # on from 3.21, so on master msurf builds the robot as it is.
            flag=MELEE_SURF; suffix=ms
            grep -q "public static final boolean $flag = true;" \
                "$src/hadur-core/src/main/java/$pkg/core/melee/MinimumRiskMovement.java" ||
            edit "$src/hadur-core/src/main/java/$pkg/core/melee/MinimumRiskMovement.java" \
                "public static final boolean $flag = false;" "public static final boolean $flag = true;"
            version="${version}${suffix}" ;;
        tmconcord|tmconcordm|tmconcordg|tmconcordp)
            # TMODE-33 (team only): CONCORD for every team; the named teams play it on top of their entry.
            # Duel and melee fixtures bit for bit. Suffix cn; one part alone: movement cnm, gun cng; gun without CONCORD power cnp.
            concord="$src/hadur-core/src/main/java/$pkg/core/melee/TeamConcord.java"
            case "$a" in
                tmconcord) version="${version}cn" ;;
                tmconcordm) version="${version}cnm"
                    edit "$concord" "MOVE = true, GUN = true;" "MOVE = true, GUN = false;" ;;
                tmconcordg) version="${version}cng"
                    edit "$concord" "MOVE = true, GUN = true;" "MOVE = false, GUN = true;" ;;
                tmconcordp) version="${version}cnp"
                    edit "$concord" "MOVE = true, GUN = true;" "MOVE = false, GUN = true;"
                    edit "$concord" "POWER = true, POOL = true;" "POWER = false, POOL = true;" ;;
            esac
            # TMODE-34 ships CONCORD; on older source (--ref) force it on.
            if ! grep -qF "public static final boolean FORCE_CONCORD = true;" "$modes"; then
            edit "$modes" "public static final boolean FORCE_CONCORD = false;" "public static final boolean FORCE_CONCORD = true;"
            sed -i -E 's/^(        t\.put\("[^"]+", of\(.*)\)\);$/\1, Mode.CONCORD));/' "$modes"
            fi
            ;;
        tmclose)
            # TMODE-42 on every team: the default's hunt place and every shipped entry's at 250 px. Suffix tc.
            # It ships since PR #696; on older source (--ref) force it on.
            version="${version}tc"
            if ! grep -qF "public static final boolean FORCE_CLOSE = true;" "$modes"; then
            edit "$modes" "public static final boolean FORCE_CLOSE = false;" "public static final boolean FORCE_CLOSE = true;"
            sed -i -E '/^        t\.put\(/{/Mode\.CLOSE/!s/\)\);$/, Mode.CLOSE));/}' "$modes"
            fi
            ;;
        tmgang)
            # TMODE-3 on the two teams that gang us (exposure read, 22 Dec): GANG joins the table entries of NightmareTeam (Nightmare
            # and the NigitmareDroid spelling its droid carries) and Polylunar, and the help pull is taken before HUNT's place while this
            # member or a teammate has GANG_SIZE enemies inside GANG_RANGE (the pull otherwise returns HUNT's place first and GANG never
            # plays). Suffix gg.
            version="${version}gg"
            sed -i -E '/^        t\.put\("(ustimaw\.(Nightmare|Nigitmare)|ags\.polylunar\.)/{/Mode\.GANG/!s/of\(Mode\./of(Mode.GANG, Mode./}' "$modes"
            edit "$trisk" "if (modes.contains(TeamModes.Mode.HUNT) && energy >= PACK_ENERGY) {" "if (modes.contains(TeamModes.Mode.HUNT) && energy >= PACK_ENERGY && !(modes.contains(TeamModes.Mode.GANG) && (enemiesNear(me, enemies, now) >= GANG_SIZE || mates.stream().anyMatch(m -> enemiesNear(m.at(now), enemies, now) >= GANG_SIZE)))) {"
            ;;
        tmbreak)
            # Break off (22 Dec, ledger C11 after tmgang lost): a member with GANG_SIZE enemies inside GANG_RANGE steps away from them (220 px
            # from their centre, kept 60 px inside the walls) instead of closing on a mate, so friendly fire does not rise as it did when
            # GANG pulled members together. Table entries of Nightmare, its droid and Polylunar get GANG so the branch plays. Suffix bk.
            version="${version}bk"
            sed -i -E '/^        t\.put\("(ustimaw\.(Nightmare|Nigitmare)|ags\.polylunar\.)/{/Mode\.GANG/!s/of\(Mode\./of(Mode.GANG, Mode./}' "$modes"
            edit "$trisk" "        if (modes.contains(TeamModes.Mode.HUNT) && energy >= PACK_ENERGY) {" "        if (modes.contains(TeamModes.Mode.GANG) && enemiesNear(me, enemies, now) >= GANG_SIZE) {
            double cx = 0, cy = 0; int k = 0;
            for (EnemyInfo e : enemies) {
                if (e.age(now) < CAP_MAX_AGE && e.location.distance(me) <= GANG_RANGE) { cx += e.location.x; cy += e.location.y; k++; }
            }
            cx /= k; cy /= k;
            double d = Math.max(1, Math.hypot(me.x - cx, me.y - cy));
            double bx = Math.max(60, Math.min(1140, me.x + (me.x - cx) / d * 220));
            double by = Math.max(60, Math.min(1140, me.y + (me.y - cy) / d * 220));
            return new Pull(new Point2D.Double(bx, by), 0, GANG_PULL);
        }
        if (modes.contains(TeamModes.Mode.HUNT) && energy >= PACK_ENERGY) {"
            ;;
        tmnbreak)
            # Nightmare's break-off (ledger C11): BREAK, shipped on Polylunar's members, joins the table entries of NightmareTeam and its droid
            # (with GANG), and the step is 350 px, not 220 (the 220 px read +0.1 +-5.7 on Nightmare: still inside its 350 px pack ring).
            # Suffix nk.
            version="${version}nk"
            sed -i -E '/^        t\.put\("ustimaw\.(Nightmare|Nigitmare)/{/Mode\.BREAK/!s/of\(Mode\./of(Mode.GANG, Mode.BREAK, Mode./}' "$modes"
            edit "$trisk" "static final double BREAK_STEP = 220;" "static final double BREAK_STEP = 350;"
            # BREAK_STEP is shared by every BREAK user, Polylunar's members included: fight this arm on Nightmare only.
            grep -q 'ustimaw.Nightmare", of(Mode.GANG, Mode.BREAK' "$modes" || { echo "tmnbreak did not apply" >&2; exit 1; }
            ;;
        tmhold)
            # TMODE-69 on (team only): HOLD joins the table entries of NightmareTeam and its droid, so HUNT's place is 500 px from the prey
            # for the first 400 ticks of a round (ledger C11, opening hold). Suffix ho.
            version="${version}ho"
            sed -i -E '/^        t\.put\("ustimaw\.(Nightmare|Nigitmare)/{/Mode\.HOLD/!s/of\(Mode\./of(Mode.HOLD, Mode./}' "$modes"
            grep -q 'ustimaw.Nightmare", of(Mode.HOLD' "$modes" || { echo "tmhold did not apply" >&2; exit 1; }
            grep -q 'ustimaw.NigitmareDroid", of(Mode.HOLD' "$modes" || { echo "tmhold did not apply to droid" >&2; exit 1; }
            ;;
        tmspread)
            # TMODE-70 on (team only): SPREAD joins the table entries of NightmareTeam and its droid, so members sharing a prey sit 110 degrees apart,
            # not 70, for the first 400 ticks of a round (ledger C11, opening spread). Suffix tsp.
            version="${version}tsp"
            sed -i -E '/^        t\.put\("ustimaw\.(Nightmare|Nigitmare)/{/Mode\.SPREAD/!s/of\(Mode\./of(Mode.SPREAD, Mode./}' "$modes"
            grep -q 'ustimaw.Nightmare", of(Mode.SPREAD' "$modes" || { echo "tmspread did not apply" >&2; exit 1; }
            grep -q 'ustimaw.NigitmareDroid", of(Mode.SPREAD' "$modes" || { echo "tmspread did not apply to droid" >&2; exit 1; }
            ;;
        tmfocus)
            # TMODE-71 on (team only): FOCUS joins the table entries of NightmareTeam and its droid, so all five members take one prey for the
            # first 400 ticks of a round (ledger C11, opening focus). Suffix tfo.
            version="${version}tfo"
            sed -i -E '/^        t\.put\("ustimaw\.(Nightmare|Nigitmare)/{/Mode\.FOCUS/!s/of\(Mode\./of(Mode.FOCUS, Mode./}' "$modes"
            grep -q 'ustimaw.Nightmare", of(Mode.FOCUS' "$modes" || { echo "tmfocus did not apply" >&2; exit 1; }
            grep -q 'ustimaw.NigitmareDroid", of(Mode.FOCUS' "$modes" || { echo "tmfocus did not apply to droid" >&2; exit 1; }
            ;;
        tmbrkid)
            # BREAK (TMODE-67, 220 px) with GANG joins the table entries of ImpactTeam (mn.nano.perceptual.Impact) and TeamDeathTeam (amz.TeamDeath),
            # the two head-on/linear teams we outlive at level share (ledger C11, break-off on the untouched teams). Suffix tbd.
            version="${version}tbd"
            sed -i -E '/^        t\.put\("(mn\.nano\.perceptual\.Impact|amz\.TeamDeath)"/{/Mode\.BREAK/!s/of\(Mode\./of(Mode.GANG, Mode.BREAK, Mode./}' "$modes"
            grep -q 'mn.nano.perceptual.Impact", of(Mode.GANG, Mode.BREAK' "$modes" || { echo "tmbrkid did not apply to Impact" >&2; exit 1; }
            grep -q 'amz.TeamDeath", of(Mode.GANG, Mode.BREAK' "$modes" || { echo "tmbrkid did not apply to TeamDeath" >&2; exit 1; }
            ;;
        tmbrklrn)
            # BREAK (TMODE-67, 220 px) with GANG joins the table entries of the learner teams (Ogi, Combat, Firestarter, Shadow, Xmen, Aleph),
            # ledger C11 cause (a), where their guns learn and kill our members. Suffix tbl.
            version="${version}tbl"
            sed -i -E '/^        t\.put\("(cz\.libors\.Ogi|mn\.Combat|cb\.fire\.Firestarter|abc\.Shadow|florent\.XSeries\.X2|rz\.Aleph)"/{/Mode\.BREAK/!s/of\(Mode\./of(Mode.GANG, Mode.BREAK, Mode./}' "$modes"
            for k in cz.libors.Ogi mn.Combat cb.fire.Firestarter abc.Shadow florent.XSeries.X2 rz.Aleph; do
                grep -q "$k\", of(Mode.GANG, Mode.BREAK" "$modes" || { echo "tmbrklrn did not apply to $k" >&2; exit 1; }
            done
            ;;
        tmnobreak)
            # TMODE-67 off (team only): BREAK, which ships in Polylunar's five table entries, is taken out of them, GANG with it. Suffix nb.
            version="${version}nb"
            sed -i -E '/^        t\.put\("ags\.polylunar\./s/of\(Mode\.GANG, Mode\.BREAK, Mode\./of(Mode./' "$modes"
            grep -q 'ags.polylunar.Charon", of(Mode.GANG' "$modes" && { echo "tmnobreak did not apply" >&2; exit 1; }
            ;;
        tmquarters)
            # TMODE-45 on every team: the default and every shipped entry play QUARTERS. Suffix qt.
            version="${version}qt"
            edit "$modes" "public static final boolean FORCE_QUARTERS = false;" "public static final boolean FORCE_QUARTERS = true;"
            sed -i -E '/^        t\.put\(.*, of\(Mode\./{/Mode\.QUARTERS/!s/\)\);$/, Mode.QUARTERS));/}' "$modes"
            ;;
        tmtight)
            # TMODE-59 on (team only): TIGHT plays in the five table entries that carry it (hunt pull 1.0). Suffix tp.
            # It ships since pc-team-tight passed (PR #1016); on older source (--ref) force it on.
            version="${version}tp"
            if ! grep -qF "public static final boolean TIGHT_ON = true;" "$modes"; then
            edit "$modes" "public static final boolean TIGHT_ON = false;" "public static final boolean TIGHT_ON = true;"
            fi
            ;;
        tmnotight)
            # TMODE-59 off (team only): TIGHT in a table entry means nothing, the hunt pull is 0.3 on every team. Suffix ntp.
            # Source from before it shipped (--ref) already has it off.
            version="${version}ntp"
            if ! grep -qF "public static final boolean TIGHT_ON = false;" "$modes"; then
            edit "$modes" "public static final boolean TIGHT_ON = true;" "public static final boolean TIGHT_ON = false;"
            fi
            ;;
        tmnocloserr)
            # TMODE-52 off: the team dodge drives 12 candidates against close waves too. Suffix ncr.
            version="${version}ncr"
            edit "$modes" "public static final boolean FORCE_CLOSERERANK = true;" "public static final boolean FORCE_CLOSERERANK = false;"
            ;;
        tmnotable)
            # BENCH-364: no table entries and no fitted aims: every team plays DEFAULT. Suffix nt.
            version="${version}nt"
            edit "$modes" "public static final boolean FORCE_FITTED = true;" "public static final boolean FORCE_FITTED = false;"
            edit_last "$modes" "        return Collections.unmodifiableMap(t);" "        t.clear();
        return Collections.unmodifiableMap(t);"
            ;;
        tmnofitted)
            # TMODE-50 off: the fitted enemy aims leave the dodge's profile. Suffix nfi.
            version="${version}nfi"
            edit "$modes" "public static final boolean FORCE_FITTED = true;" "public static final boolean FORCE_FITTED = false;"
            ;;
        tmnomomentum)
            # TMODE-49 off: every candidate driven from a standstill. Suffix nmo.
            version="${version}nmo"
            edit "$modes" "public static final boolean FORCE_MOMENTUM = true;" "public static final boolean FORCE_MOMENTUM = false;"
            sed -i -E '/^        t\.put\(/s/, Mode\.MOMENTUM([,)])/\1/' "$modes"
            ;;
        tmnolast)
            # TMODE-47 off: every member hands over to the duel with one enemy left. Suffix nla.
            version="${version}nla"
            edit "$modes" "public static final boolean FORCE_LAST = true;" "public static final boolean FORCE_LAST = false;"
            sed -i -E '/^        t\.put\(/s/, Mode\.LAST([,)])/\1/' "$modes"
            ;;
        tmtightds)
            # BENCH-576: the tight pack (TIGHT on the default modes) against DiamondStealers' five member classes. Suffix td.
            version="${version}td"
            ds=""
            for c in Alfa Beta Gamma Delta Epsilon; do
                ds="${ds}        t.put(\"jab.${c}\", of(Mode.MATEFIRE, Mode.HUNT, Mode.TIGHT, Mode.PATH, Mode.DODGE, Mode.CONCORD, Mode.CLOSE, Mode.LAST, Mode.MOMENTUM));"$'\n'
            done
            edit "$modes" '        t.put("abc.Shadow", of(' "${ds}"'        t.put("abc.Shadow", of('
            ;;
        tmlook)
            # TMODE-79: the team dodge looks 60 ticks ahead, not 30. Suffix lk.
            version="${version}lk"
            edit "$modes" "public static final boolean LOOK_AHEAD = false;" "public static final boolean LOOK_AHEAD = true;"
            ;;
        tmdroid)
            # TMODE-78: the hunt takes NightmareTeam's droid first (a quarter of the squared prey cost). Suffix dr.
            version="${version}dr"
            edit "$modes" "public static final boolean DROID_FIRST = false;" "public static final boolean DROID_FIRST = true;"
            ;;
        tmopenpow)
            # TMODE-80: a power floor of 2.3 in ticks 0-300 against AlephTeam, CombatTeam and ShadowTeam. Suffix op.
            version="${version}op"
            edit "$modes" "public static final boolean OPEN_POWER_ON = false;" "public static final boolean OPEN_POWER_ON = true;"
            ;;
        tmopenaleph)
            # TMODE-80: the same power floor on AlephTeam alone. Suffix oa.
            version="${version}oa"
            edit "$modes" "public static final boolean OPEN_POWER_ALEPH_ON = false;" "public static final boolean OPEN_POWER_ALEPH_ON = true;"
            ;;
        tmpoolgf)
            # TMODE-81: the pooled guess-factor gun against OgiTeam. Suffix pg.
            version="${version}pg"
            edit_or_on "$modes" "public static final boolean POOL_GF_ON = false;" "public static final boolean POOL_GF_ON = true;"
            ;;
        tmnopoolgf)
            # TMODE-81 off: OgiTeam's table entry without the pooled guess-factor gun. Suffix np.
            version="${version}np"
            edit "$modes" "public static final boolean POOL_GF_ON = true;" "public static final boolean POOL_GF_ON = false;"
            ;;
        tmpause)
            version="${version}pz"
            edit "$modes" "public static final boolean PAUSE_ON = false;" "public static final boolean PAUSE_ON = true;"
            ;;
        tmheavy)
            version="${version}hv"
            edit "$modes" "public static final boolean HEAVY_ON = false;" "public static final boolean HEAVY_ON = true;"
            ;;
        tmslow)
            version="${version}sl"
            edit "$modes" "public static final boolean SLOW_ON = false;" "public static final boolean SLOW_ON = true;"
            ;;
        tmcalib)
            # TMODE-76: half the aims' weight spread evenly, a kernel twice as wide and the uniform part thickest at head-on, against
            # the member classes of the six learner teams. Suffix ca.
            version="${version}ca"
            edit_or_on "$modes" "public static final boolean CALIB_ON = false;" "public static final boolean CALIB_ON = true;"
            ;;
        tmform)
            # BENCH-561: the dodge always on against NightmareTeam (its droid's entry left it out, and a member takes the first enemy's
            # entry) and against ImpactTeam, with a fitted aim (TMODE-50, docs/bench/local/team-aimfit-fidelity.md) for each class of
            # the four formula-gun teams that had none. Suffix fm.
            version="${version}fm"
            sed -i -E '/^        t\.put\("(ustimaw\.NigitmareDroid|mn\.nano\.perceptual\.Impact)"/{/Mode\.DODGE/!s/Mode\.PATH, /Mode.PATH, Mode.DODGE, /}' "$modes"
            for k in ustimaw.NigitmareDroid mn.nano.perceptual.Impact; do
                grep -q "\"$k\", of(.*Mode.DODGE" "$modes" || { echo "tmform did not apply to $k" >&2; exit 1; }
            done
            edit "$modes" '        t.put("jeremyreeder.collective.Disciple", new FittedAim(0, 13, 1.0, 0.0, 0.6));' '        t.put("jeremyreeder.collective.Disciple", new FittedAim(0, 13, 1.0, 0.0, 0.6));
        t.put("ustimaw.Nightmare", new FittedAim(2, 0, 1.0, 0.0, 0.5));
        t.put("ustimaw.NigitmareDroid", new FittedAim(2, 0, 1.0, 0.0, 0.5));
        t.put("mn.nano.perceptual.Impact", new FittedAim(1, 0, 1.0, 0.0, 0.6));
        t.put("amz.TeamDeath", new FittedAim(1, 17, 1.0, 0.0, 0.6));
        t.put("lxx.ConceptA", new FittedAim(6, 0, 0.0, 0.0, 0.7));'
            ;;
        tmprof)
            # TMODE-75 on: the team dodge writes a PR record for every shot it profiles; no play changes. Suffix pr.
            version="${version}pr"
            edit "$modes" "public static final boolean LOG_PROFILES = false;" "public static final boolean LOG_PROFILES = true;"
            ;;
        tmend)
            # TMODE-67 on: the team's last member, alone against the last enemy, plays that robot's 1v1 config line. Suffix en.
            version="${version}en"
            edit "$modes" "public static final boolean FORCE_END_LINES = false;" "public static final boolean FORCE_END_LINES = true;"
            ;;
        tmnoclose)
            # TMODE-42 off: the hunt place 350 px on every team, the build before CLOSE shipped. Suffix ncl.
            version="${version}ncl"
            edit "$modes" "public static final boolean FORCE_CLOSE = true;" "public static final boolean FORCE_CLOSE = false;"
            sed -i -E '/^        t\.put\(/s/, Mode\.CLOSE([,)])/\1/' "$modes"
            ;;
        tmnoconcord)
            # TMODE-34 off: CONCORD on no team, the build before it shipped. Suffix ncn.
            version="${version}ncn"
            edit "$modes" "public static final boolean FORCE_CONCORD = true;" "public static final boolean FORCE_CONCORD = false;"
            sed -i -E '/^        t\.put\(/s/, Mode\.CONCORD([,)])/\1/' "$modes"
            ;;
        e3far)
            # Melee Stage 1 (docs/plan-melee-top5.md, MEND-3): with two opponents left off a team,
            # being an opponent's closest robot weighs 4; duel and team fixtures bit for bit. It ships
            # on (BENCH-115), so on master e3far builds the robot as it is.
            grep -q "public static final boolean THREE_FAR = true;" \
                "$src/hadur-core/src/main/java/$pkg/core/melee/MeleeEndgame.java" ||
            edit "$src/hadur-core/src/main/java/$pkg/core/melee/MeleeEndgame.java" \
                "public static final boolean THREE_FAR = false;" "public static final boolean THREE_FAR = true;"
            version="${version}ef" ;;
        tdrop)
            # Line audit: each "method<TAB>entry" line of $LINE_DROP leaves that method's array in ShieldTableData
            # (method LIST = ShieldListData). The entry must appear exactly once in that method.
            [[ -n "${LINE_DROP:-}" && -f "$LINE_DROP" ]] || { echo "tdrop needs LINE_DROP=<file>" >&2; exit 2; }
            python3 -c 'import sys,re
t,l,f=sys.argv[1:]
S={t:open(t).read(),l:open(l).read()}
for row in open(f):
    row=row.rstrip("\n")
    if not row or row.startswith("#"): continue
    m,e=row.split("\t",1); p=l if m=="LIST" else t; s=S[p]
    a=0 if m=="LIST" else s.index("static String[] %s()" % m); b=s.index("        };",a)
    pat=re.compile(r"^ +\"%s\",[^\n]*\n" % re.escape(e), re.M)
    hits=list(pat.finditer(s,a,b))
    if len(hits)!=1: sys.exit("tdrop: %s / %s found %d times" % (m,e,len(hits)))
    S[p]=s[:hits[0].start()]+s[hits[0].end():]
for p in S: open(p,"w").write(S[p])' "$tabledata" "$listdata" "$LINE_DROP" || exit 2
            version="${version}td" ;;
        bank)
            # CROWD-7, bench only: the lines of the file $CROWD_BANK (one bank line each; blank lines and # lines skipped)
            # replace CrowdBank's own lines, so a card can run the danger crowd with another bank. Nothing is committed:
            # the edit is made in the build's temporary worktree. Suffix bk, or $BANK_SUFFIX.
            [[ -n "${CROWD_BANK:-}" && -f "$CROWD_BANK" ]] || { echo "bank needs CROWD_BANK=<file>" >&2; exit 2; }
            python3 -c 'import sys
p,f=sys.argv[1:]
lines=[l.strip() for l in open(f,encoding="utf-8") if l.strip() and not l.lstrip().startswith("#")]
if not lines: sys.exit("bank: %s holds no bank line" % f)
bad=[l for l in lines if chr(34) in l or chr(92) in l]
if bad: sys.exit("bank: a line holds a quote or a backslash: %s" % bad[0])
s=open(p,encoding="utf-8").read()
if s.count("    // BANK-BEGIN")!=1 or s.count("    // BANK-END")!=1: sys.exit("bank: CrowdBank.java has no BANK-BEGIN / BANK-END marks")
a=s.index("    // BANK-BEGIN"); z=s.index("    // BANK-END")
body="    static final String[] OURS = {\n"+"".join("        \"%s\",\n" % l for l in lines)+"    };\n"
open(p,"w",encoding="utf-8").write(s[:a]+body+s[z:])' "$src/hadur-core/src/main/java/$pkg/core/move/CrowdBank.java" "$CROWD_BANK" || exit 2
            version="${version}${BANK_SUFFIX:-bk}" ;;
        *) echo "unknown ablation: $a (aa, bb, bank, slock, rwall, burn, clinch, clinch100, clinch50, clinchlong, tmtight, tmnotight, tmnocloserr, nowarm, ram2, mir1, flat, shield-all, nodur, fin, fl5, mfire, s50, away, heat, heatjit, flaton, nowall, flt59, flt8, thgun, freegun, nodecay, silent, swall, nostore, tpost, tfocus, tfence, tshots, tpow, tpowb, mpow, mpowb, mrate, mhold, tk12, tk21, tshare0, tlane0, tlane4, tlaneo, tlanew, tram, tmfire, tmnofire, tmhunt, tmnohunt, tmpath, tmnopath, thunt250, thunt200, tmdodge, tmdodgef, tmnododge, tmnoof, tmnoconcord, tmclose, tmnoclose, tmgang, tmbreak, tmnobreak, tmnbreak, tmhold, tmspread, tmfocus, tmbrkid, tmbrklrn, tmquarters, tmnofitted, tmnotable, tmnomomentum, tmnolast, tmend, tmprof, tmcalib, tmdroid, tmlook, tmtightds, tmopenpow, tmopenaleph, tmpoolgf, tmnopoolgf, mfloor3l, mfloor3, tmform, tmmoves, tmtab, tmlock, gtol, gstick, gwhy, gwin, gk, aesrec, oracle, shold, slearn, smode, sstay, sturn, strial, sprior, smove, srec, sstill, scheap, sratio, snull, hadak, sidle, turnlog, strim, slistadd, tinyauto, notinyauto, slistdrop, cfgdrop, sdmg400, sdmgoff, smovelist, saimlist, sdodge, sdodgelist, sdplan, sdkeep0, sdplanlist, sgo, sgo2, sgolist, sgo2list, hjlist, gslist, rambrk, sx4list, sx0list, szlist, skrec, sklist, fllist, mmlist, fplist, notier, lukewarm, seedall, mimmem, icoff, shoff, ramcirc, e3far, g24, pogi, ogi300, msurf, mcrowd, mtdmg, mwall, mseq, mflat, msweep, mlane, mline, mlpath, mlready, mlpool, mlpoolk, mhard, msmooth, mtarget, mtwoleg, mtwolegp, mtwolegd, mswing, mcross, mdmg, x5list, rplist, rclist, mirofflist, sfloorlist, pcaplist, pcap5list, hflist, pblist, vjlist, sblist, dplist, hplist, fgaplist, sgflist, gmxlist, hfllist, rslist, cslist, rhlist, rwlist, orlist, rflist, rfanlist, rbendlist, pmlist, pmxlist, aimwlist, hoflist, fglist, copylist, tdrop|stinylist, sbklist, srblist, ssteplist, sfirelist, cfglist)" >\&2; exit 2 ;;
    esac
done

edit "$src/hadur-robot/pom.xml" "<robot.release>$base</robot.release>" "<robot.release>$version</robot.release>"
for f in Hadur.properties HadurRecorder.properties HadurB.properties HadurDroidC.properties HadurDroidD.properties HadurDroidE.properties; do
    # The team members' properties (TMODE-65) carry the version too; a --ref from before them has none.
    [[ -f "$src/hadur-robot/src/main/resources/$pkg/$f" ]] || continue
    edit "$src/hadur-robot/src/main/resources/$pkg/$f" "robot.version=$base" "robot.version=$version"
done
team="$src/hadur-robot/src/team/HadurTeam.team"
[[ -f "$team" ]] && sed -i "s/$base/$version/g" "$team"

(cd "$src" && mvn -q -B package -DskipTests -Dmaven.javadoc.skip=true)
jar="$src/hadur-robot/target/${pkg}.Hadur_${version}.jar"
python3 -c 'import sys,zipfile; print(zipfile.ZipFile(sys.argv[1]).read(sys.argv[2] + "/Hadur.properties").decode())' "$jar" "$pkg" | tr -d '\r' | grep -qx "robot.version=$version" \
    || { echo "built jar does not carry robot.version=$version" >&2; exit 1; }
mkdir -p "$here/bisect"
cp "$jar" "$here/bisect/"
teamjar="$src/hadur-robot/target/${pkg}.HadurTeam_${version}.jar"
[[ -f "$teamjar" ]] && cp "$teamjar" "$here/bisect/"
echo "built bisect/${pkg}.Hadur_${version}.jar  --robot \"${pkg}.Hadur ${version}\""
