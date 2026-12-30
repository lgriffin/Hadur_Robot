# Bench suite: mb12.txt

## Melee bench: F01

hadur117.Hadur 3.27.1bh against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2642023. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 40 over 2 battles (20.0 per battle, most in one battle 22). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.6 | 92.9 | 44 / 70 | 1.64 | 20.7% | 12930 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bh | 1.0 | 20.7% | 44 |
| voidious.Diamond 1.8.28 | 2.0 | 18.7% | 25 |
| simonton.nano.WeekendObsession_Melee 1.0 | 3.5 | 10.9% | 0 |
| sgp.JollyNinja 3.53 | 4.5 | 10.2% | 1 |
| lorneswork.Predator 1.0 | 5.0 | 9.9% | 0 |
| mz.MicroGodMelee 1 | 5.0 | 10.0% | 0 |
| adt.Ar2 1.0 | 7.0 | 7.5% | 0 |
| kawigi.sbf.FloodSonnet 0.9 | 8.0 | 5.4% | 0 |
| skm.butterfly 1.0 | 9.0 | 4.4% | 0 |
| mym.EdgeStalker 1.0 | 10.0 | 2.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.1 | 94.0 | 25 / 35 | 6627 |
| 2 | 1 | 71.1 | 91.7 | 19 / 35 | 6303 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| voidious.Diamond 1.8.28 | 44 | 70% |
| sgp.JollyNinja 3.53 | 6 | 83% |
| simonton.nano.WeekendObsession_Melee 1.0 | 4 | 100% |
| mz.MicroGodMelee 1 | 2 | 100% |
| lorneswork.Predator 1.0 | 2 | 100% |

Hadur died in 26 of 70 rounds, at a mean tick of 1285. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| voidious.Diamond 1.8.28 | 16 | 62% | 46 |
| simonton.nano.WeekendObsession_Melee 1.0 | 5 | 19% | 9 |
| sgp.JollyNinja 3.53 | 3 | 12% | 8 |
| lorneswork.Predator 1.0 | 1 | 4% | 2 |
| adt.Ar2 1.0 | 1 | 4% | 1 |
| mz.MicroGodMelee 1 | 0 | 0% | 4 |

Posture (Hadur's M records, 70 rounds): 48082 melee ticks, 83881 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 49 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 49 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 14652 sent, 13041 reached their opponent, 2597 virtual hits (19.9% of those reached).

## Melee bench: F02

hadur117.Hadur 3.27.1bh against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2952603. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 37 over 2 battles (18.5 per battle, most in one battle 20). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.8 | 92.9 | 52 / 70 | 1.64 | 22.2% | 13860 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bh | 1.0 | 22.2% | 52 |
| pulsar.PulsarMax 0.8.9 | 2.0 | 13.6% | 8 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 3.5 | 11.9% | 4 |
| lrem.micro.SpikeSoldier 0.4 | 4.0 | 10.8% | 0 |
| com.cohesiva.robocode.ManOwaR 1.0 | 4.5 | 10.6% | 2 |
| Noran.BitchingElk 0.054 | 6.5 | 7.8% | 1 |
| fnc.bandit.Bandit 5.2.0 | 6.5 | 8.2% | 0 |
| sch.Simone 0.3d | 8.0 | 7.1% | 3 |
| stelo.PatternRobot 1.0 | 9.5 | 4.0% | 0 |
| fullsail.SweetTea 1.1 | 9.5 | 3.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.5 | 91.4 | 25 / 35 | 7043 |
| 2 | 1 | 73.1 | 94.3 | 27 / 35 | 6817 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| pulsar.PulsarMax 0.8.9 | 19 | 79% |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 12 | 92% |
| com.cohesiva.robocode.ManOwaR 1.0 | 8 | 100% |
| lrem.micro.SpikeSoldier 0.4 | 8 | 100% |
| Noran.BitchingElk 0.054 | 6 | 83% |
| sch.Simone 0.3d | 4 | 100% |
| fnc.bandit.Bandit 5.2.0 | 1 | 100% |

Hadur died in 19 of 70 rounds, at a mean tick of 941. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pulsar.PulsarMax 0.8.9 | 6 | 32% | 24 |
| lrem.micro.SpikeSoldier 0.4 | 3 | 16% | 8 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 2 | 11% | 14 |
| com.cohesiva.robocode.ManOwaR 1.0 | 2 | 11% | 11 |
| Noran.BitchingElk 0.054 | 2 | 11% | 8 |
| sch.Simone 0.3d | 2 | 11% | 3 |
| fnc.bandit.Bandit 5.2.0 | 2 | 11% | 2 |

Posture (Hadur's M records, 70 rounds): 58484 melee ticks, 15154 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 24 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 24 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 19430 sent, 17852 reached their opponent, 3200 virtual hits (17.9% of those reached).

## Melee bench: F03

hadur117.Hadur 3.27.1bh against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3652804. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 32 over 2 battles (16.0 per battle, most in one battle 18). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.5 | 95.7 | 63 / 70 | 1.39 | 22.8% | 15564 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bh | 1.0 | 22.8% | 63 |
| radnor.DoctorBob 1.42 | 2.0 | 13.9% | 4 |
| vuen.Cake 2.51 | 3.0 | 12.4% | 1 |
| kawigi.nano.Lib 1.0 | 4.0 | 12.3% | 2 |
| adt.Ar1 2.1 | 5.5 | 8.1% | 0 |
| urdos.URDOS 1.3 | 6.0 | 7.6% | 0 |
| oa.weak.FlyMk1 0.1 | 6.5 | 7.2% | 0 |
| ghent.ArthurPanzergon 1.0.0 | 8.0 | 6.5% | 0 |
| de.simpleworks.robocode.bots.swiBot 1.0 | 9.5 | 4.7% | 0 |
| bwbaugh.nano.Tirunculus 0.0.0a | 9.5 | 4.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.7 | 93.7 | 30 / 35 | 7370 |
| 2 | 1 | 74.2 | 97.8 | 33 / 35 | 8194 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| vuen.Cake 2.51 | 30 | 97% |
| radnor.DoctorBob 1.42 | 24 | 96% |
| kawigi.nano.Lib 1.0 | 6 | 100% |
| oa.weak.FlyMk1 0.1 | 3 | 100% |
| urdos.URDOS 1.3 | 1 | 100% |
| adt.Ar1 2.1 | 1 | 100% |

Hadur died in 8 of 70 rounds, at a mean tick of 680. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| radnor.DoctorBob 1.42 | 5 | 63% | 24 |
| vuen.Cake 2.51 | 1 | 13% | 29 |
| oa.weak.FlyMk1 0.1 | 1 | 13% | 6 |
| bwbaugh.nano.Tirunculus 0.0.0a | 1 | 13% | 1 |
| kawigi.nano.Lib 1.0 | 0 | 0% | 4 |
| urdos.URDOS 1.3 | 0 | 0% | 2 |
| de.simpleworks.robocode.bots.swiBot 1.0 | 0 | 0% | 1 |
| adt.Ar1 2.1 | 0 | 0% | 1 |
| ghent.ArthurPanzergon 1.0.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 70 rounds): 41699 melee ticks, 15951 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 31 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 31 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 12359 sent, 10689 reached their opponent, 3246 virtual hits (30.4% of those reached).

## Melee bench: F04

hadur117.Hadur 3.27.1bh against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2643208. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 44 over 2 battles (22.0 per battle, most in one battle 23). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.9 | 85.2 | 21 / 70 | 2.33 | 19.0% | 13540 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 21.6% | 46 |
| hadur117.Hadur 3.27.1bh | 2.0 | 19.0% | 21 |
| apc.LeeroyJenkins2 1.0 | 3.5 | 12.9% | 2 |
| TNT.TNT 0.99.1 | 3.5 | 11.2% | 1 |
| josago.Jorgito 0.16 | 5.0 | 9.0% | 0 |
| css.Delitioner 0.11 | 6.5 | 6.8% | 0 |
| tj.zombie1n 1.0.1 | 7.0 | 6.0% | 0 |
| rampancy.Durandal 2.1d | 7.5 | 5.9% | 0 |
| spin.Bugstard 0.012b | 9.5 | 3.9% | 0 |
| sp.Nanos.Ember 1.1 | 9.5 | 3.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 68.7 | 82.5 | 9 / 35 | 6296 |
| 2 | 2 | 71.1 | 87.9 | 12 / 35 | 7244 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 38 | 26% |
| apc.LeeroyJenkins2 1.0 | 7 | 86% |
| TNT.TNT 0.99.1 | 4 | 100% |
| sp.Nanos.Ember 1.1 | 1 | 100% |

Hadur died in 49 of 70 rounds, at a mean tick of 1792. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 33 | 67% | 43 |
| apc.LeeroyJenkins2 1.0 | 5 | 10% | 11 |
| TNT.TNT 0.99.1 | 5 | 10% | 10 |
| josago.Jorgito 0.16 | 3 | 6% | 3 |
| css.Delitioner 0.11 | 1 | 2% | 2 |
| sp.Nanos.Ember 1.1 | 1 | 2% | 1 |
| spin.Bugstard 0.012b | 1 | 2% | 0 |

Posture (Hadur's M records, 70 rounds): 62674 melee ticks, 70671 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 76 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 76 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 18468 sent, 16890 reached their opponent, 2703 virtual hits (16.0% of those reached).

## Melee bench: F05

hadur117.Hadur 3.27.1bh against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2655442. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 50 over 2 battles (25.0 per battle, most in one battle 31). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.6 | 84.3 | 30 / 70 | 2.41 | 18.3% | 10897 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bh | 1.0 | 18.3% | 30 |
| justin.DemonicRage 3.4 | 2.5 | 16.6% | 15 |
| cb.fire.Firestarter 2.0f | 2.5 | 16.2% | 22 |
| wompi.Numbat 2.1 | 4.0 | 12.0% | 3 |
| ms.Ares 0.19 | 5.5 | 9.3% | 0 |
| axeBots.HataMoto 3.09 | 5.5 | 8.7% | 0 |
| supersample.SuperBoxBot 1.0 | 7.0 | 5.7% | 0 |
| davidalves.net.DuelistMicroMelee 1.4 | 8.0 | 5.5% | 0 |
| GarmBox.Oranges 1.0 | 9.0 | 4.3% | 0 |
| Queens_teamrobot.UltraRazor 1.0 | 10.0 | 3.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.4 | 84.1 | 16 / 35 | 5243 |
| 2 | 1 | 68.9 | 84.4 | 14 / 35 | 5654 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| justin.DemonicRage 3.4 | 21 | 76% |
| cb.fire.Firestarter 2.0f | 15 | 47% |
| wompi.Numbat 2.1 | 6 | 83% |
| ms.Ares 0.19 | 1 | 100% |
| axeBots.HataMoto 3.09 | 1 | 100% |

Hadur died in 40 of 70 rounds, at a mean tick of 1060. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| justin.DemonicRage 3.4 | 15 | 38% | 27 |
| cb.fire.Firestarter 2.0f | 15 | 38% | 26 |
| wompi.Numbat 2.1 | 6 | 15% | 10 |
| axeBots.HataMoto 3.09 | 2 | 5% | 3 |
| ms.Ares 0.19 | 1 | 3% | 3 |
| GarmBox.Oranges 1.0 | 1 | 3% | 1 |

Posture (Hadur's M records, 70 rounds): 54038 melee ticks, 38177 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 63 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 63 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 15414 sent, 13629 reached their opponent, 2218 virtual hits (16.3% of those reached).

## Melee bench: F06

hadur117.Hadur 3.27.1bh against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2792087. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 41 over 2 battles (20.5 per battle, most in one battle 23). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.8 | 96.0 | 60 / 70 | 1.36 | 22.9% | 14166 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bh | 1.0 | 22.9% | 60 |
| jekl.StoneGhost 0.7 | 2.0 | 14.5% | 4 |
| origin.SleepSiphon 1.7b | 3.0 | 12.0% | 3 |
| pe.minimelee.SandboxMiniMelee 1.1 | 4.0 | 10.9% | 1 |
| gg.Wolverine 2.0 | 5.5 | 10.1% | 1 |
| mld.Wisdom 1.0 | 5.5 | 10.2% | 0 |
| ers.nano.hawk.HawkLA 3.0m | 8.0 | 6.0% | 1 |
| DBall.NUKE 0.1 | 8.0 | 5.4% | 0 |
| spinnercat.Omen 1.0 | 8.0 | 5.7% | 0 |
| sample.Fire 1.0 | 10.0 | 2.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.7 | 95.2 | 28 / 35 | 7230 |
| 2 | 1 | 73.9 | 96.8 | 32 / 35 | 6936 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| jekl.StoneGhost 0.7 | 32 | 94% |
| origin.SleepSiphon 1.7b | 18 | 94% |
| gg.Wolverine 2.0 | 8 | 88% |
| mld.Wisdom 1.0 | 3 | 100% |
| pe.minimelee.SandboxMiniMelee 1.1 | 2 | 100% |
| ers.nano.hawk.HawkLA 3.0m | 1 | 100% |

Hadur died in 10 of 70 rounds, at a mean tick of 723. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| jekl.StoneGhost 0.7 | 4 | 40% | 21 |
| origin.SleepSiphon 1.7b | 2 | 20% | 23 |
| gg.Wolverine 2.0 | 2 | 20% | 7 |
| pe.minimelee.SandboxMiniMelee 1.1 | 1 | 10% | 8 |
| mld.Wisdom 1.0 | 1 | 10% | 3 |
| ers.nano.hawk.HawkLA 3.0m | 0 | 0% | 6 |
| DBall.NUKE 0.1 | 0 | 0% | 1 |
| sample.Fire 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 70 rounds): 49022 melee ticks, 19027 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 17 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 17 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 14797 sent, 13201 reached their opponent, 3169 virtual hits (24.0% of those reached).

## Melee bench: F07

hadur117.Hadur 3.27.1bh against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2584278. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 56 over 2 battles (28.0 per battle, most in one battle 34). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.3 | 93.7 | 54 / 70 | 1.57 | 22.6% | 15432 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bh | 1.0 | 22.6% | 54 |
| rsalesc.melee.Monk 0.3.6c | 2.0 | 17.0% | 7 |
| rtk.Tachikoma 1.0 | 3.0 | 15.0% | 5 |
| oog.melee.CapuletDroid 1.1 | 4.0 | 10.8% | 3 |
| franzor.Lizt 1.3.1 | 5.0 | 10.3% | 1 |
| exauge.GateKeeper 1.1.121g | 6.5 | 8.3% | 0 |
| lrem.micro.MoggFanatic 0.2 | 6.5 | 7.2% | 0 |
| skm.PateranBotlock2 1.0 | 8.0 | 4.6% | 0 |
| sample.Target 1.0 | 9.0 | 2.4% | 0 |
| drd.Dreadknoght 0.9 | 10.0 | 1.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 75.1 | 95.2 | 28 / 35 | 8032 |
| 2 | 1 | 73.6 | 92.1 | 26 / 35 | 7400 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rtk.Tachikoma 1.0 | 27 | 89% |
| rsalesc.melee.Monk 0.3.6c | 21 | 81% |
| oog.melee.CapuletDroid 1.1 | 8 | 88% |
| franzor.Lizt 1.3.1 | 6 | 100% |

Hadur died in 16 of 70 rounds, at a mean tick of 1388. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rsalesc.melee.Monk 0.3.6c | 6 | 38% | 29 |
| rtk.Tachikoma 1.0 | 6 | 38% | 29 |
| oog.melee.CapuletDroid 1.1 | 2 | 13% | 6 |
| exauge.GateKeeper 1.1.121g | 2 | 13% | 4 |
| lrem.micro.MoggFanatic 0.2 | 0 | 0% | 1 |
| skm.PateranBotlock2 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 70 rounds): 58127 melee ticks, 54555 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 32 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 32 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 17174 sent, 15589 reached their opponent, 3193 virtual hits (20.5% of those reached).

## Melee bench: F08

hadur117.Hadur 3.27.1bh against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2724978. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 94 over 2 battles (47.0 per battle, most in one battle 51). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.2 | 91.9 | 52 / 70 | 1.73 | 21.0% | 12184 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bh | 1.0 | 21.0% | 52 |
| tm.Yuugao 1.0 | 2.5 | 12.1% | 6 |
| shrub.Vapour v159 | 2.5 | 12.8% | 5 |
| Krabb.sliNk.Garm 0.9u | 4.0 | 11.4% | 6 |
| com.spp.robocode.MostlyHarmless 010 | 5.0 | 9.6% | 0 |
| m3thos.Eva00 1.1 | 6.0 | 8.5% | 0 |
| jwst.DAD.DarkAndDarker 1.1 | 7.0 | 8.0% | 1 |
| SHAM.WOW 1.4 | 8.5 | 5.9% | 0 |
| qualidafial.MajorDick 1.0.1 | 8.5 | 5.8% | 0 |
| zyx.nano.BacillusComma 1.0 | 10.0 | 4.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.8 | 91.4 | 28 / 35 | 5693 |
| 2 | 1 | 71.5 | 92.4 | 24 / 35 | 6491 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| tm.Yuugao 1.0 | 18 | 78% |
| shrub.Vapour v159 | 13 | 85% |
| com.spp.robocode.MostlyHarmless 010 | 13 | 100% |
| Krabb.sliNk.Garm 0.9u | 12 | 83% |
| m3thos.Eva00 1.1 | 2 | 100% |
| jwst.DAD.DarkAndDarker 1.1 | 1 | 100% |
| qualidafial.MajorDick 1.0.1 | 1 | 100% |

Hadur died in 18 of 70 rounds, at a mean tick of 737. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| tm.Yuugao 1.0 | 7 | 39% | 22 |
| Krabb.sliNk.Garm 0.9u | 4 | 22% | 14 |
| shrub.Vapour v159 | 4 | 22% | 13 |
| com.spp.robocode.MostlyHarmless 010 | 1 | 6% | 14 |
| m3thos.Eva00 1.1 | 1 | 6% | 3 |
| zyx.nano.BacillusComma 1.0 | 1 | 6% | 1 |
| jwst.DAD.DarkAndDarker 1.1 | 0 | 0% | 2 |
| qualidafial.MajorDick 1.0.1 | 0 | 0% | 1 |

Posture (Hadur's M records, 70 rounds): 47165 melee ticks, 16735 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 49 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 49 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 15280 sent, 13617 reached their opponent, 2623 virtual hits (19.3% of those reached).

## Melee bench: F09

hadur117.Hadur 3.27.1bh against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2610496. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 47 over 2 battles (23.5 per battle, most in one battle 24). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.1 | 83.8 | 37 / 70 | 2.46 | 18.3% | 9613 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bh | 1.0 | 18.3% | 37 |
| positive.Portia 1.26e | 2.0 | 16.5% | 23 |
| kc.micro.Figment 1.0 | 3.0 | 14.0% | 6 |
| yagami.Tidus 0.11 | 4.0 | 11.0% | 1 |
| pedersen.Grishnakh 1.0 | 5.5 | 9.2% | 1 |
| mc2.enemy.Original 0.9 | 5.5 | 8.5% | 1 |
| dft.Calliope 5.6 | 7.0 | 7.4% | 1 |
| step.nanoPri 1.0 | 8.0 | 5.6% | 0 |
| robar.nano.Assertive_Melee 0.2 | 9.0 | 4.8% | 0 |
| rdm.Dueler 0.4x | 10.0 | 4.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 67.7 | 82.2 | 18 / 35 | 4738 |
| 2 | 1 | 68.5 | 85.4 | 19 / 35 | 4875 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| positive.Portia 1.26e | 23 | 83% |
| kc.micro.Figment 1.0 | 12 | 83% |
| mc2.enemy.Original 0.9 | 5 | 100% |
| yagami.Tidus 0.11 | 2 | 100% |
| pedersen.Grishnakh 1.0 | 2 | 50% |

Hadur died in 33 of 70 rounds, at a mean tick of 737. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kc.micro.Figment 1.0 | 9 | 27% | 14 |
| yagami.Tidus 0.11 | 9 | 27% | 14 |
| positive.Portia 1.26e | 7 | 21% | 27 |
| mc2.enemy.Original 0.9 | 4 | 12% | 9 |
| step.nanoPri 1.0 | 1 | 3% | 2 |
| rdm.Dueler 0.4x | 1 | 3% | 1 |
| pedersen.Grishnakh 1.0 | 1 | 3% | 1 |
| robar.nano.Assertive_Melee 0.2 | 1 | 3% | 1 |
| dft.Calliope 5.6 | 0 | 0% | 1 |

Posture (Hadur's M records, 70 rounds): 49519 melee ticks, 21023 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 33 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 33 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 15562 sent, 14061 reached their opponent, 2209 virtual hits (15.7% of those reached).

## Melee bench: F10

hadur117.Hadur 3.27.1bh against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2587508. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 42 over 2 battles (21.0 per battle, most in one battle 23). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.8 | 95.1 | 60 / 70 | 1.44 | 21.9% | 13782 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bh | 1.0 | 21.9% | 60 |
| DTF.Kludgy 1.2b | 2.0 | 14.5% | 4 |
| ne.Chimera 1.2 | 3.0 | 13.4% | 3 |
| ejb.Polaris 1.0.1 | 4.0 | 12.0% | 1 |
| tvv.micro.Antares 1.1.1 | 5.5 | 9.4% | 0 |
| vStar.RAFzilla 2.15 | 5.5 | 9.9% | 2 |
| kurios.DOSexe .9b | 7.0 | 5.4% | 1 |
| sam.Samspin 1.0 | 8.0 | 5.3% | 0 |
| donjezza.Muncho 1.0 | 9.5 | 4.1% | 0 |
| Grystrion.RandomTrackerNOREV 1.0 | 9.5 | 4.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.7 | 96.2 | 29 / 35 | 6786 |
| 2 | 1 | 72.9 | 94.0 | 31 / 35 | 6996 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| DTF.Kludgy 1.2b | 27 | 96% |
| ne.Chimera 1.2 | 18 | 94% |
| ejb.Polaris 1.0.1 | 10 | 100% |
| vStar.RAFzilla 2.15 | 6 | 83% |
| kurios.DOSexe .9b | 1 | 0% |
| sam.Samspin 1.0 | 1 | 100% |
| tvv.micro.Antares 1.1.1 | 1 | 100% |

Hadur died in 11 of 70 rounds, at a mean tick of 872. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| DTF.Kludgy 1.2b | 3 | 27% | 24 |
| ne.Chimera 1.2 | 3 | 27% | 17 |
| ejb.Polaris 1.0.1 | 1 | 9% | 16 |
| vStar.RAFzilla 2.15 | 1 | 9% | 5 |
| sam.Samspin 1.0 | 1 | 9% | 4 |
| kurios.DOSexe .9b | 1 | 9% | 2 |
| donjezza.Muncho 1.0 | 0 | 0% | 1 |
| tvv.micro.Antares 1.1.1 | 0 | 0% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 70 rounds): 47711 melee ticks, 21038 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 24 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 24 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 14634 sent, 13070 reached their opponent, 2603 virtual hits (19.9% of those reached).

## Melee bench: F11

hadur117.Hadur 3.27.1bh against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2460640. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 42 over 2 battles (21.0 per battle, most in one battle 25). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.2 | 88.3 | 42 / 70 | 2.06 | 19.2% | 10229 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bh | 1.0 | 19.2% | 42 |
| rz.Aleph 0.34 | 2.0 | 15.9% | 16 |
| cx.mini.Nimrod 0.55 | 3.0 | 13.4% | 6 |
| djc.DynaBot 0.1.1 | 4.0 | 10.3% | 0 |
| rdt199.Warlord 0.73 | 5.5 | 8.3% | 2 |
| br2.MobyDickBot 1.6 | 6.5 | 7.9% | 2 |
| uji.YellohFellah 1.0 | 7.0 | 7.6% | 2 |
| KiraNL.Chupacabra 0.4 | 7.0 | 7.6% | 0 |
| jeremyreeder.Vincent 2011.12.09 | 9.0 | 5.6% | 0 |
| stelo.MirrorNano 1.3 | 10.0 | 4.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.3 | 86.0 | 19 / 35 | 5037 |
| 2 | 1 | 70.0 | 90.5 | 23 / 35 | 5192 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rz.Aleph 0.34 | 26 | 85% |
| cx.mini.Nimrod 0.55 | 7 | 86% |
| br2.MobyDickBot 1.6 | 5 | 100% |
| djc.DynaBot 0.1.1 | 5 | 100% |
| uji.YellohFellah 1.0 | 3 | 67% |
| rdt199.Warlord 0.73 | 2 | 100% |

Hadur died in 28 of 70 rounds, at a mean tick of 815. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rz.Aleph 0.34 | 14 | 50% | 33 |
| cx.mini.Nimrod 0.55 | 5 | 18% | 10 |
| KiraNL.Chupacabra 0.4 | 3 | 11% | 3 |
| br2.MobyDickBot 1.6 | 2 | 7% | 6 |
| djc.DynaBot 0.1.1 | 1 | 4% | 9 |
| rdt199.Warlord 0.73 | 1 | 4% | 6 |
| uji.YellohFellah 1.0 | 1 | 4% | 2 |
| stelo.MirrorNano 1.3 | 1 | 4% | 1 |

Posture (Hadur's M records, 70 rounds): 53552 melee ticks, 19156 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 25 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 25 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 16414 sent, 14785 reached their opponent, 2222 virtual hits (15.0% of those reached).

## Melee bench: F12

hadur117.Hadur 3.27.1bh against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2821220. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 60 over 2 battles (30.0 per battle, most in one battle 31). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.6 | 88.6 | 53 / 70 | 2.03 | 19.7% | 9721 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bh | 1.0 | 19.7% | 53 |
| bts.wiki.RipCurl 0.9b | 2.0 | 13.9% | 7 |
| nat.PallasHawk 1.0 | 3.0 | 12.6% | 2 |
| darkcanuck.Leon 1.01 | 4.5 | 10.3% | 4 |
| jrm.Test0 1.0 | 5.0 | 10.0% | 1 |
| brainfade.melee.Genghis 0.36 | 5.5 | 9.8% | 3 |
| cs.sheldor.Talon 1.1 | 7.5 | 6.5% | 0 |
| jp.Perpy 16.0 | 7.5 | 6.2% | 0 |
| jaybot.bots.Oddball 4.0 | 9.5 | 5.5% | 0 |
| stuff.Vlad 0.1 | 9.5 | 5.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.2 | 87.0 | 26 / 35 | 4843 |
| 2 | 1 | 70.0 | 90.2 | 27 / 35 | 4878 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| bts.wiki.RipCurl 0.9b | 21 | 95% |
| nat.PallasHawk 1.0 | 15 | 100% |
| darkcanuck.Leon 1.01 | 7 | 86% |
| brainfade.melee.Genghis 0.36 | 6 | 100% |
| jrm.Test0 1.0 | 3 | 100% |
| stuff.Vlad 0.1 | 2 | 100% |
| cs.sheldor.Talon 1.1 | 1 | 100% |

Hadur died in 17 of 70 rounds, at a mean tick of 509. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| bts.wiki.RipCurl 0.9b | 6 | 35% | 19 |
| darkcanuck.Leon 1.01 | 4 | 24% | 12 |
| brainfade.melee.Genghis 0.36 | 2 | 12% | 7 |
| jrm.Test0 1.0 | 2 | 12% | 4 |
| jp.Perpy 16.0 | 1 | 6% | 4 |
| cs.sheldor.Talon 1.1 | 1 | 6% | 3 |
| jaybot.bots.Oddball 4.0 | 1 | 6% | 1 |
| nat.PallasHawk 1.0 | 0 | 0% | 19 |

Posture (Hadur's M records, 70 rounds): 42589 melee ticks, 12767 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 57 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 57 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 14146 sent, 12413 reached their opponent, 2149 virtual hits (17.3% of those reached).

