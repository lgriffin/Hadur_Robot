# Team bench

hadur117.HadurTeam 3.27.1aa against each team in turn, 12 rounds a battle, 1200x1200.

robocode.cpu.constant=900000 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 12. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 517523 over 144 battles (3593.9 per battle, most in one battle 5822). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 144 battles (0.0 per battle, most in one battle 0).

| Opponent team | Battles | Score share | Rounds won | Survival | Faults | Skipped | LINK rejects | In-lane shots | Count < truth | Stray shelf files |
|---|---|---|---|---|---|---|---|---|---|---|
| cz.libors.OgiTeam v1 | 12 | 43.9% | 21/144 | 14.6% | 0 | 44306 | 0 | 164/32602 | 0/2399 | 0 |
| mn.CombatTeam 3.25.0 | 12 | 71.6% | 106/144 | 73.6% | 0 | 46398 | 0 | 122/42210 | 0/3693 | 0 |
| cb.fire.FirestarterTeam 2.0 | 12 | 61.9% | 69/144 | 47.9% | 0 | 34464 | 0 | 65/29474 | 0/3225 | 0 |
| abc.ShadowTeam 3.83 | 12 | 68.4% | 93/144 | 64.6% | 0 | 53911 | 0 | 149/37569 | 0/3546 | 0 |
| rz.AlephTeam 0.34 | 12 | 65.9% | 89/144 | 61.8% | 0 | 59100 | 0 | 108/38115 | 0/3504 | 0 |
| ustimaw.NightmareTeam 3.3 | 12 | 55.8% | 112/144 | 77.8% | 0 | 28957 | 0 | 470/17640 | 0/2723 | 0 |
| ags.polylunar.Polylunar 1.6 | 12 | 66.0% | 131/144 | 91.0% | 0 | 18746 | 0 | 856/14294 | 0/3213 | 0 |
| rz.GlowingHawks 0.2 | 12 | 82.9% | 139/144 | 96.5% | 0 | 61514 | 0 | 114/38617 | 0/4110 | 0 |
| davidalves.PhoenixTeam 0.54 | 12 | 82.7% | 133/144 | 92.4% | 0 | 46747 | 0 | 116/33812 | 0/4073 | 0 |
| bvh.team.Valkiries 1.0 | 12 | 86.4% | 143/144 | 99.3% | 0 | 53853 | 0 | 206/39874 | 0/4119 | 0 |
| myl.micro.TroodonPack 1.10 | 12 | 91.0% | 144/144 | 100.0% | 0 | 29655 | 0 | 111/26712 | 0/4281 | 0 |
| vuen.Bakery 2.51 | 12 | 93.5% | 144/144 | 100.0% | 0 | 39872 | 0 | 197/28186 | 0/4315 | 0 |
| **All** | 144 | 72.5% | 1324/1728 | 76.6% | 0 | 517523 | 0 | 2678/379105 | 0/43201 | 0 |

Members' team records (sums): teammate hits 3492, teammate bullet hits 42429, teammate collisions 15, shots held for the fire lane 39778, reports merged 19683962, drives fenced 1179.
Engine's count of our bullets that hit one of our own members: 4501.

Focus fire: per round, the share of our bullet damage that landed on the most-hit enemy (rounds where we did damage; ramming is not counted).

| Opponent team | Rounds | Focus fire |
|---|---|---|
| cz.libors.OgiTeam v1 | 144 | 32.8% |
| mn.CombatTeam 3.25.0 | 144 | 31.5% |
| cb.fire.FirestarterTeam 2.0 | 144 | 33.3% |
| abc.ShadowTeam 3.83 | 144 | 31.8% |
| rz.AlephTeam 0.34 | 144 | 32.5% |
| ustimaw.NightmareTeam 3.3 | 144 | 32.4% |
| ags.polylunar.Polylunar 1.6 | 144 | 32.9% |
| rz.GlowingHawks 0.2 | 144 | 33.5% |
| davidalves.PhoenixTeam 0.54 | 144 | 33.4% |
| bvh.team.Valkiries 1.0 | 144 | 34.5% |
| myl.micro.TroodonPack 1.10 | 144 | 31.0% |
| vuen.Bakery 2.51 | 144 | 32.2% |
| **All** | 1728 | 32.6% |

Data files written (any battle): abc\Shadow.data\Shadow.properties, hadur117\Hadur.data\health.hc
