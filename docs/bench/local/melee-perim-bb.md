# Bench suite: melee-census-317.txt

## Melee bench: F01

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 344 over 8 battles (43.0 per battle, most in one battle 53). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.6 | 89.8 | 153 / 280 | 1.92 | 19.1% | 44939 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.1 | 19.1% | 153 |
| voidious.Diamond 1.8.28 | 1.9 | 18.1% | 101 |
| sgp.JollyNinja 3.53 | 3.8 | 11.5% | 20 |
| simonton.nano.WeekendObsession_Melee 1.0 | 4.1 | 11.0% | 1 |
| lorneswork.Predator 1.0 | 5.1 | 10.0% | 4 |
| mz.MicroGodMelee 1 | 5.3 | 9.8% | 2 |
| adt.Ar2 1.0 | 6.8 | 7.7% | 2 |
| kawigi.sbf.FloodSonnet 0.9 | 8.3 | 5.2% | 0 |
| skm.butterfly 1.0 | 8.8 | 4.6% | 0 |
| mym.EdgeStalker 1.0 | 10.0 | 2.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.0 | 93.3 | 24 / 35 | 6019 |
| 2 | 1 | 69.1 | 87.3 | 16 / 35 | 5573 |
| 3 | 1 | 70.0 | 92.1 | 20 / 35 | 5520 |
| 4 | 1 | 69.3 | 87.6 | 16 / 35 | 5924 |
| 5 | 2 | 69.6 | 90.5 | 19 / 35 | 5519 |
| 6 | 1 | 69.5 | 89.2 | 18 / 35 | 5618 |
| 7 | 1 | 69.5 | 89.8 | 19 / 35 | 5747 |
| 8 | 1 | 69.0 | 88.6 | 21 / 35 | 5019 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| voidious.Diamond 1.8.28 | 158 | 61% |
| sgp.JollyNinja 3.53 | 36 | 67% |
| mz.MicroGodMelee 1 | 15 | 93% |
| lorneswork.Predator 1.0 | 10 | 70% |
| simonton.nano.WeekendObsession_Melee 1.0 | 9 | 89% |
| adt.Ar2 1.0 | 2 | 100% |
| kawigi.sbf.FloodSonnet 0.9 | 1 | 100% |

Hadur died in 131 of 280 rounds, at a mean tick of 1254. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| voidious.Diamond 1.8.28 | 79 | 60% | 177 |
| sgp.JollyNinja 3.53 | 20 | 15% | 33 |
| lorneswork.Predator 1.0 | 9 | 7% | 20 |
| simonton.nano.WeekendObsession_Melee 1.0 | 8 | 6% | 17 |
| mz.MicroGodMelee 1 | 6 | 5% | 22 |
| adt.Ar2 1.0 | 5 | 4% | 8 |
| kawigi.sbf.FloodSonnet 0.9 | 1 | 1% | 2 |
| skm.butterfly 1.0 | 0 | 0% | 1 |
3 death(s) with no robot to name.

Posture (Hadur's M records, 265 rounds): 179507 melee ticks, 288826 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 70 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 70 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 56694 sent, 50149 reached their opponent, 9454 virtual hits (18.9% of those reached).

## Melee bench: F02

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 410 over 8 battles (51.3 per battle, most in one battle 63). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.9 | 88.3 | 168 / 280 | 2.05 | 19.7% | 43785 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 19.7% | 168 |
| pulsar.PulsarMax 0.8.9 | 2.5 | 14.1% | 42 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 2.6 | 13.3% | 36 |
| lrem.micro.SpikeSoldier 0.4 | 4.1 | 11.4% | 3 |
| com.cohesiva.robocode.ManOwaR 1.0 | 4.8 | 10.4% | 13 |
| fnc.bandit.Bandit 5.2.0 | 6.9 | 7.7% | 1 |
| Noran.BitchingElk 0.054 | 7.1 | 7.7% | 10 |
| sch.Simone 0.3d | 7.1 | 7.1% | 7 |
| stelo.PatternRobot 1.0 | 8.9 | 5.3% | 2 |
| fullsail.SweetTea 1.1 | 10.0 | 3.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.3 | 82.2 | 21 / 35 | 5681 |
| 2 | 1 | 70.1 | 88.3 | 22 / 35 | 5425 |
| 3 | 1 | 69.2 | 86.0 | 21 / 35 | 5312 |
| 4 | 1 | 71.1 | 93.3 | 19 / 35 | 5934 |
| 5 | 1 | 69.3 | 88.9 | 19 / 35 | 5108 |
| 6 | 1 | 71.1 | 90.8 | 27 / 35 | 5666 |
| 7 | 1 | 70.0 | 90.5 | 21 / 35 | 5233 |
| 8 | 1 | 69.1 | 86.3 | 18 / 35 | 5426 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| pulsar.PulsarMax 0.8.9 | 71 | 70% |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 60 | 77% |
| com.cohesiva.robocode.ManOwaR 1.0 | 27 | 85% |
| Noran.BitchingElk 0.054 | 19 | 89% |
| lrem.micro.SpikeSoldier 0.4 | 19 | 95% |
| sch.Simone 0.3d | 11 | 91% |
| fnc.bandit.Bandit 5.2.0 | 2 | 100% |
| stelo.PatternRobot 1.0 | 1 | 100% |
| fullsail.SweetTea 1.1 | 1 | 100% |

Hadur died in 114 of 280 rounds, at a mean tick of 908. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pulsar.PulsarMax 0.8.9 | 32 | 28% | 83 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 27 | 24% | 74 |
| com.cohesiva.robocode.ManOwaR 1.0 | 16 | 14% | 47 |
| lrem.micro.SpikeSoldier 0.4 | 16 | 14% | 24 |
| sch.Simone 0.3d | 9 | 8% | 19 |
| stelo.PatternRobot 1.0 | 7 | 6% | 8 |
| Noran.BitchingElk 0.054 | 4 | 4% | 15 |
| fnc.bandit.Bandit 5.2.0 | 3 | 3% | 6 |
| fullsail.SweetTea 1.1 | 0 | 0% | 3 |

Posture (Hadur's M records, 265 rounds): 215622 melee ticks, 65672 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 104 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 104 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 74866 sent, 68426 reached their opponent, 10966 virtual hits (16.0% of those reached).

## Melee bench: F03

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 285 over 8 battles (35.6 per battle, most in one battle 47). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.6 | 92.7 | 227 / 280 | 1.66 | 21.2% | 53833 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 21.2% | 227 |
| radnor.DoctorBob 1.42 | 2.0 | 14.2% | 24 |
| kawigi.nano.Lib 1.0 | 3.3 | 12.9% | 12 |
| vuen.Cake 2.51 | 3.8 | 12.2% | 15 |
| urdos.URDOS 1.3 | 5.0 | 8.8% | 0 |
| adt.Ar1 2.1 | 6.0 | 7.6% | 1 |
| oa.weak.FlyMk1 0.1 | 7.6 | 6.6% | 1 |
| ghent.ArthurPanzergon 1.0.0 | 7.9 | 6.4% | 0 |
| de.simpleworks.robocode.bots.swiBot 1.0 | 8.8 | 5.4% | 0 |
| bwbaugh.nano.Tirunculus 0.0.0a | 9.8 | 4.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.5 | 94.9 | 31 / 35 | 6972 |
| 2 | 1 | 73.6 | 97.5 | 32 / 35 | 7399 |
| 3 | 1 | 71.0 | 89.5 | 25 / 35 | 6940 |
| 4 | 1 | 71.6 | 93.3 | 30 / 35 | 6558 |
| 5 | 1 | 70.6 | 91.4 | 26 / 35 | 6418 |
| 6 | 1 | 70.1 | 87.9 | 26 / 35 | 6371 |
| 7 | 1 | 71.4 | 93.7 | 29 / 35 | 6406 |
| 8 | 1 | 71.7 | 93.0 | 28 / 35 | 6769 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| vuen.Cake 2.51 | 91 | 89% |
| radnor.DoctorBob 1.42 | 90 | 97% |
| kawigi.nano.Lib 1.0 | 54 | 96% |
| adt.Ar1 2.1 | 3 | 100% |
| urdos.URDOS 1.3 | 3 | 100% |
| oa.weak.FlyMk1 0.1 | 1 | 100% |

Hadur died in 53 of 280 rounds, at a mean tick of 659. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| radnor.DoctorBob 1.42 | 17 | 32% | 91 |
| vuen.Cake 2.51 | 11 | 21% | 100 |
| bwbaugh.nano.Tirunculus 0.0.0a | 9 | 17% | 12 |
| kawigi.nano.Lib 1.0 | 8 | 15% | 52 |
| urdos.URDOS 1.3 | 5 | 9% | 11 |
| ghent.ArthurPanzergon 1.0.0 | 1 | 2% | 6 |
| de.simpleworks.robocode.bots.swiBot 1.0 | 1 | 2% | 2 |
| adt.Ar1 2.1 | 1 | 2% | 1 |
| oa.weak.FlyMk1 0.1 | 0 | 0% | 4 |

Posture (Hadur's M records, 264 rounds): 162902 melee ticks, 58232 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 62 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 62 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 2.

Targeting waves (264 rounds): 48644 sent, 42186 reached their opponent, 10186 virtual hits (24.1% of those reached).

## Melee bench: F04

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 262 over 8 battles (32.8 per battle, most in one battle 41). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.6 | 87.6 | 67 / 280 | 2.12 | 18.5% | 47169 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 22.0% | 193 |
| hadur117.Hadur 3.27bb | 2.0 | 18.5% | 67 |
| apc.LeeroyJenkins2 1.0 | 3.0 | 13.8% | 16 |
| josago.Jorgito 0.16 | 4.8 | 9.6% | 2 |
| TNT.TNT 0.99.1 | 5.0 | 9.1% | 2 |
| css.Delitioner 0.11 | 5.8 | 7.7% | 1 |
| tj.zombie1n 1.0.1 | 7.3 | 6.0% | 0 |
| rampancy.Durandal 2.1d | 7.5 | 5.5% | 1 |
| sp.Nanos.Ember 1.1 | 9.3 | 3.9% | 0 |
| spin.Bugstard 0.012b | 9.5 | 3.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 69.5 | 88.3 | 7 / 35 | 5953 |
| 2 | 2 | 67.5 | 82.2 | 4 / 35 | 5599 |
| 3 | 2 | 70.2 | 90.2 | 10 / 35 | 6141 |
| 4 | 2 | 70.7 | 88.6 | 11 / 35 | 6452 |
| 5 | 2 | 70.9 | 89.5 | 13 / 35 | 5255 |
| 6 | 2 | 70.1 | 90.5 | 10 / 35 | 6046 |
| 7 | 2 | 68.7 | 85.1 | 5 / 35 | 5971 |
| 8 | 2 | 68.9 | 86.3 | 7 / 35 | 5752 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 183 | 25% |
| apc.LeeroyJenkins2 1.0 | 20 | 45% |
| josago.Jorgito 0.16 | 6 | 83% |
| TNT.TNT 0.99.1 | 4 | 100% |
| css.Delitioner 0.11 | 3 | 100% |

Hadur died in 215 of 280 rounds, at a mean tick of 2275. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 151 | 70% | 196 |
| apc.LeeroyJenkins2 1.0 | 35 | 16% | 44 |
| josago.Jorgito 0.16 | 12 | 6% | 15 |
| TNT.TNT 0.99.1 | 11 | 5% | 17 |
| rampancy.Durandal 2.1d | 3 | 1% | 3 |
| tj.zombie1n 1.0.1 | 1 | 0% | 1 |
| css.Delitioner 0.11 | 0 | 0% | 3 |
| sp.Nanos.Ember 1.1 | 0 | 0% | 1 |
2 death(s) with no robot to name.

Posture (Hadur's M records, 265 rounds): 244346 melee ticks, 410731 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 65 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 65 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 72723 sent, 66224 reached their opponent, 9537 virtual hits (14.4% of those reached).

## Melee bench: F05

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 312 over 8 battles (39.0 per battle, most in one battle 44). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 65.5 | 79.7 | 68 / 280 | 2.83 | 16.0% | 34494 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| cb.fire.Firestarter 2.0f | 1.1 | 17.7% | 125 |
| justin.DemonicRage 3.4 | 2.3 | 16.5% | 57 |
| hadur117.Hadur 3.27bb | 2.6 | 16.0% | 68 |
| wompi.Numbat 2.1 | 4.0 | 12.7% | 16 |
| axeBots.HataMoto 3.09 | 5.4 | 9.3% | 12 |
| ms.Ares 0.19 | 5.6 | 8.9% | 4 |
| supersample.SuperBoxBot 1.0 | 7.4 | 5.6% | 0 |
| davidalves.net.DuelistMicroMelee 1.4 | 8.0 | 5.1% | 0 |
| GarmBox.Oranges 1.0 | 9.3 | 4.1% | 0 |
| Queens_teamrobot.UltraRazor 1.0 | 9.4 | 4.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 3 | 65.4 | 80.6 | 10 / 35 | 4105 |
| 2 | 2 | 66.7 | 82.5 | 11 / 35 | 4454 |
| 3 | 3 | 66.8 | 83.5 | 13 / 35 | 4407 |
| 4 | 3 | 64.8 | 77.1 | 7 / 35 | 4287 |
| 5 | 3 | 63.7 | 74.3 | 7 / 35 | 4125 |
| 6 | 2 | 65.5 | 79.7 | 7 / 35 | 4406 |
| 7 | 3 | 65.0 | 78.1 | 7 / 35 | 4320 |
| 8 | 2 | 66.2 | 81.9 | 6 / 35 | 4390 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| cb.fire.Firestarter 2.0f | 55 | 35% |
| justin.DemonicRage 3.4 | 51 | 63% |
| wompi.Numbat 2.1 | 13 | 77% |
| ms.Ares 0.19 | 6 | 50% |
| axeBots.HataMoto 3.09 | 5 | 80% |

Hadur died in 214 of 280 rounds, at a mean tick of 1074. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| cb.fire.Firestarter 2.0f | 79 | 37% | 103 |
| justin.DemonicRage 3.4 | 67 | 31% | 93 |
| wompi.Numbat 2.1 | 38 | 18% | 47 |
| axeBots.HataMoto 3.09 | 12 | 6% | 16 |
| ms.Ares 0.19 | 12 | 6% | 15 |
| supersample.SuperBoxBot 1.0 | 2 | 1% | 2 |
| Queens_teamrobot.UltraRazor 1.0 | 1 | 0% | 1 |
| GarmBox.Oranges 1.0 | 1 | 0% | 1 |
| davidalves.net.DuelistMicroMelee 1.4 | 0 | 0% | 2 |
2 death(s) with no robot to name.

Posture (Hadur's M records, 267 rounds): 199680 melee ticks, 110470 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 88 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 88 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 60305 sent, 53692 reached their opponent, 8470 virtual hits (15.8% of those reached).

## Melee bench: F06

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 316 over 8 battles (39.5 per battle, most in one battle 45). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.2 | 91.4 | 197 / 280 | 1.78 | 20.6% | 46489 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 20.6% | 197 |
| jekl.StoneGhost 0.7 | 2.0 | 14.8% | 34 |
| origin.SleepSiphon 1.7b | 3.1 | 13.6% | 35 |
| pe.minimelee.SandboxMiniMelee 1.1 | 3.9 | 11.8% | 12 |
| mld.Wisdom 1.0 | 5.1 | 9.7% | 1 |
| gg.Wolverine 2.0 | 5.9 | 8.8% | 2 |
| DBall.NUKE 0.1 | 7.8 | 6.2% | 0 |
| spinnercat.Omen 1.0 | 8.1 | 5.9% | 0 |
| ers.nano.hawk.HawkLA 3.0m | 8.1 | 6.2% | 1 |
| sample.Fire 1.0 | 10.0 | 2.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.5 | 87.9 | 24 / 35 | 5586 |
| 2 | 1 | 71.9 | 93.0 | 26 / 35 | 5896 |
| 3 | 1 | 71.1 | 92.7 | 25 / 35 | 5748 |
| 4 | 1 | 69.5 | 87.0 | 19 / 35 | 5614 |
| 5 | 1 | 72.6 | 94.6 | 28 / 35 | 6222 |
| 6 | 1 | 70.9 | 91.7 | 23 / 35 | 5589 |
| 7 | 1 | 70.5 | 89.8 | 25 / 35 | 5488 |
| 8 | 1 | 72.7 | 94.3 | 27 / 35 | 6346 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| jekl.StoneGhost 0.7 | 81 | 90% |
| origin.SleepSiphon 1.7b | 65 | 92% |
| pe.minimelee.SandboxMiniMelee 1.1 | 42 | 93% |
| gg.Wolverine 2.0 | 14 | 100% |
| mld.Wisdom 1.0 | 6 | 100% |
| ers.nano.hawk.HawkLA 3.0m | 3 | 100% |
| DBall.NUKE 0.1 | 2 | 100% |

Hadur died in 87 of 280 rounds, at a mean tick of 836. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| jekl.StoneGhost 0.7 | 34 | 39% | 97 |
| origin.SleepSiphon 1.7b | 27 | 31% | 78 |
| pe.minimelee.SandboxMiniMelee 1.1 | 16 | 18% | 61 |
| mld.Wisdom 1.0 | 4 | 5% | 16 |
| gg.Wolverine 2.0 | 3 | 3% | 12 |
| ers.nano.hawk.HawkLA 3.0m | 1 | 1% | 6 |
| DBall.NUKE 0.1 | 0 | 0% | 6 |
| sample.Fire 1.0 | 0 | 0% | 2 |
| spinnercat.Omen 1.0 | 0 | 0% | 2 |
2 death(s) with no robot to name.

Posture (Hadur's M records, 269 rounds): 194909 melee ticks, 62890 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 31 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (269 rounds): longest scan gap while four or more were alive 31 ticks (269 rounds over 8); rounds whose longest gap at any count was over 8: 269; robots dropped as dead without a death event: 0.

Targeting waves (269 rounds): 58989 sent, 52545 reached their opponent, 10942 virtual hits (20.8% of those reached).

## Melee bench: F07

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 225 over 8 battles (28.1 per battle, most in one battle 32). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.4 | 94.2 | 191 / 280 | 1.52 | 21.7% | 55706 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 21.7% | 191 |
| rsalesc.melee.Monk 0.3.6c | 2.4 | 16.3% | 34 |
| rtk.Tachikoma 1.0 | 2.6 | 16.0% | 37 |
| oog.melee.CapuletDroid 1.1 | 4.4 | 11.0% | 8 |
| franzor.Lizt 1.3.1 | 4.6 | 10.7% | 11 |
| lrem.micro.MoggFanatic 0.2 | 6.0 | 8.3% | 0 |
| exauge.GateKeeper 1.1.121g | 7.0 | 7.3% | 0 |
| skm.PateranBotlock2 1.0 | 8.0 | 4.8% | 0 |
| sample.Target 1.0 | 9.4 | 2.1% | 0 |
| drd.Dreadknoght 0.9 | 9.6 | 1.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.7 | 96.8 | 27 / 35 | 6738 |
| 2 | 1 | 73.5 | 95.2 | 23 / 35 | 6702 |
| 3 | 1 | 74.0 | 95.6 | 25 / 35 | 7255 |
| 4 | 1 | 74.2 | 94.9 | 26 / 35 | 7370 |
| 5 | 1 | 73.8 | 94.9 | 25 / 35 | 7044 |
| 6 | 1 | 74.0 | 96.5 | 27 / 35 | 7213 |
| 7 | 1 | 73.0 | 92.4 | 21 / 35 | 7019 |
| 8 | 1 | 71.4 | 87.3 | 17 / 35 | 6365 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rtk.Tachikoma 1.0 | 114 | 79% |
| rsalesc.melee.Monk 0.3.6c | 74 | 68% |
| franzor.Lizt 1.3.1 | 34 | 74% |
| oog.melee.CapuletDroid 1.1 | 25 | 96% |
| exauge.GateKeeper 1.1.121g | 2 | 100% |

Hadur died in 90 of 280 rounds, at a mean tick of 1435. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rtk.Tachikoma 1.0 | 38 | 42% | 126 |
| rsalesc.melee.Monk 0.3.6c | 33 | 37% | 97 |
| franzor.Lizt 1.3.1 | 10 | 11% | 4 |
| oog.melee.CapuletDroid 1.1 | 7 | 8% | 46 |
| exauge.GateKeeper 1.1.121g | 1 | 1% | 4 |
| lrem.micro.MoggFanatic 0.2 | 0 | 0% | 3 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 264 rounds): 238827 melee ticks, 182272 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 56 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 56 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 70025 sent, 63493 reached their opponent, 11964 virtual hits (18.8% of those reached).

## Melee bench: F08

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 496 over 8 battles (62.0 per battle, most in one battle 79). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.6 | 90.1 | 186 / 280 | 1.89 | 19.8% | 41275 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 19.8% | 186 |
| shrub.Vapour v159 | 2.6 | 13.0% | 39 |
| tm.Yuugao 1.0 | 2.8 | 12.5% | 29 |
| Krabb.sliNk.Garm 0.9u | 3.6 | 11.5% | 14 |
| com.spp.robocode.MostlyHarmless 010 | 5.0 | 9.8% | 10 |
| m3thos.Eva00 1.1 | 6.3 | 8.7% | 1 |
| jwst.DAD.DarkAndDarker 1.1 | 6.9 | 8.2% | 1 |
| qualidafial.MajorDick 1.0.1 | 8.0 | 6.5% | 0 |
| zyx.nano.BacillusComma 1.0 | 9.1 | 5.1% | 0 |
| SHAM.WOW 1.4 | 9.8 | 4.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.7 | 87.9 | 22 / 35 | 4848 |
| 2 | 1 | 70.8 | 93.7 | 29 / 35 | 5310 |
| 3 | 1 | 70.5 | 91.4 | 24 / 35 | 5528 |
| 4 | 1 | 70.1 | 90.8 | 24 / 35 | 5360 |
| 5 | 1 | 70.6 | 92.1 | 26 / 35 | 5406 |
| 6 | 1 | 68.8 | 86.3 | 24 / 35 | 4905 |
| 7 | 1 | 69.4 | 90.5 | 20 / 35 | 5169 |
| 8 | 1 | 68.1 | 88.3 | 17 / 35 | 4749 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| shrub.Vapour v159 | 61 | 75% |
| tm.Yuugao 1.0 | 56 | 80% |
| com.spp.robocode.MostlyHarmless 010 | 36 | 94% |
| Krabb.sliNk.Garm 0.9u | 35 | 83% |
| jwst.DAD.DarkAndDarker 1.1 | 14 | 93% |
| m3thos.Eva00 1.1 | 11 | 91% |
| qualidafial.MajorDick 1.0.1 | 5 | 100% |
| SHAM.WOW 1.4 | 2 | 100% |
| zyx.nano.BacillusComma 1.0 | 2 | 100% |

Hadur died in 96 of 280 rounds, at a mean tick of 799. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| shrub.Vapour v159 | 27 | 28% | 68 |
| tm.Yuugao 1.0 | 25 | 26% | 79 |
| Krabb.sliNk.Garm 0.9u | 15 | 16% | 44 |
| com.spp.robocode.MostlyHarmless 010 | 15 | 16% | 42 |
| jwst.DAD.DarkAndDarker 1.1 | 7 | 7% | 24 |
| zyx.nano.BacillusComma 1.0 | 4 | 4% | 11 |
| m3thos.Eva00 1.1 | 2 | 2% | 9 |
| SHAM.WOW 1.4 | 1 | 1% | 2 |
| qualidafial.MajorDick 1.0.1 | 0 | 0% | 1 |

Posture (Hadur's M records, 267 rounds): 188801 melee ticks, 59426 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 64 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 64 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 1.

Targeting waves (267 rounds): 61053 sent, 54413 reached their opponent, 9415 virtual hits (17.3% of those reached).

## Melee bench: F09

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 309 over 8 battles (38.6 per battle, most in one battle 53). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 64.1 | 75.7 | 94 / 280 | 3.19 | 15.5% | 29724 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| positive.Portia 1.26e | 1.1 | 17.5% | 116 |
| hadur117.Hadur 3.27bb | 1.9 | 15.5% | 94 |
| kc.micro.Figment 1.0 | 3.0 | 14.3% | 37 |
| yagami.Tidus 0.11 | 4.5 | 11.0% | 3 |
| pedersen.Grishnakh 1.0 | 4.6 | 10.9% | 18 |
| mc2.enemy.Original 0.9 | 6.0 | 9.1% | 10 |
| dft.Calliope 5.6 | 6.9 | 7.6% | 3 |
| step.nanoPri 1.0 | 8.4 | 5.3% | 0 |
| robar.nano.Assertive_Melee 0.2 | 8.8 | 4.9% | 0 |
| rdm.Dueler 0.4x | 9.9 | 4.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 64.1 | 76.2 | 10 / 35 | 3748 |
| 2 | 2 | 64.1 | 77.1 | 12 / 35 | 3679 |
| 3 | 2 | 64.3 | 73.7 | 14 / 35 | 4013 |
| 4 | 2 | 64.0 | 76.8 | 9 / 35 | 3524 |
| 5 | 2 | 63.4 | 75.6 | 9 / 35 | 3395 |
| 6 | 2 | 64.5 | 75.6 | 14 / 35 | 3684 |
| 7 | 1 | 64.9 | 77.1 | 15 / 35 | 3938 |
| 8 | 2 | 63.6 | 73.3 | 11 / 35 | 3743 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| positive.Portia 1.26e | 76 | 55% |
| kc.micro.Figment 1.0 | 36 | 75% |
| pedersen.Grishnakh 1.0 | 14 | 71% |
| yagami.Tidus 0.11 | 7 | 71% |
| mc2.enemy.Original 0.9 | 5 | 100% |
| step.nanoPri 1.0 | 2 | 100% |
| dft.Calliope 5.6 | 2 | 100% |
| rdm.Dueler 0.4x | 1 | 100% |

Hadur died in 187 of 280 rounds, at a mean tick of 791. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| positive.Portia 1.26e | 70 | 37% | 113 |
| kc.micro.Figment 1.0 | 32 | 17% | 62 |
| pedersen.Grishnakh 1.0 | 25 | 13% | 29 |
| yagami.Tidus 0.11 | 21 | 11% | 28 |
| mc2.enemy.Original 0.9 | 18 | 10% | 25 |
| dft.Calliope 5.6 | 9 | 5% | 10 |
| robar.nano.Assertive_Melee 0.2 | 7 | 4% | 8 |
| step.nanoPri 1.0 | 2 | 1% | 3 |
| rdm.Dueler 0.4x | 2 | 1% | 2 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 269 rounds): 190340 melee ticks, 59553 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 40 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (269 rounds): longest scan gap while four or more were alive 33 ticks (269 rounds over 8); rounds whose longest gap at any count was over 8: 269; robots dropped as dead without a death event: 0.

Targeting waves (269 rounds): 61848 sent, 55616 reached their opponent, 7755 virtual hits (13.9% of those reached).

## Melee bench: F10

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 380 over 8 battles (47.5 per battle, most in one battle 57). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.8 | 95.9 | 233 / 280 | 1.37 | 21.2% | 48065 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 21.2% | 233 |
| DTF.Kludgy 1.2b | 2.3 | 13.8% | 25 |
| ne.Chimera 1.2 | 3.1 | 13.0% | 7 |
| ejb.Polaris 1.0.1 | 3.6 | 12.2% | 10 |
| tvv.micro.Antares 1.1.1 | 5.4 | 10.0% | 3 |
| vStar.RAFzilla 2.15 | 5.6 | 9.8% | 2 |
| kurios.DOSexe .9b | 7.5 | 5.6% | 0 |
| sam.Samspin 1.0 | 8.4 | 5.4% | 0 |
| Grystrion.RandomTrackerNOREV 1.0 | 8.4 | 5.2% | 0 |
| donjezza.Muncho 1.0 | 9.8 | 3.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.8 | 99.0 | 33 / 35 | 6211 |
| 2 | 1 | 71.6 | 94.6 | 29 / 35 | 5873 |
| 3 | 1 | 71.5 | 94.6 | 26 / 35 | 5981 |
| 4 | 1 | 71.1 | 96.8 | 28 / 35 | 5532 |
| 5 | 1 | 72.7 | 97.8 | 31 / 35 | 6598 |
| 6 | 1 | 69.8 | 90.8 | 27 / 35 | 5257 |
| 7 | 1 | 73.3 | 98.1 | 30 / 35 | 6862 |
| 8 | 1 | 71.8 | 95.2 | 29 / 35 | 5751 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| DTF.Kludgy 1.2b | 93 | 84% |
| ejb.Polaris 1.0.1 | 58 | 95% |
| ne.Chimera 1.2 | 51 | 96% |
| vStar.RAFzilla 2.15 | 23 | 96% |
| tvv.micro.Antares 1.1.1 | 15 | 100% |
| kurios.DOSexe .9b | 7 | 100% |
| sam.Samspin 1.0 | 4 | 100% |
| donjezza.Muncho 1.0 | 2 | 100% |
| Grystrion.RandomTrackerNOREV 1.0 | 1 | 100% |

Hadur died in 47 of 280 rounds, at a mean tick of 899. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| DTF.Kludgy 1.2b | 25 | 53% | 93 |
| ne.Chimera 1.2 | 8 | 17% | 56 |
| ejb.Polaris 1.0.1 | 7 | 15% | 61 |
| vStar.RAFzilla 2.15 | 3 | 6% | 22 |
| tvv.micro.Antares 1.1.1 | 2 | 4% | 21 |
| kurios.DOSexe .9b | 2 | 4% | 17 |
| sam.Samspin 1.0 | 0 | 0% | 5 |
| donjezza.Muncho 1.0 | 0 | 0% | 3 |
| Grystrion.RandomTrackerNOREV 1.0 | 0 | 0% | 2 |

Posture (Hadur's M records, 265 rounds): 187781 melee ticks, 78356 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 80 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 80 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 59901 sent, 53551 reached their opponent, 9348 virtual hits (17.5% of those reached).

## Melee bench: F11

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 393 over 8 battles (49.1 per battle, most in one battle 59). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 65.9 | 82.1 | 121 / 280 | 2.61 | 17.0% | 33129 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.1 | 17.0% | 121 |
| rz.Aleph 0.34 | 2.0 | 15.7% | 62 |
| cx.mini.Nimrod 0.55 | 3.0 | 12.7% | 40 |
| djc.DynaBot 0.1.1 | 4.0 | 10.8% | 14 |
| uji.YellohFellah 1.0 | 5.8 | 9.0% | 14 |
| rdt199.Warlord 0.73 | 5.9 | 8.9% | 16 |
| br2.MobyDickBot 1.6 | 6.5 | 8.6% | 12 |
| KiraNL.Chupacabra 0.4 | 7.8 | 7.6% | 1 |
| jeremyreeder.Vincent 2011.12.09 | 9.1 | 5.2% | 0 |
| stelo.MirrorNano 1.3 | 9.9 | 4.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 63.4 | 74.6 | 12 / 35 | 3841 |
| 2 | 1 | 67.2 | 84.8 | 17 / 35 | 4471 |
| 3 | 1 | 65.6 | 81.6 | 11 / 35 | 4142 |
| 4 | 1 | 65.8 | 83.2 | 16 / 35 | 3957 |
| 5 | 1 | 66.3 | 83.8 | 16 / 35 | 4190 |
| 6 | 1 | 67.3 | 87.0 | 15 / 35 | 4244 |
| 7 | 1 | 65.9 | 80.6 | 17 / 35 | 4254 |
| 8 | 1 | 65.9 | 81.6 | 17 / 35 | 4030 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rz.Aleph 0.34 | 62 | 74% |
| cx.mini.Nimrod 0.55 | 28 | 50% |
| djc.DynaBot 0.1.1 | 27 | 89% |
| uji.YellohFellah 1.0 | 21 | 90% |
| rdt199.Warlord 0.73 | 16 | 56% |
| br2.MobyDickBot 1.6 | 9 | 78% |
| KiraNL.Chupacabra 0.4 | 2 | 100% |

Hadur died in 161 of 280 rounds, at a mean tick of 858. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rz.Aleph 0.34 | 50 | 31% | 106 |
| cx.mini.Nimrod 0.55 | 42 | 26% | 57 |
| rdt199.Warlord 0.73 | 23 | 14% | 33 |
| djc.DynaBot 0.1.1 | 14 | 9% | 27 |
| uji.YellohFellah 1.0 | 11 | 7% | 24 |
| KiraNL.Chupacabra 0.4 | 8 | 5% | 8 |
| jeremyreeder.Vincent 2011.12.09 | 5 | 3% | 4 |
| br2.MobyDickBot 1.6 | 4 | 2% | 12 |
| stelo.MirrorNano 1.3 | 4 | 2% | 8 |

Posture (Hadur's M records, 266 rounds): 204272 melee ticks, 56197 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 517 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 517 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 2.

Targeting waves (266 rounds): 65811 sent, 59099 reached their opponent, 7771 virtual hits (13.1% of those reached).

## Melee bench: F12

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 326 over 8 battles (40.8 per battle, most in one battle 49). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.3 | 84.6 | 158 / 280 | 2.38 | 18.0% | 33718 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 18.0% | 158 |
| nat.PallasHawk 1.0 | 2.8 | 13.4% | 45 |
| bts.wiki.RipCurl 0.9b | 2.8 | 13.4% | 30 |
| darkcanuck.Leon 1.01 | 3.5 | 12.8% | 30 |
| brainfade.melee.Genghis 0.36 | 5.1 | 10.1% | 13 |
| jrm.Test0 1.0 | 6.0 | 8.2% | 0 |
| cs.sheldor.Talon 1.1 | 7.4 | 7.0% | 2 |
| jp.Perpy 16.0 | 7.8 | 6.3% | 1 |
| stuff.Vlad 0.1 | 9.3 | 5.6% | 1 |
| jaybot.bots.Oddball 4.0 | 9.5 | 5.2% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 67.4 | 82.9 | 20 / 35 | 4278 |
| 2 | 1 | 67.5 | 85.7 | 18 / 35 | 4225 |
| 3 | 1 | 67.1 | 82.9 | 20 / 35 | 4327 |
| 4 | 1 | 69.5 | 92.1 | 24 / 35 | 4304 |
| 5 | 1 | 66.8 | 84.4 | 18 / 35 | 4006 |
| 6 | 1 | 66.1 | 80.6 | 19 / 35 | 3940 |
| 7 | 1 | 66.1 | 82.2 | 16 / 35 | 4345 |
| 8 | 1 | 68.3 | 86.3 | 23 / 35 | 4293 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| nat.PallasHawk 1.0 | 64 | 70% |
| bts.wiki.RipCurl 0.9b | 59 | 85% |
| darkcanuck.Leon 1.01 | 52 | 85% |
| brainfade.melee.Genghis 0.36 | 12 | 75% |
| cs.sheldor.Talon 1.1 | 5 | 80% |
| jaybot.bots.Oddball 4.0 | 3 | 100% |
| stuff.Vlad 0.1 | 1 | 100% |
| jrm.Test0 1.0 | 1 | 100% |
| jp.Perpy 16.0 | 1 | 100% |

Hadur died in 122 of 280 rounds, at a mean tick of 655. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| bts.wiki.RipCurl 0.9b | 30 | 25% | 63 |
| nat.PallasHawk 1.0 | 27 | 22% | 70 |
| darkcanuck.Leon 1.01 | 18 | 15% | 72 |
| brainfade.melee.Genghis 0.36 | 17 | 14% | 24 |
| jrm.Test0 1.0 | 14 | 11% | 17 |
| cs.sheldor.Talon 1.1 | 5 | 4% | 10 |
| stuff.Vlad 0.1 | 5 | 4% | 9 |
| jaybot.bots.Oddball 4.0 | 4 | 3% | 9 |
| jp.Perpy 16.0 | 2 | 2% | 5 |

Posture (Hadur's M records, 264 rounds): 166264 melee ticks, 48256 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 48 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 48 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 55948 sent, 49245 reached their opponent, 7778 virtual hits (15.8% of those reached).

## Melee bench: F13

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 336 over 8 battles (42.0 per battle, most in one battle 54). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.8 | 83.8 | 119 / 280 | 2.46 | 17.0% | 36106 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.5 | 17.0% | 119 |
| ags.Glacier 0.2.11 | 1.8 | 16.8% | 72 |
| mn.Combat 3.25.0 | 2.8 | 15.4% | 70 |
| shinh.Entangled 0.3 | 4.4 | 11.7% | 12 |
| gh.micro.Gruweltje 0.7 | 4.6 | 11.3% | 5 |
| apc.Colossus2 0.17 | 6.3 | 8.1% | 1 |
| stelo.Wang 1.0 | 6.8 | 6.9% | 1 |
| ayk.WallHugger 1.0 | 8.4 | 4.8% | 0 |
| maribo.FollowFire 1 | 8.6 | 4.8% | 0 |
| sample.Tracker 1.0 | 10.0 | 3.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 3 | 64.9 | 77.5 | 11 / 35 | 4147 |
| 2 | 2 | 65.6 | 80.3 | 12 / 35 | 4377 |
| 3 | 1 | 66.8 | 84.1 | 16 / 35 | 4346 |
| 4 | 1 | 68.4 | 87.6 | 19 / 35 | 4767 |
| 5 | 2 | 65.9 | 81.6 | 14 / 35 | 4224 |
| 6 | 1 | 66.9 | 81.9 | 16 / 35 | 4828 |
| 7 | 1 | 67.8 | 88.6 | 17 / 35 | 4454 |
| 8 | 1 | 68.4 | 88.6 | 14 / 35 | 4963 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| ags.Glacier 0.2.11 | 80 | 60% |
| mn.Combat 3.25.0 | 50 | 76% |
| shinh.Entangled 0.3 | 23 | 91% |
| gh.micro.Gruweltje 0.7 | 10 | 80% |
| stelo.Wang 1.0 | 2 | 100% |
| apc.Colossus2 0.17 | 2 | 100% |

Hadur died in 161 of 280 rounds, at a mean tick of 800. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| ags.Glacier 0.2.11 | 70 | 43% | 108 |
| mn.Combat 3.25.0 | 33 | 20% | 77 |
| shinh.Entangled 0.3 | 26 | 16% | 41 |
| gh.micro.Gruweltje 0.7 | 15 | 9% | 29 |
| stelo.Wang 1.0 | 9 | 6% | 11 |
| apc.Colossus2 0.17 | 3 | 2% | 7 |
| maribo.FollowFire 1 | 3 | 2% | 3 |
| ayk.WallHugger 1.0 | 2 | 1% | 3 |
| sample.Tracker 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 266 rounds): 191527 melee ticks, 74203 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 62 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 62 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 54893 sent, 47961 reached their opponent, 7317 virtual hits (15.3% of those reached).

## Melee bench: F14

hadur117.Hadur 3.27bb against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 305 over 8 battles (38.1 per battle, most in one battle 47). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.7 | 97.7 | 256 / 280 | 1.18 | 24.9% | 51797 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 24.9% | 256 |
| simonton.micro.Sprout 1.1.3 | 2.0 | 16.8% | 17 |
| sanyi.mikrobi.Roberto 1.0 | 3.5 | 11.2% | 1 |
| Lo_Ian.Gandalf_V4 4.0 | 3.9 | 10.9% | 1 |
| co.edu.usb.rc.LidisTron 1.0 | 5.3 | 9.9% | 0 |
| dmh.robocode.robot.RedDwarf 0.4 | 6.1 | 8.8% | 0 |
| sheldor.micro.PointInLineRRAL 1.0 | 6.3 | 9.0% | 5 |
| pa.Improved 1.0 | 8.0 | 6.8% | 0 |
| sample.TrackFire 1.0 | 9.0 | 1.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.5 | 97.1 | 33 / 35 | 6465 |
| 2 | 1 | 73.6 | 98.2 | 32 / 35 | 6262 |
| 3 | 1 | 72.8 | 98.2 | 33 / 35 | 5949 |
| 4 | 1 | 73.7 | 96.8 | 30 / 35 | 6666 |
| 5 | 1 | 74.3 | 98.6 | 31 / 35 | 6792 |
| 6 | 1 | 73.3 | 97.5 | 31 / 35 | 6514 |
| 7 | 1 | 73.4 | 96.4 | 32 / 35 | 6377 |
| 8 | 1 | 74.4 | 98.9 | 34 / 35 | 6772 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| simonton.micro.Sprout 1.1.3 | 157 | 96% |
| sanyi.mikrobi.Roberto 1.0 | 40 | 100% |
| sheldor.micro.PointInLineRRAL 1.0 | 29 | 90% |
| co.edu.usb.rc.LidisTron 1.0 | 15 | 100% |
| Lo_Ian.Gandalf_V4 4.0 | 11 | 100% |
| pa.Improved 1.0 | 8 | 100% |
| dmh.robocode.robot.RedDwarf 0.4 | 6 | 100% |

Hadur died in 24 of 280 rounds, at a mean tick of 775. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| simonton.micro.Sprout 1.1.3 | 14 | 58% | 143 |
| sheldor.micro.PointInLineRRAL 1.0 | 4 | 17% | 37 |
| sanyi.mikrobi.Roberto 1.0 | 2 | 8% | 47 |
| co.edu.usb.rc.LidisTron 1.0 | 2 | 8% | 17 |
| Lo_Ian.Gandalf_V4 4.0 | 1 | 4% | 15 |
| dmh.robocode.robot.RedDwarf 0.4 | 1 | 4% | 10 |
| pa.Improved 1.0 | 0 | 0% | 3 |
| sample.TrackFire 1.0 | 0 | 0% | 2 |

Posture (Hadur's M records, 264 rounds): 166511 melee ticks, 69781 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 25 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 25 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 47854 sent, 42309 reached their opponent, 10177 virtual hits (24.1% of those reached).

## Melee bench: F15

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 389 over 8 battles (48.6 per battle, most in one battle 59). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.2 | 89.0 | 180 / 280 | 1.99 | 19.9% | 44986 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 19.9% | 180 |
| kawigi.micro.Shiz 1.1 | 2.4 | 14.1% | 20 |
| mld.DustBunny 3.8 | 3.3 | 12.7% | 10 |
| emp.Yngwie 1.11 | 3.4 | 12.6% | 46 |
| cb.nano.Insomnia 1.0 | 5.0 | 10.4% | 9 |
| kawigi.robot.Girl 1.2 | 6.1 | 8.6% | 15 |
| Grystrion.TrackerWO 1.0 | 7.4 | 6.8% | 0 |
| lambdaxy.TBot 0.1 | 7.5 | 6.5% | 0 |
| divineomega.TrialBot 0.003 | 9.5 | 4.3% | 0 |
| com.cgarias.rc.AdvancedTrackerII 1.0 | 9.5 | 4.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.6 | 85.1 | 20 / 35 | 5106 |
| 2 | 1 | 70.5 | 89.2 | 22 / 35 | 5740 |
| 3 | 1 | 68.9 | 87.0 | 20 / 35 | 5238 |
| 4 | 1 | 71.3 | 92.1 | 24 / 35 | 5983 |
| 5 | 1 | 71.4 | 93.0 | 24 / 35 | 6006 |
| 6 | 1 | 70.7 | 89.5 | 24 / 35 | 5817 |
| 7 | 1 | 70.5 | 87.3 | 24 / 35 | 5636 |
| 8 | 1 | 69.9 | 88.6 | 22 / 35 | 5460 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| emp.Yngwie 1.11 | 66 | 85% |
| kawigi.micro.Shiz 1.1 | 58 | 91% |
| mld.DustBunny 3.8 | 35 | 91% |
| kawigi.robot.Girl 1.2 | 20 | 80% |
| cb.nano.Insomnia 1.0 | 19 | 84% |
| divineomega.TrialBot 0.003 | 5 | 100% |
| lambdaxy.TBot 0.1 | 1 | 100% |
| Grystrion.TrackerWO 1.0 | 1 | 100% |

Hadur died in 100 of 280 rounds, at a mean tick of 878. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| emp.Yngwie 1.11 | 34 | 34% | 96 |
| kawigi.micro.Shiz 1.1 | 19 | 19% | 62 |
| mld.DustBunny 3.8 | 16 | 16% | 48 |
| cb.nano.Insomnia 1.0 | 16 | 16% | 21 |
| kawigi.robot.Girl 1.2 | 11 | 11% | 21 |
| Grystrion.TrackerWO 1.0 | 2 | 2% | 6 |
| lambdaxy.TBot 0.1 | 1 | 1% | 7 |
| com.cgarias.rc.AdvancedTrackerII 1.0 | 1 | 1% | 2 |
| divineomega.TrialBot 0.003 | 0 | 0% | 16 |

Posture (Hadur's M records, 265 rounds): 208211 melee ticks, 61493 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 51 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 51 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 67161 sent, 60657 reached their opponent, 9612 virtual hits (15.8% of those reached).

## Melee bench: F16

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 376 over 8 battles (47.0 per battle, most in one battle 58). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.0 | 92.7 | 209 / 280 | 1.66 | 21.4% | 49848 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 21.4% | 209 |
| gh.Griezel 0.5.2 | 2.1 | 16.0% | 43 |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 2.9 | 13.4% | 4 |
| techdude.forest.FlamingForest 1.1 | 4.5 | 9.8% | 15 |
| bvh.fnr.Fenrir 0.36l | 4.6 | 9.5% | 3 |
| tvv.nano.Polaris 1.2 | 5.9 | 8.5% | 2 |
| stelo.IntrinsicVolatility 1.4 | 7.0 | 7.3% | 2 |
| asd.Cthulhu 1.3 | 8.8 | 4.8% | 0 |
| repositorio.NanoStep 1.0 | 8.8 | 4.8% | 0 |
| divineomega.DivineBot 1.9.4.5 | 9.5 | 4.5% | 2 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.2 | 94.6 | 26 / 35 | 6129 |
| 2 | 1 | 72.5 | 95.9 | 28 / 35 | 5945 |
| 3 | 1 | 72.5 | 93.0 | 29 / 35 | 6259 |
| 4 | 1 | 73.7 | 98.1 | 31 / 35 | 6426 |
| 5 | 1 | 70.6 | 87.0 | 21 / 35 | 6149 |
| 6 | 1 | 71.7 | 93.3 | 23 / 35 | 6136 |
| 7 | 1 | 70.9 | 88.3 | 23 / 35 | 6306 |
| 8 | 1 | 72.2 | 91.4 | 28 / 35 | 6498 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| gh.Griezel 0.5.2 | 125 | 88% |
| techdude.forest.FlamingForest 1.1 | 49 | 88% |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 31 | 97% |
| bvh.fnr.Fenrir 0.36l | 13 | 85% |
| tvv.nano.Polaris 1.2 | 9 | 89% |
| stelo.IntrinsicVolatility 1.4 | 5 | 100% |
| divineomega.DivineBot 1.9.4.5 | 2 | 100% |

Hadur died in 71 of 280 rounds, at a mean tick of 924. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| gh.Griezel 0.5.2 | 27 | 38% | 135 |
| bvh.fnr.Fenrir 0.36l | 15 | 21% | 19 |
| techdude.forest.FlamingForest 1.1 | 11 | 15% | 48 |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 8 | 11% | 40 |
| divineomega.DivineBot 1.9.4.5 | 4 | 6% | 12 |
| asd.Cthulhu 1.3 | 3 | 4% | 7 |
| stelo.IntrinsicVolatility 1.4 | 2 | 3% | 8 |
| tvv.nano.Polaris 1.2 | 1 | 1% | 8 |
| repositorio.NanoStep 1.0 | 0 | 0% | 2 |

Posture (Hadur's M records, 266 rounds): 224806 melee ticks, 112754 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 41 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 41 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 71190 sent, 64805 reached their opponent, 10429 virtual hits (16.1% of those reached).

## Melee bench: F17

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 311 over 8 battles (38.9 per battle, most in one battle 47). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.6 | 88.7 | 172 / 280 | 2.02 | 20.2% | 48836 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 20.2% | 172 |
| et.Predator 1.8 | 2.3 | 14.0% | 27 |
| oog.melee.Mercutio 1.0 | 2.9 | 13.2% | 45 |
| cx.BlestPain 1.41 | 4.0 | 12.1% | 29 |
| ahf.NanoAndrew .4 | 5.1 | 9.8% | 4 |
| maribo.melee.BMV 0.1 | 6.0 | 9.1% | 2 |
| nic.Nicator 2.4 | 6.8 | 8.5% | 1 |
| edu.otg.spr.TheTeacher 1.2 | 8.5 | 5.4% | 0 |
| tex.Longbot 0.4 | 8.5 | 5.5% | 0 |
| goblin.Bender 2.4 | 10.0 | 2.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.8 | 85.4 | 18 / 35 | 6061 |
| 2 | 1 | 71.5 | 90.5 | 23 / 35 | 6193 |
| 3 | 1 | 72.2 | 92.7 | 26 / 35 | 6428 |
| 4 | 1 | 68.9 | 84.8 | 18 / 35 | 5673 |
| 5 | 1 | 72.4 | 93.0 | 28 / 35 | 6608 |
| 6 | 1 | 70.4 | 87.9 | 21 / 35 | 6095 |
| 7 | 1 | 70.1 | 87.0 | 18 / 35 | 5962 |
| 8 | 1 | 69.8 | 87.9 | 20 / 35 | 5816 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| oog.melee.Mercutio 1.0 | 76 | 75% |
| et.Predator 1.8 | 69 | 87% |
| cx.BlestPain 1.41 | 42 | 76% |
| ahf.NanoAndrew .4 | 11 | 91% |
| maribo.melee.BMV 0.1 | 9 | 100% |
| nic.Nicator 2.4 | 2 | 100% |
| edu.otg.spr.TheTeacher 1.2 | 2 | 100% |

Hadur died in 108 of 280 rounds, at a mean tick of 966. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| oog.melee.Mercutio 1.0 | 33 | 31% | 84 |
| cx.BlestPain 1.41 | 27 | 25% | 66 |
| et.Predator 1.8 | 23 | 21% | 69 |
| ahf.NanoAndrew .4 | 14 | 13% | 27 |
| maribo.melee.BMV 0.1 | 7 | 6% | 16 |
| nic.Nicator 2.4 | 2 | 2% | 12 |
| edu.otg.spr.TheTeacher 1.2 | 1 | 1% | 3 |
| tex.Longbot 0.4 | 1 | 1% | 3 |

Posture (Hadur's M records, 265 rounds): 213223 melee ticks, 112006 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 46 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 46 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 67393 sent, 60880 reached their opponent, 11879 virtual hits (19.5% of those reached).

## Melee bench: F18

hadur117.Hadur 3.27bb against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 398 over 8 battles (49.8 per battle, most in one battle 59). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.1 | 93.2 | 224 / 280 | 1.55 | 23.1% | 40835 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 23.1% | 224 |
| agd.Mooserwirt2 2.7 | 2.1 | 13.7% | 23 |
| uji.DBH 1.1 | 3.0 | 13.0% | 13 |
| spinnercat.Robovirus 2.718 | 4.5 | 10.7% | 8 |
| sigterm.Sigterm 1.0 | 5.1 | 9.9% | 4 |
| ratosh.Nobo 0.21 | 5.5 | 9.7% | 2 |
| kawigi.mini.Fhqwhgads 1.1 | 6.9 | 8.1% | 3 |
| WarfaJibril.Jibril_Warfa_Andromeda 1.11 | 8.3 | 6.1% | 0 |
| stelo.WangRobot 1.0 | 8.6 | 5.7% | 3 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.5 | 90.7 | 26 / 35 | 5099 |
| 2 | 1 | 71.7 | 94.6 | 30 / 35 | 5185 |
| 3 | 1 | 70.4 | 91.4 | 28 / 35 | 5013 |
| 4 | 1 | 70.8 | 90.7 | 26 / 35 | 5263 |
| 5 | 1 | 71.2 | 94.6 | 28 / 35 | 5035 |
| 6 | 1 | 71.5 | 92.5 | 29 / 35 | 5173 |
| 7 | 1 | 71.5 | 95.4 | 27 / 35 | 5151 |
| 8 | 1 | 71.4 | 95.4 | 30 / 35 | 4916 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| agd.Mooserwirt2 2.7 | 79 | 89% |
| uji.DBH 1.1 | 79 | 90% |
| sigterm.Sigterm 1.0 | 39 | 95% |
| spinnercat.Robovirus 2.718 | 19 | 89% |
| ratosh.Nobo 0.21 | 11 | 100% |
| kawigi.mini.Fhqwhgads 1.1 | 10 | 90% |
| stelo.WangRobot 1.0 | 5 | 100% |
| WarfaJibril.Jibril_Warfa_Andromeda 1.11 | 4 | 100% |

Hadur died in 56 of 280 rounds, at a mean tick of 751. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| agd.Mooserwirt2 2.7 | 17 | 30% | 70 |
| uji.DBH 1.1 | 13 | 23% | 69 |
| ratosh.Nobo 0.21 | 6 | 11% | 31 |
| spinnercat.Robovirus 2.718 | 6 | 11% | 28 |
| sigterm.Sigterm 1.0 | 5 | 9% | 33 |
| kawigi.mini.Fhqwhgads 1.1 | 4 | 7% | 23 |
| WarfaJibril.Jibril_Warfa_Andromeda 1.11 | 4 | 7% | 12 |
| stelo.WangRobot 1.0 | 1 | 2% | 13 |

Posture (Hadur's M records, 265 rounds): 166383 melee ticks, 76956 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 105 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 105 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 50670 sent, 44858 reached their opponent, 9720 virtual hits (21.7% of those reached).

## Melee bench: F19

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 320 over 8 battles (40.0 per battle, most in one battle 46). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.9 | 97.6 | 253 / 280 | 1.21 | 22.9% | 53621 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 22.9% | 253 |
| davidalves.net.DuelistMiniMelee 1.2 | 2.0 | 15.0% | 13 |
| krillr.mini.JointStrike 2.0.0 | 3.6 | 11.7% | 5 |
| mld.Infinity 2.2 | 4.0 | 11.7% | 5 |
| erdnis.Rover 0.3 | 4.4 | 10.6% | 2 |
| patson.PatsonTestBot 1.0 | 6.6 | 7.6% | 0 |
| mbh.Mbh 0.1 | 6.8 | 7.2% | 0 |
| pac.ABC 2.1 | 7.9 | 6.4% | 2 |
| pbg.R2D2 1.0 | 8.8 | 5.8% | 0 |
| pedersen.Moron 2.0 | 10.0 | 1.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.8 | 95.9 | 30 / 35 | 6205 |
| 2 | 1 | 75.2 | 99.7 | 34 / 35 | 7396 |
| 3 | 1 | 74.0 | 99.0 | 32 / 35 | 6432 |
| 4 | 1 | 73.8 | 96.5 | 29 / 35 | 6827 |
| 5 | 1 | 74.2 | 98.7 | 32 / 35 | 6765 |
| 6 | 1 | 73.7 | 95.6 | 31 / 35 | 6909 |
| 7 | 1 | 73.8 | 97.5 | 33 / 35 | 6383 |
| 8 | 1 | 74.1 | 98.1 | 32 / 35 | 6704 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| davidalves.net.DuelistMiniMelee 1.2 | 163 | 98% |
| krillr.mini.JointStrike 2.0.0 | 35 | 91% |
| mld.Infinity 2.2 | 31 | 94% |
| erdnis.Rover 0.3 | 17 | 94% |
| pac.ABC 2.1 | 7 | 100% |
| patson.PatsonTestBot 1.0 | 4 | 100% |
| pbg.R2D2 1.0 | 3 | 100% |
| mbh.Mbh 0.1 | 3 | 100% |

Hadur died in 27 of 280 rounds, at a mean tick of 831. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| krillr.mini.JointStrike 2.0.0 | 10 | 37% | 54 |
| davidalves.net.DuelistMiniMelee 1.2 | 7 | 26% | 80 |
| erdnis.Rover 0.3 | 5 | 19% | 42 |
| mld.Infinity 2.2 | 3 | 11% | 48 |
| patson.PatsonTestBot 1.0 | 1 | 4% | 17 |
| pbg.R2D2 1.0 | 1 | 4% | 13 |
| mbh.Mbh 0.1 | 0 | 0% | 12 |
| pac.ABC 2.1 | 0 | 0% | 6 |

Posture (Hadur's M records, 264 rounds): 167056 melee ticks, 56549 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 64 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 64 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 54697 sent, 48433 reached their opponent, 10738 virtual hits (22.2% of those reached).

## Melee bench: F20

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 320 over 8 battles (40.0 per battle, most in one battle 51). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.5 | 94.5 | 201 / 280 | 1.50 | 21.8% | 52332 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 21.8% | 201 |
| trm.Wrekt 1.1.6.f | 2.0 | 15.6% | 46 |
| fwb.Nine 1.0.1 | 3.3 | 11.9% | 15 |
| catcat20.Rabbit 0.001 | 4.3 | 10.1% | 17 |
| nz.jdc.nano.GridFu 1.0 | 4.5 | 10.2% | 1 |
| m3thos.mini.Eva01 0.5.5 | 6.0 | 8.7% | 1 |
| bayen.nut.Squirrel 1.615 | 7.5 | 6.4% | 0 |
| ntc.ControlledChaos 1.1.4 | 8.1 | 5.6% | 0 |
| djdjdj.NanoSkunk10 1.0 | 8.5 | 5.6% | 0 |
| sample.MyFirstJuniorRobot 1.0 | 9.9 | 4.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.8 | 96.8 | 28 / 35 | 6338 |
| 2 | 1 | 73.3 | 95.9 | 28 / 35 | 7062 |
| 3 | 1 | 71.4 | 92.1 | 22 / 35 | 6210 |
| 4 | 1 | 72.9 | 94.9 | 26 / 35 | 6633 |
| 5 | 1 | 72.9 | 97.1 | 27 / 35 | 6512 |
| 6 | 1 | 73.3 | 96.2 | 26 / 35 | 6744 |
| 7 | 1 | 71.2 | 90.8 | 20 / 35 | 6404 |
| 8 | 1 | 71.9 | 92.1 | 24 / 35 | 6429 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| trm.Wrekt 1.1.6.f | 123 | 76% |
| fwb.Nine 1.0.1 | 60 | 95% |
| catcat20.Rabbit 0.001 | 36 | 72% |
| nz.jdc.nano.GridFu 1.0 | 12 | 100% |
| m3thos.mini.Eva01 0.5.5 | 7 | 100% |
| djdjdj.NanoSkunk10 1.0 | 2 | 100% |
| bayen.nut.Squirrel 1.615 | 2 | 100% |
| sample.MyFirstJuniorRobot 1.0 | 1 | 100% |

Hadur died in 80 of 280 rounds, at a mean tick of 1148. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| trm.Wrekt 1.1.6.f | 49 | 61% | 136 |
| catcat20.Rabbit 0.001 | 15 | 19% | 53 |
| fwb.Nine 1.0.1 | 13 | 16% | 38 |
| nz.jdc.nano.GridFu 1.0 | 1 | 1% | 23 |
| bayen.nut.Squirrel 1.615 | 1 | 1% | 7 |
| m3thos.mini.Eva01 0.5.5 | 0 | 0% | 17 |
| djdjdj.NanoSkunk10 1.0 | 0 | 0% | 4 |
| sample.MyFirstJuniorRobot 1.0 | 0 | 0% | 2 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 265 rounds): 222250 melee ticks, 81883 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 64 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 64 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 1.

Targeting waves (265 rounds): 66302 sent, 59884 reached their opponent, 12353 virtual hits (20.6% of those reached).

## Melee bench: F21

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 250 over 8 battles (31.3 per battle, most in one battle 39). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.7 | 95.0 | 222 / 280 | 1.45 | 21.9% | 51038 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 21.9% | 222 |
| eem.EvBot v4.6.16 | 2.0 | 15.6% | 43 |
| dummy.mini.Scimitar 1.01 | 3.0 | 13.7% | 5 |
| cf.RiO.RiOx 4.2.1 | 4.0 | 11.4% | 3 |
| eld.Hmm 1.0 | 5.3 | 8.5% | 8 |
| oa.weak.BotherBot 0.1 | 5.8 | 7.5% | 2 |
| fire219.CatBot 1.0 | 7.5 | 6.1% | 0 |
| el.JumpShoot 0.2 | 8.3 | 5.5% | 0 |
| PSW.Relentless 0.1 | 8.5 | 5.4% | 0 |
| arthord.MannyPacquiao Beta | 9.8 | 4.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.3 | 93.0 | 25 / 35 | 6584 |
| 2 | 1 | 72.5 | 94.6 | 28 / 35 | 6418 |
| 3 | 1 | 72.4 | 93.7 | 28 / 35 | 6267 |
| 4 | 1 | 72.5 | 96.2 | 27 / 35 | 5802 |
| 5 | 1 | 73.0 | 97.5 | 29 / 35 | 6043 |
| 6 | 1 | 72.5 | 92.7 | 26 / 35 | 6557 |
| 7 | 1 | 73.2 | 96.8 | 30 / 35 | 6472 |
| 8 | 1 | 73.3 | 95.2 | 29 / 35 | 6895 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.EvBot v4.6.16 | 158 | 89% |
| dummy.mini.Scimitar 1.01 | 47 | 91% |
| cf.RiO.RiOx 4.2.1 | 26 | 96% |
| eld.Hmm 1.0 | 12 | 92% |
| oa.weak.BotherBot 0.1 | 2 | 50% |
| arthord.MannyPacquiao Beta | 2 | 100% |

Hadur died in 60 of 280 rounds, at a mean tick of 1164. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.EvBot v4.6.16 | 25 | 42% | 123 |
| dummy.mini.Scimitar 1.01 | 16 | 27% | 66 |
| cf.RiO.RiOx 4.2.1 | 7 | 12% | 40 |
| eld.Hmm 1.0 | 6 | 10% | 34 |
| PSW.Relentless 0.1 | 3 | 5% | 3 |
| oa.weak.BotherBot 0.1 | 1 | 2% | 9 |
| arthord.MannyPacquiao Beta | 0 | 0% | 2 |
| el.JumpShoot 0.2 | 0 | 0% | 1 |
| fire219.CatBot 1.0 | 0 | 0% | 1 |
2 death(s) with no robot to name.

Posture (Hadur's M records, 266 rounds): 228871 melee ticks, 113748 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 71 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 71 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 65761 sent, 59548 reached their opponent, 9866 virtual hits (16.6% of those reached).

## Melee bench: F22

hadur117.Hadur 3.27bb against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 345 over 8 battles (43.1 per battle, most in one battle 53). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.7 | 88.4 | 147 / 280 | 1.93 | 20.4% | 35460 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 20.4% | 147 |
| pe.SandboxDT 2.71m | 2.1 | 17.1% | 63 |
| kvk.HebusLeTroll 0.35 | 2.9 | 15.8% | 40 |
| jlm.javaDisturbance 0.59 | 4.0 | 13.6% | 21 |
| bigpete.Stewie 1.0 | 5.0 | 10.5% | 4 |
| yk.JahRoslav 1.1 | 6.3 | 6.9% | 3 |
| gg.Squaraus 0.6 | 7.3 | 5.7% | 0 |
| tad.Dalek98 0.98 | 7.5 | 5.6% | 0 |
| pbg.NinjaX 1.2 | 9.0 | 4.4% | 2 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 67.6 | 89.6 | 15 / 35 | 4098 |
| 2 | 1 | 70.2 | 90.7 | 22 / 35 | 4720 |
| 3 | 1 | 69.7 | 91.1 | 21 / 35 | 4658 |
| 4 | 1 | 67.0 | 82.9 | 15 / 35 | 4246 |
| 5 | 1 | 68.9 | 87.5 | 17 / 35 | 4585 |
| 6 | 1 | 68.8 | 88.2 | 20 / 35 | 4271 |
| 7 | 1 | 67.0 | 84.6 | 14 / 35 | 4100 |
| 8 | 1 | 70.8 | 92.9 | 23 / 35 | 4782 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| pe.SandboxDT 2.71m | 73 | 75% |
| kvk.HebusLeTroll 0.35 | 59 | 59% |
| jlm.javaDisturbance 0.59 | 49 | 78% |
| bigpete.Stewie 1.0 | 9 | 89% |
| yk.JahRoslav 1.1 | 7 | 71% |
| pbg.NinjaX 1.2 | 3 | 100% |
| gg.Squaraus 0.6 | 2 | 100% |
| tad.Dalek98 0.98 | 1 | 100% |

Hadur died in 133 of 280 rounds, at a mean tick of 911. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kvk.HebusLeTroll 0.35 | 54 | 41% | 81 |
| pe.SandboxDT 2.71m | 43 | 32% | 105 |
| jlm.javaDisturbance 0.59 | 25 | 19% | 62 |
| bigpete.Stewie 1.0 | 7 | 5% | 16 |
| yk.JahRoslav 1.1 | 2 | 2% | 9 |
| gg.Squaraus 0.6 | 1 | 1% | 3 |
| tad.Dalek98 0.98 | 1 | 1% | 3 |
| pbg.NinjaX 1.2 | 0 | 0% | 1 |

Posture (Hadur's M records, 266 rounds): 206085 melee ticks, 72192 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 24 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 24 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 59741 sent, 54010 reached their opponent, 6869 virtual hits (12.7% of those reached).

## Melee bench: F23

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 273 over 8 battles (34.1 per battle, most in one battle 41). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.2 | 97.1 | 245 / 280 | 1.26 | 22.8% | 54469 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 22.8% | 245 |
| pe.SandboxLump 1.52 | 2.0 | 16.3% | 26 |
| cre.Karolos 0.32 | 3.0 | 13.8% | 5 |
| stelo.AreaTargetingBot 1.1 | 4.4 | 9.9% | 1 |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 5.4 | 9.0% | 0 |
| stelo.RamTrackSurfer 1.2 | 5.4 | 9.0% | 3 |
| cw.megas.Blade 0.8 | 7.0 | 8.1% | 0 |
| sample.Walls 1.0 | 7.9 | 7.0% | 0 |
| cli.WasteOfAmmo 1.0 | 9.4 | 2.2% | 0 |
| rrh.Iwillfindyou 2.0 | 9.6 | 1.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.4 | 98.7 | 33 / 35 | 6884 |
| 2 | 1 | 74.1 | 97.5 | 29 / 35 | 6536 |
| 3 | 1 | 74.9 | 96.2 | 31 / 35 | 7462 |
| 4 | 1 | 74.1 | 96.2 | 31 / 35 | 6653 |
| 5 | 1 | 74.2 | 97.5 | 31 / 35 | 6655 |
| 6 | 1 | 74.5 | 98.4 | 31 / 35 | 6894 |
| 7 | 1 | 73.6 | 96.8 | 30 / 35 | 6734 |
| 8 | 1 | 73.7 | 95.9 | 29 / 35 | 6651 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| pe.SandboxLump 1.52 | 151 | 93% |
| cre.Karolos 0.32 | 73 | 96% |
| stelo.AreaTargetingBot 1.1 | 14 | 100% |
| stelo.RamTrackSurfer 1.2 | 10 | 90% |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 6 | 100% |
| sample.Walls 1.0 | 4 | 100% |
| cw.megas.Blade 0.8 | 2 | 100% |

Hadur died in 35 of 280 rounds, at a mean tick of 815. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pe.SandboxLump 1.52 | 20 | 57% | 142 |
| cre.Karolos 0.32 | 12 | 34% | 71 |
| stelo.RamTrackSurfer 1.2 | 3 | 9% | 20 |
| stelo.AreaTargetingBot 1.1 | 0 | 0% | 15 |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 0 | 0% | 12 |
| sample.Walls 1.0 | 0 | 0% | 8 |
| cw.megas.Blade 0.8 | 0 | 0% | 4 |
| rrh.Iwillfindyou 2.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 265 rounds): 159066 melee ticks, 69022 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 41 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 41 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 48325 sent, 41812 reached their opponent, 11470 virtual hits (27.4% of those reached).

## Melee bench: F24

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 310 over 8 battles (38.8 per battle, most in one battle 43). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.2 | 84.4 | 137 / 280 | 2.40 | 17.7% | 34879 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 17.7% | 137 |
| rz.GlowBlowMelee 1.4 | 2.4 | 13.9% | 42 |
| florent.XSeries.X2 0.12 | 2.9 | 13.3% | 39 |
| davidalves.Phoenix 0.54 | 4.3 | 12.4% | 35 |
| pedersen.Ugluk 1.1.1 | 4.5 | 11.7% | 22 |
| oog.melee.Corsair 1.0 | 6.0 | 10.0% | 6 |
| stelo.SoJNanoMelee 1.1 | 7.3 | 6.1% | 0 |
| lunchie.Lunchbox 0.93 | 8.0 | 5.6% | 2 |
| as.FrankTheTank 1.3 | 9.1 | 4.8% | 0 |
| evd.X1 0.01 | 9.6 | 4.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 67.3 | 83.2 | 16 / 35 | 4513 |
| 2 | 1 | 65.6 | 80.6 | 13 / 35 | 4270 |
| 3 | 1 | 69.0 | 89.5 | 20 / 35 | 4622 |
| 4 | 1 | 66.5 | 81.0 | 14 / 35 | 4330 |
| 5 | 1 | 68.1 | 87.0 | 20 / 35 | 4522 |
| 6 | 1 | 65.6 | 80.6 | 15 / 35 | 3861 |
| 7 | 1 | 67.9 | 86.3 | 19 / 35 | 4301 |
| 8 | 1 | 67.9 | 87.3 | 20 / 35 | 4460 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rz.GlowBlowMelee 1.4 | 56 | 75% |
| davidalves.Phoenix 0.54 | 40 | 75% |
| pedersen.Ugluk 1.1.1 | 34 | 65% |
| florent.XSeries.X2 0.12 | 32 | 69% |
| oog.melee.Corsair 1.0 | 21 | 81% |
| stelo.SoJNanoMelee 1.1 | 3 | 100% |
| as.FrankTheTank 1.3 | 1 | 100% |

Hadur died in 146 of 280 rounds, at a mean tick of 772. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| florent.XSeries.X2 0.12 | 43 | 29% | 74 |
| rz.GlowBlowMelee 1.4 | 29 | 20% | 70 |
| pedersen.Ugluk 1.1.1 | 27 | 18% | 35 |
| davidalves.Phoenix 0.54 | 26 | 18% | 49 |
| oog.melee.Corsair 1.0 | 15 | 10% | 38 |
| as.FrankTheTank 1.3 | 2 | 1% | 5 |
| stelo.SoJNanoMelee 1.1 | 1 | 1% | 4 |
| evd.X1 0.01 | 1 | 1% | 1 |
| lunchie.Lunchbox 0.93 | 0 | 0% | 2 |
2 death(s) with no robot to name.

Posture (Hadur's M records, 267 rounds): 184426 melee ticks, 67810 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 56 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 56 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 59219 sent, 52513 reached their opponent, 8885 virtual hits (16.9% of those reached).

## Melee bench: F25

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 377 over 8 battles (47.1 per battle, most in one battle 52). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.7 | 87.9 | 185 / 280 | 2.09 | 19.0% | 34634 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 19.0% | 185 |
| voidious.mini.BrokenSword 2.0.3 | 2.5 | 13.4% | 27 |
| voidious.micro.BlitzBat 1.05 | 2.9 | 12.6% | 16 |
| jdw.Hurricane 1.4 | 3.6 | 11.7% | 25 |
| gre.svman4.Morfeas 1.4.1 | 5.5 | 9.6% | 8 |
| ds.Oo 2.2 | 5.6 | 9.1% | 12 |
| awesomeness.Elite 1.0 | 7.1 | 7.6% | 2 |
| adt.Ar2 1.1 | 8.0 | 6.7% | 2 |
| gjr.Cephalosporin 0.1 | 8.8 | 6.2% | 4 |
| amk.ChumbaMini 0.2 | 10.0 | 4.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.6 | 92.4 | 25 / 35 | 4397 |
| 2 | 1 | 66.9 | 84.8 | 20 / 35 | 3864 |
| 3 | 1 | 68.2 | 84.8 | 23 / 35 | 4408 |
| 4 | 1 | 67.7 | 85.1 | 20 / 35 | 4055 |
| 5 | 1 | 68.4 | 87.9 | 22 / 35 | 4236 |
| 6 | 1 | 68.2 | 85.4 | 23 / 35 | 4302 |
| 7 | 1 | 70.2 | 90.8 | 26 / 35 | 4703 |
| 8 | 1 | 70.2 | 92.4 | 26 / 35 | 4669 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| voidious.mini.BrokenSword 2.0.3 | 63 | 86% |
| jdw.Hurricane 1.4 | 47 | 83% |
| voidious.micro.BlitzBat 1.05 | 46 | 96% |
| ds.Oo 2.2 | 19 | 89% |
| gre.svman4.Morfeas 1.4.1 | 15 | 80% |
| awesomeness.Elite 1.0 | 8 | 100% |
| gjr.Cephalosporin 0.1 | 7 | 71% |
| adt.Ar2 1.1 | 6 | 100% |

Hadur died in 96 of 280 rounds, at a mean tick of 624. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| jdw.Hurricane 1.4 | 24 | 25% | 51 |
| voidious.mini.BrokenSword 2.0.3 | 22 | 23% | 75 |
| voidious.micro.BlitzBat 1.05 | 18 | 19% | 47 |
| gre.svman4.Morfeas 1.4.1 | 8 | 8% | 29 |
| ds.Oo 2.2 | 8 | 8% | 28 |
| adt.Ar2 1.1 | 7 | 7% | 14 |
| gjr.Cephalosporin 0.1 | 6 | 6% | 15 |
| awesomeness.Elite 1.0 | 2 | 2% | 18 |
| amk.ChumbaMini 0.2 | 0 | 0% | 2 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 265 rounds): 163560 melee ticks, 37953 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 42 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 42 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 57514 sent, 51093 reached their opponent, 8205 virtual hits (16.1% of those reached).

## Melee bench: F26

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 401 over 8 battles (50.1 per battle, most in one battle 65). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.2 | 95.0 | 220 / 280 | 1.45 | 22.1% | 55070 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 22.1% | 220 |
| ak.Fermat 2.0 | 2.1 | 13.7% | 24 |
| lrem.Spectre 0.4.4 | 3.5 | 12.2% | 6 |
| shu.nitro.LENIN .T34 | 3.5 | 12.3% | 20 |
| js.PinBall 1.6 | 4.9 | 10.9% | 7 |
| jaybot.adv.bots.JayBot 2.0 | 6.1 | 9.2% | 3 |
| gh.mini.GrubbmOne 1.0 | 7.1 | 7.8% | 0 |
| fullsail.LaxativeTeaTwo 1.0 | 7.8 | 6.8% | 1 |
| sample.SpinBot 1.0 | 9.0 | 3.5% | 0 |
| logiblocs.SittingDroid 1.0 | 10.0 | 1.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.5 | 94.0 | 26 / 35 | 6564 |
| 2 | 1 | 72.6 | 93.0 | 25 / 35 | 6555 |
| 3 | 1 | 72.3 | 91.7 | 25 / 35 | 6667 |
| 4 | 1 | 73.6 | 94.9 | 27 / 35 | 7146 |
| 5 | 1 | 74.1 | 98.1 | 30 / 35 | 7163 |
| 6 | 1 | 73.0 | 95.6 | 29 / 35 | 6546 |
| 7 | 1 | 73.9 | 96.5 | 29 / 35 | 7163 |
| 8 | 1 | 73.8 | 95.9 | 29 / 35 | 7266 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| ak.Fermat 2.0 | 79 | 82% |
| lrem.Spectre 0.4.4 | 68 | 96% |
| shu.nitro.LENIN .T34 | 60 | 85% |
| js.PinBall 1.6 | 16 | 100% |
| jaybot.adv.bots.JayBot 2.0 | 14 | 93% |
| fullsail.LaxativeTeaTwo 1.0 | 7 | 100% |
| gh.mini.GrubbmOne 1.0 | 3 | 100% |

Hadur died in 61 of 280 rounds, at a mean tick of 966. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| ak.Fermat 2.0 | 23 | 38% | 90 |
| shu.nitro.LENIN .T34 | 19 | 31% | 78 |
| lrem.Spectre 0.4.4 | 8 | 13% | 51 |
| js.PinBall 1.6 | 6 | 10% | 22 |
| jaybot.adv.bots.JayBot 2.0 | 3 | 5% | 18 |
| fullsail.LaxativeTeaTwo 1.0 | 2 | 3% | 17 |
| gh.mini.GrubbmOne 1.0 | 0 | 0% | 4 |

Posture (Hadur's M records, 264 rounds): 203854 melee ticks, 68459 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 33 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 33 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 63995 sent, 57589 reached their opponent, 13102 virtual hits (22.8% of those reached).

## Melee bench: F27

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 333 over 8 battles (41.6 per battle, most in one battle 52). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.0 | 81.5 | 187 / 280 | 2.67 | 19.0% | 44630 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.3 | 19.0% | 187 |
| mk.Alpha 0.2.1 | 2.4 | 13.7% | 48 |
| EH.Eagle 1.0.6 | 3.3 | 11.2% | 8 |
| sheldor.melee.nano.TestMelee 0.1 | 5.0 | 9.5% | 12 |
| techdude.kombat.FlamingKombat 1.5 | 5.4 | 9.1% | 2 |
| joe.ADinosaur 1.0 | 6.3 | 8.9% | 3 |
| throxbot.ThroxBot 0.1 | 6.3 | 8.9% | 7 |
| wee.Gem 1.8.4 | 6.5 | 9.1% | 14 |
| caimano.Furia_Ceca 0.22 | 8.9 | 6.3% | 0 |
| cs.Grudge 1.0 | 9.9 | 4.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.5 | 92.1 | 26 / 35 | 5395 |
| 2 | 1 | 72.5 | 96.2 | 33 / 35 | 6072 |
| 3 | 2 | 62.5 | 61.0 | 16 / 35 | 5178 |
| 4 | 1 | 72.1 | 90.8 | 27 / 35 | 6468 |
| 5 | 2 | 59.7 | 55.6 | 13 / 35 | 4795 |
| 6 | 1 | 71.7 | 95.2 | 30 / 35 | 5807 |
| 7 | 1 | 71.5 | 95.6 | 27 / 35 | 5464 |
| 8 | 1 | 63.7 | 65.4 | 15 / 35 | 5451 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| mk.Alpha 0.2.1 | 102 | 87% |
| EH.Eagle 1.0.6 | 44 | 100% |
| throxbot.ThroxBot 0.1 | 19 | 89% |
| sheldor.melee.nano.TestMelee 0.1 | 13 | 100% |
| techdude.kombat.FlamingKombat 1.5 | 12 | 92% |
| joe.ADinosaur 1.0 | 7 | 71% |
| wee.Gem 1.8.4 | 6 | 100% |
| caimano.Furia_Ceca 0.22 | 2 | 100% |

Hadur died in 93 of 280 rounds, at a mean tick of 485. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| mk.Alpha 0.2.1 | 28 | 30% | 101 |
| cs.Grudge 1.0 | 25 | 27% | 25 |
| joe.ADinosaur 1.0 | 16 | 17% | 26 |
| throxbot.ThroxBot 0.1 | 8 | 9% | 22 |
| EH.Eagle 1.0.6 | 5 | 5% | 44 |
| sheldor.melee.nano.TestMelee 0.1 | 4 | 4% | 27 |
| wee.Gem 1.8.4 | 3 | 3% | 10 |
| techdude.kombat.FlamingKombat 1.5 | 2 | 2% | 15 |
| caimano.Furia_Ceca 0.22 | 2 | 2% | 8 |

Posture (Hadur's M records, 266 rounds): 152579 melee ticks, 45259 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 86 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 86 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 49906 sent, 43621 reached their opponent, 10550 virtual hits (24.2% of those reached).

## Melee bench: F28

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 357 over 8 battles (44.6 per battle, most in one battle 51). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.2 | 91.2 | 202 / 280 | 1.80 | 19.4% | 35045 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 19.4% | 202 |
| kid.test.NightFox .2 | 2.0 | 14.2% | 25 |
| uji.Antique 1.0 | 3.1 | 12.4% | 24 |
| qohnil.blot.BlotBot 3.61 | 4.3 | 10.4% | 12 |
| pfvicm.Sobieski 7.2.3b | 4.6 | 10.3% | 6 |
| ahr.ice.Ice 1.0.2 | 6.8 | 7.9% | 6 |
| amk.ChumbaWumba 0.3 | 6.9 | 7.6% | 1 |
| matt.advanced.Katana 1.0 | 7.9 | 6.7% | 4 |
| stelo.Lifestealer 1.0 | 9.3 | 5.6% | 0 |
| stelo.PianistNano 1.2 | 9.3 | 5.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 67.9 | 87.6 | 21 / 35 | 4416 |
| 2 | 1 | 67.5 | 87.0 | 23 / 35 | 3842 |
| 3 | 1 | 70.6 | 94.0 | 27 / 35 | 4890 |
| 4 | 1 | 69.7 | 93.3 | 28 / 35 | 4313 |
| 5 | 1 | 69.0 | 90.2 | 25 / 35 | 4426 |
| 6 | 1 | 69.8 | 92.1 | 27 / 35 | 4593 |
| 7 | 1 | 70.4 | 96.2 | 28 / 35 | 4246 |
| 8 | 1 | 68.6 | 88.9 | 23 / 35 | 4319 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kid.test.NightFox .2 | 95 | 88% |
| uji.Antique 1.0 | 76 | 95% |
| qohnil.blot.BlotBot 3.61 | 16 | 88% |
| pfvicm.Sobieski 7.2.3b | 14 | 93% |
| amk.ChumbaWumba 0.3 | 9 | 89% |
| ahr.ice.Ice 1.0.2 | 6 | 67% |
| matt.advanced.Katana 1.0 | 5 | 100% |
| stelo.PianistNano 1.2 | 2 | 100% |

Hadur died in 79 of 280 rounds, at a mean tick of 696. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kid.test.NightFox .2 | 19 | 24% | 70 |
| pfvicm.Sobieski 7.2.3b | 17 | 22% | 31 |
| uji.Antique 1.0 | 15 | 19% | 77 |
| qohnil.blot.BlotBot 3.61 | 12 | 15% | 36 |
| amk.ChumbaWumba 0.3 | 5 | 6% | 24 |
| ahr.ice.Ice 1.0.2 | 4 | 5% | 17 |
| matt.advanced.Katana 1.0 | 3 | 4% | 14 |
| stelo.PianistNano 1.2 | 3 | 4% | 8 |
| stelo.Lifestealer 1.0 | 1 | 1% | 2 |

Posture (Hadur's M records, 266 rounds): 172743 melee ticks, 53889 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 40 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 40 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 1.

Targeting waves (266 rounds): 56688 sent, 50174 reached their opponent, 6899 virtual hits (13.8% of those reached).

## Melee bench: F29

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 300 over 8 battles (37.5 per battle, most in one battle 45). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.2 | 90.9 | 190 / 280 | 1.82 | 20.6% | 41971 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 20.6% | 190 |
| deewiant.Anomaly 0.2 | 2.5 | 14.6% | 44 |
| zyx.mega.YersiniaPestis 3.1 | 2.5 | 14.5% | 28 |
| myl.micro.Troodon 1.10 | 4.4 | 11.6% | 9 |
| jok.PheonixM 0.1.2 | 4.6 | 10.3% | 6 |
| ph.melee.ArcherME 0.3 | 6.0 | 8.3% | 0 |
| fullsail.TimbotNoPrediction 1.0 | 7.0 | 6.5% | 0 |
| ap.Frederick 1.1 | 8.5 | 4.9% | 2 |
| DBall.Anarchy 0.1 | 8.9 | 4.9% | 0 |
| jangs.ns51 1.0 | 9.6 | 4.0% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.0 | 91.4 | 22 / 35 | 5250 |
| 2 | 1 | 70.7 | 88.6 | 23 / 35 | 5281 |
| 3 | 1 | 73.1 | 95.6 | 30 / 35 | 5550 |
| 4 | 1 | 71.1 | 89.5 | 22 / 35 | 5336 |
| 5 | 1 | 70.2 | 88.6 | 23 / 35 | 5104 |
| 6 | 1 | 69.8 | 88.6 | 17 / 35 | 4793 |
| 7 | 1 | 71.8 | 93.3 | 27 / 35 | 5239 |
| 8 | 1 | 71.7 | 91.4 | 26 / 35 | 5418 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| deewiant.Anomaly 0.2 | 99 | 78% |
| zyx.mega.YersiniaPestis 3.1 | 69 | 90% |
| myl.micro.Troodon 1.10 | 28 | 96% |
| jok.PheonixM 0.1.2 | 23 | 96% |
| ap.Frederick 1.1 | 1 | 0% |
| jangs.ns51 1.0 | 1 | 0% |
| DBall.Anarchy 0.1 | 1 | 100% |
| ph.melee.ArcherME 0.3 | 1 | 100% |

Hadur died in 92 of 280 rounds, at a mean tick of 967. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| deewiant.Anomaly 0.2 | 41 | 45% | 112 |
| zyx.mega.YersiniaPestis 3.1 | 22 | 24% | 91 |
| myl.micro.Troodon 1.10 | 12 | 13% | 35 |
| jok.PheonixM 0.1.2 | 12 | 13% | 31 |
| ph.melee.ArcherME 0.3 | 2 | 2% | 5 |
| fullsail.TimbotNoPrediction 1.0 | 1 | 1% | 2 |
| jangs.ns51 1.0 | 1 | 1% | 1 |
| ap.Frederick 1.1 | 1 | 1% | 0 |
| DBall.Anarchy 0.1 | 0 | 0% | 2 |

Posture (Hadur's M records, 266 rounds): 219904 melee ticks, 105558 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 55 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 55 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 1.

Targeting waves (266 rounds): 69582 sent, 63269 reached their opponent, 9331 virtual hits (14.7% of those reached).

## Melee bench: F30

hadur117.Hadur 3.27bb against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 297 over 8 battles (37.1 per battle, most in one battle 43). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.5 | 80.8 | 119 / 280 | 2.54 | 18.9% | 35792 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 18.9% | 119 |
| darkcanuck.B26354 1.06 | 2.5 | 15.1% | 59 |
| stelo.PastFuture 2.3.2 | 3.3 | 14.5% | 32 |
| oog.melee.Capulet 1.2 | 3.3 | 14.7% | 47 |
| intruder.PrairieWolf 2.61 | 5.0 | 10.5% | 13 |
| tripphippy.Alice 1.1 | 6.6 | 8.7% | 5 |
| ntc.Opposite 1.5 | 6.8 | 8.1% | 0 |
| fowl3628800.LightningBolt 2.6.0 | 7.6 | 6.5% | 5 |
| GarmBox.Anger 1.0 | 9.0 | 3.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.3 | 82.9 | 17 / 35 | 4884 |
| 2 | 1 | 66.6 | 83.6 | 12 / 35 | 4400 |
| 3 | 1 | 68.7 | 85.7 | 19 / 35 | 4868 |
| 4 | 1 | 65.0 | 74.6 | 12 / 35 | 4632 |
| 5 | 1 | 64.9 | 77.1 | 13 / 35 | 4016 |
| 6 | 1 | 66.0 | 79.6 | 16 / 35 | 4128 |
| 7 | 1 | 67.3 | 82.9 | 15 / 35 | 4484 |
| 8 | 1 | 65.6 | 80.0 | 15 / 35 | 4380 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| darkcanuck.B26354 1.06 | 57 | 60% |
| oog.melee.Capulet 1.2 | 45 | 67% |
| stelo.PastFuture 2.3.2 | 41 | 85% |
| intruder.PrairieWolf 2.61 | 17 | 76% |
| fowl3628800.LightningBolt 2.6.0 | 8 | 63% |
| tripphippy.Alice 1.1 | 4 | 50% |

Hadur died in 161 of 280 rounds, at a mean tick of 915. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| darkcanuck.B26354 1.06 | 43 | 27% | 79 |
| oog.melee.Capulet 1.2 | 34 | 21% | 65 |
| stelo.PastFuture 2.3.2 | 33 | 20% | 63 |
| intruder.PrairieWolf 2.61 | 17 | 11% | 32 |
| tripphippy.Alice 1.1 | 16 | 10% | 18 |
| fowl3628800.LightningBolt 2.6.0 | 10 | 6% | 13 |
| ntc.Opposite 1.5 | 8 | 5% | 10 |

Posture (Hadur's M records, 266 rounds): 205663 melee ticks, 72142 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 74 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 74 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 59376 sent, 53467 reached their opponent, 8957 virtual hits (16.8% of those reached).

## Melee bench: F31

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 353 over 8 battles (44.1 per battle, most in one battle 53). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 65.5 | 80.1 | 99 / 280 | 2.79 | 16.4% | 31880 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| abc.Shadow 3.84i | 1.0 | 17.5% | 111 |
| hadur117.Hadur 3.27bb | 2.0 | 16.4% | 99 |
| gh.mini.Griezel 0.2 | 3.1 | 13.5% | 55 |
| spinnercat.micro.Tyger 0.1 | 4.4 | 10.9% | 4 |
| d414.nano.Quantum 1.0.0 | 4.5 | 11.6% | 13 |
| gh.nano.Grofvuil 0.2 | 6.3 | 8.2% | 1 |
| timmit.nano.TimDog 0.33 | 6.8 | 7.1% | 0 |
| Gecko.ultimateGeckoBot 1.0 | 8.8 | 5.1% | 0 |
| fm.mammillarias 1.3 | 8.8 | 5.1% | 0 |
| tlp.ThreeLeggedPig 1 | 9.5 | 4.6% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 65.1 | 79.4 | 12 / 35 | 3895 |
| 2 | 2 | 66.7 | 85.4 | 15 / 35 | 3783 |
| 3 | 2 | 65.6 | 79.4 | 14 / 35 | 3855 |
| 4 | 2 | 66.1 | 81.3 | 13 / 35 | 4166 |
| 5 | 2 | 66.1 | 79.7 | 12 / 35 | 4347 |
| 6 | 2 | 65.1 | 78.4 | 12 / 35 | 4023 |
| 7 | 2 | 65.4 | 80.6 | 10 / 35 | 3958 |
| 8 | 2 | 64.1 | 76.8 | 11 / 35 | 3853 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| abc.Shadow 3.84i | 72 | 50% |
| gh.mini.Griezel 0.2 | 60 | 65% |
| spinnercat.micro.Tyger 0.1 | 11 | 91% |
| d414.nano.Quantum 1.0.0 | 10 | 80% |
| gh.nano.Grofvuil 0.2 | 2 | 100% |
| tlp.ThreeLeggedPig 1 | 2 | 50% |
| timmit.nano.TimDog 0.33 | 2 | 100% |
| Gecko.ultimateGeckoBot 1.0 | 1 | 100% |

Hadur died in 183 of 280 rounds, at a mean tick of 836. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| abc.Shadow 3.84i | 66 | 36% | 106 |
| gh.mini.Griezel 0.2 | 56 | 31% | 89 |
| spinnercat.micro.Tyger 0.1 | 21 | 11% | 31 |
| d414.nano.Quantum 1.0.0 | 18 | 10% | 23 |
| timmit.nano.TimDog 0.33 | 9 | 5% | 12 |
| gh.nano.Grofvuil 0.2 | 5 | 3% | 9 |
| fm.mammillarias 1.3 | 4 | 2% | 5 |
| Gecko.ultimateGeckoBot 1.0 | 1 | 1% | 2 |
| tlp.ThreeLeggedPig 1 | 1 | 1% | 2 |
2 death(s) with no robot to name.

Posture (Hadur's M records, 267 rounds): 200740 melee ticks, 55515 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 40 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 40 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 63130 sent, 56402 reached their opponent, 8618 virtual hits (15.3% of those reached).

## Melee bench: F32

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 344 over 8 battles (43.0 per battle, most in one battle 59). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.5 | 91.0 | 203 / 280 | 1.81 | 19.7% | 40110 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 19.7% | 203 |
| kawigi.sbf.FloodHT 0.9.2 | 2.0 | 14.5% | 38 |
| apc.botM 3.0 | 3.1 | 11.6% | 17 |
| vjik.UnViolation 1.1 | 4.5 | 10.1% | 10 |
| lxx.ConceptA 0.8 | 4.6 | 10.0% | 5 |
| bayen.UbaMicro 1.4 | 5.9 | 8.9% | 3 |
| panzer.Panzer 0.2 | 7.5 | 7.4% | 2 |
| yk.JahMicro 1.0 | 7.6 | 7.1% | 2 |
| conscience.Electron 1.3g | 8.9 | 6.1% | 0 |
| donjezza.Jezza 1.0 | 9.9 | 4.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.2 | 89.8 | 25 / 35 | 4709 |
| 2 | 1 | 69.3 | 89.8 | 24 / 35 | 5137 |
| 3 | 1 | 69.2 | 91.1 | 25 / 35 | 4677 |
| 4 | 1 | 68.9 | 90.2 | 24 / 35 | 4854 |
| 5 | 1 | 69.8 | 91.1 | 27 / 35 | 5022 |
| 6 | 1 | 69.1 | 89.8 | 25 / 35 | 5028 |
| 7 | 1 | 70.7 | 95.2 | 28 / 35 | 5345 |
| 8 | 1 | 70.1 | 91.1 | 25 / 35 | 5338 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kawigi.sbf.FloodHT 0.9.2 | 120 | 85% |
| apc.botM 3.0 | 54 | 87% |
| vjik.UnViolation 1.1 | 20 | 90% |
| yk.JahMicro 1.0 | 14 | 100% |
| bayen.UbaMicro 1.4 | 12 | 92% |
| lxx.ConceptA 0.8 | 8 | 88% |
| panzer.Panzer 0.2 | 3 | 67% |
| donjezza.Jezza 1.0 | 1 | 100% |
| conscience.Electron 1.3g | 1 | 100% |

Hadur died in 77 of 280 rounds, at a mean tick of 689. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kawigi.sbf.FloodHT 0.9.2 | 27 | 35% | 121 |
| apc.botM 3.0 | 14 | 18% | 55 |
| lxx.ConceptA 0.8 | 11 | 14% | 19 |
| bayen.UbaMicro 1.4 | 6 | 8% | 13 |
| panzer.Panzer 0.2 | 6 | 8% | 8 |
| vjik.UnViolation 1.1 | 5 | 6% | 37 |
| conscience.Electron 1.3g | 4 | 5% | 6 |
| yk.JahMicro 1.0 | 3 | 4% | 17 |
| donjezza.Jezza 1.0 | 1 | 1% | 2 |

Posture (Hadur's M records, 264 rounds): 159737 melee ticks, 78763 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 73 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 73 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 53650 sent, 47260 reached their opponent, 8253 virtual hits (17.5% of those reached).

## Melee bench: F33

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 359 over 8 battles (44.9 per battle, most in one battle 60). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.2 | 90.1 | 169 / 280 | 1.89 | 19.7% | 40472 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 19.7% | 169 |
| maribo.Quester 0.3 | 2.0 | 16.6% | 54 |
| sheldor.melee.nano.NaturalScience 1.2.1 | 3.3 | 12.4% | 25 |
| gre.svman4.Leonidas 1.3.2 | 3.9 | 11.0% | 10 |
| labg.Cataclysm 2.05 | 5.1 | 9.5% | 14 |
| baal.nano.N 1.42 | 6.1 | 8.8% | 2 |
| kinsen.melee.Angsaichmophobia 1.8c | 6.6 | 8.6% | 6 |
| zyx.micro.Ant 1.1 | 8.1 | 5.4% | 0 |
| sanja.First 0.1 | 8.9 | 4.7% | 0 |
| com.blogspot.malinkody.DestrobotMalin 1.0 | 10.0 | 3.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.4 | 93.7 | 25 / 35 | 5041 |
| 2 | 1 | 69.0 | 88.6 | 16 / 35 | 4906 |
| 3 | 1 | 70.1 | 88.9 | 21 / 35 | 4872 |
| 4 | 1 | 70.0 | 91.4 | 19 / 35 | 4936 |
| 5 | 1 | 70.9 | 92.4 | 22 / 35 | 5233 |
| 6 | 1 | 69.9 | 88.9 | 24 / 35 | 5009 |
| 7 | 1 | 69.6 | 87.9 | 19 / 35 | 4916 |
| 8 | 1 | 70.9 | 88.9 | 23 / 35 | 5559 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| maribo.Quester 0.3 | 111 | 78% |
| sheldor.melee.nano.NaturalScience 1.2.1 | 43 | 74% |
| gre.svman4.Leonidas 1.3.2 | 32 | 88% |
| labg.Cataclysm 2.05 | 14 | 86% |
| kinsen.melee.Angsaichmophobia 1.8c | 7 | 57% |
| baal.nano.N 1.42 | 4 | 75% |
| zyx.micro.Ant 1.1 | 3 | 100% |

Hadur died in 111 of 280 rounds, at a mean tick of 1001. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| maribo.Quester 0.3 | 45 | 41% | 120 |
| gre.svman4.Leonidas 1.3.2 | 23 | 21% | 39 |
| sheldor.melee.nano.NaturalScience 1.2.1 | 19 | 17% | 58 |
| labg.Cataclysm 2.05 | 11 | 10% | 26 |
| kinsen.melee.Angsaichmophobia 1.8c | 7 | 6% | 12 |
| baal.nano.N 1.42 | 3 | 3% | 15 |
| zyx.micro.Ant 1.1 | 3 | 3% | 5 |
| sanja.First 0.1 | 0 | 0% | 5 |

Posture (Hadur's M records, 264 rounds): 224492 melee ticks, 73376 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 65 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 65 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 70174 sent, 63573 reached their opponent, 8614 virtual hits (13.5% of those reached).

## Melee bench: F34

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 284 over 8 battles (35.5 per battle, most in one battle 43). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.1 | 91.0 | 169 / 280 | 1.81 | 19.9% | 45544 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 19.9% | 169 |
| kid.Gladiator .7.2 | 2.3 | 15.8% | 45 |
| stelo.Spread 0.9 | 2.8 | 15.5% | 55 |
| tcf.Reach 3 | 4.5 | 11.1% | 5 |
| jcs.Seth 1.8 | 4.5 | 10.9% | 6 |
| cli.Dancer 1.1 | 6.0 | 9.6% | 2 |
| ratosh.Wesco 1.4 | 7.0 | 7.1% | 0 |
| amk.Punbot.Punbot 0.01 | 8.0 | 4.5% | 1 |
| sample.RamFire 1.0 | 9.5 | 2.7% | 0 |
| sample.VelociRobot 1.0 | 9.5 | 2.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.8 | 90.5 | 20 / 35 | 5523 |
| 2 | 1 | 69.6 | 87.3 | 17 / 35 | 5390 |
| 3 | 1 | 68.8 | 85.7 | 14 / 35 | 5019 |
| 4 | 1 | 72.2 | 93.3 | 24 / 35 | 6120 |
| 5 | 1 | 72.7 | 95.6 | 26 / 35 | 6051 |
| 6 | 1 | 72.0 | 94.3 | 26 / 35 | 5757 |
| 7 | 1 | 71.1 | 89.5 | 22 / 35 | 6000 |
| 8 | 1 | 71.2 | 91.4 | 20 / 35 | 5684 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kid.Gladiator .7.2 | 85 | 78% |
| stelo.Spread 0.9 | 84 | 74% |
| jcs.Seth 1.8 | 25 | 88% |
| tcf.Reach 3 | 17 | 82% |
| cli.Dancer 1.1 | 4 | 100% |
| ratosh.Wesco 1.4 | 1 | 100% |

Hadur died in 116 of 280 rounds, at a mean tick of 1104. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kid.Gladiator .7.2 | 48 | 41% | 99 |
| stelo.Spread 0.9 | 39 | 34% | 102 |
| tcf.Reach 3 | 13 | 11% | 26 |
| jcs.Seth 1.8 | 8 | 7% | 39 |
| cli.Dancer 1.1 | 3 | 3% | 11 |
| ratosh.Wesco 1.4 | 2 | 2% | 3 |
3 death(s) with no robot to name.

Posture (Hadur's M records, 265 rounds): 222027 melee ticks, 116178 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 32 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 32 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 66108 sent, 59621 reached their opponent, 9722 virtual hits (16.3% of those reached).

## Melee bench: F35

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 262 over 8 battles (32.8 per battle, most in one battle 39). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.4 | 84.2 | 93 / 280 | 2.42 | 16.9% | 32246 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| cz.libors.Ogi v1 | 1.1 | 18.7% | 161 |
| hadur117.Hadur 3.27bb | 1.9 | 16.9% | 93 |
| gh.mini.Gruwel 0.9 | 3.1 | 12.9% | 18 |
| dmh.robocode.robot.BlackDeath 9.2 | 4.4 | 11.6% | 5 |
| rz.HawkOnFire 0.1 | 4.5 | 11.1% | 4 |
| wit.Chuliath 1.0 | 6.4 | 7.0% | 1 |
| amk.ShizzleStiX.ShizzleStiX 0.6 | 7.0 | 6.6% | 0 |
| stelo.MyAgileRobot 0.2 | 8.8 | 5.1% | 0 |
| myl.nano.KomoriNinja 1.1 | 8.8 | 5.3% | 0 |
| dans.Cinnamon 1.2 | 9.1 | 4.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 65.5 | 80.0 | 11 / 35 | 3897 |
| 2 | 2 | 65.9 | 82.9 | 8 / 35 | 4028 |
| 3 | 2 | 66.9 | 87.3 | 14 / 35 | 3990 |
| 4 | 2 | 66.1 | 83.5 | 12 / 35 | 3910 |
| 5 | 2 | 66.5 | 82.5 | 10 / 35 | 4289 |
| 6 | 1 | 68.9 | 90.5 | 18 / 35 | 4454 |
| 7 | 2 | 65.9 | 82.5 | 11 / 35 | 3969 |
| 8 | 2 | 65.6 | 84.4 | 9 / 35 | 3709 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| cz.libors.Ogi v1 | 121 | 42% |
| gh.mini.Gruwel 0.9 | 24 | 63% |
| dmh.robocode.robot.BlackDeath 9.2 | 19 | 84% |
| rz.HawkOnFire 0.1 | 10 | 90% |
| wit.Chuliath 1.0 | 3 | 67% |

Hadur died in 188 of 280 rounds, at a mean tick of 1032. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| cz.libors.Ogi v1 | 107 | 57% | 162 |
| gh.mini.Gruwel 0.9 | 33 | 18% | 49 |
| dmh.robocode.robot.BlackDeath 9.2 | 20 | 11% | 31 |
| rz.HawkOnFire 0.1 | 11 | 6% | 18 |
| amk.ShizzleStiX.ShizzleStiX 0.6 | 8 | 4% | 10 |
| wit.Chuliath 1.0 | 4 | 2% | 5 |
| dans.Cinnamon 1.2 | 3 | 2% | 3 |
| myl.nano.KomoriNinja 1.1 | 1 | 1% | 1 |
| stelo.MyAgileRobot 0.2 | 0 | 0% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 267 rounds): 190682 melee ticks, 131589 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 41 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 41 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 58150 sent, 51377 reached their opponent, 7685 virtual hits (15.0% of those reached).

## Melee bench: F36

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 429 over 8 battles (53.6 per battle, most in one battle 62). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.9 | 93.6 | 213 / 280 | 1.58 | 21.4% | 47260 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 21.4% | 213 |
| bzdp.Pansy 2.1 | 2.6 | 12.1% | 12 |
| alpha.RainingFire 1.0 | 2.9 | 12.7% | 22 |
| mz.Cork 0.1 | 4.9 | 10.7% | 9 |
| bvh.micro.Freya 0.3 | 4.9 | 10.6% | 10 |
| bvh.mini.Fenrir 0.39 | 5.8 | 9.4% | 2 |
| m3thos.Eva02 0.7.1 | 6.0 | 9.7% | 10 |
| dl.BetterWalls 1.0 | 8.4 | 5.0% | 1 |
| squidM.TentalceMeleeNano 1.1 | 8.6 | 5.2% | 0 |
| sample.MyFirstRobot 1.0 | 10.0 | 3.1% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.3 | 93.0 | 26 / 35 | 6234 |
| 2 | 1 | 71.6 | 92.4 | 26 / 35 | 6016 |
| 3 | 1 | 72.7 | 96.8 | 30 / 35 | 5811 |
| 4 | 1 | 71.2 | 90.5 | 24 / 35 | 5942 |
| 5 | 1 | 71.9 | 93.7 | 27 / 35 | 5905 |
| 6 | 1 | 71.8 | 94.0 | 26 / 35 | 5631 |
| 7 | 1 | 71.2 | 93.3 | 25 / 35 | 5541 |
| 8 | 1 | 72.7 | 94.9 | 29 / 35 | 6180 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| alpha.RainingFire 1.0 | 56 | 82% |
| bzdp.Pansy 2.1 | 50 | 94% |
| bvh.micro.Freya 0.3 | 49 | 96% |
| mz.Cork 0.1 | 40 | 88% |
| m3thos.Eva02 0.7.1 | 21 | 86% |
| bvh.mini.Fenrir 0.39 | 15 | 93% |
| sample.MyFirstRobot 1.0 | 3 | 100% |
| squidM.TentalceMeleeNano 1.1 | 2 | 100% |
| dl.BetterWalls 1.0 | 1 | 100% |

Hadur died in 67 of 280 rounds, at a mean tick of 811. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| alpha.RainingFire 1.0 | 22 | 33% | 67 |
| bzdp.Pansy 2.1 | 10 | 15% | 57 |
| mz.Cork 0.1 | 10 | 15% | 41 |
| m3thos.Eva02 0.7.1 | 10 | 15% | 28 |
| bvh.micro.Freya 0.3 | 7 | 10% | 46 |
| bvh.mini.Fenrir 0.39 | 5 | 7% | 21 |
| squidM.TentalceMeleeNano 1.1 | 2 | 3% | 5 |
| sample.MyFirstRobot 1.0 | 1 | 1% | 5 |
| dl.BetterWalls 1.0 | 0 | 0% | 10 |

Posture (Hadur's M records, 266 rounds): 186532 melee ticks, 69850 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 56 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 56 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 63046 sent, 56720 reached their opponent, 11056 virtual hits (19.5% of those reached).

## Melee bench: F37

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 423 over 8 battles (52.9 per battle, most in one battle 60). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.3 | 90.2 | 223 / 280 | 1.89 | 20.0% | 47658 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 20.0% | 223 |
| com.syncleus.robocode.Dreadnaught 0.1 | 2.4 | 10.8% | 9 |
| germ.TheMind .2 | 3.8 | 9.8% | 9 |
| EBBU.Sim2 1.02 | 5.3 | 9.3% | 5 |
| agrach.Dalek 1.0 | 5.8 | 9.2% | 8 |
| stelo.UntouchableNano 1.3 | 5.8 | 8.9% | 14 |
| mn.nano.perceptual.Impact 1.3.0 | 5.8 | 8.9% | 0 |
| lmk.ACPFinal 0.1 | 7.0 | 8.4% | 5 |
| mb.Beast 0.1 | 8.5 | 7.9% | 5 |
| skm.Ryubot 1.0 | 9.9 | 6.8% | 2 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.8 | 94.3 | 31 / 35 | 6268 |
| 2 | 1 | 69.3 | 88.9 | 28 / 35 | 6099 |
| 3 | 1 | 70.6 | 97.8 | 31 / 35 | 5712 |
| 4 | 1 | 68.8 | 88.3 | 27 / 35 | 5921 |
| 5 | 1 | 69.5 | 90.8 | 28 / 35 | 6081 |
| 6 | 1 | 68.9 | 90.2 | 25 / 35 | 5851 |
| 7 | 1 | 67.9 | 85.1 | 26 / 35 | 5579 |
| 8 | 1 | 68.7 | 86.0 | 27 / 35 | 6147 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| com.syncleus.robocode.Dreadnaught 0.1 | 41 | 95% |
| agrach.Dalek 1.0 | 40 | 98% |
| germ.TheMind .2 | 30 | 97% |
| mb.Beast 0.1 | 30 | 97% |
| stelo.UntouchableNano 1.3 | 28 | 86% |
| skm.Ryubot 1.0 | 22 | 95% |
| EBBU.Sim2 1.02 | 20 | 90% |
| lmk.ACPFinal 0.1 | 17 | 100% |
| mn.nano.perceptual.Impact 1.3.0 | 5 | 100% |

Hadur died in 58 of 280 rounds, at a mean tick of 422. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| mn.nano.perceptual.Impact 1.3.0 | 17 | 29% | 28 |
| agrach.Dalek 1.0 | 11 | 19% | 53 |
| com.syncleus.robocode.Dreadnaught 0.1 | 9 | 16% | 56 |
| lmk.ACPFinal 0.1 | 6 | 10% | 28 |
| EBBU.Sim2 1.02 | 5 | 9% | 30 |
| stelo.UntouchableNano 1.3 | 4 | 7% | 30 |
| mb.Beast 0.1 | 3 | 5% | 21 |
| germ.TheMind .2 | 2 | 3% | 26 |
| skm.Ryubot 1.0 | 1 | 2% | 4 |

Posture (Hadur's M records, 264 rounds): 122604 melee ticks, 36515 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 34 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 31 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 40066 sent, 33970 reached their opponent, 9315 virtual hits (27.4% of those reached).

## Melee bench: F38

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 354 over 8 battles (44.3 per battle, most in one battle 50). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.5 | 89.9 | 172 / 280 | 1.91 | 19.3% | 40138 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 19.3% | 172 |
| justin.Mallais 14.0 | 2.0 | 15.1% | 53 |
| bvh.mini.Freya 0.55 | 3.0 | 12.5% | 15 |
| bts.mega.Gnarly 1.4 | 4.6 | 10.8% | 16 |
| cs.Wren 1.0 | 5.5 | 10.0% | 6 |
| kdf.KoulDestroyer 1.0 | 5.6 | 9.4% | 11 |
| davidalves.net.DuelistNanoMelee 1.01 | 6.8 | 8.1% | 2 |
| kawigi.spare.SpareParts 0.7.6nosnd | 7.5 | 7.3% | 5 |
| matt.UnderDark3 2.4.34 | 9.0 | 4.1% | 0 |
| bzdp.BoxCar 2.0 | 10.0 | 3.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.1 | 88.6 | 18 / 35 | 4484 |
| 2 | 1 | 69.9 | 90.5 | 22 / 35 | 5344 |
| 3 | 1 | 69.0 | 89.2 | 22 / 35 | 4641 |
| 4 | 1 | 71.4 | 93.0 | 27 / 35 | 5350 |
| 5 | 1 | 69.2 | 89.5 | 22 / 35 | 5077 |
| 6 | 1 | 67.1 | 83.8 | 16 / 35 | 4552 |
| 7 | 1 | 70.2 | 91.7 | 21 / 35 | 5328 |
| 8 | 1 | 70.7 | 93.0 | 24 / 35 | 5362 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| justin.Mallais 14.0 | 99 | 81% |
| bts.mega.Gnarly 1.4 | 34 | 74% |
| bvh.mini.Freya 0.55 | 31 | 84% |
| cs.Wren 1.0 | 21 | 86% |
| kdf.KoulDestroyer 1.0 | 20 | 75% |
| kawigi.spare.SpareParts 0.7.6nosnd | 5 | 80% |
| davidalves.net.DuelistNanoMelee 1.01 | 5 | 80% |

Hadur died in 109 of 280 rounds, at a mean tick of 761. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| justin.Mallais 14.0 | 39 | 36% | 115 |
| bts.mega.Gnarly 1.4 | 16 | 15% | 52 |
| bvh.mini.Freya 0.55 | 16 | 15% | 38 |
| kdf.KoulDestroyer 1.0 | 16 | 15% | 28 |
| cs.Wren 1.0 | 10 | 9% | 23 |
| kawigi.spare.SpareParts 0.7.6nosnd | 5 | 5% | 9 |
| matt.UnderDark3 2.4.34 | 4 | 4% | 5 |
| davidalves.net.DuelistNanoMelee 1.01 | 2 | 2% | 7 |
| bzdp.BoxCar 2.0 | 1 | 1% | 2 |

Posture (Hadur's M records, 267 rounds): 180569 melee ticks, 54798 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 72 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 72 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 1.

Targeting waves (267 rounds): 58975 sent, 52112 reached their opponent, 10559 virtual hits (20.3% of those reached).

## Melee bench: F39

hadur117.Hadur 3.27bb against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 341 over 8 battles (42.6 per battle, most in one battle 49). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.2 | 93.3 | 209 / 280 | 1.54 | 23.0% | 45999 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 23.0% | 209 |
| bvh.fry.Freya 0.82 | 2.0 | 16.4% | 20 |
| az.Ololobot 0.2.4 | 3.0 | 13.8% | 43 |
| winamp32.micro.MicroMacro 1.0 | 4.3 | 9.8% | 5 |
| gimp.GimpBot 0.1 | 5.4 | 9.0% | 1 |
| apollokidd.ApolloKidd 0.9 | 5.9 | 8.4% | 0 |
| stelo.SoRobotNanoMelee 1.2 | 7.1 | 7.4% | 1 |
| whitesquare.robots.SkynetAdvanced 1.1 | 7.8 | 6.4% | 1 |
| dcs.Eater_of_Worlds 1.1.3-A | 8.6 | 5.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.1 | 94.6 | 26 / 35 | 6028 |
| 2 | 1 | 70.6 | 90.7 | 26 / 35 | 5612 |
| 3 | 1 | 70.6 | 93.9 | 27 / 35 | 5302 |
| 4 | 1 | 72.8 | 97.5 | 30 / 35 | 6133 |
| 5 | 1 | 70.3 | 89.6 | 27 / 35 | 5609 |
| 6 | 1 | 71.5 | 95.4 | 25 / 35 | 5933 |
| 7 | 1 | 71.7 | 95.0 | 25 / 35 | 5797 |
| 8 | 1 | 70.4 | 89.6 | 23 / 35 | 5585 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| bvh.fry.Freya 0.82 | 117 | 91% |
| az.Ololobot 0.2.4 | 97 | 76% |
| winamp32.micro.MicroMacro 1.0 | 11 | 82% |
| gimp.GimpBot 0.1 | 10 | 100% |
| stelo.SoRobotNanoMelee 1.2 | 5 | 100% |
| apollokidd.ApolloKidd 0.9 | 3 | 100% |
| dcs.Eater_of_Worlds 1.1.3-A | 1 | 100% |

Hadur died in 71 of 280 rounds, at a mean tick of 1015. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| az.Ololobot 0.2.4 | 31 | 44% | 117 |
| bvh.fry.Freya 0.82 | 24 | 34% | 96 |
| winamp32.micro.MicroMacro 1.0 | 7 | 10% | 21 |
| stelo.SoRobotNanoMelee 1.2 | 5 | 7% | 12 |
| apollokidd.ApolloKidd 0.9 | 2 | 3% | 8 |
| gimp.GimpBot 0.1 | 1 | 1% | 19 |
| whitesquare.robots.SkynetAdvanced 1.1 | 1 | 1% | 5 |
| dcs.Eater_of_Worlds 1.1.3-A | 0 | 0% | 2 |

Posture (Hadur's M records, 264 rounds): 199612 melee ticks, 109614 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 48 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 48 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 1.

Targeting waves (264 rounds): 58155 sent, 52394 reached their opponent, 9126 virtual hits (17.4% of those reached).

## Melee bench: F40

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 372 over 8 battles (46.5 per battle, most in one battle 61). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.4 | 91.6 | 203 / 280 | 1.76 | 20.8% | 44995 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 20.8% | 203 |
| kawigi.mini.Coriantumr 1.1 | 2.0 | 15.0% | 34 |
| kano.gamma.KanoGamma 1.8 | 3.4 | 12.2% | 20 |
| mz.AntiGrav 1.0 | 4.0 | 11.2% | 5 |
| Polkwane.SmashMelee 1.0 | 5.1 | 10.1% | 7 |
| stelo.Randomness 1.0 | 6.0 | 9.1% | 6 |
| alpha.BlackIce 1.0 | 6.5 | 8.3% | 4 |
| amk.superstrike.SuperStrike 0.3 | 8.0 | 6.4% | 1 |
| testantiswapgun.AntiSwap 1.0 | 9.1 | 3.8% | 0 |
| sample.Corners 1.0 | 9.9 | 3.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.2 | 86.7 | 20 / 35 | 5666 |
| 2 | 1 | 72.7 | 94.9 | 28 / 35 | 5895 |
| 3 | 1 | 72.5 | 94.6 | 29 / 35 | 5590 |
| 4 | 1 | 71.4 | 91.1 | 26 / 35 | 5809 |
| 5 | 1 | 71.7 | 93.0 | 27 / 35 | 5390 |
| 6 | 1 | 70.0 | 88.6 | 22 / 35 | 5428 |
| 7 | 1 | 71.3 | 91.4 | 25 / 35 | 5624 |
| 8 | 1 | 71.7 | 92.4 | 26 / 35 | 5593 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kawigi.mini.Coriantumr 1.1 | 94 | 93% |
| kano.gamma.KanoGamma 1.8 | 59 | 83% |
| mz.AntiGrav 1.0 | 36 | 100% |
| stelo.Randomness 1.0 | 15 | 87% |
| Polkwane.SmashMelee 1.0 | 13 | 100% |
| alpha.BlackIce 1.0 | 6 | 83% |

Hadur died in 77 of 280 rounds, at a mean tick of 762. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kawigi.mini.Coriantumr 1.1 | 23 | 30% | 90 |
| kano.gamma.KanoGamma 1.8 | 22 | 29% | 76 |
| stelo.Randomness 1.0 | 15 | 19% | 33 |
| Polkwane.SmashMelee 1.0 | 6 | 8% | 28 |
| mz.AntiGrav 1.0 | 5 | 6% | 21 |
| alpha.BlackIce 1.0 | 4 | 5% | 14 |
| amk.superstrike.SuperStrike 0.3 | 2 | 3% | 8 |
| testantiswapgun.AntiSwap 1.0 | 0 | 0% | 6 |
| sample.Corners 1.0 | 0 | 0% | 4 |

Posture (Hadur's M records, 266 rounds): 193974 melee ticks, 58946 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 111 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 111 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 62453 sent, 55741 reached their opponent, 10895 virtual hits (19.5% of those reached).

## Melee bench: F41

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 292 over 8 battles (36.5 per battle, most in one battle 41). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.7 | 89.6 | 179 / 280 | 1.94 | 19.2% | 37595 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 19.2% | 179 |
| eem.EvBotNG v12.8 | 2.0 | 15.4% | 57 |
| ary.Swarm 1.1 | 3.4 | 13.0% | 15 |
| lessonz.robocode.Oz 0.5.0 | 3.9 | 12.3% | 20 |
| simonton.nano.MeleeSeed 1.8 | 4.9 | 10.8% | 6 |
| shrub.Silver v048 | 5.9 | 8.8% | 1 |
| zyx.nano.Ant 1.1 | 7.0 | 7.6% | 0 |
| stelo.Mirror 1.1 | 8.4 | 5.8% | 1 |
| jsal.Jsalbot 1.0 | 8.6 | 5.2% | 1 |
| acogdev.alpha 0.2 | 10.0 | 1.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.4 | 91.7 | 26 / 35 | 4691 |
| 2 | 1 | 69.6 | 90.5 | 20 / 35 | 4781 |
| 3 | 1 | 69.1 | 87.3 | 21 / 35 | 4577 |
| 4 | 1 | 70.8 | 93.7 | 26 / 35 | 4810 |
| 5 | 1 | 70.0 | 90.8 | 25 / 35 | 4644 |
| 6 | 1 | 67.8 | 84.1 | 17 / 35 | 4570 |
| 7 | 1 | 70.0 | 89.5 | 23 / 35 | 4790 |
| 8 | 1 | 69.6 | 88.9 | 21 / 35 | 4732 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.EvBotNG v12.8 | 99 | 83% |
| lessonz.robocode.Oz 0.5.0 | 42 | 93% |
| ary.Swarm 1.1 | 38 | 84% |
| simonton.nano.MeleeSeed 1.8 | 19 | 95% |
| shrub.Silver v048 | 5 | 100% |
| jsal.Jsalbot 1.0 | 2 | 100% |
| stelo.Mirror 1.1 | 1 | 0% |

Hadur died in 101 of 280 rounds, at a mean tick of 874. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.EvBotNG v12.8 | 40 | 40% | 117 |
| ary.Swarm 1.1 | 25 | 25% | 53 |
| lessonz.robocode.Oz 0.5.0 | 21 | 21% | 53 |
| simonton.nano.MeleeSeed 1.8 | 6 | 6% | 28 |
| shrub.Silver v048 | 5 | 5% | 14 |
| stelo.Mirror 1.1 | 3 | 3% | 6 |
| zyx.nano.Ant 1.1 | 1 | 1% | 2 |
| jsal.Jsalbot 1.0 | 0 | 0% | 5 |
| acogdev.alpha 0.2 | 0 | 0% | 1 |

Posture (Hadur's M records, 264 rounds): 199785 melee ticks, 97247 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 93 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 93 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 64123 sent, 57581 reached their opponent, 8587 virtual hits (14.9% of those reached).

## Melee bench: F42

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 310 over 8 battles (38.8 per battle, most in one battle 44). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.9 | 93.0 | 212 / 280 | 1.63 | 21.3% | 50788 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 21.3% | 212 |
| wompi.Wallaby 5.1 | 2.0 | 14.8% | 29 |
| maribo.mini.MiniQuester 0.1 | 3.3 | 13.5% | 22 |
| ara.Shera 0.88 | 3.8 | 12.8% | 16 |
| amz.NanoClone 1.41 | 5.0 | 8.5% | 1 |
| maribo.IotaCT 1.1 | 6.8 | 6.4% | 0 |
| dsw.StaticD 1.0 | 6.8 | 6.6% | 0 |
| stelo.MirrorMicro 1.0 | 8.0 | 5.8% | 0 |
| mme.NikeEnhanced 2.0 | 8.6 | 5.6% | 0 |
| de.simpleworks.robocode.bots.swiBot 1.1 | 9.9 | 4.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.9 | 92.7 | 26 / 35 | 6415 |
| 2 | 1 | 71.5 | 91.1 | 25 / 35 | 6149 |
| 3 | 1 | 70.1 | 88.3 | 21 / 35 | 6026 |
| 4 | 1 | 73.1 | 95.9 | 30 / 35 | 6681 |
| 5 | 1 | 72.8 | 95.2 | 30 / 35 | 6629 |
| 6 | 1 | 71.9 | 93.0 | 25 / 35 | 6245 |
| 7 | 1 | 72.1 | 93.0 | 27 / 35 | 6410 |
| 8 | 1 | 72.1 | 94.6 | 28 / 35 | 6233 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| wompi.Wallaby 5.1 | 118 | 96% |
| maribo.mini.MiniQuester 0.1 | 64 | 89% |
| ara.Shera 0.88 | 42 | 86% |
| amz.NanoClone 1.41 | 3 | 100% |
| dsw.StaticD 1.0 | 2 | 100% |
| stelo.MirrorMicro 1.0 | 1 | 100% |

Hadur died in 68 of 280 rounds, at a mean tick of 878. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| ara.Shera 0.88 | 26 | 38% | 71 |
| wompi.Wallaby 5.1 | 17 | 25% | 115 |
| maribo.mini.MiniQuester 0.1 | 15 | 22% | 62 |
| amz.NanoClone 1.41 | 5 | 7% | 8 |
| dsw.StaticD 1.0 | 1 | 1% | 8 |
| stelo.MirrorMicro 1.0 | 1 | 1% | 7 |
| de.simpleworks.robocode.bots.swiBot 1.1 | 1 | 1% | 4 |
| maribo.IotaCT 1.1 | 1 | 1% | 3 |
| mme.NikeEnhanced 2.0 | 1 | 1% | 2 |

Posture (Hadur's M records, 265 rounds): 211877 melee ticks, 70532 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 39 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 39 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 65669 sent, 59239 reached their opponent, 11130 virtual hits (18.8% of those reached).

## Melee bench: F43

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 316 over 8 battles (39.5 per battle, most in one battle 52). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.3 | 81.5 | 73 / 280 | 2.66 | 16.7% | 35865 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| jk.melee.Neuromancer 7.12 | 1.0 | 19.7% | 163 |
| hadur117.Hadur 3.27bb | 2.0 | 16.7% | 73 |
| brainfade.melee.Dusk 0.44 | 3.4 | 12.7% | 33 |
| dummy.micro.Sparrow 2.5 | 3.6 | 12.1% | 6 |
| wcsv.melee.EngineerMelee 0.1 | 5.1 | 10.6% | 5 |
| Krabb.akim2.Akim2 1.1b | 6.0 | 9.3% | 2 |
| jab.DiamondStealer 5 | 7.4 | 7.5% | 0 |
| mz.NanoGod 2.02 | 7.5 | 7.5% | 1 |
| cvt.Firsty 1.0 | 9.0 | 3.6% | 0 |
| sample.SittingDuck 1.0 | 10.0 | 0.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 68.8 | 84.1 | 13 / 35 | 4785 |
| 2 | 2 | 68.5 | 85.4 | 12 / 35 | 4705 |
| 3 | 2 | 66.9 | 82.2 | 9 / 35 | 4449 |
| 4 | 2 | 66.7 | 79.4 | 8 / 35 | 4466 |
| 5 | 2 | 66.9 | 80.3 | 9 / 35 | 4424 |
| 6 | 2 | 66.0 | 77.1 | 4 / 35 | 4429 |
| 7 | 2 | 67.7 | 82.9 | 11 / 35 | 4420 |
| 8 | 2 | 66.5 | 81.0 | 7 / 35 | 4187 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| jk.melee.Neuromancer 7.12 | 108 | 36% |
| brainfade.melee.Dusk 0.44 | 28 | 57% |
| dummy.micro.Sparrow 2.5 | 11 | 82% |
| wcsv.melee.EngineerMelee 0.1 | 9 | 89% |
| Krabb.akim2.Akim2 1.1b | 1 | 100% |

Hadur died in 208 of 280 rounds, at a mean tick of 1316. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| jk.melee.Neuromancer 7.12 | 124 | 60% | 163 |
| brainfade.melee.Dusk 0.44 | 34 | 16% | 50 |
| dummy.micro.Sparrow 2.5 | 20 | 10% | 29 |
| wcsv.melee.EngineerMelee 0.1 | 11 | 5% | 18 |
| mz.NanoGod 2.02 | 10 | 5% | 10 |
| Krabb.akim2.Akim2 1.1b | 3 | 1% | 4 |
| jab.DiamondStealer 5 | 3 | 1% | 4 |
| cvt.Firsty 1.0 | 2 | 1% | 2 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 268 rounds): 203166 melee ticks, 196619 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 40 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (268 rounds): longest scan gap while four or more were alive 40 ticks (268 rounds over 8); rounds whose longest gap at any count was over 8: 268; robots dropped as dead without a death event: 0.

Targeting waves (268 rounds): 63034 sent, 56206 reached their opponent, 8742 virtual hits (15.6% of those reached).

## Melee bench: F44

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 412 over 8 battles (51.5 per battle, most in one battle 62). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.4 | 94.2 | 209 / 280 | 1.52 | 21.7% | 50323 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 21.7% | 209 |
| stelo.Liblix 0.3.1 | 2.1 | 15.2% | 44 |
| tzu.TheArtOfWar 1.2 | 2.9 | 14.1% | 23 |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 4.3 | 9.3% | 2 |
| jwirde.Gort 2.0 | 5.1 | 8.9% | 3 |
| disan.Chair 2.2.0 | 6.3 | 7.6% | 1 |
| wompi.Quokka 1.6 | 7.1 | 7.1% | 0 |
| stf.PanzerGeneral 0.1 | 7.4 | 6.5% | 0 |
| amk.jointstrike.JointStrike 0.2 | 9.0 | 5.0% | 0 |
| sample.Crazy 1.0 | 9.9 | 4.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.0 | 94.9 | 28 / 35 | 5914 |
| 2 | 1 | 71.2 | 91.1 | 23 / 35 | 5947 |
| 3 | 1 | 72.2 | 94.3 | 26 / 35 | 6068 |
| 4 | 1 | 73.3 | 95.6 | 27 / 35 | 6809 |
| 5 | 1 | 72.9 | 95.9 | 27 / 35 | 6429 |
| 6 | 1 | 71.4 | 89.5 | 23 / 35 | 6362 |
| 7 | 1 | 72.8 | 96.5 | 27 / 35 | 6273 |
| 8 | 1 | 73.0 | 96.2 | 28 / 35 | 6521 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| stelo.Liblix 0.3.1 | 111 | 82% |
| tzu.TheArtOfWar 1.2 | 88 | 86% |
| jwirde.Gort 2.0 | 16 | 94% |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 13 | 100% |
| disan.Chair 2.2.0 | 5 | 100% |
| wompi.Quokka 1.6 | 4 | 100% |
| sample.Crazy 1.0 | 3 | 100% |
| amk.jointstrike.JointStrike 0.2 | 1 | 100% |
| stf.PanzerGeneral 0.1 | 1 | 100% |

Hadur died in 72 of 280 rounds, at a mean tick of 937. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| stelo.Liblix 0.3.1 | 35 | 49% | 124 |
| tzu.TheArtOfWar 1.2 | 19 | 26% | 87 |
| jwirde.Gort 2.0 | 6 | 8% | 28 |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 5 | 7% | 13 |
| disan.Chair 2.2.0 | 3 | 4% | 14 |
| amk.jointstrike.JointStrike 0.2 | 1 | 1% | 5 |
| wompi.Quokka 1.6 | 1 | 1% | 3 |
| sample.Crazy 1.0 | 1 | 1% | 3 |
| stf.PanzerGeneral 0.1 | 0 | 0% | 2 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 265 rounds): 200876 melee ticks, 70549 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 58 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 58 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 66732 sent, 60357 reached their opponent, 11981 virtual hits (19.9% of those reached).

## Melee bench: F45

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 323 over 8 battles (40.4 per battle, most in one battle 49). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.4 | 89.5 | 159 / 280 | 1.94 | 20.4% | 47244 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 20.4% | 159 |
| jje.BagPuss 1.2 | 2.4 | 12.3% | 11 |
| eem.IWillFireNoBullet v2.8 | 3.5 | 11.4% | 87 |
| myl.nano.Graviton 1.10 | 4.0 | 11.0% | 8 |
| sul.Lunar 1.1 | 4.3 | 10.5% | 12 |
| hvilela.HVilela 0.9 | 6.3 | 8.6% | 1 |
| fm.claire 1.7 | 6.8 | 8.6% | 0 |
| pez.mini.ChironexFleckeri 0.5 | 7.9 | 7.9% | 1 |
| wit.Deep7 2.0 | 9.1 | 5.1% | 1 |
| abud.ThirdRobo 1.0 | 9.9 | 4.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.4 | 86.3 | 13 / 35 | 5192 |
| 2 | 1 | 70.3 | 89.2 | 19 / 35 | 5978 |
| 3 | 1 | 70.6 | 90.2 | 22 / 35 | 5786 |
| 4 | 1 | 71.2 | 91.1 | 20 / 35 | 6185 |
| 5 | 1 | 71.5 | 94.9 | 23 / 35 | 5897 |
| 6 | 1 | 69.4 | 86.0 | 20 / 35 | 5765 |
| 7 | 1 | 71.5 | 89.5 | 21 / 35 | 6447 |
| 8 | 1 | 70.3 | 88.9 | 21 / 35 | 5994 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.IWillFireNoBullet v2.8 | 97 | 49% |
| sul.Lunar 1.1 | 40 | 95% |
| myl.nano.Graviton 1.10 | 33 | 82% |
| jje.BagPuss 1.2 | 31 | 81% |
| pez.mini.ChironexFleckeri 0.5 | 10 | 100% |
| fm.claire 1.7 | 5 | 100% |
| wit.Deep7 2.0 | 4 | 100% |
| hvilela.HVilela 0.9 | 2 | 100% |

Hadur died in 121 of 280 rounds, at a mean tick of 1476. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.IWillFireNoBullet v2.8 | 54 | 45% | 0 |
| jje.BagPuss 1.2 | 26 | 21% | 94 |
| myl.nano.Graviton 1.10 | 11 | 9% | 42 |
| sul.Lunar 1.1 | 8 | 7% | 61 |
| hvilela.HVilela 0.9 | 7 | 6% | 21 |
| fm.claire 1.7 | 6 | 5% | 21 |
| pez.mini.ChironexFleckeri 0.5 | 5 | 4% | 21 |
| wit.Deep7 2.0 | 4 | 3% | 14 |
| abud.ThirdRobo 1.0 | 0 | 0% | 5 |

Posture (Hadur's M records, 264 rounds): 236968 melee ticks, 112566 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 74 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 74 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 73480 sent, 67119 reached their opponent, 9504 virtual hits (14.2% of those reached).

## Melee bench: F46

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 307 over 8 battles (38.4 per battle, most in one battle 52). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.4 | 85.6 | 116 / 280 | 2.30 | 17.5% | 36036 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.3 | 17.5% | 116 |
| kc.mini.Mirage 0.2 | 2.4 | 16.4% | 59 |
| rsalesc.melee.Medina 0.4.5 | 2.4 | 16.5% | 93 |
| mz.MicroSheep 1.0 | 4.3 | 10.3% | 0 |
| cx.Princess 1.0 | 5.5 | 9.3% | 9 |
| sadoner.killer 0.2 | 5.5 | 9.1% | 2 |
| arthord.NanoSatanMelee Beta | 6.9 | 7.4% | 1 |
| jeremyreeder.collective.Prophet 5 | 8.3 | 5.7% | 0 |
| kurios.DOSexe .9a | 8.6 | 5.0% | 0 |
| mbro.Detektor3 0.1.1 | 10.0 | 2.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 67.6 | 86.7 | 12 / 35 | 4669 |
| 2 | 2 | 65.2 | 81.3 | 9 / 35 | 4027 |
| 3 | 2 | 67.4 | 86.0 | 16 / 35 | 4127 |
| 4 | 1 | 69.1 | 91.4 | 20 / 35 | 4552 |
| 5 | 1 | 67.8 | 86.7 | 14 / 35 | 4591 |
| 6 | 1 | 67.2 | 82.5 | 15 / 35 | 4667 |
| 7 | 1 | 68.5 | 84.8 | 18 / 35 | 4936 |
| 8 | 1 | 66.8 | 85.1 | 12 / 35 | 4467 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kc.mini.Mirage 0.2 | 89 | 80% |
| rsalesc.melee.Medina 0.4.5 | 65 | 48% |
| cx.Princess 1.0 | 10 | 50% |
| mz.MicroSheep 1.0 | 6 | 100% |
| arthord.NanoSatanMelee Beta | 2 | 100% |
| sadoner.killer 0.2 | 1 | 100% |

Hadur died in 164 of 280 rounds, at a mean tick of 947. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rsalesc.melee.Medina 0.4.5 | 68 | 41% | 106 |
| kc.mini.Mirage 0.2 | 61 | 37% | 121 |
| mz.MicroSheep 1.0 | 9 | 5% | 17 |
| cx.Princess 1.0 | 9 | 5% | 13 |
| sadoner.killer 0.2 | 8 | 5% | 9 |
| arthord.NanoSatanMelee Beta | 4 | 2% | 6 |
| kurios.DOSexe .9a | 3 | 2% | 5 |
| jeremyreeder.collective.Prophet 5 | 2 | 1% | 3 |

Posture (Hadur's M records, 267 rounds): 196594 melee ticks, 96680 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 50 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 50 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 56790 sent, 50020 reached their opponent, 7102 virtual hits (14.2% of those reached).

