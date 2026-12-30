# Bench suite: ns.txt

## Melee bench: F01

hadur117.Hadur 3.26cq against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2582390. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 30 over 2 battles (15.0 per battle, most in one battle 16). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.9 | 85.0 | 9 / 40 | 2.35 | 16.9% | 5368 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 19.2% | 19 |
| voidious.Diamond 1.8.28 | 2.5 | 16.3% | 11 |
| hadur117.Hadur 3.26cq | 2.5 | 16.9% | 9 |
| simonton.nano.WeekendObsession_Melee 1.0 | 4.0 | 9.8% | 1 |
| sgp.JollyNinja 3.53 | 5.5 | 8.7% | 0 |
| lorneswork.Predator 1.0 | 5.5 | 8.3% | 0 |
| adt.Ar2 1.0 | 7.0 | 6.6% | 0 |
| mz.MicroGodMelee 1 | 8.0 | 6.1% | 0 |
| kawigi.sbf.FloodSonnet 0.9 | 9.0 | 4.9% | 0 |
| skm.butterfly 1.0 | 10.0 | 3.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 3 | 66.6 | 83.9 | 4 / 20 | 2694 |
| 2 | 2 | 67.1 | 86.1 | 5 / 20 | 2674 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 16 | 44% |
| voidious.Diamond 1.8.28 | 5 | 40% |

Hadur died in 31 of 40 rounds, at a mean tick of 1477. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 15 | 48% | 22 |
| voidious.Diamond 1.8.28 | 13 | 42% | 15 |
| simonton.nano.WeekendObsession_Melee 1.0 | 3 | 10% | 3 |

Posture (Hadur's M records, 40 rounds): 31187 melee ticks, 54087 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 88 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 88 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 8906 sent, 7935 reached their opponent, 1229 virtual hits (15.5% of those reached).

## Melee bench: F02

hadur117.Hadur 3.26cq against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3010767. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 19 over 2 battles (9.5 per battle, most in one battle 10). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 64.8 | 76.9 | 6 / 40 | 3.08 | 15.7% | 4984 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 21.1% | 27 |
| hadur117.Hadur 3.26cq | 2.0 | 15.7% | 6 |
| pulsar.PulsarMax 0.8.9 | 3.0 | 11.8% | 4 |
| lrem.micro.SpikeSoldier 0.4 | 4.5 | 9.9% | 0 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 5.5 | 8.8% | 1 |
| com.cohesiva.robocode.ManOwaR 1.0 | 5.5 | 9.3% | 0 |
| Noran.BitchingElk 0.054 | 6.5 | 7.9% | 2 |
| fnc.bandit.Bandit 5.2.0 | 8.5 | 6.4% | 0 |
| sch.Simone 0.3d | 8.5 | 6.6% | 0 |
| stelo.PatternRobot 1.0 | 10.0 | 2.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 64.8 | 75.6 | 3 / 20 | 2638 |
| 2 | 2 | 64.8 | 78.3 | 3 / 20 | 2346 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 19 | 16% |
| pulsar.PulsarMax 0.8.9 | 3 | 0% |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 1 | 100% |
| lrem.micro.SpikeSoldier 0.4 | 1 | 100% |
| sch.Simone 0.3d | 1 | 100% |

Hadur died in 34 of 40 rounds, at a mean tick of 1564. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 21 | 62% | 24 |
| pulsar.PulsarMax 0.8.9 | 5 | 15% | 5 |
| fnc.bandit.Bandit 5.2.0 | 3 | 9% | 3 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 2 | 6% | 3 |
| lrem.micro.SpikeSoldier 0.4 | 2 | 6% | 3 |
| Noran.BitchingElk 0.054 | 1 | 3% | 1 |
| sch.Simone 0.3d | 0 | 0% | 1 |

Posture (Hadur's M records, 40 rounds): 30399 melee ticks, 31152 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 47 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 47 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 10666 sent, 9663 reached their opponent, 1366 virtual hits (14.1% of those reached).

## Melee bench: F03

hadur117.Hadur 3.26cq against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2802274. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 27 over 2 battles (13.5 per battle, most in one battle 17). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.8 | 90.0 | 14 / 40 | 1.90 | 18.3% | 6016 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 21.3% | 25 |
| hadur117.Hadur 3.26cq | 2.0 | 18.3% | 14 |
| radnor.DoctorBob 1.42 | 3.5 | 11.2% | 1 |
| vuen.Cake 2.51 | 4.0 | 11.2% | 0 |
| kawigi.nano.Lib 1.0 | 4.5 | 10.2% | 0 |
| urdos.URDOS 1.3 | 6.0 | 7.0% | 0 |
| adt.Ar1 2.1 | 7.0 | 6.4% | 0 |
| oa.weak.FlyMk1 0.1 | 8.0 | 6.1% | 0 |
| ghent.ArthurPanzergon 1.0.0 | 9.0 | 4.9% | 0 |
| bwbaugh.nano.Tirunculus 0.0.0a | 10.0 | 3.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 67.8 | 87.2 | 4 / 20 | 2952 |
| 2 | 2 | 69.9 | 92.8 | 10 / 20 | 3064 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 31 | 35% |
| vuen.Cake 2.51 | 2 | 100% |
| radnor.DoctorBob 1.42 | 1 | 100% |

Hadur died in 26 of 40 rounds, at a mean tick of 2336. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 20 | 77% | 31 |
| radnor.DoctorBob 1.42 | 4 | 15% | 5 |
| vuen.Cake 2.51 | 2 | 8% | 4 |

Posture (Hadur's M records, 40 rounds): 29520 melee ticks, 68431 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 46 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 46 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 8361 sent, 7321 reached their opponent, 1395 virtual hits (19.1% of those reached).

## Melee bench: F05

hadur117.Hadur 3.26cq against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2979372. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 26 over 2 battles (13.0 per battle, most in one battle 14). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 60.8 | 68.6 | 4 / 40 | 3.83 | 13.1% | 3670 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 19.1% | 20 |
| justin.DemonicRage 3.4 | 2.5 | 15.0% | 8 |
| cb.fire.Firestarter 2.0f | 3.0 | 14.2% | 6 |
| hadur117.Hadur 3.26cq | 3.5 | 13.1% | 4 |
| ms.Ares 0.19 | 5.5 | 9.8% | 0 |
| wompi.Numbat 2.1 | 6.0 | 10.2% | 1 |
| axeBots.HataMoto 3.09 | 6.5 | 8.2% | 1 |
| supersample.SuperBoxBot 1.0 | 8.0 | 4.0% | 0 |
| Queens_teamrobot.UltraRazor 1.0 | 9.0 | 3.5% | 0 |
| davidalves.net.DuelistMicroMelee 1.4 | 10.0 | 2.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 4 | 60.8 | 66.7 | 2 / 20 | 1830 |
| 2 | 3 | 60.9 | 70.6 | 2 / 20 | 1840 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| justin.DemonicRage 3.4 | 5 | 40% |
| aaa.r.ScalarR 0.005g.047 | 3 | 0% |
| cb.fire.Firestarter 2.0f | 1 | 100% |
| wompi.Numbat 2.1 | 1 | 100% |

Hadur died in 36 of 40 rounds, at a mean tick of 733. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 12 | 33% | 12 |
| justin.DemonicRage 3.4 | 7 | 19% | 9 |
| cb.fire.Firestarter 2.0f | 7 | 19% | 8 |
| wompi.Numbat 2.1 | 5 | 14% | 6 |
| axeBots.HataMoto 3.09 | 3 | 8% | 3 |
| ms.Ares 0.19 | 2 | 6% | 2 |

Posture (Hadur's M records, 40 rounds): 26595 melee ticks, 6866 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 106 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 106 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 8660 sent, 7654 reached their opponent, 1072 virtual hits (14.0% of those reached).

## Melee bench: F06

hadur117.Hadur 3.26cq against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2937512. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 28 over 2 battles (14.0 per battle, most in one battle 18). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 65.8 | 80.3 | 6 / 40 | 2.78 | 16.0% | 4832 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 20.3% | 30 |
| hadur117.Hadur 3.26cq | 2.0 | 16.0% | 6 |
| jekl.StoneGhost 0.7 | 3.0 | 13.7% | 3 |
| origin.SleepSiphon 1.7b | 4.0 | 12.0% | 2 |
| pe.minimelee.SandboxMiniMelee 1.1 | 5.0 | 10.8% | 0 |
| gg.Wolverine 2.0 | 6.5 | 7.5% | 0 |
| mld.Wisdom 1.0 | 6.5 | 8.2% | 0 |
| ers.nano.hawk.HawkLA 3.0m | 8.0 | 5.6% | 0 |
| DBall.NUKE 0.1 | 9.0 | 3.4% | 0 |
| spinnercat.Omen 1.0 | 10.0 | 2.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 65.6 | 81.1 | 3 / 20 | 2401 |
| 2 | 2 | 66.0 | 79.4 | 3 / 20 | 2431 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 18 | 17% |
| jekl.StoneGhost 0.7 | 2 | 50% |
| pe.minimelee.SandboxMiniMelee 1.1 | 1 | 100% |
| origin.SleepSiphon 1.7b | 1 | 100% |

Hadur died in 34 of 40 rounds, at a mean tick of 1228. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 20 | 59% | 24 |
| jekl.StoneGhost 0.7 | 8 | 24% | 9 |
| origin.SleepSiphon 1.7b | 2 | 6% | 2 |
| pe.minimelee.SandboxMiniMelee 1.1 | 1 | 3% | 2 |
| gg.Wolverine 2.0 | 1 | 3% | 1 |
| mld.Wisdom 1.0 | 1 | 3% | 1 |
| spinnercat.Omen 1.0 | 1 | 3% | 1 |

Posture (Hadur's M records, 40 rounds): 27963 melee ticks, 22536 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 32 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 32 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 8573 sent, 7619 reached their opponent, 1226 virtual hits (16.1% of those reached).

## Melee bench: F07

hadur117.Hadur 3.26cq against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2808444. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 33 over 2 battles (16.5 per battle, most in one battle 18). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.3 | 83.9 | 8 / 40 | 2.45 | 17.2% | 5498 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 21.2% | 26 |
| hadur117.Hadur 3.26cq | 2.0 | 17.2% | 8 |
| rsalesc.melee.Monk 0.3.6c | 3.5 | 12.8% | 1 |
| rtk.Tachikoma 1.0 | 3.5 | 13.5% | 3 |
| oog.melee.CapuletDroid 1.1 | 5.0 | 10.8% | 1 |
| franzor.Lizt 1.3.1 | 6.0 | 8.4% | 1 |
| lrem.micro.MoggFanatic 0.2 | 7.0 | 6.4% | 0 |
| exauge.GateKeeper 1.1.121g | 8.0 | 5.7% | 0 |
| skm.PateranBotlock2 1.0 | 9.0 | 3.3% | 0 |
| drd.Dreadknoght 0.9 | 10.0 | 0.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 67.6 | 83.3 | 3 / 20 | 2641 |
| 2 | 2 | 68.9 | 84.4 | 5 / 20 | 2857 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 25 | 20% |
| franzor.Lizt 1.3.1 | 1 | 0% |
| rtk.Tachikoma 1.0 | 1 | 100% |
| rsalesc.melee.Monk 0.3.6c | 1 | 100% |

Hadur died in 32 of 40 rounds, at a mean tick of 1852. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 24 | 75% | 30 |
| rtk.Tachikoma 1.0 | 6 | 19% | 7 |
| rsalesc.melee.Monk 0.3.6c | 1 | 3% | 3 |
| franzor.Lizt 1.3.1 | 1 | 3% | 0 |

Posture (Hadur's M records, 40 rounds): 34001 melee ticks, 50549 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 42 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 42 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 10009 sent, 9046 reached their opponent, 1408 virtual hits (15.6% of those reached).

## Melee bench: F08

hadur117.Hadur 3.26cq against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2882787. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 56 over 2 battles (28.0 per battle, most in one battle 35). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.7 | 85.6 | 19 / 40 | 2.30 | 18.1% | 5448 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.5 | 18.4% | 16 |
| hadur117.Hadur 3.26cq | 1.5 | 18.1% | 19 |
| Krabb.sliNk.Garm 0.9u | 3.5 | 10.3% | 2 |
| tm.Yuugao 1.0 | 4.5 | 10.0% | 0 |
| shrub.Vapour v159 | 4.5 | 9.5% | 3 |
| jwst.DAD.DarkAndDarker 1.1 | 6.5 | 8.0% | 0 |
| m3thos.Eva00 1.1 | 7.0 | 7.9% | 0 |
| com.spp.robocode.MostlyHarmless 010 | 7.0 | 8.2% | 1 |
| qualidafial.MajorDick 1.0.1 | 9.0 | 6.0% | 0 |
| zyx.nano.BacillusComma 1.0 | 10.0 | 3.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 66.8 | 82.8 | 9 / 20 | 2537 |
| 2 | 1 | 68.6 | 88.3 | 10 / 20 | 2911 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 23 | 65% |
| Krabb.sliNk.Garm 0.9u | 2 | 100% |
| com.spp.robocode.MostlyHarmless 010 | 2 | 50% |
| shrub.Vapour v159 | 1 | 0% |
| tm.Yuugao 1.0 | 1 | 100% |

Hadur died in 22 of 40 rounds, at a mean tick of 1299. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 9 | 41% | 24 |
| Krabb.sliNk.Garm 0.9u | 4 | 18% | 5 |
| tm.Yuugao 1.0 | 3 | 14% | 4 |
| shrub.Vapour v159 | 2 | 9% | 3 |
| m3thos.Eva00 1.1 | 2 | 9% | 2 |
| com.spp.robocode.MostlyHarmless 010 | 1 | 5% | 2 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 40 rounds): 27355 melee ticks, 53047 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 42 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 42 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 1.

Targeting waves (40 rounds): 8981 sent, 7960 reached their opponent, 1175 virtual hits (14.8% of those reached).

## Melee bench: F09

hadur117.Hadur 3.26cq against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2591373. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 24 over 2 battles (12.0 per battle, most in one battle 16). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.8 | 79.2 | 9 / 40 | 2.88 | 16.2% | 4888 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 20.7% | 27 |
| positive.Portia 1.26e | 2.5 | 16.2% | 4 |
| hadur117.Hadur 3.26cq | 2.5 | 16.2% | 9 |
| kc.micro.Figment 1.0 | 4.0 | 11.3% | 0 |
| mc2.enemy.Original 0.9 | 5.5 | 8.9% | 0 |
| yagami.Tidus 0.11 | 5.5 | 8.3% | 0 |
| step.nanoPri 1.0 | 7.0 | 7.2% | 0 |
| dft.Calliope 5.6 | 8.0 | 6.2% | 0 |
| robar.nano.Assertive_Melee 0.2 | 9.0 | 4.6% | 0 |
| pedersen.Grishnakh 1.0 | 10.0 | 0.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 3 | 65.8 | 75.6 | 3 / 20 | 2460 |
| 2 | 2 | 67.8 | 82.8 | 6 / 20 | 2428 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 12 | 17% |
| positive.Portia 1.26e | 4 | 100% |
| kc.micro.Figment 1.0 | 2 | 100% |
| yagami.Tidus 0.11 | 1 | 100% |

Hadur died in 31 of 40 rounds, at a mean tick of 1367. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 14 | 45% | 16 |
| positive.Portia 1.26e | 8 | 26% | 12 |
| kc.micro.Figment 1.0 | 4 | 13% | 6 |
| mc2.enemy.Original 0.9 | 2 | 6% | 2 |
| yagami.Tidus 0.11 | 1 | 3% | 2 |
| dft.Calliope 5.6 | 1 | 3% | 1 |
| robar.nano.Assertive_Melee 0.2 | 1 | 3% | 1 |

Posture (Hadur's M records, 40 rounds): 31993 melee ticks, 26086 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 40 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 40 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 9726 sent, 8736 reached their opponent, 1225 virtual hits (14.0% of those reached).

## Melee bench: F10

hadur117.Hadur 3.26cq against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2799487. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 49 over 2 battles (24.5 per battle, most in one battle 31). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.3 | 86.4 | 13 / 40 | 2.23 | 17.8% | 5933 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 20.9% | 27 |
| hadur117.Hadur 3.26cq | 2.0 | 17.8% | 13 |
| ejb.Polaris 1.0.1 | 3.5 | 11.6% | 0 |
| DTF.Kludgy 1.2b | 3.5 | 11.4% | 0 |
| ne.Chimera 1.2 | 5.0 | 10.2% | 0 |
| vStar.RAFzilla 2.15 | 6.0 | 8.7% | 0 |
| tvv.micro.Antares 1.1.1 | 7.0 | 7.7% | 0 |
| kurios.DOSexe .9b | 8.0 | 4.7% | 0 |
| sam.Samspin 1.0 | 9.0 | 3.6% | 0 |
| Grystrion.RandomTrackerNOREV 1.0 | 10.0 | 3.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 66.7 | 81.1 | 6 / 20 | 2820 |
| 2 | 2 | 69.8 | 91.7 | 7 / 20 | 3113 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 32 | 38% |
| ne.Chimera 1.2 | 1 | 100% |

Hadur died in 27 of 40 rounds, at a mean tick of 2674. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 20 | 74% | 32 |
| ne.Chimera 1.2 | 3 | 11% | 4 |
| DTF.Kludgy 1.2b | 2 | 7% | 2 |
| ejb.Polaris 1.0.1 | 1 | 4% | 1 |
| tvv.micro.Antares 1.1.1 | 1 | 4% | 1 |

Posture (Hadur's M records, 40 rounds): 26887 melee ticks, 93970 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 63 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 63 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 8645 sent, 7680 reached their opponent, 1265 virtual hits (16.5% of those reached).

## Melee bench: F11

hadur117.Hadur 3.26cq against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2541141. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 39 over 2 battles (19.5 per battle, most in one battle 24). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 65.3 | 82.5 | 13 / 40 | 2.58 | 16.4% | 4189 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 18.4% | 19 |
| hadur117.Hadur 3.26cq | 2.0 | 16.4% | 13 |
| rz.Aleph 0.34 | 3.0 | 14.0% | 5 |
| cx.mini.Nimrod 0.55 | 4.0 | 11.0% | 2 |
| djc.DynaBot 0.1.1 | 5.0 | 9.2% | 1 |
| rdt199.Warlord 0.73 | 6.5 | 7.4% | 1 |
| br2.MobyDickBot 1.6 | 6.5 | 7.3% | 0 |
| KiraNL.Chupacabra 0.4 | 8.0 | 5.9% | 0 |
| uji.YellohFellah 1.0 | 9.0 | 5.9% | 0 |
| stelo.MirrorNano 1.3 | 10.0 | 4.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 63.0 | 77.8 | 5 / 20 | 1841 |
| 2 | 2 | 67.6 | 87.2 | 8 / 20 | 2348 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 15 | 20% |
| rz.Aleph 0.34 | 7 | 86% |
| cx.mini.Nimrod 0.55 | 2 | 100% |
| uji.YellohFellah 1.0 | 1 | 100% |
| rdt199.Warlord 0.73 | 1 | 100% |

Hadur died in 28 of 40 rounds, at a mean tick of 1473. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 14 | 50% | 18 |
| rdt199.Warlord 0.73 | 4 | 14% | 4 |
| rz.Aleph 0.34 | 3 | 11% | 10 |
| djc.DynaBot 0.1.1 | 3 | 11% | 3 |
| KiraNL.Chupacabra 0.4 | 2 | 7% | 2 |
| br2.MobyDickBot 1.6 | 1 | 4% | 1 |
| cx.mini.Nimrod 0.55 | 1 | 4% | 1 |
| uji.YellohFellah 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 40 rounds): 29789 melee ticks, 33737 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 25 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 25 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 9739 sent, 8783 reached their opponent, 1113 virtual hits (12.7% of those reached).

## Melee bench: F12

hadur117.Hadur 3.26cq against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2844494. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 26 over 2 battles (13.0 per battle, most in one battle 16). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 62.4 | 76.1 | 10 / 40 | 3.15 | 14.7% | 3540 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 16.7% | 19 |
| hadur117.Hadur 3.26cq | 2.0 | 14.7% | 10 |
| bts.wiki.RipCurl 0.9b | 3.0 | 14.0% | 6 |
| darkcanuck.Leon 1.01 | 4.0 | 11.1% | 2 |
| nat.PallasHawk 1.0 | 5.0 | 10.3% | 1 |
| jrm.Test0 1.0 | 6.5 | 8.2% | 0 |
| brainfade.melee.Genghis 0.36 | 7.0 | 8.4% | 2 |
| cs.sheldor.Talon 1.1 | 7.5 | 7.4% | 0 |
| stuff.Vlad 0.1 | 9.0 | 4.9% | 0 |
| jp.Perpy 16.0 | 10.0 | 4.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 61.7 | 73.3 | 6 / 20 | 1801 |
| 2 | 2 | 63.0 | 78.9 | 4 / 20 | 1739 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 12 | 17% |
| bts.wiki.RipCurl 0.9b | 6 | 83% |
| darkcanuck.Leon 1.01 | 2 | 100% |
| nat.PallasHawk 1.0 | 1 | 100% |

Hadur died in 31 of 40 rounds, at a mean tick of 1153. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 15 | 48% | 17 |
| darkcanuck.Leon 1.01 | 4 | 13% | 7 |
| bts.wiki.RipCurl 0.9b | 4 | 13% | 6 |
| brainfade.melee.Genghis 0.36 | 3 | 10% | 3 |
| nat.PallasHawk 1.0 | 2 | 6% | 3 |
| jrm.Test0 1.0 | 2 | 6% | 2 |
| cs.sheldor.Talon 1.1 | 1 | 3% | 2 |

Posture (Hadur's M records, 40 rounds): 24439 melee ticks, 22860 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 49 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 49 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 8055 sent, 7062 reached their opponent, 999 virtual hits (14.1% of those reached).

## Melee bench: F13

hadur117.Hadur 3.26cq against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2731747. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 26 over 2 battles (13.0 per battle, most in one battle 14). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 65.5 | 81.4 | 12 / 40 | 2.68 | 16.1% | 4482 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26cq | 1.5 | 16.1% | 12 |
| aaa.r.ScalarR 0.005g.047 | 1.5 | 17.4% | 16 |
| ags.Glacier 0.2.11 | 3.0 | 13.9% | 6 |
| shinh.Entangled 0.3 | 4.0 | 12.2% | 5 |
| gh.micro.Gruweltje 0.7 | 5.5 | 10.6% | 1 |
| mn.Combat 3.25.0 | 5.5 | 10.7% | 0 |
| apc.Colossus2 0.17 | 7.0 | 7.1% | 0 |
| stelo.Wang 1.0 | 8.0 | 5.5% | 0 |
| maribo.FollowFire 1 | 9.0 | 4.2% | 0 |
| ayk.WallHugger 1.0 | 10.0 | 2.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 65.8 | 83.3 | 7 / 20 | 2223 |
| 2 | 2 | 65.1 | 79.4 | 5 / 20 | 2259 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 14 | 43% |
| shinh.Entangled 0.3 | 5 | 60% |
| ags.Glacier 0.2.11 | 3 | 0% |
| gh.micro.Gruweltje 0.7 | 2 | 100% |
| stelo.Wang 1.0 | 1 | 100% |

Hadur died in 28 of 40 rounds, at a mean tick of 1006. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 10 | 36% | 16 |
| ags.Glacier 0.2.11 | 8 | 29% | 8 |
| shinh.Entangled 0.3 | 5 | 18% | 8 |
| mn.Combat 3.25.0 | 3 | 11% | 4 |
| gh.micro.Gruweltje 0.7 | 1 | 4% | 2 |
| apc.Colossus2 0.17 | 1 | 4% | 1 |
| stelo.Wang 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 40 rounds): 28054 melee ticks, 24733 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 73 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 73 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 8360 sent, 7366 reached their opponent, 1012 virtual hits (13.7% of those reached).

