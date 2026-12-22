# Bench suite: melee-census-317.txt

## Melee bench: F01

hadur117.Hadur 3.27pe against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 396 over 8 battles (49.5 per battle, most in one battle 62). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.9 | 90.1 | 157 / 280 | 1.89 | 19.3% | 45199 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27pe | 1.1 | 19.3% | 157 |
| voidious.Diamond 1.8.28 | 1.9 | 18.4% | 100 |
| sgp.JollyNinja 3.53 | 3.1 | 11.5% | 14 |
| simonton.nano.WeekendObsession_Melee 1.0 | 4.5 | 10.4% | 3 |
| mz.MicroGodMelee 1 | 5.3 | 10.1% | 5 |
| lorneswork.Predator 1.0 | 5.3 | 9.8% | 1 |
| adt.Ar2 1.0 | 6.9 | 7.8% | 0 |
| kawigi.sbf.FloodSonnet 0.9 | 8.3 | 5.0% | 0 |
| skm.butterfly 1.0 | 8.8 | 4.8% | 0 |
| mym.EdgeStalker 1.0 | 10.0 | 2.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 68.9 | 88.9 | 18 / 35 | 5070 |
| 2 | 1 | 69.7 | 90.5 | 18 / 35 | 5743 |
| 3 | 1 | 69.7 | 89.5 | 18 / 35 | 5813 |
| 4 | 1 | 69.6 | 89.5 | 19 / 35 | 5590 |
| 5 | 1 | 70.3 | 92.4 | 20 / 35 | 5786 |
| 6 | 1 | 70.9 | 90.2 | 25 / 35 | 5880 |
| 7 | 1 | 70.6 | 90.8 | 19 / 35 | 5981 |
| 8 | 1 | 69.5 | 89.2 | 20 / 35 | 5336 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| voidious.Diamond 1.8.28 | 177 | 62% |
| sgp.JollyNinja 3.53 | 30 | 80% |
| mz.MicroGodMelee 1 | 14 | 93% |
| lorneswork.Predator 1.0 | 5 | 100% |
| simonton.nano.WeekendObsession_Melee 1.0 | 4 | 100% |
| skm.butterfly 1.0 | 1 | 100% |

Hadur died in 125 of 280 rounds, at a mean tick of 1322. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| voidious.Diamond 1.8.28 | 80 | 64% | 195 |
| sgp.JollyNinja 3.53 | 14 | 11% | 26 |
| mz.MicroGodMelee 1 | 10 | 8% | 23 |
| simonton.nano.WeekendObsession_Melee 1.0 | 9 | 7% | 19 |
| lorneswork.Predator 1.0 | 6 | 5% | 10 |
| adt.Ar2 1.0 | 5 | 4% | 6 |
| skm.butterfly 1.0 | 1 | 1% | 1 |

Posture (Hadur's M records, 265 rounds): 179477 melee ticks, 348128 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 63 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 63 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 56725 sent, 49925 reached their opponent, 9430 virtual hits (18.9% of those reached).

## Melee bench: F02

hadur117.Hadur 3.27pe against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 425 over 8 battles (53.1 per battle, most in one battle 69). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.0 | 86.5 | 145 / 280 | 2.21 | 19.1% | 42334 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27pe | 1.0 | 19.1% | 145 |
| pulsar.PulsarMax 0.8.9 | 2.4 | 14.2% | 56 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 2.6 | 13.6% | 42 |
| lrem.micro.SpikeSoldier 0.4 | 4.1 | 11.6% | 2 |
| com.cohesiva.robocode.ManOwaR 1.0 | 4.9 | 9.8% | 11 |
| Noran.BitchingElk 0.054 | 6.6 | 7.8% | 11 |
| fnc.bandit.Bandit 5.2.0 | 6.9 | 8.1% | 1 |
| sch.Simone 0.3d | 7.5 | 7.2% | 11 |
| stelo.PatternRobot 1.0 | 9.1 | 5.0% | 1 |
| fullsail.SweetTea 1.1 | 9.9 | 3.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.8 | 88.9 | 18 / 35 | 5322 |
| 2 | 1 | 68.5 | 88.6 | 13 / 35 | 5171 |
| 3 | 1 | 67.7 | 82.2 | 19 / 35 | 4873 |
| 4 | 1 | 69.7 | 87.9 | 22 / 35 | 5339 |
| 5 | 1 | 70.0 | 86.7 | 19 / 35 | 5624 |
| 6 | 1 | 68.2 | 83.8 | 18 / 35 | 5119 |
| 7 | 1 | 69.9 | 88.9 | 19 / 35 | 5497 |
| 8 | 1 | 68.6 | 85.1 | 17 / 35 | 5389 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| pulsar.PulsarMax 0.8.9 | 72 | 56% |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 52 | 71% |
| com.cohesiva.robocode.ManOwaR 1.0 | 25 | 84% |
| Noran.BitchingElk 0.054 | 22 | 86% |
| sch.Simone 0.3d | 14 | 93% |
| lrem.micro.SpikeSoldier 0.4 | 11 | 91% |
| fnc.bandit.Bandit 5.2.0 | 6 | 83% |

Hadur died in 135 of 280 rounds, at a mean tick of 924. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pulsar.PulsarMax 0.8.9 | 50 | 37% | 80 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 33 | 24% | 76 |
| com.cohesiva.robocode.ManOwaR 1.0 | 13 | 10% | 38 |
| lrem.micro.SpikeSoldier 0.4 | 13 | 10% | 20 |
| stelo.PatternRobot 1.0 | 7 | 5% | 7 |
| sch.Simone 0.3d | 6 | 4% | 20 |
| Noran.BitchingElk 0.054 | 5 | 4% | 23 |
| fnc.bandit.Bandit 5.2.0 | 5 | 4% | 11 |
| fullsail.SweetTea 1.1 | 3 | 2% | 5 |

Posture (Hadur's M records, 266 rounds): 214418 melee ticks, 71154 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 63 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 63 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 75640 sent, 69076 reached their opponent, 10930 virtual hits (15.8% of those reached).

## Melee bench: F03

hadur117.Hadur 3.27pe against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 322 over 8 battles (40.3 per battle, most in one battle 48). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.1 | 94.6 | 239 / 280 | 1.49 | 21.6% | 54352 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27pe | 1.0 | 21.6% | 239 |
| radnor.DoctorBob 1.42 | 2.0 | 14.1% | 15 |
| vuen.Cake 2.51 | 3.4 | 12.7% | 19 |
| kawigi.nano.Lib 1.0 | 3.6 | 12.4% | 7 |
| urdos.URDOS 1.3 | 5.0 | 9.2% | 0 |
| adt.Ar1 2.1 | 6.1 | 7.4% | 0 |
| oa.weak.FlyMk1 0.1 | 7.3 | 6.3% | 0 |
| ghent.ArthurPanzergon 1.0.0 | 7.6 | 6.5% | 0 |
| de.simpleworks.robocode.bots.swiBot 1.0 | 9.3 | 5.1% | 0 |
| bwbaugh.nano.Tirunculus 0.0.0a | 9.8 | 4.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.3 | 96.2 | 30 / 35 | 6865 |
| 2 | 1 | 72.9 | 95.2 | 32 / 35 | 7247 |
| 3 | 1 | 72.9 | 98.1 | 33 / 35 | 6827 |
| 4 | 1 | 70.7 | 91.7 | 26 / 35 | 6340 |
| 5 | 1 | 70.7 | 88.9 | 27 / 35 | 6435 |
| 6 | 1 | 72.5 | 94.3 | 28 / 35 | 7124 |
| 7 | 1 | 71.7 | 94.3 | 31 / 35 | 6509 |
| 8 | 1 | 73.0 | 98.1 | 32 / 35 | 7005 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| vuen.Cake 2.51 | 101 | 91% |
| radnor.DoctorBob 1.42 | 82 | 100% |
| kawigi.nano.Lib 1.0 | 55 | 98% |
| urdos.URDOS 1.3 | 3 | 100% |
| ghent.ArthurPanzergon 1.0.0 | 2 | 100% |
| de.simpleworks.robocode.bots.swiBot 1.0 | 2 | 100% |
| adt.Ar1 2.1 | 2 | 100% |
| oa.weak.FlyMk1 0.1 | 2 | 100% |

Hadur died in 42 of 280 rounds, at a mean tick of 657. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| vuen.Cake 2.51 | 14 | 33% | 108 |
| urdos.URDOS 1.3 | 8 | 19% | 12 |
| radnor.DoctorBob 1.42 | 7 | 17% | 84 |
| kawigi.nano.Lib 1.0 | 5 | 12% | 43 |
| bwbaugh.nano.Tirunculus 0.0.0a | 5 | 12% | 5 |
| ghent.ArthurPanzergon 1.0.0 | 2 | 5% | 7 |
| oa.weak.FlyMk1 0.1 | 1 | 2% | 10 |
| adt.Ar1 2.1 | 0 | 0% | 6 |
| de.simpleworks.robocode.bots.swiBot 1.0 | 0 | 0% | 3 |

Posture (Hadur's M records, 265 rounds): 171362 melee ticks, 58800 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 42 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 40 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 50647 sent, 44082 reached their opponent, 10389 virtual hits (23.6% of those reached).

## Melee bench: F04

hadur117.Hadur 3.27pe against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 279 over 8 battles (34.9 per battle, most in one battle 54). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.6 | 87.1 | 72 / 280 | 2.16 | 18.6% | 49210 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 22.0% | 189 |
| hadur117.Hadur 3.27pe | 2.0 | 18.6% | 72 |
| apc.LeeroyJenkins2 1.0 | 3.0 | 13.4% | 12 |
| TNT.TNT 0.99.1 | 4.0 | 11.1% | 6 |
| josago.Jorgito 0.16 | 5.1 | 9.2% | 0 |
| css.Delitioner 0.11 | 5.9 | 7.3% | 1 |
| tj.zombie1n 1.0.1 | 7.4 | 5.6% | 0 |
| rampancy.Durandal 2.1d | 7.8 | 5.4% | 0 |
| spin.Bugstard 0.012b | 9.1 | 4.0% | 0 |
| sp.Nanos.Ember 1.1 | 9.8 | 3.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 69.8 | 87.6 | 9 / 35 | 6154 |
| 2 | 2 | 68.5 | 82.9 | 8 / 35 | 5874 |
| 3 | 2 | 69.3 | 87.6 | 6 / 35 | 6007 |
| 4 | 2 | 70.1 | 88.3 | 12 / 35 | 6191 |
| 5 | 2 | 68.5 | 84.1 | 8 / 35 | 5961 |
| 6 | 2 | 70.2 | 89.5 | 11 / 35 | 6356 |
| 7 | 2 | 71.1 | 90.2 | 14 / 35 | 6447 |
| 8 | 2 | 69.5 | 87.0 | 4 / 35 | 6220 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 175 | 26% |
| apc.LeeroyJenkins2 1.0 | 15 | 87% |
| TNT.TNT 0.99.1 | 13 | 54% |
| josago.Jorgito 0.16 | 3 | 100% |
| tj.zombie1n 1.0.1 | 2 | 100% |
| css.Delitioner 0.11 | 1 | 100% |

Hadur died in 208 of 280 rounds, at a mean tick of 2036. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 151 | 73% | 199 |
| apc.LeeroyJenkins2 1.0 | 31 | 15% | 40 |
| TNT.TNT 0.99.1 | 17 | 8% | 25 |
| josago.Jorgito 0.16 | 6 | 3% | 9 |
| css.Delitioner 0.11 | 2 | 1% | 6 |
| rampancy.Durandal 2.1d | 1 | 0% | 1 |

Posture (Hadur's M records, 264 rounds): 254506 melee ticks, 321421 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 121 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 121 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 75856 sent, 69212 reached their opponent, 9741 virtual hits (14.1% of those reached).

## Melee bench: F05

hadur117.Hadur 3.27pe against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 315 over 8 battles (39.4 per battle, most in one battle 49). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 65.6 | 79.8 | 71 / 280 | 2.81 | 16.1% | 35375 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| justin.DemonicRage 3.4 | 1.8 | 17.0% | 74 |
| cb.fire.Firestarter 2.0f | 2.0 | 16.9% | 107 |
| hadur117.Hadur 3.27pe | 2.3 | 16.1% | 71 |
| wompi.Numbat 2.1 | 4.0 | 12.2% | 16 |
| axeBots.HataMoto 3.09 | 5.5 | 9.4% | 10 |
| ms.Ares 0.19 | 5.5 | 9.0% | 0 |
| supersample.SuperBoxBot 1.0 | 7.4 | 5.8% | 1 |
| davidalves.net.DuelistMicroMelee 1.4 | 7.9 | 5.3% | 1 |
| GarmBox.Oranges 1.0 | 9.1 | 4.1% | 0 |
| Queens_teamrobot.UltraRazor 1.0 | 9.6 | 4.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 65.6 | 80.3 | 9 / 35 | 4229 |
| 2 | 2 | 66.3 | 79.4 | 10 / 35 | 4911 |
| 3 | 1 | 66.6 | 83.5 | 11 / 35 | 4340 |
| 4 | 2 | 67.6 | 85.1 | 10 / 35 | 4918 |
| 5 | 2 | 65.1 | 80.0 | 8 / 35 | 4157 |
| 6 | 3 | 65.0 | 77.8 | 8 / 35 | 4444 |
| 7 | 3 | 64.7 | 77.8 | 7 / 35 | 4330 |
| 8 | 3 | 63.8 | 74.9 | 8 / 35 | 4046 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| justin.DemonicRage 3.4 | 70 | 54% |
| cb.fire.Firestarter 2.0f | 46 | 30% |
| wompi.Numbat 2.1 | 16 | 81% |
| axeBots.HataMoto 3.09 | 6 | 83% |
| supersample.SuperBoxBot 1.0 | 1 | 0% |
| ms.Ares 0.19 | 1 | 100% |
| davidalves.net.DuelistMicroMelee 1.4 | 1 | 0% |

Hadur died in 210 of 280 rounds, at a mean tick of 957. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| justin.DemonicRage 3.4 | 76 | 36% | 110 |
| cb.fire.Firestarter 2.0f | 69 | 33% | 88 |
| wompi.Numbat 2.1 | 33 | 16% | 42 |
| axeBots.HataMoto 3.09 | 15 | 7% | 22 |
| ms.Ares 0.19 | 11 | 5% | 12 |
| supersample.SuperBoxBot 1.0 | 2 | 1% | 2 |
| GarmBox.Oranges 1.0 | 2 | 1% | 2 |
| davidalves.net.DuelistMicroMelee 1.4 | 2 | 1% | 2 |

Posture (Hadur's M records, 267 rounds): 200103 melee ticks, 92377 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 74 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 74 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 61061 sent, 53919 reached their opponent, 8716 virtual hits (16.2% of those reached).

## Melee bench: F06

hadur117.Hadur 3.27pe against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 373 over 8 battles (46.6 per battle, most in one battle 54). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.2 | 91.6 | 190 / 280 | 1.76 | 20.7% | 47026 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27pe | 1.0 | 20.7% | 190 |
| jekl.StoneGhost 0.7 | 2.3 | 14.5% | 28 |
| origin.SleepSiphon 1.7b | 2.8 | 13.5% | 37 |
| pe.minimelee.SandboxMiniMelee 1.1 | 4.0 | 11.8% | 16 |
| mld.Wisdom 1.0 | 5.1 | 9.9% | 3 |
| gg.Wolverine 2.0 | 6.0 | 8.1% | 3 |
| ers.nano.hawk.HawkLA 3.0m | 7.3 | 7.0% | 4 |
| spinnercat.Omen 1.0 | 7.8 | 6.4% | 0 |
| DBall.NUKE 0.1 | 8.9 | 5.5% | 0 |
| sample.Fire 1.0 | 10.0 | 2.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.6 | 88.6 | 19 / 35 | 5353 |
| 2 | 1 | 72.0 | 93.7 | 25 / 35 | 6115 |
| 3 | 1 | 71.6 | 93.7 | 25 / 35 | 5773 |
| 4 | 1 | 71.1 | 90.8 | 24 / 35 | 5675 |
| 5 | 1 | 72.0 | 95.2 | 28 / 35 | 5762 |
| 6 | 1 | 71.7 | 91.1 | 24 / 35 | 6288 |
| 7 | 1 | 69.8 | 86.3 | 20 / 35 | 5806 |
| 8 | 1 | 72.2 | 93.3 | 25 / 35 | 6254 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| jekl.StoneGhost 0.7 | 87 | 90% |
| origin.SleepSiphon 1.7b | 73 | 85% |
| pe.minimelee.SandboxMiniMelee 1.1 | 32 | 81% |
| gg.Wolverine 2.0 | 12 | 92% |
| ers.nano.hawk.HawkLA 3.0m | 6 | 100% |
| mld.Wisdom 1.0 | 4 | 100% |
| spinnercat.Omen 1.0 | 2 | 100% |
| DBall.NUKE 0.1 | 1 | 100% |

Hadur died in 91 of 280 rounds, at a mean tick of 909. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| origin.SleepSiphon 1.7b | 29 | 32% | 79 |
| jekl.StoneGhost 0.7 | 27 | 30% | 86 |
| pe.minimelee.SandboxMiniMelee 1.1 | 19 | 21% | 59 |
| mld.Wisdom 1.0 | 6 | 7% | 24 |
| ers.nano.hawk.HawkLA 3.0m | 3 | 3% | 16 |
| gg.Wolverine 2.0 | 2 | 2% | 9 |
| DBall.NUKE 0.1 | 2 | 2% | 4 |
| spinnercat.Omen 1.0 | 2 | 2% | 2 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 266 rounds): 200731 melee ticks, 64955 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 38 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 38 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 59994 sent, 53311 reached their opponent, 11012 virtual hits (20.7% of those reached).

## Melee bench: F07

hadur117.Hadur 3.27pe against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 266 over 8 battles (33.3 per battle, most in one battle 38). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.6 | 93.8 | 192 / 280 | 1.56 | 21.8% | 56089 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27pe | 1.0 | 21.8% | 192 |
| rsalesc.melee.Monk 0.3.6c | 2.4 | 16.9% | 39 |
| rtk.Tachikoma 1.0 | 2.6 | 16.0% | 30 |
| franzor.Lizt 1.3.1 | 4.5 | 10.9% | 15 |
| oog.melee.CapuletDroid 1.1 | 4.5 | 10.7% | 4 |
| lrem.micro.MoggFanatic 0.2 | 6.3 | 8.0% | 0 |
| exauge.GateKeeper 1.1.121g | 6.8 | 7.4% | 0 |
| skm.PateranBotlock2 1.0 | 8.0 | 4.6% | 0 |
| sample.Target 1.0 | 9.1 | 2.1% | 0 |
| drd.Dreadknoght 0.9 | 9.9 | 1.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.3 | 93.0 | 25 / 35 | 6671 |
| 2 | 1 | 72.7 | 92.1 | 20 / 35 | 6592 |
| 3 | 1 | 74.6 | 95.9 | 26 / 35 | 7333 |
| 4 | 1 | 73.0 | 91.7 | 23 / 35 | 6877 |
| 5 | 1 | 73.8 | 95.6 | 24 / 35 | 6838 |
| 6 | 1 | 73.4 | 94.0 | 21 / 35 | 7385 |
| 7 | 1 | 73.7 | 93.0 | 28 / 35 | 7164 |
| 8 | 1 | 74.1 | 94.9 | 25 / 35 | 7229 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rtk.Tachikoma 1.0 | 116 | 83% |
| rsalesc.melee.Monk 0.3.6c | 68 | 66% |
| franzor.Lizt 1.3.1 | 37 | 76% |
| oog.melee.CapuletDroid 1.1 | 21 | 95% |
| exauge.GateKeeper 1.1.121g | 2 | 100% |
| skm.PateranBotlock2 1.0 | 1 | 100% |

Hadur died in 88 of 280 rounds, at a mean tick of 1444. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rtk.Tachikoma 1.0 | 38 | 43% | 139 |
| rsalesc.melee.Monk 0.3.6c | 32 | 36% | 93 |
| franzor.Lizt 1.3.1 | 10 | 11% | 7 |
| oog.melee.CapuletDroid 1.1 | 5 | 6% | 31 |
| exauge.GateKeeper 1.1.121g | 1 | 1% | 6 |
| lrem.micro.MoggFanatic 0.2 | 1 | 1% | 2 |
| skm.PateranBotlock2 1.0 | 1 | 1% | 1 |

Posture (Hadur's M records, 264 rounds): 238193 melee ticks, 189707 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 48 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 48 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 69911 sent, 63300 reached their opponent, 11711 virtual hits (18.5% of those reached).

## Melee bench: F08

hadur117.Hadur 3.27pe against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 547 over 8 battles (68.4 per battle, most in one battle 78). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.8 | 93.1 | 211 / 280 | 1.62 | 20.7% | 43326 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27pe | 1.0 | 20.7% | 211 |
| shrub.Vapour v159 | 2.3 | 13.4% | 25 |
| tm.Yuugao 1.0 | 2.8 | 12.2% | 19 |
| Krabb.sliNk.Garm 0.9u | 4.5 | 9.7% | 9 |
| com.spp.robocode.MostlyHarmless 010 | 5.1 | 9.4% | 3 |
| m3thos.Eva00 1.1 | 6.1 | 9.2% | 3 |
| jwst.DAD.DarkAndDarker 1.1 | 6.3 | 8.7% | 9 |
| qualidafial.MajorDick 1.0.1 | 8.1 | 6.5% | 0 |
| SHAM.WOW 1.4 | 9.1 | 5.5% | 1 |
| zyx.nano.BacillusComma 1.0 | 9.8 | 4.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.5 | 93.3 | 24 / 35 | 5210 |
| 2 | 1 | 70.4 | 93.0 | 26 / 35 | 4969 |
| 3 | 1 | 70.9 | 94.3 | 25 / 35 | 5235 |
| 4 | 1 | 72.4 | 94.6 | 30 / 35 | 6020 |
| 5 | 1 | 70.8 | 90.8 | 27 / 35 | 5790 |
| 6 | 1 | 72.1 | 96.5 | 29 / 35 | 5874 |
| 7 | 1 | 70.5 | 93.0 | 25 / 35 | 5139 |
| 8 | 1 | 69.1 | 89.5 | 25 / 35 | 5089 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| shrub.Vapour v159 | 69 | 86% |
| tm.Yuugao 1.0 | 65 | 89% |
| com.spp.robocode.MostlyHarmless 010 | 35 | 97% |
| Krabb.sliNk.Garm 0.9u | 34 | 82% |
| m3thos.Eva00 1.1 | 14 | 100% |
| jwst.DAD.DarkAndDarker 1.1 | 12 | 83% |
| SHAM.WOW 1.4 | 5 | 80% |
| qualidafial.MajorDick 1.0.1 | 4 | 100% |

Hadur died in 70 of 280 rounds, at a mean tick of 840. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| shrub.Vapour v159 | 22 | 31% | 82 |
| tm.Yuugao 1.0 | 15 | 21% | 81 |
| Krabb.sliNk.Garm 0.9u | 12 | 17% | 24 |
| com.spp.robocode.MostlyHarmless 010 | 11 | 16% | 39 |
| jwst.DAD.DarkAndDarker 1.1 | 5 | 7% | 25 |
| m3thos.Eva00 1.1 | 3 | 4% | 17 |
| SHAM.WOW 1.4 | 2 | 3% | 7 |
| zyx.nano.BacillusComma 1.0 | 0 | 0% | 2 |
| qualidafial.MajorDick 1.0.1 | 0 | 0% | 1 |

Posture (Hadur's M records, 266 rounds): 196262 melee ticks, 63468 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 57 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 57 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 63266 sent, 56478 reached their opponent, 9560 virtual hits (16.9% of those reached).

## Melee bench: F09

hadur117.Hadur 3.27pe against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 338 over 8 battles (42.3 per battle, most in one battle 52). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 64.4 | 77.1 | 91 / 280 | 3.06 | 15.7% | 29972 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| positive.Portia 1.26e | 1.3 | 17.3% | 110 |
| hadur117.Hadur 3.27pe | 2.1 | 15.7% | 91 |
| kc.micro.Figment 1.0 | 2.6 | 14.6% | 42 |
| yagami.Tidus 0.11 | 4.5 | 10.8% | 6 |
| pedersen.Grishnakh 1.0 | 5.0 | 10.3% | 13 |
| mc2.enemy.Original 0.9 | 5.8 | 9.2% | 18 |
| dft.Calliope 5.6 | 6.8 | 7.7% | 0 |
| step.nanoPri 1.0 | 8.0 | 5.8% | 0 |
| robar.nano.Assertive_Melee 0.2 | 9.4 | 4.4% | 0 |
| rdm.Dueler 0.4x | 9.6 | 4.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 66.7 | 82.5 | 16 / 35 | 4019 |
| 2 | 2 | 64.9 | 78.1 | 12 / 35 | 3919 |
| 3 | 2 | 65.8 | 80.6 | 13 / 35 | 3898 |
| 4 | 2 | 65.3 | 79.0 | 13 / 35 | 3863 |
| 5 | 1 | 65.0 | 80.6 | 12 / 35 | 3685 |
| 6 | 3 | 63.1 | 74.0 | 8 / 35 | 3622 |
| 7 | 3 | 63.2 | 72.4 | 9 / 35 | 3868 |
| 8 | 3 | 60.8 | 69.5 | 8 / 35 | 3098 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| positive.Portia 1.26e | 67 | 55% |
| kc.micro.Figment 1.0 | 41 | 80% |
| yagami.Tidus 0.11 | 11 | 82% |
| pedersen.Grishnakh 1.0 | 8 | 63% |
| mc2.enemy.Original 0.9 | 6 | 67% |
| dft.Calliope 5.6 | 2 | 100% |
| step.nanoPri 1.0 | 1 | 100% |

Hadur died in 189 of 280 rounds, at a mean tick of 790. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| positive.Portia 1.26e | 59 | 31% | 97 |
| kc.micro.Figment 1.0 | 41 | 22% | 72 |
| yagami.Tidus 0.11 | 30 | 16% | 37 |
| mc2.enemy.Original 0.9 | 26 | 14% | 31 |
| pedersen.Grishnakh 1.0 | 13 | 7% | 18 |
| dft.Calliope 5.6 | 11 | 6% | 14 |
| robar.nano.Assertive_Melee 0.2 | 4 | 2% | 4 |
| step.nanoPri 1.0 | 3 | 2% | 5 |
| rdm.Dueler 0.4x | 2 | 1% | 2 |

Posture (Hadur's M records, 267 rounds): 190348 melee ticks, 60957 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 49 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 49 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 61928 sent, 55472 reached their opponent, 7379 virtual hits (13.3% of those reached).

## Melee bench: F10

hadur117.Hadur 3.27pe against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 394 over 8 battles (49.3 per battle, most in one battle 56). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.2 | 96.1 | 230 / 280 | 1.35 | 21.5% | 49925 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27pe | 1.0 | 21.5% | 230 |
| DTF.Kludgy 1.2b | 2.5 | 13.5% | 19 |
| ne.Chimera 1.2 | 2.8 | 13.0% | 11 |
| ejb.Polaris 1.0.1 | 3.8 | 12.5% | 14 |
| vStar.RAFzilla 2.15 | 5.4 | 10.3% | 3 |
| tvv.micro.Antares 1.1.1 | 5.6 | 9.9% | 2 |
| kurios.DOSexe .9b | 8.1 | 5.0% | 0 |
| Grystrion.RandomTrackerNOREV 1.0 | 8.1 | 5.1% | 0 |
| sam.Samspin 1.0 | 8.4 | 5.1% | 0 |
| donjezza.Muncho 1.0 | 9.4 | 4.1% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.1 | 92.4 | 26 / 35 | 6122 |
| 2 | 1 | 72.6 | 97.5 | 30 / 35 | 6235 |
| 3 | 1 | 73.3 | 99.0 | 33 / 35 | 6603 |
| 4 | 1 | 71.5 | 94.9 | 28 / 35 | 5753 |
| 5 | 1 | 72.1 | 95.9 | 28 / 35 | 6372 |
| 6 | 1 | 72.5 | 96.8 | 28 / 35 | 6309 |
| 7 | 1 | 72.0 | 94.3 | 26 / 35 | 6421 |
| 8 | 1 | 72.6 | 97.8 | 31 / 35 | 6110 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| DTF.Kludgy 1.2b | 72 | 85% |
| ejb.Polaris 1.0.1 | 62 | 100% |
| ne.Chimera 1.2 | 58 | 84% |
| vStar.RAFzilla 2.15 | 33 | 94% |
| tvv.micro.Antares 1.1.1 | 20 | 95% |
| kurios.DOSexe .9b | 4 | 100% |
| donjezza.Muncho 1.0 | 3 | 100% |
| sam.Samspin 1.0 | 1 | 100% |

Hadur died in 51 of 280 rounds, at a mean tick of 911. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| DTF.Kludgy 1.2b | 20 | 39% | 81 |
| ne.Chimera 1.2 | 15 | 29% | 60 |
| ejb.Polaris 1.0.1 | 7 | 14% | 75 |
| vStar.RAFzilla 2.15 | 4 | 8% | 25 |
| tvv.micro.Antares 1.1.1 | 2 | 4% | 14 |
| kurios.DOSexe .9b | 1 | 2% | 8 |
| sam.Samspin 1.0 | 1 | 2% | 7 |
| Grystrion.RandomTrackerNOREV 1.0 | 1 | 2% | 3 |
| donjezza.Muncho 1.0 | 0 | 0% | 4 |

Posture (Hadur's M records, 264 rounds): 187221 melee ticks, 79667 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 96 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 96 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 59938 sent, 53285 reached their opponent, 9274 virtual hits (17.4% of those reached).

## Melee bench: F11

hadur117.Hadur 3.27pe against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 436 over 8 battles (54.5 per battle, most in one battle 65). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.0 | 82.3 | 120 / 280 | 2.59 | 17.1% | 33704 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27pe | 1.3 | 17.1% | 120 |
| rz.Aleph 0.34 | 1.8 | 16.1% | 74 |
| cx.mini.Nimrod 0.55 | 3.0 | 12.0% | 26 |
| djc.DynaBot 0.1.1 | 4.3 | 10.7% | 19 |
| br2.MobyDickBot 1.6 | 5.8 | 9.2% | 16 |
| rdt199.Warlord 0.73 | 5.8 | 9.3% | 15 |
| uji.YellohFellah 1.0 | 6.9 | 8.2% | 12 |
| KiraNL.Chupacabra 0.4 | 7.4 | 7.5% | 1 |
| jeremyreeder.Vincent 2011.12.09 | 9.4 | 5.1% | 0 |
| stelo.MirrorNano 1.3 | 9.6 | 5.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 65.7 | 82.5 | 14 / 35 | 4104 |
| 2 | 2 | 64.8 | 77.8 | 14 / 35 | 4204 |
| 3 | 1 | 66.9 | 86.7 | 16 / 35 | 4225 |
| 4 | 1 | 67.6 | 86.7 | 18 / 35 | 4209 |
| 5 | 1 | 66.6 | 84.4 | 14 / 35 | 4469 |
| 6 | 1 | 64.0 | 76.8 | 11 / 35 | 4063 |
| 7 | 1 | 66.4 | 83.2 | 18 / 35 | 4281 |
| 8 | 2 | 65.7 | 80.6 | 15 / 35 | 4149 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rz.Aleph 0.34 | 76 | 70% |
| br2.MobyDickBot 1.6 | 22 | 73% |
| djc.DynaBot 0.1.1 | 20 | 65% |
| cx.mini.Nimrod 0.55 | 17 | 65% |
| rdt199.Warlord 0.73 | 14 | 79% |
| uji.YellohFellah 1.0 | 12 | 92% |
| KiraNL.Chupacabra 0.4 | 5 | 100% |

Hadur died in 160 of 280 rounds, at a mean tick of 848. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rz.Aleph 0.34 | 57 | 36% | 107 |
| cx.mini.Nimrod 0.55 | 34 | 21% | 45 |
| djc.DynaBot 0.1.1 | 21 | 13% | 28 |
| rdt199.Warlord 0.73 | 17 | 11% | 32 |
| uji.YellohFellah 1.0 | 9 | 6% | 20 |
| br2.MobyDickBot 1.6 | 8 | 5% | 24 |
| KiraNL.Chupacabra 0.4 | 8 | 5% | 13 |
| stelo.MirrorNano 1.3 | 5 | 3% | 7 |
| jeremyreeder.Vincent 2011.12.09 | 1 | 1% | 3 |

Posture (Hadur's M records, 269 rounds): 203704 melee ticks, 60504 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 89 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (269 rounds): longest scan gap while four or more were alive 89 ticks (269 rounds over 8); rounds whose longest gap at any count was over 8: 269; robots dropped as dead without a death event: 0.

Targeting waves (269 rounds): 65754 sent, 58773 reached their opponent, 7406 virtual hits (12.6% of those reached).

## Melee bench: F12

hadur117.Hadur 3.27pe against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 383 over 8 battles (47.9 per battle, most in one battle 53). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.7 | 86.1 | 157 / 280 | 2.25 | 18.3% | 34375 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27pe | 1.0 | 18.3% | 157 |
| nat.PallasHawk 1.0 | 3.0 | 13.4% | 49 |
| bts.wiki.RipCurl 0.9b | 3.1 | 12.8% | 27 |
| darkcanuck.Leon 1.01 | 3.3 | 13.0% | 28 |
| brainfade.melee.Genghis 0.36 | 4.6 | 10.3% | 14 |
| jrm.Test0 1.0 | 6.3 | 8.1% | 1 |
| cs.sheldor.Talon 1.1 | 7.3 | 7.1% | 0 |
| jp.Perpy 16.0 | 8.3 | 6.3% | 2 |
| stuff.Vlad 0.1 | 9.0 | 5.4% | 0 |
| jaybot.bots.Oddball 4.0 | 9.3 | 5.3% | 2 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 67.1 | 82.9 | 21 / 35 | 4229 |
| 2 | 1 | 66.4 | 84.1 | 17 / 35 | 3852 |
| 3 | 1 | 65.6 | 81.3 | 15 / 35 | 4120 |
| 4 | 1 | 69.9 | 91.4 | 25 / 35 | 4588 |
| 5 | 1 | 68.3 | 85.7 | 22 / 35 | 4449 |
| 6 | 1 | 67.0 | 84.1 | 19 / 35 | 4103 |
| 7 | 1 | 68.4 | 88.9 | 18 / 35 | 4371 |
| 8 | 1 | 69.2 | 90.2 | 20 / 35 | 4663 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| nat.PallasHawk 1.0 | 66 | 65% |
| darkcanuck.Leon 1.01 | 65 | 80% |
| bts.wiki.RipCurl 0.9b | 38 | 84% |
| brainfade.melee.Genghis 0.36 | 22 | 68% |
| jaybot.bots.Oddball 4.0 | 8 | 88% |
| cs.sheldor.Talon 1.1 | 5 | 100% |
| jrm.Test0 1.0 | 2 | 100% |
| jp.Perpy 16.0 | 1 | 100% |

Hadur died in 124 of 280 rounds, at a mean tick of 714. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| nat.PallasHawk 1.0 | 41 | 33% | 76 |
| bts.wiki.RipCurl 0.9b | 26 | 21% | 49 |
| darkcanuck.Leon 1.01 | 20 | 16% | 81 |
| brainfade.melee.Genghis 0.36 | 18 | 15% | 31 |
| jrm.Test0 1.0 | 7 | 6% | 13 |
| cs.sheldor.Talon 1.1 | 4 | 3% | 8 |
| jaybot.bots.Oddball 4.0 | 4 | 3% | 7 |
| stuff.Vlad 0.1 | 3 | 2% | 8 |
| jp.Perpy 16.0 | 1 | 1% | 5 |

Posture (Hadur's M records, 270 rounds): 169898 melee ticks, 56367 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 56 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (270 rounds): longest scan gap while four or more were alive 56 ticks (270 rounds over 8); rounds whose longest gap at any count was over 8: 270; robots dropped as dead without a death event: 0.

Targeting waves (270 rounds): 57652 sent, 50472 reached their opponent, 7900 virtual hits (15.7% of those reached).

## Melee bench: F13

hadur117.Hadur 3.27pe against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 340 over 8 battles (42.5 per battle, most in one battle 49). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 65.5 | 81.2 | 92 / 280 | 2.70 | 16.1% | 34357 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| mn.Combat 3.25.0 | 2.0 | 16.4% | 103 |
| hadur117.Hadur 3.27pe | 2.0 | 16.1% | 92 |
| ags.Glacier 0.2.11 | 2.0 | 16.1% | 51 |
| shinh.Entangled 0.3 | 4.1 | 12.5% | 27 |
| gh.micro.Gruweltje 0.7 | 4.9 | 11.6% | 5 |
| apc.Colossus2 0.17 | 6.0 | 8.0% | 2 |
| stelo.Wang 1.0 | 7.0 | 6.3% | 0 |
| maribo.FollowFire 1 | 8.4 | 5.2% | 0 |
| ayk.WallHugger 1.0 | 8.6 | 4.8% | 0 |
| sample.Tracker 1.0 | 10.0 | 3.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 65.5 | 81.6 | 11 / 35 | 4229 |
| 2 | 1 | 67.4 | 87.3 | 15 / 35 | 4416 |
| 3 | 2 | 66.1 | 84.1 | 13 / 35 | 4148 |
| 4 | 3 | 63.1 | 74.0 | 8 / 35 | 3992 |
| 5 | 1 | 67.3 | 85.1 | 14 / 35 | 4612 |
| 6 | 1 | 66.1 | 82.9 | 13 / 35 | 4400 |
| 7 | 3 | 64.8 | 76.2 | 12 / 35 | 4433 |
| 8 | 3 | 63.7 | 78.1 | 6 / 35 | 4127 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| mn.Combat 3.25.0 | 57 | 58% |
| ags.Glacier 0.2.11 | 50 | 70% |
| shinh.Entangled 0.3 | 23 | 65% |
| gh.micro.Gruweltje 0.7 | 11 | 73% |
| apc.Colossus2 0.17 | 1 | 100% |

Hadur died in 188 of 280 rounds, at a mean tick of 789. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| mn.Combat 3.25.0 | 61 | 32% | 102 |
| ags.Glacier 0.2.11 | 57 | 30% | 83 |
| shinh.Entangled 0.3 | 35 | 19% | 47 |
| gh.micro.Gruweltje 0.7 | 22 | 12% | 30 |
| stelo.Wang 1.0 | 4 | 2% | 6 |
| apc.Colossus2 0.17 | 4 | 2% | 5 |
| maribo.FollowFire 1 | 4 | 2% | 4 |
| ayk.WallHugger 1.0 | 1 | 1% | 2 |

Posture (Hadur's M records, 267 rounds): 192789 melee ticks, 58202 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 61 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 61 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 55983 sent, 48775 reached their opponent, 7310 virtual hits (15.0% of those reached).

## Melee bench: F14

hadur117.Hadur 3.27pe against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 359 over 8 battles (44.9 per battle, most in one battle 57). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.0 | 95.8 | 242 / 280 | 1.33 | 24.2% | 50945 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27pe | 1.0 | 24.2% | 242 |
| simonton.micro.Sprout 1.1.3 | 2.0 | 16.8% | 23 |
| Lo_Ian.Gandalf_V4 4.0 | 3.3 | 11.6% | 3 |
| sanyi.mikrobi.Roberto 1.0 | 4.3 | 10.5% | 1 |
| co.edu.usb.rc.LidisTron 1.0 | 5.0 | 10.2% | 4 |
| dmh.robocode.robot.RedDwarf 0.4 | 5.8 | 9.6% | 3 |
| sheldor.micro.PointInLineRRAL 1.0 | 6.8 | 8.8% | 4 |
| pa.Improved 1.0 | 8.0 | 6.6% | 0 |
| sample.TrackFire 1.0 | 9.0 | 1.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.5 | 92.9 | 27 / 35 | 5698 |
| 2 | 1 | 74.1 | 97.9 | 31 / 35 | 6935 |
| 3 | 1 | 73.9 | 96.4 | 30 / 35 | 6856 |
| 4 | 1 | 71.8 | 92.5 | 29 / 35 | 5962 |
| 5 | 1 | 73.0 | 96.8 | 31 / 35 | 6202 |
| 6 | 1 | 72.1 | 93.6 | 29 / 35 | 6233 |
| 7 | 1 | 73.2 | 97.1 | 31 / 35 | 6328 |
| 8 | 1 | 74.2 | 99.6 | 34 / 35 | 6731 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| simonton.micro.Sprout 1.1.3 | 164 | 91% |
| sanyi.mikrobi.Roberto 1.0 | 27 | 100% |
| sheldor.micro.PointInLineRRAL 1.0 | 27 | 96% |
| co.edu.usb.rc.LidisTron 1.0 | 16 | 88% |
| Lo_Ian.Gandalf_V4 4.0 | 12 | 92% |
| pa.Improved 1.0 | 9 | 100% |
| dmh.robocode.robot.RedDwarf 0.4 | 7 | 86% |

Hadur died in 39 of 280 rounds, at a mean tick of 725. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| simonton.micro.Sprout 1.1.3 | 20 | 51% | 163 |
| Lo_Ian.Gandalf_V4 4.0 | 5 | 13% | 17 |
| dmh.robocode.robot.RedDwarf 0.4 | 5 | 13% | 15 |
| sanyi.mikrobi.Roberto 1.0 | 4 | 10% | 37 |
| co.edu.usb.rc.LidisTron 1.0 | 3 | 8% | 11 |
| sheldor.micro.PointInLineRRAL 1.0 | 2 | 5% | 27 |
| pa.Improved 1.0 | 0 | 0% | 6 |

Posture (Hadur's M records, 265 rounds): 164151 melee ticks, 67921 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 57 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 57 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 47721 sent, 42032 reached their opponent, 10365 virtual hits (24.7% of those reached).

## Melee bench: F15

hadur117.Hadur 3.27pe against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 421 over 8 battles (52.6 per battle, most in one battle 58). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.2 | 88.6 | 181 / 280 | 2.03 | 20.0% | 44836 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27pe | 1.0 | 20.0% | 181 |
| kawigi.micro.Shiz 1.1 | 2.3 | 14.2% | 30 |
| emp.Yngwie 1.11 | 3.1 | 12.6% | 43 |
| mld.DustBunny 3.8 | 3.6 | 12.5% | 3 |
| cb.nano.Insomnia 1.0 | 5.6 | 9.4% | 10 |
| kawigi.robot.Girl 1.2 | 5.6 | 9.0% | 10 |
| lambdaxy.TBot 0.1 | 7.4 | 6.8% | 0 |
| Grystrion.TrackerWO 1.0 | 7.5 | 6.5% | 0 |
| divineomega.TrialBot 0.003 | 9.3 | 4.6% | 3 |
| com.cgarias.rc.AdvancedTrackerII 1.0 | 9.6 | 4.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.6 | 83.5 | 19 / 35 | 5296 |
| 2 | 1 | 71.2 | 92.1 | 26 / 35 | 5796 |
| 3 | 1 | 69.0 | 86.3 | 18 / 35 | 5350 |
| 4 | 1 | 70.9 | 88.9 | 23 / 35 | 5768 |
| 5 | 1 | 69.8 | 90.5 | 23 / 35 | 5216 |
| 6 | 1 | 70.6 | 89.5 | 22 / 35 | 5819 |
| 7 | 1 | 71.8 | 93.3 | 29 / 35 | 5873 |
| 8 | 1 | 69.4 | 84.8 | 21 / 35 | 5718 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| emp.Yngwie 1.11 | 63 | 86% |
| kawigi.micro.Shiz 1.1 | 55 | 91% |
| mld.DustBunny 3.8 | 39 | 100% |
| kawigi.robot.Girl 1.2 | 21 | 95% |
| cb.nano.Insomnia 1.0 | 14 | 79% |
| divineomega.TrialBot 0.003 | 5 | 100% |
| Grystrion.TrackerWO 1.0 | 1 | 100% |
| lambdaxy.TBot 0.1 | 1 | 100% |

Hadur died in 99 of 280 rounds, at a mean tick of 853. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| emp.Yngwie 1.11 | 28 | 28% | 99 |
| kawigi.micro.Shiz 1.1 | 21 | 21% | 47 |
| mld.DustBunny 3.8 | 16 | 16% | 57 |
| cb.nano.Insomnia 1.0 | 14 | 14% | 15 |
| kawigi.robot.Girl 1.2 | 10 | 10% | 21 |
| divineomega.TrialBot 0.003 | 3 | 3% | 14 |
| com.cgarias.rc.AdvancedTrackerII 1.0 | 3 | 3% | 5 |
| Grystrion.TrackerWO 1.0 | 2 | 2% | 11 |
| lambdaxy.TBot 0.1 | 2 | 2% | 11 |

Posture (Hadur's M records, 266 rounds): 213287 melee ticks, 69232 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 98 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 98 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 68059 sent, 61309 reached their opponent, 9198 virtual hits (15.0% of those reached).

## Melee bench: F16

hadur117.Hadur 3.27pe against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 376 over 8 battles (47.0 per battle, most in one battle 56). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.2 | 90.2 | 180 / 280 | 1.88 | 20.6% | 48920 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27pe | 1.0 | 20.6% | 180 |
| gh.Griezel 0.5.2 | 2.1 | 16.0% | 54 |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 2.9 | 13.5% | 4 |
| techdude.forest.FlamingForest 1.1 | 4.1 | 10.4% | 24 |
| bvh.fnr.Fenrir 0.36l | 5.3 | 9.3% | 6 |
| tvv.nano.Polaris 1.2 | 6.0 | 8.6% | 5 |
| stelo.IntrinsicVolatility 1.4 | 6.6 | 7.3% | 3 |
| repositorio.NanoStep 1.0 | 8.8 | 5.0% | 0 |
| asd.Cthulhu 1.3 | 9.0 | 4.7% | 0 |
| divineomega.DivineBot 1.9.4.5 | 9.3 | 4.6% | 4 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.6 | 90.2 | 24 / 35 | 6478 |
| 2 | 1 | 70.8 | 87.6 | 23 / 35 | 6002 |
| 3 | 1 | 69.4 | 88.6 | 18 / 35 | 5419 |
| 4 | 1 | 71.0 | 89.5 | 22 / 35 | 6097 |
| 5 | 1 | 70.9 | 89.2 | 23 / 35 | 6028 |
| 6 | 1 | 73.3 | 95.2 | 25 / 35 | 6698 |
| 7 | 1 | 71.6 | 92.4 | 22 / 35 | 6151 |
| 8 | 1 | 70.8 | 88.9 | 23 / 35 | 6047 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| gh.Griezel 0.5.2 | 121 | 75% |
| techdude.forest.FlamingForest 1.1 | 40 | 83% |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 34 | 97% |
| bvh.fnr.Fenrir 0.36l | 13 | 77% |
| tvv.nano.Polaris 1.2 | 10 | 90% |
| stelo.IntrinsicVolatility 1.4 | 3 | 100% |
| divineomega.DivineBot 1.9.4.5 | 2 | 50% |

Hadur died in 100 of 280 rounds, at a mean tick of 1110. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| gh.Griezel 0.5.2 | 42 | 42% | 136 |
| bvh.fnr.Fenrir 0.36l | 19 | 19% | 25 |
| techdude.forest.FlamingForest 1.1 | 15 | 15% | 54 |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 10 | 10% | 32 |
| divineomega.DivineBot 1.9.4.5 | 6 | 6% | 9 |
| stelo.IntrinsicVolatility 1.4 | 4 | 4% | 8 |
| asd.Cthulhu 1.3 | 2 | 2% | 5 |
| tvv.nano.Polaris 1.2 | 1 | 1% | 6 |
| repositorio.NanoStep 1.0 | 1 | 1% | 5 |

Posture (Hadur's M records, 265 rounds): 232143 melee ticks, 102312 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 49 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 49 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 73919 sent, 67404 reached their opponent, 10634 virtual hits (15.8% of those reached).

## Melee bench: F17

hadur117.Hadur 3.27pe against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 378 over 8 battles (47.3 per battle, most in one battle 55). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.4 | 88.7 | 167 / 280 | 2.02 | 20.0% | 48275 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27pe | 1.0 | 20.0% | 167 |
| oog.melee.Mercutio 1.0 | 2.6 | 13.2% | 40 |
| et.Predator 1.8 | 3.0 | 13.1% | 19 |
| cx.BlestPain 1.41 | 3.5 | 12.2% | 39 |
| ahf.NanoAndrew .4 | 5.0 | 10.4% | 8 |
| nic.Nicator 2.4 | 6.4 | 8.9% | 5 |
| maribo.melee.BMV 0.1 | 6.5 | 8.5% | 0 |
| edu.otg.spr.TheTeacher 1.2 | 8.4 | 5.8% | 2 |
| tex.Longbot 0.4 | 8.6 | 5.8% | 0 |
| goblin.Bender 2.4 | 10.0 | 2.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.1 | 89.8 | 23 / 35 | 6295 |
| 2 | 1 | 71.0 | 90.2 | 21 / 35 | 6368 |
| 3 | 1 | 70.6 | 90.5 | 23 / 35 | 5587 |
| 4 | 1 | 68.8 | 83.8 | 17 / 35 | 5836 |
| 5 | 1 | 70.7 | 90.5 | 17 / 35 | 6155 |
| 6 | 1 | 69.8 | 85.4 | 19 / 35 | 6148 |
| 7 | 1 | 71.3 | 93.0 | 25 / 35 | 5985 |
| 8 | 1 | 70.2 | 86.0 | 22 / 35 | 5901 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| oog.melee.Mercutio 1.0 | 77 | 84% |
| et.Predator 1.8 | 53 | 77% |
| cx.BlestPain 1.41 | 46 | 70% |
| ahf.NanoAndrew .4 | 17 | 100% |
| nic.Nicator 2.4 | 7 | 71% |
| maribo.melee.BMV 0.1 | 4 | 100% |
| edu.otg.spr.TheTeacher 1.2 | 3 | 100% |

Hadur died in 113 of 280 rounds, at a mean tick of 963. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| et.Predator 1.8 | 35 | 31% | 72 |
| cx.BlestPain 1.41 | 30 | 27% | 68 |
| oog.melee.Mercutio 1.0 | 27 | 24% | 79 |
| ahf.NanoAndrew .4 | 13 | 12% | 28 |
| nic.Nicator 2.4 | 4 | 4% | 15 |
| maribo.melee.BMV 0.1 | 2 | 2% | 10 |
| goblin.Bender 2.4 | 1 | 1% | 3 |
| tex.Longbot 0.4 | 1 | 1% | 1 |
| edu.otg.spr.TheTeacher 1.2 | 0 | 0% | 4 |

Posture (Hadur's M records, 266 rounds): 215185 melee ticks, 125241 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 63 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 63 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 69596 sent, 62884 reached their opponent, 12511 virtual hits (19.9% of those reached).

## Melee bench: F18

hadur117.Hadur 3.27pe against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 418 over 8 battles (52.3 per battle, most in one battle 63). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.6 | 91.5 | 212 / 280 | 1.68 | 22.6% | 40709 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27pe | 1.0 | 22.6% | 212 |
| agd.Mooserwirt2 2.7 | 2.0 | 14.9% | 37 |
| uji.DBH 1.1 | 3.1 | 12.4% | 8 |
| sigterm.Sigterm 1.0 | 4.6 | 10.5% | 12 |
| spinnercat.Robovirus 2.718 | 5.5 | 9.7% | 4 |
| kawigi.mini.Fhqwhgads 1.1 | 5.9 | 9.0% | 4 |
| ratosh.Nobo 0.21 | 5.9 | 9.0% | 1 |
| stelo.WangRobot 1.0 | 8.5 | 6.0% | 2 |
| WarfaJibril.Jibril_Warfa_Andromeda 1.11 | 8.5 | 5.9% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.3 | 90.4 | 27 / 35 | 5189 |
| 2 | 1 | 67.2 | 81.8 | 20 / 35 | 4498 |
| 3 | 1 | 72.1 | 96.1 | 29 / 35 | 5357 |
| 4 | 1 | 71.0 | 92.9 | 26 / 35 | 5036 |
| 5 | 1 | 72.1 | 97.1 | 30 / 35 | 5178 |
| 6 | 1 | 71.3 | 93.2 | 28 / 35 | 5276 |
| 7 | 1 | 70.0 | 88.9 | 25 / 35 | 4956 |
| 8 | 1 | 70.7 | 91.4 | 27 / 35 | 5219 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| agd.Mooserwirt2 2.7 | 77 | 88% |
| uji.DBH 1.1 | 54 | 96% |
| sigterm.Sigterm 1.0 | 42 | 95% |
| ratosh.Nobo 0.21 | 17 | 100% |
| spinnercat.Robovirus 2.718 | 16 | 88% |
| stelo.WangRobot 1.0 | 12 | 100% |
| kawigi.mini.Fhqwhgads 1.1 | 10 | 80% |
| WarfaJibril.Jibril_Warfa_Andromeda 1.11 | 1 | 100% |

Hadur died in 69 of 280 rounds, at a mean tick of 749. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| agd.Mooserwirt2 2.7 | 21 | 30% | 76 |
| sigterm.Sigterm 1.0 | 11 | 16% | 41 |
| uji.DBH 1.1 | 9 | 13% | 53 |
| ratosh.Nobo 0.21 | 7 | 10% | 23 |
| kawigi.mini.Fhqwhgads 1.1 | 6 | 9% | 26 |
| spinnercat.Robovirus 2.718 | 5 | 7% | 33 |
| stelo.WangRobot 1.0 | 5 | 7% | 17 |
| WarfaJibril.Jibril_Warfa_Andromeda 1.11 | 4 | 6% | 11 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 263 rounds): 167394 melee ticks, 71319 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 81 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (263 rounds): longest scan gap while four or more were alive 81 ticks (263 rounds over 8); rounds whose longest gap at any count was over 8: 263; robots dropped as dead without a death event: 0.

Targeting waves (263 rounds): 52438 sent, 46466 reached their opponent, 9972 virtual hits (21.5% of those reached).

## Melee bench: F19

hadur117.Hadur 3.27pe against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 403 over 8 battles (50.4 per battle, most in one battle 63). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.9 | 98.5 | 265 / 280 | 1.13 | 22.8% | 51429 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27pe | 1.0 | 22.8% | 265 |
| davidalves.net.DuelistMiniMelee 1.2 | 2.0 | 14.6% | 7 |
| mld.Infinity 2.2 | 3.8 | 11.7% | 5 |
| krillr.mini.JointStrike 2.0.0 | 4.0 | 11.5% | 3 |
| erdnis.Rover 0.3 | 4.3 | 11.1% | 0 |
| patson.PatsonTestBot 1.0 | 6.4 | 8.3% | 0 |
| mbh.Mbh 0.1 | 7.0 | 7.4% | 0 |
| pac.ABC 2.1 | 7.9 | 6.3% | 0 |
| pbg.R2D2 1.0 | 8.8 | 5.4% | 0 |
| pedersen.Moron 2.0 | 10.0 | 1.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.4 | 99.4 | 34 / 35 | 6817 |
| 2 | 1 | 74.3 | 98.7 | 34 / 35 | 6744 |
| 3 | 1 | 73.5 | 98.7 | 33 / 35 | 6148 |
| 4 | 1 | 73.7 | 99.0 | 33 / 35 | 6226 |
| 5 | 1 | 73.9 | 98.4 | 33 / 35 | 6267 |
| 6 | 1 | 72.7 | 94.9 | 30 / 35 | 6054 |
| 7 | 1 | 74.3 | 99.7 | 34 / 35 | 6627 |
| 8 | 1 | 74.2 | 99.4 | 34 / 35 | 6546 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| davidalves.net.DuelistMiniMelee 1.2 | 156 | 98% |
| krillr.mini.JointStrike 2.0.0 | 36 | 100% |
| erdnis.Rover 0.3 | 27 | 100% |
| mld.Infinity 2.2 | 26 | 100% |
| patson.PatsonTestBot 1.0 | 10 | 100% |
| pac.ABC 2.1 | 8 | 100% |
| mbh.Mbh 0.1 | 3 | 100% |
| pbg.R2D2 1.0 | 2 | 100% |

Hadur died in 16 of 280 rounds, at a mean tick of 853. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| davidalves.net.DuelistMiniMelee 1.2 | 6 | 38% | 71 |
| krillr.mini.JointStrike 2.0.0 | 5 | 31% | 40 |
| erdnis.Rover 0.3 | 3 | 19% | 38 |
| mld.Infinity 2.2 | 1 | 6% | 35 |
| patson.PatsonTestBot 1.0 | 1 | 6% | 23 |
| mbh.Mbh 0.1 | 0 | 0% | 27 |
| pbg.R2D2 1.0 | 0 | 0% | 17 |
| pac.ABC 2.1 | 0 | 0% | 17 |

Posture (Hadur's M records, 264 rounds): 165960 melee ticks, 58025 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 66 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 66 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 54976 sent, 48338 reached their opponent, 10501 virtual hits (21.7% of those reached).

## Melee bench: F20

hadur117.Hadur 3.27pe against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 317 over 8 battles (39.6 per battle, most in one battle 45). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.1 | 95.7 | 226 / 280 | 1.39 | 22.4% | 53025 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27pe | 1.0 | 22.4% | 226 |
| trm.Wrekt 1.1.6.f | 2.0 | 15.4% | 28 |
| fwb.Nine 1.0.1 | 3.4 | 11.3% | 9 |
| nz.jdc.nano.GridFu 1.0 | 4.3 | 10.3% | 2 |
| catcat20.Rabbit 0.001 | 4.6 | 10.1% | 14 |
| m3thos.mini.Eva01 0.5.5 | 5.8 | 8.7% | 1 |
| bayen.nut.Squirrel 1.615 | 7.6 | 6.6% | 0 |
| djdjdj.NanoSkunk10 1.0 | 8.1 | 6.0% | 0 |
| ntc.ControlledChaos 1.1.4 | 8.4 | 5.5% | 0 |
| sample.MyFirstJuniorRobot 1.0 | 9.9 | 3.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.1 | 95.9 | 28 / 35 | 6547 |
| 2 | 1 | 72.5 | 93.0 | 27 / 35 | 6560 |
| 3 | 1 | 73.6 | 96.5 | 28 / 35 | 6880 |
| 4 | 1 | 72.9 | 96.2 | 31 / 35 | 6230 |
| 5 | 1 | 72.4 | 95.6 | 26 / 35 | 6356 |
| 6 | 1 | 73.7 | 96.5 | 30 / 35 | 6968 |
| 7 | 1 | 73.0 | 95.6 | 28 / 35 | 6689 |
| 8 | 1 | 73.5 | 96.5 | 28 / 35 | 6795 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| trm.Wrekt 1.1.6.f | 141 | 88% |
| fwb.Nine 1.0.1 | 47 | 100% |
| catcat20.Rabbit 0.001 | 39 | 85% |
| nz.jdc.nano.GridFu 1.0 | 10 | 90% |
| m3thos.mini.Eva01 0.5.5 | 10 | 90% |
| bayen.nut.Squirrel 1.615 | 2 | 100% |
| sample.MyFirstJuniorRobot 1.0 | 1 | 100% |
| djdjdj.NanoSkunk10 1.0 | 1 | 100% |

Hadur died in 54 of 280 rounds, at a mean tick of 1004. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| trm.Wrekt 1.1.6.f | 28 | 52% | 124 |
| catcat20.Rabbit 0.001 | 13 | 24% | 63 |
| fwb.Nine 1.0.1 | 6 | 11% | 25 |
| nz.jdc.nano.GridFu 1.0 | 2 | 4% | 28 |
| m3thos.mini.Eva01 0.5.5 | 2 | 4% | 18 |
| bayen.nut.Squirrel 1.615 | 1 | 2% | 10 |
| ntc.ControlledChaos 1.1.4 | 1 | 2% | 3 |
| djdjdj.NanoSkunk10 1.0 | 1 | 2% | 3 |
| sample.MyFirstJuniorRobot 1.0 | 0 | 0% | 5 |

Posture (Hadur's M records, 265 rounds): 217084 melee ticks, 80417 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 40 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 40 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 66505 sent, 59844 reached their opponent, 12269 virtual hits (20.5% of those reached).

## Melee bench: F21

hadur117.Hadur 3.27pe against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 286 over 8 battles (35.8 per battle, most in one battle 46). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.6 | 94.6 | 217 / 280 | 1.48 | 21.8% | 50480 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27pe | 1.0 | 21.8% | 217 |
| eem.EvBot v4.6.16 | 2.0 | 15.6% | 41 |
| dummy.mini.Scimitar 1.01 | 3.0 | 13.9% | 10 |
| cf.RiO.RiOx 4.2.1 | 4.0 | 11.6% | 5 |
| eld.Hmm 1.0 | 5.1 | 8.3% | 8 |
| oa.weak.BotherBot 0.1 | 6.1 | 7.1% | 0 |
| el.JumpShoot 0.2 | 7.8 | 6.1% | 0 |
| fire219.CatBot 1.0 | 8.0 | 5.8% | 0 |
| PSW.Relentless 0.1 | 8.3 | 5.5% | 0 |
| arthord.MannyPacquiao Beta | 9.8 | 4.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.0 | 93.7 | 26 / 35 | 6038 |
| 2 | 1 | 73.1 | 95.9 | 28 / 35 | 6503 |
| 3 | 1 | 73.2 | 95.6 | 30 / 35 | 6499 |
| 4 | 1 | 73.3 | 97.1 | 29 / 35 | 6534 |
| 5 | 1 | 72.3 | 93.0 | 26 / 35 | 6378 |
| 6 | 1 | 70.7 | 91.7 | 24 / 35 | 5535 |
| 7 | 1 | 73.4 | 96.2 | 27 / 35 | 6781 |
| 8 | 1 | 72.6 | 94.0 | 27 / 35 | 6212 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.EvBot v4.6.16 | 169 | 87% |
| dummy.mini.Scimitar 1.01 | 33 | 88% |
| cf.RiO.RiOx 4.2.1 | 30 | 93% |
| eld.Hmm 1.0 | 13 | 77% |
| oa.weak.BotherBot 0.1 | 2 | 100% |
| el.JumpShoot 0.2 | 1 | 100% |

Hadur died in 64 of 280 rounds, at a mean tick of 1229. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.EvBot v4.6.16 | 32 | 50% | 145 |
| dummy.mini.Scimitar 1.01 | 13 | 20% | 50 |
| cf.RiO.RiOx 4.2.1 | 9 | 14% | 38 |
| eld.Hmm 1.0 | 4 | 6% | 25 |
| PSW.Relentless 0.1 | 4 | 6% | 4 |
| oa.weak.BotherBot 0.1 | 1 | 2% | 5 |
| el.JumpShoot 0.2 | 1 | 2% | 4 |
| arthord.MannyPacquiao Beta | 0 | 0% | 5 |
| fire219.CatBot 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 267 rounds): 228061 melee ticks, 133191 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 64 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 64 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 66098 sent, 59495 reached their opponent, 9528 virtual hits (16.0% of those reached).

## Melee bench: F22

hadur117.Hadur 3.27pe against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 345 over 8 battles (43.1 per battle, most in one battle 53). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.1 | 89.3 | 154 / 280 | 1.85 | 20.7% | 36072 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27pe | 1.0 | 20.7% | 154 |
| pe.SandboxDT 2.71m | 2.3 | 16.9% | 68 |
| kvk.HebusLeTroll 0.35 | 3.0 | 15.3% | 38 |
| jlm.javaDisturbance 0.59 | 3.8 | 13.4% | 15 |
| bigpete.Stewie 1.0 | 5.0 | 10.9% | 3 |
| yk.JahRoslav 1.1 | 6.6 | 6.4% | 0 |
| gg.Squaraus 0.6 | 7.0 | 6.0% | 0 |
| tad.Dalek98 0.98 | 7.6 | 5.7% | 1 |
| pbg.NinjaX 1.2 | 8.8 | 4.6% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.6 | 91.4 | 25 / 35 | 4778 |
| 2 | 1 | 69.6 | 90.7 | 20 / 35 | 4627 |
| 3 | 1 | 68.5 | 88.6 | 19 / 35 | 4200 |
| 4 | 1 | 70.0 | 91.8 | 21 / 35 | 4648 |
| 5 | 1 | 67.0 | 85.0 | 15 / 35 | 4186 |
| 6 | 1 | 70.5 | 92.1 | 21 / 35 | 4770 |
| 7 | 1 | 68.7 | 88.2 | 18 / 35 | 4533 |
| 8 | 1 | 68.2 | 86.8 | 15 / 35 | 4330 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| pe.SandboxDT 2.71m | 73 | 55% |
| jlm.javaDisturbance 0.59 | 62 | 85% |
| kvk.HebusLeTroll 0.35 | 60 | 67% |
| bigpete.Stewie 1.0 | 16 | 100% |
| yk.JahRoslav 1.1 | 3 | 100% |
| pbg.NinjaX 1.2 | 2 | 50% |
| tad.Dalek98 0.98 | 1 | 100% |

Hadur died in 126 of 280 rounds, at a mean tick of 958. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pe.SandboxDT 2.71m | 54 | 43% | 96 |
| kvk.HebusLeTroll 0.35 | 38 | 30% | 72 |
| jlm.javaDisturbance 0.59 | 21 | 17% | 73 |
| bigpete.Stewie 1.0 | 7 | 6% | 25 |
| pbg.NinjaX 1.2 | 2 | 2% | 3 |
| tad.Dalek98 0.98 | 2 | 2% | 3 |
| yk.JahRoslav 1.1 | 1 | 1% | 4 |
| gg.Squaraus 0.6 | 1 | 1% | 2 |

Posture (Hadur's M records, 266 rounds): 201320 melee ticks, 75972 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 39 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 39 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 59808 sent, 53736 reached their opponent, 6870 virtual hits (12.8% of those reached).

## Melee bench: F23

hadur117.Hadur 3.27pe against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 300 over 8 battles (37.5 per battle, most in one battle 43). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.8 | 95.8 | 230 / 280 | 1.38 | 22.4% | 53457 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27pe | 1.0 | 22.4% | 230 |
| pe.SandboxLump 1.52 | 2.0 | 16.5% | 32 |
| cre.Karolos 0.32 | 3.0 | 13.6% | 11 |
| stelo.AreaTargetingBot 1.1 | 4.4 | 9.9% | 1 |
| stelo.RamTrackSurfer 1.2 | 5.0 | 9.2% | 5 |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 5.9 | 8.5% | 1 |
| cw.megas.Blade 0.8 | 6.9 | 8.2% | 0 |
| sample.Walls 1.0 | 7.9 | 7.4% | 0 |
| cli.WasteOfAmmo 1.0 | 9.1 | 2.5% | 0 |
| rrh.Iwillfindyou 2.0 | 9.9 | 1.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.3 | 96.5 | 31 / 35 | 7145 |
| 2 | 1 | 73.4 | 95.2 | 26 / 35 | 6490 |
| 3 | 1 | 72.3 | 92.1 | 25 / 35 | 6273 |
| 4 | 1 | 74.5 | 97.5 | 31 / 35 | 7008 |
| 5 | 1 | 74.0 | 97.8 | 30 / 35 | 6405 |
| 6 | 1 | 74.3 | 96.2 | 28 / 35 | 7014 |
| 7 | 1 | 74.1 | 96.2 | 30 / 35 | 6857 |
| 8 | 1 | 73.2 | 94.6 | 29 / 35 | 6265 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| pe.SandboxLump 1.52 | 147 | 90% |
| cre.Karolos 0.32 | 63 | 94% |
| stelo.RamTrackSurfer 1.2 | 17 | 88% |
| stelo.AreaTargetingBot 1.1 | 10 | 100% |
| cw.megas.Blade 0.8 | 5 | 100% |
| sample.Walls 1.0 | 4 | 100% |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 3 | 100% |
| rrh.Iwillfindyou 2.0 | 1 | 100% |

Hadur died in 50 of 280 rounds, at a mean tick of 776. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pe.SandboxLump 1.52 | 22 | 44% | 127 |
| cre.Karolos 0.32 | 16 | 32% | 77 |
| stelo.RamTrackSurfer 1.2 | 4 | 8% | 29 |
| stelo.AreaTargetingBot 1.1 | 4 | 8% | 18 |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 3 | 6% | 10 |
| cw.megas.Blade 0.8 | 1 | 2% | 9 |
| sample.Walls 1.0 | 0 | 0% | 8 |

Posture (Hadur's M records, 264 rounds): 157803 melee ticks, 71348 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 68 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 68 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 48823 sent, 42257 reached their opponent, 11911 virtual hits (28.2% of those reached).

## Melee bench: F24

hadur117.Hadur 3.27pe against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 346 over 8 battles (43.3 per battle, most in one battle 50). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.0 | 83.6 | 141 / 280 | 2.48 | 17.6% | 34893 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27pe | 1.0 | 17.6% | 141 |
| rz.GlowBlowMelee 1.4 | 2.8 | 13.7% | 34 |
| florent.XSeries.X2 0.12 | 3.1 | 13.4% | 33 |
| davidalves.Phoenix 0.54 | 3.8 | 12.5% | 43 |
| pedersen.Ugluk 1.1.1 | 4.4 | 11.8% | 18 |
| oog.melee.Corsair 1.0 | 6.0 | 9.4% | 6 |
| stelo.SoJNanoMelee 1.1 | 7.4 | 6.3% | 4 |
| lunchie.Lunchbox 0.93 | 8.1 | 5.8% | 0 |
| as.FrankTheTank 1.3 | 9.0 | 5.1% | 1 |
| evd.X1 0.01 | 9.5 | 4.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 66.9 | 84.8 | 17 / 35 | 4267 |
| 2 | 1 | 69.1 | 88.6 | 20 / 35 | 4893 |
| 3 | 1 | 68.9 | 88.3 | 20 / 35 | 4714 |
| 4 | 1 | 64.3 | 75.6 | 15 / 35 | 3881 |
| 5 | 1 | 65.4 | 79.7 | 15 / 35 | 4067 |
| 6 | 1 | 68.0 | 85.7 | 18 / 35 | 4661 |
| 7 | 1 | 66.9 | 84.4 | 18 / 35 | 4129 |
| 8 | 1 | 66.7 | 81.9 | 18 / 35 | 4281 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rz.GlowBlowMelee 1.4 | 63 | 78% |
| davidalves.Phoenix 0.54 | 47 | 62% |
| florent.XSeries.X2 0.12 | 38 | 74% |
| pedersen.Ugluk 1.1.1 | 28 | 75% |
| oog.melee.Corsair 1.0 | 9 | 89% |
| as.FrankTheTank 1.3 | 3 | 100% |
| stelo.SoJNanoMelee 1.1 | 3 | 67% |
| lunchie.Lunchbox 0.93 | 1 | 100% |

Hadur died in 139 of 280 rounds, at a mean tick of 741. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| florent.XSeries.X2 0.12 | 35 | 25% | 64 |
| davidalves.Phoenix 0.54 | 32 | 23% | 61 |
| rz.GlowBlowMelee 1.4 | 26 | 19% | 72 |
| pedersen.Ugluk 1.1.1 | 24 | 17% | 39 |
| oog.melee.Corsair 1.0 | 9 | 6% | 24 |
| stelo.SoJNanoMelee 1.1 | 7 | 5% | 7 |
| as.FrankTheTank 1.3 | 3 | 2% | 9 |
| evd.X1 0.01 | 3 | 2% | 3 |
| lunchie.Lunchbox 0.93 | 0 | 0% | 1 |

Posture (Hadur's M records, 268 rounds): 177623 melee ticks, 72322 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 88 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (268 rounds): longest scan gap while four or more were alive 88 ticks (268 rounds over 8); rounds whose longest gap at any count was over 8: 268; robots dropped as dead without a death event: 0.

Targeting waves (268 rounds): 58141 sent, 51146 reached their opponent, 8712 virtual hits (17.0% of those reached).

## Melee bench: F25

hadur117.Hadur 3.27pe against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 391 over 8 battles (48.9 per battle, most in one battle 61). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.0 | 88.5 | 193 / 280 | 2.04 | 19.2% | 34728 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27pe | 1.0 | 19.2% | 193 |
| voidious.mini.BrokenSword 2.0.3 | 2.5 | 13.3% | 11 |
| voidious.micro.BlitzBat 1.05 | 2.9 | 13.0% | 23 |
| jdw.Hurricane 1.4 | 4.0 | 11.4% | 22 |
| gre.svman4.Morfeas 1.4.1 | 5.4 | 9.8% | 12 |
| ds.Oo 2.2 | 5.5 | 9.3% | 14 |
| adt.Ar2 1.1 | 7.8 | 6.8% | 1 |
| awesomeness.Elite 1.0 | 7.9 | 6.8% | 2 |
| gjr.Cephalosporin 0.1 | 8.1 | 6.2% | 3 |
| amk.ChumbaMini 0.2 | 10.0 | 4.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.7 | 87.9 | 26 / 35 | 4211 |
| 2 | 1 | 69.7 | 89.5 | 24 / 35 | 4540 |
| 3 | 1 | 69.9 | 91.1 | 24 / 35 | 4361 |
| 4 | 1 | 67.9 | 85.4 | 22 / 35 | 4357 |
| 5 | 1 | 68.3 | 86.3 | 25 / 35 | 4145 |
| 6 | 1 | 69.2 | 90.8 | 23 / 35 | 4173 |
| 7 | 1 | 68.4 | 85.1 | 23 / 35 | 4364 |
| 8 | 1 | 70.0 | 91.7 | 26 / 35 | 4577 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| voidious.mini.BrokenSword 2.0.3 | 70 | 97% |
| jdw.Hurricane 1.4 | 40 | 83% |
| voidious.micro.BlitzBat 1.05 | 40 | 88% |
| ds.Oo 2.2 | 32 | 88% |
| gre.svman4.Morfeas 1.4.1 | 19 | 79% |
| adt.Ar2 1.1 | 6 | 100% |
| gjr.Cephalosporin 0.1 | 4 | 100% |
| awesomeness.Elite 1.0 | 2 | 100% |
| amk.ChumbaMini 0.2 | 1 | 100% |

Hadur died in 87 of 280 rounds, at a mean tick of 649. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| voidious.micro.BlitzBat 1.05 | 22 | 25% | 52 |
| jdw.Hurricane 1.4 | 20 | 23% | 44 |
| voidious.mini.BrokenSword 2.0.3 | 14 | 16% | 60 |
| ds.Oo 2.2 | 10 | 11% | 44 |
| gre.svman4.Morfeas 1.4.1 | 8 | 9% | 34 |
| adt.Ar2 1.1 | 5 | 6% | 15 |
| awesomeness.Elite 1.0 | 4 | 5% | 9 |
| gjr.Cephalosporin 0.1 | 2 | 2% | 15 |
| amk.ChumbaMini 0.2 | 2 | 2% | 5 |

Posture (Hadur's M records, 265 rounds): 167471 melee ticks, 45095 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 40 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 40 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 57901 sent, 51143 reached their opponent, 7873 virtual hits (15.4% of those reached).

## Melee bench: F26

hadur117.Hadur 3.27pe against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 385 over 8 battles (48.1 per battle, most in one battle 57). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.6 | 93.7 | 194 / 280 | 1.57 | 21.5% | 54411 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27pe | 1.0 | 21.5% | 194 |
| ak.Fermat 2.0 | 2.0 | 14.8% | 48 |
| lrem.Spectre 0.4.4 | 3.5 | 12.4% | 12 |
| shu.nitro.LENIN .T34 | 3.6 | 12.1% | 19 |
| js.PinBall 1.6 | 4.9 | 10.5% | 2 |
| jaybot.adv.bots.JayBot 2.0 | 6.1 | 8.9% | 4 |
| gh.mini.GrubbmOne 1.0 | 6.9 | 7.9% | 0 |
| fullsail.LaxativeTeaTwo 1.0 | 8.0 | 6.8% | 1 |
| sample.SpinBot 1.0 | 9.0 | 3.8% | 0 |
| logiblocs.SittingDroid 1.0 | 10.0 | 1.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.3 | 95.9 | 25 / 35 | 7042 |
| 2 | 1 | 72.1 | 91.1 | 24 / 35 | 6762 |
| 3 | 1 | 72.6 | 94.3 | 26 / 35 | 6519 |
| 4 | 1 | 72.8 | 94.6 | 25 / 35 | 6805 |
| 5 | 1 | 72.4 | 94.6 | 23 / 35 | 6663 |
| 6 | 1 | 71.2 | 90.5 | 20 / 35 | 6491 |
| 7 | 1 | 73.4 | 95.9 | 26 / 35 | 7106 |
| 8 | 1 | 72.7 | 92.7 | 25 / 35 | 7023 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| ak.Fermat 2.0 | 95 | 75% |
| lrem.Spectre 0.4.4 | 58 | 91% |
| shu.nitro.LENIN .T34 | 50 | 82% |
| js.PinBall 1.6 | 16 | 100% |
| jaybot.adv.bots.JayBot 2.0 | 11 | 73% |
| fullsail.LaxativeTeaTwo 1.0 | 5 | 80% |
| gh.mini.GrubbmOne 1.0 | 1 | 100% |

Hadur died in 86 of 280 rounds, at a mean tick of 984. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| ak.Fermat 2.0 | 41 | 48% | 103 |
| shu.nitro.LENIN .T34 | 23 | 27% | 69 |
| lrem.Spectre 0.4.4 | 11 | 13% | 60 |
| jaybot.adv.bots.JayBot 2.0 | 5 | 6% | 12 |
| js.PinBall 1.6 | 4 | 5% | 20 |
| fullsail.LaxativeTeaTwo 1.0 | 1 | 1% | 10 |
| gh.mini.GrubbmOne 1.0 | 1 | 1% | 5 |
| sample.SpinBot 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 265 rounds): 208817 melee ticks, 66642 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 57 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 57 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 65836 sent, 59041 reached their opponent, 13242 virtual hits (22.4% of those reached).

## Melee bench: F27

hadur117.Hadur 3.27pe against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 326 over 8 battles (40.8 per battle, most in one battle 58). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.1 | 80.8 | 188 / 280 | 2.73 | 18.9% | 44667 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27pe | 1.1 | 18.9% | 188 |
| mk.Alpha 0.2.1 | 2.1 | 14.0% | 52 |
| EH.Eagle 1.0.6 | 2.9 | 11.5% | 8 |
| sheldor.melee.nano.TestMelee 0.1 | 4.8 | 9.6% | 9 |
| wee.Gem 1.8.4 | 5.1 | 9.6% | 19 |
| techdude.kombat.FlamingKombat 1.5 | 6.5 | 8.6% | 1 |
| throxbot.ThroxBot 0.1 | 6.6 | 8.4% | 1 |
| joe.ADinosaur 1.0 | 7.0 | 8.6% | 1 |
| caimano.Furia_Ceca 0.22 | 9.0 | 6.4% | 1 |
| cs.Grudge 1.0 | 9.9 | 4.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.2 | 92.1 | 29 / 35 | 5804 |
| 2 | 1 | 71.8 | 96.5 | 32 / 35 | 5679 |
| 3 | 1 | 65.1 | 68.9 | 16 / 35 | 5453 |
| 4 | 1 | 71.1 | 89.8 | 26 / 35 | 6130 |
| 5 | 2 | 62.8 | 62.5 | 16 / 35 | 4996 |
| 6 | 1 | 72.1 | 97.5 | 32 / 35 | 5581 |
| 7 | 1 | 65.3 | 69.5 | 19 / 35 | 5474 |
| 8 | 1 | 65.6 | 69.2 | 18 / 35 | 5550 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| mk.Alpha 0.2.1 | 99 | 93% |
| EH.Eagle 1.0.6 | 57 | 98% |
| throxbot.ThroxBot 0.1 | 17 | 100% |
| sheldor.melee.nano.TestMelee 0.1 | 13 | 77% |
| wee.Gem 1.8.4 | 5 | 80% |
| techdude.kombat.FlamingKombat 1.5 | 5 | 100% |
| caimano.Furia_Ceca 0.22 | 3 | 100% |

Hadur died in 92 of 280 rounds, at a mean tick of 459. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| cs.Grudge 1.0 | 26 | 28% | 29 |
| mk.Alpha 0.2.1 | 18 | 20% | 85 |
| EH.Eagle 1.0.6 | 13 | 14% | 56 |
| joe.ADinosaur 1.0 | 10 | 11% | 15 |
| wee.Gem 1.8.4 | 8 | 9% | 19 |
| sheldor.melee.nano.TestMelee 0.1 | 7 | 8% | 32 |
| caimano.Furia_Ceca 0.22 | 6 | 7% | 14 |
| techdude.kombat.FlamingKombat 1.5 | 3 | 3% | 16 |
| throxbot.ThroxBot 0.1 | 1 | 1% | 14 |

Posture (Hadur's M records, 264 rounds): 151467 melee ticks, 43511 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 63 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 63 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 50366 sent, 43916 reached their opponent, 11088 virtual hits (25.2% of those reached).

## Melee bench: F28

hadur117.Hadur 3.27pe against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 316 over 8 battles (39.5 per battle, most in one battle 47). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.3 | 89.0 | 185 / 280 | 1.99 | 18.7% | 33210 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27pe | 1.0 | 18.7% | 185 |
| kid.test.NightFox .2 | 2.0 | 14.8% | 42 |
| uji.Antique 1.0 | 3.1 | 12.8% | 26 |
| pfvicm.Sobieski 7.2.3b | 4.3 | 10.8% | 5 |
| qohnil.blot.BlotBot 3.61 | 4.8 | 9.9% | 13 |
| ahr.ice.Ice 1.0.2 | 6.1 | 8.2% | 5 |
| amk.ChumbaWumba 0.3 | 6.8 | 7.6% | 1 |
| matt.advanced.Katana 1.0 | 8.4 | 6.4% | 2 |
| stelo.Lifestealer 1.0 | 9.3 | 5.4% | 0 |
| stelo.PianistNano 1.2 | 9.4 | 5.3% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.1 | 85.4 | 24 / 35 | 4144 |
| 2 | 1 | 69.7 | 91.7 | 29 / 35 | 4516 |
| 3 | 1 | 67.4 | 86.3 | 22 / 35 | 3881 |
| 4 | 1 | 66.3 | 85.1 | 17 / 35 | 3755 |
| 5 | 1 | 68.3 | 89.8 | 23 / 35 | 4068 |
| 6 | 1 | 68.4 | 90.8 | 21 / 35 | 4227 |
| 7 | 1 | 68.5 | 89.5 | 21 / 35 | 4420 |
| 8 | 1 | 69.7 | 93.3 | 28 / 35 | 4199 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kid.test.NightFox .2 | 92 | 87% |
| uji.Antique 1.0 | 73 | 97% |
| qohnil.blot.BlotBot 3.61 | 19 | 68% |
| pfvicm.Sobieski 7.2.3b | 8 | 100% |
| amk.ChumbaWumba 0.3 | 8 | 88% |
| ahr.ice.Ice 1.0.2 | 6 | 83% |
| matt.advanced.Katana 1.0 | 1 | 100% |

Hadur died in 96 of 280 rounds, at a mean tick of 649. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kid.test.NightFox .2 | 29 | 30% | 63 |
| uji.Antique 1.0 | 21 | 22% | 85 |
| pfvicm.Sobieski 7.2.3b | 18 | 19% | 36 |
| amk.ChumbaWumba 0.3 | 10 | 10% | 16 |
| qohnil.blot.BlotBot 3.61 | 9 | 9% | 29 |
| ahr.ice.Ice 1.0.2 | 6 | 6% | 29 |
| matt.advanced.Katana 1.0 | 1 | 1% | 8 |
| stelo.PianistNano 1.2 | 1 | 1% | 7 |
| stelo.Lifestealer 1.0 | 1 | 1% | 2 |

Posture (Hadur's M records, 265 rounds): 169104 melee ticks, 46278 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 113 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 113 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 56536 sent, 49714 reached their opponent, 6418 virtual hits (12.9% of those reached).

## Melee bench: F29

hadur117.Hadur 3.27pe against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 341 over 8 battles (42.6 per battle, most in one battle 58). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.0 | 88.8 | 162 / 280 | 2.01 | 19.5% | 39655 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27pe | 1.0 | 19.5% | 162 |
| zyx.mega.YersiniaPestis 3.1 | 2.1 | 15.2% | 58 |
| deewiant.Anomaly 0.2 | 2.9 | 14.4% | 43 |
| myl.micro.Troodon 1.10 | 4.3 | 11.6% | 5 |
| jok.PheonixM 0.1.2 | 4.8 | 10.5% | 5 |
| ph.melee.ArcherME 0.3 | 6.1 | 8.2% | 3 |
| fullsail.TimbotNoPrediction 1.0 | 7.0 | 6.4% | 0 |
| DBall.Anarchy 0.1 | 8.3 | 5.2% | 4 |
| ap.Frederick 1.1 | 9.0 | 4.8% | 0 |
| jangs.ns51 1.0 | 9.6 | 4.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.3 | 91.4 | 17 / 35 | 5031 |
| 2 | 1 | 71.3 | 93.0 | 24 / 35 | 5449 |
| 3 | 1 | 69.2 | 86.0 | 21 / 35 | 4716 |
| 4 | 1 | 69.3 | 85.4 | 17 / 35 | 5210 |
| 5 | 1 | 69.6 | 88.6 | 19 / 35 | 4586 |
| 6 | 1 | 71.1 | 92.1 | 24 / 35 | 5132 |
| 7 | 1 | 69.2 | 85.7 | 20 / 35 | 4757 |
| 8 | 1 | 69.6 | 87.9 | 20 / 35 | 4774 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| deewiant.Anomaly 0.2 | 78 | 78% |
| zyx.mega.YersiniaPestis 3.1 | 71 | 66% |
| myl.micro.Troodon 1.10 | 32 | 97% |
| jok.PheonixM 0.1.2 | 16 | 88% |
| ph.melee.ArcherME 0.3 | 4 | 75% |
| DBall.Anarchy 0.1 | 4 | 75% |
| jangs.ns51 1.0 | 2 | 100% |
| ap.Frederick 1.1 | 1 | 100% |

Hadur died in 119 of 280 rounds, at a mean tick of 968. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| deewiant.Anomaly 0.2 | 46 | 39% | 103 |
| zyx.mega.YersiniaPestis 3.1 | 45 | 38% | 99 |
| myl.micro.Troodon 1.10 | 12 | 10% | 28 |
| ph.melee.ArcherME 0.3 | 6 | 5% | 13 |
| jok.PheonixM 0.1.2 | 5 | 4% | 20 |
| fullsail.TimbotNoPrediction 1.0 | 3 | 3% | 5 |
| DBall.Anarchy 0.1 | 1 | 1% | 7 |
| jangs.ns51 1.0 | 1 | 1% | 3 |

Posture (Hadur's M records, 265 rounds): 216934 melee ticks, 99477 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 41 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 41 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 69404 sent, 62752 reached their opponent, 9038 virtual hits (14.4% of those reached).

## Melee bench: F30

hadur117.Hadur 3.27pe against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 294 over 8 battles (36.8 per battle, most in one battle 45). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.9 | 80.8 | 115 / 280 | 2.54 | 19.2% | 37582 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27pe | 1.0 | 19.2% | 115 |
| stelo.PastFuture 2.3.2 | 2.8 | 15.1% | 31 |
| darkcanuck.B26354 1.06 | 2.8 | 15.7% | 71 |
| oog.melee.Capulet 1.2 | 3.5 | 14.0% | 38 |
| intruder.PrairieWolf 2.61 | 5.3 | 10.0% | 13 |
| tripphippy.Alice 1.1 | 6.5 | 8.5% | 7 |
| ntc.Opposite 1.5 | 6.9 | 7.8% | 1 |
| fowl3628800.LightningBolt 2.6.0 | 7.4 | 6.7% | 4 |
| GarmBox.Anger 1.0 | 9.0 | 3.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 66.2 | 79.6 | 13 / 35 | 4540 |
| 2 | 1 | 67.7 | 83.6 | 15 / 35 | 4831 |
| 3 | 1 | 67.8 | 83.6 | 14 / 35 | 5049 |
| 4 | 1 | 67.8 | 82.1 | 17 / 35 | 4650 |
| 5 | 1 | 67.1 | 79.6 | 15 / 35 | 4824 |
| 6 | 1 | 65.5 | 77.9 | 14 / 35 | 4438 |
| 7 | 1 | 66.9 | 80.0 | 12 / 35 | 4722 |
| 8 | 1 | 66.5 | 80.0 | 15 / 35 | 4528 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| darkcanuck.B26354 1.06 | 60 | 62% |
| stelo.PastFuture 2.3.2 | 37 | 65% |
| oog.melee.Capulet 1.2 | 33 | 79% |
| intruder.PrairieWolf 2.61 | 21 | 86% |
| tripphippy.Alice 1.1 | 9 | 78% |
| fowl3628800.LightningBolt 2.6.0 | 3 | 100% |

Hadur died in 165 of 280 rounds, at a mean tick of 897. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| darkcanuck.B26354 1.06 | 61 | 37% | 96 |
| stelo.PastFuture 2.3.2 | 45 | 27% | 69 |
| oog.melee.Capulet 1.2 | 27 | 16% | 60 |
| tripphippy.Alice 1.1 | 11 | 7% | 15 |
| intruder.PrairieWolf 2.61 | 9 | 5% | 24 |
| fowl3628800.LightningBolt 2.6.0 | 7 | 4% | 8 |
| ntc.Opposite 1.5 | 4 | 2% | 6 |
| GarmBox.Anger 1.0 | 1 | 1% | 2 |

Posture (Hadur's M records, 267 rounds): 208747 melee ticks, 59392 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 71 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 71 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 60708 sent, 54684 reached their opponent, 9368 virtual hits (17.1% of those reached).

## Melee bench: F31

hadur117.Hadur 3.27pe against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 367 over 8 battles (45.9 per battle, most in one battle 51). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 65.7 | 80.4 | 101 / 280 | 2.76 | 16.6% | 32421 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| abc.Shadow 3.84i | 1.3 | 17.8% | 115 |
| hadur117.Hadur 3.27pe | 1.8 | 16.6% | 101 |
| gh.mini.Griezel 0.2 | 3.0 | 13.4% | 51 |
| d414.nano.Quantum 1.0.0 | 4.3 | 11.1% | 8 |
| spinnercat.micro.Tyger 0.1 | 4.8 | 10.3% | 4 |
| gh.nano.Grofvuil 0.2 | 6.1 | 8.7% | 1 |
| timmit.nano.TimDog 0.33 | 6.9 | 7.0% | 2 |
| Gecko.ultimateGeckoBot 1.0 | 9.0 | 5.1% | 0 |
| tlp.ThreeLeggedPig 1 | 9.0 | 4.9% | 0 |
| fm.mammillarias 1.3 | 9.0 | 5.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 67.5 | 83.8 | 16 / 35 | 4386 |
| 2 | 1 | 68.0 | 85.4 | 16 / 35 | 4494 |
| 3 | 2 | 66.0 | 81.6 | 13 / 35 | 4299 |
| 4 | 2 | 64.3 | 76.5 | 14 / 35 | 3814 |
| 5 | 2 | 63.4 | 75.2 | 10 / 35 | 3677 |
| 6 | 2 | 65.9 | 81.3 | 11 / 35 | 4027 |
| 7 | 2 | 66.7 | 83.5 | 14 / 35 | 4002 |
| 8 | 2 | 63.6 | 76.2 | 7 / 35 | 3722 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| abc.Shadow 3.84i | 73 | 62% |
| gh.mini.Griezel 0.2 | 50 | 64% |
| d414.nano.Quantum 1.0.0 | 14 | 93% |
| spinnercat.micro.Tyger 0.1 | 7 | 86% |
| timmit.nano.TimDog 0.33 | 2 | 100% |
| gh.nano.Grofvuil 0.2 | 1 | 100% |
| Gecko.ultimateGeckoBot 1.0 | 1 | 100% |
| tlp.ThreeLeggedPig 1 | 1 | 100% |

Hadur died in 179 of 280 rounds, at a mean tick of 838. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| abc.Shadow 3.84i | 74 | 41% | 111 |
| gh.mini.Griezel 0.2 | 43 | 24% | 81 |
| d414.nano.Quantum 1.0.0 | 24 | 13% | 30 |
| spinnercat.micro.Tyger 0.1 | 22 | 12% | 28 |
| timmit.nano.TimDog 0.33 | 7 | 4% | 13 |
| Gecko.ultimateGeckoBot 1.0 | 4 | 2% | 6 |
| gh.nano.Grofvuil 0.2 | 2 | 1% | 8 |
| fm.mammillarias 1.3 | 2 | 1% | 2 |
| tlp.ThreeLeggedPig 1 | 1 | 1% | 1 |

Posture (Hadur's M records, 265 rounds): 200086 melee ticks, 54517 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 80 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 80 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 63547 sent, 56642 reached their opponent, 8622 virtual hits (15.2% of those reached).

## Melee bench: F32

hadur117.Hadur 3.27pe against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 394 over 8 battles (49.3 per battle, most in one battle 59). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.4 | 91.7 | 200 / 280 | 1.75 | 19.6% | 39197 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27pe | 1.0 | 19.6% | 200 |
| kawigi.sbf.FloodHT 0.9.2 | 2.0 | 14.7% | 40 |
| apc.botM 3.0 | 3.0 | 12.0% | 26 |
| lxx.ConceptA 0.8 | 4.5 | 10.2% | 3 |
| vjik.UnViolation 1.1 | 5.1 | 9.5% | 3 |
| bayen.UbaMicro 1.4 | 5.5 | 8.8% | 2 |
| panzer.Panzer 0.2 | 7.1 | 7.4% | 1 |
| yk.JahMicro 1.0 | 7.9 | 6.8% | 2 |
| conscience.Electron 1.3g | 9.0 | 6.2% | 1 |
| donjezza.Jezza 1.0 | 9.9 | 4.8% | 2 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.7 | 96.2 | 31 / 35 | 4749 |
| 2 | 1 | 68.6 | 88.3 | 23 / 35 | 4863 |
| 3 | 1 | 69.7 | 90.5 | 25 / 35 | 5168 |
| 4 | 1 | 69.4 | 93.3 | 25 / 35 | 4839 |
| 5 | 1 | 69.5 | 90.5 | 25 / 35 | 4965 |
| 6 | 1 | 69.4 | 91.1 | 24 / 35 | 4934 |
| 7 | 1 | 67.7 | 88.3 | 20 / 35 | 4586 |
| 8 | 1 | 70.4 | 95.6 | 27 / 35 | 5093 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kawigi.sbf.FloodHT 0.9.2 | 126 | 84% |
| apc.botM 3.0 | 50 | 86% |
| lxx.ConceptA 0.8 | 19 | 84% |
| yk.JahMicro 1.0 | 11 | 100% |
| vjik.UnViolation 1.1 | 11 | 91% |
| bayen.UbaMicro 1.4 | 7 | 86% |
| donjezza.Jezza 1.0 | 5 | 100% |
| panzer.Panzer 0.2 | 3 | 67% |
| conscience.Electron 1.3g | 1 | 100% |

Hadur died in 80 of 280 rounds, at a mean tick of 684. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kawigi.sbf.FloodHT 0.9.2 | 30 | 38% | 125 |
| lxx.ConceptA 0.8 | 17 | 21% | 36 |
| apc.botM 3.0 | 13 | 16% | 57 |
| bayen.UbaMicro 1.4 | 8 | 10% | 12 |
| conscience.Electron 1.3g | 4 | 5% | 11 |
| donjezza.Jezza 1.0 | 3 | 4% | 6 |
| panzer.Panzer 0.2 | 3 | 4% | 4 |
| vjik.UnViolation 1.1 | 2 | 3% | 20 |
| yk.JahMicro 1.0 | 0 | 0% | 8 |

Posture (Hadur's M records, 265 rounds): 161598 melee ticks, 78262 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 47 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 47 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 1.

Targeting waves (265 rounds): 54498 sent, 47616 reached their opponent, 7993 virtual hits (16.8% of those reached).

## Melee bench: F33

hadur117.Hadur 3.27pe against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 412 over 8 battles (51.5 per battle, most in one battle 57). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.0 | 86.3 | 146 / 280 | 2.24 | 18.9% | 39562 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27pe | 1.0 | 18.9% | 146 |
| maribo.Quester 0.3 | 2.1 | 15.5% | 42 |
| sheldor.melee.nano.NaturalScience 1.2.1 | 3.0 | 13.3% | 37 |
| gre.svman4.Leonidas 1.3.2 | 4.4 | 11.1% | 21 |
| labg.Cataclysm 2.05 | 4.5 | 10.9% | 25 |
| baal.nano.N 1.42 | 6.1 | 9.0% | 0 |
| kinsen.melee.Angsaichmophobia 1.8c | 6.9 | 8.4% | 8 |
| sanja.First 0.1 | 8.5 | 4.9% | 1 |
| zyx.micro.Ant 1.1 | 8.5 | 4.8% | 0 |
| com.blogspot.malinkody.DestrobotMalin 1.0 | 10.0 | 3.2% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.1 | 88.9 | 21 / 35 | 5111 |
| 2 | 1 | 70.4 | 90.2 | 19 / 35 | 5393 |
| 3 | 1 | 67.3 | 82.2 | 15 / 35 | 4602 |
| 4 | 1 | 70.8 | 90.2 | 22 / 35 | 5307 |
| 5 | 1 | 68.6 | 84.8 | 18 / 35 | 4845 |
| 6 | 1 | 68.4 | 84.4 | 17 / 35 | 4771 |
| 7 | 1 | 68.0 | 85.4 | 16 / 35 | 4622 |
| 8 | 1 | 68.7 | 84.1 | 18 / 35 | 4911 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| maribo.Quester 0.3 | 69 | 80% |
| sheldor.melee.nano.NaturalScience 1.2.1 | 45 | 73% |
| gre.svman4.Leonidas 1.3.2 | 31 | 90% |
| labg.Cataclysm 2.05 | 21 | 71% |
| kinsen.melee.Angsaichmophobia 1.8c | 9 | 44% |
| baal.nano.N 1.42 | 8 | 100% |
| sanja.First 0.1 | 2 | 50% |
| zyx.micro.Ant 1.1 | 1 | 100% |

Hadur died in 135 of 280 rounds, at a mean tick of 941. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| maribo.Quester 0.3 | 44 | 33% | 105 |
| gre.svman4.Leonidas 1.3.2 | 27 | 20% | 46 |
| sheldor.melee.nano.NaturalScience 1.2.1 | 26 | 19% | 53 |
| labg.Cataclysm 2.05 | 16 | 12% | 35 |
| kinsen.melee.Angsaichmophobia 1.8c | 14 | 10% | 18 |
| baal.nano.N 1.42 | 3 | 2% | 13 |
| sanja.First 0.1 | 2 | 1% | 4 |
| zyx.micro.Ant 1.1 | 1 | 1% | 3 |
| com.blogspot.malinkody.DestrobotMalin 1.0 | 1 | 1% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 266 rounds): 223205 melee ticks, 61915 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 113 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 113 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 69982 sent, 63270 reached their opponent, 8654 virtual hits (13.7% of those reached).

## Melee bench: F34

hadur117.Hadur 3.27pe against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 312 over 8 battles (39.0 per battle, most in one battle 47). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.8 | 90.1 | 162 / 280 | 1.89 | 19.8% | 45312 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27pe | 1.0 | 19.8% | 162 |
| kid.Gladiator .7.2 | 2.3 | 16.4% | 43 |
| stelo.Spread 0.9 | 2.8 | 15.7% | 59 |
| jcs.Seth 1.8 | 4.6 | 10.4% | 9 |
| tcf.Reach 3 | 4.8 | 10.6% | 5 |
| cli.Dancer 1.1 | 5.8 | 9.4% | 2 |
| ratosh.Wesco 1.4 | 6.9 | 7.1% | 1 |
| amk.Punbot.Punbot 0.01 | 8.1 | 4.5% | 0 |
| sample.VelociRobot 1.0 | 8.9 | 3.5% | 0 |
| sample.RamFire 1.0 | 10.0 | 2.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.6 | 96.8 | 28 / 35 | 6412 |
| 2 | 1 | 70.3 | 90.2 | 20 / 35 | 5191 |
| 3 | 1 | 70.6 | 90.2 | 18 / 35 | 5509 |
| 4 | 1 | 71.3 | 90.2 | 21 / 35 | 6012 |
| 5 | 1 | 71.9 | 90.8 | 24 / 35 | 6128 |
| 6 | 1 | 69.5 | 87.6 | 17 / 35 | 5280 |
| 7 | 1 | 69.9 | 88.6 | 19 / 35 | 5335 |
| 8 | 1 | 69.3 | 86.7 | 15 / 35 | 5445 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kid.Gladiator .7.2 | 96 | 79% |
| stelo.Spread 0.9 | 85 | 72% |
| jcs.Seth 1.8 | 15 | 73% |
| tcf.Reach 3 | 7 | 100% |
| cli.Dancer 1.1 | 6 | 67% |
| ratosh.Wesco 1.4 | 3 | 67% |
| amk.Punbot.Punbot 0.01 | 1 | 100% |

Hadur died in 119 of 280 rounds, at a mean tick of 1006. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kid.Gladiator .7.2 | 55 | 46% | 119 |
| stelo.Spread 0.9 | 37 | 31% | 101 |
| jcs.Seth 1.8 | 10 | 8% | 24 |
| tcf.Reach 3 | 6 | 5% | 16 |
| ratosh.Wesco 1.4 | 5 | 4% | 8 |
| cli.Dancer 1.1 | 4 | 3% | 10 |
| amk.Punbot.Punbot 0.01 | 1 | 1% | 1 |
| sample.VelociRobot 1.0 | 0 | 0% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 266 rounds): 217104 melee ticks, 120624 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 57 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 57 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 66609 sent, 59947 reached their opponent, 9367 virtual hits (15.6% of those reached).

## Melee bench: F35

hadur117.Hadur 3.27pe against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 284 over 8 battles (35.5 per battle, most in one battle 46). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 65.8 | 82.0 | 86 / 280 | 2.62 | 16.5% | 32593 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| cz.libors.Ogi v1 | 1.0 | 18.7% | 157 |
| hadur117.Hadur 3.27pe | 2.0 | 16.5% | 86 |
| dmh.robocode.robot.BlackDeath 9.2 | 3.9 | 12.4% | 14 |
| gh.mini.Gruwel 0.9 | 3.9 | 12.3% | 20 |
| rz.HawkOnFire 0.1 | 4.3 | 11.4% | 4 |
| wit.Chuliath 1.0 | 6.1 | 7.4% | 0 |
| amk.ShizzleStiX.ShizzleStiX 0.6 | 7.0 | 6.5% | 0 |
| myl.nano.KomoriNinja 1.1 | 8.0 | 5.6% | 0 |
| dans.Cinnamon 1.2 | 9.1 | 4.9% | 0 |
| stelo.MyAgileRobot 0.2 | 9.8 | 4.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 64.4 | 78.4 | 12 / 35 | 3806 |
| 2 | 2 | 66.7 | 84.1 | 10 / 35 | 4378 |
| 3 | 2 | 66.6 | 85.1 | 10 / 35 | 4131 |
| 4 | 2 | 64.7 | 78.1 | 10 / 35 | 3963 |
| 5 | 2 | 65.7 | 83.5 | 10 / 35 | 3813 |
| 6 | 2 | 65.4 | 80.3 | 9 / 35 | 4028 |
| 7 | 2 | 66.1 | 81.3 | 13 / 35 | 4326 |
| 8 | 2 | 67.0 | 85.1 | 12 / 35 | 4148 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| cz.libors.Ogi v1 | 117 | 39% |
| gh.mini.Gruwel 0.9 | 25 | 68% |
| dmh.robocode.robot.BlackDeath 9.2 | 17 | 59% |
| rz.HawkOnFire 0.1 | 11 | 82% |
| wit.Chuliath 1.0 | 3 | 100% |
| dans.Cinnamon 1.2 | 1 | 100% |

Hadur died in 195 of 280 rounds, at a mean tick of 997. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| cz.libors.Ogi v1 | 91 | 47% | 136 |
| dmh.robocode.robot.BlackDeath 9.2 | 39 | 20% | 49 |
| gh.mini.Gruwel 0.9 | 25 | 13% | 40 |
| rz.HawkOnFire 0.1 | 23 | 12% | 34 |
| amk.ShizzleStiX.ShizzleStiX 0.6 | 7 | 4% | 8 |
| wit.Chuliath 1.0 | 6 | 3% | 9 |
| myl.nano.KomoriNinja 1.1 | 2 | 1% | 2 |
| dans.Cinnamon 1.2 | 1 | 1% | 2 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 266 rounds): 183992 melee ticks, 108665 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 38 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 38 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 57355 sent, 50459 reached their opponent, 7317 virtual hits (14.5% of those reached).

## Melee bench: F36

hadur117.Hadur 3.27pe against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 452 over 8 battles (56.5 per battle, most in one battle 71). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.8 | 93.5 | 227 / 280 | 1.59 | 21.4% | 45680 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27pe | 1.0 | 21.4% | 227 |
| alpha.RainingFire 1.0 | 2.3 | 12.4% | 15 |
| bzdp.Pansy 2.1 | 3.1 | 12.0% | 9 |
| bvh.micro.Freya 0.3 | 4.6 | 10.3% | 9 |
| mz.Cork 0.1 | 5.0 | 10.6% | 8 |
| m3thos.Eva02 0.7.1 | 5.5 | 9.9% | 7 |
| bvh.mini.Fenrir 0.39 | 6.5 | 9.1% | 4 |
| squidM.TentalceMeleeNano 1.1 | 8.3 | 5.8% | 0 |
| dl.BetterWalls 1.0 | 8.8 | 5.4% | 0 |
| sample.MyFirstRobot 1.0 | 10.0 | 3.3% | 3 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.8 | 92.7 | 29 / 35 | 5714 |
| 2 | 1 | 71.1 | 93.0 | 26 / 35 | 5309 |
| 3 | 1 | 71.0 | 92.4 | 27 / 35 | 5453 |
| 4 | 1 | 72.1 | 92.7 | 29 / 35 | 5846 |
| 5 | 1 | 72.2 | 94.0 | 29 / 35 | 6124 |
| 6 | 1 | 71.8 | 94.3 | 28 / 35 | 5670 |
| 7 | 1 | 71.5 | 92.7 | 29 / 35 | 5731 |
| 8 | 1 | 72.6 | 95.9 | 30 / 35 | 5833 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| bzdp.Pansy 2.1 | 65 | 95% |
| alpha.RainingFire 1.0 | 59 | 90% |
| bvh.micro.Freya 0.3 | 44 | 93% |
| mz.Cork 0.1 | 38 | 100% |
| m3thos.Eva02 0.7.1 | 17 | 94% |
| bvh.mini.Fenrir 0.39 | 11 | 100% |
| sample.MyFirstRobot 1.0 | 2 | 100% |
| dl.BetterWalls 1.0 | 2 | 100% |
| squidM.TentalceMeleeNano 1.1 | 1 | 100% |

Hadur died in 54 of 280 rounds, at a mean tick of 746. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| alpha.RainingFire 1.0 | 15 | 28% | 68 |
| mz.Cork 0.1 | 7 | 13% | 53 |
| bvh.micro.Freya 0.3 | 7 | 13% | 47 |
| bvh.mini.Fenrir 0.39 | 7 | 13% | 13 |
| m3thos.Eva02 0.7.1 | 6 | 11% | 32 |
| bzdp.Pansy 2.1 | 5 | 9% | 53 |
| dl.BetterWalls 1.0 | 3 | 6% | 7 |
| squidM.TentalceMeleeNano 1.1 | 3 | 6% | 5 |
| sample.MyFirstRobot 1.0 | 0 | 0% | 2 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 266 rounds): 182970 melee ticks, 66701 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 57 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 57 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 1.

Targeting waves (266 rounds): 62864 sent, 56289 reached their opponent, 10971 virtual hits (19.5% of those reached).

## Melee bench: F37

hadur117.Hadur 3.27pe against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 426 over 8 battles (53.3 per battle, most in one battle 56). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.1 | 89.3 | 212 / 280 | 1.96 | 19.8% | 47533 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27pe | 1.0 | 19.8% | 212 |
| com.syncleus.robocode.Dreadnaught 0.1 | 2.4 | 10.9% | 7 |
| EBBU.Sim2 1.02 | 4.4 | 9.6% | 7 |
| germ.TheMind .2 | 4.5 | 9.5% | 9 |
| agrach.Dalek 1.0 | 5.1 | 9.0% | 6 |
| stelo.UntouchableNano 1.3 | 6.1 | 8.8% | 12 |
| mn.nano.perceptual.Impact 1.3.0 | 7.1 | 8.5% | 4 |
| mb.Beast 0.1 | 7.1 | 8.3% | 10 |
| lmk.ACPFinal 0.1 | 8.0 | 8.1% | 6 |
| skm.Ryubot 1.0 | 9.3 | 7.3% | 7 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.5 | 90.8 | 30 / 35 | 5780 |
| 2 | 1 | 69.1 | 89.2 | 26 / 35 | 5981 |
| 3 | 1 | 69.7 | 93.0 | 28 / 35 | 5823 |
| 4 | 1 | 68.8 | 88.3 | 24 / 35 | 5902 |
| 5 | 1 | 68.7 | 89.2 | 26 / 35 | 5622 |
| 6 | 1 | 69.3 | 89.5 | 26 / 35 | 6144 |
| 7 | 1 | 69.4 | 89.5 | 27 / 35 | 6244 |
| 8 | 1 | 68.2 | 84.8 | 25 / 35 | 6037 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| stelo.UntouchableNano 1.3 | 39 | 82% |
| com.syncleus.robocode.Dreadnaught 0.1 | 35 | 97% |
| mb.Beast 0.1 | 30 | 100% |
| germ.TheMind .2 | 28 | 93% |
| lmk.ACPFinal 0.1 | 28 | 96% |
| EBBU.Sim2 1.02 | 24 | 100% |
| agrach.Dalek 1.0 | 23 | 96% |
| skm.Ryubot 1.0 | 16 | 94% |
| mn.nano.perceptual.Impact 1.3.0 | 3 | 67% |

Hadur died in 70 of 280 rounds, at a mean tick of 461. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| mn.nano.perceptual.Impact 1.3.0 | 18 | 26% | 25 |
| com.syncleus.robocode.Dreadnaught 0.1 | 12 | 17% | 53 |
| stelo.UntouchableNano 1.3 | 11 | 16% | 40 |
| mb.Beast 0.1 | 7 | 10% | 29 |
| lmk.ACPFinal 0.1 | 6 | 9% | 29 |
| EBBU.Sim2 1.02 | 5 | 7% | 39 |
| agrach.Dalek 1.0 | 5 | 7% | 33 |
| germ.TheMind .2 | 4 | 6% | 19 |
| skm.Ryubot 1.0 | 2 | 3% | 5 |

Posture (Hadur's M records, 264 rounds): 126294 melee ticks, 34636 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 98 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 98 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 41882 sent, 35702 reached their opponent, 9481 virtual hits (26.6% of those reached).

## Melee bench: F38

hadur117.Hadur 3.27pe against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 375 over 8 battles (46.9 per battle, most in one battle 54). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.7 | 86.2 | 163 / 280 | 2.24 | 18.7% | 39973 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27pe | 1.1 | 18.7% | 163 |
| justin.Mallais 14.0 | 2.0 | 15.8% | 74 |
| bvh.mini.Freya 0.55 | 3.1 | 12.5% | 11 |
| bts.mega.Gnarly 1.4 | 4.0 | 11.3% | 23 |
| cs.Wren 1.0 | 4.9 | 10.0% | 4 |
| kdf.KoulDestroyer 1.0 | 5.9 | 9.2% | 4 |
| davidalves.net.DuelistNanoMelee 1.01 | 7.0 | 7.9% | 1 |
| kawigi.spare.SpareParts 0.7.6nosnd | 8.0 | 6.6% | 0 |
| matt.UnderDark3 2.4.34 | 9.4 | 4.3% | 0 |
| bzdp.BoxCar 2.0 | 9.6 | 3.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 67.9 | 84.4 | 19 / 35 | 5115 |
| 2 | 1 | 68.3 | 85.4 | 22 / 35 | 4818 |
| 3 | 1 | 69.2 | 88.9 | 20 / 35 | 4990 |
| 4 | 1 | 69.9 | 90.5 | 22 / 35 | 5077 |
| 5 | 2 | 67.5 | 81.3 | 17 / 35 | 4987 |
| 6 | 1 | 68.2 | 83.8 | 20 / 35 | 4996 |
| 7 | 1 | 68.9 | 87.3 | 20 / 35 | 4802 |
| 8 | 1 | 69.5 | 88.3 | 23 / 35 | 5188 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| justin.Mallais 14.0 | 92 | 80% |
| bts.mega.Gnarly 1.4 | 37 | 68% |
| bvh.mini.Freya 0.55 | 33 | 85% |
| cs.Wren 1.0 | 16 | 100% |
| kdf.KoulDestroyer 1.0 | 15 | 93% |
| davidalves.net.DuelistNanoMelee 1.01 | 3 | 100% |
| kawigi.spare.SpareParts 0.7.6nosnd | 3 | 100% |

Hadur died in 117 of 280 rounds, at a mean tick of 683. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| justin.Mallais 14.0 | 38 | 32% | 103 |
| bvh.mini.Freya 0.55 | 25 | 21% | 48 |
| bts.mega.Gnarly 1.4 | 24 | 21% | 67 |
| cs.Wren 1.0 | 15 | 13% | 32 |
| kdf.KoulDestroyer 1.0 | 8 | 7% | 15 |
| kawigi.spare.SpareParts 0.7.6nosnd | 4 | 3% | 7 |
| davidalves.net.DuelistNanoMelee 1.01 | 2 | 2% | 5 |
| bzdp.BoxCar 2.0 | 1 | 1% | 2 |
| matt.UnderDark3 2.4.34 | 0 | 0% | 1 |

Posture (Hadur's M records, 267 rounds): 173213 melee ticks, 57459 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 41 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 41 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 57537 sent, 50305 reached their opponent, 10247 virtual hits (20.4% of those reached).

## Melee bench: F39

hadur117.Hadur 3.27pe against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 341 over 8 battles (42.6 per battle, most in one battle 57). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.8 | 92.4 | 209 / 280 | 1.61 | 22.6% | 44385 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27pe | 1.0 | 22.6% | 209 |
| bvh.fry.Freya 0.82 | 2.1 | 16.0% | 14 |
| az.Ololobot 0.2.4 | 2.9 | 14.3% | 52 |
| winamp32.micro.MicroMacro 1.0 | 4.6 | 9.4% | 1 |
| apollokidd.ApolloKidd 0.9 | 5.4 | 8.8% | 0 |
| gimp.GimpBot 0.1 | 5.8 | 8.5% | 1 |
| stelo.SoRobotNanoMelee 1.2 | 6.6 | 8.1% | 1 |
| whitesquare.robots.SkynetAdvanced 1.1 | 7.8 | 6.6% | 2 |
| dcs.Eater_of_Worlds 1.1.3-A | 8.9 | 5.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.9 | 92.9 | 26 / 35 | 5524 |
| 2 | 1 | 70.1 | 91.8 | 23 / 35 | 5385 |
| 3 | 1 | 71.8 | 95.7 | 28 / 35 | 5706 |
| 4 | 1 | 72.1 | 96.1 | 30 / 35 | 5692 |
| 5 | 1 | 70.4 | 90.0 | 26 / 35 | 5531 |
| 6 | 1 | 67.7 | 82.5 | 21 / 35 | 5114 |
| 7 | 1 | 70.9 | 93.9 | 27 / 35 | 5397 |
| 8 | 1 | 72.2 | 96.4 | 28 / 35 | 6036 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| az.Ololobot 0.2.4 | 112 | 79% |
| bvh.fry.Freya 0.82 | 97 | 92% |
| winamp32.micro.MicroMacro 1.0 | 10 | 90% |
| stelo.SoRobotNanoMelee 1.2 | 9 | 100% |
| gimp.GimpBot 0.1 | 7 | 100% |
| apollokidd.ApolloKidd 0.9 | 4 | 100% |
| whitesquare.robots.SkynetAdvanced 1.1 | 2 | 100% |
| dcs.Eater_of_Worlds 1.1.3-A | 1 | 100% |

Hadur died in 71 of 280 rounds, at a mean tick of 926. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| az.Ololobot 0.2.4 | 30 | 42% | 122 |
| bvh.fry.Freya 0.82 | 25 | 35% | 83 |
| gimp.GimpBot 0.1 | 4 | 6% | 17 |
| stelo.SoRobotNanoMelee 1.2 | 4 | 6% | 11 |
| whitesquare.robots.SkynetAdvanced 1.1 | 4 | 6% | 8 |
| winamp32.micro.MicroMacro 1.0 | 2 | 3% | 21 |
| apollokidd.ApolloKidd 0.9 | 1 | 1% | 11 |
| dcs.Eater_of_Worlds 1.1.3-A | 1 | 1% | 4 |

Posture (Hadur's M records, 265 rounds): 201397 melee ticks, 111396 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 50 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 48 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 58694 sent, 52601 reached their opponent, 8912 virtual hits (16.9% of those reached).

## Melee bench: F40

hadur117.Hadur 3.27pe against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 387 over 8 battles (48.4 per battle, most in one battle 59). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.8 | 89.6 | 179 / 280 | 1.93 | 20.3% | 44807 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27pe | 1.0 | 20.3% | 179 |
| kawigi.mini.Coriantumr 1.1 | 2.0 | 15.0% | 52 |
| kano.gamma.KanoGamma 1.8 | 3.0 | 12.8% | 28 |
| mz.AntiGrav 1.0 | 4.5 | 10.9% | 7 |
| Polkwane.SmashMelee 1.0 | 4.6 | 10.5% | 6 |
| stelo.Randomness 1.0 | 6.3 | 8.6% | 5 |
| alpha.BlackIce 1.0 | 6.6 | 8.6% | 2 |
| amk.superstrike.SuperStrike 0.3 | 8.0 | 6.4% | 0 |
| testantiswapgun.AntiSwap 1.0 | 9.1 | 3.7% | 0 |
| sample.Corners 1.0 | 9.9 | 3.1% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.5 | 90.5 | 24 / 35 | 6015 |
| 2 | 1 | 72.2 | 92.4 | 24 / 35 | 5993 |
| 3 | 1 | 71.1 | 89.2 | 22 / 35 | 5711 |
| 4 | 1 | 68.0 | 82.5 | 17 / 35 | 5001 |
| 5 | 1 | 69.6 | 85.1 | 19 / 35 | 5408 |
| 6 | 1 | 71.1 | 92.1 | 25 / 35 | 5296 |
| 7 | 1 | 71.0 | 92.7 | 24 / 35 | 5727 |
| 8 | 1 | 71.7 | 92.7 | 24 / 35 | 5656 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kawigi.mini.Coriantumr 1.1 | 88 | 76% |
| kano.gamma.KanoGamma 1.8 | 52 | 85% |
| mz.AntiGrav 1.0 | 33 | 94% |
| Polkwane.SmashMelee 1.0 | 24 | 100% |
| stelo.Randomness 1.0 | 8 | 88% |
| alpha.BlackIce 1.0 | 4 | 100% |
| amk.superstrike.SuperStrike 0.3 | 2 | 100% |
| sample.Corners 1.0 | 1 | 0% |

Hadur died in 101 of 280 rounds, at a mean tick of 824. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kawigi.mini.Coriantumr 1.1 | 42 | 42% | 91 |
| kano.gamma.KanoGamma 1.8 | 19 | 19% | 78 |
| mz.AntiGrav 1.0 | 11 | 11% | 34 |
| Polkwane.SmashMelee 1.0 | 10 | 10% | 25 |
| stelo.Randomness 1.0 | 9 | 9% | 20 |
| alpha.BlackIce 1.0 | 7 | 7% | 18 |
| amk.superstrike.SuperStrike 0.3 | 2 | 2% | 7 |
| sample.Corners 1.0 | 1 | 1% | 2 |
| testantiswapgun.AntiSwap 1.0 | 0 | 0% | 3 |

Posture (Hadur's M records, 265 rounds): 194707 melee ticks, 55575 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 111 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 111 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 2.

Targeting waves (265 rounds): 62847 sent, 55804 reached their opponent, 10718 virtual hits (19.2% of those reached).

## Melee bench: F41

hadur117.Hadur 3.27pe against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 269 over 8 battles (33.6 per battle, most in one battle 40). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.4 | 88.9 | 165 / 280 | 2.00 | 19.0% | 38061 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27pe | 1.0 | 19.0% | 165 |
| eem.EvBotNG v12.8 | 2.0 | 15.7% | 72 |
| ary.Swarm 1.1 | 3.4 | 12.9% | 11 |
| lessonz.robocode.Oz 0.5.0 | 3.8 | 12.6% | 15 |
| simonton.nano.MeleeSeed 1.8 | 4.9 | 10.6% | 16 |
| shrub.Silver v048 | 6.0 | 9.0% | 0 |
| zyx.nano.Ant 1.1 | 7.0 | 7.6% | 0 |
| stelo.Mirror 1.1 | 8.1 | 5.6% | 1 |
| jsal.Jsalbot 1.0 | 8.9 | 5.0% | 0 |
| acogdev.alpha 0.2 | 10.0 | 2.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.2 | 90.8 | 22 / 35 | 5215 |
| 2 | 1 | 68.7 | 85.7 | 16 / 35 | 4844 |
| 3 | 1 | 69.2 | 89.2 | 20 / 35 | 4688 |
| 4 | 1 | 70.5 | 92.1 | 23 / 35 | 4872 |
| 5 | 1 | 68.6 | 88.3 | 19 / 35 | 4409 |
| 6 | 1 | 70.4 | 92.1 | 23 / 35 | 5001 |
| 7 | 1 | 68.5 | 86.0 | 20 / 35 | 4386 |
| 8 | 1 | 69.0 | 87.3 | 22 / 35 | 4646 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.EvBotNG v12.8 | 100 | 68% |
| lessonz.robocode.Oz 0.5.0 | 50 | 88% |
| ary.Swarm 1.1 | 38 | 87% |
| simonton.nano.MeleeSeed 1.8 | 15 | 87% |
| shrub.Silver v048 | 6 | 100% |
| zyx.nano.Ant 1.1 | 1 | 100% |

Hadur died in 115 of 280 rounds, at a mean tick of 935. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.EvBotNG v12.8 | 49 | 43% | 124 |
| lessonz.robocode.Oz 0.5.0 | 25 | 22% | 55 |
| ary.Swarm 1.1 | 18 | 16% | 48 |
| simonton.nano.MeleeSeed 1.8 | 14 | 12% | 30 |
| shrub.Silver v048 | 7 | 6% | 16 |
| stelo.Mirror 1.1 | 1 | 1% | 3 |
| jsal.Jsalbot 1.0 | 1 | 1% | 1 |
| zyx.nano.Ant 1.1 | 0 | 0% | 2 |

Posture (Hadur's M records, 265 rounds): 197797 melee ticks, 81167 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 66 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 66 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 64160 sent, 57261 reached their opponent, 8257 virtual hits (14.4% of those reached).

## Melee bench: F42

hadur117.Hadur 3.27pe against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 344 over 8 battles (43.0 per battle, most in one battle 55). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.4 | 92.4 | 196 / 280 | 1.68 | 20.8% | 49125 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27pe | 1.0 | 20.8% | 196 |
| wompi.Wallaby 5.1 | 2.1 | 15.2% | 37 |
| maribo.mini.MiniQuester 0.1 | 3.3 | 14.0% | 21 |
| ara.Shera 0.88 | 3.6 | 13.3% | 26 |
| amz.NanoClone 1.41 | 5.0 | 8.2% | 0 |
| maribo.IotaCT 1.1 | 6.6 | 6.4% | 0 |
| stelo.MirrorMicro 1.0 | 7.0 | 6.2% | 0 |
| dsw.StaticD 1.0 | 7.6 | 6.1% | 1 |
| mme.NikeEnhanced 2.0 | 9.1 | 5.2% | 0 |
| de.simpleworks.robocode.bots.swiBot 1.1 | 9.6 | 4.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.9 | 88.6 | 20 / 35 | 5799 |
| 2 | 1 | 72.2 | 94.6 | 27 / 35 | 6415 |
| 3 | 1 | 69.8 | 89.2 | 21 / 35 | 5458 |
| 4 | 1 | 70.5 | 90.5 | 20 / 35 | 5970 |
| 5 | 1 | 71.7 | 91.7 | 25 / 35 | 6256 |
| 6 | 1 | 72.3 | 94.6 | 27 / 35 | 6320 |
| 7 | 1 | 73.0 | 95.2 | 28 / 35 | 6853 |
| 8 | 1 | 72.1 | 94.9 | 28 / 35 | 6054 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| wompi.Wallaby 5.1 | 114 | 92% |
| maribo.mini.MiniQuester 0.1 | 59 | 93% |
| ara.Shera 0.88 | 40 | 75% |
| dsw.StaticD 1.0 | 3 | 100% |
| maribo.IotaCT 1.1 | 1 | 100% |
| amz.NanoClone 1.41 | 1 | 100% |
| stelo.MirrorMicro 1.0 | 1 | 100% |

Hadur died in 85 of 280 rounds, at a mean tick of 951. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| ara.Shera 0.88 | 31 | 36% | 71 |
| wompi.Wallaby 5.1 | 27 | 32% | 110 |
| maribo.mini.MiniQuester 0.1 | 19 | 22% | 73 |
| dsw.StaticD 1.0 | 3 | 4% | 9 |
| amz.NanoClone 1.41 | 2 | 2% | 6 |
| mme.NikeEnhanced 2.0 | 2 | 2% | 5 |
| stelo.MirrorMicro 1.0 | 0 | 0% | 3 |
| maribo.IotaCT 1.1 | 0 | 0% | 2 |
| de.simpleworks.robocode.bots.swiBot 1.1 | 0 | 0% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 265 rounds): 217842 melee ticks, 64084 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 35 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 35 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 66788 sent, 60143 reached their opponent, 11122 virtual hits (18.5% of those reached).

## Melee bench: F43

hadur117.Hadur 3.27pe against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 293 over 8 battles (36.6 per battle, most in one battle 45). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.7 | 79.7 | 78 / 280 | 2.83 | 16.4% | 34688 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| jk.melee.Neuromancer 7.12 | 1.0 | 20.3% | 173 |
| hadur117.Hadur 3.27pe | 2.0 | 16.4% | 78 |
| brainfade.melee.Dusk 0.44 | 3.0 | 13.1% | 18 |
| dummy.micro.Sparrow 2.5 | 4.4 | 10.9% | 8 |
| wcsv.melee.EngineerMelee 0.1 | 4.9 | 10.4% | 2 |
| Krabb.akim2.Akim2 1.1b | 5.9 | 9.4% | 0 |
| jab.DiamondStealer 5 | 7.4 | 7.6% | 0 |
| mz.NanoGod 2.02 | 7.5 | 7.5% | 2 |
| cvt.Firsty 1.0 | 9.0 | 4.0% | 0 |
| sample.SittingDuck 1.0 | 10.0 | 0.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 65.3 | 76.2 | 6 / 35 | 4016 |
| 2 | 2 | 66.5 | 79.4 | 12 / 35 | 4312 |
| 3 | 2 | 67.4 | 82.2 | 9 / 35 | 4243 |
| 4 | 2 | 68.0 | 82.2 | 10 / 35 | 4622 |
| 5 | 2 | 67.7 | 80.3 | 12 / 35 | 4756 |
| 6 | 2 | 65.6 | 75.9 | 10 / 35 | 4126 |
| 7 | 2 | 67.4 | 82.5 | 9 / 35 | 4529 |
| 8 | 2 | 66.1 | 79.0 | 10 / 35 | 4084 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| jk.melee.Neuromancer 7.12 | 99 | 41% |
| brainfade.melee.Dusk 0.44 | 21 | 86% |
| dummy.micro.Sparrow 2.5 | 12 | 83% |
| wcsv.melee.EngineerMelee 0.1 | 5 | 100% |
| Krabb.akim2.Akim2 1.1b | 3 | 100% |
| mz.NanoGod 2.02 | 1 | 100% |

Hadur died in 203 of 280 rounds, at a mean tick of 1227. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| jk.melee.Neuromancer 7.12 | 119 | 59% | 161 |
| brainfade.melee.Dusk 0.44 | 30 | 15% | 49 |
| dummy.micro.Sparrow 2.5 | 19 | 9% | 30 |
| wcsv.melee.EngineerMelee 0.1 | 14 | 7% | 18 |
| jab.DiamondStealer 5 | 8 | 4% | 8 |
| mz.NanoGod 2.02 | 7 | 3% | 7 |
| Krabb.akim2.Akim2 1.1b | 5 | 2% | 7 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 268 rounds): 202215 melee ticks, 180814 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 56 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (268 rounds): longest scan gap while four or more were alive 56 ticks (268 rounds over 8); rounds whose longest gap at any count was over 8: 268; robots dropped as dead without a death event: 0.

Targeting waves (268 rounds): 63021 sent, 56106 reached their opponent, 8962 virtual hits (16.0% of those reached).

## Melee bench: F44

hadur117.Hadur 3.27pe against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 364 over 8 battles (45.5 per battle, most in one battle 63). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.5 | 92.4 | 196 / 280 | 1.68 | 21.0% | 47423 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27pe | 1.0 | 21.0% | 196 |
| stelo.Liblix 0.3.1 | 2.3 | 15.2% | 48 |
| tzu.TheArtOfWar 1.2 | 2.8 | 14.2% | 24 |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 4.5 | 9.5% | 3 |
| jwirde.Gort 2.0 | 4.9 | 9.7% | 5 |
| disan.Chair 2.2.0 | 6.0 | 7.8% | 3 |
| wompi.Quokka 1.6 | 7.3 | 6.8% | 1 |
| stf.PanzerGeneral 0.1 | 7.4 | 6.9% | 1 |
| amk.jointstrike.JointStrike 0.2 | 9.4 | 4.7% | 0 |
| sample.Crazy 1.0 | 9.6 | 4.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.1 | 90.2 | 23 / 35 | 6032 |
| 2 | 1 | 69.1 | 86.0 | 16 / 35 | 5478 |
| 3 | 1 | 71.7 | 94.3 | 23 / 35 | 5974 |
| 4 | 1 | 70.7 | 92.1 | 24 / 35 | 5312 |
| 5 | 1 | 72.7 | 94.9 | 29 / 35 | 6250 |
| 6 | 1 | 71.6 | 89.8 | 26 / 35 | 6076 |
| 7 | 1 | 73.3 | 96.8 | 29 / 35 | 6504 |
| 8 | 1 | 71.8 | 95.2 | 26 / 35 | 5797 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| stelo.Liblix 0.3.1 | 107 | 83% |
| tzu.TheArtOfWar 1.2 | 84 | 88% |
| jwirde.Gort 2.0 | 17 | 94% |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 8 | 75% |
| disan.Chair 2.2.0 | 8 | 75% |
| stf.PanzerGeneral 0.1 | 4 | 75% |
| wompi.Quokka 1.6 | 1 | 100% |
| sample.Crazy 1.0 | 1 | 100% |

Hadur died in 85 of 280 rounds, at a mean tick of 918. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| stelo.Liblix 0.3.1 | 37 | 44% | 123 |
| tzu.TheArtOfWar 1.2 | 23 | 27% | 83 |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 8 | 9% | 14 |
| jwirde.Gort 2.0 | 5 | 6% | 33 |
| disan.Chair 2.2.0 | 5 | 6% | 13 |
| stf.PanzerGeneral 0.1 | 4 | 5% | 8 |
| sample.Crazy 1.0 | 1 | 1% | 2 |
| wompi.Quokka 1.6 | 1 | 1% | 1 |
| amk.jointstrike.JointStrike 0.2 | 0 | 0% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 265 rounds): 200553 melee ticks, 68905 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 56 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 56 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 68373 sent, 61842 reached their opponent, 12047 virtual hits (19.5% of those reached).

## Melee bench: F45

hadur117.Hadur 3.27pe against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 343 over 8 battles (42.9 per battle, most in one battle 59). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.0 | 88.6 | 152 / 280 | 2.03 | 20.1% | 45612 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27pe | 1.0 | 20.1% | 152 |
| jje.BagPuss 1.2 | 2.8 | 12.2% | 7 |
| eem.IWillFireNoBullet v2.8 | 3.0 | 12.3% | 101 |
| myl.nano.Graviton 1.10 | 3.9 | 10.9% | 3 |
| sul.Lunar 1.1 | 4.6 | 10.5% | 13 |
| hvilela.HVilela 0.9 | 6.6 | 8.5% | 0 |
| fm.claire 1.7 | 6.9 | 8.3% | 0 |
| pez.mini.ChironexFleckeri 0.5 | 7.4 | 7.7% | 4 |
| wit.Deep7 2.0 | 9.1 | 5.2% | 1 |
| abud.ThirdRobo 1.0 | 9.8 | 4.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.1 | 87.6 | 16 / 35 | 5461 |
| 2 | 1 | 69.1 | 86.7 | 12 / 35 | 5857 |
| 3 | 1 | 69.4 | 84.1 | 17 / 35 | 6077 |
| 4 | 1 | 70.0 | 88.9 | 19 / 35 | 5440 |
| 5 | 1 | 71.3 | 91.1 | 23 / 35 | 6046 |
| 6 | 1 | 68.9 | 87.6 | 16 / 35 | 5205 |
| 7 | 1 | 69.4 | 88.3 | 20 / 35 | 5294 |
| 8 | 1 | 72.3 | 94.3 | 29 / 35 | 6232 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.IWillFireNoBullet v2.8 | 109 | 50% |
| jje.BagPuss 1.2 | 35 | 94% |
| sul.Lunar 1.1 | 25 | 84% |
| myl.nano.Graviton 1.10 | 25 | 100% |
| pez.mini.ChironexFleckeri 0.5 | 10 | 100% |
| fm.claire 1.7 | 3 | 100% |
| hvilela.HVilela 0.9 | 3 | 100% |
| wit.Deep7 2.0 | 1 | 100% |

Hadur died in 128 of 280 rounds, at a mean tick of 1613. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.IWillFireNoBullet v2.8 | 62 | 48% | 0 |
| jje.BagPuss 1.2 | 21 | 16% | 85 |
| myl.nano.Graviton 1.10 | 12 | 9% | 40 |
| sul.Lunar 1.1 | 11 | 9% | 54 |
| pez.mini.ChironexFleckeri 0.5 | 7 | 5% | 33 |
| fm.claire 1.7 | 5 | 4% | 20 |
| hvilela.HVilela 0.9 | 4 | 3% | 20 |
| wit.Deep7 2.0 | 4 | 3% | 14 |
| abud.ThirdRobo 1.0 | 2 | 2% | 7 |

Posture (Hadur's M records, 262 rounds): 259769 melee ticks, 122207 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 51 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (262 rounds): longest scan gap while four or more were alive 51 ticks (262 rounds over 8); rounds whose longest gap at any count was over 8: 262; robots dropped as dead without a death event: 0.

Targeting waves (262 rounds): 75986 sent, 69438 reached their opponent, 9421 virtual hits (13.6% of those reached).

## Melee bench: F46

hadur117.Hadur 3.27pe against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 308 over 8 battles (38.5 per battle, most in one battle 43). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.7 | 85.3 | 113 / 280 | 2.33 | 17.6% | 37512 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27pe | 1.5 | 17.6% | 113 |
| rsalesc.melee.Medina 0.4.5 | 2.3 | 16.4% | 84 |
| kc.mini.Mirage 0.2 | 2.3 | 16.7% | 71 |
| mz.MicroSheep 1.0 | 4.4 | 10.3% | 1 |
| cx.Princess 1.0 | 4.9 | 9.9% | 10 |
| sadoner.killer 0.2 | 5.9 | 8.9% | 0 |
| arthord.NanoSatanMelee Beta | 6.9 | 7.1% | 1 |
| jeremyreeder.collective.Prophet 5 | 8.1 | 5.6% | 0 |
| kurios.DOSexe .9a | 8.9 | 4.8% | 0 |
| mbro.Detektor3 0.1.1 | 10.0 | 2.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.1 | 86.3 | 15 / 35 | 4669 |
| 2 | 1 | 67.9 | 85.4 | 16 / 35 | 4816 |
| 3 | 2 | 67.2 | 83.8 | 12 / 35 | 4504 |
| 4 | 1 | 67.9 | 86.0 | 14 / 35 | 4796 |
| 5 | 1 | 67.6 | 85.7 | 14 / 35 | 4684 |
| 6 | 2 | 66.6 | 81.6 | 12 / 35 | 4552 |
| 7 | 1 | 69.3 | 88.9 | 19 / 35 | 5186 |
| 8 | 3 | 66.7 | 84.4 | 11 / 35 | 4305 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kc.mini.Mirage 0.2 | 94 | 68% |
| rsalesc.melee.Medina 0.4.5 | 65 | 52% |
| cx.Princess 1.0 | 9 | 67% |
| mz.MicroSheep 1.0 | 6 | 100% |
| sadoner.killer 0.2 | 3 | 100% |

Hadur died in 167 of 280 rounds, at a mean tick of 1004. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kc.mini.Mirage 0.2 | 74 | 44% | 133 |
| rsalesc.melee.Medina 0.4.5 | 61 | 37% | 100 |
| cx.Princess 1.0 | 8 | 5% | 11 |
| sadoner.killer 0.2 | 8 | 5% | 11 |
| arthord.NanoSatanMelee Beta | 8 | 5% | 11 |
| mz.MicroSheep 1.0 | 4 | 2% | 9 |
| kurios.DOSexe .9a | 4 | 2% | 5 |

Posture (Hadur's M records, 266 rounds): 196793 melee ticks, 117146 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 33 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 33 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 1.

Targeting waves (266 rounds): 57420 sent, 50412 reached their opponent, 7230 virtual hits (14.3% of those reached).

