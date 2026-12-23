# Bench suite: ns.txt

## Melee bench: F01

hadur117.Hadur 3.27aa against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3041979. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 15 over 2 battles (7.5 per battle, most in one battle 9). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 65.2 | 80.0 | 8 / 40 | 2.80 | 15.8% | 5135 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.5 | 17.8% | 16 |
| voidious.Diamond 1.8.28 | 1.5 | 17.2% | 13 |
| hadur117.Hadur 3.27aa | 3.0 | 15.8% | 8 |
| sgp.JollyNinja 3.53 | 4.5 | 11.0% | 4 |
| simonton.nano.WeekendObsession_Melee 1.0 | 4.5 | 10.1% | 0 |
| lorneswork.Predator 1.0 | 6.0 | 8.0% | 0 |
| mz.MicroGodMelee 1 | 7.0 | 7.0% | 0 |
| adt.Ar2 1.0 | 8.0 | 5.6% | 0 |
| skm.butterfly 1.0 | 9.5 | 3.4% | 0 |
| kawigi.sbf.FloodSonnet 0.9 | 9.5 | 4.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 3 | 65.9 | 80.6 | 4 / 20 | 2675 |
| 2 | 3 | 64.6 | 79.4 | 4 / 20 | 2460 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| voidious.Diamond 1.8.28 | 10 | 70% |
| aaa.r.ScalarR 0.005g.047 | 8 | 13% |
| sgp.JollyNinja 3.53 | 1 | 0% |

Hadur died in 33 of 40 rounds, at a mean tick of 1361. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 16 | 48% | 18 |
| voidious.Diamond 1.8.28 | 7 | 21% | 13 |
| lorneswork.Predator 1.0 | 3 | 9% | 3 |
| sgp.JollyNinja 3.53 | 3 | 9% | 3 |
| mz.MicroGodMelee 1 | 2 | 6% | 2 |
| simonton.nano.WeekendObsession_Melee 1.0 | 1 | 3% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 39 rounds): 29860 melee ticks, 30762 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 25 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (39 rounds): longest scan gap while four or more were alive 25 ticks (39 rounds over 8); rounds whose longest gap at any count was over 8: 39; robots dropped as dead without a death event: 0.

Targeting waves (39 rounds): 8833 sent, 7838 reached their opponent, 1189 virtual hits (15.2% of those reached).

## Melee bench: F02

hadur117.Hadur 3.27aa against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3040996. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 15 over 2 battles (7.5 per battle, most in one battle 9). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.9 | 83.6 | 10 / 40 | 2.48 | 17.0% | 5028 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 20.7% | 26 |
| hadur117.Hadur 3.27aa | 2.0 | 17.0% | 10 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 4.0 | 10.4% | 2 |
| com.cohesiva.robocode.ManOwaR 1.0 | 4.0 | 10.6% | 1 |
| pulsar.PulsarMax 0.8.9 | 4.5 | 9.8% | 1 |
| lrem.micro.SpikeSoldier 0.4 | 5.5 | 9.1% | 0 |
| Noran.BitchingElk 0.054 | 7.5 | 7.1% | 0 |
| fnc.bandit.Bandit 5.2.0 | 8.0 | 6.8% | 0 |
| sch.Simone 0.3d | 8.5 | 6.4% | 0 |
| stelo.PatternRobot 1.0 | 10.0 | 2.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 65.7 | 80.0 | 5 / 20 | 2384 |
| 2 | 2 | 68.0 | 87.2 | 5 / 20 | 2644 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 21 | 19% |
| lrem.micro.SpikeSoldier 0.4 | 2 | 100% |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 2 | 100% |
| sch.Simone 0.3d | 2 | 100% |

Hadur died in 30 of 40 rounds, at a mean tick of 1670. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 20 | 67% | 26 |
| com.cohesiva.robocode.ManOwaR 1.0 | 4 | 13% | 4 |
| Noran.BitchingElk 0.054 | 3 | 10% | 3 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 2 | 7% | 4 |
| sch.Simone 0.3d | 1 | 3% | 1 |
| pulsar.PulsarMax 0.8.9 | 0 | 0% | 1 |
| lrem.micro.SpikeSoldier 0.4 | 0 | 0% | 1 |

Posture (Hadur's M records, 40 rounds): 31910 melee ticks, 36577 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 72 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 72 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 10905 sent, 9935 reached their opponent, 1326 virtual hits (13.3% of those reached).

## Melee bench: F03

hadur117.Hadur 3.27aa against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3033501. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 29 over 2 battles (14.5 per battle, most in one battle 16). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.2 | 86.1 | 9 / 40 | 2.25 | 17.0% | 5404 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 22.7% | 31 |
| hadur117.Hadur 3.27aa | 2.0 | 17.0% | 9 |
| radnor.DoctorBob 1.42 | 3.0 | 12.3% | 0 |
| vuen.Cake 2.51 | 4.5 | 10.6% | 0 |
| kawigi.nano.Lib 1.0 | 4.5 | 9.9% | 0 |
| adt.Ar1 2.1 | 6.5 | 7.1% | 0 |
| oa.weak.FlyMk1 0.1 | 6.5 | 7.2% | 0 |
| urdos.URDOS 1.3 | 8.0 | 5.1% | 0 |
| bwbaugh.nano.Tirunculus 0.0.0a | 9.5 | 4.1% | 0 |
| ghent.ArthurPanzergon 1.0.0 | 9.5 | 4.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 66.6 | 86.7 | 4 / 20 | 2532 |
| 2 | 2 | 67.9 | 85.6 | 5 / 20 | 2872 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 34 | 26% |

Hadur died in 31 of 40 rounds, at a mean tick of 2455. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 25 | 81% | 34 |
| radnor.DoctorBob 1.42 | 3 | 10% | 3 |
| bwbaugh.nano.Tirunculus 0.0.0a | 1 | 3% | 1 |
| vuen.Cake 2.51 | 1 | 3% | 1 |
| oa.weak.FlyMk1 0.1 | 1 | 3% | 1 |

Posture (Hadur's M records, 40 rounds): 25763 melee ticks, 95530 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 45 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 45 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 7600 sent, 6616 reached their opponent, 1222 virtual hits (18.5% of those reached).

## Melee bench: F05

hadur117.Hadur 3.27aa against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3031504. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 14 over 2 battles (7.0 per battle, most in one battle 8). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 62.8 | 73.6 | 5 / 40 | 3.38 | 14.3% | 4071 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 17.8% | 16 |
| cb.fire.Firestarter 2.0f | 3.0 | 14.9% | 11 |
| justin.DemonicRage 3.4 | 3.0 | 14.7% | 8 |
| hadur117.Hadur 3.27aa | 3.0 | 14.3% | 5 |
| wompi.Numbat 2.1 | 5.0 | 10.4% | 0 |
| axeBots.HataMoto 3.09 | 6.0 | 8.9% | 0 |
| ms.Ares 0.19 | 7.0 | 8.4% | 0 |
| supersample.SuperBoxBot 1.0 | 8.0 | 3.8% | 0 |
| davidalves.net.DuelistMicroMelee 1.4 | 9.0 | 3.6% | 0 |
| Queens_teamrobot.UltraRazor 1.0 | 10.0 | 3.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 4 | 60.9 | 69.4 | 1 / 20 | 1762 |
| 2 | 2 | 64.7 | 77.8 | 4 / 20 | 2309 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 7 | 14% |
| cb.fire.Firestarter 2.0f | 4 | 50% |
| justin.DemonicRage 3.4 | 2 | 50% |
| wompi.Numbat 2.1 | 1 | 100% |

Hadur died in 35 of 40 rounds, at a mean tick of 856. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 11 | 31% | 12 |
| cb.fire.Firestarter 2.0f | 10 | 29% | 12 |
| justin.DemonicRage 3.4 | 9 | 26% | 10 |
| axeBots.HataMoto 3.09 | 4 | 11% | 4 |
| wompi.Numbat 2.1 | 1 | 3% | 2 |

Posture (Hadur's M records, 40 rounds): 30169 melee ticks, 9441 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 65 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 65 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 9301 sent, 8283 reached their opponent, 1171 virtual hits (14.1% of those reached).

## Melee bench: F06

hadur117.Hadur 3.27aa against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3022138. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 24 over 2 battles (12.0 per battle, most in one battle 17). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 65.1 | 80.3 | 9 / 40 | 2.78 | 15.9% | 4548 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 20.5% | 29 |
| hadur117.Hadur 3.27aa | 2.0 | 15.9% | 9 |
| jekl.StoneGhost 0.7 | 3.5 | 11.5% | 0 |
| origin.SleepSiphon 1.7b | 4.0 | 11.7% | 1 |
| pe.minimelee.SandboxMiniMelee 1.1 | 4.5 | 10.3% | 1 |
| mld.Wisdom 1.0 | 6.0 | 8.1% | 0 |
| gg.Wolverine 2.0 | 7.5 | 7.2% | 0 |
| ers.nano.hawk.HawkLA 3.0m | 7.5 | 7.0% | 1 |
| DBall.NUKE 0.1 | 9.0 | 4.9% | 0 |
| spinnercat.Omen 1.0 | 10.0 | 3.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 64.0 | 77.2 | 4 / 20 | 2089 |
| 2 | 2 | 66.2 | 83.3 | 5 / 20 | 2459 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 20 | 30% |
| origin.SleepSiphon 1.7b | 4 | 75% |

Hadur died in 32 of 40 rounds, at a mean tick of 1709. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 19 | 59% | 26 |
| origin.SleepSiphon 1.7b | 6 | 19% | 8 |
| jekl.StoneGhost 0.7 | 3 | 9% | 3 |
| gg.Wolverine 2.0 | 1 | 3% | 1 |
| pe.minimelee.SandboxMiniMelee 1.1 | 1 | 3% | 1 |
| ers.nano.hawk.HawkLA 3.0m | 1 | 3% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 40 rounds): 28225 melee ticks, 41130 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 40 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 40 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 8513 sent, 7532 reached their opponent, 1119 virtual hits (14.9% of those reached).

## Melee bench: F07

hadur117.Hadur 3.27aa against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3002490. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 27 over 2 battles (13.5 per battle, most in one battle 18). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.7 | 87.2 | 8 / 40 | 2.15 | 17.5% | 5231 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 21.4% | 28 |
| hadur117.Hadur 3.27aa | 2.0 | 17.5% | 8 |
| rtk.Tachikoma 1.0 | 3.0 | 13.7% | 1 |
| rsalesc.melee.Monk 0.3.6c | 4.0 | 12.0% | 2 |
| oog.melee.CapuletDroid 1.1 | 5.0 | 9.9% | 0 |
| franzor.Lizt 1.3.1 | 6.0 | 8.8% | 1 |
| lrem.micro.MoggFanatic 0.2 | 7.0 | 7.1% | 0 |
| exauge.GateKeeper 1.1.121g | 8.0 | 5.9% | 0 |
| skm.PateranBotlock2 1.0 | 9.0 | 2.8% | 0 |
| drd.Dreadknoght 0.9 | 10.0 | 0.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 69.0 | 88.9 | 4 / 20 | 2681 |
| 2 | 2 | 68.5 | 85.6 | 4 / 20 | 2550 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 25 | 20% |
| rtk.Tachikoma 1.0 | 3 | 67% |
| rsalesc.melee.Monk 0.3.6c | 2 | 0% |
| franzor.Lizt 1.3.1 | 1 | 100% |

Hadur died in 32 of 40 rounds, at a mean tick of 1644. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 24 | 75% | 29 |
| rtk.Tachikoma 1.0 | 4 | 13% | 7 |
| rsalesc.melee.Monk 0.3.6c | 4 | 13% | 4 |

Posture (Hadur's M records, 40 rounds): 33306 melee ticks, 40953 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 23 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 23 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 10223 sent, 9246 reached their opponent, 1393 virtual hits (15.1% of those reached).

## Melee bench: F08

hadur117.Hadur 3.27aa against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2985473. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 33 over 2 battles (16.5 per battle, most in one battle 18). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 64.7 | 79.7 | 8 / 40 | 2.83 | 15.9% | 4770 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 20.2% | 26 |
| hadur117.Hadur 3.27aa | 2.0 | 15.9% | 8 |
| tm.Yuugao 1.0 | 3.5 | 11.0% | 1 |
| Krabb.sliNk.Garm 0.9u | 4.0 | 11.2% | 4 |
| shrub.Vapour v159 | 4.5 | 10.4% | 1 |
| jwst.DAD.DarkAndDarker 1.1 | 6.5 | 7.7% | 0 |
| m3thos.Eva00 1.1 | 7.5 | 7.1% | 0 |
| com.spp.robocode.MostlyHarmless 010 | 7.5 | 7.6% | 0 |
| qualidafial.MajorDick 1.0.1 | 8.5 | 5.4% | 0 |
| zyx.nano.BacillusComma 1.0 | 10.0 | 3.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 62.0 | 72.8 | 2 / 20 | 2149 |
| 2 | 2 | 67.4 | 86.7 | 6 / 20 | 2621 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 20 | 20% |
| tm.Yuugao 1.0 | 3 | 67% |
| Krabb.sliNk.Garm 0.9u | 2 | 100% |

Hadur died in 32 of 40 rounds, at a mean tick of 1403. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 19 | 59% | 26 |
| Krabb.sliNk.Garm 0.9u | 5 | 16% | 5 |
| com.spp.robocode.MostlyHarmless 010 | 4 | 13% | 4 |
| jwst.DAD.DarkAndDarker 1.1 | 2 | 6% | 2 |
| tm.Yuugao 1.0 | 1 | 3% | 2 |
| shrub.Vapour v159 | 1 | 3% | 1 |

Posture (Hadur's M records, 40 rounds): 27761 melee ticks, 31567 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 25 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 25 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 8893 sent, 7906 reached their opponent, 1148 virtual hits (14.5% of those reached).

## Melee bench: F09

hadur117.Hadur 3.27aa against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2944257. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 35 over 2 battles (17.5 per battle, most in one battle 21). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.8 | 81.1 | 11 / 40 | 2.70 | 16.5% | 4690 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 18.7% | 20 |
| hadur117.Hadur 3.27aa | 2.0 | 16.5% | 11 |
| positive.Portia 1.26e | 3.0 | 14.9% | 6 |
| kc.micro.Figment 1.0 | 4.0 | 11.9% | 0 |
| mc2.enemy.Original 0.9 | 5.0 | 10.8% | 2 |
| yagami.Tidus 0.11 | 6.0 | 8.3% | 0 |
| dft.Calliope 5.6 | 7.0 | 6.6% | 1 |
| step.nanoPri 1.0 | 8.0 | 6.1% | 0 |
| robar.nano.Assertive_Melee 0.2 | 9.0 | 5.6% | 0 |
| pedersen.Grishnakh 1.0 | 10.0 | 0.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 66.1 | 77.8 | 5 / 20 | 2350 |
| 2 | 2 | 67.5 | 84.4 | 6 / 20 | 2340 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 11 | 18% |
| positive.Portia 1.26e | 6 | 67% |
| kc.micro.Figment 1.0 | 4 | 100% |
| mc2.enemy.Original 0.9 | 2 | 50% |

Hadur died in 29 of 40 rounds, at a mean tick of 1284. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 10 | 34% | 13 |
| positive.Portia 1.26e | 8 | 28% | 14 |
| mc2.enemy.Original 0.9 | 7 | 24% | 8 |
| yagami.Tidus 0.11 | 2 | 7% | 2 |
| robar.nano.Assertive_Melee 0.2 | 1 | 3% | 1 |
| dft.Calliope 5.6 | 1 | 3% | 1 |
| kc.micro.Figment 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 40 rounds): 32589 melee ticks, 21492 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 33 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 33 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 9636 sent, 8673 reached their opponent, 1228 virtual hits (14.2% of those reached).

## Melee bench: F10

hadur117.Hadur 3.27aa against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2982251. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 46 over 2 battles (23.0 per battle, most in one battle 23). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.6 | 91.7 | 19 / 40 | 1.75 | 19.0% | 5854 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.5 | 19.0% | 19 |
| aaa.r.ScalarR 0.005g.047 | 1.5 | 18.7% | 20 |
| ejb.Polaris 1.0.1 | 3.5 | 11.2% | 1 |
| DTF.Kludgy 1.2b | 4.0 | 11.8% | 0 |
| ne.Chimera 1.2 | 4.5 | 10.7% | 0 |
| tvv.micro.Antares 1.1.1 | 6.0 | 8.7% | 0 |
| vStar.RAFzilla 2.15 | 7.0 | 8.0% | 0 |
| kurios.DOSexe .9b | 8.0 | 4.8% | 0 |
| Grystrion.RandomTrackerNOREV 1.0 | 9.5 | 3.4% | 0 |
| sam.Samspin 1.0 | 9.5 | 3.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.2 | 90.6 | 10 / 20 | 2919 |
| 2 | 2 | 70.0 | 92.8 | 9 / 20 | 2935 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 26 | 38% |
| ejb.Polaris 1.0.1 | 5 | 80% |
| ne.Chimera 1.2 | 4 | 100% |
| DTF.Kludgy 1.2b | 1 | 100% |

Hadur died in 21 of 40 rounds, at a mean tick of 2372. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 18 | 86% | 29 |
| DTF.Kludgy 1.2b | 2 | 10% | 2 |
| ne.Chimera 1.2 | 1 | 5% | 2 |
| ejb.Polaris 1.0.1 | 0 | 0% | 5 |
| tvv.micro.Antares 1.1.1 | 0 | 0% | 1 |
| vStar.RAFzilla 2.15 | 0 | 0% | 1 |

Posture (Hadur's M records, 40 rounds): 29162 melee ticks, 57343 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 17 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 17 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 8889 sent, 7870 reached their opponent, 1254 virtual hits (15.9% of those reached).

## Melee bench: F11

hadur117.Hadur 3.27aa against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2985265. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 31 over 2 battles (15.5 per battle, most in one battle 19). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 64.3 | 78.9 | 10 / 40 | 2.90 | 15.5% | 4075 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 19.4% | 24 |
| hadur117.Hadur 3.27aa | 2.5 | 15.5% | 10 |
| rz.Aleph 0.34 | 2.5 | 14.6% | 4 |
| cx.mini.Nimrod 0.55 | 4.0 | 11.2% | 2 |
| djc.DynaBot 0.1.1 | 5.0 | 9.3% | 0 |
| rdt199.Warlord 0.73 | 6.5 | 7.1% | 0 |
| KiraNL.Chupacabra 0.4 | 7.5 | 7.1% | 0 |
| uji.YellohFellah 1.0 | 8.0 | 6.6% | 0 |
| br2.MobyDickBot 1.6 | 8.0 | 5.6% | 0 |
| stelo.MirrorNano 1.3 | 10.0 | 3.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 63.8 | 76.7 | 6 / 20 | 1941 |
| 2 | 3 | 64.8 | 81.1 | 4 / 20 | 2134 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 15 | 40% |
| rz.Aleph 0.34 | 2 | 100% |
| cx.mini.Nimrod 0.55 | 2 | 0% |
| djc.DynaBot 0.1.1 | 1 | 100% |
| rdt199.Warlord 0.73 | 1 | 100% |

Hadur died in 30 of 40 rounds, at a mean tick of 1185. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 12 | 40% | 18 |
| rz.Aleph 0.34 | 10 | 33% | 13 |
| cx.mini.Nimrod 0.55 | 5 | 17% | 5 |
| uji.YellohFellah 1.0 | 2 | 7% | 2 |
| KiraNL.Chupacabra 0.4 | 1 | 3% | 1 |
| rdt199.Warlord 0.73 | 0 | 0% | 1 |

Posture (Hadur's M records, 40 rounds): 32526 melee ticks, 19694 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 16 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 16 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 10079 sent, 9110 reached their opponent, 1153 virtual hits (12.7% of those reached).

## Melee bench: F12

hadur117.Hadur 3.27aa against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2979879. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 37 over 2 battles (18.5 per battle, most in one battle 19). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 65.7 | 85.3 | 10 / 40 | 2.33 | 16.6% | 3988 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 18.7% | 26 |
| hadur117.Hadur 3.27aa | 2.0 | 16.6% | 10 |
| bts.wiki.RipCurl 0.9b | 3.5 | 11.7% | 2 |
| darkcanuck.Leon 1.01 | 3.5 | 11.7% | 1 |
| nat.PallasHawk 1.0 | 5.0 | 10.4% | 0 |
| jrm.Test0 1.0 | 6.5 | 7.3% | 0 |
| brainfade.melee.Genghis 0.36 | 6.5 | 8.3% | 1 |
| jp.Perpy 16.0 | 8.5 | 5.7% | 0 |
| cs.sheldor.Talon 1.1 | 8.5 | 5.4% | 0 |
| stuff.Vlad 0.1 | 10.0 | 4.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 64.0 | 81.7 | 4 / 20 | 1846 |
| 2 | 2 | 67.4 | 88.9 | 6 / 20 | 2142 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 24 | 17% |
| bts.wiki.RipCurl 0.9b | 4 | 100% |
| nat.PallasHawk 1.0 | 1 | 100% |
| brainfade.melee.Genghis 0.36 | 1 | 100% |

Hadur died in 30 of 40 rounds, at a mean tick of 1839. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 19 | 63% | 24 |
| bts.wiki.RipCurl 0.9b | 3 | 10% | 7 |
| darkcanuck.Leon 1.01 | 2 | 7% | 2 |
| brainfade.melee.Genghis 0.36 | 2 | 7% | 2 |
| jrm.Test0 1.0 | 2 | 7% | 2 |
| nat.PallasHawk 1.0 | 1 | 3% | 1 |
| cs.sheldor.Talon 1.1 | 1 | 3% | 1 |
| jp.Perpy 16.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 40 rounds): 26242 melee ticks, 47467 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 27 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 27 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 8697 sent, 7658 reached their opponent, 1037 virtual hits (13.5% of those reached).

## Melee bench: F13

hadur117.Hadur 3.27aa against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3040438. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 21 over 2 battles (10.5 per battle, most in one battle 14). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 61.8 | 72.5 | 5 / 40 | 3.48 | 13.8% | 3886 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 18.6% | 28 |
| mn.Combat 3.25.0 | 3.0 | 13.4% | 4 |
| hadur117.Hadur 3.27aa | 3.0 | 13.8% | 5 |
| ags.Glacier 0.2.11 | 3.0 | 14.3% | 3 |
| shinh.Entangled 0.3 | 5.5 | 10.0% | 1 |
| gh.micro.Gruweltje 0.7 | 5.5 | 10.2% | 0 |
| apc.Colossus2 0.17 | 7.0 | 7.3% | 0 |
| maribo.FollowFire 1 | 8.5 | 4.4% | 0 |
| stelo.Wang 1.0 | 8.5 | 5.4% | 0 |
| ayk.WallHugger 1.0 | 10.0 | 2.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 3 | 61.8 | 72.8 | 3 / 20 | 1872 |
| 2 | 3 | 61.8 | 72.2 | 2 / 20 | 2014 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 8 | 13% |
| mn.Combat 3.25.0 | 3 | 67% |
| ags.Glacier 0.2.11 | 2 | 50% |
| gh.micro.Gruweltje 0.7 | 1 | 100% |

Hadur died in 35 of 40 rounds, at a mean tick of 907. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 11 | 31% | 12 |
| ags.Glacier 0.2.11 | 10 | 29% | 11 |
| mn.Combat 3.25.0 | 8 | 23% | 10 |
| gh.micro.Gruweltje 0.7 | 3 | 9% | 4 |
| shinh.Entangled 0.3 | 2 | 6% | 2 |
| maribo.FollowFire 1 | 1 | 3% | 1 |

Posture (Hadur's M records, 40 rounds): 27309 melee ticks, 12185 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 41 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 41 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 8148 sent, 7121 reached their opponent, 1014 virtual hits (14.2% of those reached).

