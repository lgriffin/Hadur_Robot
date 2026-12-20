# Bench suite: melee-census-317.txt

## Melee bench: F01

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 247 over 8 battles (30.9 per battle, most in one battle 38). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.2 | 91.6 | 166 / 280 | 1.76 | 19.6% | 45308 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.1 | 19.6% | 166 |
| voidious.Diamond 1.8.28 | 1.9 | 18.2% | 92 |
| sgp.JollyNinja 3.53 | 3.6 | 11.0% | 15 |
| simonton.nano.WeekendObsession_Melee 1.0 | 3.9 | 11.2% | 5 |
| lorneswork.Predator 1.0 | 4.9 | 10.1% | 1 |
| mz.MicroGodMelee 1 | 5.6 | 9.6% | 1 |
| adt.Ar2 1.0 | 7.0 | 7.7% | 1 |
| kawigi.sbf.FloodSonnet 0.9 | 8.1 | 5.2% | 0 |
| skm.butterfly 1.0 | 8.9 | 4.5% | 0 |
| mym.EdgeStalker 1.0 | 10.0 | 2.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.1 | 93.0 | 20 / 35 | 5352 |
| 2 | 2 | 68.1 | 87.0 | 14 / 35 | 5196 |
| 3 | 1 | 70.2 | 89.5 | 24 / 35 | 5633 |
| 4 | 1 | 70.6 | 92.7 | 25 / 35 | 5613 |
| 5 | 1 | 70.3 | 91.4 | 20 / 35 | 5754 |
| 6 | 1 | 72.1 | 95.6 | 25 / 35 | 6412 |
| 7 | 1 | 70.2 | 91.4 | 21 / 35 | 5629 |
| 8 | 1 | 70.1 | 92.1 | 17 / 35 | 5719 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| voidious.Diamond 1.8.28 | 175 | 66% |
| sgp.JollyNinja 3.53 | 28 | 71% |
| simonton.nano.WeekendObsession_Melee 1.0 | 15 | 87% |
| mz.MicroGodMelee 1 | 9 | 100% |
| lorneswork.Predator 1.0 | 6 | 100% |
| skm.butterfly 1.0 | 1 | 100% |
| mym.EdgeStalker 1.0 | 1 | 100% |
| adt.Ar2 1.0 | 1 | 100% |

Hadur died in 115 of 280 rounds, at a mean tick of 1374. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| voidious.Diamond 1.8.28 | 68 | 59% | 195 |
| sgp.JollyNinja 3.53 | 17 | 15% | 28 |
| simonton.nano.WeekendObsession_Melee 1.0 | 16 | 14% | 27 |
| lorneswork.Predator 1.0 | 8 | 7% | 13 |
| mz.MicroGodMelee 1 | 5 | 4% | 13 |
| adt.Ar2 1.0 | 0 | 0% | 1 |
| kawigi.sbf.FloodSonnet 0.9 | 0 | 0% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 264 rounds): 179241 melee ticks, 359103 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 57 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 57 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 56632 sent, 50151 reached their opponent, 9360 virtual hits (18.7% of those reached).

## Melee bench: F02

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 263 over 8 battles (32.9 per battle, most in one battle 39). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.8 | 88.7 | 164 / 280 | 2.02 | 19.6% | 42501 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 19.6% | 164 |
| pulsar.PulsarMax 0.8.9 | 2.4 | 14.1% | 46 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 2.6 | 13.7% | 31 |
| lrem.micro.SpikeSoldier 0.4 | 4.3 | 10.7% | 0 |
| com.cohesiva.robocode.ManOwaR 1.0 | 4.9 | 10.3% | 17 |
| fnc.bandit.Bandit 5.2.0 | 6.8 | 8.1% | 2 |
| sch.Simone 0.3d | 7.0 | 7.6% | 9 |
| Noran.BitchingElk 0.054 | 7.3 | 7.5% | 8 |
| stelo.PatternRobot 1.0 | 8.9 | 5.1% | 2 |
| fullsail.SweetTea 1.1 | 10.0 | 3.3% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.6 | 88.9 | 18 / 35 | 5438 |
| 2 | 1 | 68.4 | 84.4 | 19 / 35 | 4972 |
| 3 | 1 | 70.2 | 87.6 | 19 / 35 | 5504 |
| 4 | 1 | 69.6 | 87.9 | 17 / 35 | 5506 |
| 5 | 1 | 70.2 | 89.5 | 23 / 35 | 5158 |
| 6 | 1 | 70.9 | 93.0 | 25 / 35 | 5496 |
| 7 | 1 | 68.9 | 85.7 | 21 / 35 | 5154 |
| 8 | 1 | 70.5 | 92.1 | 22 / 35 | 5273 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| pulsar.PulsarMax 0.8.9 | 72 | 72% |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 68 | 79% |
| com.cohesiva.robocode.ManOwaR 1.0 | 28 | 79% |
| Noran.BitchingElk 0.054 | 17 | 82% |
| sch.Simone 0.3d | 9 | 100% |
| lrem.micro.SpikeSoldier 0.4 | 6 | 100% |
| fnc.bandit.Bandit 5.2.0 | 4 | 100% |
| stelo.PatternRobot 1.0 | 3 | 100% |

Hadur died in 116 of 280 rounds, at a mean tick of 940. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pulsar.PulsarMax 0.8.9 | 48 | 41% | 89 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 27 | 23% | 83 |
| com.cohesiva.robocode.ManOwaR 1.0 | 13 | 11% | 40 |
| lrem.micro.SpikeSoldier 0.4 | 10 | 9% | 17 |
| sch.Simone 0.3d | 8 | 7% | 17 |
| Noran.BitchingElk 0.054 | 6 | 5% | 21 |
| stelo.PatternRobot 1.0 | 3 | 3% | 5 |
| fnc.bandit.Bandit 5.2.0 | 1 | 1% | 8 |

Posture (Hadur's M records, 264 rounds): 219916 melee ticks, 70383 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 64 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 64 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 75792 sent, 69347 reached their opponent, 10878 virtual hits (15.7% of those reached).

## Melee bench: F03

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 214 over 8 battles (26.8 per battle, most in one battle 31). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.2 | 94.6 | 239 / 280 | 1.49 | 21.7% | 54500 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 21.7% | 239 |
| radnor.DoctorBob 1.42 | 2.4 | 13.9% | 18 |
| kawigi.nano.Lib 1.0 | 3.0 | 12.9% | 6 |
| vuen.Cake 2.51 | 3.6 | 12.7% | 12 |
| urdos.URDOS 1.3 | 5.0 | 9.2% | 3 |
| adt.Ar1 2.1 | 6.1 | 7.2% | 0 |
| oa.weak.FlyMk1 0.1 | 7.3 | 6.3% | 1 |
| ghent.ArthurPanzergon 1.0.0 | 8.0 | 5.9% | 0 |
| de.simpleworks.robocode.bots.swiBot 1.0 | 9.1 | 5.3% | 1 |
| bwbaugh.nano.Tirunculus 0.0.0a | 9.5 | 5.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.5 | 94.9 | 31 / 35 | 6872 |
| 2 | 1 | 72.0 | 92.1 | 31 / 35 | 6964 |
| 3 | 1 | 72.4 | 97.5 | 30 / 35 | 6756 |
| 4 | 1 | 72.1 | 92.7 | 28 / 35 | 6986 |
| 5 | 1 | 72.4 | 94.3 | 30 / 35 | 6915 |
| 6 | 1 | 72.5 | 97.8 | 31 / 35 | 6522 |
| 7 | 1 | 71.4 | 91.7 | 28 / 35 | 6753 |
| 8 | 1 | 72.3 | 95.6 | 30 / 35 | 6732 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| vuen.Cake 2.51 | 102 | 94% |
| radnor.DoctorBob 1.42 | 75 | 97% |
| kawigi.nano.Lib 1.0 | 64 | 98% |
| oa.weak.FlyMk1 0.1 | 4 | 75% |
| urdos.URDOS 1.3 | 3 | 100% |
| adt.Ar1 2.1 | 1 | 100% |

Hadur died in 41 of 280 rounds, at a mean tick of 665. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| radnor.DoctorBob 1.42 | 15 | 37% | 84 |
| vuen.Cake 2.51 | 10 | 24% | 109 |
| bwbaugh.nano.Tirunculus 0.0.0a | 5 | 12% | 5 |
| kawigi.nano.Lib 1.0 | 4 | 10% | 47 |
| urdos.URDOS 1.3 | 4 | 10% | 12 |
| oa.weak.FlyMk1 0.1 | 2 | 5% | 6 |
| ghent.ArthurPanzergon 1.0.0 | 1 | 2% | 3 |
| de.simpleworks.robocode.bots.swiBot 1.0 | 0 | 0% | 6 |
| adt.Ar1 2.1 | 0 | 0% | 4 |

Posture (Hadur's M records, 266 rounds): 168558 melee ticks, 57866 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 97 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 97 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 49686 sent, 43277 reached their opponent, 10613 virtual hits (24.5% of those reached).

## Melee bench: F04

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 156 over 8 battles (19.5 per battle, most in one battle 24). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.1 | 87.1 | 55 / 280 | 2.16 | 18.2% | 46810 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 22.3% | 202 |
| hadur117.Hadur 3.26aa | 2.0 | 18.2% | 55 |
| apc.LeeroyJenkins2 1.0 | 3.0 | 13.8% | 12 |
| TNT.TNT 0.99.1 | 4.0 | 10.8% | 10 |
| josago.Jorgito 0.16 | 5.0 | 8.8% | 1 |
| css.Delitioner 0.11 | 6.1 | 7.0% | 1 |
| tj.zombie1n 1.0.1 | 7.1 | 6.3% | 0 |
| rampancy.Durandal 2.1d | 7.8 | 5.6% | 0 |
| sp.Nanos.Ember 1.1 | 9.3 | 3.7% | 0 |
| spin.Bugstard 0.012b | 9.8 | 3.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 69.8 | 88.9 | 10 / 35 | 5868 |
| 2 | 2 | 66.9 | 82.5 | 0 / 35 | 5462 |
| 3 | 2 | 69.5 | 88.9 | 8 / 35 | 5950 |
| 4 | 2 | 69.2 | 87.3 | 6 / 35 | 5859 |
| 5 | 2 | 69.5 | 88.3 | 11 / 35 | 5718 |
| 6 | 2 | 69.6 | 88.3 | 7 / 35 | 6195 |
| 7 | 2 | 69.5 | 87.0 | 8 / 35 | 5908 |
| 8 | 2 | 68.9 | 86.0 | 5 / 35 | 5850 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 176 | 20% |
| apc.LeeroyJenkins2 1.0 | 17 | 59% |
| TNT.TNT 0.99.1 | 16 | 50% |
| tj.zombie1n 1.0.1 | 1 | 100% |

Hadur died in 227 of 280 rounds, at a mean tick of 2230. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 163 | 72% | 200 |
| apc.LeeroyJenkins2 1.0 | 34 | 15% | 42 |
| TNT.TNT 0.99.1 | 19 | 8% | 26 |
| josago.Jorgito 0.16 | 6 | 3% | 6 |
| css.Delitioner 0.11 | 3 | 1% | 4 |
| rampancy.Durandal 2.1d | 1 | 0% | 1 |
| sp.Nanos.Ember 1.1 | 0 | 0% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 266 rounds): 251366 melee ticks, 356525 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 66 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 66 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 75654 sent, 69064 reached their opponent, 9680 virtual hits (14.0% of those reached).

## Melee bench: F05

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 182 over 8 battles (22.8 per battle, most in one battle 31). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.0 | 80.8 | 70 / 280 | 2.73 | 16.3% | 35310 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| cb.fire.Firestarter 2.0f | 1.6 | 17.2% | 117 |
| justin.DemonicRage 3.4 | 1.9 | 17.0% | 74 |
| hadur117.Hadur 3.26aa | 2.5 | 16.3% | 70 |
| wompi.Numbat 2.1 | 4.0 | 12.4% | 10 |
| axeBots.HataMoto 3.09 | 5.5 | 9.0% | 8 |
| ms.Ares 0.19 | 5.5 | 9.1% | 1 |
| supersample.SuperBoxBot 1.0 | 7.5 | 5.8% | 0 |
| davidalves.net.DuelistMicroMelee 1.4 | 7.6 | 5.3% | 0 |
| Queens_teamrobot.UltraRazor 1.0 | 9.4 | 3.9% | 0 |
| GarmBox.Oranges 1.0 | 9.5 | 3.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 3 | 64.0 | 75.9 | 6 / 35 | 4089 |
| 2 | 1 | 67.8 | 85.4 | 13 / 35 | 4858 |
| 3 | 3 | 66.3 | 80.3 | 9 / 35 | 4459 |
| 4 | 3 | 67.5 | 83.8 | 8 / 35 | 4955 |
| 5 | 2 | 65.5 | 83.2 | 8 / 35 | 3942 |
| 6 | 3 | 64.3 | 75.6 | 7 / 35 | 4045 |
| 7 | 2 | 67.2 | 85.1 | 11 / 35 | 4441 |
| 8 | 3 | 65.3 | 77.1 | 8 / 35 | 4521 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| justin.DemonicRage 3.4 | 57 | 53% |
| cb.fire.Firestarter 2.0f | 47 | 38% |
| wompi.Numbat 2.1 | 21 | 86% |
| axeBots.HataMoto 3.09 | 4 | 75% |
| supersample.SuperBoxBot 1.0 | 1 | 100% |

Hadur died in 210 of 280 rounds, at a mean tick of 992. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| justin.DemonicRage 3.4 | 85 | 40% | 114 |
| cb.fire.Firestarter 2.0f | 72 | 34% | 93 |
| wompi.Numbat 2.1 | 30 | 14% | 45 |
| axeBots.HataMoto 3.09 | 11 | 5% | 12 |
| ms.Ares 0.19 | 8 | 4% | 10 |
| supersample.SuperBoxBot 1.0 | 3 | 1% | 5 |
| davidalves.net.DuelistMicroMelee 1.4 | 1 | 0% | 1 |

Posture (Hadur's M records, 271 rounds): 211651 melee ticks, 98909 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 56 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (271 rounds): longest scan gap while four or more were alive 56 ticks (271 rounds over 8); rounds whose longest gap at any count was over 8: 271; robots dropped as dead without a death event: 0.

Targeting waves (271 rounds): 62677 sent, 55842 reached their opponent, 8974 virtual hits (16.1% of those reached).

## Melee bench: F06

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 223 over 8 battles (27.9 per battle, most in one battle 33). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.5 | 92.7 | 210 / 280 | 1.66 | 20.9% | 46674 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 20.9% | 210 |
| jekl.StoneGhost 0.7 | 2.1 | 14.5% | 19 |
| origin.SleepSiphon 1.7b | 3.0 | 13.0% | 30 |
| pe.minimelee.SandboxMiniMelee 1.1 | 3.9 | 11.7% | 15 |
| mld.Wisdom 1.0 | 5.3 | 10.0% | 2 |
| gg.Wolverine 2.0 | 5.8 | 8.4% | 3 |
| ers.nano.hawk.HawkLA 3.0m | 7.4 | 6.7% | 1 |
| DBall.NUKE 0.1 | 7.9 | 6.3% | 0 |
| spinnercat.Omen 1.0 | 8.8 | 5.7% | 0 |
| sample.Fire 1.0 | 10.0 | 2.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.2 | 93.7 | 26 / 35 | 6356 |
| 2 | 1 | 71.2 | 91.4 | 26 / 35 | 5667 |
| 3 | 1 | 70.6 | 90.5 | 24 / 35 | 5689 |
| 4 | 1 | 72.8 | 96.5 | 30 / 35 | 5912 |
| 5 | 1 | 71.2 | 91.7 | 25 / 35 | 5763 |
| 6 | 1 | 70.0 | 88.6 | 24 / 35 | 5322 |
| 7 | 1 | 71.8 | 92.4 | 26 / 35 | 5887 |
| 8 | 1 | 72.5 | 96.5 | 29 / 35 | 6078 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| jekl.StoneGhost 0.7 | 96 | 98% |
| origin.SleepSiphon 1.7b | 62 | 90% |
| pe.minimelee.SandboxMiniMelee 1.1 | 36 | 83% |
| gg.Wolverine 2.0 | 15 | 93% |
| ers.nano.hawk.HawkLA 3.0m | 13 | 100% |
| mld.Wisdom 1.0 | 2 | 50% |
| DBall.NUKE 0.1 | 2 | 100% |

Hadur died in 71 of 280 rounds, at a mean tick of 814. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| origin.SleepSiphon 1.7b | 23 | 32% | 77 |
| pe.minimelee.SandboxMiniMelee 1.1 | 17 | 24% | 53 |
| jekl.StoneGhost 0.7 | 16 | 23% | 92 |
| gg.Wolverine 2.0 | 7 | 10% | 20 |
| mld.Wisdom 1.0 | 6 | 8% | 15 |
| ers.nano.hawk.HawkLA 3.0m | 1 | 1% | 17 |
| spinnercat.Omen 1.0 | 1 | 1% | 2 |
| DBall.NUKE 0.1 | 0 | 0% | 4 |

Posture (Hadur's M records, 265 rounds): 192016 melee ticks, 64822 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 41 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 41 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 58460 sent, 52129 reached their opponent, 10790 virtual hits (20.7% of those reached).

## Melee bench: F07

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 176 over 8 battles (22.0 per battle, most in one battle 26). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.6 | 94.4 | 186 / 280 | 1.50 | 21.8% | 55965 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 21.8% | 186 |
| rsalesc.melee.Monk 0.3.6c | 2.4 | 16.7% | 45 |
| rtk.Tachikoma 1.0 | 2.6 | 16.4% | 33 |
| oog.melee.CapuletDroid 1.1 | 4.4 | 11.1% | 7 |
| franzor.Lizt 1.3.1 | 4.6 | 10.5% | 9 |
| lrem.micro.MoggFanatic 0.2 | 6.4 | 7.8% | 0 |
| exauge.GateKeeper 1.1.121g | 6.6 | 7.6% | 0 |
| skm.PateranBotlock2 1.0 | 8.0 | 4.5% | 0 |
| sample.Target 1.0 | 9.1 | 2.2% | 0 |
| drd.Dreadknoght 0.9 | 9.9 | 1.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.5 | 95.2 | 25 / 35 | 6764 |
| 2 | 1 | 73.3 | 92.7 | 22 / 35 | 7139 |
| 3 | 1 | 74.6 | 97.5 | 28 / 35 | 7338 |
| 4 | 1 | 74.3 | 95.9 | 27 / 35 | 7235 |
| 5 | 1 | 72.4 | 91.7 | 20 / 35 | 6133 |
| 6 | 1 | 73.8 | 94.0 | 23 / 35 | 7121 |
| 7 | 1 | 73.4 | 94.3 | 20 / 35 | 7016 |
| 8 | 1 | 73.6 | 94.3 | 21 / 35 | 7219 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rtk.Tachikoma 1.0 | 125 | 79% |
| rsalesc.melee.Monk 0.3.6c | 72 | 63% |
| oog.melee.CapuletDroid 1.1 | 29 | 90% |
| franzor.Lizt 1.3.1 | 24 | 63% |
| lrem.micro.MoggFanatic 0.2 | 1 | 100% |

Hadur died in 94 of 280 rounds, at a mean tick of 1483. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rtk.Tachikoma 1.0 | 40 | 43% | 141 |
| rsalesc.melee.Monk 0.3.6c | 33 | 35% | 87 |
| franzor.Lizt 1.3.1 | 11 | 12% | 3 |
| oog.melee.CapuletDroid 1.1 | 8 | 9% | 43 |
| lrem.micro.MoggFanatic 0.2 | 1 | 1% | 4 |
| exauge.GateKeeper 1.1.121g | 1 | 1% | 1 |

Posture (Hadur's M records, 264 rounds): 240861 melee ticks, 179258 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 42 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 32 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 70184 sent, 63811 reached their opponent, 12152 virtual hits (19.0% of those reached).

## Melee bench: F08

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 290 over 8 battles (36.3 per battle, most in one battle 41). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.3 | 92.4 | 197 / 280 | 1.68 | 20.3% | 42654 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 20.3% | 197 |
| tm.Yuugao 1.0 | 2.3 | 13.1% | 30 |
| shrub.Vapour v159 | 2.9 | 12.8% | 27 |
| Krabb.sliNk.Garm 0.9u | 4.0 | 10.9% | 13 |
| com.spp.robocode.MostlyHarmless 010 | 4.9 | 10.0% | 9 |
| jwst.DAD.DarkAndDarker 1.1 | 6.3 | 8.2% | 4 |
| m3thos.Eva00 1.1 | 6.8 | 7.8% | 0 |
| qualidafial.MajorDick 1.0.1 | 8.1 | 6.6% | 0 |
| SHAM.WOW 1.4 | 9.3 | 5.4% | 0 |
| zyx.nano.BacillusComma 1.0 | 9.6 | 4.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.4 | 92.4 | 22 / 35 | 5066 |
| 2 | 1 | 71.0 | 94.9 | 27 / 35 | 5212 |
| 3 | 1 | 70.7 | 91.7 | 23 / 35 | 5575 |
| 4 | 1 | 69.9 | 90.2 | 23 / 35 | 5276 |
| 5 | 1 | 70.9 | 94.3 | 25 / 35 | 5395 |
| 6 | 1 | 71.1 | 95.2 | 27 / 35 | 5483 |
| 7 | 1 | 72.0 | 96.8 | 31 / 35 | 5602 |
| 8 | 1 | 67.5 | 83.8 | 19 / 35 | 5045 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| tm.Yuugao 1.0 | 73 | 88% |
| shrub.Vapour v159 | 64 | 75% |
| Krabb.sliNk.Garm 0.9u | 44 | 75% |
| com.spp.robocode.MostlyHarmless 010 | 32 | 94% |
| jwst.DAD.DarkAndDarker 1.1 | 14 | 93% |
| m3thos.Eva00 1.1 | 5 | 100% |
| qualidafial.MajorDick 1.0.1 | 4 | 100% |

Hadur died in 85 of 280 rounds, at a mean tick of 883. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| shrub.Vapour v159 | 28 | 33% | 76 |
| tm.Yuugao 1.0 | 18 | 21% | 78 |
| com.spp.robocode.MostlyHarmless 010 | 15 | 18% | 47 |
| Krabb.sliNk.Garm 0.9u | 14 | 16% | 41 |
| jwst.DAD.DarkAndDarker 1.1 | 5 | 6% | 22 |
| SHAM.WOW 1.4 | 2 | 2% | 4 |
| m3thos.Eva00 1.1 | 1 | 1% | 8 |
| zyx.nano.BacillusComma 1.0 | 1 | 1% | 3 |
| qualidafial.MajorDick 1.0.1 | 1 | 1% | 1 |

Posture (Hadur's M records, 266 rounds): 192822 melee ticks, 61999 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 63 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 63 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 61993 sent, 55158 reached their opponent, 9420 virtual hits (17.1% of those reached).

## Melee bench: F09

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 238 over 8 battles (29.8 per battle, most in one battle 46). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.1 | 80.8 | 121 / 280 | 2.73 | 16.8% | 31942 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.5 | 16.8% | 121 |
| positive.Portia 1.26e | 1.8 | 16.7% | 98 |
| kc.micro.Figment 1.0 | 2.8 | 14.3% | 36 |
| pedersen.Grishnakh 1.0 | 4.5 | 10.5% | 13 |
| yagami.Tidus 0.11 | 4.6 | 10.9% | 2 |
| mc2.enemy.Original 0.9 | 5.9 | 9.2% | 9 |
| dft.Calliope 5.6 | 7.0 | 7.2% | 1 |
| step.nanoPri 1.0 | 8.5 | 5.6% | 0 |
| robar.nano.Assertive_Melee 0.2 | 8.9 | 4.8% | 0 |
| rdm.Dueler 0.4x | 9.6 | 4.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 63.5 | 73.3 | 13 / 35 | 3542 |
| 2 | 1 | 67.9 | 86.7 | 20 / 35 | 4019 |
| 3 | 2 | 64.9 | 76.8 | 12 / 35 | 3842 |
| 4 | 2 | 64.6 | 78.4 | 12 / 35 | 3710 |
| 5 | 1 | 66.1 | 81.0 | 17 / 35 | 3919 |
| 6 | 1 | 67.0 | 83.8 | 16 / 35 | 4256 |
| 7 | 2 | 66.6 | 82.9 | 14 / 35 | 4069 |
| 8 | 1 | 68.0 | 83.8 | 17 / 35 | 4585 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| positive.Portia 1.26e | 68 | 63% |
| kc.micro.Figment 1.0 | 54 | 74% |
| yagami.Tidus 0.11 | 16 | 94% |
| pedersen.Grishnakh 1.0 | 15 | 73% |
| mc2.enemy.Original 0.9 | 11 | 82% |
| dft.Calliope 5.6 | 2 | 100% |
| rdm.Dueler 0.4x | 1 | 100% |

Hadur died in 159 of 280 rounds, at a mean tick of 804. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| positive.Portia 1.26e | 50 | 31% | 94 |
| kc.micro.Figment 1.0 | 40 | 25% | 80 |
| mc2.enemy.Original 0.9 | 22 | 14% | 34 |
| pedersen.Grishnakh 1.0 | 19 | 12% | 22 |
| yagami.Tidus 0.11 | 17 | 11% | 30 |
| robar.nano.Assertive_Melee 0.2 | 5 | 3% | 5 |
| dft.Calliope 5.6 | 3 | 2% | 11 |
| step.nanoPri 1.0 | 2 | 1% | 3 |
| rdm.Dueler 0.4x | 1 | 1% | 1 |

Posture (Hadur's M records, 267 rounds): 195930 melee ticks, 73887 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 48 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 48 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 63046 sent, 56842 reached their opponent, 7867 virtual hits (13.8% of those reached).

## Melee bench: F10

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 310 over 8 battles (38.8 per battle, most in one battle 46). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.9 | 95.8 | 233 / 280 | 1.38 | 21.2% | 47689 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 21.2% | 233 |
| DTF.Kludgy 1.2b | 2.3 | 14.7% | 28 |
| ejb.Polaris 1.0.1 | 3.4 | 12.1% | 6 |
| ne.Chimera 1.2 | 3.4 | 12.5% | 9 |
| vStar.RAFzilla 2.15 | 5.1 | 10.0% | 2 |
| tvv.micro.Antares 1.1.1 | 5.9 | 9.5% | 2 |
| Grystrion.RandomTrackerNOREV 1.0 | 7.6 | 5.3% | 0 |
| kurios.DOSexe .9b | 7.8 | 5.6% | 0 |
| sam.Samspin 1.0 | 8.8 | 5.1% | 0 |
| donjezza.Muncho 1.0 | 9.9 | 4.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.5 | 93.3 | 27 / 35 | 5902 |
| 2 | 1 | 72.3 | 98.4 | 31 / 35 | 5940 |
| 3 | 1 | 71.2 | 93.0 | 29 / 35 | 5941 |
| 4 | 1 | 72.1 | 97.5 | 30 / 35 | 5888 |
| 5 | 1 | 71.7 | 95.2 | 29 / 35 | 5940 |
| 6 | 1 | 72.4 | 96.2 | 31 / 35 | 6180 |
| 7 | 1 | 72.0 | 97.5 | 30 / 35 | 5909 |
| 8 | 1 | 71.8 | 95.2 | 26 / 35 | 5989 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| DTF.Kludgy 1.2b | 106 | 87% |
| ejb.Polaris 1.0.1 | 66 | 97% |
| ne.Chimera 1.2 | 43 | 84% |
| vStar.RAFzilla 2.15 | 18 | 94% |
| tvv.micro.Antares 1.1.1 | 18 | 100% |
| kurios.DOSexe .9b | 3 | 100% |
| sam.Samspin 1.0 | 1 | 100% |
| donjezza.Muncho 1.0 | 1 | 100% |
| Grystrion.RandomTrackerNOREV 1.0 | 1 | 100% |

Hadur died in 47 of 280 rounds, at a mean tick of 907. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| DTF.Kludgy 1.2b | 21 | 45% | 106 |
| ne.Chimera 1.2 | 13 | 28% | 47 |
| ejb.Polaris 1.0.1 | 6 | 13% | 57 |
| tvv.micro.Antares 1.1.1 | 4 | 9% | 17 |
| vStar.RAFzilla 2.15 | 2 | 4% | 23 |
| Grystrion.RandomTrackerNOREV 1.0 | 1 | 2% | 5 |
| kurios.DOSexe .9b | 0 | 0% | 14 |
| sam.Samspin 1.0 | 0 | 0% | 4 |
| donjezza.Muncho 1.0 | 0 | 0% | 2 |

Posture (Hadur's M records, 265 rounds): 182557 melee ticks, 90812 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 96 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 96 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 59037 sent, 52482 reached their opponent, 9405 virtual hits (17.9% of those reached).

## Melee bench: F11

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 325 over 8 battles (40.6 per battle, most in one battle 50). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.9 | 84.2 | 133 / 280 | 2.43 | 17.6% | 34229 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.3 | 17.6% | 133 |
| rz.Aleph 0.34 | 1.8 | 16.1% | 80 |
| cx.mini.Nimrod 0.55 | 3.1 | 12.0% | 24 |
| djc.DynaBot 0.1.1 | 4.4 | 10.8% | 14 |
| rdt199.Warlord 0.73 | 4.9 | 10.1% | 17 |
| br2.MobyDickBot 1.6 | 6.1 | 8.7% | 6 |
| uji.YellohFellah 1.0 | 6.9 | 7.8% | 6 |
| KiraNL.Chupacabra 0.4 | 7.6 | 7.1% | 0 |
| jeremyreeder.Vincent 2011.12.09 | 9.3 | 5.2% | 0 |
| stelo.MirrorNano 1.3 | 9.8 | 4.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 67.8 | 88.6 | 17 / 35 | 4276 |
| 2 | 1 | 66.6 | 85.4 | 16 / 35 | 4175 |
| 3 | 2 | 66.6 | 81.6 | 16 / 35 | 4368 |
| 4 | 1 | 66.5 | 82.9 | 16 / 35 | 4229 |
| 5 | 1 | 66.2 | 82.2 | 17 / 35 | 4095 |
| 6 | 1 | 67.8 | 88.3 | 20 / 35 | 4138 |
| 7 | 1 | 67.8 | 84.8 | 19 / 35 | 4830 |
| 8 | 2 | 65.5 | 79.7 | 12 / 35 | 4118 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rz.Aleph 0.34 | 79 | 68% |
| djc.DynaBot 0.1.1 | 27 | 85% |
| cx.mini.Nimrod 0.55 | 26 | 62% |
| rdt199.Warlord 0.73 | 23 | 70% |
| br2.MobyDickBot 1.6 | 14 | 71% |
| uji.YellohFellah 1.0 | 12 | 83% |
| KiraNL.Chupacabra 0.4 | 3 | 100% |
| jeremyreeder.Vincent 2011.12.09 | 1 | 100% |

Hadur died in 147 of 280 rounds, at a mean tick of 852. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rz.Aleph 0.34 | 52 | 35% | 109 |
| cx.mini.Nimrod 0.55 | 31 | 21% | 45 |
| rdt199.Warlord 0.73 | 22 | 15% | 40 |
| djc.DynaBot 0.1.1 | 16 | 11% | 38 |
| KiraNL.Chupacabra 0.4 | 10 | 7% | 11 |
| br2.MobyDickBot 1.6 | 7 | 5% | 17 |
| uji.YellohFellah 1.0 | 6 | 4% | 15 |
| jeremyreeder.Vincent 2011.12.09 | 2 | 1% | 4 |
| stelo.MirrorNano 1.3 | 1 | 1% | 1 |

Posture (Hadur's M records, 267 rounds): 204772 melee ticks, 63274 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 74 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 74 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 65554 sent, 58998 reached their opponent, 7624 virtual hits (12.9% of those reached).

## Melee bench: F12

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 250 over 8 battles (31.3 per battle, most in one battle 36). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.8 | 86.3 | 169 / 280 | 2.23 | 18.3% | 32915 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 18.3% | 169 |
| bts.wiki.RipCurl 0.9b | 2.4 | 13.8% | 34 |
| nat.PallasHawk 1.0 | 3.1 | 13.0% | 32 |
| darkcanuck.Leon 1.01 | 3.8 | 12.0% | 25 |
| brainfade.melee.Genghis 0.36 | 4.9 | 10.4% | 17 |
| jrm.Test0 1.0 | 5.9 | 8.7% | 2 |
| cs.sheldor.Talon 1.1 | 7.5 | 6.9% | 1 |
| jp.Perpy 16.0 | 7.9 | 6.5% | 0 |
| stuff.Vlad 0.1 | 9.0 | 5.5% | 1 |
| jaybot.bots.Oddball 4.0 | 9.6 | 4.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 66.1 | 84.1 | 17 / 35 | 3726 |
| 2 | 1 | 68.5 | 87.9 | 22 / 35 | 4272 |
| 3 | 1 | 68.7 | 87.3 | 24 / 35 | 4421 |
| 4 | 1 | 67.6 | 85.1 | 19 / 35 | 4262 |
| 5 | 1 | 69.1 | 88.3 | 25 / 35 | 4378 |
| 6 | 1 | 67.6 | 87.6 | 19 / 35 | 3884 |
| 7 | 1 | 68.2 | 87.6 | 23 / 35 | 4044 |
| 8 | 1 | 66.7 | 82.5 | 20 / 35 | 3928 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| bts.wiki.RipCurl 0.9b | 62 | 92% |
| nat.PallasHawk 1.0 | 55 | 76% |
| darkcanuck.Leon 1.01 | 49 | 86% |
| brainfade.melee.Genghis 0.36 | 18 | 72% |
| cs.sheldor.Talon 1.1 | 8 | 88% |
| jrm.Test0 1.0 | 3 | 100% |
| stuff.Vlad 0.1 | 2 | 100% |
| jaybot.bots.Oddball 4.0 | 2 | 100% |
| jp.Perpy 16.0 | 1 | 100% |

Hadur died in 112 of 280 rounds, at a mean tick of 683. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| nat.PallasHawk 1.0 | 29 | 26% | 75 |
| bts.wiki.RipCurl 0.9b | 21 | 19% | 51 |
| jrm.Test0 1.0 | 19 | 17% | 29 |
| darkcanuck.Leon 1.01 | 17 | 15% | 66 |
| brainfade.melee.Genghis 0.36 | 15 | 13% | 25 |
| jp.Perpy 16.0 | 5 | 4% | 11 |
| cs.sheldor.Talon 1.1 | 4 | 4% | 14 |
| stuff.Vlad 0.1 | 1 | 1% | 5 |
| jaybot.bots.Oddball 4.0 | 1 | 1% | 3 |

Posture (Hadur's M records, 267 rounds): 170524 melee ticks, 50786 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 40 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 40 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 57579 sent, 50838 reached their opponent, 7988 virtual hits (15.7% of those reached).

## Melee bench: F13

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 230 over 8 battles (28.8 per battle, most in one battle 38). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.8 | 84.4 | 120 / 280 | 2.40 | 17.1% | 35589 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.6 | 17.1% | 120 |
| ags.Glacier 0.2.11 | 2.0 | 16.2% | 47 |
| mn.Combat 3.25.0 | 2.4 | 15.8% | 88 |
| shinh.Entangled 0.3 | 4.5 | 12.0% | 19 |
| gh.micro.Gruweltje 0.7 | 4.5 | 11.5% | 5 |
| apc.Colossus2 0.17 | 6.0 | 8.0% | 1 |
| stelo.Wang 1.0 | 7.0 | 6.5% | 0 |
| ayk.WallHugger 1.0 | 8.1 | 5.0% | 0 |
| maribo.FollowFire 1 | 8.9 | 4.6% | 0 |
| sample.Tracker 1.0 | 10.0 | 3.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 66.8 | 85.4 | 13 / 35 | 4435 |
| 2 | 3 | 65.6 | 81.0 | 12 / 35 | 4335 |
| 3 | 1 | 67.3 | 87.3 | 17 / 35 | 4114 |
| 4 | 1 | 68.4 | 87.3 | 18 / 35 | 4904 |
| 5 | 1 | 66.3 | 82.5 | 16 / 35 | 4467 |
| 6 | 1 | 68.7 | 89.2 | 17 / 35 | 4878 |
| 7 | 2 | 66.2 | 82.9 | 14 / 35 | 4164 |
| 8 | 3 | 65.6 | 79.7 | 13 / 35 | 4292 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| mn.Combat 3.25.0 | 66 | 70% |
| ags.Glacier 0.2.11 | 64 | 75% |
| shinh.Entangled 0.3 | 20 | 75% |
| gh.micro.Gruweltje 0.7 | 10 | 90% |
| apc.Colossus2 0.17 | 2 | 50% |
| stelo.Wang 1.0 | 1 | 100% |

Hadur died in 160 of 280 rounds, at a mean tick of 804. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| ags.Glacier 0.2.11 | 62 | 39% | 99 |
| mn.Combat 3.25.0 | 44 | 28% | 95 |
| shinh.Entangled 0.3 | 30 | 19% | 48 |
| gh.micro.Gruweltje 0.7 | 15 | 9% | 24 |
| stelo.Wang 1.0 | 4 | 3% | 7 |
| maribo.FollowFire 1 | 3 | 2% | 4 |
| apc.Colossus2 0.17 | 1 | 1% | 1 |
| ayk.WallHugger 1.0 | 1 | 1% | 1 |

Posture (Hadur's M records, 267 rounds): 193303 melee ticks, 80506 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 102 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 102 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 55539 sent, 48710 reached their opponent, 7406 virtual hits (15.2% of those reached).

## Melee bench: F14

hadur117.Hadur 3.26aa against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 263 over 8 battles (32.9 per battle, most in one battle 42). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.6 | 97.9 | 252 / 280 | 1.17 | 24.9% | 52295 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 24.9% | 252 |
| simonton.micro.Sprout 1.1.3 | 2.0 | 16.4% | 17 |
| Lo_Ian.Gandalf_V4 4.0 | 3.5 | 11.1% | 2 |
| sanyi.mikrobi.Roberto 1.0 | 3.8 | 11.2% | 4 |
| co.edu.usb.rc.LidisTron 1.0 | 4.8 | 10.2% | 1 |
| dmh.robocode.robot.RedDwarf 0.4 | 6.4 | 9.0% | 0 |
| sheldor.micro.PointInLineRRAL 1.0 | 6.8 | 8.8% | 3 |
| pa.Improved 1.0 | 7.9 | 6.9% | 1 |
| sample.TrackFire 1.0 | 9.0 | 1.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.7 | 98.9 | 33 / 35 | 6449 |
| 2 | 1 | 73.6 | 97.1 | 33 / 35 | 6560 |
| 3 | 1 | 74.3 | 98.6 | 31 / 35 | 6792 |
| 4 | 1 | 73.0 | 97.1 | 29 / 35 | 6484 |
| 5 | 1 | 73.7 | 98.2 | 32 / 35 | 6363 |
| 6 | 1 | 73.4 | 98.2 | 31 / 35 | 6311 |
| 7 | 1 | 73.6 | 97.1 | 32 / 35 | 6608 |
| 8 | 1 | 73.9 | 97.5 | 31 / 35 | 6728 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| simonton.micro.Sprout 1.1.3 | 145 | 93% |
| sanyi.mikrobi.Roberto 1.0 | 43 | 93% |
| sheldor.micro.PointInLineRRAL 1.0 | 31 | 94% |
| Lo_Ian.Gandalf_V4 4.0 | 21 | 100% |
| co.edu.usb.rc.LidisTron 1.0 | 17 | 94% |
| pa.Improved 1.0 | 8 | 88% |
| dmh.robocode.robot.RedDwarf 0.4 | 4 | 100% |

Hadur died in 28 of 280 rounds, at a mean tick of 937. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| simonton.micro.Sprout 1.1.3 | 12 | 43% | 140 |
| sheldor.micro.PointInLineRRAL 1.0 | 6 | 21% | 34 |
| sanyi.mikrobi.Roberto 1.0 | 4 | 14% | 44 |
| Lo_Ian.Gandalf_V4 4.0 | 3 | 11% | 22 |
| co.edu.usb.rc.LidisTron 1.0 | 2 | 7% | 16 |
| pa.Improved 1.0 | 1 | 4% | 12 |
| dmh.robocode.robot.RedDwarf 0.4 | 0 | 0% | 8 |

Posture (Hadur's M records, 264 rounds): 165698 melee ticks, 66857 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 49 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 49 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 47675 sent, 42123 reached their opponent, 10275 virtual hits (24.4% of those reached).

## Melee bench: F15

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 288 over 8 battles (36.0 per battle, most in one battle 41). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.3 | 89.4 | 182 / 280 | 1.96 | 20.0% | 44619 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 20.0% | 182 |
| kawigi.micro.Shiz 1.1 | 2.3 | 13.8% | 18 |
| emp.Yngwie 1.11 | 3.3 | 12.4% | 44 |
| mld.DustBunny 3.8 | 3.5 | 12.5% | 12 |
| cb.nano.Insomnia 1.0 | 5.4 | 10.0% | 2 |
| kawigi.robot.Girl 1.2 | 5.6 | 9.9% | 21 |
| lambdaxy.TBot 0.1 | 7.4 | 6.5% | 0 |
| Grystrion.TrackerWO 1.0 | 7.8 | 6.3% | 0 |
| divineomega.TrialBot 0.003 | 9.3 | 4.6% | 1 |
| com.cgarias.rc.AdvancedTrackerII 1.0 | 9.6 | 4.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.2 | 88.6 | 20 / 35 | 5622 |
| 2 | 1 | 70.9 | 90.8 | 25 / 35 | 5641 |
| 3 | 1 | 69.2 | 86.3 | 21 / 35 | 5475 |
| 4 | 1 | 71.5 | 92.1 | 22 / 35 | 6130 |
| 5 | 1 | 71.6 | 91.7 | 27 / 35 | 5843 |
| 6 | 1 | 70.8 | 90.8 | 26 / 35 | 5536 |
| 7 | 1 | 69.7 | 89.2 | 22 / 35 | 5253 |
| 8 | 1 | 68.2 | 85.4 | 19 / 35 | 5119 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| emp.Yngwie 1.11 | 74 | 81% |
| kawigi.micro.Shiz 1.1 | 56 | 96% |
| mld.DustBunny 3.8 | 31 | 90% |
| kawigi.robot.Girl 1.2 | 26 | 85% |
| cb.nano.Insomnia 1.0 | 12 | 100% |
| Grystrion.TrackerWO 1.0 | 2 | 100% |
| divineomega.TrialBot 0.003 | 2 | 100% |
| lambdaxy.TBot 0.1 | 1 | 100% |
| com.cgarias.rc.AdvancedTrackerII 1.0 | 1 | 100% |

Hadur died in 98 of 280 rounds, at a mean tick of 898. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| emp.Yngwie 1.11 | 35 | 36% | 116 |
| kawigi.robot.Girl 1.2 | 19 | 19% | 34 |
| cb.nano.Insomnia 1.0 | 16 | 16% | 19 |
| mld.DustBunny 3.8 | 12 | 12% | 46 |
| kawigi.micro.Shiz 1.1 | 12 | 12% | 40 |
| lambdaxy.TBot 0.1 | 2 | 2% | 9 |
| divineomega.TrialBot 0.003 | 1 | 1% | 11 |
| Grystrion.TrackerWO 1.0 | 1 | 1% | 4 |
| com.cgarias.rc.AdvancedTrackerII 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 267 rounds): 213180 melee ticks, 73293 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 97 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 97 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 69134 sent, 62546 reached their opponent, 9668 virtual hits (15.5% of those reached).

## Melee bench: F16

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 259 over 8 battles (32.4 per battle, most in one battle 42). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.2 | 90.6 | 194 / 280 | 1.84 | 20.6% | 47448 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 20.6% | 194 |
| gh.Griezel 0.5.2 | 2.0 | 15.6% | 50 |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 3.0 | 13.6% | 11 |
| bvh.fnr.Fenrir 0.36l | 4.5 | 10.0% | 4 |
| techdude.forest.FlamingForest 1.1 | 4.5 | 10.6% | 17 |
| tvv.nano.Polaris 1.2 | 6.0 | 8.4% | 4 |
| stelo.IntrinsicVolatility 1.4 | 7.0 | 7.4% | 0 |
| repositorio.NanoStep 1.0 | 8.6 | 4.8% | 0 |
| asd.Cthulhu 1.3 | 9.1 | 4.6% | 0 |
| divineomega.DivineBot 1.9.4.5 | 9.3 | 4.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.7 | 92.7 | 23 / 35 | 6032 |
| 2 | 1 | 71.5 | 92.1 | 24 / 35 | 6205 |
| 3 | 1 | 71.9 | 92.7 | 28 / 35 | 6027 |
| 4 | 1 | 70.1 | 87.6 | 22 / 35 | 5852 |
| 5 | 1 | 72.8 | 92.7 | 28 / 35 | 6475 |
| 6 | 1 | 70.4 | 88.6 | 23 / 35 | 5543 |
| 7 | 1 | 71.1 | 90.8 | 26 / 35 | 5647 |
| 8 | 1 | 70.2 | 87.9 | 20 / 35 | 5667 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| gh.Griezel 0.5.2 | 115 | 81% |
| techdude.forest.FlamingForest 1.1 | 49 | 94% |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 32 | 97% |
| bvh.fnr.Fenrir 0.36l | 9 | 100% |
| tvv.nano.Polaris 1.2 | 8 | 100% |
| stelo.IntrinsicVolatility 1.4 | 5 | 100% |
| divineomega.DivineBot 1.9.4.5 | 2 | 100% |

Hadur died in 86 of 280 rounds, at a mean tick of 982. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| gh.Griezel 0.5.2 | 37 | 43% | 129 |
| bvh.fnr.Fenrir 0.36l | 16 | 19% | 26 |
| techdude.forest.FlamingForest 1.1 | 9 | 10% | 54 |
| stelo.IntrinsicVolatility 1.4 | 7 | 8% | 19 |
| tvv.nano.Polaris 1.2 | 6 | 7% | 8 |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 5 | 6% | 23 |
| asd.Cthulhu 1.3 | 3 | 3% | 6 |
| divineomega.DivineBot 1.9.4.5 | 2 | 2% | 13 |
| repositorio.NanoStep 1.0 | 1 | 1% | 2 |

Posture (Hadur's M records, 267 rounds): 235840 melee ticks, 102202 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 79 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 79 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 73327 sent, 66970 reached their opponent, 10943 virtual hits (16.3% of those reached).

## Melee bench: F17

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 297 over 8 battles (37.1 per battle, most in one battle 41). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.0 | 89.8 | 185 / 280 | 1.92 | 20.5% | 49261 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 20.5% | 185 |
| et.Predator 1.8 | 2.4 | 13.4% | 28 |
| oog.melee.Mercutio 1.0 | 2.9 | 12.8% | 28 |
| cx.BlestPain 1.41 | 3.8 | 11.7% | 27 |
| ahf.NanoAndrew .4 | 5.6 | 9.9% | 6 |
| maribo.melee.BMV 0.1 | 6.1 | 9.1% | 1 |
| nic.Nicator 2.4 | 6.3 | 8.9% | 4 |
| edu.otg.spr.TheTeacher 1.2 | 8.1 | 6.2% | 1 |
| tex.Longbot 0.4 | 8.9 | 5.0% | 0 |
| goblin.Bender 2.4 | 10.0 | 2.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.0 | 90.5 | 25 / 35 | 5886 |
| 2 | 1 | 72.2 | 93.0 | 27 / 35 | 6500 |
| 3 | 1 | 70.8 | 88.3 | 20 / 35 | 6396 |
| 4 | 1 | 71.7 | 91.1 | 26 / 35 | 6311 |
| 5 | 1 | 72.7 | 92.4 | 26 / 35 | 6777 |
| 6 | 1 | 70.4 | 89.5 | 22 / 35 | 5956 |
| 7 | 1 | 69.8 | 86.7 | 20 / 35 | 5711 |
| 8 | 1 | 69.5 | 86.7 | 19 / 35 | 5724 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| oog.melee.Mercutio 1.0 | 81 | 84% |
| et.Predator 1.8 | 63 | 79% |
| cx.BlestPain 1.41 | 43 | 74% |
| maribo.melee.BMV 0.1 | 15 | 93% |
| ahf.NanoAndrew .4 | 13 | 100% |
| edu.otg.spr.TheTeacher 1.2 | 5 | 80% |
| nic.Nicator 2.4 | 3 | 100% |
| tex.Longbot 0.4 | 1 | 100% |

Hadur died in 95 of 280 rounds, at a mean tick of 985. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| et.Predator 1.8 | 28 | 29% | 76 |
| oog.melee.Mercutio 1.0 | 23 | 24% | 82 |
| cx.BlestPain 1.41 | 22 | 23% | 56 |
| ahf.NanoAndrew .4 | 9 | 9% | 24 |
| maribo.melee.BMV 0.1 | 5 | 5% | 20 |
| nic.Nicator 2.4 | 3 | 3% | 10 |
| tex.Longbot 0.4 | 3 | 3% | 3 |
| edu.otg.spr.TheTeacher 1.2 | 2 | 2% | 9 |

Posture (Hadur's M records, 265 rounds): 206045 melee ticks, 128542 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 57 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 57 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 67018 sent, 60557 reached their opponent, 12199 virtual hits (20.1% of those reached).

## Melee bench: F18

hadur117.Hadur 3.26aa against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 299 over 8 battles (37.4 per battle, most in one battle 46). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.7 | 92.2 | 218 / 280 | 1.62 | 22.7% | 40535 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 22.7% | 218 |
| agd.Mooserwirt2 2.7 | 2.4 | 13.6% | 24 |
| uji.DBH 1.1 | 2.6 | 12.9% | 11 |
| spinnercat.Robovirus 2.718 | 4.8 | 10.0% | 8 |
| sigterm.Sigterm 1.0 | 5.3 | 9.9% | 7 |
| ratosh.Nobo 0.21 | 5.3 | 9.9% | 4 |
| kawigi.mini.Fhqwhgads 1.1 | 7.0 | 8.4% | 4 |
| stelo.WangRobot 1.0 | 8.3 | 6.4% | 4 |
| WarfaJibril.Jibril_Warfa_Andromeda 1.11 | 8.5 | 6.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.4 | 91.4 | 26 / 35 | 5138 |
| 2 | 1 | 70.8 | 93.9 | 29 / 35 | 4860 |
| 3 | 1 | 71.3 | 93.2 | 28 / 35 | 5205 |
| 4 | 1 | 69.2 | 89.6 | 25 / 35 | 4695 |
| 5 | 1 | 70.8 | 92.1 | 27 / 35 | 5136 |
| 6 | 1 | 70.8 | 93.2 | 28 / 35 | 4854 |
| 7 | 1 | 70.6 | 90.4 | 26 / 35 | 5313 |
| 8 | 1 | 71.5 | 93.9 | 29 / 35 | 5334 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| agd.Mooserwirt2 2.7 | 83 | 92% |
| uji.DBH 1.1 | 68 | 97% |
| sigterm.Sigterm 1.0 | 38 | 89% |
| ratosh.Nobo 0.21 | 15 | 80% |
| spinnercat.Robovirus 2.718 | 14 | 79% |
| kawigi.mini.Fhqwhgads 1.1 | 10 | 80% |
| stelo.WangRobot 1.0 | 9 | 89% |
| WarfaJibril.Jibril_Warfa_Andromeda 1.11 | 3 | 100% |

Hadur died in 62 of 280 rounds, at a mean tick of 732. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| agd.Mooserwirt2 2.7 | 17 | 27% | 67 |
| spinnercat.Robovirus 2.718 | 9 | 15% | 33 |
| kawigi.mini.Fhqwhgads 1.1 | 8 | 13% | 20 |
| sigterm.Sigterm 1.0 | 7 | 11% | 32 |
| ratosh.Nobo 0.21 | 7 | 11% | 31 |
| uji.DBH 1.1 | 6 | 10% | 62 |
| stelo.WangRobot 1.0 | 5 | 8% | 21 |
| WarfaJibril.Jibril_Warfa_Andromeda 1.11 | 3 | 5% | 10 |

Posture (Hadur's M records, 265 rounds): 167218 melee ticks, 71856 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 73 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 73 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 1.

Targeting waves (265 rounds): 50967 sent, 45167 reached their opponent, 9798 virtual hits (21.7% of those reached).

## Melee bench: F19

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 287 over 8 battles (35.9 per battle, most in one battle 43). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.2 | 98.3 | 263 / 280 | 1.16 | 23.1% | 54071 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 23.1% | 263 |
| davidalves.net.DuelistMiniMelee 1.2 | 2.0 | 14.9% | 7 |
| mld.Infinity 2.2 | 3.3 | 11.9% | 9 |
| krillr.mini.JointStrike 2.0.0 | 4.0 | 11.0% | 0 |
| erdnis.Rover 0.3 | 4.9 | 10.3% | 1 |
| patson.PatsonTestBot 1.0 | 6.3 | 8.2% | 0 |
| mbh.Mbh 0.1 | 7.1 | 7.3% | 0 |
| pac.ABC 2.1 | 7.6 | 6.8% | 0 |
| pbg.R2D2 1.0 | 8.9 | 5.3% | 0 |
| pedersen.Moron 2.0 | 10.0 | 1.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.1 | 97.5 | 32 / 35 | 6936 |
| 2 | 1 | 74.5 | 99.4 | 34 / 35 | 6762 |
| 3 | 1 | 73.5 | 96.2 | 32 / 35 | 6415 |
| 4 | 1 | 74.6 | 99.0 | 33 / 35 | 7107 |
| 5 | 1 | 73.8 | 97.5 | 32 / 35 | 6632 |
| 6 | 1 | 73.5 | 98.1 | 32 / 35 | 6266 |
| 7 | 1 | 75.0 | 100.0 | 35 / 35 | 7061 |
| 8 | 1 | 74.3 | 98.4 | 33 / 35 | 6892 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| davidalves.net.DuelistMiniMelee 1.2 | 159 | 99% |
| mld.Infinity 2.2 | 33 | 94% |
| krillr.mini.JointStrike 2.0.0 | 30 | 100% |
| patson.PatsonTestBot 1.0 | 14 | 100% |
| erdnis.Rover 0.3 | 13 | 100% |
| pac.ABC 2.1 | 8 | 100% |
| mbh.Mbh 0.1 | 5 | 100% |
| pbg.R2D2 1.0 | 4 | 100% |

Hadur died in 17 of 280 rounds, at a mean tick of 764. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| krillr.mini.JointStrike 2.0.0 | 5 | 29% | 44 |
| davidalves.net.DuelistMiniMelee 1.2 | 3 | 18% | 97 |
| mld.Infinity 2.2 | 2 | 12% | 40 |
| erdnis.Rover 0.3 | 2 | 12% | 25 |
| pac.ABC 2.1 | 2 | 12% | 15 |
| patson.PatsonTestBot 1.0 | 1 | 6% | 23 |
| mbh.Mbh 0.1 | 1 | 6% | 16 |
| pbg.R2D2 1.0 | 1 | 6% | 10 |

Posture (Hadur's M records, 265 rounds): 165838 melee ticks, 59458 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 32 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 32 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 1.

Targeting waves (265 rounds): 55109 sent, 48746 reached their opponent, 10809 virtual hits (22.2% of those reached).

## Melee bench: F20

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 202 over 8 battles (25.3 per battle, most in one battle 34). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.2 | 96.1 | 227 / 280 | 1.35 | 22.6% | 54006 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 22.6% | 227 |
| trm.Wrekt 1.1.6.f | 2.0 | 15.6% | 28 |
| catcat20.Rabbit 0.001 | 3.8 | 10.6% | 14 |
| nz.jdc.nano.GridFu 1.0 | 4.0 | 10.5% | 0 |
| fwb.Nine 1.0.1 | 4.4 | 10.3% | 7 |
| m3thos.mini.Eva01 0.5.5 | 6.1 | 8.1% | 0 |
| bayen.nut.Squirrel 1.615 | 7.0 | 6.9% | 3 |
| ntc.ControlledChaos 1.1.4 | 8.1 | 5.8% | 0 |
| djdjdj.NanoSkunk10 1.0 | 8.6 | 5.6% | 1 |
| sample.MyFirstJuniorRobot 1.0 | 10.0 | 3.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.8 | 98.1 | 30 / 35 | 6729 |
| 2 | 1 | 73.4 | 96.2 | 29 / 35 | 6749 |
| 3 | 1 | 73.1 | 96.5 | 28 / 35 | 6548 |
| 4 | 1 | 72.7 | 95.2 | 28 / 35 | 6650 |
| 5 | 1 | 72.8 | 93.7 | 28 / 35 | 6849 |
| 6 | 1 | 74.5 | 98.7 | 32 / 35 | 7334 |
| 7 | 1 | 72.9 | 94.6 | 25 / 35 | 6811 |
| 8 | 1 | 72.6 | 95.6 | 27 / 35 | 6336 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| trm.Wrekt 1.1.6.f | 151 | 87% |
| fwb.Nine 1.0.1 | 40 | 98% |
| catcat20.Rabbit 0.001 | 33 | 82% |
| nz.jdc.nano.GridFu 1.0 | 17 | 100% |
| m3thos.mini.Eva01 0.5.5 | 7 | 100% |
| bayen.nut.Squirrel 1.615 | 4 | 75% |
| sample.MyFirstJuniorRobot 1.0 | 1 | 100% |
| ntc.ControlledChaos 1.1.4 | 1 | 100% |
| djdjdj.NanoSkunk10 1.0 | 1 | 100% |

Hadur died in 53 of 280 rounds, at a mean tick of 1034. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| trm.Wrekt 1.1.6.f | 35 | 66% | 139 |
| catcat20.Rabbit 0.001 | 9 | 17% | 58 |
| bayen.nut.Squirrel 1.615 | 3 | 6% | 8 |
| fwb.Nine 1.0.1 | 2 | 4% | 19 |
| nz.jdc.nano.GridFu 1.0 | 1 | 2% | 21 |
| m3thos.mini.Eva01 0.5.5 | 1 | 2% | 19 |
| djdjdj.NanoSkunk10 1.0 | 1 | 2% | 8 |
| ntc.ControlledChaos 1.1.4 | 1 | 2% | 2 |
| sample.MyFirstJuniorRobot 1.0 | 0 | 0% | 4 |

Posture (Hadur's M records, 266 rounds): 210188 melee ticks, 84633 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 35 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 35 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 64758 sent, 58368 reached their opponent, 12688 virtual hits (21.7% of those reached).

## Melee bench: F21

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 197 over 8 battles (24.6 per battle, most in one battle 33). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.4 | 93.6 | 212 / 280 | 1.58 | 21.5% | 50153 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 21.5% | 212 |
| eem.EvBot v4.6.16 | 2.0 | 15.9% | 46 |
| dummy.mini.Scimitar 1.01 | 3.0 | 14.1% | 14 |
| cf.RiO.RiOx 4.2.1 | 4.0 | 11.8% | 4 |
| eld.Hmm 1.0 | 5.1 | 8.3% | 4 |
| oa.weak.BotherBot 0.1 | 6.1 | 7.3% | 0 |
| fire219.CatBot 1.0 | 7.3 | 5.9% | 0 |
| el.JumpShoot 0.2 | 8.3 | 5.5% | 0 |
| PSW.Relentless 0.1 | 8.4 | 5.4% | 0 |
| arthord.MannyPacquiao Beta | 9.9 | 4.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.1 | 89.2 | 23 / 35 | 6031 |
| 2 | 1 | 71.9 | 92.4 | 24 / 35 | 6211 |
| 3 | 1 | 72.6 | 91.7 | 29 / 35 | 6423 |
| 4 | 1 | 72.3 | 94.6 | 27 / 35 | 6062 |
| 5 | 1 | 71.8 | 93.7 | 23 / 35 | 6108 |
| 6 | 1 | 72.8 | 94.0 | 28 / 35 | 6242 |
| 7 | 1 | 73.2 | 95.2 | 27 / 35 | 6861 |
| 8 | 1 | 73.3 | 98.1 | 31 / 35 | 6215 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.EvBot v4.6.16 | 160 | 88% |
| dummy.mini.Scimitar 1.01 | 44 | 86% |
| cf.RiO.RiOx 4.2.1 | 24 | 100% |
| eld.Hmm 1.0 | 7 | 100% |
| oa.weak.BotherBot 0.1 | 1 | 100% |
| el.JumpShoot 0.2 | 1 | 100% |

Hadur died in 68 of 280 rounds, at a mean tick of 1021. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.EvBot v4.6.16 | 26 | 38% | 129 |
| dummy.mini.Scimitar 1.01 | 21 | 31% | 76 |
| cf.RiO.RiOx 4.2.1 | 12 | 18% | 41 |
| PSW.Relentless 0.1 | 5 | 7% | 5 |
| eld.Hmm 1.0 | 3 | 4% | 24 |
| fire219.CatBot 1.0 | 1 | 1% | 2 |
| oa.weak.BotherBot 0.1 | 0 | 0% | 2 |
| el.JumpShoot 0.2 | 0 | 0% | 1 |

Posture (Hadur's M records, 264 rounds): 224850 melee ticks, 107461 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 57 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 57 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 64783 sent, 58394 reached their opponent, 9425 virtual hits (16.1% of those reached).

## Melee bench: F22

hadur117.Hadur 3.26aa against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 282 over 8 battles (35.3 per battle, most in one battle 41). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.5 | 89.8 | 161 / 280 | 1.82 | 21.0% | 37146 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.1 | 21.0% | 161 |
| pe.SandboxDT 2.71m | 2.0 | 17.3% | 70 |
| kvk.HebusLeTroll 0.35 | 2.9 | 15.6% | 30 |
| jlm.javaDisturbance 0.59 | 4.0 | 13.0% | 11 |
| bigpete.Stewie 1.0 | 5.0 | 10.6% | 5 |
| yk.JahRoslav 1.1 | 6.6 | 6.7% | 2 |
| tad.Dalek98 0.98 | 6.8 | 6.4% | 1 |
| gg.Squaraus 0.6 | 7.6 | 5.3% | 0 |
| pbg.NinjaX 1.2 | 9.0 | 4.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.1 | 91.4 | 20 / 35 | 4810 |
| 2 | 1 | 70.6 | 92.1 | 21 / 35 | 4850 |
| 3 | 1 | 69.3 | 87.5 | 20 / 35 | 4844 |
| 4 | 1 | 70.1 | 93.2 | 21 / 35 | 4629 |
| 5 | 1 | 70.5 | 92.5 | 23 / 35 | 4855 |
| 6 | 2 | 66.6 | 81.4 | 14 / 35 | 4101 |
| 7 | 1 | 70.1 | 91.4 | 23 / 35 | 4690 |
| 8 | 1 | 69.0 | 88.6 | 19 / 35 | 4367 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| pe.SandboxDT 2.71m | 76 | 61% |
| kvk.HebusLeTroll 0.35 | 58 | 78% |
| jlm.javaDisturbance 0.59 | 52 | 92% |
| bigpete.Stewie 1.0 | 22 | 86% |
| yk.JahRoslav 1.1 | 3 | 33% |
| tad.Dalek98 0.98 | 1 | 100% |
| pbg.NinjaX 1.2 | 1 | 100% |

Hadur died in 119 of 280 rounds, at a mean tick of 948. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pe.SandboxDT 2.71m | 55 | 46% | 112 |
| kvk.HebusLeTroll 0.35 | 30 | 25% | 64 |
| jlm.javaDisturbance 0.59 | 20 | 17% | 60 |
| bigpete.Stewie 1.0 | 7 | 6% | 28 |
| tad.Dalek98 0.98 | 5 | 4% | 7 |
| yk.JahRoslav 1.1 | 2 | 2% | 4 |
| pbg.NinjaX 1.2 | 0 | 0% | 4 |

Posture (Hadur's M records, 267 rounds): 205474 melee ticks, 71640 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 42 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 42 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 59610 sent, 53964 reached their opponent, 7063 virtual hits (13.1% of those reached).

## Melee bench: F23

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 230 over 8 battles (28.8 per battle, most in one battle 35). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.0 | 97.0 | 243 / 280 | 1.27 | 22.7% | 54481 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 22.7% | 243 |
| pe.SandboxLump 1.52 | 2.1 | 15.8% | 29 |
| cre.Karolos 0.32 | 2.9 | 13.9% | 5 |
| stelo.AreaTargetingBot 1.1 | 4.6 | 9.8% | 1 |
| stelo.RamTrackSurfer 1.2 | 5.0 | 9.2% | 1 |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 6.0 | 8.4% | 0 |
| cw.megas.Blade 0.8 | 6.9 | 8.1% | 0 |
| sample.Walls 1.0 | 7.5 | 7.3% | 1 |
| rrh.Iwillfindyou 2.0 | 9.4 | 2.7% | 0 |
| cli.WasteOfAmmo 1.0 | 9.6 | 2.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.9 | 98.4 | 31 / 35 | 6801 |
| 2 | 1 | 73.4 | 96.2 | 28 / 35 | 6653 |
| 3 | 1 | 73.9 | 96.5 | 29 / 35 | 6771 |
| 4 | 1 | 74.1 | 95.6 | 29 / 35 | 7102 |
| 5 | 1 | 73.8 | 96.5 | 30 / 35 | 6579 |
| 6 | 1 | 74.4 | 99.0 | 33 / 35 | 6985 |
| 7 | 1 | 74.7 | 99.4 | 33 / 35 | 6995 |
| 8 | 1 | 73.5 | 94.6 | 30 / 35 | 6595 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| pe.SandboxLump 1.52 | 133 | 91% |
| cre.Karolos 0.32 | 77 | 97% |
| stelo.RamTrackSurfer 1.2 | 21 | 95% |
| stelo.AreaTargetingBot 1.1 | 16 | 100% |
| sample.Walls 1.0 | 6 | 83% |
| cw.megas.Blade 0.8 | 3 | 100% |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 3 | 100% |

Hadur died in 37 of 280 rounds, at a mean tick of 805. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pe.SandboxLump 1.52 | 21 | 57% | 118 |
| cre.Karolos 0.32 | 9 | 24% | 72 |
| stelo.AreaTargetingBot 1.1 | 3 | 8% | 25 |
| stelo.RamTrackSurfer 1.2 | 2 | 5% | 32 |
| sample.Walls 1.0 | 1 | 3% | 9 |
| cw.megas.Blade 0.8 | 1 | 3% | 5 |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 0 | 0% | 13 |
| rrh.Iwillfindyou 2.0 | 0 | 0% | 3 |

Posture (Hadur's M records, 264 rounds): 158853 melee ticks, 60572 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 66 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 66 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 1.

Targeting waves (264 rounds): 48784 sent, 42293 reached their opponent, 11990 virtual hits (28.3% of those reached).

## Melee bench: F24

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 233 over 8 battles (29.1 per battle, most in one battle 37). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.7 | 83.5 | 130 / 280 | 2.49 | 17.3% | 34169 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 17.3% | 130 |
| rz.GlowBlowMelee 1.4 | 2.3 | 14.3% | 43 |
| florent.XSeries.X2 0.12 | 3.4 | 12.8% | 33 |
| davidalves.Phoenix 0.54 | 3.6 | 13.1% | 55 |
| pedersen.Ugluk 1.1.1 | 4.8 | 11.5% | 17 |
| oog.melee.Corsair 1.0 | 6.0 | 9.6% | 3 |
| stelo.SoJNanoMelee 1.1 | 7.8 | 6.2% | 1 |
| lunchie.Lunchbox 0.93 | 7.8 | 6.0% | 2 |
| evd.X1 0.01 | 9.3 | 4.6% | 0 |
| as.FrankTheTank 1.3 | 9.3 | 4.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.2 | 86.7 | 20 / 35 | 4249 |
| 2 | 1 | 65.1 | 79.4 | 11 / 35 | 4350 |
| 3 | 1 | 66.4 | 82.9 | 14 / 35 | 4418 |
| 4 | 1 | 65.8 | 82.2 | 14 / 35 | 3888 |
| 5 | 1 | 67.6 | 87.6 | 19 / 35 | 4465 |
| 6 | 1 | 67.4 | 86.7 | 15 / 35 | 4540 |
| 7 | 1 | 66.9 | 82.9 | 21 / 35 | 4047 |
| 8 | 1 | 65.9 | 79.7 | 16 / 35 | 4212 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rz.GlowBlowMelee 1.4 | 67 | 75% |
| davidalves.Phoenix 0.54 | 37 | 59% |
| pedersen.Ugluk 1.1.1 | 31 | 77% |
| florent.XSeries.X2 0.12 | 27 | 67% |
| stelo.SoJNanoMelee 1.1 | 9 | 89% |
| oog.melee.Corsair 1.0 | 7 | 86% |
| lunchie.Lunchbox 0.93 | 2 | 50% |
| as.FrankTheTank 1.3 | 1 | 100% |

Hadur died in 154 of 280 rounds, at a mean tick of 768. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| florent.XSeries.X2 0.12 | 43 | 28% | 61 |
| rz.GlowBlowMelee 1.4 | 34 | 22% | 79 |
| davidalves.Phoenix 0.54 | 30 | 19% | 55 |
| pedersen.Ugluk 1.1.1 | 23 | 15% | 38 |
| lunchie.Lunchbox 0.93 | 6 | 4% | 11 |
| oog.melee.Corsair 1.0 | 5 | 3% | 18 |
| stelo.SoJNanoMelee 1.1 | 5 | 3% | 11 |
| as.FrankTheTank 1.3 | 2 | 1% | 4 |
| evd.X1 0.01 | 2 | 1% | 2 |
4 death(s) with no robot to name.

Posture (Hadur's M records, 265 rounds): 177773 melee ticks, 63623 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 55 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 55 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 57998 sent, 51291 reached their opponent, 8896 virtual hits (17.3% of those reached).

## Melee bench: F25

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 237 over 8 battles (29.6 per battle, most in one battle 35). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.6 | 87.4 | 187 / 280 | 2.14 | 18.9% | 34774 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 18.9% | 187 |
| voidious.mini.BrokenSword 2.0.3 | 2.5 | 13.8% | 28 |
| voidious.micro.BlitzBat 1.05 | 2.5 | 13.2% | 22 |
| jdw.Hurricane 1.4 | 4.0 | 12.0% | 22 |
| gre.svman4.Morfeas 1.4.1 | 5.4 | 9.4% | 8 |
| ds.Oo 2.2 | 5.8 | 8.6% | 8 |
| awesomeness.Elite 1.0 | 7.5 | 6.9% | 2 |
| adt.Ar2 1.1 | 7.9 | 6.6% | 1 |
| gjr.Cephalosporin 0.1 | 8.5 | 6.0% | 2 |
| amk.ChumbaMini 0.2 | 10.0 | 4.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.1 | 88.6 | 21 / 35 | 4095 |
| 2 | 1 | 69.2 | 88.6 | 25 / 35 | 4552 |
| 3 | 1 | 68.7 | 87.0 | 22 / 35 | 4672 |
| 4 | 1 | 67.5 | 84.8 | 21 / 35 | 4220 |
| 5 | 1 | 69.6 | 91.7 | 26 / 35 | 4128 |
| 6 | 1 | 67.8 | 84.8 | 24 / 35 | 3984 |
| 7 | 1 | 69.4 | 86.7 | 25 / 35 | 4578 |
| 8 | 1 | 68.7 | 87.0 | 23 / 35 | 4545 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| voidious.mini.BrokenSword 2.0.3 | 71 | 86% |
| voidious.micro.BlitzBat 1.05 | 56 | 93% |
| jdw.Hurricane 1.4 | 44 | 91% |
| gre.svman4.Morfeas 1.4.1 | 15 | 80% |
| ds.Oo 2.2 | 9 | 78% |
| awesomeness.Elite 1.0 | 7 | 100% |
| gjr.Cephalosporin 0.1 | 5 | 100% |
| adt.Ar2 1.1 | 3 | 100% |

Hadur died in 93 of 280 rounds, at a mean tick of 633. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| voidious.mini.BrokenSword 2.0.3 | 27 | 29% | 73 |
| voidious.micro.BlitzBat 1.05 | 16 | 17% | 52 |
| jdw.Hurricane 1.4 | 16 | 17% | 51 |
| ds.Oo 2.2 | 10 | 11% | 24 |
| awesomeness.Elite 1.0 | 10 | 11% | 18 |
| gre.svman4.Morfeas 1.4.1 | 8 | 9% | 34 |
| adt.Ar2 1.1 | 4 | 4% | 10 |
| amk.ChumbaMini 0.2 | 2 | 2% | 7 |
| gjr.Cephalosporin 0.1 | 0 | 0% | 11 |

Posture (Hadur's M records, 266 rounds): 163280 melee ticks, 44518 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 43 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 43 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 56251 sent, 49859 reached their opponent, 7906 virtual hits (15.9% of those reached).

## Melee bench: F26

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 266 over 8 battles (33.3 per battle, most in one battle 45). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.0 | 94.4 | 204 / 280 | 1.50 | 21.9% | 55374 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 21.9% | 204 |
| ak.Fermat 2.0 | 2.0 | 15.1% | 39 |
| lrem.Spectre 0.4.4 | 3.5 | 12.2% | 11 |
| shu.nitro.LENIN .T34 | 3.6 | 12.2% | 21 |
| js.PinBall 1.6 | 5.0 | 10.5% | 3 |
| jaybot.adv.bots.JayBot 2.0 | 5.9 | 9.1% | 1 |
| gh.mini.GrubbmOne 1.0 | 7.4 | 7.2% | 0 |
| fullsail.LaxativeTeaTwo 1.0 | 7.6 | 6.7% | 1 |
| sample.SpinBot 1.0 | 9.0 | 3.9% | 0 |
| logiblocs.SittingDroid 1.0 | 10.0 | 1.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.8 | 94.9 | 22 / 35 | 7067 |
| 2 | 1 | 71.6 | 91.1 | 24 / 35 | 6343 |
| 3 | 1 | 73.4 | 94.3 | 29 / 35 | 6868 |
| 4 | 1 | 72.6 | 93.7 | 24 / 35 | 6892 |
| 5 | 1 | 73.5 | 94.9 | 27 / 35 | 7277 |
| 6 | 1 | 74.2 | 97.8 | 29 / 35 | 7126 |
| 7 | 1 | 73.0 | 94.3 | 24 / 35 | 6908 |
| 8 | 1 | 73.0 | 94.3 | 25 / 35 | 6893 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| ak.Fermat 2.0 | 98 | 78% |
| shu.nitro.LENIN .T34 | 58 | 88% |
| lrem.Spectre 0.4.4 | 53 | 87% |
| js.PinBall 1.6 | 22 | 95% |
| jaybot.adv.bots.JayBot 2.0 | 5 | 100% |
| fullsail.LaxativeTeaTwo 1.0 | 3 | 100% |
| sample.SpinBot 1.0 | 1 | 100% |
| gh.mini.GrubbmOne 1.0 | 1 | 100% |

Hadur died in 76 of 280 rounds, at a mean tick of 969. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| ak.Fermat 2.0 | 32 | 42% | 102 |
| shu.nitro.LENIN .T34 | 15 | 20% | 73 |
| lrem.Spectre 0.4.4 | 11 | 14% | 55 |
| js.PinBall 1.6 | 6 | 8% | 25 |
| jaybot.adv.bots.JayBot 2.0 | 6 | 8% | 14 |
| fullsail.LaxativeTeaTwo 1.0 | 5 | 7% | 8 |
| gh.mini.GrubbmOne 1.0 | 1 | 1% | 2 |

Posture (Hadur's M records, 265 rounds): 207875 melee ticks, 69229 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 41 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 24 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 1.

Targeting waves (265 rounds): 64781 sent, 58286 reached their opponent, 13428 virtual hits (23.0% of those reached).

## Failed battles

None; every battle finished.

Retried and then finished: melee seed 7 (2 attempts).

## Melee bench: F27

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 257 over 8 battles (32.1 per battle, most in one battle 41). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.4 | 81.5 | 189 / 280 | 2.67 | 19.1% | 45167 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.1 | 19.1% | 189 |
| mk.Alpha 0.2.1 | 2.4 | 13.6% | 51 |
| EH.Eagle 1.0.6 | 2.9 | 11.0% | 6 |
| sheldor.melee.nano.TestMelee 0.1 | 4.5 | 9.9% | 7 |
| wee.Gem 1.8.4 | 5.6 | 9.5% | 13 |
| techdude.kombat.FlamingKombat 1.5 | 6.1 | 9.1% | 4 |
| joe.ADinosaur 1.0 | 6.9 | 8.5% | 2 |
| throxbot.ThroxBot 0.1 | 6.9 | 8.7% | 5 |
| caimano.Furia_Ceca 0.22 | 8.8 | 6.6% | 4 |
| cs.Grudge 1.0 | 9.9 | 4.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.0 | 97.5 | 30 / 35 | 5693 |
| 2 | 1 | 71.1 | 95.2 | 29 / 35 | 5462 |
| 3 | 1 | 68.6 | 78.4 | 22 / 35 | 6056 |
| 4 | 1 | 70.7 | 87.9 | 26 / 35 | 6005 |
| 5 | 1 | 63.5 | 62.2 | 18 / 35 | 5389 |
| 6 | 1 | 71.9 | 97.8 | 31 / 35 | 5714 |
| 7 | 2 | 62.8 | 60.6 | 15 / 35 | 5215 |
| 8 | 1 | 66.3 | 72.1 | 18 / 35 | 5633 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| mk.Alpha 0.2.1 | 98 | 89% |
| EH.Eagle 1.0.6 | 47 | 98% |
| throxbot.ThroxBot 0.1 | 14 | 86% |
| sheldor.melee.nano.TestMelee 0.1 | 12 | 92% |
| wee.Gem 1.8.4 | 12 | 92% |
| techdude.kombat.FlamingKombat 1.5 | 8 | 100% |
| joe.ADinosaur 1.0 | 8 | 88% |
| caimano.Furia_Ceca 0.22 | 8 | 75% |

Hadur died in 91 of 280 rounds, at a mean tick of 489. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| mk.Alpha 0.2.1 | 21 | 23% | 84 |
| cs.Grudge 1.0 | 21 | 23% | 24 |
| joe.ADinosaur 1.0 | 8 | 9% | 21 |
| throxbot.ThroxBot 0.1 | 8 | 9% | 21 |
| caimano.Furia_Ceca 0.22 | 8 | 9% | 18 |
| EH.Eagle 1.0.6 | 7 | 8% | 44 |
| sheldor.melee.nano.TestMelee 0.1 | 7 | 8% | 26 |
| wee.Gem 1.8.4 | 6 | 7% | 21 |
| techdude.kombat.FlamingKombat 1.5 | 5 | 5% | 21 |

Posture (Hadur's M records, 266 rounds): 150692 melee ticks, 46157 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 70 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 70 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 50481 sent, 44147 reached their opponent, 11176 virtual hits (25.3% of those reached).

## Melee bench: F28

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 264 over 8 battles (33.0 per battle, most in one battle 38). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.8 | 90.4 | 195 / 280 | 1.86 | 19.1% | 33881 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 19.1% | 195 |
| kid.test.NightFox .2 | 2.0 | 14.7% | 31 |
| uji.Antique 1.0 | 3.5 | 11.7% | 22 |
| qohnil.blot.BlotBot 3.61 | 4.1 | 10.9% | 15 |
| pfvicm.Sobieski 7.2.3b | 4.4 | 10.8% | 6 |
| ahr.ice.Ice 1.0.2 | 6.4 | 8.2% | 7 |
| amk.ChumbaWumba 0.3 | 6.8 | 8.1% | 3 |
| matt.advanced.Katana 1.0 | 8.1 | 6.0% | 1 |
| stelo.Lifestealer 1.0 | 9.4 | 5.2% | 0 |
| stelo.PianistNano 1.2 | 9.4 | 5.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 65.3 | 80.3 | 19 / 35 | 3839 |
| 2 | 1 | 69.8 | 92.7 | 28 / 35 | 4276 |
| 3 | 1 | 68.1 | 89.2 | 23 / 35 | 3967 |
| 4 | 1 | 69.6 | 92.4 | 27 / 35 | 4321 |
| 5 | 1 | 69.9 | 94.3 | 25 / 35 | 4463 |
| 6 | 1 | 68.7 | 90.5 | 23 / 35 | 4301 |
| 7 | 1 | 68.6 | 90.5 | 23 / 35 | 3990 |
| 8 | 1 | 70.7 | 93.7 | 27 / 35 | 4724 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kid.test.NightFox .2 | 112 | 88% |
| uji.Antique 1.0 | 56 | 95% |
| qohnil.blot.BlotBot 3.61 | 18 | 78% |
| pfvicm.Sobieski 7.2.3b | 15 | 87% |
| amk.ChumbaWumba 0.3 | 8 | 75% |
| ahr.ice.Ice 1.0.2 | 5 | 100% |
| matt.advanced.Katana 1.0 | 4 | 100% |
| stelo.PianistNano 1.2 | 1 | 100% |

Hadur died in 86 of 280 rounds, at a mean tick of 696. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kid.test.NightFox .2 | 24 | 28% | 58 |
| pfvicm.Sobieski 7.2.3b | 18 | 21% | 37 |
| uji.Antique 1.0 | 15 | 17% | 80 |
| amk.ChumbaWumba 0.3 | 14 | 16% | 22 |
| qohnil.blot.BlotBot 3.61 | 11 | 13% | 51 |
| ahr.ice.Ice 1.0.2 | 3 | 3% | 17 |
| stelo.Lifestealer 1.0 | 1 | 1% | 4 |
| matt.advanced.Katana 1.0 | 0 | 0% | 7 |
| stelo.PianistNano 1.2 | 0 | 0% | 4 |

Posture (Hadur's M records, 266 rounds): 166540 melee ticks, 52572 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 54 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 54 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 55486 sent, 48930 reached their opponent, 6758 virtual hits (13.8% of those reached).

## Melee bench: F29

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 247 over 8 battles (30.9 per battle, most in one battle 42). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.0 | 91.6 | 182 / 280 | 1.76 | 20.3% | 40637 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 20.3% | 182 |
| zyx.mega.YersiniaPestis 3.1 | 2.1 | 15.0% | 38 |
| deewiant.Anomaly 0.2 | 2.9 | 14.0% | 43 |
| myl.micro.Troodon 1.10 | 4.3 | 11.8% | 9 |
| jok.PheonixM 0.1.2 | 4.8 | 10.7% | 6 |
| ph.melee.ArcherME 0.3 | 6.0 | 8.3% | 0 |
| fullsail.TimbotNoPrediction 1.0 | 7.3 | 6.1% | 0 |
| DBall.Anarchy 0.1 | 7.9 | 5.5% | 3 |
| ap.Frederick 1.1 | 9.1 | 4.2% | 0 |
| jangs.ns51 1.0 | 9.8 | 3.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.8 | 89.8 | 22 / 35 | 5098 |
| 2 | 1 | 70.7 | 90.2 | 21 / 35 | 5142 |
| 3 | 1 | 71.9 | 94.3 | 23 / 35 | 5448 |
| 4 | 1 | 70.8 | 92.1 | 24 / 35 | 4652 |
| 5 | 1 | 71.3 | 92.7 | 23 / 35 | 4910 |
| 6 | 1 | 71.2 | 92.7 | 22 / 35 | 5051 |
| 7 | 1 | 69.5 | 86.3 | 23 / 35 | 4935 |
| 8 | 1 | 71.9 | 94.6 | 24 / 35 | 5401 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| zyx.mega.YersiniaPestis 3.1 | 88 | 82% |
| deewiant.Anomaly 0.2 | 80 | 75% |
| myl.micro.Troodon 1.10 | 26 | 88% |
| jok.PheonixM 0.1.2 | 21 | 86% |
| ap.Frederick 1.1 | 4 | 100% |
| ph.melee.ArcherME 0.3 | 2 | 100% |
| jangs.ns51 1.0 | 1 | 100% |
| DBall.Anarchy 0.1 | 1 | 100% |
| fullsail.TimbotNoPrediction 1.0 | 1 | 100% |

Hadur died in 99 of 280 rounds, at a mean tick of 945. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| deewiant.Anomaly 0.2 | 44 | 44% | 104 |
| zyx.mega.YersiniaPestis 3.1 | 27 | 27% | 104 |
| myl.micro.Troodon 1.10 | 14 | 14% | 30 |
| jok.PheonixM 0.1.2 | 11 | 11% | 25 |
| ph.melee.ArcherME 0.3 | 1 | 1% | 9 |
| fullsail.TimbotNoPrediction 1.0 | 1 | 1% | 4 |
| DBall.Anarchy 0.1 | 1 | 1% | 2 |
| jangs.ns51 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 265 rounds): 219961 melee ticks, 93557 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 41 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 41 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 69404 sent, 62993 reached their opponent, 8913 virtual hits (14.1% of those reached).

## Melee bench: F30

hadur117.Hadur 3.26aa against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 193 over 8 battles (24.1 per battle, most in one battle 28). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.9 | 82.4 | 120 / 280 | 2.41 | 19.1% | 35626 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 19.1% | 120 |
| darkcanuck.B26354 1.06 | 2.3 | 15.8% | 65 |
| stelo.PastFuture 2.3.2 | 3.0 | 14.5% | 35 |
| oog.melee.Capulet 1.2 | 3.8 | 14.1% | 43 |
| intruder.PrairieWolf 2.61 | 5.1 | 10.2% | 11 |
| tripphippy.Alice 1.1 | 6.3 | 8.6% | 4 |
| ntc.Opposite 1.5 | 6.9 | 8.1% | 1 |
| fowl3628800.LightningBolt 2.6.0 | 7.8 | 6.7% | 3 |
| GarmBox.Anger 1.0 | 9.0 | 2.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.8 | 88.2 | 21 / 35 | 4650 |
| 2 | 1 | 66.0 | 79.3 | 13 / 35 | 4469 |
| 3 | 1 | 66.2 | 78.6 | 13 / 35 | 4435 |
| 4 | 1 | 64.0 | 74.6 | 11 / 35 | 3873 |
| 5 | 1 | 67.8 | 84.3 | 13 / 35 | 4959 |
| 6 | 1 | 68.9 | 89.3 | 21 / 35 | 4655 |
| 7 | 1 | 65.8 | 80.0 | 12 / 35 | 4142 |
| 8 | 1 | 67.4 | 84.6 | 16 / 35 | 4443 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| darkcanuck.B26354 1.06 | 69 | 71% |
| oog.melee.Capulet 1.2 | 44 | 59% |
| stelo.PastFuture 2.3.2 | 32 | 69% |
| intruder.PrairieWolf 2.61 | 14 | 71% |
| tripphippy.Alice 1.1 | 8 | 88% |
| fowl3628800.LightningBolt 2.6.0 | 5 | 80% |
| ntc.Opposite 1.5 | 2 | 100% |

Hadur died in 161 of 280 rounds, at a mean tick of 904. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| darkcanuck.B26354 1.06 | 51 | 32% | 101 |
| stelo.PastFuture 2.3.2 | 41 | 25% | 62 |
| oog.melee.Capulet 1.2 | 32 | 20% | 57 |
| intruder.PrairieWolf 2.61 | 13 | 8% | 19 |
| tripphippy.Alice 1.1 | 8 | 5% | 18 |
| ntc.Opposite 1.5 | 7 | 4% | 11 |
| fowl3628800.LightningBolt 2.6.0 | 6 | 4% | 10 |
| GarmBox.Anger 1.0 | 2 | 1% | 2 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 266 rounds): 206335 melee ticks, 67445 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 40 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 40 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 59782 sent, 53853 reached their opponent, 8870 virtual hits (16.5% of those reached).

## Melee bench: F31

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 218 over 8 battles (27.3 per battle, most in one battle 33). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.4 | 83.2 | 114 / 280 | 2.51 | 17.1% | 32443 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| abc.Shadow 3.84i | 1.5 | 17.1% | 90 |
| hadur117.Hadur 3.26aa | 1.5 | 17.1% | 114 |
| gh.mini.Griezel 0.2 | 3.3 | 13.1% | 50 |
| d414.nano.Quantum 1.0.0 | 4.3 | 11.5% | 12 |
| spinnercat.micro.Tyger 0.1 | 4.5 | 11.3% | 12 |
| gh.nano.Grofvuil 0.2 | 6.0 | 8.4% | 0 |
| timmit.nano.TimDog 0.33 | 7.1 | 6.3% | 2 |
| fm.mammillarias 1.3 | 8.4 | 5.5% | 0 |
| tlp.ThreeLeggedPig 1 | 9.3 | 4.8% | 1 |
| Gecko.ultimateGeckoBot 1.0 | 9.3 | 5.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 66.8 | 85.1 | 13 / 35 | 4021 |
| 2 | 1 | 67.8 | 86.3 | 18 / 35 | 4207 |
| 3 | 1 | 66.2 | 81.6 | 13 / 35 | 4154 |
| 4 | 2 | 64.8 | 80.0 | 9 / 35 | 3744 |
| 5 | 1 | 67.0 | 87.3 | 16 / 35 | 3828 |
| 6 | 1 | 68.6 | 88.3 | 19 / 35 | 4774 |
| 7 | 2 | 63.5 | 76.2 | 10 / 35 | 3813 |
| 8 | 2 | 66.2 | 81.0 | 16 / 35 | 3902 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| abc.Shadow 3.84i | 89 | 67% |
| gh.mini.Griezel 0.2 | 39 | 62% |
| d414.nano.Quantum 1.0.0 | 17 | 88% |
| spinnercat.micro.Tyger 0.1 | 13 | 62% |
| gh.nano.Grofvuil 0.2 | 4 | 100% |
| timmit.nano.TimDog 0.33 | 3 | 67% |
| fm.mammillarias 1.3 | 1 | 100% |

Hadur died in 167 of 280 rounds, at a mean tick of 848. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| abc.Shadow 3.84i | 57 | 34% | 111 |
| gh.mini.Griezel 0.2 | 43 | 26% | 73 |
| d414.nano.Quantum 1.0.0 | 25 | 15% | 39 |
| spinnercat.micro.Tyger 0.1 | 21 | 13% | 25 |
| gh.nano.Grofvuil 0.2 | 10 | 6% | 15 |
| timmit.nano.TimDog 0.33 | 4 | 2% | 9 |
| fm.mammillarias 1.3 | 3 | 2% | 3 |
| Gecko.ultimateGeckoBot 1.0 | 2 | 1% | 3 |
| tlp.ThreeLeggedPig 1 | 1 | 1% | 2 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 266 rounds): 200897 melee ticks, 57053 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 32 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 32 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 63452 sent, 56835 reached their opponent, 9103 virtual hits (16.0% of those reached).

## Melee bench: F32

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 287 over 8 battles (35.9 per battle, most in one battle 48). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.2 | 90.6 | 201 / 280 | 1.84 | 19.5% | 39092 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 19.5% | 201 |
| kawigi.sbf.FloodHT 0.9.2 | 2.0 | 14.6% | 45 |
| apc.botM 3.0 | 3.3 | 11.4% | 15 |
| lxx.ConceptA 0.8 | 4.4 | 10.2% | 5 |
| vjik.UnViolation 1.1 | 5.0 | 9.7% | 8 |
| bayen.UbaMicro 1.4 | 5.5 | 9.0% | 1 |
| yk.JahMicro 1.0 | 7.4 | 7.4% | 4 |
| panzer.Panzer 0.2 | 7.5 | 7.1% | 0 |
| conscience.Electron 1.3g | 9.1 | 6.1% | 1 |
| donjezza.Jezza 1.0 | 9.9 | 4.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.5 | 90.5 | 21 / 35 | 4667 |
| 2 | 1 | 68.7 | 87.3 | 27 / 35 | 4961 |
| 3 | 1 | 68.9 | 88.3 | 23 / 35 | 5188 |
| 4 | 1 | 69.3 | 92.1 | 25 / 35 | 4620 |
| 5 | 1 | 68.7 | 86.7 | 23 / 35 | 5155 |
| 6 | 1 | 68.9 | 89.8 | 27 / 35 | 4596 |
| 7 | 1 | 70.1 | 95.2 | 27 / 35 | 4732 |
| 8 | 1 | 70.9 | 95.2 | 28 / 35 | 5173 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kawigi.sbf.FloodHT 0.9.2 | 122 | 81% |
| apc.botM 3.0 | 36 | 89% |
| lxx.ConceptA 0.8 | 21 | 95% |
| vjik.UnViolation 1.1 | 19 | 95% |
| bayen.UbaMicro 1.4 | 12 | 100% |
| yk.JahMicro 1.0 | 11 | 91% |
| panzer.Panzer 0.2 | 4 | 100% |
| donjezza.Jezza 1.0 | 4 | 100% |
| conscience.Electron 1.3g | 2 | 100% |

Hadur died in 80 of 280 rounds, at a mean tick of 686. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kawigi.sbf.FloodHT 0.9.2 | 32 | 40% | 124 |
| lxx.ConceptA 0.8 | 16 | 20% | 29 |
| apc.botM 3.0 | 10 | 13% | 53 |
| yk.JahMicro 1.0 | 7 | 9% | 15 |
| bayen.UbaMicro 1.4 | 5 | 6% | 14 |
| panzer.Panzer 0.2 | 4 | 5% | 9 |
| vjik.UnViolation 1.1 | 3 | 4% | 22 |
| conscience.Electron 1.3g | 3 | 4% | 9 |
| donjezza.Jezza 1.0 | 0 | 0% | 3 |

Posture (Hadur's M records, 266 rounds): 162031 melee ticks, 75539 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 103 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 103 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 54282 sent, 47581 reached their opponent, 8114 virtual hits (17.1% of those reached).

## Melee bench: F33

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 235 over 8 battles (29.4 per battle, most in one battle 41). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.8 | 91.3 | 187 / 280 | 1.78 | 20.2% | 41674 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 20.2% | 187 |
| maribo.Quester 0.3 | 2.0 | 16.2% | 38 |
| sheldor.melee.nano.NaturalScience 1.2.1 | 3.1 | 12.6% | 25 |
| gre.svman4.Leonidas 1.3.2 | 4.4 | 10.7% | 13 |
| labg.Cataclysm 2.05 | 5.1 | 9.5% | 8 |
| kinsen.melee.Angsaichmophobia 1.8c | 6.0 | 8.8% | 7 |
| baal.nano.N 1.42 | 6.4 | 8.8% | 2 |
| zyx.micro.Ant 1.1 | 8.5 | 5.4% | 0 |
| sanja.First 0.1 | 8.5 | 5.1% | 0 |
| com.blogspot.malinkody.DestrobotMalin 1.0 | 10.0 | 2.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.5 | 90.2 | 23 / 35 | 5088 |
| 2 | 1 | 71.0 | 92.7 | 27 / 35 | 5145 |
| 3 | 1 | 70.7 | 91.4 | 24 / 35 | 4893 |
| 4 | 1 | 70.2 | 88.6 | 21 / 35 | 5240 |
| 5 | 1 | 71.2 | 91.7 | 24 / 35 | 5448 |
| 6 | 1 | 72.1 | 95.6 | 27 / 35 | 5563 |
| 7 | 1 | 70.5 | 90.2 | 21 / 35 | 5026 |
| 8 | 1 | 70.5 | 90.2 | 20 / 35 | 5271 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| maribo.Quester 0.3 | 91 | 90% |
| sheldor.melee.nano.NaturalScience 1.2.1 | 48 | 81% |
| gre.svman4.Leonidas 1.3.2 | 38 | 92% |
| labg.Cataclysm 2.05 | 15 | 80% |
| kinsen.melee.Angsaichmophobia 1.8c | 11 | 100% |
| baal.nano.N 1.42 | 8 | 88% |
| zyx.micro.Ant 1.1 | 1 | 100% |

Hadur died in 93 of 280 rounds, at a mean tick of 971. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| maribo.Quester 0.3 | 41 | 44% | 121 |
| sheldor.melee.nano.NaturalScience 1.2.1 | 17 | 18% | 63 |
| gre.svman4.Leonidas 1.3.2 | 14 | 15% | 33 |
| kinsen.melee.Angsaichmophobia 1.8c | 9 | 10% | 17 |
| labg.Cataclysm 2.05 | 7 | 8% | 26 |
| zyx.micro.Ant 1.1 | 3 | 3% | 5 |
| baal.nano.N 1.42 | 2 | 2% | 10 |
| sanja.First 0.1 | 0 | 0% | 4 |
| com.blogspot.malinkody.DestrobotMalin 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 264 rounds): 225594 melee ticks, 76199 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 54 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 54 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 70324 sent, 63698 reached their opponent, 8581 virtual hits (13.5% of those reached).

## Melee bench: F34

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 211 over 8 battles (26.4 per battle, most in one battle 33). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.4 | 91.7 | 169 / 280 | 1.74 | 20.2% | 46314 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 20.2% | 169 |
| kid.Gladiator .7.2 | 2.1 | 16.4% | 47 |
| stelo.Spread 0.9 | 2.9 | 15.3% | 44 |
| jcs.Seth 1.8 | 4.3 | 11.1% | 16 |
| tcf.Reach 3 | 4.9 | 10.4% | 4 |
| cli.Dancer 1.1 | 5.9 | 9.1% | 1 |
| ratosh.Wesco 1.4 | 7.0 | 7.3% | 1 |
| amk.Punbot.Punbot 0.01 | 8.1 | 4.6% | 0 |
| sample.VelociRobot 1.0 | 9.0 | 3.1% | 0 |
| sample.RamFire 1.0 | 9.9 | 2.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.0 | 90.8 | 18 / 35 | 5755 |
| 2 | 1 | 70.6 | 88.9 | 19 / 35 | 5465 |
| 3 | 1 | 71.9 | 94.0 | 24 / 35 | 5898 |
| 4 | 1 | 71.6 | 93.7 | 21 / 35 | 5923 |
| 5 | 1 | 72.3 | 94.9 | 25 / 35 | 5786 |
| 6 | 1 | 70.4 | 88.9 | 21 / 35 | 5500 |
| 7 | 1 | 71.6 | 91.1 | 21 / 35 | 5980 |
| 8 | 1 | 71.5 | 91.7 | 20 / 35 | 6007 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| stelo.Spread 0.9 | 87 | 79% |
| kid.Gladiator .7.2 | 84 | 74% |
| jcs.Seth 1.8 | 26 | 81% |
| tcf.Reach 3 | 16 | 81% |
| ratosh.Wesco 1.4 | 3 | 67% |
| cli.Dancer 1.1 | 3 | 67% |

Hadur died in 112 of 280 rounds, at a mean tick of 1099. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kid.Gladiator .7.2 | 43 | 38% | 89 |
| stelo.Spread 0.9 | 38 | 34% | 110 |
| jcs.Seth 1.8 | 14 | 13% | 42 |
| tcf.Reach 3 | 12 | 11% | 28 |
| ratosh.Wesco 1.4 | 3 | 3% | 6 |
| cli.Dancer 1.1 | 1 | 1% | 4 |
| sample.VelociRobot 1.0 | 0 | 0% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 264 rounds): 222231 melee ticks, 114057 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 33 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 33 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 66615 sent, 60182 reached their opponent, 9619 virtual hits (16.0% of those reached).

## Melee bench: F35

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 197 over 8 battles (24.6 per battle, most in one battle 27). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.2 | 85.8 | 103 / 280 | 2.28 | 17.4% | 33916 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| cz.libors.Ogi v1 | 1.3 | 18.4% | 140 |
| hadur117.Hadur 3.26aa | 1.8 | 17.4% | 103 |
| dmh.robocode.robot.BlackDeath 9.2 | 3.6 | 12.1% | 13 |
| gh.mini.Gruwel 0.9 | 3.8 | 12.5% | 18 |
| rz.HawkOnFire 0.1 | 4.6 | 11.5% | 6 |
| wit.Chuliath 1.0 | 6.3 | 6.7% | 0 |
| amk.ShizzleStiX.ShizzleStiX 0.6 | 7.0 | 6.2% | 0 |
| myl.nano.KomoriNinja 1.1 | 7.9 | 5.6% | 0 |
| dans.Cinnamon 1.2 | 9.4 | 4.8% | 0 |
| stelo.MyAgileRobot 0.2 | 9.5 | 4.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 65.9 | 83.2 | 10 / 35 | 4009 |
| 2 | 1 | 67.7 | 87.0 | 16 / 35 | 4160 |
| 3 | 2 | 67.6 | 88.6 | 14 / 35 | 4025 |
| 4 | 2 | 66.6 | 82.5 | 12 / 35 | 4285 |
| 5 | 1 | 68.5 | 87.3 | 16 / 35 | 4676 |
| 6 | 2 | 65.3 | 81.6 | 7 / 35 | 4105 |
| 7 | 2 | 67.9 | 89.2 | 12 / 35 | 4339 |
| 8 | 2 | 68.2 | 86.7 | 16 / 35 | 4317 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| cz.libors.Ogi v1 | 129 | 43% |
| gh.mini.Gruwel 0.9 | 26 | 73% |
| dmh.robocode.robot.BlackDeath 9.2 | 22 | 68% |
| rz.HawkOnFire 0.1 | 14 | 93% |
| amk.ShizzleStiX.ShizzleStiX 0.6 | 1 | 100% |

Hadur died in 177 of 280 rounds, at a mean tick of 1056. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| cz.libors.Ogi v1 | 106 | 60% | 165 |
| gh.mini.Gruwel 0.9 | 23 | 13% | 44 |
| dmh.robocode.robot.BlackDeath 9.2 | 22 | 12% | 34 |
| rz.HawkOnFire 0.1 | 18 | 10% | 25 |
| amk.ShizzleStiX.ShizzleStiX 0.6 | 4 | 2% | 5 |
| stelo.MyAgileRobot 0.2 | 2 | 1% | 2 |
| myl.nano.KomoriNinja 1.1 | 1 | 1% | 2 |
| wit.Chuliath 1.0 | 1 | 1% | 1 |
| dans.Cinnamon 1.2 | 0 | 0% | 1 |

Posture (Hadur's M records, 267 rounds): 196028 melee ticks, 135138 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 37 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 37 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 1.

Targeting waves (267 rounds): 58787 sent, 52126 reached their opponent, 7792 virtual hits (14.9% of those reached).

## Melee bench: F36

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 285 over 8 battles (35.6 per battle, most in one battle 40). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.8 | 93.5 | 210 / 280 | 1.58 | 21.3% | 45931 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 21.3% | 210 |
| alpha.RainingFire 1.0 | 2.4 | 12.6% | 21 |
| bzdp.Pansy 2.1 | 3.6 | 11.8% | 12 |
| mz.Cork 0.1 | 4.4 | 10.9% | 18 |
| bvh.micro.Freya 0.3 | 4.4 | 10.8% | 11 |
| bvh.mini.Fenrir 0.39 | 5.6 | 9.8% | 4 |
| m3thos.Eva02 0.7.1 | 6.6 | 9.2% | 5 |
| squidM.TentalceMeleeNano 1.1 | 8.5 | 5.2% | 1 |
| dl.BetterWalls 1.0 | 8.5 | 5.0% | 0 |
| sample.MyFirstRobot 1.0 | 10.0 | 3.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.3 | 93.7 | 27 / 35 | 5879 |
| 2 | 1 | 71.1 | 88.9 | 26 / 35 | 5742 |
| 3 | 1 | 71.7 | 92.7 | 26 / 35 | 5834 |
| 4 | 1 | 72.3 | 94.6 | 29 / 35 | 5811 |
| 5 | 1 | 72.0 | 95.2 | 27 / 35 | 5975 |
| 6 | 1 | 71.3 | 93.3 | 22 / 35 | 5768 |
| 7 | 1 | 71.6 | 95.2 | 27 / 35 | 5485 |
| 8 | 1 | 71.8 | 94.6 | 26 / 35 | 5437 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| bzdp.Pansy 2.1 | 62 | 92% |
| alpha.RainingFire 1.0 | 49 | 82% |
| mz.Cork 0.1 | 48 | 92% |
| bvh.micro.Freya 0.3 | 39 | 92% |
| bvh.mini.Fenrir 0.39 | 22 | 82% |
| m3thos.Eva02 0.7.1 | 15 | 87% |
| dl.BetterWalls 1.0 | 1 | 100% |
| sample.MyFirstRobot 1.0 | 1 | 100% |

Hadur died in 71 of 280 rounds, at a mean tick of 853. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| alpha.RainingFire 1.0 | 16 | 23% | 64 |
| bzdp.Pansy 2.1 | 12 | 17% | 63 |
| mz.Cork 0.1 | 12 | 17% | 54 |
| bvh.mini.Fenrir 0.39 | 11 | 15% | 22 |
| bvh.micro.Freya 0.3 | 10 | 14% | 35 |
| m3thos.Eva02 0.7.1 | 8 | 11% | 22 |
| squidM.TentalceMeleeNano 1.1 | 1 | 1% | 7 |
| dl.BetterWalls 1.0 | 0 | 0% | 7 |
| sample.MyFirstRobot 1.0 | 0 | 0% | 4 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 264 rounds): 188936 melee ticks, 64582 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 65 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 65 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 63760 sent, 57483 reached their opponent, 11035 virtual hits (19.2% of those reached).

## Melee bench: F37

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 352 over 8 battles (44.0 per battle, most in one battle 50). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.8 | 89.0 | 208 / 280 | 1.99 | 19.5% | 46850 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 19.5% | 208 |
| com.syncleus.robocode.Dreadnaught 0.1 | 2.1 | 11.3% | 14 |
| germ.TheMind .2 | 3.8 | 9.9% | 10 |
| agrach.Dalek 1.0 | 5.3 | 9.2% | 13 |
| EBBU.Sim2 1.02 | 5.4 | 9.1% | 4 |
| lmk.ACPFinal 0.1 | 5.8 | 9.0% | 7 |
| stelo.UntouchableNano 1.3 | 6.4 | 9.0% | 12 |
| mn.nano.perceptual.Impact 1.3.0 | 7.0 | 8.5% | 5 |
| mb.Beast 0.1 | 8.5 | 7.9% | 5 |
| skm.Ryubot 1.0 | 9.9 | 6.7% | 2 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.9 | 88.9 | 22 / 35 | 6132 |
| 2 | 1 | 68.1 | 86.0 | 25 / 35 | 5704 |
| 3 | 1 | 66.3 | 82.5 | 22 / 35 | 5366 |
| 4 | 1 | 68.1 | 86.3 | 27 / 35 | 5616 |
| 5 | 1 | 69.6 | 92.4 | 27 / 35 | 5921 |
| 6 | 1 | 69.9 | 92.7 | 28 / 35 | 6062 |
| 7 | 1 | 69.8 | 91.7 | 29 / 35 | 6106 |
| 8 | 1 | 69.3 | 91.1 | 28 / 35 | 5943 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| stelo.UntouchableNano 1.3 | 37 | 89% |
| com.syncleus.robocode.Dreadnaught 0.1 | 32 | 100% |
| mb.Beast 0.1 | 31 | 100% |
| agrach.Dalek 1.0 | 31 | 90% |
| germ.TheMind .2 | 29 | 90% |
| lmk.ACPFinal 0.1 | 28 | 93% |
| EBBU.Sim2 1.02 | 18 | 100% |
| skm.Ryubot 1.0 | 9 | 100% |
| mn.nano.perceptual.Impact 1.3.0 | 7 | 71% |

Hadur died in 72 of 280 rounds, at a mean tick of 424. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| mn.nano.perceptual.Impact 1.3.0 | 20 | 28% | 28 |
| com.syncleus.robocode.Dreadnaught 0.1 | 14 | 19% | 51 |
| agrach.Dalek 1.0 | 7 | 10% | 48 |
| germ.TheMind .2 | 7 | 10% | 27 |
| stelo.UntouchableNano 1.3 | 6 | 8% | 33 |
| lmk.ACPFinal 0.1 | 6 | 8% | 30 |
| EBBU.Sim2 1.02 | 6 | 8% | 25 |
| mb.Beast 0.1 | 4 | 6% | 30 |
| skm.Ryubot 1.0 | 2 | 3% | 5 |

Posture (Hadur's M records, 267 rounds): 127603 melee ticks, 32194 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 58 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 58 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 1.

Targeting waves (267 rounds): 42318 sent, 36194 reached their opponent, 10132 virtual hits (28.0% of those reached).

## Melee bench: F38

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 225 over 8 battles (28.1 per battle, most in one battle 38). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.3 | 88.3 | 168 / 280 | 2.05 | 19.1% | 40342 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 19.1% | 168 |
| justin.Mallais 14.0 | 2.0 | 15.7% | 58 |
| bvh.mini.Freya 0.55 | 3.1 | 12.6% | 10 |
| bts.mega.Gnarly 1.4 | 4.1 | 11.4% | 27 |
| cs.Wren 1.0 | 5.3 | 10.2% | 6 |
| kdf.KoulDestroyer 1.0 | 5.5 | 9.7% | 11 |
| davidalves.net.DuelistNanoMelee 1.01 | 7.1 | 7.7% | 1 |
| kawigi.spare.SpareParts 0.7.6nosnd | 7.9 | 6.4% | 0 |
| matt.UnderDark3 2.4.34 | 9.3 | 3.9% | 0 |
| bzdp.BoxCar 2.0 | 9.8 | 3.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.2 | 95.2 | 29 / 35 | 5733 |
| 2 | 1 | 69.4 | 89.2 | 24 / 35 | 5071 |
| 3 | 1 | 69.4 | 87.3 | 21 / 35 | 5188 |
| 4 | 1 | 69.7 | 90.5 | 19 / 35 | 5002 |
| 5 | 1 | 68.2 | 85.1 | 19 / 35 | 4831 |
| 6 | 1 | 66.6 | 81.0 | 13 / 35 | 4577 |
| 7 | 1 | 69.6 | 89.8 | 22 / 35 | 4898 |
| 8 | 1 | 69.4 | 88.6 | 21 / 35 | 5042 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| justin.Mallais 14.0 | 91 | 80% |
| bts.mega.Gnarly 1.4 | 42 | 83% |
| bvh.mini.Freya 0.55 | 31 | 87% |
| kdf.KoulDestroyer 1.0 | 16 | 81% |
| cs.Wren 1.0 | 15 | 87% |
| davidalves.net.DuelistNanoMelee 1.01 | 4 | 100% |
| kawigi.spare.SpareParts 0.7.6nosnd | 2 | 100% |
| matt.UnderDark3 2.4.34 | 1 | 100% |

Hadur died in 113 of 280 rounds, at a mean tick of 740. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| justin.Mallais 14.0 | 46 | 41% | 117 |
| bvh.mini.Freya 0.55 | 22 | 19% | 41 |
| kdf.KoulDestroyer 1.0 | 14 | 12% | 26 |
| bts.mega.Gnarly 1.4 | 11 | 10% | 37 |
| cs.Wren 1.0 | 9 | 8% | 30 |
| davidalves.net.DuelistNanoMelee 1.01 | 5 | 4% | 14 |
| kawigi.spare.SpareParts 0.7.6nosnd | 4 | 4% | 10 |
| bzdp.BoxCar 2.0 | 1 | 1% | 2 |
| matt.UnderDark3 2.4.34 | 0 | 0% | 2 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 268 rounds): 183502 melee ticks, 53775 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 38 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (268 rounds): longest scan gap while four or more were alive 38 ticks (268 rounds over 8); rounds whose longest gap at any count was over 8: 268; robots dropped as dead without a death event: 0.

Targeting waves (268 rounds): 59284 sent, 52295 reached their opponent, 10591 virtual hits (20.3% of those reached).

## Melee bench: F39

hadur117.Hadur 3.26aa against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 249 over 8 battles (31.1 per battle, most in one battle 40). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.3 | 92.8 | 201 / 280 | 1.58 | 23.0% | 46925 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 23.0% | 201 |
| bvh.fry.Freya 0.82 | 2.1 | 16.2% | 14 |
| az.Ololobot 0.2.4 | 2.9 | 14.6% | 59 |
| winamp32.micro.MicroMacro 1.0 | 4.6 | 9.4% | 1 |
| gimp.GimpBot 0.1 | 5.5 | 8.7% | 1 |
| apollokidd.ApolloKidd 0.9 | 5.6 | 8.5% | 0 |
| stelo.SoRobotNanoMelee 1.2 | 6.4 | 7.8% | 4 |
| whitesquare.robots.SkynetAdvanced 1.1 | 8.3 | 6.0% | 0 |
| dcs.Eater_of_Worlds 1.1.3-A | 8.6 | 5.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.5 | 91.8 | 23 / 35 | 6302 |
| 2 | 1 | 70.0 | 90.0 | 21 / 35 | 5552 |
| 3 | 1 | 72.4 | 96.1 | 28 / 35 | 6212 |
| 4 | 1 | 71.5 | 92.9 | 28 / 35 | 5821 |
| 5 | 1 | 72.9 | 97.5 | 29 / 35 | 6161 |
| 6 | 1 | 70.8 | 90.0 | 24 / 35 | 5661 |
| 7 | 1 | 71.3 | 93.2 | 26 / 35 | 5606 |
| 8 | 1 | 70.4 | 90.7 | 22 / 35 | 5610 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| az.Ololobot 0.2.4 | 117 | 72% |
| bvh.fry.Freya 0.82 | 97 | 89% |
| stelo.SoRobotNanoMelee 1.2 | 11 | 91% |
| winamp32.micro.MicroMacro 1.0 | 9 | 100% |
| gimp.GimpBot 0.1 | 7 | 100% |
| apollokidd.ApolloKidd 0.9 | 4 | 100% |
| dcs.Eater_of_Worlds 1.1.3-A | 1 | 100% |

Hadur died in 79 of 280 rounds, at a mean tick of 1073. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| az.Ololobot 0.2.4 | 39 | 49% | 128 |
| bvh.fry.Freya 0.82 | 31 | 39% | 92 |
| gimp.GimpBot 0.1 | 2 | 3% | 14 |
| stelo.SoRobotNanoMelee 1.2 | 2 | 3% | 7 |
| dcs.Eater_of_Worlds 1.1.3-A | 2 | 3% | 7 |
| winamp32.micro.MicroMacro 1.0 | 1 | 1% | 19 |
| apollokidd.ApolloKidd 0.9 | 1 | 1% | 9 |
| whitesquare.robots.SkynetAdvanced 1.1 | 1 | 1% | 3 |

Posture (Hadur's M records, 266 rounds): 205010 melee ticks, 116560 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 91 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 91 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 59027 sent, 53204 reached their opponent, 9326 virtual hits (17.5% of those reached).

## Melee bench: F40

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 267 over 8 battles (33.4 per battle, most in one battle 38). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.4 | 91.2 | 195 / 280 | 1.79 | 20.8% | 45526 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 20.8% | 195 |
| kawigi.mini.Coriantumr 1.1 | 2.0 | 14.6% | 42 |
| kano.gamma.KanoGamma 1.8 | 3.0 | 12.6% | 16 |
| mz.AntiGrav 1.0 | 4.8 | 10.6% | 4 |
| Polkwane.SmashMelee 1.0 | 4.8 | 10.6% | 5 |
| stelo.Randomness 1.0 | 6.0 | 9.2% | 15 |
| alpha.BlackIce 1.0 | 6.5 | 8.6% | 2 |
| amk.superstrike.SuperStrike 0.3 | 8.0 | 6.2% | 0 |
| testantiswapgun.AntiSwap 1.0 | 9.4 | 3.7% | 1 |
| sample.Corners 1.0 | 9.6 | 3.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.9 | 91.4 | 25 / 35 | 5364 |
| 2 | 1 | 71.1 | 91.4 | 22 / 35 | 5637 |
| 3 | 1 | 71.8 | 92.4 | 28 / 35 | 5667 |
| 4 | 1 | 70.9 | 89.5 | 23 / 35 | 5601 |
| 5 | 1 | 71.6 | 90.5 | 23 / 35 | 5935 |
| 6 | 1 | 71.5 | 91.7 | 23 / 35 | 5711 |
| 7 | 1 | 71.1 | 89.8 | 22 / 35 | 5716 |
| 8 | 1 | 72.3 | 92.7 | 29 / 35 | 5895 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kawigi.mini.Coriantumr 1.1 | 77 | 86% |
| kano.gamma.KanoGamma 1.8 | 58 | 90% |
| mz.AntiGrav 1.0 | 32 | 94% |
| Polkwane.SmashMelee 1.0 | 24 | 92% |
| stelo.Randomness 1.0 | 18 | 72% |
| alpha.BlackIce 1.0 | 8 | 100% |
| amk.superstrike.SuperStrike 0.3 | 4 | 100% |

Hadur died in 85 of 280 rounds, at a mean tick of 815. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kawigi.mini.Coriantumr 1.1 | 26 | 31% | 78 |
| kano.gamma.KanoGamma 1.8 | 17 | 20% | 68 |
| stelo.Randomness 1.0 | 15 | 18% | 35 |
| Polkwane.SmashMelee 1.0 | 12 | 14% | 35 |
| mz.AntiGrav 1.0 | 9 | 11% | 35 |
| alpha.BlackIce 1.0 | 4 | 5% | 13 |
| amk.superstrike.SuperStrike 0.3 | 2 | 2% | 11 |
| sample.Corners 1.0 | 0 | 0% | 2 |
| testantiswapgun.AntiSwap 1.0 | 0 | 0% | 2 |

Posture (Hadur's M records, 264 rounds): 195256 melee ticks, 57174 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 208 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 208 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 1.

Targeting waves (264 rounds): 61942 sent, 55202 reached their opponent, 10672 virtual hits (19.3% of those reached).

## Melee bench: F41

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 207 over 8 battles (25.9 per battle, most in one battle 29). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.7 | 89.8 | 174 / 280 | 1.91 | 19.3% | 38253 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 19.3% | 174 |
| eem.EvBotNG v12.8 | 2.0 | 15.4% | 63 |
| ary.Swarm 1.1 | 3.3 | 13.0% | 15 |
| lessonz.robocode.Oz 0.5.0 | 3.9 | 12.3% | 16 |
| simonton.nano.MeleeSeed 1.8 | 4.9 | 10.9% | 11 |
| shrub.Silver v048 | 6.1 | 8.8% | 1 |
| zyx.nano.Ant 1.1 | 6.9 | 7.2% | 0 |
| jsal.Jsalbot 1.0 | 8.3 | 5.6% | 0 |
| stelo.Mirror 1.1 | 8.8 | 5.2% | 0 |
| acogdev.alpha 0.2 | 10.0 | 2.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.7 | 87.0 | 20 / 35 | 4627 |
| 2 | 1 | 70.4 | 90.8 | 25 / 35 | 4982 |
| 3 | 1 | 68.7 | 88.6 | 20 / 35 | 4223 |
| 4 | 1 | 69.3 | 88.6 | 19 / 35 | 4914 |
| 5 | 1 | 70.6 | 91.7 | 24 / 35 | 4907 |
| 6 | 1 | 70.3 | 90.5 | 23 / 35 | 5012 |
| 7 | 1 | 69.8 | 89.8 | 21 / 35 | 4724 |
| 8 | 1 | 70.2 | 91.7 | 22 / 35 | 4864 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.EvBotNG v12.8 | 105 | 72% |
| lessonz.robocode.Oz 0.5.0 | 43 | 88% |
| ary.Swarm 1.1 | 38 | 92% |
| simonton.nano.MeleeSeed 1.8 | 23 | 87% |
| shrub.Silver v048 | 2 | 100% |
| stelo.Mirror 1.1 | 1 | 100% |
| zyx.nano.Ant 1.1 | 1 | 100% |
| jsal.Jsalbot 1.0 | 1 | 100% |

Hadur died in 106 of 280 rounds, at a mean tick of 919. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.EvBotNG v12.8 | 50 | 47% | 121 |
| lessonz.robocode.Oz 0.5.0 | 20 | 19% | 48 |
| ary.Swarm 1.1 | 16 | 15% | 51 |
| simonton.nano.MeleeSeed 1.8 | 12 | 11% | 35 |
| shrub.Silver v048 | 5 | 5% | 11 |
| stelo.Mirror 1.1 | 1 | 1% | 3 |
| zyx.nano.Ant 1.1 | 1 | 1% | 3 |
| acogdev.alpha 0.2 | 1 | 1% | 1 |
| jsal.Jsalbot 1.0 | 0 | 0% | 5 |

Posture (Hadur's M records, 267 rounds): 201475 melee ticks, 98024 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 71 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 71 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 1.

Targeting waves (267 rounds): 64754 sent, 58036 reached their opponent, 8642 virtual hits (14.9% of those reached).

## Melee bench: F42

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 243 over 8 battles (30.4 per battle, most in one battle 36). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.4 | 92.2 | 193 / 280 | 1.70 | 20.8% | 48857 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 20.8% | 193 |
| wompi.Wallaby 5.1 | 2.0 | 15.2% | 47 |
| ara.Shera 0.88 | 3.5 | 13.5% | 24 |
| maribo.mini.MiniQuester 0.1 | 3.5 | 13.6% | 16 |
| amz.NanoClone 1.41 | 5.0 | 8.6% | 0 |
| dsw.StaticD 1.0 | 6.8 | 6.4% | 0 |
| maribo.IotaCT 1.1 | 7.1 | 6.2% | 0 |
| stelo.MirrorMicro 1.0 | 7.3 | 6.1% | 0 |
| mme.NikeEnhanced 2.0 | 8.9 | 5.4% | 0 |
| de.simpleworks.robocode.bots.swiBot 1.1 | 10.0 | 4.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.9 | 94.3 | 26 / 35 | 6243 |
| 2 | 1 | 70.6 | 91.1 | 20 / 35 | 5981 |
| 3 | 1 | 71.7 | 93.0 | 22 / 35 | 6267 |
| 4 | 1 | 71.1 | 88.9 | 22 / 35 | 6534 |
| 5 | 1 | 72.2 | 94.9 | 29 / 35 | 6169 |
| 6 | 1 | 69.9 | 87.9 | 19 / 35 | 5693 |
| 7 | 1 | 72.1 | 93.7 | 28 / 35 | 6158 |
| 8 | 1 | 71.7 | 94.0 | 27 / 35 | 5812 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| wompi.Wallaby 5.1 | 120 | 90% |
| maribo.mini.MiniQuester 0.1 | 51 | 90% |
| ara.Shera 0.88 | 44 | 77% |
| amz.NanoClone 1.41 | 2 | 100% |
| mme.NikeEnhanced 2.0 | 2 | 100% |
| dsw.StaticD 1.0 | 1 | 100% |

Hadur died in 87 of 280 rounds, at a mean tick of 912. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| ara.Shera 0.88 | 33 | 38% | 83 |
| wompi.Wallaby 5.1 | 28 | 32% | 112 |
| maribo.mini.MiniQuester 0.1 | 16 | 18% | 57 |
| amz.NanoClone 1.41 | 4 | 5% | 8 |
| dsw.StaticD 1.0 | 3 | 3% | 9 |
| stelo.MirrorMicro 1.0 | 2 | 2% | 3 |
| de.simpleworks.robocode.bots.swiBot 1.1 | 1 | 1% | 2 |
| maribo.IotaCT 1.1 | 0 | 0% | 3 |
| mme.NikeEnhanced 2.0 | 0 | 0% | 2 |

Posture (Hadur's M records, 266 rounds): 211917 melee ticks, 64887 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 33 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 33 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 66454 sent, 59898 reached their opponent, 11135 virtual hits (18.6% of those reached).

## Melee bench: F43

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 195 over 8 battles (24.4 per battle, most in one battle 36). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.8 | 83.5 | 79 / 280 | 2.49 | 17.1% | 35792 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| jk.melee.Neuromancer 7.12 | 1.0 | 20.3% | 177 |
| hadur117.Hadur 3.26aa | 2.0 | 17.1% | 79 |
| brainfade.melee.Dusk 0.44 | 3.1 | 12.7% | 18 |
| dummy.micro.Sparrow 2.5 | 4.3 | 11.2% | 2 |
| wcsv.melee.EngineerMelee 0.1 | 4.8 | 10.6% | 2 |
| Krabb.akim2.Akim2 1.1b | 6.1 | 9.0% | 2 |
| jab.DiamondStealer 5 | 7.3 | 7.8% | 0 |
| mz.NanoGod 2.02 | 7.5 | 7.3% | 1 |
| cvt.Firsty 1.0 | 9.0 | 3.7% | 0 |
| sample.SittingDuck 1.0 | 10.0 | 0.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 66.6 | 81.0 | 8 / 35 | 4355 |
| 2 | 2 | 69.1 | 86.7 | 12 / 35 | 4685 |
| 3 | 2 | 67.3 | 82.2 | 9 / 35 | 4445 |
| 4 | 2 | 68.1 | 84.1 | 12 / 35 | 4437 |
| 5 | 2 | 67.4 | 81.6 | 7 / 35 | 4454 |
| 6 | 2 | 67.7 | 82.9 | 13 / 35 | 4323 |
| 7 | 2 | 68.7 | 86.7 | 11 / 35 | 4581 |
| 8 | 2 | 67.3 | 82.9 | 7 / 35 | 4512 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| jk.melee.Neuromancer 7.12 | 117 | 33% |
| brainfade.melee.Dusk 0.44 | 32 | 81% |
| dummy.micro.Sparrow 2.5 | 9 | 89% |
| wcsv.melee.EngineerMelee 0.1 | 6 | 67% |
| Krabb.akim2.Akim2 1.1b | 2 | 100% |

Hadur died in 202 of 280 rounds, at a mean tick of 1619. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| jk.melee.Neuromancer 7.12 | 128 | 63% | 165 |
| brainfade.melee.Dusk 0.44 | 33 | 16% | 62 |
| dummy.micro.Sparrow 2.5 | 14 | 7% | 22 |
| wcsv.melee.EngineerMelee 0.1 | 13 | 6% | 16 |
| mz.NanoGod 2.02 | 7 | 3% | 7 |
| Krabb.akim2.Akim2 1.1b | 5 | 2% | 7 |
| jab.DiamondStealer 5 | 1 | 0% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 267 rounds): 205873 melee ticks, 243435 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 87 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 87 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 63113 sent, 56388 reached their opponent, 8958 virtual hits (15.9% of those reached).

## Melee bench: F44

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 273 over 8 battles (34.1 per battle, most in one battle 41). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.7 | 95.6 | 225 / 280 | 1.39 | 22.1% | 50367 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 22.1% | 225 |
| stelo.Liblix 0.3.1 | 2.0 | 15.2% | 39 |
| tzu.TheArtOfWar 1.2 | 3.0 | 13.2% | 12 |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 4.5 | 9.2% | 1 |
| jwirde.Gort 2.0 | 4.6 | 9.3% | 2 |
| stf.PanzerGeneral 0.1 | 6.8 | 7.5% | 1 |
| disan.Chair 2.2.0 | 7.1 | 7.1% | 2 |
| wompi.Quokka 1.6 | 7.1 | 6.9% | 2 |
| sample.Crazy 1.0 | 9.3 | 4.8% | 0 |
| amk.jointstrike.JointStrike 0.2 | 9.6 | 4.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.8 | 96.8 | 30 / 35 | 6059 |
| 2 | 1 | 72.6 | 96.2 | 29 / 35 | 6028 |
| 3 | 1 | 72.7 | 95.9 | 27 / 35 | 6520 |
| 4 | 1 | 72.8 | 95.6 | 29 / 35 | 6384 |
| 5 | 1 | 72.6 | 95.6 | 28 / 35 | 6275 |
| 6 | 1 | 73.3 | 94.6 | 27 / 35 | 6668 |
| 7 | 1 | 71.5 | 92.4 | 25 / 35 | 5805 |
| 8 | 1 | 73.5 | 98.1 | 30 / 35 | 6628 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| stelo.Liblix 0.3.1 | 131 | 85% |
| tzu.TheArtOfWar 1.2 | 79 | 92% |
| jwirde.Gort 2.0 | 15 | 87% |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 14 | 93% |
| disan.Chair 2.2.0 | 6 | 67% |
| stf.PanzerGeneral 0.1 | 5 | 100% |
| wompi.Quokka 1.6 | 3 | 67% |
| amk.jointstrike.JointStrike 0.2 | 2 | 100% |
| sample.Crazy 1.0 | 1 | 100% |

Hadur died in 59 of 280 rounds, at a mean tick of 1060. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| stelo.Liblix 0.3.1 | 27 | 46% | 137 |
| tzu.TheArtOfWar 1.2 | 10 | 17% | 70 |
| jwirde.Gort 2.0 | 5 | 8% | 28 |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 4 | 7% | 14 |
| disan.Chair 2.2.0 | 4 | 7% | 9 |
| stf.PanzerGeneral 0.1 | 2 | 3% | 11 |
| wompi.Quokka 1.6 | 2 | 3% | 8 |
| amk.jointstrike.JointStrike 0.2 | 1 | 2% | 3 |
4 death(s) with no robot to name.

Posture (Hadur's M records, 264 rounds): 198781 melee ticks, 79343 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 48 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 48 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 1.

Targeting waves (264 rounds): 66811 sent, 60511 reached their opponent, 11788 virtual hits (19.5% of those reached).

## Melee bench: F45

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 258 over 8 battles (32.3 per battle, most in one battle 41). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.3 | 89.4 | 159 / 280 | 1.95 | 20.3% | 46003 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 20.3% | 159 |
| jje.BagPuss 1.2 | 2.3 | 12.5% | 14 |
| sul.Lunar 1.1 | 3.9 | 11.3% | 15 |
| eem.IWillFireNoBullet v2.8 | 4.0 | 10.8% | 72 |
| myl.nano.Graviton 1.10 | 4.4 | 10.6% | 6 |
| hvilela.HVilela 0.9 | 6.3 | 8.7% | 3 |
| fm.claire 1.7 | 7.0 | 8.5% | 1 |
| pez.mini.ChironexFleckeri 0.5 | 7.3 | 8.0% | 7 |
| wit.Deep7 2.0 | 9.0 | 5.2% | 3 |
| abud.ThirdRobo 1.0 | 10.0 | 4.2% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.0 | 85.1 | 18 / 35 | 5538 |
| 2 | 1 | 70.1 | 88.6 | 21 / 35 | 5779 |
| 3 | 1 | 70.8 | 89.2 | 19 / 35 | 6206 |
| 4 | 1 | 71.4 | 92.7 | 24 / 35 | 5845 |
| 5 | 1 | 70.9 | 91.7 | 21 / 35 | 5935 |
| 6 | 1 | 70.5 | 90.8 | 21 / 35 | 5657 |
| 7 | 1 | 70.0 | 89.2 | 18 / 35 | 5534 |
| 8 | 1 | 69.5 | 88.3 | 17 / 35 | 5509 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.IWillFireNoBullet v2.8 | 80 | 49% |
| sul.Lunar 1.1 | 44 | 86% |
| jje.BagPuss 1.2 | 42 | 90% |
| myl.nano.Graviton 1.10 | 28 | 96% |
| pez.mini.ChironexFleckeri 0.5 | 11 | 64% |
| wit.Deep7 2.0 | 7 | 100% |
| hvilela.HVilela 0.9 | 2 | 50% |
| fm.claire 1.7 | 2 | 50% |
| abud.ThirdRobo 1.0 | 1 | 100% |

Hadur died in 121 of 280 rounds, at a mean tick of 1548. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.IWillFireNoBullet v2.8 | 50 | 41% | 0 |
| sul.Lunar 1.1 | 20 | 17% | 83 |
| jje.BagPuss 1.2 | 19 | 16% | 84 |
| myl.nano.Graviton 1.10 | 15 | 12% | 48 |
| pez.mini.ChironexFleckeri 0.5 | 7 | 6% | 22 |
| fm.claire 1.7 | 5 | 4% | 15 |
| hvilela.HVilela 0.9 | 4 | 3% | 14 |
| abud.ThirdRobo 1.0 | 1 | 1% | 5 |
| wit.Deep7 2.0 | 0 | 0% | 5 |

Posture (Hadur's M records, 265 rounds): 258556 melee ticks, 113433 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 46 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 46 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 78255 sent, 72015 reached their opponent, 10026 virtual hits (13.9% of those reached).

## Melee bench: F46

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 199 over 8 battles (24.9 per battle, most in one battle 58). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.9 | 84.2 | 106 / 280 | 2.43 | 17.1% | 35663 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.5 | 17.1% | 106 |
| kc.mini.Mirage 0.2 | 2.1 | 16.6% | 76 |
| rsalesc.melee.Medina 0.4.5 | 2.4 | 16.1% | 84 |
| mz.MicroSheep 1.0 | 4.5 | 10.6% | 3 |
| cx.Princess 1.0 | 5.1 | 9.3% | 6 |
| sadoner.killer 0.2 | 5.8 | 9.0% | 2 |
| arthord.NanoSatanMelee Beta | 6.8 | 7.8% | 3 |
| kurios.DOSexe .9a | 8.4 | 5.3% | 0 |
| jeremyreeder.collective.Prophet 5 | 8.5 | 5.4% | 0 |
| mbro.Detektor3 0.1.1 | 10.0 | 2.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 66.8 | 85.7 | 17 / 35 | 4075 |
| 2 | 1 | 68.6 | 88.9 | 16 / 35 | 4892 |
| 3 | 2 | 65.9 | 81.6 | 14 / 35 | 4072 |
| 4 | 1 | 67.8 | 87.0 | 13 / 35 | 4837 |
| 5 | 2 | 66.0 | 80.3 | 10 / 35 | 4531 |
| 6 | 1 | 66.5 | 82.9 | 13 / 35 | 4419 |
| 7 | 3 | 65.7 | 81.9 | 8 / 35 | 4299 |
| 8 | 1 | 67.9 | 85.1 | 15 / 35 | 4538 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kc.mini.Mirage 0.2 | 80 | 69% |
| rsalesc.melee.Medina 0.4.5 | 60 | 50% |
| mz.MicroSheep 1.0 | 10 | 100% |
| cx.Princess 1.0 | 9 | 78% |
| arthord.NanoSatanMelee Beta | 3 | 33% |
| sadoner.killer 0.2 | 3 | 100% |

Hadur died in 174 of 280 rounds, at a mean tick of 890. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kc.mini.Mirage 0.2 | 67 | 39% | 116 |
| rsalesc.melee.Medina 0.4.5 | 62 | 36% | 97 |
| sadoner.killer 0.2 | 17 | 10% | 20 |
| arthord.NanoSatanMelee Beta | 13 | 7% | 15 |
| mz.MicroSheep 1.0 | 8 | 5% | 16 |
| cx.Princess 1.0 | 5 | 3% | 10 |
| jeremyreeder.collective.Prophet 5 | 2 | 1% | 4 |
| kurios.DOSexe .9a | 0 | 0% | 1 |
| mbro.Detektor3 0.1.1 | 0 | 0% | 1 |

Posture (Hadur's M records, 264 rounds): 194369 melee ticks, 88683 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 43 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 43 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 56400 sent, 49699 reached their opponent, 7191 virtual hits (14.5% of those reached).

