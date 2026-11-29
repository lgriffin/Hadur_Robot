# Team bench

hadur117.HadurTeam 3.25.1fn against each team in turn, 12 rounds a battle, 1200x1200.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 12. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 1770 over 64 battles (27.7 per battle, most in one battle 61). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 64 battles (0.0 per battle, most in one battle 0).

| Opponent team | Battles | Score share | Rounds won | Survival | Faults | Skipped | LINK rejects | In-lane shots | Count < truth | Stray shelf files |
|---|---|---|---|---|---|---|---|---|---|---|
| cz.libors.OgiTeam v1 | 8 | 46.9% | 15/96 | 15.6% | 0 | 294 | 0 | 121/22255 | 0/1665 | 0 |
| mn.CombatTeam 3.25.0 | 8 | 61.3% | 47/96 | 49.0% | 0 | 356 | 0 | 81/29072 | 0/2122 | 0 |
| cb.fire.FirestarterTeam 2.0 | 8 | 58.5% | 39/96 | 40.6% | 0 | 173 | 0 | 31/19408 | 0/2008 | 0 |
| abc.ShadowTeam 3.83 | 8 | 73.0% | 74/96 | 77.1% | 0 | 274 | 0 | 101/25806 | 0/2448 | 0 |
| rz.AlephTeam 0.34 | 8 | 66.1% | 57/96 | 59.4% | 0 | 286 | 0 | 67/23877 | 0/2269 | 0 |
| ustimaw.NightmareTeam 3.3 | 8 | 61.0% | 90/96 | 93.8% | 0 | 143 | 0 | 280/12370 | 0/1915 | 0 |
| florent.XSeries.Xmen 0.9 | 8 | 74.2% | 85/96 | 88.5% | 0 | 193 | 0 | 175/22639 | 37/2483 | 0 |
| ags.polylunar.Polylunar 1.6 | 8 | 68.3% | 95/96 | 99.0% | 0 | 51 | 0 | 540/9679 | 0/2149 | 0 |
| **All** | 64 | 63.7% | 502/768 | 65.4% | 0 | 1770 | 0 | 1396/165106 | 37/17059 | 0 |

Members' team records (sums): teammate hits 1339, teammate bullet hits 17752, teammate collisions 6, shots held for the fire lane 13201, reports merged 8378345, drives fenced 320.
Engine's count of our bullets that hit one of our own members: 1680.

Focus fire: per round, the share of our bullet damage that landed on the most-hit enemy (rounds where we did damage; ramming is not counted).

| Opponent team | Rounds | Focus fire |
|---|---|---|
| cz.libors.OgiTeam v1 | 96 | 33.0% |
| mn.CombatTeam 3.25.0 | 96 | 31.3% |
| cb.fire.FirestarterTeam 2.0 | 96 | 32.8% |
| abc.ShadowTeam 3.83 | 96 | 31.7% |
| rz.AlephTeam 0.34 | 96 | 32.9% |
| ustimaw.NightmareTeam 3.3 | 96 | 32.6% |
| florent.XSeries.Xmen 0.9 | 96 | 33.7% |
| ags.polylunar.Polylunar 1.6 | 96 | 32.3% |
| **All** | 768 | 32.5% |

Data files written (any battle): abc\Shadow.data\Shadow.properties, hadur117\Hadur.data\health.hc

## Paired A/B: hadur117.HadurTeam 3.25.1fn vs hadur117.HadurTeam 3.25.1aa

Each row pairs the candidate's and the baseline's battle against the same team at the same seed (BENCH-2). Score shares are mean ± 95% interval over seeds; positive is better for the candidate.

| Opponent team | Candidate share | Baseline share | Paired diff (pp) |
|---|---|---|---|
| cz.libors.OgiTeam v1 | 46.9% ± 3.6 | 45.3% ± 4.7 | +1.5 ± 6.7 |
| mn.CombatTeam 3.25.0 | 61.3% ± 6.5 | 57.6% ± 6.3 | +3.7 ± 6.8 |
| cb.fire.FirestarterTeam 2.0 | 58.5% ± 6.3 | 62.0% ± 2.2 | -3.6 ± 6.2 |
| abc.ShadowTeam 3.83 | 73.0% ± 1.8 | 69.9% ± 3.8 | +3.1 ± 4.6 |
| rz.AlephTeam 0.34 | 66.1% ± 3.2 | 65.4% ± 6.1 | +0.7 ± 8.0 |
| ustimaw.NightmareTeam 3.3 | 61.0% ± 3.8 | 56.3% ± 1.8 | +4.8 ± 4.5 |
| florent.XSeries.Xmen 0.9 | 74.2% ± 3.3 | 73.2% ± 3.0 | +1.0 ± 2.4 |
| ags.polylunar.Polylunar 1.6 | 68.3% ± 3.1 | 66.7% ± 2.2 | +1.6 ± 4.5 |
| **All** | 63.7% ± 2.4 | 62.1% ± 2.4 | +1.6 ± 1.7 |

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
| Rounds won | 65.4% ± 7.5 | 62.5% ± 7.0 | +2.9 ± 3.8 |
| Survival | 65.4% ± 7.5 | 62.5% ± 7.0 | +2.9 ± 3.8 |
| In-lane shots | 1.3% ± 0.5 | 1.2% ± 0.4 | +0.1 ± 0.2 |
| Focus fire | 32.5% ± 0.4 | 32.7% ± 0.4 | -0.2 ± 0.5 |
| Bullets on own members | 26.25 ± 1.99 | 24.20 ± 2.06 | +2.0 ± 2.4 |

## Team bench

hadur117.HadurTeam 3.25.1aa against each team in turn, 12 rounds a battle, 1200x1200.

Skipped turns: 1817 over 64 battles (28.4 per battle, most in one battle 55). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 64 battles (0.0 per battle, most in one battle 0).

| Opponent team | Battles | Score share | Rounds won | Survival | Faults | Skipped | LINK rejects | In-lane shots | Count < truth | Stray shelf files |
|---|---|---|---|---|---|---|---|---|---|---|
| cz.libors.OgiTeam v1 | 8 | 45.3% | 12/96 | 12.5% | 0 | 286 | 0 | 83/21898 | 0/1626 | 0 |
| mn.CombatTeam 3.25.0 | 8 | 57.6% | 40/96 | 41.7% | 0 | 367 | 0 | 65/28233 | 0/2009 | 0 |
| cb.fire.FirestarterTeam 2.0 | 8 | 62.0% | 46/96 | 47.9% | 0 | 147 | 0 | 37/20731 | 0/2116 | 0 |
| abc.ShadowTeam 3.83 | 8 | 69.9% | 65/96 | 67.7% | 0 | 300 | 0 | 101/26838 | 0/2379 | 0 |
| rz.AlephTeam 0.34 | 8 | 65.4% | 58/96 | 60.4% | 0 | 314 | 0 | 64/24450 | 0/2263 | 0 |
| ustimaw.NightmareTeam 3.3 | 8 | 56.3% | 85/96 | 88.5% | 0 | 157 | 0 | 240/12287 | 0/1756 | 0 |
| florent.XSeries.Xmen 0.9 | 8 | 73.2% | 80/96 | 83.3% | 0 | 174 | 0 | 203/22647 | 0/2440 | 0 |
| ags.polylunar.Polylunar 1.6 | 8 | 66.7% | 94/96 | 97.9% | 0 | 72 | 0 | 539/9847 | 0/2120 | 0 |
| **All** | 64 | 62.1% | 480/768 | 62.5% | 0 | 1817 | 0 | 1332/166931 | 0/16709 | 0 |

Members' team records (sums): teammate hits 1201, teammate bullet hits 18066, teammate collisions 0, shots held for the fire lane 12833, reports merged 8352510, drives fenced 255.
Engine's count of our bullets that hit one of our own members: 1549.

Focus fire: per round, the share of our bullet damage that landed on the most-hit enemy (rounds where we did damage; ramming is not counted).

| Opponent team | Rounds | Focus fire |
|---|---|---|
| cz.libors.OgiTeam v1 | 96 | 33.6% |
| mn.CombatTeam 3.25.0 | 96 | 31.1% |
| cb.fire.FirestarterTeam 2.0 | 96 | 33.2% |
| abc.ShadowTeam 3.83 | 96 | 31.8% |
| rz.AlephTeam 0.34 | 96 | 33.1% |
| ustimaw.NightmareTeam 3.3 | 96 | 33.5% |
| florent.XSeries.Xmen 0.9 | 96 | 32.9% |
| ags.polylunar.Polylunar 1.6 | 96 | 32.3% |
| **All** | 768 | 32.7% |

Data files written (any battle): abc\Shadow.data\Shadow.properties, hadur117\Hadur.data\health.hc
