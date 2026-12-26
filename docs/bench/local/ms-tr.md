# Bench suite: ms12.txt

## Melee bench: S01

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3134845. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 31 over 2 battles (15.5 per battle, most in one battle 16). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 65.6 | 74.8 | 8 / 70 | 3.27 | 15.3% | 9718 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 18.6% | 27 |
| stelo.NeuroVortex 1.4 | 2.0 | 18.3% | 26 |
| hadur117.Hadur 3.27.1aa | 3.5 | 15.3% | 8 |
| voidious.Diamond 1.8.28 | 3.5 | 15.1% | 10 |
| sgp.JollyNinja 3.53 | 5.5 | 8.4% | 0 |
| lorneswork.Predator 1.0 | 5.5 | 9.3% | 0 |
| kawigi.sbf.FloodSonnet 0.9 | 7.5 | 4.6% | 0 |
| mz.MicroGodMelee 1 | 7.5 | 4.9% | 0 |
| skm.butterfly 1.0 | 9.0 | 3.5% | 0 |
| mym.EdgeStalker 1.0 | 10.0 | 2.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 3 | 65.1 | 75.6 | 3 / 35 | 4560 |
| 2 | 4 | 66.1 | 74.0 | 5 / 35 | 5158 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 14 | 21% |
| stelo.NeuroVortex 1.4 | 8 | 38% |
| voidious.Diamond 1.8.28 | 2 | 50% |

Hadur died in 62 of 70 rounds, at a mean tick of 963. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 26 | 42% | 31 |
| stelo.NeuroVortex 1.4 | 18 | 29% | 20 |
| voidious.Diamond 1.8.28 | 12 | 19% | 13 |
| mz.MicroGodMelee 1 | 2 | 3% | 2 |
| lorneswork.Predator 1.0 | 2 | 3% | 2 |
| kawigi.sbf.FloodSonnet 0.9 | 1 | 2% | 1 |
| sgp.JollyNinja 3.53 | 1 | 2% | 1 |

Posture (Hadur's M records, 70 rounds): 55347 melee ticks, 18434 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 62 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 62 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 15058 sent, 13371 reached their opponent, 2042 virtual hits (15.3% of those reached).

## Melee bench: S02

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3827207. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 26 over 2 battles (13.0 per battle, most in one battle 14). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.5 | 79.8 | 17 / 70 | 2.81 | 16.7% | 9609 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 18.4% | 30 |
| hadur117.Hadur 3.27.1aa | 2.0 | 16.7% | 17 |
| stelo.NeuroVortex 1.4 | 3.0 | 16.1% | 18 |
| pulsar.PulsarMax 0.8.9 | 5.0 | 8.9% | 2 |
| com.cohesiva.robocode.ManOwaR 1.0 | 5.5 | 8.5% | 0 |
| lrem.micro.SpikeSoldier 0.4 | 5.5 | 8.5% | 0 |
| Noran.BitchingElk 0.054 | 6.5 | 7.8% | 2 |
| sch.Simone 0.3d | 7.5 | 7.2% | 1 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 9.0 | 6.2% | 0 |
| stelo.PatternRobot 1.0 | 10.0 | 1.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 66.4 | 78.1 | 10 / 35 | 4996 |
| 2 | 2 | 66.5 | 81.6 | 7 / 35 | 4613 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 21 | 29% |
| stelo.NeuroVortex 1.4 | 6 | 50% |
| Noran.BitchingElk 0.054 | 3 | 100% |
| sch.Simone 0.3d | 3 | 67% |
| pulsar.PulsarMax 0.8.9 | 2 | 50% |
| com.cohesiva.robocode.ManOwaR 1.0 | 1 | 100% |
| lrem.micro.SpikeSoldier 0.4 | 1 | 100% |

Hadur died in 53 of 70 rounds, at a mean tick of 1232. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 27 | 51% | 33 |
| stelo.NeuroVortex 1.4 | 11 | 21% | 15 |
| com.cohesiva.robocode.ManOwaR 1.0 | 4 | 8% | 6 |
| pulsar.PulsarMax 0.8.9 | 4 | 8% | 4 |
| sch.Simone 0.3d | 3 | 6% | 3 |
| Noran.BitchingElk 0.054 | 2 | 4% | 5 |
| lrem.micro.SpikeSoldier 0.4 | 2 | 4% | 4 |

Posture (Hadur's M records, 70 rounds): 56483 melee ticks, 38392 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 33 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 33 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 17949 sent, 16295 reached their opponent, 2387 virtual hits (14.6% of those reached).

## Melee bench: S03

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2846366. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 43 over 2 battles (21.5 per battle, most in one battle 28). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.6 | 86.3 | 12 / 70 | 2.23 | 17.2% | 10521 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 18.7% | 34 |
| stelo.NeuroVortex 1.4 | 2.0 | 18.0% | 24 |
| hadur117.Hadur 3.27.1aa | 3.0 | 17.2% | 12 |
| radnor.DoctorBob 1.42 | 4.0 | 11.7% | 0 |
| adt.Ar1 2.1 | 5.0 | 7.8% | 0 |
| oa.weak.FlyMk1 0.1 | 6.0 | 6.5% | 0 |
| urdos.URDOS 1.3 | 7.5 | 5.9% | 0 |
| de.simpleworks.robocode.bots.swiBot 1.0 | 8.5 | 4.9% | 0 |
| bwbaugh.nano.Tirunculus 0.0.0a | 9.0 | 4.8% | 0 |
| ghent.ArthurPanzergon 1.0.0 | 9.0 | 4.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 3 | 67.5 | 85.7 | 3 / 35 | 5490 |
| 2 | 3 | 67.7 | 87.0 | 9 / 35 | 5031 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 28 | 25% |
| stelo.NeuroVortex 1.4 | 15 | 27% |
| radnor.DoctorBob 1.42 | 1 | 100% |

Hadur died in 58 of 70 rounds, at a mean tick of 1691. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 31 | 53% | 38 |
| stelo.NeuroVortex 1.4 | 25 | 43% | 29 |
| radnor.DoctorBob 1.42 | 2 | 3% | 3 |

Posture (Hadur's M records, 70 rounds): 59617 melee ticks, 80626 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 30 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 24 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 14442 sent, 12701 reached their opponent, 2120 virtual hits (16.7% of those reached).

## Melee bench: S04

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2906138. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 44 over 2 battles (22.0 per battle, most in one battle 30). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.4 | 78.7 | 11 / 70 | 2.91 | 16.4% | 10127 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 (1) | 1.5 | 18.0% | 21 |
| stelo.NeuroVortex 1.4 | 2.0 | 18.0% | 24 |
| aaa.r.ScalarR 0.005g.047 (2) | 2.5 | 17.0% | 13 |
| hadur117.Hadur 3.27.1aa | 4.0 | 16.4% | 11 |
| TNT.TNT 0.99.1 | 5.0 | 9.1% | 1 |
| css.Delitioner 0.11 | 6.5 | 5.7% | 0 |
| rampancy.Durandal 2.1d | 7.0 | 4.8% | 0 |
| tj.zombie1n 1.0.1 | 8.0 | 4.3% | 0 |
| spin.Bugstard 0.012b | 8.5 | 4.5% | 0 |
| sp.Nanos.Ember 1.1 | 10.0 | 2.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 4 | 66.8 | 78.7 | 3 / 35 | 4931 |
| 2 | 4 | 68.0 | 78.7 | 8 / 35 | 5196 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 (2) | 10 | 30% |
| aaa.r.ScalarR 0.005g.047 (1) | 7 | 71% |
| stelo.NeuroVortex 1.4 | 7 | 29% |
| TNT.TNT 0.99.1 | 1 | 100% |

Hadur died in 59 of 70 rounds, at a mean tick of 1117. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 (1) | 21 | 36% | 26 |
| stelo.NeuroVortex 1.4 | 21 | 36% | 23 |
| aaa.r.ScalarR 0.005g.047 (2) | 14 | 24% | 17 |
| TNT.TNT 0.99.1 | 2 | 3% | 3 |
| css.Delitioner 0.11 | 1 | 2% | 1 |

Posture (Hadur's M records, 70 rounds): 62141 melee ticks, 25788 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 52 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 52 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 17933 sent, 16156 reached their opponent, 2201 virtual hits (13.6% of those reached).

## Melee bench: S05

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2439495. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 52 over 2 battles (26.0 per battle, most in one battle 35). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 63.5 | 71.6 | 11 / 70 | 3.56 | 14.5% | 8380 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.5 | 17.0% | 24 |
| stelo.NeuroVortex 1.4 | 1.5 | 16.5% | 20 |
| justin.DemonicRage 3.4 | 3.5 | 14.2% | 9 |
| hadur117.Hadur 3.27.1aa | 3.5 | 14.5% | 11 |
| wompi.Numbat 2.1 | 5.0 | 11.7% | 6 |
| axeBots.HataMoto 3.09 | 6.0 | 8.3% | 0 |
| ms.Ares 0.19 | 7.0 | 7.7% | 0 |
| supersample.SuperBoxBot 1.0 | 8.0 | 4.1% | 0 |
| Queens_teamrobot.UltraRazor 1.0 | 9.0 | 3.2% | 0 |
| davidalves.net.DuelistMicroMelee 1.4 | 10.0 | 2.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 4 | 63.0 | 70.8 | 6 / 35 | 4020 |
| 2 | 3 | 64.1 | 72.4 | 5 / 35 | 4360 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 9 | 33% |
| justin.DemonicRage 3.4 | 5 | 80% |
| stelo.NeuroVortex 1.4 | 5 | 40% |
| wompi.Numbat 2.1 | 2 | 100% |

Hadur died in 59 of 70 rounds, at a mean tick of 878. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 23 | 39% | 27 |
| justin.DemonicRage 3.4 | 13 | 22% | 17 |
| stelo.NeuroVortex 1.4 | 11 | 19% | 12 |
| wompi.Numbat 2.1 | 8 | 14% | 10 |
| axeBots.HataMoto 3.09 | 2 | 3% | 2 |
| ms.Ares 0.19 | 1 | 2% | 1 |
| supersample.SuperBoxBot 1.0 | 1 | 2% | 1 |

Posture (Hadur's M records, 70 rounds): 47438 melee ticks, 22834 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 50 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 50 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 14895 sent, 13193 reached their opponent, 2043 virtual hits (15.5% of those reached).

## Melee bench: S06

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3352070. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 33 over 2 battles (16.5 per battle, most in one battle 17). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.5 | 80.0 | 9 / 70 | 2.80 | 16.1% | 9101 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 19.1% | 34 |
| stelo.NeuroVortex 1.4 | 2.0 | 17.4% | 25 |
| hadur117.Hadur 3.27.1aa | 3.0 | 16.1% | 9 |
| origin.SleepSiphon 1.7b | 4.0 | 11.8% | 1 |
| pe.minimelee.SandboxMiniMelee 1.1 | 5.5 | 9.8% | 1 |
| mld.Wisdom 1.0 | 6.0 | 8.8% | 0 |
| gg.Wolverine 2.0 | 6.5 | 7.7% | 0 |
| DBall.NUKE 0.1 | 8.0 | 4.7% | 0 |
| spinnercat.Omen 1.0 | 9.0 | 3.0% | 0 |
| sample.Fire 1.0 | 10.0 | 1.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 3 | 66.4 | 80.0 | 6 / 35 | 4430 |
| 2 | 3 | 66.5 | 80.0 | 3 / 35 | 4671 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| stelo.NeuroVortex 1.4 | 15 | 33% |
| aaa.r.ScalarR 0.005g.047 | 14 | 7% |
| origin.SleepSiphon 1.7b | 3 | 100% |
| pe.minimelee.SandboxMiniMelee 1.1 | 1 | 0% |

Hadur died in 61 of 70 rounds, at a mean tick of 1374. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 31 | 51% | 34 |
| stelo.NeuroVortex 1.4 | 21 | 34% | 23 |
| origin.SleepSiphon 1.7b | 5 | 8% | 8 |
| mld.Wisdom 1.0 | 2 | 3% | 2 |
| pe.minimelee.SandboxMiniMelee 1.1 | 1 | 2% | 2 |
| DBall.NUKE 0.1 | 1 | 2% | 1 |

Posture (Hadur's M records, 70 rounds): 53699 melee ticks, 44513 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 35 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 35 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 14514 sent, 12831 reached their opponent, 2211 virtual hits (17.2% of those reached).

## Melee bench: S07

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3276393. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 29 over 2 battles (14.5 per battle, most in one battle 15). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.3 | 85.2 | 18 / 70 | 2.33 | 17.8% | 10296 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 2.0 | 17.8% | 18 |
| stelo.NeuroVortex 1.4 | 2.0 | 17.8% | 24 |
| aaa.r.ScalarR 0.005g.047 | 2.0 | 17.6% | 23 |
| rtk.Tachikoma 1.0 | 4.5 | 11.7% | 2 |
| rsalesc.melee.Monk 0.3.6c | 4.5 | 12.3% | 2 |
| franzor.Lizt 1.3.1 | 6.0 | 7.7% | 1 |
| lrem.micro.MoggFanatic 0.2 | 7.5 | 6.0% | 0 |
| exauge.GateKeeper 1.1.121g | 7.5 | 5.8% | 0 |
| skm.PateranBotlock2 1.0 | 9.0 | 2.5% | 0 |
| sample.Target 1.0 | 10.0 | 0.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.2 | 87.6 | 11 / 35 | 5390 |
| 2 | 3 | 68.4 | 82.9 | 7 / 35 | 4906 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 21 | 48% |
| stelo.NeuroVortex 1.4 | 19 | 42% |
| rtk.Tachikoma 1.0 | 1 | 0% |
| franzor.Lizt 1.3.1 | 1 | 0% |

Hadur died in 52 of 70 rounds, at a mean tick of 1218. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 21 | 40% | 32 |
| stelo.NeuroVortex 1.4 | 19 | 37% | 27 |
| rtk.Tachikoma 1.0 | 7 | 13% | 7 |
| rsalesc.melee.Monk 0.3.6c | 4 | 8% | 4 |
| franzor.Lizt 1.3.1 | 1 | 2% | 0 |

Posture (Hadur's M records, 70 rounds): 61059 melee ticks, 37412 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 34 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 34 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 17132 sent, 15507 reached their opponent, 2251 virtual hits (14.5% of those reached).

## Melee bench: S08

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2827287. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 88 over 2 battles (44.0 per battle, most in one battle 62). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.7 | 83.5 | 8 / 70 | 2.49 | 17.0% | 10033 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 19.6% | 34 |
| stelo.NeuroVortex 1.4 | 2.0 | 18.0% | 28 |
| hadur117.Hadur 3.27.1aa | 3.0 | 17.0% | 8 |
| shrub.Vapour v159 | 4.0 | 10.1% | 0 |
| com.spp.robocode.MostlyHarmless 010 | 5.0 | 9.7% | 0 |
| m3thos.Eva00 1.1 | 6.0 | 7.9% | 0 |
| jwst.DAD.DarkAndDarker 1.1 | 7.0 | 7.2% | 0 |
| qualidafial.MajorDick 1.0.1 | 8.0 | 5.1% | 0 |
| zyx.nano.BacillusComma 1.0 | 9.0 | 3.1% | 0 |
| SHAM.WOW 1.4 | 10.0 | 2.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 3 | 67.0 | 81.6 | 3 / 35 | 4781 |
| 2 | 3 | 68.4 | 85.4 | 5 / 35 | 5252 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 22 | 14% |
| stelo.NeuroVortex 1.4 | 20 | 20% |
| shrub.Vapour v159 | 1 | 100% |

Hadur died in 63 of 70 rounds, at a mean tick of 1973. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 32 | 51% | 35 |
| stelo.NeuroVortex 1.4 | 26 | 41% | 30 |
| com.spp.robocode.MostlyHarmless 010 | 3 | 5% | 3 |
| shrub.Vapour v159 | 1 | 2% | 2 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 70 rounds): 56344 melee ticks, 81454 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 40 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 40 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 16184 sent, 14480 reached their opponent, 2118 virtual hits (14.6% of those reached).

## Melee bench: S09

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2979131. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 36 over 2 battles (18.0 per battle, most in one battle 20). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 63.5 | 74.4 | 9 / 70 | 3.30 | 14.8% | 7967 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 17.7% | 30 |
| hadur117.Hadur 3.27.1aa | 2.5 | 14.8% | 9 |
| stelo.NeuroVortex 1.4 | 2.5 | 15.8% | 22 |
| positive.Portia 1.26e | 4.0 | 12.5% | 6 |
| kc.micro.Figment 1.0 | 5.0 | 10.7% | 3 |
| yagami.Tidus 0.11 | 6.0 | 7.8% | 0 |
| mc2.enemy.Original 0.9 | 7.5 | 6.8% | 0 |
| pedersen.Grishnakh 1.0 | 7.5 | 6.5% | 0 |
| dft.Calliope 5.6 | 9.0 | 5.6% | 0 |
| robar.nano.Assertive_Melee 0.2 | 10.0 | 1.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 63.7 | 74.6 | 6 / 35 | 4141 |
| 2 | 3 | 63.3 | 74.3 | 3 / 35 | 3826 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 12 | 33% |
| stelo.NeuroVortex 1.4 | 11 | 9% |
| positive.Portia 1.26e | 4 | 25% |
| kc.micro.Figment 1.0 | 3 | 67% |
| pedersen.Grishnakh 1.0 | 1 | 100% |

Hadur died in 61 of 70 rounds, at a mean tick of 1063. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 18 | 30% | 22 |
| stelo.NeuroVortex 1.4 | 17 | 28% | 18 |
| positive.Portia 1.26e | 9 | 15% | 10 |
| kc.micro.Figment 1.0 | 8 | 13% | 11 |
| yagami.Tidus 0.11 | 6 | 10% | 6 |
| mc2.enemy.Original 0.9 | 2 | 3% | 2 |
| dft.Calliope 5.6 | 1 | 2% | 1 |

Posture (Hadur's M records, 70 rounds): 49036 melee ticks, 29616 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 34 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 34 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 15291 sent, 13638 reached their opponent, 1834 virtual hits (13.4% of those reached).

## Melee bench: S10

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2703084. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 52 over 2 battles (26.0 per battle, most in one battle 32). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.0 | 82.9 | 16 / 70 | 2.54 | 16.8% | 9463 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 18.3% | 28 |
| hadur117.Hadur 3.27.1aa | 2.5 | 16.8% | 16 |
| stelo.NeuroVortex 1.4 | 2.5 | 17.3% | 26 |
| DTF.Kludgy 1.2b | 4.5 | 11.0% | 2 |
| ne.Chimera 1.2 | 5.0 | 10.0% | 0 |
| ejb.Polaris 1.0.1 | 5.5 | 8.9% | 1 |
| vStar.RAFzilla 2.15 | 7.0 | 6.6% | 0 |
| tvv.micro.Antares 1.1.1 | 8.0 | 5.2% | 0 |
| kurios.DOSexe .9b | 9.0 | 3.5% | 0 |
| donjezza.Muncho 1.0 | 10.0 | 2.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 68.7 | 87.6 | 10 / 35 | 4914 |
| 2 | 3 | 65.3 | 78.1 | 6 / 35 | 4549 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 22 | 45% |
| stelo.NeuroVortex 1.4 | 17 | 24% |
| DTF.Kludgy 1.2b | 3 | 67% |

Hadur died in 54 of 70 rounds, at a mean tick of 1641. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| stelo.NeuroVortex 1.4 | 28 | 52% | 32 |
| aaa.r.ScalarR 0.005g.047 | 20 | 37% | 30 |
| DTF.Kludgy 1.2b | 4 | 7% | 6 |
| ejb.Polaris 1.0.1 | 1 | 2% | 1 |
| ne.Chimera 1.2 | 1 | 2% | 1 |

Posture (Hadur's M records, 70 rounds): 52284 melee ticks, 70369 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 47 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 47 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 16021 sent, 14323 reached their opponent, 2016 virtual hits (14.1% of those reached).

## Melee bench: S11

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2558452. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 25 over 2 battles (12.5 per battle, most in one battle 13). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 62.4 | 72.5 | 12 / 70 | 3.47 | 14.3% | 7135 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.5 | 16.4% | 25 |
| stelo.NeuroVortex 1.4 | 1.5 | 16.6% | 24 |
| hadur117.Hadur 3.27.1aa | 3.0 | 14.3% | 12 |
| rz.Aleph 0.34 | 4.0 | 13.3% | 6 |
| djc.DynaBot 0.1.1 | 5.0 | 10.0% | 3 |
| cx.mini.Nimrod 0.55 | 6.0 | 9.4% | 1 |
| rdt199.Warlord 0.73 | 7.0 | 6.4% | 0 |
| br2.MobyDickBot 1.6 | 8.0 | 6.0% | 0 |
| jeremyreeder.Vincent 2011.12.09 | 9.0 | 4.3% | 0 |
| stelo.MirrorNano 1.3 | 10.0 | 3.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 3 | 62.5 | 72.4 | 7 / 35 | 3483 |
| 2 | 3 | 62.3 | 72.7 | 5 / 35 | 3652 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 9 | 33% |
| stelo.NeuroVortex 1.4 | 8 | 13% |
| rz.Aleph 0.34 | 4 | 100% |
| djc.DynaBot 0.1.1 | 4 | 25% |
| rdt199.Warlord 0.73 | 2 | 100% |
| cx.mini.Nimrod 0.55 | 2 | 50% |

Hadur died in 59 of 70 rounds, at a mean tick of 795. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| stelo.NeuroVortex 1.4 | 18 | 31% | 20 |
| aaa.r.ScalarR 0.005g.047 | 14 | 24% | 18 |
| rz.Aleph 0.34 | 14 | 24% | 17 |
| cx.mini.Nimrod 0.55 | 7 | 12% | 7 |
| djc.DynaBot 0.1.1 | 4 | 7% | 4 |
| rdt199.Warlord 0.73 | 1 | 2% | 3 |
| stelo.MirrorNano 1.3 | 1 | 2% | 1 |

Posture (Hadur's M records, 70 rounds): 47588 melee ticks, 14758 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 40 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 40 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 15136 sent, 13424 reached their opponent, 1799 virtual hits (13.4% of those reached).

## Melee bench: S12

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2878699. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 49 over 2 battles (24.5 per battle, most in one battle 25). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 64.7 | 78.1 | 18 / 70 | 2.97 | 15.8% | 7775 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.5 | 17.1% | 30 |
| hadur117.Hadur 3.27.1aa | 2.0 | 15.8% | 18 |
| stelo.NeuroVortex 1.4 | 2.5 | 14.5% | 18 |
| bts.wiki.RipCurl 0.9b | 4.0 | 11.7% | 1 |
| darkcanuck.Leon 1.01 | 5.0 | 10.5% | 3 |
| brainfade.melee.Genghis 0.36 | 6.0 | 8.6% | 0 |
| jrm.Test0 1.0 | 7.0 | 8.1% | 0 |
| cs.sheldor.Talon 1.1 | 8.0 | 6.2% | 0 |
| jaybot.bots.Oddball 4.0 | 9.5 | 3.5% | 0 |
| jp.Perpy 16.0 | 9.5 | 4.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 3 | 63.4 | 74.6 | 7 / 35 | 3623 |
| 2 | 1 | 66.0 | 81.6 | 11 / 35 | 4152 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 16 | 25% |
| stelo.NeuroVortex 1.4 | 13 | 23% |
| bts.wiki.RipCurl 0.9b | 8 | 88% |
| jrm.Test0 1.0 | 2 | 100% |
| brainfade.melee.Genghis 0.36 | 1 | 100% |
| darkcanuck.Leon 1.01 | 1 | 100% |

Hadur died in 52 of 70 rounds, at a mean tick of 1209. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 20 | 38% | 25 |
| stelo.NeuroVortex 1.4 | 16 | 31% | 20 |
| bts.wiki.RipCurl 0.9b | 7 | 13% | 12 |
| darkcanuck.Leon 1.01 | 5 | 10% | 8 |
| jrm.Test0 1.0 | 3 | 6% | 3 |
| cs.sheldor.Talon 1.1 | 1 | 2% | 1 |
| brainfade.melee.Genghis 0.36 | 0 | 0% | 1 |

Posture (Hadur's M records, 70 rounds): 45637 melee ticks, 41010 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 47 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 47 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 14238 sent, 12578 reached their opponent, 1975 virtual hits (15.7% of those reached).

