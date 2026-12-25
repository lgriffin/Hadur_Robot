# Bench suite: mb12.txt

## Melee bench: F01

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3959422. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 51 over 2 battles (25.5 per battle, most in one battle 32). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.9 | 91.0 | 43 / 70 | 1.81 | 20.2% | 12699 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 20.2% | 43 |
| voidious.Diamond 1.8.28 | 2.0 | 18.1% | 21 |
| sgp.JollyNinja 3.53 | 3.0 | 11.5% | 4 |
| simonton.nano.WeekendObsession_Melee 1.0 | 4.0 | 10.7% | 1 |
| lorneswork.Predator 1.0 | 5.5 | 9.1% | 0 |
| mz.MicroGodMelee 1 | 5.5 | 9.5% | 1 |
| adt.Ar2 1.0 | 7.0 | 8.1% | 0 |
| kawigi.sbf.FloodSonnet 0.9 | 8.0 | 6.0% | 0 |
| skm.butterfly 1.0 | 9.5 | 3.7% | 0 |
| mym.EdgeStalker 1.0 | 9.5 | 3.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.8 | 89.8 | 21 / 35 | 6509 |
| 2 | 1 | 71.0 | 92.1 | 22 / 35 | 6190 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| voidious.Diamond 1.8.28 | 44 | 68% |
| sgp.JollyNinja 3.53 | 8 | 88% |
| simonton.nano.WeekendObsession_Melee 1.0 | 3 | 100% |
| lorneswork.Predator 1.0 | 2 | 100% |
| mz.MicroGodMelee 1 | 2 | 50% |

Hadur died in 27 of 70 rounds, at a mean tick of 1276. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| voidious.Diamond 1.8.28 | 14 | 52% | 46 |
| simonton.nano.WeekendObsession_Melee 1.0 | 4 | 15% | 6 |
| lorneswork.Predator 1.0 | 3 | 11% | 5 |
| sgp.JollyNinja 3.53 | 2 | 7% | 7 |
| adt.Ar2 1.0 | 2 | 7% | 2 |
| mz.MicroGodMelee 1 | 1 | 4% | 2 |
| mym.EdgeStalker 1.0 | 1 | 4% | 1 |
| kawigi.sbf.FloodSonnet 0.9 | 0 | 0% | 1 |

Posture (Hadur's M records, 70 rounds): 47148 melee ticks, 94206 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 40 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 40 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 14294 sent, 12641 reached their opponent, 2514 virtual hits (19.9% of those reached).

## Melee bench: F02

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3540776. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 30 over 2 battles (15.0 per battle, most in one battle 18). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.1 | 89.7 | 42 / 70 | 1.93 | 20.6% | 12726 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 20.6% | 42 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 2.0 | 14.6% | 14 |
| pulsar.PulsarMax 0.8.9 | 3.0 | 13.3% | 9 |
| lrem.micro.SpikeSoldier 0.4 | 4.0 | 10.9% | 0 |
| com.cohesiva.robocode.ManOwaR 1.0 | 5.0 | 10.0% | 2 |
| fnc.bandit.Bandit 5.2.0 | 6.0 | 8.6% | 1 |
| sch.Simone 0.3d | 7.5 | 7.1% | 0 |
| Noran.BitchingElk 0.054 | 7.5 | 7.4% | 1 |
| stelo.PatternRobot 1.0 | 9.0 | 4.3% | 1 |
| fullsail.SweetTea 1.1 | 10.0 | 3.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.8 | 88.6 | 22 / 35 | 6364 |
| 2 | 1 | 71.4 | 90.8 | 20 / 35 | 6362 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| pulsar.PulsarMax 0.8.9 | 20 | 65% |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 17 | 65% |
| Noran.BitchingElk 0.054 | 5 | 100% |
| lrem.micro.SpikeSoldier 0.4 | 5 | 100% |
| com.cohesiva.robocode.ManOwaR 1.0 | 4 | 50% |
| fnc.bandit.Bandit 5.2.0 | 3 | 100% |
| sch.Simone 0.3d | 3 | 100% |

Hadur died in 29 of 70 rounds, at a mean tick of 974. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pulsar.PulsarMax 0.8.9 | 12 | 41% | 23 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 10 | 34% | 23 |
| lrem.micro.SpikeSoldier 0.4 | 3 | 10% | 6 |
| com.cohesiva.robocode.ManOwaR 1.0 | 2 | 7% | 5 |
| fnc.bandit.Bandit 5.2.0 | 1 | 3% | 4 |
| stelo.PatternRobot 1.0 | 1 | 3% | 1 |
| Noran.BitchingElk 0.054 | 0 | 0% | 6 |
| sch.Simone 0.3d | 0 | 0% | 2 |

Posture (Hadur's M records, 69 rounds): 55550 melee ticks, 16459 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 24 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (69 rounds): longest scan gap while four or more were alive 24 ticks (69 rounds over 8); rounds whose longest gap at any count was over 8: 69; robots dropped as dead without a death event: 0.

Targeting waves (69 rounds): 18569 sent, 16993 reached their opponent, 2922 virtual hits (17.2% of those reached).

## Melee bench: F03

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2555835. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 47 over 2 battles (23.5 per battle, most in one battle 24). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.8 | 96.8 | 65 / 70 | 1.29 | 23.2% | 16088 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 23.2% | 65 |
| kawigi.nano.Lib 1.0 | 2.5 | 12.4% | 1 |
| radnor.DoctorBob 1.42 | 2.5 | 13.0% | 1 |
| vuen.Cake 2.51 | 4.0 | 12.2% | 2 |
| adt.Ar1 2.1 | 5.5 | 7.8% | 0 |
| urdos.URDOS 1.3 | 6.0 | 7.8% | 0 |
| oa.weak.FlyMk1 0.1 | 6.5 | 7.1% | 1 |
| ghent.ArthurPanzergon 1.0.0 | 8.0 | 6.2% | 0 |
| de.simpleworks.robocode.bots.swiBot 1.0 | 9.0 | 5.6% | 0 |
| bwbaugh.nano.Tirunculus 0.0.0a | 10.0 | 4.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.5 | 95.6 | 32 / 35 | 7973 |
| 2 | 1 | 74.0 | 98.1 | 33 / 35 | 8115 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| radnor.DoctorBob 1.42 | 29 | 100% |
| vuen.Cake 2.51 | 23 | 96% |
| kawigi.nano.Lib 1.0 | 8 | 100% |
| oa.weak.FlyMk1 0.1 | 6 | 83% |
| de.simpleworks.robocode.bots.swiBot 1.0 | 1 | 100% |

Hadur died in 5 of 70 rounds, at a mean tick of 638. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| vuen.Cake 2.51 | 2 | 40% | 23 |
| kawigi.nano.Lib 1.0 | 1 | 20% | 12 |
| oa.weak.FlyMk1 0.1 | 1 | 20% | 5 |
| bwbaugh.nano.Tirunculus 0.0.0a | 1 | 20% | 1 |
| radnor.DoctorBob 1.42 | 0 | 0% | 20 |
| de.simpleworks.robocode.bots.swiBot 1.0 | 0 | 0% | 2 |
| ghent.ArthurPanzergon 1.0.0 | 0 | 0% | 1 |
| adt.Ar1 2.1 | 0 | 0% | 1 |
| urdos.URDOS 1.3 | 0 | 0% | 1 |

Posture (Hadur's M records, 70 rounds): 41229 melee ticks, 12393 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 59 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 59 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 12042 sent, 10370 reached their opponent, 3276 virtual hits (31.6% of those reached).

## Melee bench: F04

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2561683. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 39 over 2 battles (19.5 per battle, most in one battle 25). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.7 | 88.9 | 24 / 70 | 2.00 | 19.6% | 13420 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 21.2% | 40 |
| hadur117.Hadur 3.27.1aa | 2.0 | 19.6% | 24 |
| apc.LeeroyJenkins2 1.0 | 3.0 | 13.3% | 3 |
| TNT.TNT 0.99.1 | 4.0 | 11.0% | 3 |
| josago.Jorgito 0.16 | 5.0 | 8.6% | 0 |
| css.Delitioner 0.11 | 6.0 | 7.4% | 0 |
| rampancy.Durandal 2.1d | 7.0 | 6.0% | 0 |
| tj.zombie1n 1.0.1 | 8.0 | 5.1% | 0 |
| spin.Bugstard 0.012b | 9.0 | 4.1% | 0 |
| sp.Nanos.Ember 1.1 | 10.0 | 3.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 70.6 | 88.3 | 11 / 35 | 6781 |
| 2 | 2 | 70.9 | 89.5 | 13 / 35 | 6639 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 44 | 30% |
| apc.LeeroyJenkins2 1.0 | 8 | 100% |
| TNT.TNT 0.99.1 | 2 | 100% |
| css.Delitioner 0.11 | 1 | 100% |

Hadur died in 46 of 70 rounds, at a mean tick of 1863. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 35 | 76% | 50 |
| apc.LeeroyJenkins2 1.0 | 6 | 13% | 10 |
| TNT.TNT 0.99.1 | 4 | 9% | 8 |
| css.Delitioner 0.11 | 1 | 2% | 1 |
| josago.Jorgito 0.16 | 0 | 0% | 1 |

Posture (Hadur's M records, 70 rounds): 66534 melee ticks, 81106 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 43 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 43 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 19376 sent, 17731 reached their opponent, 2671 virtual hits (15.1% of those reached).

## Melee bench: F05

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2928846. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 66 over 2 battles (33.0 per battle, most in one battle 38). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.8 | 83.2 | 22 / 70 | 2.51 | 17.6% | 10508 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 17.6% | 22 |
| cb.fire.Firestarter 2.0f | 2.5 | 16.3% | 22 |
| justin.DemonicRage 3.4 | 2.5 | 16.6% | 18 |
| wompi.Numbat 2.1 | 4.0 | 12.6% | 6 |
| axeBots.HataMoto 3.09 | 5.0 | 9.4% | 1 |
| ms.Ares 0.19 | 6.0 | 8.7% | 1 |
| supersample.SuperBoxBot 1.0 | 7.0 | 5.7% | 0 |
| davidalves.net.DuelistMicroMelee 1.4 | 8.5 | 4.7% | 0 |
| Queens_teamrobot.UltraRazor 1.0 | 9.0 | 4.4% | 0 |
| GarmBox.Oranges 1.0 | 9.5 | 4.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 67.5 | 81.9 | 10 / 35 | 5156 |
| 2 | 1 | 68.1 | 84.4 | 12 / 35 | 5352 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| justin.DemonicRage 3.4 | 18 | 72% |
| cb.fire.Firestarter 2.0f | 16 | 44% |
| wompi.Numbat 2.1 | 4 | 25% |
| axeBots.HataMoto 3.09 | 1 | 100% |

Hadur died in 48 of 70 rounds, at a mean tick of 1120. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| cb.fire.Firestarter 2.0f | 23 | 48% | 30 |
| justin.DemonicRage 3.4 | 10 | 21% | 22 |
| wompi.Numbat 2.1 | 8 | 17% | 9 |
| axeBots.HataMoto 3.09 | 3 | 6% | 4 |
| ms.Ares 0.19 | 2 | 4% | 3 |
| Queens_teamrobot.UltraRazor 1.0 | 1 | 2% | 1 |
| GarmBox.Oranges 1.0 | 1 | 2% | 1 |

Posture (Hadur's M records, 70 rounds): 55208 melee ticks, 35301 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 40 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 40 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 15887 sent, 14159 reached their opponent, 2500 virtual hits (17.7% of those reached).

## Melee bench: F06

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3348092. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 37 over 2 battles (18.5 per battle, most in one battle 21). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.5 | 95.1 | 62 / 70 | 1.44 | 22.7% | 13815 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 22.7% | 62 |
| origin.SleepSiphon 1.7b | 2.5 | 12.7% | 3 |
| jekl.StoneGhost 0.7 | 3.0 | 13.3% | 4 |
| pe.minimelee.SandboxMiniMelee 1.1 | 3.5 | 12.0% | 0 |
| mld.Wisdom 1.0 | 5.0 | 10.1% | 1 |
| gg.Wolverine 2.0 | 6.0 | 8.8% | 0 |
| ers.nano.hawk.HawkLA 3.0m | 7.0 | 6.9% | 1 |
| DBall.NUKE 0.1 | 8.0 | 5.6% | 0 |
| spinnercat.Omen 1.0 | 9.0 | 4.9% | 0 |
| sample.Fire 1.0 | 10.0 | 3.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.1 | 96.5 | 33 / 35 | 7122 |
| 2 | 1 | 72.9 | 93.7 | 29 / 35 | 6693 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| origin.SleepSiphon 1.7b | 26 | 96% |
| jekl.StoneGhost 0.7 | 25 | 100% |
| pe.minimelee.SandboxMiniMelee 1.1 | 7 | 100% |
| ers.nano.hawk.HawkLA 3.0m | 3 | 100% |
| mld.Wisdom 1.0 | 2 | 50% |
| gg.Wolverine 2.0 | 1 | 100% |

Hadur died in 9 of 70 rounds, at a mean tick of 821. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| origin.SleepSiphon 1.7b | 2 | 22% | 21 |
| pe.minimelee.SandboxMiniMelee 1.1 | 2 | 22% | 10 |
| ers.nano.hawk.HawkLA 3.0m | 2 | 22% | 6 |
| mld.Wisdom 1.0 | 2 | 22% | 6 |
| jekl.StoneGhost 0.7 | 0 | 0% | 20 |
| DBall.NUKE 0.1 | 0 | 0% | 3 |
| gg.Wolverine 2.0 | 0 | 0% | 3 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 70 rounds): 46941 melee ticks, 20043 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 38 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 38 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 14152 sent, 12522 reached their opponent, 2980 virtual hits (23.8% of those reached).

## Melee bench: F07

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3871388. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 39 over 2 battles (19.5 per battle, most in one battle 27). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 75.2 | 97.0 | 56 / 70 | 1.27 | 23.4% | 16016 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 23.4% | 56 |
| rsalesc.melee.Monk 0.3.6c | 2.5 | 16.4% | 6 |
| rtk.Tachikoma 1.0 | 2.5 | 16.0% | 6 |
| franzor.Lizt 1.3.1 | 4.5 | 10.1% | 1 |
| oog.melee.CapuletDroid 1.1 | 4.5 | 10.4% | 1 |
| exauge.GateKeeper 1.1.121g | 6.5 | 7.6% | 0 |
| lrem.micro.MoggFanatic 0.2 | 6.5 | 7.9% | 0 |
| skm.PateranBotlock2 1.0 | 8.0 | 4.1% | 0 |
| sample.Target 1.0 | 9.0 | 2.4% | 0 |
| drd.Dreadknoght 0.9 | 10.0 | 1.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 75.4 | 97.1 | 28 / 35 | 8225 |
| 2 | 1 | 75.0 | 96.8 | 28 / 35 | 7791 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rtk.Tachikoma 1.0 | 39 | 87% |
| rsalesc.melee.Monk 0.3.6c | 18 | 78% |
| oog.melee.CapuletDroid 1.1 | 8 | 88% |
| franzor.Lizt 1.3.1 | 2 | 50% |

Hadur died in 14 of 70 rounds, at a mean tick of 1376. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rtk.Tachikoma 1.0 | 6 | 43% | 39 |
| rsalesc.melee.Monk 0.3.6c | 6 | 43% | 25 |
| oog.melee.CapuletDroid 1.1 | 1 | 7% | 5 |
| franzor.Lizt 1.3.1 | 1 | 7% | 0 |

Posture (Hadur's M records, 70 rounds): 60707 melee ticks, 41292 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 34 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 34 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 17435 sent, 15814 reached their opponent, 3362 virtual hits (21.3% of those reached).

## Melee bench: F08

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3674133. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 54 over 2 battles (27.0 per battle, most in one battle 32). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.8 | 93.2 | 51 / 70 | 1.61 | 21.4% | 12789 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 21.4% | 51 |
| tm.Yuugao 1.0 | 2.5 | 13.4% | 6 |
| Krabb.sliNk.Garm 0.9u | 3.0 | 12.3% | 8 |
| shrub.Vapour v159 | 3.5 | 12.1% | 4 |
| m3thos.Eva00 1.1 | 5.5 | 8.3% | 0 |
| com.spp.robocode.MostlyHarmless 010 | 5.5 | 9.3% | 0 |
| qualidafial.MajorDick 1.0.1 | 7.5 | 6.5% | 0 |
| jwst.DAD.DarkAndDarker 1.1 | 7.5 | 7.4% | 1 |
| zyx.nano.BacillusComma 1.0 | 9.5 | 5.0% | 0 |
| SHAM.WOW 1.4 | 9.5 | 4.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.3 | 92.7 | 24 / 35 | 6301 |
| 2 | 1 | 72.2 | 93.7 | 27 / 35 | 6488 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| Krabb.sliNk.Garm 0.9u | 20 | 70% |
| shrub.Vapour v159 | 13 | 92% |
| com.spp.robocode.MostlyHarmless 010 | 11 | 100% |
| tm.Yuugao 1.0 | 11 | 91% |
| m3thos.Eva00 1.1 | 2 | 100% |
| qualidafial.MajorDick 1.0.1 | 1 | 100% |
| SHAM.WOW 1.4 | 1 | 100% |

Hadur died in 19 of 70 rounds, at a mean tick of 886. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| Krabb.sliNk.Garm 0.9u | 8 | 42% | 20 |
| tm.Yuugao 1.0 | 4 | 21% | 19 |
| shrub.Vapour v159 | 4 | 21% | 15 |
| m3thos.Eva00 1.1 | 2 | 11% | 3 |
| jwst.DAD.DarkAndDarker 1.1 | 1 | 5% | 5 |
| com.spp.robocode.MostlyHarmless 010 | 0 | 0% | 5 |
| qualidafial.MajorDick 1.0.1 | 0 | 0% | 1 |
| SHAM.WOW 1.4 | 0 | 0% | 1 |

Posture (Hadur's M records, 70 rounds): 50267 melee ticks, 15416 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 71 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 71 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 15711 sent, 14127 reached their opponent, 2767 virtual hits (19.6% of those reached).

## Melee bench: F09

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3024606. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 31 over 2 battles (15.5 per battle, most in one battle 18). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.9 | 83.7 | 34 / 70 | 2.47 | 18.2% | 10028 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 18.2% | 34 |
| positive.Portia 1.26e | 2.0 | 15.6% | 20 |
| kc.micro.Figment 1.0 | 3.0 | 13.8% | 5 |
| yagami.Tidus 0.11 | 4.0 | 10.4% | 1 |
| mc2.enemy.Original 0.9 | 5.5 | 10.0% | 3 |
| pedersen.Grishnakh 1.0 | 5.5 | 9.7% | 5 |
| dft.Calliope 5.6 | 7.0 | 7.6% | 2 |
| step.nanoPri 1.0 | 8.0 | 6.0% | 0 |
| rdm.Dueler 0.4x | 9.5 | 4.1% | 0 |
| robar.nano.Assertive_Melee 0.2 | 9.5 | 4.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 66.3 | 78.7 | 14 / 35 | 4789 |
| 2 | 1 | 69.6 | 88.6 | 20 / 35 | 5239 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kc.micro.Figment 1.0 | 16 | 94% |
| positive.Portia 1.26e | 15 | 67% |
| pedersen.Grishnakh 1.0 | 4 | 50% |
| mc2.enemy.Original 0.9 | 4 | 75% |
| yagami.Tidus 0.11 | 4 | 100% |
| dft.Calliope 5.6 | 1 | 0% |

Hadur died in 36 of 70 rounds, at a mean tick of 769. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| positive.Portia 1.26e | 10 | 28% | 21 |
| mc2.enemy.Original 0.9 | 8 | 22% | 12 |
| pedersen.Grishnakh 1.0 | 6 | 17% | 8 |
| kc.micro.Figment 1.0 | 5 | 14% | 16 |
| yagami.Tidus 0.11 | 3 | 8% | 9 |
| dft.Calliope 5.6 | 2 | 6% | 2 |
| rdm.Dueler 0.4x | 1 | 3% | 1 |
| step.nanoPri 1.0 | 1 | 3% | 1 |

Posture (Hadur's M records, 70 rounds): 50641 melee ticks, 17541 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 41 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 41 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 16020 sent, 14440 reached their opponent, 2349 virtual hits (16.3% of those reached).

## Melee bench: F10

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3125461. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 40 over 2 battles (20.0 per battle, most in one battle 21). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.4 | 97.9 | 61 / 70 | 1.19 | 22.6% | 14139 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 22.6% | 61 |
| DTF.Kludgy 1.2b | 2.5 | 13.9% | 3 |
| ne.Chimera 1.2 | 2.5 | 13.5% | 3 |
| ejb.Polaris 1.0.1 | 4.0 | 11.8% | 2 |
| tvv.micro.Antares 1.1.1 | 5.5 | 9.3% | 0 |
| vStar.RAFzilla 2.15 | 5.5 | 9.6% | 0 |
| sam.Samspin 1.0 | 8.0 | 5.1% | 0 |
| kurios.DOSexe .9b | 8.0 | 5.0% | 0 |
| donjezza.Muncho 1.0 | 8.5 | 4.6% | 1 |
| Grystrion.RandomTrackerNOREV 1.0 | 9.5 | 4.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.3 | 96.5 | 28 / 35 | 7094 |
| 2 | 1 | 73.6 | 99.4 | 33 / 35 | 7045 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| DTF.Kludgy 1.2b | 24 | 96% |
| ne.Chimera 1.2 | 23 | 87% |
| ejb.Polaris 1.0.1 | 11 | 82% |
| donjezza.Muncho 1.0 | 3 | 67% |
| vStar.RAFzilla 2.15 | 3 | 100% |
| tvv.micro.Antares 1.1.1 | 2 | 100% |
| kurios.DOSexe .9b | 2 | 100% |

Hadur died in 9 of 70 rounds, at a mean tick of 885. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| ne.Chimera 1.2 | 3 | 33% | 19 |
| DTF.Kludgy 1.2b | 2 | 22% | 23 |
| ejb.Polaris 1.0.1 | 2 | 22% | 14 |
| vStar.RAFzilla 2.15 | 1 | 11% | 5 |
| donjezza.Muncho 1.0 | 1 | 11% | 2 |
| kurios.DOSexe .9b | 0 | 0% | 4 |
| tvv.micro.Antares 1.1.1 | 0 | 0% | 3 |

Posture (Hadur's M records, 70 rounds): 47915 melee ticks, 18981 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 79 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 79 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 15116 sent, 13525 reached their opponent, 2801 virtual hits (20.7% of those reached).

## Melee bench: F11

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3093760. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 29 over 2 battles (14.5 per battle, most in one battle 17). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.1 | 88.6 | 36 / 70 | 2.03 | 19.2% | 10310 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 19.2% | 36 |
| rz.Aleph 0.34 | 2.0 | 16.4% | 17 |
| cx.mini.Nimrod 0.55 | 3.0 | 12.6% | 8 |
| djc.DynaBot 0.1.1 | 4.0 | 10.1% | 2 |
| rdt199.Warlord 0.73 | 6.0 | 8.9% | 3 |
| br2.MobyDickBot 1.6 | 6.0 | 8.5% | 1 |
| KiraNL.Chupacabra 0.4 | 6.5 | 8.3% | 0 |
| uji.YellohFellah 1.0 | 7.5 | 7.1% | 3 |
| stelo.MirrorNano 1.3 | 9.5 | 4.3% | 0 |
| jeremyreeder.Vincent 2011.12.09 | 9.5 | 4.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 67.4 | 84.8 | 13 / 35 | 4770 |
| 2 | 1 | 70.8 | 92.4 | 23 / 35 | 5540 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rz.Aleph 0.34 | 24 | 71% |
| djc.DynaBot 0.1.1 | 7 | 86% |
| cx.mini.Nimrod 0.55 | 6 | 83% |
| rdt199.Warlord 0.73 | 4 | 50% |
| uji.YellohFellah 1.0 | 4 | 75% |
| br2.MobyDickBot 1.6 | 4 | 75% |

Hadur died in 34 of 70 rounds, at a mean tick of 968. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rz.Aleph 0.34 | 14 | 41% | 32 |
| rdt199.Warlord 0.73 | 5 | 15% | 8 |
| cx.mini.Nimrod 0.55 | 3 | 9% | 8 |
| djc.DynaBot 0.1.1 | 3 | 9% | 8 |
| br2.MobyDickBot 1.6 | 3 | 9% | 5 |
| uji.YellohFellah 1.0 | 2 | 6% | 5 |
| stelo.MirrorNano 1.3 | 2 | 6% | 2 |
| jeremyreeder.Vincent 2011.12.09 | 1 | 3% | 1 |
| KiraNL.Chupacabra 0.4 | 1 | 3% | 1 |

Posture (Hadur's M records, 70 rounds): 54195 melee ticks, 20806 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 42 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 42 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 16694 sent, 15041 reached their opponent, 2112 virtual hits (14.0% of those reached).

## Melee bench: F12

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2439923. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 57 over 2 battles (28.5 per battle, most in one battle 34). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.5 | 86.7 | 43 / 70 | 2.20 | 18.9% | 9601 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 18.9% | 43 |
| bts.wiki.RipCurl 0.9b | 2.0 | 14.1% | 11 |
| darkcanuck.Leon 1.01 | 3.5 | 12.2% | 7 |
| nat.PallasHawk 1.0 | 3.5 | 12.3% | 6 |
| brainfade.melee.Genghis 0.36 | 5.0 | 10.2% | 1 |
| jrm.Test0 1.0 | 6.0 | 8.2% | 0 |
| cs.sheldor.Talon 1.1 | 7.5 | 6.7% | 1 |
| jp.Perpy 16.0 | 7.5 | 6.7% | 1 |
| jaybot.bots.Oddball 4.0 | 9.5 | 5.4% | 0 |
| stuff.Vlad 0.1 | 9.5 | 5.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.3 | 85.1 | 20 / 35 | 5000 |
| 2 | 1 | 68.8 | 88.3 | 23 / 35 | 4601 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| nat.PallasHawk 1.0 | 17 | 88% |
| bts.wiki.RipCurl 0.9b | 14 | 79% |
| darkcanuck.Leon 1.01 | 9 | 67% |
| brainfade.melee.Genghis 0.36 | 6 | 100% |
| jp.Perpy 16.0 | 1 | 100% |
| stuff.Vlad 0.1 | 1 | 100% |
| cs.sheldor.Talon 1.1 | 1 | 100% |
| jaybot.bots.Oddball 4.0 | 1 | 100% |
| jrm.Test0 1.0 | 1 | 100% |

Hadur died in 27 of 70 rounds, at a mean tick of 663. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| bts.wiki.RipCurl 0.9b | 10 | 37% | 17 |
| darkcanuck.Leon 1.01 | 8 | 30% | 15 |
| nat.PallasHawk 1.0 | 4 | 15% | 20 |
| cs.sheldor.Talon 1.1 | 2 | 7% | 5 |
| brainfade.melee.Genghis 0.36 | 1 | 4% | 6 |
| jaybot.bots.Oddball 4.0 | 1 | 4% | 3 |
| jp.Perpy 16.0 | 1 | 4% | 2 |
| stuff.Vlad 0.1 | 0 | 0% | 2 |

Posture (Hadur's M records, 70 rounds): 43697 melee ticks, 11940 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 33 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 33 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 14364 sent, 12753 reached their opponent, 2252 virtual hits (17.7% of those reached).

