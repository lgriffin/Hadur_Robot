# Team bench

hadur117.HadurTeam 3.27.1aa against each team in turn, 12 rounds a battle, 1200x1200.

robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 12. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 65 over 36 battles (1.8 per battle, most in one battle 5). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 36 battles (0.0 per battle, most in one battle 0).

| Opponent team | Battles | Score share | Rounds won | Survival | Faults | Skipped | LINK rejects | In-lane shots | Count < truth | Stray shelf files |
|---|---|---|---|---|---|---|---|---|---|---|
| jab.DiamondStealers 5 | 36 | 86.9% | 431/432 | 99.8% | 0 | 65 | 0 | 1984/80481 | 0/12575 | 0 |
| **All** | 36 | 86.9% | 431/432 | 99.8% | 0 | 65 | 0 | 1984/80481 | 0/12575 | 0 |

Members' team records (sums): teammate hits 627, teammate bullet hits 14830, teammate collisions 0, shots held for the fire lane 4855, reports merged 4697915, drives fenced 47.
Engine's count of our bullets that hit one of our own members: 912.

Focus fire: per round, the share of our bullet damage that landed on the most-hit enemy (rounds where we did damage; ramming is not counted).

| Opponent team | Rounds | Focus fire |
|---|---|---|
| jab.DiamondStealers 5 | 432 | 34.1% |
| **All** | 432 | 34.1% |

Data files written (any battle): hadur117\Hadur.data\health.hc

## Paired A/B: hadur117.HadurTeam 3.27.1aa vs hadur117.HadurTeam 3.27.1bb

Each row pairs the candidate's and the baseline's battle against the same team at the same seed (BENCH-2). Score shares are mean ± 95% interval over seeds; positive is better for the candidate.

| Opponent team | Candidate share | Baseline share | Paired diff (pp) |
|---|---|---|---|
| jab.DiamondStealers 5 | 86.9% ± 0.8 | 87.1% ± 0.7 | -0.2 ± 0.8 |
| **All** | 86.9% ± 0.8 | 87.1% ± 0.7 | -0.2 ± 0.8 |

Battles used per opponent (a failed battle drops its seed from the pairing):

| Opponent team | Candidate | Baseline | Paired seeds |
|---|---|---|---|
| jab.DiamondStealers 5 | 36 of 36 | 36 of 36 | 36 |

Pooled over every opponent's pairs, the other measures (mean ± 95% interval, candidate minus baseline; shares in points, counts per battle):

| Measure | Candidate | Baseline | Paired diff |
|---|---|---|---|
| Rounds won | 99.8% ± 0.5 | 99.8% ± 0.5 | +0.0 ± 0.0 |
| Survival | 99.8% ± 0.5 | 99.8% ± 0.5 | +0.0 ± 0.0 |
| In-lane shots | 2.5% ± 0.1 | 2.4% ± 0.1 | +0.1 ± 0.1 |
| Focus fire | 34.1% ± 0.4 | 34.0% ± 0.4 | +0.2 ± 0.4 |
| Bullets on own members | 25.33 ± 2.39 | 23.72 ± 1.73 | +1.6 ± 2.4 |

## Team bench

hadur117.HadurTeam 3.27.1bb against each team in turn, 12 rounds a battle, 1200x1200.

Skipped turns: 52 over 36 battles (1.4 per battle, most in one battle 4). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 36 battles (0.0 per battle, most in one battle 0).

| Opponent team | Battles | Score share | Rounds won | Survival | Faults | Skipped | LINK rejects | In-lane shots | Count < truth | Stray shelf files |
|---|---|---|---|---|---|---|---|---|---|---|
| jab.DiamondStealers 5 | 36 | 87.1% | 431/432 | 99.8% | 0 | 52 | 0 | 1913/79898 | 0/12606 | 0 |
| **All** | 36 | 87.1% | 431/432 | 99.8% | 0 | 52 | 0 | 1913/79898 | 0/12606 | 0 |

Members' team records (sums): teammate hits 602, teammate bullet hits 14610, teammate collisions 0, shots held for the fire lane 4823, reports merged 4669582, drives fenced 49.
Engine's count of our bullets that hit one of our own members: 854.

Focus fire: per round, the share of our bullet damage that landed on the most-hit enemy (rounds where we did damage; ramming is not counted).

| Opponent team | Rounds | Focus fire |
|---|---|---|
| jab.DiamondStealers 5 | 432 | 34.0% |
| **All** | 432 | 34.0% |

Data files written (any battle): hadur117\Hadur.data\health.hc
