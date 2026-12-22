# Bench suite: melee-census-317.txt

## Melee bench: F01

hadur117.Hadur 3.27mc against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 1425 over 8 battles (178.1 per battle, most in one battle 205). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.4 | 91.3 | 164 / 280 | 1.79 | 19.7% | 46229 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mc | 1.1 | 19.7% | 164 |
| voidious.Diamond 1.8.28 | 1.9 | 18.5% | 95 |
| sgp.JollyNinja 3.53 | 3.0 | 11.4% | 16 |
| simonton.nano.WeekendObsession_Melee 1.0 | 4.4 | 10.6% | 2 |
| lorneswork.Predator 1.0 | 5.3 | 9.9% | 2 |
| mz.MicroGodMelee 1 | 5.4 | 9.7% | 1 |
| adt.Ar2 1.0 | 7.0 | 7.5% | 1 |
| kawigi.sbf.FloodSonnet 0.9 | 8.4 | 5.2% | 0 |
| skm.butterfly 1.0 | 8.6 | 4.7% | 0 |
| mym.EdgeStalker 1.0 | 10.0 | 2.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.8 | 89.2 | 20 / 35 | 5535 |
| 2 | 1 | 70.9 | 93.0 | 22 / 35 | 5825 |
| 3 | 1 | 71.8 | 93.7 | 26 / 35 | 6053 |
| 4 | 1 | 71.2 | 91.7 | 21 / 35 | 6273 |
| 5 | 1 | 70.5 | 93.7 | 23 / 35 | 5542 |
| 6 | 2 | 68.5 | 88.6 | 11 / 35 | 5377 |
| 7 | 1 | 70.4 | 92.4 | 25 / 35 | 5497 |
| 8 | 1 | 69.7 | 87.9 | 16 / 35 | 6127 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| voidious.Diamond 1.8.28 | 186 | 65% |
| sgp.JollyNinja 3.53 | 26 | 73% |
| simonton.nano.WeekendObsession_Melee 1.0 | 9 | 100% |
| mz.MicroGodMelee 1 | 7 | 86% |
| lorneswork.Predator 1.0 | 6 | 100% |
| adt.Ar2 1.0 | 3 | 100% |

Hadur died in 117 of 280 rounds, at a mean tick of 1378. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| voidious.Diamond 1.8.28 | 76 | 65% | 202 |
| sgp.JollyNinja 3.53 | 21 | 18% | 35 |
| simonton.nano.WeekendObsession_Melee 1.0 | 7 | 6% | 16 |
| lorneswork.Predator 1.0 | 5 | 4% | 12 |
| mz.MicroGodMelee 1 | 4 | 3% | 9 |
| adt.Ar2 1.0 | 3 | 3% | 6 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 265 rounds): 183420 melee ticks, 378270 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 277 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 275 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 8.

Targeting waves (265 rounds): 56590 sent, 50082 reached their opponent, 9417 virtual hits (18.8% of those reached).

## Melee bench: F02

hadur117.Hadur 3.27mc against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 2694 over 8 battles (336.8 per battle, most in one battle 390). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.5 | 89.5 | 170 / 280 | 1.95 | 20.2% | 45567 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mc | 1.0 | 20.2% | 170 |
| pulsar.PulsarMax 0.8.9 | 2.3 | 14.5% | 53 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 3.0 | 13.0% | 26 |
| lrem.micro.SpikeSoldier 0.4 | 3.8 | 11.3% | 3 |
| com.cohesiva.robocode.ManOwaR 1.0 | 5.0 | 10.0% | 9 |
| fnc.bandit.Bandit 5.2.0 | 6.9 | 7.8% | 2 |
| sch.Simone 0.3d | 7.0 | 7.4% | 7 |
| Noran.BitchingElk 0.054 | 7.1 | 7.7% | 9 |
| stelo.PatternRobot 1.0 | 9.0 | 4.9% | 1 |
| fullsail.SweetTea 1.1 | 10.0 | 3.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.8 | 86.3 | 18 / 35 | 5752 |
| 2 | 1 | 71.1 | 93.0 | 21 / 35 | 5771 |
| 3 | 1 | 70.9 | 92.4 | 23 / 35 | 5465 |
| 4 | 1 | 70.3 | 87.3 | 24 / 35 | 5690 |
| 5 | 1 | 70.4 | 89.5 | 22 / 35 | 5454 |
| 6 | 1 | 70.7 | 89.8 | 22 / 35 | 5781 |
| 7 | 1 | 71.3 | 92.4 | 22 / 35 | 6014 |
| 8 | 1 | 69.2 | 85.1 | 18 / 35 | 5640 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| pulsar.PulsarMax 0.8.9 | 81 | 68% |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 55 | 80% |
| com.cohesiva.robocode.ManOwaR 1.0 | 30 | 90% |
| lrem.micro.SpikeSoldier 0.4 | 17 | 94% |
| Noran.BitchingElk 0.054 | 14 | 79% |
| sch.Simone 0.3d | 13 | 85% |
| fnc.bandit.Bandit 5.2.0 | 6 | 83% |
| stelo.PatternRobot 1.0 | 1 | 100% |

Hadur died in 111 of 280 rounds, at a mean tick of 939. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pulsar.PulsarMax 0.8.9 | 44 | 40% | 91 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 25 | 23% | 65 |
| lrem.micro.SpikeSoldier 0.4 | 14 | 13% | 30 |
| com.cohesiva.robocode.ManOwaR 1.0 | 12 | 11% | 39 |
| sch.Simone 0.3d | 7 | 6% | 22 |
| Noran.BitchingElk 0.054 | 4 | 4% | 17 |
| fnc.bandit.Bandit 5.2.0 | 4 | 4% | 11 |
| stelo.PatternRobot 1.0 | 1 | 1% | 5 |

Posture (Hadur's M records, 266 rounds): 216371 melee ticks, 64133 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 472 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 332 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 9.

Targeting waves (266 rounds): 74634 sent, 68378 reached their opponent, 11508 virtual hits (16.8% of those reached).

## Melee bench: F03

hadur117.Hadur 3.27mc against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 895 over 8 battles (111.9 per battle, most in one battle 142). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.1 | 96.4 | 251 / 280 | 1.32 | 22.5% | 58743 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mc | 1.0 | 22.5% | 251 |
| radnor.DoctorBob 1.42 | 2.4 | 13.5% | 5 |
| kawigi.nano.Lib 1.0 | 2.8 | 13.1% | 12 |
| vuen.Cake 2.51 | 3.9 | 12.3% | 7 |
| urdos.URDOS 1.3 | 5.4 | 8.4% | 2 |
| adt.Ar1 2.1 | 5.9 | 7.7% | 1 |
| oa.weak.FlyMk1 0.1 | 7.3 | 6.4% | 1 |
| ghent.ArthurPanzergon 1.0.0 | 7.8 | 6.1% | 0 |
| de.simpleworks.robocode.bots.swiBot 1.0 | 9.1 | 5.3% | 1 |
| bwbaugh.nano.Tirunculus 0.0.0a | 9.6 | 4.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.7 | 98.7 | 32 / 35 | 7451 |
| 2 | 1 | 72.6 | 94.6 | 30 / 35 | 7287 |
| 3 | 1 | 73.7 | 98.4 | 32 / 35 | 7314 |
| 4 | 1 | 73.0 | 98.7 | 33 / 35 | 7218 |
| 5 | 1 | 73.4 | 98.1 | 33 / 35 | 7319 |
| 6 | 1 | 71.3 | 91.4 | 28 / 35 | 6959 |
| 7 | 1 | 72.1 | 91.4 | 28 / 35 | 7322 |
| 8 | 1 | 74.6 | 100.0 | 35 / 35 | 7873 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| vuen.Cake 2.51 | 104 | 97% |
| radnor.DoctorBob 1.42 | 79 | 100% |
| kawigi.nano.Lib 1.0 | 66 | 94% |
| adt.Ar1 2.1 | 5 | 100% |
| ghent.ArthurPanzergon 1.0.0 | 2 | 100% |
| oa.weak.FlyMk1 0.1 | 2 | 100% |

Hadur died in 29 of 280 rounds, at a mean tick of 679. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| vuen.Cake 2.51 | 7 | 24% | 115 |
| kawigi.nano.Lib 1.0 | 6 | 21% | 44 |
| radnor.DoctorBob 1.42 | 5 | 17% | 78 |
| urdos.URDOS 1.3 | 3 | 10% | 9 |
| bwbaugh.nano.Tirunculus 0.0.0a | 3 | 10% | 3 |
| adt.Ar1 2.1 | 2 | 7% | 10 |
| oa.weak.FlyMk1 0.1 | 2 | 7% | 10 |
| ghent.ArthurPanzergon 1.0.0 | 1 | 3% | 3 |
| de.simpleworks.robocode.bots.swiBot 1.0 | 0 | 0% | 5 |

Posture (Hadur's M records, 265 rounds): 162592 melee ticks, 56374 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 49 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 49 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 6.

Targeting waves (265 rounds): 48529 sent, 42114 reached their opponent, 11995 virtual hits (28.5% of those reached).

## Melee bench: F04

hadur117.Hadur 3.27mc against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 1955 over 8 battles (244.4 per battle, most in one battle 275). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.7 | 90.0 | 94 / 280 | 1.90 | 19.5% | 50891 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 21.3% | 162 |
| hadur117.Hadur 3.27mc | 2.0 | 19.5% | 94 |
| apc.LeeroyJenkins2 1.0 | 3.0 | 13.4% | 12 |
| TNT.TNT 0.99.1 | 4.3 | 10.5% | 9 |
| josago.Jorgito 0.16 | 4.8 | 9.3% | 1 |
| css.Delitioner 0.11 | 6.4 | 7.0% | 1 |
| tj.zombie1n 1.0.1 | 6.6 | 6.3% | 0 |
| rampancy.Durandal 2.1d | 8.0 | 5.6% | 0 |
| spin.Bugstard 0.012b | 9.5 | 3.7% | 1 |
| sp.Nanos.Ember 1.1 | 9.5 | 3.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 71.6 | 93.0 | 15 / 35 | 6516 |
| 2 | 2 | 71.5 | 91.4 | 14 / 35 | 6771 |
| 3 | 2 | 70.3 | 89.2 | 12 / 35 | 6070 |
| 4 | 2 | 70.7 | 88.6 | 13 / 35 | 6485 |
| 5 | 2 | 70.3 | 89.8 | 13 / 35 | 6204 |
| 6 | 2 | 70.2 | 89.8 | 7 / 35 | 6203 |
| 7 | 2 | 71.1 | 89.8 | 13 / 35 | 6527 |
| 8 | 2 | 69.6 | 87.9 | 7 / 35 | 6115 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 201 | 36% |
| apc.LeeroyJenkins2 1.0 | 18 | 56% |
| TNT.TNT 0.99.1 | 17 | 53% |
| josago.Jorgito 0.16 | 3 | 67% |
| css.Delitioner 0.11 | 1 | 100% |

Hadur died in 186 of 280 rounds, at a mean tick of 2536. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 137 | 74% | 210 |
| apc.LeeroyJenkins2 1.0 | 25 | 13% | 33 |
| TNT.TNT 0.99.1 | 13 | 7% | 23 |
| josago.Jorgito 0.16 | 8 | 4% | 10 |
| tj.zombie1n 1.0.1 | 2 | 1% | 2 |
| css.Delitioner 0.11 | 1 | 1% | 2 |

Posture (Hadur's M records, 264 rounds): 237649 melee ticks, 490791 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 1007 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 481 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 10.

Targeting waves (264 rounds): 72023 sent, 65629 reached their opponent, 9946 virtual hits (15.2% of those reached).

## Melee bench: F05

hadur117.Hadur 3.27mc against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 1704 over 8 battles (213.0 per battle, most in one battle 253). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.2 | 80.8 | 74 / 280 | 2.73 | 16.5% | 36762 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| cb.fire.Firestarter 2.0f | 1.6 | 17.6% | 124 |
| justin.DemonicRage 3.4 | 1.9 | 16.6% | 61 |
| hadur117.Hadur 3.27mc | 2.5 | 16.5% | 74 |
| wompi.Numbat 2.1 | 4.0 | 12.3% | 17 |
| ms.Ares 0.19 | 5.3 | 9.4% | 2 |
| axeBots.HataMoto 3.09 | 5.8 | 9.0% | 2 |
| supersample.SuperBoxBot 1.0 | 7.1 | 5.7% | 0 |
| davidalves.net.DuelistMicroMelee 1.4 | 8.0 | 5.0% | 0 |
| Queens_teamrobot.UltraRazor 1.0 | 9.4 | 3.9% | 0 |
| GarmBox.Oranges 1.0 | 9.5 | 4.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 3 | 64.7 | 76.8 | 8 / 35 | 4338 |
| 2 | 2 | 67.3 | 81.0 | 12 / 35 | 5188 |
| 3 | 3 | 65.1 | 77.1 | 7 / 35 | 4277 |
| 4 | 1 | 68.0 | 86.0 | 14 / 35 | 4917 |
| 5 | 2 | 66.4 | 81.0 | 9 / 35 | 4774 |
| 6 | 3 | 66.5 | 85.1 | 8 / 35 | 4496 |
| 7 | 3 | 66.2 | 81.6 | 7 / 35 | 4470 |
| 8 | 3 | 65.4 | 78.1 | 9 / 35 | 4302 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| cb.fire.Firestarter 2.0f | 63 | 25% |
| justin.DemonicRage 3.4 | 59 | 59% |
| wompi.Numbat 2.1 | 18 | 83% |
| ms.Ares 0.19 | 5 | 100% |
| axeBots.HataMoto 3.09 | 4 | 75% |

Hadur died in 206 of 280 rounds, at a mean tick of 1091. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| cb.fire.Firestarter 2.0f | 77 | 37% | 98 |
| justin.DemonicRage 3.4 | 69 | 33% | 99 |
| wompi.Numbat 2.1 | 26 | 13% | 38 |
| axeBots.HataMoto 3.09 | 16 | 8% | 19 |
| ms.Ares 0.19 | 13 | 6% | 20 |
| supersample.SuperBoxBot 1.0 | 4 | 2% | 5 |
| davidalves.net.DuelistMicroMelee 1.4 | 1 | 0% | 1 |

Posture (Hadur's M records, 267 rounds): 196964 melee ticks, 125220 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 794 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 276 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 7.

Targeting waves (267 rounds): 59419 sent, 52609 reached their opponent, 8691 virtual hits (16.5% of those reached).

## Melee bench: F06

hadur117.Hadur 3.27mc against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 1502 over 8 battles (187.8 per battle, most in one battle 215). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.9 | 92.5 | 215 / 280 | 1.68 | 21.2% | 48691 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mc | 1.0 | 21.2% | 215 |
| jekl.StoneGhost 0.7 | 2.1 | 14.6% | 23 |
| origin.SleepSiphon 1.7b | 3.0 | 13.1% | 18 |
| pe.minimelee.SandboxMiniMelee 1.1 | 4.1 | 11.5% | 11 |
| mld.Wisdom 1.0 | 4.9 | 9.9% | 3 |
| gg.Wolverine 2.0 | 5.9 | 8.5% | 3 |
| ers.nano.hawk.HawkLA 3.0m | 7.0 | 7.0% | 7 |
| spinnercat.Omen 1.0 | 8.5 | 5.7% | 0 |
| DBall.NUKE 0.1 | 8.5 | 5.9% | 0 |
| sample.Fire 1.0 | 10.0 | 2.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.8 | 92.7 | 27 / 35 | 5936 |
| 2 | 1 | 70.5 | 89.2 | 22 / 35 | 5685 |
| 3 | 1 | 73.1 | 95.2 | 30 / 35 | 6569 |
| 4 | 1 | 72.2 | 95.6 | 28 / 35 | 6017 |
| 5 | 1 | 72.6 | 94.0 | 26 / 35 | 6357 |
| 6 | 1 | 71.5 | 90.8 | 27 / 35 | 5848 |
| 7 | 1 | 71.3 | 89.5 | 26 / 35 | 5969 |
| 8 | 1 | 72.3 | 93.0 | 29 / 35 | 6310 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| jekl.StoneGhost 0.7 | 93 | 90% |
| origin.SleepSiphon 1.7b | 78 | 97% |
| pe.minimelee.SandboxMiniMelee 1.1 | 29 | 79% |
| gg.Wolverine 2.0 | 17 | 100% |
| ers.nano.hawk.HawkLA 3.0m | 9 | 67% |
| mld.Wisdom 1.0 | 7 | 100% |
| DBall.NUKE 0.1 | 2 | 100% |

Hadur died in 65 of 280 rounds, at a mean tick of 777. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| jekl.StoneGhost 0.7 | 17 | 26% | 89 |
| origin.SleepSiphon 1.7b | 14 | 22% | 81 |
| pe.minimelee.SandboxMiniMelee 1.1 | 12 | 18% | 43 |
| mld.Wisdom 1.0 | 8 | 12% | 19 |
| ers.nano.hawk.HawkLA 3.0m | 7 | 11% | 17 |
| gg.Wolverine 2.0 | 3 | 5% | 18 |
| DBall.NUKE 0.1 | 3 | 5% | 10 |
| spinnercat.Omen 1.0 | 1 | 2% | 2 |

Posture (Hadur's M records, 266 rounds): 189134 melee ticks, 64768 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 55 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 55 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 19.

Targeting waves (266 rounds): 57185 sent, 50759 reached their opponent, 11718 virtual hits (23.1% of those reached).

## Melee bench: F07

hadur117.Hadur 3.27mc against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 1511 over 8 battles (188.9 per battle, most in one battle 206). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.1 | 95.1 | 208 / 280 | 1.44 | 22.3% | 57588 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mc | 1.0 | 22.3% | 208 |
| rtk.Tachikoma 1.0 | 2.5 | 16.0% | 31 |
| rsalesc.melee.Monk 0.3.6c | 2.5 | 16.0% | 22 |
| oog.melee.CapuletDroid 1.1 | 4.4 | 11.3% | 11 |
| franzor.Lizt 1.3.1 | 4.6 | 10.8% | 8 |
| lrem.micro.MoggFanatic 0.2 | 6.3 | 7.9% | 0 |
| exauge.GateKeeper 1.1.121g | 6.8 | 7.1% | 0 |
| skm.PateranBotlock2 1.0 | 8.0 | 4.4% | 0 |
| sample.Target 1.0 | 9.3 | 2.3% | 0 |
| drd.Dreadknoght 0.9 | 9.8 | 1.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 75.1 | 95.9 | 28 / 35 | 7929 |
| 2 | 1 | 73.4 | 94.9 | 24 / 35 | 6857 |
| 3 | 1 | 73.1 | 93.0 | 24 / 35 | 6655 |
| 4 | 1 | 73.8 | 95.6 | 27 / 35 | 6686 |
| 5 | 1 | 74.3 | 95.9 | 27 / 35 | 7349 |
| 6 | 1 | 74.1 | 95.2 | 25 / 35 | 7219 |
| 7 | 1 | 75.0 | 97.5 | 28 / 35 | 7747 |
| 8 | 1 | 73.8 | 92.7 | 25 / 35 | 7146 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rtk.Tachikoma 1.0 | 119 | 81% |
| rsalesc.melee.Monk 0.3.6c | 57 | 84% |
| franzor.Lizt 1.3.1 | 36 | 83% |
| oog.melee.CapuletDroid 1.1 | 36 | 94% |

Hadur died in 72 of 280 rounds, at a mean tick of 1374. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rtk.Tachikoma 1.0 | 39 | 54% | 128 |
| rsalesc.melee.Monk 0.3.6c | 17 | 24% | 91 |
| franzor.Lizt 1.3.1 | 8 | 11% | 4 |
| oog.melee.CapuletDroid 1.1 | 7 | 10% | 46 |
| exauge.GateKeeper 1.1.121g | 1 | 1% | 6 |
| lrem.micro.MoggFanatic 0.2 | 0 | 0% | 2 |
| skm.PateranBotlock2 1.0 | 0 | 0% | 1 |
| drd.Dreadknoght 0.9 | 0 | 0% | 1 |

Posture (Hadur's M records, 264 rounds): 236942 melee ticks, 190663 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 41 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 41 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 3.

Targeting waves (264 rounds): 68908 sent, 62635 reached their opponent, 12422 virtual hits (19.8% of those reached).

## Melee bench: F08

hadur117.Hadur 3.27mc against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 3110 over 8 battles (388.8 per battle, most in one battle 471). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.4 | 94.4 | 215 / 280 | 1.51 | 21.2% | 45586 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mc | 1.0 | 21.2% | 215 |
| tm.Yuugao 1.0 | 2.4 | 12.9% | 22 |
| shrub.Vapour v159 | 2.8 | 12.5% | 17 |
| Krabb.sliNk.Garm 0.9u | 4.0 | 10.9% | 14 |
| com.spp.robocode.MostlyHarmless 010 | 5.1 | 9.7% | 5 |
| m3thos.Eva00 1.1 | 6.3 | 8.5% | 3 |
| jwst.DAD.DarkAndDarker 1.1 | 6.6 | 8.2% | 2 |
| qualidafial.MajorDick 1.0.1 | 8.0 | 6.5% | 1 |
| SHAM.WOW 1.4 | 9.4 | 4.7% | 0 |
| zyx.nano.BacillusComma 1.0 | 9.5 | 4.9% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.7 | 92.4 | 24 / 35 | 5477 |
| 2 | 1 | 72.2 | 97.1 | 29 / 35 | 5834 |
| 3 | 1 | 71.7 | 96.2 | 28 / 35 | 5464 |
| 4 | 1 | 70.5 | 91.1 | 27 / 35 | 5423 |
| 5 | 1 | 72.5 | 97.5 | 29 / 35 | 5993 |
| 6 | 1 | 71.2 | 91.4 | 26 / 35 | 5906 |
| 7 | 1 | 70.5 | 92.4 | 23 / 35 | 5677 |
| 8 | 1 | 72.1 | 96.8 | 29 / 35 | 5812 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| tm.Yuugao 1.0 | 74 | 85% |
| shrub.Vapour v159 | 71 | 85% |
| Krabb.sliNk.Garm 0.9u | 37 | 78% |
| com.spp.robocode.MostlyHarmless 010 | 36 | 97% |
| m3thos.Eva00 1.1 | 11 | 82% |
| jwst.DAD.DarkAndDarker 1.1 | 10 | 100% |
| qualidafial.MajorDick 1.0.1 | 7 | 100% |
| SHAM.WOW 1.4 | 2 | 100% |

Hadur died in 65 of 280 rounds, at a mean tick of 901. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| tm.Yuugao 1.0 | 19 | 29% | 88 |
| shrub.Vapour v159 | 15 | 23% | 72 |
| Krabb.sliNk.Garm 0.9u | 15 | 23% | 41 |
| com.spp.robocode.MostlyHarmless 010 | 5 | 8% | 33 |
| jwst.DAD.DarkAndDarker 1.1 | 3 | 5% | 16 |
| m3thos.Eva00 1.1 | 3 | 5% | 14 |
| qualidafial.MajorDick 1.0.1 | 3 | 5% | 5 |
| SHAM.WOW 1.4 | 2 | 3% | 7 |
| zyx.nano.BacillusComma 1.0 | 0 | 0% | 2 |

Posture (Hadur's M records, 264 rounds): 190906 melee ticks, 66651 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 58 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 58 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 23.

Targeting waves (264 rounds): 60110 sent, 53501 reached their opponent, 10212 virtual hits (19.1% of those reached).

## Melee bench: F09

hadur117.Hadur 3.27mc against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 2547 over 8 battles (318.4 per battle, most in one battle 385). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.1 | 83.4 | 136 / 280 | 2.49 | 17.6% | 33604 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mc | 1.1 | 17.6% | 136 |
| positive.Portia 1.26e | 1.9 | 16.6% | 90 |
| kc.micro.Figment 1.0 | 3.0 | 13.8% | 27 |
| yagami.Tidus 0.11 | 4.4 | 11.0% | 2 |
| pedersen.Grishnakh 1.0 | 4.9 | 10.2% | 13 |
| mc2.enemy.Original 0.9 | 5.8 | 9.0% | 11 |
| dft.Calliope 5.6 | 7.0 | 7.6% | 1 |
| step.nanoPri 1.0 | 8.4 | 5.4% | 0 |
| robar.nano.Assertive_Melee 0.2 | 9.3 | 4.5% | 0 |
| rdm.Dueler 0.4x | 9.4 | 4.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 66.7 | 81.3 | 15 / 35 | 4168 |
| 2 | 1 | 66.8 | 81.6 | 17 / 35 | 4211 |
| 3 | 1 | 69.8 | 92.1 | 22 / 35 | 4558 |
| 4 | 1 | 68.6 | 90.2 | 20 / 35 | 4136 |
| 5 | 1 | 69.4 | 88.3 | 22 / 35 | 4693 |
| 6 | 1 | 65.2 | 76.8 | 13 / 35 | 4080 |
| 7 | 2 | 63.9 | 74.6 | 10 / 35 | 3943 |
| 8 | 1 | 66.3 | 82.5 | 17 / 35 | 3815 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| positive.Portia 1.26e | 93 | 69% |
| kc.micro.Figment 1.0 | 42 | 83% |
| yagami.Tidus 0.11 | 17 | 100% |
| mc2.enemy.Original 0.9 | 13 | 77% |
| pedersen.Grishnakh 1.0 | 8 | 63% |
| dft.Calliope 5.6 | 4 | 75% |
| rdm.Dueler 0.4x | 2 | 100% |

Hadur died in 144 of 280 rounds, at a mean tick of 810. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| positive.Portia 1.26e | 59 | 41% | 119 |
| kc.micro.Figment 1.0 | 27 | 19% | 66 |
| yagami.Tidus 0.11 | 20 | 14% | 32 |
| mc2.enemy.Original 0.9 | 16 | 11% | 27 |
| pedersen.Grishnakh 1.0 | 12 | 8% | 16 |
| dft.Calliope 5.6 | 6 | 4% | 13 |
| robar.nano.Assertive_Melee 0.2 | 2 | 1% | 3 |
| rdm.Dueler 0.4x | 1 | 1% | 3 |
| step.nanoPri 1.0 | 1 | 1% | 1 |

Posture (Hadur's M records, 268 rounds): 190295 melee ticks, 91976 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 57 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (268 rounds): longest scan gap while four or more were alive 57 ticks (268 rounds over 8); rounds whose longest gap at any count was over 8: 268; robots dropped as dead without a death event: 14.

Targeting waves (268 rounds): 61739 sent, 55326 reached their opponent, 8391 virtual hits (15.2% of those reached).

## Melee bench: F10

hadur117.Hadur 3.27mc against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 1847 over 8 battles (230.9 per battle, most in one battle 282). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.3 | 96.2 | 242 / 280 | 1.35 | 21.6% | 50199 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mc | 1.0 | 21.6% | 242 |
| DTF.Kludgy 1.2b | 2.3 | 13.9% | 15 |
| ne.Chimera 1.2 | 2.9 | 13.0% | 6 |
| ejb.Polaris 1.0.1 | 3.9 | 12.2% | 7 |
| tvv.micro.Antares 1.1.1 | 5.4 | 10.3% | 4 |
| vStar.RAFzilla 2.15 | 5.6 | 9.6% | 2 |
| kurios.DOSexe .9b | 7.4 | 5.6% | 2 |
| sam.Samspin 1.0 | 8.4 | 5.0% | 1 |
| Grystrion.RandomTrackerNOREV 1.0 | 8.6 | 4.8% | 0 |
| donjezza.Muncho 1.0 | 9.6 | 4.0% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.8 | 95.6 | 30 / 35 | 6690 |
| 2 | 1 | 73.1 | 99.7 | 34 / 35 | 6354 |
| 3 | 1 | 71.8 | 94.6 | 29 / 35 | 6044 |
| 4 | 1 | 72.2 | 97.1 | 30 / 35 | 6097 |
| 5 | 1 | 72.8 | 97.5 | 31 / 35 | 6331 |
| 6 | 1 | 71.3 | 91.7 | 28 / 35 | 6215 |
| 7 | 1 | 73.0 | 98.4 | 32 / 35 | 6314 |
| 8 | 1 | 71.6 | 94.6 | 28 / 35 | 6154 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| DTF.Kludgy 1.2b | 88 | 89% |
| ejb.Polaris 1.0.1 | 61 | 98% |
| ne.Chimera 1.2 | 52 | 94% |
| tvv.micro.Antares 1.1.1 | 25 | 96% |
| vStar.RAFzilla 2.15 | 24 | 96% |
| donjezza.Muncho 1.0 | 3 | 100% |
| kurios.DOSexe .9b | 3 | 67% |
| sam.Samspin 1.0 | 1 | 100% |
| Grystrion.RandomTrackerNOREV 1.0 | 1 | 100% |

Hadur died in 38 of 280 rounds, at a mean tick of 814. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| DTF.Kludgy 1.2b | 18 | 47% | 92 |
| ne.Chimera 1.2 | 8 | 21% | 62 |
| ejb.Polaris 1.0.1 | 4 | 11% | 51 |
| vStar.RAFzilla 2.15 | 3 | 8% | 25 |
| tvv.micro.Antares 1.1.1 | 3 | 8% | 21 |
| kurios.DOSexe .9b | 2 | 5% | 14 |
| sam.Samspin 1.0 | 0 | 0% | 7 |
| Grystrion.RandomTrackerNOREV 1.0 | 0 | 0% | 4 |
| donjezza.Muncho 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 265 rounds): 183171 melee ticks, 72198 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 81 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 81 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 7.

Targeting waves (265 rounds): 58467 sent, 52043 reached their opponent, 9696 virtual hits (18.6% of those reached).

## Melee bench: F11

hadur117.Hadur 3.27mc against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 2358 over 8 battles (294.8 per battle, most in one battle 363). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.3 | 87.8 | 148 / 280 | 2.10 | 18.6% | 37335 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mc | 1.0 | 18.6% | 148 |
| rz.Aleph 0.34 | 2.1 | 15.9% | 67 |
| cx.mini.Nimrod 0.55 | 2.9 | 12.7% | 23 |
| djc.DynaBot 0.1.1 | 4.4 | 10.6% | 15 |
| rdt199.Warlord 0.73 | 5.0 | 9.6% | 17 |
| br2.MobyDickBot 1.6 | 6.1 | 8.4% | 8 |
| uji.YellohFellah 1.0 | 6.9 | 7.5% | 3 |
| KiraNL.Chupacabra 0.4 | 7.6 | 6.9% | 0 |
| jeremyreeder.Vincent 2011.12.09 | 9.1 | 5.4% | 0 |
| stelo.MirrorNano 1.3 | 9.9 | 4.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.6 | 90.5 | 23 / 35 | 4902 |
| 2 | 1 | 69.5 | 89.5 | 21 / 35 | 4966 |
| 3 | 1 | 66.9 | 84.1 | 12 / 35 | 4555 |
| 4 | 1 | 66.5 | 83.2 | 16 / 35 | 4505 |
| 5 | 1 | 68.2 | 88.9 | 20 / 35 | 4384 |
| 6 | 1 | 69.6 | 92.7 | 21 / 35 | 4610 |
| 7 | 1 | 68.0 | 87.0 | 18 / 35 | 4674 |
| 8 | 1 | 68.0 | 86.3 | 17 / 35 | 4739 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rz.Aleph 0.34 | 95 | 73% |
| cx.mini.Nimrod 0.55 | 39 | 79% |
| djc.DynaBot 0.1.1 | 22 | 73% |
| rdt199.Warlord 0.73 | 20 | 70% |
| uji.YellohFellah 1.0 | 12 | 92% |
| br2.MobyDickBot 1.6 | 8 | 63% |
| KiraNL.Chupacabra 0.4 | 1 | 100% |
| jeremyreeder.Vincent 2011.12.09 | 1 | 100% |

Hadur died in 133 of 280 rounds, at a mean tick of 896. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rz.Aleph 0.34 | 52 | 39% | 113 |
| cx.mini.Nimrod 0.55 | 31 | 23% | 53 |
| rdt199.Warlord 0.73 | 20 | 15% | 42 |
| djc.DynaBot 0.1.1 | 13 | 10% | 34 |
| br2.MobyDickBot 1.6 | 6 | 5% | 15 |
| uji.YellohFellah 1.0 | 5 | 4% | 12 |
| jeremyreeder.Vincent 2011.12.09 | 3 | 2% | 5 |
| stelo.MirrorNano 1.3 | 1 | 1% | 3 |
| KiraNL.Chupacabra 0.4 | 1 | 1% | 2 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 265 rounds): 203514 melee ticks, 65808 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 49 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 49 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 8.

Targeting waves (265 rounds): 64107 sent, 57629 reached their opponent, 8177 virtual hits (14.2% of those reached).

## Melee bench: F12

hadur117.Hadur 3.27mc against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 2007 over 8 battles (250.9 per battle, most in one battle 283). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.5 | 87.3 | 174 / 280 | 2.14 | 18.8% | 35642 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mc | 1.0 | 18.8% | 174 |
| bts.wiki.RipCurl 0.9b | 2.5 | 13.6% | 35 |
| nat.PallasHawk 1.0 | 2.9 | 12.9% | 36 |
| darkcanuck.Leon 1.01 | 3.6 | 12.3% | 21 |
| brainfade.melee.Genghis 0.36 | 5.1 | 10.4% | 9 |
| jrm.Test0 1.0 | 5.9 | 8.7% | 2 |
| jp.Perpy 16.0 | 7.8 | 6.4% | 1 |
| cs.sheldor.Talon 1.1 | 7.9 | 6.2% | 1 |
| stuff.Vlad 0.1 | 9.1 | 5.3% | 1 |
| jaybot.bots.Oddball 4.0 | 9.3 | 5.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.7 | 87.0 | 23 / 35 | 4650 |
| 2 | 1 | 66.9 | 80.6 | 19 / 35 | 4368 |
| 3 | 1 | 68.4 | 86.0 | 22 / 35 | 4456 |
| 4 | 1 | 68.0 | 86.7 | 22 / 35 | 4217 |
| 5 | 1 | 68.8 | 89.5 | 21 / 35 | 4566 |
| 6 | 1 | 70.3 | 93.0 | 24 / 35 | 4703 |
| 7 | 1 | 67.8 | 87.3 | 20 / 35 | 4237 |
| 8 | 1 | 68.8 | 88.6 | 23 / 35 | 4445 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| nat.PallasHawk 1.0 | 62 | 68% |
| bts.wiki.RipCurl 0.9b | 60 | 82% |
| darkcanuck.Leon 1.01 | 54 | 87% |
| brainfade.melee.Genghis 0.36 | 20 | 90% |
| jaybot.bots.Oddball 4.0 | 7 | 100% |
| jrm.Test0 1.0 | 7 | 86% |
| stuff.Vlad 0.1 | 3 | 100% |
| cs.sheldor.Talon 1.1 | 2 | 50% |
| jp.Perpy 16.0 | 1 | 100% |

Hadur died in 107 of 280 rounds, at a mean tick of 659. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| nat.PallasHawk 1.0 | 30 | 28% | 75 |
| bts.wiki.RipCurl 0.9b | 21 | 20% | 58 |
| brainfade.melee.Genghis 0.36 | 18 | 17% | 35 |
| darkcanuck.Leon 1.01 | 16 | 15% | 72 |
| jrm.Test0 1.0 | 12 | 11% | 21 |
| jp.Perpy 16.0 | 4 | 4% | 7 |
| cs.sheldor.Talon 1.1 | 3 | 3% | 4 |
| stuff.Vlad 0.1 | 2 | 2% | 3 |
| jaybot.bots.Oddball 4.0 | 1 | 1% | 4 |

Posture (Hadur's M records, 266 rounds): 165624 melee ticks, 53450 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 49 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 49 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 15.

Targeting waves (266 rounds): 56026 sent, 49265 reached their opponent, 8270 virtual hits (16.8% of those reached).

## Melee bench: F13

hadur117.Hadur 3.27mc against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 1600 over 8 battles (200.0 per battle, most in one battle 284). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.1 | 83.4 | 130 / 280 | 2.49 | 17.2% | 37111 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mc | 1.1 | 17.2% | 130 |
| mn.Combat 3.25.0 | 2.4 | 15.9% | 79 |
| ags.Glacier 0.2.11 | 2.5 | 16.1% | 47 |
| shinh.Entangled 0.3 | 4.3 | 12.0% | 15 |
| gh.micro.Gruweltje 0.7 | 4.8 | 11.2% | 8 |
| apc.Colossus2 0.17 | 6.1 | 7.9% | 1 |
| stelo.Wang 1.0 | 6.9 | 7.0% | 0 |
| ayk.WallHugger 1.0 | 8.5 | 4.8% | 0 |
| maribo.FollowFire 1 | 8.5 | 4.8% | 0 |
| sample.Tracker 1.0 | 10.0 | 3.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 66.7 | 81.9 | 16 / 35 | 4637 |
| 2 | 1 | 66.0 | 81.3 | 14 / 35 | 4269 |
| 3 | 2 | 65.8 | 81.9 | 11 / 35 | 4135 |
| 4 | 1 | 68.7 | 86.7 | 19 / 35 | 5012 |
| 5 | 1 | 66.3 | 80.3 | 17 / 35 | 4608 |
| 6 | 1 | 68.2 | 84.1 | 16 / 35 | 5114 |
| 7 | 1 | 66.6 | 83.8 | 14 / 35 | 4496 |
| 8 | 1 | 68.6 | 87.3 | 23 / 35 | 4840 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| ags.Glacier 0.2.11 | 67 | 79% |
| mn.Combat 3.25.0 | 66 | 73% |
| shinh.Entangled 0.3 | 22 | 82% |
| gh.micro.Gruweltje 0.7 | 7 | 86% |
| stelo.Wang 1.0 | 3 | 100% |
| apc.Colossus2 0.17 | 2 | 100% |

Hadur died in 150 of 280 rounds, at a mean tick of 761. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| ags.Glacier 0.2.11 | 53 | 35% | 96 |
| mn.Combat 3.25.0 | 39 | 26% | 92 |
| shinh.Entangled 0.3 | 21 | 14% | 37 |
| stelo.Wang 1.0 | 14 | 9% | 20 |
| gh.micro.Gruweltje 0.7 | 12 | 8% | 21 |
| maribo.FollowFire 1 | 7 | 5% | 7 |
| apc.Colossus2 0.17 | 3 | 2% | 5 |
| ayk.WallHugger 1.0 | 1 | 1% | 1 |

Posture (Hadur's M records, 264 rounds): 181062 melee ticks, 80788 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 688 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 344 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 8.

Targeting waves (264 rounds): 52509 sent, 45780 reached their opponent, 7370 virtual hits (16.1% of those reached).

## Melee bench: F14

hadur117.Hadur 3.27mc against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 594 over 8 battles (74.3 per battle, most in one battle 86). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.9 | 97.4 | 256 / 280 | 1.21 | 25.1% | 54031 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mc | 1.0 | 25.1% | 256 |
| simonton.micro.Sprout 1.1.3 | 2.0 | 16.4% | 18 |
| sanyi.mikrobi.Roberto 1.0 | 3.6 | 11.2% | 0 |
| Lo_Ian.Gandalf_V4 4.0 | 4.3 | 10.5% | 0 |
| dmh.robocode.robot.RedDwarf 0.4 | 5.5 | 9.7% | 1 |
| co.edu.usb.rc.LidisTron 1.0 | 5.8 | 9.7% | 1 |
| sheldor.micro.PointInLineRRAL 1.0 | 5.9 | 9.5% | 4 |
| pa.Improved 1.0 | 8.0 | 6.4% | 0 |
| sample.TrackFire 1.0 | 9.0 | 1.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.5 | 95.4 | 33 / 35 | 6534 |
| 2 | 1 | 74.3 | 98.6 | 33 / 35 | 7046 |
| 3 | 1 | 74.6 | 98.9 | 32 / 35 | 7202 |
| 4 | 1 | 74.2 | 98.6 | 34 / 35 | 6862 |
| 5 | 1 | 73.4 | 95.7 | 31 / 35 | 6462 |
| 6 | 1 | 73.6 | 97.9 | 31 / 35 | 6560 |
| 7 | 1 | 73.1 | 96.4 | 30 / 35 | 6463 |
| 8 | 1 | 74.1 | 97.9 | 32 / 35 | 6902 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| simonton.micro.Sprout 1.1.3 | 165 | 95% |
| sanyi.mikrobi.Roberto 1.0 | 39 | 100% |
| sheldor.micro.PointInLineRRAL 1.0 | 29 | 93% |
| co.edu.usb.rc.LidisTron 1.0 | 11 | 91% |
| Lo_Ian.Gandalf_V4 4.0 | 9 | 100% |
| dmh.robocode.robot.RedDwarf 0.4 | 9 | 100% |
| pa.Improved 1.0 | 5 | 100% |

Hadur died in 24 of 280 rounds, at a mean tick of 778. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| simonton.micro.Sprout 1.1.3 | 10 | 42% | 132 |
| sheldor.micro.PointInLineRRAL 1.0 | 6 | 25% | 42 |
| sanyi.mikrobi.Roberto 1.0 | 3 | 13% | 57 |
| Lo_Ian.Gandalf_V4 4.0 | 2 | 8% | 11 |
| co.edu.usb.rc.LidisTron 1.0 | 1 | 4% | 14 |
| pa.Improved 1.0 | 1 | 4% | 10 |
| dmh.robocode.robot.RedDwarf 0.4 | 1 | 4% | 7 |
| sample.TrackFire 1.0 | 0 | 0% | 2 |

Posture (Hadur's M records, 264 rounds): 158617 melee ticks, 69890 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 668 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 226 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 46706 sent, 41133 reached their opponent, 11022 virtual hits (26.8% of those reached).

## Melee bench: F15

hadur117.Hadur 3.27mc against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 2997 over 8 battles (374.6 per battle, most in one battle 417). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.7 | 90.8 | 195 / 280 | 1.83 | 20.4% | 45637 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mc | 1.0 | 20.4% | 195 |
| kawigi.micro.Shiz 1.1 | 2.0 | 13.7% | 22 |
| emp.Yngwie 1.11 | 3.5 | 12.4% | 35 |
| mld.DustBunny 3.8 | 3.8 | 12.2% | 8 |
| cb.nano.Insomnia 1.0 | 5.1 | 10.1% | 5 |
| kawigi.robot.Girl 1.2 | 5.6 | 8.8% | 14 |
| Grystrion.TrackerWO 1.0 | 7.3 | 6.9% | 0 |
| lambdaxy.TBot 0.1 | 7.8 | 6.6% | 0 |
| divineomega.TrialBot 0.003 | 9.3 | 4.5% | 1 |
| com.cgarias.rc.AdvancedTrackerII 1.0 | 9.8 | 4.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.4 | 86.7 | 24 / 35 | 5469 |
| 2 | 1 | 71.2 | 93.0 | 24 / 35 | 5848 |
| 3 | 1 | 72.2 | 94.6 | 27 / 35 | 6011 |
| 4 | 1 | 72.3 | 93.7 | 27 / 35 | 6124 |
| 5 | 1 | 69.5 | 86.0 | 22 / 35 | 5625 |
| 6 | 1 | 72.0 | 93.3 | 27 / 35 | 6054 |
| 7 | 1 | 71.2 | 94.3 | 26 / 35 | 5325 |
| 8 | 1 | 67.9 | 85.1 | 18 / 35 | 5181 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| emp.Yngwie 1.11 | 72 | 82% |
| kawigi.micro.Shiz 1.1 | 52 | 92% |
| mld.DustBunny 3.8 | 30 | 93% |
| kawigi.robot.Girl 1.2 | 29 | 86% |
| cb.nano.Insomnia 1.0 | 27 | 85% |
| divineomega.TrialBot 0.003 | 5 | 80% |
| Grystrion.TrackerWO 1.0 | 3 | 100% |
| lambdaxy.TBot 0.1 | 3 | 100% |
| com.cgarias.rc.AdvancedTrackerII 1.0 | 2 | 100% |

Hadur died in 85 of 280 rounds, at a mean tick of 948. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| emp.Yngwie 1.11 | 28 | 33% | 103 |
| kawigi.micro.Shiz 1.1 | 16 | 19% | 52 |
| cb.nano.Insomnia 1.0 | 14 | 16% | 18 |
| mld.DustBunny 3.8 | 11 | 13% | 59 |
| kawigi.robot.Girl 1.2 | 10 | 12% | 20 |
| divineomega.TrialBot 0.003 | 3 | 4% | 12 |
| lambdaxy.TBot 0.1 | 1 | 1% | 7 |
| Grystrion.TrackerWO 1.0 | 1 | 1% | 5 |
| com.cgarias.rc.AdvancedTrackerII 1.0 | 1 | 1% | 3 |

Posture (Hadur's M records, 266 rounds): 203482 melee ticks, 76300 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 757 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 288 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 18.

Targeting waves (266 rounds): 65343 sent, 58780 reached their opponent, 10060 virtual hits (17.1% of those reached).

## Melee bench: F16

hadur117.Hadur 3.27mc against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 1633 over 8 battles (204.1 per battle, most in one battle 250). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.5 | 93.1 | 210 / 280 | 1.62 | 21.6% | 51418 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mc | 1.0 | 21.6% | 210 |
| gh.Griezel 0.5.2 | 2.0 | 16.2% | 40 |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 3.0 | 13.9% | 4 |
| techdude.forest.FlamingForest 1.1 | 4.1 | 10.3% | 22 |
| bvh.fnr.Fenrir 0.36l | 5.1 | 9.0% | 2 |
| tvv.nano.Polaris 1.2 | 5.8 | 8.7% | 0 |
| stelo.IntrinsicVolatility 1.4 | 7.0 | 7.0% | 0 |
| repositorio.NanoStep 1.0 | 8.6 | 4.8% | 0 |
| asd.Cthulhu 1.3 | 9.0 | 4.3% | 0 |
| divineomega.DivineBot 1.9.4.5 | 9.4 | 4.3% | 2 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.8 | 97.1 | 29 / 35 | 6978 |
| 2 | 1 | 73.8 | 95.2 | 29 / 35 | 6935 |
| 3 | 1 | 72.9 | 94.3 | 27 / 35 | 6629 |
| 4 | 1 | 71.7 | 91.7 | 25 / 35 | 6155 |
| 5 | 1 | 71.2 | 87.6 | 26 / 35 | 6094 |
| 6 | 1 | 71.7 | 93.3 | 23 / 35 | 6070 |
| 7 | 1 | 72.8 | 94.6 | 28 / 35 | 6475 |
| 8 | 1 | 71.6 | 90.8 | 23 / 35 | 6082 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| gh.Griezel 0.5.2 | 126 | 86% |
| techdude.forest.FlamingForest 1.1 | 46 | 89% |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 38 | 92% |
| bvh.fnr.Fenrir 0.36l | 12 | 92% |
| tvv.nano.Polaris 1.2 | 8 | 100% |
| stelo.IntrinsicVolatility 1.4 | 4 | 100% |
| divineomega.DivineBot 1.9.4.5 | 2 | 100% |
| asd.Cthulhu 1.3 | 1 | 100% |

Hadur died in 70 of 280 rounds, at a mean tick of 991. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| gh.Griezel 0.5.2 | 28 | 40% | 128 |
| techdude.forest.FlamingForest 1.1 | 12 | 17% | 54 |
| bvh.fnr.Fenrir 0.36l | 11 | 16% | 17 |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 10 | 14% | 42 |
| asd.Cthulhu 1.3 | 5 | 7% | 7 |
| stelo.IntrinsicVolatility 1.4 | 3 | 4% | 12 |
| repositorio.NanoStep 1.0 | 1 | 1% | 6 |
| divineomega.DivineBot 1.9.4.5 | 0 | 0% | 9 |
| tvv.nano.Polaris 1.2 | 0 | 0% | 5 |

Posture (Hadur's M records, 264 rounds): 221088 melee ticks, 94305 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 33 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 33 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 9.

Targeting waves (264 rounds): 70277 sent, 63898 reached their opponent, 11209 virtual hits (17.5% of those reached).

## Melee bench: F17

hadur117.Hadur 3.27mc against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 2135 over 8 battles (266.9 per battle, most in one battle 302). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.0 | 89.4 | 187 / 280 | 1.95 | 20.5% | 49872 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mc | 1.0 | 20.5% | 187 |
| et.Predator 1.8 | 2.6 | 13.2% | 22 |
| oog.melee.Mercutio 1.0 | 3.1 | 12.6% | 32 |
| cx.BlestPain 1.41 | 3.5 | 12.5% | 29 |
| ahf.NanoAndrew .4 | 5.1 | 10.1% | 7 |
| nic.Nicator 2.4 | 6.0 | 9.3% | 4 |
| maribo.melee.BMV 0.1 | 6.6 | 8.5% | 0 |
| tex.Longbot 0.4 | 8.5 | 5.4% | 0 |
| edu.otg.spr.TheTeacher 1.2 | 8.5 | 5.7% | 0 |
| goblin.Bender 2.4 | 10.0 | 2.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.4 | 87.6 | 24 / 35 | 5999 |
| 2 | 1 | 70.3 | 87.0 | 19 / 35 | 6375 |
| 3 | 1 | 70.8 | 88.9 | 24 / 35 | 6011 |
| 4 | 1 | 72.6 | 94.9 | 29 / 35 | 6294 |
| 5 | 1 | 70.9 | 88.9 | 22 / 35 | 6388 |
| 6 | 1 | 69.4 | 85.4 | 20 / 35 | 5835 |
| 7 | 1 | 72.3 | 92.4 | 26 / 35 | 6662 |
| 8 | 1 | 71.2 | 90.5 | 23 / 35 | 6308 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| et.Predator 1.8 | 73 | 88% |
| oog.melee.Mercutio 1.0 | 64 | 77% |
| cx.BlestPain 1.41 | 56 | 82% |
| ahf.NanoAndrew .4 | 16 | 88% |
| maribo.melee.BMV 0.1 | 7 | 100% |
| edu.otg.spr.TheTeacher 1.2 | 4 | 100% |
| nic.Nicator 2.4 | 3 | 100% |

Hadur died in 94 of 280 rounds, at a mean tick of 915. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| oog.melee.Mercutio 1.0 | 26 | 28% | 73 |
| cx.BlestPain 1.41 | 21 | 22% | 75 |
| et.Predator 1.8 | 20 | 21% | 76 |
| maribo.melee.BMV 0.1 | 10 | 11% | 19 |
| nic.Nicator 2.4 | 6 | 6% | 14 |
| ahf.NanoAndrew .4 | 5 | 5% | 15 |
| edu.otg.spr.TheTeacher 1.2 | 3 | 3% | 5 |
| tex.Longbot 0.4 | 2 | 2% | 3 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 266 rounds): 207062 melee ticks, 134159 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 1028 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 179 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 7.

Targeting waves (266 rounds): 66832 sent, 60455 reached their opponent, 12754 virtual hits (21.1% of those reached).

## Melee bench: F18

hadur117.Hadur 3.27mc against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 2262 over 8 battles (282.8 per battle, most in one battle 336). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.3 | 94.6 | 229 / 280 | 1.44 | 23.3% | 40701 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mc | 1.0 | 23.3% | 229 |
| agd.Mooserwirt2 2.7 | 2.3 | 13.7% | 15 |
| uji.DBH 1.1 | 3.0 | 12.2% | 12 |
| ratosh.Nobo 0.21 | 4.3 | 10.8% | 2 |
| sigterm.Sigterm 1.0 | 5.0 | 10.1% | 9 |
| kawigi.mini.Fhqwhgads 1.1 | 6.0 | 9.0% | 7 |
| spinnercat.Robovirus 2.718 | 6.5 | 8.7% | 4 |
| WarfaJibril.Jibril_Warfa_Andromeda 1.11 | 8.5 | 6.2% | 0 |
| stelo.WangRobot 1.0 | 8.5 | 6.0% | 2 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.5 | 90.0 | 26 / 35 | 4605 |
| 2 | 1 | 71.8 | 96.1 | 31 / 35 | 5027 |
| 3 | 1 | 71.6 | 95.0 | 27 / 35 | 5145 |
| 4 | 1 | 72.0 | 96.1 | 29 / 35 | 5361 |
| 5 | 1 | 71.4 | 95.7 | 29 / 35 | 5037 |
| 6 | 1 | 72.6 | 97.1 | 32 / 35 | 5510 |
| 7 | 1 | 69.8 | 89.6 | 26 / 35 | 4966 |
| 8 | 1 | 71.3 | 96.8 | 29 / 35 | 5050 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| agd.Mooserwirt2 2.7 | 69 | 94% |
| uji.DBH 1.1 | 63 | 92% |
| sigterm.Sigterm 1.0 | 49 | 94% |
| ratosh.Nobo 0.21 | 21 | 95% |
| kawigi.mini.Fhqwhgads 1.1 | 20 | 70% |
| spinnercat.Robovirus 2.718 | 14 | 79% |
| stelo.WangRobot 1.0 | 13 | 100% |
| WarfaJibril.Jibril_Warfa_Andromeda 1.11 | 2 | 100% |

Hadur died in 51 of 280 rounds, at a mean tick of 818. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| uji.DBH 1.1 | 15 | 29% | 53 |
| agd.Mooserwirt2 2.7 | 10 | 20% | 70 |
| sigterm.Sigterm 1.0 | 6 | 12% | 40 |
| kawigi.mini.Fhqwhgads 1.1 | 6 | 12% | 31 |
| ratosh.Nobo 0.21 | 5 | 10% | 36 |
| WarfaJibril.Jibril_Warfa_Andromeda 1.11 | 4 | 8% | 11 |
| spinnercat.Robovirus 2.718 | 3 | 6% | 23 |
| stelo.WangRobot 1.0 | 2 | 4% | 11 |

Posture (Hadur's M records, 263 rounds): 164606 melee ticks, 77804 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 631 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (263 rounds): longest scan gap while four or more were alive 310 ticks (263 rounds over 8); rounds whose longest gap at any count was over 8: 263; robots dropped as dead without a death event: 20.

Targeting waves (263 rounds): 50276 sent, 44596 reached their opponent, 9313 virtual hits (20.9% of those reached).

## Melee bench: F19

hadur117.Hadur 3.27mc against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 1809 over 8 battles (226.1 per battle, most in one battle 294). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.1 | 98.7 | 264 / 280 | 1.12 | 23.0% | 52676 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mc | 1.0 | 23.0% | 264 |
| davidalves.net.DuelistMiniMelee 1.2 | 2.0 | 15.0% | 7 |
| mld.Infinity 2.2 | 3.4 | 12.1% | 4 |
| krillr.mini.JointStrike 2.0.0 | 3.8 | 11.4% | 2 |
| erdnis.Rover 0.3 | 4.9 | 10.3% | 1 |
| patson.PatsonTestBot 1.0 | 6.1 | 8.4% | 1 |
| mbh.Mbh 0.1 | 6.9 | 7.5% | 0 |
| pac.ABC 2.1 | 8.3 | 6.0% | 0 |
| pbg.R2D2 1.0 | 8.8 | 5.3% | 1 |
| pedersen.Moron 2.0 | 10.0 | 1.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.9 | 98.4 | 32 / 35 | 6550 |
| 2 | 1 | 75.3 | 100.0 | 35 / 35 | 7322 |
| 3 | 1 | 74.0 | 99.0 | 33 / 35 | 6381 |
| 4 | 1 | 74.3 | 99.4 | 33 / 35 | 6337 |
| 5 | 1 | 74.1 | 99.4 | 33 / 35 | 6437 |
| 6 | 1 | 73.5 | 96.2 | 32 / 35 | 6610 |
| 7 | 1 | 73.9 | 97.5 | 32 / 35 | 6714 |
| 8 | 1 | 74.0 | 99.4 | 34 / 35 | 6325 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| davidalves.net.DuelistMiniMelee 1.2 | 167 | 98% |
| mld.Infinity 2.2 | 37 | 97% |
| krillr.mini.JointStrike 2.0.0 | 31 | 97% |
| erdnis.Rover 0.3 | 16 | 100% |
| patson.PatsonTestBot 1.0 | 10 | 90% |
| pac.ABC 2.1 | 5 | 100% |
| pbg.R2D2 1.0 | 3 | 100% |
| mbh.Mbh 0.1 | 2 | 100% |

Hadur died in 17 of 280 rounds, at a mean tick of 792. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| davidalves.net.DuelistMiniMelee 1.2 | 8 | 47% | 91 |
| patson.PatsonTestBot 1.0 | 4 | 24% | 31 |
| krillr.mini.JointStrike 2.0.0 | 2 | 12% | 44 |
| erdnis.Rover 0.3 | 2 | 12% | 29 |
| mld.Infinity 2.2 | 1 | 6% | 34 |
| pac.ABC 2.1 | 0 | 0% | 15 |
| mbh.Mbh 0.1 | 0 | 0% | 14 |
| pbg.R2D2 1.0 | 0 | 0% | 8 |

Posture (Hadur's M records, 264 rounds): 165340 melee ticks, 59033 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 315 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 103 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 13.

Targeting waves (264 rounds): 54441 sent, 48165 reached their opponent, 10545 virtual hits (21.9% of those reached).

## Melee bench: F20

hadur117.Hadur 3.27mc against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 2276 over 8 battles (284.5 per battle, most in one battle 339). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.1 | 95.3 | 229 / 280 | 1.42 | 22.5% | 54356 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mc | 1.0 | 22.5% | 229 |
| trm.Wrekt 1.1.6.f | 2.0 | 14.9% | 22 |
| fwb.Nine 1.0.1 | 3.8 | 10.9% | 10 |
| nz.jdc.nano.GridFu 1.0 | 4.1 | 10.5% | 3 |
| catcat20.Rabbit 0.001 | 4.3 | 10.5% | 15 |
| m3thos.mini.Eva01 0.5.5 | 6.0 | 8.8% | 0 |
| bayen.nut.Squirrel 1.615 | 7.4 | 6.8% | 1 |
| ntc.ControlledChaos 1.1.4 | 8.1 | 5.6% | 0 |
| djdjdj.NanoSkunk10 1.0 | 8.4 | 5.6% | 0 |
| sample.MyFirstJuniorRobot 1.0 | 10.0 | 3.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.6 | 94.0 | 27 / 35 | 6784 |
| 2 | 1 | 72.6 | 93.7 | 28 / 35 | 6665 |
| 3 | 1 | 73.9 | 96.8 | 29 / 35 | 6948 |
| 4 | 1 | 72.5 | 94.3 | 27 / 35 | 6579 |
| 5 | 1 | 72.8 | 95.9 | 29 / 35 | 6395 |
| 6 | 1 | 74.5 | 98.1 | 32 / 35 | 7364 |
| 7 | 1 | 73.8 | 97.1 | 31 / 35 | 6851 |
| 8 | 1 | 72.5 | 92.7 | 26 / 35 | 6770 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| trm.Wrekt 1.1.6.f | 120 | 93% |
| fwb.Nine 1.0.1 | 50 | 94% |
| catcat20.Rabbit 0.001 | 44 | 86% |
| nz.jdc.nano.GridFu 1.0 | 16 | 94% |
| m3thos.mini.Eva01 0.5.5 | 10 | 100% |
| djdjdj.NanoSkunk10 1.0 | 3 | 100% |
| bayen.nut.Squirrel 1.615 | 3 | 100% |
| ntc.ControlledChaos 1.1.4 | 1 | 100% |

Hadur died in 52 of 280 rounds, at a mean tick of 927. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| trm.Wrekt 1.1.6.f | 20 | 38% | 117 |
| fwb.Nine 1.0.1 | 14 | 27% | 29 |
| catcat20.Rabbit 0.001 | 11 | 21% | 59 |
| nz.jdc.nano.GridFu 1.0 | 3 | 6% | 34 |
| bayen.nut.Squirrel 1.615 | 3 | 6% | 8 |
| m3thos.mini.Eva01 0.5.5 | 1 | 2% | 18 |
| djdjdj.NanoSkunk10 1.0 | 0 | 0% | 6 |
| sample.MyFirstJuniorRobot 1.0 | 0 | 0% | 4 |
| ntc.ControlledChaos 1.1.4 | 0 | 0% | 3 |

Posture (Hadur's M records, 264 rounds): 201946 melee ticks, 79467 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 33 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 33 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 13.

Targeting waves (264 rounds): 62594 sent, 56260 reached their opponent, 12263 virtual hits (21.8% of those reached).

## Melee bench: F21

hadur117.Hadur 3.27mc against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 896 over 8 battles (112.0 per battle, most in one battle 140). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.9 | 95.8 | 227 / 280 | 1.38 | 22.0% | 50610 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mc | 1.0 | 22.0% | 227 |
| eem.EvBot v4.6.16 | 2.1 | 15.8% | 37 |
| dummy.mini.Scimitar 1.01 | 3.0 | 14.0% | 9 |
| cf.RiO.RiOx 4.2.1 | 3.9 | 11.5% | 1 |
| eld.Hmm 1.0 | 5.1 | 8.4% | 6 |
| oa.weak.BotherBot 0.1 | 5.9 | 7.3% | 0 |
| fire219.CatBot 1.0 | 7.5 | 5.8% | 0 |
| el.JumpShoot 0.2 | 8.0 | 5.5% | 0 |
| PSW.Relentless 0.1 | 8.6 | 5.4% | 0 |
| arthord.MannyPacquiao Beta | 9.9 | 4.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.2 | 94.3 | 27 / 35 | 6182 |
| 2 | 1 | 73.4 | 98.4 | 31 / 35 | 6315 |
| 3 | 1 | 73.1 | 96.8 | 28 / 35 | 6262 |
| 4 | 1 | 72.9 | 95.6 | 30 / 35 | 6133 |
| 5 | 1 | 73.2 | 95.6 | 27 / 35 | 6440 |
| 6 | 1 | 73.2 | 94.9 | 30 / 35 | 6515 |
| 7 | 1 | 72.1 | 94.6 | 26 / 35 | 6450 |
| 8 | 1 | 72.9 | 95.9 | 28 / 35 | 6313 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.EvBot v4.6.16 | 177 | 88% |
| dummy.mini.Scimitar 1.01 | 49 | 88% |
| cf.RiO.RiOx 4.2.1 | 22 | 95% |
| eld.Hmm 1.0 | 9 | 67% |
| el.JumpShoot 0.2 | 1 | 100% |

Hadur died in 54 of 280 rounds, at a mean tick of 1137. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.EvBot v4.6.16 | 27 | 50% | 141 |
| dummy.mini.Scimitar 1.01 | 13 | 24% | 73 |
| cf.RiO.RiOx 4.2.1 | 8 | 15% | 28 |
| eld.Hmm 1.0 | 4 | 7% | 28 |
| PSW.Relentless 0.1 | 2 | 4% | 2 |
| oa.weak.BotherBot 0.1 | 0 | 0% | 4 |
| arthord.MannyPacquiao Beta | 0 | 0% | 2 |
| fire219.CatBot 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 265 rounds): 226011 melee ticks, 144204 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 841 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 152 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 3.

Targeting waves (265 rounds): 64851 sent, 58529 reached their opponent, 9762 virtual hits (16.7% of those reached).

## Melee bench: F22

hadur117.Hadur 3.27mc against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 1499 over 8 battles (187.4 per battle, most in one battle 216). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.6 | 88.8 | 163 / 280 | 1.90 | 21.1% | 38568 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mc | 1.1 | 21.1% | 163 |
| pe.SandboxDT 2.71m | 2.0 | 16.8% | 60 |
| kvk.HebusLeTroll 0.35 | 2.9 | 15.6% | 32 |
| jlm.javaDisturbance 0.59 | 4.0 | 13.7% | 19 |
| bigpete.Stewie 1.0 | 5.0 | 9.8% | 2 |
| tad.Dalek98 0.98 | 6.6 | 6.4% | 1 |
| yk.JahRoslav 1.1 | 6.9 | 6.8% | 3 |
| gg.Squaraus 0.6 | 7.6 | 5.7% | 0 |
| pbg.NinjaX 1.2 | 8.9 | 4.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.4 | 90.7 | 22 / 35 | 4863 |
| 2 | 1 | 69.5 | 87.1 | 19 / 35 | 4838 |
| 3 | 1 | 68.1 | 86.1 | 16 / 35 | 4550 |
| 4 | 1 | 69.8 | 90.0 | 23 / 35 | 4807 |
| 5 | 1 | 69.7 | 89.3 | 23 / 35 | 4882 |
| 6 | 1 | 70.4 | 91.8 | 24 / 35 | 4760 |
| 7 | 2 | 68.2 | 82.9 | 13 / 35 | 4821 |
| 8 | 1 | 71.0 | 92.1 | 23 / 35 | 5047 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kvk.HebusLeTroll 0.35 | 68 | 84% |
| pe.SandboxDT 2.71m | 62 | 71% |
| jlm.javaDisturbance 0.59 | 57 | 82% |
| bigpete.Stewie 1.0 | 12 | 92% |
| gg.Squaraus 0.6 | 2 | 100% |
| yk.JahRoslav 1.1 | 2 | 50% |
| pbg.NinjaX 1.2 | 1 | 100% |

Hadur died in 117 of 280 rounds, at a mean tick of 914. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pe.SandboxDT 2.71m | 45 | 38% | 100 |
| kvk.HebusLeTroll 0.35 | 36 | 31% | 72 |
| jlm.javaDisturbance 0.59 | 24 | 21% | 74 |
| bigpete.Stewie 1.0 | 7 | 6% | 19 |
| tad.Dalek98 0.98 | 3 | 3% | 4 |
| yk.JahRoslav 1.1 | 2 | 2% | 7 |
| gg.Squaraus 0.6 | 0 | 0% | 3 |
| pbg.NinjaX 1.2 | 0 | 0% | 1 |

Posture (Hadur's M records, 267 rounds): 203896 melee ticks, 62492 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 807 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 389 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 4.

Targeting waves (267 rounds): 58947 sent, 53286 reached their opponent, 7345 virtual hits (13.8% of those reached).

## Melee bench: F23

hadur117.Hadur 3.27mc against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 455 over 8 battles (56.9 per battle, most in one battle 66). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.5 | 97.7 | 250 / 280 | 1.21 | 23.1% | 54987 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mc | 1.0 | 23.1% | 250 |
| pe.SandboxLump 1.52 | 2.0 | 16.0% | 22 |
| cre.Karolos 0.32 | 3.0 | 13.5% | 4 |
| stelo.AreaTargetingBot 1.1 | 4.1 | 10.3% | 1 |
| stelo.RamTrackSurfer 1.2 | 5.1 | 9.3% | 2 |
| cw.megas.Blade 0.8 | 6.1 | 8.5% | 0 |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 6.6 | 8.1% | 0 |
| sample.Walls 1.0 | 8.0 | 6.7% | 1 |
| rrh.Iwillfindyou 2.0 | 9.4 | 2.1% | 0 |
| cli.WasteOfAmmo 1.0 | 9.6 | 2.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.9 | 97.1 | 29 / 35 | 6918 |
| 2 | 1 | 74.4 | 97.1 | 30 / 35 | 7178 |
| 3 | 1 | 74.5 | 99.0 | 33 / 35 | 6988 |
| 4 | 1 | 74.5 | 98.4 | 31 / 35 | 7031 |
| 5 | 1 | 74.7 | 98.1 | 32 / 35 | 6592 |
| 6 | 1 | 74.3 | 97.1 | 32 / 35 | 6586 |
| 7 | 1 | 74.3 | 97.1 | 31 / 35 | 7027 |
| 8 | 1 | 74.6 | 97.5 | 32 / 35 | 6667 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| pe.SandboxLump 1.52 | 147 | 93% |
| cre.Karolos 0.32 | 78 | 97% |
| stelo.RamTrackSurfer 1.2 | 13 | 92% |
| stelo.AreaTargetingBot 1.1 | 12 | 100% |
| sample.Walls 1.0 | 7 | 86% |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 4 | 100% |
| cw.megas.Blade 0.8 | 2 | 100% |
| rrh.Iwillfindyou 2.0 | 1 | 100% |

Hadur died in 30 of 280 rounds, at a mean tick of 859. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pe.SandboxLump 1.52 | 19 | 63% | 133 |
| cre.Karolos 0.32 | 8 | 27% | 74 |
| stelo.RamTrackSurfer 1.2 | 2 | 7% | 29 |
| sample.Walls 1.0 | 1 | 3% | 5 |
| stelo.AreaTargetingBot 1.1 | 0 | 0% | 22 |
| cw.megas.Blade 0.8 | 0 | 0% | 9 |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 0 | 0% | 5 |
| rrh.Iwillfindyou 2.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 264 rounds): 156951 melee ticks, 67313 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 71 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 71 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 1.

Targeting waves (264 rounds): 48133 sent, 41675 reached their opponent, 12624 virtual hits (30.3% of those reached).

## Melee bench: F24

hadur117.Hadur 3.27mc against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 2128 over 8 battles (266.0 per battle, most in one battle 295). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.4 | 84.5 | 141 / 280 | 2.39 | 17.8% | 35252 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mc | 1.0 | 17.8% | 141 |
| rz.GlowBlowMelee 1.4 | 2.6 | 13.8% | 34 |
| florent.XSeries.X2 0.12 | 2.9 | 13.6% | 40 |
| davidalves.Phoenix 0.54 | 3.9 | 12.8% | 37 |
| pedersen.Ugluk 1.1.1 | 4.6 | 11.5% | 24 |
| oog.melee.Corsair 1.0 | 6.0 | 9.5% | 4 |
| stelo.SoJNanoMelee 1.1 | 7.4 | 6.0% | 1 |
| lunchie.Lunchbox 0.93 | 7.8 | 5.9% | 0 |
| as.FrankTheTank 1.3 | 9.1 | 4.8% | 0 |
| evd.X1 0.01 | 9.8 | 4.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 67.6 | 84.1 | 17 / 35 | 4537 |
| 2 | 1 | 66.3 | 83.2 | 13 / 35 | 4085 |
| 3 | 1 | 69.1 | 89.2 | 23 / 35 | 4687 |
| 4 | 1 | 66.3 | 81.9 | 17 / 35 | 4107 |
| 5 | 1 | 66.3 | 82.5 | 15 / 35 | 4088 |
| 6 | 1 | 68.2 | 86.3 | 20 / 35 | 4593 |
| 7 | 1 | 68.1 | 84.1 | 18 / 35 | 4519 |
| 8 | 1 | 67.6 | 84.8 | 18 / 35 | 4636 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rz.GlowBlowMelee 1.4 | 56 | 79% |
| davidalves.Phoenix 0.54 | 40 | 75% |
| pedersen.Ugluk 1.1.1 | 35 | 71% |
| florent.XSeries.X2 0.12 | 33 | 76% |
| oog.melee.Corsair 1.0 | 13 | 92% |
| stelo.SoJNanoMelee 1.1 | 3 | 100% |
| lunchie.Lunchbox 0.93 | 1 | 100% |
| as.FrankTheTank 1.3 | 1 | 100% |

Hadur died in 141 of 280 rounds, at a mean tick of 750. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| florent.XSeries.X2 0.12 | 40 | 28% | 68 |
| davidalves.Phoenix 0.54 | 30 | 21% | 56 |
| rz.GlowBlowMelee 1.4 | 26 | 18% | 64 |
| pedersen.Ugluk 1.1.1 | 24 | 17% | 38 |
| oog.melee.Corsair 1.0 | 10 | 7% | 31 |
| evd.X1 0.01 | 4 | 3% | 6 |
| stelo.SoJNanoMelee 1.1 | 3 | 2% | 6 |
| as.FrankTheTank 1.3 | 2 | 1% | 7 |
| lunchie.Lunchbox 0.93 | 1 | 1% | 3 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 265 rounds): 179438 melee ticks, 60407 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 734 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 253 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 3.

Targeting waves (265 rounds): 57994 sent, 51219 reached their opponent, 9147 virtual hits (17.9% of those reached).

## Melee bench: F25

hadur117.Hadur 3.27mc against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 1491 over 8 battles (186.4 per battle, most in one battle 210). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.4 | 91.4 | 215 / 280 | 1.77 | 20.3% | 38075 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mc | 1.0 | 20.3% | 215 |
| voidious.mini.BrokenSword 2.0.3 | 2.5 | 13.1% | 16 |
| voidious.micro.BlitzBat 1.05 | 3.0 | 12.9% | 10 |
| jdw.Hurricane 1.4 | 3.6 | 11.6% | 18 |
| gre.svman4.Morfeas 1.4.1 | 5.3 | 9.5% | 11 |
| ds.Oo 2.2 | 5.8 | 8.8% | 8 |
| awesomeness.Elite 1.0 | 7.5 | 7.0% | 1 |
| adt.Ar2 1.1 | 7.6 | 6.9% | 1 |
| gjr.Cephalosporin 0.1 | 8.9 | 5.6% | 1 |
| amk.ChumbaMini 0.2 | 9.9 | 4.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.8 | 87.0 | 25 / 35 | 4311 |
| 2 | 1 | 71.5 | 94.6 | 30 / 35 | 4799 |
| 3 | 1 | 71.2 | 93.7 | 27 / 35 | 4990 |
| 4 | 1 | 69.3 | 87.9 | 25 / 35 | 4533 |
| 5 | 1 | 70.9 | 94.0 | 28 / 35 | 4734 |
| 6 | 1 | 70.5 | 91.4 | 25 / 35 | 4991 |
| 7 | 1 | 70.1 | 90.8 | 27 / 35 | 4695 |
| 8 | 1 | 70.7 | 92.1 | 28 / 35 | 5022 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| voidious.micro.BlitzBat 1.05 | 69 | 96% |
| voidious.mini.BrokenSword 2.0.3 | 65 | 94% |
| jdw.Hurricane 1.4 | 34 | 88% |
| ds.Oo 2.2 | 19 | 95% |
| awesomeness.Elite 1.0 | 15 | 93% |
| gre.svman4.Morfeas 1.4.1 | 15 | 87% |
| adt.Ar2 1.1 | 5 | 100% |
| gjr.Cephalosporin 0.1 | 4 | 100% |
| amk.ChumbaMini 0.2 | 4 | 100% |

Hadur died in 65 of 280 rounds, at a mean tick of 595. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| voidious.mini.BrokenSword 2.0.3 | 17 | 26% | 71 |
| jdw.Hurricane 1.4 | 14 | 22% | 45 |
| voidious.micro.BlitzBat 1.05 | 13 | 20% | 47 |
| gre.svman4.Morfeas 1.4.1 | 10 | 15% | 33 |
| ds.Oo 2.2 | 3 | 5% | 28 |
| amk.ChumbaMini 0.2 | 3 | 5% | 6 |
| awesomeness.Elite 1.0 | 2 | 3% | 26 |
| adt.Ar2 1.1 | 2 | 3% | 11 |
| gjr.Cephalosporin 0.1 | 1 | 2% | 13 |

Posture (Hadur's M records, 266 rounds): 164032 melee ticks, 42420 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 31 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 31 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 2.

Targeting waves (266 rounds): 57043 sent, 50644 reached their opponent, 8381 virtual hits (16.5% of those reached).

## Melee bench: F26

hadur117.Hadur 3.27mc against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 1217 over 8 battles (152.1 per battle, most in one battle 181). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.6 | 95.6 | 222 / 280 | 1.40 | 22.4% | 57035 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mc | 1.0 | 22.4% | 222 |
| ak.Fermat 2.0 | 2.0 | 14.8% | 33 |
| lrem.Spectre 0.4.4 | 3.0 | 12.2% | 8 |
| shu.nitro.LENIN .T34 | 4.1 | 11.7% | 12 |
| js.PinBall 1.6 | 5.1 | 10.5% | 2 |
| jaybot.adv.bots.JayBot 2.0 | 5.9 | 9.2% | 2 |
| gh.mini.GrubbmOne 1.0 | 7.4 | 7.6% | 1 |
| fullsail.LaxativeTeaTwo 1.0 | 7.5 | 6.8% | 0 |
| sample.SpinBot 1.0 | 9.0 | 3.5% | 0 |
| logiblocs.SittingDroid 1.0 | 10.0 | 1.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.0 | 94.9 | 27 / 35 | 7349 |
| 2 | 1 | 73.5 | 95.2 | 26 / 35 | 7194 |
| 3 | 1 | 74.3 | 97.5 | 29 / 35 | 7388 |
| 4 | 1 | 73.7 | 95.6 | 28 / 35 | 7205 |
| 5 | 1 | 72.9 | 94.0 | 27 / 35 | 6857 |
| 6 | 1 | 74.4 | 97.5 | 32 / 35 | 7464 |
| 7 | 1 | 73.0 | 94.9 | 25 / 35 | 6908 |
| 8 | 1 | 73.4 | 94.9 | 28 / 35 | 6670 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| ak.Fermat 2.0 | 106 | 85% |
| lrem.Spectre 0.4.4 | 57 | 93% |
| shu.nitro.LENIN .T34 | 52 | 98% |
| js.PinBall 1.6 | 14 | 100% |
| jaybot.adv.bots.JayBot 2.0 | 11 | 82% |
| fullsail.LaxativeTeaTwo 1.0 | 5 | 100% |
| gh.mini.GrubbmOne 1.0 | 1 | 0% |

Hadur died in 58 of 280 rounds, at a mean tick of 953. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| ak.Fermat 2.0 | 26 | 45% | 104 |
| shu.nitro.LENIN .T34 | 10 | 17% | 69 |
| lrem.Spectre 0.4.4 | 10 | 17% | 61 |
| js.PinBall 1.6 | 5 | 9% | 21 |
| jaybot.adv.bots.JayBot 2.0 | 4 | 7% | 12 |
| gh.mini.GrubbmOne 1.0 | 2 | 3% | 3 |
| fullsail.LaxativeTeaTwo 1.0 | 1 | 2% | 8 |
| sample.SpinBot 1.0 | 0 | 0% | 2 |

Posture (Hadur's M records, 264 rounds): 205030 melee ticks, 71238 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 33 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 33 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 3.

Targeting waves (264 rounds): 63716 sent, 57423 reached their opponent, 13608 virtual hits (23.7% of those reached).

## Melee bench: F27

hadur117.Hadur 3.27mc against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 1171 over 8 battles (146.4 per battle, most in one battle 165). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.5 | 90.4 | 221 / 280 | 1.86 | 20.7% | 45165 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mc | 1.0 | 20.7% | 221 |
| mk.Alpha 0.2.1 | 2.3 | 13.6% | 29 |
| EH.Eagle 1.0.6 | 4.0 | 10.3% | 7 |
| wee.Gem 1.8.4 | 5.3 | 9.3% | 10 |
| techdude.kombat.FlamingKombat 1.5 | 5.5 | 8.9% | 2 |
| sheldor.melee.nano.TestMelee 0.1 | 5.6 | 8.9% | 4 |
| joe.ADinosaur 1.0 | 6.5 | 8.6% | 2 |
| throxbot.ThroxBot 0.1 | 6.9 | 8.2% | 3 |
| caimano.Furia_Ceca 0.22 | 8.5 | 6.8% | 2 |
| cs.Grudge 1.0 | 9.5 | 4.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.3 | 96.5 | 31 / 35 | 5796 |
| 2 | 1 | 72.2 | 97.1 | 30 / 35 | 5957 |
| 3 | 1 | 72.7 | 99.0 | 33 / 35 | 5743 |
| 4 | 1 | 63.2 | 64.1 | 15 / 35 | 5264 |
| 5 | 1 | 71.5 | 95.2 | 29 / 35 | 5442 |
| 6 | 1 | 71.4 | 95.6 | 29 / 35 | 5327 |
| 7 | 1 | 70.7 | 93.3 | 28 / 35 | 5275 |
| 8 | 1 | 70.4 | 82.5 | 26 / 35 | 6361 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| mk.Alpha 0.2.1 | 136 | 93% |
| EH.Eagle 1.0.6 | 36 | 92% |
| throxbot.ThroxBot 0.1 | 20 | 90% |
| wee.Gem 1.8.4 | 17 | 94% |
| sheldor.melee.nano.TestMelee 0.1 | 12 | 100% |
| techdude.kombat.FlamingKombat 1.5 | 9 | 100% |
| joe.ADinosaur 1.0 | 5 | 100% |
| caimano.Furia_Ceca 0.22 | 3 | 67% |

Hadur died in 60 of 280 rounds, at a mean tick of 602. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| mk.Alpha 0.2.1 | 15 | 25% | 112 |
| cs.Grudge 1.0 | 11 | 18% | 13 |
| EH.Eagle 1.0.6 | 10 | 17% | 46 |
| throxbot.ThroxBot 0.1 | 8 | 13% | 21 |
| joe.ADinosaur 1.0 | 6 | 10% | 18 |
| sheldor.melee.nano.TestMelee 0.1 | 4 | 7% | 19 |
| wee.Gem 1.8.4 | 3 | 5% | 24 |
| caimano.Furia_Ceca 0.22 | 2 | 3% | 5 |
| techdude.kombat.FlamingKombat 1.5 | 1 | 2% | 20 |

Posture (Hadur's M records, 264 rounds): 162135 melee ticks, 57234 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 49 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 49 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 5.

Targeting waves (264 rounds): 52595 sent, 46257 reached their opponent, 10543 virtual hits (22.8% of those reached).

## Melee bench: F28

hadur117.Hadur 3.27mc against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 1419 over 8 battles (177.4 per battle, most in one battle 208). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.5 | 92.1 | 197 / 280 | 1.71 | 19.7% | 36831 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mc | 1.0 | 19.7% | 197 |
| kid.test.NightFox .2 | 2.0 | 14.5% | 38 |
| uji.Antique 1.0 | 3.3 | 11.5% | 18 |
| pfvicm.Sobieski 7.2.3b | 4.0 | 10.7% | 7 |
| qohnil.blot.BlotBot 3.61 | 5.0 | 10.2% | 13 |
| amk.ChumbaWumba 0.3 | 6.1 | 8.5% | 2 |
| ahr.ice.Ice 1.0.2 | 6.6 | 7.9% | 3 |
| matt.advanced.Katana 1.0 | 8.3 | 6.2% | 0 |
| stelo.Lifestealer 1.0 | 9.1 | 5.6% | 2 |
| stelo.PianistNano 1.2 | 9.6 | 5.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.3 | 93.3 | 26 / 35 | 4254 |
| 2 | 1 | 69.8 | 95.2 | 26 / 35 | 4312 |
| 3 | 1 | 69.5 | 91.1 | 24 / 35 | 4784 |
| 4 | 1 | 70.4 | 92.4 | 26 / 35 | 4948 |
| 5 | 1 | 68.8 | 89.8 | 23 / 35 | 4494 |
| 6 | 1 | 68.1 | 88.9 | 19 / 35 | 4443 |
| 7 | 1 | 70.7 | 94.9 | 27 / 35 | 4777 |
| 8 | 1 | 69.8 | 91.4 | 26 / 35 | 4819 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kid.test.NightFox .2 | 111 | 85% |
| uji.Antique 1.0 | 58 | 93% |
| qohnil.blot.BlotBot 3.61 | 17 | 82% |
| pfvicm.Sobieski 7.2.3b | 15 | 73% |
| amk.ChumbaWumba 0.3 | 13 | 85% |
| matt.advanced.Katana 1.0 | 6 | 100% |
| ahr.ice.Ice 1.0.2 | 5 | 80% |
| stelo.Lifestealer 1.0 | 2 | 100% |
| stelo.PianistNano 1.2 | 1 | 100% |

Hadur died in 84 of 280 rounds, at a mean tick of 733. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kid.test.NightFox .2 | 27 | 32% | 70 |
| uji.Antique 1.0 | 17 | 20% | 76 |
| pfvicm.Sobieski 7.2.3b | 13 | 15% | 29 |
| qohnil.blot.BlotBot 3.61 | 7 | 8% | 35 |
| amk.ChumbaWumba 0.3 | 7 | 8% | 16 |
| ahr.ice.Ice 1.0.2 | 5 | 6% | 20 |
| matt.advanced.Katana 1.0 | 4 | 5% | 22 |
| stelo.Lifestealer 1.0 | 4 | 5% | 8 |
| stelo.PianistNano 1.2 | 0 | 0% | 1 |

Posture (Hadur's M records, 267 rounds): 171845 melee ticks, 50058 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 78 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 78 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 10.

Targeting waves (267 rounds): 56133 sent, 49586 reached their opponent, 7458 virtual hits (15.0% of those reached).

## Melee bench: F29

hadur117.Hadur 3.27mc against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 1524 over 8 battles (190.5 per battle, most in one battle 206). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.5 | 91.7 | 196 / 280 | 1.75 | 20.7% | 42059 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mc | 1.0 | 20.7% | 196 |
| zyx.mega.YersiniaPestis 3.1 | 2.5 | 14.7% | 38 |
| deewiant.Anomaly 0.2 | 2.5 | 14.7% | 30 |
| myl.micro.Troodon 1.10 | 4.0 | 11.9% | 7 |
| jok.PheonixM 0.1.2 | 5.0 | 10.3% | 6 |
| ph.melee.ArcherME 0.3 | 6.0 | 8.2% | 1 |
| fullsail.TimbotNoPrediction 1.0 | 7.6 | 5.9% | 0 |
| DBall.Anarchy 0.1 | 7.6 | 5.4% | 2 |
| ap.Frederick 1.1 | 9.0 | 4.4% | 0 |
| jangs.ns51 1.0 | 9.8 | 3.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.8 | 89.8 | 22 / 35 | 5105 |
| 2 | 1 | 70.9 | 90.2 | 23 / 35 | 5036 |
| 3 | 1 | 70.5 | 88.9 | 23 / 35 | 4972 |
| 4 | 1 | 70.8 | 88.9 | 23 / 35 | 5210 |
| 5 | 1 | 72.7 | 95.6 | 27 / 35 | 5523 |
| 6 | 1 | 72.0 | 95.2 | 26 / 35 | 5163 |
| 7 | 1 | 71.7 | 90.5 | 23 / 35 | 5594 |
| 8 | 1 | 72.4 | 94.3 | 29 / 35 | 5456 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| deewiant.Anomaly 0.2 | 102 | 90% |
| zyx.mega.YersiniaPestis 3.1 | 68 | 78% |
| myl.micro.Troodon 1.10 | 29 | 97% |
| jok.PheonixM 0.1.2 | 16 | 88% |
| ap.Frederick 1.1 | 4 | 100% |
| jangs.ns51 1.0 | 3 | 100% |
| ph.melee.ArcherME 0.3 | 1 | 100% |
| DBall.Anarchy 0.1 | 1 | 100% |

Hadur died in 84 of 280 rounds, at a mean tick of 941. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| deewiant.Anomaly 0.2 | 34 | 40% | 112 |
| zyx.mega.YersiniaPestis 3.1 | 28 | 33% | 96 |
| myl.micro.Troodon 1.10 | 13 | 15% | 31 |
| jok.PheonixM 0.1.2 | 8 | 10% | 30 |
| fullsail.TimbotNoPrediction 1.0 | 1 | 1% | 1 |
| jangs.ns51 1.0 | 0 | 0% | 5 |
| DBall.Anarchy 0.1 | 0 | 0% | 3 |
| ph.melee.ArcherME 0.3 | 0 | 0% | 2 |

Posture (Hadur's M records, 266 rounds): 217137 melee ticks, 107801 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 31 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 31 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 8.

Targeting waves (266 rounds): 68877 sent, 62391 reached their opponent, 9482 virtual hits (15.2% of those reached).

## Melee bench: F30

hadur117.Hadur 3.27mc against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 1146 over 8 battles (143.3 per battle, most in one battle 169). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.9 | 85.0 | 145 / 280 | 2.20 | 20.0% | 37379 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mc | 1.0 | 20.0% | 145 |
| stelo.PastFuture 2.3.2 | 2.6 | 14.7% | 33 |
| darkcanuck.B26354 1.06 | 3.0 | 14.3% | 45 |
| oog.melee.Capulet 1.2 | 3.4 | 13.8% | 41 |
| intruder.PrairieWolf 2.61 | 5.3 | 9.9% | 11 |
| tripphippy.Alice 1.1 | 6.5 | 8.5% | 2 |
| fowl3628800.LightningBolt 2.6.0 | 6.9 | 7.9% | 3 |
| ntc.Opposite 1.5 | 7.4 | 8.1% | 0 |
| GarmBox.Anger 1.0 | 9.0 | 2.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.0 | 87.1 | 21 / 35 | 4865 |
| 2 | 1 | 70.0 | 86.4 | 23 / 35 | 5243 |
| 3 | 1 | 68.6 | 88.2 | 18 / 35 | 4698 |
| 4 | 1 | 67.3 | 82.9 | 18 / 35 | 4514 |
| 5 | 1 | 67.4 | 84.3 | 16 / 35 | 4626 |
| 6 | 1 | 66.7 | 81.1 | 17 / 35 | 4400 |
| 7 | 1 | 67.1 | 84.3 | 13 / 35 | 4684 |
| 8 | 1 | 67.6 | 85.7 | 19 / 35 | 4349 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| darkcanuck.B26354 1.06 | 60 | 70% |
| oog.melee.Capulet 1.2 | 42 | 79% |
| stelo.PastFuture 2.3.2 | 39 | 72% |
| intruder.PrairieWolf 2.61 | 23 | 83% |
| tripphippy.Alice 1.1 | 17 | 88% |
| fowl3628800.LightningBolt 2.6.0 | 9 | 89% |

Hadur died in 135 of 280 rounds, at a mean tick of 920. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| darkcanuck.B26354 1.06 | 43 | 32% | 91 |
| stelo.PastFuture 2.3.2 | 31 | 23% | 63 |
| oog.melee.Capulet 1.2 | 24 | 18% | 54 |
| intruder.PrairieWolf 2.61 | 10 | 7% | 28 |
| tripphippy.Alice 1.1 | 10 | 7% | 20 |
| fowl3628800.LightningBolt 2.6.0 | 9 | 7% | 12 |
| ntc.Opposite 1.5 | 8 | 6% | 9 |
| GarmBox.Anger 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 269 rounds): 212670 melee ticks, 69482 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 64 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (269 rounds): longest scan gap while four or more were alive 64 ticks (269 rounds over 8); rounds whose longest gap at any count was over 8: 269; robots dropped as dead without a death event: 3.

Targeting waves (269 rounds): 60852 sent, 54967 reached their opponent, 9530 virtual hits (17.3% of those reached).

## Melee bench: F31

hadur117.Hadur 3.27mc against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 2327 over 8 battles (290.9 per battle, most in one battle 346). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.6 | 82.4 | 115 / 280 | 2.59 | 17.2% | 33903 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mc | 1.5 | 17.2% | 115 |
| abc.Shadow 3.84i | 1.5 | 17.0% | 97 |
| gh.mini.Griezel 0.2 | 3.1 | 13.0% | 45 |
| spinnercat.micro.Tyger 0.1 | 4.4 | 11.1% | 12 |
| d414.nano.Quantum 1.0.0 | 4.5 | 11.1% | 8 |
| gh.nano.Grofvuil 0.2 | 6.0 | 9.1% | 2 |
| timmit.nano.TimDog 0.33 | 7.8 | 6.3% | 2 |
| fm.mammillarias 1.3 | 8.3 | 5.5% | 0 |
| Gecko.ultimateGeckoBot 1.0 | 8.8 | 5.1% | 0 |
| tlp.ThreeLeggedPig 1 | 9.3 | 4.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 66.3 | 81.6 | 13 / 35 | 4407 |
| 2 | 2 | 64.5 | 77.1 | 12 / 35 | 3855 |
| 3 | 1 | 67.7 | 83.2 | 17 / 35 | 4619 |
| 4 | 1 | 66.4 | 83.5 | 12 / 35 | 4020 |
| 5 | 2 | 67.3 | 84.8 | 15 / 35 | 4341 |
| 6 | 1 | 67.9 | 86.3 | 19 / 35 | 4347 |
| 7 | 2 | 65.1 | 78.7 | 12 / 35 | 3827 |
| 8 | 2 | 67.4 | 83.8 | 15 / 35 | 4487 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| abc.Shadow 3.84i | 83 | 60% |
| gh.mini.Griezel 0.2 | 51 | 65% |
| spinnercat.micro.Tyger 0.1 | 19 | 79% |
| d414.nano.Quantum 1.0.0 | 14 | 86% |
| tlp.ThreeLeggedPig 1 | 2 | 100% |
| Gecko.ultimateGeckoBot 1.0 | 1 | 100% |
| gh.nano.Grofvuil 0.2 | 1 | 100% |
| timmit.nano.TimDog 0.33 | 1 | 100% |

Hadur died in 165 of 280 rounds, at a mean tick of 841. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| abc.Shadow 3.84i | 59 | 36% | 112 |
| gh.mini.Griezel 0.2 | 47 | 28% | 79 |
| spinnercat.micro.Tyger 0.1 | 22 | 13% | 33 |
| d414.nano.Quantum 1.0.0 | 19 | 12% | 28 |
| timmit.nano.TimDog 0.33 | 6 | 4% | 7 |
| gh.nano.Grofvuil 0.2 | 5 | 3% | 11 |
| fm.mammillarias 1.3 | 3 | 2% | 4 |
| tlp.ThreeLeggedPig 1 | 2 | 1% | 3 |
| Gecko.ultimateGeckoBot 1.0 | 2 | 1% | 3 |

Posture (Hadur's M records, 265 rounds): 194458 melee ticks, 62255 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 191 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 70 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 15.

Targeting waves (265 rounds): 61831 sent, 55166 reached their opponent, 8840 virtual hits (16.0% of those reached).

## Melee bench: F32

hadur117.Hadur 3.27mc against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 1698 over 8 battles (212.3 per battle, most in one battle 237). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.6 | 91.8 | 202 / 280 | 1.74 | 19.7% | 39425 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mc | 1.0 | 19.7% | 202 |
| kawigi.sbf.FloodHT 0.9.2 | 2.0 | 14.7% | 41 |
| apc.botM 3.0 | 3.1 | 11.7% | 23 |
| lxx.ConceptA 0.8 | 4.0 | 10.6% | 2 |
| vjik.UnViolation 1.1 | 4.9 | 9.9% | 8 |
| bayen.UbaMicro 1.4 | 6.3 | 8.2% | 2 |
| panzer.Panzer 0.2 | 6.8 | 7.7% | 1 |
| conscience.Electron 1.3g | 8.5 | 6.1% | 0 |
| yk.JahMicro 1.0 | 8.6 | 6.4% | 0 |
| donjezza.Jezza 1.0 | 9.9 | 5.0% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.5 | 94.0 | 26 / 35 | 5171 |
| 2 | 1 | 68.6 | 87.9 | 24 / 35 | 4987 |
| 3 | 1 | 69.5 | 92.4 | 27 / 35 | 4601 |
| 4 | 1 | 69.3 | 89.5 | 25 / 35 | 4736 |
| 5 | 1 | 68.4 | 88.9 | 21 / 35 | 4735 |
| 6 | 1 | 68.6 | 89.5 | 23 / 35 | 4802 |
| 7 | 1 | 70.7 | 94.9 | 27 / 35 | 5248 |
| 8 | 1 | 71.0 | 97.5 | 29 / 35 | 5145 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kawigi.sbf.FloodHT 0.9.2 | 116 | 82% |
| apc.botM 3.0 | 50 | 80% |
| lxx.ConceptA 0.8 | 23 | 96% |
| vjik.UnViolation 1.1 | 21 | 81% |
| bayen.UbaMicro 1.4 | 8 | 100% |
| yk.JahMicro 1.0 | 7 | 100% |
| panzer.Panzer 0.2 | 6 | 100% |
| donjezza.Jezza 1.0 | 5 | 100% |
| conscience.Electron 1.3g | 2 | 100% |

Hadur died in 78 of 280 rounds, at a mean tick of 725. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kawigi.sbf.FloodHT 0.9.2 | 24 | 31% | 109 |
| apc.botM 3.0 | 15 | 19% | 58 |
| lxx.ConceptA 0.8 | 11 | 14% | 25 |
| vjik.UnViolation 1.1 | 10 | 13% | 40 |
| bayen.UbaMicro 1.4 | 8 | 10% | 19 |
| panzer.Panzer 0.2 | 7 | 9% | 11 |
| yk.JahMicro 1.0 | 2 | 3% | 11 |
| conscience.Electron 1.3g | 1 | 1% | 6 |
| donjezza.Jezza 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 265 rounds): 164492 melee ticks, 75125 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 162 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 88 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 13.

Targeting waves (265 rounds): 54246 sent, 47627 reached their opponent, 8678 virtual hits (18.2% of those reached).

## Melee bench: F33

hadur117.Hadur 3.27mc against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 2132 over 8 battles (266.5 per battle, most in one battle 316). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.4 | 92.0 | 193 / 280 | 1.72 | 20.8% | 44433 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mc | 1.0 | 20.8% | 193 |
| maribo.Quester 0.3 | 2.0 | 15.7% | 46 |
| sheldor.melee.nano.NaturalScience 1.2.1 | 3.3 | 12.2% | 17 |
| gre.svman4.Leonidas 1.3.2 | 4.3 | 10.8% | 13 |
| labg.Cataclysm 2.05 | 5.1 | 10.1% | 9 |
| kinsen.melee.Angsaichmophobia 1.8c | 5.9 | 8.4% | 1 |
| baal.nano.N 1.42 | 6.5 | 8.2% | 0 |
| zyx.micro.Ant 1.1 | 8.3 | 5.6% | 0 |
| sanja.First 0.1 | 8.8 | 5.2% | 0 |
| com.blogspot.malinkody.DestrobotMalin 1.0 | 10.0 | 3.0% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.9 | 93.3 | 24 / 35 | 5749 |
| 2 | 1 | 69.9 | 88.3 | 18 / 35 | 5401 |
| 3 | 1 | 72.0 | 93.3 | 25 / 35 | 5699 |
| 4 | 1 | 70.7 | 90.8 | 24 / 35 | 5324 |
| 5 | 1 | 72.4 | 94.0 | 29 / 35 | 5644 |
| 6 | 1 | 70.9 | 89.8 | 24 / 35 | 5526 |
| 7 | 1 | 71.6 | 92.1 | 24 / 35 | 5556 |
| 8 | 1 | 71.9 | 94.3 | 25 / 35 | 5534 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| maribo.Quester 0.3 | 104 | 81% |
| sheldor.melee.nano.NaturalScience 1.2.1 | 52 | 85% |
| gre.svman4.Leonidas 1.3.2 | 31 | 94% |
| labg.Cataclysm 2.05 | 21 | 90% |
| kinsen.melee.Angsaichmophobia 1.8c | 10 | 100% |
| baal.nano.N 1.42 | 5 | 100% |
| zyx.micro.Ant 1.1 | 1 | 100% |
| sanja.First 0.1 | 1 | 100% |

Hadur died in 87 of 280 rounds, at a mean tick of 1007. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| maribo.Quester 0.3 | 49 | 56% | 116 |
| sheldor.melee.nano.NaturalScience 1.2.1 | 11 | 13% | 57 |
| gre.svman4.Leonidas 1.3.2 | 11 | 13% | 37 |
| labg.Cataclysm 2.05 | 8 | 9% | 35 |
| kinsen.melee.Angsaichmophobia 1.8c | 3 | 3% | 13 |
| baal.nano.N 1.42 | 3 | 3% | 12 |
| zyx.micro.Ant 1.1 | 1 | 1% | 5 |
| sanja.First 0.1 | 1 | 1% | 3 |

Posture (Hadur's M records, 264 rounds): 221376 melee ticks, 77095 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 1020 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 448 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 10.

Targeting waves (264 rounds): 68705 sent, 62115 reached their opponent, 9300 virtual hits (15.0% of those reached).

## Melee bench: F34

hadur117.Hadur 3.27mc against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 1713 over 8 battles (214.1 per battle, most in one battle 253). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.2 | 90.6 | 173 / 280 | 1.84 | 20.1% | 46894 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mc | 1.0 | 20.1% | 173 |
| kid.Gladiator .7.2 | 2.1 | 16.2% | 47 |
| stelo.Spread 0.9 | 2.9 | 15.4% | 49 |
| jcs.Seth 1.8 | 4.4 | 10.7% | 10 |
| tcf.Reach 3 | 4.6 | 10.6% | 2 |
| cli.Dancer 1.1 | 6.0 | 8.9% | 0 |
| ratosh.Wesco 1.4 | 7.0 | 7.3% | 0 |
| amk.Punbot.Punbot 0.01 | 8.0 | 4.6% | 0 |
| sample.VelociRobot 1.0 | 9.0 | 3.5% | 0 |
| sample.RamFire 1.0 | 10.0 | 2.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.8 | 84.8 | 19 / 35 | 5653 |
| 2 | 1 | 71.4 | 90.5 | 22 / 35 | 5716 |
| 3 | 1 | 71.0 | 91.1 | 21 / 35 | 5819 |
| 4 | 1 | 71.8 | 92.1 | 21 / 35 | 6269 |
| 5 | 1 | 70.7 | 90.8 | 23 / 35 | 5551 |
| 6 | 1 | 70.6 | 89.5 | 20 / 35 | 5571 |
| 7 | 1 | 72.0 | 92.4 | 25 / 35 | 6016 |
| 8 | 1 | 72.4 | 94.0 | 22 / 35 | 6299 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| stelo.Spread 0.9 | 88 | 82% |
| kid.Gladiator .7.2 | 83 | 78% |
| jcs.Seth 1.8 | 25 | 80% |
| ratosh.Wesco 1.4 | 7 | 100% |
| tcf.Reach 3 | 6 | 100% |
| amk.Punbot.Punbot 0.01 | 2 | 100% |
| cli.Dancer 1.1 | 1 | 100% |

Hadur died in 108 of 280 rounds, at a mean tick of 1034. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kid.Gladiator .7.2 | 41 | 38% | 94 |
| stelo.Spread 0.9 | 39 | 36% | 116 |
| jcs.Seth 1.8 | 13 | 12% | 34 |
| tcf.Reach 3 | 12 | 11% | 19 |
| cli.Dancer 1.1 | 2 | 2% | 7 |
| ratosh.Wesco 1.4 | 0 | 0% | 9 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 270 rounds): 223801 melee ticks, 110723 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 57 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (270 rounds): longest scan gap while four or more were alive 57 ticks (270 rounds over 8); rounds whose longest gap at any count was over 8: 270; robots dropped as dead without a death event: 10.

Targeting waves (270 rounds): 67485 sent, 60938 reached their opponent, 10251 virtual hits (16.8% of those reached).

## Melee bench: F35

hadur117.Hadur 3.27mc against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 1123 over 8 battles (140.4 per battle, most in one battle 163). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.6 | 84.2 | 109 / 280 | 2.42 | 17.1% | 33057 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| cz.libors.Ogi v1 | 1.3 | 18.3% | 139 |
| hadur117.Hadur 3.27mc | 1.8 | 17.1% | 109 |
| gh.mini.Gruwel 0.9 | 3.1 | 13.1% | 19 |
| dmh.robocode.robot.BlackDeath 9.2 | 3.9 | 12.1% | 10 |
| rz.HawkOnFire 0.1 | 5.0 | 11.1% | 7 |
| wit.Chuliath 1.0 | 6.5 | 6.5% | 0 |
| amk.ShizzleStiX.ShizzleStiX 0.6 | 7.0 | 6.3% | 0 |
| myl.nano.KomoriNinja 1.1 | 7.6 | 5.8% | 0 |
| dans.Cinnamon 1.2 | 9.4 | 5.0% | 0 |
| stelo.MyAgileRobot 0.2 | 9.5 | 4.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 65.7 | 82.5 | 11 / 35 | 4036 |
| 2 | 1 | 67.5 | 85.7 | 18 / 35 | 4224 |
| 3 | 2 | 64.3 | 78.1 | 10 / 35 | 3680 |
| 4 | 2 | 66.8 | 84.4 | 15 / 35 | 3990 |
| 5 | 2 | 65.0 | 80.6 | 9 / 35 | 3959 |
| 6 | 1 | 69.7 | 91.7 | 20 / 35 | 4717 |
| 7 | 2 | 66.7 | 84.4 | 13 / 35 | 4194 |
| 8 | 2 | 67.1 | 86.0 | 13 / 35 | 4257 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| cz.libors.Ogi v1 | 112 | 53% |
| gh.mini.Gruwel 0.9 | 29 | 69% |
| dmh.robocode.robot.BlackDeath 9.2 | 18 | 78% |
| rz.HawkOnFire 0.1 | 16 | 88% |
| amk.ShizzleStiX.ShizzleStiX 0.6 | 1 | 100% |

Hadur died in 175 of 280 rounds, at a mean tick of 972. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| cz.libors.Ogi v1 | 90 | 51% | 150 |
| gh.mini.Gruwel 0.9 | 33 | 19% | 58 |
| rz.HawkOnFire 0.1 | 22 | 13% | 30 |
| dmh.robocode.robot.BlackDeath 9.2 | 16 | 9% | 30 |
| myl.nano.KomoriNinja 1.1 | 4 | 2% | 5 |
| amk.ShizzleStiX.ShizzleStiX 0.6 | 4 | 2% | 4 |
| wit.Chuliath 1.0 | 2 | 1% | 2 |
| stelo.MyAgileRobot 0.2 | 0 | 0% | 1 |
4 death(s) with no robot to name.

Posture (Hadur's M records, 268 rounds): 189756 melee ticks, 118374 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 43 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (268 rounds): longest scan gap while four or more were alive 43 ticks (268 rounds over 8); rounds whose longest gap at any count was over 8: 268; robots dropped as dead without a death event: 5.

Targeting waves (268 rounds): 57986 sent, 51288 reached their opponent, 7716 virtual hits (15.0% of those reached).

## Melee bench: F36

hadur117.Hadur 3.27mc against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 1926 over 8 battles (240.8 per battle, most in one battle 277). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.1 | 95.5 | 231 / 280 | 1.41 | 22.3% | 50725 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mc | 1.0 | 22.3% | 231 |
| alpha.RainingFire 1.0 | 2.8 | 12.5% | 17 |
| bzdp.Pansy 2.1 | 3.0 | 12.3% | 8 |
| mz.Cork 0.1 | 4.0 | 11.3% | 8 |
| bvh.micro.Freya 0.3 | 4.3 | 10.8% | 8 |
| bvh.mini.Fenrir 0.39 | 6.5 | 9.0% | 3 |
| m3thos.Eva02 0.7.1 | 6.5 | 9.3% | 4 |
| dl.BetterWalls 1.0 | 8.4 | 4.7% | 0 |
| squidM.TentalceMeleeNano 1.1 | 9.0 | 4.2% | 0 |
| sample.MyFirstRobot 1.0 | 9.6 | 3.6% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.9 | 95.9 | 30 / 35 | 6058 |
| 2 | 1 | 73.8 | 98.1 | 31 / 35 | 6631 |
| 3 | 1 | 74.0 | 97.8 | 32 / 35 | 6533 |
| 4 | 1 | 73.2 | 96.5 | 30 / 35 | 6388 |
| 5 | 1 | 73.4 | 94.9 | 28 / 35 | 6656 |
| 6 | 1 | 71.7 | 91.4 | 24 / 35 | 6105 |
| 7 | 1 | 72.7 | 94.3 | 27 / 35 | 6257 |
| 8 | 1 | 72.9 | 94.9 | 29 / 35 | 6097 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| bzdp.Pansy 2.1 | 66 | 95% |
| bvh.micro.Freya 0.3 | 49 | 96% |
| mz.Cork 0.1 | 47 | 94% |
| alpha.RainingFire 1.0 | 46 | 91% |
| bvh.mini.Fenrir 0.39 | 17 | 100% |
| m3thos.Eva02 0.7.1 | 17 | 88% |
| sample.MyFirstRobot 1.0 | 2 | 100% |
| dl.BetterWalls 1.0 | 1 | 100% |

Hadur died in 49 of 280 rounds, at a mean tick of 821. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| alpha.RainingFire 1.0 | 16 | 33% | 63 |
| bzdp.Pansy 2.1 | 8 | 16% | 59 |
| mz.Cork 0.1 | 8 | 16% | 52 |
| bvh.micro.Freya 0.3 | 8 | 16% | 49 |
| m3thos.Eva02 0.7.1 | 5 | 10% | 30 |
| bvh.mini.Fenrir 0.39 | 4 | 8% | 16 |
| dl.BetterWalls 1.0 | 0 | 0% | 5 |
| sample.MyFirstRobot 1.0 | 0 | 0% | 3 |
| squidM.TentalceMeleeNano 1.1 | 0 | 0% | 2 |

Posture (Hadur's M records, 266 rounds): 189133 melee ticks, 72133 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 55 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 55 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 6.

Targeting waves (266 rounds): 62809 sent, 56609 reached their opponent, 12012 virtual hits (21.2% of those reached).

## Melee bench: F37

hadur117.Hadur 3.27mc against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 1327 over 8 battles (165.9 per battle, most in one battle 186). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.0 | 89.0 | 207 / 280 | 1.99 | 19.7% | 48536 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mc | 1.0 | 19.7% | 207 |
| com.syncleus.robocode.Dreadnaught 0.1 | 2.9 | 10.5% | 11 |
| germ.TheMind .2 | 3.3 | 10.1% | 3 |
| EBBU.Sim2 1.02 | 4.8 | 9.4% | 7 |
| stelo.UntouchableNano 1.3 | 5.1 | 9.2% | 22 |
| mn.nano.perceptual.Impact 1.3.0 | 6.5 | 8.9% | 4 |
| agrach.Dalek 1.0 | 6.8 | 8.8% | 11 |
| lmk.ACPFinal 0.1 | 6.9 | 8.5% | 7 |
| mb.Beast 0.1 | 8.1 | 8.1% | 4 |
| skm.Ryubot 1.0 | 9.8 | 6.8% | 4 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.5 | 89.2 | 24 / 35 | 5759 |
| 2 | 1 | 69.7 | 93.3 | 27 / 35 | 6072 |
| 3 | 1 | 67.8 | 86.3 | 23 / 35 | 5819 |
| 4 | 1 | 68.8 | 87.6 | 25 / 35 | 6169 |
| 5 | 1 | 68.9 | 89.2 | 27 / 35 | 5802 |
| 6 | 1 | 67.9 | 85.1 | 25 / 35 | 5852 |
| 7 | 1 | 69.2 | 88.3 | 26 / 35 | 6315 |
| 8 | 1 | 71.1 | 93.0 | 30 / 35 | 6748 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| germ.TheMind .2 | 47 | 96% |
| stelo.UntouchableNano 1.3 | 36 | 67% |
| com.syncleus.robocode.Dreadnaught 0.1 | 33 | 97% |
| agrach.Dalek 1.0 | 26 | 92% |
| EBBU.Sim2 1.02 | 25 | 96% |
| mb.Beast 0.1 | 22 | 100% |
| lmk.ACPFinal 0.1 | 19 | 95% |
| skm.Ryubot 1.0 | 15 | 100% |
| mn.nano.perceptual.Impact 1.3.0 | 4 | 75% |

Hadur died in 73 of 280 rounds, at a mean tick of 443. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| mn.nano.perceptual.Impact 1.3.0 | 23 | 32% | 32 |
| stelo.UntouchableNano 1.3 | 17 | 23% | 36 |
| com.syncleus.robocode.Dreadnaught 0.1 | 8 | 11% | 50 |
| lmk.ACPFinal 0.1 | 8 | 11% | 31 |
| agrach.Dalek 1.0 | 7 | 10% | 45 |
| EBBU.Sim2 1.02 | 4 | 5% | 26 |
| mb.Beast 0.1 | 2 | 3% | 33 |
| germ.TheMind .2 | 2 | 3% | 21 |
| skm.Ryubot 1.0 | 2 | 3% | 6 |

Posture (Hadur's M records, 264 rounds): 122465 melee ticks, 33160 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 131 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 86 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 8.

Targeting waves (264 rounds): 40263 sent, 34065 reached their opponent, 9754 virtual hits (28.6% of those reached).

## Melee bench: F38

hadur117.Hadur 3.27mc against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 2096 over 8 battles (262.0 per battle, most in one battle 299). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.7 | 91.5 | 187 / 280 | 1.76 | 20.2% | 44007 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mc | 1.0 | 20.2% | 187 |
| justin.Mallais 14.0 | 2.0 | 15.6% | 53 |
| bvh.mini.Freya 0.55 | 3.0 | 13.2% | 17 |
| bts.mega.Gnarly 1.4 | 4.6 | 10.7% | 16 |
| cs.Wren 1.0 | 5.0 | 10.1% | 4 |
| kdf.KoulDestroyer 1.0 | 5.5 | 9.4% | 3 |
| davidalves.net.DuelistNanoMelee 1.01 | 7.1 | 7.0% | 0 |
| kawigi.spare.SpareParts 0.7.6nosnd | 7.8 | 6.1% | 0 |
| matt.UnderDark3 2.4.34 | 9.1 | 4.3% | 0 |
| bzdp.BoxCar 2.0 | 9.9 | 3.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.8 | 93.3 | 25 / 35 | 5903 |
| 2 | 1 | 69.4 | 89.2 | 21 / 35 | 5130 |
| 3 | 1 | 70.4 | 89.8 | 23 / 35 | 5492 |
| 4 | 1 | 71.8 | 94.9 | 27 / 35 | 5597 |
| 5 | 1 | 70.5 | 91.1 | 23 / 35 | 5592 |
| 6 | 1 | 70.3 | 91.7 | 21 / 35 | 5312 |
| 7 | 1 | 71.3 | 91.7 | 25 / 35 | 5648 |
| 8 | 1 | 70.0 | 90.2 | 22 / 35 | 5333 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| justin.Mallais 14.0 | 117 | 84% |
| bts.mega.Gnarly 1.4 | 38 | 76% |
| bvh.mini.Freya 0.55 | 37 | 81% |
| cs.Wren 1.0 | 17 | 94% |
| kdf.KoulDestroyer 1.0 | 10 | 80% |
| davidalves.net.DuelistNanoMelee 1.01 | 4 | 100% |
| kawigi.spare.SpareParts 0.7.6nosnd | 1 | 100% |
| matt.UnderDark3 2.4.34 | 1 | 100% |

Hadur died in 95 of 280 rounds, at a mean tick of 784. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| justin.Mallais 14.0 | 36 | 38% | 117 |
| bvh.mini.Freya 0.55 | 18 | 19% | 47 |
| bts.mega.Gnarly 1.4 | 17 | 18% | 51 |
| kdf.KoulDestroyer 1.0 | 11 | 12% | 19 |
| cs.Wren 1.0 | 6 | 6% | 26 |
| davidalves.net.DuelistNanoMelee 1.01 | 4 | 4% | 9 |
| kawigi.spare.SpareParts 0.7.6nosnd | 2 | 2% | 6 |
| matt.UnderDark3 2.4.34 | 1 | 1% | 4 |
| bzdp.BoxCar 2.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 266 rounds): 178565 melee ticks, 67292 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 397 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 272 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 14.

Targeting waves (266 rounds): 56672 sent, 49888 reached their opponent, 10238 virtual hits (20.5% of those reached).

## Melee bench: F39

hadur117.Hadur 3.27mc against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 1381 over 8 battles (172.6 per battle, most in one battle 226). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.4 | 95.6 | 225 / 280 | 1.35 | 24.1% | 49822 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mc | 1.0 | 24.1% | 225 |
| bvh.fry.Freya 0.82 | 2.0 | 16.1% | 14 |
| az.Ololobot 0.2.4 | 3.0 | 13.4% | 30 |
| winamp32.micro.MicroMacro 1.0 | 4.3 | 9.7% | 3 |
| gimp.GimpBot 0.1 | 5.5 | 8.5% | 2 |
| apollokidd.ApolloKidd 0.9 | 6.1 | 8.2% | 1 |
| stelo.SoRobotNanoMelee 1.2 | 6.3 | 7.9% | 5 |
| whitesquare.robots.SkynetAdvanced 1.1 | 8.3 | 6.4% | 0 |
| dcs.Eater_of_Worlds 1.1.3-A | 8.6 | 5.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.5 | 95.7 | 28 / 35 | 6244 |
| 2 | 1 | 73.1 | 96.8 | 30 / 35 | 6678 |
| 3 | 1 | 71.8 | 96.1 | 28 / 35 | 5841 |
| 4 | 1 | 72.9 | 96.1 | 29 / 35 | 6505 |
| 5 | 1 | 72.5 | 95.4 | 29 / 35 | 6077 |
| 6 | 1 | 71.8 | 93.2 | 26 / 35 | 6008 |
| 7 | 1 | 72.5 | 94.6 | 26 / 35 | 6463 |
| 8 | 1 | 72.1 | 96.8 | 29 / 35 | 6006 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| az.Ololobot 0.2.4 | 107 | 86% |
| bvh.fry.Freya 0.82 | 105 | 90% |
| winamp32.micro.MicroMacro 1.0 | 21 | 90% |
| stelo.SoRobotNanoMelee 1.2 | 12 | 92% |
| gimp.GimpBot 0.1 | 8 | 100% |
| dcs.Eater_of_Worlds 1.1.3-A | 1 | 100% |

Hadur died in 55 of 280 rounds, at a mean tick of 1053. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| az.Ololobot 0.2.4 | 23 | 42% | 124 |
| bvh.fry.Freya 0.82 | 22 | 40% | 88 |
| stelo.SoRobotNanoMelee 1.2 | 5 | 9% | 12 |
| winamp32.micro.MicroMacro 1.0 | 3 | 5% | 30 |
| gimp.GimpBot 0.1 | 1 | 2% | 13 |
| whitesquare.robots.SkynetAdvanced 1.1 | 1 | 2% | 8 |
| apollokidd.ApolloKidd 0.9 | 0 | 0% | 3 |

Posture (Hadur's M records, 265 rounds): 198329 melee ticks, 114264 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 389 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 35 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 6.

Targeting waves (265 rounds): 57667 sent, 51840 reached their opponent, 10186 virtual hits (19.6% of those reached).

## Melee bench: F40

hadur117.Hadur 3.27mc against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 2017 over 8 battles (252.1 per battle, most in one battle 287). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.9 | 92.0 | 209 / 280 | 1.72 | 21.2% | 46558 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mc | 1.0 | 21.2% | 209 |
| kawigi.mini.Coriantumr 1.1 | 2.0 | 14.6% | 29 |
| kano.gamma.KanoGamma 1.8 | 3.3 | 12.2% | 20 |
| Polkwane.SmashMelee 1.0 | 4.4 | 10.8% | 8 |
| mz.AntiGrav 1.0 | 4.4 | 11.0% | 6 |
| alpha.BlackIce 1.0 | 6.4 | 8.7% | 2 |
| stelo.Randomness 1.0 | 6.6 | 8.5% | 5 |
| amk.superstrike.SuperStrike 0.3 | 8.0 | 6.5% | 1 |
| testantiswapgun.AntiSwap 1.0 | 9.4 | 3.5% | 0 |
| sample.Corners 1.0 | 9.6 | 3.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.0 | 92.7 | 26 / 35 | 5888 |
| 2 | 1 | 72.8 | 94.3 | 29 / 35 | 6218 |
| 3 | 1 | 70.9 | 89.8 | 24 / 35 | 5557 |
| 4 | 1 | 71.9 | 92.4 | 27 / 35 | 5548 |
| 5 | 1 | 72.2 | 94.0 | 27 / 35 | 5824 |
| 6 | 1 | 71.1 | 88.3 | 23 / 35 | 5885 |
| 7 | 1 | 72.2 | 92.1 | 27 / 35 | 6007 |
| 8 | 1 | 71.7 | 92.7 | 26 / 35 | 5631 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kawigi.mini.Coriantumr 1.1 | 85 | 94% |
| kano.gamma.KanoGamma 1.8 | 51 | 82% |
| Polkwane.SmashMelee 1.0 | 41 | 100% |
| mz.AntiGrav 1.0 | 32 | 97% |
| alpha.BlackIce 1.0 | 7 | 86% |
| stelo.Randomness 1.0 | 6 | 83% |
| amk.superstrike.SuperStrike 0.3 | 4 | 100% |

Hadur died in 72 of 280 rounds, at a mean tick of 769. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kawigi.mini.Coriantumr 1.1 | 26 | 36% | 84 |
| kano.gamma.KanoGamma 1.8 | 17 | 24% | 71 |
| Polkwane.SmashMelee 1.0 | 9 | 13% | 41 |
| alpha.BlackIce 1.0 | 7 | 10% | 23 |
| stelo.Randomness 1.0 | 7 | 10% | 20 |
| mz.AntiGrav 1.0 | 4 | 6% | 26 |
| amk.superstrike.SuperStrike 0.3 | 2 | 3% | 8 |
| testantiswapgun.AntiSwap 1.0 | 0 | 0% | 4 |
| sample.Corners 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 267 rounds): 191143 melee ticks, 64306 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 71 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 71 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 15.

Targeting waves (267 rounds): 61277 sent, 54658 reached their opponent, 11376 virtual hits (20.8% of those reached).

## Melee bench: F41

hadur117.Hadur 3.27mc against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 1248 over 8 battles (156.0 per battle, most in one battle 194). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.9 | 89.6 | 175 / 280 | 1.94 | 19.3% | 39271 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mc | 1.0 | 19.3% | 175 |
| eem.EvBotNG v12.8 | 2.0 | 15.9% | 76 |
| ary.Swarm 1.1 | 3.4 | 13.0% | 5 |
| lessonz.robocode.Oz 0.5.0 | 3.6 | 12.6% | 12 |
| simonton.nano.MeleeSeed 1.8 | 5.0 | 10.6% | 10 |
| shrub.Silver v048 | 6.0 | 8.7% | 0 |
| zyx.nano.Ant 1.1 | 7.0 | 7.0% | 0 |
| jsal.Jsalbot 1.0 | 8.4 | 5.5% | 2 |
| stelo.Mirror 1.1 | 8.6 | 5.2% | 0 |
| acogdev.alpha 0.2 | 10.0 | 2.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.4 | 89.2 | 22 / 35 | 4659 |
| 2 | 1 | 69.5 | 88.6 | 19 / 35 | 4826 |
| 3 | 1 | 68.0 | 85.7 | 18 / 35 | 4228 |
| 4 | 1 | 70.5 | 91.4 | 23 / 35 | 4996 |
| 5 | 1 | 70.0 | 90.5 | 22 / 35 | 4898 |
| 6 | 1 | 70.0 | 89.2 | 24 / 35 | 5042 |
| 7 | 1 | 70.8 | 91.1 | 23 / 35 | 5444 |
| 8 | 1 | 70.8 | 90.8 | 24 / 35 | 5178 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.EvBotNG v12.8 | 113 | 68% |
| lessonz.robocode.Oz 0.5.0 | 38 | 95% |
| ary.Swarm 1.1 | 36 | 97% |
| simonton.nano.MeleeSeed 1.8 | 24 | 96% |
| zyx.nano.Ant 1.1 | 2 | 100% |
| stelo.Mirror 1.1 | 1 | 100% |
| shrub.Silver v048 | 1 | 100% |

Hadur died in 105 of 280 rounds, at a mean tick of 955. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.EvBotNG v12.8 | 55 | 52% | 140 |
| lessonz.robocode.Oz 0.5.0 | 18 | 17% | 39 |
| ary.Swarm 1.1 | 16 | 15% | 43 |
| simonton.nano.MeleeSeed 1.8 | 12 | 11% | 36 |
| shrub.Silver v048 | 3 | 3% | 12 |
| zyx.nano.Ant 1.1 | 1 | 1% | 2 |
| jsal.Jsalbot 1.0 | 0 | 0% | 5 |
| acogdev.alpha 0.2 | 0 | 0% | 1 |
| stelo.Mirror 1.1 | 0 | 0% | 1 |

Posture (Hadur's M records, 266 rounds): 198313 melee ticks, 101565 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 357 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 166 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 7.

Targeting waves (266 rounds): 63515 sent, 57012 reached their opponent, 9056 virtual hits (15.9% of those reached).

## Melee bench: F42

hadur117.Hadur 3.27mc against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 1351 over 8 battles (168.9 per battle, most in one battle 214). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.1 | 95.7 | 235 / 280 | 1.39 | 22.4% | 55050 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mc | 1.0 | 22.4% | 235 |
| wompi.Wallaby 5.1 | 2.0 | 14.8% | 20 |
| maribo.mini.MiniQuester 0.1 | 3.1 | 12.9% | 10 |
| ara.Shera 0.88 | 3.9 | 12.1% | 15 |
| amz.NanoClone 1.41 | 5.0 | 9.1% | 0 |
| dsw.StaticD 1.0 | 6.6 | 6.4% | 0 |
| maribo.IotaCT 1.1 | 7.3 | 6.4% | 0 |
| stelo.MirrorMicro 1.0 | 8.0 | 5.8% | 0 |
| mme.NikeEnhanced 2.0 | 8.3 | 5.7% | 0 |
| de.simpleworks.robocode.bots.swiBot 1.1 | 9.9 | 4.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.2 | 93.3 | 27 / 35 | 6600 |
| 2 | 1 | 74.2 | 99.0 | 34 / 35 | 7246 |
| 3 | 1 | 72.3 | 93.7 | 26 / 35 | 6503 |
| 4 | 1 | 72.5 | 94.3 | 28 / 35 | 6592 |
| 5 | 1 | 72.8 | 94.0 | 29 / 35 | 6756 |
| 6 | 1 | 74.0 | 98.1 | 31 / 35 | 7257 |
| 7 | 1 | 74.2 | 99.0 | 32 / 35 | 7201 |
| 8 | 1 | 72.8 | 94.3 | 28 / 35 | 6895 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| wompi.Wallaby 5.1 | 134 | 96% |
| maribo.mini.MiniQuester 0.1 | 75 | 93% |
| ara.Shera 0.88 | 39 | 82% |
| amz.NanoClone 1.41 | 3 | 100% |
| dsw.StaticD 1.0 | 2 | 100% |

Hadur died in 47 of 280 rounds, at a mean tick of 905. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| ara.Shera 0.88 | 20 | 43% | 63 |
| wompi.Wallaby 5.1 | 16 | 34% | 123 |
| maribo.mini.MiniQuester 0.1 | 7 | 15% | 74 |
| amz.NanoClone 1.41 | 3 | 6% | 8 |
| mme.NikeEnhanced 2.0 | 1 | 2% | 3 |
| dsw.StaticD 1.0 | 0 | 0% | 6 |
| stelo.MirrorMicro 1.0 | 0 | 0% | 2 |
| de.simpleworks.robocode.bots.swiBot 1.1 | 0 | 0% | 1 |

Posture (Hadur's M records, 264 rounds): 204771 melee ticks, 72105 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 32 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 32 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 8.

Targeting waves (264 rounds): 63193 sent, 56884 reached their opponent, 12115 virtual hits (21.3% of those reached).

## Melee bench: F43

hadur117.Hadur 3.27mc against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 1394 over 8 battles (174.3 per battle, most in one battle 192). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.4 | 83.9 | 97 / 280 | 2.45 | 17.5% | 37416 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| jk.melee.Neuromancer 7.12 | 1.0 | 19.9% | 151 |
| hadur117.Hadur 3.27mc | 2.0 | 17.5% | 97 |
| brainfade.melee.Dusk 0.44 | 3.4 | 12.5% | 23 |
| dummy.micro.Sparrow 2.5 | 4.3 | 11.3% | 8 |
| wcsv.melee.EngineerMelee 0.1 | 4.5 | 10.9% | 2 |
| Krabb.akim2.Akim2 1.1b | 5.9 | 9.3% | 1 |
| jab.DiamondStealer 5 | 7.5 | 7.4% | 0 |
| mz.NanoGod 2.02 | 7.5 | 7.4% | 1 |
| cvt.Firsty 1.0 | 9.0 | 3.5% | 0 |
| sample.SittingDuck 1.0 | 10.0 | 0.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 68.2 | 82.2 | 14 / 35 | 4578 |
| 2 | 2 | 67.5 | 81.6 | 11 / 35 | 4593 |
| 3 | 2 | 69.1 | 84.1 | 14 / 35 | 4889 |
| 4 | 2 | 69.1 | 85.4 | 11 / 35 | 4946 |
| 5 | 2 | 68.5 | 84.4 | 13 / 35 | 4653 |
| 6 | 2 | 68.1 | 83.5 | 13 / 35 | 4635 |
| 7 | 2 | 69.0 | 87.3 | 13 / 35 | 4655 |
| 8 | 2 | 67.3 | 82.9 | 8 / 35 | 4467 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| jk.melee.Neuromancer 7.12 | 135 | 44% |
| brainfade.melee.Dusk 0.44 | 27 | 67% |
| dummy.micro.Sparrow 2.5 | 11 | 91% |
| wcsv.melee.EngineerMelee 0.1 | 6 | 100% |
| jab.DiamondStealer 5 | 2 | 100% |
| mz.NanoGod 2.02 | 1 | 100% |
| Krabb.akim2.Akim2 1.1b | 1 | 100% |

Hadur died in 186 of 280 rounds, at a mean tick of 1439. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| jk.melee.Neuromancer 7.12 | 112 | 60% | 171 |
| brainfade.melee.Dusk 0.44 | 31 | 17% | 51 |
| wcsv.melee.EngineerMelee 0.1 | 15 | 8% | 17 |
| dummy.micro.Sparrow 2.5 | 13 | 7% | 22 |
| mz.NanoGod 2.02 | 6 | 3% | 7 |
| Krabb.akim2.Akim2 1.1b | 3 | 2% | 6 |
| jab.DiamondStealer 5 | 2 | 1% | 3 |
| cvt.Firsty 1.0 | 1 | 1% | 2 |
3 death(s) with no robot to name.

Posture (Hadur's M records, 266 rounds): 204814 melee ticks, 202087 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 462 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 249 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 10.

Targeting waves (266 rounds): 62812 sent, 56213 reached their opponent, 9315 virtual hits (16.6% of those reached).

## Melee bench: F44

hadur117.Hadur 3.27mc against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 2761 over 8 battles (345.1 per battle, most in one battle 398). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.5 | 94.0 | 220 / 280 | 1.54 | 21.9% | 50774 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mc | 1.0 | 21.9% | 220 |
| stelo.Liblix 0.3.1 | 2.1 | 15.7% | 42 |
| tzu.TheArtOfWar 1.2 | 2.9 | 14.0% | 13 |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 4.3 | 9.1% | 1 |
| wompi.Quokka 1.6 | 6.0 | 7.8% | 0 |
| jwirde.Gort 2.0 | 6.4 | 7.5% | 2 |
| disan.Chair 2.2.0 | 6.5 | 7.7% | 2 |
| stf.PanzerGeneral 0.1 | 6.9 | 7.2% | 0 |
| amk.jointstrike.JointStrike 0.2 | 9.4 | 4.8% | 0 |
| sample.Crazy 1.0 | 9.6 | 4.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.3 | 99.4 | 33 / 35 | 6558 |
| 2 | 1 | 73.4 | 94.6 | 29 / 35 | 6748 |
| 3 | 1 | 72.7 | 94.9 | 25 / 35 | 6569 |
| 4 | 1 | 71.8 | 92.4 | 27 / 35 | 5912 |
| 5 | 1 | 72.3 | 93.3 | 27 / 35 | 6329 |
| 6 | 1 | 72.4 | 94.3 | 26 / 35 | 6263 |
| 7 | 1 | 70.3 | 87.9 | 24 / 35 | 5653 |
| 8 | 1 | 73.2 | 95.6 | 29 / 35 | 6742 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| stelo.Liblix 0.3.1 | 131 | 86% |
| tzu.TheArtOfWar 1.2 | 78 | 92% |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 14 | 100% |
| disan.Chair 2.2.0 | 10 | 90% |
| wompi.Quokka 1.6 | 4 | 100% |
| jwirde.Gort 2.0 | 3 | 100% |
| stf.PanzerGeneral 0.1 | 2 | 100% |
| amk.jointstrike.JointStrike 0.2 | 2 | 100% |
| sample.Crazy 1.0 | 1 | 100% |

Hadur died in 60 of 280 rounds, at a mean tick of 861. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| stelo.Liblix 0.3.1 | 36 | 60% | 159 |
| tzu.TheArtOfWar 1.2 | 12 | 20% | 64 |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 5 | 8% | 15 |
| wompi.Quokka 1.6 | 2 | 3% | 13 |
| stf.PanzerGeneral 0.1 | 2 | 3% | 6 |
| jwirde.Gort 2.0 | 1 | 2% | 12 |
| disan.Chair 2.2.0 | 1 | 2% | 6 |
| amk.jointstrike.JointStrike 0.2 | 1 | 2% | 3 |

Posture (Hadur's M records, 263 rounds): 191350 melee ticks, 78481 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 216 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (263 rounds): longest scan gap while four or more were alive 130 ticks (263 rounds over 8); rounds whose longest gap at any count was over 8: 263; robots dropped as dead without a death event: 8.

Targeting waves (263 rounds): 64306 sent, 58005 reached their opponent, 11680 virtual hits (20.1% of those reached).

## Melee bench: F45

hadur117.Hadur 3.27mc against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 2331 over 8 battles (291.4 per battle, most in one battle 315). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.6 | 89.5 | 166 / 280 | 1.95 | 20.6% | 47482 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mc | 1.0 | 20.6% | 166 |
| eem.IWillFireNoBullet v2.8 | 3.1 | 11.4% | 82 |
| jje.BagPuss 1.2 | 3.1 | 11.8% | 10 |
| myl.nano.Graviton 1.10 | 3.8 | 11.1% | 7 |
| sul.Lunar 1.1 | 4.1 | 10.8% | 14 |
| hvilela.HVilela 0.9 | 6.5 | 8.7% | 0 |
| fm.claire 1.7 | 7.3 | 8.2% | 0 |
| pez.mini.ChironexFleckeri 0.5 | 7.3 | 8.1% | 2 |
| wit.Deep7 2.0 | 9.0 | 5.4% | 0 |
| abud.ThirdRobo 1.0 | 9.9 | 3.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.7 | 89.8 | 19 / 35 | 5944 |
| 2 | 1 | 70.5 | 87.9 | 21 / 35 | 5984 |
| 3 | 1 | 69.1 | 87.3 | 20 / 35 | 5616 |
| 4 | 1 | 68.9 | 86.0 | 17 / 35 | 5486 |
| 5 | 1 | 72.1 | 93.7 | 23 / 35 | 6459 |
| 6 | 1 | 71.9 | 94.0 | 23 / 35 | 6174 |
| 7 | 1 | 69.2 | 86.3 | 18 / 35 | 5379 |
| 8 | 1 | 71.9 | 90.8 | 25 / 35 | 6440 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.IWillFireNoBullet v2.8 | 90 | 52% |
| jje.BagPuss 1.2 | 42 | 90% |
| sul.Lunar 1.1 | 33 | 82% |
| myl.nano.Graviton 1.10 | 26 | 92% |
| pez.mini.ChironexFleckeri 0.5 | 13 | 100% |
| wit.Deep7 2.0 | 10 | 100% |
| fm.claire 1.7 | 5 | 100% |
| hvilela.HVilela 0.9 | 2 | 100% |

Hadur died in 115 of 280 rounds, at a mean tick of 1493. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.IWillFireNoBullet v2.8 | 50 | 43% | 0 |
| jje.BagPuss 1.2 | 17 | 15% | 85 |
| sul.Lunar 1.1 | 15 | 13% | 67 |
| myl.nano.Graviton 1.10 | 15 | 13% | 45 |
| fm.claire 1.7 | 8 | 7% | 22 |
| hvilela.HVilela 0.9 | 6 | 5% | 20 |
| pez.mini.ChironexFleckeri 0.5 | 3 | 3% | 28 |
| wit.Deep7 2.0 | 0 | 0% | 10 |
| abud.ThirdRobo 1.0 | 0 | 0% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 266 rounds): 240536 melee ticks, 126348 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 700 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 163 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 12.

Targeting waves (266 rounds): 73782 sent, 67368 reached their opponent, 10130 virtual hits (15.0% of those reached).

## Melee bench: F46

hadur117.Hadur 3.27mc against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 1736 over 8 battles (217.0 per battle, most in one battle 241). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.2 | 87.7 | 126 / 280 | 2.10 | 18.1% | 37049 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mc | 1.3 | 18.1% | 126 |
| kc.mini.Mirage 0.2 | 2.3 | 16.4% | 51 |
| rsalesc.melee.Medina 0.4.5 | 2.5 | 16.1% | 89 |
| mz.MicroSheep 1.0 | 4.5 | 10.1% | 3 |
| sadoner.killer 0.2 | 5.5 | 9.4% | 3 |
| cx.Princess 1.0 | 5.5 | 9.1% | 6 |
| arthord.NanoSatanMelee Beta | 6.6 | 7.8% | 2 |
| jeremyreeder.collective.Prophet 5 | 8.3 | 5.5% | 0 |
| kurios.DOSexe .9a | 8.6 | 4.9% | 0 |
| mbro.Detektor3 0.1.1 | 10.0 | 2.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.8 | 91.7 | 20 / 35 | 4739 |
| 2 | 2 | 66.8 | 85.4 | 10 / 35 | 4429 |
| 3 | 2 | 66.7 | 82.2 | 15 / 35 | 4460 |
| 4 | 1 | 69.1 | 90.5 | 17 / 35 | 4780 |
| 5 | 1 | 69.1 | 89.8 | 18 / 35 | 4839 |
| 6 | 1 | 66.6 | 83.8 | 11 / 35 | 4508 |
| 7 | 1 | 69.8 | 90.8 | 19 / 35 | 4916 |
| 8 | 1 | 67.7 | 87.6 | 16 / 35 | 4378 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kc.mini.Mirage 0.2 | 105 | 79% |
| rsalesc.melee.Medina 0.4.5 | 60 | 38% |
| cx.Princess 1.0 | 16 | 75% |
| mz.MicroSheep 1.0 | 8 | 75% |
| sadoner.killer 0.2 | 3 | 67% |

Hadur died in 154 of 280 rounds, at a mean tick of 1051. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rsalesc.melee.Medina 0.4.5 | 66 | 43% | 93 |
| kc.mini.Mirage 0.2 | 57 | 37% | 135 |
| sadoner.killer 0.2 | 10 | 6% | 11 |
| arthord.NanoSatanMelee Beta | 8 | 5% | 10 |
| cx.Princess 1.0 | 6 | 4% | 15 |
| mz.MicroSheep 1.0 | 5 | 3% | 14 |
| kurios.DOSexe .9a | 2 | 1% | 2 |

Posture (Hadur's M records, 267 rounds): 204613 melee ticks, 104646 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 64 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 64 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 14.

Targeting waves (267 rounds): 58149 sent, 51462 reached their opponent, 7527 virtual hits (14.6% of those reached).

