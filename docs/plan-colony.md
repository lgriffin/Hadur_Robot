# The colony: a gun and a danger source that breed inside the battle

Status: step 1 built (COLONY-1 to COLONY-10), off by default. Written 2026-12-30. No APS is credited to it;
the first read is in section 7 and in the ledger (C6, C7). The card that judges it is `pc-colony` (BENCH-658).

## 1. What it is

One engine, `hadur117.core.colony`, used twice. It is a population of at most 128 small predicting agents
(cells) that is born, paid, bred and removed while the battle runs, so it ends up different for every
opponent. It knows nothing of guns or of the surf: a situation is a row of numbers in [0, 1], an outcome is a
guess factor.

| Use | Switch | The situation | Rehearsal (teaches, ranks) | Truth (teaches, pays) | What it gives |
|---|---|---|---|---|---|
| The pack (`gun/ColonyGun`) | `gun.colony` | 19 inputs of the enemy when our wave leaves | where it was when a virtual wave passed | where it was when a real bullet's wave passed | a firing angle and a share of the real shots |
| The watch (`move/ColonyWatch`) | `mov.colony` | 16 inputs of us when their wave leaves | where we were when their wave passed | the line of each of their bullets we see | a danger for the surf's price, at an earned share |

Every other lever in the gun and danger tables of the ledger changes a setting of learners whose inputs are
fixed by hand. The colony changes which inputs a belief is conditioned on, per opponent, in battle.

## 2. A cell

| Part | What it is |
|---|---|
| Receptor | a low and a high bound on up to four inputs; the cell is awake only in situations inside all of them |
| Belief | 61 bins of guess factor: where the target ends up, in this cell's situations only |
| Genes | the receptor, a memory half-life (16 outcomes to endless), a kernel half-width, a diet (rehearsals, truth, or both), and in the watch a trust (the share of the outcomes it holds its belief to speak for) |
| Wealth | what its bets have won; its weight in the colony's answer |
| Caste | newcomer (under 30 outcomes and under two rounds old: cannot be removed), voter, elder (one of the eight richest at a round's start: protected for three rounds) |

## 3. A wave's life

1. **Open.** The wave is made. Each cell whose receptor holds the situation wakes (the 64 richest at most),
   and its belief is copied.
2. **Answer.** The awake beliefs summed by wealth (`mixture`, `believe`), or the wealth-weighted geometric
   mean of the sixteen richest (`agreement`).
3. **Settle.** The outcome is known. Each copy is paid on the mass it had put on the outcome's range. On
   truth the awake cells' wealth is shared out again in proportion to wealth times pay (the sleeping-experts
   rule), with a hundredth handed back equally; sleeping cells are untouched. On a rehearsal no wealth moves:
   only the breeding record of the cells that learn from rehearsals. A truth known only to lie outside a
   range (the watch's misses, COLONY-10) pays each copy on the mass it had left outside the range.
4. **Learn.** Every cell that holds the situation and eats that kind of outcome adds it to its belief, and
   the episode joins the shared memory (the last 4,096).

A copy is paid on what it believed when the wave was made. Neighbouring waves end almost alike, so a cell
paid on its belief at the break would be paid for what it learned a tick earlier.

## 4. Breeding

- **Births.** One per twelve opened waves, up to 32 a round (64 in a round of stress). Two awake cells of one
  diet, each the best of three draws on its record (truth income plus rehearsal credit, less 0.02 a bound),
  are crossed bound by bound; then one change. The child still holds the situation it was born in.
- **Guided cuts.** Seven new bounds in ten are not drawn: the child reads the newest 1,024 episodes its
  receptor holds for the cut, at an eighth of an input's range, that most reduces the pooled variance of the
  outcomes, and takes the side it stands on.
- **Schooling and inheritance.** The child is taught from the shared memory before it bets and takes a quarter
  of its first parent's wealth.
- **Deaths.** At capacity a cell that is neither a newcomer nor an elder makes room: one that has stayed
  under 30 outcomes for two rounds, else the one with the worst record.
- **Round start.** Eight elders, four arrivals with random receptors drawn around remembered situations
  (twelve under stress). Stress is the colony's short score on truth standing 0.15 nats under its long one.
- **Draws.** All from the colony's own SplitMix sequence: the same battle breeds the same cells (RES-6).

Every number above is hand-set in `Colony.Settings`. None is fitted to any robot.

## 5. The pack

**Inputs.** The thirteen shared senses (`Senses`: flight time, speed and its parts across and along the line
of fire, acceleration, wall room ahead and behind, time since a speed change, distance moved in 8, 20 and 40
ticks, energy, energy lead), then time since a reversal, orbit changes in 40 ticks, virtuality, where the
target was on the last two real bullets' waves to break, and our shots since a hit.

**Proposal.** Once 20 real shots have paid: the firing angle, among angles half a bin apart, whose window of
the target's width holds the most of the agreement of the sixteen richest awake cells. Precise guess-factor
scale.

**Licence.** Virtual bullets are not used to decide whose shot it is: a robot that reacts to the bullet really
fired dodges the gun that fires and flatters the one that does not (section 7). Each real shot is the pack's
or stays with the gun pick by a draw, made once for the shot and held until it leaves. When the shot's wave
breaks, the heading the bullet left at is checked against the precise hit range, and the result joins the
record of the gun that fired it. The pack's chance of the next shot is the normal probability that its rate
leads the pick's by more than one standard error, between 0.02 and 0.95; the records fade with a half-life of
400 shots and are pulled towards the pooled rate by 30 shots' worth. With nothing known the pack gets about
one shot in six. `gun.colony=2` gives it every shot it has a proposal for.

## 6. The watch

**Inputs.** The thirteen shared senses of ourselves as their gun sees us, then where we crossed their last
bullet's wave, where their last bullet hit us, and their shots since one hit us.

**Two diets.** A mirror learns only from our crossings: what a gun that learns from our movement could know.
A tracker learns only from their bullets. The balance between dodging a known aim and hiding from a learner
is read off the bullets, with no threshold.

**Every bullet is truth (COLONY-10).** We see the line of a bullet that hits us or meets one of ours. Every
other bullet tells us one thing: it was not on the range we stood on when its wave passed. A first build paid
and taught on the lines alone, and that is wrong in a way that matters: a bullet that hits us is always where
we stood, so a cell that only knows our habits is paid by every hit whether or not their gun aims there, and
a tracker learns our own crossings as their aim. Now:

- *Pay.* On a line seen, each awake cell is paid the mass it had put on the line. On a miss, each is paid
  the mass it had left outside the range we stood on. So a hit pays the cells that had held that range
  dangerous and a miss the cells that had not. A mirror grows rich only where their bullets find us on our
  usual ground more often than elsewhere.
- *Learn.* A miss adds one outcome to each tracker, shared over its bins outside the range in proportion to
  its belief there. This is the step that fits a distribution to outcomes of which some are seen and the rest
  only ruled out of a range. A tracker's mass on a range so comes to the share of all bullets fired there, not
  the share of the hits. Against a gun that fires at random and a target that keeps to one spot, hits alone
  say the gun aims at the spot; with the misses the belief stays flat (the engine's and the watch's tests).
- *What a miss is worth.* A hit on a range a tenth of the escape range wide carries about 3.3 bits and a miss
  about 0.15; at 8% hits the misses carry about a third of what the bullets say in all, and all of what keeps
  the rest honest.
- *Trust.* Paid this way a plain mirror cannot live: it says their gun is on our usual ground as often as we
  are, and no gun is that good. So a cell carries one more gene, its trust: the share of their fire it holds
  its belief to speak for, the rest falling anywhere. A mirror starts at a quarter and a tracker at 1; in the
  watch a child's trust is halved or doubled now and then (never under a sixteenth), and the bullets pay the
  mirrors whose trust is right. The wealth-weighted trust of the mirrors is then the colony's own reading of
  how far their gun has learned us; the log line carries it. The pack's cells keep a trust of 1.

**Price.** As the visit view joins (VISIT-1): the views' score times 1 less the share, plus the share times the
colony's mass on the intersection's segments after the bullet shadows. Classic guess-factor scale. The mass
on a range is now the watch's chance that a bullet on this wave is on that range.

**Share (COLONY-9).** The ledger's test for a danger picture is whether its danger for the path we took tells
the bullets that hit from those that did not (C7: the shipped picture's does not). The watch is held to that
test in the battle. For every bullet that hit or missed, its chance for the range we stood on, as believed
when the wave was made, is set against the hit rate alone; both are first brought to the level of the hits
taken so far, so being right about how often we are hit earns nothing. A bullet one of ours met counts when
its wave passes us, as the hit or the miss its line would have been on the range we then stood on: its line
does not depend on where we went, so it is the cleanest test of the three. The evidence is the sum of those
log-likelihood ratios over
the root of the sum of their squares (bullets fade with a half-life of 800), and the share is `mov.colony`
times the normal probability that the evidence less one standard error is a real lead: about a sixth of the
ceiling with nothing known, half at one standard error, 84% at two. Nothing before twenty bullets.
`mov.colony-fixed=1` holds the ceiling. The gun's licence (section 5) and this share are one rule.

**What one battle can show.** Little, and the share is built to say so. If the watch split our crossings into
two halves hit at 10% and at 6%, a far larger effect than any movement lever has shown, it would lead the hit
rate alone by about 0.004 bits a bullet and reach two standard errors after about 2,800 bullets, more than a
battle. So the share will mostly sit between a sixth and a half of its ceiling. The round's log line carries
the bullets the watch called dangerous and safe with the hits among each, which pools across battles.

## 7. First read

Cloud, 30 Dec: five strong learners (Shadow 3.83c, Grande 1.8, Tomcat 3.68, NeuralPremier 0.51, PinkPanther
1.1) x 2 seeds x 35 rounds; the branch with no line, its renamed copy and every arm built from one tree. Ten
pairs an arm. The two copies differ by 3.6 share points and 0.23 hits per 100, so nothing here is credited.
The ledger rows of 30 Dec under C6 and C7 carry the numbers with their errors.

| Arm | Our hit rate, v master / v copy | Hits taken per 100 bullets, v master / v copy | Share, v master / v copy |
|---|---|---|---|
| Pack, earned (`gun.colony=1`) | +0.38 / +0.37 | +0.43 / +0.20 | +0.3 / +3.9 |
| Pack, forced (`gun.colony=2`) | -0.47 / -0.48 | +0.55 / +0.32 | -5.3 / -1.8 |
| Pack, earned, no breeding (bench only) | +0.49 / +0.48 | +0.29 / +0.06 | -1.5 / +2.0 |
| Watch, earned (`mov.colony=0.5`), two runs | +0.31 / +0.30 and +0.30 / +0.29 | -0.02 / -0.25 and +0.19 / -0.04 | +0.3 / +3.9 and -2.0 / +1.5 |
| Watch, held at a half, three runs | +0.62 / +0.61, -0.02 / -0.03 and -0.34 / -0.35 | +0.36 / +0.13, -0.04 / -0.27 and +0.06 / -0.17 | -2.3 / +1.3, -2.0 / +1.5 and +0.3 / +3.9 |
| Watch, held at 1 | +0.53 / +0.52 | +0.85 / +0.62 | -3.9 / -0.4 |
| The copy v master | +0.01 | +0.23 | -3.6 |

What it says:

- **The pack is not a better gun than ours on these five.** Forced, it is behind on four of them by 0.8 to 2.5
  hit points; its lead on PinkPanther is inside that robot's own swing (an arm that does not touch the gun
  read 4.6 points up there). With its licence it reads level, and the licence did its work: where the pack
  trailed it took 4 to 15% of the shots, and on Grande, where its real shots led in both battles (14.3 v 13.5,
  14.8 v 14.3), it took 27 and 33%.
- **Breeding's own part does not show** on ten pairs: the pack with breeding off reads the same.
- **The watch has not cut hits.** Earned, and held at a half of the price, it reads level with master and
  its copy in every run. Held at 1, as the whole of the views' score, it costs 0.6 to 0.9 hits per 100 (over
  the control in 8 of 10 battles). A first build, which paid and taught the cells on the lines we see alone,
  read level too.
- **Its danger does tell which bullets are on course, as the visit view's did.** In the last run (20
  battles), of the bullets that hit or missed us, those the watch called dangerous hit 10.5% of the time
  (1,043 of 9,964) and those it called safe 6.5% (832 of 12,765). A call is the watch's chance for the range
  we crossed at, as believed when the wave was made, over 1.25 times the hit rate's or under 0.8 of it. It is
  not range: 96% of the called bullets were fired from 350 px or more, and there alone the gap is the same
  (10.3% v 6.4%). By robot it is clear on Shadow, Grande and Tomcat (all 12 battles), weak on PinkPanther and
  absent on NeuralPremier (6.7% v 9.6%, on few calls). This is the battle form of what the ledger already has
  from the visit view's offline read (C7: density at the crossing flown v on-course, AUC 0.58 to 0.60), with
  the beliefs fixed at the wave's making and the misses counted. It is a confirmation, not a new cause.
- **And the conclusion is the visit view's too:** the density at our crossing tells which bullets are on
  course, and a price on it does not take us out of their way. A reading, not a result: the distribution is
  sharp where we have few places to go, and no choice of crossing changes that. The state we are in when
  their gun fires might (section 9, the first item).

## 8. Cost

No search anywhere. On the engine alone an opened wave costs about 26 microseconds (match 128 receptors, copy
the awake beliefs, settle, teach), and one wave in two is opened; a proposal adds about a thousand logarithms
and a birth one pass over the shared memory. Skipped turns by arm are in the ledger rows; the card stops an
arm over 80 a battle.

## 9. Not built

1. **Temperaments.** The surf's own habits as genes (second-wave weight, stand-off, how ties break), one
   temperament a wave, the mix following the replicator equation. One battle cannot judge them on real hits:
   about 1,750 enemy shots at about 8% split four ways gives each a hit rate known to plus or minus 1.3
   points. They need a dense judge: the watch's chance of a hit at the crossing each temperament made, summed
   over its waves. That is only as good as the watch's evidence (section 6), and the first read gives it some
   (section 7): bullets the watch called dangerous hit 10.5% of the time and those it called safe 6.5%. The read
   also says what the temperaments should be about: not where we cross a wave, which the watch's danger did
   not improve, but the state we are in when their gun fires (speed, wall room, how many crossings are still
   open to us).
2. **A licence by niche.** The draw gives the pack a share of all shots. Giving it the situations where it is
   strongest would bias the two records the licence compares; it needs a design that keeps the comparison fair.
3. **A germline.** The richest receptors per opponent kept between battles, as the first cells of the next.
4. **One danger population.** The danger crowd (CROWD-1 to CROWD-7) and the watch answer the same question
   with two populations. Where `mov.engine=1` prices the surf on the crowd, the watch still learns and is not
   read. If both earn a place they should become one: the crowd's members as the colony's first cells.

## 10. Where the ideas come from

Learning classifier systems (Holland 1975; Wilson's XCS, 1995) for receptors that compete and breed in their
niche; clonal selection (de Castro and Von Zuben 2002) for the vocabulary of receptors, schooling and elders;
the specialists or sleeping-experts update (Freund, Schapire, Singer and Warmuth 1997) for paying only the
cells that claim a situation; fixed share (Herbster and Warmuth 1998) for the tax; and the reading of Bayes'
rule as the replicator equation for why wealth is the right weight. No robot's code or numbers were used.

In Robocode the parts are known: a gun chosen by virtual bullets (virtual guns), a sum of fixed predictors
(crowd targeting, and the danger crowd on master), a real rating multiplied into a virtual one, and evolution
run before release (key weights tuned on recorded battles; whole small robots evolved over thousands of
battles, as in GP-Robocode). A search of the RoboWiki and of the published papers on 30 Dec found no robot
that breeds its predictors inside one battle. That is a search result, not proof. The RoboWiki's own
expectation is the opposite of this design's: weights tuned offline over thousands of battles should beat
anything fitted to one opponent in 35 rounds. The card tests that.

## 11. The herd: driving habits selected inside the battle (COLONY-11 to COLONY-13)

`mov.herd=1`, off by default. Twelve habits, each a setting of three things the three-option surf already
has: a second cruise speed, a per-wave preference field and a speed band. The shipped drive, all three off,
is always one of the twelve. A habit is in force from one enemy shot to the next and answers for the shot
that ends its turn, because the genes are about the state we are in when their gun fires. A shot's cost is
the real outcome mixed with the watch's chance for the range we crossed at, the watch counting for as much
as its evidence has earned; wealth falls with cost, turns are drawn by wealth, and each round the two
poorest tried habits give way to children of richer ones.

First read (ledger C7, 30 Dec): level. Hits taken per 100 bullets, v master / v copy: the herd alone +0.43
/ +0.20, with the watch +0.16 / -0.07, on ten pairs each. The richest habit differs in nearly every battle,
so within one battle the herd is picking noise: a habit answers for a few hundred shots and a few dozen
hits. These three genes are not where the hits are on these five robots. What is left to try is in the
ledger row: genes the surf does not have yet, and a herd kept across battles.
