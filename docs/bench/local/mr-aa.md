# Bench suite: mb12.txt

## Melee bench: F01

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3073823. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 43 over 2 battles (21.5 per battle, most in one battle 23). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.9 | 92.7 | 39 / 70 | 1.66 | 20.1% | 12484 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 20.1% | 39 |
| voidious.Diamond 1.8.28 | 2.0 | 18.1% | 29 |
| simonton.nano.WeekendObsession_Melee 1.0 | 3.5 | 11.8% | 0 |
| sgp.JollyNinja 3.53 | 3.5 | 11.9% | 3 |
| lorneswork.Predator 1.0 | 5.5 | 9.2% | 0 |
| mz.MicroGodMelee 1 | 5.5 | 8.8% | 0 |
| adt.Ar2 1.0 | 7.0 | 7.1% | 0 |
| skm.butterfly 1.0 | 8.5 | 4.9% | 0 |
| kawigi.sbf.FloodSonnet 0.9 | 8.5 | 5.4% | 0 |
| mym.EdgeStalker 1.0 | 10.0 | 2.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.9 | 93.7 | 21 / 35 | 6062 |
| 2 | 1 | 70.8 | 91.7 | 18 / 35 | 6422 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| voidious.Diamond 1.8.28 | 38 | 55% |
| sgp.JollyNinja 3.53 | 12 | 83% |
| simonton.nano.WeekendObsession_Melee 1.0 | 3 | 100% |
| mz.MicroGodMelee 1 | 3 | 100% |
| lorneswork.Predator 1.0 | 2 | 100% |

Hadur died in 32 of 70 rounds, at a mean tick of 1394. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| voidious.Diamond 1.8.28 | 21 | 66% | 46 |
| sgp.JollyNinja 3.53 | 5 | 16% | 12 |
| simonton.nano.WeekendObsession_Melee 1.0 | 4 | 13% | 5 |
| skm.butterfly 1.0 | 1 | 3% | 1 |
| lorneswork.Predator 1.0 | 0 | 0% | 2 |
| mz.MicroGodMelee 1 | 0 | 0% | 2 |
| adt.Ar2 1.0 | 0 | 0% | 1 |
| kawigi.sbf.FloodSonnet 0.9 | 0 | 0% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 70 rounds): 47089 melee ticks, 79446 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 47 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 47 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 14626 sent, 12947 reached their opponent, 2474 virtual hits (19.1% of those reached).

## Melee bench: F02

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2704269. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 51 over 2 battles (25.5 per battle, most in one battle 28). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.6 | 93.5 | 52 / 70 | 1.59 | 22.0% | 13658 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 22.0% | 52 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 2.5 | 13.4% | 5 |
| pulsar.PulsarMax 0.8.9 | 2.5 | 13.6% | 9 |
| lrem.micro.SpikeSoldier 0.4 | 4.0 | 10.1% | 0 |
| com.cohesiva.robocode.ManOwaR 1.0 | 5.0 | 9.9% | 1 |
| fnc.bandit.Bandit 5.2.0 | 7.0 | 7.7% | 0 |
| Noran.BitchingElk 0.054 | 7.0 | 7.7% | 0 |
| sch.Simone 0.3d | 7.0 | 7.4% | 2 |
| stelo.PatternRobot 1.0 | 9.5 | 4.1% | 0 |
| fullsail.SweetTea 1.1 | 9.5 | 4.1% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.5 | 93.7 | 26 / 35 | 6750 |
| 2 | 1 | 72.8 | 93.3 | 26 / 35 | 6908 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| pulsar.PulsarMax 0.8.9 | 23 | 74% |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 14 | 86% |
| com.cohesiva.robocode.ManOwaR 1.0 | 9 | 100% |
| Noran.BitchingElk 0.054 | 6 | 100% |
| sch.Simone 0.3d | 5 | 100% |
| lrem.micro.SpikeSoldier 0.4 | 3 | 100% |

Hadur died in 18 of 70 rounds, at a mean tick of 936. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pulsar.PulsarMax 0.8.9 | 9 | 50% | 23 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 4 | 22% | 17 |
| com.cohesiva.robocode.ManOwaR 1.0 | 2 | 11% | 13 |
| lrem.micro.SpikeSoldier 0.4 | 2 | 11% | 5 |
| sch.Simone 0.3d | 1 | 6% | 6 |
| Noran.BitchingElk 0.054 | 0 | 0% | 6 |

Posture (Hadur's M records, 70 rounds): 58129 melee ticks, 24543 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 30 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 30 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 19365 sent, 17801 reached their opponent, 3135 virtual hits (17.6% of those reached).

## Melee bench: F03

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3193983. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 41 over 2 battles (20.5 per battle, most in one battle 22). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.7 | 94.6 | 62 / 70 | 1.49 | 22.2% | 14906 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 22.2% | 62 |
| kawigi.nano.Lib 1.0 | 2.5 | 13.1% | 0 |
| radnor.DoctorBob 1.42 | 2.5 | 13.7% | 5 |
| vuen.Cake 2.51 | 4.0 | 11.8% | 3 |
| adt.Ar1 2.1 | 6.0 | 7.7% | 0 |
| oa.weak.FlyMk1 0.1 | 6.0 | 7.4% | 0 |
| urdos.URDOS 1.3 | 6.0 | 7.7% | 0 |
| ghent.ArthurPanzergon 1.0.0 | 8.0 | 6.1% | 0 |
| bwbaugh.nano.Tirunculus 0.0.0a | 9.5 | 5.1% | 0 |
| de.simpleworks.robocode.bots.swiBot 1.0 | 9.5 | 5.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.5 | 94.3 | 31 / 35 | 7505 |
| 2 | 1 | 72.8 | 94.9 | 31 / 35 | 7401 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| radnor.DoctorBob 1.42 | 25 | 100% |
| vuen.Cake 2.51 | 18 | 89% |
| kawigi.nano.Lib 1.0 | 16 | 100% |
| oa.weak.FlyMk1 0.1 | 3 | 100% |
| de.simpleworks.robocode.bots.swiBot 1.0 | 2 | 100% |

Hadur died in 9 of 70 rounds, at a mean tick of 595. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| vuen.Cake 2.51 | 3 | 33% | 17 |
| bwbaugh.nano.Tirunculus 0.0.0a | 3 | 33% | 4 |
| radnor.DoctorBob 1.42 | 2 | 22% | 19 |
| ghent.ArthurPanzergon 1.0.0 | 1 | 11% | 4 |
| kawigi.nano.Lib 1.0 | 0 | 0% | 12 |
| oa.weak.FlyMk1 0.1 | 0 | 0% | 4 |
| de.simpleworks.robocode.bots.swiBot 1.0 | 0 | 0% | 3 |
| adt.Ar1 2.1 | 0 | 0% | 2 |
| urdos.URDOS 1.3 | 0 | 0% | 1 |

Posture (Hadur's M records, 70 rounds): 39770 melee ticks, 12508 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 38 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 38 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 12024 sent, 10366 reached their opponent, 3181 virtual hits (30.7% of those reached).

## Melee bench: F04

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2912041. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 59 over 2 battles (29.5 per battle, most in one battle 35). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.2 | 87.9 | 29 / 70 | 2.09 | 19.9% | 14069 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 21.0% | 36 |
| hadur117.Hadur 3.27.1aa | 2.0 | 19.9% | 29 |
| apc.LeeroyJenkins2 1.0 | 3.0 | 13.6% | 4 |
| TNT.TNT 0.99.1 | 4.0 | 11.0% | 2 |
| josago.Jorgito 0.16 | 5.0 | 8.5% | 0 |
| css.Delitioner 0.11 | 6.0 | 7.4% | 0 |
| tj.zombie1n 1.0.1 | 7.5 | 6.0% | 0 |
| rampancy.Durandal 2.1d | 7.5 | 5.8% | 0 |
| spin.Bugstard 0.012b | 9.0 | 3.6% | 0 |
| sp.Nanos.Ember 1.1 | 10.0 | 3.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 70.6 | 86.7 | 11 / 35 | 6968 |
| 2 | 2 | 71.8 | 89.2 | 18 / 35 | 7101 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 43 | 47% |
| apc.LeeroyJenkins2 1.0 | 7 | 86% |
| TNT.TNT 0.99.1 | 4 | 50% |
| rampancy.Durandal 2.1d | 1 | 100% |

Hadur died in 42 of 70 rounds, at a mean tick of 2230. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 30 | 71% | 50 |
| apc.LeeroyJenkins2 1.0 | 5 | 12% | 11 |
| TNT.TNT 0.99.1 | 3 | 7% | 4 |
| josago.Jorgito 0.16 | 3 | 7% | 3 |
| rampancy.Durandal 2.1d | 0 | 0% | 2 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 70 rounds): 63357 melee ticks, 99364 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 57 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 57 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 18602 sent, 17000 reached their opponent, 2622 virtual hits (15.4% of those reached).

## Melee bench: F05

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3184860. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 33 over 2 battles (16.5 per battle, most in one battle 17). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.4 | 82.2 | 21 / 70 | 2.60 | 17.2% | 10191 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| cb.fire.Firestarter 2.0f | 1.0 | 18.2% | 33 |
| hadur117.Hadur 3.27.1aa | 2.0 | 17.2% | 21 |
| justin.DemonicRage 3.4 | 3.0 | 16.7% | 14 |
| wompi.Numbat 2.1 | 4.0 | 11.6% | 2 |
| axeBots.HataMoto 3.09 | 5.5 | 8.6% | 0 |
| ms.Ares 0.19 | 5.5 | 9.0% | 0 |
| supersample.SuperBoxBot 1.0 | 7.0 | 5.7% | 0 |
| davidalves.net.DuelistMicroMelee 1.4 | 8.0 | 5.0% | 0 |
| Queens_teamrobot.UltraRazor 1.0 | 9.0 | 4.1% | 0 |
| GarmBox.Oranges 1.0 | 10.0 | 3.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 67.6 | 82.5 | 9 / 35 | 5363 |
| 2 | 2 | 67.2 | 81.9 | 12 / 35 | 4828 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| cb.fire.Firestarter 2.0f | 19 | 32% |
| justin.DemonicRage 3.4 | 16 | 63% |
| wompi.Numbat 2.1 | 6 | 83% |

Hadur died in 49 of 70 rounds, at a mean tick of 1137. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| cb.fire.Firestarter 2.0f | 21 | 43% | 28 |
| justin.DemonicRage 3.4 | 17 | 35% | 27 |
| wompi.Numbat 2.1 | 5 | 10% | 7 |
| axeBots.HataMoto 3.09 | 4 | 8% | 4 |
| davidalves.net.DuelistMicroMelee 1.4 | 1 | 2% | 2 |
| supersample.SuperBoxBot 1.0 | 1 | 2% | 1 |
| ms.Ares 0.19 | 0 | 0% | 1 |

Posture (Hadur's M records, 70 rounds): 53086 melee ticks, 38999 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 32 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 32 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 15416 sent, 13647 reached their opponent, 2259 virtual hits (16.6% of those reached).

## Melee bench: F06

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2763446. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 48 over 2 battles (24.0 per battle, most in one battle 30). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.7 | 95.1 | 56 / 70 | 1.44 | 22.0% | 13099 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 22.0% | 56 |
| jekl.StoneGhost 0.7 | 2.0 | 14.9% | 4 |
| origin.SleepSiphon 1.7b | 3.0 | 12.8% | 8 |
| pe.minimelee.SandboxMiniMelee 1.1 | 4.5 | 10.9% | 1 |
| mld.Wisdom 1.0 | 4.5 | 10.4% | 1 |
| gg.Wolverine 2.0 | 6.0 | 7.9% | 1 |
| ers.nano.hawk.HawkLA 3.0m | 7.0 | 6.5% | 0 |
| DBall.NUKE 0.1 | 8.5 | 5.8% | 0 |
| spinnercat.Omen 1.0 | 8.5 | 5.9% | 0 |
| sample.Fire 1.0 | 10.0 | 2.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.0 | 98.4 | 32 / 35 | 6984 |
| 2 | 1 | 71.5 | 91.7 | 24 / 35 | 6115 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| jekl.StoneGhost 0.7 | 34 | 94% |
| origin.SleepSiphon 1.7b | 16 | 94% |
| mld.Wisdom 1.0 | 5 | 80% |
| pe.minimelee.SandboxMiniMelee 1.1 | 3 | 67% |
| ers.nano.hawk.HawkLA 3.0m | 2 | 100% |
| gg.Wolverine 2.0 | 1 | 100% |

Hadur died in 15 of 70 rounds, at a mean tick of 963. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| origin.SleepSiphon 1.7b | 6 | 40% | 19 |
| jekl.StoneGhost 0.7 | 5 | 33% | 30 |
| mld.Wisdom 1.0 | 1 | 7% | 7 |
| pe.minimelee.SandboxMiniMelee 1.1 | 1 | 7% | 5 |
| ers.nano.hawk.HawkLA 3.0m | 1 | 7% | 3 |
| DBall.NUKE 0.1 | 0 | 0% | 3 |
| gg.Wolverine 2.0 | 0 | 0% | 2 |
| spinnercat.Omen 1.0 | 0 | 0% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 69 rounds): 46744 melee ticks, 15515 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 24 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (69 rounds): longest scan gap while four or more were alive 24 ticks (69 rounds over 8); rounds whose longest gap at any count was over 8: 69; robots dropped as dead without a death event: 0.

Targeting waves (69 rounds): 14279 sent, 12689 reached their opponent, 2895 virtual hits (22.8% of those reached).

## Melee bench: F07

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3021054. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 34 over 2 battles (17.0 per battle, most in one battle 21). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.5 | 94.9 | 49 / 70 | 1.46 | 22.5% | 15453 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 22.5% | 49 |
| rsalesc.melee.Monk 0.3.6c | 2.0 | 17.8% | 11 |
| rtk.Tachikoma 1.0 | 3.0 | 15.0% | 6 |
| oog.melee.CapuletDroid 1.1 | 4.5 | 11.3% | 2 |
| franzor.Lizt 1.3.1 | 4.5 | 10.5% | 2 |
| lrem.micro.MoggFanatic 0.2 | 6.0 | 8.1% | 0 |
| exauge.GateKeeper 1.1.121g | 7.0 | 6.7% | 0 |
| skm.PateranBotlock2 1.0 | 8.0 | 4.5% | 0 |
| sample.Target 1.0 | 9.0 | 2.3% | 0 |
| drd.Dreadknoght 0.9 | 10.0 | 1.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.9 | 96.5 | 27 / 35 | 7770 |
| 2 | 1 | 74.0 | 93.3 | 22 / 35 | 7683 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rsalesc.melee.Monk 0.3.6c | 27 | 74% |
| rtk.Tachikoma 1.0 | 24 | 83% |
| oog.melee.CapuletDroid 1.1 | 6 | 83% |
| franzor.Lizt 1.3.1 | 5 | 80% |

Hadur died in 21 of 70 rounds, at a mean tick of 1743. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rsalesc.melee.Monk 0.3.6c | 11 | 52% | 33 |
| rtk.Tachikoma 1.0 | 4 | 19% | 25 |
| oog.melee.CapuletDroid 1.1 | 3 | 14% | 9 |
| franzor.Lizt 1.3.1 | 2 | 10% | 1 |
| exauge.GateKeeper 1.1.121g | 1 | 5% | 1 |

Posture (Hadur's M records, 70 rounds): 63243 melee ticks, 50049 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 24 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 24 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 17786 sent, 16215 reached their opponent, 3333 virtual hits (20.6% of those reached).

## Melee bench: F08

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2919817. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 66 over 2 battles (33.0 per battle, most in one battle 34). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.1 | 94.8 | 57 / 70 | 1.47 | 21.8% | 12449 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 21.8% | 57 |
| shrub.Vapour v159 | 2.5 | 12.3% | 3 |
| tm.Yuugao 1.0 | 3.0 | 12.0% | 2 |
| Krabb.sliNk.Garm 0.9u | 3.5 | 11.6% | 2 |
| com.spp.robocode.MostlyHarmless 010 | 5.5 | 9.7% | 4 |
| jwst.DAD.DarkAndDarker 1.1 | 6.0 | 8.8% | 1 |
| m3thos.Eva00 1.1 | 6.5 | 8.7% | 1 |
| SHAM.WOW 1.4 | 8.5 | 5.0% | 0 |
| qualidafial.MajorDick 1.0.1 | 8.5 | 5.5% | 0 |
| zyx.nano.BacillusComma 1.0 | 10.0 | 4.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.8 | 91.7 | 26 / 35 | 5652 |
| 2 | 1 | 73.4 | 97.8 | 31 / 35 | 6797 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| Krabb.sliNk.Garm 0.9u | 19 | 89% |
| shrub.Vapour v159 | 14 | 93% |
| com.spp.robocode.MostlyHarmless 010 | 9 | 89% |
| tm.Yuugao 1.0 | 9 | 100% |
| jwst.DAD.DarkAndDarker 1.1 | 5 | 100% |
| m3thos.Eva00 1.1 | 5 | 100% |

Hadur died in 13 of 70 rounds, at a mean tick of 959. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| shrub.Vapour v159 | 3 | 23% | 20 |
| tm.Yuugao 1.0 | 3 | 23% | 19 |
| Krabb.sliNk.Garm 0.9u | 3 | 23% | 13 |
| com.spp.robocode.MostlyHarmless 010 | 3 | 23% | 8 |
| SHAM.WOW 1.4 | 1 | 8% | 2 |
| jwst.DAD.DarkAndDarker 1.1 | 0 | 0% | 4 |
| m3thos.Eva00 1.1 | 0 | 0% | 3 |
| zyx.nano.BacillusComma 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 70 rounds): 50594 melee ticks, 14864 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 61 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 61 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 2.

Targeting waves (70 rounds): 15715 sent, 14083 reached their opponent, 2701 virtual hits (19.2% of those reached).

## Melee bench: F09

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2662423. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 49 over 2 battles (24.5 per battle, most in one battle 28). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.2 | 83.0 | 37 / 70 | 2.53 | 18.3% | 9937 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.5 | 18.3% | 37 |
| positive.Portia 1.26e | 1.5 | 16.6% | 21 |
| yagami.Tidus 0.11 | 3.5 | 12.2% | 0 |
| kc.micro.Figment 1.0 | 3.5 | 12.5% | 7 |
| pedersen.Grishnakh 1.0 | 5.0 | 9.7% | 3 |
| mc2.enemy.Original 0.9 | 6.0 | 9.3% | 2 |
| dft.Calliope 5.6 | 7.0 | 7.0% | 0 |
| step.nanoPri 1.0 | 8.0 | 5.4% | 0 |
| rdm.Dueler 0.4x | 9.5 | 4.6% | 0 |
| robar.nano.Assertive_Melee 0.2 | 9.5 | 4.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.1 | 82.9 | 22 / 35 | 5445 |
| 2 | 2 | 67.3 | 83.2 | 15 / 35 | 4492 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| positive.Portia 1.26e | 25 | 76% |
| yagami.Tidus 0.11 | 6 | 100% |
| kc.micro.Figment 1.0 | 6 | 100% |
| mc2.enemy.Original 0.9 | 5 | 80% |
| pedersen.Grishnakh 1.0 | 4 | 50% |

Hadur died in 33 of 70 rounds, at a mean tick of 735. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| positive.Portia 1.26e | 8 | 24% | 27 |
| mc2.enemy.Original 0.9 | 6 | 18% | 11 |
| kc.micro.Figment 1.0 | 5 | 15% | 14 |
| yagami.Tidus 0.11 | 5 | 15% | 7 |
| pedersen.Grishnakh 1.0 | 4 | 12% | 5 |
| robar.nano.Assertive_Melee 0.2 | 3 | 9% | 3 |
| dft.Calliope 5.6 | 1 | 3% | 1 |
| rdm.Dueler 0.4x | 1 | 3% | 1 |
| step.nanoPri 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 70 rounds): 49801 melee ticks, 20826 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 24 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 24 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 2.

Targeting waves (70 rounds): 15599 sent, 14064 reached their opponent, 2213 virtual hits (15.7% of those reached).

## Melee bench: F10

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2851566. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 54 over 2 battles (27.0 per battle, most in one battle 31). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.8 | 97.0 | 62 / 70 | 1.27 | 22.1% | 13400 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 22.1% | 62 |
| DTF.Kludgy 1.2b | 2.0 | 13.8% | 5 |
| ne.Chimera 1.2 | 3.0 | 12.9% | 0 |
| ejb.Polaris 1.0.1 | 4.0 | 11.7% | 2 |
| vStar.RAFzilla 2.15 | 5.0 | 10.2% | 1 |
| tvv.micro.Antares 1.1.1 | 6.0 | 9.5% | 1 |
| Grystrion.RandomTrackerNOREV 1.0 | 7.5 | 5.5% | 0 |
| kurios.DOSexe .9b | 8.0 | 5.4% | 0 |
| sam.Samspin 1.0 | 9.0 | 4.5% | 0 |
| donjezza.Muncho 1.0 | 9.5 | 4.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.7 | 96.8 | 31 / 35 | 6408 |
| 2 | 1 | 73.0 | 97.1 | 31 / 35 | 6992 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| DTF.Kludgy 1.2b | 20 | 85% |
| ne.Chimera 1.2 | 19 | 100% |
| ejb.Polaris 1.0.1 | 11 | 100% |
| tvv.micro.Antares 1.1.1 | 8 | 100% |
| vStar.RAFzilla 2.15 | 5 | 100% |
| sam.Samspin 1.0 | 1 | 100% |
| donjezza.Muncho 1.0 | 1 | 100% |

Hadur died in 8 of 70 rounds, at a mean tick of 781. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| DTF.Kludgy 1.2b | 5 | 63% | 20 |
| ejb.Polaris 1.0.1 | 1 | 13% | 15 |
| vStar.RAFzilla 2.15 | 1 | 13% | 8 |
| sam.Samspin 1.0 | 1 | 13% | 1 |
| ne.Chimera 1.2 | 0 | 0% | 15 |
| kurios.DOSexe .9b | 0 | 0% | 4 |
| tvv.micro.Antares 1.1.1 | 0 | 0% | 3 |
| Grystrion.RandomTrackerNOREV 1.0 | 0 | 0% | 2 |
| donjezza.Muncho 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 70 rounds): 46263 melee ticks, 21943 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 34 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 34 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 14858 sent, 13192 reached their opponent, 2576 virtual hits (19.5% of those reached).

## Melee bench: F11

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3057958. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 22 over 2 battles (11.0 per battle, most in one battle 14). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.5 | 83.0 | 34 / 70 | 2.53 | 18.0% | 9957 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 18.0% | 34 |
| rz.Aleph 0.34 | 2.0 | 15.9% | 17 |
| rdt199.Warlord 0.73 | 4.0 | 10.5% | 5 |
| djc.DynaBot 0.1.1 | 4.0 | 10.3% | 3 |
| cx.mini.Nimrod 0.55 | 4.0 | 12.3% | 6 |
| br2.MobyDickBot 1.6 | 6.0 | 8.5% | 3 |
| uji.YellohFellah 1.0 | 7.5 | 7.3% | 1 |
| KiraNL.Chupacabra 0.4 | 7.5 | 7.2% | 1 |
| jeremyreeder.Vincent 2011.12.09 | 9.0 | 5.3% | 0 |
| stelo.MirrorNano 1.3 | 10.0 | 4.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 67.3 | 82.2 | 19 / 35 | 4823 |
| 2 | 1 | 67.7 | 83.8 | 15 / 35 | 5134 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rz.Aleph 0.34 | 21 | 86% |
| rdt199.Warlord 0.73 | 6 | 83% |
| cx.mini.Nimrod 0.55 | 6 | 83% |
| djc.DynaBot 0.1.1 | 3 | 67% |
| uji.YellohFellah 1.0 | 2 | 100% |
| br2.MobyDickBot 1.6 | 2 | 100% |
| KiraNL.Chupacabra 0.4 | 1 | 0% |

Hadur died in 36 of 70 rounds, at a mean tick of 748. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rz.Aleph 0.34 | 16 | 44% | 29 |
| rdt199.Warlord 0.73 | 6 | 17% | 13 |
| djc.DynaBot 0.1.1 | 4 | 11% | 7 |
| br2.MobyDickBot 1.6 | 4 | 11% | 5 |
| cx.mini.Nimrod 0.55 | 3 | 8% | 7 |
| KiraNL.Chupacabra 0.4 | 2 | 6% | 2 |
| uji.YellohFellah 1.0 | 1 | 3% | 6 |

Posture (Hadur's M records, 70 rounds): 50507 melee ticks, 15366 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 26 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 26 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 16111 sent, 14494 reached their opponent, 2132 virtual hits (14.7% of those reached).

## Melee bench: F12

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=4031663. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 27 over 2 battles (13.5 per battle, most in one battle 20). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.2 | 87.5 | 48 / 70 | 2.13 | 19.4% | 9842 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 19.4% | 48 |
| nat.PallasHawk 1.0 | 3.0 | 12.7% | 6 |
| bts.wiki.RipCurl 0.9b | 3.0 | 12.6% | 5 |
| darkcanuck.Leon 1.01 | 3.0 | 12.9% | 9 |
| brainfade.melee.Genghis 0.36 | 5.0 | 10.4% | 2 |
| jrm.Test0 1.0 | 6.0 | 8.5% | 0 |
| cs.sheldor.Talon 1.1 | 7.0 | 7.3% | 1 |
| jp.Perpy 16.0 | 8.0 | 5.8% | 0 |
| stuff.Vlad 0.1 | 9.0 | 5.3% | 0 |
| jaybot.bots.Oddball 4.0 | 10.0 | 5.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.7 | 93.0 | 26 / 35 | 5081 |
| 2 | 1 | 67.7 | 81.9 | 22 / 35 | 4761 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| nat.PallasHawk 1.0 | 21 | 86% |
| darkcanuck.Leon 1.01 | 18 | 94% |
| bts.wiki.RipCurl 0.9b | 10 | 90% |
| jrm.Test0 1.0 | 2 | 100% |
| brainfade.melee.Genghis 0.36 | 1 | 100% |
| jaybot.bots.Oddball 4.0 | 1 | 100% |

Hadur died in 23 of 70 rounds, at a mean tick of 614. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| nat.PallasHawk 1.0 | 6 | 26% | 20 |
| darkcanuck.Leon 1.01 | 5 | 22% | 21 |
| jrm.Test0 1.0 | 5 | 22% | 5 |
| brainfade.melee.Genghis 0.36 | 4 | 17% | 8 |
| bts.wiki.RipCurl 0.9b | 2 | 9% | 7 |
| jp.Perpy 16.0 | 1 | 4% | 3 |
| cs.sheldor.Talon 1.1 | 0 | 0% | 4 |
| jaybot.bots.Oddball 4.0 | 0 | 0% | 2 |

Posture (Hadur's M records, 70 rounds): 43462 melee ticks, 11334 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 33 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 33 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 14461 sent, 12788 reached their opponent, 2317 virtual hits (18.1% of those reached).

