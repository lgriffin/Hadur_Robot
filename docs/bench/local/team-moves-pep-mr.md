# Team bench

hadur117.HadurTeam 3.25.1mr against each team in turn, 12 rounds a battle, 1200x1200.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 12. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 1682 over 64 battles (26.3 per battle, most in one battle 51). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 64 battles (0.0 per battle, most in one battle 0).

| Opponent team | Battles | Score share | Rounds won | Survival | Faults | Skipped | LINK rejects | In-lane shots | Count < truth | Stray shelf files |
|---|---|---|---|---|---|---|---|---|---|---|
| cz.libors.OgiTeam v1 | 8 | 39.1% | 6/96 | 6.3% | 0 | 284 | 0 | 75/21681 | 0/1449 | 0 |
| mn.CombatTeam 3.25.0 | 8 | 66.0% | 55/96 | 57.3% | 0 | 296 | 0 | 66/30187 | 0/2307 | 0 |
| cb.fire.FirestarterTeam 2.0 | 8 | 52.9% | 26/96 | 27.1% | 0 | 138 | 0 | 40/21596 | 0/1880 | 0 |
| abc.ShadowTeam 3.83 | 8 | 65.8% | 54/96 | 56.3% | 0 | 257 | 0 | 90/27462 | 0/2297 | 0 |
| rz.AlephTeam 0.34 | 8 | 58.0% | 40/96 | 41.7% | 0 | 301 | 0 | 55/26059 | 0/2080 | 0 |
| ustimaw.NightmareTeam 3.3 | 8 | 55.2% | 78/96 | 81.3% | 0 | 118 | 0 | 294/11953 | 0/1775 | 0 |
| florent.XSeries.Xmen 0.9 | 8 | 67.4% | 69/96 | 71.9% | 0 | 242 | 0 | 163/24652 | 0/2326 | 0 |
| ags.polylunar.Polylunar 1.6 | 8 | 57.6% | 73/96 | 76.0% | 0 | 46 | 0 | 553/8988 | 0/1882 | 0 |
| **All** | 64 | 57.7% | 401/768 | 52.2% | 0 | 1682 | 0 | 1336/172578 | 0/15996 | 0 |

Members' team records (sums): teammate hits 1485, teammate bullet hits 18859, teammate collisions 14, shots held for the fire lane 16233, reports merged 9014250, drives fenced 505.
Engine's count of our bullets that hit one of our own members: 1931.

Focus fire: per round, the share of our bullet damage that landed on the most-hit enemy (rounds where we did damage; ramming is not counted).

| Opponent team | Rounds | Focus fire |
|---|---|---|
| cz.libors.OgiTeam v1 | 96 | 34.3% |
| mn.CombatTeam 3.25.0 | 96 | 30.8% |
| cb.fire.FirestarterTeam 2.0 | 96 | 32.9% |
| abc.ShadowTeam 3.83 | 96 | 31.0% |
| rz.AlephTeam 0.34 | 96 | 32.3% |
| ustimaw.NightmareTeam 3.3 | 96 | 31.8% |
| florent.XSeries.Xmen 0.9 | 96 | 34.0% |
| ags.polylunar.Polylunar 1.6 | 96 | 32.8% |
| **All** | 768 | 32.5% |

Data files written (any battle): abc\Shadow.data\Shadow.properties, hadur117\Hadur.data\health.hc

## Paired A/B: hadur117.HadurTeam 3.25.1mr vs hadur117.HadurTeam 3.25.1aa

Each row pairs the candidate's and the baseline's battle against the same team at the same seed (BENCH-2). Score shares are mean ± 95% interval over seeds; positive is better for the candidate.

| Opponent team | Candidate share | Baseline share | Paired diff (pp) |
|---|---|---|---|
| cz.libors.OgiTeam v1 | 39.1% ± 4.6 | 50.7% ± 5.0 | -11.6 ± 6.7 |
| mn.CombatTeam 3.25.0 | 66.0% ± 5.2 | 66.7% ± 4.8 | -0.7 ± 7.0 |
| cb.fire.FirestarterTeam 2.0 | 52.9% ± 5.1 | 65.7% ± 3.3 | -12.8 ± 6.7 |
| abc.ShadowTeam 3.83 | 65.8% ± 4.7 | 75.5% ± 2.0 | -9.7 ± 5.0 |
| rz.AlephTeam 0.34 | 58.0% ± 5.2 | 67.9% ± 5.7 | -9.8 ± 7.8 |
| ustimaw.NightmareTeam 3.3 | 55.2% ± 6.2 | 56.0% ± 2.3 | -0.8 ± 6.8 |
| florent.XSeries.Xmen 0.9 | 67.4% ± 2.6 | 73.2% ± 2.9 | -5.8 ± 4.0 |
| ags.polylunar.Polylunar 1.6 | 57.6% ± 6.9 | 63.4% ± 3.1 | -5.8 ± 7.7 |
| **All** | 57.7% ± 2.6 | 64.9% ± 2.2 | -7.1 ± 2.1 |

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
| Rounds won | 52.2% ± 6.8 | 65.5% ± 6.1 | -13.3 ± 4.7 |
| Survival | 52.2% ± 6.8 | 65.5% ± 6.1 | -13.3 ± 4.7 |
| In-lane shots | 1.3% ± 0.5 | 1.3% ± 0.4 | +0.0 ± 0.1 |
| Focus fire | 32.5% ± 0.5 | 32.4% ± 0.4 | +0.1 ± 0.6 |
| Bullets on own members | 30.17 ± 1.92 | 28.48 ± 1.71 | +1.7 ± 2.2 |

## Team bench

hadur117.HadurTeam 3.25.1aa against each team in turn, 12 rounds a battle, 1200x1200.

Skipped turns: 1145 over 64 battles (17.9 per battle, most in one battle 43). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 64 battles (0.0 per battle, most in one battle 0).

| Opponent team | Battles | Score share | Rounds won | Survival | Faults | Skipped | LINK rejects | In-lane shots | Count < truth | Stray shelf files |
|---|---|---|---|---|---|---|---|---|---|---|
| cz.libors.OgiTeam v1 | 8 | 50.7% | 18/96 | 18.8% | 0 | 180 | 0 | 91/23469 | 0/1795 | 0 |
| mn.CombatTeam 3.25.0 | 8 | 66.7% | 59/96 | 61.5% | 0 | 248 | 0 | 94/27977 | 0/2302 | 0 |
| cb.fire.FirestarterTeam 2.0 | 8 | 65.7% | 48/96 | 50.0% | 0 | 97 | 0 | 70/21460 | 0/2246 | 0 |
| abc.ShadowTeam 3.83 | 8 | 75.5% | 76/96 | 79.2% | 0 | 171 | 0 | 128/26608 | 0/2569 | 0 |
| rz.AlephTeam 0.34 | 8 | 67.9% | 59/96 | 61.5% | 0 | 192 | 0 | 63/25434 | 0/2393 | 0 |
| ustimaw.NightmareTeam 3.3 | 8 | 56.0% | 79/96 | 82.3% | 0 | 95 | 0 | 278/11808 | 0/1796 | 0 |
| florent.XSeries.Xmen 0.9 | 8 | 73.2% | 80/96 | 83.3% | 0 | 114 | 0 | 181/22288 | 0/2453 | 0 |
| ags.polylunar.Polylunar 1.6 | 8 | 63.4% | 84/96 | 87.5% | 0 | 48 | 0 | 522/9618 | 0/2053 | 0 |
| **All** | 64 | 64.9% | 503/768 | 65.5% | 0 | 1145 | 0 | 1427/168662 | 0/17607 | 0 |

Members' team records (sums): teammate hits 1417, teammate bullet hits 19409, teammate collisions 2, shots held for the fire lane 14623, reports merged 8940809, drives fenced 405.
Engine's count of our bullets that hit one of our own members: 1823.

Focus fire: per round, the share of our bullet damage that landed on the most-hit enemy (rounds where we did damage; ramming is not counted).

| Opponent team | Rounds | Focus fire |
|---|---|---|
| cz.libors.OgiTeam v1 | 96 | 32.3% |
| mn.CombatTeam 3.25.0 | 96 | 30.9% |
| cb.fire.FirestarterTeam 2.0 | 96 | 32.5% |
| abc.ShadowTeam 3.83 | 96 | 32.3% |
| rz.AlephTeam 0.34 | 96 | 32.5% |
| ustimaw.NightmareTeam 3.3 | 96 | 32.4% |
| florent.XSeries.Xmen 0.9 | 96 | 33.9% |
| ags.polylunar.Polylunar 1.6 | 96 | 32.1% |
| **All** | 768 | 32.4% |

Data files written (any battle): abc\Shadow.data\Shadow.properties, hadur117\Hadur.data\health.hc
