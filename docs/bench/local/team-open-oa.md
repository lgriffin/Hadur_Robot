# Team bench

hadur117.HadurTeam 3.27.2oa against each team in turn, 12 rounds a battle, 1200x1200.

robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 12. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 353 over 120 battles (2.9 per battle, most in one battle 6). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 120 battles (0.0 per battle, most in one battle 0).

| Opponent team | Battles | Score share | Rounds won | Survival | Faults | Skipped | LINK rejects | In-lane shots | Count < truth | Stray shelf files |
|---|---|---|---|---|---|---|---|---|---|---|
| rz.AlephTeam 0.34 | 120 | 70.4% | 985/1440 | 68.4% | 0 | 353 | 0 | 1182/367792 | 0/36281 | 0 |
| **All** | 120 | 70.4% | 985/1440 | 68.4% | 0 | 353 | 0 | 1182/367792 | 0/36281 | 0 |

Members' team records (sums): teammate hits 3130, teammate bullet hits 49007, teammate collisions 0, shots held for the fire lane 28479, reports merged 19772918, drives fenced 528.
Engine's count of our bullets that hit one of our own members: 3920.

Focus fire: per round, the share of our bullet damage that landed on the most-hit enemy (rounds where we did damage; ramming is not counted).

| Opponent team | Rounds | Focus fire |
|---|---|---|
| rz.AlephTeam 0.34 | 1440 | 32.8% |
| **All** | 1440 | 32.8% |

Data files written (any battle): hadur117\Hadur.data\health.hc

## Paired A/B: hadur117.HadurTeam 3.27.2oa vs hadur117.HadurTeam 3.27.2bb

Each row pairs the candidate's and the baseline's battle against the same team at the same seed (BENCH-2). Score shares are mean ± 95% interval over seeds; positive is better for the candidate.

| Opponent team | Candidate share | Baseline share | Paired diff (pp) |
|---|---|---|---|
| rz.AlephTeam 0.34 | 70.4% ± 0.9 | 70.4% ± 0.9 | +0.1 ± 1.2 |
| **All** | 70.4% ± 0.9 | 70.4% ± 0.9 | +0.1 ± 1.2 |

Battles used per opponent (a failed battle drops its seed from the pairing):

| Opponent team | Candidate | Baseline | Paired seeds |
|---|---|---|---|
| rz.AlephTeam 0.34 | 120 of 120 | 120 of 120 | 120 |

Pooled over every opponent's pairs, the other measures (mean ± 95% interval, candidate minus baseline; shares in points, counts per battle):

| Measure | Candidate | Baseline | Paired diff |
|---|---|---|---|
| Rounds won | 68.4% ± 2.5 | 69.5% ± 2.4 | -1.1 ± 3.4 |
| Survival | 68.4% ± 2.5 | 69.5% ± 2.4 | -1.1 ± 3.4 |
| In-lane shots | 0.3% ± 0.0 | 0.3% ± 0.0 | +0.0 ± 0.0 |
| Focus fire | 32.8% ± 0.3 | 32.8% ± 0.3 | +0.0 ± 0.4 |
| Bullets on own members | 32.67 ± 1.48 | 33.42 ± 1.40 | -0.8 ± 1.9 |

## Team bench

hadur117.HadurTeam 3.27.2bb against each team in turn, 12 rounds a battle, 1200x1200.

Skipped turns: 345 over 120 battles (2.9 per battle, most in one battle 6). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 120 battles (0.0 per battle, most in one battle 0).

| Opponent team | Battles | Score share | Rounds won | Survival | Faults | Skipped | LINK rejects | In-lane shots | Count < truth | Stray shelf files |
|---|---|---|---|---|---|---|---|---|---|---|
| rz.AlephTeam 0.34 | 120 | 70.4% | 1001/1440 | 69.5% | 0 | 345 | 0 | 1222/384854 | 0/36511 | 0 |
| **All** | 120 | 70.4% | 1001/1440 | 69.5% | 0 | 345 | 0 | 1222/384854 | 0/36511 | 0 |

Members' team records (sums): teammate hits 3273, teammate bullet hits 51531, teammate collisions 0, shots held for the fire lane 29387, reports merged 20409491, drives fenced 509.
Engine's count of our bullets that hit one of our own members: 4010.

Focus fire: per round, the share of our bullet damage that landed on the most-hit enemy (rounds where we did damage; ramming is not counted).

| Opponent team | Rounds | Focus fire |
|---|---|---|
| rz.AlephTeam 0.34 | 1440 | 32.8% |
| **All** | 1440 | 32.8% |

Data files written (any battle): hadur117\Hadur.data\health.hc
