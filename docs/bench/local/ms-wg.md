# Bench suite: ms12.txt

## Melee bench: S01

hadur117.Hadur 3.27.1wg against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2655300. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 19 over 2 battles (9.5 per battle, most in one battle 11). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.2 | 78.9 | 6 / 70 | 2.90 | 15.8% | 9964 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 18.2% | 30 |
| stelo.NeuroVortex 1.4 | 2.0 | 16.9% | 21 |
| hadur117.Hadur 3.27.1wg | 3.0 | 15.8% | 6 |
| voidious.Diamond 1.8.28 | 4.0 | 15.3% | 14 |
| sgp.JollyNinja 3.53 | 5.0 | 9.6% | 0 |
| lorneswork.Predator 1.0 | 6.0 | 8.8% | 0 |
| mz.MicroGodMelee 1 | 7.0 | 5.7% | 0 |
| kawigi.sbf.FloodSonnet 0.9 | 8.0 | 4.2% | 0 |
| skm.butterfly 1.0 | 9.0 | 3.4% | 0 |
| mym.EdgeStalker 1.0 | 10.0 | 2.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 3 | 65.9 | 79.4 | 2 / 35 | 4856 |
| 2 | 3 | 66.5 | 78.4 | 4 / 35 | 5108 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 17 | 29% |
| stelo.NeuroVortex 1.4 | 11 | 0% |
| voidious.Diamond 1.8.28 | 3 | 0% |
| sgp.JollyNinja 3.53 | 1 | 100% |

Hadur died in 65 of 70 rounds, at a mean tick of 1515. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 24 | 37% | 29 |
| stelo.NeuroVortex 1.4 | 23 | 35% | 23 |
| voidious.Diamond 1.8.28 | 11 | 17% | 11 |
| lorneswork.Predator 1.0 | 3 | 5% | 3 |
| sgp.JollyNinja 3.53 | 2 | 3% | 3 |
| kawigi.sbf.FloodSonnet 0.9 | 1 | 2% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 70 rounds): 55528 melee ticks, 53982 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 53 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 53 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 15268 sent, 13560 reached their opponent, 2067 virtual hits (15.2% of those reached).

## Melee bench: S02

hadur117.Hadur 3.27.1wg against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2592405. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 44 over 2 battles (22.0 per battle, most in one battle 30). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 63.6 | 73.7 | 5 / 70 | 3.37 | 14.8% | 8617 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| stelo.NeuroVortex 1.4 | 1.5 | 18.2% | 34 |
| aaa.r.ScalarR 0.005g.047 | 1.5 | 18.1% | 27 |
| hadur117.Hadur 3.27.1wg | 3.0 | 14.8% | 5 |
| com.cohesiva.robocode.ManOwaR 1.0 | 4.5 | 8.9% | 1 |
| pulsar.PulsarMax 0.8.9 | 5.0 | 9.4% | 1 |
| lrem.micro.SpikeSoldier 0.4 | 6.0 | 7.8% | 0 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 7.0 | 7.5% | 1 |
| sch.Simone 0.3d | 8.0 | 6.8% | 0 |
| Noran.BitchingElk 0.054 | 8.5 | 6.4% | 1 |
| stelo.PatternRobot 1.0 | 10.0 | 2.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 3 | 63.2 | 73.7 | 2 / 35 | 4131 |
| 2 | 3 | 64.0 | 73.7 | 3 / 35 | 4486 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 11 | 9% |
| stelo.NeuroVortex 1.4 | 8 | 13% |
| com.cohesiva.robocode.ManOwaR 1.0 | 2 | 100% |
| Noran.BitchingElk 0.054 | 1 | 0% |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 1 | 0% |
| lrem.micro.SpikeSoldier 0.4 | 1 | 100% |

Hadur died in 65 of 70 rounds, at a mean tick of 1181. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 23 | 35% | 25 |
| stelo.NeuroVortex 1.4 | 23 | 35% | 25 |
| lrem.micro.SpikeSoldier 0.4 | 4 | 6% | 4 |
| com.cohesiva.robocode.ManOwaR 1.0 | 4 | 6% | 4 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 4 | 6% | 4 |
| pulsar.PulsarMax 0.8.9 | 4 | 6% | 4 |
| Noran.BitchingElk 0.054 | 1 | 2% | 2 |
| stelo.PatternRobot 1.0 | 1 | 2% | 1 |
| sch.Simone 0.3d | 1 | 2% | 1 |

Posture (Hadur's M records, 70 rounds): 55029 melee ticks, 28492 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 54 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 54 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 17680 sent, 16041 reached their opponent, 2324 virtual hits (14.5% of those reached).

## Melee bench: S03

hadur117.Hadur 3.27.1wg against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2634977. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 57 over 2 battles (28.5 per battle, most in one battle 33). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.0 | 84.6 | 17 / 70 | 2.39 | 17.5% | 10892 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 18.8% | 28 |
| stelo.NeuroVortex 1.4 | 2.0 | 18.0% | 25 |
| hadur117.Hadur 3.27.1wg | 3.0 | 17.5% | 17 |
| radnor.DoctorBob 1.42 | 4.0 | 11.6% | 0 |
| adt.Ar1 2.1 | 5.0 | 7.6% | 0 |
| oa.weak.FlyMk1 0.1 | 6.0 | 7.3% | 0 |
| urdos.URDOS 1.3 | 7.5 | 5.4% | 0 |
| bwbaugh.nano.Tirunculus 0.0.0a | 8.0 | 5.0% | 0 |
| ghent.ArthurPanzergon 1.0.0 | 8.5 | 4.9% | 0 |
| de.simpleworks.robocode.bots.swiBot 1.0 | 10.0 | 3.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 3 | 67.7 | 84.4 | 8 / 35 | 5326 |
| 2 | 3 | 68.3 | 84.8 | 9 / 35 | 5566 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 25 | 40% |
| stelo.NeuroVortex 1.4 | 17 | 41% |

Hadur died in 53 of 70 rounds, at a mean tick of 1811. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| stelo.NeuroVortex 1.4 | 27 | 51% | 33 |
| aaa.r.ScalarR 0.005g.047 | 23 | 43% | 34 |
| bwbaugh.nano.Tirunculus 0.0.0a | 1 | 2% | 1 |
| radnor.DoctorBob 1.42 | 1 | 2% | 1 |
| oa.weak.FlyMk1 0.1 | 1 | 2% | 1 |

Posture (Hadur's M records, 70 rounds): 56735 melee ticks, 92466 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 50 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 50 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 14109 sent, 12421 reached their opponent, 2219 virtual hits (17.9% of those reached).

## Melee bench: S04

hadur117.Hadur 3.27.1wg against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2631064. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 34 over 2 battles (17.0 per battle, most in one battle 18). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.9 | 78.1 | 10 / 70 | 2.97 | 16.2% | 10276 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 (2) | 1.5 | 18.3% | 26 |
| aaa.r.ScalarR 0.005g.047 (1) | 2.0 | 17.9% | 20 |
| hadur117.Hadur 3.27.1wg | 3.0 | 16.2% | 10 |
| stelo.NeuroVortex 1.4 | 3.5 | 15.8% | 15 |
| TNT.TNT 0.99.1 | 5.0 | 9.5% | 0 |
| css.Delitioner 0.11 | 6.0 | 6.7% | 0 |
| rampancy.Durandal 2.1d | 7.0 | 5.4% | 0 |
| spin.Bugstard 0.012b | 8.5 | 3.9% | 0 |
| tj.zombie1n 1.0.1 | 8.5 | 3.8% | 0 |
| sp.Nanos.Ember 1.1 | 10.0 | 2.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 68.8 | 82.9 | 6 / 35 | 5559 |
| 2 | 4 | 64.9 | 73.3 | 4 / 35 | 4717 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 (2) | 13 | 15% |
| aaa.r.ScalarR 0.005g.047 (1) | 12 | 42% |
| stelo.NeuroVortex 1.4 | 7 | 29% |
| TNT.TNT 0.99.1 | 1 | 100% |

Hadur died in 61 of 70 rounds, at a mean tick of 1382. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| stelo.NeuroVortex 1.4 | 21 | 34% | 23 |
| aaa.r.ScalarR 0.005g.047 (1) | 19 | 31% | 24 |
| aaa.r.ScalarR 0.005g.047 (2) | 19 | 31% | 21 |
| TNT.TNT 0.99.1 | 1 | 2% | 2 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 70 rounds): 60336 melee ticks, 42433 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 38 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 38 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 17509 sent, 15897 reached their opponent, 2173 virtual hits (13.7% of those reached).

## Melee bench: S05

hadur117.Hadur 3.27.1wg against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2565377. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 38 over 2 battles (19.0 per battle, most in one battle 27). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 64.2 | 74.3 | 9 / 70 | 3.31 | 14.9% | 8394 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 17.7% | 28 |
| stelo.NeuroVortex 1.4 | 2.5 | 15.7% | 19 |
| hadur117.Hadur 3.27.1wg | 3.0 | 14.9% | 9 |
| justin.DemonicRage 3.4 | 3.5 | 14.1% | 9 |
| wompi.Numbat 2.1 | 5.0 | 11.4% | 1 |
| axeBots.HataMoto 3.09 | 6.0 | 8.4% | 4 |
| ms.Ares 0.19 | 7.0 | 7.7% | 0 |
| supersample.SuperBoxBot 1.0 | 8.0 | 4.4% | 0 |
| Queens_teamrobot.UltraRazor 1.0 | 9.0 | 3.1% | 0 |
| davidalves.net.DuelistMicroMelee 1.4 | 10.0 | 2.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 4 | 62.8 | 70.2 | 4 / 35 | 3921 |
| 2 | 2 | 65.5 | 78.4 | 5 / 35 | 4473 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 12 | 25% |
| stelo.NeuroVortex 1.4 | 9 | 44% |
| justin.DemonicRage 3.4 | 5 | 40% |
| axeBots.HataMoto 3.09 | 1 | 0% |

Hadur died in 61 of 70 rounds, at a mean tick of 1154. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 23 | 38% | 27 |
| justin.DemonicRage 3.4 | 16 | 26% | 18 |
| stelo.NeuroVortex 1.4 | 13 | 21% | 16 |
| wompi.Numbat 2.1 | 6 | 10% | 6 |
| axeBots.HataMoto 3.09 | 1 | 2% | 1 |
| supersample.SuperBoxBot 1.0 | 1 | 2% | 1 |
| ms.Ares 0.19 | 1 | 2% | 1 |

Posture (Hadur's M records, 70 rounds): 51229 melee ticks, 32243 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 40 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 40 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 15291 sent, 13573 reached their opponent, 2016 virtual hits (14.9% of those reached).

## Melee bench: S06

hadur117.Hadur 3.27.1wg against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3551847. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 27 over 2 battles (13.5 per battle, most in one battle 14). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.0 | 81.0 | 12 / 70 | 2.71 | 16.5% | 9533 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 18.6% | 31 |
| stelo.NeuroVortex 1.4 | 2.5 | 17.5% | 23 |
| hadur117.Hadur 3.27.1wg | 2.5 | 16.5% | 12 |
| origin.SleepSiphon 1.7b | 4.0 | 12.3% | 4 |
| mld.Wisdom 1.0 | 5.5 | 8.5% | 0 |
| pe.minimelee.SandboxMiniMelee 1.1 | 5.5 | 8.8% | 0 |
| gg.Wolverine 2.0 | 7.0 | 7.9% | 0 |
| DBall.NUKE 0.1 | 8.0 | 4.9% | 0 |
| spinnercat.Omen 1.0 | 9.0 | 3.1% | 0 |
| sample.Fire 1.0 | 10.0 | 1.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 3 | 65.6 | 77.1 | 3 / 35 | 4543 |
| 2 | 2 | 68.4 | 84.8 | 9 / 35 | 4990 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 21 | 29% |
| stelo.NeuroVortex 1.4 | 10 | 30% |
| origin.SleepSiphon 1.7b | 4 | 75% |

Hadur died in 58 of 70 rounds, at a mean tick of 1299. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 26 | 45% | 34 |
| stelo.NeuroVortex 1.4 | 22 | 38% | 23 |
| origin.SleepSiphon 1.7b | 5 | 9% | 8 |
| pe.minimelee.SandboxMiniMelee 1.1 | 3 | 5% | 3 |
| mld.Wisdom 1.0 | 2 | 3% | 2 |

Posture (Hadur's M records, 70 rounds): 54129 melee ticks, 43103 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 42 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 42 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 14674 sent, 12967 reached their opponent, 2176 virtual hits (16.8% of those reached).

## Melee bench: S07

hadur117.Hadur 3.27.1wg against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2689898. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 39 over 2 battles (19.5 per battle, most in one battle 24). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.4 | 81.9 | 13 / 70 | 2.63 | 17.0% | 10086 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.5 | 18.5% | 29 |
| stelo.NeuroVortex 1.4 | 1.5 | 18.5% | 26 |
| hadur117.Hadur 3.27.1wg | 3.0 | 17.0% | 13 |
| rsalesc.melee.Monk 0.3.6c | 4.0 | 12.0% | 1 |
| rtk.Tachikoma 1.0 | 5.0 | 11.0% | 0 |
| franzor.Lizt 1.3.1 | 6.0 | 8.2% | 1 |
| lrem.micro.MoggFanatic 0.2 | 7.5 | 6.2% | 0 |
| exauge.GateKeeper 1.1.121g | 7.5 | 6.0% | 0 |
| skm.PateranBotlock2 1.0 | 9.0 | 1.9% | 0 |
| sample.Target 1.0 | 10.0 | 0.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 3 | 68.6 | 81.9 | 6 / 35 | 5256 |
| 2 | 3 | 68.2 | 81.9 | 7 / 35 | 4830 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 20 | 20% |
| stelo.NeuroVortex 1.4 | 15 | 53% |
| rtk.Tachikoma 1.0 | 1 | 100% |

Hadur died in 57 of 70 rounds, at a mean tick of 1522. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 27 | 47% | 32 |
| stelo.NeuroVortex 1.4 | 22 | 39% | 29 |
| rtk.Tachikoma 1.0 | 5 | 9% | 6 |
| rsalesc.melee.Monk 0.3.6c | 3 | 5% | 3 |

Posture (Hadur's M records, 70 rounds): 58560 melee ticks, 52257 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 41 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 41 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 16884 sent, 15224 reached their opponent, 2167 virtual hits (14.2% of those reached).

## Melee bench: S08

hadur117.Hadur 3.27.1wg against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2779751. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 29 over 2 battles (14.5 per battle, most in one battle 16). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.1 | 82.2 | 11 / 70 | 2.60 | 16.7% | 9462 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 19.9% | 38 |
| stelo.NeuroVortex 1.4 | 2.0 | 17.7% | 22 |
| hadur117.Hadur 3.27.1wg | 3.0 | 16.7% | 11 |
| shrub.Vapour v159 | 4.0 | 10.3% | 0 |
| com.spp.robocode.MostlyHarmless 010 | 5.5 | 8.4% | 0 |
| jwst.DAD.DarkAndDarker 1.1 | 6.0 | 8.2% | 0 |
| m3thos.Eva00 1.1 | 6.5 | 7.8% | 0 |
| qualidafial.MajorDick 1.0.1 | 8.0 | 5.4% | 0 |
| zyx.nano.BacillusComma 1.0 | 9.0 | 3.4% | 0 |
| SHAM.WOW 1.4 | 10.0 | 2.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 3 | 67.2 | 81.0 | 7 / 35 | 4857 |
| 2 | 3 | 67.0 | 83.5 | 4 / 35 | 4605 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 26 | 23% |
| stelo.NeuroVortex 1.4 | 11 | 27% |
| com.spp.robocode.MostlyHarmless 010 | 2 | 100% |

Hadur died in 59 of 70 rounds, at a mean tick of 1592. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 32 | 54% | 38 |
| stelo.NeuroVortex 1.4 | 19 | 32% | 22 |
| shrub.Vapour v159 | 3 | 5% | 4 |
| com.spp.robocode.MostlyHarmless 010 | 2 | 3% | 2 |
| jwst.DAD.DarkAndDarker 1.1 | 1 | 2% | 2 |
| SHAM.WOW 1.4 | 1 | 2% | 1 |
| zyx.nano.BacillusComma 1.0 | 1 | 2% | 1 |

Posture (Hadur's M records, 70 rounds): 56128 melee ticks, 64723 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 56 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 56 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 15838 sent, 14135 reached their opponent, 2145 virtual hits (15.2% of those reached).

## Melee bench: S09

hadur117.Hadur 3.27.1wg against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2653061. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 46 over 2 battles (23.0 per battle, most in one battle 24). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 63.3 | 74.4 | 12 / 70 | 3.30 | 14.8% | 7493 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| stelo.NeuroVortex 1.4 | 1.5 | 16.2% | 25 |
| aaa.r.ScalarR 0.005g.047 | 1.5 | 16.6% | 24 |
| positive.Portia 1.26e | 3.5 | 13.7% | 8 |
| hadur117.Hadur 3.27.1wg | 3.5 | 14.8% | 12 |
| kc.micro.Figment 1.0 | 5.0 | 10.2% | 1 |
| yagami.Tidus 0.11 | 6.0 | 7.9% | 0 |
| mc2.enemy.Original 0.9 | 7.5 | 6.7% | 0 |
| pedersen.Grishnakh 1.0 | 7.5 | 6.5% | 0 |
| dft.Calliope 5.6 | 9.0 | 5.0% | 0 |
| robar.nano.Assertive_Melee 0.2 | 10.0 | 2.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 4 | 62.7 | 71.1 | 7 / 35 | 3615 |
| 2 | 3 | 63.9 | 77.8 | 5 / 35 | 3878 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 13 | 46% |
| stelo.NeuroVortex 1.4 | 8 | 25% |
| positive.Portia 1.26e | 5 | 80% |
| kc.micro.Figment 1.0 | 1 | 0% |

Hadur died in 58 of 70 rounds, at a mean tick of 934. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 17 | 29% | 23 |
| stelo.NeuroVortex 1.4 | 17 | 29% | 19 |
| positive.Portia 1.26e | 11 | 19% | 14 |
| kc.micro.Figment 1.0 | 5 | 9% | 6 |
| yagami.Tidus 0.11 | 3 | 5% | 3 |
| dft.Calliope 5.6 | 2 | 3% | 2 |
| pedersen.Grishnakh 1.0 | 2 | 3% | 2 |
| mc2.enemy.Original 0.9 | 1 | 2% | 1 |

Posture (Hadur's M records, 70 rounds): 49438 melee ticks, 31636 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 40 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 40 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 15635 sent, 14043 reached their opponent, 1984 virtual hits (14.1% of those reached).

## Melee bench: S10

hadur117.Hadur 3.27.1wg against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2560728. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 41 over 2 battles (20.5 per battle, most in one battle 27). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.1 | 80.3 | 12 / 70 | 2.77 | 16.2% | 9378 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 18.2% | 32 |
| stelo.NeuroVortex 1.4 | 2.0 | 17.5% | 26 |
| hadur117.Hadur 3.27.1wg | 3.0 | 16.2% | 12 |
| ejb.Polaris 1.0.1 | 5.0 | 9.6% | 0 |
| ne.Chimera 1.2 | 5.0 | 9.5% | 0 |
| DTF.Kludgy 1.2b | 5.0 | 9.3% | 0 |
| vStar.RAFzilla 2.15 | 7.0 | 7.6% | 0 |
| tvv.micro.Antares 1.1.1 | 8.0 | 6.5% | 0 |
| kurios.DOSexe .9b | 9.0 | 3.7% | 0 |
| donjezza.Muncho 1.0 | 10.0 | 2.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 3 | 66.3 | 80.6 | 6 / 35 | 4850 |
| 2 | 3 | 65.8 | 80.0 | 6 / 35 | 4528 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 22 | 14% |
| stelo.NeuroVortex 1.4 | 12 | 33% |
| DTF.Kludgy 1.2b | 3 | 100% |
| ejb.Polaris 1.0.1 | 2 | 100% |

Hadur died in 58 of 70 rounds, at a mean tick of 1382. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 28 | 48% | 31 |
| stelo.NeuroVortex 1.4 | 17 | 29% | 22 |
| DTF.Kludgy 1.2b | 5 | 9% | 7 |
| ne.Chimera 1.2 | 5 | 9% | 5 |
| ejb.Polaris 1.0.1 | 2 | 3% | 4 |
| vStar.RAFzilla 2.15 | 1 | 2% | 1 |

Posture (Hadur's M records, 70 rounds): 51299 melee ticks, 51905 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 49 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 49 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 15879 sent, 14171 reached their opponent, 1947 virtual hits (13.7% of those reached).

## Melee bench: S11

hadur117.Hadur 3.27.1wg against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2570379. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 22 over 2 battles (11.0 per battle, most in one battle 15). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 63.3 | 76.5 | 12 / 70 | 3.11 | 15.0% | 7561 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 17.0% | 30 |
| hadur117.Hadur 3.27.1wg | 2.0 | 15.0% | 12 |
| stelo.NeuroVortex 1.4 | 3.0 | 14.9% | 22 |
| rz.Aleph 0.34 | 4.0 | 12.8% | 6 |
| djc.DynaBot 0.1.1 | 5.0 | 9.4% | 1 |
| cx.mini.Nimrod 0.55 | 6.0 | 9.0% | 1 |
| rdt199.Warlord 0.73 | 7.5 | 6.9% | 0 |
| br2.MobyDickBot 1.6 | 7.5 | 6.1% | 0 |
| jeremyreeder.Vincent 2011.12.09 | 9.0 | 4.5% | 0 |
| stelo.MirrorNano 1.3 | 10.0 | 4.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 63.3 | 76.5 | 5 / 35 | 3853 |
| 2 | 2 | 63.2 | 76.5 | 7 / 35 | 3708 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 17 | 18% |
| stelo.NeuroVortex 1.4 | 9 | 44% |
| rz.Aleph 0.34 | 6 | 50% |
| djc.DynaBot 0.1.1 | 2 | 50% |
| cx.mini.Nimrod 0.55 | 1 | 100% |

Hadur died in 59 of 70 rounds, at a mean tick of 974. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 22 | 37% | 26 |
| stelo.NeuroVortex 1.4 | 17 | 29% | 21 |
| rz.Aleph 0.34 | 12 | 20% | 15 |
| djc.DynaBot 0.1.1 | 3 | 5% | 3 |
| cx.mini.Nimrod 0.55 | 3 | 5% | 3 |
| stelo.MirrorNano 1.3 | 1 | 2% | 1 |
| rdt199.Warlord 0.73 | 0 | 0% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 69 rounds): 50821 melee ticks, 21523 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 64 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (69 rounds): longest scan gap while four or more were alive 64 ticks (69 rounds over 8); rounds whose longest gap at any count was over 8: 69; robots dropped as dead without a death event: 0.

Targeting waves (69 rounds): 15458 sent, 13804 reached their opponent, 1843 virtual hits (13.4% of those reached).

## Melee bench: S12

hadur117.Hadur 3.27.1wg against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2555538. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 47 over 2 battles (23.5 per battle, most in one battle 29). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 65.0 | 79.7 | 11 / 70 | 2.83 | 15.7% | 7840 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 18.0% | 30 |
| hadur117.Hadur 3.27.1wg | 2.5 | 15.7% | 11 |
| stelo.NeuroVortex 1.4 | 2.5 | 16.8% | 25 |
| bts.wiki.RipCurl 0.9b | 4.0 | 11.0% | 2 |
| darkcanuck.Leon 1.01 | 5.0 | 10.2% | 1 |
| jrm.Test0 1.0 | 6.0 | 8.2% | 0 |
| brainfade.melee.Genghis 0.36 | 7.0 | 7.8% | 1 |
| cs.sheldor.Talon 1.1 | 8.0 | 5.2% | 0 |
| jaybot.bots.Oddball 4.0 | 9.5 | 3.2% | 0 |
| jp.Perpy 16.0 | 9.5 | 3.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 66.0 | 81.9 | 6 / 35 | 4170 |
| 2 | 3 | 64.1 | 77.5 | 5 / 35 | 3670 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 20 | 30% |
| stelo.NeuroVortex 1.4 | 9 | 11% |
| darkcanuck.Leon 1.01 | 4 | 75% |
| bts.wiki.RipCurl 0.9b | 2 | 50% |

Hadur died in 59 of 70 rounds, at a mean tick of 1243. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 24 | 41% | 32 |
| stelo.NeuroVortex 1.4 | 23 | 39% | 23 |
| jrm.Test0 1.0 | 4 | 7% | 4 |
| bts.wiki.RipCurl 0.9b | 3 | 5% | 4 |
| brainfade.melee.Genghis 0.36 | 3 | 5% | 3 |
| darkcanuck.Leon 1.01 | 2 | 3% | 4 |

Posture (Hadur's M records, 70 rounds): 49068 melee ticks, 46532 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 63 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 63 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 14729 sent, 13022 reached their opponent, 1999 virtual hits (15.4% of those reached).

