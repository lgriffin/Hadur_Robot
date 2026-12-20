# Bench suite: melee-census-317.txt

## Melee bench: F01

hadur117.Hadur 3.26tj against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 277 over 8 battles (34.6 per battle, most in one battle 50). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.4 | 88.8 | 151 / 280 | 2.00 | 19.0% | 44541 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26tj | 1.4 | 19.0% | 151 |
| voidious.Diamond 1.8.28 | 1.6 | 18.4% | 101 |
| sgp.JollyNinja 3.53 | 3.4 | 11.6% | 21 |
| simonton.nano.WeekendObsession_Melee 1.0 | 4.0 | 11.0% | 2 |
| mz.MicroGodMelee 1 | 4.9 | 9.8% | 7 |
| lorneswork.Predator 1.0 | 5.8 | 9.4% | 1 |
| adt.Ar2 1.0 | 7.0 | 7.9% | 0 |
| kawigi.sbf.FloodSonnet 0.9 | 8.0 | 5.5% | 0 |
| skm.butterfly 1.0 | 9.0 | 4.4% | 0 |
| mym.EdgeStalker 1.0 | 10.0 | 3.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 69.6 | 89.5 | 18 / 35 | 5703 |
| 2 | 1 | 69.6 | 89.5 | 19 / 35 | 5623 |
| 3 | 1 | 68.8 | 85.7 | 18 / 35 | 5529 |
| 4 | 2 | 69.8 | 89.5 | 17 / 35 | 5653 |
| 5 | 1 | 70.3 | 90.2 | 18 / 35 | 6109 |
| 6 | 2 | 67.6 | 85.1 | 18 / 35 | 5084 |
| 7 | 1 | 69.3 | 88.3 | 18 / 35 | 5594 |
| 8 | 1 | 70.4 | 93.0 | 25 / 35 | 5246 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| voidious.Diamond 1.8.28 | 162 | 64% |
| sgp.JollyNinja 3.53 | 35 | 69% |
| mz.MicroGodMelee 1 | 8 | 75% |
| simonton.nano.WeekendObsession_Melee 1.0 | 8 | 100% |
| lorneswork.Predator 1.0 | 7 | 86% |
| adt.Ar2 1.0 | 2 | 100% |
| kawigi.sbf.FloodSonnet 0.9 | 1 | 100% |

Hadur died in 133 of 280 rounds, at a mean tick of 1299. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| voidious.Diamond 1.8.28 | 71 | 53% | 181 |
| sgp.JollyNinja 3.53 | 27 | 20% | 38 |
| mz.MicroGodMelee 1 | 11 | 8% | 19 |
| lorneswork.Predator 1.0 | 10 | 8% | 18 |
| simonton.nano.WeekendObsession_Melee 1.0 | 7 | 5% | 16 |
| adt.Ar2 1.0 | 2 | 2% | 4 |
| mym.EdgeStalker 1.0 | 1 | 1% | 1 |
| skm.butterfly 1.0 | 1 | 1% | 1 |
| kawigi.sbf.FloodSonnet 0.9 | 0 | 0% | 2 |
3 death(s) with no robot to name.

Posture (Hadur's M records, 265 rounds): 182100 melee ticks, 313769 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 79 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 79 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 57410 sent, 50784 reached their opponent, 9662 virtual hits (19.0% of those reached).

## Melee bench: F02

hadur117.Hadur 3.26tj against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 365 over 8 battles (45.6 per battle, most in one battle 52). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.7 | 88.4 | 159 / 280 | 2.04 | 19.7% | 43521 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26tj | 1.0 | 19.7% | 159 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 2.4 | 14.0% | 35 |
| pulsar.PulsarMax 0.8.9 | 2.8 | 13.7% | 53 |
| lrem.micro.SpikeSoldier 0.4 | 4.0 | 11.4% | 3 |
| com.cohesiva.robocode.ManOwaR 1.0 | 4.9 | 10.0% | 9 |
| sch.Simone 0.3d | 6.8 | 7.4% | 7 |
| Noran.BitchingElk 0.054 | 7.1 | 7.5% | 12 |
| fnc.bandit.Bandit 5.2.0 | 7.4 | 7.3% | 1 |
| stelo.PatternRobot 1.0 | 8.8 | 5.4% | 1 |
| fullsail.SweetTea 1.1 | 10.0 | 3.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.5 | 92.1 | 23 / 35 | 5844 |
| 2 | 1 | 69.8 | 87.9 | 19 / 35 | 5519 |
| 3 | 1 | 68.3 | 84.1 | 18 / 35 | 5233 |
| 4 | 1 | 70.5 | 90.5 | 21 / 35 | 5627 |
| 5 | 1 | 69.8 | 89.5 | 19 / 35 | 5366 |
| 6 | 1 | 67.5 | 81.6 | 16 / 35 | 5061 |
| 7 | 1 | 71.4 | 94.0 | 24 / 35 | 5586 |
| 8 | 1 | 69.2 | 87.6 | 19 / 35 | 5285 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| pulsar.PulsarMax 0.8.9 | 68 | 66% |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 59 | 68% |
| com.cohesiva.robocode.ManOwaR 1.0 | 27 | 93% |
| Noran.BitchingElk 0.054 | 22 | 73% |
| sch.Simone 0.3d | 13 | 92% |
| lrem.micro.SpikeSoldier 0.4 | 13 | 100% |
| stelo.PatternRobot 1.0 | 4 | 100% |
| fnc.bandit.Bandit 5.2.0 | 3 | 100% |
| fullsail.SweetTea 1.1 | 1 | 100% |

Hadur died in 121 of 280 rounds, at a mean tick of 909. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pulsar.PulsarMax 0.8.9 | 40 | 33% | 77 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 29 | 24% | 76 |
| lrem.micro.SpikeSoldier 0.4 | 17 | 14% | 28 |
| com.cohesiva.robocode.ManOwaR 1.0 | 10 | 8% | 36 |
| Noran.BitchingElk 0.054 | 10 | 8% | 25 |
| sch.Simone 0.3d | 6 | 5% | 16 |
| fnc.bandit.Bandit 5.2.0 | 6 | 5% | 13 |
| fullsail.SweetTea 1.1 | 2 | 2% | 3 |
| stelo.PatternRobot 1.0 | 1 | 1% | 6 |

Posture (Hadur's M records, 266 rounds): 217994 melee ticks, 69576 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 40 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 40 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 1.

Targeting waves (266 rounds): 75454 sent, 68974 reached their opponent, 11249 virtual hits (16.3% of those reached).

## Melee bench: F03

hadur117.Hadur 3.26tj against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 305 over 8 battles (38.1 per battle, most in one battle 50). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.9 | 93.5 | 235 / 280 | 1.59 | 21.5% | 54556 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26tj | 1.0 | 21.5% | 235 |
| radnor.DoctorBob 1.42 | 2.4 | 13.8% | 16 |
| kawigi.nano.Lib 1.0 | 3.3 | 12.8% | 14 |
| vuen.Cake 2.51 | 3.4 | 12.5% | 10 |
| urdos.URDOS 1.3 | 5.1 | 9.0% | 4 |
| adt.Ar1 2.1 | 5.9 | 7.6% | 1 |
| oa.weak.FlyMk1 0.1 | 7.1 | 6.8% | 0 |
| ghent.ArthurPanzergon 1.0.0 | 8.4 | 6.0% | 0 |
| de.simpleworks.robocode.bots.swiBot 1.0 | 8.5 | 5.4% | 0 |
| bwbaugh.nano.Tirunculus 0.0.0a | 10.0 | 4.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.0 | 90.8 | 26 / 35 | 6732 |
| 2 | 1 | 73.2 | 97.1 | 32 / 35 | 7243 |
| 3 | 1 | 71.5 | 93.7 | 30 / 35 | 6539 |
| 4 | 1 | 71.9 | 94.3 | 29 / 35 | 6681 |
| 5 | 1 | 71.8 | 94.0 | 29 / 35 | 6649 |
| 6 | 1 | 71.9 | 93.0 | 29 / 35 | 6727 |
| 7 | 1 | 72.8 | 94.3 | 33 / 35 | 7171 |
| 8 | 1 | 71.5 | 90.8 | 27 / 35 | 6814 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| vuen.Cake 2.51 | 104 | 94% |
| radnor.DoctorBob 1.42 | 79 | 99% |
| kawigi.nano.Lib 1.0 | 51 | 94% |
| oa.weak.FlyMk1 0.1 | 4 | 100% |
| urdos.URDOS 1.3 | 3 | 100% |
| adt.Ar1 2.1 | 3 | 100% |
| ghent.ArthurPanzergon 1.0.0 | 1 | 100% |

Hadur died in 45 of 280 rounds, at a mean tick of 634. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| radnor.DoctorBob 1.42 | 13 | 29% | 76 |
| kawigi.nano.Lib 1.0 | 8 | 18% | 50 |
| vuen.Cake 2.51 | 7 | 16% | 107 |
| bwbaugh.nano.Tirunculus 0.0.0a | 6 | 13% | 8 |
| urdos.URDOS 1.3 | 5 | 11% | 12 |
| oa.weak.FlyMk1 0.1 | 3 | 7% | 11 |
| ghent.ArthurPanzergon 1.0.0 | 3 | 7% | 5 |
| adt.Ar1 2.1 | 0 | 0% | 3 |
| de.simpleworks.robocode.bots.swiBot 1.0 | 0 | 0% | 2 |

Posture (Hadur's M records, 265 rounds): 167848 melee ticks, 53144 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 35 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 31 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 3.

Targeting waves (265 rounds): 49743 sent, 43319 reached their opponent, 10425 virtual hits (24.1% of those reached).

## Melee bench: F04

hadur117.Hadur 3.26tj against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 204 over 8 battles (25.5 per battle, most in one battle 29). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.7 | 87.7 | 74 / 280 | 2.10 | 18.7% | 49350 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 21.8% | 192 |
| hadur117.Hadur 3.26tj | 2.0 | 18.7% | 74 |
| apc.LeeroyJenkins2 1.0 | 3.0 | 13.5% | 8 |
| TNT.TNT 0.99.1 | 4.3 | 10.4% | 7 |
| josago.Jorgito 0.16 | 4.8 | 9.5% | 2 |
| css.Delitioner 0.11 | 6.4 | 7.1% | 0 |
| tj.zombie1n 1.0.1 | 6.8 | 6.8% | 0 |
| rampancy.Durandal 2.1d | 7.9 | 5.2% | 0 |
| spin.Bugstard 0.012b | 9.4 | 3.5% | 0 |
| sp.Nanos.Ember 1.1 | 9.6 | 3.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 69.5 | 87.6 | 6 / 35 | 6016 |
| 2 | 2 | 70.9 | 90.8 | 13 / 35 | 6220 |
| 3 | 2 | 70.1 | 88.3 | 10 / 35 | 6410 |
| 4 | 2 | 69.1 | 87.6 | 9 / 35 | 5729 |
| 5 | 2 | 68.9 | 86.3 | 7 / 35 | 6012 |
| 6 | 2 | 70.0 | 88.3 | 10 / 35 | 6424 |
| 7 | 2 | 69.7 | 85.7 | 9 / 35 | 6541 |
| 8 | 2 | 69.6 | 87.3 | 10 / 35 | 5998 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 176 | 23% |
| apc.LeeroyJenkins2 1.0 | 22 | 77% |
| TNT.TNT 0.99.1 | 16 | 63% |
| josago.Jorgito 0.16 | 5 | 80% |
| tj.zombie1n 1.0.1 | 1 | 100% |
| css.Delitioner 0.11 | 1 | 100% |

Hadur died in 209 of 280 rounds, at a mean tick of 2280. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 152 | 73% | 195 |
| apc.LeeroyJenkins2 1.0 | 24 | 11% | 41 |
| TNT.TNT 0.99.1 | 17 | 8% | 27 |
| josago.Jorgito 0.16 | 9 | 4% | 13 |
| tj.zombie1n 1.0.1 | 2 | 1% | 2 |
| css.Delitioner 0.11 | 1 | 0% | 1 |
| rampancy.Durandal 2.1d | 1 | 0% | 1 |
3 death(s) with no robot to name.

Posture (Hadur's M records, 264 rounds): 242273 melee ticks, 387227 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 73 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 73 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 72987 sent, 66607 reached their opponent, 9386 virtual hits (14.1% of those reached).

## Melee bench: F05

hadur117.Hadur 3.26tj against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 242 over 8 battles (30.3 per battle, most in one battle 35). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 65.3 | 80.0 | 67 / 280 | 2.80 | 15.9% | 33695 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| cb.fire.Firestarter 2.0f | 1.3 | 17.6% | 125 |
| justin.DemonicRage 3.4 | 2.1 | 16.6% | 59 |
| hadur117.Hadur 3.26tj | 2.6 | 15.9% | 67 |
| wompi.Numbat 2.1 | 4.0 | 12.7% | 22 |
| ms.Ares 0.19 | 5.4 | 9.3% | 2 |
| axeBots.HataMoto 3.09 | 5.6 | 8.9% | 6 |
| davidalves.net.DuelistMicroMelee 1.4 | 7.5 | 5.5% | 0 |
| supersample.SuperBoxBot 1.0 | 7.6 | 5.5% | 0 |
| Queens_teamrobot.UltraRazor 1.0 | 9.4 | 4.1% | 0 |
| GarmBox.Oranges 1.0 | 9.5 | 3.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 3 | 66.0 | 79.0 | 12 / 35 | 4529 |
| 2 | 3 | 64.6 | 79.0 | 6 / 35 | 4108 |
| 3 | 3 | 64.4 | 77.5 | 4 / 35 | 3957 |
| 4 | 3 | 65.4 | 79.7 | 8 / 35 | 4468 |
| 5 | 3 | 64.7 | 77.8 | 8 / 35 | 3979 |
| 6 | 2 | 64.6 | 81.3 | 9 / 35 | 3787 |
| 7 | 1 | 68.1 | 86.7 | 12 / 35 | 4891 |
| 8 | 3 | 64.8 | 79.4 | 8 / 35 | 3976 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| cb.fire.Firestarter 2.0f | 55 | 38% |
| justin.DemonicRage 3.4 | 54 | 59% |
| wompi.Numbat 2.1 | 19 | 58% |
| axeBots.HataMoto 3.09 | 3 | 67% |
| ms.Ares 0.19 | 1 | 100% |

Hadur died in 214 of 280 rounds, at a mean tick of 992. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| cb.fire.Firestarter 2.0f | 74 | 35% | 99 |
| justin.DemonicRage 3.4 | 65 | 30% | 86 |
| wompi.Numbat 2.1 | 39 | 18% | 51 |
| axeBots.HataMoto 3.09 | 20 | 9% | 23 |
| ms.Ares 0.19 | 10 | 5% | 16 |
| supersample.SuperBoxBot 1.0 | 4 | 2% | 4 |
| Queens_teamrobot.UltraRazor 1.0 | 1 | 0% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 269 rounds): 205754 melee ticks, 103792 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 87 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (269 rounds): longest scan gap while four or more were alive 87 ticks (269 rounds over 8); rounds whose longest gap at any count was over 8: 269; robots dropped as dead without a death event: 1.

Targeting waves (269 rounds): 61451 sent, 54738 reached their opponent, 8425 virtual hits (15.4% of those reached).

## Melee bench: F06

hadur117.Hadur 3.26tj against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 327 over 8 battles (40.9 per battle, most in one battle 52). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.1 | 93.3 | 214 / 280 | 1.61 | 21.4% | 49280 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26tj | 1.0 | 21.4% | 214 |
| jekl.StoneGhost 0.7 | 2.3 | 14.2% | 19 |
| origin.SleepSiphon 1.7b | 3.0 | 12.8% | 31 |
| pe.minimelee.SandboxMiniMelee 1.1 | 4.1 | 11.5% | 10 |
| mld.Wisdom 1.0 | 4.8 | 10.5% | 3 |
| gg.Wolverine 2.0 | 5.9 | 8.6% | 4 |
| ers.nano.hawk.HawkLA 3.0m | 7.4 | 6.8% | 2 |
| DBall.NUKE 0.1 | 8.0 | 6.1% | 0 |
| spinnercat.Omen 1.0 | 8.6 | 5.4% | 0 |
| sample.Fire 1.0 | 10.0 | 2.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.4 | 93.0 | 24 / 35 | 5996 |
| 2 | 1 | 72.6 | 93.7 | 28 / 35 | 6442 |
| 3 | 1 | 71.6 | 90.5 | 23 / 35 | 6096 |
| 4 | 1 | 70.5 | 89.8 | 25 / 35 | 5523 |
| 5 | 1 | 73.4 | 97.5 | 31 / 35 | 6369 |
| 6 | 1 | 73.2 | 96.2 | 30 / 35 | 6708 |
| 7 | 1 | 71.0 | 89.2 | 24 / 35 | 6059 |
| 8 | 1 | 72.8 | 96.2 | 29 / 35 | 6087 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| jekl.StoneGhost 0.7 | 87 | 94% |
| origin.SleepSiphon 1.7b | 76 | 95% |
| pe.minimelee.SandboxMiniMelee 1.1 | 42 | 93% |
| gg.Wolverine 2.0 | 13 | 92% |
| mld.Wisdom 1.0 | 5 | 80% |
| ers.nano.hawk.HawkLA 3.0m | 4 | 100% |
| sample.Fire 1.0 | 1 | 100% |

Hadur died in 69 of 280 rounds, at a mean tick of 898. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| origin.SleepSiphon 1.7b | 22 | 32% | 92 |
| jekl.StoneGhost 0.7 | 19 | 28% | 84 |
| pe.minimelee.SandboxMiniMelee 1.1 | 10 | 14% | 50 |
| mld.Wisdom 1.0 | 7 | 10% | 20 |
| gg.Wolverine 2.0 | 7 | 10% | 17 |
| ers.nano.hawk.HawkLA 3.0m | 1 | 1% | 10 |
| DBall.NUKE 0.1 | 0 | 0% | 3 |
| spinnercat.Omen 1.0 | 0 | 0% | 2 |
3 death(s) with no robot to name.

Posture (Hadur's M records, 265 rounds): 194987 melee ticks, 67709 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 42 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 42 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 4.

Targeting waves (265 rounds): 58324 sent, 52049 reached their opponent, 11013 virtual hits (21.2% of those reached).

## Melee bench: F07

hadur117.Hadur 3.26tj against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 187 over 8 battles (23.4 per battle, most in one battle 29). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.6 | 95.0 | 191 / 280 | 1.45 | 21.8% | 54795 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26tj | 1.0 | 21.8% | 191 |
| rtk.Tachikoma 1.0 | 2.5 | 16.7% | 41 |
| rsalesc.melee.Monk 0.3.6c | 2.5 | 16.4% | 33 |
| oog.melee.CapuletDroid 1.1 | 4.3 | 11.1% | 5 |
| franzor.Lizt 1.3.1 | 4.8 | 10.5% | 11 |
| lrem.micro.MoggFanatic 0.2 | 6.1 | 7.7% | 0 |
| exauge.GateKeeper 1.1.121g | 6.9 | 7.2% | 0 |
| skm.PateranBotlock2 1.0 | 8.0 | 4.4% | 0 |
| sample.Target 1.0 | 9.3 | 2.3% | 0 |
| drd.Dreadknoght 0.9 | 9.8 | 1.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.6 | 95.6 | 24 / 35 | 6761 |
| 2 | 1 | 72.1 | 91.7 | 20 / 35 | 6214 |
| 3 | 1 | 73.9 | 95.9 | 25 / 35 | 6845 |
| 4 | 1 | 74.1 | 94.9 | 25 / 35 | 7199 |
| 5 | 1 | 72.7 | 94.0 | 20 / 35 | 6589 |
| 6 | 1 | 73.6 | 96.2 | 24 / 35 | 6661 |
| 7 | 1 | 74.1 | 95.2 | 26 / 35 | 7148 |
| 8 | 1 | 74.3 | 96.5 | 27 / 35 | 7378 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rtk.Tachikoma 1.0 | 126 | 76% |
| rsalesc.melee.Monk 0.3.6c | 76 | 67% |
| franzor.Lizt 1.3.1 | 30 | 67% |
| oog.melee.CapuletDroid 1.1 | 25 | 92% |
| exauge.GateKeeper 1.1.121g | 1 | 100% |

Hadur died in 90 of 280 rounds, at a mean tick of 1499. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rtk.Tachikoma 1.0 | 39 | 43% | 136 |
| rsalesc.melee.Monk 0.3.6c | 35 | 39% | 99 |
| franzor.Lizt 1.3.1 | 10 | 11% | 0 |
| oog.melee.CapuletDroid 1.1 | 5 | 6% | 37 |
| exauge.GateKeeper 1.1.121g | 0 | 0% | 3 |
| lrem.micro.MoggFanatic 0.2 | 0 | 0% | 2 |
| skm.PateranBotlock2 1.0 | 0 | 0% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 264 rounds): 242033 melee ticks, 196265 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 25 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 25 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 70572 sent, 64279 reached their opponent, 12132 virtual hits (18.9% of those reached).

## Melee bench: F08

hadur117.Hadur 3.26tj against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 395 over 8 battles (49.4 per battle, most in one battle 59). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.6 | 93.0 | 205 / 280 | 1.63 | 20.5% | 42592 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26tj | 1.0 | 20.5% | 205 |
| tm.Yuugao 1.0 | 2.8 | 12.7% | 27 |
| shrub.Vapour v159 | 2.9 | 12.3% | 19 |
| Krabb.sliNk.Garm 0.9u | 3.4 | 11.5% | 17 |
| com.spp.robocode.MostlyHarmless 010 | 5.4 | 9.4% | 5 |
| m3thos.Eva00 1.1 | 5.9 | 8.7% | 1 |
| jwst.DAD.DarkAndDarker 1.1 | 6.9 | 8.4% | 6 |
| qualidafial.MajorDick 1.0.1 | 8.3 | 6.2% | 0 |
| zyx.nano.BacillusComma 1.0 | 9.1 | 5.1% | 0 |
| SHAM.WOW 1.4 | 9.5 | 5.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.9 | 91.4 | 23 / 35 | 5276 |
| 2 | 1 | 71.0 | 94.9 | 28 / 35 | 5178 |
| 3 | 1 | 72.0 | 95.9 | 30 / 35 | 5820 |
| 4 | 1 | 70.5 | 91.7 | 27 / 35 | 5375 |
| 5 | 1 | 70.2 | 90.8 | 23 / 35 | 5337 |
| 6 | 1 | 69.9 | 92.1 | 22 / 35 | 5102 |
| 7 | 1 | 70.6 | 92.4 | 26 / 35 | 5439 |
| 8 | 1 | 70.5 | 94.6 | 26 / 35 | 5065 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| tm.Yuugao 1.0 | 77 | 87% |
| shrub.Vapour v159 | 48 | 79% |
| Krabb.sliNk.Garm 0.9u | 44 | 82% |
| com.spp.robocode.MostlyHarmless 010 | 31 | 100% |
| m3thos.Eva00 1.1 | 14 | 100% |
| jwst.DAD.DarkAndDarker 1.1 | 12 | 92% |
| qualidafial.MajorDick 1.0.1 | 5 | 100% |
| zyx.nano.BacillusComma 1.0 | 2 | 100% |
| SHAM.WOW 1.4 | 1 | 100% |

Hadur died in 75 of 280 rounds, at a mean tick of 856. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| tm.Yuugao 1.0 | 22 | 29% | 95 |
| shrub.Vapour v159 | 18 | 24% | 66 |
| Krabb.sliNk.Garm 0.9u | 17 | 23% | 40 |
| com.spp.robocode.MostlyHarmless 010 | 7 | 9% | 33 |
| jwst.DAD.DarkAndDarker 1.1 | 7 | 9% | 21 |
| m3thos.Eva00 1.1 | 3 | 4% | 15 |
| zyx.nano.BacillusComma 1.0 | 1 | 1% | 4 |
| SHAM.WOW 1.4 | 0 | 0% | 4 |
| qualidafial.MajorDick 1.0.1 | 0 | 0% | 1 |

Posture (Hadur's M records, 267 rounds): 194258 melee ticks, 70976 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 58 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 58 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 2.

Targeting waves (267 rounds): 62002 sent, 55308 reached their opponent, 9489 virtual hits (17.2% of those reached).

## Melee bench: F09

hadur117.Hadur 3.26tj against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 272 over 8 battles (34.0 per battle, most in one battle 40). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 65.2 | 79.1 | 105 / 280 | 2.88 | 16.4% | 32003 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| positive.Portia 1.26e | 1.4 | 16.9% | 113 |
| hadur117.Hadur 3.26tj | 1.8 | 16.4% | 105 |
| kc.micro.Figment 1.0 | 2.9 | 13.5% | 26 |
| yagami.Tidus 0.11 | 4.5 | 10.7% | 4 |
| pedersen.Grishnakh 1.0 | 5.0 | 10.4% | 13 |
| mc2.enemy.Original 0.9 | 5.5 | 9.4% | 16 |
| dft.Calliope 5.6 | 7.0 | 7.9% | 3 |
| step.nanoPri 1.0 | 8.6 | 5.4% | 0 |
| robar.nano.Assertive_Melee 0.2 | 9.0 | 4.9% | 0 |
| rdm.Dueler 0.4x | 9.4 | 4.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 66.0 | 80.6 | 15 / 35 | 4036 |
| 2 | 1 | 65.8 | 81.3 | 13 / 35 | 4188 |
| 3 | 2 | 62.7 | 73.7 | 7 / 35 | 3841 |
| 4 | 2 | 66.6 | 84.1 | 14 / 35 | 3931 |
| 5 | 2 | 66.6 | 80.6 | 16 / 35 | 4350 |
| 6 | 2 | 64.3 | 76.5 | 11 / 35 | 3757 |
| 7 | 2 | 64.1 | 75.9 | 12 / 35 | 3904 |
| 8 | 1 | 65.8 | 80.3 | 17 / 35 | 3996 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| positive.Portia 1.26e | 76 | 50% |
| kc.micro.Figment 1.0 | 42 | 86% |
| pedersen.Grishnakh 1.0 | 14 | 64% |
| yagami.Tidus 0.11 | 12 | 100% |
| mc2.enemy.Original 0.9 | 9 | 67% |
| dft.Calliope 5.6 | 3 | 100% |
| step.nanoPri 1.0 | 1 | 100% |

Hadur died in 175 of 280 rounds, at a mean tick of 825. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| positive.Portia 1.26e | 62 | 35% | 103 |
| kc.micro.Figment 1.0 | 35 | 20% | 68 |
| mc2.enemy.Original 0.9 | 23 | 13% | 34 |
| yagami.Tidus 0.11 | 18 | 10% | 28 |
| pedersen.Grishnakh 1.0 | 17 | 10% | 22 |
| dft.Calliope 5.6 | 10 | 6% | 14 |
| rdm.Dueler 0.4x | 4 | 2% | 4 |
| step.nanoPri 1.0 | 3 | 2% | 4 |
| robar.nano.Assertive_Melee 0.2 | 3 | 2% | 3 |

Posture (Hadur's M records, 265 rounds): 193254 melee ticks, 64679 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 73 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 73 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 1.

Targeting waves (265 rounds): 61410 sent, 55282 reached their opponent, 7772 virtual hits (14.1% of those reached).

## Melee bench: F10

hadur117.Hadur 3.26tj against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 360 over 8 battles (45.0 per battle, most in one battle 54). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.9 | 95.4 | 234 / 280 | 1.41 | 21.1% | 47520 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26tj | 1.0 | 21.1% | 234 |
| DTF.Kludgy 1.2b | 2.0 | 14.2% | 21 |
| ne.Chimera 1.2 | 3.1 | 12.8% | 8 |
| ejb.Polaris 1.0.1 | 3.9 | 12.3% | 8 |
| tvv.micro.Antares 1.1.1 | 5.5 | 10.1% | 4 |
| vStar.RAFzilla 2.15 | 5.5 | 10.2% | 4 |
| kurios.DOSexe .9b | 7.5 | 5.7% | 1 |
| Grystrion.RandomTrackerNOREV 1.0 | 8.3 | 5.0% | 0 |
| sam.Samspin 1.0 | 8.4 | 5.0% | 0 |
| donjezza.Muncho 1.0 | 9.9 | 3.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.9 | 95.9 | 30 / 35 | 5916 |
| 2 | 1 | 72.6 | 97.8 | 30 / 35 | 6313 |
| 3 | 1 | 70.2 | 90.2 | 27 / 35 | 5551 |
| 4 | 1 | 71.4 | 94.9 | 26 / 35 | 5743 |
| 5 | 1 | 73.1 | 98.7 | 33 / 35 | 6422 |
| 6 | 1 | 72.5 | 96.8 | 29 / 35 | 6217 |
| 7 | 1 | 71.5 | 94.6 | 29 / 35 | 5573 |
| 8 | 1 | 71.5 | 94.6 | 30 / 35 | 5785 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| DTF.Kludgy 1.2b | 81 | 91% |
| ejb.Polaris 1.0.1 | 65 | 95% |
| ne.Chimera 1.2 | 50 | 88% |
| vStar.RAFzilla 2.15 | 36 | 94% |
| tvv.micro.Antares 1.1.1 | 11 | 82% |
| kurios.DOSexe .9b | 6 | 100% |
| donjezza.Muncho 1.0 | 2 | 100% |
| Grystrion.RandomTrackerNOREV 1.0 | 2 | 100% |
| sam.Samspin 1.0 | 1 | 100% |

Hadur died in 46 of 280 rounds, at a mean tick of 800. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| DTF.Kludgy 1.2b | 15 | 33% | 82 |
| ne.Chimera 1.2 | 9 | 20% | 48 |
| tvv.micro.Antares 1.1.1 | 9 | 20% | 21 |
| ejb.Polaris 1.0.1 | 6 | 13% | 64 |
| vStar.RAFzilla 2.15 | 3 | 7% | 31 |
| sam.Samspin 1.0 | 2 | 4% | 7 |
| kurios.DOSexe .9b | 1 | 2% | 16 |
| Grystrion.RandomTrackerNOREV 1.0 | 1 | 2% | 4 |
| donjezza.Muncho 1.0 | 0 | 0% | 2 |

Posture (Hadur's M records, 264 rounds): 183389 melee ticks, 76442 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 47 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 47 ticks (263 rounds over 8); rounds whose longest gap at any count was over 8: 263; robots dropped as dead without a death event: 1.

Targeting waves (264 rounds): 59079 sent, 52590 reached their opponent, 9180 virtual hits (17.5% of those reached).

## Melee bench: F11

hadur117.Hadur 3.26tj against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 317 over 8 battles (39.6 per battle, most in one battle 50). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.5 | 84.4 | 124 / 280 | 2.40 | 17.4% | 33439 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26tj | 1.3 | 17.4% | 124 |
| rz.Aleph 0.34 | 1.8 | 16.0% | 73 |
| cx.mini.Nimrod 0.55 | 3.0 | 12.7% | 32 |
| djc.DynaBot 0.1.1 | 4.4 | 10.4% | 17 |
| rdt199.Warlord 0.73 | 5.6 | 8.9% | 14 |
| br2.MobyDickBot 1.6 | 5.9 | 8.7% | 13 |
| uji.YellohFellah 1.0 | 6.6 | 7.9% | 6 |
| KiraNL.Chupacabra 0.4 | 7.5 | 7.7% | 2 |
| jeremyreeder.Vincent 2011.12.09 | 9.3 | 5.3% | 0 |
| stelo.MirrorNano 1.3 | 9.8 | 5.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 65.4 | 82.5 | 15 / 35 | 3832 |
| 2 | 1 | 65.7 | 82.2 | 14 / 35 | 4093 |
| 3 | 1 | 67.0 | 86.7 | 18 / 35 | 3960 |
| 4 | 1 | 65.3 | 80.6 | 10 / 35 | 4423 |
| 5 | 1 | 67.9 | 87.6 | 22 / 35 | 4467 |
| 6 | 2 | 66.5 | 84.4 | 13 / 35 | 4313 |
| 7 | 2 | 67.0 | 86.0 | 14 / 35 | 4175 |
| 8 | 1 | 66.9 | 85.4 | 18 / 35 | 4176 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rz.Aleph 0.34 | 79 | 65% |
| cx.mini.Nimrod 0.55 | 28 | 75% |
| djc.DynaBot 0.1.1 | 24 | 79% |
| rdt199.Warlord 0.73 | 14 | 71% |
| br2.MobyDickBot 1.6 | 12 | 83% |
| uji.YellohFellah 1.0 | 10 | 90% |
| KiraNL.Chupacabra 0.4 | 3 | 100% |
| stelo.MirrorNano 1.3 | 1 | 100% |

Hadur died in 157 of 280 rounds, at a mean tick of 867. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rz.Aleph 0.34 | 55 | 35% | 111 |
| cx.mini.Nimrod 0.55 | 32 | 20% | 46 |
| djc.DynaBot 0.1.1 | 24 | 15% | 41 |
| rdt199.Warlord 0.73 | 18 | 11% | 27 |
| KiraNL.Chupacabra 0.4 | 11 | 7% | 17 |
| uji.YellohFellah 1.0 | 9 | 6% | 16 |
| br2.MobyDickBot 1.6 | 6 | 4% | 18 |
| jeremyreeder.Vincent 2011.12.09 | 2 | 1% | 3 |
| stelo.MirrorNano 1.3 | 0 | 0% | 1 |

Posture (Hadur's M records, 265 rounds): 206703 melee ticks, 54435 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 55 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 55 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 66007 sent, 59462 reached their opponent, 7873 virtual hits (13.2% of those reached).

## Melee bench: F12

hadur117.Hadur 3.26tj against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 284 over 8 battles (35.5 per battle, most in one battle 44). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.2 | 87.1 | 174 / 280 | 2.16 | 18.6% | 34238 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26tj | 1.0 | 18.6% | 174 |
| bts.wiki.RipCurl 0.9b | 2.5 | 13.7% | 35 |
| nat.PallasHawk 1.0 | 3.3 | 12.8% | 43 |
| darkcanuck.Leon 1.01 | 3.4 | 12.5% | 15 |
| brainfade.melee.Genghis 0.36 | 4.9 | 10.2% | 5 |
| jrm.Test0 1.0 | 6.3 | 8.5% | 3 |
| cs.sheldor.Talon 1.1 | 7.3 | 6.7% | 0 |
| jp.Perpy 16.0 | 8.0 | 6.3% | 0 |
| jaybot.bots.Oddball 4.0 | 9.1 | 5.4% | 4 |
| stuff.Vlad 0.1 | 9.4 | 5.4% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.5 | 89.2 | 20 / 35 | 4262 |
| 2 | 1 | 68.4 | 87.0 | 23 / 35 | 4277 |
| 3 | 1 | 69.1 | 89.2 | 24 / 35 | 4450 |
| 4 | 1 | 66.6 | 82.9 | 21 / 35 | 3923 |
| 5 | 1 | 68.4 | 87.3 | 23 / 35 | 4216 |
| 6 | 1 | 68.3 | 85.4 | 20 / 35 | 4560 |
| 7 | 1 | 69.1 | 89.8 | 23 / 35 | 4526 |
| 8 | 1 | 67.6 | 86.0 | 20 / 35 | 4024 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| darkcanuck.Leon 1.01 | 62 | 95% |
| bts.wiki.RipCurl 0.9b | 59 | 80% |
| nat.PallasHawk 1.0 | 49 | 71% |
| brainfade.melee.Genghis 0.36 | 20 | 95% |
| jrm.Test0 1.0 | 5 | 80% |
| jaybot.bots.Oddball 4.0 | 5 | 100% |
| jp.Perpy 16.0 | 2 | 100% |
| stuff.Vlad 0.1 | 2 | 50% |
| cs.sheldor.Talon 1.1 | 2 | 100% |

Hadur died in 108 of 280 rounds, at a mean tick of 675. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| bts.wiki.RipCurl 0.9b | 30 | 28% | 65 |
| nat.PallasHawk 1.0 | 30 | 28% | 63 |
| darkcanuck.Leon 1.01 | 17 | 16% | 78 |
| jrm.Test0 1.0 | 12 | 11% | 16 |
| brainfade.melee.Genghis 0.36 | 6 | 6% | 21 |
| jp.Perpy 16.0 | 5 | 5% | 8 |
| jaybot.bots.Oddball 4.0 | 3 | 3% | 13 |
| cs.sheldor.Talon 1.1 | 3 | 3% | 8 |
| stuff.Vlad 0.1 | 2 | 2% | 7 |

Posture (Hadur's M records, 268 rounds): 173284 melee ticks, 49689 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 54 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (268 rounds): longest scan gap while four or more were alive 54 ticks (268 rounds over 8); rounds whose longest gap at any count was over 8: 268; robots dropped as dead without a death event: 2.

Targeting waves (268 rounds): 57851 sent, 51039 reached their opponent, 8304 virtual hits (16.3% of those reached).

## Melee bench: F13

hadur117.Hadur 3.26tj against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 273 over 8 battles (34.1 per battle, most in one battle 41). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 65.9 | 81.3 | 100 / 280 | 2.68 | 16.4% | 35059 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| ags.Glacier 0.2.11 | 1.9 | 16.5% | 51 |
| mn.Combat 3.25.0 | 2.0 | 16.2% | 95 |
| hadur117.Hadur 3.26tj | 2.1 | 16.4% | 100 |
| shinh.Entangled 0.3 | 4.0 | 12.1% | 27 |
| gh.micro.Gruweltje 0.7 | 5.0 | 11.2% | 6 |
| apc.Colossus2 0.17 | 6.3 | 7.8% | 0 |
| stelo.Wang 1.0 | 6.9 | 6.8% | 1 |
| ayk.WallHugger 1.0 | 8.3 | 5.3% | 0 |
| maribo.FollowFire 1 | 8.6 | 5.0% | 0 |
| sample.Tracker 1.0 | 10.0 | 2.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 65.0 | 78.1 | 10 / 35 | 4451 |
| 2 | 2 | 66.1 | 81.9 | 13 / 35 | 4446 |
| 3 | 3 | 64.9 | 76.8 | 15 / 35 | 4251 |
| 4 | 3 | 65.3 | 78.1 | 12 / 35 | 4400 |
| 5 | 1 | 67.7 | 86.0 | 16 / 35 | 4635 |
| 6 | 1 | 66.2 | 84.1 | 13 / 35 | 4108 |
| 7 | 3 | 65.7 | 81.3 | 12 / 35 | 4314 |
| 8 | 2 | 66.0 | 84.1 | 9 / 35 | 4454 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| ags.Glacier 0.2.11 | 61 | 62% |
| mn.Combat 3.25.0 | 59 | 59% |
| shinh.Entangled 0.3 | 21 | 67% |
| gh.micro.Gruweltje 0.7 | 10 | 90% |
| stelo.Wang 1.0 | 4 | 75% |
| ayk.WallHugger 1.0 | 1 | 100% |

Hadur died in 180 of 280 rounds, at a mean tick of 802. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| ags.Glacier 0.2.11 | 61 | 34% | 94 |
| mn.Combat 3.25.0 | 51 | 28% | 89 |
| shinh.Entangled 0.3 | 32 | 18% | 47 |
| gh.micro.Gruweltje 0.7 | 19 | 11% | 29 |
| maribo.FollowFire 1 | 7 | 4% | 7 |
| stelo.Wang 1.0 | 6 | 3% | 8 |
| apc.Colossus2 0.17 | 3 | 2% | 3 |
| ayk.WallHugger 1.0 | 1 | 1% | 3 |

Posture (Hadur's M records, 267 rounds): 192792 melee ticks, 68128 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 98 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 98 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 1.

Targeting waves (267 rounds): 54825 sent, 47977 reached their opponent, 7240 virtual hits (15.1% of those reached).

## Melee bench: F14

hadur117.Hadur 3.26tj against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 283 over 8 battles (35.4 per battle, most in one battle 43). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.2 | 95.8 | 241 / 280 | 1.34 | 24.4% | 52326 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26tj | 1.0 | 24.4% | 241 |
| simonton.micro.Sprout 1.1.3 | 2.0 | 16.8% | 24 |
| Lo_Ian.Gandalf_V4 4.0 | 3.6 | 11.1% | 4 |
| sanyi.mikrobi.Roberto 1.0 | 4.3 | 10.7% | 2 |
| co.edu.usb.rc.LidisTron 1.0 | 4.8 | 10.2% | 2 |
| dmh.robocode.robot.RedDwarf 0.4 | 5.8 | 9.3% | 1 |
| sheldor.micro.PointInLineRRAL 1.0 | 6.6 | 8.6% | 5 |
| pa.Improved 1.0 | 8.0 | 7.0% | 1 |
| sample.TrackFire 1.0 | 9.0 | 1.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.8 | 97.9 | 32 / 35 | 6597 |
| 2 | 1 | 72.3 | 91.8 | 28 / 35 | 6572 |
| 3 | 1 | 73.2 | 97.5 | 29 / 35 | 6501 |
| 4 | 1 | 73.5 | 96.8 | 29 / 35 | 6557 |
| 5 | 1 | 73.0 | 96.4 | 30 / 35 | 6355 |
| 6 | 1 | 73.4 | 97.1 | 30 / 35 | 6521 |
| 7 | 1 | 73.9 | 97.1 | 33 / 35 | 6652 |
| 8 | 1 | 72.4 | 91.4 | 30 / 35 | 6571 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| simonton.micro.Sprout 1.1.3 | 162 | 93% |
| sanyi.mikrobi.Roberto 1.0 | 35 | 100% |
| sheldor.micro.PointInLineRRAL 1.0 | 21 | 95% |
| co.edu.usb.rc.LidisTron 1.0 | 14 | 100% |
| Lo_Ian.Gandalf_V4 4.0 | 13 | 85% |
| pa.Improved 1.0 | 8 | 100% |
| dmh.robocode.robot.RedDwarf 0.4 | 4 | 75% |

Hadur died in 39 of 280 rounds, at a mean tick of 716. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| simonton.micro.Sprout 1.1.3 | 22 | 56% | 144 |
| sanyi.mikrobi.Roberto 1.0 | 4 | 10% | 46 |
| sheldor.micro.PointInLineRRAL 1.0 | 4 | 10% | 30 |
| Lo_Ian.Gandalf_V4 4.0 | 3 | 8% | 22 |
| co.edu.usb.rc.LidisTron 1.0 | 2 | 5% | 18 |
| dmh.robocode.robot.RedDwarf 0.4 | 2 | 5% | 11 |
| pa.Improved 1.0 | 1 | 3% | 6 |
| sample.TrackFire 1.0 | 1 | 3% | 0 |

Posture (Hadur's M records, 264 rounds): 161195 melee ticks, 67555 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 25 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 25 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 1.

Targeting waves (264 rounds): 46621 sent, 41157 reached their opponent, 10257 virtual hits (24.9% of those reached).

## Melee bench: F15

hadur117.Hadur 3.26tj against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 439 over 8 battles (54.9 per battle, most in one battle 65). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.8 | 87.7 | 183 / 280 | 2.11 | 19.6% | 43218 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26tj | 1.0 | 19.6% | 183 |
| kawigi.micro.Shiz 1.1 | 2.4 | 13.9% | 25 |
| mld.DustBunny 3.8 | 3.1 | 12.9% | 7 |
| emp.Yngwie 1.11 | 3.5 | 12.5% | 41 |
| cb.nano.Insomnia 1.0 | 5.0 | 10.7% | 10 |
| kawigi.robot.Girl 1.2 | 6.0 | 8.6% | 12 |
| lambdaxy.TBot 0.1 | 7.1 | 6.7% | 0 |
| Grystrion.TrackerWO 1.0 | 7.9 | 6.2% | 1 |
| divineomega.TrialBot 0.003 | 9.4 | 4.5% | 0 |
| com.cgarias.rc.AdvancedTrackerII 1.0 | 9.6 | 4.3% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.0 | 87.3 | 22 / 35 | 5241 |
| 2 | 1 | 69.2 | 86.0 | 23 / 35 | 5282 |
| 3 | 1 | 69.4 | 84.8 | 23 / 35 | 5736 |
| 4 | 1 | 69.9 | 89.2 | 23 / 35 | 5304 |
| 5 | 1 | 68.9 | 86.0 | 21 / 35 | 5238 |
| 6 | 1 | 70.1 | 88.6 | 24 / 35 | 5307 |
| 7 | 1 | 70.9 | 90.8 | 24 / 35 | 5561 |
| 8 | 1 | 70.1 | 88.9 | 23 / 35 | 5549 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kawigi.micro.Shiz 1.1 | 62 | 92% |
| emp.Yngwie 1.11 | 58 | 79% |
| mld.DustBunny 3.8 | 36 | 100% |
| kawigi.robot.Girl 1.2 | 19 | 100% |
| cb.nano.Insomnia 1.0 | 16 | 94% |
| Grystrion.TrackerWO 1.0 | 5 | 80% |
| divineomega.TrialBot 0.003 | 5 | 100% |
| lambdaxy.TBot 0.1 | 1 | 100% |

Hadur died in 97 of 280 rounds, at a mean tick of 798. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| emp.Yngwie 1.11 | 34 | 35% | 112 |
| mld.DustBunny 3.8 | 17 | 18% | 49 |
| cb.nano.Insomnia 1.0 | 17 | 18% | 19 |
| kawigi.micro.Shiz 1.1 | 10 | 10% | 44 |
| kawigi.robot.Girl 1.2 | 7 | 7% | 19 |
| Grystrion.TrackerWO 1.0 | 6 | 6% | 11 |
| lambdaxy.TBot 0.1 | 3 | 3% | 8 |
| divineomega.TrialBot 0.003 | 2 | 2% | 14 |
| com.cgarias.rc.AdvancedTrackerII 1.0 | 1 | 1% | 3 |

Posture (Hadur's M records, 267 rounds): 208989 melee ticks, 69722 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 41 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 41 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 5.

Targeting waves (267 rounds): 66979 sent, 60680 reached their opponent, 9555 virtual hits (15.7% of those reached).

## Melee bench: F16

hadur117.Hadur 3.26tj against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 323 over 8 battles (40.4 per battle, most in one battle 46). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.2 | 91.1 | 197 / 280 | 1.80 | 20.7% | 46962 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26tj | 1.0 | 20.7% | 197 |
| gh.Griezel 0.5.2 | 2.0 | 15.7% | 47 |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 3.0 | 13.8% | 6 |
| techdude.forest.FlamingForest 1.1 | 4.1 | 10.4% | 26 |
| bvh.fnr.Fenrir 0.36l | 5.0 | 9.4% | 0 |
| tvv.nano.Polaris 1.2 | 5.9 | 8.4% | 3 |
| stelo.IntrinsicVolatility 1.4 | 7.0 | 7.1% | 0 |
| asd.Cthulhu 1.3 | 8.8 | 5.0% | 0 |
| repositorio.NanoStep 1.0 | 9.0 | 4.8% | 0 |
| divineomega.DivineBot 1.9.4.5 | 9.3 | 4.7% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.4 | 95.2 | 28 / 35 | 5981 |
| 2 | 1 | 69.6 | 86.7 | 22 / 35 | 5406 |
| 3 | 1 | 71.3 | 91.4 | 24 / 35 | 5806 |
| 4 | 1 | 73.4 | 97.5 | 31 / 35 | 6471 |
| 5 | 1 | 72.3 | 93.0 | 26 / 35 | 6122 |
| 6 | 1 | 69.2 | 87.6 | 21 / 35 | 5094 |
| 7 | 1 | 71.6 | 91.7 | 23 / 35 | 6164 |
| 8 | 1 | 70.0 | 85.7 | 22 / 35 | 5918 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| gh.Griezel 0.5.2 | 110 | 85% |
| techdude.forest.FlamingForest 1.1 | 47 | 87% |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 29 | 93% |
| bvh.fnr.Fenrir 0.36l | 12 | 100% |
| tvv.nano.Polaris 1.2 | 12 | 100% |
| stelo.IntrinsicVolatility 1.4 | 4 | 100% |
| divineomega.DivineBot 1.9.4.5 | 4 | 100% |
| repositorio.NanoStep 1.0 | 2 | 100% |
| asd.Cthulhu 1.3 | 1 | 100% |

Hadur died in 83 of 280 rounds, at a mean tick of 971. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| gh.Griezel 0.5.2 | 32 | 39% | 130 |
| bvh.fnr.Fenrir 0.36l | 15 | 18% | 25 |
| techdude.forest.FlamingForest 1.1 | 13 | 16% | 51 |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 12 | 14% | 31 |
| stelo.IntrinsicVolatility 1.4 | 4 | 5% | 11 |
| divineomega.DivineBot 1.9.4.5 | 3 | 4% | 13 |
| asd.Cthulhu 1.3 | 2 | 2% | 7 |
| tvv.nano.Polaris 1.2 | 1 | 1% | 7 |
| repositorio.NanoStep 1.0 | 1 | 1% | 3 |

Posture (Hadur's M records, 265 rounds): 228756 melee ticks, 105565 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 32 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 32 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 1.

Targeting waves (265 rounds): 72106 sent, 65767 reached their opponent, 10378 virtual hits (15.8% of those reached).

## Melee bench: F17

hadur117.Hadur 3.26tj against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 327 over 8 battles (40.9 per battle, most in one battle 49). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.9 | 89.3 | 180 / 280 | 1.96 | 20.5% | 49833 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26tj | 1.0 | 20.5% | 180 |
| oog.melee.Mercutio 1.0 | 2.6 | 13.3% | 39 |
| et.Predator 1.8 | 2.8 | 13.0% | 20 |
| cx.BlestPain 1.41 | 3.6 | 11.6% | 32 |
| ahf.NanoAndrew .4 | 5.1 | 10.1% | 3 |
| nic.Nicator 2.4 | 6.3 | 9.2% | 3 |
| maribo.melee.BMV 0.1 | 6.6 | 8.7% | 0 |
| edu.otg.spr.TheTeacher 1.2 | 8.4 | 5.6% | 2 |
| tex.Longbot 0.4 | 8.6 | 5.4% | 0 |
| goblin.Bender 2.4 | 10.0 | 2.6% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.0 | 93.0 | 24 / 35 | 6482 |
| 2 | 1 | 70.1 | 84.8 | 22 / 35 | 5911 |
| 3 | 1 | 70.7 | 88.9 | 22 / 35 | 6134 |
| 4 | 1 | 71.6 | 89.5 | 23 / 35 | 6736 |
| 5 | 1 | 71.1 | 90.2 | 22 / 35 | 6147 |
| 6 | 1 | 71.0 | 91.7 | 23 / 35 | 6019 |
| 7 | 1 | 72.1 | 93.3 | 26 / 35 | 6555 |
| 8 | 1 | 69.0 | 83.2 | 18 / 35 | 5849 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| oog.melee.Mercutio 1.0 | 82 | 82% |
| et.Predator 1.8 | 62 | 84% |
| cx.BlestPain 1.41 | 41 | 78% |
| ahf.NanoAndrew .4 | 16 | 100% |
| nic.Nicator 2.4 | 6 | 100% |
| maribo.melee.BMV 0.1 | 5 | 100% |
| edu.otg.spr.TheTeacher 1.2 | 3 | 67% |

Hadur died in 100 of 280 rounds, at a mean tick of 941. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| oog.melee.Mercutio 1.0 | 33 | 33% | 97 |
| cx.BlestPain 1.41 | 25 | 25% | 62 |
| et.Predator 1.8 | 22 | 22% | 66 |
| ahf.NanoAndrew .4 | 8 | 8% | 24 |
| nic.Nicator 2.4 | 6 | 6% | 15 |
| maribo.melee.BMV 0.1 | 3 | 3% | 10 |
| tex.Longbot 0.4 | 2 | 2% | 3 |
| edu.otg.spr.TheTeacher 1.2 | 1 | 1% | 3 |

Posture (Hadur's M records, 265 rounds): 208743 melee ticks, 131691 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 94 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 94 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 1.

Targeting waves (265 rounds): 68063 sent, 61632 reached their opponent, 12581 virtual hits (20.4% of those reached).

## Melee bench: F18

hadur117.Hadur 3.26tj against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 376 over 8 battles (47.0 per battle, most in one battle 55). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.8 | 93.1 | 217 / 280 | 1.55 | 22.8% | 40465 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26tj | 1.0 | 22.8% | 217 |
| agd.Mooserwirt2 2.7 | 2.1 | 13.7% | 21 |
| uji.DBH 1.1 | 3.0 | 12.6% | 21 |
| spinnercat.Robovirus 2.718 | 5.0 | 10.2% | 5 |
| sigterm.Sigterm 1.0 | 5.0 | 10.3% | 9 |
| ratosh.Nobo 0.21 | 5.5 | 9.8% | 2 |
| kawigi.mini.Fhqwhgads 1.1 | 6.5 | 8.8% | 3 |
| WarfaJibril.Jibril_Warfa_Andromeda 1.11 | 8.4 | 6.0% | 0 |
| stelo.WangRobot 1.0 | 8.5 | 5.9% | 2 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.2 | 93.2 | 25 / 35 | 4840 |
| 2 | 1 | 71.7 | 94.3 | 29 / 35 | 5257 |
| 3 | 1 | 69.7 | 89.3 | 24 / 35 | 4931 |
| 4 | 1 | 70.4 | 90.7 | 29 / 35 | 5008 |
| 5 | 1 | 71.1 | 94.3 | 28 / 35 | 5111 |
| 6 | 1 | 72.0 | 96.4 | 29 / 35 | 5301 |
| 7 | 1 | 70.3 | 92.9 | 25 / 35 | 4941 |
| 8 | 1 | 71.2 | 93.9 | 28 / 35 | 5076 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| agd.Mooserwirt2 2.7 | 69 | 94% |
| uji.DBH 1.1 | 66 | 85% |
| sigterm.Sigterm 1.0 | 39 | 92% |
| spinnercat.Robovirus 2.718 | 18 | 94% |
| kawigi.mini.Fhqwhgads 1.1 | 18 | 94% |
| ratosh.Nobo 0.21 | 16 | 94% |
| stelo.WangRobot 1.0 | 12 | 92% |

Hadur died in 63 of 280 rounds, at a mean tick of 795. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| agd.Mooserwirt2 2.7 | 16 | 25% | 73 |
| uji.DBH 1.1 | 16 | 25% | 50 |
| sigterm.Sigterm 1.0 | 12 | 19% | 37 |
| ratosh.Nobo 0.21 | 7 | 11% | 37 |
| spinnercat.Robovirus 2.718 | 7 | 11% | 23 |
| kawigi.mini.Fhqwhgads 1.1 | 3 | 5% | 31 |
| stelo.WangRobot 1.0 | 2 | 3% | 12 |
| WarfaJibril.Jibril_Warfa_Andromeda 1.11 | 0 | 0% | 12 |

Posture (Hadur's M records, 263 rounds): 169061 melee ticks, 71554 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 47 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (263 rounds): longest scan gap while four or more were alive 47 ticks (263 rounds over 8); rounds whose longest gap at any count was over 8: 263; robots dropped as dead without a death event: 0.

Targeting waves (263 rounds): 51418 sent, 45673 reached their opponent, 9853 virtual hits (21.6% of those reached).

## Melee bench: F19

hadur117.Hadur 3.26tj against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 312 over 8 battles (39.0 per battle, most in one battle 48). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.7 | 97.4 | 256 / 280 | 1.24 | 22.6% | 52036 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26tj | 1.0 | 22.6% | 256 |
| davidalves.net.DuelistMiniMelee 1.2 | 2.0 | 14.4% | 14 |
| mld.Infinity 2.2 | 3.0 | 12.2% | 7 |
| krillr.mini.JointStrike 2.0.0 | 4.0 | 11.7% | 2 |
| erdnis.Rover 0.3 | 5.0 | 10.4% | 0 |
| patson.PatsonTestBot 1.0 | 6.4 | 8.4% | 0 |
| mbh.Mbh 0.1 | 6.9 | 7.5% | 0 |
| pac.ABC 2.1 | 7.9 | 6.5% | 1 |
| pbg.R2D2 1.0 | 8.9 | 5.3% | 0 |
| pedersen.Moron 2.0 | 10.0 | 1.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.2 | 98.7 | 33 / 35 | 6735 |
| 2 | 1 | 73.7 | 98.1 | 31 / 35 | 6494 |
| 3 | 1 | 73.5 | 96.5 | 30 / 35 | 6592 |
| 4 | 1 | 73.2 | 94.9 | 31 / 35 | 6503 |
| 5 | 1 | 73.5 | 97.5 | 33 / 35 | 6532 |
| 6 | 1 | 74.7 | 100.0 | 35 / 35 | 6769 |
| 7 | 1 | 73.0 | 95.9 | 30 / 35 | 6071 |
| 8 | 1 | 73.7 | 97.5 | 33 / 35 | 6340 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| davidalves.net.DuelistMiniMelee 1.2 | 146 | 95% |
| krillr.mini.JointStrike 2.0.0 | 39 | 97% |
| mld.Infinity 2.2 | 32 | 97% |
| erdnis.Rover 0.3 | 20 | 100% |
| pac.ABC 2.1 | 13 | 92% |
| patson.PatsonTestBot 1.0 | 11 | 100% |
| pbg.R2D2 1.0 | 3 | 100% |
| mbh.Mbh 0.1 | 2 | 100% |

Hadur died in 24 of 280 rounds, at a mean tick of 779. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| davidalves.net.DuelistMiniMelee 1.2 | 12 | 50% | 74 |
| krillr.mini.JointStrike 2.0.0 | 6 | 25% | 48 |
| mld.Infinity 2.2 | 3 | 13% | 47 |
| erdnis.Rover 0.3 | 1 | 4% | 47 |
| pac.ABC 2.1 | 1 | 4% | 14 |
| mbh.Mbh 0.1 | 1 | 4% | 12 |
| patson.PatsonTestBot 1.0 | 0 | 0% | 26 |
| pbg.R2D2 1.0 | 0 | 0% | 7 |

Posture (Hadur's M records, 264 rounds): 162074 melee ticks, 55548 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 32 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 32 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 53922 sent, 47534 reached their opponent, 10266 virtual hits (21.6% of those reached).

## Melee bench: F20

hadur117.Hadur 3.26tj against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 224 over 8 battles (28.0 per battle, most in one battle 31). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.9 | 95.1 | 218 / 280 | 1.44 | 22.2% | 53236 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26tj | 1.0 | 22.2% | 218 |
| trm.Wrekt 1.1.6.f | 2.0 | 15.2% | 40 |
| fwb.Nine 1.0.1 | 3.4 | 11.4% | 10 |
| nz.jdc.nano.GridFu 1.0 | 4.3 | 10.5% | 2 |
| catcat20.Rabbit 0.001 | 4.4 | 10.3% | 9 |
| m3thos.mini.Eva01 0.5.5 | 6.0 | 8.7% | 0 |
| bayen.nut.Squirrel 1.615 | 7.5 | 6.5% | 0 |
| ntc.ControlledChaos 1.1.4 | 8.0 | 5.8% | 0 |
| djdjdj.NanoSkunk10 1.0 | 8.5 | 5.5% | 1 |
| sample.MyFirstJuniorRobot 1.0 | 10.0 | 3.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.1 | 93.0 | 21 / 35 | 6482 |
| 2 | 1 | 72.2 | 92.7 | 27 / 35 | 6443 |
| 3 | 1 | 73.0 | 96.2 | 29 / 35 | 6597 |
| 4 | 1 | 72.6 | 94.0 | 27 / 35 | 6559 |
| 5 | 1 | 73.4 | 96.2 | 29 / 35 | 6858 |
| 6 | 1 | 72.9 | 95.2 | 26 / 35 | 6594 |
| 7 | 1 | 73.8 | 97.8 | 31 / 35 | 7054 |
| 8 | 1 | 73.1 | 95.9 | 28 / 35 | 6649 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| trm.Wrekt 1.1.6.f | 117 | 79% |
| fwb.Nine 1.0.1 | 67 | 99% |
| catcat20.Rabbit 0.001 | 43 | 88% |
| nz.jdc.nano.GridFu 1.0 | 9 | 100% |
| m3thos.mini.Eva01 0.5.5 | 7 | 100% |
| bayen.nut.Squirrel 1.615 | 3 | 100% |
| ntc.ControlledChaos 1.1.4 | 1 | 100% |
| djdjdj.NanoSkunk10 1.0 | 1 | 100% |

Hadur died in 62 of 280 rounds, at a mean tick of 1052. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| trm.Wrekt 1.1.6.f | 37 | 60% | 128 |
| catcat20.Rabbit 0.001 | 8 | 13% | 53 |
| fwb.Nine 1.0.1 | 8 | 13% | 31 |
| nz.jdc.nano.GridFu 1.0 | 6 | 10% | 23 |
| m3thos.mini.Eva01 0.5.5 | 2 | 3% | 19 |
| bayen.nut.Squirrel 1.615 | 1 | 2% | 13 |
| djdjdj.NanoSkunk10 1.0 | 0 | 0% | 6 |
| sample.MyFirstJuniorRobot 1.0 | 0 | 0% | 3 |
| ntc.ControlledChaos 1.1.4 | 0 | 0% | 3 |

Posture (Hadur's M records, 265 rounds): 213477 melee ticks, 91381 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 111 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 33 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 1.

Targeting waves (265 rounds): 65068 sent, 58678 reached their opponent, 11972 virtual hits (20.4% of those reached).

## Melee bench: F21

hadur117.Hadur 3.26tj against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 241 over 8 battles (30.1 per battle, most in one battle 35). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.5 | 95.0 | 225 / 280 | 1.45 | 21.7% | 48645 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26tj | 1.0 | 21.7% | 225 |
| eem.EvBot v4.6.16 | 2.0 | 15.8% | 35 |
| dummy.mini.Scimitar 1.01 | 3.0 | 14.3% | 12 |
| cf.RiO.RiOx 4.2.1 | 4.0 | 11.5% | 5 |
| eld.Hmm 1.0 | 5.0 | 8.1% | 3 |
| oa.weak.BotherBot 0.1 | 6.0 | 7.4% | 0 |
| fire219.CatBot 1.0 | 7.6 | 5.9% | 0 |
| el.JumpShoot 0.2 | 7.9 | 5.7% | 0 |
| PSW.Relentless 0.1 | 8.6 | 5.6% | 0 |
| arthord.MannyPacquiao Beta | 9.9 | 4.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.2 | 94.0 | 28 / 35 | 5842 |
| 2 | 1 | 72.5 | 97.1 | 28 / 35 | 5900 |
| 3 | 1 | 72.8 | 95.9 | 27 / 35 | 6287 |
| 4 | 1 | 72.4 | 93.3 | 30 / 35 | 6113 |
| 5 | 1 | 71.7 | 94.0 | 27 / 35 | 5927 |
| 6 | 1 | 72.3 | 93.0 | 26 / 35 | 6347 |
| 7 | 1 | 72.4 | 94.3 | 29 / 35 | 6175 |
| 8 | 1 | 73.3 | 98.1 | 30 / 35 | 6054 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.EvBot v4.6.16 | 169 | 89% |
| dummy.mini.Scimitar 1.01 | 45 | 91% |
| cf.RiO.RiOx 4.2.1 | 30 | 93% |
| eld.Hmm 1.0 | 8 | 63% |

Hadur died in 55 of 280 rounds, at a mean tick of 1059. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.EvBot v4.6.16 | 20 | 36% | 136 |
| dummy.mini.Scimitar 1.01 | 18 | 33% | 70 |
| cf.RiO.RiOx 4.2.1 | 10 | 18% | 42 |
| PSW.Relentless 0.1 | 4 | 7% | 4 |
| eld.Hmm 1.0 | 3 | 5% | 21 |
| oa.weak.BotherBot 0.1 | 0 | 0% | 2 |
| fire219.CatBot 1.0 | 0 | 0% | 2 |
| el.JumpShoot 0.2 | 0 | 0% | 2 |

Posture (Hadur's M records, 266 rounds): 230027 melee ticks, 124386 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 83 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 83 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 1.

Targeting waves (266 rounds): 65724 sent, 59311 reached their opponent, 9630 virtual hits (16.2% of those reached).

## Melee bench: F22

hadur117.Hadur 3.26tj against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 262 over 8 battles (32.8 per battle, most in one battle 41). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.5 | 89.6 | 163 / 280 | 1.83 | 20.9% | 36738 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26tj | 1.0 | 20.9% | 163 |
| pe.SandboxDT 2.71m | 2.1 | 17.3% | 59 |
| kvk.HebusLeTroll 0.35 | 2.9 | 15.4% | 36 |
| jlm.javaDisturbance 0.59 | 4.0 | 12.8% | 15 |
| bigpete.Stewie 1.0 | 5.0 | 11.2% | 7 |
| yk.JahRoslav 1.1 | 6.5 | 6.6% | 0 |
| tad.Dalek98 0.98 | 7.0 | 5.9% | 0 |
| gg.Squaraus 0.6 | 7.5 | 5.7% | 0 |
| pbg.NinjaX 1.2 | 9.0 | 4.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.5 | 90.4 | 20 / 35 | 4488 |
| 2 | 1 | 69.7 | 90.7 | 22 / 35 | 4554 |
| 3 | 1 | 67.8 | 83.6 | 15 / 35 | 4621 |
| 4 | 1 | 70.7 | 93.2 | 23 / 35 | 4713 |
| 5 | 1 | 69.0 | 86.8 | 18 / 35 | 4699 |
| 6 | 1 | 69.8 | 91.4 | 20 / 35 | 4580 |
| 7 | 1 | 70.2 | 91.1 | 22 / 35 | 4792 |
| 8 | 1 | 69.2 | 90.0 | 23 / 35 | 4291 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| pe.SandboxDT 2.71m | 81 | 63% |
| kvk.HebusLeTroll 0.35 | 58 | 78% |
| jlm.javaDisturbance 0.59 | 57 | 86% |
| bigpete.Stewie 1.0 | 16 | 81% |
| yk.JahRoslav 1.1 | 2 | 100% |
| tad.Dalek98 0.98 | 2 | 100% |
| pbg.NinjaX 1.2 | 1 | 100% |

Hadur died in 117 of 280 rounds, at a mean tick of 930. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pe.SandboxDT 2.71m | 55 | 47% | 106 |
| kvk.HebusLeTroll 0.35 | 38 | 32% | 69 |
| jlm.javaDisturbance 0.59 | 14 | 12% | 61 |
| bigpete.Stewie 1.0 | 9 | 8% | 26 |
| yk.JahRoslav 1.1 | 1 | 1% | 6 |
| gg.Squaraus 0.6 | 0 | 0% | 5 |
| pbg.NinjaX 1.2 | 0 | 0% | 3 |
| tad.Dalek98 0.98 | 0 | 0% | 2 |

Posture (Hadur's M records, 269 rounds): 203028 melee ticks, 74803 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 33 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (269 rounds): longest scan gap while four or more were alive 33 ticks (269 rounds over 8); rounds whose longest gap at any count was over 8: 269; robots dropped as dead without a death event: 0.

Targeting waves (269 rounds): 59555 sent, 53750 reached their opponent, 6904 virtual hits (12.8% of those reached).

## Melee bench: F23

hadur117.Hadur 3.26tj against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 254 over 8 battles (31.8 per battle, most in one battle 37). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.6 | 96.6 | 238 / 280 | 1.30 | 22.4% | 53688 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26tj | 1.0 | 22.4% | 238 |
| pe.SandboxLump 1.52 | 2.0 | 16.3% | 25 |
| cre.Karolos 0.32 | 3.0 | 13.8% | 7 |
| stelo.AreaTargetingBot 1.1 | 5.1 | 9.1% | 3 |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 5.3 | 9.1% | 0 |
| stelo.RamTrackSurfer 1.2 | 5.5 | 8.9% | 5 |
| cw.megas.Blade 0.8 | 6.1 | 8.2% | 0 |
| sample.Walls 1.0 | 8.0 | 7.0% | 1 |
| rrh.Iwillfindyou 2.0 | 9.0 | 3.1% | 1 |
| cli.WasteOfAmmo 1.0 | 10.0 | 2.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.6 | 96.2 | 28 / 35 | 6954 |
| 2 | 1 | 74.5 | 98.4 | 32 / 35 | 6819 |
| 3 | 1 | 72.5 | 93.7 | 25 / 35 | 6361 |
| 4 | 1 | 73.9 | 98.4 | 30 / 35 | 6674 |
| 5 | 1 | 73.5 | 96.2 | 31 / 35 | 6619 |
| 6 | 1 | 72.9 | 92.7 | 29 / 35 | 6561 |
| 7 | 1 | 73.3 | 97.8 | 29 / 35 | 6484 |
| 8 | 1 | 74.8 | 99.7 | 34 / 35 | 7216 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| pe.SandboxLump 1.52 | 142 | 91% |
| cre.Karolos 0.32 | 78 | 96% |
| sample.Walls 1.0 | 10 | 90% |
| stelo.AreaTargetingBot 1.1 | 10 | 90% |
| stelo.RamTrackSurfer 1.2 | 10 | 90% |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 6 | 100% |
| rrh.Iwillfindyou 2.0 | 1 | 0% |
| cw.megas.Blade 0.8 | 1 | 100% |

Hadur died in 42 of 280 rounds, at a mean tick of 890. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pe.SandboxLump 1.52 | 19 | 45% | 132 |
| cre.Karolos 0.32 | 15 | 36% | 75 |
| stelo.RamTrackSurfer 1.2 | 4 | 10% | 26 |
| stelo.AreaTargetingBot 1.1 | 1 | 2% | 16 |
| cw.megas.Blade 0.8 | 1 | 2% | 7 |
| sample.Walls 1.0 | 1 | 2% | 5 |
| rrh.Iwillfindyou 2.0 | 1 | 2% | 1 |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 0 | 0% | 10 |

Posture (Hadur's M records, 266 rounds): 165941 melee ticks, 67183 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 33 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 33 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 1.

Targeting waves (266 rounds): 50387 sent, 43788 reached their opponent, 12145 virtual hits (27.7% of those reached).

## Melee bench: F24

hadur117.Hadur 3.26tj against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 249 over 8 battles (31.1 per battle, most in one battle 37). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.6 | 86.2 | 136 / 280 | 2.24 | 17.9% | 35293 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26tj | 1.0 | 17.9% | 136 |
| rz.GlowBlowMelee 1.4 | 2.3 | 14.2% | 50 |
| davidalves.Phoenix 0.54 | 3.5 | 12.8% | 41 |
| florent.XSeries.X2 0.12 | 3.9 | 12.9% | 29 |
| pedersen.Ugluk 1.1.1 | 4.4 | 11.4% | 21 |
| oog.melee.Corsair 1.0 | 6.0 | 9.5% | 5 |
| stelo.SoJNanoMelee 1.1 | 7.4 | 6.3% | 1 |
| lunchie.Lunchbox 0.93 | 7.9 | 5.7% | 0 |
| as.FrankTheTank 1.3 | 9.0 | 4.9% | 0 |
| evd.X1 0.01 | 9.8 | 4.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.7 | 90.5 | 16 / 35 | 4843 |
| 2 | 1 | 67.1 | 83.2 | 18 / 35 | 4376 |
| 3 | 1 | 69.7 | 93.3 | 23 / 35 | 4457 |
| 4 | 1 | 67.9 | 85.1 | 18 / 35 | 4435 |
| 5 | 1 | 65.9 | 81.0 | 15 / 35 | 4357 |
| 6 | 1 | 66.2 | 83.2 | 11 / 35 | 4185 |
| 7 | 1 | 67.0 | 82.9 | 15 / 35 | 4509 |
| 8 | 1 | 68.0 | 90.5 | 20 / 35 | 4131 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rz.GlowBlowMelee 1.4 | 78 | 73% |
| davidalves.Phoenix 0.54 | 41 | 59% |
| florent.XSeries.X2 0.12 | 34 | 68% |
| pedersen.Ugluk 1.1.1 | 26 | 69% |
| oog.melee.Corsair 1.0 | 13 | 85% |
| stelo.SoJNanoMelee 1.1 | 1 | 100% |
| as.FrankTheTank 1.3 | 1 | 100% |
| evd.X1 0.01 | 1 | 100% |

Hadur died in 147 of 280 rounds, at a mean tick of 807. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rz.GlowBlowMelee 1.4 | 42 | 29% | 95 |
| florent.XSeries.X2 0.12 | 33 | 22% | 56 |
| davidalves.Phoenix 0.54 | 30 | 20% | 58 |
| pedersen.Ugluk 1.1.1 | 23 | 16% | 30 |
| oog.melee.Corsair 1.0 | 6 | 4% | 22 |
| stelo.SoJNanoMelee 1.1 | 4 | 3% | 6 |
| evd.X1 0.01 | 4 | 3% | 4 |
| lunchie.Lunchbox 0.93 | 2 | 1% | 6 |
| as.FrankTheTank 1.3 | 0 | 0% | 3 |
3 death(s) with no robot to name.

Posture (Hadur's M records, 265 rounds): 177814 melee ticks, 70299 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 65 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 65 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 58047 sent, 51345 reached their opponent, 8953 virtual hits (17.4% of those reached).

## Melee bench: F25

hadur117.Hadur 3.26tj against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 259 over 8 battles (32.4 per battle, most in one battle 38). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.9 | 89.1 | 189 / 280 | 1.98 | 19.2% | 34436 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26tj | 1.0 | 19.2% | 189 |
| voidious.mini.BrokenSword 2.0.3 | 2.5 | 13.5% | 22 |
| voidious.micro.BlitzBat 1.05 | 3.0 | 12.6% | 13 |
| jdw.Hurricane 1.4 | 3.5 | 11.8% | 25 |
| gre.svman4.Morfeas 1.4.1 | 5.5 | 9.6% | 15 |
| ds.Oo 2.2 | 5.6 | 8.9% | 8 |
| awesomeness.Elite 1.0 | 7.8 | 6.5% | 3 |
| adt.Ar2 1.1 | 8.0 | 6.7% | 2 |
| gjr.Cephalosporin 0.1 | 8.3 | 6.2% | 3 |
| amk.ChumbaMini 0.2 | 9.9 | 4.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.4 | 94.3 | 28 / 35 | 4406 |
| 2 | 1 | 69.6 | 91.7 | 22 / 35 | 4547 |
| 3 | 1 | 68.7 | 87.9 | 22 / 35 | 4225 |
| 4 | 1 | 70.3 | 92.7 | 29 / 35 | 4433 |
| 5 | 1 | 68.5 | 87.0 | 22 / 35 | 4472 |
| 6 | 1 | 67.4 | 85.1 | 21 / 35 | 3946 |
| 7 | 1 | 68.8 | 89.2 | 22 / 35 | 4286 |
| 8 | 1 | 67.8 | 85.1 | 23 / 35 | 4121 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| voidious.mini.BrokenSword 2.0.3 | 67 | 93% |
| voidious.micro.BlitzBat 1.05 | 55 | 95% |
| jdw.Hurricane 1.4 | 45 | 78% |
| gre.svman4.Morfeas 1.4.1 | 21 | 67% |
| ds.Oo 2.2 | 13 | 77% |
| gjr.Cephalosporin 0.1 | 7 | 100% |
| awesomeness.Elite 1.0 | 5 | 100% |
| adt.Ar2 1.1 | 4 | 100% |

Hadur died in 92 of 280 rounds, at a mean tick of 642. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| jdw.Hurricane 1.4 | 25 | 27% | 44 |
| voidious.mini.BrokenSword 2.0.3 | 20 | 22% | 72 |
| voidious.micro.BlitzBat 1.05 | 13 | 14% | 46 |
| gre.svman4.Morfeas 1.4.1 | 11 | 12% | 34 |
| ds.Oo 2.2 | 10 | 11% | 29 |
| adt.Ar2 1.1 | 9 | 10% | 20 |
| awesomeness.Elite 1.0 | 3 | 3% | 18 |
| amk.ChumbaMini 0.2 | 1 | 1% | 7 |
| gjr.Cephalosporin 0.1 | 0 | 0% | 10 |

Posture (Hadur's M records, 266 rounds): 164348 melee ticks, 40090 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 33 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 33 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 1.

Targeting waves (266 rounds): 57309 sent, 50980 reached their opponent, 7807 virtual hits (15.3% of those reached).

## Melee bench: F26

hadur117.Hadur 3.26tj against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 369 over 8 battles (46.1 per battle, most in one battle 55). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.1 | 94.2 | 213 / 280 | 1.52 | 21.9% | 55192 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26tj | 1.0 | 21.9% | 213 |
| ak.Fermat 2.0 | 2.0 | 14.4% | 29 |
| shu.nitro.LENIN .T34 | 3.5 | 12.4% | 21 |
| lrem.Spectre 0.4.4 | 3.5 | 12.4% | 11 |
| js.PinBall 1.6 | 5.0 | 10.6% | 4 |
| jaybot.adv.bots.JayBot 2.0 | 6.4 | 9.0% | 1 |
| gh.mini.GrubbmOne 1.0 | 6.6 | 8.2% | 1 |
| fullsail.LaxativeTeaTwo 1.0 | 8.0 | 6.3% | 0 |
| sample.SpinBot 1.0 | 9.0 | 3.6% | 0 |
| logiblocs.SittingDroid 1.0 | 10.0 | 1.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.2 | 95.2 | 29 / 35 | 6819 |
| 2 | 1 | 73.3 | 93.3 | 27 / 35 | 7130 |
| 3 | 1 | 73.0 | 93.0 | 24 / 35 | 7148 |
| 4 | 1 | 72.7 | 94.3 | 27 / 35 | 6723 |
| 5 | 1 | 72.2 | 93.0 | 23 / 35 | 6498 |
| 6 | 1 | 73.4 | 94.3 | 28 / 35 | 7093 |
| 7 | 1 | 73.7 | 94.9 | 28 / 35 | 7151 |
| 8 | 1 | 73.2 | 95.9 | 27 / 35 | 6630 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| ak.Fermat 2.0 | 87 | 85% |
| lrem.Spectre 0.4.4 | 61 | 92% |
| shu.nitro.LENIN .T34 | 59 | 90% |
| js.PinBall 1.6 | 15 | 80% |
| jaybot.adv.bots.JayBot 2.0 | 14 | 93% |
| fullsail.LaxativeTeaTwo 1.0 | 4 | 100% |
| gh.mini.GrubbmOne 1.0 | 1 | 100% |

Hadur died in 67 of 280 rounds, at a mean tick of 927. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| ak.Fermat 2.0 | 24 | 36% | 99 |
| shu.nitro.LENIN .T34 | 17 | 25% | 76 |
| js.PinBall 1.6 | 12 | 18% | 23 |
| lrem.Spectre 0.4.4 | 7 | 10% | 51 |
| jaybot.adv.bots.JayBot 2.0 | 4 | 6% | 18 |
| gh.mini.GrubbmOne 1.0 | 2 | 3% | 5 |
| fullsail.LaxativeTeaTwo 1.0 | 1 | 1% | 8 |

Posture (Hadur's M records, 264 rounds): 202466 melee ticks, 77032 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 65 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 65 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 1.

Targeting waves (264 rounds): 63829 sent, 57417 reached their opponent, 13137 virtual hits (22.9% of those reached).

## Melee bench: F27

hadur117.Hadur 3.26tj against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 290 over 8 battles (36.3 per battle, most in one battle 44). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.0 | 84.1 | 197 / 280 | 2.43 | 19.6% | 45085 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26tj | 1.3 | 19.6% | 197 |
| mk.Alpha 0.2.1 | 2.0 | 14.1% | 54 |
| EH.Eagle 1.0.6 | 2.8 | 11.4% | 7 |
| techdude.kombat.FlamingKombat 1.5 | 5.0 | 9.5% | 4 |
| sheldor.melee.nano.TestMelee 0.1 | 5.5 | 9.2% | 9 |
| joe.ADinosaur 1.0 | 6.4 | 8.7% | 0 |
| throxbot.ThroxBot 0.1 | 6.5 | 8.5% | 4 |
| wee.Gem 1.8.4 | 6.8 | 8.6% | 5 |
| caimano.Furia_Ceca 0.22 | 9.1 | 5.9% | 1 |
| cs.Grudge 1.0 | 9.8 | 4.6% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.1 | 99.4 | 34 / 35 | 6063 |
| 2 | 1 | 72.3 | 94.3 | 30 / 35 | 6220 |
| 3 | 2 | 64.3 | 65.7 | 18 / 35 | 5223 |
| 4 | 1 | 72.6 | 95.6 | 31 / 35 | 6063 |
| 5 | 2 | 64.7 | 69.5 | 15 / 35 | 5141 |
| 6 | 1 | 72.7 | 96.2 | 30 / 35 | 6308 |
| 7 | 1 | 69.3 | 89.5 | 24 / 35 | 5036 |
| 8 | 1 | 62.6 | 62.9 | 15 / 35 | 5031 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| mk.Alpha 0.2.1 | 108 | 93% |
| EH.Eagle 1.0.6 | 54 | 96% |
| throxbot.ThroxBot 0.1 | 13 | 92% |
| techdude.kombat.FlamingKombat 1.5 | 9 | 100% |
| wee.Gem 1.8.4 | 8 | 100% |
| joe.ADinosaur 1.0 | 7 | 100% |
| sheldor.melee.nano.TestMelee 0.1 | 6 | 83% |
| caimano.Furia_Ceca 0.22 | 4 | 100% |

Hadur died in 83 of 280 rounds, at a mean tick of 482. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| cs.Grudge 1.0 | 24 | 29% | 25 |
| mk.Alpha 0.2.1 | 19 | 23% | 88 |
| EH.Eagle 1.0.6 | 9 | 11% | 55 |
| sheldor.melee.nano.TestMelee 0.1 | 7 | 8% | 28 |
| throxbot.ThroxBot 0.1 | 7 | 8% | 19 |
| techdude.kombat.FlamingKombat 1.5 | 6 | 7% | 25 |
| joe.ADinosaur 1.0 | 6 | 7% | 17 |
| caimano.Furia_Ceca 0.22 | 3 | 4% | 7 |
| wee.Gem 1.8.4 | 2 | 2% | 15 |

Posture (Hadur's M records, 265 rounds): 157139 melee ticks, 46194 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 35 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 35 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 50864 sent, 44709 reached their opponent, 10894 virtual hits (24.4% of those reached).

## Melee bench: F28

hadur117.Hadur 3.26tj against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 293 over 8 battles (36.6 per battle, most in one battle 43). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.3 | 92.5 | 207 / 280 | 1.68 | 19.6% | 34585 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26tj | 1.0 | 19.6% | 207 |
| kid.test.NightFox .2 | 2.0 | 14.6% | 29 |
| uji.Antique 1.0 | 3.5 | 11.5% | 25 |
| qohnil.blot.BlotBot 3.61 | 4.3 | 10.6% | 13 |
| pfvicm.Sobieski 7.2.3b | 4.4 | 10.1% | 4 |
| amk.ChumbaWumba 0.3 | 6.1 | 8.4% | 1 |
| ahr.ice.Ice 1.0.2 | 6.9 | 8.0% | 1 |
| matt.advanced.Katana 1.0 | 8.1 | 6.5% | 0 |
| stelo.Lifestealer 1.0 | 8.9 | 5.8% | 0 |
| stelo.PianistNano 1.2 | 9.9 | 5.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.3 | 93.0 | 26 / 35 | 4067 |
| 2 | 1 | 69.9 | 93.3 | 26 / 35 | 4337 |
| 3 | 1 | 69.4 | 92.7 | 28 / 35 | 4276 |
| 4 | 1 | 69.7 | 94.3 | 26 / 35 | 4485 |
| 5 | 1 | 68.2 | 88.9 | 24 / 35 | 4208 |
| 6 | 1 | 68.6 | 89.8 | 23 / 35 | 4294 |
| 7 | 1 | 69.2 | 93.3 | 26 / 35 | 4131 |
| 8 | 1 | 70.4 | 94.6 | 28 / 35 | 4787 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kid.test.NightFox .2 | 110 | 88% |
| uji.Antique 1.0 | 73 | 84% |
| qohnil.blot.BlotBot 3.61 | 17 | 71% |
| amk.ChumbaWumba 0.3 | 15 | 100% |
| pfvicm.Sobieski 7.2.3b | 10 | 80% |
| ahr.ice.Ice 1.0.2 | 7 | 100% |
| stelo.PianistNano 1.2 | 3 | 100% |
| stelo.Lifestealer 1.0 | 2 | 100% |
| matt.advanced.Katana 1.0 | 2 | 100% |

Hadur died in 75 of 280 rounds, at a mean tick of 745. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| uji.Antique 1.0 | 20 | 27% | 76 |
| kid.test.NightFox .2 | 20 | 27% | 56 |
| pfvicm.Sobieski 7.2.3b | 13 | 17% | 35 |
| qohnil.blot.BlotBot 3.61 | 9 | 12% | 38 |
| amk.ChumbaWumba 0.3 | 9 | 12% | 24 |
| ahr.ice.Ice 1.0.2 | 3 | 4% | 28 |
| matt.advanced.Katana 1.0 | 1 | 1% | 11 |
| stelo.PianistNano 1.2 | 0 | 0% | 7 |
| stelo.Lifestealer 1.0 | 0 | 0% | 4 |

Posture (Hadur's M records, 264 rounds): 168532 melee ticks, 56052 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 34 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 34 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 1.

Targeting waves (264 rounds): 55816 sent, 49396 reached their opponent, 6647 virtual hits (13.5% of those reached).

## Melee bench: F29

hadur117.Hadur 3.26tj against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 263 over 8 battles (32.9 per battle, most in one battle 43). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.2 | 90.3 | 190 / 280 | 1.87 | 20.5% | 41931 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26tj | 1.0 | 20.5% | 190 |
| deewiant.Anomaly 0.2 | 2.4 | 14.7% | 40 |
| zyx.mega.YersiniaPestis 3.1 | 2.6 | 14.6% | 37 |
| myl.micro.Troodon 1.10 | 4.1 | 12.4% | 8 |
| jok.PheonixM 0.1.2 | 4.9 | 10.6% | 5 |
| ph.melee.ArcherME 0.3 | 6.0 | 8.2% | 0 |
| fullsail.TimbotNoPrediction 1.0 | 7.4 | 5.8% | 0 |
| DBall.Anarchy 0.1 | 8.0 | 5.0% | 0 |
| ap.Frederick 1.1 | 8.6 | 4.6% | 0 |
| jangs.ns51 1.0 | 10.0 | 3.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.3 | 90.5 | 24 / 35 | 5201 |
| 2 | 1 | 71.0 | 89.2 | 25 / 35 | 5379 |
| 3 | 1 | 70.9 | 91.4 | 25 / 35 | 4895 |
| 4 | 1 | 72.1 | 92.7 | 25 / 35 | 5495 |
| 5 | 1 | 71.3 | 89.8 | 21 / 35 | 5536 |
| 6 | 1 | 70.4 | 87.9 | 22 / 35 | 4998 |
| 7 | 1 | 71.5 | 90.8 | 25 / 35 | 5346 |
| 8 | 1 | 71.2 | 90.2 | 23 / 35 | 5081 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| deewiant.Anomaly 0.2 | 84 | 82% |
| zyx.mega.YersiniaPestis 3.1 | 67 | 87% |
| myl.micro.Troodon 1.10 | 31 | 100% |
| jok.PheonixM 0.1.2 | 27 | 100% |
| ap.Frederick 1.1 | 4 | 100% |
| ph.melee.ArcherME 0.3 | 1 | 100% |

Hadur died in 91 of 280 rounds, at a mean tick of 905. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| deewiant.Anomaly 0.2 | 37 | 41% | 107 |
| zyx.mega.YersiniaPestis 3.1 | 33 | 36% | 100 |
| myl.micro.Troodon 1.10 | 13 | 14% | 39 |
| jok.PheonixM 0.1.2 | 5 | 5% | 25 |
| ph.melee.ArcherME 0.3 | 1 | 1% | 4 |
| DBall.Anarchy 0.1 | 1 | 1% | 2 |
| jangs.ns51 1.0 | 1 | 1% | 1 |

Posture (Hadur's M records, 265 rounds): 216108 melee ticks, 100805 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 41 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 41 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 67788 sent, 61426 reached their opponent, 8732 virtual hits (14.2% of those reached).

## Melee bench: F30

hadur117.Hadur 3.26tj against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 259 over 8 battles (32.4 per battle, most in one battle 36). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.4 | 81.5 | 119 / 280 | 2.48 | 18.9% | 35134 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26tj | 1.0 | 18.9% | 119 |
| darkcanuck.B26354 1.06 | 2.6 | 15.7% | 68 |
| stelo.PastFuture 2.3.2 | 3.1 | 14.3% | 34 |
| oog.melee.Capulet 1.2 | 3.3 | 14.3% | 43 |
| intruder.PrairieWolf 2.61 | 5.4 | 9.9% | 11 |
| tripphippy.Alice 1.1 | 5.9 | 9.1% | 4 |
| ntc.Opposite 1.5 | 6.9 | 8.0% | 0 |
| fowl3628800.LightningBolt 2.6.0 | 7.9 | 6.6% | 1 |
| GarmBox.Anger 1.0 | 9.0 | 3.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 64.7 | 77.9 | 13 / 35 | 4155 |
| 2 | 1 | 66.3 | 81.1 | 12 / 35 | 4505 |
| 3 | 1 | 64.8 | 77.5 | 14 / 35 | 4156 |
| 4 | 1 | 65.9 | 79.3 | 14 / 35 | 4396 |
| 5 | 1 | 65.6 | 80.4 | 14 / 35 | 4074 |
| 6 | 1 | 67.0 | 81.1 | 13 / 35 | 4577 |
| 7 | 1 | 68.3 | 85.4 | 20 / 35 | 4671 |
| 8 | 1 | 69.0 | 89.3 | 19 / 35 | 4600 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| darkcanuck.B26354 1.06 | 59 | 68% |
| oog.melee.Capulet 1.2 | 45 | 62% |
| stelo.PastFuture 2.3.2 | 34 | 76% |
| intruder.PrairieWolf 2.61 | 16 | 88% |
| fowl3628800.LightningBolt 2.6.0 | 7 | 100% |
| tripphippy.Alice 1.1 | 5 | 80% |

Hadur died in 161 of 280 rounds, at a mean tick of 899. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| darkcanuck.B26354 1.06 | 52 | 32% | 94 |
| stelo.PastFuture 2.3.2 | 37 | 23% | 58 |
| oog.melee.Capulet 1.2 | 33 | 20% | 66 |
| tripphippy.Alice 1.1 | 17 | 11% | 20 |
| intruder.PrairieWolf 2.61 | 10 | 6% | 21 |
| ntc.Opposite 1.5 | 7 | 4% | 7 |
| fowl3628800.LightningBolt 2.6.0 | 4 | 2% | 12 |
| GarmBox.Anger 1.0 | 1 | 1% | 2 |

Posture (Hadur's M records, 268 rounds): 212478 melee ticks, 70530 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 51 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (268 rounds): longest scan gap while four or more were alive 51 ticks (268 rounds over 8); rounds whose longest gap at any count was over 8: 268; robots dropped as dead without a death event: 0.

Targeting waves (268 rounds): 60524 sent, 54636 reached their opponent, 9028 virtual hits (16.5% of those reached).

## Melee bench: F31

hadur117.Hadur 3.26tj against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 325 over 8 battles (40.6 per battle, most in one battle 56). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.7 | 84.0 | 113 / 280 | 2.44 | 17.3% | 32917 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26tj | 1.4 | 17.3% | 113 |
| abc.Shadow 3.84i | 1.6 | 17.4% | 99 |
| gh.mini.Griezel 0.2 | 3.3 | 13.3% | 57 |
| d414.nano.Quantum 1.0.0 | 4.0 | 11.2% | 6 |
| spinnercat.micro.Tyger 0.1 | 4.8 | 10.5% | 4 |
| gh.nano.Grofvuil 0.2 | 6.0 | 8.5% | 2 |
| timmit.nano.TimDog 0.33 | 7.1 | 6.6% | 0 |
| Gecko.ultimateGeckoBot 1.0 | 8.6 | 5.1% | 0 |
| fm.mammillarias 1.3 | 8.6 | 5.4% | 0 |
| tlp.ThreeLeggedPig 1 | 9.6 | 4.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 65.9 | 82.5 | 13 / 35 | 3957 |
| 2 | 1 | 68.4 | 86.3 | 15 / 35 | 4704 |
| 3 | 1 | 69.3 | 90.8 | 22 / 35 | 4389 |
| 4 | 1 | 66.9 | 85.4 | 12 / 35 | 3914 |
| 5 | 2 | 65.0 | 78.4 | 10 / 35 | 4019 |
| 6 | 1 | 66.1 | 81.9 | 14 / 35 | 4028 |
| 7 | 2 | 65.2 | 79.7 | 11 / 35 | 3954 |
| 8 | 1 | 67.2 | 87.0 | 16 / 35 | 3952 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| abc.Shadow 3.84i | 89 | 57% |
| gh.mini.Griezel 0.2 | 56 | 63% |
| d414.nano.Quantum 1.0.0 | 13 | 85% |
| spinnercat.micro.Tyger 0.1 | 9 | 89% |
| gh.nano.Grofvuil 0.2 | 5 | 60% |
| timmit.nano.TimDog 0.33 | 3 | 100% |
| Gecko.ultimateGeckoBot 1.0 | 1 | 100% |
| tlp.ThreeLeggedPig 1 | 1 | 100% |

Hadur died in 168 of 280 rounds, at a mean tick of 889. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| abc.Shadow 3.84i | 71 | 42% | 115 |
| gh.mini.Griezel 0.2 | 51 | 30% | 87 |
| spinnercat.micro.Tyger 0.1 | 17 | 10% | 25 |
| d414.nano.Quantum 1.0.0 | 14 | 8% | 26 |
| gh.nano.Grofvuil 0.2 | 5 | 3% | 13 |
| fm.mammillarias 1.3 | 4 | 2% | 5 |
| timmit.nano.TimDog 0.33 | 3 | 2% | 6 |
| Gecko.ultimateGeckoBot 1.0 | 2 | 1% | 2 |
| tlp.ThreeLeggedPig 1 | 0 | 0% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 268 rounds): 206393 melee ticks, 60590 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 34 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (268 rounds): longest scan gap while four or more were alive 34 ticks (268 rounds over 8); rounds whose longest gap at any count was over 8: 268; robots dropped as dead without a death event: 4.

Targeting waves (268 rounds): 64684 sent, 58015 reached their opponent, 8986 virtual hits (15.5% of those reached).

## Melee bench: F32

hadur117.Hadur 3.26tj against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 331 over 8 battles (41.4 per battle, most in one battle 52). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.1 | 93.1 | 216 / 280 | 1.63 | 20.1% | 40494 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26tj | 1.0 | 20.1% | 216 |
| kawigi.sbf.FloodHT 0.9.2 | 2.0 | 14.1% | 32 |
| lxx.ConceptA 0.8 | 3.6 | 10.6% | 4 |
| apc.botM 3.0 | 3.9 | 11.1% | 13 |
| vjik.UnViolation 1.1 | 5.0 | 9.5% | 4 |
| bayen.UbaMicro 1.4 | 6.1 | 8.8% | 2 |
| panzer.Panzer 0.2 | 6.9 | 8.2% | 2 |
| yk.JahMicro 1.0 | 8.0 | 6.6% | 5 |
| conscience.Electron 1.3g | 8.6 | 6.4% | 1 |
| donjezza.Jezza 1.0 | 9.9 | 4.6% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.7 | 93.7 | 28 / 35 | 5571 |
| 2 | 1 | 69.6 | 92.1 | 27 / 35 | 4709 |
| 3 | 1 | 70.7 | 93.7 | 30 / 35 | 5165 |
| 4 | 1 | 70.8 | 94.0 | 27 / 35 | 5419 |
| 5 | 1 | 68.0 | 90.5 | 21 / 35 | 4304 |
| 6 | 1 | 69.4 | 92.4 | 24 / 35 | 4860 |
| 7 | 1 | 69.9 | 92.1 | 30 / 35 | 4985 |
| 8 | 1 | 71.3 | 96.2 | 29 / 35 | 5481 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kawigi.sbf.FloodHT 0.9.2 | 112 | 83% |
| apc.botM 3.0 | 51 | 94% |
| lxx.ConceptA 0.8 | 24 | 92% |
| vjik.UnViolation 1.1 | 21 | 95% |
| bayen.UbaMicro 1.4 | 11 | 100% |
| yk.JahMicro 1.0 | 11 | 82% |
| panzer.Panzer 0.2 | 8 | 88% |
| donjezza.Jezza 1.0 | 3 | 67% |
| conscience.Electron 1.3g | 3 | 100% |

Hadur died in 64 of 280 rounds, at a mean tick of 763. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kawigi.sbf.FloodHT 0.9.2 | 22 | 34% | 101 |
| lxx.ConceptA 0.8 | 9 | 14% | 31 |
| apc.botM 3.0 | 8 | 13% | 62 |
| yk.JahMicro 1.0 | 6 | 9% | 13 |
| panzer.Panzer 0.2 | 6 | 9% | 11 |
| vjik.UnViolation 1.1 | 5 | 8% | 29 |
| conscience.Electron 1.3g | 5 | 8% | 7 |
| bayen.UbaMicro 1.4 | 3 | 5% | 16 |
| donjezza.Jezza 1.0 | 0 | 0% | 8 |

Posture (Hadur's M records, 265 rounds): 162973 melee ticks, 75651 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 57 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 57 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 4.

Targeting waves (265 rounds): 54015 sent, 47379 reached their opponent, 8029 virtual hits (16.9% of those reached).

## Melee bench: F33

hadur117.Hadur 3.26tj against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 306 over 8 battles (38.3 per battle, most in one battle 46). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.7 | 87.8 | 165 / 280 | 2.10 | 19.3% | 39676 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26tj | 1.0 | 19.3% | 165 |
| maribo.Quester 0.3 | 2.0 | 16.4% | 53 |
| sheldor.melee.nano.NaturalScience 1.2.1 | 3.0 | 12.7% | 29 |
| gre.svman4.Leonidas 1.3.2 | 4.4 | 10.9% | 13 |
| labg.Cataclysm 2.05 | 4.9 | 10.6% | 13 |
| kinsen.melee.Angsaichmophobia 1.8c | 6.4 | 8.5% | 6 |
| baal.nano.N 1.42 | 6.4 | 8.6% | 2 |
| zyx.micro.Ant 1.1 | 8.4 | 5.1% | 0 |
| sanja.First 0.1 | 8.6 | 4.9% | 0 |
| com.blogspot.malinkody.DestrobotMalin 1.0 | 10.0 | 3.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 67.8 | 83.2 | 18 / 35 | 4442 |
| 2 | 1 | 69.9 | 89.2 | 20 / 35 | 4964 |
| 3 | 1 | 70.7 | 91.4 | 23 / 35 | 5352 |
| 4 | 1 | 69.5 | 86.0 | 19 / 35 | 5200 |
| 5 | 1 | 70.4 | 89.2 | 22 / 35 | 5042 |
| 6 | 1 | 70.0 | 89.8 | 22 / 35 | 4620 |
| 7 | 1 | 69.0 | 84.8 | 18 / 35 | 5010 |
| 8 | 1 | 70.1 | 88.6 | 23 / 35 | 5046 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| maribo.Quester 0.3 | 90 | 79% |
| sheldor.melee.nano.NaturalScience 1.2.1 | 44 | 82% |
| gre.svman4.Leonidas 1.3.2 | 36 | 89% |
| labg.Cataclysm 2.05 | 16 | 94% |
| kinsen.melee.Angsaichmophobia 1.8c | 8 | 63% |
| baal.nano.N 1.42 | 4 | 75% |
| sanja.First 0.1 | 2 | 100% |
| zyx.micro.Ant 1.1 | 1 | 100% |

Hadur died in 116 of 280 rounds, at a mean tick of 925. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| maribo.Quester 0.3 | 46 | 40% | 114 |
| gre.svman4.Leonidas 1.3.2 | 17 | 15% | 37 |
| sheldor.melee.nano.NaturalScience 1.2.1 | 16 | 14% | 59 |
| kinsen.melee.Angsaichmophobia 1.8c | 16 | 14% | 18 |
| labg.Cataclysm 2.05 | 12 | 10% | 35 |
| baal.nano.N 1.42 | 5 | 4% | 11 |
| com.blogspot.malinkody.DestrobotMalin 1.0 | 2 | 2% | 2 |
| zyx.micro.Ant 1.1 | 1 | 1% | 1 |
| sanja.First 0.1 | 0 | 0% | 3 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 268 rounds): 226912 melee ticks, 78693 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 81 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (268 rounds): longest scan gap while four or more were alive 81 ticks (268 rounds over 8); rounds whose longest gap at any count was over 8: 268; robots dropped as dead without a death event: 3.

Targeting waves (268 rounds): 70565 sent, 63925 reached their opponent, 8610 virtual hits (13.5% of those reached).

## Melee bench: F34

hadur117.Hadur 3.26tj against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 240 over 8 battles (30.0 per battle, most in one battle 34). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.1 | 91.1 | 166 / 280 | 1.80 | 20.0% | 46088 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26tj | 1.0 | 20.0% | 166 |
| kid.Gladiator .7.2 | 2.5 | 15.9% | 40 |
| stelo.Spread 0.9 | 2.5 | 15.6% | 61 |
| jcs.Seth 1.8 | 4.4 | 11.0% | 11 |
| tcf.Reach 3 | 4.6 | 10.7% | 3 |
| cli.Dancer 1.1 | 6.0 | 9.1% | 0 |
| ratosh.Wesco 1.4 | 7.0 | 6.9% | 0 |
| amk.Punbot.Punbot 0.01 | 8.0 | 4.8% | 0 |
| sample.VelociRobot 1.0 | 9.3 | 3.2% | 0 |
| sample.RamFire 1.0 | 9.8 | 2.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.2 | 91.4 | 19 / 35 | 5853 |
| 2 | 1 | 70.9 | 92.4 | 19 / 35 | 5377 |
| 3 | 1 | 70.5 | 88.6 | 18 / 35 | 5815 |
| 4 | 1 | 71.5 | 92.7 | 21 / 35 | 5930 |
| 5 | 1 | 70.4 | 89.5 | 19 / 35 | 5691 |
| 6 | 1 | 71.6 | 91.7 | 25 / 35 | 5954 |
| 7 | 1 | 70.8 | 90.2 | 22 / 35 | 5538 |
| 8 | 1 | 71.7 | 92.4 | 23 / 35 | 5930 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| stelo.Spread 0.9 | 102 | 74% |
| kid.Gladiator .7.2 | 87 | 74% |
| jcs.Seth 1.8 | 18 | 83% |
| tcf.Reach 3 | 8 | 88% |
| ratosh.Wesco 1.4 | 2 | 100% |
| cli.Dancer 1.1 | 1 | 100% |
| sample.VelociRobot 1.0 | 1 | 100% |
| amk.Punbot.Punbot 0.01 | 1 | 100% |

Hadur died in 115 of 280 rounds, at a mean tick of 1085. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| stelo.Spread 0.9 | 47 | 41% | 122 |
| kid.Gladiator .7.2 | 47 | 41% | 92 |
| jcs.Seth 1.8 | 7 | 6% | 30 |
| tcf.Reach 3 | 7 | 6% | 22 |
| cli.Dancer 1.1 | 4 | 3% | 9 |
| ratosh.Wesco 1.4 | 1 | 1% | 3 |
| amk.Punbot.Punbot 0.01 | 1 | 1% | 1 |
| sample.VelociRobot 1.0 | 0 | 0% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 267 rounds): 224723 melee ticks, 107966 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 32 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 32 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 1.

Targeting waves (267 rounds): 67348 sent, 60908 reached their opponent, 9748 virtual hits (16.0% of those reached).

## Melee bench: F35

hadur117.Hadur 3.26tj against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 247 over 8 battles (30.9 per battle, most in one battle 37). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.1 | 86.4 | 104 / 280 | 2.22 | 17.4% | 32405 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| cz.libors.Ogi v1 | 1.1 | 18.4% | 143 |
| hadur117.Hadur 3.26tj | 1.9 | 17.4% | 104 |
| gh.mini.Gruwel 0.9 | 3.4 | 12.8% | 20 |
| dmh.robocode.robot.BlackDeath 9.2 | 4.3 | 11.7% | 11 |
| rz.HawkOnFire 0.1 | 4.4 | 11.5% | 2 |
| wit.Chuliath 1.0 | 6.4 | 6.7% | 0 |
| amk.ShizzleStiX.ShizzleStiX 0.6 | 7.0 | 6.4% | 0 |
| myl.nano.KomoriNinja 1.1 | 8.3 | 5.3% | 1 |
| dans.Cinnamon 1.2 | 9.1 | 4.9% | 0 |
| stelo.MyAgileRobot 0.2 | 9.3 | 4.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 66.7 | 81.6 | 11 / 35 | 4265 |
| 2 | 2 | 66.1 | 84.8 | 12 / 35 | 3812 |
| 3 | 2 | 65.9 | 84.4 | 10 / 35 | 3882 |
| 4 | 1 | 68.9 | 92.1 | 16 / 35 | 4253 |
| 5 | 2 | 68.5 | 89.2 | 16 / 35 | 4304 |
| 6 | 2 | 67.5 | 89.5 | 13 / 35 | 3881 |
| 7 | 2 | 65.2 | 81.0 | 11 / 35 | 3778 |
| 8 | 2 | 67.9 | 88.9 | 15 / 35 | 4230 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| cz.libors.Ogi v1 | 123 | 38% |
| gh.mini.Gruwel 0.9 | 37 | 78% |
| dmh.robocode.robot.BlackDeath 9.2 | 20 | 80% |
| rz.HawkOnFire 0.1 | 11 | 100% |
| myl.nano.KomoriNinja 1.1 | 1 | 0% |
| amk.ShizzleStiX.ShizzleStiX 0.6 | 1 | 100% |

Hadur died in 177 of 280 rounds, at a mean tick of 1056. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| cz.libors.Ogi v1 | 99 | 56% | 150 |
| gh.mini.Gruwel 0.9 | 31 | 18% | 56 |
| dmh.robocode.robot.BlackDeath 9.2 | 18 | 10% | 34 |
| rz.HawkOnFire 0.1 | 18 | 10% | 26 |
| amk.ShizzleStiX.ShizzleStiX 0.6 | 6 | 3% | 9 |
| wit.Chuliath 1.0 | 2 | 1% | 3 |
| myl.nano.KomoriNinja 1.1 | 1 | 1% | 1 |
| stelo.MyAgileRobot 0.2 | 1 | 1% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 268 rounds): 190838 melee ticks, 134722 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 48 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (268 rounds): longest scan gap while four or more were alive 48 ticks (268 rounds over 8); rounds whose longest gap at any count was over 8: 268; robots dropped as dead without a death event: 0.

Targeting waves (268 rounds): 58308 sent, 51483 reached their opponent, 7477 virtual hits (14.5% of those reached).

## Melee bench: F36

hadur117.Hadur 3.26tj against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 301 over 8 battles (37.6 per battle, most in one battle 44). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.0 | 94.1 | 220 / 280 | 1.53 | 21.5% | 46075 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26tj | 1.0 | 21.5% | 220 |
| alpha.RainingFire 1.0 | 3.3 | 12.1% | 21 |
| bzdp.Pansy 2.1 | 3.6 | 11.3% | 7 |
| bvh.micro.Freya 0.3 | 4.1 | 11.0% | 10 |
| mz.Cork 0.1 | 4.4 | 10.8% | 15 |
| m3thos.Eva02 0.7.1 | 5.4 | 10.1% | 3 |
| bvh.mini.Fenrir 0.39 | 6.3 | 9.5% | 3 |
| squidM.TentalceMeleeNano 1.1 | 8.3 | 5.6% | 0 |
| dl.BetterWalls 1.0 | 8.8 | 4.8% | 0 |
| sample.MyFirstRobot 1.0 | 10.0 | 3.2% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.0 | 94.0 | 26 / 35 | 6000 |
| 2 | 1 | 71.8 | 93.7 | 26 / 35 | 5766 |
| 3 | 1 | 72.9 | 96.8 | 30 / 35 | 5965 |
| 4 | 1 | 72.7 | 96.5 | 30 / 35 | 5771 |
| 5 | 1 | 72.4 | 94.3 | 30 / 35 | 5953 |
| 6 | 1 | 71.4 | 92.4 | 26 / 35 | 5658 |
| 7 | 1 | 71.4 | 92.7 | 26 / 35 | 5614 |
| 8 | 1 | 71.2 | 92.4 | 26 / 35 | 5348 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| bvh.micro.Freya 0.3 | 56 | 91% |
| bzdp.Pansy 2.1 | 50 | 94% |
| alpha.RainingFire 1.0 | 50 | 86% |
| mz.Cork 0.1 | 42 | 83% |
| m3thos.Eva02 0.7.1 | 23 | 96% |
| bvh.mini.Fenrir 0.39 | 20 | 95% |
| sample.MyFirstRobot 1.0 | 2 | 100% |
| squidM.TentalceMeleeNano 1.1 | 1 | 100% |

Hadur died in 60 of 280 rounds, at a mean tick of 850. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| alpha.RainingFire 1.0 | 20 | 33% | 53 |
| mz.Cork 0.1 | 15 | 25% | 54 |
| bvh.micro.Freya 0.3 | 12 | 20% | 43 |
| bzdp.Pansy 2.1 | 7 | 12% | 46 |
| bvh.mini.Fenrir 0.39 | 5 | 8% | 16 |
| m3thos.Eva02 0.7.1 | 1 | 2% | 44 |
| dl.BetterWalls 1.0 | 0 | 0% | 10 |
| squidM.TentalceMeleeNano 1.1 | 0 | 0% | 7 |
| sample.MyFirstRobot 1.0 | 0 | 0% | 6 |

Posture (Hadur's M records, 265 rounds): 189007 melee ticks, 65437 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 49 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 49 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 63440 sent, 57112 reached their opponent, 10810 virtual hits (18.9% of those reached).

## Melee bench: F37

hadur117.Hadur 3.26tj against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 354 over 8 battles (44.3 per battle, most in one battle 55). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.3 | 87.2 | 214 / 280 | 2.15 | 19.2% | 45093 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26tj | 1.0 | 19.2% | 214 |
| germ.TheMind .2 | 2.6 | 10.4% | 13 |
| com.syncleus.robocode.Dreadnaught 0.1 | 3.1 | 10.7% | 17 |
| EBBU.Sim2 1.02 | 4.3 | 9.7% | 5 |
| stelo.UntouchableNano 1.3 | 6.3 | 8.8% | 12 |
| agrach.Dalek 1.0 | 6.5 | 8.8% | 4 |
| mn.nano.perceptual.Impact 1.3.0 | 6.6 | 8.7% | 1 |
| lmk.ACPFinal 0.1 | 7.5 | 8.3% | 5 |
| mb.Beast 0.1 | 7.6 | 8.2% | 5 |
| skm.Ryubot 1.0 | 9.5 | 7.2% | 4 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 66.5 | 81.9 | 24 / 35 | 5392 |
| 2 | 1 | 67.2 | 81.9 | 24 / 35 | 5835 |
| 3 | 1 | 69.4 | 89.8 | 30 / 35 | 5723 |
| 4 | 1 | 69.1 | 91.1 | 28 / 35 | 5630 |
| 5 | 1 | 69.3 | 88.9 | 29 / 35 | 6016 |
| 6 | 1 | 68.8 | 88.9 | 28 / 35 | 5592 |
| 7 | 1 | 67.9 | 85.7 | 25 / 35 | 5750 |
| 8 | 1 | 68.1 | 89.2 | 26 / 35 | 5155 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| com.syncleus.robocode.Dreadnaught 0.1 | 39 | 92% |
| stelo.UntouchableNano 1.3 | 38 | 92% |
| agrach.Dalek 1.0 | 30 | 100% |
| EBBU.Sim2 1.02 | 26 | 96% |
| lmk.ACPFinal 0.1 | 26 | 100% |
| germ.TheMind .2 | 23 | 100% |
| mb.Beast 0.1 | 23 | 100% |
| skm.Ryubot 1.0 | 12 | 100% |
| mn.nano.perceptual.Impact 1.3.0 | 4 | 100% |

Hadur died in 68 of 280 rounds, at a mean tick of 356. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| mn.nano.perceptual.Impact 1.3.0 | 25 | 37% | 33 |
| com.syncleus.robocode.Dreadnaught 0.1 | 15 | 22% | 48 |
| lmk.ACPFinal 0.1 | 9 | 13% | 28 |
| EBBU.Sim2 1.02 | 6 | 9% | 29 |
| agrach.Dalek 1.0 | 4 | 6% | 49 |
| mb.Beast 0.1 | 4 | 6% | 27 |
| stelo.UntouchableNano 1.3 | 3 | 4% | 34 |
| germ.TheMind .2 | 1 | 1% | 24 |
| skm.Ryubot 1.0 | 1 | 1% | 4 |

Posture (Hadur's M records, 265 rounds): 119710 melee ticks, 32546 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 67 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 67 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 1.

Targeting waves (265 rounds): 40163 sent, 33995 reached their opponent, 9599 virtual hits (28.2% of those reached).

## Melee bench: F38

hadur117.Hadur 3.26tj against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 338 over 8 battles (42.3 per battle, most in one battle 49). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.2 | 88.9 | 163 / 280 | 2.00 | 19.1% | 40263 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26tj | 1.0 | 19.1% | 163 |
| justin.Mallais 14.0 | 2.0 | 15.4% | 57 |
| bvh.mini.Freya 0.55 | 3.1 | 12.8% | 15 |
| bts.mega.Gnarly 1.4 | 4.3 | 11.3% | 30 |
| cs.Wren 1.0 | 4.6 | 10.5% | 5 |
| kdf.KoulDestroyer 1.0 | 6.1 | 9.2% | 7 |
| davidalves.net.DuelistNanoMelee 1.01 | 6.9 | 8.2% | 1 |
| kawigi.spare.SpareParts 0.7.6nosnd | 8.0 | 6.1% | 2 |
| matt.UnderDark3 2.4.34 | 9.4 | 4.0% | 0 |
| bzdp.BoxCar 2.0 | 9.6 | 3.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.5 | 95.6 | 25 / 35 | 5599 |
| 2 | 1 | 68.5 | 87.3 | 17 / 35 | 4862 |
| 3 | 1 | 67.2 | 84.8 | 16 / 35 | 4424 |
| 4 | 1 | 69.8 | 89.5 | 24 / 35 | 5031 |
| 5 | 1 | 67.9 | 85.1 | 17 / 35 | 4752 |
| 6 | 1 | 69.4 | 90.2 | 21 / 35 | 5065 |
| 7 | 1 | 70.5 | 91.4 | 23 / 35 | 5490 |
| 8 | 1 | 68.9 | 87.3 | 20 / 35 | 5040 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| justin.Mallais 14.0 | 91 | 77% |
| bts.mega.Gnarly 1.4 | 47 | 64% |
| bvh.mini.Freya 0.55 | 38 | 84% |
| cs.Wren 1.0 | 19 | 95% |
| kdf.KoulDestroyer 1.0 | 8 | 75% |
| davidalves.net.DuelistNanoMelee 1.01 | 4 | 100% |
| kawigi.spare.SpareParts 0.7.6nosnd | 3 | 100% |

Hadur died in 117 of 280 rounds, at a mean tick of 781. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| justin.Mallais 14.0 | 42 | 36% | 113 |
| bts.mega.Gnarly 1.4 | 32 | 27% | 61 |
| bvh.mini.Freya 0.55 | 17 | 15% | 37 |
| kdf.KoulDestroyer 1.0 | 13 | 11% | 17 |
| cs.Wren 1.0 | 4 | 3% | 20 |
| kawigi.spare.SpareParts 0.7.6nosnd | 4 | 3% | 17 |
| davidalves.net.DuelistNanoMelee 1.01 | 4 | 3% | 12 |
| matt.UnderDark3 2.4.34 | 1 | 1% | 3 |

Posture (Hadur's M records, 264 rounds): 179802 melee ticks, 58920 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 29 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 29 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 2.

Targeting waves (264 rounds): 56988 sent, 50295 reached their opponent, 10382 virtual hits (20.6% of those reached).

## Melee bench: F39

hadur117.Hadur 3.26tj against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 287 over 8 battles (35.9 per battle, most in one battle 44). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.4 | 93.7 | 210 / 280 | 1.50 | 23.1% | 46348 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26tj | 1.0 | 23.1% | 210 |
| bvh.fry.Freya 0.82 | 2.0 | 16.0% | 17 |
| az.Ololobot 0.2.4 | 3.0 | 14.0% | 45 |
| winamp32.micro.MicroMacro 1.0 | 4.1 | 10.0% | 1 |
| gimp.GimpBot 0.1 | 5.5 | 8.6% | 3 |
| stelo.SoRobotNanoMelee 1.2 | 6.1 | 8.1% | 4 |
| apollokidd.ApolloKidd 0.9 | 6.3 | 8.2% | 0 |
| whitesquare.robots.SkynetAdvanced 1.1 | 8.1 | 6.5% | 0 |
| dcs.Eater_of_Worlds 1.1.3-A | 8.9 | 5.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.1 | 91.4 | 26 / 35 | 5989 |
| 2 | 1 | 72.2 | 95.0 | 28 / 35 | 5997 |
| 3 | 1 | 71.4 | 93.9 | 28 / 35 | 5661 |
| 4 | 1 | 71.4 | 92.9 | 25 / 35 | 6015 |
| 5 | 1 | 72.4 | 96.8 | 27 / 35 | 6055 |
| 6 | 1 | 70.8 | 91.4 | 26 / 35 | 5700 |
| 7 | 1 | 69.8 | 91.8 | 21 / 35 | 5412 |
| 8 | 1 | 71.8 | 96.4 | 29 / 35 | 5519 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| az.Ololobot 0.2.4 | 118 | 81% |
| bvh.fry.Freya 0.82 | 95 | 88% |
| winamp32.micro.MicroMacro 1.0 | 12 | 100% |
| stelo.SoRobotNanoMelee 1.2 | 8 | 88% |
| gimp.GimpBot 0.1 | 6 | 67% |
| dcs.Eater_of_Worlds 1.1.3-A | 4 | 100% |
| apollokidd.ApolloKidd 0.9 | 2 | 100% |
| whitesquare.robots.SkynetAdvanced 1.1 | 1 | 100% |

Hadur died in 70 of 280 rounds, at a mean tick of 1075. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| bvh.fry.Freya 0.82 | 29 | 41% | 89 |
| az.Ololobot 0.2.4 | 26 | 37% | 128 |
| winamp32.micro.MicroMacro 1.0 | 4 | 6% | 20 |
| gimp.GimpBot 0.1 | 4 | 6% | 16 |
| stelo.SoRobotNanoMelee 1.2 | 4 | 6% | 8 |
| apollokidd.ApolloKidd 0.9 | 3 | 4% | 13 |
| dcs.Eater_of_Worlds 1.1.3-A | 0 | 0% | 5 |
| whitesquare.robots.SkynetAdvanced 1.1 | 0 | 0% | 1 |

Posture (Hadur's M records, 264 rounds): 203824 melee ticks, 123949 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 41 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 41 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 1.

Targeting waves (264 rounds): 58633 sent, 52831 reached their opponent, 9404 virtual hits (17.8% of those reached).

## Melee bench: F40

hadur117.Hadur 3.26tj against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 361 over 8 battles (45.1 per battle, most in one battle 61). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.8 | 92.0 | 203 / 280 | 1.72 | 21.1% | 46256 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26tj | 1.0 | 21.1% | 203 |
| kawigi.mini.Coriantumr 1.1 | 2.1 | 14.6% | 30 |
| kano.gamma.KanoGamma 1.8 | 3.1 | 12.7% | 17 |
| mz.AntiGrav 1.0 | 3.9 | 11.6% | 11 |
| Polkwane.SmashMelee 1.0 | 4.9 | 10.5% | 8 |
| alpha.BlackIce 1.0 | 6.0 | 9.0% | 4 |
| stelo.Randomness 1.0 | 7.0 | 7.8% | 7 |
| amk.superstrike.SuperStrike 0.3 | 8.0 | 6.1% | 0 |
| testantiswapgun.AntiSwap 1.0 | 9.3 | 3.8% | 0 |
| sample.Corners 1.0 | 9.8 | 2.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.9 | 93.0 | 25 / 35 | 5725 |
| 2 | 1 | 71.3 | 90.8 | 26 / 35 | 5734 |
| 3 | 1 | 71.9 | 93.7 | 26 / 35 | 5468 |
| 4 | 1 | 71.8 | 93.3 | 25 / 35 | 5666 |
| 5 | 1 | 72.3 | 92.1 | 25 / 35 | 6138 |
| 6 | 1 | 71.4 | 90.5 | 24 / 35 | 5658 |
| 7 | 1 | 71.3 | 89.2 | 25 / 35 | 5909 |
| 8 | 1 | 72.7 | 93.7 | 27 / 35 | 5958 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kawigi.mini.Coriantumr 1.1 | 96 | 89% |
| kano.gamma.KanoGamma 1.8 | 57 | 89% |
| mz.AntiGrav 1.0 | 30 | 93% |
| Polkwane.SmashMelee 1.0 | 29 | 93% |
| stelo.Randomness 1.0 | 6 | 100% |
| alpha.BlackIce 1.0 | 3 | 67% |
| amk.superstrike.SuperStrike 0.3 | 3 | 100% |
| testantiswapgun.AntiSwap 1.0 | 1 | 100% |

Hadur died in 77 of 280 rounds, at a mean tick of 893. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kawigi.mini.Coriantumr 1.1 | 31 | 40% | 95 |
| mz.AntiGrav 1.0 | 15 | 19% | 32 |
| kano.gamma.KanoGamma 1.8 | 12 | 16% | 75 |
| Polkwane.SmashMelee 1.0 | 10 | 13% | 39 |
| stelo.Randomness 1.0 | 4 | 5% | 21 |
| alpha.BlackIce 1.0 | 4 | 5% | 6 |
| amk.superstrike.SuperStrike 0.3 | 1 | 1% | 5 |
| sample.Corners 1.0 | 0 | 0% | 7 |

Posture (Hadur's M records, 264 rounds): 198229 melee ticks, 61918 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 386 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 211 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 1.

Targeting waves (264 rounds): 62780 sent, 56134 reached their opponent, 11065 virtual hits (19.7% of those reached).

## Melee bench: F41

hadur117.Hadur 3.26tj against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 213 over 8 battles (26.6 per battle, most in one battle 36). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.1 | 90.6 | 173 / 280 | 1.85 | 19.5% | 38739 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26tj | 1.0 | 19.5% | 173 |
| eem.EvBotNG v12.8 | 2.0 | 16.0% | 75 |
| ary.Swarm 1.1 | 3.5 | 12.8% | 9 |
| lessonz.robocode.Oz 0.5.0 | 3.8 | 12.2% | 14 |
| simonton.nano.MeleeSeed 1.8 | 4.9 | 10.9% | 9 |
| shrub.Silver v048 | 6.1 | 8.8% | 1 |
| zyx.nano.Ant 1.1 | 6.8 | 7.6% | 0 |
| stelo.Mirror 1.1 | 8.5 | 5.1% | 0 |
| jsal.Jsalbot 1.0 | 8.5 | 5.0% | 0 |
| acogdev.alpha 0.2 | 10.0 | 2.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.9 | 92.4 | 24 / 35 | 4946 |
| 2 | 1 | 71.4 | 95.2 | 26 / 35 | 4973 |
| 3 | 1 | 69.6 | 87.9 | 23 / 35 | 4693 |
| 4 | 1 | 69.7 | 86.7 | 19 / 35 | 5096 |
| 5 | 1 | 70.7 | 93.3 | 22 / 35 | 4883 |
| 6 | 1 | 70.9 | 92.7 | 25 / 35 | 4931 |
| 7 | 1 | 69.7 | 90.2 | 22 / 35 | 4585 |
| 8 | 1 | 67.8 | 86.0 | 12 / 35 | 4632 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.EvBotNG v12.8 | 107 | 78% |
| lessonz.robocode.Oz 0.5.0 | 43 | 93% |
| ary.Swarm 1.1 | 40 | 88% |
| simonton.nano.MeleeSeed 1.8 | 14 | 86% |
| shrub.Silver v048 | 3 | 67% |
| zyx.nano.Ant 1.1 | 1 | 100% |

Hadur died in 108 of 280 rounds, at a mean tick of 949. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.EvBotNG v12.8 | 50 | 46% | 134 |
| ary.Swarm 1.1 | 20 | 19% | 50 |
| lessonz.robocode.Oz 0.5.0 | 19 | 18% | 48 |
| simonton.nano.MeleeSeed 1.8 | 10 | 9% | 27 |
| shrub.Silver v048 | 7 | 6% | 11 |
| stelo.Mirror 1.1 | 1 | 1% | 3 |
| zyx.nano.Ant 1.1 | 0 | 0% | 2 |
| jsal.Jsalbot 1.0 | 0 | 0% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 265 rounds): 201863 melee ticks, 110927 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 74 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 74 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 64435 sent, 57868 reached their opponent, 8611 virtual hits (14.9% of those reached).

## Melee bench: F42

hadur117.Hadur 3.26tj against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 312 over 8 battles (39.0 per battle, most in one battle 48). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.7 | 93.8 | 205 / 280 | 1.56 | 21.1% | 49434 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26tj | 1.0 | 21.1% | 205 |
| wompi.Wallaby 5.1 | 2.4 | 14.6% | 37 |
| maribo.mini.MiniQuester 0.1 | 3.3 | 13.1% | 10 |
| ara.Shera 0.88 | 3.4 | 12.9% | 28 |
| amz.NanoClone 1.41 | 5.0 | 8.9% | 1 |
| dsw.StaticD 1.0 | 6.5 | 6.8% | 0 |
| maribo.IotaCT 1.1 | 7.1 | 6.3% | 0 |
| stelo.MirrorMicro 1.0 | 7.5 | 6.1% | 1 |
| mme.NikeEnhanced 2.0 | 9.3 | 5.3% | 0 |
| de.simpleworks.robocode.bots.swiBot 1.1 | 9.6 | 4.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.2 | 92.7 | 24 / 35 | 5926 |
| 2 | 1 | 71.6 | 94.3 | 25 / 35 | 5962 |
| 3 | 1 | 72.2 | 93.3 | 26 / 35 | 6357 |
| 4 | 1 | 71.0 | 92.1 | 23 / 35 | 6101 |
| 5 | 1 | 71.2 | 93.3 | 24 / 35 | 6120 |
| 6 | 1 | 71.8 | 94.6 | 27 / 35 | 6140 |
| 7 | 1 | 72.5 | 95.9 | 29 / 35 | 6470 |
| 8 | 1 | 71.8 | 94.0 | 27 / 35 | 6358 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| wompi.Wallaby 5.1 | 109 | 91% |
| maribo.mini.MiniQuester 0.1 | 72 | 94% |
| ara.Shera 0.88 | 42 | 67% |
| amz.NanoClone 1.41 | 4 | 100% |
| dsw.StaticD 1.0 | 4 | 100% |
| de.simpleworks.robocode.bots.swiBot 1.1 | 1 | 100% |

Hadur died in 76 of 280 rounds, at a mean tick of 991. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| ara.Shera 0.88 | 35 | 46% | 74 |
| wompi.Wallaby 5.1 | 21 | 28% | 98 |
| maribo.mini.MiniQuester 0.1 | 14 | 18% | 83 |
| amz.NanoClone 1.41 | 3 | 4% | 7 |
| dsw.StaticD 1.0 | 2 | 3% | 12 |
| maribo.IotaCT 1.1 | 0 | 0% | 2 |
| de.simpleworks.robocode.bots.swiBot 1.1 | 0 | 0% | 2 |
| stelo.MirrorMicro 1.0 | 0 | 0% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 266 rounds): 216614 melee ticks, 72439 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 79 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 79 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 4.

Targeting waves (266 rounds): 66451 sent, 60027 reached their opponent, 11308 virtual hits (18.8% of those reached).

## Melee bench: F43

hadur117.Hadur 3.26tj against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 221 over 8 battles (27.6 per battle, most in one battle 33). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.6 | 82.7 | 74 / 280 | 2.55 | 16.9% | 35848 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| jk.melee.Neuromancer 7.12 | 1.0 | 20.2% | 171 |
| hadur117.Hadur 3.26tj | 2.0 | 16.9% | 74 |
| brainfade.melee.Dusk 0.44 | 3.3 | 12.7% | 27 |
| dummy.micro.Sparrow 2.5 | 4.3 | 11.5% | 4 |
| wcsv.melee.EngineerMelee 0.1 | 4.5 | 10.9% | 6 |
| Krabb.akim2.Akim2 1.1b | 6.0 | 9.3% | 1 |
| jab.DiamondStealer 5 | 7.4 | 7.4% | 0 |
| mz.NanoGod 2.02 | 7.6 | 7.2% | 0 |
| cvt.Firsty 1.0 | 9.0 | 3.6% | 0 |
| sample.SittingDuck 1.0 | 10.0 | 0.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 67.7 | 85.1 | 7 / 35 | 4482 |
| 2 | 2 | 67.9 | 82.5 | 12 / 35 | 4438 |
| 3 | 2 | 68.4 | 85.1 | 9 / 35 | 4695 |
| 4 | 2 | 67.1 | 81.3 | 10 / 35 | 4288 |
| 5 | 2 | 67.5 | 83.2 | 8 / 35 | 4401 |
| 6 | 2 | 66.6 | 81.3 | 8 / 35 | 4307 |
| 7 | 2 | 66.5 | 79.7 | 8 / 35 | 4251 |
| 8 | 2 | 68.9 | 83.8 | 12 / 35 | 4986 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| jk.melee.Neuromancer 7.12 | 118 | 33% |
| brainfade.melee.Dusk 0.44 | 30 | 70% |
| dummy.micro.Sparrow 2.5 | 8 | 88% |
| wcsv.melee.EngineerMelee 0.1 | 7 | 71% |
| Krabb.akim2.Akim2 1.1b | 1 | 100% |
| jab.DiamondStealer 5 | 1 | 100% |

Hadur died in 208 of 280 rounds, at a mean tick of 1535. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| jk.melee.Neuromancer 7.12 | 129 | 62% | 168 |
| brainfade.melee.Dusk 0.44 | 28 | 13% | 48 |
| dummy.micro.Sparrow 2.5 | 19 | 9% | 26 |
| wcsv.melee.EngineerMelee 0.1 | 14 | 7% | 19 |
| mz.NanoGod 2.02 | 9 | 4% | 9 |
| jab.DiamondStealer 5 | 4 | 2% | 5 |
| Krabb.akim2.Akim2 1.1b | 2 | 1% | 4 |
| cvt.Firsty 1.0 | 1 | 0% | 1 |
2 death(s) with no robot to name.

Posture (Hadur's M records, 267 rounds): 206004 melee ticks, 221480 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 39 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 39 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 1.

Targeting waves (267 rounds): 63630 sent, 56950 reached their opponent, 8772 virtual hits (15.4% of those reached).

## Melee bench: F44

hadur117.Hadur 3.26tj against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 289 over 8 battles (36.1 per battle, most in one battle 44). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.5 | 94.4 | 222 / 280 | 1.50 | 21.9% | 50623 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26tj | 1.0 | 21.9% | 222 |
| stelo.Liblix 0.3.1 | 2.4 | 14.6% | 29 |
| tzu.TheArtOfWar 1.2 | 2.6 | 14.0% | 18 |
| jwirde.Gort 2.0 | 4.3 | 9.5% | 4 |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 4.8 | 9.4% | 2 |
| disan.Chair 2.2.0 | 6.5 | 7.6% | 3 |
| wompi.Quokka 1.6 | 7.3 | 7.1% | 2 |
| stf.PanzerGeneral 0.1 | 7.4 | 6.7% | 0 |
| sample.Crazy 1.0 | 9.4 | 4.7% | 0 |
| amk.jointstrike.JointStrike 0.2 | 9.5 | 4.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.7 | 92.1 | 25 / 35 | 5994 |
| 2 | 1 | 73.2 | 97.1 | 29 / 35 | 6575 |
| 3 | 1 | 72.3 | 94.3 | 29 / 35 | 6217 |
| 4 | 1 | 72.4 | 94.9 | 27 / 35 | 6189 |
| 5 | 1 | 73.8 | 98.1 | 31 / 35 | 6693 |
| 6 | 1 | 71.0 | 87.9 | 25 / 35 | 6086 |
| 7 | 1 | 74.1 | 98.1 | 31 / 35 | 7131 |
| 8 | 1 | 71.5 | 93.0 | 25 / 35 | 5738 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| stelo.Liblix 0.3.1 | 109 | 89% |
| tzu.TheArtOfWar 1.2 | 91 | 92% |
| jwirde.Gort 2.0 | 18 | 89% |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 13 | 92% |
| disan.Chair 2.2.0 | 7 | 86% |
| stf.PanzerGeneral 0.1 | 3 | 100% |
| wompi.Quokka 1.6 | 2 | 100% |
| amk.jointstrike.JointStrike 0.2 | 1 | 100% |
| sample.Crazy 1.0 | 1 | 100% |

Hadur died in 58 of 280 rounds, at a mean tick of 890. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| stelo.Liblix 0.3.1 | 23 | 40% | 120 |
| tzu.TheArtOfWar 1.2 | 17 | 29% | 78 |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 7 | 12% | 25 |
| jwirde.Gort 2.0 | 4 | 7% | 34 |
| wompi.Quokka 1.6 | 3 | 5% | 8 |
| stf.PanzerGeneral 0.1 | 2 | 3% | 8 |
| disan.Chair 2.2.0 | 1 | 2% | 5 |
| amk.jointstrike.JointStrike 0.2 | 1 | 2% | 2 |

Posture (Hadur's M records, 265 rounds): 200039 melee ticks, 73989 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 32 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 32 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 66558 sent, 60127 reached their opponent, 11979 virtual hits (19.9% of those reached).

## Melee bench: F45

hadur117.Hadur 3.26tj against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 299 over 8 battles (37.4 per battle, most in one battle 51). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.1 | 91.7 | 175 / 280 | 1.75 | 20.9% | 47204 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26tj | 1.0 | 20.9% | 175 |
| jje.BagPuss 1.2 | 2.3 | 12.7% | 13 |
| eem.IWillFireNoBullet v2.8 | 3.3 | 11.3% | 77 |
| myl.nano.Graviton 1.10 | 4.0 | 10.8% | 5 |
| sul.Lunar 1.1 | 4.6 | 10.1% | 5 |
| pez.mini.ChironexFleckeri 0.5 | 6.6 | 8.4% | 5 |
| hvilela.HVilela 0.9 | 7.0 | 8.2% | 0 |
| fm.claire 1.7 | 7.3 | 8.2% | 0 |
| wit.Deep7 2.0 | 9.0 | 5.4% | 2 |
| abud.ThirdRobo 1.0 | 10.0 | 3.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.6 | 89.8 | 17 / 35 | 6030 |
| 2 | 1 | 70.9 | 92.4 | 21 / 35 | 5844 |
| 3 | 1 | 71.6 | 93.0 | 22 / 35 | 6311 |
| 4 | 1 | 70.7 | 91.1 | 20 / 35 | 5697 |
| 5 | 1 | 71.4 | 91.4 | 26 / 35 | 5878 |
| 6 | 1 | 70.9 | 91.1 | 25 / 35 | 5425 |
| 7 | 1 | 70.8 | 91.4 | 20 / 35 | 5952 |
| 8 | 1 | 71.7 | 93.3 | 24 / 35 | 6067 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.IWillFireNoBullet v2.8 | 99 | 52% |
| jje.BagPuss 1.2 | 55 | 84% |
| myl.nano.Graviton 1.10 | 24 | 96% |
| sul.Lunar 1.1 | 24 | 92% |
| pez.mini.ChironexFleckeri 0.5 | 22 | 91% |
| wit.Deep7 2.0 | 9 | 100% |
| fm.claire 1.7 | 3 | 100% |
| hvilela.HVilela 0.9 | 1 | 100% |

Hadur died in 106 of 280 rounds, at a mean tick of 1540. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.IWillFireNoBullet v2.8 | 50 | 47% | 0 |
| jje.BagPuss 1.2 | 27 | 25% | 97 |
| myl.nano.Graviton 1.10 | 12 | 11% | 47 |
| sul.Lunar 1.1 | 7 | 7% | 56 |
| pez.mini.ChironexFleckeri 0.5 | 4 | 4% | 33 |
| fm.claire 1.7 | 2 | 2% | 16 |
| hvilela.HVilela 0.9 | 2 | 2% | 14 |
| wit.Deep7 2.0 | 1 | 1% | 8 |
| abud.ThirdRobo 1.0 | 0 | 0% | 6 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 265 rounds): 234333 melee ticks, 129308 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 86 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 86 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 1.

Targeting waves (265 rounds): 74508 sent, 68016 reached their opponent, 9659 virtual hits (14.2% of those reached).

## Melee bench: F46

hadur117.Hadur 3.26tj against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 192 over 8 battles (24.0 per battle, most in one battle 33). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.5 | 85.9 | 115 / 280 | 2.27 | 17.5% | 36272 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26tj | 1.4 | 17.5% | 115 |
| kc.mini.Mirage 0.2 | 2.1 | 16.6% | 60 |
| rsalesc.melee.Medina 0.4.5 | 2.5 | 16.4% | 93 |
| cx.Princess 1.0 | 4.6 | 10.1% | 12 |
| mz.MicroSheep 1.0 | 4.9 | 9.7% | 0 |
| sadoner.killer 0.2 | 5.6 | 9.2% | 0 |
| arthord.NanoSatanMelee Beta | 6.9 | 7.4% | 0 |
| jeremyreeder.collective.Prophet 5 | 8.1 | 5.5% | 0 |
| kurios.DOSexe .9a | 8.9 | 4.9% | 0 |
| mbro.Detektor3 0.1.1 | 10.0 | 2.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 67.2 | 86.0 | 17 / 35 | 4371 |
| 2 | 2 | 66.7 | 83.5 | 13 / 35 | 4402 |
| 3 | 1 | 69.2 | 89.5 | 18 / 35 | 4784 |
| 4 | 1 | 66.7 | 85.4 | 12 / 35 | 4305 |
| 5 | 2 | 66.8 | 82.9 | 14 / 35 | 4356 |
| 6 | 1 | 67.9 | 85.7 | 14 / 35 | 4711 |
| 7 | 2 | 66.8 | 83.8 | 11 / 35 | 4583 |
| 8 | 1 | 69.0 | 90.2 | 16 / 35 | 4760 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kc.mini.Mirage 0.2 | 97 | 73% |
| rsalesc.melee.Medina 0.4.5 | 53 | 51% |
| cx.Princess 1.0 | 14 | 71% |
| mz.MicroSheep 1.0 | 5 | 100% |
| arthord.NanoSatanMelee Beta | 2 | 100% |

Hadur died in 165 of 280 rounds, at a mean tick of 985. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kc.mini.Mirage 0.2 | 67 | 41% | 130 |
| rsalesc.melee.Medina 0.4.5 | 57 | 35% | 88 |
| cx.Princess 1.0 | 12 | 7% | 19 |
| sadoner.killer 0.2 | 12 | 7% | 13 |
| mz.MicroSheep 1.0 | 10 | 6% | 20 |
| arthord.NanoSatanMelee Beta | 4 | 2% | 7 |
| jeremyreeder.collective.Prophet 5 | 2 | 1% | 2 |
| kurios.DOSexe .9a | 1 | 1% | 1 |

Posture (Hadur's M records, 268 rounds): 200041 melee ticks, 91140 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 34 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (268 rounds): longest scan gap while four or more were alive 34 ticks (268 rounds over 8); rounds whose longest gap at any count was over 8: 268; robots dropped as dead without a death event: 1.

Targeting waves (268 rounds): 58002 sent, 51293 reached their opponent, 7233 virtual hits (14.1% of those reached).

