# Team bench

hadur117.HadurTeam 3.26aa against each team in turn, 12 rounds a battle, 1200x1200.

robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 12. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 223 over 144 battles (1.5 per battle, most in one battle 7). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 144 battles (0.0 per battle, most in one battle 0).

| Opponent team | Battles | Score share | Rounds won | Survival | Faults | Skipped | LINK rejects | In-lane shots | Count < truth | Stray shelf files |
|---|---|---|---|---|---|---|---|---|---|---|
| cz.libors.OgiTeam v1 | 12 | 52.2% | 37/144 | 25.7% | 0 | 20 | 0 | 152/35670 | 0/2749 | 0 |
| mn.CombatTeam 3.25.0 | 12 | 65.7% | 82/144 | 56.9% | 0 | 43 | 0 | 136/43601 | 0/3415 | 0 |
| cb.fire.FirestarterTeam 2.0 | 12 | 65.2% | 73/144 | 50.7% | 0 | 22 | 0 | 95/34122 | 0/3363 | 0 |
| abc.ShadowTeam 3.83 | 12 | 71.4% | 103/144 | 71.5% | 0 | 32 | 0 | 163/40008 | 0/3675 | 0 |
| rz.AlephTeam 0.34 | 12 | 67.5% | 82/144 | 56.9% | 0 | 33 | 0 | 104/37860 | 0/3558 | 0 |
| ustimaw.NightmareTeam 3.3 | 12 | 56.2% | 121/144 | 84.0% | 0 | 24 | 0 | 411/18401 | 0/2700 | 0 |
| ags.polylunar.Polylunar 1.6 | 12 | 61.5% | 125/144 | 86.8% | 0 | 9 | 0 | 857/13853 | 0/3012 | 0 |
| rz.GlowingHawks 0.2 | 12 | 85.1% | 142/144 | 98.6% | 0 | 12 | 0 | 88/36644 | 0/4174 | 0 |
| davidalves.PhoenixTeam 0.54 | 12 | 83.8% | 134/144 | 93.1% | 0 | 9 | 0 | 113/34745 | 0/4136 | 0 |
| bvh.team.Valkiries 1.0 | 12 | 86.9% | 142/144 | 98.6% | 0 | 7 | 0 | 167/39688 | 0/4145 | 0 |
| myl.micro.TroodonPack 1.10 | 12 | 90.9% | 144/144 | 100.0% | 0 | 6 | 0 | 121/27181 | 0/4241 | 0 |
| vuen.Bakery 2.51 | 12 | 94.0% | 144/144 | 100.0% | 0 | 6 | 0 | 198/28151 | 0/4299 | 0 |
| **All** | 144 | 73.4% | 1329/1728 | 76.9% | 0 | 223 | 0 | 2605/389924 | 0/43467 | 0 |

Members' team records (sums): teammate hits 3663, teammate bullet hits 47557, teammate collisions 22, shots held for the fire lane 36117, reports merged 21610010, drives fenced 771.
Engine's count of our bullets that hit one of our own members: 4549.

Focus fire: per round, the share of our bullet damage that landed on the most-hit enemy (rounds where we did damage; ramming is not counted).

| Opponent team | Rounds | Focus fire |
|---|---|---|
| cz.libors.OgiTeam v1 | 144 | 32.2% |
| mn.CombatTeam 3.25.0 | 144 | 31.1% |
| cb.fire.FirestarterTeam 2.0 | 144 | 32.2% |
| abc.ShadowTeam 3.83 | 144 | 32.3% |
| rz.AlephTeam 0.34 | 144 | 32.9% |
| ustimaw.NightmareTeam 3.3 | 144 | 32.3% |
| ags.polylunar.Polylunar 1.6 | 144 | 33.0% |
| rz.GlowingHawks 0.2 | 144 | 34.0% |
| davidalves.PhoenixTeam 0.54 | 144 | 33.2% |
| bvh.team.Valkiries 1.0 | 144 | 34.1% |
| myl.micro.TroodonPack 1.10 | 144 | 31.8% |
| vuen.Bakery 2.51 | 144 | 32.0% |
| **All** | 1728 | 32.6% |

Data files written (any battle): abc\Shadow.data\Shadow.properties, hadur117\Hadur.data\health.hc
