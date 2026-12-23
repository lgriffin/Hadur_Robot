# Bench suite: ns.txt

## Melee bench: F01

hadur117.Hadur 3.27ln against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3044284. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 24 over 2 battles (12.0 per battle, most in one battle 13). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 65.8 | 81.4 | 8 / 40 | 2.68 | 16.1% | 4882 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 19.1% | 19 |
| voidious.Diamond 1.8.28 | 2.0 | 17.4% | 12 |
| hadur117.Hadur 3.27ln | 3.0 | 16.1% | 8 |
| simonton.nano.WeekendObsession_Melee 1.0 | 4.5 | 9.4% | 0 |
| sgp.JollyNinja 3.53 | 5.0 | 9.8% | 1 |
| lorneswork.Predator 1.0 | 5.5 | 8.6% | 0 |
| mz.MicroGodMelee 1 | 7.5 | 5.5% | 0 |
| adt.Ar2 1.0 | 7.5 | 6.1% | 0 |
| skm.butterfly 1.0 | 9.0 | 4.0% | 0 |
| kawigi.sbf.FloodSonnet 0.9 | 10.0 | 3.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 3 | 65.8 | 82.2 | 5 / 20 | 2373 |
| 2 | 3 | 65.7 | 80.6 | 3 / 20 | 2509 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 14 | 21% |
| voidious.Diamond 1.8.28 | 8 | 38% |
| sgp.JollyNinja 3.53 | 3 | 67% |

Hadur died in 32 of 40 rounds, at a mean tick of 1413. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 15 | 47% | 20 |
| voidious.Diamond 1.8.28 | 11 | 34% | 13 |
| lorneswork.Predator 1.0 | 3 | 9% | 3 |
| sgp.JollyNinja 3.53 | 1 | 3% | 1 |
| adt.Ar2 1.0 | 1 | 3% | 1 |
| simonton.nano.WeekendObsession_Melee 1.0 | 1 | 3% | 1 |
| mz.MicroGodMelee 1 | 0 | 0% | 1 |

Posture (Hadur's M records, 40 rounds): 31891 melee ticks, 28891 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 47 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 47 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 9167 sent, 8162 reached their opponent, 1257 virtual hits (15.4% of those reached).

## Melee bench: F02

hadur117.Hadur 3.27ln against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3210154. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 22 over 2 battles (11.0 per battle, most in one battle 13). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.6 | 82.2 | 11 / 40 | 2.60 | 16.9% | 5076 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 21.2% | 26 |
| hadur117.Hadur 3.27ln | 2.0 | 16.9% | 11 |
| pulsar.PulsarMax 0.8.9 | 3.5 | 10.5% | 1 |
| lrem.micro.SpikeSoldier 0.4 | 4.0 | 9.8% | 0 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 4.5 | 9.4% | 0 |
| com.cohesiva.robocode.ManOwaR 1.0 | 6.5 | 8.4% | 1 |
| Noran.BitchingElk 0.054 | 7.5 | 7.8% | 2 |
| sch.Simone 0.3d | 7.5 | 6.6% | 0 |
| fnc.bandit.Bandit 5.2.0 | 8.5 | 6.8% | 0 |
| stelo.PatternRobot 1.0 | 10.0 | 2.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 65.8 | 80.6 | 4 / 20 | 2468 |
| 2 | 2 | 67.5 | 83.9 | 7 / 20 | 2608 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 23 | 30% |
| sch.Simone 0.3d | 2 | 100% |
| Noran.BitchingElk 0.054 | 1 | 0% |
| pulsar.PulsarMax 0.8.9 | 1 | 100% |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 1 | 100% |

Hadur died in 30 of 40 rounds, at a mean tick of 1584. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 19 | 63% | 26 |
| pulsar.PulsarMax 0.8.9 | 4 | 13% | 5 |
| sch.Simone 0.3d | 2 | 7% | 4 |
| com.cohesiva.robocode.ManOwaR 1.0 | 1 | 3% | 2 |
| Noran.BitchingElk 0.054 | 1 | 3% | 1 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 1 | 3% | 1 |
| stelo.PatternRobot 1.0 | 1 | 3% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 40 rounds): 32218 melee ticks, 29792 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 32 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 32 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 11028 sent, 10017 reached their opponent, 1437 virtual hits (14.3% of those reached).

## Melee bench: F03

hadur117.Hadur 3.27ln against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3041036. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 20 over 2 battles (10.0 per battle, most in one battle 10). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.4 | 82.5 | 8 / 40 | 2.58 | 16.5% | 5569 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 22.0% | 31 |
| hadur117.Hadur 3.27ln | 2.0 | 16.5% | 8 |
| radnor.DoctorBob 1.42 | 3.0 | 13.2% | 1 |
| kawigi.nano.Lib 1.0 | 4.0 | 10.8% | 0 |
| vuen.Cake 2.51 | 5.0 | 9.7% | 0 |
| adt.Ar1 2.1 | 6.0 | 7.5% | 0 |
| oa.weak.FlyMk1 0.1 | 7.5 | 5.9% | 0 |
| urdos.URDOS 1.3 | 7.5 | 5.8% | 0 |
| ghent.ArthurPanzergon 1.0.0 | 9.5 | 4.3% | 0 |
| bwbaugh.nano.Tirunculus 0.0.0a | 9.5 | 4.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 66.3 | 83.3 | 3 / 20 | 2779 |
| 2 | 2 | 66.4 | 81.7 | 5 / 20 | 2790 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 29 | 24% |
| kawigi.nano.Lib 1.0 | 1 | 100% |

Hadur died in 32 of 40 rounds, at a mean tick of 2594. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 23 | 72% | 30 |
| radnor.DoctorBob 1.42 | 2 | 6% | 2 |
| vuen.Cake 2.51 | 2 | 6% | 2 |
| kawigi.nano.Lib 1.0 | 2 | 6% | 2 |
| bwbaugh.nano.Tirunculus 0.0.0a | 1 | 3% | 1 |
| urdos.URDOS 1.3 | 1 | 3% | 1 |
| oa.weak.FlyMk1 0.1 | 1 | 3% | 1 |
| adt.Ar1 2.1 | 0 | 0% | 1 |

Posture (Hadur's M records, 40 rounds): 26142 melee ticks, 87274 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 34 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 34 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 7365 sent, 6355 reached their opponent, 1174 virtual hits (18.5% of those reached).

## Melee bench: F05

hadur117.Hadur 3.27ln against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3037896. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 17 over 2 battles (8.5 per battle, most in one battle 10). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 61.2 | 70.0 | 4 / 40 | 3.70 | 13.4% | 3761 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.5 | 17.7% | 16 |
| justin.DemonicRage 3.4 | 2.0 | 15.2% | 7 |
| cb.fire.Firestarter 2.0f | 2.5 | 16.0% | 13 |
| hadur117.Hadur 3.27ln | 4.0 | 13.4% | 4 |
| wompi.Numbat 2.1 | 5.0 | 10.7% | 0 |
| ms.Ares 0.19 | 6.0 | 8.6% | 0 |
| axeBots.HataMoto 3.09 | 7.0 | 7.4% | 0 |
| supersample.SuperBoxBot 1.0 | 8.0 | 4.3% | 0 |
| davidalves.net.DuelistMicroMelee 1.4 | 9.0 | 3.9% | 0 |
| Queens_teamrobot.UltraRazor 1.0 | 10.0 | 2.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 4 | 59.2 | 65.6 | 1 / 20 | 1613 |
| 2 | 4 | 63.3 | 74.4 | 3 / 20 | 2148 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 5 | 20% |
| justin.DemonicRage 3.4 | 4 | 75% |
| cb.fire.Firestarter 2.0f | 2 | 0% |

Hadur died in 36 of 40 rounds, at a mean tick of 799. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 12 | 33% | 14 |
| justin.DemonicRage 3.4 | 10 | 28% | 12 |
| cb.fire.Firestarter 2.0f | 6 | 17% | 6 |
| ms.Ares 0.19 | 3 | 8% | 3 |
| wompi.Numbat 2.1 | 3 | 8% | 3 |
| axeBots.HataMoto 3.09 | 2 | 6% | 2 |

Posture (Hadur's M records, 40 rounds): 28625 melee ticks, 5195 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 32 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 32 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 9113 sent, 8081 reached their opponent, 1180 virtual hits (14.6% of those reached).

## Melee bench: F06

hadur117.Hadur 3.27ln against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3057154. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 33 over 2 battles (16.5 per battle, most in one battle 18). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.4 | 85.6 | 14 / 40 | 2.30 | 17.5% | 4936 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 19.9% | 25 |
| hadur117.Hadur 3.27ln | 2.0 | 17.5% | 14 |
| jekl.StoneGhost 0.7 | 3.0 | 11.8% | 0 |
| origin.SleepSiphon 1.7b | 4.0 | 11.4% | 1 |
| pe.minimelee.SandboxMiniMelee 1.1 | 5.0 | 10.0% | 0 |
| mld.Wisdom 1.0 | 6.0 | 8.4% | 0 |
| ers.nano.hawk.HawkLA 3.0m | 7.0 | 7.1% | 0 |
| gg.Wolverine 2.0 | 8.0 | 6.4% | 0 |
| DBall.NUKE 0.1 | 9.0 | 4.2% | 0 |
| spinnercat.Omen 1.0 | 10.0 | 3.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 66.6 | 82.2 | 7 / 20 | 2412 |
| 2 | 2 | 68.2 | 88.9 | 7 / 20 | 2524 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 15 | 33% |
| origin.SleepSiphon 1.7b | 6 | 100% |
| pe.minimelee.SandboxMiniMelee 1.1 | 1 | 100% |
| jekl.StoneGhost 0.7 | 1 | 100% |
| ers.nano.hawk.HawkLA 3.0m | 1 | 100% |

Hadur died in 26 of 40 rounds, at a mean tick of 1516. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 16 | 62% | 21 |
| jekl.StoneGhost 0.7 | 5 | 19% | 7 |
| origin.SleepSiphon 1.7b | 4 | 15% | 9 |
| ers.nano.hawk.HawkLA 3.0m | 1 | 4% | 2 |
| DBall.NUKE 0.1 | 0 | 0% | 1 |

Posture (Hadur's M records, 40 rounds): 29940 melee ticks, 38886 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 27 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 27 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 8930 sent, 7932 reached their opponent, 1254 virtual hits (15.8% of those reached).

## Melee bench: F07

hadur117.Hadur 3.27ln against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3074740. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 23 over 2 battles (11.5 per battle, most in one battle 14). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.6 | 89.2 | 14 / 40 | 1.98 | 18.3% | 5857 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 19.3% | 20 |
| hadur117.Hadur 3.27ln | 2.0 | 18.3% | 14 |
| rtk.Tachikoma 1.0 | 3.5 | 13.4% | 1 |
| rsalesc.melee.Monk 0.3.6c | 3.5 | 13.2% | 3 |
| oog.melee.CapuletDroid 1.1 | 5.0 | 10.7% | 2 |
| franzor.Lizt 1.3.1 | 6.0 | 8.8% | 1 |
| exauge.GateKeeper 1.1.121g | 7.5 | 6.3% | 0 |
| lrem.micro.MoggFanatic 0.2 | 7.5 | 6.1% | 0 |
| skm.PateranBotlock2 1.0 | 9.0 | 3.2% | 0 |
| drd.Dreadknoght 0.9 | 10.0 | 0.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 68.8 | 87.2 | 6 / 20 | 2727 |
| 2 | 2 | 70.5 | 91.1 | 8 / 20 | 3130 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 21 | 33% |
| rtk.Tachikoma 1.0 | 4 | 75% |
| rsalesc.melee.Monk 0.3.6c | 4 | 75% |
| oog.melee.CapuletDroid 1.1 | 3 | 33% |

Hadur died in 27 of 40 rounds, at a mean tick of 1770. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 15 | 56% | 24 |
| rsalesc.melee.Monk 0.3.6c | 3 | 11% | 5 |
| oog.melee.CapuletDroid 1.1 | 3 | 11% | 3 |
| rtk.Tachikoma 1.0 | 2 | 7% | 5 |
| franzor.Lizt 1.3.1 | 2 | 7% | 2 |
| exauge.GateKeeper 1.1.121g | 1 | 4% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 40 rounds): 33796 melee ticks, 38085 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 29 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 24 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 10092 sent, 9073 reached their opponent, 1449 virtual hits (16.0% of those reached).

## Melee bench: F08

hadur117.Hadur 3.27ln against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3112919. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 28 over 2 battles (14.0 per battle, most in one battle 17). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.4 | 84.4 | 11 / 40 | 2.40 | 16.9% | 4751 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 20.2% | 25 |
| hadur117.Hadur 3.27ln | 2.0 | 16.9% | 11 |
| tm.Yuugao 1.0 | 3.5 | 11.2% | 1 |
| Krabb.sliNk.Garm 0.9u | 4.0 | 10.7% | 2 |
| shrub.Vapour v159 | 4.5 | 10.6% | 0 |
| com.spp.robocode.MostlyHarmless 010 | 6.5 | 7.7% | 1 |
| m3thos.Eva00 1.1 | 6.5 | 7.8% | 0 |
| jwst.DAD.DarkAndDarker 1.1 | 8.0 | 6.2% | 0 |
| qualidafial.MajorDick 1.0.1 | 9.0 | 5.3% | 0 |
| zyx.nano.BacillusComma 1.0 | 10.0 | 3.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 66.6 | 84.4 | 5 / 20 | 2547 |
| 2 | 2 | 66.2 | 84.4 | 6 / 20 | 2204 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 23 | 22% |
| Krabb.sliNk.Garm 0.9u | 4 | 75% |
| jwst.DAD.DarkAndDarker 1.1 | 1 | 100% |
| shrub.Vapour v159 | 1 | 100% |
| m3thos.Eva00 1.1 | 1 | 100% |

Hadur died in 29 of 40 rounds, at a mean tick of 1568. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 19 | 66% | 24 |
| Krabb.sliNk.Garm 0.9u | 4 | 14% | 7 |
| shrub.Vapour v159 | 2 | 7% | 4 |
| m3thos.Eva00 1.1 | 2 | 7% | 2 |
| com.spp.robocode.MostlyHarmless 010 | 1 | 3% | 1 |
| tm.Yuugao 1.0 | 1 | 3% | 1 |
| zyx.nano.BacillusComma 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 40 rounds): 27022 melee ticks, 36479 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 39 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 39 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 8923 sent, 7910 reached their opponent, 1136 virtual hits (14.4% of those reached).

## Melee bench: F09

hadur117.Hadur 3.27ln against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3142000. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 36 over 2 battles (18.0 per battle, most in one battle 20). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 63.1 | 70.0 | 10 / 40 | 3.70 | 14.2% | 3958 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 20.0% | 23 |
| hadur117.Hadur 3.27ln | 2.5 | 14.2% | 10 |
| positive.Portia 1.26e | 2.5 | 13.3% | 4 |
| kc.micro.Figment 1.0 | 4.5 | 12.4% | 1 |
| yagami.Tidus 0.11 | 5.0 | 10.5% | 0 |
| mc2.enemy.Original 0.9 | 5.5 | 10.7% | 2 |
| step.nanoPri 1.0 | 7.5 | 6.8% | 0 |
| dft.Calliope 5.6 | 8.0 | 6.0% | 0 |
| robar.nano.Assertive_Melee 0.2 | 8.5 | 5.6% | 0 |
| pedersen.Grishnakh 1.0 | 10.0 | 0.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 62.5 | 68.9 | 6 / 20 | 1903 |
| 2 | 3 | 63.6 | 71.1 | 4 / 20 | 2055 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 9 | 44% |
| positive.Portia 1.26e | 4 | 75% |
| kc.micro.Figment 1.0 | 2 | 100% |
| yagami.Tidus 0.11 | 1 | 100% |

Hadur died in 30 of 40 rounds, at a mean tick of 1074. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 9 | 30% | 14 |
| positive.Portia 1.26e | 8 | 27% | 11 |
| kc.micro.Figment 1.0 | 5 | 17% | 6 |
| yagami.Tidus 0.11 | 4 | 13% | 5 |
| mc2.enemy.Original 0.9 | 2 | 7% | 2 |
| robar.nano.Assertive_Melee 0.2 | 1 | 3% | 1 |
| step.nanoPri 1.0 | 1 | 3% | 1 |

Posture (Hadur's M records, 40 rounds): 26124 melee ticks, 22094 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 51 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 51 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 8575 sent, 7579 reached their opponent, 1086 virtual hits (14.3% of those reached).

## Melee bench: F10

hadur117.Hadur 3.27ln against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3064432. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 21 over 2 battles (10.5 per battle, most in one battle 13). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.6 | 86.4 | 15 / 40 | 2.23 | 18.0% | 5814 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 20.8% | 25 |
| hadur117.Hadur 3.27ln | 2.0 | 18.0% | 15 |
| DTF.Kludgy 1.2b | 3.0 | 12.3% | 0 |
| ne.Chimera 1.2 | 4.0 | 11.2% | 0 |
| ejb.Polaris 1.0.1 | 5.0 | 10.1% | 0 |
| vStar.RAFzilla 2.15 | 6.0 | 8.7% | 0 |
| tvv.micro.Antares 1.1.1 | 7.0 | 7.7% | 0 |
| kurios.DOSexe .9b | 8.0 | 4.7% | 0 |
| sam.Samspin 1.0 | 9.5 | 3.3% | 0 |
| Grystrion.RandomTrackerNOREV 1.0 | 9.5 | 3.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 68.3 | 84.4 | 8 / 20 | 2914 |
| 2 | 2 | 68.9 | 88.3 | 7 / 20 | 2900 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 28 | 43% |
| DTF.Kludgy 1.2b | 2 | 100% |
| ejb.Polaris 1.0.1 | 1 | 100% |

Hadur died in 25 of 40 rounds, at a mean tick of 2287. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 18 | 72% | 31 |
| DTF.Kludgy 1.2b | 3 | 12% | 4 |
| ne.Chimera 1.2 | 3 | 12% | 3 |
| ejb.Polaris 1.0.1 | 1 | 4% | 2 |

Posture (Hadur's M records, 40 rounds): 26895 melee ticks, 87537 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 60 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 60 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 8195 sent, 7265 reached their opponent, 1166 virtual hits (16.0% of those reached).

## Melee bench: F11

hadur117.Hadur 3.27ln against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3074803. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 21 over 2 battles (10.5 per battle, most in one battle 13). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 63.2 | 76.4 | 6 / 40 | 3.13 | 15.0% | 4306 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 17.7% | 21 |
| rz.Aleph 0.34 | 2.5 | 15.5% | 8 |
| hadur117.Hadur 3.27ln | 2.5 | 15.0% | 6 |
| cx.mini.Nimrod 0.55 | 4.5 | 10.4% | 2 |
| djc.DynaBot 0.1.1 | 4.5 | 10.3% | 1 |
| br2.MobyDickBot 1.6 | 6.5 | 7.9% | 2 |
| rdt199.Warlord 0.73 | 7.5 | 6.9% | 0 |
| KiraNL.Chupacabra 0.4 | 7.5 | 6.6% | 0 |
| uji.YellohFellah 1.0 | 8.5 | 5.8% | 0 |
| stelo.MirrorNano 1.3 | 10.0 | 3.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 3 | 63.0 | 74.4 | 3 / 20 | 2156 |
| 2 | 2 | 63.5 | 78.3 | 3 / 20 | 2150 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rz.Aleph 0.34 | 9 | 44% |
| aaa.r.ScalarR 0.005g.047 | 8 | 13% |
| cx.mini.Nimrod 0.55 | 2 | 50% |
| br2.MobyDickBot 1.6 | 1 | 0% |

Hadur died in 34 of 40 rounds, at a mean tick of 904. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 14 | 41% | 16 |
| rz.Aleph 0.34 | 9 | 26% | 12 |
| cx.mini.Nimrod 0.55 | 6 | 18% | 7 |
| br2.MobyDickBot 1.6 | 2 | 6% | 2 |
| rdt199.Warlord 0.73 | 1 | 3% | 1 |
| djc.DynaBot 0.1.1 | 1 | 3% | 1 |
| KiraNL.Chupacabra 0.4 | 1 | 3% | 1 |

Posture (Hadur's M records, 40 rounds): 29651 melee ticks, 8931 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 46 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 46 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 9956 sent, 8936 reached their opponent, 1146 virtual hits (12.8% of those reached).

## Melee bench: F12

hadur117.Hadur 3.27ln against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3037068. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 31 over 2 battles (15.5 per battle, most in one battle 17). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 63.4 | 76.9 | 13 / 40 | 3.08 | 15.4% | 3796 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 17.8% | 20 |
| hadur117.Hadur 3.27ln | 2.0 | 15.4% | 13 |
| darkcanuck.Leon 1.01 | 3.0 | 12.0% | 3 |
| nat.PallasHawk 1.0 | 4.0 | 10.8% | 2 |
| bts.wiki.RipCurl 0.9b | 5.0 | 10.6% | 0 |
| brainfade.melee.Genghis 0.36 | 6.5 | 8.2% | 1 |
| jrm.Test0 1.0 | 7.0 | 7.6% | 1 |
| cs.sheldor.Talon 1.1 | 7.5 | 7.2% | 0 |
| stuff.Vlad 0.1 | 9.5 | 5.5% | 0 |
| jp.Perpy 16.0 | 9.5 | 5.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 63.0 | 77.2 | 7 / 20 | 1721 |
| 2 | 2 | 63.7 | 76.7 | 6 / 20 | 2075 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 15 | 33% |
| darkcanuck.Leon 1.01 | 5 | 80% |
| bts.wiki.RipCurl 0.9b | 3 | 100% |
| nat.PallasHawk 1.0 | 1 | 100% |

Hadur died in 27 of 40 rounds, at a mean tick of 1020. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 11 | 41% | 17 |
| nat.PallasHawk 1.0 | 6 | 22% | 7 |
| darkcanuck.Leon 1.01 | 3 | 11% | 7 |
| brainfade.melee.Genghis 0.36 | 3 | 11% | 3 |
| cs.sheldor.Talon 1.1 | 2 | 7% | 2 |
| stuff.Vlad 0.1 | 1 | 4% | 1 |
| jrm.Test0 1.0 | 1 | 4% | 1 |
| bts.wiki.RipCurl 0.9b | 0 | 0% | 2 |

Posture (Hadur's M records, 40 rounds): 24891 melee ticks, 17846 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 34 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 34 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 8377 sent, 7399 reached their opponent, 1008 virtual hits (13.6% of those reached).

## Melee bench: F13

hadur117.Hadur 3.27ln against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3036679. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 22 over 2 battles (11.0 per battle, most in one battle 12). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 64.0 | 75.8 | 8 / 40 | 3.18 | 15.0% | 4576 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 17.6% | 19 |
| ags.Glacier 0.2.11 | 3.0 | 13.8% | 4 |
| hadur117.Hadur 3.27ln | 3.0 | 15.0% | 8 |
| mn.Combat 3.25.0 | 3.0 | 15.7% | 9 |
| shinh.Entangled 0.3 | 5.5 | 9.6% | 0 |
| gh.micro.Gruweltje 0.7 | 5.5 | 10.0% | 0 |
| apc.Colossus2 0.17 | 7.0 | 6.4% | 0 |
| stelo.Wang 1.0 | 8.0 | 5.1% | 0 |
| maribo.FollowFire 1 | 9.0 | 4.1% | 0 |
| ayk.WallHugger 1.0 | 10.0 | 2.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 3 | 62.6 | 72.2 | 4 / 20 | 2218 |
| 2 | 3 | 65.4 | 79.4 | 4 / 20 | 2358 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 10 | 30% |
| ags.Glacier 0.2.11 | 4 | 75% |
| mn.Combat 3.25.0 | 4 | 50% |

Hadur died in 32 of 40 rounds, at a mean tick of 977. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 13 | 41% | 15 |
| mn.Combat 3.25.0 | 9 | 28% | 13 |
| ags.Glacier 0.2.11 | 6 | 19% | 7 |
| stelo.Wang 1.0 | 2 | 6% | 2 |
| shinh.Entangled 0.3 | 1 | 3% | 2 |
| gh.micro.Gruweltje 0.7 | 1 | 3% | 1 |

Posture (Hadur's M records, 40 rounds): 28524 melee ticks, 14453 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 51 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 51 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 8343 sent, 7322 reached their opponent, 1040 virtual hits (14.2% of those reached).

