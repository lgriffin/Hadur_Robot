# Fitting a bank for the span gun from our own battles (GUN-64)

The span gun (GUN-63) reads every number it uses from a bank of text lines (`SpanBank`). These tools fit a bank
from the enemy movement recorded in our own bench truth logs.

1. `SpanDump.java` rebuilds, from one `truth.log.gz`, the gun wave of every tick (the readings of `SpanInputs` and
   the span of guess factors that hit) with the robot's own `Wave` and `WaveManager` classes. Compile it against
   `hadur-core/target/classes` (it sits in package `hadur117.core.gun`) and run it once a battle:
   `java -cp hadur-core/target/classes:OUT hadur117.core.gun.SpanDump truth.log.gz DUMP/<robot>.<n>.bin`.
   A wave's power is the power of our next real shot of the round (of the last one when none follows). It also writes
   `<robot>.<n>.bin.q`: what each shot's aim read, a tick before the bullet left. Before 31 Dec shots under 0.5 took the
   power of an earlier shot and aims were read on the shot's own tick; replay scores from then are not comparable.
   The tools stop on a dump without its `.q` file: make it again.
2. `spanfit.py` is the replay scorer: for every real shot of a battle it recalls from the waves that had passed by
   then, exactly as `SpanSpace.recall` and `SpanShape` do, and counts the shot a hit when the aim falls in the
   shot's own span. The enemy does not react to the new aim in a replay, so replay hit rates run well above
   battle hit rates and only rank tables.
3. `train.py --dump DUMP --tag NAME` fits one space by gradient on a soft form of the same aim (the depth of the
   recalled spans on a grid of guess factors, a soft pick of the deepest), 26 robots to fit on and 12 whole robots
   held out (`--split` seeds the split), and keeps the table with the best held-out replay score. `--init own` takes the
   readings' gains, shifts and bends from a table of the shipped bank; the recall's settings stay those of the command
   line, so give the bank's too (`--falloff -1 --per 5 --most 200` for `own`).
4. `read_battles.py WORK_DIR` reads a bench run of arms `own`, `plain`, `copy` and `bb`: our hit rate and score
   share by robot and the paired differences, with a 95% interval over robots.

5. `start_fit.py` fits a starting memory (GUN-67) from the dumps of one opponent and writes `SpanStarts.java`; `--hold`
   scores it on battles kept out of the fit.

Needs Python 3 with numpy and torch (CPU).

`net_replay.py` and `train_ctx.py` are two closed tries on the same dumps (a net that learns during the battle; readings of
our own firing, which need `SpanDump`'s third argument, an `.aim` file beside each dump). Neither beat the first space in
replay; see the findings ledger, C6.
