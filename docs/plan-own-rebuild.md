# Own rebuild: the play the reference package gave us, in our own code

Status: stage 0 done; stage 1 (the visit view) built and screened: not a class lever, one robot earns a PC card; stage 2 is next. Written 2026-12-30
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
- The speed band on learners: it takes top speed the surf still plans with. The velocity jitter showed no
  lead in two battles and was not pursued.

## 3. The gap has one lead cause a robot

Removal master to release 3.27.3, truth logs, every bullet followed to its end (ledger C7, 30 Dec):

| Robot | Share gap | Enemy hit rate on us | Our hit rate | Our mean power | Rounds won of 35 | Lead cause |
|---|---|---|---|---|---|---|
| Grande 1.8 | +20.0 | 9.5 to 7.9 | 11.7 to 12.2 | 0.22 to 0.25 | 28.0 to 34.5 | dodge |
| Shadow 3.83c | +18.6 | 8.9 to 7.0 | 11.9 to 10.5 | 0.85 to 1.09 | 28.0 to 34.0 | dodge |
| Tomcat 3.68 | +8.8 | 8.9 to 7.6 | 10.4 to 10.5 | 0.47 to 0.59 | 33.5 to 35.0 | dodge |
| Mirage 0.9.5 | +8.7 | 10.0 to 9.3 | 12.5 to 13.6 | 0.50 to 0.74 | 32.5 to 34.5 | dodge and aim |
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

Stages 3, 4 and 5 do not share robots once stage 2 has named the classes.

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
(BENCH-651) reads it on 24 PC seeds against master and its A/A copy; no line is banked before it holds.

What the Grande read changes for every dodge screen: judge the line on the enemy's hit rate per battle, not
on share, and always beside a copy of master. On Grande the hit rate separated at 10 of 10 battles where
share at ten seeds still spans zero; the copies moved the estimate from -0.9 to about -0.6 to -0.8.
The next screen of `mov.visit` is that read on the other robots of the largest loss band, two seeds each.
