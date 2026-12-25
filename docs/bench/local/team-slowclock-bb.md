# Team bench

hadur117.HadurTeam 3.27.1bb against each team in turn, 12 rounds a battle, 1200x1200.

robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 12. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 244 over 144 battles (1.7 per battle, most in one battle 7). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 144 battles (0.0 per battle, most in one battle 0).

| Opponent team | Battles | Score share | Rounds won | Survival | Faults | Skipped | LINK rejects | In-lane shots | Count < truth | Stray shelf files |
|---|---|---|---|---|---|---|---|---|---|---|
| cz.libors.OgiTeam v1 | 12 | 46.5% | 25/144 | 17.4% | 0 | 31 | 0 | 125/33525 | 0/2496 | 0 |
| mn.CombatTeam 3.25.0 | 12 | 63.6% | 76/144 | 52.8% | 0 | 35 | 0 | 104/44491 | 0/3347 | 0 |
| cb.fire.FirestarterTeam 2.0 | 12 | 67.3% | 78/144 | 54.2% | 0 | 21 | 0 | 89/32415 | 0/3444 | 0 |
| abc.ShadowTeam 3.83 | 12 | 71.1% | 104/144 | 72.2% | 0 | 32 | 0 | 153/39532 | 0/3662 | 0 |
| rz.AlephTeam 0.34 | 12 | 70.9% | 99/144 | 68.8% | 0 | 33 | 0 | 123/38571 | 0/3678 | 0 |
| ustimaw.NightmareTeam 3.3 | 12 | 55.7% | 114/144 | 79.2% | 0 | 17 | 0 | 476/17295 | 0/2711 | 0 |
| ags.polylunar.Polylunar 1.6 | 12 | 68.3% | 129/144 | 89.6% | 0 | 18 | 0 | 769/14375 | 0/3339 | 0 |
| rz.GlowingHawks 0.2 | 12 | 84.9% | 139/144 | 96.5% | 0 | 17 | 0 | 91/36910 | 0/4156 | 0 |
| davidalves.PhoenixTeam 0.54 | 12 | 85.4% | 138/144 | 95.8% | 0 | 10 | 0 | 120/32849 | 0/4180 | 0 |
| bvh.team.Valkiries 1.0 | 12 | 87.1% | 142/144 | 98.6% | 0 | 11 | 0 | 155/39560 | 0/4144 | 0 |
| myl.micro.TroodonPack 1.10 | 12 | 91.1% | 144/144 | 100.0% | 0 | 11 | 0 | 135/27146 | 0/4277 | 0 |
| vuen.Bakery 2.51 | 12 | 93.8% | 144/144 | 100.0% | 0 | 8 | 0 | 184/27732 | 0/4304 | 0 |
| **All** | 144 | 73.8% | 1332/1728 | 77.1% | 0 | 244 | 0 | 2524/384401 | 0/43738 | 0 |

Members' team records (sums): teammate hits 3671, teammate bullet hits 47401, teammate collisions 10, shots held for the fire lane 36155, reports merged 21568422, drives fenced 877.
Engine's count of our bullets that hit one of our own members: 4599.

Focus fire: per round, the share of our bullet damage that landed on the most-hit enemy (rounds where we did damage; ramming is not counted).

| Opponent team | Rounds | Focus fire |
|---|---|---|
| cz.libors.OgiTeam v1 | 144 | 33.2% |
| mn.CombatTeam 3.25.0 | 144 | 31.1% |
| cb.fire.FirestarterTeam 2.0 | 144 | 32.9% |
| abc.ShadowTeam 3.83 | 144 | 32.0% |
| rz.AlephTeam 0.34 | 144 | 33.4% |
| ustimaw.NightmareTeam 3.3 | 144 | 33.4% |
| ags.polylunar.Polylunar 1.6 | 144 | 32.9% |
| rz.GlowingHawks 0.2 | 144 | 33.5% |
| davidalves.PhoenixTeam 0.54 | 144 | 34.1% |
| bvh.team.Valkiries 1.0 | 144 | 34.6% |
| myl.micro.TroodonPack 1.10 | 144 | 31.1% |
| vuen.Bakery 2.51 | 144 | 32.4% |
| **All** | 1728 | 32.9% |

Data files written (any battle): abc\Shadow.data\Shadow.properties, hadur117\Hadur.data\health.hc
