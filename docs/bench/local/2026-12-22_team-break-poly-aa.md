# Team bench

hadur117.HadurTeam 3.26aa against each team in turn, 24 rounds a battle, 1200x1200.

robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: Intel(R) Xeon(R) Processor @ 2.80GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 2291 over 24 battles (95.5 per battle, most in one battle 137). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 24 battles (0.0 per battle, most in one battle 0).

| Opponent team | Battles | Score share | Rounds won | Survival | Faults | Skipped | LINK rejects | In-lane shots | Count < truth | Stray shelf files |
|---|---|---|---|---|---|---|---|---|---|---|
| ags.polylunar.Polylunar 1.6 | 24 | 62.7% | 500/576 | 86.8% | 0 | 2291 | 0 | 3508/56359 | 0/12242 | 0 |
| **All** | 24 | 62.7% | 500/576 | 86.8% | 0 | 2291 | 0 | 3508/56359 | 0/12242 | 0 |

Members' team records (sums): teammate hits 1048, teammate bullet hits 2780, teammate collisions 14, shots held for the fire lane 9840, reports merged 3079037, drives fenced 970.
Engine's count of our bullets that hit one of our own members: 1419.

Focus fire: per round, the share of our bullet damage that landed on the most-hit enemy (rounds where we did damage; ramming is not counted).

| Opponent team | Rounds | Focus fire |
|---|---|---|
| ags.polylunar.Polylunar 1.6 | 576 | 32.8% |
| **All** | 576 | 32.8% |

Data files written (any battle): hadur117/Hadur.data/health.hc
