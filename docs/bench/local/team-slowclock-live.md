# Team bench

hadur117.HadurTeam 3.27.1aa against each team in turn, 12 rounds a battle, 1200x1200.

robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 12. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 239 over 144 battles (1.7 per battle, most in one battle 6). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 144 battles (0.0 per battle, most in one battle 0).

| Opponent team | Battles | Score share | Rounds won | Survival | Faults | Skipped | LINK rejects | In-lane shots | Count < truth | Stray shelf files |
|---|---|---|---|---|---|---|---|---|---|---|
| cz.libors.OgiTeam v1 | 12 | 45.4% | 27/144 | 18.8% | 0 | 35 | 0 | 130/32975 | 0/2442 | 0 |
| mn.CombatTeam 3.25.0 | 12 | 66.5% | 85/144 | 59.0% | 0 | 26 | 0 | 129/42690 | 0/3456 | 0 |
| cb.fire.FirestarterTeam 2.0 | 12 | 65.3% | 78/144 | 54.2% | 0 | 17 | 0 | 75/31248 | 0/3350 | 0 |
| abc.ShadowTeam 3.83 | 12 | 71.4% | 102/144 | 70.8% | 0 | 24 | 0 | 148/39333 | 0/3686 | 0 |
| rz.AlephTeam 0.34 | 12 | 69.0% | 94/144 | 65.3% | 0 | 35 | 0 | 100/37626 | 0/3601 | 0 |
| ustimaw.NightmareTeam 3.3 | 12 | 57.5% | 120/144 | 83.3% | 0 | 19 | 0 | 456/17969 | 0/2796 | 0 |
| ags.polylunar.Polylunar 1.6 | 12 | 66.9% | 130/144 | 90.3% | 0 | 24 | 0 | 819/14615 | 0/3269 | 0 |
| rz.GlowingHawks 0.2 | 12 | 84.2% | 140/144 | 97.2% | 0 | 16 | 0 | 89/36162 | 0/4121 | 0 |
| davidalves.PhoenixTeam 0.54 | 12 | 84.1% | 137/144 | 95.1% | 0 | 9 | 0 | 135/33794 | 0/4132 | 0 |
| bvh.team.Valkiries 1.0 | 12 | 86.9% | 143/144 | 99.3% | 0 | 14 | 0 | 146/38845 | 0/4132 | 0 |
| myl.micro.TroodonPack 1.10 | 12 | 90.8% | 144/144 | 100.0% | 0 | 8 | 0 | 127/27077 | 0/4263 | 0 |
| vuen.Bakery 2.51 | 12 | 93.6% | 144/144 | 100.0% | 0 | 12 | 0 | 194/27929 | 0/4299 | 0 |
| **All** | 144 | 73.5% | 1344/1728 | 77.8% | 0 | 239 | 0 | 2548/380263 | 0/43547 | 0 |

Members' team records (sums): teammate hits 3630, teammate bullet hits 45501, teammate collisions 8, shots held for the fire lane 35712, reports merged 21310377, drives fenced 766.
Engine's count of our bullets that hit one of our own members: 4521.

Focus fire: per round, the share of our bullet damage that landed on the most-hit enemy (rounds where we did damage; ramming is not counted).

| Opponent team | Rounds | Focus fire |
|---|---|---|
| cz.libors.OgiTeam v1 | 144 | 33.4% |
| mn.CombatTeam 3.25.0 | 144 | 31.7% |
| cb.fire.FirestarterTeam 2.0 | 144 | 32.9% |
| abc.ShadowTeam 3.83 | 144 | 31.9% |
| rz.AlephTeam 0.34 | 144 | 33.0% |
| ustimaw.NightmareTeam 3.3 | 144 | 33.3% |
| ags.polylunar.Polylunar 1.6 | 144 | 33.1% |
| rz.GlowingHawks 0.2 | 144 | 33.8% |
| davidalves.PhoenixTeam 0.54 | 144 | 34.0% |
| bvh.team.Valkiries 1.0 | 144 | 34.9% |
| myl.micro.TroodonPack 1.10 | 144 | 30.9% |
| vuen.Bakery 2.51 | 144 | 32.3% |
| **All** | 1728 | 32.9% |

Data files written (any battle): abc\Shadow.data\Shadow.properties, hadur117\Hadur.data\health.hc
