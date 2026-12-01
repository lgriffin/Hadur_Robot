# Team bench

hadur117.HadurTeam 3.25.1f4 against each team in turn, 12 rounds a battle, 1200x1200.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 12. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 814 over 64 battles (12.7 per battle, most in one battle 29). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 64 battles (0.0 per battle, most in one battle 0).

| Opponent team | Battles | Score share | Rounds won | Survival | Faults | Skipped | LINK rejects | In-lane shots | Count < truth | Stray shelf files |
|---|---|---|---|---|---|---|---|---|---|---|
| cz.libors.OgiTeam v1 | 8 | 47.3% | 20/96 | 20.8% | 0 | 138 | 0 | 82/22541 | 0/1700 | 0 |
| mn.CombatTeam 3.25.0 | 8 | 63.7% | 54/96 | 56.3% | 0 | 164 | 0 | 74/27775 | 0/2232 | 0 |
| cb.fire.FirestarterTeam 2.0 | 8 | 61.1% | 42/96 | 43.8% | 0 | 67 | 0 | 91/21491 | 0/2132 | 0 |
| abc.ShadowTeam 3.83 | 8 | 71.8% | 73/96 | 76.0% | 0 | 130 | 0 | 120/25018 | 0/2473 | 0 |
| rz.AlephTeam 0.34 | 8 | 65.7% | 58/96 | 60.4% | 0 | 129 | 0 | 78/24762 | 0/2340 | 0 |
| ustimaw.NightmareTeam 3.3 | 8 | 54.5% | 79/96 | 82.3% | 0 | 57 | 0 | 311/11690 | 0/1767 | 0 |
| florent.XSeries.Xmen 0.9 | 8 | 73.0% | 85/96 | 88.5% | 0 | 109 | 0 | 156/22379 | 0/2496 | 0 |
| ags.polylunar.Polylunar 1.6 | 8 | 48.3% | 56/96 | 58.3% | 0 | 20 | 0 | 456/7901 | 0/1613 | 0 |
| **All** | 64 | 60.7% | 467/768 | 60.8% | 0 | 814 | 0 | 1368/163557 | 0/16753 | 0 |

Members' team records (sums): teammate hits 1443, teammate bullet hits 18405, teammate collisions 2, shots held for the fire lane 17215, reports merged 8993256, drives fenced 595.
Engine's count of our bullets that hit one of our own members: 1809.

Focus fire: per round, the share of our bullet damage that landed on the most-hit enemy (rounds where we did damage; ramming is not counted).

| Opponent team | Rounds | Focus fire |
|---|---|---|
| cz.libors.OgiTeam v1 | 96 | 33.1% |
| mn.CombatTeam 3.25.0 | 96 | 31.6% |
| cb.fire.FirestarterTeam 2.0 | 96 | 33.7% |
| abc.ShadowTeam 3.83 | 96 | 32.6% |
| rz.AlephTeam 0.34 | 96 | 33.5% |
| ustimaw.NightmareTeam 3.3 | 96 | 32.7% |
| florent.XSeries.Xmen 0.9 | 96 | 33.1% |
| ags.polylunar.Polylunar 1.6 | 96 | 33.6% |
| **All** | 768 | 33.0% |

Data files written (any battle): abc\Shadow.data\Shadow.properties, hadur117\Hadur.data\health.hc

## Paired A/B: hadur117.HadurTeam 3.25.1f4 vs hadur117.HadurTeam 3.25.1aa

Each row pairs the candidate's and the baseline's battle against the same team at the same seed (BENCH-2). Score shares are mean ± 95% interval over seeds; positive is better for the candidate.

| Opponent team | Candidate share | Baseline share | Paired diff (pp) |
|---|---|---|---|
| cz.libors.OgiTeam v1 | 47.3% ± 7.2 | 44.0% ± 6.2 | +3.3 ± 6.3 |
| mn.CombatTeam 3.25.0 | 63.7% ± 3.8 | 60.1% ± 5.0 | +3.6 ± 2.0 |
| cb.fire.FirestarterTeam 2.0 | 61.1% ± 3.7 | 58.9% ± 6.5 | +2.1 ± 8.6 |
| abc.ShadowTeam 3.83 | 71.8% ± 3.5 | 68.2% ± 5.3 | +3.6 ± 6.7 |
| rz.AlephTeam 0.34 | 65.7% ± 2.2 | 61.2% ± 3.4 | +4.4 ± 4.1 |
| ustimaw.NightmareTeam 3.3 | 54.5% ± 4.1 | 59.8% ± 1.9 | -5.3 ± 5.0 |
| florent.XSeries.Xmen 0.9 | 73.0% ± 3.6 | 70.8% ± 4.8 | +2.1 ± 6.5 |
| ags.polylunar.Polylunar 1.6 | 48.3% ± 6.5 | 66.5% ± 2.1 | -18.2 ± 7.3 |
| **All** | 60.7% ± 2.7 | 61.2% ± 2.3 | -0.5 ± 2.5 |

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
| Rounds won | 60.8% ± 5.9 | 58.7% ± 7.3 | +2.1 ± 5.8 |
| Survival | 60.8% ± 5.9 | 58.7% ± 7.3 | +2.1 ± 5.8 |
| In-lane shots | 1.4% ± 0.5 | 1.3% ± 0.5 | +0.1 ± 0.2 |
| Focus fire | 33.0% ± 0.5 | 32.4% ± 0.4 | +0.6 ± 0.6 |
| Bullets on own members | 28.27 ± 1.85 | 26.02 ± 1.69 | +2.3 ± 2.2 |

## Team bench

hadur117.HadurTeam 3.25.1aa against each team in turn, 12 rounds a battle, 1200x1200.

Skipped turns: 1798 over 64 battles (28.1 per battle, most in one battle 56). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 64 battles (0.0 per battle, most in one battle 0).

| Opponent team | Battles | Score share | Rounds won | Survival | Faults | Skipped | LINK rejects | In-lane shots | Count < truth | Stray shelf files |
|---|---|---|---|---|---|---|---|---|---|---|
| cz.libors.OgiTeam v1 | 8 | 44.0% | 15/96 | 15.6% | 0 | 273 | 0 | 81/21220 | 0/1559 | 0 |
| mn.CombatTeam 3.25.0 | 8 | 60.1% | 44/96 | 45.8% | 0 | 377 | 0 | 69/28283 | 0/2071 | 0 |
| cb.fire.FirestarterTeam 2.0 | 8 | 58.9% | 35/96 | 36.5% | 0 | 186 | 0 | 25/20723 | 0/2040 | 0 |
| abc.ShadowTeam 3.83 | 8 | 68.2% | 62/96 | 64.6% | 0 | 290 | 0 | 89/25899 | 0/2322 | 0 |
| rz.AlephTeam 0.34 | 8 | 61.2% | 40/96 | 41.7% | 0 | 302 | 0 | 69/26799 | 0/2171 | 0 |
| ustimaw.NightmareTeam 3.3 | 8 | 59.8% | 83/96 | 86.5% | 0 | 138 | 0 | 252/12152 | 0/1880 | 0 |
| florent.XSeries.Xmen 0.9 | 8 | 70.8% | 80/96 | 83.3% | 0 | 162 | 0 | 166/22052 | 39/2374 | 0 |
| ags.polylunar.Polylunar 1.6 | 8 | 66.5% | 92/96 | 95.8% | 0 | 70 | 0 | 556/9512 | 0/2123 | 0 |
| **All** | 64 | 61.2% | 451/768 | 58.7% | 0 | 1798 | 0 | 1307/166640 | 39/16540 | 0 |

Members' team records (sums): teammate hits 1324, teammate bullet hits 17621, teammate collisions 8, shots held for the fire lane 12843, reports merged 8310194, drives fenced 615.
Engine's count of our bullets that hit one of our own members: 1665.

Focus fire: per round, the share of our bullet damage that landed on the most-hit enemy (rounds where we did damage; ramming is not counted).

| Opponent team | Rounds | Focus fire |
|---|---|---|
| cz.libors.OgiTeam v1 | 96 | 31.8% |
| mn.CombatTeam 3.25.0 | 96 | 31.4% |
| cb.fire.FirestarterTeam 2.0 | 96 | 32.6% |
| abc.ShadowTeam 3.83 | 96 | 31.7% |
| rz.AlephTeam 0.34 | 96 | 32.4% |
| ustimaw.NightmareTeam 3.3 | 96 | 32.7% |
| florent.XSeries.Xmen 0.9 | 96 | 33.3% |
| ags.polylunar.Polylunar 1.6 | 96 | 33.4% |
| **All** | 768 | 32.4% |

Data files written (any battle): abc\Shadow.data\Shadow.properties, hadur117\Hadur.data\health.hc
