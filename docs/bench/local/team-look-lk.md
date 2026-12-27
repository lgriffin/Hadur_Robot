# Team bench

hadur117.HadurTeam 3.27.1lk against each team in turn, 12 rounds a battle, 1200x1200.

robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 12. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 429 over 180 battles (2.4 per battle, most in one battle 6). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 180 battles (0.0 per battle, most in one battle 0).

| Opponent team | Battles | Score share | Rounds won | Survival | Faults | Skipped | LINK rejects | In-lane shots | Count < truth | Stray shelf files |
|---|---|---|---|---|---|---|---|---|---|---|
| cz.libors.OgiTeam v1 | 36 | 50.3% | 94/432 | 21.8% | 0 | 85 | 0 | 450/106377 | 0/8015 | 0 |
| mn.CombatTeam 3.25.0 | 36 | 69.6% | 269/432 | 62.3% | 0 | 104 | 0 | 418/133489 | 0/10812 | 0 |
| cb.fire.FirestarterTeam 2.0 | 36 | 65.0% | 222/432 | 51.4% | 0 | 72 | 0 | 276/96903 | 0/10054 | 0 |
| abc.ShadowTeam 3.83 | 36 | 73.7% | 337/432 | 78.0% | 0 | 78 | 0 | 485/116361 | 0/11299 | 0 |
| rz.AlephTeam 0.34 | 36 | 70.3% | 308/432 | 71.3% | 0 | 90 | 0 | 338/114396 | 0/10954 | 0 |
| **All** | 180 | 65.8% | 1230/2160 | 56.9% | 0 | 429 | 0 | 1967/567526 | 0/51134 | 0 |

Members' team records (sums): teammate hits 4489, teammate bullet hits 69459, teammate collisions 18, shots held for the fire lane 45317, reports merged 30428874, drives fenced 687.
Engine's count of our bullets that hit one of our own members: 5552.

Focus fire: per round, the share of our bullet damage that landed on the most-hit enemy (rounds where we did damage; ramming is not counted).

| Opponent team | Rounds | Focus fire |
|---|---|---|
| cz.libors.OgiTeam v1 | 432 | 32.2% |
| mn.CombatTeam 3.25.0 | 432 | 30.9% |
| cb.fire.FirestarterTeam 2.0 | 432 | 33.1% |
| abc.ShadowTeam 3.83 | 432 | 32.0% |
| rz.AlephTeam 0.34 | 432 | 32.8% |
| **All** | 2160 | 32.2% |

Data files written (any battle): abc\Shadow.data\Shadow.properties, hadur117\Hadur.data\health.hc

## Paired A/B: hadur117.HadurTeam 3.27.1lk vs hadur117.HadurTeam 3.27.1bb

Each row pairs the candidate's and the baseline's battle against the same team at the same seed (BENCH-2). Score shares are mean ± 95% interval over seeds; positive is better for the candidate.

| Opponent team | Candidate share | Baseline share | Paired diff (pp) |
|---|---|---|---|
| cz.libors.OgiTeam v1 | 50.3% ± 2.2 | 50.3% ± 2.3 | -0.0 ± 3.1 |
| mn.CombatTeam 3.25.0 | 69.6% ± 1.8 | 67.3% ± 1.9 | +2.3 ± 2.5 |
| cb.fire.FirestarterTeam 2.0 | 65.0% ± 1.8 | 64.8% ± 2.4 | +0.2 ± 3.0 |
| abc.ShadowTeam 3.83 | 73.7% ± 1.5 | 73.5% ± 1.5 | +0.2 ± 2.3 |
| rz.AlephTeam 0.34 | 70.3% ± 1.8 | 68.2% ± 1.3 | +2.1 ± 2.3 |
| **All** | 65.8% ± 1.4 | 64.8% ± 1.4 | +1.0 ± 1.1 |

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
| Rounds won | 56.9% ± 3.4 | 54.9% ± 3.3 | +2.1 ± 2.9 |
| Survival | 56.9% ± 3.4 | 54.9% ± 3.3 | +2.1 ± 2.9 |
| In-lane shots | 0.3% ± 0.0 | 0.4% ± 0.0 | -0.0 ± 0.0 |
| Focus fire | 32.2% ± 0.3 | 32.4% ± 0.3 | -0.2 ± 0.4 |
| Bullets on own members | 30.84 ± 1.05 | 32.10 ± 1.08 | -1.3 ± 1.4 |

## Team bench

hadur117.HadurTeam 3.27.1bb against each team in turn, 12 rounds a battle, 1200x1200.

Skipped turns: 440 over 180 battles (2.4 per battle, most in one battle 11). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 180 battles (0.0 per battle, most in one battle 0).

| Opponent team | Battles | Score share | Rounds won | Survival | Faults | Skipped | LINK rejects | In-lane shots | Count < truth | Stray shelf files |
|---|---|---|---|---|---|---|---|---|---|---|
| cz.libors.OgiTeam v1 | 36 | 50.3% | 100/432 | 23.1% | 0 | 88 | 0 | 488/106250 | 0/8007 | 0 |
| mn.CombatTeam 3.25.0 | 36 | 67.3% | 269/432 | 62.3% | 0 | 103 | 0 | 345/132514 | 0/10452 | 0 |
| cb.fire.FirestarterTeam 2.0 | 36 | 64.8% | 213/432 | 49.3% | 0 | 74 | 0 | 279/99539 | 0/10036 | 0 |
| abc.ShadowTeam 3.83 | 36 | 73.5% | 322/432 | 74.5% | 0 | 77 | 0 | 585/121760 | 0/11299 | 0 |
| rz.AlephTeam 0.34 | 36 | 68.2% | 281/432 | 65.0% | 0 | 98 | 0 | 358/115907 | 0/10694 | 0 |
| **All** | 180 | 64.8% | 1185/2160 | 54.9% | 0 | 440 | 0 | 2055/575970 | 0/50488 | 0 |

Members' team records (sums): teammate hits 4725, teammate bullet hits 70942, teammate collisions 0, shots held for the fire lane 46754, reports merged 30940009, drives fenced 781.
Engine's count of our bullets that hit one of our own members: 5778.

Focus fire: per round, the share of our bullet damage that landed on the most-hit enemy (rounds where we did damage; ramming is not counted).

| Opponent team | Rounds | Focus fire |
|---|---|---|
| cz.libors.OgiTeam v1 | 432 | 33.2% |
| mn.CombatTeam 3.25.0 | 432 | 31.4% |
| cb.fire.FirestarterTeam 2.0 | 432 | 32.6% |
| abc.ShadowTeam 3.83 | 432 | 31.6% |
| rz.AlephTeam 0.34 | 432 | 33.1% |
| **All** | 2160 | 32.4% |

Data files written (any battle): abc\Shadow.data\Shadow.properties, hadur117\Hadur.data\health.hc
