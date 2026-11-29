# Team bench

hadur117.HadurTeam 3.25.1fd against each team in turn, 12 rounds a battle, 1200x1200.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 12. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 1162 over 64 battles (18.2 per battle, most in one battle 36). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 64 battles (0.0 per battle, most in one battle 0).

| Opponent team | Battles | Score share | Rounds won | Survival | Faults | Skipped | LINK rejects | In-lane shots | Count < truth | Stray shelf files |
|---|---|---|---|---|---|---|---|---|---|---|
| cz.libors.OgiTeam v1 | 8 | 47.4% | 16/96 | 16.7% | 0 | 201 | 0 | 99/23749 | 0/1707 | 0 |
| mn.CombatTeam 3.25.0 | 8 | 66.3% | 56/96 | 58.3% | 0 | 245 | 0 | 74/28227 | 0/2300 | 0 |
| cb.fire.FirestarterTeam 2.0 | 8 | 65.1% | 49/96 | 51.0% | 0 | 92 | 0 | 53/21238 | 0/2247 | 0 |
| abc.ShadowTeam 3.83 | 8 | 72.6% | 72/96 | 75.0% | 0 | 186 | 0 | 133/25878 | 0/2469 | 0 |
| rz.AlephTeam 0.34 | 8 | 67.7% | 60/96 | 62.5% | 0 | 202 | 0 | 79/26608 | 0/2359 | 0 |
| ustimaw.NightmareTeam 3.3 | 8 | 55.2% | 81/96 | 84.4% | 0 | 84 | 0 | 303/11694 | 0/1773 | 0 |
| florent.XSeries.Xmen 0.9 | 8 | 78.8% | 91/96 | 94.8% | 0 | 116 | 0 | 240/23082 | 0/2635 | 0 |
| ags.polylunar.Polylunar 1.6 | 8 | 61.7% | 78/96 | 81.3% | 0 | 36 | 0 | 486/9077 | 0/2012 | 0 |
| **All** | 64 | 64.4% | 503/768 | 65.5% | 0 | 1162 | 0 | 1467/169553 | 0/17502 | 0 |

Members' team records (sums): teammate hits 1334, teammate bullet hits 19315, teammate collisions 8, shots held for the fire lane 14446, reports merged 8971896, drives fenced 445.
Engine's count of our bullets that hit one of our own members: 1722.

Focus fire: per round, the share of our bullet damage that landed on the most-hit enemy (rounds where we did damage; ramming is not counted).

| Opponent team | Rounds | Focus fire |
|---|---|---|
| cz.libors.OgiTeam v1 | 96 | 32.9% |
| mn.CombatTeam 3.25.0 | 96 | 31.1% |
| cb.fire.FirestarterTeam 2.0 | 96 | 32.6% |
| abc.ShadowTeam 3.83 | 96 | 31.9% |
| rz.AlephTeam 0.34 | 96 | 31.8% |
| ustimaw.NightmareTeam 3.3 | 96 | 33.2% |
| florent.XSeries.Xmen 0.9 | 96 | 33.1% |
| ags.polylunar.Polylunar 1.6 | 96 | 33.5% |
| **All** | 768 | 32.5% |

Data files written (any battle): abc\Shadow.data\Shadow.properties, hadur117\Hadur.data\health.hc

## Paired A/B: hadur117.HadurTeam 3.25.1fd vs hadur117.HadurTeam 3.25.1aa

Each row pairs the candidate's and the baseline's battle against the same team at the same seed (BENCH-2). Score shares are mean ± 95% interval over seeds; positive is better for the candidate.

| Opponent team | Candidate share | Baseline share | Paired diff (pp) |
|---|---|---|---|
| cz.libors.OgiTeam v1 | 47.4% ± 3.0 | 45.2% ± 3.4 | +2.3 ± 3.4 |
| mn.CombatTeam 3.25.0 | 66.3% ± 3.6 | 61.5% ± 3.8 | +4.8 ± 6.0 |
| cb.fire.FirestarterTeam 2.0 | 65.1% ± 6.3 | 58.9% ± 4.4 | +6.2 ± 9.2 |
| abc.ShadowTeam 3.83 | 72.6% ± 3.6 | 73.6% ± 2.9 | -1.0 ± 4.3 |
| rz.AlephTeam 0.34 | 67.7% ± 4.2 | 66.7% ± 2.7 | +1.0 ± 6.0 |
| ustimaw.NightmareTeam 3.3 | 55.2% ± 3.3 | 60.9% ± 4.4 | -5.7 ± 3.0 |
| florent.XSeries.Xmen 0.9 | 78.8% ± 2.7 | 71.6% ± 4.0 | +7.2 ± 3.8 |
| ags.polylunar.Polylunar 1.6 | 61.7% ± 3.6 | 66.3% ± 2.2 | -4.5 ± 4.1 |
| **All** | 64.4% ± 2.6 | 63.1% ± 2.3 | +1.3 ± 1.9 |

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
| Rounds won | 65.5% ± 6.5 | 61.8% ± 7.1 | +3.6 ± 4.6 |
| Survival | 65.5% ± 6.5 | 61.8% ± 7.1 | +3.6 ± 4.6 |
| In-lane shots | 1.3% ± 0.4 | 1.3% ± 0.5 | +0.1 ± 0.1 |
| Focus fire | 32.5% ± 0.5 | 32.1% ± 0.5 | +0.5 ± 0.6 |
| Bullets on own members | 26.91 ± 1.49 | 26.03 ± 1.81 | +0.9 ± 2.1 |

## Team bench

hadur117.HadurTeam 3.25.1aa against each team in turn, 12 rounds a battle, 1200x1200.

Skipped turns: 1740 over 64 battles (27.2 per battle, most in one battle 66). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 64 battles (0.0 per battle, most in one battle 0).

| Opponent team | Battles | Score share | Rounds won | Survival | Faults | Skipped | LINK rejects | In-lane shots | Count < truth | Stray shelf files |
|---|---|---|---|---|---|---|---|---|---|---|
| cz.libors.OgiTeam v1 | 8 | 45.2% | 12/96 | 12.5% | 0 | 288 | 0 | 85/22267 | 0/1607 | 0 |
| mn.CombatTeam 3.25.0 | 8 | 61.5% | 43/96 | 44.8% | 0 | 367 | 0 | 93/30331 | 0/2132 | 0 |
| cb.fire.FirestarterTeam 2.0 | 8 | 58.9% | 38/96 | 39.6% | 0 | 161 | 0 | 42/19758 | 0/2023 | 0 |
| abc.ShadowTeam 3.83 | 8 | 73.6% | 73/96 | 76.0% | 0 | 231 | 0 | 103/26529 | 0/2477 | 0 |
| rz.AlephTeam 0.34 | 8 | 66.7% | 55/96 | 57.3% | 0 | 289 | 0 | 66/25646 | 0/2295 | 0 |
| ustimaw.NightmareTeam 3.3 | 8 | 60.9% | 84/96 | 87.5% | 0 | 121 | 0 | 275/11900 | 0/1925 | 0 |
| florent.XSeries.Xmen 0.9 | 8 | 71.6% | 79/96 | 82.3% | 0 | 209 | 0 | 189/24054 | 0/2392 | 0 |
| ags.polylunar.Polylunar 1.6 | 8 | 66.3% | 91/96 | 94.8% | 0 | 74 | 0 | 537/9483 | 0/2108 | 0 |
| **All** | 64 | 63.1% | 475/768 | 61.8% | 0 | 1740 | 0 | 1390/169968 | 0/16959 | 0 |

Members' team records (sums): teammate hits 1307, teammate bullet hits 19097, teammate collisions 2, shots held for the fire lane 13309, reports merged 8461719, drives fenced 407.
Engine's count of our bullets that hit one of our own members: 1666.

Focus fire: per round, the share of our bullet damage that landed on the most-hit enemy (rounds where we did damage; ramming is not counted).

| Opponent team | Rounds | Focus fire |
|---|---|---|
| cz.libors.OgiTeam v1 | 96 | 32.5% |
| mn.CombatTeam 3.25.0 | 96 | 29.8% |
| cb.fire.FirestarterTeam 2.0 | 96 | 33.4% |
| abc.ShadowTeam 3.83 | 96 | 31.7% |
| rz.AlephTeam 0.34 | 96 | 31.6% |
| ustimaw.NightmareTeam 3.3 | 96 | 32.0% |
| florent.XSeries.Xmen 0.9 | 96 | 32.5% |
| ags.polylunar.Polylunar 1.6 | 96 | 33.0% |
| **All** | 768 | 32.1% |

Data files written (any battle): abc\Shadow.data\Shadow.properties, hadur117\Hadur.data\health.hc
