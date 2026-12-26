# Team bench

hadur117.HadurTeam 3.27.1aa against each team in turn, 12 rounds a battle, 1200x1200.

robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 12. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 887 over 288 battles (3.1 per battle, most in one battle 8). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 288 battles (0.0 per battle, most in one battle 0).

| Opponent team | Battles | Score share | Rounds won | Survival | Faults | Skipped | LINK rejects | In-lane shots | Count < truth | Stray shelf files |
|---|---|---|---|---|---|---|---|---|---|---|
| cz.libors.OgiTeam v1 | 48 | 50.8% | 122/576 | 21.2% | 0 | 134 | 0 | 620/141320 | 0/10777 | 0 |
| mn.CombatTeam 3.25.0 | 48 | 65.9% | 318/576 | 55.2% | 0 | 169 | 0 | 555/177223 | 0/13780 | 0 |
| cb.fire.FirestarterTeam 2.0 | 48 | 63.2% | 277/576 | 48.1% | 0 | 141 | 0 | 318/126348 | 0/13083 | 0 |
| abc.ShadowTeam 3.83 | 48 | 72.2% | 427/576 | 74.1% | 0 | 137 | 0 | 690/158188 | 0/14868 | 0 |
| rz.AlephTeam 0.34 | 48 | 66.7% | 361/576 | 62.7% | 0 | 169 | 0 | 492/151098 | 0/14036 | 0 |
| florent.XSeries.Xmen 0.9 | 48 | 76.2% | 509/576 | 88.4% | 0 | 137 | 0 | 1096/134984 | 21/15303 | 0 |
| **All** | 288 | 65.8% | 2014/3456 | 58.3% | 0 | 887 | 0 | 3771/889161 | 21/81847 | 0 |

Members' team records (sums): teammate hits 6799, teammate bullet hits 111475, teammate collisions 4, shots held for the fire lane 69983, reports merged 47570751, drives fenced 1080.
Engine's count of our bullets that hit one of our own members: 8461.

Focus fire: per round, the share of our bullet damage that landed on the most-hit enemy (rounds where we did damage; ramming is not counted).

| Opponent team | Rounds | Focus fire |
|---|---|---|
| cz.libors.OgiTeam v1 | 576 | 32.2% |
| mn.CombatTeam 3.25.0 | 576 | 31.0% |
| cb.fire.FirestarterTeam 2.0 | 576 | 32.9% |
| abc.ShadowTeam 3.83 | 576 | 31.8% |
| rz.AlephTeam 0.34 | 576 | 32.6% |
| florent.XSeries.Xmen 0.9 | 576 | 33.4% |
| **All** | 3456 | 32.3% |

Data files written (any battle): abc\Shadow.data\Shadow.properties, hadur117\Hadur.data\health.hc

## Paired A/B: hadur117.HadurTeam 3.27.1aa vs hadur117.HadurTeam 3.27.1bb

Each row pairs the candidate's and the baseline's battle against the same team at the same seed (BENCH-2). Score shares are mean ± 95% interval over seeds; positive is better for the candidate.

| Opponent team | Candidate share | Baseline share | Paired diff (pp) |
|---|---|---|---|
| cz.libors.OgiTeam v1 | 50.8% ± 2.2 | 50.8% ± 2.2 | -0.0 ± 2.2 |
| mn.CombatTeam 3.25.0 | 65.9% ± 1.5 | 67.0% ± 1.6 | -1.2 ± 1.9 |
| cb.fire.FirestarterTeam 2.0 | 63.2% ± 1.5 | 63.0% ± 1.5 | +0.2 ± 2.1 |
| abc.ShadowTeam 3.83 | 72.2% ± 1.4 | 73.3% ± 1.3 | -1.0 ± 1.2 |
| rz.AlephTeam 0.34 | 66.7% ± 1.4 | 68.0% ± 1.5 | -1.2 ± 1.9 |
| florent.XSeries.Xmen 0.9 | 76.2% ± 1.2 | 76.7% ± 1.1 | -0.5 ± 1.0 |
| **All** | 65.8% ± 1.1 | 66.5% ± 1.1 | -0.6 ± 0.7 |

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
| Rounds won | 58.3% ± 2.8 | 59.3% ± 2.9 | -1.0 ± 1.7 |
| Survival | 58.3% ± 2.8 | 59.3% ± 2.9 | -1.0 ± 1.7 |
| In-lane shots | 0.4% ± 0.0 | 0.4% ± 0.0 | -0.0 ± 0.0 |
| Focus fire | 32.3% ± 0.2 | 32.3% ± 0.2 | +0.1 ± 0.2 |
| Bullets on own members | 29.38 ± 0.87 | 29.38 ± 0.87 | +0.0 ± 0.9 |

## Team bench

hadur117.HadurTeam 3.27.1bb against each team in turn, 12 rounds a battle, 1200x1200.

Skipped turns: 850 over 288 battles (3.0 per battle, most in one battle 8). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 288 battles (0.0 per battle, most in one battle 0).

| Opponent team | Battles | Score share | Rounds won | Survival | Faults | Skipped | LINK rejects | In-lane shots | Count < truth | Stray shelf files |
|---|---|---|---|---|---|---|---|---|---|---|
| cz.libors.OgiTeam v1 | 48 | 50.8% | 122/576 | 21.2% | 0 | 134 | 0 | 575/143357 | 0/10803 | 0 |
| mn.CombatTeam 3.25.0 | 48 | 67.0% | 339/576 | 58.9% | 0 | 168 | 0 | 506/177780 | 0/13927 | 0 |
| cb.fire.FirestarterTeam 2.0 | 48 | 63.0% | 260/576 | 45.1% | 0 | 118 | 0 | 356/132345 | 0/13084 | 0 |
| abc.ShadowTeam 3.83 | 48 | 73.3% | 444/576 | 77.1% | 0 | 151 | 0 | 642/157917 | 0/15032 | 0 |
| rz.AlephTeam 0.34 | 48 | 68.0% | 371/576 | 64.4% | 0 | 156 | 0 | 470/152634 | 0/14241 | 0 |
| florent.XSeries.Xmen 0.9 | 48 | 76.7% | 514/576 | 89.2% | 0 | 123 | 0 | 1256/135861 | 0/15424 | 0 |
| **All** | 288 | 66.5% | 2050/3456 | 59.3% | 0 | 850 | 0 | 3805/899894 | 0/82511 | 0 |

Members' team records (sums): teammate hits 6817, teammate bullet hits 112927, teammate collisions 6, shots held for the fire lane 69772, reports merged 48149443, drives fenced 1095.
Engine's count of our bullets that hit one of our own members: 8460.

Focus fire: per round, the share of our bullet damage that landed on the most-hit enemy (rounds where we did damage; ramming is not counted).

| Opponent team | Rounds | Focus fire |
|---|---|---|
| cz.libors.OgiTeam v1 | 576 | 32.5% |
| mn.CombatTeam 3.25.0 | 576 | 31.0% |
| cb.fire.FirestarterTeam 2.0 | 576 | 32.2% |
| abc.ShadowTeam 3.83 | 576 | 32.1% |
| rz.AlephTeam 0.34 | 576 | 32.5% |
| florent.XSeries.Xmen 0.9 | 576 | 33.4% |
| **All** | 3456 | 32.3% |

Data files written (any battle): abc\Shadow.data\Shadow.properties, hadur117\Hadur.data\health.hc
