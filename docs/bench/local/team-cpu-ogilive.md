# Team bench

cz.libors.OgiTeam v1 against each team in turn, 12 rounds a battle, 1200x1200.

robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 12. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 6 over 132 battles (0.0 per battle, most in one battle 1). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

| Opponent team | Battles | Score share | Rounds won | Survival | Faults | Skipped | LINK rejects | In-lane shots | Count < truth | Stray shelf files |
|---|---|---|---|---|---|---|---|---|---|---|
| mn.CombatTeam 3.25.0 | 12 | 63.9% | 96/144 | 66.7% | 0 | 1 | 0 | 316/37171 | 0/0 | 0 |
| cb.fire.FirestarterTeam 2.0 | 12 | 58.1% | 72/144 | 50.0% | 0 | 0 | 0 | 248/36128 | 0/0 | 0 |
| abc.ShadowTeam 3.83 | 12 | 68.1% | 109/144 | 75.7% | 0 | 1 | 0 | 450/34302 | 0/0 | 0 |
| rz.AlephTeam 0.34 | 12 | 70.7% | 116/144 | 80.6% | 0 | 1 | 0 | 400/32831 | 0/0 | 0 |
| ustimaw.NightmareTeam 3.3 | 12 | 62.7% | 141/144 | 97.9% | 0 | 0 | 0 | 890/17430 | 0/0 | 0 |
| ags.polylunar.Polylunar 1.6 | 12 | 64.3% | 141/144 | 97.9% | 0 | 1 | 0 | 1111/13567 | 0/0 | 0 |
| rz.GlowingHawks 0.2 | 12 | 88.0% | 143/144 | 99.3% | 0 | 1 | 0 | 399/29017 | 0/0 | 0 |
| davidalves.PhoenixTeam 0.54 | 12 | 88.2% | 144/144 | 100.0% | 0 | 1 | 0 | 310/28306 | 0/0 | 0 |
| bvh.team.Valkiries 1.0 | 12 | 89.9% | 144/144 | 100.0% | 0 | 0 | 0 | 468/31195 | 0/0 | 0 |
| myl.micro.TroodonPack 1.10 | 12 | 94.3% | 144/144 | 100.0% | 0 | 0 | 0 | 419/24131 | 0/0 | 0 |
| vuen.Bakery 2.51 | 12 | 95.7% | 144/144 | 100.0% | 0 | 0 | 0 | 519/29143 | 0/0 | 0 |
| **All** | 132 | 76.7% | 1394/1584 | 88.0% | 0 | 6 | 0 | 5530/313221 | 0/0 | 0 |

Members' team records (sums): teammate hits 0, teammate bullet hits 0, teammate collisions 0, shots held for the fire lane 0, reports merged 0, drives fenced 0.
Engine's count of our bullets that hit one of our own members: 1893.

Focus fire: per round, the share of our bullet damage that landed on the most-hit enemy (rounds where we did damage; ramming is not counted).

| Opponent team | Rounds | Focus fire |
|---|---|---|
| mn.CombatTeam 3.25.0 | 144 | 30.2% |
| cb.fire.FirestarterTeam 2.0 | 144 | 30.9% |
| abc.ShadowTeam 3.83 | 144 | 30.8% |
| rz.AlephTeam 0.34 | 144 | 33.1% |
| ustimaw.NightmareTeam 3.3 | 144 | 33.7% |
| ags.polylunar.Polylunar 1.6 | 144 | 33.0% |
| rz.GlowingHawks 0.2 | 144 | 35.2% |
| davidalves.PhoenixTeam 0.54 | 144 | 35.1% |
| bvh.team.Valkiries 1.0 | 144 | 35.4% |
| myl.micro.TroodonPack 1.10 | 144 | 31.5% |
| vuen.Bakery 2.51 | 144 | 31.8% |
| **All** | 1584 | 32.8% |

Data files written (any battle): abc\Shadow.data\Shadow.properties
