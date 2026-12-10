# Team bench

hadur117.HadurTeam 3.26bb against each team in turn, 12 rounds a battle, 1200x1200.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 12. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 2541 over 144 battles (17.6 per battle, most in one battle 48). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 144 battles (0.0 per battle, most in one battle 0).

| Opponent team | Battles | Score share | Rounds won | Survival | Faults | Skipped | LINK rejects | In-lane shots | Count < truth | Stray shelf files |
|---|---|---|---|---|---|---|---|---|---|---|
| cz.libors.OgiTeam v1 | 12 | 47.7% | 22/144 | 15.3% | 0 | 332 | 0 | 152/34284 | 0/2561 | 0 |
| mn.CombatTeam 3.25.0 | 12 | 65.5% | 85/144 | 59.0% | 0 | 390 | 0 | 131/42081 | 0/3393 | 0 |
| cb.fire.FirestarterTeam 2.0 | 12 | 62.3% | 64/144 | 44.4% | 0 | 151 | 0 | 90/33499 | 0/3235 | 0 |
| abc.ShadowTeam 3.83 | 12 | 73.8% | 115/144 | 79.9% | 0 | 285 | 0 | 147/38388 | 0/3770 | 0 |
| rz.AlephTeam 0.34 | 12 | 68.1% | 96/144 | 66.7% | 0 | 240 | 0 | 122/38009 | 0/3559 | 0 |
| ustimaw.NightmareTeam 3.3 | 12 | 55.1% | 116/144 | 80.6% | 0 | 131 | 0 | 415/18273 | 0/2672 | 0 |
| ags.polylunar.Polylunar 1.6 | 12 | 60.6% | 119/144 | 82.6% | 0 | 40 | 0 | 842/14083 | 0/2962 | 0 |
| rz.GlowingHawks 0.2 | 12 | 86.0% | 142/144 | 98.6% | 0 | 430 | 0 | 93/35987 | 0/4213 | 0 |
| davidalves.PhoenixTeam 0.54 | 12 | 83.1% | 132/144 | 91.7% | 0 | 176 | 0 | 148/34870 | 0/4091 | 0 |
| bvh.team.Valkiries 1.0 | 12 | 87.4% | 144/144 | 100.0% | 0 | 185 | 0 | 186/38778 | 0/4159 | 0 |
| myl.micro.TroodonPack 1.10 | 12 | 90.9% | 144/144 | 100.0% | 0 | 50 | 0 | 133/26657 | 0/4253 | 0 |
| vuen.Bakery 2.51 | 12 | 93.9% | 144/144 | 100.0% | 0 | 131 | 0 | 172/28736 | 0/4315 | 0 |
| **All** | 144 | 72.9% | 1323/1728 | 76.6% | 0 | 2541 | 0 | 2631/383645 | 0/43183 | 0 |

Members' team records (sums): teammate hits 3668, teammate bullet hits 46278, teammate collisions 6, shots held for the fire lane 36080, reports merged 21257422, drives fenced 472.
Engine's count of our bullets that hit one of our own members: 4545.

Focus fire: per round, the share of our bullet damage that landed on the most-hit enemy (rounds where we did damage; ramming is not counted).

| Opponent team | Rounds | Focus fire |
|---|---|---|
| cz.libors.OgiTeam v1 | 144 | 33.1% |
| mn.CombatTeam 3.25.0 | 144 | 31.4% |
| cb.fire.FirestarterTeam 2.0 | 144 | 32.7% |
| abc.ShadowTeam 3.83 | 144 | 32.0% |
| rz.AlephTeam 0.34 | 144 | 32.8% |
| ustimaw.NightmareTeam 3.3 | 144 | 33.0% |
| ags.polylunar.Polylunar 1.6 | 144 | 32.3% |
| rz.GlowingHawks 0.2 | 144 | 33.6% |
| davidalves.PhoenixTeam 0.54 | 144 | 33.0% |
| bvh.team.Valkiries 1.0 | 144 | 34.4% |
| myl.micro.TroodonPack 1.10 | 144 | 31.4% |
| vuen.Bakery 2.51 | 144 | 32.4% |
| **All** | 1728 | 32.7% |

Data files written (any battle): abc\Shadow.data\Shadow.properties, hadur117\Hadur.data\health.hc
