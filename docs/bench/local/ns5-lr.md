# Bench suite: ns.txt

## Melee bench: F01

hadur117.Hadur 3.27lr against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3054355. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 18 over 2 battles (9.0 per battle, most in one battle 9). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.2 | 81.9 | 9 / 40 | 2.63 | 16.4% | 5073 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 18.3% | 13 |
| voidious.Diamond 1.8.28 | 2.0 | 17.3% | 16 |
| hadur117.Hadur 3.27lr | 3.0 | 16.4% | 9 |
| sgp.JollyNinja 3.53 | 4.0 | 10.9% | 2 |
| simonton.nano.WeekendObsession_Melee 1.0 | 5.0 | 9.0% | 0 |
| lorneswork.Predator 1.0 | 6.0 | 8.3% | 0 |
| adt.Ar2 1.0 | 7.5 | 6.4% | 0 |
| mz.MicroGodMelee 1 | 7.5 | 6.0% | 0 |
| kawigi.sbf.FloodSonnet 0.9 | 9.0 | 4.7% | 0 |
| skm.butterfly 1.0 | 10.0 | 2.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 3 | 66.1 | 82.2 | 4 / 20 | 2488 |
| 2 | 3 | 66.2 | 81.7 | 5 / 20 | 2585 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 10 | 20% |
| voidious.Diamond 1.8.28 | 9 | 56% |
| sgp.JollyNinja 3.53 | 3 | 67% |

Hadur died in 31 of 40 rounds, at a mean tick of 1343. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| voidious.Diamond 1.8.28 | 14 | 45% | 21 |
| aaa.r.ScalarR 0.005g.047 | 11 | 35% | 13 |
| sgp.JollyNinja 3.53 | 3 | 10% | 3 |
| lorneswork.Predator 1.0 | 2 | 6% | 2 |
| simonton.nano.WeekendObsession_Melee 1.0 | 1 | 3% | 1 |

Posture (Hadur's M records, 40 rounds): 30819 melee ticks, 34580 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 41 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 41 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 9116 sent, 8074 reached their opponent, 1271 virtual hits (15.7% of those reached).

## Melee bench: F02

hadur117.Hadur 3.27lr against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3043677. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 20 over 2 battles (10.0 per battle, most in one battle 11). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.8 | 83.1 | 11 / 40 | 2.53 | 17.2% | 5328 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 19.2% | 23 |
| hadur117.Hadur 3.27lr | 2.0 | 17.2% | 11 |
| pulsar.PulsarMax 0.8.9 | 4.0 | 11.4% | 2 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 4.0 | 10.9% | 1 |
| lrem.micro.SpikeSoldier 0.4 | 4.0 | 10.5% | 0 |
| com.cohesiva.robocode.ManOwaR 1.0 | 6.0 | 8.2% | 1 |
| Noran.BitchingElk 0.054 | 7.0 | 7.7% | 3 |
| fnc.bandit.Bandit 5.2.0 | 8.0 | 6.6% | 0 |
| sch.Simone 0.3d | 9.0 | 5.4% | 0 |
| stelo.PatternRobot 1.0 | 10.0 | 3.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 67.1 | 83.9 | 6 / 20 | 2744 |
| 2 | 2 | 66.5 | 82.2 | 5 / 20 | 2584 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 21 | 33% |
| pulsar.PulsarMax 0.8.9 | 3 | 100% |
| Noran.BitchingElk 0.054 | 1 | 0% |
| com.cohesiva.robocode.ManOwaR 1.0 | 1 | 100% |

Hadur died in 30 of 40 rounds, at a mean tick of 1803. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 17 | 57% | 25 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 3 | 10% | 3 |
| lrem.micro.SpikeSoldier 0.4 | 3 | 10% | 3 |
| pulsar.PulsarMax 0.8.9 | 2 | 7% | 4 |
| com.cohesiva.robocode.ManOwaR 1.0 | 2 | 7% | 3 |
| Noran.BitchingElk 0.054 | 1 | 3% | 1 |
| stelo.PatternRobot 1.0 | 1 | 3% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 40 rounds): 31770 melee ticks, 46676 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 78 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 78 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 10965 sent, 9981 reached their opponent, 1440 virtual hits (14.4% of those reached).

## Melee bench: F03

hadur117.Hadur 3.27lr against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3070379. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 23 over 2 battles (11.5 per battle, most in one battle 13). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.1 | 88.1 | 5 / 40 | 2.08 | 16.9% | 5424 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 22.5% | 34 |
| hadur117.Hadur 3.27lr | 2.0 | 16.9% | 5 |
| radnor.DoctorBob 1.42 | 3.0 | 13.1% | 1 |
| kawigi.nano.Lib 1.0 | 4.0 | 10.3% | 0 |
| vuen.Cake 2.51 | 5.0 | 10.1% | 0 |
| urdos.URDOS 1.3 | 7.0 | 6.0% | 0 |
| adt.Ar1 2.1 | 7.0 | 6.3% | 0 |
| oa.weak.FlyMk1 0.1 | 7.0 | 6.7% | 0 |
| ghent.ArthurPanzergon 1.0.0 | 9.0 | 4.2% | 0 |
| bwbaugh.nano.Tirunculus 0.0.0a | 10.0 | 3.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 66.2 | 85.6 | 1 / 20 | 2615 |
| 2 | 2 | 68.0 | 90.6 | 4 / 20 | 2809 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 32 | 9% |
| vuen.Cake 2.51 | 2 | 100% |
| radnor.DoctorBob 1.42 | 1 | 0% |

Hadur died in 35 of 40 rounds, at a mean tick of 3206. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 29 | 83% | 32 |
| vuen.Cake 2.51 | 3 | 9% | 5 |
| radnor.DoctorBob 1.42 | 2 | 6% | 2 |
| kawigi.nano.Lib 1.0 | 1 | 3% | 1 |

Posture (Hadur's M records, 40 rounds): 28356 melee ticks, 94466 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 102 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 102 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 7976 sent, 7001 reached their opponent, 1253 virtual hits (17.9% of those reached).

## Melee bench: F05

hadur117.Hadur 3.27lr against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3067415. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 19 over 2 battles (9.5 per battle, most in one battle 11). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 63.5 | 75.8 | 2 / 40 | 3.18 | 14.5% | 4317 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.5 | 18.2% | 16 |
| hadur117.Hadur 3.27lr | 2.5 | 14.5% | 2 |
| cb.fire.Firestarter 2.0f | 2.5 | 16.1% | 16 |
| justin.DemonicRage 3.4 | 3.5 | 13.8% | 2 |
| wompi.Numbat 2.1 | 5.0 | 10.6% | 3 |
| ms.Ares 0.19 | 6.0 | 8.1% | 1 |
| axeBots.HataMoto 3.09 | 7.0 | 7.7% | 0 |
| supersample.SuperBoxBot 1.0 | 8.0 | 4.9% | 0 |
| davidalves.net.DuelistMicroMelee 1.4 | 9.0 | 3.7% | 0 |
| Queens_teamrobot.UltraRazor 1.0 | 10.0 | 2.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 63.3 | 76.1 | 1 / 20 | 2025 |
| 2 | 3 | 63.7 | 75.6 | 1 / 20 | 2292 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 6 | 33% |
| cb.fire.Firestarter 2.0f | 5 | 0% |
| ms.Ares 0.19 | 1 | 0% |
| wompi.Numbat 2.1 | 1 | 0% |

Hadur died in 38 of 40 rounds, at a mean tick of 910. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| justin.DemonicRage 3.4 | 12 | 32% | 12 |
| aaa.r.ScalarR 0.005g.047 | 10 | 26% | 12 |
| cb.fire.Firestarter 2.0f | 10 | 26% | 10 |
| wompi.Numbat 2.1 | 4 | 11% | 4 |
| ms.Ares 0.19 | 2 | 5% | 2 |

Posture (Hadur's M records, 40 rounds): 32121 melee ticks, 6223 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 41 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 41 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 9572 sent, 8629 reached their opponent, 1222 virtual hits (14.2% of those reached).

## Melee bench: F06

hadur117.Hadur 3.27lr against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3059521. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 23 over 2 battles (11.5 per battle, most in one battle 12). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 65.2 | 80.8 | 4 / 40 | 2.73 | 15.8% | 4550 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 20.9% | 30 |
| hadur117.Hadur 3.27lr | 2.0 | 15.8% | 4 |
| origin.SleepSiphon 1.7b | 3.0 | 13.1% | 6 |
| jekl.StoneGhost 0.7 | 4.0 | 12.5% | 0 |
| pe.minimelee.SandboxMiniMelee 1.1 | 5.0 | 10.2% | 0 |
| gg.Wolverine 2.0 | 6.5 | 7.1% | 0 |
| mld.Wisdom 1.0 | 6.5 | 7.1% | 0 |
| ers.nano.hawk.HawkLA 3.0m | 8.0 | 5.7% | 0 |
| DBall.NUKE 0.1 | 9.5 | 3.8% | 0 |
| spinnercat.Omen 1.0 | 9.5 | 3.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 65.2 | 81.7 | 2 / 20 | 2220 |
| 2 | 2 | 65.1 | 80.0 | 2 / 20 | 2330 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 18 | 11% |
| origin.SleepSiphon 1.7b | 3 | 33% |
| jekl.StoneGhost 0.7 | 1 | 100% |

Hadur died in 36 of 40 rounds, at a mean tick of 1123. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 22 | 61% | 24 |
| origin.SleepSiphon 1.7b | 7 | 19% | 8 |
| jekl.StoneGhost 0.7 | 5 | 14% | 6 |
| DBall.NUKE 0.1 | 1 | 3% | 1 |
| gg.Wolverine 2.0 | 1 | 3% | 1 |

Posture (Hadur's M records, 40 rounds): 29389 melee ticks, 22693 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 56 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 56 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 8770 sent, 7775 reached their opponent, 1214 virtual hits (15.6% of those reached).

## Melee bench: F07

hadur117.Hadur 3.27lr against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3045279. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 15 over 2 battles (7.5 per battle, most in one battle 12). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.9 | 85.8 | 10 / 40 | 2.28 | 17.6% | 5557 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 21.4% | 27 |
| hadur117.Hadur 3.27lr | 2.0 | 17.6% | 10 |
| rsalesc.melee.Monk 0.3.6c | 3.0 | 14.2% | 2 |
| rtk.Tachikoma 1.0 | 4.0 | 13.1% | 0 |
| oog.melee.CapuletDroid 1.1 | 5.0 | 9.7% | 1 |
| franzor.Lizt 1.3.1 | 6.0 | 8.6% | 0 |
| exauge.GateKeeper 1.1.121g | 7.5 | 5.8% | 0 |
| lrem.micro.MoggFanatic 0.2 | 7.5 | 5.8% | 0 |
| skm.PateranBotlock2 1.0 | 9.0 | 3.1% | 0 |
| drd.Dreadknoght 0.9 | 10.0 | 0.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 67.8 | 82.8 | 3 / 20 | 2628 |
| 2 | 2 | 70.0 | 88.9 | 7 / 20 | 2929 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 25 | 24% |
| franzor.Lizt 1.3.1 | 1 | 100% |
| rtk.Tachikoma 1.0 | 1 | 100% |
| rsalesc.melee.Monk 0.3.6c | 1 | 100% |
| oog.melee.CapuletDroid 1.1 | 1 | 100% |

Hadur died in 30 of 40 rounds, at a mean tick of 1694. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 22 | 73% | 28 |
| rsalesc.melee.Monk 0.3.6c | 4 | 13% | 5 |
| rtk.Tachikoma 1.0 | 3 | 10% | 5 |
| oog.melee.CapuletDroid 1.1 | 1 | 3% | 1 |
| franzor.Lizt 1.3.1 | 0 | 0% | 1 |

Posture (Hadur's M records, 39 rounds): 31602 melee ticks, 47723 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 24 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (39 rounds): longest scan gap while four or more were alive 24 ticks (39 rounds over 8); rounds whose longest gap at any count was over 8: 39; robots dropped as dead without a death event: 0.

Targeting waves (39 rounds): 9690 sent, 8740 reached their opponent, 1291 virtual hits (14.8% of those reached).

## Melee bench: F08

hadur117.Hadur 3.27lr against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3074282. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 29 over 2 battles (14.5 per battle, most in one battle 17). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 63.7 | 77.8 | 7 / 40 | 3.00 | 15.2% | 4263 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 20.9% | 31 |
| hadur117.Hadur 3.27lr | 2.0 | 15.2% | 7 |
| Krabb.sliNk.Garm 0.9u | 3.5 | 12.0% | 2 |
| tm.Yuugao 1.0 | 4.5 | 10.0% | 0 |
| com.spp.robocode.MostlyHarmless 010 | 5.0 | 9.5% | 0 |
| shrub.Vapour v159 | 5.0 | 9.3% | 0 |
| jwst.DAD.DarkAndDarker 1.1 | 7.5 | 7.5% | 0 |
| m3thos.Eva00 1.1 | 8.0 | 6.0% | 0 |
| qualidafial.MajorDick 1.0.1 | 8.5 | 6.5% | 0 |
| zyx.nano.BacillusComma 1.0 | 10.0 | 3.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 63.1 | 76.1 | 3 / 20 | 2070 |
| 2 | 2 | 64.3 | 79.4 | 4 / 20 | 2193 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 17 | 6% |
| shrub.Vapour v159 | 3 | 100% |
| com.spp.robocode.MostlyHarmless 010 | 1 | 100% |
| Krabb.sliNk.Garm 0.9u | 1 | 100% |
| tm.Yuugao 1.0 | 1 | 100% |

Hadur died in 33 of 40 rounds, at a mean tick of 1712. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 16 | 48% | 17 |
| tm.Yuugao 1.0 | 6 | 18% | 7 |
| Krabb.sliNk.Garm 0.9u | 6 | 18% | 7 |
| shrub.Vapour v159 | 1 | 3% | 4 |
| com.spp.robocode.MostlyHarmless 010 | 1 | 3% | 2 |
| jwst.DAD.DarkAndDarker 1.1 | 1 | 3% | 1 |
| zyx.nano.BacillusComma 1.0 | 1 | 3% | 1 |
| qualidafial.MajorDick 1.0.1 | 1 | 3% | 1 |

Posture (Hadur's M records, 40 rounds): 26426 melee ticks, 40589 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 50 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 50 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 8699 sent, 7674 reached their opponent, 1080 virtual hits (14.1% of those reached).

## Melee bench: F09

hadur117.Hadur 3.27lr against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3049137. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 24 over 2 battles (12.0 per battle, most in one battle 12). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.0 | 81.9 | 16 / 40 | 2.63 | 17.4% | 5119 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.5 | 17.9% | 15 |
| hadur117.Hadur 3.27lr | 1.5 | 17.4% | 16 |
| positive.Portia 1.26e | 3.0 | 15.6% | 6 |
| kc.micro.Figment 1.0 | 4.0 | 12.7% | 1 |
| mc2.enemy.Original 0.9 | 5.5 | 8.6% | 1 |
| yagami.Tidus 0.11 | 5.5 | 9.3% | 0 |
| dft.Calliope 5.6 | 7.0 | 7.1% | 1 |
| step.nanoPri 1.0 | 8.0 | 6.4% | 0 |
| robar.nano.Assertive_Melee 0.2 | 9.0 | 4.3% | 0 |
| pedersen.Grishnakh 1.0 | 10.0 | 0.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 66.0 | 77.2 | 5 / 20 | 2455 |
| 2 | 1 | 69.9 | 86.7 | 11 / 20 | 2664 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 13 | 46% |
| positive.Portia 1.26e | 6 | 67% |
| kc.micro.Figment 1.0 | 5 | 100% |
| dft.Calliope 5.6 | 1 | 100% |

Hadur died in 24 of 40 rounds, at a mean tick of 1070. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 9 | 38% | 16 |
| positive.Portia 1.26e | 7 | 29% | 10 |
| mc2.enemy.Original 0.9 | 3 | 13% | 3 |
| kc.micro.Figment 1.0 | 2 | 8% | 7 |
| yagami.Tidus 0.11 | 2 | 8% | 2 |
| dft.Calliope 5.6 | 1 | 4% | 2 |

Posture (Hadur's M records, 40 rounds): 30018 melee ticks, 21510 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 51 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 51 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 9285 sent, 8281 reached their opponent, 1173 virtual hits (14.2% of those reached).

## Melee bench: F10

hadur117.Hadur 3.27lr against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3040959. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 28 over 2 battles (14.0 per battle, most in one battle 18). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.9 | 86.1 | 8 / 40 | 2.25 | 17.0% | 5251 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 20.8% | 28 |
| hadur117.Hadur 3.27lr | 2.0 | 17.0% | 8 |
| DTF.Kludgy 1.2b | 3.0 | 11.9% | 2 |
| ejb.Polaris 1.0.1 | 4.5 | 10.0% | 1 |
| ne.Chimera 1.2 | 5.0 | 10.2% | 0 |
| tvv.micro.Antares 1.1.1 | 5.5 | 8.9% | 1 |
| vStar.RAFzilla 2.15 | 7.0 | 8.6% | 0 |
| sam.Samspin 1.0 | 9.0 | 3.8% | 0 |
| kurios.DOSexe .9b | 9.0 | 4.5% | 0 |
| Grystrion.RandomTrackerNOREV 1.0 | 9.0 | 4.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 67.0 | 85.0 | 5 / 20 | 2635 |
| 2 | 2 | 66.9 | 87.2 | 3 / 20 | 2616 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 30 | 20% |
| DTF.Kludgy 1.2b | 3 | 67% |
| ejb.Polaris 1.0.1 | 1 | 0% |

Hadur died in 32 of 40 rounds, at a mean tick of 2666. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 24 | 75% | 30 |
| DTF.Kludgy 1.2b | 3 | 9% | 5 |
| vStar.RAFzilla 2.15 | 3 | 9% | 3 |
| kurios.DOSexe .9b | 1 | 3% | 1 |
| ejb.Polaris 1.0.1 | 1 | 3% | 1 |

Posture (Hadur's M records, 40 rounds): 27649 melee ticks, 78806 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 24 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 24 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 8692 sent, 7701 reached their opponent, 1207 virtual hits (15.7% of those reached).

## Melee bench: F11

hadur117.Hadur 3.27lr against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3134331. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 32 over 2 battles (16.0 per battle, most in one battle 21). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 64.6 | 79.4 | 10 / 40 | 2.85 | 15.8% | 4291 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 18.3% | 19 |
| hadur117.Hadur 3.27lr | 2.0 | 15.8% | 10 |
| rz.Aleph 0.34 | 3.0 | 14.6% | 8 |
| cx.mini.Nimrod 0.55 | 4.0 | 10.3% | 1 |
| djc.DynaBot 0.1.1 | 5.0 | 10.0% | 1 |
| rdt199.Warlord 0.73 | 6.0 | 7.9% | 1 |
| br2.MobyDickBot 1.6 | 7.5 | 6.7% | 0 |
| uji.YellohFellah 1.0 | 7.5 | 7.0% | 0 |
| KiraNL.Chupacabra 0.4 | 9.0 | 6.4% | 0 |
| stelo.MirrorNano 1.3 | 10.0 | 3.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 64.2 | 77.8 | 4 / 20 | 2154 |
| 2 | 2 | 65.0 | 81.1 | 6 / 20 | 2137 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 8 | 25% |
| rz.Aleph 0.34 | 6 | 67% |
| cx.mini.Nimrod 0.55 | 2 | 100% |
| uji.YellohFellah 1.0 | 2 | 100% |
| djc.DynaBot 0.1.1 | 1 | 0% |
| rdt199.Warlord 0.73 | 1 | 0% |

Hadur died in 30 of 40 rounds, at a mean tick of 1061. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rz.Aleph 0.34 | 10 | 33% | 17 |
| aaa.r.ScalarR 0.005g.047 | 9 | 30% | 10 |
| KiraNL.Chupacabra 0.4 | 3 | 10% | 3 |
| rdt199.Warlord 0.73 | 3 | 10% | 3 |
| cx.mini.Nimrod 0.55 | 2 | 7% | 2 |
| br2.MobyDickBot 1.6 | 1 | 3% | 1 |
| djc.DynaBot 0.1.1 | 1 | 3% | 1 |
| stelo.MirrorNano 1.3 | 1 | 3% | 1 |
| uji.YellohFellah 1.0 | 0 | 0% | 2 |

Posture (Hadur's M records, 40 rounds): 31894 melee ticks, 12898 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 78 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 78 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 10333 sent, 9355 reached their opponent, 1188 virtual hits (12.7% of those reached).

## Melee bench: F12

hadur117.Hadur 3.27lr against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3065852. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 49 over 2 battles (24.5 per battle, most in one battle 25). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.4 | 88.1 | 14 / 40 | 2.08 | 17.6% | 4413 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27lr | 1.5 | 17.6% | 14 |
| aaa.r.ScalarR 0.005g.047 | 1.5 | 18.9% | 23 |
| nat.PallasHawk 1.0 | 3.5 | 11.9% | 1 |
| darkcanuck.Leon 1.01 | 3.5 | 11.3% | 1 |
| bts.wiki.RipCurl 0.9b | 5.0 | 9.5% | 1 |
| brainfade.melee.Genghis 0.36 | 6.0 | 8.4% | 0 |
| jrm.Test0 1.0 | 7.0 | 7.5% | 0 |
| cs.sheldor.Talon 1.1 | 8.0 | 5.8% | 0 |
| stuff.Vlad 0.1 | 9.0 | 5.0% | 0 |
| jp.Perpy 16.0 | 10.0 | 4.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 67.9 | 88.9 | 9 / 20 | 2152 |
| 2 | 2 | 66.8 | 87.2 | 5 / 20 | 2261 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 26 | 31% |
| bts.wiki.RipCurl 0.9b | 3 | 100% |
| nat.PallasHawk 1.0 | 1 | 100% |
| darkcanuck.Leon 1.01 | 1 | 100% |
| brainfade.melee.Genghis 0.36 | 1 | 100% |

Hadur died in 26 of 40 rounds, at a mean tick of 2198. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 19 | 73% | 28 |
| bts.wiki.RipCurl 0.9b | 2 | 8% | 3 |
| nat.PallasHawk 1.0 | 2 | 8% | 3 |
| jrm.Test0 1.0 | 2 | 8% | 2 |
| darkcanuck.Leon 1.01 | 1 | 4% | 4 |

Posture (Hadur's M records, 40 rounds): 26379 melee ticks, 55421 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 26 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 26 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 8654 sent, 7604 reached their opponent, 1114 virtual hits (14.7% of those reached).

## Melee bench: F13

hadur117.Hadur 3.27lr against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3054028. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 22 over 2 battles (11.0 per battle, most in one battle 13). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 63.4 | 76.7 | 9 / 40 | 3.10 | 14.7% | 3915 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.5 | 17.0% | 17 |
| ags.Glacier 0.2.11 | 2.0 | 15.3% | 5 |
| hadur117.Hadur 3.27lr | 2.5 | 14.7% | 9 |
| mn.Combat 3.25.0 | 4.0 | 13.4% | 5 |
| shinh.Entangled 0.3 | 5.0 | 11.0% | 3 |
| gh.micro.Gruweltje 0.7 | 6.0 | 10.3% | 1 |
| apc.Colossus2 0.17 | 7.5 | 6.2% | 0 |
| stelo.Wang 1.0 | 8.0 | 5.4% | 0 |
| maribo.FollowFire 1 | 8.5 | 4.4% | 0 |
| ayk.WallHugger 1.0 | 10.0 | 2.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 3 | 63.8 | 76.7 | 5 / 20 | 2028 |
| 2 | 2 | 63.0 | 76.7 | 4 / 20 | 1887 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 8 | 38% |
| shinh.Entangled 0.3 | 4 | 25% |
| ags.Glacier 0.2.11 | 4 | 100% |
| mn.Combat 3.25.0 | 1 | 100% |

Hadur died in 31 of 40 rounds, at a mean tick of 854. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| ags.Glacier 0.2.11 | 9 | 29% | 13 |
| aaa.r.ScalarR 0.005g.047 | 8 | 26% | 12 |
| mn.Combat 3.25.0 | 7 | 23% | 8 |
| shinh.Entangled 0.3 | 3 | 10% | 3 |
| gh.micro.Gruweltje 0.7 | 2 | 6% | 2 |
| maribo.FollowFire 1 | 2 | 6% | 2 |

Posture (Hadur's M records, 40 rounds): 29779 melee ticks, 13332 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 49 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 49 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 8496 sent, 7451 reached their opponent, 987 virtual hits (13.2% of those reached).

