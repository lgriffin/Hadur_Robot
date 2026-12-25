# Bench suite: mb12.txt

## Melee bench: F01

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2854785. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 44 over 2 battles (22.0 per battle, most in one battle 24). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.9 | 92.9 | 40 / 70 | 1.64 | 20.2% | 12859 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 20.2% | 40 |
| voidious.Diamond 1.8.28 | 2.0 | 17.4% | 24 |
| simonton.nano.WeekendObsession_Melee 1.0 | 3.5 | 11.1% | 1 |
| lorneswork.Predator 1.0 | 4.0 | 10.1% | 1 |
| sgp.JollyNinja 3.53 | 4.5 | 11.0% | 4 |
| adt.Ar2 1.0 | 6.5 | 8.1% | 0 |
| mz.MicroGodMelee 1 | 6.5 | 8.9% | 1 |
| kawigi.sbf.FloodSonnet 0.9 | 8.5 | 4.9% | 0 |
| skm.butterfly 1.0 | 8.5 | 4.8% | 0 |
| mym.EdgeStalker 1.0 | 10.0 | 3.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.6 | 90.8 | 20 / 35 | 6501 |
| 2 | 1 | 71.1 | 94.9 | 20 / 35 | 6358 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| voidious.Diamond 1.8.28 | 48 | 60% |
| sgp.JollyNinja 3.53 | 8 | 75% |
| simonton.nano.WeekendObsession_Melee 1.0 | 3 | 67% |
| adt.Ar2 1.0 | 2 | 100% |
| mz.MicroGodMelee 1 | 2 | 50% |
| lorneswork.Predator 1.0 | 1 | 0% |

Hadur died in 32 of 70 rounds, at a mean tick of 1725. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| voidious.Diamond 1.8.28 | 22 | 69% | 50 |
| sgp.JollyNinja 3.53 | 3 | 9% | 7 |
| mz.MicroGodMelee 1 | 2 | 6% | 5 |
| lorneswork.Predator 1.0 | 2 | 6% | 4 |
| simonton.nano.WeekendObsession_Melee 1.0 | 2 | 6% | 2 |
| adt.Ar2 1.0 | 0 | 0% | 2 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 70 rounds): 47561 melee ticks, 94938 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 120 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 120 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 14474 sent, 12848 reached their opponent, 2565 virtual hits (20.0% of those reached).

## Melee bench: F02

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3051265. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 49 over 2 battles (24.5 per battle, most in one battle 26). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.3 | 92.5 | 49 / 70 | 1.67 | 21.7% | 13735 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 21.7% | 49 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 2.5 | 13.9% | 7 |
| pulsar.PulsarMax 0.8.9 | 3.0 | 13.1% | 7 |
| lrem.micro.SpikeSoldier 0.4 | 4.0 | 11.2% | 0 |
| com.cohesiva.robocode.ManOwaR 1.0 | 5.0 | 9.0% | 2 |
| fnc.bandit.Bandit 5.2.0 | 5.5 | 8.4% | 0 |
| Noran.BitchingElk 0.054 | 7.5 | 7.6% | 2 |
| sch.Simone 0.3d | 7.5 | 7.1% | 2 |
| stelo.PatternRobot 1.0 | 9.0 | 5.1% | 0 |
| fullsail.SweetTea 1.1 | 10.0 | 3.0% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.1 | 90.8 | 24 / 35 | 6967 |
| 2 | 1 | 72.5 | 94.3 | 25 / 35 | 6768 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rsalesc.roborio.RoborioPorradeiro 1.1b | 20 | 75% |
| pulsar.PulsarMax 0.8.9 | 18 | 83% |
| Noran.BitchingElk 0.054 | 7 | 100% |
| sch.Simone 0.3d | 5 | 80% |
| com.cohesiva.robocode.ManOwaR 1.0 | 4 | 100% |
| lrem.micro.SpikeSoldier 0.4 | 2 | 100% |
| fnc.bandit.Bandit 5.2.0 | 2 | 100% |

Hadur died in 21 of 70 rounds, at a mean tick of 903. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rsalesc.roborio.RoborioPorradeiro 1.1b | 8 | 38% | 25 |
| pulsar.PulsarMax 0.8.9 | 5 | 24% | 15 |
| com.cohesiva.robocode.ManOwaR 1.0 | 2 | 10% | 9 |
| sch.Simone 0.3d | 2 | 10% | 8 |
| lrem.micro.SpikeSoldier 0.4 | 2 | 10% | 5 |
| Noran.BitchingElk 0.054 | 1 | 5% | 4 |
| fnc.bandit.Bandit 5.2.0 | 1 | 5% | 3 |
| stelo.PatternRobot 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 70 rounds): 56240 melee ticks, 14266 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 56 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 56 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 19012 sent, 17467 reached their opponent, 3137 virtual hits (18.0% of those reached).

## Melee bench: F03

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2914458. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 48 over 2 battles (24.0 per battle, most in one battle 25). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.6 | 95.9 | 64 / 70 | 1.37 | 22.9% | 15907 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 22.9% | 64 |
| radnor.DoctorBob 1.42 | 2.0 | 13.8% | 3 |
| vuen.Cake 2.51 | 3.0 | 12.9% | 2 |
| kawigi.nano.Lib 1.0 | 4.0 | 11.4% | 1 |
| urdos.URDOS 1.3 | 5.5 | 8.5% | 0 |
| adt.Ar1 2.1 | 5.5 | 7.6% | 0 |
| oa.weak.FlyMk1 0.1 | 7.0 | 6.7% | 0 |
| ghent.ArthurPanzergon 1.0.0 | 8.0 | 6.1% | 0 |
| bwbaugh.nano.Tirunculus 0.0.0a | 9.0 | 5.3% | 0 |
| de.simpleworks.robocode.bots.swiBot 1.0 | 10.0 | 4.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.2 | 93.3 | 31 / 35 | 8001 |
| 2 | 1 | 73.9 | 98.4 | 33 / 35 | 7906 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| vuen.Cake 2.51 | 28 | 100% |
| radnor.DoctorBob 1.42 | 23 | 100% |
| kawigi.nano.Lib 1.0 | 9 | 100% |
| urdos.URDOS 1.3 | 2 | 100% |
| oa.weak.FlyMk1 0.1 | 1 | 100% |
| adt.Ar1 2.1 | 1 | 100% |

Hadur died in 6 of 70 rounds, at a mean tick of 431. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| bwbaugh.nano.Tirunculus 0.0.0a | 3 | 50% | 4 |
| radnor.DoctorBob 1.42 | 2 | 33% | 18 |
| urdos.URDOS 1.3 | 1 | 17% | 2 |
| vuen.Cake 2.51 | 0 | 0% | 26 |
| kawigi.nano.Lib 1.0 | 0 | 0% | 10 |
| oa.weak.FlyMk1 0.1 | 0 | 0% | 4 |
| de.simpleworks.robocode.bots.swiBot 1.0 | 0 | 0% | 2 |
| adt.Ar1 2.1 | 0 | 0% | 2 |
| ghent.ArthurPanzergon 1.0.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 70 rounds): 41586 melee ticks, 14746 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 40 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 40 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 12316 sent, 10666 reached their opponent, 3275 virtual hits (30.7% of those reached).

## Melee bench: F04

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2803959. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 51 over 2 battles (25.5 per battle, most in one battle 26). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.1 | 90.0 | 28 / 70 | 1.90 | 20.0% | 13644 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.5 | 20.0% | 28 |
| aaa.r.ScalarR 0.005g.047 | 1.5 | 20.4% | 39 |
| apc.LeeroyJenkins2 1.0 | 3.0 | 14.1% | 2 |
| TNT.TNT 0.99.1 | 4.0 | 10.3% | 2 |
| josago.Jorgito 0.16 | 5.0 | 8.9% | 0 |
| tj.zombie1n 1.0.1 | 6.5 | 6.7% | 0 |
| css.Delitioner 0.11 | 7.0 | 6.4% | 0 |
| rampancy.Durandal 2.1d | 7.5 | 5.8% | 0 |
| sp.Nanos.Ember 1.1 | 9.0 | 4.0% | 0 |
| spin.Bugstard 0.012b | 10.0 | 3.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.7 | 90.2 | 15 / 35 | 7062 |
| 2 | 2 | 70.6 | 89.8 | 13 / 35 | 6582 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 38 | 45% |
| apc.LeeroyJenkins2 1.0 | 6 | 83% |
| TNT.TNT 0.99.1 | 6 | 67% |
| josago.Jorgito 0.16 | 1 | 100% |
| rampancy.Durandal 2.1d | 1 | 100% |

Hadur died in 43 of 70 rounds, at a mean tick of 1963. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 33 | 77% | 48 |
| apc.LeeroyJenkins2 1.0 | 6 | 14% | 14 |
| TNT.TNT 0.99.1 | 2 | 5% | 5 |
| josago.Jorgito 0.16 | 1 | 2% | 2 |
| rampancy.Durandal 2.1d | 0 | 0% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 70 rounds): 67280 melee ticks, 71243 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 33 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 33 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 19557 sent, 17917 reached their opponent, 2613 virtual hits (14.6% of those reached).

## Melee bench: F05

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3131123. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 50 over 2 battles (25.0 per battle, most in one battle 25). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.8 | 81.4 | 14 / 70 | 2.67 | 16.8% | 10145 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| cb.fire.Firestarter 2.0f | 1.0 | 18.6% | 40 |
| hadur117.Hadur 3.27.1aa | 2.0 | 16.8% | 14 |
| justin.DemonicRage 3.4 | 3.0 | 16.5% | 13 |
| wompi.Numbat 2.1 | 4.0 | 12.1% | 3 |
| ms.Ares 0.19 | 5.0 | 9.2% | 0 |
| axeBots.HataMoto 3.09 | 6.0 | 8.4% | 0 |
| supersample.SuperBoxBot 1.0 | 7.0 | 5.7% | 0 |
| davidalves.net.DuelistMicroMelee 1.4 | 8.5 | 4.7% | 0 |
| GarmBox.Oranges 1.0 | 8.5 | 4.4% | 0 |
| Queens_teamrobot.UltraRazor 1.0 | 10.0 | 3.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 66.4 | 80.3 | 5 / 35 | 5279 |
| 2 | 2 | 67.2 | 82.5 | 9 / 35 | 4866 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| justin.DemonicRage 3.4 | 18 | 56% |
| cb.fire.Firestarter 2.0f | 18 | 11% |
| wompi.Numbat 2.1 | 2 | 50% |
| axeBots.HataMoto 3.09 | 1 | 100% |

Hadur died in 56 of 70 rounds, at a mean tick of 1234. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| cb.fire.Firestarter 2.0f | 25 | 45% | 26 |
| justin.DemonicRage 3.4 | 20 | 36% | 31 |
| wompi.Numbat 2.1 | 7 | 13% | 7 |
| axeBots.HataMoto 3.09 | 2 | 4% | 3 |
| supersample.SuperBoxBot 1.0 | 2 | 4% | 2 |
| ms.Ares 0.19 | 0 | 0% | 1 |

Posture (Hadur's M records, 70 rounds): 53476 melee ticks, 39180 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 64 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 64 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 15623 sent, 13977 reached their opponent, 2346 virtual hits (16.8% of those reached).

## Melee bench: F06

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2806633. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 71 over 2 battles (35.5 per battle, most in one battle 41). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.6 | 92.5 | 56 / 70 | 1.67 | 21.9% | 13646 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 21.9% | 56 |
| jekl.StoneGhost 0.7 | 2.5 | 13.8% | 3 |
| origin.SleepSiphon 1.7b | 2.5 | 13.7% | 9 |
| pe.minimelee.SandboxMiniMelee 1.1 | 4.5 | 10.7% | 2 |
| mld.Wisdom 1.0 | 4.5 | 10.9% | 0 |
| gg.Wolverine 2.0 | 6.0 | 8.3% | 0 |
| spinnercat.Omen 1.0 | 8.0 | 5.7% | 0 |
| ers.nano.hawk.HawkLA 3.0m | 8.0 | 5.9% | 0 |
| DBall.NUKE 0.1 | 8.0 | 5.8% | 0 |
| sample.Fire 1.0 | 10.0 | 3.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.6 | 94.9 | 31 / 35 | 7134 |
| 2 | 1 | 71.6 | 90.2 | 25 / 35 | 6512 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| jekl.StoneGhost 0.7 | 27 | 96% |
| origin.SleepSiphon 1.7b | 25 | 96% |
| pe.minimelee.SandboxMiniMelee 1.1 | 3 | 100% |
| ers.nano.hawk.HawkLA 3.0m | 2 | 100% |
| mld.Wisdom 1.0 | 1 | 100% |

Hadur died in 14 of 70 rounds, at a mean tick of 723. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| origin.SleepSiphon 1.7b | 5 | 36% | 25 |
| jekl.StoneGhost 0.7 | 3 | 21% | 17 |
| mld.Wisdom 1.0 | 3 | 21% | 10 |
| gg.Wolverine 2.0 | 1 | 7% | 3 |
| ers.nano.hawk.HawkLA 3.0m | 1 | 7% | 3 |
| DBall.NUKE 0.1 | 1 | 7% | 1 |
| pe.minimelee.SandboxMiniMelee 1.1 | 0 | 0% | 8 |
| spinnercat.Omen 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 70 rounds): 46022 melee ticks, 19313 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 32 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 32 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 14198 sent, 12575 reached their opponent, 3034 virtual hits (24.1% of those reached).

## Melee bench: F07

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2851900. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 59 over 2 battles (29.5 per battle, most in one battle 32). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.9 | 96.0 | 52 / 70 | 1.36 | 23.1% | 16092 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 23.1% | 52 |
| rsalesc.melee.Monk 0.3.6c | 2.5 | 16.0% | 8 |
| rtk.Tachikoma 1.0 | 2.5 | 16.1% | 7 |
| oog.melee.CapuletDroid 1.1 | 4.0 | 11.2% | 0 |
| franzor.Lizt 1.3.1 | 5.0 | 10.3% | 3 |
| exauge.GateKeeper 1.1.121g | 6.5 | 7.6% | 0 |
| lrem.micro.MoggFanatic 0.2 | 6.5 | 7.5% | 0 |
| skm.PateranBotlock2 1.0 | 8.0 | 4.1% | 0 |
| sample.Target 1.0 | 9.0 | 2.2% | 0 |
| drd.Dreadknoght 0.9 | 10.0 | 1.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 75.1 | 95.9 | 27 / 35 | 8119 |
| 2 | 1 | 74.7 | 96.2 | 25 / 35 | 7973 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rtk.Tachikoma 1.0 | 32 | 84% |
| rsalesc.melee.Monk 0.3.6c | 20 | 80% |
| franzor.Lizt 1.3.1 | 8 | 63% |
| oog.melee.CapuletDroid 1.1 | 4 | 100% |

Hadur died in 18 of 70 rounds, at a mean tick of 1422. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rtk.Tachikoma 1.0 | 8 | 44% | 34 |
| rsalesc.melee.Monk 0.3.6c | 6 | 33% | 24 |
| franzor.Lizt 1.3.1 | 3 | 17% | 1 |
| oog.melee.CapuletDroid 1.1 | 1 | 6% | 10 |
| drd.Dreadknoght 0.9 | 0 | 0% | 1 |

Posture (Hadur's M records, 70 rounds): 61253 melee ticks, 46899 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 73 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 73 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 17562 sent, 15976 reached their opponent, 3309 virtual hits (20.7% of those reached).

## Melee bench: F08

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3257238. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 40 over 2 battles (20.0 per battle, most in one battle 23). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.1 | 94.9 | 55 / 70 | 1.46 | 21.8% | 12476 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 21.8% | 55 |
| tm.Yuugao 1.0 | 2.0 | 13.0% | 5 |
| shrub.Vapour v159 | 3.0 | 12.2% | 7 |
| Krabb.sliNk.Garm 0.9u | 4.0 | 11.0% | 1 |
| com.spp.robocode.MostlyHarmless 010 | 5.5 | 9.7% | 2 |
| jwst.DAD.DarkAndDarker 1.1 | 6.0 | 8.4% | 0 |
| m3thos.Eva00 1.1 | 6.5 | 7.8% | 0 |
| qualidafial.MajorDick 1.0.1 | 8.0 | 6.7% | 0 |
| SHAM.WOW 1.4 | 9.0 | 5.1% | 0 |
| zyx.nano.BacillusComma 1.0 | 10.0 | 4.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.7 | 96.2 | 28 / 35 | 6445 |
| 2 | 1 | 71.5 | 93.7 | 27 / 35 | 6031 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| tm.Yuugao 1.0 | 19 | 79% |
| shrub.Vapour v159 | 16 | 75% |
| com.spp.robocode.MostlyHarmless 010 | 12 | 100% |
| Krabb.sliNk.Garm 0.9u | 10 | 100% |
| jwst.DAD.DarkAndDarker 1.1 | 4 | 100% |
| SHAM.WOW 1.4 | 1 | 100% |
| m3thos.Eva00 1.1 | 1 | 100% |

Hadur died in 15 of 70 rounds, at a mean tick of 860. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| shrub.Vapour v159 | 5 | 33% | 14 |
| tm.Yuugao 1.0 | 4 | 27% | 23 |
| Krabb.sliNk.Garm 0.9u | 4 | 27% | 13 |
| zyx.nano.BacillusComma 1.0 | 1 | 7% | 2 |
| m3thos.Eva00 1.1 | 1 | 7% | 2 |
| jwst.DAD.DarkAndDarker 1.1 | 0 | 0% | 8 |
| com.spp.robocode.MostlyHarmless 010 | 0 | 0% | 7 |
| SHAM.WOW 1.4 | 0 | 0% | 1 |

Posture (Hadur's M records, 70 rounds): 51066 melee ticks, 18568 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 46 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 46 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 15930 sent, 14293 reached their opponent, 2728 virtual hits (19.1% of those reached).

## Melee bench: F09

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3348115. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 46 over 2 battles (23.0 per battle, most in one battle 27). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.4 | 79.4 | 32 / 70 | 2.86 | 17.1% | 9059 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| positive.Portia 1.26e | 1.5 | 16.4% | 22 |
| hadur117.Hadur 3.27.1aa | 1.5 | 17.1% | 32 |
| kc.micro.Figment 1.0 | 3.0 | 14.5% | 9 |
| pedersen.Grishnakh 1.0 | 4.5 | 10.6% | 5 |
| yagami.Tidus 0.11 | 4.5 | 10.5% | 0 |
| mc2.enemy.Original 0.9 | 6.0 | 9.0% | 1 |
| dft.Calliope 5.6 | 7.0 | 7.0% | 0 |
| step.nanoPri 1.0 | 8.0 | 6.1% | 0 |
| rdm.Dueler 0.4x | 9.5 | 4.6% | 1 |
| robar.nano.Assertive_Melee 0.2 | 9.5 | 4.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 64.0 | 73.0 | 12 / 35 | 4106 |
| 2 | 1 | 68.8 | 85.7 | 20 / 35 | 4953 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| positive.Portia 1.26e | 17 | 71% |
| kc.micro.Figment 1.0 | 12 | 100% |
| mc2.enemy.Original 0.9 | 4 | 100% |
| yagami.Tidus 0.11 | 3 | 100% |
| pedersen.Grishnakh 1.0 | 1 | 100% |

Hadur died in 38 of 70 rounds, at a mean tick of 751. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| positive.Portia 1.26e | 15 | 39% | 27 |
| kc.micro.Figment 1.0 | 6 | 16% | 16 |
| mc2.enemy.Original 0.9 | 5 | 13% | 8 |
| yagami.Tidus 0.11 | 5 | 13% | 8 |
| pedersen.Grishnakh 1.0 | 3 | 8% | 5 |
| step.nanoPri 1.0 | 2 | 5% | 2 |
| rdm.Dueler 0.4x | 1 | 3% | 1 |
| robar.nano.Assertive_Melee 0.2 | 1 | 3% | 1 |
| dft.Calliope 5.6 | 0 | 0% | 2 |

Posture (Hadur's M records, 70 rounds): 49252 melee ticks, 18896 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 32 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 32 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 15741 sent, 14138 reached their opponent, 2299 virtual hits (16.3% of those reached).

## Melee bench: F10

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2622106. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 59 over 2 battles (29.5 per battle, most in one battle 30). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.3 | 96.7 | 57 / 70 | 1.30 | 22.4% | 14419 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 22.4% | 57 |
| DTF.Kludgy 1.2b | 2.0 | 14.4% | 9 |
| ne.Chimera 1.2 | 3.0 | 12.9% | 3 |
| ejb.Polaris 1.0.1 | 4.0 | 11.8% | 0 |
| vStar.RAFzilla 2.15 | 5.5 | 10.2% | 1 |
| tvv.micro.Antares 1.1.1 | 5.5 | 10.0% | 0 |
| kurios.DOSexe .9b | 8.0 | 5.1% | 0 |
| Grystrion.RandomTrackerNOREV 1.0 | 8.0 | 4.6% | 0 |
| sam.Samspin 1.0 | 8.0 | 4.8% | 0 |
| donjezza.Muncho 1.0 | 10.0 | 3.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.1 | 97.8 | 28 / 35 | 6967 |
| 2 | 1 | 73.6 | 95.6 | 29 / 35 | 7452 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| DTF.Kludgy 1.2b | 27 | 70% |
| ne.Chimera 1.2 | 16 | 88% |
| ejb.Polaris 1.0.1 | 15 | 100% |
| vStar.RAFzilla 2.15 | 6 | 100% |
| tvv.micro.Antares 1.1.1 | 2 | 100% |
| sam.Samspin 1.0 | 1 | 100% |

Hadur died in 13 of 70 rounds, at a mean tick of 1054. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| DTF.Kludgy 1.2b | 9 | 69% | 23 |
| ne.Chimera 1.2 | 3 | 23% | 12 |
| vStar.RAFzilla 2.15 | 1 | 8% | 7 |
| ejb.Polaris 1.0.1 | 0 | 0% | 19 |
| kurios.DOSexe .9b | 0 | 0% | 6 |
| tvv.micro.Antares 1.1.1 | 0 | 0% | 2 |
| donjezza.Muncho 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 70 rounds): 47937 melee ticks, 20936 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 56 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 56 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 14982 sent, 13361 reached their opponent, 2566 virtual hits (19.2% of those reached).

## Melee bench: F11

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3474217. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 35 over 2 battles (17.5 per battle, most in one battle 22). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.8 | 86.2 | 40 / 70 | 2.24 | 19.1% | 10821 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 19.1% | 40 |
| rz.Aleph 0.34 | 2.0 | 14.6% | 15 |
| cx.mini.Nimrod 0.55 | 3.0 | 12.3% | 2 |
| djc.DynaBot 0.1.1 | 4.0 | 11.5% | 4 |
| rdt199.Warlord 0.73 | 5.0 | 9.1% | 5 |
| br2.MobyDickBot 1.6 | 6.0 | 8.3% | 0 |
| KiraNL.Chupacabra 0.4 | 7.5 | 7.2% | 0 |
| uji.YellohFellah 1.0 | 7.5 | 7.1% | 3 |
| jeremyreeder.Vincent 2011.12.09 | 9.0 | 5.8% | 1 |
| stelo.MirrorNano 1.3 | 10.0 | 4.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.1 | 90.5 | 21 / 35 | 5702 |
| 2 | 1 | 67.5 | 81.9 | 19 / 35 | 5119 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rz.Aleph 0.34 | 18 | 56% |
| djc.DynaBot 0.1.1 | 15 | 100% |
| rdt199.Warlord 0.73 | 6 | 67% |
| br2.MobyDickBot 1.6 | 5 | 100% |
| cx.mini.Nimrod 0.55 | 4 | 100% |
| uji.YellohFellah 1.0 | 2 | 100% |

Hadur died in 30 of 70 rounds, at a mean tick of 765. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rz.Aleph 0.34 | 14 | 47% | 26 |
| rdt199.Warlord 0.73 | 8 | 27% | 13 |
| djc.DynaBot 0.1.1 | 3 | 10% | 11 |
| stelo.MirrorNano 1.3 | 2 | 7% | 4 |
| jeremyreeder.Vincent 2011.12.09 | 2 | 7% | 2 |
| uji.YellohFellah 1.0 | 1 | 3% | 5 |
| br2.MobyDickBot 1.6 | 0 | 0% | 4 |
| cx.mini.Nimrod 0.55 | 0 | 0% | 3 |
| KiraNL.Chupacabra 0.4 | 0 | 0% | 2 |

Posture (Hadur's M records, 70 rounds): 51919 melee ticks, 13992 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 33 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 33 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 16286 sent, 14625 reached their opponent, 2264 virtual hits (15.5% of those reached).

## Melee bench: F12

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2761592. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 67 over 2 battles (33.5 per battle, most in one battle 36). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.7 | 91.0 | 47 / 70 | 1.81 | 19.8% | 9814 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 19.8% | 47 |
| nat.PallasHawk 1.0 | 2.0 | 13.7% | 11 |
| bts.wiki.RipCurl 0.9b | 3.0 | 12.7% | 7 |
| darkcanuck.Leon 1.01 | 4.0 | 11.7% | 2 |
| brainfade.melee.Genghis 0.36 | 5.0 | 9.5% | 2 |
| jrm.Test0 1.0 | 6.0 | 8.6% | 0 |
| cs.sheldor.Talon 1.1 | 7.5 | 6.8% | 0 |
| jp.Perpy 16.0 | 7.5 | 6.7% | 0 |
| stuff.Vlad 0.1 | 9.5 | 5.2% | 1 |
| jaybot.bots.Oddball 4.0 | 9.5 | 5.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.8 | 92.4 | 24 / 35 | 4763 |
| 2 | 1 | 69.6 | 89.5 | 23 / 35 | 5051 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| nat.PallasHawk 1.0 | 21 | 71% |
| bts.wiki.RipCurl 0.9b | 12 | 75% |
| darkcanuck.Leon 1.01 | 11 | 100% |
| brainfade.melee.Genghis 0.36 | 7 | 100% |
| jrm.Test0 1.0 | 3 | 100% |
| jaybot.bots.Oddball 4.0 | 2 | 100% |
| stuff.Vlad 0.1 | 1 | 0% |

Hadur died in 24 of 70 rounds, at a mean tick of 679. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| nat.PallasHawk 1.0 | 8 | 33% | 22 |
| bts.wiki.RipCurl 0.9b | 7 | 29% | 12 |
| jrm.Test0 1.0 | 5 | 21% | 9 |
| darkcanuck.Leon 1.01 | 2 | 8% | 17 |
| brainfade.melee.Genghis 0.36 | 1 | 4% | 4 |
| stuff.Vlad 0.1 | 1 | 4% | 2 |
| cs.sheldor.Talon 1.1 | 0 | 0% | 2 |
| jaybot.bots.Oddball 4.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 70 rounds): 44007 melee ticks, 12440 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 32 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 32 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 14494 sent, 12862 reached their opponent, 2344 virtual hits (18.2% of those reached).

