# Team bench

cz.libors.OgiTeam v1 against each team in turn, 12 rounds a battle, 1200x1200.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 12. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 144 over 132 battles (1.1 per battle, most in one battle 5). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

| Opponent team | Battles | Score share | Rounds won | Survival | Faults | Skipped | LINK rejects | In-lane shots | Count < truth | Stray shelf files |
|---|---|---|---|---|---|---|---|---|---|---|
| mn.CombatTeam 3.25.0 | 12 | 66.4% | 104/144 | 72.2% | 0 | 19 | 0 | 336/37605 | 0/0 | 0 |
| cb.fire.FirestarterTeam 2.0 | 12 | 56.2% | 64/144 | 44.4% | 0 | 9 | 0 | 240/35109 | 0/0 | 0 |
| abc.ShadowTeam 3.83 | 12 | 68.7% | 114/144 | 79.2% | 0 | 13 | 0 | 516/34785 | 0/0 | 0 |
| rz.AlephTeam 0.34 | 12 | 72.4% | 120/144 | 83.3% | 0 | 15 | 0 | 387/33891 | 0/0 | 0 |
| ustimaw.NightmareTeam 3.3 | 12 | 62.0% | 144/144 | 100.0% | 0 | 12 | 0 | 967/17199 | 0/0 | 0 |
| ags.polylunar.Polylunar 1.6 | 12 | 64.3% | 137/144 | 95.1% | 0 | 10 | 0 | 1100/13347 | 0/0 | 0 |
| rz.GlowingHawks 0.2 | 12 | 88.2% | 144/144 | 100.0% | 0 | 18 | 0 | 370/29551 | 0/0 | 0 |
| davidalves.PhoenixTeam 0.54 | 12 | 88.4% | 140/144 | 97.2% | 0 | 12 | 0 | 285/28681 | 0/0 | 0 |
| bvh.team.Valkiries 1.0 | 12 | 90.9% | 144/144 | 100.0% | 0 | 12 | 0 | 455/30861 | 0/0 | 0 |
| myl.micro.TroodonPack 1.10 | 12 | 94.0% | 144/144 | 100.0% | 0 | 11 | 0 | 417/23759 | 0/0 | 0 |
| vuen.Bakery 2.51 | 12 | 95.4% | 144/144 | 100.0% | 0 | 13 | 0 | 499/29177 | 0/0 | 0 |
| **All** | 132 | 77.0% | 1399/1584 | 88.3% | 0 | 144 | 0 | 5572/313965 | 0/0 | 0 |

Members' team records (sums): teammate hits 0, teammate bullet hits 0, teammate collisions 0, shots held for the fire lane 0, reports merged 0, drives fenced 0.
Engine's count of our bullets that hit one of our own members: 1913.

Focus fire: per round, the share of our bullet damage that landed on the most-hit enemy (rounds where we did damage; ramming is not counted).

| Opponent team | Rounds | Focus fire |
|---|---|---|
| mn.CombatTeam 3.25.0 | 144 | 31.2% |
| cb.fire.FirestarterTeam 2.0 | 144 | 30.5% |
| abc.ShadowTeam 3.83 | 144 | 30.5% |
| rz.AlephTeam 0.34 | 144 | 33.2% |
| ustimaw.NightmareTeam 3.3 | 144 | 34.1% |
| ags.polylunar.Polylunar 1.6 | 144 | 33.2% |
| rz.GlowingHawks 0.2 | 144 | 35.5% |
| davidalves.PhoenixTeam 0.54 | 144 | 35.2% |
| bvh.team.Valkiries 1.0 | 144 | 35.2% |
| myl.micro.TroodonPack 1.10 | 144 | 30.9% |
| vuen.Bakery 2.51 | 144 | 32.0% |
| **All** | 1584 | 32.8% |

Data files written (any battle): abc\Shadow.data\Shadow.properties
