# Team bench

hadur117.HadurTeam 3.27tsp against each team in turn, 12 rounds a battle, 1200x1200.

robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: Intel(R) Xeon(R) Processor @ 2.80GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 2399 over 24 battles (100.0 per battle, most in one battle 133). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 24 battles (0.0 per battle, most in one battle 0).

| Opponent team | Battles | Score share | Rounds won | Survival | Faults | Skipped | LINK rejects | In-lane shots | Count < truth | Stray shelf files |
|---|---|---|---|---|---|---|---|---|---|---|
| ustimaw.NightmareTeam 3.3 | 24 | 56.5% | 236/288 | 81.9% | 0 | 2399 | 0 | 879/35107 | 0/5436 | 0 |
| **All** | 24 | 56.5% | 236/288 | 81.9% | 0 | 2399 | 0 | 879/35107 | 0/5436 | 0 |

Members' team records (sums): teammate hits 317, teammate bullet hits 1831, teammate collisions 10, shots held for the fire lane 3619, reports merged 1631309, drives fenced 341.
Engine's count of our bullets that hit one of our own members: 410.

Focus fire: per round, the share of our bullet damage that landed on the most-hit enemy (rounds where we did damage; ramming is not counted).

| Opponent team | Rounds | Focus fire |
|---|---|---|
| ustimaw.NightmareTeam 3.3 | 288 | 32.6% |
| **All** | 288 | 32.6% |

Data files written (any battle): hadur117/Hadur.data/health.hc

## Paired A/B: hadur117.HadurTeam 3.27tsp vs hadur117.HadurTeam 3.27bb

Each row pairs the candidate's and the baseline's battle against the same team at the same seed (BENCH-2). Score shares are mean ± 95% interval over seeds; positive is better for the candidate.

| Opponent team | Candidate share | Baseline share | Paired diff (pp) |
|---|---|---|---|
| ustimaw.NightmareTeam 3.3 | 56.5% ± 2.4 | 53.3% ± 2.6 | +3.1 ± 4.1 |
| **All** | 56.5% ± 2.4 | 53.3% ± 2.6 | +3.1 ± 4.1 |

Battles used per opponent (a failed battle drops its seed from the pairing):

| Opponent team | Candidate | Baseline | Paired seeds |
|---|---|---|---|
| ustimaw.NightmareTeam 3.3 | 24 of 24 | 24 of 24 | 24 |

Pooled over every opponent's pairs, the other measures (mean ± 95% interval, candidate minus baseline; shares in points, counts per battle):

| Measure | Candidate | Baseline | Paired diff |
|---|---|---|---|
| Rounds won | 81.9% ± 5.3 | 76.4% ± 5.5 | +5.6 ± 8.5 |
| Survival | 81.9% ± 5.3 | 76.4% ± 5.5 | +5.6 ± 8.5 |
| In-lane shots | 2.5% ± 0.2 | 2.7% ± 0.2 | -0.1 ± 0.3 |
| Focus fire | 32.6% ± 0.5 | 33.3% ± 0.7 | -0.7 ± 0.9 |
| Bullets on own members | 17.08 ± 1.86 | 19.00 ± 2.33 | -1.9 ± 3.1 |

## Team bench

hadur117.HadurTeam 3.27bb against each team in turn, 12 rounds a battle, 1200x1200.

Skipped turns: 2355 over 24 battles (98.1 per battle, most in one battle 162). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 24 battles (0.0 per battle, most in one battle 0).

| Opponent team | Battles | Score share | Rounds won | Survival | Faults | Skipped | LINK rejects | In-lane shots | Count < truth | Stray shelf files |
|---|---|---|---|---|---|---|---|---|---|---|
| ustimaw.NightmareTeam 3.3 | 24 | 53.3% | 220/288 | 76.4% | 0 | 2355 | 0 | 898/34110 | 0/5179 | 0 |
| **All** | 24 | 53.3% | 220/288 | 76.4% | 0 | 2355 | 0 | 898/34110 | 0/5179 | 0 |

Members' team records (sums): teammate hits 351, teammate bullet hits 1704, teammate collisions 4, shots held for the fire lane 3884, reports merged 1610834, drives fenced 581.
Engine's count of our bullets that hit one of our own members: 456.

Focus fire: per round, the share of our bullet damage that landed on the most-hit enemy (rounds where we did damage; ramming is not counted).

| Opponent team | Rounds | Focus fire |
|---|---|---|
| ustimaw.NightmareTeam 3.3 | 288 | 33.3% |
| **All** | 288 | 33.3% |

Data files written (any battle): hadur117/Hadur.data/health.hc
