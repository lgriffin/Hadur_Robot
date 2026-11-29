# Bench suite: melee-census-317.txt

## Melee bench: F01

hadur117.Hadur 3.25.1hd against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 200 over 6 battles (33.3 per battle, most in one battle 39). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.2 | 87.5 | 105 / 210 | 2.12 | 18.8% | 34086 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1hd | 1.0 | 18.8% | 105 |
| voidious.Diamond 1.8.28 | 2.0 | 18.1% | 80 |
| sgp.JollyNinja 3.53 | 3.3 | 11.7% | 17 |
| simonton.nano.WeekendObsession_Melee 1.0 | 4.0 | 11.3% | 3 |
| mz.MicroGodMelee 1 | 5.3 | 9.9% | 4 |
| lorneswork.Predator 1.0 | 5.5 | 9.9% | 1 |
| adt.Ar2 1.0 | 6.8 | 7.8% | 2 |
| kawigi.sbf.FloodSonnet 0.9 | 8.0 | 5.5% | 0 |
| skm.butterfly 1.0 | 9.2 | 3.9% | 0 |
| mym.EdgeStalker 1.0 | 9.8 | 3.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.4 | 87.0 | 17 / 35 | 5850 |
| 2 | 1 | 68.3 | 86.0 | 14 / 35 | 5375 |
| 3 | 1 | 69.9 | 90.5 | 19 / 35 | 5501 |
| 4 | 1 | 68.4 | 82.9 | 17 / 35 | 5824 |
| 5 | 1 | 69.0 | 88.3 | 15 / 35 | 5708 |
| 6 | 1 | 70.4 | 90.5 | 23 / 35 | 5828 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| voidious.Diamond 1.8.28 | 115 | 62% |
| sgp.JollyNinja 3.53 | 27 | 67% |
| mz.MicroGodMelee 1 | 9 | 100% |
| lorneswork.Predator 1.0 | 5 | 80% |
| simonton.nano.WeekendObsession_Melee 1.0 | 4 | 75% |

Hadur died in 108 of 210 rounds, at a mean tick of 1236. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| voidious.Diamond 1.8.28 | 53 | 49% | 127 |
| sgp.JollyNinja 3.53 | 19 | 18% | 31 |
| lorneswork.Predator 1.0 | 9 | 8% | 14 |
| simonton.nano.WeekendObsession_Melee 1.0 | 8 | 7% | 11 |
| mz.MicroGodMelee 1 | 7 | 6% | 16 |
| adt.Ar2 1.0 | 5 | 5% | 5 |
| kawigi.sbf.FloodSonnet 0.9 | 4 | 4% | 5 |
| mym.EdgeStalker 1.0 | 1 | 1% | 1 |
2 death(s) with no robot to name.

Posture (Hadur's M records, 199 rounds): 133440 melee ticks, 223997 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 64 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (199 rounds): longest scan gap while four or more were alive 64 ticks (199 rounds over 8); rounds whose longest gap at any count was over 8: 199; robots dropped as dead without a death event: 0.

Targeting waves (199 rounds): 41797 sent, 36685 reached their opponent, 6725 virtual hits (18.3% of those reached).

## Melee bench: F02

hadur117.Hadur 3.25.1hd against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 289 over 6 battles (48.2 per battle, most in one battle 54). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.9 | 87.7 | 127 / 210 | 2.11 | 19.8% | 33380 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1hd | 1.0 | 19.8% | 127 |
| pulsar.PulsarMax 0.8.9 | 2.5 | 13.6% | 31 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 2.5 | 13.4% | 20 |
| lrem.micro.SpikeSoldier 0.4 | 4.2 | 11.5% | 3 |
| com.cohesiva.robocode.ManOwaR 1.0 | 5.2 | 9.8% | 9 |
| fnc.bandit.Bandit 5.2.0 | 6.5 | 8.3% | 0 |
| Noran.BitchingElk 0.054 | 6.7 | 7.9% | 11 |
| sch.Simone 0.3d | 7.5 | 7.1% | 8 |
| stelo.PatternRobot 1.0 | 9.0 | 4.9% | 1 |
| fullsail.SweetTea 1.1 | 10.0 | 3.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 67.8 | 78.4 | 18 / 35 | 5344 |
| 2 | 1 | 70.4 | 90.2 | 21 / 35 | 5670 |
| 3 | 1 | 69.2 | 87.6 | 17 / 35 | 5488 |
| 4 | 1 | 71.2 | 90.8 | 24 / 35 | 5839 |
| 5 | 1 | 69.1 | 85.7 | 20 / 35 | 5469 |
| 6 | 1 | 71.4 | 93.3 | 27 / 35 | 5570 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| pulsar.PulsarMax 0.8.9 | 50 | 72% |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 46 | 76% |
| com.cohesiva.robocode.ManOwaR 1.0 | 21 | 90% |
| Noran.BitchingElk 0.054 | 14 | 79% |
| lrem.micro.SpikeSoldier 0.4 | 12 | 100% |
| sch.Simone 0.3d | 11 | 82% |
| fnc.bandit.Bandit 5.2.0 | 3 | 100% |
| stelo.PatternRobot 1.0 | 2 | 100% |

Hadur died in 83 of 210 rounds, at a mean tick of 898. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pulsar.PulsarMax 0.8.9 | 24 | 29% | 56 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 16 | 19% | 55 |
| lrem.micro.SpikeSoldier 0.4 | 15 | 18% | 26 |
| com.cohesiva.robocode.ManOwaR 1.0 | 9 | 11% | 32 |
| sch.Simone 0.3d | 8 | 10% | 16 |
| Noran.BitchingElk 0.054 | 5 | 6% | 12 |
| fnc.bandit.Bandit 5.2.0 | 4 | 5% | 8 |
| fullsail.SweetTea 1.1 | 1 | 1% | 3 |
| stelo.PatternRobot 1.0 | 1 | 1% | 2 |

Posture (Hadur's M records, 198 rounds): 155149 melee ticks, 51302 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 64 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (198 rounds): longest scan gap while four or more were alive 64 ticks (198 rounds over 8); rounds whose longest gap at any count was over 8: 198; robots dropped as dead without a death event: 0.

Targeting waves (198 rounds): 53482 sent, 48577 reached their opponent, 7567 virtual hits (15.6% of those reached).

## Melee bench: F03

hadur117.Hadur 3.25.1hd against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 5 other Robocode JVMs running (hadur.bench.MeleeRunner x5), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 172 over 6 battles (28.7 per battle, most in one battle 32). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.5 | 92.6 | 168 / 210 | 1.67 | 21.1% | 40186 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1hd | 1.0 | 21.1% | 168 |
| radnor.DoctorBob 1.42 | 2.2 | 14.0% | 14 |
| vuen.Cake 2.51 | 3.2 | 12.8% | 14 |
| kawigi.nano.Lib 1.0 | 3.7 | 12.6% | 13 |
| urdos.URDOS 1.3 | 5.2 | 9.5% | 1 |
| adt.Ar1 2.1 | 5.8 | 7.9% | 1 |
| ghent.ArthurPanzergon 1.0.0 | 7.5 | 6.1% | 0 |
| oa.weak.FlyMk1 0.1 | 7.8 | 6.2% | 0 |
| de.simpleworks.robocode.bots.swiBot 1.0 | 9.2 | 4.9% | 0 |
| bwbaugh.nano.Tirunculus 0.0.0a | 9.5 | 5.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.9 | 94.3 | 30 / 35 | 6693 |
| 2 | 1 | 71.8 | 92.1 | 28 / 35 | 6939 |
| 3 | 1 | 71.3 | 91.7 | 26 / 35 | 6644 |
| 4 | 1 | 69.9 | 87.9 | 25 / 35 | 6296 |
| 5 | 1 | 72.4 | 96.8 | 30 / 35 | 6851 |
| 6 | 1 | 72.0 | 92.7 | 29 / 35 | 6763 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| vuen.Cake 2.51 | 80 | 90% |
| radnor.DoctorBob 1.42 | 54 | 100% |
| kawigi.nano.Lib 1.0 | 32 | 91% |
| urdos.URDOS 1.3 | 5 | 100% |
| ghent.ArthurPanzergon 1.0.0 | 3 | 100% |
| oa.weak.FlyMk1 0.1 | 3 | 100% |
| de.simpleworks.robocode.bots.swiBot 1.0 | 1 | 100% |

Hadur died in 43 of 210 rounds, at a mean tick of 706. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| radnor.DoctorBob 1.42 | 16 | 37% | 65 |
| vuen.Cake 2.51 | 10 | 23% | 78 |
| kawigi.nano.Lib 1.0 | 7 | 16% | 38 |
| urdos.URDOS 1.3 | 4 | 9% | 9 |
| ghent.ArthurPanzergon 1.0.0 | 2 | 5% | 7 |
| bwbaugh.nano.Tirunculus 0.0.0a | 2 | 5% | 3 |
| adt.Ar1 2.1 | 1 | 2% | 3 |
| de.simpleworks.robocode.bots.swiBot 1.0 | 0 | 0% | 3 |
| oa.weak.FlyMk1 0.1 | 0 | 0% | 2 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 198 rounds): 123222 melee ticks, 42432 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 72 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (198 rounds): longest scan gap while four or more were alive 72 ticks (198 rounds over 8); rounds whose longest gap at any count was over 8: 198; robots dropped as dead without a death event: 0.

Targeting waves (198 rounds): 35998 sent, 30939 reached their opponent, 7034 virtual hits (22.7% of those reached).

## Melee bench: F04

hadur117.Hadur 3.25.1hd against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 131 over 6 battles (21.8 per battle, most in one battle 30). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.7 | 87.2 | 51 / 210 | 2.15 | 18.6% | 37020 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 22.2% | 147 |
| hadur117.Hadur 3.25.1hd | 2.0 | 18.6% | 51 |
| apc.LeeroyJenkins2 1.0 | 3.0 | 13.7% | 7 |
| TNT.TNT 0.99.1 | 4.0 | 10.9% | 5 |
| josago.Jorgito 0.16 | 5.0 | 8.7% | 0 |
| css.Delitioner 0.11 | 6.2 | 7.0% | 0 |
| rampancy.Durandal 2.1d | 7.3 | 5.7% | 0 |
| tj.zombie1n 1.0.1 | 7.5 | 5.9% | 0 |
| spin.Bugstard 0.012b | 9.5 | 3.6% | 1 |
| sp.Nanos.Ember 1.1 | 9.5 | 3.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 69.1 | 83.8 | 6 / 35 | 6185 |
| 2 | 2 | 69.4 | 88.3 | 10 / 35 | 5754 |
| 3 | 2 | 71.3 | 91.1 | 10 / 35 | 6737 |
| 4 | 2 | 68.8 | 85.1 | 8 / 35 | 6017 |
| 5 | 2 | 69.5 | 86.3 | 6 / 35 | 6325 |
| 6 | 2 | 70.0 | 88.6 | 11 / 35 | 6002 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 125 | 20% |
| apc.LeeroyJenkins2 1.0 | 18 | 94% |
| TNT.TNT 0.99.1 | 8 | 75% |
| css.Delitioner 0.11 | 2 | 100% |
| josago.Jorgito 0.16 | 1 | 100% |

Hadur died in 160 of 210 rounds, at a mean tick of 1896. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 122 | 76% | 149 |
| apc.LeeroyJenkins2 1.0 | 15 | 9% | 29 |
| TNT.TNT 0.99.1 | 11 | 7% | 18 |
| css.Delitioner 0.11 | 4 | 3% | 8 |
| josago.Jorgito 0.16 | 4 | 3% | 4 |
| tj.zombie1n 1.0.1 | 1 | 1% | 1 |
| rampancy.Durandal 2.1d | 1 | 1% | 1 |
| spin.Bugstard 0.012b | 1 | 1% | 0 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 198 rounds): 191598 melee ticks, 202451 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 96 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (198 rounds): longest scan gap while four or more were alive 96 ticks (198 rounds over 8); rounds whose longest gap at any count was over 8: 198; robots dropped as dead without a death event: 0.

Targeting waves (198 rounds): 55667 sent, 50680 reached their opponent, 6774 virtual hits (13.4% of those reached).

## Melee bench: F05

hadur117.Hadur 3.25.1hd against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 162 over 6 battles (27.0 per battle, most in one battle 31). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.4 | 81.1 | 56 / 210 | 2.70 | 16.6% | 27450 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| cb.fire.Firestarter 2.0f | 1.3 | 17.8% | 95 |
| justin.DemonicRage 3.4 | 2.3 | 16.4% | 46 |
| hadur117.Hadur 3.25.1hd | 2.3 | 16.6% | 56 |
| wompi.Numbat 2.1 | 4.0 | 12.7% | 9 |
| axeBots.HataMoto 3.09 | 5.5 | 9.3% | 4 |
| ms.Ares 0.19 | 5.5 | 9.2% | 0 |
| supersample.SuperBoxBot 1.0 | 7.2 | 5.6% | 0 |
| davidalves.net.DuelistMicroMelee 1.4 | 8.2 | 4.8% | 0 |
| Queens_teamrobot.UltraRazor 1.0 | 9.3 | 4.0% | 0 |
| GarmBox.Oranges 1.0 | 9.3 | 3.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 3 | 65.4 | 78.7 | 6 / 35 | 4501 |
| 2 | 2 | 67.9 | 84.8 | 10 / 35 | 4854 |
| 3 | 2 | 66.7 | 81.3 | 10 / 35 | 4625 |
| 4 | 3 | 65.6 | 78.4 | 11 / 35 | 4236 |
| 5 | 2 | 67.0 | 83.8 | 10 / 35 | 4705 |
| 6 | 2 | 66.0 | 79.4 | 9 / 35 | 4529 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| cb.fire.Firestarter 2.0f | 46 | 28% |
| justin.DemonicRage 3.4 | 41 | 66% |
| wompi.Numbat 2.1 | 8 | 100% |
| axeBots.HataMoto 3.09 | 5 | 100% |
| ms.Ares 0.19 | 3 | 100% |

Hadur died in 154 of 210 rounds, at a mean tick of 1060. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| cb.fire.Firestarter 2.0f | 59 | 38% | 74 |
| justin.DemonicRage 3.4 | 45 | 29% | 69 |
| wompi.Numbat 2.1 | 31 | 20% | 40 |
| axeBots.HataMoto 3.09 | 11 | 7% | 14 |
| ms.Ares 0.19 | 5 | 3% | 8 |
| GarmBox.Oranges 1.0 | 2 | 1% | 3 |
| davidalves.net.DuelistMicroMelee 1.4 | 1 | 1% | 1 |

Posture (Hadur's M records, 202 rounds): 153175 melee ticks, 86687 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 63 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (202 rounds): longest scan gap while four or more were alive 63 ticks (202 rounds over 8); rounds whose longest gap at any count was over 8: 202; robots dropped as dead without a death event: 0.

Targeting waves (202 rounds): 45167 sent, 39938 reached their opponent, 6004 virtual hits (15.0% of those reached).

## Melee bench: F06

hadur117.Hadur 3.25.1hd against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 215 over 6 battles (35.8 per battle, most in one battle 40). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.0 | 91.3 | 141 / 210 | 1.78 | 20.4% | 34452 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1hd | 1.0 | 20.4% | 141 |
| jekl.StoneGhost 0.7 | 2.3 | 14.6% | 26 |
| origin.SleepSiphon 1.7b | 2.8 | 13.4% | 26 |
| pe.minimelee.SandboxMiniMelee 1.1 | 4.0 | 12.0% | 11 |
| mld.Wisdom 1.0 | 4.8 | 10.6% | 2 |
| gg.Wolverine 2.0 | 6.2 | 8.1% | 1 |
| ers.nano.hawk.HawkLA 3.0m | 7.0 | 7.0% | 4 |
| spinnercat.Omen 1.0 | 8.2 | 5.8% | 0 |
| DBall.NUKE 0.1 | 8.7 | 5.5% | 0 |
| sample.Fire 1.0 | 10.0 | 2.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.1 | 91.7 | 23 / 35 | 5944 |
| 2 | 1 | 70.7 | 91.1 | 24 / 35 | 5538 |
| 3 | 1 | 70.8 | 91.4 | 21 / 35 | 5693 |
| 4 | 1 | 71.9 | 92.7 | 25 / 35 | 6195 |
| 5 | 1 | 70.7 | 89.5 | 25 / 35 | 5509 |
| 6 | 1 | 70.8 | 91.4 | 23 / 35 | 5573 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| jekl.StoneGhost 0.7 | 58 | 88% |
| origin.SleepSiphon 1.7b | 48 | 92% |
| pe.minimelee.SandboxMiniMelee 1.1 | 30 | 87% |
| ers.nano.hawk.HawkLA 3.0m | 11 | 73% |
| gg.Wolverine 2.0 | 6 | 100% |
| mld.Wisdom 1.0 | 3 | 100% |
| DBall.NUKE 0.1 | 2 | 100% |
| sample.Fire 1.0 | 1 | 100% |

Hadur died in 72 of 210 rounds, at a mean tick of 879. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| jekl.StoneGhost 0.7 | 29 | 40% | 73 |
| origin.SleepSiphon 1.7b | 16 | 22% | 59 |
| pe.minimelee.SandboxMiniMelee 1.1 | 11 | 15% | 38 |
| mld.Wisdom 1.0 | 6 | 8% | 13 |
| ers.nano.hawk.HawkLA 3.0m | 5 | 7% | 16 |
| gg.Wolverine 2.0 | 2 | 3% | 5 |
| spinnercat.Omen 1.0 | 2 | 3% | 4 |
| DBall.NUKE 0.1 | 0 | 0% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 200 rounds): 150622 melee ticks, 47309 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 23 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (200 rounds): longest scan gap while four or more were alive 23 ticks (200 rounds over 8); rounds whose longest gap at any count was over 8: 200; robots dropped as dead without a death event: 0.

Targeting waves (200 rounds): 43993 sent, 38845 reached their opponent, 7488 virtual hits (19.3% of those reached).

## Melee bench: F07

hadur117.Hadur 3.25.1hd against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 161 over 6 battles (26.8 per battle, most in one battle 31). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.7 | 94.7 | 141 / 210 | 1.48 | 22.0% | 42734 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1hd | 1.0 | 22.0% | 141 |
| rsalesc.melee.Monk 0.3.6c | 2.5 | 16.2% | 26 |
| rtk.Tachikoma 1.0 | 2.5 | 16.0% | 28 |
| oog.melee.CapuletDroid 1.1 | 4.3 | 11.2% | 6 |
| franzor.Lizt 1.3.1 | 4.7 | 10.7% | 8 |
| exauge.GateKeeper 1.1.121g | 6.5 | 7.5% | 1 |
| lrem.micro.MoggFanatic 0.2 | 6.5 | 7.9% | 0 |
| skm.PateranBotlock2 1.0 | 8.0 | 4.3% | 0 |
| sample.Target 1.0 | 9.2 | 2.3% | 0 |
| drd.Dreadknoght 0.9 | 9.8 | 2.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.8 | 94.3 | 24 / 35 | 7046 |
| 2 | 1 | 73.8 | 96.2 | 26 / 35 | 7053 |
| 3 | 1 | 71.6 | 89.8 | 14 / 35 | 6574 |
| 4 | 1 | 73.8 | 93.7 | 22 / 35 | 7436 |
| 5 | 1 | 74.7 | 98.1 | 30 / 35 | 7298 |
| 6 | 1 | 74.2 | 95.9 | 25 / 35 | 7327 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rtk.Tachikoma 1.0 | 81 | 73% |
| rsalesc.melee.Monk 0.3.6c | 53 | 68% |
| franzor.Lizt 1.3.1 | 28 | 86% |
| oog.melee.CapuletDroid 1.1 | 24 | 83% |
| exauge.GateKeeper 1.1.121g | 2 | 100% |

Hadur died in 69 of 210 rounds, at a mean tick of 1444. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rtk.Tachikoma 1.0 | 34 | 49% | 91 |
| rsalesc.melee.Monk 0.3.6c | 22 | 32% | 71 |
| oog.melee.CapuletDroid 1.1 | 7 | 10% | 35 |
| franzor.Lizt 1.3.1 | 6 | 9% | 6 |
| exauge.GateKeeper 1.1.121g | 0 | 0% | 4 |
| lrem.micro.MoggFanatic 0.2 | 0 | 0% | 1 |
| skm.PateranBotlock2 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 198 rounds): 177230 melee ticks, 135186 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 31 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (198 rounds): longest scan gap while four or more were alive 31 ticks (198 rounds over 8); rounds whose longest gap at any count was over 8: 198; robots dropped as dead without a death event: 0.

Targeting waves (198 rounds): 51101 sent, 46121 reached their opponent, 8313 virtual hits (18.0% of those reached).

## Melee bench: F08

hadur117.Hadur 3.25.1hd against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 255 over 6 battles (42.5 per battle, most in one battle 46). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.6 | 92.3 | 146 / 210 | 1.70 | 20.5% | 33014 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1hd | 1.0 | 20.5% | 146 |
| tm.Yuugao 1.0 | 2.2 | 13.1% | 24 |
| shrub.Vapour v159 | 2.8 | 12.9% | 20 |
| Krabb.sliNk.Garm 0.9u | 4.2 | 10.7% | 9 |
| com.spp.robocode.MostlyHarmless 010 | 5.5 | 9.3% | 6 |
| m3thos.Eva00 1.1 | 6.0 | 8.7% | 2 |
| jwst.DAD.DarkAndDarker 1.1 | 6.3 | 8.2% | 3 |
| qualidafial.MajorDick 1.0.1 | 8.2 | 6.8% | 0 |
| SHAM.WOW 1.4 | 9.3 | 4.8% | 0 |
| zyx.nano.BacillusComma 1.0 | 9.5 | 5.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.5 | 93.3 | 24 / 35 | 5770 |
| 2 | 1 | 68.4 | 87.9 | 24 / 35 | 4583 |
| 3 | 1 | 71.8 | 96.2 | 27 / 35 | 5792 |
| 4 | 1 | 70.3 | 91.4 | 24 / 35 | 5564 |
| 5 | 1 | 71.4 | 93.3 | 25 / 35 | 5948 |
| 6 | 1 | 70.0 | 91.4 | 22 / 35 | 5357 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| tm.Yuugao 1.0 | 65 | 82% |
| shrub.Vapour v159 | 44 | 70% |
| Krabb.sliNk.Garm 0.9u | 29 | 90% |
| com.spp.robocode.MostlyHarmless 010 | 19 | 89% |
| m3thos.Eva00 1.1 | 10 | 90% |
| qualidafial.MajorDick 1.0.1 | 4 | 100% |
| jwst.DAD.DarkAndDarker 1.1 | 4 | 75% |
| SHAM.WOW 1.4 | 1 | 100% |
| zyx.nano.BacillusComma 1.0 | 1 | 100% |

Hadur died in 64 of 210 rounds, at a mean tick of 954. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| tm.Yuugao 1.0 | 18 | 28% | 68 |
| shrub.Vapour v159 | 16 | 25% | 44 |
| com.spp.robocode.MostlyHarmless 010 | 13 | 20% | 31 |
| Krabb.sliNk.Garm 0.9u | 9 | 14% | 31 |
| jwst.DAD.DarkAndDarker 1.1 | 3 | 5% | 14 |
| m3thos.Eva00 1.1 | 2 | 3% | 11 |
| SHAM.WOW 1.4 | 2 | 3% | 5 |
| qualidafial.MajorDick 1.0.1 | 1 | 2% | 2 |
| zyx.nano.BacillusComma 1.0 | 0 | 0% | 2 |

Posture (Hadur's M records, 200 rounds): 147840 melee ticks, 49857 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 56 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (200 rounds): longest scan gap while four or more were alive 56 ticks (200 rounds over 8); rounds whose longest gap at any count was over 8: 200; robots dropped as dead without a death event: 1.

Targeting waves (200 rounds): 46495 sent, 41347 reached their opponent, 6715 virtual hits (16.2% of those reached).

## Melee bench: F09

hadur117.Hadur 3.25.1hd against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 196 over 6 battles (32.7 per battle, most in one battle 39). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.0 | 81.5 | 84 / 210 | 2.66 | 16.9% | 24573 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1hd | 1.3 | 16.9% | 84 |
| positive.Portia 1.26e | 1.7 | 16.5% | 81 |
| kc.micro.Figment 1.0 | 3.0 | 14.0% | 23 |
| yagami.Tidus 0.11 | 4.8 | 10.2% | 3 |
| pedersen.Grishnakh 1.0 | 5.0 | 9.8% | 11 |
| mc2.enemy.Original 0.9 | 5.5 | 9.3% | 5 |
| dft.Calliope 5.6 | 6.8 | 7.5% | 3 |
| step.nanoPri 1.0 | 7.8 | 6.3% | 0 |
| rdm.Dueler 0.4x | 9.3 | 4.8% | 0 |
| robar.nano.Assertive_Melee 0.2 | 9.7 | 4.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.9 | 91.4 | 17 / 35 | 4479 |
| 2 | 1 | 66.8 | 82.2 | 14 / 35 | 4334 |
| 3 | 1 | 66.1 | 80.3 | 16 / 35 | 3897 |
| 4 | 2 | 67.0 | 82.9 | 17 / 35 | 4245 |
| 5 | 2 | 63.5 | 75.6 | 10 / 35 | 3909 |
| 6 | 1 | 63.9 | 76.8 | 10 / 35 | 3709 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| positive.Portia 1.26e | 54 | 52% |
| kc.micro.Figment 1.0 | 38 | 84% |
| pedersen.Grishnakh 1.0 | 13 | 62% |
| yagami.Tidus 0.11 | 12 | 75% |
| mc2.enemy.Original 0.9 | 4 | 100% |
| dft.Calliope 5.6 | 3 | 67% |
| step.nanoPri 1.0 | 1 | 100% |

Hadur died in 126 of 210 rounds, at a mean tick of 823. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| positive.Portia 1.26e | 49 | 39% | 82 |
| kc.micro.Figment 1.0 | 23 | 18% | 45 |
| yagami.Tidus 0.11 | 16 | 13% | 23 |
| mc2.enemy.Original 0.9 | 15 | 12% | 22 |
| pedersen.Grishnakh 1.0 | 10 | 8% | 17 |
| dft.Calliope 5.6 | 4 | 3% | 10 |
| step.nanoPri 1.0 | 4 | 3% | 6 |
| robar.nano.Assertive_Melee 0.2 | 3 | 2% | 3 |
| rdm.Dueler 0.4x | 2 | 2% | 2 |

Posture (Hadur's M records, 199 rounds): 144023 melee ticks, 57564 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 62 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (199 rounds): longest scan gap while four or more were alive 62 ticks (199 rounds over 8); rounds whose longest gap at any count was over 8: 199; robots dropped as dead without a death event: 0.

Targeting waves (199 rounds): 45716 sent, 40766 reached their opponent, 5547 virtual hits (13.6% of those reached).

## Melee bench: F10

hadur117.Hadur 3.25.1hd against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 222 over 6 battles (37.0 per battle, most in one battle 45). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.2 | 96.3 | 175 / 210 | 1.33 | 21.5% | 36860 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1hd | 1.0 | 21.5% | 175 |
| DTF.Kludgy 1.2b | 2.2 | 13.7% | 20 |
| ejb.Polaris 1.0.1 | 3.3 | 12.8% | 6 |
| ne.Chimera 1.2 | 3.5 | 12.8% | 5 |
| vStar.RAFzilla 2.15 | 5.3 | 10.0% | 1 |
| tvv.micro.Antares 1.1.1 | 5.7 | 9.7% | 3 |
| kurios.DOSexe .9b | 7.5 | 5.3% | 0 |
| sam.Samspin 1.0 | 8.0 | 5.4% | 0 |
| Grystrion.RandomTrackerNOREV 1.0 | 8.5 | 5.0% | 0 |
| donjezza.Muncho 1.0 | 10.0 | 3.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.2 | 98.7 | 33 / 35 | 6361 |
| 2 | 1 | 71.8 | 95.2 | 26 / 35 | 6126 |
| 3 | 1 | 72.6 | 97.1 | 31 / 35 | 6172 |
| 4 | 1 | 72.5 | 97.1 | 30 / 35 | 6056 |
| 5 | 1 | 71.8 | 94.6 | 27 / 35 | 6046 |
| 6 | 1 | 71.5 | 94.9 | 28 / 35 | 6099 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| DTF.Kludgy 1.2b | 61 | 80% |
| ejb.Polaris 1.0.1 | 48 | 100% |
| ne.Chimera 1.2 | 38 | 95% |
| vStar.RAFzilla 2.15 | 22 | 95% |
| tvv.micro.Antares 1.1.1 | 15 | 100% |
| kurios.DOSexe .9b | 3 | 100% |
| donjezza.Muncho 1.0 | 2 | 100% |
| sam.Samspin 1.0 | 1 | 100% |

Hadur died in 35 of 210 rounds, at a mean tick of 902. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| DTF.Kludgy 1.2b | 20 | 57% | 62 |
| ne.Chimera 1.2 | 11 | 31% | 44 |
| ejb.Polaris 1.0.1 | 2 | 6% | 52 |
| vStar.RAFzilla 2.15 | 1 | 3% | 19 |
| tvv.micro.Antares 1.1.1 | 1 | 3% | 15 |
| kurios.DOSexe .9b | 0 | 0% | 7 |
| Grystrion.RandomTrackerNOREV 1.0 | 0 | 0% | 5 |
| donjezza.Muncho 1.0 | 0 | 0% | 2 |
| sam.Samspin 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 198 rounds): 140558 melee ticks, 60593 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 78 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (198 rounds): longest scan gap while four or more were alive 78 ticks (198 rounds over 8); rounds whose longest gap at any count was over 8: 198; robots dropped as dead without a death event: 0.

Targeting waves (198 rounds): 43916 sent, 38938 reached their opponent, 6402 virtual hits (16.4% of those reached).

## Melee bench: F11

hadur117.Hadur 3.25.1hd against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 232 over 6 battles (38.7 per battle, most in one battle 52). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.0 | 82.0 | 89 / 210 | 2.62 | 17.0% | 25489 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1hd | 1.3 | 17.0% | 89 |
| rz.Aleph 0.34 | 1.7 | 16.5% | 69 |
| cx.mini.Nimrod 0.55 | 3.0 | 12.6% | 17 |
| djc.DynaBot 0.1.1 | 4.2 | 10.5% | 12 |
| rdt199.Warlord 0.73 | 5.8 | 9.0% | 11 |
| br2.MobyDickBot 1.6 | 6.2 | 8.7% | 8 |
| uji.YellohFellah 1.0 | 6.8 | 8.4% | 4 |
| KiraNL.Chupacabra 0.4 | 7.2 | 7.6% | 0 |
| jeremyreeder.Vincent 2011.12.09 | 9.0 | 5.3% | 0 |
| stelo.MirrorNano 1.3 | 9.8 | 4.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 67.0 | 86.7 | 17 / 35 | 4265 |
| 2 | 2 | 65.4 | 80.3 | 14 / 35 | 4008 |
| 3 | 2 | 65.4 | 80.6 | 14 / 35 | 4214 |
| 4 | 1 | 64.8 | 77.8 | 12 / 35 | 4308 |
| 5 | 1 | 66.9 | 83.8 | 17 / 35 | 4243 |
| 6 | 1 | 66.3 | 82.5 | 15 / 35 | 4451 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rz.Aleph 0.34 | 54 | 67% |
| cx.mini.Nimrod 0.55 | 19 | 74% |
| br2.MobyDickBot 1.6 | 14 | 86% |
| uji.YellohFellah 1.0 | 11 | 73% |
| djc.DynaBot 0.1.1 | 10 | 80% |
| rdt199.Warlord 0.73 | 9 | 67% |
| KiraNL.Chupacabra 0.4 | 3 | 100% |
| stelo.MirrorNano 1.3 | 1 | 100% |
| jeremyreeder.Vincent 2011.12.09 | 1 | 100% |

Hadur died in 121 of 210 rounds, at a mean tick of 795. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rz.Aleph 0.34 | 53 | 44% | 94 |
| cx.mini.Nimrod 0.55 | 21 | 17% | 31 |
| rdt199.Warlord 0.73 | 14 | 12% | 20 |
| djc.DynaBot 0.1.1 | 11 | 9% | 23 |
| uji.YellohFellah 1.0 | 7 | 6% | 17 |
| KiraNL.Chupacabra 0.4 | 7 | 6% | 9 |
| br2.MobyDickBot 1.6 | 6 | 5% | 12 |
| stelo.MirrorNano 1.3 | 2 | 2% | 2 |
| jeremyreeder.Vincent 2011.12.09 | 0 | 0% | 2 |

Posture (Hadur's M records, 199 rounds): 150360 melee ticks, 37632 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 47 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (199 rounds): longest scan gap while four or more were alive 47 ticks (199 rounds over 8); rounds whose longest gap at any count was over 8: 199; robots dropped as dead without a death event: 0.

Targeting waves (199 rounds): 47597 sent, 42456 reached their opponent, 5243 virtual hits (12.3% of those reached).

## Melee bench: F12

hadur117.Hadur 3.25.1hd against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 222 over 6 battles (37.0 per battle, most in one battle 43). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.5 | 87.4 | 129 / 210 | 2.14 | 18.7% | 26566 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1hd | 1.0 | 18.7% | 129 |
| bts.wiki.RipCurl 0.9b | 2.7 | 13.9% | 24 |
| nat.PallasHawk 1.0 | 3.2 | 12.8% | 24 |
| darkcanuck.Leon 1.01 | 3.2 | 12.7% | 23 |
| brainfade.melee.Genghis 0.36 | 5.0 | 10.3% | 10 |
| jrm.Test0 1.0 | 6.0 | 8.6% | 0 |
| cs.sheldor.Talon 1.1 | 7.2 | 6.6% | 0 |
| jp.Perpy 16.0 | 8.0 | 6.1% | 0 |
| stuff.Vlad 0.1 | 8.8 | 5.7% | 0 |
| jaybot.bots.Oddball 4.0 | 10.0 | 4.7% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.6 | 90.8 | 25 / 35 | 4416 |
| 2 | 1 | 68.8 | 91.1 | 21 / 35 | 4247 |
| 3 | 1 | 67.6 | 83.8 | 18 / 35 | 4596 |
| 4 | 1 | 68.5 | 86.7 | 23 / 35 | 4387 |
| 5 | 1 | 67.0 | 83.2 | 18 / 35 | 4303 |
| 6 | 1 | 69.1 | 88.6 | 24 / 35 | 4617 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| bts.wiki.RipCurl 0.9b | 53 | 91% |
| nat.PallasHawk 1.0 | 42 | 76% |
| darkcanuck.Leon 1.01 | 32 | 84% |
| brainfade.melee.Genghis 0.36 | 11 | 73% |
| stuff.Vlad 0.1 | 5 | 100% |
| jaybot.bots.Oddball 4.0 | 3 | 100% |
| cs.sheldor.Talon 1.1 | 3 | 100% |
| jrm.Test0 1.0 | 3 | 100% |

Hadur died in 81 of 210 rounds, at a mean tick of 637. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| nat.PallasHawk 1.0 | 18 | 22% | 54 |
| darkcanuck.Leon 1.01 | 17 | 21% | 52 |
| bts.wiki.RipCurl 0.9b | 16 | 20% | 48 |
| brainfade.melee.Genghis 0.36 | 15 | 19% | 26 |
| jp.Perpy 16.0 | 5 | 6% | 7 |
| jrm.Test0 1.0 | 4 | 5% | 6 |
| cs.sheldor.Talon 1.1 | 3 | 4% | 8 |
| stuff.Vlad 0.1 | 2 | 2% | 6 |
| jaybot.bots.Oddball 4.0 | 1 | 1% | 3 |

Posture (Hadur's M records, 199 rounds): 124734 melee ticks, 36742 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 40 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (199 rounds): longest scan gap while four or more were alive 40 ticks (199 rounds over 8); rounds whose longest gap at any count was over 8: 199; robots dropped as dead without a death event: 0.

Targeting waves (199 rounds): 41540 sent, 36325 reached their opponent, 5669 virtual hits (15.6% of those reached).

## Melee bench: F13

hadur117.Hadur 3.25.1hd against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 5 other Robocode JVMs running (hadur.bench.MeleeRunner x5), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 173 over 6 battles (28.8 per battle, most in one battle 36). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.7 | 85.9 | 86 / 210 | 2.27 | 17.6% | 29015 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1hd | 1.5 | 17.6% | 86 |
| ags.Glacier 0.2.11 | 2.2 | 16.4% | 44 |
| mn.Combat 3.25.0 | 2.3 | 16.5% | 64 |
| shinh.Entangled 0.3 | 4.3 | 11.4% | 10 |
| gh.micro.Gruweltje 0.7 | 4.7 | 11.0% | 5 |
| apc.Colossus2 0.17 | 6.0 | 8.1% | 0 |
| stelo.Wang 1.0 | 7.2 | 6.6% | 1 |
| maribo.FollowFire 1 | 8.0 | 5.1% | 0 |
| ayk.WallHugger 1.0 | 8.8 | 4.3% | 0 |
| sample.Tracker 1.0 | 10.0 | 3.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 3 | 65.3 | 80.6 | 10 / 35 | 4173 |
| 2 | 1 | 69.5 | 89.2 | 19 / 35 | 5363 |
| 3 | 2 | 67.1 | 85.1 | 10 / 35 | 4777 |
| 4 | 1 | 67.1 | 86.0 | 12 / 35 | 4560 |
| 5 | 1 | 68.1 | 85.4 | 15 / 35 | 5045 |
| 6 | 1 | 69.3 | 89.2 | 20 / 35 | 5097 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| mn.Combat 3.25.0 | 54 | 67% |
| ags.Glacier 0.2.11 | 51 | 63% |
| shinh.Entangled 0.3 | 12 | 83% |
| gh.micro.Gruweltje 0.7 | 8 | 75% |
| apc.Colossus2 0.17 | 1 | 100% |
| stelo.Wang 1.0 | 1 | 100% |

Hadur died in 124 of 210 rounds, at a mean tick of 866. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| ags.Glacier 0.2.11 | 54 | 44% | 79 |
| mn.Combat 3.25.0 | 36 | 29% | 74 |
| shinh.Entangled 0.3 | 20 | 16% | 30 |
| gh.micro.Gruweltje 0.7 | 6 | 5% | 15 |
| stelo.Wang 1.0 | 4 | 3% | 6 |
| apc.Colossus2 0.17 | 2 | 2% | 3 |
| maribo.FollowFire 1 | 2 | 2% | 2 |

Posture (Hadur's M records, 202 rounds): 150914 melee ticks, 63625 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 48 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (202 rounds): longest scan gap while four or more were alive 48 ticks (202 rounds over 8); rounds whose longest gap at any count was over 8: 202; robots dropped as dead without a death event: 0.

Targeting waves (202 rounds): 41894 sent, 36536 reached their opponent, 5349 virtual hits (14.6% of those reached).

## Melee bench: F14

hadur117.Hadur 3.25.1hd against 8 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 277 over 6 battles (46.2 per battle, most in one battle 51). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.4 | 96.8 | 186 / 210 | 1.26 | 24.6% | 39142 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1hd | 1.0 | 24.6% | 186 |
| simonton.micro.Sprout 1.1.3 | 2.0 | 16.4% | 15 |
| sanyi.mikrobi.Roberto 1.0 | 3.7 | 10.8% | 3 |
| Lo_Ian.Gandalf_V4 4.0 | 3.8 | 10.9% | 1 |
| co.edu.usb.rc.LidisTron 1.0 | 4.7 | 10.2% | 0 |
| dmh.robocode.robot.RedDwarf 0.4 | 6.3 | 9.2% | 0 |
| sheldor.micro.PointInLineRRAL 1.0 | 6.5 | 8.9% | 5 |
| pa.Improved 1.0 | 8.0 | 7.3% | 0 |
| sample.TrackFire 1.0 | 9.0 | 1.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.2 | 95.0 | 32 / 35 | 6528 |
| 2 | 1 | 72.7 | 96.1 | 28 / 35 | 6394 |
| 3 | 1 | 72.7 | 96.1 | 30 / 35 | 6224 |
| 4 | 1 | 73.9 | 98.9 | 32 / 35 | 6673 |
| 5 | 1 | 73.5 | 97.1 | 32 / 35 | 6470 |
| 6 | 1 | 74.1 | 97.5 | 32 / 35 | 6853 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| simonton.micro.Sprout 1.1.3 | 119 | 94% |
| sanyi.mikrobi.Roberto 1.0 | 30 | 93% |
| sheldor.micro.PointInLineRRAL 1.0 | 15 | 93% |
| co.edu.usb.rc.LidisTron 1.0 | 14 | 100% |
| Lo_Ian.Gandalf_V4 4.0 | 10 | 90% |
| pa.Improved 1.0 | 5 | 100% |
| dmh.robocode.robot.RedDwarf 0.4 | 4 | 100% |

Hadur died in 24 of 210 rounds, at a mean tick of 764. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| simonton.micro.Sprout 1.1.3 | 11 | 46% | 109 |
| co.edu.usb.rc.LidisTron 1.0 | 4 | 17% | 15 |
| sanyi.mikrobi.Roberto 1.0 | 3 | 13% | 34 |
| sheldor.micro.PointInLineRRAL 1.0 | 2 | 8% | 21 |
| Lo_Ian.Gandalf_V4 4.0 | 2 | 8% | 16 |
| dmh.robocode.robot.RedDwarf 0.4 | 2 | 8% | 7 |
| pa.Improved 1.0 | 0 | 0% | 4 |

Posture (Hadur's M records, 198 rounds): 121056 melee ticks, 51576 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 40 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (198 rounds): longest scan gap while four or more were alive 40 ticks (198 rounds over 8); rounds whose longest gap at any count was over 8: 198; robots dropped as dead without a death event: 0.

Targeting waves (198 rounds): 35035 sent, 30784 reached their opponent, 7074 virtual hits (23.0% of those reached).

## Melee bench: F15

hadur117.Hadur 3.25.1hd against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 251 over 6 battles (41.8 per battle, most in one battle 46). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.9 | 90.7 | 145 / 210 | 1.84 | 20.6% | 34993 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1hd | 1.0 | 20.6% | 145 |
| kawigi.micro.Shiz 1.1 | 2.5 | 13.1% | 21 |
| emp.Yngwie 1.11 | 3.2 | 12.6% | 27 |
| mld.DustBunny 3.8 | 3.5 | 12.4% | 5 |
| cb.nano.Insomnia 1.0 | 5.0 | 10.5% | 5 |
| kawigi.robot.Girl 1.2 | 6.2 | 8.7% | 7 |
| Grystrion.TrackerWO 1.0 | 7.3 | 6.8% | 0 |
| lambdaxy.TBot 0.1 | 7.3 | 6.8% | 0 |
| divineomega.TrialBot 0.003 | 9.3 | 4.3% | 0 |
| com.cgarias.rc.AdvancedTrackerII 1.0 | 9.7 | 4.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.2 | 93.0 | 26 / 35 | 6201 |
| 2 | 1 | 69.4 | 86.7 | 20 / 35 | 5785 |
| 3 | 1 | 71.8 | 93.0 | 25 / 35 | 5997 |
| 4 | 1 | 71.9 | 93.7 | 27 / 35 | 6132 |
| 5 | 1 | 69.7 | 87.9 | 22 / 35 | 5325 |
| 6 | 1 | 70.6 | 89.8 | 25 / 35 | 5553 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| emp.Yngwie 1.11 | 61 | 87% |
| kawigi.micro.Shiz 1.1 | 41 | 95% |
| mld.DustBunny 3.8 | 29 | 97% |
| kawigi.robot.Girl 1.2 | 18 | 78% |
| cb.nano.Insomnia 1.0 | 11 | 82% |
| lambdaxy.TBot 0.1 | 1 | 100% |
| divineomega.TrialBot 0.003 | 1 | 100% |

Hadur died in 65 of 210 rounds, at a mean tick of 889. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| emp.Yngwie 1.11 | 17 | 26% | 80 |
| mld.DustBunny 3.8 | 14 | 22% | 44 |
| kawigi.micro.Shiz 1.1 | 12 | 18% | 38 |
| cb.nano.Insomnia 1.0 | 10 | 15% | 16 |
| kawigi.robot.Girl 1.2 | 8 | 12% | 14 |
| divineomega.TrialBot 0.003 | 2 | 3% | 9 |
| lambdaxy.TBot 0.1 | 1 | 2% | 6 |
| Grystrion.TrackerWO 1.0 | 1 | 2% | 2 |
| com.cgarias.rc.AdvancedTrackerII 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 200 rounds): 155692 melee ticks, 57614 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 50 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (200 rounds): longest scan gap while four or more were alive 50 ticks (200 rounds over 8); rounds whose longest gap at any count was over 8: 200; robots dropped as dead without a death event: 0.

Targeting waves (200 rounds): 49937 sent, 44959 reached their opponent, 6651 virtual hits (14.8% of those reached).

## Melee bench: F16

hadur117.Hadur 3.25.1hd against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 187 over 6 battles (31.2 per battle, most in one battle 34). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.9 | 92.2 | 158 / 210 | 1.70 | 21.2% | 36518 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1hd | 1.0 | 21.2% | 158 |
| gh.Griezel 0.5.2 | 2.0 | 15.8% | 27 |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 3.2 | 13.1% | 4 |
| techdude.forest.FlamingForest 1.1 | 3.8 | 11.0% | 15 |
| bvh.fnr.Fenrir 0.36l | 5.0 | 9.4% | 2 |
| tvv.nano.Polaris 1.2 | 6.2 | 8.1% | 2 |
| stelo.IntrinsicVolatility 1.4 | 6.8 | 7.4% | 2 |
| asd.Cthulhu 1.3 | 8.7 | 4.7% | 0 |
| repositorio.NanoStep 1.0 | 8.8 | 4.7% | 0 |
| divineomega.DivineBot 1.9.4.5 | 9.5 | 4.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.5 | 93.7 | 28 / 35 | 6227 |
| 2 | 1 | 70.4 | 87.9 | 24 / 35 | 5504 |
| 3 | 1 | 71.4 | 90.2 | 24 / 35 | 6097 |
| 4 | 1 | 72.3 | 93.7 | 26 / 35 | 6339 |
| 5 | 1 | 71.9 | 94.0 | 26 / 35 | 6038 |
| 6 | 1 | 72.7 | 94.0 | 30 / 35 | 6313 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| gh.Griezel 0.5.2 | 95 | 94% |
| techdude.forest.FlamingForest 1.1 | 39 | 90% |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 20 | 100% |
| bvh.fnr.Fenrir 0.36l | 9 | 89% |
| divineomega.DivineBot 1.9.4.5 | 3 | 100% |
| stelo.IntrinsicVolatility 1.4 | 2 | 100% |
| tvv.nano.Polaris 1.2 | 1 | 100% |

Hadur died in 52 of 210 rounds, at a mean tick of 891. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| gh.Griezel 0.5.2 | 15 | 29% | 99 |
| bvh.fnr.Fenrir 0.36l | 13 | 25% | 17 |
| techdude.forest.FlamingForest 1.1 | 12 | 23% | 42 |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 6 | 12% | 27 |
| stelo.IntrinsicVolatility 1.4 | 2 | 4% | 6 |
| asd.Cthulhu 1.3 | 2 | 4% | 4 |
| divineomega.DivineBot 1.9.4.5 | 1 | 2% | 7 |
| tvv.nano.Polaris 1.2 | 1 | 2% | 5 |
| repositorio.NanoStep 1.0 | 0 | 0% | 2 |

Posture (Hadur's M records, 199 rounds): 170732 melee ticks, 85707 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 660 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (199 rounds): longest scan gap while four or more were alive 146 ticks (199 rounds over 8); rounds whose longest gap at any count was over 8: 199; robots dropped as dead without a death event: 0.

Targeting waves (199 rounds): 53499 sent, 48558 reached their opponent, 7175 virtual hits (14.8% of those reached).

## Melee bench: F17

hadur117.Hadur 3.25.1hd against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 5 other Robocode JVMs running (hadur.bench.MeleeRunner x5), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 198 over 6 battles (33.0 per battle, most in one battle 38). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.2 | 89.2 | 137 / 210 | 1.98 | 20.7% | 38261 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1hd | 1.0 | 20.7% | 137 |
| et.Predator 1.8 | 2.3 | 13.5% | 17 |
| oog.melee.Mercutio 1.0 | 2.7 | 13.5% | 31 |
| cx.BlestPain 1.41 | 4.2 | 11.7% | 19 |
| ahf.NanoAndrew .4 | 5.8 | 9.3% | 3 |
| maribo.melee.BMV 0.1 | 5.8 | 9.0% | 2 |
| nic.Nicator 2.4 | 6.2 | 8.8% | 2 |
| edu.otg.spr.TheTeacher 1.2 | 8.2 | 5.8% | 0 |
| tex.Longbot 0.4 | 8.8 | 5.1% | 0 |
| goblin.Bender 2.4 | 10.0 | 2.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.7 | 84.8 | 18 / 35 | 6141 |
| 2 | 1 | 71.8 | 88.6 | 24 / 35 | 6745 |
| 3 | 1 | 71.1 | 88.9 | 21 / 35 | 6550 |
| 4 | 1 | 71.1 | 88.3 | 25 / 35 | 6327 |
| 5 | 1 | 72.5 | 94.6 | 27 / 35 | 6347 |
| 6 | 1 | 71.0 | 89.8 | 22 / 35 | 6151 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| oog.melee.Mercutio 1.0 | 67 | 82% |
| et.Predator 1.8 | 50 | 84% |
| cx.BlestPain 1.41 | 30 | 83% |
| maribo.melee.BMV 0.1 | 5 | 100% |
| ahf.NanoAndrew .4 | 4 | 100% |
| edu.otg.spr.TheTeacher 1.2 | 4 | 100% |
| nic.Nicator 2.4 | 2 | 100% |

Hadur died in 74 of 210 rounds, at a mean tick of 867. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| et.Predator 1.8 | 22 | 30% | 61 |
| oog.melee.Mercutio 1.0 | 20 | 27% | 66 |
| cx.BlestPain 1.41 | 13 | 18% | 42 |
| maribo.melee.BMV 0.1 | 8 | 11% | 14 |
| ahf.NanoAndrew .4 | 6 | 8% | 13 |
| nic.Nicator 2.4 | 3 | 4% | 5 |
| tex.Longbot 0.4 | 1 | 1% | 3 |
| edu.otg.spr.TheTeacher 1.2 | 0 | 0% | 5 |
| goblin.Bender 2.4 | 0 | 0% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 200 rounds): 155198 melee ticks, 88102 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 56 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (200 rounds): longest scan gap while four or more were alive 56 ticks (200 rounds over 8); rounds whose longest gap at any count was over 8: 200; robots dropped as dead without a death event: 0.

Targeting waves (200 rounds): 49576 sent, 44563 reached their opponent, 8360 virtual hits (18.8% of those reached).

## Melee bench: F18

hadur117.Hadur 3.25.1hd against 8 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 258 over 6 battles (43.0 per battle, most in one battle 51). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.1 | 93.3 | 161 / 210 | 1.53 | 23.0% | 31651 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1hd | 1.0 | 23.0% | 161 |
| agd.Mooserwirt2 2.7 | 2.2 | 13.7% | 19 |
| uji.DBH 1.1 | 2.8 | 12.8% | 13 |
| ratosh.Nobo 0.21 | 5.2 | 10.6% | 4 |
| sigterm.Sigterm 1.0 | 5.5 | 10.2% | 4 |
| spinnercat.Robovirus 2.718 | 5.7 | 9.4% | 5 |
| kawigi.mini.Fhqwhgads 1.1 | 5.8 | 9.1% | 3 |
| WarfaJibril.Jibril_Warfa_Andromeda 1.11 | 8.0 | 6.1% | 1 |
| stelo.WangRobot 1.0 | 8.8 | 5.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.7 | 88.9 | 23 / 35 | 5220 |
| 2 | 1 | 70.7 | 91.8 | 25 / 35 | 5081 |
| 3 | 1 | 70.3 | 92.5 | 26 / 35 | 4849 |
| 4 | 1 | 72.5 | 98.2 | 30 / 35 | 5444 |
| 5 | 1 | 71.5 | 93.2 | 29 / 35 | 5462 |
| 6 | 1 | 72.0 | 95.4 | 28 / 35 | 5595 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| uji.DBH 1.1 | 55 | 85% |
| agd.Mooserwirt2 2.7 | 50 | 88% |
| sigterm.Sigterm 1.0 | 34 | 94% |
| ratosh.Nobo 0.21 | 19 | 95% |
| kawigi.mini.Fhqwhgads 1.1 | 9 | 89% |
| spinnercat.Robovirus 2.718 | 8 | 63% |
| stelo.WangRobot 1.0 | 6 | 100% |
| WarfaJibril.Jibril_Warfa_Andromeda 1.11 | 1 | 100% |

Hadur died in 49 of 210 rounds, at a mean tick of 799. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| agd.Mooserwirt2 2.7 | 17 | 35% | 54 |
| uji.DBH 1.1 | 12 | 24% | 41 |
| ratosh.Nobo 0.21 | 7 | 14% | 35 |
| kawigi.mini.Fhqwhgads 1.1 | 5 | 10% | 27 |
| spinnercat.Robovirus 2.718 | 4 | 8% | 12 |
| sigterm.Sigterm 1.0 | 2 | 4% | 23 |
| stelo.WangRobot 1.0 | 1 | 2% | 8 |
| WarfaJibril.Jibril_Warfa_Andromeda 1.11 | 1 | 2% | 6 |

Posture (Hadur's M records, 198 rounds): 124768 melee ticks, 51569 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 60 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (198 rounds): longest scan gap while four or more were alive 60 ticks (198 rounds over 8); rounds whose longest gap at any count was over 8: 198; robots dropped as dead without a death event: 0.

Targeting waves (198 rounds): 37859 sent, 33316 reached their opponent, 6730 virtual hits (20.2% of those reached).

## Melee bench: F19

hadur117.Hadur 3.25.1hd against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 3 other Robocode JVMs running (hadur.bench.MeleeRunner x3), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 221 over 6 battles (36.8 per battle, most in one battle 41). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.3 | 99.0 | 201 / 210 | 1.09 | 23.2% | 40272 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1hd | 1.0 | 23.2% | 201 |
| davidalves.net.DuelistMiniMelee 1.2 | 2.0 | 15.0% | 4 |
| mld.Infinity 2.2 | 3.7 | 11.7% | 1 |
| krillr.mini.JointStrike 2.0.0 | 4.0 | 11.7% | 2 |
| erdnis.Rover 0.3 | 4.5 | 10.3% | 2 |
| patson.PatsonTestBot 1.0 | 6.3 | 7.8% | 0 |
| mbh.Mbh 0.1 | 6.7 | 7.5% | 0 |
| pac.ABC 2.1 | 8.2 | 6.4% | 0 |
| pbg.R2D2 1.0 | 8.7 | 5.3% | 0 |
| pedersen.Moron 2.0 | 10.0 | 1.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.7 | 98.7 | 33 / 35 | 6882 |
| 2 | 1 | 73.7 | 97.8 | 33 / 35 | 6507 |
| 3 | 1 | 74.9 | 99.7 | 34 / 35 | 7020 |
| 4 | 1 | 74.6 | 99.4 | 34 / 35 | 6735 |
| 5 | 1 | 74.4 | 99.7 | 34 / 35 | 6603 |
| 6 | 1 | 73.9 | 98.7 | 33 / 35 | 6525 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| davidalves.net.DuelistMiniMelee 1.2 | 125 | 100% |
| krillr.mini.JointStrike 2.0.0 | 31 | 97% |
| mld.Infinity 2.2 | 22 | 100% |
| erdnis.Rover 0.3 | 13 | 85% |
| patson.PatsonTestBot 1.0 | 6 | 100% |
| pac.ABC 2.1 | 5 | 100% |
| mbh.Mbh 0.1 | 2 | 100% |

Hadur died in 9 of 210 rounds, at a mean tick of 731. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| krillr.mini.JointStrike 2.0.0 | 3 | 33% | 38 |
| erdnis.Rover 0.3 | 3 | 33% | 23 |
| davidalves.net.DuelistMiniMelee 1.2 | 1 | 11% | 66 |
| patson.PatsonTestBot 1.0 | 1 | 11% | 16 |
| mbh.Mbh 0.1 | 1 | 11% | 16 |
| mld.Infinity 2.2 | 0 | 0% | 24 |
| pac.ABC 2.1 | 0 | 0% | 12 |
| pbg.R2D2 1.0 | 0 | 0% | 7 |

Posture (Hadur's M records, 198 rounds): 124471 melee ticks, 45712 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 80 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (198 rounds): longest scan gap while four or more were alive 80 ticks (198 rounds over 8); rounds whose longest gap at any count was over 8: 198; robots dropped as dead without a death event: 1.

Targeting waves (198 rounds): 40357 sent, 35388 reached their opponent, 7354 virtual hits (20.8% of those reached).

## Melee bench: F20

hadur117.Hadur 3.25.1hd against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 190 over 6 battles (31.7 per battle, most in one battle 34). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.4 | 95.7 | 175 / 210 | 1.39 | 22.7% | 41364 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1hd | 1.0 | 22.7% | 175 |
| trm.Wrekt 1.1.6.f | 2.0 | 14.4% | 16 |
| fwb.Nine 1.0.1 | 3.0 | 12.1% | 7 |
| catcat20.Rabbit 0.001 | 4.7 | 10.4% | 10 |
| nz.jdc.nano.GridFu 1.0 | 4.7 | 10.7% | 1 |
| m3thos.mini.Eva01 0.5.5 | 5.7 | 8.4% | 1 |
| bayen.nut.Squirrel 1.615 | 7.0 | 6.7% | 1 |
| ntc.ControlledChaos 1.1.4 | 8.5 | 5.5% | 0 |
| djdjdj.NanoSkunk10 1.0 | 8.5 | 5.6% | 0 |
| sample.MyFirstJuniorRobot 1.0 | 10.0 | 3.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.7 | 95.9 | 27 / 35 | 7163 |
| 2 | 1 | 74.0 | 97.5 | 32 / 35 | 7021 |
| 3 | 1 | 73.3 | 95.9 | 29 / 35 | 6760 |
| 4 | 1 | 72.2 | 91.7 | 26 / 35 | 6561 |
| 5 | 1 | 73.9 | 97.1 | 31 / 35 | 6945 |
| 6 | 1 | 73.4 | 96.2 | 30 / 35 | 6914 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| trm.Wrekt 1.1.6.f | 77 | 91% |
| fwb.Nine 1.0.1 | 57 | 100% |
| catcat20.Rabbit 0.001 | 30 | 90% |
| nz.jdc.nano.GridFu 1.0 | 14 | 100% |
| m3thos.mini.Eva01 0.5.5 | 5 | 80% |
| bayen.nut.Squirrel 1.615 | 2 | 50% |
| djdjdj.NanoSkunk10 1.0 | 1 | 100% |
| sample.MyFirstJuniorRobot 1.0 | 1 | 100% |

Hadur died in 36 of 210 rounds, at a mean tick of 964. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| trm.Wrekt 1.1.6.f | 12 | 33% | 80 |
| catcat20.Rabbit 0.001 | 11 | 31% | 45 |
| m3thos.mini.Eva01 0.5.5 | 5 | 14% | 18 |
| bayen.nut.Squirrel 1.615 | 4 | 11% | 10 |
| fwb.Nine 1.0.1 | 2 | 6% | 24 |
| nz.jdc.nano.GridFu 1.0 | 1 | 3% | 25 |
| djdjdj.NanoSkunk10 1.0 | 0 | 0% | 4 |
| sample.MyFirstJuniorRobot 1.0 | 0 | 0% | 3 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 199 rounds): 159943 melee ticks, 72998 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 45 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (199 rounds): longest scan gap while four or more were alive 45 ticks (199 rounds over 8); rounds whose longest gap at any count was over 8: 199; robots dropped as dead without a death event: 0.

Targeting waves (199 rounds): 48111 sent, 43189 reached their opponent, 8622 virtual hits (20.0% of those reached).

## Melee bench: F21

hadur117.Hadur 3.25.1hd against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 155 over 6 battles (25.8 per battle, most in one battle 30). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.8 | 94.6 | 163 / 210 | 1.49 | 22.0% | 38319 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1hd | 1.0 | 22.0% | 163 |
| eem.EvBot v4.6.16 | 2.0 | 15.3% | 30 |
| dummy.mini.Scimitar 1.01 | 3.2 | 13.7% | 5 |
| cf.RiO.RiOx 4.2.1 | 3.8 | 12.3% | 10 |
| eld.Hmm 1.0 | 5.3 | 8.4% | 3 |
| oa.weak.BotherBot 0.1 | 5.7 | 7.8% | 0 |
| fire219.CatBot 1.0 | 7.0 | 6.6% | 0 |
| el.JumpShoot 0.2 | 8.2 | 5.3% | 0 |
| PSW.Relentless 0.1 | 8.8 | 5.1% | 0 |
| arthord.MannyPacquiao Beta | 10.0 | 3.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.9 | 94.0 | 29 / 35 | 6248 |
| 2 | 1 | 72.7 | 94.6 | 27 / 35 | 6200 |
| 3 | 1 | 72.9 | 96.5 | 28 / 35 | 6296 |
| 4 | 1 | 73.0 | 96.5 | 29 / 35 | 6322 |
| 5 | 1 | 72.6 | 92.7 | 25 / 35 | 6524 |
| 6 | 1 | 72.9 | 93.0 | 25 / 35 | 6729 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.EvBot v4.6.16 | 119 | 87% |
| cf.RiO.RiOx 4.2.1 | 32 | 88% |
| dummy.mini.Scimitar 1.01 | 24 | 96% |
| eld.Hmm 1.0 | 9 | 67% |
| oa.weak.BotherBot 0.1 | 2 | 100% |

Hadur died in 48 of 210 rounds, at a mean tick of 1077. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.EvBot v4.6.16 | 19 | 40% | 98 |
| dummy.mini.Scimitar 1.01 | 14 | 29% | 48 |
| cf.RiO.RiOx 4.2.1 | 7 | 15% | 29 |
| eld.Hmm 1.0 | 4 | 8% | 21 |
| PSW.Relentless 0.1 | 2 | 4% | 3 |
| oa.weak.BotherBot 0.1 | 1 | 2% | 7 |
| arthord.MannyPacquiao Beta | 0 | 0% | 3 |
| fire219.CatBot 1.0 | 0 | 0% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 198 rounds): 168049 melee ticks, 80878 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 58 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (198 rounds): longest scan gap while four or more were alive 58 ticks (198 rounds over 8); rounds whose longest gap at any count was over 8: 198; robots dropped as dead without a death event: 0.

Targeting waves (198 rounds): 48502 sent, 43646 reached their opponent, 6738 virtual hits (15.4% of those reached).

## Melee bench: F22

hadur117.Hadur 3.25.1hd against 8 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 166 over 6 battles (27.7 per battle, most in one battle 35). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.8 | 88.9 | 119 / 210 | 1.89 | 21.1% | 28955 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1hd | 1.0 | 21.1% | 119 |
| pe.SandboxDT 2.71m | 2.2 | 17.5% | 48 |
| kvk.HebusLeTroll 0.35 | 2.8 | 16.0% | 29 |
| jlm.javaDisturbance 0.59 | 4.0 | 13.1% | 8 |
| bigpete.Stewie 1.0 | 5.0 | 10.4% | 5 |
| yk.JahRoslav 1.1 | 6.3 | 6.4% | 0 |
| tad.Dalek98 0.98 | 7.0 | 5.8% | 0 |
| gg.Squaraus 0.6 | 7.7 | 5.5% | 1 |
| pbg.NinjaX 1.2 | 9.0 | 4.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.2 | 90.0 | 20 / 35 | 4908 |
| 2 | 1 | 71.5 | 94.3 | 24 / 35 | 5012 |
| 3 | 1 | 69.4 | 87.9 | 20 / 35 | 4949 |
| 4 | 1 | 67.8 | 84.3 | 16 / 35 | 4380 |
| 5 | 1 | 69.7 | 87.9 | 19 / 35 | 4832 |
| 6 | 1 | 70.0 | 88.9 | 20 / 35 | 4874 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| pe.SandboxDT 2.71m | 69 | 68% |
| kvk.HebusLeTroll 0.35 | 48 | 73% |
| jlm.javaDisturbance 0.59 | 33 | 91% |
| bigpete.Stewie 1.0 | 6 | 83% |
| yk.JahRoslav 1.1 | 2 | 100% |

Hadur died in 91 of 210 rounds, at a mean tick of 925. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pe.SandboxDT 2.71m | 41 | 45% | 98 |
| kvk.HebusLeTroll 0.35 | 33 | 36% | 56 |
| jlm.javaDisturbance 0.59 | 11 | 12% | 37 |
| bigpete.Stewie 1.0 | 3 | 3% | 10 |
| tad.Dalek98 0.98 | 3 | 3% | 3 |
| yk.JahRoslav 1.1 | 0 | 0% | 3 |
| pbg.NinjaX 1.2 | 0 | 0% | 1 |

Posture (Hadur's M records, 198 rounds): 146981 melee ticks, 59081 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 38 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (198 rounds): longest scan gap while four or more were alive 38 ticks (198 rounds over 8); rounds whose longest gap at any count was over 8: 198; robots dropped as dead without a death event: 0.

Targeting waves (198 rounds): 42761 sent, 38406 reached their opponent, 4830 virtual hits (12.6% of those reached).

## Melee bench: F23

hadur117.Hadur 3.25.1hd against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 152 over 6 battles (25.3 per battle, most in one battle 31). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.2 | 96.8 | 183 / 210 | 1.29 | 22.9% | 41271 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1hd | 1.0 | 22.9% | 183 |
| pe.SandboxLump 1.52 | 2.0 | 16.7% | 20 |
| cre.Karolos 0.32 | 3.0 | 13.4% | 6 |
| stelo.AreaTargetingBot 1.1 | 4.2 | 10.1% | 0 |
| stelo.RamTrackSurfer 1.2 | 5.3 | 9.1% | 1 |
| cw.megas.Blade 0.8 | 6.3 | 8.1% | 0 |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 6.5 | 7.9% | 0 |
| sample.Walls 1.0 | 7.7 | 6.9% | 0 |
| rrh.Iwillfindyou 2.0 | 9.2 | 3.0% | 0 |
| cli.WasteOfAmmo 1.0 | 9.8 | 1.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.5 | 97.8 | 31 / 35 | 7128 |
| 2 | 1 | 75.3 | 99.0 | 33 / 35 | 7543 |
| 3 | 1 | 73.4 | 93.3 | 28 / 35 | 6785 |
| 4 | 1 | 73.9 | 97.1 | 30 / 35 | 6653 |
| 5 | 1 | 73.6 | 96.5 | 31 / 35 | 6438 |
| 6 | 1 | 74.3 | 97.1 | 30 / 35 | 6724 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| pe.SandboxLump 1.52 | 113 | 94% |
| cre.Karolos 0.32 | 53 | 96% |
| stelo.AreaTargetingBot 1.1 | 11 | 100% |
| stelo.RamTrackSurfer 1.2 | 7 | 100% |
| sample.Walls 1.0 | 5 | 100% |
| cw.megas.Blade 0.8 | 2 | 100% |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 1 | 100% |

Hadur died in 27 of 210 rounds, at a mean tick of 748. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pe.SandboxLump 1.52 | 15 | 56% | 117 |
| cre.Karolos 0.32 | 5 | 19% | 41 |
| stelo.AreaTargetingBot 1.1 | 5 | 19% | 20 |
| cw.megas.Blade 0.8 | 1 | 4% | 6 |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 1 | 4% | 5 |
| stelo.RamTrackSurfer 1.2 | 0 | 0% | 16 |
| sample.Walls 1.0 | 0 | 0% | 2 |
| cli.WasteOfAmmo 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 199 rounds): 122884 melee ticks, 49309 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 71 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (199 rounds): longest scan gap while four or more were alive 71 ticks (199 rounds over 8); rounds whose longest gap at any count was over 8: 199; robots dropped as dead without a death event: 0.

Targeting waves (199 rounds): 36905 sent, 31831 reached their opponent, 8396 virtual hits (26.4% of those reached).

## Melee bench: F24

hadur117.Hadur 3.25.1hd against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 164 over 6 battles (27.3 per battle, most in one battle 29). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.5 | 84.4 | 112 / 210 | 2.40 | 18.0% | 27631 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1hd | 1.0 | 18.0% | 112 |
| rz.GlowBlowMelee 1.4 | 2.8 | 13.0% | 16 |
| florent.XSeries.X2 0.12 | 3.2 | 13.2% | 24 |
| davidalves.Phoenix 0.54 | 3.5 | 12.4% | 34 |
| pedersen.Ugluk 1.1.1 | 4.5 | 11.7% | 16 |
| oog.melee.Corsair 1.0 | 6.0 | 9.4% | 3 |
| stelo.SoJNanoMelee 1.1 | 7.8 | 6.5% | 3 |
| as.FrankTheTank 1.3 | 8.3 | 5.6% | 2 |
| lunchie.Lunchbox 0.93 | 8.5 | 5.5% | 0 |
| evd.X1 0.01 | 9.3 | 4.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 66.7 | 82.5 | 16 / 35 | 4540 |
| 2 | 1 | 67.9 | 87.0 | 22 / 35 | 4447 |
| 3 | 1 | 68.5 | 87.6 | 20 / 35 | 4635 |
| 4 | 1 | 68.0 | 85.1 | 20 / 35 | 4798 |
| 5 | 1 | 67.3 | 81.9 | 18 / 35 | 4929 |
| 6 | 1 | 66.6 | 82.2 | 16 / 35 | 4282 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rz.GlowBlowMelee 1.4 | 40 | 88% |
| florent.XSeries.X2 0.12 | 31 | 74% |
| davidalves.Phoenix 0.54 | 24 | 75% |
| pedersen.Ugluk 1.1.1 | 22 | 77% |
| oog.melee.Corsair 1.0 | 12 | 100% |
| stelo.SoJNanoMelee 1.1 | 5 | 100% |
| as.FrankTheTank 1.3 | 1 | 100% |
| lunchie.Lunchbox 0.93 | 1 | 100% |

Hadur died in 98 of 210 rounds, at a mean tick of 703. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| florent.XSeries.X2 0.12 | 31 | 32% | 58 |
| davidalves.Phoenix 0.54 | 23 | 23% | 35 |
| rz.GlowBlowMelee 1.4 | 15 | 15% | 55 |
| pedersen.Ugluk 1.1.1 | 15 | 15% | 24 |
| oog.melee.Corsair 1.0 | 6 | 6% | 23 |
| stelo.SoJNanoMelee 1.1 | 5 | 5% | 7 |
| as.FrankTheTank 1.3 | 2 | 2% | 4 |
| lunchie.Lunchbox 0.93 | 1 | 1% | 4 |

Posture (Hadur's M records, 199 rounds): 131504 melee ticks, 46896 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 43 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (199 rounds): longest scan gap while four or more were alive 43 ticks (199 rounds over 8); rounds whose longest gap at any count was over 8: 199; robots dropped as dead without a death event: 0.

Targeting waves (199 rounds): 42859 sent, 37553 reached their opponent, 6172 virtual hits (16.4% of those reached).

## Melee bench: F25

hadur117.Hadur 3.25.1hd against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 5 other Robocode JVMs running (hadur.bench.MeleeRunner x5), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 181 over 6 battles (30.2 per battle, most in one battle 33). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.8 | 88.0 | 137 / 210 | 2.08 | 19.1% | 26751 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1hd | 1.0 | 19.1% | 137 |
| voidious.mini.BrokenSword 2.0.3 | 2.0 | 13.9% | 21 |
| voidious.micro.BlitzBat 1.05 | 3.0 | 12.4% | 11 |
| jdw.Hurricane 1.4 | 4.0 | 11.6% | 17 |
| gre.svman4.Morfeas 1.4.1 | 5.3 | 9.8% | 9 |
| ds.Oo 2.2 | 5.7 | 9.4% | 11 |
| awesomeness.Elite 1.0 | 7.2 | 7.2% | 1 |
| gjr.Cephalosporin 0.1 | 7.8 | 6.4% | 2 |
| adt.Ar2 1.1 | 9.0 | 5.8% | 1 |
| amk.ChumbaMini 0.2 | 10.0 | 4.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.7 | 93.7 | 28 / 35 | 4640 |
| 2 | 1 | 67.0 | 82.9 | 19 / 35 | 4168 |
| 3 | 1 | 67.5 | 85.7 | 19 / 35 | 4164 |
| 4 | 1 | 70.4 | 93.0 | 27 / 35 | 4660 |
| 5 | 1 | 69.0 | 89.2 | 21 / 35 | 4520 |
| 6 | 1 | 68.2 | 83.5 | 23 / 35 | 4599 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| voidious.mini.BrokenSword 2.0.3 | 45 | 89% |
| voidious.micro.BlitzBat 1.05 | 39 | 100% |
| jdw.Hurricane 1.4 | 30 | 80% |
| ds.Oo 2.2 | 17 | 88% |
| gre.svman4.Morfeas 1.4.1 | 11 | 73% |
| gjr.Cephalosporin 0.1 | 4 | 100% |
| awesomeness.Elite 1.0 | 4 | 100% |
| adt.Ar2 1.1 | 3 | 100% |

Hadur died in 74 of 210 rounds, at a mean tick of 629. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| voidious.mini.BrokenSword 2.0.3 | 20 | 27% | 60 |
| voidious.micro.BlitzBat 1.05 | 16 | 22% | 35 |
| jdw.Hurricane 1.4 | 13 | 18% | 34 |
| ds.Oo 2.2 | 11 | 15% | 27 |
| gre.svman4.Morfeas 1.4.1 | 6 | 8% | 26 |
| awesomeness.Elite 1.0 | 4 | 5% | 13 |
| adt.Ar2 1.1 | 3 | 4% | 6 |
| amk.ChumbaMini 0.2 | 1 | 1% | 2 |
| gjr.Cephalosporin 0.1 | 0 | 0% | 7 |

Posture (Hadur's M records, 199 rounds): 121850 melee ticks, 30570 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 33 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (199 rounds): longest scan gap while four or more were alive 33 ticks (199 rounds over 8); rounds whose longest gap at any count was over 8: 199; robots dropped as dead without a death event: 0.

Targeting waves (199 rounds): 41998 sent, 36923 reached their opponent, 5556 virtual hits (15.0% of those reached).

## Melee bench: F26

hadur117.Hadur 3.25.1hd against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (hadur.bench.MeleeRunner x1), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 208 over 6 battles (34.7 per battle, most in one battle 44). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.1 | 93.7 | 161 / 210 | 1.57 | 22.0% | 42723 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1hd | 1.0 | 22.0% | 161 |
| ak.Fermat 2.0 | 2.0 | 14.3% | 17 |
| lrem.Spectre 0.4.4 | 3.5 | 12.1% | 12 |
| shu.nitro.LENIN .T34 | 3.7 | 12.2% | 14 |
| js.PinBall 1.6 | 4.8 | 10.6% | 3 |
| jaybot.adv.bots.JayBot 2.0 | 6.0 | 9.8% | 3 |
| gh.mini.GrubbmOne 1.0 | 7.3 | 7.1% | 1 |
| fullsail.LaxativeTeaTwo 1.0 | 7.7 | 6.5% | 0 |
| sample.SpinBot 1.0 | 9.0 | 4.0% | 0 |
| logiblocs.SittingDroid 1.0 | 10.0 | 1.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.6 | 90.5 | 24 / 35 | 7400 |
| 2 | 1 | 73.2 | 94.0 | 28 / 35 | 7077 |
| 3 | 1 | 73.8 | 95.6 | 28 / 35 | 7349 |
| 4 | 1 | 73.3 | 95.6 | 28 / 35 | 6935 |
| 5 | 1 | 73.3 | 94.9 | 28 / 35 | 6978 |
| 6 | 1 | 72.5 | 91.4 | 25 / 35 | 6984 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| ak.Fermat 2.0 | 71 | 90% |
| shu.nitro.LENIN .T34 | 44 | 91% |
| lrem.Spectre 0.4.4 | 33 | 85% |
| js.PinBall 1.6 | 14 | 100% |
| jaybot.adv.bots.JayBot 2.0 | 14 | 86% |
| fullsail.LaxativeTeaTwo 1.0 | 2 | 100% |
| gh.mini.GrubbmOne 1.0 | 1 | 100% |

Hadur died in 51 of 210 rounds, at a mean tick of 947. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| ak.Fermat 2.0 | 18 | 35% | 70 |
| shu.nitro.LENIN .T34 | 10 | 20% | 58 |
| lrem.Spectre 0.4.4 | 10 | 20% | 34 |
| jaybot.adv.bots.JayBot 2.0 | 5 | 10% | 22 |
| js.PinBall 1.6 | 4 | 8% | 14 |
| fullsail.LaxativeTeaTwo 1.0 | 2 | 4% | 7 |
| gh.mini.GrubbmOne 1.0 | 1 | 2% | 3 |
| sample.SpinBot 1.0 | 0 | 0% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 199 rounds): 154037 melee ticks, 51959 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 38 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (199 rounds): longest scan gap while four or more were alive 38 ticks (199 rounds over 8); rounds whose longest gap at any count was over 8: 199; robots dropped as dead without a death event: 0.

Targeting waves (199 rounds): 46964 sent, 41876 reached their opponent, 8913 virtual hits (21.3% of those reached).

## Melee bench: F27

hadur117.Hadur 3.25.1hd against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 176 over 6 battles (29.3 per battle, most in one battle 34). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.0 | 91.3 | 169 / 210 | 1.78 | 21.2% | 35687 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1hd | 1.2 | 21.2% | 169 |
| mk.Alpha 0.2.1 | 1.8 | 14.4% | 24 |
| EH.Eagle 1.0.6 | 5.3 | 8.8% | 5 |
| throxbot.ThroxBot 0.1 | 5.3 | 9.2% | 4 |
| joe.ADinosaur 1.0 | 5.3 | 9.0% | 1 |
| sheldor.melee.nano.TestMelee 0.1 | 5.8 | 8.9% | 4 |
| wee.Gem 1.8.4 | 6.0 | 8.6% | 1 |
| techdude.kombat.FlamingKombat 1.5 | 6.0 | 8.6% | 2 |
| caimano.Furia_Ceca 0.22 | 8.7 | 6.2% | 0 |
| cs.Grudge 1.0 | 9.5 | 5.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 62.8 | 62.2 | 16 / 35 | 5165 |
| 2 | 1 | 72.4 | 97.1 | 29 / 35 | 6211 |
| 3 | 1 | 73.6 | 98.4 | 31 / 35 | 6598 |
| 4 | 1 | 73.1 | 98.4 | 33 / 35 | 6013 |
| 5 | 1 | 72.7 | 97.8 | 31 / 35 | 6011 |
| 6 | 1 | 71.5 | 94.0 | 29 / 35 | 5689 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| mk.Alpha 0.2.1 | 119 | 94% |
| EH.Eagle 1.0.6 | 21 | 95% |
| throxbot.ThroxBot 0.1 | 12 | 67% |
| techdude.kombat.FlamingKombat 1.5 | 9 | 100% |
| wee.Gem 1.8.4 | 8 | 100% |
| joe.ADinosaur 1.0 | 7 | 100% |
| sheldor.melee.nano.TestMelee 0.1 | 4 | 100% |
| caimano.Furia_Ceca 0.22 | 1 | 100% |

Hadur died in 41 of 210 rounds, at a mean tick of 581. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| mk.Alpha 0.2.1 | 9 | 22% | 91 |
| cs.Grudge 1.0 | 8 | 20% | 8 |
| throxbot.ThroxBot 0.1 | 6 | 15% | 18 |
| joe.ADinosaur 1.0 | 6 | 15% | 14 |
| EH.Eagle 1.0.6 | 5 | 12% | 25 |
| sheldor.melee.nano.TestMelee 0.1 | 2 | 5% | 16 |
| techdude.kombat.FlamingKombat 1.5 | 2 | 5% | 14 |
| caimano.Furia_Ceca 0.22 | 2 | 5% | 6 |
| wee.Gem 1.8.4 | 1 | 2% | 15 |

Posture (Hadur's M records, 198 rounds): 120740 melee ticks, 43878 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 48 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (198 rounds): longest scan gap while four or more were alive 48 ticks (198 rounds over 8); rounds whose longest gap at any count was over 8: 198; robots dropped as dead without a death event: 0.

Targeting waves (198 rounds): 38196 sent, 33297 reached their opponent, 7854 virtual hits (23.6% of those reached).

## Melee bench: F28

hadur117.Hadur 3.25.1hd against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 210 over 6 battles (35.0 per battle, most in one battle 39). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.9 | 89.8 | 146 / 210 | 1.91 | 19.1% | 26217 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1hd | 1.0 | 19.1% | 146 |
| kid.test.NightFox .2 | 2.0 | 14.2% | 15 |
| uji.Antique 1.0 | 3.0 | 12.6% | 23 |
| pfvicm.Sobieski 7.2.3b | 4.5 | 10.5% | 5 |
| qohnil.blot.BlotBot 3.61 | 4.7 | 10.4% | 13 |
| ahr.ice.Ice 1.0.2 | 6.3 | 8.0% | 2 |
| amk.ChumbaWumba 0.3 | 6.5 | 8.3% | 2 |
| stelo.PianistNano 1.2 | 8.3 | 5.7% | 1 |
| matt.advanced.Katana 1.0 | 8.8 | 6.0% | 3 |
| stelo.Lifestealer 1.0 | 9.8 | 5.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.3 | 94.9 | 27 / 35 | 4417 |
| 2 | 1 | 69.8 | 91.7 | 25 / 35 | 4564 |
| 3 | 1 | 67.8 | 87.6 | 22 / 35 | 4338 |
| 4 | 1 | 67.4 | 85.1 | 20 / 35 | 4321 |
| 5 | 1 | 69.4 | 92.1 | 26 / 35 | 4215 |
| 6 | 1 | 68.5 | 87.6 | 26 / 35 | 4362 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kid.test.NightFox .2 | 74 | 92% |
| uji.Antique 1.0 | 54 | 85% |
| qohnil.blot.BlotBot 3.61 | 18 | 61% |
| pfvicm.Sobieski 7.2.3b | 11 | 91% |
| amk.ChumbaWumba 0.3 | 5 | 80% |
| ahr.ice.Ice 1.0.2 | 4 | 75% |
| stelo.PianistNano 1.2 | 4 | 100% |
| matt.advanced.Katana 1.0 | 1 | 0% |

Hadur died in 64 of 210 rounds, at a mean tick of 683. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| uji.Antique 1.0 | 18 | 28% | 66 |
| kid.test.NightFox .2 | 14 | 22% | 49 |
| qohnil.blot.BlotBot 3.61 | 10 | 16% | 29 |
| amk.ChumbaWumba 0.3 | 10 | 16% | 21 |
| pfvicm.Sobieski 7.2.3b | 7 | 11% | 22 |
| ahr.ice.Ice 1.0.2 | 2 | 3% | 11 |
| stelo.PianistNano 1.2 | 1 | 2% | 6 |
| stelo.Lifestealer 1.0 | 1 | 2% | 3 |
| matt.advanced.Katana 1.0 | 1 | 2% | 1 |

Posture (Hadur's M records, 198 rounds): 125698 melee ticks, 35856 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 42 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (198 rounds): longest scan gap while four or more were alive 38 ticks (198 rounds over 8); rounds whose longest gap at any count was over 8: 198; robots dropped as dead without a death event: 0.

Targeting waves (198 rounds): 40751 sent, 35790 reached their opponent, 4651 virtual hits (13.0% of those reached).

## Melee bench: F29

hadur117.Hadur 3.25.1hd against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 177 over 6 battles (29.5 per battle, most in one battle 39). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.4 | 91.0 | 143 / 210 | 1.81 | 20.6% | 31528 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1hd | 1.0 | 20.6% | 143 |
| deewiant.Anomaly 0.2 | 2.5 | 14.6% | 30 |
| zyx.mega.YersiniaPestis 3.1 | 2.7 | 14.3% | 24 |
| myl.micro.Troodon 1.10 | 4.0 | 12.4% | 5 |
| jok.PheonixM 0.1.2 | 4.8 | 10.7% | 5 |
| ph.melee.ArcherME 0.3 | 6.0 | 8.0% | 1 |
| fullsail.TimbotNoPrediction 1.0 | 7.5 | 5.7% | 0 |
| DBall.Anarchy 0.1 | 7.8 | 5.4% | 2 |
| ap.Frederick 1.1 | 9.0 | 4.4% | 1 |
| jangs.ns51 1.0 | 9.7 | 3.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.4 | 91.7 | 25 / 35 | 5118 |
| 2 | 1 | 72.1 | 94.3 | 25 / 35 | 5285 |
| 3 | 1 | 71.6 | 91.7 | 23 / 35 | 5568 |
| 4 | 1 | 71.1 | 91.1 | 25 / 35 | 4990 |
| 5 | 1 | 69.9 | 85.1 | 22 / 35 | 5101 |
| 6 | 1 | 72.0 | 92.1 | 23 / 35 | 5466 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| deewiant.Anomaly 0.2 | 74 | 84% |
| zyx.mega.YersiniaPestis 3.1 | 47 | 74% |
| myl.micro.Troodon 1.10 | 23 | 96% |
| jok.PheonixM 0.1.2 | 19 | 89% |
| DBall.Anarchy 0.1 | 4 | 100% |
| ph.melee.ArcherME 0.3 | 2 | 100% |
| ap.Frederick 1.1 | 1 | 0% |
| fullsail.TimbotNoPrediction 1.0 | 1 | 100% |

Hadur died in 67 of 210 rounds, at a mean tick of 958. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| zyx.mega.YersiniaPestis 3.1 | 29 | 43% | 77 |
| deewiant.Anomaly 0.2 | 24 | 36% | 82 |
| myl.micro.Troodon 1.10 | 6 | 9% | 21 |
| jok.PheonixM 0.1.2 | 4 | 6% | 15 |
| fullsail.TimbotNoPrediction 1.0 | 2 | 3% | 2 |
| ph.melee.ArcherME 0.3 | 1 | 1% | 6 |
| ap.Frederick 1.1 | 1 | 1% | 0 |
| DBall.Anarchy 0.1 | 0 | 0% | 7 |

Posture (Hadur's M records, 199 rounds): 163866 melee ticks, 71946 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 32 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (199 rounds): longest scan gap while four or more were alive 32 ticks (199 rounds over 8); rounds whose longest gap at any count was over 8: 199; robots dropped as dead without a death event: 0.

Targeting waves (199 rounds): 51151 sent, 46133 reached their opponent, 6147 virtual hits (13.3% of those reached).

## Melee bench: F30

hadur117.Hadur 3.25.1hd against 8 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 173 over 6 battles (28.8 per battle, most in one battle 38). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 65.8 | 80.4 | 80 / 210 | 2.57 | 18.5% | 25894 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1hd | 1.0 | 18.5% | 80 |
| darkcanuck.B26354 1.06 | 2.3 | 15.9% | 52 |
| oog.melee.Capulet 1.2 | 3.0 | 14.4% | 30 |
| stelo.PastFuture 2.3.2 | 3.7 | 14.0% | 19 |
| intruder.PrairieWolf 2.61 | 5.2 | 10.4% | 14 |
| tripphippy.Alice 1.1 | 6.3 | 8.7% | 5 |
| ntc.Opposite 1.5 | 7.0 | 8.0% | 1 |
| fowl3628800.LightningBolt 2.6.0 | 7.5 | 7.1% | 9 |
| GarmBox.Anger 1.0 | 9.0 | 3.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 66.8 | 82.5 | 17 / 35 | 4567 |
| 2 | 1 | 66.2 | 82.1 | 11 / 35 | 4229 |
| 3 | 1 | 64.2 | 77.1 | 10 / 35 | 4078 |
| 4 | 1 | 64.5 | 79.3 | 10 / 35 | 3971 |
| 5 | 1 | 65.7 | 78.2 | 15 / 35 | 4322 |
| 6 | 1 | 67.4 | 83.2 | 17 / 35 | 4727 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| darkcanuck.B26354 1.06 | 46 | 61% |
| oog.melee.Capulet 1.2 | 29 | 72% |
| intruder.PrairieWolf 2.61 | 20 | 70% |
| stelo.PastFuture 2.3.2 | 18 | 67% |
| fowl3628800.LightningBolt 2.6.0 | 6 | 33% |
| tripphippy.Alice 1.1 | 4 | 75% |

Hadur died in 131 of 210 rounds, at a mean tick of 899. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| darkcanuck.B26354 1.06 | 48 | 37% | 77 |
| stelo.PastFuture 2.3.2 | 19 | 15% | 31 |
| oog.melee.Capulet 1.2 | 17 | 13% | 41 |
| intruder.PrairieWolf 2.61 | 13 | 10% | 23 |
| tripphippy.Alice 1.1 | 12 | 9% | 15 |
| ntc.Opposite 1.5 | 11 | 8% | 14 |
| fowl3628800.LightningBolt 2.6.0 | 11 | 8% | 9 |

Posture (Hadur's M records, 201 rounds): 157147 melee ticks, 46172 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 49 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (201 rounds): longest scan gap while four or more were alive 49 ticks (201 rounds over 8); rounds whose longest gap at any count was over 8: 201; robots dropped as dead without a death event: 0.

Targeting waves (201 rounds): 44395 sent, 39853 reached their opponent, 6392 virtual hits (16.0% of those reached).

## Melee bench: F31

hadur117.Hadur 3.25.1hd against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 164 over 6 battles (27.3 per battle, most in one battle 32). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 65.8 | 80.2 | 71 / 210 | 2.78 | 16.6% | 24805 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| abc.Shadow 3.84i | 1.3 | 17.8% | 87 |
| hadur117.Hadur 3.25.1hd | 1.7 | 16.6% | 71 |
| gh.mini.Griezel 0.2 | 3.0 | 13.3% | 39 |
| d414.nano.Quantum 1.0.0 | 4.0 | 11.7% | 8 |
| spinnercat.micro.Tyger 0.1 | 5.0 | 10.7% | 2 |
| gh.nano.Grofvuil 0.2 | 6.0 | 8.5% | 3 |
| timmit.nano.TimDog 0.33 | 7.2 | 6.5% | 2 |
| fm.mammillarias 1.3 | 8.5 | 5.1% | 0 |
| Gecko.ultimateGeckoBot 1.0 | 8.8 | 5.2% | 0 |
| tlp.ThreeLeggedPig 1 | 9.5 | 4.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 66.7 | 81.6 | 14 / 35 | 4298 |
| 2 | 1 | 66.3 | 81.9 | 14 / 35 | 4014 |
| 3 | 1 | 67.4 | 83.2 | 17 / 35 | 4255 |
| 4 | 2 | 62.8 | 74.0 | 4 / 35 | 3779 |
| 5 | 2 | 65.9 | 80.6 | 12 / 35 | 4147 |
| 6 | 2 | 66.0 | 80.0 | 10 / 35 | 4312 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| abc.Shadow 3.84i | 65 | 51% |
| gh.mini.Griezel 0.2 | 29 | 72% |
| d414.nano.Quantum 1.0.0 | 11 | 73% |
| spinnercat.micro.Tyger 0.1 | 6 | 100% |
| timmit.nano.TimDog 0.33 | 3 | 67% |
| gh.nano.Grofvuil 0.2 | 1 | 100% |

Hadur died in 139 of 210 rounds, at a mean tick of 806. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| abc.Shadow 3.84i | 56 | 40% | 88 |
| gh.mini.Griezel 0.2 | 36 | 26% | 59 |
| d414.nano.Quantum 1.0.0 | 17 | 12% | 24 |
| spinnercat.micro.Tyger 0.1 | 13 | 9% | 19 |
| timmit.nano.TimDog 0.33 | 9 | 6% | 11 |
| gh.nano.Grofvuil 0.2 | 5 | 4% | 6 |
| Gecko.ultimateGeckoBot 1.0 | 2 | 1% | 2 |
| tlp.ThreeLeggedPig 1 | 1 | 1% | 1 |

Posture (Hadur's M records, 200 rounds): 148969 melee ticks, 37417 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 34 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (200 rounds): longest scan gap while four or more were alive 34 ticks (200 rounds over 8); rounds whose longest gap at any count was over 8: 200; robots dropped as dead without a death event: 0.

Targeting waves (200 rounds): 46843 sent, 41653 reached their opponent, 6184 virtual hits (14.8% of those reached).

## Melee bench: F32

hadur117.Hadur 3.25.1hd against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 250 over 6 battles (41.7 per battle, most in one battle 52). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.2 | 91.0 | 144 / 210 | 1.81 | 19.4% | 29059 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1hd | 1.0 | 19.4% | 144 |
| kawigi.sbf.FloodHT 0.9.2 | 2.0 | 14.4% | 30 |
| apc.botM 3.0 | 3.2 | 12.0% | 16 |
| lxx.ConceptA 0.8 | 4.0 | 11.1% | 3 |
| vjik.UnViolation 1.1 | 5.2 | 9.4% | 7 |
| bayen.UbaMicro 1.4 | 5.7 | 8.7% | 3 |
| panzer.Panzer 0.2 | 7.2 | 7.3% | 0 |
| conscience.Electron 1.3g | 8.3 | 6.6% | 0 |
| yk.JahMicro 1.0 | 8.7 | 6.3% | 5 |
| donjezza.Jezza 1.0 | 9.8 | 4.7% | 2 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.3 | 89.5 | 19 / 35 | 4675 |
| 2 | 1 | 69.0 | 87.9 | 25 / 35 | 4962 |
| 3 | 1 | 69.8 | 92.7 | 27 / 35 | 4991 |
| 4 | 1 | 70.0 | 95.6 | 27 / 35 | 4715 |
| 5 | 1 | 68.3 | 88.3 | 22 / 35 | 4819 |
| 6 | 1 | 69.6 | 91.7 | 24 / 35 | 4897 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kawigi.sbf.FloodHT 0.9.2 | 76 | 83% |
| apc.botM 3.0 | 37 | 84% |
| lxx.ConceptA 0.8 | 18 | 89% |
| vjik.UnViolation 1.1 | 16 | 75% |
| donjezza.Jezza 1.0 | 8 | 88% |
| bayen.UbaMicro 1.4 | 7 | 86% |
| yk.JahMicro 1.0 | 5 | 100% |
| conscience.Electron 1.3g | 3 | 100% |
| panzer.Panzer 0.2 | 1 | 100% |

Hadur died in 66 of 210 rounds, at a mean tick of 736. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kawigi.sbf.FloodHT 0.9.2 | 20 | 30% | 82 |
| apc.botM 3.0 | 13 | 20% | 43 |
| lxx.ConceptA 0.8 | 10 | 15% | 21 |
| bayen.UbaMicro 1.4 | 10 | 15% | 17 |
| vjik.UnViolation 1.1 | 7 | 11% | 17 |
| conscience.Electron 1.3g | 2 | 3% | 12 |
| yk.JahMicro 1.0 | 2 | 3% | 10 |
| donjezza.Jezza 1.0 | 1 | 2% | 5 |
| panzer.Panzer 0.2 | 1 | 2% | 2 |

Posture (Hadur's M records, 199 rounds): 120991 melee ticks, 58753 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 88 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (199 rounds): longest scan gap while four or more were alive 88 ticks (199 rounds over 8); rounds whose longest gap at any count was over 8: 199; robots dropped as dead without a death event: 0.

Targeting waves (199 rounds): 39480 sent, 34392 reached their opponent, 5600 virtual hits (16.3% of those reached).

## Melee bench: F33

hadur117.Hadur 3.25.1hd against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 182 over 6 battles (30.3 per battle, most in one battle 38). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.4 | 86.4 | 122 / 210 | 2.22 | 19.2% | 30373 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1hd | 1.2 | 19.2% | 122 |
| maribo.Quester 0.3 | 1.8 | 15.8% | 39 |
| sheldor.melee.nano.NaturalScience 1.2.1 | 3.5 | 12.2% | 21 |
| gre.svman4.Leonidas 1.3.2 | 3.8 | 11.1% | 9 |
| labg.Cataclysm 2.05 | 5.3 | 10.2% | 11 |
| kinsen.melee.Angsaichmophobia 1.8c | 5.8 | 9.4% | 5 |
| baal.nano.N 1.42 | 6.5 | 8.7% | 1 |
| sanja.First 0.1 | 8.3 | 5.4% | 0 |
| zyx.micro.Ant 1.1 | 8.7 | 5.1% | 1 |
| com.blogspot.malinkody.DestrobotMalin 1.0 | 10.0 | 3.0% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.2 | 83.8 | 22 / 35 | 5374 |
| 2 | 1 | 69.7 | 87.6 | 20 / 35 | 5163 |
| 3 | 2 | 67.5 | 79.7 | 18 / 35 | 4560 |
| 4 | 1 | 71.0 | 90.8 | 22 / 35 | 5483 |
| 5 | 1 | 69.0 | 86.0 | 22 / 35 | 4856 |
| 6 | 1 | 70.0 | 90.5 | 18 / 35 | 4937 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| maribo.Quester 0.3 | 66 | 86% |
| sheldor.melee.nano.NaturalScience 1.2.1 | 29 | 72% |
| gre.svman4.Leonidas 1.3.2 | 27 | 93% |
| labg.Cataclysm 2.05 | 12 | 67% |
| baal.nano.N 1.42 | 6 | 100% |
| kinsen.melee.Angsaichmophobia 1.8c | 5 | 100% |

Hadur died in 89 of 210 rounds, at a mean tick of 908. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| maribo.Quester 0.3 | 24 | 27% | 84 |
| gre.svman4.Leonidas 1.3.2 | 20 | 22% | 33 |
| sheldor.melee.nano.NaturalScience 1.2.1 | 17 | 19% | 38 |
| labg.Cataclysm 2.05 | 11 | 12% | 22 |
| kinsen.melee.Angsaichmophobia 1.8c | 8 | 9% | 13 |
| baal.nano.N 1.42 | 5 | 6% | 9 |
| zyx.micro.Ant 1.1 | 2 | 2% | 6 |
| sanja.First 0.1 | 1 | 1% | 4 |
| com.blogspot.malinkody.DestrobotMalin 1.0 | 1 | 1% | 1 |

Posture (Hadur's M records, 198 rounds): 161766 melee ticks, 47523 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 72 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (198 rounds): longest scan gap while four or more were alive 72 ticks (198 rounds over 8); rounds whose longest gap at any count was over 8: 198; robots dropped as dead without a death event: 0.

Targeting waves (198 rounds): 50641 sent, 45614 reached their opponent, 5838 virtual hits (12.8% of those reached).

## Melee bench: F34

hadur117.Hadur 3.25.1hd against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 166 over 6 battles (27.7 per battle, most in one battle 39). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.3 | 90.7 | 125 / 210 | 1.84 | 20.2% | 35687 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1hd | 1.0 | 20.2% | 125 |
| kid.Gladiator .7.2 | 2.3 | 16.3% | 33 |
| stelo.Spread 0.9 | 2.7 | 15.8% | 39 |
| jcs.Seth 1.8 | 4.2 | 11.4% | 12 |
| tcf.Reach 3 | 5.0 | 10.2% | 1 |
| cli.Dancer 1.1 | 5.8 | 9.0% | 0 |
| ratosh.Wesco 1.4 | 7.0 | 6.5% | 0 |
| amk.Punbot.Punbot 0.01 | 8.2 | 4.6% | 0 |
| sample.VelociRobot 1.0 | 9.0 | 3.3% | 0 |
| sample.RamFire 1.0 | 9.8 | 2.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.0 | 91.1 | 18 / 35 | 5676 |
| 2 | 1 | 72.1 | 94.3 | 24 / 35 | 5932 |
| 3 | 1 | 71.1 | 87.6 | 20 / 35 | 6157 |
| 4 | 1 | 71.4 | 89.5 | 22 / 35 | 6028 |
| 5 | 1 | 71.6 | 92.1 | 23 / 35 | 5868 |
| 6 | 1 | 70.7 | 89.5 | 18 / 35 | 6026 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| stelo.Spread 0.9 | 72 | 85% |
| kid.Gladiator .7.2 | 61 | 72% |
| jcs.Seth 1.8 | 18 | 72% |
| tcf.Reach 3 | 3 | 100% |
| ratosh.Wesco 1.4 | 2 | 100% |
| cli.Dancer 1.1 | 1 | 100% |
| amk.Punbot.Punbot 0.01 | 1 | 100% |

Hadur died in 85 of 210 rounds, at a mean tick of 1057. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kid.Gladiator .7.2 | 37 | 44% | 76 |
| stelo.Spread 0.9 | 24 | 28% | 84 |
| jcs.Seth 1.8 | 16 | 19% | 34 |
| tcf.Reach 3 | 6 | 7% | 11 |
| cli.Dancer 1.1 | 2 | 2% | 4 |

Posture (Hadur's M records, 198 rounds): 166125 melee ticks, 98336 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 36 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (198 rounds): longest scan gap while four or more were alive 32 ticks (198 rounds over 8); rounds whose longest gap at any count was over 8: 198; robots dropped as dead without a death event: 0.

Targeting waves (198 rounds): 49348 sent, 44506 reached their opponent, 6835 virtual hits (15.4% of those reached).

## Melee bench: F35

hadur117.Hadur 3.25.1hd against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 149 over 6 battles (24.8 per battle, most in one battle 31). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.8 | 84.3 | 78 / 210 | 2.41 | 17.2% | 25234 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| cz.libors.Ogi v1 | 1.3 | 18.5% | 116 |
| hadur117.Hadur 3.25.1hd | 1.7 | 17.2% | 78 |
| gh.mini.Gruwel 0.9 | 3.3 | 12.9% | 10 |
| dmh.robocode.robot.BlackDeath 9.2 | 4.0 | 11.8% | 5 |
| rz.HawkOnFire 0.1 | 4.7 | 11.1% | 1 |
| wit.Chuliath 1.0 | 6.3 | 6.9% | 0 |
| amk.ShizzleStiX.ShizzleStiX 0.6 | 7.5 | 6.3% | 0 |
| stelo.MyAgileRobot 0.2 | 8.5 | 5.3% | 1 |
| myl.nano.KomoriNinja 1.1 | 8.7 | 5.1% | 0 |
| dans.Cinnamon 1.2 | 9.0 | 5.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 67.2 | 86.7 | 16 / 35 | 4029 |
| 2 | 2 | 65.5 | 81.6 | 10 / 35 | 3886 |
| 3 | 2 | 65.5 | 79.4 | 11 / 35 | 4110 |
| 4 | 2 | 66.2 | 85.1 | 11 / 35 | 3980 |
| 5 | 1 | 69.0 | 89.2 | 15 / 35 | 4799 |
| 6 | 2 | 67.1 | 84.1 | 15 / 35 | 4430 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| cz.libors.Ogi v1 | 81 | 40% |
| gh.mini.Gruwel 0.9 | 30 | 83% |
| dmh.robocode.robot.BlackDeath 9.2 | 16 | 88% |
| rz.HawkOnFire 0.1 | 6 | 83% |
| amk.ShizzleStiX.ShizzleStiX 0.6 | 1 | 100% |
| wit.Chuliath 1.0 | 1 | 100% |

Hadur died in 132 of 210 rounds, at a mean tick of 1028. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| cz.libors.Ogi v1 | 75 | 57% | 108 |
| gh.mini.Gruwel 0.9 | 23 | 17% | 49 |
| dmh.robocode.robot.BlackDeath 9.2 | 13 | 10% | 28 |
| rz.HawkOnFire 0.1 | 9 | 7% | 12 |
| wit.Chuliath 1.0 | 3 | 2% | 4 |
| amk.ShizzleStiX.ShizzleStiX 0.6 | 3 | 2% | 3 |
| stelo.MyAgileRobot 0.2 | 2 | 2% | 2 |
| myl.nano.KomoriNinja 1.1 | 2 | 2% | 2 |
| dans.Cinnamon 1.2 | 2 | 2% | 2 |

Posture (Hadur's M records, 201 rounds): 144312 melee ticks, 94073 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 46 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (201 rounds): longest scan gap while four or more were alive 46 ticks (201 rounds over 8); rounds whose longest gap at any count was over 8: 201; robots dropped as dead without a death event: 0.

Targeting waves (201 rounds): 42935 sent, 37740 reached their opponent, 5380 virtual hits (14.3% of those reached).

## Melee bench: F36

hadur117.Hadur 3.25.1hd against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 237 over 6 battles (39.5 per battle, most in one battle 45). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.6 | 94.8 | 174 / 210 | 1.47 | 22.0% | 36175 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1hd | 1.0 | 22.0% | 174 |
| alpha.RainingFire 1.0 | 2.5 | 12.0% | 10 |
| bzdp.Pansy 2.1 | 2.7 | 12.1% | 8 |
| mz.Cork 0.1 | 4.5 | 10.9% | 8 |
| bvh.micro.Freya 0.3 | 4.7 | 10.9% | 5 |
| m3thos.Eva02 0.7.1 | 6.2 | 9.3% | 4 |
| bvh.mini.Fenrir 0.39 | 6.5 | 9.5% | 0 |
| squidM.TentalceMeleeNano 1.1 | 8.2 | 5.2% | 0 |
| dl.BetterWalls 1.0 | 8.8 | 5.0% | 0 |
| sample.MyFirstRobot 1.0 | 10.0 | 3.1% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.7 | 94.0 | 29 / 35 | 6070 |
| 2 | 1 | 72.2 | 94.0 | 28 / 35 | 5983 |
| 3 | 1 | 72.7 | 95.2 | 30 / 35 | 6034 |
| 4 | 1 | 74.1 | 99.7 | 34 / 35 | 6331 |
| 5 | 1 | 70.6 | 91.1 | 24 / 35 | 5336 |
| 6 | 1 | 73.0 | 94.9 | 29 / 35 | 6421 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| bzdp.Pansy 2.1 | 50 | 96% |
| bvh.micro.Freya 0.3 | 38 | 100% |
| mz.Cork 0.1 | 30 | 90% |
| alpha.RainingFire 1.0 | 30 | 93% |
| bvh.mini.Fenrir 0.39 | 20 | 100% |
| m3thos.Eva02 0.7.1 | 8 | 100% |
| sample.MyFirstRobot 1.0 | 3 | 67% |
| dl.BetterWalls 1.0 | 2 | 100% |

Hadur died in 36 of 210 rounds, at a mean tick of 722. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| alpha.RainingFire 1.0 | 11 | 31% | 40 |
| mz.Cork 0.1 | 7 | 19% | 42 |
| bvh.mini.Fenrir 0.39 | 6 | 17% | 19 |
| bvh.micro.Freya 0.3 | 5 | 14% | 38 |
| bzdp.Pansy 2.1 | 4 | 11% | 41 |
| m3thos.Eva02 0.7.1 | 3 | 8% | 22 |
| dl.BetterWalls 1.0 | 0 | 0% | 5 |
| squidM.TentalceMeleeNano 1.1 | 0 | 0% | 2 |
| sample.MyFirstRobot 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 198 rounds): 139656 melee ticks, 45683 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 61 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (198 rounds): longest scan gap while four or more were alive 61 ticks (198 rounds over 8); rounds whose longest gap at any count was over 8: 198; robots dropped as dead without a death event: 0.

Targeting waves (198 rounds): 46439 sent, 41519 reached their opponent, 7610 virtual hits (18.3% of those reached).

## Melee bench: F37

hadur117.Hadur 3.25.1hd against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 272 over 6 battles (45.3 per battle, most in one battle 52). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.2 | 90.3 | 167 / 210 | 1.87 | 19.9% | 35055 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1hd | 1.0 | 19.9% | 167 |
| com.syncleus.robocode.Dreadnaught 0.1 | 2.3 | 10.7% | 6 |
| agrach.Dalek 1.0 | 3.8 | 9.4% | 9 |
| stelo.UntouchableNano 1.3 | 5.5 | 8.9% | 3 |
| EBBU.Sim2 1.02 | 5.5 | 9.3% | 3 |
| germ.TheMind .2 | 6.2 | 9.2% | 6 |
| lmk.ACPFinal 0.1 | 6.8 | 8.5% | 5 |
| mb.Beast 0.1 | 7.2 | 8.3% | 7 |
| mn.nano.perceptual.Impact 1.3.0 | 7.8 | 8.1% | 1 |
| skm.Ryubot 1.0 | 8.8 | 7.6% | 3 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.7 | 94.9 | 29 / 35 | 6360 |
| 2 | 1 | 68.5 | 87.9 | 26 / 35 | 5567 |
| 3 | 1 | 67.6 | 87.9 | 26 / 35 | 5244 |
| 4 | 1 | 68.5 | 88.3 | 27 / 35 | 5861 |
| 5 | 1 | 69.1 | 89.2 | 29 / 35 | 5767 |
| 6 | 1 | 70.6 | 93.7 | 30 / 35 | 6256 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| stelo.UntouchableNano 1.3 | 34 | 94% |
| com.syncleus.robocode.Dreadnaught 0.1 | 26 | 96% |
| agrach.Dalek 1.0 | 24 | 88% |
| germ.TheMind .2 | 23 | 96% |
| EBBU.Sim2 1.02 | 20 | 95% |
| mb.Beast 0.1 | 20 | 95% |
| lmk.ACPFinal 0.1 | 14 | 100% |
| skm.Ryubot 1.0 | 13 | 100% |
| mn.nano.perceptual.Impact 1.3.0 | 2 | 100% |

Hadur died in 43 of 210 rounds, at a mean tick of 427. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| mn.nano.perceptual.Impact 1.3.0 | 14 | 33% | 19 |
| EBBU.Sim2 1.02 | 8 | 19% | 28 |
| agrach.Dalek 1.0 | 7 | 16% | 36 |
| com.syncleus.robocode.Dreadnaught 0.1 | 5 | 12% | 35 |
| mb.Beast 0.1 | 3 | 7% | 23 |
| germ.TheMind .2 | 3 | 7% | 17 |
| lmk.ACPFinal 0.1 | 2 | 5% | 18 |
| stelo.UntouchableNano 1.3 | 1 | 2% | 27 |
| skm.Ryubot 1.0 | 0 | 0% | 4 |

Posture (Hadur's M records, 198 rounds): 93306 melee ticks, 29337 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 40 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (198 rounds): longest scan gap while four or more were alive 40 ticks (198 rounds over 8); rounds whose longest gap at any count was over 8: 198; robots dropped as dead without a death event: 1.

Targeting waves (198 rounds): 30010 sent, 25197 reached their opponent, 6603 virtual hits (26.2% of those reached).

## Melee bench: F38

hadur117.Hadur 3.25.1hd against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 174 over 6 battles (29.0 per battle, most in one battle 32). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.9 | 86.9 | 121 / 210 | 2.18 | 18.8% | 30148 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1hd | 1.0 | 18.8% | 121 |
| justin.Mallais 14.0 | 2.0 | 16.5% | 59 |
| bvh.mini.Freya 0.55 | 3.0 | 12.9% | 8 |
| bts.mega.Gnarly 1.4 | 4.3 | 10.8% | 11 |
| cs.Wren 1.0 | 4.7 | 10.7% | 3 |
| kdf.KoulDestroyer 1.0 | 6.0 | 9.2% | 5 |
| davidalves.net.DuelistNanoMelee 1.01 | 7.0 | 7.1% | 2 |
| kawigi.spare.SpareParts 0.7.6nosnd | 8.0 | 6.2% | 0 |
| matt.UnderDark3 2.4.34 | 9.2 | 4.2% | 1 |
| bzdp.BoxCar 2.0 | 9.8 | 3.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.7 | 89.2 | 22 / 35 | 5207 |
| 2 | 1 | 68.9 | 86.7 | 20 / 35 | 4949 |
| 3 | 1 | 69.4 | 87.6 | 21 / 35 | 5079 |
| 4 | 1 | 67.5 | 82.5 | 18 / 35 | 4783 |
| 5 | 1 | 69.1 | 88.6 | 19 / 35 | 5004 |
| 6 | 1 | 68.7 | 86.7 | 21 / 35 | 5126 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| justin.Mallais 14.0 | 83 | 71% |
| bvh.mini.Freya 0.55 | 32 | 91% |
| cs.Wren 1.0 | 15 | 93% |
| bts.mega.Gnarly 1.4 | 12 | 92% |
| kdf.KoulDestroyer 1.0 | 8 | 88% |
| kawigi.spare.SpareParts 0.7.6nosnd | 1 | 100% |
| matt.UnderDark3 2.4.34 | 1 | 0% |

Hadur died in 89 of 210 rounds, at a mean tick of 706. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| justin.Mallais 14.0 | 38 | 43% | 91 |
| cs.Wren 1.0 | 12 | 13% | 24 |
| bts.mega.Gnarly 1.4 | 11 | 12% | 33 |
| bvh.mini.Freya 0.55 | 10 | 11% | 27 |
| kdf.KoulDestroyer 1.0 | 8 | 9% | 16 |
| davidalves.net.DuelistNanoMelee 1.01 | 4 | 4% | 7 |
| kawigi.spare.SpareParts 0.7.6nosnd | 3 | 3% | 8 |
| bzdp.BoxCar 2.0 | 2 | 2% | 2 |
| matt.UnderDark3 2.4.34 | 1 | 1% | 2 |

Posture (Hadur's M records, 200 rounds): 130718 melee ticks, 44128 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 57 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (200 rounds): longest scan gap while four or more were alive 57 ticks (200 rounds over 8); rounds whose longest gap at any count was over 8: 200; robots dropped as dead without a death event: 0.

Targeting waves (200 rounds): 41688 sent, 36371 reached their opponent, 7001 virtual hits (19.2% of those reached).

## Melee bench: F39

hadur117.Hadur 3.25.1hd against 8 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 5 other Robocode JVMs running (hadur.bench.MeleeRunner x5), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 195 over 6 battles (32.5 per battle, most in one battle 41). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.7 | 93.8 | 157 / 210 | 1.50 | 23.4% | 36373 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1hd | 1.0 | 23.4% | 157 |
| bvh.fry.Freya 0.82 | 2.0 | 16.2% | 14 |
| az.Ololobot 0.2.4 | 3.0 | 13.2% | 33 |
| winamp32.micro.MicroMacro 1.0 | 5.0 | 9.5% | 3 |
| gimp.GimpBot 0.1 | 5.5 | 8.7% | 0 |
| stelo.SoRobotNanoMelee 1.2 | 5.7 | 8.2% | 3 |
| apollokidd.ApolloKidd 0.9 | 5.8 | 8.5% | 0 |
| whitesquare.robots.SkynetAdvanced 1.1 | 8.3 | 6.5% | 0 |
| dcs.Eater_of_Worlds 1.1.3-A | 8.7 | 5.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.9 | 88.2 | 21 / 35 | 5800 |
| 2 | 1 | 71.7 | 94.6 | 27 / 35 | 5940 |
| 3 | 1 | 72.0 | 95.0 | 27 / 35 | 5999 |
| 4 | 1 | 72.1 | 93.6 | 26 / 35 | 6374 |
| 5 | 1 | 71.4 | 94.3 | 25 / 35 | 5882 |
| 6 | 1 | 73.0 | 97.1 | 31 / 35 | 6378 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| bvh.fry.Freya 0.82 | 77 | 86% |
| az.Ololobot 0.2.4 | 73 | 78% |
| winamp32.micro.MicroMacro 1.0 | 13 | 85% |
| stelo.SoRobotNanoMelee 1.2 | 11 | 91% |
| gimp.GimpBot 0.1 | 8 | 100% |
| apollokidd.ApolloKidd 0.9 | 4 | 100% |
| dcs.Eater_of_Worlds 1.1.3-A | 1 | 100% |

Hadur died in 55 of 210 rounds, at a mean tick of 1129. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| bvh.fry.Freya 0.82 | 30 | 55% | 71 |
| az.Ololobot 0.2.4 | 15 | 27% | 79 |
| apollokidd.ApolloKidd 0.9 | 3 | 5% | 10 |
| winamp32.micro.MicroMacro 1.0 | 2 | 4% | 23 |
| gimp.GimpBot 0.1 | 2 | 4% | 17 |
| stelo.SoRobotNanoMelee 1.2 | 2 | 4% | 8 |
| dcs.Eater_of_Worlds 1.1.3-A | 1 | 2% | 1 |
| whitesquare.robots.SkynetAdvanced 1.1 | 0 | 0% | 1 |

Posture (Hadur's M records, 198 rounds): 149499 melee ticks, 92979 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 58 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (198 rounds): longest scan gap while four or more were alive 58 ticks (198 rounds over 8); rounds whose longest gap at any count was over 8: 198; robots dropped as dead without a death event: 0.

Targeting waves (198 rounds): 42988 sent, 38465 reached their opponent, 6566 virtual hits (17.1% of those reached).

## Melee bench: F40

hadur117.Hadur 3.25.1hd against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 188 over 6 battles (31.3 per battle, most in one battle 33). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.7 | 89.2 | 136 / 210 | 1.98 | 20.2% | 33649 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1hd | 1.0 | 20.2% | 136 |
| kawigi.mini.Coriantumr 1.1 | 2.0 | 14.5% | 36 |
| kano.gamma.KanoGamma 1.8 | 3.2 | 12.5% | 20 |
| mz.AntiGrav 1.0 | 4.0 | 11.2% | 8 |
| Polkwane.SmashMelee 1.0 | 4.8 | 10.7% | 6 |
| stelo.Randomness 1.0 | 6.3 | 8.8% | 1 |
| alpha.BlackIce 1.0 | 6.7 | 8.7% | 2 |
| amk.superstrike.SuperStrike 0.3 | 8.0 | 6.6% | 1 |
| testantiswapgun.AntiSwap 1.0 | 9.2 | 3.7% | 0 |
| sample.Corners 1.0 | 9.8 | 3.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.1 | 93.3 | 25 / 35 | 6127 |
| 2 | 1 | 68.9 | 84.1 | 20 / 35 | 5253 |
| 3 | 1 | 71.7 | 92.7 | 25 / 35 | 5608 |
| 4 | 1 | 69.2 | 86.0 | 19 / 35 | 5066 |
| 5 | 1 | 70.9 | 90.2 | 23 / 35 | 5545 |
| 6 | 1 | 71.2 | 88.6 | 24 / 35 | 6050 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kawigi.mini.Coriantumr 1.1 | 55 | 89% |
| kano.gamma.KanoGamma 1.8 | 41 | 90% |
| mz.AntiGrav 1.0 | 25 | 92% |
| Polkwane.SmashMelee 1.0 | 14 | 93% |
| stelo.Randomness 1.0 | 10 | 100% |
| alpha.BlackIce 1.0 | 3 | 100% |
| amk.superstrike.SuperStrike 0.3 | 1 | 100% |

Hadur died in 74 of 210 rounds, at a mean tick of 792. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kawigi.mini.Coriantumr 1.1 | 25 | 34% | 61 |
| kano.gamma.KanoGamma 1.8 | 16 | 22% | 60 |
| Polkwane.SmashMelee 1.0 | 8 | 11% | 20 |
| mz.AntiGrav 1.0 | 8 | 11% | 19 |
| alpha.BlackIce 1.0 | 8 | 11% | 15 |
| stelo.Randomness 1.0 | 6 | 8% | 22 |
| testantiswapgun.AntiSwap 1.0 | 2 | 3% | 5 |
| amk.superstrike.SuperStrike 0.3 | 1 | 1% | 6 |
| sample.Corners 1.0 | 0 | 0% | 2 |

Posture (Hadur's M records, 199 rounds): 144656 melee ticks, 40905 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 66 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (199 rounds): longest scan gap while four or more were alive 66 ticks (199 rounds over 8); rounds whose longest gap at any count was over 8: 199; robots dropped as dead without a death event: 0.

Targeting waves (199 rounds): 45531 sent, 40399 reached their opponent, 7524 virtual hits (18.6% of those reached).

## Melee bench: F41

hadur117.Hadur 3.25.1hd against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 139 over 6 battles (23.2 per battle, most in one battle 25). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.8 | 88.0 | 130 / 210 | 2.08 | 19.2% | 30047 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1hd | 1.0 | 19.2% | 130 |
| eem.EvBotNG v12.8 | 2.0 | 15.5% | 48 |
| ary.Swarm 1.1 | 3.3 | 13.2% | 7 |
| lessonz.robocode.Oz 0.5.0 | 3.7 | 12.8% | 16 |
| simonton.nano.MeleeSeed 1.8 | 5.0 | 10.7% | 7 |
| shrub.Silver v048 | 6.0 | 9.4% | 2 |
| zyx.nano.Ant 1.1 | 7.0 | 7.1% | 0 |
| stelo.Mirror 1.1 | 8.3 | 5.1% | 0 |
| jsal.Jsalbot 1.0 | 8.7 | 5.0% | 1 |
| acogdev.alpha 0.2 | 10.0 | 2.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.3 | 86.7 | 21 / 35 | 4921 |
| 2 | 1 | 69.8 | 87.9 | 23 / 35 | 4804 |
| 3 | 1 | 69.6 | 88.3 | 22 / 35 | 4839 |
| 4 | 1 | 71.5 | 94.0 | 25 / 35 | 5423 |
| 5 | 1 | 67.8 | 81.0 | 16 / 35 | 4845 |
| 6 | 1 | 70.6 | 90.5 | 23 / 35 | 5215 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.EvBotNG v12.8 | 79 | 80% |
| ary.Swarm 1.1 | 27 | 96% |
| lessonz.robocode.Oz 0.5.0 | 26 | 88% |
| simonton.nano.MeleeSeed 1.8 | 15 | 100% |
| shrub.Silver v048 | 3 | 67% |
| stelo.Mirror 1.1 | 1 | 100% |

Hadur died in 80 of 210 rounds, at a mean tick of 835. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.EvBotNG v12.8 | 27 | 34% | 84 |
| lessonz.robocode.Oz 0.5.0 | 19 | 24% | 41 |
| ary.Swarm 1.1 | 18 | 23% | 44 |
| simonton.nano.MeleeSeed 1.8 | 6 | 8% | 19 |
| shrub.Silver v048 | 6 | 8% | 11 |
| zyx.nano.Ant 1.1 | 3 | 4% | 5 |
| jsal.Jsalbot 1.0 | 1 | 1% | 2 |
| acogdev.alpha 0.2 | 0 | 0% | 2 |
| stelo.Mirror 1.1 | 0 | 0% | 2 |

Posture (Hadur's M records, 200 rounds): 148727 melee ticks, 76247 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 74 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (200 rounds): longest scan gap while four or more were alive 74 ticks (200 rounds over 8); rounds whose longest gap at any count was over 8: 200; robots dropped as dead without a death event: 0.

Targeting waves (200 rounds): 46357 sent, 41215 reached their opponent, 5591 virtual hits (13.6% of those reached).

## Melee bench: F42

hadur117.Hadur 3.25.1hd against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 5 other Robocode JVMs running (hadur.bench.MeleeRunner x5), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 156 over 6 battles (26.0 per battle, most in one battle 35). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.4 | 91.9 | 150 / 210 | 1.73 | 20.8% | 37009 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1hd | 1.0 | 20.8% | 150 |
| wompi.Wallaby 5.1 | 2.0 | 15.2% | 29 |
| maribo.mini.MiniQuester 0.1 | 3.3 | 13.3% | 9 |
| ara.Shera 0.88 | 3.7 | 12.8% | 20 |
| amz.NanoClone 1.41 | 5.0 | 9.0% | 2 |
| dsw.StaticD 1.0 | 6.7 | 6.7% | 0 |
| maribo.IotaCT 1.1 | 7.3 | 6.4% | 0 |
| mme.NikeEnhanced 2.0 | 7.8 | 5.6% | 0 |
| stelo.MirrorMicro 1.0 | 8.2 | 5.8% | 0 |
| de.simpleworks.robocode.bots.swiBot 1.1 | 10.0 | 4.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.3 | 94.9 | 27 / 35 | 6364 |
| 2 | 1 | 71.5 | 92.4 | 25 / 35 | 6156 |
| 3 | 1 | 70.5 | 89.5 | 24 / 35 | 5976 |
| 4 | 1 | 71.4 | 91.1 | 24 / 35 | 6124 |
| 5 | 1 | 71.6 | 92.1 | 25 / 35 | 6244 |
| 6 | 1 | 71.3 | 91.1 | 25 / 35 | 6145 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| wompi.Wallaby 5.1 | 83 | 95% |
| maribo.mini.MiniQuester 0.1 | 45 | 91% |
| ara.Shera 0.88 | 24 | 79% |
| dsw.StaticD 1.0 | 8 | 100% |
| amz.NanoClone 1.41 | 2 | 100% |
| mme.NikeEnhanced 2.0 | 1 | 100% |

Hadur died in 61 of 210 rounds, at a mean tick of 846. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| ara.Shera 0.88 | 22 | 36% | 48 |
| wompi.Wallaby 5.1 | 21 | 34% | 85 |
| maribo.mini.MiniQuester 0.1 | 7 | 11% | 49 |
| amz.NanoClone 1.41 | 6 | 10% | 9 |
| dsw.StaticD 1.0 | 3 | 5% | 11 |
| stelo.MirrorMicro 1.0 | 1 | 2% | 2 |
| de.simpleworks.robocode.bots.swiBot 1.1 | 1 | 2% | 1 |
| maribo.IotaCT 1.1 | 0 | 0% | 4 |
| mme.NikeEnhanced 2.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 199 rounds): 156546 melee ticks, 52153 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 50 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (199 rounds): longest scan gap while four or more were alive 50 ticks (199 rounds over 8); rounds whose longest gap at any count was over 8: 199; robots dropped as dead without a death event: 0.

Targeting waves (199 rounds): 47872 sent, 42863 reached their opponent, 7717 virtual hits (18.0% of those reached).

## Melee bench: F43

hadur117.Hadur 3.25.1hd against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 138 over 6 battles (23.0 per battle, most in one battle 26). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.6 | 80.1 | 42 / 210 | 2.79 | 16.3% | 26655 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| jk.melee.Neuromancer 7.12 | 1.0 | 20.3% | 138 |
| hadur117.Hadur 3.25.1hd | 2.0 | 16.3% | 42 |
| dummy.micro.Sparrow 2.5 | 3.8 | 11.7% | 8 |
| brainfade.melee.Dusk 0.44 | 3.8 | 12.3% | 20 |
| wcsv.melee.EngineerMelee 0.1 | 4.3 | 11.2% | 1 |
| Krabb.akim2.Akim2 1.1b | 6.0 | 9.4% | 1 |
| jab.DiamondStealer 5 | 7.2 | 7.6% | 0 |
| mz.NanoGod 2.02 | 7.8 | 7.0% | 0 |
| cvt.Firsty 1.0 | 9.0 | 3.7% | 0 |
| sample.SittingDuck 1.0 | 10.0 | 0.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 67.1 | 79.7 | 8 / 35 | 4696 |
| 2 | 2 | 66.7 | 80.3 | 9 / 35 | 4309 |
| 3 | 2 | 64.2 | 73.0 | 4 / 35 | 4077 |
| 4 | 2 | 68.0 | 85.7 | 9 / 35 | 4390 |
| 5 | 2 | 67.2 | 81.3 | 7 / 35 | 4677 |
| 6 | 2 | 66.8 | 80.6 | 5 / 35 | 4506 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| jk.melee.Neuromancer 7.12 | 87 | 22% |
| brainfade.melee.Dusk 0.44 | 22 | 73% |
| dummy.micro.Sparrow 2.5 | 5 | 40% |
| wcsv.melee.EngineerMelee 0.1 | 4 | 75% |
| mz.NanoGod 2.02 | 1 | 100% |
| Krabb.akim2.Akim2 1.1b | 1 | 100% |

Hadur died in 168 of 210 rounds, at a mean tick of 1227. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| jk.melee.Neuromancer 7.12 | 102 | 61% | 124 |
| brainfade.melee.Dusk 0.44 | 23 | 14% | 38 |
| dummy.micro.Sparrow 2.5 | 12 | 7% | 14 |
| wcsv.melee.EngineerMelee 0.1 | 11 | 7% | 11 |
| mz.NanoGod 2.02 | 8 | 5% | 10 |
| jab.DiamondStealer 5 | 7 | 4% | 7 |
| Krabb.akim2.Akim2 1.1b | 5 | 3% | 6 |

Posture (Hadur's M records, 200 rounds): 147641 melee ticks, 110622 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 43 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (200 rounds): longest scan gap while four or more were alive 43 ticks (200 rounds over 8); rounds whose longest gap at any count was over 8: 200; robots dropped as dead without a death event: 0.

Targeting waves (200 rounds): 45847 sent, 40668 reached their opponent, 6096 virtual hits (15.0% of those reached).

## Melee bench: F44

hadur117.Hadur 3.25.1hd against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 5 other Robocode JVMs running (hadur.bench.MeleeRunner x5), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 188 over 6 battles (31.3 per battle, most in one battle 40). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.9 | 94.9 | 171 / 210 | 1.46 | 22.3% | 39318 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1hd | 1.0 | 22.3% | 171 |
| stelo.Liblix 0.3.1 | 2.2 | 15.2% | 26 |
| tzu.TheArtOfWar 1.2 | 2.8 | 13.3% | 7 |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 4.3 | 9.2% | 0 |
| jwirde.Gort 2.0 | 4.7 | 8.9% | 3 |
| wompi.Quokka 1.6 | 6.8 | 7.3% | 2 |
| stf.PanzerGeneral 0.1 | 6.8 | 7.5% | 0 |
| disan.Chair 2.2.0 | 7.3 | 7.0% | 1 |
| sample.Crazy 1.0 | 9.3 | 4.9% | 0 |
| amk.jointstrike.JointStrike 0.2 | 9.7 | 4.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.7 | 92.4 | 26 / 35 | 6199 |
| 2 | 1 | 73.0 | 94.0 | 27 / 35 | 6648 |
| 3 | 1 | 72.6 | 95.6 | 28 / 35 | 6380 |
| 4 | 1 | 73.8 | 96.2 | 31 / 35 | 7093 |
| 5 | 1 | 72.6 | 93.7 | 28 / 35 | 6528 |
| 6 | 1 | 73.6 | 97.8 | 31 / 35 | 6470 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| stelo.Liblix 0.3.1 | 94 | 89% |
| tzu.TheArtOfWar 1.2 | 59 | 97% |
| jwirde.Gort 2.0 | 13 | 100% |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 10 | 100% |
| wompi.Quokka 1.6 | 4 | 75% |
| disan.Chair 2.2.0 | 3 | 67% |
| sample.Crazy 1.0 | 1 | 100% |
| stf.PanzerGeneral 0.1 | 1 | 100% |

Hadur died in 39 of 210 rounds, at a mean tick of 925. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| stelo.Liblix 0.3.1 | 22 | 56% | 111 |
| tzu.TheArtOfWar 1.2 | 7 | 18% | 56 |
| jwirde.Gort 2.0 | 4 | 10% | 21 |
| disan.Chair 2.2.0 | 3 | 8% | 5 |
| wompi.Quokka 1.6 | 2 | 5% | 6 |
| stf.PanzerGeneral 0.1 | 1 | 3% | 1 |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 0 | 0% | 7 |
| sample.Crazy 1.0 | 0 | 0% | 2 |
| amk.jointstrike.JointStrike 0.2 | 0 | 0% | 1 |

Posture (Hadur's M records, 198 rounds): 148687 melee ticks, 52720 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 41 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (198 rounds): longest scan gap while four or more were alive 41 ticks (198 rounds over 8); rounds whose longest gap at any count was over 8: 198; robots dropped as dead without a death event: 0.

Targeting waves (198 rounds): 49083 sent, 44134 reached their opponent, 8394 virtual hits (19.0% of those reached).

## Melee bench: F45

hadur117.Hadur 3.25.1hd against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 177 over 6 battles (29.5 per battle, most in one battle 36). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.4 | 89.4 | 113 / 210 | 1.95 | 20.4% | 35736 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1hd | 1.0 | 20.4% | 113 |
| jje.BagPuss 1.2 | 2.3 | 12.2% | 12 |
| eem.IWillFireNoBullet v2.8 | 3.2 | 11.8% | 61 |
| myl.nano.Graviton 1.10 | 4.0 | 11.0% | 7 |
| sul.Lunar 1.1 | 4.5 | 10.7% | 14 |
| hvilela.HVilela 0.9 | 6.7 | 8.5% | 1 |
| pez.mini.ChironexFleckeri 0.5 | 7.0 | 8.0% | 1 |
| fm.claire 1.7 | 7.3 | 8.0% | 0 |
| wit.Deep7 2.0 | 9.3 | 5.0% | 2 |
| abud.ThirdRobo 1.0 | 9.7 | 4.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.8 | 88.6 | 14 / 35 | 6006 |
| 2 | 1 | 71.0 | 88.9 | 21 / 35 | 6046 |
| 3 | 1 | 70.8 | 88.6 | 20 / 35 | 6151 |
| 4 | 1 | 69.4 | 87.0 | 17 / 35 | 5735 |
| 5 | 1 | 71.2 | 91.4 | 21 / 35 | 6185 |
| 6 | 1 | 70.5 | 92.1 | 20 / 35 | 5613 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.IWillFireNoBullet v2.8 | 74 | 61% |
| jje.BagPuss 1.2 | 30 | 83% |
| myl.nano.Graviton 1.10 | 19 | 79% |
| sul.Lunar 1.1 | 19 | 74% |
| pez.mini.ChironexFleckeri 0.5 | 8 | 88% |
| wit.Deep7 2.0 | 4 | 100% |
| hvilela.HVilela 0.9 | 3 | 100% |

Hadur died in 99 of 210 rounds, at a mean tick of 1547. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.IWillFireNoBullet v2.8 | 36 | 36% | 0 |
| jje.BagPuss 1.2 | 21 | 21% | 68 |
| sul.Lunar 1.1 | 15 | 15% | 51 |
| myl.nano.Graviton 1.10 | 13 | 13% | 34 |
| hvilela.HVilela 0.9 | 5 | 5% | 15 |
| pez.mini.ChironexFleckeri 0.5 | 3 | 3% | 16 |
| fm.claire 1.7 | 3 | 3% | 11 |
| wit.Deep7 2.0 | 2 | 2% | 11 |
| abud.ThirdRobo 1.0 | 0 | 0% | 3 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 201 rounds): 198211 melee ticks, 87564 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 49 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (201 rounds): longest scan gap while four or more were alive 41 ticks (201 rounds over 8); rounds whose longest gap at any count was over 8: 201; robots dropped as dead without a death event: 0.

Targeting waves (201 rounds): 57919 sent, 52923 reached their opponent, 7021 virtual hits (13.3% of those reached).

## Melee bench: F46

hadur117.Hadur 3.25.1hd against 9 opponents at once, 35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 6. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 121 over 6 battles (20.2 per battle, most in one battle 23). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.0 | 86.5 | 84 / 210 | 2.22 | 17.8% | 28274 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.25.1hd | 1.3 | 17.8% | 84 |
| rsalesc.melee.Medina 0.4.5 | 2.0 | 17.0% | 66 |
| kc.mini.Mirage 0.2 | 2.7 | 16.6% | 50 |
| mz.MicroSheep 1.0 | 4.3 | 10.0% | 2 |
| cx.Princess 1.0 | 5.0 | 9.6% | 7 |
| sadoner.killer 0.2 | 5.7 | 9.0% | 0 |
| arthord.NanoSatanMelee Beta | 7.2 | 6.8% | 1 |
| jeremyreeder.collective.Prophet 5 | 7.8 | 5.6% | 0 |
| kurios.DOSexe .9a | 9.0 | 5.0% | 0 |
| mbro.Detektor3 0.1.1 | 10.0 | 2.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 67.4 | 85.1 | 12 / 35 | 4602 |
| 2 | 1 | 67.7 | 86.3 | 12 / 35 | 4588 |
| 3 | 1 | 69.0 | 90.2 | 15 / 35 | 4765 |
| 4 | 1 | 68.4 | 85.7 | 15 / 35 | 5138 |
| 5 | 2 | 67.4 | 84.8 | 15 / 35 | 4461 |
| 6 | 1 | 68.0 | 86.7 | 15 / 35 | 4720 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kc.mini.Mirage 0.2 | 63 | 73% |
| rsalesc.melee.Medina 0.4.5 | 59 | 49% |
| cx.Princess 1.0 | 7 | 57% |
| mz.MicroSheep 1.0 | 4 | 100% |
| arthord.NanoSatanMelee Beta | 1 | 100% |

Hadur died in 126 of 210 rounds, at a mean tick of 1113. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kc.mini.Mirage 0.2 | 57 | 45% | 99 |
| rsalesc.melee.Medina 0.4.5 | 48 | 38% | 82 |
| cx.Princess 1.0 | 8 | 6% | 10 |
| sadoner.killer 0.2 | 7 | 6% | 8 |
| mz.MicroSheep 1.0 | 3 | 2% | 6 |
| jeremyreeder.collective.Prophet 5 | 2 | 2% | 3 |
| arthord.NanoSatanMelee Beta | 1 | 1% | 2 |

Posture (Hadur's M records, 201 rounds): 152892 melee ticks, 96971 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 40 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (201 rounds): longest scan gap while four or more were alive 40 ticks (201 rounds over 8); rounds whose longest gap at any count was over 8: 201; robots dropped as dead without a death event: 0.

Targeting waves (201 rounds): 42869 sent, 37561 reached their opponent, 5015 virtual hits (13.4% of those reached).

