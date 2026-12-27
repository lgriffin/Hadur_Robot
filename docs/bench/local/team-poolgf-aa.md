# Team bench

hadur117.HadurTeam 3.27.1aa against each team in turn, 12 rounds a battle, 1200x1200.

robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 12. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 91 over 36 battles (2.5 per battle, most in one battle 5). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 36 battles (0.0 per battle, most in one battle 0).

| Opponent team | Battles | Score share | Rounds won | Survival | Faults | Skipped | LINK rejects | In-lane shots | Count < truth | Stray shelf files |
|---|---|---|---|---|---|---|---|---|---|---|
| cz.libors.OgiTeam v1 | 36 | 48.1% | 79/432 | 18.3% | 0 | 91 | 0 | 451/106188 | 0/7729 | 0 |
| **All** | 36 | 48.1% | 79/432 | 18.3% | 0 | 91 | 0 | 451/106188 | 0/7729 | 0 |

Members' team records (sums): teammate hits 866, teammate bullet hits 11851, teammate collisions 4, shots held for the fire lane 10343, reports merged 5825136, drives fenced 139.
Engine's count of our bullets that hit one of our own members: 1063.

Focus fire: per round, the share of our bullet damage that landed on the most-hit enemy (rounds where we did damage; ramming is not counted).

| Opponent team | Rounds | Focus fire |
|---|---|---|
| cz.libors.OgiTeam v1 | 432 | 33.4% |
| **All** | 432 | 33.4% |

Data files written (any battle): hadur117\Hadur.data\health.hc

## Paired A/B: hadur117.HadurTeam 3.27.1aa vs hadur117.HadurTeam 3.27.1bb

Each row pairs the candidate's and the baseline's battle against the same team at the same seed (BENCH-2). Score shares are mean ± 95% interval over seeds; positive is better for the candidate.

| Opponent team | Candidate share | Baseline share | Paired diff (pp) |
|---|---|---|---|
| cz.libors.OgiTeam v1 | 48.1% ± 2.5 | 49.1% ± 2.2 | -0.9 ± 1.6 |
| **All** | 48.1% ± 2.5 | 49.1% ± 2.2 | -0.9 ± 1.6 |

Battles used per opponent (a failed battle drops its seed from the pairing):

| Opponent team | Candidate | Baseline | Paired seeds |
|---|---|---|---|
| cz.libors.OgiTeam v1 | 36 of 36 | 36 of 36 | 36 |

Pooled over every opponent's pairs, the other measures (mean ± 95% interval, candidate minus baseline; shares in points, counts per battle):

| Measure | Candidate | Baseline | Paired diff |
|---|---|---|---|
| Rounds won | 18.3% ± 3.9 | 18.5% ± 3.8 | -0.2 ± 2.7 |
| Survival | 18.3% ± 3.9 | 18.5% ± 3.8 | -0.2 ± 2.7 |
| In-lane shots | 0.4% ± 0.0 | 0.4% ± 0.1 | -0.0 ± 0.0 |
| Focus fire | 33.4% ± 0.8 | 32.8% ± 0.6 | +0.6 ± 0.8 |
| Bullets on own members | 29.53 ± 2.26 | 30.83 ± 2.35 | -1.3 ± 1.4 |

## Team bench

hadur117.HadurTeam 3.27.1bb against each team in turn, 12 rounds a battle, 1200x1200.

Skipped turns: 84 over 36 battles (2.3 per battle, most in one battle 5). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 36 battles (0.0 per battle, most in one battle 0).

| Opponent team | Battles | Score share | Rounds won | Survival | Faults | Skipped | LINK rejects | In-lane shots | Count < truth | Stray shelf files |
|---|---|---|---|---|---|---|---|---|---|---|
| cz.libors.OgiTeam v1 | 36 | 49.1% | 80/432 | 18.5% | 0 | 84 | 0 | 471/108141 | 0/7867 | 0 |
| **All** | 36 | 49.1% | 80/432 | 18.5% | 0 | 84 | 0 | 471/108141 | 0/7867 | 0 |

Members' team records (sums): teammate hits 909, teammate bullet hits 12242, teammate collisions 0, shots held for the fire lane 10496, reports merged 5931616, drives fenced 138.
Engine's count of our bullets that hit one of our own members: 1110.

Focus fire: per round, the share of our bullet damage that landed on the most-hit enemy (rounds where we did damage; ramming is not counted).

| Opponent team | Rounds | Focus fire |
|---|---|---|
| cz.libors.OgiTeam v1 | 432 | 32.8% |
| **All** | 432 | 32.8% |

Data files written (any battle): hadur117\Hadur.data\health.hc
