# Team bench

hadur117.HadurTeam 3.27aa against each team in turn, 12 rounds a battle, 1200x1200.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 12. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 29469 over 144 battles (204.6 per battle, most in one battle 450). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 144 battles (0.0 per battle, most in one battle 0).

| Opponent team | Battles | Score share | Rounds won | Survival | Faults | Skipped | LINK rejects | In-lane shots | Count < truth | Stray shelf files |
|---|---|---|---|---|---|---|---|---|---|---|
| cz.libors.OgiTeam v1 | 24 | 48.4% | 49/288 | 17.0% | 0 | 6356 | 0 | 280/71033 | 0/5208 | 0 |
| mn.CombatTeam 3.25.0 | 24 | 65.3% | 168/288 | 58.3% | 0 | 7782 | 0 | 238/85949 | 0/6811 | 0 |
| cb.fire.FirestarterTeam 2.0 | 24 | 65.2% | 146/288 | 50.7% | 0 | 2344 | 0 | 163/65200 | 0/6694 | 0 |
| abc.ShadowTeam 3.83 | 24 | 71.9% | 210/288 | 72.9% | 0 | 4869 | 0 | 328/78696 | 0/7393 | 0 |
| rz.AlephTeam 0.34 | 24 | 70.4% | 204/288 | 70.8% | 0 | 4311 | 0 | 218/74801 | 0/7324 | 0 |
| florent.XSeries.Xmen 0.9 | 24 | 75.1% | 256/288 | 88.9% | 0 | 3807 | 0 | 576/67288 | 0/7556 | 0 |
| **All** | 144 | 66.0% | 1033/1728 | 59.8% | 0 | 29469 | 0 | 1803/442967 | 0/40986 | 0 |

Members' team records (sums): teammate hits 3438, teammate bullet hits 54875, teammate collisions 0, shots held for the fire lane 34660, reports merged 23637341, drives fenced 537.
Engine's count of our bullets that hit one of our own members: 4344.

Focus fire: per round, the share of our bullet damage that landed on the most-hit enemy (rounds where we did damage; ramming is not counted).

| Opponent team | Rounds | Focus fire |
|---|---|---|
| cz.libors.OgiTeam v1 | 288 | 32.5% |
| mn.CombatTeam 3.25.0 | 288 | 30.8% |
| cb.fire.FirestarterTeam 2.0 | 288 | 33.1% |
| abc.ShadowTeam 3.83 | 288 | 32.0% |
| rz.AlephTeam 0.34 | 288 | 33.2% |
| florent.XSeries.Xmen 0.9 | 288 | 33.3% |
| **All** | 1728 | 32.5% |

Data files written (any battle): abc\Shadow.data\Shadow.properties, hadur117\Hadur.data\health.hc

## Paired A/B: hadur117.HadurTeam 3.27aa vs hadur117.HadurTeam 3.27bb

Each row pairs the candidate's and the baseline's battle against the same team at the same seed (BENCH-2). Score shares are mean ± 95% interval over seeds; positive is better for the candidate.

| Opponent team | Candidate share | Baseline share | Paired diff (pp) |
|---|---|---|---|
| cz.libors.OgiTeam v1 | 48.4% ± 1.8 | 49.9% ± 2.4 | -1.5 ± 3.0 |
| mn.CombatTeam 3.25.0 | 65.3% ± 2.7 | 65.8% ± 2.3 | -0.5 ± 3.7 |
| cb.fire.FirestarterTeam 2.0 | 65.2% ± 2.5 | 62.7% ± 2.7 | +2.5 ± 2.6 |
| abc.ShadowTeam 3.83 | 71.9% ± 2.3 | 71.5% ± 2.0 | +0.4 ± 2.7 |
| rz.AlephTeam 0.34 | 70.4% ± 1.9 | 69.3% ± 2.3 | +1.1 ± 3.0 |
| florent.XSeries.Xmen 0.9 | 75.1% ± 2.1 | 76.2% ± 2.1 | -1.1 ± 2.8 |
| **All** | 66.0% ± 1.7 | 65.9% ± 1.6 | +0.1 ± 1.2 |

Battles used per opponent (a failed battle drops its seed from the pairing):

| Opponent team | Candidate | Baseline | Paired seeds |
|---|---|---|---|
| cz.libors.OgiTeam v1 | 24 of 24 | 24 of 24 | 24 |
| mn.CombatTeam 3.25.0 | 24 of 24 | 24 of 24 | 24 |
| cb.fire.FirestarterTeam 2.0 | 24 of 24 | 24 of 24 | 24 |
| abc.ShadowTeam 3.83 | 24 of 24 | 24 of 24 | 24 |
| rz.AlephTeam 0.34 | 24 of 24 | 24 of 24 | 24 |
| florent.XSeries.Xmen 0.9 | 24 of 24 | 24 of 24 | 24 |

Pooled over every opponent's pairs, the other measures (mean ± 95% interval, candidate minus baseline; shares in points, counts per battle):

| Measure | Candidate | Baseline | Paired diff |
|---|---|---|---|
| Rounds won | 59.8% ± 4.2 | 57.7% ± 4.3 | +2.1 ± 2.8 |
| Survival | 59.8% ± 4.2 | 57.7% ± 4.3 | +2.1 ± 2.8 |
| In-lane shots | 0.4% ± 0.0 | 0.4% ± 0.0 | -0.0 ± 0.0 |
| Focus fire | 32.5% ± 0.3 | 32.1% ± 0.3 | +0.4 ± 0.4 |
| Bullets on own members | 30.17 ± 1.12 | 31.50 ± 1.29 | -1.3 ± 1.7 |

## Team bench

hadur117.HadurTeam 3.27bb against each team in turn, 12 rounds a battle, 1200x1200.

Skipped turns: 28348 over 144 battles (196.9 per battle, most in one battle 416). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 144 battles (0.0 per battle, most in one battle 0).

| Opponent team | Battles | Score share | Rounds won | Survival | Faults | Skipped | LINK rejects | In-lane shots | Count < truth | Stray shelf files |
|---|---|---|---|---|---|---|---|---|---|---|
| cz.libors.OgiTeam v1 | 24 | 49.9% | 47/288 | 16.3% | 0 | 5618 | 0 | 321/75308 | 0/5354 | 0 |
| mn.CombatTeam 3.25.0 | 24 | 65.8% | 168/288 | 58.3% | 0 | 7668 | 0 | 255/89165 | 0/6834 | 0 |
| cb.fire.FirestarterTeam 2.0 | 24 | 62.7% | 132/288 | 45.8% | 0 | 2492 | 0 | 173/67162 | 0/6525 | 0 |
| abc.ShadowTeam 3.83 | 24 | 71.5% | 205/288 | 71.2% | 0 | 4720 | 0 | 310/80570 | 0/7378 | 0 |
| rz.AlephTeam 0.34 | 24 | 69.3% | 186/288 | 64.6% | 0 | 4399 | 0 | 199/76611 | 0/7222 | 0 |
| florent.XSeries.Xmen 0.9 | 24 | 76.2% | 259/288 | 89.9% | 0 | 3451 | 0 | 623/68350 | 0/7654 | 0 |
| **All** | 144 | 65.9% | 997/1728 | 57.7% | 0 | 28348 | 0 | 1881/457166 | 0/40967 | 0 |

Members' team records (sums): teammate hits 3665, teammate bullet hits 58008, teammate collisions 0, shots held for the fire lane 35791, reports merged 24232779, drives fenced 555.
Engine's count of our bullets that hit one of our own members: 4536.

Focus fire: per round, the share of our bullet damage that landed on the most-hit enemy (rounds where we did damage; ramming is not counted).

| Opponent team | Rounds | Focus fire |
|---|---|---|
| cz.libors.OgiTeam v1 | 288 | 31.8% |
| mn.CombatTeam 3.25.0 | 288 | 30.6% |
| cb.fire.FirestarterTeam 2.0 | 288 | 32.5% |
| abc.ShadowTeam 3.83 | 288 | 31.9% |
| rz.AlephTeam 0.34 | 288 | 32.7% |
| florent.XSeries.Xmen 0.9 | 288 | 33.1% |
| **All** | 1728 | 32.1% |

Data files written (any battle): abc\Shadow.data\Shadow.properties, hadur117\Hadur.data\health.hc
