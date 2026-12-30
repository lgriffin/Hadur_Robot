# Team bench

hadur117.HadurTeam 3.27.1td against each team in turn, 12 rounds a battle, 1200x1200.

robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 12. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 62 over 36 battles (1.7 per battle, most in one battle 4). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 36 battles (0.0 per battle, most in one battle 0).

| Opponent team | Battles | Score share | Rounds won | Survival | Faults | Skipped | LINK rejects | In-lane shots | Count < truth | Stray shelf files |
|---|---|---|---|---|---|---|---|---|---|---|
| jab.DiamondStealers 5 | 36 | 87.2% | 431/432 | 99.8% | 0 | 62 | 0 | 2262/77767 | 0/12595 | 0 |
| **All** | 36 | 87.2% | 431/432 | 99.8% | 0 | 62 | 0 | 2262/77767 | 0/12595 | 0 |

Members' team records (sums): teammate hits 648, teammate bullet hits 13547, teammate collisions 0, shots held for the fire lane 5368, reports merged 4581744, drives fenced 63.
Engine's count of our bullets that hit one of our own members: 902.

Focus fire: per round, the share of our bullet damage that landed on the most-hit enemy (rounds where we did damage; ramming is not counted).

| Opponent team | Rounds | Focus fire |
|---|---|---|
| jab.DiamondStealers 5 | 432 | 34.1% |
| **All** | 432 | 34.1% |

Data files written (any battle): hadur117\Hadur.data\health.hc

## Paired A/B: hadur117.HadurTeam 3.27.1td vs hadur117.HadurTeam 3.27.1bb

Each row pairs the candidate's and the baseline's battle against the same team at the same seed (BENCH-2). Score shares are mean ± 95% interval over seeds; positive is better for the candidate.

| Opponent team | Candidate share | Baseline share | Paired diff (pp) |
|---|---|---|---|
| jab.DiamondStealers 5 | 87.2% ± 0.7 | 86.9% ± 0.7 | +0.2 ± 1.0 |
| **All** | 87.2% ± 0.7 | 86.9% ± 0.7 | +0.2 ± 1.0 |

Battles used per opponent (a failed battle drops its seed from the pairing):

| Opponent team | Candidate | Baseline | Paired seeds |
|---|---|---|---|
| jab.DiamondStealers 5 | 36 of 36 | 36 of 36 | 36 |

Pooled over every opponent's pairs, the other measures (mean ± 95% interval, candidate minus baseline; shares in points, counts per battle):

| Measure | Candidate | Baseline | Paired diff |
|---|---|---|---|
| Rounds won | 99.8% ± 0.5 | 100.0% ± 0.0 | -0.2 ± 0.5 |
| Survival | 99.8% ± 0.5 | 100.0% ± 0.0 | -0.2 ± 0.5 |
| In-lane shots | 2.9% ± 0.1 | 2.5% ± 0.1 | +0.4 ± 0.2 |
| Focus fire | 34.1% ± 0.5 | 34.1% ± 0.5 | +0.0 ± 0.6 |
| Bullets on own members | 25.06 ± 1.95 | 24.11 ± 2.00 | +0.9 ± 3.1 |

## Team bench

hadur117.HadurTeam 3.27.1bb against each team in turn, 12 rounds a battle, 1200x1200.

Skipped turns: 51 over 36 battles (1.4 per battle, most in one battle 4). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 36 battles (0.0 per battle, most in one battle 0).

| Opponent team | Battles | Score share | Rounds won | Survival | Faults | Skipped | LINK rejects | In-lane shots | Count < truth | Stray shelf files |
|---|---|---|---|---|---|---|---|---|---|---|
| jab.DiamondStealers 5 | 36 | 86.9% | 432/432 | 100.0% | 0 | 51 | 0 | 2000/80950 | 0/12599 | 0 |
| **All** | 36 | 86.9% | 432/432 | 100.0% | 0 | 51 | 0 | 2000/80950 | 0/12599 | 0 |

Members' team records (sums): teammate hits 609, teammate bullet hits 15027, teammate collisions 0, shots held for the fire lane 4889, reports merged 4725264, drives fenced 52.
Engine's count of our bullets that hit one of our own members: 868.

Focus fire: per round, the share of our bullet damage that landed on the most-hit enemy (rounds where we did damage; ramming is not counted).

| Opponent team | Rounds | Focus fire |
|---|---|---|
| jab.DiamondStealers 5 | 432 | 34.1% |
| **All** | 432 | 34.1% |

Data files written (any battle): hadur117\Hadur.data\health.hc
