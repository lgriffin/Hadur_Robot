# Team bench

hadur117.HadurTeam 3.27.1ca against each team in turn, 12 rounds a battle, 1200x1200.

robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 12. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 896 over 288 battles (3.1 per battle, most in one battle 14). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 288 battles (0.0 per battle, most in one battle 0).

| Opponent team | Battles | Score share | Rounds won | Survival | Faults | Skipped | LINK rejects | In-lane shots | Count < truth | Stray shelf files |
|---|---|---|---|---|---|---|---|---|---|---|
| cz.libors.OgiTeam v1 | 48 | 49.3% | 114/576 | 19.8% | 0 | 140 | 0 | 583/139436 | 0/10498 | 0 |
| mn.CombatTeam 3.25.0 | 48 | 67.0% | 341/576 | 59.2% | 0 | 168 | 0 | 482/179493 | 0/13912 | 0 |
| cb.fire.FirestarterTeam 2.0 | 48 | 65.7% | 294/576 | 51.0% | 0 | 143 | 0 | 373/131262 | 0/13480 | 0 |
| abc.ShadowTeam 3.83 | 48 | 73.7% | 430/576 | 74.7% | 0 | 157 | 0 | 806/160105 | 0/15065 | 0 |
| rz.AlephTeam 0.34 | 48 | 70.1% | 390/576 | 67.7% | 0 | 170 | 0 | 460/153986 | 0/14574 | 0 |
| florent.XSeries.Xmen 0.9 | 48 | 77.7% | 521/576 | 90.5% | 0 | 118 | 0 | 1392/135490 | 0/15530 | 0 |
| **All** | 288 | 67.2% | 2090/3456 | 60.5% | 0 | 896 | 0 | 4096/899772 | 0/83059 | 0 |

Members' team records (sums): teammate hits 7337, teammate bullet hits 115080, teammate collisions 4, shots held for the fire lane 70614, reports merged 48414222, drives fenced 1045.
Engine's count of our bullets that hit one of our own members: 9011.

Focus fire: per round, the share of our bullet damage that landed on the most-hit enemy (rounds where we did damage; ramming is not counted).

| Opponent team | Rounds | Focus fire |
|---|---|---|
| cz.libors.OgiTeam v1 | 576 | 32.6% |
| mn.CombatTeam 3.25.0 | 576 | 30.7% |
| cb.fire.FirestarterTeam 2.0 | 576 | 32.6% |
| abc.ShadowTeam 3.83 | 576 | 32.0% |
| rz.AlephTeam 0.34 | 576 | 33.2% |
| florent.XSeries.Xmen 0.9 | 576 | 33.7% |
| **All** | 3456 | 32.5% |

Data files written (any battle): abc\Shadow.data\Shadow.properties, hadur117\Hadur.data\health.hc

## Paired A/B: hadur117.HadurTeam 3.27.1ca vs hadur117.HadurTeam 3.27.1bb

Each row pairs the candidate's and the baseline's battle against the same team at the same seed (BENCH-2). Score shares are mean ± 95% interval over seeds; positive is better for the candidate.

| Opponent team | Candidate share | Baseline share | Paired diff (pp) |
|---|---|---|---|
| cz.libors.OgiTeam v1 | 49.3% ± 2.3 | 49.1% ± 1.9 | +0.2 ± 3.5 |
| mn.CombatTeam 3.25.0 | 67.0% ± 1.4 | 66.3% ± 1.5 | +0.7 ± 2.1 |
| cb.fire.FirestarterTeam 2.0 | 65.7% ± 1.6 | 63.7% ± 1.6 | +1.9 ± 2.5 |
| abc.ShadowTeam 3.83 | 73.7% ± 1.3 | 73.4% ± 1.3 | +0.3 ± 1.9 |
| rz.AlephTeam 0.34 | 70.1% ± 1.4 | 68.2% ± 1.6 | +1.9 ± 2.0 |
| florent.XSeries.Xmen 0.9 | 77.7% ± 1.2 | 75.6% ± 1.4 | +2.0 ± 1.6 |
| **All** | 67.2% ± 1.2 | 66.1% ± 1.2 | +1.2 ± 0.9 |

Battles used per opponent (a failed battle drops its seed from the pairing):

| Opponent team | Candidate | Baseline | Paired seeds |
|---|---|---|---|
| cz.libors.OgiTeam v1 | 48 of 48 | 48 of 48 | 48 |
| mn.CombatTeam 3.25.0 | 48 of 48 | 48 of 48 | 48 |
| cb.fire.FirestarterTeam 2.0 | 48 of 48 | 48 of 48 | 48 |
| abc.ShadowTeam 3.83 | 48 of 48 | 48 of 48 | 48 |
| rz.AlephTeam 0.34 | 48 of 48 | 48 of 48 | 48 |
| florent.XSeries.Xmen 0.9 | 48 of 48 | 48 of 48 | 48 |

Pooled over every opponent's pairs, the other measures (mean ± 95% interval, candidate minus baseline; shares in points, counts per battle):

| Measure | Candidate | Baseline | Paired diff |
|---|---|---|---|
| Rounds won | 60.5% ± 2.9 | 59.0% ± 2.9 | +1.4 ± 2.2 |
| Survival | 60.5% ± 2.9 | 59.0% ± 2.9 | +1.4 ± 2.2 |
| In-lane shots | 0.5% ± 0.0 | 0.4% ± 0.0 | +0.0 ± 0.0 |
| Focus fire | 32.5% ± 0.2 | 32.2% ± 0.2 | +0.3 ± 0.3 |
| Bullets on own members | 31.29 ± 0.88 | 29.63 ± 0.80 | +1.7 ± 1.2 |

## Team bench

hadur117.HadurTeam 3.27.1bb against each team in turn, 12 rounds a battle, 1200x1200.

Skipped turns: 868 over 288 battles (3.0 per battle, most in one battle 8). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 288 battles (0.0 per battle, most in one battle 0).

| Opponent team | Battles | Score share | Rounds won | Survival | Faults | Skipped | LINK rejects | In-lane shots | Count < truth | Stray shelf files |
|---|---|---|---|---|---|---|---|---|---|---|
| cz.libors.OgiTeam v1 | 48 | 49.1% | 116/576 | 20.1% | 0 | 123 | 0 | 586/140151 | 0/10463 | 0 |
| mn.CombatTeam 3.25.0 | 48 | 66.3% | 339/576 | 58.9% | 0 | 157 | 0 | 502/175673 | 0/13828 | 0 |
| cb.fire.FirestarterTeam 2.0 | 48 | 63.7% | 273/576 | 47.4% | 0 | 136 | 0 | 333/130873 | 0/13215 | 0 |
| abc.ShadowTeam 3.83 | 48 | 73.4% | 441/576 | 76.6% | 0 | 143 | 0 | 708/156742 | 0/15044 | 0 |
| rz.AlephTeam 0.34 | 48 | 68.2% | 371/576 | 64.4% | 0 | 170 | 0 | 449/153741 | 0/14288 | 0 |
| florent.XSeries.Xmen 0.9 | 48 | 75.6% | 500/576 | 86.8% | 0 | 139 | 0 | 1209/135786 | 0/15230 | 0 |
| **All** | 288 | 66.1% | 2040/3456 | 59.0% | 0 | 868 | 0 | 3787/892966 | 0/82068 | 0 |

Members' team records (sums): teammate hits 6843, teammate bullet hits 110954, teammate collisions 4, shots held for the fire lane 69828, reports merged 47696675, drives fenced 970.
Engine's count of our bullets that hit one of our own members: 8533.

Focus fire: per round, the share of our bullet damage that landed on the most-hit enemy (rounds where we did damage; ramming is not counted).

| Opponent team | Rounds | Focus fire |
|---|---|---|
| cz.libors.OgiTeam v1 | 576 | 32.3% |
| mn.CombatTeam 3.25.0 | 576 | 30.9% |
| cb.fire.FirestarterTeam 2.0 | 576 | 32.6% |
| abc.ShadowTeam 3.83 | 576 | 32.0% |
| rz.AlephTeam 0.34 | 576 | 32.2% |
| florent.XSeries.Xmen 0.9 | 576 | 33.3% |
| **All** | 3456 | 32.2% |

Data files written (any battle): abc\Shadow.data\Shadow.properties, hadur117\Hadur.data\health.hc
