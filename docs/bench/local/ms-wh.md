# Bench suite: ms12.txt

## Melee bench: S01

hadur117.Hadur 3.27.1wh against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2594196. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 20 over 2 battles (10.0 per battle, most in one battle 11). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.1 | 78.6 | 10 / 70 | 2.93 | 15.8% | 9515 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 17.9% | 28 |
| stelo.NeuroVortex 1.4 | 2.0 | 17.4% | 22 |
| hadur117.Hadur 3.27.1wh | 3.5 | 15.8% | 10 |
| voidious.Diamond 1.8.28 | 3.5 | 15.4% | 10 |
| sgp.JollyNinja 3.53 | 5.0 | 9.3% | 0 |
| lorneswork.Predator 1.0 | 6.0 | 8.1% | 0 |
| kawigi.sbf.FloodSonnet 0.9 | 7.5 | 4.8% | 0 |
| mz.MicroGodMelee 1 | 7.5 | 5.3% | 0 |
| skm.butterfly 1.0 | 9.0 | 3.6% | 0 |
| mym.EdgeStalker 1.0 | 10.0 | 2.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 3 | 66.9 | 81.6 | 7 / 35 | 4799 |
| 2 | 4 | 65.3 | 75.6 | 3 / 35 | 4716 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 16 | 25% |
| stelo.NeuroVortex 1.4 | 9 | 0% |
| voidious.Diamond 1.8.28 | 7 | 57% |
| sgp.JollyNinja 3.53 | 1 | 100% |
| lorneswork.Predator 1.0 | 1 | 100% |

Hadur died in 60 of 70 rounds, at a mean tick of 1326. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 26 | 43% | 29 |
| stelo.NeuroVortex 1.4 | 22 | 37% | 22 |
| voidious.Diamond 1.8.28 | 10 | 17% | 16 |
| sgp.JollyNinja 3.53 | 1 | 2% | 1 |
| lorneswork.Predator 1.0 | 1 | 2% | 1 |
| kawigi.sbf.FloodSonnet 0.9 | 0 | 0% | 1 |

Posture (Hadur's M records, 70 rounds): 54527 melee ticks, 41005 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 89 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 89 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 15342 sent, 13558 reached their opponent, 2077 virtual hits (15.3% of those reached).

## Melee bench: S02

hadur117.Hadur 3.27.1wh against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2577594. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 37 over 2 battles (18.5 per battle, most in one battle 23). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 64.1 | 73.8 | 10 / 70 | 3.36 | 15.1% | 8980 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| stelo.NeuroVortex 1.4 | 1.5 | 17.6% | 31 |
| aaa.r.ScalarR 0.005g.047 | 1.5 | 17.7% | 29 |
| hadur117.Hadur 3.27.1wh | 3.0 | 15.1% | 10 |
| pulsar.PulsarMax 0.8.9 | 4.0 | 9.9% | 0 |
| lrem.micro.SpikeSoldier 0.4 | 5.5 | 8.7% | 0 |
| com.cohesiva.robocode.ManOwaR 1.0 | 5.5 | 8.8% | 1 |
| Noran.BitchingElk 0.054 | 7.5 | 7.0% | 0 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 8.0 | 6.7% | 0 |
| sch.Simone 0.3d | 8.5 | 6.7% | 0 |
| stelo.PatternRobot 1.0 | 10.0 | 1.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 3 | 64.1 | 72.1 | 7 / 35 | 4487 |
| 2 | 3 | 64.1 | 75.6 | 3 / 35 | 4493 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 15 | 27% |
| stelo.NeuroVortex 1.4 | 11 | 9% |
| pulsar.PulsarMax 0.8.9 | 2 | 100% |
| lrem.micro.SpikeSoldier 0.4 | 1 | 100% |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 1 | 100% |
| com.cohesiva.robocode.ManOwaR 1.0 | 1 | 100% |

Hadur died in 61 of 70 rounds, at a mean tick of 1134. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 24 | 39% | 29 |
| stelo.NeuroVortex 1.4 | 20 | 33% | 22 |
| pulsar.PulsarMax 0.8.9 | 4 | 7% | 5 |
| com.cohesiva.robocode.ManOwaR 1.0 | 3 | 5% | 4 |
| sch.Simone 0.3d | 3 | 5% | 3 |
| lrem.micro.SpikeSoldier 0.4 | 3 | 5% | 3 |
| Noran.BitchingElk 0.054 | 2 | 3% | 2 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 1 | 2% | 2 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 70 rounds): 51650 melee ticks, 37615 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 56 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 56 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 17493 sent, 15795 reached their opponent, 2294 virtual hits (14.5% of those reached).

## Melee bench: S03

hadur117.Hadur 3.27.1wh against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2572315. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 40 over 2 battles (20.0 per battle, most in one battle 20). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.6 | 82.9 | 10 / 70 | 2.54 | 16.5% | 10370 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.5 | 18.7% | 26 |
| stelo.NeuroVortex 1.4 | 1.5 | 18.5% | 34 |
| hadur117.Hadur 3.27.1wh | 3.0 | 16.5% | 10 |
| radnor.DoctorBob 1.42 | 4.0 | 11.6% | 0 |
| adt.Ar1 2.1 | 5.0 | 8.0% | 0 |
| oa.weak.FlyMk1 0.1 | 6.0 | 7.2% | 0 |
| urdos.URDOS 1.3 | 7.5 | 5.4% | 0 |
| bwbaugh.nano.Tirunculus 0.0.0a | 7.5 | 5.2% | 0 |
| de.simpleworks.robocode.bots.swiBot 1.0 | 9.5 | 4.5% | 0 |
| ghent.ArthurPanzergon 1.0.0 | 9.5 | 4.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 3 | 66.5 | 81.6 | 5 / 35 | 5176 |
| 2 | 3 | 66.6 | 84.1 | 5 / 35 | 5194 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 24 | 38% |
| stelo.NeuroVortex 1.4 | 19 | 5% |

Hadur died in 60 of 70 rounds, at a mean tick of 1897. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| stelo.NeuroVortex 1.4 | 28 | 47% | 29 |
| aaa.r.ScalarR 0.005g.047 | 25 | 42% | 34 |
| radnor.DoctorBob 1.42 | 4 | 7% | 4 |
| adt.Ar1 2.1 | 2 | 3% | 2 |
| bwbaugh.nano.Tirunculus 0.0.0a | 1 | 2% | 1 |

Posture (Hadur's M records, 69 rounds): 55740 melee ticks, 81678 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 57 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (69 rounds): longest scan gap while four or more were alive 57 ticks (69 rounds over 8); rounds whose longest gap at any count was over 8: 69; robots dropped as dead without a death event: 0.

Targeting waves (69 rounds): 13963 sent, 12312 reached their opponent, 2089 virtual hits (17.0% of those reached).

## Melee bench: S04

hadur117.Hadur 3.27.1wh against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3470737. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 21 over 2 battles (10.5 per battle, most in one battle 12). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.7 | 76.7 | 11 / 70 | 3.10 | 16.0% | 9908 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| stelo.NeuroVortex 1.4 | 1.0 | 18.5% | 22 |
| aaa.r.ScalarR 0.005g.047 (2) | 2.0 | 17.6% | 22 |
| aaa.r.ScalarR 0.005g.047 (1) | 3.0 | 17.2% | 14 |
| hadur117.Hadur 3.27.1wh | 4.0 | 16.0% | 11 |
| TNT.TNT 0.99.1 | 5.0 | 9.4% | 1 |
| css.Delitioner 0.11 | 6.5 | 5.6% | 0 |
| rampancy.Durandal 2.1d | 6.5 | 5.6% | 0 |
| tj.zombie1n 1.0.1 | 8.0 | 4.3% | 0 |
| spin.Bugstard 0.012b | 9.0 | 3.7% | 0 |
| sp.Nanos.Ember 1.1 | 10.0 | 2.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 4 | 67.5 | 80.0 | 6 / 35 | 4853 |
| 2 | 4 | 66.0 | 73.3 | 5 / 35 | 5055 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 (2) | 9 | 22% |
| stelo.NeuroVortex 1.4 | 9 | 67% |
| aaa.r.ScalarR 0.005g.047 (1) | 4 | 50% |
| TNT.TNT 0.99.1 | 2 | 50% |

Hadur died in 59 of 70 rounds, at a mean tick of 1043. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 (1) | 24 | 41% | 26 |
| aaa.r.ScalarR 0.005g.047 (2) | 22 | 37% | 25 |
| stelo.NeuroVortex 1.4 | 11 | 19% | 16 |
| TNT.TNT 0.99.1 | 1 | 2% | 2 |
| css.Delitioner 0.11 | 1 | 2% | 1 |

Posture (Hadur's M records, 70 rounds): 60747 melee ticks, 24339 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 71 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 71 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 17544 sent, 15884 reached their opponent, 2173 virtual hits (13.7% of those reached).

## Melee bench: S05

hadur117.Hadur 3.27.1wh against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2824949. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 43 over 2 battles (21.5 per battle, most in one battle 26). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 64.3 | 75.4 | 7 / 70 | 3.21 | 15.0% | 8431 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.5 | 16.9% | 28 |
| stelo.NeuroVortex 1.4 | 1.5 | 16.9% | 21 |
| hadur117.Hadur 3.27.1wh | 3.0 | 15.0% | 7 |
| justin.DemonicRage 3.4 | 4.0 | 13.8% | 9 |
| wompi.Numbat 2.1 | 5.0 | 11.7% | 5 |
| axeBots.HataMoto 3.09 | 6.5 | 7.8% | 0 |
| ms.Ares 0.19 | 6.5 | 7.6% | 0 |
| supersample.SuperBoxBot 1.0 | 8.0 | 4.2% | 0 |
| Queens_teamrobot.UltraRazor 1.0 | 9.0 | 3.3% | 0 |
| davidalves.net.DuelistMicroMelee 1.4 | 10.0 | 2.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 3 | 63.2 | 72.7 | 2 / 35 | 4063 |
| 2 | 3 | 65.4 | 78.1 | 5 / 35 | 4368 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 12 | 8% |
| justin.DemonicRage 3.4 | 5 | 60% |
| wompi.Numbat 2.1 | 4 | 0% |
| stelo.NeuroVortex 1.4 | 3 | 33% |
| axeBots.HataMoto 3.09 | 2 | 100% |

Hadur died in 63 of 70 rounds, at a mean tick of 945. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 22 | 35% | 24 |
| stelo.NeuroVortex 1.4 | 17 | 27% | 18 |
| justin.DemonicRage 3.4 | 11 | 17% | 14 |
| wompi.Numbat 2.1 | 9 | 14% | 9 |
| axeBots.HataMoto 3.09 | 3 | 5% | 4 |
| ms.Ares 0.19 | 1 | 2% | 1 |

Posture (Hadur's M records, 70 rounds): 50235 melee ticks, 21164 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 57 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 57 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 15249 sent, 13484 reached their opponent, 2029 virtual hits (15.0% of those reached).

## Melee bench: S06

hadur117.Hadur 3.27.1wh against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2970870. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 37 over 2 battles (18.5 per battle, most in one battle 25). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.3 | 82.7 | 18 / 70 | 2.56 | 16.8% | 9214 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.5 | 18.1% | 30 |
| stelo.NeuroVortex 1.4 | 2.0 | 17.1% | 22 |
| hadur117.Hadur 3.27.1wh | 2.5 | 16.8% | 18 |
| origin.SleepSiphon 1.7b | 4.0 | 12.5% | 1 |
| mld.Wisdom 1.0 | 5.5 | 9.2% | 0 |
| pe.minimelee.SandboxMiniMelee 1.1 | 5.5 | 9.3% | 0 |
| gg.Wolverine 2.0 | 7.0 | 6.7% | 0 |
| DBall.NUKE 0.1 | 8.0 | 5.4% | 0 |
| spinnercat.Omen 1.0 | 9.0 | 3.2% | 0 |
| sample.Fire 1.0 | 10.0 | 1.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 67.6 | 83.8 | 9 / 35 | 4756 |
| 2 | 3 | 67.0 | 81.6 | 9 / 35 | 4458 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 18 | 33% |
| stelo.NeuroVortex 1.4 | 12 | 50% |
| origin.SleepSiphon 1.7b | 6 | 100% |

Hadur died in 52 of 70 rounds, at a mean tick of 1256. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 23 | 44% | 31 |
| stelo.NeuroVortex 1.4 | 19 | 37% | 24 |
| origin.SleepSiphon 1.7b | 9 | 17% | 14 |
| mld.Wisdom 1.0 | 1 | 2% | 1 |

Posture (Hadur's M records, 70 rounds): 53364 melee ticks, 42776 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 72 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 72 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 14713 sent, 12984 reached their opponent, 2162 virtual hits (16.7% of those reached).

## Melee bench: S07

hadur117.Hadur 3.27.1wh against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2619083. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 37 over 2 battles (18.5 per battle, most in one battle 21). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.0 | 81.3 | 15 / 70 | 2.69 | 16.8% | 9649 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| stelo.NeuroVortex 1.4 | 1.5 | 17.9% | 25 |
| aaa.r.ScalarR 0.005g.047 | 1.5 | 18.3% | 27 |
| hadur117.Hadur 3.27.1wh | 3.0 | 16.8% | 15 |
| rsalesc.melee.Monk 0.3.6c | 4.5 | 11.7% | 2 |
| rtk.Tachikoma 1.0 | 4.5 | 12.0% | 1 |
| franzor.Lizt 1.3.1 | 6.0 | 8.5% | 0 |
| lrem.micro.MoggFanatic 0.2 | 7.0 | 5.8% | 0 |
| exauge.GateKeeper 1.1.121g | 8.0 | 5.7% | 0 |
| skm.PateranBotlock2 1.0 | 9.0 | 2.6% | 0 |
| sample.Target 1.0 | 10.0 | 0.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 3 | 68.9 | 83.2 | 7 / 35 | 5290 |
| 2 | 3 | 67.0 | 79.4 | 8 / 35 | 4359 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| stelo.NeuroVortex 1.4 | 16 | 25% |
| aaa.r.ScalarR 0.005g.047 | 15 | 40% |
| rsalesc.melee.Monk 0.3.6c | 4 | 75% |
| rtk.Tachikoma 1.0 | 3 | 67% |

Hadur died in 55 of 70 rounds, at a mean tick of 1210. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 27 | 49% | 33 |
| stelo.NeuroVortex 1.4 | 16 | 29% | 22 |
| rtk.Tachikoma 1.0 | 7 | 13% | 7 |
| rsalesc.melee.Monk 0.3.6c | 5 | 9% | 8 |

Posture (Hadur's M records, 70 rounds): 54455 melee ticks, 39445 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 28 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 25 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 16514 sent, 14834 reached their opponent, 2232 virtual hits (15.0% of those reached).

## Melee bench: S08

hadur117.Hadur 3.27.1wh against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2556040. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 26 over 2 battles (13.0 per battle, most in one battle 17). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.7 | 87.3 | 16 / 70 | 2.14 | 17.8% | 9689 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| stelo.NeuroVortex 1.4 | 1.5 | 18.9% | 28 |
| aaa.r.ScalarR 0.005g.047 | 2.0 | 18.4% | 26 |
| hadur117.Hadur 3.27.1wh | 2.5 | 17.8% | 16 |
| shrub.Vapour v159 | 4.0 | 10.2% | 0 |
| com.spp.robocode.MostlyHarmless 010 | 5.0 | 8.9% | 0 |
| m3thos.Eva00 1.1 | 6.5 | 6.9% | 0 |
| jwst.DAD.DarkAndDarker 1.1 | 6.5 | 7.3% | 0 |
| qualidafial.MajorDick 1.0.1 | 8.0 | 5.6% | 0 |
| SHAM.WOW 1.4 | 9.0 | 3.2% | 0 |
| zyx.nano.BacillusComma 1.0 | 10.0 | 2.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 69.2 | 89.2 | 11 / 35 | 4764 |
| 2 | 3 | 68.1 | 85.4 | 5 / 35 | 4925 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| stelo.NeuroVortex 1.4 | 26 | 31% |
| aaa.r.ScalarR 0.005g.047 | 21 | 24% |
| m3thos.Eva00 1.1 | 2 | 100% |
| jwst.DAD.DarkAndDarker 1.1 | 1 | 100% |

Hadur died in 54 of 70 rounds, at a mean tick of 1626. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| stelo.NeuroVortex 1.4 | 26 | 48% | 33 |
| aaa.r.ScalarR 0.005g.047 | 24 | 44% | 30 |
| com.spp.robocode.MostlyHarmless 010 | 4 | 7% | 4 |
| m3thos.Eva00 1.1 | 0 | 0% | 1 |
| jwst.DAD.DarkAndDarker 1.1 | 0 | 0% | 1 |
| shrub.Vapour v159 | 0 | 0% | 1 |

Posture (Hadur's M records, 70 rounds): 59792 melee ticks, 57958 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 56 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 56 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 16757 sent, 15065 reached their opponent, 2170 virtual hits (14.4% of those reached).

## Melee bench: S09

hadur117.Hadur 3.27.1wh against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2647762. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 32 over 2 battles (16.0 per battle, most in one battle 18). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 60.8 | 70.3 | 4 / 70 | 3.67 | 13.3% | 6578 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.5 | 17.7% | 31 |
| stelo.NeuroVortex 1.4 | 1.5 | 16.4% | 27 |
| hadur117.Hadur 3.27.1wh | 3.0 | 13.3% | 4 |
| positive.Portia 1.26e | 4.0 | 12.7% | 6 |
| kc.micro.Figment 1.0 | 5.0 | 11.0% | 0 |
| yagami.Tidus 0.11 | 6.0 | 8.2% | 0 |
| pedersen.Grishnakh 1.0 | 7.5 | 6.5% | 1 |
| mc2.enemy.Original 0.9 | 7.5 | 6.7% | 1 |
| dft.Calliope 5.6 | 9.0 | 4.8% | 0 |
| robar.nano.Assertive_Melee 0.2 | 10.0 | 2.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 3 | 60.8 | 70.5 | 2 / 35 | 3415 |
| 2 | 3 | 60.8 | 70.2 | 2 / 35 | 3163 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| stelo.NeuroVortex 1.4 | 9 | 0% |
| aaa.r.ScalarR 0.005g.047 | 8 | 13% |
| positive.Portia 1.26e | 5 | 40% |
| kc.micro.Figment 1.0 | 1 | 100% |

Hadur died in 66 of 70 rounds, at a mean tick of 911. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 22 | 33% | 23 |
| stelo.NeuroVortex 1.4 | 18 | 27% | 18 |
| positive.Portia 1.26e | 11 | 17% | 12 |
| kc.micro.Figment 1.0 | 6 | 9% | 7 |
| pedersen.Grishnakh 1.0 | 5 | 8% | 5 |
| yagami.Tidus 0.11 | 2 | 3% | 2 |
| robar.nano.Assertive_Melee 0.2 | 1 | 2% | 1 |
| mc2.enemy.Original 0.9 | 1 | 2% | 1 |
| dft.Calliope 5.6 | 0 | 0% | 1 |

Posture (Hadur's M records, 70 rounds): 49237 melee ticks, 16315 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 32 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 32 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 15329 sent, 13731 reached their opponent, 1883 virtual hits (13.7% of those reached).

## Melee bench: S10

hadur117.Hadur 3.27.1wh against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2738599. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 40 over 2 battles (20.0 per battle, most in one battle 22). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 65.6 | 81.0 | 9 / 70 | 2.71 | 15.8% | 8786 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| stelo.NeuroVortex 1.4 | 1.0 | 18.2% | 35 |
| aaa.r.ScalarR 0.005g.047 | 2.0 | 17.4% | 22 |
| hadur117.Hadur 3.27.1wh | 3.0 | 15.8% | 9 |
| ne.Chimera 1.2 | 4.5 | 10.6% | 3 |
| ejb.Polaris 1.0.1 | 5.0 | 9.5% | 1 |
| DTF.Kludgy 1.2b | 5.5 | 9.8% | 0 |
| vStar.RAFzilla 2.15 | 7.5 | 6.8% | 0 |
| tvv.micro.Antares 1.1.1 | 7.5 | 6.4% | 0 |
| kurios.DOSexe .9b | 9.0 | 3.2% | 0 |
| donjezza.Muncho 1.0 | 10.0 | 2.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 3 | 66.0 | 82.9 | 5 / 35 | 4380 |
| 2 | 3 | 65.2 | 79.0 | 4 / 35 | 4406 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 17 | 29% |
| stelo.NeuroVortex 1.4 | 16 | 19% |
| ne.Chimera 1.2 | 2 | 0% |
| ejb.Polaris 1.0.1 | 1 | 100% |

Hadur died in 61 of 70 rounds, at a mean tick of 1299. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 26 | 43% | 31 |
| stelo.NeuroVortex 1.4 | 23 | 38% | 26 |
| DTF.Kludgy 1.2b | 5 | 8% | 5 |
| ne.Chimera 1.2 | 4 | 7% | 3 |
| ejb.Polaris 1.0.1 | 3 | 5% | 5 |

Posture (Hadur's M records, 70 rounds): 54595 melee ticks, 51637 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 73 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 73 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 16636 sent, 15035 reached their opponent, 2198 virtual hits (14.6% of those reached).

## Melee bench: S11

hadur117.Hadur 3.27.1wh against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2860586. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 28 over 2 battles (14.0 per battle, most in one battle 18). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 61.9 | 73.3 | 7 / 70 | 3.40 | 14.1% | 6975 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 2.0 | 15.1% | 22 |
| stelo.NeuroVortex 1.4 | 2.0 | 15.7% | 24 |
| rz.Aleph 0.34 | 2.5 | 15.0% | 12 |
| hadur117.Hadur 3.27.1wh | 3.5 | 14.1% | 7 |
| cx.mini.Nimrod 0.55 | 5.0 | 10.5% | 3 |
| djc.DynaBot 0.1.1 | 6.0 | 8.9% | 2 |
| rdt199.Warlord 0.73 | 7.5 | 6.8% | 0 |
| br2.MobyDickBot 1.6 | 7.5 | 6.4% | 0 |
| stelo.MirrorNano 1.3 | 9.5 | 3.1% | 0 |
| jeremyreeder.Vincent 2011.12.09 | 9.5 | 4.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 4 | 60.7 | 72.4 | 3 / 35 | 3199 |
| 2 | 3 | 63.0 | 74.3 | 4 / 35 | 3776 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 9 | 11% |
| rz.Aleph 0.34 | 9 | 44% |
| stelo.NeuroVortex 1.4 | 8 | 0% |
| djc.DynaBot 0.1.1 | 3 | 67% |
| cx.mini.Nimrod 0.55 | 1 | 0% |

Hadur died in 63 of 70 rounds, at a mean tick of 819. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| stelo.NeuroVortex 1.4 | 20 | 32% | 21 |
| aaa.r.ScalarR 0.005g.047 | 17 | 27% | 19 |
| rz.Aleph 0.34 | 15 | 24% | 18 |
| cx.mini.Nimrod 0.55 | 5 | 8% | 5 |
| djc.DynaBot 0.1.1 | 3 | 5% | 4 |
| jeremyreeder.Vincent 2011.12.09 | 1 | 2% | 1 |
| br2.MobyDickBot 1.6 | 1 | 2% | 1 |
| rdt199.Warlord 0.73 | 1 | 2% | 1 |

Posture (Hadur's M records, 70 rounds): 49208 melee ticks, 12359 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 41 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 41 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 15174 sent, 13541 reached their opponent, 1793 virtual hits (13.2% of those reached).

## Melee bench: S12

hadur117.Hadur 3.27.1wh against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2973770. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 51 over 2 battles (25.5 per battle, most in one battle 27). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.0 | 82.7 | 18 / 70 | 2.56 | 16.5% | 8023 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| stelo.NeuroVortex 1.4 | 2.0 | 16.5% | 25 |
| hadur117.Hadur 3.27.1wh | 2.0 | 16.5% | 18 |
| aaa.r.ScalarR 0.005g.047 | 2.0 | 16.7% | 23 |
| bts.wiki.RipCurl 0.9b | 4.0 | 11.3% | 2 |
| darkcanuck.Leon 1.01 | 5.0 | 9.5% | 2 |
| brainfade.melee.Genghis 0.36 | 6.0 | 8.2% | 0 |
| jrm.Test0 1.0 | 7.5 | 7.7% | 0 |
| cs.sheldor.Talon 1.1 | 7.5 | 6.8% | 0 |
| jp.Perpy 16.0 | 9.0 | 3.8% | 0 |
| jaybot.bots.Oddball 4.0 | 10.0 | 3.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 65.2 | 79.0 | 10 / 35 | 3949 |
| 2 | 2 | 66.8 | 86.3 | 8 / 35 | 4074 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 24 | 38% |
| stelo.NeuroVortex 1.4 | 15 | 40% |
| bts.wiki.RipCurl 0.9b | 4 | 50% |
| darkcanuck.Leon 1.01 | 2 | 50% |

Hadur died in 52 of 70 rounds, at a mean tick of 996. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| stelo.NeuroVortex 1.4 | 19 | 37% | 24 |
| aaa.r.ScalarR 0.005g.047 | 17 | 33% | 27 |
| bts.wiki.RipCurl 0.9b | 9 | 17% | 9 |
| jrm.Test0 1.0 | 3 | 6% | 3 |
| darkcanuck.Leon 1.01 | 2 | 4% | 3 |
| cs.sheldor.Talon 1.1 | 2 | 4% | 3 |
| brainfade.melee.Genghis 0.36 | 0 | 0% | 1 |

Posture (Hadur's M records, 70 rounds): 46807 melee ticks, 38215 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 57 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 57 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 14590 sent, 12860 reached their opponent, 1966 virtual hits (15.3% of those reached).

