# hadur-bench

Headless Robocode battles for measuring Hadur (stage S0 of the Hadur 2 plan), and the
recorder that captures the core's replay fixtures (S1).

The bench runs the full Robocode 1.13.0 engine from Maven Central (BENCH-79, BENCH-267), the release
the live rumble clients run (1.12.0 clients are still accepted; the server refused 1.11.1 and older from 2026-11-01 and 1.11.2 by mid
November; the default was 1.11.2 until 2026-11-20 and 1.12.0 until 2026-12-20), with `kotlin-stdlib` beside it as the live client
has it, so the Kotlin robots load. Robots the engine rejects leave a set first: `broken-1.12.0.txt` on
1.12.0 and later (1.13.0 included), `broken-1.11.2.txt` on a 1.11.x engine. `-Drobocode.version=...`
(the scripts' `--engine`) swaps it, and every report names the engine it ran, flagging any
release the rumble does not take. Until 2026-10-08 the default was 1.9.5.6, so earlier
reports without an `--engine` ran on that (issue #151). The security manager is on.

Each battle runs in its own JVM with `-DRANDOMSEED=<battle number>`. That does **not** make a
battle repeatable: the same jar, opponent and seed varies by 3-5 points of score share between
sessions (`docs/bench/charter.md`, principle 1), so a seed is a label for pairing, not a
replay. The RoboRumble client sets `RANDOMSEED=none` for every battle; `--unseeded true`
(BENCH-76) does the same here.

## Running

```sh
mvn package -DskipTests                    # build the robot jar (repo root)
cd hadur-bench
mvn exec:java -Dexec.args="--mode cold --rounds 35 --seeds 5"
```

| Option | Default | Meaning |
|---|---|---|
| `--mode cold\|warm` | cold | cold wipes Hadur's data directory before every battle; warm keeps it across consecutive battles and reports the learning curve |
| `--rounds N` | 35 | rounds per battle |
| `--seeds N` | 5 | battles per opponent (cold) |
| `--battles N` | 5 | consecutive battles per opponent (warm) |
| `--field WxH` | 800x600 | battlefield size (BENCH-57: `WxH` with both at least 1, else refused; melee and the TeamRumble use 1000x1000 and 1200x1200 via this) |
| `--repeat K` | | (BENCH-53) fight each (jar, opponent, seed) K times, K at least 2, cold duel only; writes `repeat.tsv` and prints the score-share SD, per opponent and pooled, which is what the host alone does to one battle |
| `--cold-warm true` | | (BENCH-54) fight each seed cold (data wiped), then warm on the shelf that battle left, per build; writes `cold-warm.tsv` pairing the two with the shelf the warm battle started on; cold duel only |
| `--retries N` | 1 | (BENCH-55) run a battle that failed again, up to N more times; battles still failed are listed at the end of the run and under "Failed battles" in the report. 0 turns it off |
| `--unseeded true` | | (BENCH-76) pass no `-DRANDOMSEED` to any battle, as the RoboRumble client runs them; the seed number stays a label for pairing and rows, and `conditions.json` records `unseeded` |
| `--dry-run true` | | (BENCH-56) say what would run (mode, set, battle count, field, flags, constant) and exit 0 without installing a robot or starting a battle |
| `@FILE` | | (BENCH-59) as the only argument, read the arguments from FILE, one per line (blank lines and `#` lines skipped), so a value with a space needs no quoting; the PowerShell scripts use it |
| `--robot-jar FILE` | follows `robot.release` in hadur-robot/pom.xml (3.8 today) | the robot jar |
| `--robot-classes DIR` | | jar a compiled class tree instead, e.g. an older Hadur |
| `--robot NAME` | follows `robot.release` in hadur-robot/pom.xml (3.8 today) | the robot's name as Robocode lists it |
| `--parallel N` | 1 | run N battles at once, each in its own Robocode home (`home-1..home-N` under the work dir): in the duel modes (cold, warm, paired with `--baseline`), with `--melee` (the seeds of the field) and with `--team` (the seeds of the opponents); warm parallelises across opponents, keeping one opponent's consecutive battles on one worker. Below 1 is rejected; with `--keep-data` it must be 1 |
| `--cpu-constant NANOS` | | pin `robocode.cpu.constant` in every home (duel, melee and team); without it, a parallel run calibrates once in the main home with an idle one-round sample battle and copies that constant to every worker, so workers do not each calibrate under load. The report's host line names the constant in use |
| `--parallel auto` | | (BENCH-105) the width the queue runner worked out for this machine and kind (`HADUR_BENCH_WORKERS_DUEL`/`_TEAM`/`_MELEE`), else a quarter of the logical processors; `--cpu-constant auto` likewise takes `HADUR_BENCH_CPU_CONSTANT` or lets the engine calibrate |
| `--shard K/N` | | (BENCH-107) fight every N-th opponent of the set from the K-th, so two machines split one duel or team set; refused with `--melee` |
| `--child-cpus N` | 2 when `--parallel` > 1, else off | (all modes) tell each battle JVM to size its JIT and GC thread pools for N processors (`-XX:ActiveProcessorCount=N`), so twenty children do not each start a 48-core machine's worth of threads; 0 leaves the JVM to itself |
| `--child-heap SIZE` | | (all modes) cap each battle JVM's heap (`-Xmx`), e.g. `512M`, the rumble client's |
| `--job-order shuffled` | | (BENCH-128) with `--arms`, fight the (opponent, seed) jobs in an order seeded from the seed base, so a run cut short is a fair sample of the panel; `bench-top20.sh --shuffle-jobs` passes it. Needed by a queue step's `futility` stop rule |
| `--truth-log false` | on | (BENCH-97) duel battles write no `truth.log.gz` (the per-tick ground truth only the offline `data/tools` scripts read): about 10% faster on strong pairings and 5 to 6 MB less disk a battle; the report's counts, wave fidelity included, are unchanged. `bench-top20.sh --no-truth-log` passes it |
| `--per-opponent DIR` | | besides the main report, write one report per opponent to `DIR/<slug>.md` (slug: the opponent name with non `[A-Za-z0-9.]` runs replaced by `_`), with a per-seed battle table (and the baseline and paired difference when `--baseline` ran) followed by that opponent's full diagnostics. With `--team`: one report per opposing team in the same style, with the team records (T) by member; with `--melee`: one per opponent in `DIR/<label>/`, one field's battles each (pooling fields stays `data/tools/melee_pairwise.py`'s job) |
| `--record DIR` | | capture replay fixtures instead (see below) |
| `--fixture NAME` | | with `--record`, the fixture's file name instead of the opponent's (A0) |
| `--keep-data true` | | with `--melee`, fight on the data directory as it is instead of wiping it before each battle (A0's hand-off fixture on a store) |
| `--baseline JAR` | | (BENCH-2) also fight every opponent, field or team with this second jar at the same seeds and add a paired table; needs `--baseline-robot NAME`. Duel, `--melee` and `--team` all take it |
| `--set FILE` | reference-set.txt | the opponent list, e.g. `roborumble-top10.txt` |
| `--melee true` | | put Hadur and every opponent in the set in one battle, `--seeds` times, and report finishing places |
| `--sentry-border N` | | with `--melee`, the set's `sentry` entries fight as Robocode sentries guarding a border N px deep |
| `--team true` | | (A5) fight each team in the set with our team jar (`--robot-jar`, default `hadur2.HadurTeam_<ver>.jar`; `--robot` `hadur2.HadurTeam <ver>`; `--member` `hadur2.Hadur`), `--seeds` battles each at TeamRumble settings (1200x1200, 10 rounds) |
| `--client FILE` | | (BENCH-4) run the set through each rumble-client condition the file lists (`label \| key=value ...` per line: `data`, `cpu`, `load`, `engine`, `java`), one bench pass per condition, and report survival share and skipped turns per opponent per condition |
| `--suite FILE` | | run every bench the file lists (`label \| options` per line) and write one report |
| `--only TEXT` | | run only opponents whose name contains TEXT |
| `--out DIR` | work/&lt;mode&gt;-&lt;time&gt; | working directory (Robocode home, logs) |
| `--report FILE` | | also write the report there, e.g. `../docs/bench/…` |

The command exits non-zero if any battle fails.

## Running locally (Windows or Linux)

Prerequisites: JDK 21 and Maven 3.9+ on the PATH (`java -version`, `mvn -version`).

```sh
mvn package -DskipTests        # repo root: builds hadur-robot/target/hadur2.Hadur_3.8.jar
cd hadur-bench
./fetch-opponents.sh           # Linux/macOS; downloads the jars the set files name
```

```powershell
mvn package -DskipTests
cd hadur-bench
.\fetch-opponents.ps1          # Windows PowerShell 5.1+ or pwsh
```

The jars are not committed. The script reads every set file here (suite files name no jars
and are skipped), downloads each missing jar into `opponents/` from
`https://robocode-archive.strangeautomata.com/robots/`, prints downloaded/present/failed
counts and exits non-zero if any download failed. Fetch one set with `--set top19.txt`
(`-Set top19.txt`), or use another target directory with `--dir DIR` (`-Dir DIR`).

A smoke bench (one set, few seeds). In PowerShell the whole `-Dexec.args` argument must be
quoted:

```powershell
mvn -q compile exec:java "-Dexec.args=--set top19.txt --rounds 10 --seeds 1"
```

```sh
mvn -q compile exec:java -Dexec.args="--set top19.txt --rounds 10 --seeds 1"
```

`--robot-jar` and `--robot` need not be passed: both follow `robot.release` in
hadur-robot/pom.xml (3.8 today), so they stay right across a version bump. Remote-driven
runs are described in issue #102. An agent running the bench on a local workstation starts from
`docs/bench/pc-session.md`, its onboarding card (house rules, watching, stops, results PRs).

### Parallel runs

`--parallel N` runs N battles at once, each in its own Robocode home under the work directory.
It applies to the duel modes (cold, warm, paired with `--baseline`), to `--melee` (the seeds of
a field run concurrently) and to `--team` (the seeds of the opponents run concurrently). Issue #102 guessed one battle per 2 logical cores. The local ladder
(`docs/bench/local/2026-10-06_parallel-ladder.md`) measured otherwise: with `--child-cpus 2`, the
default for any parallel run, 6 to 24 wide all stayed workable on a 48-thread host, and the
top-20 scripts default to a quarter of the logical cores. Without `--child-cpus` the same width
starves the battles and shows up as skipped turns, which spoil a result the same way a loaded
cloud container does. Read the report's skipped-turns line before trusting a run.
On the 24-core PC the 2026-10-23 worker ladder (`docs/bench/throughput.md`) settled on 12
workers for duel and team runs: team 16 and duel 20 or more raised skipped turns past the bar.

`--parallel auto` (BENCH-105) takes the width the queue runner worked out for this machine
(`hostprofile.py`: one worker per two physical cores, 12 on the PC; a smaller machine holds a core
back and fits its memory), and `--cpu-constant auto` its CPU constant. `python3 hostprofile.py`
(or `.\queue.ps1 host`) shows both. `--shard K/N` fights every N-th opponent of the set from the
K-th, for splitting a census between two machines. A melee suite (`--suite` of `--melee` fields) runs
`parallel / min(parallel, seeds)` fields side by side, so a 12-wide census of 4-seed fields keeps
12 battles in flight rather than 4 (BENCH-108); `--suite-parallel N` overrides it. See `docs/bench/second-machine.md`, which also
covers the laptop's host check (`plans/host-check.queue`, `tools/host_check.py`, BENCH-106).

A parallel run calibrates `robocode.cpu.constant` once, in the main home, with an idle
one-round sample battle, then copies that constant to every worker so workers do not each
calibrate under load. Pass `--cpu-constant NANOS` to pin a known value instead (for example
one read from an existing `robocode.properties`, so every run on the same machine compares
like for like).

The report header records the host (CPU model, logical cores, OS), the CPU constant and the
parallel count used, and a "Skipped turns: ..." summary line (total over N battles, per battle,
most in one battle). Melee and team reports carry the same header and line, plus a "Duress
ticks" line when Hadur's `R` records carry the field. `--melee` and `--team` runs with
`--baseline` fight the baseline at the same seeds and add a "Paired A/B" section (per field and
per opponent for melee, per team plus an "All" row for team), using BENCH-2's paired
difference and 95% interval. Before trusting a parallel run's numbers,
compare its skipped-turn line with a sequential run (`--parallel 1`) of the same set: if
parallel skips noticeably more turns, the machine cannot sustain that many workers and
`--parallel` should come down.

A paired melee or team report also says how many battles of each build it used (BENCH-43): "Battles
used" lines for the field and for each opponent, and for a team run a table of candidate, baseline
and paired seeds per opponent. Pairing is by seed, so a failed battle drops its seed from the
pairing; whenever the counts differ the report flags the pair as uneven. A team run's paired
section also pools every opponent's pairs into a table of the other measures (BENCH-41): rounds
won, survival, in-lane shots, focus fire and bullets on own members, each as mean and 95% interval
for both builds and as the paired candidate-minus-baseline difference.

### The top-20 bench

Why this bench exists, what it will and will not do, and the rules it runs under are in `docs/bench/charter.md`.

`top20.txt` is the RoboRumble 1v1 top 20 by the 2026-10-05 rankings
(`data/rumble/parsed/2026-10-05T0551Z_roborumble_rankings.tsv`), less hadur2.Hadur itself and
jd.Nullstride 2.3.1 (no archive copy). `bench-top20.ps1` (PowerShell) and `bench-top20.sh`
(sh/bash) run it end to end from this directory: build (unless `-SkipBuild`/`--skip-build`),
fetch the set's jars (unless `-SkipFetch`/`--skip-fetch`), then the bench itself with
`--parallel` defaulted from the host's logical core count, writing the main report and a
`--per-opponent` report tree under `../docs/bench/local/`. Both scripts print the exec:java
command before running it and exit with the bench's own exit code.

```powershell
.\bench-top20.ps1
.\bench-top20.ps1 -Baseline C:\robocode\robots\hadur2.Hadur_3.7.jar -BaselineRobot "hadur2.Hadur 3.7" -Seeds 5
```

```sh
./bench-top20.sh
./bench-top20.sh --baseline /path/to/hadur2.Hadur_3.7.jar --baseline-robot "hadur2.Hadur 3.7" --seeds 5
```

The first example is a plain run at the defaults (5 seeds, 35 rounds). The second pairs the
built jar against 3.7 by seed (BENCH-2), the way a release check compares two versions.

All three top-20 scripts (`bench-top20`, `bench-team-top20`, `bench-melee-top20`, each in
`.ps1` and `.sh`) take the options of issue #117 as `-Repeat K -ColdWarm -Retries N -Field WxH
-DryRun` (PowerShell) or `--repeat K --cold-warm --retries N --field WxH --dry-run` (sh).
`-DryRun`/`--dry-run` prints each build, fetch and bench step and the bench's argument list,
and runs none of them; the way to check a change to a script is to run it that way.

The PowerShell scripts pass the bench its arguments in a file (`work/args-<label>-<time>.txt`,
one argument per line, via `@FILE` above) and give Maven only `-Dexec.args=@work/args-....txt`.
Windows PowerShell 5.1 rebuilds a native command's line from its arguments and does not
re-escape the quotes inside `-Dexec.args="..."`, so a quoted robot name reached `mvn.cmd`
broken ("The syntax of the command is incorrect"); a path with no spaces or quotes survives.
This was checked without a battle: a stand-in `mvn.cmd` that prints the command line it was
given showed the old form arriving with its quotes stripped and the new form arriving intact,
and `-DryRun` shows the argument list the file will hold.

### Host load, conditions and repeatability (issue #117)

- `result.csv` ends with `hostCpuMin,hostCpuMean,hostCpuMax,otherJvms` (BENCH-50): the
  system CPU use sampled while that battle ran (0 to 1) and the most other Robocode JVMs
  `jps` showed (the bench's own children left out). A row without them still reads, as NaN
  and -1.
- `conditions.json` in the work directory (BENCH-51) is written at the start of a run and
  again at its end: git sha, the candidate and baseline jar checksums, `--parallel`, child
  CPUs, the cpu constant, JVM flags, engine version, the host sample summary, and the
  shelf (file count, bytes, SHA-256 of `robots/.data`) at the start.
- The duel report's conditions line carries the child JVM flags as the melee and team ones do.
- With `--baseline` the candidate fights first on odd seeds and the baseline first on even
  ones (BENCH-52), so the order is not confounded with the build.
- `./sweep-cpu-constant.sh --constant NANOS` (BENCH-58) runs one set at 0.5x, 1x and 2x of a
  `robocode.cpu.constant`, labelling each run `<label>-cpu<m>x`; `--multipliers "0.5 1 2 4"`,
  `--set`, `--seeds`, `--label`, `--script` and `--dry-run` are its options, and everything
  after `--` goes to the bench script. Use `--dry-run` to see the three commands first.

### Overnight plans: the queue runner (issue #117)

`queue.sh` / `queue.ps1` run a plan file of bench steps, one after another by default, so a long night is one command that can be stopped, resumed and read, instead of a hand-written bash script.

```
./queue.sh run overnight-385            # plans/overnight-385.queue; .\queue.ps1 on PowerShell
./queue.sh run overnight-385 --dry-run  # print every step and its state, run nothing
./queue.sh status overnight-385         # each step: pending, running, done, failed, skipped, interrupted
./queue.sh stop overnight-385           # kill every running step's process tree; a rerun resumes
```

Start it in the background on Windows with `(nohup ./queue.sh run overnight-385 &)` from Git Bash. A plan is one `name | command` per line, with `#` comments, `set NAME = value` variables (used as `${NAME}`) and indented `after: step`, `timeout: 6h` and `memory: 24g` lines; `plans/overnight-385.queue` is the 2026-10-06 overnight run written as a plan. Commands run through bash from this directory, so `./bench-top20.sh ...` lines are the same lines you would type.

- **Resume.** State is kept in `work/queue-<plan>.state.json`. A restart skips every step that exited 0 and runs the rest; `--fresh` ignores the state, `--only a,b` and `--skip a` pick steps. A step whose `after:` step has not exited 0 is skipped. A failed step does not stop the queue unless `--stop-on-fail` is given (with concurrency, steps already running finish, none start, and the exit code is the first failure's).
- **Log.** `work-queue-<plan>.log` reads `HH:MM:SS start X`, `HH:MM:SS X exit=N in S s` and ends with `ALLDONE`; each step's output goes to `work-queue-<plan>-<step>.log`.
- **Stop and cleanup.** Each step runs in its own process group (Linux) or job object (Windows). Stop (Ctrl-C, `stop`, or a `work/queue-<plan>.STOP` file), a timeout (exit 124) or the runner dying kills that step's tree, including the child battle JVMs, and nothing else; no other java on the host is touched.
- **Host (BENCH-105).** Before a plan is read the runner sizes the bench to the machine (`hostprofile.py`) and offers the plan `${WORKERS}` (duel width), `${TEAM_WORKERS}`, `${MELEE_WORKERS}` and `${CPU}` (`--cpu-constant N`, or nothing): 12, 12, 12 and `--cpu-constant 1488498` on the PC, narrower on a laptop. A plan's own `set WORKERS = N` beats the detected value; `--workers N` (or `HADUR_BENCH_WORKERS`, or `hadur-bench/host.local`) beats both. Each step's environment carries the same values for Bench's `--parallel auto`, and the log's first lines name the host and widths. `--work-dir DIR` (or `HADUR_BENCH_WORK`, or `WORK_DIR` in host.local) links a not-yet-existing `work` to another disk. `./queue.sh host` prints the profile. See `docs/bench/second-machine.md`.
- **Memory guard.** Before each step the runner waits while free memory is under `--min-free-gb` (default 8, or a fifth of the RAM on a machine under 40 GB; 0 turns it off) and says so in the log. It does not shrink a step: pair it with `--child-heap` so the step itself stays inside the budget. A step's `memory: 24g` line is its rough peak; for a minute after it starts (it has not used it yet) that amount is added to the threshold for the next start.
- **Concurrency.** Off by default. `set CONCURRENCY = 2` in a plan, or `--concurrency 2` (which wins), lets up to that many steps run side by side: each time a slot is free the first step in plan order whose `after:` step is done (or that has none) starts, and a step after one that is still running waits for it. A timeout kills only that step, a stop kills every running step, `ALLDONE` is logged when the last one ends, and `status` lists each running step. Resume is unchanged.

Concurrency spends the host's width twice. The width a run uses is `--parallel` x `--child-cpus` cores, so two steps need each step's `--parallel` halved to stay inside the same budget (the parallel ladder, `docs/bench/local/2026-10-06_parallel-ladder.md`, found about 24 cores workable in total, and 12 wide with `--child-cpus 2` leaves room for the rumble clients). Each step also sees the other's battle JVMs as "other Robocode JVMs" in `conditions.json`, which the trust gate counts, so a concurrent run reads CAUTION on that account even when the load was fine; read its skipped-turn and duress figures before relying on it. Use it for steps that are each too narrow to fill the host (a few opponents, or a single-threaded prep and fetch), not to run two full-width benches at once.

#### Watching a run and stopping it early (BENCH-128 to BENCH-131)

A long PC card no longer has to be read only at the end. A step can carry a `watch:` line and pre-declared
`stop:` lines; the runner reads the step's battles as they land (every multi-arm battle already leaves its
row in `battles/<job>-<arm>/arm-row.tsv`) and checks the rules every minute:

```
screen | ./bench-top20.sh ${C} ${P} --set panel.txt --seeds 3 --arms plans/x.arms --out work/x --shuffle-jobs
  after: prep
  watch: field=1217
  stop: fails 30                          # 30 failed battles: crash, broken jar             -> halt
  stop: dead 8                            # an arm scoring nothing in 8+ battles: bad/stale jar -> halt
  stop: skips 40 over 200                 # skipped-turn build-up (PR #331)                    -> halt
  stop: stall 30m                         # no battle finished for 30 minutes                  -> halt
  stop: aa after 20%                      # A/A outside its band at z 3: bench defect          -> halt
  stop: futility s4,s0 below 0.10 after 30%   # no arm can still reach the gate's bar          -> finish
```

- **Progress.** `work/queue-<plan>.progress.md` (and `.json`), rewritten every minute: each step's state;
  for a watched step battles done of the run's size, battles/h, ETA, failures, skipped turns (first and
  last 100), each arm's share and running difference from the pooled control (APS with `field=`, as the
  gates read it) with its 95% interval and the stop rule's z 3 bound, and every rule's state.
  `./queue.sh status PLAN` prints it. Every `PROGRESS_MINUTES` (15) and at once on a stop it is pushed,
  with the log's tail, to the branch `PROGRESS_BRANCH` (default `claude/<plan>-progress` when a step is
  watched; `off` for none) by git plumbing on a private index, so the working tree, the checkout and the
  run are never touched; a failed push is logged once and ignored. `set ALERT = lgriffin` opens a GitHub
  issue assigned to that login when a rule trips or a watched step fails (needs `gh`).
- **halt** (fails, dead, skips, stall, aa) kills the step and stops the queue. Nothing fought is lost:
  each battle's row stays and BENCH-95 reads it back, so fixing the cause and rerunning resumes where
  it stopped. **finish** (futility) kills the step and records it as done, early: the rows so far
  become its `arms.tsv` and `EARLY-STOP.md`, so the gate and results-PR steps run on them and the PR
  carries the progress file first.
- **Statistics.** Interim looks use z 3 (about 0.3% two-sided a look), not the gates' 95%, so a check
  every minute does not turn noise into a stop. `futility` needs `--shuffle-jobs` (BENCH-128: the
  (opponent, seed) jobs in a seeded random order), otherwise a partial run is only the set's first
  robots; the runner refuses the card without it. `after` needs the run's size, from `--set`, `--seeds`
  and `--arms` (or `battles=N`).
- **Overrides.** `--no-stop-rules` shows the rules and logs a "would trip" line but never acts;
  `--continue-early` reruns a step a finish rule ended (its rules shown only); `--no-publish` keeps the
  progress local. The card's rules, like everything else on it, are fixed before the run.
- **Steps without arms** (team, melee, census) can take `watch:` with `fails` and `stall`: battles,
  failures and skipped turns are counted from the step's log.
- `plans/watch-smoke.queue` is a 72-battle run with an arm built to lose (a weak nano), about 10 minutes
  on a 4-core box: the futility rule stops it at 30% and the gate reads what was fought.

The runner is `benchqueue.py` (Python 3 standard library only; it is not called `queue.py` because that would shadow the standard `queue` module). Its tests run in CI: `python3 -m unittest discover -s hadur-bench -p "test_benchqueue.py"`.

## Opponents

`reference-set.txt` lists them. R9 added `weak-leak.txt` (the eleven weak bots of issue #80: rammers, mirror movers and close-range nanos) and `top19.txt` (the 1v1 top 19 above 3.4, the regression gate); see `docs/bench/r9-weak-leak.md`. R10 adds `below-us-panel.txt` (49 opponents ranked below Hadur: the worst 3.4 pairings by PBI in two APS bands, five R9 misfire checks and four controls); see `docs/rumble-climb-top15-plan.md`. `roborumble-top10.txt` lists the RoboRumble top 10 (run it with `--set roborumble-top10.txt`); it is kept apart so CI and the replay fixtures stay on the reference set. `top20.txt` lists the RoboRumble 1v1 top 20 (issue #102's local bench; see "The top-20 bench" above). For melee,
`melee-samples.txt` holds nine sample bots, `melee-classic.txt` nine established MeleeRumble
bots and `melee-strong.txt` top-end bots that also play melee; run them with `--melee true
--field 1000x1000`, the MeleeRumble's setting.

The melee extension plan (M0–M6) adds its own sets:

| Set | What | Gate |
|---|---|---|
| `melee-challenge.txt` | sample and SuperSample bots, 100 rounds, one battle | M3: 100 firsts; M4: 100k total score |
| `melee-reference.txt` | nine MeleeRumble bots of ranks 30–100 | M3: survival 40; M4: APS 55; M6: APS 60 |
| `melee-sentry.txt` | two opponents and `samplesentry.BorderGuard`, border 100 | no sentry hits taken, none given |
| `melee-handoff.txt` | a field whose likely last opponents are Shadow, Diamond and Portia | M5: duel win rate within 5 points of `handoff-duel.txt`'s clean 1v1 |
| `melee-top10.txt` | the MeleeRumble top 10 (less jd.Nullstride) | none: the trend line |

`melee-gates.txt` is a suite: the duel reference bench, sentry safety, the challenge and the
reference field, in one command:

```sh
mvn -q compile exec:java -Dexec.args="--suite melee-gates.txt --report ../docs/bench/<name>.md"
```

A melee report gives Hadur's APS (for each battle and each other robot, Hadur's share of the
pair's score, averaged) and survival (for each round, the share of the other robots Hadur
outlived), both as the MeleeRumble computes them; the rounds that ended as a duel and who
won them; sentry hits both ways; and totals from Hadur's `M` records. Each melee battle's
directory holds `melee.csv` (final scores), `rounds.csv` (per round: place, the last
opponent, sentry hits, skipped turns, and since BENCH-40 the tick Hadur died, its killer and the
last robot to hit it) and `hadur.log`. Sample bots ship with the engine. Other bots go in
`opponents/` as jars (not committed) and are listed with their jar name.

Who killed Hadur (BENCH-40). `rounds.csv` ends with `deathTick`, `killer` and `lastHit`, a dash in
a round Hadur lived through (`lastHit` is still named if something hit it earlier). The engine
does not say who killed a robot, so the harvester takes the robot whose bullet hit Hadur on the
death tick or the tick before; with no such bullet (a ram, a wall, the inactivity rule) it takes
the nearest robot still alive on the death tick. The report adds a "Hadur died in X of Y rounds,
at a mean tick of N" line and a table of how many deaths each robot caused and how often it was
the last to hit Hadur. A `rounds.csv` from before these columns just leaves the section out.

Three tools under `data/tools` read a melee run outside the JVM. `export_melee.py --work W
--build 3.8 --baseline-build 3.7 --out FILE.tsv` flattens every field's `melee.csv` files into one
TSV. `melee_pairwise.py --work W` writes the per-opponent and per-field tables (with each field's
deaths, mean death tick and top killer, and a pooled table of killers, when the rounds carry them),
and `melee_pairwise.py --tsv FILE.tsv` prints the pooled paired difference: Hadur's APS in each
(field, seed) cell for both builds, the candidate minus the baseline, as a mean over all cells
with a 95% t interval, then the same per field. `python3 data/tools/test_*.py` tests them.

## Output

Each battle directory under `work/…/battles/` holds:

- `result.csv`: scores, survival, bullet damage for both robots, skipped turns, turn times,
  what Hadur's own `R` and `FAULT` records said (hit rates, faults), and the wave
  fidelity counts below.
- `hadur.log`: everything Hadur printed, as `round,turn,line`.
- `truth.log.gz`: one `F,round,turn,E,power` record for each enemy bullet as it spawns, and
  one `T,round,turn,…` record per turn with both robots' true x, y,
  heading, velocity, energy and every live bullet as `owner:x:y:heading:power`
  (owner `H` is Hadur, `E` the enemy). The first line is `V,1`.
- `engine.log`: the engine's own output.

`report.md` in the working directory is the summary table.

### Trust and per-round series (BENCH-20 to BENCH-25, issue #117)

`result.csv` ends with five trust columns: `duressTicks` (ticks Hadur spent in duress, -1 in
rows from before the column existed), `engineDisables`, `securityErrors` (engine
"Preventing ..." lines), `rShortfall` (rounds with no `R` record) and `finalRMissing`
(1 when the last round's record is the one that is missing). Old 51-column rows still parse.
A battle is trusted when it finished, spent no ticks in duress, has an `R` record for every
round and skipped no more than 2 turns per round on average; change the last limit with
`-Dhadur.bench.trust.skips=N`.

#### Reference builds and the score split (issue #138, BENCH-68 to BENCH-71)

Any robot jar can be the candidate or the baseline, not only a Hadur build:
`--robot-jar opponents/rsalesc.mega.Knight_0.6.28.jar --robot "rsalesc.mega.Knight 0.6.28"`
(download it with `./fetch-opponents.sh --set top20.txt`, or fetch the one jar from
`https://robocode-archive.strangeautomata.com/robots/` into `opponents/`). A robot whose name does not
begin with `hadur` is a reference build: it writes no `R` or `FAULT` records, so its
`result.csv` row has `reference` 1 and `duressTicks` -1 (unknown), the R-record rule is not
applied to it, and the engine's skipped-turn count (read from the engine's own console lines)
alone vouches for the battle. The report shows `-` for the hit-rate and fault columns, and a
report whose every battle is a reference build leaves out the Wave fidelity, Bullet shielding,
aggression, unhittable and memory sections. `analyse.py` reads the `reference` column the same way
(old rows have none and count as Hadur). The queue step `tail-knight` in `plans/overnight-39.queue`
runs Knight against Hadur 3.9 on `tail-39.txt` this way.

`result.csv` then ends with ten more columns, after `otherJvms`:
`reference,ramDamage,theirRamDamage,ramDamageBonus,theirRamDamageBonus,bulletDamageBonus,theirBulletDamageBonus,lastSurvivorBonus,theirLastSurvivorBonus,engineRoundTicks`.
The first nine are the engine's `BattleResults` split for both sides (with `survival` and
`bulletDamage` already present, they add up to the score), and `engineRoundTicks` is the mean ticks
per round from the engine's round-ended events, so it exists for any build (`roundTicks`, from
Hadur's own records, stays). A row with fewer than 70 columns reads the new ones as NaN (and
`reference` as false). Every duel report gains "Where their points come from": the opponent's
score pooled over the battles as shares of survival, bullet damage, ram damage and bonuses, with
the engine's ticks per round beside it; `-` marks an opponent whose rows pre-date the split.
`export_battles.py` carries the columns through from the run's `result.csv` header, so the TSVs
gain them with no flag.

Before a battle is read, the runner waits (at most 5 s, 250 ms of quiet) for the engine's
console output to drain, so a final `R` record that is still in flight is not lost. Missing
records are counted instead of hidden. The cause of the missing last-round record was not
found conclusively: the old logs lack exactly the last round's record in most short logs,
which fits output printed after the last turn snapshot at the end of a battle.

Each battle directory also holds `rounds.tsv`: one row per round (build, opponent, seed,
round, won, survived, ticks, damage dealt and taken, hit rate, duress ticks, skips). To
merge a run's files and print the first-rounds against last-rounds comparison afterwards:

    java -cp target/classes hadur.bench.RoundSeries work/NAME --candidate "hadur2.Hadur 3.8" \
        [--baseline "hadur2.Hadur 3.7"] [--tsv rounds.tsv] [--report rounds.md]

`data/tools/export_battles.py ... --rounds-out rounds.tsv` writes the same rows with the
build, role and rank labels beside the battle TSV.

`report.md` gains a "Trust" table per opponent, a "Paired intervals by metric" table (score
share, survival share, win rate and bullet-damage share, each as a paired interval in
percentage points), a "Sensitivity: trusted pairs only" table that repeats the score-share
interval without the untrusted battles, and the "First rounds against last rounds" section
(first 5 rounds against the last 10, with the late-minus-early paired difference).

The "Opponent memory" section (S3) counts the battles whose first scan loaded a stored
profile, memory failures (Hadur's `MEM` records) and seed evictions. After each opponent's
last battle the bench decodes the profile Hadur left in `robots/.data/hadur2/Hadur.data/`
and lists it under "Stored profiles": battles, rounds, size, both hit rates, virtual-gun
ratings, provisional tiers and the per-battle score share the profile recorded. In cold
mode that is the profile of the last battle only; warm mode keeps it across battles.

From S4 the same section shows, per battle, the tiers the profile named at the first scan
and the gun the opening book chose from them (Hadur's `B` and `P` records), the seed sizes
replayed at the start of the last battle, and the waves on which a seed lost weight because
the live data disagreed with the profile (RES-4, R field 22). "Stored profiles" adds their
normalised hit rate on Hadur with its margin, which is what the gun tier reads, and the
seed sizes.

From S5 the "Aggression" section shows, per opponent, the distance the controller opened at
in each battle (650 px for a stranger, else by gun tier), the mean scan distance, the
controller's target when the last round ended (DIST-1), the mean round length in ticks,
bullet damage dealt and taken per round, shots fired at full power (POW-1, POW-2), and
ticks spent finishing (END-1) and ramming (END-2). They come from R fields 23-27 and the
opening's `P,…,distance,…,<tier>:<px>` record.

From S6 the "Unhittable" section shows, per opponent, their hit rate, skipped turns, the
ticks that used more than 70% of the assumed 3 ms allowance (TIME-1), the highest
computation level any round reached (TIME-2), the enemy firing waves per round that one
of our bullets shadowed (MOVE-1), how many of the enemy bullets ours destroyed fell inside
a shadow Hadur had computed (a check on the geometry: it should be all of them), and the
movement flavour changes and last step (MOVE-2). They come from R fields 13 and 28-32.

The report's hit-rate and fault columns come from Hadur's `R` (round end) and `FAULT`
records, so every fault and degradation counter the core keeps reaches the report (RES-5).

The wave fidelity table (S2) scores the enemy waves Hadur inferred (its `EW` records)
against the bullets the enemy really fired (the engine's bullet ids). A wave matches a
real bullet in the same round within 3 ticks and 0.15 power. "Unseen" shots were fired
while either robot was disabled and matched no wave; they are left out of the real-shot
count. (A disabled robot is still scanned, so such a shot is often seen, and then counts.) "False waves" are inferred waves with no real bullet behind them;
"ledger phantoms" are drops 1.20 would have read as shots that the ledger explained away.

## Distilling Hadur into nano tables (BENCH-155, BENCH-156)

With `--melee` each battle directory also gets `shots.csv`: Hadur's bullet-power decision at every
shot as a function of what a nano can see (robots alive, own energy before the shot, the target it
aimed at, that robot's energy and distance). `tools/distill.py power work/<card>/*/shots.csv --src
<Arm>.java` turns a pile of them into a Sanaro-shaped `POWER` constant (modal power per energy cell,
the row's nearest data for thin cells, `sanaro/table.py`'s formula for the rest; `--report` prints the
coverage first), and `tools/distill.py hash participants.txt --modes modes.tsv --src <Arm>.java` writes a
`MODES` string keyed by `getName().hashCode() >>> SHIFT & MASK`, with the smallest mask and shift under
which no two robots needing different chars share a cell; `tools/distill.py tiers ../data/bench/*_cold.tsv
--names <participants> --out modes.tsv` writes that modes file from Hadur's census (their hit rate on
Hadur as one char a robot). Both write into an arm's source only; the arm is then measured like any other.

## Analysing the rows (BENCH-38, BENCH-39)

`Stats` takes its 95% critical values from Student's t at the sample's own degrees of freedom
(any df; no table limit, no 1.96 fallback) and offers `bootstrapDiff(a, b, B, seed)`, a
percentile interval for a difference of means. Outside the JVM, `data/tools/analyse.py` pools
the exported TSV rows (paired difference over all opponents, Holm and Benjamini-Hochberg
adjustment, TOST non-inferiority, `--plan` for seeds needed) and `data/tools/repeatability.py`
measures run-to-run repeatability. Seed pairing was measured to remove about no variance, so
seed counts are planned unpaired. See `data/README.md`.

## Shield probe (BENCH-11)

```sh
mvn exec:java -Dexec.args="--shield-probe candidates.txt --seeds 20 --rounds 35"
```

`candidates.txt` is an ordinary opponent set (`name | role | jar | weight`, the format of
`--set`). The probe repacks the robot jar (`--robot-jar`, default the built
`hadur-robot/target/hadur2.Hadur_<version>.jar`) twice into `<out>/shield-probe/`: as
`<version>-on`, whose shield list (`hadur2.ShieldListData`, SHIELD-5) names every opponent of the set,
and as `<version>-off`, whose list names nobody. The two jars are the same bytes apart from that
class and the version string in `Hadur.properties`. It then runs the existing paired machinery
(`--baseline`, BENCH-2) with "on" as the candidate and "off" as the baseline: one battle each per
seed at the same `RANDOMSEED`. It needs a JDK (the list class is compiled on the fly), makes its
own baseline (so it refuses `--baseline`), and takes no `--melee`, `--team`, `--session`,
`--client`, `--record` or `--robot-classes`.

The report gets a "Shield probe" section after the paired table: per opponent the shares on and
off, the paired difference in points with its verdict (*wins* when the 95% interval lies above 0,
*loses* below, *open* otherwise), and what shield mode did in the "on" battles, read from the `SH`
and `SR` records in `hadur.log`: rounds that opened in shield mode, shield bullets fired, enemy
bullets they met, hits taken while it ran, rounds left early (and why), and battles in which the
SHIELD-6 budget switched it off. Then the weighted mean paired difference over the set (BENCH-1
weights) and, ready to paste into `ShieldListData.lines()`, the opponents that win.

Reading it: twenty seeds resolve a paired difference to about 2.7 points; one seed gives *open*
for everything. A "budget exit" in every battle with few rounds on means SHIELD-6 (hold 85% of
the score share) ended it early, which is the cost the probe is there to price in.

## Client conditions (BENCH-4)

```sh
mvn exec:java -Dexec.args="--client client-conditions-r4b.txt --set weak-pbi.txt --rounds 35 --seeds 1"
```

Runs the set once per condition the file lists, each its own bench pass: `data=shared`
never wipes the robot data directory between opponents or battles (a rumble client's
reality), `data=prefill:DIR` copies DIR into it first then behaves as `data=shared`;
`cpu=NANOS` forces `robocode.cpu.constant` for the pass (a condition naming no `cpu` resets
it, so an earlier condition's forced constant never leaks into a later one); `load=N` runs
N CPU-bound threads alongside the battles; `engine=VERSION` and `java=DIR` swap the engine
jars or the JVM a condition's battles run under (see `engines/README.md`), and are reported
as not run, not failed, when not available locally. The combined report gives survival
share and skipped turns per opponent per condition, e.g.
`docs/bench/r4-client-conditions.md`.

## Session bench (BENCH-6, BENCH-7)

```sh
mvn exec:java -Dexec.args="--session session-300.txt --report ../docs/bench/r7-session.md"
```

Every other pass forks a fresh JVM per battle and fights at most 60 opponents. A rumble
client does neither: it runs hundreds of battles through one `RobocodeEngine` under
`-Xmx512M`. `--session FILE` imitates that. The session file (`SessionFile`) is `key=value`
lines: `opponents=FILE` (a set, `name | rumble APS | jar`, fought once each in list order),
`heap=512M` or `heap=none`, `rounds=N`, `fresh=true` (a fresh JVM per battle, data kept),
`wipe=true` (the data directory emptied before each battle) and `control=ROBOT` with an
optional `control-jar=JAR` (BENCH-7: the same session again with a robot that cannot be the
cause, `sample.Tracker` by default). `repeat=N` fights the list N times over and
`shuffle=SEED` fights it in an order shuffled with that seed, the same order for the control
(BENCH-77), so a short set such as `leak-38.txt` makes a session as long as a client's.
Opponents whose jar is missing are dropped with a line; `--limit N` runs only the first N.
`--cpu-constant NANOS` is pinned in the session's home (BENCH-78), and the report opens with
the engine, the constant and the order. With a control (an older release, say) the report
ends with a per-opponent table of both robots' mean score share and the mean difference with
each opponent counted once, the way LiteRumble's APS counts a pairing.

`SessionRunner` is the child. It writes one `session.csv` row per battle as it goes, so a
session that dies still leaves its rows (index, opponent, ok, live heap in MB after a full
collection at the battle's end, longest GC pause, live and unloaded classes, engine
disables, ticks in duress, seconds), a `result.csv` per battle in the usual format, and a GC
log. The report gives blocks of 25 battles: survival against opponents under 50 APS (the
health check), survival over all, score share, skipped turns, engine disables, duress ticks,
heap and live classes; then says whether the slide reproduced (the first 50 sub-50 battles (at least 120 must have run)
over 95% survival and the last 100 under 85%, or any engine disable). With a control the two
sessions are put side by side.

`data/tools/sample_session.py` draws `session-300-opponents.txt` from the archived
participants page (fixed seed). The jars are not committed: fetch them from the archive
mirror into `opponents/` (a `curl` loop over the jar column does it; 300 jars are about
15 MB). A 300-battle session is about two hours and a control about as long, so start it
with the shell tool's own background mode, not `nohup`.

## Replay fixtures

```sh
mvn exec:java -Dexec.args="--record ../hadur-core/src/test/resources/replay --seeds 1 --rounds 3"
```

Runs `hadur2.HadurRecorder` (the robot plus a transcript of every `BotInput` and the
`BotOrders` it issued) with Robocode's security off, and writes one gzipped transcript
per opponent. hadur-core's replay tests feed each transcript through a fresh core and
require the same orders, bit for bit (CORE-2). Re-record whenever a change is meant to
alter Hadur's behaviour; a replay that breaks without such a change is a regression.

A0 of the architecture evolution (`docs/architecture-evolution.md`) records on the melee path
too, and the recorder logs the store the battle started on, the adapter's memory calls and
the files the battle left, so the replay compares telemetry and store files as well as
orders (STRAND-4). The five fixtures A0 added were recorded on 3.5.1 like this (`W` a work
directory, `R` the fixture directory):

```sh
mvn exec:java -Dexec.args="--record R --set melee-samples.txt --melee true --field 1000x1000 --rounds 3 --seeds 1 --fixture melee-samples"
mvn exec:java -Dexec.args="--record R --set melee-sentry.txt --melee true --field 1000x1000 --rounds 3 --seeds 1 --sentry-border 100 --fixture melee-sentry"
mvn exec:java -Dexec.args="--record R --mode warm --battles 2 --only Shadow --rounds 3 --fixture warm-abc.Shadow_3.83c --out W"   # keep the -2 transcript
mvn exec:java -Dexec.args="--record R --set melee-handoff-fixture.txt --melee true --field 1000x1000 --rounds 3 --seeds 1 --keep-data true --fixture melee-handoff --out W"
mvn exec:java -Dexec.args="--record R --only Walls --rounds 3 --seeds 1 --client duress.txt --fixture duress-sample.Walls"   # duress.txt: "duress | cpu=150000"
```

The replay tests give the core no shield list and no settings lines (they live in hadur-robot), so a fixture against a
robot that has either is recorded with a recorder jar whose `Hadur.shieldList()` returns `ShieldList.NONE`: change it, package
hadur-robot, record, and change it back.

D2 re-recorded `warm-abc.Shadow_3.83c` (SHIELD-3 latches on Shadow in the warm battle) with the same command as A0's, keeping the `-2` transcript, on 3.8:

```sh
mvn exec:java -Dexec.args="--record R --mode warm --battles 2 --only Shadow --rounds 3 --fixture warm-abc.Shadow_3.83c --out W"   # keep the -2 transcript
```

A5 records a team battle the same way: with `--team true`, `--record` builds a team of five
recorders from the recorder jar and saves one transcript per member as
`team-<opponent>-m<N>`. The two team fixtures are member 1 (the leader) and member 2:

```sh
mvn exec:java -Dexec.args="--record R --set team-reference.txt --team true --only MyFirst --rounds 3 --seeds 1 --out W"   # keep m1 and m2
```

T1 adds two things to a team report. `rounds.csv` gains a ninth column, `bulletsOnMates`, the
engine's own count of our bullets that hit one of our members (the report prints it beside the
members' `T` sums, whose last field is now the count of drives the teammate fence replaced), and
each battle directory gets `friendly.log`, one line per such hit with the bullet's power and flight.

`rounds.csv` then gains a tenth column, `focusFireRatio` (BENCH-42): of the damage our bullets did
to enemies in the round, the share that landed on the enemy hit most (1.0 is all on one robot, a
dash is a round with no damage). The report gives its mean per opponent and overall.

`data/tools/export_team.py` flattens a team run's battle directories (a team battle leaves no
`result.csv`, so `export_battles.py` finds nothing) into one TSV row per battle: score, the two
teams' score share, rounds won and survived, skipped turns, duress ticks, shots, shots with a mate
in the lane, bullets on mates and the focus-fire ratio, read from `team.csv`, `rounds.csv` and the
members' logs as the team report reads them. A battle that left no standings is written with
`ok` false.

`team-gates.txt` is A5's team gate suite: `team-reference.txt`'s eight teams, three battles
each, reported per opponent with the gate's counts (faults, skipped turns, LINK rejects,
shots with a teammate truly in the lane, the count of enemies below the truth, the members'
`T` sums and the data files left).

`arch-gates.txt` is the evolution's gate suite: the duel sets, the melee gates and the
hand-off gates in one pass, run on 3.5.1 at A0 as the baseline and on the candidate at A2.

## Engine check: the inactivity penalty (D2, END-4)

`hadur.bench.InactivityCheck` is not a battle against opponents. It compiles two tiny robots
that never hit each other into a scratch Robocode home and runs one-round battles through the
engine, to confirm that the robot with more energy survives the inactivity penalty (the
result on 1.9.5.6 is in docs/requirements.md's D2 notes). Run it with the bench's classpath
and `Bench.JVM_FLAGS`, for example from `hadur-bench` after `mvn package`:

```sh
java --add-opens=java.base/sun.net.www.protocol.jar=ALL-UNNAMED --add-opens=java.base/java.lang=ALL-UNNAMED \
     --add-opens=java.base/java.util=ALL-UNNAMED --add-opens=java.base/java.net=ALL-UNNAMED \
     --add-opens=java.desktop/sun.awt=ALL-UNNAMED -Djava.security.manager=allow -Djava.awt.headless=true \
     -cp "target/classes:$(cat target/classpath.txt)" hadur.bench.InactivityCheck /tmp/inactivity-home
```

## Ablation builds

`build-ablation.sh [--ref REF] ram2|mir1|shield-all|ram2,mir1` builds Hadur from REF with a behaviour
changed (RAM-2 the rammer escape off, MIR-1 the mirror drive off, `shield-all` the D5 shield list
matching every opponent, issue #140) under its own version (`3.8.5nr`, `3.8.5nm`, `3.8.5nrnm`,
`3.9sa`) into `bisect/`, for a paired run against the release it came from. It works in a
temporary git worktree and skips tests. `plans/ablation-r9.queue` runs the R9 ablation set.

## Reading a run the way LiteRumble does (issue #151)

`data/tools/literumble.py` holds LiteRumble's arithmetic, checked against the saved 3.9
BotDetails page, whose header it reproduces from the 1,215 pairing rows (APS 87.15, CI
&plusmn;0.19, PWIN 99.34, survival 95.04, 1,885 battles): APS is the unweighted mean of
pairing APS, a pairing's variance is shrunk to a prior of 16 with weight 3, PWIN is the share
of pairings above 50, and survival is rounds won (the client uploads `getFirsts()`).

```sh
python3 data/tools/literumble.py summary data/rumble/parsed/<page>.csv       # a page's header
python3 data/tools/literumble.py coverage hadur-bench/leak-38.txt <page>.csv  # set vs the live field
python3 data/tools/literumble.py score data/bench/<run>.tsv                    # LiteRumble-style per build
python3 data/tools/analyse.py data/bench/<run>.tsv --live <page>.csv           # all of it, after the headline
```

`analyse.py --live` (BENCH-73 to 75) adds, after its own headline: each build's
LiteRumble-style APS, CI and PWIN; the projection of the per-opponent differences onto live
APS (their sum over the page's pairings, the rest of the field unchanged, and a band
extrapolation that applies each rank band's mean to the whole band where at least three
opponents cover it); and the run's coverage of the field by rank band, naming opponents that
are not a live pairing (absent, another version live, or listed in `unrunnable.txt`).
`analysis.json` carries the same under `live`. The bench's own headline stays the
opponent-clustered paired interval.

The battle rules match the client's without a flag: it builds
`new BattleSpecification(rounds, field, robots)`, the constructor `BattleRunner` uses
(inactivity 450, gun cooling 0.1). The run plan for the conditions the bench cannot settle on
its own (one long session, width, heap, seeding, warm at length) is
`plans/harness-gaps.queue`.
