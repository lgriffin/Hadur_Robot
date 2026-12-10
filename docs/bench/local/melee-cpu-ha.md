# Bench suite: melee-census-317.txt

## Melee bench: F01

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 287 over 4 battles (71.8 per battle, most in one battle 132). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.9 | 90.5 | 81 / 140 | 1.86 | 19.3% | 22163 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.3 | 19.3% | 81 |
| voidious.Diamond 1.8.28 | 1.8 | 18.5% | 52 |
| sgp.JollyNinja 3.53 | 3.5 | 11.2% | 4 |
| simonton.nano.WeekendObsession_Melee 1.0 | 4.0 | 10.7% | 1 |
| lorneswork.Predator 1.0 | 5.3 | 10.1% | 1 |
| mz.MicroGodMelee 1 | 5.3 | 10.3% | 2 |
| adt.Ar2 1.0 | 7.0 | 7.4% | 0 |
| kawigi.sbf.FloodSonnet 0.9 | 8.0 | 5.6% | 0 |
| skm.butterfly 1.0 | 9.0 | 4.1% | 0 |
| mym.EdgeStalker 1.0 | 10.0 | 2.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 69.2 | 88.9 | 18 / 35 | 5434 |
| 2 | 1 | 69.9 | 91.7 | 21 / 35 | 5528 |
| 3 | 1 | 70.0 | 90.5 | 20 / 35 | 5442 |
| 4 | 1 | 70.7 | 90.8 | 22 / 35 | 5759 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| voidious.Diamond 1.8.28 | 88 | 64% |
| sgp.JollyNinja 3.53 | 14 | 93% |
| simonton.nano.WeekendObsession_Melee 1.0 | 6 | 100% |
| lorneswork.Predator 1.0 | 5 | 80% |
| mz.MicroGodMelee 1 | 3 | 67% |

Hadur died in 62 of 140 rounds, at a mean tick of 1359. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| voidious.Diamond 1.8.28 | 38 | 61% | 96 |
| simonton.nano.WeekendObsession_Melee 1.0 | 6 | 10% | 12 |
| sgp.JollyNinja 3.53 | 6 | 10% | 11 |
| lorneswork.Predator 1.0 | 5 | 8% | 11 |
| mz.MicroGodMelee 1 | 2 | 3% | 8 |
| adt.Ar2 1.0 | 2 | 3% | 2 |
3 death(s) with no robot to name.

Posture (Hadur's M records, 137 rounds): 97086 melee ticks, 180079 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 72 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (137 rounds): longest scan gap while four or more were alive 72 ticks (137 rounds over 8); rounds whose longest gap at any count was over 8: 137; robots dropped as dead without a death event: 0.

Targeting waves (137 rounds): 30188 sent, 26733 reached their opponent, 5028 virtual hits (18.8% of those reached).

## Melee bench: F02

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 187 over 4 battles (46.8 per battle, most in one battle 136). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.0 | 88.8 | 88 / 140 | 2.01 | 19.8% | 21574 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 19.8% | 88 |
| pulsar.PulsarMax 0.8.9 | 2.0 | 13.9% | 19 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 3.0 | 12.9% | 15 |
| lrem.micro.SpikeSoldier 0.4 | 4.8 | 10.4% | 1 |
| com.cohesiva.robocode.ManOwaR 1.0 | 5.3 | 10.2% | 6 |
| fnc.bandit.Bandit 5.2.0 | 5.8 | 8.7% | 0 |
| Noran.BitchingElk 0.054 | 7.0 | 7.7% | 4 |
| sch.Simone 0.3d | 7.3 | 8.1% | 6 |
| stelo.PatternRobot 1.0 | 9.0 | 5.1% | 1 |
| fullsail.SweetTea 1.1 | 10.0 | 3.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.1 | 87.6 | 19 / 35 | 5140 |
| 2 | 1 | 70.7 | 88.9 | 26 / 35 | 5585 |
| 3 | 1 | 70.7 | 90.8 | 24 / 35 | 5467 |
| 4 | 1 | 69.5 | 87.9 | 19 / 35 | 5382 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| pulsar.PulsarMax 0.8.9 | 40 | 80% |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 23 | 78% |
| com.cohesiva.robocode.ManOwaR 1.0 | 14 | 93% |
| sch.Simone 0.3d | 13 | 85% |
| Noran.BitchingElk 0.054 | 9 | 67% |
| lrem.micro.SpikeSoldier 0.4 | 7 | 86% |
| fnc.bandit.Bandit 5.2.0 | 2 | 100% |

Hadur died in 54 of 140 rounds, at a mean tick of 968. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pulsar.PulsarMax 0.8.9 | 15 | 28% | 39 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 10 | 19% | 30 |
| lrem.micro.SpikeSoldier 0.4 | 7 | 13% | 12 |
| stelo.PatternRobot 1.0 | 5 | 9% | 6 |
| com.cohesiva.robocode.ManOwaR 1.0 | 4 | 7% | 20 |
| sch.Simone 0.3d | 4 | 7% | 15 |
| Noran.BitchingElk 0.054 | 4 | 7% | 10 |
| fnc.bandit.Bandit 5.2.0 | 3 | 6% | 7 |
| fullsail.SweetTea 1.1 | 1 | 2% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 136 rounds): 111460 melee ticks, 41050 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 70 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (136 rounds): longest scan gap while four or more were alive 70 ticks (136 rounds over 8); rounds whose longest gap at any count was over 8: 136; robots dropped as dead without a death event: 0.

Targeting waves (136 rounds): 38751 sent, 35386 reached their opponent, 5706 virtual hits (16.1% of those reached).

## Melee bench: F03

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 79 over 4 battles (19.8 per battle, most in one battle 22). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.0 | 95.1 | 120 / 140 | 1.44 | 21.5% | 26256 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 21.5% | 120 |
| radnor.DoctorBob 1.42 | 2.5 | 13.3% | 7 |
| vuen.Cake 2.51 | 2.8 | 13.2% | 10 |
| kawigi.nano.Lib 1.0 | 3.8 | 12.3% | 2 |
| urdos.URDOS 1.3 | 5.3 | 8.9% | 1 |
| adt.Ar1 2.1 | 6.0 | 8.0% | 0 |
| oa.weak.FlyMk1 0.1 | 6.8 | 7.2% | 0 |
| ghent.ArthurPanzergon 1.0.0 | 8.0 | 5.9% | 0 |
| de.simpleworks.robocode.bots.swiBot 1.0 | 9.3 | 4.9% | 0 |
| bwbaugh.nano.Tirunculus 0.0.0a | 9.8 | 4.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.2 | 96.2 | 30 / 35 | 6542 |
| 2 | 1 | 71.7 | 93.3 | 27 / 35 | 6747 |
| 3 | 1 | 72.0 | 94.9 | 31 / 35 | 6517 |
| 4 | 1 | 72.0 | 95.9 | 32 / 35 | 6450 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| vuen.Cake 2.51 | 55 | 93% |
| radnor.DoctorBob 1.42 | 37 | 97% |
| kawigi.nano.Lib 1.0 | 22 | 100% |
| adt.Ar1 2.1 | 4 | 100% |
| urdos.URDOS 1.3 | 4 | 75% |
| oa.weak.FlyMk1 0.1 | 3 | 100% |
| de.simpleworks.robocode.bots.swiBot 1.0 | 1 | 100% |

Hadur died in 20 of 140 rounds, at a mean tick of 681. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| radnor.DoctorBob 1.42 | 7 | 35% | 36 |
| vuen.Cake 2.51 | 6 | 30% | 56 |
| urdos.URDOS 1.3 | 2 | 10% | 7 |
| ghent.ArthurPanzergon 1.0.0 | 2 | 10% | 4 |
| kawigi.nano.Lib 1.0 | 1 | 5% | 20 |
| oa.weak.FlyMk1 0.1 | 1 | 5% | 6 |
| bwbaugh.nano.Tirunculus 0.0.0a | 1 | 5% | 1 |
| de.simpleworks.robocode.bots.swiBot 1.0 | 0 | 0% | 5 |
| adt.Ar1 2.1 | 0 | 0% | 3 |

Posture (Hadur's M records, 132 rounds): 82753 melee ticks, 29539 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 30 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (132 rounds): longest scan gap while four or more were alive 30 ticks (132 rounds over 8); rounds whose longest gap at any count was over 8: 132; robots dropped as dead without a death event: 0.

Targeting waves (132 rounds): 24948 sent, 21642 reached their opponent, 5230 virtual hits (24.2% of those reached).

## Melee bench: F04

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 468 over 4 battles (117.0 per battle, most in one battle 123). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.1 | 88.2 | 47 / 140 | 2.06 | 19.1% | 25028 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 21.4% | 87 |
| hadur117.Hadur 3.26aa | 2.0 | 19.1% | 47 |
| apc.LeeroyJenkins2 1.0 | 3.0 | 13.5% | 5 |
| TNT.TNT 0.99.1 | 4.3 | 9.8% | 2 |
| josago.Jorgito 0.16 | 4.8 | 9.7% | 0 |
| css.Delitioner 0.11 | 6.0 | 7.6% | 0 |
| tj.zombie1n 1.0.1 | 7.5 | 6.2% | 0 |
| rampancy.Durandal 2.1d | 8.0 | 5.2% | 0 |
| sp.Nanos.Ember 1.1 | 8.8 | 4.0% | 1 |
| spin.Bugstard 0.012b | 9.8 | 3.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 70.4 | 89.5 | 12 / 35 | 6593 |
| 2 | 2 | 70.4 | 89.2 | 16 / 35 | 6028 |
| 3 | 2 | 70.4 | 87.6 | 12 / 35 | 6451 |
| 4 | 2 | 69.2 | 86.3 | 7 / 35 | 5956 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 91 | 35% |
| apc.LeeroyJenkins2 1.0 | 11 | 82% |
| TNT.TNT 0.99.1 | 5 | 80% |
| josago.Jorgito 0.16 | 1 | 100% |
| css.Delitioner 0.11 | 1 | 100% |

Hadur died in 99 of 140 rounds, at a mean tick of 2555. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 67 | 68% | 99 |
| apc.LeeroyJenkins2 1.0 | 10 | 10% | 19 |
| josago.Jorgito 0.16 | 9 | 9% | 10 |
| TNT.TNT 0.99.1 | 5 | 5% | 9 |
| sp.Nanos.Ember 1.1 | 1 | 1% | 1 |
| css.Delitioner 0.11 | 1 | 1% | 1 |
| tj.zombie1n 1.0.1 | 0 | 0% | 1 |
6 death(s) with no robot to name.

Posture (Hadur's M records, 137 rounds): 125712 melee ticks, 226768 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 52 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (137 rounds): longest scan gap while four or more were alive 40 ticks (137 rounds over 8); rounds whose longest gap at any count was over 8: 137; robots dropped as dead without a death event: 0.

Targeting waves (137 rounds): 38036 sent, 34764 reached their opponent, 5012 virtual hits (14.4% of those reached).

## Melee bench: F05

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 162 over 4 battles (40.5 per battle, most in one battle 117). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 65.6 | 79.9 | 37 / 140 | 2.81 | 16.1% | 16982 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| cb.fire.Firestarter 2.0f | 1.3 | 17.5% | 60 |
| justin.DemonicRage 3.4 | 2.3 | 16.6% | 32 |
| hadur117.Hadur 3.26aa | 2.5 | 16.1% | 37 |
| wompi.Numbat 2.1 | 4.0 | 12.7% | 5 |
| ms.Ares 0.19 | 5.3 | 9.3% | 0 |
| axeBots.HataMoto 3.09 | 5.8 | 9.1% | 5 |
| supersample.SuperBoxBot 1.0 | 7.0 | 5.6% | 1 |
| davidalves.net.DuelistMicroMelee 1.4 | 8.0 | 5.4% | 0 |
| GarmBox.Oranges 1.0 | 9.5 | 3.9% | 0 |
| Queens_teamrobot.UltraRazor 1.0 | 9.5 | 3.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 3 | 63.9 | 75.6 | 7 / 35 | 4003 |
| 2 | 2 | 65.7 | 79.7 | 8 / 35 | 4503 |
| 3 | 3 | 66.3 | 82.2 | 10 / 35 | 4276 |
| 4 | 2 | 66.4 | 82.2 | 12 / 35 | 4200 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| justin.DemonicRage 3.4 | 27 | 67% |
| cb.fire.Firestarter 2.0f | 26 | 27% |
| wompi.Numbat 2.1 | 9 | 89% |
| axeBots.HataMoto 3.09 | 4 | 75% |
| ms.Ares 0.19 | 1 | 100% |
| supersample.SuperBoxBot 1.0 | 1 | 0% |

Hadur died in 104 of 140 rounds, at a mean tick of 1028. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| cb.fire.Firestarter 2.0f | 36 | 35% | 46 |
| justin.DemonicRage 3.4 | 32 | 31% | 51 |
| wompi.Numbat 2.1 | 21 | 20% | 25 |
| ms.Ares 0.19 | 6 | 6% | 7 |
| axeBots.HataMoto 3.09 | 5 | 5% | 8 |
| GarmBox.Oranges 1.0 | 2 | 2% | 2 |
| supersample.SuperBoxBot 1.0 | 1 | 1% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 136 rounds): 104368 melee ticks, 50836 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 49 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (136 rounds): longest scan gap while four or more were alive 49 ticks (136 rounds over 8); rounds whose longest gap at any count was over 8: 136; robots dropped as dead without a death event: 0.

Targeting waves (136 rounds): 31360 sent, 27868 reached their opponent, 4341 virtual hits (15.6% of those reached).

## Melee bench: F06

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 51 over 4 battles (12.8 per battle, most in one battle 17). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.4 | 92.4 | 100 / 140 | 1.69 | 20.8% | 23513 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 20.8% | 100 |
| jekl.StoneGhost 0.7 | 2.0 | 14.2% | 11 |
| origin.SleepSiphon 1.7b | 3.3 | 13.0% | 13 |
| pe.minimelee.SandboxMiniMelee 1.1 | 3.8 | 12.3% | 11 |
| mld.Wisdom 1.0 | 5.3 | 10.0% | 1 |
| gg.Wolverine 2.0 | 5.8 | 8.7% | 4 |
| ers.nano.hawk.HawkLA 3.0m | 7.3 | 6.6% | 1 |
| DBall.NUKE 0.1 | 8.0 | 6.2% | 0 |
| spinnercat.Omen 1.0 | 8.8 | 5.6% | 0 |
| sample.Fire 1.0 | 10.0 | 2.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.3 | 93.0 | 23 / 35 | 5903 |
| 2 | 1 | 72.0 | 93.7 | 25 / 35 | 6270 |
| 3 | 1 | 70.9 | 91.1 | 27 / 35 | 5621 |
| 4 | 1 | 71.5 | 91.7 | 25 / 35 | 5719 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| origin.SleepSiphon 1.7b | 38 | 89% |
| jekl.StoneGhost 0.7 | 35 | 91% |
| pe.minimelee.SandboxMiniMelee 1.1 | 23 | 83% |
| gg.Wolverine 2.0 | 8 | 88% |
| ers.nano.hawk.HawkLA 3.0m | 5 | 80% |
| mld.Wisdom 1.0 | 3 | 100% |
| DBall.NUKE 0.1 | 1 | 100% |

Hadur died in 41 of 140 rounds, at a mean tick of 896. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| origin.SleepSiphon 1.7b | 10 | 24% | 40 |
| pe.minimelee.SandboxMiniMelee 1.1 | 10 | 24% | 29 |
| jekl.StoneGhost 0.7 | 9 | 22% | 38 |
| ers.nano.hawk.HawkLA 3.0m | 4 | 10% | 14 |
| gg.Wolverine 2.0 | 4 | 10% | 8 |
| mld.Wisdom 1.0 | 3 | 7% | 7 |
| DBall.NUKE 0.1 | 0 | 0% | 3 |
| spinnercat.Omen 1.0 | 0 | 0% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 136 rounds): 100337 melee ticks, 31506 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 30 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (136 rounds): longest scan gap while four or more were alive 30 ticks (136 rounds over 8); rounds whose longest gap at any count was over 8: 136; robots dropped as dead without a death event: 0.

Targeting waves (136 rounds): 30276 sent, 26939 reached their opponent, 5582 virtual hits (20.7% of those reached).

## Melee bench: F07

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 4 other Robocode JVMs running (hadur.bench.MeleeRunner x4), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 341 over 4 battles (85.3 per battle, most in one battle 116). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.2 | 95.7 | 110 / 140 | 1.39 | 22.4% | 28497 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 22.4% | 110 |
| rsalesc.melee.Monk 0.3.6c | 2.3 | 16.1% | 12 |
| rtk.Tachikoma 1.0 | 2.8 | 15.8% | 13 |
| oog.melee.CapuletDroid 1.1 | 4.3 | 11.2% | 2 |
| franzor.Lizt 1.3.1 | 4.8 | 10.5% | 3 |
| exauge.GateKeeper 1.1.121g | 6.5 | 7.6% | 0 |
| lrem.micro.MoggFanatic 0.2 | 6.5 | 7.8% | 0 |
| skm.PateranBotlock2 1.0 | 8.0 | 4.5% | 0 |
| sample.Target 1.0 | 9.3 | 2.3% | 0 |
| drd.Dreadknoght 0.9 | 9.8 | 1.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.2 | 95.2 | 27 / 35 | 7197 |
| 2 | 1 | 75.0 | 97.5 | 30 / 35 | 7607 |
| 3 | 1 | 73.9 | 95.2 | 26 / 35 | 6849 |
| 4 | 1 | 73.6 | 94.9 | 27 / 35 | 6844 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rtk.Tachikoma 1.0 | 64 | 86% |
| rsalesc.melee.Monk 0.3.6c | 33 | 79% |
| oog.melee.CapuletDroid 1.1 | 17 | 100% |
| franzor.Lizt 1.3.1 | 13 | 92% |

Hadur died in 33 of 140 rounds, at a mean tick of 1287. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rtk.Tachikoma 1.0 | 14 | 42% | 62 |
| rsalesc.melee.Monk 0.3.6c | 12 | 36% | 48 |
| oog.melee.CapuletDroid 1.1 | 2 | 6% | 23 |
| franzor.Lizt 1.3.1 | 2 | 6% | 1 |
| exauge.GateKeeper 1.1.121g | 0 | 0% | 3 |
| lrem.micro.MoggFanatic 0.2 | 0 | 0% | 2 |
| drd.Dreadknoght 0.9 | 0 | 0% | 1 |
3 death(s) with no robot to name.

Posture (Hadur's M records, 136 rounds): 120755 melee ticks, 93664 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 24 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (136 rounds): longest scan gap while four or more were alive 24 ticks (136 rounds over 8); rounds whose longest gap at any count was over 8: 136; robots dropped as dead without a death event: 0.

Targeting waves (136 rounds): 35323 sent, 32094 reached their opponent, 6227 virtual hits (19.4% of those reached).

## Melee bench: F08

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 4 other Robocode JVMs running (hadur.bench.MeleeRunner x4), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 271 over 4 battles (67.8 per battle, most in one battle 132). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.2 | 92.1 | 97 / 140 | 1.71 | 20.2% | 21086 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 20.2% | 97 |
| tm.Yuugao 1.0 | 2.3 | 13.3% | 13 |
| Krabb.sliNk.Garm 0.9u | 3.3 | 12.9% | 17 |
| shrub.Vapour v159 | 3.5 | 11.9% | 11 |
| com.spp.robocode.MostlyHarmless 010 | 5.3 | 9.0% | 1 |
| m3thos.Eva00 1.1 | 5.8 | 8.2% | 0 |
| jwst.DAD.DarkAndDarker 1.1 | 7.3 | 7.7% | 1 |
| qualidafial.MajorDick 1.0.1 | 7.8 | 6.5% | 0 |
| zyx.nano.BacillusComma 1.0 | 9.3 | 5.4% | 0 |
| SHAM.WOW 1.4 | 9.8 | 4.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.5 | 92.7 | 23 / 35 | 5230 |
| 2 | 1 | 70.1 | 90.5 | 25 / 35 | 5283 |
| 3 | 1 | 69.8 | 92.4 | 23 / 35 | 5104 |
| 4 | 1 | 70.5 | 92.7 | 26 / 35 | 5469 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| tm.Yuugao 1.0 | 40 | 88% |
| Krabb.sliNk.Garm 0.9u | 32 | 72% |
| shrub.Vapour v159 | 20 | 80% |
| com.spp.robocode.MostlyHarmless 010 | 11 | 100% |
| qualidafial.MajorDick 1.0.1 | 5 | 100% |
| jwst.DAD.DarkAndDarker 1.1 | 2 | 100% |
| m3thos.Eva00 1.1 | 2 | 100% |
| zyx.nano.BacillusComma 1.0 | 2 | 100% |
| SHAM.WOW 1.4 | 1 | 100% |

Hadur died in 46 of 140 rounds, at a mean tick of 834. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| tm.Yuugao 1.0 | 15 | 33% | 56 |
| Krabb.sliNk.Garm 0.9u | 14 | 30% | 34 |
| shrub.Vapour v159 | 7 | 15% | 18 |
| com.spp.robocode.MostlyHarmless 010 | 4 | 9% | 12 |
| jwst.DAD.DarkAndDarker 1.1 | 3 | 7% | 7 |
| zyx.nano.BacillusComma 1.0 | 1 | 2% | 7 |
| SHAM.WOW 1.4 | 0 | 0% | 3 |
| m3thos.Eva00 1.1 | 0 | 0% | 2 |
2 death(s) with no robot to name.

Posture (Hadur's M records, 137 rounds): 100167 melee ticks, 36389 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 97 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (137 rounds): longest scan gap while four or more were alive 97 ticks (137 rounds over 8); rounds whose longest gap at any count was over 8: 137; robots dropped as dead without a death event: 0.

Targeting waves (137 rounds): 31642 sent, 28241 reached their opponent, 4749 virtual hits (16.8% of those reached).

## Melee bench: F09

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 465 over 4 battles (116.3 per battle, most in one battle 125). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 64.3 | 76.2 | 54 / 140 | 3.14 | 15.8% | 15156 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.5 | 15.8% | 54 |
| positive.Portia 1.26e | 1.8 | 16.0% | 48 |
| kc.micro.Figment 1.0 | 2.8 | 14.8% | 19 |
| yagami.Tidus 0.11 | 4.0 | 11.0% | 1 |
| pedersen.Grishnakh 1.0 | 5.3 | 10.4% | 6 |
| mc2.enemy.Original 0.9 | 5.8 | 8.8% | 9 |
| dft.Calliope 5.6 | 7.0 | 7.4% | 3 |
| step.nanoPri 1.0 | 8.0 | 5.9% | 0 |
| robar.nano.Assertive_Melee 0.2 | 9.0 | 5.2% | 0 |
| rdm.Dueler 0.4x | 10.0 | 4.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 65.0 | 77.8 | 15 / 35 | 3860 |
| 2 | 1 | 64.5 | 76.5 | 13 / 35 | 3811 |
| 3 | 2 | 64.7 | 76.2 | 14 / 35 | 3968 |
| 4 | 2 | 62.9 | 74.3 | 12 / 35 | 3517 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| positive.Portia 1.26e | 27 | 56% |
| kc.micro.Figment 1.0 | 25 | 84% |
| pedersen.Grishnakh 1.0 | 10 | 70% |
| yagami.Tidus 0.11 | 6 | 100% |
| mc2.enemy.Original 0.9 | 4 | 75% |
| step.nanoPri 1.0 | 1 | 100% |
| dft.Calliope 5.6 | 1 | 100% |

Hadur died in 90 of 140 rounds, at a mean tick of 735. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kc.micro.Figment 1.0 | 21 | 23% | 43 |
| positive.Portia 1.26e | 18 | 20% | 34 |
| mc2.enemy.Original 0.9 | 13 | 14% | 17 |
| yagami.Tidus 0.11 | 12 | 13% | 16 |
| dft.Calliope 5.6 | 8 | 9% | 9 |
| robar.nano.Assertive_Melee 0.2 | 6 | 7% | 6 |
| pedersen.Grishnakh 1.0 | 5 | 6% | 11 |
| rdm.Dueler 0.4x | 2 | 2% | 2 |
| step.nanoPri 1.0 | 1 | 1% | 2 |
4 death(s) with no robot to name.

Posture (Hadur's M records, 139 rounds): 97266 melee ticks, 28483 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 35 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (139 rounds): longest scan gap while four or more were alive 35 ticks (139 rounds over 8); rounds whose longest gap at any count was over 8: 139; robots dropped as dead without a death event: 0.

Targeting waves (139 rounds): 31547 sent, 28249 reached their opponent, 3848 virtual hits (13.6% of those reached).

## Melee bench: F10

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 73 over 4 battles (18.3 per battle, most in one battle 20). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.9 | 96.0 | 116 / 140 | 1.36 | 21.2% | 23841 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 21.2% | 116 |
| DTF.Kludgy 1.2b | 2.5 | 13.7% | 12 |
| ne.Chimera 1.2 | 3.0 | 13.1% | 3 |
| ejb.Polaris 1.0.1 | 3.5 | 12.6% | 3 |
| vStar.RAFzilla 2.15 | 5.5 | 9.9% | 4 |
| tvv.micro.Antares 1.1.1 | 5.5 | 9.7% | 2 |
| sam.Samspin 1.0 | 7.5 | 5.8% | 0 |
| Grystrion.RandomTrackerNOREV 1.0 | 8.0 | 5.3% | 0 |
| kurios.DOSexe .9b | 8.5 | 5.2% | 0 |
| donjezza.Muncho 1.0 | 10.0 | 3.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.5 | 95.6 | 27 / 35 | 5901 |
| 2 | 1 | 71.9 | 95.6 | 29 / 35 | 5929 |
| 3 | 1 | 72.7 | 98.1 | 32 / 35 | 6061 |
| 4 | 1 | 71.4 | 94.9 | 28 / 35 | 5950 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| DTF.Kludgy 1.2b | 42 | 81% |
| ejb.Polaris 1.0.1 | 36 | 97% |
| ne.Chimera 1.2 | 28 | 100% |
| vStar.RAFzilla 2.15 | 12 | 83% |
| tvv.micro.Antares 1.1.1 | 5 | 100% |
| kurios.DOSexe .9b | 1 | 100% |
| sam.Samspin 1.0 | 1 | 100% |
| donjezza.Muncho 1.0 | 1 | 100% |

Hadur died in 24 of 140 rounds, at a mean tick of 834. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| DTF.Kludgy 1.2b | 10 | 42% | 36 |
| ejb.Polaris 1.0.1 | 5 | 21% | 43 |
| vStar.RAFzilla 2.15 | 4 | 17% | 14 |
| tvv.micro.Antares 1.1.1 | 3 | 13% | 8 |
| ne.Chimera 1.2 | 2 | 8% | 28 |
| sam.Samspin 1.0 | 0 | 0% | 5 |
| kurios.DOSexe .9b | 0 | 0% | 3 |
| donjezza.Muncho 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 134 rounds): 89218 melee ticks, 40503 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 72 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (134 rounds): longest scan gap while four or more were alive 72 ticks (134 rounds over 8); rounds whose longest gap at any count was over 8: 134; robots dropped as dead without a death event: 0.

Targeting waves (134 rounds): 29389 sent, 26172 reached their opponent, 4785 virtual hits (18.3% of those reached).

## Melee bench: F11

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 65 over 4 battles (16.3 per battle, most in one battle 20). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.6 | 84.6 | 64 / 140 | 2.39 | 17.5% | 16428 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| rz.Aleph 0.34 | 1.5 | 16.6% | 42 |
| hadur117.Hadur 3.26aa | 1.5 | 17.5% | 64 |
| cx.mini.Nimrod 0.55 | 3.3 | 12.4% | 12 |
| djc.DynaBot 0.1.1 | 3.8 | 10.7% | 10 |
| br2.MobyDickBot 1.6 | 6.0 | 8.7% | 2 |
| rdt199.Warlord 0.73 | 6.0 | 8.6% | 7 |
| KiraNL.Chupacabra 0.4 | 6.5 | 7.4% | 0 |
| uji.YellohFellah 1.0 | 7.5 | 7.8% | 3 |
| jeremyreeder.Vincent 2011.12.09 | 9.0 | 5.6% | 0 |
| stelo.MirrorNano 1.3 | 10.0 | 4.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 65.0 | 79.7 | 16 / 35 | 3851 |
| 2 | 1 | 68.4 | 88.3 | 20 / 35 | 4668 |
| 3 | 2 | 66.0 | 82.9 | 12 / 35 | 4000 |
| 4 | 1 | 67.0 | 87.6 | 16 / 35 | 3909 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rz.Aleph 0.34 | 40 | 78% |
| cx.mini.Nimrod 0.55 | 12 | 75% |
| djc.DynaBot 0.1.1 | 10 | 60% |
| rdt199.Warlord 0.73 | 9 | 67% |
| uji.YellohFellah 1.0 | 9 | 78% |
| br2.MobyDickBot 1.6 | 5 | 100% |

Hadur died in 76 of 140 rounds, at a mean tick of 857. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rz.Aleph 0.34 | 33 | 43% | 57 |
| cx.mini.Nimrod 0.55 | 15 | 20% | 26 |
| rdt199.Warlord 0.73 | 7 | 9% | 16 |
| djc.DynaBot 0.1.1 | 6 | 8% | 13 |
| br2.MobyDickBot 1.6 | 6 | 8% | 12 |
| uji.YellohFellah 1.0 | 3 | 4% | 7 |
| KiraNL.Chupacabra 0.4 | 3 | 4% | 5 |
| stelo.MirrorNano 1.3 | 2 | 3% | 2 |
| jeremyreeder.Vincent 2011.12.09 | 1 | 1% | 2 |

Posture (Hadur's M records, 137 rounds): 108848 melee ticks, 29967 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 116 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (137 rounds): longest scan gap while four or more were alive 116 ticks (137 rounds over 8); rounds whose longest gap at any count was over 8: 137; robots dropped as dead without a death event: 0.

Targeting waves (137 rounds): 33815 sent, 30393 reached their opponent, 4048 virtual hits (13.3% of those reached).

## Melee bench: F12

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 77 over 4 battles (19.3 per battle, most in one battle 24). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.7 | 85.9 | 81 / 140 | 2.27 | 18.2% | 16752 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 18.2% | 81 |
| nat.PallasHawk 1.0 | 2.5 | 13.5% | 23 |
| bts.wiki.RipCurl 0.9b | 2.8 | 13.1% | 17 |
| darkcanuck.Leon 1.01 | 4.0 | 12.2% | 7 |
| brainfade.melee.Genghis 0.36 | 4.8 | 11.0% | 9 |
| jrm.Test0 1.0 | 6.5 | 8.2% | 1 |
| jp.Perpy 16.0 | 7.3 | 6.9% | 1 |
| cs.sheldor.Talon 1.1 | 7.3 | 7.3% | 1 |
| stuff.Vlad 0.1 | 9.0 | 5.5% | 0 |
| jaybot.bots.Oddball 4.0 | 10.0 | 4.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 67.8 | 85.7 | 23 / 35 | 4241 |
| 2 | 1 | 67.4 | 86.0 | 19 / 35 | 4295 |
| 3 | 1 | 67.0 | 84.1 | 18 / 35 | 3982 |
| 4 | 1 | 68.4 | 87.6 | 21 / 35 | 4234 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| nat.PallasHawk 1.0 | 33 | 82% |
| bts.wiki.RipCurl 0.9b | 31 | 87% |
| darkcanuck.Leon 1.01 | 12 | 100% |
| brainfade.melee.Genghis 0.36 | 11 | 64% |
| jp.Perpy 16.0 | 3 | 100% |
| cs.sheldor.Talon 1.1 | 3 | 67% |
| jrm.Test0 1.0 | 3 | 67% |
| jaybot.bots.Oddball 4.0 | 1 | 100% |

Hadur died in 59 of 140 rounds, at a mean tick of 628. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| brainfade.melee.Genghis 0.36 | 14 | 24% | 21 |
| nat.PallasHawk 1.0 | 12 | 20% | 44 |
| bts.wiki.RipCurl 0.9b | 12 | 20% | 25 |
| jrm.Test0 1.0 | 7 | 12% | 8 |
| darkcanuck.Leon 1.01 | 6 | 10% | 27 |
| cs.sheldor.Talon 1.1 | 3 | 5% | 5 |
| jp.Perpy 16.0 | 3 | 5% | 4 |
| jaybot.bots.Oddball 4.0 | 1 | 2% | 4 |
| stuff.Vlad 0.1 | 1 | 2% | 1 |

Posture (Hadur's M records, 135 rounds): 83785 melee ticks, 23511 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 33 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (135 rounds): longest scan gap while four or more were alive 33 ticks (135 rounds over 8); rounds whose longest gap at any count was over 8: 135; robots dropped as dead without a death event: 0.

Targeting waves (135 rounds): 28722 sent, 25288 reached their opponent, 3933 virtual hits (15.6% of those reached).

## Melee bench: F13

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 4 other Robocode JVMs running (hadur.bench.MeleeRunner x4), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 47 over 4 battles (11.8 per battle, most in one battle 12). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.3 | 82.5 | 61 / 140 | 2.58 | 16.7% | 17381 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.5 | 16.7% | 61 |
| ags.Glacier 0.2.11 | 2.0 | 16.2% | 24 |
| mn.Combat 3.25.0 | 2.5 | 16.1% | 39 |
| shinh.Entangled 0.3 | 4.3 | 12.1% | 11 |
| gh.micro.Gruweltje 0.7 | 4.8 | 11.4% | 4 |
| apc.Colossus2 0.17 | 6.0 | 7.8% | 0 |
| stelo.Wang 1.0 | 7.0 | 6.6% | 1 |
| maribo.FollowFire 1 | 8.3 | 5.2% | 0 |
| ayk.WallHugger 1.0 | 8.8 | 4.9% | 0 |
| sample.Tracker 1.0 | 10.0 | 3.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 65.1 | 80.0 | 15 / 35 | 4103 |
| 2 | 1 | 66.8 | 85.1 | 14 / 35 | 4317 |
| 3 | 1 | 68.3 | 88.6 | 19 / 35 | 4599 |
| 4 | 2 | 64.9 | 76.2 | 13 / 35 | 4362 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| ags.Glacier 0.2.11 | 34 | 74% |
| mn.Combat 3.25.0 | 29 | 76% |
| shinh.Entangled 0.3 | 14 | 71% |
| gh.micro.Gruweltje 0.7 | 5 | 80% |

Hadur died in 79 of 140 rounds, at a mean tick of 735. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| ags.Glacier 0.2.11 | 25 | 32% | 48 |
| mn.Combat 3.25.0 | 20 | 25% | 44 |
| shinh.Entangled 0.3 | 11 | 14% | 19 |
| gh.micro.Gruweltje 0.7 | 10 | 13% | 15 |
| stelo.Wang 1.0 | 5 | 6% | 6 |
| apc.Colossus2 0.17 | 3 | 4% | 3 |
| maribo.FollowFire 1 | 3 | 4% | 3 |
| ayk.WallHugger 1.0 | 2 | 3% | 2 |

Posture (Hadur's M records, 136 rounds): 92700 melee ticks, 42123 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 79 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (136 rounds): longest scan gap while four or more were alive 79 ticks (136 rounds over 8); rounds whose longest gap at any count was over 8: 136; robots dropped as dead without a death event: 0.

Targeting waves (136 rounds): 26916 sent, 23464 reached their opponent, 3700 virtual hits (15.8% of those reached).

## Melee bench: F14

hadur117.Hadur 3.26aa against 8 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 204 over 4 battles (51.0 per battle, most in one battle 132). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.6 | 98.4 | 131 / 140 | 1.13 | 24.9% | 25604 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 24.9% | 131 |
| simonton.micro.Sprout 1.1.3 | 2.0 | 16.4% | 5 |
| Lo_Ian.Gandalf_V4 4.0 | 3.5 | 11.1% | 0 |
| dmh.robocode.robot.RedDwarf 0.4 | 4.8 | 9.6% | 0 |
| co.edu.usb.rc.LidisTron 1.0 | 4.8 | 10.2% | 0 |
| sanyi.mikrobi.Roberto 1.0 | 5.5 | 10.2% | 1 |
| sheldor.micro.PointInLineRRAL 1.0 | 6.5 | 9.2% | 2 |
| pa.Improved 1.0 | 8.0 | 6.7% | 1 |
| sample.TrackFire 1.0 | 9.0 | 1.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.4 | 99.3 | 33 / 35 | 6839 |
| 2 | 1 | 72.9 | 98.6 | 33 / 35 | 5814 |
| 3 | 1 | 74.3 | 99.3 | 34 / 35 | 6610 |
| 4 | 1 | 73.1 | 96.4 | 31 / 35 | 6341 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| simonton.micro.Sprout 1.1.3 | 78 | 99% |
| sheldor.micro.PointInLineRRAL 1.0 | 21 | 90% |
| sanyi.mikrobi.Roberto 1.0 | 14 | 100% |
| co.edu.usb.rc.LidisTron 1.0 | 9 | 100% |
| dmh.robocode.robot.RedDwarf 0.4 | 6 | 100% |
| Lo_Ian.Gandalf_V4 4.0 | 5 | 100% |
| pa.Improved 1.0 | 1 | 100% |

Hadur died in 10 of 140 rounds, at a mean tick of 849. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| simonton.micro.Sprout 1.1.3 | 4 | 40% | 72 |
| sheldor.micro.PointInLineRRAL 1.0 | 3 | 30% | 25 |
| sanyi.mikrobi.Roberto 1.0 | 1 | 10% | 15 |
| dmh.robocode.robot.RedDwarf 0.4 | 1 | 10% | 7 |
| co.edu.usb.rc.LidisTron 1.0 | 0 | 0% | 8 |
| Lo_Ian.Gandalf_V4 4.0 | 0 | 0% | 8 |
| pa.Improved 1.0 | 0 | 0% | 2 |
| sample.TrackFire 1.0 | 0 | 0% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 136 rounds): 83860 melee ticks, 39771 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 39 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (136 rounds): longest scan gap while four or more were alive 39 ticks (136 rounds over 8); rounds whose longest gap at any count was over 8: 136; robots dropped as dead without a death event: 0.

Targeting waves (136 rounds): 24508 sent, 21609 reached their opponent, 5145 virtual hits (23.8% of those reached).

## Melee bench: F15

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 4 other Robocode JVMs running (hadur.bench.MeleeRunner x4), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 73 over 4 battles (18.3 per battle, most in one battle 20). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.9 | 90.6 | 103 / 140 | 1.85 | 20.5% | 22772 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 20.5% | 103 |
| kawigi.micro.Shiz 1.1 | 2.5 | 13.2% | 7 |
| mld.DustBunny 3.8 | 2.8 | 13.0% | 6 |
| emp.Yngwie 1.11 | 4.0 | 12.4% | 13 |
| kawigi.robot.Girl 1.2 | 5.3 | 9.4% | 8 |
| cb.nano.Insomnia 1.0 | 5.5 | 9.9% | 1 |
| Grystrion.TrackerWO 1.0 | 7.5 | 6.8% | 0 |
| lambdaxy.TBot 0.1 | 7.5 | 6.5% | 0 |
| com.cgarias.rc.AdvancedTrackerII 1.0 | 9.3 | 4.4% | 0 |
| divineomega.TrialBot 0.003 | 9.8 | 4.0% | 2 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.2 | 88.9 | 26 / 35 | 5503 |
| 2 | 1 | 72.6 | 96.2 | 28 / 35 | 6074 |
| 3 | 1 | 70.9 | 89.5 | 25 / 35 | 5966 |
| 4 | 1 | 69.8 | 87.6 | 24 / 35 | 5229 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| emp.Yngwie 1.11 | 46 | 89% |
| mld.DustBunny 3.8 | 27 | 93% |
| kawigi.micro.Shiz 1.1 | 17 | 100% |
| cb.nano.Insomnia 1.0 | 10 | 100% |
| kawigi.robot.Girl 1.2 | 9 | 89% |
| com.cgarias.rc.AdvancedTrackerII 1.0 | 1 | 100% |
| lambdaxy.TBot 0.1 | 1 | 100% |

Hadur died in 37 of 140 rounds, at a mean tick of 781. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| emp.Yngwie 1.11 | 11 | 30% | 60 |
| mld.DustBunny 3.8 | 7 | 19% | 24 |
| kawigi.micro.Shiz 1.1 | 5 | 14% | 25 |
| kawigi.robot.Girl 1.2 | 5 | 14% | 12 |
| cb.nano.Insomnia 1.0 | 4 | 11% | 6 |
| divineomega.TrialBot 0.003 | 2 | 5% | 6 |
| lambdaxy.TBot 0.1 | 2 | 5% | 5 |
| Grystrion.TrackerWO 1.0 | 1 | 3% | 2 |

Posture (Hadur's M records, 136 rounds): 106500 melee ticks, 44691 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 47 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (136 rounds): longest scan gap while four or more were alive 47 ticks (136 rounds over 8); rounds whose longest gap at any count was over 8: 136; robots dropped as dead without a death event: 0.

Targeting waves (136 rounds): 34509 sent, 31165 reached their opponent, 4783 virtual hits (15.3% of those reached).

## Melee bench: F16

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 65 over 4 battles (16.3 per battle, most in one battle 19). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.9 | 93.0 | 100 / 140 | 1.63 | 21.2% | 24537 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 21.2% | 100 |
| gh.Griezel 0.5.2 | 2.0 | 16.0% | 21 |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 3.0 | 13.3% | 0 |
| techdude.forest.FlamingForest 1.1 | 4.0 | 10.0% | 11 |
| tvv.nano.Polaris 1.2 | 5.5 | 9.1% | 4 |
| bvh.fnr.Fenrir 0.36l | 5.5 | 9.2% | 1 |
| stelo.IntrinsicVolatility 1.4 | 7.0 | 7.4% | 2 |
| repositorio.NanoStep 1.0 | 8.5 | 4.7% | 0 |
| divineomega.DivineBot 1.9.4.5 | 9.0 | 4.8% | 1 |
| asd.Cthulhu 1.3 | 9.5 | 4.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.0 | 93.3 | 24 / 35 | 6318 |
| 2 | 1 | 71.7 | 93.3 | 24 / 35 | 6041 |
| 3 | 1 | 71.3 | 91.1 | 25 / 35 | 5884 |
| 4 | 1 | 72.6 | 94.3 | 27 / 35 | 6294 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| gh.Griezel 0.5.2 | 61 | 82% |
| techdude.forest.FlamingForest 1.1 | 18 | 78% |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 16 | 100% |
| bvh.fnr.Fenrir 0.36l | 9 | 100% |
| tvv.nano.Polaris 1.2 | 6 | 100% |
| stelo.IntrinsicVolatility 1.4 | 4 | 100% |
| divineomega.DivineBot 1.9.4.5 | 1 | 100% |

Hadur died in 40 of 140 rounds, at a mean tick of 1019. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| gh.Griezel 0.5.2 | 17 | 43% | 65 |
| techdude.forest.FlamingForest 1.1 | 7 | 18% | 26 |
| bvh.fnr.Fenrir 0.36l | 5 | 13% | 8 |
| stelo.IntrinsicVolatility 1.4 | 4 | 10% | 8 |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 3 | 8% | 17 |
| tvv.nano.Polaris 1.2 | 3 | 8% | 5 |
| divineomega.DivineBot 1.9.4.5 | 1 | 3% | 4 |
| asd.Cthulhu 1.3 | 0 | 0% | 5 |
| repositorio.NanoStep 1.0 | 0 | 0% | 2 |

Posture (Hadur's M records, 133 rounds): 118877 melee ticks, 50040 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 41 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (133 rounds): longest scan gap while four or more were alive 41 ticks (133 rounds over 8); rounds whose longest gap at any count was over 8: 133; robots dropped as dead without a death event: 0.

Targeting waves (133 rounds): 36749 sent, 33434 reached their opponent, 5363 virtual hits (16.0% of those reached).

## Melee bench: F17

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 77 over 4 battles (19.3 per battle, most in one battle 27). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.9 | 88.8 | 94 / 140 | 2.01 | 20.5% | 24859 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 20.5% | 94 |
| et.Predator 1.8 | 2.5 | 13.1% | 12 |
| oog.melee.Mercutio 1.0 | 3.0 | 12.7% | 15 |
| cx.BlestPain 1.41 | 3.5 | 11.8% | 18 |
| ahf.NanoAndrew .4 | 5.5 | 10.0% | 1 |
| maribo.melee.BMV 0.1 | 5.8 | 9.6% | 0 |
| nic.Nicator 2.4 | 6.8 | 8.6% | 1 |
| edu.otg.spr.TheTeacher 1.2 | 8.3 | 6.3% | 0 |
| tex.Longbot 0.4 | 8.8 | 5.2% | 0 |
| goblin.Bender 2.4 | 10.0 | 2.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.1 | 89.5 | 22 / 35 | 6479 |
| 2 | 1 | 71.1 | 89.2 | 21 / 35 | 6398 |
| 3 | 1 | 67.7 | 78.7 | 19 / 35 | 5457 |
| 4 | 1 | 73.5 | 97.8 | 32 / 35 | 6525 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| oog.melee.Mercutio 1.0 | 38 | 89% |
| et.Predator 1.8 | 33 | 82% |
| cx.BlestPain 1.41 | 17 | 82% |
| maribo.melee.BMV 0.1 | 10 | 100% |
| ahf.NanoAndrew .4 | 6 | 100% |
| nic.Nicator 2.4 | 2 | 100% |
| edu.otg.spr.TheTeacher 1.2 | 1 | 100% |

Hadur died in 46 of 140 rounds, at a mean tick of 870. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| et.Predator 1.8 | 14 | 30% | 40 |
| oog.melee.Mercutio 1.0 | 11 | 24% | 37 |
| cx.BlestPain 1.41 | 10 | 22% | 28 |
| ahf.NanoAndrew .4 | 4 | 9% | 13 |
| maribo.melee.BMV 0.1 | 3 | 7% | 12 |
| tex.Longbot 0.4 | 3 | 7% | 3 |
| edu.otg.spr.TheTeacher 1.2 | 1 | 2% | 3 |
| nic.Nicator 2.4 | 0 | 0% | 3 |

Posture (Hadur's M records, 133 rounds): 105249 melee ticks, 50993 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 35 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (133 rounds): longest scan gap while four or more were alive 35 ticks (133 rounds over 8); rounds whose longest gap at any count was over 8: 133; robots dropped as dead without a death event: 0.

Targeting waves (133 rounds): 34094 sent, 30826 reached their opponent, 6173 virtual hits (20.0% of those reached).

## Melee bench: F18

hadur117.Hadur 3.26aa against 8 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 76 over 4 battles (19.0 per battle, most in one battle 22). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.8 | 92.5 | 108 / 140 | 1.60 | 22.8% | 20214 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 22.8% | 108 |
| agd.Mooserwirt2 2.7 | 2.5 | 13.7% | 13 |
| uji.DBH 1.1 | 2.5 | 13.0% | 5 |
| sigterm.Sigterm 1.0 | 5.0 | 10.6% | 5 |
| spinnercat.Robovirus 2.718 | 5.5 | 9.5% | 3 |
| ratosh.Nobo 0.21 | 5.8 | 9.3% | 1 |
| kawigi.mini.Fhqwhgads 1.1 | 5.8 | 9.2% | 2 |
| stelo.WangRobot 1.0 | 8.3 | 6.1% | 2 |
| WarfaJibril.Jibril_Warfa_Andromeda 1.11 | 8.8 | 5.7% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.4 | 96.4 | 30 / 35 | 4722 |
| 2 | 1 | 70.7 | 91.1 | 25 / 35 | 5290 |
| 3 | 1 | 70.2 | 90.7 | 26 / 35 | 4870 |
| 4 | 1 | 70.9 | 91.8 | 27 / 35 | 5332 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| uji.DBH 1.1 | 40 | 90% |
| agd.Mooserwirt2 2.7 | 33 | 94% |
| sigterm.Sigterm 1.0 | 25 | 92% |
| kawigi.mini.Fhqwhgads 1.1 | 7 | 71% |
| spinnercat.Robovirus 2.718 | 6 | 67% |
| ratosh.Nobo 0.21 | 5 | 100% |
| stelo.WangRobot 1.0 | 4 | 75% |
| WarfaJibril.Jibril_Warfa_Andromeda 1.11 | 1 | 100% |

Hadur died in 34 of 140 rounds, at a mean tick of 783. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kawigi.mini.Fhqwhgads 1.1 | 7 | 21% | 15 |
| agd.Mooserwirt2 2.7 | 6 | 18% | 36 |
| uji.DBH 1.1 | 6 | 18% | 27 |
| sigterm.Sigterm 1.0 | 4 | 12% | 21 |
| spinnercat.Robovirus 2.718 | 4 | 12% | 13 |
| ratosh.Nobo 0.21 | 3 | 9% | 8 |
| stelo.WangRobot 1.0 | 2 | 6% | 10 |
| WarfaJibril.Jibril_Warfa_Andromeda 1.11 | 2 | 6% | 8 |

Posture (Hadur's M records, 135 rounds): 85814 melee ticks, 41069 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 48 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (135 rounds): longest scan gap while four or more were alive 48 ticks (135 rounds over 8); rounds whose longest gap at any count was over 8: 135; robots dropped as dead without a death event: 0.

Targeting waves (135 rounds): 26577 sent, 23554 reached their opponent, 4904 virtual hits (20.8% of those reached).

## Melee bench: F19

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 67 over 4 battles (16.8 per battle, most in one battle 19). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.1 | 98.1 | 132 / 140 | 1.17 | 23.1% | 27047 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 23.1% | 132 |
| davidalves.net.DuelistMiniMelee 1.2 | 2.3 | 14.3% | 1 |
| mld.Infinity 2.2 | 2.8 | 12.6% | 3 |
| krillr.mini.JointStrike 2.0.0 | 4.0 | 11.3% | 2 |
| erdnis.Rover 0.3 | 5.0 | 9.7% | 0 |
| patson.PatsonTestBot 1.0 | 6.3 | 8.8% | 1 |
| mbh.Mbh 0.1 | 7.5 | 7.0% | 0 |
| pac.ABC 2.1 | 8.0 | 6.2% | 1 |
| pbg.R2D2 1.0 | 8.3 | 5.8% | 0 |
| pedersen.Moron 2.0 | 10.0 | 1.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.0 | 96.8 | 33 / 35 | 6733 |
| 2 | 1 | 74.3 | 99.4 | 34 / 35 | 6670 |
| 3 | 1 | 74.0 | 97.1 | 32 / 35 | 6707 |
| 4 | 1 | 74.4 | 99.0 | 33 / 35 | 6937 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| davidalves.net.DuelistMiniMelee 1.2 | 76 | 100% |
| krillr.mini.JointStrike 2.0.0 | 17 | 94% |
| mld.Infinity 2.2 | 17 | 100% |
| patson.PatsonTestBot 1.0 | 9 | 100% |
| pac.ABC 2.1 | 7 | 86% |
| erdnis.Rover 0.3 | 5 | 100% |
| pbg.R2D2 1.0 | 2 | 100% |

Hadur died in 8 of 140 rounds, at a mean tick of 803. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| davidalves.net.DuelistMiniMelee 1.2 | 4 | 50% | 30 |
| krillr.mini.JointStrike 2.0.0 | 2 | 25% | 17 |
| mbh.Mbh 0.1 | 1 | 13% | 9 |
| pac.ABC 2.1 | 1 | 13% | 5 |
| mld.Infinity 2.2 | 0 | 0% | 25 |
| erdnis.Rover 0.3 | 0 | 0% | 21 |
| patson.PatsonTestBot 1.0 | 0 | 0% | 15 |
| pbg.R2D2 1.0 | 0 | 0% | 12 |

Posture (Hadur's M records, 136 rounds): 85425 melee ticks, 31458 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 46 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (136 rounds): longest scan gap while four or more were alive 46 ticks (136 rounds over 8); rounds whose longest gap at any count was over 8: 136; robots dropped as dead without a death event: 0.

Targeting waves (136 rounds): 28003 sent, 24703 reached their opponent, 5683 virtual hits (23.0% of those reached).

## Melee bench: F20

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 462 over 4 battles (115.5 per battle, most in one battle 126). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.1 | 93.7 | 101 / 140 | 1.57 | 21.4% | 25193 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 21.4% | 101 |
| trm.Wrekt 1.1.6.f | 2.0 | 15.1% | 13 |
| catcat20.Rabbit 0.001 | 3.0 | 13.1% | 18 |
| fwb.Nine 1.0.1 | 4.0 | 11.0% | 6 |
| nz.jdc.nano.GridFu 1.0 | 5.3 | 9.6% | 2 |
| m3thos.mini.Eva01 0.5.5 | 5.8 | 8.5% | 1 |
| bayen.nut.Squirrel 1.615 | 7.3 | 6.4% | 0 |
| djdjdj.NanoSkunk10 1.0 | 8.3 | 5.5% | 0 |
| ntc.ControlledChaos 1.1.4 | 8.5 | 5.3% | 0 |
| sample.MyFirstJuniorRobot 1.0 | 10.0 | 4.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.1 | 92.7 | 25 / 35 | 6417 |
| 2 | 1 | 71.2 | 92.4 | 25 / 35 | 5906 |
| 3 | 1 | 72.5 | 95.9 | 27 / 35 | 6322 |
| 4 | 1 | 72.4 | 93.7 | 24 / 35 | 6548 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| trm.Wrekt 1.1.6.f | 44 | 84% |
| catcat20.Rabbit 0.001 | 36 | 81% |
| fwb.Nine 1.0.1 | 29 | 100% |
| nz.jdc.nano.GridFu 1.0 | 4 | 75% |
| m3thos.mini.Eva01 0.5.5 | 3 | 67% |
| sample.MyFirstJuniorRobot 1.0 | 1 | 100% |

Hadur died in 43 of 140 rounds, at a mean tick of 998. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| trm.Wrekt 1.1.6.f | 19 | 44% | 60 |
| catcat20.Rabbit 0.001 | 12 | 28% | 49 |
| nz.jdc.nano.GridFu 1.0 | 2 | 5% | 7 |
| bayen.nut.Squirrel 1.615 | 2 | 5% | 6 |
| m3thos.mini.Eva01 0.5.5 | 2 | 5% | 6 |
| fwb.Nine 1.0.1 | 1 | 2% | 8 |
| djdjdj.NanoSkunk10 1.0 | 1 | 2% | 1 |
| sample.MyFirstJuniorRobot 1.0 | 0 | 0% | 2 |
4 death(s) with no robot to name.

Posture (Hadur's M records, 139 rounds): 111886 melee ticks, 55069 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 39 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (139 rounds): longest scan gap while four or more were alive 39 ticks (139 rounds over 8); rounds whose longest gap at any count was over 8: 139; robots dropped as dead without a death event: 0.

Targeting waves (139 rounds): 34075 sent, 30638 reached their opponent, 6351 virtual hits (20.7% of those reached).

## Melee bench: F21

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 228 over 4 battles (57.0 per battle, most in one battle 110). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.2 | 96.2 | 117 / 140 | 1.34 | 22.3% | 25443 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 22.3% | 117 |
| eem.EvBot v4.6.16 | 2.0 | 16.6% | 20 |
| dummy.mini.Scimitar 1.01 | 3.0 | 13.6% | 2 |
| cf.RiO.RiOx 4.2.1 | 4.0 | 11.6% | 1 |
| eld.Hmm 1.0 | 5.5 | 7.4% | 0 |
| fire219.CatBot 1.0 | 6.3 | 6.7% | 0 |
| oa.weak.BotherBot 0.1 | 6.3 | 7.0% | 0 |
| el.JumpShoot 0.2 | 8.3 | 5.3% | 0 |
| PSW.Relentless 0.1 | 8.8 | 5.3% | 0 |
| arthord.MannyPacquiao Beta | 10.0 | 4.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.9 | 95.2 | 28 / 35 | 6295 |
| 2 | 1 | 73.8 | 98.1 | 31 / 35 | 6388 |
| 3 | 1 | 72.5 | 95.6 | 29 / 35 | 5978 |
| 4 | 1 | 73.7 | 95.9 | 29 / 35 | 6782 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.EvBot v4.6.16 | 101 | 92% |
| dummy.mini.Scimitar 1.01 | 14 | 86% |
| cf.RiO.RiOx 4.2.1 | 10 | 100% |
| eld.Hmm 1.0 | 2 | 100% |

Hadur died in 25 of 140 rounds, at a mean tick of 1051. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.EvBot v4.6.16 | 9 | 36% | 83 |
| dummy.mini.Scimitar 1.01 | 7 | 28% | 29 |
| cf.RiO.RiOx 4.2.1 | 5 | 20% | 16 |
| eld.Hmm 1.0 | 1 | 4% | 8 |
| PSW.Relentless 0.1 | 1 | 4% | 2 |
| oa.weak.BotherBot 0.1 | 0 | 0% | 1 |
| fire219.CatBot 1.0 | 0 | 0% | 1 |
2 death(s) with no robot to name.

Posture (Hadur's M records, 140 rounds): 117854 melee ticks, 74565 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 105 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (140 rounds): longest scan gap while four or more were alive 105 ticks (140 rounds over 8); rounds whose longest gap at any count was over 8: 140; robots dropped as dead without a death event: 0.

Targeting waves (140 rounds): 34296 sent, 30972 reached their opponent, 4887 virtual hits (15.8% of those reached).

## Melee bench: F22

hadur117.Hadur 3.26aa against 8 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 458 over 4 battles (114.5 per battle, most in one battle 197). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.9 | 87.7 | 75 / 140 | 1.99 | 20.4% | 17919 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 20.4% | 75 |
| pe.SandboxDT 2.71m | 2.3 | 17.4% | 35 |
| kvk.HebusLeTroll 0.35 | 2.8 | 16.0% | 18 |
| jlm.javaDisturbance 0.59 | 4.0 | 12.9% | 7 |
| bigpete.Stewie 1.0 | 5.0 | 10.7% | 4 |
| yk.JahRoslav 1.1 | 6.5 | 6.6% | 1 |
| tad.Dalek98 0.98 | 7.0 | 6.3% | 0 |
| gg.Squaraus 0.6 | 8.0 | 5.3% | 0 |
| pbg.NinjaX 1.2 | 8.5 | 4.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.6 | 90.0 | 21 / 35 | 4486 |
| 2 | 1 | 67.3 | 83.9 | 13 / 35 | 4314 |
| 3 | 1 | 68.8 | 86.8 | 20 / 35 | 4485 |
| 4 | 1 | 69.7 | 90.0 | 21 / 35 | 4634 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| pe.SandboxDT 2.71m | 41 | 66% |
| kvk.HebusLeTroll 0.35 | 33 | 70% |
| jlm.javaDisturbance 0.59 | 22 | 77% |
| bigpete.Stewie 1.0 | 7 | 86% |
| tad.Dalek98 0.98 | 1 | 100% |
| pbg.NinjaX 1.2 | 1 | 100% |

Hadur died in 69 of 140 rounds, at a mean tick of 908. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pe.SandboxDT 2.71m | 24 | 35% | 50 |
| kvk.HebusLeTroll 0.35 | 20 | 29% | 35 |
| jlm.javaDisturbance 0.59 | 16 | 23% | 34 |
| bigpete.Stewie 1.0 | 2 | 3% | 10 |
| yk.JahRoslav 1.1 | 2 | 3% | 3 |
| tad.Dalek98 0.98 | 1 | 1% | 2 |
| pbg.NinjaX 1.2 | 0 | 0% | 2 |
| gg.Squaraus 0.6 | 0 | 0% | 2 |
4 death(s) with no robot to name.

Posture (Hadur's M records, 139 rounds): 103301 melee ticks, 37506 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 38 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (139 rounds): longest scan gap while four or more were alive 38 ticks (139 rounds over 8); rounds whose longest gap at any count was over 8: 139; robots dropped as dead without a death event: 0.

Targeting waves (139 rounds): 30720 sent, 27730 reached their opponent, 3649 virtual hits (13.2% of those reached).

## Melee bench: F23

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 3 other Robocode JVMs running (hadur.bench.MeleeRunner x3), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 281 over 4 battles (70.3 per battle, most in one battle 128). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.9 | 96.5 | 118 / 140 | 1.31 | 22.5% | 26653 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 22.5% | 118 |
| pe.SandboxLump 1.52 | 2.0 | 16.6% | 17 |
| cre.Karolos 0.32 | 3.0 | 14.8% | 5 |
| stelo.AreaTargetingBot 1.1 | 4.5 | 9.3% | 0 |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 5.5 | 8.7% | 0 |
| stelo.RamTrackSurfer 1.2 | 5.5 | 8.8% | 0 |
| cw.megas.Blade 0.8 | 6.5 | 8.2% | 0 |
| sample.Walls 1.0 | 8.0 | 6.6% | 0 |
| cli.WasteOfAmmo 1.0 | 9.5 | 2.2% | 0 |
| rrh.Iwillfindyou 2.0 | 9.5 | 2.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.3 | 94.9 | 29 / 35 | 6110 |
| 2 | 1 | 74.8 | 97.8 | 30 / 35 | 7168 |
| 3 | 1 | 74.0 | 97.8 | 32 / 35 | 6583 |
| 4 | 1 | 73.4 | 95.6 | 27 / 35 | 6792 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| pe.SandboxLump 1.52 | 73 | 89% |
| cre.Karolos 0.32 | 45 | 98% |
| stelo.RamTrackSurfer 1.2 | 4 | 100% |
| stelo.AreaTargetingBot 1.1 | 3 | 100% |
| cw.megas.Blade 0.8 | 1 | 100% |
| sample.Walls 1.0 | 1 | 100% |

Hadur died in 24 of 140 rounds, at a mean tick of 858. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pe.SandboxLump 1.52 | 15 | 63% | 67 |
| cre.Karolos 0.32 | 5 | 21% | 36 |
| stelo.AreaTargetingBot 1.1 | 1 | 4% | 6 |
| cw.megas.Blade 0.8 | 1 | 4% | 4 |
| stelo.RamTrackSurfer 1.2 | 0 | 0% | 15 |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 0 | 0% | 6 |
| sample.Walls 1.0 | 0 | 0% | 3 |
2 death(s) with no robot to name.

Posture (Hadur's M records, 138 rounds): 87330 melee ticks, 35009 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 47 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (138 rounds): longest scan gap while four or more were alive 47 ticks (138 rounds over 8); rounds whose longest gap at any count was over 8: 138; robots dropped as dead without a death event: 0.

Targeting waves (138 rounds): 25981 sent, 22692 reached their opponent, 6216 virtual hits (27.4% of those reached).

## Melee bench: F24

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 422 over 4 battles (105.5 per battle, most in one battle 108). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.2 | 82.1 | 58 / 140 | 2.61 | 17.0% | 16852 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 17.0% | 58 |
| rz.GlowBlowMelee 1.4 | 2.3 | 14.7% | 30 |
| florent.XSeries.X2 0.12 | 3.5 | 13.4% | 21 |
| davidalves.Phoenix 0.54 | 3.5 | 12.9% | 18 |
| pedersen.Ugluk 1.1.1 | 4.8 | 11.7% | 12 |
| oog.melee.Corsair 1.0 | 6.0 | 8.7% | 1 |
| stelo.SoJNanoMelee 1.1 | 7.0 | 6.2% | 0 |
| lunchie.Lunchbox 0.93 | 8.3 | 5.8% | 0 |
| as.FrankTheTank 1.3 | 9.0 | 5.1% | 0 |
| evd.X1 0.01 | 9.8 | 4.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 65.2 | 78.7 | 11 / 35 | 4267 |
| 2 | 1 | 66.0 | 83.2 | 13 / 35 | 4130 |
| 3 | 1 | 67.6 | 87.3 | 17 / 35 | 4217 |
| 4 | 1 | 65.9 | 79.0 | 17 / 35 | 4238 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rz.GlowBlowMelee 1.4 | 27 | 67% |
| florent.XSeries.X2 0.12 | 22 | 64% |
| davidalves.Phoenix 0.54 | 14 | 71% |
| pedersen.Ugluk 1.1.1 | 12 | 33% |
| oog.melee.Corsair 1.0 | 9 | 89% |
| lunchie.Lunchbox 0.93 | 2 | 100% |
| as.FrankTheTank 1.3 | 1 | 100% |
| stelo.SoJNanoMelee 1.1 | 1 | 100% |

Hadur died in 86 of 140 rounds, at a mean tick of 773. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rz.GlowBlowMelee 1.4 | 22 | 26% | 42 |
| florent.XSeries.X2 0.12 | 19 | 22% | 34 |
| pedersen.Ugluk 1.1.1 | 16 | 19% | 18 |
| davidalves.Phoenix 0.54 | 14 | 16% | 24 |
| oog.melee.Corsair 1.0 | 5 | 6% | 12 |
| lunchie.Lunchbox 0.93 | 2 | 2% | 5 |
| stelo.SoJNanoMelee 1.1 | 2 | 2% | 2 |
| as.FrankTheTank 1.3 | 1 | 1% | 2 |
| evd.X1 0.01 | 1 | 1% | 1 |
4 death(s) with no robot to name.

Posture (Hadur's M records, 139 rounds): 93989 melee ticks, 33311 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 40 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (139 rounds): longest scan gap while four or more were alive 40 ticks (139 rounds over 8); rounds whose longest gap at any count was over 8: 139; robots dropped as dead without a death event: 0.

Targeting waves (139 rounds): 30645 sent, 27119 reached their opponent, 4787 virtual hits (17.7% of those reached).

## Melee bench: F25

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 404 over 4 battles (101.0 per battle, most in one battle 109). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.5 | 90.2 | 102 / 140 | 1.88 | 19.6% | 17660 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 19.6% | 102 |
| voidious.micro.BlitzBat 1.05 | 2.5 | 13.4% | 9 |
| voidious.mini.BrokenSword 2.0.3 | 3.0 | 12.6% | 10 |
| jdw.Hurricane 1.4 | 3.8 | 11.3% | 6 |
| gre.svman4.Morfeas 1.4.1 | 5.0 | 10.3% | 7 |
| ds.Oo 2.2 | 5.8 | 8.6% | 1 |
| awesomeness.Elite 1.0 | 7.5 | 7.2% | 1 |
| adt.Ar2 1.1 | 8.0 | 6.8% | 1 |
| gjr.Cephalosporin 0.1 | 8.5 | 6.0% | 3 |
| amk.ChumbaMini 0.2 | 10.0 | 4.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 66.7 | 82.5 | 20 / 35 | 4050 |
| 2 | 1 | 69.8 | 91.7 | 28 / 35 | 4199 |
| 3 | 1 | 71.0 | 93.3 | 28 / 35 | 4795 |
| 4 | 1 | 70.4 | 93.3 | 26 / 35 | 4616 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| voidious.micro.BlitzBat 1.05 | 38 | 87% |
| voidious.mini.BrokenSword 2.0.3 | 28 | 96% |
| jdw.Hurricane 1.4 | 24 | 92% |
| ds.Oo 2.2 | 8 | 100% |
| gre.svman4.Morfeas 1.4.1 | 8 | 63% |
| amk.ChumbaMini 0.2 | 2 | 100% |
| adt.Ar2 1.1 | 2 | 100% |
| gjr.Cephalosporin 0.1 | 1 | 100% |
| awesomeness.Elite 1.0 | 1 | 100% |

Hadur died in 42 of 140 rounds, at a mean tick of 647. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| voidious.micro.BlitzBat 1.05 | 9 | 21% | 32 |
| jdw.Hurricane 1.4 | 8 | 19% | 28 |
| voidious.mini.BrokenSword 2.0.3 | 7 | 17% | 29 |
| gre.svman4.Morfeas 1.4.1 | 5 | 12% | 17 |
| awesomeness.Elite 1.0 | 4 | 10% | 12 |
| ds.Oo 2.2 | 3 | 7% | 12 |
| amk.ChumbaMini 0.2 | 1 | 2% | 5 |
| adt.Ar2 1.1 | 1 | 2% | 3 |
| gjr.Cephalosporin 0.1 | 0 | 0% | 1 |
4 death(s) with no robot to name.

Posture (Hadur's M records, 139 rounds): 86073 melee ticks, 22560 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 40 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (139 rounds): longest scan gap while four or more were alive 40 ticks (139 rounds over 8); rounds whose longest gap at any count was over 8: 139; robots dropped as dead without a death event: 0.

Targeting waves (139 rounds): 30363 sent, 26975 reached their opponent, 4289 virtual hits (15.9% of those reached).

## Melee bench: F26

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 4 other Robocode JVMs running (hadur.bench.MeleeRunner x4), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 160 over 4 battles (40.0 per battle, most in one battle 118). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.9 | 94.5 | 111 / 140 | 1.49 | 21.8% | 27082 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 21.8% | 111 |
| ak.Fermat 2.0 | 2.0 | 14.5% | 11 |
| lrem.Spectre 0.4.4 | 3.5 | 12.2% | 4 |
| shu.nitro.LENIN .T34 | 3.8 | 11.8% | 11 |
| js.PinBall 1.6 | 4.8 | 11.1% | 1 |
| jaybot.adv.bots.JayBot 2.0 | 6.0 | 9.2% | 1 |
| gh.mini.GrubbmOne 1.0 | 7.3 | 7.9% | 0 |
| fullsail.LaxativeTeaTwo 1.0 | 7.8 | 6.5% | 1 |
| sample.SpinBot 1.0 | 9.0 | 3.8% | 0 |
| logiblocs.SittingDroid 1.0 | 10.0 | 1.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.5 | 96.5 | 30 / 35 | 6856 |
| 2 | 1 | 72.5 | 94.0 | 25 / 35 | 6735 |
| 3 | 1 | 73.3 | 95.6 | 29 / 35 | 6828 |
| 4 | 1 | 72.3 | 92.1 | 27 / 35 | 6663 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| ak.Fermat 2.0 | 50 | 92% |
| lrem.Spectre 0.4.4 | 31 | 94% |
| shu.nitro.LENIN .T34 | 29 | 83% |
| js.PinBall 1.6 | 8 | 100% |
| gh.mini.GrubbmOne 1.0 | 2 | 100% |
| jaybot.adv.bots.JayBot 2.0 | 1 | 100% |
| fullsail.LaxativeTeaTwo 1.0 | 1 | 100% |

Hadur died in 30 of 140 rounds, at a mean tick of 919. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| ak.Fermat 2.0 | 11 | 37% | 51 |
| shu.nitro.LENIN .T34 | 8 | 27% | 34 |
| lrem.Spectre 0.4.4 | 5 | 17% | 32 |
| js.PinBall 1.6 | 3 | 10% | 14 |
| gh.mini.GrubbmOne 1.0 | 2 | 7% | 4 |
| fullsail.LaxativeTeaTwo 1.0 | 0 | 0% | 4 |
| jaybot.adv.bots.JayBot 2.0 | 0 | 0% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 136 rounds): 102586 melee ticks, 35857 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 38 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (136 rounds): longest scan gap while four or more were alive 25 ticks (136 rounds over 8); rounds whose longest gap at any count was over 8: 136; robots dropped as dead without a death event: 0.

Targeting waves (136 rounds): 33013 sent, 29632 reached their opponent, 6801 virtual hits (23.0% of those reached).

## Melee bench: F27

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 4 other Robocode JVMs running (hadur.bench.MeleeRunner x4), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 170 over 4 battles (42.5 per battle, most in one battle 120). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.0 | 88.4 | 109 / 140 | 2.04 | 20.4% | 22521 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.3 | 20.4% | 109 |
| mk.Alpha 0.2.1 | 1.8 | 14.2% | 18 |
| EH.Eagle 1.0.6 | 3.3 | 11.2% | 1 |
| sheldor.melee.nano.TestMelee 0.1 | 4.5 | 9.9% | 4 |
| wee.Gem 1.8.4 | 6.0 | 9.0% | 6 |
| techdude.kombat.FlamingKombat 1.5 | 6.3 | 8.7% | 0 |
| joe.ADinosaur 1.0 | 6.3 | 8.3% | 0 |
| throxbot.ThroxBot 0.1 | 7.8 | 7.3% | 1 |
| caimano.Furia_Ceca 0.22 | 8.0 | 7.1% | 1 |
| cs.Grudge 1.0 | 10.0 | 3.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 62.7 | 62.5 | 15 / 35 | 4922 |
| 2 | 1 | 72.7 | 97.8 | 33 / 35 | 5798 |
| 3 | 1 | 72.6 | 97.5 | 32 / 35 | 5941 |
| 4 | 1 | 72.1 | 95.9 | 29 / 35 | 5860 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| mk.Alpha 0.2.1 | 67 | 91% |
| EH.Eagle 1.0.6 | 19 | 95% |
| sheldor.melee.nano.TestMelee 0.1 | 10 | 100% |
| wee.Gem 1.8.4 | 7 | 86% |
| throxbot.ThroxBot 0.1 | 7 | 100% |
| techdude.kombat.FlamingKombat 1.5 | 6 | 100% |
| joe.ADinosaur 1.0 | 1 | 100% |

Hadur died in 32 of 140 rounds, at a mean tick of 541. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| mk.Alpha 0.2.1 | 8 | 25% | 54 |
| EH.Eagle 1.0.6 | 8 | 25% | 27 |
| cs.Grudge 1.0 | 8 | 25% | 8 |
| wee.Gem 1.8.4 | 2 | 6% | 10 |
| throxbot.ThroxBot 0.1 | 2 | 6% | 10 |
| caimano.Furia_Ceca 0.22 | 2 | 6% | 5 |
| joe.ADinosaur 1.0 | 1 | 3% | 6 |
| sheldor.melee.nano.TestMelee 0.1 | 0 | 0% | 12 |
| techdude.kombat.FlamingKombat 1.5 | 0 | 0% | 6 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 136 rounds): 82095 melee ticks, 27238 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 32 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (136 rounds): longest scan gap while four or more were alive 32 ticks (136 rounds over 8); rounds whose longest gap at any count was over 8: 136; robots dropped as dead without a death event: 0.

Targeting waves (136 rounds): 26395 sent, 23106 reached their opponent, 5610 virtual hits (24.3% of those reached).

## Melee bench: F28

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 66 over 4 battles (16.5 per battle, most in one battle 18). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.5 | 88.7 | 94 / 140 | 2.02 | 18.9% | 17436 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 18.9% | 94 |
| kid.test.NightFox .2 | 2.0 | 14.6% | 20 |
| uji.Antique 1.0 | 3.0 | 12.1% | 13 |
| pfvicm.Sobieski 7.2.3b | 4.3 | 10.8% | 2 |
| qohnil.blot.BlotBot 3.61 | 4.8 | 10.2% | 3 |
| ahr.ice.Ice 1.0.2 | 6.3 | 8.3% | 6 |
| amk.ChumbaWumba 0.3 | 6.8 | 8.0% | 1 |
| stelo.Lifestealer 1.0 | 9.0 | 5.8% | 1 |
| matt.advanced.Katana 1.0 | 9.0 | 5.8% | 0 |
| stelo.PianistNano 1.2 | 9.0 | 5.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.6 | 87.3 | 23 / 35 | 4606 |
| 2 | 1 | 68.5 | 89.5 | 24 / 35 | 4235 |
| 3 | 1 | 68.9 | 89.8 | 26 / 35 | 4394 |
| 4 | 1 | 68.0 | 87.9 | 21 / 35 | 4201 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kid.test.NightFox .2 | 49 | 80% |
| uji.Antique 1.0 | 31 | 97% |
| pfvicm.Sobieski 7.2.3b | 8 | 100% |
| amk.ChumbaWumba 0.3 | 6 | 83% |
| ahr.ice.Ice 1.0.2 | 6 | 67% |
| qohnil.blot.BlotBot 3.61 | 5 | 80% |
| matt.advanced.Katana 1.0 | 3 | 100% |
| stelo.Lifestealer 1.0 | 1 | 100% |

Hadur died in 46 of 140 rounds, at a mean tick of 658. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kid.test.NightFox .2 | 14 | 30% | 35 |
| amk.ChumbaWumba 0.3 | 9 | 20% | 15 |
| pfvicm.Sobieski 7.2.3b | 8 | 17% | 17 |
| ahr.ice.Ice 1.0.2 | 6 | 13% | 11 |
| qohnil.blot.BlotBot 3.61 | 4 | 9% | 19 |
| uji.Antique 1.0 | 2 | 4% | 29 |
| matt.advanced.Katana 1.0 | 1 | 2% | 7 |
| stelo.Lifestealer 1.0 | 1 | 2% | 3 |
| stelo.PianistNano 1.2 | 1 | 2% | 3 |

Posture (Hadur's M records, 132 rounds): 81998 melee ticks, 24401 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 54 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (132 rounds): longest scan gap while four or more were alive 54 ticks (132 rounds over 8); rounds whose longest gap at any count was over 8: 132; robots dropped as dead without a death event: 0.

Targeting waves (132 rounds): 27912 sent, 24623 reached their opponent, 3453 virtual hits (14.0% of those reached).

## Melee bench: F29

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 55 over 4 battles (13.8 per battle, most in one battle 15). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.0 | 91.2 | 92 / 140 | 1.79 | 20.3% | 20086 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 20.3% | 92 |
| deewiant.Anomaly 0.2 | 2.5 | 14.8% | 21 |
| zyx.mega.YersiniaPestis 3.1 | 2.8 | 14.6% | 19 |
| myl.micro.Troodon 1.10 | 3.8 | 12.2% | 7 |
| jok.PheonixM 0.1.2 | 5.0 | 10.4% | 0 |
| ph.melee.ArcherME 0.3 | 6.0 | 8.3% | 1 |
| fullsail.TimbotNoPrediction 1.0 | 7.0 | 6.1% | 0 |
| DBall.Anarchy 0.1 | 8.0 | 5.2% | 1 |
| ap.Frederick 1.1 | 9.0 | 4.5% | 0 |
| jangs.ns51 1.0 | 10.0 | 3.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.6 | 92.7 | 25 / 35 | 4944 |
| 2 | 1 | 71.4 | 91.7 | 27 / 35 | 5020 |
| 3 | 1 | 70.0 | 87.6 | 19 / 35 | 5158 |
| 4 | 1 | 70.9 | 92.7 | 21 / 35 | 4964 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| deewiant.Anomaly 0.2 | 49 | 80% |
| zyx.mega.YersiniaPestis 3.1 | 30 | 73% |
| myl.micro.Troodon 1.10 | 17 | 94% |
| jok.PheonixM 0.1.2 | 12 | 100% |
| fullsail.TimbotNoPrediction 1.0 | 1 | 100% |
| DBall.Anarchy 0.1 | 1 | 100% |
| ph.melee.ArcherME 0.3 | 1 | 100% |

Hadur died in 49 of 140 rounds, at a mean tick of 982. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| deewiant.Anomaly 0.2 | 18 | 37% | 52 |
| zyx.mega.YersiniaPestis 3.1 | 18 | 37% | 47 |
| myl.micro.Troodon 1.10 | 7 | 14% | 18 |
| jok.PheonixM 0.1.2 | 2 | 4% | 14 |
| ph.melee.ArcherME 0.3 | 2 | 4% | 4 |
| fullsail.TimbotNoPrediction 1.0 | 1 | 2% | 2 |
| DBall.Anarchy 0.1 | 0 | 0% | 2 |
| jangs.ns51 1.0 | 0 | 0% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 136 rounds): 114021 melee ticks, 48540 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 71 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (136 rounds): longest scan gap while four or more were alive 71 ticks (136 rounds over 8); rounds whose longest gap at any count was over 8: 136; robots dropped as dead without a death event: 0.

Targeting waves (136 rounds): 35695 sent, 32403 reached their opponent, 4690 virtual hits (14.5% of those reached).

## Melee bench: F30

hadur117.Hadur 3.26aa against 8 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 4 other Robocode JVMs running (hadur.bench.MeleeRunner x4), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 550 over 4 battles (137.5 per battle, most in one battle 226). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.4 | 81.9 | 53 / 140 | 2.45 | 18.8% | 17366 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 18.8% | 53 |
| stelo.PastFuture 2.3.2 | 2.3 | 15.6% | 26 |
| darkcanuck.B26354 1.06 | 3.0 | 14.9% | 33 |
| oog.melee.Capulet 1.2 | 3.8 | 13.7% | 15 |
| tripphippy.Alice 1.1 | 5.5 | 9.9% | 4 |
| intruder.PrairieWolf 2.61 | 5.5 | 9.7% | 6 |
| ntc.Opposite 1.5 | 7.3 | 8.1% | 1 |
| fowl3628800.LightningBolt 2.6.0 | 7.8 | 6.5% | 2 |
| GarmBox.Anger 1.0 | 9.0 | 2.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 67.6 | 83.9 | 14 / 35 | 4565 |
| 2 | 1 | 64.5 | 77.1 | 9 / 35 | 4091 |
| 3 | 1 | 66.3 | 81.4 | 15 / 35 | 4272 |
| 4 | 1 | 67.3 | 85.0 | 15 / 35 | 4438 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| stelo.PastFuture 2.3.2 | 27 | 52% |
| darkcanuck.B26354 1.06 | 22 | 45% |
| oog.melee.Capulet 1.2 | 15 | 80% |
| tripphippy.Alice 1.1 | 11 | 91% |
| intruder.PrairieWolf 2.61 | 6 | 50% |
| fowl3628800.LightningBolt 2.6.0 | 2 | 100% |
| ntc.Opposite 1.5 | 2 | 100% |

Hadur died in 92 of 140 rounds, at a mean tick of 931. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| stelo.PastFuture 2.3.2 | 29 | 32% | 42 |
| darkcanuck.B26354 1.06 | 26 | 28% | 38 |
| oog.melee.Capulet 1.2 | 10 | 11% | 26 |
| tripphippy.Alice 1.1 | 8 | 9% | 16 |
| intruder.PrairieWolf 2.61 | 6 | 7% | 6 |
| fowl3628800.LightningBolt 2.6.0 | 5 | 5% | 7 |
| ntc.Opposite 1.5 | 3 | 3% | 4 |
5 death(s) with no robot to name.

Posture (Hadur's M records, 140 rounds): 110063 melee ticks, 31853 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 41 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (140 rounds): longest scan gap while four or more were alive 41 ticks (140 rounds over 8); rounds whose longest gap at any count was over 8: 140; robots dropped as dead without a death event: 0.

Targeting waves (140 rounds): 31874 sent, 28718 reached their opponent, 4753 virtual hits (16.6% of those reached).

## Melee bench: F31

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (hadur.bench.MeleeRunner x1), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 477 over 4 battles (119.3 per battle, most in one battle 129). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.1 | 82.1 | 56 / 140 | 2.61 | 16.8% | 15992 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.5 | 16.8% | 56 |
| abc.Shadow 3.84i | 1.5 | 17.2% | 45 |
| gh.mini.Griezel 0.2 | 3.3 | 13.4% | 28 |
| d414.nano.Quantum 1.0.0 | 4.0 | 11.5% | 4 |
| spinnercat.micro.Tyger 0.1 | 4.8 | 11.2% | 7 |
| gh.nano.Grofvuil 0.2 | 6.3 | 8.3% | 1 |
| timmit.nano.TimDog 0.33 | 7.0 | 6.6% | 1 |
| Gecko.ultimateGeckoBot 1.0 | 8.0 | 5.3% | 0 |
| fm.mammillarias 1.3 | 9.3 | 5.0% | 0 |
| tlp.ThreeLeggedPig 1 | 9.5 | 4.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 67.2 | 86.0 | 15 / 35 | 4091 |
| 2 | 2 | 66.1 | 81.0 | 12 / 35 | 4202 |
| 3 | 2 | 64.1 | 76.5 | 11 / 35 | 3783 |
| 4 | 1 | 67.1 | 84.8 | 18 / 35 | 3916 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| abc.Shadow 3.84i | 39 | 59% |
| gh.mini.Griezel 0.2 | 25 | 56% |
| d414.nano.Quantum 1.0.0 | 10 | 90% |
| spinnercat.micro.Tyger 0.1 | 8 | 75% |
| timmit.nano.TimDog 0.33 | 2 | 100% |
| gh.nano.Grofvuil 0.2 | 2 | 100% |

Hadur died in 90 of 140 rounds, at a mean tick of 885. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| abc.Shadow 3.84i | 38 | 42% | 67 |
| gh.mini.Griezel 0.2 | 22 | 24% | 32 |
| spinnercat.micro.Tyger 0.1 | 9 | 10% | 11 |
| gh.nano.Grofvuil 0.2 | 4 | 4% | 8 |
| d414.nano.Quantum 1.0.0 | 3 | 3% | 9 |
| Gecko.ultimateGeckoBot 1.0 | 3 | 3% | 3 |
| timmit.nano.TimDog 0.33 | 2 | 2% | 7 |
| fm.mammillarias 1.3 | 2 | 2% | 2 |
| tlp.ThreeLeggedPig 1 | 1 | 1% | 1 |
6 death(s) with no robot to name.

Posture (Hadur's M records, 136 rounds): 105045 melee ticks, 30914 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 67 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (136 rounds): longest scan gap while four or more were alive 67 ticks (136 rounds over 8); rounds whose longest gap at any count was over 8: 136; robots dropped as dead without a death event: 0.

Targeting waves (136 rounds): 32739 sent, 29317 reached their opponent, 4438 virtual hits (15.1% of those reached).

## Melee bench: F32

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 59 over 4 battles (14.8 per battle, most in one battle 18). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.9 | 92.5 | 104 / 140 | 1.67 | 20.1% | 20492 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 20.1% | 104 |
| kawigi.sbf.FloodHT 0.9.2 | 2.0 | 14.0% | 15 |
| apc.botM 3.0 | 3.5 | 11.5% | 8 |
| lxx.ConceptA 0.8 | 4.3 | 10.3% | 3 |
| vjik.UnViolation 1.1 | 4.8 | 9.4% | 3 |
| bayen.UbaMicro 1.4 | 5.5 | 9.0% | 3 |
| panzer.Panzer 0.2 | 7.8 | 7.0% | 1 |
| yk.JahMicro 1.0 | 7.8 | 7.3% | 1 |
| conscience.Electron 1.3g | 8.5 | 6.4% | 1 |
| donjezza.Jezza 1.0 | 10.0 | 5.0% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.9 | 92.4 | 28 / 35 | 4983 |
| 2 | 1 | 69.6 | 92.7 | 24 / 35 | 4914 |
| 3 | 1 | 71.6 | 96.8 | 30 / 35 | 5463 |
| 4 | 1 | 68.5 | 88.3 | 22 / 35 | 5132 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kawigi.sbf.FloodHT 0.9.2 | 56 | 88% |
| apc.botM 3.0 | 26 | 81% |
| vjik.UnViolation 1.1 | 12 | 100% |
| yk.JahMicro 1.0 | 9 | 100% |
| lxx.ConceptA 0.8 | 4 | 75% |
| donjezza.Jezza 1.0 | 4 | 100% |
| conscience.Electron 1.3g | 2 | 100% |
| bayen.UbaMicro 1.4 | 2 | 100% |
| panzer.Panzer 0.2 | 2 | 100% |

Hadur died in 36 of 140 rounds, at a mean tick of 706. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kawigi.sbf.FloodHT 0.9.2 | 11 | 31% | 54 |
| apc.botM 3.0 | 9 | 25% | 30 |
| lxx.ConceptA 0.8 | 8 | 22% | 13 |
| bayen.UbaMicro 1.4 | 3 | 8% | 11 |
| yk.JahMicro 1.0 | 2 | 6% | 10 |
| vjik.UnViolation 1.1 | 1 | 3% | 15 |
| conscience.Electron 1.3g | 1 | 3% | 2 |
| panzer.Panzer 0.2 | 1 | 3% | 1 |
| donjezza.Jezza 1.0 | 0 | 0% | 4 |

Posture (Hadur's M records, 135 rounds): 81055 melee ticks, 45235 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 79 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (135 rounds): longest scan gap while four or more were alive 79 ticks (135 rounds over 8); rounds whose longest gap at any count was over 8: 135; robots dropped as dead without a death event: 0.

Targeting waves (135 rounds): 27640 sent, 24272 reached their opponent, 4295 virtual hits (17.7% of those reached).

## Melee bench: F33

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 192 over 4 battles (48.0 per battle, most in one battle 141). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.2 | 86.7 | 80 / 140 | 2.20 | 19.0% | 19475 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 19.0% | 80 |
| maribo.Quester 0.3 | 2.0 | 15.8% | 27 |
| sheldor.melee.nano.NaturalScience 1.2.1 | 3.0 | 13.2% | 13 |
| gre.svman4.Leonidas 1.3.2 | 4.3 | 11.2% | 10 |
| labg.Cataclysm 2.05 | 5.0 | 10.2% | 5 |
| kinsen.melee.Angsaichmophobia 1.8c | 6.3 | 8.4% | 2 |
| baal.nano.N 1.42 | 6.5 | 8.5% | 2 |
| zyx.micro.Ant 1.1 | 8.0 | 6.0% | 1 |
| sanja.First 0.1 | 9.0 | 4.5% | 0 |
| com.blogspot.malinkody.DestrobotMalin 1.0 | 10.0 | 3.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.2 | 93.0 | 23 / 35 | 4759 |
| 2 | 1 | 70.9 | 90.5 | 23 / 35 | 5345 |
| 3 | 1 | 67.4 | 81.0 | 16 / 35 | 4636 |
| 4 | 1 | 68.2 | 82.2 | 18 / 35 | 4735 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| maribo.Quester 0.3 | 40 | 90% |
| sheldor.melee.nano.NaturalScience 1.2.1 | 21 | 76% |
| gre.svman4.Leonidas 1.3.2 | 14 | 86% |
| labg.Cataclysm 2.05 | 12 | 75% |
| baal.nano.N 1.42 | 3 | 67% |
| kinsen.melee.Angsaichmophobia 1.8c | 2 | 100% |
| com.blogspot.malinkody.DestrobotMalin 1.0 | 1 | 100% |
| zyx.micro.Ant 1.1 | 1 | 100% |
| sanja.First 0.1 | 1 | 100% |

Hadur died in 61 of 140 rounds, at a mean tick of 950. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| gre.svman4.Leonidas 1.3.2 | 16 | 26% | 26 |
| maribo.Quester 0.3 | 15 | 25% | 44 |
| sheldor.melee.nano.NaturalScience 1.2.1 | 11 | 18% | 31 |
| labg.Cataclysm 2.05 | 8 | 13% | 21 |
| kinsen.melee.Angsaichmophobia 1.8c | 4 | 7% | 7 |
| zyx.micro.Ant 1.1 | 3 | 5% | 5 |
| sanja.First 0.1 | 2 | 3% | 2 |
| baal.nano.N 1.42 | 1 | 2% | 3 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 135 rounds): 112063 melee ticks, 39031 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 64 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (135 rounds): longest scan gap while four or more were alive 64 ticks (135 rounds over 8); rounds whose longest gap at any count was over 8: 135; robots dropped as dead without a death event: 0.

Targeting waves (135 rounds): 35567 sent, 32198 reached their opponent, 4382 virtual hits (13.6% of those reached).

## Melee bench: F34

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 45 over 4 battles (11.3 per battle, most in one battle 14). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.3 | 91.4 | 85 / 140 | 1.77 | 20.1% | 23113 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 20.1% | 85 |
| kid.Gladiator .7.2 | 2.5 | 16.0% | 19 |
| stelo.Spread 0.9 | 2.5 | 16.1% | 28 |
| jcs.Seth 1.8 | 4.3 | 11.1% | 7 |
| tcf.Reach 3 | 4.8 | 10.5% | 2 |
| cli.Dancer 1.1 | 6.0 | 8.6% | 0 |
| ratosh.Wesco 1.4 | 7.0 | 6.9% | 0 |
| amk.Punbot.Punbot 0.01 | 8.3 | 4.4% | 0 |
| sample.VelociRobot 1.0 | 8.8 | 3.8% | 0 |
| sample.RamFire 1.0 | 10.0 | 2.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.7 | 92.7 | 23 / 35 | 5708 |
| 2 | 1 | 70.7 | 89.5 | 20 / 35 | 5556 |
| 3 | 1 | 71.4 | 92.7 | 21 / 35 | 5872 |
| 4 | 1 | 71.3 | 90.8 | 21 / 35 | 5977 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| stelo.Spread 0.9 | 47 | 77% |
| kid.Gladiator .7.2 | 46 | 80% |
| jcs.Seth 1.8 | 11 | 64% |
| cli.Dancer 1.1 | 3 | 100% |
| tcf.Reach 3 | 2 | 100% |

Hadur died in 56 of 140 rounds, at a mean tick of 1059. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| stelo.Spread 0.9 | 21 | 38% | 59 |
| kid.Gladiator .7.2 | 21 | 38% | 52 |
| jcs.Seth 1.8 | 11 | 20% | 20 |
| tcf.Reach 3 | 2 | 4% | 6 |
| cli.Dancer 1.1 | 0 | 0% | 2 |
| ratosh.Wesco 1.4 | 0 | 0% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 135 rounds): 113998 melee ticks, 63504 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 56 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (135 rounds): longest scan gap while four or more were alive 56 ticks (135 rounds over 8); rounds whose longest gap at any count was over 8: 135; robots dropped as dead without a death event: 0.

Targeting waves (135 rounds): 34156 sent, 30891 reached their opponent, 5025 virtual hits (16.3% of those reached).

## Melee bench: F35

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 142 over 4 battles (35.5 per battle, most in one battle 108). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.1 | 85.6 | 48 / 140 | 2.30 | 17.3% | 16756 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| cz.libors.Ogi v1 | 1.3 | 19.1% | 78 |
| hadur117.Hadur 3.26aa | 1.8 | 17.3% | 48 |
| gh.mini.Gruwel 0.9 | 3.3 | 12.7% | 8 |
| rz.HawkOnFire 0.1 | 4.3 | 11.5% | 2 |
| dmh.robocode.robot.BlackDeath 9.2 | 4.5 | 11.2% | 4 |
| amk.ShizzleStiX.ShizzleStiX 0.6 | 7.0 | 6.1% | 0 |
| wit.Chuliath 1.0 | 7.0 | 6.4% | 0 |
| myl.nano.KomoriNinja 1.1 | 7.8 | 5.7% | 0 |
| dans.Cinnamon 1.2 | 8.5 | 5.2% | 0 |
| stelo.MyAgileRobot 0.2 | 9.8 | 4.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 67.0 | 85.1 | 13 / 35 | 4138 |
| 2 | 2 | 67.5 | 87.0 | 10 / 35 | 4253 |
| 3 | 2 | 66.2 | 83.2 | 11 / 35 | 4043 |
| 4 | 1 | 67.7 | 87.0 | 14 / 35 | 4322 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| cz.libors.Ogi v1 | 61 | 43% |
| gh.mini.Gruwel 0.9 | 16 | 88% |
| dmh.robocode.robot.BlackDeath 9.2 | 7 | 57% |
| rz.HawkOnFire 0.1 | 5 | 80% |

Hadur died in 93 of 140 rounds, at a mean tick of 1062. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| cz.libors.Ogi v1 | 56 | 60% | 80 |
| dmh.robocode.robot.BlackDeath 9.2 | 14 | 15% | 18 |
| gh.mini.Gruwel 0.9 | 10 | 11% | 25 |
| rz.HawkOnFire 0.1 | 8 | 9% | 12 |
| dans.Cinnamon 1.2 | 2 | 2% | 3 |
| myl.nano.KomoriNinja 1.1 | 1 | 1% | 1 |
| stelo.MyAgileRobot 0.2 | 1 | 1% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 136 rounds): 102442 melee ticks, 75816 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 31 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (136 rounds): longest scan gap while four or more were alive 31 ticks (136 rounds over 8); rounds whose longest gap at any count was over 8: 136; robots dropped as dead without a death event: 0.

Targeting waves (136 rounds): 30441 sent, 27028 reached their opponent, 3953 virtual hits (14.6% of those reached).

## Melee bench: F36

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 275 over 4 battles (68.8 per battle, most in one battle 129). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.1 | 93.7 | 111 / 140 | 1.57 | 21.6% | 23383 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 21.6% | 111 |
| bzdp.Pansy 2.1 | 2.8 | 12.3% | 9 |
| alpha.RainingFire 1.0 | 2.8 | 12.5% | 7 |
| mz.Cork 0.1 | 3.5 | 11.3% | 5 |
| m3thos.Eva02 0.7.1 | 5.5 | 10.1% | 5 |
| bvh.micro.Freya 0.3 | 5.5 | 10.4% | 3 |
| bvh.mini.Fenrir 0.39 | 7.0 | 8.6% | 0 |
| dl.BetterWalls 1.0 | 8.3 | 4.8% | 0 |
| squidM.TentalceMeleeNano 1.1 | 8.8 | 4.7% | 0 |
| sample.MyFirstRobot 1.0 | 10.0 | 3.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.7 | 91.7 | 27 / 35 | 5736 |
| 2 | 1 | 71.3 | 90.5 | 26 / 35 | 5924 |
| 3 | 1 | 73.2 | 97.1 | 30 / 35 | 6041 |
| 4 | 1 | 72.2 | 95.2 | 28 / 35 | 5682 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| bzdp.Pansy 2.1 | 30 | 90% |
| bvh.micro.Freya 0.3 | 27 | 93% |
| alpha.RainingFire 1.0 | 24 | 92% |
| mz.Cork 0.1 | 22 | 91% |
| m3thos.Eva02 0.7.1 | 10 | 80% |
| bvh.mini.Fenrir 0.39 | 6 | 100% |
| sample.MyFirstRobot 1.0 | 2 | 100% |

Hadur died in 31 of 140 rounds, at a mean tick of 810. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| alpha.RainingFire 1.0 | 10 | 32% | 34 |
| bzdp.Pansy 2.1 | 5 | 16% | 28 |
| bvh.micro.Freya 0.3 | 5 | 16% | 21 |
| m3thos.Eva02 0.7.1 | 4 | 13% | 18 |
| mz.Cork 0.1 | 3 | 10% | 23 |
| bvh.mini.Fenrir 0.39 | 1 | 3% | 8 |
| dl.BetterWalls 1.0 | 1 | 3% | 7 |
| sample.MyFirstRobot 1.0 | 0 | 0% | 1 |
2 death(s) with no robot to name.

Posture (Hadur's M records, 136 rounds): 97259 melee ticks, 32055 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 63 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (136 rounds): longest scan gap while four or more were alive 63 ticks (136 rounds over 8); rounds whose longest gap at any count was over 8: 136; robots dropped as dead without a death event: 0.

Targeting waves (136 rounds): 32538 sent, 29305 reached their opponent, 5568 virtual hits (19.0% of those reached).

## Melee bench: F37

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 281 over 4 battles (70.3 per battle, most in one battle 130). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.8 | 88.6 | 110 / 140 | 2.03 | 19.6% | 23569 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 19.6% | 110 |
| com.syncleus.robocode.Dreadnaught 0.1 | 2.0 | 11.2% | 7 |
| agrach.Dalek 1.0 | 4.8 | 9.2% | 5 |
| germ.TheMind .2 | 5.0 | 9.4% | 4 |
| lmk.ACPFinal 0.1 | 5.3 | 9.3% | 0 |
| EBBU.Sim2 1.02 | 5.5 | 9.0% | 1 |
| stelo.UntouchableNano 1.3 | 6.3 | 8.7% | 4 |
| mn.nano.perceptual.Impact 1.3.0 | 6.8 | 8.6% | 2 |
| mb.Beast 0.1 | 8.8 | 7.9% | 4 |
| skm.Ryubot 1.0 | 9.8 | 7.2% | 3 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.7 | 92.4 | 29 / 35 | 5938 |
| 2 | 1 | 70.3 | 92.1 | 31 / 35 | 6174 |
| 3 | 1 | 65.7 | 81.3 | 22 / 35 | 5137 |
| 4 | 1 | 69.4 | 88.6 | 28 / 35 | 6320 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| com.syncleus.robocode.Dreadnaught 0.1 | 21 | 100% |
| germ.TheMind .2 | 19 | 100% |
| stelo.UntouchableNano 1.3 | 17 | 82% |
| agrach.Dalek 1.0 | 14 | 100% |
| lmk.ACPFinal 0.1 | 12 | 100% |
| mb.Beast 0.1 | 12 | 100% |
| EBBU.Sim2 1.02 | 8 | 100% |
| skm.Ryubot 1.0 | 8 | 100% |
| mn.nano.perceptual.Impact 1.3.0 | 1 | 100% |

Hadur died in 33 of 140 rounds, at a mean tick of 384. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| mn.nano.perceptual.Impact 1.3.0 | 11 | 33% | 15 |
| stelo.UntouchableNano 1.3 | 7 | 21% | 16 |
| com.syncleus.robocode.Dreadnaught 0.1 | 3 | 9% | 31 |
| lmk.ACPFinal 0.1 | 3 | 9% | 16 |
| agrach.Dalek 1.0 | 2 | 6% | 25 |
| germ.TheMind .2 | 2 | 6% | 15 |
| mb.Beast 0.1 | 2 | 6% | 9 |
| EBBU.Sim2 1.02 | 1 | 3% | 9 |
| skm.Ryubot 1.0 | 0 | 0% | 1 |
2 death(s) with no robot to name.

Posture (Hadur's M records, 137 rounds): 64895 melee ticks, 16354 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 24 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (137 rounds): longest scan gap while four or more were alive 24 ticks (137 rounds over 8); rounds whose longest gap at any count was over 8: 137; robots dropped as dead without a death event: 0.

Targeting waves (137 rounds): 20951 sent, 17770 reached their opponent, 4845 virtual hits (27.3% of those reached).

## Melee bench: F38

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (hadur.bench.MeleeRunner x1), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 49 over 4 battles (12.3 per battle, most in one battle 14). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.5 | 89.1 | 86 / 140 | 1.98 | 19.3% | 20345 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 19.3% | 86 |
| justin.Mallais 14.0 | 2.0 | 15.3% | 27 |
| bvh.mini.Freya 0.55 | 3.0 | 12.9% | 8 |
| bts.mega.Gnarly 1.4 | 4.0 | 10.9% | 14 |
| cs.Wren 1.0 | 5.5 | 10.1% | 3 |
| kdf.KoulDestroyer 1.0 | 5.8 | 9.4% | 1 |
| davidalves.net.DuelistNanoMelee 1.01 | 7.0 | 8.4% | 1 |
| kawigi.spare.SpareParts 0.7.6nosnd | 7.8 | 6.1% | 0 |
| bzdp.BoxCar 2.0 | 9.3 | 4.0% | 0 |
| matt.UnderDark3 2.4.34 | 9.8 | 3.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.8 | 92.7 | 26 / 35 | 5309 |
| 2 | 1 | 69.4 | 89.2 | 19 / 35 | 5105 |
| 3 | 1 | 70.0 | 89.5 | 24 / 35 | 5334 |
| 4 | 1 | 67.8 | 85.1 | 17 / 35 | 4597 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| justin.Mallais 14.0 | 52 | 81% |
| bvh.mini.Freya 0.55 | 24 | 83% |
| bts.mega.Gnarly 1.4 | 14 | 71% |
| cs.Wren 1.0 | 8 | 75% |
| kdf.KoulDestroyer 1.0 | 6 | 83% |
| davidalves.net.DuelistNanoMelee 1.01 | 2 | 100% |
| kawigi.spare.SpareParts 0.7.6nosnd | 1 | 100% |

Hadur died in 54 of 140 rounds, at a mean tick of 734. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| justin.Mallais 14.0 | 17 | 31% | 56 |
| bvh.mini.Freya 0.55 | 9 | 17% | 23 |
| bts.mega.Gnarly 1.4 | 8 | 15% | 18 |
| kdf.KoulDestroyer 1.0 | 8 | 15% | 14 |
| cs.Wren 1.0 | 7 | 13% | 16 |
| davidalves.net.DuelistNanoMelee 1.01 | 3 | 6% | 8 |
| kawigi.spare.SpareParts 0.7.6nosnd | 2 | 4% | 4 |
| bzdp.BoxCar 2.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 133 rounds): 88438 melee ticks, 29215 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 39 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (133 rounds): longest scan gap while four or more were alive 39 ticks (133 rounds over 8); rounds whose longest gap at any count was over 8: 133; robots dropped as dead without a death event: 0.

Targeting waves (133 rounds): 28544 sent, 25088 reached their opponent, 5028 virtual hits (20.0% of those reached).

## Melee bench: F39

hadur117.Hadur 3.26aa against 8 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 520 over 4 battles (130.0 per battle, most in one battle 196). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.7 | 94.1 | 110 / 140 | 1.47 | 23.4% | 23909 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 23.4% | 110 |
| bvh.fry.Freya 0.82 | 2.3 | 15.5% | 8 |
| az.Ololobot 0.2.4 | 2.8 | 13.9% | 19 |
| winamp32.micro.MicroMacro 1.0 | 4.3 | 10.0% | 2 |
| stelo.SoRobotNanoMelee 1.2 | 5.3 | 9.0% | 0 |
| apollokidd.ApolloKidd 0.9 | 5.8 | 9.1% | 0 |
| gimp.GimpBot 0.1 | 6.8 | 7.8% | 0 |
| whitesquare.robots.SkynetAdvanced 1.1 | 8.0 | 6.2% | 1 |
| dcs.Eater_of_Worlds 1.1.3-A | 9.0 | 5.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.3 | 96.8 | 28 / 35 | 6227 |
| 2 | 1 | 71.3 | 92.9 | 27 / 35 | 5894 |
| 3 | 1 | 72.5 | 96.4 | 30 / 35 | 5924 |
| 4 | 1 | 70.8 | 90.4 | 25 / 35 | 5864 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| az.Ololobot 0.2.4 | 56 | 82% |
| bvh.fry.Freya 0.82 | 45 | 93% |
| winamp32.micro.MicroMacro 1.0 | 10 | 100% |
| stelo.SoRobotNanoMelee 1.2 | 8 | 100% |
| gimp.GimpBot 0.1 | 2 | 100% |
| whitesquare.robots.SkynetAdvanced 1.1 | 1 | 100% |
| apollokidd.ApolloKidd 0.9 | 1 | 100% |

Hadur died in 37 of 140 rounds, at a mean tick of 1076. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| bvh.fry.Freya 0.82 | 16 | 43% | 43 |
| az.Ololobot 0.2.4 | 12 | 32% | 58 |
| whitesquare.robots.SkynetAdvanced 1.1 | 1 | 3% | 7 |
| gimp.GimpBot 0.1 | 1 | 3% | 7 |
| dcs.Eater_of_Worlds 1.1.3-A | 1 | 3% | 3 |
| apollokidd.ApolloKidd 0.9 | 1 | 3% | 3 |
| winamp32.micro.MicroMacro 1.0 | 0 | 0% | 12 |
| stelo.SoRobotNanoMelee 1.2 | 0 | 0% | 6 |
5 death(s) with no robot to name.

Posture (Hadur's M records, 138 rounds): 100985 melee ticks, 69286 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 32 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (138 rounds): longest scan gap while four or more were alive 32 ticks (138 rounds over 8); rounds whose longest gap at any count was over 8: 138; robots dropped as dead without a death event: 0.

Targeting waves (138 rounds): 29755 sent, 26760 reached their opponent, 4774 virtual hits (17.8% of those reached).

## Melee bench: F40

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (hadur.bench.MeleeRunner x1), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 444 over 4 battles (111.0 per battle, most in one battle 123). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.8 | 92.9 | 98 / 140 | 1.64 | 21.1% | 23228 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 21.1% | 98 |
| kawigi.mini.Coriantumr 1.1 | 2.0 | 14.6% | 18 |
| kano.gamma.KanoGamma 1.8 | 3.0 | 13.7% | 17 |
| mz.AntiGrav 1.0 | 4.5 | 9.9% | 4 |
| Polkwane.SmashMelee 1.0 | 4.5 | 10.3% | 0 |
| stelo.Randomness 1.0 | 6.5 | 8.5% | 3 |
| alpha.BlackIce 1.0 | 6.5 | 8.8% | 0 |
| amk.superstrike.SuperStrike 0.3 | 8.0 | 6.7% | 0 |
| testantiswapgun.AntiSwap 1.0 | 9.0 | 3.4% | 0 |
| sample.Corners 1.0 | 10.0 | 2.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.1 | 96.2 | 28 / 35 | 6191 |
| 2 | 1 | 72.2 | 93.7 | 23 / 35 | 5787 |
| 3 | 1 | 70.8 | 88.9 | 22 / 35 | 5892 |
| 4 | 1 | 71.2 | 92.7 | 25 / 35 | 5358 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kawigi.mini.Coriantumr 1.1 | 47 | 81% |
| kano.gamma.KanoGamma 1.8 | 36 | 83% |
| mz.AntiGrav 1.0 | 13 | 92% |
| Polkwane.SmashMelee 1.0 | 8 | 100% |
| stelo.Randomness 1.0 | 5 | 80% |
| alpha.BlackIce 1.0 | 3 | 100% |
| amk.superstrike.SuperStrike 0.3 | 3 | 100% |

Hadur died in 46 of 140 rounds, at a mean tick of 903. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kano.gamma.KanoGamma 1.8 | 13 | 28% | 49 |
| kawigi.mini.Coriantumr 1.1 | 13 | 28% | 38 |
| mz.AntiGrav 1.0 | 5 | 11% | 15 |
| Polkwane.SmashMelee 1.0 | 5 | 11% | 10 |
| stelo.Randomness 1.0 | 2 | 4% | 12 |
| alpha.BlackIce 1.0 | 2 | 4% | 9 |
| amk.superstrike.SuperStrike 0.3 | 2 | 4% | 5 |
| sample.Corners 1.0 | 0 | 0% | 1 |
| testantiswapgun.AntiSwap 1.0 | 0 | 0% | 1 |
4 death(s) with no robot to name.

Posture (Hadur's M records, 137 rounds): 103328 melee ticks, 30215 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 119 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (137 rounds): longest scan gap while four or more were alive 119 ticks (137 rounds over 8); rounds whose longest gap at any count was over 8: 137; robots dropped as dead without a death event: 0.

Targeting waves (137 rounds): 32714 sent, 29345 reached their opponent, 5725 virtual hits (19.5% of those reached).

## Melee bench: F41

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 263 over 4 battles (65.8 per battle, most in one battle 119). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.2 | 85.6 | 67 / 140 | 2.29 | 18.0% | 18005 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.3 | 18.0% | 67 |
| eem.EvBotNG v12.8 | 1.8 | 16.6% | 51 |
| ary.Swarm 1.1 | 3.5 | 12.9% | 7 |
| simonton.nano.MeleeSeed 1.8 | 4.0 | 11.9% | 6 |
| lessonz.robocode.Oz 0.5.0 | 4.5 | 11.9% | 7 |
| shrub.Silver v048 | 6.0 | 8.4% | 1 |
| zyx.nano.Ant 1.1 | 7.5 | 6.9% | 0 |
| stelo.Mirror 1.1 | 7.8 | 6.0% | 1 |
| jsal.Jsalbot 1.0 | 8.8 | 5.3% | 0 |
| acogdev.alpha 0.2 | 10.0 | 1.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.2 | 87.9 | 15 / 35 | 4476 |
| 2 | 2 | 66.9 | 80.6 | 15 / 35 | 4376 |
| 3 | 1 | 68.0 | 85.4 | 17 / 35 | 4313 |
| 4 | 1 | 69.6 | 88.6 | 20 / 35 | 4840 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.EvBotNG v12.8 | 53 | 57% |
| ary.Swarm 1.1 | 14 | 86% |
| lessonz.robocode.Oz 0.5.0 | 14 | 93% |
| simonton.nano.MeleeSeed 1.8 | 9 | 78% |
| stelo.Mirror 1.1 | 2 | 100% |
| shrub.Silver v048 | 2 | 50% |
| zyx.nano.Ant 1.1 | 1 | 100% |
| jsal.Jsalbot 1.0 | 1 | 100% |

Hadur died in 75 of 140 rounds, at a mean tick of 1038. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.EvBotNG v12.8 | 35 | 47% | 65 |
| ary.Swarm 1.1 | 16 | 21% | 32 |
| simonton.nano.MeleeSeed 1.8 | 9 | 12% | 21 |
| lessonz.robocode.Oz 0.5.0 | 8 | 11% | 14 |
| shrub.Silver v048 | 4 | 5% | 6 |
| zyx.nano.Ant 1.1 | 1 | 1% | 1 |
| stelo.Mirror 1.1 | 0 | 0% | 1 |
2 death(s) with no robot to name.

Posture (Hadur's M records, 136 rounds): 98728 melee ticks, 61464 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 49 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (136 rounds): longest scan gap while four or more were alive 49 ticks (136 rounds over 8); rounds whose longest gap at any count was over 8: 136; robots dropped as dead without a death event: 0.

Targeting waves (136 rounds): 32134 sent, 28675 reached their opponent, 4327 virtual hits (15.1% of those reached).

## Melee bench: F42

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 156 over 4 battles (39.0 per battle, most in one battle 109). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.9 | 92.8 | 105 / 140 | 1.65 | 21.3% | 25682 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 21.3% | 105 |
| wompi.Wallaby 5.1 | 2.0 | 15.0% | 19 |
| maribo.mini.MiniQuester 0.1 | 3.0 | 13.5% | 4 |
| ara.Shera 0.88 | 4.0 | 12.5% | 11 |
| amz.NanoClone 1.41 | 5.0 | 8.3% | 0 |
| dsw.StaticD 1.0 | 6.8 | 6.9% | 1 |
| stelo.MirrorMicro 1.0 | 7.3 | 6.1% | 0 |
| maribo.IotaCT 1.1 | 7.5 | 6.5% | 0 |
| mme.NikeEnhanced 2.0 | 9.0 | 5.2% | 0 |
| de.simpleworks.robocode.bots.swiBot 1.1 | 9.5 | 4.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.6 | 93.7 | 27 / 35 | 6848 |
| 2 | 1 | 72.3 | 93.0 | 26 / 35 | 6572 |
| 3 | 1 | 71.8 | 93.0 | 27 / 35 | 6280 |
| 4 | 1 | 71.0 | 91.4 | 25 / 35 | 5982 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| wompi.Wallaby 5.1 | 58 | 95% |
| maribo.mini.MiniQuester 0.1 | 32 | 94% |
| ara.Shera 0.88 | 21 | 81% |
| dsw.StaticD 1.0 | 3 | 100% |

Hadur died in 37 of 140 rounds, at a mean tick of 906. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| ara.Shera 0.88 | 12 | 32% | 32 |
| wompi.Wallaby 5.1 | 11 | 30% | 57 |
| maribo.mini.MiniQuester 0.1 | 6 | 16% | 36 |
| amz.NanoClone 1.41 | 5 | 14% | 7 |
| stelo.MirrorMicro 1.0 | 1 | 3% | 3 |
| mme.NikeEnhanced 2.0 | 1 | 3% | 2 |
| dsw.StaticD 1.0 | 0 | 0% | 2 |
| de.simpleworks.robocode.bots.swiBot 1.1 | 0 | 0% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 133 rounds): 107429 melee ticks, 37956 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 39 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (133 rounds): longest scan gap while four or more were alive 39 ticks (133 rounds over 8); rounds whose longest gap at any count was over 8: 133; robots dropped as dead without a death event: 1.

Targeting waves (133 rounds): 33087 sent, 29978 reached their opponent, 5652 virtual hits (18.9% of those reached).

## Melee bench: F43

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 235 over 4 battles (58.8 per battle, most in one battle 106). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.3 | 81.4 | 40 / 140 | 2.67 | 16.8% | 17691 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| jk.melee.Neuromancer 7.12 | 1.0 | 19.8% | 75 |
| hadur117.Hadur 3.26aa | 2.0 | 16.8% | 40 |
| brainfade.melee.Dusk 0.44 | 3.3 | 12.9% | 19 |
| dummy.micro.Sparrow 2.5 | 4.3 | 11.7% | 5 |
| wcsv.melee.EngineerMelee 0.1 | 4.8 | 10.6% | 1 |
| Krabb.akim2.Akim2 1.1b | 5.8 | 9.7% | 1 |
| mz.NanoGod 2.02 | 7.0 | 7.7% | 0 |
| jab.DiamondStealer 5 | 8.0 | 7.1% | 0 |
| cvt.Firsty 1.0 | 9.0 | 3.4% | 0 |
| sample.SittingDuck 1.0 | 10.0 | 0.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 66.6 | 79.7 | 8 / 35 | 4348 |
| 2 | 2 | 65.1 | 76.2 | 7 / 35 | 3931 |
| 3 | 2 | 68.4 | 84.8 | 14 / 35 | 4331 |
| 4 | 2 | 69.0 | 85.1 | 11 / 35 | 5081 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| jk.melee.Neuromancer 7.12 | 45 | 42% |
| brainfade.melee.Dusk 0.44 | 17 | 71% |
| wcsv.melee.EngineerMelee 0.1 | 5 | 100% |
| dummy.micro.Sparrow 2.5 | 3 | 67% |
| Krabb.akim2.Akim2 1.1b | 1 | 100% |
| mz.NanoGod 2.02 | 1 | 100% |

Hadur died in 102 of 140 rounds, at a mean tick of 1142. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| jk.melee.Neuromancer 7.12 | 55 | 54% | 77 |
| brainfade.melee.Dusk 0.44 | 17 | 17% | 27 |
| dummy.micro.Sparrow 2.5 | 13 | 13% | 17 |
| mz.NanoGod 2.02 | 6 | 6% | 7 |
| wcsv.melee.EngineerMelee 0.1 | 4 | 4% | 7 |
| jab.DiamondStealer 5 | 2 | 2% | 2 |
| Krabb.akim2.Akim2 1.1b | 2 | 2% | 2 |
| cvt.Firsty 1.0 | 1 | 1% | 1 |
2 death(s) with no robot to name.

Posture (Hadur's M records, 137 rounds): 105446 melee ticks, 87405 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 32 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (137 rounds): longest scan gap while four or more were alive 32 ticks (137 rounds over 8); rounds whose longest gap at any count was over 8: 137; robots dropped as dead without a death event: 0.

Targeting waves (137 rounds): 32404 sent, 28895 reached their opponent, 4417 virtual hits (15.3% of those reached).

## Melee bench: F44

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 7 other Robocode JVMs running (hadur.bench.MeleeRunner x7), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 250 over 4 battles (62.5 per battle, most in one battle 123). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.7 | 95.4 | 112 / 140 | 1.41 | 22.0% | 25090 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 22.0% | 112 |
| stelo.Liblix 0.3.1 | 2.3 | 15.0% | 14 |
| tzu.TheArtOfWar 1.2 | 2.8 | 14.9% | 14 |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 4.3 | 9.2% | 0 |
| jwirde.Gort 2.0 | 5.3 | 8.5% | 0 |
| disan.Chair 2.2.0 | 6.0 | 7.7% | 0 |
| stf.PanzerGeneral 0.1 | 6.5 | 7.2% | 0 |
| wompi.Quokka 1.6 | 8.0 | 6.1% | 0 |
| sample.Crazy 1.0 | 9.3 | 4.8% | 0 |
| amk.jointstrike.JointStrike 0.2 | 9.8 | 4.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.7 | 95.9 | 29 / 35 | 6144 |
| 2 | 1 | 72.3 | 94.3 | 27 / 35 | 6070 |
| 3 | 1 | 73.3 | 97.1 | 29 / 35 | 6520 |
| 4 | 1 | 72.6 | 94.3 | 27 / 35 | 6356 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| stelo.Liblix 0.3.1 | 62 | 89% |
| tzu.TheArtOfWar 1.2 | 51 | 84% |
| jwirde.Gort 2.0 | 5 | 100% |
| disan.Chair 2.2.0 | 3 | 100% |
| stf.PanzerGeneral 0.1 | 2 | 100% |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 2 | 100% |
| amk.jointstrike.JointStrike 0.2 | 1 | 100% |
| wompi.Quokka 1.6 | 1 | 100% |

Hadur died in 30 of 140 rounds, at a mean tick of 958. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| tzu.TheArtOfWar 1.2 | 13 | 43% | 50 |
| stelo.Liblix 0.3.1 | 11 | 37% | 64 |
| jwirde.Gort 2.0 | 2 | 7% | 11 |
| stf.PanzerGeneral 0.1 | 1 | 3% | 5 |
| wompi.Quokka 1.6 | 1 | 3% | 1 |
| disan.Chair 2.2.0 | 0 | 0% | 5 |
| sample.Crazy 1.0 | 0 | 0% | 1 |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 0 | 0% | 1 |
2 death(s) with no robot to name.

Posture (Hadur's M records, 136 rounds): 100032 melee ticks, 40555 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 32 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (136 rounds): longest scan gap while four or more were alive 32 ticks (136 rounds over 8); rounds whose longest gap at any count was over 8: 136; robots dropped as dead without a death event: 0.

Targeting waves (136 rounds): 34156 sent, 30946 reached their opponent, 5880 virtual hits (19.0% of those reached).

## Melee bench: F45

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 4 other Robocode JVMs running (hadur.bench.MeleeRunner x4), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 143 over 4 battles (35.8 per battle, most in one battle 107). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.9 | 88.9 | 66 / 140 | 2.00 | 19.9% | 22759 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 19.9% | 66 |
| jje.BagPuss 1.2 | 2.8 | 13.0% | 10 |
| eem.IWillFireNoBullet v2.8 | 3.0 | 12.3% | 52 |
| sul.Lunar 1.1 | 4.0 | 10.5% | 7 |
| myl.nano.Graviton 1.10 | 4.3 | 10.8% | 3 |
| hvilela.HVilela 0.9 | 7.0 | 8.5% | 0 |
| pez.mini.ChironexFleckeri 0.5 | 7.0 | 7.8% | 1 |
| fm.claire 1.7 | 7.0 | 7.9% | 0 |
| abud.ThirdRobo 1.0 | 9.5 | 4.3% | 0 |
| wit.Deep7 2.0 | 9.5 | 4.9% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.0 | 88.6 | 20 / 35 | 5570 |
| 2 | 1 | 70.0 | 87.6 | 14 / 35 | 6031 |
| 3 | 1 | 70.3 | 90.8 | 16 / 35 | 5901 |
| 4 | 1 | 69.2 | 88.6 | 16 / 35 | 5257 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.IWillFireNoBullet v2.8 | 48 | 52% |
| jje.BagPuss 1.2 | 21 | 67% |
| sul.Lunar 1.1 | 12 | 83% |
| myl.nano.Graviton 1.10 | 12 | 92% |
| pez.mini.ChironexFleckeri 0.5 | 4 | 100% |
| fm.claire 1.7 | 1 | 100% |
| hvilela.HVilela 0.9 | 1 | 100% |
| wit.Deep7 2.0 | 1 | 0% |

Hadur died in 75 of 140 rounds, at a mean tick of 1686. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.IWillFireNoBullet v2.8 | 27 | 36% | 0 |
| jje.BagPuss 1.2 | 24 | 32% | 57 |
| sul.Lunar 1.1 | 10 | 13% | 30 |
| myl.nano.Graviton 1.10 | 6 | 8% | 21 |
| fm.claire 1.7 | 3 | 4% | 9 |
| hvilela.HVilela 0.9 | 3 | 4% | 5 |
| wit.Deep7 2.0 | 1 | 1% | 5 |
| pez.mini.ChironexFleckeri 0.5 | 0 | 0% | 9 |
| abud.ThirdRobo 1.0 | 0 | 0% | 2 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 138 rounds): 147698 melee ticks, 61111 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 42 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (138 rounds): longest scan gap while four or more were alive 42 ticks (138 rounds over 8); rounds whose longest gap at any count was over 8: 138; robots dropped as dead without a death event: 0.

Targeting waves (138 rounds): 42120 sent, 38765 reached their opponent, 5395 virtual hits (13.9% of those reached).

## Melee bench: F46

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 558 over 4 battles (139.5 per battle, most in one battle 223). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.4 | 85.6 | 58 / 140 | 2.30 | 17.5% | 17886 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.5 | 17.5% | 58 |
| rsalesc.melee.Medina 0.4.5 | 2.0 | 16.7% | 48 |
| kc.mini.Mirage 0.2 | 2.5 | 16.3% | 31 |
| mz.MicroSheep 1.0 | 4.3 | 10.4% | 1 |
| cx.Princess 1.0 | 5.3 | 9.2% | 1 |
| sadoner.killer 0.2 | 5.5 | 9.0% | 1 |
| arthord.NanoSatanMelee Beta | 7.0 | 7.5% | 0 |
| kurios.DOSexe .9a | 8.5 | 5.1% | 0 |
| jeremyreeder.collective.Prophet 5 | 8.5 | 5.3% | 0 |
| mbro.Detektor3 0.1.1 | 10.0 | 3.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 67.0 | 85.4 | 12 / 35 | 4495 |
| 2 | 3 | 65.8 | 81.9 | 12 / 35 | 3966 |
| 3 | 1 | 67.8 | 85.1 | 16 / 35 | 4795 |
| 4 | 1 | 68.9 | 89.8 | 18 / 35 | 4630 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kc.mini.Mirage 0.2 | 44 | 70% |
| rsalesc.melee.Medina 0.4.5 | 34 | 56% |
| mz.MicroSheep 1.0 | 4 | 100% |
| cx.Princess 1.0 | 4 | 100% |

Hadur died in 87 of 140 rounds, at a mean tick of 1032. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kc.mini.Mirage 0.2 | 35 | 40% | 64 |
| rsalesc.melee.Medina 0.4.5 | 30 | 34% | 52 |
| cx.Princess 1.0 | 5 | 6% | 7 |
| sadoner.killer 0.2 | 5 | 6% | 6 |
| mz.MicroSheep 1.0 | 4 | 5% | 6 |
| arthord.NanoSatanMelee Beta | 2 | 2% | 3 |
| jeremyreeder.collective.Prophet 5 | 1 | 1% | 1 |
| mbro.Detektor3 0.1.1 | 0 | 0% | 1 |
5 death(s) with no robot to name.

Posture (Hadur's M records, 140 rounds): 104176 melee ticks, 69289 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 33 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (140 rounds): longest scan gap while four or more were alive 33 ticks (140 rounds over 8); rounds whose longest gap at any count was over 8: 140; robots dropped as dead without a death event: 0.

Targeting waves (140 rounds): 30057 sent, 26578 reached their opponent, 3909 virtual hits (14.7% of those reached).

