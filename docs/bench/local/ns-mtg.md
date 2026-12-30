# Bench suite: ns.txt

## Melee bench: F01

hadur117.Hadur 3.26mtg against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2982795. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 26 over 2 battles (13.0 per battle, most in one battle 16). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.3 | 81.4 | 9 / 40 | 2.68 | 16.5% | 5437 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 20.0% | 25 |
| hadur117.Hadur 3.26mtg | 2.0 | 16.5% | 9 |
| voidious.Diamond 1.8.28 | 3.0 | 15.4% | 8 |
| simonton.nano.WeekendObsession_Melee 1.0 | 4.5 | 10.0% | 0 |
| sgp.JollyNinja 3.53 | 5.0 | 9.2% | 0 |
| lorneswork.Predator 1.0 | 5.5 | 8.1% | 0 |
| adt.Ar2 1.0 | 7.5 | 6.8% | 0 |
| mz.MicroGodMelee 1 | 8.0 | 6.3% | 0 |
| kawigi.sbf.FloodSonnet 0.9 | 8.5 | 4.6% | 0 |
| skm.butterfly 1.0 | 10.0 | 3.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 65.2 | 77.2 | 4 / 20 | 2718 |
| 2 | 2 | 67.4 | 85.6 | 5 / 20 | 2719 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 20 | 30% |
| voidious.Diamond 1.8.28 | 3 | 67% |
| sgp.JollyNinja 3.53 | 1 | 100% |

Hadur died in 32 of 40 rounds, at a mean tick of 1660. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 20 | 63% | 26 |
| voidious.Diamond 1.8.28 | 10 | 31% | 13 |
| adt.Ar2 1.0 | 1 | 3% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 40 rounds): 29350 melee ticks, 48949 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 58 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 58 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 8757 sent, 7770 reached their opponent, 1289 virtual hits (16.6% of those reached).

## Melee bench: F02

hadur117.Hadur 3.26mtg against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2647716. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 39 over 2 battles (19.5 per battle, most in one battle 24). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.4 | 82.8 | 11 / 40 | 2.55 | 17.5% | 5526 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 18.7% | 19 |
| hadur117.Hadur 3.26mtg | 2.0 | 17.5% | 11 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 3.0 | 11.3% | 3 |
| com.cohesiva.robocode.ManOwaR 1.0 | 4.5 | 10.6% | 1 |
| pulsar.PulsarMax 0.8.9 | 5.5 | 10.1% | 4 |
| lrem.micro.SpikeSoldier 0.4 | 5.5 | 9.8% | 0 |
| Noran.BitchingElk 0.054 | 6.5 | 8.2% | 2 |
| fnc.bandit.Bandit 5.2.0 | 8.5 | 5.4% | 0 |
| sch.Simone 0.3d | 8.5 | 5.9% | 0 |
| stelo.PatternRobot 1.0 | 10.0 | 2.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 66.5 | 80.6 | 4 / 20 | 2771 |
| 2 | 2 | 68.2 | 85.0 | 7 / 20 | 2755 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 18 | 39% |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 3 | 67% |
| pulsar.PulsarMax 0.8.9 | 2 | 50% |
| Noran.BitchingElk 0.054 | 1 | 0% |
| lrem.micro.SpikeSoldier 0.4 | 1 | 100% |

Hadur died in 29 of 40 rounds, at a mean tick of 1262. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 14 | 48% | 21 |
| pulsar.PulsarMax 0.8.9 | 4 | 14% | 5 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 3 | 10% | 5 |
| lrem.micro.SpikeSoldier 0.4 | 3 | 10% | 4 |
| stelo.PatternRobot 1.0 | 2 | 7% | 2 |
| Noran.BitchingElk 0.054 | 2 | 7% | 2 |
| com.cohesiva.robocode.ManOwaR 1.0 | 1 | 3% | 1 |

Posture (Hadur's M records, 40 rounds): 32585 melee ticks, 32650 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 24 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 24 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 11325 sent, 10361 reached their opponent, 1463 virtual hits (14.1% of those reached).

## Melee bench: F03

hadur117.Hadur 3.26mtg against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2965157. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 27 over 2 battles (13.5 per battle, most in one battle 14). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.7 | 84.2 | 7 / 40 | 2.43 | 16.8% | 5622 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 22.3% | 33 |
| hadur117.Hadur 3.26mtg | 2.0 | 16.8% | 7 |
| radnor.DoctorBob 1.42 | 3.0 | 11.7% | 0 |
| vuen.Cake 2.51 | 4.0 | 11.3% | 0 |
| kawigi.nano.Lib 1.0 | 5.0 | 9.9% | 0 |
| adt.Ar1 2.1 | 6.0 | 7.9% | 0 |
| oa.weak.FlyMk1 0.1 | 7.0 | 5.6% | 0 |
| urdos.URDOS 1.3 | 8.5 | 5.1% | 0 |
| bwbaugh.nano.Tirunculus 0.0.0a | 9.0 | 4.9% | 0 |
| ghent.ArthurPanzergon 1.0.0 | 9.5 | 4.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 67.7 | 86.7 | 4 / 20 | 2981 |
| 2 | 2 | 65.6 | 81.7 | 3 / 20 | 2641 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 31 | 19% |
| vuen.Cake 2.51 | 1 | 100% |

Hadur died in 33 of 40 rounds, at a mean tick of 2448. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 26 | 79% | 32 |
| radnor.DoctorBob 1.42 | 3 | 9% | 3 |
| kawigi.nano.Lib 1.0 | 2 | 6% | 2 |
| vuen.Cake 2.51 | 1 | 3% | 2 |
| adt.Ar1 2.1 | 1 | 3% | 1 |

Posture (Hadur's M records, 40 rounds): 25330 melee ticks, 92577 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 26 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 26 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 7356 sent, 6348 reached their opponent, 1222 virtual hits (19.3% of those reached).

## Melee bench: F05

hadur117.Hadur 3.26mtg against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2497298. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 20 over 2 battles (10.0 per battle, most in one battle 11). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 61.4 | 71.1 | 3 / 40 | 3.60 | 13.6% | 3890 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 17.5% | 17 |
| justin.DemonicRage 3.4 | 2.5 | 14.7% | 8 |
| cb.fire.Firestarter 2.0f | 2.5 | 15.8% | 12 |
| hadur117.Hadur 3.26mtg | 4.0 | 13.6% | 3 |
| wompi.Numbat 2.1 | 5.0 | 10.4% | 0 |
| axeBots.HataMoto 3.09 | 6.0 | 8.2% | 0 |
| ms.Ares 0.19 | 7.0 | 8.0% | 0 |
| supersample.SuperBoxBot 1.0 | 8.5 | 4.5% | 0 |
| davidalves.net.DuelistMicroMelee 1.4 | 9.0 | 3.9% | 0 |
| Queens_teamrobot.UltraRazor 1.0 | 9.5 | 3.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 4 | 60.8 | 68.9 | 1 / 20 | 1944 |
| 2 | 4 | 62.1 | 73.3 | 2 / 20 | 1946 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| justin.DemonicRage 3.4 | 5 | 20% |
| aaa.r.ScalarR 0.005g.047 | 4 | 0% |
| cb.fire.Firestarter 2.0f | 2 | 50% |
| ms.Ares 0.19 | 1 | 100% |

Hadur died in 37 of 40 rounds, at a mean tick of 862. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| justin.DemonicRage 3.4 | 12 | 32% | 13 |
| cb.fire.Firestarter 2.0f | 8 | 22% | 9 |
| aaa.r.ScalarR 0.005g.047 | 8 | 22% | 8 |
| wompi.Numbat 2.1 | 3 | 8% | 3 |
| ms.Ares 0.19 | 2 | 5% | 3 |
| axeBots.HataMoto 3.09 | 2 | 5% | 2 |
| Queens_teamrobot.UltraRazor 1.0 | 2 | 5% | 2 |

Posture (Hadur's M records, 40 rounds): 27442 melee ticks, 10169 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 53 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 53 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 8610 sent, 7646 reached their opponent, 1111 virtual hits (14.5% of those reached).

## Melee bench: F06

hadur117.Hadur 3.26mtg against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2869089. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 33 over 2 battles (16.5 per battle, most in one battle 19). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.1 | 83.6 | 13 / 40 | 2.48 | 17.2% | 5168 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 19.6% | 25 |
| hadur117.Hadur 3.26mtg | 2.0 | 17.2% | 13 |
| jekl.StoneGhost 0.7 | 3.0 | 13.0% | 0 |
| origin.SleepSiphon 1.7b | 4.0 | 11.3% | 2 |
| pe.minimelee.SandboxMiniMelee 1.1 | 5.0 | 10.0% | 0 |
| mld.Wisdom 1.0 | 6.0 | 8.6% | 0 |
| gg.Wolverine 2.0 | 7.0 | 7.5% | 0 |
| ers.nano.hawk.HawkLA 3.0m | 8.0 | 6.3% | 0 |
| DBall.NUKE 0.1 | 9.0 | 3.6% | 0 |
| spinnercat.Omen 1.0 | 10.0 | 2.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 64.8 | 77.2 | 4 / 20 | 2290 |
| 2 | 2 | 69.4 | 90.0 | 9 / 20 | 2878 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 18 | 39% |
| jekl.StoneGhost 0.7 | 4 | 100% |
| origin.SleepSiphon 1.7b | 2 | 50% |
| mld.Wisdom 1.0 | 1 | 100% |

Hadur died in 27 of 40 rounds, at a mean tick of 1133. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 13 | 48% | 23 |
| origin.SleepSiphon 1.7b | 5 | 19% | 7 |
| jekl.StoneGhost 0.7 | 5 | 19% | 5 |
| pe.minimelee.SandboxMiniMelee 1.1 | 2 | 7% | 2 |
| mld.Wisdom 1.0 | 1 | 4% | 2 |
| ers.nano.hawk.HawkLA 3.0m | 1 | 4% | 1 |

Posture (Hadur's M records, 40 rounds): 27906 melee ticks, 31173 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 33 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 33 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 8394 sent, 7441 reached their opponent, 1159 virtual hits (15.6% of those reached).

## Melee bench: F07

hadur117.Hadur 3.26mtg against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2413089. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 22 over 2 battles (11.0 per battle, most in one battle 12). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.4 | 89.2 | 18 / 40 | 1.98 | 18.9% | 5917 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 19.6% | 19 |
| hadur117.Hadur 3.26mtg | 2.0 | 18.9% | 18 |
| rtk.Tachikoma 1.0 | 3.5 | 13.3% | 3 |
| rsalesc.melee.Monk 0.3.6c | 3.5 | 12.9% | 0 |
| oog.melee.CapuletDroid 1.1 | 5.0 | 10.5% | 0 |
| franzor.Lizt 1.3.1 | 6.5 | 8.1% | 0 |
| lrem.micro.MoggFanatic 0.2 | 7.0 | 6.8% | 0 |
| exauge.GateKeeper 1.1.121g | 7.5 | 6.2% | 0 |
| skm.PateranBotlock2 1.0 | 9.0 | 2.9% | 0 |
| drd.Dreadknoght 0.9 | 10.0 | 0.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 70.5 | 88.9 | 9 / 20 | 2967 |
| 2 | 2 | 70.2 | 89.4 | 9 / 20 | 2950 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 20 | 40% |
| rtk.Tachikoma 1.0 | 7 | 86% |
| oog.melee.CapuletDroid 1.1 | 2 | 100% |
| rsalesc.melee.Monk 0.3.6c | 2 | 100% |

Hadur died in 22 of 40 rounds, at a mean tick of 1586. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 12 | 55% | 21 |
| rtk.Tachikoma 1.0 | 6 | 27% | 11 |
| oog.melee.CapuletDroid 1.1 | 2 | 9% | 4 |
| rsalesc.melee.Monk 0.3.6c | 2 | 9% | 4 |

Posture (Hadur's M records, 40 rounds): 34306 melee ticks, 35428 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 40 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 40 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 10260 sent, 9262 reached their opponent, 1393 virtual hits (15.0% of those reached).

## Melee bench: F08

hadur117.Hadur 3.26mtg against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2913398. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 29 over 2 battles (14.5 per battle, most in one battle 17). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 65.5 | 81.9 | 10 / 40 | 2.63 | 16.4% | 4809 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 19.8% | 25 |
| hadur117.Hadur 3.26mtg | 2.0 | 16.4% | 10 |
| Krabb.sliNk.Garm 0.9u | 3.0 | 11.5% | 2 |
| shrub.Vapour v159 | 4.5 | 9.7% | 1 |
| tm.Yuugao 1.0 | 4.5 | 9.9% | 0 |
| com.spp.robocode.MostlyHarmless 010 | 6.5 | 8.5% | 0 |
| m3thos.Eva00 1.1 | 6.5 | 8.5% | 0 |
| jwst.DAD.DarkAndDarker 1.1 | 8.0 | 6.9% | 1 |
| qualidafial.MajorDick 1.0.1 | 9.0 | 5.9% | 1 |
| zyx.nano.BacillusComma 1.0 | 10.0 | 2.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 65.6 | 82.2 | 6 / 20 | 2417 |
| 2 | 2 | 65.5 | 81.7 | 4 / 20 | 2392 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 17 | 18% |
| shrub.Vapour v159 | 3 | 100% |
| com.spp.robocode.MostlyHarmless 010 | 2 | 100% |
| Krabb.sliNk.Garm 0.9u | 2 | 50% |
| tm.Yuugao 1.0 | 1 | 100% |
| qualidafial.MajorDick 1.0.1 | 1 | 0% |

Hadur died in 30 of 40 rounds, at a mean tick of 1337. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 19 | 63% | 23 |
| Krabb.sliNk.Garm 0.9u | 4 | 13% | 5 |
| shrub.Vapour v159 | 2 | 7% | 6 |
| com.spp.robocode.MostlyHarmless 010 | 2 | 7% | 3 |
| tm.Yuugao 1.0 | 2 | 7% | 2 |
| m3thos.Eva00 1.1 | 1 | 3% | 1 |

Posture (Hadur's M records, 40 rounds): 26887 melee ticks, 26120 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 26 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 26 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 9075 sent, 8053 reached their opponent, 1162 virtual hits (14.4% of those reached).

## Melee bench: F09

hadur117.Hadur 3.26mtg against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2846937. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 32 over 2 battles (16.0 per battle, most in one battle 16). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 65.3 | 76.1 | 9 / 40 | 3.15 | 15.5% | 4346 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| positive.Portia 1.26e | 1.5 | 16.5% | 8 |
| aaa.r.ScalarR 0.005g.047 | 2.0 | 19.0% | 20 |
| hadur117.Hadur 3.26mtg | 2.5 | 15.5% | 9 |
| kc.micro.Figment 1.0 | 4.0 | 12.9% | 2 |
| yagami.Tidus 0.11 | 5.0 | 9.2% | 0 |
| mc2.enemy.Original 0.9 | 6.0 | 8.3% | 1 |
| dft.Calliope 5.6 | 7.0 | 7.4% | 0 |
| step.nanoPri 1.0 | 8.0 | 5.8% | 0 |
| robar.nano.Assertive_Melee 0.2 | 9.0 | 4.5% | 0 |
| pedersen.Grishnakh 1.0 | 10.0 | 0.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 67.6 | 81.7 | 6 / 20 | 2463 |
| 2 | 3 | 63.0 | 70.6 | 3 / 20 | 1883 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| positive.Portia 1.26e | 10 | 70% |
| aaa.r.ScalarR 0.005g.047 | 10 | 10% |
| kc.micro.Figment 1.0 | 2 | 50% |
| mc2.enemy.Original 0.9 | 1 | 0% |

Hadur died in 31 of 40 rounds, at a mean tick of 923. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 12 | 39% | 15 |
| positive.Portia 1.26e | 10 | 32% | 13 |
| kc.micro.Figment 1.0 | 6 | 19% | 8 |
| yagami.Tidus 0.11 | 2 | 6% | 2 |
| mc2.enemy.Original 0.9 | 1 | 3% | 1 |
| dft.Calliope 5.6 | 0 | 0% | 1 |

Posture (Hadur's M records, 40 rounds): 30341 melee ticks, 11304 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 38 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 38 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 9466 sent, 8440 reached their opponent, 1270 virtual hits (15.0% of those reached).

## Melee bench: F10

hadur117.Hadur 3.26mtg against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2838997. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 30 over 2 battles (15.0 per battle, most in one battle 15). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.3 | 87.8 | 9 / 40 | 2.10 | 17.1% | 5115 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 21.2% | 30 |
| hadur117.Hadur 3.26mtg | 2.0 | 17.1% | 9 |
| DTF.Kludgy 1.2b | 3.0 | 12.5% | 1 |
| ne.Chimera 1.2 | 4.0 | 10.5% | 0 |
| ejb.Polaris 1.0.1 | 5.0 | 9.8% | 1 |
| tvv.micro.Antares 1.1.1 | 6.5 | 8.3% | 0 |
| vStar.RAFzilla 2.15 | 6.5 | 8.2% | 0 |
| kurios.DOSexe .9b | 8.0 | 5.2% | 0 |
| Grystrion.RandomTrackerNOREV 1.0 | 9.5 | 3.3% | 0 |
| sam.Samspin 1.0 | 9.5 | 3.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 67.6 | 86.7 | 5 / 20 | 2644 |
| 2 | 2 | 66.9 | 88.9 | 4 / 20 | 2471 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 29 | 24% |
| DTF.Kludgy 1.2b | 1 | 100% |
| ne.Chimera 1.2 | 1 | 100% |

Hadur died in 32 of 40 rounds, at a mean tick of 1963. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 25 | 78% | 33 |
| DTF.Kludgy 1.2b | 4 | 13% | 4 |
| ejb.Polaris 1.0.1 | 1 | 3% | 1 |
| ne.Chimera 1.2 | 1 | 3% | 1 |
| Grystrion.RandomTrackerNOREV 1.0 | 0 | 0% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 40 rounds): 30072 melee ticks, 55373 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 17 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 17 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 9081 sent, 8139 reached their opponent, 1281 virtual hits (15.7% of those reached).

## Melee bench: F11

hadur117.Hadur 3.26mtg against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2598427. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 32 over 2 battles (16.0 per battle, most in one battle 20). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 59.3 | 67.2 | 7 / 40 | 3.95 | 13.0% | 3406 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 18.0% | 22 |
| rz.Aleph 0.34 | 2.5 | 14.6% | 5 |
| cx.mini.Nimrod 0.55 | 3.0 | 12.5% | 2 |
| hadur117.Hadur 3.26mtg | 3.5 | 13.0% | 7 |
| djc.DynaBot 0.1.1 | 5.5 | 8.9% | 1 |
| rdt199.Warlord 0.73 | 5.5 | 8.6% | 1 |
| br2.MobyDickBot 1.6 | 7.0 | 7.7% | 1 |
| KiraNL.Chupacabra 0.4 | 8.0 | 6.4% | 0 |
| uji.YellohFellah 1.0 | 9.0 | 6.0% | 1 |
| stelo.MirrorNano 1.3 | 10.0 | 4.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 3 | 61.1 | 70.0 | 5 / 20 | 1893 |
| 2 | 4 | 57.5 | 64.4 | 2 / 20 | 1513 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 7 | 29% |
| rz.Aleph 0.34 | 6 | 50% |
| uji.YellohFellah 1.0 | 1 | 100% |
| djc.DynaBot 0.1.1 | 1 | 100% |

Hadur died in 33 of 40 rounds, at a mean tick of 769. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rz.Aleph 0.34 | 13 | 39% | 17 |
| aaa.r.ScalarR 0.005g.047 | 10 | 30% | 12 |
| rdt199.Warlord 0.73 | 4 | 12% | 4 |
| cx.mini.Nimrod 0.55 | 2 | 6% | 3 |
| djc.DynaBot 0.1.1 | 2 | 6% | 2 |
| stelo.MirrorNano 1.3 | 1 | 3% | 1 |
| uji.YellohFellah 1.0 | 1 | 3% | 1 |

Posture (Hadur's M records, 40 rounds): 27917 melee ticks, 8273 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 66 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 66 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 9399 sent, 8352 reached their opponent, 1101 virtual hits (13.2% of those reached).

## Melee bench: F12

hadur117.Hadur 3.26mtg against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2861760. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 28 over 2 battles (14.0 per battle, most in one battle 14). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 63.7 | 80.6 | 10 / 40 | 2.75 | 15.5% | 3607 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 17.7% | 22 |
| hadur117.Hadur 3.26mtg | 2.0 | 15.5% | 10 |
| bts.wiki.RipCurl 0.9b | 3.0 | 13.2% | 2 |
| nat.PallasHawk 1.0 | 4.0 | 10.7% | 2 |
| darkcanuck.Leon 1.01 | 5.0 | 10.3% | 2 |
| brainfade.melee.Genghis 0.36 | 6.0 | 8.4% | 2 |
| jrm.Test0 1.0 | 7.0 | 7.4% | 0 |
| cs.sheldor.Talon 1.1 | 8.0 | 7.0% | 0 |
| stuff.Vlad 0.1 | 9.0 | 5.5% | 0 |
| jp.Perpy 16.0 | 10.0 | 4.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 64.8 | 83.3 | 5 / 20 | 1892 |
| 2 | 2 | 62.7 | 77.8 | 5 / 20 | 1715 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 18 | 22% |
| bts.wiki.RipCurl 0.9b | 4 | 75% |
| nat.PallasHawk 1.0 | 2 | 100% |
| brainfade.melee.Genghis 0.36 | 1 | 0% |
| jrm.Test0 1.0 | 1 | 100% |

Hadur died in 30 of 40 rounds, at a mean tick of 1178. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 16 | 53% | 22 |
| bts.wiki.RipCurl 0.9b | 8 | 27% | 9 |
| jrm.Test0 1.0 | 2 | 7% | 3 |
| nat.PallasHawk 1.0 | 1 | 3% | 3 |
| cs.sheldor.Talon 1.1 | 1 | 3% | 1 |
| brainfade.melee.Genghis 0.36 | 1 | 3% | 1 |
| darkcanuck.Leon 1.01 | 1 | 3% | 1 |

Posture (Hadur's M records, 40 rounds): 25795 melee ticks, 24491 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 39 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 39 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 8627 sent, 7642 reached their opponent, 1048 virtual hits (13.7% of those reached).

## Melee bench: F13

hadur117.Hadur 3.26mtg against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2952778. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 29 over 2 battles (14.5 per battle, most in one battle 16). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 64.1 | 80.6 | 4 / 40 | 2.75 | 15.2% | 4546 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 17.7% | 24 |
| ags.Glacier 0.2.11 | 2.5 | 14.7% | 7 |
| hadur117.Hadur 3.26mtg | 2.5 | 15.2% | 4 |
| mn.Combat 3.25.0 | 4.0 | 13.5% | 6 |
| shinh.Entangled 0.3 | 5.5 | 9.9% | 0 |
| gh.micro.Gruweltje 0.7 | 5.5 | 9.5% | 0 |
| apc.Colossus2 0.17 | 7.0 | 6.3% | 0 |
| stelo.Wang 1.0 | 8.0 | 6.0% | 0 |
| maribo.FollowFire 1 | 9.0 | 4.3% | 0 |
| ayk.WallHugger 1.0 | 10.0 | 2.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 3 | 64.8 | 81.7 | 2 / 20 | 2293 |
| 2 | 2 | 63.4 | 79.4 | 2 / 20 | 2253 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 11 | 9% |
| mn.Combat 3.25.0 | 4 | 50% |
| ags.Glacier 0.2.11 | 3 | 0% |
| shinh.Entangled 0.3 | 1 | 100% |

Hadur died in 37 of 40 rounds, at a mean tick of 1174. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 16 | 43% | 17 |
| ags.Glacier 0.2.11 | 9 | 24% | 9 |
| mn.Combat 3.25.0 | 6 | 16% | 8 |
| shinh.Entangled 0.3 | 3 | 8% | 4 |
| gh.micro.Gruweltje 0.7 | 2 | 5% | 2 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 40 rounds): 30359 melee ticks, 17929 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 24 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 24 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 8574 sent, 7558 reached their opponent, 990 virtual hits (13.1% of those reached).

