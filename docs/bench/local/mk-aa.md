# Bench suite: mb12.txt

## Melee bench: F01

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2552259. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 73 over 2 battles (36.5 per battle, most in one battle 46). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.4 | 90.8 | 41 / 70 | 1.83 | 19.8% | 12159 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 19.8% | 41 |
| voidious.Diamond 1.8.28 | 2.0 | 18.5% | 29 |
| simonton.nano.WeekendObsession_Melee 1.0 | 3.0 | 11.5% | 0 |
| sgp.JollyNinja 3.53 | 4.5 | 10.1% | 1 |
| mz.MicroGodMelee 1 | 5.0 | 10.0% | 0 |
| lorneswork.Predator 1.0 | 5.5 | 9.7% | 0 |
| adt.Ar2 1.0 | 7.0 | 7.4% | 0 |
| kawigi.sbf.FloodSonnet 0.9 | 8.5 | 5.0% | 0 |
| skm.butterfly 1.0 | 9.0 | 4.5% | 0 |
| mym.EdgeStalker 1.0 | 9.5 | 3.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.2 | 93.3 | 24 / 35 | 5979 |
| 2 | 1 | 69.6 | 88.3 | 17 / 35 | 6180 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| voidious.Diamond 1.8.28 | 50 | 64% |
| sgp.JollyNinja 3.53 | 4 | 75% |
| simonton.nano.WeekendObsession_Melee 1.0 | 3 | 100% |
| mz.MicroGodMelee 1 | 2 | 100% |
| lorneswork.Predator 1.0 | 1 | 100% |

Hadur died in 30 of 70 rounds, at a mean tick of 1600. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| voidious.Diamond 1.8.28 | 18 | 60% | 51 |
| sgp.JollyNinja 3.53 | 4 | 13% | 5 |
| simonton.nano.WeekendObsession_Melee 1.0 | 2 | 7% | 5 |
| lorneswork.Predator 1.0 | 2 | 7% | 4 |
| adt.Ar2 1.0 | 2 | 7% | 2 |
| mz.MicroGodMelee 1 | 1 | 3% | 3 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 70 rounds): 45886 melee ticks, 108934 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 40 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 40 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 14141 sent, 12377 reached their opponent, 2489 virtual hits (20.1% of those reached).

## Melee bench: F02

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3202176. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 28 over 2 battles (14.0 per battle, most in one battle 19). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.1 | 89.4 | 42 / 70 | 1.96 | 20.6% | 12775 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 20.6% | 42 |
| pulsar.PulsarMax 0.8.9 | 2.0 | 15.0% | 15 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 3.5 | 12.3% | 7 |
| lrem.micro.SpikeSoldier 0.4 | 3.5 | 11.8% | 0 |
| com.cohesiva.robocode.ManOwaR 1.0 | 5.0 | 9.5% | 2 |
| Noran.BitchingElk 0.054 | 6.0 | 9.0% | 3 |
| sch.Simone 0.3d | 7.5 | 6.6% | 0 |
| fnc.bandit.Bandit 5.2.0 | 7.5 | 7.4% | 0 |
| stelo.PatternRobot 1.0 | 9.5 | 4.1% | 0 |
| fullsail.SweetTea 1.1 | 9.5 | 3.7% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.8 | 90.5 | 23 / 35 | 6599 |
| 2 | 1 | 70.3 | 88.3 | 19 / 35 | 6176 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| pulsar.PulsarMax 0.8.9 | 25 | 72% |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 14 | 57% |
| Noran.BitchingElk 0.054 | 7 | 57% |
| com.cohesiva.robocode.ManOwaR 1.0 | 4 | 100% |
| lrem.micro.SpikeSoldier 0.4 | 3 | 100% |
| sch.Simone 0.3d | 2 | 100% |
| fnc.bandit.Bandit 5.2.0 | 2 | 100% |

Hadur died in 28 of 70 rounds, at a mean tick of 970. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pulsar.PulsarMax 0.8.9 | 9 | 32% | 25 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 8 | 29% | 15 |
| Noran.BitchingElk 0.054 | 4 | 14% | 8 |
| lrem.micro.SpikeSoldier 0.4 | 3 | 11% | 8 |
| com.cohesiva.robocode.ManOwaR 1.0 | 2 | 7% | 9 |
| stelo.PatternRobot 1.0 | 1 | 4% | 2 |
| fnc.bandit.Bandit 5.2.0 | 1 | 4% | 2 |
| sch.Simone 0.3d | 0 | 0% | 1 |

Posture (Hadur's M records, 70 rounds): 56384 melee ticks, 18050 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 203 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 83 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 19094 sent, 17545 reached their opponent, 3119 virtual hits (17.8% of those reached).

## Melee bench: F03

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3455026. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 42 over 2 battles (21.0 per battle, most in one battle 22). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.2 | 91.4 | 60 / 70 | 1.77 | 21.7% | 14701 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 21.7% | 60 |
| radnor.DoctorBob 1.42 | 2.0 | 14.1% | 3 |
| vuen.Cake 2.51 | 3.5 | 12.6% | 4 |
| kawigi.nano.Lib 1.0 | 3.5 | 12.7% | 3 |
| urdos.URDOS 1.3 | 5.5 | 7.8% | 0 |
| adt.Ar1 2.1 | 6.0 | 7.8% | 0 |
| oa.weak.FlyMk1 0.1 | 6.5 | 7.0% | 0 |
| ghent.ArthurPanzergon 1.0.0 | 8.0 | 6.3% | 0 |
| bwbaugh.nano.Tirunculus 0.0.0a | 9.5 | 5.0% | 0 |
| de.simpleworks.robocode.bots.swiBot 1.0 | 9.5 | 5.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.3 | 94.6 | 32 / 35 | 7700 |
| 2 | 1 | 71.2 | 88.3 | 28 / 35 | 7001 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| radnor.DoctorBob 1.42 | 30 | 100% |
| vuen.Cake 2.51 | 19 | 95% |
| kawigi.nano.Lib 1.0 | 10 | 90% |
| oa.weak.FlyMk1 0.1 | 2 | 100% |
| urdos.URDOS 1.3 | 1 | 100% |

Hadur died in 10 of 70 rounds, at a mean tick of 414. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| bwbaugh.nano.Tirunculus 0.0.0a | 3 | 30% | 3 |
| vuen.Cake 2.51 | 2 | 20% | 20 |
| kawigi.nano.Lib 1.0 | 2 | 20% | 13 |
| urdos.URDOS 1.3 | 2 | 20% | 3 |
| radnor.DoctorBob 1.42 | 1 | 10% | 21 |
| oa.weak.FlyMk1 0.1 | 0 | 0% | 6 |
| adt.Ar1 2.1 | 0 | 0% | 2 |
| ghent.ArthurPanzergon 1.0.0 | 0 | 0% | 2 |

Posture (Hadur's M records, 70 rounds): 38318 melee ticks, 13115 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 28 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 24 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 11680 sent, 9971 reached their opponent, 2967 virtual hits (29.8% of those reached).

## Melee bench: F04

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2651797. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 48 over 2 battles (24.0 per battle, most in one battle 26). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.3 | 86.5 | 22 / 70 | 2.21 | 19.0% | 13349 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 22.2% | 47 |
| hadur117.Hadur 3.27.1aa | 2.0 | 19.0% | 22 |
| apc.LeeroyJenkins2 1.0 | 3.0 | 13.4% | 1 |
| TNT.TNT 0.99.1 | 4.0 | 10.8% | 0 |
| josago.Jorgito 0.16 | 5.0 | 9.0% | 0 |
| tj.zombie1n 1.0.1 | 6.5 | 6.5% | 0 |
| css.Delitioner 0.11 | 6.5 | 7.1% | 0 |
| rampancy.Durandal 2.1d | 8.0 | 5.5% | 0 |
| sp.Nanos.Ember 1.1 | 9.0 | 3.3% | 0 |
| spin.Bugstard 0.012b | 10.0 | 3.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 71.1 | 87.9 | 14 / 35 | 7069 |
| 2 | 2 | 69.4 | 85.1 | 8 / 35 | 6280 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 48 | 33% |
| apc.LeeroyJenkins2 1.0 | 3 | 100% |
| TNT.TNT 0.99.1 | 3 | 100% |

Hadur died in 48 of 70 rounds, at a mean tick of 1736. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 37 | 77% | 54 |
| apc.LeeroyJenkins2 1.0 | 4 | 8% | 6 |
| TNT.TNT 0.99.1 | 3 | 6% | 6 |
| css.Delitioner 0.11 | 2 | 4% | 2 |
| josago.Jorgito 0.16 | 2 | 4% | 2 |

Posture (Hadur's M records, 70 rounds): 62479 melee ticks, 89174 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 46 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 46 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 18518 sent, 16927 reached their opponent, 2670 virtual hits (15.8% of those reached).

## Melee bench: F05

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3450750. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 41 over 2 battles (20.5 per battle, most in one battle 29). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.2 | 84.3 | 27 / 70 | 2.41 | 17.9% | 10477 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 17.9% | 27 |
| justin.DemonicRage 3.4 | 2.5 | 16.9% | 18 |
| cb.fire.Firestarter 2.0f | 2.5 | 16.7% | 22 |
| wompi.Numbat 2.1 | 4.0 | 12.4% | 2 |
| axeBots.HataMoto 3.09 | 5.0 | 9.5% | 2 |
| ms.Ares 0.19 | 6.0 | 8.2% | 0 |
| supersample.SuperBoxBot 1.0 | 7.0 | 5.6% | 0 |
| GarmBox.Oranges 1.0 | 8.5 | 4.7% | 0 |
| davidalves.net.DuelistMicroMelee 1.4 | 8.5 | 4.7% | 0 |
| Queens_teamrobot.UltraRazor 1.0 | 10.0 | 3.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.3 | 85.1 | 14 / 35 | 5041 |
| 2 | 1 | 68.1 | 83.5 | 13 / 35 | 5436 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| justin.DemonicRage 3.4 | 21 | 67% |
| cb.fire.Firestarter 2.0f | 14 | 64% |
| wompi.Numbat 2.1 | 3 | 100% |
| axeBots.HataMoto 3.09 | 1 | 100% |

Hadur died in 44 of 70 rounds, at a mean tick of 1026. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| justin.DemonicRage 3.4 | 22 | 50% | 34 |
| cb.fire.Firestarter 2.0f | 11 | 25% | 22 |
| wompi.Numbat 2.1 | 6 | 14% | 10 |
| axeBots.HataMoto 3.09 | 4 | 9% | 4 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 70 rounds): 54443 melee ticks, 39319 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 25 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 25 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 15588 sent, 13913 reached their opponent, 2289 virtual hits (16.5% of those reached).

## Melee bench: F06

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3433086. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 46 over 2 battles (23.0 per battle, most in one battle 24). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.4 | 92.9 | 57 / 70 | 1.64 | 21.8% | 13231 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 21.8% | 57 |
| jekl.StoneGhost 0.7 | 2.0 | 14.5% | 5 |
| origin.SleepSiphon 1.7b | 3.0 | 13.2% | 6 |
| pe.minimelee.SandboxMiniMelee 1.1 | 4.0 | 10.9% | 1 |
| mld.Wisdom 1.0 | 5.0 | 8.7% | 0 |
| gg.Wolverine 2.0 | 6.5 | 8.0% | 1 |
| ers.nano.hawk.HawkLA 3.0m | 7.0 | 7.2% | 0 |
| DBall.NUKE 0.1 | 8.0 | 6.7% | 0 |
| spinnercat.Omen 1.0 | 8.5 | 6.3% | 0 |
| sample.Fire 1.0 | 10.0 | 2.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.4 | 91.4 | 30 / 35 | 6555 |
| 2 | 1 | 72.4 | 94.3 | 27 / 35 | 6676 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| jekl.StoneGhost 0.7 | 27 | 89% |
| origin.SleepSiphon 1.7b | 20 | 100% |
| pe.minimelee.SandboxMiniMelee 1.1 | 5 | 100% |
| gg.Wolverine 2.0 | 3 | 100% |
| ers.nano.hawk.HawkLA 3.0m | 2 | 100% |
| mld.Wisdom 1.0 | 2 | 100% |
| DBall.NUKE 0.1 | 1 | 100% |

Hadur died in 13 of 70 rounds, at a mean tick of 707. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| jekl.StoneGhost 0.7 | 6 | 46% | 26 |
| origin.SleepSiphon 1.7b | 2 | 15% | 19 |
| pe.minimelee.SandboxMiniMelee 1.1 | 2 | 15% | 9 |
| mld.Wisdom 1.0 | 1 | 8% | 7 |
| ers.nano.hawk.HawkLA 3.0m | 1 | 8% | 4 |
| gg.Wolverine 2.0 | 1 | 8% | 3 |
| DBall.NUKE 0.1 | 0 | 0% | 2 |

Posture (Hadur's M records, 70 rounds): 48272 melee ticks, 16862 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 41 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 41 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 14459 sent, 12802 reached their opponent, 3082 virtual hits (24.1% of those reached).

## Melee bench: F07

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2800487. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 54 over 2 battles (27.0 per battle, most in one battle 29). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 75.0 | 96.5 | 55 / 70 | 1.31 | 23.2% | 15781 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 23.2% | 55 |
| rtk.Tachikoma 1.0 | 2.5 | 15.7% | 7 |
| rsalesc.melee.Monk 0.3.6c | 2.5 | 16.0% | 6 |
| oog.melee.CapuletDroid 1.1 | 4.0 | 11.0% | 0 |
| franzor.Lizt 1.3.1 | 5.0 | 10.1% | 1 |
| exauge.GateKeeper 1.1.121g | 6.5 | 8.0% | 1 |
| lrem.micro.MoggFanatic 0.2 | 6.5 | 8.1% | 0 |
| skm.PateranBotlock2 1.0 | 8.0 | 4.3% | 0 |
| sample.Target 1.0 | 9.0 | 2.4% | 0 |
| drd.Dreadknoght 0.9 | 10.0 | 1.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.6 | 96.2 | 26 / 35 | 7530 |
| 2 | 1 | 75.4 | 96.8 | 29 / 35 | 8251 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rtk.Tachikoma 1.0 | 31 | 81% |
| rsalesc.melee.Monk 0.3.6c | 20 | 85% |
| franzor.Lizt 1.3.1 | 7 | 86% |
| oog.melee.CapuletDroid 1.1 | 7 | 100% |
| exauge.GateKeeper 1.1.121g | 1 | 0% |

Hadur died in 15 of 70 rounds, at a mean tick of 1341. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rtk.Tachikoma 1.0 | 9 | 60% | 31 |
| rsalesc.melee.Monk 0.3.6c | 4 | 27% | 26 |
| exauge.GateKeeper 1.1.121g | 1 | 7% | 3 |
| franzor.Lizt 1.3.1 | 1 | 7% | 1 |
| oog.melee.CapuletDroid 1.1 | 0 | 0% | 9 |

Posture (Hadur's M records, 70 rounds): 61552 melee ticks, 45234 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 31 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 31 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 17706 sent, 16089 reached their opponent, 3163 virtual hits (19.7% of those reached).

## Melee bench: F08

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3316671. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 70 over 2 battles (35.0 per battle, most in one battle 39). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.4 | 95.9 | 56 / 70 | 1.37 | 22.0% | 12902 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 22.0% | 56 |
| tm.Yuugao 1.0 | 2.0 | 13.1% | 6 |
| Krabb.sliNk.Garm 0.9u | 3.5 | 10.8% | 4 |
| shrub.Vapour v159 | 3.5 | 12.2% | 3 |
| com.spp.robocode.MostlyHarmless 010 | 5.0 | 9.4% | 1 |
| jwst.DAD.DarkAndDarker 1.1 | 6.5 | 8.3% | 0 |
| m3thos.Eva00 1.1 | 6.5 | 8.3% | 0 |
| qualidafial.MajorDick 1.0.1 | 8.0 | 6.5% | 0 |
| SHAM.WOW 1.4 | 9.0 | 5.3% | 0 |
| zyx.nano.BacillusComma 1.0 | 10.0 | 4.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.7 | 97.5 | 29 / 35 | 6507 |
| 2 | 1 | 72.1 | 94.3 | 27 / 35 | 6395 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| tm.Yuugao 1.0 | 19 | 84% |
| Krabb.sliNk.Garm 0.9u | 16 | 94% |
| shrub.Vapour v159 | 14 | 79% |
| com.spp.robocode.MostlyHarmless 010 | 8 | 88% |
| jwst.DAD.DarkAndDarker 1.1 | 4 | 100% |
| m3thos.Eva00 1.1 | 2 | 100% |

Hadur died in 14 of 70 rounds, at a mean tick of 973. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| tm.Yuugao 1.0 | 4 | 29% | 24 |
| Krabb.sliNk.Garm 0.9u | 4 | 29% | 16 |
| shrub.Vapour v159 | 3 | 21% | 14 |
| com.spp.robocode.MostlyHarmless 010 | 3 | 21% | 8 |
| jwst.DAD.DarkAndDarker 1.1 | 0 | 0% | 5 |
| m3thos.Eva00 1.1 | 0 | 0% | 2 |
| SHAM.WOW 1.4 | 0 | 0% | 1 |

Posture (Hadur's M records, 70 rounds): 48718 melee ticks, 18341 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 48 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 48 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 15377 sent, 13707 reached their opponent, 2649 virtual hits (19.3% of those reached).

## Melee bench: F09

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3458326. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 39 over 2 battles (19.5 per battle, most in one battle 21). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.7 | 82.4 | 33 / 70 | 2.59 | 17.8% | 9254 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| positive.Portia 1.26e | 1.5 | 17.0% | 21 |
| hadur117.Hadur 3.27.1aa | 1.5 | 17.8% | 33 |
| kc.micro.Figment 1.0 | 3.0 | 14.1% | 7 |
| yagami.Tidus 0.11 | 4.0 | 12.2% | 3 |
| mc2.enemy.Original 0.9 | 5.5 | 9.0% | 2 |
| pedersen.Grishnakh 1.0 | 5.5 | 10.0% | 4 |
| dft.Calliope 5.6 | 7.0 | 6.3% | 0 |
| step.nanoPri 1.0 | 8.0 | 5.1% | 0 |
| robar.nano.Assertive_Melee 0.2 | 9.5 | 4.2% | 0 |
| rdm.Dueler 0.4x | 9.5 | 4.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 67.0 | 79.0 | 14 / 35 | 4773 |
| 2 | 1 | 68.5 | 85.7 | 19 / 35 | 4481 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| positive.Portia 1.26e | 18 | 67% |
| kc.micro.Figment 1.0 | 13 | 100% |
| yagami.Tidus 0.11 | 4 | 50% |
| pedersen.Grishnakh 1.0 | 4 | 100% |
| mc2.enemy.Original 0.9 | 1 | 100% |
| dft.Calliope 5.6 | 1 | 100% |

Hadur died in 37 of 70 rounds, at a mean tick of 732. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| positive.Portia 1.26e | 16 | 43% | 27 |
| kc.micro.Figment 1.0 | 7 | 19% | 22 |
| yagami.Tidus 0.11 | 5 | 14% | 8 |
| step.nanoPri 1.0 | 4 | 11% | 4 |
| mc2.enemy.Original 0.9 | 3 | 8% | 5 |
| pedersen.Grishnakh 1.0 | 1 | 3% | 2 |
| rdm.Dueler 0.4x | 1 | 3% | 1 |
| dft.Calliope 5.6 | 0 | 0% | 1 |

Posture (Hadur's M records, 70 rounds): 51127 melee ticks, 15616 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 17 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 17 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 15975 sent, 14422 reached their opponent, 2247 virtual hits (15.6% of those reached).

## Melee bench: F10

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3323170. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 41 over 2 battles (20.5 per battle, most in one battle 21). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.6 | 98.7 | 64 / 70 | 1.11 | 22.8% | 14103 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 22.8% | 64 |
| DTF.Kludgy 1.2b | 2.5 | 13.0% | 3 |
| ne.Chimera 1.2 | 2.5 | 13.1% | 1 |
| ejb.Polaris 1.0.1 | 4.0 | 11.8% | 2 |
| tvv.micro.Antares 1.1.1 | 5.0 | 10.4% | 0 |
| vStar.RAFzilla 2.15 | 6.0 | 9.3% | 0 |
| kurios.DOSexe .9b | 8.0 | 5.4% | 0 |
| sam.Samspin 1.0 | 8.0 | 5.3% | 0 |
| donjezza.Muncho 1.0 | 9.0 | 4.6% | 0 |
| Grystrion.RandomTrackerNOREV 1.0 | 9.0 | 4.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.7 | 98.7 | 33 / 35 | 7043 |
| 2 | 1 | 73.6 | 98.7 | 31 / 35 | 7060 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| DTF.Kludgy 1.2b | 24 | 88% |
| ne.Chimera 1.2 | 20 | 100% |
| ejb.Polaris 1.0.1 | 12 | 83% |
| vStar.RAFzilla 2.15 | 6 | 100% |
| tvv.micro.Antares 1.1.1 | 5 | 100% |
| kurios.DOSexe .9b | 1 | 100% |
| donjezza.Muncho 1.0 | 1 | 100% |

Hadur died in 6 of 70 rounds, at a mean tick of 991. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| DTF.Kludgy 1.2b | 3 | 50% | 19 |
| ejb.Polaris 1.0.1 | 2 | 33% | 10 |
| tvv.micro.Antares 1.1.1 | 1 | 17% | 7 |
| ne.Chimera 1.2 | 0 | 0% | 17 |
| kurios.DOSexe .9b | 0 | 0% | 6 |
| vStar.RAFzilla 2.15 | 0 | 0% | 5 |
| donjezza.Muncho 1.0 | 0 | 0% | 3 |
| sam.Samspin 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 70 rounds): 47190 melee ticks, 18437 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 40 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 40 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 15104 sent, 13435 reached their opponent, 2566 virtual hits (19.1% of those reached).

## Melee bench: F11

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3884252. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 25 over 2 battles (12.5 per battle, most in one battle 15). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.5 | 88.9 | 40 / 70 | 2.00 | 19.4% | 10603 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 19.4% | 40 |
| rz.Aleph 0.34 | 2.0 | 16.1% | 17 |
| cx.mini.Nimrod 0.55 | 3.0 | 12.9% | 5 |
| djc.DynaBot 0.1.1 | 4.5 | 10.6% | 4 |
| rdt199.Warlord 0.73 | 4.5 | 10.2% | 4 |
| br2.MobyDickBot 1.6 | 6.0 | 7.8% | 0 |
| KiraNL.Chupacabra 0.4 | 7.0 | 7.2% | 0 |
| uji.YellohFellah 1.0 | 8.0 | 6.5% | 0 |
| jeremyreeder.Vincent 2011.12.09 | 9.0 | 5.1% | 0 |
| stelo.MirrorNano 1.3 | 10.0 | 4.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.5 | 89.2 | 20 / 35 | 5147 |
| 2 | 1 | 69.5 | 88.6 | 20 / 35 | 5456 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rz.Aleph 0.34 | 27 | 74% |
| rdt199.Warlord 0.73 | 8 | 100% |
| cx.mini.Nimrod 0.55 | 7 | 57% |
| djc.DynaBot 0.1.1 | 5 | 60% |
| uji.YellohFellah 1.0 | 2 | 100% |
| br2.MobyDickBot 1.6 | 2 | 100% |
| jeremyreeder.Vincent 2011.12.09 | 1 | 100% |

Hadur died in 30 of 70 rounds, at a mean tick of 878. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rz.Aleph 0.34 | 11 | 37% | 26 |
| cx.mini.Nimrod 0.55 | 9 | 30% | 14 |
| djc.DynaBot 0.1.1 | 5 | 17% | 9 |
| rdt199.Warlord 0.73 | 3 | 10% | 11 |
| KiraNL.Chupacabra 0.4 | 1 | 3% | 2 |
| stelo.MirrorNano 1.3 | 1 | 3% | 1 |
| br2.MobyDickBot 1.6 | 0 | 0% | 4 |
| uji.YellohFellah 1.0 | 0 | 0% | 3 |

Posture (Hadur's M records, 70 rounds): 54416 melee ticks, 18475 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 40 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 40 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 16640 sent, 15080 reached their opponent, 2198 virtual hits (14.6% of those reached).

## Melee bench: F12

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3604921. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 42 over 2 battles (21.0 per battle, most in one battle 23). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.5 | 85.2 | 45 / 70 | 2.33 | 18.9% | 9816 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 18.9% | 45 |
| bts.wiki.RipCurl 0.9b | 2.0 | 14.0% | 10 |
| darkcanuck.Leon 1.01 | 3.5 | 12.3% | 7 |
| nat.PallasHawk 1.0 | 3.5 | 12.7% | 5 |
| brainfade.melee.Genghis 0.36 | 5.5 | 9.4% | 2 |
| jrm.Test0 1.0 | 5.5 | 8.6% | 1 |
| cs.sheldor.Talon 1.1 | 7.5 | 6.9% | 0 |
| jp.Perpy 16.0 | 7.5 | 6.7% | 0 |
| stuff.Vlad 0.1 | 9.0 | 5.7% | 0 |
| jaybot.bots.Oddball 4.0 | 10.0 | 4.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.7 | 89.2 | 24 / 35 | 5145 |
| 2 | 1 | 67.2 | 81.3 | 21 / 35 | 4671 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| bts.wiki.RipCurl 0.9b | 18 | 94% |
| nat.PallasHawk 1.0 | 13 | 85% |
| darkcanuck.Leon 1.01 | 10 | 80% |
| jrm.Test0 1.0 | 3 | 100% |
| jaybot.bots.Oddball 4.0 | 2 | 100% |
| stuff.Vlad 0.1 | 2 | 100% |
| brainfade.melee.Genghis 0.36 | 1 | 100% |
| cs.sheldor.Talon 1.1 | 1 | 100% |

Hadur died in 25 of 70 rounds, at a mean tick of 614. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| nat.PallasHawk 1.0 | 7 | 28% | 19 |
| bts.wiki.RipCurl 0.9b | 6 | 24% | 18 |
| darkcanuck.Leon 1.01 | 4 | 16% | 11 |
| jrm.Test0 1.0 | 4 | 16% | 7 |
| cs.sheldor.Talon 1.1 | 2 | 8% | 3 |
| jaybot.bots.Oddball 4.0 | 1 | 4% | 4 |
| brainfade.melee.Genghis 0.36 | 1 | 4% | 3 |
| stuff.Vlad 0.1 | 0 | 0% | 3 |
| jp.Perpy 16.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 70 rounds): 41611 melee ticks, 14890 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 55 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 55 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 13952 sent, 12212 reached their opponent, 2137 virtual hits (17.5% of those reached).

