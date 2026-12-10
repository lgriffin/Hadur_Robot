# Team bench

hadur117.HadurTeam 3.26bb against each team in turn, 12 rounds a battle, 1200x1200.

robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 12. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 606 over 432 battles (1.4 per battle, most in one battle 7). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 432 battles (0.0 per battle, most in one battle 0).

| Opponent team | Battles | Score share | Rounds won | Survival | Faults | Skipped | LINK rejects | In-lane shots | Count < truth | Stray shelf files |
|---|---|---|---|---|---|---|---|---|---|---|
| cz.libors.OgiTeam v1 | 24 | 47.1% | 51/288 | 17.7% | 0 | 57 | 0 | 272/68915 | 0/5077 | 0 |
| mn.CombatTeam 3.25.0 | 24 | 65.8% | 172/288 | 59.7% | 0 | 67 | 0 | 244/86132 | 0/6832 | 0 |
| cb.fire.FirestarterTeam 2.0 | 24 | 64.9% | 148/288 | 51.4% | 0 | 43 | 0 | 153/64498 | 0/6681 | 0 |
| abc.ShadowTeam 3.83 | 24 | 72.4% | 206/288 | 71.5% | 0 | 70 | 0 | 340/79269 | 0/7434 | 0 |
| rz.AlephTeam 0.34 | 24 | 69.6% | 196/288 | 68.1% | 0 | 63 | 0 | 238/75964 | 0/7240 | 0 |
| ustimaw.NightmareTeam 3.3 | 24 | 56.7% | 243/288 | 84.4% | 0 | 51 | 0 | 876/36260 | 0/5472 | 0 |
| ags.polylunar.Polylunar 1.6 | 24 | 61.4% | 241/288 | 83.7% | 0 | 29 | 0 | 1605/27803 | 0/5993 | 0 |
| myl.micro.TroodonPack 1.10 | 24 | 90.9% | 288/288 | 100.0% | 0 | 17 | 0 | 274/54260 | 0/8514 | 0 |
| gh.nano.GrofGroup 1.1 | 24 | 90.2% | 288/288 | 100.0% | 0 | 11 | 0 | 1229/60176 | 0/8499 | 0 |
| amz.TeamDeathTeam 1 | 24 | 85.4% | 287/288 | 99.7% | 0 | 11 | 0 | 1519/20785 | 0/8241 | 0 |
| mn.nano.perceptual.ImpactTeam 1.3.0 | 24 | 80.4% | 284/288 | 98.6% | 0 | 17 | 0 | 1360/24654 | 0/7888 | 0 |
| florent.XSeries.Xmen 0.9 | 24 | 75.7% | 257/288 | 89.2% | 0 | 46 | 0 | 661/68542 | 25/7624 | 0 |
| kawigi.micro.ArmyOfShiz 1.1 | 24 | 89.2% | 288/288 | 100.0% | 0 | 15 | 0 | 215/55122 | 0/8554 | 0 |
| cx.mini.DemoniacNimrods 0.50 | 24 | 82.7% | 282/288 | 97.9% | 0 | 30 | 0 | 302/51271 | 0/8253 | 0 |
| radnor.RadnorMedSchool 1.0 | 24 | 94.9% | 288/288 | 100.0% | 0 | 17 | 0 | 908/50511 | 0/8590 | 0 |
| rz.HOFSwarm 1.1 | 24 | 89.0% | 288/288 | 100.0% | 0 | 18 | 0 | 154/65491 | 0/8474 | 0 |
| tmnr.TMNR 1.01 | 24 | 87.0% | 287/288 | 99.7% | 0 | 23 | 0 | 232/63411 | 0/8328 | 0 |
| jeremyreeder.collective.FourProphetsAndADiscliple 5 | 24 | 94.7% | 288/288 | 100.0% | 0 | 21 | 0 | 457/35943 | 0/8605 | 0 |
| **All** | 432 | 77.7% | 4382/5184 | 84.5% | 0 | 606 | 0 | 11039/989007 | 25/136299 | 0 |

Members' team records (sums): teammate hits 9731, teammate bullet hits 120438, teammate collisions 10, shots held for the fire lane 95075, reports merged 56292975, drives fenced 2347.
Engine's count of our bullets that hit one of our own members: 12766.

Focus fire: per round, the share of our bullet damage that landed on the most-hit enemy (rounds where we did damage; ramming is not counted).

| Opponent team | Rounds | Focus fire |
|---|---|---|
| cz.libors.OgiTeam v1 | 288 | 33.4% |
| mn.CombatTeam 3.25.0 | 288 | 31.4% |
| cb.fire.FirestarterTeam 2.0 | 288 | 32.9% |
| abc.ShadowTeam 3.83 | 288 | 31.5% |
| rz.AlephTeam 0.34 | 288 | 32.8% |
| ustimaw.NightmareTeam 3.3 | 288 | 32.9% |
| ags.polylunar.Polylunar 1.6 | 288 | 32.5% |
| myl.micro.TroodonPack 1.10 | 288 | 30.8% |
| gh.nano.GrofGroup 1.1 | 288 | 32.8% |
| amz.TeamDeathTeam 1 | 288 | 35.7% |
| mn.nano.perceptual.ImpactTeam 1.3.0 | 288 | 35.1% |
| florent.XSeries.Xmen 0.9 | 288 | 33.4% |
| kawigi.micro.ArmyOfShiz 1.1 | 288 | 34.7% |
| cx.mini.DemoniacNimrods 0.50 | 288 | 34.1% |
| radnor.RadnorMedSchool 1.0 | 288 | 34.1% |
| rz.HOFSwarm 1.1 | 288 | 34.9% |
| tmnr.TMNR 1.01 | 288 | 34.3% |
| jeremyreeder.collective.FourProphetsAndADiscliple 5 | 288 | 34.2% |
| **All** | 5184 | 33.4% |

Data files written (any battle): abc\Shadow.data\Shadow.properties, hadur117\Hadur.data\health.hc

## Paired A/B: hadur117.HadurTeam 3.26bb vs hadur117.HadurTeam 3.26aa

Each row pairs the candidate's and the baseline's battle against the same team at the same seed (BENCH-2). Score shares are mean ± 95% interval over seeds; positive is better for the candidate.

| Opponent team | Candidate share | Baseline share | Paired diff (pp) |
|---|---|---|---|
| cz.libors.OgiTeam v1 | 47.1% ± 2.0 | 49.4% ± 2.5 | -2.3 ± 2.5 |
| mn.CombatTeam 3.25.0 | 65.8% ± 2.4 | 65.0% ± 2.2 | +0.8 ± 3.0 |
| cb.fire.FirestarterTeam 2.0 | 64.9% ± 2.1 | 64.6% ± 2.3 | +0.3 ± 3.2 |
| abc.ShadowTeam 3.83 | 72.4% ± 1.8 | 72.9% ± 2.3 | -0.5 ± 1.6 |
| rz.AlephTeam 0.34 | 69.6% ± 2.2 | 69.3% ± 2.2 | +0.3 ± 2.6 |
| ustimaw.NightmareTeam 3.3 | 56.7% ± 2.4 | 57.9% ± 2.1 | -1.2 ± 1.7 |
| ags.polylunar.Polylunar 1.6 | 61.4% ± 2.5 | 60.5% ± 2.2 | +0.9 ± 2.1 |
| myl.micro.TroodonPack 1.10 | 90.9% ± 0.6 | 90.7% ± 0.7 | +0.2 ± 0.6 |
| gh.nano.GrofGroup 1.1 | 90.2% ± 0.6 | 90.2% ± 0.7 | -0.0 ± 0.5 |
| amz.TeamDeathTeam 1 | 85.4% ± 1.0 | 85.1% ± 0.9 | +0.3 ± 0.5 |
| mn.nano.perceptual.ImpactTeam 1.3.0 | 80.4% ± 1.0 | 79.9% ± 1.1 | +0.5 ± 1.0 |
| florent.XSeries.Xmen 0.9 | 75.7% ± 1.7 | 75.5% ± 1.5 | +0.1 ± 1.6 |
| kawigi.micro.ArmyOfShiz 1.1 | 89.2% ± 0.5 | 89.2% ± 0.5 | +0.0 ± 0.1 |
| cx.mini.DemoniacNimrods 0.50 | 82.7% ± 1.0 | 82.8% ± 1.0 | -0.1 ± 1.3 |
| radnor.RadnorMedSchool 1.0 | 94.9% ± 0.2 | 94.9% ± 0.2 | -0.0 ± 0.0 |
| rz.HOFSwarm 1.1 | 89.0% ± 0.6 | 89.1% ± 0.5 | -0.1 ± 0.2 |
| tmnr.TMNR 1.01 | 87.0% ± 0.8 | 86.8% ± 0.9 | +0.2 ± 1.2 |
| jeremyreeder.collective.FourProphetsAndADiscliple 5 | 94.7% ± 0.3 | 94.6% ± 0.3 | +0.1 ± 0.2 |
| **All** | 77.7% ± 1.3 | 77.7% ± 1.3 | -0.0 ± 0.4 |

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
| Rounds won | 84.5% ± 2.2 | 84.3% ± 2.2 | +0.2 ± 0.9 |
| Survival | 84.5% ± 2.2 | 84.3% ± 2.2 | +0.2 ± 0.9 |
| In-lane shots | 1.7% ± 0.2 | 1.7% ± 0.2 | -0.0 ± 0.0 |
| Focus fire | 33.4% ± 0.2 | 33.4% ± 0.2 | +0.1 ± 0.1 |
| Bullets on own members | 29.55 ± 0.78 | 29.90 ± 0.78 | -0.3 ± 0.6 |

## Team bench

hadur117.HadurTeam 3.26aa against each team in turn, 12 rounds a battle, 1200x1200.

Skipped turns: 634 over 432 battles (1.5 per battle, most in one battle 8). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 432 battles (0.0 per battle, most in one battle 0).

| Opponent team | Battles | Score share | Rounds won | Survival | Faults | Skipped | LINK rejects | In-lane shots | Count < truth | Stray shelf files |
|---|---|---|---|---|---|---|---|---|---|---|
| cz.libors.OgiTeam v1 | 24 | 49.4% | 66/288 | 22.9% | 0 | 61 | 0 | 287/70389 | 0/5269 | 0 |
| mn.CombatTeam 3.25.0 | 24 | 65.0% | 161/288 | 55.9% | 0 | 68 | 0 | 256/86682 | 0/6796 | 0 |
| cb.fire.FirestarterTeam 2.0 | 24 | 64.6% | 139/288 | 48.3% | 0 | 55 | 0 | 180/66935 | 0/6700 | 0 |
| abc.ShadowTeam 3.83 | 24 | 72.9% | 209/288 | 72.6% | 0 | 68 | 0 | 366/78793 | 0/7486 | 0 |
| rz.AlephTeam 0.34 | 24 | 69.3% | 196/288 | 68.1% | 0 | 80 | 0 | 244/76494 | 0/7208 | 0 |
| ustimaw.NightmareTeam 3.3 | 24 | 57.9% | 250/288 | 86.8% | 0 | 41 | 0 | 895/36333 | 0/5593 | 0 |
| ags.polylunar.Polylunar 1.6 | 24 | 60.5% | 233/288 | 80.9% | 0 | 31 | 0 | 1640/27554 | 0/5913 | 0 |
| myl.micro.TroodonPack 1.10 | 24 | 90.7% | 287/288 | 99.7% | 0 | 16 | 0 | 258/54372 | 0/8510 | 0 |
| gh.nano.GrofGroup 1.1 | 24 | 90.2% | 288/288 | 100.0% | 0 | 14 | 0 | 1247/60445 | 0/8505 | 0 |
| amz.TeamDeathTeam 1 | 24 | 85.1% | 287/288 | 99.7% | 0 | 12 | 0 | 1478/20686 | 0/8214 | 0 |
| mn.nano.perceptual.ImpactTeam 1.3.0 | 24 | 79.9% | 281/288 | 97.6% | 0 | 13 | 0 | 1419/24755 | 0/7847 | 0 |
| florent.XSeries.Xmen 0.9 | 24 | 75.5% | 257/288 | 89.2% | 0 | 49 | 0 | 636/66594 | 25/7579 | 0 |
| kawigi.micro.ArmyOfShiz 1.1 | 24 | 89.2% | 288/288 | 100.0% | 0 | 18 | 0 | 214/54861 | 0/8542 | 0 |
| cx.mini.DemoniacNimrods 0.50 | 24 | 82.8% | 279/288 | 96.9% | 0 | 29 | 0 | 315/50826 | 0/8263 | 0 |
| radnor.RadnorMedSchool 1.0 | 24 | 94.9% | 288/288 | 100.0% | 0 | 16 | 0 | 944/50542 | 0/8606 | 0 |
| rz.HOFSwarm 1.1 | 24 | 89.1% | 288/288 | 100.0% | 0 | 18 | 0 | 165/65258 | 0/8488 | 0 |
| tmnr.TMNR 1.01 | 24 | 86.8% | 286/288 | 99.3% | 0 | 28 | 0 | 253/63835 | 0/8366 | 0 |
| jeremyreeder.collective.FourProphetsAndADiscliple 5 | 24 | 94.6% | 288/288 | 100.0% | 0 | 17 | 0 | 444/35895 | 0/8600 | 0 |
| **All** | 432 | 77.7% | 4371/5184 | 84.3% | 0 | 634 | 0 | 11241/991249 | 25/136485 | 0 |

Members' team records (sums): teammate hits 9882, teammate bullet hits 120147, teammate collisions 30, shots held for the fire lane 95893, reports merged 56494950, drives fenced 2179.
Engine's count of our bullets that hit one of our own members: 12916.

Focus fire: per round, the share of our bullet damage that landed on the most-hit enemy (rounds where we did damage; ramming is not counted).

| Opponent team | Rounds | Focus fire |
|---|---|---|
| cz.libors.OgiTeam v1 | 288 | 32.9% |
| mn.CombatTeam 3.25.0 | 288 | 31.5% |
| cb.fire.FirestarterTeam 2.0 | 288 | 32.1% |
| abc.ShadowTeam 3.83 | 288 | 31.7% |
| rz.AlephTeam 0.34 | 288 | 32.4% |
| ustimaw.NightmareTeam 3.3 | 288 | 32.8% |
| ags.polylunar.Polylunar 1.6 | 288 | 32.3% |
| myl.micro.TroodonPack 1.10 | 288 | 31.0% |
| gh.nano.GrofGroup 1.1 | 288 | 32.7% |
| amz.TeamDeathTeam 1 | 288 | 35.5% |
| mn.nano.perceptual.ImpactTeam 1.3.0 | 288 | 35.4% |
| florent.XSeries.Xmen 0.9 | 288 | 33.5% |
| kawigi.micro.ArmyOfShiz 1.1 | 288 | 34.6% |
| cx.mini.DemoniacNimrods 0.50 | 288 | 34.1% |
| radnor.RadnorMedSchool 1.0 | 288 | 34.2% |
| rz.HOFSwarm 1.1 | 288 | 35.0% |
| tmnr.TMNR 1.01 | 288 | 34.4% |
| jeremyreeder.collective.FourProphetsAndADiscliple 5 | 288 | 34.1% |
| **All** | 5184 | 33.4% |

Data files written (any battle): abc\Shadow.data\Shadow.properties, hadur117\Hadur.data\health.hc
