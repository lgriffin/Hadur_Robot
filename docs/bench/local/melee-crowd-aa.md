# Bench suite: melee-census-317.txt

## Melee bench: F01

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 342 over 8 battles (42.8 per battle, most in one battle 48). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.7 | 89.5 | 162 / 280 | 1.95 | 19.2% | 44428 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.1 | 19.2% | 162 |
| voidious.Diamond 1.8.28 | 1.9 | 18.2% | 96 |
| simonton.nano.WeekendObsession_Melee 1.0 | 3.8 | 11.2% | 3 |
| sgp.JollyNinja 3.53 | 4.0 | 11.0% | 13 |
| mz.MicroGodMelee 1 | 5.0 | 10.2% | 3 |
| lorneswork.Predator 1.0 | 5.3 | 10.1% | 5 |
| adt.Ar2 1.0 | 7.1 | 7.5% | 1 |
| kawigi.sbf.FloodSonnet 0.9 | 8.0 | 5.5% | 0 |
| skm.butterfly 1.0 | 8.9 | 4.2% | 0 |
| mym.EdgeStalker 1.0 | 10.0 | 2.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.0 | 93.7 | 21 / 35 | 5845 |
| 2 | 1 | 70.6 | 91.1 | 21 / 35 | 5765 |
| 3 | 1 | 69.8 | 88.9 | 21 / 35 | 5762 |
| 4 | 1 | 71.4 | 92.4 | 26 / 35 | 5940 |
| 5 | 1 | 68.7 | 87.9 | 21 / 35 | 5178 |
| 6 | 1 | 70.4 | 91.7 | 22 / 35 | 5577 |
| 7 | 1 | 69.1 | 89.2 | 17 / 35 | 5265 |
| 8 | 2 | 66.6 | 81.0 | 13 / 35 | 5096 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| voidious.Diamond 1.8.28 | 172 | 67% |
| sgp.JollyNinja 3.53 | 21 | 71% |
| mz.MicroGodMelee 1 | 12 | 92% |
| simonton.nano.WeekendObsession_Melee 1.0 | 11 | 91% |
| lorneswork.Predator 1.0 | 8 | 88% |
| adt.Ar2 1.0 | 3 | 100% |

Hadur died in 122 of 280 rounds, at a mean tick of 1296. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| voidious.Diamond 1.8.28 | 66 | 54% | 187 |
| lorneswork.Predator 1.0 | 19 | 16% | 26 |
| sgp.JollyNinja 3.53 | 14 | 11% | 24 |
| simonton.nano.WeekendObsession_Melee 1.0 | 9 | 7% | 18 |
| mz.MicroGodMelee 1 | 5 | 4% | 17 |
| adt.Ar2 1.0 | 3 | 2% | 4 |
| skm.butterfly 1.0 | 2 | 2% | 2 |
| kawigi.sbf.FloodSonnet 0.9 | 1 | 1% | 2 |
3 death(s) with no robot to name.

Posture (Hadur's M records, 266 rounds): 180776 melee ticks, 339596 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 114 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 114 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 56867 sent, 50257 reached their opponent, 9455 virtual hits (18.8% of those reached).

## Melee bench: F02

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 365 over 8 battles (45.6 per battle, most in one battle 53). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.2 | 89.8 | 175 / 280 | 1.92 | 20.0% | 43601 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 20.0% | 175 |
| pulsar.PulsarMax 0.8.9 | 2.3 | 14.1% | 41 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 2.8 | 13.5% | 24 |
| lrem.micro.SpikeSoldier 0.4 | 4.0 | 11.3% | 5 |
| com.cohesiva.robocode.ManOwaR 1.0 | 5.0 | 9.7% | 11 |
| sch.Simone 0.3d | 6.6 | 7.7% | 8 |
| fnc.bandit.Bandit 5.2.0 | 7.0 | 8.0% | 4 |
| Noran.BitchingElk 0.054 | 7.4 | 7.2% | 9 |
| stelo.PatternRobot 1.0 | 9.1 | 4.9% | 2 |
| fullsail.SweetTea 1.1 | 9.9 | 3.5% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.4 | 88.9 | 22 / 35 | 5640 |
| 2 | 1 | 70.5 | 90.8 | 22 / 35 | 5710 |
| 3 | 1 | 69.4 | 87.9 | 20 / 35 | 5124 |
| 4 | 1 | 68.6 | 85.7 | 20 / 35 | 4835 |
| 5 | 1 | 70.9 | 93.0 | 23 / 35 | 5503 |
| 6 | 1 | 70.0 | 87.9 | 23 / 35 | 5500 |
| 7 | 1 | 71.3 | 92.1 | 25 / 35 | 5592 |
| 8 | 1 | 70.6 | 92.1 | 20 / 35 | 5697 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| pulsar.PulsarMax 0.8.9 | 73 | 71% |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 61 | 87% |
| com.cohesiva.robocode.ManOwaR 1.0 | 27 | 85% |
| Noran.BitchingElk 0.054 | 17 | 76% |
| sch.Simone 0.3d | 16 | 81% |
| lrem.micro.SpikeSoldier 0.4 | 14 | 100% |
| fnc.bandit.Bandit 5.2.0 | 6 | 100% |
| stelo.PatternRobot 1.0 | 1 | 100% |

Hadur died in 106 of 280 rounds, at a mean tick of 974. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pulsar.PulsarMax 0.8.9 | 36 | 34% | 91 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 28 | 26% | 74 |
| sch.Simone 0.3d | 15 | 14% | 27 |
| com.cohesiva.robocode.ManOwaR 1.0 | 10 | 9% | 35 |
| lrem.micro.SpikeSoldier 0.4 | 7 | 7% | 19 |
| Noran.BitchingElk 0.054 | 6 | 6% | 20 |
| stelo.PatternRobot 1.0 | 3 | 3% | 5 |
| fnc.bandit.Bandit 5.2.0 | 1 | 1% | 8 |
| fullsail.SweetTea 1.1 | 0 | 0% | 1 |

Posture (Hadur's M records, 267 rounds): 218766 melee ticks, 69814 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 40 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 40 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 75623 sent, 69194 reached their opponent, 11116 virtual hits (16.1% of those reached).

## Melee bench: F03

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 249 over 8 battles (31.1 per battle, most in one battle 40). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.1 | 94.5 | 244 / 280 | 1.49 | 21.6% | 53993 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 21.6% | 244 |
| radnor.DoctorBob 1.42 | 2.6 | 13.2% | 13 |
| kawigi.nano.Lib 1.0 | 3.1 | 12.9% | 6 |
| vuen.Cake 2.51 | 3.3 | 12.7% | 16 |
| urdos.URDOS 1.3 | 5.0 | 9.3% | 0 |
| adt.Ar1 2.1 | 6.4 | 7.5% | 0 |
| oa.weak.FlyMk1 0.1 | 7.3 | 6.5% | 1 |
| ghent.ArthurPanzergon 1.0.0 | 7.8 | 6.1% | 0 |
| bwbaugh.nano.Tirunculus 0.0.0a | 9.1 | 5.2% | 0 |
| de.simpleworks.robocode.bots.swiBot 1.0 | 9.5 | 5.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.5 | 95.6 | 32 / 35 | 6859 |
| 2 | 1 | 72.2 | 94.9 | 33 / 35 | 6705 |
| 3 | 1 | 71.9 | 94.0 | 30 / 35 | 7003 |
| 4 | 1 | 72.3 | 95.6 | 30 / 35 | 6563 |
| 5 | 1 | 72.0 | 95.2 | 30 / 35 | 6646 |
| 6 | 1 | 71.2 | 92.4 | 30 / 35 | 6262 |
| 7 | 1 | 72.4 | 95.6 | 29 / 35 | 6764 |
| 8 | 1 | 72.3 | 93.0 | 30 / 35 | 7191 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| vuen.Cake 2.51 | 104 | 94% |
| radnor.DoctorBob 1.42 | 78 | 97% |
| kawigi.nano.Lib 1.0 | 56 | 98% |
| adt.Ar1 2.1 | 5 | 100% |
| urdos.URDOS 1.3 | 5 | 100% |
| oa.weak.FlyMk1 0.1 | 4 | 75% |
| ghent.ArthurPanzergon 1.0.0 | 1 | 100% |
| de.simpleworks.robocode.bots.swiBot 1.0 | 1 | 100% |

Hadur died in 36 of 280 rounds, at a mean tick of 600. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| vuen.Cake 2.51 | 9 | 25% | 103 |
| kawigi.nano.Lib 1.0 | 7 | 19% | 57 |
| radnor.DoctorBob 1.42 | 6 | 17% | 68 |
| bwbaugh.nano.Tirunculus 0.0.0a | 6 | 17% | 7 |
| urdos.URDOS 1.3 | 3 | 8% | 8 |
| ghent.ArthurPanzergon 1.0.0 | 3 | 8% | 7 |
| oa.weak.FlyMk1 0.1 | 1 | 3% | 11 |
| adt.Ar1 2.1 | 1 | 3% | 5 |
| de.simpleworks.robocode.bots.swiBot 1.0 | 0 | 0% | 8 |

Posture (Hadur's M records, 264 rounds): 163557 melee ticks, 56956 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 89 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 89 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 1.

Targeting waves (264 rounds): 49235 sent, 42775 reached their opponent, 10502 virtual hits (24.6% of those reached).

## Melee bench: F04

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 260 over 8 battles (32.5 per battle, most in one battle 40). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.3 | 86.7 | 71 / 280 | 2.19 | 18.3% | 47745 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 22.3% | 195 |
| hadur117.Hadur 3.27aa | 2.0 | 18.3% | 71 |
| apc.LeeroyJenkins2 1.0 | 3.0 | 13.0% | 8 |
| TNT.TNT 0.99.1 | 4.3 | 10.7% | 3 |
| josago.Jorgito 0.16 | 4.8 | 9.7% | 3 |
| css.Delitioner 0.11 | 6.4 | 7.0% | 1 |
| tj.zombie1n 1.0.1 | 7.0 | 6.4% | 0 |
| rampancy.Durandal 2.1d | 7.6 | 5.5% | 0 |
| sp.Nanos.Ember 1.1 | 9.5 | 3.6% | 0 |
| spin.Bugstard 0.012b | 9.5 | 3.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 69.1 | 87.0 | 8 / 35 | 6003 |
| 2 | 2 | 68.2 | 84.8 | 7 / 35 | 5827 |
| 3 | 2 | 69.0 | 86.0 | 10 / 35 | 5758 |
| 4 | 2 | 69.0 | 85.1 | 10 / 35 | 5925 |
| 5 | 2 | 69.2 | 85.4 | 6 / 35 | 6075 |
| 6 | 2 | 68.7 | 84.8 | 8 / 35 | 5663 |
| 7 | 2 | 70.6 | 90.2 | 9 / 35 | 6304 |
| 8 | 2 | 70.5 | 90.8 | 13 / 35 | 6190 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 179 | 26% |
| apc.LeeroyJenkins2 1.0 | 13 | 85% |
| TNT.TNT 0.99.1 | 10 | 80% |
| tj.zombie1n 1.0.1 | 3 | 100% |
| josago.Jorgito 0.16 | 3 | 33% |
| css.Delitioner 0.11 | 1 | 100% |

Hadur died in 210 of 280 rounds, at a mean tick of 2087. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 155 | 74% | 205 |
| apc.LeeroyJenkins2 1.0 | 25 | 12% | 33 |
| josago.Jorgito 0.16 | 13 | 6% | 15 |
| TNT.TNT 0.99.1 | 12 | 6% | 21 |
| css.Delitioner 0.11 | 2 | 1% | 3 |
| sp.Nanos.Ember 1.1 | 1 | 0% | 2 |
| tj.zombie1n 1.0.1 | 1 | 0% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 266 rounds): 252768 melee ticks, 352166 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 145 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 145 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 75308 sent, 68724 reached their opponent, 9693 virtual hits (14.1% of those reached).

## Melee bench: F05

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 249 over 8 battles (31.1 per battle, most in one battle 43). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 65.7 | 80.4 | 69 / 280 | 2.76 | 16.1% | 34441 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| justin.DemonicRage 3.4 | 1.6 | 17.5% | 81 |
| cb.fire.Firestarter 2.0f | 2.0 | 17.0% | 111 |
| hadur117.Hadur 3.27aa | 2.4 | 16.1% | 69 |
| wompi.Numbat 2.1 | 4.0 | 12.2% | 15 |
| axeBots.HataMoto 3.09 | 5.4 | 9.2% | 4 |
| ms.Ares 0.19 | 5.6 | 9.2% | 0 |
| supersample.SuperBoxBot 1.0 | 7.3 | 5.8% | 0 |
| davidalves.net.DuelistMicroMelee 1.4 | 7.8 | 5.2% | 0 |
| Queens_teamrobot.UltraRazor 1.0 | 9.3 | 4.0% | 0 |
| GarmBox.Oranges 1.0 | 9.8 | 3.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 65.2 | 79.0 | 8 / 35 | 4396 |
| 2 | 3 | 64.6 | 76.8 | 6 / 35 | 4056 |
| 3 | 3 | 65.0 | 79.7 | 7 / 35 | 4054 |
| 4 | 2 | 66.5 | 81.9 | 8 / 35 | 4449 |
| 5 | 1 | 67.2 | 85.1 | 13 / 35 | 4496 |
| 6 | 3 | 65.7 | 80.0 | 8 / 35 | 4293 |
| 7 | 2 | 66.2 | 81.3 | 9 / 35 | 4476 |
| 8 | 3 | 65.5 | 79.7 | 10 / 35 | 4221 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| justin.DemonicRage 3.4 | 65 | 60% |
| cb.fire.Firestarter 2.0f | 45 | 31% |
| wompi.Numbat 2.1 | 14 | 57% |
| axeBots.HataMoto 3.09 | 5 | 100% |
| ms.Ares 0.19 | 3 | 100% |

Hadur died in 211 of 280 rounds, at a mean tick of 1044. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| justin.DemonicRage 3.4 | 83 | 39% | 121 |
| cb.fire.Firestarter 2.0f | 57 | 27% | 73 |
| wompi.Numbat 2.1 | 42 | 20% | 49 |
| ms.Ares 0.19 | 15 | 7% | 18 |
| axeBots.HataMoto 3.09 | 13 | 6% | 18 |
| davidalves.net.DuelistMicroMelee 1.4 | 1 | 0% | 1 |

Posture (Hadur's M records, 268 rounds): 204713 melee ticks, 112895 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 58 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (268 rounds): longest scan gap while four or more were alive 58 ticks (268 rounds over 8); rounds whose longest gap at any count was over 8: 268; robots dropped as dead without a death event: 1.

Targeting waves (268 rounds): 60969 sent, 54249 reached their opponent, 8379 virtual hits (15.4% of those reached).

## Melee bench: F06

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 317 over 8 battles (39.6 per battle, most in one battle 46). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.6 | 93.3 | 208 / 280 | 1.61 | 21.0% | 45576 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 21.0% | 208 |
| jekl.StoneGhost 0.7 | 2.4 | 14.2% | 18 |
| origin.SleepSiphon 1.7b | 2.8 | 13.7% | 31 |
| pe.minimelee.SandboxMiniMelee 1.1 | 3.9 | 11.6% | 11 |
| mld.Wisdom 1.0 | 5.1 | 9.8% | 3 |
| gg.Wolverine 2.0 | 6.1 | 8.9% | 2 |
| ers.nano.hawk.HawkLA 3.0m | 7.0 | 7.0% | 3 |
| spinnercat.Omen 1.0 | 8.4 | 5.6% | 0 |
| DBall.NUKE 0.1 | 8.4 | 5.7% | 4 |
| sample.Fire 1.0 | 10.0 | 2.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.5 | 93.7 | 25 / 35 | 5634 |
| 2 | 1 | 70.4 | 89.8 | 21 / 35 | 5459 |
| 3 | 1 | 72.0 | 93.7 | 26 / 35 | 5821 |
| 4 | 1 | 71.1 | 91.4 | 26 / 35 | 5565 |
| 5 | 1 | 71.4 | 93.3 | 23 / 35 | 5610 |
| 6 | 1 | 72.6 | 95.9 | 29 / 35 | 5907 |
| 7 | 1 | 73.8 | 97.8 | 33 / 35 | 6404 |
| 8 | 1 | 70.3 | 90.5 | 25 / 35 | 5176 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| origin.SleepSiphon 1.7b | 80 | 93% |
| jekl.StoneGhost 0.7 | 71 | 89% |
| pe.minimelee.SandboxMiniMelee 1.1 | 47 | 89% |
| gg.Wolverine 2.0 | 14 | 93% |
| ers.nano.hawk.HawkLA 3.0m | 8 | 100% |
| mld.Wisdom 1.0 | 7 | 100% |
| sample.Fire 1.0 | 1 | 100% |
| DBall.NUKE 0.1 | 1 | 0% |

Hadur died in 72 of 280 rounds, at a mean tick of 882. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| origin.SleepSiphon 1.7b | 25 | 35% | 94 |
| jekl.StoneGhost 0.7 | 21 | 29% | 75 |
| pe.minimelee.SandboxMiniMelee 1.1 | 9 | 13% | 33 |
| mld.Wisdom 1.0 | 8 | 11% | 25 |
| DBall.NUKE 0.1 | 4 | 6% | 6 |
| gg.Wolverine 2.0 | 3 | 4% | 22 |
| ers.nano.hawk.HawkLA 3.0m | 1 | 1% | 18 |
| spinnercat.Omen 1.0 | 1 | 1% | 1 |
| sample.Fire 1.0 | 0 | 0% | 3 |

Posture (Hadur's M records, 265 rounds): 191874 melee ticks, 63857 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 40 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 40 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 58457 sent, 52097 reached their opponent, 11051 virtual hits (21.2% of those reached).

## Melee bench: F07

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 229 over 8 battles (28.6 per battle, most in one battle 35). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.5 | 94.5 | 199 / 280 | 1.49 | 21.8% | 55073 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 21.8% | 199 |
| rtk.Tachikoma 1.0 | 2.4 | 15.9% | 29 |
| rsalesc.melee.Monk 0.3.6c | 2.6 | 16.3% | 34 |
| oog.melee.CapuletDroid 1.1 | 4.4 | 11.1% | 6 |
| franzor.Lizt 1.3.1 | 4.6 | 10.6% | 12 |
| lrem.micro.MoggFanatic 0.2 | 6.5 | 8.0% | 0 |
| exauge.GateKeeper 1.1.121g | 6.5 | 7.8% | 0 |
| skm.PateranBotlock2 1.0 | 8.0 | 4.6% | 0 |
| sample.Target 1.0 | 9.1 | 2.1% | 0 |
| drd.Dreadknoght 0.9 | 9.9 | 1.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.5 | 95.2 | 25 / 35 | 6810 |
| 2 | 1 | 74.5 | 96.8 | 27 / 35 | 7093 |
| 3 | 1 | 73.4 | 93.7 | 24 / 35 | 6646 |
| 4 | 1 | 73.8 | 94.3 | 27 / 35 | 6887 |
| 5 | 1 | 73.9 | 95.6 | 27 / 35 | 7003 |
| 6 | 1 | 73.5 | 94.6 | 23 / 35 | 6982 |
| 7 | 1 | 72.1 | 91.4 | 23 / 35 | 6404 |
| 8 | 1 | 73.6 | 94.6 | 23 / 35 | 7248 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rtk.Tachikoma 1.0 | 123 | 87% |
| rsalesc.melee.Monk 0.3.6c | 58 | 60% |
| franzor.Lizt 1.3.1 | 35 | 74% |
| oog.melee.CapuletDroid 1.1 | 31 | 97% |
| lrem.micro.MoggFanatic 0.2 | 1 | 100% |

Hadur died in 81 of 280 rounds, at a mean tick of 1512. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rsalesc.melee.Monk 0.3.6c | 32 | 40% | 92 |
| rtk.Tachikoma 1.0 | 30 | 37% | 131 |
| franzor.Lizt 1.3.1 | 8 | 10% | 4 |
| oog.melee.CapuletDroid 1.1 | 6 | 7% | 43 |
| exauge.GateKeeper 1.1.121g | 3 | 4% | 7 |
| skm.PateranBotlock2 1.0 | 1 | 1% | 1 |
| lrem.micro.MoggFanatic 0.2 | 1 | 1% | 1 |

Posture (Hadur's M records, 264 rounds): 235098 melee ticks, 178013 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 75 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 75 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 69571 sent, 63057 reached their opponent, 11910 virtual hits (18.9% of those reached).

## Melee bench: F08

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 442 over 8 battles (55.3 per battle, most in one battle 75). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.0 | 90.8 | 189 / 280 | 1.83 | 20.0% | 42079 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 20.0% | 189 |
| shrub.Vapour v159 | 2.5 | 13.0% | 31 |
| tm.Yuugao 1.0 | 2.9 | 12.8% | 27 |
| Krabb.sliNk.Garm 0.9u | 3.8 | 11.6% | 23 |
| com.spp.robocode.MostlyHarmless 010 | 5.4 | 9.5% | 6 |
| m3thos.Eva00 1.1 | 5.9 | 8.7% | 1 |
| jwst.DAD.DarkAndDarker 1.1 | 6.6 | 7.9% | 3 |
| qualidafial.MajorDick 1.0.1 | 8.1 | 6.5% | 1 |
| SHAM.WOW 1.4 | 9.4 | 4.9% | 0 |
| zyx.nano.BacillusComma 1.0 | 9.5 | 5.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.1 | 91.4 | 26 / 35 | 5099 |
| 2 | 1 | 70.0 | 91.7 | 22 / 35 | 5287 |
| 3 | 1 | 70.9 | 93.3 | 27 / 35 | 5528 |
| 4 | 1 | 70.6 | 90.8 | 22 / 35 | 5672 |
| 5 | 1 | 68.2 | 85.4 | 18 / 35 | 4961 |
| 6 | 1 | 70.1 | 93.0 | 24 / 35 | 5250 |
| 7 | 1 | 69.0 | 89.5 | 23 / 35 | 4739 |
| 8 | 1 | 70.8 | 90.8 | 27 / 35 | 5543 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| tm.Yuugao 1.0 | 67 | 84% |
| shrub.Vapour v159 | 54 | 80% |
| Krabb.sliNk.Garm 0.9u | 42 | 79% |
| com.spp.robocode.MostlyHarmless 010 | 29 | 93% |
| jwst.DAD.DarkAndDarker 1.1 | 16 | 100% |
| m3thos.Eva00 1.1 | 10 | 100% |
| SHAM.WOW 1.4 | 1 | 100% |
| qualidafial.MajorDick 1.0.1 | 1 | 100% |

Hadur died in 91 of 280 rounds, at a mean tick of 835. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| shrub.Vapour v159 | 26 | 29% | 70 |
| tm.Yuugao 1.0 | 20 | 22% | 84 |
| Krabb.sliNk.Garm 0.9u | 16 | 18% | 39 |
| com.spp.robocode.MostlyHarmless 010 | 14 | 15% | 38 |
| m3thos.Eva00 1.1 | 6 | 7% | 17 |
| SHAM.WOW 1.4 | 3 | 3% | 9 |
| zyx.nano.BacillusComma 1.0 | 3 | 3% | 6 |
| jwst.DAD.DarkAndDarker 1.1 | 2 | 2% | 15 |
| qualidafial.MajorDick 1.0.1 | 1 | 1% | 2 |

Posture (Hadur's M records, 267 rounds): 193112 melee ticks, 66333 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 65 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 65 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 62330 sent, 55751 reached their opponent, 9643 virtual hits (17.3% of those reached).

## Melee bench: F09

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 315 over 8 battles (39.4 per battle, most in one battle 43). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.7 | 82.3 | 131 / 280 | 2.59 | 17.3% | 33330 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.3 | 17.3% | 131 |
| positive.Portia 1.26e | 1.9 | 16.2% | 86 |
| kc.micro.Figment 1.0 | 2.9 | 14.0% | 29 |
| yagami.Tidus 0.11 | 4.6 | 10.4% | 2 |
| pedersen.Grishnakh 1.0 | 5.0 | 10.3% | 19 |
| mc2.enemy.Original 0.9 | 5.8 | 8.8% | 12 |
| dft.Calliope 5.6 | 6.6 | 7.6% | 1 |
| step.nanoPri 1.0 | 8.1 | 5.9% | 0 |
| rdm.Dueler 0.4x | 9.4 | 4.6% | 0 |
| robar.nano.Assertive_Melee 0.2 | 9.5 | 4.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 66.7 | 84.1 | 14 / 35 | 4011 |
| 2 | 1 | 67.5 | 86.0 | 18 / 35 | 4091 |
| 3 | 2 | 66.3 | 82.2 | 17 / 35 | 3789 |
| 4 | 1 | 65.1 | 75.9 | 13 / 35 | 4357 |
| 5 | 1 | 68.4 | 85.4 | 20 / 35 | 4539 |
| 6 | 2 | 65.0 | 77.8 | 14 / 35 | 3817 |
| 7 | 1 | 66.5 | 81.9 | 17 / 35 | 4108 |
| 8 | 1 | 67.9 | 85.1 | 18 / 35 | 4618 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| positive.Portia 1.26e | 74 | 73% |
| kc.micro.Figment 1.0 | 53 | 83% |
| pedersen.Grishnakh 1.0 | 14 | 57% |
| mc2.enemy.Original 0.9 | 13 | 77% |
| yagami.Tidus 0.11 | 7 | 86% |
| dft.Calliope 5.6 | 6 | 100% |
| rdm.Dueler 0.4x | 2 | 100% |
| step.nanoPri 1.0 | 1 | 100% |

Hadur died in 149 of 280 rounds, at a mean tick of 801. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| positive.Portia 1.26e | 50 | 34% | 100 |
| kc.micro.Figment 1.0 | 41 | 28% | 84 |
| yagami.Tidus 0.11 | 19 | 13% | 27 |
| mc2.enemy.Original 0.9 | 17 | 11% | 32 |
| pedersen.Grishnakh 1.0 | 13 | 9% | 18 |
| robar.nano.Assertive_Melee 0.2 | 4 | 3% | 5 |
| dft.Calliope 5.6 | 2 | 1% | 9 |
| step.nanoPri 1.0 | 2 | 1% | 4 |
| rdm.Dueler 0.4x | 1 | 1% | 1 |

Posture (Hadur's M records, 266 rounds): 198530 melee ticks, 84739 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 50 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 50 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 62974 sent, 56623 reached their opponent, 7757 virtual hits (13.7% of those reached).

## Melee bench: F10

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 362 over 8 battles (45.3 per battle, most in one battle 55). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.0 | 95.8 | 233 / 280 | 1.38 | 21.3% | 47942 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 21.3% | 233 |
| DTF.Kludgy 1.2b | 2.3 | 14.1% | 17 |
| ne.Chimera 1.2 | 2.9 | 13.1% | 12 |
| ejb.Polaris 1.0.1 | 3.9 | 12.2% | 9 |
| vStar.RAFzilla 2.15 | 5.1 | 10.2% | 6 |
| tvv.micro.Antares 1.1.1 | 5.9 | 9.6% | 1 |
| Grystrion.RandomTrackerNOREV 1.0 | 7.8 | 5.4% | 0 |
| sam.Samspin 1.0 | 8.1 | 5.3% | 0 |
| kurios.DOSexe .9b | 8.3 | 5.2% | 2 |
| donjezza.Muncho 1.0 | 9.9 | 3.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.6 | 94.6 | 28 / 35 | 6155 |
| 2 | 1 | 71.2 | 93.3 | 27 / 35 | 5902 |
| 3 | 1 | 71.7 | 94.9 | 29 / 35 | 5980 |
| 4 | 1 | 72.5 | 98.1 | 32 / 35 | 5913 |
| 5 | 1 | 71.8 | 96.2 | 29 / 35 | 5620 |
| 6 | 1 | 73.0 | 98.7 | 32 / 35 | 6119 |
| 7 | 1 | 71.5 | 93.0 | 28 / 35 | 6053 |
| 8 | 1 | 72.5 | 97.1 | 28 / 35 | 6200 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| DTF.Kludgy 1.2b | 86 | 88% |
| ejb.Polaris 1.0.1 | 71 | 96% |
| ne.Chimera 1.2 | 57 | 89% |
| vStar.RAFzilla 2.15 | 21 | 86% |
| tvv.micro.Antares 1.1.1 | 16 | 100% |
| kurios.DOSexe .9b | 4 | 75% |
| sam.Samspin 1.0 | 1 | 100% |

Hadur died in 48 of 280 rounds, at a mean tick of 894. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| DTF.Kludgy 1.2b | 21 | 44% | 94 |
| ne.Chimera 1.2 | 13 | 27% | 56 |
| ejb.Polaris 1.0.1 | 5 | 10% | 69 |
| vStar.RAFzilla 2.15 | 5 | 10% | 27 |
| tvv.micro.Antares 1.1.1 | 3 | 6% | 14 |
| kurios.DOSexe .9b | 1 | 2% | 12 |
| donjezza.Muncho 1.0 | 0 | 0% | 3 |
| sam.Samspin 1.0 | 0 | 0% | 3 |
| Grystrion.RandomTrackerNOREV 1.0 | 0 | 0% | 2 |

Posture (Hadur's M records, 266 rounds): 183388 melee ticks, 80464 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 62 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 62 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 59026 sent, 52516 reached their opponent, 9076 virtual hits (17.3% of those reached).

## Melee bench: F11

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 333 over 8 battles (41.6 per battle, most in one battle 45). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 65.5 | 81.8 | 113 / 280 | 2.64 | 16.8% | 32098 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.1 | 16.8% | 113 |
| rz.Aleph 0.34 | 1.9 | 16.3% | 84 |
| cx.mini.Nimrod 0.55 | 3.3 | 12.2% | 28 |
| djc.DynaBot 0.1.1 | 4.1 | 10.8% | 15 |
| rdt199.Warlord 0.73 | 4.8 | 9.9% | 20 |
| br2.MobyDickBot 1.6 | 6.1 | 9.0% | 14 |
| uji.YellohFellah 1.0 | 6.8 | 7.9% | 8 |
| KiraNL.Chupacabra 0.4 | 8.0 | 7.1% | 1 |
| jeremyreeder.Vincent 2011.12.09 | 9.3 | 5.5% | 1 |
| stelo.MirrorNano 1.3 | 9.8 | 4.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 66.1 | 83.5 | 15 / 35 | 4093 |
| 2 | 1 | 65.5 | 81.9 | 14 / 35 | 4050 |
| 3 | 2 | 62.9 | 75.9 | 12 / 35 | 3606 |
| 4 | 1 | 67.9 | 85.4 | 17 / 35 | 4519 |
| 5 | 1 | 65.0 | 81.3 | 13 / 35 | 4042 |
| 6 | 1 | 65.5 | 82.9 | 14 / 35 | 3815 |
| 7 | 1 | 66.8 | 83.8 | 14 / 35 | 4304 |
| 8 | 1 | 64.4 | 79.7 | 14 / 35 | 3669 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rz.Aleph 0.34 | 72 | 64% |
| cx.mini.Nimrod 0.55 | 30 | 67% |
| rdt199.Warlord 0.73 | 24 | 67% |
| djc.DynaBot 0.1.1 | 15 | 87% |
| uji.YellohFellah 1.0 | 10 | 90% |
| br2.MobyDickBot 1.6 | 9 | 67% |
| KiraNL.Chupacabra 0.4 | 2 | 100% |
| jeremyreeder.Vincent 2011.12.09 | 1 | 100% |

Hadur died in 167 of 280 rounds, at a mean tick of 837. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rz.Aleph 0.34 | 56 | 34% | 110 |
| cx.mini.Nimrod 0.55 | 32 | 19% | 47 |
| rdt199.Warlord 0.73 | 30 | 18% | 49 |
| djc.DynaBot 0.1.1 | 20 | 12% | 32 |
| br2.MobyDickBot 1.6 | 10 | 6% | 15 |
| uji.YellohFellah 1.0 | 7 | 4% | 11 |
| KiraNL.Chupacabra 0.4 | 5 | 3% | 7 |
| stelo.MirrorNano 1.3 | 4 | 2% | 5 |
| jeremyreeder.Vincent 2011.12.09 | 3 | 2% | 3 |

Posture (Hadur's M records, 267 rounds): 203367 melee ticks, 56700 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 42 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 42 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 65534 sent, 58787 reached their opponent, 7524 virtual hits (12.8% of those reached).

## Melee bench: F12

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 310 over 8 battles (38.8 per battle, most in one battle 46). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.4 | 88.2 | 172 / 280 | 2.06 | 18.7% | 33974 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 18.7% | 172 |
| bts.wiki.RipCurl 0.9b | 2.4 | 14.1% | 39 |
| nat.PallasHawk 1.0 | 3.0 | 13.1% | 34 |
| darkcanuck.Leon 1.01 | 3.6 | 12.1% | 18 |
| brainfade.melee.Genghis 0.36 | 5.0 | 10.2% | 12 |
| jrm.Test0 1.0 | 6.1 | 8.3% | 1 |
| cs.sheldor.Talon 1.1 | 7.0 | 7.1% | 2 |
| jp.Perpy 16.0 | 8.3 | 6.1% | 0 |
| stuff.Vlad 0.1 | 8.9 | 5.5% | 2 |
| jaybot.bots.Oddball 4.0 | 9.8 | 4.9% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.8 | 91.1 | 21 / 35 | 4230 |
| 2 | 1 | 68.6 | 87.9 | 22 / 35 | 4299 |
| 3 | 1 | 68.2 | 87.0 | 20 / 35 | 4317 |
| 4 | 1 | 69.2 | 90.5 | 24 / 35 | 4367 |
| 5 | 1 | 69.6 | 91.1 | 22 / 35 | 4451 |
| 6 | 1 | 68.2 | 87.9 | 21 / 35 | 4058 |
| 7 | 1 | 67.5 | 87.0 | 21 / 35 | 4046 |
| 8 | 1 | 66.9 | 82.9 | 21 / 35 | 4206 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| nat.PallasHawk 1.0 | 60 | 80% |
| bts.wiki.RipCurl 0.9b | 57 | 79% |
| darkcanuck.Leon 1.01 | 51 | 90% |
| brainfade.melee.Genghis 0.36 | 20 | 75% |
| jrm.Test0 1.0 | 6 | 100% |
| jp.Perpy 16.0 | 5 | 100% |
| cs.sheldor.Talon 1.1 | 4 | 100% |
| jaybot.bots.Oddball 4.0 | 3 | 100% |
| stuff.Vlad 0.1 | 1 | 0% |

Hadur died in 109 of 280 rounds, at a mean tick of 675. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| bts.wiki.RipCurl 0.9b | 31 | 28% | 70 |
| nat.PallasHawk 1.0 | 25 | 23% | 68 |
| brainfade.melee.Genghis 0.36 | 18 | 17% | 31 |
| darkcanuck.Leon 1.01 | 13 | 12% | 66 |
| jrm.Test0 1.0 | 10 | 9% | 18 |
| cs.sheldor.Talon 1.1 | 7 | 6% | 13 |
| jaybot.bots.Oddball 4.0 | 2 | 2% | 7 |
| stuff.Vlad 0.1 | 2 | 2% | 3 |
| jp.Perpy 16.0 | 1 | 1% | 4 |

Posture (Hadur's M records, 266 rounds): 167623 melee ticks, 51091 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 44 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 44 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 56865 sent, 50229 reached their opponent, 7939 virtual hits (15.8% of those reached).

## Melee bench: F13

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 260 over 8 battles (32.5 per battle, most in one battle 45). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.6 | 82.7 | 105 / 280 | 2.55 | 16.7% | 36629 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| mn.Combat 3.25.0 | 1.8 | 16.6% | 95 |
| hadur117.Hadur 3.27aa | 1.9 | 16.7% | 105 |
| ags.Glacier 0.2.11 | 2.4 | 16.5% | 55 |
| shinh.Entangled 0.3 | 4.3 | 12.0% | 15 |
| gh.micro.Gruweltje 0.7 | 4.8 | 11.1% | 10 |
| apc.Colossus2 0.17 | 6.0 | 8.0% | 0 |
| stelo.Wang 1.0 | 7.1 | 6.2% | 0 |
| ayk.WallHugger 1.0 | 8.5 | 4.8% | 0 |
| maribo.FollowFire 1 | 8.6 | 4.7% | 0 |
| sample.Tracker 1.0 | 9.8 | 3.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 67.3 | 86.7 | 16 / 35 | 4380 |
| 2 | 3 | 65.6 | 79.0 | 13 / 35 | 4631 |
| 3 | 3 | 65.4 | 77.5 | 10 / 35 | 4542 |
| 4 | 1 | 68.1 | 87.9 | 17 / 35 | 4704 |
| 5 | 1 | 66.2 | 80.6 | 12 / 35 | 4613 |
| 6 | 3 | 65.9 | 81.6 | 11 / 35 | 4358 |
| 7 | 1 | 66.6 | 83.5 | 13 / 35 | 4621 |
| 8 | 2 | 67.4 | 85.1 | 13 / 35 | 4780 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| ags.Glacier 0.2.11 | 62 | 69% |
| mn.Combat 3.25.0 | 59 | 71% |
| shinh.Entangled 0.3 | 17 | 76% |
| gh.micro.Gruweltje 0.7 | 6 | 83% |
| apc.Colossus2 0.17 | 1 | 100% |
| stelo.Wang 1.0 | 1 | 100% |

Hadur died in 175 of 280 rounds, at a mean tick of 813. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| ags.Glacier 0.2.11 | 71 | 41% | 102 |
| mn.Combat 3.25.0 | 46 | 26% | 97 |
| shinh.Entangled 0.3 | 27 | 15% | 43 |
| gh.micro.Gruweltje 0.7 | 17 | 10% | 22 |
| stelo.Wang 1.0 | 6 | 3% | 6 |
| apc.Colossus2 0.17 | 5 | 3% | 6 |
| maribo.FollowFire 1 | 2 | 1% | 2 |
| ayk.WallHugger 1.0 | 1 | 1% | 1 |

Posture (Hadur's M records, 267 rounds): 198877 melee ticks, 66867 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 90 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 90 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 1.

Targeting waves (267 rounds): 56263 sent, 49270 reached their opponent, 7610 virtual hits (15.4% of those reached).

## Melee bench: F14

hadur117.Hadur 3.27aa against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 276 over 8 battles (34.5 per battle, most in one battle 41). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.9 | 97.9 | 257 / 280 | 1.17 | 25.1% | 53382 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 25.1% | 257 |
| simonton.micro.Sprout 1.1.3 | 2.0 | 16.7% | 12 |
| sanyi.mikrobi.Roberto 1.0 | 3.5 | 11.1% | 3 |
| Lo_Ian.Gandalf_V4 4.0 | 3.9 | 10.6% | 3 |
| co.edu.usb.rc.LidisTron 1.0 | 4.8 | 10.2% | 1 |
| sheldor.micro.PointInLineRRAL 1.0 | 6.3 | 9.0% | 4 |
| dmh.robocode.robot.RedDwarf 0.4 | 6.6 | 8.9% | 0 |
| pa.Improved 1.0 | 8.0 | 6.6% | 0 |
| sample.TrackFire 1.0 | 9.0 | 1.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.3 | 96.4 | 31 / 35 | 6498 |
| 2 | 1 | 74.5 | 98.9 | 33 / 35 | 6880 |
| 3 | 1 | 73.9 | 98.2 | 32 / 35 | 6691 |
| 4 | 1 | 74.2 | 100.0 | 35 / 35 | 6727 |
| 5 | 1 | 74.2 | 98.2 | 33 / 35 | 6730 |
| 6 | 1 | 72.8 | 97.1 | 29 / 35 | 6288 |
| 7 | 1 | 73.8 | 98.9 | 32 / 35 | 6483 |
| 8 | 1 | 74.2 | 95.4 | 32 / 35 | 7085 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| simonton.micro.Sprout 1.1.3 | 168 | 97% |
| sanyi.mikrobi.Roberto 1.0 | 37 | 95% |
| sheldor.micro.PointInLineRRAL 1.0 | 33 | 91% |
| co.edu.usb.rc.LidisTron 1.0 | 12 | 100% |
| Lo_Ian.Gandalf_V4 4.0 | 6 | 100% |
| pa.Improved 1.0 | 5 | 100% |
| dmh.robocode.robot.RedDwarf 0.4 | 5 | 100% |
| sample.TrackFire 1.0 | 1 | 100% |

Hadur died in 23 of 280 rounds, at a mean tick of 814. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| simonton.micro.Sprout 1.1.3 | 10 | 43% | 147 |
| sheldor.micro.PointInLineRRAL 1.0 | 4 | 17% | 39 |
| Lo_Ian.Gandalf_V4 4.0 | 4 | 17% | 12 |
| sanyi.mikrobi.Roberto 1.0 | 3 | 13% | 41 |
| co.edu.usb.rc.LidisTron 1.0 | 1 | 4% | 17 |
| dmh.robocode.robot.RedDwarf 0.4 | 1 | 4% | 9 |
| pa.Improved 1.0 | 0 | 0% | 7 |
| sample.TrackFire 1.0 | 0 | 0% | 2 |

Posture (Hadur's M records, 264 rounds): 163574 melee ticks, 72847 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 32 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 32 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 47139 sent, 41660 reached their opponent, 10443 virtual hits (25.1% of those reached).

## Melee bench: F15

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 347 over 8 battles (43.4 per battle, most in one battle 57). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.4 | 87.1 | 169 / 280 | 2.16 | 19.4% | 43205 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 19.4% | 169 |
| kawigi.micro.Shiz 1.1 | 2.8 | 13.7% | 23 |
| emp.Yngwie 1.11 | 3.0 | 12.8% | 47 |
| mld.DustBunny 3.8 | 3.3 | 12.6% | 9 |
| kawigi.robot.Girl 1.2 | 5.4 | 9.9% | 21 |
| cb.nano.Insomnia 1.0 | 5.6 | 9.7% | 8 |
| lambdaxy.TBot 0.1 | 7.5 | 6.5% | 0 |
| Grystrion.TrackerWO 1.0 | 7.5 | 6.4% | 1 |
| com.cgarias.rc.AdvancedTrackerII 1.0 | 9.5 | 4.3% | 0 |
| divineomega.TrialBot 0.003 | 9.5 | 4.8% | 2 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.1 | 83.2 | 20 / 35 | 5306 |
| 2 | 1 | 69.4 | 86.3 | 23 / 35 | 5424 |
| 3 | 1 | 70.9 | 93.7 | 22 / 35 | 5436 |
| 4 | 1 | 69.9 | 89.5 | 20 / 35 | 5371 |
| 5 | 1 | 70.3 | 88.9 | 23 / 35 | 5505 |
| 6 | 1 | 68.2 | 84.4 | 21 / 35 | 5035 |
| 7 | 1 | 69.1 | 84.4 | 20 / 35 | 5566 |
| 8 | 1 | 69.7 | 86.7 | 20 / 35 | 5562 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| emp.Yngwie 1.11 | 72 | 78% |
| kawigi.micro.Shiz 1.1 | 53 | 89% |
| mld.DustBunny 3.8 | 31 | 94% |
| kawigi.robot.Girl 1.2 | 27 | 85% |
| cb.nano.Insomnia 1.0 | 12 | 83% |
| divineomega.TrialBot 0.003 | 6 | 67% |

Hadur died in 111 of 280 rounds, at a mean tick of 906. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| emp.Yngwie 1.11 | 36 | 32% | 114 |
| mld.DustBunny 3.8 | 20 | 18% | 56 |
| kawigi.micro.Shiz 1.1 | 17 | 15% | 42 |
| cb.nano.Insomnia 1.0 | 15 | 14% | 24 |
| kawigi.robot.Girl 1.2 | 14 | 13% | 20 |
| divineomega.TrialBot 0.003 | 6 | 5% | 14 |
| Grystrion.TrackerWO 1.0 | 2 | 2% | 4 |
| com.cgarias.rc.AdvancedTrackerII 1.0 | 1 | 1% | 2 |
| lambdaxy.TBot 0.1 | 0 | 0% | 3 |

Posture (Hadur's M records, 266 rounds): 216515 melee ticks, 70376 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 65 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 65 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 68389 sent, 61916 reached their opponent, 9512 virtual hits (15.4% of those reached).

## Melee bench: F16

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 328 over 8 battles (41.0 per battle, most in one battle 49). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.1 | 92.8 | 202 / 280 | 1.65 | 21.4% | 49693 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 21.4% | 202 |
| gh.Griezel 0.5.2 | 2.0 | 15.7% | 34 |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 3.0 | 13.4% | 7 |
| techdude.forest.FlamingForest 1.1 | 4.0 | 10.8% | 22 |
| bvh.fnr.Fenrir 0.36l | 5.4 | 9.2% | 2 |
| tvv.nano.Polaris 1.2 | 5.8 | 8.6% | 8 |
| stelo.IntrinsicVolatility 1.4 | 6.9 | 7.1% | 3 |
| repositorio.NanoStep 1.0 | 8.4 | 5.0% | 0 |
| asd.Cthulhu 1.3 | 9.3 | 4.6% | 0 |
| divineomega.DivineBot 1.9.4.5 | 9.4 | 4.1% | 2 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.6 | 93.3 | 24 / 35 | 5945 |
| 2 | 1 | 73.6 | 96.5 | 29 / 35 | 6657 |
| 3 | 1 | 72.4 | 93.7 | 26 / 35 | 6232 |
| 4 | 1 | 72.6 | 92.7 | 26 / 35 | 6484 |
| 5 | 1 | 70.5 | 88.3 | 22 / 35 | 5820 |
| 6 | 1 | 72.8 | 96.2 | 26 / 35 | 6214 |
| 7 | 1 | 72.0 | 91.1 | 26 / 35 | 6394 |
| 8 | 1 | 71.1 | 90.8 | 23 / 35 | 5947 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| gh.Griezel 0.5.2 | 117 | 86% |
| techdude.forest.FlamingForest 1.1 | 55 | 89% |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 33 | 91% |
| tvv.nano.Polaris 1.2 | 9 | 89% |
| bvh.fnr.Fenrir 0.36l | 8 | 88% |
| stelo.IntrinsicVolatility 1.4 | 6 | 83% |
| repositorio.NanoStep 1.0 | 1 | 100% |
| divineomega.DivineBot 1.9.4.5 | 1 | 100% |

Hadur died in 78 of 280 rounds, at a mean tick of 1090. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| gh.Griezel 0.5.2 | 27 | 35% | 109 |
| techdude.forest.FlamingForest 1.1 | 18 | 23% | 67 |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 10 | 13% | 44 |
| bvh.fnr.Fenrir 0.36l | 9 | 12% | 23 |
| stelo.IntrinsicVolatility 1.4 | 9 | 12% | 16 |
| tvv.nano.Polaris 1.2 | 2 | 3% | 9 |
| divineomega.DivineBot 1.9.4.5 | 2 | 3% | 8 |
| asd.Cthulhu 1.3 | 1 | 1% | 2 |
| repositorio.NanoStep 1.0 | 0 | 0% | 2 |

Posture (Hadur's M records, 264 rounds): 234636 melee ticks, 108967 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 48 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 48 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 73180 sent, 66799 reached their opponent, 10778 virtual hits (16.1% of those reached).

## Melee bench: F17

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 303 over 8 battles (37.9 per battle, most in one battle 47). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.7 | 89.4 | 175 / 280 | 1.96 | 20.3% | 48805 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 20.3% | 175 |
| oog.melee.Mercutio 1.0 | 2.6 | 13.3% | 46 |
| et.Predator 1.8 | 2.6 | 13.4% | 23 |
| cx.BlestPain 1.41 | 3.9 | 11.8% | 18 |
| ahf.NanoAndrew .4 | 5.1 | 10.5% | 9 |
| nic.Nicator 2.4 | 6.4 | 8.9% | 3 |
| maribo.melee.BMV 0.1 | 6.4 | 8.8% | 6 |
| edu.otg.spr.TheTeacher 1.2 | 8.4 | 5.3% | 0 |
| tex.Longbot 0.4 | 8.6 | 5.3% | 0 |
| goblin.Bender 2.4 | 10.0 | 2.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.5 | 91.1 | 23 / 35 | 6410 |
| 2 | 1 | 71.6 | 92.7 | 25 / 35 | 6177 |
| 3 | 1 | 69.9 | 87.6 | 19 / 35 | 5676 |
| 4 | 1 | 70.3 | 87.3 | 23 / 35 | 5747 |
| 5 | 1 | 69.8 | 88.6 | 18 / 35 | 5819 |
| 6 | 1 | 72.0 | 92.4 | 25 / 35 | 6491 |
| 7 | 1 | 71.5 | 91.7 | 22 / 35 | 6579 |
| 8 | 1 | 69.3 | 83.5 | 20 / 35 | 5906 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| oog.melee.Mercutio 1.0 | 68 | 78% |
| et.Predator 1.8 | 65 | 86% |
| cx.BlestPain 1.41 | 51 | 86% |
| ahf.NanoAndrew .4 | 16 | 94% |
| nic.Nicator 2.4 | 4 | 100% |
| maribo.melee.BMV 0.1 | 4 | 50% |
| edu.otg.spr.TheTeacher 1.2 | 1 | 100% |

Hadur died in 105 of 280 rounds, at a mean tick of 904. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| oog.melee.Mercutio 1.0 | 31 | 30% | 77 |
| et.Predator 1.8 | 20 | 19% | 75 |
| cx.BlestPain 1.41 | 19 | 18% | 64 |
| ahf.NanoAndrew .4 | 17 | 16% | 28 |
| maribo.melee.BMV 0.1 | 11 | 10% | 16 |
| nic.Nicator 2.4 | 4 | 4% | 13 |
| edu.otg.spr.TheTeacher 1.2 | 2 | 2% | 4 |
| tex.Longbot 0.4 | 1 | 1% | 1 |
| goblin.Bender 2.4 | 0 | 0% | 1 |

Posture (Hadur's M records, 267 rounds): 214474 melee ticks, 113807 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 48 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 48 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 1.

Targeting waves (267 rounds): 68881 sent, 62371 reached their opponent, 12414 virtual hits (19.9% of those reached).

## Melee bench: F18

hadur117.Hadur 3.27aa against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 388 over 8 battles (48.5 per battle, most in one battle 56). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.1 | 92.9 | 230 / 280 | 1.57 | 23.0% | 40694 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 23.0% | 230 |
| agd.Mooserwirt2 2.7 | 2.3 | 13.8% | 13 |
| uji.DBH 1.1 | 2.8 | 13.3% | 12 |
| spinnercat.Robovirus 2.718 | 4.8 | 10.3% | 5 |
| sigterm.Sigterm 1.0 | 5.1 | 9.9% | 8 |
| ratosh.Nobo 0.21 | 5.8 | 9.5% | 5 |
| kawigi.mini.Fhqwhgads 1.1 | 6.4 | 8.4% | 2 |
| WarfaJibril.Jibril_Warfa_Andromeda 1.11 | 8.4 | 6.0% | 0 |
| stelo.WangRobot 1.0 | 8.6 | 5.8% | 6 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.8 | 93.6 | 29 / 35 | 5391 |
| 2 | 1 | 70.8 | 92.1 | 29 / 35 | 4848 |
| 3 | 1 | 70.5 | 89.3 | 28 / 35 | 5245 |
| 4 | 1 | 71.9 | 96.1 | 30 / 35 | 5374 |
| 5 | 1 | 69.7 | 90.4 | 28 / 35 | 4676 |
| 6 | 1 | 71.2 | 93.6 | 27 / 35 | 5227 |
| 7 | 1 | 72.0 | 95.4 | 32 / 35 | 5157 |
| 8 | 1 | 70.5 | 92.9 | 27 / 35 | 4776 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| agd.Mooserwirt2 2.7 | 72 | 96% |
| uji.DBH 1.1 | 64 | 94% |
| sigterm.Sigterm 1.0 | 46 | 93% |
| spinnercat.Robovirus 2.718 | 21 | 90% |
| ratosh.Nobo 0.21 | 19 | 100% |
| stelo.WangRobot 1.0 | 11 | 82% |
| kawigi.mini.Fhqwhgads 1.1 | 8 | 88% |
| WarfaJibril.Jibril_Warfa_Andromeda 1.11 | 4 | 100% |

Hadur died in 51 of 280 rounds, at a mean tick of 692. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| agd.Mooserwirt2 2.7 | 14 | 27% | 75 |
| uji.DBH 1.1 | 7 | 14% | 57 |
| sigterm.Sigterm 1.0 | 7 | 14% | 35 |
| ratosh.Nobo 0.21 | 7 | 14% | 33 |
| kawigi.mini.Fhqwhgads 1.1 | 5 | 10% | 26 |
| WarfaJibril.Jibril_Warfa_Andromeda 1.11 | 4 | 8% | 14 |
| spinnercat.Robovirus 2.718 | 3 | 6% | 27 |
| stelo.WangRobot 1.0 | 3 | 6% | 11 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 264 rounds): 165147 melee ticks, 74863 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 80 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 80 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 50492 sent, 44726 reached their opponent, 9580 virtual hits (21.4% of those reached).

## Melee bench: F19

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 347 over 8 battles (43.4 per battle, most in one battle 61). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.8 | 97.9 | 259 / 280 | 1.19 | 22.8% | 52346 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 22.8% | 259 |
| davidalves.net.DuelistMiniMelee 1.2 | 2.0 | 14.7% | 6 |
| mld.Infinity 2.2 | 3.4 | 11.9% | 5 |
| krillr.mini.JointStrike 2.0.0 | 3.8 | 11.6% | 5 |
| erdnis.Rover 0.3 | 4.9 | 10.5% | 3 |
| patson.PatsonTestBot 1.0 | 6.4 | 8.3% | 2 |
| mbh.Mbh 0.1 | 6.8 | 7.5% | 0 |
| pac.ABC 2.1 | 7.9 | 6.3% | 0 |
| pbg.R2D2 1.0 | 9.0 | 5.4% | 1 |
| pedersen.Moron 2.0 | 10.0 | 1.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.0 | 98.4 | 34 / 35 | 6522 |
| 2 | 1 | 74.2 | 99.0 | 34 / 35 | 6445 |
| 3 | 1 | 73.3 | 95.9 | 30 / 35 | 6362 |
| 4 | 1 | 73.9 | 97.5 | 33 / 35 | 6549 |
| 5 | 1 | 73.5 | 97.5 | 31 / 35 | 6430 |
| 6 | 1 | 73.9 | 97.5 | 32 / 35 | 6780 |
| 7 | 1 | 74.3 | 98.4 | 33 / 35 | 6797 |
| 8 | 1 | 73.7 | 99.0 | 32 / 35 | 6461 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| davidalves.net.DuelistMiniMelee 1.2 | 153 | 97% |
| mld.Infinity 2.2 | 44 | 95% |
| krillr.mini.JointStrike 2.0.0 | 30 | 97% |
| erdnis.Rover 0.3 | 22 | 91% |
| patson.PatsonTestBot 1.0 | 9 | 89% |
| pac.ABC 2.1 | 8 | 100% |
| pbg.R2D2 1.0 | 2 | 100% |
| mbh.Mbh 0.1 | 1 | 100% |

Hadur died in 21 of 280 rounds, at a mean tick of 734. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| davidalves.net.DuelistMiniMelee 1.2 | 7 | 33% | 81 |
| krillr.mini.JointStrike 2.0.0 | 6 | 29% | 41 |
| erdnis.Rover 0.3 | 3 | 14% | 44 |
| mld.Infinity 2.2 | 2 | 10% | 45 |
| patson.PatsonTestBot 1.0 | 2 | 10% | 31 |
| mbh.Mbh 0.1 | 1 | 5% | 6 |
| pac.ABC 2.1 | 0 | 0% | 13 |
| pbg.R2D2 1.0 | 0 | 0% | 12 |

Posture (Hadur's M records, 264 rounds): 165833 melee ticks, 60383 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 33 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 33 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 54814 sent, 48351 reached their opponent, 10456 virtual hits (21.6% of those reached).

## Melee bench: F20

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 286 over 8 battles (35.8 per battle, most in one battle 43). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.5 | 93.5 | 217 / 280 | 1.59 | 21.9% | 52731 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 21.9% | 217 |
| trm.Wrekt 1.1.6.f | 2.0 | 15.4% | 31 |
| fwb.Nine 1.0.1 | 4.0 | 10.7% | 12 |
| catcat20.Rabbit 0.001 | 4.0 | 10.5% | 13 |
| nz.jdc.nano.GridFu 1.0 | 4.0 | 10.6% | 6 |
| m3thos.mini.Eva01 0.5.5 | 6.0 | 8.7% | 1 |
| bayen.nut.Squirrel 1.615 | 7.3 | 6.8% | 0 |
| ntc.ControlledChaos 1.1.4 | 8.0 | 5.9% | 0 |
| djdjdj.NanoSkunk10 1.0 | 8.8 | 5.4% | 0 |
| sample.MyFirstJuniorRobot 1.0 | 10.0 | 4.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.0 | 92.1 | 25 / 35 | 6357 |
| 2 | 1 | 72.9 | 94.3 | 29 / 35 | 6606 |
| 3 | 1 | 72.7 | 94.3 | 27 / 35 | 6859 |
| 4 | 1 | 72.3 | 92.4 | 25 / 35 | 6720 |
| 5 | 1 | 72.1 | 93.0 | 27 / 35 | 6382 |
| 6 | 1 | 72.6 | 94.6 | 28 / 35 | 6550 |
| 7 | 1 | 73.8 | 96.5 | 31 / 35 | 6901 |
| 8 | 1 | 71.4 | 90.8 | 25 / 35 | 6356 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| trm.Wrekt 1.1.6.f | 116 | 92% |
| fwb.Nine 1.0.1 | 50 | 94% |
| catcat20.Rabbit 0.001 | 46 | 89% |
| nz.jdc.nano.GridFu 1.0 | 12 | 75% |
| m3thos.mini.Eva01 0.5.5 | 8 | 100% |
| bayen.nut.Squirrel 1.615 | 4 | 100% |
| djdjdj.NanoSkunk10 1.0 | 1 | 100% |

Hadur died in 63 of 280 rounds, at a mean tick of 957. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| trm.Wrekt 1.1.6.f | 29 | 46% | 120 |
| catcat20.Rabbit 0.001 | 12 | 19% | 61 |
| fwb.Nine 1.0.1 | 10 | 16% | 30 |
| nz.jdc.nano.GridFu 1.0 | 6 | 10% | 22 |
| m3thos.mini.Eva01 0.5.5 | 3 | 5% | 18 |
| bayen.nut.Squirrel 1.615 | 2 | 3% | 12 |
| djdjdj.NanoSkunk10 1.0 | 1 | 2% | 7 |
| sample.MyFirstJuniorRobot 1.0 | 0 | 0% | 5 |
| ntc.ControlledChaos 1.1.4 | 0 | 0% | 3 |

Posture (Hadur's M records, 264 rounds): 207119 melee ticks, 85483 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 57 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 57 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 64284 sent, 57904 reached their opponent, 12393 virtual hits (21.4% of those reached).

## Melee bench: F21

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 218 over 8 battles (27.3 per battle, most in one battle 37). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.2 | 96.4 | 235 / 280 | 1.33 | 22.4% | 51508 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 22.4% | 235 |
| eem.EvBot v4.6.16 | 2.0 | 15.5% | 27 |
| dummy.mini.Scimitar 1.01 | 3.0 | 14.0% | 7 |
| cf.RiO.RiOx 4.2.1 | 4.0 | 11.1% | 5 |
| eld.Hmm 1.0 | 5.0 | 8.8% | 7 |
| oa.weak.BotherBot 0.1 | 6.1 | 7.5% | 0 |
| fire219.CatBot 1.0 | 7.9 | 5.6% | 0 |
| PSW.Relentless 0.1 | 8.0 | 5.8% | 0 |
| el.JumpShoot 0.2 | 8.1 | 5.8% | 0 |
| arthord.MannyPacquiao Beta | 9.9 | 3.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.0 | 98.4 | 31 / 35 | 6489 |
| 2 | 1 | 73.8 | 98.1 | 31 / 35 | 6378 |
| 3 | 1 | 71.6 | 90.5 | 27 / 35 | 6263 |
| 4 | 1 | 74.5 | 98.4 | 32 / 35 | 7023 |
| 5 | 1 | 74.4 | 98.1 | 30 / 35 | 7071 |
| 6 | 1 | 72.4 | 95.9 | 29 / 35 | 5979 |
| 7 | 1 | 72.4 | 95.9 | 26 / 35 | 5975 |
| 8 | 1 | 72.9 | 95.9 | 29 / 35 | 6330 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.EvBot v4.6.16 | 179 | 92% |
| dummy.mini.Scimitar 1.01 | 42 | 90% |
| cf.RiO.RiOx 4.2.1 | 23 | 87% |
| eld.Hmm 1.0 | 13 | 85% |
| oa.weak.BotherBot 0.1 | 1 | 100% |

Hadur died in 46 of 280 rounds, at a mean tick of 1217. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.EvBot v4.6.16 | 20 | 43% | 140 |
| cf.RiO.RiOx 4.2.1 | 10 | 22% | 24 |
| dummy.mini.Scimitar 1.01 | 9 | 20% | 64 |
| eld.Hmm 1.0 | 4 | 9% | 39 |
| PSW.Relentless 0.1 | 2 | 4% | 2 |
| oa.weak.BotherBot 0.1 | 0 | 0% | 8 |
| el.JumpShoot 0.2 | 0 | 0% | 1 |
| arthord.MannyPacquiao Beta | 0 | 0% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 266 rounds): 234962 melee ticks, 132414 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 136 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 136 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 66554 sent, 60131 reached their opponent, 9686 virtual hits (16.1% of those reached).

## Melee bench: F22

hadur117.Hadur 3.27aa against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 269 over 8 battles (33.6 per battle, most in one battle 43). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.8 | 87.8 | 146 / 280 | 1.98 | 20.3% | 36086 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 20.3% | 146 |
| pe.SandboxDT 2.71m | 2.1 | 17.4% | 72 |
| kvk.HebusLeTroll 0.35 | 3.0 | 15.7% | 44 |
| jlm.javaDisturbance 0.59 | 3.9 | 13.2% | 17 |
| bigpete.Stewie 1.0 | 5.0 | 10.7% | 2 |
| yk.JahRoslav 1.1 | 6.1 | 7.1% | 1 |
| tad.Dalek98 0.98 | 7.4 | 5.8% | 1 |
| gg.Squaraus 0.6 | 7.8 | 5.4% | 0 |
| pbg.NinjaX 1.2 | 8.8 | 4.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.9 | 90.4 | 21 / 35 | 4771 |
| 2 | 1 | 68.5 | 86.4 | 15 / 35 | 4587 |
| 3 | 1 | 69.6 | 89.3 | 19 / 35 | 4745 |
| 4 | 1 | 69.1 | 88.9 | 20 / 35 | 4531 |
| 5 | 1 | 67.1 | 83.2 | 17 / 35 | 4207 |
| 6 | 1 | 68.5 | 88.2 | 19 / 35 | 4285 |
| 7 | 1 | 68.5 | 88.6 | 17 / 35 | 4392 |
| 8 | 1 | 69.0 | 87.5 | 18 / 35 | 4568 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| pe.SandboxDT 2.71m | 86 | 63% |
| kvk.HebusLeTroll 0.35 | 61 | 61% |
| jlm.javaDisturbance 0.59 | 51 | 86% |
| bigpete.Stewie 1.0 | 7 | 86% |
| pbg.NinjaX 1.2 | 2 | 100% |
| yk.JahRoslav 1.1 | 2 | 100% |
| gg.Squaraus 0.6 | 1 | 100% |

Hadur died in 136 of 280 rounds, at a mean tick of 941. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pe.SandboxDT 2.71m | 57 | 42% | 116 |
| kvk.HebusLeTroll 0.35 | 39 | 29% | 67 |
| jlm.javaDisturbance 0.59 | 24 | 18% | 60 |
| bigpete.Stewie 1.0 | 6 | 4% | 17 |
| tad.Dalek98 0.98 | 3 | 2% | 4 |
| gg.Squaraus 0.6 | 2 | 1% | 5 |
| pbg.NinjaX 1.2 | 2 | 1% | 3 |
| yk.JahRoslav 1.1 | 1 | 1% | 6 |
2 death(s) with no robot to name.

Posture (Hadur's M records, 266 rounds): 203350 melee ticks, 77324 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 44 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 44 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 59229 sent, 53533 reached their opponent, 6976 virtual hits (13.0% of those reached).

## Melee bench: F23

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 265 over 8 battles (33.1 per battle, most in one battle 40). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.9 | 96.5 | 240 / 280 | 1.31 | 22.6% | 52584 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 22.6% | 240 |
| pe.SandboxLump 1.52 | 2.0 | 16.4% | 30 |
| cre.Karolos 0.32 | 3.0 | 13.6% | 8 |
| stelo.AreaTargetingBot 1.1 | 4.3 | 10.0% | 1 |
| stelo.RamTrackSurfer 1.2 | 5.0 | 9.2% | 1 |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 6.4 | 8.4% | 0 |
| cw.megas.Blade 0.8 | 6.4 | 8.3% | 0 |
| sample.Walls 1.0 | 8.0 | 7.5% | 0 |
| cli.WasteOfAmmo 1.0 | 9.0 | 2.5% | 0 |
| rrh.Iwillfindyou 2.0 | 10.0 | 1.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.7 | 97.5 | 30 / 35 | 6255 |
| 2 | 1 | 73.7 | 96.8 | 28 / 35 | 6266 |
| 3 | 1 | 73.9 | 97.1 | 32 / 35 | 6471 |
| 4 | 1 | 74.3 | 95.6 | 30 / 35 | 7012 |
| 5 | 1 | 74.4 | 96.8 | 30 / 35 | 7062 |
| 6 | 1 | 74.0 | 97.1 | 31 / 35 | 6541 |
| 7 | 1 | 74.5 | 96.5 | 30 / 35 | 6811 |
| 8 | 1 | 73.0 | 94.6 | 29 / 35 | 6166 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| pe.SandboxLump 1.52 | 153 | 91% |
| cre.Karolos 0.32 | 69 | 97% |
| stelo.RamTrackSurfer 1.2 | 13 | 92% |
| stelo.AreaTargetingBot 1.1 | 10 | 100% |
| sample.Walls 1.0 | 6 | 100% |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 4 | 100% |
| cw.megas.Blade 0.8 | 1 | 100% |

Hadur died in 40 of 280 rounds, at a mean tick of 781. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pe.SandboxLump 1.52 | 20 | 50% | 134 |
| cre.Karolos 0.32 | 14 | 35% | 70 |
| stelo.RamTrackSurfer 1.2 | 2 | 5% | 32 |
| stelo.AreaTargetingBot 1.1 | 2 | 5% | 21 |
| cw.megas.Blade 0.8 | 1 | 3% | 8 |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 1 | 3% | 5 |
| sample.Walls 1.0 | 0 | 0% | 6 |

Posture (Hadur's M records, 264 rounds): 159447 melee ticks, 63667 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 58 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 58 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 48442 sent, 41900 reached their opponent, 12005 virtual hits (28.7% of those reached).

## Melee bench: F24

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 291 over 8 battles (36.4 per battle, most in one battle 40). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.8 | 83.1 | 134 / 280 | 2.53 | 17.5% | 34832 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 17.5% | 134 |
| rz.GlowBlowMelee 1.4 | 2.5 | 13.8% | 42 |
| florent.XSeries.X2 0.12 | 3.3 | 13.2% | 29 |
| davidalves.Phoenix 0.54 | 3.4 | 13.3% | 52 |
| pedersen.Ugluk 1.1.1 | 5.0 | 11.1% | 14 |
| oog.melee.Corsair 1.0 | 5.9 | 9.4% | 8 |
| stelo.SoJNanoMelee 1.1 | 7.3 | 6.7% | 2 |
| lunchie.Lunchbox 0.93 | 8.0 | 6.0% | 0 |
| evd.X1 0.01 | 9.0 | 4.7% | 0 |
| as.FrankTheTank 1.3 | 9.8 | 4.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 66.0 | 81.0 | 16 / 35 | 4236 |
| 2 | 1 | 64.7 | 79.0 | 13 / 35 | 3922 |
| 3 | 1 | 67.0 | 82.2 | 15 / 35 | 4425 |
| 4 | 1 | 65.6 | 80.0 | 15 / 35 | 4154 |
| 5 | 1 | 65.9 | 78.7 | 15 / 35 | 4238 |
| 6 | 1 | 68.3 | 87.6 | 20 / 35 | 4564 |
| 7 | 1 | 69.0 | 88.6 | 22 / 35 | 4854 |
| 8 | 1 | 68.1 | 87.3 | 18 / 35 | 4439 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rz.GlowBlowMelee 1.4 | 50 | 72% |
| davidalves.Phoenix 0.54 | 37 | 68% |
| florent.XSeries.X2 0.12 | 31 | 81% |
| pedersen.Ugluk 1.1.1 | 30 | 83% |
| oog.melee.Corsair 1.0 | 11 | 100% |
| stelo.SoJNanoMelee 1.1 | 8 | 100% |
| as.FrankTheTank 1.3 | 3 | 100% |
| lunchie.Lunchbox 0.93 | 1 | 100% |

Hadur died in 147 of 280 rounds, at a mean tick of 727. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| davidalves.Phoenix 0.54 | 39 | 27% | 61 |
| rz.GlowBlowMelee 1.4 | 36 | 24% | 77 |
| florent.XSeries.X2 0.12 | 34 | 23% | 64 |
| pedersen.Ugluk 1.1.1 | 15 | 10% | 29 |
| oog.melee.Corsair 1.0 | 10 | 7% | 27 |
| stelo.SoJNanoMelee 1.1 | 5 | 3% | 8 |
| lunchie.Lunchbox 0.93 | 4 | 3% | 8 |
| evd.X1 0.01 | 3 | 2% | 5 |
| as.FrankTheTank 1.3 | 0 | 0% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 264 rounds): 176187 melee ticks, 60444 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 74 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 74 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 57789 sent, 51167 reached their opponent, 9104 virtual hits (17.8% of those reached).

## Melee bench: F25

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 314 over 8 battles (39.3 per battle, most in one battle 45). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.5 | 87.4 | 184 / 280 | 2.13 | 18.9% | 34476 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 18.9% | 184 |
| voidious.mini.BrokenSword 2.0.3 | 2.0 | 14.0% | 29 |
| voidious.micro.BlitzBat 1.05 | 3.1 | 12.6% | 16 |
| jdw.Hurricane 1.4 | 3.9 | 11.2% | 22 |
| gre.svman4.Morfeas 1.4.1 | 5.5 | 9.4% | 9 |
| ds.Oo 2.2 | 5.5 | 9.3% | 13 |
| awesomeness.Elite 1.0 | 7.6 | 7.3% | 4 |
| gjr.Cephalosporin 0.1 | 8.1 | 6.4% | 2 |
| adt.Ar2 1.1 | 8.3 | 6.6% | 1 |
| amk.ChumbaMini 0.2 | 10.0 | 4.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.6 | 93.7 | 26 / 35 | 4755 |
| 2 | 1 | 68.4 | 86.0 | 25 / 35 | 4311 |
| 3 | 1 | 71.1 | 95.6 | 28 / 35 | 4620 |
| 4 | 1 | 67.8 | 87.9 | 21 / 35 | 3882 |
| 5 | 1 | 66.1 | 80.3 | 17 / 35 | 3903 |
| 6 | 1 | 66.7 | 79.7 | 21 / 35 | 4294 |
| 7 | 1 | 70.3 | 93.3 | 26 / 35 | 4520 |
| 8 | 1 | 67.0 | 82.9 | 20 / 35 | 4191 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| voidious.mini.BrokenSword 2.0.3 | 69 | 88% |
| voidious.micro.BlitzBat 1.05 | 46 | 96% |
| jdw.Hurricane 1.4 | 32 | 91% |
| ds.Oo 2.2 | 20 | 90% |
| awesomeness.Elite 1.0 | 12 | 83% |
| gre.svman4.Morfeas 1.4.1 | 12 | 83% |
| gjr.Cephalosporin 0.1 | 6 | 100% |
| adt.Ar2 1.1 | 4 | 100% |
| amk.ChumbaMini 0.2 | 2 | 100% |

Hadur died in 96 of 280 rounds, at a mean tick of 603. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| voidious.mini.BrokenSword 2.0.3 | 30 | 31% | 78 |
| jdw.Hurricane 1.4 | 18 | 19% | 38 |
| voidious.micro.BlitzBat 1.05 | 14 | 15% | 55 |
| gre.svman4.Morfeas 1.4.1 | 8 | 8% | 32 |
| ds.Oo 2.2 | 8 | 8% | 32 |
| adt.Ar2 1.1 | 7 | 7% | 13 |
| awesomeness.Elite 1.0 | 6 | 6% | 17 |
| gjr.Cephalosporin 0.1 | 5 | 5% | 13 |
| amk.ChumbaMini 0.2 | 0 | 0% | 1 |

Posture (Hadur's M records, 267 rounds): 164967 melee ticks, 37729 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 58 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 58 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 1.

Targeting waves (267 rounds): 57567 sent, 50980 reached their opponent, 8049 virtual hits (15.8% of those reached).

## Melee bench: F26

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 338 over 8 battles (42.3 per battle, most in one battle 48). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.3 | 94.9 | 222 / 280 | 1.46 | 22.2% | 55894 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 22.2% | 222 |
| ak.Fermat 2.0 | 2.3 | 14.1% | 23 |
| shu.nitro.LENIN .T34 | 3.1 | 12.4% | 17 |
| lrem.Spectre 0.4.4 | 3.6 | 11.7% | 6 |
| js.PinBall 1.6 | 5.0 | 10.5% | 5 |
| jaybot.adv.bots.JayBot 2.0 | 6.0 | 9.7% | 5 |
| gh.mini.GrubbmOne 1.0 | 7.1 | 7.8% | 2 |
| fullsail.LaxativeTeaTwo 1.0 | 7.9 | 6.6% | 0 |
| sample.SpinBot 1.0 | 9.0 | 3.7% | 0 |
| logiblocs.SittingDroid 1.0 | 10.0 | 1.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.2 | 91.7 | 27 / 35 | 6723 |
| 2 | 1 | 73.1 | 94.3 | 28 / 35 | 6991 |
| 3 | 1 | 73.3 | 94.3 | 28 / 35 | 7102 |
| 4 | 1 | 73.1 | 95.2 | 27 / 35 | 6683 |
| 5 | 1 | 73.7 | 95.6 | 27 / 35 | 7241 |
| 6 | 1 | 73.5 | 94.9 | 27 / 35 | 7219 |
| 7 | 1 | 74.4 | 99.4 | 33 / 35 | 7241 |
| 8 | 1 | 72.6 | 93.7 | 25 / 35 | 6694 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| ak.Fermat 2.0 | 83 | 86% |
| shu.nitro.LENIN .T34 | 72 | 93% |
| lrem.Spectre 0.4.4 | 59 | 97% |
| jaybot.adv.bots.JayBot 2.0 | 17 | 82% |
| js.PinBall 1.6 | 11 | 91% |
| gh.mini.GrubbmOne 1.0 | 2 | 100% |
| fullsail.LaxativeTeaTwo 1.0 | 1 | 100% |

Hadur died in 58 of 280 rounds, at a mean tick of 915. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| ak.Fermat 2.0 | 16 | 28% | 86 |
| shu.nitro.LENIN .T34 | 15 | 26% | 82 |
| lrem.Spectre 0.4.4 | 11 | 19% | 57 |
| jaybot.adv.bots.JayBot 2.0 | 9 | 16% | 26 |
| js.PinBall 1.6 | 5 | 9% | 17 |
| gh.mini.GrubbmOne 1.0 | 2 | 3% | 7 |
| fullsail.LaxativeTeaTwo 1.0 | 0 | 0% | 4 |

Posture (Hadur's M records, 265 rounds): 203929 melee ticks, 70406 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 41 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 41 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 64531 sent, 58051 reached their opponent, 13327 virtual hits (23.0% of those reached).

## Melee bench: F27

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 313 over 8 battles (39.1 per battle, most in one battle 49). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.4 | 90.7 | 223 / 280 | 1.84 | 20.5% | 42951 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 20.5% | 223 |
| mk.Alpha 0.2.1 | 2.0 | 13.8% | 27 |
| EH.Eagle 1.0.6 | 4.1 | 10.5% | 5 |
| sheldor.melee.nano.TestMelee 0.1 | 4.3 | 10.1% | 10 |
| techdude.kombat.FlamingKombat 1.5 | 5.9 | 8.9% | 3 |
| wee.Gem 1.8.4 | 6.3 | 8.4% | 10 |
| throxbot.ThroxBot 0.1 | 6.5 | 8.5% | 1 |
| joe.ADinosaur 1.0 | 6.9 | 8.6% | 1 |
| caimano.Furia_Ceca 0.22 | 8.3 | 6.8% | 0 |
| cs.Grudge 1.0 | 9.9 | 4.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.5 | 94.0 | 31 / 35 | 5451 |
| 2 | 1 | 70.6 | 91.1 | 27 / 35 | 5390 |
| 3 | 1 | 71.3 | 95.6 | 30 / 35 | 5200 |
| 4 | 1 | 71.5 | 94.0 | 29 / 35 | 5587 |
| 5 | 1 | 72.2 | 97.5 | 31 / 35 | 5491 |
| 6 | 1 | 71.3 | 94.3 | 30 / 35 | 5390 |
| 7 | 1 | 63.6 | 64.8 | 16 / 35 | 5125 |
| 8 | 1 | 71.2 | 94.6 | 29 / 35 | 5317 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| mk.Alpha 0.2.1 | 137 | 96% |
| EH.Eagle 1.0.6 | 43 | 100% |
| throxbot.ThroxBot 0.1 | 16 | 100% |
| sheldor.melee.nano.TestMelee 0.1 | 11 | 73% |
| wee.Gem 1.8.4 | 8 | 100% |
| joe.ADinosaur 1.0 | 7 | 100% |
| techdude.kombat.FlamingKombat 1.5 | 6 | 100% |
| caimano.Furia_Ceca 0.22 | 3 | 100% |
| cs.Grudge 1.0 | 1 | 100% |

Hadur died in 57 of 280 rounds, at a mean tick of 567. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| mk.Alpha 0.2.1 | 14 | 25% | 105 |
| sheldor.melee.nano.TestMelee 0.1 | 9 | 16% | 29 |
| cs.Grudge 1.0 | 8 | 14% | 9 |
| joe.ADinosaur 1.0 | 7 | 12% | 22 |
| EH.Eagle 1.0.6 | 5 | 9% | 48 |
| caimano.Furia_Ceca 0.22 | 5 | 9% | 9 |
| throxbot.ThroxBot 0.1 | 4 | 7% | 17 |
| techdude.kombat.FlamingKombat 1.5 | 3 | 5% | 19 |
| wee.Gem 1.8.4 | 2 | 4% | 19 |

Posture (Hadur's M records, 267 rounds): 165588 melee ticks, 52531 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 40 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 40 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 54100 sent, 47519 reached their opponent, 10900 virtual hits (22.9% of those reached).

## Melee bench: F28

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 312 over 8 battles (39.0 per battle, most in one battle 48). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.6 | 89.9 | 186 / 280 | 1.91 | 19.0% | 34713 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 19.0% | 186 |
| kid.test.NightFox .2 | 2.0 | 14.3% | 23 |
| uji.Antique 1.0 | 3.4 | 11.8% | 34 |
| qohnil.blot.BlotBot 3.61 | 4.1 | 10.7% | 17 |
| pfvicm.Sobieski 7.2.3b | 4.5 | 10.7% | 5 |
| amk.ChumbaWumba 0.3 | 6.4 | 8.3% | 3 |
| ahr.ice.Ice 1.0.2 | 6.9 | 8.2% | 8 |
| matt.advanced.Katana 1.0 | 8.4 | 6.3% | 3 |
| stelo.Lifestealer 1.0 | 8.5 | 5.8% | 1 |
| stelo.PianistNano 1.2 | 9.9 | 4.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.6 | 90.8 | 23 / 35 | 4887 |
| 2 | 1 | 67.7 | 88.9 | 20 / 35 | 4096 |
| 3 | 1 | 70.4 | 93.7 | 27 / 35 | 4918 |
| 4 | 1 | 68.6 | 90.5 | 23 / 35 | 4235 |
| 5 | 1 | 68.3 | 88.9 | 24 / 35 | 4232 |
| 6 | 1 | 69.0 | 92.4 | 24 / 35 | 4131 |
| 7 | 1 | 66.5 | 81.9 | 22 / 35 | 4225 |
| 8 | 1 | 68.6 | 92.4 | 23 / 35 | 3989 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kid.test.NightFox .2 | 98 | 93% |
| uji.Antique 1.0 | 54 | 87% |
| qohnil.blot.BlotBot 3.61 | 22 | 82% |
| pfvicm.Sobieski 7.2.3b | 15 | 93% |
| amk.ChumbaWumba 0.3 | 11 | 73% |
| ahr.ice.Ice 1.0.2 | 7 | 43% |
| matt.advanced.Katana 1.0 | 6 | 67% |
| stelo.Lifestealer 1.0 | 1 | 0% |
| stelo.PianistNano 1.2 | 1 | 100% |

Hadur died in 94 of 280 rounds, at a mean tick of 688. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| uji.Antique 1.0 | 24 | 26% | 77 |
| pfvicm.Sobieski 7.2.3b | 21 | 22% | 34 |
| kid.test.NightFox .2 | 14 | 15% | 54 |
| amk.ChumbaWumba 0.3 | 12 | 13% | 26 |
| qohnil.blot.BlotBot 3.61 | 9 | 10% | 43 |
| ahr.ice.Ice 1.0.2 | 9 | 10% | 21 |
| matt.advanced.Katana 1.0 | 2 | 2% | 11 |
| stelo.Lifestealer 1.0 | 2 | 2% | 5 |
| stelo.PianistNano 1.2 | 1 | 1% | 5 |

Posture (Hadur's M records, 265 rounds): 167997 melee ticks, 48447 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 41 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 41 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 55874 sent, 49276 reached their opponent, 6572 virtual hits (13.3% of those reached).

## Melee bench: F29

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 296 over 8 battles (37.0 per battle, most in one battle 45). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.6 | 90.6 | 185 / 280 | 1.85 | 20.0% | 39264 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 20.0% | 185 |
| zyx.mega.YersiniaPestis 3.1 | 2.5 | 14.8% | 46 |
| deewiant.Anomaly 0.2 | 2.6 | 14.3% | 33 |
| myl.micro.Troodon 1.10 | 4.3 | 11.8% | 7 |
| jok.PheonixM 0.1.2 | 4.6 | 11.0% | 6 |
| ph.melee.ArcherME 0.3 | 6.0 | 8.2% | 0 |
| fullsail.TimbotNoPrediction 1.0 | 7.3 | 6.2% | 0 |
| DBall.Anarchy 0.1 | 8.3 | 5.3% | 1 |
| ap.Frederick 1.1 | 8.6 | 4.7% | 2 |
| jangs.ns51 1.0 | 9.9 | 3.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.9 | 87.0 | 18 / 35 | 4452 |
| 2 | 1 | 72.2 | 93.0 | 27 / 35 | 5437 |
| 3 | 1 | 71.0 | 91.7 | 24 / 35 | 4918 |
| 4 | 1 | 70.5 | 89.8 | 24 / 35 | 5007 |
| 5 | 1 | 70.6 | 89.8 | 25 / 35 | 4842 |
| 6 | 1 | 71.6 | 95.2 | 25 / 35 | 5131 |
| 7 | 1 | 70.0 | 89.8 | 20 / 35 | 4634 |
| 8 | 1 | 70.3 | 88.3 | 22 / 35 | 4843 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| deewiant.Anomaly 0.2 | 71 | 90% |
| zyx.mega.YersiniaPestis 3.1 | 62 | 79% |
| jok.PheonixM 0.1.2 | 38 | 89% |
| myl.micro.Troodon 1.10 | 33 | 97% |
| ap.Frederick 1.1 | 2 | 100% |
| fullsail.TimbotNoPrediction 1.0 | 2 | 100% |
| jangs.ns51 1.0 | 1 | 100% |
| ph.melee.ArcherME 0.3 | 1 | 100% |

Hadur died in 97 of 280 rounds, at a mean tick of 930. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| deewiant.Anomaly 0.2 | 33 | 34% | 97 |
| zyx.mega.YersiniaPestis 3.1 | 32 | 33% | 90 |
| myl.micro.Troodon 1.10 | 14 | 14% | 39 |
| jok.PheonixM 0.1.2 | 13 | 13% | 39 |
| fullsail.TimbotNoPrediction 1.0 | 2 | 2% | 4 |
| DBall.Anarchy 0.1 | 1 | 1% | 6 |
| ph.melee.ArcherME 0.3 | 1 | 1% | 5 |
| ap.Frederick 1.1 | 1 | 1% | 0 |

Posture (Hadur's M records, 264 rounds): 214603 melee ticks, 89830 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 47 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 47 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 68596 sent, 62067 reached their opponent, 8724 virtual hits (14.1% of those reached).

## Melee bench: F30

hadur117.Hadur 3.27aa against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 250 over 8 battles (31.3 per battle, most in one battle 45). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 65.8 | 81.2 | 109 / 280 | 2.51 | 18.6% | 33783 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 18.6% | 109 |
| darkcanuck.B26354 1.06 | 2.3 | 15.4% | 70 |
| stelo.PastFuture 2.3.2 | 2.9 | 14.5% | 41 |
| oog.melee.Capulet 1.2 | 3.9 | 13.4% | 36 |
| intruder.PrairieWolf 2.61 | 5.3 | 10.0% | 10 |
| tripphippy.Alice 1.1 | 6.3 | 9.1% | 10 |
| fowl3628800.LightningBolt 2.6.0 | 7.1 | 8.1% | 4 |
| ntc.Opposite 1.5 | 7.4 | 8.0% | 0 |
| GarmBox.Anger 1.0 | 9.0 | 3.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.4 | 88.2 | 17 / 35 | 4605 |
| 2 | 1 | 66.7 | 82.9 | 13 / 35 | 4656 |
| 3 | 1 | 65.5 | 79.3 | 13 / 35 | 4286 |
| 4 | 1 | 65.2 | 80.4 | 13 / 35 | 4095 |
| 5 | 1 | 65.8 | 78.9 | 15 / 35 | 4226 |
| 6 | 1 | 67.1 | 86.1 | 15 / 35 | 4176 |
| 7 | 1 | 63.0 | 75.0 | 9 / 35 | 3686 |
| 8 | 1 | 65.0 | 78.6 | 14 / 35 | 4053 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| darkcanuck.B26354 1.06 | 54 | 65% |
| oog.melee.Capulet 1.2 | 44 | 55% |
| stelo.PastFuture 2.3.2 | 39 | 59% |
| intruder.PrairieWolf 2.61 | 18 | 89% |
| fowl3628800.LightningBolt 2.6.0 | 10 | 90% |
| tripphippy.Alice 1.1 | 4 | 25% |
| ntc.Opposite 1.5 | 1 | 100% |

Hadur died in 171 of 280 rounds, at a mean tick of 906. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| darkcanuck.B26354 1.06 | 45 | 26% | 80 |
| stelo.PastFuture 2.3.2 | 42 | 25% | 57 |
| oog.melee.Capulet 1.2 | 34 | 20% | 65 |
| tripphippy.Alice 1.1 | 21 | 12% | 24 |
| intruder.PrairieWolf 2.61 | 13 | 8% | 30 |
| fowl3628800.LightningBolt 2.6.0 | 8 | 5% | 14 |
| ntc.Opposite 1.5 | 7 | 4% | 9 |
| GarmBox.Anger 1.0 | 1 | 1% | 1 |

Posture (Hadur's M records, 268 rounds): 212971 melee ticks, 62863 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 49 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (268 rounds): longest scan gap while four or more were alive 49 ticks (268 rounds over 8); rounds whose longest gap at any count was over 8: 268; robots dropped as dead without a death event: 0.

Targeting waves (268 rounds): 61278 sent, 55351 reached their opponent, 8914 virtual hits (16.1% of those reached).

## Melee bench: F31

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 278 over 8 battles (34.8 per battle, most in one battle 49). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 65.7 | 80.8 | 101 / 280 | 2.73 | 16.5% | 31423 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| abc.Shadow 3.84i | 1.3 | 18.1% | 108 |
| hadur117.Hadur 3.27aa | 1.8 | 16.5% | 101 |
| gh.mini.Griezel 0.2 | 3.0 | 13.1% | 47 |
| d414.nano.Quantum 1.0.0 | 4.5 | 11.1% | 8 |
| spinnercat.micro.Tyger 0.1 | 4.5 | 11.1% | 7 |
| gh.nano.Grofvuil 0.2 | 6.4 | 8.2% | 3 |
| timmit.nano.TimDog 0.33 | 6.9 | 6.8% | 4 |
| Gecko.ultimateGeckoBot 1.0 | 8.3 | 5.5% | 0 |
| fm.mammillarias 1.3 | 9.1 | 4.9% | 0 |
| tlp.ThreeLeggedPig 1 | 9.4 | 4.7% | 2 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 64.6 | 79.0 | 9 / 35 | 3749 |
| 2 | 2 | 64.0 | 79.0 | 11 / 35 | 3657 |
| 3 | 1 | 69.1 | 90.8 | 18 / 35 | 4257 |
| 4 | 2 | 64.2 | 76.5 | 11 / 35 | 3920 |
| 5 | 2 | 65.3 | 75.9 | 12 / 35 | 4130 |
| 6 | 2 | 65.9 | 81.6 | 13 / 35 | 3635 |
| 7 | 2 | 64.0 | 74.9 | 10 / 35 | 3818 |
| 8 | 1 | 68.0 | 88.3 | 17 / 35 | 4257 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| abc.Shadow 3.84i | 80 | 55% |
| gh.mini.Griezel 0.2 | 47 | 68% |
| d414.nano.Quantum 1.0.0 | 18 | 78% |
| spinnercat.micro.Tyger 0.1 | 8 | 63% |
| gh.nano.Grofvuil 0.2 | 2 | 100% |
| Gecko.ultimateGeckoBot 1.0 | 2 | 100% |
| timmit.nano.TimDog 0.33 | 1 | 100% |
| fm.mammillarias 1.3 | 1 | 100% |
| tlp.ThreeLeggedPig 1 | 1 | 0% |

Hadur died in 179 of 280 rounds, at a mean tick of 812. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| abc.Shadow 3.84i | 75 | 42% | 118 |
| gh.mini.Griezel 0.2 | 38 | 21% | 74 |
| spinnercat.micro.Tyger 0.1 | 22 | 12% | 25 |
| d414.nano.Quantum 1.0.0 | 16 | 9% | 27 |
| gh.nano.Grofvuil 0.2 | 11 | 6% | 18 |
| timmit.nano.TimDog 0.33 | 8 | 4% | 8 |
| Gecko.ultimateGeckoBot 1.0 | 6 | 3% | 7 |
| fm.mammillarias 1.3 | 2 | 1% | 2 |
| tlp.ThreeLeggedPig 1 | 1 | 1% | 1 |

Posture (Hadur's M records, 268 rounds): 199499 melee ticks, 54241 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 41 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (268 rounds): longest scan gap while four or more were alive 41 ticks (268 rounds over 8); rounds whose longest gap at any count was over 8: 268; robots dropped as dead without a death event: 0.

Targeting waves (268 rounds): 63898 sent, 57196 reached their opponent, 8893 virtual hits (15.5% of those reached).

## Melee bench: F32

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 320 over 8 battles (40.0 per battle, most in one battle 55). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.6 | 92.4 | 201 / 280 | 1.69 | 19.8% | 39175 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 19.8% | 201 |
| kawigi.sbf.FloodHT 0.9.2 | 2.0 | 14.2% | 38 |
| apc.botM 3.0 | 3.3 | 11.9% | 18 |
| lxx.ConceptA 0.8 | 4.3 | 10.7% | 5 |
| vjik.UnViolation 1.1 | 4.8 | 10.0% | 11 |
| bayen.UbaMicro 1.4 | 5.9 | 8.7% | 1 |
| yk.JahMicro 1.0 | 7.9 | 6.6% | 5 |
| panzer.Panzer 0.2 | 8.0 | 6.9% | 1 |
| conscience.Electron 1.3g | 8.1 | 6.6% | 0 |
| donjezza.Jezza 1.0 | 9.9 | 4.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.2 | 92.7 | 25 / 35 | 5306 |
| 2 | 1 | 70.7 | 95.9 | 28 / 35 | 4993 |
| 3 | 1 | 67.9 | 85.4 | 21 / 35 | 4688 |
| 4 | 1 | 69.5 | 94.3 | 25 / 35 | 4557 |
| 5 | 1 | 69.2 | 91.1 | 24 / 35 | 4698 |
| 6 | 1 | 69.4 | 93.3 | 25 / 35 | 4808 |
| 7 | 1 | 70.0 | 94.0 | 26 / 35 | 5010 |
| 8 | 1 | 70.2 | 92.4 | 27 / 35 | 5115 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kawigi.sbf.FloodHT 0.9.2 | 124 | 78% |
| apc.botM 3.0 | 51 | 84% |
| lxx.ConceptA 0.8 | 22 | 91% |
| vjik.UnViolation 1.1 | 19 | 89% |
| yk.JahMicro 1.0 | 10 | 70% |
| bayen.UbaMicro 1.4 | 9 | 89% |
| donjezza.Jezza 1.0 | 5 | 100% |
| panzer.Panzer 0.2 | 3 | 100% |
| conscience.Electron 1.3g | 1 | 100% |

Hadur died in 79 of 280 rounds, at a mean tick of 766. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kawigi.sbf.FloodHT 0.9.2 | 26 | 33% | 110 |
| apc.botM 3.0 | 15 | 19% | 62 |
| lxx.ConceptA 0.8 | 11 | 14% | 31 |
| bayen.UbaMicro 1.4 | 9 | 11% | 16 |
| vjik.UnViolation 1.1 | 7 | 9% | 34 |
| yk.JahMicro 1.0 | 7 | 9% | 14 |
| panzer.Panzer 0.2 | 3 | 4% | 5 |
| conscience.Electron 1.3g | 1 | 1% | 6 |
| donjezza.Jezza 1.0 | 0 | 0% | 2 |

Posture (Hadur's M records, 264 rounds): 161329 melee ticks, 86101 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 55 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 55 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 54219 sent, 47548 reached their opponent, 8390 virtual hits (17.6% of those reached).

## Melee bench: F33

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 316 over 8 battles (39.5 per battle, most in one battle 45). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.2 | 90.1 | 171 / 280 | 1.89 | 19.8% | 40943 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 19.8% | 171 |
| maribo.Quester 0.3 | 2.0 | 15.7% | 43 |
| sheldor.melee.nano.NaturalScience 1.2.1 | 3.3 | 12.5% | 22 |
| gre.svman4.Leonidas 1.3.2 | 4.3 | 11.2% | 16 |
| labg.Cataclysm 2.05 | 4.8 | 10.2% | 18 |
| baal.nano.N 1.42 | 5.9 | 9.2% | 0 |
| kinsen.melee.Angsaichmophobia 1.8c | 6.9 | 8.0% | 6 |
| zyx.micro.Ant 1.1 | 8.5 | 5.2% | 1 |
| sanja.First 0.1 | 8.5 | 5.2% | 3 |
| com.blogspot.malinkody.DestrobotMalin 1.0 | 10.0 | 3.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.8 | 91.1 | 24 / 35 | 5133 |
| 2 | 1 | 70.0 | 89.2 | 19 / 35 | 5314 |
| 3 | 1 | 70.2 | 88.6 | 20 / 35 | 5437 |
| 4 | 1 | 70.8 | 93.0 | 21 / 35 | 5085 |
| 5 | 1 | 70.7 | 91.1 | 23 / 35 | 5168 |
| 6 | 1 | 69.4 | 90.2 | 20 / 35 | 4730 |
| 7 | 1 | 69.4 | 88.3 | 21 / 35 | 4709 |
| 8 | 1 | 70.8 | 89.5 | 23 / 35 | 5367 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| maribo.Quester 0.3 | 100 | 86% |
| sheldor.melee.nano.NaturalScience 1.2.1 | 46 | 83% |
| gre.svman4.Leonidas 1.3.2 | 25 | 88% |
| labg.Cataclysm 2.05 | 21 | 76% |
| kinsen.melee.Angsaichmophobia 1.8c | 8 | 63% |
| baal.nano.N 1.42 | 3 | 100% |
| sanja.First 0.1 | 2 | 50% |
| zyx.micro.Ant 1.1 | 1 | 0% |

Hadur died in 109 of 280 rounds, at a mean tick of 1000. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| maribo.Quester 0.3 | 37 | 34% | 108 |
| gre.svman4.Leonidas 1.3.2 | 22 | 20% | 39 |
| sheldor.melee.nano.NaturalScience 1.2.1 | 19 | 17% | 59 |
| labg.Cataclysm 2.05 | 15 | 14% | 39 |
| kinsen.melee.Angsaichmophobia 1.8c | 7 | 6% | 9 |
| baal.nano.N 1.42 | 5 | 5% | 15 |
| sanja.First 0.1 | 2 | 2% | 6 |
| zyx.micro.Ant 1.1 | 1 | 1% | 3 |
| com.blogspot.malinkody.DestrobotMalin 1.0 | 1 | 1% | 1 |

Posture (Hadur's M records, 264 rounds): 224577 melee ticks, 66717 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 57 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 57 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 70156 sent, 63694 reached their opponent, 8712 virtual hits (13.7% of those reached).

## Melee bench: F34

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 230 over 8 battles (28.8 per battle, most in one battle 38). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.8 | 90.5 | 150 / 280 | 1.86 | 19.7% | 44970 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 19.7% | 150 |
| kid.Gladiator .7.2 | 2.4 | 16.2% | 45 |
| stelo.Spread 0.9 | 2.6 | 16.1% | 68 |
| jcs.Seth 1.8 | 4.1 | 11.5% | 17 |
| tcf.Reach 3 | 5.0 | 10.0% | 1 |
| cli.Dancer 1.1 | 5.9 | 9.2% | 1 |
| ratosh.Wesco 1.4 | 7.0 | 6.8% | 0 |
| amk.Punbot.Punbot 0.01 | 8.0 | 4.7% | 0 |
| sample.VelociRobot 1.0 | 9.3 | 3.3% | 0 |
| sample.RamFire 1.0 | 9.8 | 2.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.2 | 90.5 | 20 / 35 | 5748 |
| 2 | 1 | 70.6 | 91.4 | 19 / 35 | 5492 |
| 3 | 1 | 71.1 | 90.8 | 21 / 35 | 5677 |
| 4 | 1 | 71.2 | 89.5 | 20 / 35 | 5910 |
| 5 | 1 | 70.6 | 91.4 | 19 / 35 | 5437 |
| 6 | 1 | 69.5 | 85.7 | 15 / 35 | 5302 |
| 7 | 1 | 71.9 | 93.7 | 20 / 35 | 6195 |
| 8 | 1 | 70.0 | 90.8 | 16 / 35 | 5209 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| stelo.Spread 0.9 | 95 | 67% |
| kid.Gladiator .7.2 | 84 | 75% |
| jcs.Seth 1.8 | 24 | 67% |
| tcf.Reach 3 | 4 | 75% |
| ratosh.Wesco 1.4 | 2 | 100% |
| cli.Dancer 1.1 | 2 | 50% |
| sample.VelociRobot 1.0 | 1 | 100% |

Hadur died in 132 of 280 rounds, at a mean tick of 1082. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| stelo.Spread 0.9 | 56 | 42% | 123 |
| kid.Gladiator .7.2 | 49 | 37% | 99 |
| jcs.Seth 1.8 | 16 | 12% | 34 |
| tcf.Reach 3 | 4 | 3% | 9 |
| ratosh.Wesco 1.4 | 3 | 2% | 7 |
| cli.Dancer 1.1 | 2 | 2% | 7 |
| sample.VelociRobot 1.0 | 0 | 0% | 1 |
2 death(s) with no robot to name.

Posture (Hadur's M records, 269 rounds): 225815 melee ticks, 113656 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 80 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (269 rounds): longest scan gap while four or more were alive 80 ticks (269 rounds over 8); rounds whose longest gap at any count was over 8: 269; robots dropped as dead without a death event: 1.

Targeting waves (269 rounds): 67875 sent, 61229 reached their opponent, 9657 virtual hits (15.8% of those reached).

## Melee bench: F35

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 241 over 8 battles (30.1 per battle, most in one battle 37). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.0 | 85.8 | 106 / 280 | 2.28 | 17.3% | 32808 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| cz.libors.Ogi v1 | 1.3 | 18.6% | 148 |
| hadur117.Hadur 3.27aa | 1.8 | 17.3% | 106 |
| gh.mini.Gruwel 0.9 | 3.5 | 12.7% | 18 |
| dmh.robocode.robot.BlackDeath 9.2 | 3.9 | 11.8% | 7 |
| rz.HawkOnFire 0.1 | 4.6 | 11.4% | 5 |
| wit.Chuliath 1.0 | 6.4 | 6.9% | 0 |
| amk.ShizzleStiX.ShizzleStiX 0.6 | 7.5 | 6.3% | 0 |
| myl.nano.KomoriNinja 1.1 | 7.9 | 5.3% | 0 |
| stelo.MyAgileRobot 0.2 | 8.6 | 5.1% | 0 |
| dans.Cinnamon 1.2 | 9.6 | 4.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 66.7 | 85.1 | 10 / 35 | 3989 |
| 2 | 2 | 66.3 | 84.1 | 13 / 35 | 3884 |
| 3 | 2 | 66.9 | 86.3 | 10 / 35 | 4248 |
| 4 | 1 | 66.8 | 85.7 | 11 / 35 | 4069 |
| 5 | 2 | 67.3 | 87.0 | 14 / 35 | 4203 |
| 6 | 2 | 67.6 | 84.1 | 16 / 35 | 4564 |
| 7 | 1 | 67.8 | 88.3 | 18 / 35 | 3995 |
| 8 | 2 | 66.6 | 85.7 | 14 / 35 | 3856 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| cz.libors.Ogi v1 | 121 | 42% |
| gh.mini.Gruwel 0.9 | 25 | 80% |
| dmh.robocode.robot.BlackDeath 9.2 | 22 | 86% |
| rz.HawkOnFire 0.1 | 18 | 89% |

Hadur died in 177 of 280 rounds, at a mean tick of 1072. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| cz.libors.Ogi v1 | 98 | 55% | 158 |
| gh.mini.Gruwel 0.9 | 29 | 16% | 50 |
| dmh.robocode.robot.BlackDeath 9.2 | 18 | 10% | 31 |
| rz.HawkOnFire 0.1 | 16 | 9% | 25 |
| amk.ShizzleStiX.ShizzleStiX 0.6 | 8 | 5% | 8 |
| stelo.MyAgileRobot 0.2 | 2 | 1% | 2 |
| dans.Cinnamon 1.2 | 1 | 1% | 3 |
| wit.Chuliath 1.0 | 1 | 1% | 2 |
| myl.nano.KomoriNinja 1.1 | 1 | 1% | 1 |
3 death(s) with no robot to name.

Posture (Hadur's M records, 267 rounds): 195183 melee ticks, 130516 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 49 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 49 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 58743 sent, 51946 reached their opponent, 7584 virtual hits (14.6% of those reached).

## Melee bench: F36

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 380 over 8 battles (47.5 per battle, most in one battle 55). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.7 | 92.8 | 213 / 280 | 1.65 | 21.3% | 46861 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 21.3% | 213 |
| bzdp.Pansy 2.1 | 2.6 | 12.3% | 18 |
| alpha.RainingFire 1.0 | 2.6 | 12.3% | 21 |
| bvh.micro.Freya 0.3 | 4.5 | 10.5% | 4 |
| mz.Cork 0.1 | 5.0 | 10.4% | 14 |
| bvh.mini.Fenrir 0.39 | 5.8 | 9.8% | 6 |
| m3thos.Eva02 0.7.1 | 6.5 | 9.3% | 4 |
| squidM.TentalceMeleeNano 1.1 | 8.3 | 5.6% | 0 |
| dl.BetterWalls 1.0 | 8.8 | 5.0% | 0 |
| sample.MyFirstRobot 1.0 | 10.0 | 3.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.5 | 94.3 | 28 / 35 | 6217 |
| 2 | 1 | 71.1 | 89.8 | 25 / 35 | 5958 |
| 3 | 1 | 72.3 | 96.5 | 29 / 35 | 5528 |
| 4 | 1 | 71.4 | 91.7 | 28 / 35 | 5639 |
| 5 | 1 | 69.9 | 88.3 | 20 / 35 | 5620 |
| 6 | 1 | 73.2 | 95.2 | 30 / 35 | 6385 |
| 7 | 1 | 72.3 | 94.9 | 30 / 35 | 5959 |
| 8 | 1 | 70.8 | 91.4 | 23 / 35 | 5555 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| bzdp.Pansy 2.1 | 60 | 95% |
| bvh.micro.Freya 0.3 | 55 | 100% |
| alpha.RainingFire 1.0 | 41 | 80% |
| mz.Cork 0.1 | 30 | 80% |
| m3thos.Eva02 0.7.1 | 21 | 86% |
| bvh.mini.Fenrir 0.39 | 20 | 85% |
| sample.MyFirstRobot 1.0 | 4 | 100% |
| squidM.TentalceMeleeNano 1.1 | 3 | 100% |
| dl.BetterWalls 1.0 | 2 | 100% |

Hadur died in 68 of 280 rounds, at a mean tick of 773. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| alpha.RainingFire 1.0 | 19 | 28% | 58 |
| bvh.mini.Fenrir 0.39 | 16 | 24% | 26 |
| bzdp.Pansy 2.1 | 12 | 18% | 65 |
| bvh.micro.Freya 0.3 | 6 | 9% | 40 |
| mz.Cork 0.1 | 6 | 9% | 39 |
| m3thos.Eva02 0.7.1 | 5 | 7% | 27 |
| dl.BetterWalls 1.0 | 2 | 3% | 15 |
| squidM.TentalceMeleeNano 1.1 | 2 | 3% | 6 |
| sample.MyFirstRobot 1.0 | 0 | 0% | 2 |

Posture (Hadur's M records, 264 rounds): 183385 melee ticks, 62846 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 47 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 47 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 62315 sent, 56178 reached their opponent, 10959 virtual hits (19.5% of those reached).

## Melee bench: F37

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 369 over 8 battles (46.1 per battle, most in one battle 57). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.8 | 89.0 | 214 / 280 | 1.99 | 19.6% | 46423 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 19.6% | 214 |
| com.syncleus.robocode.Dreadnaught 0.1 | 3.3 | 10.7% | 10 |
| germ.TheMind .2 | 3.8 | 10.0% | 9 |
| agrach.Dalek 1.0 | 4.5 | 9.4% | 17 |
| EBBU.Sim2 1.02 | 4.6 | 9.5% | 3 |
| stelo.UntouchableNano 1.3 | 6.1 | 8.8% | 12 |
| mn.nano.perceptual.Impact 1.3.0 | 6.6 | 8.6% | 2 |
| lmk.ACPFinal 0.1 | 7.9 | 8.1% | 3 |
| mb.Beast 0.1 | 8.1 | 8.0% | 5 |
| skm.Ryubot 1.0 | 9.1 | 7.3% | 5 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.6 | 95.6 | 31 / 35 | 6063 |
| 2 | 1 | 68.1 | 89.2 | 25 / 35 | 5482 |
| 3 | 1 | 70.0 | 91.4 | 30 / 35 | 5849 |
| 4 | 1 | 67.1 | 82.9 | 24 / 35 | 5609 |
| 5 | 1 | 67.8 | 85.4 | 25 / 35 | 5729 |
| 6 | 1 | 67.1 | 83.2 | 24 / 35 | 5531 |
| 7 | 1 | 70.1 | 93.3 | 25 / 35 | 6294 |
| 8 | 1 | 69.7 | 90.8 | 30 / 35 | 5866 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| com.syncleus.robocode.Dreadnaught 0.1 | 36 | 97% |
| germ.TheMind .2 | 36 | 100% |
| agrach.Dalek 1.0 | 35 | 97% |
| mb.Beast 0.1 | 29 | 93% |
| stelo.UntouchableNano 1.3 | 27 | 85% |
| EBBU.Sim2 1.02 | 23 | 91% |
| skm.Ryubot 1.0 | 18 | 83% |
| lmk.ACPFinal 0.1 | 17 | 100% |
| mn.nano.perceptual.Impact 1.3.0 | 6 | 100% |

Hadur died in 66 of 280 rounds, at a mean tick of 406. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| mn.nano.perceptual.Impact 1.3.0 | 12 | 18% | 25 |
| com.syncleus.robocode.Dreadnaught 0.1 | 10 | 15% | 45 |
| stelo.UntouchableNano 1.3 | 9 | 14% | 34 |
| agrach.Dalek 1.0 | 8 | 12% | 53 |
| mb.Beast 0.1 | 8 | 12% | 32 |
| germ.TheMind .2 | 6 | 9% | 23 |
| EBBU.Sim2 1.02 | 5 | 8% | 31 |
| lmk.ACPFinal 0.1 | 5 | 8% | 27 |
| skm.Ryubot 1.0 | 3 | 5% | 8 |

Posture (Hadur's M records, 266 rounds): 124151 melee ticks, 33578 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 42 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 42 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 41505 sent, 35223 reached their opponent, 9938 virtual hits (28.2% of those reached).

## Melee bench: F38

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 337 over 8 battles (42.1 per battle, most in one battle 52). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.5 | 89.4 | 170 / 280 | 1.96 | 19.2% | 40148 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 19.2% | 170 |
| justin.Mallais 14.0 | 2.1 | 15.1% | 49 |
| bvh.mini.Freya 0.55 | 3.0 | 13.3% | 18 |
| bts.mega.Gnarly 1.4 | 4.3 | 11.3% | 25 |
| cs.Wren 1.0 | 5.3 | 10.3% | 5 |
| kdf.KoulDestroyer 1.0 | 5.5 | 9.6% | 11 |
| davidalves.net.DuelistNanoMelee 1.01 | 7.0 | 7.8% | 1 |
| kawigi.spare.SpareParts 0.7.6nosnd | 8.5 | 5.8% | 1 |
| matt.UnderDark3 2.4.34 | 8.9 | 4.1% | 0 |
| bzdp.BoxCar 2.0 | 9.5 | 3.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.7 | 88.6 | 24 / 35 | 5224 |
| 2 | 1 | 69.4 | 90.5 | 19 / 35 | 4967 |
| 3 | 1 | 70.6 | 91.7 | 24 / 35 | 5408 |
| 4 | 1 | 70.1 | 91.1 | 22 / 35 | 5174 |
| 5 | 1 | 68.1 | 87.3 | 18 / 35 | 4629 |
| 6 | 1 | 69.6 | 89.2 | 21 / 35 | 4969 |
| 7 | 1 | 68.1 | 84.8 | 19 / 35 | 4747 |
| 8 | 1 | 70.0 | 91.7 | 23 / 35 | 5030 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| justin.Mallais 14.0 | 101 | 82% |
| bvh.mini.Freya 0.55 | 41 | 85% |
| bts.mega.Gnarly 1.4 | 34 | 65% |
| cs.Wren 1.0 | 16 | 88% |
| kdf.KoulDestroyer 1.0 | 12 | 75% |
| kawigi.spare.SpareParts 0.7.6nosnd | 3 | 100% |
| davidalves.net.DuelistNanoMelee 1.01 | 2 | 100% |
| matt.UnderDark3 2.4.34 | 1 | 100% |

Hadur died in 110 of 280 rounds, at a mean tick of 743. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| justin.Mallais 14.0 | 43 | 39% | 121 |
| bts.mega.Gnarly 1.4 | 20 | 18% | 46 |
| bvh.mini.Freya 0.55 | 18 | 16% | 43 |
| cs.Wren 1.0 | 14 | 13% | 29 |
| kdf.KoulDestroyer 1.0 | 12 | 11% | 23 |
| matt.UnderDark3 2.4.34 | 2 | 2% | 2 |
| kawigi.spare.SpareParts 0.7.6nosnd | 1 | 1% | 5 |
| davidalves.net.DuelistNanoMelee 1.01 | 0 | 0% | 9 |

Posture (Hadur's M records, 266 rounds): 183056 melee ticks, 57849 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 39 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 39 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 58318 sent, 51351 reached their opponent, 10313 virtual hits (20.1% of those reached).

## Melee bench: F39

hadur117.Hadur 3.27aa against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 242 over 8 battles (30.3 per battle, most in one battle 45). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.5 | 93.7 | 208 / 280 | 1.51 | 23.2% | 46661 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 23.2% | 208 |
| bvh.fry.Freya 0.82 | 2.1 | 16.1% | 14 |
| az.Ololobot 0.2.4 | 2.9 | 14.4% | 49 |
| winamp32.micro.MicroMacro 1.0 | 4.6 | 9.6% | 5 |
| apollokidd.ApolloKidd 0.9 | 4.9 | 8.8% | 1 |
| gimp.GimpBot 0.1 | 5.6 | 8.7% | 1 |
| stelo.SoRobotNanoMelee 1.2 | 7.0 | 7.4% | 2 |
| whitesquare.robots.SkynetAdvanced 1.1 | 8.1 | 6.2% | 0 |
| dcs.Eater_of_Worlds 1.1.3-A | 8.8 | 5.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.4 | 95.0 | 28 / 35 | 6102 |
| 2 | 1 | 71.6 | 93.2 | 26 / 35 | 5867 |
| 3 | 1 | 70.3 | 88.6 | 21 / 35 | 5710 |
| 4 | 1 | 71.7 | 96.1 | 26 / 35 | 5752 |
| 5 | 1 | 71.5 | 95.0 | 28 / 35 | 5768 |
| 6 | 1 | 73.3 | 98.2 | 31 / 35 | 6270 |
| 7 | 1 | 71.5 | 93.2 | 27 / 35 | 5730 |
| 8 | 1 | 69.9 | 90.0 | 21 / 35 | 5462 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| az.Ololobot 0.2.4 | 108 | 76% |
| bvh.fry.Freya 0.82 | 94 | 94% |
| winamp32.micro.MicroMacro 1.0 | 16 | 88% |
| stelo.SoRobotNanoMelee 1.2 | 12 | 100% |
| gimp.GimpBot 0.1 | 6 | 83% |
| apollokidd.ApolloKidd 0.9 | 4 | 100% |
| whitesquare.robots.SkynetAdvanced 1.1 | 2 | 100% |
| dcs.Eater_of_Worlds 1.1.3-A | 1 | 100% |

Hadur died in 72 of 280 rounds, at a mean tick of 1099. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| az.Ololobot 0.2.4 | 35 | 49% | 126 |
| bvh.fry.Freya 0.82 | 23 | 32% | 92 |
| winamp32.micro.MicroMacro 1.0 | 7 | 10% | 22 |
| apollokidd.ApolloKidd 0.9 | 3 | 4% | 14 |
| gimp.GimpBot 0.1 | 3 | 4% | 11 |
| dcs.Eater_of_Worlds 1.1.3-A | 1 | 1% | 3 |
| whitesquare.robots.SkynetAdvanced 1.1 | 0 | 0% | 6 |
| stelo.SoRobotNanoMelee 1.2 | 0 | 0% | 4 |

Posture (Hadur's M records, 265 rounds): 205706 melee ticks, 119836 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 30 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 30 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 59236 sent, 53600 reached their opponent, 9328 virtual hits (17.4% of those reached).

## Melee bench: F40

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 335 over 8 battles (41.9 per battle, most in one battle 50). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.7 | 92.2 | 203 / 280 | 1.70 | 21.0% | 45696 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 21.0% | 203 |
| kawigi.mini.Coriantumr 1.1 | 2.0 | 14.3% | 23 |
| kano.gamma.KanoGamma 1.8 | 3.1 | 12.6% | 17 |
| mz.AntiGrav 1.0 | 4.1 | 11.2% | 11 |
| Polkwane.SmashMelee 1.0 | 5.5 | 10.1% | 9 |
| stelo.Randomness 1.0 | 6.0 | 9.1% | 12 |
| alpha.BlackIce 1.0 | 6.3 | 9.1% | 5 |
| amk.superstrike.SuperStrike 0.3 | 8.0 | 6.2% | 0 |
| testantiswapgun.AntiSwap 1.0 | 9.3 | 3.4% | 0 |
| sample.Corners 1.0 | 9.8 | 2.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.8 | 95.2 | 27 / 35 | 5786 |
| 2 | 1 | 71.0 | 91.1 | 24 / 35 | 5438 |
| 3 | 1 | 71.1 | 87.9 | 23 / 35 | 5867 |
| 4 | 1 | 71.2 | 90.8 | 25 / 35 | 5611 |
| 5 | 1 | 71.5 | 91.7 | 25 / 35 | 5450 |
| 6 | 1 | 72.7 | 96.5 | 28 / 35 | 5876 |
| 7 | 1 | 73.2 | 96.2 | 30 / 35 | 6107 |
| 8 | 1 | 70.5 | 88.3 | 21 / 35 | 5561 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kawigi.mini.Coriantumr 1.1 | 82 | 89% |
| kano.gamma.KanoGamma 1.8 | 69 | 94% |
| mz.AntiGrav 1.0 | 24 | 92% |
| stelo.Randomness 1.0 | 21 | 76% |
| Polkwane.SmashMelee 1.0 | 20 | 90% |
| alpha.BlackIce 1.0 | 6 | 100% |
| amk.superstrike.SuperStrike 0.3 | 3 | 100% |

Hadur died in 77 of 280 rounds, at a mean tick of 848. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kawigi.mini.Coriantumr 1.1 | 24 | 31% | 86 |
| Polkwane.SmashMelee 1.0 | 13 | 17% | 25 |
| stelo.Randomness 1.0 | 11 | 14% | 33 |
| mz.AntiGrav 1.0 | 11 | 14% | 31 |
| kano.gamma.KanoGamma 1.8 | 9 | 12% | 73 |
| alpha.BlackIce 1.0 | 6 | 8% | 18 |
| amk.superstrike.SuperStrike 0.3 | 3 | 4% | 10 |
| testantiswapgun.AntiSwap 1.0 | 0 | 0% | 2 |
| sample.Corners 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 265 rounds): 200965 melee ticks, 63283 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 97 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 97 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 63357 sent, 56738 reached their opponent, 11121 virtual hits (19.6% of those reached).

## Melee bench: F41

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 246 over 8 battles (30.8 per battle, most in one battle 34). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.1 | 90.5 | 178 / 280 | 1.86 | 19.6% | 39530 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 19.6% | 178 |
| eem.EvBotNG v12.8 | 2.0 | 15.0% | 60 |
| lessonz.robocode.Oz 0.5.0 | 3.6 | 12.5% | 19 |
| ary.Swarm 1.1 | 3.6 | 12.8% | 9 |
| simonton.nano.MeleeSeed 1.8 | 4.9 | 11.3% | 10 |
| shrub.Silver v048 | 5.9 | 8.9% | 4 |
| zyx.nano.Ant 1.1 | 7.0 | 7.2% | 0 |
| stelo.Mirror 1.1 | 8.4 | 5.3% | 0 |
| jsal.Jsalbot 1.0 | 8.6 | 5.2% | 1 |
| acogdev.alpha 0.2 | 10.0 | 2.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.5 | 92.7 | 23 / 35 | 5006 |
| 2 | 1 | 69.4 | 88.6 | 19 / 35 | 5068 |
| 3 | 1 | 70.0 | 89.8 | 22 / 35 | 4602 |
| 4 | 1 | 70.4 | 90.2 | 24 / 35 | 4931 |
| 5 | 1 | 70.6 | 91.4 | 22 / 35 | 5082 |
| 6 | 1 | 70.3 | 89.8 | 23 / 35 | 5174 |
| 7 | 1 | 70.3 | 91.4 | 22 / 35 | 4908 |
| 8 | 1 | 69.4 | 89.8 | 23 / 35 | 4759 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.EvBotNG v12.8 | 100 | 72% |
| lessonz.robocode.Oz 0.5.0 | 44 | 91% |
| ary.Swarm 1.1 | 35 | 100% |
| simonton.nano.MeleeSeed 1.8 | 28 | 96% |
| stelo.Mirror 1.1 | 3 | 100% |
| shrub.Silver v048 | 1 | 0% |
| zyx.nano.Ant 1.1 | 1 | 100% |

Hadur died in 104 of 280 rounds, at a mean tick of 990. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.EvBotNG v12.8 | 44 | 42% | 119 |
| ary.Swarm 1.1 | 19 | 18% | 47 |
| lessonz.robocode.Oz 0.5.0 | 16 | 15% | 41 |
| simonton.nano.MeleeSeed 1.8 | 15 | 14% | 48 |
| shrub.Silver v048 | 4 | 4% | 8 |
| zyx.nano.Ant 1.1 | 3 | 3% | 7 |
| stelo.Mirror 1.1 | 1 | 1% | 4 |
| jsal.Jsalbot 1.0 | 1 | 1% | 4 |
| acogdev.alpha 0.2 | 0 | 0% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 266 rounds): 199608 melee ticks, 104431 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 65 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 65 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 1.

Targeting waves (266 rounds): 63980 sent, 57256 reached their opponent, 8507 virtual hits (14.9% of those reached).

## Melee bench: F42

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 300 over 8 battles (37.5 per battle, most in one battle 45). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.5 | 92.5 | 210 / 280 | 1.68 | 21.0% | 48968 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 21.0% | 210 |
| wompi.Wallaby 5.1 | 2.0 | 15.3% | 42 |
| ara.Shera 0.88 | 3.5 | 12.8% | 13 |
| maribo.mini.MiniQuester 0.1 | 3.5 | 13.0% | 12 |
| amz.NanoClone 1.41 | 5.0 | 8.8% | 2 |
| dsw.StaticD 1.0 | 6.6 | 6.6% | 1 |
| stelo.MirrorMicro 1.0 | 7.5 | 6.0% | 1 |
| maribo.IotaCT 1.1 | 7.5 | 6.1% | 0 |
| mme.NikeEnhanced 2.0 | 8.5 | 5.6% | 0 |
| de.simpleworks.robocode.bots.swiBot 1.1 | 9.9 | 4.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.8 | 92.4 | 24 / 35 | 5956 |
| 2 | 1 | 71.2 | 90.8 | 23 / 35 | 5976 |
| 3 | 1 | 70.5 | 88.3 | 26 / 35 | 5945 |
| 4 | 1 | 71.8 | 92.7 | 26 / 35 | 6273 |
| 5 | 1 | 71.7 | 94.0 | 26 / 35 | 6100 |
| 6 | 1 | 71.7 | 94.0 | 30 / 35 | 5902 |
| 7 | 1 | 72.8 | 95.9 | 29 / 35 | 6620 |
| 8 | 1 | 71.5 | 92.1 | 26 / 35 | 6196 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| wompi.Wallaby 5.1 | 133 | 95% |
| maribo.mini.MiniQuester 0.1 | 51 | 98% |
| ara.Shera 0.88 | 28 | 82% |
| dsw.StaticD 1.0 | 5 | 100% |
| amz.NanoClone 1.41 | 4 | 50% |
| mme.NikeEnhanced 2.0 | 2 | 100% |
| de.simpleworks.robocode.bots.swiBot 1.1 | 1 | 100% |
| maribo.IotaCT 1.1 | 1 | 100% |

Hadur died in 71 of 280 rounds, at a mean tick of 861. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| ara.Shera 0.88 | 24 | 34% | 56 |
| wompi.Wallaby 5.1 | 22 | 31% | 129 |
| maribo.mini.MiniQuester 0.1 | 13 | 18% | 62 |
| amz.NanoClone 1.41 | 6 | 8% | 9 |
| mme.NikeEnhanced 2.0 | 3 | 4% | 4 |
| dsw.StaticD 1.0 | 2 | 3% | 9 |
| maribo.IotaCT 1.1 | 0 | 0% | 6 |
| de.simpleworks.robocode.bots.swiBot 1.1 | 0 | 0% | 3 |
| stelo.MirrorMicro 1.0 | 0 | 0% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 265 rounds): 210057 melee ticks, 66364 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 31 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 31 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 64821 sent, 58473 reached their opponent, 10997 virtual hits (18.8% of those reached).

## Melee bench: F43

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 246 over 8 battles (30.8 per battle, most in one battle 40). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.6 | 79.6 | 67 / 280 | 2.83 | 16.2% | 34315 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| jk.melee.Neuromancer 7.12 | 1.0 | 20.2% | 177 |
| hadur117.Hadur 3.27aa | 2.0 | 16.2% | 67 |
| brainfade.melee.Dusk 0.44 | 3.3 | 12.9% | 23 |
| dummy.micro.Sparrow 2.5 | 3.8 | 12.3% | 5 |
| wcsv.melee.EngineerMelee 0.1 | 5.3 | 10.0% | 7 |
| Krabb.akim2.Akim2 1.1b | 5.8 | 9.8% | 1 |
| mz.NanoGod 2.02 | 7.3 | 7.6% | 1 |
| jab.DiamondStealer 5 | 7.8 | 7.3% | 0 |
| cvt.Firsty 1.0 | 9.0 | 3.3% | 0 |
| sample.SittingDuck 1.0 | 10.0 | 0.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 67.6 | 81.0 | 10 / 35 | 4522 |
| 2 | 2 | 64.5 | 75.2 | 5 / 35 | 3797 |
| 3 | 2 | 64.5 | 72.4 | 6 / 35 | 4073 |
| 4 | 2 | 66.5 | 79.7 | 5 / 35 | 4209 |
| 5 | 2 | 67.9 | 83.5 | 13 / 35 | 4436 |
| 6 | 2 | 66.7 | 80.6 | 10 / 35 | 4120 |
| 7 | 2 | 67.1 | 81.0 | 8 / 35 | 4505 |
| 8 | 2 | 67.9 | 83.8 | 10 / 35 | 4653 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| jk.melee.Neuromancer 7.12 | 93 | 30% |
| brainfade.melee.Dusk 0.44 | 25 | 76% |
| dummy.micro.Sparrow 2.5 | 13 | 77% |
| wcsv.melee.EngineerMelee 0.1 | 5 | 40% |
| Krabb.akim2.Akim2 1.1b | 4 | 100% |
| jab.DiamondStealer 5 | 2 | 100% |
| mz.NanoGod 2.02 | 1 | 100% |
| cvt.Firsty 1.0 | 1 | 100% |

Hadur died in 215 of 280 rounds, at a mean tick of 1210. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| jk.melee.Neuromancer 7.12 | 115 | 53% | 146 |
| brainfade.melee.Dusk 0.44 | 28 | 13% | 44 |
| dummy.micro.Sparrow 2.5 | 28 | 13% | 37 |
| wcsv.melee.EngineerMelee 0.1 | 23 | 11% | 25 |
| mz.NanoGod 2.02 | 9 | 4% | 11 |
| Krabb.akim2.Akim2 1.1b | 8 | 4% | 11 |
| jab.DiamondStealer 5 | 3 | 1% | 4 |
| cvt.Firsty 1.0 | 0 | 0% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 269 rounds): 200165 melee ticks, 169425 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 33 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (269 rounds): longest scan gap while four or more were alive 33 ticks (269 rounds over 8); rounds whose longest gap at any count was over 8: 269; robots dropped as dead without a death event: 0.

Targeting waves (269 rounds): 62651 sent, 55836 reached their opponent, 8623 virtual hits (15.4% of those reached).

## Melee bench: F44

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 358 over 8 battles (44.8 per battle, most in one battle 53). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.0 | 93.7 | 207 / 280 | 1.57 | 21.5% | 49254 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 21.5% | 207 |
| stelo.Liblix 0.3.1 | 2.5 | 14.8% | 41 |
| tzu.TheArtOfWar 1.2 | 2.5 | 14.3% | 23 |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 4.5 | 9.2% | 1 |
| jwirde.Gort 2.0 | 4.6 | 9.2% | 4 |
| disan.Chair 2.2.0 | 6.5 | 7.6% | 1 |
| stf.PanzerGeneral 0.1 | 7.1 | 7.2% | 2 |
| wompi.Quokka 1.6 | 7.3 | 7.1% | 1 |
| sample.Crazy 1.0 | 9.4 | 4.6% | 0 |
| amk.jointstrike.JointStrike 0.2 | 9.6 | 4.5% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.4 | 93.3 | 22 / 35 | 5853 |
| 2 | 1 | 71.5 | 91.1 | 24 / 35 | 6206 |
| 3 | 1 | 73.1 | 97.1 | 29 / 35 | 6471 |
| 4 | 1 | 72.9 | 96.8 | 31 / 35 | 6219 |
| 5 | 1 | 72.0 | 94.0 | 25 / 35 | 6181 |
| 6 | 1 | 72.2 | 94.9 | 25 / 35 | 6161 |
| 7 | 1 | 71.1 | 88.3 | 24 / 35 | 6172 |
| 8 | 1 | 71.9 | 93.7 | 27 / 35 | 5991 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| stelo.Liblix 0.3.1 | 121 | 85% |
| tzu.TheArtOfWar 1.2 | 73 | 90% |
| jwirde.Gort 2.0 | 14 | 93% |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 8 | 100% |
| wompi.Quokka 1.6 | 6 | 100% |
| disan.Chair 2.2.0 | 6 | 100% |
| stf.PanzerGeneral 0.1 | 4 | 100% |
| sample.Crazy 1.0 | 1 | 100% |

Hadur died in 73 of 280 rounds, at a mean tick of 906. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| stelo.Liblix 0.3.1 | 36 | 49% | 139 |
| tzu.TheArtOfWar 1.2 | 21 | 29% | 82 |
| jwirde.Gort 2.0 | 7 | 10% | 22 |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 5 | 7% | 11 |
| disan.Chair 2.2.0 | 1 | 1% | 11 |
| wompi.Quokka 1.6 | 1 | 1% | 6 |
| stf.PanzerGeneral 0.1 | 1 | 1% | 5 |
| amk.jointstrike.JointStrike 0.2 | 1 | 1% | 3 |
| sample.Crazy 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 265 rounds): 197621 melee ticks, 70573 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 50 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 50 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 66533 sent, 60146 reached their opponent, 12015 virtual hits (20.0% of those reached).

## Melee bench: F45

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 325 over 8 battles (40.6 per battle, most in one battle 48). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.3 | 91.3 | 183 / 280 | 1.78 | 21.1% | 48418 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 21.1% | 183 |
| jje.BagPuss 1.2 | 2.5 | 12.1% | 7 |
| myl.nano.Graviton 1.10 | 3.6 | 11.0% | 3 |
| sul.Lunar 1.1 | 3.9 | 11.1% | 16 |
| eem.IWillFireNoBullet v2.8 | 4.0 | 10.9% | 62 |
| hvilela.HVilela 0.9 | 6.9 | 8.1% | 0 |
| pez.mini.ChironexFleckeri 0.5 | 6.9 | 8.3% | 3 |
| fm.claire 1.7 | 7.3 | 7.9% | 1 |
| wit.Deep7 2.0 | 9.0 | 5.2% | 5 |
| abud.ThirdRobo 1.0 | 10.0 | 4.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.8 | 87.0 | 21 / 35 | 6375 |
| 2 | 1 | 71.0 | 91.1 | 22 / 35 | 5956 |
| 3 | 1 | 71.0 | 92.7 | 21 / 35 | 5760 |
| 4 | 1 | 72.0 | 92.7 | 26 / 35 | 6255 |
| 5 | 1 | 71.1 | 92.4 | 19 / 35 | 6118 |
| 6 | 1 | 72.4 | 93.3 | 29 / 35 | 6187 |
| 7 | 1 | 71.4 | 90.2 | 26 / 35 | 5979 |
| 8 | 1 | 70.5 | 91.1 | 19 / 35 | 5788 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.IWillFireNoBullet v2.8 | 101 | 61% |
| sul.Lunar 1.1 | 42 | 98% |
| jje.BagPuss 1.2 | 39 | 90% |
| myl.nano.Graviton 1.10 | 20 | 95% |
| pez.mini.ChironexFleckeri 0.5 | 11 | 91% |
| wit.Deep7 2.0 | 9 | 100% |
| hvilela.HVilela 0.9 | 4 | 100% |
| fm.claire 1.7 | 4 | 75% |

Hadur died in 98 of 280 rounds, at a mean tick of 1486. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.IWillFireNoBullet v2.8 | 45 | 46% | 0 |
| jje.BagPuss 1.2 | 16 | 16% | 84 |
| sul.Lunar 1.1 | 13 | 13% | 75 |
| myl.nano.Graviton 1.10 | 7 | 7% | 47 |
| pez.mini.ChironexFleckeri 0.5 | 5 | 5% | 31 |
| hvilela.HVilela 0.9 | 4 | 4% | 16 |
| wit.Deep7 2.0 | 4 | 4% | 11 |
| fm.claire 1.7 | 4 | 4% | 9 |
| abud.ThirdRobo 1.0 | 0 | 0% | 5 |

Posture (Hadur's M records, 265 rounds): 239879 melee ticks, 130290 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 62 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 62 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 74807 sent, 68330 reached their opponent, 9677 virtual hits (14.2% of those reached).

## Melee bench: F46

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 249 over 8 battles (31.1 per battle, most in one battle 39). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.7 | 86.3 | 123 / 280 | 2.24 | 17.6% | 35725 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.1 | 17.6% | 123 |
| kc.mini.Mirage 0.2 | 2.0 | 16.6% | 67 |
| rsalesc.melee.Medina 0.4.5 | 2.9 | 15.9% | 75 |
| mz.MicroSheep 1.0 | 4.1 | 10.8% | 4 |
| cx.Princess 1.0 | 5.1 | 9.7% | 9 |
| sadoner.killer 0.2 | 5.9 | 9.0% | 1 |
| arthord.NanoSatanMelee Beta | 7.0 | 7.2% | 1 |
| jeremyreeder.collective.Prophet 5 | 8.0 | 5.8% | 0 |
| kurios.DOSexe .9a | 8.9 | 4.8% | 0 |
| mbro.Detektor3 0.1.1 | 10.0 | 2.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 67.0 | 83.8 | 13 / 35 | 4649 |
| 2 | 1 | 67.1 | 82.5 | 17 / 35 | 4416 |
| 3 | 1 | 68.2 | 88.6 | 15 / 35 | 4590 |
| 4 | 1 | 67.9 | 87.3 | 18 / 35 | 4112 |
| 5 | 1 | 68.0 | 87.9 | 11 / 35 | 4648 |
| 6 | 1 | 67.4 | 86.3 | 16 / 35 | 4365 |
| 7 | 1 | 68.4 | 89.5 | 19 / 35 | 4474 |
| 8 | 1 | 67.2 | 84.1 | 14 / 35 | 4471 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kc.mini.Mirage 0.2 | 94 | 70% |
| rsalesc.melee.Medina 0.4.5 | 61 | 56% |
| mz.MicroSheep 1.0 | 12 | 83% |
| cx.Princess 1.0 | 11 | 91% |
| arthord.NanoSatanMelee Beta | 2 | 100% |
| sadoner.killer 0.2 | 1 | 100% |

Hadur died in 157 of 280 rounds, at a mean tick of 1002. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kc.mini.Mirage 0.2 | 73 | 46% | 131 |
| rsalesc.melee.Medina 0.4.5 | 54 | 34% | 90 |
| sadoner.killer 0.2 | 9 | 6% | 14 |
| cx.Princess 1.0 | 7 | 4% | 18 |
| arthord.NanoSatanMelee Beta | 6 | 4% | 9 |
| mz.MicroSheep 1.0 | 5 | 3% | 15 |
| kurios.DOSexe .9a | 2 | 1% | 2 |
| mbro.Detektor3 0.1.1 | 1 | 1% | 1 |

Posture (Hadur's M records, 269 rounds): 202838 melee ticks, 105674 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 32 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (269 rounds): longest scan gap while four or more were alive 32 ticks (269 rounds over 8); rounds whose longest gap at any count was over 8: 269; robots dropped as dead without a death event: 1.

Targeting waves (269 rounds): 57955 sent, 51147 reached their opponent, 7279 virtual hits (14.2% of those reached).

