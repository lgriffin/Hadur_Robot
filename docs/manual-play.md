# Manual play: drive a robot by hand, record it, learn a movement

## Why

Hadur's movement settings are found by running many battles and keeping what scores. A person can see
something a search does not: where to stand when a particular gun is about to fire. Manual play lets a
person drive the same body against a real opponent, records what happened, and turns the recording into
numbers a movement setting can be matched to and tested.

## How input works

Robocode delivers key events to the robot while the battle window has focus, through
`onKeyPressed` and `onKeyReleased` on the robot itself. No change to the engine is needed. The launcher
runs the real Robocode 1.12.0 engine in-process with its window (`robocode.ui` from Maven Central), so
the physics, gun heat and bullet rules are the live ones.

`hadur117.Manual` keeps the held keys in a field and acts on them once a turn:

- **Car mode** (default): W/S accelerate forward or back, A/D turn. The engine's own limits apply, so the
  turn rate falls as speed rises.
- **Screen mode** (M): the keys give a direction on the screen. The robot turns the shorter way and drives
  forward or backward to follow it. It is easier to steer, and the motion is still the engine's.
- Gun and radar are automatic: the radar locks on and the gun aims at the linear-lead point. Space fires at
  the chosen power. This keeps the recording about movement only.
- Speed: `--tps` sets the starting turns per second (default 20, the engine's own is 30); the window has
  a slider to change it while playing.

## What gets recorded

`ManualPlay` attaches the bench's `LogHarvester`, so a recording is the same format as a bench battle:

- `truth.log.gz`: `T,round,turn,` our x, y, heading, velocity, energy, the enemy's five values, then every
  bullet in the air (`E` or `H`, x, y, heading, power), and an `F` line when an enemy bullet first
  appears. Every offline tool under `hadur-bench/tools` reads this.
- `hadur.log`: round, turn and each `K,time,keys,power,mode` line, printed when the keys, power or mode
  change. `W S A D F` letters, `-` for none.
- `home/`: the throw-away Robocode home the battle ran in.

## From recording to movement strategy

1. **Profile** a recording and, if wanted, set it beside Hadur on the same opponent:

   ```sh
   python3 hadur-bench/tools/manual_profile.py manual-recordings/<run> --vs <bench work dir> --opponent <name>
   ```

   It gives shots faced, hit rate, how shots passed us (mean absolute guess factor, share that passed
   within 0.2 of head-on), distance and its 10th to 90th percentile, speed, advance, wall distance, ticks
   since our last reversal when a shot was fired, the share of shots with a reversal or a stop in
   flight, and the median gap between your direction changes.
2. **Read the difference.** Where the human is hit less than Hadur, the rows say which habit differs.
3. **Encode it.** Match each difference to a setting that already exists in
   [plan-config-lines.md](plan-config-lines.md): distance band (`mov.dist-min`, `mov.dist-max`, `mov.dist`),
   `mov.stop-go`, `mov.orbit-lead` and the reversal settings; test the line with the config tuner against
   master and an A/A like any other line.
4. **Behaviour no setting reaches** (say, a reversal a fixed number of ticks after a shot is detected) is
   built as a per-opponent movement switch, off by default, and tested the same way.

One recording is a hypothesis, not a result: play the same opponent several times, and require the
bench to confirm before anything is merged.

## A scripted pilot

`--pilot true` has `ManualPlay` press the keys itself, through `java.awt.Robot` on the real window, so
`Manual` sees the same key events a person sends. The pilot fires only with `--fire true`, which holds space so the robot fires its automatic gun whenever it is cool. Each turn it rolls the body
forward under nine moves (eight directions and standing still) with the engine's acceleration and turn
rules and presses the one whose path stays furthest from the enemy bullets in the air, off the walls and
inside 250 to 650 px of the enemy. It reads the bullets from the engine's snapshots, so it sees them
exactly, and acts two turns after it decides. It is a way to run movement trials without a person, not a
copy of a person's play.

A pilot that does not fire changes the opponent: a shooter that misses spends its energy and can disable
itself, so rounds end by the opponent running dry. Compare hits per real shot, not rounds won, or let the pilot fire back.

`hadur-bench/tools/manual_paths.py RECORDING OUT.png` plots our path and the enemy's per round, with the
hits marked.

## What the pilot showed about a shuffle dodge

A low-motion "stand, then sidestep once a shot is in flight" movement looked good from the pilot: against
BeepBoop it was hit on 1.5% of real shots (power 0.5 and up) against 9.6% for Hadur, and against DrussGT,
with the pilot firing back at power 1, on 0.2% of 2,320 real shots, with no rise over 35 rounds.

The pilot reads each bullet's true heading from the engine. A robot sees only the enemy's energy drop, so it
knows the line to where it stood, not the line the learned gun chose. The same pilot limited to that
head-on line (`--blind true`) was hit on 41.9% of 1,971 real shots against BeepBoop. A per-opponent shuffle
built in Hadur on the head-on line was hit on 48% (BeepBoop) and 40% to 43% (DrussGT) of real shots, against
8% for Hadur's surf, and its score share fell from 44% to 1% and 55% to 0 to 7%. Holding fire until the enemy
fell below 40 energy did no better. The shuffle was removed; what the pilot's numbers measure is the value of
knowing where the bullets are going, not the value of standing still.

Two follow-ups on the same two opponents, each a per-opponent line tried against master and its A/A copy and
not kept:

- Hold fire until the enemy is under 40 energy, surfing as usual: score share 25% against BeepBoop (master
  44%) and 12% against DrussGT (master 49%). The enemy does not run dry: each hit on us returns three times
  the bullet's power, so we are at 40 to 50 energy when it reaches 40, and the damage we did not deal is lost.
- Bait and switch (N enemy shots met with the sidestep, then M surfed, repeating; 2/20, 3/12, 5/5): the
  surfed shots were hit at master's rate (7.8% to 9.9% against 7.5% to 9.3%), so the bait does not mislead
  the gun, and the baited shots were hit on 11% to 30%. Score share fell with the share of bait: against
  DrussGT 48%, 37%, 15% (master 49%); against BeepBoop 30%, 5%, 2% (master 44%).

The sidestep alone was also tried on four opponents whose guns the census reads as head-on and whose bullets
still reach the surf (4 seeds of 35 rounds, against master and its A/A copy), and not kept:

| Opponent | Score share, master / A/A | Score share, sidestep | Hit on us, master / sidestep |
|---|---|---|---|
| supersample.SuperCorners 1.0 | 96.0% / 95.4% | 86.6% | 5.0% / 11.9% |
| kawigi.spare.SpareParts 0.7.6nosnd | 96.0% / 95.8% | 68.9% | 4.0% / 19.6% |
| agd.Mooserwirt2 2.7 | 98.7% / 98.7% | 84.4% | 1.3% / 13.1% |
| Fenix.FenixTrack 1.0 | 98.0% / 98.1% | 92.9% | 1.3% / 6.7% |

Six to eight in ten of these guns' shots are head-on by the census; the rest lead the target, and a robot
that barely moves is what a leading shot hits.

## Limits

- Human reaction time at 20 turns per second is about 4 to 6 turns, so the recording shows habits and
  positions, not tick-exact responses.
- The gun is the automatic linear-lead gun, not the gun of the opponent's strongest opponents; play at the
  power you want to study.
