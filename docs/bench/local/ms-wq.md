# Bench suite: ms12.txt

## Melee bench: S01

hadur117.Hadur 3.27.1wq against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2636912. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 33 over 2 battles (16.5 per battle, most in one battle 18). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 65.7 | 77.6 | 7 / 70 | 3.01 | 15.6% | 9616 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 17.7% | 24 |
| stelo.NeuroVortex 1.4 | 2.0 | 17.5% | 27 |
| hadur117.Hadur 3.27.1wq | 3.5 | 15.6% | 7 |
| voidious.Diamond 1.8.28 | 3.5 | 15.6% | 11 |
| sgp.JollyNinja 3.53 | 5.0 | 9.5% | 1 |
| lorneswork.Predator 1.0 | 6.0 | 8.2% | 0 |
| mz.MicroGodMelee 1 | 7.0 | 5.2% | 0 |
| kawigi.sbf.FloodSonnet 0.9 | 8.0 | 4.6% | 0 |
| mym.EdgeStalker 1.0 | 9.5 | 2.7% | 0 |
| skm.butterfly 1.0 | 9.5 | 3.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 3 | 65.6 | 77.1 | 4 / 35 | 4921 |
| 2 | 4 | 65.8 | 78.1 | 3 / 35 | 4695 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 17 | 18% |
| stelo.NeuroVortex 1.4 | 8 | 13% |
| voidious.Diamond 1.8.28 | 6 | 33% |

Hadur died in 63 of 70 rounds, at a mean tick of 1440. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 20 | 32% | 23 |
| stelo.NeuroVortex 1.4 | 20 | 32% | 22 |
| voidious.Diamond 1.8.28 | 18 | 29% | 20 |
| lorneswork.Predator 1.0 | 3 | 5% | 3 |
| mz.MicroGodMelee 1 | 1 | 2% | 1 |
| sgp.JollyNinja 3.53 | 1 | 2% | 1 |

Posture (Hadur's M records, 70 rounds): 54581 melee ticks, 53684 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 106 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 106 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 15217 sent, 13516 reached their opponent, 2119 virtual hits (15.7% of those reached).

## Melee bench: S02

hadur117.Hadur 3.27.1wq against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2594312. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 28 over 2 battles (14.0 per battle, most in one battle 16). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 65.2 | 75.9 | 11 / 70 | 3.17 | 15.8% | 9341 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| stelo.NeuroVortex 1.4 | 1.5 | 17.2% | 25 |
| aaa.r.ScalarR 0.005g.047 | 1.5 | 17.9% | 26 |
| hadur117.Hadur 3.27.1wq | 3.0 | 15.8% | 11 |
| com.cohesiva.robocode.ManOwaR 1.0 | 5.0 | 9.4% | 4 |
| pulsar.PulsarMax 0.8.9 | 5.0 | 9.3% | 3 |
| sch.Simone 0.3d | 6.0 | 8.0% | 1 |
| lrem.micro.SpikeSoldier 0.4 | 6.0 | 8.4% | 0 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 8.5 | 6.7% | 0 |
| Noran.BitchingElk 0.054 | 8.5 | 5.6% | 0 |
| stelo.PatternRobot 1.0 | 10.0 | 1.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 3 | 64.6 | 74.3 | 5 / 35 | 4684 |
| 2 | 3 | 65.7 | 77.5 | 6 / 35 | 4657 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 15 | 40% |
| stelo.NeuroVortex 1.4 | 10 | 20% |
| pulsar.PulsarMax 0.8.9 | 3 | 67% |
| com.cohesiva.robocode.ManOwaR 1.0 | 1 | 100% |

Hadur died in 59 of 70 rounds, at a mean tick of 1043. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| stelo.NeuroVortex 1.4 | 24 | 41% | 27 |
| aaa.r.ScalarR 0.005g.047 | 19 | 32% | 24 |
| pulsar.PulsarMax 0.8.9 | 7 | 12% | 9 |
| com.cohesiva.robocode.ManOwaR 1.0 | 3 | 5% | 3 |
| sch.Simone 0.3d | 2 | 3% | 3 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 2 | 3% | 2 |
| stelo.PatternRobot 1.0 | 1 | 2% | 1 |
| lrem.micro.SpikeSoldier 0.4 | 1 | 2% | 1 |

Posture (Hadur's M records, 70 rounds): 54879 melee ticks, 22672 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 31 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 31 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 17743 sent, 16063 reached their opponent, 2235 virtual hits (13.9% of those reached).

## Melee bench: S03

hadur117.Hadur 3.27.1wq against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2560719. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 35 over 2 battles (17.5 per battle, most in one battle 31). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 65.8 | 80.2 | 9 / 70 | 2.79 | 16.0% | 10098 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| stelo.NeuroVortex 1.4 | 1.5 | 18.7% | 35 |
| aaa.r.ScalarR 0.005g.047 | 1.5 | 18.7% | 26 |
| hadur117.Hadur 3.27.1wq | 3.0 | 16.0% | 9 |
| radnor.DoctorBob 1.42 | 4.0 | 12.0% | 0 |
| oa.weak.FlyMk1 0.1 | 5.0 | 7.3% | 0 |
| adt.Ar1 2.1 | 6.0 | 6.8% | 0 |
| urdos.URDOS 1.3 | 7.0 | 6.4% | 0 |
| bwbaugh.nano.Tirunculus 0.0.0a | 8.0 | 5.1% | 0 |
| ghent.ArthurPanzergon 1.0.0 | 9.5 | 4.5% | 0 |
| de.simpleworks.robocode.bots.swiBot 1.0 | 9.5 | 4.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 3 | 65.0 | 79.0 | 1 / 35 | 5098 |
| 2 | 3 | 66.6 | 81.3 | 8 / 35 | 5000 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 20 | 30% |
| stelo.NeuroVortex 1.4 | 14 | 21% |

Hadur died in 61 of 70 rounds, at a mean tick of 1638. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 28 | 46% | 35 |
| stelo.NeuroVortex 1.4 | 25 | 41% | 27 |
| bwbaugh.nano.Tirunculus 0.0.0a | 3 | 5% | 1 |
| ghent.ArthurPanzergon 1.0.0 | 2 | 3% | 3 |
| radnor.DoctorBob 1.42 | 2 | 3% | 2 |
| oa.weak.FlyMk1 0.1 | 1 | 2% | 1 |
| urdos.URDOS 1.3 | 0 | 0% | 1 |

Posture (Hadur's M records, 70 rounds): 55979 melee ticks, 68866 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 42 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 42 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 13959 sent, 12298 reached their opponent, 2135 virtual hits (17.4% of those reached).

## Melee bench: S04

hadur117.Hadur 3.27.1wq against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2553509. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 36 over 2 battles (18.0 per battle, most in one battle 18). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.5 | 78.3 | 11 / 70 | 2.96 | 16.5% | 10631 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 (1) | 1.0 | 18.6% | 26 |
| stelo.NeuroVortex 1.4 | 2.0 | 17.9% | 18 |
| hadur117.Hadur 3.27.1wq | 3.0 | 16.5% | 11 |
| aaa.r.ScalarR 0.005g.047 (2) | 4.0 | 16.2% | 16 |
| TNT.TNT 0.99.1 | 5.0 | 9.1% | 0 |
| css.Delitioner 0.11 | 6.5 | 5.9% | 0 |
| tj.zombie1n 1.0.1 | 7.0 | 4.8% | 0 |
| rampancy.Durandal 2.1d | 7.5 | 4.6% | 0 |
| spin.Bugstard 0.012b | 9.0 | 4.0% | 0 |
| sp.Nanos.Ember 1.1 | 10.0 | 2.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 3 | 67.5 | 77.8 | 6 / 35 | 5306 |
| 2 | 3 | 67.5 | 78.7 | 5 / 35 | 5325 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 (1) | 12 | 50% |
| stelo.NeuroVortex 1.4 | 6 | 33% |
| aaa.r.ScalarR 0.005g.047 (2) | 6 | 33% |
| TNT.TNT 0.99.1 | 1 | 100% |

Hadur died in 59 of 70 rounds, at a mean tick of 1224. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| stelo.NeuroVortex 1.4 | 25 | 42% | 25 |
| aaa.r.ScalarR 0.005g.047 (1) | 20 | 34% | 28 |
| aaa.r.ScalarR 0.005g.047 (2) | 14 | 24% | 16 |
| TNT.TNT 0.99.1 | 0 | 0% | 1 |

Posture (Hadur's M records, 70 rounds): 66226 melee ticks, 28797 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 46 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 46 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 1.

Targeting waves (70 rounds): 18381 sent, 16756 reached their opponent, 2233 virtual hits (13.3% of those reached).

## Melee bench: S05

hadur117.Hadur 3.27.1wq against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2552351. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 34 over 2 battles (17.0 per battle, most in one battle 24). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 63.8 | 73.5 | 11 / 70 | 3.39 | 14.7% | 8101 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| justin.DemonicRage 3.4 | 1.5 | 15.7% | 18 |
| aaa.r.ScalarR 0.005g.047 | 2.0 | 16.4% | 21 |
| stelo.NeuroVortex 1.4 | 2.5 | 15.1% | 17 |
| hadur117.Hadur 3.27.1wq | 4.0 | 14.7% | 11 |
| wompi.Numbat 2.1 | 5.0 | 11.5% | 2 |
| axeBots.HataMoto 3.09 | 6.0 | 8.8% | 2 |
| ms.Ares 0.19 | 7.0 | 8.0% | 0 |
| supersample.SuperBoxBot 1.0 | 8.0 | 4.0% | 0 |
| davidalves.net.DuelistMicroMelee 1.4 | 9.5 | 2.9% | 0 |
| Queens_teamrobot.UltraRazor 1.0 | 9.5 | 2.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 4 | 63.5 | 72.7 | 6 / 35 | 3864 |
| 2 | 4 | 64.1 | 74.3 | 5 / 35 | 4237 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| justin.DemonicRage 3.4 | 12 | 58% |
| stelo.NeuroVortex 1.4 | 7 | 29% |
| aaa.r.ScalarR 0.005g.047 | 6 | 17% |
| wompi.Numbat 2.1 | 1 | 100% |

Hadur died in 60 of 70 rounds, at a mean tick of 905. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 16 | 27% | 19 |
| stelo.NeuroVortex 1.4 | 15 | 25% | 16 |
| justin.DemonicRage 3.4 | 12 | 20% | 18 |
| wompi.Numbat 2.1 | 9 | 15% | 10 |
| axeBots.HataMoto 3.09 | 5 | 8% | 5 |
| ms.Ares 0.19 | 2 | 3% | 2 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 70 rounds): 50794 melee ticks, 15482 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 58 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 58 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 15542 sent, 13774 reached their opponent, 2091 virtual hits (15.2% of those reached).

## Melee bench: S06

hadur117.Hadur 3.27.1wq against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3553170. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 26 over 2 battles (13.0 per battle, most in one battle 14). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.2 | 83.5 | 14 / 70 | 2.49 | 16.7% | 9181 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 18.9% | 34 |
| hadur117.Hadur 3.27.1wq | 2.5 | 16.7% | 14 |
| stelo.NeuroVortex 1.4 | 2.5 | 17.0% | 22 |
| origin.SleepSiphon 1.7b | 4.0 | 11.3% | 0 |
| mld.Wisdom 1.0 | 5.5 | 9.4% | 0 |
| pe.minimelee.SandboxMiniMelee 1.1 | 5.5 | 9.2% | 0 |
| gg.Wolverine 2.0 | 7.0 | 7.6% | 0 |
| DBall.NUKE 0.1 | 8.0 | 4.9% | 0 |
| spinnercat.Omen 1.0 | 9.0 | 3.2% | 0 |
| sample.Fire 1.0 | 10.0 | 1.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 67.9 | 85.4 | 7 / 35 | 4710 |
| 2 | 3 | 66.6 | 81.6 | 7 / 35 | 4471 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 21 | 24% |
| stelo.NeuroVortex 1.4 | 17 | 41% |
| origin.SleepSiphon 1.7b | 2 | 100% |

Hadur died in 56 of 70 rounds, at a mean tick of 1426. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 28 | 50% | 35 |
| stelo.NeuroVortex 1.4 | 20 | 36% | 25 |
| origin.SleepSiphon 1.7b | 3 | 5% | 5 |
| pe.minimelee.SandboxMiniMelee 1.1 | 3 | 5% | 3 |
| gg.Wolverine 2.0 | 2 | 4% | 2 |

Posture (Hadur's M records, 70 rounds): 53030 melee ticks, 56958 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 46 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 46 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 14380 sent, 12697 reached their opponent, 2220 virtual hits (17.5% of those reached).

## Melee bench: S07

hadur117.Hadur 3.27.1wq against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2606983. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 52 over 2 battles (26.0 per battle, most in one battle 28). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.1 | 83.5 | 15 / 70 | 2.49 | 17.0% | 9649 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| stelo.NeuroVortex 1.4 | 1.0 | 18.5% | 28 |
| aaa.r.ScalarR 0.005g.047 | 2.0 | 17.8% | 24 |
| hadur117.Hadur 3.27.1wq | 3.0 | 17.0% | 15 |
| rsalesc.melee.Monk 0.3.6c | 4.5 | 11.3% | 1 |
| rtk.Tachikoma 1.0 | 4.5 | 11.9% | 2 |
| franzor.Lizt 1.3.1 | 6.0 | 8.2% | 0 |
| exauge.GateKeeper 1.1.121g | 7.5 | 5.8% | 0 |
| lrem.micro.MoggFanatic 0.2 | 7.5 | 6.4% | 0 |
| skm.PateranBotlock2 1.0 | 9.0 | 2.0% | 0 |
| sample.Target 1.0 | 10.0 | 1.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 3 | 67.7 | 83.5 | 5 / 35 | 4720 |
| 2 | 3 | 68.6 | 83.5 | 10 / 35 | 4929 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| stelo.NeuroVortex 1.4 | 19 | 26% |
| aaa.r.ScalarR 0.005g.047 | 14 | 21% |
| rtk.Tachikoma 1.0 | 5 | 80% |
| rsalesc.melee.Monk 0.3.6c | 3 | 67% |
| franzor.Lizt 1.3.1 | 1 | 100% |

Hadur died in 55 of 70 rounds, at a mean tick of 1265. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| stelo.NeuroVortex 1.4 | 25 | 45% | 29 |
| aaa.r.ScalarR 0.005g.047 | 21 | 38% | 24 |
| rtk.Tachikoma 1.0 | 8 | 15% | 13 |
| rsalesc.melee.Monk 0.3.6c | 1 | 2% | 3 |
| franzor.Lizt 1.3.1 | 0 | 0% | 1 |

Posture (Hadur's M records, 70 rounds): 56726 melee ticks, 38710 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 42 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 42 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 16439 sent, 14767 reached their opponent, 2175 virtual hits (14.7% of those reached).

## Melee bench: S08

hadur117.Hadur 3.27.1wq against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2710136. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 44 over 2 battles (22.0 per battle, most in one battle 25). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.9 | 87.1 | 16 / 70 | 2.16 | 17.9% | 10248 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 19.8% | 37 |
| hadur117.Hadur 3.27.1wq | 2.0 | 17.9% | 16 |
| stelo.NeuroVortex 1.4 | 3.0 | 17.7% | 18 |
| shrub.Vapour v159 | 4.0 | 9.3% | 0 |
| jwst.DAD.DarkAndDarker 1.1 | 5.5 | 7.9% | 0 |
| com.spp.robocode.MostlyHarmless 010 | 5.5 | 8.3% | 0 |
| m3thos.Eva00 1.1 | 7.0 | 7.4% | 0 |
| qualidafial.MajorDick 1.0.1 | 8.0 | 6.0% | 0 |
| zyx.nano.BacillusComma 1.0 | 9.5 | 2.9% | 0 |
| SHAM.WOW 1.4 | 9.5 | 2.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 68.9 | 86.7 | 7 / 35 | 5104 |
| 2 | 2 | 68.9 | 87.6 | 9 / 35 | 5144 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 29 | 21% |
| stelo.NeuroVortex 1.4 | 14 | 50% |
| shrub.Vapour v159 | 2 | 100% |
| com.spp.robocode.MostlyHarmless 010 | 1 | 100% |

Hadur died in 55 of 70 rounds, at a mean tick of 1617. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 38 | 69% | 43 |
| stelo.NeuroVortex 1.4 | 15 | 27% | 23 |
| shrub.Vapour v159 | 1 | 2% | 2 |
| com.spp.robocode.MostlyHarmless 010 | 0 | 0% | 1 |
| jwst.DAD.DarkAndDarker 1.1 | 0 | 0% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 70 rounds): 58739 melee ticks, 62348 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 39 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 39 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 16564 sent, 14838 reached their opponent, 2236 virtual hits (15.1% of those reached).

## Melee bench: S09

hadur117.Hadur 3.27.1wq against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2875096. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 47 over 2 battles (23.5 per battle, most in one battle 28). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 64.6 | 76.8 | 16 / 70 | 3.09 | 15.6% | 8048 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 17.4% | 31 |
| hadur117.Hadur 3.27.1wq | 2.5 | 15.6% | 16 |
| stelo.NeuroVortex 1.4 | 2.5 | 15.1% | 15 |
| positive.Portia 1.26e | 4.0 | 12.1% | 5 |
| kc.micro.Figment 1.0 | 5.0 | 10.0% | 2 |
| pedersen.Grishnakh 1.0 | 6.5 | 7.1% | 1 |
| yagami.Tidus 0.11 | 7.0 | 7.6% | 0 |
| mc2.enemy.Original 0.9 | 7.5 | 6.9% | 1 |
| dft.Calliope 5.6 | 9.0 | 5.4% | 0 |
| robar.nano.Assertive_Melee 0.2 | 10.0 | 2.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 64.0 | 74.6 | 10 / 35 | 4086 |
| 2 | 3 | 65.1 | 79.0 | 6 / 35 | 3962 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 14 | 29% |
| stelo.NeuroVortex 1.4 | 12 | 25% |
| kc.micro.Figment 1.0 | 3 | 100% |
| positive.Portia 1.26e | 3 | 100% |
| mc2.enemy.Original 0.9 | 2 | 100% |
| yagami.Tidus 0.11 | 1 | 100% |

Hadur died in 54 of 70 rounds, at a mean tick of 1026. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| stelo.NeuroVortex 1.4 | 20 | 37% | 23 |
| aaa.r.ScalarR 0.005g.047 | 18 | 33% | 22 |
| positive.Portia 1.26e | 5 | 9% | 8 |
| mc2.enemy.Original 0.9 | 5 | 9% | 7 |
| yagami.Tidus 0.11 | 2 | 4% | 4 |
| kc.micro.Figment 1.0 | 1 | 2% | 3 |
| dft.Calliope 5.6 | 1 | 2% | 1 |
| robar.nano.Assertive_Melee 0.2 | 1 | 2% | 1 |
| pedersen.Grishnakh 1.0 | 1 | 2% | 1 |

Posture (Hadur's M records, 70 rounds): 50461 melee ticks, 30631 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 26 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 26 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 15780 sent, 14211 reached their opponent, 2009 virtual hits (14.1% of those reached).

## Melee bench: S10

hadur117.Hadur 3.27.1wq against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2622103. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 45 over 2 battles (22.5 per battle, most in one battle 23). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.3 | 81.9 | 15 / 70 | 2.63 | 16.2% | 8860 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| stelo.NeuroVortex 1.4 | 1.0 | 17.9% | 26 |
| aaa.r.ScalarR 0.005g.047 | 2.0 | 17.5% | 26 |
| hadur117.Hadur 3.27.1wq | 3.0 | 16.2% | 15 |
| ejb.Polaris 1.0.1 | 4.5 | 10.3% | 2 |
| ne.Chimera 1.2 | 5.0 | 10.3% | 0 |
| DTF.Kludgy 1.2b | 5.5 | 9.8% | 1 |
| vStar.RAFzilla 2.15 | 7.0 | 6.8% | 0 |
| tvv.micro.Antares 1.1.1 | 8.0 | 6.0% | 0 |
| kurios.DOSexe .9b | 9.0 | 3.5% | 0 |
| donjezza.Muncho 1.0 | 10.0 | 1.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 3 | 67.0 | 83.2 | 10 / 35 | 4504 |
| 2 | 3 | 65.6 | 80.6 | 5 / 35 | 4356 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 20 | 45% |
| stelo.NeuroVortex 1.4 | 17 | 29% |
| ejb.Polaris 1.0.1 | 2 | 0% |
| DTF.Kludgy 1.2b | 1 | 100% |

Hadur died in 55 of 70 rounds, at a mean tick of 1533. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 24 | 44% | 32 |
| stelo.NeuroVortex 1.4 | 21 | 38% | 26 |
| ne.Chimera 1.2 | 4 | 7% | 4 |
| ejb.Polaris 1.0.1 | 3 | 5% | 5 |
| DTF.Kludgy 1.2b | 3 | 5% | 3 |

Posture (Hadur's M records, 70 rounds): 52848 melee ticks, 63892 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 41 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 41 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 16370 sent, 14654 reached their opponent, 2096 virtual hits (14.3% of those reached).

## Melee bench: S11

hadur117.Hadur 3.27.1wq against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2627074. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 34 over 2 battles (17.0 per battle, most in one battle 18). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 62.9 | 74.4 | 16 / 70 | 3.30 | 14.8% | 7128 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| stelo.NeuroVortex 1.4 | 1.5 | 16.0% | 24 |
| aaa.r.ScalarR 0.005g.047 | 2.0 | 15.7% | 20 |
| hadur117.Hadur 3.27.1wq | 2.5 | 14.8% | 16 |
| rz.Aleph 0.34 | 4.0 | 13.4% | 6 |
| cx.mini.Nimrod 0.55 | 5.0 | 9.6% | 2 |
| djc.DynaBot 0.1.1 | 6.0 | 9.0% | 2 |
| rdt199.Warlord 0.73 | 7.5 | 6.2% | 0 |
| br2.MobyDickBot 1.6 | 7.5 | 6.6% | 0 |
| jeremyreeder.Vincent 2011.12.09 | 9.5 | 4.6% | 0 |
| stelo.MirrorNano 1.3 | 9.5 | 4.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 3 | 62.0 | 72.4 | 7 / 35 | 3400 |
| 2 | 2 | 63.8 | 76.5 | 9 / 35 | 3728 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 11 | 45% |
| stelo.NeuroVortex 1.4 | 8 | 25% |
| rz.Aleph 0.34 | 7 | 86% |
| djc.DynaBot 0.1.1 | 1 | 0% |
| cx.mini.Nimrod 0.55 | 1 | 100% |
| br2.MobyDickBot 1.6 | 1 | 100% |
| rdt199.Warlord 0.73 | 1 | 100% |

Hadur died in 54 of 70 rounds, at a mean tick of 908. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rz.Aleph 0.34 | 15 | 28% | 19 |
| stelo.NeuroVortex 1.4 | 14 | 26% | 19 |
| aaa.r.ScalarR 0.005g.047 | 13 | 24% | 17 |
| cx.mini.Nimrod 0.55 | 4 | 7% | 5 |
| rdt199.Warlord 0.73 | 3 | 6% | 4 |
| djc.DynaBot 0.1.1 | 2 | 4% | 3 |
| br2.MobyDickBot 1.6 | 2 | 4% | 2 |
| jeremyreeder.Vincent 2011.12.09 | 1 | 2% | 1 |

Posture (Hadur's M records, 70 rounds): 50461 melee ticks, 25264 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 49 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 49 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 15642 sent, 13897 reached their opponent, 1853 virtual hits (13.3% of those reached).

## Melee bench: S12

hadur117.Hadur 3.27.1wq against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2656957. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 44 over 2 battles (22.0 per battle, most in one battle 25). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 64.7 | 78.9 | 16 / 70 | 2.90 | 15.8% | 7990 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.5 | 16.9% | 31 |
| stelo.NeuroVortex 1.4 | 2.0 | 15.8% | 17 |
| hadur117.Hadur 3.27.1wq | 2.5 | 15.8% | 16 |
| darkcanuck.Leon 1.01 | 4.5 | 10.6% | 2 |
| bts.wiki.RipCurl 0.9b | 4.5 | 11.1% | 3 |
| brainfade.melee.Genghis 0.36 | 6.0 | 8.9% | 2 |
| jrm.Test0 1.0 | 7.0 | 7.1% | 0 |
| cs.sheldor.Talon 1.1 | 8.0 | 5.3% | 0 |
| jp.Perpy 16.0 | 9.0 | 4.8% | 0 |
| jaybot.bots.Oddball 4.0 | 10.0 | 3.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 3 | 63.8 | 75.6 | 8 / 35 | 3806 |
| 2 | 2 | 65.7 | 82.2 | 8 / 35 | 4184 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 16 | 31% |
| stelo.NeuroVortex 1.4 | 13 | 38% |
| darkcanuck.Leon 1.01 | 5 | 100% |
| bts.wiki.RipCurl 0.9b | 4 | 25% |

Hadur died in 55 of 70 rounds, at a mean tick of 1179. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| stelo.NeuroVortex 1.4 | 18 | 33% | 21 |
| aaa.r.ScalarR 0.005g.047 | 17 | 31% | 23 |
| bts.wiki.RipCurl 0.9b | 8 | 15% | 8 |
| brainfade.melee.Genghis 0.36 | 4 | 7% | 4 |
| jrm.Test0 1.0 | 3 | 5% | 3 |
| darkcanuck.Leon 1.01 | 2 | 4% | 7 |
| jaybot.bots.Oddball 4.0 | 2 | 4% | 2 |
| cs.sheldor.Talon 1.1 | 1 | 2% | 2 |

Posture (Hadur's M records, 70 rounds): 46508 melee ticks, 43938 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 33 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 31 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 14261 sent, 12578 reached their opponent, 1918 virtual hits (15.2% of those reached).

