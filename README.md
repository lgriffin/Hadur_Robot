# Hadur 2

**Hadur** (named, like the rest of the family, after a World of Warcraft character) is a [Robocode](https://robocode.sourceforge.io/) robot:
a 1v1 duelist that remembers each opponent across battles, with a melee brain for
free-for-alls, a five-robot team entry, and a core that has no idea it is inside Robocode.

**Hadur 3.27.3 is ranked 1st of 1,220 in the RoboRumble 1v1** (95.61 APS, PWIN 99.84), 2nd of 48 in the
TeamRumble (HadurTeam 3.27.3, 86.31, PWIN 100.00), and 3rd of 412 in the MeleeRumble (3.27.3, 71.45; 3.25 read 69.67), the highest-ranked robot flying the Irish flag. Around it is a [family of smaller robots](#family-of-robots), all six
of them have ranked 1st in their rumbles. All of it was designed, written, tested and tuned by AI
coding agents ([how it is built](#how-it-is-built)).

## In homage to Deep7

Hadur owes its start to [**wit.Deep7**](http://robocode-archive.strangeautomata.com/robots/wit.Deep7_2.0.jar),
the robot that won the **2004 Irish Robocode championship**. Deep7 was designed by
Bill Malone, Leigh Griffin and Patrick Ffrench as part of the Applied Computing course
at Waterford Institute of Technology (the `wit` in its name). Building it is how we
learned Java, and it was the original inspiration for everything on this page.

## Standing

Hadur is the reigning [RoboRumble king](https://robowiki.net/wiki/RoboRumble/Kings).

![The RoboWiki RoboRumble Kings page naming Hadur as the currently reigning king](docs/img/robowiki-kings.png)

![The last two rows of the Historic Kings table: BeepBoop 1.0 (2021-07-19 to 2026-12-22, 94.73 APS) and Hadur 3.27 (from 2026-12-22, 95.30 APS, reigning)](docs/img/robowiki-kings-row.png)

**3.27 was released on 2026-12-22** for the 1v1 rumble ([notes](docs/releases/v3.27.md)). Its live read at 21:05 UTC that day, with all 1,218 fightable pairings in and 2,832 battles, is **1st of 1,219 at 95.30 ± 0.14 with a PWIN of 100.00%** (survival 99.10%): 0.57 ahead of kc.mega.BeepBoop at 94.73 and 2.81 ahead of DrussGT 3.1.20 in 3rd at 92.49 ([live notes](docs/bench/live-3.27.md); pages saved in [data/rumble/pages/](data/rumble/pages/)).

**3.27.3 was released on 2026-12-29** for all three rumbles ([notes](docs/releases/v3.27.3.md)); it carries the 3.27.2 per-opponent 1v1 lines on 72 robots ([notes](docs/releases/v3.27.2.md)). Its live 1v1 read at 23:33 UTC that day, with all 1,219 pairings in and 2,079 battles, is **1st of 1,220 at 95.66 ± 0.18 with a PWIN of 99.92%** (survival 99.18%): 1.04 ahead of kc.mega.BeepBoop 2.0 at 94.62, 1.49 ahead of jk.mega.DrussGT 4.0.1 in 3rd at 94.17 and 1.97 ahead of fnh.mega.DumDum 1.9 in 4th at 93.69. The server flags these rankings as stable.

The 3.27 read below stands as it was on 2026-12-22.

The server still flagged the rankings as not stable that day, because stelo.NeuroVortex 1.2 (7th, 90.74) has fought only 1,059 of its pairings; that does not move Hadur's position.

![The RoboRumble 1v1 rankings on 2026-12-22 21:05 UTC: hadur117.Hadur 3.27 1st at 95.30 APS, PWIN 100.00](docs/img/live-3.27-rankings.png)

![Bot details of hadur117.Hadur 3.27 in the RoboRumble: APS 95.30, PWIN 100.00, 1,218 pairings, 2,832 battles](docs/img/live-3.27-botdetails.png)

| Rumble | Entry | Rank | APS | PWIN | Pairings | Battles |
|---|---|---|---|---|---|---|
| 1v1 (read 2026-12-30 20:18 UTC) | `hadur117.Hadur 3.27.3` | **1st of 1,220** | **95.61** ± 0.15 | **99.84%** | 1,219 | 2,724 |
| Team (read 2026-12-30 20:18 UTC) | `hadur117.HadurTeam 3.27.3` | 2nd of 48 | 86.31 ± 0.94 | 100.00% | 47 of 47 | 93 |
| Melee (read 2026-12-30 20:18 UTC) | `hadur117.Hadur 3.27.3` | 3rd of 412 | 71.45 ± 0.17 | 99.27% | 411 | 2,038 |

3.27.1 ([notes](docs/releases/v3.27.1.md), [live notes](docs/bench/live-3.27.1.md)) is the patch that carries melee and team forward. On 3.27.1 the team pairing against L337Team never returned a result and the TeamRumble page stayed at "not stable" with 46 of 47 pairings in; on 3.27.3 all 47 are in and the page reads stable, though with only 93 battles the team row is still wide (± 0.94). The 1v1 and melee pages read "not stable" at this time.

Each release's live notes are in [docs/bench/](docs/bench/) (`live-*.md`) and its saved pages in
[data/rumble/](data/rumble/).

### Rank history

| Release | Date | Live APS | Survival | Rank | What changed |
|---|---|---|---|---|---|
| 3.0 | 2026-09-28 | 81.57 | 82.6% | 64th | Hadur 2 duelist (S0-S6) and the rebuilt melee brain (M0-M6) |
| 3.1 | 2026-09-30 | 81.46 | 83.0% | 16th in its first hour, 65th at the end | R1-R3: client reliability, full power vs weak bots, a gun for surfers |
| 3.4 | 2026-10-01 | 85.90 | 93.9% | 20th (28th melee) | R5-R8: rumble-safe memory, duress mode, movement, memory that stays cheap |
| 3.5.1 | 2026-10-03 | 86.65 | 94.4% | 16th (18th melee) | R9, the ram approach: run from rammers (RAM-2), a planned path against mirror movers (MIR-1) |
| 3.7 | 2026-10-05 | 85.67 | | 21st (18th melee, 32nd team) | A0-A5, the architecture evolution, and the first team entry |
| 3.8 | 2026-10-06 | 84.58 | 91.8% | 29th (16th melee, 12th team) | D1-D5, the DrussGT route, and T1, teammates that no longer collide |
| 3.8.5 | 2026-10-06 | 84.79 | 92.0% | 24th | MATCH-1/2: the DrussGT aim and shield latch only in duels Hadur is not already winning |
| 3.9 | 2026-10-07 | 87.15 | 95.0% | 13th (19th melee, 12th team) | RAM-3, the rammer trial: escape a rammer only where its rounds show it pays |
| 3.10 | 2026-10-08 | 86.42 | 93.9% | 20th, 13th on its second pass (87.33) | The shield sweep: 83 more robots on the shield list (+0.51 APS live); the pass ran 1.25 APS under 3.9's on unchanged code ([live notes](docs/bench/live-3.10.md)) |
| 3.11 | 2026-10-10 | 87.56 | 95.1% | 13th (17th melee, 12th team) | Census-led: start-up duress (RES-9) retired, +0.25 APS live over 3.10 ([live notes](docs/bench/live-3.11.md)) |
| 3.12 | 2026-10-11 | 87.72 | 95.3% | 9th | SHIELD-7: the mirror aim fires against a shielder, so the gun no longer falls silent against mirror bots ([live notes](docs/bench/live-3.12.md)) |
| 3.13 | 2026-10-14 | 89.50 | 95.9% | 7th (17th melee, 9th team) | SHIELD-8..13: shield against 200 listed robots, holding fire and learning intercepted headings ([live notes](docs/bench/live-3.13.md)) |
| 3.15 | 2026-10-23 | 89.29 | | 8th (15th melee, 9th team) | SHIELD-14, MOVE-24, the melee gun (MGUN-7) and team shared gun learning (MGUN-8) ([live notes](docs/bench/live-3.15.md)) |
| 3.16 | 2026-10-24 | 89.25 | 95.3% | 8th (17th melee, 7th team) | Per-opponent mode table v1 and team stage 1 ([live notes](docs/bench/live-3.16.md)) |
| 3.17 | 2026-10-25 | 90.91 | 99.0% | 7th (16th melee, 4th team) | Mode table v2 (stop-and-go), shield parts 2 and 3, team step C ([live notes](docs/bench/live-3.17.md)) |
| 3.18 | 2026-10-27 | 87.73 | | 10th | TIME-9 (a third less garbage, bit for bit), melee MGUN-7, MEND-3 and MGUN-13; 98.6% of its first pass came from a single client |
| 3.18.1 | 2026-10-27 | 91.34 | 96.7% | 4th (13th melee, 5th team) | 3.18's code on a clean page ([notes](docs/releases/v3.18.1.md)) |
| 3.19 | 2026-10-28 | 91.58 | 96.9% | 4th (14th melee, 4th team) | Package `hadur117`; the rammer dodge (RAM-5), stop-and-go re-picks, team counters, melee power 3 to 300 px ([live notes](docs/bench/live-3.19.md)) |
| 3.20 | 2026-10-30 | 91.82 | 96.9% | 3rd (14th melee, 3rd team) | MOVE-29, the aim members: the surf also rates head-on, linear and circular aims; team PATH and DODGE with own fire ([live notes](docs/bench/live-3.20.md)) |
| 3.21 | 2026-11-01 | 92.40 | 97.2% | 3rd (7th melee, 2nd team) | Per-opponent rival picks, surf keys and shield lines; melee surfer and crossfire; team CONCORD ([notes](docs/releases/v3.21.md)) |
| 3.22 | 2026-11-12 | 92.60 | 97.7% | 4th (7th melee, 2nd team) | Start-up stall fix (MEM-15) and per-opponent shield, mirror, race-power and power-cap lines; team CLOSE hunt and last-enemy guard; melee MGUN-25 ([notes](docs/releases/v3.22.md)) |
| 3.23 | 2026-11-16 | 93.04 | 98.0% | 3rd (7th melee on 3.22, 2nd team) | The shadow fix (MOVE-43) and 48 per-opponent lines (+0.49 APS over 3.22 on the same opponents); team MOMENTUM drive ([live notes](docs/bench/live-3.23.md)) |
| 3.24 | 2026-11-22 | 93.44 | 98.0% | 2nd (7th melee on 3.22, 2nd team at 84.57) | MOVE-52 intercept views and per-opponent lines (+0.58 APS over 3.23 on the same opponents); team fitted enemy aims and close-range dodge rerank |
| 3.25 | 2026-11-27 | 93.93 | 98.3% | **2nd** (7th melee at 69.67, **2nd team** at 85.77 on 3.25.1) | Per-opponent lines from 16 PC rounds, bred gun copies and fewer skipped turns (+0.49 APS over 3.24 on the same opponents); team tight pack; melee final-duel energy race ([live notes](docs/bench/live-3.25.md)) |
| 3.26 | 2026-12-09 | 94.17 | 98.3% (read at 94.06) | 2nd (1v1 only; melee and team still on 3.25) | Per-opponent lines from further PC rounds and a rev-prior gun aim by time since our reversal ([live notes](docs/bench/live-3.26.md)) |
| 3.27 | 2026-12-22 | **95.30** (PWIN 100.00) | 99.10% | **1st** (1v1 only; melee and team still on 3.25) | Pair lines (reference mover and aim) on about ninety robots, race power and gun-pass lines, shield fire-idle and crossing lines ([live notes](docs/bench/live-3.27.md)) |
| 3.27.1 | 2026-12-24 | | | Melee **5th** at 70.92 (3.25: 7th at 69.67), **2nd team** at 85.63 (3.25.1: 85.77) | Crowd aim and damage-and-range target weight in melee, break-off on Polylunar's team members, about ninety further 1v1 lines and the DumDum 1.7 line ([live notes](docs/bench/live-3.27.1.md)) |
| 3.27.3 | 2026-12-29 | **95.66** (PWIN 99.92) | 99.18% | **1st** of 1,220 in 1v1; melee **3rd** of 412 at 71.45 and **2nd team** at 86.31 (read 2026-12-30 20:18 UTC) | The 3.27.2 per-opponent 1v1 lines on 72 robots, the oldest-scan radar in melee ([notes](docs/releases/v3.27.3.md)) |

3.0 and 3.1 slid 5 to 8 APS within hours on live clients; a one-JVM session bench traced it to a
round-end profile save that grew with every opponent on disk, fixed in 3.4
([L-27](data/learnings.md), [skipped-turns plan](docs/skipped-turns-plan.md)).

## Family of Robots

Hadur has siblings, one for each size class and format it can win. Each is a separate robot with
its own folder, build, requirements and README, and none shares code with Hadur.
Each live result is shown at the time it was read (UTC), because rankings move afterwards as other robots update and re-fight their pairings, which is outside our control. Each robot's README keeps its full dated history:

| Robot | Rumble | Size | Live result | |
|---|---|---|---|---|
| [**Hadur**](hadur-robot/) `hadur117.Hadur` | RoboRumble (1v1) | megabot | **1st of 1,220**, 95.66 ± 0.18 (3.27.3), PWIN 99.92, 1.04 ahead of kc.mega.BeepBoop 2.0 (read 2026-12-29 23:33 UTC) | [standing](#standing) |
| | MeleeRumble | | **7th of 416**, 69.67 ± 0.23 (3.25) (read 2026-11-27 18:51 UTC) | |
| [**HadurTeam**](hadur-robot/) `hadur117.HadurTeam` | TeamRumble | five Hadurs | **2nd of 48**, 85.77 ± 0.42 (3.25.1), 2.12 behind cz.libors.OgiTeam (read 2026-11-27 17:31 UTC) | [standing](#standing) |
| [**TwinSaor**](twinsaor/) `hadur117.twin.TwinSaor` | Twin Duel (2v2) | 1,995 B of 1,999 | **1st of 28**, 70.28 ± 0.50 (0.2), 0.91 ahead of ags.lunartwins.LunarTwins (read 2026-10-28 17:40 UTC) | [README](twinsaor/README.md) |
| [**Saor**](saor/) `hadur117.micro.Saor` | MicroMelee | 723 B of 749 | **1st of 158**, 69.51 ± 0.27 (0.3), 0.24 ahead of kc.micro.Figment; 3rd of 206 in MiniMelee (read 2026-11-02 16:00 UTC) | [README](saor/README.md) |
| [**Deise**](deise/) `hadur117.mini.Deise` | MiniMelee | 1,499 B of 1,499 | **1st of 206**, 71.18 ± 0.22 (0.5), 0.04 ahead of kc.mini.Mirage; 12th of 418 in MeleeRumble (read 2026-11-02 16:00 UTC) | [README](deise/README.md) |
| [**Sanaro**](sanaro/) `hadur117.nano.Sanaro` | NanoMelee | 246 B of 249 | **1st of 90**, 66.40 ± 0.39 (0.5), PWIN 100% (read 2026-11-27 18:51 UTC| [README](sanaro/README.md) |
| [**JayLexi**](jaylexi/) `hadur117.mini.JayLexi` | MiniRumble (1v1) | 1,486 B of 1,499 | **1st of 670**, 89.26 ± 0.11 (1.3), 0.32 ahead of sheldor.mini.FoilistMC (read 2026-11-23 07:00 UTC) | [README](jaylexi/README.md) |
| [**Eveimear**](eveimear/) `hadur117.micro.Eveimear` | MicroRumble (1v1) | 749 B of 749 | **1st of 515**, 86.20 ± 0.17 (0.6), 0.64 ahead of jk.micro.Cotillion (read 2026-11-21 14:03 UTC) | [README](eveimear/README.md) |
| [**Sanara**](sanara/) `hadur117.nano.Sanara` | NanoRumble (1v1) | 248 B of 249 | **1st of 300**, 81.23 ± 0.11 (0.2), 0.52 ahead of jk.sheldor.nano.Yatagan; PWIN 96.66% (read 2026-12-22 21:10 UTC) | [README](sanara/README.md) |

- **TwinSaor** is two copies of one Saor-derived robot sharing radar and targets, with a range and
  mode table per opposing team ([docs/twinsaor.md](docs/twinsaor.md)).
- **Saor** is a Markov-gun micro melee bot that learns from every scan ([docs/saor.md](docs/saor.md)).
- **Deise** is a least-risk mini melee bot with seen-shot waves that shoots the robot it hits best
  for its distance; 0.5 took MiniMelee 1st from kc.mini.Mirage on release and now sits 0.07 behind it ([docs/deise.md](docs/deise.md)).
- **Sanaro** is a nano melee bot: anti-gravity, a branch-free radar, a gun that fires only on its lead
  and holds its target by name until a robot dies, with bullet power falling with distance ([docs/sanaro.md](docs/sanaro.md)).
- **JayLexi** (a wave surfer with a GuessFactor gun) and **Eveimear** (Cotillion's stop-and-go movement and multiple-choice pattern matcher, with a per-robot mode table)
  are 1v1 size bots from the kitlab design ([docs/kitlab.md](docs/kitlab.md)).
- **Sanara** is a nano duellist: an orbit that reverses on enemy shots with a chance set per opponent,
  and a symbolic pattern matcher replayed as an angle, written as bytecode to fit ([docs/sanara.md](docs/sanara.md)).
- **Sepia** ([sepia/](sepia/), `hadur117.Sepia`, not yet entered in any rumble) is an experimental 1v1 robot
  on Hadur's kernel. It fixes a landing for every enemy shot and fires 0.1 "ink" bullets to shoot that shot
  down before it reaches the landing ([docs/sepia.md](docs/sepia.md), design in
  [docs/sepia-design.md](docs/sepia-design.md)). Hadur's own play does not change.

## What it does

One on one (the duel):

- **Sees the enemy's shots as they really are.** An energy ledger takes our hits, their
  refunds, wall and collision damage out of each energy drop, so only real shots become
  waves (WAVE-1, WAVE-2). Against Shadow 3.83c, 99.8% of the shots a scan can see become
  waves.
- **Surfs those waves and aims with KNN guns.** Guess-factor danger views, and a main and
  an anti-surfer gun chosen by virtual-gun ratings, as in Hadur 1.20.
- **Makes itself harder to hit.** Its own bullets in flight shadow the enemy's waves: the
  angles where an enemy bullet would be shot down are scored as safe (MOVE-1). When a
  known opponent hits it more than its profile says, the movement changes flavour (MOVE-2).
  An enemy bullet that ours shoots down shows that bullet's exact firing angle, and the danger
  views learn it as they learn a hit (MOVE-52, on since PR #934).
- **Remembers every opponent.** A profile per opponent (hit rates, gun and movement tiers,
  gun and surf samples) is folded in at each round's end and saved within Robocode's data
  quota, crash-safe (MEM-1..5, RES-3).
- **Recognises and adapts.** From the profile it picks its opening gun, surf prior and
  flattener, and replays stored samples at reduced weight; live evidence overrules the
  profile when they disagree (ADAPT-1..3, RES-4).
- **Presses when ahead.** A distance controller comes in while Hadur clearly out-hits the
  enemy, fires full power at guns that cannot hit it, and closes in to finish or ram a
  beaten enemy (DIST-1, POW-1, POW-2, END-1, END-2).
- **Beats bullet shielding.** An enemy that shoots our bullets down is recognised, and our
  aim is jittered so its shield shots miss (SHIELD-1, SHIELD-2).
- **Stays within its time.** A tick budget sheds work, a level at a time, after a slow tick
  or a skipped turn (TIME-1, TIME-2); after three skipped turns in a round it drops to a
  cheap duress mode rather than stall (RES-9).
- **Stays cheap on a rumble client.** Profiles stay small (stats only for most opponents),
  the data directory is listed once per battle, and the oldest profiles are forgotten at the
  quota, so a save stays cheap with hundreds of opponents on disk (MEM-8..13).

Every policy input carries a margin of error, and each policy keeps its conservative
setting until the evidence is certain enough (DIAL-1).

In melee (two or more opponents, no sentry on the field): a gate that falls back to the
duel on a sentry or a fault (GATE-1..5); a radar that keeps spinning with four or more
alive (MRADAR-1, MRADAR-2); minimum-risk movement with virtual bullets from every recorded
shot, clear of other robots' fights (MMOVE-1..5); a learning field gun that aims at every
opponent at once, with an energy table and exact kill shots (MGUN-1..5); and a melee
profile per opponent. When one opponent is left, its 1v1 profile and its shots in flight
go to the duel (MMEM-1, MMEM-2).

Ideas credited: several team modes are our own code on ideas read in OgiTeam
(cz.libors): the dodge re-rank through shot profiles (TMODE-27), the team brain (TMODE-33),
and momentum (TMODE-49, on since PR #826), which drives each escape spot from the
member's real heading and speed as OgiTeam's wave check does. No OgiTeam code is copied.
The 1v1 danger crowd (CROWD-1 to CROWD-7, on for the robots listed with `mov.engine=1` or `mov.engine=2`) is our own code on the design of
the danger estimation in BeepBoop 2.0 by Kev (kc.mega, RWPCL), with credit: the design, the choice
of its situation inputs and their scales follow that robot. The code is written by us. On the same
robots `mov.bank=1` (CROWD-26) runs the crowd on the
settings and member weights Kevin Clark fitted for BeepBoop 2.0, used with credit; no BeepBoop code is copied. The path mover
(CROWD-17, on for the robots listed with `mov.engine=2`) is our own code and prices its paths on the same crowd. The 1v1 path tree (TREE-1 to TREE-5), our own code on ideas from the same robot's movement, was
off and unused and has been removed.

The span gun (GUN-63, on for the robots listed with `gun.span=1` or `gun.span=3`) is our own code on a design read in BeepBoop 2.0 by Kevin Clark
(kc.mega), which publishes its source: a gun that remembers the whole span of angles that would have hit
and aims at their deepest overlap. With `gun.span=1` its settings are his fitted numbers, used with credit; with `gun.span=3` they are fitted on our own battles. No BeepBoop code is copied.

### How much is borrowed, measured

Share of our code that traces to others, and of each other robot compared with it, on current master. Shares are of
tokens in the core (1v1, melee and team) and the robot, 302,646 in all.

| Source | Share of our code | How it is counted |
|---|---|---|
| Diamond 1.8.22 (Voidious, zlib): matching code elsewhere | 0.20% | matching logic in 20 files; the raw match is 0.88% (0.23% of the code without plumbing) |
| [`KdTree` by Rednaxela](https://robowiki.net/wiki/User:Rednaxela/kD-Tree) (public library, zlib) | 1.26% | the whole altered file |
| BeepBoop 2.0 (Kevin Clark), its fitted settings, credited above | 0.1% | its two data tables (0.3% counted in lines) |
| Every other robot compared (highest figure) | at most 0.06% | runs of 30 or more identical tokens, raw |
| **Our own work** | **about 98%** | what is left |

**The rule for what counts.** Plumbing is not specific to any robot, so the Diamond figure leaves it out: field
declarations, method and constructor headers, constructor bodies, and method bodies in which every statement only stores
or forwards names and literals (setters, getters, field copies, a call that passes its arguments on). Anything with
arithmetic, a comparison, a branch or a loop counts. The rule only removes tokens, so it can only lower a figure; the
"every other robot" figure is the raw one, an upper bound. The raw figure, 0.88% in 33 files, is what a plain token-run tool reports.

Of the 599 robots whose own jars publish their source, 551 share no run of 30 tokens with us; the highest after
Diamond is 0.06%, and all but one share 0.014% or less. The largest of those runs are loops over a list of waves, clamps
and projections, the same few lines any two robots for this game end up with; it is common practice, not intent.

**Method.** We compared our source with published source by token fingerprinting, run on our own machines (nothing
uploaded). Comments, imports and whitespace are ignored; identifiers, numbers and strings are kept, so a match is the same
statements written the same way. A match counts only inside a run of 30 or more identical tokens, about four to six
statements; the Robocode API and data tables are left out, the tables being counted on their own. As a check that the
measure finds copying, two versions of one robot score 84% and 55% on it, and a robot against its author's earlier
robot scores 4% to 5%. With identifiers blanked, runs of 60 or more match 0.04% of our code against BeepBoop 2.0, a
clamp and the line-and-circle formula, common idiom. At runs of 15 tokens, 0.16% matches BeepBoop 2.0, in two-line
geometry expressions and field lists.

**BeepBoop 2.0 (Kevin Clark).** What we use of it is data: the fitted danger settings of `mov.bank=1` (23 lines)
and the fitted aim numbers of `gun.span=1` (89 lines), 0.3% of our code lines, used with credit and each with a switch
that turns it off. Counted in robots, as each resolves on master (its own config lines, else the group line it sits in),
`mov.bank=1` runs against 306 robots and `gun.span=1` against 1 of them, 306 robots in all. In battles, that data is
worth 0.24 APS (95% range 0.18 to 0.29): on 2027-01-01 we played master against itself with every borrowed table swapped
for our own, on all the robots that used one that day (282; 1,128 battles), and counted the difference over the full
field of 1,219 (APS check 9, PR #3504).

**Diamond.** 0.20% of our code is matching logic in runs of 15 identical tokens or more, 0.23% counted out of our code
without its plumbing (0.88% raw, before the plumbing is left out; at runs of 30, 0.09% and 0.39%). All are a floor, since
design carried over in our own words is not measured, and the design here is Diamond's: the wave, state and escape-angle
classes were rebuilt on its architecture on 2026-05-15, and most of them have since been rewritten in our own statements
with play unchanged, checked by replaying recorded battles. `Wave.projectLocation` (an iterative search for where a
target will be) and `effectiveHeading` are still Diamond's, under its notice. What else still matches is mostly code
with one natural form: Robocode's own physics and geometry (bullet flight, wall distances, how far a robot can turn or
accelerate), the arithmetic that places a wave against a robot's box, and bookkeeping for robot state. It is not a
decision rule or a gun or movement strategy. It sits in 20 classes, the largest share in `Wave`, `DiaUtils`,
`GunController` (three loops over the list of aim views), `MovementPredictor`, `RobotState` and `BattleField`; the
other fourteen hold a few matching tokens each. `Wave`, `RobotState`, `BattleField` and `MovementPredictor` keep
Diamond's zlib notice and say they are altered; the other classes that follow it carry a one-line credit naming Diamond
and Voidious. What they do: tracking enemy waves and which firing angle would have hit (`Wave`, `WaveManager`);
predicting a robot's movement and its escape angle (`MovementPredictor`); robot state, field walls and geometry
(`RobotState`, `RobotStateLog`, `BattleField`, `DiaUtils`); and the nearest-neighbour views and feature spaces that the
guns and the surf read through (`KnnView` and the `*Formula` classes). Their names and signatures, and the choice of
features, scales and settings in the formulas and guns, follow Diamond's. `KdTree`, which the measure leaves out of the
matching count, is Rednaxela's public library (see below), altered; its own zlib notice is in the file. The danger
crowd, the path mover, the span gun and the per-opponent lines are not in this list.

**KdTree.** A nearest-neighbour lookup: given the situation now, it finds the most similar recorded ones quickly. It is a
public library, not robot logic, published by Rednaxela on [RoboWiki](https://robowiki.net/wiki/User:Rednaxela/kD-Tree)
and used by many robots. Ours is an altered version of Rednaxela's published library, with the author's notice kept.

**Our own work.** Ideas we took from other robots and wrote ourselves count as ours, and each is credited where it is
described above. If you use any of our code, please credit us as the [LICENSE](LICENSE) asks (RWPCL 1.1: credit the
author and publish your source under the same licence); the parts that came from others stay under their own licences.

Guns and movements we own, as of this section (robot counts are from the per-robot tables on master, with
the credit shown). "All" means every opponent; "named" means only the robots listed.

| Gun | What it does | Whose | Used against |
|---|---|---|---|
| Main gun | aims from the nearest recorded situations (nearest-neighbour vote) | ours, on Diamond's wave and state classes (credited) | all |
| Anti-surfer gun | same idea, fast-forgetting memory, for robots that dodge by surfing | ours, on Diamond's wave and state classes (credited) | all, fires when it rates best |
| Hybrid gun | long-memory aim in the anti-surfer space | ours, on Diamond's wave and state classes (credited) | all, fires when its gate opens |
| Sampled gun | aim for light bullets | ours | all, for light bullets |
| Span gun | aims across the whole span of escape angles | our code on BeepBoop 2.0's design, credited above; its fitted numbers on 1 robot, our own on the rest | named (307 robots; BeepBoop's numbers on 1, ours on 306) |
| Gun copy | learns the enemy's own gun and aims where it would dodge | ours | named (20 robots) |
| Shadow aim | picks among nearby angles so our bullets cover each other | ours | all |

| Movement | What it does | Whose | Used against |
|---|---|---|---|
| Wave surf | dodges incoming bullet waves, three options per wave | ours, on Diamond's wave and state classes (credited) | all that are not on the path mover |
| Path mover and danger crowd | searches paths priced on a crowd of danger estimates | our code on BeepBoop 2.0's design, credited above; its fitted table on all 306 | named (306 robots: 296 on the path mover, 10 on the crowd with the surf) |
| Wall glide | slides along a wall between shots and fires on a wall touch, each slide priced by the path mover | ours | named (58 robots) |
| Near drive | handles a charger inside 120 px | ours | named (13 robots) |
| Ram escape | keeps a rammer at arm's length | ours | named (56 robots) |
| Contact break and slide | leaves contact when touching | ours | all, only in contact |
| Mirror drive | breaks a robot that copies our moves | ours | all but 3 robots |
| Stop and go | stops against guns that learn our position | ours | named (33 robots) |
| Shot dodge planner | steps out of a simple aimed shot | ours | named (20 robots) |
| Ghost drive | wall-bump drive | ours | named (1 robot) |
| Bullet shield | sits still and shoots enemy bullets down | ours | named (329 robots) |
| Crossing shield | shoots the enemy's bullet down by crossing its path, from the bullet's learned aim | ours | named (55 robots) |

That is 7 guns and 12 movements, 19 in all. 13 are ours alone, 4 are ours on Diamond's wave and state classes, which they
use (the main, anti-surfer and hybrid guns and the wave surf), 2 are our code on BeepBoop 2.0's design, credited above (span gun, path mover),
and none is a port any more: the TripHammer gun has been removed. A learned recall gun and a path-tree mover that were off and unused have been removed.

Limits. The percentages are shares of tokens, not lines or files. Of the 1,213 robots in the 1v1 rumble, the source of 599 was
compared, because their own jars publish it; the 563 whose jars carry no source are covered only by the compiled-code
read. Compiled code (instruction runs of 60, against our core) was compared for 822, 391 of them also by source.
Together that is 1,030 robots; 181 are too small to hold such a run or were not available, and are not covered, and 2
are no longer on the archive. Of the 822 compiled, 789 share nothing and the highest, Diamond, is 0.9%; the next
matches are enum boilerplate that every Java compiler writes and a public KdTree. A rewrite that restates another
robot's logic in new statements would not show up in either read. A token-run measure finds copied and renamed
code; it does not find code written afresh from a reading of another robot's.

On a team the dodge also knows eight readable enemy guns (TMODE-50, on since PR #865): each
team's aim was read from its own jar and fitted on bench bullet logs (`hadur-bench/tools/team_aimfit.py`),
and the fitted aim joins that team's shot profiles.

While an enemy wave will land within 35 ticks, the team dodge drives 40 candidate spots through the waves
instead of 12 (TMODE-52, on since PR #919): most of our hits taken against the gap teams came from shots landing
inside 30 ticks.


## Architecture

The full description is [docs/architecture.md](docs/architecture.md). Four pictures carry
most of it.

### Hexagonal: a core that does not know it is in Robocode

The strategy lives in `hadur-core`, which sees only plain values. A thin adapter turns
engine events into a `BotInput` and the core's `BotOrders` back into setter calls. ArchUnit
enforces the boundary on every build (CORE-1): no `robocode.*`, no randomness, threads, I/O
or clock in the core. That is what lets the same core be replayed, fuzzed, fault-injected
and benched without an engine.

```mermaid
graph LR
    subgraph Robocode
        E[Engine]
    end
    subgraph "hadur-robot (adapter)"
        A["hadur117.Hadur (TeamRobot)"]
        FS["FileProfileStore"]
    end
    subgraph "hadur-core (plain Java 11)"
        G["Guard (RES-1)"]
        C["HadurCore: the conductor"]
        R["role: charter and resolver"]
        TL["TeamLink: reports, fire lane"]
        subgraph "Duel strand"
            DU["duel: DuelController"]
            DS["gun, move, policy, adapt, shield"]
        end
        subgraph "Melee strand"
            ML["melee: MeleeController"]
        end
        subgraph Kernel
            W["world: the World, roster"]
            LK["link: report codec"]
            L["ledger, physics, knn, model"]
            MEM["memory: profiles, library"]
            PS(["port: ProfileStore"])
            T(["port: Telemetry"])
        end
    end
    D[("data directory")]
    E -- "events, getters, messages" --> A
    A -- BotInput --> G --> C
    C --> R
    C --> TL --> LK
    C --> W
    C --> DU --> DS
    C --> ML --> W
    DS --> L & MEM
    MEM --> PS
    C -- BotOrders --> G -- BotOrders --> A
    A -- "setters, messages, execute()" --> E
    PS -. implemented by .-> FS --> D
    C -. "line records" .-> T
```

### One tick

The adapter queues each event in the engine's priority order, builds a `BotInput`, and
calls the guard. On a team, the conductor first takes teammates out of the input and merges
their reports. It feeds the World, then the role resolver picks the role that drives this
tick: Melee or Duel, never both, and only ever stepping down within a round (a sentry
scanned this tick vetoes melee). That role handles the events and returns orders. On a
team, a shot is held while a teammate stands in the fire lane. If the core throws, the guard returns safe orders
(keep orbiting, radar on the enemy, hold fire; off a team, from the third faulting tick in
a round it fires power 1.0 at the enemy's last bearing when the gun is cool, RES-7; on a
team it always holds fire, WEAVE-5), so the robot never stalls.

```mermaid
flowchart TD
    EV["Engine events<br/>onScannedRobot, onHitByBullet, ..."] --> Q["Adapter queues BotEvents"]
    Q --> IN["BotInput: own state + events"]
    IN --> GU{"Guard.tick"}
    GU -- "core throws" --> SAFE["Safe orders: orbit, radar on enemy,<br/>hold fire; off a team, power 1.0 from<br/>the 3rd fault (RES-7); on a team, hold (WEAVE-5)"]
    GU --> TEAM["On a team: teammates filtered out,<br/>their reports merged (WORLD-2, WORLD-4)"]
    TEAM --> WLD["The World fed first (WORLD-1);<br/>sentry scans veto melee (GATE-3)"]
    WLD --> GATE{"Role resolver<br/>(ROLE-3, the latch)"}
    GATE -- "2+ enemies, no sentry" --> MEL["Melee: sweep radar,<br/>minimum-risk movement, field gun"]
    GATE -- "duel, or fail closed" --> DUR{"3+ skipped turns<br/>this round? (RES-9)"}
    DUR -- yes --> CHEAP["Duress: events counted only;<br/>cheap orbit, head-on power 1.0"]
    DUR -- no --> EVH["Handle events in engine order"]
    EVH --> LED["Energy ledger: real shots become waves<br/>(WAVE-1..3)"]
    EVH --> FOLD["Profile folder records shots and hits"]
    LED --> LVL["Tick budget picks<br/>computation level 0-3 (TIME-1, TIME-2)"]
    LVL --> GN["Gun: KNN main / anti-surfer,<br/>power policy (POW, END, RAM)"]
    LVL --> MO["Movement: surf waves with bullet shadows,<br/>distance policy, flavours (MOVE, DIST)"]
    MEL & CHEAP & GN & MO --> LANE["On a team: hold fire while a teammate<br/>is in the fire lane (WEAVE-4)"]
    LANE & SAFE --> OUT["BotOrders"]
    OUT --> EX["Adapter applies setters, execute()"]
```

### Opponent memory and adaptation

Each opponent has a profile on disk under a lineage key (`abc.Shadow 3.84` files as
`abc.Shadow`). The first scan loads it, the opening book turns it into choices, and live
evidence takes over wherever it disagrees with the profile by more than either margin of
error (DIAL-1, RES-4).

```mermaid
sequenceDiagram
    participant R as Round
    participant Lib as ProfileLibrary
    participant Book as OpeningBook
    participant Gun as Gun and movement
    participant Trust as SeedTrust
    participant Store as FileProfileStore
    R->>Lib: first scan names the opponent (MEM-1)
    Lib->>Store: read profile by lineage key, CRC-checked (MEM-4)
    Lib->>Book: profile
    Book->>Gun: gun tier, movement tier, distance, surf prior (ADAPT-1, ADAPT-2)
    Lib->>Gun: replay stored samples at weight 0.5 (ADAPT-3)
    loop every wave
        Gun->>Trust: live hit rates vs the profile's
        Trust-->>Gun: decay seeds a twentieth per wave on disagreement (RES-4)
    end
    R->>Lib: round ends: fold shots, hits, tiers into the profile (MEM-2)
    opt first round Hadur survives this battle
        Lib->>Store: one stats-only checkpoint (TIME-4, MEM-10)
    end
    R->>Lib: battle ends
    Lib->>Store: final save with seeds, crash-safe (MEM-3, RES-3)
    Note over Store: listed once per battle, an index answers size questions,<br/>oldest profiles forgotten at the quota (MEM-11..13)
```

### The bench and the loop around it

Nothing merges on a hunch. `hadur-bench` runs real Robocode battles headless; each stage has
a gate the bench must show before merge, and the live rumble pages come back into the repo
as data, so the next plan starts from evidence.

```mermaid
flowchart LR
    P["Plan<br/>staged, with gates"] --> REQ["EARS requirements<br/>docs/requirements/"]
    REQ --> IMP["Implement<br/>one PR per stage"]
    IMP --> TST["Tests: ArchUnit, jqwik, unit,<br/>replay, Cucumber per EARS group,<br/>traceability"]
    TST --> BEN["Bench gate<br/>cold, warm, A/B, client conditions,<br/>300-battle session"]
    BEN --> REV["Bot code review"]
    REV --> REL["Release workflow<br/>jar + notes"]
    REL --> LIVE["RoboRumble"]
    LIVE --> PAGE["Saved BotDetails page"]
    PAGE --> DATA["data/ archive,<br/>LiveDetails report,<br/>learnings ledger"]
    DATA --> P
```

## How it is built

Hadur 2 is as much an experiment in how AI agents build software as it is a robot. Hadur 1.x (up to
1.20) was evolved release by release, by feel. Hadur 2 was rebuilt from 2026-09-26 to 2026-10-01 by
AI coding agents: 50 merged pull requests, about 24,000 lines of production Java and 12,000 of
tests, from a 64th-place 3.0 to a 20th-place 3.4 (and, by 2026-10-11, a 9th-place 3.12). The
goals, the judgement of what "good" means and the live rumble entries stayed with the project's
owner; the design, code, tests and tuning were done by agents. What follows is what made that work,
and where it did not.

### Planners and implementers

Work is split by kind, not just by size. A planning model reads the evidence and writes each plan:
the Hadur 2 plan (S0-S7), the melee extension (M0-M6), and the rumble climb
([R4-R6](docs/rumble-climb-r4-r6-plan.md), [top 30](docs/rumble-climb-top30-plan.md),
[memory at scale](docs/rumble-memory-scale-plan.md)). Implementing agents then build each plan
stage by stage, one PR per stage. The planner also reviews: [the skipped-turns plan](docs/skipped-turns-plan.md)
checks an implementer's diagnosis against the raw battle logs and the engine source, confirms the
cause, and corrects four points before the code was written.

### Requirements as the contract between agents

Every behaviour is an [EARS](docs/requirements/README.md) requirement (Ubiquitous, Event, State,
Unwanted, Optional), more than a hundred of them, each with a stable ID that never changes meaning. A
requirement is the unit an agent is asked to deliver, and the build holds it to it: a traceability
test fails `mvn verify` if any ID has no test, every Cucumber scenario is tagged with the IDs it
proves, and the Javadoc cites the IDs next to the code that meets them. A planner can name `MEM-12`
and an implementer days later, with no memory of the plan, knows exactly what done means.

### Guardrails that do not depend on the agent remembering them

Agents start cold. Rules that live only in a prompt get lost, so the important ones are enforced by
the build:

- **ArchUnit** keeps the hexagon intact: no Robocode in the core, no randomness, threads,
  reflection, I/O or clock, and a fixed direction of dependencies between packages.
- **"1v1 is sacred."** `DuelIdentityTest` pins a hash of every duel source file, so melee work
  that touches the duel fails the build unless the PR re-pins it deliberately and says why.
- **Replay fixtures** of recorded battles fail on any unintended change of play; determinism
  (CORE-2) makes them exact.
- **Doclint** fails the build on a broken Javadoc link or a wrong `@param`.

### The bench as ground truth

Agents are fluent and confident; a bench is neither. Each stage has a numeric gate (score share
against Shadow, rounds won against the samples, APS in a reference field) with 95% intervals over
seeds, and a stage merges only when the bench shows it. The bench grew with the questions: cold and
warm modes, a stratum-weighted estimate over the live rankings (BENCH-1), paired-seed A/B
(BENCH-2), client conditions (BENCH-4), a reader for live pages (BENCH-5) and a 300-battle one-JVM
session with a control robot (BENCH-6, BENCH-7). Ideas that bench badly are dropped on the
evidence: TIME-6 was built, measured as harmful, and removed
([r8-memory-scale](docs/bench/r8-memory-scale.md)).

### Memory that outlives each agent

An agent's context ends; the project does not. What one agent learns reaches the next through:

- **The repository itself**: plans, bench reports, release notes and the
  [strategy evolution](docs/strategy-evolution.md).
- **[`data/`](data/)**: every saved rumble page byte for byte, parsed tables, flat bench history,
  and [a learnings ledger](data/learnings.md) of findings, each with its evidence and status.
- **Shared project notes**: decisions, conventions and hand-offs every agent reads at start.

### Review

Stage PRs go through an automated code review, and each finding is treated as a bug report. On
PR #61 the review caught a power margin so tight the rule could never fire live while its tests
passed, a kill-power cap that could cost a low-energy gun its shot, and a rammer detector reading
our own movement as theirs ([strategy evolution, R2](docs/strategy-evolution.md)).

### What was hard

- **The bench and the rumble disagreed for three days.** 3.0 and 3.1 lost 5 to 8 APS within
  hours on live clients, and no bench reproduced it. It took a new kind of bench (one engine,
  300 battles, a control robot) to find the cause: the round-end save grew with the number of
  opponents on disk. Agents can only test what they can simulate; widening the simulation was
  the fix.
- **Agents cannot reach everything.** Their sandbox cannot reach the rumble's wiki or play on a
  real rumble client, so live pages are saved by hand and brought into `data/`, and releases run
  from a GitHub workflow the agents can dispatch.
- **Speed against evidence.** When live passes were too slow for three releases, R5, R7 and
  R6 shipped together as 3.3 and their long gates moved to one end-of-plan pass, a trade made
  explicitly in the [3.3 notes](docs/releases/v3.3.md).


## Build and test

Java 17 or later, Maven 3.9. Hadur is compiled for Java 11 (REL-1) and the size-class siblings for
Java 8, so every RoboRumble client can load them.

```sh
mvn verify                  # all modules: tests, traceability, robot jars
```

The jars land in each module's `target/`: `hadur-robot/target/hadur117.Hadur_<version>.jar` with
`hadur117.HadurTeam_<version>.jar` beside it, and one jar per sibling. Drop a jar into a Robocode
`robots/` directory to play it. Releases run from GitHub Actions (`release.yml` for Hadur, and one
workflow per released sibling, such as `release-saor.yml`): each builds, checks the jar matches the version
(and the size limit for the small bots) and publishes a GitHub release with
`docs/releases/<tag>.md` as its notes. The latest release's assets are the jars the rumbles
download.

The tests are layered: ArchUnit rules, jqwik properties, unit tests, replay of recorded
battles, Cucumber scenarios per EARS group, and a traceability test that fails the build
if any requirement has no test. [docs/testing.md](docs/testing.md) describes each layer,
how to run them, and how to re-record the replay fixtures.

### The bench

```sh
mvn package -DskipTests
cd hadur-bench
mvn exec:java -Dexec.args="--mode cold --rounds 35 --seeds 5"
```

`--mode warm` keeps Hadur's profiles across battles; `--set melee-samples.txt --melee true
--field 1000x1000` plays a 10-robot melee. Details in [hadur-bench/README.md](hadur-bench/README.md).
Third-party opponents such as `abc.Shadow_3.83c.jar` go in `hadur-bench/opponents/` (not committed).

### Documentation

Every class in the core and the adapter carries Javadoc that explains how it works, why, and
which EARS requirements it implements; `mvn verify` runs doclint over all of it. `site/build.sh`
builds the docs site (Javadoc, a requirement map from every EARS ID to the classes and tests that
cite it, and the design docs), and the `pages` workflow publishes it to
https://lgriffin.github.io/Hadur_Robot/ on every push to master. The main design documents are
[docs/architecture.md](docs/architecture.md), [docs/requirements/](docs/requirements/README.md) and
[docs/strategy-evolution.md](docs/strategy-evolution.md). Follow-ups are tracked as
[GitHub issues](https://github.com/lgriffin/Hadur_Robot/issues).

### The course

[course/](course/course.md) is a [Tutors](https://tutors.dev) course, *Building Hadur*, with its lab
code in [course-labs/](course-labs/README.md). The course root is `course/`, not the repository
root, so point Tutors at that folder: open `course/` in Tutors Studio, run `tutors validate` on
`course/`, or connect the repository in Netlify with base directory `course` (`course/netlify.toml`
builds it with the Tutors generator and publishes `json/`). The `course` workflow checks `course/`
against the Tutors course rules and builds it on every change to `course/`.

## Telemetry

Hadur prints line records to its console, which the bench collects. Fields are only ever
appended, so older readers keep working.

- `V,1`: format version, once per battle.
- `B,round,tick,battle,name,key,profileFound,tiers,gunSeed,surfSeed,computationLevel`: the
  opponent, on first scan, and what its profile said (MEM-1, ADAPT-1..3).
- `P,round,tick,policy,value,margin,setting`: a policy decision, with the estimate and
  margin behind it (DIAL-1). The policies are `opening-gun`, `surf-prior`, `gun-seed`,
  `surf-seed`, `distance`, `power`, `endgame`, `move-flavour` and `budget`.
- `EW,round,tick,waveId,fireTick,rawDrop,correctedDrop,power,distance`: each enemy wave the
  energy ledger infers. `rawDrop` is what 1.20 would have used.
- `R,round,tick,result,...`: once per round, 33 fields: the energies, both hit rates with
  their margins, and every counter the core keeps (RES-5). The field list is in
  [RoundStats](hadur-core/src/main/java/hadur117/core/model/RoundStats.java).
- `MEM,round,tick,what,note`: a profile that failed to load, fold or save (MEM-3, MEM-4).
- `FAULT,round,tick,exception`: the first time in a round the guard has to cover for the core.

## History

Hadur 1.x (up to 1.20) was a dual-mode duel and melee robot, evolved release by release by
feel. Hadur 2 started as a pure duelist rebuilt around a measured bench; release 2.1 ported
the 1.x melee work into the core's `melee`
package for the MeleeRumble. The 1.x feature files are kept in
[docs/legacy-features](docs/legacy-features).

## License

Hadur is released under the [RoboWiki Public Code License (RWPCL) 1.1](LICENSE). You are welcome
to use the code in part or in full, provided that you credit the original author and publish the
full source of your own system under the same licence. Code that came from other robots keeps its
original credit and its original licence terms; see [LICENSE](LICENSE). The files that still carry parts of
Diamond 1.8.22 (Voidious) and the `KdTree` (Rednaxela) keep those authors' zlib notices in their headers.
