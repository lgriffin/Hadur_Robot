# Bench suite: melee-census-317.txt

## Melee bench: F01

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 309 over 8 battles (38.6 per battle, most in one battle 50). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.0 | 90.6 | 169 / 280 | 1.85 | 20.1% | 51506 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.1 | 20.1% | 169 |
| voidious.Diamond 1.8.28 | 1.9 | 18.3% | 96 |
| sgp.JollyNinja 3.53 | 3.4 | 11.9% | 13 |
| simonton.nano.WeekendObsession_Melee 1.0 | 4.0 | 10.8% | 2 |
| lorneswork.Predator 1.0 | 5.3 | 9.8% | 1 |
| mz.MicroGodMelee 1 | 5.5 | 9.8% | 2 |
| adt.Ar2 1.0 | 6.9 | 7.3% | 0 |
| kawigi.sbf.FloodSonnet 0.9 | 8.0 | 5.1% | 0 |
| skm.butterfly 1.0 | 9.0 | 4.2% | 0 |
| mym.EdgeStalker 1.0 | 10.0 | 2.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.5 | 91.7 | 24 / 35 | 6394 |
| 2 | 1 | 71.1 | 92.4 | 21 / 35 | 6485 |
| 3 | 1 | 71.4 | 92.4 | 25 / 35 | 6497 |
| 4 | 1 | 70.9 | 88.9 | 22 / 35 | 6310 |
| 5 | 2 | 69.7 | 87.0 | 18 / 35 | 5957 |
| 6 | 1 | 71.6 | 91.1 | 21 / 35 | 6776 |
| 7 | 1 | 70.0 | 87.6 | 16 / 35 | 6508 |
| 8 | 1 | 71.5 | 93.7 | 22 / 35 | 6579 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| voidious.Diamond 1.8.28 | 167 | 65% |
| sgp.JollyNinja 3.53 | 37 | 89% |
| mz.MicroGodMelee 1 | 13 | 100% |
| lorneswork.Predator 1.0 | 6 | 83% |
| simonton.nano.WeekendObsession_Melee 1.0 | 6 | 100% |
| adt.Ar2 1.0 | 2 | 100% |
| kawigi.sbf.FloodSonnet 0.9 | 1 | 100% |

Hadur died in 114 of 280 rounds, at a mean tick of 1361. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| voidious.Diamond 1.8.28 | 74 | 65% | 190 |
| sgp.JollyNinja 3.53 | 14 | 12% | 36 |
| simonton.nano.WeekendObsession_Melee 1.0 | 11 | 10% | 14 |
| lorneswork.Predator 1.0 | 5 | 4% | 10 |
| mz.MicroGodMelee 1 | 4 | 4% | 19 |
| adt.Ar2 1.0 | 2 | 2% | 7 |
| kawigi.sbf.FloodSonnet 0.9 | 1 | 1% | 2 |
3 death(s) with no robot to name.

Posture (Hadur's M records, 264 rounds): 176106 melee ticks, 317697 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 83 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 83 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 1.

Targeting waves (264 rounds): 54529 sent, 48390 reached their opponent, 9482 virtual hits (19.6% of those reached).

## Melee bench: F02

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 412 over 8 battles (51.5 per battle, most in one battle 62). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.2 | 89.9 | 181 / 280 | 1.91 | 20.8% | 50525 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 20.8% | 181 |
| pulsar.PulsarMax 0.8.9 | 2.5 | 13.8% | 38 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 2.6 | 12.7% | 26 |
| lrem.micro.SpikeSoldier 0.4 | 4.0 | 11.3% | 4 |
| com.cohesiva.robocode.ManOwaR 1.0 | 5.0 | 10.0% | 13 |
| sch.Simone 0.3d | 6.4 | 8.3% | 8 |
| fnc.bandit.Bandit 5.2.0 | 6.9 | 7.9% | 2 |
| Noran.BitchingElk 0.054 | 7.6 | 7.1% | 7 |
| stelo.PatternRobot 1.0 | 9.0 | 4.9% | 2 |
| fullsail.SweetTea 1.1 | 10.0 | 3.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.0 | 92.7 | 27 / 35 | 6985 |
| 2 | 1 | 72.2 | 93.3 | 25 / 35 | 6522 |
| 3 | 1 | 70.5 | 87.0 | 22 / 35 | 6143 |
| 4 | 1 | 71.1 | 88.9 | 24 / 35 | 6284 |
| 5 | 1 | 69.1 | 86.3 | 16 / 35 | 5740 |
| 6 | 1 | 70.8 | 90.5 | 22 / 35 | 6089 |
| 7 | 1 | 72.9 | 92.1 | 24 / 35 | 6754 |
| 8 | 1 | 70.1 | 88.3 | 21 / 35 | 6008 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| pulsar.PulsarMax 0.8.9 | 78 | 76% |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 66 | 76% |
| com.cohesiva.robocode.ManOwaR 1.0 | 25 | 72% |
| sch.Simone 0.3d | 22 | 86% |
| lrem.micro.SpikeSoldier 0.4 | 19 | 95% |
| Noran.BitchingElk 0.054 | 14 | 79% |
| fnc.bandit.Bandit 5.2.0 | 5 | 100% |
| stelo.PatternRobot 1.0 | 1 | 100% |

Hadur died in 100 of 280 rounds, at a mean tick of 941. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pulsar.PulsarMax 0.8.9 | 35 | 35% | 81 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 19 | 19% | 75 |
| lrem.micro.SpikeSoldier 0.4 | 15 | 15% | 29 |
| sch.Simone 0.3d | 11 | 11% | 30 |
| com.cohesiva.robocode.ManOwaR 1.0 | 9 | 9% | 31 |
| Noran.BitchingElk 0.054 | 6 | 6% | 20 |
| stelo.PatternRobot 1.0 | 2 | 2% | 7 |
| fullsail.SweetTea 1.1 | 2 | 2% | 3 |
| fnc.bandit.Bandit 5.2.0 | 1 | 1% | 4 |

Posture (Hadur's M records, 264 rounds): 212553 melee ticks, 67798 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 70 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 70 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 71725 sent, 65900 reached their opponent, 11301 virtual hits (17.1% of those reached).

## Melee bench: F03

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 306 over 8 battles (38.3 per battle, most in one battle 45). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.6 | 96.2 | 254 / 280 | 1.34 | 23.0% | 63958 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 23.0% | 254 |
| radnor.DoctorBob 1.42 | 2.3 | 13.4% | 10 |
| kawigi.nano.Lib 1.0 | 3.3 | 12.5% | 8 |
| vuen.Cake 2.51 | 3.5 | 12.3% | 7 |
| urdos.URDOS 1.3 | 5.5 | 8.2% | 0 |
| adt.Ar1 2.1 | 5.6 | 8.0% | 0 |
| oa.weak.FlyMk1 0.1 | 7.5 | 6.7% | 0 |
| ghent.ArthurPanzergon 1.0.0 | 8.0 | 6.0% | 1 |
| bwbaugh.nano.Tirunculus 0.0.0a | 8.9 | 5.1% | 0 |
| de.simpleworks.robocode.bots.swiBot 1.0 | 9.5 | 4.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.8 | 96.8 | 31 / 35 | 8102 |
| 2 | 1 | 74.2 | 97.5 | 33 / 35 | 8125 |
| 3 | 1 | 74.3 | 99.7 | 34 / 35 | 7915 |
| 4 | 1 | 74.3 | 100.0 | 35 / 35 | 7850 |
| 5 | 1 | 74.7 | 99.4 | 33 / 35 | 8384 |
| 6 | 1 | 73.3 | 94.3 | 29 / 35 | 8132 |
| 7 | 1 | 73.7 | 97.5 | 34 / 35 | 7833 |
| 8 | 1 | 70.7 | 84.8 | 25 / 35 | 7617 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| vuen.Cake 2.51 | 116 | 97% |
| radnor.DoctorBob 1.42 | 91 | 100% |
| kawigi.nano.Lib 1.0 | 42 | 98% |
| adt.Ar1 2.1 | 7 | 100% |
| oa.weak.FlyMk1 0.1 | 3 | 100% |

Hadur died in 26 of 280 rounds, at a mean tick of 567. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| radnor.DoctorBob 1.42 | 8 | 31% | 88 |
| vuen.Cake 2.51 | 7 | 27% | 111 |
| bwbaugh.nano.Tirunculus 0.0.0a | 5 | 19% | 7 |
| kawigi.nano.Lib 1.0 | 2 | 8% | 40 |
| adt.Ar1 2.1 | 2 | 8% | 9 |
| ghent.ArthurPanzergon 1.0.0 | 2 | 8% | 5 |
| oa.weak.FlyMk1 0.1 | 0 | 0% | 11 |
| de.simpleworks.robocode.bots.swiBot 1.0 | 0 | 0% | 4 |
| urdos.URDOS 1.3 | 0 | 0% | 3 |

Posture (Hadur's M records, 264 rounds): 162343 melee ticks, 45436 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 62 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 62 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 47297 sent, 41139 reached their opponent, 11912 virtual hits (29.0% of those reached).

## Melee bench: F04

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 260 over 8 battles (32.5 per battle, most in one battle 45). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.7 | 88.4 | 96 / 280 | 2.05 | 19.5% | 54189 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.1 | 21.3% | 162 |
| hadur117.Hadur 3.27.1aa | 1.9 | 19.5% | 96 |
| apc.LeeroyJenkins2 1.0 | 3.0 | 13.8% | 15 |
| TNT.TNT 0.99.1 | 4.1 | 10.7% | 6 |
| josago.Jorgito 0.16 | 4.9 | 9.1% | 1 |
| css.Delitioner 0.11 | 6.3 | 7.1% | 1 |
| tj.zombie1n 1.0.1 | 7.1 | 5.9% | 0 |
| rampancy.Durandal 2.1d | 7.6 | 5.5% | 0 |
| spin.Bugstard 0.012b | 9.4 | 3.6% | 0 |
| sp.Nanos.Ember 1.1 | 9.6 | 3.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 69.9 | 84.4 | 12 / 35 | 6595 |
| 2 | 2 | 70.4 | 88.9 | 9 / 35 | 6591 |
| 3 | 1 | 72.3 | 92.7 | 19 / 35 | 7198 |
| 4 | 2 | 71.7 | 90.5 | 12 / 35 | 7074 |
| 5 | 2 | 71.9 | 91.1 | 15 / 35 | 7230 |
| 6 | 2 | 69.6 | 86.0 | 7 / 35 | 6610 |
| 7 | 2 | 70.0 | 85.7 | 11 / 35 | 6544 |
| 8 | 2 | 70.1 | 87.6 | 11 / 35 | 6347 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 184 | 40% |
| apc.LeeroyJenkins2 1.0 | 19 | 53% |
| TNT.TNT 0.99.1 | 12 | 75% |
| css.Delitioner 0.11 | 3 | 100% |
| josago.Jorgito 0.16 | 1 | 100% |

Hadur died in 186 of 280 rounds, at a mean tick of 2091. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 132 | 71% | 208 |
| apc.LeeroyJenkins2 1.0 | 32 | 17% | 42 |
| TNT.TNT 0.99.1 | 10 | 5% | 16 |
| josago.Jorgito 0.16 | 6 | 3% | 6 |
| css.Delitioner 0.11 | 2 | 1% | 4 |
| tj.zombie1n 1.0.1 | 2 | 1% | 3 |
| rampancy.Durandal 2.1d | 1 | 1% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 266 rounds): 239726 melee ticks, 365662 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 79 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 79 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 1.

Targeting waves (266 rounds): 70643 sent, 64470 reached their opponent, 9977 virtual hits (15.5% of those reached).

## Melee bench: F05

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 264 over 8 battles (33.0 per battle, most in one battle 40). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.0 | 83.9 | 92 / 280 | 2.45 | 17.7% | 41990 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.4 | 17.7% | 92 |
| cb.fire.Firestarter 2.0f | 1.9 | 17.5% | 113 |
| justin.DemonicRage 3.4 | 2.8 | 16.2% | 60 |
| wompi.Numbat 2.1 | 4.0 | 12.3% | 6 |
| ms.Ares 0.19 | 5.1 | 9.3% | 1 |
| axeBots.HataMoto 3.09 | 5.9 | 8.8% | 9 |
| supersample.SuperBoxBot 1.0 | 7.3 | 5.6% | 0 |
| davidalves.net.DuelistMicroMelee 1.4 | 8.0 | 5.0% | 0 |
| GarmBox.Oranges 1.0 | 9.3 | 4.0% | 0 |
| Queens_teamrobot.UltraRazor 1.0 | 9.5 | 3.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.7 | 85.4 | 11 / 35 | 5585 |
| 2 | 1 | 67.6 | 83.5 | 9 / 35 | 5232 |
| 3 | 1 | 69.0 | 86.0 | 15 / 35 | 5361 |
| 4 | 2 | 66.9 | 80.6 | 12 / 35 | 4732 |
| 5 | 1 | 69.9 | 88.9 | 13 / 35 | 5725 |
| 6 | 1 | 69.4 | 87.3 | 16 / 35 | 5349 |
| 7 | 2 | 66.7 | 81.6 | 9 / 35 | 5016 |
| 8 | 2 | 65.9 | 77.8 | 7 / 35 | 4990 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| cb.fire.Firestarter 2.0f | 71 | 35% |
| justin.DemonicRage 3.4 | 71 | 66% |
| wompi.Numbat 2.1 | 21 | 86% |
| axeBots.HataMoto 3.09 | 4 | 25% |
| ms.Ares 0.19 | 1 | 100% |

Hadur died in 189 of 280 rounds, at a mean tick of 1222. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| cb.fire.Firestarter 2.0f | 74 | 39% | 96 |
| justin.DemonicRage 3.4 | 69 | 37% | 117 |
| wompi.Numbat 2.1 | 18 | 10% | 34 |
| axeBots.HataMoto 3.09 | 15 | 8% | 18 |
| ms.Ares 0.19 | 6 | 3% | 9 |
| supersample.SuperBoxBot 1.0 | 3 | 2% | 3 |
| Queens_teamrobot.UltraRazor 1.0 | 2 | 1% | 2 |
| davidalves.net.DuelistMicroMelee 1.4 | 1 | 1% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 268 rounds): 206930 melee ticks, 143433 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 46 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (268 rounds): longest scan gap while four or more were alive 46 ticks (268 rounds over 8); rounds whose longest gap at any count was over 8: 268; robots dropped as dead without a death event: 0.

Targeting waves (268 rounds): 59854 sent, 53430 reached their opponent, 8998 virtual hits (16.8% of those reached).

## Melee bench: F06

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 352 over 8 battles (44.0 per battle, most in one battle 52). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.7 | 93.2 | 221 / 280 | 1.61 | 21.8% | 53599 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 21.8% | 221 |
| jekl.StoneGhost 0.7 | 2.1 | 14.8% | 28 |
| origin.SleepSiphon 1.7b | 2.9 | 13.3% | 27 |
| pe.minimelee.SandboxMiniMelee 1.1 | 4.0 | 11.3% | 2 |
| mld.Wisdom 1.0 | 5.1 | 10.2% | 1 |
| gg.Wolverine 2.0 | 5.9 | 8.1% | 1 |
| ers.nano.hawk.HawkLA 3.0m | 7.3 | 7.0% | 2 |
| DBall.NUKE 0.1 | 7.9 | 6.0% | 1 |
| spinnercat.Omen 1.0 | 8.9 | 5.2% | 0 |
| sample.Fire 1.0 | 10.0 | 2.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.5 | 94.6 | 28 / 35 | 7120 |
| 2 | 1 | 73.1 | 94.0 | 30 / 35 | 6685 |
| 3 | 1 | 71.3 | 87.3 | 23 / 35 | 6483 |
| 4 | 1 | 73.3 | 95.9 | 29 / 35 | 6735 |
| 5 | 1 | 72.8 | 93.3 | 27 / 35 | 6692 |
| 6 | 1 | 72.7 | 94.6 | 27 / 35 | 6593 |
| 7 | 1 | 72.2 | 91.1 | 28 / 35 | 6585 |
| 8 | 1 | 72.9 | 94.6 | 29 / 35 | 6706 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| jekl.StoneGhost 0.7 | 103 | 92% |
| origin.SleepSiphon 1.7b | 88 | 97% |
| pe.minimelee.SandboxMiniMelee 1.1 | 21 | 100% |
| ers.nano.hawk.HawkLA 3.0m | 7 | 100% |
| gg.Wolverine 2.0 | 7 | 100% |
| mld.Wisdom 1.0 | 6 | 100% |

Hadur died in 63 of 280 rounds, at a mean tick of 801. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| origin.SleepSiphon 1.7b | 23 | 37% | 107 |
| jekl.StoneGhost 0.7 | 16 | 25% | 72 |
| pe.minimelee.SandboxMiniMelee 1.1 | 8 | 13% | 38 |
| mld.Wisdom 1.0 | 5 | 8% | 21 |
| gg.Wolverine 2.0 | 4 | 6% | 16 |
| ers.nano.hawk.HawkLA 3.0m | 3 | 5% | 19 |
| DBall.NUKE 0.1 | 1 | 2% | 4 |
| spinnercat.Omen 1.0 | 0 | 0% | 2 |
| sample.Fire 1.0 | 0 | 0% | 1 |
3 death(s) with no robot to name.

Posture (Hadur's M records, 266 rounds): 184640 melee ticks, 61230 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 636 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 96 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 55681 sent, 49557 reached their opponent, 11185 virtual hits (22.6% of those reached).

## Melee bench: F07

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 249 over 8 battles (31.1 per battle, most in one battle 36). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.8 | 96.3 | 218 / 280 | 1.33 | 23.1% | 62594 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 23.1% | 218 |
| rsalesc.melee.Monk 0.3.6c | 2.5 | 15.8% | 27 |
| rtk.Tachikoma 1.0 | 2.5 | 15.8% | 25 |
| oog.melee.CapuletDroid 1.1 | 4.3 | 11.0% | 3 |
| franzor.Lizt 1.3.1 | 4.8 | 10.5% | 7 |
| lrem.micro.MoggFanatic 0.2 | 6.1 | 8.4% | 0 |
| exauge.GateKeeper 1.1.121g | 6.9 | 7.2% | 0 |
| skm.PateranBotlock2 1.0 | 8.0 | 4.6% | 0 |
| sample.Target 1.0 | 9.4 | 2.0% | 0 |
| drd.Dreadknoght 0.9 | 9.6 | 1.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 75.1 | 96.2 | 30 / 35 | 8191 |
| 2 | 1 | 75.2 | 97.1 | 28 / 35 | 8125 |
| 3 | 1 | 73.8 | 94.3 | 23 / 35 | 7515 |
| 4 | 1 | 74.8 | 94.6 | 25 / 35 | 7909 |
| 5 | 1 | 74.6 | 97.1 | 27 / 35 | 7702 |
| 6 | 1 | 74.9 | 97.5 | 29 / 35 | 7328 |
| 7 | 1 | 74.7 | 96.2 | 26 / 35 | 7679 |
| 8 | 1 | 75.3 | 97.5 | 30 / 35 | 8145 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rtk.Tachikoma 1.0 | 126 | 84% |
| rsalesc.melee.Monk 0.3.6c | 76 | 74% |
| oog.melee.CapuletDroid 1.1 | 31 | 94% |
| franzor.Lizt 1.3.1 | 26 | 92% |
| lrem.micro.MoggFanatic 0.2 | 1 | 100% |
| drd.Dreadknoght 0.9 | 1 | 100% |

Hadur died in 62 of 280 rounds, at a mean tick of 1379. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rtk.Tachikoma 1.0 | 32 | 52% | 135 |
| rsalesc.melee.Monk 0.3.6c | 24 | 39% | 86 |
| franzor.Lizt 1.3.1 | 3 | 5% | 8 |
| oog.melee.CapuletDroid 1.1 | 2 | 3% | 39 |
| lrem.micro.MoggFanatic 0.2 | 1 | 2% | 4 |
| exauge.GateKeeper 1.1.121g | 0 | 0% | 6 |
| skm.PateranBotlock2 1.0 | 0 | 0% | 1 |
| drd.Dreadknoght 0.9 | 0 | 0% | 1 |

Posture (Hadur's M records, 264 rounds): 229417 melee ticks, 176925 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 39 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 39 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 66480 sent, 60402 reached their opponent, 12002 virtual hits (19.9% of those reached).

## Melee bench: F08

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 477 over 8 battles (59.6 per battle, most in one battle 73). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.1 | 94.0 | 221 / 280 | 1.54 | 21.8% | 51389 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 21.8% | 221 |
| tm.Yuugao 1.0 | 2.3 | 12.8% | 21 |
| shrub.Vapour v159 | 3.1 | 12.1% | 19 |
| Krabb.sliNk.Garm 0.9u | 4.0 | 10.8% | 7 |
| com.spp.robocode.MostlyHarmless 010 | 4.8 | 9.7% | 6 |
| m3thos.Eva00 1.1 | 6.5 | 8.3% | 1 |
| jwst.DAD.DarkAndDarker 1.1 | 6.5 | 8.2% | 3 |
| qualidafial.MajorDick 1.0.1 | 7.9 | 6.7% | 2 |
| SHAM.WOW 1.4 | 9.5 | 4.8% | 0 |
| zyx.nano.BacillusComma 1.0 | 9.5 | 4.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.4 | 94.9 | 27 / 35 | 6670 |
| 2 | 1 | 73.8 | 97.8 | 32 / 35 | 6791 |
| 3 | 1 | 71.9 | 93.7 | 28 / 35 | 6390 |
| 4 | 1 | 70.7 | 90.2 | 24 / 35 | 6216 |
| 5 | 1 | 72.8 | 96.5 | 30 / 35 | 6420 |
| 6 | 1 | 71.0 | 91.4 | 26 / 35 | 6029 |
| 7 | 1 | 71.1 | 90.8 | 27 / 35 | 6212 |
| 8 | 1 | 73.0 | 96.8 | 27 / 35 | 6661 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| tm.Yuugao 1.0 | 80 | 89% |
| shrub.Vapour v159 | 60 | 82% |
| Krabb.sliNk.Garm 0.9u | 45 | 93% |
| com.spp.robocode.MostlyHarmless 010 | 33 | 94% |
| qualidafial.MajorDick 1.0.1 | 10 | 90% |
| m3thos.Eva00 1.1 | 8 | 100% |
| jwst.DAD.DarkAndDarker 1.1 | 7 | 86% |
| SHAM.WOW 1.4 | 4 | 100% |

Hadur died in 59 of 280 rounds, at a mean tick of 809. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| shrub.Vapour v159 | 17 | 29% | 69 |
| tm.Yuugao 1.0 | 13 | 22% | 92 |
| Krabb.sliNk.Garm 0.9u | 11 | 19% | 41 |
| com.spp.robocode.MostlyHarmless 010 | 5 | 8% | 32 |
| jwst.DAD.DarkAndDarker 1.1 | 4 | 7% | 17 |
| qualidafial.MajorDick 1.0.1 | 4 | 7% | 7 |
| m3thos.Eva00 1.1 | 2 | 3% | 13 |
| zyx.nano.BacillusComma 1.0 | 2 | 3% | 4 |
| SHAM.WOW 1.4 | 1 | 2% | 5 |

Posture (Hadur's M records, 264 rounds): 184658 melee ticks, 62939 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 573 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 349 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 58140 sent, 51903 reached their opponent, 10300 virtual hits (19.8% of those reached).

## Melee bench: F09

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 356 over 8 battles (44.5 per battle, most in one battle 50). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.1 | 84.0 | 140 / 280 | 2.44 | 18.3% | 39387 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.1 | 18.3% | 140 |
| positive.Portia 1.26e | 2.0 | 16.0% | 83 |
| kc.micro.Figment 1.0 | 2.9 | 13.9% | 39 |
| yagami.Tidus 0.11 | 4.5 | 10.7% | 2 |
| pedersen.Grishnakh 1.0 | 4.6 | 10.4% | 9 |
| mc2.enemy.Original 0.9 | 6.1 | 8.5% | 6 |
| dft.Calliope 5.6 | 6.8 | 7.3% | 0 |
| step.nanoPri 1.0 | 8.1 | 5.9% | 0 |
| robar.nano.Assertive_Melee 0.2 | 9.0 | 5.0% | 0 |
| rdm.Dueler 0.4x | 9.9 | 4.0% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 67.6 | 81.9 | 18 / 35 | 4778 |
| 2 | 1 | 66.8 | 79.4 | 13 / 35 | 4997 |
| 3 | 1 | 70.2 | 87.9 | 22 / 35 | 5518 |
| 4 | 1 | 69.6 | 88.9 | 22 / 35 | 5034 |
| 5 | 2 | 65.3 | 77.5 | 13 / 35 | 4371 |
| 6 | 1 | 68.8 | 87.9 | 18 / 35 | 4858 |
| 7 | 1 | 69.0 | 85.1 | 20 / 35 | 5082 |
| 8 | 1 | 67.6 | 83.5 | 14 / 35 | 4749 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| positive.Portia 1.26e | 89 | 67% |
| kc.micro.Figment 1.0 | 47 | 74% |
| pedersen.Grishnakh 1.0 | 20 | 80% |
| yagami.Tidus 0.11 | 16 | 94% |
| mc2.enemy.Original 0.9 | 11 | 82% |
| dft.Calliope 5.6 | 5 | 100% |

Hadur died in 140 of 280 rounds, at a mean tick of 831. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| positive.Portia 1.26e | 59 | 42% | 125 |
| kc.micro.Figment 1.0 | 27 | 19% | 67 |
| yagami.Tidus 0.11 | 14 | 10% | 22 |
| pedersen.Grishnakh 1.0 | 12 | 9% | 21 |
| mc2.enemy.Original 0.9 | 10 | 7% | 19 |
| robar.nano.Assertive_Melee 0.2 | 9 | 6% | 10 |
| step.nanoPri 1.0 | 5 | 4% | 6 |
| dft.Calliope 5.6 | 2 | 1% | 8 |
| rdm.Dueler 0.4x | 2 | 1% | 1 |

Posture (Hadur's M records, 268 rounds): 195281 melee ticks, 85694 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 47 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (268 rounds): longest scan gap while four or more were alive 47 ticks (268 rounds over 8); rounds whose longest gap at any count was over 8: 268; robots dropped as dead without a death event: 0.

Targeting waves (268 rounds): 61584 sent, 55697 reached their opponent, 8834 virtual hits (15.9% of those reached).

## Melee bench: F10

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 440 over 8 battles (55.0 per battle, most in one battle 63). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.8 | 96.2 | 239 / 280 | 1.35 | 22.0% | 54085 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 22.0% | 239 |
| DTF.Kludgy 1.2b | 2.0 | 14.4% | 19 |
| ne.Chimera 1.2 | 3.4 | 12.7% | 7 |
| ejb.Polaris 1.0.1 | 3.6 | 12.1% | 9 |
| tvv.micro.Antares 1.1.1 | 5.4 | 10.0% | 4 |
| vStar.RAFzilla 2.15 | 5.6 | 9.6% | 3 |
| kurios.DOSexe .9b | 7.6 | 5.3% | 0 |
| sam.Samspin 1.0 | 7.8 | 5.5% | 0 |
| Grystrion.RandomTrackerNOREV 1.0 | 8.6 | 4.7% | 0 |
| donjezza.Muncho 1.0 | 10.0 | 3.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.8 | 93.3 | 26 / 35 | 6437 |
| 2 | 1 | 73.9 | 98.1 | 31 / 35 | 7336 |
| 3 | 1 | 73.3 | 98.1 | 32 / 35 | 6803 |
| 4 | 1 | 72.7 | 96.2 | 30 / 35 | 6820 |
| 5 | 1 | 71.8 | 94.0 | 28 / 35 | 6316 |
| 6 | 1 | 72.6 | 94.6 | 30 / 35 | 6724 |
| 7 | 1 | 72.9 | 96.2 | 31 / 35 | 6977 |
| 8 | 1 | 73.5 | 98.7 | 31 / 35 | 6672 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| DTF.Kludgy 1.2b | 97 | 91% |
| ne.Chimera 1.2 | 63 | 94% |
| ejb.Polaris 1.0.1 | 58 | 95% |
| vStar.RAFzilla 2.15 | 19 | 95% |
| tvv.micro.Antares 1.1.1 | 11 | 100% |
| donjezza.Muncho 1.0 | 4 | 100% |
| kurios.DOSexe .9b | 3 | 100% |
| Grystrion.RandomTrackerNOREV 1.0 | 1 | 100% |

Hadur died in 43 of 280 rounds, at a mean tick of 902. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| DTF.Kludgy 1.2b | 23 | 53% | 97 |
| ne.Chimera 1.2 | 7 | 16% | 60 |
| ejb.Polaris 1.0.1 | 6 | 14% | 64 |
| vStar.RAFzilla 2.15 | 2 | 5% | 21 |
| kurios.DOSexe .9b | 2 | 5% | 9 |
| tvv.micro.Antares 1.1.1 | 1 | 2% | 16 |
| sam.Samspin 1.0 | 1 | 2% | 3 |
| donjezza.Muncho 1.0 | 0 | 0% | 5 |
| Grystrion.RandomTrackerNOREV 1.0 | 0 | 0% | 2 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 266 rounds): 182231 melee ticks, 74142 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 48 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 48 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 57237 sent, 51068 reached their opponent, 9794 virtual hits (19.2% of those reached).

## Melee bench: F11

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 371 over 8 battles (46.4 per battle, most in one battle 55). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.2 | 85.4 | 143 / 280 | 2.31 | 18.5% | 40929 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.1 | 18.5% | 143 |
| rz.Aleph 0.34 | 2.0 | 15.8% | 71 |
| cx.mini.Nimrod 0.55 | 2.9 | 13.0% | 27 |
| djc.DynaBot 0.1.1 | 4.0 | 10.6% | 15 |
| rdt199.Warlord 0.73 | 5.6 | 9.0% | 15 |
| br2.MobyDickBot 1.6 | 6.0 | 8.3% | 3 |
| uji.YellohFellah 1.0 | 7.3 | 7.6% | 6 |
| KiraNL.Chupacabra 0.4 | 7.4 | 7.2% | 0 |
| jeremyreeder.Vincent 2011.12.09 | 9.4 | 5.2% | 0 |
| stelo.MirrorNano 1.3 | 9.4 | 4.8% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.9 | 85.7 | 21 / 35 | 5327 |
| 2 | 1 | 68.2 | 87.6 | 18 / 35 | 4890 |
| 3 | 1 | 70.3 | 92.4 | 24 / 35 | 5342 |
| 4 | 1 | 68.1 | 86.3 | 17 / 35 | 5083 |
| 5 | 1 | 68.3 | 87.6 | 19 / 35 | 4893 |
| 6 | 1 | 67.5 | 81.6 | 15 / 35 | 5480 |
| 7 | 2 | 66.1 | 78.7 | 12 / 35 | 4641 |
| 8 | 1 | 68.1 | 83.5 | 17 / 35 | 5273 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rz.Aleph 0.34 | 81 | 72% |
| cx.mini.Nimrod 0.55 | 39 | 79% |
| djc.DynaBot 0.1.1 | 26 | 69% |
| br2.MobyDickBot 1.6 | 15 | 93% |
| rdt199.Warlord 0.73 | 12 | 75% |
| uji.YellohFellah 1.0 | 12 | 92% |
| jeremyreeder.Vincent 2011.12.09 | 1 | 100% |
| KiraNL.Chupacabra 0.4 | 1 | 100% |

Hadur died in 137 of 280 rounds, at a mean tick of 844. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rz.Aleph 0.34 | 58 | 42% | 114 |
| cx.mini.Nimrod 0.55 | 23 | 17% | 51 |
| djc.DynaBot 0.1.1 | 18 | 13% | 33 |
| rdt199.Warlord 0.73 | 17 | 12% | 31 |
| uji.YellohFellah 1.0 | 8 | 6% | 14 |
| br2.MobyDickBot 1.6 | 6 | 4% | 21 |
| KiraNL.Chupacabra 0.4 | 3 | 2% | 9 |
| stelo.MirrorNano 1.3 | 3 | 2% | 3 |
| jeremyreeder.Vincent 2011.12.09 | 1 | 1% | 3 |

Posture (Hadur's M records, 267 rounds): 204000 melee ticks, 63573 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 40 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 40 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 62887 sent, 56667 reached their opponent, 8171 virtual hits (14.4% of those reached).

## Melee bench: F12

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 351 over 8 battles (43.9 per battle, most in one battle 52). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.1 | 87.7 | 176 / 280 | 2.10 | 19.3% | 39907 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 19.3% | 176 |
| bts.wiki.RipCurl 0.9b | 2.5 | 13.7% | 31 |
| nat.PallasHawk 1.0 | 2.9 | 13.0% | 37 |
| darkcanuck.Leon 1.01 | 3.6 | 12.0% | 22 |
| brainfade.melee.Genghis 0.36 | 5.0 | 10.1% | 8 |
| jrm.Test0 1.0 | 6.5 | 7.7% | 1 |
| cs.sheldor.Talon 1.1 | 7.1 | 7.2% | 2 |
| jp.Perpy 16.0 | 7.8 | 6.5% | 0 |
| stuff.Vlad 0.1 | 9.3 | 5.4% | 1 |
| jaybot.bots.Oddball 4.0 | 9.4 | 5.0% | 2 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.3 | 94.3 | 26 / 35 | 5334 |
| 2 | 1 | 68.8 | 86.3 | 18 / 35 | 4978 |
| 3 | 1 | 69.9 | 89.5 | 24 / 35 | 5251 |
| 4 | 1 | 69.3 | 88.3 | 22 / 35 | 4829 |
| 5 | 1 | 69.6 | 88.9 | 23 / 35 | 5051 |
| 6 | 1 | 69.6 | 89.2 | 23 / 35 | 5120 |
| 7 | 1 | 69.0 | 87.6 | 23 / 35 | 4916 |
| 8 | 1 | 65.6 | 77.8 | 17 / 35 | 4428 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| bts.wiki.RipCurl 0.9b | 81 | 84% |
| nat.PallasHawk 1.0 | 57 | 77% |
| darkcanuck.Leon 1.01 | 30 | 80% |
| brainfade.melee.Genghis 0.36 | 20 | 100% |
| jrm.Test0 1.0 | 7 | 100% |
| cs.sheldor.Talon 1.1 | 6 | 100% |
| jaybot.bots.Oddball 4.0 | 6 | 83% |
| jp.Perpy 16.0 | 2 | 100% |

Hadur died in 106 of 280 rounds, at a mean tick of 672. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| nat.PallasHawk 1.0 | 32 | 30% | 72 |
| bts.wiki.RipCurl 0.9b | 28 | 26% | 77 |
| darkcanuck.Leon 1.01 | 16 | 15% | 63 |
| brainfade.melee.Genghis 0.36 | 12 | 11% | 27 |
| jrm.Test0 1.0 | 8 | 8% | 15 |
| cs.sheldor.Talon 1.1 | 4 | 4% | 10 |
| jaybot.bots.Oddball 4.0 | 2 | 2% | 10 |
| jp.Perpy 16.0 | 2 | 2% | 4 |
| stuff.Vlad 0.1 | 2 | 2% | 2 |

Posture (Hadur's M records, 266 rounds): 167227 melee ticks, 40241 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 71 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 71 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 55393 sent, 48992 reached their opponent, 8726 virtual hits (17.8% of those reached).

## Melee bench: F13

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 300 over 8 battles (37.5 per battle, most in one battle 47). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.4 | 83.8 | 126 / 280 | 2.45 | 17.4% | 39722 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.4 | 17.4% | 126 |
| mn.Combat 3.25.0 | 2.1 | 16.2% | 78 |
| ags.Glacier 0.2.11 | 2.5 | 15.9% | 44 |
| shinh.Entangled 0.3 | 4.3 | 12.0% | 28 |
| gh.micro.Gruweltje 0.7 | 4.8 | 11.1% | 2 |
| apc.Colossus2 0.17 | 6.0 | 8.1% | 0 |
| stelo.Wang 1.0 | 7.0 | 6.7% | 3 |
| maribo.FollowFire 1 | 8.4 | 4.8% | 0 |
| ayk.WallHugger 1.0 | 8.6 | 4.6% | 0 |
| sample.Tracker 1.0 | 10.0 | 3.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 67.1 | 82.9 | 13 / 35 | 5190 |
| 2 | 1 | 67.9 | 83.8 | 16 / 35 | 5081 |
| 3 | 3 | 65.7 | 79.0 | 12 / 35 | 4721 |
| 4 | 1 | 69.1 | 90.2 | 19 / 35 | 5229 |
| 5 | 2 | 66.7 | 81.6 | 14 / 35 | 4768 |
| 6 | 1 | 67.4 | 81.9 | 18 / 35 | 4992 |
| 7 | 1 | 68.2 | 86.3 | 20 / 35 | 4897 |
| 8 | 1 | 67.3 | 85.1 | 14 / 35 | 4844 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| mn.Combat 3.25.0 | 75 | 73% |
| ags.Glacier 0.2.11 | 66 | 74% |
| shinh.Entangled 0.3 | 26 | 62% |
| gh.micro.Gruweltje 0.7 | 8 | 75% |

Hadur died in 155 of 280 rounds, at a mean tick of 809. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| ags.Glacier 0.2.11 | 48 | 31% | 89 |
| mn.Combat 3.25.0 | 45 | 29% | 100 |
| shinh.Entangled 0.3 | 32 | 21% | 46 |
| gh.micro.Gruweltje 0.7 | 11 | 7% | 21 |
| stelo.Wang 1.0 | 6 | 4% | 9 |
| maribo.FollowFire 1 | 6 | 4% | 6 |
| apc.Colossus2 0.17 | 5 | 3% | 5 |
| ayk.WallHugger 1.0 | 1 | 1% | 4 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 267 rounds): 190345 melee ticks, 77627 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 129 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 129 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 53098 sent, 46329 reached their opponent, 7182 virtual hits (15.5% of those reached).

## Melee bench: F14

hadur117.Hadur 3.27.1aa against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 278 over 8 battles (34.8 per battle, most in one battle 42). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.7 | 98.6 | 267 / 280 | 1.11 | 26.0% | 59072 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 26.0% | 267 |
| simonton.micro.Sprout 1.1.3 | 2.0 | 16.1% | 10 |
| sanyi.mikrobi.Roberto 1.0 | 3.3 | 11.2% | 2 |
| Lo_Ian.Gandalf_V4 4.0 | 4.1 | 10.4% | 0 |
| sheldor.micro.PointInLineRRAL 1.0 | 5.3 | 9.5% | 1 |
| co.edu.usb.rc.LidisTron 1.0 | 5.4 | 9.7% | 0 |
| dmh.robocode.robot.RedDwarf 0.4 | 7.0 | 8.3% | 0 |
| pa.Improved 1.0 | 8.0 | 7.0% | 0 |
| sample.TrackFire 1.0 | 9.0 | 1.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.8 | 96.4 | 32 / 35 | 7016 |
| 2 | 1 | 74.5 | 96.8 | 33 / 35 | 7625 |
| 3 | 1 | 74.9 | 99.3 | 34 / 35 | 7440 |
| 4 | 1 | 75.1 | 99.3 | 34 / 35 | 7517 |
| 5 | 1 | 74.6 | 99.6 | 34 / 35 | 7083 |
| 6 | 1 | 74.8 | 98.9 | 33 / 35 | 7658 |
| 7 | 1 | 75.3 | 99.6 | 34 / 35 | 7599 |
| 8 | 1 | 74.5 | 98.9 | 33 / 35 | 7134 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| simonton.micro.Sprout 1.1.3 | 146 | 97% |
| sanyi.mikrobi.Roberto 1.0 | 56 | 98% |
| sheldor.micro.PointInLineRRAL 1.0 | 44 | 100% |
| co.edu.usb.rc.LidisTron 1.0 | 12 | 100% |
| pa.Improved 1.0 | 8 | 100% |
| Lo_Ian.Gandalf_V4 4.0 | 7 | 100% |

Hadur died in 13 of 280 rounds, at a mean tick of 727. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| simonton.micro.Sprout 1.1.3 | 9 | 69% | 132 |
| sanyi.mikrobi.Roberto 1.0 | 3 | 23% | 59 |
| co.edu.usb.rc.LidisTron 1.0 | 1 | 8% | 10 |
| sheldor.micro.PointInLineRRAL 1.0 | 0 | 0% | 45 |
| Lo_Ian.Gandalf_V4 4.0 | 0 | 0% | 14 |
| dmh.robocode.robot.RedDwarf 0.4 | 0 | 0% | 9 |
| pa.Improved 1.0 | 0 | 0% | 7 |

Posture (Hadur's M records, 265 rounds): 162212 melee ticks, 64437 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 45 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 45 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 45452 sent, 40017 reached their opponent, 10820 virtual hits (27.0% of those reached).

## Melee bench: F15

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 448 over 8 battles (56.0 per battle, most in one battle 66). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.9 | 92.0 | 199 / 280 | 1.72 | 21.4% | 52574 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 21.4% | 199 |
| kawigi.micro.Shiz 1.1 | 2.1 | 13.8% | 23 |
| emp.Yngwie 1.11 | 3.3 | 12.5% | 40 |
| mld.DustBunny 3.8 | 3.8 | 12.0% | 4 |
| cb.nano.Insomnia 1.0 | 5.3 | 9.6% | 3 |
| kawigi.robot.Girl 1.2 | 5.6 | 8.8% | 9 |
| Grystrion.TrackerWO 1.0 | 7.3 | 6.8% | 0 |
| lambdaxy.TBot 0.1 | 7.9 | 6.6% | 0 |
| divineomega.TrialBot 0.003 | 9.1 | 4.5% | 2 |
| com.cgarias.rc.AdvancedTrackerII 1.0 | 9.8 | 3.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.7 | 90.8 | 25 / 35 | 6556 |
| 2 | 1 | 72.9 | 94.6 | 25 / 35 | 6755 |
| 3 | 1 | 72.1 | 92.1 | 26 / 35 | 6459 |
| 4 | 1 | 72.2 | 93.0 | 25 / 35 | 6616 |
| 5 | 1 | 71.7 | 91.7 | 26 / 35 | 6487 |
| 6 | 1 | 72.1 | 93.0 | 25 / 35 | 6854 |
| 7 | 1 | 71.0 | 90.2 | 22 / 35 | 6250 |
| 8 | 1 | 71.8 | 90.5 | 25 / 35 | 6597 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| emp.Yngwie 1.11 | 79 | 85% |
| kawigi.micro.Shiz 1.1 | 58 | 88% |
| mld.DustBunny 3.8 | 46 | 100% |
| kawigi.robot.Girl 1.2 | 20 | 90% |
| cb.nano.Insomnia 1.0 | 11 | 91% |
| divineomega.TrialBot 0.003 | 5 | 80% |
| Grystrion.TrackerWO 1.0 | 2 | 100% |

Hadur died in 81 of 280 rounds, at a mean tick of 887. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| emp.Yngwie 1.11 | 26 | 32% | 109 |
| kawigi.micro.Shiz 1.1 | 17 | 21% | 41 |
| mld.DustBunny 3.8 | 13 | 16% | 57 |
| kawigi.robot.Girl 1.2 | 10 | 12% | 19 |
| cb.nano.Insomnia 1.0 | 8 | 10% | 16 |
| lambdaxy.TBot 0.1 | 3 | 4% | 12 |
| divineomega.TrialBot 0.003 | 2 | 2% | 18 |
| Grystrion.TrackerWO 1.0 | 2 | 2% | 6 |
| com.cgarias.rc.AdvancedTrackerII 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 265 rounds): 210020 melee ticks, 59569 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 86 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 86 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 65953 sent, 59784 reached their opponent, 10785 virtual hits (18.0% of those reached).

## Melee bench: F16

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 353 over 8 battles (44.1 per battle, most in one battle 57). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.1 | 93.4 | 223 / 280 | 1.59 | 22.3% | 56283 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 22.3% | 223 |
| gh.Griezel 0.5.2 | 2.0 | 15.4% | 30 |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 3.0 | 13.6% | 4 |
| techdude.forest.FlamingForest 1.1 | 4.8 | 10.0% | 17 |
| bvh.fnr.Fenrir 0.36l | 4.8 | 9.3% | 3 |
| tvv.nano.Polaris 1.2 | 5.6 | 8.4% | 2 |
| stelo.IntrinsicVolatility 1.4 | 6.9 | 7.1% | 0 |
| asd.Cthulhu 1.3 | 8.1 | 5.3% | 0 |
| repositorio.NanoStep 1.0 | 9.4 | 4.2% | 0 |
| divineomega.DivineBot 1.9.4.5 | 9.5 | 4.3% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.1 | 91.7 | 26 / 35 | 6625 |
| 2 | 1 | 73.1 | 94.0 | 29 / 35 | 6852 |
| 3 | 1 | 72.6 | 94.3 | 25 / 35 | 6765 |
| 4 | 1 | 72.1 | 89.2 | 28 / 35 | 6570 |
| 5 | 1 | 74.4 | 96.5 | 31 / 35 | 7309 |
| 6 | 1 | 73.4 | 94.0 | 26 / 35 | 7288 |
| 7 | 1 | 73.3 | 91.1 | 28 / 35 | 7514 |
| 8 | 1 | 74.1 | 96.5 | 30 / 35 | 7360 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| gh.Griezel 0.5.2 | 125 | 90% |
| techdude.forest.FlamingForest 1.1 | 53 | 89% |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 30 | 100% |
| bvh.fnr.Fenrir 0.36l | 13 | 100% |
| stelo.IntrinsicVolatility 1.4 | 9 | 100% |
| tvv.nano.Polaris 1.2 | 6 | 100% |
| divineomega.DivineBot 1.9.4.5 | 5 | 100% |
| asd.Cthulhu 1.3 | 1 | 100% |

Hadur died in 57 of 280 rounds, at a mean tick of 959. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| gh.Griezel 0.5.2 | 23 | 40% | 125 |
| techdude.forest.FlamingForest 1.1 | 11 | 19% | 57 |
| bvh.fnr.Fenrir 0.36l | 10 | 18% | 22 |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 7 | 12% | 43 |
| stelo.IntrinsicVolatility 1.4 | 2 | 4% | 12 |
| asd.Cthulhu 1.3 | 2 | 4% | 6 |
| tvv.nano.Polaris 1.2 | 2 | 4% | 5 |
| divineomega.DivineBot 1.9.4.5 | 0 | 0% | 7 |
| repositorio.NanoStep 1.0 | 0 | 0% | 2 |

Posture (Hadur's M records, 264 rounds): 215876 melee ticks, 98350 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 41 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 41 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 67762 sent, 61646 reached their opponent, 10890 virtual hits (17.7% of those reached).

## Melee bench: F17

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 430 over 8 battles (53.8 per battle, most in one battle 59). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.4 | 91.1 | 202 / 280 | 1.80 | 21.7% | 56930 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 21.7% | 202 |
| et.Predator 1.8 | 2.3 | 13.4% | 14 |
| cx.BlestPain 1.41 | 3.5 | 11.7% | 23 |
| oog.melee.Mercutio 1.0 | 3.5 | 12.2% | 32 |
| ahf.NanoAndrew .4 | 4.9 | 10.4% | 4 |
| maribo.melee.BMV 0.1 | 6.4 | 8.9% | 1 |
| nic.Nicator 2.4 | 6.5 | 8.6% | 3 |
| edu.otg.spr.TheTeacher 1.2 | 8.3 | 5.8% | 1 |
| tex.Longbot 0.4 | 8.8 | 5.2% | 0 |
| goblin.Bender 2.4 | 10.0 | 2.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.6 | 94.9 | 29 / 35 | 7467 |
| 2 | 1 | 71.7 | 88.9 | 22 / 35 | 6879 |
| 3 | 1 | 71.7 | 87.6 | 23 / 35 | 6967 |
| 4 | 1 | 71.5 | 89.2 | 22 / 35 | 6815 |
| 5 | 1 | 72.9 | 93.3 | 28 / 35 | 7057 |
| 6 | 1 | 71.0 | 87.3 | 25 / 35 | 6505 |
| 7 | 1 | 73.6 | 94.0 | 28 / 35 | 7564 |
| 8 | 1 | 73.3 | 93.3 | 25 / 35 | 7676 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| et.Predator 1.8 | 88 | 93% |
| oog.melee.Mercutio 1.0 | 56 | 84% |
| cx.BlestPain 1.41 | 52 | 83% |
| ahf.NanoAndrew .4 | 14 | 100% |
| maribo.melee.BMV 0.1 | 9 | 100% |
| edu.otg.spr.TheTeacher 1.2 | 4 | 100% |
| nic.Nicator 2.4 | 4 | 75% |

Hadur died in 78 of 280 rounds, at a mean tick of 917. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| et.Predator 1.8 | 26 | 33% | 93 |
| oog.melee.Mercutio 1.0 | 20 | 26% | 68 |
| cx.BlestPain 1.41 | 18 | 23% | 70 |
| ahf.NanoAndrew .4 | 8 | 10% | 19 |
| maribo.melee.BMV 0.1 | 4 | 5% | 12 |
| edu.otg.spr.TheTeacher 1.2 | 1 | 1% | 8 |
| nic.Nicator 2.4 | 1 | 1% | 8 |
| tex.Longbot 0.4 | 0 | 0% | 1 |

Posture (Hadur's M records, 266 rounds): 202733 melee ticks, 125307 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 46 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 41 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 2.

Targeting waves (266 rounds): 64287 sent, 58306 reached their opponent, 12239 virtual hits (21.0% of those reached).

## Melee bench: F18

hadur117.Hadur 3.27.1aa against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 442 over 8 battles (55.3 per battle, most in one battle 62). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.8 | 93.8 | 228 / 280 | 1.50 | 23.7% | 45761 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 23.7% | 228 |
| agd.Mooserwirt2 2.7 | 2.3 | 13.8% | 19 |
| uji.DBH 1.1 | 3.0 | 12.8% | 11 |
| sigterm.Sigterm 1.0 | 4.5 | 10.2% | 8 |
| ratosh.Nobo 0.21 | 4.8 | 10.1% | 1 |
| spinnercat.Robovirus 2.718 | 6.1 | 8.6% | 2 |
| kawigi.mini.Fhqwhgads 1.1 | 6.4 | 8.7% | 6 |
| WarfaJibril.Jibril_Warfa_Andromeda 1.11 | 8.4 | 6.1% | 1 |
| stelo.WangRobot 1.0 | 8.6 | 5.9% | 4 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.6 | 97.5 | 30 / 35 | 5679 |
| 2 | 1 | 71.9 | 92.9 | 27 / 35 | 6097 |
| 3 | 1 | 74.0 | 99.6 | 34 / 35 | 6183 |
| 4 | 1 | 72.5 | 95.4 | 31 / 35 | 5874 |
| 5 | 1 | 70.2 | 89.6 | 25 / 35 | 5324 |
| 6 | 1 | 70.9 | 90.4 | 27 / 35 | 5661 |
| 7 | 1 | 71.6 | 93.9 | 27 / 35 | 5639 |
| 8 | 1 | 70.8 | 90.7 | 27 / 35 | 5304 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| agd.Mooserwirt2 2.7 | 81 | 93% |
| uji.DBH 1.1 | 73 | 93% |
| sigterm.Sigterm 1.0 | 47 | 98% |
| kawigi.mini.Fhqwhgads 1.1 | 17 | 82% |
| ratosh.Nobo 0.21 | 11 | 91% |
| stelo.WangRobot 1.0 | 7 | 86% |
| WarfaJibril.Jibril_Warfa_Andromeda 1.11 | 5 | 80% |
| spinnercat.Robovirus 2.718 | 5 | 100% |

Hadur died in 52 of 280 rounds, at a mean tick of 787. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| agd.Mooserwirt2 2.7 | 12 | 23% | 71 |
| uji.DBH 1.1 | 10 | 19% | 54 |
| sigterm.Sigterm 1.0 | 9 | 17% | 57 |
| ratosh.Nobo 0.21 | 8 | 15% | 32 |
| kawigi.mini.Fhqwhgads 1.1 | 8 | 15% | 32 |
| WarfaJibril.Jibril_Warfa_Andromeda 1.11 | 3 | 6% | 6 |
| spinnercat.Robovirus 2.718 | 1 | 2% | 17 |
| stelo.WangRobot 1.0 | 1 | 2% | 10 |

Posture (Hadur's M records, 264 rounds): 169846 melee ticks, 71333 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 49 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 49 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 49971 sent, 44498 reached their opponent, 9541 virtual hits (21.4% of those reached).

## Melee bench: F19

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 401 over 8 battles (50.1 per battle, most in one battle 65). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.5 | 98.9 | 269 / 280 | 1.10 | 23.4% | 56520 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 23.4% | 269 |
| davidalves.net.DuelistMiniMelee 1.2 | 2.0 | 14.6% | 3 |
| mld.Infinity 2.2 | 3.3 | 12.2% | 3 |
| krillr.mini.JointStrike 2.0.0 | 4.1 | 11.3% | 3 |
| erdnis.Rover 0.3 | 4.6 | 10.7% | 1 |
| patson.PatsonTestBot 1.0 | 6.3 | 8.1% | 1 |
| mbh.Mbh 0.1 | 7.0 | 7.3% | 0 |
| pac.ABC 2.1 | 7.8 | 6.0% | 0 |
| pbg.R2D2 1.0 | 9.0 | 5.2% | 0 |
| pedersen.Moron 2.0 | 10.0 | 1.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 75.0 | 99.0 | 34 / 35 | 7359 |
| 2 | 1 | 74.8 | 99.4 | 34 / 35 | 7147 |
| 3 | 1 | 74.3 | 98.7 | 34 / 35 | 6948 |
| 4 | 1 | 74.6 | 98.7 | 33 / 35 | 7208 |
| 5 | 1 | 74.1 | 99.0 | 34 / 35 | 6763 |
| 6 | 1 | 74.4 | 98.7 | 33 / 35 | 7043 |
| 7 | 1 | 74.9 | 99.4 | 34 / 35 | 7127 |
| 8 | 1 | 74.1 | 98.1 | 33 / 35 | 6925 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| davidalves.net.DuelistMiniMelee 1.2 | 166 | 99% |
| krillr.mini.JointStrike 2.0.0 | 46 | 100% |
| erdnis.Rover 0.3 | 20 | 95% |
| mld.Infinity 2.2 | 19 | 100% |
| patson.PatsonTestBot 1.0 | 9 | 100% |
| pac.ABC 2.1 | 5 | 100% |
| pbg.R2D2 1.0 | 4 | 100% |
| mbh.Mbh 0.1 | 1 | 100% |

Hadur died in 11 of 280 rounds, at a mean tick of 588. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| krillr.mini.JointStrike 2.0.0 | 5 | 45% | 43 |
| erdnis.Rover 0.3 | 3 | 27% | 39 |
| davidalves.net.DuelistMiniMelee 1.2 | 1 | 9% | 89 |
| mld.Infinity 2.2 | 1 | 9% | 43 |
| pbg.R2D2 1.0 | 1 | 9% | 11 |
| patson.PatsonTestBot 1.0 | 0 | 0% | 22 |
| pac.ABC 2.1 | 0 | 0% | 13 |
| mbh.Mbh 0.1 | 0 | 0% | 13 |

Posture (Hadur's M records, 264 rounds): 162351 melee ticks, 47412 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 33 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 33 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 53144 sent, 47004 reached their opponent, 10661 virtual hits (22.7% of those reached).

## Melee bench: F20

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 310 over 8 battles (38.8 per battle, most in one battle 46). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.6 | 95.1 | 226 / 280 | 1.44 | 22.9% | 58931 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 22.9% | 226 |
| trm.Wrekt 1.1.6.f | 2.0 | 15.2% | 25 |
| fwb.Nine 1.0.1 | 3.6 | 11.2% | 13 |
| catcat20.Rabbit 0.001 | 4.0 | 10.5% | 14 |
| nz.jdc.nano.GridFu 1.0 | 4.5 | 10.1% | 1 |
| m3thos.mini.Eva01 0.5.5 | 5.9 | 8.5% | 2 |
| bayen.nut.Squirrel 1.615 | 7.4 | 6.9% | 0 |
| ntc.ControlledChaos 1.1.4 | 8.0 | 5.7% | 0 |
| djdjdj.NanoSkunk10 1.0 | 8.8 | 5.1% | 0 |
| sample.MyFirstJuniorRobot 1.0 | 9.9 | 3.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.8 | 96.2 | 29 / 35 | 7198 |
| 2 | 1 | 73.8 | 97.1 | 32 / 35 | 7032 |
| 3 | 1 | 73.1 | 93.0 | 27 / 35 | 7323 |
| 4 | 1 | 73.9 | 96.8 | 29 / 35 | 7494 |
| 5 | 1 | 72.4 | 92.1 | 24 / 35 | 7003 |
| 6 | 1 | 73.9 | 93.7 | 27 / 35 | 7926 |
| 7 | 1 | 73.9 | 95.9 | 28 / 35 | 7392 |
| 8 | 1 | 74.1 | 95.9 | 30 / 35 | 7563 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| trm.Wrekt 1.1.6.f | 139 | 89% |
| catcat20.Rabbit 0.001 | 46 | 85% |
| fwb.Nine 1.0.1 | 46 | 98% |
| nz.jdc.nano.GridFu 1.0 | 7 | 100% |
| bayen.nut.Squirrel 1.615 | 5 | 100% |
| m3thos.mini.Eva01 0.5.5 | 5 | 80% |
| ntc.ControlledChaos 1.1.4 | 2 | 100% |

Hadur died in 56 of 280 rounds, at a mean tick of 1029. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| trm.Wrekt 1.1.6.f | 30 | 54% | 124 |
| catcat20.Rabbit 0.001 | 12 | 21% | 62 |
| fwb.Nine 1.0.1 | 9 | 16% | 37 |
| nz.jdc.nano.GridFu 1.0 | 2 | 4% | 22 |
| m3thos.mini.Eva01 0.5.5 | 1 | 2% | 13 |
| bayen.nut.Squirrel 1.615 | 1 | 2% | 12 |
| ntc.ControlledChaos 1.1.4 | 0 | 0% | 5 |
| sample.MyFirstJuniorRobot 1.0 | 0 | 0% | 3 |
| djdjdj.NanoSkunk10 1.0 | 0 | 0% | 2 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 266 rounds): 209664 melee ticks, 77787 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 38 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 38 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 1.

Targeting waves (266 rounds): 63053 sent, 56940 reached their opponent, 12162 virtual hits (21.4% of those reached).

## Melee bench: F21

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 232 over 8 battles (29.0 per battle, most in one battle 37). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.1 | 93.8 | 228 / 280 | 1.55 | 22.2% | 55204 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 22.2% | 228 |
| eem.EvBot v4.6.16 | 2.0 | 15.6% | 38 |
| dummy.mini.Scimitar 1.01 | 3.0 | 13.7% | 5 |
| cf.RiO.RiOx 4.2.1 | 4.0 | 11.7% | 5 |
| eld.Hmm 1.0 | 5.3 | 8.0% | 6 |
| oa.weak.BotherBot 0.1 | 5.9 | 7.5% | 0 |
| PSW.Relentless 0.1 | 7.8 | 5.8% | 0 |
| fire219.CatBot 1.0 | 8.0 | 5.7% | 0 |
| el.JumpShoot 0.2 | 8.3 | 5.5% | 0 |
| arthord.MannyPacquiao Beta | 9.9 | 4.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.3 | 95.9 | 32 / 35 | 6752 |
| 2 | 1 | 72.6 | 92.4 | 28 / 35 | 6674 |
| 3 | 1 | 73.0 | 91.1 | 27 / 35 | 7031 |
| 4 | 1 | 73.7 | 97.1 | 29 / 35 | 7062 |
| 5 | 1 | 73.0 | 92.4 | 28 / 35 | 7067 |
| 6 | 1 | 72.2 | 93.0 | 26 / 35 | 6585 |
| 7 | 1 | 74.0 | 94.9 | 29 / 35 | 7450 |
| 8 | 1 | 72.5 | 94.0 | 29 / 35 | 6583 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.EvBot v4.6.16 | 162 | 91% |
| dummy.mini.Scimitar 1.01 | 41 | 95% |
| cf.RiO.RiOx 4.2.1 | 31 | 100% |
| eld.Hmm 1.0 | 12 | 67% |
| oa.weak.BotherBot 0.1 | 1 | 100% |
| arthord.MannyPacquiao Beta | 1 | 100% |

Hadur died in 53 of 280 rounds, at a mean tick of 954. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.EvBot v4.6.16 | 21 | 40% | 133 |
| dummy.mini.Scimitar 1.01 | 9 | 17% | 71 |
| cf.RiO.RiOx 4.2.1 | 7 | 13% | 35 |
| eld.Hmm 1.0 | 7 | 13% | 27 |
| PSW.Relentless 0.1 | 5 | 9% | 5 |
| arthord.MannyPacquiao Beta | 1 | 2% | 1 |
| el.JumpShoot 0.2 | 1 | 2% | 1 |
| fire219.CatBot 1.0 | 1 | 2% | 1 |
| oa.weak.BotherBot 0.1 | 0 | 0% | 3 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 265 rounds): 216626 melee ticks, 105747 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 40 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 40 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 1.

Targeting waves (265 rounds): 61625 sent, 55654 reached their opponent, 9708 virtual hits (17.4% of those reached).

## Melee bench: F22

hadur117.Hadur 3.27.1aa against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 337 over 8 battles (42.1 per battle, most in one battle 50). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.4 | 90.7 | 173 / 280 | 1.75 | 21.8% | 41482 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 21.8% | 173 |
| pe.SandboxDT 2.71m | 2.3 | 16.3% | 54 |
| kvk.HebusLeTroll 0.35 | 2.9 | 15.6% | 35 |
| jlm.javaDisturbance 0.59 | 3.9 | 12.9% | 11 |
| bigpete.Stewie 1.0 | 5.0 | 10.6% | 4 |
| yk.JahRoslav 1.1 | 6.4 | 6.8% | 1 |
| tad.Dalek98 0.98 | 7.0 | 6.0% | 0 |
| gg.Squaraus 0.6 | 7.6 | 5.6% | 0 |
| pbg.NinjaX 1.2 | 9.0 | 4.3% | 2 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.7 | 88.9 | 20 / 35 | 4932 |
| 2 | 1 | 68.6 | 83.9 | 22 / 35 | 4788 |
| 3 | 1 | 71.7 | 93.6 | 22 / 35 | 5532 |
| 4 | 1 | 71.1 | 91.1 | 24 / 35 | 5527 |
| 5 | 1 | 72.4 | 95.4 | 25 / 35 | 5476 |
| 6 | 1 | 70.0 | 91.8 | 19 / 35 | 5057 |
| 7 | 1 | 70.2 | 91.4 | 19 / 35 | 5227 |
| 8 | 1 | 69.5 | 89.3 | 22 / 35 | 4943 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| pe.SandboxDT 2.71m | 83 | 67% |
| kvk.HebusLeTroll 0.35 | 72 | 76% |
| jlm.javaDisturbance 0.59 | 48 | 88% |
| bigpete.Stewie 1.0 | 17 | 94% |
| yk.JahRoslav 1.1 | 4 | 75% |
| tad.Dalek98 0.98 | 1 | 100% |

Hadur died in 108 of 280 rounds, at a mean tick of 950. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pe.SandboxDT 2.71m | 41 | 38% | 106 |
| kvk.HebusLeTroll 0.35 | 33 | 31% | 74 |
| jlm.javaDisturbance 0.59 | 21 | 19% | 62 |
| bigpete.Stewie 1.0 | 9 | 8% | 20 |
| tad.Dalek98 0.98 | 3 | 3% | 7 |
| yk.JahRoslav 1.1 | 1 | 1% | 6 |
| pbg.NinjaX 1.2 | 0 | 0% | 2 |

Posture (Hadur's M records, 266 rounds): 200526 melee ticks, 69395 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 49 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 49 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 1.

Targeting waves (266 rounds): 57484 sent, 52049 reached their opponent, 7310 virtual hits (14.0% of those reached).

## Melee bench: F23

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 234 over 8 battles (29.3 per battle, most in one battle 35). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 75.6 | 98.2 | 260 / 280 | 1.16 | 24.2% | 62313 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 24.2% | 260 |
| pe.SandboxLump 1.52 | 2.1 | 15.5% | 12 |
| cre.Karolos 0.32 | 2.9 | 14.0% | 7 |
| stelo.AreaTargetingBot 1.1 | 4.4 | 9.7% | 0 |
| stelo.RamTrackSurfer 1.2 | 5.0 | 9.3% | 1 |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 6.0 | 8.8% | 0 |
| cw.megas.Blade 0.8 | 6.6 | 8.5% | 0 |
| sample.Walls 1.0 | 8.0 | 6.5% | 0 |
| cli.WasteOfAmmo 1.0 | 9.1 | 2.1% | 0 |
| rrh.Iwillfindyou 2.0 | 9.9 | 1.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 76.3 | 99.7 | 34 / 35 | 8012 |
| 2 | 1 | 75.0 | 96.2 | 31 / 35 | 7652 |
| 3 | 1 | 75.0 | 98.4 | 33 / 35 | 7563 |
| 4 | 1 | 75.9 | 99.0 | 33 / 35 | 7902 |
| 5 | 1 | 75.5 | 96.5 | 31 / 35 | 7946 |
| 6 | 1 | 75.5 | 97.8 | 33 / 35 | 7665 |
| 7 | 1 | 75.7 | 98.4 | 31 / 35 | 7832 |
| 8 | 1 | 76.0 | 99.4 | 34 / 35 | 7741 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| pe.SandboxLump 1.52 | 131 | 95% |
| cre.Karolos 0.32 | 96 | 96% |
| stelo.RamTrackSurfer 1.2 | 18 | 100% |
| stelo.AreaTargetingBot 1.1 | 12 | 100% |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 5 | 100% |
| cw.megas.Blade 0.8 | 4 | 100% |
| sample.Walls 1.0 | 3 | 100% |

Hadur died in 20 of 280 rounds, at a mean tick of 786. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pe.SandboxLump 1.52 | 7 | 35% | 128 |
| cre.Karolos 0.32 | 7 | 35% | 70 |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 2 | 10% | 13 |
| cw.megas.Blade 0.8 | 2 | 10% | 7 |
| stelo.RamTrackSurfer 1.2 | 1 | 5% | 29 |
| stelo.AreaTargetingBot 1.1 | 1 | 5% | 26 |
| rrh.Iwillfindyou 2.0 | 0 | 0% | 1 |
| sample.Walls 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 264 rounds): 152755 melee ticks, 58560 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 50 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 50 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 45190 sent, 39102 reached their opponent, 12109 virtual hits (31.0% of those reached).

## Melee bench: F24

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 320 over 8 battles (40.0 per battle, most in one battle 46). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.5 | 87.7 | 164 / 280 | 2.10 | 19.4% | 42851 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 19.4% | 164 |
| rz.GlowBlowMelee 1.4 | 2.6 | 13.6% | 33 |
| florent.XSeries.X2 0.12 | 3.5 | 12.8% | 32 |
| davidalves.Phoenix 0.54 | 3.6 | 12.6% | 34 |
| pedersen.Ugluk 1.1.1 | 4.4 | 11.5% | 11 |
| oog.melee.Corsair 1.0 | 5.9 | 9.5% | 4 |
| lunchie.Lunchbox 0.93 | 7.6 | 5.6% | 0 |
| stelo.SoJNanoMelee 1.1 | 8.0 | 5.8% | 2 |
| as.FrankTheTank 1.3 | 8.8 | 4.9% | 0 |
| evd.X1 0.01 | 9.6 | 4.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.4 | 89.2 | 23 / 35 | 5473 |
| 2 | 1 | 69.4 | 87.6 | 21 / 35 | 5250 |
| 3 | 1 | 70.1 | 90.2 | 21 / 35 | 5312 |
| 4 | 1 | 70.4 | 87.9 | 24 / 35 | 5638 |
| 5 | 1 | 69.2 | 87.0 | 20 / 35 | 5420 |
| 6 | 1 | 68.6 | 86.3 | 16 / 35 | 5243 |
| 7 | 1 | 68.7 | 85.1 | 17 / 35 | 5432 |
| 8 | 1 | 69.6 | 88.6 | 22 / 35 | 5083 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rz.GlowBlowMelee 1.4 | 66 | 80% |
| davidalves.Phoenix 0.54 | 45 | 76% |
| florent.XSeries.X2 0.12 | 43 | 70% |
| pedersen.Ugluk 1.1.1 | 34 | 91% |
| oog.melee.Corsair 1.0 | 16 | 94% |

Hadur died in 117 of 280 rounds, at a mean tick of 763. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| davidalves.Phoenix 0.54 | 30 | 26% | 65 |
| rz.GlowBlowMelee 1.4 | 29 | 25% | 81 |
| florent.XSeries.X2 0.12 | 28 | 24% | 53 |
| pedersen.Ugluk 1.1.1 | 12 | 10% | 27 |
| oog.melee.Corsair 1.0 | 10 | 9% | 28 |
| lunchie.Lunchbox 0.93 | 3 | 3% | 8 |
| stelo.SoJNanoMelee 1.1 | 2 | 2% | 8 |
| as.FrankTheTank 1.3 | 2 | 2% | 7 |
| evd.X1 0.01 | 1 | 1% | 2 |

Posture (Hadur's M records, 264 rounds): 179812 melee ticks, 62006 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 64 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 64 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 56763 sent, 50521 reached their opponent, 9076 virtual hits (18.0% of those reached).

## Melee bench: F25

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 303 over 8 battles (37.9 per battle, most in one battle 43). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.3 | 90.4 | 207 / 280 | 1.86 | 20.2% | 40517 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 20.2% | 207 |
| voidious.mini.BrokenSword 2.0.3 | 2.3 | 13.7% | 16 |
| voidious.micro.BlitzBat 1.05 | 3.1 | 12.0% | 17 |
| jdw.Hurricane 1.4 | 3.6 | 11.7% | 22 |
| ds.Oo 2.2 | 5.6 | 8.8% | 4 |
| gre.svman4.Morfeas 1.4.1 | 6.0 | 8.8% | 11 |
| awesomeness.Elite 1.0 | 6.6 | 7.6% | 2 |
| adt.Ar2 1.1 | 8.0 | 7.0% | 2 |
| gjr.Cephalosporin 0.1 | 8.8 | 5.8% | 2 |
| amk.ChumbaMini 0.2 | 10.0 | 4.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.2 | 93.3 | 27 / 35 | 5442 |
| 2 | 1 | 71.5 | 94.0 | 29 / 35 | 5333 |
| 3 | 1 | 71.0 | 93.3 | 27 / 35 | 5032 |
| 4 | 1 | 70.5 | 89.2 | 29 / 35 | 5141 |
| 5 | 1 | 71.3 | 93.0 | 28 / 35 | 5286 |
| 6 | 1 | 69.7 | 89.8 | 23 / 35 | 4872 |
| 7 | 1 | 69.1 | 87.6 | 22 / 35 | 4720 |
| 8 | 1 | 67.9 | 82.9 | 22 / 35 | 4691 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| voidious.mini.BrokenSword 2.0.3 | 75 | 97% |
| jdw.Hurricane 1.4 | 53 | 92% |
| voidious.micro.BlitzBat 1.05 | 48 | 94% |
| ds.Oo 2.2 | 16 | 94% |
| awesomeness.Elite 1.0 | 13 | 100% |
| gre.svman4.Morfeas 1.4.1 | 8 | 75% |
| adt.Ar2 1.1 | 5 | 80% |
| amk.ChumbaMini 0.2 | 2 | 100% |
| gjr.Cephalosporin 0.1 | 1 | 0% |

Hadur died in 76 of 280 rounds, at a mean tick of 601. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| jdw.Hurricane 1.4 | 21 | 28% | 54 |
| voidious.micro.BlitzBat 1.05 | 13 | 17% | 47 |
| voidious.mini.BrokenSword 2.0.3 | 11 | 14% | 87 |
| ds.Oo 2.2 | 8 | 11% | 30 |
| adt.Ar2 1.1 | 6 | 8% | 14 |
| gre.svman4.Morfeas 1.4.1 | 5 | 7% | 19 |
| awesomeness.Elite 1.0 | 5 | 7% | 11 |
| gjr.Cephalosporin 0.1 | 3 | 4% | 10 |
| amk.ChumbaMini 0.2 | 3 | 4% | 6 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 264 rounds): 162136 melee ticks, 37237 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 40 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 40 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 55223 sent, 49113 reached their opponent, 8317 virtual hits (16.9% of those reached).

## Melee bench: F26

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 367 over 8 battles (45.9 per battle, most in one battle 56). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.5 | 96.5 | 232 / 280 | 1.31 | 23.3% | 63368 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 23.3% | 232 |
| ak.Fermat 2.0 | 2.0 | 14.1% | 27 |
| lrem.Spectre 0.4.4 | 3.1 | 12.5% | 12 |
| shu.nitro.LENIN .T34 | 3.9 | 11.6% | 6 |
| js.PinBall 1.6 | 5.1 | 10.0% | 1 |
| jaybot.adv.bots.JayBot 2.0 | 6.0 | 9.1% | 0 |
| fullsail.LaxativeTeaTwo 1.0 | 7.4 | 7.5% | 2 |
| gh.mini.GrubbmOne 1.0 | 7.5 | 7.2% | 0 |
| sample.SpinBot 1.0 | 9.0 | 4.0% | 0 |
| logiblocs.SittingDroid 1.0 | 10.0 | 0.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.7 | 97.8 | 29 / 35 | 8036 |
| 2 | 1 | 75.5 | 99.0 | 32 / 35 | 8204 |
| 3 | 1 | 75.5 | 99.0 | 32 / 35 | 8261 |
| 4 | 1 | 73.2 | 92.4 | 24 / 35 | 7732 |
| 5 | 1 | 73.5 | 94.3 | 27 / 35 | 7549 |
| 6 | 1 | 75.0 | 98.1 | 31 / 35 | 8004 |
| 7 | 1 | 74.7 | 96.5 | 29 / 35 | 7978 |
| 8 | 1 | 74.0 | 95.2 | 28 / 35 | 7604 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| ak.Fermat 2.0 | 98 | 84% |
| lrem.Spectre 0.4.4 | 67 | 90% |
| shu.nitro.LENIN .T34 | 54 | 94% |
| js.PinBall 1.6 | 24 | 100% |
| jaybot.adv.bots.JayBot 2.0 | 9 | 100% |
| fullsail.LaxativeTeaTwo 1.0 | 5 | 100% |

Hadur died in 48 of 280 rounds, at a mean tick of 976. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| ak.Fermat 2.0 | 28 | 58% | 91 |
| lrem.Spectre 0.4.4 | 11 | 23% | 59 |
| shu.nitro.LENIN .T34 | 4 | 8% | 65 |
| js.PinBall 1.6 | 3 | 6% | 30 |
| fullsail.LaxativeTeaTwo 1.0 | 1 | 2% | 14 |
| sample.SpinBot 1.0 | 1 | 2% | 1 |
| jaybot.adv.bots.JayBot 2.0 | 0 | 0% | 15 |
| gh.mini.GrubbmOne 1.0 | 0 | 0% | 4 |

Posture (Hadur's M records, 264 rounds): 200761 melee ticks, 62790 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 24 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 24 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 61366 sent, 55286 reached their opponent, 13030 virtual hits (23.6% of those reached).

## Melee bench: F27

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 315 over 8 battles (39.4 per battle, most in one battle 52). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.7 | 89.5 | 222 / 280 | 1.95 | 20.8% | 48006 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 20.8% | 222 |
| mk.Alpha 0.2.1 | 2.0 | 13.7% | 28 |
| EH.Eagle 1.0.6 | 3.3 | 11.0% | 6 |
| joe.ADinosaur 1.0 | 5.8 | 8.9% | 1 |
| wee.Gem 1.8.4 | 5.9 | 8.8% | 11 |
| techdude.kombat.FlamingKombat 1.5 | 6.0 | 8.6% | 2 |
| sheldor.melee.nano.TestMelee 0.1 | 6.3 | 8.7% | 5 |
| throxbot.ThroxBot 0.1 | 6.8 | 7.9% | 6 |
| caimano.Furia_Ceca 0.22 | 8.4 | 7.2% | 1 |
| cs.Grudge 1.0 | 9.8 | 4.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 65.5 | 66.0 | 17 / 35 | 5880 |
| 2 | 1 | 65.0 | 65.7 | 18 / 35 | 5756 |
| 3 | 1 | 73.0 | 97.5 | 31 / 35 | 6546 |
| 4 | 1 | 72.7 | 98.4 | 33 / 35 | 5948 |
| 5 | 1 | 72.0 | 97.5 | 31 / 35 | 5811 |
| 6 | 1 | 73.2 | 98.4 | 32 / 35 | 6585 |
| 7 | 1 | 71.1 | 95.6 | 28 / 35 | 5400 |
| 8 | 1 | 72.6 | 96.8 | 32 / 35 | 6080 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| mk.Alpha 0.2.1 | 148 | 93% |
| EH.Eagle 1.0.6 | 37 | 97% |
| throxbot.ThroxBot 0.1 | 19 | 79% |
| joe.ADinosaur 1.0 | 8 | 100% |
| techdude.kombat.FlamingKombat 1.5 | 8 | 100% |
| caimano.Furia_Ceca 0.22 | 7 | 100% |
| sheldor.melee.nano.TestMelee 0.1 | 7 | 100% |
| wee.Gem 1.8.4 | 5 | 80% |

Hadur died in 58 of 280 rounds, at a mean tick of 578. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| cs.Grudge 1.0 | 16 | 28% | 17 |
| mk.Alpha 0.2.1 | 12 | 21% | 104 |
| EH.Eagle 1.0.6 | 8 | 14% | 53 |
| throxbot.ThroxBot 0.1 | 6 | 10% | 23 |
| joe.ADinosaur 1.0 | 6 | 10% | 20 |
| caimano.Furia_Ceca 0.22 | 5 | 9% | 11 |
| sheldor.melee.nano.TestMelee 0.1 | 2 | 3% | 20 |
| wee.Gem 1.8.4 | 2 | 3% | 12 |
| techdude.kombat.FlamingKombat 1.5 | 1 | 2% | 19 |

Posture (Hadur's M records, 264 rounds): 158220 melee ticks, 47978 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 42 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 42 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 1.

Targeting waves (264 rounds): 50230 sent, 44179 reached their opponent, 9821 virtual hits (22.2% of those reached).

## Melee bench: F28

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 345 over 8 battles (43.1 per battle, most in one battle 52). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.9 | 90.8 | 201 / 280 | 1.83 | 20.0% | 41536 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 20.0% | 201 |
| kid.test.NightFox .2 | 2.0 | 14.6% | 25 |
| uji.Antique 1.0 | 3.3 | 11.7% | 24 |
| pfvicm.Sobieski 7.2.3b | 4.5 | 10.4% | 5 |
| qohnil.blot.BlotBot 3.61 | 4.8 | 10.1% | 13 |
| amk.ChumbaWumba 0.3 | 6.3 | 8.3% | 4 |
| ahr.ice.Ice 1.0.2 | 6.5 | 7.9% | 5 |
| matt.advanced.Katana 1.0 | 8.0 | 6.3% | 2 |
| stelo.PianistNano 1.2 | 9.4 | 5.3% | 1 |
| stelo.Lifestealer 1.0 | 9.4 | 5.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.1 | 86.0 | 23 / 35 | 4674 |
| 2 | 1 | 69.9 | 91.7 | 25 / 35 | 4942 |
| 3 | 1 | 70.1 | 91.7 | 27 / 35 | 5074 |
| 4 | 1 | 71.5 | 96.2 | 28 / 35 | 5355 |
| 5 | 1 | 71.7 | 95.6 | 29 / 35 | 5757 |
| 6 | 1 | 70.0 | 90.5 | 24 / 35 | 5380 |
| 7 | 1 | 69.2 | 87.9 | 23 / 35 | 5201 |
| 8 | 1 | 68.9 | 86.7 | 22 / 35 | 5153 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kid.test.NightFox .2 | 121 | 95% |
| uji.Antique 1.0 | 58 | 88% |
| qohnil.blot.BlotBot 3.61 | 14 | 93% |
| amk.ChumbaWumba 0.3 | 10 | 100% |
| pfvicm.Sobieski 7.2.3b | 7 | 86% |
| ahr.ice.Ice 1.0.2 | 6 | 67% |
| stelo.PianistNano 1.2 | 2 | 50% |
| matt.advanced.Katana 1.0 | 1 | 100% |

Hadur died in 79 of 280 rounds, at a mean tick of 637. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| uji.Antique 1.0 | 15 | 19% | 74 |
| kid.test.NightFox .2 | 15 | 19% | 62 |
| pfvicm.Sobieski 7.2.3b | 15 | 19% | 32 |
| qohnil.blot.BlotBot 3.61 | 14 | 18% | 43 |
| amk.ChumbaWumba 0.3 | 9 | 11% | 26 |
| ahr.ice.Ice 1.0.2 | 6 | 8% | 21 |
| stelo.PianistNano 1.2 | 3 | 4% | 4 |
| matt.advanced.Katana 1.0 | 1 | 1% | 16 |
| stelo.Lifestealer 1.0 | 1 | 1% | 1 |

Posture (Hadur's M records, 265 rounds): 165686 melee ticks, 44338 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 31 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 31 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 1.

Targeting waves (265 rounds): 54202 sent, 48105 reached their opponent, 7568 virtual hits (15.7% of those reached).

## Melee bench: F29

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 332 over 8 battles (41.5 per battle, most in one battle 50). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.2 | 92.5 | 194 / 280 | 1.68 | 21.3% | 46408 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 21.3% | 194 |
| deewiant.Anomaly 0.2 | 2.5 | 14.7% | 38 |
| zyx.mega.YersiniaPestis 3.1 | 2.5 | 14.5% | 37 |
| myl.micro.Troodon 1.10 | 4.1 | 11.9% | 6 |
| jok.PheonixM 0.1.2 | 4.9 | 10.3% | 7 |
| ph.melee.ArcherME 0.3 | 6.0 | 8.2% | 0 |
| fullsail.TimbotNoPrediction 1.0 | 7.3 | 6.0% | 0 |
| DBall.Anarchy 0.1 | 7.9 | 5.5% | 0 |
| ap.Frederick 1.1 | 9.0 | 4.3% | 0 |
| jangs.ns51 1.0 | 9.9 | 3.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.7 | 90.8 | 24 / 35 | 5693 |
| 2 | 1 | 71.3 | 88.6 | 21 / 35 | 5941 |
| 3 | 1 | 72.5 | 94.6 | 26 / 35 | 5720 |
| 4 | 1 | 72.0 | 90.5 | 20 / 35 | 6154 |
| 5 | 1 | 72.6 | 94.3 | 25 / 35 | 5591 |
| 6 | 1 | 72.7 | 95.2 | 25 / 35 | 6024 |
| 7 | 1 | 73.1 | 96.2 | 28 / 35 | 5846 |
| 8 | 1 | 71.3 | 89.8 | 25 / 35 | 5439 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| deewiant.Anomaly 0.2 | 99 | 81% |
| zyx.mega.YersiniaPestis 3.1 | 74 | 84% |
| myl.micro.Troodon 1.10 | 25 | 100% |
| jok.PheonixM 0.1.2 | 23 | 91% |
| ph.melee.ArcherME 0.3 | 3 | 100% |
| jangs.ns51 1.0 | 2 | 100% |

Hadur died in 86 of 280 rounds, at a mean tick of 969. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| deewiant.Anomaly 0.2 | 36 | 42% | 114 |
| zyx.mega.YersiniaPestis 3.1 | 32 | 37% | 99 |
| jok.PheonixM 0.1.2 | 9 | 10% | 26 |
| myl.micro.Troodon 1.10 | 8 | 9% | 20 |
| ph.melee.ArcherME 0.3 | 1 | 1% | 8 |
| DBall.Anarchy 0.1 | 0 | 0% | 7 |
| fullsail.TimbotNoPrediction 1.0 | 0 | 0% | 2 |

Posture (Hadur's M records, 264 rounds): 216451 melee ticks, 90128 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 33 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 33 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 1.

Targeting waves (264 rounds): 66974 sent, 60939 reached their opponent, 9511 virtual hits (15.6% of those reached).

## Melee bench: F30

hadur117.Hadur 3.27.1aa against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 237 over 8 battles (29.6 per battle, most in one battle 39). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.5 | 84.3 | 143 / 280 | 2.26 | 20.4% | 41319 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 20.4% | 143 |
| darkcanuck.B26354 1.06 | 2.1 | 15.4% | 66 |
| stelo.PastFuture 2.3.2 | 3.3 | 14.4% | 24 |
| oog.melee.Capulet 1.2 | 3.6 | 14.0% | 31 |
| intruder.PrairieWolf 2.61 | 5.3 | 9.7% | 8 |
| tripphippy.Alice 1.1 | 6.1 | 8.7% | 3 |
| ntc.Opposite 1.5 | 7.0 | 8.0% | 2 |
| fowl3628800.LightningBolt 2.6.0 | 7.6 | 6.4% | 3 |
| GarmBox.Anger 1.0 | 9.0 | 3.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.9 | 90.7 | 23 / 35 | 5498 |
| 2 | 1 | 69.4 | 83.6 | 20 / 35 | 5529 |
| 3 | 1 | 68.1 | 85.4 | 16 / 35 | 5050 |
| 4 | 1 | 67.9 | 82.1 | 17 / 35 | 5101 |
| 5 | 1 | 68.8 | 86.8 | 17 / 35 | 5122 |
| 6 | 1 | 66.5 | 78.6 | 14 / 35 | 5123 |
| 7 | 1 | 67.9 | 83.6 | 20 / 35 | 4650 |
| 8 | 1 | 68.4 | 83.6 | 16 / 35 | 5246 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| darkcanuck.B26354 1.06 | 73 | 70% |
| oog.melee.Capulet 1.2 | 61 | 69% |
| stelo.PastFuture 2.3.2 | 41 | 78% |
| intruder.PrairieWolf 2.61 | 12 | 92% |
| tripphippy.Alice 1.1 | 5 | 100% |
| ntc.Opposite 1.5 | 3 | 33% |
| fowl3628800.LightningBolt 2.6.0 | 3 | 33% |

Hadur died in 137 of 280 rounds, at a mean tick of 877. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| darkcanuck.B26354 1.06 | 45 | 33% | 96 |
| oog.melee.Capulet 1.2 | 33 | 24% | 73 |
| stelo.PastFuture 2.3.2 | 22 | 16% | 55 |
| tripphippy.Alice 1.1 | 11 | 8% | 15 |
| fowl3628800.LightningBolt 2.6.0 | 11 | 8% | 14 |
| ntc.Opposite 1.5 | 9 | 7% | 9 |
| intruder.PrairieWolf 2.61 | 4 | 3% | 16 |
| GarmBox.Anger 1.0 | 2 | 1% | 2 |

Posture (Hadur's M records, 268 rounds): 204945 melee ticks, 72258 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 89 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (268 rounds): longest scan gap while four or more were alive 89 ticks (268 rounds over 8); rounds whose longest gap at any count was over 8: 268; robots dropped as dead without a death event: 0.

Targeting waves (268 rounds): 57532 sent, 51847 reached their opponent, 9345 virtual hits (18.0% of those reached).

## Melee bench: F31

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 311 over 8 battles (38.9 per battle, most in one battle 49). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.8 | 83.3 | 133 / 280 | 2.50 | 18.0% | 39363 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.1 | 18.0% | 133 |
| abc.Shadow 3.84i | 1.9 | 16.8% | 88 |
| gh.mini.Griezel 0.2 | 3.1 | 13.3% | 40 |
| d414.nano.Quantum 1.0.0 | 4.1 | 11.5% | 13 |
| spinnercat.micro.Tyger 0.1 | 4.8 | 10.6% | 3 |
| gh.nano.Grofvuil 0.2 | 6.0 | 8.1% | 2 |
| timmit.nano.TimDog 0.33 | 7.1 | 6.6% | 0 |
| fm.mammillarias 1.3 | 8.8 | 5.2% | 0 |
| Gecko.ultimateGeckoBot 1.0 | 9.0 | 5.1% | 0 |
| tlp.ThreeLeggedPig 1 | 9.1 | 4.8% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.5 | 85.7 | 16 / 35 | 5015 |
| 2 | 1 | 64.6 | 72.4 | 14 / 35 | 4662 |
| 3 | 1 | 67.9 | 84.4 | 18 / 35 | 4873 |
| 4 | 1 | 67.8 | 82.9 | 15 / 35 | 4981 |
| 5 | 1 | 68.7 | 87.3 | 17 / 35 | 4983 |
| 6 | 1 | 70.0 | 88.6 | 23 / 35 | 5026 |
| 7 | 2 | 68.7 | 84.8 | 16 / 35 | 5128 |
| 8 | 1 | 66.4 | 80.3 | 14 / 35 | 4695 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| abc.Shadow 3.84i | 78 | 82% |
| gh.mini.Griezel 0.2 | 61 | 72% |
| d414.nano.Quantum 1.0.0 | 20 | 80% |
| spinnercat.micro.Tyger 0.1 | 6 | 100% |
| tlp.ThreeLeggedPig 1 | 1 | 100% |
| timmit.nano.TimDog 0.33 | 1 | 100% |
| Gecko.ultimateGeckoBot 1.0 | 1 | 100% |

Hadur died in 147 of 280 rounds, at a mean tick of 807. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| gh.mini.Griezel 0.2 | 49 | 33% | 97 |
| abc.Shadow 3.84i | 44 | 30% | 108 |
| spinnercat.micro.Tyger 0.1 | 15 | 10% | 17 |
| d414.nano.Quantum 1.0.0 | 14 | 10% | 26 |
| timmit.nano.TimDog 0.33 | 8 | 5% | 9 |
| gh.nano.Grofvuil 0.2 | 6 | 4% | 9 |
| Gecko.ultimateGeckoBot 1.0 | 6 | 4% | 7 |
| fm.mammillarias 1.3 | 5 | 3% | 6 |
| tlp.ThreeLeggedPig 1 | 0 | 0% | 1 |

Posture (Hadur's M records, 265 rounds): 199235 melee ticks, 56782 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 56 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 56 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 60652 sent, 54411 reached their opponent, 9048 virtual hits (16.6% of those reached).

## Melee bench: F32

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 387 over 8 battles (48.4 per battle, most in one battle 59). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.3 | 92.7 | 214 / 280 | 1.66 | 20.4% | 43618 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 20.4% | 214 |
| kawigi.sbf.FloodHT 0.9.2 | 2.0 | 13.9% | 31 |
| apc.botM 3.0 | 3.3 | 11.7% | 17 |
| lxx.ConceptA 0.8 | 3.9 | 10.4% | 7 |
| vjik.UnViolation 1.1 | 5.5 | 9.2% | 4 |
| bayen.UbaMicro 1.4 | 5.9 | 8.4% | 1 |
| panzer.Panzer 0.2 | 7.5 | 7.2% | 1 |
| conscience.Electron 1.3g | 8.0 | 6.7% | 0 |
| yk.JahMicro 1.0 | 8.0 | 6.9% | 5 |
| donjezza.Jezza 1.0 | 10.0 | 5.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.6 | 88.6 | 23 / 35 | 4981 |
| 2 | 1 | 71.2 | 95.6 | 28 / 35 | 5686 |
| 3 | 1 | 68.9 | 89.5 | 23 / 35 | 5170 |
| 4 | 1 | 71.4 | 94.0 | 30 / 35 | 5822 |
| 5 | 1 | 71.9 | 96.5 | 30 / 35 | 5863 |
| 6 | 1 | 69.7 | 87.9 | 25 / 35 | 5689 |
| 7 | 1 | 69.1 | 91.7 | 24 / 35 | 4986 |
| 8 | 1 | 71.5 | 97.5 | 31 / 35 | 5421 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kawigi.sbf.FloodHT 0.9.2 | 131 | 85% |
| apc.botM 3.0 | 51 | 90% |
| lxx.ConceptA 0.8 | 24 | 75% |
| vjik.UnViolation 1.1 | 14 | 79% |
| bayen.UbaMicro 1.4 | 8 | 100% |
| donjezza.Jezza 1.0 | 7 | 100% |
| panzer.Panzer 0.2 | 7 | 100% |
| yk.JahMicro 1.0 | 6 | 83% |
| conscience.Electron 1.3g | 1 | 100% |

Hadur died in 67 of 280 rounds, at a mean tick of 724. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kawigi.sbf.FloodHT 0.9.2 | 20 | 30% | 106 |
| lxx.ConceptA 0.8 | 17 | 25% | 33 |
| apc.botM 3.0 | 12 | 18% | 67 |
| vjik.UnViolation 1.1 | 6 | 9% | 27 |
| panzer.Panzer 0.2 | 5 | 7% | 10 |
| yk.JahMicro 1.0 | 3 | 4% | 12 |
| bayen.UbaMicro 1.4 | 2 | 3% | 11 |
| conscience.Electron 1.3g | 1 | 1% | 6 |
| donjezza.Jezza 1.0 | 1 | 1% | 6 |

Posture (Hadur's M records, 264 rounds): 158999 melee ticks, 74743 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 74 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 74 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 2.

Targeting waves (264 rounds): 51971 sent, 45890 reached their opponent, 8673 virtual hits (18.9% of those reached).

## Melee bench: F33

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 381 over 8 battles (47.6 per battle, most in one battle 58). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.4 | 90.3 | 189 / 280 | 1.87 | 20.8% | 47621 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 20.8% | 189 |
| maribo.Quester 0.3 | 2.0 | 15.5% | 37 |
| sheldor.melee.nano.NaturalScience 1.2.1 | 3.3 | 12.3% | 23 |
| gre.svman4.Leonidas 1.3.2 | 3.9 | 11.2% | 13 |
| labg.Cataclysm 2.05 | 5.1 | 10.3% | 12 |
| baal.nano.N 1.42 | 6.4 | 8.1% | 1 |
| kinsen.melee.Angsaichmophobia 1.8c | 6.4 | 8.5% | 4 |
| sanja.First 0.1 | 8.5 | 5.2% | 0 |
| zyx.micro.Ant 1.1 | 8.5 | 5.2% | 0 |
| com.blogspot.malinkody.DestrobotMalin 1.0 | 10.0 | 3.0% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.3 | 86.7 | 20 / 35 | 5680 |
| 2 | 1 | 70.8 | 88.3 | 24 / 35 | 5778 |
| 3 | 1 | 70.2 | 87.3 | 21 / 35 | 5690 |
| 4 | 1 | 72.4 | 94.0 | 27 / 35 | 6102 |
| 5 | 1 | 73.1 | 94.3 | 29 / 35 | 6494 |
| 6 | 1 | 72.3 | 93.7 | 26 / 35 | 5962 |
| 7 | 1 | 72.2 | 93.0 | 25 / 35 | 6089 |
| 8 | 1 | 69.9 | 85.4 | 17 / 35 | 5826 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| maribo.Quester 0.3 | 91 | 87% |
| sheldor.melee.nano.NaturalScience 1.2.1 | 53 | 91% |
| gre.svman4.Leonidas 1.3.2 | 34 | 91% |
| labg.Cataclysm 2.05 | 25 | 84% |
| kinsen.melee.Angsaichmophobia 1.8c | 6 | 100% |
| zyx.micro.Ant 1.1 | 2 | 100% |
| sanja.First 0.1 | 1 | 100% |
| baal.nano.N 1.42 | 1 | 100% |

Hadur died in 93 of 280 rounds, at a mean tick of 916. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| maribo.Quester 0.3 | 41 | 44% | 104 |
| sheldor.melee.nano.NaturalScience 1.2.1 | 16 | 17% | 62 |
| gre.svman4.Leonidas 1.3.2 | 14 | 15% | 40 |
| kinsen.melee.Angsaichmophobia 1.8c | 8 | 9% | 11 |
| labg.Cataclysm 2.05 | 7 | 8% | 37 |
| baal.nano.N 1.42 | 4 | 4% | 15 |
| zyx.micro.Ant 1.1 | 2 | 2% | 8 |
| sanja.First 0.1 | 1 | 1% | 2 |
| com.blogspot.malinkody.DestrobotMalin 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 264 rounds): 217761 melee ticks, 71638 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 278 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 74 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 66885 sent, 60867 reached their opponent, 9292 virtual hits (15.3% of those reached).

## Melee bench: F34

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 288 over 8 battles (36.0 per battle, most in one battle 42). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.2 | 92.3 | 186 / 280 | 1.69 | 21.0% | 51328 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 21.0% | 186 |
| kid.Gladiator .7.2 | 2.4 | 15.7% | 35 |
| stelo.Spread 0.9 | 2.6 | 15.6% | 47 |
| jcs.Seth 1.8 | 4.4 | 10.6% | 8 |
| tcf.Reach 3 | 4.6 | 10.5% | 4 |
| cli.Dancer 1.1 | 6.1 | 8.6% | 0 |
| ratosh.Wesco 1.4 | 6.9 | 7.3% | 0 |
| amk.Punbot.Punbot 0.01 | 8.0 | 4.8% | 0 |
| sample.VelociRobot 1.0 | 9.3 | 3.2% | 0 |
| sample.RamFire 1.0 | 9.8 | 2.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.6 | 87.0 | 20 / 35 | 5968 |
| 2 | 1 | 71.5 | 90.8 | 21 / 35 | 6125 |
| 3 | 1 | 72.0 | 92.4 | 23 / 35 | 6244 |
| 4 | 1 | 72.0 | 93.0 | 24 / 35 | 6121 |
| 5 | 1 | 71.6 | 89.8 | 18 / 35 | 6638 |
| 6 | 1 | 73.3 | 94.6 | 27 / 35 | 6943 |
| 7 | 1 | 73.1 | 95.9 | 26 / 35 | 6538 |
| 8 | 1 | 73.2 | 94.9 | 27 / 35 | 6751 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| stelo.Spread 0.9 | 102 | 80% |
| kid.Gladiator .7.2 | 81 | 81% |
| jcs.Seth 1.8 | 31 | 94% |
| tcf.Reach 3 | 7 | 86% |
| ratosh.Wesco 1.4 | 2 | 100% |
| amk.Punbot.Punbot 0.01 | 1 | 100% |

Hadur died in 94 of 280 rounds, at a mean tick of 1020. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kid.Gladiator .7.2 | 42 | 45% | 104 |
| stelo.Spread 0.9 | 31 | 33% | 105 |
| jcs.Seth 1.8 | 9 | 10% | 40 |
| tcf.Reach 3 | 9 | 10% | 19 |
| cli.Dancer 1.1 | 2 | 2% | 6 |
| ratosh.Wesco 1.4 | 1 | 1% | 4 |
| amk.Punbot.Punbot 0.01 | 0 | 0% | 2 |

Posture (Hadur's M records, 266 rounds): 215414 melee ticks, 112206 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 64 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 64 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 63676 sent, 57503 reached their opponent, 9982 virtual hits (17.4% of those reached).

## Melee bench: F35

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 240 over 8 battles (30.0 per battle, most in one battle 33). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.0 | 83.9 | 87 / 280 | 2.45 | 17.2% | 36573 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| cz.libors.Ogi v1 | 1.1 | 18.7% | 160 |
| hadur117.Hadur 3.27.1aa | 1.9 | 17.2% | 87 |
| gh.mini.Gruwel 0.9 | 3.4 | 12.6% | 18 |
| dmh.robocode.robot.BlackDeath 9.2 | 4.0 | 12.1% | 14 |
| rz.HawkOnFire 0.1 | 4.6 | 11.5% | 3 |
| wit.Chuliath 1.0 | 6.4 | 6.7% | 1 |
| amk.ShizzleStiX.ShizzleStiX 0.6 | 7.3 | 6.3% | 0 |
| myl.nano.KomoriNinja 1.1 | 7.6 | 5.9% | 0 |
| dans.Cinnamon 1.2 | 9.1 | 4.7% | 0 |
| stelo.MyAgileRobot 0.2 | 9.6 | 4.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 65.5 | 81.3 | 7 / 35 | 4360 |
| 2 | 2 | 67.9 | 85.7 | 14 / 35 | 4608 |
| 3 | 2 | 68.4 | 87.9 | 12 / 35 | 4985 |
| 4 | 2 | 66.2 | 81.9 | 7 / 35 | 4532 |
| 5 | 2 | 67.0 | 83.8 | 11 / 35 | 4634 |
| 6 | 1 | 68.0 | 87.9 | 13 / 35 | 4568 |
| 7 | 2 | 65.5 | 78.4 | 11 / 35 | 4316 |
| 8 | 2 | 67.4 | 84.4 | 12 / 35 | 4570 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| cz.libors.Ogi v1 | 134 | 34% |
| gh.mini.Gruwel 0.9 | 25 | 88% |
| dmh.robocode.robot.BlackDeath 9.2 | 19 | 53% |
| rz.HawkOnFire 0.1 | 10 | 90% |
| wit.Chuliath 1.0 | 1 | 100% |

Hadur died in 195 of 280 rounds, at a mean tick of 1099. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| cz.libors.Ogi v1 | 111 | 57% | 156 |
| gh.mini.Gruwel 0.9 | 27 | 14% | 52 |
| dmh.robocode.robot.BlackDeath 9.2 | 26 | 13% | 34 |
| rz.HawkOnFire 0.1 | 16 | 8% | 20 |
| amk.ShizzleStiX.ShizzleStiX 0.6 | 6 | 3% | 7 |
| wit.Chuliath 1.0 | 3 | 2% | 5 |
| stelo.MyAgileRobot 0.2 | 2 | 1% | 2 |
| myl.nano.KomoriNinja 1.1 | 1 | 1% | 2 |
| dans.Cinnamon 1.2 | 1 | 1% | 1 |
2 death(s) with no robot to name.

Posture (Hadur's M records, 268 rounds): 189317 melee ticks, 141686 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 41 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (268 rounds): longest scan gap while four or more were alive 41 ticks (268 rounds over 8); rounds whose longest gap at any count was over 8: 268; robots dropped as dead without a death event: 0.

Targeting waves (268 rounds): 55551 sent, 49317 reached their opponent, 7468 virtual hits (15.1% of those reached).

## Melee bench: F36

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 376 over 8 battles (47.0 per battle, most in one battle 55). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.7 | 95.8 | 233 / 280 | 1.38 | 22.9% | 55412 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 22.9% | 233 |
| bzdp.Pansy 2.1 | 2.8 | 12.1% | 8 |
| alpha.RainingFire 1.0 | 2.9 | 12.0% | 15 |
| bvh.micro.Freya 0.3 | 4.5 | 10.8% | 14 |
| mz.Cork 0.1 | 4.8 | 10.9% | 5 |
| bvh.mini.Fenrir 0.39 | 6.0 | 9.6% | 1 |
| m3thos.Eva02 0.7.1 | 6.1 | 9.5% | 1 |
| dl.BetterWalls 1.0 | 8.1 | 4.7% | 1 |
| squidM.TentalceMeleeNano 1.1 | 9.0 | 4.1% | 0 |
| sample.MyFirstRobot 1.0 | 9.9 | 3.4% | 2 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.4 | 97.8 | 31 / 35 | 7035 |
| 2 | 1 | 73.4 | 95.6 | 29 / 35 | 6750 |
| 3 | 1 | 73.7 | 96.2 | 27 / 35 | 6926 |
| 4 | 1 | 74.0 | 96.2 | 30 / 35 | 7086 |
| 5 | 1 | 73.8 | 95.6 | 30 / 35 | 6931 |
| 6 | 1 | 73.6 | 95.9 | 30 / 35 | 6745 |
| 7 | 1 | 74.0 | 97.5 | 30 / 35 | 7023 |
| 8 | 1 | 72.5 | 91.4 | 26 / 35 | 6916 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| bzdp.Pansy 2.1 | 65 | 94% |
| bvh.micro.Freya 0.3 | 59 | 90% |
| alpha.RainingFire 1.0 | 46 | 78% |
| mz.Cork 0.1 | 32 | 100% |
| bvh.mini.Fenrir 0.39 | 25 | 96% |
| m3thos.Eva02 0.7.1 | 25 | 96% |
| sample.MyFirstRobot 1.0 | 2 | 100% |
| dl.BetterWalls 1.0 | 1 | 100% |

Hadur died in 47 of 280 rounds, at a mean tick of 887. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| alpha.RainingFire 1.0 | 14 | 30% | 47 |
| bvh.micro.Freya 0.3 | 14 | 30% | 47 |
| bzdp.Pansy 2.1 | 10 | 21% | 65 |
| m3thos.Eva02 0.7.1 | 4 | 9% | 43 |
| bvh.mini.Fenrir 0.39 | 3 | 6% | 18 |
| mz.Cork 0.1 | 1 | 2% | 45 |
| dl.BetterWalls 1.0 | 1 | 2% | 7 |
| sample.MyFirstRobot 1.0 | 0 | 0% | 4 |
| squidM.TentalceMeleeNano 1.1 | 0 | 0% | 1 |

Posture (Hadur's M records, 265 rounds): 189991 melee ticks, 57956 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 41 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 41 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 60974 sent, 54946 reached their opponent, 11493 virtual hits (20.9% of those reached).

## Melee bench: F37

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 386 over 8 battles (48.3 per battle, most in one battle 58). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.6 | 89.8 | 215 / 280 | 1.92 | 20.2% | 51209 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 20.2% | 215 |
| com.syncleus.robocode.Dreadnaught 0.1 | 3.1 | 10.8% | 16 |
| EBBU.Sim2 1.02 | 3.9 | 9.9% | 4 |
| germ.TheMind .2 | 4.3 | 9.8% | 7 |
| agrach.Dalek 1.0 | 5.5 | 8.8% | 7 |
| mn.nano.perceptual.Impact 1.3.0 | 5.8 | 9.1% | 3 |
| stelo.UntouchableNano 1.3 | 6.1 | 8.7% | 16 |
| lmk.ACPFinal 0.1 | 7.4 | 8.3% | 3 |
| mb.Beast 0.1 | 8.8 | 7.5% | 7 |
| skm.Ryubot 1.0 | 9.3 | 6.9% | 2 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.1 | 89.5 | 25 / 35 | 6230 |
| 2 | 1 | 69.0 | 87.0 | 24 / 35 | 6546 |
| 3 | 1 | 70.4 | 92.1 | 29 / 35 | 6538 |
| 4 | 1 | 70.3 | 91.7 | 30 / 35 | 6472 |
| 5 | 1 | 67.6 | 83.8 | 24 / 35 | 5964 |
| 6 | 1 | 70.1 | 92.4 | 26 / 35 | 6568 |
| 7 | 1 | 70.4 | 91.7 | 30 / 35 | 6492 |
| 8 | 1 | 69.8 | 90.2 | 27 / 35 | 6399 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| com.syncleus.robocode.Dreadnaught 0.1 | 34 | 97% |
| agrach.Dalek 1.0 | 33 | 100% |
| stelo.UntouchableNano 1.3 | 32 | 84% |
| germ.TheMind .2 | 32 | 100% |
| lmk.ACPFinal 0.1 | 28 | 100% |
| EBBU.Sim2 1.02 | 28 | 96% |
| mb.Beast 0.1 | 21 | 86% |
| skm.Ryubot 1.0 | 12 | 100% |
| mn.nano.perceptual.Impact 1.3.0 | 7 | 71% |

Hadur died in 65 of 280 rounds, at a mean tick of 419. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| mn.nano.perceptual.Impact 1.3.0 | 22 | 34% | 35 |
| stelo.UntouchableNano 1.3 | 10 | 15% | 37 |
| mb.Beast 0.1 | 8 | 12% | 25 |
| com.syncleus.robocode.Dreadnaught 0.1 | 6 | 9% | 53 |
| agrach.Dalek 1.0 | 6 | 9% | 39 |
| EBBU.Sim2 1.02 | 6 | 9% | 29 |
| germ.TheMind .2 | 4 | 6% | 23 |
| lmk.ACPFinal 0.1 | 3 | 5% | 30 |
| skm.Ryubot 1.0 | 0 | 0% | 4 |

Posture (Hadur's M records, 264 rounds): 123417 melee ticks, 28179 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 45 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 45 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 39780 sent, 33854 reached their opponent, 9867 virtual hits (29.1% of those reached).

## Melee bench: F38

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 304 over 8 battles (38.0 per battle, most in one battle 42). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.7 | 89.9 | 187 / 280 | 1.91 | 20.2% | 47534 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 20.2% | 187 |
| justin.Mallais 14.0 | 2.0 | 15.6% | 51 |
| bvh.mini.Freya 0.55 | 3.1 | 12.5% | 13 |
| bts.mega.Gnarly 1.4 | 4.4 | 11.3% | 13 |
| cs.Wren 1.0 | 5.3 | 9.9% | 6 |
| kdf.KoulDestroyer 1.0 | 5.3 | 9.8% | 8 |
| davidalves.net.DuelistNanoMelee 1.01 | 7.4 | 6.8% | 1 |
| kawigi.spare.SpareParts 0.7.6nosnd | 7.6 | 6.5% | 2 |
| matt.UnderDark3 2.4.34 | 9.1 | 4.0% | 0 |
| bzdp.BoxCar 2.0 | 9.9 | 3.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.7 | 85.7 | 22 / 35 | 5719 |
| 2 | 1 | 69.8 | 85.7 | 22 / 35 | 5923 |
| 3 | 1 | 72.1 | 94.9 | 27 / 35 | 6250 |
| 4 | 1 | 71.4 | 91.7 | 27 / 35 | 5848 |
| 5 | 1 | 70.7 | 89.8 | 22 / 35 | 6060 |
| 6 | 1 | 70.2 | 89.5 | 21 / 35 | 5751 |
| 7 | 1 | 71.2 | 90.8 | 23 / 35 | 6116 |
| 8 | 1 | 70.7 | 91.1 | 23 / 35 | 5867 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| justin.Mallais 14.0 | 122 | 84% |
| bvh.mini.Freya 0.55 | 32 | 94% |
| bts.mega.Gnarly 1.4 | 30 | 90% |
| kdf.KoulDestroyer 1.0 | 17 | 82% |
| cs.Wren 1.0 | 11 | 82% |
| kawigi.spare.SpareParts 0.7.6nosnd | 4 | 75% |
| matt.UnderDark3 2.4.34 | 2 | 100% |

Hadur died in 95 of 280 rounds, at a mean tick of 727. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| justin.Mallais 14.0 | 37 | 39% | 126 |
| bvh.mini.Freya 0.55 | 17 | 18% | 41 |
| kdf.KoulDestroyer 1.0 | 12 | 13% | 18 |
| bts.mega.Gnarly 1.4 | 11 | 12% | 50 |
| kawigi.spare.SpareParts 0.7.6nosnd | 7 | 7% | 11 |
| cs.Wren 1.0 | 6 | 6% | 22 |
| davidalves.net.DuelistNanoMelee 1.01 | 3 | 3% | 6 |
| matt.UnderDark3 2.4.34 | 1 | 1% | 4 |
| bzdp.BoxCar 2.0 | 0 | 0% | 2 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 264 rounds): 174896 melee ticks, 58079 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 49 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 49 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 54921 sent, 48506 reached their opponent, 9932 virtual hits (20.5% of those reached).

## Melee bench: F39

hadur117.Hadur 3.27.1aa against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 290 over 8 battles (36.3 per battle, most in one battle 46). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.6 | 93.6 | 215 / 280 | 1.51 | 24.2% | 54323 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 24.2% | 215 |
| bvh.fry.Freya 0.82 | 2.0 | 16.2% | 15 |
| az.Ololobot 0.2.4 | 3.0 | 14.2% | 46 |
| winamp32.micro.MicroMacro 1.0 | 4.3 | 9.6% | 1 |
| gimp.GimpBot 0.1 | 5.1 | 8.8% | 1 |
| apollokidd.ApolloKidd 0.9 | 5.8 | 8.4% | 1 |
| whitesquare.robots.SkynetAdvanced 1.1 | 7.3 | 6.8% | 0 |
| stelo.SoRobotNanoMelee 1.2 | 8.0 | 6.2% | 1 |
| dcs.Eater_of_Worlds 1.1.3-A | 8.6 | 5.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.5 | 91.4 | 29 / 35 | 6728 |
| 2 | 1 | 72.7 | 93.6 | 27 / 35 | 6944 |
| 3 | 1 | 73.9 | 97.1 | 30 / 35 | 7158 |
| 4 | 1 | 71.5 | 90.4 | 22 / 35 | 6662 |
| 5 | 1 | 72.4 | 93.9 | 26 / 35 | 6615 |
| 6 | 1 | 73.3 | 95.0 | 28 / 35 | 7090 |
| 7 | 1 | 71.9 | 92.9 | 26 / 35 | 6447 |
| 8 | 1 | 72.5 | 94.3 | 27 / 35 | 6679 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| bvh.fry.Freya 0.82 | 113 | 96% |
| az.Ololobot 0.2.4 | 112 | 77% |
| gimp.GimpBot 0.1 | 11 | 91% |
| winamp32.micro.MicroMacro 1.0 | 9 | 100% |
| dcs.Eater_of_Worlds 1.1.3-A | 1 | 100% |
| stelo.SoRobotNanoMelee 1.2 | 1 | 100% |
| apollokidd.ApolloKidd 0.9 | 1 | 0% |

Hadur died in 66 of 280 rounds, at a mean tick of 1089. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| az.Ololobot 0.2.4 | 29 | 44% | 129 |
| bvh.fry.Freya 0.82 | 21 | 32% | 93 |
| apollokidd.ApolloKidd 0.9 | 6 | 9% | 10 |
| winamp32.micro.MicroMacro 1.0 | 4 | 6% | 18 |
| gimp.GimpBot 0.1 | 3 | 5% | 17 |
| whitesquare.robots.SkynetAdvanced 1.1 | 3 | 5% | 8 |
| dcs.Eater_of_Worlds 1.1.3-A | 0 | 0% | 3 |
| stelo.SoRobotNanoMelee 1.2 | 0 | 0% | 2 |

Posture (Hadur's M records, 264 rounds): 194190 melee ticks, 118886 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 110 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 110 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 55181 sent, 49729 reached their opponent, 9529 virtual hits (19.2% of those reached).

## Melee bench: F40

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 350 over 8 battles (43.8 per battle, most in one battle 48). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.7 | 92.9 | 212 / 280 | 1.64 | 21.8% | 51808 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 21.8% | 212 |
| kawigi.mini.Coriantumr 1.1 | 2.1 | 14.6% | 32 |
| kano.gamma.KanoGamma 1.8 | 2.9 | 12.7% | 15 |
| mz.AntiGrav 1.0 | 4.6 | 10.7% | 6 |
| Polkwane.SmashMelee 1.0 | 4.8 | 10.6% | 6 |
| alpha.BlackIce 1.0 | 6.0 | 8.9% | 5 |
| stelo.Randomness 1.0 | 6.6 | 8.3% | 4 |
| amk.superstrike.SuperStrike 0.3 | 8.0 | 6.4% | 0 |
| testantiswapgun.AntiSwap 1.0 | 9.1 | 3.3% | 0 |
| sample.Corners 1.0 | 9.9 | 2.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.0 | 94.3 | 29 / 35 | 6596 |
| 2 | 1 | 71.8 | 90.5 | 25 / 35 | 6212 |
| 3 | 1 | 72.6 | 93.7 | 26 / 35 | 6233 |
| 4 | 1 | 74.1 | 95.6 | 30 / 35 | 7033 |
| 5 | 1 | 71.9 | 91.7 | 23 / 35 | 6110 |
| 6 | 1 | 73.0 | 94.0 | 28 / 35 | 6544 |
| 7 | 1 | 72.2 | 90.2 | 25 / 35 | 6466 |
| 8 | 1 | 72.8 | 93.0 | 26 / 35 | 6614 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kawigi.mini.Coriantumr 1.1 | 95 | 87% |
| kano.gamma.KanoGamma 1.8 | 58 | 90% |
| mz.AntiGrav 1.0 | 30 | 100% |
| Polkwane.SmashMelee 1.0 | 26 | 96% |
| stelo.Randomness 1.0 | 14 | 93% |
| alpha.BlackIce 1.0 | 5 | 100% |
| amk.superstrike.SuperStrike 0.3 | 3 | 100% |

Hadur died in 68 of 280 rounds, at a mean tick of 796. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kawigi.mini.Coriantumr 1.1 | 25 | 37% | 89 |
| kano.gamma.KanoGamma 1.8 | 16 | 24% | 78 |
| Polkwane.SmashMelee 1.0 | 7 | 10% | 34 |
| mz.AntiGrav 1.0 | 6 | 9% | 27 |
| stelo.Randomness 1.0 | 5 | 7% | 23 |
| amk.superstrike.SuperStrike 0.3 | 5 | 7% | 13 |
| alpha.BlackIce 1.0 | 4 | 6% | 11 |
| testantiswapgun.AntiSwap 1.0 | 0 | 0% | 3 |

Posture (Hadur's M records, 264 rounds): 193869 melee ticks, 52448 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 96 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 96 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 1.

Targeting waves (264 rounds): 60788 sent, 54453 reached their opponent, 11251 virtual hits (20.7% of those reached).

## Melee bench: F41

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 228 over 8 battles (28.5 per battle, most in one battle 36). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.5 | 89.8 | 181 / 280 | 1.92 | 19.8% | 42734 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 19.8% | 181 |
| eem.EvBotNG v12.8 | 2.1 | 15.5% | 61 |
| ary.Swarm 1.1 | 3.3 | 13.3% | 14 |
| lessonz.robocode.Oz 0.5.0 | 3.9 | 12.5% | 15 |
| simonton.nano.MeleeSeed 1.8 | 4.8 | 11.1% | 9 |
| shrub.Silver v048 | 6.0 | 8.7% | 0 |
| zyx.nano.Ant 1.1 | 7.0 | 7.0% | 0 |
| jsal.Jsalbot 1.0 | 8.5 | 5.1% | 1 |
| stelo.Mirror 1.1 | 8.5 | 5.0% | 0 |
| acogdev.alpha 0.2 | 10.0 | 2.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.2 | 94.3 | 24 / 35 | 5174 |
| 2 | 1 | 70.4 | 87.9 | 22 / 35 | 5481 |
| 3 | 1 | 71.2 | 92.7 | 23 / 35 | 5416 |
| 4 | 1 | 69.4 | 86.7 | 17 / 35 | 5226 |
| 5 | 1 | 70.2 | 86.3 | 23 / 35 | 5446 |
| 6 | 1 | 69.7 | 87.3 | 23 / 35 | 5201 |
| 7 | 1 | 70.1 | 87.3 | 22 / 35 | 5395 |
| 8 | 1 | 72.2 | 95.9 | 27 / 35 | 5395 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.EvBotNG v12.8 | 105 | 79% |
| ary.Swarm 1.1 | 47 | 91% |
| lessonz.robocode.Oz 0.5.0 | 36 | 94% |
| simonton.nano.MeleeSeed 1.8 | 23 | 87% |
| jsal.Jsalbot 1.0 | 1 | 100% |

Hadur died in 99 of 280 rounds, at a mean tick of 828. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.EvBotNG v12.8 | 34 | 34% | 114 |
| ary.Swarm 1.1 | 24 | 24% | 65 |
| lessonz.robocode.Oz 0.5.0 | 24 | 24% | 48 |
| simonton.nano.MeleeSeed 1.8 | 6 | 6% | 26 |
| shrub.Silver v048 | 3 | 3% | 10 |
| zyx.nano.Ant 1.1 | 3 | 3% | 6 |
| stelo.Mirror 1.1 | 3 | 3% | 5 |
| jsal.Jsalbot 1.0 | 1 | 1% | 5 |
| acogdev.alpha 0.2 | 1 | 1% | 1 |

Posture (Hadur's M records, 265 rounds): 194904 melee ticks, 82730 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 106 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 106 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 61663 sent, 55290 reached their opponent, 8526 virtual hits (15.4% of those reached).

## Melee bench: F42

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 379 over 8 battles (47.4 per battle, most in one battle 64). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.4 | 95.4 | 232 / 280 | 1.41 | 22.6% | 58647 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 22.6% | 232 |
| wompi.Wallaby 5.1 | 2.1 | 14.6% | 28 |
| maribo.mini.MiniQuester 0.1 | 2.9 | 13.3% | 8 |
| ara.Shera 0.88 | 4.0 | 12.0% | 12 |
| amz.NanoClone 1.41 | 5.3 | 8.5% | 0 |
| maribo.IotaCT 1.1 | 6.9 | 6.7% | 0 |
| dsw.StaticD 1.0 | 7.1 | 6.5% | 0 |
| mme.NikeEnhanced 2.0 | 7.6 | 5.9% | 0 |
| stelo.MirrorMicro 1.0 | 8.1 | 5.8% | 0 |
| de.simpleworks.robocode.bots.swiBot 1.1 | 10.0 | 4.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.2 | 94.9 | 30 / 35 | 7342 |
| 2 | 1 | 73.7 | 95.9 | 31 / 35 | 7496 |
| 3 | 1 | 72.4 | 92.7 | 27 / 35 | 6990 |
| 4 | 1 | 74.6 | 97.8 | 30 / 35 | 7981 |
| 5 | 1 | 73.2 | 96.8 | 28 / 35 | 6951 |
| 6 | 1 | 72.5 | 92.7 | 27 / 35 | 7063 |
| 7 | 1 | 73.6 | 95.9 | 28 / 35 | 7442 |
| 8 | 1 | 73.7 | 96.5 | 31 / 35 | 7382 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| wompi.Wallaby 5.1 | 128 | 91% |
| maribo.mini.MiniQuester 0.1 | 84 | 95% |
| ara.Shera 0.88 | 33 | 79% |
| dsw.StaticD 1.0 | 4 | 100% |
| stelo.MirrorMicro 1.0 | 3 | 100% |
| amz.NanoClone 1.41 | 2 | 100% |
| maribo.IotaCT 1.1 | 1 | 100% |

Hadur died in 48 of 280 rounds, at a mean tick of 970. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| ara.Shera 0.88 | 19 | 40% | 57 |
| wompi.Wallaby 5.1 | 17 | 35% | 113 |
| maribo.mini.MiniQuester 0.1 | 9 | 19% | 82 |
| dsw.StaticD 1.0 | 1 | 2% | 8 |
| stelo.MirrorMicro 1.0 | 1 | 2% | 6 |
| amz.NanoClone 1.41 | 1 | 2% | 5 |
| maribo.IotaCT 1.1 | 0 | 0% | 4 |
| mme.NikeEnhanced 2.0 | 0 | 0% | 3 |
| de.simpleworks.robocode.bots.swiBot 1.1 | 0 | 0% | 2 |

Posture (Hadur's M records, 265 rounds): 202795 melee ticks, 72618 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 545 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 199 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 61411 sent, 55319 reached their opponent, 11920 virtual hits (21.5% of those reached).

## Melee bench: F43

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 256 over 8 battles (32.0 per battle, most in one battle 40). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.7 | 82.5 | 90 / 280 | 2.58 | 17.8% | 42285 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| jk.melee.Neuromancer 7.12 | 1.1 | 19.6% | 155 |
| hadur117.Hadur 3.27.1aa | 1.9 | 17.8% | 90 |
| brainfade.melee.Dusk 0.44 | 3.0 | 12.7% | 25 |
| dummy.micro.Sparrow 2.5 | 4.1 | 11.5% | 6 |
| wcsv.melee.EngineerMelee 0.1 | 5.0 | 10.5% | 2 |
| Krabb.akim2.Akim2 1.1b | 5.9 | 9.2% | 1 |
| jab.DiamondStealer 5 | 7.3 | 7.6% | 0 |
| mz.NanoGod 2.02 | 7.8 | 7.3% | 2 |
| cvt.Firsty 1.0 | 9.0 | 3.6% | 1 |
| sample.SittingDuck 1.0 | 10.0 | 0.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.4 | 87.0 | 17 / 35 | 5511 |
| 2 | 2 | 68.6 | 83.5 | 11 / 35 | 5273 |
| 3 | 2 | 69.2 | 83.5 | 10 / 35 | 5467 |
| 4 | 2 | 69.0 | 82.5 | 9 / 35 | 5552 |
| 5 | 2 | 69.1 | 84.8 | 12 / 35 | 5127 |
| 6 | 2 | 67.7 | 79.4 | 9 / 35 | 4912 |
| 7 | 2 | 68.4 | 82.9 | 11 / 35 | 5231 |
| 8 | 2 | 67.0 | 76.5 | 11 / 35 | 5212 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| jk.melee.Neuromancer 7.12 | 120 | 44% |
| brainfade.melee.Dusk 0.44 | 32 | 84% |
| dummy.micro.Sparrow 2.5 | 6 | 50% |
| wcsv.melee.EngineerMelee 0.1 | 6 | 83% |
| Krabb.akim2.Akim2 1.1b | 2 | 50% |
| mz.NanoGod 2.02 | 1 | 100% |

Hadur died in 192 of 280 rounds, at a mean tick of 1318. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| jk.melee.Neuromancer 7.12 | 116 | 60% | 170 |
| brainfade.melee.Dusk 0.44 | 26 | 14% | 51 |
| dummy.micro.Sparrow 2.5 | 18 | 9% | 23 |
| wcsv.melee.EngineerMelee 0.1 | 14 | 7% | 17 |
| jab.DiamondStealer 5 | 6 | 3% | 7 |
| Krabb.akim2.Akim2 1.1b | 4 | 2% | 5 |
| mz.NanoGod 2.02 | 4 | 2% | 5 |
| cvt.Firsty 1.0 | 2 | 1% | 2 |
2 death(s) with no robot to name.

Posture (Hadur's M records, 266 rounds): 200319 melee ticks, 185453 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 39 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 39 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 60362 sent, 54004 reached their opponent, 9153 virtual hits (16.9% of those reached).

## Melee bench: F44

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 415 over 8 battles (51.9 per battle, most in one battle 65). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.2 | 95.0 | 218 / 280 | 1.45 | 22.5% | 56772 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 22.5% | 218 |
| stelo.Liblix 0.3.1 | 2.1 | 15.2% | 39 |
| tzu.TheArtOfWar 1.2 | 2.9 | 13.8% | 18 |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 4.0 | 9.1% | 1 |
| disan.Chair 2.2.0 | 6.3 | 7.6% | 1 |
| wompi.Quokka 1.6 | 6.5 | 7.7% | 0 |
| jwirde.Gort 2.0 | 6.5 | 7.6% | 2 |
| stf.PanzerGeneral 0.1 | 6.8 | 7.2% | 1 |
| sample.Crazy 1.0 | 9.4 | 4.6% | 0 |
| amk.jointstrike.JointStrike 0.2 | 9.6 | 4.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.5 | 93.0 | 27 / 35 | 7271 |
| 2 | 1 | 74.5 | 97.1 | 31 / 35 | 7639 |
| 3 | 1 | 72.7 | 94.9 | 26 / 35 | 6896 |
| 4 | 1 | 74.0 | 97.5 | 29 / 35 | 7457 |
| 5 | 1 | 71.5 | 91.1 | 23 / 35 | 6459 |
| 6 | 1 | 73.7 | 96.8 | 29 / 35 | 7106 |
| 7 | 1 | 72.9 | 94.6 | 26 / 35 | 7054 |
| 8 | 1 | 73.0 | 94.6 | 27 / 35 | 6890 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| stelo.Liblix 0.3.1 | 132 | 88% |
| tzu.TheArtOfWar 1.2 | 90 | 87% |
| disan.Chair 2.2.0 | 7 | 86% |
| stf.PanzerGeneral 0.1 | 6 | 83% |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 5 | 100% |
| jwirde.Gort 2.0 | 4 | 100% |
| sample.Crazy 1.0 | 3 | 100% |
| wompi.Quokka 1.6 | 1 | 100% |

Hadur died in 62 of 280 rounds, at a mean tick of 892. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| stelo.Liblix 0.3.1 | 28 | 45% | 140 |
| tzu.TheArtOfWar 1.2 | 22 | 35% | 90 |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 6 | 10% | 17 |
| wompi.Quokka 1.6 | 2 | 3% | 3 |
| jwirde.Gort 2.0 | 1 | 2% | 13 |
| stf.PanzerGeneral 0.1 | 1 | 2% | 11 |
| disan.Chair 2.2.0 | 1 | 2% | 4 |
| amk.jointstrike.JointStrike 0.2 | 1 | 2% | 1 |
| sample.Crazy 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 264 rounds): 193830 melee ticks, 69572 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 49 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 49 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 63152 sent, 57141 reached their opponent, 11637 virtual hits (20.4% of those reached).

## Melee bench: F45

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 405 over 8 battles (50.6 per battle, most in one battle 93). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.2 | 91.7 | 182 / 280 | 1.75 | 21.8% | 54506 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 21.8% | 182 |
| jje.BagPuss 1.2 | 2.0 | 13.3% | 18 |
| eem.IWillFireNoBullet v2.8 | 3.5 | 11.0% | 66 |
| myl.nano.Graviton 1.10 | 4.4 | 10.4% | 4 |
| sul.Lunar 1.1 | 4.9 | 9.9% | 7 |
| fm.claire 1.7 | 6.3 | 8.8% | 0 |
| pez.mini.ChironexFleckeri 0.5 | 6.6 | 8.3% | 2 |
| hvilela.HVilela 0.9 | 7.4 | 8.1% | 0 |
| wit.Deep7 2.0 | 9.1 | 4.9% | 1 |
| abud.ThirdRobo 1.0 | 9.9 | 3.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.7 | 89.2 | 22 / 35 | 6718 |
| 2 | 1 | 72.9 | 93.3 | 23 / 35 | 7226 |
| 3 | 1 | 71.1 | 90.8 | 19 / 35 | 6229 |
| 4 | 1 | 72.3 | 91.1 | 24 / 35 | 6955 |
| 5 | 1 | 73.0 | 94.0 | 26 / 35 | 6978 |
| 6 | 1 | 72.5 | 92.7 | 22 / 35 | 7054 |
| 7 | 1 | 72.4 | 94.0 | 23 / 35 | 6535 |
| 8 | 1 | 71.4 | 88.3 | 23 / 35 | 6811 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.IWillFireNoBullet v2.8 | 75 | 59% |
| jje.BagPuss 1.2 | 71 | 87% |
| myl.nano.Graviton 1.10 | 30 | 90% |
| sul.Lunar 1.1 | 25 | 92% |
| pez.mini.ChironexFleckeri 0.5 | 15 | 93% |
| fm.claire 1.7 | 5 | 100% |
| wit.Deep7 2.0 | 5 | 80% |
| hvilela.HVilela 0.9 | 3 | 100% |

Hadur died in 98 of 280 rounds, at a mean tick of 1396. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.IWillFireNoBullet v2.8 | 39 | 40% | 0 |
| jje.BagPuss 1.2 | 32 | 33% | 118 |
| myl.nano.Graviton 1.10 | 9 | 9% | 42 |
| pez.mini.ChironexFleckeri 0.5 | 6 | 6% | 29 |
| hvilela.HVilela 0.9 | 5 | 5% | 13 |
| fm.claire 1.7 | 3 | 3% | 19 |
| sul.Lunar 1.1 | 2 | 2% | 46 |
| wit.Deep7 2.0 | 1 | 1% | 8 |
| abud.ThirdRobo 1.0 | 1 | 1% | 3 |

Posture (Hadur's M records, 265 rounds): 235154 melee ticks, 106475 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 72 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 72 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 70993 sent, 65058 reached their opponent, 10540 virtual hits (16.2% of those reached).

## Melee bench: F46

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 285 over 8 battles (35.6 per battle, most in one battle 46). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.3 | 86.0 | 124 / 280 | 2.26 | 18.0% | 39742 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.1 | 18.0% | 124 |
| kc.mini.Mirage 0.2 | 2.1 | 16.5% | 75 |
| rsalesc.melee.Medina 0.4.5 | 2.8 | 16.0% | 71 |
| mz.MicroSheep 1.0 | 4.4 | 10.5% | 1 |
| cx.Princess 1.0 | 5.0 | 9.8% | 8 |
| sadoner.killer 0.2 | 5.8 | 9.4% | 1 |
| arthord.NanoSatanMelee Beta | 7.1 | 7.1% | 2 |
| jeremyreeder.collective.Prophet 5 | 8.1 | 5.3% | 0 |
| kurios.DOSexe .9a | 8.6 | 4.9% | 0 |
| mbro.Detektor3 0.1.1 | 10.0 | 2.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.5 | 88.6 | 21 / 35 | 5220 |
| 2 | 1 | 68.4 | 87.0 | 16 / 35 | 4980 |
| 3 | 1 | 69.5 | 89.8 | 17 / 35 | 5208 |
| 4 | 1 | 67.7 | 86.0 | 15 / 35 | 4748 |
| 5 | 2 | 65.7 | 80.3 | 12 / 35 | 4157 |
| 6 | 1 | 68.7 | 86.0 | 16 / 35 | 5336 |
| 7 | 1 | 69.0 | 87.0 | 15 / 35 | 5126 |
| 8 | 1 | 67.6 | 83.5 | 12 / 35 | 4967 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kc.mini.Mirage 0.2 | 91 | 75% |
| rsalesc.melee.Medina 0.4.5 | 55 | 65% |
| cx.Princess 1.0 | 9 | 78% |
| mz.MicroSheep 1.0 | 9 | 89% |
| arthord.NanoSatanMelee Beta | 3 | 67% |
| sadoner.killer 0.2 | 2 | 100% |
| jeremyreeder.collective.Prophet 5 | 1 | 100% |

Hadur died in 159 of 280 rounds, at a mean tick of 891. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kc.mini.Mirage 0.2 | 69 | 43% | 132 |
| rsalesc.melee.Medina 0.4.5 | 52 | 33% | 97 |
| mz.MicroSheep 1.0 | 11 | 7% | 19 |
| sadoner.killer 0.2 | 11 | 7% | 13 |
| arthord.NanoSatanMelee Beta | 9 | 6% | 13 |
| cx.Princess 1.0 | 5 | 3% | 6 |
2 death(s) with no robot to name.

Posture (Hadur's M records, 268 rounds): 198883 melee ticks, 96038 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 55 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (268 rounds): longest scan gap while four or more were alive 55 ticks (268 rounds over 8); rounds whose longest gap at any count was over 8: 268; robots dropped as dead without a death event: 0.

Targeting waves (268 rounds): 55880 sent, 49381 reached their opponent, 7549 virtual hits (15.3% of those reached).

