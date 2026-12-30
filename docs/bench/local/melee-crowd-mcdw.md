# Bench suite: melee-census-317.txt

## Melee bench: F01

hadur117.Hadur 3.27mcdw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 2292 over 8 battles (286.5 per battle, most in one battle 326). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.7 | 91.6 | 176 / 280 | 1.76 | 20.0% | 49415 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mcdw | 1.0 | 20.0% | 176 |
| voidious.Diamond 1.8.28 | 2.0 | 17.8% | 85 |
| sgp.JollyNinja 3.53 | 3.8 | 11.2% | 17 |
| simonton.nano.WeekendObsession_Melee 1.0 | 3.9 | 10.8% | 4 |
| mz.MicroGodMelee 1 | 5.1 | 9.9% | 1 |
| lorneswork.Predator 1.0 | 5.3 | 9.7% | 2 |
| adt.Ar2 1.0 | 7.0 | 7.6% | 0 |
| kawigi.sbf.FloodSonnet 0.9 | 8.3 | 5.4% | 0 |
| skm.butterfly 1.0 | 8.8 | 4.7% | 0 |
| mym.EdgeStalker 1.0 | 10.0 | 2.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.1 | 89.8 | 19 / 35 | 6076 |
| 2 | 1 | 70.8 | 93.3 | 21 / 35 | 6171 |
| 3 | 1 | 70.1 | 88.9 | 21 / 35 | 6126 |
| 4 | 1 | 71.1 | 91.1 | 23 / 35 | 6463 |
| 5 | 1 | 71.7 | 94.0 | 23 / 35 | 6496 |
| 6 | 1 | 70.7 | 92.4 | 22 / 35 | 5954 |
| 7 | 1 | 71.0 | 92.7 | 24 / 35 | 6243 |
| 8 | 1 | 70.2 | 90.5 | 23 / 35 | 5886 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| voidious.Diamond 1.8.28 | 175 | 71% |
| sgp.JollyNinja 3.53 | 27 | 59% |
| mz.MicroGodMelee 1 | 13 | 100% |
| simonton.nano.WeekendObsession_Melee 1.0 | 12 | 83% |
| lorneswork.Predator 1.0 | 10 | 90% |
| adt.Ar2 1.0 | 2 | 100% |
| kawigi.sbf.FloodSonnet 0.9 | 1 | 100% |

Hadur died in 109 of 280 rounds, at a mean tick of 1427. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| voidious.Diamond 1.8.28 | 54 | 50% | 183 |
| sgp.JollyNinja 3.53 | 21 | 19% | 31 |
| simonton.nano.WeekendObsession_Melee 1.0 | 14 | 13% | 25 |
| lorneswork.Predator 1.0 | 9 | 8% | 15 |
| mz.MicroGodMelee 1 | 4 | 4% | 16 |
| adt.Ar2 1.0 | 1 | 1% | 4 |
| skm.butterfly 1.0 | 1 | 1% | 2 |
| kawigi.sbf.FloodSonnet 0.9 | 0 | 0% | 1 |
| mym.EdgeStalker 1.0 | 0 | 0% | 1 |
5 death(s) with no robot to name.

Posture (Hadur's M records, 265 rounds): 177119 melee ticks, 341676 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 561 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 119 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 10.

Targeting waves (265 rounds): 54767 sent, 48501 reached their opponent, 9536 virtual hits (19.7% of those reached).

## Melee bench: F02

hadur117.Hadur 3.27mcdw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 3378 over 8 battles (422.3 per battle, most in one battle 469). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.3 | 89.7 | 180 / 280 | 1.93 | 20.8% | 50709 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mcdw | 1.0 | 20.8% | 180 |
| pulsar.PulsarMax 0.8.9 | 2.3 | 14.0% | 49 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 2.9 | 13.4% | 24 |
| lrem.micro.SpikeSoldier 0.4 | 4.1 | 11.4% | 5 |
| com.cohesiva.robocode.ManOwaR 1.0 | 4.8 | 10.1% | 11 |
| fnc.bandit.Bandit 5.2.0 | 6.6 | 7.9% | 2 |
| Noran.BitchingElk 0.054 | 7.1 | 7.6% | 3 |
| sch.Simone 0.3d | 7.3 | 7.4% | 5 |
| stelo.PatternRobot 1.0 | 9.1 | 4.2% | 2 |
| fullsail.SweetTea 1.1 | 9.9 | 3.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.0 | 91.7 | 22 / 35 | 6409 |
| 2 | 1 | 71.7 | 89.5 | 24 / 35 | 6681 |
| 3 | 1 | 71.0 | 88.6 | 19 / 35 | 6209 |
| 4 | 1 | 71.2 | 87.6 | 24 / 35 | 6324 |
| 5 | 1 | 71.1 | 87.0 | 22 / 35 | 6481 |
| 6 | 1 | 72.2 | 96.2 | 25 / 35 | 6280 |
| 7 | 1 | 69.9 | 86.3 | 21 / 35 | 5876 |
| 8 | 1 | 71.6 | 90.8 | 23 / 35 | 6449 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| pulsar.PulsarMax 0.8.9 | 77 | 68% |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 56 | 86% |
| com.cohesiva.robocode.ManOwaR 1.0 | 28 | 86% |
| lrem.micro.SpikeSoldier 0.4 | 21 | 95% |
| sch.Simone 0.3d | 17 | 100% |
| Noran.BitchingElk 0.054 | 14 | 100% |
| stelo.PatternRobot 1.0 | 2 | 100% |
| fnc.bandit.Bandit 5.2.0 | 2 | 100% |

Hadur died in 101 of 280 rounds, at a mean tick of 905. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pulsar.PulsarMax 0.8.9 | 41 | 41% | 90 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 25 | 25% | 81 |
| lrem.micro.SpikeSoldier 0.4 | 13 | 13% | 29 |
| com.cohesiva.robocode.ManOwaR 1.0 | 8 | 8% | 30 |
| sch.Simone 0.3d | 4 | 4% | 19 |
| Noran.BitchingElk 0.054 | 4 | 4% | 19 |
| fnc.bandit.Bandit 5.2.0 | 4 | 4% | 9 |
| stelo.PatternRobot 1.0 | 1 | 1% | 2 |
| fullsail.SweetTea 1.1 | 1 | 1% | 1 |

Posture (Hadur's M records, 265 rounds): 216067 melee ticks, 62638 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 876 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 424 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 12.

Targeting waves (265 rounds): 71244 sent, 65380 reached their opponent, 11255 virtual hits (17.2% of those reached).

## Melee bench: F03

hadur117.Hadur 3.27mcdw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 1436 over 8 battles (179.5 per battle, most in one battle 214). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.7 | 96.9 | 257 / 280 | 1.28 | 23.1% | 62541 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mcdw | 1.0 | 23.1% | 257 |
| radnor.DoctorBob 1.42 | 2.4 | 13.6% | 9 |
| kawigi.nano.Lib 1.0 | 3.3 | 12.4% | 7 |
| vuen.Cake 2.51 | 3.4 | 12.4% | 7 |
| urdos.URDOS 1.3 | 5.1 | 8.3% | 0 |
| adt.Ar1 2.1 | 6.0 | 7.8% | 0 |
| oa.weak.FlyMk1 0.1 | 6.9 | 6.9% | 0 |
| ghent.ArthurPanzergon 1.0.0 | 8.1 | 5.5% | 0 |
| de.simpleworks.robocode.bots.swiBot 1.0 | 9.3 | 5.2% | 0 |
| bwbaugh.nano.Tirunculus 0.0.0a | 9.6 | 4.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.7 | 96.5 | 31 / 35 | 7991 |
| 2 | 1 | 74.3 | 97.5 | 32 / 35 | 8194 |
| 3 | 1 | 73.9 | 97.5 | 32 / 35 | 7991 |
| 4 | 1 | 74.1 | 99.0 | 32 / 35 | 7872 |
| 5 | 1 | 73.6 | 96.5 | 32 / 35 | 7734 |
| 6 | 1 | 72.8 | 94.0 | 32 / 35 | 7331 |
| 7 | 1 | 73.3 | 96.2 | 32 / 35 | 7596 |
| 8 | 1 | 74.1 | 98.4 | 34 / 35 | 7832 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| vuen.Cake 2.51 | 114 | 96% |
| radnor.DoctorBob 1.42 | 85 | 99% |
| kawigi.nano.Lib 1.0 | 54 | 96% |
| oa.weak.FlyMk1 0.1 | 8 | 100% |
| adt.Ar1 2.1 | 2 | 100% |
| de.simpleworks.robocode.bots.swiBot 1.0 | 1 | 100% |
| urdos.URDOS 1.3 | 1 | 100% |

Hadur died in 23 of 280 rounds, at a mean tick of 659. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| radnor.DoctorBob 1.42 | 7 | 30% | 86 |
| vuen.Cake 2.51 | 5 | 22% | 113 |
| kawigi.nano.Lib 1.0 | 4 | 17% | 44 |
| bwbaugh.nano.Tirunculus 0.0.0a | 4 | 17% | 5 |
| urdos.URDOS 1.3 | 2 | 9% | 3 |
| adt.Ar1 2.1 | 1 | 4% | 3 |
| oa.weak.FlyMk1 0.1 | 0 | 0% | 10 |
| de.simpleworks.robocode.bots.swiBot 1.0 | 0 | 0% | 8 |
| ghent.ArthurPanzergon 1.0.0 | 0 | 0% | 6 |

Posture (Hadur's M records, 264 rounds): 162222 melee ticks, 53179 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 55 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 55 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 4.

Targeting waves (264 rounds): 47041 sent, 40856 reached their opponent, 11472 virtual hits (28.1% of those reached).

## Melee bench: F04

hadur117.Hadur 3.27mcdw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 2652 over 8 battles (331.5 per battle, most in one battle 381). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.4 | 90.4 | 109 / 280 | 1.86 | 20.2% | 56456 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.3 | 20.9% | 158 |
| hadur117.Hadur 3.27mcdw | 1.8 | 20.2% | 109 |
| apc.LeeroyJenkins2 1.0 | 3.0 | 13.2% | 10 |
| TNT.TNT 0.99.1 | 4.0 | 10.6% | 3 |
| josago.Jorgito 0.16 | 5.0 | 8.4% | 0 |
| css.Delitioner 0.11 | 6.3 | 7.1% | 0 |
| tj.zombie1n 1.0.1 | 6.8 | 6.6% | 0 |
| rampancy.Durandal 2.1d | 8.0 | 5.2% | 0 |
| sp.Nanos.Ember 1.1 | 9.5 | 3.8% | 0 |
| spin.Bugstard 0.012b | 9.5 | 3.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.6 | 91.7 | 17 / 35 | 7529 |
| 2 | 2 | 70.5 | 87.9 | 13 / 35 | 6669 |
| 3 | 1 | 72.1 | 93.0 | 15 / 35 | 7129 |
| 4 | 2 | 71.2 | 90.2 | 15 / 35 | 6736 |
| 5 | 2 | 71.6 | 89.8 | 11 / 35 | 7531 |
| 6 | 2 | 70.8 | 88.6 | 10 / 35 | 7010 |
| 7 | 2 | 71.3 | 90.8 | 15 / 35 | 6749 |
| 8 | 2 | 71.4 | 91.1 | 13 / 35 | 7103 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 193 | 36% |
| TNT.TNT 0.99.1 | 21 | 86% |
| apc.LeeroyJenkins2 1.0 | 20 | 80% |
| css.Delitioner 0.11 | 4 | 100% |
| tj.zombie1n 1.0.1 | 1 | 100% |
| josago.Jorgito 0.16 | 1 | 100% |

Hadur died in 171 of 280 rounds, at a mean tick of 2471. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 141 | 82% | 212 |
| apc.LeeroyJenkins2 1.0 | 18 | 11% | 35 |
| TNT.TNT 0.99.1 | 5 | 3% | 20 |
| josago.Jorgito 0.16 | 3 | 2% | 4 |
| tj.zombie1n 1.0.1 | 3 | 2% | 3 |
| css.Delitioner 0.11 | 1 | 1% | 5 |
| sp.Nanos.Ember 1.1 | 0 | 0% | 1 |

Posture (Hadur's M records, 265 rounds): 235822 melee ticks, 438224 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 547 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 305 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 6.

Targeting waves (265 rounds): 68958 sent, 62958 reached their opponent, 9798 virtual hits (15.6% of those reached).

## Melee bench: F05

hadur117.Hadur 3.27mcdw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 2288 over 8 battles (286.0 per battle, most in one battle 320). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.1 | 82.2 | 84 / 280 | 2.60 | 17.1% | 39582 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mcdw | 1.6 | 17.1% | 84 |
| cb.fire.Firestarter 2.0f | 2.0 | 17.0% | 108 |
| justin.DemonicRage 3.4 | 2.4 | 16.5% | 68 |
| wompi.Numbat 2.1 | 4.0 | 12.7% | 16 |
| ms.Ares 0.19 | 5.1 | 9.5% | 1 |
| axeBots.HataMoto 3.09 | 5.9 | 8.7% | 3 |
| supersample.SuperBoxBot 1.0 | 7.3 | 5.7% | 0 |
| davidalves.net.DuelistMicroMelee 1.4 | 8.0 | 5.1% | 0 |
| GarmBox.Oranges 1.0 | 9.0 | 4.1% | 0 |
| Queens_teamrobot.UltraRazor 1.0 | 9.8 | 3.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.1 | 83.8 | 13 / 35 | 5155 |
| 2 | 3 | 66.0 | 80.0 | 10 / 35 | 4702 |
| 3 | 2 | 66.8 | 81.0 | 6 / 35 | 5077 |
| 4 | 1 | 67.2 | 82.5 | 12 / 35 | 5013 |
| 5 | 1 | 68.8 | 86.0 | 14 / 35 | 5224 |
| 6 | 3 | 65.9 | 78.7 | 9 / 35 | 4535 |
| 7 | 1 | 68.2 | 83.8 | 11 / 35 | 5202 |
| 8 | 1 | 66.1 | 81.6 | 9 / 35 | 4674 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| justin.DemonicRage 3.4 | 71 | 62% |
| cb.fire.Firestarter 2.0f | 57 | 32% |
| wompi.Numbat 2.1 | 25 | 76% |
| axeBots.HataMoto 3.09 | 4 | 50% |
| ms.Ares 0.19 | 1 | 100% |

Hadur died in 196 of 280 rounds, at a mean tick of 1132. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| cb.fire.Firestarter 2.0f | 75 | 38% | 96 |
| justin.DemonicRage 3.4 | 60 | 31% | 103 |
| wompi.Numbat 2.1 | 32 | 16% | 44 |
| axeBots.HataMoto 3.09 | 14 | 7% | 16 |
| ms.Ares 0.19 | 12 | 6% | 13 |
| supersample.SuperBoxBot 1.0 | 2 | 1% | 5 |
| davidalves.net.DuelistMicroMelee 1.4 | 1 | 1% | 1 |
| GarmBox.Oranges 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 265 rounds): 200256 melee ticks, 123294 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 74 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 74 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 4.

Targeting waves (265 rounds): 57941 sent, 51684 reached their opponent, 8578 virtual hits (16.6% of those reached).

## Melee bench: F06

hadur117.Hadur 3.27mcdw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 1465 over 8 battles (183.1 per battle, most in one battle 225). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.8 | 93.4 | 220 / 280 | 1.60 | 21.9% | 53584 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mcdw | 1.0 | 21.9% | 220 |
| jekl.StoneGhost 0.7 | 2.0 | 14.8% | 24 |
| origin.SleepSiphon 1.7b | 3.1 | 12.8% | 23 |
| pe.minimelee.SandboxMiniMelee 1.1 | 3.9 | 11.9% | 9 |
| mld.Wisdom 1.0 | 5.1 | 9.9% | 1 |
| gg.Wolverine 2.0 | 6.1 | 8.4% | 0 |
| ers.nano.hawk.HawkLA 3.0m | 7.3 | 6.5% | 2 |
| DBall.NUKE 0.1 | 7.5 | 6.2% | 1 |
| spinnercat.Omen 1.0 | 9.0 | 5.3% | 0 |
| sample.Fire 1.0 | 10.0 | 2.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.9 | 94.3 | 27 / 35 | 6658 |
| 2 | 1 | 71.3 | 89.8 | 25 / 35 | 6102 |
| 3 | 1 | 73.4 | 94.6 | 29 / 35 | 7013 |
| 4 | 1 | 74.2 | 97.8 | 31 / 35 | 7160 |
| 5 | 1 | 72.8 | 93.3 | 26 / 35 | 6710 |
| 6 | 1 | 72.3 | 90.5 | 28 / 35 | 6434 |
| 7 | 1 | 73.1 | 94.0 | 28 / 35 | 6775 |
| 8 | 1 | 72.6 | 92.7 | 26 / 35 | 6732 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| jekl.StoneGhost 0.7 | 107 | 94% |
| origin.SleepSiphon 1.7b | 85 | 94% |
| pe.minimelee.SandboxMiniMelee 1.1 | 27 | 93% |
| mld.Wisdom 1.0 | 7 | 100% |
| gg.Wolverine 2.0 | 5 | 100% |
| ers.nano.hawk.HawkLA 3.0m | 3 | 67% |

Hadur died in 60 of 280 rounds, at a mean tick of 748. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| origin.SleepSiphon 1.7b | 18 | 30% | 99 |
| jekl.StoneGhost 0.7 | 17 | 28% | 88 |
| pe.minimelee.SandboxMiniMelee 1.1 | 8 | 13% | 34 |
| mld.Wisdom 1.0 | 8 | 13% | 25 |
| gg.Wolverine 2.0 | 5 | 8% | 13 |
| ers.nano.hawk.HawkLA 3.0m | 3 | 5% | 12 |
| DBall.NUKE 0.1 | 1 | 2% | 4 |
| spinnercat.Omen 1.0 | 0 | 0% | 3 |
| sample.Fire 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 265 rounds): 181127 melee ticks, 58036 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 42 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 42 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 5.

Targeting waves (265 rounds): 54262 sent, 48139 reached their opponent, 11018 virtual hits (22.9% of those reached).

## Melee bench: F07

hadur117.Hadur 3.27mcdw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 1797 over 8 battles (224.6 per battle, most in one battle 232). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.2 | 95.4 | 205 / 280 | 1.41 | 22.6% | 61193 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mcdw | 1.0 | 22.6% | 205 |
| rsalesc.melee.Monk 0.3.6c | 2.4 | 16.2% | 33 |
| rtk.Tachikoma 1.0 | 2.6 | 15.6% | 26 |
| oog.melee.CapuletDroid 1.1 | 4.4 | 10.8% | 6 |
| franzor.Lizt 1.3.1 | 4.6 | 10.5% | 10 |
| lrem.micro.MoggFanatic 0.2 | 6.3 | 8.1% | 0 |
| exauge.GateKeeper 1.1.121g | 6.8 | 7.6% | 0 |
| skm.PateranBotlock2 1.0 | 8.0 | 4.5% | 0 |
| sample.Target 1.0 | 9.1 | 2.4% | 0 |
| drd.Dreadknoght 0.9 | 9.9 | 1.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.9 | 98.1 | 30 / 35 | 7691 |
| 2 | 1 | 74.6 | 94.6 | 24 / 35 | 8066 |
| 3 | 1 | 74.4 | 95.9 | 25 / 35 | 7821 |
| 4 | 1 | 73.8 | 93.3 | 23 / 35 | 7720 |
| 5 | 1 | 74.6 | 98.4 | 30 / 35 | 7463 |
| 6 | 1 | 74.5 | 95.2 | 28 / 35 | 7761 |
| 7 | 1 | 73.7 | 94.3 | 22 / 35 | 7429 |
| 8 | 1 | 73.4 | 93.3 | 23 / 35 | 7242 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rtk.Tachikoma 1.0 | 127 | 83% |
| rsalesc.melee.Monk 0.3.6c | 80 | 68% |
| oog.melee.CapuletDroid 1.1 | 27 | 93% |
| franzor.Lizt 1.3.1 | 26 | 77% |
| exauge.GateKeeper 1.1.121g | 1 | 100% |

Hadur died in 76 of 280 rounds, at a mean tick of 1427. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rsalesc.melee.Monk 0.3.6c | 32 | 42% | 102 |
| rtk.Tachikoma 1.0 | 30 | 39% | 129 |
| franzor.Lizt 1.3.1 | 8 | 11% | 9 |
| oog.melee.CapuletDroid 1.1 | 4 | 5% | 29 |
| lrem.micro.MoggFanatic 0.2 | 2 | 3% | 4 |
| exauge.GateKeeper 1.1.121g | 0 | 0% | 7 |

Posture (Hadur's M records, 265 rounds): 223927 melee ticks, 176352 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 49 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 49 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 5.

Targeting waves (265 rounds): 64999 sent, 58950 reached their opponent, 11979 virtual hits (20.3% of those reached).

## Melee bench: F08

hadur117.Hadur 3.27mcdw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 3539 over 8 battles (442.4 per battle, most in one battle 479). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.0 | 94.6 | 224 / 280 | 1.48 | 21.7% | 50422 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mcdw | 1.0 | 21.7% | 224 |
| tm.Yuugao 1.0 | 2.5 | 12.5% | 23 |
| shrub.Vapour v159 | 2.9 | 12.0% | 16 |
| Krabb.sliNk.Garm 0.9u | 4.0 | 10.9% | 10 |
| com.spp.robocode.MostlyHarmless 010 | 5.0 | 9.5% | 4 |
| m3thos.Eva00 1.1 | 5.8 | 9.0% | 1 |
| jwst.DAD.DarkAndDarker 1.1 | 7.0 | 7.9% | 2 |
| qualidafial.MajorDick 1.0.1 | 7.9 | 6.8% | 0 |
| SHAM.WOW 1.4 | 9.4 | 4.9% | 0 |
| zyx.nano.BacillusComma 1.0 | 9.6 | 4.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.4 | 95.9 | 29 / 35 | 6379 |
| 2 | 1 | 71.5 | 91.7 | 27 / 35 | 6236 |
| 3 | 1 | 71.5 | 95.2 | 27 / 35 | 5844 |
| 4 | 1 | 71.7 | 94.9 | 24 / 35 | 6210 |
| 5 | 1 | 71.6 | 92.7 | 29 / 35 | 6221 |
| 6 | 1 | 72.6 | 95.2 | 29 / 35 | 6628 |
| 7 | 1 | 73.0 | 97.1 | 30 / 35 | 6807 |
| 8 | 1 | 72.0 | 94.3 | 29 / 35 | 6097 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| tm.Yuugao 1.0 | 82 | 90% |
| Krabb.sliNk.Garm 0.9u | 49 | 88% |
| com.spp.robocode.MostlyHarmless 010 | 42 | 95% |
| shrub.Vapour v159 | 41 | 90% |
| m3thos.Eva00 1.1 | 14 | 100% |
| jwst.DAD.DarkAndDarker 1.1 | 10 | 90% |
| qualidafial.MajorDick 1.0.1 | 5 | 100% |
| SHAM.WOW 1.4 | 2 | 100% |

Hadur died in 57 of 280 rounds, at a mean tick of 834. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| tm.Yuugao 1.0 | 17 | 30% | 94 |
| Krabb.sliNk.Garm 0.9u | 16 | 28% | 45 |
| shrub.Vapour v159 | 13 | 23% | 56 |
| com.spp.robocode.MostlyHarmless 010 | 4 | 7% | 32 |
| jwst.DAD.DarkAndDarker 1.1 | 4 | 7% | 23 |
| m3thos.Eva00 1.1 | 2 | 4% | 18 |
| zyx.nano.BacillusComma 1.0 | 1 | 2% | 4 |
| SHAM.WOW 1.4 | 0 | 0% | 4 |
| qualidafial.MajorDick 1.0.1 | 0 | 0% | 1 |

Posture (Hadur's M records, 264 rounds): 185808 melee ticks, 61523 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 897 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 320 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 19.

Targeting waves (264 rounds): 57602 sent, 51420 reached their opponent, 10026 virtual hits (19.5% of those reached).

## Melee bench: F09

hadur117.Hadur 3.27mcdw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 2823 over 8 battles (352.9 per battle, most in one battle 400). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.9 | 82.5 | 138 / 280 | 2.58 | 18.1% | 39774 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mcdw | 1.1 | 18.1% | 138 |
| positive.Portia 1.26e | 1.9 | 16.4% | 88 |
| kc.micro.Figment 1.0 | 3.0 | 13.9% | 28 |
| yagami.Tidus 0.11 | 4.6 | 10.4% | 3 |
| pedersen.Grishnakh 1.0 | 4.9 | 10.0% | 15 |
| mc2.enemy.Original 0.9 | 5.6 | 9.0% | 7 |
| dft.Calliope 5.6 | 6.9 | 7.4% | 1 |
| step.nanoPri 1.0 | 8.3 | 5.8% | 0 |
| rdm.Dueler 0.4x | 9.3 | 4.5% | 0 |
| robar.nano.Assertive_Melee 0.2 | 9.5 | 4.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.0 | 85.1 | 20 / 35 | 5324 |
| 2 | 1 | 69.2 | 86.0 | 19 / 35 | 5215 |
| 3 | 1 | 67.7 | 81.9 | 17 / 35 | 4933 |
| 4 | 1 | 67.4 | 81.9 | 16 / 35 | 4751 |
| 5 | 1 | 68.8 | 83.5 | 20 / 35 | 5020 |
| 6 | 1 | 68.6 | 83.5 | 18 / 35 | 5332 |
| 7 | 1 | 66.5 | 81.6 | 16 / 35 | 4541 |
| 8 | 2 | 65.9 | 76.5 | 12 / 35 | 4658 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| positive.Portia 1.26e | 82 | 72% |
| kc.micro.Figment 1.0 | 55 | 84% |
| pedersen.Grishnakh 1.0 | 15 | 73% |
| yagami.Tidus 0.11 | 13 | 92% |
| mc2.enemy.Original 0.9 | 6 | 100% |
| dft.Calliope 5.6 | 3 | 100% |
| step.nanoPri 1.0 | 1 | 100% |

Hadur died in 142 of 280 rounds, at a mean tick of 776. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| positive.Portia 1.26e | 52 | 37% | 116 |
| kc.micro.Figment 1.0 | 28 | 20% | 73 |
| yagami.Tidus 0.11 | 18 | 13% | 33 |
| mc2.enemy.Original 0.9 | 16 | 11% | 25 |
| pedersen.Grishnakh 1.0 | 16 | 11% | 17 |
| robar.nano.Assertive_Melee 0.2 | 4 | 3% | 4 |
| dft.Calliope 5.6 | 3 | 2% | 6 |
| step.nanoPri 1.0 | 3 | 2% | 4 |
| rdm.Dueler 0.4x | 2 | 1% | 2 |

Posture (Hadur's M records, 265 rounds): 191262 melee ticks, 65268 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 34 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 34 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 8.

Targeting waves (265 rounds): 59541 sent, 53515 reached their opponent, 8472 virtual hits (15.8% of those reached).

## Melee bench: F10

hadur117.Hadur 3.27mcdw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 2188 over 8 battles (273.5 per battle, most in one battle 339). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.6 | 96.3 | 231 / 280 | 1.33 | 21.9% | 53778 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mcdw | 1.0 | 21.9% | 231 |
| DTF.Kludgy 1.2b | 2.3 | 13.9% | 25 |
| ne.Chimera 1.2 | 3.0 | 13.3% | 6 |
| ejb.Polaris 1.0.1 | 3.8 | 12.3% | 14 |
| vStar.RAFzilla 2.15 | 5.4 | 9.7% | 3 |
| tvv.micro.Antares 1.1.1 | 5.6 | 9.3% | 1 |
| kurios.DOSexe .9b | 7.9 | 5.5% | 0 |
| sam.Samspin 1.0 | 8.0 | 5.3% | 0 |
| Grystrion.RandomTrackerNOREV 1.0 | 8.5 | 4.7% | 0 |
| donjezza.Muncho 1.0 | 9.6 | 4.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.6 | 96.5 | 30 / 35 | 6670 |
| 2 | 1 | 71.8 | 94.3 | 27 / 35 | 6364 |
| 3 | 1 | 72.2 | 93.7 | 27 / 35 | 6723 |
| 4 | 1 | 72.6 | 96.5 | 31 / 35 | 6729 |
| 5 | 1 | 72.6 | 97.1 | 29 / 35 | 6496 |
| 6 | 1 | 73.1 | 97.1 | 29 / 35 | 7075 |
| 7 | 1 | 73.2 | 97.5 | 30 / 35 | 6680 |
| 8 | 1 | 73.0 | 97.8 | 28 / 35 | 7041 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| DTF.Kludgy 1.2b | 89 | 82% |
| ejb.Polaris 1.0.1 | 71 | 90% |
| ne.Chimera 1.2 | 60 | 93% |
| vStar.RAFzilla 2.15 | 23 | 96% |
| tvv.micro.Antares 1.1.1 | 10 | 90% |
| kurios.DOSexe .9b | 2 | 100% |
| sam.Samspin 1.0 | 2 | 100% |
| donjezza.Muncho 1.0 | 1 | 100% |
| Grystrion.RandomTrackerNOREV 1.0 | 1 | 100% |

Hadur died in 49 of 280 rounds, at a mean tick of 911. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| DTF.Kludgy 1.2b | 25 | 51% | 91 |
| ne.Chimera 1.2 | 9 | 18% | 47 |
| ejb.Polaris 1.0.1 | 8 | 16% | 74 |
| tvv.micro.Antares 1.1.1 | 4 | 8% | 16 |
| vStar.RAFzilla 2.15 | 2 | 4% | 23 |
| kurios.DOSexe .9b | 1 | 2% | 15 |
| Grystrion.RandomTrackerNOREV 1.0 | 0 | 0% | 3 |
| donjezza.Muncho 1.0 | 0 | 0% | 3 |
| sam.Samspin 1.0 | 0 | 0% | 2 |

Posture (Hadur's M records, 266 rounds): 182019 melee ticks, 79185 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 678 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 392 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 4.

Targeting waves (266 rounds): 57119 sent, 51083 reached their opponent, 9592 virtual hits (18.8% of those reached).

## Melee bench: F11

hadur117.Hadur 3.27mcdw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 2634 over 8 battles (329.3 per battle, most in one battle 380). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.3 | 86.8 | 155 / 280 | 2.19 | 18.7% | 38915 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mcdw | 1.0 | 18.7% | 155 |
| rz.Aleph 0.34 | 2.0 | 16.1% | 67 |
| cx.mini.Nimrod 0.55 | 3.4 | 11.6% | 17 |
| djc.DynaBot 0.1.1 | 3.8 | 10.6% | 16 |
| rdt199.Warlord 0.73 | 5.6 | 9.1% | 12 |
| br2.MobyDickBot 1.6 | 5.9 | 8.7% | 10 |
| KiraNL.Chupacabra 0.4 | 6.6 | 7.8% | 2 |
| uji.YellohFellah 1.0 | 7.9 | 7.1% | 3 |
| jeremyreeder.Vincent 2011.12.09 | 9.1 | 5.3% | 0 |
| stelo.MirrorNano 1.3 | 9.8 | 5.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 67.4 | 84.1 | 17 / 35 | 4898 |
| 2 | 1 | 66.7 | 82.2 | 15 / 35 | 4763 |
| 3 | 1 | 69.8 | 90.8 | 22 / 35 | 5130 |
| 4 | 1 | 68.6 | 87.9 | 19 / 35 | 4801 |
| 5 | 1 | 68.2 | 87.3 | 21 / 35 | 4702 |
| 6 | 1 | 67.2 | 85.7 | 15 / 35 | 4816 |
| 7 | 1 | 68.1 | 86.7 | 21 / 35 | 4561 |
| 8 | 1 | 70.1 | 89.8 | 25 / 35 | 5244 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rz.Aleph 0.34 | 96 | 76% |
| cx.mini.Nimrod 0.55 | 31 | 81% |
| djc.DynaBot 0.1.1 | 26 | 73% |
| br2.MobyDickBot 1.6 | 16 | 88% |
| rdt199.Warlord 0.73 | 15 | 80% |
| uji.YellohFellah 1.0 | 10 | 100% |
| KiraNL.Chupacabra 0.4 | 1 | 0% |
| jeremyreeder.Vincent 2011.12.09 | 1 | 100% |
| stelo.MirrorNano 1.3 | 1 | 100% |

Hadur died in 125 of 280 rounds, at a mean tick of 859. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rz.Aleph 0.34 | 48 | 38% | 113 |
| cx.mini.Nimrod 0.55 | 26 | 21% | 44 |
| rdt199.Warlord 0.73 | 16 | 13% | 35 |
| djc.DynaBot 0.1.1 | 13 | 10% | 31 |
| KiraNL.Chupacabra 0.4 | 8 | 6% | 13 |
| br2.MobyDickBot 1.6 | 6 | 5% | 18 |
| uji.YellohFellah 1.0 | 4 | 3% | 15 |
| jeremyreeder.Vincent 2011.12.09 | 3 | 2% | 7 |
| stelo.MirrorNano 1.3 | 1 | 1% | 2 |

Posture (Hadur's M records, 264 rounds): 204178 melee ticks, 60046 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 1015 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 645 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 9.

Targeting waves (264 rounds): 61909 sent, 55678 reached their opponent, 7931 virtual hits (14.2% of those reached).

## Melee bench: F12

hadur117.Hadur 3.27mcdw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 2274 over 8 battles (284.3 per battle, most in one battle 315). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.7 | 89.2 | 179 / 280 | 1.97 | 19.6% | 40317 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mcdw | 1.0 | 19.6% | 179 |
| bts.wiki.RipCurl 0.9b | 2.5 | 13.8% | 34 |
| nat.PallasHawk 1.0 | 3.0 | 13.1% | 36 |
| darkcanuck.Leon 1.01 | 3.6 | 12.2% | 19 |
| brainfade.melee.Genghis 0.36 | 4.9 | 10.1% | 10 |
| jrm.Test0 1.0 | 6.5 | 8.1% | 1 |
| cs.sheldor.Talon 1.1 | 7.6 | 6.3% | 0 |
| jp.Perpy 16.0 | 7.8 | 6.1% | 0 |
| jaybot.bots.Oddball 4.0 | 9.0 | 5.1% | 1 |
| stuff.Vlad 0.1 | 9.1 | 5.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.6 | 87.3 | 18 / 35 | 4850 |
| 2 | 1 | 69.6 | 88.9 | 22 / 35 | 5119 |
| 3 | 1 | 70.9 | 90.2 | 25 / 35 | 5308 |
| 4 | 1 | 69.9 | 89.5 | 26 / 35 | 4965 |
| 5 | 1 | 68.1 | 86.3 | 19 / 35 | 4598 |
| 6 | 1 | 70.2 | 91.7 | 25 / 35 | 5024 |
| 7 | 1 | 69.0 | 87.6 | 20 / 35 | 4892 |
| 8 | 1 | 71.0 | 92.1 | 24 / 35 | 5561 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| bts.wiki.RipCurl 0.9b | 79 | 82% |
| nat.PallasHawk 1.0 | 63 | 75% |
| darkcanuck.Leon 1.01 | 45 | 82% |
| brainfade.melee.Genghis 0.36 | 20 | 80% |
| jrm.Test0 1.0 | 7 | 100% |
| jp.Perpy 16.0 | 4 | 100% |
| cs.sheldor.Talon 1.1 | 1 | 100% |
| stuff.Vlad 0.1 | 1 | 100% |
| jaybot.bots.Oddball 4.0 | 1 | 100% |

Hadur died in 101 of 280 rounds, at a mean tick of 740. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| nat.PallasHawk 1.0 | 32 | 32% | 78 |
| bts.wiki.RipCurl 0.9b | 25 | 25% | 73 |
| darkcanuck.Leon 1.01 | 17 | 17% | 64 |
| jrm.Test0 1.0 | 9 | 9% | 22 |
| brainfade.melee.Genghis 0.36 | 6 | 6% | 17 |
| cs.sheldor.Talon 1.1 | 6 | 6% | 9 |
| jaybot.bots.Oddball 4.0 | 3 | 3% | 4 |
| jp.Perpy 16.0 | 2 | 2% | 8 |
| stuff.Vlad 0.1 | 1 | 1% | 3 |

Posture (Hadur's M records, 266 rounds): 172403 melee ticks, 51419 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 460 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 290 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 10.

Targeting waves (266 rounds): 55328 sent, 48994 reached their opponent, 8642 virtual hits (17.6% of those reached).

## Melee bench: F13

hadur117.Hadur 3.27mcdw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 1895 over 8 battles (236.9 per battle, most in one battle 270). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.3 | 83.7 | 127 / 280 | 2.46 | 17.4% | 39359 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mcdw | 1.4 | 17.4% | 127 |
| ags.Glacier 0.2.11 | 2.1 | 16.1% | 47 |
| mn.Combat 3.25.0 | 2.5 | 15.6% | 82 |
| gh.micro.Gruweltje 0.7 | 4.5 | 11.6% | 10 |
| shinh.Entangled 0.3 | 4.5 | 11.5% | 12 |
| apc.Colossus2 0.17 | 6.3 | 7.9% | 0 |
| stelo.Wang 1.0 | 6.8 | 7.2% | 2 |
| maribo.FollowFire 1 | 8.1 | 4.9% | 0 |
| ayk.WallHugger 1.0 | 8.9 | 4.8% | 0 |
| sample.Tracker 1.0 | 10.0 | 3.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 67.8 | 84.8 | 18 / 35 | 4907 |
| 2 | 1 | 68.9 | 88.3 | 18 / 35 | 5394 |
| 3 | 1 | 67.7 | 84.8 | 16 / 35 | 5063 |
| 4 | 3 | 65.5 | 79.0 | 12 / 35 | 4541 |
| 5 | 1 | 66.7 | 82.5 | 15 / 35 | 4733 |
| 6 | 1 | 67.8 | 87.0 | 18 / 35 | 4787 |
| 7 | 1 | 67.5 | 84.1 | 14 / 35 | 5107 |
| 8 | 2 | 66.5 | 79.4 | 16 / 35 | 4827 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| mn.Combat 3.25.0 | 77 | 68% |
| ags.Glacier 0.2.11 | 60 | 72% |
| shinh.Entangled 0.3 | 30 | 77% |
| gh.micro.Gruweltje 0.7 | 10 | 70% |
| apc.Colossus2 0.17 | 2 | 100% |

Hadur died in 154 of 280 rounds, at a mean tick of 774. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| mn.Combat 3.25.0 | 53 | 34% | 108 |
| ags.Glacier 0.2.11 | 53 | 34% | 89 |
| shinh.Entangled 0.3 | 18 | 12% | 40 |
| gh.micro.Gruweltje 0.7 | 11 | 7% | 18 |
| stelo.Wang 1.0 | 8 | 5% | 9 |
| apc.Colossus2 0.17 | 5 | 3% | 7 |
| maribo.FollowFire 1 | 5 | 3% | 6 |
| ayk.WallHugger 1.0 | 1 | 1% | 2 |

Posture (Hadur's M records, 268 rounds): 186914 melee ticks, 86978 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 48 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (268 rounds): longest scan gap while four or more were alive 48 ticks (268 rounds over 8); rounds whose longest gap at any count was over 8: 268; robots dropped as dead without a death event: 7.

Targeting waves (268 rounds): 52622 sent, 46119 reached their opponent, 7474 virtual hits (16.2% of those reached).

## Melee bench: F14

hadur117.Hadur 3.27mcdw against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 797 over 8 battles (99.6 per battle, most in one battle 116). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.6 | 98.2 | 264 / 280 | 1.14 | 25.9% | 59013 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mcdw | 1.0 | 25.9% | 264 |
| simonton.micro.Sprout 1.1.3 | 2.0 | 16.3% | 13 |
| sanyi.mikrobi.Roberto 1.0 | 3.5 | 11.3% | 0 |
| co.edu.usb.rc.LidisTron 1.0 | 4.9 | 10.2% | 0 |
| Lo_Ian.Gandalf_V4 4.0 | 5.0 | 10.0% | 0 |
| sheldor.micro.PointInLineRRAL 1.0 | 5.5 | 9.5% | 2 |
| dmh.robocode.robot.RedDwarf 0.4 | 6.1 | 8.6% | 0 |
| pa.Improved 1.0 | 8.0 | 6.7% | 1 |
| sample.TrackFire 1.0 | 9.0 | 1.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.8 | 100.0 | 35 / 35 | 7197 |
| 2 | 1 | 75.0 | 99.3 | 33 / 35 | 7424 |
| 3 | 1 | 75.5 | 99.3 | 34 / 35 | 7920 |
| 4 | 1 | 74.6 | 96.1 | 32 / 35 | 7708 |
| 5 | 1 | 73.8 | 96.4 | 33 / 35 | 7146 |
| 6 | 1 | 73.9 | 97.5 | 31 / 35 | 7052 |
| 7 | 1 | 74.3 | 99.3 | 33 / 35 | 6893 |
| 8 | 1 | 75.1 | 97.9 | 33 / 35 | 7673 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| simonton.micro.Sprout 1.1.3 | 157 | 96% |
| sanyi.mikrobi.Roberto 1.0 | 50 | 100% |
| sheldor.micro.PointInLineRRAL 1.0 | 37 | 100% |
| co.edu.usb.rc.LidisTron 1.0 | 14 | 100% |
| pa.Improved 1.0 | 6 | 100% |
| Lo_Ian.Gandalf_V4 4.0 | 3 | 100% |
| dmh.robocode.robot.RedDwarf 0.4 | 3 | 100% |

Hadur died in 16 of 280 rounds, at a mean tick of 749. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| simonton.micro.Sprout 1.1.3 | 12 | 75% | 141 |
| dmh.robocode.robot.RedDwarf 0.4 | 2 | 13% | 7 |
| sanyi.mikrobi.Roberto 1.0 | 1 | 6% | 55 |
| pa.Improved 1.0 | 1 | 6% | 7 |
| sheldor.micro.PointInLineRRAL 1.0 | 0 | 0% | 37 |
| co.edu.usb.rc.LidisTron 1.0 | 0 | 0% | 16 |
| Lo_Ian.Gandalf_V4 4.0 | 0 | 0% | 13 |
| sample.TrackFire 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 264 rounds): 161234 melee ticks, 68877 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 32 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 32 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 3.

Targeting waves (264 rounds): 45762 sent, 40449 reached their opponent, 10616 virtual hits (26.2% of those reached).

## Melee bench: F15

hadur117.Hadur 3.27mcdw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 3962 over 8 battles (495.3 per battle, most in one battle 533). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.0 | 90.6 | 194 / 280 | 1.85 | 20.7% | 48890 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mcdw | 1.0 | 20.7% | 194 |
| kawigi.micro.Shiz 1.1 | 2.5 | 13.8% | 19 |
| mld.DustBunny 3.8 | 3.3 | 12.7% | 6 |
| emp.Yngwie 1.11 | 3.3 | 12.5% | 38 |
| kawigi.robot.Girl 1.2 | 5.3 | 9.3% | 18 |
| cb.nano.Insomnia 1.0 | 5.8 | 9.2% | 6 |
| lambdaxy.TBot 0.1 | 7.4 | 6.9% | 0 |
| Grystrion.TrackerWO 1.0 | 7.6 | 6.3% | 0 |
| divineomega.TrialBot 0.003 | 9.0 | 4.9% | 0 |
| com.cgarias.rc.AdvancedTrackerII 1.0 | 10.0 | 3.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.1 | 89.2 | 24 / 35 | 6263 |
| 2 | 1 | 73.2 | 95.2 | 30 / 35 | 6805 |
| 3 | 1 | 70.5 | 89.2 | 23 / 35 | 5959 |
| 4 | 1 | 70.0 | 89.5 | 21 / 35 | 5633 |
| 5 | 1 | 71.8 | 92.7 | 25 / 35 | 6301 |
| 6 | 1 | 70.5 | 91.7 | 23 / 35 | 5676 |
| 7 | 1 | 69.1 | 84.1 | 19 / 35 | 5923 |
| 8 | 1 | 72.2 | 93.0 | 29 / 35 | 6330 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| emp.Yngwie 1.11 | 69 | 84% |
| kawigi.micro.Shiz 1.1 | 61 | 97% |
| mld.DustBunny 3.8 | 51 | 94% |
| kawigi.robot.Girl 1.2 | 28 | 82% |
| cb.nano.Insomnia 1.0 | 5 | 80% |
| divineomega.TrialBot 0.003 | 1 | 100% |

Hadur died in 87 of 280 rounds, at a mean tick of 876. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| emp.Yngwie 1.11 | 29 | 33% | 102 |
| kawigi.micro.Shiz 1.1 | 14 | 16% | 48 |
| kawigi.robot.Girl 1.2 | 14 | 16% | 26 |
| mld.DustBunny 3.8 | 13 | 15% | 54 |
| cb.nano.Insomnia 1.0 | 12 | 14% | 17 |
| Grystrion.TrackerWO 1.0 | 2 | 2% | 8 |
| divineomega.TrialBot 0.003 | 1 | 1% | 16 |
| lambdaxy.TBot 0.1 | 1 | 1% | 7 |
| com.cgarias.rc.AdvancedTrackerII 1.0 | 0 | 0% | 2 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 266 rounds): 209623 melee ticks, 61538 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 607 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 363 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 24.

Targeting waves (266 rounds): 64641 sent, 58478 reached their opponent, 10042 virtual hits (17.2% of those reached).

## Melee bench: F16

hadur117.Hadur 3.27mcdw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 2077 over 8 battles (259.6 per battle, most in one battle 308). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.4 | 94.0 | 226 / 280 | 1.54 | 22.4% | 57184 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mcdw | 1.0 | 22.4% | 226 |
| gh.Griezel 0.5.2 | 2.0 | 15.4% | 33 |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 3.0 | 13.8% | 2 |
| techdude.forest.FlamingForest 1.1 | 4.4 | 10.1% | 16 |
| bvh.fnr.Fenrir 0.36l | 4.6 | 9.8% | 1 |
| tvv.nano.Polaris 1.2 | 6.1 | 8.4% | 1 |
| stelo.IntrinsicVolatility 1.4 | 6.9 | 7.6% | 0 |
| asd.Cthulhu 1.3 | 8.6 | 4.5% | 0 |
| divineomega.DivineBot 1.9.4.5 | 9.1 | 3.9% | 1 |
| repositorio.NanoStep 1.0 | 9.3 | 4.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.1 | 94.0 | 28 / 35 | 7119 |
| 2 | 1 | 73.2 | 92.1 | 29 / 35 | 7136 |
| 3 | 1 | 73.4 | 94.3 | 28 / 35 | 7037 |
| 4 | 1 | 73.5 | 94.0 | 26 / 35 | 7393 |
| 5 | 1 | 73.4 | 93.0 | 29 / 35 | 7076 |
| 6 | 1 | 74.2 | 96.5 | 30 / 35 | 7368 |
| 7 | 1 | 73.5 | 95.9 | 30 / 35 | 7028 |
| 8 | 1 | 72.8 | 92.4 | 26 / 35 | 7027 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| gh.Griezel 0.5.2 | 121 | 90% |
| techdude.forest.FlamingForest 1.1 | 40 | 98% |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 39 | 100% |
| bvh.fnr.Fenrir 0.36l | 20 | 100% |
| stelo.IntrinsicVolatility 1.4 | 10 | 100% |
| tvv.nano.Polaris 1.2 | 8 | 100% |
| divineomega.DivineBot 1.9.4.5 | 1 | 100% |

Hadur died in 54 of 280 rounds, at a mean tick of 945. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| gh.Griezel 0.5.2 | 18 | 33% | 122 |
| bvh.fnr.Fenrir 0.36l | 13 | 24% | 27 |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 10 | 19% | 54 |
| techdude.forest.FlamingForest 1.1 | 7 | 13% | 50 |
| stelo.IntrinsicVolatility 1.4 | 2 | 4% | 11 |
| tvv.nano.Polaris 1.2 | 2 | 4% | 8 |
| repositorio.NanoStep 1.0 | 2 | 4% | 3 |
| divineomega.DivineBot 1.9.4.5 | 0 | 0% | 4 |
| asd.Cthulhu 1.3 | 0 | 0% | 1 |

Posture (Hadur's M records, 266 rounds): 220206 melee ticks, 84970 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 301 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 256 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 8.

Targeting waves (266 rounds): 68138 sent, 62041 reached their opponent, 10927 virtual hits (17.6% of those reached).

## Melee bench: F17

hadur117.Hadur 3.27mcdw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 2570 over 8 battles (321.3 per battle, most in one battle 361). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.9 | 89.4 | 191 / 280 | 1.96 | 21.2% | 56181 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mcdw | 1.0 | 21.2% | 191 |
| et.Predator 1.8 | 2.4 | 13.3% | 16 |
| oog.melee.Mercutio 1.0 | 3.3 | 12.4% | 31 |
| cx.BlestPain 1.41 | 3.4 | 12.5% | 30 |
| ahf.NanoAndrew .4 | 5.1 | 10.3% | 7 |
| maribo.melee.BMV 0.1 | 6.1 | 8.8% | 1 |
| nic.Nicator 2.4 | 6.8 | 8.4% | 3 |
| edu.otg.spr.TheTeacher 1.2 | 8.4 | 5.7% | 1 |
| tex.Longbot 0.4 | 8.6 | 5.1% | 0 |
| goblin.Bender 2.4 | 10.0 | 2.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.5 | 92.7 | 25 / 35 | 7027 |
| 2 | 1 | 73.0 | 91.1 | 25 / 35 | 7704 |
| 3 | 1 | 72.3 | 90.2 | 23 / 35 | 7376 |
| 4 | 1 | 72.0 | 88.9 | 22 / 35 | 7069 |
| 5 | 1 | 71.6 | 88.6 | 24 / 35 | 6946 |
| 6 | 1 | 70.7 | 85.1 | 22 / 35 | 6473 |
| 7 | 1 | 71.6 | 89.2 | 25 / 35 | 6529 |
| 8 | 1 | 71.8 | 89.2 | 25 / 35 | 7057 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| et.Predator 1.8 | 77 | 94% |
| oog.melee.Mercutio 1.0 | 62 | 82% |
| cx.BlestPain 1.41 | 60 | 80% |
| ahf.NanoAndrew .4 | 11 | 100% |
| maribo.melee.BMV 0.1 | 4 | 100% |
| edu.otg.spr.TheTeacher 1.2 | 4 | 75% |
| tex.Longbot 0.4 | 1 | 100% |
| nic.Nicator 2.4 | 1 | 100% |

Hadur died in 90 of 280 rounds, at a mean tick of 890. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| cx.BlestPain 1.41 | 26 | 29% | 77 |
| oog.melee.Mercutio 1.0 | 24 | 27% | 69 |
| et.Predator 1.8 | 19 | 21% | 83 |
| ahf.NanoAndrew .4 | 7 | 8% | 22 |
| maribo.melee.BMV 0.1 | 6 | 7% | 11 |
| nic.Nicator 2.4 | 5 | 6% | 10 |
| tex.Longbot 0.4 | 2 | 2% | 2 |
| edu.otg.spr.TheTeacher 1.2 | 1 | 1% | 4 |

Posture (Hadur's M records, 266 rounds): 205609 melee ticks, 107922 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 315 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 146 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 15.

Targeting waves (266 rounds): 64367 sent, 58310 reached their opponent, 12128 virtual hits (20.8% of those reached).

## Melee bench: F18

hadur117.Hadur 3.27mcdw against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 2621 over 8 battles (327.6 per battle, most in one battle 368). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.8 | 93.7 | 226 / 280 | 1.50 | 23.6% | 45258 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mcdw | 1.0 | 23.6% | 226 |
| agd.Mooserwirt2 2.7 | 2.3 | 14.1% | 30 |
| uji.DBH 1.1 | 2.8 | 12.7% | 12 |
| sigterm.Sigterm 1.0 | 4.8 | 10.2% | 7 |
| ratosh.Nobo 0.21 | 4.9 | 9.9% | 0 |
| spinnercat.Robovirus 2.718 | 5.8 | 9.4% | 2 |
| kawigi.mini.Fhqwhgads 1.1 | 6.9 | 8.3% | 3 |
| WarfaJibril.Jibril_Warfa_Andromeda 1.11 | 8.3 | 6.0% | 0 |
| stelo.WangRobot 1.0 | 8.5 | 5.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.9 | 87.5 | 25 / 35 | 5184 |
| 2 | 1 | 71.7 | 94.6 | 27 / 35 | 5594 |
| 3 | 1 | 72.3 | 95.0 | 29 / 35 | 5686 |
| 4 | 1 | 71.2 | 92.1 | 26 / 35 | 5486 |
| 5 | 1 | 73.4 | 96.4 | 30 / 35 | 6300 |
| 6 | 1 | 72.8 | 97.9 | 32 / 35 | 5854 |
| 7 | 1 | 70.0 | 89.3 | 26 / 35 | 5333 |
| 8 | 1 | 72.7 | 96.8 | 31 / 35 | 5821 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| agd.Mooserwirt2 2.7 | 76 | 88% |
| uji.DBH 1.1 | 61 | 93% |
| sigterm.Sigterm 1.0 | 57 | 96% |
| kawigi.mini.Fhqwhgads 1.1 | 16 | 88% |
| ratosh.Nobo 0.21 | 14 | 100% |
| spinnercat.Robovirus 2.718 | 9 | 89% |
| stelo.WangRobot 1.0 | 8 | 100% |
| WarfaJibril.Jibril_Warfa_Andromeda 1.11 | 3 | 100% |

Hadur died in 54 of 280 rounds, at a mean tick of 828. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| agd.Mooserwirt2 2.7 | 21 | 39% | 78 |
| uji.DBH 1.1 | 10 | 19% | 63 |
| sigterm.Sigterm 1.0 | 6 | 11% | 38 |
| ratosh.Nobo 0.21 | 6 | 11% | 27 |
| kawigi.mini.Fhqwhgads 1.1 | 5 | 9% | 22 |
| spinnercat.Robovirus 2.718 | 2 | 4% | 21 |
| stelo.WangRobot 1.0 | 2 | 4% | 20 |
| WarfaJibril.Jibril_Warfa_Andromeda 1.11 | 2 | 4% | 9 |

Posture (Hadur's M records, 265 rounds): 169308 melee ticks, 70926 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 72 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 72 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 19.

Targeting waves (265 rounds): 50019 sent, 44636 reached their opponent, 9669 virtual hits (21.7% of those reached).

## Melee bench: F19

hadur117.Hadur 3.27mcdw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 2443 over 8 battles (305.4 per battle, most in one battle 336). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.4 | 98.5 | 266 / 280 | 1.14 | 23.3% | 56037 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mcdw | 1.0 | 23.3% | 266 |
| davidalves.net.DuelistMiniMelee 1.2 | 2.3 | 14.5% | 7 |
| mld.Infinity 2.2 | 3.1 | 12.5% | 6 |
| krillr.mini.JointStrike 2.0.0 | 3.8 | 11.6% | 1 |
| erdnis.Rover 0.3 | 4.9 | 10.0% | 0 |
| patson.PatsonTestBot 1.0 | 6.5 | 7.9% | 0 |
| mbh.Mbh 0.1 | 6.9 | 7.5% | 0 |
| pac.ABC 2.1 | 8.1 | 6.0% | 0 |
| pbg.R2D2 1.0 | 8.5 | 5.5% | 0 |
| pedersen.Moron 2.0 | 10.0 | 1.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.4 | 99.0 | 34 / 35 | 6933 |
| 2 | 1 | 74.3 | 99.4 | 34 / 35 | 6906 |
| 3 | 1 | 75.1 | 100.0 | 35 / 35 | 7316 |
| 4 | 1 | 74.3 | 95.9 | 32 / 35 | 7411 |
| 5 | 1 | 74.7 | 98.4 | 33 / 35 | 7211 |
| 6 | 1 | 73.9 | 98.1 | 32 / 35 | 6516 |
| 7 | 1 | 73.9 | 97.1 | 31 / 35 | 6806 |
| 8 | 1 | 74.5 | 100.0 | 35 / 35 | 6938 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| davidalves.net.DuelistMiniMelee 1.2 | 163 | 100% |
| krillr.mini.JointStrike 2.0.0 | 46 | 100% |
| mld.Infinity 2.2 | 22 | 95% |
| erdnis.Rover 0.3 | 20 | 100% |
| patson.PatsonTestBot 1.0 | 10 | 100% |
| pbg.R2D2 1.0 | 4 | 100% |
| pac.ABC 2.1 | 2 | 100% |

Hadur died in 15 of 280 rounds, at a mean tick of 703. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| davidalves.net.DuelistMiniMelee 1.2 | 5 | 33% | 79 |
| krillr.mini.JointStrike 2.0.0 | 5 | 33% | 42 |
| patson.PatsonTestBot 1.0 | 3 | 20% | 30 |
| mld.Infinity 2.2 | 1 | 7% | 47 |
| erdnis.Rover 0.3 | 1 | 7% | 41 |
| mbh.Mbh 0.1 | 0 | 0% | 14 |
| pbg.R2D2 1.0 | 0 | 0% | 13 |
| pac.ABC 2.1 | 0 | 0% | 6 |

Posture (Hadur's M records, 264 rounds): 163856 melee ticks, 48781 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 695 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 436 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 21.

Targeting waves (264 rounds): 52089 sent, 46243 reached their opponent, 10394 virtual hits (22.5% of those reached).

## Melee bench: F20

hadur117.Hadur 3.27mcdw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 2942 over 8 battles (367.8 per battle, most in one battle 494). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.6 | 95.5 | 222 / 280 | 1.40 | 22.9% | 58753 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mcdw | 1.0 | 22.9% | 222 |
| trm.Wrekt 1.1.6.f | 2.0 | 15.0% | 33 |
| fwb.Nine 1.0.1 | 3.4 | 11.3% | 8 |
| nz.jdc.nano.GridFu 1.0 | 4.3 | 10.5% | 0 |
| catcat20.Rabbit 0.001 | 4.4 | 10.6% | 16 |
| m3thos.mini.Eva01 0.5.5 | 6.1 | 8.4% | 1 |
| bayen.nut.Squirrel 1.615 | 7.0 | 6.9% | 1 |
| ntc.ControlledChaos 1.1.4 | 8.3 | 5.4% | 0 |
| djdjdj.NanoSkunk10 1.0 | 8.6 | 5.4% | 0 |
| sample.MyFirstJuniorRobot 1.0 | 10.0 | 3.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.4 | 94.3 | 27 / 35 | 6728 |
| 2 | 1 | 73.6 | 95.9 | 30 / 35 | 7286 |
| 3 | 1 | 74.0 | 96.2 | 30 / 35 | 7323 |
| 4 | 1 | 74.4 | 97.1 | 29 / 35 | 7620 |
| 5 | 1 | 74.1 | 97.8 | 29 / 35 | 7251 |
| 6 | 1 | 72.4 | 91.1 | 24 / 35 | 7003 |
| 7 | 1 | 73.7 | 94.6 | 23 / 35 | 7688 |
| 8 | 1 | 74.4 | 97.1 | 30 / 35 | 7854 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| trm.Wrekt 1.1.6.f | 131 | 84% |
| fwb.Nine 1.0.1 | 53 | 96% |
| catcat20.Rabbit 0.001 | 52 | 83% |
| m3thos.mini.Eva01 0.5.5 | 7 | 86% |
| nz.jdc.nano.GridFu 1.0 | 7 | 100% |
| bayen.nut.Squirrel 1.615 | 4 | 75% |
| djdjdj.NanoSkunk10 1.0 | 2 | 100% |

Hadur died in 59 of 280 rounds, at a mean tick of 1118. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| trm.Wrekt 1.1.6.f | 33 | 56% | 125 |
| catcat20.Rabbit 0.001 | 12 | 20% | 65 |
| fwb.Nine 1.0.1 | 6 | 10% | 31 |
| nz.jdc.nano.GridFu 1.0 | 3 | 5% | 21 |
| bayen.nut.Squirrel 1.615 | 2 | 3% | 8 |
| m3thos.mini.Eva01 0.5.5 | 1 | 2% | 20 |
| ntc.ControlledChaos 1.1.4 | 1 | 2% | 2 |
| djdjdj.NanoSkunk10 1.0 | 0 | 0% | 4 |
| sample.MyFirstJuniorRobot 1.0 | 0 | 0% | 3 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 266 rounds): 209714 melee ticks, 80951 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 32 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 32 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 11.

Targeting waves (266 rounds): 61704 sent, 55731 reached their opponent, 12106 virtual hits (21.7% of those reached).

## Melee bench: F21

hadur117.Hadur 3.27mcdw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 1009 over 8 battles (126.1 per battle, most in one battle 158). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.6 | 96.3 | 233 / 280 | 1.34 | 22.7% | 55762 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mcdw | 1.0 | 22.7% | 233 |
| eem.EvBot v4.6.16 | 2.1 | 15.4% | 35 |
| dummy.mini.Scimitar 1.01 | 3.0 | 14.3% | 5 |
| cf.RiO.RiOx 4.2.1 | 3.9 | 11.6% | 4 |
| eld.Hmm 1.0 | 5.1 | 7.9% | 3 |
| oa.weak.BotherBot 0.1 | 6.3 | 7.3% | 0 |
| fire219.CatBot 1.0 | 7.3 | 6.4% | 0 |
| PSW.Relentless 0.1 | 8.0 | 5.6% | 0 |
| el.JumpShoot 0.2 | 8.4 | 5.2% | 0 |
| arthord.MannyPacquiao Beta | 10.0 | 3.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.1 | 94.9 | 27 / 35 | 6804 |
| 2 | 1 | 74.0 | 96.8 | 30 / 35 | 7158 |
| 3 | 1 | 73.6 | 96.5 | 29 / 35 | 6880 |
| 4 | 1 | 73.5 | 95.2 | 27 / 35 | 7097 |
| 5 | 1 | 72.9 | 94.6 | 28 / 35 | 6697 |
| 6 | 1 | 74.4 | 99.4 | 33 / 35 | 7148 |
| 7 | 1 | 74.0 | 95.9 | 29 / 35 | 7137 |
| 8 | 1 | 73.6 | 96.8 | 30 / 35 | 6841 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.EvBot v4.6.16 | 168 | 90% |
| dummy.mini.Scimitar 1.01 | 52 | 94% |
| cf.RiO.RiOx 4.2.1 | 25 | 92% |
| eld.Hmm 1.0 | 12 | 75% |
| oa.weak.BotherBot 0.1 | 1 | 100% |

Hadur died in 48 of 280 rounds, at a mean tick of 1049. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.EvBot v4.6.16 | 20 | 42% | 123 |
| dummy.mini.Scimitar 1.01 | 12 | 25% | 75 |
| cf.RiO.RiOx 4.2.1 | 10 | 21% | 42 |
| eld.Hmm 1.0 | 3 | 6% | 28 |
| PSW.Relentless 0.1 | 2 | 4% | 3 |
| oa.weak.BotherBot 0.1 | 1 | 2% | 7 |
| arthord.MannyPacquiao Beta | 0 | 0% | 1 |

Posture (Hadur's M records, 264 rounds): 220715 melee ticks, 108146 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 72 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 72 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 3.

Targeting waves (264 rounds): 61592 sent, 55573 reached their opponent, 9656 virtual hits (17.4% of those reached).

## Melee bench: F22

hadur117.Hadur 3.27mcdw against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 1691 over 8 battles (211.4 per battle, most in one battle 231). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.4 | 90.4 | 168 / 280 | 1.76 | 21.7% | 41671 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mcdw | 1.0 | 21.7% | 168 |
| pe.SandboxDT 2.71m | 2.1 | 16.7% | 53 |
| kvk.HebusLeTroll 0.35 | 2.9 | 15.6% | 35 |
| jlm.javaDisturbance 0.59 | 4.0 | 13.2% | 20 |
| bigpete.Stewie 1.0 | 5.0 | 10.4% | 8 |
| yk.JahRoslav 1.1 | 6.5 | 6.6% | 0 |
| tad.Dalek98 0.98 | 7.0 | 6.0% | 0 |
| gg.Squaraus 0.6 | 8.0 | 5.3% | 0 |
| pbg.NinjaX 1.2 | 8.5 | 4.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.9 | 91.4 | 22 / 35 | 5294 |
| 2 | 1 | 70.5 | 92.1 | 22 / 35 | 5091 |
| 3 | 1 | 70.1 | 88.9 | 20 / 35 | 5061 |
| 4 | 1 | 69.6 | 88.6 | 18 / 35 | 5380 |
| 5 | 1 | 70.3 | 87.9 | 21 / 35 | 5394 |
| 6 | 1 | 70.7 | 91.8 | 19 / 35 | 5225 |
| 7 | 1 | 70.0 | 90.7 | 21 / 35 | 5020 |
| 8 | 1 | 71.1 | 92.1 | 25 / 35 | 5206 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| pe.SandboxDT 2.71m | 76 | 66% |
| kvk.HebusLeTroll 0.35 | 70 | 77% |
| jlm.javaDisturbance 0.59 | 62 | 81% |
| bigpete.Stewie 1.0 | 13 | 77% |
| yk.JahRoslav 1.1 | 2 | 100% |
| pbg.NinjaX 1.2 | 1 | 100% |

Hadur died in 113 of 280 rounds, at a mean tick of 977. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pe.SandboxDT 2.71m | 49 | 43% | 114 |
| kvk.HebusLeTroll 0.35 | 25 | 22% | 67 |
| jlm.javaDisturbance 0.59 | 22 | 19% | 60 |
| bigpete.Stewie 1.0 | 9 | 8% | 19 |
| tad.Dalek98 0.98 | 4 | 4% | 6 |
| pbg.NinjaX 1.2 | 2 | 2% | 7 |
| yk.JahRoslav 1.1 | 1 | 1% | 4 |
| gg.Squaraus 0.6 | 0 | 0% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 266 rounds): 203373 melee ticks, 69340 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 40 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 40 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 12.

Targeting waves (266 rounds): 57255 sent, 51996 reached their opponent, 7304 virtual hits (14.0% of those reached).

## Melee bench: F23

hadur117.Hadur 3.27mcdw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 412 over 8 battles (51.5 per battle, most in one battle 59). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 75.4 | 98.2 | 256 / 280 | 1.16 | 24.1% | 61386 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mcdw | 1.0 | 24.1% | 256 |
| pe.SandboxLump 1.52 | 2.1 | 15.4% | 17 |
| cre.Karolos 0.32 | 2.9 | 13.7% | 6 |
| stelo.RamTrackSurfer 1.2 | 4.9 | 9.3% | 2 |
| stelo.AreaTargetingBot 1.1 | 4.9 | 9.6% | 0 |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 6.0 | 8.6% | 0 |
| cw.megas.Blade 0.8 | 6.3 | 8.4% | 0 |
| sample.Walls 1.0 | 8.0 | 6.9% | 0 |
| cli.WasteOfAmmo 1.0 | 9.1 | 2.4% | 0 |
| rrh.Iwillfindyou 2.0 | 9.9 | 1.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 75.4 | 97.1 | 31 / 35 | 7714 |
| 2 | 1 | 75.2 | 98.4 | 32 / 35 | 7789 |
| 3 | 1 | 75.1 | 97.8 | 30 / 35 | 7352 |
| 4 | 1 | 75.7 | 98.7 | 33 / 35 | 7580 |
| 5 | 1 | 75.9 | 99.0 | 34 / 35 | 7824 |
| 6 | 1 | 75.2 | 98.4 | 32 / 35 | 7900 |
| 7 | 1 | 75.7 | 98.4 | 33 / 35 | 7570 |
| 8 | 1 | 75.3 | 97.5 | 31 / 35 | 7657 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| pe.SandboxLump 1.52 | 133 | 95% |
| cre.Karolos 0.32 | 97 | 97% |
| stelo.RamTrackSurfer 1.2 | 19 | 100% |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 5 | 100% |
| cw.megas.Blade 0.8 | 5 | 100% |
| stelo.AreaTargetingBot 1.1 | 4 | 100% |
| sample.Walls 1.0 | 2 | 100% |

Hadur died in 24 of 280 rounds, at a mean tick of 792. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pe.SandboxLump 1.52 | 11 | 46% | 113 |
| cre.Karolos 0.32 | 11 | 46% | 89 |
| stelo.RamTrackSurfer 1.2 | 1 | 4% | 34 |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 1 | 4% | 9 |
| stelo.AreaTargetingBot 1.1 | 0 | 0% | 10 |
| cw.megas.Blade 0.8 | 0 | 0% | 7 |
| sample.Walls 1.0 | 0 | 0% | 7 |
| cli.WasteOfAmmo 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 265 rounds): 154901 melee ticks, 61740 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 42 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 42 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 1.

Targeting waves (265 rounds): 46152 sent, 40033 reached their opponent, 12391 virtual hits (31.0% of those reached).

## Melee bench: F24

hadur117.Hadur 3.27mcdw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 1882 over 8 battles (235.3 per battle, most in one battle 283). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.7 | 86.1 | 149 / 280 | 2.25 | 18.7% | 40607 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mcdw | 1.0 | 18.7% | 149 |
| rz.GlowBlowMelee 1.4 | 2.8 | 14.2% | 36 |
| florent.XSeries.X2 0.12 | 2.9 | 13.6% | 38 |
| davidalves.Phoenix 0.54 | 3.4 | 13.1% | 41 |
| pedersen.Ugluk 1.1.1 | 5.0 | 11.2% | 17 |
| oog.melee.Corsair 1.0 | 6.0 | 9.1% | 1 |
| lunchie.Lunchbox 0.93 | 7.9 | 5.6% | 0 |
| as.FrankTheTank 1.3 | 8.4 | 5.2% | 0 |
| stelo.SoJNanoMelee 1.1 | 8.6 | 4.9% | 0 |
| evd.X1 0.01 | 9.1 | 4.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.3 | 84.1 | 18 / 35 | 5125 |
| 2 | 1 | 69.9 | 89.8 | 24 / 35 | 5040 |
| 3 | 1 | 67.8 | 83.5 | 16 / 35 | 4901 |
| 4 | 1 | 68.8 | 87.6 | 20 / 35 | 4958 |
| 5 | 1 | 68.7 | 86.3 | 17 / 35 | 4993 |
| 6 | 1 | 69.2 | 86.0 | 16 / 35 | 5670 |
| 7 | 1 | 68.5 | 84.4 | 19 / 35 | 5026 |
| 8 | 1 | 68.7 | 87.0 | 19 / 35 | 4894 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rz.GlowBlowMelee 1.4 | 64 | 81% |
| florent.XSeries.X2 0.12 | 47 | 72% |
| pedersen.Ugluk 1.1.1 | 37 | 73% |
| davidalves.Phoenix 0.54 | 33 | 67% |
| oog.melee.Corsair 1.0 | 11 | 100% |
| stelo.SoJNanoMelee 1.1 | 1 | 100% |
| as.FrankTheTank 1.3 | 1 | 100% |
| lunchie.Lunchbox 0.93 | 1 | 100% |

Hadur died in 133 of 280 rounds, at a mean tick of 781. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| florent.XSeries.X2 0.12 | 46 | 35% | 82 |
| rz.GlowBlowMelee 1.4 | 28 | 21% | 70 |
| davidalves.Phoenix 0.54 | 28 | 21% | 59 |
| pedersen.Ugluk 1.1.1 | 18 | 14% | 29 |
| oog.melee.Corsair 1.0 | 6 | 5% | 28 |
| lunchie.Lunchbox 0.93 | 3 | 2% | 5 |
| evd.X1 0.01 | 2 | 2% | 2 |
| as.FrankTheTank 1.3 | 1 | 1% | 3 |
| stelo.SoJNanoMelee 1.1 | 0 | 0% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 266 rounds): 180228 melee ticks, 68802 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 680 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 278 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 8.

Targeting waves (266 rounds): 56450 sent, 49922 reached their opponent, 8896 virtual hits (17.8% of those reached).

## Melee bench: F25

hadur117.Hadur 3.27mcdw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 1236 over 8 battles (154.5 per battle, most in one battle 181). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.2 | 89.5 | 201 / 280 | 1.94 | 20.1% | 41119 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mcdw | 1.0 | 20.1% | 201 |
| voidious.mini.BrokenSword 2.0.3 | 2.4 | 13.5% | 21 |
| voidious.micro.BlitzBat 1.05 | 2.8 | 12.8% | 19 |
| jdw.Hurricane 1.4 | 3.9 | 11.8% | 21 |
| gre.svman4.Morfeas 1.4.1 | 5.5 | 8.9% | 5 |
| ds.Oo 2.2 | 5.8 | 9.2% | 8 |
| awesomeness.Elite 1.0 | 7.5 | 6.7% | 2 |
| adt.Ar2 1.1 | 8.0 | 6.6% | 1 |
| gjr.Cephalosporin 0.1 | 8.4 | 6.0% | 2 |
| amk.ChumbaMini 0.2 | 9.9 | 4.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.7 | 90.5 | 26 / 35 | 5372 |
| 2 | 1 | 70.1 | 87.9 | 25 / 35 | 5145 |
| 3 | 1 | 71.5 | 94.9 | 28 / 35 | 5313 |
| 4 | 1 | 71.4 | 93.3 | 28 / 35 | 5178 |
| 5 | 1 | 70.2 | 88.6 | 22 / 35 | 5351 |
| 6 | 1 | 69.7 | 88.9 | 24 / 35 | 4953 |
| 7 | 1 | 70.6 | 90.2 | 25 / 35 | 5359 |
| 8 | 1 | 67.6 | 81.9 | 23 / 35 | 4448 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| voidious.mini.BrokenSword 2.0.3 | 74 | 88% |
| voidious.micro.BlitzBat 1.05 | 48 | 92% |
| jdw.Hurricane 1.4 | 46 | 91% |
| ds.Oo 2.2 | 18 | 94% |
| gre.svman4.Morfeas 1.4.1 | 15 | 80% |
| awesomeness.Elite 1.0 | 7 | 100% |
| adt.Ar2 1.1 | 7 | 100% |
| gjr.Cephalosporin 0.1 | 5 | 100% |
| amk.ChumbaMini 0.2 | 2 | 100% |

Hadur died in 80 of 280 rounds, at a mean tick of 613. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| voidious.mini.BrokenSword 2.0.3 | 19 | 24% | 61 |
| voidious.micro.BlitzBat 1.05 | 15 | 19% | 50 |
| jdw.Hurricane 1.4 | 15 | 19% | 45 |
| ds.Oo 2.2 | 11 | 14% | 35 |
| gre.svman4.Morfeas 1.4.1 | 7 | 9% | 31 |
| adt.Ar2 1.1 | 6 | 8% | 19 |
| awesomeness.Elite 1.0 | 4 | 5% | 17 |
| amk.ChumbaMini 0.2 | 2 | 3% | 8 |
| gjr.Cephalosporin 0.1 | 1 | 1% | 14 |

Posture (Hadur's M records, 266 rounds): 162607 melee ticks, 34842 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 32 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 32 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 5.

Targeting waves (266 rounds): 54704 sent, 48643 reached their opponent, 8460 virtual hits (17.4% of those reached).

## Melee bench: F26

hadur117.Hadur 3.27mcdw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 854 over 8 battles (106.8 per battle, most in one battle 118). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.4 | 96.3 | 234 / 280 | 1.33 | 23.1% | 62276 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mcdw | 1.0 | 23.1% | 234 |
| ak.Fermat 2.0 | 2.0 | 14.4% | 24 |
| lrem.Spectre 0.4.4 | 3.4 | 11.9% | 3 |
| shu.nitro.LENIN .T34 | 3.9 | 11.9% | 12 |
| js.PinBall 1.6 | 4.9 | 10.3% | 2 |
| jaybot.adv.bots.JayBot 2.0 | 6.0 | 9.3% | 2 |
| gh.mini.GrubbmOne 1.0 | 7.1 | 7.6% | 1 |
| fullsail.LaxativeTeaTwo 1.0 | 7.8 | 7.0% | 2 |
| sample.SpinBot 1.0 | 9.0 | 3.6% | 0 |
| logiblocs.SittingDroid 1.0 | 10.0 | 0.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.4 | 96.8 | 30 / 35 | 7830 |
| 2 | 1 | 74.0 | 95.6 | 30 / 35 | 7740 |
| 3 | 1 | 73.8 | 94.0 | 26 / 35 | 7634 |
| 4 | 1 | 74.6 | 96.8 | 29 / 35 | 7866 |
| 5 | 1 | 74.5 | 95.6 | 30 / 35 | 7880 |
| 6 | 1 | 74.6 | 96.5 | 28 / 35 | 8159 |
| 7 | 1 | 75.0 | 99.4 | 33 / 35 | 7832 |
| 8 | 1 | 73.9 | 96.2 | 28 / 35 | 7335 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| ak.Fermat 2.0 | 108 | 90% |
| lrem.Spectre 0.4.4 | 63 | 97% |
| shu.nitro.LENIN .T34 | 55 | 93% |
| jaybot.adv.bots.JayBot 2.0 | 13 | 100% |
| js.PinBall 1.6 | 10 | 90% |
| fullsail.LaxativeTeaTwo 1.0 | 5 | 60% |
| gh.mini.GrubbmOne 1.0 | 1 | 0% |

Hadur died in 46 of 280 rounds, at a mean tick of 933. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| ak.Fermat 2.0 | 18 | 39% | 94 |
| shu.nitro.LENIN .T34 | 13 | 28% | 72 |
| lrem.Spectre 0.4.4 | 6 | 13% | 57 |
| js.PinBall 1.6 | 3 | 7% | 21 |
| jaybot.adv.bots.JayBot 2.0 | 2 | 4% | 19 |
| fullsail.LaxativeTeaTwo 1.0 | 2 | 4% | 11 |
| gh.mini.GrubbmOne 1.0 | 2 | 4% | 5 |

Posture (Hadur's M records, 264 rounds): 200538 melee ticks, 62196 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 56 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 56 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 3.

Targeting waves (264 rounds): 61702 sent, 55626 reached their opponent, 13189 virtual hits (23.7% of those reached).

## Melee bench: F27

hadur117.Hadur 3.27mcdw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 926 over 8 battles (115.8 per battle, most in one battle 151). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.6 | 86.5 | 211 / 280 | 2.21 | 20.1% | 46554 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mcdw | 1.1 | 20.1% | 211 |
| mk.Alpha 0.2.1 | 1.9 | 13.8% | 38 |
| EH.Eagle 1.0.6 | 4.0 | 10.7% | 3 |
| sheldor.melee.nano.TestMelee 0.1 | 4.8 | 9.7% | 8 |
| wee.Gem 1.8.4 | 5.1 | 9.5% | 10 |
| techdude.kombat.FlamingKombat 1.5 | 5.6 | 8.7% | 4 |
| joe.ADinosaur 1.0 | 6.8 | 8.2% | 4 |
| throxbot.ThroxBot 0.1 | 7.1 | 8.3% | 2 |
| caimano.Furia_Ceca 0.22 | 8.9 | 6.8% | 0 |
| cs.Grudge 1.0 | 9.8 | 4.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.2 | 93.7 | 27 / 35 | 5741 |
| 2 | 1 | 73.0 | 97.1 | 33 / 35 | 6549 |
| 3 | 1 | 71.5 | 94.0 | 30 / 35 | 5898 |
| 4 | 1 | 71.0 | 92.4 | 28 / 35 | 5603 |
| 5 | 1 | 71.5 | 94.9 | 28 / 35 | 5709 |
| 6 | 1 | 72.3 | 95.2 | 31 / 35 | 6285 |
| 7 | 1 | 66.4 | 69.5 | 19 / 35 | 6087 |
| 8 | 2 | 60.0 | 55.2 | 15 / 35 | 4682 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| mk.Alpha 0.2.1 | 130 | 92% |
| EH.Eagle 1.0.6 | 40 | 100% |
| throxbot.ThroxBot 0.1 | 16 | 100% |
| joe.ADinosaur 1.0 | 10 | 100% |
| techdude.kombat.FlamingKombat 1.5 | 7 | 100% |
| sheldor.melee.nano.TestMelee 0.1 | 7 | 100% |
| wee.Gem 1.8.4 | 6 | 100% |
| caimano.Furia_Ceca 0.22 | 5 | 100% |

Hadur died in 70 of 280 rounds, at a mean tick of 513. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| mk.Alpha 0.2.1 | 21 | 30% | 110 |
| cs.Grudge 1.0 | 15 | 21% | 16 |
| EH.Eagle 1.0.6 | 9 | 13% | 44 |
| sheldor.melee.nano.TestMelee 0.1 | 8 | 11% | 32 |
| throxbot.ThroxBot 0.1 | 5 | 7% | 18 |
| techdude.kombat.FlamingKombat 1.5 | 4 | 6% | 18 |
| caimano.Furia_Ceca 0.22 | 4 | 6% | 10 |
| wee.Gem 1.8.4 | 3 | 4% | 18 |
| joe.ADinosaur 1.0 | 1 | 1% | 14 |

Posture (Hadur's M records, 265 rounds): 157051 melee ticks, 45725 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 595 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 332 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 9.

Targeting waves (265 rounds): 49789 sent, 43753 reached their opponent, 10254 virtual hits (23.4% of those reached).

## Melee bench: F28

hadur117.Hadur 3.27mcdw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 1077 over 8 battles (134.6 per battle, most in one battle 173). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.8 | 91.0 | 196 / 280 | 1.81 | 19.8% | 39806 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mcdw | 1.0 | 19.8% | 196 |
| kid.test.NightFox .2 | 2.0 | 14.9% | 39 |
| uji.Antique 1.0 | 3.1 | 11.9% | 23 |
| pfvicm.Sobieski 7.2.3b | 4.3 | 10.5% | 5 |
| qohnil.blot.BlotBot 3.61 | 4.8 | 9.9% | 8 |
| amk.ChumbaWumba 0.3 | 6.3 | 8.3% | 3 |
| ahr.ice.Ice 1.0.2 | 6.8 | 7.9% | 5 |
| matt.advanced.Katana 1.0 | 8.4 | 6.1% | 1 |
| stelo.Lifestealer 1.0 | 9.1 | 5.2% | 0 |
| stelo.PianistNano 1.2 | 9.4 | 5.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.2 | 89.2 | 22 / 35 | 4891 |
| 2 | 1 | 69.7 | 92.4 | 24 / 35 | 4633 |
| 3 | 1 | 69.3 | 87.3 | 24 / 35 | 5077 |
| 4 | 1 | 69.9 | 89.5 | 23 / 35 | 5234 |
| 5 | 1 | 70.4 | 93.7 | 27 / 35 | 4924 |
| 6 | 1 | 70.6 | 93.0 | 28 / 35 | 5030 |
| 7 | 1 | 68.3 | 87.6 | 20 / 35 | 4808 |
| 8 | 1 | 70.8 | 94.9 | 28 / 35 | 5209 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kid.test.NightFox .2 | 115 | 88% |
| uji.Antique 1.0 | 58 | 84% |
| amk.ChumbaWumba 0.3 | 15 | 93% |
| pfvicm.Sobieski 7.2.3b | 14 | 86% |
| ahr.ice.Ice 1.0.2 | 12 | 83% |
| qohnil.blot.BlotBot 3.61 | 9 | 78% |
| matt.advanced.Katana 1.0 | 3 | 67% |
| stelo.PianistNano 1.2 | 1 | 100% |

Hadur died in 86 of 280 rounds, at a mean tick of 712. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kid.test.NightFox .2 | 22 | 26% | 59 |
| uji.Antique 1.0 | 19 | 22% | 83 |
| pfvicm.Sobieski 7.2.3b | 17 | 20% | 37 |
| ahr.ice.Ice 1.0.2 | 8 | 9% | 25 |
| amk.ChumbaWumba 0.3 | 8 | 9% | 25 |
| qohnil.blot.BlotBot 3.61 | 7 | 8% | 28 |
| stelo.Lifestealer 1.0 | 3 | 3% | 6 |
| matt.advanced.Katana 1.0 | 2 | 2% | 15 |
| stelo.PianistNano 1.2 | 0 | 0% | 2 |

Posture (Hadur's M records, 264 rounds): 167905 melee ticks, 48083 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 63 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 63 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 5.

Targeting waves (264 rounds): 53578 sent, 47434 reached their opponent, 7354 virtual hits (15.5% of those reached).

## Melee bench: F29

hadur117.Hadur 3.27mcdw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 1160 over 8 battles (145.0 per battle, most in one battle 174). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.1 | 92.2 | 201 / 280 | 1.70 | 21.3% | 46931 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mcdw | 1.0 | 21.3% | 201 |
| deewiant.Anomaly 0.2 | 2.5 | 14.3% | 31 |
| zyx.mega.YersiniaPestis 3.1 | 2.6 | 14.2% | 36 |
| myl.micro.Troodon 1.10 | 4.1 | 11.6% | 5 |
| jok.PheonixM 0.1.2 | 4.8 | 10.9% | 6 |
| ph.melee.ArcherME 0.3 | 6.0 | 8.2% | 0 |
| fullsail.TimbotNoPrediction 1.0 | 7.3 | 6.1% | 0 |
| DBall.Anarchy 0.1 | 8.3 | 5.1% | 1 |
| ap.Frederick 1.1 | 8.8 | 4.3% | 1 |
| jangs.ns51 1.0 | 9.8 | 3.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.8 | 91.7 | 23 / 35 | 5799 |
| 2 | 1 | 71.2 | 89.5 | 24 / 35 | 5496 |
| 3 | 1 | 71.4 | 92.7 | 27 / 35 | 5095 |
| 4 | 1 | 71.4 | 90.5 | 23 / 35 | 5785 |
| 5 | 1 | 72.6 | 92.7 | 26 / 35 | 6221 |
| 6 | 1 | 72.5 | 93.3 | 27 / 35 | 5913 |
| 7 | 1 | 73.4 | 95.6 | 28 / 35 | 6273 |
| 8 | 1 | 72.5 | 91.7 | 23 / 35 | 6349 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| deewiant.Anomaly 0.2 | 89 | 89% |
| zyx.mega.YersiniaPestis 3.1 | 77 | 83% |
| jok.PheonixM 0.1.2 | 28 | 96% |
| myl.micro.Troodon 1.10 | 25 | 96% |
| ap.Frederick 1.1 | 4 | 100% |
| ph.melee.ArcherME 0.3 | 2 | 100% |
| fullsail.TimbotNoPrediction 1.0 | 1 | 100% |

Hadur died in 79 of 280 rounds, at a mean tick of 896. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| zyx.mega.YersiniaPestis 3.1 | 30 | 38% | 98 |
| deewiant.Anomaly 0.2 | 28 | 35% | 103 |
| myl.micro.Troodon 1.10 | 13 | 16% | 35 |
| jok.PheonixM 0.1.2 | 6 | 8% | 24 |
| ph.melee.ArcherME 0.3 | 1 | 1% | 11 |
| jangs.ns51 1.0 | 1 | 1% | 2 |
| DBall.Anarchy 0.1 | 0 | 0% | 5 |
| fullsail.TimbotNoPrediction 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 266 rounds): 207995 melee ticks, 100442 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 48 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 48 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 4.

Targeting waves (266 rounds): 65186 sent, 59151 reached their opponent, 9273 virtual hits (15.7% of those reached).

## Melee bench: F30

hadur117.Hadur 3.27mcdw against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 843 over 8 battles (105.4 per battle, most in one battle 133). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.3 | 86.2 | 147 / 280 | 2.11 | 21.1% | 43701 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mcdw | 1.0 | 21.1% | 147 |
| darkcanuck.B26354 1.06 | 2.1 | 15.7% | 64 |
| stelo.PastFuture 2.3.2 | 3.3 | 13.7% | 24 |
| oog.melee.Capulet 1.2 | 3.6 | 13.5% | 31 |
| intruder.PrairieWolf 2.61 | 5.5 | 9.5% | 8 |
| tripphippy.Alice 1.1 | 5.6 | 9.4% | 4 |
| ntc.Opposite 1.5 | 7.3 | 7.9% | 0 |
| fowl3628800.LightningBolt 2.6.0 | 7.6 | 6.1% | 2 |
| GarmBox.Anger 1.0 | 9.0 | 3.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.8 | 85.0 | 19 / 35 | 5140 |
| 2 | 1 | 69.5 | 87.9 | 19 / 35 | 5292 |
| 3 | 1 | 72.6 | 90.7 | 23 / 35 | 6516 |
| 4 | 1 | 71.2 | 90.4 | 21 / 35 | 5999 |
| 5 | 1 | 67.8 | 82.5 | 17 / 35 | 4995 |
| 6 | 1 | 69.7 | 88.2 | 20 / 35 | 5324 |
| 7 | 1 | 69.3 | 86.8 | 18 / 35 | 5322 |
| 8 | 1 | 65.8 | 77.9 | 10 / 35 | 5113 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| darkcanuck.B26354 1.06 | 92 | 74% |
| oog.melee.Capulet 1.2 | 48 | 69% |
| stelo.PastFuture 2.3.2 | 34 | 68% |
| intruder.PrairieWolf 2.61 | 14 | 71% |
| tripphippy.Alice 1.1 | 13 | 77% |
| fowl3628800.LightningBolt 2.6.0 | 2 | 100% |
| ntc.Opposite 1.5 | 1 | 100% |

Hadur died in 133 of 280 rounds, at a mean tick of 962. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| darkcanuck.B26354 1.06 | 54 | 41% | 113 |
| oog.melee.Capulet 1.2 | 28 | 21% | 63 |
| stelo.PastFuture 2.3.2 | 25 | 19% | 50 |
| tripphippy.Alice 1.1 | 14 | 11% | 23 |
| intruder.PrairieWolf 2.61 | 7 | 5% | 21 |
| fowl3628800.LightningBolt 2.6.0 | 2 | 2% | 5 |
| ntc.Opposite 1.5 | 2 | 2% | 3 |
| GarmBox.Anger 1.0 | 1 | 1% | 1 |

Posture (Hadur's M records, 266 rounds): 204092 melee ticks, 76742 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 47 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 47 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 3.

Targeting waves (266 rounds): 56619 sent, 50974 reached their opponent, 9157 virtual hits (18.0% of those reached).

## Melee bench: F31

hadur117.Hadur 3.27mcdw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 1593 over 8 battles (199.1 per battle, most in one battle 232). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.8 | 81.9 | 110 / 280 | 2.63 | 17.3% | 36875 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mcdw | 1.4 | 17.3% | 110 |
| abc.Shadow 3.84i | 1.6 | 17.1% | 97 |
| gh.mini.Griezel 0.2 | 3.3 | 13.3% | 47 |
| d414.nano.Quantum 1.0.0 | 4.4 | 11.2% | 10 |
| spinnercat.micro.Tyger 0.1 | 4.5 | 10.8% | 9 |
| gh.nano.Grofvuil 0.2 | 6.0 | 8.4% | 5 |
| timmit.nano.TimDog 0.33 | 7.1 | 7.1% | 2 |
| fm.mammillarias 1.3 | 8.3 | 5.3% | 0 |
| Gecko.ultimateGeckoBot 1.0 | 9.0 | 5.0% | 0 |
| tlp.ThreeLeggedPig 1 | 9.5 | 4.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 65.6 | 79.7 | 8 / 35 | 4614 |
| 2 | 1 | 69.1 | 87.3 | 19 / 35 | 5037 |
| 3 | 1 | 67.8 | 82.9 | 15 / 35 | 4871 |
| 4 | 1 | 67.1 | 84.1 | 15 / 35 | 4486 |
| 5 | 2 | 66.3 | 80.3 | 15 / 35 | 4461 |
| 6 | 1 | 67.0 | 81.6 | 15 / 35 | 4777 |
| 7 | 2 | 64.3 | 77.1 | 10 / 35 | 3869 |
| 8 | 1 | 67.2 | 81.9 | 13 / 35 | 4760 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| abc.Shadow 3.84i | 76 | 62% |
| gh.mini.Griezel 0.2 | 51 | 69% |
| d414.nano.Quantum 1.0.0 | 17 | 82% |
| spinnercat.micro.Tyger 0.1 | 12 | 92% |
| gh.nano.Grofvuil 0.2 | 3 | 100% |
| timmit.nano.TimDog 0.33 | 1 | 0% |

Hadur died in 170 of 280 rounds, at a mean tick of 818. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| abc.Shadow 3.84i | 67 | 39% | 111 |
| gh.mini.Griezel 0.2 | 42 | 25% | 80 |
| d414.nano.Quantum 1.0.0 | 20 | 12% | 33 |
| spinnercat.micro.Tyger 0.1 | 16 | 9% | 25 |
| gh.nano.Grofvuil 0.2 | 15 | 9% | 20 |
| timmit.nano.TimDog 0.33 | 6 | 4% | 6 |
| fm.mammillarias 1.3 | 4 | 2% | 5 |

Posture (Hadur's M records, 268 rounds): 199078 melee ticks, 52135 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 621 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (268 rounds): longest scan gap while four or more were alive 214 ticks (268 rounds over 8); rounds whose longest gap at any count was over 8: 268; robots dropped as dead without a death event: 10.

Targeting waves (268 rounds): 60331 sent, 54088 reached their opponent, 9048 virtual hits (16.7% of those reached).

## Melee bench: F32

hadur117.Hadur 3.27mcdw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 1236 over 8 battles (154.5 per battle, most in one battle 197). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.5 | 93.5 | 211 / 280 | 1.58 | 20.4% | 43794 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mcdw | 1.0 | 20.4% | 211 |
| kawigi.sbf.FloodHT 0.9.2 | 2.0 | 14.3% | 37 |
| apc.botM 3.0 | 3.3 | 11.6% | 15 |
| lxx.ConceptA 0.8 | 4.1 | 10.5% | 4 |
| vjik.UnViolation 1.1 | 4.6 | 9.7% | 5 |
| bayen.UbaMicro 1.4 | 6.1 | 8.3% | 1 |
| panzer.Panzer 0.2 | 7.4 | 7.2% | 0 |
| yk.JahMicro 1.0 | 8.0 | 6.7% | 5 |
| conscience.Electron 1.3g | 8.5 | 6.6% | 0 |
| donjezza.Jezza 1.0 | 10.0 | 4.6% | 2 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.4 | 89.2 | 24 / 35 | 5595 |
| 2 | 1 | 71.0 | 94.9 | 30 / 35 | 5276 |
| 3 | 1 | 69.5 | 88.6 | 24 / 35 | 5538 |
| 4 | 1 | 71.5 | 96.5 | 30 / 35 | 5402 |
| 5 | 1 | 71.9 | 98.1 | 29 / 35 | 5867 |
| 6 | 1 | 69.2 | 91.7 | 21 / 35 | 5195 |
| 7 | 1 | 71.2 | 94.6 | 28 / 35 | 5696 |
| 8 | 1 | 70.0 | 94.6 | 25 / 35 | 5225 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kawigi.sbf.FloodHT 0.9.2 | 137 | 83% |
| apc.botM 3.0 | 41 | 85% |
| lxx.ConceptA 0.8 | 24 | 88% |
| vjik.UnViolation 1.1 | 15 | 100% |
| yk.JahMicro 1.0 | 10 | 70% |
| bayen.UbaMicro 1.4 | 8 | 88% |
| donjezza.Jezza 1.0 | 8 | 88% |
| panzer.Panzer 0.2 | 5 | 100% |

Hadur died in 71 of 280 rounds, at a mean tick of 803. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kawigi.sbf.FloodHT 0.9.2 | 26 | 37% | 122 |
| apc.botM 3.0 | 16 | 23% | 56 |
| lxx.ConceptA 0.8 | 15 | 21% | 34 |
| bayen.UbaMicro 1.4 | 6 | 8% | 16 |
| yk.JahMicro 1.0 | 3 | 4% | 10 |
| vjik.UnViolation 1.1 | 2 | 3% | 32 |
| donjezza.Jezza 1.0 | 1 | 1% | 4 |
| panzer.Panzer 0.2 | 1 | 1% | 4 |
| conscience.Electron 1.3g | 1 | 1% | 1 |

Posture (Hadur's M records, 265 rounds): 161640 melee ticks, 83438 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 337 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 233 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 6.

Targeting waves (265 rounds): 52301 sent, 46166 reached their opponent, 8667 virtual hits (18.8% of those reached).

## Melee bench: F33

hadur117.Hadur 3.27mcdw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 1579 over 8 battles (197.4 per battle, most in one battle 221). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.9 | 92.1 | 199 / 280 | 1.71 | 21.2% | 47697 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mcdw | 1.0 | 21.2% | 199 |
| maribo.Quester 0.3 | 2.0 | 16.0% | 39 |
| sheldor.melee.nano.NaturalScience 1.2.1 | 3.5 | 12.5% | 16 |
| gre.svman4.Leonidas 1.3.2 | 4.0 | 11.2% | 14 |
| labg.Cataclysm 2.05 | 4.5 | 10.1% | 11 |
| baal.nano.N 1.42 | 6.4 | 8.3% | 0 |
| kinsen.melee.Angsaichmophobia 1.8c | 6.6 | 7.7% | 1 |
| zyx.micro.Ant 1.1 | 8.3 | 5.4% | 0 |
| sanja.First 0.1 | 8.8 | 4.7% | 0 |
| com.blogspot.malinkody.DestrobotMalin 1.0 | 10.0 | 3.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.2 | 91.4 | 23 / 35 | 5538 |
| 2 | 1 | 70.6 | 86.7 | 21 / 35 | 5770 |
| 3 | 1 | 72.4 | 93.0 | 25 / 35 | 5923 |
| 4 | 1 | 72.2 | 94.0 | 26 / 35 | 5786 |
| 5 | 1 | 70.4 | 87.0 | 21 / 35 | 5751 |
| 6 | 1 | 72.2 | 94.3 | 26 / 35 | 5934 |
| 7 | 1 | 73.8 | 96.2 | 31 / 35 | 6531 |
| 8 | 1 | 72.8 | 94.0 | 26 / 35 | 6464 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| maribo.Quester 0.3 | 107 | 87% |
| sheldor.melee.nano.NaturalScience 1.2.1 | 46 | 91% |
| gre.svman4.Leonidas 1.3.2 | 32 | 91% |
| labg.Cataclysm 2.05 | 19 | 95% |
| kinsen.melee.Angsaichmophobia 1.8c | 9 | 100% |
| baal.nano.N 1.42 | 5 | 100% |
| zyx.micro.Ant 1.1 | 2 | 100% |
| sanja.First 0.1 | 1 | 100% |

Hadur died in 81 of 280 rounds, at a mean tick of 907. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| maribo.Quester 0.3 | 31 | 38% | 118 |
| gre.svman4.Leonidas 1.3.2 | 22 | 27% | 41 |
| sheldor.melee.nano.NaturalScience 1.2.1 | 14 | 17% | 64 |
| labg.Cataclysm 2.05 | 5 | 6% | 24 |
| kinsen.melee.Angsaichmophobia 1.8c | 4 | 5% | 8 |
| baal.nano.N 1.42 | 2 | 2% | 13 |
| zyx.micro.Ant 1.1 | 2 | 2% | 5 |
| sanja.First 0.1 | 1 | 1% | 5 |
| com.blogspot.malinkody.DestrobotMalin 1.0 | 0 | 0% | 2 |

Posture (Hadur's M records, 266 rounds): 217953 melee ticks, 72719 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 909 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 394 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 2.

Targeting waves (266 rounds): 66907 sent, 60692 reached their opponent, 9171 virtual hits (15.1% of those reached).

## Melee bench: F34

hadur117.Hadur 3.27mcdw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 1022 over 8 battles (127.8 per battle, most in one battle 147). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.8 | 91.7 | 178 / 280 | 1.75 | 20.7% | 51379 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mcdw | 1.0 | 20.7% | 178 |
| kid.Gladiator .7.2 | 2.3 | 15.7% | 33 |
| stelo.Spread 0.9 | 2.8 | 15.2% | 54 |
| jcs.Seth 1.8 | 4.6 | 10.8% | 12 |
| tcf.Reach 3 | 4.8 | 10.5% | 3 |
| cli.Dancer 1.1 | 5.8 | 9.1% | 2 |
| ratosh.Wesco 1.4 | 6.9 | 7.5% | 0 |
| amk.Punbot.Punbot 0.01 | 8.0 | 4.6% | 0 |
| sample.VelociRobot 1.0 | 9.0 | 3.5% | 0 |
| sample.RamFire 1.0 | 10.0 | 2.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.5 | 86.3 | 18 / 35 | 5678 |
| 2 | 1 | 72.7 | 93.7 | 22 / 35 | 6798 |
| 3 | 1 | 73.4 | 93.0 | 25 / 35 | 7295 |
| 4 | 1 | 72.8 | 93.7 | 23 / 35 | 6970 |
| 5 | 1 | 71.3 | 90.2 | 21 / 35 | 6216 |
| 6 | 1 | 71.0 | 90.2 | 21 / 35 | 6144 |
| 7 | 1 | 72.0 | 93.0 | 22 / 35 | 6209 |
| 8 | 1 | 72.0 | 93.7 | 26 / 35 | 6069 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kid.Gladiator .7.2 | 108 | 82% |
| stelo.Spread 0.9 | 73 | 68% |
| jcs.Seth 1.8 | 26 | 92% |
| tcf.Reach 3 | 6 | 100% |
| ratosh.Wesco 1.4 | 4 | 100% |
| cli.Dancer 1.1 | 3 | 100% |
| sample.VelociRobot 1.0 | 1 | 100% |
| amk.Punbot.Punbot 0.01 | 1 | 100% |

Hadur died in 104 of 280 rounds, at a mean tick of 1017. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| stelo.Spread 0.9 | 43 | 41% | 94 |
| kid.Gladiator .7.2 | 38 | 37% | 105 |
| jcs.Seth 1.8 | 10 | 10% | 44 |
| tcf.Reach 3 | 5 | 5% | 13 |
| ratosh.Wesco 1.4 | 3 | 3% | 11 |
| cli.Dancer 1.1 | 2 | 2% | 10 |
| amk.Punbot.Punbot 0.01 | 1 | 1% | 1 |
2 death(s) with no robot to name.

Posture (Hadur's M records, 265 rounds): 214328 melee ticks, 117816 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 464 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 113 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 4.

Targeting waves (265 rounds): 63378 sent, 57420 reached their opponent, 9889 virtual hits (17.2% of those reached).

## Melee bench: F35

hadur117.Hadur 3.27mcdw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 768 over 8 battles (96.0 per battle, most in one battle 107). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.6 | 86.2 | 106 / 280 | 2.24 | 17.6% | 35961 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| cz.libors.Ogi v1 | 1.1 | 18.5% | 138 |
| hadur117.Hadur 3.27mcdw | 1.9 | 17.6% | 106 |
| gh.mini.Gruwel 0.9 | 3.6 | 12.6% | 19 |
| dmh.robocode.robot.BlackDeath 9.2 | 3.9 | 12.0% | 12 |
| rz.HawkOnFire 0.1 | 4.5 | 11.8% | 4 |
| wit.Chuliath 1.0 | 6.4 | 6.6% | 0 |
| amk.ShizzleStiX.ShizzleStiX 0.6 | 7.1 | 6.0% | 0 |
| myl.nano.KomoriNinja 1.1 | 8.0 | 5.5% | 1 |
| dans.Cinnamon 1.2 | 9.1 | 4.8% | 0 |
| stelo.MyAgileRobot 0.2 | 9.4 | 4.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 66.8 | 82.5 | 13 / 35 | 4477 |
| 2 | 2 | 68.4 | 89.2 | 13 / 35 | 4672 |
| 3 | 1 | 68.2 | 89.2 | 15 / 35 | 4415 |
| 4 | 2 | 68.0 | 87.0 | 14 / 35 | 4483 |
| 5 | 2 | 68.9 | 90.2 | 16 / 35 | 4728 |
| 6 | 2 | 65.5 | 79.7 | 11 / 35 | 4153 |
| 7 | 2 | 67.3 | 86.3 | 12 / 35 | 4436 |
| 8 | 2 | 67.5 | 85.4 | 12 / 35 | 4597 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| cz.libors.Ogi v1 | 140 | 47% |
| gh.mini.Gruwel 0.9 | 29 | 76% |
| rz.HawkOnFire 0.1 | 12 | 83% |
| dmh.robocode.robot.BlackDeath 9.2 | 11 | 64% |
| amk.ShizzleStiX.ShizzleStiX 0.6 | 1 | 100% |

Hadur died in 174 of 280 rounds, at a mean tick of 1023. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| cz.libors.Ogi v1 | 104 | 60% | 172 |
| gh.mini.Gruwel 0.9 | 25 | 14% | 47 |
| dmh.robocode.robot.BlackDeath 9.2 | 22 | 13% | 27 |
| rz.HawkOnFire 0.1 | 12 | 7% | 21 |
| stelo.MyAgileRobot 0.2 | 4 | 2% | 5 |
| amk.ShizzleStiX.ShizzleStiX 0.6 | 4 | 2% | 5 |
| wit.Chuliath 1.0 | 2 | 1% | 2 |
| myl.nano.KomoriNinja 1.1 | 1 | 1% | 1 |

Posture (Hadur's M records, 266 rounds): 189890 melee ticks, 130674 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 458 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 241 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 1.

Targeting waves (266 rounds): 56083 sent, 49767 reached their opponent, 7491 virtual hits (15.1% of those reached).

## Melee bench: F36

hadur117.Hadur 3.27mcdw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 1483 over 8 battles (185.4 per battle, most in one battle 217). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.1 | 96.6 | 240 / 280 | 1.31 | 23.2% | 56696 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mcdw | 1.0 | 23.2% | 240 |
| alpha.RainingFire 1.0 | 2.9 | 12.1% | 7 |
| bzdp.Pansy 2.1 | 3.1 | 11.8% | 11 |
| mz.Cork 0.1 | 3.6 | 11.4% | 8 |
| bvh.micro.Freya 0.3 | 4.5 | 10.8% | 12 |
| bvh.mini.Fenrir 0.39 | 6.3 | 9.5% | 1 |
| m3thos.Eva02 0.7.1 | 6.6 | 9.5% | 1 |
| dl.BetterWalls 1.0 | 8.3 | 4.5% | 0 |
| squidM.TentalceMeleeNano 1.1 | 9.0 | 3.9% | 0 |
| sample.MyFirstRobot 1.0 | 9.8 | 3.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.3 | 98.1 | 31 / 35 | 6998 |
| 2 | 1 | 73.7 | 95.6 | 30 / 35 | 6890 |
| 3 | 1 | 74.3 | 96.5 | 29 / 35 | 7333 |
| 4 | 1 | 74.1 | 98.7 | 31 / 35 | 6711 |
| 5 | 1 | 74.6 | 97.8 | 32 / 35 | 7308 |
| 6 | 1 | 74.0 | 95.2 | 28 / 35 | 7327 |
| 7 | 1 | 75.0 | 99.4 | 33 / 35 | 7425 |
| 8 | 1 | 72.6 | 91.4 | 26 / 35 | 6704 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| mz.Cork 0.1 | 57 | 91% |
| bzdp.Pansy 2.1 | 56 | 96% |
| bvh.micro.Freya 0.3 | 54 | 87% |
| alpha.RainingFire 1.0 | 54 | 91% |
| m3thos.Eva02 0.7.1 | 19 | 100% |
| bvh.mini.Fenrir 0.39 | 17 | 100% |

Hadur died in 40 of 280 rounds, at a mean tick of 853. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| mz.Cork 0.1 | 11 | 28% | 68 |
| bvh.micro.Freya 0.3 | 9 | 23% | 43 |
| bzdp.Pansy 2.1 | 8 | 20% | 63 |
| alpha.RainingFire 1.0 | 8 | 20% | 56 |
| m3thos.Eva02 0.7.1 | 2 | 5% | 27 |
| bvh.mini.Fenrir 0.39 | 2 | 5% | 12 |
| dl.BetterWalls 1.0 | 0 | 0% | 6 |
| squidM.TentalceMeleeNano 1.1 | 0 | 0% | 2 |
| sample.MyFirstRobot 1.0 | 0 | 0% | 2 |

Posture (Hadur's M records, 266 rounds): 189855 melee ticks, 63125 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 56 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 56 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 3.

Targeting waves (266 rounds): 60612 sent, 54705 reached their opponent, 11644 virtual hits (21.3% of those reached).

## Melee bench: F37

hadur117.Hadur 3.27mcdw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 1118 over 8 battles (139.8 per battle, most in one battle 171). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.3 | 88.8 | 217 / 280 | 2.00 | 20.0% | 49990 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mcdw | 1.0 | 20.0% | 217 |
| germ.TheMind .2 | 2.6 | 10.7% | 12 |
| com.syncleus.robocode.Dreadnaught 0.1 | 3.1 | 10.3% | 10 |
| EBBU.Sim2 1.02 | 5.8 | 8.9% | 3 |
| agrach.Dalek 1.0 | 5.9 | 9.0% | 12 |
| lmk.ACPFinal 0.1 | 6.0 | 9.0% | 8 |
| stelo.UntouchableNano 1.3 | 6.5 | 8.8% | 11 |
| mn.nano.perceptual.Impact 1.3.0 | 6.5 | 8.8% | 1 |
| mb.Beast 0.1 | 7.9 | 7.9% | 3 |
| skm.Ryubot 1.0 | 9.8 | 6.7% | 3 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 67.3 | 84.1 | 25 / 35 | 5559 |
| 2 | 1 | 70.1 | 92.1 | 28 / 35 | 6295 |
| 3 | 1 | 70.6 | 91.1 | 31 / 35 | 6634 |
| 4 | 1 | 70.2 | 89.5 | 29 / 35 | 6324 |
| 5 | 1 | 68.6 | 87.9 | 27 / 35 | 5995 |
| 6 | 1 | 69.7 | 91.1 | 25 / 35 | 6502 |
| 7 | 1 | 70.0 | 90.5 | 27 / 35 | 6613 |
| 8 | 1 | 68.1 | 84.4 | 25 / 35 | 6068 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| germ.TheMind .2 | 47 | 94% |
| stelo.UntouchableNano 1.3 | 41 | 90% |
| agrach.Dalek 1.0 | 32 | 100% |
| com.syncleus.robocode.Dreadnaught 0.1 | 31 | 94% |
| lmk.ACPFinal 0.1 | 29 | 86% |
| mb.Beast 0.1 | 19 | 100% |
| EBBU.Sim2 1.02 | 15 | 100% |
| skm.Ryubot 1.0 | 8 | 100% |
| mn.nano.perceptual.Impact 1.3.0 | 8 | 100% |

Hadur died in 64 of 280 rounds, at a mean tick of 393. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| com.syncleus.robocode.Dreadnaught 0.1 | 12 | 19% | 49 |
| mn.nano.perceptual.Impact 1.3.0 | 10 | 16% | 21 |
| agrach.Dalek 1.0 | 8 | 13% | 50 |
| lmk.ACPFinal 0.1 | 8 | 13% | 33 |
| EBBU.Sim2 1.02 | 8 | 13% | 30 |
| germ.TheMind .2 | 8 | 13% | 30 |
| stelo.UntouchableNano 1.3 | 7 | 11% | 38 |
| mb.Beast 0.1 | 2 | 3% | 22 |
| skm.Ryubot 1.0 | 1 | 2% | 4 |

Posture (Hadur's M records, 264 rounds): 120794 melee ticks, 27193 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 271 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 141 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 10.

Targeting waves (264 rounds): 38847 sent, 33000 reached their opponent, 9363 virtual hits (28.4% of those reached).

## Melee bench: F38

hadur117.Hadur 3.27mcdw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 1697 over 8 battles (212.1 per battle, most in one battle 235). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.5 | 91.9 | 203 / 280 | 1.73 | 20.8% | 47972 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mcdw | 1.0 | 20.8% | 203 |
| justin.Mallais 14.0 | 2.0 | 15.1% | 45 |
| bvh.mini.Freya 0.55 | 3.5 | 12.4% | 7 |
| bts.mega.Gnarly 1.4 | 4.0 | 11.6% | 13 |
| cs.Wren 1.0 | 5.0 | 10.4% | 4 |
| kdf.KoulDestroyer 1.0 | 5.5 | 9.7% | 6 |
| davidalves.net.DuelistNanoMelee 1.01 | 7.1 | 6.8% | 1 |
| kawigi.spare.SpareParts 0.7.6nosnd | 7.9 | 5.8% | 1 |
| matt.UnderDark3 2.4.34 | 9.1 | 3.9% | 0 |
| bzdp.BoxCar 2.0 | 9.9 | 3.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.8 | 92.1 | 28 / 35 | 6304 |
| 2 | 1 | 72.1 | 92.7 | 27 / 35 | 6323 |
| 3 | 1 | 70.1 | 89.5 | 22 / 35 | 5582 |
| 4 | 1 | 70.7 | 91.1 | 26 / 35 | 5536 |
| 5 | 1 | 72.0 | 93.3 | 27 / 35 | 6187 |
| 6 | 1 | 72.8 | 95.2 | 29 / 35 | 6259 |
| 7 | 1 | 70.9 | 91.1 | 21 / 35 | 5688 |
| 8 | 1 | 71.4 | 90.2 | 23 / 35 | 6093 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| justin.Mallais 14.0 | 115 | 87% |
| bts.mega.Gnarly 1.4 | 45 | 84% |
| bvh.mini.Freya 0.55 | 33 | 97% |
| cs.Wren 1.0 | 16 | 100% |
| kdf.KoulDestroyer 1.0 | 11 | 100% |
| kawigi.spare.SpareParts 0.7.6nosnd | 4 | 100% |
| matt.UnderDark3 2.4.34 | 1 | 100% |
| davidalves.net.DuelistNanoMelee 1.01 | 1 | 100% |

Hadur died in 77 of 280 rounds, at a mean tick of 745. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| justin.Mallais 14.0 | 32 | 42% | 125 |
| bts.mega.Gnarly 1.4 | 12 | 16% | 57 |
| bvh.mini.Freya 0.55 | 12 | 16% | 35 |
| kdf.KoulDestroyer 1.0 | 11 | 14% | 22 |
| cs.Wren 1.0 | 3 | 4% | 22 |
| kawigi.spare.SpareParts 0.7.6nosnd | 3 | 4% | 9 |
| davidalves.net.DuelistNanoMelee 1.01 | 2 | 3% | 4 |
| matt.UnderDark3 2.4.34 | 1 | 1% | 3 |
| bzdp.BoxCar 2.0 | 1 | 1% | 2 |

Posture (Hadur's M records, 265 rounds): 174876 melee ticks, 61930 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 51 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 51 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 15.

Targeting waves (265 rounds): 54302 sent, 47822 reached their opponent, 9903 virtual hits (20.7% of those reached).

## Melee bench: F39

hadur117.Hadur 3.27mcdw against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 812 over 8 battles (101.5 per battle, most in one battle 120). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.2 | 96.0 | 230 / 280 | 1.32 | 24.8% | 54630 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mcdw | 1.0 | 24.8% | 230 |
| bvh.fry.Freya 0.82 | 2.0 | 15.9% | 16 |
| az.Ololobot 0.2.4 | 3.0 | 13.1% | 31 |
| winamp32.micro.MicroMacro 1.0 | 4.4 | 9.4% | 2 |
| gimp.GimpBot 0.1 | 5.3 | 8.8% | 0 |
| apollokidd.ApolloKidd 0.9 | 5.4 | 8.6% | 0 |
| stelo.SoRobotNanoMelee 1.2 | 7.6 | 6.8% | 1 |
| whitesquare.robots.SkynetAdvanced 1.1 | 7.9 | 6.6% | 0 |
| dcs.Eater_of_Worlds 1.1.3-A | 8.5 | 5.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.8 | 92.9 | 25 / 35 | 7166 |
| 2 | 1 | 74.2 | 97.1 | 31 / 35 | 7275 |
| 3 | 1 | 73.9 | 98.2 | 30 / 35 | 7049 |
| 4 | 1 | 74.3 | 98.2 | 31 / 35 | 7075 |
| 5 | 1 | 72.3 | 95.7 | 28 / 35 | 6346 |
| 6 | 1 | 73.4 | 95.4 | 29 / 35 | 6963 |
| 7 | 1 | 72.1 | 95.4 | 28 / 35 | 6316 |
| 8 | 1 | 72.3 | 95.4 | 28 / 35 | 6440 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| bvh.fry.Freya 0.82 | 116 | 91% |
| az.Ololobot 0.2.4 | 101 | 83% |
| gimp.GimpBot 0.1 | 15 | 100% |
| winamp32.micro.MicroMacro 1.0 | 14 | 93% |
| dcs.Eater_of_Worlds 1.1.3-A | 4 | 100% |
| apollokidd.ApolloKidd 0.9 | 3 | 100% |
| stelo.SoRobotNanoMelee 1.2 | 3 | 100% |
| whitesquare.robots.SkynetAdvanced 1.1 | 2 | 100% |

Hadur died in 50 of 280 rounds, at a mean tick of 1133. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| az.Ololobot 0.2.4 | 25 | 50% | 118 |
| bvh.fry.Freya 0.82 | 19 | 38% | 85 |
| apollokidd.ApolloKidd 0.9 | 3 | 6% | 9 |
| winamp32.micro.MicroMacro 1.0 | 2 | 4% | 20 |
| gimp.GimpBot 0.1 | 1 | 2% | 28 |
| whitesquare.robots.SkynetAdvanced 1.1 | 0 | 0% | 7 |
| stelo.SoRobotNanoMelee 1.2 | 0 | 0% | 7 |
| dcs.Eater_of_Worlds 1.1.3-A | 0 | 0% | 1 |

Posture (Hadur's M records, 265 rounds): 194175 melee ticks, 108466 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 48 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 48 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 55457 sent, 49992 reached their opponent, 9805 virtual hits (19.6% of those reached).

## Melee bench: F40

hadur117.Hadur 3.27mcdw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 1720 over 8 battles (215.0 per battle, most in one battle 295). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.4 | 95.2 | 230 / 280 | 1.43 | 22.4% | 52417 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mcdw | 1.0 | 22.4% | 230 |
| kawigi.mini.Coriantumr 1.1 | 2.3 | 13.8% | 14 |
| kano.gamma.KanoGamma 1.8 | 3.0 | 12.7% | 20 |
| mz.AntiGrav 1.0 | 4.5 | 10.8% | 3 |
| Polkwane.SmashMelee 1.0 | 4.5 | 10.4% | 7 |
| stelo.Randomness 1.0 | 6.0 | 9.3% | 4 |
| alpha.BlackIce 1.0 | 6.8 | 8.4% | 2 |
| amk.superstrike.SuperStrike 0.3 | 8.0 | 6.2% | 0 |
| testantiswapgun.AntiSwap 1.0 | 9.0 | 3.4% | 0 |
| sample.Corners 1.0 | 10.0 | 2.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.7 | 96.2 | 30 / 35 | 6572 |
| 2 | 1 | 74.2 | 96.5 | 29 / 35 | 7148 |
| 3 | 1 | 72.7 | 93.7 | 26 / 35 | 6470 |
| 4 | 1 | 73.0 | 92.7 | 28 / 35 | 6646 |
| 5 | 1 | 73.2 | 94.3 | 29 / 35 | 6587 |
| 6 | 1 | 73.0 | 95.6 | 28 / 35 | 6175 |
| 7 | 1 | 73.2 | 95.2 | 28 / 35 | 6504 |
| 8 | 1 | 73.8 | 97.5 | 32 / 35 | 6315 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kawigi.mini.Coriantumr 1.1 | 89 | 92% |
| kano.gamma.KanoGamma 1.8 | 66 | 89% |
| mz.AntiGrav 1.0 | 37 | 97% |
| Polkwane.SmashMelee 1.0 | 24 | 96% |
| stelo.Randomness 1.0 | 22 | 91% |
| alpha.BlackIce 1.0 | 7 | 86% |
| amk.superstrike.SuperStrike 0.3 | 4 | 100% |

Hadur died in 50 of 280 rounds, at a mean tick of 848. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kano.gamma.KanoGamma 1.8 | 15 | 30% | 82 |
| kawigi.mini.Coriantumr 1.1 | 13 | 26% | 85 |
| alpha.BlackIce 1.0 | 8 | 16% | 23 |
| Polkwane.SmashMelee 1.0 | 7 | 14% | 23 |
| stelo.Randomness 1.0 | 3 | 6% | 30 |
| mz.AntiGrav 1.0 | 3 | 6% | 25 |
| amk.superstrike.SuperStrike 0.3 | 1 | 2% | 8 |
| testantiswapgun.AntiSwap 1.0 | 0 | 0% | 2 |
| sample.Corners 1.0 | 0 | 0% | 2 |

Posture (Hadur's M records, 264 rounds): 195496 melee ticks, 58170 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 81 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 81 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 6.

Targeting waves (264 rounds): 59536 sent, 53282 reached their opponent, 10925 virtual hits (20.5% of those reached).

## Melee bench: F41

hadur117.Hadur 3.27mcdw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 895 over 8 battles (111.9 per battle, most in one battle 131). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.3 | 89.6 | 168 / 280 | 1.94 | 19.6% | 42260 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mcdw | 1.0 | 19.6% | 168 |
| eem.EvBotNG v12.8 | 2.0 | 15.7% | 70 |
| ary.Swarm 1.1 | 3.3 | 13.4% | 17 |
| lessonz.robocode.Oz 0.5.0 | 4.0 | 12.5% | 15 |
| simonton.nano.MeleeSeed 1.8 | 4.8 | 10.7% | 10 |
| shrub.Silver v048 | 6.0 | 8.8% | 1 |
| zyx.nano.Ant 1.1 | 7.0 | 7.1% | 0 |
| jsal.Jsalbot 1.0 | 8.1 | 5.3% | 1 |
| stelo.Mirror 1.1 | 8.9 | 4.8% | 0 |
| acogdev.alpha 0.2 | 10.0 | 2.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.9 | 85.4 | 14 / 35 | 5254 |
| 2 | 1 | 70.6 | 90.8 | 20 / 35 | 5349 |
| 3 | 1 | 69.7 | 89.5 | 20 / 35 | 5201 |
| 4 | 1 | 71.1 | 92.4 | 23 / 35 | 5541 |
| 5 | 1 | 70.6 | 89.2 | 23 / 35 | 5269 |
| 6 | 1 | 69.6 | 86.7 | 20 / 35 | 5218 |
| 7 | 1 | 71.2 | 91.4 | 24 / 35 | 5357 |
| 8 | 1 | 70.8 | 91.4 | 24 / 35 | 5071 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.EvBotNG v12.8 | 114 | 74% |
| lessonz.robocode.Oz 0.5.0 | 42 | 86% |
| ary.Swarm 1.1 | 34 | 91% |
| simonton.nano.MeleeSeed 1.8 | 16 | 88% |
| shrub.Silver v048 | 2 | 100% |
| stelo.Mirror 1.1 | 1 | 100% |

Hadur died in 113 of 280 rounds, at a mean tick of 961. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.EvBotNG v12.8 | 49 | 43% | 137 |
| ary.Swarm 1.1 | 24 | 21% | 54 |
| lessonz.robocode.Oz 0.5.0 | 23 | 20% | 45 |
| simonton.nano.MeleeSeed 1.8 | 12 | 11% | 30 |
| stelo.Mirror 1.1 | 2 | 2% | 3 |
| shrub.Silver v048 | 1 | 1% | 5 |
| zyx.nano.Ant 1.1 | 1 | 1% | 2 |
| acogdev.alpha 0.2 | 1 | 1% | 1 |
| jsal.Jsalbot 1.0 | 0 | 0% | 3 |

Posture (Hadur's M records, 266 rounds): 199762 melee ticks, 102591 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 72 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 72 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 62103 sent, 55817 reached their opponent, 8650 virtual hits (15.5% of those reached).

## Melee bench: F42

hadur117.Hadur 3.27mcdw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 1143 over 8 battles (142.9 per battle, most in one battle 186). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.9 | 93.5 | 225 / 280 | 1.59 | 22.2% | 57806 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mcdw | 1.0 | 22.2% | 225 |
| wompi.Wallaby 5.1 | 2.1 | 14.7% | 29 |
| maribo.mini.MiniQuester 0.1 | 3.0 | 13.3% | 11 |
| ara.Shera 0.88 | 3.9 | 11.9% | 12 |
| amz.NanoClone 1.41 | 5.0 | 9.5% | 1 |
| dsw.StaticD 1.0 | 6.3 | 7.1% | 2 |
| maribo.IotaCT 1.1 | 7.6 | 5.9% | 0 |
| mme.NikeEnhanced 2.0 | 8.0 | 5.6% | 0 |
| stelo.MirrorMicro 1.0 | 8.3 | 5.5% | 0 |
| de.simpleworks.robocode.bots.swiBot 1.1 | 9.9 | 4.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.7 | 95.2 | 30 / 35 | 7617 |
| 2 | 1 | 72.1 | 92.7 | 27 / 35 | 6793 |
| 3 | 1 | 73.0 | 92.7 | 26 / 35 | 7603 |
| 4 | 1 | 72.4 | 93.0 | 27 / 35 | 7014 |
| 5 | 1 | 72.6 | 91.4 | 30 / 35 | 7061 |
| 6 | 1 | 73.4 | 95.6 | 29 / 35 | 7201 |
| 7 | 1 | 73.0 | 92.4 | 28 / 35 | 7244 |
| 8 | 1 | 73.2 | 94.6 | 28 / 35 | 7273 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| wompi.Wallaby 5.1 | 134 | 95% |
| maribo.mini.MiniQuester 0.1 | 71 | 93% |
| ara.Shera 0.88 | 23 | 83% |
| dsw.StaticD 1.0 | 7 | 86% |
| amz.NanoClone 1.41 | 4 | 100% |
| stelo.MirrorMicro 1.0 | 1 | 100% |
| mme.NikeEnhanced 2.0 | 1 | 100% |

Hadur died in 56 of 280 rounds, at a mean tick of 824. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| wompi.Wallaby 5.1 | 20 | 36% | 123 |
| maribo.mini.MiniQuester 0.1 | 15 | 27% | 86 |
| ara.Shera 0.88 | 14 | 25% | 42 |
| dsw.StaticD 1.0 | 3 | 5% | 14 |
| amz.NanoClone 1.41 | 2 | 4% | 8 |
| stelo.MirrorMicro 1.0 | 1 | 2% | 4 |
| de.simpleworks.robocode.bots.swiBot 1.1 | 1 | 2% | 2 |
| maribo.IotaCT 1.1 | 0 | 0% | 1 |

Posture (Hadur's M records, 268 rounds): 200139 melee ticks, 68469 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 42 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (268 rounds): longest scan gap while four or more were alive 42 ticks (268 rounds over 8); rounds whose longest gap at any count was over 8: 268; robots dropped as dead without a death event: 7.

Targeting waves (268 rounds): 61140 sent, 55188 reached their opponent, 12156 virtual hits (22.0% of those reached).

## Melee bench: F43

hadur117.Hadur 3.27mcdw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 832 over 8 battles (104.0 per battle, most in one battle 124). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.2 | 84.3 | 94 / 280 | 2.41 | 18.1% | 42277 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| jk.melee.Neuromancer 7.12 | 1.3 | 19.5% | 152 |
| hadur117.Hadur 3.27mcdw | 1.8 | 18.1% | 94 |
| brainfade.melee.Dusk 0.44 | 3.3 | 12.8% | 28 |
| dummy.micro.Sparrow 2.5 | 4.1 | 11.6% | 4 |
| wcsv.melee.EngineerMelee 0.1 | 4.6 | 11.1% | 3 |
| Krabb.akim2.Akim2 1.1b | 6.3 | 8.6% | 0 |
| jab.DiamondStealer 5 | 7.1 | 7.4% | 0 |
| mz.NanoGod 2.02 | 7.6 | 7.1% | 1 |
| cvt.Firsty 1.0 | 9.0 | 3.5% | 0 |
| sample.SittingDuck 1.0 | 10.0 | 0.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 68.7 | 83.2 | 12 / 35 | 5026 |
| 2 | 2 | 69.8 | 87.3 | 14 / 35 | 5449 |
| 3 | 2 | 69.6 | 84.8 | 9 / 35 | 5706 |
| 4 | 1 | 69.5 | 84.4 | 14 / 35 | 5174 |
| 5 | 2 | 69.4 | 86.7 | 11 / 35 | 5415 |
| 6 | 2 | 67.8 | 80.0 | 9 / 35 | 4957 |
| 7 | 2 | 67.7 | 80.3 | 8 / 35 | 5049 |
| 8 | 1 | 70.9 | 87.6 | 17 / 35 | 5501 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| jk.melee.Neuromancer 7.12 | 116 | 41% |
| brainfade.melee.Dusk 0.44 | 37 | 81% |
| dummy.micro.Sparrow 2.5 | 11 | 91% |
| wcsv.melee.EngineerMelee 0.1 | 5 | 60% |
| Krabb.akim2.Akim2 1.1b | 2 | 100% |
| mz.NanoGod 2.02 | 2 | 50% |
| jab.DiamondStealer 5 | 1 | 100% |

Hadur died in 188 of 280 rounds, at a mean tick of 1440. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| jk.melee.Neuromancer 7.12 | 116 | 62% | 164 |
| brainfade.melee.Dusk 0.44 | 24 | 13% | 52 |
| dummy.micro.Sparrow 2.5 | 16 | 9% | 26 |
| wcsv.melee.EngineerMelee 0.1 | 15 | 8% | 19 |
| mz.NanoGod 2.02 | 8 | 4% | 9 |
| jab.DiamondStealer 5 | 3 | 2% | 4 |
| Krabb.akim2.Akim2 1.1b | 2 | 1% | 4 |
| cvt.Firsty 1.0 | 2 | 1% | 2 |
2 death(s) with no robot to name.

Posture (Hadur's M records, 267 rounds): 204370 melee ticks, 216023 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 25 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 25 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 2.

Targeting waves (267 rounds): 61101 sent, 54740 reached their opponent, 9068 virtual hits (16.6% of those reached).

## Melee bench: F44

hadur117.Hadur 3.27mcdw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 2235 over 8 battles (279.4 per battle, most in one battle 319). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.0 | 94.0 | 213 / 280 | 1.54 | 22.2% | 55643 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mcdw | 1.0 | 22.2% | 213 |
| stelo.Liblix 0.3.1 | 2.4 | 15.5% | 43 |
| tzu.TheArtOfWar 1.2 | 2.6 | 14.6% | 21 |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 4.4 | 9.1% | 1 |
| disan.Chair 2.2.0 | 5.9 | 7.8% | 0 |
| wompi.Quokka 1.6 | 6.0 | 7.5% | 1 |
| stf.PanzerGeneral 0.1 | 6.8 | 7.1% | 2 |
| jwirde.Gort 2.0 | 7.0 | 7.1% | 0 |
| sample.Crazy 1.0 | 9.5 | 4.4% | 0 |
| amk.jointstrike.JointStrike 0.2 | 9.5 | 4.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.3 | 93.3 | 26 / 35 | 7192 |
| 2 | 1 | 73.1 | 95.2 | 27 / 35 | 6963 |
| 3 | 1 | 73.5 | 96.8 | 28 / 35 | 6793 |
| 4 | 1 | 70.7 | 85.4 | 22 / 35 | 6493 |
| 5 | 1 | 72.5 | 92.1 | 25 / 35 | 6966 |
| 6 | 1 | 72.4 | 94.6 | 26 / 35 | 6547 |
| 7 | 1 | 74.1 | 96.8 | 29 / 35 | 7330 |
| 8 | 1 | 74.3 | 98.1 | 30 / 35 | 7359 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| stelo.Liblix 0.3.1 | 117 | 88% |
| tzu.TheArtOfWar 1.2 | 97 | 90% |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 7 | 100% |
| disan.Chair 2.2.0 | 6 | 100% |
| wompi.Quokka 1.6 | 4 | 100% |
| jwirde.Gort 2.0 | 2 | 100% |
| amk.jointstrike.JointStrike 0.2 | 2 | 100% |
| stf.PanzerGeneral 0.1 | 1 | 100% |
| sample.Crazy 1.0 | 1 | 100% |

Hadur died in 68 of 280 rounds, at a mean tick of 883. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| stelo.Liblix 0.3.1 | 31 | 46% | 137 |
| tzu.TheArtOfWar 1.2 | 19 | 28% | 87 |
| stf.PanzerGeneral 0.1 | 6 | 9% | 11 |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 4 | 6% | 13 |
| jwirde.Gort 2.0 | 4 | 6% | 11 |
| disan.Chair 2.2.0 | 1 | 1% | 9 |
| amk.jointstrike.JointStrike 0.2 | 1 | 1% | 4 |
| wompi.Quokka 1.6 | 1 | 1% | 4 |
| sample.Crazy 1.0 | 0 | 0% | 4 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 265 rounds): 194921 melee ticks, 67497 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 590 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 354 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 5.

Targeting waves (265 rounds): 62621 sent, 56709 reached their opponent, 11435 virtual hits (20.2% of those reached).

## Melee bench: F45

hadur117.Hadur 3.27mcdw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 1432 over 8 battles (179.0 per battle, most in one battle 203). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.2 | 93.2 | 185 / 280 | 1.61 | 21.8% | 52774 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mcdw | 1.0 | 21.8% | 185 |
| jje.BagPuss 1.2 | 2.1 | 12.6% | 9 |
| eem.IWillFireNoBullet v2.8 | 3.3 | 11.1% | 70 |
| myl.nano.Graviton 1.10 | 4.1 | 10.4% | 1 |
| sul.Lunar 1.1 | 5.0 | 10.0% | 7 |
| fm.claire 1.7 | 6.5 | 8.7% | 1 |
| hvilela.HVilela 0.9 | 6.9 | 8.5% | 0 |
| pez.mini.ChironexFleckeri 0.5 | 7.1 | 8.3% | 4 |
| wit.Deep7 2.0 | 9.0 | 5.1% | 3 |
| abud.ThirdRobo 1.0 | 10.0 | 3.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.0 | 88.6 | 17 / 35 | 6675 |
| 2 | 1 | 73.3 | 96.2 | 27 / 35 | 6805 |
| 3 | 1 | 72.3 | 94.9 | 24 / 35 | 6448 |
| 4 | 1 | 72.1 | 92.7 | 23 / 35 | 6785 |
| 5 | 1 | 72.9 | 96.5 | 27 / 35 | 6468 |
| 6 | 1 | 70.4 | 89.2 | 18 / 35 | 6156 |
| 7 | 1 | 72.7 | 94.3 | 23 / 35 | 6778 |
| 8 | 1 | 72.6 | 93.3 | 26 / 35 | 6659 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.IWillFireNoBullet v2.8 | 92 | 48% |
| jje.BagPuss 1.2 | 58 | 90% |
| myl.nano.Graviton 1.10 | 44 | 98% |
| sul.Lunar 1.1 | 23 | 91% |
| pez.mini.ChironexFleckeri 0.5 | 11 | 82% |
| fm.claire 1.7 | 10 | 90% |
| wit.Deep7 2.0 | 4 | 75% |
| hvilela.HVilela 0.9 | 3 | 100% |

Hadur died in 96 of 280 rounds, at a mean tick of 1645. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.IWillFireNoBullet v2.8 | 50 | 52% | 0 |
| jje.BagPuss 1.2 | 18 | 19% | 91 |
| sul.Lunar 1.1 | 7 | 7% | 69 |
| myl.nano.Graviton 1.10 | 7 | 7% | 48 |
| fm.claire 1.7 | 6 | 6% | 19 |
| pez.mini.ChironexFleckeri 0.5 | 5 | 5% | 21 |
| hvilela.HVilela 0.9 | 2 | 2% | 11 |
| wit.Deep7 2.0 | 1 | 1% | 8 |
| abud.ThirdRobo 1.0 | 0 | 0% | 7 |

Posture (Hadur's M records, 264 rounds): 241038 melee ticks, 115601 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 64 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 64 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 3.

Targeting waves (264 rounds): 72212 sent, 66171 reached their opponent, 10798 virtual hits (16.3% of those reached).

## Melee bench: F46

hadur117.Hadur 3.27mcdw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 1289 over 8 battles (161.1 per battle, most in one battle 192). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.7 | 87.6 | 137 / 280 | 2.12 | 18.4% | 40559 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mcdw | 1.1 | 18.4% | 137 |
| kc.mini.Mirage 0.2 | 2.3 | 16.1% | 64 |
| rsalesc.melee.Medina 0.4.5 | 2.6 | 16.0% | 70 |
| mz.MicroSheep 1.0 | 4.5 | 10.4% | 1 |
| cx.Princess 1.0 | 4.9 | 9.8% | 7 |
| sadoner.killer 0.2 | 5.6 | 9.3% | 1 |
| arthord.NanoSatanMelee Beta | 7.0 | 7.0% | 1 |
| jeremyreeder.collective.Prophet 5 | 8.1 | 5.3% | 0 |
| kurios.DOSexe .9a | 8.9 | 4.9% | 0 |
| mbro.Detektor3 0.1.1 | 10.0 | 2.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.2 | 93.0 | 19 / 35 | 5417 |
| 2 | 1 | 69.1 | 90.8 | 19 / 35 | 4992 |
| 3 | 1 | 67.6 | 81.9 | 15 / 35 | 5038 |
| 4 | 2 | 66.7 | 80.6 | 13 / 35 | 4726 |
| 5 | 1 | 70.7 | 93.0 | 23 / 35 | 5430 |
| 6 | 1 | 68.7 | 87.6 | 18 / 35 | 5048 |
| 7 | 1 | 67.9 | 87.3 | 12 / 35 | 4727 |
| 8 | 1 | 68.5 | 86.3 | 18 / 35 | 5181 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kc.mini.Mirage 0.2 | 92 | 78% |
| rsalesc.melee.Medina 0.4.5 | 69 | 59% |
| cx.Princess 1.0 | 16 | 81% |
| mz.MicroSheep 1.0 | 10 | 100% |
| arthord.NanoSatanMelee Beta | 1 | 0% |
| sadoner.killer 0.2 | 1 | 100% |

Hadur died in 144 of 280 rounds, at a mean tick of 980. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rsalesc.melee.Medina 0.4.5 | 61 | 42% | 109 |
| kc.mini.Mirage 0.2 | 48 | 33% | 113 |
| arthord.NanoSatanMelee Beta | 10 | 7% | 11 |
| cx.Princess 1.0 | 9 | 6% | 16 |
| sadoner.killer 0.2 | 9 | 6% | 14 |
| mz.MicroSheep 1.0 | 5 | 3% | 13 |
| mbro.Detektor3 0.1.1 | 1 | 1% | 3 |
| jeremyreeder.collective.Prophet 5 | 0 | 0% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 265 rounds): 192746 melee ticks, 124905 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 65 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 65 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 6.

Targeting waves (265 rounds): 54105 sent, 47826 reached their opponent, 7331 virtual hits (15.3% of those reached).

