# Bench suite: melee-census-317.txt

## Melee bench: F01

hadur117.Hadur 3.27.1rsw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 334 over 8 battles (41.8 per battle, most in one battle 49). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.2 | 91.8 | 173 / 280 | 1.74 | 20.4% | 52080 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1rsw | 1.0 | 20.4% | 173 |
| voidious.Diamond 1.8.28 | 2.0 | 18.0% | 87 |
| sgp.JollyNinja 3.53 | 3.4 | 11.2% | 13 |
| simonton.nano.WeekendObsession_Melee 1.0 | 3.8 | 11.2% | 2 |
| mz.MicroGodMelee 1 | 5.4 | 9.6% | 3 |
| lorneswork.Predator 1.0 | 5.5 | 9.8% | 3 |
| adt.Ar2 1.0 | 7.0 | 7.4% | 0 |
| kawigi.sbf.FloodSonnet 0.9 | 8.1 | 5.2% | 0 |
| skm.butterfly 1.0 | 8.9 | 4.2% | 0 |
| mym.EdgeStalker 1.0 | 10.0 | 3.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.9 | 92.4 | 21 / 35 | 6154 |
| 2 | 1 | 72.2 | 95.2 | 26 / 35 | 6694 |
| 3 | 1 | 71.5 | 94.0 | 21 / 35 | 6459 |
| 4 | 1 | 69.7 | 87.3 | 17 / 35 | 6213 |
| 5 | 1 | 70.3 | 88.6 | 21 / 35 | 6368 |
| 6 | 1 | 71.5 | 91.1 | 23 / 35 | 6690 |
| 7 | 1 | 71.2 | 90.8 | 19 / 35 | 6657 |
| 8 | 1 | 72.4 | 94.9 | 25 / 35 | 6845 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| voidious.Diamond 1.8.28 | 185 | 70% |
| sgp.JollyNinja 3.53 | 22 | 77% |
| simonton.nano.WeekendObsession_Melee 1.0 | 10 | 90% |
| mz.MicroGodMelee 1 | 9 | 100% |
| lorneswork.Predator 1.0 | 5 | 80% |
| adt.Ar2 1.0 | 4 | 100% |
| kawigi.sbf.FloodSonnet 0.9 | 1 | 100% |

Hadur died in 109 of 280 rounds, at a mean tick of 1280. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| voidious.Diamond 1.8.28 | 68 | 62% | 198 |
| sgp.JollyNinja 3.53 | 18 | 17% | 31 |
| simonton.nano.WeekendObsession_Melee 1.0 | 6 | 6% | 16 |
| lorneswork.Predator 1.0 | 6 | 6% | 10 |
| mz.MicroGodMelee 1 | 5 | 5% | 14 |
| adt.Ar2 1.0 | 3 | 3% | 7 |
| kawigi.sbf.FloodSonnet 0.9 | 2 | 2% | 4 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 264 rounds): 178420 melee ticks, 362947 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 70 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 70 ticks (255 rounds over 8); rounds whose longest gap at any count was over 8: 257; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 55418 sent, 49256 reached their opponent, 10074 virtual hits (20.5% of those reached).

## Melee bench: F02

hadur117.Hadur 3.27.1rsw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 328 over 8 battles (41.0 per battle, most in one battle 44). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.5 | 90.9 | 191 / 280 | 1.82 | 21.0% | 50974 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1rsw | 1.0 | 21.0% | 191 |
| pulsar.PulsarMax 0.8.9 | 2.3 | 14.2% | 45 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 2.9 | 12.6% | 22 |
| lrem.micro.SpikeSoldier 0.4 | 4.3 | 10.9% | 0 |
| com.cohesiva.robocode.ManOwaR 1.0 | 4.6 | 10.1% | 4 |
| Noran.BitchingElk 0.054 | 6.8 | 8.0% | 8 |
| fnc.bandit.Bandit 5.2.0 | 7.1 | 7.8% | 2 |
| sch.Simone 0.3d | 7.1 | 7.5% | 7 |
| stelo.PatternRobot 1.0 | 9.1 | 4.5% | 1 |
| fullsail.SweetTea 1.1 | 9.9 | 3.3% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.2 | 87.0 | 20 / 35 | 6068 |
| 2 | 1 | 72.0 | 91.1 | 23 / 35 | 6616 |
| 3 | 1 | 73.2 | 96.2 | 27 / 35 | 6780 |
| 4 | 1 | 70.7 | 87.6 | 22 / 35 | 6353 |
| 5 | 1 | 72.7 | 95.2 | 25 / 35 | 6413 |
| 6 | 1 | 71.6 | 89.8 | 25 / 35 | 6366 |
| 7 | 1 | 71.1 | 90.8 | 25 / 35 | 6182 |
| 8 | 1 | 70.7 | 89.5 | 24 / 35 | 6196 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| pulsar.PulsarMax 0.8.9 | 87 | 67% |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 54 | 87% |
| com.cohesiva.robocode.ManOwaR 1.0 | 28 | 96% |
| Noran.BitchingElk 0.054 | 23 | 96% |
| lrem.micro.SpikeSoldier 0.4 | 21 | 100% |
| sch.Simone 0.3d | 16 | 94% |
| fnc.bandit.Bandit 5.2.0 | 2 | 50% |

Hadur died in 91 of 280 rounds, at a mean tick of 907. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pulsar.PulsarMax 0.8.9 | 42 | 46% | 88 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 17 | 19% | 61 |
| lrem.micro.SpikeSoldier 0.4 | 13 | 14% | 29 |
| sch.Simone 0.3d | 6 | 7% | 23 |
| com.cohesiva.robocode.ManOwaR 1.0 | 3 | 3% | 38 |
| Noran.BitchingElk 0.054 | 3 | 3% | 26 |
| stelo.PatternRobot 1.0 | 3 | 3% | 5 |
| fnc.bandit.Bandit 5.2.0 | 2 | 2% | 6 |
| fullsail.SweetTea 1.1 | 1 | 1% | 3 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 266 rounds): 213479 melee ticks, 75453 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 40 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 40 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 73249 sent, 67218 reached their opponent, 11766 virtual hits (17.5% of those reached).

## Melee bench: F03

hadur117.Hadur 3.27.1rsw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 300 over 8 battles (37.5 per battle, most in one battle 47). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.0 | 96.6 | 261 / 280 | 1.31 | 23.4% | 66527 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1rsw | 1.0 | 23.4% | 261 |
| radnor.DoctorBob 1.42 | 2.5 | 13.1% | 3 |
| kawigi.nano.Lib 1.0 | 3.3 | 12.2% | 7 |
| vuen.Cake 2.51 | 3.3 | 12.5% | 9 |
| adt.Ar1 2.1 | 5.5 | 8.1% | 1 |
| urdos.URDOS 1.3 | 6.0 | 7.6% | 0 |
| oa.weak.FlyMk1 0.1 | 6.6 | 6.9% | 0 |
| ghent.ArthurPanzergon 1.0.0 | 8.4 | 5.9% | 0 |
| de.simpleworks.robocode.bots.swiBot 1.0 | 8.9 | 5.4% | 0 |
| bwbaugh.nano.Tirunculus 0.0.0a | 9.6 | 4.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.7 | 96.2 | 33 / 35 | 8286 |
| 2 | 1 | 74.0 | 95.9 | 33 / 35 | 8272 |
| 3 | 1 | 72.6 | 94.0 | 30 / 35 | 7661 |
| 4 | 1 | 75.2 | 99.4 | 33 / 35 | 8985 |
| 5 | 1 | 73.9 | 98.1 | 33 / 35 | 8071 |
| 6 | 1 | 74.2 | 97.1 | 33 / 35 | 8300 |
| 7 | 1 | 74.6 | 96.2 | 33 / 35 | 8633 |
| 8 | 1 | 74.1 | 95.9 | 33 / 35 | 8319 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| vuen.Cake 2.51 | 117 | 98% |
| radnor.DoctorBob 1.42 | 99 | 99% |
| kawigi.nano.Lib 1.0 | 32 | 97% |
| oa.weak.FlyMk1 0.1 | 7 | 100% |
| adt.Ar1 2.1 | 7 | 100% |
| urdos.URDOS 1.3 | 1 | 100% |
| de.simpleworks.robocode.bots.swiBot 1.0 | 1 | 100% |
| ghent.ArthurPanzergon 1.0.0 | 1 | 100% |

Hadur died in 20 of 280 rounds, at a mean tick of 559. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| radnor.DoctorBob 1.42 | 5 | 25% | 74 |
| kawigi.nano.Lib 1.0 | 5 | 25% | 43 |
| vuen.Cake 2.51 | 4 | 20% | 120 |
| adt.Ar1 2.1 | 2 | 10% | 8 |
| bwbaugh.nano.Tirunculus 0.0.0a | 2 | 10% | 5 |
| ghent.ArthurPanzergon 1.0.0 | 1 | 5% | 6 |
| oa.weak.FlyMk1 0.1 | 0 | 0% | 12 |
| de.simpleworks.robocode.bots.swiBot 1.0 | 0 | 0% | 5 |
| urdos.URDOS 1.3 | 0 | 0% | 2 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 264 rounds): 153311 melee ticks, 50240 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 55 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 42 ticks (238 rounds over 8); rounds whose longest gap at any count was over 8: 246; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 45870 sent, 39839 reached their opponent, 12726 virtual hits (31.9% of those reached).

## Melee bench: F04

hadur117.Hadur 3.27.1rsw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 212 over 8 battles (26.5 per battle, most in one battle 31). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.4 | 90.3 | 111 / 280 | 1.87 | 20.1% | 55432 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.3 | 20.9% | 150 |
| hadur117.Hadur 3.27.1rsw | 1.8 | 20.1% | 111 |
| apc.LeeroyJenkins2 1.0 | 3.1 | 13.2% | 11 |
| TNT.TNT 0.99.1 | 3.9 | 11.2% | 7 |
| josago.Jorgito 0.16 | 5.1 | 8.8% | 2 |
| css.Delitioner 0.11 | 5.9 | 7.1% | 0 |
| rampancy.Durandal 2.1d | 7.4 | 5.8% | 0 |
| tj.zombie1n 1.0.1 | 7.6 | 5.6% | 0 |
| spin.Bugstard 0.012b | 9.1 | 3.9% | 0 |
| sp.Nanos.Ember 1.1 | 9.9 | 3.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 72.0 | 92.7 | 15 / 35 | 7017 |
| 2 | 2 | 70.0 | 87.0 | 8 / 35 | 6682 |
| 3 | 2 | 71.0 | 88.3 | 13 / 35 | 6939 |
| 4 | 2 | 71.2 | 90.2 | 12 / 35 | 7010 |
| 5 | 1 | 72.3 | 92.1 | 17 / 35 | 7177 |
| 6 | 1 | 72.7 | 93.3 | 17 / 35 | 7365 |
| 7 | 2 | 70.7 | 89.5 | 15 / 35 | 6574 |
| 8 | 2 | 71.1 | 89.5 | 14 / 35 | 6668 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 180 | 40% |
| TNT.TNT 0.99.1 | 21 | 90% |
| apc.LeeroyJenkins2 1.0 | 16 | 69% |
| josago.Jorgito 0.16 | 6 | 83% |
| tj.zombie1n 1.0.1 | 2 | 100% |
| css.Delitioner 0.11 | 1 | 100% |
| rampancy.Durandal 2.1d | 1 | 100% |

Hadur died in 170 of 280 rounds, at a mean tick of 2194. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 124 | 73% | 200 |
| apc.LeeroyJenkins2 1.0 | 22 | 13% | 36 |
| TNT.TNT 0.99.1 | 17 | 10% | 33 |
| josago.Jorgito 0.16 | 5 | 3% | 9 |
| css.Delitioner 0.11 | 1 | 1% | 1 |
| rampancy.Durandal 2.1d | 0 | 0% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 267 rounds): 251467 melee ticks, 349945 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 77 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 77 ticks (259 rounds over 8); rounds whose longest gap at any count was over 8: 261; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 73996 sent, 67874 reached their opponent, 10347 virtual hits (15.2% of those reached).

## Melee bench: F05

hadur117.Hadur 3.27.1rsw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 203 over 8 battles (25.4 per battle, most in one battle 33). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.3 | 81.5 | 78 / 280 | 2.66 | 17.2% | 41742 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1rsw | 1.9 | 17.2% | 78 |
| cb.fire.Firestarter 2.0f | 2.0 | 17.1% | 108 |
| justin.DemonicRage 3.4 | 2.1 | 17.0% | 77 |
| wompi.Numbat 2.1 | 4.0 | 12.0% | 12 |
| ms.Ares 0.19 | 5.4 | 9.3% | 0 |
| axeBots.HataMoto 3.09 | 5.6 | 9.2% | 5 |
| supersample.SuperBoxBot 1.0 | 7.4 | 5.4% | 0 |
| davidalves.net.DuelistMicroMelee 1.4 | 7.6 | 5.0% | 0 |
| GarmBox.Oranges 1.0 | 9.4 | 4.0% | 0 |
| Queens_teamrobot.UltraRazor 1.0 | 9.6 | 3.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 67.8 | 84.1 | 11 / 35 | 5146 |
| 2 | 3 | 66.2 | 80.0 | 6 / 35 | 4991 |
| 3 | 3 | 66.9 | 80.0 | 9 / 35 | 5308 |
| 4 | 2 | 67.8 | 81.3 | 12 / 35 | 5198 |
| 5 | 1 | 68.7 | 85.7 | 11 / 35 | 5525 |
| 6 | 2 | 67.2 | 81.0 | 10 / 35 | 5260 |
| 7 | 1 | 67.6 | 81.3 | 10 / 35 | 5350 |
| 8 | 2 | 66.2 | 79.0 | 9 / 35 | 4964 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| justin.DemonicRage 3.4 | 78 | 62% |
| cb.fire.Firestarter 2.0f | 50 | 30% |
| wompi.Numbat 2.1 | 16 | 63% |
| axeBots.HataMoto 3.09 | 4 | 100% |
| ms.Ares 0.19 | 1 | 100% |

Hadur died in 202 of 280 rounds, at a mean tick of 1085. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| justin.DemonicRage 3.4 | 78 | 39% | 125 |
| cb.fire.Firestarter 2.0f | 64 | 32% | 83 |
| wompi.Numbat 2.1 | 29 | 14% | 37 |
| axeBots.HataMoto 3.09 | 15 | 7% | 18 |
| ms.Ares 0.19 | 10 | 5% | 10 |
| supersample.SuperBoxBot 1.0 | 4 | 2% | 5 |
| davidalves.net.DuelistMicroMelee 1.4 | 2 | 1% | 2 |

Posture (Hadur's M records, 266 rounds): 204999 melee ticks, 109023 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 55 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 55 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 59220 sent, 52828 reached their opponent, 9183 virtual hits (17.4% of those reached).

## Melee bench: F06

hadur117.Hadur 3.27.1rsw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 284 over 8 battles (35.5 per battle, most in one battle 42). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.4 | 95.4 | 232 / 280 | 1.42 | 22.5% | 55503 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1rsw | 1.0 | 22.5% | 232 |
| jekl.StoneGhost 0.7 | 2.0 | 14.8% | 22 |
| origin.SleepSiphon 1.7b | 3.0 | 13.2% | 20 |
| pe.minimelee.SandboxMiniMelee 1.1 | 4.5 | 10.5% | 2 |
| mld.Wisdom 1.0 | 4.5 | 10.5% | 1 |
| gg.Wolverine 2.0 | 6.3 | 7.7% | 3 |
| ers.nano.hawk.HawkLA 3.0m | 7.1 | 6.6% | 0 |
| DBall.NUKE 0.1 | 7.9 | 6.1% | 1 |
| spinnercat.Omen 1.0 | 8.8 | 5.5% | 0 |
| sample.Fire 1.0 | 10.0 | 2.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.6 | 88.9 | 26 / 35 | 6343 |
| 2 | 1 | 72.3 | 92.7 | 26 / 35 | 6578 |
| 3 | 1 | 74.3 | 98.4 | 32 / 35 | 7128 |
| 4 | 1 | 73.6 | 96.5 | 29 / 35 | 6931 |
| 5 | 1 | 73.4 | 96.2 | 29 / 35 | 6836 |
| 6 | 1 | 74.1 | 97.8 | 31 / 35 | 6945 |
| 7 | 1 | 74.3 | 97.5 | 31 / 35 | 7529 |
| 8 | 1 | 73.3 | 94.9 | 28 / 35 | 7213 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| jekl.StoneGhost 0.7 | 118 | 95% |
| origin.SleepSiphon 1.7b | 88 | 97% |
| gg.Wolverine 2.0 | 13 | 92% |
| mld.Wisdom 1.0 | 12 | 100% |
| pe.minimelee.SandboxMiniMelee 1.1 | 6 | 83% |
| ers.nano.hawk.HawkLA 3.0m | 5 | 100% |
| DBall.NUKE 0.1 | 2 | 50% |

Hadur died in 50 of 280 rounds, at a mean tick of 897. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| jekl.StoneGhost 0.7 | 20 | 40% | 102 |
| origin.SleepSiphon 1.7b | 13 | 26% | 93 |
| mld.Wisdom 1.0 | 5 | 10% | 25 |
| pe.minimelee.SandboxMiniMelee 1.1 | 4 | 8% | 24 |
| DBall.NUKE 0.1 | 3 | 6% | 4 |
| ers.nano.hawk.HawkLA 3.0m | 2 | 4% | 16 |
| gg.Wolverine 2.0 | 2 | 4% | 11 |
| spinnercat.Omen 1.0 | 0 | 0% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 265 rounds): 186590 melee ticks, 60790 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 38 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 38 ticks (257 rounds over 8); rounds whose longest gap at any count was over 8: 261; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 55853 sent, 49843 reached their opponent, 11703 virtual hits (23.5% of those reached).

## Melee bench: F07

hadur117.Hadur 3.27.1rsw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 197 over 8 battles (24.6 per battle, most in one battle 30). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 75.0 | 96.6 | 228 / 280 | 1.31 | 23.4% | 64222 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1rsw | 1.0 | 23.4% | 228 |
| rsalesc.melee.Monk 0.3.6c | 2.5 | 15.6% | 18 |
| rtk.Tachikoma 1.0 | 2.5 | 15.6% | 23 |
| franzor.Lizt 1.3.1 | 4.4 | 10.6% | 8 |
| oog.melee.CapuletDroid 1.1 | 4.6 | 10.7% | 3 |
| lrem.micro.MoggFanatic 0.2 | 6.4 | 7.9% | 0 |
| exauge.GateKeeper 1.1.121g | 6.6 | 7.9% | 0 |
| skm.PateranBotlock2 1.0 | 8.0 | 4.3% | 0 |
| sample.Target 1.0 | 9.3 | 2.2% | 0 |
| drd.Dreadknoght 0.9 | 9.8 | 1.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 75.6 | 98.7 | 32 / 35 | 8303 |
| 2 | 1 | 75.0 | 96.2 | 28 / 35 | 7880 |
| 3 | 1 | 74.6 | 94.6 | 26 / 35 | 8028 |
| 4 | 1 | 75.1 | 98.4 | 30 / 35 | 7885 |
| 5 | 1 | 75.5 | 97.5 | 29 / 35 | 8367 |
| 6 | 1 | 75.4 | 97.8 | 30 / 35 | 8008 |
| 7 | 1 | 74.3 | 94.9 | 24 / 35 | 7717 |
| 8 | 1 | 74.7 | 94.6 | 29 / 35 | 8034 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rtk.Tachikoma 1.0 | 136 | 88% |
| rsalesc.melee.Monk 0.3.6c | 67 | 85% |
| franzor.Lizt 1.3.1 | 29 | 83% |
| oog.melee.CapuletDroid 1.1 | 23 | 96% |
| exauge.GateKeeper 1.1.121g | 4 | 100% |
| lrem.micro.MoggFanatic 0.2 | 1 | 100% |

Hadur died in 52 of 280 rounds, at a mean tick of 1337. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rtk.Tachikoma 1.0 | 28 | 54% | 133 |
| rsalesc.melee.Monk 0.3.6c | 16 | 31% | 100 |
| franzor.Lizt 1.3.1 | 5 | 10% | 8 |
| oog.melee.CapuletDroid 1.1 | 3 | 6% | 34 |
| exauge.GateKeeper 1.1.121g | 0 | 0% | 3 |
| lrem.micro.MoggFanatic 0.2 | 0 | 0% | 1 |

Posture (Hadur's M records, 264 rounds): 229595 melee ticks, 164196 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 62 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 62 ticks (242 rounds over 8); rounds whose longest gap at any count was over 8: 250; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 66858 sent, 60848 reached their opponent, 12941 virtual hits (21.3% of those reached).

## Melee bench: F08

hadur117.Hadur 3.27.1rsw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 372 over 8 battles (46.5 per battle, most in one battle 55). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.0 | 94.6 | 218 / 280 | 1.49 | 21.7% | 50425 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1rsw | 1.0 | 21.7% | 218 |
| tm.Yuugao 1.0 | 2.4 | 12.7% | 25 |
| shrub.Vapour v159 | 3.3 | 11.8% | 18 |
| Krabb.sliNk.Garm 0.9u | 3.4 | 11.7% | 9 |
| com.spp.robocode.MostlyHarmless 010 | 5.4 | 9.4% | 7 |
| jwst.DAD.DarkAndDarker 1.1 | 6.1 | 8.2% | 1 |
| m3thos.Eva00 1.1 | 6.6 | 7.9% | 1 |
| qualidafial.MajorDick 1.0.1 | 8.3 | 6.1% | 0 |
| SHAM.WOW 1.4 | 9.1 | 5.3% | 1 |
| zyx.nano.BacillusComma 1.0 | 9.5 | 5.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.0 | 97.5 | 30 / 35 | 6558 |
| 2 | 1 | 72.6 | 96.2 | 30 / 35 | 6380 |
| 3 | 1 | 72.1 | 95.9 | 27 / 35 | 6113 |
| 4 | 1 | 71.3 | 93.0 | 26 / 35 | 5964 |
| 5 | 1 | 72.7 | 95.2 | 30 / 35 | 6294 |
| 6 | 1 | 71.9 | 93.7 | 24 / 35 | 6570 |
| 7 | 1 | 71.7 | 93.0 | 26 / 35 | 6348 |
| 8 | 1 | 71.0 | 92.1 | 25 / 35 | 6198 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| shrub.Vapour v159 | 65 | 91% |
| Krabb.sliNk.Garm 0.9u | 64 | 89% |
| tm.Yuugao 1.0 | 58 | 81% |
| com.spp.robocode.MostlyHarmless 010 | 30 | 97% |
| jwst.DAD.DarkAndDarker 1.1 | 16 | 94% |
| m3thos.Eva00 1.1 | 10 | 90% |
| SHAM.WOW 1.4 | 1 | 0% |
| qualidafial.MajorDick 1.0.1 | 1 | 100% |

Hadur died in 62 of 280 rounds, at a mean tick of 869. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| tm.Yuugao 1.0 | 17 | 27% | 82 |
| shrub.Vapour v159 | 14 | 23% | 71 |
| Krabb.sliNk.Garm 0.9u | 14 | 23% | 43 |
| com.spp.robocode.MostlyHarmless 010 | 10 | 16% | 33 |
| m3thos.Eva00 1.1 | 4 | 6% | 12 |
| jwst.DAD.DarkAndDarker 1.1 | 1 | 2% | 19 |
| SHAM.WOW 1.4 | 1 | 2% | 13 |
| qualidafial.MajorDick 1.0.1 | 1 | 2% | 1 |
| zyx.nano.BacillusComma 1.0 | 0 | 0% | 6 |

Posture (Hadur's M records, 266 rounds): 187002 melee ticks, 62607 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 61 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 61 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 1.

Targeting waves (266 rounds): 59859 sent, 53785 reached their opponent, 10841 virtual hits (20.2% of those reached).

## Melee bench: F09

hadur117.Hadur 3.27.1rsw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 262 over 8 battles (32.8 per battle, most in one battle 42). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.2 | 84.2 | 134 / 280 | 2.42 | 18.3% | 39812 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1rsw | 1.0 | 18.3% | 134 |
| positive.Portia 1.26e | 2.0 | 16.6% | 93 |
| kc.micro.Figment 1.0 | 3.0 | 13.3% | 24 |
| pedersen.Grishnakh 1.0 | 4.6 | 10.5% | 11 |
| yagami.Tidus 0.11 | 5.0 | 10.3% | 1 |
| mc2.enemy.Original 0.9 | 5.4 | 9.5% | 14 |
| dft.Calliope 5.6 | 7.1 | 7.0% | 3 |
| step.nanoPri 1.0 | 7.9 | 5.8% | 0 |
| robar.nano.Assertive_Melee 0.2 | 9.4 | 4.5% | 0 |
| rdm.Dueler 0.4x | 9.6 | 4.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.6 | 84.4 | 20 / 35 | 5106 |
| 2 | 1 | 69.2 | 87.0 | 18 / 35 | 5133 |
| 3 | 1 | 69.8 | 87.9 | 21 / 35 | 5181 |
| 4 | 1 | 67.8 | 82.2 | 15 / 35 | 4975 |
| 5 | 1 | 68.1 | 84.8 | 16 / 35 | 4856 |
| 6 | 1 | 66.6 | 81.3 | 13 / 35 | 4622 |
| 7 | 1 | 68.5 | 86.0 | 18 / 35 | 4982 |
| 8 | 1 | 67.1 | 80.0 | 13 / 35 | 4957 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| positive.Portia 1.26e | 91 | 65% |
| kc.micro.Figment 1.0 | 37 | 68% |
| mc2.enemy.Original 0.9 | 18 | 89% |
| pedersen.Grishnakh 1.0 | 17 | 76% |
| yagami.Tidus 0.11 | 13 | 100% |
| dft.Calliope 5.6 | 5 | 80% |
| step.nanoPri 1.0 | 3 | 100% |
| robar.nano.Assertive_Melee 0.2 | 1 | 100% |

Hadur died in 146 of 280 rounds, at a mean tick of 828. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| positive.Portia 1.26e | 54 | 37% | 112 |
| kc.micro.Figment 1.0 | 31 | 21% | 58 |
| mc2.enemy.Original 0.9 | 23 | 16% | 45 |
| pedersen.Grishnakh 1.0 | 14 | 10% | 19 |
| yagami.Tidus 0.11 | 13 | 9% | 24 |
| robar.nano.Assertive_Melee 0.2 | 5 | 3% | 8 |
| rdm.Dueler 0.4x | 3 | 2% | 3 |
| dft.Calliope 5.6 | 2 | 1% | 8 |
| step.nanoPri 1.0 | 1 | 1% | 3 |

Posture (Hadur's M records, 266 rounds): 194299 melee ticks, 81728 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 49 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 49 ticks (263 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 60396 sent, 54633 reached their opponent, 8815 virtual hits (16.1% of those reached).

## Melee bench: F10

hadur117.Hadur 3.27.1rsw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 332 over 8 battles (41.5 per battle, most in one battle 50). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.1 | 96.3 | 244 / 280 | 1.34 | 22.4% | 56686 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1rsw | 1.0 | 22.4% | 244 |
| DTF.Kludgy 1.2b | 2.5 | 13.5% | 15 |
| ne.Chimera 1.2 | 2.9 | 13.1% | 6 |
| ejb.Polaris 1.0.1 | 3.6 | 11.9% | 9 |
| vStar.RAFzilla 2.15 | 5.5 | 9.6% | 3 |
| tvv.micro.Antares 1.1.1 | 5.5 | 9.3% | 3 |
| sam.Samspin 1.0 | 8.0 | 5.4% | 0 |
| kurios.DOSexe .9b | 8.3 | 5.3% | 0 |
| Grystrion.RandomTrackerNOREV 1.0 | 8.8 | 4.8% | 0 |
| donjezza.Muncho 1.0 | 9.0 | 4.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.1 | 97.8 | 32 / 35 | 7673 |
| 2 | 1 | 71.9 | 93.3 | 29 / 35 | 6646 |
| 3 | 1 | 73.9 | 98.7 | 33 / 35 | 7132 |
| 4 | 1 | 73.5 | 99.0 | 33 / 35 | 6969 |
| 5 | 1 | 72.9 | 96.2 | 30 / 35 | 7123 |
| 6 | 1 | 71.9 | 92.1 | 28 / 35 | 6617 |
| 7 | 1 | 74.1 | 99.4 | 34 / 35 | 7343 |
| 8 | 1 | 72.6 | 93.7 | 25 / 35 | 7183 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| DTF.Kludgy 1.2b | 97 | 90% |
| ejb.Polaris 1.0.1 | 64 | 97% |
| ne.Chimera 1.2 | 63 | 97% |
| vStar.RAFzilla 2.15 | 19 | 95% |
| tvv.micro.Antares 1.1.1 | 7 | 86% |
| kurios.DOSexe .9b | 5 | 100% |
| donjezza.Muncho 1.0 | 2 | 100% |
| sam.Samspin 1.0 | 2 | 100% |

Hadur died in 36 of 280 rounds, at a mean tick of 827. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| DTF.Kludgy 1.2b | 17 | 47% | 90 |
| ne.Chimera 1.2 | 7 | 19% | 55 |
| ejb.Polaris 1.0.1 | 5 | 14% | 72 |
| Grystrion.RandomTrackerNOREV 1.0 | 3 | 8% | 6 |
| vStar.RAFzilla 2.15 | 2 | 6% | 27 |
| tvv.micro.Antares 1.1.1 | 2 | 6% | 10 |
| kurios.DOSexe .9b | 0 | 0% | 11 |
| sam.Samspin 1.0 | 0 | 0% | 2 |
| donjezza.Muncho 1.0 | 0 | 0% | 2 |

Posture (Hadur's M records, 265 rounds): 177466 melee ticks, 85013 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 44 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 44 ticks (227 rounds over 8); rounds whose longest gap at any count was over 8: 238; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 56652 sent, 50663 reached their opponent, 10441 virtual hits (20.6% of those reached).

## Melee bench: F11

hadur117.Hadur 3.27.1rsw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 285 over 8 battles (35.6 per battle, most in one battle 45). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.9 | 84.6 | 145 / 280 | 2.39 | 18.4% | 40493 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1rsw | 1.0 | 18.4% | 145 |
| rz.Aleph 0.34 | 2.0 | 16.2% | 81 |
| cx.mini.Nimrod 0.55 | 3.1 | 12.0% | 21 |
| djc.DynaBot 0.1.1 | 3.9 | 11.0% | 12 |
| rdt199.Warlord 0.73 | 5.4 | 9.3% | 13 |
| br2.MobyDickBot 1.6 | 6.1 | 8.2% | 5 |
| KiraNL.Chupacabra 0.4 | 7.0 | 7.6% | 0 |
| uji.YellohFellah 1.0 | 7.6 | 7.0% | 4 |
| jeremyreeder.Vincent 2011.12.09 | 9.0 | 5.5% | 0 |
| stelo.MirrorNano 1.3 | 9.9 | 4.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 67.9 | 86.3 | 16 / 35 | 5096 |
| 2 | 1 | 67.3 | 83.2 | 19 / 35 | 4915 |
| 3 | 1 | 67.3 | 84.1 | 17 / 35 | 4798 |
| 4 | 1 | 68.8 | 86.3 | 22 / 35 | 5196 |
| 5 | 1 | 68.9 | 85.7 | 19 / 35 | 5295 |
| 6 | 1 | 67.3 | 82.9 | 15 / 35 | 5123 |
| 7 | 1 | 67.3 | 80.3 | 17 / 35 | 5144 |
| 8 | 1 | 68.6 | 87.6 | 20 / 35 | 4926 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rz.Aleph 0.34 | 90 | 74% |
| djc.DynaBot 0.1.1 | 30 | 90% |
| cx.mini.Nimrod 0.55 | 24 | 83% |
| rdt199.Warlord 0.73 | 15 | 67% |
| br2.MobyDickBot 1.6 | 13 | 85% |
| uji.YellohFellah 1.0 | 8 | 100% |
| KiraNL.Chupacabra 0.4 | 2 | 100% |

Hadur died in 136 of 280 rounds, at a mean tick of 790. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rz.Aleph 0.34 | 52 | 38% | 114 |
| cx.mini.Nimrod 0.55 | 27 | 20% | 43 |
| rdt199.Warlord 0.73 | 17 | 13% | 33 |
| djc.DynaBot 0.1.1 | 12 | 9% | 36 |
| KiraNL.Chupacabra 0.4 | 10 | 7% | 15 |
| br2.MobyDickBot 1.6 | 8 | 6% | 15 |
| uji.YellohFellah 1.0 | 5 | 4% | 16 |
| jeremyreeder.Vincent 2011.12.09 | 3 | 2% | 5 |
| stelo.MirrorNano 1.3 | 2 | 1% | 3 |

Posture (Hadur's M records, 267 rounds): 196602 melee ticks, 59282 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 33 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 33 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 62572 sent, 56360 reached their opponent, 8620 virtual hits (15.3% of those reached).

## Melee bench: F12

hadur117.Hadur 3.27.1rsw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 280 over 8 battles (35.0 per battle, most in one battle 41). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.6 | 89.2 | 185 / 280 | 1.98 | 19.6% | 40227 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1rsw | 1.0 | 19.6% | 185 |
| bts.wiki.RipCurl 0.9b | 2.3 | 13.8% | 32 |
| nat.PallasHawk 1.0 | 3.3 | 12.7% | 32 |
| darkcanuck.Leon 1.01 | 3.5 | 12.3% | 22 |
| brainfade.melee.Genghis 0.36 | 5.0 | 10.2% | 6 |
| jrm.Test0 1.0 | 6.3 | 7.9% | 1 |
| cs.sheldor.Talon 1.1 | 7.5 | 6.7% | 1 |
| jp.Perpy 16.0 | 8.1 | 6.1% | 0 |
| stuff.Vlad 0.1 | 8.5 | 5.7% | 0 |
| jaybot.bots.Oddball 4.0 | 9.6 | 4.9% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.0 | 87.9 | 24 / 35 | 5450 |
| 2 | 1 | 71.0 | 94.0 | 28 / 35 | 4969 |
| 3 | 1 | 70.2 | 89.8 | 25 / 35 | 5118 |
| 4 | 1 | 71.9 | 96.8 | 28 / 35 | 5551 |
| 5 | 1 | 68.6 | 87.0 | 20 / 35 | 4853 |
| 6 | 1 | 68.8 | 87.9 | 21 / 35 | 4880 |
| 7 | 1 | 68.1 | 86.3 | 21 / 35 | 4482 |
| 8 | 1 | 68.0 | 83.5 | 18 / 35 | 4924 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| bts.wiki.RipCurl 0.9b | 88 | 84% |
| nat.PallasHawk 1.0 | 50 | 80% |
| darkcanuck.Leon 1.01 | 42 | 88% |
| brainfade.melee.Genghis 0.36 | 19 | 89% |
| jrm.Test0 1.0 | 8 | 100% |
| cs.sheldor.Talon 1.1 | 4 | 100% |
| jp.Perpy 16.0 | 2 | 100% |
| jaybot.bots.Oddball 4.0 | 2 | 100% |

Hadur died in 95 of 280 rounds, at a mean tick of 654. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| bts.wiki.RipCurl 0.9b | 32 | 34% | 85 |
| nat.PallasHawk 1.0 | 20 | 21% | 65 |
| darkcanuck.Leon 1.01 | 17 | 18% | 70 |
| brainfade.melee.Genghis 0.36 | 12 | 13% | 25 |
| jrm.Test0 1.0 | 11 | 12% | 17 |
| cs.sheldor.Talon 1.1 | 1 | 1% | 6 |
| jaybot.bots.Oddball 4.0 | 1 | 1% | 6 |
| stuff.Vlad 0.1 | 1 | 1% | 3 |
| jp.Perpy 16.0 | 0 | 0% | 3 |

Posture (Hadur's M records, 265 rounds): 165217 melee ticks, 42089 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 38 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 38 ticks (260 rounds over 8); rounds whose longest gap at any count was over 8: 261; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 54478 sent, 48335 reached their opponent, 8728 virtual hits (18.1% of those reached).

## Melee bench: F13

hadur117.Hadur 3.27.1rsw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 270 over 8 battles (33.8 per battle, most in one battle 44). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.9 | 85.1 | 128 / 280 | 2.34 | 17.8% | 41584 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1rsw | 1.1 | 17.8% | 128 |
| ags.Glacier 0.2.11 | 2.3 | 15.8% | 41 |
| mn.Combat 3.25.0 | 2.6 | 15.6% | 74 |
| shinh.Entangled 0.3 | 4.1 | 12.4% | 24 |
| gh.micro.Gruweltje 0.7 | 4.9 | 11.1% | 12 |
| apc.Colossus2 0.17 | 6.1 | 7.8% | 0 |
| stelo.Wang 1.0 | 6.9 | 6.8% | 1 |
| ayk.WallHugger 1.0 | 8.4 | 4.9% | 0 |
| maribo.FollowFire 1 | 8.6 | 4.7% | 0 |
| sample.Tracker 1.0 | 10.0 | 3.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 67.5 | 83.2 | 13 / 35 | 5289 |
| 2 | 2 | 65.4 | 78.4 | 10 / 35 | 4652 |
| 3 | 1 | 66.6 | 82.9 | 14 / 35 | 4709 |
| 4 | 1 | 68.2 | 84.8 | 13 / 35 | 5403 |
| 5 | 1 | 71.1 | 93.7 | 24 / 35 | 5960 |
| 6 | 1 | 68.6 | 87.0 | 21 / 35 | 5136 |
| 7 | 1 | 67.5 | 83.2 | 16 / 35 | 5176 |
| 8 | 1 | 68.8 | 87.9 | 17 / 35 | 5259 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| ags.Glacier 0.2.11 | 73 | 78% |
| mn.Combat 3.25.0 | 66 | 65% |
| shinh.Entangled 0.3 | 26 | 58% |
| gh.micro.Gruweltje 0.7 | 13 | 77% |
| stelo.Wang 1.0 | 2 | 100% |
| apc.Colossus2 0.17 | 1 | 100% |

Hadur died in 152 of 280 rounds, at a mean tick of 841. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| mn.Combat 3.25.0 | 48 | 32% | 95 |
| ags.Glacier 0.2.11 | 44 | 29% | 85 |
| shinh.Entangled 0.3 | 30 | 20% | 51 |
| gh.micro.Gruweltje 0.7 | 16 | 11% | 30 |
| maribo.FollowFire 1 | 6 | 4% | 7 |
| apc.Colossus2 0.17 | 4 | 3% | 6 |
| stelo.Wang 1.0 | 4 | 3% | 5 |
| ayk.WallHugger 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 265 rounds): 191093 melee ticks, 78072 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 70 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 70 ticks (242 rounds over 8); rounds whose longest gap at any count was over 8: 246; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 53583 sent, 47036 reached their opponent, 7727 virtual hits (16.4% of those reached).

## Melee bench: F14

hadur117.Hadur 3.27.1rsw against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 287 over 8 battles (35.9 per battle, most in one battle 46). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.7 | 97.9 | 261 / 280 | 1.16 | 26.1% | 60673 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1rsw | 1.0 | 26.1% | 261 |
| simonton.micro.Sprout 1.1.3 | 2.0 | 15.8% | 7 |
| sanyi.mikrobi.Roberto 1.0 | 3.0 | 11.4% | 5 |
| co.edu.usb.rc.LidisTron 1.0 | 5.1 | 9.8% | 0 |
| sheldor.micro.PointInLineRRAL 1.0 | 5.4 | 9.6% | 6 |
| Lo_Ian.Gandalf_V4 4.0 | 5.6 | 9.6% | 0 |
| dmh.robocode.robot.RedDwarf 0.4 | 5.9 | 9.1% | 1 |
| pa.Improved 1.0 | 8.0 | 6.9% | 0 |
| sample.TrackFire 1.0 | 9.0 | 1.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 75.3 | 98.9 | 33 / 35 | 7864 |
| 2 | 1 | 74.7 | 98.6 | 32 / 35 | 7419 |
| 3 | 1 | 74.7 | 97.9 | 32 / 35 | 7722 |
| 4 | 1 | 74.9 | 99.3 | 34 / 35 | 7612 |
| 5 | 1 | 73.4 | 93.2 | 30 / 35 | 7167 |
| 6 | 1 | 75.1 | 99.3 | 34 / 35 | 7663 |
| 7 | 1 | 75.1 | 99.3 | 33 / 35 | 7692 |
| 8 | 1 | 74.5 | 97.1 | 33 / 35 | 7534 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| simonton.micro.Sprout 1.1.3 | 157 | 99% |
| sanyi.mikrobi.Roberto 1.0 | 53 | 94% |
| sheldor.micro.PointInLineRRAL 1.0 | 37 | 95% |
| co.edu.usb.rc.LidisTron 1.0 | 9 | 100% |
| pa.Improved 1.0 | 6 | 100% |
| Lo_Ian.Gandalf_V4 4.0 | 4 | 100% |
| dmh.robocode.robot.RedDwarf 0.4 | 2 | 100% |

Hadur died in 19 of 280 rounds, at a mean tick of 840. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| sheldor.micro.PointInLineRRAL 1.0 | 8 | 42% | 46 |
| simonton.micro.Sprout 1.1.3 | 4 | 21% | 136 |
| sanyi.mikrobi.Roberto 1.0 | 4 | 21% | 53 |
| co.edu.usb.rc.LidisTron 1.0 | 1 | 5% | 12 |
| Lo_Ian.Gandalf_V4 4.0 | 1 | 5% | 10 |
| dmh.robocode.robot.RedDwarf 0.4 | 1 | 5% | 9 |
| pa.Improved 1.0 | 0 | 0% | 6 |
| sample.TrackFire 1.0 | 0 | 0% | 2 |

Posture (Hadur's M records, 265 rounds): 162088 melee ticks, 64602 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 39 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 39 ticks (221 rounds over 8); rounds whose longest gap at any count was over 8: 236; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 46080 sent, 40824 reached their opponent, 11500 virtual hits (28.2% of those reached).

## Melee bench: F15

hadur117.Hadur 3.27.1rsw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 287 over 8 battles (35.9 per battle, most in one battle 42). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.5 | 93.1 | 212 / 280 | 1.62 | 21.9% | 54688 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1rsw | 1.0 | 21.9% | 212 |
| kawigi.micro.Shiz 1.1 | 2.1 | 14.1% | 22 |
| mld.DustBunny 3.8 | 3.4 | 12.0% | 8 |
| emp.Yngwie 1.11 | 3.5 | 12.4% | 24 |
| cb.nano.Insomnia 1.0 | 5.3 | 9.4% | 2 |
| kawigi.robot.Girl 1.2 | 5.9 | 8.8% | 11 |
| lambdaxy.TBot 0.1 | 7.4 | 6.5% | 0 |
| Grystrion.TrackerWO 1.0 | 7.5 | 6.4% | 0 |
| divineomega.TrialBot 0.003 | 9.5 | 4.2% | 1 |
| com.cgarias.rc.AdvancedTrackerII 1.0 | 9.5 | 4.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.4 | 90.5 | 24 / 35 | 6491 |
| 2 | 1 | 72.1 | 94.3 | 25 / 35 | 6480 |
| 3 | 1 | 73.1 | 93.0 | 27 / 35 | 7176 |
| 4 | 1 | 73.7 | 96.2 | 29 / 35 | 7226 |
| 5 | 1 | 73.6 | 95.9 | 30 / 35 | 7234 |
| 6 | 1 | 71.8 | 90.5 | 23 / 35 | 6771 |
| 7 | 1 | 72.7 | 93.7 | 28 / 35 | 6774 |
| 8 | 1 | 71.8 | 90.8 | 26 / 35 | 6536 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| emp.Yngwie 1.11 | 91 | 89% |
| kawigi.micro.Shiz 1.1 | 73 | 92% |
| mld.DustBunny 3.8 | 40 | 98% |
| kawigi.robot.Girl 1.2 | 19 | 74% |
| cb.nano.Insomnia 1.0 | 5 | 100% |
| divineomega.TrialBot 0.003 | 3 | 100% |
| Grystrion.TrackerWO 1.0 | 3 | 100% |

Hadur died in 69 of 280 rounds, at a mean tick of 931. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| emp.Yngwie 1.11 | 26 | 38% | 128 |
| kawigi.micro.Shiz 1.1 | 14 | 20% | 56 |
| kawigi.robot.Girl 1.2 | 12 | 17% | 20 |
| mld.DustBunny 3.8 | 7 | 10% | 42 |
| cb.nano.Insomnia 1.0 | 6 | 9% | 11 |
| Grystrion.TrackerWO 1.0 | 3 | 4% | 4 |
| lambdaxy.TBot 0.1 | 1 | 1% | 4 |
| divineomega.TrialBot 0.003 | 0 | 0% | 14 |
| com.cgarias.rc.AdvancedTrackerII 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 265 rounds): 203886 melee ticks, 69029 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 54 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 54 ticks (263 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 64524 sent, 58347 reached their opponent, 11234 virtual hits (19.3% of those reached).

## Melee bench: F16

hadur117.Hadur 3.27.1rsw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 260 over 8 battles (32.5 per battle, most in one battle 43). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.6 | 94.3 | 223 / 280 | 1.51 | 22.7% | 58880 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1rsw | 1.0 | 22.7% | 223 |
| gh.Griezel 0.5.2 | 2.1 | 15.4% | 37 |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 2.9 | 13.8% | 5 |
| techdude.forest.FlamingForest 1.1 | 4.3 | 9.8% | 9 |
| bvh.fnr.Fenrir 0.36l | 4.9 | 9.4% | 3 |
| tvv.nano.Polaris 1.2 | 6.3 | 7.5% | 1 |
| stelo.IntrinsicVolatility 1.4 | 6.6 | 7.7% | 1 |
| asd.Cthulhu 1.3 | 8.5 | 4.9% | 0 |
| divineomega.DivineBot 1.9.4.5 | 8.6 | 4.8% | 1 |
| repositorio.NanoStep 1.0 | 9.9 | 4.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.8 | 93.3 | 24 / 35 | 6864 |
| 2 | 1 | 75.0 | 98.7 | 34 / 35 | 7935 |
| 3 | 1 | 73.7 | 93.7 | 29 / 35 | 7476 |
| 4 | 1 | 73.2 | 92.4 | 28 / 35 | 7177 |
| 5 | 1 | 73.1 | 93.3 | 26 / 35 | 7234 |
| 6 | 1 | 73.8 | 93.7 | 27 / 35 | 7666 |
| 7 | 1 | 73.8 | 95.9 | 28 / 35 | 7208 |
| 8 | 1 | 73.4 | 93.7 | 27 / 35 | 7320 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| gh.Griezel 0.5.2 | 121 | 80% |
| techdude.forest.FlamingForest 1.1 | 56 | 100% |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 37 | 97% |
| bvh.fnr.Fenrir 0.36l | 19 | 89% |
| stelo.IntrinsicVolatility 1.4 | 10 | 100% |
| divineomega.DivineBot 1.9.4.5 | 4 | 100% |
| tvv.nano.Polaris 1.2 | 1 | 100% |
| asd.Cthulhu 1.3 | 1 | 100% |
| repositorio.NanoStep 1.0 | 1 | 100% |

Hadur died in 57 of 280 rounds, at a mean tick of 1082. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| gh.Griezel 0.5.2 | 27 | 47% | 122 |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 11 | 19% | 40 |
| bvh.fnr.Fenrir 0.36l | 9 | 16% | 20 |
| techdude.forest.FlamingForest 1.1 | 5 | 9% | 58 |
| stelo.IntrinsicVolatility 1.4 | 3 | 5% | 17 |
| divineomega.DivineBot 1.9.4.5 | 1 | 2% | 13 |
| tvv.nano.Polaris 1.2 | 1 | 2% | 7 |
| repositorio.NanoStep 1.0 | 0 | 0% | 2 |
| asd.Cthulhu 1.3 | 0 | 0% | 1 |

Posture (Hadur's M records, 265 rounds): 217617 melee ticks, 96334 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 36 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 36 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 68159 sent, 62301 reached their opponent, 11409 virtual hits (18.3% of those reached).

## Melee bench: F17

hadur117.Hadur 3.27.1rsw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 278 over 8 battles (34.8 per battle, most in one battle 40). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.9 | 94.9 | 229 / 280 | 1.46 | 23.1% | 61865 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1rsw | 1.0 | 23.1% | 229 |
| et.Predator 1.8 | 2.4 | 13.2% | 14 |
| oog.melee.Mercutio 1.0 | 3.0 | 12.4% | 20 |
| cx.BlestPain 1.41 | 3.8 | 11.5% | 10 |
| ahf.NanoAndrew .4 | 5.1 | 9.5% | 3 |
| maribo.melee.BMV 0.1 | 6.0 | 8.8% | 2 |
| nic.Nicator 2.4 | 6.8 | 8.0% | 1 |
| tex.Longbot 0.4 | 8.5 | 5.4% | 0 |
| edu.otg.spr.TheTeacher 1.2 | 8.5 | 5.7% | 1 |
| goblin.Bender 2.4 | 10.0 | 2.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 75.0 | 97.5 | 31 / 35 | 8029 |
| 2 | 1 | 74.7 | 96.5 | 31 / 35 | 8043 |
| 3 | 1 | 73.7 | 93.3 | 29 / 35 | 7774 |
| 4 | 1 | 74.6 | 95.6 | 28 / 35 | 8216 |
| 5 | 1 | 73.5 | 93.7 | 27 / 35 | 7650 |
| 6 | 1 | 71.4 | 87.3 | 22 / 35 | 6908 |
| 7 | 1 | 74.3 | 97.5 | 30 / 35 | 8013 |
| 8 | 1 | 74.0 | 98.1 | 31 / 35 | 7232 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| et.Predator 1.8 | 103 | 92% |
| oog.melee.Mercutio 1.0 | 70 | 90% |
| cx.BlestPain 1.41 | 46 | 98% |
| maribo.melee.BMV 0.1 | 13 | 100% |
| ahf.NanoAndrew .4 | 8 | 88% |
| edu.otg.spr.TheTeacher 1.2 | 3 | 67% |
| nic.Nicator 2.4 | 2 | 100% |
| tex.Longbot 0.4 | 1 | 100% |

Hadur died in 51 of 280 rounds, at a mean tick of 979. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| et.Predator 1.8 | 18 | 35% | 94 |
| oog.melee.Mercutio 1.0 | 13 | 25% | 74 |
| cx.BlestPain 1.41 | 8 | 16% | 60 |
| edu.otg.spr.TheTeacher 1.2 | 3 | 6% | 11 |
| tex.Longbot 0.4 | 3 | 6% | 4 |
| maribo.melee.BMV 0.1 | 2 | 4% | 14 |
| ahf.NanoAndrew .4 | 2 | 4% | 14 |
| nic.Nicator 2.4 | 1 | 2% | 6 |
| goblin.Bender 2.4 | 1 | 2% | 1 |

Posture (Hadur's M records, 264 rounds): 204058 melee ticks, 125566 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 71 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 71 ticks (259 rounds over 8); rounds whose longest gap at any count was over 8: 261; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 64690 sent, 58842 reached their opponent, 13326 virtual hits (22.6% of those reached).

## Melee bench: F18

hadur117.Hadur 3.27.1rsw against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 336 over 8 battles (42.0 per battle, most in one battle 49). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.7 | 94.6 | 238 / 280 | 1.43 | 24.5% | 49503 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1rsw | 1.0 | 24.5% | 238 |
| agd.Mooserwirt2 2.7 | 2.4 | 13.9% | 18 |
| uji.DBH 1.1 | 2.6 | 13.2% | 6 |
| sigterm.Sigterm 1.0 | 4.6 | 9.8% | 7 |
| kawigi.mini.Fhqwhgads 1.1 | 5.4 | 9.3% | 4 |
| ratosh.Nobo 0.21 | 6.0 | 8.6% | 4 |
| spinnercat.Robovirus 2.718 | 6.0 | 8.6% | 2 |
| stelo.WangRobot 1.0 | 8.5 | 5.9% | 0 |
| WarfaJibril.Jibril_Warfa_Andromeda 1.11 | 8.5 | 6.1% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.9 | 95.7 | 28 / 35 | 6045 |
| 2 | 1 | 72.1 | 92.9 | 27 / 35 | 6105 |
| 3 | 1 | 72.5 | 94.3 | 30 / 35 | 6049 |
| 4 | 1 | 72.9 | 94.6 | 30 / 35 | 6324 |
| 5 | 1 | 73.0 | 96.4 | 32 / 35 | 6073 |
| 6 | 1 | 72.1 | 93.2 | 30 / 35 | 6036 |
| 7 | 1 | 72.6 | 95.4 | 31 / 35 | 6252 |
| 8 | 1 | 73.2 | 94.6 | 30 / 35 | 6619 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| agd.Mooserwirt2 2.7 | 74 | 97% |
| uji.DBH 1.1 | 72 | 97% |
| sigterm.Sigterm 1.0 | 50 | 92% |
| kawigi.mini.Fhqwhgads 1.1 | 20 | 90% |
| ratosh.Nobo 0.21 | 14 | 93% |
| stelo.WangRobot 1.0 | 12 | 100% |
| spinnercat.Robovirus 2.718 | 6 | 100% |
| WarfaJibril.Jibril_Warfa_Andromeda 1.11 | 1 | 100% |

Hadur died in 42 of 280 rounds, at a mean tick of 715. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| uji.DBH 1.1 | 9 | 21% | 51 |
| agd.Mooserwirt2 2.7 | 8 | 19% | 76 |
| sigterm.Sigterm 1.0 | 7 | 17% | 46 |
| ratosh.Nobo 0.21 | 7 | 17% | 28 |
| kawigi.mini.Fhqwhgads 1.1 | 5 | 12% | 44 |
| spinnercat.Robovirus 2.718 | 3 | 7% | 15 |
| WarfaJibril.Jibril_Warfa_Andromeda 1.11 | 3 | 7% | 8 |
| stelo.WangRobot 1.0 | 0 | 0% | 9 |

Posture (Hadur's M records, 264 rounds): 165126 melee ticks, 60317 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 46 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 46 ticks (240 rounds over 8); rounds whose longest gap at any count was over 8: 247; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 49490 sent, 44088 reached their opponent, 10736 virtual hits (24.4% of those reached).

## Melee bench: F19

hadur117.Hadur 3.27.1rsw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 286 over 8 battles (35.8 per battle, most in one battle 52). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.6 | 98.7 | 268 / 280 | 1.12 | 23.5% | 57539 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1rsw | 1.0 | 23.5% | 268 |
| davidalves.net.DuelistMiniMelee 1.2 | 2.0 | 14.8% | 7 |
| mld.Infinity 2.2 | 3.4 | 11.5% | 2 |
| krillr.mini.JointStrike 2.0.0 | 3.8 | 11.5% | 1 |
| erdnis.Rover 0.3 | 4.9 | 10.2% | 2 |
| patson.PatsonTestBot 1.0 | 6.1 | 8.8% | 0 |
| mbh.Mbh 0.1 | 6.9 | 7.2% | 0 |
| pac.ABC 2.1 | 8.1 | 6.3% | 0 |
| pbg.R2D2 1.0 | 8.9 | 5.3% | 0 |
| pedersen.Moron 2.0 | 10.0 | 1.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.5 | 97.8 | 33 / 35 | 7320 |
| 2 | 1 | 74.3 | 98.7 | 32 / 35 | 7016 |
| 3 | 1 | 74.6 | 98.7 | 34 / 35 | 7160 |
| 4 | 1 | 74.6 | 99.7 | 34 / 35 | 7017 |
| 5 | 1 | 74.6 | 98.7 | 33 / 35 | 7261 |
| 6 | 1 | 74.6 | 98.7 | 34 / 35 | 7117 |
| 7 | 1 | 75.0 | 99.7 | 34 / 35 | 7355 |
| 8 | 1 | 74.4 | 97.5 | 34 / 35 | 7293 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| davidalves.net.DuelistMiniMelee 1.2 | 170 | 98% |
| krillr.mini.JointStrike 2.0.0 | 52 | 100% |
| erdnis.Rover 0.3 | 20 | 90% |
| patson.PatsonTestBot 1.0 | 13 | 100% |
| mld.Infinity 2.2 | 8 | 100% |
| pac.ABC 2.1 | 5 | 100% |
| pbg.R2D2 1.0 | 4 | 100% |
| mbh.Mbh 0.1 | 1 | 100% |

Hadur died in 14 of 280 rounds, at a mean tick of 724. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| davidalves.net.DuelistMiniMelee 1.2 | 6 | 43% | 86 |
| patson.PatsonTestBot 1.0 | 3 | 21% | 30 |
| erdnis.Rover 0.3 | 3 | 21% | 30 |
| krillr.mini.JointStrike 2.0.0 | 1 | 7% | 54 |
| mld.Infinity 2.2 | 1 | 7% | 35 |
| mbh.Mbh 0.1 | 0 | 0% | 14 |
| pbg.R2D2 1.0 | 0 | 0% | 12 |
| pac.ABC 2.1 | 0 | 0% | 11 |

Posture (Hadur's M records, 264 rounds): 159635 melee ticks, 50477 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 91 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 91 ticks (243 rounds over 8); rounds whose longest gap at any count was over 8: 250; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 52701 sent, 46636 reached their opponent, 10898 virtual hits (23.4% of those reached).

## Melee bench: F20

hadur117.Hadur 3.27.1rsw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 218 over 8 battles (27.3 per battle, most in one battle 39). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.0 | 95.7 | 234 / 280 | 1.39 | 23.3% | 60803 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1rsw | 1.0 | 23.3% | 234 |
| trm.Wrekt 1.1.6.f | 2.0 | 14.7% | 21 |
| fwb.Nine 1.0.1 | 3.8 | 10.7% | 9 |
| catcat20.Rabbit 0.001 | 3.9 | 10.8% | 12 |
| nz.jdc.nano.GridFu 1.0 | 4.4 | 10.3% | 2 |
| m3thos.mini.Eva01 0.5.5 | 6.0 | 8.8% | 1 |
| bayen.nut.Squirrel 1.615 | 7.1 | 6.7% | 1 |
| djdjdj.NanoSkunk10 1.0 | 8.3 | 5.5% | 0 |
| ntc.ControlledChaos 1.1.4 | 8.6 | 5.4% | 0 |
| sample.MyFirstJuniorRobot 1.0 | 10.0 | 3.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.9 | 95.9 | 28 / 35 | 7678 |
| 2 | 1 | 74.5 | 96.8 | 30 / 35 | 7959 |
| 3 | 1 | 73.5 | 95.9 | 25 / 35 | 7357 |
| 4 | 1 | 74.5 | 96.8 | 31 / 35 | 7951 |
| 5 | 1 | 74.8 | 99.0 | 33 / 35 | 7756 |
| 6 | 1 | 73.6 | 94.0 | 28 / 35 | 7498 |
| 7 | 1 | 72.5 | 90.8 | 28 / 35 | 7063 |
| 8 | 1 | 74.3 | 96.5 | 31 / 35 | 7541 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| trm.Wrekt 1.1.6.f | 133 | 92% |
| catcat20.Rabbit 0.001 | 52 | 87% |
| fwb.Nine 1.0.1 | 48 | 96% |
| m3thos.mini.Eva01 0.5.5 | 13 | 92% |
| nz.jdc.nano.GridFu 1.0 | 9 | 89% |
| bayen.nut.Squirrel 1.615 | 1 | 0% |

Hadur died in 46 of 280 rounds, at a mean tick of 1037. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| trm.Wrekt 1.1.6.f | 22 | 48% | 127 |
| catcat20.Rabbit 0.001 | 11 | 24% | 67 |
| fwb.Nine 1.0.1 | 6 | 13% | 21 |
| m3thos.mini.Eva01 0.5.5 | 2 | 4% | 25 |
| nz.jdc.nano.GridFu 1.0 | 2 | 4% | 21 |
| bayen.nut.Squirrel 1.615 | 1 | 2% | 9 |
| sample.MyFirstJuniorRobot 1.0 | 1 | 2% | 5 |
| ntc.ControlledChaos 1.1.4 | 1 | 2% | 2 |
| djdjdj.NanoSkunk10 1.0 | 0 | 0% | 2 |

Posture (Hadur's M records, 266 rounds): 207575 melee ticks, 81932 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 29 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 29 ticks (259 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 62998 sent, 56921 reached their opponent, 13246 virtual hits (23.3% of those reached).

## Melee bench: F21

hadur117.Hadur 3.27.1rsw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 204 over 8 battles (25.5 per battle, most in one battle 30). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.3 | 94.6 | 229 / 280 | 1.48 | 22.4% | 56251 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1rsw | 1.0 | 22.4% | 229 |
| eem.EvBot v4.6.16 | 2.0 | 15.6% | 38 |
| dummy.mini.Scimitar 1.01 | 3.0 | 13.5% | 6 |
| cf.RiO.RiOx 4.2.1 | 4.0 | 11.9% | 3 |
| eld.Hmm 1.0 | 5.4 | 8.3% | 5 |
| oa.weak.BotherBot 0.1 | 5.8 | 7.6% | 0 |
| el.JumpShoot 0.2 | 7.8 | 5.8% | 0 |
| PSW.Relentless 0.1 | 8.0 | 5.5% | 0 |
| fire219.CatBot 1.0 | 8.3 | 5.5% | 0 |
| arthord.MannyPacquiao Beta | 9.9 | 3.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.0 | 95.6 | 30 / 35 | 7430 |
| 2 | 1 | 73.0 | 95.9 | 28 / 35 | 6723 |
| 3 | 1 | 73.7 | 94.3 | 28 / 35 | 7447 |
| 4 | 1 | 73.1 | 94.3 | 28 / 35 | 6958 |
| 5 | 1 | 73.0 | 93.7 | 27 / 35 | 6965 |
| 6 | 1 | 73.2 | 95.9 | 31 / 35 | 6617 |
| 7 | 1 | 72.0 | 89.2 | 25 / 35 | 6596 |
| 8 | 1 | 74.6 | 98.4 | 32 / 35 | 7515 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.EvBot v4.6.16 | 161 | 90% |
| cf.RiO.RiOx 4.2.1 | 39 | 97% |
| dummy.mini.Scimitar 1.01 | 33 | 94% |
| eld.Hmm 1.0 | 14 | 93% |
| el.JumpShoot 0.2 | 1 | 100% |
| oa.weak.BotherBot 0.1 | 1 | 100% |

Hadur died in 51 of 280 rounds, at a mean tick of 1014. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.EvBot v4.6.16 | 21 | 41% | 127 |
| dummy.mini.Scimitar 1.01 | 14 | 27% | 69 |
| cf.RiO.RiOx 4.2.1 | 7 | 14% | 41 |
| PSW.Relentless 0.1 | 4 | 8% | 5 |
| eld.Hmm 1.0 | 3 | 6% | 27 |
| fire219.CatBot 1.0 | 2 | 4% | 3 |
| oa.weak.BotherBot 0.1 | 0 | 0% | 4 |
| el.JumpShoot 0.2 | 0 | 0% | 3 |
| arthord.MannyPacquiao Beta | 0 | 0% | 1 |

Posture (Hadur's M records, 264 rounds): 218464 melee ticks, 101566 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 58 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 58 ticks (255 rounds over 8); rounds whose longest gap at any count was over 8: 260; robots dropped as dead without a death event: 1.

Targeting waves (264 rounds): 62530 sent, 56569 reached their opponent, 10469 virtual hits (18.5% of those reached).

## Melee bench: F22

hadur117.Hadur 3.27.1rsw against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 282 over 8 battles (35.3 per battle, most in one battle 45). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.8 | 93.2 | 199 / 280 | 1.54 | 23.0% | 45093 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1rsw | 1.0 | 23.0% | 199 |
| pe.SandboxDT 2.71m | 2.1 | 15.9% | 45 |
| kvk.HebusLeTroll 0.35 | 3.0 | 14.9% | 15 |
| jlm.javaDisturbance 0.59 | 3.9 | 13.5% | 18 |
| bigpete.Stewie 1.0 | 5.0 | 10.7% | 3 |
| yk.JahRoslav 1.1 | 6.4 | 6.6% | 0 |
| gg.Squaraus 0.6 | 7.4 | 5.6% | 0 |
| tad.Dalek98 0.98 | 7.5 | 5.7% | 0 |
| pbg.NinjaX 1.2 | 8.8 | 4.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.8 | 92.9 | 24 / 35 | 5514 |
| 2 | 1 | 72.6 | 95.7 | 27 / 35 | 5916 |
| 3 | 1 | 71.6 | 93.2 | 26 / 35 | 5565 |
| 4 | 1 | 71.0 | 91.1 | 23 / 35 | 5464 |
| 5 | 1 | 71.5 | 92.5 | 22 / 35 | 5645 |
| 6 | 1 | 71.9 | 95.0 | 26 / 35 | 5461 |
| 7 | 1 | 71.8 | 93.9 | 25 / 35 | 5686 |
| 8 | 1 | 72.0 | 91.4 | 26 / 35 | 5842 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| pe.SandboxDT 2.71m | 90 | 73% |
| jlm.javaDisturbance 0.59 | 71 | 85% |
| kvk.HebusLeTroll 0.35 | 57 | 88% |
| bigpete.Stewie 1.0 | 19 | 95% |
| yk.JahRoslav 1.1 | 2 | 100% |
| tad.Dalek98 0.98 | 2 | 100% |

Hadur died in 81 of 280 rounds, at a mean tick of 980. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pe.SandboxDT 2.71m | 40 | 49% | 104 |
| jlm.javaDisturbance 0.59 | 21 | 26% | 77 |
| kvk.HebusLeTroll 0.35 | 16 | 20% | 64 |
| bigpete.Stewie 1.0 | 4 | 5% | 25 |
| yk.JahRoslav 1.1 | 0 | 0% | 5 |
| gg.Squaraus 0.6 | 0 | 0% | 2 |
| pbg.NinjaX 1.2 | 0 | 0% | 2 |
| tad.Dalek98 0.98 | 0 | 0% | 1 |

Posture (Hadur's M records, 264 rounds): 197370 melee ticks, 86241 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 29 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 29 ticks (243 rounds over 8); rounds whose longest gap at any count was over 8: 257; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 57199 sent, 51995 reached their opponent, 7787 virtual hits (15.0% of those reached).

## Melee bench: F23

hadur117.Hadur 3.27.1rsw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 238 over 8 battles (29.8 per battle, most in one battle 38). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 76.0 | 98.6 | 265 / 280 | 1.13 | 24.6% | 64659 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1rsw | 1.0 | 24.6% | 265 |
| pe.SandboxLump 1.52 | 2.4 | 15.1% | 10 |
| cre.Karolos 0.32 | 2.6 | 13.8% | 3 |
| stelo.AreaTargetingBot 1.1 | 4.3 | 9.9% | 0 |
| stelo.RamTrackSurfer 1.2 | 5.5 | 8.9% | 1 |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 6.0 | 8.5% | 1 |
| cw.megas.Blade 0.8 | 6.3 | 8.4% | 0 |
| sample.Walls 1.0 | 8.0 | 7.4% | 0 |
| cli.WasteOfAmmo 1.0 | 9.1 | 2.2% | 0 |
| rrh.Iwillfindyou 2.0 | 9.9 | 1.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 76.5 | 99.0 | 33 / 35 | 8512 |
| 2 | 1 | 76.1 | 99.7 | 34 / 35 | 8146 |
| 3 | 1 | 76.6 | 99.7 | 34 / 35 | 8161 |
| 4 | 1 | 75.2 | 96.5 | 32 / 35 | 7844 |
| 5 | 1 | 75.6 | 98.4 | 33 / 35 | 7800 |
| 6 | 1 | 75.6 | 98.4 | 33 / 35 | 7574 |
| 7 | 1 | 75.9 | 97.1 | 32 / 35 | 8423 |
| 8 | 1 | 76.2 | 99.7 | 34 / 35 | 8199 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| cre.Karolos 0.32 | 119 | 97% |
| pe.SandboxLump 1.52 | 97 | 96% |
| stelo.RamTrackSurfer 1.2 | 21 | 100% |
| sample.Walls 1.0 | 11 | 100% |
| stelo.AreaTargetingBot 1.1 | 10 | 100% |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 9 | 100% |
| cw.megas.Blade 0.8 | 5 | 100% |

Hadur died in 15 of 280 rounds, at a mean tick of 772. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| cre.Karolos 0.32 | 9 | 60% | 87 |
| pe.SandboxLump 1.52 | 5 | 33% | 95 |
| cw.megas.Blade 0.8 | 1 | 7% | 11 |
| stelo.RamTrackSurfer 1.2 | 0 | 0% | 37 |
| stelo.AreaTargetingBot 1.1 | 0 | 0% | 19 |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 0 | 0% | 14 |
| sample.Walls 1.0 | 0 | 0% | 9 |

Posture (Hadur's M records, 264 rounds): 150803 melee ticks, 57106 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 47 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 47 ticks (249 rounds over 8); rounds whose longest gap at any count was over 8: 257; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 44889 sent, 38865 reached their opponent, 12971 virtual hits (33.4% of those reached).

## Melee bench: F24

hadur117.Hadur 3.27.1rsw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 221 over 8 battles (27.6 per battle, most in one battle 30). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.8 | 86.6 | 151 / 280 | 2.21 | 18.8% | 41027 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1rsw | 1.0 | 18.8% | 151 |
| rz.GlowBlowMelee 1.4 | 2.8 | 13.8% | 38 |
| florent.XSeries.X2 0.12 | 3.0 | 13.2% | 30 |
| davidalves.Phoenix 0.54 | 3.9 | 12.3% | 39 |
| pedersen.Ugluk 1.1.1 | 4.4 | 11.7% | 16 |
| oog.melee.Corsair 1.0 | 6.0 | 9.3% | 7 |
| stelo.SoJNanoMelee 1.1 | 7.3 | 6.0% | 0 |
| lunchie.Lunchbox 0.93 | 7.8 | 5.7% | 0 |
| as.FrankTheTank 1.3 | 9.5 | 4.7% | 0 |
| evd.X1 0.01 | 9.5 | 4.4% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.8 | 84.4 | 19 / 35 | 5287 |
| 2 | 1 | 67.1 | 81.9 | 15 / 35 | 4600 |
| 3 | 1 | 69.9 | 90.8 | 22 / 35 | 5376 |
| 4 | 1 | 69.3 | 88.9 | 17 / 35 | 5261 |
| 5 | 1 | 68.9 | 87.6 | 17 / 35 | 5227 |
| 6 | 1 | 66.7 | 81.9 | 16 / 35 | 4704 |
| 7 | 1 | 70.9 | 91.4 | 25 / 35 | 5594 |
| 8 | 1 | 68.5 | 85.7 | 20 / 35 | 4978 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rz.GlowBlowMelee 1.4 | 70 | 76% |
| florent.XSeries.X2 0.12 | 43 | 74% |
| davidalves.Phoenix 0.54 | 41 | 71% |
| pedersen.Ugluk 1.1.1 | 30 | 80% |
| oog.melee.Corsair 1.0 | 16 | 75% |
| stelo.SoJNanoMelee 1.1 | 1 | 100% |

Hadur died in 130 of 280 rounds, at a mean tick of 768. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| florent.XSeries.X2 0.12 | 34 | 26% | 69 |
| rz.GlowBlowMelee 1.4 | 30 | 23% | 82 |
| davidalves.Phoenix 0.54 | 24 | 18% | 51 |
| pedersen.Ugluk 1.1.1 | 19 | 15% | 32 |
| oog.melee.Corsair 1.0 | 14 | 11% | 35 |
| evd.X1 0.01 | 4 | 3% | 4 |
| stelo.SoJNanoMelee 1.1 | 3 | 2% | 5 |
| lunchie.Lunchbox 0.93 | 1 | 1% | 2 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 268 rounds): 181717 melee ticks, 69952 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 84 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (268 rounds): longest scan gap while four or more were alive 84 ticks (260 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (268 rounds): 57585 sent, 51153 reached their opponent, 9322 virtual hits (18.2% of those reached).

## Melee bench: F25

hadur117.Hadur 3.27.1rsw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 260 over 8 battles (32.5 per battle, most in one battle 38). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.6 | 93.9 | 228 / 280 | 1.55 | 21.3% | 43650 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1rsw | 1.0 | 21.3% | 228 |
| voidious.mini.BrokenSword 2.0.3 | 2.4 | 13.0% | 12 |
| voidious.micro.BlitzBat 1.05 | 3.0 | 12.4% | 7 |
| jdw.Hurricane 1.4 | 3.8 | 11.5% | 16 |
| gre.svman4.Morfeas 1.4.1 | 5.4 | 8.8% | 7 |
| ds.Oo 2.2 | 5.8 | 8.6% | 6 |
| adt.Ar2 1.1 | 7.5 | 7.0% | 3 |
| awesomeness.Elite 1.0 | 7.8 | 6.9% | 1 |
| gjr.Cephalosporin 0.1 | 8.9 | 5.8% | 1 |
| amk.ChumbaMini 0.2 | 9.6 | 4.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.7 | 93.0 | 29 / 35 | 5649 |
| 2 | 1 | 71.2 | 92.4 | 28 / 35 | 5296 |
| 3 | 1 | 72.3 | 95.9 | 30 / 35 | 5656 |
| 4 | 1 | 71.8 | 94.3 | 29 / 35 | 5756 |
| 5 | 1 | 71.4 | 94.0 | 28 / 35 | 5091 |
| 6 | 1 | 70.8 | 91.4 | 27 / 35 | 5176 |
| 7 | 1 | 71.7 | 94.3 | 27 / 35 | 5623 |
| 8 | 1 | 72.0 | 95.9 | 30 / 35 | 5403 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| voidious.micro.BlitzBat 1.05 | 70 | 99% |
| voidious.mini.BrokenSword 2.0.3 | 69 | 94% |
| jdw.Hurricane 1.4 | 54 | 89% |
| ds.Oo 2.2 | 25 | 88% |
| gre.svman4.Morfeas 1.4.1 | 13 | 85% |
| awesomeness.Elite 1.0 | 8 | 88% |
| adt.Ar2 1.1 | 3 | 100% |
| gjr.Cephalosporin 0.1 | 2 | 100% |
| amk.ChumbaMini 0.2 | 1 | 100% |

Hadur died in 54 of 280 rounds, at a mean tick of 675. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| jdw.Hurricane 1.4 | 13 | 24% | 47 |
| voidious.mini.BrokenSword 2.0.3 | 10 | 19% | 75 |
| voidious.micro.BlitzBat 1.05 | 9 | 17% | 57 |
| gre.svman4.Morfeas 1.4.1 | 8 | 15% | 26 |
| ds.Oo 2.2 | 6 | 11% | 30 |
| adt.Ar2 1.1 | 5 | 9% | 20 |
| awesomeness.Elite 1.0 | 2 | 4% | 16 |
| gjr.Cephalosporin 0.1 | 0 | 0% | 6 |
| amk.ChumbaMini 0.2 | 0 | 0% | 2 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 264 rounds): 162822 melee ticks, 40590 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 53 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 53 ticks (259 rounds over 8); rounds whose longest gap at any count was over 8: 261; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 56146 sent, 50204 reached their opponent, 8999 virtual hits (17.9% of those reached).

## Melee bench: F26

hadur117.Hadur 3.27.1rsw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 310 over 8 battles (38.8 per battle, most in one battle 49). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.6 | 96.1 | 233 / 280 | 1.35 | 23.3% | 64632 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1rsw | 1.0 | 23.3% | 233 |
| ak.Fermat 2.0 | 2.0 | 14.3% | 25 |
| lrem.Spectre 0.4.4 | 3.5 | 12.1% | 4 |
| shu.nitro.LENIN .T34 | 3.6 | 11.9% | 13 |
| js.PinBall 1.6 | 5.3 | 10.3% | 2 |
| jaybot.adv.bots.JayBot 2.0 | 5.6 | 9.4% | 1 |
| gh.mini.GrubbmOne 1.0 | 7.3 | 7.3% | 0 |
| fullsail.LaxativeTeaTwo 1.0 | 7.8 | 6.7% | 2 |
| sample.SpinBot 1.0 | 9.0 | 3.7% | 0 |
| logiblocs.SittingDroid 1.0 | 10.0 | 1.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.3 | 94.9 | 27 / 35 | 8135 |
| 2 | 1 | 75.1 | 98.1 | 32 / 35 | 8014 |
| 3 | 1 | 72.7 | 91.4 | 23 / 35 | 7484 |
| 4 | 1 | 75.0 | 96.2 | 32 / 35 | 8280 |
| 5 | 1 | 74.8 | 97.1 | 31 / 35 | 8081 |
| 6 | 1 | 75.2 | 97.1 | 30 / 35 | 8480 |
| 7 | 1 | 74.9 | 96.8 | 28 / 35 | 8095 |
| 8 | 1 | 74.7 | 97.1 | 30 / 35 | 8063 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| ak.Fermat 2.0 | 106 | 86% |
| lrem.Spectre 0.4.4 | 66 | 98% |
| shu.nitro.LENIN .T34 | 57 | 98% |
| jaybot.adv.bots.JayBot 2.0 | 9 | 100% |
| js.PinBall 1.6 | 8 | 100% |
| fullsail.LaxativeTeaTwo 1.0 | 5 | 80% |

Hadur died in 47 of 280 rounds, at a mean tick of 910. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| ak.Fermat 2.0 | 30 | 64% | 108 |
| shu.nitro.LENIN .T34 | 6 | 13% | 80 |
| jaybot.adv.bots.JayBot 2.0 | 6 | 13% | 18 |
| lrem.Spectre 0.4.4 | 2 | 4% | 47 |
| js.PinBall 1.6 | 2 | 4% | 16 |
| fullsail.LaxativeTeaTwo 1.0 | 1 | 2% | 6 |
| gh.mini.GrubbmOne 1.0 | 0 | 0% | 5 |

Posture (Hadur's M records, 264 rounds): 201351 melee ticks, 61396 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 36 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 36 ticks (252 rounds over 8); rounds whose longest gap at any count was over 8: 258; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 62106 sent, 56082 reached their opponent, 14184 virtual hits (25.3% of those reached).

## Melee bench: F27

hadur117.Hadur 3.27.1rsw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 247 over 8 battles (30.9 per battle, most in one battle 38). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.1 | 89.1 | 222 / 280 | 1.98 | 21.0% | 50233 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1rsw | 1.0 | 21.0% | 222 |
| mk.Alpha 0.2.1 | 2.0 | 14.1% | 31 |
| EH.Eagle 1.0.6 | 3.9 | 10.5% | 8 |
| techdude.kombat.FlamingKombat 1.5 | 4.5 | 9.5% | 3 |
| sheldor.melee.nano.TestMelee 0.1 | 5.5 | 9.0% | 5 |
| joe.ADinosaur 1.0 | 6.6 | 8.4% | 0 |
| wee.Gem 1.8.4 | 6.6 | 8.3% | 8 |
| throxbot.ThroxBot 0.1 | 7.1 | 7.7% | 0 |
| caimano.Furia_Ceca 0.22 | 8.5 | 6.5% | 3 |
| cs.Grudge 1.0 | 9.3 | 5.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 66.7 | 72.1 | 18 / 35 | 5884 |
| 2 | 1 | 73.3 | 97.5 | 32 / 35 | 6666 |
| 3 | 1 | 72.0 | 94.6 | 30 / 35 | 5862 |
| 4 | 1 | 73.6 | 99.4 | 33 / 35 | 6611 |
| 5 | 1 | 66.4 | 69.5 | 20 / 35 | 6098 |
| 6 | 1 | 73.2 | 94.3 | 30 / 35 | 6952 |
| 7 | 1 | 73.1 | 96.5 | 33 / 35 | 6445 |
| 8 | 1 | 70.2 | 88.9 | 26 / 35 | 5715 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| mk.Alpha 0.2.1 | 150 | 94% |
| EH.Eagle 1.0.6 | 36 | 100% |
| throxbot.ThroxBot 0.1 | 19 | 100% |
| techdude.kombat.FlamingKombat 1.5 | 9 | 100% |
| caimano.Furia_Ceca 0.22 | 7 | 86% |
| joe.ADinosaur 1.0 | 5 | 100% |
| sheldor.melee.nano.TestMelee 0.1 | 5 | 100% |
| wee.Gem 1.8.4 | 2 | 50% |

Hadur died in 58 of 280 rounds, at a mean tick of 521. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| mk.Alpha 0.2.1 | 18 | 31% | 127 |
| cs.Grudge 1.0 | 9 | 16% | 9 |
| techdude.kombat.FlamingKombat 1.5 | 7 | 12% | 27 |
| EH.Eagle 1.0.6 | 6 | 10% | 45 |
| sheldor.melee.nano.TestMelee 0.1 | 5 | 9% | 21 |
| caimano.Furia_Ceca 0.22 | 4 | 7% | 10 |
| throxbot.ThroxBot 0.1 | 3 | 5% | 21 |
| wee.Gem 1.8.4 | 3 | 5% | 13 |
| joe.ADinosaur 1.0 | 3 | 5% | 7 |

Posture (Hadur's M records, 264 rounds): 156143 melee ticks, 50416 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 50 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 50 ticks (261 rounds over 8); rounds whose longest gap at any count was over 8: 261; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 50452 sent, 44627 reached their opponent, 10845 virtual hits (24.3% of those reached).

## Melee bench: F28

hadur117.Hadur 3.27.1rsw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 256 over 8 battles (32.0 per battle, most in one battle 36). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.4 | 92.5 | 205 / 280 | 1.68 | 20.3% | 41541 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1rsw | 1.0 | 20.3% | 205 |
| kid.test.NightFox .2 | 2.0 | 14.7% | 28 |
| uji.Antique 1.0 | 3.6 | 11.2% | 24 |
| qohnil.blot.BlotBot 3.61 | 4.0 | 10.7% | 9 |
| pfvicm.Sobieski 7.2.3b | 4.8 | 10.5% | 6 |
| amk.ChumbaWumba 0.3 | 6.1 | 8.2% | 5 |
| ahr.ice.Ice 1.0.2 | 6.5 | 7.8% | 3 |
| matt.advanced.Katana 1.0 | 8.6 | 5.9% | 0 |
| stelo.PianistNano 1.2 | 9.0 | 5.6% | 0 |
| stelo.Lifestealer 1.0 | 9.4 | 4.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.2 | 89.2 | 24 / 35 | 4975 |
| 2 | 1 | 70.8 | 93.3 | 26 / 35 | 5229 |
| 3 | 1 | 71.1 | 93.3 | 27 / 35 | 5523 |
| 4 | 1 | 69.8 | 89.8 | 26 / 35 | 5005 |
| 5 | 1 | 70.5 | 91.7 | 25 / 35 | 5461 |
| 6 | 1 | 70.9 | 94.0 | 26 / 35 | 5464 |
| 7 | 1 | 69.6 | 92.1 | 21 / 35 | 4744 |
| 8 | 1 | 71.5 | 96.5 | 30 / 35 | 5140 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kid.test.NightFox .2 | 121 | 93% |
| uji.Antique 1.0 | 49 | 90% |
| qohnil.blot.BlotBot 3.61 | 21 | 62% |
| pfvicm.Sobieski 7.2.3b | 17 | 94% |
| amk.ChumbaWumba 0.3 | 15 | 80% |
| ahr.ice.Ice 1.0.2 | 6 | 100% |
| stelo.PianistNano 1.2 | 2 | 100% |

Hadur died in 76 of 280 rounds, at a mean tick of 719. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| uji.Antique 1.0 | 19 | 25% | 80 |
| kid.test.NightFox .2 | 18 | 24% | 69 |
| amk.ChumbaWumba 0.3 | 15 | 20% | 29 |
| qohnil.blot.BlotBot 3.61 | 10 | 13% | 38 |
| pfvicm.Sobieski 7.2.3b | 9 | 12% | 32 |
| ahr.ice.Ice 1.0.2 | 4 | 5% | 17 |
| stelo.Lifestealer 1.0 | 1 | 1% | 3 |
| stelo.PianistNano 1.2 | 0 | 0% | 5 |
| matt.advanced.Katana 1.0 | 0 | 0% | 5 |

Posture (Hadur's M records, 265 rounds): 168834 melee ticks, 49836 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 42 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 42 ticks (242 rounds over 8); rounds whose longest gap at any count was over 8: 249; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 54602 sent, 48520 reached their opponent, 7976 virtual hits (16.4% of those reached).

## Melee bench: F29

hadur117.Hadur 3.27.1rsw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 249 over 8 battles (31.1 per battle, most in one battle 39). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.6 | 93.7 | 205 / 280 | 1.56 | 21.8% | 48656 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1rsw | 1.0 | 21.8% | 205 |
| zyx.mega.YersiniaPestis 3.1 | 2.3 | 14.6% | 39 |
| deewiant.Anomaly 0.2 | 2.8 | 14.0% | 27 |
| myl.micro.Troodon 1.10 | 4.1 | 11.7% | 4 |
| jok.PheonixM 0.1.2 | 4.9 | 10.4% | 4 |
| ph.melee.ArcherME 0.3 | 6.0 | 8.0% | 0 |
| fullsail.TimbotNoPrediction 1.0 | 7.3 | 6.2% | 0 |
| DBall.Anarchy 0.1 | 7.8 | 5.3% | 1 |
| ap.Frederick 1.1 | 9.5 | 4.2% | 1 |
| jangs.ns51 1.0 | 9.5 | 3.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.5 | 93.7 | 25 / 35 | 6074 |
| 2 | 1 | 72.0 | 92.4 | 25 / 35 | 6057 |
| 3 | 1 | 73.2 | 94.9 | 26 / 35 | 6342 |
| 4 | 1 | 73.6 | 95.9 | 30 / 35 | 6435 |
| 5 | 1 | 70.9 | 88.3 | 20 / 35 | 5702 |
| 6 | 1 | 72.8 | 93.7 | 26 / 35 | 5835 |
| 7 | 1 | 73.2 | 95.9 | 26 / 35 | 6127 |
| 8 | 1 | 72.9 | 95.2 | 27 / 35 | 6084 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| deewiant.Anomaly 0.2 | 97 | 87% |
| zyx.mega.YersiniaPestis 3.1 | 77 | 79% |
| myl.micro.Troodon 1.10 | 29 | 93% |
| jok.PheonixM 0.1.2 | 26 | 96% |
| ph.melee.ArcherME 0.3 | 4 | 100% |
| jangs.ns51 1.0 | 2 | 100% |
| ap.Frederick 1.1 | 1 | 100% |
| fullsail.TimbotNoPrediction 1.0 | 1 | 100% |

Hadur died in 75 of 280 rounds, at a mean tick of 988. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| zyx.mega.YersiniaPestis 3.1 | 32 | 43% | 100 |
| deewiant.Anomaly 0.2 | 28 | 37% | 112 |
| myl.micro.Troodon 1.10 | 12 | 16% | 30 |
| jok.PheonixM 0.1.2 | 1 | 1% | 19 |
| ph.melee.ArcherME 0.3 | 1 | 1% | 5 |
| fullsail.TimbotNoPrediction 1.0 | 1 | 1% | 3 |
| DBall.Anarchy 0.1 | 0 | 0% | 5 |
| jangs.ns51 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 264 rounds): 209695 melee ticks, 89200 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 39 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 39 ticks (257 rounds over 8); rounds whose longest gap at any count was over 8: 262; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 65368 sent, 59329 reached their opponent, 9566 virtual hits (16.1% of those reached).

## Melee bench: F30

hadur117.Hadur 3.27.1rsw against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 240 over 8 battles (30.0 per battle, most in one battle 34). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.5 | 86.5 | 146 / 280 | 2.08 | 21.2% | 44095 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1rsw | 1.0 | 21.2% | 146 |
| darkcanuck.B26354 1.06 | 2.3 | 15.5% | 56 |
| stelo.PastFuture 2.3.2 | 2.9 | 14.3% | 30 |
| oog.melee.Capulet 1.2 | 3.9 | 13.4% | 25 |
| intruder.PrairieWolf 2.61 | 5.4 | 9.8% | 6 |
| tripphippy.Alice 1.1 | 6.3 | 8.6% | 7 |
| ntc.Opposite 1.5 | 7.1 | 7.4% | 1 |
| fowl3628800.LightningBolt 2.6.0 | 7.3 | 7.2% | 9 |
| GarmBox.Anger 1.0 | 9.0 | 2.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.6 | 86.4 | 17 / 35 | 5640 |
| 2 | 1 | 68.2 | 83.2 | 16 / 35 | 5203 |
| 3 | 1 | 68.4 | 88.2 | 15 / 35 | 5017 |
| 4 | 1 | 71.0 | 88.2 | 22 / 35 | 6072 |
| 5 | 1 | 70.8 | 87.9 | 21 / 35 | 5853 |
| 6 | 1 | 68.8 | 84.6 | 18 / 35 | 5277 |
| 7 | 1 | 68.8 | 83.9 | 17 / 35 | 5480 |
| 8 | 1 | 70.3 | 89.6 | 20 / 35 | 5553 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| darkcanuck.B26354 1.06 | 83 | 75% |
| oog.melee.Capulet 1.2 | 41 | 76% |
| stelo.PastFuture 2.3.2 | 37 | 57% |
| tripphippy.Alice 1.1 | 16 | 81% |
| fowl3628800.LightningBolt 2.6.0 | 14 | 71% |
| intruder.PrairieWolf 2.61 | 11 | 82% |

Hadur died in 134 of 280 rounds, at a mean tick of 956. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| darkcanuck.B26354 1.06 | 47 | 35% | 105 |
| stelo.PastFuture 2.3.2 | 34 | 25% | 63 |
| oog.melee.Capulet 1.2 | 22 | 16% | 57 |
| tripphippy.Alice 1.1 | 11 | 8% | 21 |
| fowl3628800.LightningBolt 2.6.0 | 10 | 7% | 12 |
| ntc.Opposite 1.5 | 6 | 4% | 7 |
| intruder.PrairieWolf 2.61 | 3 | 2% | 13 |
| GarmBox.Anger 1.0 | 1 | 1% | 1 |

Posture (Hadur's M records, 267 rounds): 210871 melee ticks, 80354 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 80 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 80 ticks (260 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 59023 sent, 53318 reached their opponent, 9751 virtual hits (18.3% of those reached).

## Melee bench: F31

hadur117.Hadur 3.27.1rsw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 279 over 8 battles (34.9 per battle, most in one battle 42). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.5 | 83.9 | 121 / 280 | 2.45 | 17.8% | 37663 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1rsw | 1.4 | 17.8% | 121 |
| abc.Shadow 3.84i | 1.6 | 17.1% | 91 |
| gh.mini.Griezel 0.2 | 3.5 | 12.5% | 41 |
| d414.nano.Quantum 1.0.0 | 3.8 | 11.9% | 12 |
| spinnercat.micro.Tyger 0.1 | 4.8 | 10.6% | 10 |
| gh.nano.Grofvuil 0.2 | 6.0 | 8.4% | 3 |
| timmit.nano.TimDog 0.33 | 7.4 | 6.8% | 1 |
| Gecko.ultimateGeckoBot 1.0 | 8.0 | 5.5% | 0 |
| fm.mammillarias 1.3 | 9.0 | 4.9% | 0 |
| tlp.ThreeLeggedPig 1 | 9.6 | 4.5% | 2 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 66.2 | 81.9 | 14 / 35 | 4055 |
| 2 | 1 | 67.7 | 84.1 | 16 / 35 | 4980 |
| 3 | 1 | 66.8 | 83.2 | 11 / 35 | 4719 |
| 4 | 2 | 65.5 | 76.2 | 15 / 35 | 4391 |
| 5 | 1 | 69.9 | 89.2 | 21 / 35 | 5256 |
| 6 | 1 | 68.5 | 87.0 | 15 / 35 | 4796 |
| 7 | 1 | 69.3 | 88.3 | 17 / 35 | 5083 |
| 8 | 2 | 66.1 | 81.3 | 12 / 35 | 4383 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| abc.Shadow 3.84i | 83 | 65% |
| gh.mini.Griezel 0.2 | 53 | 64% |
| d414.nano.Quantum 1.0.0 | 22 | 82% |
| spinnercat.micro.Tyger 0.1 | 11 | 64% |
| timmit.nano.TimDog 0.33 | 5 | 80% |
| gh.nano.Grofvuil 0.2 | 4 | 75% |
| Gecko.ultimateGeckoBot 1.0 | 1 | 100% |

Hadur died in 159 of 280 rounds, at a mean tick of 843. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| abc.Shadow 3.84i | 73 | 46% | 132 |
| gh.mini.Griezel 0.2 | 36 | 23% | 69 |
| d414.nano.Quantum 1.0.0 | 19 | 12% | 32 |
| spinnercat.micro.Tyger 0.1 | 10 | 6% | 16 |
| gh.nano.Grofvuil 0.2 | 9 | 6% | 12 |
| timmit.nano.TimDog 0.33 | 5 | 3% | 9 |
| fm.mammillarias 1.3 | 3 | 2% | 3 |
| tlp.ThreeLeggedPig 1 | 2 | 1% | 4 |
| Gecko.ultimateGeckoBot 1.0 | 2 | 1% | 3 |

Posture (Hadur's M records, 268 rounds): 198295 melee ticks, 65185 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 33 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (268 rounds): longest scan gap while four or more were alive 33 ticks (261 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (268 rounds): 61313 sent, 55074 reached their opponent, 9505 virtual hits (17.3% of those reached).

## Melee bench: F32

hadur117.Hadur 3.27.1rsw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 305 over 8 battles (38.1 per battle, most in one battle 45). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.9 | 93.5 | 216 / 280 | 1.59 | 20.8% | 45888 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1rsw | 1.0 | 20.8% | 216 |
| kawigi.sbf.FloodHT 0.9.2 | 2.0 | 14.9% | 36 |
| apc.botM 3.0 | 3.1 | 11.4% | 13 |
| lxx.ConceptA 0.8 | 4.5 | 10.1% | 4 |
| vjik.UnViolation 1.1 | 5.1 | 9.3% | 7 |
| bayen.UbaMicro 1.4 | 5.4 | 8.9% | 2 |
| panzer.Panzer 0.2 | 7.5 | 7.1% | 0 |
| yk.JahMicro 1.0 | 8.1 | 6.3% | 1 |
| conscience.Electron 1.3g | 8.4 | 6.5% | 0 |
| donjezza.Jezza 1.0 | 9.9 | 4.8% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.0 | 91.7 | 26 / 35 | 6051 |
| 2 | 1 | 71.1 | 94.6 | 29 / 35 | 5500 |
| 3 | 1 | 70.9 | 92.4 | 27 / 35 | 5643 |
| 4 | 1 | 71.6 | 95.2 | 26 / 35 | 6041 |
| 5 | 1 | 72.0 | 94.3 | 29 / 35 | 6222 |
| 6 | 1 | 70.2 | 91.1 | 25 / 35 | 5713 |
| 7 | 1 | 69.9 | 93.3 | 27 / 35 | 5017 |
| 8 | 1 | 71.0 | 94.9 | 27 / 35 | 5701 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kawigi.sbf.FloodHT 0.9.2 | 134 | 87% |
| apc.botM 3.0 | 42 | 88% |
| lxx.ConceptA 0.8 | 24 | 92% |
| bayen.UbaMicro 1.4 | 14 | 93% |
| vjik.UnViolation 1.1 | 14 | 79% |
| yk.JahMicro 1.0 | 8 | 100% |
| donjezza.Jezza 1.0 | 4 | 100% |
| conscience.Electron 1.3g | 3 | 100% |
| panzer.Panzer 0.2 | 2 | 100% |

Hadur died in 65 of 280 rounds, at a mean tick of 739. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kawigi.sbf.FloodHT 0.9.2 | 25 | 38% | 143 |
| lxx.ConceptA 0.8 | 13 | 20% | 29 |
| apc.botM 3.0 | 8 | 12% | 46 |
| vjik.UnViolation 1.1 | 8 | 12% | 27 |
| bayen.UbaMicro 1.4 | 5 | 8% | 15 |
| conscience.Electron 1.3g | 3 | 5% | 6 |
| panzer.Panzer 0.2 | 2 | 3% | 6 |
| yk.JahMicro 1.0 | 1 | 2% | 4 |
| donjezza.Jezza 1.0 | 0 | 0% | 2 |

Posture (Hadur's M records, 265 rounds): 160889 melee ticks, 69476 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 56 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 56 ticks (260 rounds over 8); rounds whose longest gap at any count was over 8: 262; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 52887 sent, 46823 reached their opponent, 9295 virtual hits (19.9% of those reached).

## Melee bench: F33

hadur117.Hadur 3.27.1rsw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 303 over 8 battles (37.9 per battle, most in one battle 44). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.3 | 90.1 | 188 / 280 | 1.89 | 20.7% | 47182 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1rsw | 1.0 | 20.7% | 188 |
| maribo.Quester 0.3 | 2.0 | 15.3% | 34 |
| sheldor.melee.nano.NaturalScience 1.2.1 | 3.1 | 12.8% | 22 |
| gre.svman4.Leonidas 1.3.2 | 4.3 | 10.9% | 15 |
| labg.Cataclysm 2.05 | 4.6 | 10.5% | 18 |
| baal.nano.N 1.42 | 6.3 | 9.0% | 0 |
| kinsen.melee.Angsaichmophobia 1.8c | 6.8 | 7.9% | 3 |
| zyx.micro.Ant 1.1 | 8.4 | 5.3% | 0 |
| sanja.First 0.1 | 8.6 | 4.6% | 0 |
| com.blogspot.malinkody.DestrobotMalin 1.0 | 10.0 | 3.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.9 | 92.1 | 24 / 35 | 6036 |
| 2 | 1 | 70.0 | 85.7 | 20 / 35 | 5841 |
| 3 | 1 | 68.9 | 82.5 | 18 / 35 | 5457 |
| 4 | 1 | 70.7 | 88.3 | 22 / 35 | 5753 |
| 5 | 1 | 72.4 | 94.0 | 26 / 35 | 6174 |
| 6 | 1 | 72.1 | 92.7 | 26 / 35 | 6073 |
| 7 | 1 | 72.2 | 92.4 | 25 / 35 | 6083 |
| 8 | 1 | 72.2 | 93.3 | 27 / 35 | 5765 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| maribo.Quester 0.3 | 93 | 94% |
| sheldor.melee.nano.NaturalScience 1.2.1 | 53 | 81% |
| gre.svman4.Leonidas 1.3.2 | 32 | 88% |
| labg.Cataclysm 2.05 | 20 | 75% |
| baal.nano.N 1.42 | 8 | 100% |
| kinsen.melee.Angsaichmophobia 1.8c | 7 | 86% |
| zyx.micro.Ant 1.1 | 1 | 100% |

Hadur died in 93 of 280 rounds, at a mean tick of 913. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| maribo.Quester 0.3 | 23 | 25% | 93 |
| sheldor.melee.nano.NaturalScience 1.2.1 | 21 | 23% | 66 |
| gre.svman4.Leonidas 1.3.2 | 20 | 22% | 35 |
| labg.Cataclysm 2.05 | 13 | 14% | 40 |
| kinsen.melee.Angsaichmophobia 1.8c | 8 | 9% | 20 |
| baal.nano.N 1.42 | 5 | 5% | 17 |
| sanja.First 0.1 | 2 | 2% | 5 |
| com.blogspot.malinkody.DestrobotMalin 1.0 | 1 | 1% | 1 |
| zyx.micro.Ant 1.1 | 0 | 0% | 1 |

Posture (Hadur's M records, 265 rounds): 215059 melee ticks, 63182 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 52 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 52 ticks (259 rounds over 8); rounds whose longest gap at any count was over 8: 261; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 68023 sent, 61920 reached their opponent, 9908 virtual hits (16.0% of those reached).

## Melee bench: F34

hadur117.Hadur 3.27.1rsw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 252 over 8 battles (31.5 per battle, most in one battle 39). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.4 | 92.3 | 192 / 280 | 1.70 | 21.2% | 53594 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1rsw | 1.0 | 21.2% | 192 |
| kid.Gladiator .7.2 | 2.4 | 15.2% | 28 |
| stelo.Spread 0.9 | 2.6 | 15.0% | 37 |
| jcs.Seth 1.8 | 4.1 | 11.5% | 18 |
| tcf.Reach 3 | 4.9 | 10.6% | 5 |
| cli.Dancer 1.1 | 6.0 | 8.9% | 1 |
| ratosh.Wesco 1.4 | 7.0 | 7.5% | 0 |
| amk.Punbot.Punbot 0.01 | 8.1 | 4.5% | 0 |
| sample.VelociRobot 1.0 | 9.0 | 3.2% | 0 |
| sample.RamFire 1.0 | 9.9 | 2.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.7 | 94.9 | 29 / 35 | 7221 |
| 2 | 1 | 72.6 | 91.7 | 25 / 35 | 6770 |
| 3 | 1 | 70.5 | 87.6 | 17 / 35 | 6044 |
| 4 | 1 | 72.3 | 89.8 | 23 / 35 | 6951 |
| 5 | 1 | 71.6 | 93.0 | 22 / 35 | 6130 |
| 6 | 1 | 72.8 | 93.7 | 25 / 35 | 6849 |
| 7 | 1 | 72.5 | 92.1 | 26 / 35 | 6640 |
| 8 | 1 | 73.4 | 95.2 | 25 / 35 | 6989 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kid.Gladiator .7.2 | 97 | 84% |
| stelo.Spread 0.9 | 65 | 82% |
| jcs.Seth 1.8 | 43 | 84% |
| tcf.Reach 3 | 12 | 100% |
| ratosh.Wesco 1.4 | 5 | 100% |
| cli.Dancer 1.1 | 4 | 100% |
| amk.Punbot.Punbot 0.01 | 1 | 100% |

Hadur died in 89 of 280 rounds, at a mean tick of 1008. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kid.Gladiator .7.2 | 30 | 34% | 86 |
| stelo.Spread 0.9 | 28 | 31% | 85 |
| jcs.Seth 1.8 | 15 | 17% | 57 |
| tcf.Reach 3 | 11 | 12% | 31 |
| ratosh.Wesco 1.4 | 3 | 3% | 11 |
| cli.Dancer 1.1 | 1 | 1% | 9 |
| amk.Punbot.Punbot 0.01 | 0 | 0% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 265 rounds): 211809 melee ticks, 122906 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 38 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 38 ticks (255 rounds over 8); rounds whose longest gap at any count was over 8: 260; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 64070 sent, 57904 reached their opponent, 10215 virtual hits (17.6% of those reached).

## Melee bench: F35

hadur117.Hadur 3.27.1rsw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 207 over 8 battles (25.9 per battle, most in one battle 30). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.6 | 87.3 | 124 / 280 | 2.14 | 18.4% | 39074 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1rsw | 1.5 | 18.4% | 124 |
| cz.libors.Ogi v1 | 1.5 | 18.2% | 131 |
| gh.mini.Gruwel 0.9 | 3.5 | 12.4% | 8 |
| dmh.robocode.robot.BlackDeath 9.2 | 3.8 | 12.2% | 14 |
| rz.HawkOnFire 0.1 | 4.8 | 11.3% | 3 |
| wit.Chuliath 1.0 | 6.4 | 6.7% | 0 |
| amk.ShizzleStiX.ShizzleStiX 0.6 | 6.9 | 6.1% | 0 |
| myl.nano.KomoriNinja 1.1 | 7.8 | 5.6% | 1 |
| dans.Cinnamon 1.2 | 9.3 | 4.8% | 0 |
| stelo.MyAgileRobot 0.2 | 9.8 | 4.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.6 | 86.7 | 16 / 35 | 4940 |
| 2 | 2 | 67.6 | 85.1 | 15 / 35 | 4869 |
| 3 | 1 | 69.6 | 90.8 | 16 / 35 | 4951 |
| 4 | 1 | 69.4 | 90.8 | 18 / 35 | 4766 |
| 5 | 2 | 68.3 | 85.7 | 14 / 35 | 4859 |
| 6 | 1 | 70.1 | 91.1 | 17 / 35 | 5305 |
| 7 | 2 | 67.0 | 84.1 | 13 / 35 | 4574 |
| 8 | 2 | 67.9 | 84.4 | 15 / 35 | 4810 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| cz.libors.Ogi v1 | 132 | 50% |
| gh.mini.Gruwel 0.9 | 35 | 86% |
| rz.HawkOnFire 0.1 | 18 | 94% |
| dmh.robocode.robot.BlackDeath 9.2 | 17 | 65% |

Hadur died in 157 of 280 rounds, at a mean tick of 1016. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| cz.libors.Ogi v1 | 91 | 58% | 155 |
| dmh.robocode.robot.BlackDeath 9.2 | 30 | 19% | 45 |
| gh.mini.Gruwel 0.9 | 19 | 12% | 47 |
| rz.HawkOnFire 0.1 | 8 | 5% | 21 |
| amk.ShizzleStiX.ShizzleStiX 0.6 | 6 | 4% | 6 |
| wit.Chuliath 1.0 | 1 | 1% | 1 |
| dans.Cinnamon 1.2 | 1 | 1% | 1 |
| stelo.MyAgileRobot 0.2 | 0 | 0% | 2 |
| myl.nano.KomoriNinja 1.1 | 0 | 0% | 2 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 269 rounds): 192678 melee ticks, 128606 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 28 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (269 rounds): longest scan gap while four or more were alive 28 ticks (252 rounds over 8); rounds whose longest gap at any count was over 8: 262; robots dropped as dead without a death event: 0.

Targeting waves (269 rounds): 57064 sent, 50786 reached their opponent, 8250 virtual hits (16.2% of those reached).

## Melee bench: F36

hadur117.Hadur 3.27.1rsw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 307 over 8 battles (38.4 per battle, most in one battle 45). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.9 | 96.0 | 241 / 280 | 1.36 | 23.1% | 57216 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1rsw | 1.0 | 23.1% | 241 |
| bzdp.Pansy 2.1 | 2.4 | 12.0% | 7 |
| alpha.RainingFire 1.0 | 3.3 | 11.6% | 10 |
| mz.Cork 0.1 | 4.5 | 11.1% | 7 |
| bvh.micro.Freya 0.3 | 4.8 | 10.7% | 8 |
| m3thos.Eva02 0.7.1 | 5.4 | 10.2% | 6 |
| bvh.mini.Fenrir 0.39 | 6.8 | 8.9% | 1 |
| dl.BetterWalls 1.0 | 8.0 | 5.3% | 0 |
| sample.MyFirstRobot 1.0 | 9.5 | 3.4% | 1 |
| squidM.TentalceMeleeNano 1.1 | 9.5 | 3.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.1 | 96.8 | 32 / 35 | 6987 |
| 2 | 1 | 74.2 | 98.1 | 31 / 35 | 6923 |
| 3 | 1 | 73.8 | 95.6 | 29 / 35 | 7222 |
| 4 | 1 | 74.2 | 97.5 | 31 / 35 | 7233 |
| 5 | 1 | 73.5 | 94.0 | 28 / 35 | 7236 |
| 6 | 1 | 74.7 | 97.1 | 31 / 35 | 7749 |
| 7 | 1 | 73.5 | 94.3 | 30 / 35 | 7039 |
| 8 | 1 | 73.3 | 94.6 | 29 / 35 | 6827 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| bvh.micro.Freya 0.3 | 55 | 91% |
| bzdp.Pansy 2.1 | 54 | 98% |
| mz.Cork 0.1 | 50 | 96% |
| alpha.RainingFire 1.0 | 45 | 93% |
| bvh.mini.Fenrir 0.39 | 23 | 100% |
| m3thos.Eva02 0.7.1 | 23 | 100% |
| dl.BetterWalls 1.0 | 1 | 100% |

Hadur died in 39 of 280 rounds, at a mean tick of 723. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| mz.Cork 0.1 | 8 | 21% | 57 |
| m3thos.Eva02 0.7.1 | 7 | 18% | 34 |
| bvh.mini.Fenrir 0.39 | 7 | 18% | 22 |
| bzdp.Pansy 2.1 | 6 | 15% | 68 |
| bvh.micro.Freya 0.3 | 6 | 15% | 45 |
| alpha.RainingFire 1.0 | 4 | 10% | 40 |
| dl.BetterWalls 1.0 | 1 | 3% | 8 |
| sample.MyFirstRobot 1.0 | 0 | 0% | 3 |

Posture (Hadur's M records, 265 rounds): 187639 melee ticks, 60009 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 47 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 47 ticks (253 rounds over 8); rounds whose longest gap at any count was over 8: 259; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 61036 sent, 55114 reached their opponent, 12242 virtual hits (22.2% of those reached).

## Melee bench: F37

hadur117.Hadur 3.27.1rsw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 376 over 8 battles (47.0 per battle, most in one battle 52). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.1 | 93.3 | 243 / 280 | 1.60 | 21.4% | 54520 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1rsw | 1.0 | 21.4% | 243 |
| com.syncleus.robocode.Dreadnaught 0.1 | 2.0 | 10.9% | 7 |
| germ.TheMind .2 | 4.0 | 9.7% | 7 |
| EBBU.Sim2 1.02 | 4.9 | 9.2% | 2 |
| agrach.Dalek 1.0 | 5.3 | 9.2% | 6 |
| stelo.UntouchableNano 1.3 | 6.6 | 8.3% | 8 |
| mn.nano.perceptual.Impact 1.3.0 | 6.9 | 8.3% | 0 |
| lmk.ACPFinal 0.1 | 7.0 | 8.3% | 1 |
| mb.Beast 0.1 | 8.1 | 7.6% | 3 |
| skm.Ryubot 1.0 | 9.3 | 7.1% | 3 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.4 | 94.6 | 31 / 35 | 6752 |
| 2 | 1 | 69.7 | 87.3 | 28 / 35 | 6676 |
| 3 | 1 | 70.6 | 90.5 | 28 / 35 | 6856 |
| 4 | 1 | 70.1 | 91.1 | 28 / 35 | 6516 |
| 5 | 1 | 72.3 | 98.4 | 33 / 35 | 7029 |
| 6 | 1 | 71.1 | 94.6 | 32 / 35 | 6420 |
| 7 | 1 | 70.9 | 92.1 | 29 / 35 | 7054 |
| 8 | 1 | 72.8 | 98.1 | 34 / 35 | 7217 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| agrach.Dalek 1.0 | 46 | 100% |
| com.syncleus.robocode.Dreadnaught 0.1 | 41 | 95% |
| stelo.UntouchableNano 1.3 | 39 | 97% |
| EBBU.Sim2 1.02 | 29 | 100% |
| germ.TheMind .2 | 26 | 100% |
| lmk.ACPFinal 0.1 | 23 | 100% |
| mb.Beast 0.1 | 23 | 100% |
| skm.Ryubot 1.0 | 19 | 100% |

Hadur died in 38 of 280 rounds, at a mean tick of 380. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| mn.nano.perceptual.Impact 1.3.0 | 8 | 21% | 15 |
| agrach.Dalek 1.0 | 6 | 16% | 48 |
| com.syncleus.robocode.Dreadnaught 0.1 | 5 | 13% | 54 |
| EBBU.Sim2 1.02 | 5 | 13% | 38 |
| mb.Beast 0.1 | 5 | 13% | 38 |
| lmk.ACPFinal 0.1 | 4 | 11% | 21 |
| stelo.UntouchableNano 1.3 | 2 | 5% | 34 |
| germ.TheMind .2 | 2 | 5% | 23 |
| skm.Ryubot 1.0 | 1 | 3% | 6 |

Posture (Hadur's M records, 264 rounds): 122992 melee ticks, 31187 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 73 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 73 ticks (211 rounds over 8); rounds whose longest gap at any count was over 8: 218; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 40416 sent, 34519 reached their opponent, 10459 virtual hits (30.3% of those reached).

## Melee bench: F38

hadur117.Hadur 3.27.1rsw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 228 over 8 battles (28.5 per battle, most in one battle 34). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.6 | 94.2 | 220 / 280 | 1.52 | 21.7% | 51450 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1rsw | 1.0 | 21.7% | 220 |
| justin.Mallais 14.0 | 2.0 | 15.1% | 25 |
| bvh.mini.Freya 0.55 | 3.3 | 12.2% | 13 |
| bts.mega.Gnarly 1.4 | 4.3 | 11.3% | 14 |
| cs.Wren 1.0 | 4.8 | 10.8% | 4 |
| kdf.KoulDestroyer 1.0 | 5.8 | 9.3% | 3 |
| davidalves.net.DuelistNanoMelee 1.01 | 7.4 | 6.5% | 0 |
| kawigi.spare.SpareParts 0.7.6nosnd | 7.9 | 5.6% | 0 |
| matt.UnderDark3 2.4.34 | 9.3 | 3.9% | 1 |
| bzdp.BoxCar 2.0 | 9.5 | 3.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.7 | 92.4 | 27 / 35 | 6129 |
| 2 | 1 | 72.6 | 95.9 | 27 / 35 | 6254 |
| 3 | 1 | 73.7 | 96.8 | 29 / 35 | 7099 |
| 4 | 1 | 73.0 | 95.2 | 28 / 35 | 6387 |
| 5 | 1 | 71.7 | 90.5 | 29 / 35 | 6171 |
| 6 | 1 | 73.4 | 96.8 | 29 / 35 | 6592 |
| 7 | 1 | 72.9 | 96.2 | 27 / 35 | 6465 |
| 8 | 1 | 71.5 | 90.2 | 24 / 35 | 6353 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| justin.Mallais 14.0 | 134 | 92% |
| bts.mega.Gnarly 1.4 | 44 | 86% |
| bvh.mini.Freya 0.55 | 33 | 85% |
| kdf.KoulDestroyer 1.0 | 23 | 91% |
| cs.Wren 1.0 | 13 | 77% |

Hadur died in 61 of 280 rounds, at a mean tick of 773. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| justin.Mallais 14.0 | 16 | 26% | 123 |
| bts.mega.Gnarly 1.4 | 14 | 23% | 58 |
| bvh.mini.Freya 0.55 | 9 | 15% | 30 |
| cs.Wren 1.0 | 8 | 13% | 28 |
| kdf.KoulDestroyer 1.0 | 8 | 13% | 23 |
| davidalves.net.DuelistNanoMelee 1.01 | 2 | 3% | 7 |
| matt.UnderDark3 2.4.34 | 2 | 3% | 4 |
| bzdp.BoxCar 2.0 | 2 | 3% | 2 |
| kawigi.spare.SpareParts 0.7.6nosnd | 0 | 0% | 5 |

Posture (Hadur's M records, 264 rounds): 175053 melee ticks, 59497 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 31 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 31 ticks (262 rounds over 8); rounds whose longest gap at any count was over 8: 263; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 55051 sent, 48648 reached their opponent, 10943 virtual hits (22.5% of those reached).

## Melee bench: F39

hadur117.Hadur 3.27.1rsw against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 232 over 8 battles (29.0 per battle, most in one battle 33). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.3 | 95.5 | 235 / 280 | 1.36 | 24.8% | 54853 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1rsw | 1.0 | 24.8% | 235 |
| bvh.fry.Freya 0.82 | 2.0 | 16.1% | 14 |
| az.Ololobot 0.2.4 | 3.0 | 13.7% | 29 |
| winamp32.micro.MicroMacro 1.0 | 4.3 | 9.4% | 0 |
| gimp.GimpBot 0.1 | 4.9 | 9.1% | 0 |
| apollokidd.ApolloKidd 0.9 | 6.4 | 7.8% | 0 |
| stelo.SoRobotNanoMelee 1.2 | 6.9 | 7.5% | 2 |
| whitesquare.robots.SkynetAdvanced 1.1 | 8.0 | 6.0% | 0 |
| dcs.Eater_of_Worlds 1.1.3-A | 8.6 | 5.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.1 | 96.1 | 31 / 35 | 7141 |
| 2 | 1 | 73.0 | 93.2 | 27 / 35 | 6943 |
| 3 | 1 | 73.3 | 97.5 | 33 / 35 | 6543 |
| 4 | 1 | 72.7 | 95.4 | 25 / 35 | 6649 |
| 5 | 1 | 73.5 | 96.4 | 32 / 35 | 6984 |
| 6 | 1 | 73.9 | 98.6 | 32 / 35 | 6896 |
| 7 | 1 | 72.0 | 92.9 | 26 / 35 | 6567 |
| 8 | 1 | 73.5 | 93.9 | 29 / 35 | 7130 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| bvh.fry.Freya 0.82 | 120 | 94% |
| az.Ololobot 0.2.4 | 116 | 83% |
| winamp32.micro.MicroMacro 1.0 | 14 | 100% |
| gimp.GimpBot 0.1 | 9 | 100% |
| stelo.SoRobotNanoMelee 1.2 | 2 | 100% |
| apollokidd.ApolloKidd 0.9 | 1 | 100% |

Hadur died in 45 of 280 rounds, at a mean tick of 1014. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| az.Ololobot 0.2.4 | 20 | 44% | 122 |
| bvh.fry.Freya 0.82 | 18 | 40% | 95 |
| gimp.GimpBot 0.1 | 3 | 7% | 25 |
| apollokidd.ApolloKidd 0.9 | 2 | 4% | 9 |
| winamp32.micro.MicroMacro 1.0 | 1 | 2% | 22 |
| stelo.SoRobotNanoMelee 1.2 | 1 | 2% | 3 |
| whitesquare.robots.SkynetAdvanced 1.1 | 0 | 0% | 4 |

Posture (Hadur's M records, 265 rounds): 191075 melee ticks, 113209 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 83 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 83 ticks (259 rounds over 8); rounds whose longest gap at any count was over 8: 261; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 55432 sent, 49992 reached their opponent, 10026 virtual hits (20.1% of those reached).

## Melee bench: F40

hadur117.Hadur 3.27.1rsw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 309 over 8 battles (38.6 per battle, most in one battle 52). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.8 | 93.8 | 211 / 280 | 1.55 | 22.0% | 52411 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1rsw | 1.0 | 22.0% | 211 |
| kawigi.mini.Coriantumr 1.1 | 2.3 | 14.4% | 33 |
| kano.gamma.KanoGamma 1.8 | 2.9 | 12.6% | 14 |
| mz.AntiGrav 1.0 | 4.6 | 10.5% | 4 |
| Polkwane.SmashMelee 1.0 | 4.8 | 10.0% | 5 |
| stelo.Randomness 1.0 | 6.0 | 9.2% | 8 |
| alpha.BlackIce 1.0 | 6.5 | 8.6% | 5 |
| amk.superstrike.SuperStrike 0.3 | 8.0 | 6.6% | 0 |
| testantiswapgun.AntiSwap 1.0 | 9.1 | 3.3% | 0 |
| sample.Corners 1.0 | 9.9 | 2.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.0 | 94.3 | 25 / 35 | 6665 |
| 2 | 1 | 73.6 | 97.1 | 29 / 35 | 6516 |
| 3 | 1 | 74.0 | 96.5 | 29 / 35 | 7157 |
| 4 | 1 | 72.0 | 89.5 | 26 / 35 | 6697 |
| 5 | 1 | 72.1 | 93.0 | 26 / 35 | 6110 |
| 6 | 1 | 73.8 | 97.1 | 29 / 35 | 6682 |
| 7 | 1 | 72.8 | 93.7 | 25 / 35 | 6374 |
| 8 | 1 | 71.3 | 89.5 | 22 / 35 | 6210 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kawigi.mini.Coriantumr 1.1 | 98 | 84% |
| kano.gamma.KanoGamma 1.8 | 59 | 85% |
| mz.AntiGrav 1.0 | 23 | 100% |
| Polkwane.SmashMelee 1.0 | 22 | 95% |
| stelo.Randomness 1.0 | 21 | 95% |
| alpha.BlackIce 1.0 | 13 | 92% |
| amk.superstrike.SuperStrike 0.3 | 3 | 100% |

Hadur died in 69 of 280 rounds, at a mean tick of 873. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kawigi.mini.Coriantumr 1.1 | 27 | 39% | 78 |
| kano.gamma.KanoGamma 1.8 | 14 | 20% | 76 |
| Polkwane.SmashMelee 1.0 | 11 | 16% | 29 |
| stelo.Randomness 1.0 | 7 | 10% | 39 |
| alpha.BlackIce 1.0 | 4 | 6% | 19 |
| amk.superstrike.SuperStrike 0.3 | 4 | 6% | 15 |
| mz.AntiGrav 1.0 | 2 | 3% | 21 |
| testantiswapgun.AntiSwap 1.0 | 0 | 0% | 2 |

Posture (Hadur's M records, 266 rounds): 195415 melee ticks, 53678 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 71 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 71 ticks (262 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 1.

Targeting waves (266 rounds): 61084 sent, 54847 reached their opponent, 11485 virtual hits (20.9% of those reached).

## Melee bench: F41

hadur117.Hadur 3.27.1rsw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 211 over 8 battles (26.4 per battle, most in one battle 32). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.9 | 91.3 | 192 / 280 | 1.78 | 20.3% | 44081 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1rsw | 1.0 | 20.3% | 192 |
| eem.EvBotNG v12.8 | 2.0 | 15.5% | 60 |
| ary.Swarm 1.1 | 3.3 | 12.7% | 8 |
| lessonz.robocode.Oz 0.5.0 | 3.9 | 11.6% | 10 |
| simonton.nano.MeleeSeed 1.8 | 4.9 | 10.6% | 9 |
| shrub.Silver v048 | 6.1 | 8.8% | 1 |
| zyx.nano.Ant 1.1 | 6.9 | 7.2% | 0 |
| stelo.Mirror 1.1 | 8.5 | 5.9% | 1 |
| jsal.Jsalbot 1.0 | 8.5 | 5.4% | 0 |
| acogdev.alpha 0.2 | 10.0 | 2.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.8 | 82.5 | 22 / 35 | 5290 |
| 2 | 1 | 70.2 | 87.6 | 22 / 35 | 5374 |
| 3 | 1 | 70.8 | 92.7 | 23 / 35 | 5214 |
| 4 | 1 | 71.7 | 94.3 | 25 / 35 | 5665 |
| 5 | 1 | 70.6 | 91.7 | 23 / 35 | 5489 |
| 6 | 1 | 71.8 | 94.0 | 25 / 35 | 5722 |
| 7 | 1 | 71.7 | 92.7 | 25 / 35 | 5884 |
| 8 | 1 | 71.6 | 95.2 | 27 / 35 | 5443 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.EvBotNG v12.8 | 122 | 77% |
| ary.Swarm 1.1 | 37 | 92% |
| lessonz.robocode.Oz 0.5.0 | 36 | 92% |
| simonton.nano.MeleeSeed 1.8 | 24 | 88% |
| shrub.Silver v048 | 6 | 100% |
| zyx.nano.Ant 1.1 | 2 | 100% |
| jsal.Jsalbot 1.0 | 1 | 100% |
| stelo.Mirror 1.1 | 1 | 100% |

Hadur died in 88 of 280 rounds, at a mean tick of 955. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.EvBotNG v12.8 | 42 | 48% | 137 |
| lessonz.robocode.Oz 0.5.0 | 17 | 19% | 37 |
| ary.Swarm 1.1 | 11 | 13% | 42 |
| simonton.nano.MeleeSeed 1.8 | 8 | 9% | 31 |
| shrub.Silver v048 | 5 | 6% | 16 |
| stelo.Mirror 1.1 | 3 | 3% | 8 |
| zyx.nano.Ant 1.1 | 1 | 1% | 3 |
| acogdev.alpha 0.2 | 1 | 1% | 1 |
| jsal.Jsalbot 1.0 | 0 | 0% | 2 |

Posture (Hadur's M records, 265 rounds): 196888 melee ticks, 107722 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 79 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 79 ticks (252 rounds over 8); rounds whose longest gap at any count was over 8: 257; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 61371 sent, 55199 reached their opponent, 8984 virtual hits (16.3% of those reached).

## Melee bench: F42

hadur117.Hadur 3.27.1rsw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 256 over 8 battles (32.0 per battle, most in one battle 50). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.4 | 97.1 | 250 / 280 | 1.26 | 23.6% | 62673 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1rsw | 1.0 | 23.6% | 250 |
| wompi.Wallaby 5.1 | 2.0 | 14.4% | 16 |
| maribo.mini.MiniQuester 0.1 | 3.0 | 13.4% | 7 |
| ara.Shera 0.88 | 4.0 | 11.6% | 6 |
| amz.NanoClone 1.41 | 5.0 | 8.9% | 0 |
| dsw.StaticD 1.0 | 6.3 | 6.7% | 1 |
| maribo.IotaCT 1.1 | 7.8 | 6.0% | 0 |
| stelo.MirrorMicro 1.0 | 8.1 | 5.6% | 0 |
| mme.NikeEnhanced 2.0 | 8.1 | 5.5% | 0 |
| de.simpleworks.robocode.bots.swiBot 1.1 | 9.8 | 4.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 75.1 | 99.4 | 34 / 35 | 8148 |
| 2 | 1 | 74.0 | 96.2 | 30 / 35 | 7604 |
| 3 | 1 | 74.0 | 96.2 | 30 / 35 | 7783 |
| 4 | 1 | 74.4 | 98.7 | 33 / 35 | 7599 |
| 5 | 1 | 74.7 | 97.8 | 31 / 35 | 8156 |
| 6 | 1 | 74.4 | 96.8 | 31 / 35 | 7785 |
| 7 | 1 | 73.7 | 96.2 | 31 / 35 | 7462 |
| 8 | 1 | 74.5 | 95.9 | 30 / 35 | 8136 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| wompi.Wallaby 5.1 | 144 | 97% |
| maribo.mini.MiniQuester 0.1 | 85 | 100% |
| ara.Shera 0.88 | 14 | 86% |
| dsw.StaticD 1.0 | 5 | 100% |
| mme.NikeEnhanced 2.0 | 3 | 100% |
| stelo.MirrorMicro 1.0 | 2 | 100% |
| amz.NanoClone 1.41 | 1 | 100% |

Hadur died in 30 of 280 rounds, at a mean tick of 809. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| wompi.Wallaby 5.1 | 11 | 37% | 127 |
| ara.Shera 0.88 | 11 | 37% | 41 |
| maribo.mini.MiniQuester 0.1 | 4 | 13% | 77 |
| amz.NanoClone 1.41 | 3 | 10% | 12 |
| dsw.StaticD 1.0 | 1 | 3% | 12 |
| stelo.MirrorMicro 1.0 | 0 | 0% | 4 |
| maribo.IotaCT 1.1 | 0 | 0% | 3 |
| de.simpleworks.robocode.bots.swiBot 1.1 | 0 | 0% | 2 |
| mme.NikeEnhanced 2.0 | 0 | 0% | 2 |

Posture (Hadur's M records, 264 rounds): 191819 melee ticks, 66376 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 32 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 32 ticks (254 rounds over 8); rounds whose longest gap at any count was over 8: 259; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 59730 sent, 53819 reached their opponent, 12754 virtual hits (23.7% of those reached).

## Melee bench: F43

hadur117.Hadur 3.27.1rsw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 219 over 8 battles (27.4 per battle, most in one battle 31). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.4 | 85.4 | 94 / 280 | 2.32 | 18.3% | 43052 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| jk.melee.Neuromancer 7.12 | 1.1 | 19.5% | 159 |
| hadur117.Hadur 3.27.1rsw | 1.9 | 18.3% | 94 |
| brainfade.melee.Dusk 0.44 | 3.5 | 12.2% | 20 |
| dummy.micro.Sparrow 2.5 | 3.9 | 11.6% | 4 |
| wcsv.melee.EngineerMelee 0.1 | 4.6 | 11.0% | 3 |
| Krabb.akim2.Akim2 1.1b | 6.0 | 9.5% | 2 |
| jab.DiamondStealer 5 | 7.3 | 7.2% | 0 |
| mz.NanoGod 2.02 | 7.8 | 6.9% | 0 |
| cvt.Firsty 1.0 | 9.0 | 3.4% | 0 |
| sample.SittingDuck 1.0 | 10.0 | 0.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 69.1 | 84.8 | 11 / 35 | 5279 |
| 2 | 2 | 68.9 | 82.9 | 11 / 35 | 5557 |
| 3 | 2 | 68.4 | 82.9 | 10 / 35 | 5165 |
| 4 | 2 | 69.7 | 86.7 | 13 / 35 | 5400 |
| 5 | 2 | 70.2 | 87.6 | 12 / 35 | 5597 |
| 6 | 2 | 69.3 | 83.8 | 12 / 35 | 5377 |
| 7 | 1 | 69.6 | 86.7 | 14 / 35 | 5386 |
| 8 | 2 | 69.6 | 87.6 | 11 / 35 | 5291 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| jk.melee.Neuromancer 7.12 | 123 | 39% |
| brainfade.melee.Dusk 0.44 | 31 | 81% |
| dummy.micro.Sparrow 2.5 | 15 | 80% |
| wcsv.melee.EngineerMelee 0.1 | 8 | 75% |
| Krabb.akim2.Akim2 1.1b | 2 | 50% |
| jab.DiamondStealer 5 | 1 | 100% |

Hadur died in 188 of 280 rounds, at a mean tick of 1586. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| jk.melee.Neuromancer 7.12 | 125 | 66% | 175 |
| brainfade.melee.Dusk 0.44 | 25 | 13% | 50 |
| dummy.micro.Sparrow 2.5 | 16 | 9% | 24 |
| wcsv.melee.EngineerMelee 0.1 | 9 | 5% | 13 |
| Krabb.akim2.Akim2 1.1b | 5 | 3% | 8 |
| jab.DiamondStealer 5 | 4 | 2% | 6 |
| mz.NanoGod 2.02 | 3 | 2% | 4 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 268 rounds): 201490 melee ticks, 231641 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 32 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (268 rounds): longest scan gap while four or more were alive 32 ticks (257 rounds over 8); rounds whose longest gap at any count was over 8: 261; robots dropped as dead without a death event: 0.

Targeting waves (268 rounds): 61326 sent, 55054 reached their opponent, 9918 virtual hits (18.0% of those reached).

## Melee bench: F44

hadur117.Hadur 3.27.1rsw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 276 over 8 battles (34.5 per battle, most in one battle 45). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.1 | 96.3 | 235 / 280 | 1.33 | 23.3% | 59976 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1rsw | 1.0 | 23.3% | 235 |
| stelo.Liblix 0.3.1 | 2.1 | 14.8% | 28 |
| tzu.TheArtOfWar 1.2 | 2.9 | 14.0% | 16 |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 4.0 | 9.9% | 1 |
| disan.Chair 2.2.0 | 6.0 | 7.5% | 2 |
| wompi.Quokka 1.6 | 6.0 | 7.1% | 0 |
| stf.PanzerGeneral 0.1 | 6.9 | 6.9% | 0 |
| jwirde.Gort 2.0 | 7.3 | 6.7% | 0 |
| amk.jointstrike.JointStrike 0.2 | 9.3 | 4.9% | 0 |
| sample.Crazy 1.0 | 9.6 | 4.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 75.1 | 99.0 | 32 / 35 | 7984 |
| 2 | 1 | 74.9 | 97.5 | 29 / 35 | 7896 |
| 3 | 1 | 74.1 | 98.1 | 31 / 35 | 7272 |
| 4 | 1 | 74.2 | 98.1 | 31 / 35 | 7351 |
| 5 | 1 | 73.1 | 93.3 | 27 / 35 | 7532 |
| 6 | 1 | 74.6 | 97.1 | 32 / 35 | 7518 |
| 7 | 1 | 74.3 | 96.5 | 32 / 35 | 7349 |
| 8 | 1 | 72.1 | 90.8 | 21 / 35 | 7074 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| stelo.Liblix 0.3.1 | 129 | 88% |
| tzu.TheArtOfWar 1.2 | 88 | 93% |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 21 | 95% |
| disan.Chair 2.2.0 | 9 | 89% |
| stf.PanzerGeneral 0.1 | 5 | 100% |
| sample.Crazy 1.0 | 3 | 100% |
| wompi.Quokka 1.6 | 2 | 100% |
| amk.jointstrike.JointStrike 0.2 | 1 | 100% |
| jwirde.Gort 2.0 | 1 | 100% |

Hadur died in 47 of 280 rounds, at a mean tick of 1001. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| stelo.Liblix 0.3.1 | 22 | 47% | 134 |
| tzu.TheArtOfWar 1.2 | 13 | 28% | 86 |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 6 | 13% | 22 |
| amk.jointstrike.JointStrike 0.2 | 2 | 4% | 5 |
| disan.Chair 2.2.0 | 1 | 2% | 12 |
| jwirde.Gort 2.0 | 1 | 2% | 4 |
| wompi.Quokka 1.6 | 1 | 2% | 3 |
| stf.PanzerGeneral 0.1 | 0 | 0% | 9 |
| sample.Crazy 1.0 | 0 | 0% | 3 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 265 rounds): 192469 melee ticks, 67883 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 36 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 36 ticks (254 rounds over 8); rounds whose longest gap at any count was over 8: 258; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 63339 sent, 57473 reached their opponent, 12654 virtual hits (22.0% of those reached).

## Melee bench: F45

hadur117.Hadur 3.27.1rsw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 283 over 8 battles (35.4 per battle, most in one battle 42). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.1 | 92.5 | 180 / 280 | 1.67 | 21.8% | 54160 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1rsw | 1.0 | 21.8% | 180 |
| jje.BagPuss 1.2 | 2.1 | 12.4% | 10 |
| myl.nano.Graviton 1.10 | 3.5 | 10.9% | 5 |
| eem.IWillFireNoBullet v2.8 | 4.5 | 10.7% | 70 |
| sul.Lunar 1.1 | 5.3 | 9.7% | 7 |
| pez.mini.ChironexFleckeri 0.5 | 6.3 | 8.9% | 4 |
| fm.claire 1.7 | 6.4 | 8.6% | 2 |
| hvilela.HVilela 0.9 | 7.0 | 8.5% | 0 |
| wit.Deep7 2.0 | 9.0 | 4.9% | 2 |
| abud.ThirdRobo 1.0 | 10.0 | 3.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.8 | 97.5 | 29 / 35 | 7052 |
| 2 | 1 | 71.0 | 88.6 | 17 / 35 | 6664 |
| 3 | 1 | 72.3 | 93.0 | 25 / 35 | 6718 |
| 4 | 1 | 70.8 | 89.5 | 18 / 35 | 6625 |
| 5 | 1 | 72.4 | 94.3 | 23 / 35 | 6731 |
| 6 | 1 | 73.1 | 95.2 | 26 / 35 | 6888 |
| 7 | 1 | 71.6 | 90.5 | 21 / 35 | 6654 |
| 8 | 1 | 72.1 | 91.7 | 21 / 35 | 6828 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.IWillFireNoBullet v2.8 | 79 | 43% |
| jje.BagPuss 1.2 | 64 | 94% |
| myl.nano.Graviton 1.10 | 37 | 95% |
| sul.Lunar 1.1 | 27 | 85% |
| pez.mini.ChironexFleckeri 0.5 | 21 | 86% |
| fm.claire 1.7 | 7 | 86% |
| hvilela.HVilela 0.9 | 2 | 100% |
| wit.Deep7 2.0 | 2 | 50% |

Hadur died in 102 of 280 rounds, at a mean tick of 1475. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.IWillFireNoBullet v2.8 | 47 | 46% | 0 |
| jje.BagPuss 1.2 | 21 | 21% | 106 |
| myl.nano.Graviton 1.10 | 14 | 14% | 56 |
| fm.claire 1.7 | 6 | 6% | 20 |
| pez.mini.ChironexFleckeri 0.5 | 5 | 5% | 31 |
| sul.Lunar 1.1 | 4 | 4% | 41 |
| hvilela.HVilela 0.9 | 3 | 3% | 9 |
| wit.Deep7 2.0 | 1 | 1% | 8 |
| abud.ThirdRobo 1.0 | 1 | 1% | 3 |

Posture (Hadur's M records, 265 rounds): 234871 melee ticks, 101990 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 70 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 70 ticks (260 rounds over 8); rounds whose longest gap at any count was over 8: 263; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 71767 sent, 65797 reached their opponent, 11321 virtual hits (17.2% of those reached).

## Melee bench: F46

hadur117.Hadur 3.27.1rsw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 241 over 8 battles (30.1 per battle, most in one battle 39). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.9 | 90.6 | 156 / 280 | 1.85 | 19.3% | 43055 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1rsw | 1.0 | 19.3% | 156 |
| kc.mini.Mirage 0.2 | 2.4 | 16.0% | 49 |
| rsalesc.melee.Medina 0.4.5 | 2.6 | 15.2% | 67 |
| mz.MicroSheep 1.0 | 4.3 | 10.4% | 2 |
| cx.Princess 1.0 | 5.0 | 9.3% | 6 |
| sadoner.killer 0.2 | 6.0 | 9.0% | 0 |
| arthord.NanoSatanMelee Beta | 6.8 | 7.7% | 1 |
| jeremyreeder.collective.Prophet 5 | 8.4 | 5.5% | 0 |
| kurios.DOSexe .9a | 8.6 | 5.0% | 0 |
| mbro.Detektor3 0.1.1 | 10.0 | 2.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.2 | 92.7 | 22 / 35 | 5555 |
| 2 | 1 | 70.1 | 91.1 | 17 / 35 | 5390 |
| 3 | 1 | 70.8 | 93.0 | 23 / 35 | 5594 |
| 4 | 1 | 69.5 | 89.8 | 20 / 35 | 5243 |
| 5 | 1 | 69.6 | 88.9 | 18 / 35 | 5349 |
| 6 | 1 | 69.6 | 89.2 | 21 / 35 | 5301 |
| 7 | 1 | 70.6 | 92.1 | 18 / 35 | 5621 |
| 8 | 1 | 68.4 | 87.9 | 17 / 35 | 5002 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kc.mini.Mirage 0.2 | 104 | 77% |
| rsalesc.melee.Medina 0.4.5 | 79 | 61% |
| mz.MicroSheep 1.0 | 11 | 100% |
| arthord.NanoSatanMelee Beta | 9 | 89% |
| cx.Princess 1.0 | 8 | 75% |
| sadoner.killer 0.2 | 3 | 100% |

Hadur died in 125 of 280 rounds, at a mean tick of 1066. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kc.mini.Mirage 0.2 | 52 | 42% | 128 |
| rsalesc.melee.Medina 0.4.5 | 48 | 38% | 98 |
| arthord.NanoSatanMelee Beta | 8 | 6% | 14 |
| sadoner.killer 0.2 | 6 | 5% | 14 |
| cx.Princess 1.0 | 6 | 5% | 11 |
| mz.MicroSheep 1.0 | 3 | 2% | 13 |
| mbro.Detektor3 0.1.1 | 1 | 1% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 267 rounds): 195059 melee ticks, 136684 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 45 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 45 ticks (262 rounds over 8); rounds whose longest gap at any count was over 8: 263; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 55261 sent, 49086 reached their opponent, 7925 virtual hits (16.1% of those reached).

