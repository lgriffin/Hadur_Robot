# Team bench

hadur117.HadurTeam 3.27.1pg against each team in turn, 12 rounds a battle, 1200x1200.

robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 12. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 104 over 36 battles (2.9 per battle, most in one battle 5). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 36 battles (0.0 per battle, most in one battle 0).

| Opponent team | Battles | Score share | Rounds won | Survival | Faults | Skipped | LINK rejects | In-lane shots | Count < truth | Stray shelf files |
|---|---|---|---|---|---|---|---|---|---|---|
| cz.libors.OgiTeam v1 | 36 | 54.1% | 105/432 | 24.3% | 0 | 104 | 0 | 382/113026 | 0/8525 | 0 |
| **All** | 36 | 54.1% | 105/432 | 24.3% | 0 | 104 | 0 | 382/113026 | 0/8525 | 0 |

Members' team records (sums): teammate hits 919, teammate bullet hits 12712, teammate collisions 0, shots held for the fire lane 11190, reports merged 6188356, drives fenced 158.
Engine's count of our bullets that hit one of our own members: 1112.

Focus fire: per round, the share of our bullet damage that landed on the most-hit enemy (rounds where we did damage; ramming is not counted).

| Opponent team | Rounds | Focus fire |
|---|---|---|
| cz.libors.OgiTeam v1 | 432 | 31.3% |
| **All** | 432 | 31.3% |

Data files written (any battle): hadur117\Hadur.data\health.hc

## Paired A/B: hadur117.HadurTeam 3.27.1pg vs hadur117.HadurTeam 3.27.1bb

Each row pairs the candidate's and the baseline's battle against the same team at the same seed (BENCH-2). Score shares are mean ± 95% interval over seeds; positive is better for the candidate.

| Opponent team | Candidate share | Baseline share | Paired diff (pp) |
|---|---|---|---|
| cz.libors.OgiTeam v1 | 54.1% ± 2.6 | 48.9% ± 2.4 | +5.2 ± 3.7 |
| **All** | 54.1% ± 2.6 | 48.9% ± 2.4 | +5.2 ± 3.7 |

Battles used per opponent (a failed battle drops its seed from the pairing):

| Opponent team | Candidate | Baseline | Paired seeds |
|---|---|---|---|
| cz.libors.OgiTeam v1 | 36 of 36 | 36 of 36 | 36 |

Pooled over every opponent's pairs, the other measures (mean ± 95% interval, candidate minus baseline; shares in points, counts per battle):

| Measure | Candidate | Baseline | Paired diff |
|---|---|---|---|
| Rounds won | 24.3% ± 4.5 | 19.7% ± 3.7 | +4.6 ± 5.7 |
| Survival | 24.3% ± 4.5 | 19.7% ± 3.7 | +4.6 ± 5.7 |
| In-lane shots | 0.3% ± 0.0 | 0.4% ± 0.0 | -0.1 ± 0.1 |
| Focus fire | 31.3% ± 0.6 | 33.0% ± 0.7 | -1.8 ± 0.9 |
| Bullets on own members | 30.89 ± 2.92 | 29.64 ± 2.16 | +1.3 ± 3.9 |

## Team bench

hadur117.HadurTeam 3.27.1bb against each team in turn, 12 rounds a battle, 1200x1200.

Skipped turns: 88 over 36 battles (2.4 per battle, most in one battle 6). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 36 battles (0.0 per battle, most in one battle 0).

| Opponent team | Battles | Score share | Rounds won | Survival | Faults | Skipped | LINK rejects | In-lane shots | Count < truth | Stray shelf files |
|---|---|---|---|---|---|---|---|---|---|---|
| cz.libors.OgiTeam v1 | 36 | 48.9% | 85/432 | 19.7% | 0 | 88 | 0 | 454/107054 | 0/7838 | 0 |
| **All** | 36 | 48.9% | 85/432 | 19.7% | 0 | 88 | 0 | 454/107054 | 0/7838 | 0 |

Members' team records (sums): teammate hits 867, teammate bullet hits 12084, teammate collisions 0, shots held for the fire lane 10446, reports merged 5870848, drives fenced 160.
Engine's count of our bullets that hit one of our own members: 1067.

Focus fire: per round, the share of our bullet damage that landed on the most-hit enemy (rounds where we did damage; ramming is not counted).

| Opponent team | Rounds | Focus fire |
|---|---|---|
| cz.libors.OgiTeam v1 | 432 | 33.0% |
| **All** | 432 | 33.0% |

Data files written (any battle): hadur117\Hadur.data\health.hc
