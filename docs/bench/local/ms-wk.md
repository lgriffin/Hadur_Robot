# Bench suite: ms12.txt

## Melee bench: S01

hadur117.Hadur 3.27.1wk against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2565039. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 35 over 2 battles (17.5 per battle, most in one battle 18). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 64.6 | 73.2 | 6 / 70 | 3.41 | 14.8% | 9472 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| stelo.NeuroVortex 1.4 | 1.5 | 18.0% | 30 |
| aaa.r.ScalarR 0.005g.047 | 1.5 | 18.3% | 24 |
| voidious.Diamond 1.8.28 | 3.5 | 15.2% | 11 |
| hadur117.Hadur 3.27.1wk | 3.5 | 14.8% | 6 |
| lorneswork.Predator 1.0 | 5.5 | 8.9% | 0 |
| sgp.JollyNinja 3.53 | 5.5 | 9.3% | 0 |
| mz.MicroGodMelee 1 | 7.0 | 5.5% | 0 |
| kawigi.sbf.FloodSonnet 0.9 | 8.0 | 4.3% | 0 |
| skm.butterfly 1.0 | 9.0 | 3.5% | 0 |
| mym.EdgeStalker 1.0 | 10.0 | 2.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 4 | 64.0 | 71.4 | 3 / 35 | 4452 |
| 2 | 3 | 65.3 | 74.9 | 3 / 35 | 5020 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 7 | 29% |
| stelo.NeuroVortex 1.4 | 6 | 67% |
| voidious.Diamond 1.8.28 | 2 | 0% |

Hadur died in 64 of 70 rounds, at a mean tick of 944. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 26 | 41% | 30 |
| stelo.NeuroVortex 1.4 | 19 | 30% | 21 |
| voidious.Diamond 1.8.28 | 16 | 25% | 16 |
| lorneswork.Predator 1.0 | 3 | 5% | 3 |

Posture (Hadur's M records, 70 rounds): 50568 melee ticks, 19053 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 63 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 63 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 14665 sent, 12763 reached their opponent, 2033 virtual hits (15.9% of those reached).

## Melee bench: S02

hadur117.Hadur 3.27.1wk against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2622938. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 53 over 2 battles (26.5 per battle, most in one battle 38). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 64.9 | 74.4 | 15 / 70 | 3.30 | 15.7% | 9256 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 18.2% | 28 |
| stelo.NeuroVortex 1.4 | 2.0 | 17.1% | 24 |
| hadur117.Hadur 3.27.1wk | 3.0 | 15.7% | 15 |
| pulsar.PulsarMax 0.8.9 | 4.0 | 10.0% | 0 |
| lrem.micro.SpikeSoldier 0.4 | 5.0 | 8.9% | 0 |
| com.cohesiva.robocode.ManOwaR 1.0 | 6.0 | 8.6% | 1 |
| sch.Simone 0.3d | 8.0 | 6.3% | 1 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 8.0 | 6.7% | 0 |
| Noran.BitchingElk 0.054 | 8.0 | 6.8% | 1 |
| stelo.PatternRobot 1.0 | 10.0 | 1.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 3 | 67.4 | 80.3 | 9 / 35 | 5171 |
| 2 | 3 | 62.3 | 68.6 | 6 / 35 | 4085 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 13 | 15% |
| stelo.NeuroVortex 1.4 | 11 | 45% |
| lrem.micro.SpikeSoldier 0.4 | 3 | 100% |
| com.cohesiva.robocode.ManOwaR 1.0 | 2 | 100% |
| sch.Simone 0.3d | 1 | 100% |
| Noran.BitchingElk 0.054 | 1 | 100% |
| pulsar.PulsarMax 0.8.9 | 1 | 100% |

Hadur died in 56 of 70 rounds, at a mean tick of 1131. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| stelo.NeuroVortex 1.4 | 23 | 41% | 28 |
| aaa.r.ScalarR 0.005g.047 | 20 | 36% | 22 |
| lrem.micro.SpikeSoldier 0.4 | 5 | 9% | 5 |
| pulsar.PulsarMax 0.8.9 | 3 | 5% | 6 |
| com.cohesiva.robocode.ManOwaR 1.0 | 2 | 4% | 4 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 2 | 4% | 2 |
| Noran.BitchingElk 0.054 | 1 | 2% | 3 |

Posture (Hadur's M records, 70 rounds): 53174 melee ticks, 32976 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 63 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 63 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 17706 sent, 16095 reached their opponent, 2511 virtual hits (15.6% of those reached).

## Melee bench: S03

hadur117.Hadur 3.27.1wk against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3200671. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 30 over 2 battles (15.0 per battle, most in one battle 17). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.8 | 83.2 | 10 / 70 | 2.51 | 16.7% | 10482 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| stelo.NeuroVortex 1.4 | 1.5 | 18.5% | 30 |
| aaa.r.ScalarR 0.005g.047 | 1.5 | 18.9% | 30 |
| hadur117.Hadur 3.27.1wk | 3.0 | 16.7% | 10 |
| radnor.DoctorBob 1.42 | 4.0 | 11.5% | 0 |
| adt.Ar1 2.1 | 5.5 | 7.7% | 0 |
| oa.weak.FlyMk1 0.1 | 5.5 | 7.0% | 0 |
| bwbaugh.nano.Tirunculus 0.0.0a | 7.5 | 5.7% | 0 |
| urdos.URDOS 1.3 | 7.5 | 5.9% | 0 |
| de.simpleworks.robocode.bots.swiBot 1.0 | 9.5 | 4.2% | 0 |
| ghent.ArthurPanzergon 1.0.0 | 9.5 | 4.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 3 | 68.0 | 87.3 | 8 / 35 | 5444 |
| 2 | 3 | 65.6 | 79.0 | 2 / 35 | 5038 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 26 | 27% |
| stelo.NeuroVortex 1.4 | 15 | 20% |

Hadur died in 60 of 70 rounds, at a mean tick of 1946. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 34 | 57% | 40 |
| stelo.NeuroVortex 1.4 | 21 | 35% | 25 |
| radnor.DoctorBob 1.42 | 3 | 5% | 3 |
| urdos.URDOS 1.3 | 1 | 2% | 1 |
| bwbaugh.nano.Tirunculus 0.0.0a | 1 | 2% | 1 |

Posture (Hadur's M records, 70 rounds): 52265 melee ticks, 88864 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 59 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 59 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 13353 sent, 11576 reached their opponent, 2003 virtual hits (17.3% of those reached).

## Melee bench: S04

hadur117.Hadur 3.27.1wk against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2737622. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 67 over 2 battles (33.5 per battle, most in one battle 38). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 65.7 | 70.8 | 4 / 70 | 3.63 | 15.2% | 10659 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| stelo.NeuroVortex 1.4 | 1.0 | 19.1% | 28 |
| aaa.r.ScalarR 0.005g.047 (2) | 2.5 | 17.7% | 20 |
| aaa.r.ScalarR 0.005g.047 (1) | 2.5 | 17.7% | 19 |
| hadur117.Hadur 3.27.1wk | 4.0 | 15.2% | 4 |
| TNT.TNT 0.99.1 | 5.0 | 9.1% | 0 |
| css.Delitioner 0.11 | 6.0 | 6.0% | 0 |
| tj.zombie1n 1.0.1 | 7.5 | 4.4% | 0 |
| rampancy.Durandal 2.1d | 7.5 | 4.9% | 0 |
| spin.Bugstard 0.012b | 9.0 | 3.6% | 0 |
| sp.Nanos.Ember 1.1 | 10.0 | 2.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 4 | 66.2 | 72.1 | 3 / 35 | 5489 |
| 2 | 4 | 65.1 | 69.5 | 1 / 35 | 5170 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 (1) | 4 | 50% |
| stelo.NeuroVortex 1.4 | 3 | 33% |
| aaa.r.ScalarR 0.005g.047 (2) | 2 | 50% |

Hadur died in 66 of 70 rounds, at a mean tick of 911. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| stelo.NeuroVortex 1.4 | 30 | 45% | 31 |
| aaa.r.ScalarR 0.005g.047 (1) | 19 | 29% | 21 |
| aaa.r.ScalarR 0.005g.047 (2) | 16 | 24% | 17 |
| rampancy.Durandal 2.1d | 1 | 2% | 1 |

Posture (Hadur's M records, 70 rounds): 55354 melee ticks, 12996 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 64 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 64 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 16691 sent, 14885 reached their opponent, 2075 virtual hits (13.9% of those reached).

## Melee bench: S05

hadur117.Hadur 3.27.1wk against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2749046. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 43 over 2 battles (21.5 per battle, most in one battle 24). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 62.0 | 69.7 | 8 / 70 | 3.73 | 13.8% | 7710 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 17.1% | 25 |
| stelo.NeuroVortex 1.4 | 2.0 | 15.7% | 17 |
| justin.DemonicRage 3.4 | 3.0 | 14.8% | 13 |
| hadur117.Hadur 3.27.1wk | 4.0 | 13.8% | 8 |
| wompi.Numbat 2.1 | 5.0 | 11.2% | 4 |
| axeBots.HataMoto 3.09 | 6.0 | 9.4% | 3 |
| ms.Ares 0.19 | 7.0 | 7.4% | 0 |
| supersample.SuperBoxBot 1.0 | 8.0 | 4.2% | 0 |
| davidalves.net.DuelistMicroMelee 1.4 | 9.5 | 3.1% | 0 |
| Queens_teamrobot.UltraRazor 1.0 | 9.5 | 3.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 4 | 62.3 | 70.8 | 2 / 35 | 3991 |
| 2 | 4 | 61.7 | 68.6 | 6 / 35 | 3719 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 9 | 33% |
| justin.DemonicRage 3.4 | 5 | 40% |
| stelo.NeuroVortex 1.4 | 5 | 40% |
| wompi.Numbat 2.1 | 1 | 100% |

Hadur died in 62 of 70 rounds, at a mean tick of 831. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 22 | 35% | 25 |
| stelo.NeuroVortex 1.4 | 10 | 16% | 12 |
| wompi.Numbat 2.1 | 10 | 16% | 11 |
| justin.DemonicRage 3.4 | 9 | 15% | 11 |
| axeBots.HataMoto 3.09 | 7 | 11% | 7 |
| ms.Ares 0.19 | 3 | 5% | 3 |
| davidalves.net.DuelistMicroMelee 1.4 | 1 | 2% | 1 |

Posture (Hadur's M records, 70 rounds): 45196 melee ticks, 21603 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 81 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 72 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 14520 sent, 12704 reached their opponent, 1876 virtual hits (14.8% of those reached).

## Melee bench: S06

hadur117.Hadur 3.27.1wk against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3537538. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 30 over 2 battles (15.0 per battle, most in one battle 17). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.2 | 77.5 | 12 / 70 | 3.03 | 16.0% | 9322 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 19.0% | 33 |
| stelo.NeuroVortex 1.4 | 2.0 | 17.3% | 25 |
| hadur117.Hadur 3.27.1wk | 3.0 | 16.0% | 12 |
| origin.SleepSiphon 1.7b | 4.0 | 12.6% | 1 |
| pe.minimelee.SandboxMiniMelee 1.1 | 5.5 | 8.7% | 0 |
| mld.Wisdom 1.0 | 6.0 | 8.4% | 0 |
| gg.Wolverine 2.0 | 6.5 | 8.2% | 0 |
| DBall.NUKE 0.1 | 8.0 | 4.4% | 0 |
| spinnercat.Omen 1.0 | 9.0 | 3.6% | 0 |
| sample.Fire 1.0 | 10.0 | 1.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 3 | 66.4 | 78.1 | 4 / 35 | 4766 |
| 2 | 3 | 66.0 | 76.8 | 8 / 35 | 4556 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 17 | 29% |
| stelo.NeuroVortex 1.4 | 5 | 60% |
| origin.SleepSiphon 1.7b | 5 | 80% |

Hadur died in 59 of 70 rounds, at a mean tick of 1201. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 37 | 63% | 41 |
| stelo.NeuroVortex 1.4 | 10 | 17% | 13 |
| origin.SleepSiphon 1.7b | 7 | 12% | 12 |
| mld.Wisdom 1.0 | 2 | 3% | 2 |
| pe.minimelee.SandboxMiniMelee 1.1 | 2 | 3% | 2 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 70 rounds): 52627 melee ticks, 36765 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 90 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 90 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 14276 sent, 12575 reached their opponent, 2233 virtual hits (17.8% of those reached).

## Melee bench: S07

hadur117.Hadur 3.27.1wk against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3033784. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 35 over 2 battles (17.5 per battle, most in one battle 23). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.4 | 74.3 | 6 / 70 | 3.31 | 15.6% | 10212 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| stelo.NeuroVortex 1.4 | 1.0 | 19.4% | 35 |
| aaa.r.ScalarR 0.005g.047 | 2.0 | 18.0% | 27 |
| hadur117.Hadur 3.27.1wk | 3.0 | 15.6% | 6 |
| rsalesc.melee.Monk 0.3.6c | 4.0 | 12.3% | 1 |
| rtk.Tachikoma 1.0 | 5.0 | 11.8% | 0 |
| franzor.Lizt 1.3.1 | 6.0 | 8.2% | 1 |
| lrem.micro.MoggFanatic 0.2 | 7.5 | 6.0% | 0 |
| exauge.GateKeeper 1.1.121g | 7.5 | 5.6% | 0 |
| skm.PateranBotlock2 1.0 | 9.0 | 2.4% | 0 |
| sample.Target 1.0 | 10.0 | 0.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 3 | 66.2 | 74.0 | 4 / 35 | 4961 |
| 2 | 3 | 66.7 | 74.6 | 2 / 35 | 5251 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| stelo.NeuroVortex 1.4 | 17 | 12% |
| aaa.r.ScalarR 0.005g.047 | 6 | 33% |
| franzor.Lizt 1.3.1 | 1 | 100% |
| rtk.Tachikoma 1.0 | 1 | 100% |

Hadur died in 64 of 70 rounds, at a mean tick of 1141. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| stelo.NeuroVortex 1.4 | 31 | 48% | 33 |
| aaa.r.ScalarR 0.005g.047 | 17 | 27% | 19 |
| rsalesc.melee.Monk 0.3.6c | 8 | 13% | 8 |
| rtk.Tachikoma 1.0 | 7 | 11% | 9 |
| exauge.GateKeeper 1.1.121g | 1 | 2% | 1 |

Posture (Hadur's M records, 70 rounds): 50783 melee ticks, 35450 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 86 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 86 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 15716 sent, 13942 reached their opponent, 2136 virtual hits (15.3% of those reached).

## Melee bench: S08

hadur117.Hadur 3.27.1wk against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3180759. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 36 over 2 battles (18.0 per battle, most in one battle 23). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.0 | 84.9 | 12 / 70 | 2.36 | 17.3% | 10015 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 19.4% | 35 |
| stelo.NeuroVortex 1.4 | 2.0 | 17.7% | 23 |
| hadur117.Hadur 3.27.1wk | 3.0 | 17.3% | 12 |
| shrub.Vapour v159 | 4.0 | 10.0% | 0 |
| com.spp.robocode.MostlyHarmless 010 | 5.0 | 8.7% | 0 |
| jwst.DAD.DarkAndDarker 1.1 | 6.5 | 7.9% | 0 |
| m3thos.Eva00 1.1 | 6.5 | 7.9% | 0 |
| qualidafial.MajorDick 1.0.1 | 8.0 | 5.5% | 0 |
| zyx.nano.BacillusComma 1.0 | 9.0 | 2.9% | 0 |
| SHAM.WOW 1.4 | 10.0 | 2.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 3 | 68.4 | 86.3 | 8 / 35 | 5107 |
| 2 | 3 | 67.5 | 83.5 | 4 / 35 | 4908 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 27 | 26% |
| stelo.NeuroVortex 1.4 | 16 | 25% |
| com.spp.robocode.MostlyHarmless 010 | 1 | 100% |

Hadur died in 58 of 70 rounds, at a mean tick of 1626. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 34 | 59% | 41 |
| stelo.NeuroVortex 1.4 | 22 | 38% | 25 |
| com.spp.robocode.MostlyHarmless 010 | 1 | 2% | 3 |
| m3thos.Eva00 1.1 | 1 | 2% | 1 |

Posture (Hadur's M records, 70 rounds): 56246 melee ticks, 64516 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 75 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 75 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 1.

Targeting waves (70 rounds): 16090 sent, 14348 reached their opponent, 2064 virtual hits (14.4% of those reached).

## Melee bench: S09

hadur117.Hadur 3.27.1wk against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3001818. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 19 over 2 battles (9.5 per battle, most in one battle 10). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 63.4 | 73.3 | 7 / 70 | 3.40 | 14.7% | 8215 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| stelo.NeuroVortex 1.4 | 1.5 | 17.6% | 32 |
| aaa.r.ScalarR 0.005g.047 | 1.5 | 16.9% | 22 |
| hadur117.Hadur 3.27.1wk | 3.0 | 14.7% | 7 |
| positive.Portia 1.26e | 4.0 | 12.4% | 6 |
| kc.micro.Figment 1.0 | 5.0 | 10.5% | 2 |
| mc2.enemy.Original 0.9 | 6.0 | 7.2% | 1 |
| yagami.Tidus 0.11 | 7.0 | 7.2% | 0 |
| dft.Calliope 5.6 | 8.0 | 5.6% | 0 |
| pedersen.Grishnakh 1.0 | 9.0 | 5.4% | 0 |
| robar.nano.Assertive_Melee 0.2 | 10.0 | 2.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 3 | 63.7 | 73.3 | 6 / 35 | 4076 |
| 2 | 3 | 63.1 | 73.3 | 1 / 35 | 4139 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| stelo.NeuroVortex 1.4 | 12 | 0% |
| aaa.r.ScalarR 0.005g.047 | 10 | 20% |
| kc.micro.Figment 1.0 | 5 | 100% |
| positive.Portia 1.26e | 2 | 0% |

Hadur died in 63 of 70 rounds, at a mean tick of 1048. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| stelo.NeuroVortex 1.4 | 24 | 38% | 24 |
| aaa.r.ScalarR 0.005g.047 | 21 | 33% | 24 |
| positive.Portia 1.26e | 9 | 14% | 9 |
| mc2.enemy.Original 0.9 | 6 | 10% | 6 |
| yagami.Tidus 0.11 | 2 | 3% | 2 |
| kc.micro.Figment 1.0 | 1 | 2% | 5 |

Posture (Hadur's M records, 69 rounds): 47341 melee ticks, 27510 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 72 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (69 rounds): longest scan gap while four or more were alive 72 ticks (69 rounds over 8); rounds whose longest gap at any count was over 8: 69; robots dropped as dead without a death event: 0.

Targeting waves (69 rounds): 14868 sent, 13189 reached their opponent, 1804 virtual hits (13.7% of those reached).

## Melee bench: S10

hadur117.Hadur 3.27.1wk against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3430402. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 25 over 2 battles (12.5 per battle, most in one battle 16). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.7 | 81.0 | 16 / 70 | 2.71 | 16.4% | 9501 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| stelo.NeuroVortex 1.4 | 1.0 | 18.6% | 35 |
| aaa.r.ScalarR 0.005g.047 | 2.0 | 17.5% | 20 |
| hadur117.Hadur 3.27.1wk | 3.0 | 16.4% | 16 |
| ne.Chimera 1.2 | 4.0 | 10.9% | 0 |
| ejb.Polaris 1.0.1 | 5.5 | 9.5% | 0 |
| DTF.Kludgy 1.2b | 5.5 | 9.6% | 0 |
| tvv.micro.Antares 1.1.1 | 7.0 | 6.3% | 0 |
| vStar.RAFzilla 2.15 | 8.0 | 5.8% | 0 |
| kurios.DOSexe .9b | 9.0 | 3.4% | 0 |
| donjezza.Muncho 1.0 | 10.0 | 2.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 3 | 67.0 | 81.9 | 8 / 35 | 4861 |
| 2 | 3 | 66.3 | 80.0 | 8 / 35 | 4640 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 19 | 42% |
| stelo.NeuroVortex 1.4 | 15 | 53% |

Hadur died in 55 of 70 rounds, at a mean tick of 1058. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 27 | 49% | 35 |
| stelo.NeuroVortex 1.4 | 19 | 35% | 27 |
| ne.Chimera 1.2 | 3 | 5% | 3 |
| DTF.Kludgy 1.2b | 3 | 5% | 3 |
| ejb.Polaris 1.0.1 | 2 | 4% | 2 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 70 rounds): 51727 melee ticks, 41806 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 56 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 56 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 15934 sent, 14266 reached their opponent, 2050 virtual hits (14.4% of those reached).

## Melee bench: S11

hadur117.Hadur 3.27.1wk against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3544670. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 26 over 2 battles (13.0 per battle, most in one battle 13). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 62.3 | 72.2 | 9 / 70 | 3.50 | 14.2% | 7410 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 17.3% | 33 |
| stelo.NeuroVortex 1.4 | 2.0 | 15.0% | 19 |
| hadur117.Hadur 3.27.1wk | 3.5 | 14.2% | 9 |
| rz.Aleph 0.34 | 3.5 | 13.9% | 7 |
| cx.mini.Nimrod 0.55 | 5.0 | 10.4% | 3 |
| djc.DynaBot 0.1.1 | 6.0 | 8.4% | 0 |
| br2.MobyDickBot 1.6 | 7.5 | 6.6% | 0 |
| rdt199.Warlord 0.73 | 7.5 | 7.3% | 0 |
| stelo.MirrorNano 1.3 | 9.5 | 3.4% | 0 |
| jeremyreeder.Vincent 2011.12.09 | 9.5 | 3.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 3 | 62.3 | 73.0 | 5 / 35 | 3566 |
| 2 | 4 | 62.3 | 71.4 | 4 / 35 | 3844 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 10 | 10% |
| rz.Aleph 0.34 | 6 | 67% |
| cx.mini.Nimrod 0.55 | 3 | 67% |
| stelo.NeuroVortex 1.4 | 3 | 0% |
| djc.DynaBot 0.1.1 | 1 | 100% |
| br2.MobyDickBot 1.6 | 1 | 100% |

Hadur died in 62 of 70 rounds, at a mean tick of 804. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rz.Aleph 0.34 | 19 | 31% | 23 |
| aaa.r.ScalarR 0.005g.047 | 19 | 31% | 19 |
| stelo.NeuroVortex 1.4 | 14 | 23% | 14 |
| cx.mini.Nimrod 0.55 | 6 | 10% | 8 |
| rdt199.Warlord 0.73 | 2 | 3% | 2 |
| djc.DynaBot 0.1.1 | 1 | 2% | 2 |
| br2.MobyDickBot 1.6 | 0 | 0% | 2 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 70 rounds): 47923 melee ticks, 11053 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 69 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 56 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 15294 sent, 13563 reached their opponent, 1775 virtual hits (13.1% of those reached).

## Melee bench: S12

hadur117.Hadur 3.27.1wk against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3751639. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 21 over 2 battles (10.5 per battle, most in one battle 14). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 63.6 | 74.1 | 11 / 70 | 3.33 | 15.0% | 8074 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| stelo.NeuroVortex 1.4 | 1.0 | 17.7% | 32 |
| aaa.r.ScalarR 0.005g.047 | 2.0 | 16.9% | 27 |
| hadur117.Hadur 3.27.1wk | 3.0 | 15.0% | 11 |
| bts.wiki.RipCurl 0.9b | 4.0 | 10.6% | 1 |
| darkcanuck.Leon 1.01 | 5.0 | 10.2% | 0 |
| brainfade.melee.Genghis 0.36 | 6.0 | 8.8% | 0 |
| jrm.Test0 1.0 | 7.5 | 6.8% | 0 |
| cs.sheldor.Talon 1.1 | 8.0 | 5.7% | 0 |
| jaybot.bots.Oddball 4.0 | 9.0 | 4.2% | 0 |
| jp.Perpy 16.0 | 9.5 | 4.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 3 | 62.8 | 73.0 | 6 / 35 | 3912 |
| 2 | 3 | 64.4 | 75.2 | 5 / 35 | 4162 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| stelo.NeuroVortex 1.4 | 17 | 41% |
| aaa.r.ScalarR 0.005g.047 | 11 | 36% |
| bts.wiki.RipCurl 0.9b | 1 | 0% |

Hadur died in 59 of 70 rounds, at a mean tick of 1025. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 23 | 39% | 27 |
| stelo.NeuroVortex 1.4 | 16 | 27% | 23 |
| jrm.Test0 1.0 | 6 | 10% | 6 |
| bts.wiki.RipCurl 0.9b | 6 | 10% | 6 |
| brainfade.melee.Genghis 0.36 | 3 | 5% | 3 |
| darkcanuck.Leon 1.01 | 3 | 5% | 3 |
| jp.Perpy 16.0 | 1 | 2% | 1 |
| jaybot.bots.Oddball 4.0 | 1 | 2% | 1 |

Posture (Hadur's M records, 70 rounds): 45101 melee ticks, 31069 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 63 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 63 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 14306 sent, 12459 reached their opponent, 1899 virtual hits (15.2% of those reached).

