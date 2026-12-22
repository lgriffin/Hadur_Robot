# Bench suite: ns.txt

## Melee bench: F01

hadur117.Hadur 3.27lo against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3063296. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 25 over 2 battles (12.5 per battle, most in one battle 19). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 65.8 | 83.3 | 10 / 40 | 2.50 | 16.2% | 4617 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 19.4% | 21 |
| voidious.Diamond 1.8.28 | 2.5 | 15.9% | 10 |
| hadur117.Hadur 3.27lo | 2.5 | 16.2% | 10 |
| simonton.nano.WeekendObsession_Melee 1.0 | 4.5 | 10.2% | 0 |
| sgp.JollyNinja 3.53 | 4.5 | 10.6% | 0 |
| lorneswork.Predator 1.0 | 6.0 | 7.3% | 0 |
| adt.Ar2 1.0 | 7.0 | 6.5% | 0 |
| kawigi.sbf.FloodSonnet 0.9 | 8.5 | 4.8% | 0 |
| mz.MicroGodMelee 1 | 8.5 | 5.7% | 0 |
| skm.butterfly 1.0 | 10.0 | 3.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 3 | 65.6 | 83.3 | 3 / 20 | 2386 |
| 2 | 2 | 65.9 | 83.3 | 7 / 20 | 2231 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 19 | 32% |
| voidious.Diamond 1.8.28 | 6 | 33% |
| sgp.JollyNinja 3.53 | 1 | 100% |
| simonton.nano.WeekendObsession_Melee 1.0 | 1 | 100% |

Hadur died in 31 of 40 rounds, at a mean tick of 1590. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 16 | 52% | 23 |
| voidious.Diamond 1.8.28 | 8 | 26% | 11 |
| simonton.nano.WeekendObsession_Melee 1.0 | 2 | 6% | 2 |
| adt.Ar2 1.0 | 2 | 6% | 2 |
| sgp.JollyNinja 3.53 | 1 | 3% | 1 |
| lorneswork.Predator 1.0 | 1 | 3% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 40 rounds): 28186 melee ticks, 43353 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 41 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 41 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 8761 sent, 7708 reached their opponent, 1196 virtual hits (15.5% of those reached).

## Melee bench: F02

hadur117.Hadur 3.27lo against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3044444. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 32 over 2 battles (16.0 per battle, most in one battle 20). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.2 | 88.6 | 22 / 40 | 2.03 | 19.0% | 5597 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.5 | 18.2% | 14 |
| hadur117.Hadur 3.27lo | 1.5 | 19.0% | 22 |
| com.cohesiva.robocode.ManOwaR 1.0 | 4.0 | 10.2% | 0 |
| pulsar.PulsarMax 0.8.9 | 4.0 | 10.0% | 1 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 5.5 | 10.7% | 3 |
| lrem.micro.SpikeSoldier 0.4 | 5.5 | 8.6% | 0 |
| fnc.bandit.Bandit 5.2.0 | 7.0 | 6.7% | 0 |
| Noran.BitchingElk 0.054 | 8.0 | 6.6% | 0 |
| sch.Simone 0.3d | 8.0 | 6.3% | 1 |
| stelo.PatternRobot 1.0 | 10.0 | 3.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 67.2 | 82.2 | 8 / 20 | 2765 |
| 2 | 1 | 71.1 | 95.0 | 14 / 20 | 2832 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 17 | 59% |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 5 | 60% |
| pulsar.PulsarMax 0.8.9 | 3 | 100% |
| com.cohesiva.robocode.ManOwaR 1.0 | 2 | 100% |
| sch.Simone 0.3d | 2 | 100% |
| stelo.PatternRobot 1.0 | 1 | 100% |
| lrem.micro.SpikeSoldier 0.4 | 1 | 100% |

Hadur died in 19 of 40 rounds, at a mean tick of 1489. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 8 | 42% | 20 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 4 | 21% | 4 |
| com.cohesiva.robocode.ManOwaR 1.0 | 2 | 11% | 3 |
| lrem.micro.SpikeSoldier 0.4 | 2 | 11% | 3 |
| pulsar.PulsarMax 0.8.9 | 1 | 5% | 4 |
| sch.Simone 0.3d | 1 | 5% | 2 |
| Noran.BitchingElk 0.054 | 0 | 0% | 2 |
| fnc.bandit.Bandit 5.2.0 | 0 | 0% | 1 |
| stelo.PatternRobot 1.0 | 0 | 0% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 40 rounds): 32946 melee ticks, 30073 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 35 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 35 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 11133 sent, 10091 reached their opponent, 1484 virtual hits (14.7% of those reached).

## Melee bench: F03

hadur117.Hadur 3.27lo against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3061223. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 22 over 2 battles (11.0 per battle, most in one battle 12). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.6 | 86.9 | 7 / 40 | 2.18 | 16.9% | 5353 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 21.9% | 31 |
| hadur117.Hadur 3.27lo | 2.0 | 16.9% | 7 |
| radnor.DoctorBob 1.42 | 3.5 | 11.1% | 1 |
| vuen.Cake 2.51 | 4.0 | 11.0% | 1 |
| kawigi.nano.Lib 1.0 | 4.5 | 10.8% | 0 |
| oa.weak.FlyMk1 0.1 | 7.0 | 6.1% | 0 |
| adt.Ar1 2.1 | 7.0 | 6.5% | 0 |
| urdos.URDOS 1.3 | 7.5 | 5.9% | 0 |
| ghent.ArthurPanzergon 1.0.0 | 9.0 | 5.1% | 0 |
| bwbaugh.nano.Tirunculus 0.0.0a | 9.5 | 4.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 67.4 | 88.9 | 3 / 20 | 2881 |
| 2 | 2 | 65.9 | 85.0 | 4 / 20 | 2472 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 27 | 15% |
| radnor.DoctorBob 1.42 | 1 | 100% |
| vuen.Cake 2.51 | 1 | 100% |
| adt.Ar1 2.1 | 1 | 100% |

Hadur died in 33 of 40 rounds, at a mean tick of 2331. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 25 | 76% | 29 |
| radnor.DoctorBob 1.42 | 4 | 12% | 5 |
| vuen.Cake 2.51 | 4 | 12% | 5 |
| oa.weak.FlyMk1 0.1 | 0 | 0% | 1 |

Posture (Hadur's M records, 40 rounds): 29398 melee ticks, 68549 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 40 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 40 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 7978 sent, 6986 reached their opponent, 1321 virtual hits (18.9% of those reached).

## Melee bench: F05

hadur117.Hadur 3.27lo against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3064243. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 24 over 2 battles (12.0 per battle, most in one battle 16). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 62.0 | 70.8 | 3 / 40 | 3.63 | 13.6% | 4079 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 17.7% | 18 |
| cb.fire.Firestarter 2.0f | 2.5 | 15.6% | 8 |
| justin.DemonicRage 3.4 | 3.0 | 14.6% | 7 |
| hadur117.Hadur 3.27lo | 3.5 | 13.6% | 3 |
| wompi.Numbat 2.1 | 5.0 | 11.9% | 2 |
| ms.Ares 0.19 | 6.0 | 9.2% | 2 |
| axeBots.HataMoto 3.09 | 7.0 | 6.8% | 0 |
| supersample.SuperBoxBot 1.0 | 8.5 | 4.1% | 0 |
| davidalves.net.DuelistMicroMelee 1.4 | 9.0 | 3.9% | 0 |
| Queens_teamrobot.UltraRazor 1.0 | 9.5 | 2.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 4 | 61.2 | 69.4 | 1 / 20 | 2014 |
| 2 | 3 | 62.8 | 72.2 | 2 / 20 | 2065 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| cb.fire.Firestarter 2.0f | 4 | 50% |
| aaa.r.ScalarR 0.005g.047 | 4 | 0% |
| wompi.Numbat 2.1 | 2 | 50% |

Hadur died in 37 of 40 rounds, at a mean tick of 880. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| justin.DemonicRage 3.4 | 14 | 38% | 14 |
| cb.fire.Firestarter 2.0f | 7 | 19% | 9 |
| aaa.r.ScalarR 0.005g.047 | 7 | 19% | 8 |
| wompi.Numbat 2.1 | 6 | 16% | 6 |
| ms.Ares 0.19 | 1 | 3% | 1 |
| davidalves.net.DuelistMicroMelee 1.4 | 1 | 3% | 1 |
| axeBots.HataMoto 3.09 | 1 | 3% | 1 |

Posture (Hadur's M records, 40 rounds): 28652 melee ticks, 12713 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 71 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 71 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 9131 sent, 8023 reached their opponent, 1140 virtual hits (14.2% of those reached).

## Melee bench: F06

hadur117.Hadur 3.27lo against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3079600. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 21 over 2 battles (10.5 per battle, most in one battle 12). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 65.6 | 80.6 | 6 / 40 | 2.75 | 16.1% | 4838 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 20.8% | 31 |
| hadur117.Hadur 3.27lo | 2.0 | 16.1% | 6 |
| jekl.StoneGhost 0.7 | 3.0 | 13.0% | 0 |
| origin.SleepSiphon 1.7b | 4.0 | 11.8% | 2 |
| pe.minimelee.SandboxMiniMelee 1.1 | 5.0 | 9.4% | 1 |
| ers.nano.hawk.HawkLA 3.0m | 7.0 | 6.6% | 0 |
| gg.Wolverine 2.0 | 7.0 | 6.7% | 0 |
| mld.Wisdom 1.0 | 7.0 | 7.2% | 0 |
| DBall.NUKE 0.1 | 9.0 | 4.7% | 0 |
| spinnercat.Omen 1.0 | 10.0 | 3.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 66.0 | 81.1 | 3 / 20 | 2541 |
| 2 | 2 | 65.1 | 80.0 | 3 / 20 | 2297 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 18 | 17% |
| origin.SleepSiphon 1.7b | 2 | 100% |
| jekl.StoneGhost 0.7 | 1 | 100% |

Hadur died in 34 of 40 rounds, at a mean tick of 1613. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 23 | 68% | 27 |
| origin.SleepSiphon 1.7b | 4 | 12% | 5 |
| jekl.StoneGhost 0.7 | 4 | 12% | 4 |
| pe.minimelee.SandboxMiniMelee 1.1 | 3 | 9% | 4 |

Posture (Hadur's M records, 40 rounds): 29521 melee ticks, 37706 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 44 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 44 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 8860 sent, 7834 reached their opponent, 1199 virtual hits (15.3% of those reached).

## Melee bench: F07

hadur117.Hadur 3.27lo against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3067447. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 39 over 2 battles (19.5 per battle, most in one battle 22). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.0 | 86.9 | 12 / 40 | 2.18 | 17.9% | 5737 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 19.7% | 22 |
| hadur117.Hadur 3.27lo | 2.0 | 17.9% | 12 |
| rtk.Tachikoma 1.0 | 3.5 | 14.0% | 5 |
| rsalesc.melee.Monk 0.3.6c | 3.5 | 12.7% | 1 |
| franzor.Lizt 1.3.1 | 5.5 | 9.2% | 1 |
| oog.melee.CapuletDroid 1.1 | 5.5 | 9.4% | 0 |
| lrem.micro.MoggFanatic 0.2 | 7.0 | 7.4% | 0 |
| exauge.GateKeeper 1.1.121g | 8.0 | 6.0% | 0 |
| skm.PateranBotlock2 1.0 | 9.0 | 2.9% | 0 |
| drd.Dreadknoght 0.9 | 10.0 | 0.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 69.7 | 87.8 | 6 / 20 | 3061 |
| 2 | 2 | 68.3 | 86.1 | 6 / 20 | 2676 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 19 | 21% |
| rtk.Tachikoma 1.0 | 8 | 50% |
| rsalesc.melee.Monk 0.3.6c | 4 | 75% |
| franzor.Lizt 1.3.1 | 1 | 100% |

Hadur died in 29 of 40 rounds, at a mean tick of 1676. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 16 | 55% | 21 |
| rtk.Tachikoma 1.0 | 5 | 17% | 9 |
| rsalesc.melee.Monk 0.3.6c | 3 | 10% | 6 |
| oog.melee.CapuletDroid 1.1 | 2 | 7% | 2 |
| franzor.Lizt 1.3.1 | 1 | 3% | 1 |
| lrem.micro.MoggFanatic 0.2 | 1 | 3% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 40 rounds): 32773 melee ticks, 39334 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 47 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 47 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 9960 sent, 8918 reached their opponent, 1362 virtual hits (15.3% of those reached).

## Melee bench: F08

hadur117.Hadur 3.27lo against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3088741. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 30 over 2 battles (15.0 per battle, most in one battle 19). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 64.8 | 79.7 | 10 / 40 | 2.83 | 15.9% | 4534 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 19.8% | 26 |
| hadur117.Hadur 3.27lo | 2.0 | 15.9% | 10 |
| Krabb.sliNk.Garm 0.9u | 3.0 | 11.8% | 2 |
| tm.Yuugao 1.0 | 4.0 | 11.2% | 2 |
| shrub.Vapour v159 | 5.5 | 9.3% | 0 |
| m3thos.Eva00 1.1 | 6.0 | 8.4% | 0 |
| com.spp.robocode.MostlyHarmless 010 | 6.5 | 7.7% | 0 |
| jwst.DAD.DarkAndDarker 1.1 | 8.0 | 7.3% | 0 |
| qualidafial.MajorDick 1.0.1 | 9.0 | 5.4% | 0 |
| zyx.nano.BacillusComma 1.0 | 10.0 | 3.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 65.5 | 82.2 | 5 / 20 | 2364 |
| 2 | 2 | 64.1 | 77.2 | 5 / 20 | 2170 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 22 | 27% |
| qualidafial.MajorDick 1.0.1 | 2 | 100% |
| shrub.Vapour v159 | 1 | 100% |
| com.spp.robocode.MostlyHarmless 010 | 1 | 100% |
| Krabb.sliNk.Garm 0.9u | 1 | 0% |
| tm.Yuugao 1.0 | 1 | 0% |

Hadur died in 30 of 40 rounds, at a mean tick of 1633. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 20 | 67% | 26 |
| Krabb.sliNk.Garm 0.9u | 4 | 13% | 4 |
| com.spp.robocode.MostlyHarmless 010 | 2 | 7% | 3 |
| tm.Yuugao 1.0 | 2 | 7% | 2 |
| jwst.DAD.DarkAndDarker 1.1 | 2 | 7% | 2 |
| zyx.nano.BacillusComma 1.0 | 0 | 0% | 2 |
| shrub.Vapour v159 | 0 | 0% | 1 |

Posture (Hadur's M records, 40 rounds): 28636 melee ticks, 36327 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 71 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 71 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 9065 sent, 8049 reached their opponent, 1174 virtual hits (14.6% of those reached).

## Melee bench: F09

hadur117.Hadur 3.27lo against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3080380. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 26 over 2 battles (13.0 per battle, most in one battle 14). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 65.7 | 77.8 | 4 / 40 | 3.00 | 15.6% | 4719 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 21.1% | 29 |
| hadur117.Hadur 3.27lo | 2.0 | 15.6% | 4 |
| positive.Portia 1.26e | 3.0 | 13.1% | 2 |
| kc.micro.Figment 1.0 | 4.0 | 12.7% | 0 |
| mc2.enemy.Original 0.9 | 5.0 | 10.4% | 4 |
| yagami.Tidus 0.11 | 6.0 | 9.6% | 1 |
| dft.Calliope 5.6 | 7.5 | 6.8% | 0 |
| step.nanoPri 1.0 | 7.5 | 6.0% | 0 |
| robar.nano.Assertive_Melee 0.2 | 9.0 | 4.2% | 0 |
| pedersen.Grishnakh 1.0 | 10.0 | 0.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 65.2 | 75.6 | 2 / 20 | 2281 |
| 2 | 2 | 66.1 | 80.0 | 2 / 20 | 2438 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 15 | 0% |
| kc.micro.Figment 1.0 | 3 | 100% |
| positive.Portia 1.26e | 1 | 100% |
| mc2.enemy.Original 0.9 | 1 | 0% |

Hadur died in 36 of 40 rounds, at a mean tick of 1548. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 18 | 50% | 18 |
| positive.Portia 1.26e | 6 | 17% | 7 |
| mc2.enemy.Original 0.9 | 5 | 14% | 5 |
| yagami.Tidus 0.11 | 4 | 11% | 4 |
| kc.micro.Figment 1.0 | 2 | 6% | 5 |
| robar.nano.Assertive_Melee 0.2 | 1 | 3% | 1 |

Posture (Hadur's M records, 40 rounds): 32989 melee ticks, 27625 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 40 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 40 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 9803 sent, 8840 reached their opponent, 1303 virtual hits (14.7% of those reached).

## Melee bench: F10

hadur117.Hadur 3.27lo against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3073328. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 40 over 2 battles (20.0 per battle, most in one battle 23). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.8 | 87.8 | 11 / 40 | 2.10 | 17.6% | 5535 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 21.2% | 29 |
| hadur117.Hadur 3.27lo | 2.0 | 17.6% | 11 |
| ejb.Polaris 1.0.1 | 3.5 | 10.8% | 0 |
| ne.Chimera 1.2 | 4.0 | 10.1% | 0 |
| DTF.Kludgy 1.2b | 4.5 | 10.0% | 0 |
| vStar.RAFzilla 2.15 | 6.0 | 9.0% | 0 |
| tvv.micro.Antares 1.1.1 | 7.0 | 8.0% | 0 |
| kurios.DOSexe .9b | 8.0 | 5.7% | 0 |
| sam.Samspin 1.0 | 9.0 | 4.4% | 0 |
| Grystrion.RandomTrackerNOREV 1.0 | 10.0 | 3.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 67.1 | 86.1 | 4 / 20 | 2730 |
| 2 | 2 | 68.5 | 89.4 | 7 / 20 | 2805 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 34 | 29% |
| ne.Chimera 1.2 | 1 | 100% |

Hadur died in 29 of 40 rounds, at a mean tick of 2722. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 24 | 83% | 34 |
| ejb.Polaris 1.0.1 | 2 | 7% | 2 |
| ne.Chimera 1.2 | 1 | 3% | 2 |
| DTF.Kludgy 1.2b | 1 | 3% | 1 |
| sam.Samspin 1.0 | 1 | 3% | 1 |

Posture (Hadur's M records, 40 rounds): 26919 melee ticks, 115993 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 16 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 16 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 8710 sent, 7696 reached their opponent, 1206 virtual hits (15.7% of those reached).

## Melee bench: F11

hadur117.Hadur 3.27lo against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3113456. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 28 over 2 battles (14.0 per battle, most in one battle 15). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 62.5 | 75.0 | 8 / 40 | 3.25 | 14.7% | 3906 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 19.5% | 28 |
| rz.Aleph 0.34 | 2.5 | 14.5% | 1 |
| hadur117.Hadur 3.27lo | 3.0 | 14.7% | 8 |
| cx.mini.Nimrod 0.55 | 3.5 | 11.5% | 2 |
| djc.DynaBot 0.1.1 | 5.0 | 9.0% | 0 |
| br2.MobyDickBot 1.6 | 6.0 | 7.7% | 1 |
| rdt199.Warlord 0.73 | 8.0 | 6.7% | 0 |
| uji.YellohFellah 1.0 | 8.0 | 6.3% | 0 |
| KiraNL.Chupacabra 0.4 | 8.0 | 6.3% | 0 |
| stelo.MirrorNano 1.3 | 10.0 | 3.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 4 | 58.7 | 65.6 | 1 / 20 | 1751 |
| 2 | 2 | 66.3 | 84.4 | 7 / 20 | 2155 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 11 | 18% |
| rz.Aleph 0.34 | 6 | 83% |
| br2.MobyDickBot 1.6 | 1 | 0% |
| uji.YellohFellah 1.0 | 1 | 100% |

Hadur died in 32 of 40 rounds, at a mean tick of 1102. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 15 | 47% | 16 |
| rz.Aleph 0.34 | 7 | 22% | 11 |
| djc.DynaBot 0.1.1 | 2 | 6% | 4 |
| br2.MobyDickBot 1.6 | 2 | 6% | 2 |
| cx.mini.Nimrod 0.55 | 2 | 6% | 2 |
| KiraNL.Chupacabra 0.4 | 2 | 6% | 2 |
| uji.YellohFellah 1.0 | 1 | 3% | 2 |
| stelo.MirrorNano 1.3 | 1 | 3% | 1 |

Posture (Hadur's M records, 40 rounds): 28447 melee ticks, 17574 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 41 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 41 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 9559 sent, 8532 reached their opponent, 1031 virtual hits (12.1% of those reached).

## Melee bench: F12

hadur117.Hadur 3.27lo against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3194933. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 44 over 2 battles (22.0 per battle, most in one battle 27). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 63.1 | 75.3 | 13 / 40 | 3.23 | 15.1% | 3829 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 17.3% | 19 |
| hadur117.Hadur 3.27lo | 2.0 | 15.1% | 13 |
| bts.wiki.RipCurl 0.9b | 3.5 | 12.5% | 2 |
| darkcanuck.Leon 1.01 | 4.0 | 11.8% | 2 |
| nat.PallasHawk 1.0 | 4.5 | 11.5% | 2 |
| jrm.Test0 1.0 | 6.5 | 7.2% | 0 |
| brainfade.melee.Genghis 0.36 | 6.5 | 8.6% | 1 |
| cs.sheldor.Talon 1.1 | 8.0 | 5.9% | 1 |
| stuff.Vlad 0.1 | 9.5 | 4.9% | 0 |
| jp.Perpy 16.0 | 9.5 | 5.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 62.7 | 74.4 | 6 / 20 | 1946 |
| 2 | 2 | 63.6 | 76.1 | 7 / 20 | 1883 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 16 | 38% |
| bts.wiki.RipCurl 0.9b | 3 | 67% |
| darkcanuck.Leon 1.01 | 3 | 100% |
| nat.PallasHawk 1.0 | 1 | 100% |
| brainfade.melee.Genghis 0.36 | 1 | 100% |

Hadur died in 27 of 40 rounds, at a mean tick of 1117. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 13 | 48% | 20 |
| brainfade.melee.Genghis 0.36 | 3 | 11% | 5 |
| bts.wiki.RipCurl 0.9b | 3 | 11% | 3 |
| darkcanuck.Leon 1.01 | 2 | 7% | 5 |
| nat.PallasHawk 1.0 | 2 | 7% | 3 |
| cs.sheldor.Talon 1.1 | 2 | 7% | 2 |
| jp.Perpy 16.0 | 1 | 4% | 1 |
| jrm.Test0 1.0 | 1 | 4% | 1 |

Posture (Hadur's M records, 40 rounds): 23791 melee ticks, 29585 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 41 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 41 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 8074 sent, 7058 reached their opponent, 1041 virtual hits (14.7% of those reached).

## Melee bench: F13

hadur117.Hadur 3.27lo against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3134800. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 34 over 2 battles (17.0 per battle, most in one battle 19). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 64.0 | 76.9 | 11 / 40 | 3.08 | 15.2% | 4234 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 16.7% | 16 |
| hadur117.Hadur 3.27lo | 2.5 | 15.2% | 11 |
| mn.Combat 3.25.0 | 3.5 | 13.6% | 7 |
| ags.Glacier 0.2.11 | 3.5 | 14.1% | 3 |
| shinh.Entangled 0.3 | 4.5 | 11.3% | 2 |
| gh.micro.Gruweltje 0.7 | 6.0 | 10.0% | 1 |
| apc.Colossus2 0.17 | 7.0 | 6.6% | 0 |
| stelo.Wang 1.0 | 8.0 | 5.6% | 0 |
| maribo.FollowFire 1 | 9.0 | 3.8% | 0 |
| ayk.WallHugger 1.0 | 10.0 | 3.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 3 | 63.7 | 74.4 | 5 / 20 | 2146 |
| 2 | 2 | 64.4 | 79.4 | 6 / 20 | 2088 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 12 | 33% |
| ags.Glacier 0.2.11 | 5 | 60% |
| mn.Combat 3.25.0 | 3 | 67% |
| shinh.Entangled 0.3 | 1 | 100% |
| gh.micro.Gruweltje 0.7 | 1 | 100% |

Hadur died in 29 of 40 rounds, at a mean tick of 837. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 10 | 34% | 15 |
| mn.Combat 3.25.0 | 5 | 17% | 7 |
| ags.Glacier 0.2.11 | 5 | 17% | 5 |
| shinh.Entangled 0.3 | 3 | 10% | 6 |
| gh.micro.Gruweltje 0.7 | 2 | 7% | 3 |
| maribo.FollowFire 1 | 2 | 7% | 2 |
| apc.Colossus2 0.17 | 1 | 3% | 1 |
| stelo.Wang 1.0 | 1 | 3% | 1 |

Posture (Hadur's M records, 40 rounds): 27953 melee ticks, 15078 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 40 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 40 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 8277 sent, 7224 reached their opponent, 1021 virtual hits (14.1% of those reached).

