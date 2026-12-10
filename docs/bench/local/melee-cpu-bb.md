# Bench suite: melee-census-317.txt

## Melee bench: F01

hadur117.Hadur 3.26bb against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 171 over 4 battles (42.8 per battle, most in one battle 46). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.0 | 89.5 | 86 / 140 | 1.94 | 19.5% | 23112 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26bb | 1.0 | 19.5% | 86 |
| voidious.Diamond 1.8.28 | 2.0 | 17.4% | 45 |
| sgp.JollyNinja 3.53 | 3.5 | 11.8% | 6 |
| mz.MicroGodMelee 1 | 4.0 | 10.5% | 5 |
| simonton.nano.WeekendObsession_Melee 1.0 | 4.8 | 10.7% | 0 |
| lorneswork.Predator 1.0 | 6.0 | 9.6% | 1 |
| adt.Ar2 1.0 | 6.8 | 8.0% | 0 |
| kawigi.sbf.FloodSonnet 0.9 | 8.3 | 5.5% | 0 |
| skm.butterfly 1.0 | 8.8 | 4.4% | 0 |
| mym.EdgeStalker 1.0 | 10.0 | 2.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.9 | 92.4 | 26 / 35 | 5868 |
| 2 | 1 | 70.1 | 91.7 | 16 / 35 | 5748 |
| 3 | 1 | 70.6 | 91.4 | 26 / 35 | 5587 |
| 4 | 1 | 68.5 | 82.5 | 18 / 35 | 5909 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| voidious.Diamond 1.8.28 | 82 | 68% |
| sgp.JollyNinja 3.53 | 12 | 75% |
| mz.MicroGodMelee 1 | 8 | 88% |
| lorneswork.Predator 1.0 | 7 | 100% |
| simonton.nano.WeekendObsession_Melee 1.0 | 5 | 100% |
| adt.Ar2 1.0 | 2 | 100% |

Hadur died in 57 of 140 rounds, at a mean tick of 1585. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| voidious.Diamond 1.8.28 | 27 | 47% | 83 |
| sgp.JollyNinja 3.53 | 8 | 14% | 15 |
| simonton.nano.WeekendObsession_Melee 1.0 | 8 | 14% | 14 |
| lorneswork.Predator 1.0 | 6 | 11% | 14 |
| mz.MicroGodMelee 1 | 3 | 5% | 9 |
| adt.Ar2 1.0 | 1 | 2% | 3 |
| skm.butterfly 1.0 | 1 | 2% | 1 |
3 death(s) with no robot to name.

Posture (Hadur's M records, 132 rounds): 87530 melee ticks, 173563 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 56 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (132 rounds): longest scan gap while four or more were alive 56 ticks (132 rounds over 8); rounds whose longest gap at any count was over 8: 132; robots dropped as dead without a death event: 0.

Targeting waves (132 rounds): 27734 sent, 24420 reached their opponent, 4585 virtual hits (18.8% of those reached).

## Melee bench: F02

hadur117.Hadur 3.26bb against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 195 over 4 battles (48.8 per battle, most in one battle 54). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.8 | 88.8 | 81 / 140 | 2.01 | 19.6% | 21488 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26bb | 1.0 | 19.6% | 81 |
| pulsar.PulsarMax 0.8.9 | 2.3 | 14.4% | 23 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 2.8 | 14.0% | 11 |
| lrem.micro.SpikeSoldier 0.4 | 4.3 | 10.8% | 3 |
| com.cohesiva.robocode.ManOwaR 1.0 | 4.8 | 10.5% | 10 |
| sch.Simone 0.3d | 6.3 | 7.7% | 4 |
| fnc.bandit.Bandit 5.2.0 | 7.3 | 7.4% | 2 |
| Noran.BitchingElk 0.054 | 7.5 | 6.9% | 3 |
| stelo.PatternRobot 1.0 | 9.3 | 5.2% | 3 |
| fullsail.SweetTea 1.1 | 9.8 | 3.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.6 | 87.3 | 20 / 35 | 4925 |
| 2 | 1 | 72.2 | 94.0 | 26 / 35 | 5888 |
| 3 | 1 | 68.8 | 85.1 | 15 / 35 | 5114 |
| 4 | 1 | 69.8 | 88.9 | 20 / 35 | 5561 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| pulsar.PulsarMax 0.8.9 | 43 | 72% |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 30 | 83% |
| com.cohesiva.robocode.ManOwaR 1.0 | 11 | 64% |
| Noran.BitchingElk 0.054 | 7 | 100% |
| lrem.micro.SpikeSoldier 0.4 | 5 | 80% |
| sch.Simone 0.3d | 4 | 75% |
| stelo.PatternRobot 1.0 | 2 | 100% |
| fullsail.SweetTea 1.1 | 1 | 100% |
| fnc.bandit.Bandit 5.2.0 | 1 | 100% |

Hadur died in 59 of 140 rounds, at a mean tick of 936. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pulsar.PulsarMax 0.8.9 | 19 | 32% | 48 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 13 | 22% | 38 |
| lrem.micro.SpikeSoldier 0.4 | 9 | 15% | 10 |
| com.cohesiva.robocode.ManOwaR 1.0 | 7 | 12% | 19 |
| sch.Simone 0.3d | 4 | 7% | 7 |
| fullsail.SweetTea 1.1 | 3 | 5% | 5 |
| stelo.PatternRobot 1.0 | 2 | 3% | 3 |
| Noran.BitchingElk 0.054 | 1 | 2% | 7 |
| fnc.bandit.Bandit 5.2.0 | 1 | 2% | 3 |

Posture (Hadur's M records, 134 rounds): 111275 melee ticks, 33506 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 62 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (134 rounds): longest scan gap while four or more were alive 62 ticks (134 rounds over 8); rounds whose longest gap at any count was over 8: 134; robots dropped as dead without a death event: 0.

Targeting waves (134 rounds): 38306 sent, 35016 reached their opponent, 5510 virtual hits (15.7% of those reached).

## Melee bench: F03

hadur117.Hadur 3.26bb against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 158 over 4 battles (39.5 per battle, most in one battle 44). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.5 | 94.2 | 119 / 140 | 1.52 | 21.9% | 28277 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26bb | 1.0 | 21.9% | 119 |
| radnor.DoctorBob 1.42 | 3.0 | 13.4% | 3 |
| vuen.Cake 2.51 | 3.0 | 13.2% | 13 |
| kawigi.nano.Lib 1.0 | 3.0 | 13.1% | 4 |
| urdos.URDOS 1.3 | 5.0 | 9.6% | 1 |
| adt.Ar1 2.1 | 6.0 | 7.5% | 0 |
| oa.weak.FlyMk1 0.1 | 7.3 | 6.2% | 0 |
| ghent.ArthurPanzergon 1.0.0 | 8.3 | 5.8% | 0 |
| de.simpleworks.robocode.bots.swiBot 1.0 | 9.3 | 4.8% | 0 |
| bwbaugh.nano.Tirunculus 0.0.0a | 9.3 | 4.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.4 | 96.5 | 30 / 35 | 7462 |
| 2 | 1 | 72.4 | 94.9 | 30 / 35 | 6855 |
| 3 | 1 | 70.9 | 87.3 | 27 / 35 | 6952 |
| 4 | 1 | 73.3 | 98.1 | 32 / 35 | 7008 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| vuen.Cake 2.51 | 53 | 89% |
| radnor.DoctorBob 1.42 | 37 | 100% |
| kawigi.nano.Lib 1.0 | 30 | 100% |
| urdos.URDOS 1.3 | 3 | 100% |
| adt.Ar1 2.1 | 1 | 100% |

Hadur died in 21 of 140 rounds, at a mean tick of 665. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| vuen.Cake 2.51 | 6 | 29% | 54 |
| radnor.DoctorBob 1.42 | 5 | 24% | 35 |
| urdos.URDOS 1.3 | 4 | 19% | 7 |
| kawigi.nano.Lib 1.0 | 3 | 14% | 29 |
| bwbaugh.nano.Tirunculus 0.0.0a | 3 | 14% | 4 |
| de.simpleworks.robocode.bots.swiBot 1.0 | 0 | 0% | 4 |
| oa.weak.FlyMk1 0.1 | 0 | 0% | 1 |
| ghent.ArthurPanzergon 1.0.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 132 rounds): 86641 melee ticks, 27881 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 40 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (132 rounds): longest scan gap while four or more were alive 40 ticks (131 rounds over 8); rounds whose longest gap at any count was over 8: 131; robots dropped as dead without a death event: 0.

Targeting waves (132 rounds): 25192 sent, 22094 reached their opponent, 5507 virtual hits (24.9% of those reached).

## Melee bench: F04

hadur117.Hadur 3.26bb against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 105 over 4 battles (26.3 per battle, most in one battle 34). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.9 | 89.3 | 45 / 140 | 1.96 | 18.9% | 23807 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 22.0% | 94 |
| hadur117.Hadur 3.26bb | 2.0 | 18.9% | 45 |
| apc.LeeroyJenkins2 1.0 | 3.0 | 12.7% | 0 |
| TNT.TNT 0.99.1 | 4.3 | 10.1% | 1 |
| josago.Jorgito 0.16 | 4.8 | 9.0% | 0 |
| css.Delitioner 0.11 | 6.0 | 7.8% | 0 |
| tj.zombie1n 1.0.1 | 7.3 | 6.4% | 0 |
| rampancy.Durandal 2.1d | 7.8 | 6.0% | 0 |
| sp.Nanos.Ember 1.1 | 9.3 | 3.6% | 0 |
| spin.Bugstard 0.012b | 9.8 | 3.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 70.8 | 90.5 | 14 / 35 | 6375 |
| 2 | 2 | 70.0 | 90.2 | 9 / 35 | 6062 |
| 3 | 2 | 70.0 | 88.6 | 13 / 35 | 5922 |
| 4 | 2 | 69.0 | 87.9 | 9 / 35 | 5448 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 97 | 30% |
| TNT.TNT 0.99.1 | 7 | 86% |
| apc.LeeroyJenkins2 1.0 | 7 | 100% |
| josago.Jorgito 0.16 | 2 | 100% |
| css.Delitioner 0.11 | 1 | 100% |

Hadur died in 95 of 140 rounds, at a mean tick of 2500. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 75 | 79% | 106 |
| apc.LeeroyJenkins2 1.0 | 10 | 11% | 15 |
| josago.Jorgito 0.16 | 5 | 5% | 7 |
| TNT.TNT 0.99.1 | 2 | 2% | 8 |
| css.Delitioner 0.11 | 1 | 1% | 2 |
| sp.Nanos.Ember 1.1 | 1 | 1% | 1 |
| rampancy.Durandal 2.1d | 1 | 1% | 1 |

Posture (Hadur's M records, 132 rounds): 118972 melee ticks, 234744 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 80 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (132 rounds): longest scan gap while four or more were alive 80 ticks (132 rounds over 8); rounds whose longest gap at any count was over 8: 132; robots dropped as dead without a death event: 0.

Targeting waves (132 rounds): 36107 sent, 32870 reached their opponent, 4764 virtual hits (14.5% of those reached).

## Melee bench: F05

hadur117.Hadur 3.26bb against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 102 over 4 battles (25.5 per battle, most in one battle 29). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 65.5 | 80.1 | 30 / 140 | 2.79 | 16.0% | 17204 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| cb.fire.Firestarter 2.0f | 1.3 | 17.2% | 61 |
| justin.DemonicRage 3.4 | 1.8 | 16.7% | 35 |
| hadur117.Hadur 3.26bb | 3.0 | 16.0% | 30 |
| wompi.Numbat 2.1 | 4.0 | 12.6% | 6 |
| ms.Ares 0.19 | 5.3 | 9.9% | 1 |
| axeBots.HataMoto 3.09 | 5.8 | 9.7% | 6 |
| supersample.SuperBoxBot 1.0 | 7.0 | 5.9% | 1 |
| davidalves.net.DuelistMicroMelee 1.4 | 8.0 | 4.7% | 0 |
| Queens_teamrobot.UltraRazor 1.0 | 9.5 | 3.7% | 0 |
| GarmBox.Oranges 1.0 | 9.5 | 3.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 3 | 65.3 | 78.7 | 8 / 35 | 4305 |
| 2 | 3 | 66.4 | 81.3 | 9 / 35 | 4508 |
| 3 | 3 | 64.8 | 78.4 | 5 / 35 | 4270 |
| 4 | 3 | 65.6 | 81.9 | 8 / 35 | 4121 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| justin.DemonicRage 3.4 | 33 | 58% |
| cb.fire.Firestarter 2.0f | 20 | 25% |
| wompi.Numbat 2.1 | 8 | 63% |
| axeBots.HataMoto 3.09 | 2 | 0% |
| supersample.SuperBoxBot 1.0 | 2 | 50% |

Hadur died in 110 of 140 rounds, at a mean tick of 935. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| cb.fire.Firestarter 2.0f | 38 | 35% | 44 |
| justin.DemonicRage 3.4 | 36 | 33% | 53 |
| wompi.Numbat 2.1 | 21 | 19% | 28 |
| ms.Ares 0.19 | 7 | 6% | 7 |
| axeBots.HataMoto 3.09 | 5 | 5% | 5 |
| davidalves.net.DuelistMicroMelee 1.4 | 1 | 1% | 1 |
| supersample.SuperBoxBot 1.0 | 1 | 1% | 1 |
| GarmBox.Oranges 1.0 | 1 | 1% | 1 |

Posture (Hadur's M records, 135 rounds): 106169 melee ticks, 35536 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 64 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (135 rounds): longest scan gap while four or more were alive 64 ticks (135 rounds over 8); rounds whose longest gap at any count was over 8: 135; robots dropped as dead without a death event: 0.

Targeting waves (135 rounds): 31366 sent, 28012 reached their opponent, 4368 virtual hits (15.6% of those reached).

## Melee bench: F06

hadur117.Hadur 3.26bb against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 126 over 4 battles (31.5 per battle, most in one battle 34). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.3 | 94.3 | 110 / 140 | 1.51 | 21.5% | 24618 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26bb | 1.0 | 21.5% | 110 |
| jekl.StoneGhost 0.7 | 2.0 | 14.1% | 6 |
| origin.SleepSiphon 1.7b | 3.0 | 13.2% | 15 |
| pe.minimelee.SandboxMiniMelee 1.1 | 4.0 | 11.9% | 6 |
| mld.Wisdom 1.0 | 5.3 | 9.5% | 2 |
| gg.Wolverine 2.0 | 5.8 | 8.9% | 1 |
| ers.nano.hawk.HawkLA 3.0m | 7.3 | 6.6% | 2 |
| DBall.NUKE 0.1 | 8.3 | 6.2% | 0 |
| spinnercat.Omen 1.0 | 8.5 | 5.8% | 0 |
| sample.Fire 1.0 | 10.0 | 2.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.2 | 96.2 | 30 / 35 | 6344 |
| 2 | 1 | 70.9 | 91.7 | 25 / 35 | 5776 |
| 3 | 1 | 71.7 | 93.7 | 25 / 35 | 5836 |
| 4 | 1 | 73.2 | 95.6 | 30 / 35 | 6662 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| origin.SleepSiphon 1.7b | 41 | 95% |
| jekl.StoneGhost 0.7 | 40 | 98% |
| pe.minimelee.SandboxMiniMelee 1.1 | 22 | 91% |
| gg.Wolverine 2.0 | 7 | 100% |
| mld.Wisdom 1.0 | 3 | 100% |
| ers.nano.hawk.HawkLA 3.0m | 1 | 100% |
| DBall.NUKE 0.1 | 1 | 100% |

Hadur died in 33 of 140 rounds, at a mean tick of 893. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| origin.SleepSiphon 1.7b | 11 | 33% | 45 |
| jekl.StoneGhost 0.7 | 10 | 30% | 47 |
| pe.minimelee.SandboxMiniMelee 1.1 | 5 | 15% | 18 |
| mld.Wisdom 1.0 | 3 | 9% | 12 |
| gg.Wolverine 2.0 | 2 | 6% | 10 |
| DBall.NUKE 0.1 | 0 | 0% | 4 |
| ers.nano.hawk.HawkLA 3.0m | 0 | 0% | 3 |
| sample.Fire 1.0 | 0 | 0% | 1 |
2 death(s) with no robot to name.

Posture (Hadur's M records, 132 rounds): 95948 melee ticks, 34768 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 40 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (132 rounds): longest scan gap while four or more were alive 40 ticks (132 rounds over 8); rounds whose longest gap at any count was over 8: 132; robots dropped as dead without a death event: 0.

Targeting waves (132 rounds): 29470 sent, 26199 reached their opponent, 5761 virtual hits (22.0% of those reached).

## Melee bench: F07

hadur117.Hadur 3.26bb against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 5 other Robocode JVMs running (hadur.bench.MeleeRunner x5), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 77 over 4 battles (19.3 per battle, most in one battle 22). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.2 | 94.8 | 91 / 140 | 1.46 | 21.5% | 27019 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26bb | 1.0 | 21.5% | 91 |
| rsalesc.melee.Monk 0.3.6c | 2.5 | 15.9% | 16 |
| rtk.Tachikoma 1.0 | 2.5 | 16.3% | 20 |
| franzor.Lizt 1.3.1 | 4.5 | 11.3% | 9 |
| oog.melee.CapuletDroid 1.1 | 4.5 | 11.0% | 4 |
| lrem.micro.MoggFanatic 0.2 | 6.3 | 7.9% | 0 |
| exauge.GateKeeper 1.1.121g | 6.8 | 7.3% | 0 |
| skm.PateranBotlock2 1.0 | 8.0 | 4.7% | 0 |
| sample.Target 1.0 | 9.0 | 2.2% | 0 |
| drd.Dreadknoght 0.9 | 10.0 | 1.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.7 | 95.9 | 24 / 35 | 7008 |
| 2 | 1 | 72.2 | 93.7 | 19 / 35 | 6474 |
| 3 | 1 | 73.6 | 94.3 | 24 / 35 | 6996 |
| 4 | 1 | 73.2 | 95.6 | 24 / 35 | 6541 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rtk.Tachikoma 1.0 | 59 | 76% |
| rsalesc.melee.Monk 0.3.6c | 27 | 56% |
| franzor.Lizt 1.3.1 | 23 | 70% |
| oog.melee.CapuletDroid 1.1 | 17 | 88% |

Hadur died in 49 of 140 rounds, at a mean tick of 1531. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rtk.Tachikoma 1.0 | 26 | 53% | 71 |
| rsalesc.melee.Monk 0.3.6c | 14 | 29% | 38 |
| franzor.Lizt 1.3.1 | 7 | 14% | 2 |
| oog.melee.CapuletDroid 1.1 | 2 | 4% | 24 |
| lrem.micro.MoggFanatic 0.2 | 0 | 0% | 2 |
| drd.Dreadknoght 0.9 | 0 | 0% | 1 |

Posture (Hadur's M records, 132 rounds): 124283 melee ticks, 79912 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 32 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (132 rounds): longest scan gap while four or more were alive 32 ticks (132 rounds over 8); rounds whose longest gap at any count was over 8: 132; robots dropped as dead without a death event: 0.

Targeting waves (132 rounds): 35685 sent, 32367 reached their opponent, 5990 virtual hits (18.5% of those reached).

## Melee bench: F08

hadur117.Hadur 3.26bb against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 156 over 4 battles (39.0 per battle, most in one battle 44). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.9 | 93.0 | 96 / 140 | 1.63 | 20.2% | 20446 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26bb | 1.0 | 20.2% | 96 |
| shrub.Vapour v159 | 2.3 | 12.5% | 13 |
| tm.Yuugao 1.0 | 2.8 | 12.3% | 15 |
| com.spp.robocode.MostlyHarmless 010 | 4.8 | 10.0% | 5 |
| Krabb.sliNk.Garm 0.9u | 5.8 | 9.0% | 4 |
| jwst.DAD.DarkAndDarker 1.1 | 6.0 | 9.0% | 5 |
| m3thos.Eva00 1.1 | 6.0 | 8.9% | 2 |
| qualidafial.MajorDick 1.0.1 | 7.5 | 6.9% | 0 |
| SHAM.WOW 1.4 | 9.3 | 5.7% | 0 |
| zyx.nano.BacillusComma 1.0 | 9.8 | 5.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.7 | 92.4 | 27 / 35 | 5441 |
| 2 | 1 | 70.0 | 93.7 | 22 / 35 | 5061 |
| 3 | 1 | 68.2 | 90.5 | 19 / 35 | 4799 |
| 4 | 1 | 70.9 | 95.6 | 28 / 35 | 5145 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| tm.Yuugao 1.0 | 43 | 77% |
| shrub.Vapour v159 | 27 | 74% |
| com.spp.robocode.MostlyHarmless 010 | 20 | 85% |
| jwst.DAD.DarkAndDarker 1.1 | 9 | 78% |
| Krabb.sliNk.Garm 0.9u | 8 | 88% |
| m3thos.Eva00 1.1 | 7 | 86% |
| qualidafial.MajorDick 1.0.1 | 5 | 100% |
| SHAM.WOW 1.4 | 1 | 100% |

Hadur died in 44 of 140 rounds, at a mean tick of 830. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| tm.Yuugao 1.0 | 13 | 30% | 43 |
| shrub.Vapour v159 | 10 | 23% | 32 |
| Krabb.sliNk.Garm 0.9u | 8 | 18% | 17 |
| com.spp.robocode.MostlyHarmless 010 | 7 | 16% | 19 |
| jwst.DAD.DarkAndDarker 1.1 | 4 | 9% | 15 |
| SHAM.WOW 1.4 | 1 | 2% | 6 |
| m3thos.Eva00 1.1 | 1 | 2% | 6 |

Posture (Hadur's M records, 133 rounds): 95891 melee ticks, 31858 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 71 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (133 rounds): longest scan gap while four or more were alive 71 ticks (133 rounds over 8); rounds whose longest gap at any count was over 8: 133; robots dropped as dead without a death event: 0.

Targeting waves (133 rounds): 31168 sent, 27821 reached their opponent, 4897 virtual hits (17.6% of those reached).

## Melee bench: F09

hadur117.Hadur 3.26bb against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 3 other Robocode JVMs running (hadur.bench.MeleeRunner x3), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 128 over 4 battles (32.0 per battle, most in one battle 37). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.3 | 81.5 | 58 / 140 | 2.66 | 17.0% | 16330 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26bb | 1.5 | 17.0% | 58 |
| positive.Portia 1.26e | 1.5 | 16.6% | 50 |
| kc.micro.Figment 1.0 | 3.0 | 14.0% | 16 |
| pedersen.Grishnakh 1.0 | 4.0 | 11.1% | 12 |
| yagami.Tidus 0.11 | 5.3 | 10.0% | 0 |
| mc2.enemy.Original 0.9 | 5.8 | 9.1% | 4 |
| dft.Calliope 5.6 | 7.0 | 7.9% | 0 |
| step.nanoPri 1.0 | 8.0 | 5.4% | 0 |
| rdm.Dueler 0.4x | 9.5 | 4.4% | 0 |
| robar.nano.Assertive_Melee 0.2 | 9.5 | 4.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 66.2 | 79.4 | 18 / 35 | 4255 |
| 2 | 1 | 67.4 | 85.1 | 15 / 35 | 4161 |
| 3 | 2 | 66.8 | 83.2 | 14 / 35 | 4031 |
| 4 | 2 | 65.0 | 78.4 | 11 / 35 | 3883 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| positive.Portia 1.26e | 38 | 61% |
| kc.micro.Figment 1.0 | 22 | 77% |
| pedersen.Grishnakh 1.0 | 11 | 55% |
| yagami.Tidus 0.11 | 5 | 100% |
| dft.Calliope 5.6 | 4 | 100% |
| mc2.enemy.Original 0.9 | 3 | 67% |
| step.nanoPri 1.0 | 1 | 100% |

Hadur died in 82 of 140 rounds, at a mean tick of 849. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| positive.Portia 1.26e | 34 | 41% | 59 |
| kc.micro.Figment 1.0 | 15 | 18% | 32 |
| pedersen.Grishnakh 1.0 | 13 | 16% | 19 |
| mc2.enemy.Original 0.9 | 8 | 10% | 11 |
| yagami.Tidus 0.11 | 6 | 7% | 8 |
| robar.nano.Assertive_Melee 0.2 | 3 | 4% | 3 |
| dft.Calliope 5.6 | 2 | 2% | 6 |
| rdm.Dueler 0.4x | 1 | 1% | 1 |
| step.nanoPri 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 135 rounds): 103190 melee ticks, 34773 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 30 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (135 rounds): longest scan gap while four or more were alive 30 ticks (135 rounds over 8); rounds whose longest gap at any count was over 8: 135; robots dropped as dead without a death event: 0.

Targeting waves (135 rounds): 32668 sent, 29502 reached their opponent, 4123 virtual hits (14.0% of those reached).

## Melee bench: F10

hadur117.Hadur 3.26bb against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 152 over 4 battles (38.0 per battle, most in one battle 45). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.6 | 94.5 | 115 / 140 | 1.49 | 21.0% | 23998 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26bb | 1.0 | 21.0% | 115 |
| DTF.Kludgy 1.2b | 2.3 | 14.1% | 10 |
| ejb.Polaris 1.0.1 | 3.0 | 12.6% | 4 |
| ne.Chimera 1.2 | 3.8 | 12.8% | 4 |
| vStar.RAFzilla 2.15 | 5.3 | 10.0% | 4 |
| tvv.micro.Antares 1.1.1 | 5.8 | 9.7% | 2 |
| kurios.DOSexe .9b | 7.5 | 5.6% | 0 |
| sam.Samspin 1.0 | 8.0 | 5.4% | 1 |
| Grystrion.RandomTrackerNOREV 1.0 | 8.5 | 5.0% | 0 |
| donjezza.Muncho 1.0 | 10.0 | 3.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.1 | 93.3 | 28 / 35 | 5683 |
| 2 | 1 | 70.4 | 91.7 | 27 / 35 | 5450 |
| 3 | 1 | 72.4 | 95.9 | 30 / 35 | 6487 |
| 4 | 1 | 72.5 | 97.1 | 30 / 35 | 6378 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| DTF.Kludgy 1.2b | 42 | 90% |
| ejb.Polaris 1.0.1 | 32 | 100% |
| ne.Chimera 1.2 | 29 | 97% |
| kurios.DOSexe .9b | 6 | 100% |
| vStar.RAFzilla 2.15 | 6 | 83% |
| tvv.micro.Antares 1.1.1 | 6 | 100% |

Hadur died in 26 of 140 rounds, at a mean tick of 796. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| DTF.Kludgy 1.2b | 9 | 35% | 47 |
| ne.Chimera 1.2 | 7 | 27% | 29 |
| ejb.Polaris 1.0.1 | 3 | 12% | 29 |
| vStar.RAFzilla 2.15 | 3 | 12% | 9 |
| sam.Samspin 1.0 | 3 | 12% | 5 |
| tvv.micro.Antares 1.1.1 | 1 | 4% | 5 |
| kurios.DOSexe .9b | 0 | 0% | 10 |
| donjezza.Muncho 1.0 | 0 | 0% | 3 |

Posture (Hadur's M records, 132 rounds): 88745 melee ticks, 38901 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 89 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (132 rounds): longest scan gap while four or more were alive 89 ticks (132 rounds over 8); rounds whose longest gap at any count was over 8: 132; robots dropped as dead without a death event: 0.

Targeting waves (132 rounds): 29193 sent, 25881 reached their opponent, 4577 virtual hits (17.7% of those reached).

## Melee bench: F11

hadur117.Hadur 3.26bb against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 4 other Robocode JVMs running (hadur.bench.MeleeRunner x4), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 137 over 4 battles (34.3 per battle, most in one battle 41). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.7 | 85.1 | 62 / 140 | 2.34 | 17.6% | 16931 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26bb | 1.3 | 17.6% | 62 |
| rz.Aleph 0.34 | 1.8 | 16.5% | 49 |
| cx.mini.Nimrod 0.55 | 3.0 | 12.0% | 9 |
| djc.DynaBot 0.1.1 | 4.0 | 10.3% | 6 |
| br2.MobyDickBot 1.6 | 5.5 | 9.1% | 7 |
| uji.YellohFellah 1.0 | 6.0 | 8.5% | 6 |
| rdt199.Warlord 0.73 | 6.8 | 8.3% | 2 |
| KiraNL.Chupacabra 0.4 | 7.8 | 7.6% | 0 |
| jeremyreeder.Vincent 2011.12.09 | 9.3 | 5.5% | 0 |
| stelo.MirrorNano 1.3 | 9.8 | 4.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.2 | 88.3 | 20 / 35 | 4471 |
| 2 | 1 | 65.9 | 82.5 | 16 / 35 | 4134 |
| 3 | 2 | 65.7 | 81.6 | 12 / 35 | 4319 |
| 4 | 1 | 66.9 | 87.9 | 14 / 35 | 4007 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rz.Aleph 0.34 | 45 | 60% |
| cx.mini.Nimrod 0.55 | 16 | 88% |
| uji.YellohFellah 1.0 | 10 | 70% |
| rdt199.Warlord 0.73 | 8 | 75% |
| br2.MobyDickBot 1.6 | 6 | 83% |
| djc.DynaBot 0.1.1 | 5 | 60% |

Hadur died in 79 of 140 rounds, at a mean tick of 946. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rz.Aleph 0.34 | 35 | 44% | 63 |
| cx.mini.Nimrod 0.55 | 10 | 13% | 24 |
| uji.YellohFellah 1.0 | 9 | 11% | 12 |
| djc.DynaBot 0.1.1 | 7 | 9% | 12 |
| KiraNL.Chupacabra 0.4 | 6 | 8% | 6 |
| rdt199.Warlord 0.73 | 5 | 6% | 14 |
| br2.MobyDickBot 1.6 | 5 | 6% | 7 |
| stelo.MirrorNano 1.3 | 1 | 1% | 2 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 135 rounds): 107278 melee ticks, 34054 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 33 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (135 rounds): longest scan gap while four or more were alive 33 ticks (135 rounds over 8); rounds whose longest gap at any count was over 8: 135; robots dropped as dead without a death event: 0.

Targeting waves (135 rounds): 33630 sent, 30283 reached their opponent, 3891 virtual hits (12.8% of those reached).

## Melee bench: F12

hadur117.Hadur 3.26bb against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 4 other Robocode JVMs running (hadur.bench.MeleeRunner x4), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 164 over 4 battles (41.0 per battle, most in one battle 50). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.2 | 87.4 | 80 / 140 | 2.14 | 18.5% | 17007 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26bb | 1.0 | 18.5% | 80 |
| bts.wiki.RipCurl 0.9b | 2.3 | 14.2% | 21 |
| nat.PallasHawk 1.0 | 3.3 | 12.9% | 18 |
| darkcanuck.Leon 1.01 | 3.5 | 12.6% | 10 |
| brainfade.melee.Genghis 0.36 | 5.3 | 9.9% | 7 |
| jrm.Test0 1.0 | 6.3 | 8.3% | 0 |
| cs.sheldor.Talon 1.1 | 7.5 | 6.8% | 1 |
| jp.Perpy 16.0 | 7.8 | 6.6% | 2 |
| stuff.Vlad 0.1 | 8.5 | 5.6% | 0 |
| jaybot.bots.Oddball 4.0 | 9.8 | 4.7% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.8 | 89.2 | 24 / 35 | 4732 |
| 2 | 1 | 68.1 | 88.3 | 17 / 35 | 4263 |
| 3 | 1 | 68.6 | 88.6 | 24 / 35 | 4217 |
| 4 | 1 | 66.1 | 83.5 | 15 / 35 | 3795 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| bts.wiki.RipCurl 0.9b | 34 | 71% |
| darkcanuck.Leon 1.01 | 30 | 87% |
| nat.PallasHawk 1.0 | 29 | 62% |
| brainfade.melee.Genghis 0.36 | 6 | 67% |
| jrm.Test0 1.0 | 2 | 100% |
| stuff.Vlad 0.1 | 2 | 100% |
| jaybot.bots.Oddball 4.0 | 2 | 100% |
| cs.sheldor.Talon 1.1 | 2 | 50% |
| jp.Perpy 16.0 | 1 | 100% |

Hadur died in 62 of 140 rounds, at a mean tick of 750. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| bts.wiki.RipCurl 0.9b | 22 | 35% | 39 |
| nat.PallasHawk 1.0 | 14 | 23% | 30 |
| darkcanuck.Leon 1.01 | 11 | 18% | 42 |
| cs.sheldor.Talon 1.1 | 5 | 8% | 6 |
| brainfade.melee.Genghis 0.36 | 4 | 6% | 6 |
| jrm.Test0 1.0 | 2 | 3% | 7 |
| jaybot.bots.Oddball 4.0 | 2 | 3% | 4 |
| jp.Perpy 16.0 | 2 | 3% | 2 |
| stuff.Vlad 0.1 | 0 | 0% | 4 |

Posture (Hadur's M records, 133 rounds): 85419 melee ticks, 26495 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 25 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (133 rounds): longest scan gap while four or more were alive 25 ticks (133 rounds over 8); rounds whose longest gap at any count was over 8: 133; robots dropped as dead without a death event: 0.

Targeting waves (133 rounds): 28593 sent, 25186 reached their opponent, 4031 virtual hits (16.0% of those reached).

## Melee bench: F13

hadur117.Hadur 3.26bb against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 113 over 4 battles (28.3 per battle, most in one battle 32). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.5 | 84.3 | 64 / 140 | 2.41 | 17.4% | 18872 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26bb | 1.0 | 17.4% | 64 |
| mn.Combat 3.25.0 | 2.3 | 15.8% | 34 |
| ags.Glacier 0.2.11 | 2.8 | 15.6% | 23 |
| shinh.Entangled 0.3 | 4.3 | 12.6% | 13 |
| gh.micro.Gruweltje 0.7 | 4.8 | 11.6% | 6 |
| apc.Colossus2 0.17 | 6.0 | 7.6% | 0 |
| stelo.Wang 1.0 | 7.0 | 6.9% | 1 |
| ayk.WallHugger 1.0 | 8.5 | 4.6% | 0 |
| maribo.FollowFire 1 | 8.5 | 4.7% | 0 |
| sample.Tracker 1.0 | 10.0 | 3.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 65.9 | 79.4 | 13 / 35 | 4550 |
| 2 | 1 | 67.9 | 85.4 | 17 / 35 | 4749 |
| 3 | 1 | 67.6 | 83.2 | 17 / 35 | 4824 |
| 4 | 1 | 68.6 | 89.2 | 17 / 35 | 4749 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| ags.Glacier 0.2.11 | 32 | 81% |
| mn.Combat 3.25.0 | 31 | 65% |
| shinh.Entangled 0.3 | 22 | 77% |
| gh.micro.Gruweltje 0.7 | 5 | 20% |

Hadur died in 77 of 140 rounds, at a mean tick of 844. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| ags.Glacier 0.2.11 | 26 | 34% | 45 |
| mn.Combat 3.25.0 | 18 | 23% | 42 |
| shinh.Entangled 0.3 | 15 | 19% | 31 |
| gh.micro.Gruweltje 0.7 | 8 | 10% | 12 |
| apc.Colossus2 0.17 | 3 | 4% | 3 |
| maribo.FollowFire 1 | 3 | 4% | 3 |
| stelo.Wang 1.0 | 2 | 3% | 2 |
| ayk.WallHugger 1.0 | 1 | 1% | 2 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 134 rounds): 98458 melee ticks, 42866 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 101 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (134 rounds): longest scan gap while four or more were alive 101 ticks (134 rounds over 8); rounds whose longest gap at any count was over 8: 134; robots dropped as dead without a death event: 0.

Targeting waves (134 rounds): 28081 sent, 24495 reached their opponent, 3695 virtual hits (15.1% of those reached).

## Melee bench: F14

hadur117.Hadur 3.26bb against 8 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 170 over 4 battles (42.5 per battle, most in one battle 55). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.7 | 98.6 | 131 / 140 | 1.11 | 24.9% | 25536 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26bb | 1.0 | 24.9% | 131 |
| simonton.micro.Sprout 1.1.3 | 2.0 | 16.9% | 8 |
| co.edu.usb.rc.LidisTron 1.0 | 3.5 | 10.8% | 0 |
| Lo_Ian.Gandalf_V4 4.0 | 3.8 | 11.0% | 1 |
| sanyi.mikrobi.Roberto 1.0 | 4.8 | 10.4% | 0 |
| dmh.robocode.robot.RedDwarf 0.4 | 6.5 | 9.0% | 0 |
| sheldor.micro.PointInLineRRAL 1.0 | 6.5 | 8.8% | 0 |
| pa.Improved 1.0 | 8.0 | 6.4% | 0 |
| sample.TrackFire 1.0 | 9.0 | 1.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.3 | 99.3 | 33 / 35 | 5913 |
| 2 | 1 | 73.4 | 98.6 | 32 / 35 | 6324 |
| 3 | 1 | 73.6 | 97.5 | 33 / 35 | 6427 |
| 4 | 1 | 74.5 | 98.9 | 33 / 35 | 6872 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| simonton.micro.Sprout 1.1.3 | 90 | 93% |
| sheldor.micro.PointInLineRRAL 1.0 | 15 | 100% |
| sanyi.mikrobi.Roberto 1.0 | 13 | 100% |
| Lo_Ian.Gandalf_V4 4.0 | 8 | 100% |
| co.edu.usb.rc.LidisTron 1.0 | 8 | 100% |
| dmh.robocode.robot.RedDwarf 0.4 | 2 | 100% |
| pa.Improved 1.0 | 1 | 100% |

Hadur died in 9 of 140 rounds, at a mean tick of 898. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| simonton.micro.Sprout 1.1.3 | 7 | 78% | 78 |
| co.edu.usb.rc.LidisTron 1.0 | 1 | 11% | 6 |
| Lo_Ian.Gandalf_V4 4.0 | 1 | 11% | 6 |
| sheldor.micro.PointInLineRRAL 1.0 | 0 | 0% | 23 |
| sanyi.mikrobi.Roberto 1.0 | 0 | 0% | 16 |
| dmh.robocode.robot.RedDwarf 0.4 | 0 | 0% | 4 |
| pa.Improved 1.0 | 0 | 0% | 4 |
| sample.TrackFire 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 132 rounds): 79415 melee ticks, 37549 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 25 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (132 rounds): longest scan gap while four or more were alive 25 ticks (132 rounds over 8); rounds whose longest gap at any count was over 8: 132; robots dropped as dead without a death event: 0.

Targeting waves (132 rounds): 23735 sent, 20936 reached their opponent, 5078 virtual hits (24.3% of those reached).

## Melee bench: F15

hadur117.Hadur 3.26bb against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 168 over 4 battles (42.0 per battle, most in one battle 47). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.5 | 88.6 | 91 / 140 | 2.03 | 20.2% | 23563 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26bb | 1.0 | 20.2% | 91 |
| kawigi.micro.Shiz 1.1 | 2.5 | 13.6% | 12 |
| emp.Yngwie 1.11 | 2.8 | 12.8% | 23 |
| mld.DustBunny 3.8 | 4.0 | 11.8% | 4 |
| cb.nano.Insomnia 1.0 | 4.8 | 11.3% | 3 |
| kawigi.robot.Girl 1.2 | 6.0 | 9.3% | 6 |
| Grystrion.TrackerWO 1.0 | 7.3 | 6.5% | 0 |
| lambdaxy.TBot 0.1 | 7.8 | 6.0% | 0 |
| com.cgarias.rc.AdvancedTrackerII 1.0 | 9.5 | 4.0% | 0 |
| divineomega.TrialBot 0.003 | 9.5 | 4.3% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.5 | 82.2 | 20 / 35 | 5443 |
| 2 | 1 | 71.2 | 90.5 | 22 / 35 | 6231 |
| 3 | 1 | 71.4 | 91.4 | 28 / 35 | 5985 |
| 4 | 1 | 70.9 | 90.2 | 21 / 35 | 5904 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| emp.Yngwie 1.11 | 42 | 83% |
| kawigi.micro.Shiz 1.1 | 25 | 88% |
| mld.DustBunny 3.8 | 16 | 100% |
| cb.nano.Insomnia 1.0 | 11 | 100% |
| kawigi.robot.Girl 1.2 | 9 | 56% |
| divineomega.TrialBot 0.003 | 3 | 67% |

Hadur died in 49 of 140 rounds, at a mean tick of 947. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| emp.Yngwie 1.11 | 16 | 33% | 61 |
| kawigi.robot.Girl 1.2 | 10 | 20% | 14 |
| kawigi.micro.Shiz 1.1 | 9 | 18% | 24 |
| mld.DustBunny 3.8 | 4 | 8% | 19 |
| cb.nano.Insomnia 1.0 | 4 | 8% | 10 |
| divineomega.TrialBot 0.003 | 4 | 8% | 8 |
| Grystrion.TrackerWO 1.0 | 2 | 4% | 4 |

Posture (Hadur's M records, 134 rounds): 109758 melee ticks, 39791 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 70 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (134 rounds): longest scan gap while four or more were alive 70 ticks (134 rounds over 8); rounds whose longest gap at any count was over 8: 134; robots dropped as dead without a death event: 0.

Targeting waves (134 rounds): 34485 sent, 31135 reached their opponent, 5007 virtual hits (16.1% of those reached).

## Melee bench: F16

hadur117.Hadur 3.26bb against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 4 other Robocode JVMs running (hadur.bench.MeleeRunner x4), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 160 over 4 battles (40.0 per battle, most in one battle 52). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.7 | 91.3 | 104 / 140 | 1.79 | 21.0% | 24409 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26bb | 1.0 | 21.0% | 104 |
| gh.Griezel 0.5.2 | 2.0 | 15.6% | 15 |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 3.0 | 13.9% | 7 |
| techdude.forest.FlamingForest 1.1 | 4.3 | 10.1% | 11 |
| bvh.fnr.Fenrir 0.36l | 5.0 | 9.3% | 1 |
| tvv.nano.Polaris 1.2 | 6.0 | 8.7% | 2 |
| stelo.IntrinsicVolatility 1.4 | 6.8 | 7.4% | 0 |
| asd.Cthulhu 1.3 | 8.5 | 5.1% | 0 |
| repositorio.NanoStep 1.0 | 9.0 | 4.6% | 0 |
| divineomega.DivineBot 1.9.4.5 | 9.5 | 4.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.1 | 90.5 | 26 / 35 | 5800 |
| 2 | 1 | 71.4 | 91.1 | 26 / 35 | 5910 |
| 3 | 1 | 72.0 | 90.8 | 26 / 35 | 6314 |
| 4 | 1 | 72.2 | 92.7 | 26 / 35 | 6385 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| gh.Griezel 0.5.2 | 55 | 98% |
| techdude.forest.FlamingForest 1.1 | 20 | 95% |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 13 | 92% |
| bvh.fnr.Fenrir 0.36l | 7 | 100% |
| tvv.nano.Polaris 1.2 | 7 | 100% |
| stelo.IntrinsicVolatility 1.4 | 3 | 100% |
| divineomega.DivineBot 1.9.4.5 | 2 | 100% |

Hadur died in 37 of 140 rounds, at a mean tick of 878. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| ags.surreptitious.MiniSurreptitious 0.0.1 | 10 | 27% | 24 |
| bvh.fnr.Fenrir 0.36l | 10 | 27% | 14 |
| gh.Griezel 0.5.2 | 9 | 24% | 64 |
| techdude.forest.FlamingForest 1.1 | 4 | 11% | 24 |
| divineomega.DivineBot 1.9.4.5 | 2 | 5% | 6 |
| stelo.IntrinsicVolatility 1.4 | 1 | 3% | 4 |
| asd.Cthulhu 1.3 | 1 | 3% | 1 |
| tvv.nano.Polaris 1.2 | 0 | 0% | 2 |
| repositorio.NanoStep 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 133 rounds): 117038 melee ticks, 46105 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 26 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (133 rounds): longest scan gap while four or more were alive 26 ticks (133 rounds over 8); rounds whose longest gap at any count was over 8: 133; robots dropped as dead without a death event: 0.

Targeting waves (133 rounds): 37070 sent, 33932 reached their opponent, 5567 virtual hits (16.4% of those reached).

## Melee bench: F17

hadur117.Hadur 3.26bb against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 4 other Robocode JVMs running (hadur.bench.MeleeRunner x4), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 140 over 4 battles (35.0 per battle, most in one battle 37). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.9 | 85.6 | 85 / 140 | 2.29 | 19.6% | 24041 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26bb | 1.0 | 19.6% | 85 |
| et.Predator 1.8 | 2.5 | 13.7% | 13 |
| oog.melee.Mercutio 1.0 | 3.3 | 13.1% | 21 |
| cx.BlestPain 1.41 | 3.3 | 12.6% | 13 |
| ahf.NanoAndrew .4 | 5.0 | 10.1% | 5 |
| maribo.melee.BMV 0.1 | 6.0 | 9.0% | 1 |
| nic.Nicator 2.4 | 7.0 | 8.5% | 2 |
| edu.otg.spr.TheTeacher 1.2 | 8.3 | 5.9% | 0 |
| tex.Longbot 0.4 | 8.8 | 5.0% | 0 |
| goblin.Bender 2.4 | 10.0 | 2.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.2 | 89.5 | 24 / 35 | 6185 |
| 2 | 1 | 70.8 | 88.3 | 22 / 35 | 6325 |
| 3 | 1 | 67.7 | 79.4 | 20 / 35 | 5329 |
| 4 | 1 | 70.0 | 85.4 | 19 / 35 | 6202 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| et.Predator 1.8 | 32 | 84% |
| oog.melee.Mercutio 1.0 | 30 | 73% |
| cx.BlestPain 1.41 | 26 | 85% |
| ahf.NanoAndrew .4 | 8 | 88% |
| maribo.melee.BMV 0.1 | 4 | 100% |
| edu.otg.spr.TheTeacher 1.2 | 2 | 100% |
| nic.Nicator 2.4 | 1 | 100% |

Hadur died in 55 of 140 rounds, at a mean tick of 908. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| oog.melee.Mercutio 1.0 | 19 | 35% | 37 |
| cx.BlestPain 1.41 | 14 | 25% | 39 |
| et.Predator 1.8 | 12 | 22% | 38 |
| ahf.NanoAndrew .4 | 5 | 9% | 10 |
| maribo.melee.BMV 0.1 | 3 | 5% | 9 |
| nic.Nicator 2.4 | 1 | 2% | 4 |
| tex.Longbot 0.4 | 1 | 2% | 1 |
| edu.otg.spr.TheTeacher 1.2 | 0 | 0% | 1 |

Posture (Hadur's M records, 133 rounds): 102683 melee ticks, 68792 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 75 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (133 rounds): longest scan gap while four or more were alive 75 ticks (133 rounds over 8); rounds whose longest gap at any count was over 8: 133; robots dropped as dead without a death event: 0.

Targeting waves (133 rounds): 33381 sent, 30158 reached their opponent, 6105 virtual hits (20.2% of those reached).

## Melee bench: F18

hadur117.Hadur 3.26bb against 8 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 5 other Robocode JVMs running (hadur.bench.MeleeRunner x5), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 161 over 4 battles (40.3 per battle, most in one battle 48). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.7 | 92.5 | 107 / 140 | 1.60 | 22.7% | 19865 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26bb | 1.0 | 22.7% | 107 |
| uji.DBH 1.1 | 2.3 | 13.5% | 8 |
| agd.Mooserwirt2 2.7 | 3.0 | 13.4% | 11 |
| ratosh.Nobo 0.21 | 4.8 | 10.3% | 3 |
| sigterm.Sigterm 1.0 | 4.8 | 10.5% | 6 |
| spinnercat.Robovirus 2.718 | 5.8 | 9.7% | 3 |
| kawigi.mini.Fhqwhgads 1.1 | 6.5 | 8.6% | 0 |
| WarfaJibril.Jibril_Warfa_Andromeda 1.11 | 8.3 | 5.8% | 0 |
| stelo.WangRobot 1.0 | 8.8 | 5.4% | 2 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.4 | 90.7 | 25 / 35 | 5079 |
| 2 | 1 | 70.3 | 92.1 | 27 / 35 | 4668 |
| 3 | 1 | 70.4 | 90.7 | 27 / 35 | 4795 |
| 4 | 1 | 71.9 | 96.4 | 28 / 35 | 5323 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| uji.DBH 1.1 | 42 | 88% |
| agd.Mooserwirt2 2.7 | 31 | 87% |
| sigterm.Sigterm 1.0 | 17 | 88% |
| spinnercat.Robovirus 2.718 | 10 | 80% |
| ratosh.Nobo 0.21 | 8 | 88% |
| kawigi.mini.Fhqwhgads 1.1 | 7 | 100% |
| WarfaJibril.Jibril_Warfa_Andromeda 1.11 | 3 | 100% |
| stelo.WangRobot 1.0 | 2 | 100% |

Hadur died in 33 of 140 rounds, at a mean tick of 828. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| agd.Mooserwirt2 2.7 | 10 | 30% | 32 |
| uji.DBH 1.1 | 7 | 21% | 30 |
| ratosh.Nobo 0.21 | 7 | 21% | 18 |
| sigterm.Sigterm 1.0 | 4 | 12% | 18 |
| spinnercat.Robovirus 2.718 | 3 | 9% | 13 |
| WarfaJibril.Jibril_Warfa_Andromeda 1.11 | 1 | 3% | 8 |
| stelo.WangRobot 1.0 | 1 | 3% | 2 |
| kawigi.mini.Fhqwhgads 1.1 | 0 | 0% | 17 |

Posture (Hadur's M records, 133 rounds): 87837 melee ticks, 34141 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 43 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (133 rounds): longest scan gap while four or more were alive 43 ticks (133 rounds over 8); rounds whose longest gap at any count was over 8: 133; robots dropped as dead without a death event: 0.

Targeting waves (133 rounds): 26229 sent, 23299 reached their opponent, 4971 virtual hits (21.3% of those reached).

## Melee bench: F19

hadur117.Hadur 3.26bb against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 111 over 4 battles (27.8 per battle, most in one battle 33). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.7 | 97.1 | 132 / 140 | 1.26 | 22.6% | 25503 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26bb | 1.0 | 22.6% | 132 |
| davidalves.net.DuelistMiniMelee 1.2 | 2.0 | 14.8% | 4 |
| krillr.mini.JointStrike 2.0.0 | 3.0 | 12.5% | 1 |
| mld.Infinity 2.2 | 4.5 | 10.6% | 2 |
| erdnis.Rover 0.3 | 4.5 | 10.6% | 1 |
| patson.PatsonTestBot 1.0 | 6.0 | 9.0% | 0 |
| mbh.Mbh 0.1 | 7.0 | 7.1% | 0 |
| pac.ABC 2.1 | 8.3 | 6.2% | 0 |
| pbg.R2D2 1.0 | 8.8 | 5.6% | 0 |
| pedersen.Moron 2.0 | 10.0 | 1.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.2 | 100.0 | 35 / 35 | 6643 |
| 2 | 1 | 72.6 | 91.4 | 31 / 35 | 6176 |
| 3 | 1 | 73.8 | 98.1 | 32 / 35 | 6313 |
| 4 | 1 | 74.0 | 99.0 | 34 / 35 | 6371 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| davidalves.net.DuelistMiniMelee 1.2 | 76 | 99% |
| krillr.mini.JointStrike 2.0.0 | 25 | 100% |
| mld.Infinity 2.2 | 13 | 100% |
| erdnis.Rover 0.3 | 10 | 90% |
| patson.PatsonTestBot 1.0 | 6 | 100% |
| pac.ABC 2.1 | 3 | 100% |
| mbh.Mbh 0.1 | 1 | 100% |

Hadur died in 8 of 140 rounds, at a mean tick of 447. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| krillr.mini.JointStrike 2.0.0 | 2 | 25% | 22 |
| davidalves.net.DuelistMiniMelee 1.2 | 1 | 13% | 39 |
| patson.PatsonTestBot 1.0 | 1 | 13% | 15 |
| erdnis.Rover 0.3 | 1 | 13% | 14 |
| mbh.Mbh 0.1 | 1 | 13% | 10 |
| pac.ABC 2.1 | 1 | 13% | 8 |
| pbg.R2D2 1.0 | 1 | 13% | 8 |
| mld.Infinity 2.2 | 0 | 0% | 23 |

Posture (Hadur's M records, 131 rounds): 79220 melee ticks, 27256 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 38 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (131 rounds): longest scan gap while four or more were alive 38 ticks (131 rounds over 8); rounds whose longest gap at any count was over 8: 131; robots dropped as dead without a death event: 0.

Targeting waves (131 rounds): 26695 sent, 23532 reached their opponent, 5046 virtual hits (21.4% of those reached).

## Melee bench: F20

hadur117.Hadur 3.26bb against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 142 over 4 battles (35.5 per battle, most in one battle 41). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.5 | 94.8 | 108 / 140 | 1.47 | 22.0% | 25809 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26bb | 1.0 | 22.0% | 108 |
| trm.Wrekt 1.1.6.f | 2.0 | 15.2% | 23 |
| fwb.Nine 1.0.1 | 3.8 | 10.3% | 2 |
| catcat20.Rabbit 0.001 | 4.0 | 10.3% | 3 |
| nz.jdc.nano.GridFu 1.0 | 4.3 | 10.4% | 2 |
| m3thos.mini.Eva01 0.5.5 | 6.0 | 8.6% | 1 |
| bayen.nut.Squirrel 1.615 | 7.3 | 7.5% | 1 |
| djdjdj.NanoSkunk10 1.0 | 8.3 | 6.0% | 0 |
| ntc.ControlledChaos 1.1.4 | 8.5 | 6.0% | 0 |
| sample.MyFirstJuniorRobot 1.0 | 10.0 | 3.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.9 | 93.7 | 26 / 35 | 6196 |
| 2 | 1 | 74.1 | 99.4 | 33 / 35 | 6814 |
| 3 | 1 | 71.0 | 91.1 | 22 / 35 | 6121 |
| 4 | 1 | 72.8 | 94.9 | 27 / 35 | 6678 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| trm.Wrekt 1.1.6.f | 57 | 81% |
| catcat20.Rabbit 0.001 | 25 | 92% |
| fwb.Nine 1.0.1 | 20 | 95% |
| bayen.nut.Squirrel 1.615 | 7 | 100% |
| m3thos.mini.Eva01 0.5.5 | 6 | 100% |
| nz.jdc.nano.GridFu 1.0 | 6 | 83% |
| djdjdj.NanoSkunk10 1.0 | 1 | 100% |
| ntc.ControlledChaos 1.1.4 | 1 | 100% |

Hadur died in 32 of 140 rounds, at a mean tick of 1070. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| trm.Wrekt 1.1.6.f | 19 | 59% | 67 |
| bayen.nut.Squirrel 1.615 | 4 | 13% | 13 |
| catcat20.Rabbit 0.001 | 3 | 9% | 27 |
| fwb.Nine 1.0.1 | 3 | 9% | 14 |
| m3thos.mini.Eva01 0.5.5 | 2 | 6% | 8 |
| nz.jdc.nano.GridFu 1.0 | 1 | 3% | 6 |
| djdjdj.NanoSkunk10 1.0 | 0 | 0% | 3 |
| ntc.ControlledChaos 1.1.4 | 0 | 0% | 2 |

Posture (Hadur's M records, 133 rounds): 107377 melee ticks, 47261 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 23 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (133 rounds): longest scan gap while four or more were alive 23 ticks (133 rounds over 8); rounds whose longest gap at any count was over 8: 133; robots dropped as dead without a death event: 0.

Targeting waves (133 rounds): 32766 sent, 29537 reached their opponent, 6230 virtual hits (21.1% of those reached).

## Melee bench: F21

hadur117.Hadur 3.26bb against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 101 over 4 battles (25.3 per battle, most in one battle 31). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.7 | 96.0 | 113 / 140 | 1.36 | 21.9% | 24693 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26bb | 1.0 | 21.9% | 113 |
| eem.EvBot v4.6.16 | 2.0 | 15.9% | 27 |
| dummy.mini.Scimitar 1.01 | 3.0 | 13.7% | 1 |
| cf.RiO.RiOx 4.2.1 | 4.0 | 11.7% | 0 |
| eld.Hmm 1.0 | 5.0 | 8.1% | 0 |
| oa.weak.BotherBot 0.1 | 6.0 | 7.1% | 0 |
| fire219.CatBot 1.0 | 7.0 | 6.5% | 0 |
| PSW.Relentless 0.1 | 8.5 | 5.4% | 0 |
| el.JumpShoot 0.2 | 8.5 | 5.3% | 0 |
| arthord.MannyPacquiao Beta | 10.0 | 4.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.9 | 94.6 | 29 / 35 | 6332 |
| 2 | 1 | 72.6 | 95.9 | 26 / 35 | 6172 |
| 3 | 1 | 72.3 | 95.2 | 27 / 35 | 5991 |
| 4 | 1 | 73.1 | 98.1 | 31 / 35 | 6198 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.EvBot v4.6.16 | 82 | 83% |
| dummy.mini.Scimitar 1.01 | 27 | 100% |
| cf.RiO.RiOx 4.2.1 | 15 | 100% |
| eld.Hmm 1.0 | 2 | 100% |
| oa.weak.BotherBot 0.1 | 1 | 100% |

Hadur died in 27 of 140 rounds, at a mean tick of 1168. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.EvBot v4.6.16 | 18 | 67% | 73 |
| dummy.mini.Scimitar 1.01 | 5 | 19% | 33 |
| cf.RiO.RiOx 4.2.1 | 3 | 11% | 16 |
| PSW.Relentless 0.1 | 1 | 4% | 1 |
| eld.Hmm 1.0 | 0 | 0% | 12 |
| oa.weak.BotherBot 0.1 | 0 | 0% | 3 |
| arthord.MannyPacquiao Beta | 0 | 0% | 2 |

Posture (Hadur's M records, 132 rounds): 112717 melee ticks, 56007 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 72 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (132 rounds): longest scan gap while four or more were alive 72 ticks (132 rounds over 8); rounds whose longest gap at any count was over 8: 132; robots dropped as dead without a death event: 0.

Targeting waves (132 rounds): 32411 sent, 29145 reached their opponent, 4597 virtual hits (15.8% of those reached).

## Melee bench: F22

hadur117.Hadur 3.26bb against 8 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 7 other Robocode JVMs running (hadur.bench.MeleeRunner x7), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 97 over 4 battles (24.3 per battle, most in one battle 29). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.3 | 88.4 | 78 / 140 | 1.93 | 20.7% | 18361 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26bb | 1.0 | 20.7% | 78 |
| pe.SandboxDT 2.71m | 2.0 | 17.4% | 33 |
| kvk.HebusLeTroll 0.35 | 3.0 | 16.1% | 21 |
| jlm.javaDisturbance 0.59 | 4.0 | 13.6% | 7 |
| bigpete.Stewie 1.0 | 5.0 | 10.8% | 1 |
| yk.JahRoslav 1.1 | 6.3 | 6.5% | 0 |
| tad.Dalek98 0.98 | 6.8 | 6.1% | 0 |
| gg.Squaraus 0.6 | 8.0 | 5.2% | 0 |
| pbg.NinjaX 1.2 | 9.0 | 3.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.4 | 90.7 | 21 / 35 | 4911 |
| 2 | 1 | 68.5 | 86.8 | 19 / 35 | 4363 |
| 3 | 1 | 68.9 | 88.6 | 19 / 35 | 4159 |
| 4 | 1 | 69.5 | 87.5 | 19 / 35 | 4928 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| pe.SandboxDT 2.71m | 36 | 69% |
| kvk.HebusLeTroll 0.35 | 35 | 71% |
| jlm.javaDisturbance 0.59 | 22 | 91% |
| bigpete.Stewie 1.0 | 7 | 100% |
| yk.JahRoslav 1.1 | 1 | 100% |

Hadur died in 62 of 140 rounds, at a mean tick of 849. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pe.SandboxDT 2.71m | 26 | 42% | 51 |
| kvk.HebusLeTroll 0.35 | 23 | 37% | 41 |
| jlm.javaDisturbance 0.59 | 10 | 16% | 31 |
| yk.JahRoslav 1.1 | 2 | 3% | 3 |
| gg.Squaraus 0.6 | 1 | 2% | 1 |
| bigpete.Stewie 1.0 | 0 | 0% | 7 |
| tad.Dalek98 0.98 | 0 | 0% | 2 |
| pbg.NinjaX 1.2 | 0 | 0% | 1 |

Posture (Hadur's M records, 133 rounds): 95267 melee ticks, 37979 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 25 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (133 rounds): longest scan gap while four or more were alive 25 ticks (133 rounds over 8); rounds whose longest gap at any count was over 8: 133; robots dropped as dead without a death event: 0.

Targeting waves (133 rounds): 28744 sent, 25892 reached their opponent, 3363 virtual hits (13.0% of those reached).

## Melee bench: F23

hadur117.Hadur 3.26bb against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 114 over 4 battles (28.5 per battle, most in one battle 34). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.3 | 95.2 | 115 / 140 | 1.43 | 22.0% | 25425 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26bb | 1.0 | 22.0% | 115 |
| pe.SandboxLump 1.52 | 2.0 | 16.2% | 18 |
| cre.Karolos 0.32 | 3.0 | 14.1% | 5 |
| stelo.AreaTargetingBot 1.1 | 4.3 | 10.0% | 1 |
| stelo.RamTrackSurfer 1.2 | 4.8 | 9.6% | 1 |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 6.3 | 8.7% | 0 |
| cw.megas.Blade 0.8 | 6.8 | 8.0% | 0 |
| sample.Walls 1.0 | 8.0 | 7.0% | 0 |
| cli.WasteOfAmmo 1.0 | 9.3 | 2.5% | 0 |
| rrh.Iwillfindyou 2.0 | 9.8 | 1.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.3 | 97.8 | 30 / 35 | 6882 |
| 2 | 1 | 73.5 | 97.5 | 29 / 35 | 6187 |
| 3 | 1 | 72.7 | 92.7 | 27 / 35 | 6246 |
| 4 | 1 | 72.8 | 93.0 | 29 / 35 | 6110 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| pe.SandboxLump 1.52 | 64 | 91% |
| cre.Karolos 0.32 | 35 | 91% |
| stelo.RamTrackSurfer 1.2 | 13 | 92% |
| stelo.AreaTargetingBot 1.1 | 5 | 100% |
| sample.Walls 1.0 | 4 | 100% |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 2 | 100% |
| cw.megas.Blade 0.8 | 2 | 100% |

Hadur died in 25 of 140 rounds, at a mean tick of 795. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| cre.Karolos 0.32 | 12 | 48% | 38 |
| pe.SandboxLump 1.52 | 9 | 36% | 55 |
| stelo.RamTrackSurfer 1.2 | 2 | 8% | 18 |
| stelo.AreaTargetingBot 1.1 | 1 | 4% | 8 |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 1 | 4% | 8 |
| cw.megas.Blade 0.8 | 0 | 0% | 6 |
| sample.Walls 1.0 | 0 | 0% | 5 |
| cli.WasteOfAmmo 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 132 rounds): 80135 melee ticks, 31441 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 33 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (132 rounds): longest scan gap while four or more were alive 33 ticks (132 rounds over 8); rounds whose longest gap at any count was over 8: 132; robots dropped as dead without a death event: 0.

Targeting waves (132 rounds): 24546 sent, 21309 reached their opponent, 5917 virtual hits (27.8% of those reached).

## Melee bench: F24

hadur117.Hadur 3.26bb against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 5 other Robocode JVMs running (hadur.bench.MeleeRunner x5), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 99 over 4 battles (24.8 per battle, most in one battle 32). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.5 | 82.6 | 60 / 140 | 2.56 | 17.2% | 17279 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26bb | 1.0 | 17.2% | 60 |
| rz.GlowBlowMelee 1.4 | 2.5 | 14.6% | 32 |
| florent.XSeries.X2 0.12 | 3.5 | 12.6% | 19 |
| davidalves.Phoenix 0.54 | 3.5 | 12.7% | 21 |
| pedersen.Ugluk 1.1.1 | 4.8 | 11.4% | 5 |
| oog.melee.Corsair 1.0 | 5.8 | 9.3% | 1 |
| stelo.SoJNanoMelee 1.1 | 7.5 | 6.6% | 1 |
| lunchie.Lunchbox 0.93 | 7.8 | 6.1% | 0 |
| as.FrankTheTank 1.3 | 8.8 | 5.2% | 2 |
| evd.X1 0.01 | 10.0 | 4.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 65.2 | 80.0 | 13 / 35 | 4065 |
| 2 | 1 | 67.9 | 86.0 | 15 / 35 | 4734 |
| 3 | 1 | 66.4 | 82.9 | 16 / 35 | 4183 |
| 4 | 1 | 66.4 | 81.6 | 16 / 35 | 4297 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rz.GlowBlowMelee 1.4 | 27 | 44% |
| pedersen.Ugluk 1.1.1 | 19 | 95% |
| davidalves.Phoenix 0.54 | 19 | 84% |
| florent.XSeries.X2 0.12 | 10 | 40% |
| oog.melee.Corsair 1.0 | 7 | 100% |
| as.FrankTheTank 1.3 | 2 | 50% |
| stelo.SoJNanoMelee 1.1 | 1 | 100% |
| lunchie.Lunchbox 0.93 | 1 | 100% |

Hadur died in 81 of 140 rounds, at a mean tick of 773. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rz.GlowBlowMelee 1.4 | 23 | 28% | 38 |
| florent.XSeries.X2 0.12 | 19 | 23% | 28 |
| davidalves.Phoenix 0.54 | 13 | 16% | 25 |
| pedersen.Ugluk 1.1.1 | 12 | 15% | 20 |
| oog.melee.Corsair 1.0 | 5 | 6% | 14 |
| as.FrankTheTank 1.3 | 3 | 4% | 6 |
| stelo.SoJNanoMelee 1.1 | 3 | 4% | 4 |
| lunchie.Lunchbox 0.93 | 1 | 1% | 2 |
| evd.X1 0.01 | 1 | 1% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 134 rounds): 89371 melee ticks, 26473 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 58 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (134 rounds): longest scan gap while four or more were alive 50 ticks (134 rounds over 8); rounds whose longest gap at any count was over 8: 134; robots dropped as dead without a death event: 0.

Targeting waves (134 rounds): 29244 sent, 25800 reached their opponent, 4563 virtual hits (17.7% of those reached).

## Melee bench: F25

hadur117.Hadur 3.26bb against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 112 over 4 battles (28.0 per battle, most in one battle 30). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.0 | 88.0 | 97 / 140 | 2.08 | 19.3% | 17733 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26bb | 1.0 | 19.3% | 97 |
| voidious.micro.BlitzBat 1.05 | 2.5 | 12.9% | 9 |
| voidious.mini.BrokenSword 2.0.3 | 3.0 | 12.9% | 10 |
| jdw.Hurricane 1.4 | 3.5 | 11.7% | 12 |
| ds.Oo 2.2 | 5.5 | 9.3% | 4 |
| gre.svman4.Morfeas 1.4.1 | 5.5 | 9.7% | 7 |
| awesomeness.Elite 1.0 | 7.8 | 7.0% | 1 |
| gjr.Cephalosporin 0.1 | 8.0 | 6.4% | 0 |
| adt.Ar2 1.1 | 8.3 | 6.2% | 0 |
| amk.ChumbaMini 0.2 | 10.0 | 4.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 67.6 | 84.1 | 23 / 35 | 4274 |
| 2 | 1 | 68.0 | 85.7 | 22 / 35 | 4165 |
| 3 | 1 | 70.3 | 91.1 | 25 / 35 | 4646 |
| 4 | 1 | 70.0 | 91.1 | 27 / 35 | 4648 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| voidious.mini.BrokenSword 2.0.3 | 29 | 93% |
| voidious.micro.BlitzBat 1.05 | 26 | 100% |
| jdw.Hurricane 1.4 | 24 | 96% |
| gre.svman4.Morfeas 1.4.1 | 14 | 79% |
| ds.Oo 2.2 | 5 | 100% |
| awesomeness.Elite 1.0 | 4 | 75% |
| gjr.Cephalosporin 0.1 | 1 | 100% |
| amk.ChumbaMini 0.2 | 1 | 100% |

Hadur died in 45 of 140 rounds, at a mean tick of 609. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| voidious.mini.BrokenSword 2.0.3 | 11 | 24% | 39 |
| voidious.micro.BlitzBat 1.05 | 7 | 16% | 21 |
| gre.svman4.Morfeas 1.4.1 | 7 | 16% | 18 |
| jdw.Hurricane 1.4 | 6 | 13% | 25 |
| awesomeness.Elite 1.0 | 6 | 13% | 11 |
| adt.Ar2 1.1 | 3 | 7% | 5 |
| ds.Oo 2.2 | 2 | 4% | 13 |
| amk.ChumbaMini 0.2 | 2 | 4% | 3 |
| gjr.Cephalosporin 0.1 | 1 | 2% | 4 |

Posture (Hadur's M records, 132 rounds): 78982 melee ticks, 21449 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 24 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (132 rounds): longest scan gap while four or more were alive 24 ticks (132 rounds over 8); rounds whose longest gap at any count was over 8: 132; robots dropped as dead without a death event: 0.

Targeting waves (132 rounds): 27985 sent, 24759 reached their opponent, 3822 virtual hits (15.4% of those reached).

## Melee bench: F26

hadur117.Hadur 3.26bb against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 144 over 4 battles (36.0 per battle, most in one battle 44). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.1 | 94.4 | 105 / 140 | 1.50 | 22.0% | 27883 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26bb | 1.0 | 22.0% | 105 |
| ak.Fermat 2.0 | 2.0 | 14.3% | 11 |
| shu.nitro.LENIN .T34 | 3.5 | 12.2% | 11 |
| lrem.Spectre 0.4.4 | 3.8 | 12.3% | 4 |
| js.PinBall 1.6 | 4.8 | 11.1% | 6 |
| jaybot.adv.bots.JayBot 2.0 | 6.0 | 9.4% | 3 |
| gh.mini.GrubbmOne 1.0 | 7.3 | 7.0% | 0 |
| fullsail.LaxativeTeaTwo 1.0 | 7.8 | 6.3% | 0 |
| sample.SpinBot 1.0 | 9.0 | 4.0% | 0 |
| logiblocs.SittingDroid 1.0 | 10.0 | 1.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.5 | 94.9 | 28 / 35 | 7130 |
| 2 | 1 | 73.5 | 95.9 | 28 / 35 | 7198 |
| 3 | 1 | 72.5 | 92.4 | 25 / 35 | 6806 |
| 4 | 1 | 73.1 | 94.6 | 24 / 35 | 6749 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| ak.Fermat 2.0 | 36 | 83% |
| shu.nitro.LENIN .T34 | 32 | 88% |
| lrem.Spectre 0.4.4 | 31 | 94% |
| js.PinBall 1.6 | 12 | 83% |
| fullsail.LaxativeTeaTwo 1.0 | 4 | 100% |
| jaybot.adv.bots.JayBot 2.0 | 3 | 100% |
| gh.mini.GrubbmOne 1.0 | 1 | 100% |

Hadur died in 35 of 140 rounds, at a mean tick of 946. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| ak.Fermat 2.0 | 13 | 37% | 36 |
| shu.nitro.LENIN .T34 | 8 | 23% | 45 |
| lrem.Spectre 0.4.4 | 6 | 17% | 28 |
| js.PinBall 1.6 | 5 | 14% | 17 |
| jaybot.adv.bots.JayBot 2.0 | 3 | 9% | 9 |
| fullsail.LaxativeTeaTwo 1.0 | 0 | 0% | 5 |

Posture (Hadur's M records, 132 rounds): 104008 melee ticks, 33147 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 24 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (132 rounds): longest scan gap while four or more were alive 24 ticks (132 rounds over 8); rounds whose longest gap at any count was over 8: 132; robots dropped as dead without a death event: 0.

Targeting waves (132 rounds): 32567 sent, 29278 reached their opponent, 6729 virtual hits (23.0% of those reached).

## Melee bench: F27

hadur117.Hadur 3.26bb against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 7 other Robocode JVMs running (hadur.bench.MeleeRunner x7), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 140 over 4 battles (35.0 per battle, most in one battle 39). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.8 | 96.5 | 119 / 140 | 1.31 | 21.6% | 22409 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26bb | 1.0 | 21.6% | 119 |
| mk.Alpha 0.2.1 | 2.0 | 13.4% | 11 |
| EH.Eagle 1.0.6 | 3.0 | 10.8% | 1 |
| sheldor.melee.nano.TestMelee 0.1 | 5.5 | 9.2% | 2 |
| techdude.kombat.FlamingKombat 1.5 | 5.8 | 9.3% | 2 |
| joe.ADinosaur 1.0 | 6.0 | 8.4% | 1 |
| wee.Gem 1.8.4 | 6.8 | 8.2% | 1 |
| throxbot.ThroxBot 0.1 | 7.0 | 8.0% | 2 |
| caimano.Furia_Ceca 0.22 | 8.0 | 7.3% | 1 |
| cs.Grudge 1.0 | 10.0 | 3.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.0 | 96.2 | 29 / 35 | 5001 |
| 2 | 1 | 72.2 | 97.1 | 30 / 35 | 5913 |
| 3 | 1 | 71.7 | 95.6 | 29 / 35 | 5781 |
| 4 | 1 | 72.1 | 97.1 | 31 / 35 | 5714 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| mk.Alpha 0.2.1 | 75 | 93% |
| EH.Eagle 1.0.6 | 24 | 100% |
| throxbot.ThroxBot 0.1 | 11 | 91% |
| sheldor.melee.nano.TestMelee 0.1 | 9 | 89% |
| techdude.kombat.FlamingKombat 1.5 | 3 | 100% |
| wee.Gem 1.8.4 | 2 | 50% |
| joe.ADinosaur 1.0 | 2 | 100% |
| caimano.Furia_Ceca 0.22 | 2 | 50% |

Hadur died in 21 of 140 rounds, at a mean tick of 745. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| mk.Alpha 0.2.1 | 10 | 48% | 63 |
| EH.Eagle 1.0.6 | 4 | 19% | 25 |
| throxbot.ThroxBot 0.1 | 2 | 10% | 13 |
| caimano.Furia_Ceca 0.22 | 2 | 10% | 4 |
| sheldor.melee.nano.TestMelee 0.1 | 1 | 5% | 15 |
| wee.Gem 1.8.4 | 1 | 5% | 8 |
| joe.ADinosaur 1.0 | 1 | 5% | 3 |
| techdude.kombat.FlamingKombat 1.5 | 0 | 0% | 8 |

Posture (Hadur's M records, 133 rounds): 82890 melee ticks, 30573 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 34 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (133 rounds): longest scan gap while four or more were alive 34 ticks (133 rounds over 8); rounds whose longest gap at any count was over 8: 133; robots dropped as dead without a death event: 0.

Targeting waves (133 rounds): 27105 sent, 23820 reached their opponent, 5495 virtual hits (23.1% of those reached).

## Melee bench: F28

hadur117.Hadur 3.26bb against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 4 other Robocode JVMs running (hadur.bench.MeleeRunner x4), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 127 over 4 battles (31.8 per battle, most in one battle 34). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.4 | 92.9 | 101 / 140 | 1.64 | 19.7% | 17662 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26bb | 1.0 | 19.7% | 101 |
| kid.test.NightFox .2 | 2.0 | 14.6% | 13 |
| uji.Antique 1.0 | 4.0 | 10.9% | 10 |
| qohnil.blot.BlotBot 3.61 | 4.0 | 10.5% | 9 |
| pfvicm.Sobieski 7.2.3b | 4.0 | 10.3% | 0 |
| ahr.ice.Ice 1.0.2 | 6.0 | 8.7% | 5 |
| amk.ChumbaWumba 0.3 | 7.3 | 7.8% | 1 |
| matt.advanced.Katana 1.0 | 8.5 | 6.3% | 1 |
| stelo.Lifestealer 1.0 | 9.0 | 5.7% | 0 |
| stelo.PianistNano 1.2 | 9.3 | 5.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.3 | 93.3 | 24 / 35 | 4808 |
| 2 | 1 | 70.0 | 93.3 | 30 / 35 | 4440 |
| 3 | 1 | 67.5 | 90.8 | 21 / 35 | 3775 |
| 4 | 1 | 69.9 | 94.0 | 26 / 35 | 4639 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kid.test.NightFox .2 | 57 | 91% |
| uji.Antique 1.0 | 26 | 81% |
| qohnil.blot.BlotBot 3.61 | 14 | 57% |
| ahr.ice.Ice 1.0.2 | 6 | 83% |
| pfvicm.Sobieski 7.2.3b | 5 | 100% |
| amk.ChumbaWumba 0.3 | 5 | 80% |
| stelo.PianistNano 1.2 | 3 | 100% |
| matt.advanced.Katana 1.0 | 2 | 100% |
| stelo.Lifestealer 1.0 | 1 | 100% |

Hadur died in 39 of 140 rounds, at a mean tick of 823. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| uji.Antique 1.0 | 14 | 36% | 40 |
| kid.test.NightFox .2 | 8 | 21% | 32 |
| qohnil.blot.BlotBot 3.61 | 6 | 15% | 22 |
| pfvicm.Sobieski 7.2.3b | 5 | 13% | 16 |
| stelo.PianistNano 1.2 | 3 | 8% | 5 |
| amk.ChumbaWumba 0.3 | 1 | 3% | 6 |
| ahr.ice.Ice 1.0.2 | 1 | 3% | 6 |
| stelo.Lifestealer 1.0 | 1 | 3% | 4 |
| matt.advanced.Katana 1.0 | 0 | 0% | 6 |

Posture (Hadur's M records, 132 rounds): 85956 melee ticks, 26994 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 49 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (132 rounds): longest scan gap while four or more were alive 49 ticks (132 rounds over 8); rounds whose longest gap at any count was over 8: 132; robots dropped as dead without a death event: 0.

Targeting waves (132 rounds): 28004 sent, 24777 reached their opponent, 3442 virtual hits (13.9% of those reached).

## Melee bench: F29

hadur117.Hadur 3.26bb against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 7 other Robocode JVMs running (hadur.bench.MeleeRunner x7), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 125 over 4 battles (31.3 per battle, most in one battle 37). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.9 | 90.9 | 87 / 140 | 1.82 | 20.2% | 20764 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26bb | 1.0 | 20.2% | 87 |
| zyx.mega.YersiniaPestis 3.1 | 2.5 | 14.5% | 19 |
| deewiant.Anomaly 0.2 | 2.5 | 14.7% | 26 |
| myl.micro.Troodon 1.10 | 4.0 | 12.5% | 5 |
| jok.PheonixM 0.1.2 | 5.0 | 10.2% | 0 |
| ph.melee.ArcherME 0.3 | 6.0 | 8.1% | 0 |
| fullsail.TimbotNoPrediction 1.0 | 7.0 | 5.9% | 0 |
| DBall.Anarchy 0.1 | 8.0 | 5.3% | 1 |
| ap.Frederick 1.1 | 9.3 | 4.8% | 2 |
| jangs.ns51 1.0 | 9.8 | 3.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.6 | 93.0 | 25 / 35 | 5287 |
| 2 | 1 | 71.3 | 92.7 | 23 / 35 | 5184 |
| 3 | 1 | 69.9 | 88.9 | 19 / 35 | 4964 |
| 4 | 1 | 70.7 | 88.9 | 20 / 35 | 5329 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| deewiant.Anomaly 0.2 | 45 | 69% |
| zyx.mega.YersiniaPestis 3.1 | 38 | 76% |
| jok.PheonixM 0.1.2 | 12 | 100% |
| myl.micro.Troodon 1.10 | 10 | 100% |
| DBall.Anarchy 0.1 | 2 | 100% |
| ph.melee.ArcherME 0.3 | 1 | 100% |
| ap.Frederick 1.1 | 1 | 100% |
| jangs.ns51 1.0 | 1 | 100% |

Hadur died in 53 of 140 rounds, at a mean tick of 965. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| deewiant.Anomaly 0.2 | 22 | 42% | 51 |
| zyx.mega.YersiniaPestis 3.1 | 18 | 34% | 49 |
| myl.micro.Troodon 1.10 | 7 | 13% | 17 |
| jok.PheonixM 0.1.2 | 4 | 8% | 17 |
| DBall.Anarchy 0.1 | 1 | 2% | 3 |
| jangs.ns51 1.0 | 1 | 2% | 1 |
| ph.melee.ArcherME 0.3 | 0 | 0% | 1 |

Posture (Hadur's M records, 132 rounds): 107062 melee ticks, 46291 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 34 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (132 rounds): longest scan gap while four or more were alive 34 ticks (132 rounds over 8); rounds whose longest gap at any count was over 8: 132; robots dropped as dead without a death event: 0.

Targeting waves (132 rounds): 34138 sent, 30877 reached their opponent, 4382 virtual hits (14.2% of those reached).

## Melee bench: F30

hadur117.Hadur 3.26bb against 8 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 105 over 4 battles (26.3 per battle, most in one battle 29). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.6 | 82.7 | 56 / 140 | 2.39 | 19.0% | 17531 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26bb | 1.0 | 19.0% | 56 |
| stelo.PastFuture 2.3.2 | 3.0 | 14.2% | 18 |
| oog.melee.Capulet 1.2 | 3.0 | 14.8% | 25 |
| darkcanuck.B26354 1.06 | 3.0 | 15.0% | 29 |
| intruder.PrairieWolf 2.61 | 5.0 | 10.4% | 7 |
| tripphippy.Alice 1.1 | 6.8 | 8.0% | 2 |
| fowl3628800.LightningBolt 2.6.0 | 7.0 | 7.8% | 3 |
| ntc.Opposite 1.5 | 7.3 | 7.7% | 0 |
| GarmBox.Anger 1.0 | 9.0 | 3.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 67.2 | 84.6 | 12 / 35 | 4578 |
| 2 | 1 | 68.3 | 86.4 | 21 / 35 | 4269 |
| 3 | 1 | 64.9 | 77.1 | 10 / 35 | 4398 |
| 4 | 1 | 65.9 | 82.5 | 13 / 35 | 4286 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| oog.melee.Capulet 1.2 | 34 | 59% |
| darkcanuck.B26354 1.06 | 25 | 68% |
| stelo.PastFuture 2.3.2 | 16 | 50% |
| intruder.PrairieWolf 2.61 | 9 | 78% |
| tripphippy.Alice 1.1 | 4 | 75% |
| fowl3628800.LightningBolt 2.6.0 | 2 | 50% |

Hadur died in 84 of 140 rounds, at a mean tick of 969. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| darkcanuck.B26354 1.06 | 28 | 33% | 46 |
| oog.melee.Capulet 1.2 | 24 | 29% | 45 |
| stelo.PastFuture 2.3.2 | 15 | 18% | 21 |
| fowl3628800.LightningBolt 2.6.0 | 10 | 12% | 12 |
| tripphippy.Alice 1.1 | 4 | 5% | 7 |
| intruder.PrairieWolf 2.61 | 2 | 2% | 8 |
| ntc.Opposite 1.5 | 1 | 1% | 1 |

Posture (Hadur's M records, 132 rounds): 107012 melee ticks, 32790 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 39 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (132 rounds): longest scan gap while four or more were alive 39 ticks (132 rounds over 8); rounds whose longest gap at any count was over 8: 132; robots dropped as dead without a death event: 0.

Targeting waves (132 rounds): 30696 sent, 27889 reached their opponent, 4513 virtual hits (16.2% of those reached).

## Melee bench: F31

hadur117.Hadur 3.26bb against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 4 other Robocode JVMs running (hadur.bench.MeleeRunner x4), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 118 over 4 battles (29.5 per battle, most in one battle 32). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.8 | 83.7 | 59 / 140 | 2.46 | 17.3% | 16387 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26bb | 1.5 | 17.3% | 59 |
| abc.Shadow 3.84i | 1.5 | 16.9% | 44 |
| gh.mini.Griezel 0.2 | 3.0 | 13.7% | 27 |
| d414.nano.Quantum 1.0.0 | 4.3 | 11.5% | 6 |
| spinnercat.micro.Tyger 0.1 | 4.8 | 10.8% | 3 |
| gh.nano.Grofvuil 0.2 | 6.0 | 8.1% | 0 |
| timmit.nano.TimDog 0.33 | 7.0 | 6.6% | 1 |
| fm.mammillarias 1.3 | 8.3 | 5.7% | 0 |
| Gecko.ultimateGeckoBot 1.0 | 8.8 | 4.9% | 0 |
| tlp.ThreeLeggedPig 1 | 10.0 | 4.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 67.3 | 83.5 | 17 / 35 | 4176 |
| 2 | 2 | 67.3 | 83.8 | 14 / 35 | 4282 |
| 3 | 1 | 66.7 | 86.0 | 15 / 35 | 3813 |
| 4 | 2 | 66.1 | 81.6 | 13 / 35 | 4116 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| abc.Shadow 3.84i | 42 | 62% |
| gh.mini.Griezel 0.2 | 31 | 58% |
| spinnercat.micro.Tyger 0.1 | 8 | 88% |
| d414.nano.Quantum 1.0.0 | 7 | 71% |
| timmit.nano.TimDog 0.33 | 2 | 50% |
| fm.mammillarias 1.3 | 1 | 100% |
| gh.nano.Grofvuil 0.2 | 1 | 100% |

Hadur died in 81 of 140 rounds, at a mean tick of 909. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| abc.Shadow 3.84i | 29 | 36% | 54 |
| gh.mini.Griezel 0.2 | 20 | 25% | 42 |
| d414.nano.Quantum 1.0.0 | 11 | 14% | 14 |
| spinnercat.micro.Tyger 0.1 | 9 | 11% | 15 |
| fm.mammillarias 1.3 | 5 | 6% | 6 |
| timmit.nano.TimDog 0.33 | 4 | 5% | 5 |
| gh.nano.Grofvuil 0.2 | 3 | 4% | 4 |

Posture (Hadur's M records, 133 rounds): 103797 melee ticks, 34072 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 49 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (133 rounds): longest scan gap while four or more were alive 49 ticks (133 rounds over 8); rounds whose longest gap at any count was over 8: 133; robots dropped as dead without a death event: 0.

Targeting waves (133 rounds): 32269 sent, 28961 reached their opponent, 4589 virtual hits (15.8% of those reached).

## Melee bench: F32

hadur117.Hadur 3.26bb against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 124 over 4 battles (31.0 per battle, most in one battle 33). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.8 | 89.7 | 104 / 140 | 1.93 | 19.3% | 19218 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26bb | 1.0 | 19.3% | 104 |
| kawigi.sbf.FloodHT 0.9.2 | 2.0 | 14.0% | 19 |
| apc.botM 3.0 | 3.0 | 11.5% | 5 |
| lxx.ConceptA 0.8 | 4.5 | 10.2% | 0 |
| vjik.UnViolation 1.1 | 5.3 | 9.3% | 3 |
| bayen.UbaMicro 1.4 | 5.3 | 9.6% | 2 |
| panzer.Panzer 0.2 | 7.0 | 8.2% | 0 |
| yk.JahMicro 1.0 | 8.3 | 6.8% | 3 |
| conscience.Electron 1.3g | 9.0 | 6.1% | 0 |
| donjezza.Jezza 1.0 | 9.8 | 5.1% | 4 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.2 | 89.2 | 28 / 35 | 4961 |
| 2 | 1 | 69.6 | 93.3 | 28 / 35 | 4819 |
| 3 | 1 | 67.0 | 84.8 | 21 / 35 | 4439 |
| 4 | 1 | 69.5 | 91.4 | 27 / 35 | 4999 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kawigi.sbf.FloodHT 0.9.2 | 58 | 86% |
| apc.botM 3.0 | 22 | 100% |
| lxx.ConceptA 0.8 | 12 | 100% |
| bayen.UbaMicro 1.4 | 9 | 100% |
| vjik.UnViolation 1.1 | 7 | 100% |
| yk.JahMicro 1.0 | 3 | 67% |
| panzer.Panzer 0.2 | 2 | 100% |
| donjezza.Jezza 1.0 | 1 | 0% |

Hadur died in 37 of 140 rounds, at a mean tick of 615. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kawigi.sbf.FloodHT 0.9.2 | 13 | 35% | 56 |
| bayen.UbaMicro 1.4 | 5 | 14% | 11 |
| lxx.ConceptA 0.8 | 4 | 11% | 14 |
| panzer.Panzer 0.2 | 4 | 11% | 7 |
| vjik.UnViolation 1.1 | 3 | 8% | 10 |
| conscience.Electron 1.3g | 3 | 8% | 9 |
| apc.botM 3.0 | 2 | 5% | 26 |
| yk.JahMicro 1.0 | 2 | 5% | 5 |
| donjezza.Jezza 1.0 | 1 | 3% | 2 |

Posture (Hadur's M records, 133 rounds): 77403 melee ticks, 36611 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 42 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (133 rounds): longest scan gap while four or more were alive 42 ticks (133 rounds over 8); rounds whose longest gap at any count was over 8: 133; robots dropped as dead without a death event: 0.

Targeting waves (133 rounds): 26186 sent, 22919 reached their opponent, 4109 virtual hits (17.9% of those reached).

## Melee bench: F33

hadur117.Hadur 3.26bb against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 117 over 4 battles (29.3 per battle, most in one battle 31). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.1 | 89.2 | 81 / 140 | 1.97 | 19.6% | 20529 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26bb | 1.0 | 19.6% | 81 |
| maribo.Quester 0.3 | 2.0 | 15.9% | 25 |
| sheldor.melee.nano.NaturalScience 1.2.1 | 3.0 | 13.8% | 16 |
| gre.svman4.Leonidas 1.3.2 | 4.0 | 11.0% | 10 |
| labg.Cataclysm 2.05 | 5.3 | 9.2% | 4 |
| baal.nano.N 1.42 | 6.0 | 9.2% | 1 |
| kinsen.melee.Angsaichmophobia 1.8c | 6.8 | 8.0% | 2 |
| zyx.micro.Ant 1.1 | 8.3 | 4.9% | 0 |
| sanja.First 0.1 | 8.8 | 4.9% | 1 |
| com.blogspot.malinkody.DestrobotMalin 1.0 | 10.0 | 3.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.7 | 89.2 | 21 / 35 | 5094 |
| 2 | 1 | 71.4 | 91.4 | 23 / 35 | 5470 |
| 3 | 1 | 68.9 | 86.7 | 17 / 35 | 4788 |
| 4 | 1 | 70.4 | 89.5 | 20 / 35 | 5177 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| maribo.Quester 0.3 | 48 | 81% |
| sheldor.melee.nano.NaturalScience 1.2.1 | 34 | 82% |
| gre.svman4.Leonidas 1.3.2 | 10 | 60% |
| labg.Cataclysm 2.05 | 7 | 86% |
| baal.nano.N 1.42 | 2 | 100% |
| kinsen.melee.Angsaichmophobia 1.8c | 1 | 0% |

Hadur died in 59 of 140 rounds, at a mean tick of 969. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| maribo.Quester 0.3 | 24 | 41% | 54 |
| sheldor.melee.nano.NaturalScience 1.2.1 | 12 | 20% | 40 |
| gre.svman4.Leonidas 1.3.2 | 10 | 17% | 14 |
| labg.Cataclysm 2.05 | 5 | 8% | 14 |
| kinsen.melee.Angsaichmophobia 1.8c | 4 | 7% | 5 |
| baal.nano.N 1.42 | 3 | 5% | 8 |
| zyx.micro.Ant 1.1 | 1 | 2% | 2 |
| sanja.First 0.1 | 0 | 0% | 3 |

Posture (Hadur's M records, 133 rounds): 113644 melee ticks, 29891 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 58 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (133 rounds): longest scan gap while four or more were alive 58 ticks (133 rounds over 8); rounds whose longest gap at any count was over 8: 133; robots dropped as dead without a death event: 0.

Targeting waves (133 rounds): 35356 sent, 32077 reached their opponent, 4506 virtual hits (14.0% of those reached).

## Melee bench: F34

hadur117.Hadur 3.26bb against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 7 other Robocode JVMs running (hadur.bench.MeleeRunner x7), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 138 over 4 battles (34.5 per battle, most in one battle 40). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.8 | 89.5 | 82 / 140 | 1.94 | 19.8% | 23000 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26bb | 1.0 | 19.8% | 82 |
| stelo.Spread 0.9 | 2.5 | 15.7% | 29 |
| kid.Gladiator .7.2 | 2.5 | 16.2% | 21 |
| tcf.Reach 3 | 4.5 | 10.9% | 0 |
| jcs.Seth 1.8 | 4.5 | 10.8% | 9 |
| cli.Dancer 1.1 | 6.0 | 8.8% | 0 |
| ratosh.Wesco 1.4 | 7.0 | 7.5% | 0 |
| amk.Punbot.Punbot 0.01 | 8.0 | 4.7% | 0 |
| sample.VelociRobot 1.0 | 9.0 | 3.2% | 0 |
| sample.RamFire 1.0 | 10.0 | 2.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.6 | 91.7 | 21 / 35 | 5995 |
| 2 | 1 | 70.9 | 90.8 | 20 / 35 | 5526 |
| 3 | 1 | 71.3 | 89.5 | 22 / 35 | 6000 |
| 4 | 1 | 69.7 | 86.0 | 19 / 35 | 5479 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| stelo.Spread 0.9 | 44 | 75% |
| kid.Gladiator .7.2 | 38 | 87% |
| jcs.Seth 1.8 | 10 | 80% |
| tcf.Reach 3 | 5 | 100% |
| cli.Dancer 1.1 | 2 | 100% |
| amk.Punbot.Punbot 0.01 | 1 | 100% |

Hadur died in 58 of 140 rounds, at a mean tick of 966. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| stelo.Spread 0.9 | 24 | 41% | 59 |
| kid.Gladiator .7.2 | 22 | 38% | 45 |
| tcf.Reach 3 | 6 | 10% | 14 |
| jcs.Seth 1.8 | 4 | 7% | 15 |
| amk.Punbot.Punbot 0.01 | 1 | 2% | 2 |
| ratosh.Wesco 1.4 | 1 | 2% | 1 |
| cli.Dancer 1.1 | 0 | 0% | 4 |

Posture (Hadur's M records, 133 rounds): 111057 melee ticks, 51229 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 32 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (133 rounds): longest scan gap while four or more were alive 32 ticks (133 rounds over 8); rounds whose longest gap at any count was over 8: 133; robots dropped as dead without a death event: 0.

Targeting waves (133 rounds): 32958 sent, 29677 reached their opponent, 4759 virtual hits (16.0% of those reached).

## Melee bench: F35

hadur117.Hadur 3.26bb against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 94 over 4 battles (23.5 per battle, most in one battle 29). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.1 | 85.4 | 60 / 140 | 2.31 | 17.5% | 16941 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| cz.libors.Ogi v1 | 1.0 | 17.8% | 66 |
| hadur117.Hadur 3.26bb | 2.0 | 17.5% | 60 |
| gh.mini.Gruwel 0.9 | 3.0 | 13.0% | 10 |
| rz.HawkOnFire 0.1 | 4.3 | 11.9% | 1 |
| dmh.robocode.robot.BlackDeath 9.2 | 4.8 | 11.0% | 2 |
| wit.Chuliath 1.0 | 6.0 | 7.0% | 0 |
| stelo.MyAgileRobot 0.2 | 7.8 | 5.5% | 0 |
| amk.ShizzleStiX.ShizzleStiX 0.6 | 8.0 | 5.7% | 1 |
| dans.Cinnamon 1.2 | 9.0 | 5.3% | 0 |
| myl.nano.KomoriNinja 1.1 | 9.3 | 5.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 67.9 | 88.3 | 15 / 35 | 4260 |
| 2 | 2 | 66.8 | 84.1 | 15 / 35 | 4384 |
| 3 | 2 | 66.7 | 83.5 | 15 / 35 | 4192 |
| 4 | 2 | 67.0 | 85.7 | 15 / 35 | 4105 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| cz.libors.Ogi v1 | 51 | 49% |
| gh.mini.Gruwel 0.9 | 18 | 83% |
| dmh.robocode.robot.BlackDeath 9.2 | 12 | 100% |
| rz.HawkOnFire 0.1 | 6 | 100% |
| amk.ShizzleStiX.ShizzleStiX 0.6 | 1 | 100% |
| stelo.MyAgileRobot 0.2 | 1 | 100% |

Hadur died in 80 of 140 rounds, at a mean tick of 1015. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| cz.libors.Ogi v1 | 44 | 55% | 73 |
| dmh.robocode.robot.BlackDeath 9.2 | 13 | 16% | 21 |
| gh.mini.Gruwel 0.9 | 10 | 13% | 25 |
| rz.HawkOnFire 0.1 | 6 | 8% | 12 |
| myl.nano.KomoriNinja 1.1 | 3 | 4% | 3 |
| amk.ShizzleStiX.ShizzleStiX 0.6 | 2 | 3% | 4 |
| wit.Chuliath 1.0 | 2 | 3% | 2 |

Posture (Hadur's M records, 135 rounds): 98391 melee ticks, 68776 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 23 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (135 rounds): longest scan gap while four or more were alive 23 ticks (135 rounds over 8); rounds whose longest gap at any count was over 8: 135; robots dropped as dead without a death event: 0.

Targeting waves (135 rounds): 29607 sent, 26213 reached their opponent, 3833 virtual hits (14.6% of those reached).

## Melee bench: F36

hadur117.Hadur 3.26bb against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 150 over 4 battles (37.5 per battle, most in one battle 45). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.0 | 94.5 | 111 / 140 | 1.49 | 21.5% | 22883 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26bb | 1.0 | 21.5% | 111 |
| alpha.RainingFire 1.0 | 2.8 | 12.6% | 9 |
| bzdp.Pansy 2.1 | 3.3 | 12.0% | 2 |
| mz.Cork 0.1 | 3.8 | 11.4% | 12 |
| bvh.micro.Freya 0.3 | 4.8 | 10.5% | 2 |
| m3thos.Eva02 0.7.1 | 6.3 | 9.6% | 3 |
| bvh.mini.Fenrir 0.39 | 6.3 | 9.3% | 0 |
| squidM.TentalceMeleeNano 1.1 | 8.3 | 5.4% | 0 |
| dl.BetterWalls 1.0 | 9.0 | 4.5% | 0 |
| sample.MyFirstRobot 1.0 | 9.8 | 3.3% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.6 | 94.0 | 24 / 35 | 5732 |
| 2 | 1 | 71.6 | 94.3 | 28 / 35 | 5590 |
| 3 | 1 | 72.1 | 93.3 | 28 / 35 | 5767 |
| 4 | 1 | 72.8 | 96.5 | 31 / 35 | 5794 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| bvh.micro.Freya 0.3 | 29 | 93% |
| alpha.RainingFire 1.0 | 26 | 92% |
| bzdp.Pansy 2.1 | 25 | 92% |
| mz.Cork 0.1 | 20 | 80% |
| m3thos.Eva02 0.7.1 | 11 | 91% |
| bvh.mini.Fenrir 0.39 | 10 | 100% |
| sample.MyFirstRobot 1.0 | 1 | 100% |

Hadur died in 29 of 140 rounds, at a mean tick of 799. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| bzdp.Pansy 2.1 | 8 | 28% | 32 |
| alpha.RainingFire 1.0 | 7 | 24% | 28 |
| mz.Cork 0.1 | 7 | 24% | 22 |
| bvh.micro.Freya 0.3 | 3 | 10% | 26 |
| m3thos.Eva02 0.7.1 | 2 | 7% | 13 |
| bvh.mini.Fenrir 0.39 | 2 | 7% | 11 |
| dl.BetterWalls 1.0 | 0 | 0% | 5 |
| sample.MyFirstRobot 1.0 | 0 | 0% | 1 |
| squidM.TentalceMeleeNano 1.1 | 0 | 0% | 1 |

Posture (Hadur's M records, 132 rounds): 94230 melee ticks, 32310 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 41 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (132 rounds): longest scan gap while four or more were alive 41 ticks (132 rounds over 8); rounds whose longest gap at any count was over 8: 132; robots dropped as dead without a death event: 0.

Targeting waves (132 rounds): 31820 sent, 28627 reached their opponent, 5487 virtual hits (19.2% of those reached).

## Melee bench: F37

hadur117.Hadur 3.26bb against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 172 over 4 battles (43.0 per battle, most in one battle 56). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.6 | 88.4 | 106 / 140 | 2.04 | 19.5% | 23127 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26bb | 1.0 | 19.5% | 106 |
| germ.TheMind .2 | 2.8 | 10.4% | 4 |
| lmk.ACPFinal 0.1 | 4.5 | 9.2% | 2 |
| com.syncleus.robocode.Dreadnaught 0.1 | 4.8 | 9.5% | 2 |
| EBBU.Sim2 1.02 | 5.0 | 9.4% | 3 |
| agrach.Dalek 1.0 | 5.5 | 9.2% | 9 |
| mb.Beast 0.1 | 7.3 | 8.6% | 3 |
| stelo.UntouchableNano 1.3 | 7.5 | 8.4% | 6 |
| mn.nano.perceptual.Impact 1.3.0 | 7.8 | 8.3% | 1 |
| skm.Ryubot 1.0 | 9.0 | 7.3% | 4 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.8 | 89.8 | 27 / 35 | 5617 |
| 2 | 1 | 69.0 | 91.1 | 27 / 35 | 5591 |
| 3 | 1 | 67.7 | 85.1 | 26 / 35 | 5701 |
| 4 | 1 | 68.9 | 87.6 | 26 / 35 | 6218 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| germ.TheMind .2 | 21 | 100% |
| mb.Beast 0.1 | 18 | 100% |
| agrach.Dalek 1.0 | 18 | 94% |
| com.syncleus.robocode.Dreadnaught 0.1 | 16 | 100% |
| lmk.ACPFinal 0.1 | 13 | 100% |
| EBBU.Sim2 1.02 | 9 | 89% |
| stelo.UntouchableNano 1.3 | 8 | 88% |
| skm.Ryubot 1.0 | 7 | 86% |

Hadur died in 34 of 140 rounds, at a mean tick of 420. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| com.syncleus.robocode.Dreadnaught 0.1 | 10 | 29% | 31 |
| mn.nano.perceptual.Impact 1.3.0 | 10 | 29% | 15 |
| EBBU.Sim2 1.02 | 5 | 15% | 13 |
| germ.TheMind .2 | 3 | 9% | 11 |
| mb.Beast 0.1 | 2 | 6% | 21 |
| agrach.Dalek 1.0 | 1 | 3% | 19 |
| lmk.ACPFinal 0.1 | 1 | 3% | 16 |
| stelo.UntouchableNano 1.3 | 1 | 3% | 6 |
| skm.Ryubot 1.0 | 1 | 3% | 5 |

Posture (Hadur's M records, 133 rounds): 62577 melee ticks, 16097 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 32 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (133 rounds): longest scan gap while four or more were alive 32 ticks (133 rounds over 8); rounds whose longest gap at any count was over 8: 133; robots dropped as dead without a death event: 1.

Targeting waves (133 rounds): 20829 sent, 17712 reached their opponent, 4862 virtual hits (27.5% of those reached).

## Melee bench: F38

hadur117.Hadur 3.26bb against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 121 over 4 battles (30.3 per battle, most in one battle 32). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.2 | 91.4 | 95 / 140 | 1.77 | 19.8% | 20708 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26bb | 1.0 | 19.8% | 95 |
| justin.Mallais 14.0 | 2.0 | 15.7% | 23 |
| bvh.mini.Freya 0.55 | 3.0 | 12.8% | 2 |
| bts.mega.Gnarly 1.4 | 4.3 | 11.5% | 12 |
| cs.Wren 1.0 | 5.3 | 9.8% | 6 |
| kdf.KoulDestroyer 1.0 | 6.0 | 8.4% | 1 |
| davidalves.net.DuelistNanoMelee 1.01 | 6.5 | 8.0% | 0 |
| kawigi.spare.SpareParts 0.7.6nosnd | 8.0 | 6.0% | 0 |
| matt.UnderDark3 2.4.34 | 9.0 | 4.4% | 1 |
| bzdp.BoxCar 2.0 | 10.0 | 3.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.2 | 91.4 | 24 / 35 | 5198 |
| 2 | 1 | 70.0 | 91.4 | 21 / 35 | 5323 |
| 3 | 1 | 71.9 | 95.2 | 28 / 35 | 5584 |
| 4 | 1 | 68.6 | 87.6 | 22 / 35 | 4603 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| justin.Mallais 14.0 | 57 | 86% |
| bts.mega.Gnarly 1.4 | 21 | 71% |
| bvh.mini.Freya 0.55 | 19 | 100% |
| cs.Wren 1.0 | 10 | 80% |
| kdf.KoulDestroyer 1.0 | 5 | 80% |

Hadur died in 45 of 140 rounds, at a mean tick of 722. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| justin.Mallais 14.0 | 14 | 31% | 51 |
| bts.mega.Gnarly 1.4 | 13 | 29% | 36 |
| bvh.mini.Freya 0.55 | 6 | 13% | 22 |
| cs.Wren 1.0 | 5 | 11% | 12 |
| kdf.KoulDestroyer 1.0 | 2 | 4% | 6 |
| kawigi.spare.SpareParts 0.7.6nosnd | 2 | 4% | 5 |
| davidalves.net.DuelistNanoMelee 1.01 | 1 | 2% | 3 |
| bzdp.BoxCar 2.0 | 1 | 2% | 3 |
| matt.UnderDark3 2.4.34 | 1 | 2% | 2 |

Posture (Hadur's M records, 132 rounds): 88143 melee ticks, 30806 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 35 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (132 rounds): longest scan gap while four or more were alive 35 ticks (132 rounds over 8); rounds whose longest gap at any count was over 8: 132; robots dropped as dead without a death event: 0.

Targeting waves (132 rounds): 28526 sent, 25147 reached their opponent, 5131 virtual hits (20.4% of those reached).

## Melee bench: F39

hadur117.Hadur 3.26bb against 8 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 4 other Robocode JVMs running (hadur.bench.MeleeRunner x4), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 142 over 4 battles (35.5 per battle, most in one battle 42). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.3 | 93.8 | 96 / 140 | 1.50 | 23.0% | 23508 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26bb | 1.0 | 23.0% | 96 |
| bvh.fry.Freya 0.82 | 2.0 | 16.5% | 10 |
| az.Ololobot 0.2.4 | 3.0 | 14.6% | 31 |
| winamp32.micro.MicroMacro 1.0 | 4.5 | 9.5% | 2 |
| gimp.GimpBot 0.1 | 5.3 | 8.3% | 0 |
| apollokidd.ApolloKidd 0.9 | 6.0 | 8.3% | 0 |
| stelo.SoRobotNanoMelee 1.2 | 6.8 | 7.4% | 1 |
| whitesquare.robots.SkynetAdvanced 1.1 | 8.3 | 6.4% | 0 |
| dcs.Eater_of_Worlds 1.1.3-A | 8.3 | 6.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.2 | 94.3 | 26 / 35 | 6260 |
| 2 | 1 | 70.4 | 92.5 | 22 / 35 | 5501 |
| 3 | 1 | 71.9 | 95.0 | 25 / 35 | 6095 |
| 4 | 1 | 70.7 | 93.2 | 23 / 35 | 5652 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| bvh.fry.Freya 0.82 | 56 | 86% |
| az.Ololobot 0.2.4 | 51 | 69% |
| stelo.SoRobotNanoMelee 1.2 | 6 | 100% |
| winamp32.micro.MicroMacro 1.0 | 5 | 60% |
| whitesquare.robots.SkynetAdvanced 1.1 | 1 | 100% |
| gimp.GimpBot 0.1 | 1 | 100% |
| apollokidd.ApolloKidd 0.9 | 1 | 100% |
| dcs.Eater_of_Worlds 1.1.3-A | 1 | 100% |

Hadur died in 44 of 140 rounds, at a mean tick of 1177. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| bvh.fry.Freya 0.82 | 22 | 50% | 53 |
| az.Ololobot 0.2.4 | 16 | 36% | 60 |
| winamp32.micro.MicroMacro 1.0 | 3 | 7% | 9 |
| apollokidd.ApolloKidd 0.9 | 2 | 5% | 6 |
| gimp.GimpBot 0.1 | 1 | 2% | 5 |
| stelo.SoRobotNanoMelee 1.2 | 0 | 0% | 4 |
| whitesquare.robots.SkynetAdvanced 1.1 | 0 | 0% | 1 |
| dcs.Eater_of_Worlds 1.1.3-A | 0 | 0% | 1 |

Posture (Hadur's M records, 132 rounds): 102461 melee ticks, 57131 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 34 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (132 rounds): longest scan gap while four or more were alive 34 ticks (132 rounds over 8); rounds whose longest gap at any count was over 8: 132; robots dropped as dead without a death event: 0.

Targeting waves (132 rounds): 29601 sent, 26783 reached their opponent, 4785 virtual hits (17.9% of those reached).

## Melee bench: F40

hadur117.Hadur 3.26bb against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 4 other Robocode JVMs running (hadur.bench.MeleeRunner x4), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 106 over 4 battles (26.5 per battle, most in one battle 28). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.9 | 90.3 | 96 / 140 | 1.87 | 20.4% | 21602 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26bb | 1.0 | 20.4% | 96 |
| kawigi.mini.Coriantumr 1.1 | 2.0 | 15.1% | 21 |
| kano.gamma.KanoGamma 1.8 | 3.5 | 12.1% | 10 |
| mz.AntiGrav 1.0 | 4.0 | 11.1% | 4 |
| Polkwane.SmashMelee 1.0 | 4.8 | 9.9% | 5 |
| alpha.BlackIce 1.0 | 6.3 | 8.9% | 1 |
| stelo.Randomness 1.0 | 6.5 | 8.6% | 3 |
| amk.superstrike.SuperStrike 0.3 | 8.0 | 7.0% | 0 |
| testantiswapgun.AntiSwap 1.0 | 9.0 | 4.2% | 0 |
| sample.Corners 1.0 | 10.0 | 2.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.6 | 85.7 | 22 / 35 | 5349 |
| 2 | 1 | 70.0 | 89.8 | 21 / 35 | 4947 |
| 3 | 1 | 71.6 | 91.1 | 25 / 35 | 5656 |
| 4 | 1 | 72.4 | 94.6 | 28 / 35 | 5650 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kawigi.mini.Coriantumr 1.1 | 46 | 87% |
| kano.gamma.KanoGamma 1.8 | 25 | 80% |
| mz.AntiGrav 1.0 | 19 | 95% |
| Polkwane.SmashMelee 1.0 | 10 | 100% |
| stelo.Randomness 1.0 | 5 | 80% |
| alpha.BlackIce 1.0 | 3 | 100% |
| amk.superstrike.SuperStrike 0.3 | 1 | 100% |

Hadur died in 44 of 140 rounds, at a mean tick of 792. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kawigi.mini.Coriantumr 1.1 | 20 | 45% | 47 |
| kano.gamma.KanoGamma 1.8 | 10 | 23% | 34 |
| mz.AntiGrav 1.0 | 3 | 7% | 16 |
| Polkwane.SmashMelee 1.0 | 3 | 7% | 13 |
| stelo.Randomness 1.0 | 3 | 7% | 12 |
| alpha.BlackIce 1.0 | 3 | 7% | 7 |
| amk.superstrike.SuperStrike 0.3 | 2 | 5% | 6 |
| sample.Corners 1.0 | 0 | 0% | 3 |
| testantiswapgun.AntiSwap 1.0 | 0 | 0% | 2 |

Posture (Hadur's M records, 132 rounds): 96258 melee ticks, 29501 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 72 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (132 rounds): longest scan gap while four or more were alive 72 ticks (132 rounds over 8); rounds whose longest gap at any count was over 8: 132; robots dropped as dead without a death event: 0.

Targeting waves (132 rounds): 31415 sent, 28029 reached their opponent, 5413 virtual hits (19.3% of those reached).

## Melee bench: F41

hadur117.Hadur 3.26bb against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 4 other Robocode JVMs running (hadur.bench.MeleeRunner x4), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 122 over 4 battles (30.5 per battle, most in one battle 32). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.4 | 91.1 | 93 / 140 | 1.80 | 19.8% | 19839 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26bb | 1.0 | 19.8% | 93 |
| eem.EvBotNG v12.8 | 2.0 | 15.1% | 27 |
| ary.Swarm 1.1 | 3.5 | 12.5% | 6 |
| lessonz.robocode.Oz 0.5.0 | 3.5 | 12.4% | 8 |
| simonton.nano.MeleeSeed 1.8 | 5.0 | 11.4% | 5 |
| shrub.Silver v048 | 6.0 | 8.7% | 1 |
| zyx.nano.Ant 1.1 | 7.0 | 7.3% | 0 |
| jsal.Jsalbot 1.0 | 8.5 | 5.2% | 0 |
| stelo.Mirror 1.1 | 8.5 | 5.3% | 1 |
| acogdev.alpha 0.2 | 10.0 | 2.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.7 | 92.1 | 25 / 35 | 5089 |
| 2 | 1 | 69.8 | 89.8 | 24 / 35 | 4630 |
| 3 | 1 | 71.0 | 94.0 | 24 / 35 | 4900 |
| 4 | 1 | 69.9 | 88.6 | 20 / 35 | 5220 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.EvBotNG v12.8 | 57 | 77% |
| lessonz.robocode.Oz 0.5.0 | 19 | 89% |
| ary.Swarm 1.1 | 18 | 89% |
| simonton.nano.MeleeSeed 1.8 | 12 | 100% |
| shrub.Silver v048 | 2 | 100% |
| jsal.Jsalbot 1.0 | 1 | 100% |
| stelo.Mirror 1.1 | 1 | 0% |
| zyx.nano.Ant 1.1 | 1 | 100% |

Hadur died in 48 of 140 rounds, at a mean tick of 992. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.EvBotNG v12.8 | 20 | 42% | 62 |
| ary.Swarm 1.1 | 12 | 25% | 24 |
| lessonz.robocode.Oz 0.5.0 | 8 | 17% | 24 |
| simonton.nano.MeleeSeed 1.8 | 5 | 10% | 17 |
| shrub.Silver v048 | 2 | 4% | 8 |
| stelo.Mirror 1.1 | 1 | 2% | 3 |
| jsal.Jsalbot 1.0 | 0 | 0% | 2 |

Posture (Hadur's M records, 134 rounds): 99892 melee ticks, 59641 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 40 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (134 rounds): longest scan gap while four or more were alive 40 ticks (134 rounds over 8); rounds whose longest gap at any count was over 8: 134; robots dropped as dead without a death event: 0.

Targeting waves (134 rounds): 32343 sent, 29044 reached their opponent, 4253 virtual hits (14.6% of those reached).

## Melee bench: F42

hadur117.Hadur 3.26bb against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 118 over 4 battles (29.5 per battle, most in one battle 33). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.4 | 94.4 | 111 / 140 | 1.51 | 21.7% | 25622 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26bb | 1.0 | 21.7% | 111 |
| wompi.Wallaby 5.1 | 2.3 | 14.7% | 13 |
| maribo.mini.MiniQuester 0.1 | 3.3 | 13.3% | 7 |
| ara.Shera 0.88 | 3.5 | 12.9% | 9 |
| amz.NanoClone 1.41 | 5.0 | 8.5% | 0 |
| maribo.IotaCT 1.1 | 7.0 | 6.7% | 0 |
| dsw.StaticD 1.0 | 7.3 | 6.4% | 0 |
| stelo.MirrorMicro 1.0 | 7.5 | 6.2% | 0 |
| mme.NikeEnhanced 2.0 | 8.5 | 5.4% | 0 |
| de.simpleworks.robocode.bots.swiBot 1.1 | 9.8 | 4.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.0 | 96.8 | 31 / 35 | 6414 |
| 2 | 1 | 72.5 | 93.7 | 28 / 35 | 6646 |
| 3 | 1 | 71.9 | 92.7 | 25 / 35 | 6460 |
| 4 | 1 | 72.0 | 94.3 | 27 / 35 | 6102 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| wompi.Wallaby 5.1 | 55 | 100% |
| maribo.mini.MiniQuester 0.1 | 36 | 97% |
| ara.Shera 0.88 | 23 | 83% |
| dsw.StaticD 1.0 | 2 | 100% |

Hadur died in 31 of 140 rounds, at a mean tick of 911. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| ara.Shera 0.88 | 13 | 42% | 35 |
| wompi.Wallaby 5.1 | 11 | 35% | 67 |
| maribo.mini.MiniQuester 0.1 | 6 | 19% | 33 |
| amz.NanoClone 1.41 | 1 | 3% | 1 |
| dsw.StaticD 1.0 | 0 | 0% | 2 |
| stelo.MirrorMicro 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 133 rounds): 107013 melee ticks, 35425 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 30 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (133 rounds): longest scan gap while four or more were alive 30 ticks (133 rounds over 8); rounds whose longest gap at any count was over 8: 133; robots dropped as dead without a death event: 0.

Targeting waves (133 rounds): 32612 sent, 29436 reached their opponent, 5498 virtual hits (18.7% of those reached).

## Melee bench: F43

hadur117.Hadur 3.26bb against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 4 other Robocode JVMs running (hadur.bench.MeleeRunner x4), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 100 over 4 battles (25.0 per battle, most in one battle 34). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.2 | 84.4 | 40 / 140 | 2.41 | 17.4% | 18612 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| jk.melee.Neuromancer 7.12 | 1.0 | 19.7% | 78 |
| hadur117.Hadur 3.26bb | 2.0 | 17.4% | 40 |
| brainfade.melee.Dusk 0.44 | 3.5 | 12.7% | 17 |
| dummy.micro.Sparrow 2.5 | 4.0 | 11.5% | 3 |
| wcsv.melee.EngineerMelee 0.1 | 4.5 | 10.8% | 1 |
| Krabb.akim2.Akim2 1.1b | 6.3 | 9.0% | 0 |
| jab.DiamondStealer 5 | 7.3 | 7.8% | 1 |
| mz.NanoGod 2.02 | 7.5 | 7.4% | 0 |
| cvt.Firsty 1.0 | 9.0 | 3.5% | 0 |
| sample.SittingDuck 1.0 | 10.0 | 0.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 67.6 | 81.6 | 10 / 35 | 4483 |
| 2 | 2 | 68.4 | 84.1 | 10 / 35 | 4861 |
| 3 | 2 | 68.4 | 86.0 | 9 / 35 | 4663 |
| 4 | 2 | 68.3 | 85.7 | 11 / 35 | 4605 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| jk.melee.Neuromancer 7.12 | 63 | 33% |
| brainfade.melee.Dusk 0.44 | 15 | 73% |
| dummy.micro.Sparrow 2.5 | 4 | 75% |
| wcsv.melee.EngineerMelee 0.1 | 2 | 100% |
| mz.NanoGod 2.02 | 2 | 100% |
| Krabb.akim2.Akim2 1.1b | 1 | 100% |
| jab.DiamondStealer 5 | 1 | 0% |

Hadur died in 100 of 140 rounds, at a mean tick of 1350. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| jk.melee.Neuromancer 7.12 | 55 | 55% | 76 |
| brainfade.melee.Dusk 0.44 | 19 | 19% | 31 |
| dummy.micro.Sparrow 2.5 | 7 | 7% | 11 |
| wcsv.melee.EngineerMelee 0.1 | 6 | 6% | 7 |
| mz.NanoGod 2.02 | 5 | 5% | 5 |
| jab.DiamondStealer 5 | 5 | 5% | 5 |
| Krabb.akim2.Akim2 1.1b | 2 | 2% | 3 |
| cvt.Firsty 1.0 | 1 | 1% | 1 |

Posture (Hadur's M records, 134 rounds): 103130 melee ticks, 101681 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 38 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (134 rounds): longest scan gap while four or more were alive 38 ticks (134 rounds over 8); rounds whose longest gap at any count was over 8: 134; robots dropped as dead without a death event: 0.

Targeting waves (134 rounds): 31916 sent, 28556 reached their opponent, 4567 virtual hits (16.0% of those reached).

## Melee bench: F44

hadur117.Hadur 3.26bb against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 111 over 4 battles (27.8 per battle, most in one battle 30). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.9 | 93.2 | 105 / 140 | 1.61 | 21.3% | 24112 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26bb | 1.0 | 21.3% | 105 |
| stelo.Liblix 0.3.1 | 2.3 | 15.3% | 21 |
| tzu.TheArtOfWar 1.2 | 2.8 | 14.4% | 11 |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 4.5 | 9.0% | 1 |
| jwirde.Gort 2.0 | 5.0 | 8.9% | 1 |
| disan.Chair 2.2.0 | 6.3 | 8.1% | 0 |
| wompi.Quokka 1.6 | 7.0 | 7.1% | 0 |
| stf.PanzerGeneral 0.1 | 7.3 | 7.1% | 1 |
| sample.Crazy 1.0 | 9.3 | 4.6% | 0 |
| amk.jointstrike.JointStrike 0.2 | 9.8 | 4.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.0 | 95.9 | 28 / 35 | 6233 |
| 2 | 1 | 71.7 | 92.4 | 26 / 35 | 5838 |
| 3 | 1 | 71.0 | 90.8 | 24 / 35 | 5815 |
| 4 | 1 | 72.1 | 93.7 | 27 / 35 | 6226 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| stelo.Liblix 0.3.1 | 55 | 85% |
| tzu.TheArtOfWar 1.2 | 42 | 90% |
| jwirde.Gort 2.0 | 7 | 86% |
| disan.Chair 2.2.0 | 7 | 100% |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 4 | 75% |
| stf.PanzerGeneral 0.1 | 2 | 100% |
| sample.Crazy 1.0 | 1 | 100% |
| amk.jointstrike.JointStrike 0.2 | 1 | 100% |

Hadur died in 36 of 140 rounds, at a mean tick of 862. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| stelo.Liblix 0.3.1 | 18 | 50% | 69 |
| tzu.TheArtOfWar 1.2 | 10 | 28% | 45 |
| jwirde.Gort 2.0 | 3 | 8% | 11 |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 2 | 6% | 2 |
| stf.PanzerGeneral 0.1 | 1 | 3% | 5 |
| amk.jointstrike.JointStrike 0.2 | 1 | 3% | 3 |
| wompi.Quokka 1.6 | 1 | 3% | 2 |
| disan.Chair 2.2.0 | 0 | 0% | 2 |
| sample.Crazy 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 133 rounds): 101014 melee ticks, 32578 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 37 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (133 rounds): longest scan gap while four or more were alive 37 ticks (133 rounds over 8); rounds whose longest gap at any count was over 8: 133; robots dropped as dead without a death event: 0.

Targeting waves (133 rounds): 33691 sent, 30476 reached their opponent, 5984 virtual hits (19.6% of those reached).

## Melee bench: F45

hadur117.Hadur 3.26bb against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 4 other Robocode JVMs running (hadur.bench.MeleeRunner x4), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 138 over 4 battles (34.5 per battle, most in one battle 42). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.5 | 88.9 | 81 / 140 | 2.00 | 20.5% | 24139 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26bb | 1.0 | 20.5% | 81 |
| jje.BagPuss 1.2 | 2.5 | 11.8% | 7 |
| eem.IWillFireNoBullet v2.8 | 3.5 | 11.2% | 40 |
| myl.nano.Graviton 1.10 | 3.8 | 11.3% | 6 |
| sul.Lunar 1.1 | 4.5 | 10.2% | 4 |
| hvilela.HVilela 0.9 | 6.3 | 9.2% | 0 |
| fm.claire 1.7 | 7.0 | 8.3% | 1 |
| pez.mini.ChironexFleckeri 0.5 | 7.5 | 8.1% | 0 |
| wit.Deep7 2.0 | 9.0 | 5.3% | 1 |
| abud.ThirdRobo 1.0 | 10.0 | 4.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.1 | 88.3 | 17 / 35 | 6101 |
| 2 | 1 | 71.7 | 93.0 | 24 / 35 | 6218 |
| 3 | 1 | 70.3 | 86.7 | 20 / 35 | 6211 |
| 4 | 1 | 69.7 | 87.6 | 20 / 35 | 5609 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.IWillFireNoBullet v2.8 | 44 | 66% |
| jje.BagPuss 1.2 | 19 | 84% |
| sul.Lunar 1.1 | 17 | 82% |
| myl.nano.Graviton 1.10 | 13 | 62% |
| pez.mini.ChironexFleckeri 0.5 | 9 | 100% |
| hvilela.HVilela 0.9 | 2 | 100% |
| wit.Deep7 2.0 | 1 | 100% |
| fm.claire 1.7 | 1 | 100% |
| abud.ThirdRobo 1.0 | 1 | 100% |

Hadur died in 60 of 140 rounds, at a mean tick of 1434. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.IWillFireNoBullet v2.8 | 17 | 28% | 0 |
| jje.BagPuss 1.2 | 15 | 25% | 47 |
| sul.Lunar 1.1 | 6 | 10% | 27 |
| myl.nano.Graviton 1.10 | 6 | 10% | 19 |
| hvilela.HVilela 0.9 | 6 | 10% | 14 |
| fm.claire 1.7 | 4 | 7% | 9 |
| pez.mini.ChironexFleckeri 0.5 | 3 | 5% | 11 |
| wit.Deep7 2.0 | 3 | 5% | 9 |
| abud.ThirdRobo 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 135 rounds): 123703 melee ticks, 66514 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 48 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (135 rounds): longest scan gap while four or more were alive 48 ticks (135 rounds over 8); rounds whose longest gap at any count was over 8: 135; robots dropped as dead without a death event: 0.

Targeting waves (135 rounds): 38065 sent, 34833 reached their opponent, 4844 virtual hits (13.9% of those reached).

## Melee bench: F46

hadur117.Hadur 3.26bb against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 109 over 4 battles (27.3 per battle, most in one battle 31). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.8 | 84.1 | 50 / 140 | 2.43 | 17.0% | 17796 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26bb | 1.8 | 17.0% | 50 |
| rsalesc.melee.Medina 0.4.5 | 1.8 | 16.7% | 50 |
| kc.mini.Mirage 0.2 | 2.5 | 16.6% | 32 |
| mz.MicroSheep 1.0 | 4.0 | 10.6% | 1 |
| cx.Princess 1.0 | 5.3 | 9.4% | 7 |
| sadoner.killer 0.2 | 5.8 | 8.7% | 0 |
| arthord.NanoSatanMelee Beta | 7.5 | 7.0% | 0 |
| jeremyreeder.collective.Prophet 5 | 8.3 | 5.7% | 0 |
| kurios.DOSexe .9a | 8.3 | 5.4% | 0 |
| mbro.Detektor3 0.1.1 | 10.0 | 2.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 66.9 | 83.2 | 12 / 35 | 4556 |
| 2 | 3 | 66.1 | 81.3 | 11 / 35 | 4270 |
| 3 | 2 | 66.3 | 84.4 | 13 / 35 | 4110 |
| 4 | 1 | 67.9 | 87.6 | 14 / 35 | 4860 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kc.mini.Mirage 0.2 | 43 | 72% |
| rsalesc.melee.Medina 0.4.5 | 27 | 37% |
| mz.MicroSheep 1.0 | 6 | 100% |
| cx.Princess 1.0 | 4 | 50% |
| arthord.NanoSatanMelee Beta | 1 | 100% |

Hadur died in 90 of 140 rounds, at a mean tick of 1072. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rsalesc.melee.Medina 0.4.5 | 33 | 37% | 45 |
| kc.mini.Mirage 0.2 | 32 | 36% | 59 |
| arthord.NanoSatanMelee Beta | 7 | 8% | 8 |
| mz.MicroSheep 1.0 | 5 | 6% | 9 |
| sadoner.killer 0.2 | 5 | 6% | 8 |
| cx.Princess 1.0 | 5 | 6% | 7 |
| kurios.DOSexe .9a | 3 | 3% | 4 |

Posture (Hadur's M records, 134 rounds): 102922 melee ticks, 49929 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 54 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (134 rounds): longest scan gap while four or more were alive 54 ticks (134 rounds over 8); rounds whose longest gap at any count was over 8: 134; robots dropped as dead without a death event: 0.

Targeting waves (134 rounds): 29177 sent, 25837 reached their opponent, 3678 virtual hits (14.2% of those reached).

