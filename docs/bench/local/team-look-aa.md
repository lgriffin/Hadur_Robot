# Team bench

hadur117.HadurTeam 3.27.1aa against each team in turn, 12 rounds a battle, 1200x1200.

robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 12. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 451 over 180 battles (2.5 per battle, most in one battle 7). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 180 battles (0.0 per battle, most in one battle 0).

| Opponent team | Battles | Score share | Rounds won | Survival | Faults | Skipped | LINK rejects | In-lane shots | Count < truth | Stray shelf files |
|---|---|---|---|---|---|---|---|---|---|---|
| cz.libors.OgiTeam v1 | 36 | 49.2% | 86/432 | 19.9% | 0 | 71 | 0 | 495/106030 | 0/7878 | 0 |
| mn.CombatTeam 3.25.0 | 36 | 66.3% | 255/432 | 59.0% | 0 | 106 | 0 | 401/134617 | 0/10334 | 0 |
| cb.fire.FirestarterTeam 2.0 | 36 | 67.2% | 231/432 | 53.5% | 0 | 88 | 0 | 278/98584 | 0/10321 | 0 |
| abc.ShadowTeam 3.83 | 36 | 73.8% | 328/432 | 75.9% | 0 | 82 | 0 | 564/121236 | 0/11321 | 0 |
| rz.AlephTeam 0.34 | 36 | 68.9% | 280/432 | 64.8% | 0 | 104 | 0 | 390/116050 | 0/10791 | 0 |
| **All** | 180 | 65.1% | 1180/2160 | 54.6% | 0 | 451 | 0 | 2128/576517 | 0/50645 | 0 |

Members' team records (sums): teammate hits 4773, teammate bullet hits 71030, teammate collisions 6, shots held for the fire lane 45993, reports merged 30826205, drives fenced 1358.
Engine's count of our bullets that hit one of our own members: 5825.

Focus fire: per round, the share of our bullet damage that landed on the most-hit enemy (rounds where we did damage; ramming is not counted).

| Opponent team | Rounds | Focus fire |
|---|---|---|
| cz.libors.OgiTeam v1 | 432 | 32.9% |
| mn.CombatTeam 3.25.0 | 432 | 31.1% |
| cb.fire.FirestarterTeam 2.0 | 432 | 32.6% |
| abc.ShadowTeam 3.83 | 432 | 31.4% |
| rz.AlephTeam 0.34 | 432 | 32.7% |
| **All** | 2160 | 32.1% |

Data files written (any battle): abc\Shadow.data\Shadow.properties, hadur117\Hadur.data\health.hc

## Paired A/B: hadur117.HadurTeam 3.27.1aa vs hadur117.HadurTeam 3.27.1bb

Each row pairs the candidate's and the baseline's battle against the same team at the same seed (BENCH-2). Score shares are mean ± 95% interval over seeds; positive is better for the candidate.

| Opponent team | Candidate share | Baseline share | Paired diff (pp) |
|---|---|---|---|
| cz.libors.OgiTeam v1 | 49.2% ± 2.2 | 49.4% ± 2.4 | -0.2 ± 2.2 |
| mn.CombatTeam 3.25.0 | 66.3% ± 2.0 | 65.5% ± 1.8 | +0.8 ± 3.1 |
| cb.fire.FirestarterTeam 2.0 | 67.2% ± 2.3 | 65.2% ± 2.1 | +2.0 ± 2.9 |
| abc.ShadowTeam 3.83 | 73.8% ± 1.9 | 74.2% ± 1.3 | -0.4 ± 1.3 |
| rz.AlephTeam 0.34 | 68.9% ± 1.5 | 69.2% ± 1.5 | -0.2 ± 2.2 |
| **All** | 65.1% ± 1.5 | 64.7% ± 1.5 | +0.4 ± 1.0 |

Battles used per opponent (a failed battle drops its seed from the pairing):

| Opponent team | Candidate | Baseline | Paired seeds |
|---|---|---|---|
| cz.libors.OgiTeam v1 | 36 of 36 | 36 of 36 | 36 |
| mn.CombatTeam 3.25.0 | 36 of 36 | 36 of 36 | 36 |
| cb.fire.FirestarterTeam 2.0 | 36 of 36 | 36 of 36 | 36 |
| abc.ShadowTeam 3.83 | 36 of 36 | 36 of 36 | 36 |
| rz.AlephTeam 0.34 | 36 of 36 | 36 of 36 | 36 |

Pooled over every opponent's pairs, the other measures (mean ± 95% interval, candidate minus baseline; shares in points, counts per battle):

| Measure | Candidate | Baseline | Paired diff |
|---|---|---|---|
| Rounds won | 54.6% ± 3.5 | 54.3% ± 3.4 | +0.3 ± 2.5 |
| Survival | 54.6% ± 3.5 | 54.3% ± 3.4 | +0.3 ± 2.5 |
| In-lane shots | 0.4% ± 0.0 | 0.4% ± 0.0 | -0.0 ± 0.0 |
| Focus fire | 32.1% ± 0.3 | 32.2% ± 0.3 | -0.0 ± 0.3 |
| Bullets on own members | 32.36 ± 1.11 | 32.34 ± 1.07 | +0.0 ± 1.2 |

## Team bench

hadur117.HadurTeam 3.27.1bb against each team in turn, 12 rounds a battle, 1200x1200.

Skipped turns: 449 over 180 battles (2.5 per battle, most in one battle 7). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 180 battles (0.0 per battle, most in one battle 0).

| Opponent team | Battles | Score share | Rounds won | Survival | Faults | Skipped | LINK rejects | In-lane shots | Count < truth | Stray shelf files |
|---|---|---|---|---|---|---|---|---|---|---|
| cz.libors.OgiTeam v1 | 36 | 49.4% | 91/432 | 21.1% | 0 | 79 | 0 | 517/105721 | 0/7904 | 0 |
| mn.CombatTeam 3.25.0 | 36 | 65.5% | 242/432 | 56.0% | 0 | 120 | 0 | 348/133263 | 0/10251 | 0 |
| cb.fire.FirestarterTeam 2.0 | 36 | 65.2% | 215/432 | 49.8% | 0 | 80 | 0 | 307/100221 | 0/10085 | 0 |
| abc.ShadowTeam 3.83 | 36 | 74.2% | 333/432 | 77.1% | 0 | 77 | 0 | 569/121359 | 0/11354 | 0 |
| rz.AlephTeam 0.34 | 36 | 69.2% | 292/432 | 67.6% | 0 | 93 | 0 | 399/116092 | 0/10805 | 0 |
| **All** | 180 | 64.7% | 1173/2160 | 54.3% | 0 | 449 | 0 | 2140/576656 | 0/50399 | 0 |

Members' team records (sums): teammate hits 4778, teammate bullet hits 70738, teammate collisions 2, shots held for the fire lane 46121, reports merged 30738865, drives fenced 709.
Engine's count of our bullets that hit one of our own members: 5822.

Focus fire: per round, the share of our bullet damage that landed on the most-hit enemy (rounds where we did damage; ramming is not counted).

| Opponent team | Rounds | Focus fire |
|---|---|---|
| cz.libors.OgiTeam v1 | 432 | 32.9% |
| mn.CombatTeam 3.25.0 | 432 | 31.0% |
| cb.fire.FirestarterTeam 2.0 | 432 | 32.3% |
| abc.ShadowTeam 3.83 | 432 | 31.7% |
| rz.AlephTeam 0.34 | 432 | 32.9% |
| **All** | 2160 | 32.2% |

Data files written (any battle): abc\Shadow.data\Shadow.properties, hadur117\Hadur.data\health.hc
