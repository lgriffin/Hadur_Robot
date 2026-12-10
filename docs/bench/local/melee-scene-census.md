# Bench suite: melee-census-317.txt

## Melee bench: F01

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 7 other Robocode JVMs running (hadur.bench.MeleeRunner x7), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 67 over 2 battles (33.5 per battle, most in one battle 35). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.8 | 88.9 | 41 / 70 | 2.00 | 19.3% | 11562 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 19.3% | 41 |
| voidious.Diamond 1.8.28 | 2.0 | 18.1% | 23 |
| simonton.nano.WeekendObsession_Melee 1.0 | 3.0 | 11.7% | 0 |
| sgp.JollyNinja 3.53 | 4.0 | 11.1% | 5 |
| lorneswork.Predator 1.0 | 5.0 | 10.4% | 1 |
| mz.MicroGodMelee 1 | 6.0 | 9.3% | 1 |
| adt.Ar2 1.0 | 7.0 | 7.3% | 0 |
| kawigi.sbf.FloodSonnet 0.9 | 8.5 | 4.9% | 0 |
| skm.butterfly 1.0 | 8.5 | 4.8% | 0 |
| mym.EdgeStalker 1.0 | 10.0 | 3.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.4 | 85.7 | 17 / 35 | 5587 |
| 2 | 1 | 71.2 | 92.1 | 24 / 35 | 5975 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| voidious.Diamond 1.8.28 | 37 | 73% |
| sgp.JollyNinja 3.53 | 6 | 83% |
| simonton.nano.WeekendObsession_Melee 1.0 | 4 | 100% |
| mz.MicroGodMelee 1 | 3 | 100% |
| lorneswork.Predator 1.0 | 2 | 50% |
| adt.Ar2 1.0 | 1 | 100% |

Hadur died in 30 of 70 rounds, at a mean tick of 1165. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| voidious.Diamond 1.8.28 | 14 | 47% | 43 |
| simonton.nano.WeekendObsession_Melee 1.0 | 5 | 17% | 11 |
| sgp.JollyNinja 3.53 | 4 | 13% | 5 |
| lorneswork.Predator 1.0 | 3 | 10% | 4 |
| mz.MicroGodMelee 1 | 1 | 3% | 5 |
| skm.butterfly 1.0 | 1 | 3% | 1 |
| adt.Ar2 1.0 | 1 | 3% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 67 rounds): 44882 melee ticks, 81051 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 48 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (67 rounds): longest scan gap while four or more were alive 48 ticks (67 rounds over 8); rounds whose longest gap at any count was over 8: 67; robots dropped as dead without a death event: 0.

Targeting waves (67 rounds): 14177 sent, 12581 reached their opponent, 2466 virtual hits (19.6% of those reached).

## Melee bench: F02

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 10 other Robocode JVMs running (hadur.bench.MeleeRunner x10), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 69 over 2 battles (34.5 per battle, most in one battle 39). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.9 | 86.3 | 35 / 70 | 2.23 | 18.8% | 10201 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 18.8% | 35 |
| pulsar.PulsarMax 0.8.9 | 2.0 | 16.3% | 19 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 3.0 | 13.8% | 7 |
| lrem.micro.SpikeSoldier 0.4 | 4.0 | 11.8% | 1 |
| com.cohesiva.robocode.ManOwaR 1.0 | 5.0 | 9.8% | 2 |
| fnc.bandit.Bandit 5.2.0 | 7.0 | 7.1% | 1 |
| Noran.BitchingElk 0.054 | 7.5 | 6.7% | 2 |
| sch.Simone 0.3d | 7.5 | 6.6% | 3 |
| stelo.PatternRobot 1.0 | 8.0 | 5.3% | 0 |
| fullsail.SweetTea 1.1 | 10.0 | 3.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.0 | 87.0 | 18 / 35 | 5105 |
| 2 | 1 | 68.7 | 85.7 | 17 / 35 | 5096 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| pulsar.PulsarMax 0.8.9 | 24 | 58% |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 14 | 79% |
| Noran.BitchingElk 0.054 | 3 | 67% |
| com.cohesiva.robocode.ManOwaR 1.0 | 3 | 100% |
| lrem.micro.SpikeSoldier 0.4 | 2 | 100% |
| sch.Simone 0.3d | 2 | 100% |
| stelo.PatternRobot 1.0 | 1 | 100% |

Hadur died in 36 of 70 rounds, at a mean tick of 921. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pulsar.PulsarMax 0.8.9 | 16 | 44% | 26 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 9 | 25% | 18 |
| lrem.micro.SpikeSoldier 0.4 | 4 | 11% | 6 |
| sch.Simone 0.3d | 3 | 8% | 6 |
| Noran.BitchingElk 0.054 | 1 | 3% | 5 |
| com.cohesiva.robocode.ManOwaR 1.0 | 1 | 3% | 5 |
| fnc.bandit.Bandit 5.2.0 | 1 | 3% | 3 |
| stelo.PatternRobot 1.0 | 1 | 3% | 1 |

Posture (Hadur's M records, 66 rounds): 53122 melee ticks, 14998 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 32 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (66 rounds): longest scan gap while four or more were alive 32 ticks (66 rounds over 8); rounds whose longest gap at any count was over 8: 66; robots dropped as dead without a death event: 0.

Targeting waves (66 rounds): 18839 sent, 17205 reached their opponent, 2767 virtual hits (16.1% of those reached).

## Melee bench: F03

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 10 other Robocode JVMs running (hadur.bench.MeleeRunner x10), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 56 over 2 battles (28.0 per battle, most in one battle 29). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.3 | 95.1 | 60 / 70 | 1.44 | 21.7% | 13646 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 21.7% | 60 |
| radnor.DoctorBob 1.42 | 2.0 | 14.5% | 4 |
| vuen.Cake 2.51 | 3.5 | 12.6% | 3 |
| kawigi.nano.Lib 1.0 | 3.5 | 12.8% | 3 |
| urdos.URDOS 1.3 | 5.0 | 8.7% | 0 |
| adt.Ar1 2.1 | 6.0 | 7.2% | 0 |
| oa.weak.FlyMk1 0.1 | 7.5 | 6.0% | 0 |
| ghent.ArthurPanzergon 1.0.0 | 8.0 | 6.3% | 0 |
| de.simpleworks.robocode.bots.swiBot 1.0 | 8.5 | 5.7% | 0 |
| bwbaugh.nano.Tirunculus 0.0.0a | 10.0 | 4.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.7 | 94.9 | 30 / 35 | 7279 |
| 2 | 1 | 71.8 | 95.2 | 30 / 35 | 6367 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| vuen.Cake 2.51 | 26 | 92% |
| radnor.DoctorBob 1.42 | 25 | 100% |
| kawigi.nano.Lib 1.0 | 9 | 100% |
| urdos.URDOS 1.3 | 1 | 100% |

Hadur died in 10 of 70 rounds, at a mean tick of 657. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| radnor.DoctorBob 1.42 | 4 | 40% | 20 |
| vuen.Cake 2.51 | 3 | 30% | 25 |
| kawigi.nano.Lib 1.0 | 1 | 10% | 10 |
| urdos.URDOS 1.3 | 1 | 10% | 3 |
| bwbaugh.nano.Tirunculus 0.0.0a | 1 | 10% | 1 |
| ghent.ArthurPanzergon 1.0.0 | 0 | 0% | 3 |
| oa.weak.FlyMk1 0.1 | 0 | 0% | 2 |
| adt.Ar1 2.1 | 0 | 0% | 2 |
| de.simpleworks.robocode.bots.swiBot 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 66 rounds): 42710 melee ticks, 11676 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 50 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (66 rounds): longest scan gap while four or more were alive 50 ticks (66 rounds over 8); rounds whose longest gap at any count was over 8: 66; robots dropped as dead without a death event: 0.

Targeting waves (66 rounds): 12465 sent, 10807 reached their opponent, 2581 virtual hits (23.9% of those reached).

## Melee bench: F04

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 25 over 2 battles (12.5 per battle, most in one battle 16). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.3 | 85.9 | 21 / 70 | 2.27 | 18.5% | 12172 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 20.7% | 39 |
| hadur117.Hadur 3.26aa | 2.0 | 18.5% | 21 |
| apc.LeeroyJenkins2 1.0 | 3.0 | 14.2% | 6 |
| TNT.TNT 0.99.1 | 4.0 | 11.6% | 4 |
| josago.Jorgito 0.16 | 5.0 | 8.3% | 0 |
| rampancy.Durandal 2.1d | 7.0 | 6.1% | 0 |
| tj.zombie1n 1.0.1 | 7.0 | 6.4% | 0 |
| css.Delitioner 0.11 | 7.0 | 6.4% | 0 |
| spin.Bugstard 0.012b | 9.5 | 3.8% | 0 |
| sp.Nanos.Ember 1.1 | 9.5 | 3.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 69.8 | 86.3 | 13 / 35 | 6215 |
| 2 | 2 | 68.7 | 85.4 | 8 / 35 | 5957 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 36 | 42% |
| apc.LeeroyJenkins2 1.0 | 8 | 50% |
| TNT.TNT 0.99.1 | 4 | 50% |

Hadur died in 49 of 70 rounds, at a mean tick of 1640. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 28 | 57% | 43 |
| apc.LeeroyJenkins2 1.0 | 13 | 27% | 16 |
| TNT.TNT 0.99.1 | 5 | 10% | 8 |
| josago.Jorgito 0.16 | 2 | 4% | 2 |
| tj.zombie1n 1.0.1 | 1 | 2% | 1 |

Posture (Hadur's M records, 66 rounds): 63348 melee ticks, 84915 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 41 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (66 rounds): longest scan gap while four or more were alive 41 ticks (66 rounds over 8); rounds whose longest gap at any count was over 8: 66; robots dropped as dead without a death event: 0.

Targeting waves (66 rounds): 18930 sent, 17303 reached their opponent, 2544 virtual hits (14.7% of those reached).

## Melee bench: F05

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 10 other Robocode JVMs running (hadur.bench.MeleeRunner x10), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 51 over 2 battles (25.5 per battle, most in one battle 29). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 64.7 | 77.3 | 12 / 70 | 3.04 | 15.5% | 8549 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| justin.DemonicRage 3.4 | 1.5 | 17.1% | 24 |
| cb.fire.Firestarter 2.0f | 2.0 | 17.0% | 31 |
| hadur117.Hadur 3.26aa | 2.5 | 15.5% | 12 |
| wompi.Numbat 2.1 | 4.0 | 12.7% | 2 |
| axeBots.HataMoto 3.09 | 5.0 | 10.0% | 1 |
| ms.Ares 0.19 | 6.0 | 9.2% | 0 |
| supersample.SuperBoxBot 1.0 | 7.0 | 6.1% | 0 |
| davidalves.net.DuelistMicroMelee 1.4 | 8.5 | 4.9% | 0 |
| GarmBox.Oranges 1.0 | 9.0 | 4.1% | 0 |
| Queens_teamrobot.UltraRazor 1.0 | 9.5 | 3.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 3 | 64.2 | 76.5 | 6 / 35 | 4101 |
| 2 | 2 | 65.2 | 78.1 | 6 / 35 | 4448 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| justin.DemonicRage 3.4 | 15 | 27% |
| cb.fire.Firestarter 2.0f | 9 | 22% |
| wompi.Numbat 2.1 | 4 | 100% |
| axeBots.HataMoto 3.09 | 1 | 100% |
| ms.Ares 0.19 | 1 | 100% |

Hadur died in 58 of 70 rounds, at a mean tick of 960. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| justin.DemonicRage 3.4 | 29 | 50% | 33 |
| cb.fire.Firestarter 2.0f | 15 | 26% | 17 |
| wompi.Numbat 2.1 | 8 | 14% | 10 |
| ms.Ares 0.19 | 4 | 7% | 6 |
| axeBots.HataMoto 3.09 | 2 | 3% | 4 |

Posture (Hadur's M records, 67 rounds): 49267 melee ticks, 19042 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 72 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (67 rounds): longest scan gap while four or more were alive 72 ticks (67 rounds over 8); rounds whose longest gap at any count was over 8: 67; robots dropped as dead without a death event: 0.

Targeting waves (67 rounds): 15140 sent, 13446 reached their opponent, 2091 virtual hits (15.6% of those reached).

## Melee bench: F06

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 10 other Robocode JVMs running (hadur.bench.MeleeRunner x10), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 76 over 2 battles (38.0 per battle, most in one battle 38). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.4 | 91.3 | 48 / 70 | 1.79 | 20.9% | 12049 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 20.9% | 48 |
| jekl.StoneGhost 0.7 | 2.0 | 14.5% | 7 |
| pe.minimelee.SandboxMiniMelee 1.1 | 3.5 | 12.0% | 6 |
| origin.SleepSiphon 1.7b | 3.5 | 12.6% | 7 |
| mld.Wisdom 1.0 | 5.5 | 9.7% | 0 |
| gg.Wolverine 2.0 | 5.5 | 8.9% | 2 |
| ers.nano.hawk.HawkLA 3.0m | 7.0 | 6.9% | 1 |
| spinnercat.Omen 1.0 | 8.5 | 6.1% | 0 |
| DBall.NUKE 0.1 | 8.5 | 5.8% | 0 |
| sample.Fire 1.0 | 10.0 | 2.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.1 | 91.7 | 26 / 35 | 5694 |
| 2 | 1 | 71.7 | 90.8 | 22 / 35 | 6355 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| jekl.StoneGhost 0.7 | 23 | 96% |
| origin.SleepSiphon 1.7b | 12 | 92% |
| pe.minimelee.SandboxMiniMelee 1.1 | 12 | 83% |
| mld.Wisdom 1.0 | 2 | 100% |
| ers.nano.hawk.HawkLA 3.0m | 2 | 100% |
| DBall.NUKE 0.1 | 1 | 100% |

Hadur died in 23 of 70 rounds, at a mean tick of 904. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| jekl.StoneGhost 0.7 | 8 | 35% | 24 |
| origin.SleepSiphon 1.7b | 5 | 22% | 24 |
| pe.minimelee.SandboxMiniMelee 1.1 | 3 | 13% | 10 |
| mld.Wisdom 1.0 | 3 | 13% | 4 |
| gg.Wolverine 2.0 | 2 | 9% | 2 |
| ers.nano.hawk.HawkLA 3.0m | 1 | 4% | 5 |
| sample.Fire 1.0 | 0 | 0% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 66 rounds): 48597 melee ticks, 17521 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 28 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (66 rounds): longest scan gap while four or more were alive 18 ticks (66 rounds over 8); rounds whose longest gap at any count was over 8: 66; robots dropped as dead without a death event: 0.

Targeting waves (66 rounds): 14772 sent, 13144 reached their opponent, 2839 virtual hits (21.6% of those reached).

## Melee bench: F07

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 41 over 2 battles (20.5 per battle, most in one battle 21). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.4 | 94.9 | 43 / 70 | 1.46 | 21.6% | 13814 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 21.6% | 43 |
| rsalesc.melee.Monk 0.3.6c | 2.5 | 16.3% | 11 |
| rtk.Tachikoma 1.0 | 2.5 | 16.1% | 11 |
| oog.melee.CapuletDroid 1.1 | 4.0 | 11.8% | 1 |
| franzor.Lizt 1.3.1 | 5.0 | 10.3% | 4 |
| lrem.micro.MoggFanatic 0.2 | 6.0 | 8.4% | 0 |
| exauge.GateKeeper 1.1.121g | 7.0 | 7.0% | 0 |
| skm.PateranBotlock2 1.0 | 8.0 | 4.8% | 0 |
| sample.Target 1.0 | 9.0 | 2.1% | 0 |
| drd.Dreadknoght 0.9 | 10.0 | 1.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.2 | 96.5 | 26 / 35 | 7224 |
| 2 | 1 | 72.5 | 93.3 | 17 / 35 | 6590 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rtk.Tachikoma 1.0 | 28 | 64% |
| rsalesc.melee.Monk 0.3.6c | 17 | 53% |
| franzor.Lizt 1.3.1 | 11 | 64% |
| oog.melee.CapuletDroid 1.1 | 10 | 90% |

Hadur died in 27 of 70 rounds, at a mean tick of 1593. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rtk.Tachikoma 1.0 | 12 | 44% | 32 |
| rsalesc.melee.Monk 0.3.6c | 10 | 37% | 24 |
| franzor.Lizt 1.3.1 | 4 | 15% | 0 |
| oog.melee.CapuletDroid 1.1 | 1 | 4% | 12 |
| exauge.GateKeeper 1.1.121g | 0 | 0% | 2 |

Posture (Hadur's M records, 66 rounds): 59377 melee ticks, 46635 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 24 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (66 rounds): longest scan gap while four or more were alive 24 ticks (66 rounds over 8); rounds whose longest gap at any count was over 8: 66; robots dropped as dead without a death event: 0.

Targeting waves (66 rounds): 17602 sent, 15992 reached their opponent, 3101 virtual hits (19.4% of those reached).

## Melee bench: F08

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 74 over 2 battles (37.0 per battle, most in one battle 41). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.1 | 94.6 | 55 / 70 | 1.49 | 21.0% | 10577 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 21.0% | 55 |
| shrub.Vapour v159 | 2.0 | 13.5% | 2 |
| tm.Yuugao 1.0 | 3.0 | 12.1% | 7 |
| Krabb.sliNk.Garm 0.9u | 4.0 | 11.4% | 3 |
| com.spp.robocode.MostlyHarmless 010 | 5.0 | 9.6% | 2 |
| m3thos.Eva00 1.1 | 6.5 | 8.0% | 0 |
| jwst.DAD.DarkAndDarker 1.1 | 7.0 | 7.2% | 1 |
| qualidafial.MajorDick 1.0.1 | 7.5 | 6.9% | 0 |
| SHAM.WOW 1.4 | 9.5 | 4.8% | 0 |
| zyx.nano.BacillusComma 1.0 | 9.5 | 5.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.8 | 96.5 | 29 / 35 | 5484 |
| 2 | 1 | 70.5 | 92.7 | 26 / 35 | 5093 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| tm.Yuugao 1.0 | 19 | 89% |
| shrub.Vapour v159 | 16 | 100% |
| Krabb.sliNk.Garm 0.9u | 12 | 92% |
| com.spp.robocode.MostlyHarmless 010 | 5 | 60% |
| jwst.DAD.DarkAndDarker 1.1 | 3 | 100% |
| qualidafial.MajorDick 1.0.1 | 2 | 100% |
| m3thos.Eva00 1.1 | 2 | 100% |
| zyx.nano.BacillusComma 1.0 | 1 | 100% |

Hadur died in 15 of 70 rounds, at a mean tick of 886. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| tm.Yuugao 1.0 | 6 | 40% | 23 |
| Krabb.sliNk.Garm 0.9u | 6 | 40% | 15 |
| com.spp.robocode.MostlyHarmless 010 | 2 | 13% | 6 |
| m3thos.Eva00 1.1 | 1 | 7% | 2 |
| shrub.Vapour v159 | 0 | 0% | 16 |
| jwst.DAD.DarkAndDarker 1.1 | 0 | 0% | 6 |
| zyx.nano.BacillusComma 1.0 | 0 | 0% | 2 |

Posture (Hadur's M records, 67 rounds): 51315 melee ticks, 16249 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 46 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (67 rounds): longest scan gap while four or more were alive 42 ticks (67 rounds over 8); rounds whose longest gap at any count was over 8: 67; robots dropped as dead without a death event: 0.

Targeting waves (67 rounds): 16145 sent, 14427 reached their opponent, 2502 virtual hits (17.3% of those reached).

## Melee bench: F09

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 7 other Robocode JVMs running (hadur.bench.MeleeRunner x7), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 48 over 2 battles (24.0 per battle, most in one battle 31). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 64.4 | 77.6 | 25 / 70 | 3.01 | 16.0% | 7657 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 16.0% | 25 |
| positive.Portia 1.26e | 2.0 | 15.9% | 20 |
| kc.micro.Figment 1.0 | 3.0 | 14.4% | 13 |
| yagami.Tidus 0.11 | 4.0 | 10.7% | 1 |
| pedersen.Grishnakh 1.0 | 5.5 | 9.9% | 8 |
| mc2.enemy.Original 0.9 | 5.5 | 9.3% | 3 |
| dft.Calliope 5.6 | 7.0 | 8.0% | 0 |
| step.nanoPri 1.0 | 8.5 | 5.6% | 0 |
| robar.nano.Assertive_Melee 0.2 | 8.5 | 5.6% | 0 |
| rdm.Dueler 0.4x | 10.0 | 4.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 64.7 | 79.0 | 12 / 35 | 3840 |
| 2 | 1 | 64.2 | 76.2 | 13 / 35 | 3817 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| positive.Portia 1.26e | 20 | 60% |
| kc.micro.Figment 1.0 | 6 | 83% |
| mc2.enemy.Original 0.9 | 5 | 80% |
| yagami.Tidus 0.11 | 3 | 67% |
| pedersen.Grishnakh 1.0 | 3 | 67% |

Hadur died in 45 of 70 rounds, at a mean tick of 765. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| positive.Portia 1.26e | 15 | 33% | 29 |
| kc.micro.Figment 1.0 | 10 | 22% | 16 |
| mc2.enemy.Original 0.9 | 6 | 13% | 9 |
| yagami.Tidus 0.11 | 6 | 13% | 8 |
| pedersen.Grishnakh 1.0 | 5 | 11% | 5 |
| robar.nano.Assertive_Melee 0.2 | 1 | 2% | 1 |
| dft.Calliope 5.6 | 1 | 2% | 1 |
| step.nanoPri 1.0 | 1 | 2% | 1 |

Posture (Hadur's M records, 68 rounds): 48248 melee ticks, 16400 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 55 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (68 rounds): longest scan gap while four or more were alive 55 ticks (68 rounds over 8); rounds whose longest gap at any count was over 8: 68; robots dropped as dead without a death event: 0.

Targeting waves (68 rounds): 15467 sent, 13840 reached their opponent, 1951 virtual hits (14.1% of those reached).

## Melee bench: F10

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 52 over 2 battles (26.0 per battle, most in one battle 29). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.2 | 96.8 | 59 / 70 | 1.29 | 21.5% | 12311 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 21.5% | 59 |
| DTF.Kludgy 1.2b | 2.0 | 14.0% | 5 |
| ne.Chimera 1.2 | 3.5 | 12.2% | 2 |
| ejb.Polaris 1.0.1 | 3.5 | 12.0% | 1 |
| vStar.RAFzilla 2.15 | 5.5 | 10.0% | 1 |
| tvv.micro.Antares 1.1.1 | 5.5 | 10.4% | 2 |
| sam.Samspin 1.0 | 7.5 | 5.6% | 0 |
| kurios.DOSexe .9b | 7.5 | 5.8% | 0 |
| Grystrion.RandomTrackerNOREV 1.0 | 9.0 | 4.6% | 0 |
| donjezza.Muncho 1.0 | 10.0 | 4.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.5 | 97.8 | 30 / 35 | 6357 |
| 2 | 1 | 71.8 | 95.9 | 29 / 35 | 5954 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| DTF.Kludgy 1.2b | 22 | 86% |
| ne.Chimera 1.2 | 13 | 100% |
| tvv.micro.Antares 1.1.1 | 11 | 91% |
| ejb.Polaris 1.0.1 | 10 | 90% |
| vStar.RAFzilla 2.15 | 6 | 83% |
| kurios.DOSexe .9b | 3 | 100% |

Hadur died in 11 of 70 rounds, at a mean tick of 999. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| DTF.Kludgy 1.2b | 4 | 36% | 22 |
| ejb.Polaris 1.0.1 | 3 | 27% | 14 |
| tvv.micro.Antares 1.1.1 | 2 | 18% | 5 |
| ne.Chimera 1.2 | 1 | 9% | 10 |
| vStar.RAFzilla 2.15 | 1 | 9% | 5 |
| kurios.DOSexe .9b | 0 | 0% | 10 |
| sam.Samspin 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 67 rounds): 46068 melee ticks, 18633 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 63 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (67 rounds): longest scan gap while four or more were alive 63 ticks (67 rounds over 8); rounds whose longest gap at any count was over 8: 67; robots dropped as dead without a death event: 0.

Targeting waves (67 rounds): 15030 sent, 13399 reached their opponent, 2457 virtual hits (18.3% of those reached).

## Melee bench: F11

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 10 other Robocode JVMs running (hadur.bench.MeleeRunner x10), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 60 over 2 battles (30.0 per battle, most in one battle 32). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.8 | 84.8 | 30 / 70 | 2.37 | 17.5% | 8247 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.5 | 17.5% | 30 |
| rz.Aleph 0.34 | 1.5 | 16.7% | 21 |
| cx.mini.Nimrod 0.55 | 3.0 | 12.8% | 6 |
| djc.DynaBot 0.1.1 | 4.0 | 10.4% | 3 |
| rdt199.Warlord 0.73 | 5.5 | 9.3% | 6 |
| br2.MobyDickBot 1.6 | 6.0 | 8.9% | 2 |
| uji.YellohFellah 1.0 | 6.5 | 8.0% | 2 |
| KiraNL.Chupacabra 0.4 | 8.0 | 7.4% | 1 |
| stelo.MirrorNano 1.3 | 9.5 | 4.8% | 0 |
| jeremyreeder.Vincent 2011.12.09 | 9.5 | 4.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 67.5 | 88.3 | 16 / 35 | 3985 |
| 2 | 2 | 66.2 | 81.3 | 14 / 35 | 4262 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rz.Aleph 0.34 | 24 | 58% |
| cx.mini.Nimrod 0.55 | 7 | 71% |
| rdt199.Warlord 0.73 | 6 | 67% |
| uji.YellohFellah 1.0 | 4 | 50% |
| djc.DynaBot 0.1.1 | 3 | 100% |
| br2.MobyDickBot 1.6 | 2 | 100% |
| KiraNL.Chupacabra 0.4 | 1 | 0% |

Hadur died in 40 of 70 rounds, at a mean tick of 882. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rz.Aleph 0.34 | 16 | 40% | 31 |
| cx.mini.Nimrod 0.55 | 10 | 25% | 12 |
| rdt199.Warlord 0.73 | 4 | 10% | 7 |
| uji.YellohFellah 1.0 | 4 | 10% | 6 |
| djc.DynaBot 0.1.1 | 3 | 8% | 9 |
| br2.MobyDickBot 1.6 | 2 | 5% | 4 |
| jeremyreeder.Vincent 2011.12.09 | 1 | 3% | 1 |

Posture (Hadur's M records, 66 rounds): 51935 melee ticks, 15056 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 32 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (66 rounds): longest scan gap while four or more were alive 32 ticks (66 rounds over 8); rounds whose longest gap at any count was over 8: 66; robots dropped as dead without a death event: 0.

Targeting waves (66 rounds): 16491 sent, 14858 reached their opponent, 1842 virtual hits (12.4% of those reached).

## Melee bench: F12

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 72 over 2 battles (36.0 per battle, most in one battle 38). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.7 | 90.8 | 50 / 70 | 1.83 | 19.7% | 9213 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 19.7% | 50 |
| nat.PallasHawk 1.0 | 2.0 | 14.2% | 8 |
| bts.wiki.RipCurl 0.9b | 3.0 | 12.4% | 6 |
| darkcanuck.Leon 1.01 | 4.0 | 11.3% | 3 |
| brainfade.melee.Genghis 0.36 | 5.5 | 10.2% | 1 |
| jrm.Test0 1.0 | 6.0 | 8.6% | 0 |
| cs.sheldor.Talon 1.1 | 6.5 | 7.6% | 2 |
| jp.Perpy 16.0 | 8.0 | 6.6% | 0 |
| stuff.Vlad 0.1 | 9.5 | 4.9% | 0 |
| jaybot.bots.Oddball 4.0 | 9.5 | 4.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.0 | 94.6 | 28 / 35 | 4803 |
| 2 | 1 | 68.5 | 87.0 | 22 / 35 | 4410 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| nat.PallasHawk 1.0 | 27 | 85% |
| darkcanuck.Leon 1.01 | 11 | 100% |
| bts.wiki.RipCurl 0.9b | 11 | 82% |
| brainfade.melee.Genghis 0.36 | 3 | 100% |
| jrm.Test0 1.0 | 3 | 100% |
| jaybot.bots.Oddball 4.0 | 1 | 100% |
| cs.sheldor.Talon 1.1 | 1 | 0% |

Hadur died in 20 of 70 rounds, at a mean tick of 681. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| nat.PallasHawk 1.0 | 7 | 35% | 23 |
| bts.wiki.RipCurl 0.9b | 4 | 20% | 12 |
| jrm.Test0 1.0 | 3 | 15% | 6 |
| brainfade.melee.Genghis 0.36 | 3 | 15% | 6 |
| cs.sheldor.Talon 1.1 | 3 | 15% | 4 |
| darkcanuck.Leon 1.01 | 0 | 0% | 15 |
| jp.Perpy 16.0 | 0 | 0% | 2 |
| stuff.Vlad 0.1 | 0 | 0% | 1 |
| jaybot.bots.Oddball 4.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 67 rounds): 42383 melee ticks, 14056 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 32 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (67 rounds): longest scan gap while four or more were alive 32 ticks (67 rounds over 8); rounds whose longest gap at any count was over 8: 67; robots dropped as dead without a death event: 0.

Targeting waves (67 rounds): 14258 sent, 12544 reached their opponent, 2034 virtual hits (16.2% of those reached).

## Melee bench: F13

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 10 other Robocode JVMs running (hadur.bench.MeleeRunner x10), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 48 over 2 battles (24.0 per battle, most in one battle 27). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.0 | 88.4 | 39 / 70 | 2.04 | 18.0% | 8966 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 18.0% | 39 |
| mn.Combat 3.25.0 | 2.0 | 16.2% | 20 |
| ags.Glacier 0.2.11 | 3.0 | 14.6% | 8 |
| shinh.Entangled 0.3 | 4.5 | 11.5% | 2 |
| gh.micro.Gruweltje 0.7 | 4.5 | 11.6% | 2 |
| apc.Colossus2 0.17 | 6.0 | 7.9% | 0 |
| stelo.Wang 1.0 | 7.0 | 7.0% | 0 |
| ayk.WallHugger 1.0 | 8.0 | 5.3% | 0 |
| maribo.FollowFire 1 | 9.0 | 4.9% | 0 |
| sample.Tracker 1.0 | 10.0 | 3.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.3 | 87.6 | 18 / 35 | 4734 |
| 2 | 1 | 67.7 | 89.2 | 21 / 35 | 4232 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| mn.Combat 3.25.0 | 24 | 63% |
| ags.Glacier 0.2.11 | 15 | 80% |
| shinh.Entangled 0.3 | 7 | 100% |
| gh.micro.Gruweltje 0.7 | 5 | 100% |

Hadur died in 32 of 70 rounds, at a mean tick of 997. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| mn.Combat 3.25.0 | 11 | 34% | 28 |
| ags.Glacier 0.2.11 | 9 | 28% | 17 |
| gh.micro.Gruweltje 0.7 | 6 | 19% | 13 |
| shinh.Entangled 0.3 | 2 | 6% | 8 |
| apc.Colossus2 0.17 | 1 | 3% | 1 |
| stelo.Wang 1.0 | 1 | 3% | 1 |
| ayk.WallHugger 1.0 | 1 | 3% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 67 rounds): 48816 melee ticks, 33410 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 56 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (67 rounds): longest scan gap while four or more were alive 56 ticks (67 rounds over 8); rounds whose longest gap at any count was over 8: 67; robots dropped as dead without a death event: 0.

Targeting waves (67 rounds): 13790 sent, 12043 reached their opponent, 1777 virtual hits (14.8% of those reached).

## Melee bench: F14

hadur117.Hadur 3.26aa against 8 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 9 other Robocode JVMs running (hadur.bench.MeleeRunner x9), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 70 over 2 battles (35.0 per battle, most in one battle 38). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.7 | 95.0 | 59 / 70 | 1.40 | 24.0% | 12703 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 24.0% | 59 |
| simonton.micro.Sprout 1.1.3 | 2.0 | 16.0% | 7 |
| Lo_Ian.Gandalf_V4 4.0 | 3.0 | 12.3% | 2 |
| sanyi.mikrobi.Roberto 1.0 | 4.0 | 11.0% | 1 |
| dmh.robocode.robot.RedDwarf 0.4 | 5.5 | 9.8% | 1 |
| co.edu.usb.rc.LidisTron 1.0 | 6.0 | 9.8% | 0 |
| sheldor.micro.PointInLineRRAL 1.0 | 6.5 | 8.4% | 0 |
| pa.Improved 1.0 | 8.0 | 6.8% | 0 |
| sample.TrackFire 1.0 | 9.0 | 1.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.7 | 95.7 | 29 / 35 | 6404 |
| 2 | 1 | 72.6 | 94.3 | 30 / 35 | 6299 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| simonton.micro.Sprout 1.1.3 | 36 | 86% |
| sanyi.mikrobi.Roberto 1.0 | 9 | 100% |
| Lo_Ian.Gandalf_V4 4.0 | 8 | 75% |
| sheldor.micro.PointInLineRRAL 1.0 | 5 | 100% |
| co.edu.usb.rc.LidisTron 1.0 | 4 | 100% |
| dmh.robocode.robot.RedDwarf 0.4 | 2 | 100% |
| pa.Improved 1.0 | 2 | 100% |

Hadur died in 11 of 70 rounds, at a mean tick of 651. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| simonton.micro.Sprout 1.1.3 | 6 | 55% | 32 |
| Lo_Ian.Gandalf_V4 4.0 | 2 | 18% | 7 |
| sanyi.mikrobi.Roberto 1.0 | 1 | 9% | 14 |
| sheldor.micro.PointInLineRRAL 1.0 | 1 | 9% | 6 |
| dmh.robocode.robot.RedDwarf 0.4 | 1 | 9% | 3 |
| co.edu.usb.rc.LidisTron 1.0 | 0 | 0% | 5 |
| pa.Improved 1.0 | 0 | 0% | 3 |

Posture (Hadur's M records, 66 rounds): 40915 melee ticks, 15231 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 26 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (66 rounds): longest scan gap while four or more were alive 26 ticks (66 rounds over 8); rounds whose longest gap at any count was over 8: 66; robots dropped as dead without a death event: 0.

Targeting waves (66 rounds): 11782 sent, 10337 reached their opponent, 2613 virtual hits (25.3% of those reached).

## Melee bench: F15

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 66 over 2 battles (33.0 per battle, most in one battle 35). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.3 | 89.7 | 41 / 70 | 1.93 | 20.0% | 11497 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 20.0% | 41 |
| kawigi.micro.Shiz 1.1 | 2.0 | 14.1% | 9 |
| mld.DustBunny 3.8 | 3.0 | 12.2% | 0 |
| emp.Yngwie 1.11 | 4.0 | 12.0% | 11 |
| cb.nano.Insomnia 1.0 | 5.0 | 11.1% | 2 |
| kawigi.robot.Girl 1.2 | 6.0 | 9.7% | 7 |
| Grystrion.TrackerWO 1.0 | 7.0 | 6.3% | 0 |
| lambdaxy.TBot 0.1 | 8.0 | 6.0% | 0 |
| divineomega.TrialBot 0.003 | 9.5 | 4.3% | 0 |
| com.cgarias.rc.AdvancedTrackerII 1.0 | 9.5 | 4.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.8 | 91.4 | 20 / 35 | 5950 |
| 2 | 1 | 69.9 | 87.9 | 21 / 35 | 5547 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kawigi.micro.Shiz 1.1 | 17 | 82% |
| emp.Yngwie 1.11 | 15 | 80% |
| mld.DustBunny 3.8 | 9 | 100% |
| kawigi.robot.Girl 1.2 | 8 | 50% |
| cb.nano.Insomnia 1.0 | 4 | 50% |

Hadur died in 29 of 70 rounds, at a mean tick of 1077. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| cb.nano.Insomnia 1.0 | 10 | 34% | 15 |
| emp.Yngwie 1.11 | 8 | 28% | 26 |
| kawigi.robot.Girl 1.2 | 5 | 17% | 4 |
| kawigi.micro.Shiz 1.1 | 4 | 14% | 12 |
| mld.DustBunny 3.8 | 1 | 3% | 8 |
| divineomega.TrialBot 0.003 | 1 | 3% | 3 |
| com.cgarias.rc.AdvancedTrackerII 1.0 | 0 | 0% | 1 |
| lambdaxy.TBot 0.1 | 0 | 0% | 1 |

Posture (Hadur's M records, 67 rounds): 55230 melee ticks, 19289 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 50 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (67 rounds): longest scan gap while four or more were alive 50 ticks (67 rounds over 8); rounds whose longest gap at any count was over 8: 67; robots dropped as dead without a death event: 0.

Targeting waves (67 rounds): 17296 sent, 15670 reached their opponent, 2485 virtual hits (15.9% of those reached).

## Melee bench: F16

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 10 other Robocode JVMs running (hadur.bench.MeleeRunner x10), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 63 over 2 battles (31.5 per battle, most in one battle 35). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.2 | 90.5 | 50 / 70 | 1.86 | 20.7% | 11695 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 20.7% | 50 |
| gh.Griezel 0.5.2 | 2.0 | 15.5% | 9 |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 3.0 | 13.3% | 2 |
| techdude.forest.FlamingForest 1.1 | 4.0 | 10.6% | 6 |
| tvv.nano.Polaris 1.2 | 5.5 | 8.8% | 1 |
| bvh.fnr.Fenrir 0.36l | 5.5 | 9.3% | 0 |
| stelo.IntrinsicVolatility 1.4 | 7.0 | 7.3% | 1 |
| repositorio.NanoStep 1.0 | 8.0 | 5.5% | 0 |
| divineomega.DivineBot 1.9.4.5 | 9.0 | 4.8% | 1 |
| asd.Cthulhu 1.3 | 10.0 | 4.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.6 | 93.3 | 25 / 35 | 5798 |
| 2 | 1 | 70.8 | 87.6 | 25 / 35 | 5897 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| gh.Griezel 0.5.2 | 32 | 88% |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 9 | 89% |
| techdude.forest.FlamingForest 1.1 | 8 | 88% |
| bvh.fnr.Fenrir 0.36l | 5 | 100% |
| tvv.nano.Polaris 1.2 | 2 | 50% |
| stelo.IntrinsicVolatility 1.4 | 1 | 100% |

Hadur died in 20 of 70 rounds, at a mean tick of 972. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| gh.Griezel 0.5.2 | 8 | 40% | 30 |
| techdude.forest.FlamingForest 1.1 | 3 | 15% | 11 |
| bvh.fnr.Fenrir 0.36l | 2 | 10% | 9 |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 2 | 10% | 9 |
| stelo.IntrinsicVolatility 1.4 | 1 | 5% | 4 |
| repositorio.NanoStep 1.0 | 1 | 5% | 3 |
| divineomega.DivineBot 1.9.4.5 | 1 | 5% | 2 |
| tvv.nano.Polaris 1.2 | 1 | 5% | 1 |
| asd.Cthulhu 1.3 | 1 | 5% | 1 |

Posture (Hadur's M records, 66 rounds): 56540 melee ticks, 24377 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 23 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (66 rounds): longest scan gap while four or more were alive 23 ticks (66 rounds over 8); rounds whose longest gap at any count was over 8: 66; robots dropped as dead without a death event: 0.

Targeting waves (66 rounds): 17746 sent, 16204 reached their opponent, 2753 virtual hits (17.0% of those reached).

## Melee bench: F17

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 10 other Robocode JVMs running (hadur.bench.MeleeRunner x10), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 64 over 2 battles (32.0 per battle, most in one battle 37). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.9 | 88.3 | 43 / 70 | 2.06 | 20.4% | 12821 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 20.4% | 43 |
| cx.BlestPain 1.41 | 3.0 | 12.6% | 9 |
| et.Predator 1.8 | 3.0 | 13.0% | 8 |
| oog.melee.Mercutio 1.0 | 3.0 | 12.8% | 6 |
| ahf.NanoAndrew .4 | 5.0 | 10.4% | 2 |
| maribo.melee.BMV 0.1 | 6.5 | 9.0% | 0 |
| nic.Nicator 2.4 | 6.5 | 9.1% | 2 |
| tex.Longbot 0.4 | 8.5 | 5.0% | 0 |
| edu.otg.spr.TheTeacher 1.2 | 8.5 | 5.2% | 0 |
| goblin.Bender 2.4 | 10.0 | 2.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.8 | 91.1 | 25 / 35 | 6621 |
| 2 | 1 | 70.0 | 85.4 | 18 / 35 | 6200 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| oog.melee.Mercutio 1.0 | 20 | 80% |
| cx.BlestPain 1.41 | 14 | 64% |
| et.Predator 1.8 | 13 | 85% |
| ahf.NanoAndrew .4 | 5 | 100% |
| maribo.melee.BMV 0.1 | 1 | 100% |
| nic.Nicator 2.4 | 1 | 100% |

Hadur died in 27 of 70 rounds, at a mean tick of 1118. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| cx.BlestPain 1.41 | 9 | 33% | 19 |
| et.Predator 1.8 | 7 | 26% | 16 |
| oog.melee.Mercutio 1.0 | 5 | 19% | 21 |
| ahf.NanoAndrew .4 | 3 | 11% | 8 |
| nic.Nicator 2.4 | 2 | 7% | 3 |
| edu.otg.spr.TheTeacher 1.2 | 1 | 4% | 2 |
| maribo.melee.BMV 0.1 | 0 | 0% | 1 |

Posture (Hadur's M records, 67 rounds): 53797 melee ticks, 41292 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 40 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (67 rounds): longest scan gap while four or more were alive 40 ticks (67 rounds over 8); rounds whose longest gap at any count was over 8: 67; robots dropped as dead without a death event: 0.

Targeting waves (67 rounds): 17067 sent, 15441 reached their opponent, 3056 virtual hits (19.8% of those reached).

## Melee bench: F18

hadur117.Hadur 3.26aa against 8 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 9 other Robocode JVMs running (hadur.bench.MeleeRunner x9), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 85 over 2 battles (42.5 per battle, most in one battle 49). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.1 | 93.6 | 55 / 70 | 1.51 | 23.0% | 9997 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 23.0% | 55 |
| agd.Mooserwirt2 2.7 | 2.0 | 14.2% | 5 |
| uji.DBH 1.1 | 3.5 | 12.8% | 3 |
| sigterm.Sigterm 1.0 | 4.0 | 10.7% | 3 |
| spinnercat.Robovirus 2.718 | 5.5 | 10.4% | 3 |
| kawigi.mini.Fhqwhgads 1.1 | 5.5 | 9.8% | 1 |
| ratosh.Nobo 0.21 | 6.5 | 9.0% | 0 |
| WarfaJibril.Jibril_Warfa_Andromeda 1.11 | 8.5 | 5.3% | 0 |
| stelo.WangRobot 1.0 | 8.5 | 4.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.2 | 91.8 | 25 / 35 | 4742 |
| 2 | 1 | 72.1 | 95.4 | 30 / 35 | 5255 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| agd.Mooserwirt2 2.7 | 19 | 100% |
| uji.DBH 1.1 | 13 | 92% |
| sigterm.Sigterm 1.0 | 12 | 92% |
| kawigi.mini.Fhqwhgads 1.1 | 6 | 100% |
| spinnercat.Robovirus 2.718 | 4 | 75% |
| ratosh.Nobo 0.21 | 3 | 100% |
| stelo.WangRobot 1.0 | 1 | 100% |

Hadur died in 15 of 70 rounds, at a mean tick of 732. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| ratosh.Nobo 0.21 | 4 | 27% | 8 |
| agd.Mooserwirt2 2.7 | 3 | 20% | 22 |
| sigterm.Sigterm 1.0 | 3 | 20% | 12 |
| uji.DBH 1.1 | 2 | 13% | 12 |
| spinnercat.Robovirus 2.718 | 2 | 13% | 3 |
| kawigi.mini.Fhqwhgads 1.1 | 1 | 7% | 9 |
| stelo.WangRobot 1.0 | 0 | 0% | 2 |
| WarfaJibril.Jibril_Warfa_Andromeda 1.11 | 0 | 0% | 1 |

Posture (Hadur's M records, 66 rounds): 43238 melee ticks, 14653 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 28 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (66 rounds): longest scan gap while four or more were alive 25 ticks (66 rounds over 8); rounds whose longest gap at any count was over 8: 66; robots dropped as dead without a death event: 0.

Targeting waves (66 rounds): 13165 sent, 11714 reached their opponent, 2486 virtual hits (21.2% of those reached).

## Melee bench: F19

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 59 over 2 battles (29.5 per battle, most in one battle 32). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.2 | 98.7 | 67 / 70 | 1.11 | 23.1% | 13268 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 23.1% | 67 |
| davidalves.net.DuelistMiniMelee 1.2 | 2.0 | 14.3% | 2 |
| mld.Infinity 2.2 | 3.5 | 12.9% | 1 |
| krillr.mini.JointStrike 2.0.0 | 4.0 | 10.8% | 1 |
| erdnis.Rover 0.3 | 4.5 | 10.7% | 0 |
| mbh.Mbh 0.1 | 6.5 | 7.9% | 0 |
| patson.PatsonTestBot 1.0 | 6.5 | 7.3% | 0 |
| pbg.R2D2 1.0 | 8.5 | 5.5% | 0 |
| pac.ABC 2.1 | 8.5 | 6.2% | 0 |
| pedersen.Moron 2.0 | 10.0 | 1.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.9 | 98.1 | 33 / 35 | 6565 |
| 2 | 1 | 74.4 | 99.4 | 34 / 35 | 6703 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| davidalves.net.DuelistMiniMelee 1.2 | 38 | 100% |
| mld.Infinity 2.2 | 9 | 100% |
| krillr.mini.JointStrike 2.0.0 | 8 | 100% |
| erdnis.Rover 0.3 | 5 | 100% |
| patson.PatsonTestBot 1.0 | 3 | 100% |
| pbg.R2D2 1.0 | 2 | 100% |
| pac.ABC 2.1 | 1 | 100% |
| mbh.Mbh 0.1 | 1 | 100% |

Hadur died in 3 of 70 rounds, at a mean tick of 552. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| davidalves.net.DuelistMiniMelee 1.2 | 1 | 33% | 23 |
| krillr.mini.JointStrike 2.0.0 | 1 | 33% | 7 |
| pbg.R2D2 1.0 | 1 | 33% | 1 |
| mld.Infinity 2.2 | 0 | 0% | 12 |
| erdnis.Rover 0.3 | 0 | 0% | 9 |
| mbh.Mbh 0.1 | 0 | 0% | 6 |
| patson.PatsonTestBot 1.0 | 0 | 0% | 5 |
| pac.ABC 2.1 | 0 | 0% | 4 |

Posture (Hadur's M records, 66 rounds): 39912 melee ticks, 15274 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 48 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (66 rounds): longest scan gap while four or more were alive 48 ticks (66 rounds over 8); rounds whose longest gap at any count was over 8: 66; robots dropped as dead without a death event: 0.

Targeting waves (66 rounds): 13582 sent, 11990 reached their opponent, 2722 virtual hits (22.7% of those reached).

## Melee bench: F20

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 10 other Robocode JVMs running (hadur.bench.MeleeRunner x10), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 49 over 2 battles (24.5 per battle, most in one battle 25). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.3 | 96.0 | 57 / 70 | 1.36 | 22.6% | 13597 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 22.6% | 57 |
| trm.Wrekt 1.1.6.f | 2.0 | 15.2% | 8 |
| fwb.Nine 1.0.1 | 3.0 | 11.8% | 3 |
| nz.jdc.nano.GridFu 1.0 | 4.0 | 10.5% | 0 |
| catcat20.Rabbit 0.001 | 5.0 | 9.9% | 1 |
| m3thos.mini.Eva01 0.5.5 | 6.0 | 8.2% | 0 |
| bayen.nut.Squirrel 1.615 | 7.5 | 6.7% | 1 |
| ntc.ControlledChaos 1.1.4 | 8.0 | 5.7% | 0 |
| djdjdj.NanoSkunk10 1.0 | 8.5 | 5.8% | 0 |
| sample.MyFirstJuniorRobot 1.0 | 10.0 | 3.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.8 | 97.5 | 29 / 35 | 6932 |
| 2 | 1 | 72.8 | 94.6 | 28 / 35 | 6665 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| trm.Wrekt 1.1.6.f | 29 | 83% |
| fwb.Nine 1.0.1 | 17 | 100% |
| catcat20.Rabbit 0.001 | 11 | 91% |
| nz.jdc.nano.GridFu 1.0 | 4 | 100% |
| djdjdj.NanoSkunk10 1.0 | 1 | 100% |
| ntc.ControlledChaos 1.1.4 | 1 | 100% |

Hadur died in 13 of 70 rounds, at a mean tick of 1095. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| trm.Wrekt 1.1.6.f | 8 | 62% | 36 |
| fwb.Nine 1.0.1 | 2 | 15% | 6 |
| catcat20.Rabbit 0.001 | 1 | 8% | 13 |
| nz.jdc.nano.GridFu 1.0 | 1 | 8% | 6 |
| bayen.nut.Squirrel 1.615 | 1 | 8% | 1 |
| m3thos.mini.Eva01 0.5.5 | 0 | 0% | 4 |
| ntc.ControlledChaos 1.1.4 | 0 | 0% | 2 |
| djdjdj.NanoSkunk10 1.0 | 0 | 0% | 1 |
| sample.MyFirstJuniorRobot 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 66 rounds): 53413 melee ticks, 21288 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 18 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (66 rounds): longest scan gap while four or more were alive 15 ticks (66 rounds over 8); rounds whose longest gap at any count was over 8: 66; robots dropped as dead without a death event: 0.

Targeting waves (66 rounds): 16379 sent, 14789 reached their opponent, 3089 virtual hits (20.9% of those reached).

## Melee bench: F21

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 9 other Robocode JVMs running (hadur.bench.MeleeRunner x9), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 38 over 2 battles (19.0 per battle, most in one battle 21). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.4 | 94.6 | 49 / 70 | 1.49 | 21.5% | 12467 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 21.5% | 49 |
| eem.EvBot v4.6.16 | 2.0 | 16.0% | 14 |
| dummy.mini.Scimitar 1.01 | 3.0 | 14.1% | 1 |
| cf.RiO.RiOx 4.2.1 | 4.0 | 11.9% | 5 |
| eld.Hmm 1.0 | 5.0 | 8.4% | 2 |
| oa.weak.BotherBot 0.1 | 6.0 | 7.3% | 0 |
| PSW.Relentless 0.1 | 8.0 | 5.6% | 0 |
| el.JumpShoot 0.2 | 8.0 | 6.0% | 0 |
| fire219.CatBot 1.0 | 8.0 | 6.2% | 0 |
| arthord.MannyPacquiao Beta | 10.0 | 3.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.7 | 94.9 | 26 / 35 | 6214 |
| 2 | 1 | 72.1 | 94.3 | 23 / 35 | 6253 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.EvBot v4.6.16 | 40 | 75% |
| dummy.mini.Scimitar 1.01 | 13 | 92% |
| cf.RiO.RiOx 4.2.1 | 7 | 71% |
| eld.Hmm 1.0 | 2 | 50% |
| oa.weak.BotherBot 0.1 | 1 | 100% |

Hadur died in 22 of 70 rounds, at a mean tick of 1216. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.EvBot v4.6.16 | 11 | 50% | 34 |
| cf.RiO.RiOx 4.2.1 | 5 | 23% | 10 |
| dummy.mini.Scimitar 1.01 | 3 | 14% | 18 |
| eld.Hmm 1.0 | 2 | 9% | 6 |
| oa.weak.BotherBot 0.1 | 0 | 0% | 2 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 66 rounds): 60396 melee ticks, 33659 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 49 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (66 rounds): longest scan gap while four or more were alive 49 ticks (66 rounds over 8); rounds whose longest gap at any count was over 8: 66; robots dropped as dead without a death event: 0.

Targeting waves (66 rounds): 16754 sent, 15167 reached their opponent, 2440 virtual hits (16.1% of those reached).

## Melee bench: F22

hadur117.Hadur 3.26aa against 8 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 10 other Robocode JVMs running (hadur.bench.MeleeRunner x10), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 41 over 2 battles (20.5 per battle, most in one battle 22). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.2 | 88.6 | 40 / 70 | 1.91 | 20.8% | 9141 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 20.8% | 40 |
| pe.SandboxDT 2.71m | 2.5 | 16.2% | 16 |
| kvk.HebusLeTroll 0.35 | 2.5 | 15.8% | 10 |
| jlm.javaDisturbance 0.59 | 4.5 | 13.2% | 3 |
| bigpete.Stewie 1.0 | 4.5 | 11.9% | 1 |
| yk.JahRoslav 1.1 | 6.5 | 6.4% | 0 |
| tad.Dalek98 0.98 | 6.5 | 6.3% | 0 |
| gg.Squaraus 0.6 | 8.0 | 5.3% | 0 |
| pbg.NinjaX 1.2 | 9.0 | 4.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.5 | 90.0 | 20 / 35 | 4672 |
| 2 | 1 | 69.0 | 87.1 | 20 / 35 | 4469 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kvk.HebusLeTroll 0.35 | 19 | 79% |
| pe.SandboxDT 2.71m | 16 | 44% |
| jlm.javaDisturbance 0.59 | 15 | 93% |
| bigpete.Stewie 1.0 | 5 | 80% |

Hadur died in 30 of 70 rounds, at a mean tick of 935. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pe.SandboxDT 2.71m | 14 | 47% | 28 |
| kvk.HebusLeTroll 0.35 | 7 | 23% | 17 |
| tad.Dalek98 0.98 | 4 | 13% | 4 |
| jlm.javaDisturbance 0.59 | 3 | 10% | 14 |
| bigpete.Stewie 1.0 | 2 | 7% | 4 |
| yk.JahRoslav 1.1 | 0 | 0% | 2 |

Posture (Hadur's M records, 66 rounds): 48175 melee ticks, 17569 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 63 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (66 rounds): longest scan gap while four or more were alive 63 ticks (66 rounds over 8); rounds whose longest gap at any count was over 8: 66; robots dropped as dead without a death event: 0.

Targeting waves (66 rounds): 14274 sent, 12889 reached their opponent, 1699 virtual hits (13.2% of those reached).

## Melee bench: F23

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 10 other Robocode JVMs running (hadur.bench.MeleeRunner x10), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 47 over 2 battles (23.5 per battle, most in one battle 31). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.2 | 96.2 | 60 / 70 | 1.34 | 22.0% | 12656 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 22.0% | 60 |
| pe.SandboxLump 1.52 | 2.0 | 16.6% | 6 |
| cre.Karolos 0.32 | 3.0 | 13.5% | 3 |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 5.0 | 9.1% | 0 |
| stelo.RamTrackSurfer 1.2 | 5.5 | 9.1% | 1 |
| stelo.AreaTargetingBot 1.1 | 5.5 | 9.3% | 0 |
| cw.megas.Blade 0.8 | 6.0 | 8.9% | 0 |
| sample.Walls 1.0 | 8.0 | 6.7% | 0 |
| rrh.Iwillfindyou 2.0 | 9.0 | 2.8% | 0 |
| cli.WasteOfAmmo 1.0 | 10.0 | 2.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.0 | 95.9 | 28 / 35 | 6265 |
| 2 | 1 | 73.4 | 96.5 | 32 / 35 | 6391 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| pe.SandboxLump 1.52 | 39 | 92% |
| cre.Karolos 0.32 | 12 | 100% |
| stelo.AreaTargetingBot 1.1 | 6 | 100% |
| stelo.RamTrackSurfer 1.2 | 4 | 75% |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 2 | 100% |
| sample.Walls 1.0 | 1 | 100% |

Hadur died in 10 of 70 rounds, at a mean tick of 828. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pe.SandboxLump 1.52 | 5 | 50% | 38 |
| cre.Karolos 0.32 | 4 | 40% | 17 |
| stelo.RamTrackSurfer 1.2 | 1 | 10% | 3 |
| stelo.AreaTargetingBot 1.1 | 0 | 0% | 6 |
| cw.megas.Blade 0.8 | 0 | 0% | 3 |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 0 | 0% | 1 |
| sample.Walls 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 66 rounds): 38452 melee ticks, 15994 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 25 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (66 rounds): longest scan gap while four or more were alive 25 ticks (66 rounds over 8); rounds whose longest gap at any count was over 8: 66; robots dropped as dead without a death event: 0.

Targeting waves (66 rounds): 11778 sent, 10152 reached their opponent, 2752 virtual hits (27.1% of those reached).

## Melee bench: F24

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 10 other Robocode JVMs running (hadur.bench.MeleeRunner x10), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 45 over 2 battles (22.5 per battle, most in one battle 25). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.9 | 91.3 | 44 / 70 | 1.79 | 19.6% | 9536 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 19.6% | 44 |
| florent.XSeries.X2 0.12 | 3.0 | 12.9% | 8 |
| rz.GlowBlowMelee 1.4 | 3.0 | 13.7% | 7 |
| pedersen.Ugluk 1.1.1 | 3.5 | 11.9% | 4 |
| davidalves.Phoenix 0.54 | 4.5 | 11.4% | 4 |
| oog.melee.Corsair 1.0 | 6.0 | 9.4% | 3 |
| stelo.SoJNanoMelee 1.1 | 7.0 | 7.3% | 0 |
| lunchie.Lunchbox 0.93 | 8.0 | 5.5% | 0 |
| as.FrankTheTank 1.3 | 9.0 | 4.8% | 0 |
| evd.X1 0.01 | 10.0 | 3.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.0 | 91.1 | 24 / 35 | 4675 |
| 2 | 1 | 69.7 | 91.4 | 20 / 35 | 4861 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rz.GlowBlowMelee 1.4 | 16 | 75% |
| florent.XSeries.X2 0.12 | 11 | 91% |
| pedersen.Ugluk 1.1.1 | 10 | 90% |
| davidalves.Phoenix 0.54 | 10 | 80% |
| oog.melee.Corsair 1.0 | 5 | 80% |
| stelo.SoJNanoMelee 1.1 | 1 | 100% |

Hadur died in 26 of 70 rounds, at a mean tick of 768. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pedersen.Ugluk 1.1.1 | 8 | 31% | 17 |
| florent.XSeries.X2 0.12 | 7 | 27% | 15 |
| oog.melee.Corsair 1.0 | 5 | 19% | 9 |
| rz.GlowBlowMelee 1.4 | 4 | 15% | 18 |
| davidalves.Phoenix 0.54 | 2 | 8% | 9 |
| as.FrankTheTank 1.3 | 0 | 0% | 1 |
| stelo.SoJNanoMelee 1.1 | 0 | 0% | 1 |

Posture (Hadur's M records, 66 rounds): 46183 melee ticks, 15992 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 34 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (66 rounds): longest scan gap while four or more were alive 34 ticks (66 rounds over 8); rounds whose longest gap at any count was over 8: 66; robots dropped as dead without a death event: 0.

Targeting waves (66 rounds): 15228 sent, 13493 reached their opponent, 2434 virtual hits (18.0% of those reached).

## Melee bench: F25

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 10 other Robocode JVMs running (hadur.bench.MeleeRunner x10), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 64 over 2 battles (32.0 per battle, most in one battle 35). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.9 | 86.5 | 42 / 70 | 2.21 | 18.4% | 8188 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 18.4% | 42 |
| voidious.mini.BrokenSword 2.0.3 | 3.0 | 13.4% | 8 |
| voidious.micro.BlitzBat 1.05 | 3.0 | 12.5% | 6 |
| jdw.Hurricane 1.4 | 3.0 | 12.4% | 9 |
| ds.Oo 2.2 | 5.5 | 9.7% | 3 |
| gre.svman4.Morfeas 1.4.1 | 5.5 | 9.9% | 2 |
| awesomeness.Elite 1.0 | 7.5 | 6.4% | 0 |
| adt.Ar2 1.1 | 7.5 | 6.9% | 0 |
| amk.ChumbaMini 0.2 | 9.5 | 5.1% | 0 |
| gjr.Cephalosporin 0.1 | 9.5 | 5.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.2 | 89.5 | 24 / 35 | 4153 |
| 2 | 1 | 66.6 | 83.5 | 18 / 35 | 4035 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| voidious.mini.BrokenSword 2.0.3 | 15 | 80% |
| jdw.Hurricane 1.4 | 13 | 85% |
| voidious.micro.BlitzBat 1.05 | 9 | 89% |
| gre.svman4.Morfeas 1.4.1 | 6 | 83% |
| ds.Oo 2.2 | 2 | 100% |
| awesomeness.Elite 1.0 | 1 | 100% |
| amk.ChumbaMini 0.2 | 1 | 100% |
| adt.Ar2 1.1 | 1 | 100% |
| gjr.Cephalosporin 0.1 | 1 | 100% |

Hadur died in 28 of 70 rounds, at a mean tick of 622. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| voidious.micro.BlitzBat 1.05 | 8 | 29% | 17 |
| voidious.mini.BrokenSword 2.0.3 | 7 | 25% | 21 |
| jdw.Hurricane 1.4 | 3 | 11% | 10 |
| gre.svman4.Morfeas 1.4.1 | 3 | 11% | 8 |
| awesomeness.Elite 1.0 | 3 | 11% | 3 |
| adt.Ar2 1.1 | 2 | 7% | 4 |
| ds.Oo 2.2 | 2 | 7% | 4 |
| gjr.Cephalosporin 0.1 | 0 | 0% | 3 |

Posture (Hadur's M records, 66 rounds): 40977 melee ticks, 8063 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 24 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (66 rounds): longest scan gap while four or more were alive 24 ticks (66 rounds over 8); rounds whose longest gap at any count was over 8: 66; robots dropped as dead without a death event: 0.

Targeting waves (66 rounds): 14519 sent, 12914 reached their opponent, 2025 virtual hits (15.7% of those reached).

## Melee bench: F26

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 66 over 2 battles (33.0 per battle, most in one battle 35). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.6 | 96.0 | 56 / 70 | 1.36 | 22.5% | 14214 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 22.5% | 56 |
| ak.Fermat 2.0 | 2.0 | 15.1% | 9 |
| lrem.Spectre 0.4.4 | 3.5 | 11.9% | 2 |
| shu.nitro.LENIN .T34 | 3.5 | 11.7% | 1 |
| js.PinBall 1.6 | 5.0 | 10.5% | 2 |
| jaybot.adv.bots.JayBot 2.0 | 6.0 | 9.4% | 0 |
| gh.mini.GrubbmOne 1.0 | 7.0 | 6.8% | 0 |
| fullsail.LaxativeTeaTwo 1.0 | 8.0 | 6.3% | 0 |
| sample.SpinBot 1.0 | 9.0 | 4.2% | 0 |
| logiblocs.SittingDroid 1.0 | 10.0 | 1.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.9 | 93.7 | 25 / 35 | 6969 |
| 2 | 1 | 74.2 | 98.4 | 31 / 35 | 7245 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| ak.Fermat 2.0 | 24 | 75% |
| shu.nitro.LENIN .T34 | 16 | 100% |
| lrem.Spectre 0.4.4 | 13 | 92% |
| js.PinBall 1.6 | 6 | 83% |
| fullsail.LaxativeTeaTwo 1.0 | 3 | 100% |
| jaybot.adv.bots.JayBot 2.0 | 2 | 100% |

Hadur died in 15 of 70 rounds, at a mean tick of 1097. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| ak.Fermat 2.0 | 8 | 53% | 28 |
| lrem.Spectre 0.4.4 | 3 | 20% | 9 |
| js.PinBall 1.6 | 3 | 20% | 7 |
| fullsail.LaxativeTeaTwo 1.0 | 1 | 7% | 4 |
| shu.nitro.LENIN .T34 | 0 | 0% | 18 |
| jaybot.adv.bots.JayBot 2.0 | 0 | 0% | 4 |

Posture (Hadur's M records, 66 rounds): 51777 melee ticks, 18431 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 16 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (66 rounds): longest scan gap while four or more were alive 16 ticks (66 rounds over 8); rounds whose longest gap at any count was over 8: 66; robots dropped as dead without a death event: 0.

Targeting waves (66 rounds): 16161 sent, 14556 reached their opponent, 3376 virtual hits (23.2% of those reached).

## Melee bench: F27

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 68 over 2 battles (34.0 per battle, most in one battle 34). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.5 | 97.9 | 63 / 70 | 1.19 | 22.1% | 11326 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 22.1% | 63 |
| mk.Alpha 0.2.1 | 2.0 | 13.4% | 5 |
| EH.Eagle 1.0.6 | 3.0 | 10.7% | 0 |
| throxbot.ThroxBot 0.1 | 5.0 | 9.0% | 1 |
| techdude.kombat.FlamingKombat 1.5 | 5.0 | 9.4% | 0 |
| wee.Gem 1.8.4 | 5.0 | 9.2% | 0 |
| joe.ADinosaur 1.0 | 7.5 | 8.3% | 0 |
| sheldor.melee.nano.TestMelee 0.1 | 8.0 | 7.6% | 1 |
| caimano.Furia_Ceca 0.22 | 8.5 | 7.0% | 0 |
| cs.Grudge 1.0 | 10.0 | 3.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.4 | 96.5 | 30 / 35 | 5765 |
| 2 | 1 | 72.5 | 99.4 | 33 / 35 | 5561 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| mk.Alpha 0.2.1 | 36 | 89% |
| techdude.kombat.FlamingKombat 1.5 | 8 | 100% |
| EH.Eagle 1.0.6 | 8 | 100% |
| throxbot.ThroxBot 0.1 | 6 | 83% |
| caimano.Furia_Ceca 0.22 | 4 | 100% |
| wee.Gem 1.8.4 | 3 | 100% |
| sheldor.melee.nano.TestMelee 0.1 | 2 | 100% |
| joe.ADinosaur 1.0 | 1 | 100% |

Hadur died in 7 of 70 rounds, at a mean tick of 922. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| mk.Alpha 0.2.1 | 4 | 57% | 30 |
| throxbot.ThroxBot 0.1 | 1 | 14% | 8 |
| sheldor.melee.nano.TestMelee 0.1 | 1 | 14% | 3 |
| joe.ADinosaur 1.0 | 1 | 14% | 2 |
| EH.Eagle 1.0.6 | 0 | 0% | 13 |
| techdude.kombat.FlamingKombat 1.5 | 0 | 0% | 10 |
| wee.Gem 1.8.4 | 0 | 0% | 2 |
| caimano.Furia_Ceca 0.22 | 0 | 0% | 2 |

Posture (Hadur's M records, 67 rounds): 44777 melee ticks, 15867 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 24 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (67 rounds): longest scan gap while four or more were alive 24 ticks (67 rounds over 8); rounds whose longest gap at any count was over 8: 67; robots dropped as dead without a death event: 0.

Targeting waves (67 rounds): 14297 sent, 12615 reached their opponent, 2727 virtual hits (21.6% of those reached).

## Melee bench: F28

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 55 over 2 battles (27.5 per battle, most in one battle 29). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.6 | 87.0 | 43 / 70 | 2.17 | 18.2% | 8183 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 18.2% | 43 |
| kid.test.NightFox .2 | 2.0 | 15.1% | 12 |
| uji.Antique 1.0 | 3.0 | 12.4% | 8 |
| pfvicm.Sobieski 7.2.3b | 4.5 | 10.3% | 2 |
| qohnil.blot.BlotBot 3.61 | 4.5 | 10.4% | 4 |
| amk.ChumbaWumba 0.3 | 6.5 | 8.8% | 0 |
| ahr.ice.Ice 1.0.2 | 6.5 | 8.4% | 1 |
| matt.advanced.Katana 1.0 | 8.0 | 6.3% | 0 |
| stelo.Lifestealer 1.0 | 9.0 | 5.6% | 0 |
| stelo.PianistNano 1.2 | 10.0 | 4.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 67.7 | 86.3 | 21 / 35 | 4245 |
| 2 | 1 | 67.5 | 87.6 | 22 / 35 | 3938 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kid.test.NightFox .2 | 18 | 83% |
| uji.Antique 1.0 | 18 | 89% |
| qohnil.blot.BlotBot 3.61 | 6 | 83% |
| amk.ChumbaWumba 0.3 | 3 | 100% |
| pfvicm.Sobieski 7.2.3b | 2 | 100% |
| matt.advanced.Katana 1.0 | 1 | 100% |
| stelo.PianistNano 1.2 | 1 | 100% |

Hadur died in 27 of 70 rounds, at a mean tick of 646. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kid.test.NightFox .2 | 8 | 30% | 14 |
| pfvicm.Sobieski 7.2.3b | 6 | 22% | 11 |
| uji.Antique 1.0 | 5 | 19% | 22 |
| qohnil.blot.BlotBot 3.61 | 5 | 19% | 13 |
| amk.ChumbaWumba 0.3 | 2 | 7% | 4 |
| ahr.ice.Ice 1.0.2 | 1 | 4% | 2 |
| matt.advanced.Katana 1.0 | 0 | 0% | 2 |
| stelo.PianistNano 1.2 | 0 | 0% | 1 |

Posture (Hadur's M records, 67 rounds): 42013 melee ticks, 12440 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 33 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (67 rounds): longest scan gap while four or more were alive 33 ticks (67 rounds over 8); rounds whose longest gap at any count was over 8: 67; robots dropped as dead without a death event: 0.

Targeting waves (67 rounds): 14038 sent, 12364 reached their opponent, 1543 virtual hits (12.5% of those reached).

## Melee bench: F29

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 10 other Robocode JVMs running (hadur.bench.MeleeRunner x10), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 49 over 2 battles (24.5 per battle, most in one battle 25). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.5 | 91.6 | 48 / 70 | 1.76 | 20.8% | 10856 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 20.8% | 48 |
| deewiant.Anomaly 0.2 | 2.5 | 14.1% | 6 |
| zyx.mega.YersiniaPestis 3.1 | 2.5 | 15.4% | 13 |
| myl.micro.Troodon 1.10 | 4.0 | 11.8% | 2 |
| jok.PheonixM 0.1.2 | 5.0 | 10.2% | 2 |
| ph.melee.ArcherME 0.3 | 6.0 | 8.0% | 0 |
| DBall.Anarchy 0.1 | 8.0 | 5.6% | 0 |
| jangs.ns51 1.0 | 8.5 | 4.6% | 0 |
| fullsail.TimbotNoPrediction 1.0 | 8.5 | 5.2% | 0 |
| ap.Frederick 1.1 | 9.0 | 4.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.3 | 91.4 | 24 / 35 | 5324 |
| 2 | 1 | 71.7 | 91.7 | 24 / 35 | 5532 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| deewiant.Anomaly 0.2 | 22 | 77% |
| zyx.mega.YersiniaPestis 3.1 | 20 | 85% |
| jok.PheonixM 0.1.2 | 6 | 100% |
| myl.micro.Troodon 1.10 | 5 | 100% |
| ap.Frederick 1.1 | 2 | 100% |
| DBall.Anarchy 0.1 | 1 | 100% |

Hadur died in 22 of 70 rounds, at a mean tick of 967. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| deewiant.Anomaly 0.2 | 10 | 45% | 27 |
| zyx.mega.YersiniaPestis 3.1 | 5 | 23% | 20 |
| myl.micro.Troodon 1.10 | 3 | 14% | 8 |
| jok.PheonixM 0.1.2 | 2 | 9% | 8 |
| ph.melee.ArcherME 0.3 | 2 | 9% | 3 |
| DBall.Anarchy 0.1 | 0 | 0% | 2 |
| fullsail.TimbotNoPrediction 1.0 | 0 | 0% | 2 |

Posture (Hadur's M records, 66 rounds): 52947 melee ticks, 23880 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 22 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (66 rounds): longest scan gap while four or more were alive 22 ticks (66 rounds over 8); rounds whose longest gap at any count was over 8: 66; robots dropped as dead without a death event: 0.

Targeting waves (66 rounds): 16883 sent, 15318 reached their opponent, 2273 virtual hits (14.8% of those reached).

## Melee bench: F30

hadur117.Hadur 3.26aa against 8 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 10 other Robocode JVMs running (hadur.bench.MeleeRunner x10), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 54 over 2 battles (27.0 per battle, most in one battle 30). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.4 | 86.3 | 36 / 70 | 2.10 | 20.3% | 9553 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 20.3% | 36 |
| darkcanuck.B26354 1.06 | 2.0 | 15.6% | 14 |
| stelo.PastFuture 2.3.2 | 3.0 | 14.3% | 9 |
| oog.melee.Capulet 1.2 | 4.0 | 12.7% | 7 |
| intruder.PrairieWolf 2.61 | 5.5 | 9.8% | 2 |
| tripphippy.Alice 1.1 | 5.5 | 9.5% | 2 |
| ntc.Opposite 1.5 | 7.0 | 8.1% | 0 |
| fowl3628800.LightningBolt 2.6.0 | 8.0 | 6.9% | 0 |
| GarmBox.Anger 1.0 | 9.0 | 2.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.4 | 86.1 | 17 / 35 | 4935 |
| 2 | 1 | 68.4 | 86.4 | 19 / 35 | 4618 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| darkcanuck.B26354 1.06 | 22 | 68% |
| stelo.PastFuture 2.3.2 | 12 | 58% |
| oog.melee.Capulet 1.2 | 7 | 71% |
| intruder.PrairieWolf 2.61 | 6 | 100% |
| tripphippy.Alice 1.1 | 2 | 50% |
| ntc.Opposite 1.5 | 1 | 100% |
| fowl3628800.LightningBolt 2.6.0 | 1 | 100% |

Hadur died in 35 of 70 rounds, at a mean tick of 910. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| darkcanuck.B26354 1.06 | 15 | 43% | 30 |
| stelo.PastFuture 2.3.2 | 8 | 23% | 17 |
| oog.melee.Capulet 1.2 | 5 | 14% | 10 |
| tripphippy.Alice 1.1 | 4 | 11% | 5 |
| intruder.PrairieWolf 2.61 | 1 | 3% | 5 |
| fowl3628800.LightningBolt 2.6.0 | 1 | 3% | 2 |
| ntc.Opposite 1.5 | 1 | 3% | 1 |

Posture (Hadur's M records, 66 rounds): 51670 melee ticks, 18200 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 31 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (66 rounds): longest scan gap while four or more were alive 31 ticks (66 rounds over 8); rounds whose longest gap at any count was over 8: 66; robots dropped as dead without a death event: 0.

Targeting waves (66 rounds): 15103 sent, 13569 reached their opponent, 2294 virtual hits (16.9% of those reached).

## Melee bench: F31

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 10 other Robocode JVMs running (hadur.bench.MeleeRunner x10), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 56 over 2 battles (28.0 per battle, most in one battle 32). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 65.8 | 81.0 | 23 / 70 | 2.71 | 16.7% | 8355 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| abc.Shadow 3.84i | 1.0 | 18.1% | 34 |
| hadur117.Hadur 3.26aa | 2.0 | 16.7% | 23 |
| gh.mini.Griezel 0.2 | 3.5 | 12.0% | 10 |
| spinnercat.micro.Tyger 0.1 | 4.0 | 11.6% | 1 |
| d414.nano.Quantum 1.0.0 | 4.5 | 11.0% | 1 |
| timmit.nano.TimDog 0.33 | 6.5 | 7.0% | 1 |
| gh.nano.Grofvuil 0.2 | 6.5 | 7.3% | 0 |
| fm.mammillarias 1.3 | 8.5 | 5.8% | 0 |
| Gecko.ultimateGeckoBot 1.0 | 9.0 | 5.4% | 0 |
| tlp.ThreeLeggedPig 1 | 9.5 | 5.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 65.2 | 80.0 | 12 / 35 | 3998 |
| 2 | 2 | 66.5 | 81.9 | 11 / 35 | 4357 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| abc.Shadow 3.84i | 22 | 41% |
| gh.mini.Griezel 0.2 | 9 | 44% |
| d414.nano.Quantum 1.0.0 | 6 | 100% |
| spinnercat.micro.Tyger 0.1 | 2 | 100% |
| timmit.nano.TimDog 0.33 | 1 | 0% |
| Gecko.ultimateGeckoBot 1.0 | 1 | 100% |
| tlp.ThreeLeggedPig 1 | 1 | 100% |

Hadur died in 47 of 70 rounds, at a mean tick of 804. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| abc.Shadow 3.84i | 21 | 45% | 32 |
| gh.mini.Griezel 0.2 | 12 | 26% | 16 |
| d414.nano.Quantum 1.0.0 | 5 | 11% | 10 |
| spinnercat.micro.Tyger 0.1 | 5 | 11% | 6 |
| gh.nano.Grofvuil 0.2 | 2 | 4% | 3 |
| timmit.nano.TimDog 0.33 | 2 | 4% | 2 |
| Gecko.ultimateGeckoBot 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 68 rounds): 50008 melee ticks, 12598 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 46 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (68 rounds): longest scan gap while four or more were alive 46 ticks (68 rounds over 8); rounds whose longest gap at any count was over 8: 68; robots dropped as dead without a death event: 0.

Targeting waves (68 rounds): 16032 sent, 14307 reached their opponent, 2222 virtual hits (15.5% of those reached).

## Melee bench: F32

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 10 other Robocode JVMs running (hadur.bench.MeleeRunner x10), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 58 over 2 battles (29.0 per battle, most in one battle 35). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.3 | 93.5 | 54 / 70 | 1.59 | 20.3% | 10206 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 20.3% | 54 |
| kawigi.sbf.FloodHT 0.9.2 | 2.0 | 14.6% | 8 |
| apc.botM 3.0 | 3.5 | 11.6% | 2 |
| vjik.UnViolation 1.1 | 4.0 | 10.2% | 2 |
| lxx.ConceptA 0.8 | 4.5 | 10.0% | 0 |
| bayen.UbaMicro 1.4 | 6.0 | 8.8% | 2 |
| yk.JahMicro 1.0 | 7.0 | 7.0% | 2 |
| panzer.Panzer 0.2 | 8.5 | 6.3% | 0 |
| conscience.Electron 1.3g | 8.5 | 6.0% | 0 |
| donjezza.Jezza 1.0 | 10.0 | 5.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.0 | 92.4 | 27 / 35 | 4979 |
| 2 | 1 | 70.6 | 94.6 | 27 / 35 | 5227 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kawigi.sbf.FloodHT 0.9.2 | 29 | 86% |
| apc.botM 3.0 | 12 | 100% |
| vjik.UnViolation 1.1 | 7 | 86% |
| lxx.ConceptA 0.8 | 5 | 100% |
| donjezza.Jezza 1.0 | 3 | 100% |
| yk.JahMicro 1.0 | 2 | 50% |
| bayen.UbaMicro 1.4 | 2 | 100% |

Hadur died in 16 of 70 rounds, at a mean tick of 786. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| bayen.UbaMicro 1.4 | 4 | 25% | 8 |
| kawigi.sbf.FloodHT 0.9.2 | 3 | 19% | 22 |
| lxx.ConceptA 0.8 | 3 | 19% | 6 |
| yk.JahMicro 1.0 | 3 | 19% | 3 |
| vjik.UnViolation 1.1 | 2 | 13% | 12 |
| conscience.Electron 1.3g | 1 | 6% | 2 |
| apc.botM 3.0 | 0 | 0% | 15 |
| panzer.Panzer 0.2 | 0 | 0% | 1 |
| donjezza.Jezza 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 66 rounds): 41895 melee ticks, 15921 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 57 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (66 rounds): longest scan gap while four or more were alive 57 ticks (66 rounds over 8); rounds whose longest gap at any count was over 8: 66; robots dropped as dead without a death event: 0.

Targeting waves (66 rounds): 13653 sent, 12010 reached their opponent, 2095 virtual hits (17.4% of those reached).

## Melee bench: F33

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 10 other Robocode JVMs running (hadur.bench.MeleeRunner x10), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 37 over 2 battles (18.5 per battle, most in one battle 21). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.3 | 90.5 | 44 / 70 | 1.86 | 19.9% | 10150 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 19.9% | 44 |
| maribo.Quester 0.3 | 2.0 | 14.6% | 12 |
| gre.svman4.Leonidas 1.3.2 | 3.5 | 12.3% | 7 |
| sheldor.melee.nano.NaturalScience 1.2.1 | 3.5 | 12.2% | 4 |
| labg.Cataclysm 2.05 | 5.0 | 10.3% | 3 |
| baal.nano.N 1.42 | 6.0 | 9.1% | 0 |
| kinsen.melee.Angsaichmophobia 1.8c | 7.0 | 8.4% | 0 |
| zyx.micro.Ant 1.1 | 8.0 | 5.3% | 0 |
| sanja.First 0.1 | 9.0 | 4.6% | 0 |
| com.blogspot.malinkody.DestrobotMalin 1.0 | 10.0 | 3.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.7 | 87.6 | 19 / 35 | 5049 |
| 2 | 1 | 71.0 | 93.3 | 25 / 35 | 5101 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| maribo.Quester 0.3 | 19 | 79% |
| gre.svman4.Leonidas 1.3.2 | 16 | 88% |
| sheldor.melee.nano.NaturalScience 1.2.1 | 10 | 70% |
| labg.Cataclysm 2.05 | 8 | 75% |
| kinsen.melee.Angsaichmophobia 1.8c | 2 | 100% |

Hadur died in 26 of 70 rounds, at a mean tick of 1113. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| maribo.Quester 0.3 | 8 | 31% | 21 |
| sheldor.melee.nano.NaturalScience 1.2.1 | 7 | 27% | 21 |
| gre.svman4.Leonidas 1.3.2 | 6 | 23% | 12 |
| labg.Cataclysm 2.05 | 2 | 8% | 10 |
| kinsen.melee.Angsaichmophobia 1.8c | 2 | 8% | 3 |
| zyx.micro.Ant 1.1 | 1 | 4% | 1 |
| baal.nano.N 1.42 | 0 | 0% | 1 |

Posture (Hadur's M records, 67 rounds): 58125 melee ticks, 20362 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 33 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (67 rounds): longest scan gap while four or more were alive 33 ticks (67 rounds over 8); rounds whose longest gap at any count was over 8: 67; robots dropped as dead without a death event: 0.

Targeting waves (67 rounds): 18105 sent, 16483 reached their opponent, 2258 virtual hits (13.7% of those reached).

## Melee bench: F34

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 9 other Robocode JVMs running (hadur.bench.MeleeRunner x9), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 32 over 2 battles (16.0 per battle, most in one battle 20). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.1 | 91.9 | 40 / 70 | 1.73 | 19.9% | 11234 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 19.9% | 40 |
| stelo.Spread 0.9 | 2.5 | 15.9% | 16 |
| kid.Gladiator .7.2 | 2.5 | 16.2% | 10 |
| jcs.Seth 1.8 | 4.0 | 11.3% | 4 |
| tcf.Reach 3 | 5.0 | 10.4% | 0 |
| cli.Dancer 1.1 | 6.0 | 9.1% | 0 |
| ratosh.Wesco 1.4 | 7.0 | 7.0% | 0 |
| amk.Punbot.Punbot 0.01 | 8.0 | 4.7% | 0 |
| sample.VelociRobot 1.0 | 9.0 | 3.1% | 0 |
| sample.RamFire 1.0 | 10.0 | 2.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.8 | 91.7 | 19 / 35 | 5332 |
| 2 | 1 | 71.3 | 92.1 | 21 / 35 | 5902 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| stelo.Spread 0.9 | 30 | 70% |
| kid.Gladiator .7.2 | 19 | 74% |
| jcs.Seth 1.8 | 5 | 80% |
| ratosh.Wesco 1.4 | 1 | 100% |

Hadur died in 30 of 70 rounds, at a mean tick of 1181. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| stelo.Spread 0.9 | 16 | 53% | 35 |
| kid.Gladiator .7.2 | 11 | 37% | 20 |
| jcs.Seth 1.8 | 3 | 10% | 6 |
| tcf.Reach 3 | 0 | 0% | 5 |
| cli.Dancer 1.1 | 0 | 0% | 3 |
| ratosh.Wesco 1.4 | 0 | 0% | 1 |

Posture (Hadur's M records, 67 rounds): 56977 melee ticks, 28497 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 42 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (67 rounds): longest scan gap while four or more were alive 42 ticks (67 rounds over 8); rounds whose longest gap at any count was over 8: 67; robots dropped as dead without a death event: 0.

Targeting waves (67 rounds): 17401 sent, 15699 reached their opponent, 2519 virtual hits (16.0% of those reached).

## Melee bench: F35

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 32 over 2 battles (16.0 per battle, most in one battle 18). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.5 | 85.4 | 28 / 70 | 2.31 | 17.6% | 8518 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| cz.libors.Ogi v1 | 1.0 | 19.0% | 36 |
| hadur117.Hadur 3.26aa | 2.0 | 17.6% | 28 |
| gh.mini.Gruwel 0.9 | 3.0 | 13.3% | 6 |
| rz.HawkOnFire 0.1 | 4.5 | 10.9% | 0 |
| dmh.robocode.robot.BlackDeath 9.2 | 4.5 | 11.2% | 1 |
| wit.Chuliath 1.0 | 6.5 | 6.8% | 0 |
| amk.ShizzleStiX.ShizzleStiX 0.6 | 7.0 | 5.9% | 0 |
| myl.nano.KomoriNinja 1.1 | 7.5 | 5.8% | 0 |
| stelo.MyAgileRobot 0.2 | 9.5 | 4.8% | 0 |
| dans.Cinnamon 1.2 | 9.5 | 4.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 66.8 | 83.5 | 13 / 35 | 4133 |
| 2 | 2 | 68.1 | 87.3 | 15 / 35 | 4385 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| cz.libors.Ogi v1 | 33 | 48% |
| gh.mini.Gruwel 0.9 | 12 | 67% |
| rz.HawkOnFire 0.1 | 2 | 100% |
| dmh.robocode.robot.BlackDeath 9.2 | 2 | 100% |

Hadur died in 43 of 70 rounds, at a mean tick of 1144. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| cz.libors.Ogi v1 | 25 | 58% | 44 |
| gh.mini.Gruwel 0.9 | 8 | 19% | 15 |
| dmh.robocode.robot.BlackDeath 9.2 | 4 | 9% | 5 |
| amk.ShizzleStiX.ShizzleStiX 0.6 | 3 | 7% | 3 |
| rz.HawkOnFire 0.1 | 2 | 5% | 3 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 67 rounds): 48322 melee ticks, 35368 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 31 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (67 rounds): longest scan gap while four or more were alive 31 ticks (67 rounds over 8); rounds whose longest gap at any count was over 8: 67; robots dropped as dead without a death event: 0.

Targeting waves (67 rounds): 14869 sent, 13228 reached their opponent, 2077 virtual hits (15.7% of those reached).

## Melee bench: F36

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 7 other Robocode JVMs running (hadur.bench.MeleeRunner x7), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 57 over 2 battles (28.5 per battle, most in one battle 31). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.6 | 91.4 | 52 / 70 | 1.77 | 21.1% | 11752 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 21.1% | 52 |
| bzdp.Pansy 2.1 | 2.0 | 13.2% | 8 |
| alpha.RainingFire 1.0 | 4.0 | 11.5% | 3 |
| bvh.micro.Freya 0.3 | 4.0 | 11.6% | 5 |
| mz.Cork 0.1 | 4.0 | 11.2% | 1 |
| bvh.mini.Fenrir 0.39 | 6.5 | 9.3% | 1 |
| m3thos.Eva02 0.7.1 | 6.5 | 9.3% | 0 |
| squidM.TentalceMeleeNano 1.1 | 8.0 | 5.8% | 1 |
| dl.BetterWalls 1.0 | 9.0 | 4.4% | 0 |
| sample.MyFirstRobot 1.0 | 10.0 | 2.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.2 | 95.9 | 29 / 35 | 6124 |
| 2 | 1 | 70.1 | 87.0 | 23 / 35 | 5628 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| bzdp.Pansy 2.1 | 17 | 82% |
| bvh.micro.Freya 0.3 | 12 | 92% |
| mz.Cork 0.1 | 11 | 100% |
| alpha.RainingFire 1.0 | 9 | 78% |
| m3thos.Eva02 0.7.1 | 5 | 100% |
| bvh.mini.Fenrir 0.39 | 4 | 100% |

Hadur died in 19 of 70 rounds, at a mean tick of 740. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| bzdp.Pansy 2.1 | 5 | 26% | 21 |
| alpha.RainingFire 1.0 | 4 | 21% | 11 |
| bvh.micro.Freya 0.3 | 3 | 16% | 12 |
| mz.Cork 0.1 | 2 | 11% | 15 |
| bvh.mini.Fenrir 0.39 | 2 | 11% | 5 |
| m3thos.Eva02 0.7.1 | 1 | 5% | 4 |
| squidM.TentalceMeleeNano 1.1 | 1 | 5% | 1 |
| dl.BetterWalls 1.0 | 0 | 0% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 66 rounds): 45730 melee ticks, 13987 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 41 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (66 rounds): longest scan gap while four or more were alive 41 ticks (66 rounds over 8); rounds whose longest gap at any count was over 8: 66; robots dropped as dead without a death event: 0.

Targeting waves (66 rounds): 15678 sent, 14124 reached their opponent, 2719 virtual hits (19.3% of those reached).

## Melee bench: F37

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 67 over 2 battles (33.5 per battle, most in one battle 36). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.7 | 85.9 | 52 / 70 | 2.27 | 18.9% | 11071 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 18.9% | 52 |
| com.syncleus.robocode.Dreadnaught 0.1 | 3.0 | 10.5% | 2 |
| germ.TheMind .2 | 3.0 | 11.2% | 2 |
| EBBU.Sim2 1.02 | 5.0 | 9.7% | 0 |
| mb.Beast 0.1 | 5.5 | 8.5% | 6 |
| stelo.UntouchableNano 1.3 | 6.0 | 9.0% | 2 |
| agrach.Dalek 1.0 | 7.0 | 8.6% | 1 |
| lmk.ACPFinal 0.1 | 7.5 | 8.1% | 3 |
| skm.Ryubot 1.0 | 8.5 | 7.6% | 2 |
| mn.nano.perceptual.Impact 1.3.0 | 8.5 | 7.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.0 | 92.7 | 29 / 35 | 6071 |
| 2 | 1 | 65.4 | 79.0 | 23 / 35 | 5000 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| germ.TheMind .2 | 12 | 100% |
| EBBU.Sim2 1.02 | 11 | 100% |
| stelo.UntouchableNano 1.3 | 9 | 89% |
| agrach.Dalek 1.0 | 7 | 100% |
| lmk.ACPFinal 0.1 | 5 | 100% |
| mb.Beast 0.1 | 4 | 75% |
| skm.Ryubot 1.0 | 4 | 75% |
| com.syncleus.robocode.Dreadnaught 0.1 | 3 | 100% |

Hadur died in 18 of 70 rounds, at a mean tick of 390. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| mb.Beast 0.1 | 5 | 28% | 10 |
| com.syncleus.robocode.Dreadnaught 0.1 | 4 | 22% | 9 |
| mn.nano.perceptual.Impact 1.3.0 | 4 | 22% | 5 |
| EBBU.Sim2 1.02 | 3 | 17% | 14 |
| stelo.UntouchableNano 1.3 | 1 | 6% | 11 |
| skm.Ryubot 1.0 | 1 | 6% | 2 |
| germ.TheMind .2 | 0 | 0% | 8 |
| agrach.Dalek 1.0 | 0 | 0% | 7 |
| lmk.ACPFinal 0.1 | 0 | 0% | 3 |

Posture (Hadur's M records, 66 rounds): 29398 melee ticks, 9681 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 25 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (66 rounds): longest scan gap while four or more were alive 25 ticks (66 rounds over 8); rounds whose longest gap at any count was over 8: 66; robots dropped as dead without a death event: 0.

Targeting waves (66 rounds): 9937 sent, 8350 reached their opponent, 2459 virtual hits (29.4% of those reached).

## Melee bench: F38

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 10 other Robocode JVMs running (hadur.bench.MeleeRunner x10), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 51 over 2 battles (25.5 per battle, most in one battle 29). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.4 | 91.4 | 48 / 70 | 1.77 | 19.9% | 10329 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 19.9% | 48 |
| justin.Mallais 14.0 | 2.0 | 15.1% | 11 |
| bvh.mini.Freya 0.55 | 3.0 | 13.5% | 5 |
| cs.Wren 1.0 | 4.5 | 10.5% | 2 |
| bts.mega.Gnarly 1.4 | 4.5 | 10.3% | 3 |
| kdf.KoulDestroyer 1.0 | 6.0 | 9.1% | 1 |
| davidalves.net.DuelistNanoMelee 1.01 | 7.0 | 8.3% | 0 |
| kawigi.spare.SpareParts 0.7.6nosnd | 8.0 | 6.4% | 0 |
| matt.UnderDark3 2.4.34 | 9.5 | 3.6% | 0 |
| bzdp.BoxCar 2.0 | 9.5 | 3.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.2 | 88.6 | 23 / 35 | 5312 |
| 2 | 1 | 70.7 | 94.3 | 25 / 35 | 5017 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| justin.Mallais 14.0 | 22 | 82% |
| bvh.mini.Freya 0.55 | 16 | 75% |
| bts.mega.Gnarly 1.4 | 8 | 75% |
| cs.Wren 1.0 | 7 | 100% |
| kdf.KoulDestroyer 1.0 | 4 | 75% |
| kawigi.spare.SpareParts 0.7.6nosnd | 2 | 100% |

Hadur died in 22 of 70 rounds, at a mean tick of 766. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| justin.Mallais 14.0 | 7 | 32% | 27 |
| bvh.mini.Freya 0.55 | 6 | 27% | 19 |
| kdf.KoulDestroyer 1.0 | 4 | 18% | 7 |
| bts.mega.Gnarly 1.4 | 2 | 9% | 5 |
| kawigi.spare.SpareParts 0.7.6nosnd | 2 | 9% | 4 |
| cs.Wren 1.0 | 1 | 5% | 5 |
| davidalves.net.DuelistNanoMelee 1.01 | 0 | 0% | 3 |

Posture (Hadur's M records, 66 rounds): 44621 melee ticks, 17965 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 27 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (66 rounds): longest scan gap while four or more were alive 27 ticks (66 rounds over 8); rounds whose longest gap at any count was over 8: 66; robots dropped as dead without a death event: 0.

Targeting waves (66 rounds): 14218 sent, 12514 reached their opponent, 2527 virtual hits (20.2% of those reached).

## Melee bench: F39

hadur117.Hadur 3.26aa against 8 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 178 over 2 battles (89.0 per battle, most in one battle 153). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.2 | 93.2 | 50 / 70 | 1.54 | 22.9% | 11476 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 22.9% | 50 |
| bvh.fry.Freya 0.82 | 2.0 | 16.4% | 3 |
| az.Ololobot 0.2.4 | 3.0 | 14.6% | 15 |
| apollokidd.ApolloKidd 0.9 | 4.5 | 9.0% | 0 |
| stelo.SoRobotNanoMelee 1.2 | 5.0 | 8.5% | 0 |
| winamp32.micro.MicroMacro 1.0 | 5.5 | 8.6% | 0 |
| gimp.GimpBot 0.1 | 7.0 | 8.1% | 1 |
| whitesquare.robots.SkynetAdvanced 1.1 | 8.0 | 6.7% | 0 |
| dcs.Eater_of_Worlds 1.1.3-A | 9.0 | 5.1% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.5 | 93.2 | 25 / 35 | 5853 |
| 2 | 1 | 70.9 | 93.2 | 25 / 35 | 5623 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| az.Ololobot 0.2.4 | 30 | 67% |
| bvh.fry.Freya 0.82 | 26 | 100% |
| dcs.Eater_of_Worlds 1.1.3-A | 2 | 50% |
| winamp32.micro.MicroMacro 1.0 | 2 | 100% |
| stelo.SoRobotNanoMelee 1.2 | 1 | 100% |
| gimp.GimpBot 0.1 | 1 | 0% |

Hadur died in 21 of 70 rounds, at a mean tick of 1031. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| az.Ololobot 0.2.4 | 13 | 62% | 36 |
| bvh.fry.Freya 0.82 | 2 | 10% | 21 |
| gimp.GimpBot 0.1 | 2 | 10% | 3 |
| stelo.SoRobotNanoMelee 1.2 | 1 | 5% | 2 |
| whitesquare.robots.SkynetAdvanced 1.1 | 1 | 5% | 1 |
| dcs.Eater_of_Worlds 1.1.3-A | 1 | 5% | 1 |
| apollokidd.ApolloKidd 0.9 | 0 | 0% | 4 |
| winamp32.micro.MicroMacro 1.0 | 0 | 0% | 2 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 68 rounds): 52527 melee ticks, 26417 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 55 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (68 rounds): longest scan gap while four or more were alive 55 ticks (68 rounds over 8); rounds whose longest gap at any count was over 8: 68; robots dropped as dead without a death event: 0.

Targeting waves (68 rounds): 15114 sent, 13632 reached their opponent, 2458 virtual hits (18.0% of those reached).

## Melee bench: F40

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 66 over 2 battles (33.0 per battle, most in one battle 34). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.8 | 89.8 | 44 / 70 | 1.91 | 20.3% | 11317 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 20.3% | 44 |
| kawigi.mini.Coriantumr 1.1 | 2.0 | 13.9% | 8 |
| mz.AntiGrav 1.0 | 3.5 | 11.7% | 5 |
| kano.gamma.KanoGamma 1.8 | 3.5 | 12.0% | 5 |
| Polkwane.SmashMelee 1.0 | 5.0 | 11.0% | 2 |
| alpha.BlackIce 1.0 | 6.0 | 10.0% | 3 |
| stelo.Randomness 1.0 | 7.0 | 7.9% | 2 |
| amk.superstrike.SuperStrike 0.3 | 8.0 | 6.6% | 1 |
| testantiswapgun.AntiSwap 1.0 | 9.5 | 3.3% | 0 |
| sample.Corners 1.0 | 9.5 | 3.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.5 | 87.0 | 21 / 35 | 5087 |
| 2 | 1 | 72.0 | 92.7 | 23 / 35 | 6230 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kawigi.mini.Coriantumr 1.1 | 18 | 89% |
| kano.gamma.KanoGamma 1.8 | 14 | 93% |
| mz.AntiGrav 1.0 | 9 | 67% |
| Polkwane.SmashMelee 1.0 | 4 | 100% |
| alpha.BlackIce 1.0 | 3 | 67% |
| stelo.Randomness 1.0 | 2 | 100% |
| amk.superstrike.SuperStrike 0.3 | 2 | 50% |

Hadur died in 26 of 70 rounds, at a mean tick of 870. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| Polkwane.SmashMelee 1.0 | 8 | 31% | 11 |
| kawigi.mini.Coriantumr 1.1 | 6 | 23% | 21 |
| kano.gamma.KanoGamma 1.8 | 3 | 12% | 16 |
| mz.AntiGrav 1.0 | 3 | 12% | 10 |
| alpha.BlackIce 1.0 | 3 | 12% | 4 |
| amk.superstrike.SuperStrike 0.3 | 2 | 8% | 2 |
| stelo.Randomness 1.0 | 1 | 4% | 5 |
| sample.Corners 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 67 rounds): 50620 melee ticks, 14048 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 48 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (67 rounds): longest scan gap while four or more were alive 48 ticks (67 rounds over 8); rounds whose longest gap at any count was over 8: 67; robots dropped as dead without a death event: 0.

Targeting waves (67 rounds): 16094 sent, 14386 reached their opponent, 2932 virtual hits (20.4% of those reached).

## Melee bench: F41

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 53 over 2 battles (26.5 per battle, most in one battle 29). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.8 | 89.8 | 44 / 70 | 1.91 | 19.3% | 9678 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 19.3% | 44 |
| eem.EvBotNG v12.8 | 2.0 | 15.1% | 12 |
| lessonz.robocode.Oz 0.5.0 | 3.5 | 12.5% | 5 |
| ary.Swarm 1.1 | 3.5 | 13.0% | 5 |
| simonton.nano.MeleeSeed 1.8 | 5.0 | 10.7% | 4 |
| zyx.nano.Ant 1.1 | 6.5 | 7.8% | 0 |
| shrub.Silver v048 | 6.5 | 8.9% | 0 |
| stelo.Mirror 1.1 | 8.5 | 4.5% | 0 |
| jsal.Jsalbot 1.0 | 8.5 | 5.4% | 0 |
| acogdev.alpha 0.2 | 10.0 | 2.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.9 | 89.8 | 25 / 35 | 4868 |
| 2 | 1 | 69.6 | 89.8 | 19 / 35 | 4810 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.EvBotNG v12.8 | 23 | 83% |
| lessonz.robocode.Oz 0.5.0 | 13 | 77% |
| ary.Swarm 1.1 | 11 | 82% |
| simonton.nano.MeleeSeed 1.8 | 5 | 80% |
| stelo.Mirror 1.1 | 1 | 100% |
| jsal.Jsalbot 1.0 | 1 | 100% |

Hadur died in 26 of 70 rounds, at a mean tick of 897. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.EvBotNG v12.8 | 10 | 38% | 31 |
| lessonz.robocode.Oz 0.5.0 | 6 | 23% | 12 |
| ary.Swarm 1.1 | 5 | 19% | 11 |
| simonton.nano.MeleeSeed 1.8 | 3 | 12% | 8 |
| shrub.Silver v048 | 2 | 8% | 4 |
| zyx.nano.Ant 1.1 | 0 | 0% | 2 |
| jsal.Jsalbot 1.0 | 0 | 0% | 1 |
| stelo.Mirror 1.1 | 0 | 0% | 1 |

Posture (Hadur's M records, 66 rounds): 49164 melee ticks, 23930 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 40 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (66 rounds): longest scan gap while four or more were alive 40 ticks (66 rounds over 8); rounds whose longest gap at any count was over 8: 66; robots dropped as dead without a death event: 0.

Targeting waves (66 rounds): 15502 sent, 13886 reached their opponent, 2066 virtual hits (14.9% of those reached).

## Melee bench: F42

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 10 other Robocode JVMs running (hadur.bench.MeleeRunner x10), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 46 over 2 battles (23.0 per battle, most in one battle 25). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.2 | 91.7 | 50 / 70 | 1.74 | 20.8% | 12369 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 20.8% | 50 |
| wompi.Wallaby 5.1 | 2.0 | 14.8% | 10 |
| maribo.mini.MiniQuester 0.1 | 3.0 | 13.2% | 6 |
| ara.Shera 0.88 | 4.0 | 12.8% | 4 |
| amz.NanoClone 1.41 | 5.0 | 8.8% | 0 |
| dsw.StaticD 1.0 | 6.0 | 7.5% | 0 |
| de.simpleworks.robocode.bots.swiBot 1.1 | 8.5 | 5.4% | 0 |
| maribo.IotaCT 1.1 | 8.5 | 5.6% | 0 |
| mme.NikeEnhanced 2.0 | 8.5 | 5.3% | 0 |
| stelo.MirrorMicro 1.0 | 8.5 | 5.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.0 | 93.3 | 25 / 35 | 6454 |
| 2 | 1 | 70.5 | 90.2 | 25 / 35 | 5915 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| wompi.Wallaby 5.1 | 28 | 89% |
| maribo.mini.MiniQuester 0.1 | 14 | 86% |
| ara.Shera 0.88 | 11 | 73% |
| dsw.StaticD 1.0 | 2 | 100% |
| de.simpleworks.robocode.bots.swiBot 1.1 | 1 | 100% |
| stelo.MirrorMicro 1.0 | 1 | 100% |
| maribo.IotaCT 1.1 | 1 | 100% |

Hadur died in 20 of 70 rounds, at a mean tick of 906. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| wompi.Wallaby 5.1 | 10 | 50% | 26 |
| ara.Shera 0.88 | 6 | 30% | 14 |
| maribo.mini.MiniQuester 0.1 | 2 | 10% | 13 |
| dsw.StaticD 1.0 | 1 | 5% | 7 |
| stelo.MirrorMicro 1.0 | 1 | 5% | 5 |
| amz.NanoClone 1.41 | 0 | 0% | 3 |
| de.simpleworks.robocode.bots.swiBot 1.1 | 0 | 0% | 1 |
| mme.NikeEnhanced 2.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 66 rounds): 51472 melee ticks, 14321 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 16 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (66 rounds): longest scan gap while four or more were alive 16 ticks (66 rounds over 8); rounds whose longest gap at any count was over 8: 66; robots dropped as dead without a death event: 0.

Targeting waves (66 rounds): 16243 sent, 14681 reached their opponent, 2816 virtual hits (19.2% of those reached).

## Melee bench: F43

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 46 over 2 battles (23.0 per battle, most in one battle 26). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.2 | 83.0 | 22 / 70 | 2.53 | 17.3% | 9248 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| jk.melee.Neuromancer 7.12 | 1.0 | 19.8% | 37 |
| hadur117.Hadur 3.26aa | 2.0 | 17.3% | 22 |
| brainfade.melee.Dusk 0.44 | 3.5 | 12.6% | 8 |
| dummy.micro.Sparrow 2.5 | 3.5 | 12.7% | 2 |
| wcsv.melee.EngineerMelee 0.1 | 5.0 | 10.5% | 1 |
| Krabb.akim2.Akim2 1.1b | 6.0 | 9.5% | 0 |
| mz.NanoGod 2.02 | 7.5 | 7.3% | 0 |
| jab.DiamondStealer 5 | 7.5 | 7.0% | 0 |
| cvt.Firsty 1.0 | 9.0 | 2.8% | 0 |
| sample.SittingDuck 1.0 | 10.0 | 0.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 67.6 | 80.3 | 10 / 35 | 4627 |
| 2 | 2 | 68.8 | 85.7 | 12 / 35 | 4621 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| jk.melee.Neuromancer 7.12 | 26 | 54% |
| brainfade.melee.Dusk 0.44 | 8 | 63% |
| wcsv.melee.EngineerMelee 0.1 | 2 | 50% |
| mz.NanoGod 2.02 | 1 | 100% |
| dummy.micro.Sparrow 2.5 | 1 | 0% |
| Krabb.akim2.Akim2 1.1b | 1 | 100% |

Hadur died in 48 of 70 rounds, at a mean tick of 1443. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| jk.melee.Neuromancer 7.12 | 27 | 56% | 40 |
| brainfade.melee.Dusk 0.44 | 12 | 25% | 18 |
| dummy.micro.Sparrow 2.5 | 4 | 8% | 4 |
| wcsv.melee.EngineerMelee 0.1 | 3 | 6% | 3 |
| Krabb.akim2.Akim2 1.1b | 1 | 2% | 3 |
| mz.NanoGod 2.02 | 1 | 2% | 2 |

Posture (Hadur's M records, 66 rounds): 51658 melee ticks, 48570 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 16 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (66 rounds): longest scan gap while four or more were alive 15 ticks (66 rounds over 8); rounds whose longest gap at any count was over 8: 66; robots dropped as dead without a death event: 0.

Targeting waves (66 rounds): 15688 sent, 14127 reached their opponent, 2232 virtual hits (15.8% of those reached).

## Melee bench: F44

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 56 over 2 battles (28.0 per battle, most in one battle 28). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.7 | 94.1 | 55 / 70 | 1.53 | 22.1% | 12944 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 22.1% | 55 |
| stelo.Liblix 0.3.1 | 2.0 | 14.8% | 9 |
| tzu.TheArtOfWar 1.2 | 3.0 | 14.1% | 5 |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 4.0 | 9.2% | 0 |
| jwirde.Gort 2.0 | 5.0 | 9.0% | 0 |
| disan.Chair 2.2.0 | 7.0 | 7.2% | 0 |
| wompi.Quokka 1.6 | 7.0 | 7.1% | 0 |
| stf.PanzerGeneral 0.1 | 7.0 | 6.7% | 1 |
| sample.Crazy 1.0 | 9.0 | 5.3% | 0 |
| amk.jointstrike.JointStrike 0.2 | 10.0 | 4.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.4 | 94.0 | 26 / 35 | 6390 |
| 2 | 1 | 73.0 | 94.3 | 29 / 35 | 6554 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| stelo.Liblix 0.3.1 | 28 | 86% |
| tzu.TheArtOfWar 1.2 | 24 | 88% |
| jwirde.Gort 2.0 | 4 | 100% |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 3 | 100% |
| disan.Chair 2.2.0 | 2 | 100% |
| wompi.Quokka 1.6 | 1 | 100% |
| stf.PanzerGeneral 0.1 | 1 | 0% |

Hadur died in 15 of 70 rounds, at a mean tick of 910. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| stelo.Liblix 0.3.1 | 8 | 53% | 34 |
| tzu.TheArtOfWar 1.2 | 5 | 33% | 26 |
| amk.jointstrike.JointStrike 0.2 | 1 | 7% | 1 |
| stf.PanzerGeneral 0.1 | 1 | 7% | 1 |
| jwirde.Gort 2.0 | 0 | 0% | 5 |
| wompi.Quokka 1.6 | 0 | 0% | 2 |
| disan.Chair 2.2.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 66 rounds): 50816 melee ticks, 16604 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 22 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (66 rounds): longest scan gap while four or more were alive 22 ticks (66 rounds over 8); rounds whose longest gap at any count was over 8: 66; robots dropped as dead without a death event: 0.

Targeting waves (66 rounds): 16946 sent, 15368 reached their opponent, 3070 virtual hits (20.0% of those reached).

## Melee bench: F45

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 4 other Robocode JVMs running (hadur.bench.MeleeRunner x4), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 53 over 2 battles (26.5 per battle, most in one battle 28). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.9 | 87.6 | 33 / 70 | 2.11 | 19.8% | 11541 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 19.8% | 33 |
| jje.BagPuss 1.2 | 3.0 | 12.2% | 3 |
| myl.nano.Graviton 1.10 | 3.0 | 11.7% | 4 |
| eem.IWillFireNoBullet v2.8 | 3.5 | 12.0% | 24 |
| sul.Lunar 1.1 | 4.5 | 11.4% | 5 |
| hvilela.HVilela 0.9 | 6.0 | 9.8% | 1 |
| pez.mini.ChironexFleckeri 0.5 | 7.5 | 7.3% | 1 |
| fm.claire 1.7 | 7.5 | 7.6% | 0 |
| wit.Deep7 2.0 | 9.0 | 4.7% | 0 |
| abud.ThirdRobo 1.0 | 10.0 | 3.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.5 | 87.6 | 15 / 35 | 5822 |
| 2 | 1 | 70.2 | 87.6 | 18 / 35 | 5719 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.IWillFireNoBullet v2.8 | 25 | 48% |
| sul.Lunar 1.1 | 11 | 73% |
| jje.BagPuss 1.2 | 6 | 67% |
| myl.nano.Graviton 1.10 | 4 | 100% |
| pez.mini.ChironexFleckeri 0.5 | 3 | 100% |
| hvilela.HVilela 0.9 | 2 | 50% |
| wit.Deep7 2.0 | 1 | 100% |

Hadur died in 37 of 70 rounds, at a mean tick of 1328. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.IWillFireNoBullet v2.8 | 13 | 35% | 0 |
| jje.BagPuss 1.2 | 6 | 16% | 18 |
| myl.nano.Graviton 1.10 | 6 | 16% | 10 |
| sul.Lunar 1.1 | 5 | 14% | 22 |
| hvilela.HVilela 0.9 | 3 | 8% | 11 |
| fm.claire 1.7 | 3 | 8% | 3 |
| wit.Deep7 2.0 | 1 | 3% | 0 |
| pez.mini.ChironexFleckeri 0.5 | 0 | 0% | 5 |
| abud.ThirdRobo 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 66 rounds): 58873 melee ticks, 30228 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 48 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (66 rounds): longest scan gap while four or more were alive 48 ticks (66 rounds over 8); rounds whose longest gap at any count was over 8: 66; robots dropped as dead without a death event: 0.

Targeting waves (66 rounds): 18698 sent, 17074 reached their opponent, 2465 virtual hits (14.4% of those reached).

## Melee bench: F46

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 40 over 2 battles (20.0 per battle, most in one battle 20). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.1 | 85.1 | 31 / 70 | 2.34 | 17.3% | 8467 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 2.0 | 17.3% | 31 |
| kc.mini.Mirage 0.2 | 2.0 | 17.1% | 19 |
| rsalesc.melee.Medina 0.4.5 | 2.0 | 16.5% | 19 |
| cx.Princess 1.0 | 4.5 | 9.4% | 1 |
| mz.MicroSheep 1.0 | 4.5 | 9.9% | 0 |
| sadoner.killer 0.2 | 6.0 | 8.9% | 0 |
| arthord.NanoSatanMelee Beta | 7.0 | 7.5% | 0 |
| jeremyreeder.collective.Prophet 5 | 8.0 | 6.0% | 0 |
| kurios.DOSexe .9a | 9.0 | 4.7% | 0 |
| mbro.Detektor3 0.1.1 | 10.0 | 2.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.3 | 87.6 | 18 / 35 | 4421 |
| 2 | 3 | 66.0 | 82.5 | 13 / 35 | 4046 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kc.mini.Mirage 0.2 | 26 | 81% |
| rsalesc.melee.Medina 0.4.5 | 14 | 36% |
| mz.MicroSheep 1.0 | 3 | 100% |
| cx.Princess 1.0 | 2 | 100% |

Hadur died in 39 of 70 rounds, at a mean tick of 893. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kc.mini.Mirage 0.2 | 16 | 41% | 36 |
| rsalesc.melee.Medina 0.4.5 | 16 | 41% | 22 |
| mz.MicroSheep 1.0 | 2 | 5% | 4 |
| cx.Princess 1.0 | 2 | 5% | 3 |
| sadoner.killer 0.2 | 1 | 3% | 2 |
| arthord.NanoSatanMelee Beta | 1 | 3% | 1 |
| jeremyreeder.collective.Prophet 5 | 1 | 3% | 1 |
| kurios.DOSexe .9a | 0 | 0% | 1 |

Posture (Hadur's M records, 67 rounds): 50396 melee ticks, 21847 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 42 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (67 rounds): longest scan gap while four or more were alive 42 ticks (67 rounds over 8); rounds whose longest gap at any count was over 8: 67; robots dropped as dead without a death event: 0.

Targeting waves (67 rounds): 14642 sent, 12926 reached their opponent, 1772 virtual hits (13.7% of those reached).

