# Team bench

hadur117.HadurTeam 3.25.1mv against each team in turn, 12 rounds a battle, 1200x1200.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 12. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 966 over 64 battles (15.1 per battle, most in one battle 30). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 64 battles (0.0 per battle, most in one battle 0).

| Opponent team | Battles | Score share | Rounds won | Survival | Faults | Skipped | LINK rejects | In-lane shots | Count < truth | Stray shelf files |
|---|---|---|---|---|---|---|---|---|---|---|
| cz.libors.OgiTeam v1 | 8 | 46.7% | 20/96 | 20.8% | 0 | 181 | 0 | 98/23086 | 0/1678 | 0 |
| mn.CombatTeam 3.25.0 | 8 | 67.2% | 56/96 | 58.3% | 0 | 186 | 0 | 92/29990 | 0/2341 | 0 |
| cb.fire.FirestarterTeam 2.0 | 8 | 63.0% | 50/96 | 52.1% | 0 | 85 | 0 | 69/21183 | 0/2172 | 0 |
| abc.ShadowTeam 3.83 | 8 | 72.7% | 72/96 | 75.0% | 0 | 154 | 0 | 98/27411 | 0/2492 | 0 |
| rz.AlephTeam 0.34 | 8 | 68.9% | 70/96 | 72.9% | 0 | 144 | 0 | 96/24784 | 0/2386 | 0 |
| ustimaw.NightmareTeam 3.3 | 8 | 54.0% | 77/96 | 80.2% | 0 | 73 | 0 | 293/11990 | 0/1733 | 0 |
| florent.XSeries.Xmen 0.9 | 8 | 71.8% | 85/96 | 88.5% | 0 | 117 | 0 | 178/22533 | 0/2418 | 0 |
| ags.polylunar.Polylunar 1.6 | 8 | 60.0% | 78/96 | 81.3% | 0 | 26 | 0 | 540/9070 | 0/1965 | 0 |
| **All** | 64 | 63.0% | 508/768 | 66.1% | 0 | 966 | 0 | 1464/170047 | 0/17185 | 0 |

Members' team records (sums): teammate hits 1652, teammate bullet hits 19086, teammate collisions 4, shots held for the fire lane 14297, reports merged 8875747, drives fenced 454.
Engine's count of our bullets that hit one of our own members: 2022.

Focus fire: per round, the share of our bullet damage that landed on the most-hit enemy (rounds where we did damage; ramming is not counted).

| Opponent team | Rounds | Focus fire |
|---|---|---|
| cz.libors.OgiTeam v1 | 96 | 31.9% |
| mn.CombatTeam 3.25.0 | 96 | 30.9% |
| cb.fire.FirestarterTeam 2.0 | 96 | 33.4% |
| abc.ShadowTeam 3.83 | 96 | 30.7% |
| rz.AlephTeam 0.34 | 96 | 33.0% |
| ustimaw.NightmareTeam 3.3 | 96 | 32.0% |
| florent.XSeries.Xmen 0.9 | 96 | 33.3% |
| ags.polylunar.Polylunar 1.6 | 96 | 33.3% |
| **All** | 768 | 32.3% |

Data files written (any battle): abc\Shadow.data\Shadow.properties, hadur117\Hadur.data\health.hc

## Paired A/B: hadur117.HadurTeam 3.25.1mv vs hadur117.HadurTeam 3.25.1aa

Each row pairs the candidate's and the baseline's battle against the same team at the same seed (BENCH-2). Score shares are mean ± 95% interval over seeds; positive is better for the candidate.

| Opponent team | Candidate share | Baseline share | Paired diff (pp) |
|---|---|---|---|
| cz.libors.OgiTeam v1 | 46.7% ± 4.9 | 46.1% ± 5.5 | +0.7 ± 5.3 |
| mn.CombatTeam 3.25.0 | 67.2% ± 4.2 | 62.1% ± 3.0 | +5.1 ± 5.4 |
| cb.fire.FirestarterTeam 2.0 | 63.0% ± 5.1 | 63.7% ± 4.7 | -0.7 ± 7.6 |
| abc.ShadowTeam 3.83 | 72.7% ± 2.7 | 72.2% ± 4.1 | +0.4 ± 5.4 |
| rz.AlephTeam 0.34 | 68.9% ± 3.5 | 69.5% ± 4.5 | -0.6 ± 6.7 |
| ustimaw.NightmareTeam 3.3 | 54.0% ± 4.7 | 53.9% ± 3.9 | +0.1 ± 5.8 |
| florent.XSeries.Xmen 0.9 | 71.8% ± 4.3 | 75.5% ± 4.0 | -3.7 ± 5.9 |
| ags.polylunar.Polylunar 1.6 | 60.0% ± 4.0 | 58.2% ± 4.9 | +1.7 ± 7.4 |
| **All** | 63.0% ± 2.5 | 62.7% ± 2.6 | +0.4 ± 1.9 |

Battles used per opponent (a failed battle drops its seed from the pairing):

| Opponent team | Candidate | Baseline | Paired seeds |
|---|---|---|---|
| cz.libors.OgiTeam v1 | 8 of 8 | 8 of 8 | 8 |
| mn.CombatTeam 3.25.0 | 8 of 8 | 8 of 8 | 8 |
| cb.fire.FirestarterTeam 2.0 | 8 of 8 | 8 of 8 | 8 |
| abc.ShadowTeam 3.83 | 8 of 8 | 8 of 8 | 8 |
| rz.AlephTeam 0.34 | 8 of 8 | 8 of 8 | 8 |
| ustimaw.NightmareTeam 3.3 | 8 of 8 | 8 of 8 | 8 |
| florent.XSeries.Xmen 0.9 | 8 of 8 | 8 of 8 | 8 |
| ags.polylunar.Polylunar 1.6 | 8 of 8 | 8 of 8 | 8 |

Pooled over every opponent's pairs, the other measures (mean ± 95% interval, candidate minus baseline; shares in points, counts per battle):

| Measure | Candidate | Baseline | Paired diff |
|---|---|---|---|
| Rounds won | 66.1% ± 5.9 | 62.2% ± 6.3 | +3.9 ± 3.6 |
| Survival | 66.1% ± 5.9 | 62.2% ± 6.3 | +3.9 ± 3.6 |
| In-lane shots | 1.4% ± 0.5 | 1.4% ± 0.5 | -0.0 ± 0.2 |
| Focus fire | 32.3% ± 0.5 | 32.5% ± 0.5 | -0.2 ± 0.5 |
| Bullets on own members | 31.59 ± 1.97 | 27.50 ± 2.04 | +4.1 ± 2.1 |

## Team bench

hadur117.HadurTeam 3.25.1aa against each team in turn, 12 rounds a battle, 1200x1200.

Skipped turns: 1252 over 64 battles (19.6 per battle, most in one battle 44). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 64 battles (0.0 per battle, most in one battle 0).

| Opponent team | Battles | Score share | Rounds won | Survival | Faults | Skipped | LINK rejects | In-lane shots | Count < truth | Stray shelf files |
|---|---|---|---|---|---|---|---|---|---|---|
| cz.libors.OgiTeam v1 | 8 | 46.1% | 13/96 | 13.5% | 0 | 205 | 0 | 107/24293 | 0/1669 | 0 |
| mn.CombatTeam 3.25.0 | 8 | 62.1% | 45/96 | 46.9% | 0 | 306 | 0 | 80/28480 | 0/2189 | 0 |
| cb.fire.FirestarterTeam 2.0 | 8 | 63.7% | 49/96 | 51.0% | 0 | 91 | 0 | 53/21230 | 0/2192 | 0 |
| abc.ShadowTeam 3.83 | 8 | 72.2% | 66/96 | 68.8% | 0 | 203 | 0 | 129/26190 | 0/2481 | 0 |
| rz.AlephTeam 0.34 | 8 | 69.5% | 64/96 | 66.7% | 0 | 198 | 0 | 58/24806 | 0/2401 | 0 |
| ustimaw.NightmareTeam 3.3 | 8 | 53.9% | 78/96 | 81.3% | 0 | 84 | 0 | 271/11569 | 0/1723 | 0 |
| florent.XSeries.Xmen 0.9 | 8 | 75.5% | 86/96 | 89.6% | 0 | 123 | 0 | 199/22791 | 0/2531 | 0 |
| ags.polylunar.Polylunar 1.6 | 8 | 58.2% | 77/96 | 80.2% | 0 | 42 | 0 | 562/8995 | 0/1898 | 0 |
| **All** | 64 | 62.7% | 478/768 | 62.2% | 0 | 1252 | 0 | 1459/168354 | 0/17084 | 0 |

Members' team records (sums): teammate hits 1395, teammate bullet hits 19256, teammate collisions 2, shots held for the fire lane 14277, reports merged 8900148, drives fenced 404.
Engine's count of our bullets that hit one of our own members: 1760.

Focus fire: per round, the share of our bullet damage that landed on the most-hit enemy (rounds where we did damage; ramming is not counted).

| Opponent team | Rounds | Focus fire |
|---|---|---|
| cz.libors.OgiTeam v1 | 96 | 32.3% |
| mn.CombatTeam 3.25.0 | 96 | 31.3% |
| cb.fire.FirestarterTeam 2.0 | 96 | 33.7% |
| abc.ShadowTeam 3.83 | 96 | 30.9% |
| rz.AlephTeam 0.34 | 96 | 32.4% |
| ustimaw.NightmareTeam 3.3 | 96 | 32.7% |
| florent.XSeries.Xmen 0.9 | 96 | 33.1% |
| ags.polylunar.Polylunar 1.6 | 96 | 33.6% |
| **All** | 768 | 32.5% |

Data files written (any battle): abc\Shadow.data\Shadow.properties, hadur117\Hadur.data\health.hc
