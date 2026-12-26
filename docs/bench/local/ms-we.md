# Bench suite: ms12.txt

## Melee bench: S01

hadur117.Hadur 3.27.1whe against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2830614. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 37 over 2 battles (18.5 per battle, most in one battle 23). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 64.1 | 72.5 | 3 / 70 | 3.47 | 14.6% | 9633 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.5 | 18.0% | 25 |
| stelo.NeuroVortex 1.4 | 1.5 | 18.0% | 29 |
| voidious.Diamond 1.8.28 | 3.0 | 15.8% | 12 |
| hadur117.Hadur 3.27.1whe | 4.0 | 14.6% | 3 |
| lorneswork.Predator 1.0 | 5.5 | 8.8% | 0 |
| sgp.JollyNinja 3.53 | 5.5 | 8.9% | 1 |
| mz.MicroGodMelee 1 | 7.0 | 5.3% | 0 |
| kawigi.sbf.FloodSonnet 0.9 | 8.0 | 4.8% | 0 |
| skm.butterfly 1.0 | 9.0 | 3.5% | 0 |
| mym.EdgeStalker 1.0 | 10.0 | 2.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 4 | 63.8 | 72.4 | 2 / 35 | 4453 |
| 2 | 4 | 64.4 | 72.7 | 1 / 35 | 5180 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 7 | 29% |
| stelo.NeuroVortex 1.4 | 6 | 0% |
| sgp.JollyNinja 3.53 | 1 | 100% |
| voidious.Diamond 1.8.28 | 1 | 0% |

Hadur died in 67 of 70 rounds, at a mean tick of 1005. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 26 | 39% | 28 |
| voidious.Diamond 1.8.28 | 21 | 31% | 21 |
| stelo.NeuroVortex 1.4 | 15 | 22% | 15 |
| sgp.JollyNinja 3.53 | 3 | 4% | 3 |
| lorneswork.Predator 1.0 | 2 | 3% | 3 |

Posture (Hadur's M records, 70 rounds): 51282 melee ticks, 23775 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 80 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 80 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 14863 sent, 13013 reached their opponent, 1999 virtual hits (15.4% of those reached).

## Melee bench: S02

hadur117.Hadur 3.27.1whe against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2559135. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 31 over 2 battles (15.5 per battle, most in one battle 20). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.6 | 80.2 | 15 / 70 | 2.79 | 16.7% | 9567 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.5 | 17.6% | 26 |
| stelo.NeuroVortex 1.4 | 1.5 | 17.4% | 25 |
| hadur117.Hadur 3.27.1whe | 3.0 | 16.7% | 15 |
| lrem.micro.SpikeSoldier 0.4 | 4.5 | 8.6% | 0 |
| com.cohesiva.robocode.ManOwaR 1.0 | 5.5 | 8.5% | 1 |
| pulsar.PulsarMax 0.8.9 | 5.5 | 9.2% | 2 |
| sch.Simone 0.3d | 6.5 | 7.4% | 1 |
| Noran.BitchingElk 0.054 | 8.5 | 6.5% | 0 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 8.5 | 6.5% | 0 |
| stelo.PatternRobot 1.0 | 10.0 | 1.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 3 | 66.8 | 81.6 | 6 / 35 | 4846 |
| 2 | 3 | 66.4 | 78.7 | 9 / 35 | 4721 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 17 | 24% |
| stelo.NeuroVortex 1.4 | 17 | 41% |
| sch.Simone 0.3d | 3 | 67% |
| pulsar.PulsarMax 0.8.9 | 2 | 50% |
| Noran.BitchingElk 0.054 | 1 | 100% |

Hadur died in 55 of 70 rounds, at a mean tick of 1500. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 26 | 47% | 31 |
| stelo.NeuroVortex 1.4 | 19 | 35% | 26 |
| sch.Simone 0.3d | 4 | 7% | 6 |
| pulsar.PulsarMax 0.8.9 | 3 | 5% | 4 |
| com.cohesiva.robocode.ManOwaR 1.0 | 2 | 4% | 2 |
| lrem.micro.SpikeSoldier 0.4 | 1 | 2% | 1 |

Posture (Hadur's M records, 70 rounds): 55131 melee ticks, 52597 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 54 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 54 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 17961 sent, 16395 reached their opponent, 2403 virtual hits (14.7% of those reached).

## Melee bench: S03

hadur117.Hadur 3.27.1whe against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2883697. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 34 over 2 battles (17.0 per battle, most in one battle 19). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.2 | 81.7 | 6 / 70 | 2.64 | 16.3% | 10405 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| stelo.NeuroVortex 1.4 | 1.0 | 19.0% | 35 |
| aaa.r.ScalarR 0.005g.047 | 2.0 | 18.6% | 29 |
| hadur117.Hadur 3.27.1whe | 3.0 | 16.3% | 6 |
| radnor.DoctorBob 1.42 | 4.0 | 11.5% | 0 |
| adt.Ar1 2.1 | 5.0 | 7.9% | 0 |
| oa.weak.FlyMk1 0.1 | 6.0 | 6.9% | 0 |
| bwbaugh.nano.Tirunculus 0.0.0a | 7.5 | 5.3% | 0 |
| urdos.URDOS 1.3 | 7.5 | 5.9% | 0 |
| de.simpleworks.robocode.bots.swiBot 1.0 | 9.0 | 4.6% | 0 |
| ghent.ArthurPanzergon 1.0.0 | 10.0 | 4.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 3 | 65.7 | 81.0 | 2 / 35 | 5160 |
| 2 | 3 | 66.8 | 82.5 | 4 / 35 | 5245 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 19 | 16% |
| stelo.NeuroVortex 1.4 | 16 | 13% |
| radnor.DoctorBob 1.42 | 1 | 100% |

Hadur died in 64 of 70 rounds, at a mean tick of 1640. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 34 | 53% | 37 |
| stelo.NeuroVortex 1.4 | 25 | 39% | 27 |
| bwbaugh.nano.Tirunculus 0.0.0a | 2 | 3% | 2 |
| ghent.ArthurPanzergon 1.0.0 | 2 | 3% | 2 |
| radnor.DoctorBob 1.42 | 1 | 2% | 2 |

Posture (Hadur's M records, 70 rounds): 56842 melee ticks, 62111 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 54 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 47 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 14232 sent, 12472 reached their opponent, 2195 virtual hits (17.6% of those reached).

## Melee bench: S04

hadur117.Hadur 3.27.1whe against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2594595. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 41 over 2 battles (20.5 per battle, most in one battle 23). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.8 | 75.2 | 7 / 70 | 3.23 | 16.0% | 10681 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 (1) | 1.5 | 18.3% | 26 |
| stelo.NeuroVortex 1.4 | 2.5 | 17.7% | 18 |
| aaa.r.ScalarR 0.005g.047 (2) | 2.5 | 17.1% | 17 |
| hadur117.Hadur 3.27.1whe | 3.5 | 16.0% | 7 |
| TNT.TNT 0.99.1 | 5.0 | 9.4% | 2 |
| css.Delitioner 0.11 | 6.0 | 6.4% | 0 |
| rampancy.Durandal 2.1d | 7.5 | 5.0% | 0 |
| tj.zombie1n 1.0.1 | 8.0 | 4.4% | 0 |
| spin.Bugstard 0.012b | 8.5 | 3.9% | 0 |
| sp.Nanos.Ember 1.1 | 10.0 | 2.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 3 | 67.2 | 77.1 | 6 / 35 | 5176 |
| 2 | 4 | 66.4 | 73.3 | 1 / 35 | 5505 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 (1) | 12 | 33% |
| stelo.NeuroVortex 1.4 | 8 | 25% |
| aaa.r.ScalarR 0.005g.047 (2) | 4 | 25% |

Hadur died in 63 of 70 rounds, at a mean tick of 1155. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 (1) | 23 | 37% | 27 |
| stelo.NeuroVortex 1.4 | 20 | 32% | 22 |
| aaa.r.ScalarR 0.005g.047 (2) | 16 | 25% | 17 |
| TNT.TNT 0.99.1 | 4 | 6% | 4 |

Posture (Hadur's M records, 70 rounds): 59791 melee ticks, 27260 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 77 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 77 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 17552 sent, 15865 reached their opponent, 2256 virtual hits (14.2% of those reached).

## Melee bench: S05

hadur117.Hadur 3.27.1whe against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2625989. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 31 over 2 battles (15.5 per battle, most in one battle 18). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 63.4 | 71.7 | 11 / 70 | 3.54 | 14.4% | 8220 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.5 | 16.8% | 20 |
| stelo.NeuroVortex 1.4 | 1.5 | 16.3% | 25 |
| hadur117.Hadur 3.27.1whe | 3.5 | 14.4% | 11 |
| justin.DemonicRage 3.4 | 3.5 | 13.9% | 9 |
| wompi.Numbat 2.1 | 5.0 | 12.6% | 4 |
| ms.Ares 0.19 | 6.5 | 7.6% | 0 |
| axeBots.HataMoto 3.09 | 6.5 | 8.3% | 2 |
| supersample.SuperBoxBot 1.0 | 8.5 | 3.8% | 0 |
| davidalves.net.DuelistMicroMelee 1.4 | 8.5 | 3.3% | 0 |
| Queens_teamrobot.UltraRazor 1.0 | 10.0 | 3.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 3 | 63.5 | 73.0 | 7 / 35 | 3927 |
| 2 | 4 | 63.2 | 70.5 | 4 / 35 | 4293 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 12 | 42% |
| stelo.NeuroVortex 1.4 | 7 | 43% |
| wompi.Numbat 2.1 | 3 | 67% |
| justin.DemonicRage 3.4 | 3 | 33% |

Hadur died in 60 of 70 rounds, at a mean tick of 977. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 18 | 30% | 24 |
| stelo.NeuroVortex 1.4 | 17 | 28% | 19 |
| wompi.Numbat 2.1 | 10 | 17% | 12 |
| justin.DemonicRage 3.4 | 10 | 17% | 11 |
| axeBots.HataMoto 3.09 | 4 | 7% | 4 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 70 rounds): 48469 melee ticks, 25899 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 71 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 71 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 15053 sent, 13359 reached their opponent, 2010 virtual hits (15.0% of those reached).

## Melee bench: S06

hadur117.Hadur 3.27.1whe against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2919916. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 50 over 2 battles (25.0 per battle, most in one battle 25). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.3 | 81.9 | 12 / 70 | 2.63 | 16.8% | 10056 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 18.7% | 36 |
| stelo.NeuroVortex 1.4 | 2.5 | 16.7% | 22 |
| hadur117.Hadur 3.27.1whe | 2.5 | 16.8% | 12 |
| origin.SleepSiphon 1.7b | 4.0 | 12.3% | 0 |
| mld.Wisdom 1.0 | 5.5 | 8.8% | 0 |
| pe.minimelee.SandboxMiniMelee 1.1 | 5.5 | 9.3% | 0 |
| gg.Wolverine 2.0 | 7.0 | 7.7% | 0 |
| DBall.NUKE 0.1 | 8.0 | 4.6% | 0 |
| spinnercat.Omen 1.0 | 9.0 | 3.3% | 0 |
| sample.Fire 1.0 | 10.0 | 1.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 3 | 66.7 | 79.4 | 5 / 35 | 5021 |
| 2 | 2 | 67.9 | 84.4 | 7 / 35 | 5035 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 23 | 22% |
| stelo.NeuroVortex 1.4 | 8 | 13% |
| origin.SleepSiphon 1.7b | 6 | 100% |

Hadur died in 58 of 70 rounds, at a mean tick of 1434. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 33 | 57% | 38 |
| stelo.NeuroVortex 1.4 | 15 | 26% | 17 |
| origin.SleepSiphon 1.7b | 6 | 10% | 10 |
| pe.minimelee.SandboxMiniMelee 1.1 | 2 | 3% | 2 |
| gg.Wolverine 2.0 | 2 | 3% | 2 |
| DBall.NUKE 0.1 | 0 | 0% | 1 |

Posture (Hadur's M records, 70 rounds): 52005 melee ticks, 55248 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 56 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 51 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 14178 sent, 12484 reached their opponent, 2082 virtual hits (16.7% of those reached).

## Melee bench: S07

hadur117.Hadur 3.27.1whe against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2752507. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 50 over 2 battles (25.0 per battle, most in one battle 30). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.6 | 84.1 | 22 / 70 | 2.43 | 17.5% | 9901 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| stelo.NeuroVortex 1.4 | 2.0 | 17.3% | 22 |
| aaa.r.ScalarR 0.005g.047 | 2.0 | 17.4% | 23 |
| hadur117.Hadur 3.27.1whe | 2.0 | 17.5% | 22 |
| rtk.Tachikoma 1.0 | 4.0 | 12.0% | 4 |
| rsalesc.melee.Monk 0.3.6c | 5.0 | 11.4% | 0 |
| franzor.Lizt 1.3.1 | 6.0 | 8.3% | 1 |
| exauge.GateKeeper 1.1.121g | 7.5 | 6.3% | 0 |
| lrem.micro.MoggFanatic 0.2 | 7.5 | 6.4% | 0 |
| skm.PateranBotlock2 1.0 | 9.0 | 2.2% | 0 |
| sample.Target 1.0 | 10.0 | 1.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 3 | 67.3 | 81.6 | 7 / 35 | 4653 |
| 2 | 1 | 69.9 | 86.7 | 15 / 35 | 5248 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 17 | 59% |
| stelo.NeuroVortex 1.4 | 15 | 40% |
| rtk.Tachikoma 1.0 | 5 | 80% |
| rsalesc.melee.Monk 0.3.6c | 1 | 100% |
| franzor.Lizt 1.3.1 | 1 | 100% |

Hadur died in 49 of 70 rounds, at a mean tick of 1420. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 21 | 43% | 34 |
| stelo.NeuroVortex 1.4 | 14 | 29% | 19 |
| rtk.Tachikoma 1.0 | 8 | 16% | 11 |
| rsalesc.melee.Monk 0.3.6c | 3 | 6% | 4 |
| franzor.Lizt 1.3.1 | 2 | 4% | 2 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 70 rounds): 57366 melee ticks, 49037 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 59 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 50 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 16827 sent, 15091 reached their opponent, 2177 virtual hits (14.4% of those reached).

## Melee bench: S08

hadur117.Hadur 3.27.1whe against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2889192. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 52 over 2 battles (26.0 per battle, most in one battle 32). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.2 | 83.3 | 11 / 70 | 2.50 | 17.3% | 10412 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 19.4% | 29 |
| stelo.NeuroVortex 1.4 | 2.0 | 18.9% | 30 |
| hadur117.Hadur 3.27.1whe | 3.0 | 17.3% | 11 |
| shrub.Vapour v159 | 4.0 | 10.5% | 0 |
| jwst.DAD.DarkAndDarker 1.1 | 5.5 | 8.1% | 0 |
| com.spp.robocode.MostlyHarmless 010 | 6.0 | 7.8% | 0 |
| m3thos.Eva00 1.1 | 6.5 | 7.4% | 0 |
| qualidafial.MajorDick 1.0.1 | 8.0 | 5.4% | 0 |
| SHAM.WOW 1.4 | 9.0 | 2.9% | 0 |
| zyx.nano.BacillusComma 1.0 | 10.0 | 2.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 3 | 68.6 | 84.8 | 6 / 35 | 5143 |
| 2 | 3 | 67.8 | 81.9 | 5 / 35 | 5269 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| stelo.NeuroVortex 1.4 | 18 | 33% |
| aaa.r.ScalarR 0.005g.047 | 18 | 22% |
| shrub.Vapour v159 | 1 | 100% |

Hadur died in 59 of 70 rounds, at a mean tick of 1431. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 33 | 56% | 39 |
| stelo.NeuroVortex 1.4 | 23 | 39% | 28 |
| shrub.Vapour v159 | 1 | 2% | 1 |
| com.spp.robocode.MostlyHarmless 010 | 1 | 2% | 1 |
| jwst.DAD.DarkAndDarker 1.1 | 1 | 2% | 1 |

Posture (Hadur's M records, 70 rounds): 60176 melee ticks, 50641 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 83 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 83 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 16524 sent, 14780 reached their opponent, 2183 virtual hits (14.8% of those reached).

## Melee bench: S09

hadur117.Hadur 3.27.1whe against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3290228. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 21 over 2 battles (10.5 per battle, most in one battle 11). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 62.3 | 72.7 | 5 / 70 | 3.46 | 14.2% | 7465 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 17.6% | 32 |
| positive.Portia 1.26e | 3.0 | 13.7% | 10 |
| hadur117.Hadur 3.27.1whe | 3.0 | 14.2% | 5 |
| stelo.NeuroVortex 1.4 | 3.0 | 15.5% | 19 |
| kc.micro.Figment 1.0 | 5.0 | 10.0% | 2 |
| yagami.Tidus 0.11 | 6.0 | 8.0% | 0 |
| pedersen.Grishnakh 1.0 | 7.0 | 6.7% | 1 |
| mc2.enemy.Original 0.9 | 8.0 | 6.3% | 1 |
| dft.Calliope 5.6 | 9.0 | 5.6% | 0 |
| robar.nano.Assertive_Melee 0.2 | 10.0 | 2.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 3 | 63.3 | 73.7 | 3 / 35 | 3985 |
| 2 | 3 | 61.4 | 71.7 | 2 / 35 | 3480 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| stelo.NeuroVortex 1.4 | 8 | 25% |
| aaa.r.ScalarR 0.005g.047 | 7 | 0% |
| positive.Portia 1.26e | 6 | 33% |
| kc.micro.Figment 1.0 | 1 | 0% |
| mc2.enemy.Original 0.9 | 1 | 100% |

Hadur died in 65 of 70 rounds, at a mean tick of 913. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 21 | 32% | 21 |
| stelo.NeuroVortex 1.4 | 16 | 25% | 18 |
| positive.Portia 1.26e | 14 | 22% | 16 |
| mc2.enemy.Original 0.9 | 5 | 8% | 6 |
| kc.micro.Figment 1.0 | 5 | 8% | 5 |
| pedersen.Grishnakh 1.0 | 2 | 3% | 2 |
| yagami.Tidus 0.11 | 2 | 3% | 2 |

Posture (Hadur's M records, 70 rounds): 50204 melee ticks, 24016 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 47 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 47 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 15622 sent, 14001 reached their opponent, 1960 virtual hits (14.0% of those reached).

## Melee bench: S10

hadur117.Hadur 3.27.1whe against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2640419. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 34 over 2 battles (17.0 per battle, most in one battle 21). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 65.2 | 79.7 | 7 / 70 | 2.83 | 15.5% | 8753 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 18.4% | 33 |
| stelo.NeuroVortex 1.4 | 2.0 | 17.5% | 28 |
| hadur117.Hadur 3.27.1whe | 3.0 | 15.5% | 7 |
| DTF.Kludgy 1.2b | 4.0 | 11.1% | 1 |
| ejb.Polaris 1.0.1 | 5.5 | 9.8% | 0 |
| ne.Chimera 1.2 | 5.5 | 9.5% | 1 |
| vStar.RAFzilla 2.15 | 7.5 | 6.2% | 0 |
| tvv.micro.Antares 1.1.1 | 7.5 | 6.1% | 0 |
| kurios.DOSexe .9b | 9.0 | 4.1% | 0 |
| donjezza.Muncho 1.0 | 10.0 | 1.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 3 | 65.8 | 81.9 | 5 / 35 | 4351 |
| 2 | 3 | 64.5 | 77.5 | 2 / 35 | 4402 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 17 | 6% |
| stelo.NeuroVortex 1.4 | 17 | 24% |
| DTF.Kludgy 1.2b | 2 | 50% |
| ejb.Polaris 1.0.1 | 1 | 100% |

Hadur died in 63 of 70 rounds, at a mean tick of 1269. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 24 | 38% | 26 |
| stelo.NeuroVortex 1.4 | 23 | 37% | 26 |
| DTF.Kludgy 1.2b | 7 | 11% | 8 |
| ne.Chimera 1.2 | 5 | 8% | 5 |
| ejb.Polaris 1.0.1 | 3 | 5% | 4 |
| kurios.DOSexe .9b | 1 | 2% | 1 |

Posture (Hadur's M records, 70 rounds): 52353 melee ticks, 43296 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 80 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 80 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 1.

Targeting waves (70 rounds): 16180 sent, 14462 reached their opponent, 2047 virtual hits (14.2% of those reached).

## Melee bench: S11

hadur117.Hadur 3.27.1whe against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2559101. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 33 over 2 battles (16.5 per battle, most in one battle 17). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 62.4 | 73.5 | 8 / 70 | 3.39 | 14.4% | 7388 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 16.4% | 29 |
| stelo.NeuroVortex 1.4 | 2.0 | 15.4% | 22 |
| hadur117.Hadur 3.27.1whe | 3.0 | 14.4% | 8 |
| rz.Aleph 0.34 | 4.0 | 13.1% | 7 |
| cx.mini.Nimrod 0.55 | 5.0 | 9.9% | 2 |
| djc.DynaBot 0.1.1 | 6.0 | 9.4% | 1 |
| rdt199.Warlord 0.73 | 7.5 | 6.8% | 0 |
| br2.MobyDickBot 1.6 | 7.5 | 7.0% | 1 |
| jeremyreeder.Vincent 2011.12.09 | 9.0 | 4.2% | 0 |
| stelo.MirrorNano 1.3 | 10.0 | 3.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 3 | 62.9 | 74.6 | 4 / 35 | 3791 |
| 2 | 3 | 61.9 | 72.4 | 4 / 35 | 3597 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 15 | 13% |
| rz.Aleph 0.34 | 6 | 33% |
| stelo.NeuroVortex 1.4 | 5 | 20% |
| cx.mini.Nimrod 0.55 | 3 | 67% |
| rdt199.Warlord 0.73 | 1 | 100% |

Hadur died in 62 of 70 rounds, at a mean tick of 1013. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 25 | 40% | 28 |
| rz.Aleph 0.34 | 15 | 24% | 16 |
| stelo.NeuroVortex 1.4 | 9 | 15% | 11 |
| rdt199.Warlord 0.73 | 8 | 13% | 9 |
| cx.mini.Nimrod 0.55 | 4 | 6% | 4 |
| br2.MobyDickBot 1.6 | 1 | 2% | 1 |

Posture (Hadur's M records, 70 rounds): 47683 melee ticks, 24943 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 62 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 41 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 15218 sent, 13481 reached their opponent, 1758 virtual hits (13.0% of those reached).

## Melee bench: S12

hadur117.Hadur 3.27.1whe against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2585135. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 50 over 2 battles (25.0 per battle, most in one battle 26). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 65.9 | 82.1 | 18 / 70 | 2.61 | 16.4% | 7883 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1whe | 2.0 | 16.4% | 18 |
| aaa.r.ScalarR 0.005g.047 | 2.0 | 16.4% | 20 |
| stelo.NeuroVortex 1.4 | 2.0 | 16.6% | 29 |
| bts.wiki.RipCurl 0.9b | 4.0 | 11.1% | 2 |
| darkcanuck.Leon 1.01 | 5.0 | 10.5% | 1 |
| brainfade.melee.Genghis 0.36 | 6.0 | 8.0% | 0 |
| jrm.Test0 1.0 | 7.0 | 7.8% | 0 |
| cs.sheldor.Talon 1.1 | 8.0 | 6.2% | 0 |
| jp.Perpy 16.0 | 9.5 | 4.0% | 0 |
| jaybot.bots.Oddball 4.0 | 9.5 | 3.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 66.3 | 83.8 | 10 / 35 | 3901 |
| 2 | 3 | 65.4 | 80.3 | 8 / 35 | 3982 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 18 | 33% |
| stelo.NeuroVortex 1.4 | 13 | 31% |
| bts.wiki.RipCurl 0.9b | 5 | 60% |
| darkcanuck.Leon 1.01 | 3 | 100% |
| jrm.Test0 1.0 | 1 | 100% |
| cs.sheldor.Talon 1.1 | 1 | 100% |

Hadur died in 52 of 70 rounds, at a mean tick of 1172. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 22 | 42% | 28 |
| stelo.NeuroVortex 1.4 | 14 | 27% | 17 |
| darkcanuck.Leon 1.01 | 5 | 10% | 10 |
| brainfade.melee.Genghis 0.36 | 4 | 8% | 4 |
| bts.wiki.RipCurl 0.9b | 3 | 6% | 5 |
| jrm.Test0 1.0 | 3 | 6% | 5 |
| cs.sheldor.Talon 1.1 | 1 | 2% | 1 |

Posture (Hadur's M records, 70 rounds): 46795 melee ticks, 47673 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 57 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 57 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 14365 sent, 12669 reached their opponent, 1937 virtual hits (15.3% of those reached).

