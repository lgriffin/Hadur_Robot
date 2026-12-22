# Bench suite: ns.txt

## Melee bench: F01

hadur117.Hadur 3.27lp against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3684639. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 25 over 2 battles (12.5 per battle, most in one battle 13). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.6 | 83.9 | 9 / 40 | 2.45 | 16.7% | 5098 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 20.5% | 27 |
| hadur117.Hadur 3.27lp | 2.0 | 16.7% | 9 |
| voidious.Diamond 1.8.28 | 3.0 | 15.3% | 5 |
| sgp.JollyNinja 3.53 | 4.0 | 10.5% | 0 |
| simonton.nano.WeekendObsession_Melee 1.0 | 5.5 | 8.4% | 0 |
| lorneswork.Predator 1.0 | 5.5 | 8.4% | 0 |
| mz.MicroGodMelee 1 | 7.5 | 5.7% | 0 |
| adt.Ar2 1.0 | 7.5 | 6.3% | 0 |
| kawigi.sbf.FloodSonnet 0.9 | 9.0 | 4.7% | 0 |
| skm.butterfly 1.0 | 10.0 | 3.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 67.0 | 83.9 | 5 / 20 | 2711 |
| 2 | 2 | 66.2 | 83.9 | 4 / 20 | 2387 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 21 | 24% |
| voidious.Diamond 1.8.28 | 5 | 80% |

Hadur died in 31 of 40 rounds, at a mean tick of 1571. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 20 | 65% | 25 |
| voidious.Diamond 1.8.28 | 9 | 29% | 13 |
| sgp.JollyNinja 3.53 | 1 | 3% | 1 |
| simonton.nano.WeekendObsession_Melee 1.0 | 1 | 3% | 1 |

Posture (Hadur's M records, 40 rounds): 30720 melee ticks, 48879 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 56 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 56 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 9160 sent, 8142 reached their opponent, 1241 virtual hits (15.2% of those reached).

## Melee bench: F02

hadur117.Hadur 3.27lp against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3590349. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 33 over 2 battles (16.5 per battle, most in one battle 23). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.1 | 88.9 | 17 / 40 | 2.00 | 18.6% | 5340 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27lp | 1.5 | 18.6% | 17 |
| aaa.r.ScalarR 0.005g.047 | 1.5 | 18.8% | 17 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 4.0 | 11.0% | 1 |
| pulsar.PulsarMax 0.8.9 | 4.0 | 11.3% | 3 |
| lrem.micro.SpikeSoldier 0.4 | 4.5 | 9.9% | 1 |
| com.cohesiva.robocode.ManOwaR 1.0 | 5.5 | 9.4% | 0 |
| fnc.bandit.Bandit 5.2.0 | 7.0 | 7.9% | 0 |
| Noran.BitchingElk 0.054 | 8.0 | 6.6% | 1 |
| sch.Simone 0.3d | 9.0 | 4.7% | 0 |
| stelo.PatternRobot 1.0 | 10.0 | 2.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.1 | 90.6 | 10 / 20 | 2595 |
| 2 | 2 | 69.0 | 87.2 | 7 / 20 | 2745 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 23 | 48% |
| com.cohesiva.robocode.ManOwaR 1.0 | 5 | 100% |
| pulsar.PulsarMax 0.8.9 | 3 | 33% |

Hadur died in 24 of 40 rounds, at a mean tick of 1557. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 15 | 63% | 23 |
| pulsar.PulsarMax 0.8.9 | 5 | 21% | 8 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 1 | 4% | 2 |
| lrem.micro.SpikeSoldier 0.4 | 1 | 4% | 1 |
| Noran.BitchingElk 0.054 | 1 | 4% | 1 |
| fnc.bandit.Bandit 5.2.0 | 1 | 4% | 1 |
| com.cohesiva.robocode.ManOwaR 1.0 | 0 | 0% | 4 |

Posture (Hadur's M records, 40 rounds): 33718 melee ticks, 33717 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 39 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 39 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 11200 sent, 10209 reached their opponent, 1433 virtual hits (14.0% of those reached).

## Melee bench: F03

hadur117.Hadur 3.27lp against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3134511. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 19 over 2 battles (9.5 per battle, most in one battle 12). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.7 | 89.7 | 12 / 40 | 1.93 | 18.2% | 6034 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 22.2% | 28 |
| hadur117.Hadur 3.27lp | 2.0 | 18.2% | 12 |
| radnor.DoctorBob 1.42 | 3.5 | 11.0% | 0 |
| kawigi.nano.Lib 1.0 | 4.0 | 10.6% | 0 |
| vuen.Cake 2.51 | 4.5 | 10.4% | 0 |
| oa.weak.FlyMk1 0.1 | 6.5 | 7.0% | 0 |
| adt.Ar1 2.1 | 6.5 | 6.5% | 0 |
| urdos.URDOS 1.3 | 8.0 | 5.6% | 0 |
| ghent.ArthurPanzergon 1.0.0 | 9.5 | 4.3% | 0 |
| bwbaugh.nano.Tirunculus 0.0.0a | 9.5 | 4.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 69.9 | 93.3 | 8 / 20 | 3155 |
| 2 | 2 | 67.5 | 86.1 | 4 / 20 | 2879 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 37 | 32% |

Hadur died in 28 of 40 rounds, at a mean tick of 3677. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 25 | 89% | 37 |
| radnor.DoctorBob 1.42 | 2 | 7% | 2 |
| urdos.URDOS 1.3 | 1 | 4% | 1 |

Posture (Hadur's M records, 40 rounds): 27204 melee ticks, 118784 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 33 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 33 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 7864 sent, 6845 reached their opponent, 1222 virtual hits (17.9% of those reached).

## Melee bench: F05

hadur117.Hadur 3.27lp against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3059419. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 24 over 2 battles (12.0 per battle, most in one battle 13). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 62.4 | 70.3 | 5 / 40 | 3.68 | 13.9% | 4348 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 19.4% | 23 |
| cb.fire.Firestarter 2.0f | 2.0 | 15.6% | 10 |
| justin.DemonicRage 3.4 | 3.5 | 13.1% | 0 |
| hadur117.Hadur 3.27lp | 3.5 | 13.9% | 5 |
| wompi.Numbat 2.1 | 5.0 | 11.8% | 2 |
| ms.Ares 0.19 | 6.0 | 8.4% | 0 |
| axeBots.HataMoto 3.09 | 7.0 | 7.4% | 0 |
| supersample.SuperBoxBot 1.0 | 8.0 | 4.1% | 0 |
| Queens_teamrobot.UltraRazor 1.0 | 9.5 | 2.9% | 0 |
| davidalves.net.DuelistMicroMelee 1.4 | 9.5 | 3.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 4 | 61.3 | 67.2 | 2 / 20 | 2168 |
| 2 | 3 | 63.6 | 73.3 | 3 / 20 | 2180 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 8 | 25% |
| ms.Ares 0.19 | 1 | 100% |
| justin.DemonicRage 3.4 | 1 | 100% |
| cb.fire.Firestarter 2.0f | 1 | 0% |
| axeBots.HataMoto 3.09 | 1 | 100% |

Hadur died in 35 of 40 rounds, at a mean tick of 915. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 12 | 34% | 15 |
| justin.DemonicRage 3.4 | 8 | 23% | 9 |
| wompi.Numbat 2.1 | 7 | 20% | 7 |
| cb.fire.Firestarter 2.0f | 4 | 11% | 4 |
| ms.Ares 0.19 | 2 | 6% | 3 |
| davidalves.net.DuelistMicroMelee 1.4 | 1 | 3% | 1 |
| axeBots.HataMoto 3.09 | 1 | 3% | 1 |

Posture (Hadur's M records, 40 rounds): 27908 melee ticks, 15283 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 71 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 71 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 8989 sent, 7958 reached their opponent, 1133 virtual hits (14.2% of those reached).

## Melee bench: F06

hadur117.Hadur 3.27lp against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3206692. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 25 over 2 battles (12.5 per battle, most in one battle 13). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.5 | 81.4 | 10 / 40 | 2.68 | 16.6% | 4948 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 21.0% | 29 |
| hadur117.Hadur 3.27lp | 2.0 | 16.6% | 10 |
| jekl.StoneGhost 0.7 | 3.0 | 13.1% | 0 |
| origin.SleepSiphon 1.7b | 4.0 | 11.7% | 3 |
| pe.minimelee.SandboxMiniMelee 1.1 | 5.0 | 10.4% | 0 |
| mld.Wisdom 1.0 | 6.0 | 7.7% | 0 |
| gg.Wolverine 2.0 | 7.0 | 6.7% | 0 |
| ers.nano.hawk.HawkLA 3.0m | 8.0 | 5.7% | 0 |
| DBall.NUKE 0.1 | 9.5 | 3.8% | 0 |
| spinnercat.Omen 1.0 | 9.5 | 3.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 64.9 | 75.6 | 4 / 20 | 2378 |
| 2 | 2 | 68.2 | 87.2 | 6 / 20 | 2570 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 20 | 35% |
| origin.SleepSiphon 1.7b | 2 | 100% |
| jekl.StoneGhost 0.7 | 1 | 100% |

Hadur died in 30 of 40 rounds, at a mean tick of 1582. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 18 | 60% | 25 |
| origin.SleepSiphon 1.7b | 7 | 23% | 9 |
| jekl.StoneGhost 0.7 | 2 | 7% | 3 |
| ers.nano.hawk.HawkLA 3.0m | 1 | 3% | 1 |
| mld.Wisdom 1.0 | 1 | 3% | 1 |
| pe.minimelee.SandboxMiniMelee 1.1 | 1 | 3% | 1 |

Posture (Hadur's M records, 40 rounds): 28900 melee ticks, 39940 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 25 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 25 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 8633 sent, 7645 reached their opponent, 1205 virtual hits (15.8% of those reached).

## Melee bench: F07

hadur117.Hadur 3.27lp against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3170746. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 54 over 2 battles (27.0 per battle, most in one battle 33). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.4 | 90.0 | 14 / 40 | 1.90 | 18.9% | 6104 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 20.9% | 25 |
| hadur117.Hadur 3.27lp | 2.0 | 18.9% | 14 |
| rtk.Tachikoma 1.0 | 3.5 | 12.8% | 0 |
| rsalesc.melee.Monk 0.3.6c | 3.5 | 12.0% | 0 |
| oog.melee.CapuletDroid 1.1 | 5.5 | 9.5% | 0 |
| franzor.Lizt 1.3.1 | 5.5 | 9.0% | 1 |
| exauge.GateKeeper 1.1.121g | 7.5 | 6.5% | 0 |
| lrem.micro.MoggFanatic 0.2 | 7.5 | 6.2% | 0 |
| skm.PateranBotlock2 1.0 | 9.0 | 3.6% | 0 |
| drd.Dreadknoght 0.9 | 10.0 | 0.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 70.2 | 90.0 | 5 / 20 | 3107 |
| 2 | 2 | 70.6 | 90.0 | 9 / 20 | 2997 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 28 | 29% |
| rtk.Tachikoma 1.0 | 4 | 100% |
| franzor.Lizt 1.3.1 | 2 | 50% |
| rsalesc.melee.Monk 0.3.6c | 1 | 100% |

Hadur died in 26 of 40 rounds, at a mean tick of 2506. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 21 | 81% | 31 |
| rtk.Tachikoma 1.0 | 4 | 15% | 7 |
| franzor.Lizt 1.3.1 | 1 | 4% | 0 |
| oog.melee.CapuletDroid 1.1 | 0 | 0% | 1 |
| rsalesc.melee.Monk 0.3.6c | 0 | 0% | 1 |

Posture (Hadur's M records, 40 rounds): 32326 melee ticks, 66356 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 30 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 30 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 9839 sent, 8876 reached their opponent, 1414 virtual hits (15.9% of those reached).

## Melee bench: F08

hadur117.Hadur 3.27lp against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3437214. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 52 over 2 battles (26.0 per battle, most in one battle 27). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.9 | 86.4 | 16 / 40 | 2.23 | 17.4% | 4805 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.5 | 18.8% | 18 |
| hadur117.Hadur 3.27lp | 1.5 | 17.4% | 16 |
| shrub.Vapour v159 | 3.5 | 11.3% | 0 |
| tm.Yuugao 1.0 | 4.0 | 10.9% | 3 |
| Krabb.sliNk.Garm 0.9u | 4.5 | 10.5% | 3 |
| m3thos.Eva00 1.1 | 6.0 | 8.2% | 0 |
| com.spp.robocode.MostlyHarmless 010 | 7.5 | 6.7% | 0 |
| jwst.DAD.DarkAndDarker 1.1 | 7.5 | 6.9% | 0 |
| qualidafial.MajorDick 1.0.1 | 9.0 | 5.5% | 0 |
| zyx.nano.BacillusComma 1.0 | 10.0 | 3.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 64.2 | 78.9 | 5 / 20 | 2259 |
| 2 | 1 | 69.5 | 93.9 | 11 / 20 | 2546 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 25 | 48% |
| tm.Yuugao 1.0 | 3 | 33% |
| Krabb.sliNk.Garm 0.9u | 2 | 100% |
| jwst.DAD.DarkAndDarker 1.1 | 1 | 100% |

Hadur died in 24 of 40 rounds, at a mean tick of 1717. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 15 | 63% | 28 |
| tm.Yuugao 1.0 | 3 | 13% | 4 |
| Krabb.sliNk.Garm 0.9u | 3 | 13% | 3 |
| shrub.Vapour v159 | 2 | 8% | 4 |
| com.spp.robocode.MostlyHarmless 010 | 1 | 4% | 1 |

Posture (Hadur's M records, 40 rounds): 28814 melee ticks, 54330 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 37 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 37 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 9260 sent, 8283 reached their opponent, 1234 virtual hits (14.9% of those reached).

## Melee bench: F09

hadur117.Hadur 3.27lp against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3143423. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 49 over 2 battles (24.5 per battle, most in one battle 34). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 65.9 | 78.1 | 7 / 40 | 2.98 | 15.8% | 4714 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 19.9% | 24 |
| hadur117.Hadur 3.27lp | 2.0 | 15.8% | 7 |
| positive.Portia 1.26e | 3.0 | 14.4% | 5 |
| kc.micro.Figment 1.0 | 4.0 | 12.3% | 2 |
| mc2.enemy.Original 0.9 | 5.5 | 9.5% | 2 |
| yagami.Tidus 0.11 | 5.5 | 9.0% | 0 |
| step.nanoPri 1.0 | 7.0 | 7.7% | 0 |
| dft.Calliope 5.6 | 8.0 | 6.7% | 0 |
| robar.nano.Assertive_Melee 0.2 | 9.0 | 4.2% | 0 |
| pedersen.Grishnakh 1.0 | 10.0 | 0.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 66.9 | 80.0 | 4 / 20 | 2502 |
| 2 | 2 | 64.8 | 76.1 | 3 / 20 | 2212 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 13 | 23% |
| kc.micro.Figment 1.0 | 3 | 67% |
| positive.Portia 1.26e | 2 | 100% |

Hadur died in 33 of 40 rounds, at a mean tick of 959. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 12 | 36% | 15 |
| kc.micro.Figment 1.0 | 6 | 18% | 8 |
| positive.Portia 1.26e | 6 | 18% | 8 |
| mc2.enemy.Original 0.9 | 4 | 12% | 4 |
| yagami.Tidus 0.11 | 2 | 6% | 2 |
| dft.Calliope 5.6 | 2 | 6% | 2 |
| step.nanoPri 1.0 | 1 | 3% | 1 |

Posture (Hadur's M records, 40 rounds): 31443 melee ticks, 16360 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 35 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 35 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 9425 sent, 8443 reached their opponent, 1255 virtual hits (14.9% of those reached).

## Melee bench: F10

hadur117.Hadur 3.27lp against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3276792. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 46 over 2 battles (23.0 per battle, most in one battle 25). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.6 | 86.9 | 11 / 40 | 2.18 | 17.2% | 5322 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 20.8% | 27 |
| hadur117.Hadur 3.27lp | 2.0 | 17.2% | 11 |
| DTF.Kludgy 1.2b | 3.0 | 12.7% | 2 |
| ejb.Polaris 1.0.1 | 4.5 | 10.5% | 0 |
| ne.Chimera 1.2 | 4.5 | 10.9% | 0 |
| vStar.RAFzilla 2.15 | 6.5 | 8.6% | 1 |
| tvv.micro.Antares 1.1.1 | 6.5 | 8.4% | 0 |
| kurios.DOSexe .9b | 8.5 | 4.4% | 0 |
| sam.Samspin 1.0 | 9.0 | 3.3% | 0 |
| Grystrion.RandomTrackerNOREV 1.0 | 9.5 | 3.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 67.9 | 87.2 | 3 / 20 | 2789 |
| 2 | 2 | 67.4 | 86.7 | 8 / 20 | 2533 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 26 | 27% |
| DTF.Kludgy 1.2b | 3 | 100% |
| vStar.RAFzilla 2.15 | 1 | 100% |

Hadur died in 30 of 40 rounds, at a mean tick of 1796. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 21 | 70% | 28 |
| DTF.Kludgy 1.2b | 5 | 17% | 8 |
| ne.Chimera 1.2 | 2 | 7% | 2 |
| ejb.Polaris 1.0.1 | 1 | 3% | 1 |
| vStar.RAFzilla 2.15 | 0 | 0% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 40 rounds): 29568 melee ticks, 47038 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 19 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 19 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 9084 sent, 8094 reached their opponent, 1294 virtual hits (16.0% of those reached).

## Melee bench: F11

hadur117.Hadur 3.27lp against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=4492772. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 24 over 2 battles (12.0 per battle, most in one battle 14). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 64.6 | 79.4 | 10 / 40 | 2.85 | 15.7% | 4127 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 19.6% | 23 |
| hadur117.Hadur 3.27lp | 2.0 | 15.7% | 10 |
| rz.Aleph 0.34 | 3.5 | 13.2% | 3 |
| cx.mini.Nimrod 0.55 | 4.0 | 11.6% | 2 |
| djc.DynaBot 0.1.1 | 4.5 | 9.3% | 1 |
| uji.YellohFellah 1.0 | 6.5 | 7.3% | 1 |
| rdt199.Warlord 0.73 | 7.0 | 7.0% | 1 |
| KiraNL.Chupacabra 0.4 | 8.0 | 6.6% | 0 |
| br2.MobyDickBot 1.6 | 8.5 | 6.4% | 0 |
| stelo.MirrorNano 1.3 | 10.0 | 3.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 64.3 | 80.6 | 4 / 20 | 2031 |
| 2 | 2 | 64.8 | 78.3 | 6 / 20 | 2096 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 14 | 29% |
| rz.Aleph 0.34 | 3 | 100% |
| cx.mini.Nimrod 0.55 | 2 | 50% |
| uji.YellohFellah 1.0 | 1 | 100% |
| br2.MobyDickBot 1.6 | 1 | 100% |

Hadur died in 30 of 40 rounds, at a mean tick of 1225. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 15 | 50% | 19 |
| rz.Aleph 0.34 | 5 | 17% | 7 |
| cx.mini.Nimrod 0.55 | 4 | 13% | 5 |
| rdt199.Warlord 0.73 | 2 | 7% | 3 |
| djc.DynaBot 0.1.1 | 2 | 7% | 2 |
| br2.MobyDickBot 1.6 | 1 | 3% | 2 |
| KiraNL.Chupacabra 0.4 | 1 | 3% | 1 |
| uji.YellohFellah 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 40 rounds): 29888 melee ticks, 25337 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 49 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 49 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 9703 sent, 8712 reached their opponent, 1125 virtual hits (12.9% of those reached).

## Melee bench: F12

hadur117.Hadur 3.27lp against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3350751. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 29 over 2 battles (14.5 per battle, most in one battle 16). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 65.0 | 83.9 | 13 / 40 | 2.45 | 16.2% | 3714 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 18.7% | 24 |
| hadur117.Hadur 3.27lp | 2.0 | 16.2% | 13 |
| darkcanuck.Leon 1.01 | 4.0 | 11.5% | 0 |
| bts.wiki.RipCurl 0.9b | 4.0 | 11.5% | 0 |
| nat.PallasHawk 1.0 | 4.0 | 10.3% | 2 |
| brainfade.melee.Genghis 0.36 | 6.0 | 9.1% | 0 |
| jrm.Test0 1.0 | 7.5 | 7.1% | 0 |
| cs.sheldor.Talon 1.1 | 8.0 | 5.9% | 0 |
| stuff.Vlad 0.1 | 8.5 | 5.4% | 1 |
| jp.Perpy 16.0 | 10.0 | 4.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 62.8 | 78.3 | 5 / 20 | 1622 |
| 2 | 2 | 67.3 | 89.4 | 8 / 20 | 2092 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 19 | 21% |
| bts.wiki.RipCurl 0.9b | 5 | 100% |
| darkcanuck.Leon 1.01 | 3 | 100% |
| nat.PallasHawk 1.0 | 1 | 100% |

Hadur died in 27 of 40 rounds, at a mean tick of 1239. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 17 | 63% | 22 |
| bts.wiki.RipCurl 0.9b | 4 | 15% | 6 |
| nat.PallasHawk 1.0 | 2 | 7% | 3 |
| cs.sheldor.Talon 1.1 | 1 | 4% | 1 |
| jrm.Test0 1.0 | 1 | 4% | 1 |
| stuff.Vlad 0.1 | 1 | 4% | 1 |
| brainfade.melee.Genghis 0.36 | 1 | 4% | 1 |
| darkcanuck.Leon 1.01 | 0 | 0% | 5 |

Posture (Hadur's M records, 40 rounds): 26805 melee ticks, 23777 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 34 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 32 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 8663 sent, 7612 reached their opponent, 1090 virtual hits (14.3% of those reached).

## Melee bench: F13

hadur117.Hadur 3.27lp against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3113872. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 32 over 2 battles (16.0 per battle, most in one battle 16). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 61.7 | 73.3 | 5 / 40 | 3.40 | 13.8% | 3743 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 18.0% | 23 |
| mn.Combat 3.25.0 | 2.5 | 14.8% | 8 |
| hadur117.Hadur 3.27lp | 3.0 | 13.8% | 5 |
| ags.Glacier 0.2.11 | 3.5 | 14.6% | 3 |
| shinh.Entangled 0.3 | 5.5 | 9.7% | 0 |
| gh.micro.Gruweltje 0.7 | 5.5 | 9.8% | 1 |
| apc.Colossus2 0.17 | 7.5 | 6.3% | 0 |
| stelo.Wang 1.0 | 7.5 | 6.5% | 0 |
| maribo.FollowFire 1 | 9.0 | 3.5% | 0 |
| ayk.WallHugger 1.0 | 10.0 | 3.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 64.0 | 80.6 | 4 / 20 | 1842 |
| 2 | 4 | 59.3 | 66.1 | 1 / 20 | 1901 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 9 | 11% |
| ags.Glacier 0.2.11 | 3 | 100% |
| mn.Combat 3.25.0 | 3 | 0% |
| gh.micro.Gruweltje 0.7 | 1 | 100% |

Hadur died in 35 of 40 rounds, at a mean tick of 814. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 13 | 37% | 14 |
| ags.Glacier 0.2.11 | 8 | 23% | 10 |
| mn.Combat 3.25.0 | 5 | 14% | 6 |
| gh.micro.Gruweltje 0.7 | 4 | 11% | 5 |
| apc.Colossus2 0.17 | 3 | 9% | 3 |
| shinh.Entangled 0.3 | 1 | 3% | 1 |
| stelo.Wang 1.0 | 1 | 3% | 1 |

Posture (Hadur's M records, 40 rounds): 27173 melee ticks, 8272 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 34 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 34 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 8073 sent, 7053 reached their opponent, 977 virtual hits (13.9% of those reached).

