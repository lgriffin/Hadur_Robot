# Bench suite: ns.txt

## Melee bench: F01

hadur117.Hadur 3.27lo against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3048089. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 29 over 2 battles (14.5 per battle, most in one battle 17). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.1 | 84.4 | 14 / 40 | 2.40 | 17.1% | 5140 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.5 | 17.7% | 12 |
| hadur117.Hadur 3.27lo | 2.0 | 17.1% | 14 |
| voidious.Diamond 1.8.28 | 2.5 | 16.6% | 12 |
| sgp.JollyNinja 3.53 | 4.0 | 10.9% | 2 |
| simonton.nano.WeekendObsession_Melee 1.0 | 5.0 | 9.1% | 0 |
| lorneswork.Predator 1.0 | 6.0 | 8.2% | 0 |
| adt.Ar2 1.0 | 7.5 | 6.6% | 0 |
| mz.MicroGodMelee 1 | 7.5 | 6.6% | 0 |
| kawigi.sbf.FloodSonnet 0.9 | 9.0 | 4.3% | 0 |
| skm.butterfly 1.0 | 10.0 | 2.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 3 | 65.9 | 81.7 | 6 / 20 | 2403 |
| 2 | 1 | 68.2 | 87.2 | 8 / 20 | 2737 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 14 | 50% |
| voidious.Diamond 1.8.28 | 10 | 40% |
| sgp.JollyNinja 3.53 | 4 | 75% |

Hadur died in 28 of 40 rounds, at a mean tick of 1450. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| voidious.Diamond 1.8.28 | 12 | 43% | 18 |
| aaa.r.ScalarR 0.005g.047 | 11 | 39% | 17 |
| sgp.JollyNinja 3.53 | 4 | 14% | 4 |
| kawigi.sbf.FloodSonnet 0.9 | 1 | 4% | 1 |

Posture (Hadur's M records, 40 rounds): 30919 melee ticks, 41286 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 27 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 27 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 8891 sent, 7891 reached their opponent, 1245 virtual hits (15.8% of those reached).

## Melee bench: F02

hadur117.Hadur 3.27lo against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3045233. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 25 over 2 battles (12.5 per battle, most in one battle 17). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.2 | 80.0 | 13 / 40 | 2.80 | 16.7% | 5027 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 19.4% | 22 |
| hadur117.Hadur 3.27lo | 2.0 | 16.7% | 13 |
| pulsar.PulsarMax 0.8.9 | 3.5 | 12.0% | 3 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 3.5 | 11.0% | 1 |
| lrem.micro.SpikeSoldier 0.4 | 5.0 | 9.8% | 1 |
| com.cohesiva.robocode.ManOwaR 1.0 | 6.0 | 8.6% | 0 |
| Noran.BitchingElk 0.054 | 7.0 | 8.2% | 0 |
| sch.Simone 0.3d | 8.0 | 6.0% | 0 |
| fnc.bandit.Bandit 5.2.0 | 9.0 | 5.5% | 0 |
| stelo.PatternRobot 1.0 | 10.0 | 2.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 66.0 | 78.9 | 8 / 20 | 2413 |
| 2 | 2 | 66.3 | 81.1 | 5 / 20 | 2614 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 17 | 24% |
| pulsar.PulsarMax 0.8.9 | 4 | 75% |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 3 | 100% |
| sch.Simone 0.3d | 1 | 100% |
| lrem.micro.SpikeSoldier 0.4 | 1 | 100% |
| Noran.BitchingElk 0.054 | 1 | 100% |

Hadur died in 27 of 40 rounds, at a mean tick of 1427. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 16 | 59% | 20 |
| pulsar.PulsarMax 0.8.9 | 5 | 19% | 8 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 2 | 7% | 5 |
| com.cohesiva.robocode.ManOwaR 1.0 | 2 | 7% | 3 |
| sch.Simone 0.3d | 1 | 4% | 2 |
| lrem.micro.SpikeSoldier 0.4 | 1 | 4% | 2 |

Posture (Hadur's M records, 40 rounds): 32795 melee ticks, 23785 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 34 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 34 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 11043 sent, 10053 reached their opponent, 1420 virtual hits (14.1% of those reached).

## Melee bench: F03

hadur117.Hadur 3.27lo against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3046377. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 25 over 2 battles (12.5 per battle, most in one battle 18). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.3 | 86.4 | 4 / 40 | 2.23 | 16.5% | 5285 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 22.8% | 36 |
| hadur117.Hadur 3.27lo | 2.0 | 16.5% | 4 |
| radnor.DoctorBob 1.42 | 3.5 | 11.4% | 0 |
| kawigi.nano.Lib 1.0 | 3.5 | 11.2% | 0 |
| vuen.Cake 2.51 | 5.0 | 9.9% | 0 |
| adt.Ar1 2.1 | 6.0 | 7.2% | 0 |
| urdos.URDOS 1.3 | 7.5 | 6.2% | 0 |
| oa.weak.FlyMk1 0.1 | 8.5 | 5.5% | 0 |
| bwbaugh.nano.Tirunculus 0.0.0a | 8.5 | 4.8% | 0 |
| ghent.ArthurPanzergon 1.0.0 | 9.5 | 4.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 67.2 | 87.2 | 2 / 20 | 2922 |
| 2 | 2 | 65.3 | 85.6 | 2 / 20 | 2363 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 34 | 9% |
| radnor.DoctorBob 1.42 | 1 | 100% |

Hadur died in 36 of 40 rounds, at a mean tick of 2469. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 31 | 86% | 34 |
| radnor.DoctorBob 1.42 | 2 | 6% | 3 |
| bwbaugh.nano.Tirunculus 0.0.0a | 1 | 3% | 1 |
| oa.weak.FlyMk1 0.1 | 1 | 3% | 1 |
| vuen.Cake 2.51 | 1 | 3% | 1 |

Posture (Hadur's M records, 39 rounds): 25483 melee ticks, 74377 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 49 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (39 rounds): longest scan gap while four or more were alive 49 ticks (39 rounds over 8); rounds whose longest gap at any count was over 8: 39; robots dropped as dead without a death event: 0.

Targeting waves (39 rounds): 7359 sent, 6400 reached their opponent, 1158 virtual hits (18.1% of those reached).

## Melee bench: F05

hadur117.Hadur 3.27lo against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3113200. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 17 over 2 battles (8.5 per battle, most in one battle 10). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 60.5 | 68.3 | 2 / 40 | 3.85 | 12.9% | 3685 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 18.6% | 20 |
| cb.fire.Firestarter 2.0f | 2.0 | 16.1% | 13 |
| justin.DemonicRage 3.4 | 3.0 | 14.3% | 6 |
| hadur117.Hadur 3.27lo | 4.0 | 12.9% | 2 |
| wompi.Numbat 2.1 | 5.0 | 10.3% | 0 |
| axeBots.HataMoto 3.09 | 6.0 | 9.1% | 0 |
| ms.Ares 0.19 | 7.0 | 8.2% | 0 |
| supersample.SuperBoxBot 1.0 | 8.0 | 4.3% | 0 |
| davidalves.net.DuelistMicroMelee 1.4 | 9.0 | 3.5% | 0 |
| Queens_teamrobot.UltraRazor 1.0 | 10.0 | 2.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 4 | 60.4 | 68.3 | 1 / 20 | 1797 |
| 2 | 4 | 60.6 | 68.3 | 1 / 20 | 1888 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| cb.fire.Firestarter 2.0f | 5 | 40% |
| aaa.r.ScalarR 0.005g.047 | 4 | 0% |
| justin.DemonicRage 3.4 | 1 | 0% |

Hadur died in 38 of 40 rounds, at a mean tick of 907. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| cb.fire.Firestarter 2.0f | 11 | 29% | 13 |
| aaa.r.ScalarR 0.005g.047 | 10 | 26% | 10 |
| justin.DemonicRage 3.4 | 8 | 21% | 8 |
| wompi.Numbat 2.1 | 5 | 13% | 5 |
| axeBots.HataMoto 3.09 | 2 | 5% | 2 |
| ms.Ares 0.19 | 1 | 3% | 1 |
| davidalves.net.DuelistMicroMelee 1.4 | 1 | 3% | 1 |

Posture (Hadur's M records, 40 rounds): 26883 melee ticks, 14710 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 65 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 65 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 8693 sent, 7650 reached their opponent, 1018 virtual hits (13.3% of those reached).

## Melee bench: F06

hadur117.Hadur 3.27lo against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3201261. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 33 over 2 battles (16.5 per battle, most in one battle 17). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.0 | 84.7 | 9 / 40 | 2.38 | 17.1% | 5321 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 20.5% | 30 |
| hadur117.Hadur 3.27lo | 2.0 | 17.1% | 9 |
| jekl.StoneGhost 0.7 | 3.0 | 12.3% | 1 |
| origin.SleepSiphon 1.7b | 4.0 | 10.6% | 1 |
| mld.Wisdom 1.0 | 5.5 | 9.1% | 0 |
| pe.minimelee.SandboxMiniMelee 1.1 | 5.5 | 9.8% | 0 |
| gg.Wolverine 2.0 | 7.5 | 5.8% | 0 |
| ers.nano.hawk.HawkLA 3.0m | 7.5 | 6.3% | 0 |
| DBall.NUKE 0.1 | 9.5 | 4.3% | 0 |
| spinnercat.Omen 1.0 | 9.5 | 4.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 65.5 | 80.6 | 3 / 20 | 2389 |
| 2 | 2 | 68.4 | 88.9 | 6 / 20 | 2932 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 25 | 24% |
| jekl.StoneGhost 0.7 | 3 | 67% |
| pe.minimelee.SandboxMiniMelee 1.1 | 1 | 100% |

Hadur died in 32 of 40 rounds, at a mean tick of 1932. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 20 | 63% | 26 |
| origin.SleepSiphon 1.7b | 5 | 16% | 5 |
| jekl.StoneGhost 0.7 | 3 | 9% | 3 |
| pe.minimelee.SandboxMiniMelee 1.1 | 2 | 6% | 3 |
| gg.Wolverine 2.0 | 1 | 3% | 2 |
| DBall.NUKE 0.1 | 0 | 0% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 40 rounds): 28402 melee ticks, 53610 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 41 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 41 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 8276 sent, 7323 reached their opponent, 1143 virtual hits (15.6% of those reached).

## Melee bench: F07

hadur117.Hadur 3.27lo against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3040899. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 21 over 2 battles (10.5 per battle, most in one battle 11). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.7 | 89.4 | 14 / 40 | 1.95 | 18.2% | 5328 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 20.5% | 24 |
| hadur117.Hadur 3.27lo | 2.0 | 18.2% | 14 |
| rtk.Tachikoma 1.0 | 3.5 | 13.3% | 1 |
| rsalesc.melee.Monk 0.3.6c | 3.5 | 13.9% | 1 |
| oog.melee.CapuletDroid 1.1 | 5.0 | 10.4% | 0 |
| franzor.Lizt 1.3.1 | 6.0 | 7.6% | 0 |
| lrem.micro.MoggFanatic 0.2 | 7.0 | 6.7% | 0 |
| exauge.GateKeeper 1.1.121g | 8.0 | 5.8% | 0 |
| skm.PateranBotlock2 1.0 | 9.0 | 3.2% | 0 |
| drd.Dreadknoght 0.9 | 10.0 | 0.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 70.2 | 91.7 | 8 / 20 | 2702 |
| 2 | 2 | 69.2 | 87.2 | 6 / 20 | 2626 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 22 | 23% |
| rsalesc.melee.Monk 0.3.6c | 7 | 86% |
| rtk.Tachikoma 1.0 | 3 | 67% |
| franzor.Lizt 1.3.1 | 1 | 100% |

Hadur died in 26 of 40 rounds, at a mean tick of 2000. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 20 | 77% | 26 |
| rtk.Tachikoma 1.0 | 3 | 12% | 5 |
| rsalesc.melee.Monk 0.3.6c | 2 | 8% | 8 |
| oog.melee.CapuletDroid 1.1 | 1 | 4% | 1 |

Posture (Hadur's M records, 40 rounds): 34403 melee ticks, 48824 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 72 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 72 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 10127 sent, 9108 reached their opponent, 1374 virtual hits (15.1% of those reached).

## Melee bench: F08

hadur117.Hadur 3.27lo against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3036308. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 24 over 2 battles (12.0 per battle, most in one battle 15). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 65.5 | 81.7 | 9 / 40 | 2.65 | 16.3% | 4610 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 20.2% | 25 |
| hadur117.Hadur 3.27lo | 2.0 | 16.3% | 9 |
| tm.Yuugao 1.0 | 3.5 | 11.3% | 1 |
| Krabb.sliNk.Garm 0.9u | 4.0 | 11.6% | 4 |
| shrub.Vapour v159 | 4.5 | 9.8% | 1 |
| jwst.DAD.DarkAndDarker 1.1 | 7.0 | 8.1% | 0 |
| com.spp.robocode.MostlyHarmless 010 | 7.0 | 7.3% | 0 |
| m3thos.Eva00 1.1 | 7.0 | 7.4% | 0 |
| qualidafial.MajorDick 1.0.1 | 9.0 | 4.6% | 0 |
| zyx.nano.BacillusComma 1.0 | 10.0 | 3.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 65.1 | 81.7 | 4 / 20 | 2230 |
| 2 | 2 | 66.0 | 81.7 | 5 / 20 | 2380 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 20 | 20% |
| Krabb.sliNk.Garm 0.9u | 4 | 75% |
| tm.Yuugao 1.0 | 1 | 100% |
| shrub.Vapour v159 | 1 | 100% |

Hadur died in 31 of 40 rounds, at a mean tick of 1895. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 21 | 68% | 25 |
| Krabb.sliNk.Garm 0.9u | 3 | 10% | 7 |
| tm.Yuugao 1.0 | 2 | 6% | 3 |
| shrub.Vapour v159 | 2 | 6% | 2 |
| jwst.DAD.DarkAndDarker 1.1 | 2 | 6% | 2 |
| zyx.nano.BacillusComma 1.0 | 1 | 3% | 1 |

Posture (Hadur's M records, 40 rounds): 26745 melee ticks, 44593 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 50 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 50 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 1.

Targeting waves (40 rounds): 8906 sent, 7929 reached their opponent, 1196 virtual hits (15.1% of those reached).

## Melee bench: F09

hadur117.Hadur 3.27lo against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3043307. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 17 over 2 battles (8.5 per battle, most in one battle 10). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.9 | 80.0 | 10 / 40 | 2.80 | 16.5% | 4814 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 19.5% | 24 |
| positive.Portia 1.26e | 2.5 | 15.5% | 6 |
| hadur117.Hadur 3.27lo | 2.5 | 16.5% | 10 |
| kc.micro.Figment 1.0 | 4.0 | 11.5% | 0 |
| mc2.enemy.Original 0.9 | 5.5 | 9.4% | 0 |
| yagami.Tidus 0.11 | 5.5 | 9.3% | 0 |
| dft.Calliope 5.6 | 7.5 | 6.9% | 0 |
| step.nanoPri 1.0 | 7.5 | 6.3% | 0 |
| robar.nano.Assertive_Melee 0.2 | 9.0 | 4.5% | 0 |
| pedersen.Grishnakh 1.0 | 10.0 | 0.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 3 | 66.6 | 77.2 | 6 / 20 | 2435 |
| 2 | 2 | 67.2 | 82.8 | 4 / 20 | 2379 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 14 | 14% |
| positive.Portia 1.26e | 4 | 50% |
| kc.micro.Figment 1.0 | 3 | 100% |
| mc2.enemy.Original 0.9 | 2 | 100% |
| yagami.Tidus 0.11 | 1 | 100% |

Hadur died in 30 of 40 rounds, at a mean tick of 1093. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 16 | 53% | 18 |
| positive.Portia 1.26e | 4 | 13% | 6 |
| yagami.Tidus 0.11 | 4 | 13% | 5 |
| mc2.enemy.Original 0.9 | 3 | 10% | 5 |
| kc.micro.Figment 1.0 | 3 | 10% | 5 |
| robar.nano.Assertive_Melee 0.2 | 0 | 0% | 1 |

Posture (Hadur's M records, 40 rounds): 30973 melee ticks, 18138 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 49 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 49 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 9618 sent, 8636 reached their opponent, 1251 virtual hits (14.5% of those reached).

## Melee bench: F10

hadur117.Hadur 3.27lo against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3050675. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 30 over 2 battles (15.0 per battle, most in one battle 16). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.0 | 87.5 | 14 / 40 | 2.13 | 18.3% | 5940 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 20.7% | 25 |
| hadur117.Hadur 3.27lo | 2.0 | 18.3% | 14 |
| DTF.Kludgy 1.2b | 3.5 | 11.5% | 1 |
| ne.Chimera 1.2 | 4.0 | 10.8% | 0 |
| ejb.Polaris 1.0.1 | 4.5 | 10.5% | 0 |
| tvv.micro.Antares 1.1.1 | 6.0 | 8.7% | 0 |
| vStar.RAFzilla 2.15 | 7.0 | 7.6% | 0 |
| kurios.DOSexe .9b | 8.0 | 5.5% | 0 |
| Grystrion.RandomTrackerNOREV 1.0 | 9.5 | 3.6% | 0 |
| sam.Samspin 1.0 | 9.5 | 2.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 68.5 | 86.7 | 7 / 20 | 2934 |
| 2 | 2 | 69.4 | 88.3 | 7 / 20 | 3006 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 29 | 38% |
| DTF.Kludgy 1.2b | 4 | 75% |

Hadur died in 26 of 40 rounds, at a mean tick of 2897. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 22 | 85% | 33 |
| DTF.Kludgy 1.2b | 2 | 8% | 5 |
| tvv.micro.Antares 1.1.1 | 1 | 4% | 1 |
| vStar.RAFzilla 2.15 | 1 | 4% | 1 |

Posture (Hadur's M records, 40 rounds): 26946 melee ticks, 108838 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 41 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 41 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 8717 sent, 7715 reached their opponent, 1198 virtual hits (15.5% of those reached).

## Melee bench: F11

hadur117.Hadur 3.27lo against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3043253. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 21 over 2 battles (10.5 per battle, most in one battle 11). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 64.7 | 80.3 | 11 / 40 | 2.78 | 16.0% | 4288 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27lo | 1.5 | 16.0% | 11 |
| aaa.r.ScalarR 0.005g.047 | 1.5 | 17.4% | 19 |
| rz.Aleph 0.34 | 3.0 | 13.3% | 4 |
| cx.mini.Nimrod 0.55 | 4.5 | 10.1% | 1 |
| djc.DynaBot 0.1.1 | 5.0 | 9.9% | 1 |
| rdt199.Warlord 0.73 | 5.5 | 9.9% | 4 |
| uji.YellohFellah 1.0 | 7.5 | 6.2% | 0 |
| br2.MobyDickBot 1.6 | 8.0 | 7.5% | 0 |
| KiraNL.Chupacabra 0.4 | 8.5 | 6.2% | 0 |
| stelo.MirrorNano 1.3 | 10.0 | 3.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 65.3 | 79.4 | 7 / 20 | 2318 |
| 2 | 2 | 64.2 | 81.1 | 4 / 20 | 1970 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 9 | 33% |
| rz.Aleph 0.34 | 5 | 60% |
| rdt199.Warlord 0.73 | 3 | 33% |
| cx.mini.Nimrod 0.55 | 2 | 100% |
| djc.DynaBot 0.1.1 | 1 | 100% |
| KiraNL.Chupacabra 0.4 | 1 | 100% |

Hadur died in 30 of 40 rounds, at a mean tick of 981. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 9 | 30% | 13 |
| rz.Aleph 0.34 | 8 | 27% | 11 |
| rdt199.Warlord 0.73 | 5 | 17% | 7 |
| djc.DynaBot 0.1.1 | 2 | 7% | 3 |
| cx.mini.Nimrod 0.55 | 2 | 7% | 2 |
| br2.MobyDickBot 1.6 | 2 | 7% | 2 |
| KiraNL.Chupacabra 0.4 | 2 | 7% | 2 |

Posture (Hadur's M records, 40 rounds): 31825 melee ticks, 11300 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 48 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 48 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 10001 sent, 9055 reached their opponent, 1074 virtual hits (11.9% of those reached).

## Melee bench: F12

hadur117.Hadur 3.27lo against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3056405. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 24 over 2 battles (12.0 per battle, most in one battle 16). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 62.9 | 76.7 | 10 / 40 | 3.10 | 14.8% | 3483 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 18.7% | 24 |
| hadur117.Hadur 3.27lo | 2.0 | 14.8% | 10 |
| bts.wiki.RipCurl 0.9b | 3.0 | 12.8% | 3 |
| darkcanuck.Leon 1.01 | 4.5 | 11.3% | 0 |
| nat.PallasHawk 1.0 | 5.0 | 10.8% | 2 |
| brainfade.melee.Genghis 0.36 | 5.5 | 8.9% | 1 |
| cs.sheldor.Talon 1.1 | 7.5 | 6.5% | 0 |
| jrm.Test0 1.0 | 7.5 | 7.0% | 0 |
| jp.Perpy 16.0 | 9.0 | 4.7% | 0 |
| stuff.Vlad 0.1 | 10.0 | 4.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 61.9 | 76.1 | 4 / 20 | 1581 |
| 2 | 2 | 63.8 | 77.2 | 6 / 20 | 1902 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 14 | 21% |
| bts.wiki.RipCurl 0.9b | 5 | 60% |
| nat.PallasHawk 1.0 | 2 | 100% |
| darkcanuck.Leon 1.01 | 2 | 100% |
| brainfade.melee.Genghis 0.36 | 1 | 0% |

Hadur died in 30 of 40 rounds, at a mean tick of 969. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 12 | 40% | 15 |
| bts.wiki.RipCurl 0.9b | 5 | 17% | 7 |
| nat.PallasHawk 1.0 | 4 | 13% | 6 |
| brainfade.melee.Genghis 0.36 | 2 | 7% | 2 |
| cs.sheldor.Talon 1.1 | 2 | 7% | 2 |
| jrm.Test0 1.0 | 2 | 7% | 2 |
| jp.Perpy 16.0 | 2 | 7% | 2 |
| darkcanuck.Leon 1.01 | 1 | 3% | 4 |

Posture (Hadur's M records, 40 rounds): 25881 melee ticks, 19109 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 41 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 41 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 8695 sent, 7694 reached their opponent, 1126 virtual hits (14.6% of those reached).

## Melee bench: F13

hadur117.Hadur 3.27lo against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3034910. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 24 over 2 battles (12.0 per battle, most in one battle 16). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 62.6 | 73.3 | 8 / 40 | 3.40 | 14.4% | 4187 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 17.5% | 20 |
| ags.Glacier 0.2.11 | 2.5 | 14.2% | 3 |
| hadur117.Hadur 3.27lo | 3.0 | 14.4% | 8 |
| mn.Combat 3.25.0 | 3.5 | 14.0% | 7 |
| shinh.Entangled 0.3 | 5.0 | 11.3% | 2 |
| gh.micro.Gruweltje 0.7 | 6.0 | 9.2% | 0 |
| apc.Colossus2 0.17 | 7.0 | 6.5% | 0 |
| stelo.Wang 1.0 | 8.0 | 5.9% | 0 |
| maribo.FollowFire 1 | 9.0 | 4.1% | 0 |
| ayk.WallHugger 1.0 | 10.0 | 2.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 65.0 | 77.8 | 7 / 20 | 2372 |
| 2 | 4 | 60.1 | 68.9 | 1 / 20 | 1815 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 8 | 25% |
| shinh.Entangled 0.3 | 4 | 75% |
| mn.Combat 3.25.0 | 4 | 75% |

Hadur died in 32 of 40 rounds, at a mean tick of 982. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 11 | 34% | 13 |
| mn.Combat 3.25.0 | 9 | 28% | 12 |
| shinh.Entangled 0.3 | 5 | 16% | 8 |
| ags.Glacier 0.2.11 | 4 | 13% | 4 |
| gh.micro.Gruweltje 0.7 | 2 | 6% | 2 |
| apc.Colossus2 0.17 | 1 | 3% | 1 |

Posture (Hadur's M records, 40 rounds): 25817 melee ticks, 20532 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 55 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 55 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 7992 sent, 6962 reached their opponent, 958 virtual hits (13.8% of those reached).

