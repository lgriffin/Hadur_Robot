# 1v1 findings ledger

One entry per **cause** of lost points, not per robot. Each entry says what is believed, what the
evidence is, every lever tried with its result, whether the cause is open, closed or paid, and
the next design that has not been tried. Read the entry before diagnosing, reporting or building
anything on a cause listed here (see `CLAUDE.md`).

## Conventions

- **Credit rule.** A lever is credited APS only when a battle run beats master *and* its A/A copy
  with the low end of the interval above zero. Offline replays, correlations and single-seed
  leads are evidence for a cause, never credit for a lever.
- **Result form.** `PR` is the PR that carried the lever or its results; `n` is robots x seeds;
  `v c` is against master, `v aa` against master's A/A copy. Numbers are battle-score points a
  robot unless said otherwise. 1 point a robot over the 192 robots in the 85-97 band is about
  0.16 APS; over one robot about 0.0008 APS.
- **Status.** `open` (cause real, no lever pays yet), `partly paid` (some per-robot lines pay),
  `closed` (cause refuted or every reachable lever failed), `paid`.
- **Correlate versus cause.** A difference between a leader and master (where it stands, how
  often it reverses) is a *correlate* until a lever that changes only that thing moves score.
  Entries mark which of the two the evidence supports.
- **Where results live.** Run results are committed under `docs/bench/local/` (tables and paired
  reads, named by date and card) and opened as `results` PRs; the PR numbers below are the way in.
  Longer reads are dated analysis notes kept with the bench data, named in the entries.
- **Update rule.** Every new result on a cause adds a row to its lever table in the same PR (or
  the next) that reports it. A new cause gets a new entry before it is built on.

Last updated 13 Dec 2026 (master `2d183bef`, #1456; C1 wall-end row and C6 ScalarR gun-knob rows added).

## Index

| ID | Cause | Status |
|---|---|---|
| [C1](#c1-wall-posture-leaders-are-shot-at-near-walls-we-are-not) | Wall posture: leaders stand near walls, master does not | open: correlate, no lever pays |
| [C2](#c2-stacked-bullets-the-middle-wave-of-a-three-wave-stack) | Stacked bullets: the middle wave of a 3+ wave stack | open |
| [C3](#c3-round-outcome-and-hard-rounds) | Round outcome: rounds lost at equal damage, blow-out rounds | open, one claim corrected |
| [C4](#c4-shield-leaks) | Shield leaks: sub-0.1 shots, late shots, load | partly paid |
| [C5](#c5-rammers-and-chargers) | Rammers and chargers | partly paid, near floor |
| [C6](#c6-gun-hit-rate-against-drussgt-and-scalarr) | Gun hit rate against DrussGT and ScalarR | open |
| [C7](#c7-the-danger-estimate-does-not-predict-hits) | The surf's danger estimate does not predict which path is hit | open (root of C1, C2, C6?) |
| [C8](#c8-per-robot-lines-and-the-beepboop-wall-bump-drive) | Per-robot lines and the BeepBoop-only wall-bump drive | paid, ongoing |
| [C9](#c9-load-and-skipped-turns) | Load and skipped turns (live below bench) | partly paid |

---

## C1. Wall posture: leaders are shot at near walls, we are not

**Statement.** BeepBoop (BB) and the other reference leaders are within 60 px of a wall for far
more of the enemy shots than master is, reverse more per bullet flight, and are hit less. Whether
the wall is the *cause* is not shown: every lever that moves master's wall share toward the
leaders' has been flat or harmful, and position-matched comparisons leave the hit gap in place.

**Evidence.**
- 29 Nov: nine robots with a 5-10 point gap to BB; BB's runs end at a wall (wall straight ahead 24-39% of the
  time v ours 3-5%; 34-64% of its reversals are at a wall v 4-10%).
- 6 Dec reference panel, 23 robots, 4 seeds: shots with us within 60 px of a wall: master 33%, BB 66%; hit
  taken 8.45% v 6.78%; reversals per flight 1.20 v 1.45; mean distance 477 v 490 px.
- 12 Dec, 27 robots in two bands (7 under-90 shot-down/never-fired, 20 of target ranks 121-140; c/aa/BB, 6-12 seeds): shots with us within 60 px of a wall master 27-43% v BB 55-79% on every dodge-led robot; reversals per flight 1.05-1.25 v 1.3-1.6; BB hit rate taken 1-1.5 points lower. Geomancy is the exception (master reverses 4.2 times a flight, 10% at walls). Same correlate, still no lever.
- Hit rate taken by wall band is *lower for BB at every band* (0-60 px 9.1% v 7.3%, 120-200 px 8.4% v 6.2%): the gap
  is within the band, so where it stands does not carry it.
- 8 Dec path read (#1283, 20 robots x 8 seeds, six learners for the plan arm): BB hits taken 6.2% v master
  7.8%; 43% of its shots are under 30 px from a wall v 7%. Position explains about 0 of the 1.6 point gap (wall +0.35,
  distance +0.06, reversals -0.01). The gap is present from round 0 and flat to round 35, so it is not learning.
- 4 Dec hit-timing read (#1207/#1208 text, 120 robots v DrussGT): wall and distance gaps held in every batch
  but did not follow the score gap (r 0.11 and 0.19 over 76 robots).
- 28 Nov: wall share not causal (hit rate by wall distance flat); wall distance against rammers is a correlate.
- 12 Dec ranks 41-80 lists (BB near a wall 25-53% of shots v ours 2-13%, taken 3-11 less) and ranks 121-140
  (c minus BB -3.3 over 20 robots): the same signature again. Not a new finding; see C7.

**Levers tried.**

| Lever | PR / date | Result | Status |
|---|---|---|---|
| MOVE-76 wall ride (danger discount near walls) | 28 Nov | 0.3: -2.2, 0.6: -11.8 | closed, code stripped |
| mov.wall-stick 100/220 screen (CONF-3) | #772, #1197, #1207, 12 Nov / 3-4 Dec | fails; #1208 dropped the wall-stick and drive-through arms | closed |
| mov.wall-stick=100 on ranks 121-140 | 12 Dec | flat (Zapper +2.4 v c, -0.1 v aa; Needle +0.1) | closed |
| Forced extra turns, MOVE-84/87/88 | 29 Nov | made the path more readable (kNN tell) | closed |
| Wall-ended runs (`wall-end`, end a run at the wall when smoothing would bend it over ~30 degrees) | 29 Nov pilot, seeds 154808+ | result not recorded in the repo or notes | **unknown: find or rerun before citing** |
| MOVE-108 mov.escape-mul (danger divided by the share of the open-field escape range kept at the end point, to the power k; BeepBoop prices k=2) | #1473, 12 Dec | 25 wall-hold robots x 12 seeds (990000+), final: k=2 v c -0.6 +-0.6, v aa -0.2 +-0.7 (10 of 25 robots up); k=1 v c -0.7 +-0.6, v aa -0.3 +-0.6 | flat to negative, closed; knob stays off |
| MOVE-109 mov.wall-view (a hit view on the wall-aware feature space BeepBoop's mimicked guns segment on: in-field escape angle and wall-stick bend ahead and behind, plus the orbital wall room, speed, heading, accel, timers; weight 100 / 300) | this PR, 12 Dec | 25 wall-hold robots x 12 seeds (990000+) v control (this branch, no line): w1 -0.25 +-0.6, w2 -0.5 +-0.6 (14 and 10 of 25 robots up) | flat to negative, closed; knob stays off |
| Close-range wall margin on 5 rammers | 29 Nov | wall distance moved to BB's, hit rate rose, 5 of 5 harmful | closed, never rebuild |
| MOVE-103 mov.escape-margin (ram escape ends off walls) | #1368, closed unmerged | earlier 20-tick wall strip flat/negative | closed |
| mov.rail (wall band cheap while far out), 12 draws, 25 robots, 8 seeds | #1341, #1398 | best r10 +0.47 +- 0.54, worst r12 -1.01 +- 1.11; A/A +0.31 +- 0.74: nothing outside noise | closed |
| mov.wall-stick=100 on Gaff, Portia, Stampede2, Weak (ranks 81-100, BB near wall 50-74% v 22-40%) | 12 Dec, 12 seeds from 920000 | v c +0.2 (lo -2.1) Weak, -1.1 Gaff, -2.1 Portia, +0.7 Stampede2; none lo above 0 | closed |
| mov.dist 420 / 560 on RipCurl, KillerRabbit, Dark (ranks 141-160, same wall signature) | 12 Dec, 12 seeds from 925100 | best KillerRabbit 560 +1.7 (lo -0.0 v c, lo -0.8 v aa); fresh 16 seeds -0.3, pooled 28 seeds +0.5 (-1.1..+2.1) v c, +0.2 v aa | closed |
| mov.wall-end (MOVE-106: a path whose last crossing state is inside 40 px of a wall priced 0.4 down, at any enemy distance) | 12 Dec smoke, 6 robots, 12 seeds from 979000, branch only (no PR) | v c / v aa: AdvancedEFD +0.8/+1.1, RougeDC -1.0/-1.6, SandboxDT -2.1/-2.8, Gaff -4.0/-2.6, PulsarMax -6.3/-5.6, PhoenixOS -6.6/-2.5 | closed, code not merged |
| mov.rail + steady orbit joint (pc-rail-b) | #1375, #1400 | all 12 draws -19.9 to -39.6 v c | closed (steady orbit on all 25 is itself harmful) |
| mov.orbit-hold (no-wave orbit keeps its side, 32% side changes -> 2.5%), 6 draws | #1379, #1404 | -0.28 to +0.11, A/A +0.15 | closed |
| TEMPO posture (stop/cruise), 12 draws, 23 robots | #1390 | -0.1 to -9.4; only t10 +0.57 +- 0.55; one lead (JollyNinja cruise 1.5 + stop-go 0) | not a field posture |
| mov.flip-stack (turn sooner before a stacked wave) | #1457, closed unmerged | 13 robots x 8 seeds: -4.94 v c, -5.28 v aa; 1.3 on the five worst: -2.2 v c | closed (also C2) |
| Wall-hold plan kind (mov.plan=1025, MOVE-107; built on branch claude/wall-hold-plan, not on master, whose parser stops at 1023) on the four widest wall gaps of ranks 101-120 (Glacier, Ronin, LeeroyJenkins2, ScruchiPu) | 12 Dec, seeds 665000+, 16 seeds | pw v c -8.31 +- 1.15, v aa -8.88; plain plan surf pl v c -5.74; pw v pl -2.57 (Glacier -17.4, Ronin -11.9, Leeroy -2.0, ScruchiPu -2.0 v c); skips 9 v 3-5 | closed on these four |
| Plan surf (CPS bit 256) | #1251 | hit equal to master (8.24 v 8.30), further from walls | closed as a field lever |
| Whole leader mover under our gun (transplant) | #1260, 7 Dec | failed the gate (-0.50 recovery) | closed |
| mov.orbit-hold 0.3 / 0.8 rad on six wall-posture robots (AdvancedEFD, RougeDC, Gaff, PhoenixOS, PulsarMax, SandboxDT) | 12 Dec, 8 seeds, 976000 | nothing clears the bar: best RougeDC +2.8 v c (low end -1.2); PulsarMax -19.3, Gaff -4.9 v c | closed (also above) |
| Wall-hold plan kind (MOVE-107, `mov.plan` bit 1024: wall twins of every plan, 34 px off the wall, 140 px along it), flip grid 4 | branch claude/wall-hold-plan, 12 Dec, 4 robots x 8 seeds, 978000 | skips 27-55 a battle v 5-8: RandomBot -14.5, Senticous -0.4, Cataclysm -0.8, Epeeist -3.0 v c | closed at this cost |
| Same, wall twins on flip grid 16 (about 10 skips a battle) | 12 Dec, 4 robots x 12 seeds, 980000 | v c / v aa: RandomBot -15.0 / -16.2, Senticous +0.8 / +0.9, Cataclysm -1.5 / -1.8, Epeeist +2.4 (low end -8.1) / +5.2; twins add over the plain plan surf on Senticous (+2.8) and Epeeist (+7.8) but the plan surf alone costs 2-4 | closed: no lock; Box L read -8.3 v master on 4 robots, ranks 61-80 smoke not run |
| mov.plan=1025 (plan surf + wall twins, grid 16) v mov.plan=1 (plain plan surf), 12 ranks 41-60 robots (BB near a wall on 31-53% of ticks v ours 3-13%, taken 4-11 lower) | cloud, 12 Dec, seeds 750000+, 51 paired battles of 576 planned, stopped early | pw -8.7 +- 2.1 v c, -7.5 +- 1.9 v aa; pl (plain plan surf) -8.0 v c, -6.7 v aa; all 11 robots read negative v c (Wavelet -15.4, FoilistMC -16.2, Lacrimas -11.5, WaveSurferPG -11.1, Garm -10.4, SilverSurfer -10.3, StrengthBee -8.4, UR4NO -8.1, Yersinia -6.1, Tron -3.6, DiamondStealer -2.0); skips a battle c 2.9, aa 2.8, pl 3.9, pw 4.9 | closed: the wall twins add about -0.8 over the plan surf, which itself costs about -8 on these robots |

**Status.** Open as a correlate. Direct posture levers are exhausted in the forms above.

**Next untried design.** Treat the wall as an effect of the side-of-wave choice and test the
choice, not the position: (1) a position-matched paired read (same wall band, distance band and
reversal count, master v BB) to see whether the within-bin gap is side choice; (2) a plan-surf
kind that commits to a full wall-to-wall lane per wave and reverses only at the wall end, priced
by the plan surf and run on the ranks 41-80 lists (the *wall-hold* plan kind; result pending, add
it here when it reads). Do not rerun: rail, orbit-hold, wall-stick, flip-stack, escape-margin,
wall ride, close-range wall margin.

---

## C2. Stacked bullets: the middle wave of a three-wave stack

**Statement.** When three or more enemy bullets are in the air at 350 px or more, master is hit
more than BB on every wave, most on the middle one. The surf's price does not see it.

**Evidence.**
- 11 Dec, 8 robots where BB leads, c v BB, 80k bullets: gap c minus BB first +0.08, middle +0.14
  (0.10 to 0.19), last +0.08. Hit rate c v BB 5.8 v 4.6%, 8.0 v 6.0%, 6.3 v 5.3%.
- The picked option's price at the last record against hit rate is flat across price percentiles
  (hit 4.7-5.6% first wave, 7.4-8.0% middle): the price carries no information about the hit.
  The picked option is the cheapest of the three in 99% of bullets.
- Reversals per flight in the state: BB 1.61, master 1.32. Master is level with BB at 2 or more
  reversals in every wall band and loses at 0 and 1 reversal (0 reversals under 60 px: 8.9 v 4.4%).
- Stack timing (#1443, 68 robots, 280 battles): in a stack, a reversal in the 30 ticks before the pass was
  *hit more* for master (1.29%) than a quiet pass (0.56%); for BB 0.54% v 0.44%. Master is quiet
  46% of middle-wave passes v BB 30%.
- Blow-out rounds: stack wave 1 hit 8.5%, wave 2 17.3%, wave 3+ 14.8%, against 6-7% in normal rounds.

**Levers tried.**

| Lever | PR / date | Result | Status |
|---|---|---|---|
| Reversals per flight read (19 robots, c v BB truth logs, 12 Dec) | read only | hit rate at 0/1/2/3+ reversals: master 7.2/8.3/6.0/3.2%, BB 5.4/7.1/6.4/5.6%; master stops more (0.148 v 0.095 of flight) | master is better where it reverses most; no lever |
| MOVE-104 mov.wave-depth=3 (price a third wave) | #1448, closed unmerged | 12 stack robots x 8 seeds +0.05 +- 1.6, skips +60% | closed |
| mov.time-soft=4 | branch, 12 Dec | -0.09 +- 1.07; paired with depth 3: -0.05 +- 1.37 (7 robots x 8) | closed |
| Heat wave (MOVE-11 `HEAT_WAVE`, predicted next shot) on 10 stack learners | 11 Dec, 99 of 180 battles, seeds 844000+ | -0.49 v c, -0.66 v aa, damage taken +2-3% | closed |
| mov.flip-stack=2 (turn sooner 10-20 ticks before a stack) | #1457 | -4.94 v c, -5.28 v aa, 2 of 13 up | closed: turning sooner hurts |
| mov.flip-stack=1.3 on five worst | 12 Dec | -2.2 v c, -3.8 v aa, 5 of 5 down | closed |
| mov.flip-bias (mid-flight reversal bias) | #1240, 8 Dec | flip-bias 1.5 / 2.0 collapsed (-54 / -66 on the long-range class); reverse-share 0.3 +0.67 +- 0.80 | closed: reversal count is a symptom |
| Forced or priced early-flight changes (mov.early, mov.early-rev, gated to speeding-up flights) | 9 Dec, local branches only | early change -1 to -15 on 13 of 14; early-rev r15/r30 -1.9/-3.4, r05 none over both; gated g30 none over both, g50 worse; added reversals hit 7.8% v 4.5% | closed, no PR |
| fq flat-on on target ranks 41-60 (10 robots, 12 seeds) | 12 Dec | +0.04 +- 1.08 v c (A/A +0.17); no robot holds both | closed |
| Do stacks form differently for master and BB, and is a blow-out its own mechanism (30 Nov blow-out set, truth logs, 29 robots, 598k enemy bullets, 4,060 rounds an arm; seven worst-excess robots: Ascendant, Firestarter, ForceMajeure, Cardigan, DiamondStealer, Teancum, Intra) | 12 Dec, read only | 2+ enemy bullets in the air at fire time on 66% of master's shots v 62% BB's (only Cardigan, Ascendant and Intra of the seven are in the set: mean in the air at fire time 2.15 / 1.95 / 2.37 master v 1.92 / 1.87 / 2.34 BB); on those three, hit rate does not rise with stack depth for either (master 7.2 / 8.7 / 8.0 / 7.3% at 0 / 1 / 2 / 3 in the air, BB 6.1 / 6.4 / 6.5 / 6.0%). Damage taken a round: master mean 25.1 (sd 20.4) v BB 19.8 (sd 15.9); quantiles 50/75/90/95/99 are 21/39/54/63/79 v 19/29/42/50/64, so the whole distribution is shifted and wider and the 60+ tail (6.3% v 1.7%) is its upper end, not a separate state. Blow-out rounds fire the same number of shots in both arms (58.6) and hit 14% of them (8.2 hits) v 7% in normal rounds; hits cluster after a hit (next-shot hit 10.8% after one, 14.5% after two, v 7.5% after a miss) | no stack-formation difference to break at the source (BB stacks as often) and no stack-depth hit rate to intercept for; the blow-out tail follows the damage-taken gap (C7 pricing, C6 enemy aim). Bullet-on-bullet read above: BB's extra shot-downs explain about 0.04 of 1.6 points, so an active-intercept gun has no leader behaviour to copy; closed as a design target until C7 moves the mean |
| What we do in the 40 ticks after a hit v BB (same 30 Nov truth set, 29 robots, 21k hits on BB and 20.5k on master; windows of 40 ticks from the hit tick against 40-tick windows sampled every 60 ticks from tick 100 of every round) | 12 Dec, read only | after a hit both speed up and stop less: mean speed 5.03 (BB) v 4.83 (master) after a hit against 4.12 v 3.75 in ordinary windows; share of ticks stopped 9.4% v 13.1% after against 26.1% v 28.7% ordinary; velocity sign changes in the window 0.68 v 0.72 after (BB 0.91, master 1.76 in ordinary windows: master's ordinary count includes its dither, the post-hit count does not differ); distance 40 ticks later 464 v 449 px (ordinary 475 v 453). Hit rate of enemy bullets landing in the next 80 ticks 8.6% (BB) v 10.4% (master) against 6.4% v 7.7% overall, so the rise after a hit is +2.2 v +2.7 points | closed: both robots respond to a hit the same way, so the 'hits cluster' lead has no behavioural difference to build on; clustering is the enemy gun adapting to both. No post-hit lever built |
| fq flat-on on target ranks 121-140 (20 robots, 6 seeds) then 16 fresh seeds on the leads | 12 Dec | 6 seeds fq-c +1.25, fq-aa +0.05; leads gone on 16 seeds: ScalarR noshield +1.0/+1.2, Geomancy -0.1/+0.4, Samekh -1.0/-1.9 | closed field-wide |
| MOVE-102 mov.shadow-disc (certain bullet-shadow discount on option prices) | #1426, #1442 | smoke 9 learners x 4 seeds: k=0.95 +0.13 share and damage taken -3% v c (level v aa); k=4 -0.23 v c, k=8 -1.63 v c, damage taken +2.1/+2.3%; picks change on 5-10% of waves toward cover and damage rises; bot's own cover estimate already matches truth (r 0.92) | closed as a price at every k (also C2) |
| MOVE-102 price table (hit rate by price band x cover) as the chooser | #1426 first build, 11 Dec | 14-24% share v c 64-75%: table fitted on picked options only is flat above price 0.16 | closed; any refit must be monotone in price |
| Exposure read: density of the enemy's past firing GFs within 0.08 of where we end up, per bullet, by bullets in the air | 12 Dec, 19 robots (ranks 121-140 less ScalarR), c v BB, 6 seeds | in stacks it is level: 1/2/3 bullets in the air master 0.102/0.100/0.104, BB 0.096/0.102/0.107; the overall gap (0.142 v 0.101) sits on bullets fired with nothing else in the air and bullet-hit-bullet cases, not stacks | exposure is not the stack cause on this data (log density +0.19 not reproduced in stacks) |
| MOVE-101 / flat-on views while heavy hits cluster (MOVE-103 flattener) | #1444, #1456 | flat-on rerun on 182 strong learners in; lock_read shows only per-robot holders (Seraphim banked #1455) | partly paid per robot |
| mov.wave-depth=3 on Domogled, Tomcat, Wodan, UR4NO, StrengthBee | 12 Dec, 12 seeds from 891000 | +0.39 +- 1.4 v c, -0.47 +- 1.5 v aa (with the 12-robot run: 17 robots flat) | closed |
| mov.lock-at=1 / 2 on JKHydra, Midboss, BlestPain, Combat, GresSuffurd | 12 Dec, 12 seeds from 900000 | every interval spans 0 v c and aa; blow-out rate 5.0/4.5/12.6/16.5/7.1% (c) v la1 2.9/4.0/11.4/15.9/5.0, la2 6.0/4.0/10.2/14.3/8.1, inside the c-v-aa spread | closed |
| mov.rev-auto=8 on Mirage, Raven, Nene, Shadow, HadMatter, WaveSerpent, Seraphim, JKHydra (rank 1-20 gap robots, blow-outs 9.5% v BB 1.4%) | 12 Dec, 12 seeds from 928100 | v c -1.6..+2.5, every low end -0.8 to -6.3; v aa -2.5..+2.3 | closed |
| fq (flat-on views) screen, panel-danger-s3 lines 21-40 minus one Box L robot (19 robots) | 12 Dec, 12 seeds from 741500 | no robot with low end above 0 v both; best Mikey +0.7 v c, PvP1 +1.6 v aa only | closed |
| Flat-on list (fq) on 18 under-90 target robots not on panel-danger-s3 | 12 Dec, 12 seeds 853000+ | pooled -0.53 v c, -0.29 v aa; Perpy and Yngwie led, 16-seed lock (854000+) failed (Yngwie -1.2 / -1.5, Perpy +0.1 / +1.0); FoilistMC, Samekh, Lacrimas about -3 | closed on these 18 |

**Status.** Closed pending C7. Reversal-timing rules are closed at 1.3 and 2; the exposure read (past
firing GFs near our end spot) is level in stacks (12 Dec, 19 robots).

**Next untried design.** None for C2 on its own. The stack gap is the enemy's aim distribution, so the
lever is the danger estimate (C7).

---

## C3. Round outcome and hard rounds

**Statement.** On the robots BB beats most, BB takes about the same damage but loses far fewer
rounds, and has fewer blow-out rounds.

**Evidence.**
- 11 Dec, 137 robots of the 85-97 band, ~28k master rounds: on the 30 largest residual robots,
  rounds lost 12.5% (master) v 4.4% (BB). About 57% comes from losing more rounds at equal
  damage taken (20-60 taken: 2-3x as often); about 43% from more heavy rounds (60+ taken in 5.3% v 1.8% of rounds).
- BB's lead on the 192 robots is +4.9 points a robot: round outcome +2.3, damage taken +2.1,
  damage dealt +0.3.
- Energy spent firing is the same (~66 a round). Lost rounds look identical for both.

**Correction (11 Dec, later read).** The earlier claim that our gun's hit rate collapses in hard
rounds is not supported. Per-shot hit rate is 12.5% (easy) and 12.8% (hard) for master, 13.5% and
13.6% for BB: BB's lead is ~7% relative and equal in easy and hard rounds. The hard-round dip is in
our heavy shots: ~70% of our fire energy goes into 1.95+ power bullets (hit 13.2% easy, 11.5%
hard); BB puts 63% into 1-1.9. Our 1-1.9 shots hit 9.9% v BB's 13.2%. Per-shot gap by distance: under 300 px
14.5% v 20.7% (3% of our shots), 300-450 px 13.8% v 15.0%.

**Levers tried.**

| Lever | PR / date | Result | Status |
|---|---|---|---|
| POW-17 energy-race power, POW-21 race-all, x0 | 8 Nov, 25 Nov | closed as a class | closed |
| Gun-power lift on gun-led robots | 6 Dec | failed: the power gap follows the dodge gap | closed |
| POW-22 chaff / gap-energy / lead / range knobs v BB | #1362, #1396 | chaff or energy gate arms lost ~21 points v BB (ab -21.5, g60 -20.0) | closed, code removed |
| Lighter-fire power table against a robot we outspend 88 v 65 energy a round | 12 Dec pilot, 10 seeds | pow.b3=0.5 flat, b2+b3 -2.1, pow.cap=1.0 -6.0 (v aa 31.7) | closed |
| Danger-priced round outcome | 11 Dec | candidates max about +0.5 a robot | parked |
| Round-loss decomposition (12 Dec, 59 robots, 12.4k rounds, bins of damage taken x dealt) | read only | master 10.9% rounds lost v BB 4.6%; master's loss rate on BB's mix of rounds is 5.3%, so 5.6 of 6.3 points are composition (more rounds with high taken and low dealt), 0.7 within the same cell; flat across round number | the gap is the damage exchange (C1/C2/C7, C6), not a separate round-state cause |
| MOVE-108 mov.behind=20 (at tick 300, 60 px further out, stop-go rests, rest of round) | cloud smoke, 10 robots x 12 seeds from 962000, branch only (no PR) | pooled -0.8 v c, -0.1 v aa (A/A -0.7); PulsarMax +3.7/+3.3 and Diamond +0.2/+2.4 inside noise (per-robot A/A swings to +-5), PinkPanther -6.4/-1.1, Raven -2.6/-3.4 | flat, closed, code not merged |
| pow.hard-cap=1.9, pow.hard-at=40 (POW-23: cap the power once the round has cost 40+ damage) | #1472, 9 of 12 residual hard-round robots (JKHydra, Midboss, BlestPain, Combat, GresSuffurd, Domogled, Tomcat, UR4NO, Roborio) x 6-8 seeds from 665500, 70 pairs | h19 v c -0.82 +- 0.62, v aa +0.06 +- 0.63 (A/A v c -0.88); per robot v aa within -3.0 to +2.8 | flat at 1.9; harsher caps (1.0, 0.6) screened by the PWIN box, add result |
| Close-range power (pow.close-range=300, close-power=1.5) on Tahoe, RougeDC, Midboss, BlackBox | 11 Dec, 6 seeds 843000+; RougeDC lock 16 seeds 845000+ | screen pooled +0.19 v c, +1.13 v aa; RougeDC lock -2.25 v c, -2.78 v aa | closed |
| pow.cap 0.15 / 0.4 on strong power-trackers (Domogled, Firestarter, AdvancedEFD, Ogi, Tomcat, Diamond, Raven, Midboss) | cloud smoke from 966000, stopped at 1-2 seeds a robot (other boxes' very low caps read -15 to -29) | Domogled +3.6/+4.8 v c at n=2; AdvancedEFD -6.9 and Ogi -13.3 v c at n=1; the rest within noise | stopped, closed |
| POW-24 pow.rev-gate=40 / 80 (heavy fire only when the enemy last reversed N+ ticks ago or is under 200 px; else cap 1.3) | cloud smoke, 25 robots x 6 seeds from 970000, branch only (no PR) | pooled v c / v aa: N=40 -0.7/-0.8, N=80 -0.9/-1.0 (A/A within 1); best PinkPanther +2.6/+3.2, ScalarR noshield -4.4/-5.5, Needle -4.9/+0.4 | flat to negative, closed, code not merged |
| Equal-damage losses, long rounds (12 Dec, 25 robots, truth logs and round records) | read only | rounds lost with dealt >= taken-10: master 2.15% of rounds v BB 0.94% (20% of losses each), mostly Ogi 30% v 2%, RougeDC 11 v 4, AdvancedEFD, Roborio, Portia; in long lost rounds (1500+ ticks) master is behind on energy from tick 300 (55 v 64; BB level 92 v 93) | the burn is early heavy fire before it has hit, not late fire rate (both ~6.5 shots a 100 ticks after tick 600) | cause for POW-26 |
| pow.lead-base / pow.lead-slope (POW-27, energy-lead cap), 4 settings, 7 robots (Ogi, RougeDC, AdvancedEFD, Roborio, Portia, Mirage, HadMatter) x 8 seeds from 780000 | 12 Dec, cloud (research box) | +0.4 / -0.6 / +1.6 / +1.1 v c; A/A +0.95 v c | no holder, closed |
| POW-26 pow.return=12 (heavy 1.9+ held to 1.5 once 20 heavy shots this battle hit under 12%), and pow.return-open=1 (opening 300 ticks also held until the rate is shown) | cloud smoke, 34 robots (the 25 plus the equal-loss robots) x 5 seeds from 972000; lock on Ogi, Portia, Roborio 16 seeds from 974000; branch only | field v c / v aa: r12 +0.0/+0.1, r12o -0.6/-0.5; Ogi +8.5/+10.8 at 5 seeds fell to +0.6 (lo -4.0) / +2.1 (lo -1.0) at 16; Portia +2.8 (lo -1.0) / -1.3; Roborio -1.3/-1.2 | flat, closed, code not merged; the early energy burn is not fixed by gating on realized heavy hit rate |
| pow.cap 0.8 / 1.0 / 1.3 on DrussGT 3.1.20 and ScalarR 0.005h.053-noshield (they copy our last shot's power with a one-shot lag: DrussGT 0.10 after our tiny, 1.62 after our heavy; ScalarR 0.17 / 1.76), 12 seeds from 810000 | 12 Dec, cloud | share c / aa: DrussGT 42.2 / 43.4, ScalarR 41.7 / 38.7. Cap 0.8: DrussGT -11.0 v c (-12.2 v aa), ScalarR -16.2 (-13.1); cap 1.0: -8.1 (-9.1), -16.8 (-13.9); cap 1.3: -0.4 (-1.6), -6.2 (-3.2); every low end below 0 | closed: no cap between 0.15 and 1.3 helps; capping our heavy shots loses the damage they deal. Untested variants of the copy: pow.bait, pow.rhythm (POW-28) |
| Power copiers, 14 robots (12 Dec, our truth logs, 8-10 files each; read only) | read only | enemy power tracks our last shot and not the one before (partial r on the prior shot -0.07 to 0.10). Last-shot r / enemy heavy share / heavy hit v other: AdvancedEFD .56 / 57% / 9.4 v 12.9; Cataclysm .38 / 67% / 5.4 v 8.0; BottomUp .36 / 68% / 4.0 v 5.1; Atom .52 / 6% / 5.4 v 7.3; Domogled .50 / 7% / 6.2 v 7.5; Ogi .45 / 1% / 12.7 v 12.1; Centaur .53 / 0% (mid-power); PvP1 .45 / 4% / 9.8 v 8.4 (heavy hits more, no bait); Gadsky .25; no tracking: Knight .05, Tomcat .12, Diamond .05, Firestarter .11, Parakeet .05 | bait (hold fire after a heavy shot so the copier keeps firing heavy at a low hit rate) ranks AdvancedEFD, Cataclysm, BottomUp first, then Atom and Domogled | candidates for POW-28 pow.bait |
| pow.bait=20 / 40 (POW-28: fire held that many ticks after a shot of 1.5+) on the four best copiers (AdvancedEFD, Cataclysm, BottomUp, Atom) | cloud smoke, 4 robots x 12 seeds from 978000, master code after #1524 | v c / v aa: b20 -4.1/-5.1, b40 -11.8/-12.7 pooled; AdvancedEFD -13.2/-15.3 and -27.7/-29.8, Cataclysm -1.6/-1.5 and -10.9/-10.8, BottomUp -2.1/-2.7 and -7.6/-8.2, Atom +0.4/-0.7 and -0.8/-2.0 | negative on all four, closed for these robots |
| pow.behind (BB's light power when even, 0.59 v our 0.88) | smoke on 26 robots, seeds 616500+ | result pending | **open: add result** |
| pow.floor=1.2 (energy 0) on EvBotNG (we fire 0.79 v BB 1.2, rounds 1,566 v 1,112 ticks) | 12 Dec, 12 seeds from 920000 | +0.3 (lo -3.9) v c, +1.5 v aa | closed |
| pow.cap=0.85 on Ogi v1 (BB fires 0.83 v our 1.09; rounds lost 47% v 23%) | 12 Dec, 12 seeds from 925100 | -1.4 (lo -5.6) v c; an unchanged copy of c read -2.1 in the same run: noise | closed |
| Shot economy v Incognito (c, DrussGT, ScalarR, BeepBoop as the shooter; 12 seeds 940000, truth logs): DrussGT scores 51.5 and ScalarR 59.5 v master 31.1 | 12 Dec, read | Incognito answers tiny shots with tiny shots (its first-shot power 0.28 v ScalarR's 0.27, 0.38 v DrussGT's 0.24) and heavy ones with mid power (0.57 v our opening 1.95, rising to 0.76); it fires 231 shots a round at DrussGT and ScalarR, 107 at us. Rounds: DrussGT 4,060 ticks, win 61%, ends with 22 energy v 3.4; master 1,614 ticks, win 15%, ends with 4.1 v 23.5. Our heavy shots (1.9) return 17% of the energy spent (3p x hit rate 5.6%), the tiny ones 24-30% | cause: master's heavy-shot spend loses the energy race v a power-matching robot, as ScalarR (C6) | 
| pow.cap=0.15 / 0.3 / 0.5 on Incognito (12 seeds 941000) | 12 Dec, cloud | v c -2.5 (lo -6.4) / -2.9 (lo -8.2) / -4.1 (lo -8.7); v aa -3.2 / -3.6 / -3.9 | closed: capping heavy shots does not recover the 20 points (the tiny-shot style needs the gun and shield that DrussGT and ScalarR also run, not only the power) |
| Pairs on Incognito: shield-list add alone, add + pow.cap 0.3, add + pow.cap 0.5, add + pow.cap 0.3 + shd.cross=1 (12 seeds 942000; the shield engages but leaves on damage in the first rounds, or on 'wild' hits with the crossing shield) | 12 Dec, cloud | add alone +1.1 (lo -2.4) v c, +1.9 (lo -3.5) v aa; add + cap 0.3 -4.5 v c, -3.7 v aa; add + cap 0.5 -2.1 / -1.3; add + cap 0.3 + cross -8.8 (lo -11.5) / -8.0 | closed: no pair leads, nothing for a lock card |
| Light-shot style on Incognito: cap bullet power at 0.1 whenever our energy is below the enemy's plus a lead (lead 0 / 10 / 20), the 0.1-power play DrussGT and ScalarR use against it (both sides then fire only 0.1 shots, rounds 8,000+ ticks) | 12 Dec, cloud, 12 seeds 943000 then 16 fresh seeds 950000 | 12 seeds: lead 10 +2.9 (lo -0.5) v c, +5.2 (lo +1.9) v aa; lead 20 +3.0 / +5.4; lead 0 -5.2 v c. Fresh 16 seeds: lead 10 +0.1 (lo -2.7) v c, -0.6 (lo -3.6) v aa; lead 20 -0.5 (lo -3.7) v c, -1.1 (lo -4.7) v aa. Share 32.0 v c 32.0, aa 32.6 | closed: the 12-seed lead was noise. Same line on ScalarR lost about 22 (tiny-shot aim contest: it hits 10.8% v our 6.3% at 0.1 power). Knob not merged. Next design is tiny-shot aim quality at 0.1 power, not the power level |
| Very low pow.cap (0.15 / 0.3 / 0.5) on 85-97 robots that copy our power (enemy power v our last shot at level energy, partial r 0.21-0.40 v BB over 1,288 truth battles: BottomUp, Centaur, Atom, Parakeet, Gadsky, PvP1, Cataclysm; the strongest copiers sit under 85) | 12 Dec, seeds 880000, stopped at 118 of 360 battles | Parakeet, Centaur, Cataclysm at 5-7 seeds: p15 -15.2 / -15.0, p30 -10.1 / -9.9, p50 -6.9 / -6.8 v c / v aa, every robot harmed, low ends all under -7 | closed in the 85-97 band (same as the near-flip box and Box L reads) |

**Status.** Open.

**Next untried design.** (The behind-in-the-round movement switch, MOVE-108, ran flat on 12 Dec; see the table.) A power policy for hard rounds: when the round has already cost 40+
damage, move fire from the 1.95+ class to the 1-1.9 class the gun hits better (9.9% v 13.2% is the
gap to close inside that class first). Gate on a pooled win over c and aa on the 30 residual robots.

---

## C4. Shield leaks

**Statement.** Bullet shielding stops almost all real shots past 360 px, but leaks on (a) shots
fired from the enemy's last energy (under 0.1 power), which we never see as an energy drop, (b)
close shots under 120 px, (c) late or skipped-turn shots, and (d) off-centre aim rounds.

**Evidence.** 6 Dec, 240 robots of the 85-97 band, 3 seeds: leak on sub-0.1 shots at 120-360 px is
86% of 1,985 (BB 0.4% of 686); at 360 px and more 69%. Real bullets under 120 px leak 12.2% v 3.3%;
120-360 px 0.40% v 0.14% with similar damage. A dying enemy fires 3.7x as many of these at us as at BB, and
each hit refunds it 3x the power.

**Levers tried.**

| Lever | PR / date | Result | Status |
|---|---|---|---|
| SHIELD-33 tiny-wave line (`ty`) field-wide | #1159, 30 Nov | -0.03 +- 0.21 pooled, APS 0.00 | closed field-wide; per-robot lines pay |
| SHIELD-41 auto tiny-wave switch (on after ~3 sub-0.1 hits) | #1240, #1241 | +0.39 +- 0.33 on 19 robots, harm check passed | on |
| zl shield-leak (SHIELD-20 stills) | 27-28 Nov | Help +9.9, AlphaDragon +2.0 | banked |
| Shield exit-off | 25 Nov, #1157 | RaikoNano, X2, Toad pay; -2.6 pooled on 7 exiters | per robot only |
| SHIELD-38 step | #1136 | level except named robots | closed |
| shd.aim-bail (Holden off-centre aim) | #1348 | merged | paid per robot |
| Crossing shield SHIELD-42 (shd.cross) | #1264, #1432 | Exupery cross banked | paid per robot |
| Keep-away line on bottom-half shield robots | 10 Dec | none held | closed |
| Seven shield levers at low CPU | 11 Dec | failed | closed (see C9) |
| Sizing the energy-less sub-0.1 shot (predictor not built) | 12 Dec, 26 shield-listed target robots x 4 seeds x c/aa (208 battles, seeds 856000+) | 2.2 sub-0.1 shots a battle, all fired at enemy energy under 1; before SHIELD-41 switches on (first 3 hits) 130 of 160 hit, after it 2 of 290; 0.14 damage and 0.10 refund a battle; all 91 rounds with such a hit were won. Worth about 0.01 points a robot, far under the 0.3 build bar | closed: SHIELD-41 already caps the leak |
| Sub-0.1 shot read, 66 robots outside the shield list (ranks 41-80 and 161-192), c and BB truth, 4 seeds (746000, 748000, 749000), 766k enemy bullets | cloud, 12 Dec | sub-0.1 shots are 0.09% of bullets (327 c, 310 BB); hit 22.9% c v 26.5% BB: no gap outside the shield-listed robots; predictor not built | closed for non-shield bands |
| Shield on ScalarR 0.005h.053-noshield (master never engages the shield on it: 0 shield lines in 12 battles): shield-list add alone (sca), add + `shd.cross=1` (scx), add + `shd.stay=2000` (scs); 12 seeds from 1100000, c / aa (aa v c +1.0) | 12 Dec, cloud | share c 39.7, aa 40.7; sca 34.5 (-5.2, lo -10.2 v c; -6.2, lo -10.7 v aa); scs 32.8 (-6.9 v c, lo -12.0; -7.9 v aa); scx 15.4 (-24.4 v c, lo -28.6; -25.3 v aa). Exits: sca leaves on damage at round 1 tick 106-129 in every battle (shield on in rounds 0-1 only); scs leaves on the budget gate at round 3 tick 140-169; scx holds the shield 13-25 rounds before the damage exit and still scores 15 | closed: the shield breaks inside the first ~120 ticks of the second round, so there is no exit rule to move (staying longer lost more, as on MirrorPM and Musashi); the break is the first-bullet miss the aim designs own, and crossing makes it worse against this shooter |

**Status.** Partly paid. **Next untried design:** a lean shield tick that holds up under skipped
turns (built off by default; not yet read). A predictor for the energy-less sub-0.1 shot was sized
on 12 Dec and is not worth building (see the table).

---

## C5. Rammers and chargers

**Statement.** Robots that close and ram hit us far more than BB at under 200 px, and most of
the excess sits on about 14 chargers.

**Evidence.** 4 Dec hit-timing read, 120 robots v DrussGT, 1.29 M enemy bullets: mid robots hit us
8.8% v DrussGT 8.3%; the whole excess is bullets fired from inside 200 px (34% v 15% hit). 14
chargers carry 23-107 excess hits each. Body contact 5.0% of our ticks v 0.3% (BB) and 0.8%
(DrussGT). 100 ticks before a charger arrives we stand 85 px off a wall and drift to 47 by 20
ticks out (72% of contacts within 60 px of a wall; BB 43%, DrussGT 19%).

**Levers tried.**

| Lever | PR / date | Result | Status |
|---|---|---|---|
| RAM-15 ram-flee line | #895, 17 Nov | locked on 56 robots | paid |
| Wider flee (kfa, kfr) and close-cost (kcc3/4) | #1208, 4 Dec | flat on the cloud, not run on the PC | closed |
| RAM-22 ram-never | 28 Nov | pooled +1.32 +- 2.27 on 24 fresh seeds; Aurora, FlowerBot, Fenrir failed | closed |
| Close-range wall margin on five rammers | 29 Nov | wall distance moved, hit rate rose, 5 of 5 harmful | closed, never rebuild |
| Escape pre-fire virtual shot | 29 Nov | +0.5-1.6 on 5 diagnosed, block 2 failed | not held |
| Escape weave, reversal count | 29 Nov | level or harmful | closed |
| MOVE-103 escape-margin, MOVE-104 escape-speed | #1368, #1370 | closed unmerged | closed |
| Ram-wait (MOVE-46 rwl) | Nov | pays when after-ram share is 20% or more | per robot |
| Charger run-away (wall margin 85 px + gated retreat) | 8 Dec | in progress | **open: add result** |
| ram-circ (RAM-11 circular dodge) on 14 chargers | cloud, 12 Dec, seeds 752000+, 78 paired seeds | -0.01 +- 0.71 v c, +0.08 +- 0.75 v aa; no robot with low end above 0 v both | closed |
| ram-learn (RAM-20 learned shot model) on the 14 | cloud, 12 Dec, seeds 752000+ | -0.50 +- 0.80 v c, -0.41 v aa; WaveRammer -4.6 | closed |
| ram-circ + ram-learn together on the 14 | cloud, 12 Dec, seeds 752000+ | -0.15 +- 0.64 v c, -0.05 +- 0.67 v aa | closed |
| ram-fan (RAM-17) on the 14 | cloud, 12 Dec, seeds 753000+, 112 paired seeds | +0.35 +- 0.68 v c, +0.55 +- 0.74 v aa | closed |
| ram-bend (RAM-18) on the 14 | cloud, 12 Dec, seeds 753000+ | +0.58 +- 0.60 v c, +0.78 +- 0.68 v aa (low end -0.0 v c, +0.1 v aa) | not held; best of the group |
| ram-fan + ram-bend + ram-circ together on the 14 | cloud, 12 Dec, seeds 753000+ | +0.15 +- 0.64 v c, +0.36 +- 0.59 v aa | closed |
| mov.ram-stagger=10 / 25 (RAM-21, escape ties within 10 or 25 px go to the path turning furthest from our line of travel; branch local) on the 14 | cloud, 12 Dec, seeds 754000+ | +0.11 +- 0.48 / -0.10 +- 0.51 v c; +0.06 +- 0.42 / -0.16 +- 0.48 v aa | closed |
| mov.ram-wall (RAM-23, escape paths within D px of a wall lose half the shortfall from closest approach) on the 14: w1 wall 85, w2 arc-only 0.075 + wall 85, w3 arc-only 0.075 + wall 130 | cloud, 12 Dec, seeds 770000+, 8 seeds, 112 paired seeds an arm | share c 82.57, aa 81.89 (aa-c -0.68); w1 -0.83 +- 0.32 v c, -0.15 v aa; w2 -0.31 v c, +0.37 +- 0.27 (lo -0.17) v aa; w3 -0.35 v c, +0.33 (lo -0.35) v aa; all inside A/A noise | closed on the cloud (no lever from the wall margin alone) |
| Evidence: BB, JKHydra and ScalarR v chargers (live) | 12 Dec | JKHydra 88.2 (72 battles), BB 86.8, ScalarR 86.3, DrussGT 83.9, Hadur 82.0; fire-when-close equal (5.9 v 6.1 shots a 100 close ticks, power 2.38 v 2.59); leaders reverse 0.35-0.8 times a 100 close ticks v our 6.0 and sit 97-106 px off the walls v 84 | evidence |
| mov.ram-norev=200 (RAM-25, no reversal inside 200 px of the charger), alone, + wall 100, + arc-only 0.075 + wall 100 on the 14 | PC card pc-ram25 (BENCH-407), seeds 790000, 24 seeds | v c (A/A -0.13 +- 0.26): norev -6.30 +- 2.11, + wall -5.65 +- 2.12, + arc-only -5.69 +- 1.97; 12 of 14 chargers negative (Caligula -13, MaxRisk -11 to -13), only WaveRammer +0.7 to +1.0 and Mjolnir about 0 | closed: removing close-range reversals hands the chargers free hits; the leaders' low reversal count is not the lever |
| mov.ram-lateral (RAM-26: while a charger within N px is committed - speed 6+, heading within 30 degrees of us - the escape tries only first headings 60-120 degrees off its line; falls back if none), 14 chargers x 8 seeds from 800000, 112 paired seeds an arm | 12 Dec, cloud | share c 82.53, aa 82.29; lateral 300 80.99 (-1.53 +- 0.34 v c, -1.29 v aa); lateral 200 81.11 (-1.41 v c, -1.18 v aa); damage taken +137 to +154 a battle, dealt +37 to +53 | closed: swerving sideways at the charger's commit is worse than the closest-approach choice |
| mov.ram-curve (RAM-24: a constant turn of 4.3 / 3.0 degrees a tick at speed 6.5 for the escape), 14 chargers x 112 paired seeds | 12 Dec, cloud | -20.6 / -20.2 v c, about -20 v aa | closed: a fixed turn loses the dodge |
| Mode-switching chargers by round (Caligula, Kowari, Sunderer, Bicephal, SabreuseNano, Mjolnir; c, 8 seeds from 1200000, truth logs, rounds split at the opponent's Nth death or round 4) | 12 Dec, cloud, read only | all six play as ordinary movers first and ram later, and the damage we take steps up at the switch: Caligula 1 a round in rounds 1-3 then 16-39 from round 4 (4 deaths); Kowari 0 then 41/43/40 (round 4, 4 deaths); Sunderer 9-19 then 42/31/27; Bicephal 2 then 24-26 from round 1 (1 death); SabreuseNano 8 then 50/36/35 from round 2 (2 deaths); Mjolnir 0-4 then 10-22 from round 6-7. Pre-switch rounds are not where we lose (taken 0-13); we win every round either side (win rate 1.0 except Sunderer 0.89 pre). Post-switch damage taken 25.0 / 34.1 / 25.8 / 24.0 / 36.0 / 14.8 a round v 3.1 / 1.3 / 13.4 / 2.0 / 10.0 / 0.9 before. The first three rounds after the switch cost more than the steady state only on Kowari (41/43/40 v 28) and Sunderer (42/31/27 v 25): about 40 and 25 damage a battle, under 1 share point | closed as a kill-count posture: the posture already holds in later rounds, and the lag after the switch is worth about 1 point on two robots. The switch fires on the opponent's own deaths, so avoiding it means losing rounds; on SabreuseNano (2nd death, rounds 1-3) a point model of losing three rounds to keep it moving gives +1.5 share, inside noise: not built |
| Evidence: 14 chargers, c/aa/BB truth, 6 seeds from 751000 | cloud, 12 Dec | c share 78-85 v BB 83-91; taken c 25-43 v BB 15-29, dealt level. Excess is bullets fired under 100 px (hit 78% / 33% at under 60 / 60-100 px v BB 56% / 19%); hit by enemy aim class circular 62% v 25%, linear 48% v 30%; BB path 13.0 v 7.5 px from the circular ray, 5.4 v 3.9 from the linear. Stopped ticks are not the cause (only Mjolnir) | evidence |

**Status.** Partly paid, near its floor. Wall distance is a correlate here (C1): do not rebuild it.
**Next untried design:** a run-away path planned against the charger's own closing speed (leave
laterally while it commits) rather than against a wall margin; the charger reference table of 10 Dec is the panel.

---

## C6. Gun hit rate against DrussGT and ScalarR

**Statement.** Against DrussGT 3.1.20 and ScalarR master's shots hit about 15-30% less often than
theirs at every power class. No distance or wall signature.

**Evidence.** 10 Dec four-read (24 seeds, A/A noise up to ~4 points): master scores 44.4 v DrussGT, 40.2 v
ScalarR; power level and spend are equal (DrussGT 0.261 v 0.246; ScalarR 74.5 v 81 spend) and the
gap is hit rate (7.4 v 9.7; 7.5 v 10.0). 12 Dec (16 seeds): the gap holds in every power class (tiny 7.6 v 9.9,
heavy 6.7 v 7.7) and ScalarR fires 5.8 mid-power shots a round at 9% that master never fires. Direction as
recorded in the four-read notes.

**Where the gap sits (12 Dec, 16 seeds from 910000, heavy shots only, us v them):** DrussGT 6.4 v 7.6, the deficit spread over every range and over moving states (stopped targets favour us 9.3 v 8.2). ScalarR 5.9 v 7.8: equal while the target moves fast sideways (7.4 v 7.4); the whole gap is slow or stopped targets (5.3 and 5.4 v 8.3). Not by time in round.

**Hit rate by target state, c v BB on 40 robots (ranks 121-140 and the cl-diag set, 12 Dec, about 400k shots each, from our own truth logs).** Overall level, 11.49% v 11.47%, so on these robots the gap is not the DrussGT/ScalarR one. By class: tiny (<1) master 13.8% v BB 11.6% on stopped targets and level at 4+ px/tick lateral; mid (1-1.95) 7.0-8.9% v 10.4-11.4%; heavy (1.95+) 12.5-13.9% v 15.6-17.4%. Mix: master fires heavy 27% of shots v BB 13%, mid 12% v 31%. Class hit rates are selected by when each gun picks its power, so they are not like for like; the lever is the choice of power (C3), not the aim.

**Levers tried.** Power table (not the lever: spend is equal), POW cap and race power (closed in C3),
shadow-aware aim GUN-7 (angle-only, CIA gate failed), gun copies COPY-1/2 (#1074, pool used up), aim
weight qw and simple-aim lines (marginal, per robot). 12 Dec ScalarR gun knobs (12 seeds from 981500, v c / v aa): gun.mix +2.6/+3.3, gun.trip +1.2/+1.9, gun.free +1.3/+2.0, gun.undecayed -4.1/-3.4; the gun.mix lead on 16 fresh seeds from 983000 was +0.2 +- 3.0 / +0.7 +- 3.5 (noise, closed). 12 Dec pow.cap 1.5 and 1.2 on ScalarR (14-16 seeds from 912000): -4.7/-7.1 and -4.1/-7.4 (lighter heavy shots lose). No global gun lever has paid on these two since 28 Nov.

**Our gun v Incognito, by Incognito's state (12 Dec, 12 seeds 940000, truth logs, c / DrussGT / ScalarR as the shooter v Incognito).** Scores v Incognito: ScalarR 59.5, DrussGT 51.5, master 31.1, BeepBoop 28.5. Heavy shots (1.2+): master 5.6% (16.7k shots), DrussGT 4.9% (4.6k), ScalarR 8.1% (8.7k). Split by Incognito's lateral speed, acceleration, distance, wall distance, ticks since its last reversal and round tick: no hole in any of them for master (4.5-6.8% everywhere), and ScalarR's edge is a flat 1.45x in every state (DrussGT is level with master on heavy shots). Tiny shots (under 0.3): master 31k at 8.1%, DrussGT 134k at 10.4%, ScalarR 122k at 11.3%. Mid shots (0.7-1.2): master 252 at 4.8%, ScalarR 2.6k at 8.1%. Damage dealt per battle: master 846, DrussGT 720, ScalarR 1,102, so DrussGT's 20-point lead is not our gun's hit rate or damage. No state-targeted gun change comes from this read.

**Observation (12 Dec, DrussGT 3.1.20, 8 seeds from 666000, truth logs, each reference as the robot against DrussGT).** Share v DrussGT: BeepBoop 77, Nullstride 76, ScalarR 58, Incognito 44, master about 44, Diamond 35, Saguaro 32. Inferred hit rate of each gun on DrussGT (same method for all): master 4.6%, Incognito 5.3%, Nullstride 5.6%, BeepBoop 5.7%, ScalarR 6.2%, flat from round 0, lowest for master at DrussGT lateral speed 3-5 px a tick (3.6% v 5.4-5.5%) and in the first 300 ticks of a round (5.1% v BeepBoop 7.4%). DrussGT hits BeepBoop and Nullstride 7.5% of its shots against 9.6% on master, in every wall band, and cuts its power to 0.105.

| pow.cap 0.15 / 0.30 / 0.50 on DrussGT 3.1.20 (it mirrors our fire power with a one-shot lag: 1.93 v master, 0.14 v BeepBoop and Nullstride) | 12 Dec, stopped after 4 seeds from 667000 | share v c 48.0 (A/A 44.1): cap 0.50 28.3, 0.30 26.6, 0.15 25.7, about -20 | closed: BeepBoop and Nullstride win with 0.14 bullets because they hit more (deal 28-30 a round v our 26) and are hit less (7.5% v 9.6%), not because of the power |
| gun.open=1, gun.open=2, gun.mix=1, gun.trip=1, gun.free=1 on DrussGT 3.1.20 | 12 Dec, 12 seeds from 668000 | v c: -1.9, -0.4, +0.9, -3.5, -1.5; v aa: +0.7, +2.3, +3.5 (lo +0.5), -0.9, +1.2; A/A v c -2.6 | no hold: gun.mix reads +0.9 v c, so its v aa lead is the A/A swing; closed |

**Close-range aim (12 Dec, 85-97 shield box).** Offline gate: 100k of master's 0.5+ power shots at 150-350 px (truth logs, shield robots left out) would have hit 25.3% fired head-on v 22.2% as fired (linear 18.0%, circular 18.6%); head-on led by 3+ points on 34 of 64 robots, mostly stop-go and oscillating movers. Built GUN-31 `gun.close=R` (branch only, no PR): rest-class shots nearer than R px are also rated in a close-range table of main, anti-surfer, hybrid and a head-on candidate, whose verdict picks the gun. A/B on 12 BB-lead robots with the most 150-350 px fire (WaveSurferPG, Ogi, Wisdom, AdvancedEFD, DiamondStealer, Topaz, Tahoe, NeuralPremier, TimVA, MogBot, Flex, Teancum), seeds 881000: margin-gated R=350 stopped at 130 battles (head-on fired on 0.7% of close shots v 0.5% warm-up; +0.04 v c); with `gun.close-free=1` (no margin test) at 12 seeds: -0.27 v c, +0.50 v aa pooled, no robot clears both (best WaveSurferPG +0.67 / +2.12 lo +0.10), close hit rate 19.6% v 18.9% (c) and 18.7% (aa), head-on still fired on only 1.0% of close shots: the in-battle virtual rating rarely puts head-on first, so the offline lead does not reach the gun. Paired as a forced variant (`gun.close-force=1`: close 0.5+ shots head-on outright, 96% of them within 0.05 rad of head-on v 19% for master) on the 12 robots where the replay favoured head-on most (FalaRobot, VertiLeach, Geomancy, Wisdom, CBot, Morfeas, XanderCat, Tityus, Chironex, TimVA, UbaMicro, WaveSurferPG; seeds 882000, stopped at 205 of 432 battles): -2.69 v c, -2.58 v aa pooled; VertiLeach -10.4, Chironex -6.6, Morfeas -5.5, UbaMicro -3.4 (low end below 0 v both), none positive past noise. Real hit rate fell (VertiLeach 20.4% to 13.3%, UbaMicro 39% to 15%) and bullet-on-bullet collisions rose (VertiLeach 30 to 48 a battle): the replay's hit test ignores collisions and treats the enemy's path as fixed, so it overstates head-on against robots that fire or move on our shot line. Closed both ways.

**Fired v next-tick hit gap by round on eight strong learners (12 Dec, box L; gun-source telemetry on master, simulated hits with bullet collisions ignored, c, 3 seeds each from 672000, 35 rounds).** Question: does the gap between the angle fired and the main gun's own angle one tick later open at round 3, and on which robots does it exist (where fire-from-the-strongest-peaks, gun.peak-k, can help). Hit rate, fired v next-tick, rounds 0-2 / 3-9 / 10-19 / 20+: JKHydra 12.0 v 14.5 / 11.6 v 15.3 / 11.3 v 15.7 / 11.8 v 15.8; Incognito 9.1 v 11.6 / 8.1 v 10.9 / 9.0 v 10.7 / 9.2 v 10.7; Neuromancer 13.8 v 16.3 / 14.0 v 15.3 / 13.1 v 14.8 / 13.4 v 15.7; Nene 10.5 v 12.8 / 12.6 v 14.2 / 11.9 v 13.3 / 11.0 v 12.5; Knight 12.4 v 13.9 / 12.2 v 13.7 / 13.5 v 14.9 / 13.1 v 14.8; Wavelet 14.3 v 12.9 / 15.6 v 16.2 / 14.0 v 16.3 / 14.6 v 16.1; GresSuffurd 11.4 v 10.8 / 13.3 v 13.8 / 13.1 v 13.8 / 13.4 v 14.5; PinkPanther 12.0 v 12.6 / 13.6 v 11.0 / 12.4 v 13.6 / 13.1 v 11.0. The gap is not a step at round 3 on these robots: JKHydra, Incognito, Neuromancer, Nene and Knight show it from rounds 0-2. JKHydra is widest (about 4 points, 30% relative), then Incognito (2-2.5), Neuromancer, Nene, Knight (1.3-2.5); Wavelet opens only from round 10, GresSuffurd is small, PinkPanther has none. Simulated rates read above real ones, so only the ordering carries. Ranking for peak-k: JKHydra, Incognito, Neuromancer, Nene, Knight, then Wavelet. No lever result here; evidence for the cause only.
**Heavy-shot miss causes (12 Dec, 85-97 shield box; 1,249 c and BB truth battles, every 1.95+ bullet traced to its end; tool dodge-study/heavy_shot_outcome_12dec.py).** The '2.0-2.5 power: c 3.9% v BB 20%' line is a class artefact: master's heavy shots are 1.95 (315k shots, hit 14.6% v BB 17.9% at 1.95) and its rare 2.0-2.5 shots (11k) are finishers at enemy energy median 11 (a third at energy ~0 against energy-less shooters), 37.5% shot down by enemy bullets, hit 5.1% (BB's 2.0-2.5 are its normal shots at energy 12-20, 10.8%). On 1.95 shots the miss mix is alike (wall 57.7% v 52.8%, shot down 7.8% v 10.2%, round end/other ~19% both); the hit gap sits in flights with no enemy reversal (16.6% v 20.5%; with a reversal 11.5% v 12.2%) and beyond 300 px (300-450 15.4 v 19.5, 600+ 12.7 v 17.1); by round tick it closes after tick 600. Per robot (72 with 300+ shots each) the median gap is +0.8, BB 3+ better on 18, master 3+ better on 10. No single cause: the pooled gap is aim learning on straight-running targets plus shot mix, not shot-down bullets or a state. No build.

**Straight-run aim on the 18 BB-lead robots (12 Dec, 85-97 shield box; 59k heavy 1.95-2.5 shots at 300+ px, c and BB truth logs, guess factors signed by the target's travel).** There is no straight-run state to fix. Master's mean fired GF matches where the target ends (0.23 v 0.22 on no-reversal flights), so it does not under-lead for an expected reversal; BB fires further out (0.36 v 0.19) and still hits more. The hit gap (within bot width, 11.5% v 15.4%) is the same at every fire-time state: ticks since the target's last reversal (0-10 12.1 v 16.6, 100+ 12.1 v 14.8), lateral speed, wall ahead or not. Replaying master's shots with the lead stretched by +0.05/+0.10/+0.20/+0.30 GF gives 11.5/11.6/10.1/7.7% (+0.1 point at best), also in the long-straight-run subset. The gap is aim precision, concentrated on six robots: PinkPanther 9.1 v 20.6 (from round 0), Yngwie 9.9 v 15.1, Versatile 11.5 v 16.6, NoName 14.4 v 20.2, HebusLeTroll 10.9 v 14.1, Jen 8.1 v 10.5. Which virtual gun fired is not in the bench logs. No lead-stretch build. Next: gun.mix=1 and gun.free=1 per-robot lines on those six (gun knobs were only tried on ScalarR and DrussGT), 12 seeds from 883000 v c and aa. Result (288 battles, master 70cf741187, controls with a dummy line): gun.mix=1 pooled -1.08 v c / -0.56 v aa (PinkPanther -4.99 / -3.12; best Jen +1.50 lo -4.72); gun.free=1 -0.99 / -0.47 (best HebusLeTroll +0.41, NoName +0.03). No robot clears the bar. Closed on these six: the precision gap is not reached by the existing gun-choice knobs.

**PinkPanther and NoName main-gun read (12 Dec, 85-97 shield box; c and BB truth logs, 0.5+ power shots at 150+ px; shots at a dead enemy removed).** Master's truth-log shots include ones fired after the enemy died (its row stays frozen until the round ends: 7% of PinkPanther shots, 17% of NoName, up to 99% of 'steady speed' shots on some robots; BB about 0.3%); they make head-on replays in steady states look near-perfect and must be dropped. On live shots: PinkPanther hit 9.5% v BB 20.2% (from round 0), NoName 14.9% v 19.0%. Neither gap splits by steady v changing speed at fire, by whether the robot reacts to our fire, or by round; neither robot avoids where our past hits landed (not a surfer); a pattern matcher on the robot's own velocity/turn history and a simple feature KNN both replay below our fired hit rate; time since its last reversal, time since it fired, recent displacement, energies and distance carry no information on where PinkPanther ends. What does: our own lateral velocity at fire. PinkPanther's mean end GF moves from +0.41 to -0.22 across quintiles of our lateral speed (signed by its travel), the same against BB (+0.34 to -0.15); adding it to the offline KNN lifts that replay from 7.3% to 8.7% (BB's shots 10.2% to 12.0%). The main gun has no shooter feature. NoName shows no such link (end GF flat across our lateral speed), so no design there. Design: GUN-32 `gun.self-lat=W` (off by default, per-robot): in a duel the main view's crowd slot (always 0 in a duel) carries our lateral velocity at fire, signed by the target's travel, at weight W. Test on PinkPanther, 12 seeds from 884000 v c and aa. Result (local branch only, no PR): weight 2 flat (+0.28 v c, +1.45 v aa); weight 4 led on 12 seeds from 884000 (+2.75, low +0.30 v c; +3.92, low +0.98 v aa) but the fresh rerun, 16 seeds from 885000, gave +0.04 (low -2.94) v c and +2.64 (low -0.86) v aa, and real hit rate did not move (11.7% in all three arms). Closed: the offline link to our lateral velocity does not turn into hits through the main gun's KNN at these weights. PinkPanther's precision gap stays open with no design; NoName has none either.

**Ensemble of main-gun views for tiny shots v DrussGT and ScalarR (12 Dec, 85-97 shield box).** Design: run 2-4 main-gun views side by side with different feature weights or data decay, rate each by virtual hits on every shot, and aim from the best-rated view (new views, unlike gun.mix, which picks between the existing guns). Gate first, offline on truth logs (12 master and 12 BeepBoop battles v DrussGT 3.1.20 and ScalarR 0.005h.053-noshield from the C9 runs, seeds 887000-889000): replay the main view and the four anti-surfer views as built, beside variants with reweighted features and rolling caps, and a best-rating selector, on each tiny (under 0.5) shot. Build only if a variant or the selector beats the existing views; then 12 seeds from 890000 v c and aa. Result (tools rca/ens/ext.py, rep.py, sel.py on the box; every tick a wave, as the views learn; hit = within the target's width in guess factors): tiny-shot replay hit by view, master battles v ScalarR (28.2k shots) / v DrussGT (36.9k) / BeepBoop battles v ScalarR (22.0k) / v DrussGT (23.6k): main view as built 13.7 / 12.8 / 12.8 / 12.7%; best reweighted or rolling variant 13.9 (k 20) / 13.3 (k 20) / 13.0 (distance-heavy) / 12.9% (speed-change-heavy), a different winner in each set and every variant within 0.6 points of the main view; anti-surfer views 12.6 / 12.2 / 11.3 / 11.2%; best-rated selector over all eleven 13.6 / 13.2 / 12.6 / 12.5% v 13.2 / 12.6 / 12.5 / 12.3% for the same selector over main and anti-surfer only; a kernel vote over the eleven aims 13.5 / 12.5 / 12.8 / 12.7%. The selector gains 0.15-0.6 replay points over today's two-gun choice but does not beat the main view alone, and no reweighting wins across sets. Caveats: the replay is lenient (it scores 1.6-1.9x the fired hit rate for both master and BeepBoop) and labels guess factors, not displacement vectors; it agrees with master's fired angle on only 18% of tiny shots. A gain of a few percent of tiny-shot hits is about +0.5 point, under the 3 a 12-seed lead needs. Gate failed: no build, no battles. The 30% tiny-shot gap is not in how the main view weighs its features or ages its data.

**Which gun aims our tiny shots v DrussGT and ScalarR (12 Dec, 85-97 shield box).** The view-ensemble replay matched the angle master fired on only 18% of tiny shots, so the main view may not be what aims them. Telemetry build (local, not committed to master): per real shot, its source (profile or live verdict and which gun: main, anti-surfer, hybrid, sampled; static GF, warm-up head-on, hot-gun head-on, mirror, anti-shield jitter, shadow-aim shift, shield attack, shield intercept, wall-bump drive), the angle each virtual gun wanted, and the fired heading; joined to the truth logs to score which candidate would have hit (bullet path against the target box, tick by tick). 5 seeds each v DrussGT 3.1.20 and ScalarR 0.005h.053-noshield from 890000. If most tiny shots come from a source that hits less than the candidates beside it, the selection is the gap: fix it off by default and test 12 seeds v c and aa. Result (8 telemetry battles, 40.0k tiny and 7.4k 0.5+ shots, every one matched to its truth bullet; tools rca/gqs/tools/gqread.py, gqsum.py on the box): the main gun aims 99.7% of tiny shots v ScalarR and 100% v DrussGT as the default choice (no live verdict ever clears its margin); no shield, intercept or wall-bump shots. The shadow-aim shift and the anti-shield jitter are on for 96-100% of shots (the shield detector flags both robots as shielders) but move the aim a median 0.015 rad (under half the target width), and cost nothing measurable: simulated tiny hit fired 10.2% v base aim 10.4% (ScalarR), 10.3% v 10.9% (DrussGT). The virtual guns score far above the fired angle: ScalarR tiny main 17.6%, anti-surfer 16.0%, hybrid 16.7%, sampled 15.6%, head-on 13.6%; DrussGT 16.3 / 15.9 / 16.5 / 15.3 / 14.2%. The main gun's virtual angle is the same gun one tick later, a median 0.08 rad from the angle fired, and still scores 1.7x the fired one: both surfers dodge the angles we really fire, so any angle not fired (virtual or replayed) is inflated, as the close-range head-on replay was. Selection is not the gap: no gun-choice fix. Telemetry stays on a local branch.

**Why our fired tiny shots are dodged, and GUN-34 peak pick (12 Dec, 85-97 shield box; in test).** Same telemetry battles. Fair re-check of the virtual lead: the main gun's next-tick angle launched a tick later from our next position still hits 16.7% v the fired 10.2% (ScalarR) and 15.3% v 10.3% (DrussGT); anti-surfer and hybrid the same. When the two disagree by over 0.2 rad (a third of tiny shots, mostly on opposite sides of head-on, with the target moving steadily sideways) the fired angle hits 6.3-6.8% and the next-tick angle 23%. Timing: the target changes speed on 57-60% of our fire ticks against a 56% base rate on every tick, so it does not time our fire. Learning: the gap is nil in round 0 v DrussGT (fired 10.2%, next-tick 9.7%) and rounds 1-2 (12.1 / 12.1), and opens from round 3 (10-11% v 15-16%); v ScalarR it is small in round 0 (10.5 v 12.3) and grows. Fired hit stays flat while every unfired angle rises: both surfers learn where our real bullets go and dodge that, and our main gun is deterministic, so its fired angles are learnable. Shielder flag: both robots latch as shielders from incidental collisions in the tiny-bullet war (4 of 20 bullets met), a false positive, but the jitter it adds costs nothing measurable (fired v unjittered base 10.2 v 10.4%, 10.3 v 10.9%). Design: GUN-34 `gun.peak-k=K` (off by default; this PR): the main gun picks among its K strongest density peaks at least one bandwidth apart, by density weight, keyed per wave, so the learned spread of our fire widens while the aim stays on the gun's own modes. Test K=3, 12 seeds from 891000, arms c / aa (dummy-line builds of the same commit) / pk3 v DrussGT 3.1.20 and ScalarR 0.005h.053-noshield. How it differs from the closed gun rows: gun.mix (GUN-30), gun.free, gun.trip and the open-gun knobs choose between existing guns, each still deterministic, so the surfer learns whichever one fires; the view ensemble and the gun.k / k-div / data-min rows change what the main view knows. GUN-34 keeps the main view and its neighbours and changes only which of its own strong modes a wave fires at, so our fired distribution is wider than the gun's single best answer. Cloud 12-seed test (c / aa / K=3) runs beside the PC card. Cloud copy (local build, K=3, seeds from 891000) stopped at 24 battles when the PC card pc-peak-k went live: ScalarR pk3 40.7 share v c 40.7 / aa 39.5 (paired -0.3 v c, +1.3 v aa), DrussGT 43.6 v 45.3 / 43.8 (-3.6, -0.3), real hit rate 7.0-7.3% v 6.8-7.1% for the controls; 3-5 seeds a pair, so no read. Partial table dodge-study/peak-k3-cloud-partial-891000-12dec.txt; the PC card decides.

**GUN-35 sampled aim (12 Dec, 85-97 shield box; in test).** Pair for GUN-34 on the same cause (both surfers learn our deterministic fired angles from round 3). GUN-34 still fires at a few fixed peaks; GUN-35 `gun.sample-t=T` (off by default) draws the shot from all the main gun's candidates with weight (density / best) ^ (1/T), keyed per wave, so only the high-density mass can be picked and there is no single angle per situation to learn. Offline gate on the 12 telemetry battles (main-view replay, simulated tiny-shot hit %, rounds 0-2 / 3+): ScalarR T0 13.5 / 13.7, T.05 13.0 / 13.9, T.1 12.7 / 13.6, T.2 12.6 / 13.3, T.5 11.9 / 12.7; DrussGT T0 10.4 / 12.9, T.1 10.1 / 13.3, T.2 11.3 / 13.0, T.5 12.7 / 12.6 (se about 0.6-0.7 in rounds 0-2). T up to 0.2 keeps the unlearned rounds within noise; T.5 costs ScalarR 1.6. Replay cannot show the learning benefit (the replayed surfer does not react), so it is a guard only. Test T=0.2, 12 seeds from 892000, arms c / aa (dummy-line builds of the same commit) / st2 v DrussGT 3.1.20 and ScalarR 0.005h.053-noshield. How it differs from the closed rows: gun.mix / free / trip pick between deterministic guns, the view ensemble and gun.k rows change what the view knows, GUN-34 picks among K separated peaks; GUN-35 keeps the view and spreads the fired angle continuously over its dense mass.

| Gun view knobs on DrussGT 3.1.20 and ScalarR: gun.k=40 and 220, gun.k-div=5 and 20, gun.data-min=4 (hit rate there is flat from round 0 and the gap is in tiny shots: 5.1% v ScalarR 6.8%, BeepBoop 6.0%) | 12 Dec, 12 seeds each from 670000 | DrussGT v c / v aa: data-min +1.9/+2.8, k40 +0.1/+0.9, k220 -1.7/-0.9, kdiv5 -0.8/0.0, kdiv20 -1.0/-0.2, A/A -0.8; ScalarR: data-min +0.2/+2.7, k40 -1.2/+1.2, k220 +1.5/+3.9, kdiv5 -1.8/+0.7, kdiv20 -1.7/+0.7, A/A -2.4 (95% half-widths 3-6) | no hold on either; view size, neighbours and data threshold are not the gap; closed |
| gun.bw (kernel width of the angle choice, 0.5x and 1.5x) on DrussGT 3.1.20 and ScalarR | 12 Dec, 12 seeds each from 671000, knob built on a branch, not merged | DrussGT v c / v aa: 0.5x -3.9/-4.8, 1.5x -1.2/-2.1, A/A +0.9; ScalarR: 0.5x +1.9/+2.3, 1.5x +0.7/+1.1, A/A -0.4 (half-widths 3-5) | no hold; the width of the angle choice is not the gap; closed, knob not merged |
| Which target states carry the tiny-shot gap v DrussGT 3.1.20 (hit rate of master, BeepBoop, Nullstride and ScalarR on tiny shots under 0.3 power, from our own truth logs, 8 seeds from 666000; by ticks since its reversal, ticks since its last shot, lateral speed, acceleration, distance, energy lead) | 12 Dec, read only | master 5.1 v 5.7-6.8% overall; the gap is 1.0-1.6 points (ratio about 1.2) in every bin of every state (ticks since reversal 0-8: 5.6 v 6.2-7.0, 16-30: 4.6 v 5.6-6.6; lateral 3-5: 3.8 v 5.3-6.0 is the widest; distance 450-550: 5.1 v 6.1-6.6) | no state holds the gap, so no alternative key set for tiny shots is supported by the data; a uniform edge points at aim resolution (kernel width of the angle choice) rather than at the keys; next design: a gun.bw width multiplier, off by default |
| pow.bait=N and pow.rhythm=N (POW-28) on DrussGT 3.1.20 and ScalarR: bait holds fire N ticks after a 1.5+ shot, rhythm follows each normal shot with N tiny ones | PC card pc-pow-bait (BENCH-408), 2 robots x 24 seeds from 800000, A/A +1.35 +- 0.86, after #1524 | pooled v c (multiarm): bait 20 -3.55 +- 0.88, bait 40 -9.37 +- 5.98, bait 80 -16.24 +- 5.59, rhythm 2 -14.43 +- 0.90, rhythm 4 -16.49 +- 2.20; per robot v c every arm negative (DrussGT -3.1 to -16.7, ScalarR -2.7 to -18.6) | closed: holding fire or firing tiny shots costs more shots than the copying enemy loses by firing heavy; the cause (they copy our last power) is real but this design does not exploit it |
| Range hold v ScalarR: mov.dist=260 / 300 / 350 with mov.dist-hard=1 (the copy of our power is not applied inside 325 px, where it fires 1.95 on every shot), 12 seeds from 900100, arms c / aa / d260 / d300 / d350, truth logs | 13 Dec, cloud | d260 -11.7 +- 3.3, d300 -11.7 +- 3.9, d350 -11.8 +- 3.8 v c (v aa -9.1 / -9.2 / -9.3). Mean range 296 / 334 / 374 px v 495. Its 1.95 shots: 12.9k / 13.4k / 11.4k a battle-set v 10.6k, hit rate inside 325 px 14.2% / 12.2% / 13.9% (v 12.6% on master's few), at or over its 12.5% break-even | closed: the pin works but its heavy fire does not waste its energy at that range, and close range costs our tiny-shot game |
| Timed bait (POW-29: `pow.timed=W`, our shot ordered in the last W ticks before the enemy gun is ready goes at 1.9; `pow.timed-hold=H` waits for the window; `pow.timed-every`), arms t1 (W1, H12, every 60), t2 (W2), t3h (W3, H10, every 60), t3hh (W3, H10) on DrussGT 3.1.20 and ScalarR, 6 seeds from 901000, truth logs | 13 Dec, cloud, knob in a commit before the arms were built | v c (v aa): ScalarR t1 -9.1, t2 +0.2 (-7.1), t3h -11.8, t3hh -8.7; DrussGT t1 -12.9, t2 -5.7 (-0.9), t3h -17.3, t3hh -14.4. Hold arms halve our tiny shots (5,100 to 2,400 a battle). A lone timed heavy does not draw a heavy reply: heavy replies after a tiny-then-heavy pair by ticks between our order and its fire, DrussGT 0% at 1-2, 2% at 3, 10% at 4-5; ScalarR 7-10% at 1-3, 24-33% at 4-10; timed lone heavies 1% (DrussGT) and 10% (ScalarR) v master's own lone heavies 16% / 27%. Heavy replies come after runs of two or more heavy shots (53-83%) | closed (design 1 of C3/C6 power copy): neither robot copies the last shot alone; the copy needs a heavy run, which is the heavy-every-X lever that lost (-15 to -35). Not retried without a design that makes a run cheap  Code dropped, not merged (PR 1555 keeps the read tools and results only). |
| Zone bait (POW-30: `pow.zone=2` / `3` heavy shots in a run at 1.9 while the enemy has 65+ energy (ScalarR 60+, beyond 330 px), round 1+, master's power otherwise, no holds) on DrussGT 3.1.20 and ScalarR, 12 seeds from 902000, arms c / aa / z2 / z3, truth logs | 13 Dec, cloud | ScalarR z2 +1.6 +- 4.3 v c (+2.8 v aa), z3 -0.7 (+0.5); DrussGT z2 -1.5 +- 5.0 (-1.7), z3 -3.1 +- 2.2 (-3.3). The zone adds almost no heavy shots of ours, because master already fires heavy at that energy: extra heavy a battle ScalarR z2 +47 / z3 +39, DrussGT +3 / +1; extra heavy replies per extra bait shot 0.86 / 0.40 on ScalarR (break-even 1.3), none on DrussGT. A clean run-then-tiny curve (6 or 10 heavies then 12 tiny, DrussGT, 8 seeds from 897000) shows no carry-over: 98% heavy while the run lasts, 9-10% on the first tiny shot, 0% after | closed: DrussGT's copy has a one-shot memory, so replies only equal our heavy shots fired; ScalarR returns under 1 reply per bait shot. Power bait is closed on both robots; untried only a design that makes our heavy shot itself pay (aim), which is C6  Code dropped, not merged (PR 1555 keeps the read tools and results only). |
| Sizing of choosing their power per state (their hit rate on us by power class, range and ticks since our last reversal; ScalarR and DrussGT, master and its A/A copy, 24 battles each from 902000, 195k and 256k bullets) | 13 Dec, read only | Heavy (1.5+) hit rate: ScalarR 9.6% at 300-450 px, 6.9% at 450-550, 7.1% at 550+, 32.5% under 300 (375 bullets); DrussGT 8.8 / 7.1 / 7.5%, none under 300. By ticks since our reversal: 7.1-8.2% heavy in all three buckets. Tiny hit rate 9-13%. Energy value to us of one of its shots: heavy 1.95 - 15.55 x hit rate = +0.46 (9.6%) to +0.86 (7%); tiny about +0.03. Spread across states under 0.4 a shot; under 300 px heavy is negative (-3.1 at 32%) but is 0.2% of its bullets | no state steering worth building: the gain is in the number of heavy replies (each +0.5 to +0.9), which cost our own heavy shot (-0.8 at our 7% hit rate), so net about 0; the state spread is under 0.4 a shot on a few percent of shots, far below +3 |
| Our heavy (1.5+) shots v DrussGT 3.1.20 and ScalarR (our bullets from truth logs, master and its A/A copy, 48 battles a robot from 902000; hit read from the enemy's energy drop at the bullet's end) | 13 Dec, read only | Heavy hit rate 6.2-6.4% v tiny 7.0-7.1% (6.7-7% at E65+). It falls through the battle while tiny stays flat: DrussGT 7.9% in rounds 0-4, 6.4 / 6.4 / 5.7 / 7.2 / 6.0 / 5.8% in the next bins; ScalarR 7.1% to 5.5%; round 0 alone 8.5% (ScalarR) and 11.3% (DrussGT). By range, heavy 11.5% at 250-350 px (DrussGT, 497 bullets), 6.2-6.6% from 350 px out, 5.7-6.2% at 550+. Heavy shots hit better the faster the target moves sideways (4.6-5% under 4 px/tick, 7-7.2% over 7) and worse at enemy energy under 40 (4.3-5.7%) | the heavy shots are under the 7% bait break-even from round 5 on, so each costs about -0.9 energy; cause = they learn our heavy aim after round 0, not range or flight time |
| gun.peak-min-pow (GUN-35: the GUN-34 peak pick, k = 3 and 2, only on shots of 1.5+) on DrussGT and ScalarR, 12 seeds from 903000, arms c / aa / ph3 / ph2, truth logs | 13 Dec, cloud | share v c / v aa: DrussGT ph3 +0.5 / +2.0, ph2 +2.3 / +3.8 (+-3.6 to 4.8); ScalarR ph3 -4.9 / +0.3, ph2 -4.1 / +1.1. Heavy hit rate unchanged: 6.3% (c, aa) v 6.4 / 6.6% DrussGT, 6.4% v 6.0 / 6.3% ScalarR; late-battle heavy 5.9% v 6.0 / 6.3% | closed, code dropped: a wider heavy spread does not stop the heavy hit rate falling; every low end is below 0 |
| DrussGT 3.1.20 heavy replies by its own energy, after our heavy shot (56 master battles, 599k of its bullets) | 13 Dec, read only | 97-100% heavy at 65+, 75% at 55-65, 18% at 40-50, 0% under 40; copy off in round 0 (2% heavy), 61% in rounds 1-2, 75-78% from round 3; after our tiny shots 0.10-0.18 at every energy; its running hit rate stays 6-10% so no switch-off | evidence for C6, not a lever; any bait sits at energy 65+ and rounds 1+ |

**Status.** Open. **Next untried design:** firing the mid-power shots ScalarR fires (a 5.8-shot a
round class at 9% hit) on a per-robot line, and a surf-key hit-rate fit against these two as the
reference; both were named in the four-read and not built.

---

## C7. The danger estimate does not predict hits

**Statement.** The surf's danger for the path it picks has no information about whether that path
is hit (chosen-path AUC 0.50; pair 0.58; hits-only 0.546). This was found on 18 and 29 Nov, filed
as an information gap, and re-found on 11 Dec. It is the likeliest common root of C1, C2 and C6.

**Evidence.** Hit rate flat across price percentile (C2). Replays: no alternative pricing dodges
more (30 Nov danger-pricing replay); per-robot weight refit lost in battle. Exchange rate 1% damage
= about 0.15 points on the 192 robots. Candidate pricing ceilings about +0.5 a robot (+0.08 APS).

**Levers tried.** Wave-weight, view-learn, power in price, pair price, flattener on while heavy
hits cluster (#1444), lock break `mov.lock-at` (field-wide lock excess about 0; RaikoMX +10.5 over 20
seeds, card pc-locks73; Identity pc-locks75; 60-robot panel #1447/#1450; cloud locks of the next tiers, 16 seeds each from 850000-852000: WhiteFang +2.11 (low +0.34) v c and +1.43 (low -0.67) v aa over 32 seeds, so plausible but not a lock; ForceMajeure, MrFreeze, Intra, Dookious, Pris, Boque, DumDum, BottomUp, Assertive none hold, and Pris's +4.9 v c is its A/A swing of +4.4), depth 3 and time-soft (C2). All other
danger-model changes are flat or per-robot only as of 12 Dec.

| Lever or read | n | Result | Status |
|---|---|---|---|
| mov.lock-at=1 on RaikoMX (pc-locks73) | #1449, 11 Dec | +5.3 v c, 0.0 v aa over 48 seeds; the A/A copy was +5.3 above c on the PC | not held |
| mov.lock-at=1, 60-robot panel (pc-lockbreak) | #1450, 11 Dec | -0.04 +- 0.40 v c field-wide, A/A +0.00; six robots led at 12 seeds | flat; the six failed a 16-seed cloud lock (Identity +2.0 lo 0.0 v c, +3.0 lo +0.7 v aa) |
| mov.lock-at=1 tiers 2 and 3 (WhiteFang, ForceMajeure, MrFreeze, Intra, Pris, Dookious, Boque, DumDum, BottomUp, Assertive) | cloud, 12 Dec | no robot with low end above 0 v c and aa; WhiteFang 32 seeds +2.11 v c, +1.43 (lo -0.67) v aa | closed |
| mov.lock-at=1/2 on the five blow-out robots | cloud, 12 Dec | all within +-2.7 of c and aa; blow-out rate unchanged | closed |
| flat-on from round start (fq) on Seraphim (pc-locks74) | #1453, #1455 | +5.3 v c, +4.2 v aa, 48 seeds, A/A +0.31 | paid per robot, banked |
| flat-on fq cloud screens, about 90 robots (s3 panel, ranks 41-80) | cloud, 12 Dec | no robot with low end above 0 v both; Fenrir, MrFreeze, Perpy, Yngwie, WhiteFang leads failed reruns | closed field-wide |
| Per-round hit-distribution density (past firing GFs within 0.08 of our GF, 5+ shots) as an offline score, 19 robots | 12 Dec read | hit v non-hit AUC: whole battle c 0.497, BB 0.508; this round only c 0.513, BB 0.514 | a kernel density carries no signal (bar 0.58); a learned scorer would also cap near +0.5 a robot |
| mov.wall-view (MOVE-109): hit view with BB's wall features (mae, wall-stick) beside the nine existing views | this PR, 12 Dec | w1 -0.25 +-0.6, w2 -0.5 +-0.6 v control, 25 robots x 12 seeds | closed: the wall-feature gap in the views is not the missing information |
| Learning-speed gate for "train the danger on virtual waves / shorten the shot-down hold" (pair-path learning curve, c v BB, 64 surfed robots; dodge-study/pair-path-11dec/learning-curve.txt) | 12 Dec, existing truth logs | hit per bullet c/BB is 1.71 in rounds 0-4, 2.03 in 5-14, 1.95 in 15-34, and 1.86 in the first 150 shots, 1.93 in shots 150-500, 1.82 after 500: the gap is there from the first round and does not close or widen with learning, so a faster-learning danger cannot be what BB has | gate failed: no virtual-wave or hold-length build; the cause is not learning speed |
| Wave-detection accuracy (truth fires v our EW detections and HF records; 8 wall-hold robots x 3 seeds x 2 arms, 42 of 48 battles read, 62,100 enemy bullets of 0.5+ power, seeds 996000+, `plans/hf.arms`) | 12 Dec | undetected 0.1-0.2% of fires, wrong fire tick 0.0%, power off by over 0.15 on 1.3% (energy-ledger ambiguity, same on both arms), detected more than 2 ticks late 0.0%; hits with no wave 12 of about 4,200 (0.3%) | closed: wave sight is not the 2x |
| Slow/stopped-state read of our gun on ScalarR 0.005h.053-noshield (c and aa, 12 seeds from 1000000, truth logs, 11.6k c shots of 0.5+ power) | 12 Dec, cloud read | our hit 5.9% when ScalarR's lateral speed at fire is 1 or under (859 shots, 7.4% of shots) v 6.4% at 1-5 and 7.2% at 5+ (aa 5.2/6.3/6.0). Where the shots go: it starts moving 1-2 ticks after our shot in 80% of cases and lands over a flat spread of 0.8 escape angles each way (sd 0.5), our aim offset and its landing are uncorrelated (r -0.01); the restart direction is 53% the reverse of its last run and 55% toward the side with more room. Replaying the landings, a head-on shot would hit 7.8% v our 5.9% (a fixed 0.25-0.4 offset along the later direction 10-11%, not knowable at fire). State is 7% of shots, so the ceiling is about +0.3 points of hit rate (+5% damage), inside 12-seed noise | read only |
| ScalarR's hit rate on master v BeepBoop v Nullstride (5 seeds from 1020000, 15 truth battles, ScalarR's bullets at each) | 12 Dec, cloud read | ScalarR hits master 8.0% of its bullets, BeepBoop 9.5%, Nullstride 10.1%: neither leader is hit less, in any power class (1.95+ 7.4 / 10.8 / 12.4), distance band (450-600 px 7.1 / 6.4 / 7.5; under 300 px 38 / 19 / 21 on 86 / 499 / 390 bullets) or round bucket. Damage taken a round is level (31.7 / 30.8 / 33.0). What differs is its fire: 223 bullets a round at 0.36 average power at master, 563 and 515 at 0.14-0.15 at BeepBoop and Nullstride, rounds 2,805 v 6,542 and 6,013 ticks (share 34-38 v 60 and 46-59) | no hit-less behaviour to copy; the gap is the exchange (C3, C6), ScalarR fires tiny when its opponent does |
| pow.cap=0.15 / 0.3 on ScalarR 0.005h.053-noshield (tiny-for-tiny, the power BeepBoop and Nullstride fire at it), seeds from 1030000, stopped at 3 seeds | 12 Dec, cloud | share 22.1 / 24.3 v master 36.9 (2 seeds) and its A/A copy 35.6 (1 seed): about -13 on every seed | closed: tiny fire without the leaders' gun and movement loses 13 points; consistent with Incognito and DrussGT rows (C3) |
| pow.light=0.1 with pow.lead 10 / 20 (POW-24, branch claude/pow24-light: cap 0.1 while our energy is under the enemy's plus the lead) on ScalarR 0.005h.053-noshield, seeds from 1040000, stopped at 3 seeds | 12 Dec, cloud | share 19.7 / 20.3 v master 43.7 and A/A copy 41.5 (about -22 on every seed). ScalarR follows to 0.11 average power, 735 bullets a round at us (master regime 221), rounds 8,400 ticks v 2,800. Its hit rate on us 10.8% v 10.2% in the master regime; ours on tiny shots 6.3% (77k shots), the same as master's tiny 6.2-6.3%: at equal volume it hits us 1.7x as often. We take 40 a round v 30 | closed as a whole mode for ScalarR: cheap fire makes the exchange a pure aim-and-dodge contest and our tiny-shot hit rate (6.3% v ScalarR's 10.8%) loses it; the lever is the tiny-shot aim v ScalarR (C6), not the power |
| Execution of our shots (does the bullet leave on the angle the gun wanted: AX telemetry on every shot, c build with one log line, ScalarR 0.005h.053-noshield and DrussGT 3.1.20, 4 seeds from 1050000, 51k ScalarR and 19k DrussGT shots matched to the real bullet in the truth logs) | 12 Dec, cloud read | the bullet's heading equals the aim ordered the tick before to 0.00003-0.00025 rad (tiny and heavy alike), so there is no gun-turn lag and no fire before aligned; its origin is our position at the fire tick to 0.01 px; the constant-velocity guess of that position the aim used is 0.9 px off (lateral angle sd 0.002 rad, no bias; the bot half-width is 0.036); fire is on the first cool tick for 94% of shots, the rest 1.3 ticks late on average (hold rules and settling), under 1% of shot rate; the gun heat is 0 at every fire | closed: shot execution is not the 20% hit-rate edge on either robot; no fix to build |
| Gun angle normalisation (does the aim use a wall-aware reachable range and the bot's full width: code read, then truth logs on ScalarR 55k and DrussGT 29k tiny shots, 4 seeds from 1050000) | 12 Dec, cloud read | both exist already in the guns that use guess factors (per-side wall-aware escape angle, full-width precise intersection); the main gun is a displacement replay with no GF scale at all, but its straight-line replay ignores walls and drops any neighbour that lands outside the field. Tiny-shot hit 6.7% / 6.4%; no cliff at the GF ends (|GF|>0.8 hits 5.3-6.4%, centre 7.6-8.1%); enemy within 40 px of a wall at the crossing is 25% / 27% of shots and hits 5.5% / 5.2% v 7.0-7.3% elsewhere | cause for GUN-33 |
| gun.wall-clamp=1 (GUN-33: replayed points outside the field are clamped to the wall instead of dropped), ScalarR and DrussGT x 12 seeds from 1060000, arms c / aa / wc | 12 Dec, cloud | ScalarR wc v aa -2.2 +- 1.7, v c -0.8 +- 1.5 (aa v c +1.5); DrussGT wc v aa -5.7 +- 2.1, v c -6.6 +- 3.0 (aa v c -0.9) | closed, code dropped: the dropped neighbours are better than a wall-clamped guess; next untried is a wall-following replay (the target slides along the wall) rather than a clamp |
| Aim disagreement (Yngwie, Versatile, HebusLeTroll, Jen; truth logs c v BB, 0.5-2.0 power shots at lateral speed over 1, c 15.5k and BB 13.4k shots) | 12 Dec, cloud read | against the enemy's real path: c actual 11.3%, head-on 19.8%, linear 11.9%; BB actual 14.7%, head-on 9.6%, linear 10.4%. 11.8% of c's shots (BB 0.5%) were at a frozen, dead enemy (the truth log keeps its last position); without them c head-on 9.1% v actual 11.4%, steady state head-on 7.9% v 11.3%, so the 29% head-on read was an artefact. Residual: Jen, c linear 21.0% v actual 9.3% (BB actual 10.7, linear 9.5), one robot | head-on lane closed, nothing built; Jen parked |
| Dodge test and offline replay on DrussGT / ScalarR (26 battles from 790000): do their bullets avoid our past aim, and does a hits-only or avoid-recent gun model fit better | 12 Dec, cloud read | arrival v past fired angles 0.995 / 0.996 of the future, v hit angles 1.01 / 0.99: no avoidance. Offline replay: hits-only half-life 20-200 8.8-9.8%, avoid-recent 10.3-10.8% v all-waves 10.5-11.5%, collision-filtered and calibrated 7.7 / 7.9% v real 7.6 / 7.4% | no lead, nothing built |
| gun.wall-slide=1 / 2 (GUN-33: the main gun's replayed point outside the field stops where the path meets the wall / folds back off the walls, instead of being dropped), ScalarR and DrussGT x 12 seeds from 1070000, arms c / aa / w1 / w2 | 12 Dec, cloud | ScalarR w1 -0.3 +- 1.8 v aa (-2.3 v c), w2 +0.3 +- 1.9 v aa (-1.7 v c); DrussGT w1 -2.1 +- 2.0 v aa (-7.4 v c), w2 -1.0 +- 1.6 v aa (-6.4 v c); the aa build itself reads -2.0 (ScalarR) and -5.4 (DrussGT) v the release jar | closed, code dropped: flat v the A/A copy beside the clamp (C6 row above) that lost; the walled neighbours are not a recoverable aim signal |
| gun.slow=1 / 2 (GUN-32: head-on when the target's lateral speed is 1 / 2 px a tick or under) on ScalarR 0.005h.053-noshield, 12 seeds from 1010000, arms c, A/A copy built from HEAD, s1, s2 | 12 Dec, cloud | share s1 39.8 v ab 39.5 (+0.3 +-2.2), v c 41.0 (-1.2 +-2.5); s2 34.0 (-5.5 +-1.8 v ab, -7.1 v c). Hit rate in the slow state fell, 4.4% (A/A) to 3.0% (s1) to 2.3% (s2), against the 7.8% the landing replay promised for head-on | closed: the replay overstates head-on (the target moves off the line after the shot and our bullets meet its tiny ones, as on PinkPanther); code dropped, not committed |
| Bullet-on-bullet read (are BB's enemy bullets shot down more, so fewer reach us; truth logs, master v BB, 29 robots, 428k enemy bullets of 0.5+ power, from the 30 Nov blow-out set) | 12 Dec, existing truth logs | on the 23 robots where neither arm shoots most bullets down: bullets ended by a bullet collision 8.7% master v 9.2% BB (+0.5); hit 8.3% v 6.7% (-1.6). Even if every extra shot-down BB bullet would have hit at the base rate it explains about 0.04 of the 1.6 points. Six robots are shield-class (master shoots 50-99% of their bullets down on Jen, Mozart, X2, Exterminator) and are a different cause (C8) | closed: shot-down bullets are not the 2x; no lever |
| POW-25 confidence-gated power (pow.conf=T, heavy 1.9 / light 1.2 on aim agreement), 36 BB-lead robots x8 seeds (760000+), c/aa/T=0.34/T=0.42 | 12 Dec, cloud | pooled v c -0.44 +-0.63 (0.34), -0.50 +-0.67 (0.42); v aa -0.40 +-0.55 / -0.47 +-0.62; skips equal (3.3); no robot clears low end above 0 v both (BlackBox 0.42 +3.0/+4.5 lo -0.1/+1.2, Caligula +0.8/+2.4 lo -2.0/+0.6: noise) | closed as a plain gate: aim agreement does not separate where BB's 0.5+ shots hit more (C6). Next untried: a faster-adapting model for 0.5+ aim, or joint with the POW-24 reversal gate |
| A/A noise (an2, 19 robots x 24 seeds) | 12 Dec | per-seed sd of aa-c about 4.0; 12-seed mean sd about 1.2; a lead needs about +3.5 to clear the bar | reference |
| mov.wave-weight (danger scaled by a wave's fitted hit odds from distance, power, lateral speed, speed, wall) | 14 learners x 4-8 seeds, 113 battles | v aa -0.9 to -1.2, v c -1.1 to -1.4; paired with mov.shadow-disc (10 learners, 163 battles) +1.0 v aa, -0.6 v c | closed |
| mov.view-learn=3 (each danger view weighted by the density it put where bullets hit, cubed) | 10 learners x 4 seeds; Seraphim x 24; PinkPanther x 12 | +1.8 v aa (low +0.3), +1.9 v c (low -1.2); Seraphim +2.8 v aa (low -0.9), +2.8 v c (low -0.5); PinkPanther +0.4 v aa | closed, no holder |
| Pair path in two-deep stacks (offline, truth logs, 530k pairs, 63 surfed + 14 shield robots) | c v BB | end point in the enemy's hit-dense GF band 20.6% v 19.1% (equal); a late reversal is hit more in both (c 5.0 v 3.4%, BB 2.8 v 1.9%); wave-2 hit rate x1.7 on c in every density cell | no joint-pricing lead |
| Enemy learning curve (offline, 773k bullets) | same robots | hit per bullet c v BB rounds 0-4 4.6 v 2.7%, 5-14 4.0 v 2.0%, 15-34 3.6 v 1.9% (x1.7-2.0); by shots fired x1.9/1.9/1.8 | gap present from round 0: not enemy learning |
| Untrained-gun cells (shots fired under 150) | same | ratio 1.7-2.3 in every cell of aim GF, our speed, distance, tick; head-on and stopped shots are 38% of the gap | not posture |
| Interception and misread | same | bullets destroyed c 7.7% v BB 9.1%; hit per surviving bullet x1.9; confound-free hit x1.8 | does not explain the gap; shield class is the reverse (c destroys 83% v 25%) |
| Flat-on views on 20 danger-panel robots | 20 x 12 seeds x 3 arms, 720 battles | v c +0.14 +- 0.86, v aa +0.29 +- 1.00; WhiteFang +4.3 v c (low +1.2) but +2.2 v aa (low -0.1); ForceMajeure +5.6 v aa only because its A/A copy sat -3.7 below c | per-robot holders only |

Reading across the rows: the hit gap is 1.7-2.0x from round 0, in every aim, distance, speed and tick cell, so it is not enemy learning, interception, posture or a joint price; it sits in how the first-chosen side relates to where the enemy's gun aims (see C1, C2).

**Offline result (12 Dec, `docs/bench/local` not committed; script `c7_eval.py`/`c7_an.py` with the bench data):**

| Test | Date | Result | Status |
|---|---|---|---|
| Offline decision test of the "score the options on the hit distribution" design (SRG telemetry: each option's first-wave footprint in guess factor; the fired bullet's real GF says exactly which options it would have hit; 13 readable robots, 52.8k waves, partial 6-seed run from 930000) | 12 Dec, offline | Today's pick: footprint hit 9.1% (first record) / 9.5% (mid), v 13% for any fixed option, so the price already selects. Observable hits-only kernel D as chooser: 11.3% / 9.5%, worse alone; paired with today's price 9.2-9.7%. Oracle fired-GF density (not observable): 10.3% / 9.3% alone, 8.9-9.1% paired. Oracle replica gun (K=40 in fire-time features, not observable) paired with today's price: 8.6% / 8.8%, the ceiling, about 5-7% fewer hits; per robot best Mikey 11.0 -> 9.0%, Boque 9.5 -> 7.9%, WaveSurferPG 11.3 -> 10.1%, with the observable D getting Mikey 10.2%, Boque 9.0%, WaveSurferPG 11.3% | the design does not clear the gate (observable scorer does not beat today's price); no battle build |
| Same offline test, observable feature scorer (K=12 nearest earlier HITS in fire-time features, kernel on our GF at the hit, blended with today's price at weight 1) on Mikey, Boque, WaveSurferPG | 12 Dec, offline | mid record: Mikey 11.0 -> 9.8%, Boque 9.5 -> 8.6%, WaveSurferPG 11.3 -> 11.0% (about 10% fewer hits on two robots); first record flat or worse. This is what the surf's own hit views already estimate, and a 10% hit cut is about +1 point, under the 3.5 a 12-seed cloud lead needs | not built: cannot clear the cloud bar, duplicates the views |
| Observe-first path read, c v BB on four strong learners where BB leads by 9-13 (Wavelet 60 v 73, YersiniaPestis 64 v 75, Samekh 71 v 79, Tron 75 v 85; 6 seeds 937000, truth logs; 210 rounds each) | 12 Dec, truth logs | Paths are alike on every axis read: lateral velocity through a wave (+5 px/tick at fire, 0 about 17 ticks later, same shape), speed (5.0-5.3), ticks since our last reversal at fire (median 10 v 11), ticks to the next one (23 v 23), run length between reversals (16 v 16), our spread of pass position given fire-time features (same-bin probability 0.17-0.19 both, entropy equal). BB stands 15 px farther (475 v 460). Hit rate 7.3 v 5.8% (Tron 7.1 v 5.7, Samekh 7.3 v 5.8, Wavelet 10.1 v 8.2, Yersinia 8.0 v 6.4): the whole gap is passes within 0.06 GF (about a bot half-width) of the fired aim, 7.9% of bullets v 6.5-6.9%; beyond 0.1 GF nothing hits either way. Rounds end differently: BB finishes sooner (Wavelet 1,750 v 2,784 ticks, others 5-8% shorter) with more energy left (Wavelet 25 v 17, Tron 42 v 30) and the enemy lower (0.6-2.9 v 2.3-5.1) | no path difference to copy; the gap on these four sits in round length and finish (C3) and the 15% of passes inside the aim window (C7) | 
| Power from tick 0 on Wavelet, YersiniaPestis, Samekh, Tron (same 210 rounds): enemy shot power v ours | 12 Dec, truth logs | The enemy's power does not follow ours: its first-300-tick power is the same against us and against BB (Wavelet 1.40 v 1.36, Yersinia 1.9 v 1.9, Samekh 2.0 v 2.0, Tron 2.03 v 2.00) although ours differs (Wavelet 0.78 v 1.11, Tron 1.92 v 1.65). Wavelet rounds: we fire 166 shots at 0.66, BB 113 at 0.85 | the ScalarR-style power-tracking cause is absent, so no very low `pow.cap` line; Wavelet is a long-round robot where we fire more, lighter shots |
| `pow.floor=1.0` / `1.2` (energy 0) on Wavelet, to match BB's heavier shots (12 seeds 938000) | 12 Dec, cloud | 1.0: -3.9 v c (lo -9.3), -3.9 v aa; 1.2: -1.8 v c (lo -6.6), -1.8 v aa | closed (C3: power floor on Wavelet) |

**Status.** Open (learning speed is not it: see the 12 Dec learning-speed gate row), and the programme the other open causes feed. **Next untried design:** learn the enemy's
hit distribution from the shots it fires at *us in this round* and score the three options on that
distribution directly (an offline scorer first, fit on truth logs, accepted only if chosen-path AUC
moves above 0.58 before any battle).

---

## C8. Per-robot lines and the BeepBoop-only wall-bump drive

**Statement.** Per-robot config lines are the one route that pays steadily (about +0.1 APS a week
as banked); field-wide switches have been flat.

**Evidence.** 3.25 to 3.26 live +0.22 in 12 days; lined robots realised about 70% of the PC figure
in the 3.26 check. Banked 11-12 Dec unreleased: about +0.09 APS in lines plus +0.024 from the BB drive.
The wall-bump drive (GHOST-1, `mov.ghost`, off by default, BB only) scored +30.5 and +33.1
paired v master on BB over 4 seeds, and +29.2 on the PC card. The 12 Dec probe over 1,212 robots found
no other robot to lock (median gain -64; only Ender +1.3, Fire +1.1): the lane is closed outside BB.
- Stop-go table (POISON-2) class, 12 Dec: PR 1441's dodge ratio showed BB -0.257 v master on the 6 stop-go
  robots with reads, but that is an artefact of the ratio (stop-go makes our spot carry no information,
  so our ratio sits at 1.0); raw hit rate is lowest for master (4.16% v BB 6.00%). Fresh truth on all 10
  table robots, 4 seeds (848000+): share master 82.1 v BB 82.3, master ahead on 6 of 10. BB leads only on
  PulsarMax (57 v 78; its gun reads stop-go from round 0); `mov.stop-go=0` on PulsarMax, 12 seeds
  (849000+): +0.81 v c, -3.26 v aa, and with `mov.lock-at=1` -7.25 (low -0.52) v aa: closed. Stop-go off
  on Wisdom failed 9 Dec (-4.8 v c); Chironex's entry was picked against surf (+3.8 / +1.3).

Fire-timing misread (our shot fired on the tick our own bullet lands, hiding its energy drop;
12 Dec, 35 learners, 216 + 64 battles): masked shots hit 7.9% v 7.4% clean over 6,030 masked; Gaff
+4.3 (z 1.9) and nothing else leads after a confirmation run. Closed, no knob built.

**Per-robot line hunting, ranks 41-80 (12 Dec).** Of the 27 robots where BB leads by 4-18 points, 24 are strong learners (gun learner share 61-85%: no diagnosed lever), RamRod (ram line, +2.9) and DiamondStealer (distance line) are already lined, and Perpy is a head-on shooter (74% head-on). Perpy `mov.head-on` 0.5 / 1 v master over 12 seeds: +1.3 / -1.5 (se 1.3), v A/A +1.1 / -1.7: flat, closed.

**Line hunts (12 Dec, cloud, 12 seeds each; a hold needs low end above 0 v c and aa).**

| Lever | Robots | Result | Status |
|---|---|---|---|
| mov.rev-prior=8 on guns whose fired GF follows our ticks since reversal (eta 0.18-0.45 in my truth logs, none lined before) | killer, Tirunculus, Podgy, mahrram, Bulldozer, Helios, Parakeet, Whiskey, Lynx; seeds 931000 | no robot holds: Podgy +1.2 (lo -0.3), Tirunculus +0.2, mahrram +0.3, Bulldozer -0.1, Parakeet +0.1, Whiskey -0.1; harmful: killer -3.7, Helios -11.8, Lynx -14.9 | closed on these nine; the nine robots where it held (9 Dec) had eta 0.5-0.76 |
| Reversal-key scan of 12 unscreened ranks 41-140 (hit rate of enemy bullets by ticks since our reversal; 2 seeds 933000, truth logs) | Tron, YersiniaPestis, Garm, Perpy, GalbaMicro, LeeroyJenkins2, RainingFire, GalbaMini, TimbotNoPrediction, Chimera, OldManXP, MannyPacquiao | no robot keys on reversals: hit rate flat across the 0-120 tick bins (max/min 1.1-2.3 on cells of 15+ bullets; OldManXP and Chimera 3 on thin cells) | nothing to line; no rev-prior screen run |
| Close-range / big-gap read of 8 ledger-gap robots (c v BB truth, 4 seeds 934000; ledger gaps 4-11 points) | Jammy, SquirmyToad, FenixTrack, Oranges, BoxCar, PanzerGeneral, AntiRebel, Predator | bench gap to BB only 0.6-2.8 points (Jammy -1.3: master ahead); every robot 92-99% share; the old gaps were not reproduced | no lever; stale ledger gaps |
| `mov.head-on=0.5` on the six head-on shooters with a real hit rate (3-13%) and any gap (12 seeds 935000, 3 arms) | SmallDevil, Chaser, RamboT, ROBv400, Relentless, Mbh | flat: v c +0.0..+0.3, SmallDevil -1.1 (lo -3.4), RamboT -0.3; none above zero v aa | closed on these six; head-on shooters at low hit rates are shielded, so the 221 'plain aim' group holds little to gain |
| `mov.head-on=1` on the two surfed plain-aim robots outside the 85-97 band that are not shield-listed (sizing: 17 surfed robots where BB takes 2-5x less head-on/linear damage; 16 seeds 936000) | Caligula, MatchupMicro | flat: Caligula -0.0 v c (lo -2.3), -0.6 v aa; MatchupMicro +0.0 v c (lo -1.3), -0.1 v aa | closed; the floor does not reach what BB's surf avoids on these |
| `mov.head-on=0.5` and `=1` on the surfed plain-aim robots in the 85-97 band (60%+ of shots head-on/linear, we take 2-5x BB's head-on/linear damage; sizing over 305 robots: 57 shielded plain-aim robots hold ~+0.3/robot, 17 surfed ~+2.7) at 12 seeds 857000, 4 arms; leads locked at 16 fresh seeds 858000, Ares rerun 16 seeds 859000 | Flower, TheoryOfEverything, Apoptygma, Neutrino, Cthulhu, Ice, Caligula, Ares | screen pooled +0.14 / -0.06 v c; Flower -1.5 / -2.2 and Ice -0.3 / -1.3 harmed; lock: ToE, Neutrino, Caligula, Cthulhu flat (best Neutrino h1 +1.14 lo +0.12 v c, +0.16 v aa); Ares `=1` HOLDS on 32 fresh seeds: +1.62 (lo +0.58) v c, +1.36 (lo +0.44) v aa | Ares line to the lock card; closed on the other seven: the floor on the fire bearing does not reach what BB's surf avoids |

**Status.** Paid. Field-wide versions of any line are a separate lever and need their own entry.

---

## C9. Load and skipped turns

**Statement.** Live 3.26 reads below the bench because the bullet shield breaks under load and skipped
turns, not because of the CPU constant alone.

**Evidence.** 9-11 Dec: Musashi's shield intercepts 2,059 of 2,063 shots at 3.27M and 1,368 of 1,925 at
1.5M; BlackSwans and GlowBlow flip between about 94 held and about 72 broken; Holden held in 3 of 10 live
battles. The variable is skipped turns a battle. Skips came from 16 parallel JVMs and GC pauses
(#1090: skips -1/3). A live client after a leaker robot must restart its JVM.
- 11 Dec, Musashi at 1.5M: skips decide intercepts (r about -0.6 to -0.76 per battle on Musashi, Mjolnir, ChumbaMini). JFR: a young G1 pause every ~2 s (10-34 ms); our thread is 43% of allocation (~36 MB/s): surf predicted-state maps ~23%, predictor RobotState ~18%, HitAngles 9%.

**Levers tried.**

| Lever | PR / date | Result | Status |
|---|---|---|---|
| SHIELD-44 replan on the skipped fire tick | #1343, unmerged | Musashi, Mjolnir, BlackSwans, MirrorPM, ChumbaMini: 1.5M -0.46 v c / -1.52 v aa, 3.27M +0.27 / +0.90 | closed |
| TIME-16 state-log presize and array-copy clone (play identical) | #1452, closed unmerged | Musashi 1.5M skips 64.5 v 66.0 a battle (paired +1.5, about -11 to +14), 12 battles each | closed: allocation cuts of this size do not move skips |

**Profile (12 Dec, JFR of a recorded Musashi battle, 42k ticks, mean 186 us, 12 young GCs).** Inside the shield
drive 94% of samples (247 of 264) are the main gun's aim at the enemy (`MainGun.aimFrom`, a kNN pass);
`ShieldMode.tick` itself is about 2%. Ticks of 0.7 to 1.5 ms are mostly high-allocation ticks (80 to 110 KB
against a 19 KB mean), i.e. aim ticks; only the ticks over 2.7 ms are low-allocation JVM pauses. At 1.5M the
roughly 50 ticks a battle over 1.5 ms match the 23 skips a battle seen there.

**Levers tried.**

| Lever | Date / run | Result | Status |
|---|---|---|---|
| Load baseline at constant 2.0M, 7 collapse robots | 12 Dec, 8 seeds, 982000 | 3 to 11 skips a battle (Musashi 4.8, score 95.2, BlackSwans 10.8, score 70.2): too light to test a lean tick, 1.5M is the load | reference |
| `shd.lean` 0.25 (SHIELD-46, the shield's own aim uses a quarter of the gun's k), constant 1.5M, 7 collapse robots | 12 Dec, 8 seeds, 983000, branch claude/shield-lean-tick | v c / v aa: Musashi -2.2 / -2.3, ChumbaMini -2.5 / -1.7, BlackSwans -1.8 / -2.1, Mjolnir -1.1 / +2.2, MirrorPM -0.7 / -0.5, Holden +2.6 / +0.7, GlowBlow +2.0 / +0.8; all low ends below 0; skips a battle fall only a little (Musashi 30.5 to 24.8, BlackSwans 34.8 to 30.9) | closed: aim is most of the tick's work but cutting its k does not remove the slow ticks or lift the score |

| Allocation profile of the recorded Musashi battle (JFR object-allocation samples, 2 replay passes, 2,352 MB, digest unchanged) | 12 Dec | the aim path (`GunController.aim`, `MainGun.aimFrom`, `KdTree.nearestNeighbor`) allocates 8.1% of all bytes; by first `DuelController` frame: `SurfMover.move` 32%, code outside the duel controller 31%, `shieldDrive` 12.8%, `WaveManager.checkActiveWaves` 10%. The kNN heap is already reused (TIME-12); what is left per aim is the result list and entries | reading: buffer reuse in the aim can remove at most 8% of allocation, the same order as TickMap prealloc (#1452, no skip change); not built until the other 63% is tried |

**Tiny-shot hit rate under load v DrussGT and ScalarR (12 Dec, 85-97 shield box; in test).** Against DrussGT and ScalarR the duel is fought with tiny bullets (DrussGT fires 10,000 tiny and 30-50 heavy bullets a battle at BeepBoop and Nullstride, which copy its power). Question: does master's tiny-shot hit rate fall after skipped turns or at higher load, where BB's does not? Runs: master and BB v DrussGT 3.1.20 and ScalarR, one battle at a time (887000 DrussGT, 888000 ScalarR, 3 seeds) and three at a time (889000, 3 seeds). Read: skips a battle, turn time (result.csv P50/P95; the gun's own time is not logged), tiny-shot hit on fire ticks within 5 ticks after a skip v clean ticks, per arm and per load. Result (21 battles): load is not the cause. Master skips about 30 turns a battle whether one or three battles run (DrussGT 32 / 37, ScalarR 28 / 26; turn P50 1.5-1.9 ms, P95 3.2-3.4 ms), so almost none of its tiny shots follow a skip, and its tiny-shot hit on clean ticks is 7.0% / 7.4% v DrussGT and 7.3% / 7.2% v ScalarR at one / three at a time. BB skips 360-1,440 turns a battle and still hits 8.6-8.9% on clean ticks (7.5-8.8% within 5 ticks after a skip). The tiny-shot gap v these two (about 1.5 points, ~20%) is aim quality at full CPU, not degradation under load. Closed for C9 on this pair.

**Status.** Partly paid. The lean shield tick by a smaller aim k is closed. Remaining untried: caching the aim
across the 3 ticks before the gun is cool; allocation in `SurfMover.move` and the scan path (the aim is only 8%).
