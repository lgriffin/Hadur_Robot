# Bench suite: melee-census-317.txt

## Melee bench: F01

hadur117.Hadur 3.25.1bb against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 260 over 6 battles (43.3 per battle, most in one battle 48). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.9 | 89.7 | 120 / 210 | 1.93 | 19.3% | 33821 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1bb | 1.2 | 19.3% | 120 |
| voidious.Diamond 1.8.28 | 1.8 | 18.6% | 76 |
| sgp.JollyNinja 3.53 | 3.8 | 11.3% | 8 |
| simonton.nano.WeekendObsession_Melee 1.0 | 4.5 | 11.0% | 2 |
| mz.MicroGodMelee 1 | 4.7 | 10.3% | 2 |
| lorneswork.Predator 1.0 | 5.0 | 9.7% | 2 |
| adt.Ar2 1.0 | 7.0 | 7.0% | 0 |
| kawigi.sbf.FloodSonnet 0.9 | 8.2 | 5.3% | 0 |
| skm.butterfly 1.0 | 8.8 | 4.6% | 0 |
| mym.EdgeStalker 1.0 | 10.0 | 2.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.1 | 87.9 | 21 / 35 | 5645 |
| 2 | 1 | 71.2 | 94.9 | 23 / 35 | 5890 |
| 3 | 2 | 68.8 | 88.6 | 17 / 35 | 5271 |
| 4 | 1 | 69.8 | 89.5 | 19 / 35 | 5646 |
| 5 | 1 | 70.0 | 90.8 | 22 / 35 | 5605 |
| 6 | 1 | 69.5 | 86.3 | 18 / 35 | 5764 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| voidious.Diamond 1.8.28 | 129 | 65% |
| sgp.JollyNinja 3.53 | 21 | 86% |
| mz.MicroGodMelee 1 | 10 | 100% |
| lorneswork.Predator 1.0 | 5 | 80% |
| simonton.nano.WeekendObsession_Melee 1.0 | 5 | 80% |

Hadur died in 90 of 210 rounds, at a mean tick of 1232. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| voidious.Diamond 1.8.28 | 52 | 58% | 137 |
| sgp.JollyNinja 3.53 | 13 | 14% | 30 |
| lorneswork.Predator 1.0 | 10 | 11% | 15 |
| simonton.nano.WeekendObsession_Melee 1.0 | 6 | 7% | 8 |
| mz.MicroGodMelee 1 | 5 | 6% | 13 |
| adt.Ar2 1.0 | 2 | 2% | 3 |
| skm.butterfly 1.0 | 1 | 1% | 1 |
| kawigi.sbf.FloodSonnet 0.9 | 1 | 1% | 1 |

Posture (Hadur's M records, 199 rounds): 134954 melee ticks, 249434 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 105 ticks; 104 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (199 rounds): longest scan gap while four or more were alive 105 ticks (199 rounds over 8); rounds whose longest gap at any count was over 8: 199; robots dropped as dead without a death event: 0.

Targeting waves (199 rounds): 42855 sent, 37867 reached their opponent, 7331 virtual hits (19.4% of those reached).

## Melee bench: F02

hadur117.Hadur 3.25.1bb against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 388 over 6 battles (64.7 per battle, most in one battle 72). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.7 | 87.7 | 126 / 210 | 2.11 | 19.6% | 33145 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1bb | 1.0 | 19.6% | 126 |
| pulsar.PulsarMax 0.8.9 | 2.3 | 13.8% | 44 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 2.7 | 13.1% | 15 |
| lrem.micro.SpikeSoldier 0.4 | 4.0 | 11.6% | 2 |
| com.cohesiva.robocode.ManOwaR 1.0 | 5.2 | 10.1% | 9 |
| fnc.bandit.Bandit 5.2.0 | 6.3 | 8.0% | 1 |
| Noran.BitchingElk 0.054 | 6.5 | 7.9% | 10 |
| sch.Simone 0.3d | 8.3 | 6.7% | 2 |
| stelo.PatternRobot 1.0 | 8.8 | 5.4% | 2 |
| fullsail.SweetTea 1.1 | 9.8 | 3.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 67.4 | 78.7 | 19 / 35 | 5109 |
| 2 | 1 | 68.9 | 84.1 | 21 / 35 | 5482 |
| 3 | 1 | 71.9 | 92.4 | 26 / 35 | 6338 |
| 4 | 1 | 70.3 | 92.7 | 23 / 35 | 5210 |
| 5 | 1 | 69.5 | 86.7 | 18 / 35 | 5546 |
| 6 | 1 | 70.2 | 91.4 | 19 / 35 | 5460 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| pulsar.PulsarMax 0.8.9 | 55 | 56% |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 41 | 90% |
| com.cohesiva.robocode.ManOwaR 1.0 | 16 | 88% |
| lrem.micro.SpikeSoldier 0.4 | 15 | 100% |
| Noran.BitchingElk 0.054 | 12 | 83% |
| sch.Simone 0.3d | 11 | 82% |
| fnc.bandit.Bandit 5.2.0 | 7 | 100% |
| stelo.PatternRobot 1.0 | 3 | 100% |

Hadur died in 85 of 210 rounds, at a mean tick of 898. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pulsar.PulsarMax 0.8.9 | 35 | 41% | 59 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 16 | 19% | 60 |
| com.cohesiva.robocode.ManOwaR 1.0 | 9 | 11% | 31 |
| lrem.micro.SpikeSoldier 0.4 | 8 | 9% | 17 |
| fnc.bandit.Bandit 5.2.0 | 7 | 8% | 12 |
| Noran.BitchingElk 0.054 | 5 | 6% | 15 |
| sch.Simone 0.3d | 3 | 4% | 12 |
| stelo.PatternRobot 1.0 | 1 | 1% | 4 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 199 rounds): 162164 melee ticks, 47226 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 66 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (199 rounds): longest scan gap while four or more were alive 66 ticks (199 rounds over 8); rounds whose longest gap at any count was over 8: 199; robots dropped as dead without a death event: 0.

Targeting waves (199 rounds): 55623 sent, 50838 reached their opponent, 8511 virtual hits (16.7% of those reached).

## Melee bench: F03

hadur117.Hadur 3.25.1bb against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 5 other Robocode JVMs running (hadur.bench.MeleeRunner x5), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 272 over 6 battles (45.3 per battle, most in one battle 56). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.8 | 93.3 | 174 / 210 | 1.60 | 21.4% | 40038 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1bb | 1.0 | 21.4% | 174 |
| radnor.DoctorBob 1.42 | 2.3 | 13.6% | 10 |
| kawigi.nano.Lib 1.0 | 3.0 | 13.0% | 9 |
| vuen.Cake 2.51 | 3.7 | 12.8% | 13 |
| urdos.URDOS 1.3 | 5.2 | 8.6% | 2 |
| adt.Ar1 2.1 | 6.0 | 8.0% | 0 |
| ghent.ArthurPanzergon 1.0.0 | 7.2 | 6.7% | 1 |
| oa.weak.FlyMk1 0.1 | 7.7 | 6.2% | 1 |
| bwbaugh.nano.Tirunculus 0.0.0a | 9.3 | 4.9% | 0 |
| de.simpleworks.robocode.bots.swiBot 1.0 | 9.7 | 4.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.1 | 95.6 | 30 / 35 | 6513 |
| 2 | 1 | 71.2 | 92.1 | 26 / 35 | 6491 |
| 3 | 1 | 71.5 | 90.8 | 29 / 35 | 6610 |
| 4 | 1 | 73.1 | 96.2 | 31 / 35 | 7223 |
| 5 | 1 | 69.9 | 87.3 | 26 / 35 | 6165 |
| 6 | 1 | 73.2 | 98.1 | 32 / 35 | 7036 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| vuen.Cake 2.51 | 75 | 89% |
| radnor.DoctorBob 1.42 | 62 | 98% |
| kawigi.nano.Lib 1.0 | 41 | 98% |
| oa.weak.FlyMk1 0.1 | 4 | 75% |
| adt.Ar1 2.1 | 2 | 100% |
| urdos.URDOS 1.3 | 1 | 100% |

Hadur died in 36 of 210 rounds, at a mean tick of 684. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| vuen.Cake 2.51 | 11 | 31% | 72 |
| radnor.DoctorBob 1.42 | 9 | 25% | 59 |
| kawigi.nano.Lib 1.0 | 5 | 14% | 41 |
| urdos.URDOS 1.3 | 4 | 11% | 7 |
| bwbaugh.nano.Tirunculus 0.0.0a | 4 | 11% | 6 |
| oa.weak.FlyMk1 0.1 | 2 | 6% | 8 |
| de.simpleworks.robocode.bots.swiBot 1.0 | 1 | 3% | 5 |
| adt.Ar1 2.1 | 0 | 0% | 5 |
| ghent.ArthurPanzergon 1.0.0 | 0 | 0% | 4 |

Posture (Hadur's M records, 199 rounds): 124392 melee ticks, 45009 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 64 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (199 rounds): longest scan gap while four or more were alive 64 ticks (199 rounds over 8); rounds whose longest gap at any count was over 8: 199; robots dropped as dead without a death event: 0.

Targeting waves (199 rounds): 37126 sent, 32390 reached their opponent, 8050 virtual hits (24.9% of those reached).

## Melee bench: F04

hadur117.Hadur 3.25.1bb against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 5 other Robocode JVMs running (hadur.bench.MeleeRunner x5), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 168 over 6 battles (28.0 per battle, most in one battle 34). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.7 | 87.6 | 62 / 210 | 2.11 | 18.7% | 35972 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 21.7% | 136 |
| hadur117.Hadur 3.25.1bb | 2.0 | 18.7% | 62 |
| apc.LeeroyJenkins2 1.0 | 3.0 | 13.7% | 10 |
| TNT.TNT 0.99.1 | 4.0 | 10.9% | 4 |
| josago.Jorgito 0.16 | 5.2 | 8.9% | 0 |
| css.Delitioner 0.11 | 5.8 | 7.5% | 0 |
| rampancy.Durandal 2.1d | 7.5 | 5.4% | 0 |
| tj.zombie1n 1.0.1 | 7.7 | 5.6% | 0 |
| spin.Bugstard 0.012b | 9.3 | 4.0% | 0 |
| sp.Nanos.Ember 1.1 | 9.5 | 3.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 69.7 | 87.9 | 11 / 35 | 5876 |
| 2 | 2 | 69.8 | 87.3 | 11 / 35 | 6053 |
| 3 | 2 | 70.2 | 88.3 | 14 / 35 | 6000 |
| 4 | 2 | 69.6 | 87.3 | 9 / 35 | 5969 |
| 5 | 2 | 69.6 | 87.9 | 8 / 35 | 6196 |
| 6 | 2 | 69.3 | 87.0 | 9 / 35 | 5878 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 134 | 33% |
| apc.LeeroyJenkins2 1.0 | 14 | 57% |
| TNT.TNT 0.99.1 | 13 | 69% |
| css.Delitioner 0.11 | 1 | 100% |

Hadur died in 150 of 210 rounds, at a mean tick of 1999. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 108 | 72% | 152 |
| apc.LeeroyJenkins2 1.0 | 20 | 13% | 26 |
| TNT.TNT 0.99.1 | 10 | 7% | 20 |
| josago.Jorgito 0.16 | 4 | 3% | 4 |
| css.Delitioner 0.11 | 3 | 2% | 5 |
| tj.zombie1n 1.0.1 | 3 | 2% | 3 |
2 death(s) with no robot to name.

Posture (Hadur's M records, 199 rounds): 184900 melee ticks, 256782 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 94 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (199 rounds): longest scan gap while four or more were alive 94 ticks (199 rounds over 8); rounds whose longest gap at any count was over 8: 199; robots dropped as dead without a death event: 0.

Targeting waves (199 rounds): 55686 sent, 50964 reached their opponent, 7274 virtual hits (14.3% of those reached).

## Melee bench: F05

hadur117.Hadur 3.25.1bb against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 172 over 6 battles (28.7 per battle, most in one battle 34). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 65.7 | 80.2 | 54 / 210 | 2.79 | 16.1% | 25988 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| cb.fire.Firestarter 2.0f | 1.5 | 17.8% | 97 |
| justin.DemonicRage 3.4 | 1.8 | 16.6% | 48 |
| hadur117.Hadur 3.25.1bb | 2.7 | 16.1% | 54 |
| wompi.Numbat 2.1 | 4.0 | 12.4% | 7 |
| ms.Ares 0.19 | 5.3 | 9.0% | 1 |
| axeBots.HataMoto 3.09 | 5.7 | 8.9% | 4 |
| supersample.SuperBoxBot 1.0 | 7.3 | 5.8% | 0 |
| davidalves.net.DuelistMicroMelee 1.4 | 7.7 | 5.6% | 0 |
| GarmBox.Oranges 1.0 | 9.2 | 4.0% | 0 |
| Queens_teamrobot.UltraRazor 1.0 | 9.8 | 3.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 66.5 | 81.9 | 9 / 35 | 4619 |
| 2 | 3 | 65.2 | 79.7 | 10 / 35 | 4135 |
| 3 | 3 | 65.7 | 79.7 | 7 / 35 | 4341 |
| 4 | 3 | 64.3 | 74.9 | 7 / 35 | 4127 |
| 5 | 2 | 66.1 | 82.2 | 13 / 35 | 4162 |
| 6 | 3 | 66.2 | 82.5 | 8 / 35 | 4604 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| cb.fire.Firestarter 2.0f | 49 | 39% |
| justin.DemonicRage 3.4 | 42 | 55% |
| wompi.Numbat 2.1 | 13 | 69% |
| ms.Ares 0.19 | 3 | 67% |
| axeBots.HataMoto 3.09 | 3 | 33% |

Hadur died in 157 of 210 rounds, at a mean tick of 1029. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| justin.DemonicRage 3.4 | 61 | 39% | 82 |
| cb.fire.Firestarter 2.0f | 53 | 34% | 74 |
| wompi.Numbat 2.1 | 21 | 13% | 29 |
| ms.Ares 0.19 | 7 | 4% | 9 |
| axeBots.HataMoto 3.09 | 7 | 4% | 8 |
| supersample.SuperBoxBot 1.0 | 4 | 3% | 5 |
| davidalves.net.DuelistMicroMelee 1.4 | 3 | 2% | 3 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 201 rounds): 147344 melee ticks, 105836 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 57 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (201 rounds): longest scan gap while four or more were alive 57 ticks (201 rounds over 8); rounds whose longest gap at any count was over 8: 201; robots dropped as dead without a death event: 0.

Targeting waves (201 rounds): 45219 sent, 40131 reached their opponent, 6303 virtual hits (15.7% of those reached).

## Melee bench: F06

hadur117.Hadur 3.25.1bb against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 214 over 6 battles (35.7 per battle, most in one battle 42). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.9 | 92.9 | 157 / 210 | 1.64 | 21.2% | 36431 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1bb | 1.0 | 21.2% | 157 |
| jekl.StoneGhost 0.7 | 2.2 | 14.4% | 17 |
| origin.SleepSiphon 1.7b | 3.0 | 13.2% | 22 |
| pe.minimelee.SandboxMiniMelee 1.1 | 3.8 | 12.2% | 11 |
| mld.Wisdom 1.0 | 5.2 | 10.1% | 0 |
| gg.Wolverine 2.0 | 6.0 | 8.7% | 2 |
| ers.nano.hawk.HawkLA 3.0m | 6.8 | 6.6% | 1 |
| spinnercat.Omen 1.0 | 8.3 | 5.6% | 0 |
| DBall.NUKE 0.1 | 8.7 | 5.4% | 0 |
| sample.Fire 1.0 | 10.0 | 2.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.3 | 94.0 | 28 / 35 | 6036 |
| 2 | 1 | 72.2 | 93.7 | 27 / 35 | 6009 |
| 3 | 1 | 71.5 | 91.1 | 25 / 35 | 6081 |
| 4 | 1 | 73.0 | 95.9 | 28 / 35 | 6443 |
| 5 | 1 | 71.2 | 90.2 | 26 / 35 | 5970 |
| 6 | 1 | 71.5 | 92.4 | 23 / 35 | 5892 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| jekl.StoneGhost 0.7 | 76 | 91% |
| origin.SleepSiphon 1.7b | 52 | 88% |
| pe.minimelee.SandboxMiniMelee 1.1 | 26 | 96% |
| gg.Wolverine 2.0 | 8 | 75% |
| ers.nano.hawk.HawkLA 3.0m | 7 | 86% |
| mld.Wisdom 1.0 | 4 | 100% |
| DBall.NUKE 0.1 | 1 | 100% |

Hadur died in 53 of 210 rounds, at a mean tick of 888. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| origin.SleepSiphon 1.7b | 23 | 43% | 75 |
| jekl.StoneGhost 0.7 | 15 | 28% | 62 |
| gg.Wolverine 2.0 | 5 | 9% | 10 |
| pe.minimelee.SandboxMiniMelee 1.1 | 4 | 8% | 33 |
| mld.Wisdom 1.0 | 4 | 8% | 15 |
| ers.nano.hawk.HawkLA 3.0m | 2 | 4% | 11 |
| DBall.NUKE 0.1 | 0 | 0% | 2 |
| spinnercat.Omen 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 199 rounds): 144476 melee ticks, 49339 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 40 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (199 rounds): longest scan gap while four or more were alive 40 ticks (199 rounds over 8); rounds whose longest gap at any count was over 8: 199; robots dropped as dead without a death event: 0.

Targeting waves (199 rounds): 43771 sent, 38920 reached their opponent, 8271 virtual hits (21.3% of those reached).

## Melee bench: F07

hadur117.Hadur 3.25.1bb against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 3 other Robocode JVMs running (hadur.bench.MeleeRunner x3), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 143 over 6 battles (23.8 per battle, most in one battle 31). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.2 | 93.6 | 147 / 210 | 1.58 | 21.6% | 40768 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1bb | 1.0 | 21.6% | 147 |
| rtk.Tachikoma 1.0 | 2.3 | 15.7% | 19 |
| rsalesc.melee.Monk 0.3.6c | 2.7 | 15.8% | 27 |
| oog.melee.CapuletDroid 1.1 | 4.3 | 11.5% | 9 |
| franzor.Lizt 1.3.1 | 4.7 | 10.8% | 8 |
| lrem.micro.MoggFanatic 0.2 | 6.2 | 8.4% | 0 |
| exauge.GateKeeper 1.1.121g | 6.8 | 7.7% | 0 |
| skm.PateranBotlock2 1.0 | 8.0 | 4.8% | 0 |
| sample.Target 1.0 | 9.0 | 2.3% | 0 |
| drd.Dreadknoght 0.9 | 10.0 | 1.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.6 | 95.9 | 26 / 35 | 6756 |
| 2 | 1 | 72.9 | 91.1 | 23 / 35 | 7016 |
| 3 | 1 | 72.4 | 92.7 | 22 / 35 | 6215 |
| 4 | 1 | 72.9 | 91.7 | 21 / 35 | 6902 |
| 5 | 1 | 72.4 | 91.7 | 24 / 35 | 6382 |
| 6 | 1 | 75.1 | 98.4 | 31 / 35 | 7497 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rtk.Tachikoma 1.0 | 85 | 86% |
| rsalesc.melee.Monk 0.3.6c | 43 | 65% |
| oog.melee.CapuletDroid 1.1 | 31 | 94% |
| franzor.Lizt 1.3.1 | 21 | 71% |
| exauge.GateKeeper 1.1.121g | 1 | 100% |
| skm.PateranBotlock2 1.0 | 1 | 100% |

Hadur died in 63 of 210 rounds, at a mean tick of 1391. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rsalesc.melee.Monk 0.3.6c | 27 | 43% | 67 |
| rtk.Tachikoma 1.0 | 21 | 33% | 95 |
| franzor.Lizt 1.3.1 | 7 | 11% | 4 |
| oog.melee.CapuletDroid 1.1 | 6 | 10% | 34 |
| exauge.GateKeeper 1.1.121g | 1 | 2% | 5 |
| lrem.micro.MoggFanatic 0.2 | 1 | 2% | 3 |

Posture (Hadur's M records, 198 rounds): 175898 melee ticks, 125657 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 33 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (198 rounds): longest scan gap while four or more were alive 33 ticks (198 rounds over 8); rounds whose longest gap at any count was over 8: 198; robots dropped as dead without a death event: 1.

Targeting waves (198 rounds): 51960 sent, 47143 reached their opponent, 9119 virtual hits (19.3% of those reached).

## Melee bench: F08

hadur117.Hadur 3.25.1bb against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 227 over 6 battles (37.8 per battle, most in one battle 43). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.8 | 91.6 | 148 / 210 | 1.76 | 19.9% | 30201 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1bb | 1.0 | 19.9% | 148 |
| shrub.Vapour v159 | 2.8 | 12.4% | 13 |
| tm.Yuugao 1.0 | 3.0 | 12.8% | 30 |
| Krabb.sliNk.Garm 0.9u | 3.3 | 11.6% | 10 |
| com.spp.robocode.MostlyHarmless 010 | 5.2 | 9.6% | 5 |
| m3thos.Eva00 1.1 | 6.2 | 8.2% | 1 |
| jwst.DAD.DarkAndDarker 1.1 | 6.5 | 8.3% | 2 |
| qualidafial.MajorDick 1.0.1 | 8.0 | 6.4% | 1 |
| zyx.nano.BacillusComma 1.0 | 9.5 | 5.1% | 0 |
| SHAM.WOW 1.4 | 9.5 | 5.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.8 | 91.7 | 24 / 35 | 5018 |
| 2 | 1 | 69.0 | 89.2 | 24 / 35 | 4911 |
| 3 | 1 | 69.0 | 87.9 | 23 / 35 | 5054 |
| 4 | 1 | 71.1 | 96.2 | 27 / 35 | 5166 |
| 5 | 1 | 69.4 | 90.8 | 23 / 35 | 5043 |
| 6 | 1 | 70.5 | 93.7 | 27 / 35 | 5009 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| tm.Yuugao 1.0 | 52 | 77% |
| Krabb.sliNk.Garm 0.9u | 37 | 84% |
| shrub.Vapour v159 | 34 | 88% |
| com.spp.robocode.MostlyHarmless 010 | 21 | 95% |
| jwst.DAD.DarkAndDarker 1.1 | 13 | 92% |
| m3thos.Eva00 1.1 | 11 | 100% |
| qualidafial.MajorDick 1.0.1 | 3 | 67% |
| zyx.nano.BacillusComma 1.0 | 2 | 100% |

Hadur died in 62 of 210 rounds, at a mean tick of 809. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| tm.Yuugao 1.0 | 20 | 32% | 67 |
| shrub.Vapour v159 | 15 | 24% | 51 |
| Krabb.sliNk.Garm 0.9u | 12 | 19% | 39 |
| com.spp.robocode.MostlyHarmless 010 | 7 | 11% | 22 |
| jwst.DAD.DarkAndDarker 1.1 | 2 | 3% | 11 |
| SHAM.WOW 1.4 | 2 | 3% | 4 |
| qualidafial.MajorDick 1.0.1 | 2 | 3% | 2 |
| m3thos.Eva00 1.1 | 1 | 2% | 10 |
| zyx.nano.BacillusComma 1.0 | 1 | 2% | 3 |

Posture (Hadur's M records, 200 rounds): 146296 melee ticks, 46531 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 86 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (200 rounds): longest scan gap while four or more were alive 86 ticks (200 rounds over 8); rounds whose longest gap at any count was over 8: 200; robots dropped as dead without a death event: 2.

Targeting waves (200 rounds): 46880 sent, 41894 reached their opponent, 7111 virtual hits (17.0% of those reached).

## Melee bench: F09

hadur117.Hadur 3.25.1bb against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (hadur.bench.MeleeRunner x1), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 169 over 6 battles (28.2 per battle, most in one battle 35). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 65.2 | 79.0 | 70 / 210 | 2.89 | 16.2% | 23463 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| positive.Portia 1.26e | 1.3 | 17.1% | 87 |
| hadur117.Hadur 3.25.1bb | 1.8 | 16.2% | 70 |
| kc.micro.Figment 1.0 | 2.8 | 14.6% | 25 |
| yagami.Tidus 0.11 | 4.8 | 10.7% | 3 |
| mc2.enemy.Original 0.9 | 5.0 | 9.5% | 13 |
| pedersen.Grishnakh 1.0 | 5.3 | 9.9% | 10 |
| dft.Calliope 5.6 | 6.8 | 7.9% | 2 |
| step.nanoPri 1.0 | 8.3 | 5.5% | 0 |
| robar.nano.Assertive_Melee 0.2 | 9.2 | 4.4% | 0 |
| rdm.Dueler 0.4x | 9.5 | 4.2% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 3 | 64.9 | 78.4 | 9 / 35 | 3844 |
| 2 | 1 | 65.8 | 80.0 | 11 / 35 | 4263 |
| 3 | 1 | 65.6 | 79.0 | 15 / 35 | 4058 |
| 4 | 2 | 63.6 | 76.2 | 10 / 35 | 3444 |
| 5 | 2 | 65.3 | 79.7 | 15 / 35 | 3775 |
| 6 | 2 | 65.9 | 80.6 | 10 / 35 | 4079 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| positive.Portia 1.26e | 51 | 53% |
| kc.micro.Figment 1.0 | 25 | 84% |
| pedersen.Grishnakh 1.0 | 14 | 50% |
| yagami.Tidus 0.11 | 11 | 91% |
| mc2.enemy.Original 0.9 | 5 | 40% |
| dft.Calliope 5.6 | 3 | 100% |

Hadur died in 141 of 210 rounds, at a mean tick of 833. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| positive.Portia 1.26e | 45 | 32% | 79 |
| kc.micro.Figment 1.0 | 31 | 22% | 50 |
| mc2.enemy.Original 0.9 | 21 | 15% | 24 |
| pedersen.Grishnakh 1.0 | 17 | 12% | 21 |
| yagami.Tidus 0.11 | 10 | 7% | 18 |
| dft.Calliope 5.6 | 6 | 4% | 8 |
| robar.nano.Assertive_Melee 0.2 | 6 | 4% | 6 |
| step.nanoPri 1.0 | 3 | 2% | 3 |
| rdm.Dueler 0.4x | 1 | 1% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 199 rounds): 147426 melee ticks, 42380 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 46 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (199 rounds): longest scan gap while four or more were alive 46 ticks (199 rounds over 8); rounds whose longest gap at any count was over 8: 199; robots dropped as dead without a death event: 0.

Targeting waves (199 rounds): 47143 sent, 42444 reached their opponent, 5901 virtual hits (13.9% of those reached).

## Melee bench: F10

hadur117.Hadur 3.25.1bb against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 218 over 6 battles (36.3 per battle, most in one battle 45). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.5 | 97.2 | 177 / 210 | 1.25 | 21.7% | 37333 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1bb | 1.0 | 21.7% | 177 |
| DTF.Kludgy 1.2b | 2.2 | 14.1% | 13 |
| ne.Chimera 1.2 | 2.8 | 13.3% | 12 |
| ejb.Polaris 1.0.1 | 4.2 | 12.1% | 5 |
| tvv.micro.Antares 1.1.1 | 5.2 | 10.0% | 0 |
| vStar.RAFzilla 2.15 | 5.7 | 9.6% | 3 |
| sam.Samspin 1.0 | 8.0 | 5.0% | 0 |
| kurios.DOSexe .9b | 8.2 | 5.3% | 0 |
| Grystrion.RandomTrackerNOREV 1.0 | 8.5 | 4.9% | 0 |
| donjezza.Muncho 1.0 | 9.3 | 4.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.5 | 97.8 | 29 / 35 | 6305 |
| 2 | 1 | 72.2 | 95.9 | 29 / 35 | 6112 |
| 3 | 1 | 72.8 | 97.5 | 28 / 35 | 6640 |
| 4 | 1 | 73.1 | 99.4 | 33 / 35 | 6056 |
| 5 | 1 | 71.9 | 95.9 | 29 / 35 | 6004 |
| 6 | 1 | 72.6 | 97.1 | 29 / 35 | 6216 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| DTF.Kludgy 1.2b | 64 | 88% |
| ne.Chimera 1.2 | 52 | 81% |
| ejb.Polaris 1.0.1 | 50 | 96% |
| vStar.RAFzilla 2.15 | 15 | 80% |
| tvv.micro.Antares 1.1.1 | 14 | 100% |
| kurios.DOSexe .9b | 5 | 100% |

Hadur died in 33 of 210 rounds, at a mean tick of 971. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| ne.Chimera 1.2 | 13 | 39% | 50 |
| DTF.Kludgy 1.2b | 11 | 33% | 70 |
| vStar.RAFzilla 2.15 | 5 | 15% | 18 |
| ejb.Polaris 1.0.1 | 4 | 12% | 44 |
| tvv.micro.Antares 1.1.1 | 0 | 0% | 16 |
| kurios.DOSexe .9b | 0 | 0% | 9 |
| sam.Samspin 1.0 | 0 | 0% | 3 |

Posture (Hadur's M records, 198 rounds): 142531 melee ticks, 59692 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 75 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (198 rounds): longest scan gap while four or more were alive 75 ticks (198 rounds over 8); rounds whose longest gap at any count was over 8: 198; robots dropped as dead without a death event: 0.

Targeting waves (198 rounds): 45235 sent, 40343 reached their opponent, 7095 virtual hits (17.6% of those reached).

## Melee bench: F11

hadur117.Hadur 3.25.1bb against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 223 over 6 battles (37.2 per battle, most in one battle 41). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.1 | 83.0 | 87 / 210 | 2.53 | 17.1% | 25003 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1bb | 1.5 | 17.1% | 87 |
| rz.Aleph 0.34 | 1.5 | 16.6% | 75 |
| cx.mini.Nimrod 0.55 | 3.0 | 12.2% | 20 |
| djc.DynaBot 0.1.1 | 4.0 | 10.5% | 12 |
| br2.MobyDickBot 1.6 | 5.3 | 9.2% | 4 |
| rdt199.Warlord 0.73 | 6.3 | 8.7% | 4 |
| uji.YellohFellah 1.0 | 6.5 | 8.4% | 8 |
| KiraNL.Chupacabra 0.4 | 7.8 | 6.9% | 0 |
| jeremyreeder.Vincent 2011.12.09 | 9.0 | 5.9% | 0 |
| stelo.MirrorNano 1.3 | 10.0 | 4.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 66.9 | 83.8 | 16 / 35 | 4492 |
| 2 | 1 | 68.3 | 87.9 | 19 / 35 | 4498 |
| 3 | 2 | 64.6 | 80.0 | 10 / 35 | 3872 |
| 4 | 1 | 66.8 | 86.3 | 15 / 35 | 4238 |
| 5 | 2 | 63.6 | 75.9 | 12 / 35 | 3868 |
| 6 | 2 | 66.2 | 84.1 | 15 / 35 | 4035 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rz.Aleph 0.34 | 60 | 62% |
| djc.DynaBot 0.1.1 | 17 | 76% |
| cx.mini.Nimrod 0.55 | 17 | 71% |
| br2.MobyDickBot 1.6 | 14 | 93% |
| uji.YellohFellah 1.0 | 6 | 83% |
| rdt199.Warlord 0.73 | 5 | 100% |
| jeremyreeder.Vincent 2011.12.09 | 1 | 100% |

Hadur died in 123 of 210 rounds, at a mean tick of 836. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rz.Aleph 0.34 | 62 | 50% | 99 |
| cx.mini.Nimrod 0.55 | 20 | 16% | 26 |
| rdt199.Warlord 0.73 | 15 | 12% | 22 |
| djc.DynaBot 0.1.1 | 10 | 8% | 23 |
| uji.YellohFellah 1.0 | 5 | 4% | 13 |
| br2.MobyDickBot 1.6 | 4 | 3% | 17 |
| jeremyreeder.Vincent 2011.12.09 | 4 | 3% | 7 |
| KiraNL.Chupacabra 0.4 | 3 | 2% | 3 |

Posture (Hadur's M records, 203 rounds): 157317 melee ticks, 45542 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 58 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (203 rounds): longest scan gap while four or more were alive 58 ticks (203 rounds over 8); rounds whose longest gap at any count was over 8: 203; robots dropped as dead without a death event: 0.

Targeting waves (203 rounds): 50431 sent, 45311 reached their opponent, 5878 virtual hits (13.0% of those reached).

## Melee bench: F12

hadur117.Hadur 3.25.1bb against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 226 over 6 battles (37.7 per battle, most in one battle 41). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.9 | 88.7 | 130 / 210 | 2.01 | 19.1% | 27102 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1bb | 1.0 | 19.1% | 130 |
| bts.wiki.RipCurl 0.9b | 2.3 | 13.9% | 30 |
| nat.PallasHawk 1.0 | 3.2 | 12.8% | 29 |
| darkcanuck.Leon 1.01 | 3.5 | 12.8% | 12 |
| brainfade.melee.Genghis 0.36 | 5.0 | 10.0% | 8 |
| jrm.Test0 1.0 | 6.2 | 7.8% | 2 |
| cs.sheldor.Talon 1.1 | 7.0 | 7.0% | 0 |
| jp.Perpy 16.0 | 8.7 | 5.8% | 0 |
| stuff.Vlad 0.1 | 8.8 | 5.6% | 0 |
| jaybot.bots.Oddball 4.0 | 9.3 | 5.1% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.3 | 92.4 | 24 / 35 | 4706 |
| 2 | 1 | 68.5 | 87.0 | 21 / 35 | 4423 |
| 3 | 1 | 68.2 | 87.3 | 22 / 35 | 4213 |
| 4 | 1 | 69.3 | 91.4 | 24 / 35 | 4416 |
| 5 | 1 | 67.9 | 85.7 | 18 / 35 | 4535 |
| 6 | 1 | 69.3 | 88.6 | 21 / 35 | 4809 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| bts.wiki.RipCurl 0.9b | 53 | 85% |
| nat.PallasHawk 1.0 | 45 | 69% |
| darkcanuck.Leon 1.01 | 44 | 93% |
| brainfade.melee.Genghis 0.36 | 8 | 88% |
| jrm.Test0 1.0 | 2 | 50% |
| cs.sheldor.Talon 1.1 | 2 | 100% |
| jp.Perpy 16.0 | 2 | 100% |
| jaybot.bots.Oddball 4.0 | 1 | 100% |

Hadur died in 81 of 210 rounds, at a mean tick of 712. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| bts.wiki.RipCurl 0.9b | 26 | 32% | 52 |
| nat.PallasHawk 1.0 | 25 | 31% | 56 |
| brainfade.melee.Genghis 0.36 | 9 | 11% | 16 |
| darkcanuck.Leon 1.01 | 7 | 9% | 56 |
| jrm.Test0 1.0 | 6 | 7% | 9 |
| cs.sheldor.Talon 1.1 | 5 | 6% | 9 |
| jaybot.bots.Oddball 4.0 | 2 | 2% | 6 |
| jp.Perpy 16.0 | 1 | 1% | 3 |
| stuff.Vlad 0.1 | 0 | 0% | 2 |

Posture (Hadur's M records, 199 rounds): 129128 melee ticks, 39085 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 38 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (199 rounds): longest scan gap while four or more were alive 38 ticks (199 rounds over 8); rounds whose longest gap at any count was over 8: 199; robots dropped as dead without a death event: 0.

Targeting waves (199 rounds): 43340 sent, 38231 reached their opponent, 6332 virtual hits (16.6% of those reached).

## Melee bench: F13

hadur117.Hadur 3.25.1bb against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 182 over 6 battles (30.3 per battle, most in one battle 35). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.3 | 83.0 | 85 / 210 | 2.53 | 16.6% | 25996 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1bb | 1.8 | 16.6% | 85 |
| mn.Combat 3.25.0 | 1.8 | 16.3% | 68 |
| ags.Glacier 0.2.11 | 2.3 | 16.0% | 36 |
| gh.micro.Gruweltje 0.7 | 4.3 | 12.0% | 10 |
| shinh.Entangled 0.3 | 4.7 | 11.8% | 12 |
| apc.Colossus2 0.17 | 6.0 | 8.0% | 0 |
| stelo.Wang 1.0 | 7.0 | 6.5% | 0 |
| ayk.WallHugger 1.0 | 8.5 | 4.7% | 0 |
| maribo.FollowFire 1 | 8.5 | 4.9% | 0 |
| sample.Tracker 1.0 | 10.0 | 3.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.2 | 92.4 | 22 / 35 | 4498 |
| 2 | 1 | 68.1 | 87.6 | 17 / 35 | 4659 |
| 3 | 3 | 64.6 | 79.0 | 12 / 35 | 3888 |
| 4 | 2 | 65.4 | 79.0 | 11 / 35 | 4526 |
| 5 | 2 | 64.4 | 78.1 | 11 / 35 | 4028 |
| 6 | 2 | 65.8 | 81.9 | 12 / 35 | 4397 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| ags.Glacier 0.2.11 | 52 | 73% |
| mn.Combat 3.25.0 | 43 | 63% |
| shinh.Entangled 0.3 | 16 | 63% |
| gh.micro.Gruweltje 0.7 | 9 | 67% |
| stelo.Wang 1.0 | 3 | 100% |
| apc.Colossus2 0.17 | 1 | 100% |

Hadur died in 126 of 210 rounds, at a mean tick of 858. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| ags.Glacier 0.2.11 | 39 | 31% | 74 |
| mn.Combat 3.25.0 | 33 | 26% | 64 |
| shinh.Entangled 0.3 | 23 | 18% | 33 |
| gh.micro.Gruweltje 0.7 | 16 | 13% | 22 |
| maribo.FollowFire 1 | 5 | 4% | 5 |
| stelo.Wang 1.0 | 4 | 3% | 6 |
| apc.Colossus2 0.17 | 3 | 2% | 4 |
| ayk.WallHugger 1.0 | 2 | 2% | 2 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 201 rounds): 147565 melee ticks, 60882 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 57 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (201 rounds): longest scan gap while four or more were alive 57 ticks (201 rounds over 8); rounds whose longest gap at any count was over 8: 201; robots dropped as dead without a death event: 0.

Targeting waves (201 rounds): 41907 sent, 36683 reached their opponent, 5618 virtual hits (15.3% of those reached).

## Melee bench: F14

hadur117.Hadur 3.25.1bb against 8 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 267 over 6 battles (44.5 per battle, most in one battle 50). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.3 | 97.3 | 187 / 210 | 1.22 | 24.6% | 39013 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1bb | 1.0 | 24.6% | 187 |
| simonton.micro.Sprout 1.1.3 | 2.0 | 15.6% | 14 |
| Lo_Ian.Gandalf_V4 4.0 | 3.7 | 11.4% | 1 |
| sanyi.mikrobi.Roberto 1.0 | 4.3 | 11.2% | 2 |
| sheldor.micro.PointInLineRRAL 1.0 | 5.2 | 9.7% | 3 |
| co.edu.usb.rc.LidisTron 1.0 | 5.3 | 9.9% | 2 |
| dmh.robocode.robot.RedDwarf 0.4 | 6.5 | 9.0% | 1 |
| pa.Improved 1.0 | 8.0 | 6.5% | 0 |
| sample.TrackFire 1.0 | 9.0 | 2.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.8 | 98.2 | 32 / 35 | 6603 |
| 2 | 1 | 73.1 | 97.1 | 33 / 35 | 6198 |
| 3 | 1 | 72.8 | 96.1 | 30 / 35 | 6450 |
| 4 | 1 | 73.6 | 97.5 | 32 / 35 | 6775 |
| 5 | 1 | 73.0 | 97.1 | 31 / 35 | 6400 |
| 6 | 1 | 73.3 | 97.5 | 29 / 35 | 6587 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| simonton.micro.Sprout 1.1.3 | 99 | 92% |
| sheldor.micro.PointInLineRRAL 1.0 | 34 | 91% |
| sanyi.mikrobi.Roberto 1.0 | 33 | 100% |
| Lo_Ian.Gandalf_V4 4.0 | 14 | 100% |
| co.edu.usb.rc.LidisTron 1.0 | 13 | 92% |
| dmh.robocode.robot.RedDwarf 0.4 | 5 | 80% |
| pa.Improved 1.0 | 2 | 100% |

Hadur died in 23 of 210 rounds, at a mean tick of 830. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| simonton.micro.Sprout 1.1.3 | 9 | 39% | 85 |
| sanyi.mikrobi.Roberto 1.0 | 4 | 17% | 46 |
| co.edu.usb.rc.LidisTron 1.0 | 4 | 17% | 11 |
| sheldor.micro.PointInLineRRAL 1.0 | 3 | 13% | 38 |
| Lo_Ian.Gandalf_V4 4.0 | 3 | 13% | 10 |
| dmh.robocode.robot.RedDwarf 0.4 | 0 | 0% | 7 |
| pa.Improved 1.0 | 0 | 0% | 6 |
| sample.TrackFire 1.0 | 0 | 0% | 2 |

Posture (Hadur's M records, 199 rounds): 122150 melee ticks, 53681 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 41 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (199 rounds): longest scan gap while four or more were alive 41 ticks (199 rounds over 8); rounds whose longest gap at any count was over 8: 199; robots dropped as dead without a death event: 0.

Targeting waves (199 rounds): 35467 sent, 31285 reached their opponent, 7621 virtual hits (24.4% of those reached).

## Melee bench: F15

hadur117.Hadur 3.25.1bb against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 270 over 6 battles (45.0 per battle, most in one battle 50). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.3 | 88.8 | 138 / 210 | 2.00 | 20.1% | 33636 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1bb | 1.0 | 20.1% | 138 |
| kawigi.micro.Shiz 1.1 | 2.2 | 13.9% | 15 |
| mld.DustBunny 3.8 | 3.3 | 12.3% | 3 |
| emp.Yngwie 1.11 | 3.5 | 12.6% | 33 |
| cb.nano.Insomnia 1.0 | 5.0 | 10.9% | 8 |
| kawigi.robot.Girl 1.2 | 6.0 | 8.9% | 12 |
| lambdaxy.TBot 0.1 | 7.2 | 6.5% | 0 |
| Grystrion.TrackerWO 1.0 | 8.0 | 5.9% | 0 |
| divineomega.TrialBot 0.003 | 9.2 | 4.8% | 1 |
| com.cgarias.rc.AdvancedTrackerII 1.0 | 9.7 | 4.2% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.2 | 89.2 | 24 / 35 | 5446 |
| 2 | 1 | 69.4 | 86.7 | 21 / 35 | 5261 |
| 3 | 1 | 68.9 | 83.2 | 21 / 35 | 5398 |
| 4 | 1 | 71.2 | 89.8 | 22 / 35 | 6126 |
| 5 | 1 | 71.3 | 92.4 | 25 / 35 | 5712 |
| 6 | 1 | 71.1 | 91.7 | 25 / 35 | 5693 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| emp.Yngwie 1.11 | 44 | 89% |
| kawigi.micro.Shiz 1.1 | 43 | 91% |
| mld.DustBunny 3.8 | 26 | 100% |
| kawigi.robot.Girl 1.2 | 19 | 79% |
| cb.nano.Insomnia 1.0 | 14 | 93% |
| divineomega.TrialBot 0.003 | 5 | 100% |
| lambdaxy.TBot 0.1 | 1 | 100% |

Hadur died in 73 of 210 rounds, at a mean tick of 906. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| emp.Yngwie 1.11 | 26 | 36% | 88 |
| kawigi.micro.Shiz 1.1 | 13 | 18% | 44 |
| mld.DustBunny 3.8 | 10 | 14% | 32 |
| kawigi.robot.Girl 1.2 | 9 | 12% | 13 |
| cb.nano.Insomnia 1.0 | 9 | 12% | 12 |
| divineomega.TrialBot 0.003 | 3 | 4% | 17 |
| Grystrion.TrackerWO 1.0 | 2 | 3% | 3 |
| lambdaxy.TBot 0.1 | 0 | 0% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 201 rounds): 163811 melee ticks, 47831 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 79 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (201 rounds): longest scan gap while four or more were alive 79 ticks (201 rounds over 8); rounds whose longest gap at any count was over 8: 201; robots dropped as dead without a death event: 0.

Targeting waves (201 rounds): 51872 sent, 47051 reached their opponent, 7370 virtual hits (15.7% of those reached).

## Melee bench: F16

hadur117.Hadur 3.25.1bb against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 207 over 6 battles (34.5 per battle, most in one battle 39). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.5 | 91.1 | 153 / 210 | 1.80 | 20.8% | 35926 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1bb | 1.0 | 20.8% | 153 |
| gh.Griezel 0.5.2 | 2.2 | 16.0% | 27 |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 2.8 | 13.8% | 7 |
| techdude.forest.FlamingForest 1.1 | 4.2 | 10.3% | 19 |
| tvv.nano.Polaris 1.2 | 5.3 | 8.9% | 1 |
| bvh.fnr.Fenrir 0.36l | 5.8 | 8.5% | 1 |
| stelo.IntrinsicVolatility 1.4 | 6.7 | 8.0% | 1 |
| asd.Cthulhu 1.3 | 8.8 | 4.6% | 0 |
| repositorio.NanoStep 1.0 | 9.0 | 4.7% | 0 |
| divineomega.DivineBot 1.9.4.5 | 9.2 | 4.4% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.1 | 90.5 | 25 / 35 | 5833 |
| 2 | 1 | 69.0 | 84.1 | 21 / 35 | 5542 |
| 3 | 1 | 72.7 | 94.0 | 26 / 35 | 6376 |
| 4 | 1 | 73.2 | 97.5 | 30 / 35 | 6183 |
| 5 | 1 | 71.2 | 90.5 | 26 / 35 | 5780 |
| 6 | 1 | 71.6 | 89.8 | 25 / 35 | 6212 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| gh.Griezel 0.5.2 | 93 | 92% |
| techdude.forest.FlamingForest 1.1 | 35 | 86% |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 20 | 90% |
| stelo.IntrinsicVolatility 1.4 | 8 | 100% |
| divineomega.DivineBot 1.9.4.5 | 5 | 100% |
| bvh.fnr.Fenrir 0.36l | 3 | 100% |
| tvv.nano.Polaris 1.2 | 2 | 100% |
| repositorio.NanoStep 1.0 | 1 | 100% |

Hadur died in 57 of 210 rounds, at a mean tick of 880. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| gh.Griezel 0.5.2 | 16 | 28% | 90 |
| techdude.forest.FlamingForest 1.1 | 11 | 19% | 38 |
| bvh.fnr.Fenrir 0.36l | 11 | 19% | 16 |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 9 | 16% | 28 |
| stelo.IntrinsicVolatility 1.4 | 5 | 9% | 15 |
| asd.Cthulhu 1.3 | 3 | 5% | 6 |
| tvv.nano.Polaris 1.2 | 2 | 4% | 8 |
| divineomega.DivineBot 1.9.4.5 | 0 | 0% | 6 |
| repositorio.NanoStep 1.0 | 0 | 0% | 2 |

Posture (Hadur's M records, 198 rounds): 167223 melee ticks, 80412 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 35 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (198 rounds): longest scan gap while four or more were alive 35 ticks (198 rounds over 8); rounds whose longest gap at any count was over 8: 198; robots dropped as dead without a death event: 0.

Targeting waves (198 rounds): 53649 sent, 48925 reached their opponent, 8032 virtual hits (16.4% of those reached).

## Melee bench: F17

hadur117.Hadur 3.25.1bb against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 218 over 6 battles (36.3 per battle, most in one battle 42). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.5 | 89.4 | 133 / 210 | 1.96 | 20.1% | 35372 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1bb | 1.0 | 20.1% | 133 |
| et.Predator 1.8 | 2.2 | 13.6% | 22 |
| oog.melee.Mercutio 1.0 | 2.8 | 13.3% | 29 |
| cx.BlestPain 1.41 | 4.0 | 11.3% | 15 |
| ahf.NanoAndrew .4 | 5.2 | 10.5% | 6 |
| maribo.melee.BMV 0.1 | 6.0 | 9.1% | 1 |
| nic.Nicator 2.4 | 6.8 | 8.4% | 4 |
| edu.otg.spr.TheTeacher 1.2 | 8.3 | 5.8% | 0 |
| tex.Longbot 0.4 | 8.7 | 5.5% | 0 |
| goblin.Bender 2.4 | 10.0 | 2.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.6 | 87.0 | 21 / 35 | 5762 |
| 2 | 1 | 71.1 | 92.1 | 24 / 35 | 5962 |
| 3 | 1 | 70.4 | 89.8 | 22 / 35 | 5650 |
| 4 | 1 | 71.6 | 93.3 | 25 / 35 | 6039 |
| 5 | 1 | 70.9 | 89.5 | 22 / 35 | 6077 |
| 6 | 1 | 69.5 | 84.4 | 19 / 35 | 5882 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| oog.melee.Mercutio 1.0 | 58 | 86% |
| et.Predator 1.8 | 47 | 83% |
| cx.BlestPain 1.41 | 24 | 83% |
| ahf.NanoAndrew .4 | 14 | 100% |
| maribo.melee.BMV 0.1 | 5 | 100% |
| nic.Nicator 2.4 | 3 | 67% |
| goblin.Bender 2.4 | 1 | 100% |
| edu.otg.spr.TheTeacher 1.2 | 1 | 100% |
| tex.Longbot 0.4 | 1 | 100% |

Hadur died in 77 of 210 rounds, at a mean tick of 889. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| et.Predator 1.8 | 23 | 30% | 59 |
| oog.melee.Mercutio 1.0 | 17 | 22% | 59 |
| cx.BlestPain 1.41 | 16 | 21% | 39 |
| ahf.NanoAndrew .4 | 10 | 13% | 27 |
| maribo.melee.BMV 0.1 | 4 | 5% | 8 |
| nic.Nicator 2.4 | 4 | 5% | 6 |
| tex.Longbot 0.4 | 2 | 3% | 5 |
| goblin.Bender 2.4 | 1 | 1% | 2 |
| edu.otg.spr.TheTeacher 1.2 | 0 | 0% | 4 |

Posture (Hadur's M records, 198 rounds): 155032 melee ticks, 76629 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 34 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (198 rounds): longest scan gap while four or more were alive 34 ticks (198 rounds over 8); rounds whose longest gap at any count was over 8: 198; robots dropped as dead without a death event: 0.

Targeting waves (198 rounds): 50475 sent, 45550 reached their opponent, 8935 virtual hits (19.6% of those reached).

## Melee bench: F18

hadur117.Hadur 3.25.1bb against 8 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 283 over 6 battles (47.2 per battle, most in one battle 52). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.6 | 95.2 | 174 / 210 | 1.39 | 23.5% | 31161 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1bb | 1.0 | 23.5% | 174 |
| uji.DBH 1.1 | 2.7 | 13.0% | 11 |
| agd.Mooserwirt2 2.7 | 2.7 | 13.5% | 7 |
| spinnercat.Robovirus 2.718 | 4.8 | 9.7% | 2 |
| ratosh.Nobo 0.21 | 5.2 | 9.7% | 2 |
| sigterm.Sigterm 1.0 | 5.3 | 9.6% | 5 |
| kawigi.mini.Fhqwhgads 1.1 | 6.3 | 8.9% | 4 |
| stelo.WangRobot 1.0 | 8.2 | 6.2% | 5 |
| WarfaJibril.Jibril_Warfa_Andromeda 1.11 | 8.8 | 5.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.0 | 93.2 | 27 / 35 | 5214 |
| 2 | 1 | 71.5 | 97.1 | 31 / 35 | 4858 |
| 3 | 1 | 72.1 | 96.4 | 30 / 35 | 5212 |
| 4 | 1 | 71.6 | 94.6 | 28 / 35 | 5358 |
| 5 | 1 | 71.4 | 93.9 | 28 / 35 | 5188 |
| 6 | 1 | 72.0 | 95.7 | 30 / 35 | 5331 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| agd.Mooserwirt2 2.7 | 56 | 96% |
| uji.DBH 1.1 | 54 | 89% |
| sigterm.Sigterm 1.0 | 29 | 93% |
| ratosh.Nobo 0.21 | 17 | 88% |
| stelo.WangRobot 1.0 | 12 | 100% |
| kawigi.mini.Fhqwhgads 1.1 | 12 | 75% |
| spinnercat.Robovirus 2.718 | 9 | 89% |
| WarfaJibril.Jibril_Warfa_Andromeda 1.11 | 1 | 100% |

Hadur died in 36 of 210 rounds, at a mean tick of 837. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| uji.DBH 1.1 | 13 | 36% | 53 |
| ratosh.Nobo 0.21 | 6 | 17% | 28 |
| agd.Mooserwirt2 2.7 | 5 | 14% | 48 |
| sigterm.Sigterm 1.0 | 4 | 11% | 29 |
| kawigi.mini.Fhqwhgads 1.1 | 4 | 11% | 22 |
| stelo.WangRobot 1.0 | 2 | 6% | 6 |
| spinnercat.Robovirus 2.718 | 1 | 3% | 14 |
| WarfaJibril.Jibril_Warfa_Andromeda 1.11 | 1 | 3% | 9 |

Posture (Hadur's M records, 198 rounds): 125628 melee ticks, 56588 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 113 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (198 rounds): longest scan gap while four or more were alive 113 ticks (198 rounds over 8); rounds whose longest gap at any count was over 8: 198; robots dropped as dead without a death event: 1.

Targeting waves (198 rounds): 38805 sent, 34497 reached their opponent, 7512 virtual hits (21.8% of those reached).

## Melee bench: F19

hadur117.Hadur 3.25.1bb against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 215 over 6 battles (35.8 per battle, most in one battle 42). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.9 | 97.9 | 198 / 210 | 1.19 | 22.9% | 39728 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1bb | 1.0 | 22.9% | 198 |
| davidalves.net.DuelistMiniMelee 1.2 | 2.0 | 14.5% | 5 |
| krillr.mini.JointStrike 2.0.0 | 3.5 | 11.9% | 1 |
| mld.Infinity 2.2 | 3.5 | 11.6% | 2 |
| erdnis.Rover 0.3 | 5.0 | 10.1% | 3 |
| patson.PatsonTestBot 1.0 | 6.3 | 8.0% | 1 |
| mbh.Mbh 0.1 | 7.0 | 7.3% | 0 |
| pac.ABC 2.1 | 7.8 | 6.9% | 0 |
| pbg.R2D2 1.0 | 8.8 | 5.7% | 0 |
| pedersen.Moron 2.0 | 10.0 | 1.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.3 | 97.1 | 33 / 35 | 7254 |
| 2 | 1 | 74.4 | 100.0 | 35 / 35 | 6626 |
| 3 | 1 | 74.3 | 99.4 | 34 / 35 | 6637 |
| 4 | 1 | 74.1 | 99.4 | 34 / 35 | 6447 |
| 5 | 1 | 73.6 | 97.5 | 32 / 35 | 6669 |
| 6 | 1 | 72.6 | 94.0 | 30 / 35 | 6095 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| davidalves.net.DuelistMiniMelee 1.2 | 107 | 99% |
| krillr.mini.JointStrike 2.0.0 | 41 | 100% |
| mld.Infinity 2.2 | 24 | 100% |
| pac.ABC 2.1 | 9 | 100% |
| erdnis.Rover 0.3 | 7 | 100% |
| patson.PatsonTestBot 1.0 | 6 | 83% |
| pbg.R2D2 1.0 | 4 | 100% |
| mbh.Mbh 0.1 | 2 | 100% |

Hadur died in 12 of 210 rounds, at a mean tick of 647. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| davidalves.net.DuelistMiniMelee 1.2 | 3 | 25% | 64 |
| krillr.mini.JointStrike 2.0.0 | 3 | 25% | 36 |
| patson.PatsonTestBot 1.0 | 3 | 25% | 18 |
| erdnis.Rover 0.3 | 2 | 17% | 21 |
| mbh.Mbh 0.1 | 1 | 8% | 15 |
| mld.Infinity 2.2 | 0 | 0% | 33 |
| pbg.R2D2 1.0 | 0 | 0% | 13 |
| pac.ABC 2.1 | 0 | 0% | 8 |

Posture (Hadur's M records, 198 rounds): 121114 melee ticks, 41411 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 48 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (198 rounds): longest scan gap while four or more were alive 48 ticks (198 rounds over 8); rounds whose longest gap at any count was over 8: 198; robots dropped as dead without a death event: 3.

Targeting waves (198 rounds): 40479 sent, 35741 reached their opponent, 7814 virtual hits (21.9% of those reached).

## Melee bench: F20

hadur117.Hadur 3.25.1bb against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 158 over 6 battles (26.3 per battle, most in one battle 33). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.0 | 95.1 | 163 / 210 | 1.44 | 22.4% | 40808 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1bb | 1.0 | 22.4% | 163 |
| trm.Wrekt 1.1.6.f | 2.0 | 15.3% | 30 |
| fwb.Nine 1.0.1 | 3.8 | 10.9% | 6 |
| catcat20.Rabbit 0.001 | 3.8 | 10.6% | 9 |
| nz.jdc.nano.GridFu 1.0 | 4.8 | 10.0% | 1 |
| m3thos.mini.Eva01 0.5.5 | 5.5 | 8.9% | 0 |
| bayen.nut.Squirrel 1.615 | 7.0 | 7.3% | 2 |
| ntc.ControlledChaos 1.1.4 | 8.2 | 5.5% | 0 |
| djdjdj.NanoSkunk10 1.0 | 9.2 | 4.9% | 0 |
| sample.MyFirstJuniorRobot 1.0 | 9.7 | 4.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.1 | 96.2 | 29 / 35 | 6689 |
| 2 | 1 | 72.2 | 92.1 | 25 / 35 | 6545 |
| 3 | 1 | 72.9 | 93.7 | 28 / 35 | 6910 |
| 4 | 1 | 73.0 | 95.6 | 24 / 35 | 6958 |
| 5 | 1 | 73.5 | 97.1 | 29 / 35 | 6744 |
| 6 | 1 | 73.3 | 96.2 | 28 / 35 | 6962 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| trm.Wrekt 1.1.6.f | 103 | 79% |
| fwb.Nine 1.0.1 | 46 | 98% |
| catcat20.Rabbit 0.001 | 26 | 88% |
| m3thos.mini.Eva01 0.5.5 | 9 | 100% |
| nz.jdc.nano.GridFu 1.0 | 4 | 75% |
| bayen.nut.Squirrel 1.615 | 3 | 67% |

Hadur died in 48 of 210 rounds, at a mean tick of 1094. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| trm.Wrekt 1.1.6.f | 28 | 58% | 99 |
| catcat20.Rabbit 0.001 | 11 | 23% | 41 |
| nz.jdc.nano.GridFu 1.0 | 3 | 6% | 20 |
| bayen.nut.Squirrel 1.615 | 3 | 6% | 10 |
| fwb.Nine 1.0.1 | 2 | 4% | 14 |
| m3thos.mini.Eva01 0.5.5 | 0 | 0% | 17 |
| djdjdj.NanoSkunk10 1.0 | 0 | 0% | 3 |
| ntc.ControlledChaos 1.1.4 | 0 | 0% | 3 |
| sample.MyFirstJuniorRobot 1.0 | 0 | 0% | 2 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 198 rounds): 155158 melee ticks, 67108 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 64 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (198 rounds): longest scan gap while four or more were alive 64 ticks (198 rounds over 8); rounds whose longest gap at any count was over 8: 198; robots dropped as dead without a death event: 0.

Targeting waves (198 rounds): 48213 sent, 43465 reached their opponent, 9369 virtual hits (21.6% of those reached).

## Melee bench: F21

hadur117.Hadur 3.25.1bb against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 137 over 6 battles (22.8 per battle, most in one battle 25). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.5 | 94.8 | 166 / 210 | 1.47 | 21.7% | 36898 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1bb | 1.0 | 21.7% | 166 |
| eem.EvBot v4.6.16 | 2.0 | 15.6% | 28 |
| dummy.mini.Scimitar 1.01 | 3.0 | 14.2% | 10 |
| cf.RiO.RiOx 4.2.1 | 4.0 | 11.4% | 2 |
| eld.Hmm 1.0 | 5.7 | 8.1% | 5 |
| oa.weak.BotherBot 0.1 | 6.2 | 7.6% | 0 |
| fire219.CatBot 1.0 | 7.3 | 6.2% | 0 |
| el.JumpShoot 0.2 | 8.0 | 5.5% | 0 |
| PSW.Relentless 0.1 | 8.0 | 5.7% | 0 |
| arthord.MannyPacquiao Beta | 9.8 | 4.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.1 | 92.4 | 28 / 35 | 6002 |
| 2 | 1 | 72.0 | 95.6 | 28 / 35 | 5761 |
| 3 | 1 | 71.8 | 94.9 | 25 / 35 | 5936 |
| 4 | 1 | 73.1 | 97.1 | 30 / 35 | 6163 |
| 5 | 1 | 72.1 | 92.4 | 26 / 35 | 6213 |
| 6 | 1 | 73.9 | 96.5 | 29 / 35 | 6823 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.EvBot v4.6.16 | 119 | 88% |
| dummy.mini.Scimitar 1.01 | 31 | 87% |
| cf.RiO.RiOx 4.2.1 | 25 | 96% |
| eld.Hmm 1.0 | 7 | 86% |
| oa.weak.BotherBot 0.1 | 4 | 100% |

Hadur died in 45 of 210 rounds, at a mean tick of 1134. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.EvBot v4.6.16 | 18 | 40% | 87 |
| dummy.mini.Scimitar 1.01 | 13 | 29% | 61 |
| cf.RiO.RiOx 4.2.1 | 5 | 11% | 24 |
| eld.Hmm 1.0 | 5 | 11% | 22 |
| PSW.Relentless 0.1 | 2 | 4% | 2 |
| fire219.CatBot 1.0 | 1 | 2% | 3 |
| oa.weak.BotherBot 0.1 | 0 | 0% | 8 |
| arthord.MannyPacquiao Beta | 0 | 0% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 199 rounds): 169404 melee ticks, 93050 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 42 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (199 rounds): longest scan gap while four or more were alive 42 ticks (199 rounds over 8); rounds whose longest gap at any count was over 8: 199; robots dropped as dead without a death event: 0.

Targeting waves (199 rounds): 48879 sent, 44091 reached their opponent, 7150 virtual hits (16.2% of those reached).

## Melee bench: F22

hadur117.Hadur 3.25.1bb against 8 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 188 over 6 battles (31.3 per battle, most in one battle 35). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.0 | 90.2 | 132 / 210 | 1.78 | 21.5% | 29020 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1bb | 1.0 | 21.5% | 132 |
| pe.SandboxDT 2.71m | 2.2 | 16.3% | 33 |
| kvk.HebusLeTroll 0.35 | 2.8 | 15.5% | 29 |
| jlm.javaDisturbance 0.59 | 4.0 | 13.5% | 11 |
| bigpete.Stewie 1.0 | 5.0 | 10.5% | 3 |
| yk.JahRoslav 1.1 | 6.5 | 6.5% | 1 |
| tad.Dalek98 0.98 | 7.5 | 5.8% | 1 |
| gg.Squaraus 0.6 | 7.5 | 5.8% | 0 |
| pbg.NinjaX 1.2 | 8.5 | 4.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.7 | 95.4 | 26 / 35 | 4934 |
| 2 | 1 | 69.9 | 88.6 | 22 / 35 | 5008 |
| 3 | 1 | 69.3 | 87.5 | 21 / 35 | 4402 |
| 4 | 1 | 71.2 | 92.9 | 24 / 35 | 5245 |
| 5 | 1 | 68.8 | 87.5 | 19 / 35 | 4730 |
| 6 | 1 | 69.2 | 89.6 | 20 / 35 | 4701 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| pe.SandboxDT 2.71m | 56 | 77% |
| kvk.HebusLeTroll 0.35 | 53 | 72% |
| jlm.javaDisturbance 0.59 | 38 | 89% |
| bigpete.Stewie 1.0 | 10 | 100% |
| yk.JahRoslav 1.1 | 4 | 100% |
| pbg.NinjaX 1.2 | 2 | 100% |
| gg.Squaraus 0.6 | 1 | 100% |

Hadur died in 78 of 210 rounds, at a mean tick of 879. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kvk.HebusLeTroll 0.35 | 34 | 44% | 63 |
| pe.SandboxDT 2.71m | 26 | 33% | 81 |
| jlm.javaDisturbance 0.59 | 10 | 13% | 44 |
| tad.Dalek98 0.98 | 3 | 4% | 4 |
| bigpete.Stewie 1.0 | 2 | 3% | 12 |
| yk.JahRoslav 1.1 | 2 | 3% | 3 |
| gg.Squaraus 0.6 | 1 | 1% | 1 |
| pbg.NinjaX 1.2 | 0 | 0% | 1 |

Posture (Hadur's M records, 199 rounds): 151083 melee ticks, 49706 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 41 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (199 rounds): longest scan gap while four or more were alive 41 ticks (199 rounds over 8); rounds whose longest gap at any count was over 8: 199; robots dropped as dead without a death event: 0.

Targeting waves (199 rounds): 44009 sent, 39787 reached their opponent, 5260 virtual hits (13.2% of those reached).

## Melee bench: F23

hadur117.Hadur 3.25.1bb against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 185 over 6 battles (30.8 per battle, most in one battle 44). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.6 | 96.5 | 178 / 210 | 1.31 | 22.4% | 39925 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1bb | 1.0 | 22.4% | 178 |
| pe.SandboxLump 1.52 | 2.0 | 16.4% | 17 |
| cre.Karolos 0.32 | 3.0 | 13.3% | 8 |
| stelo.AreaTargetingBot 1.1 | 4.2 | 10.2% | 4 |
| stelo.RamTrackSurfer 1.2 | 5.0 | 9.3% | 2 |
| cw.megas.Blade 0.8 | 6.3 | 8.1% | 0 |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 6.7 | 8.4% | 0 |
| sample.Walls 1.0 | 7.8 | 6.9% | 1 |
| rrh.Iwillfindyou 2.0 | 9.0 | 3.0% | 0 |
| cli.WasteOfAmmo 1.0 | 10.0 | 2.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.5 | 99.4 | 34 / 35 | 6723 |
| 2 | 1 | 74.0 | 97.1 | 30 / 35 | 6747 |
| 3 | 1 | 74.0 | 97.8 | 31 / 35 | 6816 |
| 4 | 1 | 73.2 | 96.5 | 29 / 35 | 6368 |
| 5 | 1 | 71.5 | 90.2 | 23 / 35 | 6182 |
| 6 | 1 | 74.3 | 98.1 | 31 / 35 | 7089 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| pe.SandboxLump 1.52 | 101 | 92% |
| cre.Karolos 0.32 | 48 | 94% |
| stelo.RamTrackSurfer 1.2 | 15 | 93% |
| stelo.AreaTargetingBot 1.1 | 11 | 91% |
| sample.Walls 1.0 | 7 | 100% |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 5 | 100% |
| cw.megas.Blade 0.8 | 3 | 100% |
| rrh.Iwillfindyou 2.0 | 1 | 100% |

Hadur died in 32 of 210 rounds, at a mean tick of 840. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pe.SandboxLump 1.52 | 13 | 41% | 97 |
| cre.Karolos 0.32 | 13 | 41% | 55 |
| stelo.AreaTargetingBot 1.1 | 3 | 9% | 18 |
| stelo.RamTrackSurfer 1.2 | 2 | 6% | 14 |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 1 | 3% | 10 |
| cw.megas.Blade 0.8 | 0 | 0% | 5 |
| sample.Walls 1.0 | 0 | 0% | 5 |

Posture (Hadur's M records, 199 rounds): 120608 melee ticks, 51177 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 77 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (199 rounds): longest scan gap while four or more were alive 77 ticks (199 rounds over 8); rounds whose longest gap at any count was over 8: 199; robots dropped as dead without a death event: 0.

Targeting waves (199 rounds): 37122 sent, 32092 reached their opponent, 8825 virtual hits (27.5% of those reached).

## Melee bench: F24

hadur117.Hadur 3.25.1bb against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 169 over 6 battles (28.2 per battle, most in one battle 32). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.8 | 88.6 | 123 / 210 | 2.03 | 18.9% | 28034 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1bb | 1.0 | 18.9% | 123 |
| rz.GlowBlowMelee 1.4 | 2.2 | 14.1% | 31 |
| davidalves.Phoenix 0.54 | 3.5 | 12.6% | 23 |
| florent.XSeries.X2 0.12 | 3.7 | 12.4% | 22 |
| pedersen.Ugluk 1.1.1 | 4.7 | 10.9% | 9 |
| oog.melee.Corsair 1.0 | 6.0 | 9.7% | 2 |
| stelo.SoJNanoMelee 1.1 | 7.7 | 5.9% | 1 |
| as.FrankTheTank 1.3 | 7.8 | 5.7% | 2 |
| lunchie.Lunchbox 0.93 | 8.5 | 5.5% | 0 |
| evd.X1 0.01 | 10.0 | 4.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.2 | 88.6 | 20 / 35 | 4981 |
| 2 | 1 | 70.5 | 93.7 | 24 / 35 | 5053 |
| 3 | 1 | 68.9 | 89.2 | 22 / 35 | 4511 |
| 4 | 1 | 67.6 | 85.4 | 16 / 35 | 4351 |
| 5 | 1 | 68.6 | 88.9 | 17 / 35 | 4624 |
| 6 | 1 | 68.2 | 85.7 | 24 / 35 | 4514 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rz.GlowBlowMelee 1.4 | 51 | 78% |
| davidalves.Phoenix 0.54 | 34 | 76% |
| pedersen.Ugluk 1.1.1 | 24 | 83% |
| florent.XSeries.X2 0.12 | 23 | 61% |
| oog.melee.Corsair 1.0 | 20 | 90% |
| as.FrankTheTank 1.3 | 3 | 100% |
| lunchie.Lunchbox 0.93 | 2 | 100% |
| stelo.SoJNanoMelee 1.1 | 1 | 0% |

Hadur died in 90 of 210 rounds, at a mean tick of 824. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| florent.XSeries.X2 0.12 | 26 | 29% | 49 |
| davidalves.Phoenix 0.54 | 21 | 23% | 42 |
| rz.GlowBlowMelee 1.4 | 20 | 22% | 62 |
| pedersen.Ugluk 1.1.1 | 13 | 14% | 19 |
| oog.melee.Corsair 1.0 | 4 | 4% | 26 |
| lunchie.Lunchbox 0.93 | 1 | 1% | 5 |
| as.FrankTheTank 1.3 | 1 | 1% | 3 |
| stelo.SoJNanoMelee 1.1 | 1 | 1% | 2 |
3 death(s) with no robot to name.

Posture (Hadur's M records, 199 rounds): 140794 melee ticks, 55079 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 82 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (199 rounds): longest scan gap while four or more were alive 82 ticks (199 rounds over 8); rounds whose longest gap at any count was over 8: 199; robots dropped as dead without a death event: 0.

Targeting waves (199 rounds): 44554 sent, 39563 reached their opponent, 6735 virtual hits (17.0% of those reached).

## Melee bench: F25

hadur117.Hadur 3.25.1bb against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 4 other Robocode JVMs running (hadur.bench.MeleeRunner x4), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 166 over 6 battles (27.7 per battle, most in one battle 37). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.8 | 88.9 | 147 / 210 | 2.00 | 19.1% | 24853 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1bb | 1.0 | 19.1% | 147 |
| voidious.mini.BrokenSword 2.0.3 | 2.3 | 13.6% | 22 |
| voidious.micro.BlitzBat 1.05 | 2.8 | 12.9% | 14 |
| jdw.Hurricane 1.4 | 3.8 | 11.8% | 15 |
| gre.svman4.Morfeas 1.4.1 | 5.5 | 9.3% | 5 |
| ds.Oo 2.2 | 5.8 | 9.1% | 7 |
| awesomeness.Elite 1.0 | 7.5 | 7.0% | 2 |
| adt.Ar2 1.1 | 7.7 | 6.8% | 0 |
| gjr.Cephalosporin 0.1 | 8.7 | 6.2% | 0 |
| amk.ChumbaMini 0.2 | 9.8 | 4.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.3 | 94.6 | 27 / 35 | 4350 |
| 2 | 1 | 67.1 | 85.1 | 22 / 35 | 3760 |
| 3 | 1 | 68.6 | 88.3 | 24 / 35 | 4133 |
| 4 | 1 | 70.4 | 92.1 | 28 / 35 | 4382 |
| 5 | 1 | 69.0 | 87.9 | 23 / 35 | 4370 |
| 6 | 1 | 67.5 | 85.4 | 23 / 35 | 3858 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| voidious.mini.BrokenSword 2.0.3 | 49 | 92% |
| voidious.micro.BlitzBat 1.05 | 47 | 91% |
| jdw.Hurricane 1.4 | 28 | 93% |
| ds.Oo 2.2 | 16 | 94% |
| gre.svman4.Morfeas 1.4.1 | 10 | 70% |
| awesomeness.Elite 1.0 | 5 | 80% |
| gjr.Cephalosporin 0.1 | 3 | 100% |
| adt.Ar2 1.1 | 3 | 100% |
| amk.ChumbaMini 0.2 | 1 | 100% |

Hadur died in 63 of 210 rounds, at a mean tick of 594. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| voidious.micro.BlitzBat 1.05 | 17 | 27% | 50 |
| voidious.mini.BrokenSword 2.0.3 | 13 | 21% | 41 |
| adt.Ar2 1.1 | 9 | 14% | 17 |
| jdw.Hurricane 1.4 | 8 | 13% | 36 |
| ds.Oo 2.2 | 7 | 11% | 32 |
| awesomeness.Elite 1.0 | 3 | 5% | 11 |
| gjr.Cephalosporin 0.1 | 3 | 5% | 8 |
| gre.svman4.Morfeas 1.4.1 | 2 | 3% | 11 |
| amk.ChumbaMini 0.2 | 1 | 2% | 2 |

Posture (Hadur's M records, 199 rounds): 123150 melee ticks, 32639 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 46 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (199 rounds): longest scan gap while four or more were alive 46 ticks (199 rounds over 8); rounds whose longest gap at any count was over 8: 199; robots dropped as dead without a death event: 0.

Targeting waves (199 rounds): 42680 sent, 37883 reached their opponent, 5882 virtual hits (15.5% of those reached).

## Melee bench: F26

hadur117.Hadur 3.25.1bb against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 226 over 6 battles (37.7 per battle, most in one battle 43). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.8 | 94.2 | 160 / 210 | 1.52 | 21.7% | 40426 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1bb | 1.0 | 21.7% | 160 |
| ak.Fermat 2.0 | 2.0 | 14.6% | 30 |
| lrem.Spectre 0.4.4 | 3.2 | 12.1% | 3 |
| shu.nitro.LENIN .T34 | 4.2 | 11.4% | 11 |
| js.PinBall 1.6 | 4.7 | 10.7% | 3 |
| jaybot.adv.bots.JayBot 2.0 | 6.0 | 9.4% | 0 |
| gh.mini.GrubbmOne 1.0 | 7.2 | 8.3% | 2 |
| fullsail.LaxativeTeaTwo 1.0 | 7.8 | 6.4% | 1 |
| sample.SpinBot 1.0 | 9.0 | 3.8% | 0 |
| logiblocs.SittingDroid 1.0 | 10.0 | 1.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.3 | 96.2 | 30 / 35 | 6519 |
| 2 | 1 | 73.0 | 95.2 | 27 / 35 | 6799 |
| 3 | 1 | 71.8 | 91.7 | 24 / 35 | 6757 |
| 4 | 1 | 72.8 | 93.7 | 25 / 35 | 6851 |
| 5 | 1 | 73.2 | 94.9 | 28 / 35 | 6705 |
| 6 | 1 | 72.6 | 93.7 | 26 / 35 | 6795 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| ak.Fermat 2.0 | 80 | 79% |
| lrem.Spectre 0.4.4 | 45 | 98% |
| shu.nitro.LENIN .T34 | 28 | 86% |
| js.PinBall 1.6 | 13 | 85% |
| jaybot.adv.bots.JayBot 2.0 | 13 | 100% |
| gh.mini.GrubbmOne 1.0 | 3 | 100% |
| fullsail.LaxativeTeaTwo 1.0 | 2 | 50% |
| sample.SpinBot 1.0 | 1 | 100% |

Hadur died in 51 of 210 rounds, at a mean tick of 932. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| ak.Fermat 2.0 | 29 | 57% | 83 |
| shu.nitro.LENIN .T34 | 6 | 12% | 33 |
| js.PinBall 1.6 | 5 | 10% | 21 |
| fullsail.LaxativeTeaTwo 1.0 | 5 | 10% | 9 |
| lrem.Spectre 0.4.4 | 3 | 6% | 42 |
| jaybot.adv.bots.JayBot 2.0 | 1 | 2% | 12 |
| gh.mini.GrubbmOne 1.0 | 1 | 2% | 6 |
| sample.SpinBot 1.0 | 1 | 2% | 4 |

Posture (Hadur's M records, 200 rounds): 153443 melee ticks, 52591 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 25 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (200 rounds): longest scan gap while four or more were alive 25 ticks (200 rounds over 8); rounds whose longest gap at any count was over 8: 200; robots dropped as dead without a death event: 0.

Targeting waves (200 rounds): 48850 sent, 43838 reached their opponent, 10131 virtual hits (23.1% of those reached).

## Melee bench: F27

hadur117.Hadur 3.25.1bb against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 216 over 6 battles (36.0 per battle, most in one battle 38). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.9 | 84.1 | 149 / 210 | 2.43 | 19.6% | 34131 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1bb | 1.2 | 19.6% | 149 |
| mk.Alpha 0.2.1 | 1.8 | 14.5% | 37 |
| wee.Gem 1.8.4 | 5.2 | 9.3% | 10 |
| techdude.kombat.FlamingKombat 1.5 | 5.2 | 9.2% | 3 |
| EH.Eagle 1.0.6 | 5.3 | 9.0% | 5 |
| sheldor.melee.nano.TestMelee 0.1 | 5.5 | 9.1% | 4 |
| joe.ADinosaur 1.0 | 6.2 | 8.8% | 0 |
| throxbot.ThroxBot 0.1 | 7.0 | 8.3% | 3 |
| caimano.Furia_Ceca 0.22 | 8.3 | 6.8% | 1 |
| cs.Grudge 1.0 | 9.3 | 5.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 65.1 | 66.7 | 19 / 35 | 5539 |
| 2 | 1 | 72.7 | 97.5 | 32 / 35 | 6073 |
| 3 | 1 | 71.4 | 94.6 | 27 / 35 | 5750 |
| 4 | 1 | 71.4 | 92.7 | 27 / 35 | 6133 |
| 5 | 1 | 72.3 | 96.2 | 30 / 35 | 5755 |
| 6 | 2 | 60.7 | 56.8 | 14 / 35 | 4881 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| mk.Alpha 0.2.1 | 97 | 90% |
| EH.Eagle 1.0.6 | 20 | 100% |
| throxbot.ThroxBot 0.1 | 11 | 100% |
| techdude.kombat.FlamingKombat 1.5 | 10 | 100% |
| sheldor.melee.nano.TestMelee 0.1 | 8 | 100% |
| wee.Gem 1.8.4 | 8 | 100% |
| joe.ADinosaur 1.0 | 4 | 100% |
| caimano.Furia_Ceca 0.22 | 1 | 100% |

Hadur died in 61 of 210 rounds, at a mean tick of 501. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| mk.Alpha 0.2.1 | 19 | 31% | 80 |
| cs.Grudge 1.0 | 18 | 30% | 20 |
| sheldor.melee.nano.TestMelee 0.1 | 6 | 10% | 19 |
| joe.ADinosaur 1.0 | 5 | 8% | 11 |
| EH.Eagle 1.0.6 | 4 | 7% | 23 |
| techdude.kombat.FlamingKombat 1.5 | 4 | 7% | 21 |
| caimano.Furia_Ceca 0.22 | 3 | 5% | 8 |
| throxbot.ThroxBot 0.1 | 1 | 2% | 17 |
| wee.Gem 1.8.4 | 1 | 2% | 11 |

Posture (Hadur's M records, 199 rounds): 114187 melee ticks, 42783 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 57 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (199 rounds): longest scan gap while four or more were alive 57 ticks (199 rounds over 8); rounds whose longest gap at any count was over 8: 199; robots dropped as dead without a death event: 0.

Targeting waves (199 rounds): 37427 sent, 32641 reached their opponent, 8127 virtual hits (24.9% of those reached).

## Melee bench: F28

hadur117.Hadur 3.25.1bb against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 181 over 6 battles (30.2 per battle, most in one battle 36). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.8 | 89.9 | 152 / 210 | 1.91 | 19.3% | 26057 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1bb | 1.0 | 19.3% | 152 |
| kid.test.NightFox .2 | 2.2 | 13.8% | 22 |
| uji.Antique 1.0 | 3.0 | 12.3% | 14 |
| qohnil.blot.BlotBot 3.61 | 4.2 | 10.8% | 12 |
| pfvicm.Sobieski 7.2.3b | 4.8 | 9.9% | 1 |
| ahr.ice.Ice 1.0.2 | 6.3 | 8.3% | 1 |
| amk.ChumbaWumba 0.3 | 7.0 | 7.7% | 2 |
| matt.advanced.Katana 1.0 | 7.7 | 7.0% | 4 |
| stelo.Lifestealer 1.0 | 9.2 | 5.5% | 0 |
| stelo.PianistNano 1.2 | 9.7 | 5.5% | 2 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 67.3 | 86.7 | 22 / 35 | 4137 |
| 2 | 1 | 65.3 | 81.3 | 16 / 35 | 3714 |
| 3 | 1 | 69.2 | 89.8 | 28 / 35 | 4163 |
| 4 | 1 | 68.2 | 88.6 | 23 / 35 | 4452 |
| 5 | 1 | 70.9 | 94.0 | 30 / 35 | 4799 |
| 6 | 1 | 71.9 | 99.0 | 33 / 35 | 4792 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kid.test.NightFox .2 | 63 | 87% |
| uji.Antique 1.0 | 59 | 97% |
| qohnil.blot.BlotBot 3.61 | 19 | 68% |
| ahr.ice.Ice 1.0.2 | 12 | 92% |
| pfvicm.Sobieski 7.2.3b | 8 | 88% |
| amk.ChumbaWumba 0.3 | 7 | 86% |
| stelo.PianistNano 1.2 | 3 | 100% |
| matt.advanced.Katana 1.0 | 1 | 0% |

Hadur died in 58 of 210 rounds, at a mean tick of 700. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kid.test.NightFox .2 | 16 | 28% | 35 |
| qohnil.blot.BlotBot 3.61 | 12 | 21% | 36 |
| uji.Antique 1.0 | 9 | 16% | 60 |
| pfvicm.Sobieski 7.2.3b | 6 | 10% | 19 |
| ahr.ice.Ice 1.0.2 | 4 | 7% | 20 |
| stelo.Lifestealer 1.0 | 4 | 7% | 6 |
| matt.advanced.Katana 1.0 | 3 | 5% | 14 |
| amk.ChumbaWumba 0.3 | 3 | 5% | 13 |
| stelo.PianistNano 1.2 | 1 | 2% | 4 |

Posture (Hadur's M records, 198 rounds): 125203 melee ticks, 44360 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 58 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (198 rounds): longest scan gap while four or more were alive 41 ticks (198 rounds over 8); rounds whose longest gap at any count was over 8: 198; robots dropped as dead without a death event: 0.

Targeting waves (198 rounds): 41675 sent, 36917 reached their opponent, 5210 virtual hits (14.1% of those reached).

## Melee bench: F29

hadur117.Hadur 3.25.1bb against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 189 over 6 battles (31.5 per battle, most in one battle 39). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.5 | 89.5 | 130 / 210 | 1.95 | 19.9% | 30365 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1bb | 1.0 | 19.9% | 130 |
| zyx.mega.YersiniaPestis 3.1 | 2.5 | 14.8% | 42 |
| deewiant.Anomaly 0.2 | 2.5 | 14.7% | 30 |
| myl.micro.Troodon 1.10 | 4.2 | 12.0% | 7 |
| jok.PheonixM 0.1.2 | 4.8 | 11.1% | 1 |
| ph.melee.ArcherME 0.3 | 6.2 | 7.9% | 0 |
| fullsail.TimbotNoPrediction 1.0 | 7.2 | 5.9% | 0 |
| DBall.Anarchy 0.1 | 8.0 | 5.2% | 0 |
| ap.Frederick 1.1 | 9.0 | 4.5% | 0 |
| jangs.ns51 1.0 | 9.7 | 3.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.4 | 93.0 | 21 / 35 | 5375 |
| 2 | 1 | 70.4 | 88.9 | 21 / 35 | 5039 |
| 3 | 1 | 69.3 | 84.8 | 21 / 35 | 4803 |
| 4 | 1 | 69.9 | 88.3 | 21 / 35 | 4834 |
| 5 | 1 | 70.9 | 90.5 | 22 / 35 | 5213 |
| 6 | 1 | 71.0 | 91.4 | 24 / 35 | 5101 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| deewiant.Anomaly 0.2 | 69 | 80% |
| zyx.mega.YersiniaPestis 3.1 | 49 | 69% |
| myl.micro.Troodon 1.10 | 23 | 100% |
| jok.PheonixM 0.1.2 | 16 | 100% |
| DBall.Anarchy 0.1 | 1 | 100% |
| jangs.ns51 1.0 | 1 | 100% |

Hadur died in 80 of 210 rounds, at a mean tick of 921. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| deewiant.Anomaly 0.2 | 33 | 41% | 84 |
| zyx.mega.YersiniaPestis 3.1 | 28 | 35% | 66 |
| myl.micro.Troodon 1.10 | 11 | 14% | 29 |
| jok.PheonixM 0.1.2 | 6 | 8% | 21 |
| ph.melee.ArcherME 0.3 | 2 | 3% | 5 |
| DBall.Anarchy 0.1 | 0 | 0% | 3 |
| jangs.ns51 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 199 rounds): 168387 melee ticks, 75461 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 34 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (199 rounds): longest scan gap while four or more were alive 34 ticks (199 rounds over 8); rounds whose longest gap at any count was over 8: 199; robots dropped as dead without a death event: 0.

Targeting waves (199 rounds): 52374 sent, 47628 reached their opponent, 6863 virtual hits (14.4% of those reached).

## Melee bench: F30

hadur117.Hadur 3.25.1bb against 8 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 154 over 6 battles (25.7 per battle, most in one battle 30). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.0 | 82.7 | 91 / 210 | 2.38 | 19.3% | 26842 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1bb | 1.0 | 19.3% | 91 |
| darkcanuck.B26354 1.06 | 2.7 | 15.2% | 44 |
| oog.melee.Capulet 1.2 | 3.0 | 15.0% | 37 |
| stelo.PastFuture 2.3.2 | 3.3 | 14.4% | 24 |
| intruder.PrairieWolf 2.61 | 5.3 | 9.7% | 9 |
| tripphippy.Alice 1.1 | 6.5 | 8.1% | 1 |
| fowl3628800.LightningBolt 2.6.0 | 7.0 | 7.6% | 4 |
| ntc.Opposite 1.5 | 7.2 | 7.7% | 0 |
| GarmBox.Anger 1.0 | 9.0 | 3.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.2 | 86.1 | 17 / 35 | 4701 |
| 2 | 1 | 64.2 | 78.2 | 12 / 35 | 3861 |
| 3 | 1 | 68.5 | 85.4 | 15 / 35 | 4770 |
| 4 | 1 | 68.0 | 85.0 | 16 / 35 | 4730 |
| 5 | 1 | 67.1 | 82.1 | 15 / 35 | 4457 |
| 6 | 1 | 66.2 | 79.6 | 16 / 35 | 4323 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| darkcanuck.B26354 1.06 | 42 | 67% |
| oog.melee.Capulet 1.2 | 41 | 61% |
| stelo.PastFuture 2.3.2 | 22 | 73% |
| intruder.PrairieWolf 2.61 | 14 | 79% |
| fowl3628800.LightningBolt 2.6.0 | 6 | 100% |
| tripphippy.Alice 1.1 | 5 | 100% |

Hadur died in 119 of 210 rounds, at a mean tick of 927. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| oog.melee.Capulet 1.2 | 36 | 30% | 64 |
| darkcanuck.B26354 1.06 | 30 | 25% | 60 |
| stelo.PastFuture 2.3.2 | 24 | 20% | 39 |
| intruder.PrairieWolf 2.61 | 9 | 8% | 18 |
| fowl3628800.LightningBolt 2.6.0 | 7 | 6% | 12 |
| ntc.Opposite 1.5 | 6 | 5% | 6 |
| tripphippy.Alice 1.1 | 5 | 4% | 8 |
| GarmBox.Anger 1.0 | 2 | 2% | 3 |

Posture (Hadur's M records, 199 rounds): 165575 melee ticks, 44093 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 32 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (199 rounds): longest scan gap while four or more were alive 32 ticks (199 rounds over 8); rounds whose longest gap at any count was over 8: 199; robots dropped as dead without a death event: 0.

Targeting waves (199 rounds): 46770 sent, 42388 reached their opponent, 6730 virtual hits (15.9% of those reached).

## Melee bench: F31

hadur117.Hadur 3.25.1bb against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 162 over 6 battles (27.0 per battle, most in one battle 32). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 65.9 | 81.6 | 82 / 210 | 2.66 | 16.7% | 23529 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| abc.Shadow 3.84i | 1.3 | 17.1% | 78 |
| hadur117.Hadur 3.25.1bb | 1.7 | 16.7% | 82 |
| gh.mini.Griezel 0.2 | 3.2 | 13.5% | 38 |
| d414.nano.Quantum 1.0.0 | 3.8 | 11.7% | 6 |
| spinnercat.micro.Tyger 0.1 | 5.0 | 10.6% | 5 |
| gh.nano.Grofvuil 0.2 | 6.2 | 8.3% | 2 |
| timmit.nano.TimDog 0.33 | 6.8 | 7.1% | 2 |
| fm.mammillarias 1.3 | 8.2 | 5.5% | 0 |
| tlp.ThreeLeggedPig 1 | 9.2 | 4.8% | 0 |
| Gecko.ultimateGeckoBot 1.0 | 9.7 | 4.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 66.0 | 82.9 | 12 / 35 | 3749 |
| 2 | 2 | 64.9 | 78.4 | 12 / 35 | 3949 |
| 3 | 1 | 67.1 | 84.4 | 18 / 35 | 4011 |
| 4 | 1 | 67.3 | 86.0 | 14 / 35 | 4162 |
| 5 | 2 | 63.6 | 75.6 | 12 / 35 | 3690 |
| 6 | 2 | 66.4 | 82.2 | 14 / 35 | 3968 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| abc.Shadow 3.84i | 56 | 63% |
| gh.mini.Griezel 0.2 | 35 | 66% |
| spinnercat.micro.Tyger 0.1 | 11 | 82% |
| d414.nano.Quantum 1.0.0 | 10 | 100% |
| timmit.nano.TimDog 0.33 | 3 | 67% |
| gh.nano.Grofvuil 0.2 | 2 | 100% |
| Gecko.ultimateGeckoBot 1.0 | 1 | 100% |

Hadur died in 128 of 210 rounds, at a mean tick of 815. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| abc.Shadow 3.84i | 56 | 44% | 91 |
| gh.mini.Griezel 0.2 | 27 | 21% | 53 |
| gh.nano.Grofvuil 0.2 | 12 | 9% | 16 |
| d414.nano.Quantum 1.0.0 | 11 | 9% | 21 |
| spinnercat.micro.Tyger 0.1 | 10 | 8% | 15 |
| timmit.nano.TimDog 0.33 | 6 | 5% | 7 |
| fm.mammillarias 1.3 | 3 | 2% | 3 |
| Gecko.ultimateGeckoBot 1.0 | 2 | 2% | 3 |
| tlp.ThreeLeggedPig 1 | 1 | 1% | 1 |

Posture (Hadur's M records, 202 rounds): 152149 melee ticks, 40402 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 48 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (202 rounds): longest scan gap while four or more were alive 48 ticks (202 rounds over 8); rounds whose longest gap at any count was over 8: 202; robots dropped as dead without a death event: 0.

Targeting waves (202 rounds): 48314 sent, 43224 reached their opponent, 6660 virtual hits (15.4% of those reached).

## Melee bench: F32

hadur117.Hadur 3.25.1bb against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 210 over 6 battles (35.0 per battle, most in one battle 47). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.1 | 89.9 | 137 / 210 | 1.90 | 19.3% | 29768 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1bb | 1.0 | 19.3% | 137 |
| kawigi.sbf.FloodHT 0.9.2 | 2.0 | 14.8% | 33 |
| apc.botM 3.0 | 3.0 | 12.0% | 18 |
| lxx.ConceptA 0.8 | 4.5 | 10.4% | 6 |
| vjik.UnViolation 1.1 | 4.8 | 10.1% | 6 |
| bayen.UbaMicro 1.4 | 5.8 | 8.7% | 4 |
| panzer.Panzer 0.2 | 7.2 | 7.4% | 1 |
| yk.JahMicro 1.0 | 8.0 | 6.5% | 4 |
| conscience.Electron 1.3g | 8.7 | 6.1% | 0 |
| donjezza.Jezza 1.0 | 10.0 | 4.7% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.2 | 92.4 | 21 / 35 | 5001 |
| 2 | 1 | 68.4 | 89.5 | 25 / 35 | 4482 |
| 3 | 1 | 69.4 | 90.2 | 25 / 35 | 4937 |
| 4 | 1 | 69.4 | 89.5 | 23 / 35 | 5009 |
| 5 | 1 | 69.3 | 89.5 | 21 / 35 | 5162 |
| 6 | 1 | 69.0 | 88.6 | 22 / 35 | 5177 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kawigi.sbf.FloodHT 0.9.2 | 83 | 78% |
| apc.botM 3.0 | 34 | 88% |
| vjik.UnViolation 1.1 | 18 | 83% |
| lxx.ConceptA 0.8 | 15 | 87% |
| bayen.UbaMicro 1.4 | 7 | 86% |
| donjezza.Jezza 1.0 | 4 | 75% |
| yk.JahMicro 1.0 | 3 | 100% |
| panzer.Panzer 0.2 | 2 | 100% |

Hadur died in 75 of 210 rounds, at a mean tick of 738. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kawigi.sbf.FloodHT 0.9.2 | 28 | 37% | 88 |
| lxx.ConceptA 0.8 | 17 | 23% | 27 |
| vjik.UnViolation 1.1 | 9 | 12% | 27 |
| bayen.UbaMicro 1.4 | 7 | 9% | 13 |
| apc.botM 3.0 | 6 | 8% | 37 |
| yk.JahMicro 1.0 | 3 | 4% | 7 |
| panzer.Panzer 0.2 | 2 | 3% | 4 |
| donjezza.Jezza 1.0 | 2 | 3% | 2 |
| conscience.Electron 1.3g | 1 | 1% | 4 |

Posture (Hadur's M records, 200 rounds): 122280 melee ticks, 59561 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 105 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (200 rounds): longest scan gap while four or more were alive 105 ticks (200 rounds over 8); rounds whose longest gap at any count was over 8: 200; robots dropped as dead without a death event: 0.

Targeting waves (200 rounds): 40816 sent, 35943 reached their opponent, 6364 virtual hits (17.7% of those reached).

## Melee bench: F33

hadur117.Hadur 3.25.1bb against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 178 over 6 battles (29.7 per battle, most in one battle 34). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.7 | 88.1 | 127 / 210 | 2.07 | 19.4% | 30323 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1bb | 1.0 | 19.4% | 127 |
| maribo.Quester 0.3 | 2.0 | 15.8% | 34 |
| sheldor.melee.nano.NaturalScience 1.2.1 | 3.3 | 12.8% | 24 |
| gre.svman4.Leonidas 1.3.2 | 3.8 | 11.5% | 10 |
| labg.Cataclysm 2.05 | 5.2 | 9.7% | 14 |
| baal.nano.N 1.42 | 6.0 | 8.9% | 1 |
| kinsen.melee.Angsaichmophobia 1.8c | 6.7 | 8.0% | 0 |
| zyx.micro.Ant 1.1 | 8.2 | 5.9% | 0 |
| sanja.First 0.1 | 8.8 | 4.9% | 0 |
| com.blogspot.malinkody.DestrobotMalin 1.0 | 10.0 | 3.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.2 | 92.4 | 24 / 35 | 5430 |
| 2 | 1 | 70.8 | 92.7 | 25 / 35 | 5128 |
| 3 | 1 | 67.5 | 83.2 | 18 / 35 | 4443 |
| 4 | 1 | 71.7 | 94.3 | 26 / 35 | 5389 |
| 5 | 1 | 69.7 | 86.0 | 19 / 35 | 5234 |
| 6 | 1 | 67.2 | 80.3 | 15 / 35 | 4699 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| maribo.Quester 0.3 | 63 | 87% |
| sheldor.melee.nano.NaturalScience 1.2.1 | 40 | 75% |
| gre.svman4.Leonidas 1.3.2 | 31 | 87% |
| labg.Cataclysm 2.05 | 9 | 67% |
| baal.nano.N 1.42 | 3 | 100% |
| kinsen.melee.Angsaichmophobia 1.8c | 3 | 100% |
| zyx.micro.Ant 1.1 | 2 | 100% |
| sanja.First 0.1 | 1 | 100% |

Hadur died in 83 of 210 rounds, at a mean tick of 955. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| maribo.Quester 0.3 | 31 | 37% | 86 |
| sheldor.melee.nano.NaturalScience 1.2.1 | 20 | 24% | 46 |
| gre.svman4.Leonidas 1.3.2 | 17 | 20% | 32 |
| labg.Cataclysm 2.05 | 8 | 10% | 14 |
| kinsen.melee.Angsaichmophobia 1.8c | 3 | 4% | 11 |
| zyx.micro.Ant 1.1 | 2 | 2% | 9 |
| baal.nano.N 1.42 | 1 | 1% | 7 |
| sanja.First 0.1 | 1 | 1% | 5 |

Posture (Hadur's M records, 199 rounds): 168085 melee ticks, 51002 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 49 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (199 rounds): longest scan gap while four or more were alive 49 ticks (199 rounds over 8); rounds whose longest gap at any count was over 8: 199; robots dropped as dead without a death event: 0.

Targeting waves (199 rounds): 52655 sent, 47777 reached their opponent, 6518 virtual hits (13.6% of those reached).

## Melee bench: F34

hadur117.Hadur 3.25.1bb against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 149 over 6 battles (24.8 per battle, most in one battle 28). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.7 | 89.2 | 121 / 210 | 1.97 | 19.7% | 34291 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1bb | 1.0 | 19.7% | 121 |
| kid.Gladiator .7.2 | 2.2 | 16.4% | 36 |
| stelo.Spread 0.9 | 2.8 | 15.5% | 46 |
| jcs.Seth 1.8 | 4.0 | 11.2% | 7 |
| tcf.Reach 3 | 5.0 | 9.9% | 0 |
| cli.Dancer 1.1 | 6.0 | 8.8% | 0 |
| ratosh.Wesco 1.4 | 7.0 | 7.3% | 0 |
| amk.Punbot.Punbot 0.01 | 8.0 | 5.1% | 0 |
| sample.VelociRobot 1.0 | 9.0 | 3.3% | 0 |
| sample.RamFire 1.0 | 10.0 | 2.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.2 | 87.9 | 20 / 35 | 5459 |
| 2 | 1 | 71.3 | 90.5 | 20 / 35 | 6119 |
| 3 | 1 | 71.6 | 93.7 | 22 / 35 | 5818 |
| 4 | 1 | 71.1 | 89.8 | 20 / 35 | 5823 |
| 5 | 1 | 70.6 | 87.3 | 22 / 35 | 5777 |
| 6 | 1 | 69.3 | 86.0 | 17 / 35 | 5295 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kid.Gladiator .7.2 | 64 | 77% |
| stelo.Spread 0.9 | 58 | 76% |
| jcs.Seth 1.8 | 19 | 84% |
| tcf.Reach 3 | 8 | 100% |
| cli.Dancer 1.1 | 2 | 100% |
| amk.Punbot.Punbot 0.01 | 1 | 100% |
| ratosh.Wesco 1.4 | 1 | 100% |

Hadur died in 89 of 210 rounds, at a mean tick of 987. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kid.Gladiator .7.2 | 39 | 44% | 86 |
| stelo.Spread 0.9 | 34 | 38% | 75 |
| jcs.Seth 1.8 | 7 | 8% | 24 |
| cli.Dancer 1.1 | 3 | 3% | 7 |
| ratosh.Wesco 1.4 | 3 | 3% | 4 |
| tcf.Reach 3 | 2 | 2% | 13 |
| amk.Punbot.Punbot 0.01 | 1 | 1% | 1 |

Posture (Hadur's M records, 199 rounds): 164220 melee ticks, 83033 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 40 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (199 rounds): longest scan gap while four or more were alive 40 ticks (199 rounds over 8); rounds whose longest gap at any count was over 8: 199; robots dropped as dead without a death event: 1.

Targeting waves (199 rounds): 49776 sent, 44870 reached their opponent, 7186 virtual hits (16.0% of those reached).

## Melee bench: F35

hadur117.Hadur 3.25.1bb against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 158 over 6 battles (26.3 per battle, most in one battle 32). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.5 | 84.4 | 77 / 210 | 2.40 | 16.9% | 24412 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| cz.libors.Ogi v1 | 1.0 | 18.9% | 117 |
| hadur117.Hadur 3.25.1bb | 2.0 | 16.9% | 77 |
| dmh.robocode.robot.BlackDeath 9.2 | 3.7 | 12.3% | 6 |
| gh.mini.Gruwel 0.9 | 3.8 | 12.1% | 8 |
| rz.HawkOnFire 0.1 | 4.5 | 11.5% | 6 |
| wit.Chuliath 1.0 | 6.0 | 6.9% | 0 |
| myl.nano.KomoriNinja 1.1 | 7.7 | 5.7% | 0 |
| amk.ShizzleStiX.ShizzleStiX 0.6 | 7.7 | 5.7% | 0 |
| stelo.MyAgileRobot 0.2 | 9.2 | 5.1% | 0 |
| dans.Cinnamon 1.2 | 9.5 | 4.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 66.7 | 85.1 | 15 / 35 | 4057 |
| 2 | 2 | 68.1 | 87.3 | 15 / 35 | 4372 |
| 3 | 2 | 67.6 | 87.3 | 16 / 35 | 4224 |
| 4 | 2 | 63.8 | 79.7 | 6 / 35 | 3502 |
| 5 | 2 | 66.8 | 86.3 | 13 / 35 | 3930 |
| 6 | 2 | 65.7 | 80.6 | 12 / 35 | 4327 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| cz.libors.Ogi v1 | 94 | 41% |
| dmh.robocode.robot.BlackDeath 9.2 | 20 | 75% |
| gh.mini.Gruwel 0.9 | 13 | 77% |
| rz.HawkOnFire 0.1 | 13 | 85% |
| amk.ShizzleStiX.ShizzleStiX 0.6 | 1 | 100% |
| wit.Chuliath 1.0 | 1 | 100% |

Hadur died in 137 of 210 rounds, at a mean tick of 1024. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| cz.libors.Ogi v1 | 71 | 52% | 112 |
| dmh.robocode.robot.BlackDeath 9.2 | 23 | 17% | 34 |
| gh.mini.Gruwel 0.9 | 16 | 12% | 31 |
| rz.HawkOnFire 0.1 | 12 | 9% | 18 |
| wit.Chuliath 1.0 | 4 | 3% | 5 |
| amk.ShizzleStiX.ShizzleStiX 0.6 | 4 | 3% | 4 |
| myl.nano.KomoriNinja 1.1 | 3 | 2% | 5 |
| dans.Cinnamon 1.2 | 0 | 0% | 1 |
4 death(s) with no robot to name.

Posture (Hadur's M records, 198 rounds): 138333 melee ticks, 91107 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 63 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (198 rounds): longest scan gap while four or more were alive 63 ticks (198 rounds over 8); rounds whose longest gap at any count was over 8: 198; robots dropped as dead without a death event: 0.

Targeting waves (198 rounds): 42580 sent, 37624 reached their opponent, 5726 virtual hits (15.2% of those reached).

## Melee bench: F36

hadur117.Hadur 3.25.1bb against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 221 over 6 battles (36.8 per battle, most in one battle 44). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.6 | 92.0 | 159 / 210 | 1.72 | 21.1% | 34807 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1bb | 1.0 | 21.1% | 159 |
| alpha.RainingFire 1.0 | 2.3 | 12.5% | 14 |
| bzdp.Pansy 2.1 | 3.0 | 12.1% | 10 |
| mz.Cork 0.1 | 4.5 | 10.8% | 7 |
| bvh.micro.Freya 0.3 | 4.7 | 10.7% | 10 |
| bvh.mini.Fenrir 0.39 | 6.2 | 9.2% | 4 |
| m3thos.Eva02 0.7.1 | 6.3 | 9.8% | 5 |
| squidM.TentalceMeleeNano 1.1 | 8.3 | 5.6% | 0 |
| dl.BetterWalls 1.0 | 8.7 | 5.2% | 0 |
| sample.MyFirstRobot 1.0 | 10.0 | 3.0% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.7 | 96.2 | 30 / 35 | 5950 |
| 2 | 1 | 71.8 | 94.3 | 29 / 35 | 5686 |
| 3 | 1 | 71.5 | 91.1 | 27 / 35 | 5832 |
| 4 | 1 | 71.3 | 89.2 | 24 / 35 | 5970 |
| 5 | 1 | 68.9 | 85.4 | 18 / 35 | 5297 |
| 6 | 1 | 73.1 | 95.6 | 31 / 35 | 6072 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| bzdp.Pansy 2.1 | 44 | 93% |
| alpha.RainingFire 1.0 | 39 | 82% |
| bvh.micro.Freya 0.3 | 32 | 94% |
| mz.Cork 0.1 | 28 | 89% |
| m3thos.Eva02 0.7.1 | 16 | 100% |
| bvh.mini.Fenrir 0.39 | 13 | 92% |
| dl.BetterWalls 1.0 | 2 | 100% |
| squidM.TentalceMeleeNano 1.1 | 1 | 100% |

Hadur died in 51 of 210 rounds, at a mean tick of 784. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| alpha.RainingFire 1.0 | 13 | 25% | 44 |
| m3thos.Eva02 0.7.1 | 9 | 18% | 24 |
| bvh.micro.Freya 0.3 | 8 | 16% | 30 |
| bvh.mini.Fenrir 0.39 | 7 | 14% | 18 |
| mz.Cork 0.1 | 6 | 12% | 32 |
| bzdp.Pansy 2.1 | 5 | 10% | 46 |
| squidM.TentalceMeleeNano 1.1 | 2 | 4% | 7 |
| sample.MyFirstRobot 1.0 | 1 | 2% | 3 |
| dl.BetterWalls 1.0 | 0 | 0% | 5 |

Posture (Hadur's M records, 199 rounds): 138560 melee ticks, 54337 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 42 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (199 rounds): longest scan gap while four or more were alive 42 ticks (199 rounds over 8); rounds whose longest gap at any count was over 8: 199; robots dropped as dead without a death event: 0.

Targeting waves (199 rounds): 46914 sent, 42213 reached their opponent, 8099 virtual hits (19.2% of those reached).

## Melee bench: F37

hadur117.Hadur 3.25.1bb against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 296 over 6 battles (49.3 per battle, most in one battle 54). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.1 | 89.4 | 160 / 210 | 1.96 | 19.7% | 35463 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1bb | 1.0 | 19.7% | 160 |
| com.syncleus.robocode.Dreadnaught 0.1 | 2.5 | 11.1% | 8 |
| germ.TheMind .2 | 4.0 | 10.1% | 5 |
| EBBU.Sim2 1.02 | 4.3 | 9.8% | 3 |
| stelo.UntouchableNano 1.3 | 5.2 | 9.1% | 10 |
| lmk.ACPFinal 0.1 | 6.5 | 8.6% | 5 |
| agrach.Dalek 1.0 | 6.7 | 8.6% | 9 |
| mn.nano.perceptual.Impact 1.3.0 | 7.3 | 8.2% | 2 |
| mb.Beast 0.1 | 7.7 | 8.1% | 6 |
| skm.Ryubot 1.0 | 9.8 | 6.5% | 2 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.5 | 90.2 | 25 / 35 | 5618 |
| 2 | 1 | 67.9 | 86.3 | 25 / 35 | 5713 |
| 3 | 1 | 69.8 | 91.1 | 30 / 35 | 6018 |
| 4 | 1 | 69.7 | 89.5 | 28 / 35 | 6279 |
| 5 | 1 | 70.4 | 91.7 | 28 / 35 | 6271 |
| 6 | 1 | 68.0 | 87.3 | 24 / 35 | 5564 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| stelo.UntouchableNano 1.3 | 37 | 89% |
| com.syncleus.robocode.Dreadnaught 0.1 | 32 | 91% |
| germ.TheMind .2 | 25 | 100% |
| EBBU.Sim2 1.02 | 23 | 100% |
| agrach.Dalek 1.0 | 19 | 89% |
| lmk.ACPFinal 0.1 | 16 | 100% |
| mb.Beast 0.1 | 9 | 100% |
| skm.Ryubot 1.0 | 7 | 100% |
| mn.nano.perceptual.Impact 1.3.0 | 1 | 100% |

Hadur died in 51 of 210 rounds, at a mean tick of 406. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| mn.nano.perceptual.Impact 1.3.0 | 13 | 25% | 16 |
| com.syncleus.robocode.Dreadnaught 0.1 | 11 | 22% | 43 |
| agrach.Dalek 1.0 | 8 | 16% | 33 |
| stelo.UntouchableNano 1.3 | 5 | 10% | 32 |
| mb.Beast 0.1 | 5 | 10% | 20 |
| lmk.ACPFinal 0.1 | 5 | 10% | 15 |
| EBBU.Sim2 1.02 | 3 | 6% | 23 |
| germ.TheMind .2 | 1 | 2% | 22 |
| skm.Ryubot 1.0 | 0 | 0% | 3 |

Posture (Hadur's M records, 199 rounds): 91459 melee ticks, 25595 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 62 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (199 rounds): longest scan gap while four or more were alive 62 ticks (199 rounds over 8); rounds whose longest gap at any count was over 8: 199; robots dropped as dead without a death event: 0.

Targeting waves (199 rounds): 30691 sent, 26034 reached their opponent, 7191 virtual hits (27.6% of those reached).

## Melee bench: F38

hadur117.Hadur 3.25.1bb against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 218 over 6 battles (36.3 per battle, most in one battle 48). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.7 | 89.2 | 130 / 210 | 1.98 | 19.4% | 31318 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1bb | 1.0 | 19.4% | 130 |
| justin.Mallais 14.0 | 2.0 | 15.9% | 49 |
| bvh.mini.Freya 0.55 | 3.0 | 13.0% | 12 |
| cs.Wren 1.0 | 4.5 | 10.6% | 2 |
| bts.mega.Gnarly 1.4 | 4.7 | 10.7% | 14 |
| kdf.KoulDestroyer 1.0 | 6.0 | 9.0% | 1 |
| davidalves.net.DuelistNanoMelee 1.01 | 6.8 | 7.9% | 1 |
| kawigi.spare.SpareParts 0.7.6nosnd | 8.0 | 5.6% | 0 |
| bzdp.BoxCar 2.0 | 9.5 | 3.9% | 0 |
| matt.UnderDark3 2.4.34 | 9.5 | 4.0% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.9 | 90.5 | 22 / 35 | 5141 |
| 2 | 1 | 67.6 | 83.8 | 20 / 35 | 4726 |
| 3 | 1 | 69.9 | 90.5 | 18 / 35 | 5475 |
| 4 | 1 | 70.6 | 90.2 | 23 / 35 | 5564 |
| 5 | 1 | 70.2 | 90.5 | 24 / 35 | 5150 |
| 6 | 1 | 69.9 | 89.5 | 23 / 35 | 5262 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| justin.Mallais 14.0 | 75 | 77% |
| bts.mega.Gnarly 1.4 | 30 | 83% |
| bvh.mini.Freya 0.55 | 25 | 84% |
| cs.Wren 1.0 | 16 | 100% |
| kdf.KoulDestroyer 1.0 | 7 | 100% |
| matt.UnderDark3 2.4.34 | 2 | 50% |
| davidalves.net.DuelistNanoMelee 1.01 | 2 | 100% |

Hadur died in 80 of 210 rounds, at a mean tick of 757. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| justin.Mallais 14.0 | 29 | 36% | 86 |
| bvh.mini.Freya 0.55 | 19 | 24% | 34 |
| bts.mega.Gnarly 1.4 | 13 | 16% | 30 |
| kdf.KoulDestroyer 1.0 | 8 | 10% | 15 |
| cs.Wren 1.0 | 6 | 8% | 27 |
| matt.UnderDark3 2.4.34 | 2 | 3% | 7 |
| davidalves.net.DuelistNanoMelee 1.01 | 1 | 1% | 7 |
| bzdp.BoxCar 2.0 | 1 | 1% | 3 |
| kawigi.spare.SpareParts 0.7.6nosnd | 1 | 1% | 1 |

Posture (Hadur's M records, 200 rounds): 135118 melee ticks, 43390 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 39 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (200 rounds): longest scan gap while four or more were alive 39 ticks (200 rounds over 8); rounds whose longest gap at any count was over 8: 200; robots dropped as dead without a death event: 0.

Targeting waves (200 rounds): 43607 sent, 38414 reached their opponent, 7814 virtual hits (20.3% of those reached).

## Melee bench: F39

hadur117.Hadur 3.25.1bb against 8 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 171 over 6 battles (28.5 per battle, most in one battle 35). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.1 | 92.7 | 147 / 210 | 1.59 | 22.8% | 34681 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1bb | 1.0 | 22.8% | 147 |
| bvh.fry.Freya 0.82 | 2.2 | 16.7% | 24 |
| az.Ololobot 0.2.4 | 2.8 | 14.4% | 39 |
| winamp32.micro.MicroMacro 1.0 | 4.2 | 9.5% | 0 |
| apollokidd.ApolloKidd 0.9 | 5.7 | 8.5% | 0 |
| stelo.SoRobotNanoMelee 1.2 | 6.0 | 8.2% | 0 |
| gimp.GimpBot 0.1 | 6.2 | 8.2% | 0 |
| whitesquare.robots.SkynetAdvanced 1.1 | 8.0 | 6.7% | 0 |
| dcs.Eater_of_Worlds 1.1.3-A | 9.0 | 5.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.4 | 94.3 | 24 / 35 | 5786 |
| 2 | 1 | 71.4 | 93.2 | 26 / 35 | 5896 |
| 3 | 1 | 70.9 | 93.6 | 22 / 35 | 5676 |
| 4 | 1 | 72.2 | 95.4 | 28 / 35 | 5929 |
| 5 | 1 | 72.0 | 93.6 | 25 / 35 | 6151 |
| 6 | 1 | 68.8 | 86.1 | 22 / 35 | 5243 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| bvh.fry.Freya 0.82 | 78 | 81% |
| az.Ololobot 0.2.4 | 76 | 76% |
| stelo.SoRobotNanoMelee 1.2 | 7 | 100% |
| gimp.GimpBot 0.1 | 6 | 100% |
| winamp32.micro.MicroMacro 1.0 | 6 | 100% |
| apollokidd.ApolloKidd 0.9 | 5 | 100% |
| whitesquare.robots.SkynetAdvanced 1.1 | 2 | 100% |

Hadur died in 63 of 210 rounds, at a mean tick of 1148. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| bvh.fry.Freya 0.82 | 27 | 43% | 69 |
| az.Ololobot 0.2.4 | 24 | 38% | 90 |
| apollokidd.ApolloKidd 0.9 | 4 | 6% | 8 |
| winamp32.micro.MicroMacro 1.0 | 3 | 5% | 14 |
| gimp.GimpBot 0.1 | 3 | 5% | 14 |
| stelo.SoRobotNanoMelee 1.2 | 2 | 3% | 7 |
| whitesquare.robots.SkynetAdvanced 1.1 | 0 | 0% | 4 |
| dcs.Eater_of_Worlds 1.1.3-A | 0 | 0% | 2 |

Posture (Hadur's M records, 198 rounds): 153597 melee ticks, 87726 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 35 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (198 rounds): longest scan gap while four or more were alive 35 ticks (198 rounds over 8); rounds whose longest gap at any count was over 8: 198; robots dropped as dead without a death event: 0.

Targeting waves (198 rounds): 43904 sent, 39659 reached their opponent, 7202 virtual hits (18.2% of those reached).

## Melee bench: F40

hadur117.Hadur 3.25.1bb against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 230 over 6 battles (38.3 per battle, most in one battle 42). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.7 | 93.0 | 158 / 210 | 1.63 | 21.1% | 33357 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1bb | 1.0 | 21.1% | 158 |
| kawigi.mini.Coriantumr 1.1 | 2.2 | 14.1% | 20 |
| kano.gamma.KanoGamma 1.8 | 3.2 | 12.5% | 11 |
| mz.AntiGrav 1.0 | 3.8 | 11.2% | 8 |
| Polkwane.SmashMelee 1.0 | 4.8 | 10.3% | 3 |
| alpha.BlackIce 1.0 | 6.5 | 8.8% | 4 |
| stelo.Randomness 1.0 | 6.5 | 9.0% | 5 |
| amk.superstrike.SuperStrike 0.3 | 8.0 | 6.4% | 1 |
| testantiswapgun.AntiSwap 1.0 | 9.0 | 4.1% | 0 |
| sample.Corners 1.0 | 10.0 | 2.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.5 | 98.1 | 31 / 35 | 5945 |
| 2 | 1 | 70.4 | 91.7 | 23 / 35 | 5074 |
| 3 | 1 | 71.9 | 92.4 | 26 / 35 | 5878 |
| 4 | 1 | 73.0 | 95.6 | 30 / 35 | 5967 |
| 5 | 1 | 70.7 | 89.2 | 22 / 35 | 5422 |
| 6 | 1 | 71.0 | 91.1 | 26 / 35 | 5071 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kawigi.mini.Coriantumr 1.1 | 65 | 91% |
| kano.gamma.KanoGamma 1.8 | 38 | 87% |
| mz.AntiGrav 1.0 | 29 | 100% |
| Polkwane.SmashMelee 1.0 | 14 | 93% |
| stelo.Randomness 1.0 | 13 | 92% |
| alpha.BlackIce 1.0 | 8 | 75% |
| amk.superstrike.SuperStrike 0.3 | 5 | 80% |
| testantiswapgun.AntiSwap 1.0 | 2 | 100% |

Hadur died in 52 of 210 rounds, at a mean tick of 816. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kawigi.mini.Coriantumr 1.1 | 20 | 38% | 62 |
| kano.gamma.KanoGamma 1.8 | 11 | 21% | 52 |
| stelo.Randomness 1.0 | 6 | 12% | 21 |
| mz.AntiGrav 1.0 | 5 | 10% | 26 |
| Polkwane.SmashMelee 1.0 | 4 | 8% | 22 |
| alpha.BlackIce 1.0 | 3 | 6% | 13 |
| amk.superstrike.SuperStrike 0.3 | 3 | 6% | 8 |
| testantiswapgun.AntiSwap 1.0 | 0 | 0% | 3 |

Posture (Hadur's M records, 199 rounds): 148971 melee ticks, 47012 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 67 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (199 rounds): longest scan gap while four or more were alive 67 ticks (199 rounds over 8); rounds whose longest gap at any count was over 8: 199; robots dropped as dead without a death event: 0.

Targeting waves (199 rounds): 47906 sent, 42897 reached their opponent, 8130 virtual hits (19.0% of those reached).

## Melee bench: F41

hadur117.Hadur 3.25.1bb against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 141 over 6 battles (23.5 per battle, most in one battle 26). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.8 | 89.6 | 137 / 210 | 1.93 | 19.3% | 28730 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1bb | 1.0 | 19.3% | 137 |
| eem.EvBotNG v12.8 | 2.0 | 15.1% | 43 |
| ary.Swarm 1.1 | 3.2 | 13.3% | 7 |
| lessonz.robocode.Oz 0.5.0 | 4.2 | 12.5% | 14 |
| simonton.nano.MeleeSeed 1.8 | 4.7 | 11.0% | 9 |
| shrub.Silver v048 | 6.0 | 8.9% | 1 |
| zyx.nano.Ant 1.1 | 7.0 | 7.1% | 0 |
| stelo.Mirror 1.1 | 8.3 | 5.6% | 0 |
| jsal.Jsalbot 1.0 | 8.7 | 5.0% | 0 |
| acogdev.alpha 0.2 | 10.0 | 2.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.0 | 85.1 | 19 / 35 | 4380 |
| 2 | 1 | 69.3 | 88.3 | 19 / 35 | 4763 |
| 3 | 1 | 70.4 | 90.5 | 27 / 35 | 4880 |
| 4 | 1 | 69.8 | 89.2 | 21 / 35 | 4774 |
| 5 | 1 | 71.7 | 95.6 | 28 / 35 | 4991 |
| 6 | 1 | 69.9 | 89.2 | 23 / 35 | 4942 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.EvBotNG v12.8 | 79 | 76% |
| lessonz.robocode.Oz 0.5.0 | 32 | 91% |
| ary.Swarm 1.1 | 30 | 100% |
| simonton.nano.MeleeSeed 1.8 | 15 | 100% |
| zyx.nano.Ant 1.1 | 1 | 100% |
| shrub.Silver v048 | 1 | 100% |
| stelo.Mirror 1.1 | 1 | 100% |

Hadur died in 73 of 210 rounds, at a mean tick of 852. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.EvBotNG v12.8 | 32 | 44% | 93 |
| lessonz.robocode.Oz 0.5.0 | 15 | 21% | 37 |
| ary.Swarm 1.1 | 10 | 14% | 29 |
| simonton.nano.MeleeSeed 1.8 | 7 | 10% | 29 |
| shrub.Silver v048 | 4 | 5% | 8 |
| jsal.Jsalbot 1.0 | 3 | 4% | 9 |
| stelo.Mirror 1.1 | 1 | 1% | 3 |
| zyx.nano.Ant 1.1 | 1 | 1% | 2 |

Posture (Hadur's M records, 199 rounds): 151291 melee ticks, 78980 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 47 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (199 rounds): longest scan gap while four or more were alive 47 ticks (199 rounds over 8); rounds whose longest gap at any count was over 8: 199; robots dropped as dead without a death event: 0.

Targeting waves (199 rounds): 47964 sent, 43035 reached their opponent, 6360 virtual hits (14.8% of those reached).

## Melee bench: F42

hadur117.Hadur 3.25.1bb against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 148 over 6 battles (24.7 per battle, most in one battle 30). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.4 | 92.3 | 151 / 210 | 1.70 | 20.9% | 36971 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1bb | 1.0 | 20.9% | 151 |
| wompi.Wallaby 5.1 | 2.0 | 15.1% | 26 |
| maribo.mini.MiniQuester 0.1 | 3.5 | 12.9% | 9 |
| ara.Shera 0.88 | 3.5 | 13.2% | 24 |
| amz.NanoClone 1.41 | 5.0 | 8.9% | 0 |
| dsw.StaticD 1.0 | 6.2 | 7.0% | 1 |
| maribo.IotaCT 1.1 | 7.3 | 6.2% | 0 |
| stelo.MirrorMicro 1.0 | 8.0 | 5.6% | 0 |
| mme.NikeEnhanced 2.0 | 8.7 | 5.8% | 0 |
| de.simpleworks.robocode.bots.swiBot 1.1 | 9.8 | 4.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.9 | 93.0 | 26 / 35 | 6256 |
| 2 | 1 | 71.5 | 92.7 | 27 / 35 | 6017 |
| 3 | 1 | 72.1 | 93.0 | 28 / 35 | 6489 |
| 4 | 1 | 72.1 | 93.7 | 26 / 35 | 6322 |
| 5 | 1 | 71.1 | 91.4 | 23 / 35 | 6236 |
| 6 | 1 | 70.0 | 89.8 | 21 / 35 | 5651 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| wompi.Wallaby 5.1 | 88 | 92% |
| maribo.mini.MiniQuester 0.1 | 50 | 94% |
| ara.Shera 0.88 | 29 | 66% |
| mme.NikeEnhanced 2.0 | 2 | 100% |
| dsw.StaticD 1.0 | 2 | 100% |

Hadur died in 60 of 210 rounds, at a mean tick of 945. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| wompi.Wallaby 5.1 | 24 | 40% | 88 |
| ara.Shera 0.88 | 23 | 38% | 50 |
| maribo.mini.MiniQuester 0.1 | 7 | 12% | 47 |
| amz.NanoClone 1.41 | 3 | 5% | 8 |
| dsw.StaticD 1.0 | 1 | 2% | 9 |
| mme.NikeEnhanced 2.0 | 1 | 2% | 2 |
| stelo.MirrorMicro 1.0 | 0 | 0% | 3 |
| de.simpleworks.robocode.bots.swiBot 1.1 | 0 | 0% | 2 |
| maribo.IotaCT 1.1 | 0 | 0% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 199 rounds): 160955 melee ticks, 54075 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 56 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (199 rounds): longest scan gap while four or more were alive 56 ticks (199 rounds over 8); rounds whose longest gap at any count was over 8: 199; robots dropped as dead without a death event: 0.

Targeting waves (199 rounds): 49076 sent, 44338 reached their opponent, 8252 virtual hits (18.6% of those reached).

## Melee bench: F43

hadur117.Hadur 3.25.1bb against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 175 over 6 battles (29.2 per battle, most in one battle 32). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.6 | 81.7 | 62 / 210 | 2.64 | 16.9% | 27300 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| jk.melee.Neuromancer 7.12 | 1.0 | 20.1% | 125 |
| hadur117.Hadur 3.25.1bb | 2.0 | 16.9% | 62 |
| brainfade.melee.Dusk 0.44 | 3.3 | 12.5% | 18 |
| dummy.micro.Sparrow 2.5 | 4.0 | 11.5% | 2 |
| wcsv.melee.EngineerMelee 0.1 | 4.7 | 10.8% | 1 |
| Krabb.akim2.Akim2 1.1b | 6.0 | 9.5% | 1 |
| jab.DiamondStealer 5 | 7.3 | 7.5% | 0 |
| mz.NanoGod 2.02 | 7.7 | 7.4% | 0 |
| cvt.Firsty 1.0 | 9.0 | 3.3% | 1 |
| sample.SittingDuck 1.0 | 10.0 | 0.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 69.1 | 86.0 | 13 / 35 | 4554 |
| 2 | 2 | 65.7 | 76.5 | 7 / 35 | 4482 |
| 3 | 2 | 66.1 | 79.4 | 9 / 35 | 4174 |
| 4 | 2 | 67.8 | 82.5 | 9 / 35 | 4552 |
| 5 | 2 | 68.2 | 82.2 | 11 / 35 | 4705 |
| 6 | 2 | 68.5 | 83.8 | 13 / 35 | 4833 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| jk.melee.Neuromancer 7.12 | 79 | 30% |
| brainfade.melee.Dusk 0.44 | 17 | 82% |
| dummy.micro.Sparrow 2.5 | 13 | 85% |
| wcsv.melee.EngineerMelee 0.1 | 10 | 100% |
| Krabb.akim2.Akim2 1.1b | 2 | 100% |
| mz.NanoGod 2.02 | 1 | 100% |

Hadur died in 148 of 210 rounds, at a mean tick of 1397. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| jk.melee.Neuromancer 7.12 | 87 | 59% | 118 |
| brainfade.melee.Dusk 0.44 | 25 | 17% | 40 |
| dummy.micro.Sparrow 2.5 | 16 | 11% | 22 |
| wcsv.melee.EngineerMelee 0.1 | 12 | 8% | 18 |
| jab.DiamondStealer 5 | 4 | 3% | 6 |
| mz.NanoGod 2.02 | 3 | 2% | 4 |
| Krabb.akim2.Akim2 1.1b | 1 | 1% | 2 |

Posture (Hadur's M records, 202 rounds): 152493 melee ticks, 146422 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 50 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (202 rounds): longest scan gap while four or more were alive 50 ticks (202 rounds over 8); rounds whose longest gap at any count was over 8: 202; robots dropped as dead without a death event: 0.

Targeting waves (202 rounds): 47216 sent, 42220 reached their opponent, 6512 virtual hits (15.4% of those reached).

## Melee bench: F44

hadur117.Hadur 3.25.1bb against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 2 other Robocode JVMs running (hadur.bench.MeleeRunner x2), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 174 over 6 battles (29.0 per battle, most in one battle 33). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.2 | 94.4 | 158 / 210 | 1.50 | 21.7% | 37254 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1bb | 1.0 | 21.7% | 158 |
| stelo.Liblix 0.3.1 | 2.3 | 14.7% | 37 |
| tzu.TheArtOfWar 1.2 | 2.7 | 13.9% | 13 |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 4.5 | 9.5% | 0 |
| jwirde.Gort 2.0 | 4.8 | 9.1% | 2 |
| disan.Chair 2.2.0 | 6.3 | 7.9% | 0 |
| stf.PanzerGeneral 0.1 | 6.7 | 7.4% | 0 |
| wompi.Quokka 1.6 | 7.7 | 6.5% | 0 |
| amk.jointstrike.JointStrike 0.2 | 9.5 | 4.6% | 0 |
| sample.Crazy 1.0 | 9.5 | 4.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.4 | 93.7 | 26 / 35 | 5503 |
| 2 | 1 | 71.9 | 91.7 | 25 / 35 | 6373 |
| 3 | 1 | 72.4 | 94.6 | 27 / 35 | 6498 |
| 4 | 1 | 73.0 | 96.2 | 28 / 35 | 6490 |
| 5 | 1 | 71.8 | 94.9 | 25 / 35 | 5935 |
| 6 | 1 | 72.7 | 95.2 | 27 / 35 | 6455 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| stelo.Liblix 0.3.1 | 75 | 80% |
| tzu.TheArtOfWar 1.2 | 68 | 93% |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 13 | 100% |
| disan.Chair 2.2.0 | 9 | 100% |
| jwirde.Gort 2.0 | 9 | 89% |
| wompi.Quokka 1.6 | 2 | 100% |
| amk.jointstrike.JointStrike 0.2 | 1 | 100% |
| stf.PanzerGeneral 0.1 | 1 | 100% |

Hadur died in 52 of 210 rounds, at a mean tick of 897. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| stelo.Liblix 0.3.1 | 32 | 62% | 94 |
| tzu.TheArtOfWar 1.2 | 11 | 21% | 66 |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 7 | 13% | 17 |
| jwirde.Gort 2.0 | 1 | 2% | 14 |
| wompi.Quokka 1.6 | 1 | 2% | 4 |
| disan.Chair 2.2.0 | 0 | 0% | 8 |
| stf.PanzerGeneral 0.1 | 0 | 0% | 4 |
| amk.jointstrike.JointStrike 0.2 | 0 | 0% | 2 |
| sample.Crazy 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 198 rounds): 148588 melee ticks, 52786 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 42 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (198 rounds): longest scan gap while four or more were alive 42 ticks (198 rounds over 8); rounds whose longest gap at any count was over 8: 198; robots dropped as dead without a death event: 0.

Targeting waves (198 rounds): 49794 sent, 44928 reached their opponent, 8613 virtual hits (19.2% of those reached).

## Melee bench: F45

hadur117.Hadur 3.25.1bb against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 186 over 6 battles (31.0 per battle, most in one battle 39). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.8 | 90.5 | 123 / 210 | 1.85 | 20.7% | 36112 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1bb | 1.0 | 20.7% | 123 |
| jje.BagPuss 1.2 | 2.3 | 11.9% | 9 |
| eem.IWillFireNoBullet v2.8 | 3.0 | 11.2% | 59 |
| sul.Lunar 1.1 | 4.2 | 10.9% | 13 |
| myl.nano.Graviton 1.10 | 4.8 | 10.3% | 2 |
| hvilela.HVilela 0.9 | 6.7 | 8.9% | 0 |
| fm.claire 1.7 | 6.8 | 8.7% | 1 |
| pez.mini.ChironexFleckeri 0.5 | 7.2 | 8.5% | 5 |
| wit.Deep7 2.0 | 9.3 | 4.7% | 0 |
| abud.ThirdRobo 1.0 | 9.7 | 4.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.9 | 88.6 | 19 / 35 | 5961 |
| 2 | 1 | 71.3 | 92.4 | 22 / 35 | 5986 |
| 3 | 1 | 68.8 | 87.0 | 16 / 35 | 5173 |
| 4 | 1 | 70.6 | 88.3 | 18 / 35 | 6372 |
| 5 | 1 | 72.3 | 95.6 | 25 / 35 | 6155 |
| 6 | 1 | 71.8 | 91.4 | 23 / 35 | 6465 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.IWillFireNoBullet v2.8 | 79 | 59% |
| jje.BagPuss 1.2 | 26 | 88% |
| sul.Lunar 1.1 | 23 | 87% |
| myl.nano.Graviton 1.10 | 16 | 100% |
| pez.mini.ChironexFleckeri 0.5 | 12 | 92% |
| wit.Deep7 2.0 | 4 | 100% |
| fm.claire 1.7 | 1 | 100% |
| hvilela.HVilela 0.9 | 1 | 100% |

Hadur died in 90 of 210 rounds, at a mean tick of 1616. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.IWillFireNoBullet v2.8 | 39 | 43% | 0 |
| jje.BagPuss 1.2 | 13 | 14% | 59 |
| sul.Lunar 1.1 | 12 | 13% | 43 |
| myl.nano.Graviton 1.10 | 9 | 10% | 34 |
| fm.claire 1.7 | 9 | 10% | 19 |
| pez.mini.ChironexFleckeri 0.5 | 4 | 4% | 26 |
| hvilela.HVilela 0.9 | 2 | 2% | 13 |
| wit.Deep7 2.0 | 0 | 0% | 10 |
| abud.ThirdRobo 1.0 | 0 | 0% | 4 |
2 death(s) with no robot to name.

Posture (Hadur's M records, 200 rounds): 190841 melee ticks, 100383 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 54 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (200 rounds): longest scan gap while four or more were alive 54 ticks (200 rounds over 8); rounds whose longest gap at any count was over 8: 200; robots dropped as dead without a death event: 0.

Targeting waves (200 rounds): 57557 sent, 52733 reached their opponent, 7429 virtual hits (14.1% of those reached).

## Melee bench: F46

hadur117.Hadur 3.25.1bb against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 139 over 6 battles (23.2 per battle, most in one battle 28). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.6 | 84.0 | 79 / 210 | 2.44 | 16.9% | 25934 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1bb | 1.8 | 16.9% | 79 |
| kc.mini.Mirage 0.2 | 2.0 | 16.5% | 42 |
| rsalesc.melee.Medina 0.4.5 | 2.2 | 16.6% | 81 |
| mz.MicroSheep 1.0 | 4.2 | 10.5% | 3 |
| cx.Princess 1.0 | 5.0 | 9.7% | 5 |
| sadoner.killer 0.2 | 5.8 | 8.7% | 0 |
| arthord.NanoSatanMelee Beta | 7.0 | 7.3% | 0 |
| jeremyreeder.collective.Prophet 5 | 8.2 | 5.9% | 0 |
| kurios.DOSexe .9a | 8.8 | 5.2% | 0 |
| mbro.Detektor3 0.1.1 | 10.0 | 2.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 3 | 64.6 | 79.7 | 9 / 35 | 3909 |
| 2 | 1 | 66.9 | 86.0 | 14 / 35 | 4195 |
| 3 | 1 | 68.1 | 89.2 | 16 / 35 | 4441 |
| 4 | 3 | 66.4 | 81.6 | 10 / 35 | 4603 |
| 5 | 1 | 67.8 | 86.3 | 18 / 35 | 4482 |
| 6 | 2 | 65.8 | 81.0 | 12 / 35 | 4304 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kc.mini.Mirage 0.2 | 65 | 75% |
| rsalesc.melee.Medina 0.4.5 | 38 | 34% |
| cx.Princess 1.0 | 8 | 88% |
| mz.MicroSheep 1.0 | 6 | 100% |
| arthord.NanoSatanMelee Beta | 3 | 100% |
| sadoner.killer 0.2 | 1 | 100% |

Hadur died in 131 of 210 rounds, at a mean tick of 998. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rsalesc.melee.Medina 0.4.5 | 53 | 40% | 70 |
| kc.mini.Mirage 0.2 | 51 | 39% | 95 |
| mz.MicroSheep 1.0 | 9 | 7% | 16 |
| cx.Princess 1.0 | 5 | 4% | 9 |
| arthord.NanoSatanMelee Beta | 4 | 3% | 7 |
| sadoner.killer 0.2 | 3 | 2% | 4 |
| kurios.DOSexe .9a | 3 | 2% | 3 |
| jeremyreeder.collective.Prophet 5 | 2 | 2% | 3 |
| mbro.Detektor3 0.1.1 | 1 | 1% | 3 |

Posture (Hadur's M records, 201 rounds): 149875 melee ticks, 71037 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 31 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (201 rounds): longest scan gap while four or more were alive 31 ticks (201 rounds over 8); rounds whose longest gap at any count was over 8: 201; robots dropped as dead without a death event: 0.

Targeting waves (201 rounds): 42822 sent, 37870 reached their opponent, 5417 virtual hits (14.3% of those reached).

