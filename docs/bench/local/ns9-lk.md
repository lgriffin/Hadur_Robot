# Bench suite: ns.txt

## Melee bench: F01

hadur117.Hadur 3.27lk against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3088592. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 26 over 2 battles (13.0 per battle, most in one battle 13). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 65.3 | 80.3 | 9 / 40 | 2.78 | 15.9% | 4873 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 19.7% | 22 |
| hadur117.Hadur 3.27lk | 2.0 | 15.9% | 9 |
| voidious.Diamond 1.8.28 | 3.0 | 14.9% | 9 |
| sgp.JollyNinja 3.53 | 4.5 | 10.4% | 0 |
| simonton.nano.WeekendObsession_Melee 1.0 | 4.5 | 10.2% | 0 |
| lorneswork.Predator 1.0 | 6.0 | 9.1% | 0 |
| adt.Ar2 1.0 | 7.5 | 6.1% | 0 |
| mz.MicroGodMelee 1 | 7.5 | 6.4% | 0 |
| skm.butterfly 1.0 | 9.0 | 3.9% | 0 |
| kawigi.sbf.FloodSonnet 0.9 | 10.0 | 3.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 64.7 | 80.0 | 4 / 20 | 2344 |
| 2 | 2 | 65.8 | 80.6 | 5 / 20 | 2529 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 15 | 27% |
| voidious.Diamond 1.8.28 | 4 | 50% |
| sgp.JollyNinja 3.53 | 2 | 100% |
| lorneswork.Predator 1.0 | 1 | 100% |

Hadur died in 31 of 40 rounds, at a mean tick of 1441. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 13 | 42% | 18 |
| voidious.Diamond 1.8.28 | 10 | 32% | 12 |
| simonton.nano.WeekendObsession_Melee 1.0 | 5 | 16% | 6 |
| lorneswork.Predator 1.0 | 2 | 6% | 2 |
| mz.MicroGodMelee 1 | 1 | 3% | 1 |
| sgp.JollyNinja 3.53 | 0 | 0% | 1 |

Posture (Hadur's M records, 40 rounds): 29120 melee ticks, 32241 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 55 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 40 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 8784 sent, 7735 reached their opponent, 1138 virtual hits (14.7% of those reached).

## Melee bench: F02

hadur117.Hadur 3.27lk against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3081101. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 25 over 2 battles (12.5 per battle, most in one battle 15). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 65.7 | 80.3 | 9 / 40 | 2.78 | 16.4% | 5011 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 19.1% | 23 |
| hadur117.Hadur 3.27lk | 2.0 | 16.4% | 9 |
| lrem.micro.SpikeSoldier 0.4 | 3.5 | 10.5% | 1 |
| pulsar.PulsarMax 0.8.9 | 3.5 | 11.6% | 6 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 5.0 | 9.7% | 0 |
| com.cohesiva.robocode.ManOwaR 1.0 | 6.0 | 9.5% | 0 |
| Noran.BitchingElk 0.054 | 7.5 | 7.6% | 1 |
| sch.Simone 0.3d | 8.0 | 7.1% | 0 |
| fnc.bandit.Bandit 5.2.0 | 8.5 | 6.7% | 0 |
| stelo.PatternRobot 1.0 | 10.0 | 1.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 66.0 | 78.9 | 6 / 20 | 2518 |
| 2 | 2 | 65.5 | 81.7 | 3 / 20 | 2493 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 15 | 13% |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 3 | 100% |
| com.cohesiva.robocode.ManOwaR 1.0 | 3 | 100% |
| pulsar.PulsarMax 0.8.9 | 2 | 0% |
| sch.Simone 0.3d | 1 | 100% |
| lrem.micro.SpikeSoldier 0.4 | 1 | 0% |

Hadur died in 31 of 40 rounds, at a mean tick of 1174. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 16 | 52% | 19 |
| pulsar.PulsarMax 0.8.9 | 5 | 16% | 5 |
| lrem.micro.SpikeSoldier 0.4 | 4 | 13% | 4 |
| com.cohesiva.robocode.ManOwaR 1.0 | 2 | 6% | 4 |
| sch.Simone 0.3d | 2 | 6% | 3 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 1 | 3% | 4 |
| Noran.BitchingElk 0.054 | 1 | 3% | 1 |

Posture (Hadur's M records, 40 rounds): 31207 melee ticks, 18330 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 56 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 56 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 10794 sent, 9814 reached their opponent, 1356 virtual hits (13.8% of those reached).

## Melee bench: F03

hadur117.Hadur 3.27lk against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3068601. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 23 over 2 battles (11.5 per battle, most in one battle 13). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.0 | 87.5 | 12 / 40 | 2.13 | 17.7% | 5845 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 21.3% | 27 |
| hadur117.Hadur 3.27lk | 2.0 | 17.7% | 12 |
| radnor.DoctorBob 1.42 | 4.0 | 12.4% | 1 |
| kawigi.nano.Lib 1.0 | 4.0 | 10.7% | 0 |
| vuen.Cake 2.51 | 4.0 | 10.7% | 0 |
| adt.Ar1 2.1 | 7.0 | 6.2% | 0 |
| oa.weak.FlyMk1 0.1 | 7.0 | 5.7% | 0 |
| urdos.URDOS 1.3 | 7.0 | 6.0% | 0 |
| ghent.ArthurPanzergon 1.0.0 | 9.5 | 4.7% | 0 |
| bwbaugh.nano.Tirunculus 0.0.0a | 9.5 | 4.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 69.0 | 90.0 | 8 / 20 | 2960 |
| 2 | 2 | 66.9 | 85.0 | 4 / 20 | 2885 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 32 | 31% |
| radnor.DoctorBob 1.42 | 2 | 50% |
| kawigi.nano.Lib 1.0 | 1 | 100% |

Hadur died in 28 of 40 rounds, at a mean tick of 3504. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 20 | 71% | 30 |
| radnor.DoctorBob 1.42 | 4 | 14% | 5 |
| vuen.Cake 2.51 | 2 | 7% | 3 |
| bwbaugh.nano.Tirunculus 0.0.0a | 2 | 7% | 2 |

Posture (Hadur's M records, 40 rounds): 26183 melee ticks, 111189 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 45 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 34 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 7562 sent, 6528 reached their opponent, 1192 virtual hits (18.3% of those reached).

## Melee bench: F05

hadur117.Hadur 3.27lk against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3043266. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 22 over 2 battles (11.0 per battle, most in one battle 15). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 60.4 | 65.6 | 4 / 40 | 4.10 | 12.8% | 4004 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 17.5% | 17 |
| justin.DemonicRage 3.4 | 2.5 | 15.2% | 3 |
| cb.fire.Firestarter 2.0f | 2.5 | 14.2% | 10 |
| wompi.Numbat 2.1 | 4.5 | 12.8% | 4 |
| hadur117.Hadur 3.27lk | 4.5 | 12.8% | 4 |
| ms.Ares 0.19 | 6.5 | 8.6% | 0 |
| axeBots.HataMoto 3.09 | 6.5 | 8.8% | 3 |
| supersample.SuperBoxBot 1.0 | 8.0 | 4.2% | 0 |
| davidalves.net.DuelistMicroMelee 1.4 | 9.0 | 3.2% | 0 |
| Queens_teamrobot.UltraRazor 1.0 | 10.0 | 2.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 5 | 60.2 | 64.4 | 2 / 20 | 1887 |
| 2 | 4 | 60.5 | 66.7 | 2 / 20 | 2117 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| justin.DemonicRage 3.4 | 4 | 75% |
| aaa.r.ScalarR 0.005g.047 | 3 | 33% |
| cb.fire.Firestarter 2.0f | 2 | 0% |

Hadur died in 37 of 40 rounds, at a mean tick of 889. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 11 | 30% | 13 |
| wompi.Numbat 2.1 | 7 | 19% | 7 |
| cb.fire.Firestarter 2.0f | 6 | 16% | 6 |
| justin.DemonicRage 3.4 | 5 | 14% | 6 |
| axeBots.HataMoto 3.09 | 4 | 11% | 4 |
| ms.Ares 0.19 | 2 | 5% | 2 |
| supersample.SuperBoxBot 1.0 | 1 | 3% | 2 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 40 rounds): 25748 melee ticks, 10783 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 74 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 74 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 8675 sent, 7664 reached their opponent, 1109 virtual hits (14.5% of those reached).

## Melee bench: F06

hadur117.Hadur 3.27lk against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3099343. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 35 over 2 battles (17.5 per battle, most in one battle 19). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 65.8 | 79.7 | 10 / 40 | 2.83 | 16.3% | 4871 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 20.1% | 27 |
| hadur117.Hadur 3.27lk | 2.0 | 16.3% | 10 |
| jekl.StoneGhost 0.7 | 3.0 | 12.8% | 0 |
| origin.SleepSiphon 1.7b | 4.0 | 11.9% | 0 |
| mld.Wisdom 1.0 | 5.5 | 9.0% | 1 |
| pe.minimelee.SandboxMiniMelee 1.1 | 5.5 | 9.1% | 2 |
| gg.Wolverine 2.0 | 7.0 | 7.4% | 0 |
| ers.nano.hawk.HawkLA 3.0m | 8.0 | 6.5% | 0 |
| DBall.NUKE 0.1 | 9.0 | 4.1% | 0 |
| spinnercat.Omen 1.0 | 10.0 | 2.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 65.1 | 77.2 | 4 / 20 | 2453 |
| 2 | 2 | 66.6 | 82.2 | 6 / 20 | 2418 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 18 | 28% |
| jekl.StoneGhost 0.7 | 4 | 100% |
| mld.Wisdom 1.0 | 1 | 0% |
| origin.SleepSiphon 1.7b | 1 | 100% |
| pe.minimelee.SandboxMiniMelee 1.1 | 1 | 0% |

Hadur died in 30 of 40 rounds, at a mean tick of 1495. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 15 | 50% | 20 |
| jekl.StoneGhost 0.7 | 7 | 23% | 10 |
| origin.SleepSiphon 1.7b | 3 | 10% | 5 |
| pe.minimelee.SandboxMiniMelee 1.1 | 2 | 7% | 2 |
| mld.Wisdom 1.0 | 2 | 7% | 2 |
| ers.nano.hawk.HawkLA 3.0m | 1 | 3% | 1 |

Posture (Hadur's M records, 40 rounds): 27235 melee ticks, 39534 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 31 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 31 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 8355 sent, 7363 reached their opponent, 1070 virtual hits (14.5% of those reached).

## Melee bench: F07

hadur117.Hadur 3.27lk against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3061541. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 26 over 2 battles (13.0 per battle, most in one battle 15). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.1 | 90.0 | 12 / 40 | 1.90 | 18.6% | 5850 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 21.1% | 25 |
| hadur117.Hadur 3.27lk | 2.0 | 18.6% | 12 |
| rtk.Tachikoma 1.0 | 3.5 | 13.1% | 2 |
| rsalesc.melee.Monk 0.3.6c | 3.5 | 12.5% | 1 |
| oog.melee.CapuletDroid 1.1 | 5.0 | 9.5% | 0 |
| franzor.Lizt 1.3.1 | 6.0 | 8.0% | 0 |
| lrem.micro.MoggFanatic 0.2 | 7.5 | 6.8% | 0 |
| exauge.GateKeeper 1.1.121g | 7.5 | 6.6% | 0 |
| skm.PateranBotlock2 1.0 | 9.0 | 3.0% | 0 |
| drd.Dreadknoght 0.9 | 10.0 | 0.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 70.5 | 91.1 | 8 / 20 | 2873 |
| 2 | 2 | 69.7 | 88.9 | 4 / 20 | 2977 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 31 | 26% |
| rtk.Tachikoma 1.0 | 4 | 50% |
| rsalesc.melee.Monk 0.3.6c | 2 | 100% |

Hadur died in 28 of 40 rounds, at a mean tick of 2282. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 25 | 89% | 33 |
| rtk.Tachikoma 1.0 | 3 | 11% | 3 |
| rsalesc.melee.Monk 0.3.6c | 0 | 0% | 2 |
| exauge.GateKeeper 1.1.121g | 0 | 0% | 1 |

Posture (Hadur's M records, 40 rounds): 31852 melee ticks, 58583 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 39 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 39 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 9926 sent, 8907 reached their opponent, 1353 virtual hits (15.2% of those reached).

## Melee bench: F08

hadur117.Hadur 3.27lk against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3121776. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 44 over 2 battles (22.0 per battle, most in one battle 26). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.4 | 83.1 | 14 / 40 | 2.53 | 17.0% | 4910 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 19.1% | 21 |
| hadur117.Hadur 3.27lk | 2.0 | 17.0% | 14 |
| Krabb.sliNk.Garm 0.9u | 3.0 | 12.3% | 4 |
| tm.Yuugao 1.0 | 4.5 | 10.6% | 1 |
| shrub.Vapour v159 | 5.5 | 8.6% | 0 |
| jwst.DAD.DarkAndDarker 1.1 | 6.5 | 7.6% | 0 |
| m3thos.Eva00 1.1 | 7.0 | 7.6% | 0 |
| com.spp.robocode.MostlyHarmless 010 | 7.0 | 7.8% | 0 |
| qualidafial.MajorDick 1.0.1 | 8.5 | 5.5% | 0 |
| zyx.nano.BacillusComma 1.0 | 10.0 | 4.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 66.1 | 83.9 | 5 / 20 | 2336 |
| 2 | 2 | 66.7 | 82.2 | 9 / 20 | 2574 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 20 | 40% |
| tm.Yuugao 1.0 | 4 | 100% |
| Krabb.sliNk.Garm 0.9u | 2 | 0% |
| com.spp.robocode.MostlyHarmless 010 | 1 | 100% |
| qualidafial.MajorDick 1.0.1 | 1 | 100% |

Hadur died in 26 of 40 rounds, at a mean tick of 1681. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 13 | 50% | 21 |
| Krabb.sliNk.Garm 0.9u | 4 | 15% | 4 |
| tm.Yuugao 1.0 | 3 | 12% | 6 |
| jwst.DAD.DarkAndDarker 1.1 | 2 | 8% | 2 |
| m3thos.Eva00 1.1 | 1 | 4% | 2 |
| com.spp.robocode.MostlyHarmless 010 | 1 | 4% | 2 |
| shrub.Vapour v159 | 1 | 4% | 2 |
| qualidafial.MajorDick 1.0.1 | 1 | 4% | 1 |

Posture (Hadur's M records, 40 rounds): 27618 melee ticks, 50610 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 47 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 47 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 9020 sent, 8020 reached their opponent, 1179 virtual hits (14.7% of those reached).

## Melee bench: F09

hadur117.Hadur 3.27lk against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3075183. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 38 over 2 battles (19.0 per battle, most in one battle 22). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 64.6 | 73.1 | 7 / 40 | 3.43 | 14.8% | 4315 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 21.3% | 29 |
| positive.Portia 1.26e | 2.5 | 15.4% | 3 |
| hadur117.Hadur 3.27lk | 2.5 | 14.8% | 7 |
| kc.micro.Figment 1.0 | 4.0 | 12.9% | 0 |
| yagami.Tidus 0.11 | 5.0 | 9.8% | 0 |
| mc2.enemy.Original 0.9 | 6.0 | 8.5% | 1 |
| step.nanoPri 1.0 | 7.5 | 6.1% | 0 |
| dft.Calliope 5.6 | 7.5 | 6.5% | 0 |
| robar.nano.Assertive_Melee 0.2 | 9.0 | 4.4% | 0 |
| pedersen.Grishnakh 1.0 | 10.0 | 0.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 3 | 62.8 | 68.9 | 2 / 20 | 1971 |
| 2 | 2 | 66.5 | 77.2 | 5 / 20 | 2344 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 14 | 21% |
| kc.micro.Figment 1.0 | 4 | 100% |

Hadur died in 33 of 40 rounds, at a mean tick of 1130. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 14 | 42% | 18 |
| kc.micro.Figment 1.0 | 7 | 21% | 10 |
| positive.Portia 1.26e | 5 | 15% | 5 |
| yagami.Tidus 0.11 | 3 | 9% | 3 |
| mc2.enemy.Original 0.9 | 2 | 6% | 2 |
| robar.nano.Assertive_Melee 0.2 | 1 | 3% | 1 |
| dft.Calliope 5.6 | 1 | 3% | 1 |

Posture (Hadur's M records, 40 rounds): 30773 melee ticks, 16971 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 32 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 32 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 9426 sent, 8433 reached their opponent, 1244 virtual hits (14.8% of those reached).

## Melee bench: F10

hadur117.Hadur 3.27lk against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3092923. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 29 over 2 battles (14.5 per battle, most in one battle 15). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.9 | 88.9 | 11 / 40 | 2.00 | 17.6% | 5465 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 20.8% | 28 |
| hadur117.Hadur 3.27lk | 2.0 | 17.6% | 11 |
| DTF.Kludgy 1.2b | 3.0 | 12.0% | 2 |
| ne.Chimera 1.2 | 4.5 | 11.1% | 0 |
| ejb.Polaris 1.0.1 | 4.5 | 10.3% | 0 |
| tvv.micro.Antares 1.1.1 | 6.5 | 7.5% | 0 |
| vStar.RAFzilla 2.15 | 6.5 | 8.4% | 0 |
| kurios.DOSexe .9b | 8.0 | 4.7% | 0 |
| sam.Samspin 1.0 | 9.0 | 4.2% | 0 |
| Grystrion.RandomTrackerNOREV 1.0 | 10.0 | 3.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 67.4 | 88.3 | 6 / 20 | 2657 |
| 2 | 2 | 68.5 | 89.4 | 5 / 20 | 2808 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 32 | 28% |
| DTF.Kludgy 1.2b | 2 | 100% |

Hadur died in 30 of 40 rounds, at a mean tick of 2431. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 25 | 83% | 34 |
| DTF.Kludgy 1.2b | 2 | 7% | 4 |
| tvv.micro.Antares 1.1.1 | 1 | 3% | 1 |
| vStar.RAFzilla 2.15 | 1 | 3% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 40 rounds): 29442 melee ticks, 69308 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 33 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 33 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 9010 sent, 8048 reached their opponent, 1211 virtual hits (15.0% of those reached).

## Melee bench: F11

hadur117.Hadur 3.27lk against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3089605. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 23 over 2 battles (11.5 per battle, most in one battle 15). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 63.7 | 75.6 | 8 / 40 | 3.20 | 15.1% | 4466 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 18.6% | 22 |
| rz.Aleph 0.34 | 2.5 | 15.0% | 6 |
| hadur117.Hadur 3.27lk | 2.5 | 15.1% | 8 |
| djc.DynaBot 0.1.1 | 4.5 | 10.3% | 1 |
| cx.mini.Nimrod 0.55 | 5.0 | 9.8% | 3 |
| rdt199.Warlord 0.73 | 6.0 | 8.4% | 0 |
| br2.MobyDickBot 1.6 | 6.5 | 7.9% | 0 |
| uji.YellohFellah 1.0 | 8.5 | 5.9% | 0 |
| KiraNL.Chupacabra 0.4 | 8.5 | 6.0% | 0 |
| stelo.MirrorNano 1.3 | 10.0 | 2.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 3 | 63.4 | 75.6 | 4 / 20 | 2195 |
| 2 | 2 | 64.0 | 75.6 | 4 / 20 | 2271 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 6 | 50% |
| rz.Aleph 0.34 | 2 | 100% |
| br2.MobyDickBot 1.6 | 1 | 100% |
| uji.YellohFellah 1.0 | 1 | 100% |
| djc.DynaBot 0.1.1 | 1 | 100% |

Hadur died in 32 of 40 rounds, at a mean tick of 923. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rz.Aleph 0.34 | 12 | 38% | 14 |
| aaa.r.ScalarR 0.005g.047 | 8 | 25% | 10 |
| rdt199.Warlord 0.73 | 6 | 19% | 7 |
| djc.DynaBot 0.1.1 | 3 | 9% | 5 |
| cx.mini.Nimrod 0.55 | 2 | 6% | 2 |
| br2.MobyDickBot 1.6 | 1 | 3% | 2 |

Posture (Hadur's M records, 40 rounds): 30539 melee ticks, 10218 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 43 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 43 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 9973 sent, 8984 reached their opponent, 1122 virtual hits (12.5% of those reached).

## Melee bench: F12

hadur117.Hadur 3.27lk against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3048210. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 34 over 2 battles (17.0 per battle, most in one battle 20). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 65.0 | 78.6 | 16 / 40 | 2.93 | 16.2% | 4233 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27lk | 1.5 | 16.2% | 16 |
| aaa.r.ScalarR 0.005g.047 | 1.5 | 17.8% | 21 |
| darkcanuck.Leon 1.01 | 3.5 | 12.1% | 0 |
| nat.PallasHawk 1.0 | 4.0 | 11.8% | 3 |
| bts.wiki.RipCurl 0.9b | 4.5 | 10.5% | 1 |
| brainfade.melee.Genghis 0.36 | 6.0 | 8.3% | 0 |
| jrm.Test0 1.0 | 7.0 | 7.5% | 0 |
| cs.sheldor.Talon 1.1 | 8.0 | 6.5% | 0 |
| stuff.Vlad 0.1 | 9.0 | 5.1% | 0 |
| jp.Perpy 16.0 | 10.0 | 4.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 66.7 | 86.1 | 9 / 20 | 2167 |
| 2 | 2 | 63.2 | 71.1 | 7 / 20 | 2066 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 14 | 57% |
| darkcanuck.Leon 1.01 | 4 | 100% |
| brainfade.melee.Genghis 0.36 | 3 | 100% |
| nat.PallasHawk 1.0 | 2 | 50% |

Hadur died in 26 of 40 rounds, at a mean tick of 1100. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 10 | 38% | 17 |
| bts.wiki.RipCurl 0.9b | 5 | 19% | 5 |
| jrm.Test0 1.0 | 3 | 12% | 5 |
| nat.PallasHawk 1.0 | 3 | 12% | 3 |
| darkcanuck.Leon 1.01 | 2 | 8% | 6 |
| jp.Perpy 16.0 | 1 | 4% | 1 |
| stuff.Vlad 0.1 | 1 | 4% | 1 |
| brainfade.melee.Genghis 0.36 | 0 | 0% | 2 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 40 rounds): 26567 melee ticks, 27733 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 40 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 40 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 8631 sent, 7571 reached their opponent, 1087 virtual hits (14.4% of those reached).

## Melee bench: F13

hadur117.Hadur 3.27lk against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3082217. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 40 over 2 battles (20.0 per battle, most in one battle 24). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 63.0 | 76.7 | 9 / 40 | 3.10 | 14.8% | 4223 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 17.0% | 20 |
| hadur117.Hadur 3.27lk | 2.0 | 14.8% | 9 |
| ags.Glacier 0.2.11 | 3.0 | 14.1% | 3 |
| mn.Combat 3.25.0 | 4.0 | 12.7% | 5 |
| shinh.Entangled 0.3 | 5.0 | 10.9% | 3 |
| gh.micro.Gruweltje 0.7 | 6.0 | 9.9% | 1 |
| apc.Colossus2 0.17 | 7.5 | 6.6% | 0 |
| stelo.Wang 1.0 | 7.5 | 6.3% | 0 |
| ayk.WallHugger 1.0 | 9.5 | 3.3% | 0 |
| maribo.FollowFire 1 | 9.5 | 4.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 62.9 | 76.7 | 4 / 20 | 2083 |
| 2 | 2 | 63.2 | 76.7 | 5 / 20 | 2140 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 10 | 40% |
| shinh.Entangled 0.3 | 4 | 50% |
| ags.Glacier 0.2.11 | 3 | 67% |
| mn.Combat 3.25.0 | 2 | 50% |

Hadur died in 32 of 40 rounds, at a mean tick of 933. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 8 | 25% | 13 |
| shinh.Entangled 0.3 | 7 | 22% | 9 |
| ags.Glacier 0.2.11 | 6 | 19% | 6 |
| mn.Combat 3.25.0 | 5 | 16% | 6 |
| gh.micro.Gruweltje 0.7 | 3 | 9% | 3 |
| stelo.Wang 1.0 | 1 | 3% | 2 |
| maribo.FollowFire 1 | 1 | 3% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 40 rounds): 27718 melee ticks, 19176 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 64 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 64 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 8283 sent, 7263 reached their opponent, 1045 virtual hits (14.4% of those reached).

