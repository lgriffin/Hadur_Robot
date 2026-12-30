# Bench suite: ns.txt

## Melee bench: F01

hadur117.Hadur 3.26 against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2843143. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 39 over 2 battles (19.5 per battle, most in one battle 22). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.0 | 81.7 | 7 / 40 | 2.65 | 16.3% | 5173 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 19.4% | 22 |
| voidious.Diamond 1.8.28 | 2.5 | 16.1% | 9 |
| hadur117.Hadur 3.26 | 2.5 | 16.3% | 7 |
| sgp.JollyNinja 3.53 | 4.0 | 10.8% | 2 |
| simonton.nano.WeekendObsession_Melee 1.0 | 5.5 | 9.0% | 0 |
| lorneswork.Predator 1.0 | 5.5 | 7.8% | 0 |
| adt.Ar2 1.0 | 7.0 | 6.7% | 0 |
| mz.MicroGodMelee 1 | 8.0 | 5.8% | 0 |
| kawigi.sbf.FloodSonnet 0.9 | 9.0 | 4.6% | 0 |
| skm.butterfly 1.0 | 10.0 | 3.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 3 | 65.9 | 79.4 | 3 / 20 | 2778 |
| 2 | 2 | 66.1 | 83.9 | 4 / 20 | 2395 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 17 | 29% |
| voidious.Diamond 1.8.28 | 6 | 17% |
| sgp.JollyNinja 3.53 | 1 | 100% |

Hadur died in 33 of 40 rounds, at a mean tick of 1551. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 20 | 61% | 26 |
| voidious.Diamond 1.8.28 | 11 | 33% | 12 |
| simonton.nano.WeekendObsession_Melee 1.0 | 1 | 3% | 1 |
| sgp.JollyNinja 3.53 | 1 | 3% | 1 |

Posture (Hadur's M records, 40 rounds): 31371 melee ticks, 37645 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 39 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 39 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 8889 sent, 7929 reached their opponent, 1266 virtual hits (16.0% of those reached).

## Melee bench: F02

hadur117.Hadur 3.26 against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2720965. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 26 over 2 battles (13.0 per battle, most in one battle 16). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 64.7 | 77.8 | 7 / 40 | 3.00 | 15.7% | 4765 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 20.6% | 27 |
| hadur117.Hadur 3.26 | 2.0 | 15.7% | 7 |
| pulsar.PulsarMax 0.8.9 | 3.0 | 12.2% | 2 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 4.0 | 10.8% | 1 |
| lrem.micro.SpikeSoldier 0.4 | 5.0 | 9.9% | 0 |
| com.cohesiva.robocode.ManOwaR 1.0 | 6.0 | 8.6% | 1 |
| Noran.BitchingElk 0.054 | 8.0 | 6.7% | 2 |
| fnc.bandit.Bandit 5.2.0 | 8.0 | 6.7% | 0 |
| sch.Simone 0.3d | 8.0 | 5.9% | 0 |
| stelo.PatternRobot 1.0 | 10.0 | 3.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 65.4 | 80.6 | 5 / 20 | 2338 |
| 2 | 2 | 64.0 | 75.0 | 2 / 20 | 2427 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 14 | 14% |
| Noran.BitchingElk 0.054 | 3 | 33% |
| pulsar.PulsarMax 0.8.9 | 3 | 67% |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 2 | 50% |
| com.cohesiva.robocode.ManOwaR 1.0 | 1 | 100% |

Hadur died in 33 of 40 rounds, at a mean tick of 1405. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 16 | 48% | 18 |
| pulsar.PulsarMax 0.8.9 | 4 | 12% | 7 |
| lrem.micro.SpikeSoldier 0.4 | 4 | 12% | 4 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 3 | 9% | 4 |
| com.cohesiva.robocode.ManOwaR 1.0 | 2 | 6% | 3 |
| Noran.BitchingElk 0.054 | 2 | 6% | 2 |
| fnc.bandit.Bandit 5.2.0 | 1 | 3% | 1 |
| sch.Simone 0.3d | 1 | 3% | 1 |

Posture (Hadur's M records, 40 rounds): 32624 melee ticks, 28772 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 23 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 23 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 10793 sent, 9852 reached their opponent, 1365 virtual hits (13.9% of those reached).

## Melee bench: F03

hadur117.Hadur 3.26 against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2593136. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 33 over 2 battles (16.5 per battle, most in one battle 20). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.4 | 88.3 | 7 / 40 | 2.05 | 17.2% | 5587 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 22.3% | 33 |
| hadur117.Hadur 3.26 | 2.0 | 17.2% | 7 |
| radnor.DoctorBob 1.42 | 3.0 | 12.3% | 0 |
| kawigi.nano.Lib 1.0 | 4.0 | 10.2% | 0 |
| vuen.Cake 2.51 | 5.0 | 9.9% | 0 |
| urdos.URDOS 1.3 | 6.5 | 6.7% | 0 |
| oa.weak.FlyMk1 0.1 | 7.0 | 6.8% | 0 |
| adt.Ar1 2.1 | 7.5 | 5.9% | 0 |
| ghent.ArthurPanzergon 1.0.0 | 9.0 | 4.6% | 0 |
| bwbaugh.nano.Tirunculus 0.0.0a | 10.0 | 4.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 67.3 | 88.3 | 4 / 20 | 2762 |
| 2 | 2 | 67.5 | 88.3 | 3 / 20 | 2825 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 35 | 17% |
| vuen.Cake 2.51 | 1 | 100% |

Hadur died in 33 of 40 rounds, at a mean tick of 3121. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 31 | 94% | 37 |
| bwbaugh.nano.Tirunculus 0.0.0a | 1 | 3% | 1 |
| radnor.DoctorBob 1.42 | 1 | 3% | 1 |
| vuen.Cake 2.51 | 0 | 0% | 1 |

Posture (Hadur's M records, 39 rounds): 25317 melee ticks, 106093 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 47 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (39 rounds): longest scan gap while four or more were alive 47 ticks (39 rounds over 8); rounds whose longest gap at any count was over 8: 39; robots dropped as dead without a death event: 0.

Targeting waves (39 rounds): 7356 sent, 6338 reached their opponent, 1140 virtual hits (18.0% of those reached).

## Melee bench: F05

hadur117.Hadur 3.26 against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2706197. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 37 over 2 battles (18.5 per battle, most in one battle 21). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 63.9 | 77.2 | 7 / 40 | 3.05 | 14.7% | 3895 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 17.5% | 15 |
| cb.fire.Firestarter 2.0f | 2.0 | 16.8% | 14 |
| hadur117.Hadur 3.26 | 3.5 | 14.7% | 7 |
| justin.DemonicRage 3.4 | 3.5 | 14.3% | 4 |
| wompi.Numbat 2.1 | 5.0 | 10.8% | 0 |
| ms.Ares 0.19 | 6.0 | 7.8% | 0 |
| axeBots.HataMoto 3.09 | 7.0 | 7.3% | 0 |
| supersample.SuperBoxBot 1.0 | 8.5 | 4.2% | 0 |
| davidalves.net.DuelistMicroMelee 1.4 | 8.5 | 4.0% | 0 |
| Queens_teamrobot.UltraRazor 1.0 | 10.0 | 2.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 3 | 64.9 | 78.3 | 5 / 20 | 2097 |
| 2 | 4 | 62.8 | 76.1 | 2 / 20 | 1798 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 4 | 50% |
| justin.DemonicRage 3.4 | 3 | 33% |
| cb.fire.Firestarter 2.0f | 3 | 67% |
| wompi.Numbat 2.1 | 2 | 100% |

Hadur died in 33 of 40 rounds, at a mean tick of 837. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| justin.DemonicRage 3.4 | 14 | 42% | 14 |
| aaa.r.ScalarR 0.005g.047 | 8 | 24% | 11 |
| cb.fire.Firestarter 2.0f | 6 | 18% | 9 |
| wompi.Numbat 2.1 | 2 | 6% | 3 |
| ms.Ares 0.19 | 2 | 6% | 2 |
| axeBots.HataMoto 3.09 | 1 | 3% | 1 |

Posture (Hadur's M records, 40 rounds): 30495 melee ticks, 10443 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 31 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 31 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 9468 sent, 8418 reached their opponent, 1089 virtual hits (12.9% of those reached).

## Melee bench: F06

hadur117.Hadur 3.26 against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2842210. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 34 over 2 battles (17.0 per battle, most in one battle 17). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.8 | 84.2 | 9 / 40 | 2.43 | 16.8% | 4729 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 20.8% | 29 |
| hadur117.Hadur 3.26 | 2.0 | 16.8% | 9 |
| origin.SleepSiphon 1.7b | 3.0 | 13.4% | 1 |
| jekl.StoneGhost 0.7 | 4.0 | 11.8% | 1 |
| pe.minimelee.SandboxMiniMelee 1.1 | 5.0 | 9.5% | 0 |
| gg.Wolverine 2.0 | 6.5 | 6.4% | 0 |
| mld.Wisdom 1.0 | 6.5 | 7.9% | 0 |
| ers.nano.hawk.HawkLA 3.0m | 8.0 | 5.4% | 0 |
| DBall.NUKE 0.1 | 9.5 | 4.0% | 0 |
| spinnercat.Omen 1.0 | 9.5 | 3.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 67.0 | 84.4 | 5 / 20 | 2449 |
| 2 | 2 | 66.6 | 83.9 | 4 / 20 | 2280 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 17 | 18% |
| origin.SleepSiphon 1.7b | 6 | 83% |
| jekl.StoneGhost 0.7 | 1 | 100% |

Hadur died in 31 of 40 rounds, at a mean tick of 1460. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 19 | 61% | 22 |
| origin.SleepSiphon 1.7b | 5 | 16% | 10 |
| jekl.StoneGhost 0.7 | 5 | 16% | 5 |
| ers.nano.hawk.HawkLA 3.0m | 1 | 3% | 1 |
| mld.Wisdom 1.0 | 1 | 3% | 1 |
| pe.minimelee.SandboxMiniMelee 1.1 | 0 | 0% | 1 |

Posture (Hadur's M records, 40 rounds): 29792 melee ticks, 39553 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 18 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 18 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 1.

Targeting waves (40 rounds): 8636 sent, 7634 reached their opponent, 1147 virtual hits (15.0% of those reached).

## Melee bench: F07

hadur117.Hadur 3.26 against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2761017. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 35 over 2 battles (17.5 per battle, most in one battle 26). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.5 | 83.6 | 8 / 40 | 2.48 | 17.3% | 5701 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 20.7% | 23 |
| hadur117.Hadur 3.26 | 2.0 | 17.3% | 8 |
| rtk.Tachikoma 1.0 | 3.0 | 14.5% | 6 |
| rsalesc.melee.Monk 0.3.6c | 4.0 | 13.4% | 2 |
| oog.melee.CapuletDroid 1.1 | 5.0 | 9.7% | 0 |
| franzor.Lizt 1.3.1 | 6.0 | 9.1% | 1 |
| lrem.micro.MoggFanatic 0.2 | 7.5 | 5.4% | 0 |
| exauge.GateKeeper 1.1.121g | 7.5 | 6.3% | 0 |
| skm.PateranBotlock2 1.0 | 9.0 | 2.9% | 0 |
| drd.Dreadknoght 0.9 | 10.0 | 0.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 67.4 | 81.1 | 2 / 20 | 2716 |
| 2 | 2 | 69.6 | 86.1 | 6 / 20 | 2985 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 18 | 22% |
| rtk.Tachikoma 1.0 | 6 | 67% |
| franzor.Lizt 1.3.1 | 1 | 0% |
| rsalesc.melee.Monk 0.3.6c | 1 | 0% |

Hadur died in 32 of 40 rounds, at a mean tick of 1546. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 21 | 66% | 26 |
| rtk.Tachikoma 1.0 | 6 | 19% | 10 |
| rsalesc.melee.Monk 0.3.6c | 2 | 6% | 2 |
| franzor.Lizt 1.3.1 | 2 | 6% | 1 |
| oog.melee.CapuletDroid 1.1 | 1 | 3% | 1 |

Posture (Hadur's M records, 40 rounds): 33062 melee ticks, 30460 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 24 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 24 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 9956 sent, 8980 reached their opponent, 1405 virtual hits (15.6% of those reached).

## Melee bench: F08

hadur117.Hadur 3.26 against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2808582. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 44 over 2 battles (22.0 per battle, most in one battle 30). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 65.7 | 83.9 | 10 / 40 | 2.45 | 16.4% | 4502 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 20.5% | 26 |
| hadur117.Hadur 3.26 | 2.0 | 16.4% | 10 |
| shrub.Vapour v159 | 4.0 | 10.4% | 1 |
| Krabb.sliNk.Garm 0.9u | 4.0 | 10.0% | 1 |
| tm.Yuugao 1.0 | 4.5 | 10.0% | 0 |
| com.spp.robocode.MostlyHarmless 010 | 5.5 | 9.5% | 1 |
| jwst.DAD.DarkAndDarker 1.1 | 7.0 | 7.7% | 1 |
| m3thos.Eva00 1.1 | 8.0 | 7.3% | 0 |
| qualidafial.MajorDick 1.0.1 | 9.0 | 5.0% | 0 |
| zyx.nano.BacillusComma 1.0 | 10.0 | 3.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 66.5 | 85.6 | 6 / 20 | 2406 |
| 2 | 2 | 64.8 | 82.2 | 4 / 20 | 2096 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 19 | 16% |
| Krabb.sliNk.Garm 0.9u | 3 | 100% |
| com.spp.robocode.MostlyHarmless 010 | 2 | 50% |
| tm.Yuugao 1.0 | 2 | 100% |
| shrub.Vapour v159 | 1 | 100% |

Hadur died in 31 of 40 rounds, at a mean tick of 1854. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 19 | 61% | 22 |
| Krabb.sliNk.Garm 0.9u | 4 | 13% | 6 |
| shrub.Vapour v159 | 4 | 13% | 4 |
| jwst.DAD.DarkAndDarker 1.1 | 2 | 6% | 3 |
| tm.Yuugao 1.0 | 1 | 3% | 3 |
| com.spp.robocode.MostlyHarmless 010 | 1 | 3% | 1 |
| zyx.nano.BacillusComma 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 40 rounds): 28058 melee ticks, 41353 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 25 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 25 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 9082 sent, 8007 reached their opponent, 1058 virtual hits (13.2% of those reached).

## Melee bench: F09

hadur117.Hadur 3.26 against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2744350. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 32 over 2 battles (16.0 per battle, most in one battle 16). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.9 | 78.1 | 11 / 40 | 2.98 | 16.4% | 5028 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 19.7% | 19 |
| hadur117.Hadur 3.26 | 2.0 | 16.4% | 11 |
| kc.micro.Figment 1.0 | 3.5 | 13.9% | 2 |
| positive.Portia 1.26e | 3.5 | 14.0% | 8 |
| mc2.enemy.Original 0.9 | 5.5 | 9.1% | 0 |
| yagami.Tidus 0.11 | 6.0 | 8.4% | 0 |
| dft.Calliope 5.6 | 6.5 | 7.2% | 0 |
| step.nanoPri 1.0 | 8.0 | 6.7% | 0 |
| robar.nano.Assertive_Melee 0.2 | 9.0 | 4.3% | 0 |
| pedersen.Grishnakh 1.0 | 10.0 | 0.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 65.7 | 74.4 | 5 / 20 | 2463 |
| 2 | 2 | 68.1 | 81.7 | 6 / 20 | 2565 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 16 | 38% |
| kc.micro.Figment 1.0 | 4 | 50% |
| positive.Portia 1.26e | 3 | 67% |
| mc2.enemy.Original 0.9 | 1 | 100% |

Hadur died in 29 of 40 rounds, at a mean tick of 1356. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 14 | 48% | 20 |
| positive.Portia 1.26e | 4 | 14% | 7 |
| kc.micro.Figment 1.0 | 4 | 14% | 5 |
| mc2.enemy.Original 0.9 | 4 | 14% | 5 |
| yagami.Tidus 0.11 | 1 | 3% | 1 |
| step.nanoPri 1.0 | 1 | 3% | 1 |
| robar.nano.Assertive_Melee 0.2 | 1 | 3% | 1 |

Posture (Hadur's M records, 39 rounds): 28055 melee ticks, 31605 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 27 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (39 rounds): longest scan gap while four or more were alive 17 ticks (39 rounds over 8); rounds whose longest gap at any count was over 8: 39; robots dropped as dead without a death event: 0.

Targeting waves (39 rounds): 8933 sent, 7990 reached their opponent, 1193 virtual hits (14.9% of those reached).

## Melee bench: F10

hadur117.Hadur 3.26 against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2896277. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 34 over 2 battles (17.0 per battle, most in one battle 19). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.7 | 90.6 | 12 / 40 | 1.85 | 18.0% | 5261 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 21.2% | 28 |
| hadur117.Hadur 3.26 | 2.0 | 18.0% | 12 |
| ne.Chimera 1.2 | 3.0 | 11.9% | 0 |
| DTF.Kludgy 1.2b | 4.5 | 10.9% | 0 |
| ejb.Polaris 1.0.1 | 4.5 | 10.7% | 0 |
| tvv.micro.Antares 1.1.1 | 6.0 | 8.8% | 0 |
| vStar.RAFzilla 2.15 | 7.0 | 7.1% | 0 |
| sam.Samspin 1.0 | 8.5 | 4.0% | 0 |
| kurios.DOSexe .9b | 8.5 | 4.6% | 0 |
| Grystrion.RandomTrackerNOREV 1.0 | 10.0 | 2.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 68.5 | 91.7 | 6 / 20 | 2548 |
| 2 | 2 | 68.9 | 89.4 | 6 / 20 | 2713 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 34 | 24% |
| vStar.RAFzilla 2.15 | 1 | 100% |
| DTF.Kludgy 1.2b | 1 | 100% |
| ne.Chimera 1.2 | 1 | 100% |
| ejb.Polaris 1.0.1 | 1 | 100% |

Hadur died in 28 of 40 rounds, at a mean tick of 2143. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 25 | 89% | 34 |
| DTF.Kludgy 1.2b | 2 | 7% | 3 |
| ne.Chimera 1.2 | 1 | 4% | 2 |
| ejb.Polaris 1.0.1 | 0 | 0% | 1 |

Posture (Hadur's M records, 40 rounds): 27814 melee ticks, 56936 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 18 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 18 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 8919 sent, 7981 reached their opponent, 1323 virtual hits (16.6% of those reached).

## Melee bench: F11

hadur117.Hadur 3.26 against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2896925. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 32 over 2 battles (16.0 per battle, most in one battle 20). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 63.8 | 78.3 | 10 / 40 | 2.95 | 15.3% | 3787 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 20.2% | 25 |
| hadur117.Hadur 3.26 | 2.0 | 15.3% | 10 |
| rz.Aleph 0.34 | 3.0 | 14.2% | 2 |
| djc.DynaBot 0.1.1 | 4.0 | 10.5% | 0 |
| cx.mini.Nimrod 0.55 | 5.5 | 8.4% | 1 |
| rdt199.Warlord 0.73 | 5.5 | 7.9% | 0 |
| br2.MobyDickBot 1.6 | 7.5 | 6.8% | 1 |
| KiraNL.Chupacabra 0.4 | 8.0 | 6.6% | 0 |
| uji.YellohFellah 1.0 | 8.5 | 6.0% | 1 |
| stelo.MirrorNano 1.3 | 10.0 | 4.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 64.2 | 78.9 | 6 / 20 | 1935 |
| 2 | 2 | 63.3 | 77.8 | 4 / 20 | 1852 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 15 | 40% |
| cx.mini.Nimrod 0.55 | 2 | 100% |
| rdt199.Warlord 0.73 | 1 | 100% |
| rz.Aleph 0.34 | 1 | 100% |
| uji.YellohFellah 1.0 | 1 | 0% |

Hadur died in 30 of 40 rounds, at a mean tick of 1224. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 14 | 47% | 22 |
| rz.Aleph 0.34 | 5 | 17% | 6 |
| djc.DynaBot 0.1.1 | 4 | 13% | 4 |
| cx.mini.Nimrod 0.55 | 3 | 10% | 4 |
| rdt199.Warlord 0.73 | 1 | 3% | 1 |
| uji.YellohFellah 1.0 | 1 | 3% | 1 |
| br2.MobyDickBot 1.6 | 1 | 3% | 1 |
| KiraNL.Chupacabra 0.4 | 1 | 3% | 1 |

Posture (Hadur's M records, 40 rounds): 31254 melee ticks, 22434 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 27 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 27 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 9807 sent, 8855 reached their opponent, 1069 virtual hits (12.1% of those reached).

## Melee bench: F12

hadur117.Hadur 3.26 against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2554858. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 26 over 2 battles (13.0 per battle, most in one battle 17). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 64.1 | 79.7 | 10 / 40 | 2.83 | 15.6% | 3853 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 18.7% | 26 |
| hadur117.Hadur 3.26 | 2.0 | 15.6% | 10 |
| bts.wiki.RipCurl 0.9b | 3.5 | 11.6% | 0 |
| nat.PallasHawk 1.0 | 4.0 | 11.4% | 2 |
| darkcanuck.Leon 1.01 | 4.5 | 11.3% | 2 |
| brainfade.melee.Genghis 0.36 | 6.5 | 8.5% | 0 |
| jrm.Test0 1.0 | 7.0 | 7.2% | 0 |
| cs.sheldor.Talon 1.1 | 8.0 | 6.2% | 0 |
| stuff.Vlad 0.1 | 8.5 | 5.4% | 0 |
| jp.Perpy 16.0 | 10.0 | 4.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 65.5 | 83.9 | 5 / 20 | 2093 |
| 2 | 2 | 62.7 | 75.6 | 5 / 20 | 1760 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 14 | 7% |
| bts.wiki.RipCurl 0.9b | 4 | 100% |
| nat.PallasHawk 1.0 | 3 | 67% |
| darkcanuck.Leon 1.01 | 2 | 100% |
| brainfade.melee.Genghis 0.36 | 1 | 100% |

Hadur died in 30 of 40 rounds, at a mean tick of 1129. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 14 | 47% | 17 |
| bts.wiki.RipCurl 0.9b | 4 | 13% | 7 |
| nat.PallasHawk 1.0 | 4 | 13% | 5 |
| darkcanuck.Leon 1.01 | 3 | 10% | 4 |
| jrm.Test0 1.0 | 2 | 7% | 2 |
| cs.sheldor.Talon 1.1 | 2 | 7% | 2 |
| stuff.Vlad 0.1 | 1 | 3% | 1 |
| brainfade.melee.Genghis 0.36 | 0 | 0% | 2 |

Posture (Hadur's M records, 40 rounds): 24695 melee ticks, 20510 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 50 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 36 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 8445 sent, 7414 reached their opponent, 982 virtual hits (13.2% of those reached).

## Melee bench: F13

hadur117.Hadur 3.26 against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2646769. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 27 over 2 battles (13.5 per battle, most in one battle 19). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 65.0 | 80.8 | 14 / 40 | 2.73 | 15.8% | 4209 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| ags.Glacier 0.2.11 | 2.0 | 15.2% | 6 |
| hadur117.Hadur 3.26 | 2.0 | 15.8% | 14 |
| aaa.r.ScalarR 0.005g.047 | 2.0 | 16.4% | 15 |
| mn.Combat 3.25.0 | 4.0 | 13.8% | 4 |
| shinh.Entangled 0.3 | 5.0 | 10.3% | 1 |
| gh.micro.Gruweltje 0.7 | 6.0 | 8.7% | 0 |
| apc.Colossus2 0.17 | 7.0 | 6.9% | 0 |
| stelo.Wang 1.0 | 8.0 | 6.0% | 0 |
| maribo.FollowFire 1 | 9.5 | 3.4% | 0 |
| ayk.WallHugger 1.0 | 9.5 | 3.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 64.4 | 78.9 | 6 / 20 | 2056 |
| 2 | 2 | 65.6 | 82.8 | 8 / 20 | 2153 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 7 | 43% |
| mn.Combat 3.25.0 | 6 | 83% |
| ags.Glacier 0.2.11 | 5 | 80% |
| shinh.Entangled 0.3 | 2 | 50% |
| gh.micro.Gruweltje 0.7 | 1 | 100% |

Hadur died in 26 of 40 rounds, at a mean tick of 763. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 9 | 35% | 13 |
| ags.Glacier 0.2.11 | 7 | 27% | 10 |
| mn.Combat 3.25.0 | 5 | 19% | 11 |
| shinh.Entangled 0.3 | 2 | 8% | 2 |
| apc.Colossus2 0.17 | 2 | 8% | 2 |
| stelo.Wang 1.0 | 1 | 4% | 1 |
| gh.micro.Gruweltje 0.7 | 0 | 0% | 1 |

Posture (Hadur's M records, 40 rounds): 28444 melee ticks, 10772 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 57 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 57 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 8409 sent, 7416 reached their opponent, 1003 virtual hits (13.5% of those reached).

