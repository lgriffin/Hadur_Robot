# Bench suite: melee-census-317.txt

## Melee bench: F01

hadur117.Hadur 3.25.1aa against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 220 over 6 battles (36.7 per battle, most in one battle 45). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.7 | 90.1 | 120 / 210 | 1.90 | 19.2% | 33270 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1aa | 1.2 | 19.2% | 120 |
| voidious.Diamond 1.8.28 | 1.8 | 18.2% | 75 |
| sgp.JollyNinja 3.53 | 3.8 | 11.2% | 6 |
| simonton.nano.WeekendObsession_Melee 1.0 | 4.5 | 10.7% | 2 |
| lorneswork.Predator 1.0 | 4.8 | 10.5% | 3 |
| mz.MicroGodMelee 1 | 5.0 | 10.3% | 4 |
| adt.Ar2 1.0 | 6.8 | 7.6% | 1 |
| kawigi.sbf.FloodSonnet 0.9 | 8.2 | 5.3% | 0 |
| skm.butterfly 1.0 | 8.8 | 4.5% | 0 |
| mym.EdgeStalker 1.0 | 10.0 | 2.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.8 | 86.7 | 20 / 35 | 5434 |
| 2 | 2 | 69.0 | 90.5 | 19 / 35 | 5014 |
| 3 | 1 | 69.9 | 90.8 | 21 / 35 | 5685 |
| 4 | 1 | 69.7 | 89.5 | 19 / 35 | 5763 |
| 5 | 1 | 70.9 | 93.3 | 21 / 35 | 5806 |
| 6 | 1 | 69.7 | 89.5 | 20 / 35 | 5568 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| voidious.Diamond 1.8.28 | 135 | 64% |
| sgp.JollyNinja 3.53 | 18 | 78% |
| mz.MicroGodMelee 1 | 9 | 89% |
| simonton.nano.WeekendObsession_Melee 1.0 | 9 | 100% |
| lorneswork.Predator 1.0 | 4 | 50% |
| adt.Ar2 1.0 | 1 | 100% |

Hadur died in 92 of 210 rounds, at a mean tick of 1389. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| voidious.Diamond 1.8.28 | 55 | 60% | 144 |
| sgp.JollyNinja 3.53 | 11 | 12% | 18 |
| lorneswork.Predator 1.0 | 11 | 12% | 16 |
| simonton.nano.WeekendObsession_Melee 1.0 | 7 | 8% | 13 |
| mz.MicroGodMelee 1 | 3 | 3% | 11 |
| kawigi.sbf.FloodSonnet 0.9 | 2 | 2% | 4 |
| adt.Ar2 1.0 | 1 | 1% | 2 |
| skm.butterfly 1.0 | 1 | 1% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 199 rounds): 133279 melee ticks, 263056 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 52 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (199 rounds): longest scan gap while four or more were alive 52 ticks (199 rounds over 8); rounds whose longest gap at any count was over 8: 199; robots dropped as dead without a death event: 0.

Targeting waves (199 rounds): 42502 sent, 37439 reached their opponent, 6915 virtual hits (18.5% of those reached).

## Melee bench: F02

hadur117.Hadur 3.25.1aa against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 300 over 6 battles (50.0 per battle, most in one battle 60). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.2 | 86.9 | 128 / 210 | 2.18 | 19.3% | 31287 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1aa | 1.0 | 19.3% | 128 |
| pulsar.PulsarMax 0.8.9 | 2.5 | 13.1% | 29 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 2.5 | 13.7% | 27 |
| lrem.micro.SpikeSoldier 0.4 | 4.0 | 11.2% | 0 |
| com.cohesiva.robocode.ManOwaR 1.0 | 5.0 | 10.1% | 9 |
| sch.Simone 0.3d | 6.5 | 8.1% | 4 |
| fnc.bandit.Bandit 5.2.0 | 7.0 | 7.8% | 2 |
| Noran.BitchingElk 0.054 | 7.5 | 7.6% | 9 |
| stelo.PatternRobot 1.0 | 9.3 | 5.2% | 2 |
| fullsail.SweetTea 1.1 | 9.7 | 3.9% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.9 | 87.0 | 21 / 35 | 5673 |
| 2 | 1 | 70.9 | 92.4 | 24 / 35 | 5342 |
| 3 | 1 | 68.8 | 84.1 | 20 / 35 | 5404 |
| 4 | 1 | 68.3 | 85.4 | 22 / 35 | 4826 |
| 5 | 1 | 68.1 | 84.1 | 19 / 35 | 5092 |
| 6 | 1 | 68.9 | 88.3 | 22 / 35 | 4950 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rsalesc.roborio.RoborioPorradeiro 1.1b | 49 | 82% |
| pulsar.PulsarMax 0.8.9 | 46 | 76% |
| com.cohesiva.robocode.ManOwaR 1.0 | 20 | 85% |
| sch.Simone 0.3d | 11 | 82% |
| lrem.micro.SpikeSoldier 0.4 | 10 | 100% |
| Noran.BitchingElk 0.054 | 9 | 78% |
| stelo.PatternRobot 1.0 | 5 | 100% |
| fnc.bandit.Bandit 5.2.0 | 4 | 100% |
| fullsail.SweetTea 1.1 | 1 | 100% |

Hadur died in 83 of 210 rounds, at a mean tick of 882. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pulsar.PulsarMax 0.8.9 | 20 | 24% | 58 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 17 | 20% | 57 |
| lrem.micro.SpikeSoldier 0.4 | 13 | 16% | 17 |
| com.cohesiva.robocode.ManOwaR 1.0 | 12 | 14% | 28 |
| sch.Simone 0.3d | 7 | 8% | 22 |
| fnc.bandit.Bandit 5.2.0 | 5 | 6% | 10 |
| Noran.BitchingElk 0.054 | 4 | 5% | 9 |
| stelo.PatternRobot 1.0 | 3 | 4% | 7 |
| fullsail.SweetTea 1.1 | 1 | 1% | 2 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 198 rounds): 159257 melee ticks, 53159 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 41 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (198 rounds): longest scan gap while four or more were alive 41 ticks (198 rounds over 8); rounds whose longest gap at any count was over 8: 198; robots dropped as dead without a death event: 0.

Targeting waves (198 rounds): 55589 sent, 50766 reached their opponent, 8473 virtual hits (16.7% of those reached).

## Melee bench: F03

hadur117.Hadur 3.25.1aa against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 170 over 6 battles (28.3 per battle, most in one battle 31). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.6 | 93.7 | 173 / 210 | 1.57 | 21.2% | 39610 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1aa | 1.0 | 21.2% | 173 |
| radnor.DoctorBob 1.42 | 2.0 | 13.8% | 13 |
| kawigi.nano.Lib 1.0 | 3.2 | 13.3% | 14 |
| vuen.Cake 2.51 | 3.8 | 11.8% | 10 |
| urdos.URDOS 1.3 | 5.0 | 9.1% | 0 |
| adt.Ar1 2.1 | 6.5 | 7.5% | 0 |
| oa.weak.FlyMk1 0.1 | 7.0 | 7.0% | 0 |
| ghent.ArthurPanzergon 1.0.0 | 7.7 | 6.4% | 0 |
| de.simpleworks.robocode.bots.swiBot 1.0 | 9.2 | 5.3% | 0 |
| bwbaugh.nano.Tirunculus 0.0.0a | 9.7 | 4.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.6 | 97.1 | 32 / 35 | 6605 |
| 2 | 1 | 69.0 | 86.7 | 21 / 35 | 6117 |
| 3 | 1 | 71.6 | 93.0 | 27 / 35 | 6575 |
| 4 | 1 | 72.5 | 97.1 | 32 / 35 | 6884 |
| 5 | 1 | 71.7 | 93.7 | 30 / 35 | 6559 |
| 6 | 1 | 72.4 | 94.3 | 31 / 35 | 6870 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| vuen.Cake 2.51 | 69 | 91% |
| radnor.DoctorBob 1.42 | 54 | 98% |
| kawigi.nano.Lib 1.0 | 46 | 96% |
| oa.weak.FlyMk1 0.1 | 10 | 100% |
| urdos.URDOS 1.3 | 3 | 100% |

Hadur died in 38 of 210 rounds, at a mean tick of 740. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| vuen.Cake 2.51 | 9 | 24% | 65 |
| radnor.DoctorBob 1.42 | 9 | 24% | 52 |
| kawigi.nano.Lib 1.0 | 7 | 18% | 49 |
| bwbaugh.nano.Tirunculus 0.0.0a | 5 | 13% | 6 |
| urdos.URDOS 1.3 | 4 | 11% | 7 |
| ghent.ArthurPanzergon 1.0.0 | 2 | 5% | 2 |
| oa.weak.FlyMk1 0.1 | 1 | 3% | 19 |
| adt.Ar1 2.1 | 1 | 3% | 3 |

Posture (Hadur's M records, 198 rounds): 125389 melee ticks, 45982 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 49 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (198 rounds): longest scan gap while four or more were alive 49 ticks (198 rounds over 8); rounds whose longest gap at any count was over 8: 198; robots dropped as dead without a death event: 0.

Targeting waves (198 rounds): 37031 sent, 32342 reached their opponent, 8085 virtual hits (25.0% of those reached).

## Melee bench: F04

hadur117.Hadur 3.25.1aa against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (hadur.bench.MeleeRunner x1), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 159 over 6 battles (26.5 per battle, most in one battle 32). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.5 | 87.6 | 56 / 210 | 2.11 | 18.6% | 36033 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 21.7% | 139 |
| hadur117.Hadur 3.25.1aa | 2.0 | 18.6% | 56 |
| apc.LeeroyJenkins2 1.0 | 3.0 | 13.1% | 8 |
| TNT.TNT 0.99.1 | 4.2 | 10.6% | 6 |
| josago.Jorgito 0.16 | 5.0 | 9.3% | 2 |
| css.Delitioner 0.11 | 5.8 | 8.1% | 0 |
| tj.zombie1n 1.0.1 | 7.5 | 6.0% | 0 |
| rampancy.Durandal 2.1d | 7.8 | 5.3% | 0 |
| spin.Bugstard 0.012b | 9.3 | 3.7% | 0 |
| sp.Nanos.Ember 1.1 | 9.3 | 3.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 70.4 | 90.5 | 11 / 35 | 6032 |
| 2 | 2 | 68.6 | 85.7 | 7 / 35 | 5792 |
| 3 | 2 | 70.0 | 88.3 | 9 / 35 | 6271 |
| 4 | 2 | 70.3 | 89.2 | 10 / 35 | 6206 |
| 5 | 2 | 68.1 | 83.5 | 7 / 35 | 5772 |
| 6 | 2 | 69.7 | 88.6 | 12 / 35 | 5960 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 135 | 27% |
| TNT.TNT 0.99.1 | 14 | 64% |
| apc.LeeroyJenkins2 1.0 | 12 | 83% |
| josago.Jorgito 0.16 | 2 | 50% |

Hadur died in 155 of 210 rounds, at a mean tick of 1874. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 108 | 70% | 143 |
| apc.LeeroyJenkins2 1.0 | 18 | 12% | 27 |
| TNT.TNT 0.99.1 | 13 | 8% | 22 |
| josago.Jorgito 0.16 | 8 | 5% | 8 |
| css.Delitioner 0.11 | 4 | 3% | 5 |
| tj.zombie1n 1.0.1 | 2 | 1% | 2 |
| rampancy.Durandal 2.1d | 1 | 1% | 2 |
| sp.Nanos.Ember 1.1 | 0 | 0% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 199 rounds): 188468 melee ticks, 233828 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 73 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (199 rounds): longest scan gap while four or more were alive 73 ticks (199 rounds over 8); rounds whose longest gap at any count was over 8: 199; robots dropped as dead without a death event: 0.

Targeting waves (199 rounds): 56370 sent, 51582 reached their opponent, 7290 virtual hits (14.1% of those reached).

## Melee bench: F05

hadur117.Hadur 3.25.1aa against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 149 over 6 battles (24.8 per battle, most in one battle 29). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 65.2 | 78.6 | 40 / 210 | 2.93 | 15.8% | 26114 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| cb.fire.Firestarter 2.0f | 1.2 | 18.1% | 107 |
| justin.DemonicRage 3.4 | 1.8 | 16.9% | 49 |
| hadur117.Hadur 3.25.1aa | 3.0 | 15.8% | 40 |
| wompi.Numbat 2.1 | 4.0 | 12.9% | 11 |
| ms.Ares 0.19 | 5.2 | 8.9% | 1 |
| axeBots.HataMoto 3.09 | 5.8 | 8.7% | 2 |
| supersample.SuperBoxBot 1.0 | 7.5 | 5.6% | 0 |
| davidalves.net.DuelistMicroMelee 1.4 | 7.5 | 5.3% | 0 |
| GarmBox.Oranges 1.0 | 9.0 | 4.2% | 0 |
| Queens_teamrobot.UltraRazor 1.0 | 10.0 | 3.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 3 | 66.6 | 81.3 | 10 / 35 | 4476 |
| 2 | 3 | 65.1 | 79.0 | 5 / 35 | 4257 |
| 3 | 3 | 65.6 | 79.7 | 6 / 35 | 4502 |
| 4 | 3 | 63.9 | 74.3 | 5 / 35 | 4296 |
| 5 | 3 | 65.3 | 78.4 | 8 / 35 | 4398 |
| 6 | 3 | 64.8 | 78.7 | 6 / 35 | 4185 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| justin.DemonicRage 3.4 | 41 | 46% |
| cb.fire.Firestarter 2.0f | 28 | 21% |
| wompi.Numbat 2.1 | 16 | 75% |
| ms.Ares 0.19 | 2 | 100% |
| axeBots.HataMoto 3.09 | 1 | 100% |

Hadur died in 170 of 210 rounds, at a mean tick of 1004. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| justin.DemonicRage 3.4 | 60 | 35% | 79 |
| cb.fire.Firestarter 2.0f | 58 | 34% | 65 |
| wompi.Numbat 2.1 | 35 | 21% | 42 |
| axeBots.HataMoto 3.09 | 10 | 6% | 12 |
| ms.Ares 0.19 | 4 | 2% | 8 |
| GarmBox.Oranges 1.0 | 1 | 1% | 1 |
| Queens_teamrobot.UltraRazor 1.0 | 1 | 1% | 1 |
| davidalves.net.DuelistMicroMelee 1.4 | 1 | 1% | 1 |

Posture (Hadur's M records, 201 rounds): 155126 melee ticks, 63161 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 79 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (201 rounds): longest scan gap while four or more were alive 79 ticks (201 rounds over 8); rounds whose longest gap at any count was over 8: 201; robots dropped as dead without a death event: 0.

Targeting waves (201 rounds): 46076 sent, 40959 reached their opponent, 6342 virtual hits (15.5% of those reached).

## Melee bench: F06

hadur117.Hadur 3.25.1aa against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 186 over 6 battles (31.0 per battle, most in one battle 44). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.0 | 93.2 | 159 / 210 | 1.61 | 21.2% | 35904 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1aa | 1.0 | 21.2% | 159 |
| jekl.StoneGhost 0.7 | 2.2 | 14.2% | 20 |
| origin.SleepSiphon 1.7b | 3.0 | 13.3% | 13 |
| pe.minimelee.SandboxMiniMelee 1.1 | 4.2 | 11.8% | 13 |
| mld.Wisdom 1.0 | 4.7 | 10.2% | 0 |
| gg.Wolverine 2.0 | 6.0 | 8.8% | 2 |
| ers.nano.hawk.HawkLA 3.0m | 7.3 | 6.5% | 3 |
| DBall.NUKE 0.1 | 8.2 | 5.9% | 0 |
| spinnercat.Omen 1.0 | 8.5 | 5.7% | 0 |
| sample.Fire 1.0 | 10.0 | 2.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.1 | 96.8 | 29 / 35 | 6270 |
| 2 | 1 | 70.5 | 89.8 | 22 / 35 | 5639 |
| 3 | 1 | 71.7 | 91.7 | 26 / 35 | 6113 |
| 4 | 1 | 72.8 | 95.6 | 29 / 35 | 6139 |
| 5 | 1 | 72.5 | 94.9 | 27 / 35 | 6028 |
| 6 | 1 | 71.2 | 90.2 | 26 / 35 | 5715 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| jekl.StoneGhost 0.7 | 67 | 90% |
| origin.SleepSiphon 1.7b | 63 | 95% |
| pe.minimelee.SandboxMiniMelee 1.1 | 27 | 85% |
| ers.nano.hawk.HawkLA 3.0m | 6 | 83% |
| gg.Wolverine 2.0 | 5 | 100% |
| spinnercat.Omen 1.0 | 2 | 100% |
| mld.Wisdom 1.0 | 2 | 100% |
| DBall.NUKE 0.1 | 2 | 100% |

Hadur died in 52 of 210 rounds, at a mean tick of 873. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| jekl.StoneGhost 0.7 | 20 | 38% | 60 |
| origin.SleepSiphon 1.7b | 12 | 23% | 67 |
| pe.minimelee.SandboxMiniMelee 1.1 | 12 | 23% | 38 |
| mld.Wisdom 1.0 | 4 | 8% | 15 |
| gg.Wolverine 2.0 | 3 | 6% | 12 |
| ers.nano.hawk.HawkLA 3.0m | 1 | 2% | 10 |
| DBall.NUKE 0.1 | 0 | 0% | 5 |
| spinnercat.Omen 1.0 | 0 | 0% | 2 |
| sample.Fire 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 199 rounds): 143978 melee ticks, 48656 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 33 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (199 rounds): longest scan gap while four or more were alive 33 ticks (199 rounds over 8); rounds whose longest gap at any count was over 8: 199; robots dropped as dead without a death event: 0.

Targeting waves (199 rounds): 43758 sent, 38889 reached their opponent, 7970 virtual hits (20.5% of those reached).

## Melee bench: F07

hadur117.Hadur 3.25.1aa against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 146 over 6 battles (24.3 per battle, most in one battle 29). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.7 | 94.5 | 148 / 210 | 1.50 | 21.9% | 42438 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1aa | 1.0 | 21.9% | 148 |
| rsalesc.melee.Monk 0.3.6c | 2.0 | 16.8% | 27 |
| rtk.Tachikoma 1.0 | 3.0 | 15.9% | 21 |
| oog.melee.CapuletDroid 1.1 | 4.3 | 10.9% | 6 |
| franzor.Lizt 1.3.1 | 4.7 | 10.7% | 9 |
| lrem.micro.MoggFanatic 0.2 | 6.2 | 7.9% | 0 |
| exauge.GateKeeper 1.1.121g | 6.8 | 7.3% | 0 |
| skm.PateranBotlock2 1.0 | 8.0 | 4.6% | 0 |
| drd.Dreadknoght 0.9 | 9.3 | 2.0% | 0 |
| sample.Target 1.0 | 9.7 | 2.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.9 | 96.5 | 26 / 35 | 7156 |
| 2 | 1 | 73.7 | 94.0 | 24 / 35 | 6953 |
| 3 | 1 | 74.2 | 96.2 | 27 / 35 | 6968 |
| 4 | 1 | 73.8 | 95.6 | 25 / 35 | 6985 |
| 5 | 1 | 73.0 | 92.7 | 21 / 35 | 7112 |
| 6 | 1 | 73.5 | 92.1 | 25 / 35 | 7264 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rtk.Tachikoma 1.0 | 91 | 86% |
| rsalesc.melee.Monk 0.3.6c | 55 | 67% |
| oog.melee.CapuletDroid 1.1 | 23 | 83% |
| franzor.Lizt 1.3.1 | 19 | 68% |
| exauge.GateKeeper 1.1.121g | 1 | 100% |

Hadur died in 62 of 210 rounds, at a mean tick of 1528. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rtk.Tachikoma 1.0 | 26 | 42% | 96 |
| rsalesc.melee.Monk 0.3.6c | 23 | 37% | 74 |
| franzor.Lizt 1.3.1 | 6 | 10% | 3 |
| oog.melee.CapuletDroid 1.1 | 5 | 8% | 29 |
| exauge.GateKeeper 1.1.121g | 1 | 2% | 4 |
| lrem.micro.MoggFanatic 0.2 | 1 | 2% | 2 |

Posture (Hadur's M records, 198 rounds): 176235 melee ticks, 138539 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 48 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (198 rounds): longest scan gap while four or more were alive 48 ticks (198 rounds over 8); rounds whose longest gap at any count was over 8: 198; robots dropped as dead without a death event: 0.

Targeting waves (198 rounds): 51781 sent, 46915 reached their opponent, 8796 virtual hits (18.7% of those reached).

## Melee bench: F08

hadur117.Hadur 3.25.1aa against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 251 over 6 battles (41.8 per battle, most in one battle 48). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.5 | 92.6 | 152 / 210 | 1.66 | 20.5% | 32239 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1aa | 1.0 | 20.5% | 152 |
| tm.Yuugao 1.0 | 2.2 | 12.8% | 27 |
| shrub.Vapour v159 | 3.0 | 12.1% | 14 |
| Krabb.sliNk.Garm 0.9u | 4.3 | 10.6% | 9 |
| com.spp.robocode.MostlyHarmless 010 | 5.2 | 10.0% | 3 |
| jwst.DAD.DarkAndDarker 1.1 | 6.2 | 8.5% | 5 |
| m3thos.Eva00 1.1 | 6.2 | 8.8% | 0 |
| qualidafial.MajorDick 1.0.1 | 8.0 | 6.6% | 0 |
| SHAM.WOW 1.4 | 9.5 | 5.1% | 0 |
| zyx.nano.BacillusComma 1.0 | 9.5 | 5.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.0 | 97.1 | 29 / 35 | 5469 |
| 2 | 1 | 70.7 | 93.0 | 27 / 35 | 5383 |
| 3 | 1 | 69.6 | 90.2 | 21 / 35 | 5260 |
| 4 | 1 | 71.1 | 94.6 | 27 / 35 | 5471 |
| 5 | 1 | 68.6 | 86.7 | 22 / 35 | 5118 |
| 6 | 1 | 71.2 | 94.3 | 26 / 35 | 5538 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| tm.Yuugao 1.0 | 55 | 78% |
| shrub.Vapour v159 | 35 | 86% |
| Krabb.sliNk.Garm 0.9u | 28 | 82% |
| com.spp.robocode.MostlyHarmless 010 | 28 | 96% |
| m3thos.Eva00 1.1 | 14 | 100% |
| jwst.DAD.DarkAndDarker 1.1 | 10 | 90% |
| qualidafial.MajorDick 1.0.1 | 3 | 100% |
| SHAM.WOW 1.4 | 1 | 100% |
| zyx.nano.BacillusComma 1.0 | 1 | 100% |

Hadur died in 58 of 210 rounds, at a mean tick of 851. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| tm.Yuugao 1.0 | 19 | 33% | 61 |
| shrub.Vapour v159 | 14 | 24% | 48 |
| Krabb.sliNk.Garm 0.9u | 12 | 21% | 34 |
| com.spp.robocode.MostlyHarmless 010 | 7 | 12% | 37 |
| jwst.DAD.DarkAndDarker 1.1 | 4 | 7% | 16 |
| m3thos.Eva00 1.1 | 1 | 2% | 9 |
| qualidafial.MajorDick 1.0.1 | 1 | 2% | 3 |
| zyx.nano.BacillusComma 1.0 | 0 | 0% | 2 |

Posture (Hadur's M records, 198 rounds): 144490 melee ticks, 44009 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 42 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (198 rounds): longest scan gap while four or more were alive 42 ticks (198 rounds over 8); rounds whose longest gap at any count was over 8: 198; robots dropped as dead without a death event: 0.

Targeting waves (198 rounds): 46043 sent, 41037 reached their opponent, 7152 virtual hits (17.4% of those reached).

## Melee bench: F09

hadur117.Hadur 3.25.1aa against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 197 over 6 battles (32.8 per battle, most in one battle 42). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 65.1 | 78.8 | 75 / 210 | 2.91 | 16.2% | 23424 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| positive.Portia 1.26e | 1.3 | 16.8% | 78 |
| hadur117.Hadur 3.25.1aa | 1.7 | 16.2% | 75 |
| kc.micro.Figment 1.0 | 3.0 | 14.3% | 31 |
| yagami.Tidus 0.11 | 4.3 | 10.9% | 0 |
| pedersen.Grishnakh 1.0 | 4.8 | 10.7% | 16 |
| mc2.enemy.Original 0.9 | 6.0 | 8.6% | 8 |
| dft.Calliope 5.6 | 6.8 | 7.4% | 2 |
| step.nanoPri 1.0 | 8.0 | 5.8% | 0 |
| robar.nano.Assertive_Melee 0.2 | 9.3 | 4.7% | 0 |
| rdm.Dueler 0.4x | 9.7 | 4.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 64.2 | 78.1 | 15 / 35 | 3281 |
| 2 | 2 | 65.1 | 78.4 | 12 / 35 | 4142 |
| 3 | 2 | 61.5 | 71.1 | 7 / 35 | 3466 |
| 4 | 1 | 66.3 | 81.3 | 12 / 35 | 4108 |
| 5 | 2 | 66.3 | 80.3 | 14 / 35 | 4056 |
| 6 | 1 | 67.1 | 83.5 | 15 / 35 | 4371 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| positive.Portia 1.26e | 56 | 57% |
| kc.micro.Figment 1.0 | 38 | 68% |
| pedersen.Grishnakh 1.0 | 10 | 40% |
| mc2.enemy.Original 0.9 | 7 | 86% |
| yagami.Tidus 0.11 | 6 | 100% |
| dft.Calliope 5.6 | 2 | 50% |

Hadur died in 135 of 210 rounds, at a mean tick of 832. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| positive.Portia 1.26e | 39 | 29% | 73 |
| kc.micro.Figment 1.0 | 38 | 28% | 64 |
| yagami.Tidus 0.11 | 16 | 12% | 18 |
| mc2.enemy.Original 0.9 | 14 | 10% | 21 |
| pedersen.Grishnakh 1.0 | 13 | 10% | 15 |
| robar.nano.Assertive_Melee 0.2 | 8 | 6% | 10 |
| step.nanoPri 1.0 | 3 | 2% | 4 |
| dft.Calliope 5.6 | 2 | 1% | 3 |
| rdm.Dueler 0.4x | 2 | 1% | 2 |

Posture (Hadur's M records, 200 rounds): 144701 melee ticks, 55423 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 103 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (200 rounds): longest scan gap while four or more were alive 103 ticks (200 rounds over 8); rounds whose longest gap at any count was over 8: 200; robots dropped as dead without a death event: 0.

Targeting waves (200 rounds): 46414 sent, 41645 reached their opponent, 5770 virtual hits (13.9% of those reached).

## Melee bench: F10

hadur117.Hadur 3.25.1aa against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 234 over 6 battles (39.0 per battle, most in one battle 48). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.1 | 95.8 | 180 / 210 | 1.38 | 21.4% | 36632 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1aa | 1.0 | 21.4% | 180 |
| DTF.Kludgy 1.2b | 2.3 | 13.6% | 14 |
| ne.Chimera 1.2 | 3.2 | 12.5% | 3 |
| ejb.Polaris 1.0.1 | 3.8 | 12.0% | 6 |
| vStar.RAFzilla 2.15 | 5.0 | 10.7% | 4 |
| tvv.micro.Antares 1.1.1 | 5.7 | 10.1% | 3 |
| Grystrion.RandomTrackerNOREV 1.0 | 7.8 | 5.1% | 0 |
| kurios.DOSexe .9b | 8.2 | 5.2% | 0 |
| sam.Samspin 1.0 | 8.3 | 5.2% | 0 |
| donjezza.Muncho 1.0 | 9.7 | 4.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.8 | 95.2 | 30 / 35 | 5899 |
| 2 | 1 | 71.1 | 92.7 | 26 / 35 | 5888 |
| 3 | 1 | 72.1 | 96.2 | 31 / 35 | 6022 |
| 4 | 1 | 72.3 | 96.2 | 30 / 35 | 6348 |
| 5 | 1 | 72.8 | 96.5 | 32 / 35 | 6414 |
| 6 | 1 | 72.3 | 98.1 | 31 / 35 | 6061 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| DTF.Kludgy 1.2b | 59 | 95% |
| ejb.Polaris 1.0.1 | 47 | 100% |
| ne.Chimera 1.2 | 34 | 94% |
| vStar.RAFzilla 2.15 | 30 | 93% |
| tvv.micro.Antares 1.1.1 | 11 | 100% |
| kurios.DOSexe .9b | 3 | 100% |
| donjezza.Muncho 1.0 | 2 | 100% |
| sam.Samspin 1.0 | 1 | 100% |

Hadur died in 30 of 210 rounds, at a mean tick of 829. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| DTF.Kludgy 1.2b | 11 | 37% | 65 |
| ne.Chimera 1.2 | 9 | 30% | 38 |
| vStar.RAFzilla 2.15 | 5 | 17% | 27 |
| tvv.micro.Antares 1.1.1 | 3 | 10% | 18 |
| ejb.Polaris 1.0.1 | 1 | 3% | 42 |
| kurios.DOSexe .9b | 1 | 3% | 10 |
| donjezza.Muncho 1.0 | 0 | 0% | 6 |
| sam.Samspin 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 198 rounds): 139935 melee ticks, 65933 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 71 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (198 rounds): longest scan gap while four or more were alive 71 ticks (198 rounds over 8); rounds whose longest gap at any count was over 8: 198; robots dropped as dead without a death event: 0.

Targeting waves (198 rounds): 44659 sent, 39866 reached their opponent, 7037 virtual hits (17.7% of those reached).

## Melee bench: F11

hadur117.Hadur 3.25.1aa against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 245 over 6 battles (40.8 per battle, most in one battle 49). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.5 | 86.4 | 109 / 210 | 2.22 | 18.0% | 25742 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1aa | 1.0 | 18.0% | 109 |
| rz.Aleph 0.34 | 2.0 | 15.9% | 50 |
| cx.mini.Nimrod 0.55 | 3.2 | 12.3% | 17 |
| djc.DynaBot 0.1.1 | 4.2 | 11.2% | 19 |
| rdt199.Warlord 0.73 | 5.3 | 9.1% | 8 |
| br2.MobyDickBot 1.6 | 5.7 | 8.8% | 6 |
| uji.YellohFellah 1.0 | 7.0 | 7.6% | 3 |
| KiraNL.Chupacabra 0.4 | 8.0 | 7.1% | 0 |
| jeremyreeder.Vincent 2011.12.09 | 9.3 | 5.0% | 0 |
| stelo.MirrorNano 1.3 | 9.3 | 4.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 67.7 | 87.9 | 21 / 35 | 4100 |
| 2 | 1 | 67.5 | 86.7 | 17 / 35 | 4369 |
| 3 | 1 | 67.2 | 85.1 | 19 / 35 | 4335 |
| 4 | 1 | 68.1 | 88.9 | 18 / 35 | 4467 |
| 5 | 1 | 68.0 | 87.3 | 19 / 35 | 4273 |
| 6 | 1 | 66.3 | 82.5 | 15 / 35 | 4198 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rz.Aleph 0.34 | 62 | 71% |
| djc.DynaBot 0.1.1 | 24 | 92% |
| cx.mini.Nimrod 0.55 | 16 | 75% |
| rdt199.Warlord 0.73 | 16 | 88% |
| uji.YellohFellah 1.0 | 14 | 79% |
| br2.MobyDickBot 1.6 | 6 | 83% |
| KiraNL.Chupacabra 0.4 | 1 | 100% |

Hadur died in 102 of 210 rounds, at a mean tick of 863. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rz.Aleph 0.34 | 47 | 46% | 84 |
| cx.mini.Nimrod 0.55 | 15 | 15% | 32 |
| djc.DynaBot 0.1.1 | 11 | 11% | 30 |
| rdt199.Warlord 0.73 | 11 | 11% | 24 |
| uji.YellohFellah 1.0 | 7 | 7% | 14 |
| br2.MobyDickBot 1.6 | 4 | 4% | 12 |
| KiraNL.Chupacabra 0.4 | 3 | 3% | 7 |
| jeremyreeder.Vincent 2011.12.09 | 2 | 2% | 5 |
| stelo.MirrorNano 1.3 | 1 | 1% | 2 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 200 rounds): 155080 melee ticks, 47851 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 63 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (200 rounds): longest scan gap while four or more were alive 63 ticks (200 rounds over 8); rounds whose longest gap at any count was over 8: 200; robots dropped as dead without a death event: 0.

Targeting waves (200 rounds): 49106 sent, 44132 reached their opponent, 5840 virtual hits (13.2% of those reached).

## Melee bench: F12

hadur117.Hadur 3.25.1aa against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 244 over 6 battles (40.7 per battle, most in one battle 48). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.8 | 83.9 | 118 / 210 | 2.45 | 17.7% | 24404 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1aa | 1.0 | 17.7% | 118 |
| nat.PallasHawk 1.0 | 2.8 | 12.9% | 34 |
| bts.wiki.RipCurl 0.9b | 3.2 | 12.8% | 32 |
| darkcanuck.Leon 1.01 | 3.2 | 12.8% | 15 |
| brainfade.melee.Genghis 0.36 | 4.8 | 10.6% | 7 |
| jrm.Test0 1.0 | 6.2 | 8.7% | 1 |
| cs.sheldor.Talon 1.1 | 6.8 | 7.4% | 0 |
| jp.Perpy 16.0 | 8.5 | 6.1% | 0 |
| jaybot.bots.Oddball 4.0 | 9.2 | 5.5% | 2 |
| stuff.Vlad 0.1 | 9.3 | 5.4% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 64.6 | 78.7 | 17 / 35 | 3493 |
| 2 | 1 | 67.6 | 85.1 | 19 / 35 | 4526 |
| 3 | 1 | 66.5 | 83.8 | 19 / 35 | 4118 |
| 4 | 1 | 68.4 | 86.7 | 23 / 35 | 4524 |
| 5 | 1 | 66.1 | 82.9 | 19 / 35 | 3715 |
| 6 | 1 | 67.6 | 86.0 | 21 / 35 | 4028 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| nat.PallasHawk 1.0 | 39 | 74% |
| bts.wiki.RipCurl 0.9b | 38 | 82% |
| darkcanuck.Leon 1.01 | 35 | 91% |
| brainfade.melee.Genghis 0.36 | 16 | 81% |
| jrm.Test0 1.0 | 6 | 100% |
| jaybot.bots.Oddball 4.0 | 5 | 80% |
| cs.sheldor.Talon 1.1 | 2 | 100% |
| stuff.Vlad 0.1 | 1 | 100% |

Hadur died in 93 of 210 rounds, at a mean tick of 643. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| nat.PallasHawk 1.0 | 24 | 26% | 47 |
| bts.wiki.RipCurl 0.9b | 20 | 22% | 39 |
| darkcanuck.Leon 1.01 | 18 | 19% | 63 |
| brainfade.melee.Genghis 0.36 | 18 | 19% | 26 |
| jrm.Test0 1.0 | 5 | 5% | 11 |
| jaybot.bots.Oddball 4.0 | 4 | 4% | 7 |
| cs.sheldor.Talon 1.1 | 2 | 2% | 8 |
| jp.Perpy 16.0 | 2 | 2% | 4 |
| stuff.Vlad 0.1 | 0 | 0% | 4 |

Posture (Hadur's M records, 201 rounds): 127514 melee ticks, 32169 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 48 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (201 rounds): longest scan gap while four or more were alive 48 ticks (201 rounds over 8); rounds whose longest gap at any count was over 8: 201; robots dropped as dead without a death event: 0.

Targeting waves (201 rounds): 42550 sent, 37410 reached their opponent, 6147 virtual hits (16.4% of those reached).

## Melee bench: F13

hadur117.Hadur 3.25.1aa against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 192 over 6 battles (32.0 per battle, most in one battle 38). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.4 | 81.2 | 87 / 210 | 2.70 | 16.6% | 27158 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| mn.Combat 3.25.0 | 1.7 | 17.0% | 73 |
| hadur117.Hadur 3.25.1aa | 2.0 | 16.6% | 87 |
| ags.Glacier 0.2.11 | 2.3 | 16.5% | 32 |
| gh.micro.Gruweltje 0.7 | 4.3 | 11.4% | 6 |
| shinh.Entangled 0.3 | 4.7 | 11.5% | 11 |
| apc.Colossus2 0.17 | 6.0 | 7.9% | 1 |
| stelo.Wang 1.0 | 7.2 | 6.2% | 0 |
| ayk.WallHugger 1.0 | 8.3 | 4.9% | 0 |
| maribo.FollowFire 1 | 8.7 | 4.5% | 0 |
| sample.Tracker 1.0 | 9.8 | 3.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 3 | 66.2 | 77.5 | 15 / 35 | 4666 |
| 2 | 1 | 66.1 | 80.3 | 15 / 35 | 4631 |
| 3 | 2 | 66.6 | 80.6 | 17 / 35 | 4570 |
| 4 | 2 | 67.2 | 83.5 | 14 / 35 | 4493 |
| 5 | 2 | 64.7 | 80.0 | 11 / 35 | 4082 |
| 6 | 2 | 67.9 | 85.1 | 15 / 35 | 4716 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| mn.Combat 3.25.0 | 57 | 67% |
| ags.Glacier 0.2.11 | 43 | 77% |
| shinh.Entangled 0.3 | 12 | 75% |
| gh.micro.Gruweltje 0.7 | 6 | 100% |
| stelo.Wang 1.0 | 1 | 100% |

Hadur died in 123 of 210 rounds, at a mean tick of 711. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| mn.Combat 3.25.0 | 44 | 36% | 86 |
| ags.Glacier 0.2.11 | 41 | 33% | 64 |
| shinh.Entangled 0.3 | 18 | 15% | 29 |
| gh.micro.Gruweltje 0.7 | 9 | 7% | 19 |
| maribo.FollowFire 1 | 5 | 4% | 5 |
| stelo.Wang 1.0 | 3 | 2% | 3 |
| apc.Colossus2 0.17 | 2 | 2% | 3 |
| ayk.WallHugger 1.0 | 1 | 1% | 1 |

Posture (Hadur's M records, 199 rounds): 136763 melee ticks, 57058 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 96 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (199 rounds): longest scan gap while four or more were alive 96 ticks (199 rounds over 8); rounds whose longest gap at any count was over 8: 199; robots dropped as dead without a death event: 0.

Targeting waves (199 rounds): 40041 sent, 34851 reached their opponent, 5359 virtual hits (15.4% of those reached).

## Melee bench: F14

hadur117.Hadur 3.25.1aa against 8 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 249 over 6 battles (41.5 per battle, most in one battle 50). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.7 | 98.3 | 199 / 210 | 1.14 | 24.9% | 39006 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1aa | 1.0 | 24.9% | 199 |
| simonton.micro.Sprout 1.1.3 | 2.0 | 16.4% | 6 |
| Lo_Ian.Gandalf_V4 4.0 | 3.5 | 11.2% | 0 |
| sanyi.mikrobi.Roberto 1.0 | 4.0 | 10.8% | 2 |
| co.edu.usb.rc.LidisTron 1.0 | 4.5 | 10.5% | 1 |
| dmh.robocode.robot.RedDwarf 0.4 | 6.5 | 9.1% | 1 |
| sheldor.micro.PointInLineRRAL 1.0 | 6.5 | 8.8% | 1 |
| pa.Improved 1.0 | 8.0 | 6.6% | 0 |
| sample.TrackFire 1.0 | 9.0 | 1.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.5 | 98.6 | 33 / 35 | 6530 |
| 2 | 1 | 73.4 | 98.9 | 34 / 35 | 6169 |
| 3 | 1 | 74.3 | 99.3 | 33 / 35 | 6851 |
| 4 | 1 | 74.1 | 99.6 | 34 / 35 | 6579 |
| 5 | 1 | 73.7 | 98.6 | 34 / 35 | 6566 |
| 6 | 1 | 72.9 | 94.6 | 31 / 35 | 6311 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| simonton.micro.Sprout 1.1.3 | 128 | 98% |
| sheldor.micro.PointInLineRRAL 1.0 | 24 | 96% |
| sanyi.mikrobi.Roberto 1.0 | 21 | 95% |
| Lo_Ian.Gandalf_V4 4.0 | 15 | 100% |
| co.edu.usb.rc.LidisTron 1.0 | 10 | 100% |
| dmh.robocode.robot.RedDwarf 0.4 | 5 | 100% |

Hadur died in 11 of 210 rounds, at a mean tick of 695. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| simonton.micro.Sprout 1.1.3 | 4 | 36% | 110 |
| sanyi.mikrobi.Roberto 1.0 | 3 | 27% | 31 |
| sheldor.micro.PointInLineRRAL 1.0 | 1 | 9% | 29 |
| co.edu.usb.rc.LidisTron 1.0 | 1 | 9% | 14 |
| dmh.robocode.robot.RedDwarf 0.4 | 1 | 9% | 12 |
| Lo_Ian.Gandalf_V4 4.0 | 1 | 9% | 9 |
| pa.Improved 1.0 | 0 | 0% | 2 |

Posture (Hadur's M records, 198 rounds): 120454 melee ticks, 53517 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 29 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (198 rounds): longest scan gap while four or more were alive 29 ticks (198 rounds over 8); rounds whose longest gap at any count was over 8: 198; robots dropped as dead without a death event: 0.

Targeting waves (198 rounds): 35082 sent, 30992 reached their opponent, 7752 virtual hits (25.0% of those reached).

## Melee bench: F15

hadur117.Hadur 3.25.1aa against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 265 over 6 battles (44.2 per battle, most in one battle 50). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.2 | 86.2 | 129 / 210 | 2.24 | 19.3% | 32297 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1aa | 1.0 | 19.3% | 129 |
| kawigi.micro.Shiz 1.1 | 2.8 | 13.3% | 15 |
| mld.DustBunny 3.8 | 3.2 | 12.8% | 9 |
| emp.Yngwie 1.11 | 3.2 | 12.8% | 40 |
| cb.nano.Insomnia 1.0 | 4.8 | 11.0% | 8 |
| kawigi.robot.Girl 1.2 | 6.2 | 8.7% | 8 |
| Grystrion.TrackerWO 1.0 | 7.5 | 6.5% | 0 |
| lambdaxy.TBot 0.1 | 7.5 | 6.6% | 0 |
| com.cgarias.rc.AdvancedTrackerII 1.0 | 9.3 | 4.7% | 0 |
| divineomega.TrialBot 0.003 | 9.5 | 4.3% | 2 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.0 | 87.9 | 23 / 35 | 5626 |
| 2 | 1 | 71.2 | 90.2 | 26 / 35 | 5931 |
| 3 | 1 | 69.2 | 86.0 | 21 / 35 | 5411 |
| 4 | 1 | 66.6 | 80.3 | 18 / 35 | 4596 |
| 5 | 1 | 70.8 | 90.8 | 24 / 35 | 5637 |
| 6 | 1 | 67.4 | 81.9 | 17 / 35 | 5096 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| emp.Yngwie 1.11 | 43 | 86% |
| kawigi.micro.Shiz 1.1 | 37 | 95% |
| mld.DustBunny 3.8 | 29 | 90% |
| kawigi.robot.Girl 1.2 | 17 | 94% |
| cb.nano.Insomnia 1.0 | 12 | 100% |
| divineomega.TrialBot 0.003 | 3 | 100% |

Hadur died in 83 of 210 rounds, at a mean tick of 788. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| cb.nano.Insomnia 1.0 | 22 | 27% | 28 |
| emp.Yngwie 1.11 | 18 | 22% | 68 |
| kawigi.micro.Shiz 1.1 | 13 | 16% | 38 |
| mld.DustBunny 3.8 | 13 | 16% | 38 |
| kawigi.robot.Girl 1.2 | 8 | 10% | 17 |
| divineomega.TrialBot 0.003 | 3 | 4% | 7 |
| lambdaxy.TBot 0.1 | 3 | 4% | 7 |
| Grystrion.TrackerWO 1.0 | 1 | 1% | 4 |
| com.cgarias.rc.AdvancedTrackerII 1.0 | 1 | 1% | 3 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 201 rounds): 155182 melee ticks, 49024 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 48 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (201 rounds): longest scan gap while four or more were alive 48 ticks (201 rounds over 8); rounds whose longest gap at any count was over 8: 201; robots dropped as dead without a death event: 1.

Targeting waves (201 rounds): 50632 sent, 45737 reached their opponent, 7131 virtual hits (15.6% of those reached).

## Melee bench: F16

hadur117.Hadur 3.25.1aa against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (hadur.bench.MeleeRunner x1), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 232 over 6 battles (38.7 per battle, most in one battle 44). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.0 | 90.5 | 141 / 210 | 1.85 | 20.4% | 34734 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1aa | 1.0 | 20.4% | 141 |
| gh.Griezel 0.5.2 | 2.0 | 15.7% | 36 |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 3.0 | 14.2% | 5 |
| techdude.forest.FlamingForest 1.1 | 4.3 | 9.9% | 18 |
| bvh.fnr.Fenrir 0.36l | 5.0 | 9.7% | 2 |
| tvv.nano.Polaris 1.2 | 5.7 | 8.5% | 4 |
| stelo.IntrinsicVolatility 1.4 | 7.0 | 7.3% | 1 |
| repositorio.NanoStep 1.0 | 8.5 | 4.9% | 0 |
| asd.Cthulhu 1.3 | 8.8 | 4.9% | 0 |
| divineomega.DivineBot 1.9.4.5 | 9.7 | 4.4% | 3 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.9 | 93.0 | 25 / 35 | 6009 |
| 2 | 1 | 71.1 | 88.9 | 23 / 35 | 6086 |
| 3 | 1 | 70.7 | 89.8 | 23 / 35 | 5760 |
| 4 | 1 | 70.7 | 90.8 | 23 / 35 | 5677 |
| 5 | 1 | 71.9 | 93.0 | 27 / 35 | 5730 |
| 6 | 1 | 69.5 | 87.6 | 20 / 35 | 5472 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| gh.Griezel 0.5.2 | 87 | 82% |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 33 | 100% |
| techdude.forest.FlamingForest 1.1 | 24 | 79% |
| bvh.fnr.Fenrir 0.36l | 11 | 91% |
| tvv.nano.Polaris 1.2 | 6 | 50% |
| stelo.IntrinsicVolatility 1.4 | 3 | 100% |
| divineomega.DivineBot 1.9.4.5 | 2 | 100% |

Hadur died in 69 of 210 rounds, at a mean tick of 1034. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| gh.Griezel 0.5.2 | 24 | 35% | 93 |
| techdude.forest.FlamingForest 1.1 | 16 | 23% | 41 |
| bvh.fnr.Fenrir 0.36l | 10 | 14% | 18 |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 9 | 13% | 32 |
| tvv.nano.Polaris 1.2 | 4 | 6% | 6 |
| stelo.IntrinsicVolatility 1.4 | 2 | 3% | 7 |
| asd.Cthulhu 1.3 | 2 | 3% | 4 |
| divineomega.DivineBot 1.9.4.5 | 1 | 1% | 7 |
| repositorio.NanoStep 1.0 | 1 | 1% | 2 |

Posture (Hadur's M records, 200 rounds): 176334 melee ticks, 70139 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 40 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (200 rounds): longest scan gap while four or more were alive 40 ticks (200 rounds over 8); rounds whose longest gap at any count was over 8: 200; robots dropped as dead without a death event: 0.

Targeting waves (200 rounds): 54703 sent, 49938 reached their opponent, 8052 virtual hits (16.1% of those reached).

## Melee bench: F17

hadur117.Hadur 3.25.1aa against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 186 over 6 battles (31.0 per battle, most in one battle 40). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.6 | 88.9 | 135 / 210 | 2.00 | 20.2% | 36518 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1aa | 1.0 | 20.2% | 135 |
| et.Predator 1.8 | 2.8 | 13.3% | 17 |
| oog.melee.Mercutio 1.0 | 2.8 | 13.1% | 22 |
| cx.BlestPain 1.41 | 3.3 | 12.5% | 32 |
| ahf.NanoAndrew .4 | 5.0 | 10.1% | 3 |
| maribo.melee.BMV 0.1 | 6.2 | 8.6% | 0 |
| nic.Nicator 2.4 | 6.8 | 8.3% | 1 |
| edu.otg.spr.TheTeacher 1.2 | 8.3 | 5.8% | 0 |
| tex.Longbot 0.4 | 8.7 | 5.3% | 0 |
| goblin.Bender 2.4 | 10.0 | 2.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.5 | 93.7 | 25 / 35 | 6704 |
| 2 | 1 | 68.9 | 83.8 | 17 / 35 | 5904 |
| 3 | 1 | 70.1 | 88.3 | 23 / 35 | 5756 |
| 4 | 1 | 69.3 | 87.0 | 23 / 35 | 5516 |
| 5 | 1 | 71.5 | 91.1 | 24 / 35 | 6422 |
| 6 | 1 | 71.0 | 89.5 | 23 / 35 | 6216 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| oog.melee.Mercutio 1.0 | 64 | 88% |
| et.Predator 1.8 | 46 | 87% |
| cx.BlestPain 1.41 | 32 | 75% |
| ahf.NanoAndrew .4 | 12 | 100% |
| maribo.melee.BMV 0.1 | 2 | 100% |
| nic.Nicator 2.4 | 1 | 100% |

Hadur died in 76 of 210 rounds, at a mean tick of 892. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| cx.BlestPain 1.41 | 20 | 26% | 45 |
| oog.melee.Mercutio 1.0 | 16 | 21% | 64 |
| et.Predator 1.8 | 15 | 20% | 52 |
| ahf.NanoAndrew .4 | 12 | 16% | 21 |
| maribo.melee.BMV 0.1 | 7 | 9% | 8 |
| edu.otg.spr.TheTeacher 1.2 | 2 | 3% | 9 |
| nic.Nicator 2.4 | 2 | 3% | 8 |
| tex.Longbot 0.4 | 2 | 3% | 2 |
| goblin.Bender 2.4 | 0 | 0% | 1 |

Posture (Hadur's M records, 200 rounds): 160371 melee ticks, 84309 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 55 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (200 rounds): longest scan gap while four or more were alive 55 ticks (200 rounds over 8); rounds whose longest gap at any count was over 8: 200; robots dropped as dead without a death event: 0.

Targeting waves (200 rounds): 51466 sent, 46489 reached their opponent, 9065 virtual hits (19.5% of those reached).

## Melee bench: F18

hadur117.Hadur 3.25.1aa against 8 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 294 over 6 battles (49.0 per battle, most in one battle 57). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.8 | 93.6 | 162 / 210 | 1.51 | 22.9% | 30079 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1aa | 1.0 | 22.9% | 162 |
| agd.Mooserwirt2 2.7 | 2.0 | 14.1% | 18 |
| uji.DBH 1.1 | 3.0 | 12.5% | 9 |
| spinnercat.Robovirus 2.718 | 4.7 | 10.0% | 1 |
| sigterm.Sigterm 1.0 | 5.5 | 10.0% | 8 |
| ratosh.Nobo 0.21 | 5.7 | 9.6% | 3 |
| kawigi.mini.Fhqwhgads 1.1 | 6.2 | 9.0% | 6 |
| WarfaJibril.Jibril_Warfa_Andromeda 1.11 | 8.3 | 5.8% | 0 |
| stelo.WangRobot 1.0 | 8.7 | 6.1% | 3 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.8 | 96.8 | 30 / 35 | 5097 |
| 2 | 1 | 71.4 | 93.6 | 28 / 35 | 5326 |
| 3 | 1 | 69.9 | 91.8 | 24 / 35 | 4681 |
| 4 | 1 | 69.1 | 90.4 | 25 / 35 | 4510 |
| 5 | 1 | 71.8 | 94.6 | 29 / 35 | 5492 |
| 6 | 1 | 71.0 | 94.6 | 26 / 35 | 4973 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| agd.Mooserwirt2 2.7 | 54 | 94% |
| uji.DBH 1.1 | 46 | 93% |
| sigterm.Sigterm 1.0 | 30 | 87% |
| kawigi.mini.Fhqwhgads 1.1 | 13 | 62% |
| stelo.WangRobot 1.0 | 12 | 75% |
| ratosh.Nobo 0.21 | 12 | 100% |
| spinnercat.Robovirus 2.718 | 10 | 100% |
| WarfaJibril.Jibril_Warfa_Andromeda 1.11 | 3 | 100% |

Hadur died in 48 of 210 rounds, at a mean tick of 738. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| agd.Mooserwirt2 2.7 | 13 | 27% | 51 |
| uji.DBH 1.1 | 8 | 17% | 46 |
| sigterm.Sigterm 1.0 | 7 | 15% | 35 |
| kawigi.mini.Fhqwhgads 1.1 | 7 | 15% | 25 |
| stelo.WangRobot 1.0 | 6 | 13% | 14 |
| ratosh.Nobo 0.21 | 4 | 8% | 21 |
| spinnercat.Robovirus 2.718 | 2 | 4% | 13 |
| WarfaJibril.Jibril_Warfa_Andromeda 1.11 | 1 | 2% | 5 |

Posture (Hadur's M records, 201 rounds): 130588 melee ticks, 49668 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 71 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (201 rounds): longest scan gap while four or more were alive 71 ticks (201 rounds over 8); rounds whose longest gap at any count was over 8: 201; robots dropped as dead without a death event: 0.

Targeting waves (201 rounds): 39721 sent, 35322 reached their opponent, 7578 virtual hits (21.5% of those reached).

## Melee bench: F19

hadur117.Hadur 3.25.1aa against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 5 other Robocode JVMs running (hadur.bench.MeleeRunner x5), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 230 over 6 battles (38.3 per battle, most in one battle 43). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.3 | 98.7 | 200 / 210 | 1.12 | 23.3% | 41018 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1aa | 1.0 | 23.3% | 200 |
| davidalves.net.DuelistMiniMelee 1.2 | 2.0 | 14.9% | 6 |
| mld.Infinity 2.2 | 3.3 | 11.9% | 4 |
| krillr.mini.JointStrike 2.0.0 | 3.7 | 11.3% | 0 |
| erdnis.Rover 0.3 | 5.0 | 10.3% | 0 |
| patson.PatsonTestBot 1.0 | 6.2 | 8.0% | 0 |
| mbh.Mbh 0.1 | 7.0 | 7.2% | 0 |
| pac.ABC 2.1 | 8.0 | 6.2% | 0 |
| pbg.R2D2 1.0 | 8.8 | 5.5% | 0 |
| pedersen.Moron 2.0 | 10.0 | 1.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.5 | 98.4 | 33 / 35 | 6059 |
| 2 | 1 | 74.8 | 99.7 | 34 / 35 | 7043 |
| 3 | 1 | 74.3 | 98.7 | 34 / 35 | 6830 |
| 4 | 1 | 73.9 | 97.5 | 33 / 35 | 6660 |
| 5 | 1 | 74.5 | 98.4 | 32 / 35 | 7127 |
| 6 | 1 | 74.8 | 99.4 | 34 / 35 | 7299 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| davidalves.net.DuelistMiniMelee 1.2 | 128 | 98% |
| krillr.mini.JointStrike 2.0.0 | 33 | 100% |
| erdnis.Rover 0.3 | 16 | 100% |
| mld.Infinity 2.2 | 14 | 100% |
| patson.PatsonTestBot 1.0 | 5 | 100% |
| pac.ABC 2.1 | 3 | 100% |
| pbg.R2D2 1.0 | 2 | 100% |

Hadur died in 11 of 210 rounds, at a mean tick of 738. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| davidalves.net.DuelistMiniMelee 1.2 | 5 | 45% | 59 |
| krillr.mini.JointStrike 2.0.0 | 3 | 27% | 34 |
| mld.Infinity 2.2 | 2 | 18% | 37 |
| patson.PatsonTestBot 1.0 | 1 | 9% | 19 |
| erdnis.Rover 0.3 | 0 | 0% | 25 |
| pbg.R2D2 1.0 | 0 | 0% | 16 |
| pac.ABC 2.1 | 0 | 0% | 8 |
| mbh.Mbh 0.1 | 0 | 0% | 7 |

Posture (Hadur's M records, 199 rounds): 123006 melee ticks, 41718 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 41 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (199 rounds): longest scan gap while four or more were alive 41 ticks (199 rounds over 8); rounds whose longest gap at any count was over 8: 199; robots dropped as dead without a death event: 0.

Targeting waves (199 rounds): 40818 sent, 36048 reached their opponent, 7991 virtual hits (22.2% of those reached).

## Melee bench: F20

hadur117.Hadur 3.25.1aa against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 159 over 6 battles (26.5 per battle, most in one battle 34). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.9 | 94.4 | 164 / 210 | 1.50 | 22.3% | 40708 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1aa | 1.0 | 22.3% | 164 |
| trm.Wrekt 1.1.6.f | 2.0 | 15.1% | 24 |
| fwb.Nine 1.0.1 | 3.3 | 11.5% | 10 |
| catcat20.Rabbit 0.001 | 4.2 | 10.2% | 10 |
| nz.jdc.nano.GridFu 1.0 | 5.0 | 9.5% | 1 |
| m3thos.mini.Eva01 0.5.5 | 5.5 | 8.8% | 1 |
| bayen.nut.Squirrel 1.615 | 7.0 | 7.6% | 0 |
| ntc.ControlledChaos 1.1.4 | 8.3 | 5.8% | 0 |
| djdjdj.NanoSkunk10 1.0 | 8.8 | 5.3% | 0 |
| sample.MyFirstJuniorRobot 1.0 | 9.8 | 3.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.7 | 97.5 | 29 / 35 | 6853 |
| 2 | 1 | 72.9 | 95.6 | 28 / 35 | 6847 |
| 3 | 1 | 73.0 | 95.2 | 26 / 35 | 6942 |
| 4 | 1 | 72.8 | 94.9 | 28 / 35 | 6485 |
| 5 | 1 | 72.9 | 93.7 | 27 / 35 | 6873 |
| 6 | 1 | 72.0 | 89.8 | 26 / 35 | 6708 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| trm.Wrekt 1.1.6.f | 82 | 94% |
| fwb.Nine 1.0.1 | 44 | 93% |
| catcat20.Rabbit 0.001 | 39 | 82% |
| bayen.nut.Squirrel 1.615 | 6 | 100% |
| nz.jdc.nano.GridFu 1.0 | 4 | 75% |
| m3thos.mini.Eva01 0.5.5 | 3 | 100% |
| ntc.ControlledChaos 1.1.4 | 2 | 100% |

Hadur died in 47 of 210 rounds, at a mean tick of 1015. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| trm.Wrekt 1.1.6.f | 25 | 53% | 95 |
| catcat20.Rabbit 0.001 | 9 | 19% | 46 |
| fwb.Nine 1.0.1 | 7 | 15% | 27 |
| m3thos.mini.Eva01 0.5.5 | 3 | 6% | 15 |
| nz.jdc.nano.GridFu 1.0 | 1 | 2% | 7 |
| ntc.ControlledChaos 1.1.4 | 1 | 2% | 4 |
| djdjdj.NanoSkunk10 1.0 | 1 | 2% | 3 |
| bayen.nut.Squirrel 1.615 | 0 | 0% | 10 |
| sample.MyFirstJuniorRobot 1.0 | 0 | 0% | 2 |

Posture (Hadur's M records, 198 rounds): 157286 melee ticks, 64463 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 31 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (198 rounds): longest scan gap while four or more were alive 31 ticks (198 rounds over 8); rounds whose longest gap at any count was over 8: 198; robots dropped as dead without a death event: 0.

Targeting waves (198 rounds): 48362 sent, 43604 reached their opponent, 9315 virtual hits (21.4% of those reached).

## Melee bench: F21

hadur117.Hadur 3.25.1aa against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 158 over 6 battles (26.3 per battle, most in one battle 32). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.5 | 94.9 | 160 / 210 | 1.46 | 21.7% | 36815 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1aa | 1.0 | 21.7% | 160 |
| eem.EvBot v4.6.16 | 2.0 | 15.8% | 33 |
| dummy.mini.Scimitar 1.01 | 3.0 | 14.1% | 11 |
| cf.RiO.RiOx 4.2.1 | 4.0 | 11.5% | 3 |
| oa.weak.BotherBot 0.1 | 5.5 | 7.7% | 1 |
| eld.Hmm 1.0 | 5.5 | 8.1% | 3 |
| PSW.Relentless 0.1 | 8.0 | 5.7% | 0 |
| fire219.CatBot 1.0 | 8.0 | 6.0% | 0 |
| el.JumpShoot 0.2 | 8.5 | 5.3% | 0 |
| arthord.MannyPacquiao Beta | 9.5 | 4.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.3 | 94.0 | 27 / 35 | 6147 |
| 2 | 1 | 72.8 | 93.7 | 28 / 35 | 6160 |
| 3 | 1 | 73.1 | 95.9 | 25 / 35 | 6716 |
| 4 | 1 | 72.5 | 95.6 | 29 / 35 | 6034 |
| 5 | 1 | 72.5 | 95.9 | 28 / 35 | 6077 |
| 6 | 1 | 71.7 | 94.3 | 23 / 35 | 5681 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.EvBot v4.6.16 | 130 | 87% |
| dummy.mini.Scimitar 1.01 | 31 | 77% |
| cf.RiO.RiOx 4.2.1 | 16 | 94% |
| eld.Hmm 1.0 | 6 | 83% |
| oa.weak.BotherBot 0.1 | 3 | 100% |

Hadur died in 50 of 210 rounds, at a mean tick of 1158. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.EvBot v4.6.16 | 23 | 46% | 102 |
| dummy.mini.Scimitar 1.01 | 18 | 36% | 48 |
| cf.RiO.RiOx 4.2.1 | 5 | 10% | 27 |
| eld.Hmm 1.0 | 3 | 6% | 17 |
| el.JumpShoot 0.2 | 1 | 2% | 2 |
| oa.weak.BotherBot 0.1 | 0 | 0% | 10 |
| arthord.MannyPacquiao Beta | 0 | 0% | 1 |
| fire219.CatBot 1.0 | 0 | 0% | 1 |
| PSW.Relentless 0.1 | 0 | 0% | 1 |

Posture (Hadur's M records, 198 rounds): 173573 melee ticks, 90472 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 41 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (198 rounds): longest scan gap while four or more were alive 41 ticks (198 rounds over 8); rounds whose longest gap at any count was over 8: 198; robots dropped as dead without a death event: 0.

Targeting waves (198 rounds): 49182 sent, 44436 reached their opponent, 6995 virtual hits (15.7% of those reached).

## Melee bench: F22

hadur117.Hadur 3.25.1aa against 8 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 5 other Robocode JVMs running (hadur.bench.MeleeRunner x5), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 172 over 6 battles (28.7 per battle, most in one battle 36). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.0 | 88.0 | 117 / 210 | 1.96 | 20.6% | 27843 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1aa | 1.0 | 20.6% | 117 |
| pe.SandboxDT 2.71m | 2.2 | 17.0% | 51 |
| kvk.HebusLeTroll 0.35 | 2.8 | 15.6% | 22 |
| jlm.javaDisturbance 0.59 | 4.0 | 13.7% | 14 |
| bigpete.Stewie 1.0 | 5.0 | 10.3% | 5 |
| yk.JahRoslav 1.1 | 6.5 | 6.9% | 0 |
| tad.Dalek98 0.98 | 7.0 | 6.3% | 1 |
| gg.Squaraus 0.6 | 7.5 | 5.7% | 0 |
| pbg.NinjaX 1.2 | 9.0 | 3.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.5 | 86.1 | 17 / 35 | 4610 |
| 2 | 1 | 69.8 | 90.4 | 19 / 35 | 4613 |
| 3 | 1 | 68.2 | 85.7 | 20 / 35 | 4498 |
| 4 | 1 | 67.6 | 82.9 | 15 / 35 | 4505 |
| 5 | 1 | 70.5 | 92.1 | 23 / 35 | 4901 |
| 6 | 1 | 69.7 | 91.1 | 23 / 35 | 4716 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| pe.SandboxDT 2.71m | 62 | 61% |
| jlm.javaDisturbance 0.59 | 42 | 93% |
| kvk.HebusLeTroll 0.35 | 42 | 79% |
| bigpete.Stewie 1.0 | 8 | 88% |
| tad.Dalek98 0.98 | 1 | 0% |

Hadur died in 93 of 210 rounds, at a mean tick of 926. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pe.SandboxDT 2.71m | 37 | 40% | 78 |
| kvk.HebusLeTroll 0.35 | 25 | 27% | 51 |
| jlm.javaDisturbance 0.59 | 15 | 16% | 48 |
| bigpete.Stewie 1.0 | 8 | 9% | 14 |
| tad.Dalek98 0.98 | 5 | 5% | 7 |
| yk.JahRoslav 1.1 | 2 | 2% | 6 |
| gg.Squaraus 0.6 | 1 | 1% | 2 |
| pbg.NinjaX 1.2 | 0 | 0% | 4 |

Posture (Hadur's M records, 200 rounds): 151234 melee ticks, 54390 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 38 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (200 rounds): longest scan gap while four or more were alive 38 ticks (200 rounds over 8); rounds whose longest gap at any count was over 8: 200; robots dropped as dead without a death event: 0.

Targeting waves (200 rounds): 44011 sent, 39751 reached their opponent, 5205 virtual hits (13.1% of those reached).

## Melee bench: F23

hadur117.Hadur 3.25.1aa against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 177 over 6 battles (29.5 per battle, most in one battle 35). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.2 | 97.8 | 185 / 210 | 1.20 | 23.0% | 41667 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1aa | 1.0 | 23.0% | 185 |
| pe.SandboxLump 1.52 | 2.0 | 16.0% | 18 |
| cre.Karolos 0.32 | 3.0 | 13.0% | 7 |
| stelo.AreaTargetingBot 1.1 | 4.2 | 9.7% | 0 |
| stelo.RamTrackSurfer 1.2 | 5.5 | 8.8% | 0 |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 6.0 | 8.7% | 0 |
| cw.megas.Blade 0.8 | 6.3 | 8.6% | 0 |
| sample.Walls 1.0 | 8.0 | 7.1% | 0 |
| rrh.Iwillfindyou 2.0 | 9.2 | 3.0% | 0 |
| cli.WasteOfAmmo 1.0 | 9.8 | 2.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.0 | 97.1 | 31 / 35 | 6538 |
| 2 | 1 | 74.2 | 98.1 | 31 / 35 | 7259 |
| 3 | 1 | 73.7 | 97.5 | 29 / 35 | 6838 |
| 4 | 1 | 75.0 | 98.7 | 33 / 35 | 7140 |
| 5 | 1 | 73.6 | 96.5 | 29 / 35 | 6735 |
| 6 | 1 | 74.7 | 99.0 | 32 / 35 | 7157 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| pe.SandboxLump 1.52 | 109 | 89% |
| cre.Karolos 0.32 | 52 | 94% |
| stelo.AreaTargetingBot 1.1 | 11 | 100% |
| stelo.RamTrackSurfer 1.2 | 10 | 100% |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 8 | 100% |
| sample.Walls 1.0 | 6 | 100% |
| cw.megas.Blade 0.8 | 4 | 100% |

Hadur died in 25 of 210 rounds, at a mean tick of 885. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pe.SandboxLump 1.52 | 17 | 68% | 108 |
| cre.Karolos 0.32 | 8 | 32% | 50 |
| stelo.RamTrackSurfer 1.2 | 0 | 0% | 19 |
| sample.Walls 1.0 | 0 | 0% | 9 |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 0 | 0% | 8 |
| stelo.AreaTargetingBot 1.1 | 0 | 0% | 8 |
| cw.megas.Blade 0.8 | 0 | 0% | 7 |

Posture (Hadur's M records, 198 rounds): 121265 melee ticks, 51133 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 63 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (198 rounds): longest scan gap while four or more were alive 63 ticks (198 rounds over 8); rounds whose longest gap at any count was over 8: 198; robots dropped as dead without a death event: 0.

Targeting waves (198 rounds): 37621 sent, 32644 reached their opponent, 9002 virtual hits (27.6% of those reached).

## Melee bench: F24

hadur117.Hadur 3.25.1aa against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 159 over 6 battles (26.5 per battle, most in one battle 35). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.2 | 84.3 | 91 / 210 | 2.41 | 17.6% | 26649 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1aa | 1.0 | 17.6% | 91 |
| rz.GlowBlowMelee 1.4 | 2.2 | 14.6% | 37 |
| florent.XSeries.X2 0.12 | 3.3 | 13.7% | 30 |
| davidalves.Phoenix 0.54 | 3.8 | 12.8% | 32 |
| pedersen.Ugluk 1.1.1 | 4.7 | 11.7% | 15 |
| oog.melee.Corsair 1.0 | 6.0 | 9.3% | 4 |
| lunchie.Lunchbox 0.93 | 7.7 | 5.4% | 0 |
| stelo.SoJNanoMelee 1.1 | 7.8 | 5.6% | 2 |
| as.FrankTheTank 1.3 | 8.7 | 5.0% | 0 |
| evd.X1 0.01 | 9.8 | 4.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 66.8 | 85.1 | 15 / 35 | 4272 |
| 2 | 1 | 68.2 | 86.0 | 17 / 35 | 4807 |
| 3 | 1 | 67.1 | 84.8 | 15 / 35 | 4390 |
| 4 | 1 | 67.1 | 84.4 | 13 / 35 | 4483 |
| 5 | 1 | 66.8 | 81.6 | 16 / 35 | 4269 |
| 6 | 1 | 67.1 | 83.8 | 15 / 35 | 4428 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rz.GlowBlowMelee 1.4 | 43 | 67% |
| florent.XSeries.X2 0.12 | 29 | 72% |
| davidalves.Phoenix 0.54 | 27 | 67% |
| pedersen.Ugluk 1.1.1 | 23 | 61% |
| oog.melee.Corsair 1.0 | 9 | 78% |
| as.FrankTheTank 1.3 | 1 | 100% |
| stelo.SoJNanoMelee 1.1 | 1 | 100% |

Hadur died in 120 of 210 rounds, at a mean tick of 767. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rz.GlowBlowMelee 1.4 | 28 | 23% | 59 |
| florent.XSeries.X2 0.12 | 28 | 23% | 44 |
| davidalves.Phoenix 0.54 | 27 | 23% | 47 |
| pedersen.Ugluk 1.1.1 | 21 | 18% | 29 |
| oog.melee.Corsair 1.0 | 8 | 7% | 18 |
| stelo.SoJNanoMelee 1.1 | 3 | 3% | 6 |
| as.FrankTheTank 1.3 | 2 | 2% | 4 |
| lunchie.Lunchbox 0.93 | 2 | 2% | 2 |
| evd.X1 0.01 | 0 | 0% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 200 rounds): 138115 melee ticks, 46208 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 58 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (200 rounds): longest scan gap while four or more were alive 58 ticks (200 rounds over 8); rounds whose longest gap at any count was over 8: 200; robots dropped as dead without a death event: 0.

Targeting waves (200 rounds): 44299 sent, 39223 reached their opponent, 6746 virtual hits (17.2% of those reached).

## Melee bench: F25

hadur117.Hadur 3.25.1aa against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 4 other Robocode JVMs running (hadur.bench.MeleeRunner x4), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 169 over 6 battles (28.2 per battle, most in one battle 35). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.9 | 88.8 | 139 / 210 | 2.01 | 19.2% | 26436 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1aa | 1.0 | 19.2% | 139 |
| voidious.micro.BlitzBat 1.05 | 2.5 | 13.0% | 10 |
| voidious.mini.BrokenSword 2.0.3 | 3.0 | 12.9% | 17 |
| jdw.Hurricane 1.4 | 3.5 | 12.1% | 24 |
| gre.svman4.Morfeas 1.4.1 | 5.3 | 9.6% | 10 |
| ds.Oo 2.2 | 6.0 | 8.6% | 4 |
| awesomeness.Elite 1.0 | 7.2 | 7.5% | 5 |
| adt.Ar2 1.1 | 8.0 | 6.8% | 2 |
| gjr.Cephalosporin 0.1 | 8.5 | 5.7% | 1 |
| amk.ChumbaMini 0.2 | 10.0 | 4.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.4 | 91.1 | 22 / 35 | 4459 |
| 2 | 1 | 69.3 | 89.2 | 26 / 35 | 4370 |
| 3 | 1 | 66.8 | 83.8 | 20 / 35 | 3961 |
| 4 | 1 | 69.3 | 91.1 | 22 / 35 | 4328 |
| 5 | 1 | 69.7 | 89.5 | 24 / 35 | 4778 |
| 6 | 1 | 69.1 | 87.9 | 25 / 35 | 4540 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| voidious.mini.BrokenSword 2.0.3 | 50 | 94% |
| voidious.micro.BlitzBat 1.05 | 43 | 95% |
| jdw.Hurricane 1.4 | 33 | 82% |
| ds.Oo 2.2 | 11 | 64% |
| gre.svman4.Morfeas 1.4.1 | 11 | 73% |
| awesomeness.Elite 1.0 | 7 | 71% |
| amk.ChumbaMini 0.2 | 2 | 100% |
| gjr.Cephalosporin 0.1 | 1 | 100% |
| adt.Ar2 1.1 | 1 | 100% |

Hadur died in 73 of 210 rounds, at a mean tick of 661. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| jdw.Hurricane 1.4 | 23 | 32% | 48 |
| voidious.micro.BlitzBat 1.05 | 11 | 15% | 36 |
| voidious.mini.BrokenSword 2.0.3 | 9 | 12% | 43 |
| gre.svman4.Morfeas 1.4.1 | 9 | 12% | 22 |
| ds.Oo 2.2 | 8 | 11% | 24 |
| awesomeness.Elite 1.0 | 6 | 8% | 18 |
| adt.Ar2 1.1 | 2 | 3% | 7 |
| amk.ChumbaMini 0.2 | 2 | 3% | 6 |
| gjr.Cephalosporin 0.1 | 2 | 3% | 6 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 199 rounds): 122036 melee ticks, 33041 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 32 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (199 rounds): longest scan gap while four or more were alive 32 ticks (199 rounds over 8); rounds whose longest gap at any count was over 8: 199; robots dropped as dead without a death event: 0.

Targeting waves (199 rounds): 42456 sent, 37661 reached their opponent, 5850 virtual hits (15.5% of those reached).

## Melee bench: F26

hadur117.Hadur 3.25.1aa against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (hadur.bench.MeleeRunner x1), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 238 over 6 battles (39.7 per battle, most in one battle 44). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.1 | 95.1 | 161 / 210 | 1.44 | 22.0% | 41007 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1aa | 1.0 | 22.0% | 161 |
| ak.Fermat 2.0 | 2.2 | 14.7% | 21 |
| shu.nitro.LENIN .T34 | 3.2 | 12.1% | 14 |
| lrem.Spectre 0.4.4 | 3.7 | 11.9% | 9 |
| js.PinBall 1.6 | 5.2 | 10.0% | 1 |
| jaybot.adv.bots.JayBot 2.0 | 6.5 | 8.9% | 0 |
| gh.mini.GrubbmOne 1.0 | 6.7 | 8.3% | 3 |
| fullsail.LaxativeTeaTwo 1.0 | 7.7 | 7.0% | 1 |
| sample.SpinBot 1.0 | 9.0 | 3.7% | 0 |
| logiblocs.SittingDroid 1.0 | 10.0 | 1.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.0 | 93.0 | 22 / 35 | 6539 |
| 2 | 1 | 73.5 | 96.8 | 28 / 35 | 6860 |
| 3 | 1 | 74.3 | 98.4 | 31 / 35 | 7079 |
| 4 | 1 | 72.9 | 93.3 | 29 / 35 | 6794 |
| 5 | 1 | 72.1 | 92.7 | 23 / 35 | 6636 |
| 6 | 1 | 73.7 | 96.2 | 28 / 35 | 7099 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| ak.Fermat 2.0 | 73 | 81% |
| shu.nitro.LENIN .T34 | 53 | 81% |
| lrem.Spectre 0.4.4 | 43 | 91% |
| js.PinBall 1.6 | 9 | 100% |
| jaybot.adv.bots.JayBot 2.0 | 5 | 100% |
| fullsail.LaxativeTeaTwo 1.0 | 3 | 100% |
| gh.mini.GrubbmOne 1.0 | 2 | 100% |
| logiblocs.SittingDroid 1.0 | 1 | 100% |

Hadur died in 49 of 210 rounds, at a mean tick of 976. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| ak.Fermat 2.0 | 18 | 37% | 71 |
| shu.nitro.LENIN .T34 | 12 | 24% | 60 |
| lrem.Spectre 0.4.4 | 11 | 22% | 38 |
| js.PinBall 1.6 | 4 | 8% | 17 |
| jaybot.adv.bots.JayBot 2.0 | 2 | 4% | 9 |
| fullsail.LaxativeTeaTwo 1.0 | 1 | 2% | 9 |
| gh.mini.GrubbmOne 1.0 | 1 | 2% | 5 |

Posture (Hadur's M records, 200 rounds): 154302 melee ticks, 58158 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 35 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (200 rounds): longest scan gap while four or more were alive 35 ticks (200 rounds over 8); rounds whose longest gap at any count was over 8: 200; robots dropped as dead without a death event: 0.

Targeting waves (200 rounds): 48317 sent, 43339 reached their opponent, 9809 virtual hits (22.6% of those reached).

## Melee bench: F27

hadur117.Hadur 3.25.1aa against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 209 over 6 battles (34.8 per battle, most in one battle 43). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.0 | 84.1 | 145 / 210 | 2.43 | 19.6% | 34630 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1aa | 1.0 | 19.6% | 145 |
| mk.Alpha 0.2.1 | 2.0 | 14.1% | 36 |
| techdude.kombat.FlamingKombat 1.5 | 4.7 | 9.6% | 2 |
| EH.Eagle 1.0.6 | 4.8 | 9.9% | 7 |
| wee.Gem 1.8.4 | 5.2 | 9.6% | 11 |
| sheldor.melee.nano.TestMelee 0.1 | 5.2 | 9.6% | 5 |
| joe.ADinosaur 1.0 | 7.0 | 7.7% | 2 |
| throxbot.ThroxBot 0.1 | 7.5 | 7.8% | 3 |
| caimano.Furia_Ceca 0.22 | 8.2 | 6.5% | 0 |
| cs.Grudge 1.0 | 9.5 | 5.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 66.3 | 72.7 | 16 / 35 | 5856 |
| 2 | 1 | 72.9 | 99.4 | 33 / 35 | 5880 |
| 3 | 1 | 73.2 | 99.7 | 34 / 35 | 6024 |
| 4 | 1 | 71.9 | 96.2 | 30 / 35 | 5900 |
| 5 | 1 | 63.2 | 63.8 | 15 / 35 | 5041 |
| 6 | 1 | 66.8 | 72.7 | 17 / 35 | 5929 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| mk.Alpha 0.2.1 | 92 | 91% |
| EH.Eagle 1.0.6 | 16 | 100% |
| sheldor.melee.nano.TestMelee 0.1 | 11 | 91% |
| techdude.kombat.FlamingKombat 1.5 | 11 | 100% |
| throxbot.ThroxBot 0.1 | 10 | 80% |
| wee.Gem 1.8.4 | 9 | 89% |
| caimano.Furia_Ceca 0.22 | 6 | 100% |
| joe.ADinosaur 1.0 | 4 | 50% |

Hadur died in 66 of 210 rounds, at a mean tick of 534. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| cs.Grudge 1.0 | 17 | 26% | 18 |
| mk.Alpha 0.2.1 | 15 | 23% | 74 |
| EH.Eagle 1.0.6 | 7 | 11% | 27 |
| throxbot.ThroxBot 0.1 | 7 | 11% | 16 |
| joe.ADinosaur 1.0 | 6 | 9% | 12 |
| sheldor.melee.nano.TestMelee 0.1 | 5 | 8% | 25 |
| techdude.kombat.FlamingKombat 1.5 | 4 | 6% | 16 |
| wee.Gem 1.8.4 | 2 | 3% | 13 |
| caimano.Furia_Ceca 0.22 | 2 | 3% | 9 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 199 rounds): 116768 melee ticks, 37681 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 47 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (199 rounds): longest scan gap while four or more were alive 47 ticks (199 rounds over 8); rounds whose longest gap at any count was over 8: 199; robots dropped as dead without a death event: 0.

Targeting waves (199 rounds): 37946 sent, 33178 reached their opponent, 8228 virtual hits (24.8% of those reached).

## Melee bench: F28

hadur117.Hadur 3.25.1aa against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 195 over 6 battles (32.5 per battle, most in one battle 41). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.4 | 92.1 | 148 / 210 | 1.71 | 19.5% | 26198 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1aa | 1.0 | 19.5% | 148 |
| kid.test.NightFox .2 | 2.0 | 14.8% | 19 |
| uji.Antique 1.0 | 3.0 | 12.1% | 21 |
| qohnil.blot.BlotBot 3.61 | 4.5 | 10.1% | 11 |
| pfvicm.Sobieski 7.2.3b | 4.8 | 10.0% | 4 |
| amk.ChumbaWumba 0.3 | 5.8 | 8.7% | 4 |
| ahr.ice.Ice 1.0.2 | 6.8 | 8.0% | 3 |
| matt.advanced.Katana 1.0 | 8.5 | 6.2% | 0 |
| stelo.PianistNano 1.2 | 8.8 | 5.6% | 0 |
| stelo.Lifestealer 1.0 | 9.7 | 5.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.8 | 90.8 | 24 / 35 | 4075 |
| 2 | 1 | 69.0 | 92.4 | 23 / 35 | 4316 |
| 3 | 1 | 69.4 | 90.5 | 23 / 35 | 4725 |
| 4 | 1 | 70.2 | 94.3 | 26 / 35 | 4652 |
| 5 | 1 | 69.7 | 93.3 | 28 / 35 | 4183 |
| 6 | 1 | 69.2 | 91.1 | 24 / 35 | 4247 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kid.test.NightFox .2 | 91 | 91% |
| uji.Antique 1.0 | 41 | 80% |
| qohnil.blot.BlotBot 3.61 | 19 | 74% |
| pfvicm.Sobieski 7.2.3b | 7 | 100% |
| matt.advanced.Katana 1.0 | 5 | 100% |
| amk.ChumbaWumba 0.3 | 5 | 60% |
| ahr.ice.Ice 1.0.2 | 4 | 50% |
| stelo.PianistNano 1.2 | 1 | 100% |

Hadur died in 62 of 210 rounds, at a mean tick of 761. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| uji.Antique 1.0 | 14 | 23% | 61 |
| pfvicm.Sobieski 7.2.3b | 14 | 23% | 22 |
| kid.test.NightFox .2 | 12 | 19% | 47 |
| qohnil.blot.BlotBot 3.61 | 7 | 11% | 26 |
| amk.ChumbaWumba 0.3 | 7 | 11% | 16 |
| matt.advanced.Katana 1.0 | 3 | 5% | 14 |
| ahr.ice.Ice 1.0.2 | 3 | 5% | 13 |
| stelo.PianistNano 1.2 | 2 | 3% | 8 |
| stelo.Lifestealer 1.0 | 0 | 0% | 2 |

Posture (Hadur's M records, 200 rounds): 130803 melee ticks, 46279 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 67 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (200 rounds): longest scan gap while four or more were alive 38 ticks (200 rounds over 8); rounds whose longest gap at any count was over 8: 200; robots dropped as dead without a death event: 1.

Targeting waves (200 rounds): 43024 sent, 38096 reached their opponent, 5154 virtual hits (13.5% of those reached).

## Melee bench: F29

hadur117.Hadur 3.25.1aa against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 209 over 6 battles (34.8 per battle, most in one battle 39). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.3 | 91.7 | 142 / 210 | 1.75 | 20.5% | 31121 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1aa | 1.0 | 20.5% | 142 |
| zyx.mega.YersiniaPestis 3.1 | 2.2 | 15.3% | 34 |
| deewiant.Anomaly 0.2 | 2.8 | 14.2% | 27 |
| myl.micro.Troodon 1.10 | 4.2 | 12.1% | 3 |
| jok.PheonixM 0.1.2 | 4.8 | 10.5% | 2 |
| ph.melee.ArcherME 0.3 | 6.0 | 8.3% | 0 |
| fullsail.TimbotNoPrediction 1.0 | 7.3 | 6.0% | 0 |
| DBall.Anarchy 0.1 | 7.8 | 5.1% | 2 |
| ap.Frederick 1.1 | 9.3 | 4.3% | 0 |
| jangs.ns51 1.0 | 9.5 | 3.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.0 | 87.0 | 21 / 35 | 4958 |
| 2 | 1 | 72.6 | 96.5 | 28 / 35 | 5406 |
| 3 | 1 | 72.2 | 94.3 | 26 / 35 | 5219 |
| 4 | 1 | 70.7 | 89.8 | 19 / 35 | 5127 |
| 5 | 1 | 71.1 | 91.4 | 22 / 35 | 5179 |
| 6 | 1 | 71.5 | 91.1 | 26 / 35 | 5232 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| deewiant.Anomaly 0.2 | 65 | 85% |
| zyx.mega.YersiniaPestis 3.1 | 59 | 81% |
| myl.micro.Troodon 1.10 | 23 | 96% |
| jok.PheonixM 0.1.2 | 14 | 100% |
| ap.Frederick 1.1 | 2 | 100% |
| ph.melee.ArcherME 0.3 | 1 | 100% |

Hadur died in 69 of 210 rounds, at a mean tick of 932. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| deewiant.Anomaly 0.2 | 30 | 43% | 88 |
| zyx.mega.YersiniaPestis 3.1 | 23 | 33% | 78 |
| myl.micro.Troodon 1.10 | 9 | 13% | 18 |
| jok.PheonixM 0.1.2 | 4 | 6% | 16 |
| ph.melee.ArcherME 0.3 | 2 | 3% | 5 |
| DBall.Anarchy 0.1 | 1 | 1% | 2 |
| fullsail.TimbotNoPrediction 1.0 | 0 | 0% | 3 |

Posture (Hadur's M records, 200 rounds): 167039 melee ticks, 73072 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 41 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (200 rounds): longest scan gap while four or more were alive 41 ticks (200 rounds over 8); rounds whose longest gap at any count was over 8: 200; robots dropped as dead without a death event: 0.

Targeting waves (200 rounds): 51889 sent, 46980 reached their opponent, 6667 virtual hits (14.2% of those reached).

## Melee bench: F30

hadur117.Hadur 3.25.1aa against 8 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 182 over 6 battles (30.3 per battle, most in one battle 36). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.1 | 83.9 | 94 / 210 | 2.29 | 19.4% | 26752 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1aa | 1.0 | 19.4% | 94 |
| darkcanuck.B26354 1.06 | 2.3 | 15.2% | 53 |
| oog.melee.Capulet 1.2 | 3.0 | 14.3% | 27 |
| stelo.PastFuture 2.3.2 | 3.7 | 14.0% | 19 |
| intruder.PrairieWolf 2.61 | 5.5 | 9.5% | 6 |
| tripphippy.Alice 1.1 | 5.7 | 9.5% | 8 |
| ntc.Opposite 1.5 | 7.2 | 7.9% | 0 |
| fowl3628800.LightningBolt 2.6.0 | 7.7 | 7.0% | 3 |
| GarmBox.Anger 1.0 | 9.0 | 3.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 66.3 | 83.6 | 15 / 35 | 4212 |
| 2 | 1 | 68.4 | 87.9 | 19 / 35 | 4443 |
| 3 | 1 | 68.7 | 86.8 | 17 / 35 | 4901 |
| 4 | 1 | 66.2 | 78.6 | 12 / 35 | 4399 |
| 5 | 1 | 66.3 | 82.1 | 13 / 35 | 4470 |
| 6 | 1 | 66.9 | 84.3 | 18 / 35 | 4327 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| oog.melee.Capulet 1.2 | 42 | 67% |
| darkcanuck.B26354 1.06 | 40 | 55% |
| stelo.PastFuture 2.3.2 | 27 | 67% |
| intruder.PrairieWolf 2.61 | 14 | 64% |
| tripphippy.Alice 1.1 | 10 | 90% |
| fowl3628800.LightningBolt 2.6.0 | 8 | 75% |
| ntc.Opposite 1.5 | 2 | 100% |

Hadur died in 116 of 210 rounds, at a mean tick of 947. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| darkcanuck.B26354 1.06 | 41 | 35% | 64 |
| oog.melee.Capulet 1.2 | 26 | 22% | 53 |
| stelo.PastFuture 2.3.2 | 21 | 18% | 40 |
| tripphippy.Alice 1.1 | 10 | 9% | 21 |
| intruder.PrairieWolf 2.61 | 9 | 8% | 19 |
| fowl3628800.LightningBolt 2.6.0 | 5 | 4% | 8 |
| ntc.Opposite 1.5 | 4 | 3% | 5 |

Posture (Hadur's M records, 200 rounds): 161232 melee ticks, 52340 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 79 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (200 rounds): longest scan gap while four or more were alive 79 ticks (200 rounds over 8); rounds whose longest gap at any count was over 8: 200; robots dropped as dead without a death event: 0.

Targeting waves (200 rounds): 45899 sent, 41491 reached their opponent, 6845 virtual hits (16.5% of those reached).

## Melee bench: F31

hadur117.Hadur 3.25.1aa against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 183 over 6 battles (30.5 per battle, most in one battle 36). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.7 | 83.3 | 86 / 210 | 2.50 | 17.2% | 24598 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| abc.Shadow 3.84i | 1.3 | 18.0% | 82 |
| hadur117.Hadur 3.25.1aa | 1.7 | 17.2% | 86 |
| gh.mini.Griezel 0.2 | 3.0 | 12.8% | 25 |
| d414.nano.Quantum 1.0.0 | 4.5 | 11.0% | 8 |
| spinnercat.micro.Tyger 0.1 | 4.7 | 11.0% | 8 |
| gh.nano.Grofvuil 0.2 | 6.2 | 8.2% | 2 |
| timmit.nano.TimDog 0.33 | 7.5 | 6.8% | 0 |
| fm.mammillarias 1.3 | 7.7 | 5.6% | 0 |
| Gecko.ultimateGeckoBot 1.0 | 9.2 | 4.7% | 1 |
| tlp.ThreeLeggedPig 1 | 9.3 | 4.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 66.6 | 80.3 | 15 / 35 | 4249 |
| 2 | 1 | 67.8 | 85.7 | 17 / 35 | 4270 |
| 3 | 2 | 65.1 | 80.3 | 12 / 35 | 3753 |
| 4 | 2 | 66.4 | 82.5 | 14 / 35 | 3984 |
| 5 | 2 | 66.9 | 83.5 | 13 / 35 | 4333 |
| 6 | 1 | 67.2 | 87.3 | 15 / 35 | 4009 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| abc.Shadow 3.84i | 74 | 59% |
| gh.mini.Griezel 0.2 | 34 | 74% |
| d414.nano.Quantum 1.0.0 | 9 | 67% |
| spinnercat.micro.Tyger 0.1 | 5 | 100% |
| timmit.nano.TimDog 0.33 | 3 | 100% |
| gh.nano.Grofvuil 0.2 | 2 | 100% |
| tlp.ThreeLeggedPig 1 | 1 | 100% |

Hadur died in 125 of 210 rounds, at a mean tick of 873. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| abc.Shadow 3.84i | 58 | 46% | 104 |
| gh.mini.Griezel 0.2 | 33 | 26% | 54 |
| d414.nano.Quantum 1.0.0 | 14 | 11% | 19 |
| spinnercat.micro.Tyger 0.1 | 7 | 6% | 11 |
| gh.nano.Grofvuil 0.2 | 5 | 4% | 8 |
| timmit.nano.TimDog 0.33 | 4 | 3% | 8 |
| fm.mammillarias 1.3 | 1 | 1% | 2 |
| tlp.ThreeLeggedPig 1 | 1 | 1% | 2 |
| Gecko.ultimateGeckoBot 1.0 | 1 | 1% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 198 rounds): 152302 melee ticks, 43920 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 39 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (198 rounds): longest scan gap while four or more were alive 39 ticks (198 rounds over 8); rounds whose longest gap at any count was over 8: 198; robots dropped as dead without a death event: 1.

Targeting waves (198 rounds): 47534 sent, 42711 reached their opponent, 6786 virtual hits (15.9% of those reached).

## Melee bench: F32

hadur117.Hadur 3.25.1aa against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 226 over 6 battles (37.7 per battle, most in one battle 40). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.4 | 91.2 | 146 / 210 | 1.79 | 19.6% | 29970 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1aa | 1.0 | 19.6% | 146 |
| kawigi.sbf.FloodHT 0.9.2 | 2.0 | 14.4% | 31 |
| apc.botM 3.0 | 3.0 | 12.1% | 13 |
| lxx.ConceptA 0.8 | 4.3 | 10.1% | 3 |
| vjik.UnViolation 1.1 | 5.0 | 9.7% | 11 |
| bayen.UbaMicro 1.4 | 6.2 | 8.7% | 2 |
| yk.JahMicro 1.0 | 7.7 | 6.8% | 2 |
| panzer.Panzer 0.2 | 7.8 | 6.9% | 0 |
| conscience.Electron 1.3g | 8.2 | 6.6% | 2 |
| donjezza.Jezza 1.0 | 9.8 | 5.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.6 | 96.2 | 28 / 35 | 4757 |
| 2 | 1 | 68.4 | 87.9 | 22 / 35 | 4912 |
| 3 | 1 | 69.0 | 90.2 | 23 / 35 | 4754 |
| 4 | 1 | 69.6 | 91.4 | 23 / 35 | 5245 |
| 5 | 1 | 68.9 | 89.2 | 23 / 35 | 5134 |
| 6 | 1 | 70.2 | 92.4 | 27 / 35 | 5168 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kawigi.sbf.FloodHT 0.9.2 | 74 | 80% |
| apc.botM 3.0 | 51 | 80% |
| lxx.ConceptA 0.8 | 12 | 92% |
| bayen.UbaMicro 1.4 | 10 | 100% |
| vjik.UnViolation 1.1 | 10 | 80% |
| yk.JahMicro 1.0 | 8 | 88% |
| donjezza.Jezza 1.0 | 6 | 100% |
| conscience.Electron 1.3g | 2 | 100% |
| panzer.Panzer 0.2 | 1 | 100% |

Hadur died in 65 of 210 rounds, at a mean tick of 697. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kawigi.sbf.FloodHT 0.9.2 | 18 | 28% | 72 |
| apc.botM 3.0 | 18 | 28% | 61 |
| lxx.ConceptA 0.8 | 13 | 20% | 23 |
| vjik.UnViolation 1.1 | 6 | 9% | 20 |
| panzer.Panzer 0.2 | 3 | 5% | 5 |
| conscience.Electron 1.3g | 3 | 5% | 4 |
| bayen.UbaMicro 1.4 | 2 | 3% | 14 |
| yk.JahMicro 1.0 | 2 | 3% | 6 |
| donjezza.Jezza 1.0 | 0 | 0% | 4 |

Posture (Hadur's M records, 198 rounds): 124078 melee ticks, 51170 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 42 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (198 rounds): longest scan gap while four or more were alive 42 ticks (198 rounds over 8); rounds whose longest gap at any count was over 8: 198; robots dropped as dead without a death event: 0.

Targeting waves (198 rounds): 40696 sent, 35910 reached their opponent, 6259 virtual hits (17.4% of those reached).

## Melee bench: F33

hadur117.Hadur 3.25.1aa against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 221 over 6 battles (36.8 per battle, most in one battle 46). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.9 | 90.7 | 139 / 210 | 1.84 | 20.4% | 32727 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1aa | 1.0 | 20.4% | 139 |
| maribo.Quester 0.3 | 2.0 | 15.7% | 31 |
| sheldor.melee.nano.NaturalScience 1.2.1 | 3.0 | 12.8% | 24 |
| gre.svman4.Leonidas 1.3.2 | 4.2 | 11.1% | 9 |
| labg.Cataclysm 2.05 | 5.3 | 9.2% | 6 |
| baal.nano.N 1.42 | 5.7 | 9.0% | 1 |
| kinsen.melee.Angsaichmophobia 1.8c | 6.8 | 8.0% | 1 |
| zyx.micro.Ant 1.1 | 8.5 | 5.1% | 0 |
| sanja.First 0.1 | 8.8 | 5.2% | 0 |
| com.blogspot.malinkody.DestrobotMalin 1.0 | 9.7 | 3.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.8 | 95.9 | 30 / 35 | 5899 |
| 2 | 1 | 71.3 | 90.8 | 22 / 35 | 5626 |
| 3 | 1 | 71.1 | 92.1 | 23 / 35 | 5312 |
| 4 | 1 | 70.1 | 87.6 | 22 / 35 | 5304 |
| 5 | 1 | 70.1 | 87.3 | 22 / 35 | 5582 |
| 6 | 1 | 70.0 | 90.5 | 20 / 35 | 5004 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| maribo.Quester 0.3 | 71 | 85% |
| gre.svman4.Leonidas 1.3.2 | 33 | 91% |
| sheldor.melee.nano.NaturalScience 1.2.1 | 33 | 88% |
| labg.Cataclysm 2.05 | 13 | 85% |
| kinsen.melee.Angsaichmophobia 1.8c | 5 | 80% |
| baal.nano.N 1.42 | 3 | 100% |
| com.blogspot.malinkody.DestrobotMalin 1.0 | 1 | 100% |
| zyx.micro.Ant 1.1 | 1 | 100% |

Hadur died in 72 of 210 rounds, at a mean tick of 979. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| maribo.Quester 0.3 | 21 | 29% | 80 |
| sheldor.melee.nano.NaturalScience 1.2.1 | 16 | 22% | 53 |
| gre.svman4.Leonidas 1.3.2 | 13 | 18% | 28 |
| labg.Cataclysm 2.05 | 7 | 10% | 18 |
| kinsen.melee.Angsaichmophobia 1.8c | 7 | 10% | 11 |
| baal.nano.N 1.42 | 5 | 7% | 11 |
| zyx.micro.Ant 1.1 | 2 | 3% | 7 |
| sanja.First 0.1 | 0 | 0% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 199 rounds): 166215 melee ticks, 58570 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 54 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (199 rounds): longest scan gap while four or more were alive 54 ticks (199 rounds over 8); rounds whose longest gap at any count was over 8: 199; robots dropped as dead without a death event: 0.

Targeting waves (199 rounds): 51868 sent, 46875 reached their opponent, 6442 virtual hits (13.7% of those reached).

## Melee bench: F34

hadur117.Hadur 3.25.1aa against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 166 over 6 battles (27.7 per battle, most in one battle 33). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.2 | 90.8 | 127 / 210 | 1.82 | 20.0% | 34794 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1aa | 1.0 | 20.0% | 127 |
| stelo.Spread 0.9 | 2.2 | 16.2% | 47 |
| kid.Gladiator .7.2 | 2.8 | 16.0% | 32 |
| jcs.Seth 1.8 | 4.3 | 10.8% | 4 |
| tcf.Reach 3 | 4.7 | 10.6% | 0 |
| cli.Dancer 1.1 | 6.0 | 8.8% | 0 |
| ratosh.Wesco 1.4 | 7.0 | 7.2% | 1 |
| amk.Punbot.Punbot 0.01 | 8.0 | 4.5% | 0 |
| sample.VelociRobot 1.0 | 9.2 | 3.1% | 0 |
| sample.RamFire 1.0 | 9.8 | 2.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.1 | 90.5 | 23 / 35 | 5830 |
| 2 | 1 | 71.8 | 93.3 | 21 / 35 | 5943 |
| 3 | 1 | 68.8 | 82.5 | 18 / 35 | 5424 |
| 4 | 1 | 71.2 | 92.1 | 19 / 35 | 5612 |
| 5 | 1 | 72.0 | 93.7 | 23 / 35 | 5924 |
| 6 | 1 | 72.0 | 93.0 | 23 / 35 | 6061 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kid.Gladiator .7.2 | 67 | 81% |
| stelo.Spread 0.9 | 66 | 73% |
| jcs.Seth 1.8 | 16 | 100% |
| tcf.Reach 3 | 5 | 100% |
| ratosh.Wesco 1.4 | 3 | 100% |
| cli.Dancer 1.1 | 1 | 100% |

Hadur died in 85 of 210 rounds, at a mean tick of 1029. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| stelo.Spread 0.9 | 33 | 39% | 87 |
| kid.Gladiator .7.2 | 33 | 39% | 80 |
| tcf.Reach 3 | 8 | 9% | 15 |
| jcs.Seth 1.8 | 6 | 7% | 21 |
| cli.Dancer 1.1 | 2 | 2% | 3 |
| ratosh.Wesco 1.4 | 1 | 1% | 2 |
| sample.RamFire 1.0 | 1 | 1% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 198 rounds): 167954 melee ticks, 87748 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 33 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (198 rounds): longest scan gap while four or more were alive 33 ticks (198 rounds over 8); rounds whose longest gap at any count was over 8: 198; robots dropped as dead without a death event: 0.

Targeting waves (198 rounds): 50126 sent, 45251 reached their opponent, 7202 virtual hits (15.9% of those reached).

## Melee bench: F35

hadur117.Hadur 3.25.1aa against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 170 over 6 battles (28.3 per battle, most in one battle 37). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.7 | 84.0 | 75 / 210 | 2.44 | 17.0% | 24842 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| cz.libors.Ogi v1 | 1.2 | 19.0% | 117 |
| hadur117.Hadur 3.25.1aa | 1.8 | 17.0% | 75 |
| gh.mini.Gruwel 0.9 | 3.2 | 13.1% | 10 |
| rz.HawkOnFire 0.1 | 4.3 | 11.3% | 3 |
| dmh.robocode.robot.BlackDeath 9.2 | 4.5 | 11.2% | 6 |
| amk.ShizzleStiX.ShizzleStiX 0.6 | 6.5 | 6.7% | 0 |
| wit.Chuliath 1.0 | 6.5 | 6.9% | 0 |
| myl.nano.KomoriNinja 1.1 | 8.8 | 5.2% | 0 |
| dans.Cinnamon 1.2 | 8.8 | 5.1% | 0 |
| stelo.MyAgileRobot 0.2 | 9.3 | 4.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 65.7 | 82.2 | 7 / 35 | 4105 |
| 2 | 2 | 67.2 | 86.3 | 15 / 35 | 4188 |
| 3 | 1 | 68.6 | 86.7 | 18 / 35 | 4610 |
| 4 | 2 | 66.1 | 81.9 | 10 / 35 | 4079 |
| 5 | 2 | 66.5 | 84.8 | 13 / 35 | 4018 |
| 6 | 2 | 65.8 | 82.2 | 12 / 35 | 3842 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| cz.libors.Ogi v1 | 89 | 46% |
| gh.mini.Gruwel 0.9 | 21 | 71% |
| dmh.robocode.robot.BlackDeath 9.2 | 12 | 92% |
| rz.HawkOnFire 0.1 | 9 | 78% |
| wit.Chuliath 1.0 | 1 | 100% |

Hadur died in 136 of 210 rounds, at a mean tick of 949. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| cz.libors.Ogi v1 | 72 | 53% | 111 |
| gh.mini.Gruwel 0.9 | 21 | 15% | 37 |
| dmh.robocode.robot.BlackDeath 9.2 | 19 | 14% | 31 |
| rz.HawkOnFire 0.1 | 12 | 9% | 15 |
| amk.ShizzleStiX.ShizzleStiX 0.6 | 5 | 4% | 5 |
| wit.Chuliath 1.0 | 3 | 2% | 5 |
| myl.nano.KomoriNinja 1.1 | 2 | 1% | 3 |
| stelo.MyAgileRobot 0.2 | 1 | 1% | 2 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 201 rounds): 138480 melee ticks, 99908 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 31 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (201 rounds): longest scan gap while four or more were alive 31 ticks (201 rounds over 8); rounds whose longest gap at any count was over 8: 201; robots dropped as dead without a death event: 0.

Targeting waves (201 rounds): 42931 sent, 37866 reached their opponent, 5703 virtual hits (15.1% of those reached).

## Melee bench: F36

hadur117.Hadur 3.25.1aa against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 224 over 6 battles (37.3 per battle, most in one battle 48). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.9 | 93.7 | 162 / 210 | 1.57 | 21.5% | 35941 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1aa | 1.0 | 21.5% | 162 |
| alpha.RainingFire 1.0 | 2.5 | 12.4% | 18 |
| bzdp.Pansy 2.1 | 2.7 | 12.2% | 4 |
| bvh.micro.Freya 0.3 | 4.7 | 10.6% | 8 |
| mz.Cork 0.1 | 5.5 | 9.9% | 9 |
| m3thos.Eva02 0.7.1 | 5.7 | 9.6% | 5 |
| bvh.mini.Fenrir 0.39 | 6.0 | 9.4% | 2 |
| squidM.TentalceMeleeNano 1.1 | 8.2 | 5.7% | 1 |
| dl.BetterWalls 1.0 | 8.8 | 5.1% | 0 |
| sample.MyFirstRobot 1.0 | 10.0 | 3.7% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.1 | 94.3 | 29 / 35 | 5993 |
| 2 | 1 | 72.7 | 94.6 | 29 / 35 | 6414 |
| 3 | 1 | 73.0 | 96.8 | 30 / 35 | 6257 |
| 4 | 1 | 71.3 | 92.1 | 26 / 35 | 5658 |
| 5 | 1 | 71.1 | 91.4 | 25 / 35 | 5667 |
| 6 | 1 | 71.3 | 92.7 | 23 / 35 | 5952 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| bzdp.Pansy 2.1 | 49 | 96% |
| bvh.micro.Freya 0.3 | 37 | 97% |
| alpha.RainingFire 1.0 | 32 | 78% |
| mz.Cork 0.1 | 24 | 88% |
| m3thos.Eva02 0.7.1 | 17 | 100% |
| bvh.mini.Fenrir 0.39 | 14 | 86% |
| sample.MyFirstRobot 1.0 | 4 | 75% |
| dl.BetterWalls 1.0 | 1 | 100% |

Hadur died in 48 of 210 rounds, at a mean tick of 857. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| alpha.RainingFire 1.0 | 18 | 38% | 49 |
| mz.Cork 0.1 | 8 | 17% | 36 |
| bzdp.Pansy 2.1 | 7 | 15% | 44 |
| bvh.micro.Freya 0.3 | 4 | 8% | 31 |
| bvh.mini.Fenrir 0.39 | 4 | 8% | 16 |
| m3thos.Eva02 0.7.1 | 2 | 4% | 20 |
| squidM.TentalceMeleeNano 1.1 | 2 | 4% | 5 |
| sample.MyFirstRobot 1.0 | 2 | 4% | 3 |
| dl.BetterWalls 1.0 | 1 | 2% | 5 |

Posture (Hadur's M records, 199 rounds): 141576 melee ticks, 50755 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 48 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (199 rounds): longest scan gap while four or more were alive 48 ticks (199 rounds over 8); rounds whose longest gap at any count was over 8: 199; robots dropped as dead without a death event: 0.

Targeting waves (199 rounds): 47352 sent, 42636 reached their opponent, 8684 virtual hits (20.4% of those reached).

## Melee bench: F37

hadur117.Hadur 3.25.1aa against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 360 over 6 battles (60.0 per battle, most in one battle 67). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.5 | 91.0 | 169 / 210 | 1.81 | 20.1% | 35131 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1aa | 1.0 | 20.1% | 169 |
| germ.TheMind .2 | 2.7 | 10.8% | 7 |
| com.syncleus.robocode.Dreadnaught 0.1 | 4.2 | 10.0% | 5 |
| EBBU.Sim2 1.02 | 5.0 | 9.4% | 3 |
| stelo.UntouchableNano 1.3 | 5.7 | 8.9% | 10 |
| mn.nano.perceptual.Impact 1.3.0 | 6.0 | 8.8% | 3 |
| agrach.Dalek 1.0 | 6.0 | 9.0% | 8 |
| lmk.ACPFinal 0.1 | 7.0 | 8.4% | 2 |
| mb.Beast 0.1 | 7.5 | 8.3% | 2 |
| skm.Ryubot 1.0 | 10.0 | 6.3% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.1 | 92.4 | 27 / 35 | 5347 |
| 2 | 1 | 68.3 | 86.3 | 27 / 35 | 5638 |
| 3 | 1 | 69.9 | 91.1 | 27 / 35 | 6207 |
| 4 | 1 | 71.0 | 95.2 | 32 / 35 | 6077 |
| 5 | 1 | 69.9 | 91.4 | 28 / 35 | 6090 |
| 6 | 1 | 69.0 | 89.2 | 28 / 35 | 5772 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| germ.TheMind .2 | 31 | 100% |
| stelo.UntouchableNano 1.3 | 28 | 86% |
| com.syncleus.robocode.Dreadnaught 0.1 | 24 | 96% |
| agrach.Dalek 1.0 | 23 | 100% |
| mb.Beast 0.1 | 18 | 100% |
| EBBU.Sim2 1.02 | 18 | 94% |
| lmk.ACPFinal 0.1 | 16 | 100% |
| skm.Ryubot 1.0 | 13 | 100% |
| mn.nano.perceptual.Impact 1.3.0 | 4 | 100% |

Hadur died in 41 of 210 rounds, at a mean tick of 401. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| mn.nano.perceptual.Impact 1.3.0 | 12 | 29% | 24 |
| stelo.UntouchableNano 1.3 | 6 | 15% | 32 |
| mb.Beast 0.1 | 6 | 15% | 22 |
| lmk.ACPFinal 0.1 | 6 | 15% | 18 |
| com.syncleus.robocode.Dreadnaught 0.1 | 5 | 12% | 33 |
| EBBU.Sim2 1.02 | 4 | 10% | 27 |
| agrach.Dalek 1.0 | 1 | 2% | 33 |
| germ.TheMind .2 | 1 | 2% | 15 |
| skm.Ryubot 1.0 | 0 | 0% | 4 |

Posture (Hadur's M records, 198 rounds): 92648 melee ticks, 25960 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 112 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (198 rounds): longest scan gap while four or more were alive 112 ticks (198 rounds over 8); rounds whose longest gap at any count was over 8: 198; robots dropped as dead without a death event: 0.

Targeting waves (198 rounds): 30229 sent, 25587 reached their opponent, 7041 virtual hits (27.5% of those reached).

## Melee bench: F38

hadur117.Hadur 3.25.1aa against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 190 over 6 battles (31.7 per battle, most in one battle 40). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.7 | 89.4 | 130 / 210 | 1.96 | 19.4% | 30704 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1aa | 1.0 | 19.4% | 130 |
| justin.Mallais 14.0 | 2.0 | 15.6% | 45 |
| bvh.mini.Freya 0.55 | 3.0 | 13.1% | 13 |
| bts.mega.Gnarly 1.4 | 4.0 | 11.0% | 15 |
| cs.Wren 1.0 | 5.7 | 9.5% | 2 |
| kdf.KoulDestroyer 1.0 | 5.7 | 9.5% | 5 |
| davidalves.net.DuelistNanoMelee 1.01 | 6.8 | 7.8% | 0 |
| kawigi.spare.SpareParts 0.7.6nosnd | 7.8 | 6.5% | 0 |
| bzdp.BoxCar 2.0 | 9.3 | 3.9% | 0 |
| matt.UnderDark3 2.4.34 | 9.7 | 3.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.7 | 88.3 | 21 / 35 | 5320 |
| 2 | 1 | 69.0 | 87.0 | 20 / 35 | 5176 |
| 3 | 1 | 70.7 | 93.3 | 24 / 35 | 4955 |
| 4 | 1 | 69.5 | 90.2 | 23 / 35 | 4746 |
| 5 | 1 | 70.7 | 92.4 | 23 / 35 | 5368 |
| 6 | 1 | 68.4 | 85.1 | 19 / 35 | 5139 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| justin.Mallais 14.0 | 76 | 78% |
| bvh.mini.Freya 0.55 | 31 | 94% |
| bts.mega.Gnarly 1.4 | 31 | 71% |
| kdf.KoulDestroyer 1.0 | 10 | 80% |
| cs.Wren 1.0 | 8 | 100% |
| davidalves.net.DuelistNanoMelee 1.01 | 3 | 100% |
| kawigi.spare.SpareParts 0.7.6nosnd | 1 | 100% |

Hadur died in 81 of 210 rounds, at a mean tick of 746. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| justin.Mallais 14.0 | 35 | 43% | 89 |
| bvh.mini.Freya 0.55 | 19 | 23% | 37 |
| bts.mega.Gnarly 1.4 | 16 | 20% | 43 |
| cs.Wren 1.0 | 5 | 6% | 13 |
| kdf.KoulDestroyer 1.0 | 4 | 5% | 11 |
| davidalves.net.DuelistNanoMelee 1.01 | 1 | 1% | 10 |
| matt.UnderDark3 2.4.34 | 1 | 1% | 3 |
| kawigi.spare.SpareParts 0.7.6nosnd | 0 | 0% | 3 |

Posture (Hadur's M records, 198 rounds): 134284 melee ticks, 39956 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 52 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (198 rounds): longest scan gap while four or more were alive 52 ticks (198 rounds over 8); rounds whose longest gap at any count was over 8: 198; robots dropped as dead without a death event: 1.

Targeting waves (198 rounds): 43018 sent, 37860 reached their opponent, 7472 virtual hits (19.7% of those reached).

## Melee bench: F39

hadur117.Hadur 3.25.1aa against 8 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 168 over 6 battles (28.0 per battle, most in one battle 37). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.7 | 93.8 | 161 / 210 | 1.50 | 23.4% | 35896 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1aa | 1.0 | 23.4% | 161 |
| bvh.fry.Freya 0.82 | 2.0 | 16.0% | 16 |
| az.Ololobot 0.2.4 | 3.0 | 13.9% | 28 |
| winamp32.micro.MicroMacro 1.0 | 4.3 | 9.6% | 1 |
| apollokidd.ApolloKidd 0.9 | 5.3 | 8.9% | 1 |
| gimp.GimpBot 0.1 | 6.2 | 8.0% | 0 |
| stelo.SoRobotNanoMelee 1.2 | 6.3 | 8.0% | 2 |
| whitesquare.robots.SkynetAdvanced 1.1 | 8.0 | 6.4% | 0 |
| dcs.Eater_of_Worlds 1.1.3-A | 8.8 | 5.7% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.0 | 95.7 | 28 / 35 | 5849 |
| 2 | 1 | 72.6 | 97.5 | 29 / 35 | 6232 |
| 3 | 1 | 72.0 | 91.8 | 27 / 35 | 6444 |
| 4 | 1 | 72.6 | 96.8 | 29 / 35 | 6171 |
| 5 | 1 | 70.1 | 89.6 | 25 / 35 | 5345 |
| 6 | 1 | 71.0 | 91.4 | 23 / 35 | 5855 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| az.Ololobot 0.2.4 | 79 | 80% |
| bvh.fry.Freya 0.82 | 75 | 89% |
| winamp32.micro.MicroMacro 1.0 | 10 | 90% |
| stelo.SoRobotNanoMelee 1.2 | 8 | 100% |
| apollokidd.ApolloKidd 0.9 | 7 | 100% |
| gimp.GimpBot 0.1 | 5 | 100% |
| whitesquare.robots.SkynetAdvanced 1.1 | 2 | 100% |

Hadur died in 51 of 210 rounds, at a mean tick of 1127. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| az.Ololobot 0.2.4 | 24 | 47% | 92 |
| bvh.fry.Freya 0.82 | 16 | 31% | 59 |
| winamp32.micro.MicroMacro 1.0 | 5 | 10% | 19 |
| gimp.GimpBot 0.1 | 3 | 6% | 14 |
| apollokidd.ApolloKidd 0.9 | 2 | 4% | 10 |
| whitesquare.robots.SkynetAdvanced 1.1 | 1 | 2% | 7 |
| stelo.SoRobotNanoMelee 1.2 | 0 | 0% | 8 |
| dcs.Eater_of_Worlds 1.1.3-A | 0 | 0% | 1 |

Posture (Hadur's M records, 198 rounds): 147751 melee ticks, 87232 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 40 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (198 rounds): longest scan gap while four or more were alive 40 ticks (198 rounds over 8); rounds whose longest gap at any count was over 8: 198; robots dropped as dead without a death event: 0.

Targeting waves (198 rounds): 43048 sent, 38759 reached their opponent, 6996 virtual hits (18.1% of those reached).

## Melee bench: F40

hadur117.Hadur 3.25.1aa against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 255 over 6 battles (42.5 per battle, most in one battle 50). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.5 | 91.4 | 153 / 210 | 1.78 | 20.9% | 34622 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1aa | 1.0 | 20.9% | 153 |
| kawigi.mini.Coriantumr 1.1 | 2.0 | 14.5% | 28 |
| kano.gamma.KanoGamma 1.8 | 3.7 | 12.0% | 12 |
| Polkwane.SmashMelee 1.0 | 4.3 | 10.5% | 9 |
| mz.AntiGrav 1.0 | 4.3 | 10.8% | 3 |
| stelo.Randomness 1.0 | 6.3 | 9.1% | 3 |
| alpha.BlackIce 1.0 | 6.3 | 9.0% | 2 |
| amk.superstrike.SuperStrike 0.3 | 8.0 | 6.6% | 0 |
| testantiswapgun.AntiSwap 1.0 | 9.2 | 3.6% | 0 |
| sample.Corners 1.0 | 9.8 | 2.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.1 | 93.7 | 27 / 35 | 5908 |
| 2 | 1 | 70.4 | 87.6 | 21 / 35 | 5713 |
| 3 | 1 | 72.5 | 94.3 | 29 / 35 | 5898 |
| 4 | 1 | 71.3 | 91.7 | 23 / 35 | 5561 |
| 5 | 1 | 70.1 | 86.3 | 23 / 35 | 5637 |
| 6 | 1 | 72.9 | 94.6 | 30 / 35 | 5905 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kawigi.mini.Coriantumr 1.1 | 67 | 85% |
| kano.gamma.KanoGamma 1.8 | 39 | 90% |
| mz.AntiGrav 1.0 | 27 | 96% |
| Polkwane.SmashMelee 1.0 | 16 | 94% |
| stelo.Randomness 1.0 | 13 | 92% |
| alpha.BlackIce 1.0 | 6 | 100% |
| amk.superstrike.SuperStrike 0.3 | 2 | 100% |

Hadur died in 57 of 210 rounds, at a mean tick of 782. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kawigi.mini.Coriantumr 1.1 | 17 | 30% | 58 |
| kano.gamma.KanoGamma 1.8 | 15 | 26% | 55 |
| Polkwane.SmashMelee 1.0 | 10 | 18% | 30 |
| amk.superstrike.SuperStrike 0.3 | 5 | 9% | 11 |
| mz.AntiGrav 1.0 | 4 | 7% | 20 |
| stelo.Randomness 1.0 | 3 | 5% | 27 |
| alpha.BlackIce 1.0 | 3 | 5% | 8 |
| sample.Corners 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 199 rounds): 144102 melee ticks, 45321 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 136 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (199 rounds): longest scan gap while four or more were alive 136 ticks (199 rounds over 8); rounds whose longest gap at any count was over 8: 199; robots dropped as dead without a death event: 0.

Targeting waves (199 rounds): 47000 sent, 42067 reached their opponent, 8337 virtual hits (19.8% of those reached).

## Melee bench: F41

hadur117.Hadur 3.25.1aa against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 148 over 6 battles (24.7 per battle, most in one battle 29). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.3 | 88.4 | 121 / 210 | 2.05 | 18.8% | 27832 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1aa | 1.0 | 18.8% | 121 |
| eem.EvBotNG v12.8 | 2.0 | 15.8% | 55 |
| ary.Swarm 1.1 | 3.2 | 13.6% | 13 |
| lessonz.robocode.Oz 0.5.0 | 3.8 | 12.3% | 14 |
| simonton.nano.MeleeSeed 1.8 | 5.0 | 10.8% | 6 |
| shrub.Silver v048 | 6.0 | 8.9% | 1 |
| zyx.nano.Ant 1.1 | 7.3 | 6.8% | 0 |
| stelo.Mirror 1.1 | 8.2 | 5.7% | 0 |
| jsal.Jsalbot 1.0 | 8.5 | 5.2% | 0 |
| acogdev.alpha 0.2 | 10.0 | 2.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.0 | 90.2 | 24 / 35 | 4806 |
| 2 | 1 | 69.5 | 89.2 | 20 / 35 | 4686 |
| 3 | 1 | 68.9 | 86.7 | 22 / 35 | 4472 |
| 4 | 1 | 69.5 | 90.2 | 19 / 35 | 4444 |
| 5 | 1 | 69.4 | 88.9 | 21 / 35 | 4738 |
| 6 | 1 | 68.3 | 85.1 | 15 / 35 | 4686 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.EvBotNG v12.8 | 71 | 76% |
| ary.Swarm 1.1 | 32 | 88% |
| lessonz.robocode.Oz 0.5.0 | 31 | 84% |
| simonton.nano.MeleeSeed 1.8 | 11 | 91% |
| stelo.Mirror 1.1 | 2 | 100% |
| shrub.Silver v048 | 1 | 100% |

Hadur died in 89 of 210 rounds, at a mean tick of 865. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.EvBotNG v12.8 | 42 | 47% | 96 |
| lessonz.robocode.Oz 0.5.0 | 17 | 19% | 37 |
| ary.Swarm 1.1 | 15 | 17% | 36 |
| simonton.nano.MeleeSeed 1.8 | 9 | 10% | 22 |
| shrub.Silver v048 | 4 | 4% | 11 |
| stelo.Mirror 1.1 | 1 | 1% | 3 |
| zyx.nano.Ant 1.1 | 1 | 1% | 2 |
| jsal.Jsalbot 1.0 | 0 | 0% | 2 |

Posture (Hadur's M records, 199 rounds): 148484 melee ticks, 62261 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 88 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (199 rounds): longest scan gap while four or more were alive 88 ticks (199 rounds over 8); rounds whose longest gap at any count was over 8: 199; robots dropped as dead without a death event: 0.

Targeting waves (199 rounds): 47757 sent, 42758 reached their opponent, 6163 virtual hits (14.4% of those reached).

## Melee bench: F42

hadur117.Hadur 3.25.1aa against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 4 other Robocode JVMs running (hadur.bench.MeleeRunner x4), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 159 over 6 battles (26.5 per battle, most in one battle 32). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.8 | 93.1 | 156 / 210 | 1.62 | 21.1% | 37336 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1aa | 1.0 | 21.1% | 156 |
| wompi.Wallaby 5.1 | 2.0 | 15.1% | 27 |
| maribo.mini.MiniQuester 0.1 | 3.3 | 13.3% | 10 |
| ara.Shera 0.88 | 3.7 | 12.8% | 16 |
| amz.NanoClone 1.41 | 5.0 | 8.8% | 1 |
| dsw.StaticD 1.0 | 6.3 | 7.1% | 0 |
| maribo.IotaCT 1.1 | 7.0 | 6.3% | 0 |
| stelo.MirrorMicro 1.0 | 7.7 | 5.9% | 0 |
| mme.NikeEnhanced 2.0 | 9.2 | 5.1% | 0 |
| de.simpleworks.robocode.bots.swiBot 1.1 | 9.8 | 4.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.4 | 95.9 | 27 / 35 | 6153 |
| 2 | 1 | 70.4 | 89.5 | 23 / 35 | 5906 |
| 3 | 1 | 71.3 | 93.0 | 25 / 35 | 5997 |
| 4 | 1 | 71.0 | 89.8 | 24 / 35 | 6252 |
| 5 | 1 | 72.4 | 93.0 | 25 / 35 | 6482 |
| 6 | 1 | 73.1 | 97.1 | 32 / 35 | 6546 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| wompi.Wallaby 5.1 | 97 | 93% |
| maribo.mini.MiniQuester 0.1 | 38 | 87% |
| ara.Shera 0.88 | 30 | 87% |
| dsw.StaticD 1.0 | 5 | 100% |
| stelo.MirrorMicro 1.0 | 1 | 100% |
| amz.NanoClone 1.41 | 1 | 100% |

Hadur died in 54 of 210 rounds, at a mean tick of 897. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| wompi.Wallaby 5.1 | 22 | 41% | 100 |
| ara.Shera 0.88 | 19 | 35% | 45 |
| maribo.mini.MiniQuester 0.1 | 10 | 19% | 47 |
| stelo.MirrorMicro 1.0 | 2 | 4% | 4 |
| maribo.IotaCT 1.1 | 1 | 2% | 3 |
| dsw.StaticD 1.0 | 0 | 0% | 9 |
| mme.NikeEnhanced 2.0 | 0 | 0% | 1 |
| amz.NanoClone 1.41 | 0 | 0% | 1 |

Posture (Hadur's M records, 200 rounds): 162351 melee ticks, 52967 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 48 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (200 rounds): longest scan gap while four or more were alive 48 ticks (200 rounds over 8); rounds whose longest gap at any count was over 8: 200; robots dropped as dead without a death event: 0.

Targeting waves (200 rounds): 49496 sent, 44598 reached their opponent, 8196 virtual hits (18.4% of those reached).

## Melee bench: F43

hadur117.Hadur 3.25.1aa against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 155 over 6 battles (25.8 per battle, most in one battle 35). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.5 | 82.2 | 59 / 210 | 2.60 | 17.0% | 27248 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| jk.melee.Neuromancer 7.12 | 1.0 | 20.1% | 122 |
| hadur117.Hadur 3.25.1aa | 2.0 | 17.0% | 59 |
| brainfade.melee.Dusk 0.44 | 3.3 | 12.7% | 21 |
| dummy.micro.Sparrow 2.5 | 3.8 | 11.3% | 6 |
| wcsv.melee.EngineerMelee 0.1 | 5.0 | 10.5% | 1 |
| Krabb.akim2.Akim2 1.1b | 5.8 | 9.7% | 3 |
| jab.DiamondStealer 5 | 7.3 | 7.4% | 0 |
| mz.NanoGod 2.02 | 7.7 | 7.3% | 0 |
| cvt.Firsty 1.0 | 9.0 | 3.7% | 0 |
| sample.SittingDuck 1.0 | 10.0 | 0.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 68.0 | 84.1 | 9 / 35 | 4540 |
| 2 | 2 | 67.3 | 81.3 | 8 / 35 | 4541 |
| 3 | 2 | 69.0 | 85.7 | 15 / 35 | 4794 |
| 4 | 2 | 68.7 | 84.8 | 13 / 35 | 4829 |
| 5 | 2 | 65.5 | 78.4 | 5 / 35 | 4120 |
| 6 | 2 | 66.7 | 78.7 | 9 / 35 | 4424 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| jk.melee.Neuromancer 7.12 | 86 | 40% |
| brainfade.melee.Dusk 0.44 | 19 | 68% |
| dummy.micro.Sparrow 2.5 | 10 | 70% |
| wcsv.melee.EngineerMelee 0.1 | 4 | 100% |
| jab.DiamondStealer 5 | 1 | 100% |

Hadur died in 153 of 210 rounds, at a mean tick of 1407. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| jk.melee.Neuromancer 7.12 | 86 | 56% | 122 |
| brainfade.melee.Dusk 0.44 | 29 | 19% | 42 |
| dummy.micro.Sparrow 2.5 | 13 | 8% | 17 |
| wcsv.melee.EngineerMelee 0.1 | 10 | 7% | 13 |
| mz.NanoGod 2.02 | 6 | 4% | 6 |
| Krabb.akim2.Akim2 1.1b | 4 | 3% | 6 |
| jab.DiamondStealer 5 | 3 | 2% | 4 |
2 death(s) with no robot to name.

Posture (Hadur's M records, 200 rounds): 153969 melee ticks, 163938 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 34 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (200 rounds): longest scan gap while four or more were alive 34 ticks (200 rounds over 8); rounds whose longest gap at any count was over 8: 200; robots dropped as dead without a death event: 3.

Targeting waves (200 rounds): 47307 sent, 42271 reached their opponent, 6711 virtual hits (15.9% of those reached).

## Melee bench: F44

hadur117.Hadur 3.25.1aa against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 175 over 6 battles (29.2 per battle, most in one battle 38). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.4 | 94.4 | 164 / 210 | 1.50 | 21.8% | 37644 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1aa | 1.0 | 21.8% | 164 |
| stelo.Liblix 0.3.1 | 2.0 | 15.2% | 34 |
| tzu.TheArtOfWar 1.2 | 3.0 | 13.8% | 8 |
| jwirde.Gort 2.0 | 4.5 | 9.3% | 0 |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 4.8 | 9.2% | 0 |
| stf.PanzerGeneral 0.1 | 6.5 | 7.6% | 0 |
| disan.Chair 2.2.0 | 6.5 | 7.5% | 2 |
| wompi.Quokka 1.6 | 7.7 | 6.8% | 2 |
| amk.jointstrike.JointStrike 0.2 | 9.5 | 4.6% | 0 |
| sample.Crazy 1.0 | 9.5 | 4.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.0 | 95.6 | 29 / 35 | 6501 |
| 2 | 1 | 72.9 | 96.8 | 29 / 35 | 6280 |
| 3 | 1 | 71.5 | 91.1 | 25 / 35 | 6094 |
| 4 | 1 | 71.9 | 92.7 | 25 / 35 | 6060 |
| 5 | 1 | 72.8 | 94.9 | 29 / 35 | 6429 |
| 6 | 1 | 72.6 | 95.6 | 27 / 35 | 6280 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| stelo.Liblix 0.3.1 | 87 | 84% |
| tzu.TheArtOfWar 1.2 | 66 | 92% |
| jwirde.Gort 2.0 | 14 | 100% |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 9 | 100% |
| wompi.Quokka 1.6 | 3 | 67% |
| disan.Chair 2.2.0 | 3 | 100% |
| sample.Crazy 1.0 | 2 | 100% |

Hadur died in 46 of 210 rounds, at a mean tick of 879. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| stelo.Liblix 0.3.1 | 25 | 54% | 100 |
| tzu.TheArtOfWar 1.2 | 13 | 28% | 57 |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 4 | 9% | 11 |
| wompi.Quokka 1.6 | 2 | 4% | 6 |
| jwirde.Gort 2.0 | 1 | 2% | 21 |
| disan.Chair 2.2.0 | 1 | 2% | 6 |
| stf.PanzerGeneral 0.1 | 0 | 0% | 3 |
| amk.jointstrike.JointStrike 0.2 | 0 | 0% | 2 |
| sample.Crazy 1.0 | 0 | 0% | 2 |

Posture (Hadur's M records, 198 rounds): 148138 melee ticks, 58817 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 80 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (198 rounds): longest scan gap while four or more were alive 80 ticks (198 rounds over 8); rounds whose longest gap at any count was over 8: 198; robots dropped as dead without a death event: 0.

Targeting waves (198 rounds): 50128 sent, 45305 reached their opponent, 9005 virtual hits (19.9% of those reached).

## Melee bench: F45

hadur117.Hadur 3.25.1aa against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 229 over 6 battles (38.2 per battle, most in one battle 48). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.2 | 90.2 | 115 / 210 | 1.88 | 20.3% | 34135 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1aa | 1.0 | 20.3% | 115 |
| jje.BagPuss 1.2 | 2.7 | 12.2% | 7 |
| myl.nano.Graviton 1.10 | 3.7 | 11.2% | 3 |
| eem.IWillFireNoBullet v2.8 | 4.0 | 11.0% | 64 |
| sul.Lunar 1.1 | 4.0 | 10.9% | 11 |
| pez.mini.ChironexFleckeri 0.5 | 6.3 | 8.5% | 6 |
| fm.claire 1.7 | 7.0 | 8.3% | 1 |
| hvilela.HVilela 0.9 | 7.3 | 7.9% | 2 |
| wit.Deep7 2.0 | 9.2 | 5.1% | 1 |
| abud.ThirdRobo 1.0 | 9.8 | 4.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.8 | 89.5 | 19 / 35 | 5569 |
| 2 | 1 | 70.1 | 90.8 | 17 / 35 | 5834 |
| 3 | 1 | 72.3 | 93.0 | 23 / 35 | 6148 |
| 4 | 1 | 71.0 | 91.7 | 20 / 35 | 6015 |
| 5 | 1 | 69.1 | 89.5 | 19 / 35 | 5170 |
| 6 | 1 | 69.1 | 86.7 | 17 / 35 | 5399 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.IWillFireNoBullet v2.8 | 73 | 41% |
| jje.BagPuss 1.2 | 31 | 94% |
| sul.Lunar 1.1 | 28 | 86% |
| myl.nano.Graviton 1.10 | 17 | 100% |
| pez.mini.ChironexFleckeri 0.5 | 11 | 73% |
| wit.Deep7 2.0 | 6 | 83% |
| hvilela.HVilela 0.9 | 2 | 50% |
| fm.claire 1.7 | 1 | 100% |

Hadur died in 95 of 210 rounds, at a mean tick of 1675. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.IWillFireNoBullet v2.8 | 52 | 55% | 0 |
| jje.BagPuss 1.2 | 12 | 13% | 67 |
| myl.nano.Graviton 1.10 | 10 | 11% | 30 |
| sul.Lunar 1.1 | 9 | 9% | 45 |
| fm.claire 1.7 | 6 | 6% | 14 |
| hvilela.HVilela 0.9 | 2 | 2% | 20 |
| pez.mini.ChironexFleckeri 0.5 | 2 | 2% | 18 |
| wit.Deep7 2.0 | 1 | 1% | 9 |
| abud.ThirdRobo 1.0 | 1 | 1% | 1 |

Posture (Hadur's M records, 197 rounds): 192922 melee ticks, 100238 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 55 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (197 rounds): longest scan gap while four or more were alive 55 ticks (197 rounds over 8); rounds whose longest gap at any count was over 8: 197; robots dropped as dead without a death event: 0.

Targeting waves (197 rounds): 57843 sent, 53058 reached their opponent, 7396 virtual hits (13.9% of those reached).

## Melee bench: F46

hadur117.Hadur 3.25.1aa against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 138 over 6 battles (23.0 per battle, most in one battle 29). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.0 | 84.9 | 76 / 210 | 2.36 | 17.2% | 26590 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1aa | 1.5 | 17.2% | 76 |
| kc.mini.Mirage 0.2 | 1.7 | 17.1% | 57 |
| rsalesc.melee.Medina 0.4.5 | 2.8 | 16.0% | 65 |
| mz.MicroSheep 1.0 | 4.5 | 10.4% | 3 |
| cx.Princess 1.0 | 5.0 | 9.7% | 7 |
| sadoner.killer 0.2 | 5.5 | 9.5% | 2 |
| arthord.NanoSatanMelee Beta | 7.3 | 6.7% | 0 |
| jeremyreeder.collective.Prophet 5 | 7.8 | 5.6% | 0 |
| kurios.DOSexe .9a | 8.8 | 4.9% | 0 |
| mbro.Detektor3 0.1.1 | 10.0 | 3.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.5 | 87.9 | 18 / 35 | 4595 |
| 2 | 1 | 66.7 | 86.0 | 12 / 35 | 4215 |
| 3 | 2 | 66.6 | 83.5 | 9 / 35 | 4484 |
| 4 | 2 | 66.7 | 83.2 | 9 / 35 | 4661 |
| 5 | 2 | 65.6 | 83.2 | 14 / 35 | 4026 |
| 6 | 1 | 67.8 | 85.7 | 14 / 35 | 4609 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kc.mini.Mirage 0.2 | 69 | 62% |
| rsalesc.melee.Medina 0.4.5 | 37 | 51% |
| cx.Princess 1.0 | 13 | 77% |
| arthord.NanoSatanMelee Beta | 3 | 100% |
| mz.MicroSheep 1.0 | 2 | 50% |

Hadur died in 134 of 210 rounds, at a mean tick of 976. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kc.mini.Mirage 0.2 | 59 | 44% | 95 |
| rsalesc.melee.Medina 0.4.5 | 45 | 34% | 70 |
| mz.MicroSheep 1.0 | 12 | 9% | 15 |
| sadoner.killer 0.2 | 8 | 6% | 9 |
| cx.Princess 1.0 | 5 | 4% | 12 |
| arthord.NanoSatanMelee Beta | 2 | 1% | 4 |
| kurios.DOSexe .9a | 2 | 1% | 2 |
| jeremyreeder.collective.Prophet 5 | 1 | 1% | 2 |
| mbro.Detektor3 0.1.1 | 0 | 0% | 1 |

Posture (Hadur's M records, 200 rounds): 157512 melee ticks, 59579 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 44 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (200 rounds): longest scan gap while four or more were alive 44 ticks (200 rounds over 8); rounds whose longest gap at any count was over 8: 200; robots dropped as dead without a death event: 0.

Targeting waves (200 rounds): 43926 sent, 38920 reached their opponent, 5478 virtual hits (14.1% of those reached).

