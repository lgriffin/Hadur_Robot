# Team bench

hadur117.HadurTeam 3.27.2aa against each team in turn, 12 rounds a battle, 1200x1200.

robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 12. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 300 over 120 battles (2.5 per battle, most in one battle 6). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 120 battles (0.0 per battle, most in one battle 0).

| Opponent team | Battles | Score share | Rounds won | Survival | Faults | Skipped | LINK rejects | In-lane shots | Count < truth | Stray shelf files |
|---|---|---|---|---|---|---|---|---|---|---|
| rz.AlephTeam 0.34 | 120 | 70.6% | 999/1440 | 69.4% | 0 | 300 | 0 | 1253/378288 | 0/36575 | 0 |
| **All** | 120 | 70.6% | 999/1440 | 69.4% | 0 | 300 | 0 | 1253/378288 | 0/36575 | 0 |

Members' team records (sums): teammate hits 3218, teammate bullet hits 49250, teammate collisions 0, shots held for the fire lane 29520, reports merged 20084487, drives fenced 377.
Engine's count of our bullets that hit one of our own members: 3981.

Focus fire: per round, the share of our bullet damage that landed on the most-hit enemy (rounds where we did damage; ramming is not counted).

| Opponent team | Rounds | Focus fire |
|---|---|---|
| rz.AlephTeam 0.34 | 1440 | 33.0% |
| **All** | 1440 | 33.0% |

Data files written (any battle): hadur117\Hadur.data\health.hc

## Paired A/B: hadur117.HadurTeam 3.27.2aa vs hadur117.HadurTeam 3.27.2bb

Each row pairs the candidate's and the baseline's battle against the same team at the same seed (BENCH-2). Score shares are mean ± 95% interval over seeds; positive is better for the candidate.

| Opponent team | Candidate share | Baseline share | Paired diff (pp) |
|---|---|---|---|
| rz.AlephTeam 0.34 | 70.6% ± 0.8 | 69.8% ± 0.9 | +0.7 ± 1.1 |
| **All** | 70.6% ± 0.8 | 69.8% ± 0.9 | +0.7 ± 1.1 |

Battles used per opponent (a failed battle drops its seed from the pairing):

| Opponent team | Candidate | Baseline | Paired seeds |
|---|---|---|---|
| rz.AlephTeam 0.34 | 120 of 120 | 120 of 120 | 120 |

Pooled over every opponent's pairs, the other measures (mean ± 95% interval, candidate minus baseline; shares in points, counts per battle):

| Measure | Candidate | Baseline | Paired diff |
|---|---|---|---|
| Rounds won | 69.4% ± 2.3 | 67.9% ± 2.4 | +1.5 ± 3.1 |
| Survival | 69.4% ± 2.3 | 67.9% ± 2.4 | +1.5 ± 3.1 |
| In-lane shots | 0.3% ± 0.0 | 0.3% ± 0.0 | +0.0 ± 0.0 |
| Focus fire | 33.0% ± 0.3 | 32.8% ± 0.3 | +0.1 ± 0.4 |
| Bullets on own members | 33.18 ± 1.41 | 33.45 ± 1.37 | -0.3 ± 1.7 |

## Team bench

hadur117.HadurTeam 3.27.2bb against each team in turn, 12 rounds a battle, 1200x1200.

Skipped turns: 340 over 120 battles (2.8 per battle, most in one battle 7). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 120 battles (0.0 per battle, most in one battle 0).

| Opponent team | Battles | Score share | Rounds won | Survival | Faults | Skipped | LINK rejects | In-lane shots | Count < truth | Stray shelf files |
|---|---|---|---|---|---|---|---|---|---|---|
| rz.AlephTeam 0.34 | 120 | 69.8% | 978/1440 | 67.9% | 0 | 340 | 0 | 1250/387494 | 0/36294 | 0 |
| **All** | 120 | 69.8% | 978/1440 | 67.9% | 0 | 340 | 0 | 1250/387494 | 0/36294 | 0 |

Members' team records (sums): teammate hits 3303, teammate bullet hits 51959, teammate collisions 0, shots held for the fire lane 29592, reports merged 20449612, drives fenced 463.
Engine's count of our bullets that hit one of our own members: 4014.

Focus fire: per round, the share of our bullet damage that landed on the most-hit enemy (rounds where we did damage; ramming is not counted).

| Opponent team | Rounds | Focus fire |
|---|---|---|
| rz.AlephTeam 0.34 | 1440 | 32.8% |
| **All** | 1440 | 32.8% |

Data files written (any battle): hadur117\Hadur.data\health.hc
