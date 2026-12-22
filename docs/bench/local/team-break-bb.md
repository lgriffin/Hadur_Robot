# Team bench

hadur117.HadurTeam 3.27bb against each team in turn, 12 rounds a battle, 1200x1200.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 12. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 1956 over 24 battles (81.5 per battle, most in one battle 107). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 24 battles (0.0 per battle, most in one battle 0).

| Opponent team | Battles | Score share | Rounds won | Survival | Faults | Skipped | LINK rejects | In-lane shots | Count < truth | Stray shelf files |
|---|---|---|---|---|---|---|---|---|---|---|
| ags.polylunar.Polylunar 1.6 | 24 | 65.6% | 258/288 | 89.6% | 0 | 1956 | 0 | 1746/28242 | 0/6386 | 0 |
| **All** | 24 | 65.6% | 258/288 | 89.6% | 0 | 1956 | 0 | 1746/28242 | 0/6386 | 0 |

Members' team records (sums): teammate hits 566, teammate bullet hits 1371, teammate collisions 8, shots held for the fire lane 4858, reports merged 1567835, drives fenced 689.
Engine's count of our bullets that hit one of our own members: 733.

Focus fire: per round, the share of our bullet damage that landed on the most-hit enemy (rounds where we did damage; ramming is not counted).

| Opponent team | Rounds | Focus fire |
|---|---|---|
| ags.polylunar.Polylunar 1.6 | 288 | 32.6% |
| **All** | 288 | 32.6% |

Data files written (any battle): hadur117\Hadur.data\health.hc

## Paired A/B: hadur117.HadurTeam 3.27bb vs hadur117.HadurTeam 3.27nb

Each row pairs the candidate's and the baseline's battle against the same team at the same seed (BENCH-2). Score shares are mean ± 95% interval over seeds; positive is better for the candidate.

| Opponent team | Candidate share | Baseline share | Paired diff (pp) |
|---|---|---|---|
| ags.polylunar.Polylunar 1.6 | 65.6% ± 1.8 | 61.1% ± 1.7 | +4.5 ± 2.5 |
| **All** | 65.6% ± 1.8 | 61.1% ± 1.7 | +4.5 ± 2.5 |

Battles used per opponent (a failed battle drops its seed from the pairing):

| Opponent team | Candidate | Baseline | Paired seeds |
|---|---|---|---|
| ags.polylunar.Polylunar 1.6 | 24 of 24 | 24 of 24 | 24 |

Pooled over every opponent's pairs, the other measures (mean ± 95% interval, candidate minus baseline; shares in points, counts per battle):

| Measure | Candidate | Baseline | Paired diff |
|---|---|---|---|
| Rounds won | 89.6% ± 2.8 | 83.3% ± 5.6 | +6.2 ± 6.3 |
| Survival | 89.6% ± 2.8 | 83.3% ± 5.6 | +6.2 ± 6.3 |
| In-lane shots | 6.2% ± 0.4 | 6.1% ± 0.4 | +0.1 ± 0.5 |
| Focus fire | 32.6% ± 0.4 | 32.5% ± 0.5 | +0.1 ± 0.6 |
| Bullets on own members | 30.54 ± 2.20 | 31.25 ± 2.38 | -0.7 ± 3.0 |

## Team bench

hadur117.HadurTeam 3.27nb against each team in turn, 12 rounds a battle, 1200x1200.

Skipped turns: 1922 over 24 battles (80.1 per battle, most in one battle 129). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 24 battles (0.0 per battle, most in one battle 0).

| Opponent team | Battles | Score share | Rounds won | Survival | Faults | Skipped | LINK rejects | In-lane shots | Count < truth | Stray shelf files |
|---|---|---|---|---|---|---|---|---|---|---|
| ags.polylunar.Polylunar 1.6 | 24 | 61.1% | 240/288 | 83.3% | 0 | 1922 | 0 | 1697/27951 | 0/5996 | 0 |
| **All** | 24 | 61.1% | 240/288 | 83.3% | 0 | 1922 | 0 | 1697/27951 | 0/5996 | 0 |

Members' team records (sums): teammate hits 557, teammate bullet hits 1373, teammate collisions 14, shots held for the fire lane 5179, reports merged 1521378, drives fenced 715.
Engine's count of our bullets that hit one of our own members: 750.

Focus fire: per round, the share of our bullet damage that landed on the most-hit enemy (rounds where we did damage; ramming is not counted).

| Opponent team | Rounds | Focus fire |
|---|---|---|
| ags.polylunar.Polylunar 1.6 | 288 | 32.5% |
| **All** | 288 | 32.5% |

Data files written (any battle): hadur117\Hadur.data\health.hc
