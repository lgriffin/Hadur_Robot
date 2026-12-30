# Bench suite: melee-census-317.txt

## Melee bench: F01

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 307 over 8 battles (38.4 per battle, most in one battle 47). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.8 | 90.6 | 167 / 280 | 1.85 | 20.1% | 51813 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.1 | 20.1% | 167 |
| voidious.Diamond 1.8.28 | 1.9 | 18.1% | 100 |
| sgp.JollyNinja 3.53 | 3.5 | 11.6% | 16 |
| simonton.nano.WeekendObsession_Melee 1.0 | 3.8 | 11.1% | 0 |
| lorneswork.Predator 1.0 | 5.0 | 9.4% | 1 |
| mz.MicroGodMelee 1 | 5.8 | 9.1% | 2 |
| adt.Ar2 1.0 | 7.0 | 7.5% | 0 |
| kawigi.sbf.FloodSonnet 0.9 | 8.0 | 5.6% | 0 |
| skm.butterfly 1.0 | 9.0 | 4.5% | 0 |
| mym.EdgeStalker 1.0 | 10.0 | 3.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 68.7 | 81.6 | 15 / 35 | 6248 |
| 2 | 1 | 70.6 | 89.5 | 19 / 35 | 6393 |
| 3 | 1 | 72.5 | 96.5 | 27 / 35 | 6600 |
| 4 | 1 | 70.6 | 89.8 | 21 / 35 | 6345 |
| 5 | 1 | 70.9 | 93.7 | 21 / 35 | 6301 |
| 6 | 1 | 70.2 | 87.9 | 18 / 35 | 6538 |
| 7 | 1 | 71.1 | 90.2 | 20 / 35 | 6688 |
| 8 | 1 | 72.0 | 95.2 | 26 / 35 | 6700 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| voidious.Diamond 1.8.28 | 172 | 66% |
| sgp.JollyNinja 3.53 | 29 | 83% |
| simonton.nano.WeekendObsession_Melee 1.0 | 13 | 100% |
| mz.MicroGodMelee 1 | 10 | 80% |
| lorneswork.Predator 1.0 | 7 | 100% |
| kawigi.sbf.FloodSonnet 0.9 | 1 | 100% |

Hadur died in 119 of 280 rounds, at a mean tick of 1390. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| voidious.Diamond 1.8.28 | 71 | 60% | 190 |
| sgp.JollyNinja 3.53 | 14 | 12% | 27 |
| simonton.nano.WeekendObsession_Melee 1.0 | 11 | 9% | 24 |
| lorneswork.Predator 1.0 | 8 | 7% | 13 |
| mz.MicroGodMelee 1 | 6 | 5% | 14 |
| kawigi.sbf.FloodSonnet 0.9 | 2 | 2% | 4 |
| adt.Ar2 1.0 | 1 | 1% | 5 |
| skm.butterfly 1.0 | 0 | 0% | 2 |
6 death(s) with no robot to name.

Posture (Hadur's M records, 264 rounds): 177431 melee ticks, 316916 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 53 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 46 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 54188 sent, 48108 reached their opponent, 9615 virtual hits (20.0% of those reached).

## Melee bench: F02

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 305 over 8 battles (38.1 per battle, most in one battle 45). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.1 | 89.8 | 175 / 280 | 1.92 | 20.7% | 51262 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 20.7% | 175 |
| pulsar.PulsarMax 0.8.9 | 2.0 | 14.4% | 53 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 3.0 | 13.0% | 20 |
| lrem.micro.SpikeSoldier 0.4 | 4.1 | 10.8% | 3 |
| com.cohesiva.robocode.ManOwaR 1.0 | 5.1 | 9.4% | 10 |
| Noran.BitchingElk 0.054 | 6.8 | 7.9% | 6 |
| sch.Simone 0.3d | 6.9 | 7.6% | 9 |
| fnc.bandit.Bandit 5.2.0 | 7.1 | 7.7% | 1 |
| stelo.PatternRobot 1.0 | 9.3 | 4.7% | 1 |
| fullsail.SweetTea 1.1 | 9.8 | 3.7% | 2 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.0 | 87.9 | 23 / 35 | 6186 |
| 2 | 1 | 71.6 | 90.2 | 25 / 35 | 6519 |
| 3 | 1 | 71.1 | 91.4 | 20 / 35 | 6461 |
| 4 | 1 | 72.2 | 91.4 | 24 / 35 | 6879 |
| 5 | 1 | 71.8 | 93.3 | 24 / 35 | 6369 |
| 6 | 1 | 70.2 | 87.9 | 19 / 35 | 6173 |
| 7 | 1 | 71.6 | 90.8 | 22 / 35 | 6608 |
| 8 | 1 | 69.3 | 85.1 | 18 / 35 | 6067 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| pulsar.PulsarMax 0.8.9 | 89 | 70% |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 49 | 82% |
| com.cohesiva.robocode.ManOwaR 1.0 | 26 | 92% |
| Noran.BitchingElk 0.054 | 18 | 89% |
| sch.Simone 0.3d | 17 | 71% |
| lrem.micro.SpikeSoldier 0.4 | 15 | 100% |
| fullsail.SweetTea 1.1 | 3 | 100% |
| fnc.bandit.Bandit 5.2.0 | 3 | 100% |

Hadur died in 105 of 280 rounds, at a mean tick of 931. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pulsar.PulsarMax 0.8.9 | 42 | 40% | 89 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 25 | 24% | 74 |
| lrem.micro.SpikeSoldier 0.4 | 11 | 10% | 20 |
| com.cohesiva.robocode.ManOwaR 1.0 | 8 | 8% | 39 |
| sch.Simone 0.3d | 8 | 8% | 22 |
| Noran.BitchingElk 0.054 | 6 | 6% | 22 |
| stelo.PatternRobot 1.0 | 3 | 3% | 3 |
| fullsail.SweetTea 1.1 | 1 | 1% | 6 |
| fnc.bandit.Bandit 5.2.0 | 1 | 1% | 5 |

Posture (Hadur's M records, 264 rounds): 214281 melee ticks, 60637 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 105 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 105 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 72747 sent, 66783 reached their opponent, 12129 virtual hits (18.2% of those reached).

## Melee bench: F03

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 320 over 8 battles (40.0 per battle, most in one battle 47). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.0 | 97.4 | 260 / 280 | 1.23 | 23.5% | 65550 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 23.5% | 260 |
| radnor.DoctorBob 1.42 | 2.4 | 13.1% | 10 |
| vuen.Cake 2.51 | 3.1 | 12.2% | 6 |
| kawigi.nano.Lib 1.0 | 3.5 | 11.9% | 3 |
| urdos.URDOS 1.3 | 5.5 | 8.1% | 0 |
| adt.Ar1 2.1 | 6.1 | 7.9% | 0 |
| oa.weak.FlyMk1 0.1 | 6.6 | 7.5% | 1 |
| ghent.ArthurPanzergon 1.0.0 | 7.9 | 6.3% | 0 |
| bwbaugh.nano.Tirunculus 0.0.0a | 9.4 | 4.8% | 0 |
| de.simpleworks.robocode.bots.swiBot 1.0 | 9.5 | 4.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.6 | 99.7 | 34 / 35 | 8356 |
| 2 | 1 | 74.0 | 96.8 | 32 / 35 | 8335 |
| 3 | 1 | 73.1 | 95.2 | 32 / 35 | 7550 |
| 4 | 1 | 74.0 | 98.1 | 33 / 35 | 8055 |
| 5 | 1 | 74.0 | 98.7 | 33 / 35 | 7958 |
| 6 | 1 | 74.4 | 97.8 | 32 / 35 | 8642 |
| 7 | 1 | 73.8 | 94.6 | 31 / 35 | 8404 |
| 8 | 1 | 74.4 | 98.4 | 33 / 35 | 8250 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| vuen.Cake 2.51 | 111 | 97% |
| radnor.DoctorBob 1.42 | 102 | 98% |
| kawigi.nano.Lib 1.0 | 26 | 100% |
| oa.weak.FlyMk1 0.1 | 13 | 100% |
| ghent.ArthurPanzergon 1.0.0 | 5 | 100% |
| adt.Ar1 2.1 | 5 | 100% |
| urdos.URDOS 1.3 | 2 | 100% |
| de.simpleworks.robocode.bots.swiBot 1.0 | 1 | 100% |

Hadur died in 20 of 280 rounds, at a mean tick of 558. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| radnor.DoctorBob 1.42 | 7 | 35% | 79 |
| vuen.Cake 2.51 | 4 | 20% | 100 |
| urdos.URDOS 1.3 | 3 | 15% | 9 |
| bwbaugh.nano.Tirunculus 0.0.0a | 3 | 15% | 5 |
| kawigi.nano.Lib 1.0 | 1 | 5% | 43 |
| oa.weak.FlyMk1 0.1 | 1 | 5% | 16 |
| de.simpleworks.robocode.bots.swiBot 1.0 | 1 | 5% | 4 |
| adt.Ar1 2.1 | 0 | 0% | 10 |
| ghent.ArthurPanzergon 1.0.0 | 0 | 0% | 5 |

Posture (Hadur's M records, 264 rounds): 151395 melee ticks, 48766 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 49 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 49 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 45634 sent, 39366 reached their opponent, 11978 virtual hits (30.4% of those reached).

## Melee bench: F04

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 195 over 8 battles (24.4 per battle, most in one battle 31). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.1 | 89.6 | 103 / 280 | 1.93 | 19.9% | 55173 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.3 | 21.1% | 163 |
| hadur117.Hadur 3.27.1aa | 1.8 | 19.9% | 103 |
| apc.LeeroyJenkins2 1.0 | 3.0 | 13.3% | 9 |
| TNT.TNT 0.99.1 | 4.0 | 10.6% | 5 |
| josago.Jorgito 0.16 | 5.3 | 8.6% | 1 |
| css.Delitioner 0.11 | 5.8 | 7.8% | 1 |
| tj.zombie1n 1.0.1 | 7.0 | 6.3% | 0 |
| rampancy.Durandal 2.1d | 8.0 | 5.2% | 0 |
| spin.Bugstard 0.012b | 9.3 | 3.8% | 0 |
| sp.Nanos.Ember 1.1 | 9.8 | 3.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 70.9 | 90.2 | 13 / 35 | 6841 |
| 2 | 1 | 72.7 | 94.0 | 19 / 35 | 7263 |
| 3 | 1 | 71.5 | 91.1 | 15 / 35 | 6982 |
| 4 | 2 | 70.2 | 87.9 | 10 / 35 | 6688 |
| 5 | 2 | 71.3 | 90.8 | 14 / 35 | 6784 |
| 6 | 2 | 70.9 | 87.9 | 12 / 35 | 7010 |
| 7 | 2 | 70.0 | 87.0 | 8 / 35 | 6795 |
| 8 | 2 | 70.9 | 88.3 | 12 / 35 | 6810 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 177 | 36% |
| apc.LeeroyJenkins2 1.0 | 23 | 78% |
| TNT.TNT 0.99.1 | 22 | 86% |
| css.Delitioner 0.11 | 2 | 100% |
| josago.Jorgito 0.16 | 1 | 100% |

Hadur died in 179 of 280 rounds, at a mean tick of 2418. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 129 | 72% | 196 |
| apc.LeeroyJenkins2 1.0 | 33 | 18% | 46 |
| TNT.TNT 0.99.1 | 9 | 5% | 27 |
| josago.Jorgito 0.16 | 5 | 3% | 6 |
| css.Delitioner 0.11 | 2 | 1% | 5 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 266 rounds): 242661 melee ticks, 408990 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 47 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 47 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 71459 sent, 65358 reached their opponent, 9980 virtual hits (15.3% of those reached).

## Melee bench: F05

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 214 over 8 battles (26.8 per battle, most in one battle 33). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.2 | 84.2 | 110 / 280 | 2.42 | 17.9% | 41909 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.5 | 17.9% | 110 |
| justin.DemonicRage 3.4 | 1.9 | 16.7% | 64 |
| cb.fire.Firestarter 2.0f | 2.6 | 16.1% | 82 |
| wompi.Numbat 2.1 | 4.0 | 12.5% | 14 |
| ms.Ares 0.19 | 5.3 | 9.3% | 3 |
| axeBots.HataMoto 3.09 | 5.8 | 8.9% | 7 |
| supersample.SuperBoxBot 1.0 | 7.4 | 5.4% | 0 |
| davidalves.net.DuelistMicroMelee 1.4 | 7.8 | 5.1% | 0 |
| GarmBox.Oranges 1.0 | 9.3 | 4.3% | 0 |
| Queens_teamrobot.UltraRazor 1.0 | 9.6 | 3.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.9 | 86.3 | 16 / 35 | 5194 |
| 2 | 1 | 68.8 | 86.7 | 16 / 35 | 5280 |
| 3 | 2 | 67.8 | 85.1 | 10 / 35 | 5031 |
| 4 | 1 | 68.3 | 84.1 | 13 / 35 | 5476 |
| 5 | 3 | 65.5 | 76.2 | 8 / 35 | 5035 |
| 6 | 1 | 69.1 | 86.7 | 15 / 35 | 5369 |
| 7 | 1 | 69.6 | 87.9 | 19 / 35 | 5480 |
| 8 | 2 | 67.2 | 81.0 | 13 / 35 | 5044 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| justin.DemonicRage 3.4 | 83 | 72% |
| cb.fire.Firestarter 2.0f | 52 | 42% |
| wompi.Numbat 2.1 | 27 | 85% |
| axeBots.HataMoto 3.09 | 6 | 67% |
| ms.Ares 0.19 | 1 | 0% |
| Queens_teamrobot.UltraRazor 1.0 | 1 | 100% |

Hadur died in 171 of 280 rounds, at a mean tick of 1038. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| justin.DemonicRage 3.4 | 58 | 34% | 110 |
| cb.fire.Firestarter 2.0f | 51 | 30% | 79 |
| wompi.Numbat 2.1 | 37 | 22% | 56 |
| ms.Ares 0.19 | 12 | 7% | 14 |
| axeBots.HataMoto 3.09 | 11 | 6% | 16 |
| supersample.SuperBoxBot 1.0 | 2 | 1% | 2 |
| GarmBox.Oranges 1.0 | 0 | 0% | 1 |
| Queens_teamrobot.UltraRazor 1.0 | 0 | 0% | 1 |
| davidalves.net.DuelistMicroMelee 1.4 | 0 | 0% | 1 |

Posture (Hadur's M records, 268 rounds): 200456 melee ticks, 132848 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 73 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (268 rounds): longest scan gap while four or more were alive 73 ticks (268 rounds over 8); rounds whose longest gap at any count was over 8: 268; robots dropped as dead without a death event: 0.

Targeting waves (268 rounds): 59052 sent, 52445 reached their opponent, 9034 virtual hits (17.2% of those reached).

## Melee bench: F06

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 275 over 8 battles (34.4 per battle, most in one battle 40). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.0 | 94.1 | 221 / 280 | 1.53 | 22.1% | 54735 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 22.1% | 221 |
| jekl.StoneGhost 0.7 | 2.0 | 14.5% | 20 |
| origin.SleepSiphon 1.7b | 3.0 | 13.1% | 28 |
| mld.Wisdom 1.0 | 4.5 | 10.7% | 2 |
| pe.minimelee.SandboxMiniMelee 1.1 | 4.6 | 11.0% | 5 |
| gg.Wolverine 2.0 | 5.9 | 8.8% | 2 |
| ers.nano.hawk.HawkLA 3.0m | 7.4 | 6.3% | 1 |
| DBall.NUKE 0.1 | 7.8 | 5.9% | 1 |
| spinnercat.Omen 1.0 | 8.9 | 5.0% | 0 |
| sample.Fire 1.0 | 10.0 | 2.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.6 | 93.0 | 26 / 35 | 6555 |
| 2 | 1 | 73.8 | 96.8 | 28 / 35 | 7211 |
| 3 | 1 | 72.9 | 93.3 | 27 / 35 | 6845 |
| 4 | 1 | 72.9 | 93.7 | 28 / 35 | 6682 |
| 5 | 1 | 73.2 | 93.0 | 28 / 35 | 6839 |
| 6 | 1 | 74.2 | 95.2 | 30 / 35 | 7533 |
| 7 | 1 | 72.6 | 94.3 | 27 / 35 | 6730 |
| 8 | 1 | 72.2 | 93.7 | 27 / 35 | 6340 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| jekl.StoneGhost 0.7 | 113 | 93% |
| origin.SleepSiphon 1.7b | 83 | 92% |
| pe.minimelee.SandboxMiniMelee 1.1 | 12 | 75% |
| ers.nano.hawk.HawkLA 3.0m | 12 | 92% |
| gg.Wolverine 2.0 | 10 | 90% |
| mld.Wisdom 1.0 | 10 | 90% |
| DBall.NUKE 0.1 | 2 | 100% |

Hadur died in 59 of 280 rounds, at a mean tick of 868. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| jekl.StoneGhost 0.7 | 19 | 32% | 94 |
| origin.SleepSiphon 1.7b | 19 | 32% | 85 |
| pe.minimelee.SandboxMiniMelee 1.1 | 8 | 14% | 27 |
| mld.Wisdom 1.0 | 7 | 12% | 28 |
| gg.Wolverine 2.0 | 4 | 7% | 13 |
| ers.nano.hawk.HawkLA 3.0m | 1 | 2% | 21 |
| spinnercat.Omen 1.0 | 1 | 2% | 2 |
| DBall.NUKE 0.1 | 0 | 0% | 8 |

Posture (Hadur's M records, 265 rounds): 181406 melee ticks, 67104 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 38 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 38 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 54431 sent, 48313 reached their opponent, 11429 virtual hits (23.7% of those reached).

## Melee bench: F07

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 186 over 8 battles (23.3 per battle, most in one battle 28). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.5 | 95.4 | 202 / 280 | 1.41 | 22.7% | 62684 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 22.7% | 202 |
| rsalesc.melee.Monk 0.3.6c | 2.4 | 16.3% | 36 |
| rtk.Tachikoma 1.0 | 2.6 | 15.9% | 37 |
| oog.melee.CapuletDroid 1.1 | 4.1 | 10.9% | 3 |
| franzor.Lizt 1.3.1 | 4.9 | 10.2% | 2 |
| lrem.micro.MoggFanatic 0.2 | 6.4 | 8.0% | 0 |
| exauge.GateKeeper 1.1.121g | 6.6 | 7.5% | 0 |
| skm.PateranBotlock2 1.0 | 8.0 | 4.4% | 0 |
| sample.Target 1.0 | 9.0 | 2.2% | 0 |
| drd.Dreadknoght 0.9 | 10.0 | 1.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.6 | 95.9 | 26 / 35 | 7953 |
| 2 | 1 | 74.9 | 95.9 | 25 / 35 | 7994 |
| 3 | 1 | 73.4 | 94.6 | 21 / 35 | 7230 |
| 4 | 1 | 74.6 | 96.5 | 26 / 35 | 7758 |
| 5 | 1 | 74.2 | 94.6 | 25 / 35 | 7518 |
| 6 | 1 | 74.5 | 95.6 | 26 / 35 | 7686 |
| 7 | 1 | 74.2 | 93.3 | 24 / 35 | 7822 |
| 8 | 1 | 75.6 | 97.1 | 29 / 35 | 8723 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rtk.Tachikoma 1.0 | 128 | 79% |
| rsalesc.melee.Monk 0.3.6c | 79 | 71% |
| oog.melee.CapuletDroid 1.1 | 26 | 96% |
| franzor.Lizt 1.3.1 | 20 | 95% |
| exauge.GateKeeper 1.1.121g | 1 | 100% |

Hadur died in 78 of 280 rounds, at a mean tick of 1438. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rtk.Tachikoma 1.0 | 39 | 50% | 125 |
| rsalesc.melee.Monk 0.3.6c | 29 | 37% | 111 |
| oog.melee.CapuletDroid 1.1 | 7 | 9% | 32 |
| exauge.GateKeeper 1.1.121g | 1 | 1% | 6 |
| franzor.Lizt 1.3.1 | 1 | 1% | 2 |
| lrem.micro.MoggFanatic 0.2 | 1 | 1% | 1 |

Posture (Hadur's M records, 266 rounds): 228758 melee ticks, 178662 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 88 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 88 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 65665 sent, 59504 reached their opponent, 12321 virtual hits (20.7% of those reached).

## Melee bench: F08

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 341 over 8 battles (42.6 per battle, most in one battle 52). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.1 | 94.4 | 222 / 280 | 1.50 | 21.8% | 51274 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 21.8% | 222 |
| tm.Yuugao 1.0 | 2.5 | 12.3% | 18 |
| shrub.Vapour v159 | 2.8 | 12.3% | 15 |
| Krabb.sliNk.Garm 0.9u | 4.1 | 10.9% | 12 |
| com.spp.robocode.MostlyHarmless 010 | 4.9 | 9.7% | 5 |
| m3thos.Eva00 1.1 | 6.0 | 8.4% | 3 |
| jwst.DAD.DarkAndDarker 1.1 | 6.8 | 7.5% | 6 |
| qualidafial.MajorDick 1.0.1 | 8.1 | 6.4% | 0 |
| SHAM.WOW 1.4 | 9.4 | 5.5% | 0 |
| zyx.nano.BacillusComma 1.0 | 9.5 | 5.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.0 | 95.6 | 30 / 35 | 6703 |
| 2 | 1 | 72.7 | 96.2 | 31 / 35 | 6385 |
| 3 | 1 | 71.3 | 92.7 | 25 / 35 | 6229 |
| 4 | 1 | 70.2 | 90.5 | 23 / 35 | 5955 |
| 5 | 1 | 72.6 | 95.9 | 28 / 35 | 6583 |
| 6 | 1 | 72.8 | 96.5 | 30 / 35 | 6524 |
| 7 | 1 | 72.0 | 94.9 | 27 / 35 | 6367 |
| 8 | 1 | 71.9 | 93.0 | 28 / 35 | 6528 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| tm.Yuugao 1.0 | 79 | 91% |
| shrub.Vapour v159 | 70 | 89% |
| com.spp.robocode.MostlyHarmless 010 | 33 | 97% |
| Krabb.sliNk.Garm 0.9u | 33 | 91% |
| m3thos.Eva00 1.1 | 15 | 87% |
| jwst.DAD.DarkAndDarker 1.1 | 10 | 70% |
| SHAM.WOW 1.4 | 3 | 100% |
| qualidafial.MajorDick 1.0.1 | 2 | 100% |
| zyx.nano.BacillusComma 1.0 | 1 | 100% |

Hadur died in 58 of 280 rounds, at a mean tick of 812. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| shrub.Vapour v159 | 13 | 22% | 70 |
| tm.Yuugao 1.0 | 12 | 21% | 92 |
| Krabb.sliNk.Garm 0.9u | 12 | 21% | 33 |
| com.spp.robocode.MostlyHarmless 010 | 9 | 16% | 44 |
| jwst.DAD.DarkAndDarker 1.1 | 7 | 12% | 17 |
| m3thos.Eva00 1.1 | 4 | 7% | 11 |
| zyx.nano.BacillusComma 1.0 | 1 | 2% | 3 |
| SHAM.WOW 1.4 | 0 | 0% | 5 |
| qualidafial.MajorDick 1.0.1 | 0 | 0% | 3 |

Posture (Hadur's M records, 264 rounds): 187713 melee ticks, 56438 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 58 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 58 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 58996 sent, 52677 reached their opponent, 10226 virtual hits (19.4% of those reached).

## Melee bench: F09

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 263 over 8 battles (32.9 per battle, most in one battle 40). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.7 | 85.2 | 148 / 280 | 2.34 | 18.6% | 39955 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 18.6% | 148 |
| positive.Portia 1.26e | 2.0 | 16.2% | 77 |
| kc.micro.Figment 1.0 | 3.0 | 14.0% | 25 |
| pedersen.Grishnakh 1.0 | 4.5 | 10.8% | 18 |
| yagami.Tidus 0.11 | 4.8 | 10.3% | 3 |
| mc2.enemy.Original 0.9 | 5.8 | 9.0% | 8 |
| dft.Calliope 5.6 | 7.0 | 7.0% | 1 |
| step.nanoPri 1.0 | 8.4 | 5.4% | 0 |
| robar.nano.Assertive_Melee 0.2 | 9.1 | 4.6% | 0 |
| rdm.Dueler 0.4x | 9.5 | 4.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.3 | 85.4 | 19 / 35 | 4648 |
| 2 | 1 | 66.4 | 81.0 | 17 / 35 | 4178 |
| 3 | 1 | 69.4 | 87.6 | 20 / 35 | 5118 |
| 4 | 1 | 70.7 | 90.2 | 21 / 35 | 5488 |
| 5 | 1 | 67.7 | 81.6 | 17 / 35 | 4920 |
| 6 | 1 | 67.3 | 81.9 | 15 / 35 | 4680 |
| 7 | 1 | 70.5 | 90.5 | 22 / 35 | 5412 |
| 8 | 1 | 69.1 | 83.2 | 17 / 35 | 5511 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| positive.Portia 1.26e | 84 | 69% |
| kc.micro.Figment 1.0 | 61 | 93% |
| pedersen.Grishnakh 1.0 | 19 | 47% |
| yagami.Tidus 0.11 | 13 | 92% |
| mc2.enemy.Original 0.9 | 7 | 100% |
| dft.Calliope 5.6 | 3 | 100% |
| step.nanoPri 1.0 | 2 | 100% |

Hadur died in 132 of 280 rounds, at a mean tick of 800. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| positive.Portia 1.26e | 44 | 33% | 104 |
| pedersen.Grishnakh 1.0 | 25 | 19% | 31 |
| kc.micro.Figment 1.0 | 21 | 16% | 72 |
| yagami.Tidus 0.11 | 17 | 13% | 28 |
| mc2.enemy.Original 0.9 | 15 | 11% | 27 |
| robar.nano.Assertive_Melee 0.2 | 6 | 5% | 8 |
| step.nanoPri 1.0 | 2 | 2% | 4 |
| dft.Calliope 5.6 | 1 | 1% | 5 |
| rdm.Dueler 0.4x | 1 | 1% | 1 |

Posture (Hadur's M records, 267 rounds): 198285 melee ticks, 81855 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 79 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 79 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 61020 sent, 55111 reached their opponent, 8951 virtual hits (16.2% of those reached).

## Melee bench: F10

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 347 over 8 battles (43.4 per battle, most in one battle 53). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.2 | 97.2 | 247 / 280 | 1.25 | 22.4% | 55547 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 22.4% | 247 |
| DTF.Kludgy 1.2b | 2.3 | 14.0% | 19 |
| ne.Chimera 1.2 | 3.0 | 12.8% | 5 |
| ejb.Polaris 1.0.1 | 3.8 | 12.1% | 3 |
| vStar.RAFzilla 2.15 | 5.1 | 9.8% | 2 |
| tvv.micro.Antares 1.1.1 | 5.9 | 9.2% | 2 |
| kurios.DOSexe .9b | 7.5 | 5.7% | 1 |
| sam.Samspin 1.0 | 8.1 | 5.3% | 0 |
| Grystrion.RandomTrackerNOREV 1.0 | 8.6 | 4.6% | 1 |
| donjezza.Muncho 1.0 | 9.8 | 4.0% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.6 | 95.9 | 27 / 35 | 6911 |
| 2 | 1 | 73.7 | 98.4 | 32 / 35 | 7183 |
| 3 | 1 | 73.2 | 97.1 | 31 / 35 | 6981 |
| 4 | 1 | 72.5 | 94.9 | 29 / 35 | 6713 |
| 5 | 1 | 73.3 | 97.5 | 31 / 35 | 7006 |
| 6 | 1 | 73.6 | 98.7 | 33 / 35 | 6826 |
| 7 | 1 | 73.6 | 98.1 | 33 / 35 | 6977 |
| 8 | 1 | 73.3 | 97.1 | 31 / 35 | 6950 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| DTF.Kludgy 1.2b | 101 | 92% |
| ne.Chimera 1.2 | 69 | 96% |
| ejb.Polaris 1.0.1 | 47 | 98% |
| vStar.RAFzilla 2.15 | 24 | 96% |
| tvv.micro.Antares 1.1.1 | 13 | 92% |
| kurios.DOSexe .9b | 6 | 100% |
| donjezza.Muncho 1.0 | 1 | 0% |
| sam.Samspin 1.0 | 1 | 100% |
| Grystrion.RandomTrackerNOREV 1.0 | 1 | 0% |

Hadur died in 34 of 280 rounds, at a mean tick of 853. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| DTF.Kludgy 1.2b | 15 | 44% | 94 |
| ne.Chimera 1.2 | 7 | 21% | 57 |
| ejb.Polaris 1.0.1 | 5 | 15% | 60 |
| vStar.RAFzilla 2.15 | 2 | 6% | 25 |
| Grystrion.RandomTrackerNOREV 1.0 | 2 | 6% | 6 |
| tvv.micro.Antares 1.1.1 | 1 | 3% | 13 |
| donjezza.Muncho 1.0 | 1 | 3% | 3 |
| kurios.DOSexe .9b | 0 | 0% | 17 |
| sam.Samspin 1.0 | 0 | 0% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 264 rounds): 180242 melee ticks, 63882 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 57 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 57 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 56772 sent, 50656 reached their opponent, 10037 virtual hits (19.8% of those reached).

## Melee bench: F11

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 313 over 8 battles (39.1 per battle, most in one battle 46). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.2 | 88.5 | 165 / 280 | 2.03 | 19.3% | 41693 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 19.3% | 165 |
| rz.Aleph 0.34 | 2.0 | 15.5% | 60 |
| cx.mini.Nimrod 0.55 | 3.1 | 12.4% | 15 |
| djc.DynaBot 0.1.1 | 4.0 | 10.8% | 13 |
| rdt199.Warlord 0.73 | 5.3 | 9.2% | 15 |
| br2.MobyDickBot 1.6 | 6.3 | 8.4% | 6 |
| KiraNL.Chupacabra 0.4 | 7.1 | 7.3% | 0 |
| uji.YellohFellah 1.0 | 7.3 | 7.2% | 6 |
| stelo.MirrorNano 1.3 | 9.3 | 5.1% | 0 |
| jeremyreeder.Vincent 2011.12.09 | 9.8 | 4.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.0 | 87.9 | 21 / 35 | 5148 |
| 2 | 1 | 70.2 | 88.9 | 22 / 35 | 5745 |
| 3 | 1 | 68.7 | 86.7 | 20 / 35 | 5039 |
| 4 | 1 | 69.9 | 89.5 | 25 / 35 | 5206 |
| 5 | 1 | 68.1 | 87.9 | 18 / 35 | 4723 |
| 6 | 1 | 69.3 | 90.5 | 20 / 35 | 5102 |
| 7 | 1 | 70.5 | 92.1 | 20 / 35 | 5820 |
| 8 | 1 | 67.8 | 84.8 | 19 / 35 | 4910 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rz.Aleph 0.34 | 84 | 80% |
| djc.DynaBot 0.1.1 | 35 | 80% |
| cx.mini.Nimrod 0.55 | 34 | 79% |
| rdt199.Warlord 0.73 | 24 | 71% |
| br2.MobyDickBot 1.6 | 14 | 86% |
| uji.YellohFellah 1.0 | 12 | 92% |
| KiraNL.Chupacabra 0.4 | 2 | 100% |

Hadur died in 116 of 280 rounds, at a mean tick of 834. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rz.Aleph 0.34 | 42 | 36% | 109 |
| cx.mini.Nimrod 0.55 | 20 | 17% | 45 |
| rdt199.Warlord 0.73 | 20 | 17% | 43 |
| djc.DynaBot 0.1.1 | 18 | 16% | 41 |
| br2.MobyDickBot 1.6 | 6 | 5% | 17 |
| uji.YellohFellah 1.0 | 5 | 4% | 13 |
| KiraNL.Chupacabra 0.4 | 4 | 3% | 8 |
| jeremyreeder.Vincent 2011.12.09 | 1 | 1% | 2 |
| stelo.MirrorNano 1.3 | 0 | 0% | 1 |

Posture (Hadur's M records, 264 rounds): 196948 melee ticks, 64941 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 64 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 64 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 62175 sent, 55959 reached their opponent, 8397 virtual hits (15.0% of those reached).

## Melee bench: F12

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 288 over 8 battles (36.0 per battle, most in one battle 42). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.2 | 87.3 | 186 / 280 | 2.14 | 19.4% | 40477 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 19.4% | 186 |
| bts.wiki.RipCurl 0.9b | 2.5 | 13.7% | 37 |
| nat.PallasHawk 1.0 | 3.3 | 12.4% | 22 |
| darkcanuck.Leon 1.01 | 3.4 | 12.4% | 25 |
| brainfade.melee.Genghis 0.36 | 4.9 | 9.7% | 6 |
| jrm.Test0 1.0 | 6.1 | 8.6% | 1 |
| cs.sheldor.Talon 1.1 | 7.3 | 7.2% | 2 |
| jp.Perpy 16.0 | 8.3 | 6.2% | 0 |
| stuff.Vlad 0.1 | 8.8 | 5.5% | 1 |
| jaybot.bots.Oddball 4.0 | 9.6 | 4.9% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 67.8 | 84.8 | 19 / 35 | 4598 |
| 2 | 1 | 69.4 | 84.8 | 24 / 35 | 5343 |
| 3 | 1 | 68.6 | 86.3 | 22 / 35 | 4897 |
| 4 | 1 | 70.9 | 92.1 | 25 / 35 | 5461 |
| 5 | 1 | 70.4 | 90.2 | 26 / 35 | 5309 |
| 6 | 1 | 69.5 | 87.9 | 25 / 35 | 5110 |
| 7 | 1 | 67.3 | 82.5 | 19 / 35 | 4739 |
| 8 | 1 | 70.0 | 89.8 | 26 / 35 | 5020 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| bts.wiki.RipCurl 0.9b | 74 | 88% |
| darkcanuck.Leon 1.01 | 49 | 96% |
| nat.PallasHawk 1.0 | 46 | 80% |
| brainfade.melee.Genghis 0.36 | 17 | 94% |
| jrm.Test0 1.0 | 7 | 100% |
| cs.sheldor.Talon 1.1 | 5 | 100% |
| jaybot.bots.Oddball 4.0 | 4 | 100% |
| stuff.Vlad 0.1 | 3 | 67% |
| jp.Perpy 16.0 | 3 | 100% |

Hadur died in 96 of 280 rounds, at a mean tick of 637. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| bts.wiki.RipCurl 0.9b | 28 | 29% | 68 |
| nat.PallasHawk 1.0 | 15 | 16% | 59 |
| jrm.Test0 1.0 | 15 | 16% | 22 |
| darkcanuck.Leon 1.01 | 12 | 13% | 67 |
| brainfade.melee.Genghis 0.36 | 12 | 13% | 29 |
| cs.sheldor.Talon 1.1 | 7 | 7% | 16 |
| jp.Perpy 16.0 | 4 | 4% | 6 |
| stuff.Vlad 0.1 | 2 | 2% | 7 |
| jaybot.bots.Oddball 4.0 | 1 | 1% | 4 |

Posture (Hadur's M records, 264 rounds): 161182 melee ticks, 43603 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 41 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 41 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 53520 sent, 47331 reached their opponent, 8397 virtual hits (17.7% of those reached).

## Melee bench: F13

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 272 over 8 battles (34.0 per battle, most in one battle 42). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.9 | 85.6 | 128 / 280 | 2.30 | 17.8% | 40145 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.1 | 17.8% | 128 |
| ags.Glacier 0.2.11 | 2.4 | 16.3% | 57 |
| mn.Combat 3.25.0 | 2.5 | 16.2% | 80 |
| shinh.Entangled 0.3 | 4.4 | 11.4% | 10 |
| gh.micro.Gruweltje 0.7 | 4.6 | 11.0% | 4 |
| apc.Colossus2 0.17 | 6.1 | 7.8% | 0 |
| stelo.Wang 1.0 | 7.1 | 6.6% | 1 |
| ayk.WallHugger 1.0 | 8.3 | 5.0% | 0 |
| maribo.FollowFire 1 | 8.5 | 4.8% | 0 |
| sample.Tracker 1.0 | 10.0 | 3.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 67.6 | 83.8 | 15 / 35 | 5095 |
| 2 | 1 | 67.5 | 85.4 | 15 / 35 | 4608 |
| 3 | 1 | 67.6 | 86.0 | 15 / 35 | 4678 |
| 4 | 1 | 69.3 | 86.7 | 19 / 35 | 5809 |
| 5 | 1 | 69.7 | 90.8 | 21 / 35 | 5427 |
| 6 | 2 | 66.4 | 83.8 | 11 / 35 | 4396 |
| 7 | 1 | 66.7 | 81.3 | 16 / 35 | 4777 |
| 8 | 1 | 68.7 | 86.7 | 16 / 35 | 5355 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| mn.Combat 3.25.0 | 83 | 69% |
| ags.Glacier 0.2.11 | 68 | 69% |
| shinh.Entangled 0.3 | 15 | 67% |
| gh.micro.Gruweltje 0.7 | 13 | 100% |
| apc.Colossus2 0.17 | 1 | 100% |

Hadur died in 152 of 280 rounds, at a mean tick of 803. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| ags.Glacier 0.2.11 | 57 | 38% | 98 |
| mn.Combat 3.25.0 | 50 | 33% | 111 |
| shinh.Entangled 0.3 | 18 | 12% | 28 |
| gh.micro.Gruweltje 0.7 | 14 | 9% | 29 |
| apc.Colossus2 0.17 | 7 | 5% | 8 |
| maribo.FollowFire 1 | 3 | 2% | 3 |
| ayk.WallHugger 1.0 | 2 | 1% | 2 |
| stelo.Wang 1.0 | 1 | 1% | 1 |

Posture (Hadur's M records, 265 rounds): 191265 melee ticks, 77819 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 43 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 41 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 53478 sent, 47041 reached their opponent, 7612 virtual hits (16.2% of those reached).

## Melee bench: F14

hadur117.Hadur 3.27.1aa against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 289 over 8 battles (36.1 per battle, most in one battle 44). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 75.0 | 98.4 | 265 / 280 | 1.13 | 26.3% | 61091 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 26.3% | 265 |
| simonton.micro.Sprout 1.1.3 | 2.0 | 16.4% | 11 |
| sanyi.mikrobi.Roberto 1.0 | 3.4 | 11.0% | 1 |
| Lo_Ian.Gandalf_V4 4.0 | 4.0 | 10.6% | 1 |
| dmh.robocode.robot.RedDwarf 0.4 | 5.6 | 9.3% | 0 |
| co.edu.usb.rc.LidisTron 1.0 | 5.9 | 9.0% | 0 |
| sheldor.micro.PointInLineRRAL 1.0 | 6.1 | 9.0% | 1 |
| pa.Improved 1.0 | 8.0 | 6.7% | 1 |
| sample.TrackFire 1.0 | 9.0 | 1.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 75.2 | 99.6 | 34 / 35 | 7537 |
| 2 | 1 | 75.6 | 99.6 | 34 / 35 | 7979 |
| 3 | 1 | 74.0 | 96.8 | 30 / 35 | 7176 |
| 4 | 1 | 75.2 | 100.0 | 35 / 35 | 7531 |
| 5 | 1 | 74.3 | 96.8 | 33 / 35 | 7394 |
| 6 | 1 | 74.5 | 97.9 | 31 / 35 | 7337 |
| 7 | 1 | 76.1 | 99.3 | 34 / 35 | 8295 |
| 8 | 1 | 75.1 | 97.1 | 34 / 35 | 7842 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| simonton.micro.Sprout 1.1.3 | 156 | 96% |
| sanyi.mikrobi.Roberto 1.0 | 52 | 98% |
| sheldor.micro.PointInLineRRAL 1.0 | 31 | 97% |
| co.edu.usb.rc.LidisTron 1.0 | 12 | 100% |
| pa.Improved 1.0 | 10 | 100% |
| Lo_Ian.Gandalf_V4 4.0 | 9 | 100% |
| dmh.robocode.robot.RedDwarf 0.4 | 4 | 100% |

Hadur died in 15 of 280 rounds, at a mean tick of 780. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| simonton.micro.Sprout 1.1.3 | 10 | 67% | 137 |
| sheldor.micro.PointInLineRRAL 1.0 | 2 | 13% | 37 |
| sanyi.mikrobi.Roberto 1.0 | 1 | 7% | 60 |
| Lo_Ian.Gandalf_V4 4.0 | 1 | 7% | 9 |
| pa.Improved 1.0 | 1 | 7% | 6 |
| co.edu.usb.rc.LidisTron 1.0 | 0 | 0% | 17 |
| dmh.robocode.robot.RedDwarf 0.4 | 0 | 0% | 9 |

Posture (Hadur's M records, 264 rounds): 156269 melee ticks, 63182 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 48 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 48 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 44254 sent, 39061 reached their opponent, 11394 virtual hits (29.2% of those reached).

## Melee bench: F15

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 255 over 8 battles (31.9 per battle, most in one battle 38). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.1 | 91.7 | 202 / 280 | 1.75 | 21.5% | 53428 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 21.5% | 202 |
| kawigi.micro.Shiz 1.1 | 2.3 | 13.7% | 15 |
| emp.Yngwie 1.11 | 3.3 | 12.9% | 38 |
| mld.DustBunny 3.8 | 3.5 | 12.6% | 8 |
| cb.nano.Insomnia 1.0 | 5.5 | 8.8% | 0 |
| kawigi.robot.Girl 1.2 | 5.5 | 9.1% | 18 |
| lambdaxy.TBot 0.1 | 7.5 | 6.4% | 0 |
| Grystrion.TrackerWO 1.0 | 7.6 | 6.2% | 0 |
| divineomega.TrialBot 0.003 | 9.1 | 4.6% | 0 |
| com.cgarias.rc.AdvancedTrackerII 1.0 | 9.8 | 4.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.6 | 96.5 | 30 / 35 | 6813 |
| 2 | 1 | 72.3 | 94.0 | 25 / 35 | 6549 |
| 3 | 1 | 71.9 | 92.7 | 26 / 35 | 6476 |
| 4 | 1 | 71.2 | 88.6 | 22 / 35 | 6732 |
| 5 | 1 | 71.3 | 88.6 | 24 / 35 | 6545 |
| 6 | 1 | 70.9 | 87.6 | 22 / 35 | 6544 |
| 7 | 1 | 71.6 | 89.5 | 23 / 35 | 6655 |
| 8 | 1 | 73.9 | 96.2 | 30 / 35 | 7114 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| emp.Yngwie 1.11 | 90 | 87% |
| mld.DustBunny 3.8 | 57 | 95% |
| kawigi.micro.Shiz 1.1 | 46 | 98% |
| kawigi.robot.Girl 1.2 | 22 | 82% |
| divineomega.TrialBot 0.003 | 5 | 100% |
| cb.nano.Insomnia 1.0 | 1 | 100% |
| Grystrion.TrackerWO 1.0 | 1 | 100% |

Hadur died in 79 of 280 rounds, at a mean tick of 931. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| emp.Yngwie 1.11 | 28 | 35% | 122 |
| kawigi.micro.Shiz 1.1 | 14 | 18% | 45 |
| kawigi.robot.Girl 1.2 | 14 | 18% | 26 |
| mld.DustBunny 3.8 | 11 | 14% | 50 |
| cb.nano.Insomnia 1.0 | 5 | 6% | 8 |
| divineomega.TrialBot 0.003 | 4 | 5% | 16 |
| Grystrion.TrackerWO 1.0 | 2 | 3% | 6 |
| lambdaxy.TBot 0.1 | 0 | 0% | 4 |
| com.cgarias.rc.AdvancedTrackerII 1.0 | 0 | 0% | 2 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 266 rounds): 209018 melee ticks, 69465 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 95 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 95 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 65199 sent, 59083 reached their opponent, 10938 virtual hits (18.5% of those reached).

## Melee bench: F16

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 288 over 8 battles (36.0 per battle, most in one battle 39). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.7 | 95.6 | 230 / 280 | 1.40 | 22.7% | 57225 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 22.7% | 230 |
| gh.Griezel 0.5.2 | 2.0 | 15.3% | 29 |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 3.0 | 13.7% | 4 |
| techdude.forest.FlamingForest 1.1 | 4.3 | 10.1% | 12 |
| bvh.fnr.Fenrir 0.36l | 4.8 | 9.5% | 3 |
| tvv.nano.Polaris 1.2 | 6.4 | 7.9% | 1 |
| stelo.IntrinsicVolatility 1.4 | 6.6 | 7.6% | 1 |
| repositorio.NanoStep 1.0 | 8.9 | 4.3% | 0 |
| asd.Cthulhu 1.3 | 9.0 | 4.5% | 0 |
| divineomega.DivineBot 1.9.4.5 | 9.1 | 4.4% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.6 | 91.7 | 24 / 35 | 7002 |
| 2 | 1 | 73.3 | 94.6 | 28 / 35 | 7114 |
| 3 | 1 | 73.8 | 95.9 | 29 / 35 | 7010 |
| 4 | 1 | 74.1 | 97.1 | 32 / 35 | 7372 |
| 5 | 1 | 73.8 | 95.9 | 28 / 35 | 7198 |
| 6 | 1 | 73.8 | 94.6 | 29 / 35 | 7242 |
| 7 | 1 | 73.0 | 96.5 | 27 / 35 | 6568 |
| 8 | 1 | 74.9 | 98.4 | 33 / 35 | 7719 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| gh.Griezel 0.5.2 | 116 | 87% |
| techdude.forest.FlamingForest 1.1 | 57 | 89% |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 45 | 96% |
| bvh.fnr.Fenrir 0.36l | 20 | 90% |
| stelo.IntrinsicVolatility 1.4 | 10 | 100% |
| divineomega.DivineBot 1.9.4.5 | 4 | 100% |
| tvv.nano.Polaris 1.2 | 3 | 100% |

Hadur died in 52 of 280 rounds, at a mean tick of 1113. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| gh.Griezel 0.5.2 | 18 | 35% | 116 |
| bvh.fnr.Fenrir 0.36l | 13 | 25% | 29 |
| techdude.forest.FlamingForest 1.1 | 10 | 19% | 66 |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 3 | 6% | 40 |
| stelo.IntrinsicVolatility 1.4 | 3 | 6% | 12 |
| tvv.nano.Polaris 1.2 | 3 | 6% | 8 |
| divineomega.DivineBot 1.9.4.5 | 1 | 2% | 9 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 265 rounds): 219987 melee ticks, 95559 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 32 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 32 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 68840 sent, 62781 reached their opponent, 11421 virtual hits (18.2% of those reached).

## Melee bench: F17

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 272 over 8 battles (34.0 per battle, most in one battle 39). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.0 | 91.8 | 213 / 280 | 1.74 | 22.2% | 59919 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 22.2% | 213 |
| et.Predator 1.8 | 2.5 | 13.1% | 21 |
| oog.melee.Mercutio 1.0 | 3.3 | 12.1% | 20 |
| cx.BlestPain 1.41 | 3.3 | 12.3% | 17 |
| maribo.melee.BMV 0.1 | 5.5 | 9.5% | 4 |
| ahf.NanoAndrew .4 | 5.8 | 9.2% | 2 |
| nic.Nicator 2.4 | 6.8 | 8.2% | 2 |
| edu.otg.spr.TheTeacher 1.2 | 8.4 | 5.7% | 0 |
| tex.Longbot 0.4 | 8.6 | 5.5% | 1 |
| goblin.Bender 2.4 | 10.0 | 2.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.3 | 96.5 | 30 / 35 | 8003 |
| 2 | 1 | 73.1 | 93.3 | 28 / 35 | 7396 |
| 3 | 1 | 73.5 | 91.7 | 31 / 35 | 7701 |
| 4 | 1 | 72.2 | 90.5 | 25 / 35 | 7151 |
| 5 | 1 | 72.5 | 92.4 | 27 / 35 | 7127 |
| 6 | 1 | 73.6 | 91.1 | 25 / 35 | 7959 |
| 7 | 1 | 72.1 | 87.9 | 22 / 35 | 7260 |
| 8 | 1 | 72.6 | 90.8 | 25 / 35 | 7322 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| et.Predator 1.8 | 79 | 92% |
| oog.melee.Mercutio 1.0 | 66 | 91% |
| cx.BlestPain 1.41 | 57 | 95% |
| maribo.melee.BMV 0.1 | 15 | 87% |
| ahf.NanoAndrew .4 | 10 | 100% |
| tex.Longbot 0.4 | 2 | 100% |
| nic.Nicator 2.4 | 2 | 50% |

Hadur died in 67 of 280 rounds, at a mean tick of 849. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| cx.BlestPain 1.41 | 17 | 25% | 78 |
| et.Predator 1.8 | 13 | 19% | 76 |
| oog.melee.Mercutio 1.0 | 12 | 18% | 69 |
| ahf.NanoAndrew .4 | 11 | 16% | 23 |
| maribo.melee.BMV 0.1 | 9 | 13% | 18 |
| nic.Nicator 2.4 | 3 | 4% | 5 |
| tex.Longbot 0.4 | 2 | 3% | 2 |
| edu.otg.spr.TheTeacher 1.2 | 0 | 0% | 7 |
| goblin.Bender 2.4 | 0 | 0% | 1 |

Posture (Hadur's M records, 264 rounds): 200263 melee ticks, 151495 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 72 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 72 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 63673 sent, 57702 reached their opponent, 12853 virtual hits (22.3% of those reached).

## Melee bench: F18

hadur117.Hadur 3.27.1aa against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 337 over 8 battles (42.1 per battle, most in one battle 48). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.7 | 95.5 | 236 / 280 | 1.36 | 24.5% | 48948 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 24.5% | 236 |
| agd.Mooserwirt2 2.7 | 2.3 | 13.4% | 10 |
| uji.DBH 1.1 | 2.9 | 12.5% | 11 |
| sigterm.Sigterm 1.0 | 4.5 | 10.3% | 9 |
| ratosh.Nobo 0.21 | 5.5 | 9.7% | 5 |
| kawigi.mini.Fhqwhgads 1.1 | 5.6 | 9.0% | 3 |
| spinnercat.Robovirus 2.718 | 6.4 | 8.5% | 2 |
| WarfaJibril.Jibril_Warfa_Andromeda 1.11 | 8.4 | 5.9% | 0 |
| stelo.WangRobot 1.0 | 8.5 | 6.1% | 4 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.9 | 98.9 | 32 / 35 | 6388 |
| 2 | 1 | 72.0 | 93.2 | 28 / 35 | 5973 |
| 3 | 1 | 73.1 | 95.4 | 30 / 35 | 6150 |
| 4 | 1 | 71.6 | 93.9 | 28 / 35 | 5753 |
| 5 | 1 | 72.7 | 96.8 | 31 / 35 | 6060 |
| 6 | 1 | 73.8 | 97.9 | 32 / 35 | 6548 |
| 7 | 1 | 71.4 | 93.2 | 27 / 35 | 5718 |
| 8 | 1 | 72.9 | 95.0 | 28 / 35 | 6358 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| agd.Mooserwirt2 2.7 | 87 | 94% |
| uji.DBH 1.1 | 69 | 90% |
| sigterm.Sigterm 1.0 | 42 | 95% |
| kawigi.mini.Fhqwhgads 1.1 | 18 | 83% |
| stelo.WangRobot 1.0 | 18 | 94% |
| ratosh.Nobo 0.21 | 14 | 93% |
| WarfaJibril.Jibril_Warfa_Andromeda 1.11 | 4 | 100% |
| spinnercat.Robovirus 2.718 | 1 | 100% |

Hadur died in 44 of 280 rounds, at a mean tick of 834. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| agd.Mooserwirt2 2.7 | 12 | 27% | 81 |
| uji.DBH 1.1 | 9 | 20% | 56 |
| sigterm.Sigterm 1.0 | 8 | 18% | 38 |
| ratosh.Nobo 0.21 | 7 | 16% | 34 |
| kawigi.mini.Fhqwhgads 1.1 | 3 | 7% | 26 |
| spinnercat.Robovirus 2.718 | 2 | 5% | 17 |
| WarfaJibril.Jibril_Warfa_Andromeda 1.11 | 2 | 5% | 13 |
| stelo.WangRobot 1.0 | 1 | 2% | 11 |

Posture (Hadur's M records, 265 rounds): 167276 melee ticks, 69485 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 50 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 50 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 1.

Targeting waves (265 rounds): 49859 sent, 44479 reached their opponent, 10661 virtual hits (24.0% of those reached).

## Melee bench: F19

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 331 over 8 battles (41.4 per battle, most in one battle 55). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.2 | 97.7 | 262 / 280 | 1.20 | 23.2% | 56927 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 23.2% | 262 |
| davidalves.net.DuelistMiniMelee 1.2 | 2.0 | 14.5% | 8 |
| krillr.mini.JointStrike 2.0.0 | 3.4 | 11.5% | 2 |
| mld.Infinity 2.2 | 3.6 | 11.4% | 4 |
| erdnis.Rover 0.3 | 5.0 | 10.3% | 0 |
| patson.PatsonTestBot 1.0 | 6.0 | 8.4% | 0 |
| mbh.Mbh 0.1 | 7.4 | 7.4% | 1 |
| pac.ABC 2.1 | 8.0 | 6.6% | 3 |
| pbg.R2D2 1.0 | 8.6 | 5.6% | 0 |
| pedersen.Moron 2.0 | 10.0 | 1.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.7 | 98.7 | 33 / 35 | 7410 |
| 2 | 1 | 75.3 | 100.0 | 35 / 35 | 7665 |
| 3 | 1 | 74.2 | 98.4 | 32 / 35 | 6997 |
| 4 | 1 | 74.0 | 98.7 | 32 / 35 | 7073 |
| 5 | 1 | 73.2 | 94.9 | 32 / 35 | 6484 |
| 6 | 1 | 73.5 | 95.9 | 32 / 35 | 6794 |
| 7 | 1 | 74.8 | 98.7 | 33 / 35 | 7607 |
| 8 | 1 | 74.0 | 96.5 | 33 / 35 | 6897 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| davidalves.net.DuelistMiniMelee 1.2 | 153 | 98% |
| krillr.mini.JointStrike 2.0.0 | 43 | 98% |
| mld.Infinity 2.2 | 19 | 100% |
| erdnis.Rover 0.3 | 17 | 100% |
| pbg.R2D2 1.0 | 10 | 100% |
| patson.PatsonTestBot 1.0 | 10 | 100% |
| mbh.Mbh 0.1 | 8 | 100% |
| pac.ABC 2.1 | 7 | 86% |

Hadur died in 18 of 280 rounds, at a mean tick of 713. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| davidalves.net.DuelistMiniMelee 1.2 | 7 | 39% | 77 |
| mld.Infinity 2.2 | 3 | 17% | 41 |
| krillr.mini.JointStrike 2.0.0 | 2 | 11% | 45 |
| erdnis.Rover 0.3 | 2 | 11% | 41 |
| pac.ABC 2.1 | 2 | 11% | 13 |
| patson.PatsonTestBot 1.0 | 1 | 6% | 33 |
| mbh.Mbh 0.1 | 1 | 6% | 12 |
| pbg.R2D2 1.0 | 0 | 0% | 9 |

Posture (Hadur's M records, 264 rounds): 160157 melee ticks, 47792 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 40 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 40 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 52480 sent, 46524 reached their opponent, 10821 virtual hits (23.3% of those reached).

## Melee bench: F20

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 230 over 8 battles (28.8 per battle, most in one battle 35). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.7 | 95.8 | 228 / 280 | 1.38 | 23.0% | 59164 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 23.0% | 228 |
| trm.Wrekt 1.1.6.f | 2.0 | 15.4% | 27 |
| catcat20.Rabbit 0.001 | 3.6 | 10.8% | 15 |
| fwb.Nine 1.0.1 | 4.0 | 10.5% | 10 |
| nz.jdc.nano.GridFu 1.0 | 4.5 | 10.1% | 0 |
| m3thos.mini.Eva01 0.5.5 | 5.9 | 8.5% | 0 |
| bayen.nut.Squirrel 1.615 | 7.1 | 6.9% | 0 |
| ntc.ControlledChaos 1.1.4 | 8.3 | 5.6% | 0 |
| djdjdj.NanoSkunk10 1.0 | 8.6 | 5.3% | 0 |
| sample.MyFirstJuniorRobot 1.0 | 10.0 | 3.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.4 | 94.6 | 27 / 35 | 7335 |
| 2 | 1 | 72.8 | 93.0 | 28 / 35 | 6747 |
| 3 | 1 | 75.1 | 98.7 | 32 / 35 | 8123 |
| 4 | 1 | 73.2 | 94.9 | 29 / 35 | 7111 |
| 5 | 1 | 74.4 | 97.5 | 29 / 35 | 7566 |
| 6 | 1 | 73.5 | 96.2 | 28 / 35 | 7150 |
| 7 | 1 | 73.8 | 94.0 | 26 / 35 | 7851 |
| 8 | 1 | 73.7 | 97.1 | 29 / 35 | 7281 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| trm.Wrekt 1.1.6.f | 138 | 88% |
| catcat20.Rabbit 0.001 | 54 | 89% |
| fwb.Nine 1.0.1 | 40 | 93% |
| nz.jdc.nano.GridFu 1.0 | 9 | 100% |
| m3thos.mini.Eva01 0.5.5 | 8 | 100% |
| bayen.nut.Squirrel 1.615 | 2 | 100% |
| ntc.ControlledChaos 1.1.4 | 2 | 100% |

Hadur died in 52 of 280 rounds, at a mean tick of 1005. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| trm.Wrekt 1.1.6.f | 27 | 52% | 131 |
| fwb.Nine 1.0.1 | 9 | 17% | 29 |
| catcat20.Rabbit 0.001 | 8 | 15% | 66 |
| m3thos.mini.Eva01 0.5.5 | 3 | 6% | 13 |
| nz.jdc.nano.GridFu 1.0 | 2 | 4% | 20 |
| ntc.ControlledChaos 1.1.4 | 2 | 4% | 9 |
| bayen.nut.Squirrel 1.615 | 1 | 2% | 6 |
| sample.MyFirstJuniorRobot 1.0 | 0 | 0% | 5 |

Posture (Hadur's M records, 265 rounds): 201379 melee ticks, 81890 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 26 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 26 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 61701 sent, 55562 reached their opponent, 12442 virtual hits (22.4% of those reached).

## Melee bench: F21

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 217 over 8 battles (27.1 per battle, most in one battle 34). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.7 | 96.2 | 237 / 280 | 1.34 | 22.8% | 56610 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 22.8% | 237 |
| eem.EvBot v4.6.16 | 2.0 | 15.3% | 27 |
| dummy.mini.Scimitar 1.01 | 3.0 | 13.6% | 7 |
| cf.RiO.RiOx 4.2.1 | 4.0 | 11.6% | 4 |
| eld.Hmm 1.0 | 5.5 | 8.1% | 4 |
| oa.weak.BotherBot 0.1 | 5.5 | 7.8% | 1 |
| fire219.CatBot 1.0 | 7.1 | 6.1% | 0 |
| el.JumpShoot 0.2 | 8.3 | 5.5% | 0 |
| PSW.Relentless 0.1 | 8.6 | 5.4% | 0 |
| arthord.MannyPacquiao Beta | 10.0 | 3.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.7 | 99.4 | 34 / 35 | 7290 |
| 2 | 1 | 73.1 | 95.2 | 28 / 35 | 6780 |
| 3 | 1 | 74.5 | 99.4 | 34 / 35 | 7214 |
| 4 | 1 | 74.2 | 96.8 | 29 / 35 | 7480 |
| 5 | 1 | 73.1 | 93.7 | 28 / 35 | 7014 |
| 6 | 1 | 72.6 | 91.4 | 26 / 35 | 6900 |
| 7 | 1 | 73.8 | 97.5 | 30 / 35 | 6939 |
| 8 | 1 | 73.8 | 96.2 | 28 / 35 | 6993 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.EvBot v4.6.16 | 167 | 90% |
| dummy.mini.Scimitar 1.01 | 39 | 90% |
| cf.RiO.RiOx 4.2.1 | 38 | 97% |
| eld.Hmm 1.0 | 11 | 91% |
| oa.weak.BotherBot 0.1 | 1 | 100% |
| fire219.CatBot 1.0 | 1 | 100% |
| el.JumpShoot 0.2 | 1 | 100% |

Hadur died in 43 of 280 rounds, at a mean tick of 1186. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.EvBot v4.6.16 | 21 | 49% | 125 |
| dummy.mini.Scimitar 1.01 | 8 | 19% | 62 |
| cf.RiO.RiOx 4.2.1 | 7 | 16% | 36 |
| eld.Hmm 1.0 | 4 | 9% | 34 |
| PSW.Relentless 0.1 | 3 | 7% | 3 |
| oa.weak.BotherBot 0.1 | 0 | 0% | 12 |
| arthord.MannyPacquiao Beta | 0 | 0% | 3 |
| el.JumpShoot 0.2 | 0 | 0% | 1 |

Posture (Hadur's M records, 265 rounds): 224128 melee ticks, 111689 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 97 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 97 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 62761 sent, 56843 reached their opponent, 10136 virtual hits (17.8% of those reached).

## Melee bench: F22

hadur117.Hadur 3.27.1aa against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 262 over 8 battles (32.8 per battle, most in one battle 38). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.5 | 90.1 | 171 / 280 | 1.79 | 21.9% | 42959 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 21.9% | 171 |
| pe.SandboxDT 2.71m | 2.5 | 16.6% | 60 |
| kvk.HebusLeTroll 0.35 | 2.6 | 15.3% | 26 |
| jlm.javaDisturbance 0.59 | 3.9 | 13.2% | 16 |
| bigpete.Stewie 1.0 | 5.0 | 10.0% | 7 |
| yk.JahRoslav 1.1 | 6.6 | 6.7% | 2 |
| tad.Dalek98 0.98 | 7.0 | 6.2% | 0 |
| gg.Squaraus 0.6 | 7.4 | 5.8% | 0 |
| pbg.NinjaX 1.2 | 9.0 | 4.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.8 | 94.6 | 24 / 35 | 5490 |
| 2 | 1 | 69.6 | 88.2 | 18 / 35 | 5139 |
| 3 | 1 | 70.5 | 90.4 | 22 / 35 | 5433 |
| 4 | 1 | 71.1 | 92.9 | 25 / 35 | 5239 |
| 5 | 1 | 70.4 | 88.2 | 19 / 35 | 5743 |
| 6 | 1 | 70.5 | 90.7 | 20 / 35 | 5202 |
| 7 | 1 | 69.9 | 86.4 | 20 / 35 | 5369 |
| 8 | 1 | 70.5 | 89.3 | 23 / 35 | 5344 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| pe.SandboxDT 2.71m | 91 | 66% |
| jlm.javaDisturbance 0.59 | 63 | 87% |
| kvk.HebusLeTroll 0.35 | 57 | 72% |
| bigpete.Stewie 1.0 | 16 | 81% |
| yk.JahRoslav 1.1 | 1 | 100% |
| pbg.NinjaX 1.2 | 1 | 100% |

Hadur died in 110 of 280 rounds, at a mean tick of 941. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pe.SandboxDT 2.71m | 44 | 40% | 106 |
| kvk.HebusLeTroll 0.35 | 32 | 29% | 73 |
| jlm.javaDisturbance 0.59 | 16 | 15% | 60 |
| bigpete.Stewie 1.0 | 10 | 9% | 25 |
| tad.Dalek98 0.98 | 3 | 3% | 4 |
| yk.JahRoslav 1.1 | 3 | 3% | 4 |
| gg.Squaraus 0.6 | 1 | 1% | 3 |
| pbg.NinjaX 1.2 | 0 | 0% | 2 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 268 rounds): 200484 melee ticks, 70634 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 43 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (268 rounds): longest scan gap while four or more were alive 43 ticks (268 rounds over 8); rounds whose longest gap at any count was over 8: 268; robots dropped as dead without a death event: 0.

Targeting waves (268 rounds): 57468 sent, 51976 reached their opponent, 7732 virtual hits (14.9% of those reached).

## Melee bench: F23

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 220 over 8 battles (27.5 per battle, most in one battle 33). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 75.5 | 98.5 | 263 / 280 | 1.14 | 24.2% | 62424 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 24.2% | 263 |
| pe.SandboxLump 1.52 | 2.1 | 15.3% | 9 |
| cre.Karolos 0.32 | 2.9 | 13.3% | 5 |
| stelo.AreaTargetingBot 1.1 | 4.5 | 9.7% | 0 |
| stelo.RamTrackSurfer 1.2 | 5.0 | 9.5% | 2 |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 6.3 | 8.6% | 1 |
| cw.megas.Blade 0.8 | 6.5 | 8.2% | 0 |
| sample.Walls 1.0 | 7.8 | 7.3% | 0 |
| cli.WasteOfAmmo 1.0 | 9.3 | 2.2% | 0 |
| rrh.Iwillfindyou 2.0 | 9.8 | 1.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.9 | 96.5 | 30 / 35 | 7729 |
| 2 | 1 | 75.0 | 97.5 | 32 / 35 | 7588 |
| 3 | 1 | 75.3 | 99.0 | 33 / 35 | 7795 |
| 4 | 1 | 75.3 | 99.7 | 34 / 35 | 7292 |
| 5 | 1 | 76.1 | 98.7 | 34 / 35 | 8109 |
| 6 | 1 | 75.9 | 100.0 | 35 / 35 | 7970 |
| 7 | 1 | 75.8 | 98.1 | 33 / 35 | 8101 |
| 8 | 1 | 75.7 | 98.1 | 32 / 35 | 7840 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| cre.Karolos 0.32 | 115 | 99% |
| pe.SandboxLump 1.52 | 113 | 96% |
| stelo.RamTrackSurfer 1.2 | 21 | 95% |
| stelo.AreaTargetingBot 1.1 | 12 | 100% |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 4 | 100% |
| cw.megas.Blade 0.8 | 2 | 100% |
| rrh.Iwillfindyou 2.0 | 1 | 100% |
| sample.Walls 1.0 | 1 | 100% |

Hadur died in 17 of 280 rounds, at a mean tick of 732. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pe.SandboxLump 1.52 | 9 | 53% | 113 |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 3 | 18% | 7 |
| cre.Karolos 0.32 | 2 | 12% | 84 |
| stelo.RamTrackSurfer 1.2 | 1 | 6% | 32 |
| stelo.AreaTargetingBot 1.1 | 1 | 6% | 16 |
| sample.Walls 1.0 | 1 | 6% | 13 |
| cw.megas.Blade 0.8 | 0 | 0% | 7 |
| rrh.Iwillfindyou 2.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 264 rounds): 150420 melee ticks, 56734 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 47 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 47 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 45219 sent, 38959 reached their opponent, 11943 virtual hits (30.7% of those reached).

## Melee bench: F24

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 236 over 8 battles (29.5 per battle, most in one battle 34). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.4 | 85.6 | 139 / 280 | 2.29 | 18.6% | 41032 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 18.6% | 139 |
| rz.GlowBlowMelee 1.4 | 2.3 | 13.9% | 41 |
| florent.XSeries.X2 0.12 | 3.0 | 13.3% | 37 |
| davidalves.Phoenix 0.54 | 4.0 | 12.3% | 40 |
| pedersen.Ugluk 1.1.1 | 4.9 | 11.7% | 15 |
| oog.melee.Corsair 1.0 | 5.9 | 9.6% | 6 |
| lunchie.Lunchbox 0.93 | 7.4 | 5.9% | 1 |
| stelo.SoJNanoMelee 1.1 | 7.8 | 5.7% | 1 |
| as.FrankTheTank 1.3 | 9.3 | 4.9% | 0 |
| evd.X1 0.01 | 9.6 | 4.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.6 | 88.6 | 19 / 35 | 5220 |
| 2 | 1 | 65.0 | 75.9 | 14 / 35 | 4625 |
| 3 | 1 | 68.0 | 86.0 | 14 / 35 | 4870 |
| 4 | 1 | 69.8 | 91.1 | 18 / 35 | 5485 |
| 5 | 1 | 69.9 | 88.6 | 22 / 35 | 5342 |
| 6 | 1 | 66.3 | 80.0 | 14 / 35 | 4613 |
| 7 | 1 | 69.4 | 87.9 | 19 / 35 | 5568 |
| 8 | 1 | 69.3 | 87.0 | 19 / 35 | 5309 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rz.GlowBlowMelee 1.4 | 53 | 75% |
| florent.XSeries.X2 0.12 | 52 | 75% |
| pedersen.Ugluk 1.1.1 | 33 | 73% |
| davidalves.Phoenix 0.54 | 32 | 63% |
| oog.melee.Corsair 1.0 | 15 | 93% |
| lunchie.Lunchbox 0.93 | 2 | 100% |

Hadur died in 141 of 280 rounds, at a mean tick of 769. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| florent.XSeries.X2 0.12 | 40 | 28% | 67 |
| rz.GlowBlowMelee 1.4 | 31 | 22% | 73 |
| davidalves.Phoenix 0.54 | 30 | 21% | 55 |
| pedersen.Ugluk 1.1.1 | 18 | 13% | 31 |
| oog.melee.Corsair 1.0 | 13 | 9% | 37 |
| lunchie.Lunchbox 0.93 | 4 | 3% | 7 |
| as.FrankTheTank 1.3 | 3 | 2% | 4 |
| evd.X1 0.01 | 2 | 1% | 4 |
| stelo.SoJNanoMelee 1.1 | 0 | 0% | 2 |

Posture (Hadur's M records, 264 rounds): 178253 melee ticks, 64033 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 65 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 65 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 55795 sent, 49547 reached their opponent, 9321 virtual hits (18.8% of those reached).

## Melee bench: F25

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 247 over 8 battles (30.9 per battle, most in one battle 36). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.4 | 90.8 | 210 / 280 | 1.83 | 20.3% | 40858 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 20.3% | 210 |
| voidious.mini.BrokenSword 2.0.3 | 2.3 | 13.7% | 22 |
| voidious.micro.BlitzBat 1.05 | 3.0 | 13.0% | 15 |
| jdw.Hurricane 1.4 | 3.8 | 11.6% | 16 |
| gre.svman4.Morfeas 1.4.1 | 5.9 | 8.3% | 5 |
| ds.Oo 2.2 | 6.0 | 8.8% | 11 |
| awesomeness.Elite 1.0 | 6.5 | 7.4% | 2 |
| adt.Ar2 1.1 | 7.8 | 7.0% | 0 |
| gjr.Cephalosporin 0.1 | 8.9 | 5.7% | 0 |
| amk.ChumbaMini 0.2 | 10.0 | 4.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.4 | 91.7 | 27 / 35 | 4862 |
| 2 | 1 | 70.1 | 90.2 | 23 / 35 | 5128 |
| 3 | 1 | 70.2 | 91.4 | 26 / 35 | 4976 |
| 4 | 1 | 71.5 | 90.8 | 29 / 35 | 5643 |
| 5 | 1 | 69.9 | 89.8 | 25 / 35 | 4948 |
| 6 | 1 | 71.6 | 93.3 | 30 / 35 | 5420 |
| 7 | 1 | 70.6 | 91.4 | 25 / 35 | 5175 |
| 8 | 1 | 69.1 | 87.3 | 25 / 35 | 4706 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| voidious.mini.BrokenSword 2.0.3 | 71 | 92% |
| voidious.micro.BlitzBat 1.05 | 59 | 98% |
| jdw.Hurricane 1.4 | 48 | 90% |
| ds.Oo 2.2 | 17 | 82% |
| adt.Ar2 1.1 | 9 | 100% |
| awesomeness.Elite 1.0 | 8 | 100% |
| gre.svman4.Morfeas 1.4.1 | 8 | 75% |
| gjr.Cephalosporin 0.1 | 4 | 100% |
| amk.ChumbaMini 0.2 | 2 | 100% |

Hadur died in 71 of 280 rounds, at a mean tick of 606. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| voidious.micro.BlitzBat 1.05 | 18 | 25% | 54 |
| voidious.mini.BrokenSword 2.0.3 | 13 | 18% | 71 |
| jdw.Hurricane 1.4 | 13 | 18% | 58 |
| gre.svman4.Morfeas 1.4.1 | 11 | 15% | 20 |
| ds.Oo 2.2 | 7 | 10% | 29 |
| awesomeness.Elite 1.0 | 5 | 7% | 20 |
| adt.Ar2 1.1 | 2 | 3% | 12 |
| gjr.Cephalosporin 0.1 | 1 | 1% | 10 |
| amk.ChumbaMini 0.2 | 1 | 1% | 6 |

Posture (Hadur's M records, 266 rounds): 162653 melee ticks, 41257 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 33 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 33 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 55496 sent, 49376 reached their opponent, 8683 virtual hits (17.6% of those reached).

## Melee bench: F26

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 366 over 8 battles (45.8 per battle, most in one battle 56). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.4 | 95.6 | 228 / 280 | 1.40 | 23.2% | 63617 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 23.2% | 228 |
| ak.Fermat 2.0 | 2.0 | 14.2% | 24 |
| shu.nitro.LENIN .T34 | 3.3 | 12.1% | 15 |
| lrem.Spectre 0.4.4 | 3.8 | 11.8% | 6 |
| js.PinBall 1.6 | 5.3 | 10.4% | 4 |
| jaybot.adv.bots.JayBot 2.0 | 5.8 | 9.7% | 3 |
| gh.mini.GrubbmOne 1.0 | 7.4 | 7.2% | 0 |
| fullsail.LaxativeTeaTwo 1.0 | 7.6 | 7.0% | 0 |
| sample.SpinBot 1.0 | 9.0 | 3.4% | 0 |
| logiblocs.SittingDroid 1.0 | 10.0 | 1.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.2 | 95.9 | 27 / 35 | 7870 |
| 2 | 1 | 74.3 | 95.6 | 29 / 35 | 7963 |
| 3 | 1 | 74.2 | 95.2 | 28 / 35 | 7630 |
| 4 | 1 | 75.3 | 98.7 | 33 / 35 | 7983 |
| 5 | 1 | 73.9 | 94.0 | 27 / 35 | 7772 |
| 6 | 1 | 74.7 | 95.6 | 29 / 35 | 8351 |
| 7 | 1 | 74.4 | 95.6 | 27 / 35 | 8157 |
| 8 | 1 | 74.3 | 94.3 | 28 / 35 | 7891 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| ak.Fermat 2.0 | 94 | 85% |
| shu.nitro.LENIN .T34 | 62 | 92% |
| lrem.Spectre 0.4.4 | 55 | 95% |
| jaybot.adv.bots.JayBot 2.0 | 19 | 95% |
| js.PinBall 1.6 | 16 | 94% |
| fullsail.LaxativeTeaTwo 1.0 | 6 | 100% |

Hadur died in 52 of 280 rounds, at a mean tick of 879. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| ak.Fermat 2.0 | 20 | 38% | 79 |
| shu.nitro.LENIN .T34 | 12 | 23% | 87 |
| lrem.Spectre 0.4.4 | 7 | 13% | 46 |
| js.PinBall 1.6 | 6 | 12% | 26 |
| jaybot.adv.bots.JayBot 2.0 | 4 | 8% | 21 |
| fullsail.LaxativeTeaTwo 1.0 | 1 | 2% | 11 |
| gh.mini.GrubbmOne 1.0 | 1 | 2% | 7 |
| sample.SpinBot 1.0 | 1 | 2% | 2 |

Posture (Hadur's M records, 265 rounds): 200503 melee ticks, 61750 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 32 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 32 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 62152 sent, 56102 reached their opponent, 13849 virtual hits (24.7% of those reached).

## Melee bench: F27

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 266 over 8 battles (33.3 per battle, most in one battle 39). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.8 | 89.8 | 229 / 280 | 1.91 | 20.9% | 48290 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.1 | 20.9% | 229 |
| mk.Alpha 0.2.1 | 1.9 | 14.2% | 27 |
| EH.Eagle 1.0.6 | 3.1 | 11.3% | 5 |
| wee.Gem 1.8.4 | 5.3 | 9.0% | 12 |
| sheldor.melee.nano.TestMelee 0.1 | 5.4 | 9.0% | 2 |
| techdude.kombat.FlamingKombat 1.5 | 6.0 | 8.7% | 0 |
| throxbot.ThroxBot 0.1 | 6.9 | 7.7% | 4 |
| joe.ADinosaur 1.0 | 7.9 | 7.2% | 0 |
| caimano.Furia_Ceca 0.22 | 8.3 | 6.7% | 3 |
| cs.Grudge 1.0 | 9.3 | 5.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.8 | 96.8 | 31 / 35 | 6488 |
| 2 | 1 | 70.4 | 87.0 | 29 / 35 | 5784 |
| 3 | 1 | 71.6 | 93.7 | 29 / 35 | 5872 |
| 4 | 1 | 72.7 | 96.8 | 32 / 35 | 6176 |
| 5 | 2 | 61.4 | 56.2 | 17 / 35 | 5066 |
| 6 | 1 | 73.1 | 97.1 | 32 / 35 | 6455 |
| 7 | 1 | 71.9 | 93.7 | 27 / 35 | 6216 |
| 8 | 1 | 72.7 | 97.5 | 32 / 35 | 6233 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| mk.Alpha 0.2.1 | 159 | 96% |
| EH.Eagle 1.0.6 | 38 | 100% |
| throxbot.ThroxBot 0.1 | 13 | 92% |
| sheldor.melee.nano.TestMelee 0.1 | 8 | 100% |
| wee.Gem 1.8.4 | 7 | 100% |
| caimano.Furia_Ceca 0.22 | 6 | 83% |
| joe.ADinosaur 1.0 | 4 | 100% |
| techdude.kombat.FlamingKombat 1.5 | 2 | 100% |

Hadur died in 52 of 280 rounds, at a mean tick of 509. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| mk.Alpha 0.2.1 | 15 | 29% | 130 |
| EH.Eagle 1.0.6 | 8 | 15% | 63 |
| cs.Grudge 1.0 | 8 | 15% | 8 |
| throxbot.ThroxBot 0.1 | 5 | 10% | 19 |
| caimano.Furia_Ceca 0.22 | 5 | 10% | 9 |
| joe.ADinosaur 1.0 | 4 | 8% | 8 |
| wee.Gem 1.8.4 | 3 | 6% | 13 |
| sheldor.melee.nano.TestMelee 0.1 | 2 | 4% | 11 |
| techdude.kombat.FlamingKombat 1.5 | 1 | 2% | 18 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 264 rounds): 159622 melee ticks, 51567 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 65 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 65 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 50286 sent, 44246 reached their opponent, 10328 virtual hits (23.3% of those reached).

## Melee bench: F28

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 260 over 8 battles (32.5 per battle, most in one battle 35). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.2 | 92.0 | 206 / 280 | 1.72 | 20.2% | 40865 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 20.2% | 206 |
| kid.test.NightFox .2 | 2.0 | 14.7% | 20 |
| uji.Antique 1.0 | 3.4 | 11.0% | 29 |
| pfvicm.Sobieski 7.2.3b | 3.8 | 10.9% | 9 |
| qohnil.blot.BlotBot 3.61 | 5.0 | 10.0% | 6 |
| amk.ChumbaWumba 0.3 | 6.4 | 8.1% | 3 |
| ahr.ice.Ice 1.0.2 | 6.6 | 7.7% | 2 |
| matt.advanced.Katana 1.0 | 8.8 | 5.9% | 3 |
| stelo.Lifestealer 1.0 | 8.9 | 5.8% | 0 |
| stelo.PianistNano 1.2 | 9.3 | 5.6% | 2 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.5 | 93.7 | 27 / 35 | 4948 |
| 2 | 1 | 70.2 | 91.7 | 25 / 35 | 5317 |
| 3 | 1 | 69.2 | 88.3 | 25 / 35 | 4933 |
| 4 | 1 | 70.2 | 92.4 | 28 / 35 | 4967 |
| 5 | 1 | 70.3 | 91.7 | 23 / 35 | 5454 |
| 6 | 1 | 71.1 | 95.9 | 28 / 35 | 5268 |
| 7 | 1 | 68.3 | 87.9 | 20 / 35 | 4640 |
| 8 | 1 | 71.5 | 94.6 | 30 / 35 | 5338 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kid.test.NightFox .2 | 123 | 93% |
| uji.Antique 1.0 | 50 | 84% |
| qohnil.blot.BlotBot 3.61 | 18 | 89% |
| pfvicm.Sobieski 7.2.3b | 17 | 76% |
| amk.ChumbaWumba 0.3 | 12 | 92% |
| ahr.ice.Ice 1.0.2 | 5 | 100% |
| matt.advanced.Katana 1.0 | 4 | 100% |
| stelo.PianistNano 1.2 | 1 | 0% |
| stelo.Lifestealer 1.0 | 1 | 100% |

Hadur died in 74 of 280 rounds, at a mean tick of 693. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pfvicm.Sobieski 7.2.3b | 20 | 27% | 45 |
| kid.test.NightFox .2 | 17 | 23% | 61 |
| uji.Antique 1.0 | 16 | 22% | 71 |
| qohnil.blot.BlotBot 3.61 | 6 | 8% | 33 |
| amk.ChumbaWumba 0.3 | 6 | 8% | 25 |
| ahr.ice.Ice 1.0.2 | 4 | 5% | 19 |
| matt.advanced.Katana 1.0 | 2 | 3% | 16 |
| stelo.PianistNano 1.2 | 2 | 3% | 6 |
| stelo.Lifestealer 1.0 | 1 | 1% | 3 |

Posture (Hadur's M records, 267 rounds): 167086 melee ticks, 52897 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 91 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 91 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 54634 sent, 48492 reached their opponent, 7896 virtual hits (16.3% of those reached).

## Melee bench: F29

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 227 over 8 battles (28.4 per battle, most in one battle 35). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.7 | 90.6 | 183 / 280 | 1.85 | 20.9% | 47343 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 20.9% | 183 |
| zyx.mega.YersiniaPestis 3.1 | 2.3 | 15.2% | 49 |
| deewiant.Anomaly 0.2 | 2.8 | 14.8% | 34 |
| myl.micro.Troodon 1.10 | 4.0 | 11.6% | 6 |
| jok.PheonixM 0.1.2 | 5.0 | 10.3% | 7 |
| ph.melee.ArcherME 0.3 | 6.0 | 8.0% | 0 |
| fullsail.TimbotNoPrediction 1.0 | 7.4 | 5.7% | 0 |
| DBall.Anarchy 0.1 | 7.8 | 5.3% | 2 |
| ap.Frederick 1.1 | 9.3 | 4.3% | 0 |
| jangs.ns51 1.0 | 9.6 | 4.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.8 | 92.1 | 21 / 35 | 5793 |
| 2 | 1 | 72.3 | 91.4 | 25 / 35 | 5819 |
| 3 | 1 | 72.1 | 91.1 | 24 / 35 | 6192 |
| 4 | 1 | 71.7 | 91.1 | 24 / 35 | 5846 |
| 5 | 1 | 72.3 | 91.4 | 23 / 35 | 6388 |
| 6 | 1 | 72.4 | 93.7 | 26 / 35 | 5875 |
| 7 | 1 | 70.0 | 85.1 | 19 / 35 | 5662 |
| 8 | 1 | 70.9 | 88.6 | 21 / 35 | 5768 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| deewiant.Anomaly 0.2 | 97 | 84% |
| zyx.mega.YersiniaPestis 3.1 | 76 | 76% |
| jok.PheonixM 0.1.2 | 21 | 95% |
| myl.micro.Troodon 1.10 | 20 | 95% |
| DBall.Anarchy 0.1 | 3 | 100% |
| ph.melee.ArcherME 0.3 | 1 | 100% |
| ap.Frederick 1.1 | 1 | 100% |

Hadur died in 98 of 280 rounds, at a mean tick of 913. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| deewiant.Anomaly 0.2 | 37 | 38% | 104 |
| zyx.mega.YersiniaPestis 3.1 | 32 | 33% | 96 |
| myl.micro.Troodon 1.10 | 16 | 16% | 34 |
| jok.PheonixM 0.1.2 | 8 | 8% | 28 |
| ph.melee.ArcherME 0.3 | 4 | 4% | 10 |
| DBall.Anarchy 0.1 | 1 | 1% | 6 |
| fullsail.TimbotNoPrediction 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 265 rounds): 208615 melee ticks, 93157 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 32 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 32 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 64963 sent, 59042 reached their opponent, 9603 virtual hits (16.3% of those reached).

## Melee bench: F30

hadur117.Hadur 3.27.1aa against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 214 over 8 battles (26.8 per battle, most in one battle 33). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.2 | 85.9 | 143 / 280 | 2.13 | 20.9% | 42862 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 20.9% | 143 |
| darkcanuck.B26354 1.06 | 2.4 | 15.7% | 52 |
| oog.melee.Capulet 1.2 | 3.1 | 14.4% | 42 |
| stelo.PastFuture 2.3.2 | 3.5 | 14.0% | 23 |
| intruder.PrairieWolf 2.61 | 5.3 | 9.6% | 13 |
| tripphippy.Alice 1.1 | 6.1 | 8.7% | 2 |
| ntc.Opposite 1.5 | 7.3 | 7.3% | 0 |
| fowl3628800.LightningBolt 2.6.0 | 7.4 | 6.9% | 5 |
| GarmBox.Anger 1.0 | 9.0 | 2.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.8 | 91.1 | 20 / 35 | 5679 |
| 2 | 1 | 69.5 | 86.4 | 14 / 35 | 5704 |
| 3 | 1 | 69.3 | 88.6 | 15 / 35 | 5192 |
| 4 | 1 | 69.2 | 84.6 | 17 / 35 | 5400 |
| 5 | 1 | 68.7 | 84.3 | 19 / 35 | 5185 |
| 6 | 1 | 69.8 | 86.4 | 21 / 35 | 5673 |
| 7 | 1 | 68.1 | 83.2 | 20 / 35 | 4873 |
| 8 | 1 | 68.4 | 82.5 | 17 / 35 | 5156 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| darkcanuck.B26354 1.06 | 88 | 70% |
| oog.melee.Capulet 1.2 | 53 | 70% |
| stelo.PastFuture 2.3.2 | 30 | 67% |
| intruder.PrairieWolf 2.61 | 15 | 87% |
| tripphippy.Alice 1.1 | 9 | 100% |
| fowl3628800.LightningBolt 2.6.0 | 3 | 67% |

Hadur died in 138 of 280 rounds, at a mean tick of 959. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| darkcanuck.B26354 1.06 | 47 | 34% | 102 |
| oog.melee.Capulet 1.2 | 32 | 23% | 73 |
| stelo.PastFuture 2.3.2 | 25 | 18% | 51 |
| tripphippy.Alice 1.1 | 10 | 7% | 15 |
| intruder.PrairieWolf 2.61 | 9 | 7% | 18 |
| fowl3628800.LightningBolt 2.6.0 | 7 | 5% | 12 |
| ntc.Opposite 1.5 | 7 | 5% | 7 |
| GarmBox.Anger 1.0 | 1 | 1% | 2 |

Posture (Hadur's M records, 266 rounds): 210770 melee ticks, 74259 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 39 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 39 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 58267 sent, 52548 reached their opponent, 9547 virtual hits (18.2% of those reached).

## Melee bench: F31

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 244 over 8 battles (30.5 per battle, most in one battle 38). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.9 | 84.2 | 125 / 280 | 2.42 | 18.0% | 38287 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.3 | 18.0% | 125 |
| abc.Shadow 3.84i | 1.8 | 17.2% | 97 |
| gh.mini.Griezel 0.2 | 3.3 | 12.5% | 37 |
| d414.nano.Quantum 1.0.0 | 4.0 | 11.7% | 9 |
| spinnercat.micro.Tyger 0.1 | 4.8 | 10.7% | 7 |
| gh.nano.Grofvuil 0.2 | 6.1 | 8.4% | 0 |
| timmit.nano.TimDog 0.33 | 7.4 | 6.5% | 4 |
| fm.mammillarias 1.3 | 8.4 | 5.4% | 0 |
| Gecko.ultimateGeckoBot 1.0 | 8.4 | 5.3% | 1 |
| tlp.ThreeLeggedPig 1 | 9.8 | 4.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.5 | 86.0 | 17 / 35 | 4755 |
| 2 | 1 | 68.7 | 84.4 | 19 / 35 | 5184 |
| 3 | 1 | 66.9 | 82.9 | 11 / 35 | 4627 |
| 4 | 1 | 69.5 | 91.1 | 20 / 35 | 4716 |
| 5 | 1 | 67.6 | 84.1 | 16 / 35 | 4663 |
| 6 | 2 | 65.7 | 77.8 | 12 / 35 | 4485 |
| 7 | 2 | 67.4 | 82.9 | 14 / 35 | 4625 |
| 8 | 1 | 68.7 | 84.8 | 16 / 35 | 5232 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| abc.Shadow 3.84i | 100 | 68% |
| gh.mini.Griezel 0.2 | 33 | 61% |
| d414.nano.Quantum 1.0.0 | 23 | 87% |
| spinnercat.micro.Tyger 0.1 | 14 | 79% |
| gh.nano.Grofvuil 0.2 | 5 | 100% |
| timmit.nano.TimDog 0.33 | 1 | 100% |

Hadur died in 155 of 280 rounds, at a mean tick of 831. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| abc.Shadow 3.84i | 60 | 39% | 122 |
| gh.mini.Griezel 0.2 | 38 | 25% | 69 |
| d414.nano.Quantum 1.0.0 | 20 | 13% | 36 |
| spinnercat.micro.Tyger 0.1 | 14 | 9% | 19 |
| gh.nano.Grofvuil 0.2 | 8 | 5% | 16 |
| timmit.nano.TimDog 0.33 | 7 | 5% | 8 |
| Gecko.ultimateGeckoBot 1.0 | 5 | 3% | 5 |
| fm.mammillarias 1.3 | 2 | 1% | 2 |
| tlp.ThreeLeggedPig 1 | 1 | 1% | 2 |

Posture (Hadur's M records, 267 rounds): 198253 melee ticks, 54482 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 46 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 46 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 60411 sent, 54120 reached their opponent, 9242 virtual hits (17.1% of those reached).

## Melee bench: F32

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 311 over 8 battles (38.9 per battle, most in one battle 46). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.6 | 92.9 | 207 / 280 | 1.64 | 20.6% | 45641 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 20.6% | 207 |
| kawigi.sbf.FloodHT 0.9.2 | 2.0 | 14.0% | 38 |
| apc.botM 3.0 | 3.3 | 12.0% | 15 |
| lxx.ConceptA 0.8 | 4.0 | 10.4% | 5 |
| vjik.UnViolation 1.1 | 5.0 | 9.2% | 7 |
| bayen.UbaMicro 1.4 | 6.0 | 8.3% | 2 |
| panzer.Panzer 0.2 | 7.0 | 7.3% | 1 |
| conscience.Electron 1.3g | 8.0 | 6.9% | 1 |
| yk.JahMicro 1.0 | 9.1 | 6.4% | 2 |
| donjezza.Jezza 1.0 | 9.6 | 4.8% | 2 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.4 | 88.3 | 25 / 35 | 5455 |
| 2 | 1 | 70.2 | 94.3 | 26 / 35 | 5326 |
| 3 | 1 | 70.4 | 93.7 | 27 / 35 | 5515 |
| 4 | 1 | 69.6 | 91.4 | 23 / 35 | 5225 |
| 5 | 1 | 70.7 | 92.7 | 25 / 35 | 6028 |
| 6 | 1 | 70.9 | 90.8 | 24 / 35 | 6217 |
| 7 | 1 | 70.8 | 93.3 | 26 / 35 | 5724 |
| 8 | 1 | 72.6 | 98.4 | 31 / 35 | 6151 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kawigi.sbf.FloodHT 0.9.2 | 120 | 80% |
| apc.botM 3.0 | 42 | 90% |
| lxx.ConceptA 0.8 | 29 | 83% |
| vjik.UnViolation 1.1 | 17 | 76% |
| bayen.UbaMicro 1.4 | 13 | 85% |
| yk.JahMicro 1.0 | 11 | 100% |
| donjezza.Jezza 1.0 | 7 | 86% |
| panzer.Panzer 0.2 | 5 | 100% |
| conscience.Electron 1.3g | 3 | 100% |

Hadur died in 74 of 280 rounds, at a mean tick of 716. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kawigi.sbf.FloodHT 0.9.2 | 26 | 35% | 113 |
| lxx.ConceptA 0.8 | 13 | 18% | 30 |
| apc.botM 3.0 | 9 | 12% | 51 |
| vjik.UnViolation 1.1 | 7 | 9% | 31 |
| panzer.Panzer 0.2 | 7 | 9% | 8 |
| bayen.UbaMicro 1.4 | 6 | 8% | 18 |
| yk.JahMicro 1.0 | 2 | 3% | 12 |
| conscience.Electron 1.3g | 2 | 3% | 10 |
| donjezza.Jezza 1.0 | 2 | 3% | 5 |

Posture (Hadur's M records, 266 rounds): 159124 melee ticks, 72061 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 47 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 47 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 51888 sent, 45591 reached their opponent, 8919 virtual hits (19.6% of those reached).

## Melee bench: F33

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 305 over 8 battles (38.1 per battle, most in one battle 45). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.0 | 92.9 | 195 / 280 | 1.64 | 21.2% | 47978 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 21.2% | 195 |
| maribo.Quester 0.3 | 2.0 | 15.7% | 39 |
| sheldor.melee.nano.NaturalScience 1.2.1 | 3.0 | 12.9% | 23 |
| gre.svman4.Leonidas 1.3.2 | 4.4 | 10.3% | 7 |
| labg.Cataclysm 2.05 | 4.9 | 10.4% | 12 |
| baal.nano.N 1.42 | 6.0 | 8.6% | 0 |
| kinsen.melee.Angsaichmophobia 1.8c | 6.8 | 7.9% | 4 |
| zyx.micro.Ant 1.1 | 8.3 | 5.2% | 0 |
| sanja.First 0.1 | 8.9 | 4.6% | 0 |
| com.blogspot.malinkody.DestrobotMalin 1.0 | 9.9 | 3.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.8 | 88.9 | 21 / 35 | 5939 |
| 2 | 1 | 73.6 | 96.8 | 30 / 35 | 6487 |
| 3 | 1 | 72.4 | 93.3 | 24 / 35 | 6189 |
| 4 | 1 | 73.3 | 96.5 | 28 / 35 | 6004 |
| 5 | 1 | 72.9 | 95.9 | 26 / 35 | 6318 |
| 6 | 1 | 71.2 | 90.8 | 21 / 35 | 5873 |
| 7 | 1 | 69.3 | 85.1 | 18 / 35 | 5198 |
| 8 | 1 | 72.4 | 95.6 | 27 / 35 | 5970 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| maribo.Quester 0.3 | 96 | 85% |
| sheldor.melee.nano.NaturalScience 1.2.1 | 57 | 77% |
| gre.svman4.Leonidas 1.3.2 | 35 | 91% |
| labg.Cataclysm 2.05 | 27 | 85% |
| kinsen.melee.Angsaichmophobia 1.8c | 7 | 71% |
| baal.nano.N 1.42 | 5 | 100% |
| sanja.First 0.1 | 3 | 100% |
| zyx.micro.Ant 1.1 | 1 | 100% |

Hadur died in 85 of 280 rounds, at a mean tick of 1042. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| maribo.Quester 0.3 | 32 | 38% | 116 |
| sheldor.melee.nano.NaturalScience 1.2.1 | 20 | 24% | 65 |
| gre.svman4.Leonidas 1.3.2 | 11 | 13% | 30 |
| kinsen.melee.Angsaichmophobia 1.8c | 11 | 13% | 15 |
| labg.Cataclysm 2.05 | 7 | 8% | 35 |
| baal.nano.N 1.42 | 2 | 2% | 11 |
| sanja.First 0.1 | 1 | 1% | 5 |
| zyx.micro.Ant 1.1 | 1 | 1% | 2 |

Posture (Hadur's M records, 264 rounds): 220248 melee ticks, 73774 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 65 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 65 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 66887 sent, 60830 reached their opponent, 9400 virtual hits (15.5% of those reached).

## Melee bench: F34

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 237 over 8 battles (29.6 per battle, most in one battle 34). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.9 | 91.6 | 186 / 280 | 1.76 | 20.7% | 50813 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 20.7% | 186 |
| kid.Gladiator .7.2 | 2.5 | 15.6% | 45 |
| stelo.Spread 0.9 | 2.5 | 15.3% | 39 |
| jcs.Seth 1.8 | 4.3 | 11.0% | 9 |
| tcf.Reach 3 | 4.8 | 10.6% | 4 |
| cli.Dancer 1.1 | 6.0 | 9.1% | 1 |
| ratosh.Wesco 1.4 | 7.0 | 7.5% | 2 |
| amk.Punbot.Punbot 0.01 | 8.0 | 4.6% | 0 |
| sample.VelociRobot 1.0 | 9.3 | 3.1% | 0 |
| sample.RamFire 1.0 | 9.8 | 2.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.3 | 95.2 | 28 / 35 | 6984 |
| 2 | 1 | 73.6 | 96.2 | 28 / 35 | 6738 |
| 3 | 1 | 72.5 | 94.6 | 24 / 35 | 6355 |
| 4 | 1 | 69.9 | 86.0 | 17 / 35 | 5899 |
| 5 | 1 | 70.7 | 90.5 | 21 / 35 | 6025 |
| 6 | 1 | 72.1 | 91.4 | 23 / 35 | 6548 |
| 7 | 1 | 71.6 | 91.7 | 21 / 35 | 6018 |
| 8 | 1 | 71.2 | 87.0 | 24 / 35 | 6246 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kid.Gladiator .7.2 | 111 | 79% |
| stelo.Spread 0.9 | 76 | 79% |
| jcs.Seth 1.8 | 32 | 91% |
| tcf.Reach 3 | 7 | 86% |
| ratosh.Wesco 1.4 | 2 | 50% |
| cli.Dancer 1.1 | 1 | 100% |
| amk.Punbot.Punbot 0.01 | 1 | 100% |

Hadur died in 99 of 280 rounds, at a mean tick of 1064. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kid.Gladiator .7.2 | 37 | 37% | 104 |
| stelo.Spread 0.9 | 31 | 31% | 86 |
| jcs.Seth 1.8 | 11 | 11% | 45 |
| ratosh.Wesco 1.4 | 5 | 5% | 11 |
| tcf.Reach 3 | 4 | 4% | 19 |
| cli.Dancer 1.1 | 3 | 3% | 12 |
| sample.VelociRobot 1.0 | 2 | 2% | 2 |
| sample.RamFire 1.0 | 1 | 1% | 1 |
5 death(s) with no robot to name.

Posture (Hadur's M records, 267 rounds): 207163 melee ticks, 128579 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 41 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 41 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 61998 sent, 55939 reached their opponent, 9503 virtual hits (17.0% of those reached).

## Melee bench: F35

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 225 over 8 battles (28.1 per battle, most in one battle 31). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.6 | 87.7 | 115 / 280 | 2.10 | 18.4% | 39281 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.4 | 18.4% | 115 |
| cz.libors.Ogi v1 | 1.6 | 18.2% | 130 |
| dmh.robocode.robot.BlackDeath 9.2 | 3.8 | 12.1% | 10 |
| gh.mini.Gruwel 0.9 | 3.9 | 12.3% | 21 |
| rz.HawkOnFire 0.1 | 4.4 | 11.7% | 4 |
| wit.Chuliath 1.0 | 6.1 | 6.5% | 0 |
| amk.ShizzleStiX.ShizzleStiX 0.6 | 7.4 | 5.9% | 0 |
| myl.nano.KomoriNinja 1.1 | 8.0 | 5.4% | 0 |
| stelo.MyAgileRobot 0.2 | 9.3 | 4.7% | 1 |
| dans.Cinnamon 1.2 | 9.3 | 4.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.3 | 87.6 | 13 / 35 | 5096 |
| 2 | 2 | 67.1 | 84.1 | 11 / 35 | 4491 |
| 3 | 1 | 68.7 | 87.6 | 16 / 35 | 4852 |
| 4 | 1 | 69.7 | 91.1 | 16 / 35 | 5050 |
| 5 | 1 | 69.2 | 89.5 | 17 / 35 | 4793 |
| 6 | 1 | 69.4 | 88.3 | 16 / 35 | 5059 |
| 7 | 2 | 68.0 | 87.6 | 11 / 35 | 4817 |
| 8 | 2 | 68.8 | 86.0 | 15 / 35 | 5123 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| cz.libors.Ogi v1 | 139 | 46% |
| gh.mini.Gruwel 0.9 | 32 | 75% |
| rz.HawkOnFire 0.1 | 17 | 88% |
| dmh.robocode.robot.BlackDeath 9.2 | 15 | 67% |
| wit.Chuliath 1.0 | 1 | 100% |
| amk.ShizzleStiX.ShizzleStiX 0.6 | 1 | 100% |

Hadur died in 166 of 280 rounds, at a mean tick of 1088. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| cz.libors.Ogi v1 | 98 | 59% | 164 |
| dmh.robocode.robot.BlackDeath 9.2 | 26 | 16% | 37 |
| gh.mini.Gruwel 0.9 | 25 | 15% | 50 |
| rz.HawkOnFire 0.1 | 13 | 8% | 22 |
| amk.ShizzleStiX.ShizzleStiX 0.6 | 2 | 1% | 2 |
| stelo.MyAgileRobot 0.2 | 1 | 1% | 1 |
| wit.Chuliath 1.0 | 0 | 0% | 4 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 265 rounds): 191624 melee ticks, 138494 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 32 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 32 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 55571 sent, 49426 reached their opponent, 8017 virtual hits (16.2% of those reached).

## Melee bench: F36

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 332 over 8 battles (41.5 per battle, most in one battle 46). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.0 | 95.7 | 239 / 280 | 1.39 | 23.2% | 57709 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 23.2% | 239 |
| bzdp.Pansy 2.1 | 2.4 | 12.1% | 11 |
| alpha.RainingFire 1.0 | 3.1 | 11.8% | 11 |
| bvh.micro.Freya 0.3 | 4.6 | 10.6% | 5 |
| mz.Cork 0.1 | 4.9 | 10.5% | 7 |
| m3thos.Eva02 0.7.1 | 5.5 | 10.1% | 5 |
| bvh.mini.Fenrir 0.39 | 6.5 | 9.3% | 2 |
| dl.BetterWalls 1.0 | 8.0 | 5.4% | 0 |
| squidM.TentalceMeleeNano 1.1 | 9.4 | 3.6% | 0 |
| sample.MyFirstRobot 1.0 | 9.6 | 3.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.6 | 96.8 | 30 / 35 | 7779 |
| 2 | 1 | 72.9 | 92.7 | 26 / 35 | 6836 |
| 3 | 1 | 74.7 | 97.8 | 32 / 35 | 7535 |
| 4 | 1 | 74.6 | 98.4 | 32 / 35 | 7340 |
| 5 | 1 | 74.1 | 96.5 | 31 / 35 | 7199 |
| 6 | 1 | 73.5 | 94.6 | 28 / 35 | 6906 |
| 7 | 1 | 73.6 | 93.0 | 29 / 35 | 7113 |
| 8 | 1 | 73.9 | 95.9 | 31 / 35 | 7001 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| bvh.micro.Freya 0.3 | 58 | 95% |
| bzdp.Pansy 2.1 | 54 | 100% |
| alpha.RainingFire 1.0 | 47 | 91% |
| mz.Cork 0.1 | 39 | 100% |
| m3thos.Eva02 0.7.1 | 30 | 97% |
| bvh.mini.Fenrir 0.39 | 17 | 100% |
| dl.BetterWalls 1.0 | 2 | 100% |

Hadur died in 41 of 280 rounds, at a mean tick of 797. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| bvh.micro.Freya 0.3 | 9 | 22% | 45 |
| alpha.RainingFire 1.0 | 8 | 20% | 54 |
| m3thos.Eva02 0.7.1 | 8 | 20% | 44 |
| bvh.mini.Fenrir 0.39 | 7 | 17% | 23 |
| bzdp.Pansy 2.1 | 5 | 12% | 56 |
| mz.Cork 0.1 | 4 | 10% | 46 |
| dl.BetterWalls 1.0 | 0 | 0% | 9 |

Posture (Hadur's M records, 266 rounds): 188163 melee ticks, 53430 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 55 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 55 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 60392 sent, 54371 reached their opponent, 11953 virtual hits (22.0% of those reached).

## Melee bench: F37

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 376 over 8 battles (47.0 per battle, most in one battle 56). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.8 | 90.1 | 229 / 280 | 1.89 | 20.4% | 51420 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 20.4% | 229 |
| com.syncleus.robocode.Dreadnaught 0.1 | 2.4 | 10.8% | 9 |
| germ.TheMind .2 | 4.3 | 9.4% | 7 |
| EBBU.Sim2 1.02 | 4.6 | 9.4% | 3 |
| agrach.Dalek 1.0 | 5.1 | 9.0% | 9 |
| lmk.ACPFinal 0.1 | 6.3 | 8.8% | 3 |
| stelo.UntouchableNano 1.3 | 6.6 | 8.6% | 8 |
| mn.nano.perceptual.Impact 1.3.0 | 7.3 | 8.6% | 1 |
| mb.Beast 0.1 | 8.3 | 8.1% | 7 |
| skm.Ryubot 1.0 | 9.3 | 6.9% | 4 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.0 | 88.9 | 29 / 35 | 6555 |
| 2 | 1 | 69.1 | 88.3 | 29 / 35 | 6115 |
| 3 | 1 | 69.3 | 85.4 | 28 / 35 | 6649 |
| 4 | 1 | 71.7 | 97.5 | 32 / 35 | 6679 |
| 5 | 1 | 69.1 | 89.5 | 28 / 35 | 5912 |
| 6 | 1 | 68.2 | 86.3 | 25 / 35 | 6050 |
| 7 | 1 | 71.4 | 94.3 | 31 / 35 | 6927 |
| 8 | 1 | 69.8 | 90.5 | 27 / 35 | 6533 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| stelo.UntouchableNano 1.3 | 40 | 95% |
| EBBU.Sim2 1.02 | 35 | 97% |
| com.syncleus.robocode.Dreadnaught 0.1 | 34 | 94% |
| germ.TheMind .2 | 30 | 100% |
| agrach.Dalek 1.0 | 30 | 97% |
| lmk.ACPFinal 0.1 | 28 | 100% |
| mb.Beast 0.1 | 22 | 91% |
| skm.Ryubot 1.0 | 13 | 100% |
| mn.nano.perceptual.Impact 1.3.0 | 4 | 100% |

Hadur died in 51 of 280 rounds, at a mean tick of 372. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| mn.nano.perceptual.Impact 1.3.0 | 15 | 29% | 30 |
| com.syncleus.robocode.Dreadnaught 0.1 | 9 | 18% | 55 |
| stelo.UntouchableNano 1.3 | 8 | 16% | 32 |
| lmk.ACPFinal 0.1 | 5 | 10% | 33 |
| EBBU.Sim2 1.02 | 5 | 10% | 32 |
| mb.Beast 0.1 | 3 | 6% | 30 |
| germ.TheMind .2 | 3 | 6% | 26 |
| agrach.Dalek 1.0 | 2 | 4% | 31 |
| skm.Ryubot 1.0 | 1 | 2% | 6 |

Posture (Hadur's M records, 265 rounds): 120081 melee ticks, 27479 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 107 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 96 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 39462 sent, 33494 reached their opponent, 10060 virtual hits (30.0% of those reached).

## Melee bench: F38

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 256 over 8 battles (32.0 per battle, most in one battle 44). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.2 | 94.2 | 218 / 280 | 1.52 | 21.5% | 50274 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 21.5% | 218 |
| justin.Mallais 14.0 | 2.0 | 14.8% | 35 |
| bvh.mini.Freya 0.55 | 3.0 | 12.4% | 5 |
| bts.mega.Gnarly 1.4 | 4.5 | 10.9% | 14 |
| cs.Wren 1.0 | 5.0 | 9.9% | 1 |
| kdf.KoulDestroyer 1.0 | 5.5 | 9.7% | 6 |
| kawigi.spare.SpareParts 0.7.6nosnd | 7.5 | 6.6% | 1 |
| davidalves.net.DuelistNanoMelee 1.01 | 7.5 | 6.3% | 0 |
| matt.UnderDark3 2.4.34 | 9.4 | 4.1% | 0 |
| bzdp.BoxCar 2.0 | 9.6 | 3.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.0 | 93.7 | 27 / 35 | 6028 |
| 2 | 1 | 71.7 | 92.4 | 26 / 35 | 6243 |
| 3 | 1 | 72.1 | 95.2 | 27 / 35 | 6148 |
| 4 | 1 | 73.2 | 97.8 | 30 / 35 | 6437 |
| 5 | 1 | 71.8 | 93.7 | 26 / 35 | 6383 |
| 6 | 1 | 73.2 | 96.5 | 30 / 35 | 6387 |
| 7 | 1 | 73.3 | 98.1 | 31 / 35 | 6572 |
| 8 | 1 | 70.2 | 86.3 | 21 / 35 | 6076 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| justin.Mallais 14.0 | 123 | 89% |
| bts.mega.Gnarly 1.4 | 47 | 83% |
| bvh.mini.Freya 0.55 | 42 | 90% |
| kdf.KoulDestroyer 1.0 | 17 | 82% |
| cs.Wren 1.0 | 10 | 100% |
| kawigi.spare.SpareParts 0.7.6nosnd | 7 | 86% |
| davidalves.net.DuelistNanoMelee 1.01 | 1 | 100% |
| matt.UnderDark3 2.4.34 | 1 | 100% |

Hadur died in 64 of 280 rounds, at a mean tick of 787. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| justin.Mallais 14.0 | 21 | 33% | 116 |
| bts.mega.Gnarly 1.4 | 10 | 16% | 59 |
| bvh.mini.Freya 0.55 | 9 | 14% | 41 |
| kdf.KoulDestroyer 1.0 | 8 | 13% | 17 |
| kawigi.spare.SpareParts 0.7.6nosnd | 7 | 11% | 15 |
| cs.Wren 1.0 | 6 | 9% | 18 |
| davidalves.net.DuelistNanoMelee 1.01 | 1 | 2% | 5 |
| bzdp.BoxCar 2.0 | 1 | 2% | 4 |
| matt.UnderDark3 2.4.34 | 1 | 2% | 3 |

Posture (Hadur's M records, 264 rounds): 173828 melee ticks, 65516 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 32 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 32 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 54762 sent, 48254 reached their opponent, 10508 virtual hits (21.8% of those reached).

## Melee bench: F39

hadur117.Hadur 3.27.1aa against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 239 over 8 battles (29.9 per battle, most in one battle 36). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.8 | 94.7 | 218 / 280 | 1.42 | 24.4% | 53660 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 24.4% | 218 |
| bvh.fry.Freya 0.82 | 2.1 | 15.6% | 12 |
| az.Ololobot 0.2.4 | 2.9 | 14.0% | 45 |
| winamp32.micro.MicroMacro 1.0 | 4.4 | 9.9% | 2 |
| gimp.GimpBot 0.1 | 5.5 | 8.6% | 1 |
| apollokidd.ApolloKidd 0.9 | 5.6 | 8.1% | 1 |
| stelo.SoRobotNanoMelee 1.2 | 6.9 | 7.6% | 1 |
| whitesquare.robots.SkynetAdvanced 1.1 | 7.9 | 6.3% | 0 |
| dcs.Eater_of_Worlds 1.1.3-A | 8.8 | 5.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.7 | 97.1 | 30 / 35 | 6939 |
| 2 | 1 | 74.0 | 98.9 | 32 / 35 | 6887 |
| 3 | 1 | 73.0 | 95.0 | 27 / 35 | 7041 |
| 4 | 1 | 71.1 | 90.0 | 24 / 35 | 6349 |
| 5 | 1 | 72.7 | 94.3 | 26 / 35 | 6852 |
| 6 | 1 | 73.2 | 96.4 | 29 / 35 | 6623 |
| 7 | 1 | 71.8 | 91.4 | 25 / 35 | 6356 |
| 8 | 1 | 72.6 | 94.6 | 25 / 35 | 6613 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| bvh.fry.Freya 0.82 | 114 | 94% |
| az.Ololobot 0.2.4 | 111 | 75% |
| winamp32.micro.MicroMacro 1.0 | 16 | 100% |
| gimp.GimpBot 0.1 | 6 | 83% |
| stelo.SoRobotNanoMelee 1.2 | 3 | 100% |
| whitesquare.robots.SkynetAdvanced 1.1 | 2 | 100% |
| apollokidd.ApolloKidd 0.9 | 2 | 100% |

Hadur died in 63 of 280 rounds, at a mean tick of 1138. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| az.Ololobot 0.2.4 | 34 | 54% | 130 |
| bvh.fry.Freya 0.82 | 18 | 29% | 82 |
| apollokidd.ApolloKidd 0.9 | 4 | 6% | 9 |
| winamp32.micro.MicroMacro 1.0 | 3 | 5% | 23 |
| gimp.GimpBot 0.1 | 2 | 3% | 22 |
| stelo.SoRobotNanoMelee 1.2 | 1 | 2% | 7 |
| dcs.Eater_of_Worlds 1.1.3-A | 1 | 2% | 3 |
| whitesquare.robots.SkynetAdvanced 1.1 | 0 | 0% | 4 |

Posture (Hadur's M records, 263 rounds): 193543 melee ticks, 107668 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 54 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (263 rounds): longest scan gap while four or more were alive 54 ticks (263 rounds over 8); rounds whose longest gap at any count was over 8: 263; robots dropped as dead without a death event: 0.

Targeting waves (263 rounds): 55136 sent, 49718 reached their opponent, 10062 virtual hits (20.2% of those reached).

## Melee bench: F40

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 289 over 8 battles (36.1 per battle, most in one battle 43). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.9 | 94.1 | 217 / 280 | 1.53 | 22.0% | 51265 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 22.0% | 217 |
| kawigi.mini.Coriantumr 1.1 | 2.0 | 14.6% | 26 |
| kano.gamma.KanoGamma 1.8 | 3.5 | 11.9% | 13 |
| mz.AntiGrav 1.0 | 4.4 | 10.6% | 3 |
| Polkwane.SmashMelee 1.0 | 4.4 | 10.4% | 14 |
| stelo.Randomness 1.0 | 6.3 | 9.0% | 5 |
| alpha.BlackIce 1.0 | 6.5 | 9.0% | 1 |
| amk.superstrike.SuperStrike 0.3 | 8.0 | 6.3% | 1 |
| testantiswapgun.AntiSwap 1.0 | 9.1 | 3.6% | 0 |
| sample.Corners 1.0 | 9.9 | 2.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.6 | 97.5 | 31 / 35 | 6377 |
| 2 | 1 | 72.7 | 93.7 | 26 / 35 | 6606 |
| 3 | 1 | 73.9 | 95.2 | 28 / 35 | 6806 |
| 4 | 1 | 73.3 | 96.2 | 30 / 35 | 6505 |
| 5 | 1 | 72.2 | 91.7 | 26 / 35 | 6107 |
| 6 | 1 | 72.3 | 93.7 | 26 / 35 | 6048 |
| 7 | 1 | 73.3 | 94.0 | 28 / 35 | 6686 |
| 8 | 1 | 71.7 | 90.8 | 22 / 35 | 6130 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kawigi.mini.Coriantumr 1.1 | 116 | 88% |
| kano.gamma.KanoGamma 1.8 | 50 | 80% |
| mz.AntiGrav 1.0 | 26 | 96% |
| stelo.Randomness 1.0 | 24 | 83% |
| Polkwane.SmashMelee 1.0 | 23 | 91% |
| alpha.BlackIce 1.0 | 8 | 100% |
| amk.superstrike.SuperStrike 0.3 | 1 | 100% |

Hadur died in 63 of 280 rounds, at a mean tick of 852. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kawigi.mini.Coriantumr 1.1 | 23 | 37% | 96 |
| kano.gamma.KanoGamma 1.8 | 10 | 16% | 59 |
| stelo.Randomness 1.0 | 8 | 13% | 33 |
| alpha.BlackIce 1.0 | 8 | 13% | 24 |
| Polkwane.SmashMelee 1.0 | 7 | 11% | 28 |
| amk.superstrike.SuperStrike 0.3 | 4 | 6% | 8 |
| mz.AntiGrav 1.0 | 3 | 5% | 27 |
| testantiswapgun.AntiSwap 1.0 | 0 | 0% | 3 |
| sample.Corners 1.0 | 0 | 0% | 2 |

Posture (Hadur's M records, 265 rounds): 192532 melee ticks, 62772 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 73 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 73 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 59646 sent, 53370 reached their opponent, 11055 virtual hits (20.7% of those reached).

## Melee bench: F41

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 205 over 8 battles (25.6 per battle, most in one battle 32). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.8 | 90.9 | 178 / 280 | 1.82 | 20.1% | 43797 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 20.1% | 178 |
| eem.EvBotNG v12.8 | 2.0 | 15.8% | 71 |
| ary.Swarm 1.1 | 3.4 | 12.8% | 12 |
| lessonz.robocode.Oz 0.5.0 | 3.6 | 12.5% | 12 |
| simonton.nano.MeleeSeed 1.8 | 5.0 | 10.3% | 7 |
| shrub.Silver v048 | 6.0 | 8.7% | 0 |
| zyx.nano.Ant 1.1 | 7.0 | 7.2% | 0 |
| stelo.Mirror 1.1 | 8.3 | 5.5% | 0 |
| jsal.Jsalbot 1.0 | 8.8 | 5.0% | 0 |
| acogdev.alpha 0.2 | 10.0 | 2.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.1 | 91.1 | 23 / 35 | 5537 |
| 2 | 1 | 72.3 | 94.0 | 24 / 35 | 6183 |
| 3 | 1 | 70.4 | 90.5 | 21 / 35 | 5230 |
| 4 | 1 | 69.9 | 89.5 | 24 / 35 | 4932 |
| 5 | 1 | 71.5 | 93.7 | 23 / 35 | 5594 |
| 6 | 1 | 70.5 | 89.5 | 21 / 35 | 5287 |
| 7 | 1 | 70.0 | 88.3 | 19 / 35 | 5574 |
| 8 | 1 | 70.7 | 90.5 | 23 / 35 | 5460 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.EvBotNG v12.8 | 126 | 71% |
| ary.Swarm 1.1 | 36 | 89% |
| lessonz.robocode.Oz 0.5.0 | 33 | 94% |
| simonton.nano.MeleeSeed 1.8 | 15 | 93% |
| shrub.Silver v048 | 5 | 100% |
| stelo.Mirror 1.1 | 3 | 100% |
| jsal.Jsalbot 1.0 | 1 | 100% |
| zyx.nano.Ant 1.1 | 1 | 100% |

Hadur died in 102 of 280 rounds, at a mean tick of 987. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.EvBotNG v12.8 | 55 | 54% | 143 |
| ary.Swarm 1.1 | 17 | 17% | 48 |
| lessonz.robocode.Oz 0.5.0 | 16 | 16% | 39 |
| simonton.nano.MeleeSeed 1.8 | 10 | 10% | 28 |
| zyx.nano.Ant 1.1 | 2 | 2% | 5 |
| stelo.Mirror 1.1 | 1 | 1% | 6 |
| jsal.Jsalbot 1.0 | 1 | 1% | 4 |
| shrub.Silver v048 | 0 | 0% | 6 |

Posture (Hadur's M records, 265 rounds): 200676 melee ticks, 104451 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 79 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 79 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 61767 sent, 55444 reached their opponent, 8808 virtual hits (15.9% of those reached).

## Melee bench: F42

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 275 over 8 battles (34.4 per battle, most in one battle 39). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.3 | 96.5 | 252 / 280 | 1.31 | 23.5% | 62822 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 23.5% | 252 |
| wompi.Wallaby 5.1 | 2.0 | 14.5% | 18 |
| maribo.mini.MiniQuester 0.1 | 3.3 | 12.9% | 4 |
| ara.Shera 0.88 | 3.8 | 11.4% | 3 |
| amz.NanoClone 1.41 | 5.0 | 9.0% | 0 |
| dsw.StaticD 1.0 | 6.1 | 7.0% | 2 |
| maribo.IotaCT 1.1 | 7.3 | 6.2% | 0 |
| stelo.MirrorMicro 1.0 | 8.5 | 5.6% | 1 |
| mme.NikeEnhanced 2.0 | 8.6 | 5.3% | 0 |
| de.simpleworks.robocode.bots.swiBot 1.1 | 9.5 | 4.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.7 | 98.4 | 33 / 35 | 7868 |
| 2 | 1 | 74.1 | 95.9 | 32 / 35 | 7600 |
| 3 | 1 | 74.1 | 95.2 | 31 / 35 | 7756 |
| 4 | 1 | 73.5 | 95.6 | 29 / 35 | 7640 |
| 5 | 1 | 74.9 | 98.7 | 32 / 35 | 8100 |
| 6 | 1 | 73.6 | 96.2 | 32 / 35 | 7323 |
| 7 | 1 | 74.5 | 96.5 | 31 / 35 | 8215 |
| 8 | 1 | 74.8 | 95.9 | 32 / 35 | 8320 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| wompi.Wallaby 5.1 | 152 | 97% |
| maribo.mini.MiniQuester 0.1 | 77 | 100% |
| ara.Shera 0.88 | 17 | 88% |
| amz.NanoClone 1.41 | 6 | 100% |
| dsw.StaticD 1.0 | 4 | 100% |
| stelo.MirrorMicro 1.0 | 2 | 50% |
| maribo.IotaCT 1.1 | 1 | 100% |

Hadur died in 28 of 280 rounds, at a mean tick of 758. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| wompi.Wallaby 5.1 | 10 | 36% | 125 |
| ara.Shera 0.88 | 7 | 25% | 37 |
| maribo.mini.MiniQuester 0.1 | 6 | 21% | 83 |
| dsw.StaticD 1.0 | 2 | 7% | 11 |
| amz.NanoClone 1.41 | 1 | 4% | 11 |
| stelo.MirrorMicro 1.0 | 1 | 4% | 5 |
| de.simpleworks.robocode.bots.swiBot 1.1 | 1 | 4% | 4 |
| maribo.IotaCT 1.1 | 0 | 0% | 3 |
| mme.NikeEnhanced 2.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 264 rounds): 193885 melee ticks, 63293 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 32 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 32 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 59525 sent, 53594 reached their opponent, 12604 virtual hits (23.5% of those reached).

## Melee bench: F43

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 247 over 8 battles (30.9 per battle, most in one battle 44). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.4 | 85.2 | 97 / 280 | 2.33 | 18.3% | 42998 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| jk.melee.Neuromancer 7.12 | 1.3 | 19.6% | 151 |
| hadur117.Hadur 3.27.1aa | 1.8 | 18.3% | 97 |
| brainfade.melee.Dusk 0.44 | 3.1 | 12.6% | 27 |
| dummy.micro.Sparrow 2.5 | 4.3 | 11.2% | 5 |
| wcsv.melee.EngineerMelee 0.1 | 5.1 | 10.1% | 0 |
| Krabb.akim2.Akim2 1.1b | 5.8 | 9.7% | 1 |
| mz.NanoGod 2.02 | 7.1 | 7.5% | 1 |
| jab.DiamondStealer 5 | 7.6 | 7.0% | 0 |
| cvt.Firsty 1.0 | 9.0 | 3.5% | 0 |
| sample.SittingDuck 1.0 | 10.0 | 0.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.6 | 87.6 | 15 / 35 | 5818 |
| 2 | 2 | 69.7 | 84.8 | 12 / 35 | 5612 |
| 3 | 2 | 68.9 | 83.5 | 10 / 35 | 5528 |
| 4 | 2 | 69.4 | 87.0 | 12 / 35 | 5241 |
| 5 | 2 | 69.2 | 85.4 | 12 / 35 | 5087 |
| 6 | 2 | 69.6 | 85.4 | 12 / 35 | 5286 |
| 7 | 2 | 66.8 | 78.7 | 9 / 35 | 4741 |
| 8 | 1 | 70.6 | 89.2 | 15 / 35 | 5685 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| jk.melee.Neuromancer 7.12 | 117 | 40% |
| brainfade.melee.Dusk 0.44 | 38 | 66% |
| dummy.micro.Sparrow 2.5 | 15 | 93% |
| Krabb.akim2.Akim2 1.1b | 7 | 86% |
| wcsv.melee.EngineerMelee 0.1 | 3 | 100% |
| mz.NanoGod 2.02 | 2 | 50% |
| cvt.Firsty 1.0 | 1 | 100% |

Hadur died in 183 of 280 rounds, at a mean tick of 1647. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| jk.melee.Neuromancer 7.12 | 109 | 60% | 158 |
| brainfade.melee.Dusk 0.44 | 44 | 24% | 67 |
| dummy.micro.Sparrow 2.5 | 10 | 5% | 25 |
| mz.NanoGod 2.02 | 8 | 4% | 9 |
| wcsv.melee.EngineerMelee 0.1 | 6 | 3% | 8 |
| Krabb.akim2.Akim2 1.1b | 4 | 2% | 10 |
| jab.DiamondStealer 5 | 1 | 1% | 2 |
| cvt.Firsty 1.0 | 1 | 1% | 1 |

Posture (Hadur's M records, 268 rounds): 201451 melee ticks, 253608 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 32 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (268 rounds): longest scan gap while four or more were alive 32 ticks (268 rounds over 8); rounds whose longest gap at any count was over 8: 268; robots dropped as dead without a death event: 0.

Targeting waves (268 rounds): 60919 sent, 54537 reached their opponent, 9415 virtual hits (17.3% of those reached).

## Melee bench: F44

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 267 over 8 battles (33.4 per battle, most in one battle 42). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.8 | 96.2 | 233 / 280 | 1.35 | 23.1% | 58863 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 23.1% | 233 |
| stelo.Liblix 0.3.1 | 2.4 | 15.0% | 35 |
| tzu.TheArtOfWar 1.2 | 2.6 | 14.2% | 8 |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 4.1 | 9.4% | 1 |
| disan.Chair 2.2.0 | 6.1 | 7.6% | 0 |
| stf.PanzerGeneral 0.1 | 6.3 | 7.5% | 0 |
| jwirde.Gort 2.0 | 6.5 | 7.3% | 2 |
| wompi.Quokka 1.6 | 7.0 | 6.9% | 1 |
| amk.jointstrike.JointStrike 0.2 | 9.4 | 4.7% | 0 |
| sample.Crazy 1.0 | 9.6 | 4.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.3 | 96.5 | 28 / 35 | 6965 |
| 2 | 1 | 73.8 | 95.6 | 28 / 35 | 7324 |
| 3 | 1 | 74.1 | 96.8 | 30 / 35 | 7356 |
| 4 | 1 | 74.3 | 97.5 | 30 / 35 | 7804 |
| 5 | 1 | 73.7 | 95.2 | 28 / 35 | 7475 |
| 6 | 1 | 74.3 | 97.5 | 30 / 35 | 7534 |
| 7 | 1 | 73.4 | 94.9 | 30 / 35 | 7096 |
| 8 | 1 | 73.7 | 95.2 | 29 / 35 | 7309 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| stelo.Liblix 0.3.1 | 122 | 87% |
| tzu.TheArtOfWar 1.2 | 102 | 95% |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 12 | 100% |
| disan.Chair 2.2.0 | 8 | 100% |
| stf.PanzerGeneral 0.1 | 5 | 100% |
| jwirde.Gort 2.0 | 3 | 100% |
| amk.jointstrike.JointStrike 0.2 | 2 | 100% |
| wompi.Quokka 1.6 | 1 | 0% |

Hadur died in 47 of 280 rounds, at a mean tick of 918. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| stelo.Liblix 0.3.1 | 25 | 53% | 145 |
| tzu.TheArtOfWar 1.2 | 11 | 23% | 76 |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 3 | 6% | 21 |
| wompi.Quokka 1.6 | 3 | 6% | 10 |
| disan.Chair 2.2.0 | 2 | 4% | 9 |
| stf.PanzerGeneral 0.1 | 2 | 4% | 8 |
| jwirde.Gort 2.0 | 1 | 2% | 8 |
| amk.jointstrike.JointStrike 0.2 | 0 | 0% | 3 |

Posture (Hadur's M records, 264 rounds): 191293 melee ticks, 69616 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 46 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 46 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 62453 sent, 56565 reached their opponent, 12180 virtual hits (21.5% of those reached).

## Melee bench: F45

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 273 over 8 battles (34.1 per battle, most in one battle 37). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.0 | 91.7 | 183 / 280 | 1.74 | 21.7% | 53835 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 21.7% | 183 |
| jje.BagPuss 1.2 | 2.3 | 12.4% | 10 |
| eem.IWillFireNoBullet v2.8 | 3.4 | 10.9% | 75 |
| myl.nano.Graviton 1.10 | 4.5 | 10.6% | 2 |
| sul.Lunar 1.1 | 4.6 | 9.9% | 7 |
| pez.mini.ChironexFleckeri 0.5 | 6.5 | 8.7% | 2 |
| hvilela.HVilela 0.9 | 6.9 | 8.6% | 1 |
| fm.claire 1.7 | 6.9 | 8.3% | 0 |
| wit.Deep7 2.0 | 9.1 | 5.0% | 0 |
| abud.ThirdRobo 1.0 | 9.9 | 3.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.4 | 94.9 | 25 / 35 | 7158 |
| 2 | 1 | 71.5 | 92.7 | 20 / 35 | 6369 |
| 3 | 1 | 70.2 | 87.3 | 18 / 35 | 6381 |
| 4 | 1 | 72.6 | 94.3 | 25 / 35 | 6872 |
| 5 | 1 | 71.9 | 91.4 | 23 / 35 | 6554 |
| 6 | 1 | 71.4 | 89.5 | 24 / 35 | 6643 |
| 7 | 1 | 72.0 | 90.2 | 24 / 35 | 6869 |
| 8 | 1 | 72.6 | 93.7 | 24 / 35 | 6989 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.IWillFireNoBullet v2.8 | 81 | 44% |
| jje.BagPuss 1.2 | 61 | 92% |
| myl.nano.Graviton 1.10 | 41 | 95% |
| sul.Lunar 1.1 | 25 | 92% |
| pez.mini.ChironexFleckeri 0.5 | 16 | 94% |
| fm.claire 1.7 | 8 | 100% |
| hvilela.HVilela 0.9 | 4 | 100% |
| wit.Deep7 2.0 | 2 | 100% |

Hadur died in 97 of 280 rounds, at a mean tick of 1468. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.IWillFireNoBullet v2.8 | 48 | 49% | 0 |
| jje.BagPuss 1.2 | 22 | 23% | 103 |
| sul.Lunar 1.1 | 9 | 9% | 46 |
| myl.nano.Graviton 1.10 | 8 | 8% | 53 |
| pez.mini.ChironexFleckeri 0.5 | 5 | 5% | 28 |
| fm.claire 1.7 | 2 | 2% | 21 |
| hvilela.HVilela 0.9 | 2 | 2% | 13 |
| wit.Deep7 2.0 | 1 | 1% | 10 |
| abud.ThirdRobo 1.0 | 0 | 0% | 3 |

Posture (Hadur's M records, 263 rounds): 224418 melee ticks, 102041 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 67 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (263 rounds): longest scan gap while four or more were alive 67 ticks (263 rounds over 8); rounds whose longest gap at any count was over 8: 263; robots dropped as dead without a death event: 0.

Targeting waves (263 rounds): 69310 sent, 63455 reached their opponent, 10801 virtual hits (17.0% of those reached).

## Melee bench: F46

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant) - NOT the live turn time (3272413): leads read at another value have not carried to the PC. Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 206 over 8 battles (25.8 per battle, most in one battle 31). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.1 | 88.0 | 136 / 280 | 2.08 | 18.7% | 41929 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 18.7% | 136 |
| kc.mini.Mirage 0.2 | 2.4 | 16.3% | 57 |
| rsalesc.melee.Medina 0.4.5 | 2.6 | 15.8% | 76 |
| mz.MicroSheep 1.0 | 4.4 | 10.1% | 2 |
| cx.Princess 1.0 | 5.0 | 9.9% | 9 |
| sadoner.killer 0.2 | 5.8 | 9.1% | 0 |
| arthord.NanoSatanMelee Beta | 7.1 | 7.5% | 0 |
| jeremyreeder.collective.Prophet 5 | 7.9 | 5.4% | 0 |
| kurios.DOSexe .9a | 8.9 | 4.6% | 0 |
| mbro.Detektor3 0.1.1 | 10.0 | 2.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.2 | 87.6 | 17 / 35 | 5360 |
| 2 | 1 | 70.1 | 92.1 | 20 / 35 | 5354 |
| 3 | 1 | 67.3 | 82.9 | 11 / 35 | 4995 |
| 4 | 1 | 67.4 | 85.1 | 15 / 35 | 4630 |
| 5 | 1 | 70.8 | 92.1 | 19 / 35 | 5788 |
| 6 | 1 | 69.6 | 87.6 | 17 / 35 | 5622 |
| 7 | 1 | 70.0 | 88.6 | 21 / 35 | 5504 |
| 8 | 1 | 68.3 | 87.9 | 16 / 35 | 4676 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kc.mini.Mirage 0.2 | 98 | 76% |
| rsalesc.melee.Medina 0.4.5 | 75 | 53% |
| mz.MicroSheep 1.0 | 9 | 100% |
| cx.Princess 1.0 | 7 | 71% |
| arthord.NanoSatanMelee Beta | 5 | 100% |
| sadoner.killer 0.2 | 3 | 100% |

Hadur died in 144 of 280 rounds, at a mean tick of 1073. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kc.mini.Mirage 0.2 | 61 | 42% | 132 |
| rsalesc.melee.Medina 0.4.5 | 58 | 40% | 100 |
| sadoner.killer 0.2 | 9 | 6% | 12 |
| cx.Princess 1.0 | 7 | 5% | 10 |
| arthord.NanoSatanMelee Beta | 4 | 3% | 7 |
| mz.MicroSheep 1.0 | 3 | 2% | 13 |
| jeremyreeder.collective.Prophet 5 | 1 | 1% | 2 |
| kurios.DOSexe .9a | 1 | 1% | 1 |
| mbro.Detektor3 0.1.1 | 0 | 0% | 2 |

Posture (Hadur's M records, 267 rounds): 197647 melee ticks, 128224 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 56 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 56 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 55542 sent, 49252 reached their opponent, 7855 virtual hits (15.9% of those reached).

