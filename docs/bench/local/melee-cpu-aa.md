# Bench suite: melee-census-317.txt

## Melee bench: F01

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 132 over 4 battles (33.0 per battle, most in one battle 38). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.4 | 90.2 | 77 / 140 | 1.89 | 19.6% | 23450 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.3 | 19.6% | 77 |
| voidious.Diamond 1.8.28 | 1.8 | 18.6% | 52 |
| sgp.JollyNinja 3.53 | 3.5 | 11.3% | 6 |
| simonton.nano.WeekendObsession_Melee 1.0 | 4.3 | 10.7% | 1 |
| mz.MicroGodMelee 1 | 4.5 | 10.3% | 2 |
| lorneswork.Predator 1.0 | 5.8 | 10.1% | 1 |
| adt.Ar2 1.0 | 7.0 | 7.4% | 1 |
| kawigi.sbf.FloodSonnet 0.9 | 8.3 | 4.8% | 0 |
| skm.butterfly 1.0 | 8.8 | 4.3% | 0 |
| mym.EdgeStalker 1.0 | 10.0 | 2.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.1 | 88.6 | 19 / 35 | 5938 |
| 2 | 2 | 70.3 | 89.2 | 20 / 35 | 5650 |
| 3 | 1 | 69.7 | 90.2 | 19 / 35 | 5414 |
| 4 | 1 | 71.3 | 92.7 | 19 / 35 | 6448 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| voidious.Diamond 1.8.28 | 82 | 61% |
| sgp.JollyNinja 3.53 | 17 | 82% |
| mz.MicroGodMelee 1 | 8 | 100% |
| simonton.nano.WeekendObsession_Melee 1.0 | 2 | 50% |
| lorneswork.Predator 1.0 | 2 | 100% |
| kawigi.sbf.FloodSonnet 0.9 | 1 | 100% |
| adt.Ar2 1.0 | 1 | 100% |

Hadur died in 63 of 140 rounds, at a mean tick of 1246. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| voidious.Diamond 1.8.28 | 38 | 60% | 93 |
| sgp.JollyNinja 3.53 | 8 | 13% | 14 |
| lorneswork.Predator 1.0 | 6 | 10% | 8 |
| simonton.nano.WeekendObsession_Melee 1.0 | 6 | 10% | 7 |
| mz.MicroGodMelee 1 | 3 | 5% | 12 |
| adt.Ar2 1.0 | 1 | 2% | 2 |
| mym.EdgeStalker 1.0 | 1 | 2% | 1 |
| kawigi.sbf.FloodSonnet 0.9 | 0 | 0% | 1 |
| skm.butterfly 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 132 rounds): 94579 melee ticks, 147722 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 111 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (132 rounds): longest scan gap while four or more were alive 111 ticks (132 rounds over 8); rounds whose longest gap at any count was over 8: 132; robots dropped as dead without a death event: 0.

Targeting waves (132 rounds): 28934 sent, 25663 reached their opponent, 5020 virtual hits (19.6% of those reached).

## Melee bench: F02

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 204 over 4 battles (51.0 per battle, most in one battle 58). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.7 | 88.5 | 82 / 140 | 2.04 | 19.6% | 21540 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 19.6% | 82 |
| pulsar.PulsarMax 0.8.9 | 2.0 | 14.6% | 23 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 3.0 | 13.0% | 17 |
| lrem.micro.SpikeSoldier 0.4 | 4.3 | 10.9% | 0 |
| com.cohesiva.robocode.ManOwaR 1.0 | 5.3 | 9.6% | 8 |
| fnc.bandit.Bandit 5.2.0 | 6.3 | 8.3% | 0 |
| Noran.BitchingElk 0.054 | 7.0 | 8.2% | 4 |
| sch.Simone 0.3d | 7.3 | 7.8% | 6 |
| stelo.PatternRobot 1.0 | 9.0 | 4.6% | 0 |
| fullsail.SweetTea 1.1 | 10.0 | 3.5% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.4 | 92.7 | 25 / 35 | 5691 |
| 2 | 1 | 71.5 | 90.8 | 23 / 35 | 5980 |
| 3 | 1 | 67.0 | 84.4 | 14 / 35 | 4540 |
| 4 | 1 | 68.8 | 86.0 | 20 / 35 | 5329 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| pulsar.PulsarMax 0.8.9 | 32 | 69% |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 28 | 79% |
| com.cohesiva.robocode.ManOwaR 1.0 | 13 | 85% |
| lrem.micro.SpikeSoldier 0.4 | 9 | 100% |
| Noran.BitchingElk 0.054 | 8 | 75% |
| sch.Simone 0.3d | 6 | 100% |
| fnc.bandit.Bandit 5.2.0 | 4 | 100% |
| stelo.PatternRobot 1.0 | 2 | 100% |

Hadur died in 58 of 140 rounds, at a mean tick of 966. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pulsar.PulsarMax 0.8.9 | 23 | 40% | 47 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 12 | 21% | 33 |
| Noran.BitchingElk 0.054 | 7 | 12% | 17 |
| com.cohesiva.robocode.ManOwaR 1.0 | 7 | 12% | 16 |
| lrem.micro.SpikeSoldier 0.4 | 4 | 7% | 7 |
| sch.Simone 0.3d | 3 | 5% | 10 |
| fnc.bandit.Bandit 5.2.0 | 1 | 2% | 7 |
| fullsail.SweetTea 1.1 | 1 | 2% | 2 |
| stelo.PatternRobot 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 134 rounds): 111511 melee ticks, 34790 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 64 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (134 rounds): longest scan gap while four or more were alive 64 ticks (134 rounds over 8); rounds whose longest gap at any count was over 8: 134; robots dropped as dead without a death event: 0.

Targeting waves (134 rounds): 38108 sent, 34815 reached their opponent, 5492 virtual hits (15.8% of those reached).

## Melee bench: F03

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 152 over 4 battles (38.0 per battle, most in one battle 43). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.5 | 95.5 | 126 / 140 | 1.41 | 22.0% | 27690 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 22.0% | 126 |
| radnor.DoctorBob 1.42 | 2.0 | 13.6% | 4 |
| vuen.Cake 2.51 | 3.5 | 12.4% | 6 |
| kawigi.nano.Lib 1.0 | 3.5 | 12.0% | 3 |
| urdos.URDOS 1.3 | 5.3 | 9.5% | 0 |
| adt.Ar1 2.1 | 5.8 | 7.8% | 0 |
| ghent.ArthurPanzergon 1.0.0 | 7.3 | 6.5% | 0 |
| oa.weak.FlyMk1 0.1 | 8.0 | 6.4% | 1 |
| de.simpleworks.robocode.bots.swiBot 1.0 | 9.3 | 5.0% | 0 |
| bwbaugh.nano.Tirunculus 0.0.0a | 9.5 | 4.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.4 | 95.6 | 30 / 35 | 6963 |
| 2 | 1 | 71.9 | 92.7 | 31 / 35 | 6978 |
| 3 | 1 | 73.0 | 97.5 | 33 / 35 | 6782 |
| 4 | 1 | 72.8 | 96.2 | 32 / 35 | 6967 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| vuen.Cake 2.51 | 52 | 92% |
| radnor.DoctorBob 1.42 | 46 | 100% |
| kawigi.nano.Lib 1.0 | 21 | 100% |
| urdos.URDOS 1.3 | 5 | 100% |
| oa.weak.FlyMk1 0.1 | 3 | 100% |
| adt.Ar1 2.1 | 2 | 100% |
| de.simpleworks.robocode.bots.swiBot 1.0 | 1 | 100% |

Hadur died in 14 of 140 rounds, at a mean tick of 562. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| vuen.Cake 2.51 | 5 | 36% | 55 |
| radnor.DoctorBob 1.42 | 2 | 14% | 38 |
| kawigi.nano.Lib 1.0 | 2 | 14% | 20 |
| bwbaugh.nano.Tirunculus 0.0.0a | 2 | 14% | 2 |
| urdos.URDOS 1.3 | 1 | 7% | 8 |
| oa.weak.FlyMk1 0.1 | 1 | 7% | 6 |
| ghent.ArthurPanzergon 1.0.0 | 1 | 7% | 3 |
| de.simpleworks.robocode.bots.swiBot 1.0 | 0 | 0% | 3 |
| adt.Ar1 2.1 | 0 | 0% | 2 |

Posture (Hadur's M records, 132 rounds): 82653 melee ticks, 30061 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 25 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (132 rounds): longest scan gap while four or more were alive 25 ticks (132 rounds over 8); rounds whose longest gap at any count was over 8: 132; robots dropped as dead without a death event: 0.

Targeting waves (132 rounds): 24413 sent, 21264 reached their opponent, 5228 virtual hits (24.6% of those reached).

## Melee bench: F04

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 4 other Robocode JVMs running (hadur.bench.MeleeRunner x4), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 95 over 4 battles (23.8 per battle, most in one battle 32). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.5 | 87.6 | 37 / 140 | 2.11 | 18.5% | 23795 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 22.0% | 96 |
| hadur117.Hadur 3.26aa | 2.0 | 18.5% | 37 |
| apc.LeeroyJenkins2 1.0 | 3.0 | 13.9% | 6 |
| TNT.TNT 0.99.1 | 4.0 | 10.8% | 1 |
| josago.Jorgito 0.16 | 5.0 | 8.8% | 0 |
| css.Delitioner 0.11 | 6.0 | 7.1% | 0 |
| tj.zombie1n 1.0.1 | 7.3 | 6.1% | 0 |
| rampancy.Durandal 2.1d | 7.8 | 5.4% | 0 |
| spin.Bugstard 0.012b | 9.3 | 3.7% | 0 |
| sp.Nanos.Ember 1.1 | 9.8 | 3.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 69.7 | 87.9 | 11 / 35 | 5855 |
| 2 | 2 | 69.4 | 86.0 | 10 / 35 | 5953 |
| 3 | 2 | 69.5 | 88.9 | 6 / 35 | 6018 |
| 4 | 2 | 69.6 | 87.6 | 10 / 35 | 5969 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 93 | 23% |
| apc.LeeroyJenkins2 1.0 | 11 | 73% |
| TNT.TNT 0.99.1 | 6 | 100% |
| josago.Jorgito 0.16 | 2 | 100% |

Hadur died in 103 of 140 rounds, at a mean tick of 2004. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 83 | 81% | 106 |
| apc.LeeroyJenkins2 1.0 | 13 | 13% | 20 |
| TNT.TNT 0.99.1 | 4 | 4% | 8 |
| josago.Jorgito 0.16 | 3 | 3% | 5 |
| css.Delitioner 0.11 | 0 | 0% | 1 |

Posture (Hadur's M records, 132 rounds): 126013 melee ticks, 171654 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 70 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (132 rounds): longest scan gap while four or more were alive 70 ticks (132 rounds over 8); rounds whose longest gap at any count was over 8: 132; robots dropped as dead without a death event: 0.

Targeting waves (132 rounds): 37524 sent, 34354 reached their opponent, 5028 virtual hits (14.6% of those reached).

## Melee bench: F05

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 7 other Robocode JVMs running (hadur.bench.MeleeRunner x7), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 94 over 4 battles (23.5 per battle, most in one battle 30). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 65.7 | 79.9 | 41 / 140 | 2.81 | 16.1% | 17471 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| justin.DemonicRage 3.4 | 1.3 | 17.6% | 38 |
| cb.fire.Firestarter 2.0f | 2.0 | 17.2% | 56 |
| hadur117.Hadur 3.26aa | 2.8 | 16.1% | 41 |
| wompi.Numbat 2.1 | 4.0 | 12.1% | 4 |
| axeBots.HataMoto 3.09 | 5.3 | 8.7% | 2 |
| ms.Ares 0.19 | 5.8 | 8.9% | 0 |
| supersample.SuperBoxBot 1.0 | 7.3 | 5.8% | 0 |
| davidalves.net.DuelistMicroMelee 1.4 | 7.8 | 5.4% | 0 |
| Queens_teamrobot.UltraRazor 1.0 | 9.0 | 4.3% | 0 |
| GarmBox.Oranges 1.0 | 10.0 | 3.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 3 | 65.7 | 79.0 | 12 / 35 | 4548 |
| 2 | 2 | 66.6 | 83.8 | 11 / 35 | 4331 |
| 3 | 3 | 66.3 | 81.3 | 9 / 35 | 4589 |
| 4 | 3 | 64.1 | 75.6 | 9 / 35 | 4003 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| justin.DemonicRage 3.4 | 30 | 73% |
| cb.fire.Firestarter 2.0f | 20 | 40% |
| wompi.Numbat 2.1 | 9 | 100% |
| supersample.SuperBoxBot 1.0 | 1 | 100% |
| ms.Ares 0.19 | 1 | 100% |

Hadur died in 100 of 140 rounds, at a mean tick of 978. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| justin.DemonicRage 3.4 | 35 | 35% | 54 |
| cb.fire.Firestarter 2.0f | 35 | 35% | 45 |
| wompi.Numbat 2.1 | 13 | 13% | 21 |
| axeBots.HataMoto 3.09 | 8 | 8% | 9 |
| ms.Ares 0.19 | 4 | 4% | 6 |
| supersample.SuperBoxBot 1.0 | 2 | 2% | 3 |
| Queens_teamrobot.UltraRazor 1.0 | 1 | 1% | 1 |
| GarmBox.Oranges 1.0 | 1 | 1% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 134 rounds): 103004 melee ticks, 41724 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 40 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (134 rounds): longest scan gap while four or more were alive 40 ticks (134 rounds over 8); rounds whose longest gap at any count was over 8: 134; robots dropped as dead without a death event: 0.

Targeting waves (134 rounds): 30731 sent, 27357 reached their opponent, 4369 virtual hits (16.0% of those reached).

## Melee bench: F06

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 4 other Robocode JVMs running (hadur.bench.MeleeRunner x4), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 106 over 4 battles (26.5 per battle, most in one battle 27). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.2 | 94.3 | 112 / 140 | 1.51 | 21.4% | 23871 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 21.4% | 112 |
| jekl.StoneGhost 0.7 | 2.3 | 14.2% | 8 |
| origin.SleepSiphon 1.7b | 2.8 | 13.4% | 13 |
| pe.minimelee.SandboxMiniMelee 1.1 | 4.0 | 11.3% | 3 |
| mld.Wisdom 1.0 | 5.0 | 10.5% | 1 |
| gg.Wolverine 2.0 | 6.3 | 8.0% | 2 |
| ers.nano.hawk.HawkLA 3.0m | 6.8 | 7.0% | 1 |
| DBall.NUKE 0.1 | 8.3 | 5.7% | 0 |
| spinnercat.Omen 1.0 | 8.8 | 5.7% | 0 |
| sample.Fire 1.0 | 10.0 | 2.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.6 | 95.6 | 29 / 35 | 6099 |
| 2 | 1 | 72.1 | 94.0 | 27 / 35 | 6223 |
| 3 | 1 | 72.3 | 94.9 | 28 / 35 | 5923 |
| 4 | 1 | 71.6 | 92.7 | 28 / 35 | 5626 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| jekl.StoneGhost 0.7 | 42 | 93% |
| origin.SleepSiphon 1.7b | 37 | 92% |
| pe.minimelee.SandboxMiniMelee 1.1 | 26 | 92% |
| gg.Wolverine 2.0 | 9 | 89% |
| ers.nano.hawk.HawkLA 3.0m | 3 | 100% |
| mld.Wisdom 1.0 | 3 | 100% |
| DBall.NUKE 0.1 | 1 | 100% |

Hadur died in 28 of 140 rounds, at a mean tick of 825. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| origin.SleepSiphon 1.7b | 8 | 29% | 44 |
| jekl.StoneGhost 0.7 | 8 | 29% | 33 |
| pe.minimelee.SandboxMiniMelee 1.1 | 5 | 18% | 32 |
| mld.Wisdom 1.0 | 3 | 11% | 7 |
| gg.Wolverine 2.0 | 2 | 7% | 9 |
| ers.nano.hawk.HawkLA 3.0m | 1 | 4% | 9 |
| DBall.NUKE 0.1 | 1 | 4% | 3 |
| spinnercat.Omen 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 133 rounds): 96632 melee ticks, 35517 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 31 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (133 rounds): longest scan gap while four or more were alive 31 ticks (133 rounds over 8); rounds whose longest gap at any count was over 8: 133; robots dropped as dead without a death event: 0.

Targeting waves (133 rounds): 29416 sent, 26228 reached their opponent, 5479 virtual hits (20.9% of those reached).

## Melee bench: F07

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 92 over 4 battles (23.0 per battle, most in one battle 27). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.8 | 96.0 | 103 / 140 | 1.36 | 22.1% | 27666 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 22.1% | 103 |
| rsalesc.melee.Monk 0.3.6c | 2.5 | 16.2% | 16 |
| rtk.Tachikoma 1.0 | 2.5 | 15.7% | 14 |
| oog.melee.CapuletDroid 1.1 | 4.0 | 11.4% | 3 |
| franzor.Lizt 1.3.1 | 5.0 | 10.3% | 4 |
| lrem.micro.MoggFanatic 0.2 | 6.0 | 8.5% | 0 |
| exauge.GateKeeper 1.1.121g | 7.0 | 7.7% | 0 |
| skm.PateranBotlock2 1.0 | 8.0 | 4.3% | 0 |
| sample.Target 1.0 | 9.3 | 2.2% | 0 |
| drd.Dreadknoght 0.9 | 9.8 | 1.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.1 | 96.2 | 29 / 35 | 6903 |
| 2 | 1 | 73.6 | 95.6 | 24 / 35 | 6971 |
| 3 | 1 | 74.2 | 96.5 | 26 / 35 | 7157 |
| 4 | 1 | 73.4 | 95.6 | 24 / 35 | 6635 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rtk.Tachikoma 1.0 | 55 | 82% |
| rsalesc.melee.Monk 0.3.6c | 39 | 69% |
| oog.melee.CapuletDroid 1.1 | 21 | 90% |
| franzor.Lizt 1.3.1 | 13 | 85% |

Hadur died in 37 of 140 rounds, at a mean tick of 1376. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rtk.Tachikoma 1.0 | 18 | 49% | 64 |
| rsalesc.melee.Monk 0.3.6c | 13 | 35% | 44 |
| oog.melee.CapuletDroid 1.1 | 3 | 8% | 26 |
| franzor.Lizt 1.3.1 | 2 | 5% | 2 |
| skm.PateranBotlock2 1.0 | 1 | 3% | 2 |
| lrem.micro.MoggFanatic 0.2 | 0 | 0% | 1 |
| exauge.GateKeeper 1.1.121g | 0 | 0% | 1 |

Posture (Hadur's M records, 132 rounds): 117558 melee ticks, 89359 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 27 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (132 rounds): longest scan gap while four or more were alive 27 ticks (132 rounds over 8); rounds whose longest gap at any count was over 8: 132; robots dropped as dead without a death event: 0.

Targeting waves (132 rounds): 34329 sent, 31130 reached their opponent, 5802 virtual hits (18.6% of those reached).

## Melee bench: F08

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 162 over 4 battles (40.5 per battle, most in one battle 42). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.1 | 93.3 | 97 / 140 | 1.60 | 20.2% | 20285 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 20.2% | 97 |
| shrub.Vapour v159 | 2.5 | 13.1% | 15 |
| Krabb.sliNk.Garm 0.9u | 3.3 | 11.6% | 7 |
| tm.Yuugao 1.0 | 3.3 | 12.1% | 12 |
| com.spp.robocode.MostlyHarmless 010 | 5.3 | 9.9% | 4 |
| m3thos.Eva00 1.1 | 5.8 | 8.5% | 0 |
| jwst.DAD.DarkAndDarker 1.1 | 7.3 | 7.5% | 5 |
| qualidafial.MajorDick 1.0.1 | 8.0 | 6.3% | 0 |
| zyx.nano.BacillusComma 1.0 | 9.3 | 5.6% | 0 |
| SHAM.WOW 1.4 | 9.5 | 5.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.4 | 91.7 | 24 / 35 | 4644 |
| 2 | 1 | 69.2 | 90.5 | 20 / 35 | 5107 |
| 3 | 1 | 70.5 | 94.6 | 26 / 35 | 5057 |
| 4 | 1 | 71.5 | 96.5 | 27 / 35 | 5477 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| shrub.Vapour v159 | 34 | 65% |
| tm.Yuugao 1.0 | 32 | 75% |
| Krabb.sliNk.Garm 0.9u | 19 | 95% |
| com.spp.robocode.MostlyHarmless 010 | 16 | 94% |
| m3thos.Eva00 1.1 | 9 | 100% |
| jwst.DAD.DarkAndDarker 1.1 | 5 | 80% |
| SHAM.WOW 1.4 | 3 | 100% |
| qualidafial.MajorDick 1.0.1 | 1 | 100% |
| zyx.nano.BacillusComma 1.0 | 1 | 100% |

Hadur died in 43 of 140 rounds, at a mean tick of 889. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| shrub.Vapour v159 | 16 | 37% | 34 |
| tm.Yuugao 1.0 | 12 | 28% | 40 |
| com.spp.robocode.MostlyHarmless 010 | 6 | 14% | 21 |
| Krabb.sliNk.Garm 0.9u | 4 | 9% | 22 |
| jwst.DAD.DarkAndDarker 1.1 | 3 | 7% | 9 |
| m3thos.Eva00 1.1 | 1 | 2% | 6 |
| SHAM.WOW 1.4 | 1 | 2% | 5 |
| zyx.nano.BacillusComma 1.0 | 0 | 0% | 3 |

Posture (Hadur's M records, 133 rounds): 98699 melee ticks, 33122 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 46 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (133 rounds): longest scan gap while four or more were alive 46 ticks (133 rounds over 8); rounds whose longest gap at any count was over 8: 133; robots dropped as dead without a death event: 0.

Targeting waves (133 rounds): 31083 sent, 27742 reached their opponent, 4705 virtual hits (17.0% of those reached).

## Melee bench: F09

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 109 over 4 battles (27.3 per battle, most in one battle 32). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 65.4 | 79.8 | 55 / 140 | 2.81 | 16.5% | 15507 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| positive.Portia 1.26e | 1.3 | 16.8% | 52 |
| hadur117.Hadur 3.26aa | 1.8 | 16.5% | 55 |
| kc.micro.Figment 1.0 | 3.0 | 14.5% | 19 |
| pedersen.Grishnakh 1.0 | 4.3 | 10.0% | 6 |
| yagami.Tidus 0.11 | 5.0 | 10.0% | 1 |
| mc2.enemy.Original 0.9 | 6.0 | 9.1% | 6 |
| dft.Calliope 5.6 | 6.8 | 7.9% | 1 |
| step.nanoPri 1.0 | 8.3 | 5.8% | 0 |
| robar.nano.Assertive_Melee 0.2 | 8.8 | 4.9% | 0 |
| rdm.Dueler 0.4x | 10.0 | 4.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 65.4 | 81.3 | 16 / 35 | 3590 |
| 2 | 1 | 66.9 | 81.9 | 16 / 35 | 4232 |
| 3 | 2 | 65.8 | 81.6 | 13 / 35 | 3881 |
| 4 | 2 | 63.5 | 74.6 | 10 / 35 | 3804 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| positive.Portia 1.26e | 38 | 58% |
| kc.micro.Figment 1.0 | 30 | 77% |
| yagami.Tidus 0.11 | 5 | 100% |
| mc2.enemy.Original 0.9 | 4 | 75% |
| pedersen.Grishnakh 1.0 | 3 | 33% |
| rdm.Dueler 0.4x | 1 | 100% |

Hadur died in 85 of 140 rounds, at a mean tick of 818. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| positive.Portia 1.26e | 30 | 35% | 50 |
| kc.micro.Figment 1.0 | 19 | 22% | 45 |
| mc2.enemy.Original 0.9 | 11 | 13% | 15 |
| yagami.Tidus 0.11 | 7 | 8% | 11 |
| pedersen.Grishnakh 1.0 | 7 | 8% | 7 |
| step.nanoPri 1.0 | 6 | 7% | 6 |
| robar.nano.Assertive_Melee 0.2 | 4 | 5% | 4 |
| rdm.Dueler 0.4x | 1 | 1% | 1 |
| dft.Calliope 5.6 | 0 | 0% | 1 |

Posture (Hadur's M records, 134 rounds): 98959 melee ticks, 38645 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 25 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (134 rounds): longest scan gap while four or more were alive 25 ticks (134 rounds over 8); rounds whose longest gap at any count was over 8: 134; robots dropped as dead without a death event: 0.

Targeting waves (134 rounds): 31558 sent, 28426 reached their opponent, 3922 virtual hits (13.8% of those reached).

## Melee bench: F10

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 134 over 4 battles (33.5 per battle, most in one battle 38). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.1 | 95.6 | 118 / 140 | 1.40 | 21.5% | 24565 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 21.5% | 118 |
| DTF.Kludgy 1.2b | 2.3 | 13.7% | 10 |
| ne.Chimera 1.2 | 3.3 | 12.4% | 2 |
| ejb.Polaris 1.0.1 | 3.5 | 12.7% | 6 |
| tvv.micro.Antares 1.1.1 | 5.5 | 10.1% | 0 |
| vStar.RAFzilla 2.15 | 5.5 | 9.8% | 4 |
| kurios.DOSexe .9b | 7.8 | 5.4% | 0 |
| sam.Samspin 1.0 | 7.8 | 5.5% | 0 |
| Grystrion.RandomTrackerNOREV 1.0 | 8.8 | 5.0% | 0 |
| donjezza.Muncho 1.0 | 9.8 | 3.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.7 | 94.6 | 29 / 35 | 6051 |
| 2 | 1 | 72.6 | 97.8 | 30 / 35 | 6215 |
| 3 | 1 | 71.9 | 94.0 | 29 / 35 | 6168 |
| 4 | 1 | 72.3 | 95.9 | 30 / 35 | 6131 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| DTF.Kludgy 1.2b | 39 | 90% |
| ejb.Polaris 1.0.1 | 31 | 94% |
| ne.Chimera 1.2 | 26 | 92% |
| tvv.micro.Antares 1.1.1 | 14 | 100% |
| vStar.RAFzilla 2.15 | 12 | 92% |
| kurios.DOSexe .9b | 3 | 100% |
| donjezza.Muncho 1.0 | 2 | 100% |

Hadur died in 22 of 140 rounds, at a mean tick of 805. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| DTF.Kludgy 1.2b | 12 | 55% | 43 |
| vStar.RAFzilla 2.15 | 4 | 18% | 17 |
| ne.Chimera 1.2 | 3 | 14% | 22 |
| kurios.DOSexe .9b | 2 | 9% | 6 |
| ejb.Polaris 1.0.1 | 1 | 5% | 35 |
| tvv.micro.Antares 1.1.1 | 0 | 0% | 9 |
| donjezza.Muncho 1.0 | 0 | 0% | 2 |
| sam.Samspin 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 132 rounds): 90234 melee ticks, 41904 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 55 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (132 rounds): longest scan gap while four or more were alive 55 ticks (132 rounds over 8); rounds whose longest gap at any count was over 8: 132; robots dropped as dead without a death event: 0.

Targeting waves (132 rounds): 29412 sent, 26212 reached their opponent, 4636 virtual hits (17.7% of those reached).

## Melee bench: F11

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 4 other Robocode JVMs running (hadur.bench.MeleeRunner x4), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 149 over 4 battles (37.3 per battle, most in one battle 43). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 65.3 | 80.2 | 59 / 140 | 2.78 | 16.7% | 16313 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| rz.Aleph 0.34 | 1.5 | 16.7% | 47 |
| hadur117.Hadur 3.26aa | 1.5 | 16.7% | 59 |
| cx.mini.Nimrod 0.55 | 3.3 | 12.6% | 10 |
| djc.DynaBot 0.1.1 | 3.8 | 10.8% | 11 |
| rdt199.Warlord 0.73 | 5.5 | 8.8% | 3 |
| br2.MobyDickBot 1.6 | 6.0 | 8.4% | 7 |
| uji.YellohFellah 1.0 | 6.8 | 8.1% | 4 |
| KiraNL.Chupacabra 0.4 | 7.8 | 7.1% | 0 |
| stelo.MirrorNano 1.3 | 9.3 | 5.6% | 0 |
| jeremyreeder.Vincent 2011.12.09 | 9.8 | 5.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 63.0 | 73.7 | 15 / 35 | 3564 |
| 2 | 2 | 64.8 | 78.1 | 13 / 35 | 4088 |
| 3 | 1 | 66.4 | 83.8 | 15 / 35 | 4188 |
| 4 | 1 | 67.2 | 85.4 | 16 / 35 | 4473 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rz.Aleph 0.34 | 46 | 63% |
| cx.mini.Nimrod 0.55 | 13 | 85% |
| djc.DynaBot 0.1.1 | 10 | 50% |
| uji.YellohFellah 1.0 | 6 | 100% |
| br2.MobyDickBot 1.6 | 6 | 67% |
| rdt199.Warlord 0.73 | 4 | 100% |

Hadur died in 81 of 140 rounds, at a mean tick of 772. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rz.Aleph 0.34 | 35 | 43% | 59 |
| cx.mini.Nimrod 0.55 | 11 | 14% | 21 |
| djc.DynaBot 0.1.1 | 11 | 14% | 17 |
| rdt199.Warlord 0.73 | 11 | 14% | 15 |
| br2.MobyDickBot 1.6 | 4 | 5% | 10 |
| uji.YellohFellah 1.0 | 4 | 5% | 9 |
| KiraNL.Chupacabra 0.4 | 3 | 4% | 5 |
| stelo.MirrorNano 1.3 | 1 | 1% | 3 |
| jeremyreeder.Vincent 2011.12.09 | 1 | 1% | 1 |

Posture (Hadur's M records, 133 rounds): 97298 melee ticks, 26636 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 55 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (133 rounds): longest scan gap while four or more were alive 55 ticks (133 rounds over 8); rounds whose longest gap at any count was over 8: 133; robots dropped as dead without a death event: 0.

Targeting waves (133 rounds): 31731 sent, 28459 reached their opponent, 3802 virtual hits (13.4% of those reached).

## Melee bench: F12

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 4 other Robocode JVMs running (hadur.bench.MeleeRunner x4), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 139 over 4 battles (34.8 per battle, most in one battle 40). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.7 | 83.6 | 68 / 140 | 2.48 | 17.5% | 16376 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 17.5% | 68 |
| nat.PallasHawk 1.0 | 2.5 | 14.5% | 28 |
| bts.wiki.RipCurl 0.9b | 2.8 | 13.1% | 20 |
| darkcanuck.Leon 1.01 | 3.8 | 12.4% | 16 |
| brainfade.melee.Genghis 0.36 | 5.0 | 10.3% | 6 |
| jrm.Test0 1.0 | 6.0 | 8.6% | 0 |
| cs.sheldor.Talon 1.1 | 7.5 | 6.9% | 2 |
| jp.Perpy 16.0 | 8.3 | 6.2% | 0 |
| jaybot.bots.Oddball 4.0 | 9.0 | 5.1% | 0 |
| stuff.Vlad 0.1 | 9.3 | 5.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 66.9 | 86.3 | 18 / 35 | 3883 |
| 2 | 1 | 66.3 | 83.2 | 14 / 35 | 4088 |
| 3 | 1 | 65.8 | 80.3 | 15 / 35 | 4143 |
| 4 | 1 | 67.6 | 84.4 | 21 / 35 | 4262 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| nat.PallasHawk 1.0 | 30 | 67% |
| bts.wiki.RipCurl 0.9b | 26 | 85% |
| darkcanuck.Leon 1.01 | 21 | 76% |
| brainfade.melee.Genghis 0.36 | 6 | 67% |
| jrm.Test0 1.0 | 3 | 100% |
| stuff.Vlad 0.1 | 1 | 100% |
| cs.sheldor.Talon 1.1 | 1 | 100% |
| jp.Perpy 16.0 | 1 | 100% |

Hadur died in 72 of 140 rounds, at a mean tick of 691. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| nat.PallasHawk 1.0 | 21 | 29% | 41 |
| bts.wiki.RipCurl 0.9b | 16 | 22% | 33 |
| darkcanuck.Leon 1.01 | 14 | 19% | 35 |
| brainfade.melee.Genghis 0.36 | 11 | 15% | 15 |
| jrm.Test0 1.0 | 6 | 8% | 6 |
| jp.Perpy 16.0 | 2 | 3% | 2 |
| cs.sheldor.Talon 1.1 | 1 | 1% | 4 |
| jaybot.bots.Oddball 4.0 | 1 | 1% | 1 |
| stuff.Vlad 0.1 | 0 | 0% | 2 |

Posture (Hadur's M records, 135 rounds): 85312 melee ticks, 21742 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 49 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (135 rounds): longest scan gap while four or more were alive 49 ticks (135 rounds over 8); rounds whose longest gap at any count was over 8: 135; robots dropped as dead without a death event: 0.

Targeting waves (135 rounds): 28857 sent, 25390 reached their opponent, 3864 virtual hits (15.2% of those reached).

## Melee bench: F13

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 4 other Robocode JVMs running (hadur.bench.MeleeRunner x4), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 102 over 4 battles (25.5 per battle, most in one battle 31). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.3 | 82.2 | 56 / 140 | 2.60 | 16.7% | 17770 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.8 | 16.7% | 56 |
| mn.Combat 3.25.0 | 2.0 | 16.5% | 42 |
| ags.Glacier 0.2.11 | 2.3 | 15.5% | 22 |
| shinh.Entangled 0.3 | 4.5 | 12.1% | 12 |
| gh.micro.Gruweltje 0.7 | 4.5 | 11.9% | 8 |
| apc.Colossus2 0.17 | 6.0 | 7.9% | 0 |
| stelo.Wang 1.0 | 7.0 | 7.0% | 0 |
| maribo.FollowFire 1 | 8.3 | 4.9% | 0 |
| ayk.WallHugger 1.0 | 8.8 | 4.6% | 0 |
| sample.Tracker 1.0 | 10.0 | 3.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 3 | 64.5 | 78.7 | 13 / 35 | 4024 |
| 2 | 2 | 66.3 | 81.0 | 15 / 35 | 4382 |
| 3 | 1 | 67.6 | 84.8 | 16 / 35 | 4751 |
| 4 | 1 | 66.8 | 84.4 | 12 / 35 | 4613 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| mn.Combat 3.25.0 | 40 | 68% |
| ags.Glacier 0.2.11 | 21 | 76% |
| shinh.Entangled 0.3 | 16 | 63% |
| gh.micro.Gruweltje 0.7 | 5 | 60% |

Hadur died in 84 of 140 rounds, at a mean tick of 809. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| mn.Combat 3.25.0 | 28 | 33% | 54 |
| ags.Glacier 0.2.11 | 22 | 26% | 35 |
| shinh.Entangled 0.3 | 18 | 21% | 25 |
| gh.micro.Gruweltje 0.7 | 10 | 12% | 19 |
| stelo.Wang 1.0 | 3 | 4% | 4 |
| maribo.FollowFire 1 | 3 | 4% | 3 |

Posture (Hadur's M records, 133 rounds): 94384 melee ticks, 45380 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 60 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (133 rounds): longest scan gap while four or more were alive 57 ticks (133 rounds over 8); rounds whose longest gap at any count was over 8: 133; robots dropped as dead without a death event: 0.

Targeting waves (133 rounds): 26919 sent, 23450 reached their opponent, 3519 virtual hits (15.0% of those reached).

## Melee bench: F14

hadur117.Hadur 3.26aa against 8 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 165 over 4 battles (41.3 per battle, most in one battle 46). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.8 | 97.0 | 128 / 140 | 1.24 | 24.9% | 26705 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 24.9% | 128 |
| simonton.micro.Sprout 1.1.3 | 2.0 | 17.3% | 8 |
| sanyi.mikrobi.Roberto 1.0 | 3.8 | 10.7% | 1 |
| Lo_Ian.Gandalf_V4 4.0 | 4.3 | 10.6% | 0 |
| sheldor.micro.PointInLineRRAL 1.0 | 5.5 | 9.5% | 3 |
| dmh.robocode.robot.RedDwarf 0.4 | 5.5 | 9.5% | 0 |
| co.edu.usb.rc.LidisTron 1.0 | 6.0 | 9.6% | 0 |
| pa.Improved 1.0 | 8.0 | 6.2% | 0 |
| sample.TrackFire 1.0 | 9.0 | 1.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.6 | 96.1 | 32 / 35 | 6526 |
| 2 | 1 | 73.9 | 97.9 | 32 / 35 | 6661 |
| 3 | 1 | 74.2 | 97.5 | 32 / 35 | 7002 |
| 4 | 1 | 73.3 | 96.4 | 32 / 35 | 6516 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| simonton.micro.Sprout 1.1.3 | 84 | 99% |
| sanyi.mikrobi.Roberto 1.0 | 18 | 100% |
| sheldor.micro.PointInLineRRAL 1.0 | 12 | 92% |
| Lo_Ian.Gandalf_V4 4.0 | 7 | 100% |
| co.edu.usb.rc.LidisTron 1.0 | 4 | 100% |
| pa.Improved 1.0 | 3 | 100% |
| dmh.robocode.robot.RedDwarf 0.4 | 1 | 100% |

Hadur died in 12 of 140 rounds, at a mean tick of 646. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| simonton.micro.Sprout 1.1.3 | 5 | 42% | 72 |
| sheldor.micro.PointInLineRRAL 1.0 | 2 | 17% | 21 |
| co.edu.usb.rc.LidisTron 1.0 | 2 | 17% | 8 |
| sanyi.mikrobi.Roberto 1.0 | 1 | 8% | 21 |
| Lo_Ian.Gandalf_V4 4.0 | 1 | 8% | 8 |
| pa.Improved 1.0 | 1 | 8% | 5 |
| dmh.robocode.robot.RedDwarf 0.4 | 0 | 0% | 5 |

Posture (Hadur's M records, 133 rounds): 81674 melee ticks, 34963 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 41 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (133 rounds): longest scan gap while four or more were alive 41 ticks (133 rounds over 8); rounds whose longest gap at any count was over 8: 133; robots dropped as dead without a death event: 0.

Targeting waves (133 rounds): 23789 sent, 21024 reached their opponent, 5117 virtual hits (24.3% of those reached).

## Melee bench: F15

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 4 other Robocode JVMs running (hadur.bench.MeleeRunner x4), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 199 over 4 battles (49.8 per battle, most in one battle 54). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.7 | 87.7 | 86 / 140 | 2.11 | 19.6% | 21724 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 19.6% | 86 |
| kawigi.micro.Shiz 1.1 | 2.0 | 14.1% | 8 |
| emp.Yngwie 1.11 | 3.5 | 12.5% | 22 |
| mld.DustBunny 3.8 | 3.5 | 12.6% | 7 |
| cb.nano.Insomnia 1.0 | 5.0 | 10.6% | 6 |
| kawigi.robot.Girl 1.2 | 6.0 | 8.7% | 8 |
| lambdaxy.TBot 0.1 | 7.8 | 6.3% | 0 |
| Grystrion.TrackerWO 1.0 | 8.0 | 6.4% | 1 |
| divineomega.TrialBot 0.003 | 8.5 | 5.2% | 2 |
| com.cgarias.rc.AdvancedTrackerII 1.0 | 9.8 | 4.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.9 | 87.9 | 22 / 35 | 5568 |
| 2 | 1 | 72.0 | 94.0 | 26 / 35 | 5962 |
| 3 | 1 | 67.2 | 79.4 | 18 / 35 | 4991 |
| 4 | 1 | 69.7 | 89.5 | 20 / 35 | 5203 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| emp.Yngwie 1.11 | 28 | 86% |
| kawigi.micro.Shiz 1.1 | 24 | 96% |
| mld.DustBunny 3.8 | 22 | 91% |
| kawigi.robot.Girl 1.2 | 12 | 75% |
| cb.nano.Insomnia 1.0 | 5 | 80% |
| divineomega.TrialBot 0.003 | 5 | 80% |
| Grystrion.TrackerWO 1.0 | 2 | 100% |

Hadur died in 54 of 140 rounds, at a mean tick of 901. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| emp.Yngwie 1.11 | 20 | 37% | 53 |
| kawigi.micro.Shiz 1.1 | 9 | 17% | 31 |
| cb.nano.Insomnia 1.0 | 7 | 13% | 12 |
| kawigi.robot.Girl 1.2 | 6 | 11% | 7 |
| divineomega.TrialBot 0.003 | 5 | 9% | 10 |
| mld.DustBunny 3.8 | 4 | 7% | 20 |
| Grystrion.TrackerWO 1.0 | 1 | 2% | 3 |
| lambdaxy.TBot 0.1 | 1 | 2% | 2 |
| com.cgarias.rc.AdvancedTrackerII 1.0 | 1 | 2% | 1 |

Posture (Hadur's M records, 132 rounds): 107489 melee ticks, 35570 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 40 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (132 rounds): longest scan gap while four or more were alive 40 ticks (132 rounds over 8); rounds whose longest gap at any count was over 8: 132; robots dropped as dead without a death event: 0.

Targeting waves (132 rounds): 34413 sent, 31160 reached their opponent, 5060 virtual hits (16.2% of those reached).

## Melee bench: F16

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 3 other Robocode JVMs running (hadur.bench.MeleeRunner x3), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 147 over 4 battles (36.8 per battle, most in one battle 49). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.1 | 93.3 | 105 / 140 | 1.61 | 21.5% | 24956 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 21.5% | 105 |
| gh.Griezel 0.5.2 | 2.0 | 15.6% | 18 |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 3.0 | 13.5% | 5 |
| techdude.forest.FlamingForest 1.1 | 4.0 | 10.0% | 6 |
| bvh.fnr.Fenrir 0.36l | 5.5 | 9.0% | 5 |
| tvv.nano.Polaris 1.2 | 5.8 | 8.6% | 0 |
| stelo.IntrinsicVolatility 1.4 | 6.8 | 7.4% | 1 |
| divineomega.DivineBot 1.9.4.5 | 8.3 | 5.2% | 0 |
| repositorio.NanoStep 1.0 | 9.0 | 4.8% | 0 |
| asd.Cthulhu 1.3 | 9.8 | 4.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.3 | 90.2 | 24 / 35 | 6107 |
| 2 | 1 | 71.9 | 93.0 | 24 / 35 | 6193 |
| 3 | 1 | 73.5 | 96.8 | 31 / 35 | 6569 |
| 4 | 1 | 71.9 | 93.0 | 26 / 35 | 6087 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| gh.Griezel 0.5.2 | 63 | 92% |
| techdude.forest.FlamingForest 1.1 | 24 | 83% |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 13 | 100% |
| bvh.fnr.Fenrir 0.36l | 7 | 86% |
| tvv.nano.Polaris 1.2 | 4 | 100% |
| stelo.IntrinsicVolatility 1.4 | 3 | 67% |
| divineomega.DivineBot 1.9.4.5 | 2 | 100% |

Hadur died in 35 of 140 rounds, at a mean tick of 1014. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| gh.Griezel 0.5.2 | 10 | 29% | 64 |
| techdude.forest.FlamingForest 1.1 | 8 | 23% | 25 |
| bvh.fnr.Fenrir 0.36l | 7 | 20% | 13 |
| divineomega.DivineBot 1.9.4.5 | 3 | 9% | 8 |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 2 | 6% | 16 |
| stelo.IntrinsicVolatility 1.4 | 2 | 6% | 6 |
| asd.Cthulhu 1.3 | 2 | 6% | 2 |
| tvv.nano.Polaris 1.2 | 1 | 3% | 5 |
| repositorio.NanoStep 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 132 rounds): 113782 melee ticks, 42546 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 47 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (132 rounds): longest scan gap while four or more were alive 47 ticks (132 rounds over 8); rounds whose longest gap at any count was over 8: 132; robots dropped as dead without a death event: 0.

Targeting waves (132 rounds): 36252 sent, 33121 reached their opponent, 5404 virtual hits (16.3% of those reached).

## Melee bench: F17

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 141 over 4 battles (35.3 per battle, most in one battle 42). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.4 | 88.9 | 84 / 140 | 2.00 | 20.1% | 23876 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 20.1% | 84 |
| et.Predator 1.8 | 2.8 | 12.9% | 10 |
| cx.BlestPain 1.41 | 3.0 | 12.5% | 22 |
| oog.melee.Mercutio 1.0 | 3.3 | 12.5% | 17 |
| ahf.NanoAndrew .4 | 5.3 | 10.6% | 3 |
| nic.Nicator 2.4 | 5.8 | 9.4% | 3 |
| maribo.melee.BMV 0.1 | 7.0 | 8.8% | 1 |
| tex.Longbot 0.4 | 8.5 | 5.4% | 0 |
| edu.otg.spr.TheTeacher 1.2 | 8.5 | 5.5% | 0 |
| goblin.Bender 2.4 | 10.0 | 2.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 67.7 | 80.6 | 14 / 35 | 5609 |
| 2 | 1 | 72.0 | 93.0 | 26 / 35 | 6159 |
| 3 | 1 | 70.4 | 88.6 | 18 / 35 | 6110 |
| 4 | 1 | 71.7 | 93.3 | 26 / 35 | 5998 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| et.Predator 1.8 | 36 | 86% |
| oog.melee.Mercutio 1.0 | 32 | 81% |
| cx.BlestPain 1.41 | 20 | 55% |
| ahf.NanoAndrew .4 | 7 | 100% |
| nic.Nicator 2.4 | 6 | 67% |
| maribo.melee.BMV 0.1 | 3 | 67% |
| edu.otg.spr.TheTeacher 1.2 | 2 | 100% |
| tex.Longbot 0.4 | 1 | 100% |

Hadur died in 56 of 140 rounds, at a mean tick of 998. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| et.Predator 1.8 | 16 | 29% | 38 |
| cx.BlestPain 1.41 | 16 | 29% | 35 |
| ahf.NanoAndrew .4 | 10 | 18% | 15 |
| oog.melee.Mercutio 1.0 | 9 | 16% | 32 |
| nic.Nicator 2.4 | 3 | 5% | 7 |
| maribo.melee.BMV 0.1 | 2 | 4% | 5 |
| edu.otg.spr.TheTeacher 1.2 | 0 | 0% | 6 |
| tex.Longbot 0.4 | 0 | 0% | 2 |

Posture (Hadur's M records, 133 rounds): 102324 melee ticks, 59620 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 33 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (133 rounds): longest scan gap while four or more were alive 33 ticks (133 rounds over 8); rounds whose longest gap at any count was over 8: 133; robots dropped as dead without a death event: 0.

Targeting waves (133 rounds): 33783 sent, 30466 reached their opponent, 6197 virtual hits (20.3% of those reached).

## Melee bench: F18

hadur117.Hadur 3.26aa against 8 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 3 other Robocode JVMs running (hadur.bench.MeleeRunner x3), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 170 over 4 battles (42.5 per battle, most in one battle 51). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.6 | 94.4 | 114 / 140 | 1.45 | 23.5% | 21003 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 23.5% | 114 |
| agd.Mooserwirt2 2.7 | 2.3 | 14.0% | 10 |
| uji.DBH 1.1 | 2.8 | 13.3% | 8 |
| sigterm.Sigterm 1.0 | 4.8 | 10.1% | 3 |
| spinnercat.Robovirus 2.718 | 5.0 | 10.0% | 2 |
| ratosh.Nobo 0.21 | 5.3 | 9.5% | 2 |
| kawigi.mini.Fhqwhgads 1.1 | 7.0 | 8.0% | 1 |
| WarfaJibril.Jibril_Warfa_Andromeda 1.11 | 8.3 | 6.1% | 0 |
| stelo.WangRobot 1.0 | 8.8 | 5.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.0 | 93.2 | 26 / 35 | 5068 |
| 2 | 1 | 71.9 | 94.3 | 30 / 35 | 5211 |
| 3 | 1 | 71.2 | 91.8 | 27 / 35 | 5388 |
| 4 | 1 | 72.4 | 98.2 | 31 / 35 | 5336 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| uji.DBH 1.1 | 42 | 88% |
| agd.Mooserwirt2 2.7 | 35 | 86% |
| sigterm.Sigterm 1.0 | 17 | 100% |
| ratosh.Nobo 0.21 | 11 | 100% |
| spinnercat.Robovirus 2.718 | 10 | 90% |
| stelo.WangRobot 1.0 | 5 | 100% |
| kawigi.mini.Fhqwhgads 1.1 | 5 | 80% |
| WarfaJibril.Jibril_Warfa_Andromeda 1.11 | 1 | 100% |

Hadur died in 27 of 140 rounds, at a mean tick of 831. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| uji.DBH 1.1 | 7 | 26% | 31 |
| agd.Mooserwirt2 2.7 | 6 | 22% | 42 |
| ratosh.Nobo 0.21 | 5 | 19% | 15 |
| kawigi.mini.Fhqwhgads 1.1 | 4 | 15% | 12 |
| sigterm.Sigterm 1.0 | 3 | 11% | 18 |
| spinnercat.Robovirus 2.718 | 1 | 4% | 10 |
| stelo.WangRobot 1.0 | 1 | 4% | 8 |
| WarfaJibril.Jibril_Warfa_Andromeda 1.11 | 0 | 0% | 2 |

Posture (Hadur's M records, 132 rounds): 85284 melee ticks, 36172 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 38 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (132 rounds): longest scan gap while four or more were alive 38 ticks (132 rounds over 8); rounds whose longest gap at any count was over 8: 132; robots dropped as dead without a death event: 0.

Targeting waves (132 rounds): 25962 sent, 23114 reached their opponent, 4923 virtual hits (21.3% of those reached).

## Melee bench: F19

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 126 over 4 battles (31.5 per battle, most in one battle 37). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.9 | 97.7 | 131 / 140 | 1.21 | 22.8% | 26242 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 22.8% | 131 |
| davidalves.net.DuelistMiniMelee 1.2 | 2.0 | 14.7% | 2 |
| mld.Infinity 2.2 | 3.3 | 12.0% | 3 |
| krillr.mini.JointStrike 2.0.0 | 3.8 | 11.9% | 3 |
| erdnis.Rover 0.3 | 5.0 | 10.6% | 1 |
| patson.PatsonTestBot 1.0 | 6.0 | 8.7% | 0 |
| mbh.Mbh 0.1 | 7.0 | 6.9% | 0 |
| pac.ABC 2.1 | 8.5 | 5.6% | 0 |
| pbg.R2D2 1.0 | 8.5 | 5.6% | 0 |
| pedersen.Moron 2.0 | 10.0 | 1.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.4 | 97.8 | 34 / 35 | 6971 |
| 2 | 1 | 72.4 | 94.3 | 29 / 35 | 5999 |
| 3 | 1 | 74.5 | 100.0 | 35 / 35 | 6636 |
| 4 | 1 | 74.3 | 98.7 | 33 / 35 | 6636 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| davidalves.net.DuelistMiniMelee 1.2 | 75 | 100% |
| krillr.mini.JointStrike 2.0.0 | 21 | 95% |
| mld.Infinity 2.2 | 20 | 100% |
| erdnis.Rover 0.3 | 11 | 100% |
| patson.PatsonTestBot 1.0 | 5 | 100% |

Hadur died in 9 of 140 rounds, at a mean tick of 617. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| davidalves.net.DuelistMiniMelee 1.2 | 2 | 22% | 43 |
| krillr.mini.JointStrike 2.0.0 | 2 | 22% | 27 |
| mld.Infinity 2.2 | 1 | 11% | 21 |
| patson.PatsonTestBot 1.0 | 1 | 11% | 12 |
| mbh.Mbh 0.1 | 1 | 11% | 7 |
| pac.ABC 2.1 | 1 | 11% | 7 |
| pbg.R2D2 1.0 | 1 | 11% | 7 |
| erdnis.Rover 0.3 | 0 | 0% | 13 |

Posture (Hadur's M records, 132 rounds): 83088 melee ticks, 26646 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 32 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (132 rounds): longest scan gap while four or more were alive 32 ticks (132 rounds over 8); rounds whose longest gap at any count was over 8: 132; robots dropped as dead without a death event: 0.

Targeting waves (132 rounds): 27436 sent, 24282 reached their opponent, 5429 virtual hits (22.4% of those reached).

## Melee bench: F20

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 116 over 4 battles (29.0 per battle, most in one battle 37). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.8 | 95.2 | 109 / 140 | 1.43 | 22.2% | 26407 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 22.2% | 109 |
| trm.Wrekt 1.1.6.f | 2.0 | 15.1% | 18 |
| fwb.Nine 1.0.1 | 3.3 | 11.6% | 5 |
| catcat20.Rabbit 0.001 | 4.3 | 10.4% | 4 |
| nz.jdc.nano.GridFu 1.0 | 4.5 | 9.9% | 1 |
| m3thos.mini.Eva01 0.5.5 | 6.3 | 8.3% | 2 |
| bayen.nut.Squirrel 1.615 | 6.8 | 7.1% | 1 |
| djdjdj.NanoSkunk10 1.0 | 8.5 | 6.0% | 0 |
| ntc.ControlledChaos 1.1.4 | 8.5 | 5.7% | 0 |
| sample.MyFirstJuniorRobot 1.0 | 10.0 | 3.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.7 | 97.5 | 28 / 35 | 7049 |
| 2 | 1 | 73.5 | 97.1 | 31 / 35 | 6723 |
| 3 | 1 | 72.8 | 94.9 | 27 / 35 | 6529 |
| 4 | 1 | 71.3 | 91.4 | 23 / 35 | 6106 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| trm.Wrekt 1.1.6.f | 58 | 84% |
| fwb.Nine 1.0.1 | 28 | 93% |
| catcat20.Rabbit 0.001 | 19 | 95% |
| nz.jdc.nano.GridFu 1.0 | 7 | 86% |
| m3thos.mini.Eva01 0.5.5 | 6 | 83% |
| bayen.nut.Squirrel 1.615 | 4 | 100% |
| djdjdj.NanoSkunk10 1.0 | 1 | 100% |

Hadur died in 31 of 140 rounds, at a mean tick of 1024. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| trm.Wrekt 1.1.6.f | 17 | 55% | 52 |
| fwb.Nine 1.0.1 | 5 | 16% | 17 |
| catcat20.Rabbit 0.001 | 4 | 13% | 32 |
| bayen.nut.Squirrel 1.615 | 3 | 10% | 12 |
| nz.jdc.nano.GridFu 1.0 | 1 | 3% | 12 |
| m3thos.mini.Eva01 0.5.5 | 1 | 3% | 10 |
| ntc.ControlledChaos 1.1.4 | 0 | 0% | 2 |
| sample.MyFirstJuniorRobot 1.0 | 0 | 0% | 1 |
| djdjdj.NanoSkunk10 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 135 rounds): 110397 melee ticks, 42032 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 32 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (135 rounds): longest scan gap while four or more were alive 32 ticks (135 rounds over 8); rounds whose longest gap at any count was over 8: 135; robots dropped as dead without a death event: 0.

Targeting waves (135 rounds): 33846 sent, 30608 reached their opponent, 6579 virtual hits (21.5% of those reached).

## Melee bench: F21

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 4 other Robocode JVMs running (hadur.bench.MeleeRunner x4), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 106 over 4 battles (26.5 per battle, most in one battle 34). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.5 | 95.4 | 110 / 140 | 1.41 | 21.8% | 24843 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 21.8% | 110 |
| eem.EvBot v4.6.16 | 2.0 | 15.7% | 27 |
| dummy.mini.Scimitar 1.01 | 3.0 | 13.9% | 2 |
| cf.RiO.RiOx 4.2.1 | 4.0 | 11.3% | 0 |
| eld.Hmm 1.0 | 5.5 | 7.8% | 1 |
| oa.weak.BotherBot 0.1 | 5.8 | 7.6% | 0 |
| el.JumpShoot 0.2 | 8.0 | 6.0% | 0 |
| fire219.CatBot 1.0 | 8.0 | 5.5% | 0 |
| PSW.Relentless 0.1 | 8.5 | 5.6% | 0 |
| arthord.MannyPacquiao Beta | 9.3 | 4.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.6 | 96.5 | 29 / 35 | 6839 |
| 2 | 1 | 71.9 | 94.6 | 27 / 35 | 5887 |
| 3 | 1 | 72.8 | 96.2 | 28 / 35 | 6207 |
| 4 | 1 | 71.9 | 94.3 | 26 / 35 | 5910 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.EvBot v4.6.16 | 80 | 86% |
| dummy.mini.Scimitar 1.01 | 20 | 95% |
| cf.RiO.RiOx 4.2.1 | 12 | 100% |
| eld.Hmm 1.0 | 6 | 83% |
| el.JumpShoot 0.2 | 3 | 100% |
| oa.weak.BotherBot 0.1 | 2 | 100% |

Hadur died in 30 of 140 rounds, at a mean tick of 1047. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.EvBot v4.6.16 | 21 | 70% | 64 |
| dummy.mini.Scimitar 1.01 | 5 | 17% | 39 |
| cf.RiO.RiOx 4.2.1 | 1 | 3% | 16 |
| eld.Hmm 1.0 | 1 | 3% | 11 |
| arthord.MannyPacquiao Beta | 1 | 3% | 3 |
| PSW.Relentless 0.1 | 1 | 3% | 1 |
| oa.weak.BotherBot 0.1 | 0 | 0% | 3 |
| el.JumpShoot 0.2 | 0 | 0% | 2 |
| fire219.CatBot 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 132 rounds): 112930 melee ticks, 59061 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 98 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (132 rounds): longest scan gap while four or more were alive 98 ticks (132 rounds over 8); rounds whose longest gap at any count was over 8: 132; robots dropped as dead without a death event: 0.

Targeting waves (132 rounds): 32734 sent, 29633 reached their opponent, 4789 virtual hits (16.2% of those reached).

## Melee bench: F22

hadur117.Hadur 3.26aa against 8 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 5 other Robocode JVMs running (hadur.bench.MeleeRunner x5), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 106 over 4 battles (26.5 per battle, most in one battle 31). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.5 | 89.0 | 79 / 140 | 1.88 | 20.9% | 18691 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 20.9% | 79 |
| pe.SandboxDT 2.71m | 2.5 | 16.1% | 25 |
| kvk.HebusLeTroll 0.35 | 2.8 | 16.3% | 23 |
| jlm.javaDisturbance 0.59 | 3.8 | 14.0% | 10 |
| bigpete.Stewie 1.0 | 5.0 | 11.3% | 4 |
| tad.Dalek98 0.98 | 6.3 | 6.2% | 1 |
| yk.JahRoslav 1.1 | 7.5 | 5.3% | 0 |
| gg.Squaraus 0.6 | 7.8 | 5.3% | 0 |
| pbg.NinjaX 1.2 | 8.5 | 4.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.8 | 92.1 | 22 / 35 | 4984 |
| 2 | 1 | 70.5 | 92.5 | 23 / 35 | 4604 |
| 3 | 1 | 68.7 | 87.5 | 14 / 35 | 4637 |
| 4 | 1 | 67.9 | 83.9 | 20 / 35 | 4466 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kvk.HebusLeTroll 0.35 | 37 | 65% |
| pe.SandboxDT 2.71m | 34 | 71% |
| jlm.javaDisturbance 0.59 | 29 | 86% |
| bigpete.Stewie 1.0 | 8 | 63% |
| tad.Dalek98 0.98 | 1 | 100% |

Hadur died in 62 of 140 rounds, at a mean tick of 963. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pe.SandboxDT 2.71m | 22 | 35% | 50 |
| kvk.HebusLeTroll 0.35 | 20 | 32% | 37 |
| jlm.javaDisturbance 0.59 | 9 | 15% | 34 |
| bigpete.Stewie 1.0 | 8 | 13% | 13 |
| tad.Dalek98 0.98 | 2 | 3% | 2 |
| pbg.NinjaX 1.2 | 0 | 0% | 2 |
| gg.Squaraus 0.6 | 0 | 0% | 1 |
| yk.JahRoslav 1.1 | 0 | 0% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 133 rounds): 100162 melee ticks, 38971 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 25 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (133 rounds): longest scan gap while four or more were alive 25 ticks (133 rounds over 8); rounds whose longest gap at any count was over 8: 133; robots dropped as dead without a death event: 0.

Targeting waves (133 rounds): 29283 sent, 26444 reached their opponent, 3450 virtual hits (13.0% of those reached).

## Melee bench: F23

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 110 over 4 battles (27.5 per battle, most in one battle 36). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.8 | 96.7 | 122 / 140 | 1.29 | 22.5% | 26316 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 22.5% | 122 |
| pe.SandboxLump 1.52 | 2.0 | 16.4% | 10 |
| cre.Karolos 0.32 | 3.0 | 13.5% | 5 |
| stelo.AreaTargetingBot 1.1 | 4.8 | 9.2% | 0 |
| stelo.RamTrackSurfer 1.2 | 4.8 | 9.6% | 2 |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 6.3 | 8.6% | 0 |
| cw.megas.Blade 0.8 | 6.5 | 8.3% | 0 |
| sample.Walls 1.0 | 7.8 | 7.2% | 1 |
| rrh.Iwillfindyou 2.0 | 9.3 | 2.4% | 0 |
| cli.WasteOfAmmo 1.0 | 9.8 | 2.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.7 | 99.0 | 33 / 35 | 6845 |
| 2 | 1 | 74.8 | 98.1 | 32 / 35 | 7137 |
| 3 | 1 | 72.4 | 94.0 | 27 / 35 | 6011 |
| 4 | 1 | 73.2 | 95.9 | 30 / 35 | 6323 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| pe.SandboxLump 1.52 | 71 | 92% |
| cre.Karolos 0.32 | 33 | 97% |
| stelo.AreaTargetingBot 1.1 | 8 | 100% |
| stelo.RamTrackSurfer 1.2 | 8 | 75% |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 6 | 100% |
| sample.Walls 1.0 | 4 | 100% |
| cw.megas.Blade 0.8 | 1 | 100% |

Hadur died in 18 of 140 rounds, at a mean tick of 810. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pe.SandboxLump 1.52 | 7 | 39% | 67 |
| cre.Karolos 0.32 | 6 | 33% | 33 |
| stelo.RamTrackSurfer 1.2 | 2 | 11% | 14 |
| stelo.AreaTargetingBot 1.1 | 1 | 6% | 10 |
| cw.megas.Blade 0.8 | 1 | 6% | 6 |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 1 | 6% | 5 |
| sample.Walls 1.0 | 0 | 0% | 4 |

Posture (Hadur's M records, 132 rounds): 80704 melee ticks, 30875 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 36 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (132 rounds): longest scan gap while four or more were alive 35 ticks (132 rounds over 8); rounds whose longest gap at any count was over 8: 132; robots dropped as dead without a death event: 0.

Targeting waves (132 rounds): 24898 sent, 21595 reached their opponent, 5902 virtual hits (27.3% of those reached).

## Melee bench: F24

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 109 over 4 battles (27.3 per battle, most in one battle 31). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.2 | 81.7 | 58 / 140 | 2.64 | 17.1% | 17361 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 17.1% | 58 |
| rz.GlowBlowMelee 1.4 | 2.0 | 14.3% | 25 |
| florent.XSeries.X2 0.12 | 3.8 | 12.8% | 17 |
| davidalves.Phoenix 0.54 | 3.8 | 12.7% | 21 |
| pedersen.Ugluk 1.1.1 | 4.5 | 11.4% | 10 |
| oog.melee.Corsair 1.0 | 6.0 | 9.4% | 2 |
| stelo.SoJNanoMelee 1.1 | 7.3 | 6.5% | 6 |
| lunchie.Lunchbox 0.93 | 8.3 | 6.0% | 0 |
| as.FrankTheTank 1.3 | 9.3 | 5.2% | 1 |
| evd.X1 0.01 | 9.3 | 4.6% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 65.6 | 80.6 | 13 / 35 | 4195 |
| 2 | 1 | 65.4 | 79.7 | 11 / 35 | 4216 |
| 3 | 1 | 67.4 | 84.8 | 18 / 35 | 4515 |
| 4 | 1 | 66.3 | 81.9 | 16 / 35 | 4435 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rz.GlowBlowMelee 1.4 | 28 | 68% |
| davidalves.Phoenix 0.54 | 20 | 50% |
| florent.XSeries.X2 0.12 | 17 | 76% |
| pedersen.Ugluk 1.1.1 | 10 | 90% |
| oog.melee.Corsair 1.0 | 5 | 80% |
| stelo.SoJNanoMelee 1.1 | 2 | 50% |
| as.FrankTheTank 1.3 | 2 | 50% |
| lunchie.Lunchbox 0.93 | 1 | 100% |

Hadur died in 84 of 140 rounds, at a mean tick of 788. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| florent.XSeries.X2 0.12 | 22 | 26% | 35 |
| rz.GlowBlowMelee 1.4 | 21 | 25% | 40 |
| davidalves.Phoenix 0.54 | 16 | 19% | 25 |
| oog.melee.Corsair 1.0 | 9 | 11% | 15 |
| pedersen.Ugluk 1.1.1 | 7 | 8% | 13 |
| stelo.SoJNanoMelee 1.1 | 4 | 5% | 5 |
| lunchie.Lunchbox 0.93 | 2 | 2% | 4 |
| as.FrankTheTank 1.3 | 1 | 1% | 1 |
| evd.X1 0.01 | 1 | 1% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 133 rounds): 88942 melee ticks, 31980 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 56 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (133 rounds): longest scan gap while four or more were alive 56 ticks (133 rounds over 8); rounds whose longest gap at any count was over 8: 133; robots dropped as dead without a death event: 0.

Targeting waves (133 rounds): 29337 sent, 25963 reached their opponent, 4572 virtual hits (17.6% of those reached).

## Melee bench: F25

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 4 other Robocode JVMs running (hadur.bench.MeleeRunner x4), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 126 over 4 battles (31.5 per battle, most in one battle 38). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.6 | 90.4 | 103 / 140 | 1.86 | 19.7% | 17512 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 19.7% | 103 |
| voidious.micro.BlitzBat 1.05 | 2.8 | 12.8% | 5 |
| voidious.mini.BrokenSword 2.0.3 | 2.8 | 13.1% | 11 |
| jdw.Hurricane 1.4 | 3.5 | 11.8% | 12 |
| ds.Oo 2.2 | 5.5 | 9.2% | 4 |
| gre.svman4.Morfeas 1.4.1 | 5.5 | 9.4% | 4 |
| awesomeness.Elite 1.0 | 7.8 | 6.7% | 0 |
| gjr.Cephalosporin 0.1 | 7.8 | 6.4% | 0 |
| adt.Ar2 1.1 | 8.5 | 6.5% | 1 |
| amk.ChumbaMini 0.2 | 10.0 | 4.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.0 | 94.0 | 25 / 35 | 4357 |
| 2 | 1 | 68.5 | 86.7 | 26 / 35 | 4221 |
| 3 | 1 | 70.5 | 92.4 | 27 / 35 | 4670 |
| 4 | 1 | 69.2 | 88.6 | 25 / 35 | 4264 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| voidious.micro.BlitzBat 1.05 | 34 | 97% |
| voidious.mini.BrokenSword 2.0.3 | 26 | 85% |
| jdw.Hurricane 1.4 | 24 | 83% |
| ds.Oo 2.2 | 14 | 93% |
| gre.svman4.Morfeas 1.4.1 | 6 | 83% |
| awesomeness.Elite 1.0 | 5 | 100% |
| gjr.Cephalosporin 0.1 | 4 | 100% |
| adt.Ar2 1.1 | 2 | 50% |

Hadur died in 38 of 140 rounds, at a mean tick of 655. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| voidious.mini.BrokenSword 2.0.3 | 10 | 26% | 32 |
| jdw.Hurricane 1.4 | 8 | 21% | 23 |
| voidious.micro.BlitzBat 1.05 | 7 | 18% | 24 |
| ds.Oo 2.2 | 5 | 13% | 22 |
| adt.Ar2 1.1 | 4 | 11% | 7 |
| gre.svman4.Morfeas 1.4.1 | 2 | 5% | 15 |
| amk.ChumbaMini 0.2 | 2 | 5% | 6 |
| gjr.Cephalosporin 0.1 | 0 | 0% | 6 |
| awesomeness.Elite 1.0 | 0 | 0% | 5 |

Posture (Hadur's M records, 133 rounds): 80991 melee ticks, 24357 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 37 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (133 rounds): longest scan gap while four or more were alive 37 ticks (133 rounds over 8); rounds whose longest gap at any count was over 8: 133; robots dropped as dead without a death event: 0.

Targeting waves (133 rounds): 28491 sent, 25310 reached their opponent, 4137 virtual hits (16.3% of those reached).

## Melee bench: F26

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 147 over 4 battles (36.8 per battle, most in one battle 51). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.1 | 93.8 | 108 / 140 | 1.56 | 22.0% | 27915 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 22.0% | 108 |
| ak.Fermat 2.0 | 2.0 | 14.2% | 16 |
| shu.nitro.LENIN .T34 | 3.8 | 11.8% | 8 |
| lrem.Spectre 0.4.4 | 3.8 | 12.0% | 5 |
| js.PinBall 1.6 | 4.8 | 10.9% | 1 |
| jaybot.adv.bots.JayBot 2.0 | 5.8 | 9.8% | 1 |
| gh.mini.GrubbmOne 1.0 | 7.5 | 7.7% | 2 |
| fullsail.LaxativeTeaTwo 1.0 | 7.5 | 6.8% | 0 |
| sample.SpinBot 1.0 | 9.0 | 3.8% | 0 |
| logiblocs.SittingDroid 1.0 | 10.0 | 1.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.9 | 97.1 | 29 / 35 | 7091 |
| 2 | 1 | 72.0 | 90.2 | 22 / 35 | 6861 |
| 3 | 1 | 73.2 | 94.0 | 30 / 35 | 6760 |
| 4 | 1 | 73.4 | 94.0 | 27 / 35 | 7203 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| ak.Fermat 2.0 | 41 | 76% |
| lrem.Spectre 0.4.4 | 32 | 100% |
| shu.nitro.LENIN .T34 | 24 | 96% |
| js.PinBall 1.6 | 14 | 100% |
| jaybot.adv.bots.JayBot 2.0 | 5 | 100% |
| fullsail.LaxativeTeaTwo 1.0 | 2 | 100% |
| gh.mini.GrubbmOne 1.0 | 2 | 50% |

Hadur died in 32 of 140 rounds, at a mean tick of 945. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| ak.Fermat 2.0 | 14 | 44% | 37 |
| shu.nitro.LENIN .T34 | 7 | 22% | 33 |
| js.PinBall 1.6 | 5 | 16% | 20 |
| lrem.Spectre 0.4.4 | 2 | 6% | 30 |
| jaybot.adv.bots.JayBot 2.0 | 2 | 6% | 9 |
| gh.mini.GrubbmOne 1.0 | 2 | 6% | 5 |
| fullsail.LaxativeTeaTwo 1.0 | 0 | 0% | 5 |

Posture (Hadur's M records, 132 rounds): 101688 melee ticks, 35789 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 46 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (132 rounds): longest scan gap while four or more were alive 46 ticks (132 rounds over 8); rounds whose longest gap at any count was over 8: 132; robots dropped as dead without a death event: 0.

Targeting waves (132 rounds): 31893 sent, 28621 reached their opponent, 6386 virtual hits (22.3% of those reached).

## Melee bench: F27

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 141 over 4 battles (35.3 per battle, most in one battle 40). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.5 | 88.3 | 105 / 140 | 2.06 | 20.5% | 24035 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 20.5% | 105 |
| mk.Alpha 0.2.1 | 2.0 | 13.8% | 20 |
| EH.Eagle 1.0.6 | 3.3 | 11.4% | 4 |
| sheldor.melee.nano.TestMelee 0.1 | 5.3 | 9.4% | 3 |
| joe.ADinosaur 1.0 | 5.3 | 9.2% | 1 |
| wee.Gem 1.8.4 | 6.0 | 9.2% | 4 |
| techdude.kombat.FlamingKombat 1.5 | 7.0 | 8.1% | 3 |
| throxbot.ThroxBot 0.1 | 7.0 | 7.8% | 0 |
| caimano.Furia_Ceca 0.22 | 8.5 | 6.8% | 1 |
| cs.Grudge 1.0 | 9.8 | 3.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 67.4 | 71.7 | 18 / 35 | 6316 |
| 2 | 1 | 71.4 | 92.7 | 29 / 35 | 5875 |
| 3 | 1 | 72.3 | 96.5 | 30 / 35 | 6137 |
| 4 | 1 | 71.0 | 92.1 | 28 / 35 | 5707 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| mk.Alpha 0.2.1 | 61 | 89% |
| EH.Eagle 1.0.6 | 24 | 96% |
| wee.Gem 1.8.4 | 7 | 86% |
| throxbot.ThroxBot 0.1 | 7 | 100% |
| joe.ADinosaur 1.0 | 6 | 100% |
| sheldor.melee.nano.TestMelee 0.1 | 6 | 100% |
| techdude.kombat.FlamingKombat 1.5 | 3 | 100% |

Hadur died in 35 of 140 rounds, at a mean tick of 574. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| mk.Alpha 0.2.1 | 10 | 29% | 54 |
| joe.ADinosaur 1.0 | 5 | 14% | 10 |
| cs.Grudge 1.0 | 5 | 14% | 5 |
| EH.Eagle 1.0.6 | 3 | 9% | 31 |
| wee.Gem 1.8.4 | 3 | 9% | 11 |
| sheldor.melee.nano.TestMelee 0.1 | 3 | 9% | 10 |
| techdude.kombat.FlamingKombat 1.5 | 2 | 6% | 8 |
| throxbot.ThroxBot 0.1 | 2 | 6% | 7 |
| caimano.Furia_Ceca 0.22 | 2 | 6% | 3 |

Posture (Hadur's M records, 132 rounds): 78585 melee ticks, 28553 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 34 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (132 rounds): longest scan gap while four or more were alive 34 ticks (132 rounds over 8); rounds whose longest gap at any count was over 8: 132; robots dropped as dead without a death event: 0.

Targeting waves (132 rounds): 25410 sent, 22309 reached their opponent, 5455 virtual hits (24.5% of those reached).

## Melee bench: F28

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 131 over 4 battles (32.8 per battle, most in one battle 36). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.3 | 91.2 | 100 / 140 | 1.79 | 19.4% | 17878 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 19.4% | 100 |
| kid.test.NightFox .2 | 2.0 | 14.5% | 11 |
| uji.Antique 1.0 | 3.0 | 12.7% | 17 |
| pfvicm.Sobieski 7.2.3b | 4.5 | 10.1% | 3 |
| qohnil.blot.BlotBot 3.61 | 4.5 | 10.5% | 5 |
| ahr.ice.Ice 1.0.2 | 6.0 | 8.6% | 3 |
| amk.ChumbaWumba 0.3 | 7.0 | 7.8% | 0 |
| matt.advanced.Katana 1.0 | 8.5 | 5.7% | 0 |
| stelo.PianistNano 1.2 | 9.3 | 5.3% | 1 |
| stelo.Lifestealer 1.0 | 9.3 | 5.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.1 | 87.9 | 26 / 35 | 4676 |
| 2 | 1 | 69.1 | 91.7 | 23 / 35 | 4258 |
| 3 | 1 | 70.1 | 94.6 | 28 / 35 | 4514 |
| 4 | 1 | 68.7 | 90.5 | 23 / 35 | 4430 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kid.test.NightFox .2 | 49 | 92% |
| uji.Antique 1.0 | 32 | 75% |
| qohnil.blot.BlotBot 3.61 | 14 | 93% |
| pfvicm.Sobieski 7.2.3b | 7 | 86% |
| ahr.ice.Ice 1.0.2 | 6 | 100% |
| amk.ChumbaWumba 0.3 | 4 | 100% |
| matt.advanced.Katana 1.0 | 2 | 100% |

Hadur died in 40 of 140 rounds, at a mean tick of 718. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| uji.Antique 1.0 | 12 | 30% | 40 |
| kid.test.NightFox .2 | 8 | 20% | 28 |
| pfvicm.Sobieski 7.2.3b | 8 | 20% | 16 |
| qohnil.blot.BlotBot 3.61 | 6 | 15% | 28 |
| ahr.ice.Ice 1.0.2 | 5 | 13% | 14 |
| amk.ChumbaWumba 0.3 | 1 | 3% | 7 |
| matt.advanced.Katana 1.0 | 0 | 0% | 6 |
| stelo.Lifestealer 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 133 rounds): 83351 melee ticks, 29062 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 48 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (133 rounds): longest scan gap while four or more were alive 48 ticks (133 rounds over 8); rounds whose longest gap at any count was over 8: 133; robots dropped as dead without a death event: 0.

Targeting waves (133 rounds): 27593 sent, 24381 reached their opponent, 3398 virtual hits (13.9% of those reached).

## Melee bench: F29

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 7 other Robocode JVMs running (hadur.bench.MeleeRunner x7), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 118 over 4 battles (29.5 per battle, most in one battle 34). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.4 | 92.1 | 97 / 140 | 1.71 | 20.7% | 21091 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 20.7% | 97 |
| zyx.mega.YersiniaPestis 3.1 | 2.5 | 14.4% | 18 |
| deewiant.Anomaly 0.2 | 2.5 | 14.5% | 21 |
| myl.micro.Troodon 1.10 | 4.3 | 11.5% | 0 |
| jok.PheonixM 0.1.2 | 4.8 | 10.7% | 3 |
| ph.melee.ArcherME 0.3 | 6.0 | 8.1% | 0 |
| fullsail.TimbotNoPrediction 1.0 | 7.0 | 6.5% | 0 |
| DBall.Anarchy 0.1 | 8.5 | 4.9% | 0 |
| jangs.ns51 1.0 | 9.3 | 4.2% | 0 |
| ap.Frederick 1.1 | 9.3 | 4.5% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.5 | 89.8 | 21 / 35 | 5024 |
| 2 | 1 | 71.5 | 92.1 | 24 / 35 | 5353 |
| 3 | 1 | 72.0 | 95.2 | 28 / 35 | 5300 |
| 4 | 1 | 71.6 | 91.4 | 24 / 35 | 5414 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| deewiant.Anomaly 0.2 | 49 | 88% |
| zyx.mega.YersiniaPestis 3.1 | 27 | 85% |
| jok.PheonixM 0.1.2 | 14 | 86% |
| myl.micro.Troodon 1.10 | 13 | 100% |
| ap.Frederick 1.1 | 2 | 100% |
| fullsail.TimbotNoPrediction 1.0 | 1 | 100% |
| DBall.Anarchy 0.1 | 1 | 100% |
| jangs.ns51 1.0 | 1 | 100% |
| ph.melee.ArcherME 0.3 | 1 | 100% |

Hadur died in 44 of 140 rounds, at a mean tick of 997. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| deewiant.Anomaly 0.2 | 17 | 39% | 61 |
| zyx.mega.YersiniaPestis 3.1 | 9 | 20% | 37 |
| myl.micro.Troodon 1.10 | 8 | 18% | 17 |
| jok.PheonixM 0.1.2 | 6 | 14% | 12 |
| jangs.ns51 1.0 | 2 | 5% | 5 |
| ph.melee.ArcherME 0.3 | 2 | 5% | 4 |
| fullsail.TimbotNoPrediction 1.0 | 0 | 0% | 2 |
| DBall.Anarchy 0.1 | 0 | 0% | 2 |

Posture (Hadur's M records, 133 rounds): 110492 melee ticks, 53326 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 26 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (133 rounds): longest scan gap while four or more were alive 26 ticks (133 rounds over 8); rounds whose longest gap at any count was over 8: 133; robots dropped as dead without a death event: 0.

Targeting waves (133 rounds): 35154 sent, 31935 reached their opponent, 4569 virtual hits (14.3% of those reached).

## Melee bench: F30

hadur117.Hadur 3.26aa against 8 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 125 over 4 battles (31.3 per battle, most in one battle 36). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.4 | 84.8 | 62 / 140 | 2.21 | 19.7% | 17946 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 19.7% | 62 |
| oog.melee.Capulet 1.2 | 2.5 | 14.5% | 24 |
| stelo.PastFuture 2.3.2 | 3.3 | 14.4% | 21 |
| darkcanuck.B26354 1.06 | 3.3 | 14.5% | 23 |
| intruder.PrairieWolf 2.61 | 5.3 | 10.3% | 7 |
| tripphippy.Alice 1.1 | 6.0 | 9.1% | 0 |
| ntc.Opposite 1.5 | 7.0 | 7.3% | 0 |
| fowl3628800.LightningBolt 2.6.0 | 7.8 | 7.0% | 3 |
| GarmBox.Anger 1.0 | 9.0 | 3.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 66.8 | 82.5 | 16 / 35 | 4200 |
| 2 | 1 | 66.0 | 81.8 | 14 / 35 | 4474 |
| 3 | 1 | 68.1 | 86.8 | 15 / 35 | 4432 |
| 4 | 1 | 68.8 | 88.2 | 17 / 35 | 4840 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| oog.melee.Capulet 1.2 | 30 | 60% |
| stelo.PastFuture 2.3.2 | 23 | 61% |
| darkcanuck.B26354 1.06 | 23 | 74% |
| intruder.PrairieWolf 2.61 | 12 | 50% |
| fowl3628800.LightningBolt 2.6.0 | 4 | 75% |
| tripphippy.Alice 1.1 | 3 | 100% |
| ntc.Opposite 1.5 | 1 | 100% |

Hadur died in 78 of 140 rounds, at a mean tick of 987. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| oog.melee.Capulet 1.2 | 19 | 24% | 43 |
| darkcanuck.B26354 1.06 | 18 | 23% | 37 |
| stelo.PastFuture 2.3.2 | 17 | 22% | 26 |
| intruder.PrairieWolf 2.61 | 10 | 13% | 16 |
| tripphippy.Alice 1.1 | 8 | 10% | 9 |
| fowl3628800.LightningBolt 2.6.0 | 4 | 5% | 4 |
| ntc.Opposite 1.5 | 2 | 3% | 5 |

Posture (Hadur's M records, 132 rounds): 106384 melee ticks, 33840 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 71 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (132 rounds): longest scan gap while four or more were alive 71 ticks (132 rounds over 8); rounds whose longest gap at any count was over 8: 132; robots dropped as dead without a death event: 0.

Targeting waves (132 rounds): 30524 sent, 27587 reached their opponent, 4596 virtual hits (16.7% of those reached).

## Melee bench: F31

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 111 over 4 battles (27.8 per battle, most in one battle 37). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 64.6 | 78.9 | 42 / 140 | 2.90 | 15.9% | 15394 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| abc.Shadow 3.84i | 1.0 | 18.0% | 58 |
| hadur117.Hadur 3.26aa | 2.0 | 15.9% | 42 |
| gh.mini.Griezel 0.2 | 3.0 | 13.1% | 32 |
| d414.nano.Quantum 1.0.0 | 4.5 | 11.1% | 2 |
| spinnercat.micro.Tyger 0.1 | 4.5 | 10.8% | 6 |
| gh.nano.Grofvuil 0.2 | 6.3 | 7.8% | 0 |
| timmit.nano.TimDog 0.33 | 6.8 | 7.3% | 1 |
| fm.mammillarias 1.3 | 8.8 | 5.6% | 0 |
| Gecko.ultimateGeckoBot 1.0 | 8.8 | 5.6% | 0 |
| tlp.ThreeLeggedPig 1 | 9.5 | 4.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 62.1 | 74.0 | 6 / 35 | 3402 |
| 2 | 2 | 66.5 | 83.2 | 14 / 35 | 4124 |
| 3 | 2 | 63.7 | 76.5 | 10 / 35 | 3686 |
| 4 | 2 | 66.0 | 81.9 | 12 / 35 | 4182 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| abc.Shadow 3.84i | 35 | 57% |
| gh.mini.Griezel 0.2 | 20 | 35% |
| spinnercat.micro.Tyger 0.1 | 7 | 86% |
| timmit.nano.TimDog 0.33 | 4 | 75% |
| d414.nano.Quantum 1.0.0 | 3 | 100% |
| fm.mammillarias 1.3 | 1 | 100% |
| Gecko.ultimateGeckoBot 1.0 | 1 | 100% |
| gh.nano.Grofvuil 0.2 | 1 | 100% |

Hadur died in 98 of 140 rounds, at a mean tick of 846. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| abc.Shadow 3.84i | 43 | 44% | 66 |
| gh.mini.Griezel 0.2 | 23 | 23% | 28 |
| d414.nano.Quantum 1.0.0 | 10 | 10% | 12 |
| spinnercat.micro.Tyger 0.1 | 6 | 6% | 10 |
| timmit.nano.TimDog 0.33 | 6 | 6% | 9 |
| gh.nano.Grofvuil 0.2 | 4 | 4% | 5 |
| Gecko.ultimateGeckoBot 1.0 | 2 | 2% | 5 |
| fm.mammillarias 1.3 | 2 | 2% | 3 |
| tlp.ThreeLeggedPig 1 | 2 | 2% | 2 |

Posture (Hadur's M records, 134 rounds): 98667 melee ticks, 23722 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 115 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (134 rounds): longest scan gap while four or more were alive 115 ticks (134 rounds over 8); rounds whose longest gap at any count was over 8: 134; robots dropped as dead without a death event: 0.

Targeting waves (134 rounds): 31545 sent, 28275 reached their opponent, 4466 virtual hits (15.8% of those reached).

## Melee bench: F32

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 144 over 4 battles (36.0 per battle, most in one battle 47). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.9 | 92.6 | 111 / 140 | 1.66 | 20.0% | 19873 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 20.0% | 111 |
| kawigi.sbf.FloodHT 0.9.2 | 2.0 | 14.0% | 16 |
| apc.botM 3.0 | 3.3 | 11.4% | 6 |
| lxx.ConceptA 0.8 | 4.3 | 10.2% | 2 |
| vjik.UnViolation 1.1 | 4.8 | 9.8% | 2 |
| bayen.UbaMicro 1.4 | 5.8 | 8.9% | 1 |
| panzer.Panzer 0.2 | 7.3 | 7.4% | 0 |
| yk.JahMicro 1.0 | 7.8 | 7.0% | 1 |
| conscience.Electron 1.3g | 9.0 | 6.2% | 0 |
| donjezza.Jezza 1.0 | 10.0 | 5.0% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.6 | 89.2 | 26 / 35 | 4642 |
| 2 | 1 | 70.5 | 93.7 | 30 / 35 | 4943 |
| 3 | 1 | 70.1 | 93.3 | 28 / 35 | 4955 |
| 4 | 1 | 70.3 | 94.3 | 27 / 35 | 5333 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kawigi.sbf.FloodHT 0.9.2 | 59 | 90% |
| apc.botM 3.0 | 24 | 88% |
| vjik.UnViolation 1.1 | 13 | 100% |
| lxx.ConceptA 0.8 | 11 | 91% |
| donjezza.Jezza 1.0 | 6 | 100% |
| bayen.UbaMicro 1.4 | 4 | 75% |
| panzer.Panzer 0.2 | 3 | 100% |
| yk.JahMicro 1.0 | 2 | 100% |

Hadur died in 29 of 140 rounds, at a mean tick of 625. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kawigi.sbf.FloodHT 0.9.2 | 7 | 24% | 49 |
| lxx.ConceptA 0.8 | 7 | 24% | 20 |
| vjik.UnViolation 1.1 | 3 | 10% | 24 |
| apc.botM 3.0 | 3 | 10% | 23 |
| bayen.UbaMicro 1.4 | 3 | 10% | 9 |
| panzer.Panzer 0.2 | 3 | 10% | 4 |
| yk.JahMicro 1.0 | 1 | 3% | 4 |
| conscience.Electron 1.3g | 1 | 3% | 3 |
| donjezza.Jezza 1.0 | 1 | 3% | 2 |

Posture (Hadur's M records, 132 rounds): 79398 melee ticks, 39392 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 49 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (132 rounds): longest scan gap while four or more were alive 49 ticks (132 rounds over 8); rounds whose longest gap at any count was over 8: 132; robots dropped as dead without a death event: 0.

Targeting waves (132 rounds): 26679 sent, 23398 reached their opponent, 4004 virtual hits (17.1% of those reached).

## Melee bench: F33

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 148 over 4 battles (37.0 per battle, most in one battle 41). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.8 | 92.5 | 94 / 140 | 1.68 | 20.3% | 20062 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 20.3% | 94 |
| maribo.Quester 0.3 | 2.0 | 16.2% | 26 |
| gre.svman4.Leonidas 1.3.2 | 3.5 | 11.5% | 6 |
| sheldor.melee.nano.NaturalScience 1.2.1 | 3.8 | 11.5% | 6 |
| labg.Cataclysm 2.05 | 4.8 | 10.4% | 5 |
| baal.nano.N 1.42 | 6.3 | 8.7% | 1 |
| kinsen.melee.Angsaichmophobia 1.8c | 6.8 | 8.1% | 1 |
| zyx.micro.Ant 1.1 | 8.0 | 5.1% | 1 |
| sanja.First 0.1 | 9.3 | 4.7% | 0 |
| com.blogspot.malinkody.DestrobotMalin 1.0 | 9.8 | 3.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.3 | 96.2 | 29 / 35 | 5440 |
| 2 | 1 | 71.1 | 94.0 | 23 / 35 | 5073 |
| 3 | 1 | 69.6 | 90.8 | 21 / 35 | 4604 |
| 4 | 1 | 70.0 | 88.9 | 21 / 35 | 4945 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| maribo.Quester 0.3 | 61 | 85% |
| gre.svman4.Leonidas 1.3.2 | 17 | 82% |
| labg.Cataclysm 2.05 | 15 | 73% |
| sheldor.melee.nano.NaturalScience 1.2.1 | 13 | 85% |
| kinsen.melee.Angsaichmophobia 1.8c | 3 | 100% |
| zyx.micro.Ant 1.1 | 2 | 100% |
| sanja.First 0.1 | 1 | 100% |

Hadur died in 47 of 140 rounds, at a mean tick of 997. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| maribo.Quester 0.3 | 18 | 38% | 58 |
| gre.svman4.Leonidas 1.3.2 | 11 | 23% | 17 |
| sheldor.melee.nano.NaturalScience 1.2.1 | 9 | 19% | 31 |
| labg.Cataclysm 2.05 | 4 | 9% | 19 |
| kinsen.melee.Angsaichmophobia 1.8c | 3 | 6% | 5 |
| baal.nano.N 1.42 | 1 | 2% | 7 |
| zyx.micro.Ant 1.1 | 1 | 2% | 3 |

Posture (Hadur's M records, 134 rounds): 115748 melee ticks, 36699 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 55 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (134 rounds): longest scan gap while four or more were alive 55 ticks (134 rounds over 8); rounds whose longest gap at any count was over 8: 134; robots dropped as dead without a death event: 0.

Targeting waves (134 rounds): 35753 sent, 32457 reached their opponent, 4369 virtual hits (13.5% of those reached).

## Melee bench: F34

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 139 over 4 battles (34.8 per battle, most in one battle 42). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.8 | 90.9 | 78 / 140 | 1.82 | 19.7% | 22328 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 19.7% | 78 |
| kid.Gladiator .7.2 | 2.3 | 16.2% | 23 |
| stelo.Spread 0.9 | 2.8 | 16.1% | 35 |
| jcs.Seth 1.8 | 4.3 | 11.0% | 4 |
| tcf.Reach 3 | 5.0 | 10.2% | 1 |
| cli.Dancer 1.1 | 5.8 | 9.1% | 0 |
| ratosh.Wesco 1.4 | 7.0 | 7.0% | 0 |
| amk.Punbot.Punbot 0.01 | 8.0 | 4.7% | 0 |
| sample.VelociRobot 1.0 | 9.3 | 3.3% | 0 |
| sample.RamFire 1.0 | 9.8 | 2.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.8 | 92.7 | 23 / 35 | 5650 |
| 2 | 1 | 71.8 | 93.0 | 23 / 35 | 5954 |
| 3 | 1 | 68.8 | 87.0 | 13 / 35 | 5170 |
| 4 | 1 | 70.7 | 90.8 | 19 / 35 | 5554 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| stelo.Spread 0.9 | 53 | 58% |
| kid.Gladiator .7.2 | 41 | 71% |
| jcs.Seth 1.8 | 12 | 92% |
| tcf.Reach 3 | 5 | 100% |
| cli.Dancer 1.1 | 2 | 100% |

Hadur died in 63 of 140 rounds, at a mean tick of 1136. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| stelo.Spread 0.9 | 27 | 43% | 58 |
| kid.Gladiator .7.2 | 23 | 37% | 46 |
| jcs.Seth 1.8 | 6 | 10% | 18 |
| tcf.Reach 3 | 3 | 5% | 9 |
| ratosh.Wesco 1.4 | 2 | 3% | 3 |
| cli.Dancer 1.1 | 1 | 2% | 5 |
| amk.Punbot.Punbot 0.01 | 0 | 0% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 133 rounds): 113271 melee ticks, 61377 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 121 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (133 rounds): longest scan gap while four or more were alive 121 ticks (132 rounds over 8); rounds whose longest gap at any count was over 8: 132; robots dropped as dead without a death event: 0.

Targeting waves (133 rounds): 33901 sent, 30638 reached their opponent, 4834 virtual hits (15.8% of those reached).

## Melee bench: F35

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 4 other Robocode JVMs running (hadur.bench.MeleeRunner x4), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 89 over 4 battles (22.3 per battle, most in one battle 25). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.3 | 86.7 | 56 / 140 | 2.20 | 17.4% | 16261 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| cz.libors.Ogi v1 | 1.3 | 18.4% | 66 |
| hadur117.Hadur 3.26aa | 1.8 | 17.4% | 56 |
| dmh.robocode.robot.BlackDeath 9.2 | 3.5 | 12.4% | 8 |
| gh.mini.Gruwel 0.9 | 3.5 | 12.4% | 8 |
| rz.HawkOnFire 0.1 | 5.0 | 11.8% | 2 |
| wit.Chuliath 1.0 | 6.5 | 6.4% | 1 |
| amk.ShizzleStiX.ShizzleStiX 0.6 | 7.3 | 6.3% | 0 |
| myl.nano.KomoriNinja 1.1 | 7.5 | 5.6% | 0 |
| dans.Cinnamon 1.2 | 9.0 | 4.9% | 0 |
| stelo.MyAgileRobot 0.2 | 9.8 | 4.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.8 | 88.6 | 19 / 35 | 4367 |
| 2 | 2 | 66.1 | 84.8 | 10 / 35 | 3684 |
| 3 | 2 | 67.3 | 86.3 | 15 / 35 | 4059 |
| 4 | 2 | 67.1 | 87.0 | 12 / 35 | 4151 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| cz.libors.Ogi v1 | 66 | 56% |
| gh.mini.Gruwel 0.9 | 19 | 68% |
| dmh.robocode.robot.BlackDeath 9.2 | 6 | 50% |
| rz.HawkOnFire 0.1 | 5 | 60% |

Hadur died in 85 of 140 rounds, at a mean tick of 1064. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| cz.libors.Ogi v1 | 44 | 52% | 77 |
| gh.mini.Gruwel 0.9 | 16 | 19% | 30 |
| rz.HawkOnFire 0.1 | 11 | 13% | 13 |
| dmh.robocode.robot.BlackDeath 9.2 | 8 | 9% | 14 |
| wit.Chuliath 1.0 | 2 | 2% | 3 |
| amk.ShizzleStiX.ShizzleStiX 0.6 | 2 | 2% | 2 |
| dans.Cinnamon 1.2 | 1 | 1% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 133 rounds): 94911 melee ticks, 75311 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 25 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (133 rounds): longest scan gap while four or more were alive 25 ticks (133 rounds over 8); rounds whose longest gap at any count was over 8: 133; robots dropped as dead without a death event: 0.

Targeting waves (133 rounds): 28976 sent, 25593 reached their opponent, 3833 virtual hits (15.0% of those reached).

## Melee bench: F36

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 126 over 4 battles (31.5 per battle, most in one battle 34). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.3 | 94.4 | 111 / 140 | 1.51 | 21.7% | 23957 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 21.7% | 111 |
| bzdp.Pansy 2.1 | 2.5 | 12.5% | 5 |
| alpha.RainingFire 1.0 | 3.3 | 11.8% | 7 |
| mz.Cork 0.1 | 3.5 | 11.2% | 5 |
| bvh.micro.Freya 0.3 | 5.0 | 10.6% | 10 |
| bvh.mini.Fenrir 0.39 | 6.3 | 9.4% | 3 |
| m3thos.Eva02 0.7.1 | 6.5 | 9.2% | 0 |
| dl.BetterWalls 1.0 | 8.5 | 5.1% | 0 |
| squidM.TentalceMeleeNano 1.1 | 8.5 | 5.2% | 0 |
| sample.MyFirstRobot 1.0 | 10.0 | 3.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.0 | 93.0 | 27 / 35 | 6189 |
| 2 | 1 | 71.9 | 94.6 | 27 / 35 | 5727 |
| 3 | 1 | 73.0 | 96.2 | 30 / 35 | 6053 |
| 4 | 1 | 72.1 | 93.7 | 27 / 35 | 5988 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| bzdp.Pansy 2.1 | 36 | 100% |
| alpha.RainingFire 1.0 | 27 | 89% |
| mz.Cork 0.1 | 23 | 91% |
| bvh.micro.Freya 0.3 | 22 | 86% |
| m3thos.Eva02 0.7.1 | 8 | 100% |
| bvh.mini.Fenrir 0.39 | 5 | 60% |

Hadur died in 29 of 140 rounds, at a mean tick of 806. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| alpha.RainingFire 1.0 | 10 | 34% | 30 |
| bzdp.Pansy 2.1 | 7 | 24% | 34 |
| bvh.micro.Freya 0.3 | 5 | 17% | 28 |
| mz.Cork 0.1 | 3 | 10% | 27 |
| bvh.mini.Fenrir 0.39 | 3 | 10% | 5 |
| squidM.TentalceMeleeNano 1.1 | 1 | 3% | 3 |
| m3thos.Eva02 0.7.1 | 0 | 0% | 7 |
| dl.BetterWalls 1.0 | 0 | 0% | 5 |
| sample.MyFirstRobot 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 132 rounds): 90737 melee ticks, 37374 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 51 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (132 rounds): longest scan gap while four or more were alive 51 ticks (132 rounds over 8); rounds whose longest gap at any count was over 8: 132; robots dropped as dead without a death event: 0.

Targeting waves (132 rounds): 30906 sent, 27766 reached their opponent, 5469 virtual hits (19.7% of those reached).

## Melee bench: F37

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 161 over 4 battles (40.3 per battle, most in one battle 44). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.1 | 88.3 | 105 / 140 | 2.05 | 19.1% | 21764 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 19.1% | 105 |
| com.syncleus.robocode.Dreadnaught 0.1 | 2.5 | 11.4% | 9 |
| EBBU.Sim2 1.02 | 4.3 | 9.5% | 2 |
| germ.TheMind .2 | 4.5 | 9.6% | 4 |
| agrach.Dalek 1.0 | 5.5 | 8.9% | 4 |
| mb.Beast 0.1 | 5.8 | 8.9% | 4 |
| lmk.ACPFinal 0.1 | 6.8 | 8.6% | 4 |
| mn.nano.perceptual.Impact 1.3.0 | 7.3 | 8.7% | 1 |
| stelo.UntouchableNano 1.3 | 7.5 | 8.7% | 6 |
| skm.Ryubot 1.0 | 10.0 | 6.6% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.9 | 90.5 | 29 / 35 | 5418 |
| 2 | 1 | 69.8 | 94.9 | 28 / 35 | 5824 |
| 3 | 1 | 67.0 | 84.1 | 24 / 35 | 5522 |
| 4 | 1 | 66.6 | 83.8 | 24 / 35 | 5000 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| mb.Beast 0.1 | 19 | 100% |
| agrach.Dalek 1.0 | 18 | 100% |
| stelo.UntouchableNano 1.3 | 16 | 94% |
| EBBU.Sim2 1.02 | 15 | 93% |
| com.syncleus.robocode.Dreadnaught 0.1 | 15 | 80% |
| germ.TheMind .2 | 11 | 100% |
| lmk.ACPFinal 0.1 | 9 | 100% |
| skm.Ryubot 1.0 | 6 | 83% |
| mn.nano.perceptual.Impact 1.3.0 | 3 | 67% |

Hadur died in 35 of 140 rounds, at a mean tick of 369. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| mn.nano.perceptual.Impact 1.3.0 | 8 | 23% | 13 |
| agrach.Dalek 1.0 | 6 | 17% | 28 |
| com.syncleus.robocode.Dreadnaught 0.1 | 6 | 17% | 26 |
| lmk.ACPFinal 0.1 | 5 | 14% | 15 |
| EBBU.Sim2 1.02 | 4 | 11% | 14 |
| stelo.UntouchableNano 1.3 | 3 | 9% | 16 |
| germ.TheMind .2 | 2 | 6% | 11 |
| mb.Beast 0.1 | 1 | 3% | 13 |
| skm.Ryubot 1.0 | 0 | 0% | 3 |

Posture (Hadur's M records, 135 rounds): 62126 melee ticks, 17147 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 39 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (135 rounds): longest scan gap while four or more were alive 39 ticks (135 rounds over 8); rounds whose longest gap at any count was over 8: 135; robots dropped as dead without a death event: 0.

Targeting waves (135 rounds): 20823 sent, 17710 reached their opponent, 4766 virtual hits (26.9% of those reached).

## Melee bench: F38

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 136 over 4 battles (34.0 per battle, most in one battle 40). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.4 | 86.7 | 79 / 140 | 2.19 | 18.5% | 19636 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 18.5% | 79 |
| justin.Mallais 14.0 | 2.0 | 15.9% | 31 |
| bvh.mini.Freya 0.55 | 3.0 | 12.3% | 3 |
| bts.mega.Gnarly 1.4 | 4.3 | 10.7% | 8 |
| cs.Wren 1.0 | 4.8 | 10.4% | 4 |
| kdf.KoulDestroyer 1.0 | 6.0 | 9.5% | 10 |
| davidalves.net.DuelistNanoMelee 1.01 | 7.3 | 8.2% | 2 |
| kawigi.spare.SpareParts 0.7.6nosnd | 7.8 | 6.6% | 3 |
| matt.UnderDark3 2.4.34 | 9.3 | 4.2% | 0 |
| bzdp.BoxCar 2.0 | 9.8 | 3.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.7 | 88.6 | 20 / 35 | 4971 |
| 2 | 1 | 68.3 | 84.8 | 20 / 35 | 5061 |
| 3 | 1 | 67.6 | 85.1 | 17 / 35 | 4765 |
| 4 | 1 | 69.1 | 88.6 | 22 / 35 | 4839 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| justin.Mallais 14.0 | 52 | 83% |
| bvh.mini.Freya 0.55 | 16 | 88% |
| bts.mega.Gnarly 1.4 | 11 | 73% |
| cs.Wren 1.0 | 5 | 100% |
| kdf.KoulDestroyer 1.0 | 5 | 40% |
| kawigi.spare.SpareParts 0.7.6nosnd | 3 | 100% |
| davidalves.net.DuelistNanoMelee 1.01 | 3 | 100% |
| matt.UnderDark3 2.4.34 | 1 | 100% |

Hadur died in 62 of 140 rounds, at a mean tick of 725. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| justin.Mallais 14.0 | 21 | 34% | 57 |
| bvh.mini.Freya 0.55 | 12 | 19% | 22 |
| kdf.KoulDestroyer 1.0 | 12 | 19% | 13 |
| bts.mega.Gnarly 1.4 | 9 | 15% | 19 |
| cs.Wren 1.0 | 4 | 6% | 12 |
| kawigi.spare.SpareParts 0.7.6nosnd | 2 | 3% | 7 |
| matt.UnderDark3 2.4.34 | 2 | 3% | 3 |
| davidalves.net.DuelistNanoMelee 1.01 | 0 | 0% | 6 |
| bzdp.BoxCar 2.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 133 rounds): 88249 melee ticks, 28455 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 43 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (133 rounds): longest scan gap while four or more were alive 43 ticks (133 rounds over 8); rounds whose longest gap at any count was over 8: 133; robots dropped as dead without a death event: 0.

Targeting waves (133 rounds): 28515 sent, 25084 reached their opponent, 5042 virtual hits (20.1% of those reached).

## Melee bench: F39

hadur117.Hadur 3.26aa against 8 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 117 over 4 battles (29.3 per battle, most in one battle 32). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.7 | 91.0 | 91 / 140 | 1.72 | 22.4% | 23281 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 22.4% | 91 |
| bvh.fry.Freya 0.82 | 2.3 | 16.7% | 18 |
| az.Ololobot 0.2.4 | 2.8 | 15.2% | 26 |
| winamp32.micro.MicroMacro 1.0 | 4.0 | 9.6% | 3 |
| stelo.SoRobotNanoMelee 1.2 | 6.0 | 8.0% | 1 |
| gimp.GimpBot 0.1 | 6.0 | 7.8% | 1 |
| apollokidd.ApolloKidd 0.9 | 6.3 | 7.9% | 0 |
| whitesquare.robots.SkynetAdvanced 1.1 | 8.3 | 6.3% | 0 |
| dcs.Eater_of_Worlds 1.1.3-A | 8.5 | 6.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.4 | 87.5 | 19 / 35 | 5486 |
| 2 | 1 | 70.5 | 89.6 | 23 / 35 | 5840 |
| 3 | 1 | 72.5 | 95.7 | 28 / 35 | 6155 |
| 4 | 1 | 70.6 | 91.1 | 21 / 35 | 5800 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| az.Ololobot 0.2.4 | 60 | 75% |
| bvh.fry.Freya 0.82 | 47 | 79% |
| stelo.SoRobotNanoMelee 1.2 | 4 | 100% |
| winamp32.micro.MicroMacro 1.0 | 4 | 100% |
| gimp.GimpBot 0.1 | 2 | 50% |

Hadur died in 49 of 140 rounds, at a mean tick of 1039. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| az.Ololobot 0.2.4 | 19 | 39% | 67 |
| bvh.fry.Freya 0.82 | 18 | 37% | 46 |
| gimp.GimpBot 0.1 | 4 | 8% | 8 |
| winamp32.micro.MicroMacro 1.0 | 3 | 6% | 8 |
| stelo.SoRobotNanoMelee 1.2 | 3 | 6% | 5 |
| dcs.Eater_of_Worlds 1.1.3-A | 1 | 2% | 2 |
| apollokidd.ApolloKidd 0.9 | 1 | 2% | 1 |
| whitesquare.robots.SkynetAdvanced 1.1 | 0 | 0% | 3 |

Posture (Hadur's M records, 133 rounds): 107290 melee ticks, 55023 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 38 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (133 rounds): longest scan gap while four or more were alive 38 ticks (133 rounds over 8); rounds whose longest gap at any count was over 8: 133; robots dropped as dead without a death event: 2.

Targeting waves (133 rounds): 30124 sent, 27311 reached their opponent, 4702 virtual hits (17.2% of those reached).

## Melee bench: F40

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 2 other Robocode JVMs running (hadur.bench.MeleeRunner x2), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 136 over 4 battles (34.0 per battle, most in one battle 38). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.2 | 93.7 | 105 / 140 | 1.57 | 21.4% | 22988 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 21.4% | 105 |
| kawigi.mini.Coriantumr 1.1 | 2.0 | 14.3% | 16 |
| kano.gamma.KanoGamma 1.8 | 3.3 | 12.3% | 8 |
| mz.AntiGrav 1.0 | 3.8 | 11.6% | 5 |
| Polkwane.SmashMelee 1.0 | 5.3 | 10.5% | 3 |
| alpha.BlackIce 1.0 | 5.8 | 9.2% | 2 |
| stelo.Randomness 1.0 | 7.0 | 8.5% | 1 |
| amk.superstrike.SuperStrike 0.3 | 8.0 | 5.9% | 0 |
| testantiswapgun.AntiSwap 1.0 | 9.0 | 3.9% | 0 |
| sample.Corners 1.0 | 10.0 | 2.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.1 | 92.4 | 25 / 35 | 5899 |
| 2 | 1 | 72.4 | 94.9 | 28 / 35 | 5610 |
| 3 | 1 | 72.6 | 94.9 | 27 / 35 | 5859 |
| 4 | 1 | 71.7 | 92.4 | 25 / 35 | 5620 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kawigi.mini.Coriantumr 1.1 | 47 | 87% |
| kano.gamma.KanoGamma 1.8 | 30 | 90% |
| mz.AntiGrav 1.0 | 17 | 94% |
| Polkwane.SmashMelee 1.0 | 10 | 90% |
| stelo.Randomness 1.0 | 9 | 89% |
| alpha.BlackIce 1.0 | 3 | 100% |
| amk.superstrike.SuperStrike 0.3 | 1 | 100% |

Hadur died in 35 of 140 rounds, at a mean tick of 878. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kawigi.mini.Coriantumr 1.1 | 15 | 43% | 43 |
| kano.gamma.KanoGamma 1.8 | 8 | 23% | 34 |
| alpha.BlackIce 1.0 | 4 | 11% | 10 |
| mz.AntiGrav 1.0 | 3 | 9% | 20 |
| stelo.Randomness 1.0 | 3 | 9% | 16 |
| Polkwane.SmashMelee 1.0 | 2 | 6% | 12 |
| testantiswapgun.AntiSwap 1.0 | 0 | 0% | 2 |
| amk.superstrike.SuperStrike 0.3 | 0 | 0% | 2 |

Posture (Hadur's M records, 132 rounds): 97794 melee ticks, 33467 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 56 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (132 rounds): longest scan gap while four or more were alive 56 ticks (132 rounds over 8); rounds whose longest gap at any count was over 8: 132; robots dropped as dead without a death event: 0.

Targeting waves (132 rounds): 31577 sent, 28267 reached their opponent, 5657 virtual hits (20.0% of those reached).

## Melee bench: F41

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 119 over 4 battles (29.8 per battle, most in one battle 37). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.2 | 91.3 | 92 / 140 | 1.79 | 19.7% | 19436 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 19.7% | 92 |
| eem.EvBotNG v12.8 | 2.3 | 15.0% | 27 |
| ary.Swarm 1.1 | 3.3 | 13.3% | 5 |
| lessonz.robocode.Oz 0.5.0 | 3.5 | 12.4% | 9 |
| simonton.nano.MeleeSeed 1.8 | 5.0 | 10.6% | 5 |
| shrub.Silver v048 | 6.0 | 9.3% | 1 |
| zyx.nano.Ant 1.1 | 7.0 | 7.0% | 0 |
| stelo.Mirror 1.1 | 8.3 | 5.4% | 1 |
| jsal.Jsalbot 1.0 | 8.8 | 4.9% | 0 |
| acogdev.alpha 0.2 | 10.0 | 2.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.6 | 96.5 | 26 / 35 | 5032 |
| 2 | 1 | 69.5 | 88.9 | 22 / 35 | 4708 |
| 3 | 1 | 70.2 | 91.1 | 23 / 35 | 4861 |
| 4 | 1 | 69.5 | 88.6 | 21 / 35 | 4835 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.EvBotNG v12.8 | 50 | 78% |
| lessonz.robocode.Oz 0.5.0 | 26 | 81% |
| ary.Swarm 1.1 | 22 | 82% |
| simonton.nano.MeleeSeed 1.8 | 9 | 78% |
| shrub.Silver v048 | 6 | 100% |
| jsal.Jsalbot 1.0 | 1 | 100% |

Hadur died in 48 of 140 rounds, at a mean tick of 1067. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.EvBotNG v12.8 | 17 | 35% | 60 |
| lessonz.robocode.Oz 0.5.0 | 14 | 29% | 24 |
| ary.Swarm 1.1 | 7 | 15% | 26 |
| simonton.nano.MeleeSeed 1.8 | 5 | 10% | 14 |
| shrub.Silver v048 | 2 | 4% | 9 |
| stelo.Mirror 1.1 | 2 | 4% | 3 |
| zyx.nano.Ant 1.1 | 1 | 2% | 1 |
| acogdev.alpha 0.2 | 0 | 0% | 1 |
| jsal.Jsalbot 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 133 rounds): 100350 melee ticks, 56194 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 47 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (133 rounds): longest scan gap while four or more were alive 47 ticks (133 rounds over 8); rounds whose longest gap at any count was over 8: 133; robots dropped as dead without a death event: 0.

Targeting waves (133 rounds): 32330 sent, 28996 reached their opponent, 4064 virtual hits (14.0% of those reached).

## Melee bench: F42

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 131 over 4 battles (32.8 per battle, most in one battle 37). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.1 | 93.9 | 105 / 140 | 1.55 | 21.4% | 25417 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 21.4% | 105 |
| wompi.Wallaby 5.1 | 2.0 | 15.0% | 11 |
| maribo.mini.MiniQuester 0.1 | 3.0 | 14.1% | 8 |
| ara.Shera 0.88 | 4.0 | 12.3% | 15 |
| amz.NanoClone 1.41 | 5.3 | 8.3% | 0 |
| dsw.StaticD 1.0 | 6.5 | 6.7% | 1 |
| maribo.IotaCT 1.1 | 6.8 | 6.7% | 0 |
| stelo.MirrorMicro 1.0 | 7.5 | 6.2% | 0 |
| mme.NikeEnhanced 2.0 | 9.5 | 4.8% | 0 |
| de.simpleworks.robocode.bots.swiBot 1.1 | 9.5 | 4.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.9 | 92.7 | 25 / 35 | 6444 |
| 2 | 1 | 71.9 | 93.7 | 25 / 35 | 6307 |
| 3 | 1 | 71.7 | 92.7 | 26 / 35 | 6129 |
| 4 | 1 | 72.8 | 96.5 | 29 / 35 | 6537 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| wompi.Wallaby 5.1 | 63 | 94% |
| maribo.mini.MiniQuester 0.1 | 40 | 95% |
| ara.Shera 0.88 | 8 | 38% |
| dsw.StaticD 1.0 | 2 | 50% |
| maribo.IotaCT 1.1 | 2 | 100% |
| mme.NikeEnhanced 2.0 | 1 | 100% |

Hadur died in 36 of 140 rounds, at a mean tick of 968. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| ara.Shera 0.88 | 16 | 44% | 25 |
| wompi.Wallaby 5.1 | 8 | 22% | 55 |
| maribo.mini.MiniQuester 0.1 | 7 | 19% | 40 |
| amz.NanoClone 1.41 | 2 | 6% | 3 |
| stelo.MirrorMicro 1.0 | 2 | 6% | 3 |
| dsw.StaticD 1.0 | 1 | 3% | 6 |
| de.simpleworks.robocode.bots.swiBot 1.1 | 0 | 0% | 3 |
| mme.NikeEnhanced 2.0 | 0 | 0% | 3 |
| maribo.IotaCT 1.1 | 0 | 0% | 2 |

Posture (Hadur's M records, 132 rounds): 106840 melee ticks, 37119 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 24 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (132 rounds): longest scan gap while four or more were alive 24 ticks (132 rounds over 8); rounds whose longest gap at any count was over 8: 132; robots dropped as dead without a death event: 0.

Targeting waves (132 rounds): 32807 sent, 29604 reached their opponent, 5390 virtual hits (18.2% of those reached).

## Melee bench: F43

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 3 other Robocode JVMs running (hadur.bench.MeleeRunner x3), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 107 over 4 battles (26.8 per battle, most in one battle 29). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.9 | 82.6 | 44 / 140 | 2.56 | 17.2% | 18641 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| jk.melee.Neuromancer 7.12 | 1.0 | 20.0% | 83 |
| hadur117.Hadur 3.26aa | 2.0 | 17.2% | 44 |
| brainfade.melee.Dusk 0.44 | 3.3 | 12.3% | 11 |
| dummy.micro.Sparrow 2.5 | 4.0 | 11.8% | 2 |
| wcsv.melee.EngineerMelee 0.1 | 4.8 | 11.2% | 1 |
| Krabb.akim2.Akim2 1.1b | 6.0 | 9.3% | 0 |
| mz.NanoGod 2.02 | 7.3 | 7.5% | 0 |
| jab.DiamondStealer 5 | 7.8 | 7.1% | 0 |
| cvt.Firsty 1.0 | 9.0 | 3.3% | 0 |
| sample.SittingDuck 1.0 | 10.0 | 0.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 67.7 | 82.9 | 9 / 35 | 4692 |
| 2 | 2 | 67.1 | 80.6 | 6 / 35 | 4680 |
| 3 | 2 | 67.9 | 82.5 | 13 / 35 | 4452 |
| 4 | 2 | 69.0 | 84.4 | 16 / 35 | 4817 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| jk.melee.Neuromancer 7.12 | 60 | 35% |
| brainfade.melee.Dusk 0.44 | 10 | 90% |
| dummy.micro.Sparrow 2.5 | 9 | 100% |
| wcsv.melee.EngineerMelee 0.1 | 5 | 100% |

Hadur died in 97 of 140 rounds, at a mean tick of 1376. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| jk.melee.Neuromancer 7.12 | 65 | 67% | 87 |
| dummy.micro.Sparrow 2.5 | 12 | 12% | 20 |
| brainfade.melee.Dusk 0.44 | 8 | 8% | 20 |
| wcsv.melee.EngineerMelee 0.1 | 6 | 6% | 8 |
| jab.DiamondStealer 5 | 2 | 2% | 2 |
| mz.NanoGod 2.02 | 2 | 2% | 2 |
| Krabb.akim2.Akim2 1.1b | 1 | 1% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 135 rounds): 105143 melee ticks, 104534 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 33 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (135 rounds): longest scan gap while four or more were alive 33 ticks (135 rounds over 8); rounds whose longest gap at any count was over 8: 135; robots dropped as dead without a death event: 0.

Targeting waves (135 rounds): 32304 sent, 28903 reached their opponent, 4590 virtual hits (15.9% of those reached).

## Melee bench: F44

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 4 other Robocode JVMs running (hadur.bench.MeleeRunner x4), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 109 over 4 battles (27.3 per battle, most in one battle 37). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.9 | 95.6 | 114 / 140 | 1.40 | 22.2% | 25786 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 22.2% | 114 |
| stelo.Liblix 0.3.1 | 2.0 | 15.0% | 18 |
| tzu.TheArtOfWar 1.2 | 3.0 | 13.7% | 7 |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 4.0 | 9.6% | 2 |
| jwirde.Gort 2.0 | 5.0 | 8.9% | 0 |
| wompi.Quokka 1.6 | 6.8 | 7.3% | 0 |
| stf.PanzerGeneral 0.1 | 7.0 | 6.6% | 0 |
| disan.Chair 2.2.0 | 7.3 | 6.9% | 0 |
| amk.jointstrike.JointStrike 0.2 | 9.5 | 4.9% | 0 |
| sample.Crazy 1.0 | 9.5 | 4.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.4 | 96.2 | 28 / 35 | 6082 |
| 2 | 1 | 73.8 | 97.1 | 30 / 35 | 6805 |
| 3 | 1 | 72.1 | 92.1 | 25 / 35 | 6476 |
| 4 | 1 | 73.2 | 96.8 | 31 / 35 | 6423 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| stelo.Liblix 0.3.1 | 64 | 94% |
| tzu.TheArtOfWar 1.2 | 37 | 89% |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 10 | 90% |
| jwirde.Gort 2.0 | 8 | 100% |
| stf.PanzerGeneral 0.1 | 1 | 100% |
| disan.Chair 2.2.0 | 1 | 100% |
| wompi.Quokka 1.6 | 1 | 100% |
| amk.jointstrike.JointStrike 0.2 | 1 | 100% |

Hadur died in 27 of 140 rounds, at a mean tick of 965. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| stelo.Liblix 0.3.1 | 14 | 52% | 72 |
| tzu.TheArtOfWar 1.2 | 7 | 26% | 35 |
| jwirde.Gort 2.0 | 1 | 4% | 10 |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 1 | 4% | 8 |
| wompi.Quokka 1.6 | 1 | 4% | 7 |
| disan.Chair 2.2.0 | 1 | 4% | 4 |
| stf.PanzerGeneral 0.1 | 1 | 4% | 2 |
| amk.jointstrike.JointStrike 0.2 | 0 | 0% | 1 |
| sample.Crazy 1.0 | 0 | 0% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 132 rounds): 99535 melee ticks, 37668 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 32 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (132 rounds): longest scan gap while four or more were alive 32 ticks (132 rounds over 8); rounds whose longest gap at any count was over 8: 132; robots dropped as dead without a death event: 1.

Targeting waves (132 rounds): 33151 sent, 29984 reached their opponent, 5957 virtual hits (19.9% of those reached).

## Melee bench: F45

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 4 other Robocode JVMs running (hadur.bench.MeleeRunner x4), parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 129 over 4 battles (32.3 per battle, most in one battle 35). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.5 | 90.6 | 85 / 140 | 1.84 | 20.5% | 22763 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.0 | 20.5% | 85 |
| jje.BagPuss 1.2 | 2.0 | 12.7% | 8 |
| myl.nano.Graviton 1.10 | 3.8 | 10.8% | 2 |
| sul.Lunar 1.1 | 4.0 | 10.8% | 2 |
| eem.IWillFireNoBullet v2.8 | 4.3 | 10.8% | 40 |
| fm.claire 1.7 | 6.8 | 8.8% | 0 |
| pez.mini.ChironexFleckeri 0.5 | 6.8 | 8.3% | 2 |
| hvilela.HVilela 0.9 | 7.5 | 8.3% | 1 |
| wit.Deep7 2.0 | 9.5 | 4.5% | 0 |
| abud.ThirdRobo 1.0 | 9.5 | 4.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.5 | 94.3 | 25 / 35 | 5840 |
| 2 | 1 | 70.6 | 91.1 | 23 / 35 | 5462 |
| 3 | 1 | 70.9 | 90.2 | 17 / 35 | 6098 |
| 4 | 1 | 69.3 | 87.0 | 20 / 35 | 5363 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.IWillFireNoBullet v2.8 | 40 | 53% |
| jje.BagPuss 1.2 | 21 | 90% |
| sul.Lunar 1.1 | 18 | 94% |
| myl.nano.Graviton 1.10 | 16 | 94% |
| pez.mini.ChironexFleckeri 0.5 | 7 | 86% |
| fm.claire 1.7 | 3 | 100% |
| hvilela.HVilela 0.9 | 2 | 100% |
| wit.Deep7 2.0 | 2 | 100% |

Hadur died in 55 of 140 rounds, at a mean tick of 1487. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.IWillFireNoBullet v2.8 | 22 | 40% | 0 |
| jje.BagPuss 1.2 | 15 | 27% | 42 |
| myl.nano.Graviton 1.10 | 7 | 13% | 24 |
| pez.mini.ChironexFleckeri 0.5 | 4 | 7% | 14 |
| sul.Lunar 1.1 | 3 | 5% | 39 |
| hvilela.HVilela 0.9 | 3 | 5% | 10 |
| fm.claire 1.7 | 1 | 2% | 5 |
| wit.Deep7 2.0 | 0 | 0% | 2 |
| abud.ThirdRobo 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 133 rounds): 126462 melee ticks, 58692 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 41 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (133 rounds): longest scan gap while four or more were alive 41 ticks (133 rounds over 8); rounds whose longest gap at any count was over 8: 133; robots dropped as dead without a death event: 0.

Targeting waves (133 rounds): 38354 sent, 35179 reached their opponent, 4933 virtual hits (14.0% of those reached).

## Melee bench: F46

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 4. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 68 over 4 battles (17.0 per battle, most in one battle 21). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.4 | 82.9 | 45 / 140 | 2.54 | 16.7% | 17273 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| rsalesc.melee.Medina 0.4.5 | 1.8 | 17.2% | 50 |
| kc.mini.Mirage 0.2 | 2.0 | 17.2% | 43 |
| hadur117.Hadur 3.26aa | 2.3 | 16.7% | 45 |
| mz.MicroSheep 1.0 | 4.3 | 10.1% | 0 |
| cx.Princess 1.0 | 5.3 | 9.1% | 2 |
| sadoner.killer 0.2 | 5.5 | 9.1% | 0 |
| arthord.NanoSatanMelee Beta | 7.0 | 7.8% | 0 |
| kurios.DOSexe .9a | 8.5 | 5.1% | 0 |
| jeremyreeder.collective.Prophet 5 | 8.5 | 5.1% | 0 |
| mbro.Detektor3 0.1.1 | 10.0 | 2.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 3 | 64.9 | 77.8 | 8 / 35 | 4309 |
| 2 | 2 | 68.3 | 87.6 | 17 / 35 | 4517 |
| 3 | 2 | 66.0 | 82.9 | 10 / 35 | 4186 |
| 4 | 2 | 66.2 | 83.5 | 10 / 35 | 4261 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kc.mini.Mirage 0.2 | 35 | 71% |
| rsalesc.melee.Medina 0.4.5 | 28 | 57% |
| mz.MicroSheep 1.0 | 2 | 100% |
| cx.Princess 1.0 | 1 | 100% |

Hadur died in 95 of 140 rounds, at a mean tick of 968. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kc.mini.Mirage 0.2 | 44 | 46% | 69 |
| rsalesc.melee.Medina 0.4.5 | 33 | 35% | 48 |
| cx.Princess 1.0 | 4 | 4% | 5 |
| mz.MicroSheep 1.0 | 4 | 4% | 5 |
| arthord.NanoSatanMelee Beta | 4 | 4% | 4 |
| sadoner.killer 0.2 | 3 | 3% | 5 |
| kurios.DOSexe .9a | 2 | 2% | 2 |
| jeremyreeder.collective.Prophet 5 | 1 | 1% | 2 |

Posture (Hadur's M records, 134 rounds): 104000 melee ticks, 46091 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 33 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (134 rounds): longest scan gap while four or more were alive 33 ticks (134 rounds over 8); rounds whose longest gap at any count was over 8: 134; robots dropped as dead without a death event: 0.

Targeting waves (134 rounds): 29509 sent, 26061 reached their opponent, 3614 virtual hits (13.9% of those reached).

