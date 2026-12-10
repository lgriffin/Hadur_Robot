# Team bench

hadur117.HadurTeam 3.26aa against each team in turn, 12 rounds a battle, 1200x1200.

robocode.cpu.constant=2660000 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 12. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 381 over 144 battles (2.6 per battle, most in one battle 9). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 144 battles (0.0 per battle, most in one battle 0).

| Opponent team | Battles | Score share | Rounds won | Survival | Faults | Skipped | LINK rejects | In-lane shots | Count < truth | Stray shelf files |
|---|---|---|---|---|---|---|---|---|---|---|
| cz.libors.OgiTeam v1 | 12 | 46.8% | 19/144 | 13.2% | 0 | 54 | 0 | 148/35836 | 0/2538 | 0 |
| mn.CombatTeam 3.25.0 | 12 | 67.5% | 87/144 | 60.4% | 0 | 55 | 0 | 104/43335 | 0/3502 | 0 |
| cb.fire.FirestarterTeam 2.0 | 12 | 63.4% | 67/144 | 46.5% | 0 | 44 | 0 | 76/32260 | 0/3298 | 0 |
| abc.ShadowTeam 3.83 | 12 | 73.4% | 108/144 | 75.0% | 0 | 53 | 0 | 170/38729 | 0/3751 | 0 |
| rz.AlephTeam 0.34 | 12 | 66.4% | 84/144 | 58.3% | 0 | 49 | 0 | 84/37090 | 0/3489 | 0 |
| ustimaw.NightmareTeam 3.3 | 12 | 56.0% | 120/144 | 83.3% | 0 | 37 | 0 | 421/18424 | 0/2696 | 0 |
| ags.polylunar.Polylunar 1.6 | 12 | 61.8% | 126/144 | 87.5% | 0 | 20 | 0 | 799/14283 | 0/3013 | 0 |
| rz.GlowingHawks 0.2 | 12 | 84.6% | 141/144 | 97.9% | 0 | 12 | 0 | 87/36231 | 0/4134 | 0 |
| davidalves.PhoenixTeam 0.54 | 12 | 85.7% | 142/144 | 98.6% | 0 | 14 | 0 | 118/33371 | 0/4197 | 0 |
| bvh.team.Valkiries 1.0 | 12 | 87.5% | 143/144 | 99.3% | 0 | 18 | 0 | 175/38834 | 0/4162 | 0 |
| myl.micro.TroodonPack 1.10 | 12 | 91.3% | 144/144 | 100.0% | 0 | 12 | 0 | 134/27469 | 0/4268 | 0 |
| vuen.Bakery 2.51 | 12 | 94.2% | 144/144 | 100.0% | 0 | 13 | 0 | 203/27752 | 0/4295 | 0 |
| **All** | 144 | 73.2% | 1325/1728 | 76.7% | 0 | 381 | 0 | 2519/383614 | 0/43343 | 0 |

Members' team records (sums): teammate hits 3652, teammate bullet hits 46215, teammate collisions 18, shots held for the fire lane 35618, reports merged 21385904, drives fenced 715.
Engine's count of our bullets that hit one of our own members: 4518.

Focus fire: per round, the share of our bullet damage that landed on the most-hit enemy (rounds where we did damage; ramming is not counted).

| Opponent team | Rounds | Focus fire |
|---|---|---|
| cz.libors.OgiTeam v1 | 144 | 33.2% |
| mn.CombatTeam 3.25.0 | 144 | 31.0% |
| cb.fire.FirestarterTeam 2.0 | 144 | 33.0% |
| abc.ShadowTeam 3.83 | 144 | 31.8% |
| rz.AlephTeam 0.34 | 144 | 33.3% |
| ustimaw.NightmareTeam 3.3 | 144 | 32.1% |
| ags.polylunar.Polylunar 1.6 | 144 | 33.2% |
| rz.GlowingHawks 0.2 | 144 | 34.4% |
| davidalves.PhoenixTeam 0.54 | 144 | 33.9% |
| bvh.team.Valkiries 1.0 | 144 | 33.8% |
| myl.micro.TroodonPack 1.10 | 144 | 31.3% |
| vuen.Bakery 2.51 | 144 | 32.1% |
| **All** | 1728 | 32.8% |

Data files written (any battle): abc\Shadow.data\Shadow.properties, hadur117\Hadur.data\health.hc
