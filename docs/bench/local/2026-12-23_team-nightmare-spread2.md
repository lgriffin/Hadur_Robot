# Team bench

hadur117.HadurTeam 3.27tsp against each team in turn, 12 rounds a battle, 1200x1200.

robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 2187 over 24 battles (91.1 per battle, most in one battle 191). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 24 battles (0.0 per battle, most in one battle 0).

| Opponent team | Battles | Score share | Rounds won | Survival | Faults | Skipped | LINK rejects | In-lane shots | Count < truth | Stray shelf files |
|---|---|---|---|---|---|---|---|---|---|---|
| ustimaw.NightmareTeam 3.3 | 24 | 56.3% | 239/288 | 83.0% | 0 | 2187 | 0 | 975/35312 | 0/5453 | 0 |
| **All** | 24 | 56.3% | 239/288 | 83.0% | 0 | 2187 | 0 | 975/35312 | 0/5453 | 0 |

Members' team records (sums): teammate hits 328, teammate bullet hits 1901, teammate collisions 16, shots held for the fire lane 3677, reports merged 1647582, drives fenced 416.
Engine's count of our bullets that hit one of our own members: 434.

Focus fire: per round, the share of our bullet damage that landed on the most-hit enemy (rounds where we did damage; ramming is not counted).

| Opponent team | Rounds | Focus fire |
|---|---|---|
| ustimaw.NightmareTeam 3.3 | 288 | 32.8% |
| **All** | 288 | 32.8% |

Data files written (any battle): hadur117/Hadur.data/health.hc

## Paired A/B: hadur117.HadurTeam 3.27tsp vs hadur117.HadurTeam 3.27bb

Each row pairs the candidate's and the baseline's battle against the same team at the same seed (BENCH-2). Score shares are mean ± 95% interval over seeds; positive is better for the candidate.

| Opponent team | Candidate share | Baseline share | Paired diff (pp) |
|---|---|---|---|
| ustimaw.NightmareTeam 3.3 | 56.3% ± 1.8 | 56.0% ± 2.2 | +0.3 ± 2.6 |
| **All** | 56.3% ± 1.8 | 56.0% ± 2.2 | +0.3 ± 2.6 |

Battles used per opponent (a failed battle drops its seed from the pairing):

| Opponent team | Candidate | Baseline | Paired seeds |
|---|---|---|---|
| ustimaw.NightmareTeam 3.3 | 24 of 24 | 24 of 24 | 24 |

Pooled over every opponent's pairs, the other measures (mean ± 95% interval, candidate minus baseline; shares in points, counts per battle):

| Measure | Candidate | Baseline | Paired diff |
|---|---|---|---|
| Rounds won | 83.0% ± 3.7 | 83.0% ± 4.5 | +0.0 ± 5.5 |
| Survival | 83.0% ± 3.7 | 83.0% ± 4.5 | +0.0 ± 5.5 |
| In-lane shots | 2.8% ± 0.2 | 2.5% ± 0.2 | +0.3 ± 0.3 |
| Focus fire | 32.8% ± 0.5 | 33.1% ± 0.6 | -0.3 ± 0.8 |
| Bullets on own members | 18.08 ± 2.02 | 18.00 ± 1.42 | +0.1 ± 2.6 |

## Team bench

hadur117.HadurTeam 3.27bb against each team in turn, 12 rounds a battle, 1200x1200.

Skipped turns: 2345 over 24 battles (97.7 per battle, most in one battle 294). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 24 battles (0.0 per battle, most in one battle 0).

| Opponent team | Battles | Score share | Rounds won | Survival | Faults | Skipped | LINK rejects | In-lane shots | Count < truth | Stray shelf files |
|---|---|---|---|---|---|---|---|---|---|---|
| ustimaw.NightmareTeam 3.3 | 24 | 56.0% | 239/288 | 83.0% | 0 | 2345 | 0 | 876/35165 | 0/5413 | 0 |
| **All** | 24 | 56.0% | 239/288 | 83.0% | 0 | 2345 | 0 | 876/35165 | 0/5413 | 0 |

Members' team records (sums): teammate hits 349, teammate bullet hits 1909, teammate collisions 4, shots held for the fire lane 3889, reports merged 1654160, drives fenced 422.
Engine's count of our bullets that hit one of our own members: 432.

Focus fire: per round, the share of our bullet damage that landed on the most-hit enemy (rounds where we did damage; ramming is not counted).

| Opponent team | Rounds | Focus fire |
|---|---|---|
| ustimaw.NightmareTeam 3.3 | 288 | 33.1% |
| **All** | 288 | 33.1% |

Data files written (any battle): hadur117/Hadur.data/health.hc
