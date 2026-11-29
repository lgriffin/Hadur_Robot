# Bench suite: melee-census-317.txt

## Melee bench: F01

hadur117.Hadur 3.25.1ml against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 211 over 6 battles (35.2 per battle, most in one battle 42). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.7 | 90.1 | 114 / 210 | 1.89 | 19.2% | 34121 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1ml | 1.2 | 19.2% | 114 |
| voidious.Diamond 1.8.28 | 1.8 | 18.2% | 86 |
| sgp.JollyNinja 3.53 | 3.8 | 11.5% | 11 |
| simonton.nano.WeekendObsession_Melee 1.0 | 3.8 | 11.0% | 2 |
| lorneswork.Predator 1.0 | 4.5 | 10.4% | 1 |
| mz.MicroGodMelee 1 | 5.8 | 9.7% | 1 |
| adt.Ar2 1.0 | 7.0 | 7.2% | 0 |
| kawigi.sbf.FloodSonnet 0.9 | 8.2 | 5.3% | 0 |
| skm.butterfly 1.0 | 8.8 | 4.4% | 0 |
| mym.EdgeStalker 1.0 | 10.0 | 3.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.5 | 92.1 | 20 / 35 | 5920 |
| 2 | 2 | 68.6 | 86.7 | 15 / 35 | 5504 |
| 3 | 1 | 69.5 | 89.8 | 22 / 35 | 5320 |
| 4 | 1 | 70.9 | 92.7 | 20 / 35 | 6039 |
| 5 | 1 | 68.6 | 87.9 | 16 / 35 | 5614 |
| 6 | 1 | 70.4 | 91.4 | 21 / 35 | 5724 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| voidious.Diamond 1.8.28 | 125 | 59% |
| sgp.JollyNinja 3.53 | 20 | 85% |
| simonton.nano.WeekendObsession_Melee 1.0 | 8 | 100% |
| mz.MicroGodMelee 1 | 7 | 100% |
| lorneswork.Predator 1.0 | 6 | 100% |
| adt.Ar2 1.0 | 2 | 100% |

Hadur died in 101 of 210 rounds, at a mean tick of 1384. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| voidious.Diamond 1.8.28 | 57 | 56% | 134 |
| sgp.JollyNinja 3.53 | 16 | 16% | 24 |
| simonton.nano.WeekendObsession_Melee 1.0 | 9 | 9% | 16 |
| lorneswork.Predator 1.0 | 9 | 9% | 13 |
| mz.MicroGodMelee 1 | 4 | 4% | 16 |
| kawigi.sbf.FloodSonnet 0.9 | 1 | 1% | 2 |
| adt.Ar2 1.0 | 0 | 0% | 4 |
| skm.butterfly 1.0 | 0 | 0% | 1 |
5 death(s) with no robot to name.

Posture (Hadur's M records, 200 rounds): 139294 melee ticks, 244621 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 50 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (200 rounds): longest scan gap while four or more were alive 50 ticks (200 rounds over 8); rounds whose longest gap at any count was over 8: 200; robots dropped as dead without a death event: 0.

Targeting waves (200 rounds): 43658 sent, 38774 reached their opponent, 7296 virtual hits (18.8% of those reached).

## Melee bench: F02

hadur117.Hadur 3.25.1ml against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 261 over 6 battles (43.5 per battle, most in one battle 48). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.1 | 86.6 | 121 / 210 | 2.21 | 19.2% | 31890 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1ml | 1.0 | 19.2% | 121 |
| pulsar.PulsarMax 0.8.9 | 2.3 | 13.6% | 33 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 3.2 | 13.0% | 22 |
| lrem.micro.SpikeSoldier 0.4 | 4.0 | 11.6% | 2 |
| com.cohesiva.robocode.ManOwaR 1.0 | 4.7 | 10.6% | 11 |
| fnc.bandit.Bandit 5.2.0 | 6.7 | 7.8% | 0 |
| sch.Simone 0.3d | 7.0 | 7.9% | 8 |
| Noran.BitchingElk 0.054 | 7.2 | 7.2% | 9 |
| stelo.PatternRobot 1.0 | 9.0 | 5.2% | 3 |
| fullsail.SweetTea 1.1 | 10.0 | 3.9% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.9 | 89.2 | 23 / 35 | 5445 |
| 2 | 1 | 67.9 | 84.4 | 16 / 35 | 5018 |
| 3 | 1 | 67.9 | 82.5 | 20 / 35 | 5209 |
| 4 | 1 | 69.4 | 86.0 | 19 / 35 | 5480 |
| 5 | 1 | 70.0 | 88.9 | 23 / 35 | 5323 |
| 6 | 1 | 69.5 | 88.3 | 20 / 35 | 5415 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rsalesc.roborio.RoborioPorradeiro 1.1b | 48 | 81% |
| pulsar.PulsarMax 0.8.9 | 41 | 61% |
| com.cohesiva.robocode.ManOwaR 1.0 | 27 | 85% |
| sch.Simone 0.3d | 12 | 83% |
| Noran.BitchingElk 0.054 | 11 | 91% |
| lrem.micro.SpikeSoldier 0.4 | 10 | 100% |
| stelo.PatternRobot 1.0 | 2 | 100% |
| fullsail.SweetTea 1.1 | 1 | 100% |

Hadur died in 89 of 210 rounds, at a mean tick of 898. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pulsar.PulsarMax 0.8.9 | 27 | 30% | 57 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 20 | 22% | 61 |
| lrem.micro.SpikeSoldier 0.4 | 11 | 12% | 17 |
| sch.Simone 0.3d | 9 | 10% | 18 |
| com.cohesiva.robocode.ManOwaR 1.0 | 7 | 8% | 27 |
| Noran.BitchingElk 0.054 | 5 | 6% | 17 |
| fnc.bandit.Bandit 5.2.0 | 5 | 6% | 6 |
| stelo.PatternRobot 1.0 | 3 | 3% | 5 |
| fullsail.SweetTea 1.1 | 2 | 2% | 2 |

Posture (Hadur's M records, 198 rounds): 158700 melee ticks, 48317 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 57 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (198 rounds): longest scan gap while four or more were alive 57 ticks (198 rounds over 8); rounds whose longest gap at any count was over 8: 198; robots dropped as dead without a death event: 0.

Targeting waves (198 rounds): 55549 sent, 50842 reached their opponent, 8151 virtual hits (16.0% of those reached).

## Melee bench: F03

hadur117.Hadur 3.25.1ml against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 157 over 6 battles (26.2 per battle, most in one battle 30). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.0 | 93.3 | 180 / 210 | 1.60 | 21.5% | 41073 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1ml | 1.0 | 21.5% | 180 |
| radnor.DoctorBob 1.42 | 2.8 | 13.6% | 10 |
| vuen.Cake 2.51 | 2.8 | 12.8% | 12 |
| kawigi.nano.Lib 1.0 | 3.3 | 12.8% | 6 |
| urdos.URDOS 1.3 | 5.2 | 9.0% | 1 |
| adt.Ar1 2.1 | 6.2 | 7.6% | 0 |
| oa.weak.FlyMk1 0.1 | 6.8 | 6.6% | 0 |
| ghent.ArthurPanzergon 1.0.0 | 8.2 | 5.7% | 0 |
| de.simpleworks.robocode.bots.swiBot 1.0 | 8.8 | 5.6% | 1 |
| bwbaugh.nano.Tirunculus 0.0.0a | 9.8 | 4.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.7 | 89.5 | 27 / 35 | 6538 |
| 2 | 1 | 72.0 | 94.0 | 32 / 35 | 6700 |
| 3 | 1 | 71.4 | 89.5 | 28 / 35 | 6944 |
| 4 | 1 | 73.6 | 98.4 | 33 / 35 | 7362 |
| 5 | 1 | 72.3 | 96.5 | 32 / 35 | 6476 |
| 6 | 1 | 72.1 | 92.1 | 28 / 35 | 7053 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| vuen.Cake 2.51 | 71 | 96% |
| radnor.DoctorBob 1.42 | 64 | 98% |
| kawigi.nano.Lib 1.0 | 46 | 98% |
| adt.Ar1 2.1 | 3 | 100% |
| oa.weak.FlyMk1 0.1 | 1 | 100% |

Hadur died in 31 of 210 rounds, at a mean tick of 639. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| vuen.Cake 2.51 | 10 | 32% | 83 |
| radnor.DoctorBob 1.42 | 7 | 23% | 52 |
| bwbaugh.nano.Tirunculus 0.0.0a | 7 | 23% | 8 |
| kawigi.nano.Lib 1.0 | 3 | 10% | 42 |
| urdos.URDOS 1.3 | 2 | 6% | 6 |
| oa.weak.FlyMk1 0.1 | 1 | 3% | 8 |
| adt.Ar1 2.1 | 1 | 3% | 3 |
| de.simpleworks.robocode.bots.swiBot 1.0 | 0 | 0% | 5 |
| ghent.ArthurPanzergon 1.0.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 198 rounds): 124869 melee ticks, 40133 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 49 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (198 rounds): longest scan gap while four or more were alive 49 ticks (198 rounds over 8); rounds whose longest gap at any count was over 8: 198; robots dropped as dead without a death event: 0.

Targeting waves (198 rounds): 37254 sent, 32360 reached their opponent, 7697 virtual hits (23.8% of those reached).

## Melee bench: F04

hadur117.Hadur 3.25.1ml against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 120 over 6 battles (20.0 per battle, most in one battle 23). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.7 | 87.4 | 63 / 210 | 2.13 | 18.7% | 36481 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 22.0% | 140 |
| hadur117.Hadur 3.25.1ml | 2.0 | 18.7% | 63 |
| apc.LeeroyJenkins2 1.0 | 3.0 | 13.3% | 4 |
| TNT.TNT 0.99.1 | 4.0 | 10.4% | 2 |
| josago.Jorgito 0.16 | 5.0 | 9.1% | 1 |
| css.Delitioner 0.11 | 6.2 | 7.2% | 0 |
| tj.zombie1n 1.0.1 | 7.2 | 6.5% | 0 |
| rampancy.Durandal 2.1d | 7.7 | 5.7% | 0 |
| spin.Bugstard 0.012b | 9.3 | 3.6% | 0 |
| sp.Nanos.Ember 1.1 | 9.7 | 3.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 71.3 | 91.4 | 16 / 35 | 6238 |
| 2 | 2 | 69.1 | 84.1 | 9 / 35 | 6043 |
| 3 | 2 | 70.5 | 89.2 | 10 / 35 | 6256 |
| 4 | 2 | 69.3 | 87.3 | 10 / 35 | 5864 |
| 5 | 2 | 68.9 | 85.7 | 7 / 35 | 6167 |
| 6 | 2 | 69.3 | 86.7 | 11 / 35 | 5913 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 136 | 28% |
| apc.LeeroyJenkins2 1.0 | 14 | 86% |
| TNT.TNT 0.99.1 | 12 | 92% |
| tj.zombie1n 1.0.1 | 1 | 100% |
| josago.Jorgito 0.16 | 1 | 100% |

Hadur died in 147 of 210 rounds, at a mean tick of 2177. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 107 | 73% | 150 |
| apc.LeeroyJenkins2 1.0 | 18 | 12% | 28 |
| TNT.TNT 0.99.1 | 13 | 9% | 23 |
| josago.Jorgito 0.16 | 8 | 5% | 8 |
| tj.zombie1n 1.0.1 | 1 | 1% | 1 |

Posture (Hadur's M records, 199 rounds): 180417 melee ticks, 290833 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 96 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (199 rounds): longest scan gap while four or more were alive 96 ticks (199 rounds over 8); rounds whose longest gap at any count was over 8: 199; robots dropped as dead without a death event: 0.

Targeting waves (199 rounds): 55040 sent, 50132 reached their opponent, 7273 virtual hits (14.5% of those reached).

## Melee bench: F05

hadur117.Hadur 3.25.1ml against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (hadur.bench.MeleeRunner x1), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 136 over 6 battles (22.7 per battle, most in one battle 28). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 64.9 | 78.7 | 48 / 210 | 2.91 | 15.6% | 24526 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| cb.fire.Firestarter 2.0f | 1.2 | 18.0% | 101 |
| justin.DemonicRage 3.4 | 1.8 | 16.8% | 45 |
| hadur117.Hadur 3.25.1ml | 3.0 | 15.6% | 48 |
| wompi.Numbat 2.1 | 4.0 | 12.5% | 8 |
| ms.Ares 0.19 | 5.5 | 9.1% | 2 |
| axeBots.HataMoto 3.09 | 5.5 | 9.1% | 6 |
| supersample.SuperBoxBot 1.0 | 7.5 | 5.6% | 0 |
| davidalves.net.DuelistMicroMelee 1.4 | 7.7 | 5.3% | 0 |
| GarmBox.Oranges 1.0 | 9.2 | 4.3% | 0 |
| Queens_teamrobot.UltraRazor 1.0 | 9.7 | 3.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 3 | 65.5 | 80.6 | 9 / 35 | 4225 |
| 2 | 3 | 64.7 | 76.2 | 9 / 35 | 4198 |
| 3 | 3 | 64.3 | 76.2 | 7 / 35 | 4000 |
| 4 | 3 | 64.9 | 79.7 | 7 / 35 | 4194 |
| 5 | 3 | 64.2 | 78.4 | 6 / 35 | 3910 |
| 6 | 3 | 65.7 | 81.3 | 10 / 35 | 3999 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| cb.fire.Firestarter 2.0f | 45 | 29% |
| justin.DemonicRage 3.4 | 40 | 50% |
| wompi.Numbat 2.1 | 12 | 92% |
| axeBots.HataMoto 3.09 | 4 | 75% |
| ms.Ares 0.19 | 1 | 100% |

Hadur died in 162 of 210 rounds, at a mean tick of 1024. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| cb.fire.Firestarter 2.0f | 67 | 41% | 88 |
| justin.DemonicRage 3.4 | 52 | 32% | 66 |
| wompi.Numbat 2.1 | 21 | 13% | 29 |
| axeBots.HataMoto 3.09 | 12 | 7% | 15 |
| ms.Ares 0.19 | 7 | 4% | 8 |
| davidalves.net.DuelistMicroMelee 1.4 | 1 | 1% | 2 |
| supersample.SuperBoxBot 1.0 | 1 | 1% | 1 |
| GarmBox.Oranges 1.0 | 1 | 1% | 1 |

Posture (Hadur's M records, 202 rounds): 148204 melee ticks, 88528 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 63 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (202 rounds): longest scan gap while four or more were alive 63 ticks (202 rounds over 8); rounds whose longest gap at any count was over 8: 202; robots dropped as dead without a death event: 0.

Targeting waves (202 rounds): 45486 sent, 40311 reached their opponent, 6318 virtual hits (15.7% of those reached).

## Melee bench: F06

hadur117.Hadur 3.25.1ml against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 197 over 6 battles (32.8 per battle, most in one battle 43). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.0 | 93.6 | 154 / 210 | 1.58 | 21.3% | 36518 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1ml | 1.0 | 21.3% | 154 |
| jekl.StoneGhost 0.7 | 2.5 | 14.1% | 17 |
| origin.SleepSiphon 1.7b | 2.8 | 13.8% | 25 |
| pe.minimelee.SandboxMiniMelee 1.1 | 3.7 | 12.1% | 12 |
| mld.Wisdom 1.0 | 5.0 | 10.0% | 0 |
| gg.Wolverine 2.0 | 6.3 | 7.5% | 1 |
| ers.nano.hawk.HawkLA 3.0m | 7.0 | 7.0% | 1 |
| DBall.NUKE 0.1 | 8.2 | 5.9% | 0 |
| spinnercat.Omen 1.0 | 8.5 | 5.7% | 0 |
| sample.Fire 1.0 | 10.0 | 2.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.2 | 91.7 | 24 / 35 | 5875 |
| 2 | 1 | 69.1 | 87.3 | 18 / 35 | 5238 |
| 3 | 1 | 73.2 | 95.9 | 30 / 35 | 6331 |
| 4 | 1 | 72.8 | 96.2 | 27 / 35 | 6193 |
| 5 | 1 | 73.2 | 95.9 | 27 / 35 | 6466 |
| 6 | 1 | 72.7 | 94.6 | 28 / 35 | 6415 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| jekl.StoneGhost 0.7 | 64 | 88% |
| origin.SleepSiphon 1.7b | 57 | 88% |
| pe.minimelee.SandboxMiniMelee 1.1 | 23 | 83% |
| gg.Wolverine 2.0 | 14 | 93% |
| ers.nano.hawk.HawkLA 3.0m | 7 | 86% |
| mld.Wisdom 1.0 | 5 | 100% |
| DBall.NUKE 0.1 | 3 | 100% |
| spinnercat.Omen 1.0 | 1 | 100% |

Hadur died in 57 of 210 rounds, at a mean tick of 920. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| jekl.StoneGhost 0.7 | 20 | 35% | 64 |
| origin.SleepSiphon 1.7b | 19 | 33% | 63 |
| pe.minimelee.SandboxMiniMelee 1.1 | 9 | 16% | 38 |
| mld.Wisdom 1.0 | 4 | 7% | 15 |
| gg.Wolverine 2.0 | 2 | 4% | 12 |
| ers.nano.hawk.HawkLA 3.0m | 2 | 4% | 11 |
| DBall.NUKE 0.1 | 1 | 2% | 6 |
| spinnercat.Omen 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 199 rounds): 144142 melee ticks, 48862 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 41 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (199 rounds): longest scan gap while four or more were alive 41 ticks (199 rounds over 8); rounds whose longest gap at any count was over 8: 199; robots dropped as dead without a death event: 0.

Targeting waves (199 rounds): 43658 sent, 38882 reached their opponent, 8237 virtual hits (21.2% of those reached).

## Melee bench: F07

hadur117.Hadur 3.25.1ml against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 136 over 6 battles (22.7 per battle, most in one battle 26). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.6 | 94.9 | 151 / 210 | 1.46 | 21.8% | 40803 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1ml | 1.0 | 21.8% | 151 |
| rsalesc.melee.Monk 0.3.6c | 2.5 | 16.4% | 24 |
| rtk.Tachikoma 1.0 | 2.5 | 16.4% | 27 |
| franzor.Lizt 1.3.1 | 4.5 | 10.5% | 7 |
| oog.melee.CapuletDroid 1.1 | 4.5 | 10.6% | 2 |
| lrem.micro.MoggFanatic 0.2 | 6.2 | 8.3% | 0 |
| exauge.GateKeeper 1.1.121g | 6.8 | 7.5% | 0 |
| skm.PateranBotlock2 1.0 | 8.0 | 4.3% | 0 |
| sample.Target 1.0 | 9.3 | 2.3% | 0 |
| drd.Dreadknoght 0.9 | 9.7 | 1.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.5 | 95.2 | 24 / 35 | 6802 |
| 2 | 1 | 73.5 | 93.3 | 23 / 35 | 6916 |
| 3 | 1 | 73.7 | 93.3 | 27 / 35 | 6989 |
| 4 | 1 | 73.6 | 95.9 | 27 / 35 | 6616 |
| 5 | 1 | 73.6 | 96.2 | 27 / 35 | 6734 |
| 6 | 1 | 73.5 | 95.2 | 23 / 35 | 6746 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rtk.Tachikoma 1.0 | 105 | 82% |
| rsalesc.melee.Monk 0.3.6c | 57 | 67% |
| franzor.Lizt 1.3.1 | 18 | 67% |
| oog.melee.CapuletDroid 1.1 | 15 | 100% |

Hadur died in 59 of 210 rounds, at a mean tick of 1413. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rtk.Tachikoma 1.0 | 25 | 42% | 98 |
| rsalesc.melee.Monk 0.3.6c | 23 | 39% | 73 |
| franzor.Lizt 1.3.1 | 7 | 12% | 2 |
| lrem.micro.MoggFanatic 0.2 | 2 | 3% | 3 |
| oog.melee.CapuletDroid 1.1 | 1 | 2% | 26 |
| skm.PateranBotlock2 1.0 | 1 | 2% | 1 |
| exauge.GateKeeper 1.1.121g | 0 | 0% | 4 |

Posture (Hadur's M records, 199 rounds): 173923 melee ticks, 127727 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 49 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (199 rounds): longest scan gap while four or more were alive 49 ticks (199 rounds over 8); rounds whose longest gap at any count was over 8: 199; robots dropped as dead without a death event: 0.

Targeting waves (199 rounds): 51558 sent, 46680 reached their opponent, 8702 virtual hits (18.6% of those reached).

## Melee bench: F08

hadur117.Hadur 3.25.1ml against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 223 over 6 battles (37.2 per battle, most in one battle 42). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.7 | 91.7 | 136 / 210 | 1.74 | 19.8% | 29822 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1ml | 1.0 | 19.8% | 136 |
| tm.Yuugao 1.0 | 2.5 | 13.0% | 24 |
| shrub.Vapour v159 | 2.7 | 12.8% | 26 |
| Krabb.sliNk.Garm 0.9u | 3.8 | 11.3% | 11 |
| com.spp.robocode.MostlyHarmless 010 | 5.5 | 9.6% | 5 |
| jwst.DAD.DarkAndDarker 1.1 | 6.2 | 8.4% | 7 |
| m3thos.Eva00 1.1 | 6.3 | 8.6% | 1 |
| qualidafial.MajorDick 1.0.1 | 8.0 | 6.4% | 0 |
| SHAM.WOW 1.4 | 9.3 | 5.2% | 0 |
| zyx.nano.BacillusComma 1.0 | 9.7 | 4.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.3 | 91.1 | 19 / 35 | 5061 |
| 2 | 1 | 70.3 | 90.8 | 25 / 35 | 5307 |
| 3 | 1 | 69.8 | 91.7 | 21 / 35 | 5170 |
| 4 | 1 | 69.3 | 90.2 | 23 / 35 | 4782 |
| 5 | 1 | 70.0 | 93.7 | 26 / 35 | 4794 |
| 6 | 1 | 69.6 | 93.0 | 22 / 35 | 4708 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| tm.Yuugao 1.0 | 51 | 86% |
| shrub.Vapour v159 | 41 | 76% |
| Krabb.sliNk.Garm 0.9u | 30 | 77% |
| com.spp.robocode.MostlyHarmless 010 | 20 | 90% |
| m3thos.Eva00 1.1 | 10 | 90% |
| jwst.DAD.DarkAndDarker 1.1 | 9 | 78% |
| qualidafial.MajorDick 1.0.1 | 3 | 100% |
| SHAM.WOW 1.4 | 1 | 100% |

Hadur died in 75 of 210 rounds, at a mean tick of 894. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| shrub.Vapour v159 | 21 | 28% | 47 |
| Krabb.sliNk.Garm 0.9u | 16 | 21% | 36 |
| tm.Yuugao 1.0 | 13 | 17% | 60 |
| com.spp.robocode.MostlyHarmless 010 | 13 | 17% | 28 |
| jwst.DAD.DarkAndDarker 1.1 | 5 | 7% | 14 |
| m3thos.Eva00 1.1 | 4 | 5% | 15 |
| zyx.nano.BacillusComma 1.0 | 2 | 3% | 4 |
| SHAM.WOW 1.4 | 1 | 1% | 3 |

Posture (Hadur's M records, 199 rounds): 149354 melee ticks, 48594 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 55 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (199 rounds): longest scan gap while four or more were alive 55 ticks (199 rounds over 8); rounds whose longest gap at any count was over 8: 199; robots dropped as dead without a death event: 0.

Targeting waves (199 rounds): 48087 sent, 42984 reached their opponent, 7277 virtual hits (16.9% of those reached).

## Melee bench: F09

hadur117.Hadur 3.25.1ml against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (hadur.bench.MeleeRunner x1), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 182 over 6 battles (30.3 per battle, most in one battle 41). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 65.8 | 81.2 | 91 / 210 | 2.69 | 16.7% | 23275 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1ml | 1.3 | 16.7% | 91 |
| positive.Portia 1.26e | 2.0 | 15.8% | 68 |
| kc.micro.Figment 1.0 | 2.7 | 14.6% | 28 |
| pedersen.Grishnakh 1.0 | 4.3 | 11.0% | 12 |
| yagami.Tidus 0.11 | 4.7 | 10.6% | 1 |
| mc2.enemy.Original 0.9 | 6.2 | 8.2% | 6 |
| dft.Calliope 5.6 | 7.0 | 7.1% | 3 |
| step.nanoPri 1.0 | 8.8 | 5.5% | 0 |
| robar.nano.Assertive_Melee 0.2 | 9.0 | 5.3% | 0 |
| rdm.Dueler 0.4x | 9.0 | 5.0% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 65.4 | 78.7 | 15 / 35 | 3992 |
| 2 | 1 | 65.4 | 80.0 | 18 / 35 | 3632 |
| 3 | 1 | 67.3 | 84.8 | 16 / 35 | 4098 |
| 4 | 1 | 65.6 | 82.5 | 15 / 35 | 3701 |
| 5 | 1 | 66.1 | 82.5 | 14 / 35 | 3963 |
| 6 | 2 | 65.2 | 78.7 | 13 / 35 | 3889 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| positive.Portia 1.26e | 55 | 56% |
| kc.micro.Figment 1.0 | 35 | 91% |
| pedersen.Grishnakh 1.0 | 14 | 71% |
| yagami.Tidus 0.11 | 8 | 100% |
| mc2.enemy.Original 0.9 | 8 | 88% |
| dft.Calliope 5.6 | 4 | 75% |

Hadur died in 119 of 210 rounds, at a mean tick of 791. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| positive.Portia 1.26e | 39 | 33% | 72 |
| kc.micro.Figment 1.0 | 24 | 20% | 54 |
| mc2.enemy.Original 0.9 | 14 | 12% | 23 |
| pedersen.Grishnakh 1.0 | 13 | 11% | 18 |
| yagami.Tidus 0.11 | 10 | 8% | 18 |
| dft.Calliope 5.6 | 8 | 7% | 12 |
| robar.nano.Assertive_Melee 0.2 | 6 | 5% | 7 |
| step.nanoPri 1.0 | 4 | 3% | 5 |
| rdm.Dueler 0.4x | 1 | 1% | 1 |

Posture (Hadur's M records, 200 rounds): 144315 melee ticks, 51720 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 38 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (200 rounds): longest scan gap while four or more were alive 38 ticks (200 rounds over 8); rounds whose longest gap at any count was over 8: 200; robots dropped as dead without a death event: 0.

Targeting waves (200 rounds): 47162 sent, 42249 reached their opponent, 5793 virtual hits (13.7% of those reached).

## Melee bench: F10

hadur117.Hadur 3.25.1ml against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 235 over 6 battles (39.2 per battle, most in one battle 43). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.0 | 95.6 | 178 / 210 | 1.40 | 21.4% | 36635 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1ml | 1.0 | 21.4% | 178 |
| DTF.Kludgy 1.2b | 2.0 | 14.4% | 14 |
| ejb.Polaris 1.0.1 | 3.5 | 12.0% | 8 |
| ne.Chimera 1.2 | 3.5 | 12.2% | 5 |
| vStar.RAFzilla 2.15 | 5.3 | 10.5% | 1 |
| tvv.micro.Antares 1.1.1 | 5.7 | 9.7% | 2 |
| kurios.DOSexe .9b | 7.8 | 5.3% | 0 |
| sam.Samspin 1.0 | 8.0 | 5.3% | 1 |
| Grystrion.RandomTrackerNOREV 1.0 | 8.2 | 5.0% | 0 |
| donjezza.Muncho 1.0 | 10.0 | 4.3% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.2 | 96.2 | 30 / 35 | 6157 |
| 2 | 1 | 72.7 | 97.5 | 30 / 35 | 6260 |
| 3 | 1 | 72.0 | 96.8 | 29 / 35 | 5835 |
| 4 | 1 | 71.8 | 95.6 | 30 / 35 | 5861 |
| 5 | 1 | 71.3 | 92.7 | 29 / 35 | 6313 |
| 6 | 1 | 72.2 | 94.6 | 30 / 35 | 6209 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| DTF.Kludgy 1.2b | 67 | 96% |
| ejb.Polaris 1.0.1 | 40 | 93% |
| ne.Chimera 1.2 | 37 | 97% |
| vStar.RAFzilla 2.15 | 24 | 100% |
| tvv.micro.Antares 1.1.1 | 14 | 100% |
| donjezza.Muncho 1.0 | 2 | 50% |
| kurios.DOSexe .9b | 2 | 100% |
| sam.Samspin 1.0 | 1 | 0% |

Hadur died in 33 of 210 rounds, at a mean tick of 832. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| DTF.Kludgy 1.2b | 10 | 30% | 72 |
| ejb.Polaris 1.0.1 | 8 | 24% | 40 |
| ne.Chimera 1.2 | 8 | 24% | 37 |
| vStar.RAFzilla 2.15 | 2 | 6% | 26 |
| kurios.DOSexe .9b | 2 | 6% | 10 |
| sam.Samspin 1.0 | 1 | 3% | 4 |
| Grystrion.RandomTrackerNOREV 1.0 | 1 | 3% | 4 |
| donjezza.Muncho 1.0 | 1 | 3% | 3 |
| tvv.micro.Antares 1.1.1 | 0 | 0% | 10 |

Posture (Hadur's M records, 198 rounds): 138771 melee ticks, 61010 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 48 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (198 rounds): longest scan gap while four or more were alive 48 ticks (198 rounds over 8); rounds whose longest gap at any count was over 8: 198; robots dropped as dead without a death event: 0.

Targeting waves (198 rounds): 44642 sent, 39735 reached their opponent, 6960 virtual hits (17.5% of those reached).

## Melee bench: F11

hadur117.Hadur 3.25.1ml against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 226 over 6 battles (37.7 per battle, most in one battle 42). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.2 | 86.2 | 104 / 210 | 2.24 | 17.9% | 25410 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1ml | 1.0 | 17.9% | 104 |
| rz.Aleph 0.34 | 2.0 | 16.0% | 57 |
| cx.mini.Nimrod 0.55 | 3.0 | 12.7% | 19 |
| djc.DynaBot 0.1.1 | 4.0 | 10.4% | 13 |
| br2.MobyDickBot 1.6 | 6.0 | 8.6% | 7 |
| rdt199.Warlord 0.73 | 6.2 | 8.6% | 6 |
| uji.YellohFellah 1.0 | 6.5 | 8.0% | 5 |
| KiraNL.Chupacabra 0.4 | 7.3 | 8.0% | 2 |
| jeremyreeder.Vincent 2011.12.09 | 9.2 | 5.2% | 0 |
| stelo.MirrorNano 1.3 | 9.8 | 4.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.2 | 87.9 | 20 / 35 | 4635 |
| 2 | 1 | 67.7 | 86.7 | 20 / 35 | 4199 |
| 3 | 1 | 67.2 | 86.7 | 16 / 35 | 4301 |
| 4 | 1 | 68.2 | 89.2 | 20 / 35 | 4153 |
| 5 | 1 | 66.8 | 86.3 | 16 / 35 | 4070 |
| 6 | 1 | 65.1 | 80.6 | 12 / 35 | 4052 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rz.Aleph 0.34 | 58 | 62% |
| cx.mini.Nimrod 0.55 | 29 | 76% |
| djc.DynaBot 0.1.1 | 20 | 75% |
| rdt199.Warlord 0.73 | 13 | 85% |
| br2.MobyDickBot 1.6 | 12 | 100% |
| uji.YellohFellah 1.0 | 8 | 100% |
| KiraNL.Chupacabra 0.4 | 1 | 0% |

Hadur died in 107 of 210 rounds, at a mean tick of 909. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rz.Aleph 0.34 | 40 | 37% | 86 |
| cx.mini.Nimrod 0.55 | 19 | 18% | 29 |
| djc.DynaBot 0.1.1 | 16 | 15% | 29 |
| rdt199.Warlord 0.73 | 12 | 11% | 25 |
| KiraNL.Chupacabra 0.4 | 6 | 6% | 9 |
| uji.YellohFellah 1.0 | 5 | 5% | 14 |
| br2.MobyDickBot 1.6 | 5 | 5% | 13 |
| jeremyreeder.Vincent 2011.12.09 | 3 | 3% | 4 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 199 rounds): 154362 melee ticks, 55251 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 57 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (199 rounds): longest scan gap while four or more were alive 57 ticks (199 rounds over 8); rounds whose longest gap at any count was over 8: 199; robots dropped as dead without a death event: 0.

Targeting waves (199 rounds): 49265 sent, 44300 reached their opponent, 5657 virtual hits (12.8% of those reached).

## Melee bench: F12

hadur117.Hadur 3.25.1ml against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 227 over 6 battles (37.8 per battle, most in one battle 45). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.2 | 87.7 | 125 / 210 | 2.11 | 18.6% | 25709 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1ml | 1.0 | 18.6% | 125 |
| bts.wiki.RipCurl 0.9b | 2.3 | 13.8% | 35 |
| nat.PallasHawk 1.0 | 2.8 | 13.1% | 25 |
| darkcanuck.Leon 1.01 | 4.0 | 12.0% | 9 |
| brainfade.melee.Genghis 0.36 | 4.8 | 10.8% | 14 |
| jrm.Test0 1.0 | 6.0 | 8.1% | 1 |
| cs.sheldor.Talon 1.1 | 7.3 | 6.5% | 0 |
| jp.Perpy 16.0 | 8.5 | 6.0% | 0 |
| stuff.Vlad 0.1 | 8.8 | 5.7% | 0 |
| jaybot.bots.Oddball 4.0 | 9.3 | 5.4% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 66.9 | 84.4 | 18 / 35 | 4121 |
| 2 | 1 | 69.5 | 92.4 | 23 / 35 | 4483 |
| 3 | 1 | 67.7 | 85.7 | 20 / 35 | 4186 |
| 4 | 1 | 66.8 | 82.5 | 17 / 35 | 4283 |
| 5 | 1 | 68.7 | 87.6 | 24 / 35 | 4355 |
| 6 | 1 | 69.7 | 93.3 | 23 / 35 | 4281 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| bts.wiki.RipCurl 0.9b | 50 | 80% |
| darkcanuck.Leon 1.01 | 45 | 91% |
| nat.PallasHawk 1.0 | 40 | 80% |
| brainfade.melee.Genghis 0.36 | 12 | 67% |
| jaybot.bots.Oddball 4.0 | 2 | 100% |
| jp.Perpy 16.0 | 1 | 100% |
| jrm.Test0 1.0 | 1 | 100% |

Hadur died in 86 of 210 rounds, at a mean tick of 677. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| bts.wiki.RipCurl 0.9b | 28 | 33% | 52 |
| nat.PallasHawk 1.0 | 18 | 21% | 49 |
| darkcanuck.Leon 1.01 | 12 | 14% | 55 |
| brainfade.melee.Genghis 0.36 | 12 | 14% | 25 |
| jrm.Test0 1.0 | 7 | 8% | 9 |
| jp.Perpy 16.0 | 3 | 3% | 7 |
| jaybot.bots.Oddball 4.0 | 3 | 3% | 7 |
| stuff.Vlad 0.1 | 2 | 2% | 2 |
| cs.sheldor.Talon 1.1 | 1 | 1% | 4 |

Posture (Hadur's M records, 199 rounds): 126929 melee ticks, 36839 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 41 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (199 rounds): longest scan gap while four or more were alive 41 ticks (199 rounds over 8); rounds whose longest gap at any count was over 8: 199; robots dropped as dead without a death event: 0.

Targeting waves (199 rounds): 42661 sent, 37565 reached their opponent, 5903 virtual hits (15.7% of those reached).

## Melee bench: F13

hadur117.Hadur 3.25.1ml against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 223 over 6 battles (37.2 per battle, most in one battle 43). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.7 | 84.0 | 89 / 210 | 2.44 | 17.0% | 26798 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1ml | 1.5 | 17.0% | 89 |
| ags.Glacier 0.2.11 | 1.8 | 16.3% | 38 |
| mn.Combat 3.25.0 | 2.7 | 15.5% | 55 |
| shinh.Entangled 0.3 | 4.3 | 11.7% | 16 |
| gh.micro.Gruweltje 0.7 | 4.7 | 11.4% | 12 |
| apc.Colossus2 0.17 | 6.2 | 8.1% | 1 |
| stelo.Wang 1.0 | 6.8 | 7.3% | 2 |
| ayk.WallHugger 1.0 | 8.2 | 4.9% | 0 |
| maribo.FollowFire 1 | 8.8 | 4.6% | 0 |
| sample.Tracker 1.0 | 10.0 | 3.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.2 | 89.8 | 19 / 35 | 4685 |
| 2 | 2 | 66.3 | 82.9 | 11 / 35 | 4421 |
| 3 | 3 | 64.8 | 77.1 | 14 / 35 | 4187 |
| 4 | 1 | 67.5 | 83.5 | 15 / 35 | 4870 |
| 5 | 1 | 66.9 | 86.3 | 16 / 35 | 4157 |
| 6 | 1 | 66.5 | 84.4 | 14 / 35 | 4478 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| ags.Glacier 0.2.11 | 51 | 71% |
| mn.Combat 3.25.0 | 43 | 65% |
| gh.micro.Gruweltje 0.7 | 13 | 62% |
| shinh.Entangled 0.3 | 12 | 67% |
| stelo.Wang 1.0 | 5 | 80% |
| apc.Colossus2 0.17 | 5 | 100% |

Hadur died in 122 of 210 rounds, at a mean tick of 828. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| mn.Combat 3.25.0 | 40 | 33% | 75 |
| ags.Glacier 0.2.11 | 32 | 26% | 62 |
| gh.micro.Gruweltje 0.7 | 17 | 14% | 26 |
| shinh.Entangled 0.3 | 16 | 13% | 25 |
| stelo.Wang 1.0 | 10 | 8% | 12 |
| maribo.FollowFire 1 | 4 | 3% | 4 |
| apc.Colossus2 0.17 | 2 | 2% | 6 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 201 rounds): 145469 melee ticks, 56633 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 82 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (201 rounds): longest scan gap while four or more were alive 82 ticks (201 rounds over 8); rounds whose longest gap at any count was over 8: 201; robots dropped as dead without a death event: 0.

Targeting waves (201 rounds): 41991 sent, 36747 reached their opponent, 5558 virtual hits (15.1% of those reached).

## Melee bench: F14

hadur117.Hadur 3.25.1ml against 8 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 237 over 6 battles (39.5 per battle, most in one battle 44). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.8 | 98.6 | 196 / 210 | 1.11 | 25.0% | 38572 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1ml | 1.0 | 25.0% | 196 |
| simonton.micro.Sprout 1.1.3 | 2.0 | 16.9% | 12 |
| sanyi.mikrobi.Roberto 1.0 | 3.2 | 11.2% | 1 |
| Lo_Ian.Gandalf_V4 4.0 | 4.2 | 10.6% | 0 |
| co.edu.usb.rc.LidisTron 1.0 | 5.3 | 9.6% | 1 |
| dmh.robocode.robot.RedDwarf 0.4 | 5.8 | 9.4% | 0 |
| sheldor.micro.PointInLineRRAL 1.0 | 6.5 | 8.9% | 0 |
| pa.Improved 1.0 | 8.0 | 6.9% | 0 |
| sample.TrackFire 1.0 | 9.0 | 1.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.3 | 99.6 | 34 / 35 | 6834 |
| 2 | 1 | 73.6 | 97.9 | 32 / 35 | 6361 |
| 3 | 1 | 74.0 | 97.9 | 31 / 35 | 6662 |
| 4 | 1 | 72.7 | 97.1 | 31 / 35 | 5865 |
| 5 | 1 | 74.4 | 100.0 | 35 / 35 | 6637 |
| 6 | 1 | 73.5 | 99.3 | 33 / 35 | 6213 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| simonton.micro.Sprout 1.1.3 | 123 | 94% |
| sanyi.mikrobi.Roberto 1.0 | 36 | 100% |
| sheldor.micro.PointInLineRRAL 1.0 | 24 | 100% |
| co.edu.usb.rc.LidisTron 1.0 | 10 | 90% |
| Lo_Ian.Gandalf_V4 4.0 | 7 | 100% |
| dmh.robocode.robot.RedDwarf 0.4 | 2 | 100% |
| pa.Improved 1.0 | 2 | 100% |

Hadur died in 14 of 210 rounds, at a mean tick of 972. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| simonton.micro.Sprout 1.1.3 | 10 | 71% | 114 |
| sanyi.mikrobi.Roberto 1.0 | 1 | 7% | 47 |
| sheldor.micro.PointInLineRRAL 1.0 | 1 | 7% | 26 |
| co.edu.usb.rc.LidisTron 1.0 | 1 | 7% | 8 |
| dmh.robocode.robot.RedDwarf 0.4 | 1 | 7% | 3 |
| Lo_Ian.Gandalf_V4 4.0 | 0 | 0% | 6 |
| pa.Improved 1.0 | 0 | 0% | 2 |

Posture (Hadur's M records, 198 rounds): 123871 melee ticks, 55173 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 49 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (198 rounds): longest scan gap while four or more were alive 49 ticks (198 rounds over 8); rounds whose longest gap at any count was over 8: 198; robots dropped as dead without a death event: 0.

Targeting waves (198 rounds): 35835 sent, 31623 reached their opponent, 7662 virtual hits (24.2% of those reached).

## Melee bench: F15

hadur117.Hadur 3.25.1ml against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 244 over 6 battles (40.7 per battle, most in one battle 49). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.5 | 87.7 | 132 / 210 | 2.11 | 19.4% | 32075 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1ml | 1.0 | 19.4% | 132 |
| kawigi.micro.Shiz 1.1 | 2.3 | 13.9% | 24 |
| mld.DustBunny 3.8 | 3.0 | 13.0% | 6 |
| emp.Yngwie 1.11 | 4.0 | 12.3% | 31 |
| cb.nano.Insomnia 1.0 | 5.0 | 10.4% | 8 |
| kawigi.robot.Girl 1.2 | 5.7 | 8.9% | 10 |
| lambdaxy.TBot 0.1 | 7.2 | 7.0% | 0 |
| Grystrion.TrackerWO 1.0 | 7.8 | 6.5% | 0 |
| com.cgarias.rc.AdvancedTrackerII 1.0 | 9.5 | 4.2% | 0 |
| divineomega.TrialBot 0.003 | 9.5 | 4.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.6 | 87.9 | 24 / 35 | 5196 |
| 2 | 1 | 68.2 | 83.8 | 18 / 35 | 5338 |
| 3 | 1 | 69.2 | 84.1 | 21 / 35 | 5622 |
| 4 | 1 | 70.0 | 88.9 | 24 / 35 | 5184 |
| 5 | 1 | 71.0 | 92.4 | 23 / 35 | 5616 |
| 6 | 1 | 69.3 | 88.9 | 22 / 35 | 5119 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| emp.Yngwie 1.11 | 54 | 80% |
| mld.DustBunny 3.8 | 33 | 94% |
| kawigi.micro.Shiz 1.1 | 29 | 97% |
| kawigi.robot.Girl 1.2 | 17 | 88% |
| cb.nano.Insomnia 1.0 | 16 | 88% |
| Grystrion.TrackerWO 1.0 | 1 | 100% |

Hadur died in 79 of 210 rounds, at a mean tick of 874. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| emp.Yngwie 1.11 | 25 | 32% | 84 |
| mld.DustBunny 3.8 | 16 | 20% | 41 |
| cb.nano.Insomnia 1.0 | 12 | 15% | 18 |
| kawigi.micro.Shiz 1.1 | 11 | 14% | 35 |
| kawigi.robot.Girl 1.2 | 9 | 11% | 14 |
| Grystrion.TrackerWO 1.0 | 3 | 4% | 5 |
| divineomega.TrialBot 0.003 | 1 | 1% | 8 |
| lambdaxy.TBot 0.1 | 1 | 1% | 4 |
| com.cgarias.rc.AdvancedTrackerII 1.0 | 0 | 0% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 199 rounds): 156426 melee ticks, 51200 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 48 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (199 rounds): longest scan gap while four or more were alive 48 ticks (199 rounds over 8); rounds whose longest gap at any count was over 8: 199; robots dropped as dead without a death event: 0.

Targeting waves (199 rounds): 50635 sent, 45814 reached their opponent, 7150 virtual hits (15.6% of those reached).

## Melee bench: F16

hadur117.Hadur 3.25.1ml against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 215 over 6 battles (35.8 per battle, most in one battle 43). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.2 | 90.4 | 140 / 210 | 1.87 | 20.5% | 35781 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1ml | 1.0 | 20.5% | 140 |
| gh.Griezel 0.5.2 | 2.0 | 16.0% | 37 |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 3.0 | 13.9% | 9 |
| techdude.forest.FlamingForest 1.1 | 4.3 | 10.4% | 17 |
| bvh.fnr.Fenrir 0.36l | 5.5 | 9.7% | 2 |
| tvv.nano.Polaris 1.2 | 5.7 | 8.9% | 4 |
| stelo.IntrinsicVolatility 1.4 | 6.5 | 7.3% | 1 |
| repositorio.NanoStep 1.0 | 8.3 | 4.8% | 0 |
| asd.Cthulhu 1.3 | 9.2 | 4.3% | 0 |
| divineomega.DivineBot 1.9.4.5 | 9.5 | 4.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.4 | 89.8 | 23 / 35 | 6004 |
| 2 | 1 | 71.7 | 91.7 | 25 / 35 | 6106 |
| 3 | 1 | 72.1 | 92.4 | 25 / 35 | 6225 |
| 4 | 1 | 70.5 | 88.6 | 22 / 35 | 5678 |
| 5 | 1 | 71.0 | 88.9 | 22 / 35 | 6078 |
| 6 | 1 | 70.6 | 90.8 | 23 / 35 | 5690 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| gh.Griezel 0.5.2 | 78 | 90% |
| techdude.forest.FlamingForest 1.1 | 35 | 94% |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 22 | 86% |
| tvv.nano.Polaris 1.2 | 7 | 86% |
| bvh.fnr.Fenrir 0.36l | 6 | 83% |
| stelo.IntrinsicVolatility 1.4 | 4 | 100% |
| divineomega.DivineBot 1.9.4.5 | 3 | 100% |

Hadur died in 70 of 210 rounds, at a mean tick of 954. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| gh.Griezel 0.5.2 | 22 | 31% | 90 |
| bvh.fnr.Fenrir 0.36l | 13 | 19% | 21 |
| techdude.forest.FlamingForest 1.1 | 12 | 17% | 43 |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 12 | 17% | 28 |
| tvv.nano.Polaris 1.2 | 4 | 6% | 9 |
| stelo.IntrinsicVolatility 1.4 | 3 | 4% | 8 |
| asd.Cthulhu 1.3 | 2 | 3% | 4 |
| divineomega.DivineBot 1.9.4.5 | 2 | 3% | 4 |
| repositorio.NanoStep 1.0 | 0 | 0% | 2 |

Posture (Hadur's M records, 200 rounds): 175581 melee ticks, 76656 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 39 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (200 rounds): longest scan gap while four or more were alive 39 ticks (200 rounds over 8); rounds whose longest gap at any count was over 8: 200; robots dropped as dead without a death event: 0.

Targeting waves (200 rounds): 55414 sent, 50571 reached their opponent, 8037 virtual hits (15.9% of those reached).

## Melee bench: F17

hadur117.Hadur 3.25.1ml against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 224 over 6 battles (37.3 per battle, most in one battle 47). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.9 | 88.9 | 140 / 210 | 2.00 | 20.5% | 37110 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1ml | 1.0 | 20.5% | 140 |
| et.Predator 1.8 | 2.2 | 13.5% | 18 |
| oog.melee.Mercutio 1.0 | 3.0 | 12.7% | 23 |
| cx.BlestPain 1.41 | 4.0 | 11.7% | 18 |
| ahf.NanoAndrew .4 | 5.7 | 9.9% | 6 |
| maribo.melee.BMV 0.1 | 5.8 | 8.9% | 1 |
| nic.Nicator 2.4 | 6.3 | 9.1% | 5 |
| edu.otg.spr.TheTeacher 1.2 | 8.0 | 5.7% | 0 |
| tex.Longbot 0.4 | 9.0 | 5.5% | 0 |
| goblin.Bender 2.4 | 10.0 | 2.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.1 | 92.1 | 25 / 35 | 6573 |
| 2 | 1 | 68.0 | 80.3 | 18 / 35 | 5639 |
| 3 | 1 | 70.7 | 87.6 | 23 / 35 | 6211 |
| 4 | 1 | 71.3 | 91.4 | 23 / 35 | 6333 |
| 5 | 1 | 71.1 | 90.5 | 22 / 35 | 6003 |
| 6 | 1 | 72.1 | 91.7 | 29 / 35 | 6351 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| oog.melee.Mercutio 1.0 | 53 | 85% |
| et.Predator 1.8 | 47 | 87% |
| cx.BlestPain 1.41 | 36 | 86% |
| ahf.NanoAndrew .4 | 13 | 92% |
| maribo.melee.BMV 0.1 | 6 | 100% |
| nic.Nicator 2.4 | 3 | 100% |
| edu.otg.spr.TheTeacher 1.2 | 2 | 100% |

Hadur died in 71 of 210 rounds, at a mean tick of 910. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| et.Predator 1.8 | 23 | 32% | 54 |
| cx.BlestPain 1.41 | 16 | 23% | 58 |
| oog.melee.Mercutio 1.0 | 14 | 20% | 55 |
| ahf.NanoAndrew .4 | 9 | 13% | 15 |
| maribo.melee.BMV 0.1 | 3 | 4% | 13 |
| nic.Nicator 2.4 | 3 | 4% | 9 |
| goblin.Bender 2.4 | 1 | 1% | 1 |
| tex.Longbot 0.4 | 1 | 1% | 1 |
| edu.otg.spr.TheTeacher 1.2 | 0 | 0% | 4 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 200 rounds): 155184 melee ticks, 101760 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 615 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (200 rounds): longest scan gap while four or more were alive 426 ticks (200 rounds over 8); rounds whose longest gap at any count was over 8: 200; robots dropped as dead without a death event: 0.

Targeting waves (200 rounds): 50909 sent, 46000 reached their opponent, 9515 virtual hits (20.7% of those reached).

## Melee bench: F18

hadur117.Hadur 3.25.1ml against 8 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 5 other Robocode JVMs running (hadur.bench.MeleeRunner x5), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 242 over 6 battles (40.3 per battle, most in one battle 46). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.0 | 93.0 | 163 / 210 | 1.56 | 23.0% | 30500 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1ml | 1.0 | 23.0% | 163 |
| agd.Mooserwirt2 2.7 | 2.2 | 13.9% | 22 |
| uji.DBH 1.1 | 3.3 | 12.8% | 9 |
| sigterm.Sigterm 1.0 | 3.8 | 11.1% | 10 |
| spinnercat.Robovirus 2.718 | 5.0 | 10.0% | 2 |
| ratosh.Nobo 0.21 | 6.2 | 8.9% | 2 |
| kawigi.mini.Fhqwhgads 1.1 | 6.7 | 8.5% | 1 |
| WarfaJibril.Jibril_Warfa_Andromeda 1.11 | 8.3 | 6.1% | 1 |
| stelo.WangRobot 1.0 | 8.5 | 5.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.6 | 90.0 | 24 / 35 | 4923 |
| 2 | 1 | 71.1 | 93.6 | 26 / 35 | 4903 |
| 3 | 1 | 70.7 | 93.9 | 27 / 35 | 4900 |
| 4 | 1 | 72.4 | 96.4 | 31 / 35 | 5341 |
| 5 | 1 | 71.7 | 93.6 | 31 / 35 | 5251 |
| 6 | 1 | 70.4 | 90.7 | 24 / 35 | 5182 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| uji.DBH 1.1 | 53 | 92% |
| agd.Mooserwirt2 2.7 | 50 | 86% |
| sigterm.Sigterm 1.0 | 34 | 94% |
| spinnercat.Robovirus 2.718 | 21 | 95% |
| stelo.WangRobot 1.0 | 9 | 100% |
| WarfaJibril.Jibril_Warfa_Andromeda 1.11 | 4 | 100% |
| kawigi.mini.Fhqwhgads 1.1 | 4 | 75% |
| ratosh.Nobo 0.21 | 3 | 100% |

Hadur died in 48 of 210 rounds, at a mean tick of 872. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| agd.Mooserwirt2 2.7 | 17 | 35% | 62 |
| uji.DBH 1.1 | 13 | 27% | 47 |
| sigterm.Sigterm 1.0 | 7 | 15% | 30 |
| ratosh.Nobo 0.21 | 4 | 8% | 18 |
| WarfaJibril.Jibril_Warfa_Andromeda 1.11 | 3 | 6% | 10 |
| spinnercat.Robovirus 2.718 | 2 | 4% | 20 |
| kawigi.mini.Fhqwhgads 1.1 | 2 | 4% | 12 |
| stelo.WangRobot 1.0 | 0 | 0% | 6 |

Posture (Hadur's M records, 199 rounds): 128913 melee ticks, 56983 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 79 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (199 rounds): longest scan gap while four or more were alive 79 ticks (199 rounds over 8); rounds whose longest gap at any count was over 8: 199; robots dropped as dead without a death event: 1.

Targeting waves (199 rounds): 39443 sent, 35010 reached their opponent, 7524 virtual hits (21.5% of those reached).

## Melee bench: F19

hadur117.Hadur 3.25.1ml against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 232 over 6 battles (38.7 per battle, most in one battle 47). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.0 | 98.7 | 198 / 210 | 1.11 | 22.9% | 39402 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1ml | 1.0 | 22.9% | 198 |
| davidalves.net.DuelistMiniMelee 1.2 | 2.0 | 14.5% | 4 |
| mld.Infinity 2.2 | 3.8 | 11.7% | 2 |
| krillr.mini.JointStrike 2.0.0 | 4.0 | 11.4% | 2 |
| erdnis.Rover 0.3 | 4.2 | 10.8% | 2 |
| patson.PatsonTestBot 1.0 | 6.2 | 8.2% | 1 |
| mbh.Mbh 0.1 | 7.0 | 7.5% | 0 |
| pac.ABC 2.1 | 7.8 | 6.5% | 1 |
| pbg.R2D2 1.0 | 9.0 | 5.3% | 0 |
| pedersen.Moron 2.0 | 10.0 | 1.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.4 | 100.0 | 35 / 35 | 6627 |
| 2 | 1 | 73.9 | 98.7 | 33 / 35 | 6481 |
| 3 | 1 | 74.0 | 99.0 | 33 / 35 | 6599 |
| 4 | 1 | 74.2 | 99.4 | 33 / 35 | 6664 |
| 5 | 1 | 73.4 | 98.4 | 33 / 35 | 6176 |
| 6 | 1 | 73.8 | 96.8 | 31 / 35 | 6855 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| davidalves.net.DuelistMiniMelee 1.2 | 111 | 98% |
| krillr.mini.JointStrike 2.0.0 | 30 | 97% |
| mld.Infinity 2.2 | 25 | 96% |
| erdnis.Rover 0.3 | 20 | 100% |
| patson.PatsonTestBot 1.0 | 9 | 89% |
| pac.ABC 2.1 | 5 | 80% |
| mbh.Mbh 0.1 | 3 | 100% |
| pbg.R2D2 1.0 | 1 | 100% |

Hadur died in 14 of 210 rounds, at a mean tick of 847. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| krillr.mini.JointStrike 2.0.0 | 5 | 36% | 43 |
| davidalves.net.DuelistMiniMelee 1.2 | 4 | 29% | 47 |
| erdnis.Rover 0.3 | 2 | 14% | 32 |
| patson.PatsonTestBot 1.0 | 1 | 7% | 20 |
| mbh.Mbh 0.1 | 1 | 7% | 13 |
| pac.ABC 2.1 | 1 | 7% | 11 |
| mld.Infinity 2.2 | 0 | 0% | 27 |
| pbg.R2D2 1.0 | 0 | 0% | 8 |

Posture (Hadur's M records, 199 rounds): 124576 melee ticks, 40924 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 49 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (199 rounds): longest scan gap while four or more were alive 49 ticks (199 rounds over 8); rounds whose longest gap at any count was over 8: 199; robots dropped as dead without a death event: 2.

Targeting waves (199 rounds): 41323 sent, 36434 reached their opponent, 7835 virtual hits (21.5% of those reached).

## Melee bench: F20

hadur117.Hadur 3.25.1ml against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 176 over 6 battles (29.3 per battle, most in one battle 33). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.8 | 94.7 | 164 / 210 | 1.48 | 22.2% | 39864 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1ml | 1.0 | 22.2% | 164 |
| trm.Wrekt 1.1.6.f | 2.0 | 15.4% | 22 |
| fwb.Nine 1.0.1 | 3.3 | 11.0% | 9 |
| nz.jdc.nano.GridFu 1.0 | 4.2 | 10.3% | 2 |
| catcat20.Rabbit 0.001 | 4.5 | 10.3% | 11 |
| m3thos.mini.Eva01 0.5.5 | 6.0 | 8.3% | 1 |
| bayen.nut.Squirrel 1.615 | 7.3 | 6.6% | 1 |
| djdjdj.NanoSkunk10 1.0 | 7.8 | 6.4% | 0 |
| ntc.ControlledChaos 1.1.4 | 8.8 | 5.6% | 0 |
| sample.MyFirstJuniorRobot 1.0 | 10.0 | 4.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.1 | 95.2 | 26 / 35 | 6755 |
| 2 | 1 | 72.8 | 95.9 | 28 / 35 | 6715 |
| 3 | 1 | 72.4 | 94.0 | 26 / 35 | 6594 |
| 4 | 1 | 72.3 | 93.3 | 27 / 35 | 6410 |
| 5 | 1 | 73.1 | 94.6 | 28 / 35 | 6980 |
| 6 | 1 | 72.9 | 94.9 | 29 / 35 | 6410 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| trm.Wrekt 1.1.6.f | 91 | 91% |
| fwb.Nine 1.0.1 | 37 | 97% |
| catcat20.Rabbit 0.001 | 33 | 88% |
| bayen.nut.Squirrel 1.615 | 6 | 83% |
| nz.jdc.nano.GridFu 1.0 | 5 | 80% |
| m3thos.mini.Eva01 0.5.5 | 4 | 100% |
| djdjdj.NanoSkunk10 1.0 | 3 | 100% |

Hadur died in 46 of 210 rounds, at a mean tick of 1006. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| trm.Wrekt 1.1.6.f | 27 | 59% | 98 |
| catcat20.Rabbit 0.001 | 10 | 22% | 38 |
| fwb.Nine 1.0.1 | 5 | 11% | 21 |
| bayen.nut.Squirrel 1.615 | 2 | 4% | 11 |
| nz.jdc.nano.GridFu 1.0 | 1 | 2% | 16 |
| ntc.ControlledChaos 1.1.4 | 1 | 2% | 3 |
| m3thos.mini.Eva01 0.5.5 | 0 | 0% | 10 |
| djdjdj.NanoSkunk10 1.0 | 0 | 0% | 7 |
| sample.MyFirstJuniorRobot 1.0 | 0 | 0% | 4 |

Posture (Hadur's M records, 200 rounds): 158917 melee ticks, 68914 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 47 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (200 rounds): longest scan gap while four or more were alive 47 ticks (200 rounds over 8); rounds whose longest gap at any count was over 8: 200; robots dropped as dead without a death event: 0.

Targeting waves (200 rounds): 49324 sent, 44441 reached their opponent, 9673 virtual hits (21.8% of those reached).

## Melee bench: F21

hadur117.Hadur 3.25.1ml against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 168 over 6 battles (28.0 per battle, most in one battle 35). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.0 | 93.0 | 159 / 210 | 1.63 | 21.3% | 36191 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1ml | 1.0 | 21.3% | 159 |
| eem.EvBot v4.6.16 | 2.0 | 15.7% | 43 |
| dummy.mini.Scimitar 1.01 | 3.0 | 14.1% | 4 |
| cf.RiO.RiOx 4.2.1 | 4.0 | 11.9% | 4 |
| eld.Hmm 1.0 | 5.0 | 7.8% | 0 |
| oa.weak.BotherBot 0.1 | 6.2 | 7.3% | 0 |
| fire219.CatBot 1.0 | 7.7 | 6.2% | 0 |
| arthord.MannyPacquiao Beta | 8.7 | 5.0% | 1 |
| PSW.Relentless 0.1 | 8.7 | 5.3% | 0 |
| el.JumpShoot 0.2 | 8.8 | 5.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.2 | 94.3 | 26 / 35 | 6079 |
| 2 | 1 | 71.3 | 91.4 | 27 / 35 | 5712 |
| 3 | 1 | 73.6 | 97.1 | 29 / 35 | 6455 |
| 4 | 1 | 70.3 | 89.2 | 22 / 35 | 5439 |
| 5 | 1 | 72.2 | 92.7 | 26 / 35 | 6299 |
| 6 | 1 | 72.2 | 93.0 | 29 / 35 | 6207 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.EvBot v4.6.16 | 111 | 87% |
| dummy.mini.Scimitar 1.01 | 36 | 94% |
| cf.RiO.RiOx 4.2.1 | 23 | 87% |
| eld.Hmm 1.0 | 6 | 100% |
| el.JumpShoot 0.2 | 2 | 100% |
| arthord.MannyPacquiao Beta | 1 | 0% |

Hadur died in 52 of 210 rounds, at a mean tick of 963. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.EvBot v4.6.16 | 26 | 50% | 100 |
| dummy.mini.Scimitar 1.01 | 10 | 19% | 54 |
| cf.RiO.RiOx 4.2.1 | 7 | 13% | 23 |
| eld.Hmm 1.0 | 2 | 4% | 16 |
| PSW.Relentless 0.1 | 2 | 4% | 3 |
| fire219.CatBot 1.0 | 2 | 4% | 2 |
| oa.weak.BotherBot 0.1 | 1 | 2% | 7 |
| arthord.MannyPacquiao Beta | 1 | 2% | 2 |
| el.JumpShoot 0.2 | 0 | 0% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 199 rounds): 167080 melee ticks, 82907 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 48 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (199 rounds): longest scan gap while four or more were alive 48 ticks (199 rounds over 8); rounds whose longest gap at any count was over 8: 199; robots dropped as dead without a death event: 0.

Targeting waves (199 rounds): 48820 sent, 44000 reached their opponent, 6916 virtual hits (15.7% of those reached).

## Melee bench: F22

hadur117.Hadur 3.25.1ml against 8 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 4 other Robocode JVMs running (hadur.bench.MeleeRunner x4), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 168 over 6 battles (28.0 per battle, most in one battle 33). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.0 | 88.4 | 108 / 210 | 1.93 | 20.4% | 26957 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1ml | 1.0 | 20.4% | 108 |
| pe.SandboxDT 2.71m | 2.0 | 17.7% | 60 |
| kvk.HebusLeTroll 0.35 | 3.2 | 15.6% | 24 |
| jlm.javaDisturbance 0.59 | 3.8 | 13.7% | 14 |
| bigpete.Stewie 1.0 | 5.0 | 10.9% | 4 |
| tad.Dalek98 0.98 | 6.8 | 6.1% | 0 |
| yk.JahRoslav 1.1 | 6.8 | 6.3% | 0 |
| gg.Squaraus 0.6 | 7.3 | 5.6% | 0 |
| pbg.NinjaX 1.2 | 9.0 | 3.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 67.9 | 84.3 | 14 / 35 | 4536 |
| 2 | 1 | 69.2 | 90.7 | 18 / 35 | 4495 |
| 3 | 1 | 69.5 | 90.4 | 21 / 35 | 4522 |
| 4 | 1 | 69.7 | 89.6 | 18 / 35 | 4818 |
| 5 | 1 | 69.8 | 89.6 | 20 / 35 | 4477 |
| 6 | 1 | 68.1 | 85.7 | 17 / 35 | 4109 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| pe.SandboxDT 2.71m | 62 | 61% |
| kvk.HebusLeTroll 0.35 | 40 | 68% |
| jlm.javaDisturbance 0.59 | 38 | 84% |
| bigpete.Stewie 1.0 | 12 | 92% |

Hadur died in 102 of 210 rounds, at a mean tick of 943. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pe.SandboxDT 2.71m | 44 | 43% | 86 |
| kvk.HebusLeTroll 0.35 | 33 | 32% | 54 |
| jlm.javaDisturbance 0.59 | 18 | 18% | 51 |
| bigpete.Stewie 1.0 | 6 | 6% | 15 |
| yk.JahRoslav 1.1 | 1 | 1% | 1 |
| tad.Dalek98 0.98 | 0 | 0% | 2 |
| pbg.NinjaX 1.2 | 0 | 0% | 1 |

Posture (Hadur's M records, 198 rounds): 152709 melee ticks, 53889 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 40 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (198 rounds): longest scan gap while four or more were alive 40 ticks (198 rounds over 8); rounds whose longest gap at any count was over 8: 198; robots dropped as dead without a death event: 0.

Targeting waves (198 rounds): 44380 sent, 40099 reached their opponent, 5127 virtual hits (12.8% of those reached).

## Melee bench: F23

hadur117.Hadur 3.25.1ml against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 178 over 6 battles (29.7 per battle, most in one battle 34). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.1 | 98.3 | 192 / 210 | 1.16 | 22.9% | 39979 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1ml | 1.0 | 22.9% | 192 |
| pe.SandboxLump 1.52 | 2.0 | 15.7% | 11 |
| cre.Karolos 0.32 | 3.0 | 13.5% | 4 |
| stelo.AreaTargetingBot 1.1 | 4.3 | 10.4% | 2 |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 5.7 | 8.5% | 1 |
| stelo.RamTrackSurfer 1.2 | 5.7 | 8.9% | 0 |
| cw.megas.Blade 0.8 | 6.5 | 8.1% | 0 |
| sample.Walls 1.0 | 7.8 | 7.1% | 0 |
| rrh.Iwillfindyou 2.0 | 9.2 | 2.9% | 0 |
| cli.WasteOfAmmo 1.0 | 9.8 | 2.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.5 | 98.4 | 33 / 35 | 6785 |
| 2 | 1 | 74.2 | 99.0 | 32 / 35 | 6989 |
| 3 | 1 | 74.5 | 99.4 | 33 / 35 | 6830 |
| 4 | 1 | 74.3 | 98.1 | 33 / 35 | 6619 |
| 5 | 1 | 73.8 | 98.7 | 32 / 35 | 6589 |
| 6 | 1 | 73.1 | 95.9 | 29 / 35 | 6167 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| pe.SandboxLump 1.52 | 107 | 93% |
| cre.Karolos 0.32 | 58 | 97% |
| stelo.RamTrackSurfer 1.2 | 14 | 100% |
| stelo.AreaTargetingBot 1.1 | 8 | 88% |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 6 | 83% |
| sample.Walls 1.0 | 5 | 100% |
| cw.megas.Blade 0.8 | 5 | 100% |
| rrh.Iwillfindyou 2.0 | 1 | 100% |

Hadur died in 18 of 210 rounds, at a mean tick of 897. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pe.SandboxLump 1.52 | 9 | 50% | 101 |
| cre.Karolos 0.32 | 4 | 22% | 47 |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 3 | 17% | 9 |
| stelo.AreaTargetingBot 1.1 | 2 | 11% | 19 |
| stelo.RamTrackSurfer 1.2 | 0 | 0% | 15 |
| sample.Walls 1.0 | 0 | 0% | 9 |
| cw.megas.Blade 0.8 | 0 | 0% | 4 |
| rrh.Iwillfindyou 2.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 198 rounds): 119753 melee ticks, 51766 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 41 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (198 rounds): longest scan gap while four or more were alive 41 ticks (198 rounds over 8); rounds whose longest gap at any count was over 8: 198; robots dropped as dead without a death event: 0.

Targeting waves (198 rounds): 37117 sent, 32098 reached their opponent, 9020 virtual hits (28.1% of those reached).

## Melee bench: F24

hadur117.Hadur 3.25.1ml against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 174 over 6 battles (29.0 per battle, most in one battle 32). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.7 | 83.4 | 95 / 210 | 2.50 | 17.4% | 26033 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1ml | 1.0 | 17.4% | 95 |
| rz.GlowBlowMelee 1.4 | 2.7 | 13.8% | 31 |
| davidalves.Phoenix 0.54 | 2.8 | 13.2% | 39 |
| florent.XSeries.X2 0.12 | 3.7 | 12.3% | 20 |
| pedersen.Ugluk 1.1.1 | 4.8 | 11.5% | 18 |
| oog.melee.Corsair 1.0 | 6.0 | 9.2% | 3 |
| stelo.SoJNanoMelee 1.1 | 7.7 | 6.9% | 3 |
| lunchie.Lunchbox 0.93 | 7.8 | 6.0% | 1 |
| as.FrankTheTank 1.3 | 8.8 | 5.2% | 0 |
| evd.X1 0.01 | 9.7 | 4.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 66.8 | 85.1 | 16 / 35 | 4152 |
| 2 | 1 | 66.8 | 82.5 | 18 / 35 | 4423 |
| 3 | 1 | 67.0 | 83.8 | 19 / 35 | 4379 |
| 4 | 1 | 68.0 | 88.9 | 19 / 35 | 4080 |
| 5 | 1 | 65.1 | 78.7 | 10 / 35 | 4452 |
| 6 | 1 | 66.5 | 81.3 | 13 / 35 | 4547 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rz.GlowBlowMelee 1.4 | 47 | 68% |
| davidalves.Phoenix 0.54 | 29 | 59% |
| florent.XSeries.X2 0.12 | 24 | 79% |
| pedersen.Ugluk 1.1.1 | 20 | 55% |
| oog.melee.Corsair 1.0 | 10 | 90% |
| stelo.SoJNanoMelee 1.1 | 5 | 100% |
| as.FrankTheTank 1.3 | 1 | 100% |
| lunchie.Lunchbox 0.93 | 1 | 100% |

Hadur died in 115 of 210 rounds, at a mean tick of 759. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| davidalves.Phoenix 0.54 | 26 | 23% | 42 |
| pedersen.Ugluk 1.1.1 | 26 | 23% | 38 |
| rz.GlowBlowMelee 1.4 | 24 | 21% | 48 |
| florent.XSeries.X2 0.12 | 24 | 21% | 47 |
| oog.melee.Corsair 1.0 | 8 | 7% | 21 |
| as.FrankTheTank 1.3 | 3 | 3% | 4 |
| evd.X1 0.01 | 3 | 3% | 3 |
| stelo.SoJNanoMelee 1.1 | 1 | 1% | 4 |
| lunchie.Lunchbox 0.93 | 0 | 0% | 3 |

Posture (Hadur's M records, 199 rounds): 137235 melee ticks, 48637 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 104 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (199 rounds): longest scan gap while four or more were alive 104 ticks (199 rounds over 8); rounds whose longest gap at any count was over 8: 199; robots dropped as dead without a death event: 0.

Targeting waves (199 rounds): 44598 sent, 39469 reached their opponent, 6955 virtual hits (17.6% of those reached).

## Melee bench: F25

hadur117.Hadur 3.25.1ml against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 4 other Robocode JVMs running (hadur.bench.MeleeRunner x4), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 177 over 6 battles (29.5 per battle, most in one battle 34). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.5 | 89.7 | 151 / 210 | 1.92 | 19.5% | 26745 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1ml | 1.0 | 19.5% | 151 |
| voidious.micro.BlitzBat 1.05 | 2.7 | 13.0% | 17 |
| voidious.mini.BrokenSword 2.0.3 | 3.0 | 13.2% | 11 |
| jdw.Hurricane 1.4 | 3.7 | 12.2% | 15 |
| gre.svman4.Morfeas 1.4.1 | 5.3 | 9.4% | 5 |
| ds.Oo 2.2 | 5.7 | 9.0% | 5 |
| adt.Ar2 1.1 | 7.7 | 6.9% | 2 |
| awesomeness.Elite 1.0 | 7.8 | 7.0% | 2 |
| gjr.Cephalosporin 0.1 | 8.2 | 6.3% | 2 |
| amk.ChumbaMini 0.2 | 10.0 | 3.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.9 | 91.4 | 27 / 35 | 4363 |
| 2 | 1 | 70.1 | 92.1 | 26 / 35 | 4480 |
| 3 | 1 | 68.6 | 85.1 | 21 / 35 | 4608 |
| 4 | 1 | 68.0 | 86.3 | 24 / 35 | 3933 |
| 5 | 1 | 70.5 | 92.4 | 27 / 35 | 4526 |
| 6 | 1 | 70.3 | 91.1 | 26 / 35 | 4835 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| voidious.mini.BrokenSword 2.0.3 | 54 | 93% |
| voidious.micro.BlitzBat 1.05 | 39 | 100% |
| jdw.Hurricane 1.4 | 32 | 91% |
| ds.Oo 2.2 | 14 | 86% |
| gre.svman4.Morfeas 1.4.1 | 13 | 85% |
| adt.Ar2 1.1 | 7 | 86% |
| awesomeness.Elite 1.0 | 3 | 67% |
| gjr.Cephalosporin 0.1 | 2 | 100% |

Hadur died in 59 of 210 rounds, at a mean tick of 580. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| voidious.micro.BlitzBat 1.05 | 15 | 25% | 47 |
| voidious.mini.BrokenSword 2.0.3 | 13 | 22% | 44 |
| ds.Oo 2.2 | 10 | 17% | 29 |
| gre.svman4.Morfeas 1.4.1 | 6 | 10% | 26 |
| adt.Ar2 1.1 | 5 | 8% | 14 |
| jdw.Hurricane 1.4 | 4 | 7% | 31 |
| awesomeness.Elite 1.0 | 3 | 5% | 10 |
| amk.ChumbaMini 0.2 | 2 | 3% | 4 |
| gjr.Cephalosporin 0.1 | 1 | 2% | 4 |

Posture (Hadur's M records, 199 rounds): 121201 melee ticks, 32126 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 34 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (199 rounds): longest scan gap while four or more were alive 34 ticks (199 rounds over 8); rounds whose longest gap at any count was over 8: 199; robots dropped as dead without a death event: 0.

Targeting waves (199 rounds): 42787 sent, 37782 reached their opponent, 5936 virtual hits (15.7% of those reached).

## Melee bench: F26

hadur117.Hadur 3.25.1ml against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (hadur.bench.MeleeRunner x1), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 195 over 6 battles (32.5 per battle, most in one battle 39). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.2 | 94.3 | 160 / 210 | 1.51 | 22.0% | 42083 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1ml | 1.0 | 22.0% | 160 |
| ak.Fermat 2.0 | 2.0 | 14.5% | 24 |
| lrem.Spectre 0.4.4 | 3.3 | 12.5% | 10 |
| shu.nitro.LENIN .T34 | 3.8 | 11.9% | 14 |
| js.PinBall 1.6 | 5.0 | 10.4% | 0 |
| jaybot.adv.bots.JayBot 2.0 | 5.8 | 9.5% | 1 |
| gh.mini.GrubbmOne 1.0 | 7.0 | 7.9% | 1 |
| fullsail.LaxativeTeaTwo 1.0 | 8.0 | 6.6% | 0 |
| sample.SpinBot 1.0 | 9.0 | 3.6% | 0 |
| logiblocs.SittingDroid 1.0 | 10.0 | 1.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.7 | 92.4 | 26 / 35 | 6895 |
| 2 | 1 | 73.5 | 95.6 | 29 / 35 | 6997 |
| 3 | 1 | 73.5 | 96.5 | 28 / 35 | 6940 |
| 4 | 1 | 74.0 | 97.1 | 28 / 35 | 7203 |
| 5 | 1 | 72.9 | 91.7 | 25 / 35 | 7135 |
| 6 | 1 | 72.5 | 92.7 | 24 / 35 | 6913 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| ak.Fermat 2.0 | 69 | 84% |
| shu.nitro.LENIN .T34 | 55 | 82% |
| lrem.Spectre 0.4.4 | 41 | 90% |
| js.PinBall 1.6 | 10 | 100% |
| jaybot.adv.bots.JayBot 2.0 | 6 | 100% |
| fullsail.LaxativeTeaTwo 1.0 | 4 | 100% |

Hadur died in 51 of 210 rounds, at a mean tick of 994. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| ak.Fermat 2.0 | 21 | 41% | 79 |
| shu.nitro.LENIN .T34 | 15 | 29% | 61 |
| lrem.Spectre 0.4.4 | 9 | 18% | 38 |
| js.PinBall 1.6 | 3 | 6% | 15 |
| jaybot.adv.bots.JayBot 2.0 | 2 | 4% | 11 |
| fullsail.LaxativeTeaTwo 1.0 | 1 | 2% | 5 |
| gh.mini.GrubbmOne 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 199 rounds): 152479 melee ticks, 52132 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 35 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (199 rounds): longest scan gap while four or more were alive 35 ticks (199 rounds over 8); rounds whose longest gap at any count was over 8: 199; robots dropped as dead without a death event: 0.

Targeting waves (199 rounds): 47877 sent, 42993 reached their opponent, 9610 virtual hits (22.4% of those reached).

## Melee bench: F27

hadur117.Hadur 3.25.1ml against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 180 over 6 battles (30.0 per battle, most in one battle 34). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.0 | 88.8 | 162 / 210 | 2.00 | 20.2% | 33269 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1ml | 1.0 | 20.2% | 162 |
| mk.Alpha 0.2.1 | 2.0 | 14.1% | 28 |
| joe.ADinosaur 1.0 | 5.2 | 9.2% | 5 |
| EH.Eagle 1.0.6 | 5.5 | 8.8% | 2 |
| wee.Gem 1.8.4 | 5.5 | 9.0% | 4 |
| sheldor.melee.nano.TestMelee 0.1 | 5.5 | 9.2% | 4 |
| throxbot.ThroxBot 0.1 | 6.0 | 8.8% | 2 |
| techdude.kombat.FlamingKombat 1.5 | 6.5 | 8.5% | 1 |
| caimano.Furia_Ceca 0.22 | 8.5 | 6.7% | 2 |
| cs.Grudge 1.0 | 9.3 | 5.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 64.6 | 67.0 | 20 / 35 | 5269 |
| 2 | 1 | 72.1 | 97.1 | 31 / 35 | 5806 |
| 3 | 1 | 71.1 | 92.4 | 27 / 35 | 5723 |
| 4 | 1 | 70.5 | 91.7 | 29 / 35 | 5471 |
| 5 | 1 | 69.9 | 91.1 | 26 / 35 | 5275 |
| 6 | 1 | 71.7 | 93.7 | 29 / 35 | 5725 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| mk.Alpha 0.2.1 | 106 | 97% |
| EH.Eagle 1.0.6 | 18 | 100% |
| sheldor.melee.nano.TestMelee 0.1 | 10 | 90% |
| throxbot.ThroxBot 0.1 | 9 | 100% |
| joe.ADinosaur 1.0 | 8 | 100% |
| techdude.kombat.FlamingKombat 1.5 | 7 | 100% |
| wee.Gem 1.8.4 | 6 | 100% |
| caimano.Furia_Ceca 0.22 | 2 | 100% |

Hadur died in 48 of 210 rounds, at a mean tick of 506. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| mk.Alpha 0.2.1 | 10 | 21% | 93 |
| sheldor.melee.nano.TestMelee 0.1 | 8 | 17% | 26 |
| EH.Eagle 1.0.6 | 8 | 17% | 21 |
| cs.Grudge 1.0 | 7 | 15% | 7 |
| throxbot.ThroxBot 0.1 | 5 | 10% | 16 |
| joe.ADinosaur 1.0 | 5 | 10% | 11 |
| caimano.Furia_Ceca 0.22 | 3 | 6% | 5 |
| wee.Gem 1.8.4 | 1 | 2% | 14 |
| techdude.kombat.FlamingKombat 1.5 | 1 | 2% | 13 |

Posture (Hadur's M records, 199 rounds): 116011 melee ticks, 41698 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 31 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (199 rounds): longest scan gap while four or more were alive 31 ticks (199 rounds over 8); rounds whose longest gap at any count was over 8: 199; robots dropped as dead without a death event: 0.

Targeting waves (199 rounds): 38306 sent, 33350 reached their opponent, 7974 virtual hits (23.9% of those reached).

## Melee bench: F28

hadur117.Hadur 3.25.1ml against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 175 over 6 battles (29.2 per battle, most in one battle 35). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.3 | 91.2 | 152 / 210 | 1.79 | 19.5% | 26460 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1ml | 1.0 | 19.5% | 152 |
| kid.test.NightFox .2 | 2.0 | 14.5% | 19 |
| uji.Antique 1.0 | 3.3 | 11.7% | 15 |
| qohnil.blot.BlotBot 3.61 | 4.3 | 10.9% | 11 |
| pfvicm.Sobieski 7.2.3b | 4.3 | 10.7% | 5 |
| amk.ChumbaWumba 0.3 | 6.5 | 7.8% | 3 |
| ahr.ice.Ice 1.0.2 | 6.7 | 7.7% | 4 |
| matt.advanced.Katana 1.0 | 7.8 | 6.7% | 1 |
| stelo.Lifestealer 1.0 | 9.3 | 5.4% | 0 |
| stelo.PianistNano 1.2 | 9.7 | 5.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.9 | 93.0 | 27 / 35 | 4496 |
| 2 | 1 | 69.3 | 91.1 | 25 / 35 | 4294 |
| 3 | 1 | 68.7 | 90.5 | 23 / 35 | 4274 |
| 4 | 1 | 68.3 | 90.5 | 24 / 35 | 4046 |
| 5 | 1 | 69.9 | 91.4 | 28 / 35 | 4729 |
| 6 | 1 | 69.4 | 90.8 | 25 / 35 | 4621 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kid.test.NightFox .2 | 84 | 94% |
| uji.Antique 1.0 | 46 | 89% |
| qohnil.blot.BlotBot 3.61 | 18 | 78% |
| pfvicm.Sobieski 7.2.3b | 14 | 86% |
| ahr.ice.Ice 1.0.2 | 2 | 100% |
| amk.ChumbaWumba 0.3 | 2 | 50% |
| matt.advanced.Katana 1.0 | 2 | 100% |
| stelo.PianistNano 1.2 | 1 | 100% |

Hadur died in 58 of 210 rounds, at a mean tick of 668. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pfvicm.Sobieski 7.2.3b | 17 | 29% | 37 |
| kid.test.NightFox .2 | 14 | 24% | 49 |
| uji.Antique 1.0 | 12 | 21% | 57 |
| qohnil.blot.BlotBot 3.61 | 8 | 14% | 36 |
| amk.ChumbaWumba 0.3 | 4 | 7% | 7 |
| ahr.ice.Ice 1.0.2 | 2 | 3% | 9 |
| stelo.Lifestealer 1.0 | 1 | 2% | 5 |
| matt.advanced.Katana 1.0 | 0 | 0% | 7 |
| stelo.PianistNano 1.2 | 0 | 0% | 3 |

Posture (Hadur's M records, 199 rounds): 125958 melee ticks, 40534 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 73 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (199 rounds): longest scan gap while four or more were alive 73 ticks (199 rounds over 8); rounds whose longest gap at any count was over 8: 199; robots dropped as dead without a death event: 0.

Targeting waves (199 rounds): 41976 sent, 37053 reached their opponent, 5063 virtual hits (13.7% of those reached).

## Melee bench: F29

hadur117.Hadur 3.25.1ml against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 188 over 6 battles (31.3 per battle, most in one battle 37). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.3 | 91.8 | 150 / 210 | 1.74 | 20.6% | 31286 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1ml | 1.0 | 20.6% | 150 |
| zyx.mega.YersiniaPestis 3.1 | 2.3 | 14.9% | 34 |
| deewiant.Anomaly 0.2 | 2.7 | 14.1% | 13 |
| myl.micro.Troodon 1.10 | 4.3 | 11.5% | 3 |
| jok.PheonixM 0.1.2 | 4.7 | 10.9% | 8 |
| ph.melee.ArcherME 0.3 | 6.0 | 8.3% | 0 |
| fullsail.TimbotNoPrediction 1.0 | 7.2 | 6.3% | 0 |
| DBall.Anarchy 0.1 | 8.0 | 5.6% | 2 |
| jangs.ns51 1.0 | 9.3 | 3.9% | 0 |
| ap.Frederick 1.1 | 9.5 | 3.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.1 | 91.7 | 26 / 35 | 5158 |
| 2 | 1 | 71.9 | 94.3 | 27 / 35 | 5344 |
| 3 | 1 | 69.7 | 87.3 | 19 / 35 | 4811 |
| 4 | 1 | 73.2 | 96.5 | 30 / 35 | 5638 |
| 5 | 1 | 71.2 | 91.1 | 22 / 35 | 5130 |
| 6 | 1 | 70.7 | 89.8 | 26 / 35 | 5205 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| deewiant.Anomaly 0.2 | 68 | 96% |
| zyx.mega.YersiniaPestis 3.1 | 62 | 76% |
| myl.micro.Troodon 1.10 | 19 | 100% |
| jok.PheonixM 0.1.2 | 16 | 88% |
| DBall.Anarchy 0.1 | 3 | 100% |
| ap.Frederick 1.1 | 1 | 100% |
| ph.melee.ArcherME 0.3 | 1 | 100% |

Hadur died in 61 of 210 rounds, at a mean tick of 848. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| zyx.mega.YersiniaPestis 3.1 | 27 | 44% | 80 |
| deewiant.Anomaly 0.2 | 19 | 31% | 81 |
| jok.PheonixM 0.1.2 | 9 | 15% | 17 |
| myl.micro.Troodon 1.10 | 5 | 8% | 22 |
| ph.melee.ArcherME 0.3 | 1 | 2% | 2 |
| DBall.Anarchy 0.1 | 0 | 0% | 3 |
| fullsail.TimbotNoPrediction 1.0 | 0 | 0% | 2 |
| jangs.ns51 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 200 rounds): 162578 melee ticks, 76157 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 31 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (200 rounds): longest scan gap while four or more were alive 31 ticks (200 rounds over 8); rounds whose longest gap at any count was over 8: 200; robots dropped as dead without a death event: 0.

Targeting waves (200 rounds): 51281 sent, 46368 reached their opponent, 6735 virtual hits (14.5% of those reached).

## Melee bench: F30

hadur117.Hadur 3.25.1ml against 8 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 180 over 6 battles (30.0 per battle, most in one battle 39). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.4 | 81.9 | 85 / 210 | 2.45 | 18.8% | 25973 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1ml | 1.0 | 18.8% | 85 |
| darkcanuck.B26354 1.06 | 2.5 | 15.5% | 46 |
| stelo.PastFuture 2.3.2 | 3.2 | 14.3% | 29 |
| oog.melee.Capulet 1.2 | 3.3 | 14.3% | 23 |
| intruder.PrairieWolf 2.61 | 5.0 | 10.6% | 16 |
| tripphippy.Alice 1.1 | 6.5 | 8.5% | 4 |
| ntc.Opposite 1.5 | 6.8 | 8.1% | 2 |
| fowl3628800.LightningBolt 2.6.0 | 7.7 | 6.9% | 5 |
| GarmBox.Anger 1.0 | 9.0 | 3.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 67.4 | 81.8 | 13 / 35 | 4817 |
| 2 | 1 | 67.0 | 83.9 | 17 / 35 | 4374 |
| 3 | 1 | 66.9 | 84.3 | 13 / 35 | 4481 |
| 4 | 1 | 66.0 | 80.4 | 15 / 35 | 4161 |
| 5 | 1 | 66.4 | 81.1 | 15 / 35 | 4334 |
| 6 | 1 | 64.6 | 80.0 | 12 / 35 | 3806 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| darkcanuck.B26354 1.06 | 42 | 71% |
| oog.melee.Capulet 1.2 | 31 | 71% |
| stelo.PastFuture 2.3.2 | 28 | 68% |
| intruder.PrairieWolf 2.61 | 14 | 50% |
| tripphippy.Alice 1.1 | 5 | 100% |
| fowl3628800.LightningBolt 2.6.0 | 4 | 25% |
| ntc.Opposite 1.5 | 3 | 33% |

Hadur died in 125 of 210 rounds, at a mean tick of 925. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| darkcanuck.B26354 1.06 | 34 | 27% | 57 |
| oog.melee.Capulet 1.2 | 30 | 24% | 53 |
| stelo.PastFuture 2.3.2 | 23 | 18% | 46 |
| intruder.PrairieWolf 2.61 | 15 | 12% | 24 |
| ntc.Opposite 1.5 | 12 | 10% | 14 |
| tripphippy.Alice 1.1 | 7 | 6% | 13 |
| fowl3628800.LightningBolt 2.6.0 | 4 | 3% | 2 |

Posture (Hadur's M records, 199 rounds): 155483 melee ticks, 47462 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 114 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (199 rounds): longest scan gap while four or more were alive 114 ticks (199 rounds over 8); rounds whose longest gap at any count was over 8: 199; robots dropped as dead without a death event: 0.

Targeting waves (199 rounds): 45275 sent, 40760 reached their opponent, 6803 virtual hits (16.7% of those reached).

## Melee bench: F31

hadur117.Hadur 3.25.1ml against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 188 over 6 battles (31.3 per battle, most in one battle 36). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.0 | 81.4 | 80 / 210 | 2.68 | 16.7% | 23996 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| abc.Shadow 3.84i | 1.2 | 17.5% | 83 |
| hadur117.Hadur 3.25.1ml | 1.8 | 16.7% | 80 |
| gh.mini.Griezel 0.2 | 3.0 | 13.7% | 38 |
| d414.nano.Quantum 1.0.0 | 4.5 | 10.9% | 5 |
| spinnercat.micro.Tyger 0.1 | 4.5 | 11.1% | 2 |
| gh.nano.Grofvuil 0.2 | 6.0 | 9.0% | 1 |
| timmit.nano.TimDog 0.33 | 7.0 | 6.4% | 1 |
| fm.mammillarias 1.3 | 8.8 | 5.1% | 0 |
| Gecko.ultimateGeckoBot 1.0 | 9.0 | 4.7% | 1 |
| tlp.ThreeLeggedPig 1 | 9.2 | 4.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 63.9 | 75.6 | 10 / 35 | 3661 |
| 2 | 1 | 67.0 | 85.1 | 14 / 35 | 4131 |
| 3 | 2 | 65.2 | 81.0 | 13 / 35 | 3616 |
| 4 | 2 | 67.0 | 83.2 | 15 / 35 | 4350 |
| 5 | 2 | 65.8 | 80.0 | 15 / 35 | 3853 |
| 6 | 2 | 67.1 | 83.5 | 13 / 35 | 4385 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| abc.Shadow 3.84i | 50 | 68% |
| gh.mini.Griezel 0.2 | 41 | 61% |
| spinnercat.micro.Tyger 0.1 | 10 | 80% |
| d414.nano.Quantum 1.0.0 | 9 | 67% |
| gh.nano.Grofvuil 0.2 | 4 | 100% |
| timmit.nano.TimDog 0.33 | 2 | 100% |
| fm.mammillarias 1.3 | 1 | 100% |

Hadur died in 131 of 210 rounds, at a mean tick of 861. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| abc.Shadow 3.84i | 44 | 34% | 70 |
| gh.mini.Griezel 0.2 | 42 | 32% | 71 |
| spinnercat.micro.Tyger 0.1 | 14 | 11% | 19 |
| gh.nano.Grofvuil 0.2 | 10 | 8% | 15 |
| d414.nano.Quantum 1.0.0 | 8 | 6% | 17 |
| timmit.nano.TimDog 0.33 | 4 | 3% | 8 |
| tlp.ThreeLeggedPig 1 | 3 | 2% | 5 |
| fm.mammillarias 1.3 | 3 | 2% | 3 |
| Gecko.ultimateGeckoBot 1.0 | 2 | 2% | 2 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 200 rounds): 152837 melee ticks, 38704 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 42 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (200 rounds): longest scan gap while four or more were alive 42 ticks (200 rounds over 8); rounds whose longest gap at any count was over 8: 200; robots dropped as dead without a death event: 0.

Targeting waves (200 rounds): 47971 sent, 42982 reached their opponent, 6525 virtual hits (15.2% of those reached).

## Melee bench: F32

hadur117.Hadur 3.25.1ml against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 228 over 6 battles (38.0 per battle, most in one battle 45). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.0 | 91.0 | 148 / 210 | 1.81 | 19.4% | 28963 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1ml | 1.0 | 19.4% | 148 |
| kawigi.sbf.FloodHT 0.9.2 | 2.2 | 14.3% | 30 |
| apc.botM 3.0 | 3.2 | 11.7% | 14 |
| vjik.UnViolation 1.1 | 4.3 | 10.1% | 8 |
| lxx.ConceptA 0.8 | 4.3 | 10.2% | 3 |
| bayen.UbaMicro 1.4 | 6.2 | 8.3% | 4 |
| panzer.Panzer 0.2 | 7.0 | 7.8% | 0 |
| yk.JahMicro 1.0 | 8.5 | 6.8% | 2 |
| conscience.Electron 1.3g | 8.7 | 6.6% | 0 |
| donjezza.Jezza 1.0 | 9.7 | 4.9% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.8 | 94.3 | 25 / 35 | 4950 |
| 2 | 1 | 69.4 | 94.0 | 27 / 35 | 4499 |
| 3 | 1 | 68.7 | 91.1 | 21 / 35 | 4762 |
| 4 | 1 | 67.9 | 87.3 | 23 / 35 | 4551 |
| 5 | 1 | 69.6 | 90.2 | 28 / 35 | 5157 |
| 6 | 1 | 69.0 | 89.2 | 24 / 35 | 5044 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kawigi.sbf.FloodHT 0.9.2 | 80 | 81% |
| apc.botM 3.0 | 40 | 85% |
| vjik.UnViolation 1.1 | 16 | 94% |
| lxx.ConceptA 0.8 | 15 | 87% |
| donjezza.Jezza 1.0 | 9 | 89% |
| bayen.UbaMicro 1.4 | 7 | 71% |
| yk.JahMicro 1.0 | 7 | 86% |
| panzer.Panzer 0.2 | 2 | 100% |

Hadur died in 65 of 210 rounds, at a mean tick of 707. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kawigi.sbf.FloodHT 0.9.2 | 24 | 37% | 84 |
| lxx.ConceptA 0.8 | 12 | 18% | 18 |
| apc.botM 3.0 | 10 | 15% | 44 |
| bayen.UbaMicro 1.4 | 6 | 9% | 13 |
| panzer.Panzer 0.2 | 5 | 8% | 6 |
| vjik.UnViolation 1.1 | 4 | 6% | 27 |
| conscience.Electron 1.3g | 2 | 3% | 5 |
| yk.JahMicro 1.0 | 1 | 2% | 7 |
| donjezza.Jezza 1.0 | 1 | 2% | 6 |

Posture (Hadur's M records, 199 rounds): 117523 melee ticks, 57500 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 55 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (199 rounds): longest scan gap while four or more were alive 55 ticks (199 rounds over 8); rounds whose longest gap at any count was over 8: 199; robots dropped as dead without a death event: 0.

Targeting waves (199 rounds): 40027 sent, 35144 reached their opponent, 6098 virtual hits (17.4% of those reached).

## Melee bench: F33

hadur117.Hadur 3.25.1ml against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 217 over 6 battles (36.2 per battle, most in one battle 43). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.0 | 91.0 | 145 / 210 | 1.81 | 20.4% | 32044 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1ml | 1.0 | 20.4% | 145 |
| maribo.Quester 0.3 | 2.0 | 15.8% | 28 |
| sheldor.melee.nano.NaturalScience 1.2.1 | 3.0 | 12.8% | 14 |
| gre.svman4.Leonidas 1.3.2 | 4.0 | 11.2% | 10 |
| labg.Cataclysm 2.05 | 5.3 | 9.9% | 10 |
| baal.nano.N 1.42 | 6.0 | 8.9% | 0 |
| kinsen.melee.Angsaichmophobia 1.8c | 6.7 | 8.1% | 3 |
| zyx.micro.Ant 1.1 | 8.3 | 4.9% | 0 |
| sanja.First 0.1 | 9.0 | 4.5% | 0 |
| com.blogspot.malinkody.DestrobotMalin 1.0 | 9.7 | 3.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.3 | 93.0 | 25 / 35 | 5347 |
| 2 | 1 | 69.9 | 86.7 | 21 / 35 | 5406 |
| 3 | 1 | 71.8 | 92.1 | 27 / 35 | 5310 |
| 4 | 1 | 72.3 | 94.6 | 25 / 35 | 5695 |
| 5 | 1 | 69.6 | 88.6 | 23 / 35 | 4865 |
| 6 | 1 | 71.1 | 91.1 | 24 / 35 | 5421 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| maribo.Quester 0.3 | 75 | 85% |
| sheldor.melee.nano.NaturalScience 1.2.1 | 43 | 88% |
| gre.svman4.Leonidas 1.3.2 | 25 | 92% |
| labg.Cataclysm 2.05 | 8 | 88% |
| kinsen.melee.Angsaichmophobia 1.8c | 8 | 88% |
| baal.nano.N 1.42 | 3 | 100% |
| zyx.micro.Ant 1.1 | 2 | 100% |
| sanja.First 0.1 | 1 | 100% |

Hadur died in 65 of 210 rounds, at a mean tick of 937. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| maribo.Quester 0.3 | 22 | 34% | 81 |
| gre.svman4.Leonidas 1.3.2 | 18 | 28% | 30 |
| sheldor.melee.nano.NaturalScience 1.2.1 | 12 | 18% | 58 |
| labg.Cataclysm 2.05 | 6 | 9% | 19 |
| baal.nano.N 1.42 | 3 | 5% | 10 |
| kinsen.melee.Angsaichmophobia 1.8c | 3 | 5% | 6 |
| com.blogspot.malinkody.DestrobotMalin 1.0 | 1 | 2% | 1 |
| zyx.micro.Ant 1.1 | 0 | 0% | 3 |
| sanja.First 0.1 | 0 | 0% | 2 |

Posture (Hadur's M records, 199 rounds): 170185 melee ticks, 63533 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 102 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (199 rounds): longest scan gap while four or more were alive 102 ticks (199 rounds over 8); rounds whose longest gap at any count was over 8: 199; robots dropped as dead without a death event: 0.

Targeting waves (199 rounds): 52816 sent, 47980 reached their opponent, 6518 virtual hits (13.6% of those reached).

## Melee bench: F34

hadur117.Hadur 3.25.1ml against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 161 over 6 battles (26.8 per battle, most in one battle 36). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.6 | 89.8 | 117 / 210 | 1.91 | 19.6% | 33625 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1ml | 1.0 | 19.6% | 117 |
| stelo.Spread 0.9 | 2.3 | 16.3% | 57 |
| kid.Gladiator .7.2 | 2.7 | 15.7% | 28 |
| jcs.Seth 1.8 | 4.2 | 11.2% | 7 |
| tcf.Reach 3 | 4.8 | 10.6% | 1 |
| cli.Dancer 1.1 | 6.0 | 8.9% | 0 |
| ratosh.Wesco 1.4 | 7.0 | 7.0% | 1 |
| amk.Punbot.Punbot 0.01 | 8.0 | 4.6% | 0 |
| sample.VelociRobot 1.0 | 9.2 | 3.2% | 0 |
| sample.RamFire 1.0 | 9.8 | 2.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.3 | 91.1 | 19 / 35 | 5298 |
| 2 | 1 | 70.0 | 86.0 | 18 / 35 | 5757 |
| 3 | 1 | 70.0 | 89.2 | 20 / 35 | 5151 |
| 4 | 1 | 72.0 | 92.7 | 20 / 35 | 6275 |
| 5 | 1 | 71.3 | 91.4 | 21 / 35 | 5627 |
| 6 | 1 | 70.2 | 88.6 | 19 / 35 | 5517 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| stelo.Spread 0.9 | 77 | 68% |
| kid.Gladiator .7.2 | 52 | 77% |
| jcs.Seth 1.8 | 19 | 89% |
| tcf.Reach 3 | 5 | 100% |
| ratosh.Wesco 1.4 | 1 | 100% |
| sample.VelociRobot 1.0 | 1 | 100% |
| cli.Dancer 1.1 | 1 | 100% |

Hadur died in 94 of 210 rounds, at a mean tick of 1070. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| stelo.Spread 0.9 | 44 | 47% | 89 |
| kid.Gladiator .7.2 | 30 | 32% | 67 |
| jcs.Seth 1.8 | 9 | 10% | 29 |
| tcf.Reach 3 | 6 | 6% | 14 |
| ratosh.Wesco 1.4 | 2 | 2% | 6 |
| cli.Dancer 1.1 | 2 | 2% | 4 |
| sample.VelociRobot 1.0 | 0 | 0% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 200 rounds): 172050 melee ticks, 89782 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 39 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (200 rounds): longest scan gap while four or more were alive 39 ticks (200 rounds over 8); rounds whose longest gap at any count was over 8: 200; robots dropped as dead without a death event: 0.

Targeting waves (200 rounds): 50896 sent, 46056 reached their opponent, 7353 virtual hits (16.0% of those reached).

## Melee bench: F35

hadur117.Hadur 3.25.1ml against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 159 over 6 battles (26.5 per battle, most in one battle 30). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.5 | 87.4 | 84 / 210 | 2.13 | 17.6% | 24870 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| cz.libors.Ogi v1 | 1.3 | 18.2% | 102 |
| hadur117.Hadur 3.25.1ml | 1.7 | 17.6% | 84 |
| gh.mini.Gruwel 0.9 | 3.0 | 13.0% | 16 |
| dmh.robocode.robot.BlackDeath 9.2 | 4.2 | 12.0% | 4 |
| rz.HawkOnFire 0.1 | 4.8 | 10.8% | 5 |
| wit.Chuliath 1.0 | 6.0 | 7.0% | 0 |
| amk.ShizzleStiX.ShizzleStiX 0.6 | 7.5 | 5.8% | 0 |
| myl.nano.KomoriNinja 1.1 | 7.5 | 5.9% | 0 |
| dans.Cinnamon 1.2 | 9.2 | 5.1% | 0 |
| stelo.MyAgileRobot 0.2 | 9.8 | 4.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 66.4 | 84.4 | 13 / 35 | 4037 |
| 2 | 1 | 68.7 | 90.5 | 13 / 35 | 4582 |
| 3 | 2 | 67.9 | 89.2 | 16 / 35 | 3955 |
| 4 | 2 | 67.3 | 87.6 | 15 / 35 | 3947 |
| 5 | 2 | 67.6 | 87.9 | 13 / 35 | 4186 |
| 6 | 1 | 66.9 | 84.8 | 14 / 35 | 4163 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| cz.libors.Ogi v1 | 90 | 42% |
| gh.mini.Gruwel 0.9 | 29 | 66% |
| dmh.robocode.robot.BlackDeath 9.2 | 16 | 94% |
| rz.HawkOnFire 0.1 | 15 | 80% |

Hadur died in 127 of 210 rounds, at a mean tick of 1066. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| cz.libors.Ogi v1 | 74 | 58% | 119 |
| gh.mini.Gruwel 0.9 | 21 | 17% | 42 |
| dmh.robocode.robot.BlackDeath 9.2 | 13 | 10% | 26 |
| rz.HawkOnFire 0.1 | 11 | 9% | 14 |
| wit.Chuliath 1.0 | 5 | 4% | 5 |
| amk.ShizzleStiX.ShizzleStiX 0.6 | 2 | 2% | 2 |
| stelo.MyAgileRobot 0.2 | 0 | 0% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 198 rounds): 143412 melee ticks, 88657 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 33 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (198 rounds): longest scan gap while four or more were alive 33 ticks (198 rounds over 8); rounds whose longest gap at any count was over 8: 198; robots dropped as dead without a death event: 0.

Targeting waves (198 rounds): 43440 sent, 38359 reached their opponent, 5647 virtual hits (14.7% of those reached).

## Melee bench: F36

hadur117.Hadur 3.25.1ml against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 228 over 6 battles (38.0 per battle, most in one battle 44). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.1 | 94.0 | 169 / 210 | 1.54 | 21.6% | 35110 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1ml | 1.0 | 21.6% | 169 |
| alpha.RainingFire 1.0 | 2.3 | 12.7% | 13 |
| bzdp.Pansy 2.1 | 3.0 | 12.0% | 11 |
| mz.Cork 0.1 | 4.5 | 10.5% | 5 |
| m3thos.Eva02 0.7.1 | 5.2 | 9.9% | 2 |
| bvh.micro.Freya 0.3 | 5.5 | 10.2% | 5 |
| bvh.mini.Fenrir 0.39 | 6.5 | 9.3% | 5 |
| squidM.TentalceMeleeNano 1.1 | 8.3 | 5.4% | 0 |
| dl.BetterWalls 1.0 | 8.7 | 5.0% | 0 |
| sample.MyFirstRobot 1.0 | 10.0 | 3.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.5 | 96.5 | 28 / 35 | 5734 |
| 2 | 1 | 71.7 | 93.0 | 28 / 35 | 5792 |
| 3 | 1 | 72.4 | 95.2 | 29 / 35 | 5765 |
| 4 | 1 | 70.8 | 88.9 | 24 / 35 | 5900 |
| 5 | 1 | 71.9 | 93.3 | 28 / 35 | 5923 |
| 6 | 1 | 73.1 | 96.8 | 32 / 35 | 5996 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| alpha.RainingFire 1.0 | 44 | 89% |
| bzdp.Pansy 2.1 | 40 | 95% |
| bvh.micro.Freya 0.3 | 33 | 94% |
| mz.Cork 0.1 | 31 | 94% |
| m3thos.Eva02 0.7.1 | 17 | 94% |
| bvh.mini.Fenrir 0.39 | 12 | 92% |
| sample.MyFirstRobot 1.0 | 4 | 100% |
| dl.BetterWalls 1.0 | 1 | 100% |

Hadur died in 41 of 210 rounds, at a mean tick of 728. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| alpha.RainingFire 1.0 | 12 | 29% | 58 |
| mz.Cork 0.1 | 7 | 17% | 34 |
| bvh.micro.Freya 0.3 | 6 | 15% | 28 |
| bzdp.Pansy 2.1 | 5 | 12% | 37 |
| m3thos.Eva02 0.7.1 | 5 | 12% | 22 |
| bvh.mini.Fenrir 0.39 | 5 | 12% | 14 |
| squidM.TentalceMeleeNano 1.1 | 1 | 2% | 7 |
| dl.BetterWalls 1.0 | 0 | 0% | 5 |
| sample.MyFirstRobot 1.0 | 0 | 0% | 5 |

Posture (Hadur's M records, 199 rounds): 138485 melee ticks, 46643 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 56 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (199 rounds): longest scan gap while four or more were alive 56 ticks (199 rounds over 8); rounds whose longest gap at any count was over 8: 199; robots dropped as dead without a death event: 0.

Targeting waves (199 rounds): 47101 sent, 42226 reached their opponent, 8078 virtual hits (19.1% of those reached).

## Melee bench: F37

hadur117.Hadur 3.25.1ml against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 281 over 6 battles (46.8 per battle, most in one battle 53). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.6 | 91.0 | 171 / 210 | 1.81 | 20.2% | 36121 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1ml | 1.0 | 20.2% | 171 |
| com.syncleus.robocode.Dreadnaught 0.1 | 3.2 | 10.1% | 7 |
| germ.TheMind .2 | 4.5 | 9.7% | 4 |
| EBBU.Sim2 1.02 | 5.0 | 9.2% | 3 |
| agrach.Dalek 1.0 | 5.0 | 9.3% | 13 |
| stelo.UntouchableNano 1.3 | 5.5 | 9.1% | 6 |
| mn.nano.perceptual.Impact 1.3.0 | 6.8 | 8.6% | 1 |
| lmk.ACPFinal 0.1 | 7.0 | 8.4% | 3 |
| mb.Beast 0.1 | 7.3 | 8.5% | 2 |
| skm.Ryubot 1.0 | 9.7 | 7.0% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.5 | 94.9 | 31 / 35 | 6046 |
| 2 | 1 | 69.5 | 89.5 | 29 / 35 | 5997 |
| 3 | 1 | 69.8 | 92.4 | 30 / 35 | 5754 |
| 4 | 1 | 69.8 | 90.2 | 27 / 35 | 6301 |
| 5 | 1 | 67.1 | 84.1 | 25 / 35 | 5551 |
| 6 | 1 | 70.9 | 94.6 | 29 / 35 | 6472 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| stelo.UntouchableNano 1.3 | 31 | 94% |
| com.syncleus.robocode.Dreadnaught 0.1 | 26 | 100% |
| mb.Beast 0.1 | 24 | 100% |
| germ.TheMind .2 | 23 | 100% |
| EBBU.Sim2 1.02 | 22 | 95% |
| agrach.Dalek 1.0 | 18 | 83% |
| lmk.ACPFinal 0.1 | 18 | 100% |
| skm.Ryubot 1.0 | 12 | 100% |
| mn.nano.perceptual.Impact 1.3.0 | 3 | 100% |

Hadur died in 39 of 210 rounds, at a mean tick of 435. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| agrach.Dalek 1.0 | 10 | 26% | 39 |
| mn.nano.perceptual.Impact 1.3.0 | 8 | 21% | 16 |
| com.syncleus.robocode.Dreadnaught 0.1 | 6 | 15% | 34 |
| stelo.UntouchableNano 1.3 | 5 | 13% | 32 |
| EBBU.Sim2 1.02 | 4 | 10% | 26 |
| mb.Beast 0.1 | 3 | 8% | 26 |
| germ.TheMind .2 | 2 | 5% | 16 |
| lmk.ACPFinal 0.1 | 1 | 3% | 17 |
| skm.Ryubot 1.0 | 0 | 0% | 2 |

Posture (Hadur's M records, 198 rounds): 94781 melee ticks, 24631 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 72 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (198 rounds): longest scan gap while four or more were alive 72 ticks (198 rounds over 8); rounds whose longest gap at any count was over 8: 198; robots dropped as dead without a death event: 1.

Targeting waves (198 rounds): 31434 sent, 26716 reached their opponent, 7346 virtual hits (27.5% of those reached).

## Melee bench: F38

hadur117.Hadur 3.25.1ml against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 202 over 6 battles (33.7 per battle, most in one battle 37). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.7 | 89.2 | 135 / 210 | 1.97 | 19.4% | 30786 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1ml | 1.0 | 19.4% | 135 |
| justin.Mallais 14.0 | 2.0 | 15.6% | 40 |
| bvh.mini.Freya 0.55 | 3.2 | 12.7% | 9 |
| bts.mega.Gnarly 1.4 | 4.3 | 11.0% | 15 |
| cs.Wren 1.0 | 5.0 | 10.4% | 5 |
| kdf.KoulDestroyer 1.0 | 5.8 | 9.3% | 4 |
| davidalves.net.DuelistNanoMelee 1.01 | 6.8 | 7.9% | 1 |
| kawigi.spare.SpareParts 0.7.6nosnd | 7.8 | 6.1% | 1 |
| bzdp.BoxCar 2.0 | 9.3 | 3.9% | 0 |
| matt.UnderDark3 2.4.34 | 9.7 | 3.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.0 | 90.5 | 26 / 35 | 5610 |
| 2 | 1 | 69.2 | 88.3 | 21 / 35 | 4982 |
| 3 | 1 | 68.8 | 87.0 | 20 / 35 | 4849 |
| 4 | 1 | 69.7 | 89.2 | 22 / 35 | 5144 |
| 5 | 1 | 71.4 | 94.6 | 26 / 35 | 5387 |
| 6 | 1 | 68.2 | 85.7 | 20 / 35 | 4814 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| justin.Mallais 14.0 | 74 | 86% |
| bts.mega.Gnarly 1.4 | 29 | 83% |
| bvh.mini.Freya 0.55 | 22 | 82% |
| cs.Wren 1.0 | 14 | 100% |
| kdf.KoulDestroyer 1.0 | 10 | 100% |
| davidalves.net.DuelistNanoMelee 1.01 | 4 | 75% |
| matt.UnderDark3 2.4.34 | 1 | 100% |
| kawigi.spare.SpareParts 0.7.6nosnd | 1 | 100% |

Hadur died in 75 of 210 rounds, at a mean tick of 741. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| justin.Mallais 14.0 | 24 | 32% | 87 |
| bts.mega.Gnarly 1.4 | 17 | 23% | 45 |
| cs.Wren 1.0 | 12 | 16% | 26 |
| bvh.mini.Freya 0.55 | 10 | 13% | 21 |
| kdf.KoulDestroyer 1.0 | 8 | 11% | 17 |
| davidalves.net.DuelistNanoMelee 1.01 | 3 | 4% | 6 |
| kawigi.spare.SpareParts 0.7.6nosnd | 1 | 1% | 5 |
| matt.UnderDark3 2.4.34 | 0 | 0% | 2 |

Posture (Hadur's M records, 198 rounds): 133821 melee ticks, 47702 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 56 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (198 rounds): longest scan gap while four or more were alive 56 ticks (198 rounds over 8); rounds whose longest gap at any count was over 8: 198; robots dropped as dead without a death event: 0.

Targeting waves (198 rounds): 42865 sent, 37764 reached their opponent, 7521 virtual hits (19.9% of those reached).

## Melee bench: F39

hadur117.Hadur 3.25.1ml against 8 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 194 over 6 battles (32.3 per battle, most in one battle 37). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.2 | 92.5 | 155 / 210 | 1.60 | 22.9% | 35178 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1ml | 1.0 | 22.9% | 155 |
| bvh.fry.Freya 0.82 | 2.2 | 16.2% | 15 |
| az.Ololobot 0.2.4 | 2.8 | 14.3% | 32 |
| winamp32.micro.MicroMacro 1.0 | 4.5 | 9.5% | 3 |
| apollokidd.ApolloKidd 0.9 | 5.3 | 8.7% | 2 |
| gimp.GimpBot 0.1 | 5.8 | 8.4% | 1 |
| stelo.SoRobotNanoMelee 1.2 | 6.3 | 7.8% | 2 |
| whitesquare.robots.SkynetAdvanced 1.1 | 8.2 | 6.5% | 0 |
| dcs.Eater_of_Worlds 1.1.3-A | 8.8 | 5.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.4 | 91.8 | 24 / 35 | 5526 |
| 2 | 1 | 71.5 | 92.9 | 27 / 35 | 6087 |
| 3 | 1 | 71.2 | 92.1 | 25 / 35 | 6122 |
| 4 | 1 | 72.1 | 93.9 | 28 / 35 | 6096 |
| 5 | 1 | 71.2 | 92.1 | 26 / 35 | 5738 |
| 6 | 1 | 70.6 | 92.1 | 25 / 35 | 5609 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| az.Ololobot 0.2.4 | 79 | 82% |
| bvh.fry.Freya 0.82 | 71 | 90% |
| stelo.SoRobotNanoMelee 1.2 | 9 | 100% |
| gimp.GimpBot 0.1 | 6 | 100% |
| winamp32.micro.MicroMacro 1.0 | 6 | 100% |
| apollokidd.ApolloKidd 0.9 | 3 | 100% |
| whitesquare.robots.SkynetAdvanced 1.1 | 2 | 100% |

Hadur died in 56 of 210 rounds, at a mean tick of 1039. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| az.Ololobot 0.2.4 | 21 | 38% | 87 |
| bvh.fry.Freya 0.82 | 19 | 34% | 70 |
| winamp32.micro.MicroMacro 1.0 | 7 | 13% | 17 |
| gimp.GimpBot 0.1 | 4 | 7% | 12 |
| stelo.SoRobotNanoMelee 1.2 | 3 | 5% | 10 |
| apollokidd.ApolloKidd 0.9 | 2 | 4% | 10 |
| whitesquare.robots.SkynetAdvanced 1.1 | 0 | 0% | 3 |
| dcs.Eater_of_Worlds 1.1.3-A | 0 | 0% | 1 |

Posture (Hadur's M records, 198 rounds): 150502 melee ticks, 81723 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 39 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (198 rounds): longest scan gap while four or more were alive 39 ticks (198 rounds over 8); rounds whose longest gap at any count was over 8: 198; robots dropped as dead without a death event: 0.

Targeting waves (198 rounds): 43304 sent, 38980 reached their opponent, 6845 virtual hits (17.6% of those reached).

## Melee bench: F40

hadur117.Hadur 3.25.1ml against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 233 over 6 battles (38.8 per battle, most in one battle 45). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.9 | 90.1 | 139 / 210 | 1.90 | 20.3% | 33200 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1ml | 1.0 | 20.3% | 139 |
| kawigi.mini.Coriantumr 1.1 | 2.3 | 14.4% | 25 |
| kano.gamma.KanoGamma 1.8 | 2.7 | 13.3% | 22 |
| mz.AntiGrav 1.0 | 4.5 | 11.1% | 8 |
| Polkwane.SmashMelee 1.0 | 5.3 | 10.2% | 9 |
| stelo.Randomness 1.0 | 5.8 | 9.2% | 7 |
| alpha.BlackIce 1.0 | 6.5 | 8.6% | 1 |
| amk.superstrike.SuperStrike 0.3 | 7.8 | 6.3% | 0 |
| testantiswapgun.AntiSwap 1.0 | 9.0 | 3.8% | 0 |
| sample.Corners 1.0 | 10.0 | 2.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.6 | 90.8 | 25 / 35 | 5853 |
| 2 | 1 | 70.1 | 89.2 | 22 / 35 | 5122 |
| 3 | 1 | 70.4 | 88.9 | 22 / 35 | 5213 |
| 4 | 1 | 72.2 | 93.0 | 25 / 35 | 6017 |
| 5 | 1 | 70.9 | 89.2 | 24 / 35 | 5572 |
| 6 | 1 | 70.2 | 89.2 | 21 / 35 | 5423 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kawigi.mini.Coriantumr 1.1 | 63 | 89% |
| kano.gamma.KanoGamma 1.8 | 41 | 80% |
| mz.AntiGrav 1.0 | 24 | 96% |
| Polkwane.SmashMelee 1.0 | 13 | 92% |
| stelo.Randomness 1.0 | 10 | 70% |
| alpha.BlackIce 1.0 | 7 | 100% |
| amk.superstrike.SuperStrike 0.3 | 1 | 100% |

Hadur died in 72 of 210 rounds, at a mean tick of 775. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kawigi.mini.Coriantumr 1.1 | 17 | 24% | 59 |
| kano.gamma.KanoGamma 1.8 | 15 | 21% | 59 |
| Polkwane.SmashMelee 1.0 | 12 | 17% | 20 |
| mz.AntiGrav 1.0 | 10 | 14% | 29 |
| stelo.Randomness 1.0 | 8 | 11% | 21 |
| alpha.BlackIce 1.0 | 7 | 10% | 13 |
| amk.superstrike.SuperStrike 0.3 | 2 | 3% | 4 |
| testantiswapgun.AntiSwap 1.0 | 0 | 0% | 2 |
| sample.Corners 1.0 | 0 | 0% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 198 rounds): 146143 melee ticks, 40183 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 105 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (198 rounds): longest scan gap while four or more were alive 105 ticks (198 rounds over 8); rounds whose longest gap at any count was over 8: 198; robots dropped as dead without a death event: 3.

Targeting waves (198 rounds): 47300 sent, 42322 reached their opponent, 8162 virtual hits (19.3% of those reached).

## Melee bench: F41

hadur117.Hadur 3.25.1ml against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 162 over 6 battles (27.0 per battle, most in one battle 34). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.7 | 90.0 | 128 / 210 | 1.90 | 19.2% | 28310 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1ml | 1.0 | 19.2% | 128 |
| eem.EvBotNG v12.8 | 2.0 | 16.2% | 54 |
| ary.Swarm 1.1 | 3.5 | 12.9% | 9 |
| lessonz.robocode.Oz 0.5.0 | 3.8 | 12.3% | 12 |
| simonton.nano.MeleeSeed 1.8 | 4.7 | 10.7% | 6 |
| shrub.Silver v048 | 6.0 | 8.9% | 0 |
| zyx.nano.Ant 1.1 | 7.0 | 7.1% | 0 |
| stelo.Mirror 1.1 | 8.5 | 5.3% | 1 |
| jsal.Jsalbot 1.0 | 8.5 | 5.2% | 1 |
| acogdev.alpha 0.2 | 10.0 | 2.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.8 | 92.1 | 22 / 35 | 4772 |
| 2 | 1 | 70.9 | 92.7 | 23 / 35 | 4945 |
| 3 | 1 | 69.6 | 89.2 | 22 / 35 | 4674 |
| 4 | 1 | 68.0 | 85.4 | 17 / 35 | 4333 |
| 5 | 1 | 70.4 | 90.8 | 23 / 35 | 4692 |
| 6 | 1 | 69.8 | 89.8 | 21 / 35 | 4894 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.EvBotNG v12.8 | 89 | 78% |
| ary.Swarm 1.1 | 24 | 88% |
| lessonz.robocode.Oz 0.5.0 | 22 | 95% |
| simonton.nano.MeleeSeed 1.8 | 12 | 92% |
| shrub.Silver v048 | 5 | 100% |
| stelo.Mirror 1.1 | 1 | 0% |

Hadur died in 83 of 210 rounds, at a mean tick of 914. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.EvBotNG v12.8 | 38 | 46% | 108 |
| ary.Swarm 1.1 | 19 | 23% | 41 |
| lessonz.robocode.Oz 0.5.0 | 16 | 19% | 28 |
| simonton.nano.MeleeSeed 1.8 | 4 | 5% | 17 |
| shrub.Silver v048 | 3 | 4% | 8 |
| stelo.Mirror 1.1 | 1 | 1% | 3 |
| zyx.nano.Ant 1.1 | 1 | 1% | 2 |
| jsal.Jsalbot 1.0 | 0 | 0% | 3 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 200 rounds): 154896 melee ticks, 85723 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 57 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (200 rounds): longest scan gap while four or more were alive 57 ticks (200 rounds over 8); rounds whose longest gap at any count was over 8: 200; robots dropped as dead without a death event: 0.

Targeting waves (200 rounds): 49017 sent, 43926 reached their opponent, 6371 virtual hits (14.5% of those reached).

## Melee bench: F42

hadur117.Hadur 3.25.1ml against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 4 other Robocode JVMs running (hadur.bench.MeleeRunner x4), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 172 over 6 battles (28.7 per battle, most in one battle 34). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.8 | 93.7 | 152 / 210 | 1.57 | 21.2% | 37370 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1ml | 1.0 | 21.2% | 152 |
| wompi.Wallaby 5.1 | 2.2 | 15.0% | 24 |
| ara.Shera 0.88 | 3.3 | 13.4% | 21 |
| maribo.mini.MiniQuester 0.1 | 3.5 | 13.3% | 14 |
| amz.NanoClone 1.41 | 5.0 | 8.8% | 0 |
| dsw.StaticD 1.0 | 6.5 | 6.5% | 0 |
| stelo.MirrorMicro 1.0 | 7.0 | 6.2% | 0 |
| maribo.IotaCT 1.1 | 7.5 | 6.1% | 0 |
| mme.NikeEnhanced 2.0 | 9.3 | 5.0% | 0 |
| de.simpleworks.robocode.bots.swiBot 1.1 | 9.7 | 4.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.6 | 91.4 | 24 / 35 | 5704 |
| 2 | 1 | 72.9 | 96.5 | 29 / 35 | 6619 |
| 3 | 1 | 72.4 | 94.9 | 27 / 35 | 6123 |
| 4 | 1 | 71.0 | 89.8 | 21 / 35 | 6251 |
| 5 | 1 | 71.5 | 92.7 | 23 / 35 | 6210 |
| 6 | 1 | 72.8 | 96.8 | 28 / 35 | 6463 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| wompi.Wallaby 5.1 | 87 | 91% |
| maribo.mini.MiniQuester 0.1 | 43 | 84% |
| ara.Shera 0.88 | 41 | 78% |
| amz.NanoClone 1.41 | 3 | 100% |
| dsw.StaticD 1.0 | 2 | 100% |

Hadur died in 59 of 210 rounds, at a mean tick of 975. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| ara.Shera 0.88 | 25 | 42% | 70 |
| wompi.Wallaby 5.1 | 18 | 31% | 74 |
| maribo.mini.MiniQuester 0.1 | 13 | 22% | 46 |
| dsw.StaticD 1.0 | 1 | 2% | 9 |
| amz.NanoClone 1.41 | 1 | 2% | 2 |
| stelo.MirrorMicro 1.0 | 0 | 0% | 3 |
| de.simpleworks.robocode.bots.swiBot 1.1 | 0 | 0% | 2 |
| maribo.IotaCT 1.1 | 0 | 0% | 2 |
| mme.NikeEnhanced 2.0 | 0 | 0% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 199 rounds): 158522 melee ticks, 57552 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 56 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (199 rounds): longest scan gap while four or more were alive 56 ticks (199 rounds over 8); rounds whose longest gap at any count was over 8: 199; robots dropped as dead without a death event: 0.

Targeting waves (199 rounds): 48929 sent, 44043 reached their opponent, 8058 virtual hits (18.3% of those reached).

## Melee bench: F43

hadur117.Hadur 3.25.1ml against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 150 over 6 battles (25.0 per battle, most in one battle 29). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.0 | 83.1 | 69 / 210 | 2.52 | 17.2% | 26999 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| jk.melee.Neuromancer 7.12 | 1.0 | 19.9% | 116 |
| hadur117.Hadur 3.25.1ml | 2.0 | 17.2% | 69 |
| brainfade.melee.Dusk 0.44 | 3.5 | 12.7% | 17 |
| dummy.micro.Sparrow 2.5 | 3.8 | 11.9% | 4 |
| wcsv.melee.EngineerMelee 0.1 | 4.7 | 10.7% | 2 |
| Krabb.akim2.Akim2 1.1b | 6.0 | 9.5% | 1 |
| jab.DiamondStealer 5 | 7.2 | 7.3% | 1 |
| mz.NanoGod 2.02 | 7.8 | 7.0% | 0 |
| cvt.Firsty 1.0 | 9.0 | 3.5% | 0 |
| sample.SittingDuck 1.0 | 10.0 | 0.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 67.7 | 83.8 | 9 / 35 | 4386 |
| 2 | 2 | 67.9 | 81.6 | 13 / 35 | 4579 |
| 3 | 2 | 67.8 | 82.9 | 10 / 35 | 4463 |
| 4 | 2 | 68.6 | 84.8 | 13 / 35 | 4476 |
| 5 | 2 | 67.8 | 82.5 | 12 / 35 | 4391 |
| 6 | 2 | 68.4 | 82.9 | 12 / 35 | 4704 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| jk.melee.Neuromancer 7.12 | 83 | 43% |
| brainfade.melee.Dusk 0.44 | 24 | 67% |
| dummy.micro.Sparrow 2.5 | 12 | 75% |
| wcsv.melee.EngineerMelee 0.1 | 6 | 83% |
| Krabb.akim2.Akim2 1.1b | 3 | 67% |
| mz.NanoGod 2.02 | 1 | 100% |

Hadur died in 141 of 210 rounds, at a mean tick of 1341. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| jk.melee.Neuromancer 7.12 | 78 | 55% | 117 |
| dummy.micro.Sparrow 2.5 | 22 | 16% | 29 |
| brainfade.melee.Dusk 0.44 | 21 | 15% | 35 |
| wcsv.melee.EngineerMelee 0.1 | 11 | 8% | 15 |
| mz.NanoGod 2.02 | 5 | 4% | 7 |
| Krabb.akim2.Akim2 1.1b | 2 | 1% | 5 |
| jab.DiamondStealer 5 | 2 | 1% | 2 |

Posture (Hadur's M records, 199 rounds): 149862 melee ticks, 158428 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 33 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (199 rounds): longest scan gap while four or more were alive 33 ticks (199 rounds over 8); rounds whose longest gap at any count was over 8: 199; robots dropped as dead without a death event: 1.

Targeting waves (199 rounds): 46592 sent, 41544 reached their opponent, 6671 virtual hits (16.1% of those reached).

## Melee bench: F44

hadur117.Hadur 3.25.1ml against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 171 over 6 battles (28.5 per battle, most in one battle 34). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.2 | 96.3 | 178 / 210 | 1.33 | 22.4% | 38230 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1ml | 1.0 | 22.4% | 178 |
| stelo.Liblix 0.3.1 | 2.2 | 15.3% | 22 |
| tzu.TheArtOfWar 1.2 | 2.8 | 13.7% | 8 |
| jwirde.Gort 2.0 | 4.3 | 9.7% | 1 |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 4.7 | 9.4% | 1 |
| wompi.Quokka 1.6 | 6.5 | 7.2% | 0 |
| disan.Chair 2.2.0 | 6.8 | 7.4% | 0 |
| stf.PanzerGeneral 0.1 | 7.7 | 6.4% | 1 |
| sample.Crazy 1.0 | 9.2 | 4.4% | 0 |
| amk.jointstrike.JointStrike 0.2 | 9.8 | 4.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.9 | 94.0 | 27 / 35 | 5902 |
| 2 | 1 | 73.9 | 97.1 | 31 / 35 | 6837 |
| 3 | 1 | 73.3 | 97.8 | 31 / 35 | 6157 |
| 4 | 1 | 73.6 | 97.5 | 30 / 35 | 6662 |
| 5 | 1 | 73.3 | 96.2 | 29 / 35 | 6383 |
| 6 | 1 | 73.2 | 95.2 | 30 / 35 | 6289 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| stelo.Liblix 0.3.1 | 99 | 90% |
| tzu.TheArtOfWar 1.2 | 65 | 98% |
| jwirde.Gort 2.0 | 10 | 100% |
| disan.Chair 2.2.0 | 8 | 100% |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 6 | 83% |
| stf.PanzerGeneral 0.1 | 2 | 50% |
| wompi.Quokka 1.6 | 1 | 100% |

Hadur died in 33 of 210 rounds, at a mean tick of 883. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| stelo.Liblix 0.3.1 | 18 | 55% | 101 |
| tzu.TheArtOfWar 1.2 | 7 | 21% | 61 |
| jwirde.Gort 2.0 | 4 | 12% | 20 |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 1 | 3% | 11 |
| disan.Chair 2.2.0 | 1 | 3% | 9 |
| stf.PanzerGeneral 0.1 | 1 | 3% | 5 |
| wompi.Quokka 1.6 | 0 | 0% | 2 |
| amk.jointstrike.JointStrike 0.2 | 0 | 0% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 199 rounds): 150051 melee ticks, 57152 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 50 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (199 rounds): longest scan gap while four or more were alive 50 ticks (199 rounds over 8); rounds whose longest gap at any count was over 8: 199; robots dropped as dead without a death event: 0.

Targeting waves (199 rounds): 50459 sent, 45629 reached their opponent, 9074 virtual hits (19.9% of those reached).

## Melee bench: F45

hadur117.Hadur 3.25.1ml against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 187 over 6 battles (31.2 per battle, most in one battle 37). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.2 | 88.8 | 124 / 210 | 2.00 | 20.3% | 34186 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1ml | 1.0 | 20.3% | 124 |
| jje.BagPuss 1.2 | 2.2 | 12.2% | 8 |
| sul.Lunar 1.1 | 3.7 | 11.1% | 14 |
| myl.nano.Graviton 1.10 | 3.8 | 10.7% | 2 |
| eem.IWillFireNoBullet v2.8 | 4.3 | 10.9% | 58 |
| hvilela.HVilela 0.9 | 7.0 | 8.4% | 0 |
| fm.claire 1.7 | 7.0 | 8.5% | 0 |
| pez.mini.ChironexFleckeri 0.5 | 7.2 | 8.4% | 2 |
| wit.Deep7 2.0 | 8.8 | 5.4% | 2 |
| abud.ThirdRobo 1.0 | 10.0 | 4.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.9 | 89.2 | 20 / 35 | 5619 |
| 2 | 1 | 71.1 | 92.4 | 21 / 35 | 5775 |
| 3 | 1 | 70.6 | 90.5 | 20 / 35 | 5809 |
| 4 | 1 | 68.9 | 85.1 | 18 / 35 | 5600 |
| 5 | 1 | 71.3 | 90.2 | 26 / 35 | 6066 |
| 6 | 1 | 69.1 | 85.7 | 19 / 35 | 5317 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.IWillFireNoBullet v2.8 | 61 | 51% |
| sul.Lunar 1.1 | 33 | 76% |
| jje.BagPuss 1.2 | 31 | 97% |
| myl.nano.Graviton 1.10 | 24 | 100% |
| pez.mini.ChironexFleckeri 0.5 | 6 | 100% |
| wit.Deep7 2.0 | 5 | 80% |
| fm.claire 1.7 | 4 | 100% |

Hadur died in 86 of 210 rounds, at a mean tick of 1674. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.IWillFireNoBullet v2.8 | 38 | 44% | 0 |
| sul.Lunar 1.1 | 19 | 22% | 59 |
| jje.BagPuss 1.2 | 15 | 17% | 65 |
| fm.claire 1.7 | 5 | 6% | 15 |
| myl.nano.Graviton 1.10 | 3 | 3% | 27 |
| pez.mini.ChironexFleckeri 0.5 | 3 | 3% | 26 |
| hvilela.HVilela 0.9 | 2 | 2% | 11 |
| wit.Deep7 2.0 | 1 | 1% | 2 |
| abud.ThirdRobo 1.0 | 0 | 0% | 3 |

Posture (Hadur's M records, 199 rounds): 201442 melee ticks, 88224 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 42 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (199 rounds): longest scan gap while four or more were alive 42 ticks (199 rounds over 8); rounds whose longest gap at any count was over 8: 199; robots dropped as dead without a death event: 0.

Targeting waves (199 rounds): 59745 sent, 54914 reached their opponent, 7505 virtual hits (13.7% of those reached).

## Melee bench: F46

hadur117.Hadur 3.25.1ml against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 155 over 6 battles (25.8 per battle, most in one battle 30). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.6 | 86.1 | 83 / 210 | 2.25 | 17.5% | 27138 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1ml | 1.7 | 17.5% | 83 |
| kc.mini.Mirage 0.2 | 2.2 | 16.5% | 54 |
| rsalesc.melee.Medina 0.4.5 | 2.2 | 16.5% | 64 |
| mz.MicroSheep 1.0 | 4.2 | 10.6% | 0 |
| cx.Princess 1.0 | 5.2 | 10.0% | 7 |
| sadoner.killer 0.2 | 5.7 | 9.1% | 0 |
| arthord.NanoSatanMelee Beta | 7.0 | 6.6% | 2 |
| jeremyreeder.collective.Prophet 5 | 8.0 | 5.8% | 0 |
| kurios.DOSexe .9a | 9.0 | 4.7% | 0 |
| mbro.Detektor3 0.1.1 | 10.0 | 2.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.1 | 88.3 | 15 / 35 | 4408 |
| 2 | 2 | 67.2 | 86.3 | 14 / 35 | 4327 |
| 3 | 1 | 69.1 | 89.5 | 19 / 35 | 4819 |
| 4 | 2 | 66.6 | 83.8 | 11 / 35 | 4300 |
| 5 | 3 | 66.2 | 80.6 | 9 / 35 | 4630 |
| 6 | 1 | 68.3 | 88.3 | 15 / 35 | 4654 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kc.mini.Mirage 0.2 | 65 | 65% |
| rsalesc.melee.Medina 0.4.5 | 53 | 51% |
| cx.Princess 1.0 | 8 | 50% |
| mz.MicroSheep 1.0 | 6 | 100% |
| arthord.NanoSatanMelee Beta | 3 | 33% |
| sadoner.killer 0.2 | 3 | 100% |

Hadur died in 127 of 210 rounds, at a mean tick of 1028. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kc.mini.Mirage 0.2 | 48 | 38% | 87 |
| rsalesc.melee.Medina 0.4.5 | 48 | 38% | 78 |
| mz.MicroSheep 1.0 | 9 | 7% | 15 |
| cx.Princess 1.0 | 8 | 6% | 12 |
| arthord.NanoSatanMelee Beta | 8 | 6% | 10 |
| sadoner.killer 0.2 | 6 | 5% | 7 |
| mbro.Detektor3 0.1.1 | 0 | 0% | 1 |

Posture (Hadur's M records, 199 rounds): 151006 melee ticks, 92669 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 64 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (199 rounds): longest scan gap while four or more were alive 64 ticks (199 rounds over 8); rounds whose longest gap at any count was over 8: 199; robots dropped as dead without a death event: 0.

Targeting waves (199 rounds): 42985 sent, 37978 reached their opponent, 5411 virtual hits (14.2% of those reached).

