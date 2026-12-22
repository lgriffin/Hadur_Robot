# Team bench

hadur117.HadurTeam 3.27aa against each team in turn, 12 rounds a battle, 1200x1200.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 12. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 1925 over 24 battles (80.2 per battle, most in one battle 132). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 24 battles (0.0 per battle, most in one battle 0).

| Opponent team | Battles | Score share | Rounds won | Survival | Faults | Skipped | LINK rejects | In-lane shots | Count < truth | Stray shelf files |
|---|---|---|---|---|---|---|---|---|---|---|
| ags.polylunar.Polylunar 1.6 | 24 | 65.9% | 253/288 | 87.8% | 0 | 1925 | 0 | 1723/27984 | 0/6432 | 0 |
| **All** | 24 | 65.9% | 253/288 | 87.8% | 0 | 1925 | 0 | 1723/27984 | 0/6432 | 0 |

Members' team records (sums): teammate hits 574, teammate bullet hits 1374, teammate collisions 8, shots held for the fire lane 4951, reports merged 1583942, drives fenced 573.
Engine's count of our bullets that hit one of our own members: 770.

Focus fire: per round, the share of our bullet damage that landed on the most-hit enemy (rounds where we did damage; ramming is not counted).

| Opponent team | Rounds | Focus fire |
|---|---|---|
| ags.polylunar.Polylunar 1.6 | 288 | 32.5% |
| **All** | 288 | 32.5% |

Data files written (any battle): hadur117\Hadur.data\health.hc

## Paired A/B: hadur117.HadurTeam 3.27aa vs hadur117.HadurTeam 3.27nb

Each row pairs the candidate's and the baseline's battle against the same team at the same seed (BENCH-2). Score shares are mean ± 95% interval over seeds; positive is better for the candidate.

| Opponent team | Candidate share | Baseline share | Paired diff (pp) |
|---|---|---|---|
| ags.polylunar.Polylunar 1.6 | 65.9% ± 2.3 | 60.0% ± 2.2 | +5.9 ± 3.3 |
| **All** | 65.9% ± 2.3 | 60.0% ± 2.2 | +5.9 ± 3.3 |

Battles used per opponent (a failed battle drops its seed from the pairing):

| Opponent team | Candidate | Baseline | Paired seeds |
|---|---|---|---|
| ags.polylunar.Polylunar 1.6 | 24 of 24 | 24 of 24 | 24 |

Pooled over every opponent's pairs, the other measures (mean ± 95% interval, candidate minus baseline; shares in points, counts per battle):

| Measure | Candidate | Baseline | Paired diff |
|---|---|---|---|
| Rounds won | 87.8% ± 4.8 | 82.3% ± 4.4 | +5.6 ± 6.9 |
| Survival | 87.8% ± 4.8 | 82.3% ± 4.4 | +5.6 ± 6.9 |
| In-lane shots | 6.2% ± 0.3 | 5.8% ± 0.4 | +0.4 ± 0.5 |
| Focus fire | 32.5% ± 0.6 | 32.8% ± 0.5 | -0.3 ± 0.8 |
| Bullets on own members | 32.08 ± 3.06 | 31.00 ± 2.29 | +1.1 ± 3.7 |

## Team bench

hadur117.HadurTeam 3.27nb against each team in turn, 12 rounds a battle, 1200x1200.

Skipped turns: 2118 over 24 battles (88.3 per battle, most in one battle 175). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 24 battles (0.0 per battle, most in one battle 0).

| Opponent team | Battles | Score share | Rounds won | Survival | Faults | Skipped | LINK rejects | In-lane shots | Count < truth | Stray shelf files |
|---|---|---|---|---|---|---|---|---|---|---|
| ags.polylunar.Polylunar 1.6 | 24 | 60.0% | 237/288 | 82.3% | 0 | 2118 | 0 | 1602/27806 | 0/5884 | 0 |
| **All** | 24 | 60.0% | 237/288 | 82.3% | 0 | 2118 | 0 | 1602/27806 | 0/5884 | 0 |

Members' team records (sums): teammate hits 545, teammate bullet hits 1392, teammate collisions 6, shots held for the fire lane 4730, reports merged 1500936, drives fenced 344.
Engine's count of our bullets that hit one of our own members: 744.

Focus fire: per round, the share of our bullet damage that landed on the most-hit enemy (rounds where we did damage; ramming is not counted).

| Opponent team | Rounds | Focus fire |
|---|---|---|
| ags.polylunar.Polylunar 1.6 | 288 | 32.8% |
| **All** | 288 | 32.8% |

Data files written (any battle): hadur117\Hadur.data\health.hc
