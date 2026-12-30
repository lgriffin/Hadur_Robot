# Team bench

hadur117.HadurTeam 3.27tbl against each team in turn, 12 rounds a battle, 1200x1200.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 12. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 34400 over 144 battles (238.9 per battle, most in one battle 463). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 144 battles (0.0 per battle, most in one battle 0).

| Opponent team | Battles | Score share | Rounds won | Survival | Faults | Skipped | LINK rejects | In-lane shots | Count < truth | Stray shelf files |
|---|---|---|---|---|---|---|---|---|---|---|
| cz.libors.OgiTeam v1 | 24 | 46.9% | 42/288 | 14.6% | 0 | 5457 | 0 | 260/69542 | 0/5071 | 0 |
| mn.CombatTeam 3.25.0 | 24 | 66.1% | 166/288 | 57.6% | 0 | 9623 | 0 | 267/87634 | 0/6910 | 0 |
| cb.fire.FirestarterTeam 2.0 | 24 | 64.5% | 137/288 | 47.6% | 0 | 2341 | 0 | 178/65622 | 0/6673 | 0 |
| abc.ShadowTeam 3.83 | 24 | 74.2% | 223/288 | 77.4% | 0 | 5778 | 0 | 321/77805 | 0/7612 | 0 |
| rz.AlephTeam 0.34 | 24 | 67.7% | 192/288 | 66.7% | 0 | 6201 | 0 | 196/76504 | 0/7078 | 0 |
| florent.XSeries.Xmen 0.9 | 24 | 76.4% | 258/288 | 89.6% | 0 | 5000 | 0 | 587/68679 | 0/7658 | 0 |
| **All** | 144 | 66.0% | 1018/1728 | 58.9% | 0 | 34400 | 0 | 1809/445786 | 0/41002 | 0 |

Members' team records (sums): teammate hits 3437, teammate bullet hits 55718, teammate collisions 0, shots held for the fire lane 34989, reports merged 23804720, drives fenced 494.
Engine's count of our bullets that hit one of our own members: 4288.

Focus fire: per round, the share of our bullet damage that landed on the most-hit enemy (rounds where we did damage; ramming is not counted).

| Opponent team | Rounds | Focus fire |
|---|---|---|
| cz.libors.OgiTeam v1 | 288 | 32.8% |
| mn.CombatTeam 3.25.0 | 288 | 31.1% |
| cb.fire.FirestarterTeam 2.0 | 288 | 32.6% |
| abc.ShadowTeam 3.83 | 288 | 32.4% |
| rz.AlephTeam 0.34 | 288 | 32.7% |
| florent.XSeries.Xmen 0.9 | 288 | 33.7% |
| **All** | 1728 | 32.6% |

Data files written (any battle): abc\Shadow.data\Shadow.properties, hadur117\Hadur.data\health.hc

## Paired A/B: hadur117.HadurTeam 3.27tbl vs hadur117.HadurTeam 3.27bb

Each row pairs the candidate's and the baseline's battle against the same team at the same seed (BENCH-2). Score shares are mean ± 95% interval over seeds; positive is better for the candidate.

| Opponent team | Candidate share | Baseline share | Paired diff (pp) |
|---|---|---|---|
| cz.libors.OgiTeam v1 | 46.9% ± 2.5 | 47.8% ± 2.5 | -0.9 ± 4.0 |
| mn.CombatTeam 3.25.0 | 66.1% ± 2.3 | 66.1% ± 2.7 | +0.1 ± 3.6 |
| cb.fire.FirestarterTeam 2.0 | 64.5% ± 3.1 | 62.5% ± 2.2 | +2.1 ± 2.9 |
| abc.ShadowTeam 3.83 | 74.2% ± 2.0 | 74.0% ± 1.8 | +0.2 ± 2.4 |
| rz.AlephTeam 0.34 | 67.7% ± 2.4 | 67.1% ± 2.2 | +0.6 ± 3.6 |
| florent.XSeries.Xmen 0.9 | 76.4% ± 1.6 | 75.9% ± 1.8 | +0.5 ± 2.4 |
| **All** | 66.0% ± 1.8 | 65.6% ± 1.7 | +0.4 ± 1.2 |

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
| Rounds won | 58.9% ± 4.5 | 58.7% ± 4.3 | +0.2 ± 2.9 |
| Survival | 58.9% ± 4.5 | 58.7% ± 4.3 | +0.2 ± 2.9 |
| In-lane shots | 0.4% ± 0.0 | 0.4% ± 0.0 | -0.0 ± 0.0 |
| Focus fire | 32.6% ± 0.3 | 32.6% ± 0.4 | -0.0 ± 0.4 |
| Bullets on own members | 29.78 ± 1.18 | 29.26 ± 1.19 | +0.5 ± 1.5 |

## Team bench

hadur117.HadurTeam 3.27bb against each team in turn, 12 rounds a battle, 1200x1200.

Skipped turns: 32815 over 144 battles (227.9 per battle, most in one battle 483). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 144 battles (0.0 per battle, most in one battle 0).

| Opponent team | Battles | Score share | Rounds won | Survival | Faults | Skipped | LINK rejects | In-lane shots | Count < truth | Stray shelf files |
|---|---|---|---|---|---|---|---|---|---|---|
| cz.libors.OgiTeam v1 | 24 | 47.8% | 52/288 | 18.1% | 0 | 5765 | 0 | 276/68038 | 0/5144 | 0 |
| mn.CombatTeam 3.25.0 | 24 | 66.1% | 164/288 | 56.9% | 0 | 9527 | 0 | 239/89578 | 0/6898 | 0 |
| cb.fire.FirestarterTeam 2.0 | 24 | 62.5% | 136/288 | 47.2% | 0 | 2373 | 0 | 142/64817 | 0/6500 | 0 |
| abc.ShadowTeam 3.83 | 24 | 74.0% | 228/288 | 79.2% | 0 | 6612 | 0 | 311/79620 | 0/7567 | 0 |
| rz.AlephTeam 0.34 | 24 | 67.1% | 174/288 | 60.4% | 0 | 4647 | 0 | 252/75994 | 0/7037 | 0 |
| florent.XSeries.Xmen 0.9 | 24 | 75.9% | 261/288 | 90.6% | 0 | 3891 | 0 | 621/67944 | 0/7607 | 0 |
| **All** | 144 | 65.6% | 1015/1728 | 58.7% | 0 | 32815 | 0 | 1841/445991 | 0/40753 | 0 |

Members' team records (sums): teammate hits 3367, teammate bullet hits 55046, teammate collisions 0, shots held for the fire lane 34984, reports merged 23679560, drives fenced 452.
Engine's count of our bullets that hit one of our own members: 4213.

Focus fire: per round, the share of our bullet damage that landed on the most-hit enemy (rounds where we did damage; ramming is not counted).

| Opponent team | Rounds | Focus fire |
|---|---|---|
| cz.libors.OgiTeam v1 | 288 | 33.2% |
| mn.CombatTeam 3.25.0 | 288 | 30.9% |
| cb.fire.FirestarterTeam 2.0 | 288 | 32.9% |
| abc.ShadowTeam 3.83 | 288 | 32.0% |
| rz.AlephTeam 0.34 | 288 | 32.9% |
| florent.XSeries.Xmen 0.9 | 288 | 33.6% |
| **All** | 1728 | 32.6% |

Data files written (any battle): abc\Shadow.data\Shadow.properties, hadur117\Hadur.data\health.hc
