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

## Limits

- Human reaction time at 20 turns per second is about 4 to 6 turns, so the recording shows habits and
  positions, not tick-exact responses.
- The gun is the automatic linear-lead gun, not the gun of the opponent's strongest opponents; play at the
  power you want to study.
