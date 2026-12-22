# Team bench

hadur117.HadurTeam 3.27nk against each team in turn, 12 rounds a battle, 1200x1200.

robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: Intel(R) Xeon(R) Processor @ 2.80GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 2410 over 24 battles (100.4 per battle, most in one battle 169). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 24 battles (0.0 per battle, most in one battle 0).

| Opponent team | Battles | Score share | Rounds won | Survival | Faults | Skipped | LINK rejects | In-lane shots | Count < truth | Stray shelf files |
|---|---|---|---|---|---|---|---|---|---|---|
| ustimaw.NightmareTeam 3.3 | 24 | 58.2% | 245/288 | 85.1% | 0 | 2410 | 0 | 894/35423 | 0/5614 | 0 |
| **All** | 24 | 58.2% | 245/288 | 85.1% | 0 | 2410 | 0 | 894/35423 | 0/5614 | 0 |

Members' team records (sums): teammate hits 369, teammate bullet hits 1909, teammate collisions 6, shots held for the fire lane 4025, reports merged 1718948, drives fenced 634.
Engine's count of our bullets that hit one of our own members: 474.

Focus fire: per round, the share of our bullet damage that landed on the most-hit enemy (rounds where we did damage; ramming is not counted).

| Opponent team | Rounds | Focus fire |
|---|---|---|
| ustimaw.NightmareTeam 3.3 | 288 | 33.3% |
| **All** | 288 | 33.3% |

Data files written (any battle): hadur117/Hadur.data/health.hc

## Paired A/B: hadur117.HadurTeam 3.27nk vs hadur117.HadurTeam 3.27bb

Each row pairs the candidate's and the baseline's battle against the same team at the same seed (BENCH-2). Score shares are mean ± 95% interval over seeds; positive is better for the candidate.

| Opponent team | Candidate share | Baseline share | Paired diff (pp) |
|---|---|---|---|
| ustimaw.NightmareTeam 3.3 | 58.2% ± 2.1 | 57.3% ± 2.3 | +0.9 ± 3.1 |
| **All** | 58.2% ± 2.1 | 57.3% ± 2.3 | +0.9 ± 3.1 |

Battles used per opponent (a failed battle drops its seed from the pairing):

| Opponent team | Candidate | Baseline | Paired seeds |
|---|---|---|---|
| ustimaw.NightmareTeam 3.3 | 24 of 24 | 24 of 24 | 24 |

Pooled over every opponent's pairs, the other measures (mean ± 95% interval, candidate minus baseline; shares in points, counts per battle):

| Measure | Candidate | Baseline | Paired diff |
|---|---|---|---|
| Rounds won | 85.1% ± 5.0 | 86.1% ± 4.9 | -1.0 ± 7.2 |
| Survival | 85.1% ± 5.0 | 86.1% ± 4.9 | -1.0 ± 7.2 |
| In-lane shots | 2.5% ± 0.3 | 2.3% ± 0.3 | +0.3 ± 0.4 |
| Focus fire | 33.3% ± 0.9 | 32.9% ± 0.6 | +0.4 ± 1.1 |
| Bullets on own members | 19.75 ± 1.62 | 20.08 ± 1.63 | -0.3 ± 2.4 |

## Team bench

hadur117.HadurTeam 3.27bb against each team in turn, 12 rounds a battle, 1200x1200.

Skipped turns: 2399 over 24 battles (100.0 per battle, most in one battle 145). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 24 battles (0.0 per battle, most in one battle 0).

| Opponent team | Battles | Score share | Rounds won | Survival | Faults | Skipped | LINK rejects | In-lane shots | Count < truth | Stray shelf files |
|---|---|---|---|---|---|---|---|---|---|---|
| ustimaw.NightmareTeam 3.3 | 24 | 57.3% | 248/288 | 86.1% | 0 | 2399 | 0 | 817/36028 | 0/5523 | 0 |
| **All** | 24 | 57.3% | 248/288 | 86.1% | 0 | 2399 | 0 | 817/36028 | 0/5523 | 0 |

Members' team records (sums): teammate hits 384, teammate bullet hits 1903, teammate collisions 6, shots held for the fire lane 3806, reports merged 1667565, drives fenced 358.
Engine's count of our bullets that hit one of our own members: 482.

Focus fire: per round, the share of our bullet damage that landed on the most-hit enemy (rounds where we did damage; ramming is not counted).

| Opponent team | Rounds | Focus fire |
|---|---|---|
| ustimaw.NightmareTeam 3.3 | 288 | 32.9% |
| **All** | 288 | 32.9% |

Data files written (any battle): hadur117/Hadur.data/health.hc
