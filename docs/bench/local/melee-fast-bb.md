# Bench suite: melee-census-317.txt

## Melee bench: F01

hadur117.Hadur 3.27.1bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 356 over 8 battles (44.5 per battle, most in one battle 60). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.9 | 91.3 | 172 / 280 | 1.78 | 20.1% | 49574 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bb | 1.0 | 20.1% | 172 |
| voidious.Diamond 1.8.28 | 2.0 | 18.0% | 93 |
| sgp.JollyNinja 3.53 | 3.1 | 11.7% | 12 |
| simonton.nano.WeekendObsession_Melee 1.0 | 3.9 | 10.8% | 2 |
| mz.MicroGodMelee 1 | 5.5 | 9.9% | 1 |
| lorneswork.Predator 1.0 | 5.6 | 9.7% | 1 |
| adt.Ar2 1.0 | 6.9 | 7.6% | 0 |
| kawigi.sbf.FloodSonnet 0.9 | 8.0 | 5.4% | 1 |
| skm.butterfly 1.0 | 9.0 | 4.1% | 0 |
| mym.EdgeStalker 1.0 | 10.0 | 2.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.9 | 93.0 | 25 / 35 | 6610 |
| 2 | 1 | 71.4 | 92.1 | 21 / 35 | 6329 |
| 3 | 1 | 69.7 | 88.6 | 19 / 35 | 5692 |
| 4 | 1 | 71.0 | 90.5 | 23 / 35 | 6089 |
| 5 | 1 | 70.9 | 93.3 | 20 / 35 | 6206 |
| 6 | 1 | 70.8 | 92.4 | 22 / 35 | 5888 |
| 7 | 1 | 70.8 | 90.2 | 21 / 35 | 6619 |
| 8 | 1 | 70.6 | 90.5 | 21 / 35 | 6141 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| voidious.Diamond 1.8.28 | 171 | 69% |
| sgp.JollyNinja 3.53 | 35 | 83% |
| mz.MicroGodMelee 1 | 7 | 100% |
| simonton.nano.WeekendObsession_Melee 1.0 | 7 | 100% |
| lorneswork.Predator 1.0 | 7 | 100% |
| adt.Ar2 1.0 | 3 | 100% |
| skm.butterfly 1.0 | 1 | 100% |

Hadur died in 112 of 280 rounds, at a mean tick of 1245. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| voidious.Diamond 1.8.28 | 66 | 59% | 188 |
| sgp.JollyNinja 3.53 | 15 | 13% | 33 |
| simonton.nano.WeekendObsession_Melee 1.0 | 9 | 8% | 15 |
| lorneswork.Predator 1.0 | 8 | 7% | 14 |
| mz.MicroGodMelee 1 | 5 | 4% | 16 |
| adt.Ar2 1.0 | 5 | 4% | 10 |
| kawigi.sbf.FloodSonnet 0.9 | 1 | 1% | 2 |
| skm.butterfly 1.0 | 1 | 1% | 2 |
2 death(s) with no robot to name.

Posture (Hadur's M records, 266 rounds): 177451 melee ticks, 335990 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 54 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 54 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 55309 sent, 48998 reached their opponent, 9500 virtual hits (19.4% of those reached).

## Melee bench: F02

hadur117.Hadur 3.27.1bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 394 over 8 battles (49.3 per battle, most in one battle 58). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.3 | 89.6 | 181 / 280 | 1.94 | 20.8% | 51271 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bb | 1.0 | 20.8% | 181 |
| pulsar.PulsarMax 0.8.9 | 2.3 | 14.0% | 44 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 2.9 | 13.1% | 26 |
| lrem.micro.SpikeSoldier 0.4 | 4.0 | 11.4% | 1 |
| com.cohesiva.robocode.ManOwaR 1.0 | 5.0 | 10.0% | 14 |
| fnc.bandit.Bandit 5.2.0 | 6.8 | 7.8% | 2 |
| Noran.BitchingElk 0.054 | 7.0 | 7.6% | 8 |
| sch.Simone 0.3d | 7.1 | 7.5% | 4 |
| stelo.PatternRobot 1.0 | 9.0 | 4.5% | 0 |
| fullsail.SweetTea 1.1 | 10.0 | 3.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.3 | 89.5 | 21 / 35 | 6355 |
| 2 | 1 | 71.7 | 91.1 | 25 / 35 | 6361 |
| 3 | 1 | 71.3 | 90.5 | 24 / 35 | 6294 |
| 4 | 1 | 70.2 | 89.2 | 20 / 35 | 5558 |
| 5 | 1 | 71.7 | 89.8 | 23 / 35 | 6789 |
| 6 | 1 | 71.5 | 90.2 | 24 / 35 | 6434 |
| 7 | 1 | 72.4 | 92.1 | 24 / 35 | 6998 |
| 8 | 1 | 70.2 | 84.4 | 20 / 35 | 6482 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| pulsar.PulsarMax 0.8.9 | 75 | 73% |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 54 | 81% |
| com.cohesiva.robocode.ManOwaR 1.0 | 26 | 85% |
| Noran.BitchingElk 0.054 | 25 | 92% |
| lrem.micro.SpikeSoldier 0.4 | 23 | 96% |
| sch.Simone 0.3d | 14 | 93% |
| stelo.PatternRobot 1.0 | 1 | 100% |
| fnc.bandit.Bandit 5.2.0 | 1 | 100% |

Hadur died in 99 of 280 rounds, at a mean tick of 885. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pulsar.PulsarMax 0.8.9 | 38 | 38% | 95 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 19 | 19% | 64 |
| com.cohesiva.robocode.ManOwaR 1.0 | 15 | 15% | 39 |
| lrem.micro.SpikeSoldier 0.4 | 11 | 11% | 26 |
| sch.Simone 0.3d | 5 | 5% | 18 |
| Noran.BitchingElk 0.054 | 4 | 4% | 26 |
| fnc.bandit.Bandit 5.2.0 | 3 | 3% | 6 |
| fullsail.SweetTea 1.1 | 2 | 2% | 3 |
| stelo.PatternRobot 1.0 | 2 | 2% | 3 |

Posture (Hadur's M records, 264 rounds): 212674 melee ticks, 63923 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 62 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 62 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 1.

Targeting waves (264 rounds): 71697 sent, 65815 reached their opponent, 11268 virtual hits (17.1% of those reached).

## Melee bench: F03

hadur117.Hadur 3.27.1bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 311 over 8 battles (38.9 per battle, most in one battle 46). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.5 | 95.9 | 252 / 280 | 1.37 | 22.9% | 63232 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bb | 1.0 | 22.9% | 252 |
| radnor.DoctorBob 1.42 | 2.4 | 13.5% | 16 |
| kawigi.nano.Lib 1.0 | 3.1 | 12.5% | 6 |
| vuen.Cake 2.51 | 3.5 | 12.2% | 4 |
| urdos.URDOS 1.3 | 5.4 | 8.4% | 1 |
| adt.Ar1 2.1 | 6.3 | 7.5% | 0 |
| oa.weak.FlyMk1 0.1 | 6.8 | 6.7% | 0 |
| ghent.ArthurPanzergon 1.0.0 | 8.3 | 6.0% | 1 |
| de.simpleworks.robocode.bots.swiBot 1.0 | 8.6 | 5.4% | 0 |
| bwbaugh.nano.Tirunculus 0.0.0a | 9.8 | 4.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.7 | 100.0 | 35 / 35 | 8196 |
| 2 | 1 | 73.4 | 96.5 | 32 / 35 | 7727 |
| 3 | 1 | 71.5 | 89.5 | 29 / 35 | 7404 |
| 4 | 1 | 73.7 | 96.2 | 32 / 35 | 7990 |
| 5 | 1 | 73.7 | 96.5 | 32 / 35 | 8094 |
| 6 | 1 | 74.1 | 98.7 | 32 / 35 | 7941 |
| 7 | 1 | 73.8 | 96.5 | 31 / 35 | 8055 |
| 8 | 1 | 73.1 | 93.0 | 29 / 35 | 7825 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| vuen.Cake 2.51 | 106 | 96% |
| radnor.DoctorBob 1.42 | 90 | 97% |
| kawigi.nano.Lib 1.0 | 51 | 100% |
| oa.weak.FlyMk1 0.1 | 6 | 100% |
| ghent.ArthurPanzergon 1.0.0 | 2 | 100% |
| adt.Ar1 2.1 | 2 | 100% |
| de.simpleworks.robocode.bots.swiBot 1.0 | 1 | 100% |

Hadur died in 28 of 280 rounds, at a mean tick of 575. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| radnor.DoctorBob 1.42 | 11 | 39% | 70 |
| vuen.Cake 2.51 | 4 | 14% | 108 |
| kawigi.nano.Lib 1.0 | 4 | 14% | 48 |
| urdos.URDOS 1.3 | 3 | 11% | 12 |
| ghent.ArthurPanzergon 1.0.0 | 3 | 11% | 6 |
| bwbaugh.nano.Tirunculus 0.0.0a | 3 | 11% | 6 |
| oa.weak.FlyMk1 0.1 | 0 | 0% | 12 |
| adt.Ar1 2.1 | 0 | 0% | 8 |
| de.simpleworks.robocode.bots.swiBot 1.0 | 0 | 0% | 6 |

Posture (Hadur's M records, 265 rounds): 156092 melee ticks, 52833 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 80 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 80 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 46806 sent, 40484 reached their opponent, 11451 virtual hits (28.3% of those reached).

## Melee bench: F04

hadur117.Hadur 3.27.1bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 279 over 8 battles (34.9 per battle, most in one battle 45). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.1 | 89.6 | 102 / 280 | 1.94 | 19.9% | 55601 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.1 | 21.3% | 170 |
| hadur117.Hadur 3.27.1bb | 1.9 | 19.9% | 102 |
| apc.LeeroyJenkins2 1.0 | 3.0 | 12.6% | 4 |
| TNT.TNT 0.99.1 | 4.1 | 10.8% | 4 |
| josago.Jorgito 0.16 | 5.0 | 9.0% | 1 |
| css.Delitioner 0.11 | 6.0 | 7.5% | 0 |
| tj.zombie1n 1.0.1 | 7.1 | 6.3% | 0 |
| rampancy.Durandal 2.1d | 7.8 | 5.6% | 0 |
| spin.Bugstard 0.012b | 9.1 | 3.8% | 0 |
| sp.Nanos.Ember 1.1 | 9.9 | 3.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 69.9 | 87.3 | 12 / 35 | 6510 |
| 2 | 2 | 71.8 | 91.1 | 12 / 35 | 7198 |
| 3 | 2 | 72.0 | 89.8 | 16 / 35 | 7396 |
| 4 | 2 | 71.7 | 91.4 | 14 / 35 | 6767 |
| 5 | 2 | 71.2 | 91.1 | 13 / 35 | 6783 |
| 6 | 1 | 72.3 | 92.1 | 15 / 35 | 7533 |
| 7 | 2 | 70.4 | 88.6 | 11 / 35 | 6624 |
| 8 | 2 | 69.9 | 85.1 | 9 / 35 | 6790 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 193 | 35% |
| apc.LeeroyJenkins2 1.0 | 18 | 89% |
| TNT.TNT 0.99.1 | 15 | 80% |
| css.Delitioner 0.11 | 3 | 100% |
| spin.Bugstard 0.012b | 1 | 100% |
| tj.zombie1n 1.0.1 | 1 | 100% |
| josago.Jorgito 0.16 | 1 | 100% |

Hadur died in 179 of 280 rounds, at a mean tick of 2475. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 139 | 78% | 211 |
| apc.LeeroyJenkins2 1.0 | 22 | 12% | 35 |
| TNT.TNT 0.99.1 | 9 | 5% | 21 |
| josago.Jorgito 0.16 | 3 | 2% | 5 |
| css.Delitioner 0.11 | 2 | 1% | 5 |
| rampancy.Durandal 2.1d | 2 | 1% | 2 |
| tj.zombie1n 1.0.1 | 1 | 1% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 265 rounds): 238673 melee ticks, 428110 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 71 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 71 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 70993 sent, 64906 reached their opponent, 9898 virtual hits (15.2% of those reached).

## Melee bench: F05

hadur117.Hadur 3.27.1bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 253 over 8 battles (31.6 per battle, most in one battle 37). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.5 | 82.9 | 84 / 280 | 2.54 | 17.4% | 40919 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bb | 1.5 | 17.4% | 84 |
| cb.fire.Firestarter 2.0f | 1.8 | 17.6% | 117 |
| justin.DemonicRage 3.4 | 2.8 | 16.3% | 61 |
| wompi.Numbat 2.1 | 4.0 | 12.3% | 13 |
| ms.Ares 0.19 | 5.4 | 9.0% | 2 |
| axeBots.HataMoto 3.09 | 5.6 | 8.7% | 4 |
| supersample.SuperBoxBot 1.0 | 7.1 | 5.6% | 0 |
| davidalves.net.DuelistMicroMelee 1.4 | 8.3 | 4.8% | 0 |
| GarmBox.Oranges 1.0 | 9.0 | 4.5% | 0 |
| Queens_teamrobot.UltraRazor 1.0 | 9.6 | 3.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 68.8 | 86.0 | 13 / 35 | 5175 |
| 2 | 2 | 67.1 | 82.2 | 9 / 35 | 5162 |
| 3 | 1 | 67.3 | 82.5 | 10 / 35 | 5100 |
| 4 | 2 | 65.8 | 78.7 | 6 / 35 | 4765 |
| 5 | 2 | 66.0 | 78.7 | 8 / 35 | 4917 |
| 6 | 1 | 68.1 | 84.4 | 14 / 35 | 4991 |
| 7 | 1 | 68.5 | 86.3 | 11 / 35 | 5478 |
| 8 | 1 | 68.3 | 84.4 | 13 / 35 | 5331 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| cb.fire.Firestarter 2.0f | 72 | 38% |
| justin.DemonicRage 3.4 | 57 | 60% |
| wompi.Numbat 2.1 | 20 | 80% |
| axeBots.HataMoto 3.09 | 6 | 83% |
| ms.Ares 0.19 | 3 | 67% |

Hadur died in 196 of 280 rounds, at a mean tick of 1139. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| cb.fire.Firestarter 2.0f | 82 | 42% | 110 |
| justin.DemonicRage 3.4 | 61 | 31% | 95 |
| wompi.Numbat 2.1 | 29 | 15% | 41 |
| axeBots.HataMoto 3.09 | 11 | 6% | 17 |
| ms.Ares 0.19 | 10 | 5% | 13 |
| davidalves.net.DuelistMicroMelee 1.4 | 2 | 1% | 3 |
| supersample.SuperBoxBot 1.0 | 1 | 1% | 1 |

Posture (Hadur's M records, 268 rounds): 203631 melee ticks, 137154 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 49 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (268 rounds): longest scan gap while four or more were alive 49 ticks (268 rounds over 8); rounds whose longest gap at any count was over 8: 268; robots dropped as dead without a death event: 0.

Targeting waves (268 rounds): 59711 sent, 53152 reached their opponent, 8633 virtual hits (16.2% of those reached).

## Melee bench: F06

hadur117.Hadur 3.27.1bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 324 over 8 battles (40.5 per battle, most in one battle 47). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.1 | 94.6 | 227 / 280 | 1.49 | 22.2% | 53901 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bb | 1.0 | 22.2% | 227 |
| jekl.StoneGhost 0.7 | 2.5 | 14.3% | 19 |
| origin.SleepSiphon 1.7b | 2.5 | 13.7% | 24 |
| pe.minimelee.SandboxMiniMelee 1.1 | 4.4 | 10.9% | 4 |
| mld.Wisdom 1.0 | 4.6 | 10.0% | 2 |
| gg.Wolverine 2.0 | 6.0 | 8.5% | 1 |
| ers.nano.hawk.HawkLA 3.0m | 7.0 | 7.0% | 3 |
| spinnercat.Omen 1.0 | 8.5 | 5.4% | 0 |
| DBall.NUKE 0.1 | 8.5 | 5.7% | 0 |
| sample.Fire 1.0 | 10.0 | 2.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.8 | 91.1 | 26 / 35 | 6273 |
| 2 | 1 | 74.0 | 95.6 | 30 / 35 | 7207 |
| 3 | 1 | 73.7 | 96.5 | 30 / 35 | 6604 |
| 4 | 1 | 73.0 | 94.3 | 30 / 35 | 6795 |
| 5 | 1 | 73.1 | 94.3 | 28 / 35 | 6667 |
| 6 | 1 | 73.1 | 94.9 | 26 / 35 | 6880 |
| 7 | 1 | 72.9 | 94.0 | 27 / 35 | 6790 |
| 8 | 1 | 73.3 | 96.2 | 30 / 35 | 6685 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| jekl.StoneGhost 0.7 | 92 | 92% |
| origin.SleepSiphon 1.7b | 90 | 97% |
| pe.minimelee.SandboxMiniMelee 1.1 | 21 | 100% |
| ers.nano.hawk.HawkLA 3.0m | 17 | 94% |
| mld.Wisdom 1.0 | 10 | 100% |
| gg.Wolverine 2.0 | 8 | 100% |

Hadur died in 53 of 280 rounds, at a mean tick of 848. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| jekl.StoneGhost 0.7 | 21 | 40% | 92 |
| origin.SleepSiphon 1.7b | 20 | 38% | 107 |
| pe.minimelee.SandboxMiniMelee 1.1 | 4 | 8% | 25 |
| mld.Wisdom 1.0 | 3 | 6% | 25 |
| spinnercat.Omen 1.0 | 3 | 6% | 4 |
| ers.nano.hawk.HawkLA 3.0m | 2 | 4% | 15 |
| gg.Wolverine 2.0 | 0 | 0% | 10 |
| DBall.NUKE 0.1 | 0 | 0% | 2 |

Posture (Hadur's M records, 264 rounds): 189522 melee ticks, 69065 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 71 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 71 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 55879 sent, 49738 reached their opponent, 11098 virtual hits (22.3% of those reached).

## Melee bench: F07

hadur117.Hadur 3.27.1bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 225 over 8 battles (28.1 per battle, most in one battle 34). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.5 | 95.8 | 213 / 280 | 1.38 | 22.8% | 62071 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bb | 1.0 | 22.8% | 213 |
| rsalesc.melee.Monk 0.3.6c | 2.4 | 15.9% | 29 |
| rtk.Tachikoma 1.0 | 2.6 | 15.5% | 21 |
| oog.melee.CapuletDroid 1.1 | 4.3 | 11.3% | 4 |
| franzor.Lizt 1.3.1 | 4.8 | 10.5% | 13 |
| exauge.GateKeeper 1.1.121g | 6.4 | 7.9% | 0 |
| lrem.micro.MoggFanatic 0.2 | 6.6 | 7.5% | 0 |
| skm.PateranBotlock2 1.0 | 8.0 | 4.3% | 0 |
| sample.Target 1.0 | 9.1 | 2.3% | 0 |
| drd.Dreadknoght 0.9 | 9.9 | 1.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.5 | 95.2 | 26 / 35 | 7663 |
| 2 | 1 | 74.5 | 95.9 | 28 / 35 | 7710 |
| 3 | 1 | 74.4 | 97.5 | 27 / 35 | 7448 |
| 4 | 1 | 74.7 | 95.6 | 28 / 35 | 7882 |
| 5 | 1 | 74.7 | 95.9 | 27 / 35 | 7986 |
| 6 | 1 | 74.5 | 95.6 | 26 / 35 | 7796 |
| 7 | 1 | 74.6 | 95.6 | 27 / 35 | 7592 |
| 8 | 1 | 74.2 | 94.9 | 24 / 35 | 7994 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rtk.Tachikoma 1.0 | 121 | 88% |
| rsalesc.melee.Monk 0.3.6c | 67 | 72% |
| franzor.Lizt 1.3.1 | 34 | 76% |
| oog.melee.CapuletDroid 1.1 | 30 | 90% |
| exauge.GateKeeper 1.1.121g | 4 | 100% |
| lrem.micro.MoggFanatic 0.2 | 1 | 100% |

Hadur died in 68 of 280 rounds, at a mean tick of 1519. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rtk.Tachikoma 1.0 | 27 | 40% | 132 |
| rsalesc.melee.Monk 0.3.6c | 25 | 37% | 91 |
| franzor.Lizt 1.3.1 | 9 | 13% | 5 |
| oog.melee.CapuletDroid 1.1 | 7 | 10% | 43 |
| exauge.GateKeeper 1.1.121g | 0 | 0% | 4 |
| lrem.micro.MoggFanatic 0.2 | 0 | 0% | 2 |
| skm.PateranBotlock2 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 264 rounds): 235046 melee ticks, 165779 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 32 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 32 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 67119 sent, 61056 reached their opponent, 12188 virtual hits (20.0% of those reached).

## Melee bench: F08

hadur117.Hadur 3.27.1bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 519 over 8 battles (64.9 per battle, most in one battle 81). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.3 | 94.2 | 226 / 280 | 1.52 | 21.9% | 51320 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bb | 1.0 | 21.9% | 226 |
| tm.Yuugao 1.0 | 2.3 | 12.8% | 25 |
| shrub.Vapour v159 | 2.9 | 12.4% | 14 |
| Krabb.sliNk.Garm 0.9u | 3.9 | 10.8% | 8 |
| com.spp.robocode.MostlyHarmless 010 | 5.8 | 8.9% | 4 |
| jwst.DAD.DarkAndDarker 1.1 | 6.0 | 8.5% | 2 |
| m3thos.Eva00 1.1 | 6.4 | 8.2% | 1 |
| qualidafial.MajorDick 1.0.1 | 7.9 | 7.0% | 0 |
| zyx.nano.BacillusComma 1.0 | 9.3 | 4.9% | 0 |
| SHAM.WOW 1.4 | 9.8 | 4.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.0 | 93.3 | 27 / 35 | 6446 |
| 2 | 1 | 72.4 | 93.3 | 29 / 35 | 6513 |
| 3 | 1 | 72.1 | 94.3 | 29 / 35 | 6181 |
| 4 | 1 | 72.5 | 94.3 | 29 / 35 | 6201 |
| 5 | 1 | 71.6 | 92.4 | 26 / 35 | 6313 |
| 6 | 1 | 71.3 | 92.7 | 26 / 35 | 5972 |
| 7 | 1 | 73.2 | 96.8 | 30 / 35 | 7022 |
| 8 | 1 | 73.2 | 96.5 | 30 / 35 | 6672 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| tm.Yuugao 1.0 | 73 | 86% |
| shrub.Vapour v159 | 57 | 91% |
| Krabb.sliNk.Garm 0.9u | 50 | 92% |
| com.spp.robocode.MostlyHarmless 010 | 30 | 93% |
| jwst.DAD.DarkAndDarker 1.1 | 21 | 100% |
| m3thos.Eva00 1.1 | 10 | 100% |
| qualidafial.MajorDick 1.0.1 | 5 | 100% |
| SHAM.WOW 1.4 | 1 | 100% |

Hadur died in 54 of 280 rounds, at a mean tick of 811. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| tm.Yuugao 1.0 | 17 | 31% | 90 |
| Krabb.sliNk.Garm 0.9u | 11 | 20% | 49 |
| shrub.Vapour v159 | 10 | 19% | 63 |
| com.spp.robocode.MostlyHarmless 010 | 9 | 17% | 38 |
| m3thos.Eva00 1.1 | 4 | 7% | 12 |
| jwst.DAD.DarkAndDarker 1.1 | 2 | 4% | 23 |
| zyx.nano.BacillusComma 1.0 | 1 | 2% | 1 |
| SHAM.WOW 1.4 | 0 | 0% | 2 |
| qualidafial.MajorDick 1.0.1 | 0 | 0% | 2 |

Posture (Hadur's M records, 266 rounds): 186218 melee ticks, 63674 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 73 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 73 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 1.

Targeting waves (266 rounds): 58986 sent, 52742 reached their opponent, 10586 virtual hits (20.1% of those reached).

## Melee bench: F09

hadur117.Hadur 3.27.1bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 346 over 8 battles (43.3 per battle, most in one battle 51). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.7 | 82.5 | 129 / 280 | 2.57 | 18.0% | 39179 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bb | 1.3 | 18.0% | 129 |
| positive.Portia 1.26e | 1.8 | 16.4% | 92 |
| kc.micro.Figment 1.0 | 3.0 | 14.2% | 35 |
| yagami.Tidus 0.11 | 4.4 | 10.5% | 1 |
| pedersen.Grishnakh 1.0 | 4.9 | 9.9% | 16 |
| mc2.enemy.Original 0.9 | 5.8 | 9.1% | 7 |
| dft.Calliope 5.6 | 7.1 | 7.2% | 0 |
| step.nanoPri 1.0 | 7.9 | 6.0% | 0 |
| robar.nano.Assertive_Melee 0.2 | 9.4 | 4.4% | 0 |
| rdm.Dueler 0.4x | 9.6 | 4.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.3 | 86.3 | 19 / 35 | 5044 |
| 2 | 1 | 69.8 | 87.3 | 20 / 35 | 5451 |
| 3 | 1 | 65.8 | 78.1 | 12 / 35 | 4589 |
| 4 | 2 | 67.3 | 82.2 | 15 / 35 | 4605 |
| 5 | 2 | 66.8 | 80.0 | 14 / 35 | 4827 |
| 6 | 1 | 68.3 | 83.5 | 20 / 35 | 5007 |
| 7 | 1 | 66.7 | 80.0 | 13 / 35 | 4766 |
| 8 | 1 | 67.8 | 82.9 | 16 / 35 | 4890 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| positive.Portia 1.26e | 85 | 65% |
| kc.micro.Figment 1.0 | 57 | 77% |
| pedersen.Grishnakh 1.0 | 13 | 62% |
| yagami.Tidus 0.11 | 10 | 100% |
| mc2.enemy.Original 0.9 | 10 | 80% |
| dft.Calliope 5.6 | 4 | 100% |

Hadur died in 151 of 280 rounds, at a mean tick of 814. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| positive.Portia 1.26e | 51 | 34% | 108 |
| kc.micro.Figment 1.0 | 33 | 22% | 71 |
| mc2.enemy.Original 0.9 | 20 | 13% | 32 |
| yagami.Tidus 0.11 | 20 | 13% | 29 |
| pedersen.Grishnakh 1.0 | 14 | 9% | 20 |
| dft.Calliope 5.6 | 5 | 3% | 11 |
| robar.nano.Assertive_Melee 0.2 | 3 | 2% | 4 |
| step.nanoPri 1.0 | 3 | 2% | 3 |
| rdm.Dueler 0.4x | 2 | 1% | 2 |

Posture (Hadur's M records, 265 rounds): 189205 melee ticks, 68056 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 45 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 45 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 59454 sent, 53655 reached their opponent, 8290 virtual hits (15.5% of those reached).

## Melee bench: F10

hadur117.Hadur 3.27.1bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 419 over 8 battles (52.4 per battle, most in one battle 71). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.2 | 97.8 | 248 / 280 | 1.20 | 22.4% | 54854 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bb | 1.0 | 22.4% | 248 |
| DTF.Kludgy 1.2b | 2.1 | 14.5% | 21 |
| ne.Chimera 1.2 | 3.1 | 12.6% | 3 |
| ejb.Polaris 1.0.1 | 3.9 | 11.7% | 7 |
| vStar.RAFzilla 2.15 | 5.4 | 9.5% | 1 |
| tvv.micro.Antares 1.1.1 | 5.5 | 9.8% | 0 |
| kurios.DOSexe .9b | 7.6 | 5.3% | 0 |
| sam.Samspin 1.0 | 7.8 | 5.3% | 0 |
| Grystrion.RandomTrackerNOREV 1.0 | 8.9 | 4.9% | 0 |
| donjezza.Muncho 1.0 | 9.8 | 4.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.6 | 95.6 | 28 / 35 | 6709 |
| 2 | 1 | 73.2 | 97.8 | 31 / 35 | 6955 |
| 3 | 1 | 73.8 | 98.7 | 33 / 35 | 7129 |
| 4 | 1 | 73.3 | 98.7 | 31 / 35 | 6736 |
| 5 | 1 | 73.3 | 97.5 | 30 / 35 | 6910 |
| 6 | 1 | 73.9 | 99.4 | 33 / 35 | 7171 |
| 7 | 1 | 72.9 | 97.8 | 31 / 35 | 6526 |
| 8 | 1 | 72.7 | 96.8 | 31 / 35 | 6718 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| DTF.Kludgy 1.2b | 110 | 87% |
| ejb.Polaris 1.0.1 | 53 | 94% |
| ne.Chimera 1.2 | 50 | 98% |
| vStar.RAFzilla 2.15 | 25 | 96% |
| tvv.micro.Antares 1.1.1 | 17 | 100% |
| kurios.DOSexe .9b | 7 | 100% |
| sam.Samspin 1.0 | 3 | 100% |
| Grystrion.RandomTrackerNOREV 1.0 | 1 | 100% |
| donjezza.Muncho 1.0 | 1 | 100% |

Hadur died in 33 of 280 rounds, at a mean tick of 983. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| DTF.Kludgy 1.2b | 21 | 64% | 109 |
| ejb.Polaris 1.0.1 | 6 | 18% | 59 |
| ne.Chimera 1.2 | 4 | 12% | 52 |
| vStar.RAFzilla 2.15 | 1 | 3% | 30 |
| Grystrion.RandomTrackerNOREV 1.0 | 1 | 3% | 1 |
| tvv.micro.Antares 1.1.1 | 0 | 0% | 12 |
| kurios.DOSexe .9b | 0 | 0% | 10 |
| donjezza.Muncho 1.0 | 0 | 0% | 3 |
| sam.Samspin 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 265 rounds): 180056 melee ticks, 75654 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 64 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 64 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 56704 sent, 50595 reached their opponent, 9610 virtual hits (19.0% of those reached).

## Melee bench: F11

hadur117.Hadur 3.27.1bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 405 over 8 battles (50.6 per battle, most in one battle 64). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.5 | 87.4 | 150 / 280 | 2.14 | 18.8% | 40060 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bb | 1.0 | 18.8% | 150 |
| rz.Aleph 0.34 | 2.0 | 15.5% | 63 |
| cx.mini.Nimrod 0.55 | 3.0 | 12.8% | 27 |
| djc.DynaBot 0.1.1 | 4.3 | 10.6% | 11 |
| rdt199.Warlord 0.73 | 5.3 | 8.9% | 10 |
| br2.MobyDickBot 1.6 | 5.8 | 9.0% | 11 |
| KiraNL.Chupacabra 0.4 | 7.1 | 7.4% | 2 |
| uji.YellohFellah 1.0 | 7.6 | 7.2% | 6 |
| jeremyreeder.Vincent 2011.12.09 | 9.0 | 5.3% | 0 |
| stelo.MirrorNano 1.3 | 10.0 | 4.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.6 | 89.8 | 22 / 35 | 5198 |
| 2 | 1 | 68.5 | 88.3 | 17 / 35 | 4968 |
| 3 | 1 | 70.0 | 90.8 | 21 / 35 | 5423 |
| 4 | 1 | 67.2 | 83.2 | 19 / 35 | 4665 |
| 5 | 1 | 68.0 | 87.0 | 15 / 35 | 4821 |
| 6 | 1 | 68.8 | 88.6 | 20 / 35 | 4966 |
| 7 | 1 | 67.2 | 82.5 | 18 / 35 | 4943 |
| 8 | 1 | 68.8 | 88.9 | 18 / 35 | 5076 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rz.Aleph 0.34 | 90 | 70% |
| cx.mini.Nimrod 0.55 | 37 | 78% |
| br2.MobyDickBot 1.6 | 22 | 73% |
| djc.DynaBot 0.1.1 | 22 | 86% |
| rdt199.Warlord 0.73 | 19 | 79% |
| uji.YellohFellah 1.0 | 8 | 75% |
| KiraNL.Chupacabra 0.4 | 2 | 100% |

Hadur died in 130 of 280 rounds, at a mean tick of 871. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rz.Aleph 0.34 | 48 | 37% | 116 |
| cx.mini.Nimrod 0.55 | 28 | 22% | 53 |
| rdt199.Warlord 0.73 | 17 | 13% | 38 |
| djc.DynaBot 0.1.1 | 15 | 12% | 27 |
| uji.YellohFellah 1.0 | 8 | 6% | 15 |
| br2.MobyDickBot 1.6 | 7 | 5% | 19 |
| jeremyreeder.Vincent 2011.12.09 | 3 | 2% | 1 |
| KiraNL.Chupacabra 0.4 | 2 | 2% | 7 |
| stelo.MirrorNano 1.3 | 2 | 2% | 4 |

Posture (Hadur's M records, 266 rounds): 205984 melee ticks, 59640 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 35 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 35 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 63317 sent, 57132 reached their opponent, 8230 virtual hits (14.4% of those reached).

## Melee bench: F12

hadur117.Hadur 3.27.1bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 325 over 8 battles (40.6 per battle, most in one battle 49). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.4 | 88.7 | 184 / 280 | 2.02 | 19.5% | 39407 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bb | 1.0 | 19.5% | 184 |
| bts.wiki.RipCurl 0.9b | 2.5 | 13.4% | 25 |
| nat.PallasHawk 1.0 | 2.9 | 12.8% | 36 |
| darkcanuck.Leon 1.01 | 3.8 | 11.8% | 22 |
| brainfade.melee.Genghis 0.36 | 5.0 | 10.2% | 6 |
| jrm.Test0 1.0 | 6.1 | 8.5% | 3 |
| cs.sheldor.Talon 1.1 | 7.4 | 7.2% | 2 |
| jp.Perpy 16.0 | 8.4 | 6.0% | 0 |
| jaybot.bots.Oddball 4.0 | 9.0 | 5.5% | 3 |
| stuff.Vlad 0.1 | 9.0 | 5.2% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 67.4 | 83.2 | 17 / 35 | 4893 |
| 2 | 1 | 69.3 | 87.3 | 23 / 35 | 4942 |
| 3 | 1 | 70.5 | 91.7 | 23 / 35 | 5172 |
| 4 | 1 | 68.5 | 87.0 | 23 / 35 | 4628 |
| 5 | 1 | 69.7 | 90.8 | 24 / 35 | 4823 |
| 6 | 1 | 70.0 | 90.5 | 25 / 35 | 4865 |
| 7 | 1 | 69.6 | 89.2 | 25 / 35 | 4818 |
| 8 | 1 | 70.1 | 89.5 | 24 / 35 | 5266 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| bts.wiki.RipCurl 0.9b | 77 | 94% |
| nat.PallasHawk 1.0 | 60 | 77% |
| darkcanuck.Leon 1.01 | 43 | 86% |
| brainfade.melee.Genghis 0.36 | 14 | 93% |
| jrm.Test0 1.0 | 8 | 100% |
| cs.sheldor.Talon 1.1 | 5 | 80% |
| jaybot.bots.Oddball 4.0 | 2 | 100% |
| stuff.Vlad 0.1 | 1 | 100% |
| jp.Perpy 16.0 | 1 | 100% |

Hadur died in 96 of 280 rounds, at a mean tick of 667. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| nat.PallasHawk 1.0 | 27 | 28% | 84 |
| bts.wiki.RipCurl 0.9b | 17 | 18% | 66 |
| darkcanuck.Leon 1.01 | 16 | 17% | 61 |
| brainfade.melee.Genghis 0.36 | 14 | 15% | 27 |
| jrm.Test0 1.0 | 9 | 9% | 15 |
| cs.sheldor.Talon 1.1 | 6 | 6% | 14 |
| jaybot.bots.Oddball 4.0 | 3 | 3% | 5 |
| jp.Perpy 16.0 | 3 | 3% | 5 |
| stuff.Vlad 0.1 | 1 | 1% | 2 |

Posture (Hadur's M records, 265 rounds): 169865 melee ticks, 41641 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 36 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 36 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 55342 sent, 49254 reached their opponent, 8941 virtual hits (18.2% of those reached).

## Melee bench: F13

hadur117.Hadur 3.27.1bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 290 over 8 battles (36.3 per battle, most in one battle 53). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.4 | 83.8 | 126 / 280 | 2.45 | 17.4% | 39426 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bb | 1.3 | 17.4% | 126 |
| mn.Combat 3.25.0 | 2.1 | 15.9% | 88 |
| ags.Glacier 0.2.11 | 2.6 | 15.8% | 35 |
| shinh.Entangled 0.3 | 4.5 | 11.7% | 18 |
| gh.micro.Gruweltje 0.7 | 4.5 | 11.8% | 10 |
| apc.Colossus2 0.17 | 6.1 | 7.8% | 1 |
| stelo.Wang 1.0 | 6.9 | 6.9% | 2 |
| ayk.WallHugger 1.0 | 8.4 | 4.9% | 0 |
| maribo.FollowFire 1 | 8.6 | 4.7% | 0 |
| sample.Tracker 1.0 | 10.0 | 3.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.4 | 86.7 | 16 / 35 | 5115 |
| 2 | 1 | 67.2 | 83.2 | 14 / 35 | 4916 |
| 3 | 1 | 67.4 | 84.1 | 14 / 35 | 4882 |
| 4 | 2 | 66.7 | 80.6 | 15 / 35 | 4762 |
| 5 | 2 | 67.1 | 82.9 | 16 / 35 | 4782 |
| 6 | 1 | 66.0 | 80.0 | 13 / 35 | 4854 |
| 7 | 1 | 70.2 | 90.8 | 25 / 35 | 5404 |
| 8 | 1 | 66.5 | 82.5 | 13 / 35 | 4711 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| ags.Glacier 0.2.11 | 66 | 76% |
| mn.Combat 3.25.0 | 65 | 75% |
| shinh.Entangled 0.3 | 24 | 75% |
| gh.micro.Gruweltje 0.7 | 10 | 50% |
| stelo.Wang 1.0 | 2 | 100% |
| apc.Colossus2 0.17 | 2 | 100% |

Hadur died in 154 of 280 rounds, at a mean tick of 804. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| ags.Glacier 0.2.11 | 49 | 32% | 100 |
| mn.Combat 3.25.0 | 47 | 31% | 96 |
| gh.micro.Gruweltje 0.7 | 23 | 15% | 29 |
| shinh.Entangled 0.3 | 22 | 14% | 36 |
| stelo.Wang 1.0 | 7 | 5% | 10 |
| apc.Colossus2 0.17 | 4 | 3% | 7 |
| maribo.FollowFire 1 | 2 | 1% | 2 |

Posture (Hadur's M records, 265 rounds): 187583 melee ticks, 76519 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 712 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 214 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 1.

Targeting waves (265 rounds): 53263 sent, 46669 reached their opponent, 7431 virtual hits (15.9% of those reached).

## Melee bench: F14

hadur117.Hadur 3.27.1bb against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 264 over 8 battles (33.0 per battle, most in one battle 38). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.7 | 98.0 | 261 / 280 | 1.16 | 25.8% | 59142 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bb | 1.0 | 25.8% | 261 |
| simonton.micro.Sprout 1.1.3 | 2.0 | 16.8% | 15 |
| sanyi.mikrobi.Roberto 1.0 | 3.6 | 10.9% | 2 |
| Lo_Ian.Gandalf_V4 4.0 | 4.0 | 10.5% | 2 |
| co.edu.usb.rc.LidisTron 1.0 | 5.3 | 10.0% | 0 |
| dmh.robocode.robot.RedDwarf 0.4 | 5.5 | 9.3% | 0 |
| sheldor.micro.PointInLineRRAL 1.0 | 6.6 | 8.6% | 0 |
| pa.Improved 1.0 | 8.0 | 6.8% | 0 |
| sample.TrackFire 1.0 | 9.0 | 1.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 75.4 | 98.6 | 32 / 35 | 7895 |
| 2 | 1 | 74.2 | 95.7 | 31 / 35 | 7203 |
| 3 | 1 | 74.8 | 99.6 | 34 / 35 | 7303 |
| 4 | 1 | 74.5 | 98.9 | 34 / 35 | 7194 |
| 5 | 1 | 74.4 | 96.4 | 32 / 35 | 7331 |
| 6 | 1 | 74.3 | 97.5 | 32 / 35 | 7321 |
| 7 | 1 | 74.7 | 97.9 | 32 / 35 | 7610 |
| 8 | 1 | 74.8 | 99.6 | 34 / 35 | 7285 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| simonton.micro.Sprout 1.1.3 | 182 | 96% |
| sanyi.mikrobi.Roberto 1.0 | 40 | 98% |
| sheldor.micro.PointInLineRRAL 1.0 | 16 | 100% |
| pa.Improved 1.0 | 12 | 100% |
| co.edu.usb.rc.LidisTron 1.0 | 12 | 100% |
| dmh.robocode.robot.RedDwarf 0.4 | 5 | 100% |
| Lo_Ian.Gandalf_V4 4.0 | 4 | 75% |

Hadur died in 19 of 280 rounds, at a mean tick of 718. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| simonton.micro.Sprout 1.1.3 | 14 | 74% | 156 |
| sanyi.mikrobi.Roberto 1.0 | 2 | 11% | 56 |
| sheldor.micro.PointInLineRRAL 1.0 | 1 | 5% | 22 |
| co.edu.usb.rc.LidisTron 1.0 | 1 | 5% | 14 |
| Lo_Ian.Gandalf_V4 4.0 | 1 | 5% | 10 |
| pa.Improved 1.0 | 0 | 0% | 8 |
| dmh.robocode.robot.RedDwarf 0.4 | 0 | 0% | 6 |
| sample.TrackFire 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 264 rounds): 155834 melee ticks, 63706 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 55 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 55 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 45276 sent, 39875 reached their opponent, 10749 virtual hits (27.0% of those reached).

## Melee bench: F15

hadur117.Hadur 3.27.1bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 456 over 8 battles (57.0 per battle, most in one battle 73). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.7 | 91.1 | 199 / 280 | 1.80 | 21.2% | 51951 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bb | 1.0 | 21.2% | 199 |
| kawigi.micro.Shiz 1.1 | 2.1 | 14.0% | 23 |
| mld.DustBunny 3.8 | 3.1 | 12.6% | 6 |
| emp.Yngwie 1.11 | 3.9 | 12.0% | 31 |
| cb.nano.Insomnia 1.0 | 5.1 | 9.7% | 2 |
| kawigi.robot.Girl 1.2 | 6.0 | 8.7% | 16 |
| lambdaxy.TBot 0.1 | 7.5 | 6.2% | 0 |
| Grystrion.TrackerWO 1.0 | 7.5 | 6.4% | 0 |
| divineomega.TrialBot 0.003 | 9.0 | 4.8% | 3 |
| com.cgarias.rc.AdvancedTrackerII 1.0 | 9.8 | 4.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.7 | 92.1 | 26 / 35 | 6260 |
| 2 | 1 | 72.3 | 92.7 | 28 / 35 | 6432 |
| 3 | 1 | 71.8 | 91.1 | 24 / 35 | 6410 |
| 4 | 1 | 72.5 | 92.4 | 25 / 35 | 6812 |
| 5 | 1 | 72.4 | 93.3 | 26 / 35 | 6755 |
| 6 | 1 | 71.7 | 91.1 | 25 / 35 | 6703 |
| 7 | 1 | 71.6 | 88.9 | 25 / 35 | 6691 |
| 8 | 1 | 69.8 | 87.3 | 20 / 35 | 5888 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| emp.Yngwie 1.11 | 80 | 81% |
| mld.DustBunny 3.8 | 62 | 98% |
| kawigi.micro.Shiz 1.1 | 44 | 91% |
| kawigi.robot.Girl 1.2 | 20 | 75% |
| divineomega.TrialBot 0.003 | 9 | 89% |
| cb.nano.Insomnia 1.0 | 8 | 88% |
| Grystrion.TrackerWO 1.0 | 2 | 100% |
| lambdaxy.TBot 0.1 | 1 | 100% |

Hadur died in 81 of 280 rounds, at a mean tick of 895. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| emp.Yngwie 1.11 | 28 | 35% | 105 |
| mld.DustBunny 3.8 | 13 | 16% | 58 |
| kawigi.micro.Shiz 1.1 | 13 | 16% | 55 |
| cb.nano.Insomnia 1.0 | 10 | 12% | 14 |
| kawigi.robot.Girl 1.2 | 9 | 11% | 15 |
| divineomega.TrialBot 0.003 | 4 | 5% | 21 |
| Grystrion.TrackerWO 1.0 | 3 | 4% | 9 |
| lambdaxy.TBot 0.1 | 1 | 1% | 3 |

Posture (Hadur's M records, 264 rounds): 205915 melee ticks, 61163 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 49 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 49 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 64841 sent, 58663 reached their opponent, 10551 virtual hits (18.0% of those reached).

## Melee bench: F16

hadur117.Hadur 3.27.1bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 343 over 8 battles (42.9 per battle, most in one battle 53). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.9 | 92.9 | 215 / 280 | 1.64 | 22.1% | 56312 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bb | 1.0 | 22.1% | 215 |
| gh.Griezel 0.5.2 | 2.0 | 15.2% | 32 |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 3.0 | 13.6% | 2 |
| techdude.forest.FlamingForest 1.1 | 4.4 | 10.2% | 20 |
| bvh.fnr.Fenrir 0.36l | 4.9 | 9.8% | 3 |
| tvv.nano.Polaris 1.2 | 6.0 | 8.4% | 3 |
| stelo.IntrinsicVolatility 1.4 | 6.8 | 7.4% | 4 |
| asd.Cthulhu 1.3 | 8.6 | 4.8% | 0 |
| repositorio.NanoStep 1.0 | 9.0 | 4.4% | 0 |
| divineomega.DivineBot 1.9.4.5 | 9.4 | 4.1% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.6 | 92.7 | 26 / 35 | 6827 |
| 2 | 1 | 72.9 | 91.4 | 27 / 35 | 7087 |
| 3 | 1 | 74.2 | 95.9 | 28 / 35 | 7641 |
| 4 | 1 | 73.1 | 94.3 | 29 / 35 | 7028 |
| 5 | 1 | 73.8 | 95.6 | 27 / 35 | 7237 |
| 6 | 1 | 70.8 | 87.9 | 24 / 35 | 6240 |
| 7 | 1 | 72.4 | 90.8 | 26 / 35 | 7088 |
| 8 | 1 | 73.6 | 94.9 | 28 / 35 | 7164 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| gh.Griezel 0.5.2 | 109 | 90% |
| techdude.forest.FlamingForest 1.1 | 56 | 91% |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 37 | 97% |
| bvh.fnr.Fenrir 0.36l | 18 | 94% |
| stelo.IntrinsicVolatility 1.4 | 9 | 89% |
| tvv.nano.Polaris 1.2 | 3 | 67% |
| divineomega.DivineBot 1.9.4.5 | 3 | 100% |

Hadur died in 65 of 280 rounds, at a mean tick of 961. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| gh.Griezel 0.5.2 | 21 | 32% | 124 |
| bvh.fnr.Fenrir 0.36l | 13 | 20% | 29 |
| techdude.forest.FlamingForest 1.1 | 10 | 15% | 54 |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 10 | 15% | 44 |
| stelo.IntrinsicVolatility 1.4 | 6 | 9% | 12 |
| divineomega.DivineBot 1.9.4.5 | 2 | 3% | 11 |
| tvv.nano.Polaris 1.2 | 2 | 3% | 4 |
| asd.Cthulhu 1.3 | 1 | 2% | 2 |

Posture (Hadur's M records, 264 rounds): 215803 melee ticks, 94517 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 41 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 41 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 1.

Targeting waves (264 rounds): 67128 sent, 61287 reached their opponent, 10861 virtual hits (17.7% of those reached).

## Melee bench: F17

hadur117.Hadur 3.27.1bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 407 over 8 battles (50.9 per battle, most in one battle 65). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.0 | 89.6 | 189 / 280 | 1.93 | 21.4% | 57136 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bb | 1.0 | 21.4% | 189 |
| et.Predator 1.8 | 2.8 | 13.3% | 15 |
| oog.melee.Mercutio 1.0 | 2.9 | 12.4% | 36 |
| cx.BlestPain 1.41 | 3.5 | 12.0% | 26 |
| ahf.NanoAndrew .4 | 5.3 | 10.0% | 7 |
| nic.Nicator 2.4 | 6.1 | 8.7% | 2 |
| maribo.melee.BMV 0.1 | 6.5 | 8.6% | 4 |
| edu.otg.spr.TheTeacher 1.2 | 8.1 | 5.9% | 1 |
| tex.Longbot 0.4 | 8.9 | 5.3% | 0 |
| goblin.Bender 2.4 | 10.0 | 2.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.0 | 92.7 | 24 / 35 | 6749 |
| 2 | 1 | 71.0 | 86.0 | 24 / 35 | 6589 |
| 3 | 1 | 70.2 | 84.8 | 20 / 35 | 6535 |
| 4 | 1 | 73.3 | 93.0 | 27 / 35 | 7501 |
| 5 | 1 | 72.7 | 91.1 | 24 / 35 | 7446 |
| 6 | 1 | 72.1 | 89.8 | 24 / 35 | 7231 |
| 7 | 1 | 71.9 | 88.6 | 21 / 35 | 7654 |
| 8 | 1 | 72.8 | 91.1 | 25 / 35 | 7431 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| et.Predator 1.8 | 75 | 95% |
| oog.melee.Mercutio 1.0 | 73 | 77% |
| cx.BlestPain 1.41 | 49 | 84% |
| ahf.NanoAndrew .4 | 14 | 100% |
| maribo.melee.BMV 0.1 | 6 | 83% |
| edu.otg.spr.TheTeacher 1.2 | 2 | 100% |

Hadur died in 91 of 280 rounds, at a mean tick of 888. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| et.Predator 1.8 | 28 | 31% | 91 |
| oog.melee.Mercutio 1.0 | 25 | 27% | 78 |
| cx.BlestPain 1.41 | 16 | 18% | 62 |
| maribo.melee.BMV 0.1 | 10 | 11% | 16 |
| ahf.NanoAndrew .4 | 7 | 8% | 21 |
| edu.otg.spr.TheTeacher 1.2 | 2 | 2% | 5 |
| nic.Nicator 2.4 | 1 | 1% | 5 |
| goblin.Bender 2.4 | 1 | 1% | 1 |
| tex.Longbot 0.4 | 1 | 1% | 1 |

Posture (Hadur's M records, 264 rounds): 202727 melee ticks, 112379 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 50 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 50 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 63989 sent, 57934 reached their opponent, 12459 virtual hits (21.5% of those reached).

## Melee bench: F18

hadur117.Hadur 3.27.1bb against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 430 over 8 battles (53.8 per battle, most in one battle 65). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.4 | 92.2 | 218 / 280 | 1.63 | 23.3% | 45406 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bb | 1.0 | 23.3% | 218 |
| agd.Mooserwirt2 2.7 | 2.3 | 13.6% | 21 |
| uji.DBH 1.1 | 2.8 | 13.1% | 10 |
| sigterm.Sigterm 1.0 | 4.1 | 10.6% | 12 |
| ratosh.Nobo 0.21 | 5.6 | 9.7% | 3 |
| spinnercat.Robovirus 2.718 | 5.9 | 9.3% | 9 |
| kawigi.mini.Fhqwhgads 1.1 | 6.4 | 8.8% | 4 |
| stelo.WangRobot 1.0 | 8.5 | 5.8% | 3 |
| WarfaJibril.Jibril_Warfa_Andromeda 1.11 | 8.5 | 5.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.1 | 94.6 | 28 / 35 | 5855 |
| 2 | 1 | 71.3 | 92.1 | 25 / 35 | 5626 |
| 3 | 1 | 71.0 | 91.4 | 28 / 35 | 5397 |
| 4 | 1 | 71.9 | 94.6 | 30 / 35 | 5570 |
| 5 | 1 | 72.3 | 92.5 | 27 / 35 | 6265 |
| 6 | 1 | 71.2 | 92.1 | 27 / 35 | 5633 |
| 7 | 1 | 71.1 | 91.4 | 28 / 35 | 5515 |
| 8 | 1 | 70.3 | 88.6 | 25 / 35 | 5545 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| uji.DBH 1.1 | 74 | 95% |
| agd.Mooserwirt2 2.7 | 65 | 95% |
| sigterm.Sigterm 1.0 | 49 | 92% |
| kawigi.mini.Fhqwhgads 1.1 | 15 | 93% |
| ratosh.Nobo 0.21 | 12 | 100% |
| spinnercat.Robovirus 2.718 | 8 | 75% |
| stelo.WangRobot 1.0 | 7 | 86% |
| WarfaJibril.Jibril_Warfa_Andromeda 1.11 | 1 | 100% |

Hadur died in 62 of 280 rounds, at a mean tick of 704. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| agd.Mooserwirt2 2.7 | 12 | 19% | 63 |
| uji.DBH 1.1 | 11 | 18% | 65 |
| kawigi.mini.Fhqwhgads 1.1 | 9 | 15% | 33 |
| sigterm.Sigterm 1.0 | 8 | 13% | 41 |
| spinnercat.Robovirus 2.718 | 7 | 11% | 26 |
| ratosh.Nobo 0.21 | 7 | 11% | 25 |
| stelo.WangRobot 1.0 | 5 | 8% | 14 |
| WarfaJibril.Jibril_Warfa_Andromeda 1.11 | 3 | 5% | 12 |

Posture (Hadur's M records, 265 rounds): 170535 melee ticks, 60841 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 63 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 63 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 50695 sent, 45146 reached their opponent, 9883 virtual hits (21.9% of those reached).

## Melee bench: F19

hadur117.Hadur 3.27.1bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 443 over 8 battles (55.4 per battle, most in one battle 65). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.7 | 98.5 | 264 / 280 | 1.14 | 23.5% | 58216 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bb | 1.0 | 23.5% | 264 |
| davidalves.net.DuelistMiniMelee 1.2 | 2.0 | 14.7% | 11 |
| mld.Infinity 2.2 | 3.5 | 12.0% | 2 |
| krillr.mini.JointStrike 2.0.0 | 4.3 | 11.4% | 1 |
| erdnis.Rover 0.3 | 4.3 | 10.8% | 2 |
| patson.PatsonTestBot 1.0 | 6.4 | 8.1% | 0 |
| mbh.Mbh 0.1 | 6.6 | 7.2% | 0 |
| pac.ABC 2.1 | 8.3 | 5.9% | 0 |
| pbg.R2D2 1.0 | 8.8 | 5.3% | 0 |
| pedersen.Moron 2.0 | 10.0 | 1.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.7 | 100.0 | 35 / 35 | 7015 |
| 2 | 1 | 74.9 | 98.1 | 33 / 35 | 7650 |
| 3 | 1 | 75.0 | 99.7 | 34 / 35 | 7416 |
| 4 | 1 | 74.2 | 97.1 | 32 / 35 | 7082 |
| 5 | 1 | 74.9 | 99.0 | 33 / 35 | 7416 |
| 6 | 1 | 74.2 | 97.1 | 30 / 35 | 7075 |
| 7 | 1 | 74.6 | 98.4 | 34 / 35 | 7132 |
| 8 | 1 | 74.8 | 98.4 | 33 / 35 | 7430 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| davidalves.net.DuelistMiniMelee 1.2 | 178 | 97% |
| krillr.mini.JointStrike 2.0.0 | 36 | 97% |
| erdnis.Rover 0.3 | 20 | 95% |
| mld.Infinity 2.2 | 14 | 93% |
| patson.PatsonTestBot 1.0 | 13 | 100% |
| pbg.R2D2 1.0 | 6 | 100% |
| pac.ABC 2.1 | 5 | 100% |

Hadur died in 16 of 280 rounds, at a mean tick of 809. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| davidalves.net.DuelistMiniMelee 1.2 | 5 | 31% | 84 |
| krillr.mini.JointStrike 2.0.0 | 3 | 19% | 44 |
| patson.PatsonTestBot 1.0 | 3 | 19% | 25 |
| mld.Infinity 2.2 | 2 | 13% | 49 |
| erdnis.Rover 0.3 | 2 | 13% | 39 |
| mbh.Mbh 0.1 | 1 | 6% | 10 |
| pbg.R2D2 1.0 | 0 | 0% | 14 |
| pac.ABC 2.1 | 0 | 0% | 7 |

Posture (Hadur's M records, 264 rounds): 164007 melee ticks, 53380 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 55 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 55 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 1.

Targeting waves (264 rounds): 52857 sent, 46811 reached their opponent, 10399 virtual hits (22.2% of those reached).

## Melee bench: F20

hadur117.Hadur 3.27.1bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 322 over 8 battles (40.3 per battle, most in one battle 49). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.7 | 95.2 | 229 / 280 | 1.43 | 23.0% | 59570 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bb | 1.0 | 23.0% | 229 |
| trm.Wrekt 1.1.6.f | 2.0 | 14.7% | 21 |
| fwb.Nine 1.0.1 | 3.4 | 11.7% | 16 |
| catcat20.Rabbit 0.001 | 4.1 | 10.6% | 11 |
| nz.jdc.nano.GridFu 1.0 | 4.5 | 10.4% | 2 |
| m3thos.mini.Eva01 0.5.5 | 6.1 | 8.4% | 0 |
| bayen.nut.Squirrel 1.615 | 6.9 | 6.8% | 1 |
| ntc.ControlledChaos 1.1.4 | 8.4 | 5.5% | 0 |
| djdjdj.NanoSkunk10 1.0 | 8.8 | 5.2% | 0 |
| sample.MyFirstJuniorRobot 1.0 | 9.9 | 3.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.2 | 94.6 | 26 / 35 | 7360 |
| 2 | 1 | 72.5 | 92.1 | 27 / 35 | 7045 |
| 3 | 1 | 74.1 | 95.9 | 30 / 35 | 7682 |
| 4 | 1 | 74.4 | 96.5 | 31 / 35 | 7640 |
| 5 | 1 | 74.0 | 97.1 | 30 / 35 | 7330 |
| 6 | 1 | 73.6 | 94.9 | 27 / 35 | 7536 |
| 7 | 1 | 74.6 | 96.5 | 30 / 35 | 7960 |
| 8 | 1 | 73.3 | 94.0 | 28 / 35 | 7017 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| trm.Wrekt 1.1.6.f | 118 | 92% |
| fwb.Nine 1.0.1 | 66 | 97% |
| catcat20.Rabbit 0.001 | 43 | 86% |
| nz.jdc.nano.GridFu 1.0 | 9 | 89% |
| m3thos.mini.Eva01 0.5.5 | 9 | 100% |
| bayen.nut.Squirrel 1.615 | 1 | 100% |
| djdjdj.NanoSkunk10 1.0 | 1 | 100% |

Hadur died in 51 of 280 rounds, at a mean tick of 949. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| trm.Wrekt 1.1.6.f | 25 | 49% | 126 |
| catcat20.Rabbit 0.001 | 11 | 22% | 62 |
| fwb.Nine 1.0.1 | 10 | 20% | 35 |
| nz.jdc.nano.GridFu 1.0 | 3 | 6% | 24 |
| bayen.nut.Squirrel 1.615 | 2 | 4% | 8 |
| m3thos.mini.Eva01 0.5.5 | 0 | 0% | 16 |
| djdjdj.NanoSkunk10 1.0 | 0 | 0% | 4 |
| sample.MyFirstJuniorRobot 1.0 | 0 | 0% | 3 |
| ntc.ControlledChaos 1.1.4 | 0 | 0% | 2 |

Posture (Hadur's M records, 265 rounds): 206228 melee ticks, 76147 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 48 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 48 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 61877 sent, 55741 reached their opponent, 11941 virtual hits (21.4% of those reached).

## Melee bench: F21

hadur117.Hadur 3.27.1bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 243 over 8 battles (30.4 per battle, most in one battle 35). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.2 | 94.5 | 220 / 280 | 1.50 | 22.4% | 55342 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bb | 1.0 | 22.4% | 220 |
| eem.EvBot v4.6.16 | 2.0 | 15.5% | 45 |
| dummy.mini.Scimitar 1.01 | 3.0 | 14.0% | 4 |
| cf.RiO.RiOx 4.2.1 | 4.0 | 11.7% | 6 |
| eld.Hmm 1.0 | 5.3 | 8.4% | 4 |
| oa.weak.BotherBot 0.1 | 5.9 | 7.2% | 1 |
| fire219.CatBot 1.0 | 7.5 | 5.8% | 0 |
| el.JumpShoot 0.2 | 8.4 | 5.2% | 0 |
| PSW.Relentless 0.1 | 8.4 | 5.3% | 0 |
| arthord.MannyPacquiao Beta | 9.6 | 4.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.4 | 97.5 | 29 / 35 | 7378 |
| 2 | 1 | 74.4 | 94.9 | 31 / 35 | 7430 |
| 3 | 1 | 72.4 | 93.0 | 23 / 35 | 6803 |
| 4 | 1 | 72.7 | 93.3 | 27 / 35 | 6850 |
| 5 | 1 | 73.5 | 97.5 | 29 / 35 | 6640 |
| 6 | 1 | 73.2 | 95.2 | 27 / 35 | 6712 |
| 7 | 1 | 73.0 | 93.3 | 27 / 35 | 6568 |
| 8 | 1 | 72.4 | 91.1 | 27 / 35 | 6961 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.EvBot v4.6.16 | 167 | 87% |
| cf.RiO.RiOx 4.2.1 | 33 | 88% |
| dummy.mini.Scimitar 1.01 | 33 | 94% |
| eld.Hmm 1.0 | 15 | 87% |
| oa.weak.BotherBot 0.1 | 1 | 100% |

Hadur died in 60 of 280 rounds, at a mean tick of 1018. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.EvBot v4.6.16 | 29 | 48% | 115 |
| cf.RiO.RiOx 4.2.1 | 12 | 20% | 44 |
| dummy.mini.Scimitar 1.01 | 7 | 12% | 67 |
| eld.Hmm 1.0 | 4 | 7% | 28 |
| PSW.Relentless 0.1 | 4 | 7% | 6 |
| oa.weak.BotherBot 0.1 | 2 | 3% | 13 |
| fire219.CatBot 1.0 | 1 | 2% | 2 |
| arthord.MannyPacquiao Beta | 1 | 2% | 2 |
| el.JumpShoot 0.2 | 0 | 0% | 1 |

Posture (Hadur's M records, 264 rounds): 222834 melee ticks, 104332 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 64 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 64 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 63106 sent, 57201 reached their opponent, 10018 virtual hits (17.5% of those reached).

## Melee bench: F22

hadur117.Hadur 3.27.1bb against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 355 over 8 battles (44.4 per battle, most in one battle 50). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.5 | 90.5 | 168 / 280 | 1.76 | 21.8% | 41664 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bb | 1.0 | 21.8% | 168 |
| pe.SandboxDT 2.71m | 2.1 | 17.0% | 64 |
| kvk.HebusLeTroll 0.35 | 2.9 | 15.5% | 27 |
| jlm.javaDisturbance 0.59 | 4.0 | 13.0% | 14 |
| bigpete.Stewie 1.0 | 5.0 | 10.6% | 5 |
| yk.JahRoslav 1.1 | 6.6 | 6.3% | 1 |
| tad.Dalek98 0.98 | 6.9 | 6.1% | 1 |
| gg.Squaraus 0.6 | 7.5 | 5.6% | 1 |
| pbg.NinjaX 1.2 | 9.0 | 4.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.0 | 88.6 | 20 / 35 | 4949 |
| 2 | 1 | 71.0 | 91.8 | 23 / 35 | 5241 |
| 3 | 1 | 70.8 | 91.4 | 20 / 35 | 5342 |
| 4 | 1 | 69.9 | 88.9 | 17 / 35 | 5244 |
| 5 | 1 | 68.9 | 86.4 | 19 / 35 | 4815 |
| 6 | 1 | 71.5 | 92.5 | 26 / 35 | 5426 |
| 7 | 1 | 70.7 | 90.7 | 21 / 35 | 5432 |
| 8 | 1 | 71.2 | 93.6 | 22 / 35 | 5215 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| pe.SandboxDT 2.71m | 92 | 64% |
| kvk.HebusLeTroll 0.35 | 67 | 76% |
| jlm.javaDisturbance 0.59 | 43 | 91% |
| bigpete.Stewie 1.0 | 17 | 82% |
| yk.JahRoslav 1.1 | 3 | 100% |
| tad.Dalek98 0.98 | 1 | 100% |
| pbg.NinjaX 1.2 | 1 | 100% |

Hadur died in 112 of 280 rounds, at a mean tick of 967. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pe.SandboxDT 2.71m | 47 | 42% | 109 |
| kvk.HebusLeTroll 0.35 | 31 | 28% | 70 |
| jlm.javaDisturbance 0.59 | 19 | 17% | 55 |
| bigpete.Stewie 1.0 | 9 | 8% | 29 |
| tad.Dalek98 0.98 | 3 | 3% | 7 |
| yk.JahRoslav 1.1 | 2 | 2% | 6 |
| gg.Squaraus 0.6 | 1 | 1% | 2 |
| pbg.NinjaX 1.2 | 0 | 0% | 2 |

Posture (Hadur's M records, 264 rounds): 200263 melee ticks, 77843 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 38 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 38 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 56654 sent, 51298 reached their opponent, 7029 virtual hits (13.7% of those reached).

## Melee bench: F23

hadur117.Hadur 3.27.1bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 237 over 8 battles (29.6 per battle, most in one battle 35). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 75.7 | 98.6 | 265 / 280 | 1.13 | 24.4% | 62924 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bb | 1.0 | 24.4% | 265 |
| pe.SandboxLump 1.52 | 2.0 | 15.5% | 11 |
| cre.Karolos 0.32 | 3.0 | 13.3% | 3 |
| stelo.AreaTargetingBot 1.1 | 4.4 | 9.7% | 0 |
| stelo.RamTrackSurfer 1.2 | 5.1 | 9.3% | 1 |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 5.8 | 8.7% | 0 |
| cw.megas.Blade 0.8 | 6.8 | 7.9% | 0 |
| sample.Walls 1.0 | 8.0 | 7.1% | 0 |
| cli.WasteOfAmmo 1.0 | 9.3 | 2.2% | 0 |
| rrh.Iwillfindyou 2.0 | 9.8 | 1.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 75.8 | 99.4 | 34 / 35 | 7867 |
| 2 | 1 | 75.6 | 98.4 | 33 / 35 | 7638 |
| 3 | 1 | 75.9 | 99.7 | 34 / 35 | 8090 |
| 4 | 1 | 75.7 | 99.7 | 34 / 35 | 7670 |
| 5 | 1 | 75.4 | 97.1 | 32 / 35 | 7843 |
| 6 | 1 | 76.0 | 97.8 | 33 / 35 | 7925 |
| 7 | 1 | 75.3 | 96.8 | 31 / 35 | 7740 |
| 8 | 1 | 76.2 | 99.7 | 34 / 35 | 8151 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| pe.SandboxLump 1.52 | 131 | 97% |
| cre.Karolos 0.32 | 93 | 99% |
| stelo.RamTrackSurfer 1.2 | 21 | 95% |
| stelo.AreaTargetingBot 1.1 | 13 | 100% |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 7 | 100% |
| cw.megas.Blade 0.8 | 3 | 100% |
| sample.Walls 1.0 | 3 | 100% |

Hadur died in 15 of 280 rounds, at a mean tick of 793. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pe.SandboxLump 1.52 | 8 | 53% | 116 |
| cre.Karolos 0.32 | 5 | 33% | 88 |
| stelo.RamTrackSurfer 1.2 | 1 | 7% | 30 |
| cw.megas.Blade 0.8 | 1 | 7% | 5 |
| stelo.AreaTargetingBot 1.1 | 0 | 0% | 17 |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 0 | 0% | 11 |
| sample.Walls 1.0 | 0 | 0% | 7 |
| rrh.Iwillfindyou 2.0 | 0 | 0% | 2 |

Posture (Hadur's M records, 264 rounds): 153254 melee ticks, 62899 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 58 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 58 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 45284 sent, 39111 reached their opponent, 11982 virtual hits (30.6% of those reached).

## Melee bench: F24

hadur117.Hadur 3.27.1bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 356 over 8 battles (44.5 per battle, most in one battle 55). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.9 | 87.2 | 148 / 280 | 2.15 | 18.9% | 41248 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bb | 1.0 | 18.9% | 148 |
| rz.GlowBlowMelee 1.4 | 2.4 | 14.2% | 43 |
| florent.XSeries.X2 0.12 | 3.1 | 13.0% | 34 |
| davidalves.Phoenix 0.54 | 3.8 | 12.4% | 35 |
| pedersen.Ugluk 1.1.1 | 4.8 | 11.6% | 18 |
| oog.melee.Corsair 1.0 | 6.0 | 9.3% | 4 |
| lunchie.Lunchbox 0.93 | 7.6 | 5.6% | 1 |
| stelo.SoJNanoMelee 1.1 | 8.0 | 5.4% | 1 |
| as.FrankTheTank 1.3 | 8.8 | 4.9% | 0 |
| evd.X1 0.01 | 9.6 | 4.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.6 | 87.3 | 19 / 35 | 5087 |
| 2 | 1 | 68.3 | 84.8 | 16 / 35 | 5057 |
| 3 | 1 | 69.1 | 87.3 | 17 / 35 | 5151 |
| 4 | 1 | 67.8 | 83.5 | 16 / 35 | 5302 |
| 5 | 1 | 69.1 | 86.7 | 22 / 35 | 5420 |
| 6 | 1 | 70.5 | 90.5 | 21 / 35 | 5496 |
| 7 | 1 | 68.4 | 86.0 | 18 / 35 | 4928 |
| 8 | 1 | 69.5 | 91.4 | 19 / 35 | 4807 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rz.GlowBlowMelee 1.4 | 71 | 75% |
| davidalves.Phoenix 0.54 | 45 | 62% |
| florent.XSeries.X2 0.12 | 42 | 74% |
| pedersen.Ugluk 1.1.1 | 25 | 68% |
| oog.melee.Corsair 1.0 | 15 | 100% |
| as.FrankTheTank 1.3 | 3 | 100% |
| stelo.SoJNanoMelee 1.1 | 2 | 50% |

Hadur died in 136 of 280 rounds, at a mean tick of 839. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rz.GlowBlowMelee 1.4 | 32 | 24% | 76 |
| davidalves.Phoenix 0.54 | 28 | 21% | 52 |
| florent.XSeries.X2 0.12 | 27 | 20% | 63 |
| pedersen.Ugluk 1.1.1 | 22 | 16% | 34 |
| oog.melee.Corsair 1.0 | 15 | 11% | 36 |
| lunchie.Lunchbox 0.93 | 3 | 2% | 6 |
| stelo.SoJNanoMelee 1.1 | 3 | 2% | 5 |
| evd.X1 0.01 | 2 | 1% | 4 |
| as.FrankTheTank 1.3 | 0 | 0% | 3 |
4 death(s) with no robot to name.

Posture (Hadur's M records, 266 rounds): 183387 melee ticks, 73638 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 59 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 59 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 57050 sent, 50706 reached their opponent, 9187 virtual hits (18.1% of those reached).

## Melee bench: F25

hadur117.Hadur 3.27.1bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 335 over 8 battles (41.9 per battle, most in one battle 51). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.5 | 90.2 | 214 / 280 | 1.88 | 20.4% | 41539 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bb | 1.0 | 20.4% | 214 |
| voidious.mini.BrokenSword 2.0.3 | 2.5 | 13.3% | 18 |
| voidious.micro.BlitzBat 1.05 | 2.6 | 12.8% | 12 |
| jdw.Hurricane 1.4 | 3.9 | 11.5% | 15 |
| gre.svman4.Morfeas 1.4.1 | 5.3 | 9.4% | 10 |
| ds.Oo 2.2 | 6.0 | 8.5% | 4 |
| awesomeness.Elite 1.0 | 7.1 | 7.3% | 3 |
| adt.Ar2 1.1 | 7.6 | 6.9% | 2 |
| gjr.Cephalosporin 0.1 | 9.1 | 5.6% | 2 |
| amk.ChumbaMini 0.2 | 9.9 | 4.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.5 | 88.9 | 25 / 35 | 5591 |
| 2 | 1 | 69.9 | 89.2 | 25 / 35 | 5077 |
| 3 | 1 | 71.2 | 91.1 | 26 / 35 | 5547 |
| 4 | 1 | 71.8 | 94.9 | 29 / 35 | 5290 |
| 5 | 1 | 71.4 | 93.7 | 29 / 35 | 5202 |
| 6 | 1 | 69.3 | 87.6 | 25 / 35 | 4853 |
| 7 | 1 | 69.5 | 85.1 | 26 / 35 | 5013 |
| 8 | 1 | 70.7 | 91.1 | 29 / 35 | 4966 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| voidious.mini.BrokenSword 2.0.3 | 70 | 94% |
| voidious.micro.BlitzBat 1.05 | 57 | 100% |
| jdw.Hurricane 1.4 | 49 | 90% |
| ds.Oo 2.2 | 15 | 93% |
| gre.svman4.Morfeas 1.4.1 | 12 | 92% |
| awesomeness.Elite 1.0 | 11 | 91% |
| adt.Ar2 1.1 | 9 | 78% |
| gjr.Cephalosporin 0.1 | 3 | 100% |
| amk.ChumbaMini 0.2 | 2 | 100% |

Hadur died in 68 of 280 rounds, at a mean tick of 568. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| voidious.micro.BlitzBat 1.05 | 18 | 26% | 56 |
| voidious.mini.BrokenSword 2.0.3 | 11 | 16% | 70 |
| jdw.Hurricane 1.4 | 10 | 15% | 41 |
| gre.svman4.Morfeas 1.4.1 | 8 | 12% | 22 |
| ds.Oo 2.2 | 6 | 9% | 33 |
| adt.Ar2 1.1 | 6 | 9% | 21 |
| awesomeness.Elite 1.0 | 4 | 6% | 22 |
| gjr.Cephalosporin 0.1 | 4 | 6% | 12 |
| amk.ChumbaMini 0.2 | 1 | 1% | 1 |

Posture (Hadur's M records, 267 rounds): 160576 melee ticks, 40580 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 32 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 32 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 1.

Targeting waves (267 rounds): 54562 sent, 48456 reached their opponent, 8247 virtual hits (17.0% of those reached).

## Melee bench: F26

hadur117.Hadur 3.27.1bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 387 over 8 battles (48.4 per battle, most in one battle 56). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.4 | 96.1 | 230 / 280 | 1.35 | 23.1% | 62553 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bb | 1.0 | 23.1% | 230 |
| ak.Fermat 2.0 | 2.1 | 14.4% | 22 |
| shu.nitro.LENIN .T34 | 3.1 | 12.6% | 20 |
| lrem.Spectre 0.4.4 | 3.9 | 12.1% | 3 |
| js.PinBall 1.6 | 4.9 | 10.4% | 2 |
| jaybot.adv.bots.JayBot 2.0 | 6.0 | 9.0% | 3 |
| gh.mini.GrubbmOne 1.0 | 7.4 | 7.1% | 0 |
| fullsail.LaxativeTeaTwo 1.0 | 7.6 | 6.5% | 0 |
| sample.SpinBot 1.0 | 9.0 | 3.5% | 0 |
| logiblocs.SittingDroid 1.0 | 10.0 | 1.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 75.2 | 97.1 | 31 / 35 | 8203 |
| 2 | 1 | 73.9 | 96.2 | 28 / 35 | 7474 |
| 3 | 1 | 73.8 | 94.6 | 29 / 35 | 7464 |
| 4 | 1 | 74.1 | 95.2 | 29 / 35 | 7734 |
| 5 | 1 | 75.4 | 98.7 | 33 / 35 | 7973 |
| 6 | 1 | 74.3 | 95.2 | 27 / 35 | 8101 |
| 7 | 1 | 73.8 | 95.6 | 26 / 35 | 7510 |
| 8 | 1 | 74.5 | 96.2 | 27 / 35 | 8094 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| ak.Fermat 2.0 | 103 | 87% |
| shu.nitro.LENIN .T34 | 71 | 86% |
| lrem.Spectre 0.4.4 | 47 | 98% |
| js.PinBall 1.6 | 15 | 100% |
| jaybot.adv.bots.JayBot 2.0 | 10 | 100% |
| fullsail.LaxativeTeaTwo 1.0 | 6 | 100% |
| gh.mini.GrubbmOne 1.0 | 2 | 100% |

Hadur died in 51 of 280 rounds, at a mean tick of 967. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| ak.Fermat 2.0 | 17 | 33% | 91 |
| shu.nitro.LENIN .T34 | 17 | 33% | 84 |
| lrem.Spectre 0.4.4 | 7 | 14% | 53 |
| jaybot.adv.bots.JayBot 2.0 | 6 | 12% | 14 |
| fullsail.LaxativeTeaTwo 1.0 | 2 | 4% | 13 |
| js.PinBall 1.6 | 1 | 2% | 19 |
| gh.mini.GrubbmOne 1.0 | 1 | 2% | 3 |
| sample.SpinBot 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 265 rounds): 203359 melee ticks, 67264 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 38 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 38 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 61770 sent, 55695 reached their opponent, 13068 virtual hits (23.5% of those reached).

## Melee bench: F27

hadur117.Hadur 3.27.1bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 305 over 8 battles (38.1 per battle, most in one battle 47). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.1 | 87.5 | 215 / 280 | 2.13 | 20.4% | 47787 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bb | 1.1 | 20.4% | 215 |
| mk.Alpha 0.2.1 | 1.9 | 14.3% | 36 |
| EH.Eagle 1.0.6 | 3.1 | 11.2% | 10 |
| sheldor.melee.nano.TestMelee 0.1 | 4.9 | 9.3% | 10 |
| techdude.kombat.FlamingKombat 1.5 | 5.6 | 8.9% | 3 |
| wee.Gem 1.8.4 | 6.3 | 8.9% | 5 |
| joe.ADinosaur 1.0 | 6.8 | 8.4% | 0 |
| throxbot.ThroxBot 0.1 | 6.9 | 7.7% | 1 |
| caimano.Furia_Ceca 0.22 | 8.6 | 6.6% | 0 |
| cs.Grudge 1.0 | 9.9 | 4.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 63.8 | 61.9 | 18 / 35 | 5455 |
| 2 | 1 | 64.2 | 65.4 | 16 / 35 | 5665 |
| 3 | 1 | 72.6 | 96.5 | 30 / 35 | 6256 |
| 4 | 1 | 71.0 | 92.1 | 30 / 35 | 5882 |
| 5 | 1 | 71.3 | 93.0 | 26 / 35 | 5961 |
| 6 | 1 | 72.3 | 95.9 | 30 / 35 | 6274 |
| 7 | 1 | 72.1 | 96.5 | 31 / 35 | 5793 |
| 8 | 1 | 73.6 | 98.7 | 34 / 35 | 6501 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| mk.Alpha 0.2.1 | 146 | 95% |
| EH.Eagle 1.0.6 | 37 | 95% |
| throxbot.ThroxBot 0.1 | 11 | 91% |
| techdude.kombat.FlamingKombat 1.5 | 9 | 100% |
| sheldor.melee.nano.TestMelee 0.1 | 7 | 100% |
| joe.ADinosaur 1.0 | 7 | 100% |
| caimano.Furia_Ceca 0.22 | 6 | 100% |
| wee.Gem 1.8.4 | 3 | 100% |

Hadur died in 65 of 280 rounds, at a mean tick of 483. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| cs.Grudge 1.0 | 17 | 26% | 19 |
| mk.Alpha 0.2.1 | 14 | 22% | 111 |
| EH.Eagle 1.0.6 | 12 | 18% | 56 |
| techdude.kombat.FlamingKombat 1.5 | 5 | 8% | 22 |
| joe.ADinosaur 1.0 | 5 | 8% | 12 |
| sheldor.melee.nano.TestMelee 0.1 | 4 | 6% | 18 |
| throxbot.ThroxBot 0.1 | 4 | 6% | 17 |
| wee.Gem 1.8.4 | 3 | 5% | 17 |
| caimano.Furia_Ceca 0.22 | 1 | 2% | 5 |

Posture (Hadur's M records, 265 rounds): 156258 melee ticks, 48752 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 39 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 39 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 49975 sent, 43866 reached their opponent, 9991 virtual hits (22.8% of those reached).

## Melee bench: F28

hadur117.Hadur 3.27.1bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 328 over 8 battles (41.0 per battle, most in one battle 45). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.4 | 92.4 | 209 / 280 | 1.68 | 20.3% | 41438 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bb | 1.0 | 20.3% | 209 |
| kid.test.NightFox .2 | 2.0 | 14.1% | 20 |
| pfvicm.Sobieski 7.2.3b | 3.8 | 10.9% | 5 |
| uji.Antique 1.0 | 3.9 | 11.3% | 20 |
| qohnil.blot.BlotBot 3.61 | 4.4 | 10.7% | 17 |
| amk.ChumbaWumba 0.3 | 6.5 | 8.2% | 8 |
| ahr.ice.Ice 1.0.2 | 6.6 | 7.9% | 1 |
| matt.advanced.Katana 1.0 | 8.1 | 6.3% | 1 |
| stelo.Lifestealer 1.0 | 9.3 | 5.3% | 0 |
| stelo.PianistNano 1.2 | 9.5 | 5.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.8 | 88.9 | 23 / 35 | 4835 |
| 2 | 1 | 71.4 | 95.2 | 27 / 35 | 5415 |
| 3 | 1 | 69.8 | 90.8 | 24 / 35 | 5122 |
| 4 | 1 | 71.0 | 93.3 | 28 / 35 | 5513 |
| 5 | 1 | 69.7 | 90.5 | 26 / 35 | 4909 |
| 6 | 1 | 71.3 | 95.9 | 30 / 35 | 5076 |
| 7 | 1 | 70.3 | 91.7 | 24 / 35 | 5332 |
| 8 | 1 | 70.8 | 93.0 | 27 / 35 | 5236 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kid.test.NightFox .2 | 118 | 94% |
| uji.Antique 1.0 | 51 | 92% |
| qohnil.blot.BlotBot 3.61 | 27 | 74% |
| pfvicm.Sobieski 7.2.3b | 13 | 92% |
| ahr.ice.Ice 1.0.2 | 10 | 90% |
| amk.ChumbaWumba 0.3 | 8 | 88% |
| stelo.PianistNano 1.2 | 2 | 100% |

Hadur died in 72 of 280 rounds, at a mean tick of 703. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pfvicm.Sobieski 7.2.3b | 17 | 24% | 40 |
| uji.Antique 1.0 | 12 | 17% | 67 |
| kid.test.NightFox .2 | 12 | 17% | 65 |
| qohnil.blot.BlotBot 3.61 | 12 | 17% | 41 |
| amk.ChumbaWumba 0.3 | 12 | 17% | 22 |
| ahr.ice.Ice 1.0.2 | 4 | 6% | 24 |
| matt.advanced.Katana 1.0 | 2 | 3% | 9 |
| stelo.Lifestealer 1.0 | 1 | 1% | 4 |
| stelo.PianistNano 1.2 | 0 | 0% | 5 |

Posture (Hadur's M records, 264 rounds): 167861 melee ticks, 47543 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 57 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 57 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 53641 sent, 47591 reached their opponent, 7624 virtual hits (16.0% of those reached).

## Melee bench: F29

hadur117.Hadur 3.27.1bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 290 over 8 battles (36.3 per battle, most in one battle 49). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.0 | 91.5 | 196 / 280 | 1.76 | 21.2% | 46803 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bb | 1.0 | 21.2% | 196 |
| zyx.mega.YersiniaPestis 3.1 | 2.4 | 14.7% | 46 |
| deewiant.Anomaly 0.2 | 2.6 | 14.3% | 27 |
| myl.micro.Troodon 1.10 | 4.3 | 11.8% | 5 |
| jok.PheonixM 0.1.2 | 4.8 | 10.6% | 2 |
| ph.melee.ArcherME 0.3 | 6.0 | 7.7% | 0 |
| fullsail.TimbotNoPrediction 1.0 | 7.1 | 6.3% | 0 |
| DBall.Anarchy 0.1 | 8.1 | 5.3% | 2 |
| ap.Frederick 1.1 | 9.3 | 4.2% | 2 |
| jangs.ns51 1.0 | 9.5 | 3.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.0 | 93.7 | 23 / 35 | 5677 |
| 2 | 1 | 73.7 | 96.8 | 30 / 35 | 6503 |
| 3 | 1 | 71.9 | 92.4 | 27 / 35 | 5406 |
| 4 | 1 | 71.9 | 91.1 | 24 / 35 | 5521 |
| 5 | 1 | 72.8 | 94.9 | 25 / 35 | 5976 |
| 6 | 1 | 70.5 | 87.3 | 22 / 35 | 5608 |
| 7 | 1 | 70.5 | 84.8 | 19 / 35 | 5800 |
| 8 | 1 | 72.6 | 91.1 | 26 / 35 | 6312 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| deewiant.Anomaly 0.2 | 90 | 89% |
| zyx.mega.YersiniaPestis 3.1 | 70 | 79% |
| myl.micro.Troodon 1.10 | 32 | 94% |
| jok.PheonixM 0.1.2 | 27 | 93% |
| ap.Frederick 1.1 | 4 | 75% |
| ph.melee.ArcherME 0.3 | 2 | 100% |
| fullsail.TimbotNoPrediction 1.0 | 1 | 100% |

Hadur died in 84 of 280 rounds, at a mean tick of 903. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| zyx.mega.YersiniaPestis 3.1 | 34 | 40% | 95 |
| deewiant.Anomaly 0.2 | 32 | 38% | 111 |
| jok.PheonixM 0.1.2 | 7 | 8% | 33 |
| myl.micro.Troodon 1.10 | 6 | 7% | 24 |
| fullsail.TimbotNoPrediction 1.0 | 2 | 2% | 8 |
| ph.melee.ArcherME 0.3 | 2 | 2% | 6 |
| ap.Frederick 1.1 | 1 | 1% | 0 |
| DBall.Anarchy 0.1 | 0 | 0% | 1 |

Posture (Hadur's M records, 266 rounds): 211537 melee ticks, 88391 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 40 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 40 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 66299 sent, 60286 reached their opponent, 9488 virtual hits (15.7% of those reached).

## Melee bench: F30

hadur117.Hadur 3.27.1bb against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 263 over 8 battles (32.9 per battle, most in one battle 38). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.6 | 84.4 | 140 / 280 | 2.25 | 20.5% | 42155 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bb | 1.0 | 20.5% | 140 |
| darkcanuck.B26354 1.06 | 2.5 | 15.2% | 62 |
| oog.melee.Capulet 1.2 | 2.9 | 14.3% | 34 |
| stelo.PastFuture 2.3.2 | 3.6 | 13.8% | 30 |
| intruder.PrairieWolf 2.61 | 5.5 | 9.4% | 4 |
| tripphippy.Alice 1.1 | 5.8 | 9.1% | 7 |
| ntc.Opposite 1.5 | 7.4 | 7.6% | 0 |
| fowl3628800.LightningBolt 2.6.0 | 7.4 | 7.2% | 3 |
| GarmBox.Anger 1.0 | 9.0 | 2.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.4 | 88.9 | 21 / 35 | 5469 |
| 2 | 1 | 66.9 | 80.4 | 16 / 35 | 5046 |
| 3 | 1 | 67.0 | 82.1 | 17 / 35 | 4643 |
| 4 | 1 | 70.4 | 87.9 | 21 / 35 | 5816 |
| 5 | 1 | 66.6 | 78.2 | 14 / 35 | 4818 |
| 6 | 1 | 69.3 | 87.1 | 18 / 35 | 5552 |
| 7 | 1 | 68.6 | 83.9 | 15 / 35 | 5272 |
| 8 | 1 | 69.4 | 86.8 | 18 / 35 | 5539 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| darkcanuck.B26354 1.06 | 70 | 66% |
| oog.melee.Capulet 1.2 | 49 | 82% |
| stelo.PastFuture 2.3.2 | 37 | 70% |
| intruder.PrairieWolf 2.61 | 17 | 100% |
| fowl3628800.LightningBolt 2.6.0 | 8 | 88% |
| tripphippy.Alice 1.1 | 7 | 57% |

Hadur died in 140 of 280 rounds, at a mean tick of 898. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| darkcanuck.B26354 1.06 | 51 | 36% | 97 |
| stelo.PastFuture 2.3.2 | 30 | 21% | 57 |
| oog.melee.Capulet 1.2 | 23 | 16% | 63 |
| tripphippy.Alice 1.1 | 18 | 13% | 23 |
| fowl3628800.LightningBolt 2.6.0 | 7 | 5% | 12 |
| ntc.Opposite 1.5 | 6 | 4% | 8 |
| intruder.PrairieWolf 2.61 | 4 | 3% | 19 |
| GarmBox.Anger 1.0 | 1 | 1% | 1 |

Posture (Hadur's M records, 265 rounds): 204322 melee ticks, 66723 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 111 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 111 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 57454 sent, 51921 reached their opponent, 9171 virtual hits (17.7% of those reached).

## Melee bench: F31

hadur117.Hadur 3.27.1bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 333 over 8 battles (41.6 per battle, most in one battle 47). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.3 | 85.1 | 136 / 280 | 2.34 | 18.4% | 39313 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bb | 1.1 | 18.4% | 136 |
| abc.Shadow 3.84i | 1.9 | 17.0% | 89 |
| gh.mini.Griezel 0.2 | 3.1 | 12.9% | 40 |
| d414.nano.Quantum 1.0.0 | 4.1 | 11.1% | 5 |
| spinnercat.micro.Tyger 0.1 | 4.8 | 10.7% | 6 |
| gh.nano.Grofvuil 0.2 | 6.0 | 8.4% | 3 |
| timmit.nano.TimDog 0.33 | 7.1 | 6.9% | 5 |
| Gecko.ultimateGeckoBot 1.0 | 8.9 | 5.0% | 0 |
| fm.mammillarias 1.3 | 8.9 | 4.9% | 0 |
| tlp.ThreeLeggedPig 1 | 9.1 | 4.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.3 | 85.1 | 17 / 35 | 4854 |
| 2 | 1 | 70.6 | 88.3 | 21 / 35 | 5791 |
| 3 | 1 | 68.1 | 86.0 | 16 / 35 | 4741 |
| 4 | 1 | 69.9 | 90.8 | 22 / 35 | 5110 |
| 5 | 1 | 68.0 | 83.8 | 17 / 35 | 4791 |
| 6 | 1 | 67.9 | 84.4 | 14 / 35 | 4915 |
| 7 | 2 | 65.9 | 77.5 | 14 / 35 | 4407 |
| 8 | 1 | 67.8 | 85.1 | 15 / 35 | 4704 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| abc.Shadow 3.84i | 96 | 72% |
| gh.mini.Griezel 0.2 | 57 | 67% |
| d414.nano.Quantum 1.0.0 | 18 | 94% |
| spinnercat.micro.Tyger 0.1 | 11 | 82% |
| timmit.nano.TimDog 0.33 | 2 | 100% |
| gh.nano.Grofvuil 0.2 | 1 | 100% |

Hadur died in 146 of 280 rounds, at a mean tick of 848. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| abc.Shadow 3.84i | 57 | 39% | 119 |
| gh.mini.Griezel 0.2 | 47 | 32% | 85 |
| d414.nano.Quantum 1.0.0 | 9 | 6% | 25 |
| timmit.nano.TimDog 0.33 | 8 | 5% | 14 |
| gh.nano.Grofvuil 0.2 | 8 | 5% | 14 |
| spinnercat.micro.Tyger 0.1 | 6 | 4% | 12 |
| fm.mammillarias 1.3 | 4 | 3% | 4 |
| Gecko.ultimateGeckoBot 1.0 | 3 | 2% | 3 |
| tlp.ThreeLeggedPig 1 | 2 | 1% | 4 |
2 death(s) with no robot to name.

Posture (Hadur's M records, 268 rounds): 196975 melee ticks, 63926 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 49 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (268 rounds): longest scan gap while four or more were alive 49 ticks (268 rounds over 8); rounds whose longest gap at any count was over 8: 268; robots dropped as dead without a death event: 0.

Targeting waves (268 rounds): 60499 sent, 54253 reached their opponent, 9029 virtual hits (16.6% of those reached).

## Melee bench: F32

hadur117.Hadur 3.27.1bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 366 over 8 battles (45.8 per battle, most in one battle 59). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.6 | 93.1 | 210 / 280 | 1.62 | 20.6% | 45370 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bb | 1.0 | 20.6% | 210 |
| kawigi.sbf.FloodHT 0.9.2 | 2.0 | 14.6% | 41 |
| apc.botM 3.0 | 3.0 | 11.2% | 13 |
| lxx.ConceptA 0.8 | 4.6 | 9.8% | 1 |
| vjik.UnViolation 1.1 | 4.8 | 9.7% | 4 |
| bayen.UbaMicro 1.4 | 6.0 | 8.4% | 2 |
| panzer.Panzer 0.2 | 7.3 | 7.5% | 3 |
| yk.JahMicro 1.0 | 8.0 | 6.7% | 4 |
| conscience.Electron 1.3g | 8.4 | 6.8% | 1 |
| donjezza.Jezza 1.0 | 10.0 | 4.8% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.9 | 90.5 | 23 / 35 | 5781 |
| 2 | 1 | 70.7 | 93.0 | 26 / 35 | 5736 |
| 3 | 1 | 71.4 | 96.2 | 32 / 35 | 5516 |
| 4 | 1 | 70.1 | 90.8 | 24 / 35 | 5742 |
| 5 | 1 | 70.8 | 93.7 | 26 / 35 | 5894 |
| 6 | 1 | 69.4 | 88.9 | 25 / 35 | 5439 |
| 7 | 1 | 70.6 | 94.6 | 25 / 35 | 5445 |
| 8 | 1 | 71.9 | 97.5 | 29 / 35 | 5817 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kawigi.sbf.FloodHT 0.9.2 | 134 | 82% |
| apc.botM 3.0 | 31 | 94% |
| lxx.ConceptA 0.8 | 22 | 100% |
| vjik.UnViolation 1.1 | 18 | 100% |
| panzer.Panzer 0.2 | 10 | 90% |
| bayen.UbaMicro 1.4 | 8 | 88% |
| yk.JahMicro 1.0 | 7 | 86% |
| donjezza.Jezza 1.0 | 7 | 100% |
| conscience.Electron 1.3g | 1 | 100% |

Hadur died in 70 of 280 rounds, at a mean tick of 737. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kawigi.sbf.FloodHT 0.9.2 | 33 | 47% | 124 |
| lxx.ConceptA 0.8 | 8 | 11% | 26 |
| apc.botM 3.0 | 7 | 10% | 46 |
| panzer.Panzer 0.2 | 6 | 9% | 18 |
| bayen.UbaMicro 1.4 | 6 | 9% | 14 |
| vjik.UnViolation 1.1 | 5 | 7% | 29 |
| conscience.Electron 1.3g | 3 | 4% | 9 |
| yk.JahMicro 1.0 | 2 | 3% | 9 |
| donjezza.Jezza 1.0 | 0 | 0% | 4 |

Posture (Hadur's M records, 264 rounds): 162405 melee ticks, 72150 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 84 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 44 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 1.

Targeting waves (264 rounds): 52417 sent, 46351 reached their opponent, 8744 virtual hits (18.9% of those reached).

## Melee bench: F33

hadur117.Hadur 3.27.1bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 363 over 8 battles (45.4 per battle, most in one battle 64). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.8 | 91.9 | 197 / 280 | 1.73 | 21.1% | 48194 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bb | 1.0 | 21.1% | 197 |
| maribo.Quester 0.3 | 2.0 | 15.4% | 32 |
| sheldor.melee.nano.NaturalScience 1.2.1 | 3.3 | 12.4% | 21 |
| gre.svman4.Leonidas 1.3.2 | 3.9 | 11.3% | 17 |
| labg.Cataclysm 2.05 | 5.0 | 9.7% | 10 |
| baal.nano.N 1.42 | 6.3 | 8.5% | 0 |
| kinsen.melee.Angsaichmophobia 1.8c | 6.6 | 8.1% | 3 |
| zyx.micro.Ant 1.1 | 8.4 | 5.5% | 0 |
| sanja.First 0.1 | 8.6 | 5.3% | 0 |
| com.blogspot.malinkody.DestrobotMalin 1.0 | 10.0 | 2.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.2 | 93.3 | 29 / 35 | 5992 |
| 2 | 1 | 71.4 | 91.1 | 25 / 35 | 5887 |
| 3 | 1 | 72.5 | 94.9 | 26 / 35 | 6003 |
| 4 | 1 | 70.2 | 86.0 | 19 / 35 | 5847 |
| 5 | 1 | 71.6 | 91.4 | 24 / 35 | 5913 |
| 6 | 1 | 71.6 | 89.8 | 23 / 35 | 6392 |
| 7 | 1 | 72.1 | 93.3 | 25 / 35 | 5884 |
| 8 | 1 | 73.0 | 95.6 | 26 / 35 | 6276 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| maribo.Quester 0.3 | 105 | 84% |
| sheldor.melee.nano.NaturalScience 1.2.1 | 53 | 87% |
| gre.svman4.Leonidas 1.3.2 | 31 | 94% |
| labg.Cataclysm 2.05 | 17 | 82% |
| kinsen.melee.Angsaichmophobia 1.8c | 11 | 91% |
| baal.nano.N 1.42 | 6 | 100% |
| sanja.First 0.1 | 3 | 100% |
| zyx.micro.Ant 1.1 | 1 | 100% |

Hadur died in 85 of 280 rounds, at a mean tick of 958. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| maribo.Quester 0.3 | 31 | 36% | 95 |
| gre.svman4.Leonidas 1.3.2 | 21 | 25% | 49 |
| sheldor.melee.nano.NaturalScience 1.2.1 | 15 | 18% | 74 |
| labg.Cataclysm 2.05 | 7 | 8% | 25 |
| kinsen.melee.Angsaichmophobia 1.8c | 5 | 6% | 12 |
| baal.nano.N 1.42 | 2 | 2% | 13 |
| sanja.First 0.1 | 2 | 2% | 8 |
| zyx.micro.Ant 1.1 | 1 | 1% | 3 |
| com.blogspot.malinkody.DestrobotMalin 1.0 | 1 | 1% | 1 |

Posture (Hadur's M records, 264 rounds): 219727 melee ticks, 71883 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 57 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 57 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 3.

Targeting waves (264 rounds): 67290 sent, 61142 reached their opponent, 9432 virtual hits (15.4% of those reached).

## Melee bench: F34

hadur117.Hadur 3.27.1bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 329 over 8 battles (41.1 per battle, most in one battle 48). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.0 | 91.6 | 189 / 280 | 1.76 | 20.8% | 51279 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bb | 1.0 | 20.8% | 189 |
| kid.Gladiator .7.2 | 2.4 | 15.5% | 36 |
| stelo.Spread 0.9 | 2.6 | 15.4% | 44 |
| jcs.Seth 1.8 | 4.4 | 10.8% | 10 |
| tcf.Reach 3 | 4.9 | 10.2% | 1 |
| cli.Dancer 1.1 | 5.9 | 8.9% | 1 |
| ratosh.Wesco 1.4 | 6.9 | 7.9% | 0 |
| amk.Punbot.Punbot 0.01 | 8.0 | 4.7% | 0 |
| sample.VelociRobot 1.0 | 9.1 | 3.2% | 0 |
| sample.RamFire 1.0 | 9.9 | 2.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.4 | 89.5 | 25 / 35 | 5998 |
| 2 | 1 | 72.3 | 92.7 | 23 / 35 | 6476 |
| 3 | 1 | 72.7 | 93.7 | 26 / 35 | 6515 |
| 4 | 1 | 70.2 | 87.6 | 17 / 35 | 6092 |
| 5 | 1 | 72.6 | 94.6 | 26 / 35 | 6326 |
| 6 | 1 | 71.4 | 89.8 | 22 / 35 | 6447 |
| 7 | 1 | 73.2 | 93.7 | 23 / 35 | 7152 |
| 8 | 1 | 72.0 | 91.1 | 27 / 35 | 6273 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| stelo.Spread 0.9 | 92 | 85% |
| kid.Gladiator .7.2 | 91 | 79% |
| jcs.Seth 1.8 | 26 | 88% |
| tcf.Reach 3 | 9 | 89% |
| ratosh.Wesco 1.4 | 6 | 100% |
| cli.Dancer 1.1 | 2 | 100% |

Hadur died in 92 of 280 rounds, at a mean tick of 969. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| stelo.Spread 0.9 | 37 | 40% | 114 |
| kid.Gladiator .7.2 | 32 | 35% | 94 |
| jcs.Seth 1.8 | 9 | 10% | 36 |
| tcf.Reach 3 | 7 | 8% | 16 |
| cli.Dancer 1.1 | 4 | 4% | 8 |
| ratosh.Wesco 1.4 | 2 | 2% | 10 |
| amk.Punbot.Punbot 0.01 | 0 | 0% | 1 |
| sample.VelociRobot 1.0 | 0 | 0% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 265 rounds): 208912 melee ticks, 125479 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 40 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 40 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 62018 sent, 55826 reached their opponent, 9599 virtual hits (17.2% of those reached).

## Melee bench: F35

hadur117.Hadur 3.27.1bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 266 over 8 battles (33.3 per battle, most in one battle 43). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.5 | 85.0 | 103 / 280 | 2.35 | 17.6% | 37256 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| cz.libors.Ogi v1 | 1.1 | 18.5% | 144 |
| hadur117.Hadur 3.27.1bb | 1.9 | 17.6% | 103 |
| gh.mini.Gruwel 0.9 | 3.4 | 12.7% | 16 |
| dmh.robocode.robot.BlackDeath 9.2 | 4.3 | 11.7% | 12 |
| rz.HawkOnFire 0.1 | 4.4 | 11.7% | 5 |
| wit.Chuliath 1.0 | 6.5 | 7.0% | 0 |
| myl.nano.KomoriNinja 1.1 | 7.3 | 6.0% | 0 |
| amk.ShizzleStiX.ShizzleStiX 0.6 | 7.6 | 5.8% | 0 |
| stelo.MyAgileRobot 0.2 | 9.3 | 4.6% | 0 |
| dans.Cinnamon 1.2 | 9.4 | 4.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 68.0 | 86.3 | 14 / 35 | 4619 |
| 2 | 2 | 66.9 | 84.1 | 10 / 35 | 4539 |
| 3 | 2 | 67.5 | 83.8 | 14 / 35 | 4750 |
| 4 | 2 | 69.1 | 89.2 | 14 / 35 | 5017 |
| 5 | 1 | 68.4 | 86.7 | 18 / 35 | 4696 |
| 6 | 2 | 67.3 | 86.3 | 8 / 35 | 4642 |
| 7 | 2 | 67.2 | 79.4 | 16 / 35 | 4932 |
| 8 | 2 | 65.9 | 83.8 | 9 / 35 | 4061 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| cz.libors.Ogi v1 | 131 | 42% |
| gh.mini.Gruwel 0.9 | 29 | 83% |
| dmh.robocode.robot.BlackDeath 9.2 | 16 | 75% |
| rz.HawkOnFire 0.1 | 12 | 92% |
| amk.ShizzleStiX.ShizzleStiX 0.6 | 1 | 100% |

Hadur died in 177 of 280 rounds, at a mean tick of 1058. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| cz.libors.Ogi v1 | 102 | 58% | 160 |
| gh.mini.Gruwel 0.9 | 29 | 16% | 55 |
| rz.HawkOnFire 0.1 | 19 | 11% | 27 |
| dmh.robocode.robot.BlackDeath 9.2 | 18 | 10% | 28 |
| amk.ShizzleStiX.ShizzleStiX 0.6 | 5 | 3% | 5 |
| wit.Chuliath 1.0 | 3 | 2% | 3 |
| stelo.MyAgileRobot 0.2 | 1 | 1% | 1 |
| dans.Cinnamon 1.2 | 0 | 0% | 1 |

Posture (Hadur's M records, 266 rounds): 184622 melee ticks, 136275 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 32 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 32 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 55352 sent, 49041 reached their opponent, 7391 virtual hits (15.1% of those reached).

## Melee bench: F36

hadur117.Hadur 3.27.1bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 392 over 8 battles (49.0 per battle, most in one battle 57). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.6 | 94.7 | 227 / 280 | 1.48 | 22.8% | 56790 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bb | 1.0 | 22.8% | 227 |
| bzdp.Pansy 2.1 | 2.9 | 12.0% | 7 |
| alpha.RainingFire 1.0 | 3.3 | 12.2% | 14 |
| bvh.micro.Freya 0.3 | 4.3 | 11.0% | 12 |
| mz.Cork 0.1 | 5.4 | 10.3% | 7 |
| bvh.mini.Fenrir 0.39 | 5.5 | 10.0% | 7 |
| m3thos.Eva02 0.7.1 | 5.8 | 10.0% | 6 |
| dl.BetterWalls 1.0 | 8.5 | 4.3% | 0 |
| squidM.TentalceMeleeNano 1.1 | 8.6 | 4.2% | 0 |
| sample.MyFirstRobot 1.0 | 9.9 | 3.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.7 | 94.3 | 29 / 35 | 7113 |
| 2 | 1 | 72.5 | 90.5 | 26 / 35 | 6832 |
| 3 | 1 | 73.7 | 95.2 | 29 / 35 | 6947 |
| 4 | 1 | 73.3 | 94.0 | 26 / 35 | 7112 |
| 5 | 1 | 74.6 | 97.8 | 33 / 35 | 7410 |
| 6 | 1 | 74.4 | 96.2 | 29 / 35 | 7308 |
| 7 | 1 | 73.0 | 94.6 | 26 / 35 | 6867 |
| 8 | 1 | 73.9 | 95.2 | 29 / 35 | 7201 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| bzdp.Pansy 2.1 | 57 | 96% |
| bvh.micro.Freya 0.3 | 55 | 91% |
| alpha.RainingFire 1.0 | 47 | 96% |
| bvh.mini.Fenrir 0.39 | 34 | 88% |
| mz.Cork 0.1 | 28 | 93% |
| m3thos.Eva02 0.7.1 | 22 | 91% |
| sample.MyFirstRobot 1.0 | 1 | 100% |

Hadur died in 53 of 280 rounds, at a mean tick of 821. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| alpha.RainingFire 1.0 | 15 | 28% | 60 |
| m3thos.Eva02 0.7.1 | 12 | 23% | 45 |
| bvh.micro.Freya 0.3 | 7 | 13% | 45 |
| mz.Cork 0.1 | 7 | 13% | 37 |
| bzdp.Pansy 2.1 | 6 | 11% | 61 |
| bvh.mini.Fenrir 0.39 | 6 | 11% | 20 |
| dl.BetterWalls 1.0 | 0 | 0% | 5 |
| sample.MyFirstRobot 1.0 | 0 | 0% | 4 |
| squidM.TentalceMeleeNano 1.1 | 0 | 0% | 1 |

Posture (Hadur's M records, 265 rounds): 189511 melee ticks, 51035 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 48 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 48 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 60561 sent, 54599 reached their opponent, 11750 virtual hits (21.5% of those reached).

## Melee bench: F37

hadur117.Hadur 3.27.1bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 394 over 8 battles (49.3 per battle, most in one battle 52). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.7 | 90.1 | 221 / 280 | 1.89 | 20.3% | 50947 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bb | 1.0 | 20.3% | 221 |
| com.syncleus.robocode.Dreadnaught 0.1 | 2.5 | 10.6% | 9 |
| agrach.Dalek 1.0 | 4.0 | 9.6% | 15 |
| germ.TheMind .2 | 4.5 | 9.6% | 7 |
| EBBU.Sim2 1.02 | 5.0 | 9.4% | 2 |
| mn.nano.perceptual.Impact 1.3.0 | 5.9 | 8.8% | 6 |
| lmk.ACPFinal 0.1 | 6.8 | 8.7% | 10 |
| stelo.UntouchableNano 1.3 | 6.9 | 8.7% | 6 |
| mb.Beast 0.1 | 8.6 | 7.8% | 1 |
| skm.Ryubot 1.0 | 9.9 | 6.5% | 3 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.2 | 94.0 | 30 / 35 | 6907 |
| 2 | 1 | 68.0 | 87.6 | 22 / 35 | 5924 |
| 3 | 1 | 68.7 | 87.9 | 26 / 35 | 6013 |
| 4 | 1 | 69.0 | 89.2 | 27 / 35 | 5971 |
| 5 | 1 | 70.2 | 91.7 | 29 / 35 | 6405 |
| 6 | 1 | 69.1 | 87.9 | 28 / 35 | 6159 |
| 7 | 1 | 69.7 | 87.9 | 28 / 35 | 6588 |
| 8 | 1 | 71.5 | 94.3 | 31 / 35 | 6980 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| agrach.Dalek 1.0 | 42 | 98% |
| germ.TheMind .2 | 41 | 98% |
| stelo.UntouchableNano 1.3 | 36 | 97% |
| com.syncleus.robocode.Dreadnaught 0.1 | 28 | 96% |
| EBBU.Sim2 1.02 | 28 | 93% |
| lmk.ACPFinal 0.1 | 22 | 91% |
| mb.Beast 0.1 | 20 | 100% |
| skm.Ryubot 1.0 | 9 | 100% |
| mn.nano.perceptual.Impact 1.3.0 | 5 | 60% |

Hadur died in 59 of 280 rounds, at a mean tick of 411. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| mn.nano.perceptual.Impact 1.3.0 | 15 | 25% | 24 |
| lmk.ACPFinal 0.1 | 13 | 22% | 37 |
| com.syncleus.robocode.Dreadnaught 0.1 | 8 | 14% | 44 |
| stelo.UntouchableNano 1.3 | 7 | 12% | 35 |
| germ.TheMind .2 | 5 | 8% | 33 |
| EBBU.Sim2 1.02 | 5 | 8% | 27 |
| agrach.Dalek 1.0 | 4 | 7% | 56 |
| mb.Beast 0.1 | 2 | 3% | 18 |
| skm.Ryubot 1.0 | 0 | 0% | 2 |

Posture (Hadur's M records, 265 rounds): 124564 melee ticks, 30124 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 48 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 48 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 39813 sent, 33999 reached their opponent, 9788 virtual hits (28.8% of those reached).

## Melee bench: F38

hadur117.Hadur 3.27.1bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 337 over 8 battles (42.1 per battle, most in one battle 51). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.7 | 90.2 | 175 / 280 | 1.88 | 20.2% | 47504 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bb | 1.0 | 20.2% | 175 |
| justin.Mallais 14.0 | 2.0 | 15.8% | 65 |
| bvh.mini.Freya 0.55 | 3.0 | 12.3% | 10 |
| bts.mega.Gnarly 1.4 | 4.3 | 11.0% | 17 |
| cs.Wren 1.0 | 5.0 | 10.3% | 5 |
| kdf.KoulDestroyer 1.0 | 5.9 | 9.2% | 6 |
| kawigi.spare.SpareParts 0.7.6nosnd | 7.4 | 6.6% | 2 |
| davidalves.net.DuelistNanoMelee 1.01 | 7.5 | 7.2% | 0 |
| matt.UnderDark3 2.4.34 | 9.1 | 4.1% | 0 |
| bzdp.BoxCar 2.0 | 9.9 | 3.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.0 | 94.6 | 25 / 35 | 6218 |
| 2 | 1 | 70.6 | 88.6 | 25 / 35 | 5954 |
| 3 | 1 | 70.5 | 88.9 | 21 / 35 | 6111 |
| 4 | 1 | 70.5 | 89.2 | 21 / 35 | 5688 |
| 5 | 1 | 69.9 | 90.5 | 17 / 35 | 5586 |
| 6 | 1 | 70.5 | 87.3 | 20 / 35 | 6306 |
| 7 | 1 | 71.1 | 92.4 | 22 / 35 | 6006 |
| 8 | 1 | 70.5 | 90.5 | 24 / 35 | 5635 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| justin.Mallais 14.0 | 109 | 73% |
| bts.mega.Gnarly 1.4 | 46 | 78% |
| bvh.mini.Freya 0.55 | 35 | 86% |
| kdf.KoulDestroyer 1.0 | 14 | 86% |
| cs.Wren 1.0 | 13 | 92% |
| kawigi.spare.SpareParts 0.7.6nosnd | 6 | 83% |

Hadur died in 105 of 280 rounds, at a mean tick of 777. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| justin.Mallais 14.0 | 48 | 46% | 136 |
| bts.mega.Gnarly 1.4 | 19 | 18% | 50 |
| bvh.mini.Freya 0.55 | 15 | 14% | 29 |
| kdf.KoulDestroyer 1.0 | 11 | 10% | 24 |
| cs.Wren 1.0 | 7 | 7% | 26 |
| kawigi.spare.SpareParts 0.7.6nosnd | 3 | 3% | 8 |
| matt.UnderDark3 2.4.34 | 1 | 1% | 2 |
| bzdp.BoxCar 2.0 | 1 | 1% | 1 |
| davidalves.net.DuelistNanoMelee 1.01 | 0 | 0% | 3 |

Posture (Hadur's M records, 266 rounds): 180456 melee ticks, 58534 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 56 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 56 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 55992 sent, 49479 reached their opponent, 9780 virtual hits (19.8% of those reached).

## Melee bench: F39

hadur117.Hadur 3.27.1bb against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 304 over 8 battles (38.0 per battle, most in one battle 67). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.6 | 93.9 | 220 / 280 | 1.49 | 24.2% | 53292 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bb | 1.0 | 24.2% | 220 |
| bvh.fry.Freya 0.82 | 2.0 | 15.9% | 18 |
| az.Ololobot 0.2.4 | 3.0 | 14.2% | 39 |
| winamp32.micro.MicroMacro 1.0 | 4.1 | 9.3% | 0 |
| gimp.GimpBot 0.1 | 4.9 | 8.8% | 1 |
| apollokidd.ApolloKidd 0.9 | 6.3 | 8.2% | 0 |
| stelo.SoRobotNanoMelee 1.2 | 7.3 | 7.2% | 2 |
| whitesquare.robots.SkynetAdvanced 1.1 | 8.0 | 6.4% | 0 |
| dcs.Eater_of_Worlds 1.1.3-A | 8.5 | 5.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.9 | 96.4 | 26 / 35 | 6753 |
| 2 | 1 | 73.7 | 97.9 | 30 / 35 | 6989 |
| 3 | 1 | 72.6 | 96.1 | 29 / 35 | 6424 |
| 4 | 1 | 72.9 | 93.6 | 27 / 35 | 6939 |
| 5 | 1 | 72.3 | 91.4 | 27 / 35 | 6618 |
| 6 | 1 | 71.8 | 91.8 | 27 / 35 | 6319 |
| 7 | 1 | 71.1 | 88.6 | 25 / 35 | 6233 |
| 8 | 1 | 73.2 | 95.7 | 29 / 35 | 7017 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| az.Ololobot 0.2.4 | 115 | 83% |
| bvh.fry.Freya 0.82 | 113 | 89% |
| winamp32.micro.MicroMacro 1.0 | 14 | 100% |
| gimp.GimpBot 0.1 | 8 | 100% |
| apollokidd.ApolloKidd 0.9 | 2 | 100% |

Hadur died in 61 of 280 rounds, at a mean tick of 1029. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| az.Ololobot 0.2.4 | 31 | 51% | 139 |
| bvh.fry.Freya 0.82 | 22 | 36% | 92 |
| winamp32.micro.MicroMacro 1.0 | 4 | 7% | 22 |
| gimp.GimpBot 0.1 | 2 | 3% | 14 |
| whitesquare.robots.SkynetAdvanced 1.1 | 2 | 3% | 6 |
| apollokidd.ApolloKidd 0.9 | 0 | 0% | 4 |
| dcs.Eater_of_Worlds 1.1.3-A | 0 | 0% | 1 |

Posture (Hadur's M records, 264 rounds): 194596 melee ticks, 117862 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 57 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 57 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 55236 sent, 49761 reached their opponent, 9596 virtual hits (19.3% of those reached).

## Melee bench: F40

hadur117.Hadur 3.27.1bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 359 over 8 battles (44.9 per battle, most in one battle 53). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.6 | 92.9 | 218 / 280 | 1.64 | 21.8% | 51379 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bb | 1.0 | 21.8% | 218 |
| kawigi.mini.Coriantumr 1.1 | 2.0 | 13.7% | 19 |
| kano.gamma.KanoGamma 1.8 | 3.1 | 12.8% | 19 |
| Polkwane.SmashMelee 1.0 | 4.5 | 10.2% | 4 |
| mz.AntiGrav 1.0 | 4.6 | 10.7% | 9 |
| stelo.Randomness 1.0 | 6.1 | 9.2% | 7 |
| alpha.BlackIce 1.0 | 6.6 | 8.8% | 2 |
| amk.superstrike.SuperStrike 0.3 | 8.0 | 6.4% | 2 |
| testantiswapgun.AntiSwap 1.0 | 9.1 | 3.7% | 0 |
| sample.Corners 1.0 | 9.9 | 2.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.5 | 94.9 | 29 / 35 | 6810 |
| 2 | 1 | 74.3 | 96.8 | 31 / 35 | 6774 |
| 3 | 1 | 72.2 | 92.1 | 24 / 35 | 6375 |
| 4 | 1 | 70.9 | 88.9 | 23 / 35 | 6077 |
| 5 | 1 | 72.8 | 92.4 | 29 / 35 | 6546 |
| 6 | 1 | 73.5 | 95.9 | 29 / 35 | 6752 |
| 7 | 1 | 71.7 | 90.2 | 26 / 35 | 6014 |
| 8 | 1 | 71.8 | 91.7 | 27 / 35 | 6031 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kawigi.mini.Coriantumr 1.1 | 82 | 95% |
| kano.gamma.KanoGamma 1.8 | 60 | 88% |
| mz.AntiGrav 1.0 | 29 | 97% |
| Polkwane.SmashMelee 1.0 | 28 | 96% |
| stelo.Randomness 1.0 | 24 | 92% |
| alpha.BlackIce 1.0 | 9 | 89% |
| amk.superstrike.SuperStrike 0.3 | 2 | 50% |

Hadur died in 62 of 280 rounds, at a mean tick of 808. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kano.gamma.KanoGamma 1.8 | 17 | 27% | 83 |
| kawigi.mini.Coriantumr 1.1 | 14 | 23% | 77 |
| mz.AntiGrav 1.0 | 8 | 13% | 28 |
| stelo.Randomness 1.0 | 7 | 11% | 35 |
| Polkwane.SmashMelee 1.0 | 6 | 10% | 25 |
| alpha.BlackIce 1.0 | 5 | 8% | 14 |
| amk.superstrike.SuperStrike 0.3 | 4 | 6% | 8 |
| testantiswapgun.AntiSwap 1.0 | 1 | 2% | 4 |
| sample.Corners 1.0 | 0 | 0% | 4 |

Posture (Hadur's M records, 266 rounds): 193862 melee ticks, 59683 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 135 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 135 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 1.

Targeting waves (266 rounds): 60572 sent, 54262 reached their opponent, 11263 virtual hits (20.8% of those reached).

## Melee bench: F41

hadur117.Hadur 3.27.1bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 232 over 8 battles (29.0 per battle, most in one battle 34). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.0 | 91.8 | 181 / 280 | 1.74 | 20.3% | 43582 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bb | 1.0 | 20.3% | 181 |
| eem.EvBotNG v12.8 | 2.1 | 15.6% | 67 |
| ary.Swarm 1.1 | 3.1 | 12.8% | 7 |
| lessonz.robocode.Oz 0.5.0 | 3.8 | 12.5% | 19 |
| simonton.nano.MeleeSeed 1.8 | 5.1 | 10.1% | 5 |
| shrub.Silver v048 | 5.9 | 8.9% | 2 |
| zyx.nano.Ant 1.1 | 7.0 | 7.3% | 0 |
| stelo.Mirror 1.1 | 8.5 | 5.2% | 0 |
| jsal.Jsalbot 1.0 | 8.5 | 5.1% | 0 |
| acogdev.alpha 0.2 | 10.0 | 2.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.2 | 87.6 | 21 / 35 | 5276 |
| 2 | 1 | 70.8 | 91.1 | 21 / 35 | 5432 |
| 3 | 1 | 70.9 | 92.4 | 24 / 35 | 5377 |
| 4 | 1 | 70.6 | 92.4 | 20 / 35 | 5271 |
| 5 | 1 | 71.4 | 93.0 | 20 / 35 | 5721 |
| 6 | 1 | 71.9 | 94.0 | 25 / 35 | 5805 |
| 7 | 1 | 71.5 | 92.4 | 27 / 35 | 5279 |
| 8 | 1 | 71.0 | 91.7 | 23 / 35 | 5421 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.EvBotNG v12.8 | 123 | 71% |
| lessonz.robocode.Oz 0.5.0 | 45 | 89% |
| ary.Swarm 1.1 | 39 | 92% |
| simonton.nano.MeleeSeed 1.8 | 16 | 100% |
| shrub.Silver v048 | 4 | 50% |

Hadur died in 99 of 280 rounds, at a mean tick of 952. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.EvBotNG v12.8 | 55 | 56% | 147 |
| lessonz.robocode.Oz 0.5.0 | 18 | 18% | 41 |
| ary.Swarm 1.1 | 15 | 15% | 49 |
| simonton.nano.MeleeSeed 1.8 | 7 | 7% | 24 |
| shrub.Silver v048 | 3 | 3% | 9 |
| zyx.nano.Ant 1.1 | 1 | 1% | 3 |
| jsal.Jsalbot 1.0 | 0 | 0% | 5 |
| acogdev.alpha 0.2 | 0 | 0% | 1 |

Posture (Hadur's M records, 267 rounds): 201656 melee ticks, 106850 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 70 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 70 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 62050 sent, 55772 reached their opponent, 8809 virtual hits (15.8% of those reached).

## Melee bench: F42

hadur117.Hadur 3.27.1bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 391 over 8 battles (48.9 per battle, most in one battle 58). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.2 | 95.5 | 230 / 280 | 1.40 | 22.5% | 58286 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bb | 1.0 | 22.5% | 230 |
| wompi.Wallaby 5.1 | 2.0 | 14.7% | 25 |
| maribo.mini.MiniQuester 0.1 | 3.4 | 12.6% | 8 |
| ara.Shera 0.88 | 3.6 | 12.5% | 14 |
| amz.NanoClone 1.41 | 5.0 | 9.0% | 2 |
| dsw.StaticD 1.0 | 6.5 | 6.7% | 2 |
| maribo.IotaCT 1.1 | 7.0 | 6.5% | 1 |
| stelo.MirrorMicro 1.0 | 8.0 | 5.6% | 0 |
| mme.NikeEnhanced 2.0 | 8.5 | 5.5% | 0 |
| de.simpleworks.robocode.bots.swiBot 1.1 | 10.0 | 4.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.8 | 94.6 | 30 / 35 | 6958 |
| 2 | 1 | 73.2 | 95.9 | 28 / 35 | 7306 |
| 3 | 1 | 71.8 | 92.7 | 26 / 35 | 6667 |
| 4 | 1 | 73.7 | 96.5 | 30 / 35 | 7356 |
| 5 | 1 | 74.4 | 98.7 | 32 / 35 | 7741 |
| 6 | 1 | 73.0 | 94.6 | 26 / 35 | 7411 |
| 7 | 1 | 72.9 | 94.3 | 27 / 35 | 7150 |
| 8 | 1 | 74.0 | 96.8 | 31 / 35 | 7697 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| wompi.Wallaby 5.1 | 134 | 95% |
| maribo.mini.MiniQuester 0.1 | 64 | 92% |
| ara.Shera 0.88 | 34 | 91% |
| dsw.StaticD 1.0 | 5 | 100% |
| amz.NanoClone 1.41 | 4 | 100% |
| maribo.IotaCT 1.1 | 2 | 100% |
| stelo.MirrorMicro 1.0 | 2 | 100% |

Hadur died in 52 of 280 rounds, at a mean tick of 961. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| wompi.Wallaby 5.1 | 20 | 38% | 126 |
| ara.Shera 0.88 | 19 | 37% | 56 |
| maribo.mini.MiniQuester 0.1 | 7 | 13% | 65 |
| amz.NanoClone 1.41 | 3 | 6% | 7 |
| maribo.IotaCT 1.1 | 1 | 2% | 9 |
| dsw.StaticD 1.0 | 0 | 0% | 11 |
| stelo.MirrorMicro 1.0 | 0 | 0% | 3 |
| de.simpleworks.robocode.bots.swiBot 1.1 | 0 | 0% | 2 |
| mme.NikeEnhanced 2.0 | 0 | 0% | 1 |
2 death(s) with no robot to name.

Posture (Hadur's M records, 266 rounds): 202968 melee ticks, 66587 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 47 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 47 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 61780 sent, 55679 reached their opponent, 12212 virtual hits (21.9% of those reached).

## Melee bench: F43

hadur117.Hadur 3.27.1bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 282 over 8 battles (35.3 per battle, most in one battle 42). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.2 | 85.4 | 87 / 280 | 2.31 | 18.2% | 42527 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| jk.melee.Neuromancer 7.12 | 1.1 | 19.7% | 155 |
| hadur117.Hadur 3.27.1bb | 1.9 | 18.2% | 87 |
| brainfade.melee.Dusk 0.44 | 3.5 | 12.1% | 28 |
| dummy.micro.Sparrow 2.5 | 3.6 | 11.7% | 5 |
| wcsv.melee.EngineerMelee 0.1 | 4.9 | 10.2% | 3 |
| Krabb.akim2.Akim2 1.1b | 6.0 | 9.0% | 1 |
| mz.NanoGod 2.02 | 7.4 | 7.4% | 1 |
| jab.DiamondStealer 5 | 7.6 | 7.7% | 0 |
| cvt.Firsty 1.0 | 9.0 | 3.8% | 0 |
| sample.SittingDuck 1.0 | 10.0 | 0.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 69.2 | 85.7 | 15 / 35 | 5026 |
| 2 | 2 | 68.7 | 83.5 | 10 / 35 | 5249 |
| 3 | 2 | 68.9 | 86.3 | 8 / 35 | 5161 |
| 4 | 2 | 69.4 | 86.7 | 13 / 35 | 5116 |
| 5 | 2 | 68.8 | 84.1 | 7 / 35 | 5543 |
| 6 | 2 | 69.0 | 84.1 | 10 / 35 | 5320 |
| 7 | 1 | 71.2 | 90.5 | 15 / 35 | 5760 |
| 8 | 2 | 68.5 | 82.5 | 9 / 35 | 5352 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| jk.melee.Neuromancer 7.12 | 123 | 34% |
| brainfade.melee.Dusk 0.44 | 37 | 68% |
| dummy.micro.Sparrow 2.5 | 17 | 88% |
| wcsv.melee.EngineerMelee 0.1 | 5 | 60% |
| Krabb.akim2.Akim2 1.1b | 2 | 100% |

Hadur died in 193 of 280 rounds, at a mean tick of 1594. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| jk.melee.Neuromancer 7.12 | 127 | 66% | 176 |
| brainfade.melee.Dusk 0.44 | 30 | 16% | 49 |
| dummy.micro.Sparrow 2.5 | 16 | 8% | 29 |
| wcsv.melee.EngineerMelee 0.1 | 9 | 5% | 12 |
| mz.NanoGod 2.02 | 6 | 3% | 7 |
| jab.DiamondStealer 5 | 3 | 2% | 4 |
| Krabb.akim2.Akim2 1.1b | 2 | 1% | 3 |

Posture (Hadur's M records, 267 rounds): 210213 melee ticks, 216548 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 33 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 33 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 61908 sent, 55485 reached their opponent, 9254 virtual hits (16.7% of those reached).

## Melee bench: F44

hadur117.Hadur 3.27.1bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 387 over 8 battles (48.4 per battle, most in one battle 58). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.7 | 95.9 | 236 / 280 | 1.37 | 23.0% | 57881 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bb | 1.0 | 23.0% | 236 |
| stelo.Liblix 0.3.1 | 2.4 | 14.7% | 32 |
| tzu.TheArtOfWar 1.2 | 2.6 | 14.0% | 10 |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 4.0 | 9.6% | 2 |
| disan.Chair 2.2.0 | 6.0 | 7.5% | 0 |
| wompi.Quokka 1.6 | 6.1 | 7.6% | 0 |
| jwirde.Gort 2.0 | 6.9 | 7.1% | 1 |
| stf.PanzerGeneral 0.1 | 7.0 | 7.2% | 0 |
| sample.Crazy 1.0 | 9.4 | 5.0% | 1 |
| amk.jointstrike.JointStrike 0.2 | 9.6 | 4.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.9 | 92.7 | 26 / 35 | 6938 |
| 2 | 1 | 74.1 | 96.8 | 32 / 35 | 7624 |
| 3 | 1 | 74.0 | 97.1 | 30 / 35 | 7365 |
| 4 | 1 | 73.6 | 96.2 | 29 / 35 | 7101 |
| 5 | 1 | 74.0 | 97.5 | 32 / 35 | 7354 |
| 6 | 1 | 73.6 | 95.2 | 27 / 35 | 7171 |
| 7 | 1 | 73.9 | 97.5 | 29 / 35 | 7210 |
| 8 | 1 | 73.4 | 94.3 | 31 / 35 | 7118 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| stelo.Liblix 0.3.1 | 118 | 89% |
| tzu.TheArtOfWar 1.2 | 100 | 98% |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 17 | 100% |
| stf.PanzerGeneral 0.1 | 6 | 100% |
| disan.Chair 2.2.0 | 5 | 100% |
| wompi.Quokka 1.6 | 2 | 100% |
| jwirde.Gort 2.0 | 2 | 100% |
| sample.Crazy 1.0 | 1 | 0% |

Hadur died in 46 of 280 rounds, at a mean tick of 926. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| stelo.Liblix 0.3.1 | 23 | 50% | 139 |
| tzu.TheArtOfWar 1.2 | 9 | 20% | 84 |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 7 | 15% | 23 |
| stf.PanzerGeneral 0.1 | 1 | 2% | 11 |
| disan.Chair 2.2.0 | 1 | 2% | 9 |
| jwirde.Gort 2.0 | 1 | 2% | 5 |
| amk.jointstrike.JointStrike 0.2 | 1 | 2% | 3 |
| sample.Crazy 1.0 | 1 | 2% | 0 |
| wompi.Quokka 1.6 | 0 | 0% | 5 |
2 death(s) with no robot to name.

Posture (Hadur's M records, 264 rounds): 198739 melee ticks, 71256 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 33 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 33 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 64218 sent, 58284 reached their opponent, 11820 virtual hits (20.3% of those reached).

## Melee bench: F45

hadur117.Hadur 3.27.1bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 362 over 8 battles (45.3 per battle, most in one battle 53). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.5 | 93.4 | 193 / 280 | 1.60 | 22.1% | 54454 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bb | 1.0 | 22.1% | 193 |
| jje.BagPuss 1.2 | 2.3 | 12.4% | 9 |
| eem.IWillFireNoBullet v2.8 | 3.3 | 11.0% | 64 |
| myl.nano.Graviton 1.10 | 4.0 | 10.7% | 4 |
| sul.Lunar 1.1 | 4.9 | 10.0% | 3 |
| hvilela.HVilela 0.9 | 6.3 | 8.9% | 0 |
| pez.mini.ChironexFleckeri 0.5 | 6.9 | 8.4% | 3 |
| fm.claire 1.7 | 7.5 | 7.9% | 1 |
| wit.Deep7 2.0 | 9.0 | 4.9% | 3 |
| abud.ThirdRobo 1.0 | 10.0 | 3.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.7 | 93.3 | 26 / 35 | 6839 |
| 2 | 1 | 72.7 | 93.7 | 26 / 35 | 6999 |
| 3 | 1 | 73.2 | 94.9 | 27 / 35 | 7184 |
| 4 | 1 | 71.8 | 92.4 | 21 / 35 | 6513 |
| 5 | 1 | 73.3 | 94.9 | 26 / 35 | 6995 |
| 6 | 1 | 73.5 | 96.5 | 27 / 35 | 6806 |
| 7 | 1 | 69.8 | 87.6 | 14 / 35 | 6297 |
| 8 | 1 | 72.8 | 93.7 | 26 / 35 | 6821 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.IWillFireNoBullet v2.8 | 95 | 62% |
| jje.BagPuss 1.2 | 53 | 89% |
| myl.nano.Graviton 1.10 | 31 | 97% |
| sul.Lunar 1.1 | 29 | 97% |
| pez.mini.ChironexFleckeri 0.5 | 18 | 94% |
| fm.claire 1.7 | 7 | 100% |
| hvilela.HVilela 0.9 | 4 | 100% |
| wit.Deep7 2.0 | 1 | 100% |

Hadur died in 88 of 280 rounds, at a mean tick of 1472. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.IWillFireNoBullet v2.8 | 38 | 43% | 0 |
| jje.BagPuss 1.2 | 16 | 18% | 94 |
| sul.Lunar 1.1 | 9 | 10% | 61 |
| myl.nano.Graviton 1.10 | 9 | 10% | 45 |
| pez.mini.ChironexFleckeri 0.5 | 6 | 7% | 32 |
| hvilela.HVilela 0.9 | 5 | 6% | 19 |
| fm.claire 1.7 | 3 | 3% | 14 |
| wit.Deep7 2.0 | 2 | 2% | 9 |
| abud.ThirdRobo 1.0 | 0 | 0% | 6 |

Posture (Hadur's M records, 267 rounds): 235366 melee ticks, 111262 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 773 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 270 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 1.

Targeting waves (267 rounds): 71669 sent, 65540 reached their opponent, 10468 virtual hits (16.0% of those reached).

## Melee bench: F46

hadur117.Hadur 3.27.1bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 269 over 8 battles (33.6 per battle, most in one battle 40). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.3 | 89.0 | 142 / 280 | 1.99 | 18.8% | 41564 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bb | 1.0 | 18.8% | 142 |
| kc.mini.Mirage 0.2 | 2.3 | 16.4% | 58 |
| rsalesc.melee.Medina 0.4.5 | 2.8 | 15.8% | 74 |
| mz.MicroSheep 1.0 | 4.0 | 10.5% | 1 |
| cx.Princess 1.0 | 5.4 | 8.9% | 3 |
| sadoner.killer 0.2 | 5.6 | 8.7% | 0 |
| arthord.NanoSatanMelee Beta | 7.0 | 7.4% | 1 |
| jeremyreeder.collective.Prophet 5 | 8.3 | 5.7% | 1 |
| kurios.DOSexe .9a | 8.8 | 5.1% | 0 |
| mbro.Detektor3 0.1.1 | 10.0 | 2.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.6 | 89.8 | 18 / 35 | 5220 |
| 2 | 1 | 69.1 | 87.0 | 18 / 35 | 5155 |
| 3 | 1 | 70.0 | 91.7 | 18 / 35 | 5317 |
| 4 | 1 | 67.9 | 86.0 | 16 / 35 | 4770 |
| 5 | 1 | 70.1 | 90.5 | 21 / 35 | 5523 |
| 6 | 1 | 68.9 | 89.2 | 16 / 35 | 5194 |
| 7 | 1 | 68.2 | 86.7 | 15 / 35 | 4901 |
| 8 | 1 | 70.2 | 91.1 | 20 / 35 | 5484 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kc.mini.Mirage 0.2 | 103 | 76% |
| rsalesc.melee.Medina 0.4.5 | 67 | 63% |
| mz.MicroSheep 1.0 | 11 | 100% |
| cx.Princess 1.0 | 10 | 90% |
| arthord.NanoSatanMelee Beta | 2 | 50% |
| jeremyreeder.collective.Prophet 5 | 1 | 0% |
| sadoner.killer 0.2 | 1 | 100% |

Hadur died in 138 of 280 rounds, at a mean tick of 1004. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kc.mini.Mirage 0.2 | 58 | 42% | 123 |
| rsalesc.melee.Medina 0.4.5 | 49 | 36% | 98 |
| sadoner.killer 0.2 | 9 | 7% | 15 |
| mz.MicroSheep 1.0 | 8 | 6% | 18 |
| arthord.NanoSatanMelee Beta | 7 | 5% | 13 |
| cx.Princess 1.0 | 4 | 3% | 10 |
| jeremyreeder.collective.Prophet 5 | 3 | 2% | 3 |

Posture (Hadur's M records, 266 rounds): 202401 melee ticks, 110125 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 74 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 74 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 56149 sent, 49835 reached their opponent, 7673 virtual hits (15.4% of those reached).

