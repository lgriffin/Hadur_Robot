# Bench suite: ns.txt

## Melee bench: F01

hadur117.Hadur 3.27aa against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3084687. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 22 over 2 battles (11.0 per battle, most in one battle 13). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.4 | 84.7 | 7 / 40 | 2.38 | 16.6% | 5191 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 19.4% | 23 |
| hadur117.Hadur 3.27aa | 2.0 | 16.6% | 7 |
| voidious.Diamond 1.8.28 | 3.0 | 15.0% | 10 |
| sgp.JollyNinja 3.53 | 4.5 | 10.4% | 1 |
| simonton.nano.WeekendObsession_Melee 1.0 | 5.5 | 8.9% | 0 |
| adt.Ar2 1.0 | 6.0 | 7.9% | 0 |
| lorneswork.Predator 1.0 | 6.0 | 8.6% | 0 |
| mz.MicroGodMelee 1 | 8.5 | 5.3% | 0 |
| kawigi.sbf.FloodSonnet 0.9 | 8.5 | 4.9% | 0 |
| skm.butterfly 1.0 | 10.0 | 2.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 66.6 | 83.3 | 4 / 20 | 2682 |
| 2 | 2 | 66.1 | 86.1 | 3 / 20 | 2509 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 21 | 29% |
| voidious.Diamond 1.8.28 | 7 | 14% |

Hadur died in 33 of 40 rounds, at a mean tick of 1599. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 16 | 48% | 22 |
| voidious.Diamond 1.8.28 | 13 | 39% | 14 |
| lorneswork.Predator 1.0 | 2 | 6% | 2 |
| adt.Ar2 1.0 | 1 | 3% | 1 |
| simonton.nano.WeekendObsession_Melee 1.0 | 1 | 3% | 1 |

Posture (Hadur's M records, 40 rounds): 29715 melee ticks, 51024 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 32 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 32 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 8860 sent, 7842 reached their opponent, 1185 virtual hits (15.1% of those reached).

## Melee bench: F02

hadur117.Hadur 3.27aa against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3082144. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 21 over 2 battles (10.5 per battle, most in one battle 11). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 65.3 | 80.0 | 9 / 40 | 2.80 | 16.1% | 4617 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 19.8% | 23 |
| hadur117.Hadur 3.27aa | 2.0 | 16.1% | 9 |
| pulsar.PulsarMax 0.8.9 | 3.5 | 12.2% | 3 |
| lrem.micro.SpikeSoldier 0.4 | 4.0 | 11.0% | 1 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 5.5 | 9.6% | 0 |
| com.cohesiva.robocode.ManOwaR 1.0 | 5.5 | 9.3% | 0 |
| sch.Simone 0.3d | 6.5 | 7.5% | 3 |
| Noran.BitchingElk 0.054 | 8.5 | 6.0% | 1 |
| fnc.bandit.Bandit 5.2.0 | 8.5 | 5.7% | 0 |
| stelo.PatternRobot 1.0 | 10.0 | 2.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 64.7 | 75.6 | 5 / 20 | 2237 |
| 2 | 2 | 66.0 | 84.4 | 4 / 20 | 2380 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 17 | 29% |
| pulsar.PulsarMax 0.8.9 | 3 | 67% |
| Noran.BitchingElk 0.054 | 2 | 50% |
| sch.Simone 0.3d | 1 | 0% |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 1 | 100% |

Hadur died in 31 of 40 rounds, at a mean tick of 1717. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 15 | 48% | 21 |
| sch.Simone 0.3d | 5 | 16% | 4 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 3 | 10% | 4 |
| com.cohesiva.robocode.ManOwaR 1.0 | 3 | 10% | 3 |
| pulsar.PulsarMax 0.8.9 | 2 | 6% | 4 |
| lrem.micro.SpikeSoldier 0.4 | 2 | 6% | 2 |
| Noran.BitchingElk 0.054 | 1 | 3% | 2 |

Posture (Hadur's M records, 40 rounds): 31257 melee ticks, 43114 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 49 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 49 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 10793 sent, 9866 reached their opponent, 1364 virtual hits (13.8% of those reached).

## Melee bench: F03

hadur117.Hadur 3.27aa against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3055148. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 26 over 2 battles (13.0 per battle, most in one battle 15). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.7 | 83.6 | 8 / 40 | 2.48 | 16.7% | 5629 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 21.5% | 31 |
| hadur117.Hadur 3.27aa | 2.0 | 16.7% | 8 |
| radnor.DoctorBob 1.42 | 3.5 | 12.4% | 0 |
| vuen.Cake 2.51 | 4.0 | 11.9% | 1 |
| kawigi.nano.Lib 1.0 | 4.5 | 10.7% | 0 |
| urdos.URDOS 1.3 | 6.0 | 7.1% | 0 |
| adt.Ar1 2.1 | 7.0 | 6.4% | 0 |
| bwbaugh.nano.Tirunculus 0.0.0a | 8.0 | 4.8% | 0 |
| oa.weak.FlyMk1 0.1 | 9.0 | 4.7% | 0 |
| ghent.ArthurPanzergon 1.0.0 | 10.0 | 3.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 66.6 | 83.9 | 4 / 20 | 2705 |
| 2 | 2 | 66.9 | 83.3 | 4 / 20 | 2924 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 28 | 14% |
| vuen.Cake 2.51 | 4 | 100% |

Hadur died in 32 of 40 rounds, at a mean tick of 2425. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 26 | 81% | 30 |
| bwbaugh.nano.Tirunculus 0.0.0a | 3 | 9% | 3 |
| vuen.Cake 2.51 | 1 | 3% | 5 |
| radnor.DoctorBob 1.42 | 1 | 3% | 1 |
| kawigi.nano.Lib 1.0 | 1 | 3% | 1 |

Posture (Hadur's M records, 40 rounds): 25975 melee ticks, 66092 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 26 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 26 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 7560 sent, 6578 reached their opponent, 1238 virtual hits (18.8% of those reached).

## Melee bench: F05

hadur117.Hadur 3.27aa against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3048336. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 19 over 2 battles (9.5 per battle, most in one battle 11). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 63.5 | 75.3 | 9 / 40 | 3.23 | 14.8% | 4096 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| justin.DemonicRage 3.4 | 1.5 | 15.6% | 7 |
| aaa.r.ScalarR 0.005g.047 | 2.0 | 16.5% | 15 |
| hadur117.Hadur 3.27aa | 3.0 | 14.8% | 9 |
| cb.fire.Firestarter 2.0f | 3.5 | 14.1% | 5 |
| wompi.Numbat 2.1 | 5.0 | 10.6% | 2 |
| axeBots.HataMoto 3.09 | 6.5 | 9.0% | 2 |
| ms.Ares 0.19 | 6.5 | 8.6% | 0 |
| supersample.SuperBoxBot 1.0 | 8.0 | 4.5% | 0 |
| Queens_teamrobot.UltraRazor 1.0 | 9.5 | 3.0% | 0 |
| davidalves.net.DuelistMicroMelee 1.4 | 9.5 | 3.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 4 | 61.1 | 67.2 | 3 / 20 | 1935 |
| 2 | 2 | 66.0 | 83.3 | 6 / 20 | 2161 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| justin.DemonicRage 3.4 | 7 | 71% |
| aaa.r.ScalarR 0.005g.047 | 7 | 14% |
| wompi.Numbat 2.1 | 2 | 50% |
| cb.fire.Firestarter 2.0f | 2 | 50% |
| ms.Ares 0.19 | 1 | 100% |

Hadur died in 31 of 40 rounds, at a mean tick of 906. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 11 | 35% | 13 |
| justin.DemonicRage 3.4 | 7 | 23% | 9 |
| wompi.Numbat 2.1 | 5 | 16% | 6 |
| cb.fire.Firestarter 2.0f | 4 | 13% | 7 |
| ms.Ares 0.19 | 2 | 6% | 3 |
| axeBots.HataMoto 3.09 | 2 | 6% | 2 |

Posture (Hadur's M records, 39 rounds): 26676 melee ticks, 12910 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 49 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (39 rounds): longest scan gap while four or more were alive 49 ticks (39 rounds over 8); rounds whose longest gap at any count was over 8: 39; robots dropped as dead without a death event: 0.

Targeting waves (39 rounds): 8575 sent, 7607 reached their opponent, 1041 virtual hits (13.7% of those reached).

## Melee bench: F06

hadur117.Hadur 3.27aa against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3038538. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 23 over 2 battles (11.5 per battle, most in one battle 16). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.6 | 84.4 | 8 / 40 | 2.40 | 16.9% | 4922 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 19.6% | 26 |
| hadur117.Hadur 3.27aa | 2.0 | 16.9% | 8 |
| jekl.StoneGhost 0.7 | 3.0 | 13.4% | 2 |
| origin.SleepSiphon 1.7b | 4.0 | 11.7% | 3 |
| mld.Wisdom 1.0 | 5.5 | 8.5% | 0 |
| pe.minimelee.SandboxMiniMelee 1.1 | 5.5 | 9.7% | 0 |
| ers.nano.hawk.HawkLA 3.0m | 7.5 | 6.3% | 1 |
| gg.Wolverine 2.0 | 7.5 | 6.2% | 0 |
| DBall.NUKE 0.1 | 9.0 | 4.0% | 0 |
| spinnercat.Omen 1.0 | 10.0 | 3.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 67.9 | 86.1 | 5 / 20 | 2701 |
| 2 | 2 | 65.3 | 82.8 | 3 / 20 | 2221 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 17 | 24% |
| jekl.StoneGhost 0.7 | 4 | 75% |
| origin.SleepSiphon 1.7b | 2 | 50% |
| ers.nano.hawk.HawkLA 3.0m | 1 | 0% |

Hadur died in 32 of 40 rounds, at a mean tick of 1565. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 15 | 47% | 20 |
| origin.SleepSiphon 1.7b | 8 | 25% | 9 |
| jekl.StoneGhost 0.7 | 5 | 16% | 7 |
| ers.nano.hawk.HawkLA 3.0m | 2 | 6% | 2 |
| pe.minimelee.SandboxMiniMelee 1.1 | 1 | 3% | 1 |
| mld.Wisdom 1.0 | 1 | 3% | 1 |

Posture (Hadur's M records, 40 rounds): 29633 melee ticks, 37226 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 65 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 65 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 8695 sent, 7708 reached their opponent, 1207 virtual hits (15.7% of those reached).

## Melee bench: F07

hadur117.Hadur 3.27aa against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3063377. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 29 over 2 battles (14.5 per battle, most in one battle 16). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.9 | 86.1 | 10 / 40 | 2.25 | 17.7% | 5770 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 21.4% | 27 |
| hadur117.Hadur 3.27aa | 2.0 | 17.7% | 10 |
| rtk.Tachikoma 1.0 | 3.5 | 13.7% | 1 |
| rsalesc.melee.Monk 0.3.6c | 3.5 | 12.8% | 2 |
| oog.melee.CapuletDroid 1.1 | 5.0 | 8.9% | 0 |
| franzor.Lizt 1.3.1 | 6.0 | 8.5% | 0 |
| lrem.micro.MoggFanatic 0.2 | 7.0 | 7.0% | 0 |
| exauge.GateKeeper 1.1.121g | 8.0 | 5.9% | 0 |
| skm.PateranBotlock2 1.0 | 9.0 | 3.1% | 0 |
| drd.Dreadknoght 0.9 | 10.0 | 1.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 68.7 | 87.2 | 4 / 20 | 2636 |
| 2 | 2 | 69.1 | 85.0 | 6 / 20 | 3134 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 24 | 25% |
| rsalesc.melee.Monk 0.3.6c | 3 | 67% |
| rtk.Tachikoma 1.0 | 2 | 100% |

Hadur died in 30 of 40 rounds, at a mean tick of 1831. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 20 | 67% | 25 |
| rtk.Tachikoma 1.0 | 4 | 13% | 7 |
| rsalesc.melee.Monk 0.3.6c | 4 | 13% | 6 |
| oog.melee.CapuletDroid 1.1 | 2 | 7% | 2 |

Posture (Hadur's M records, 40 rounds): 33162 melee ticks, 45362 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 23 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 23 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 9934 sent, 8941 reached their opponent, 1370 virtual hits (15.3% of those reached).

## Melee bench: F08

hadur117.Hadur 3.27aa against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3063843. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 39 over 2 battles (19.5 per battle, most in one battle 26). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.0 | 85.0 | 15 / 40 | 2.35 | 17.4% | 5054 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 19.4% | 24 |
| hadur117.Hadur 3.27aa | 2.0 | 17.4% | 15 |
| shrub.Vapour v159 | 3.5 | 10.9% | 0 |
| tm.Yuugao 1.0 | 4.0 | 10.7% | 1 |
| Krabb.sliNk.Garm 0.9u | 4.5 | 9.8% | 0 |
| m3thos.Eva00 1.1 | 6.5 | 7.5% | 0 |
| jwst.DAD.DarkAndDarker 1.1 | 7.5 | 7.0% | 0 |
| com.spp.robocode.MostlyHarmless 010 | 7.5 | 7.6% | 0 |
| qualidafial.MajorDick 1.0.1 | 8.5 | 6.4% | 0 |
| zyx.nano.BacillusComma 1.0 | 10.0 | 3.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 68.6 | 91.1 | 8 / 20 | 2678 |
| 2 | 2 | 65.5 | 78.9 | 7 / 20 | 2376 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 22 | 36% |
| tm.Yuugao 1.0 | 5 | 100% |
| Krabb.sliNk.Garm 0.9u | 1 | 100% |
| com.spp.robocode.MostlyHarmless 010 | 1 | 100% |

Hadur died in 25 of 40 rounds, at a mean tick of 1652. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 16 | 64% | 25 |
| Krabb.sliNk.Garm 0.9u | 4 | 16% | 4 |
| tm.Yuugao 1.0 | 2 | 8% | 7 |
| com.spp.robocode.MostlyHarmless 010 | 2 | 8% | 2 |
| shrub.Vapour v159 | 1 | 4% | 1 |
| jwst.DAD.DarkAndDarker 1.1 | 0 | 0% | 1 |

Posture (Hadur's M records, 40 rounds): 28165 melee ticks, 51795 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 24 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 24 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 9187 sent, 8166 reached their opponent, 1189 virtual hits (14.6% of those reached).

## Melee bench: F09

hadur117.Hadur 3.27aa against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3040074. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 23 over 2 battles (11.5 per battle, most in one battle 15). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.2 | 81.1 | 9 / 40 | 2.70 | 16.6% | 4865 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 19.0% | 23 |
| hadur117.Hadur 3.27aa | 2.0 | 16.6% | 9 |
| positive.Portia 1.26e | 3.0 | 15.0% | 5 |
| kc.micro.Figment 1.0 | 4.0 | 12.1% | 1 |
| yagami.Tidus 0.11 | 5.0 | 11.0% | 0 |
| mc2.enemy.Original 0.9 | 6.0 | 8.6% | 1 |
| dft.Calliope 5.6 | 7.0 | 7.1% | 1 |
| step.nanoPri 1.0 | 8.0 | 5.6% | 0 |
| robar.nano.Assertive_Melee 0.2 | 9.0 | 4.4% | 0 |
| pedersen.Grishnakh 1.0 | 10.0 | 0.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 67.5 | 82.2 | 4 / 20 | 2480 |
| 2 | 2 | 66.9 | 80.0 | 5 / 20 | 2385 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 12 | 25% |
| positive.Portia 1.26e | 5 | 40% |
| kc.micro.Figment 1.0 | 3 | 67% |
| mc2.enemy.Original 0.9 | 2 | 100% |
| dft.Calliope 5.6 | 1 | 0% |

Hadur died in 31 of 40 rounds, at a mean tick of 1002. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 13 | 42% | 16 |
| positive.Portia 1.26e | 5 | 16% | 8 |
| mc2.enemy.Original 0.9 | 3 | 10% | 5 |
| step.nanoPri 1.0 | 3 | 10% | 3 |
| kc.micro.Figment 1.0 | 2 | 6% | 3 |
| robar.nano.Assertive_Melee 0.2 | 2 | 6% | 2 |
| yagami.Tidus 0.11 | 2 | 6% | 2 |
| dft.Calliope 5.6 | 1 | 3% | 1 |

Posture (Hadur's M records, 40 rounds): 32931 melee ticks, 15098 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 33 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 33 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 10076 sent, 9093 reached their opponent, 1224 virtual hits (13.5% of those reached).

## Melee bench: F10

hadur117.Hadur 3.27aa against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3113046. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 18 over 2 battles (9.0 per battle, most in one battle 10). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.5 | 86.7 | 3 / 40 | 2.20 | 16.4% | 4992 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 22.3% | 37 |
| hadur117.Hadur 3.27aa | 2.0 | 16.4% | 3 |
| DTF.Kludgy 1.2b | 4.0 | 11.1% | 0 |
| ne.Chimera 1.2 | 4.0 | 10.8% | 0 |
| ejb.Polaris 1.0.1 | 4.0 | 11.8% | 0 |
| vStar.RAFzilla 2.15 | 6.0 | 8.4% | 0 |
| tvv.micro.Antares 1.1.1 | 7.0 | 8.1% | 0 |
| kurios.DOSexe .9b | 8.0 | 4.6% | 0 |
| Grystrion.RandomTrackerNOREV 1.0 | 9.0 | 3.5% | 0 |
| sam.Samspin 1.0 | 10.0 | 3.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 66.0 | 85.0 | 2 / 20 | 2383 |
| 2 | 2 | 66.9 | 88.3 | 1 / 20 | 2609 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 29 | 0% |
| DTF.Kludgy 1.2b | 2 | 100% |
| ejb.Polaris 1.0.1 | 1 | 100% |

Hadur died in 37 of 40 rounds, at a mean tick of 2407. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 31 | 84% | 31 |
| ne.Chimera 1.2 | 3 | 8% | 3 |
| DTF.Kludgy 1.2b | 2 | 5% | 4 |
| ejb.Polaris 1.0.1 | 1 | 3% | 2 |

Posture (Hadur's M records, 40 rounds): 28745 melee ticks, 63700 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 55 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 55 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 9023 sent, 8024 reached their opponent, 1235 virtual hits (15.4% of those reached).

## Melee bench: F11

hadur117.Hadur 3.27aa against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3045618. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 15 over 2 battles (7.5 per battle, most in one battle 8). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 64.6 | 79.4 | 9 / 40 | 2.85 | 15.9% | 4352 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 18.3% | 23 |
| hadur117.Hadur 3.27aa | 2.0 | 15.9% | 9 |
| rz.Aleph 0.34 | 3.0 | 13.7% | 6 |
| djc.DynaBot 0.1.1 | 4.5 | 10.1% | 0 |
| cx.mini.Nimrod 0.55 | 5.5 | 9.2% | 1 |
| rdt199.Warlord 0.73 | 6.0 | 8.7% | 0 |
| uji.YellohFellah 1.0 | 7.0 | 7.9% | 1 |
| KiraNL.Chupacabra 0.4 | 7.0 | 7.1% | 0 |
| stelo.MirrorNano 1.3 | 9.5 | 3.9% | 0 |
| br2.MobyDickBot 1.6 | 9.5 | 5.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 63.4 | 77.2 | 3 / 20 | 2099 |
| 2 | 2 | 65.7 | 81.7 | 6 / 20 | 2253 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 12 | 17% |
| rz.Aleph 0.34 | 5 | 60% |
| djc.DynaBot 0.1.1 | 2 | 100% |
| uji.YellohFellah 1.0 | 1 | 0% |
| cx.mini.Nimrod 0.55 | 1 | 100% |
| rdt199.Warlord 0.73 | 1 | 100% |

Hadur died in 31 of 40 rounds, at a mean tick of 1432. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 16 | 52% | 18 |
| rz.Aleph 0.34 | 8 | 26% | 10 |
| uji.YellohFellah 1.0 | 2 | 6% | 2 |
| KiraNL.Chupacabra 0.4 | 2 | 6% | 2 |
| cx.mini.Nimrod 0.55 | 1 | 3% | 2 |
| djc.DynaBot 0.1.1 | 1 | 3% | 2 |
| stelo.MirrorNano 1.3 | 1 | 3% | 1 |
| rdt199.Warlord 0.73 | 0 | 0% | 3 |

Posture (Hadur's M records, 40 rounds): 29196 melee ticks, 28009 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 24 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 24 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 9862 sent, 8855 reached their opponent, 1124 virtual hits (12.7% of those reached).

## Melee bench: F12

hadur117.Hadur 3.27aa against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3038211. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 42 over 2 battles (21.0 per battle, most in one battle 25). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 65.8 | 81.1 | 14 / 40 | 2.70 | 16.6% | 4260 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.5 | 18.0% | 18 |
| hadur117.Hadur 3.27aa | 1.5 | 16.6% | 14 |
| darkcanuck.Leon 1.01 | 3.0 | 12.3% | 4 |
| bts.wiki.RipCurl 0.9b | 4.5 | 11.3% | 1 |
| nat.PallasHawk 1.0 | 4.5 | 11.7% | 3 |
| brainfade.melee.Genghis 0.36 | 6.0 | 8.5% | 0 |
| jrm.Test0 1.0 | 7.5 | 6.3% | 0 |
| cs.sheldor.Talon 1.1 | 7.5 | 6.4% | 0 |
| stuff.Vlad 0.1 | 9.0 | 5.2% | 0 |
| jp.Perpy 16.0 | 10.0 | 3.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 65.2 | 78.9 | 6 / 20 | 2098 |
| 2 | 1 | 66.5 | 83.3 | 8 / 20 | 2162 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 19 | 32% |
| darkcanuck.Leon 1.01 | 4 | 50% |
| nat.PallasHawk 1.0 | 4 | 75% |
| brainfade.melee.Genghis 0.36 | 2 | 100% |
| bts.wiki.RipCurl 0.9b | 1 | 100% |

Hadur died in 26 of 40 rounds, at a mean tick of 1557. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 15 | 58% | 21 |
| darkcanuck.Leon 1.01 | 4 | 15% | 7 |
| nat.PallasHawk 1.0 | 3 | 12% | 4 |
| brainfade.melee.Genghis 0.36 | 1 | 4% | 3 |
| bts.wiki.RipCurl 0.9b | 1 | 4% | 2 |
| jrm.Test0 1.0 | 1 | 4% | 1 |
| jp.Perpy 16.0 | 1 | 4% | 1 |
| stuff.Vlad 0.1 | 0 | 0% | 1 |

Posture (Hadur's M records, 40 rounds): 26585 melee ticks, 35964 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 26 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 26 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 8639 sent, 7671 reached their opponent, 1117 virtual hits (14.6% of those reached).

## Melee bench: F13

hadur117.Hadur 3.27aa against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3046989. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 32 over 2 battles (16.0 per battle, most in one battle 20). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 61.8 | 71.4 | 10 / 40 | 3.58 | 13.9% | 3918 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 17.7% | 18 |
| ags.Glacier 0.2.11 | 2.0 | 15.3% | 4 |
| hadur117.Hadur 3.27aa | 3.0 | 13.9% | 10 |
| mn.Combat 3.25.0 | 4.0 | 12.6% | 7 |
| gh.micro.Gruweltje 0.7 | 5.5 | 10.0% | 1 |
| shinh.Entangled 0.3 | 5.5 | 10.5% | 0 |
| stelo.Wang 1.0 | 7.5 | 6.5% | 0 |
| apc.Colossus2 0.17 | 7.5 | 6.4% | 0 |
| maribo.FollowFire 1 | 9.0 | 3.9% | 0 |
| ayk.WallHugger 1.0 | 10.0 | 3.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 3 | 60.8 | 67.2 | 4 / 20 | 2112 |
| 2 | 3 | 62.8 | 75.6 | 6 / 20 | 1806 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 12 | 33% |
| shinh.Entangled 0.3 | 3 | 100% |
| ags.Glacier 0.2.11 | 2 | 100% |
| mn.Combat 3.25.0 | 2 | 50% |

Hadur died in 30 of 40 rounds, at a mean tick of 939. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 13 | 43% | 17 |
| mn.Combat 3.25.0 | 6 | 20% | 7 |
| stelo.Wang 1.0 | 3 | 10% | 3 |
| shinh.Entangled 0.3 | 2 | 7% | 5 |
| ags.Glacier 0.2.11 | 2 | 7% | 4 |
| maribo.FollowFire 1 | 2 | 7% | 2 |
| gh.micro.Gruweltje 0.7 | 1 | 3% | 1 |
| apc.Colossus2 0.17 | 1 | 3% | 1 |

Posture (Hadur's M records, 40 rounds): 24112 melee ticks, 17321 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 43 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 43 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 7448 sent, 6356 reached their opponent, 876 virtual hits (13.8% of those reached).

