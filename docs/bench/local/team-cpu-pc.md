# Team bench

hadur117.HadurTeam 3.26aa against each team in turn, 12 rounds a battle, 1200x1200.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 12. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 2530 over 144 battles (17.6 per battle, most in one battle 55). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 144 battles (0.0 per battle, most in one battle 0).

| Opponent team | Battles | Score share | Rounds won | Survival | Faults | Skipped | LINK rejects | In-lane shots | Count < truth | Stray shelf files |
|---|---|---|---|---|---|---|---|---|---|---|
| cz.libors.OgiTeam v1 | 12 | 47.7% | 24/144 | 16.7% | 0 | 300 | 0 | 143/35279 | 0/2561 | 0 |
| mn.CombatTeam 3.25.0 | 12 | 67.0% | 84/144 | 58.3% | 0 | 427 | 0 | 135/45778 | 0/3487 | 0 |
| cb.fire.FirestarterTeam 2.0 | 12 | 63.3% | 64/144 | 44.4% | 0 | 152 | 0 | 74/33623 | 0/3288 | 0 |
| abc.ShadowTeam 3.83 | 12 | 74.3% | 112/144 | 77.8% | 0 | 254 | 0 | 175/38056 | 0/3795 | 0 |
| rz.AlephTeam 0.34 | 12 | 68.4% | 93/144 | 64.6% | 0 | 259 | 0 | 120/38201 | 0/3582 | 0 |
| ustimaw.NightmareTeam 3.3 | 12 | 58.0% | 119/144 | 82.6% | 0 | 91 | 0 | 413/17595 | 0/2796 | 0 |
| ags.polylunar.Polylunar 1.6 | 12 | 59.2% | 117/144 | 81.3% | 0 | 62 | 0 | 803/13925 | 0/2900 | 0 |
| rz.GlowingHawks 0.2 | 12 | 85.1% | 138/144 | 95.8% | 0 | 438 | 0 | 83/36908 | 0/4171 | 0 |
| davidalves.PhoenixTeam 0.54 | 12 | 83.9% | 136/144 | 94.4% | 0 | 156 | 0 | 103/34484 | 0/4124 | 0 |
| bvh.team.Valkiries 1.0 | 12 | 87.0% | 144/144 | 100.0% | 0 | 189 | 0 | 189/39544 | 0/4142 | 0 |
| myl.micro.TroodonPack 1.10 | 12 | 91.5% | 144/144 | 100.0% | 0 | 39 | 0 | 133/26002 | 0/4269 | 0 |
| vuen.Bakery 2.51 | 12 | 93.6% | 144/144 | 100.0% | 0 | 163 | 0 | 202/27815 | 0/4297 | 0 |
| **All** | 144 | 73.2% | 1319/1728 | 76.3% | 0 | 2530 | 0 | 2573/387210 | 0/43412 | 0 |

Members' team records (sums): teammate hits 3690, teammate bullet hits 46785, teammate collisions 4, shots held for the fire lane 36828, reports merged 21387686, drives fenced 726.
Engine's count of our bullets that hit one of our own members: 4578.

Focus fire: per round, the share of our bullet damage that landed on the most-hit enemy (rounds where we did damage; ramming is not counted).

| Opponent team | Rounds | Focus fire |
|---|---|---|
| cz.libors.OgiTeam v1 | 144 | 33.3% |
| mn.CombatTeam 3.25.0 | 144 | 29.8% |
| cb.fire.FirestarterTeam 2.0 | 144 | 32.4% |
| abc.ShadowTeam 3.83 | 144 | 32.0% |
| rz.AlephTeam 0.34 | 144 | 32.7% |
| ustimaw.NightmareTeam 3.3 | 144 | 33.2% |
| ags.polylunar.Polylunar 1.6 | 144 | 32.7% |
| rz.GlowingHawks 0.2 | 144 | 33.9% |
| davidalves.PhoenixTeam 0.54 | 144 | 34.1% |
| bvh.team.Valkiries 1.0 | 144 | 34.5% |
| myl.micro.TroodonPack 1.10 | 144 | 31.4% |
| vuen.Bakery 2.51 | 144 | 32.5% |
| **All** | 1728 | 32.7% |

Data files written (any battle): abc\Shadow.data\Shadow.properties, hadur117\Hadur.data\health.hc
