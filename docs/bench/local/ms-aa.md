# Bench suite: ms12.txt

## Melee bench: S01

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2908624. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 36 over 2 battles (18.0 per battle, most in one battle 25). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 65.5 | 76.3 | 5 / 70 | 3.13 | 15.4% | 9654 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| stelo.NeuroVortex 1.4 | 1.0 | 18.1% | 29 |
| aaa.r.ScalarR 0.005g.047 | 2.0 | 17.7% | 25 |
| voidious.Diamond 1.8.28 | 3.5 | 15.3% | 12 |
| hadur117.Hadur 3.27.1aa | 3.5 | 15.4% | 5 |
| sgp.JollyNinja 3.53 | 5.0 | 9.1% | 0 |
| lorneswork.Predator 1.0 | 6.0 | 8.0% | 0 |
| mz.MicroGodMelee 1 | 7.0 | 5.9% | 0 |
| kawigi.sbf.FloodSonnet 0.9 | 8.0 | 5.0% | 0 |
| skm.butterfly 1.0 | 9.0 | 3.5% | 0 |
| mym.EdgeStalker 1.0 | 10.0 | 1.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 4 | 64.8 | 74.9 | 0 / 35 | 4845 |
| 2 | 3 | 66.2 | 77.8 | 5 / 35 | 4809 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 12 | 25% |
| stelo.NeuroVortex 1.4 | 6 | 17% |
| voidious.Diamond 1.8.28 | 4 | 25% |

Hadur died in 65 of 70 rounds, at a mean tick of 1112. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 26 | 40% | 29 |
| stelo.NeuroVortex 1.4 | 24 | 37% | 24 |
| voidious.Diamond 1.8.28 | 9 | 14% | 11 |
| sgp.JollyNinja 3.53 | 3 | 5% | 3 |
| lorneswork.Predator 1.0 | 2 | 3% | 2 |
| mz.MicroGodMelee 1 | 1 | 2% | 1 |

Posture (Hadur's M records, 70 rounds): 54808 melee ticks, 24641 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 88 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 88 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 15237 sent, 13507 reached their opponent, 2129 virtual hits (15.8% of those reached).

## Melee bench: S02

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2639736. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 61 over 2 battles (30.5 per battle, most in one battle 41). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.4 | 81.7 | 20 / 70 | 2.64 | 17.3% | 10035 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 17.3% | 20 |
| stelo.NeuroVortex 1.4 | 2.0 | 17.1% | 24 |
| aaa.r.ScalarR 0.005g.047 | 3.0 | 16.5% | 18 |
| pulsar.PulsarMax 0.8.9 | 4.0 | 10.4% | 5 |
| com.cohesiva.robocode.ManOwaR 1.0 | 5.5 | 9.5% | 1 |
| lrem.micro.SpikeSoldier 0.4 | 5.5 | 9.1% | 1 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 7.5 | 6.7% | 0 |
| Noran.BitchingElk 0.054 | 8.0 | 5.5% | 0 |
| sch.Simone 0.3d | 8.5 | 5.7% | 1 |
| stelo.PatternRobot 1.0 | 10.0 | 2.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 66.8 | 79.7 | 10 / 35 | 4960 |
| 2 | 1 | 67.9 | 83.8 | 10 / 35 | 5075 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| stelo.NeuroVortex 1.4 | 21 | 48% |
| aaa.r.ScalarR 0.005g.047 | 13 | 38% |
| pulsar.PulsarMax 0.8.9 | 4 | 50% |
| lrem.micro.SpikeSoldier 0.4 | 2 | 50% |
| com.cohesiva.robocode.ManOwaR 1.0 | 2 | 100% |

Hadur died in 50 of 70 rounds, at a mean tick of 1332. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 20 | 40% | 26 |
| stelo.NeuroVortex 1.4 | 18 | 36% | 28 |
| pulsar.PulsarMax 0.8.9 | 6 | 12% | 7 |
| com.cohesiva.robocode.ManOwaR 1.0 | 3 | 6% | 6 |
| lrem.micro.SpikeSoldier 0.4 | 2 | 4% | 2 |
| stelo.PatternRobot 1.0 | 1 | 2% | 1 |

Posture (Hadur's M records, 70 rounds): 54440 melee ticks, 45213 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 47 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 47 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 17830 sent, 16211 reached their opponent, 2360 virtual hits (14.6% of those reached).

## Melee bench: S03

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3239986. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 27 over 2 battles (13.5 per battle, most in one battle 14). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.4 | 82.1 | 8 / 70 | 2.61 | 16.4% | 10391 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 19.0% | 32 |
| stelo.NeuroVortex 1.4 | 2.0 | 18.3% | 31 |
| hadur117.Hadur 3.27.1aa | 3.0 | 16.4% | 8 |
| radnor.DoctorBob 1.42 | 4.0 | 11.5% | 0 |
| oa.weak.FlyMk1 0.1 | 6.0 | 7.3% | 0 |
| adt.Ar1 2.1 | 6.0 | 7.5% | 0 |
| urdos.URDOS 1.3 | 6.0 | 6.7% | 0 |
| bwbaugh.nano.Tirunculus 0.0.0a | 8.5 | 4.9% | 0 |
| de.simpleworks.robocode.bots.swiBot 1.0 | 8.5 | 4.3% | 0 |
| ghent.ArthurPanzergon 1.0.0 | 10.0 | 4.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 3 | 67.1 | 84.1 | 6 / 35 | 5311 |
| 2 | 3 | 65.7 | 80.0 | 2 / 35 | 5080 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 24 | 17% |
| stelo.NeuroVortex 1.4 | 17 | 24% |

Hadur died in 63 of 70 rounds, at a mean tick of 1718. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| stelo.NeuroVortex 1.4 | 29 | 46% | 33 |
| aaa.r.ScalarR 0.005g.047 | 28 | 44% | 32 |
| bwbaugh.nano.Tirunculus 0.0.0a | 2 | 3% | 2 |
| radnor.DoctorBob 1.42 | 2 | 3% | 2 |
| oa.weak.FlyMk1 0.1 | 1 | 2% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 70 rounds): 55175 melee ticks, 70347 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 44 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 44 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 13907 sent, 12255 reached their opponent, 2179 virtual hits (17.8% of those reached).

## Melee bench: S04

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3374489. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 26 over 2 battles (13.0 per battle, most in one battle 13). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.7 | 79.2 | 6 / 70 | 2.87 | 16.6% | 11018 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 (2) | 2.0 | 17.6% | 25 |
| stelo.NeuroVortex 1.4 | 2.0 | 17.4% | 21 |
| aaa.r.ScalarR 0.005g.047 (1) | 2.0 | 17.5% | 20 |
| hadur117.Hadur 3.27.1aa | 4.0 | 16.6% | 6 |
| TNT.TNT 0.99.1 | 5.0 | 9.2% | 0 |
| css.Delitioner 0.11 | 6.0 | 6.8% | 0 |
| rampancy.Durandal 2.1d | 7.0 | 5.6% | 0 |
| tj.zombie1n 1.0.1 | 8.0 | 4.0% | 0 |
| spin.Bugstard 0.012b | 9.0 | 3.5% | 0 |
| sp.Nanos.Ember 1.1 | 10.0 | 2.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 4 | 67.9 | 80.3 | 4 / 35 | 5417 |
| 2 | 4 | 67.6 | 78.1 | 2 / 35 | 5601 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 (2) | 10 | 10% |
| aaa.r.ScalarR 0.005g.047 (1) | 9 | 44% |
| stelo.NeuroVortex 1.4 | 8 | 13% |

Hadur died in 64 of 70 rounds, at a mean tick of 1135. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 (1) | 23 | 36% | 27 |
| aaa.r.ScalarR 0.005g.047 (2) | 21 | 33% | 22 |
| stelo.NeuroVortex 1.4 | 19 | 30% | 19 |
| TNT.TNT 0.99.1 | 1 | 2% | 1 |
| css.Delitioner 0.11 | 0 | 0% | 1 |

Posture (Hadur's M records, 70 rounds): 65339 melee ticks, 22558 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 49 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 49 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 18224 sent, 16621 reached their opponent, 2376 virtual hits (14.3% of those reached).

## Melee bench: S05

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2970856. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 40 over 2 battles (20.0 per battle, most in one battle 22). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 63.6 | 71.4 | 9 / 70 | 3.57 | 14.5% | 8453 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.5 | 17.1% | 26 |
| stelo.NeuroVortex 1.4 | 1.5 | 16.7% | 25 |
| hadur117.Hadur 3.27.1aa | 3.5 | 14.5% | 9 |
| justin.DemonicRage 3.4 | 3.5 | 14.7% | 10 |
| wompi.Numbat 2.1 | 5.0 | 11.6% | 0 |
| axeBots.HataMoto 3.09 | 6.0 | 7.7% | 1 |
| ms.Ares 0.19 | 7.0 | 7.5% | 0 |
| supersample.SuperBoxBot 1.0 | 8.0 | 4.8% | 0 |
| Queens_teamrobot.UltraRazor 1.0 | 9.5 | 2.6% | 0 |
| davidalves.net.DuelistMicroMelee 1.4 | 9.5 | 2.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 3 | 63.8 | 72.4 | 5 / 35 | 4333 |
| 2 | 4 | 63.3 | 70.5 | 4 / 35 | 4120 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| stelo.NeuroVortex 1.4 | 7 | 29% |
| justin.DemonicRage 3.4 | 6 | 50% |
| aaa.r.ScalarR 0.005g.047 | 5 | 20% |
| wompi.Numbat 2.1 | 3 | 100% |

Hadur died in 61 of 70 rounds, at a mean tick of 786. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| stelo.NeuroVortex 1.4 | 18 | 30% | 20 |
| aaa.r.ScalarR 0.005g.047 | 16 | 26% | 18 |
| justin.DemonicRage 3.4 | 14 | 23% | 17 |
| wompi.Numbat 2.1 | 8 | 13% | 10 |
| axeBots.HataMoto 3.09 | 3 | 5% | 3 |
| ms.Ares 0.19 | 2 | 3% | 2 |

Posture (Hadur's M records, 69 rounds): 47503 melee ticks, 10238 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 67 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (69 rounds): longest scan gap while four or more were alive 67 ticks (69 rounds over 8); rounds whose longest gap at any count was over 8: 69; robots dropped as dead without a death event: 0.

Targeting waves (69 rounds): 14517 sent, 12809 reached their opponent, 1880 virtual hits (14.7% of those reached).

## Melee bench: S06

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3757600. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 35 over 2 battles (17.5 per battle, most in one battle 18). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.0 | 80.8 | 10 / 70 | 2.73 | 16.5% | 9628 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| stelo.NeuroVortex 1.4 | 1.5 | 17.7% | 28 |
| aaa.r.ScalarR 0.005g.047 | 1.5 | 18.4% | 30 |
| hadur117.Hadur 3.27.1aa | 3.0 | 16.5% | 10 |
| origin.SleepSiphon 1.7b | 4.0 | 11.7% | 3 |
| pe.minimelee.SandboxMiniMelee 1.1 | 5.0 | 9.3% | 0 |
| mld.Wisdom 1.0 | 6.0 | 9.0% | 0 |
| gg.Wolverine 2.0 | 7.0 | 7.8% | 0 |
| DBall.NUKE 0.1 | 8.0 | 4.9% | 0 |
| spinnercat.Omen 1.0 | 9.0 | 2.9% | 0 |
| sample.Fire 1.0 | 10.0 | 1.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 3 | 66.8 | 80.3 | 4 / 35 | 4685 |
| 2 | 3 | 67.2 | 81.3 | 6 / 35 | 4943 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 19 | 26% |
| stelo.NeuroVortex 1.4 | 14 | 14% |
| origin.SleepSiphon 1.7b | 3 | 100% |

Hadur died in 60 of 70 rounds, at a mean tick of 1576. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| stelo.NeuroVortex 1.4 | 27 | 45% | 29 |
| aaa.r.ScalarR 0.005g.047 | 24 | 40% | 29 |
| origin.SleepSiphon 1.7b | 4 | 7% | 7 |
| gg.Wolverine 2.0 | 4 | 7% | 4 |
| pe.minimelee.SandboxMiniMelee 1.1 | 1 | 2% | 1 |

Posture (Hadur's M records, 70 rounds): 55433 melee ticks, 56342 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 40 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 40 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 14728 sent, 13038 reached their opponent, 2139 virtual hits (16.4% of those reached).

## Melee bench: S07

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2504172. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 42 over 2 battles (21.0 per battle, most in one battle 25). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.0 | 79.4 | 10 / 70 | 2.86 | 16.1% | 9477 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| stelo.NeuroVortex 1.4 | 1.5 | 18.7% | 32 |
| aaa.r.ScalarR 0.005g.047 | 1.5 | 17.9% | 24 |
| hadur117.Hadur 3.27.1aa | 3.0 | 16.1% | 10 |
| rtk.Tachikoma 1.0 | 4.0 | 12.5% | 3 |
| rsalesc.melee.Monk 0.3.6c | 5.0 | 12.1% | 1 |
| franzor.Lizt 1.3.1 | 6.0 | 8.2% | 0 |
| exauge.GateKeeper 1.1.121g | 7.0 | 5.8% | 0 |
| lrem.micro.MoggFanatic 0.2 | 8.0 | 5.5% | 0 |
| skm.PateranBotlock2 1.0 | 9.0 | 2.1% | 0 |
| sample.Target 1.0 | 10.0 | 1.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 3 | 68.0 | 82.5 | 6 / 35 | 4712 |
| 2 | 3 | 66.1 | 76.2 | 4 / 35 | 4765 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| stelo.NeuroVortex 1.4 | 16 | 25% |
| aaa.r.ScalarR 0.005g.047 | 10 | 40% |
| rtk.Tachikoma 1.0 | 1 | 100% |
| rsalesc.melee.Monk 0.3.6c | 1 | 100% |

Hadur died in 60 of 70 rounds, at a mean tick of 1225. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| stelo.NeuroVortex 1.4 | 27 | 45% | 31 |
| aaa.r.ScalarR 0.005g.047 | 23 | 38% | 28 |
| rtk.Tachikoma 1.0 | 5 | 8% | 5 |
| rsalesc.melee.Monk 0.3.6c | 4 | 7% | 5 |
| franzor.Lizt 1.3.1 | 1 | 2% | 1 |

Posture (Hadur's M records, 70 rounds): 54709 melee ticks, 38063 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 57 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 57 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 16300 sent, 14594 reached their opponent, 2247 virtual hits (15.4% of those reached).

## Melee bench: S08

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3577551. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 28 over 2 battles (14.0 per battle, most in one battle 18). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.6 | 85.1 | 19 / 70 | 2.34 | 17.8% | 10361 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.5 | 18.8% | 25 |
| stelo.NeuroVortex 1.4 | 2.0 | 17.8% | 26 |
| hadur117.Hadur 3.27.1aa | 2.5 | 17.8% | 19 |
| shrub.Vapour v159 | 4.0 | 9.7% | 0 |
| jwst.DAD.DarkAndDarker 1.1 | 5.5 | 8.3% | 0 |
| com.spp.robocode.MostlyHarmless 010 | 6.0 | 8.6% | 0 |
| m3thos.Eva00 1.1 | 6.5 | 7.4% | 0 |
| qualidafial.MajorDick 1.0.1 | 8.0 | 5.9% | 0 |
| SHAM.WOW 1.4 | 9.5 | 2.8% | 0 |
| zyx.nano.BacillusComma 1.0 | 9.5 | 2.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 3 | 68.3 | 83.2 | 9 / 35 | 5274 |
| 2 | 2 | 68.9 | 87.0 | 10 / 35 | 5087 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 26 | 46% |
| stelo.NeuroVortex 1.4 | 18 | 28% |
| com.spp.robocode.MostlyHarmless 010 | 2 | 100% |

Hadur died in 51 of 70 rounds, at a mean tick of 1573. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| stelo.NeuroVortex 1.4 | 22 | 43% | 28 |
| aaa.r.ScalarR 0.005g.047 | 21 | 41% | 33 |
| shrub.Vapour v159 | 3 | 6% | 3 |
| com.spp.robocode.MostlyHarmless 010 | 2 | 4% | 3 |
| SHAM.WOW 1.4 | 1 | 2% | 1 |
| qualidafial.MajorDick 1.0.1 | 1 | 2% | 1 |
| m3thos.Eva00 1.1 | 1 | 2% | 1 |

Posture (Hadur's M records, 70 rounds): 55247 melee ticks, 67057 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 63 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 63 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 15943 sent, 14270 reached their opponent, 2128 virtual hits (14.9% of those reached).

## Melee bench: S09

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3576113. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 25 over 2 battles (12.5 per battle, most in one battle 14). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 62.4 | 71.7 | 13 / 70 | 3.54 | 14.3% | 7331 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 17.5% | 31 |
| stelo.NeuroVortex 1.4 | 2.0 | 15.4% | 21 |
| hadur117.Hadur 3.27.1aa | 3.0 | 14.3% | 13 |
| positive.Portia 1.26e | 4.0 | 12.9% | 5 |
| kc.micro.Figment 1.0 | 5.0 | 10.0% | 1 |
| mc2.enemy.Original 0.9 | 7.0 | 7.1% | 1 |
| yagami.Tidus 0.11 | 7.0 | 8.0% | 0 |
| pedersen.Grishnakh 1.0 | 7.0 | 7.2% | 0 |
| dft.Calliope 5.6 | 9.0 | 4.8% | 0 |
| robar.nano.Assertive_Melee 0.2 | 10.0 | 2.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 3 | 63.0 | 70.8 | 7 / 35 | 3853 |
| 2 | 3 | 61.9 | 72.7 | 6 / 35 | 3478 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 19 | 42% |
| stelo.NeuroVortex 1.4 | 4 | 0% |
| positive.Portia 1.26e | 2 | 50% |
| kc.micro.Figment 1.0 | 2 | 100% |
| pedersen.Grishnakh 1.0 | 1 | 100% |
| yagami.Tidus 0.11 | 1 | 100% |

Hadur died in 58 of 70 rounds, at a mean tick of 1054. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 22 | 38% | 29 |
| stelo.NeuroVortex 1.4 | 15 | 26% | 16 |
| positive.Portia 1.26e | 8 | 14% | 9 |
| mc2.enemy.Original 0.9 | 5 | 9% | 6 |
| yagami.Tidus 0.11 | 3 | 5% | 4 |
| kc.micro.Figment 1.0 | 3 | 5% | 4 |
| pedersen.Grishnakh 1.0 | 1 | 2% | 1 |
| dft.Calliope 5.6 | 1 | 2% | 1 |

Posture (Hadur's M records, 70 rounds): 47169 melee ticks, 39018 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 57 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 57 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 14624 sent, 13108 reached their opponent, 1876 virtual hits (14.3% of those reached).

## Melee bench: S10

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3034480. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 20 over 2 battles (10.0 per battle, most in one battle 11). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.8 | 82.2 | 13 / 70 | 2.60 | 16.5% | 9536 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 19.2% | 35 |
| stelo.NeuroVortex 1.4 | 2.5 | 17.1% | 22 |
| hadur117.Hadur 3.27.1aa | 2.5 | 16.5% | 13 |
| ne.Chimera 1.2 | 4.5 | 10.5% | 0 |
| DTF.Kludgy 1.2b | 5.0 | 9.1% | 0 |
| ejb.Polaris 1.0.1 | 5.5 | 9.3% | 0 |
| vStar.RAFzilla 2.15 | 7.0 | 6.6% | 0 |
| tvv.micro.Antares 1.1.1 | 8.0 | 6.1% | 0 |
| kurios.DOSexe .9b | 9.0 | 3.3% | 0 |
| donjezza.Muncho 1.0 | 10.0 | 2.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 3 | 65.9 | 79.7 | 5 / 35 | 4634 |
| 2 | 2 | 67.6 | 84.8 | 8 / 35 | 4902 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 33 | 21% |
| stelo.NeuroVortex 1.4 | 11 | 27% |
| DTF.Kludgy 1.2b | 2 | 100% |
| ejb.Polaris 1.0.1 | 1 | 100% |

Hadur died in 57 of 70 rounds, at a mean tick of 1433. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 35 | 61% | 45 |
| stelo.NeuroVortex 1.4 | 14 | 25% | 15 |
| ejb.Polaris 1.0.1 | 4 | 7% | 5 |
| DTF.Kludgy 1.2b | 3 | 5% | 4 |
| ne.Chimera 1.2 | 1 | 2% | 1 |

Posture (Hadur's M records, 70 rounds): 55263 melee ticks, 44344 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 104 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 104 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 16402 sent, 14770 reached their opponent, 2056 virtual hits (13.9% of those reached).

## Melee bench: S11

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2682382. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 43 over 2 battles (21.5 per battle, most in one battle 28). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 64.8 | 79.5 | 19 / 70 | 2.84 | 15.8% | 7708 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.5 | 15.8% | 19 |
| stelo.NeuroVortex 1.4 | 2.5 | 14.8% | 18 |
| aaa.r.ScalarR 0.005g.047 | 2.5 | 15.5% | 20 |
| rz.Aleph 0.34 | 3.5 | 13.2% | 7 |
| cx.mini.Nimrod 0.55 | 5.0 | 10.2% | 3 |
| djc.DynaBot 0.1.1 | 6.0 | 9.7% | 2 |
| br2.MobyDickBot 1.6 | 7.5 | 6.5% | 1 |
| rdt199.Warlord 0.73 | 7.5 | 7.0% | 0 |
| jeremyreeder.Vincent 2011.12.09 | 9.0 | 4.1% | 0 |
| stelo.MirrorNano 1.3 | 10.0 | 3.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 64.8 | 79.7 | 8 / 35 | 3913 |
| 2 | 1 | 64.8 | 79.4 | 11 / 35 | 3795 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 15 | 53% |
| stelo.NeuroVortex 1.4 | 10 | 20% |
| rz.Aleph 0.34 | 4 | 100% |
| cx.mini.Nimrod 0.55 | 3 | 100% |
| djc.DynaBot 0.1.1 | 2 | 100% |

Hadur died in 51 of 70 rounds, at a mean tick of 999. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 14 | 27% | 23 |
| stelo.NeuroVortex 1.4 | 14 | 27% | 17 |
| rz.Aleph 0.34 | 8 | 16% | 12 |
| cx.mini.Nimrod 0.55 | 7 | 14% | 9 |
| djc.DynaBot 0.1.1 | 4 | 8% | 5 |
| rdt199.Warlord 0.73 | 3 | 6% | 3 |
| br2.MobyDickBot 1.6 | 1 | 2% | 1 |

Posture (Hadur's M records, 70 rounds): 51441 melee ticks, 29767 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 72 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 72 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 15835 sent, 14089 reached their opponent, 1819 virtual hits (12.9% of those reached).

## Melee bench: S12

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3242476. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 29 over 2 battles (14.5 per battle, most in one battle 18). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 65.1 | 79.7 | 18 / 70 | 2.83 | 16.1% | 7963 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.5 | 16.8% | 25 |
| hadur117.Hadur 3.27.1aa | 2.0 | 16.1% | 18 |
| stelo.NeuroVortex 1.4 | 2.5 | 16.0% | 24 |
| darkcanuck.Leon 1.01 | 4.5 | 10.8% | 2 |
| bts.wiki.RipCurl 0.9b | 4.5 | 10.8% | 1 |
| brainfade.melee.Genghis 0.36 | 6.5 | 8.2% | 0 |
| jrm.Test0 1.0 | 7.0 | 7.2% | 0 |
| cs.sheldor.Talon 1.1 | 7.5 | 6.6% | 0 |
| jp.Perpy 16.0 | 9.5 | 4.0% | 0 |
| jaybot.bots.Oddball 4.0 | 9.5 | 3.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 67.9 | 88.3 | 14 / 35 | 4216 |
| 2 | 3 | 62.3 | 71.1 | 4 / 35 | 3747 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 23 | 52% |
| stelo.NeuroVortex 1.4 | 18 | 28% |
| darkcanuck.Leon 1.01 | 1 | 0% |
| bts.wiki.RipCurl 0.9b | 1 | 100% |

Hadur died in 52 of 70 rounds, at a mean tick of 1309. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| stelo.NeuroVortex 1.4 | 22 | 42% | 26 |
| aaa.r.ScalarR 0.005g.047 | 15 | 29% | 28 |
| bts.wiki.RipCurl 0.9b | 5 | 10% | 6 |
| darkcanuck.Leon 1.01 | 4 | 8% | 4 |
| brainfade.melee.Genghis 0.36 | 3 | 6% | 3 |
| jrm.Test0 1.0 | 3 | 6% | 3 |

Posture (Hadur's M records, 70 rounds): 45272 melee ticks, 59170 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 62 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 62 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 14163 sent, 12421 reached their opponent, 1869 virtual hits (15.0% of those reached).

