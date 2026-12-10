# Team bench

hadur117.HadurTeam 3.26nt against each team in turn, 12 rounds a battle, 1200x1200.

robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 12. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 682 over 432 battles (1.6 per battle, most in one battle 6). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 432 battles (0.0 per battle, most in one battle 0).

| Opponent team | Battles | Score share | Rounds won | Survival | Faults | Skipped | LINK rejects | In-lane shots | Count < truth | Stray shelf files |
|---|---|---|---|---|---|---|---|---|---|---|
| cz.libors.OgiTeam v1 | 24 | 42.3% | 42/288 | 14.6% | 0 | 62 | 0 | 311/85785 | 0/4761 | 0 |
| mn.CombatTeam 3.25.0 | 24 | 64.9% | 163/288 | 56.6% | 0 | 78 | 0 | 254/87223 | 0/6791 | 0 |
| cb.fire.FirestarterTeam 2.0 | 24 | 53.7% | 88/288 | 30.6% | 0 | 55 | 0 | 133/86484 | 0/5836 | 0 |
| abc.ShadowTeam 3.83 | 24 | 66.2% | 177/288 | 61.5% | 0 | 61 | 0 | 259/92436 | 0/6871 | 0 |
| rz.AlephTeam 0.34 | 24 | 63.9% | 148/288 | 51.4% | 0 | 75 | 0 | 185/89425 | 0/6766 | 0 |
| ustimaw.NightmareTeam 3.3 | 24 | 52.2% | 233/288 | 80.9% | 0 | 41 | 0 | 1017/38351 | 0/5083 | 0 |
| ags.polylunar.Polylunar 1.6 | 24 | 57.9% | 238/288 | 82.6% | 0 | 29 | 0 | 1591/27727 | 0/5659 | 0 |
| myl.micro.TroodonPack 1.10 | 24 | 89.2% | 288/288 | 100.0% | 0 | 23 | 0 | 223/56360 | 0/8452 | 0 |
| gh.nano.GrofGroup 1.1 | 24 | 89.4% | 288/288 | 100.0% | 0 | 16 | 0 | 1114/61935 | 0/8471 | 0 |
| amz.TeamDeathTeam 1 | 24 | 84.2% | 287/288 | 99.7% | 0 | 16 | 0 | 1551/20993 | 0/8245 | 0 |
| mn.nano.perceptual.ImpactTeam 1.3.0 | 24 | 82.1% | 287/288 | 99.7% | 0 | 18 | 0 | 1704/24064 | 0/7967 | 0 |
| florent.XSeries.Xmen 0.9 | 24 | 69.1% | 220/288 | 76.4% | 0 | 61 | 0 | 533/78024 | 31/7104 | 0 |
| kawigi.micro.ArmyOfShiz 1.1 | 24 | 84.8% | 280/288 | 97.2% | 0 | 20 | 0 | 155/67603 | 0/8269 | 0 |
| cx.mini.DemoniacNimrods 0.50 | 24 | 78.5% | 260/288 | 90.3% | 0 | 54 | 0 | 148/65695 | 0/7933 | 0 |
| radnor.RadnorMedSchool 1.0 | 24 | 94.0% | 288/288 | 100.0% | 0 | 11 | 0 | 915/51539 | 0/8594 | 0 |
| rz.HOFSwarm 1.1 | 24 | 86.2% | 283/288 | 98.3% | 0 | 25 | 0 | 191/67811 | 0/8346 | 0 |
| tmnr.TMNR 1.01 | 24 | 86.6% | 288/288 | 100.0% | 0 | 23 | 0 | 232/63171 | 0/8332 | 0 |
| jeremyreeder.collective.FourProphetsAndADiscliple 5 | 24 | 93.5% | 288/288 | 100.0% | 0 | 14 | 0 | 465/37136 | 0/8615 | 0 |
| **All** | 432 | 74.4% | 4146/5184 | 80.0% | 0 | 682 | 0 | 10981/1101762 | 31/132095 | 0 |

Members' team records (sums): teammate hits 9973, teammate bullet hits 133380, teammate collisions 0, shots held for the fire lane 109609, reports merged 60438917, drives fenced 1047.
Engine's count of our bullets that hit one of our own members: 12988.

Focus fire: per round, the share of our bullet damage that landed on the most-hit enemy (rounds where we did damage; ramming is not counted).

| Opponent team | Rounds | Focus fire |
|---|---|---|
| cz.libors.OgiTeam v1 | 288 | 31.9% |
| mn.CombatTeam 3.25.0 | 288 | 31.0% |
| cb.fire.FirestarterTeam 2.0 | 288 | 31.9% |
| abc.ShadowTeam 3.83 | 288 | 30.4% |
| rz.AlephTeam 0.34 | 288 | 31.2% |
| ustimaw.NightmareTeam 3.3 | 288 | 33.3% |
| ags.polylunar.Polylunar 1.6 | 288 | 32.7% |
| myl.micro.TroodonPack 1.10 | 288 | 31.1% |
| gh.nano.GrofGroup 1.1 | 288 | 32.1% |
| amz.TeamDeathTeam 1 | 288 | 35.1% |
| mn.nano.perceptual.ImpactTeam 1.3.0 | 288 | 34.9% |
| florent.XSeries.Xmen 0.9 | 288 | 32.9% |
| kawigi.micro.ArmyOfShiz 1.1 | 288 | 34.3% |
| cx.mini.DemoniacNimrods 0.50 | 288 | 33.8% |
| radnor.RadnorMedSchool 1.0 | 288 | 33.8% |
| rz.HOFSwarm 1.1 | 288 | 34.6% |
| tmnr.TMNR 1.01 | 288 | 34.0% |
| jeremyreeder.collective.FourProphetsAndADiscliple 5 | 288 | 34.1% |
| **All** | 5184 | 32.9% |

Data files written (any battle): abc\Shadow.data\Shadow.properties, hadur117\Hadur.data\health.hc

## Paired A/B: hadur117.HadurTeam 3.26nt vs hadur117.HadurTeam 3.26aa

Each row pairs the candidate's and the baseline's battle against the same team at the same seed (BENCH-2). Score shares are mean ± 95% interval over seeds; positive is better for the candidate.

| Opponent team | Candidate share | Baseline share | Paired diff (pp) |
|---|---|---|---|
| cz.libors.OgiTeam v1 | 42.3% ± 2.5 | 48.4% ± 2.4 | -6.0 ± 3.5 |
| mn.CombatTeam 3.25.0 | 64.9% ± 2.0 | 66.9% ± 1.9 | -2.0 ± 3.1 |
| cb.fire.FirestarterTeam 2.0 | 53.7% ± 2.6 | 64.4% ± 2.9 | -10.7 ± 3.6 |
| abc.ShadowTeam 3.83 | 66.2% ± 2.4 | 73.6% ± 2.1 | -7.4 ± 3.0 |
| rz.AlephTeam 0.34 | 63.9% ± 2.4 | 69.4% ± 2.0 | -5.4 ± 2.8 |
| ustimaw.NightmareTeam 3.3 | 52.2% ± 2.4 | 56.5% ± 2.4 | -4.2 ± 3.7 |
| ags.polylunar.Polylunar 1.6 | 57.9% ± 2.5 | 61.0% ± 2.3 | -3.1 ± 2.8 |
| myl.micro.TroodonPack 1.10 | 89.2% ± 0.7 | 91.2% ± 0.5 | -2.0 ± 0.7 |
| gh.nano.GrofGroup 1.1 | 89.4% ± 0.6 | 90.3% ± 0.6 | -0.9 ± 0.7 |
| amz.TeamDeathTeam 1 | 84.2% ± 0.8 | 85.1% ± 0.9 | -0.9 ± 1.1 |
| mn.nano.perceptual.ImpactTeam 1.3.0 | 82.1% ± 0.9 | 80.3% ± 0.9 | +1.9 ± 1.2 |
| florent.XSeries.Xmen 0.9 | 69.1% ± 2.2 | 77.0% ± 1.5 | -7.9 ± 2.9 |
| kawigi.micro.ArmyOfShiz 1.1 | 84.8% ± 1.2 | 89.2% ± 0.7 | -4.3 ± 1.2 |
| cx.mini.DemoniacNimrods 0.50 | 78.5% ± 1.9 | 82.8% ± 1.3 | -4.3 ± 2.3 |
| radnor.RadnorMedSchool 1.0 | 94.0% ± 0.3 | 95.0% ± 0.2 | -1.0 ± 0.4 |
| rz.HOFSwarm 1.1 | 86.2% ± 1.0 | 88.8% ± 0.6 | -2.6 ± 1.2 |
| tmnr.TMNR 1.01 | 86.6% ± 0.8 | 86.3% ± 0.9 | +0.3 ± 1.2 |
| jeremyreeder.collective.FourProphetsAndADiscliple 5 | 93.5% ± 0.4 | 94.5% ± 0.4 | -1.1 ± 0.5 |
| **All** | 74.4% ± 1.5 | 77.8% ± 1.3 | -3.4 ± 0.6 |

Battles used per opponent (a failed battle drops its seed from the pairing):

| Opponent team | Candidate | Baseline | Paired seeds |
|---|---|---|---|
| cz.libors.OgiTeam v1 | 24 of 24 | 24 of 24 | 24 |
| mn.CombatTeam 3.25.0 | 24 of 24 | 24 of 24 | 24 |
| cb.fire.FirestarterTeam 2.0 | 24 of 24 | 24 of 24 | 24 |
| abc.ShadowTeam 3.83 | 24 of 24 | 24 of 24 | 24 |
| rz.AlephTeam 0.34 | 24 of 24 | 24 of 24 | 24 |
| ustimaw.NightmareTeam 3.3 | 24 of 24 | 24 of 24 | 24 |
| ags.polylunar.Polylunar 1.6 | 24 of 24 | 24 of 24 | 24 |
| myl.micro.TroodonPack 1.10 | 24 of 24 | 24 of 24 | 24 |
| gh.nano.GrofGroup 1.1 | 24 of 24 | 24 of 24 | 24 |
| amz.TeamDeathTeam 1 | 24 of 24 | 24 of 24 | 24 |
| mn.nano.perceptual.ImpactTeam 1.3.0 | 24 of 24 | 24 of 24 | 24 |
| florent.XSeries.Xmen 0.9 | 24 of 24 | 24 of 24 | 24 |
| kawigi.micro.ArmyOfShiz 1.1 | 24 of 24 | 24 of 24 | 24 |
| cx.mini.DemoniacNimrods 0.50 | 24 of 24 | 24 of 24 | 24 |
| radnor.RadnorMedSchool 1.0 | 24 of 24 | 24 of 24 | 24 |
| rz.HOFSwarm 1.1 | 24 of 24 | 24 of 24 | 24 |
| tmnr.TMNR 1.01 | 24 of 24 | 24 of 24 | 24 |
| jeremyreeder.collective.FourProphetsAndADiscliple 5 | 24 of 24 | 24 of 24 | 24 |

Pooled over every opponent's pairs, the other measures (mean ± 95% interval, candidate minus baseline; shares in points, counts per battle):

| Measure | Candidate | Baseline | Paired diff |
|---|---|---|---|
| Rounds won | 80.0% ± 2.6 | 84.7% ± 2.2 | -4.7 ± 1.2 |
| Survival | 80.0% ± 2.6 | 84.7% ± 2.2 | -4.7 ± 1.2 |
| In-lane shots | 1.7% ± 0.2 | 1.7% ± 0.2 | +0.0 ± 0.1 |
| Focus fire | 32.9% ± 0.2 | 33.4% ± 0.2 | -0.5 ± 0.2 |
| Bullets on own members | 30.06 ± 0.79 | 29.82 ± 0.80 | +0.2 ± 0.9 |

## Team bench

hadur117.HadurTeam 3.26aa against each team in turn, 12 rounds a battle, 1200x1200.

Skipped turns: 644 over 432 battles (1.5 per battle, most in one battle 6). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 432 battles (0.0 per battle, most in one battle 0).

| Opponent team | Battles | Score share | Rounds won | Survival | Faults | Skipped | LINK rejects | In-lane shots | Count < truth | Stray shelf files |
|---|---|---|---|---|---|---|---|---|---|---|
| cz.libors.OgiTeam v1 | 24 | 48.4% | 54/288 | 18.8% | 0 | 59 | 0 | 261/70249 | 0/5193 | 0 |
| mn.CombatTeam 3.25.0 | 24 | 66.9% | 176/288 | 61.1% | 0 | 81 | 0 | 217/88482 | 0/6950 | 0 |
| cb.fire.FirestarterTeam 2.0 | 24 | 64.4% | 144/288 | 50.0% | 0 | 49 | 0 | 147/64014 | 0/6659 | 0 |
| abc.ShadowTeam 3.83 | 24 | 73.6% | 212/288 | 73.6% | 0 | 65 | 0 | 361/77966 | 0/7545 | 0 |
| rz.AlephTeam 0.34 | 24 | 69.4% | 196/288 | 68.1% | 0 | 79 | 0 | 238/76873 | 0/7211 | 0 |
| ustimaw.NightmareTeam 3.3 | 24 | 56.5% | 242/288 | 84.0% | 0 | 44 | 0 | 909/35605 | 0/5442 | 0 |
| ags.polylunar.Polylunar 1.6 | 24 | 61.0% | 239/288 | 83.0% | 0 | 30 | 0 | 1595/28095 | 0/5974 | 0 |
| myl.micro.TroodonPack 1.10 | 24 | 91.2% | 288/288 | 100.0% | 0 | 20 | 0 | 268/53913 | 0/8524 | 0 |
| gh.nano.GrofGroup 1.1 | 24 | 90.3% | 288/288 | 100.0% | 0 | 15 | 0 | 1207/60129 | 0/8500 | 0 |
| amz.TeamDeathTeam 1 | 24 | 85.1% | 287/288 | 99.7% | 0 | 15 | 0 | 1514/20800 | 0/8231 | 0 |
| mn.nano.perceptual.ImpactTeam 1.3.0 | 24 | 80.3% | 283/288 | 98.3% | 0 | 17 | 0 | 1433/24912 | 0/7870 | 0 |
| florent.XSeries.Xmen 0.9 | 24 | 77.0% | 266/288 | 92.4% | 0 | 49 | 0 | 619/66144 | 0/7681 | 0 |
| kawigi.micro.ArmyOfShiz 1.1 | 24 | 89.2% | 287/288 | 99.7% | 0 | 18 | 0 | 206/54562 | 0/8540 | 0 |
| cx.mini.DemoniacNimrods 0.50 | 24 | 82.8% | 279/288 | 96.9% | 0 | 24 | 0 | 285/50088 | 0/8246 | 0 |
| radnor.RadnorMedSchool 1.0 | 24 | 95.0% | 288/288 | 100.0% | 0 | 17 | 0 | 934/50342 | 0/8606 | 0 |
| rz.HOFSwarm 1.1 | 24 | 88.8% | 287/288 | 99.7% | 0 | 19 | 0 | 168/64825 | 0/8464 | 0 |
| tmnr.TMNR 1.01 | 24 | 86.3% | 286/288 | 99.3% | 0 | 27 | 0 | 243/62868 | 0/8291 | 0 |
| jeremyreeder.collective.FourProphetsAndADiscliple 5 | 24 | 94.5% | 288/288 | 100.0% | 0 | 16 | 0 | 441/36134 | 0/8588 | 0 |
| **All** | 432 | 77.8% | 4390/5184 | 84.7% | 0 | 644 | 0 | 11046/986001 | 0/136515 | 0 |

Members' team records (sums): teammate hits 9903, teammate bullet hits 119379, teammate collisions 14, shots held for the fire lane 95409, reports merged 56244983, drives fenced 2051.
Engine's count of our bullets that hit one of our own members: 12881.

Focus fire: per round, the share of our bullet damage that landed on the most-hit enemy (rounds where we did damage; ramming is not counted).

| Opponent team | Rounds | Focus fire |
|---|---|---|
| cz.libors.OgiTeam v1 | 288 | 32.8% |
| mn.CombatTeam 3.25.0 | 288 | 30.9% |
| cb.fire.FirestarterTeam 2.0 | 288 | 32.6% |
| abc.ShadowTeam 3.83 | 288 | 31.8% |
| rz.AlephTeam 0.34 | 288 | 32.3% |
| ustimaw.NightmareTeam 3.3 | 288 | 33.0% |
| ags.polylunar.Polylunar 1.6 | 288 | 32.5% |
| myl.micro.TroodonPack 1.10 | 288 | 31.4% |
| gh.nano.GrofGroup 1.1 | 288 | 32.9% |
| amz.TeamDeathTeam 1 | 288 | 35.7% |
| mn.nano.perceptual.ImpactTeam 1.3.0 | 288 | 35.4% |
| florent.XSeries.Xmen 0.9 | 288 | 33.5% |
| kawigi.micro.ArmyOfShiz 1.1 | 288 | 34.6% |
| cx.mini.DemoniacNimrods 0.50 | 288 | 34.4% |
| radnor.RadnorMedSchool 1.0 | 288 | 34.2% |
| rz.HOFSwarm 1.1 | 288 | 34.9% |
| tmnr.TMNR 1.01 | 288 | 34.2% |
| jeremyreeder.collective.FourProphetsAndADiscliple 5 | 288 | 34.0% |
| **All** | 5184 | 33.4% |

Data files written (any battle): abc\Shadow.data\Shadow.properties, hadur117\Hadur.data\health.hc
