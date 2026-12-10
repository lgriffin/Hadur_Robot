# Team CPU-constant read

Reference arm `pc`. Share in points of score, skips are turns skipped a battle. 11 teams in every arm, each with all 12 battles in every arm.

Left out: cz.libors.OgiTeam v1 (missing from an arm).

| Team | pc share | pc skips | live share | live skips | ogipc share | ogipc skips | ogilive share | ogilive skips | live - pc share | live - pc skips | ogipc - pc share | ogipc - pc skips | ogilive - pc share | ogilive - pc skips |
|---|---|---|---|---|---|---|---|---|---|---|---|---|---|---|
| mn.CombatTeam 3.25.0 | 67.0 | 35.6 | 65.7 | 3.6 | 66.4 | 1.6 | 63.9 | 0.1 | -1.3 | -32.0 | -0.6 | -34.0 | -3.1 | -35.5 |
| cb.fire.FirestarterTeam 2.0 | 63.3 | 12.7 | 65.2 | 1.8 | 56.2 | 0.8 | 58.1 | 0.0 | +1.9 | -10.8 | -7.1 | -11.9 | -5.2 | -12.7 |
| abc.ShadowTeam 3.83 | 74.3 | 21.2 | 71.4 | 2.7 | 68.7 | 1.1 | 68.1 | 0.1 | -2.9 | -18.5 | -5.6 | -20.1 | -6.2 | -21.1 |
| rz.AlephTeam 0.34 | 68.4 | 21.6 | 67.5 | 2.8 | 72.4 | 1.2 | 70.7 | 0.1 | -0.9 | -18.8 | +4.0 | -20.3 | +2.3 | -21.5 |
| ustimaw.NightmareTeam 3.3 | 58.0 | 7.6 | 56.2 | 2.0 | 62.0 | 1.0 | 62.7 | 0.0 | -1.8 | -5.6 | +4.0 | -6.6 | +4.7 | -7.6 |
| ags.polylunar.Polylunar 1.6 | 59.2 | 5.2 | 61.5 | 0.8 | 64.3 | 0.8 | 64.3 | 0.1 | +2.3 | -4.4 | +5.1 | -4.3 | +5.1 | -5.1 |
| rz.GlowingHawks 0.2 | 85.1 | 36.5 | 85.1 | 1.0 | 88.2 | 1.5 | 88.0 | 0.1 | +0.0 | -35.5 | +3.1 | -35.0 | +2.9 | -36.4 |
| davidalves.PhoenixTeam 0.54 | 83.9 | 13.0 | 83.8 | 0.8 | 88.4 | 1.0 | 88.2 | 0.1 | -0.1 | -12.2 | +4.5 | -12.0 | +4.3 | -12.9 |
| bvh.team.Valkiries 1.0 | 87.0 | 15.8 | 86.9 | 0.6 | 90.9 | 1.0 | 89.9 | 0.0 | -0.1 | -15.2 | +3.9 | -14.8 | +2.9 | -15.8 |
| myl.micro.TroodonPack 1.10 | 91.5 | 3.2 | 90.9 | 0.5 | 94.0 | 0.9 | 94.3 | 0.0 | -0.6 | -2.8 | +2.5 | -2.3 | +2.8 | -3.2 |
| vuen.Bakery 2.51 | 93.6 | 13.6 | 94.0 | 0.5 | 95.4 | 1.1 | 95.7 | 0.0 | +0.4 | -13.1 | +1.8 | -12.5 | +2.1 | -13.6 |

## Over teams

| Arm | Mean share vs ref (points) | 95% | Mean skips vs ref | 95% | Teams above ref |
|---|---|---|---|---|---|
| live | -0.28 | ± 1.01 | -15.4 | ± 7.1 | 3/11 |
| ogipc | +1.42 | ± 2.79 | -15.8 | ± 7.3 | 8/11 |
| ogilive | +1.15 | ± 2.70 | -16.8 | ± 7.4 | 8/11 |

## Effect on each subject, same teams

| Subject | Test - ref | Mean share (points) | 95% | Mean skips a battle | 95% |
|---|---|---|---|---|---|
| had | live - pc | -0.28 | ± 1.01 | -15.4 | ± 7.1 |
| ogi | ogilive - ogipc | -0.27 | ± 0.80 | -1.0 | ± 0.2 |

had minus ogi: share -0.01 ± 0.96 points, skips -14.3 ± 6.9 a battle, over 11 teams. A negative share difference means the second subject loses less from the change.

A share that moves with the constant by more than its interval means the bench's constant decides the answer; one point of share on one team is 1/47 of the ladder score, 0.021 APS.
