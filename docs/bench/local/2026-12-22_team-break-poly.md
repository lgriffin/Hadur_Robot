# Team bench

hadur117.HadurTeam 3.26bk against each team in turn, 24 rounds a battle, 1200x1200.

robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: Intel(R) Xeon(R) Processor @ 2.80GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 2642 over 24 battles (110.1 per battle, most in one battle 156). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 24 battles (0.0 per battle, most in one battle 0).

| Opponent team | Battles | Score share | Rounds won | Survival | Faults | Skipped | LINK rejects | In-lane shots | Count < truth | Stray shelf files |
|---|---|---|---|---|---|---|---|---|---|---|
| ags.polylunar.Polylunar 1.6 | 24 | 66.7% | 518/576 | 89.9% | 0 | 2642 | 0 | 3398/57419 | 0/13060 | 0 |
| **All** | 24 | 66.7% | 518/576 | 89.9% | 0 | 2642 | 0 | 3398/57419 | 0/13060 | 0 |

Members' team records (sums): teammate hits 1176, teammate bullet hits 2947, teammate collisions 16, shots held for the fire lane 10470, reports merged 3234980, drives fenced 1127.
Engine's count of our bullets that hit one of our own members: 1556.

Focus fire: per round, the share of our bullet damage that landed on the most-hit enemy (rounds where we did damage; ramming is not counted).

| Opponent team | Rounds | Focus fire |
|---|---|---|
| ags.polylunar.Polylunar 1.6 | 576 | 33.1% |
| **All** | 576 | 33.1% |

Data files written (any battle): hadur117/Hadur.data/health.hc

## Paired A/B: hadur117.HadurTeam 3.26bk vs hadur117.HadurTeam 3.26bb

Each row pairs the candidate's and the baseline's battle against the same team at the same seed (BENCH-2). Score shares are mean ± 95% interval over seeds; positive is better for the candidate.

| Opponent team | Candidate share | Baseline share | Paired diff (pp) |
|---|---|---|---|
| ags.polylunar.Polylunar 1.6 | 66.7% ± 1.3 | 62.8% ± 1.3 | +3.8 ± 1.7 |
| **All** | 66.7% ± 1.3 | 62.8% ± 1.3 | +3.8 ± 1.7 |

Battles used per opponent (a failed battle drops its seed from the pairing):

| Opponent team | Candidate | Baseline | Paired seeds |
|---|---|---|---|
| ags.polylunar.Polylunar 1.6 | 24 of 24 | 24 of 24 | 24 |

Pooled over every opponent's pairs, the other measures (mean ± 95% interval, candidate minus baseline; shares in points, counts per battle):

| Measure | Candidate | Baseline | Paired diff |
|---|---|---|---|
| Rounds won | 89.9% ± 2.7 | 85.6% ± 2.9 | +4.3 ± 3.7 |
| Survival | 89.9% ± 2.7 | 85.6% ± 2.9 | +4.3 ± 3.7 |
| In-lane shots | 5.9% ± 0.2 | 6.0% ± 0.3 | -0.1 ± 0.4 |
| Focus fire | 33.1% ± 0.3 | 32.9% ± 0.3 | +0.2 ± 0.5 |
| Bullets on own members | 64.83 ± 4.23 | 61.50 ± 3.28 | +3.3 ± 5.9 |

## Team bench

hadur117.HadurTeam 3.26bb against each team in turn, 24 rounds a battle, 1200x1200.

Skipped turns: 2540 over 24 battles (105.8 per battle, most in one battle 148). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 24 battles (0.0 per battle, most in one battle 0).

| Opponent team | Battles | Score share | Rounds won | Survival | Faults | Skipped | LINK rejects | In-lane shots | Count < truth | Stray shelf files |
|---|---|---|---|---|---|---|---|---|---|---|
| ags.polylunar.Polylunar 1.6 | 24 | 62.8% | 493/576 | 85.6% | 0 | 2540 | 0 | 3394/56718 | 0/12276 | 0 |
| **All** | 24 | 62.8% | 493/576 | 85.6% | 0 | 2540 | 0 | 3394/56718 | 0/12276 | 0 |

Members' team records (sums): teammate hits 1092, teammate bullet hits 2747, teammate collisions 7, shots held for the fire lane 9907, reports merged 3100581, drives fenced 790.
Engine's count of our bullets that hit one of our own members: 1476.

Focus fire: per round, the share of our bullet damage that landed on the most-hit enemy (rounds where we did damage; ramming is not counted).

| Opponent team | Rounds | Focus fire |
|---|---|---|
| ags.polylunar.Polylunar 1.6 | 576 | 32.9% |
| **All** | 576 | 32.9% |

Data files written (any battle): hadur117/Hadur.data/health.hc
