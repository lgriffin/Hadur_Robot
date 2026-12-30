# Own rebuild: the play the reference package gave us, in our own code

Status (30 Dec): the rebuild as one unit is the live line of work (section 9): its danger estimation is built in our own code and read ahead of the control with a reference bank and behind it with ours; the path search and our own fitted bank are to do. Earlier: stage 0 done; stage 1 (the visit view) built and screened: not a class lever, one robot earns a PC card; five counter-movements built and screened (section 8), none a lead on four learners, the matrix card `pc-counter-moves` reads them on 129 robots; the rebuild as one unit has started (section 9): step 1, the danger crowd, is built. Written 2026-12-30
for the agents that carry it on.

This plan is written to be followed by an agent with no memory of the conversation it came from. Read
sections 1 to 5 once, then work the first stage in section 6 that is not done. The findings ledger
(`docs/findings-ledger.md`) stays the record of every result; this plan only says what to build, on which
robots, and what has to be true before a PC card is written.

## 1. Why

The reference package (the ported movement, aim and bullet power, switched on per robot by the `mov.ref`
family of lines) was removed on 30 Dec. The APS check reads the removal at -0.86 APS (± 0.19), control
level. The lines that named it are gone with it, so the robots they named now play the default duel.

| Fact | Figure |
|---|---|
| Robots that lost a line | 345 |
| Gain banked on those lines | 1,139 share points, 0.93 APS of 1,220 robots |
| Two largest bands (4 points and over) | 98 robots, 762 points, two thirds of the loss |
| Forms | mover and aim 198 robots, mover, aim and power 121, mover alone 25, aim memory 1 |
| Release 3.27.3 v removal master, twelve of those robots, cloud, 2 seeds | +8.3 share points (seven learners +8.7 to +20.0, five ordinary robots +0.7 mean) |

The per-robot map is `docs/bench/local/own-rebuild-target-map.tsv`: name, retired form, banked gain, where
the gain was measured, and the removal build's share where a table had it.

## 2. What is known not to work

Read the ledger rows before proposing anything in these families. Each is closed for a class lever:

- One-change path levers on the removal build (search, blend, distance, wall stick, close cost, flip bias,
  cruise, reverse share, speed dips).
- Pictures of where the enemy will shoot built from what we can see (hit views reweighted, end-point map,
  nearest earlier seen shots, joint predictor of eight aims, our own crossings): the 30 Dec replay rows of
  entry C7, and in battle the visit view of section 7.
- A mean power lift, power caps and floors by line, heavier shots.
- Cover by the gun's candidate choice together with the surf's shadow discount, on Grande, RougeDC and
  Knight: closed on the removal build (the on-course bullets stopped do not rise).
- The speed band on learners, blind to the planner (MOVE-45) or known to it (Flutter, section 8): the enemy's
  hit rate does not fall either way. The velocity jitter showed no lead in two battles and was not pursued.
- Staying near (Matador, section 8, and `mov.cruise=0.6`): collapses. Go-to surfing from the first wave
  (Sidestep, section 8, and the 22 Nov run): worse on every learner tried.

## 3. The gap has one lead cause a robot

Removal master to release 3.27.3, truth logs, every bullet followed to its end (ledger C7, 30 Dec):

| Robot | Share gap | Enemy hit rate on us | Our hit rate | Our mean power | Rounds won of 35 | Lead cause |
|---|---|---|---|---|---|---|
| Grande 1.8 | +20.0 | 9.5 to 7.9 | 11.7 to 12.2 | 0.22 to 0.25 | 28.0 to 34.5 | dodge |
| Shadow 3.83c | +18.6 | 8.9 to 7.0 | 11.9 to 10.5 | 0.85 to 1.09 | 28.0 to 34.0 | dodge |
| Tomcat 3.68 | +8.8 | 8.9 to 7.6 | 10.4 to 10.5 | 0.47 to 0.59 | 33.5 to 35.0 | dodge |
| Mirage 0.9.5 | +8.7 | 10.0 to 9.3 | 12.5 to 13.6 | 0.50 to 0.74 | 32.5 to 34.5 | spread: dodge 0.7, aim 1.1, each under its gate |
| PinkPanther 1.1 | +15.0 | 5.9 to 6.4 | 11.4 to 19.1 | 0.87 to 2.06 | 30.5 to 33.5 | aim |
| NeuralPremier 0.51 | +9.9 | 8.1 to 8.1 | 19.4 to 23.7 | 1.89 to 1.84 | 30.0 to 35.0 | aim |
| Ogi v1 | +14.4 | 12.2 to 11.7 | 13.0 to 14.5 | 1.41 to 0.85 | 19.0 to 28.5 | power |

Two seeds a robot: a read, not a credit. What it changes is the panel. A dodge lever screened on
PinkPanther reads level however good it is; so does an aim lever screened on Shadow.

Class rule, release against removal, pooled over the seeds read:

| Class | Rule |
|---|---|
| dodge-led | the enemy's hit rate on us is at least 0.8 points lower in the release |
| aim-led | our hit rate on an enemy with energy left is at least 2 points higher in the release |
| both | both rules hold |
| power-led | neither holds and the release wins at least 3 more rounds of 35 |
| none | nothing above: no line owed |

The rule decides the screens, not the table's last column. Mirage meets no gate on these seeds, so it owes no
line; it rides the dodge screens as a fourth learner to read the hit rate on, and is not counted as a win or
a loss for the class. A robot in class both is screened in the dodge stage and in the aim stage.

## 4. Rules

1. **Own code.** Parts are built from public descriptions of techniques and from our own measurements. The
   removed sources are not consulted. The published 3.27.3 jar is a sealed arm in battles and nothing else.
2. **In the core, behind knobs.** No second robot in the shell. A part joins a mechanism the core already
   has; with no line no object is built and master's play is unchanged.
3. **Fitted, not hand-set.** Numbers come from tools run on our own truth logs and are accepted only when
   battles the fit never saw agree.
4. **A part is judged on its own quantity first**: the dodge on the enemy's hit rate on us, the aim on our
   hit rate on an enemy with energy left at equal or higher power, power on rounds won. Share comes after,
   on that part's class.
5. **Robots are assigned by cause** (section 3), and a class gets a part in one pull request when the part
   holds on the class pooled. No per-robot picks from a two-seed screen.

## 5. Parts, seams and gates

| Part | Class | Seam | Lab gate before any battle | Cloud screen, 2 fresh seeds on the class, v master and its copy |
|---|---|---|---|---|
| Picture | dodge-led | `MoveController.getDangerScore` | time-ordered AUC 0.58 at the crossings flown | enemy hit rate on us down 0.4 points |
| Cover | dodge-led | the surf counting the shot about to fire (C10's open design; the gun-side choice and the shadow discount are closed on the removal build) | none | on-course bullets stopped up; enemy hit rate down 0.4 |
| Path | dodge-led | `SurfMover`'s option generator | none: a path cannot be judged with the enemy's angles held fixed | enemy hit rate down 0.4 |
| Aim | aim-led | the main gun's key | hit rate on recorded enemy movement up 2 points on battles the fit never saw | our hit rate up 2 points at equal or higher power |
| Power | power-led | `PowerPolicy` | none | rounds won up 3 of 35 |

A screen is arms master `c`, its copy `aa`, the candidate, and the 3.27.3 jar as the target, 35 rounds, the
pinned constant, one battle at a time, truth logs on. Report recovery: candidate minus master over release
minus master, on the part's quantity. A part that misses its screen gets no PC card. The credit rule of
`CLAUDE.md` is unchanged.

Retired keys and what stands in their place:

| Retired | Stands in its place |
|---|---|
| `mov.ref` | `mov.visit` (section 7), the cover knobs `gun.cover*`, a path lever when one passes its screen |
| `mov.ref-aim` | the main gun with a fitted key, after its lab gate |
| `mov.ref-pow` | the power policy's own knobs |
| the other eight `mov.ref-*` keys | nothing: they managed the hand-over between two robots |

## 6. Stages

| Stage | What | Done when |
|---|---|---|
| 0 | Target map, cloud bench, the release's lead reproduced | done (section 1) |
| 1 | Picture: the visit view, VISIT-1 and VISIT-2 | done: built, lab gate met, class screen missed, holds on Grande's hit rate; card `pc-visit-grande` to run (section 7) |
| 2 | Cause card: master and the 3.27.3 jar on the 98 robots of the two largest bands, 2 seeds, truth logs on; the class of section 3 for each from `hadur-bench/tools/bullet_outcomes.py` rows | the map has a cause column |
| 3 | Dodge-led class: `mov.visit` robot by robot on the enemy's hit rate, beside a copy of master; cover's movement side; any path lever, each against the 0.4-point screen | a lever passes the screen, then its card |
| 4 | Aim-led class: lab search for inputs the gun's key lacks, on recorded enemy movement (the tick in the round and the energy share are already ruled out, GUN-58) | the lab gate, then the screen |
| 5 | Power-led class: the open power work, rescreened on the class stage 2 names | rounds won up 3 of 35 |

Stages 3, 4 and 5 do not share robots once stage 2 has named the classes, except a robot in class both, which stages 3 and 4 both screen.

## 7. Stage 1: the visit view

`mov.visit=<share>` (VISIT-1) keeps a view of where we crossed every enemy wave, bullet or not, filed under
the main gun's first eight inputs at its weights (`VisitFormula`). From 150 crossings the danger of an
intersection is the other views' score times 1 less the share, plus the share times the view's density there.
`mov.visit-shots=1` (VISIT-2) files only the waves that carried a bullet. Off by default.

| Read | n | Result |
|---|---|---|
| Lab, removal logs, six learners: density at the crossing flown v on-course | 2 seeds each | AUC 0.58 to 0.60 (the window's width alone 0.51 to 0.58); within one wave against windows beside it 0.52 to 0.57 |
| Share v master, share 0.5 | 7 learners x 2 seeds | +2.2, 95% low end over robots -1.4 |
| Share v master, share 0.9 | 7 learners x 2 seeds | -0.7, low end -3.3 |
| Share v master, share 0.5, fresh seeds | 4 dodge-led x 2 seeds | -0.8, low end -4.6 |
| Enemy hit rate on us, share 0.5 minus master, first seeds / fresh seeds | 4 dodge-led | -0.6 / 0.0 points |
| Grande alone, share 0.5 v master: enemy hit rate on us | 10 paired battles | 9.95 to 9.08%, -0.87 (95% interval -1.15 to -0.59), lower in 10 of 10 |
| Grande alone, share 0.5 v two renamed copies of master: enemy hit rate on us | 4 seeds | -0.52 and -0.71; pooled, 10 battles with the view v 18 without, 9.09 v 9.89% |
| Grande alone, share 0.5: share | 10 seeds v master; 4 v the copies | +3.3 v master (interval -0.5 to +7.2); level v the copies (57.5 v 57.7 and 59.0) |

Not held as a class lever: the first seeds' fall in the enemy's hit rate did not repeat on Shadow, Tomcat or
Mirage. Where we usually cross is where the hit views have already found we are not hit, so a price on our
own crossings sends us to crossings with no record; at 0.9 the enemy's hit rate rises on six robots of seven.

Grande is the exception: the view cuts its hit rate on us against master and against both copies, about
half of what the release cuts there. Share is not shown. Grande's shots are light (about 0.57), so 8% fewer
hits is about 2 share points, and one battle against Grande swings 5. The card `pc-visit-grande`
(BENCH-654) reads it on 24 PC seeds against master and its A/A copy; no line is banked before it holds.

What the Grande read changes for every dodge screen: judge the line on the enemy's hit rate per battle, not
on share, and always beside a copy of master. On Grande the hit rate separated at 10 of 10 battles where
share at ten seeds still spans zero; the copies moved the estimate from -0.9 to about -0.6 to -0.8.
The next screen of `mov.visit` is that read on the other robots of the largest loss band, two seeds each.

## 8. Counter-movements: five designs and the matrix card

Single settings of the surf keep reading level (section 2), so this stage does not try another setting. It
builds five different ways of moving, each from a different reason a learning gun hits us, behind one config
key each (off by default), and puts them in one matrix card so the bench says which pays on which robot.

| Design | Key | What changes | Reason |
|---|---|---|---|
| Sidestep (COUNTER-1) | `mov.goto=1` | every wave is surfed by stop points along both orbits, from the first wave | three end points cannot place us beside a bullet's line |
| Matador (COUNTER-2) | `mov.near=0.5` with `mov.goto=1` | the go-to surf prices travel: the nearer of two like-priced ends wins (below 0 the farther) | the release ends its dodges near where they start |
| Shuffle (COUNTER-3) | `mov.mix=0.3` | each wave draws a smooth preference over its firing angles (`MixField`) that scales every option's danger | our pick is a fixed function of our picture; our end point tracks their aim |
| Gearbox (COUNTER-4) | `mov.gear=4` | the three-option surf also rates both orbits at a second cruise speed and takes them when under 0.9 of the best full-speed option | an end between a stop and a full orbit without stopping |
| Flutter (COUNTER-5) | `mov.flutter=1` | our speed cap is drawn each tick in a band under the cruise speed, by a hash the surf's predictions also use | a gun keyed on our speed and acceleration reads noise; MOVE-45 did this blind to the planner |
| Visit view (VISIT-1, section 7) | `mov.visit=0.5` | half the danger from our own crossings | their gun shoots where we have been |

Every draw is a keyed hash (RES-6), so replays stay exact. Tests: `CounterMovesTest`, `ConfigDuelTest`.

First read, cloud, Shadow, Grande, Tomcat and Mirage, 35 rounds, pinned constant, one battle at a time,
seeds 5300001 to 5300002 (the four last rows one seed), this branch with no line as `c` and a renamed copy
of it as `aa`. Enemy hit rate on us per bullet, in points; the copy itself reads 0.32 under `c`.

| Arm | Line | n battles | v `c` (se) | v `aa` (se) | under both / over both | share v `c` |
|---|---|---|---|---|---|---|
| Visit view | `mov.visit=0.5` | 8 | -0.55 (0.20) | -0.24 (0.20) | 6 / 2 | -2.8 |
| Shuffle | `mov.mix=0.3` | 8 | -0.29 (0.11) | +0.03 (0.15) | 3 / 1 | -1.4 |
| Gearbox | `mov.gear=4` | 8 | -0.25 (0.23) | +0.06 (0.21) | 3 / 2 | -0.3 |
| Gearbox with the visit view | `mov.gear=4,mov.visit=0.5` | 8 | -0.20 (0.11) | +0.12 (0.08) | 2 / 1 | -0.1 |
| Flutter | `mov.flutter=1` | 8 | +0.20 (0.13) | +0.52 (0.16) | 1 / 5 | -5.8 |
| Shuffle with the visit view | `mov.mix=0.3,mov.visit=0.5` | 8 | +0.27 (0.18) | +0.59 (0.16) | 1 / 7 | -6.0 |
| Sidestep | `mov.goto=1` | 4 | +0.52 (0.09) | +0.78 (0.16) | 0 / 4 | -8.2 |
| Sidestep with the visit view | `mov.goto=1,mov.visit=0.5` | 4 | +0.12 (0.24) | +0.39 (0.16) | 1 / 3 | -1.8 |
| Sidestep with Shuffle | `mov.goto=1,mov.mix=0.3` | 4 | +0.98 (0.38) | +1.25 (0.35) | 0 / 4 | -7.7 |
| Matador | `mov.goto=1,mov.near=0.5` | 4 | +3.45 (0.60) | +3.72 (0.60) | 0 / 4 | -22.9 |

What it says. No design is a lead on these four, the hardest guns we have. Matador is closed: staying near
is what `mov.cruise=0.6` did, and it collapses the same way. Sidestep is worse on all four, as the go-to
surf from wave one was on 22 Nov, and mixing its many ends makes it worse again. Flutter is worse against
the copy on all four: with the plan and the drive agreeing the cost is small, so the planning mismatch was
not the whole cost of MOVE-45. Shuffle and Gearbox read level; only on Shadow does Shuffle sit under both
controls (-0.77 and -0.47, two battles). The visit view again leans down on the hit rate and not on share.
Two battles a cell cannot separate 0.2 points from nothing: the single-battle spread is about 0.15 to 0.2
points, and the copy's 0.3 gap to `c` is as large as any level arm's.

One mechanism read, for the next design (truth logs, enemy shots of 0.1 and over at 150 to 700 px). The
guess factor we end at tracks the one they fired at: correlation +0.12 to +0.15 within lateral-speed bands
on the removal build against Shadow, Grande and Tomcat, and +0.04 to +0.05 for the release on the same
robots (Mirage +0.07 against +0.06). The spread of our end points is the same (0.48 of a guess factor), and so
is our speed on their fire tick (5.3 against 5.4 px a tick; under 2 px a tick on 19% against 17% of shots),
so the release is not harder to read because it is slower or stiller when they fire. None of the five
designs moves that correlation (Shuffle +0.11, visit view +0.10, Flutter +0.10, Gearbox +0.13, Sidestep
+0.14 on one seed, against +0.10 and +0.12 for the controls). A design that does not lower it has not changed what their
gun can read, whatever else it changes; that number is the first thing to read on the next design, before
any battle count is spent on share.

The card `pc-counter-moves` (BENCH-653) puts six arms (Sidestep, Shuffle, Gearbox, Flutter, the visit view,
Gearbox with the visit view) on the 129 robots of `pc-removal-sweep`: stage 1 on 3 seeds is read as a
matrix (`tools/matrix.py read`, `plans/matrix/counter-moves.json`) and robot by robot by the sweep's fixed
selection rule; stage 2 reads each arm on the robots it won on 24 fresh seeds against master and its copy.
Sidestep and Flutter are in as long shots so the matrix opens or closes them on 129 robots, not four.
Nothing is credited before stage 2 holds.

## 9. The rebuild as one unit

Sections 5 to 8 stage the rebuild part by part with a gate on each part, and every part alone reads level.
The ported movement was not a set of parts: it was one design, and this section rebuilds that design in
our own code. Its ideas are read from BeepBoop 2.0 by Kev (licence RWPCL: reuse with credit and an open
source robot), as the README credits ideas read in OgiTeam. No code is copied. His fitted weights and
thresholds are used on the bench as a reference and never enter the repository; what ships is fitted on
our own logs.

### What was removed, and what stands in its place

The removal took out the package `hadur117.ref` in the robot shell: 50 files, 7,854 lines. It was a second
robot inside the robot: its own model of the game's state, its own waves and wave inputs, its danger
estimation with 22 models and their fitted numbers, its path search, its own nearest-neighbour tree and
trigonometry, with gun, shield and scan classes beside them, and a 686-line adapter of ours that ran its turn
beside Hadur's and handed it the body. It used none of the core's waves, views or surf. With it went 12 test
files, the core's hooks for it and 466 bench panel and card files: 542 files and 22,195 lines in all.

| Part of the removed unit | State here | How |
|---|---|---|
| A wave on every tick, the bullet's wave, a wave ahead of the gun cooling | wired in | the core's own wave manager; nothing new |
| The situation inputs its models read (18) | replicated in our own code | `CrowdInputs`: nine read from the wave and from what the core already works out (the orbit room, MOVE-109's in-field escape angle and wall stick, the enemy gun's heat), nine from a small record of our own last ticks that is new |
| The danger estimation: many members, each saying where a wave's bullet is, weighed by the bullets seen, switched on by the enemy's hit rate or by proving themselves, smoothed, cut by our bullets' shadows | replicated in our own code | `DangerCrowd`, `CrowdMember`, `CrowdBins`, `CrowdStore`, `CrowdBank`; it prices the core's one danger function, so the surf, the shadows, the hit and intercept hooks and the simple aims (`SimpleAims`) are the core's own |
| Its pattern-matching flattener (1 of the 22 members), its rules against rammers and mirror robots | not built | the core has its own answers to rammers and mirrors |
| The fitted numbers of its 22 models | not in the repository | bench only, read from its published source into our bank format; our own bank is set by hand and is to be fitted on our logs |
| The path search (a tree over three waves) and its factor for position | not built yet | step 3; today the crowd prices the three-option surf we have |

New because nothing in the core fitted: a nearest-neighbour memory with a city-block distance (the core's
tree measures squared straight-line distance only), the timers of our own last ticks, and the bank's text
format. Bypassed while the crowd is on: the shipped danger views, the aim members (MOVE-29) and the head-on
floor; the crowd fires the simple aims itself.

### The design, in three parts built for each other

1. A wave on every tick the enemy could fire, so the flatteners learn every crossing; the real bullet's
   wave; a wave ahead of time when the enemy's gun is about to cool. We have all three.
2. A crowd that gives one distribution over guess-factor bins for a wave: simple aims fired as rules,
   a bank of nearest-neighbour members with different views of our situation taught by every bullet seen,
   and flatteners taught by our crossings. A member's weight is how much of its say lay on the bullets
   seen, so the crowd finds during the battle which member this enemy's gun shoots like. In the original
   the bank's views were each fitted offline to one family of enemy gun; that bank is what its write-up
   calls learned offline.
3. A search over real paths (a small tree over three waves: keep the last plan, forward, back, halt, and
   paths to the cheapest reachable spot at a varied end speed), priced on the crowd's distribution over
   what each path crosses, times a factor for escape room.

### Steps

| Step | What | State |
|---|---|---|
| 1 | The danger crowd in our own code, switch `mov.engine=1`, pricing the surf we have. First bank set by hand, twelve inputs | built; read worse than the control on four learners (ledger C7) |
| 2 | Every fitted number as data: eighteen inputs (CROWD-6), a bank of text lines for the settings and the members (CROWD-7), a memory with either distance. The bench builds the robot with any bank (`build-ablation.sh bank`) and makes the reference bank from the opponent jar it already holds (`tools/crowd_bank.py`) | built; `DangerCrowdTest` (12), requirements CROWD-1 to CROWD-7 |
| 2a | The same engine with two banks, ours by hand and the reference read on the bench, beside a control and its copy | first read below; card `pc-crowd-bank` (BENCH-655) for the PC |
| 3 | The path search priced on the crowd. Start from `PathSearch` (SEARCH-1) on the branch `claude/rebuild-1v1-movement`, which searches chains of drives over the waves in the air and read level on the shipped views | to do |
| 4 | Our own bank: the control's truth logs replayed through the crowd, the members' inputs, weights and fall-off and the crowd's settings fitted on them, the fitted bank against a control and its copy | to do; needs the target question below settled first |
| 5 | The unit against the release jar on Grande, Shadow and Tomcat: the bar is the release's enemy hit rate there (7.0 to 7.9 against our 8.9 to 9.5), then a PC card against master and its copy | to do |

The unit is judged at step 5. A step's own read says whether the step runs, not whether the rebuild pays.

### First read of the two banks (30 Dec, cloud, 4 robots x 2 seeds, 32 battles)

| Arm | Enemy hit rate on us | Share v control | Share v copy |
|---|---|---|---|
| `c` control | 9.07% | | |
| `aa` its renamed copy | 9.24% | +1.03 | |
| `e` our bank, set by hand | 9.61% | -4.04 (se 2.02) | -5.07 |
| `r` the reference bank, bench only | 8.81% | +3.19 (se 1.42) | +2.16 (se 1.85) |

The reference bank is above the control and the copy on all four robots; ours is below. So the engine is
sound and the gain is in the bank. It is a lead and no more: eight battles an arm, and against the copy the
share is 1.2 standard errors up.

**Open question before step 4.** A replay of the control's eight logs through the crowd, scored on all
37,971 enemy bullets by the share of the distribution (taken when the shot is seen) on our body at the
bullet's real line, gives the two banks the same score (1.455 and 1.453 of a flat one). Either the gain is
in the bank's settings and not in its members' views (the field-reach scale of the guess factor, the price
scaled to what our shadows leave of a wave, flatteners on bullet waves only), or that score is the wrong
target. Card `pc-crowd-bank` crosses the two halves (one bank's settings with the other's members) to tell
which, and the C7 replay that re-fires recorded shots at a new path is the better judge of a picture than a
first-sight score.

### Card pc-crowd-bank (BENCH-655)

Six arms on the 129 robots of `panel-removal-sweep.txt`, 3 seeds: `c`, `aa`, `ke` (our bank), `kr` (the
reference bank), `ks` (the reference's settings with our members) and `km` (our settings with the
reference's members); then the control alone with truth logs on, 2 seeds, for step 4. The reference bank is
made on the PC from the opponent jar the bench already holds, into the card's work folder, and is not
committed. Pooled over 129 robots and 3 seeds an arm's lead is read to about 0.4 of a share point, so the
cloud's lead of 2 to 3 points shows or fails plainly. Allow about 3 hours; it needs this branch on master.

### Other work on the same ground

The branch `claude/rebuild-1v1-movement` (30 Dec, not merged) holds a path search on the shipped views
(level), a blended danger with a visit term (worse), a random pick among near-equal chains (level), a
recent-crossing price and faster, finer searches (no fewer hits). Sections 7 and 8 here repeat part of that
without having seen it. Ledger C7 has, from the same day, a replay that re-fires recorded shots at a new
path and now follows recorded play: on the release's own shots our play is hit about 1.6 per 100 shots more
than the release's path, and the gap opens in round 1. None of that work has a bank of members weighed by
the bullets seen; this section does not repeat its replay.
