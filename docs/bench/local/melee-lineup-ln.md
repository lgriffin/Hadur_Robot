# Bench suite: melee-census-317.txt

## Melee bench: F01

hadur117.Hadur 3.27ln against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 286 over 8 battles (35.8 per battle, most in one battle 42). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.6 | 89.1 | 156 / 280 | 1.98 | 19.1% | 44542 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27ln | 1.3 | 19.1% | 156 |
| voidious.Diamond 1.8.28 | 1.8 | 18.3% | 101 |
| simonton.nano.WeekendObsession_Melee 1.0 | 3.5 | 11.5% | 6 |
| sgp.JollyNinja 3.53 | 3.6 | 11.5% | 17 |
| mz.MicroGodMelee 1 | 5.5 | 9.6% | 0 |
| lorneswork.Predator 1.0 | 5.6 | 9.6% | 2 |
| adt.Ar2 1.0 | 6.8 | 7.8% | 0 |
| kawigi.sbf.FloodSonnet 0.9 | 8.0 | 5.3% | 0 |
| skm.butterfly 1.0 | 9.0 | 4.3% | 0 |
| mym.EdgeStalker 1.0 | 10.0 | 2.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.5 | 91.4 | 20 / 35 | 5879 |
| 2 | 1 | 69.0 | 86.0 | 18 / 35 | 5657 |
| 3 | 1 | 68.6 | 87.3 | 19 / 35 | 5164 |
| 4 | 1 | 71.0 | 91.4 | 23 / 35 | 5973 |
| 5 | 2 | 68.9 | 84.4 | 18 / 35 | 5622 |
| 6 | 1 | 70.3 | 92.1 | 19 / 35 | 5668 |
| 7 | 2 | 67.6 | 85.1 | 16 / 35 | 4890 |
| 8 | 1 | 71.1 | 95.2 | 23 / 35 | 5689 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| voidious.Diamond 1.8.28 | 167 | 65% |
| sgp.JollyNinja 3.53 | 32 | 72% |
| simonton.nano.WeekendObsession_Melee 1.0 | 10 | 100% |
| lorneswork.Predator 1.0 | 7 | 86% |
| mz.MicroGodMelee 1 | 7 | 100% |
| adt.Ar2 1.0 | 1 | 100% |

Hadur died in 127 of 280 rounds, at a mean tick of 1332. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| voidious.Diamond 1.8.28 | 75 | 59% | 188 |
| sgp.JollyNinja 3.53 | 19 | 15% | 32 |
| lorneswork.Predator 1.0 | 12 | 9% | 20 |
| simonton.nano.WeekendObsession_Melee 1.0 | 8 | 6% | 20 |
| mz.MicroGodMelee 1 | 7 | 6% | 13 |
| adt.Ar2 1.0 | 3 | 2% | 5 |
| kawigi.sbf.FloodSonnet 0.9 | 1 | 1% | 2 |
2 death(s) with no robot to name.

Posture (Hadur's M records, 266 rounds): 180844 melee ticks, 332625 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 75 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 63 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 57042 sent, 50549 reached their opponent, 9513 virtual hits (18.8% of those reached).

## Melee bench: F02

hadur117.Hadur 3.27ln against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 364 over 8 battles (45.5 per battle, most in one battle 53). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.8 | 87.9 | 168 / 280 | 2.09 | 19.7% | 44319 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27ln | 1.0 | 19.7% | 168 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 2.6 | 13.3% | 30 |
| pulsar.PulsarMax 0.8.9 | 2.6 | 13.4% | 41 |
| lrem.micro.SpikeSoldier 0.4 | 3.9 | 11.3% | 3 |
| com.cohesiva.robocode.ManOwaR 1.0 | 4.9 | 10.4% | 10 |
| fnc.bandit.Bandit 5.2.0 | 6.8 | 8.2% | 4 |
| Noran.BitchingElk 0.054 | 7.0 | 7.9% | 11 |
| sch.Simone 0.3d | 7.3 | 7.3% | 8 |
| stelo.PatternRobot 1.0 | 9.3 | 4.8% | 3 |
| fullsail.SweetTea 1.1 | 9.8 | 3.6% | 2 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.5 | 91.7 | 21 / 35 | 6413 |
| 2 | 1 | 69.4 | 87.6 | 21 / 35 | 5193 |
| 3 | 1 | 68.4 | 83.8 | 18 / 35 | 5311 |
| 4 | 1 | 71.4 | 94.0 | 25 / 35 | 5805 |
| 5 | 1 | 70.1 | 88.3 | 25 / 35 | 5222 |
| 6 | 1 | 68.0 | 80.6 | 19 / 35 | 5329 |
| 7 | 1 | 69.9 | 88.6 | 19 / 35 | 5762 |
| 8 | 1 | 69.7 | 88.9 | 20 / 35 | 5284 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| pulsar.PulsarMax 0.8.9 | 74 | 73% |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 59 | 81% |
| com.cohesiva.robocode.ManOwaR 1.0 | 29 | 90% |
| Noran.BitchingElk 0.054 | 14 | 64% |
| lrem.micro.SpikeSoldier 0.4 | 14 | 93% |
| sch.Simone 0.3d | 13 | 77% |
| fnc.bandit.Bandit 5.2.0 | 6 | 100% |
| fullsail.SweetTea 1.1 | 1 | 100% |
| stelo.PatternRobot 1.0 | 1 | 100% |

Hadur died in 113 of 280 rounds, at a mean tick of 895. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pulsar.PulsarMax 0.8.9 | 36 | 32% | 81 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 20 | 18% | 68 |
| com.cohesiva.robocode.ManOwaR 1.0 | 13 | 12% | 40 |
| lrem.micro.SpikeSoldier 0.4 | 13 | 12% | 24 |
| Noran.BitchingElk 0.054 | 9 | 8% | 23 |
| fnc.bandit.Bandit 5.2.0 | 9 | 8% | 15 |
| sch.Simone 0.3d | 7 | 6% | 20 |
| stelo.PatternRobot 1.0 | 5 | 4% | 6 |
| fullsail.SweetTea 1.1 | 1 | 1% | 3 |

Posture (Hadur's M records, 267 rounds): 217204 melee ticks, 64888 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 55 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 55 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 75965 sent, 69471 reached their opponent, 11313 virtual hits (16.3% of those reached).

## Melee bench: F03

hadur117.Hadur 3.27ln against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 263 over 8 battles (32.9 per battle, most in one battle 40). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.9 | 93.8 | 238 / 280 | 1.56 | 21.5% | 54171 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27ln | 1.0 | 21.5% | 238 |
| radnor.DoctorBob 1.42 | 2.5 | 13.5% | 20 |
| kawigi.nano.Lib 1.0 | 3.0 | 12.9% | 10 |
| vuen.Cake 2.51 | 3.5 | 12.2% | 10 |
| urdos.URDOS 1.3 | 5.0 | 8.7% | 0 |
| adt.Ar1 2.1 | 6.4 | 7.6% | 1 |
| oa.weak.FlyMk1 0.1 | 7.3 | 6.7% | 0 |
| ghent.ArthurPanzergon 1.0.0 | 7.5 | 6.9% | 1 |
| de.simpleworks.robocode.bots.swiBot 1.0 | 9.0 | 5.1% | 0 |
| bwbaugh.nano.Tirunculus 0.0.0a | 9.9 | 4.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.7 | 95.6 | 30 / 35 | 7222 |
| 2 | 1 | 72.1 | 93.7 | 31 / 35 | 7007 |
| 3 | 1 | 72.6 | 94.9 | 30 / 35 | 7122 |
| 4 | 1 | 67.5 | 81.9 | 24 / 35 | 5377 |
| 5 | 1 | 72.7 | 95.9 | 31 / 35 | 7215 |
| 6 | 1 | 72.4 | 98.1 | 32 / 35 | 6472 |
| 7 | 1 | 72.5 | 95.2 | 31 / 35 | 6928 |
| 8 | 1 | 72.4 | 94.9 | 29 / 35 | 6828 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| vuen.Cake 2.51 | 86 | 94% |
| radnor.DoctorBob 1.42 | 75 | 97% |
| kawigi.nano.Lib 1.0 | 74 | 99% |
| urdos.URDOS 1.3 | 4 | 100% |
| oa.weak.FlyMk1 0.1 | 3 | 100% |
| adt.Ar1 2.1 | 1 | 100% |
| ghent.ArthurPanzergon 1.0.0 | 1 | 100% |
| de.simpleworks.robocode.bots.swiBot 1.0 | 1 | 100% |

Hadur died in 42 of 280 rounds, at a mean tick of 606. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| radnor.DoctorBob 1.42 | 18 | 43% | 75 |
| vuen.Cake 2.51 | 8 | 19% | 100 |
| kawigi.nano.Lib 1.0 | 5 | 12% | 54 |
| urdos.URDOS 1.3 | 5 | 12% | 14 |
| bwbaugh.nano.Tirunculus 0.0.0a | 5 | 12% | 7 |
| adt.Ar1 2.1 | 1 | 2% | 8 |
| ghent.ArthurPanzergon 1.0.0 | 0 | 0% | 9 |
| de.simpleworks.robocode.bots.swiBot 1.0 | 0 | 0% | 6 |
| oa.weak.FlyMk1 0.1 | 0 | 0% | 6 |

Posture (Hadur's M records, 264 rounds): 164240 melee ticks, 60345 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 42 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 42 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 49304 sent, 42899 reached their opponent, 10513 virtual hits (24.5% of those reached).

## Melee bench: F04

hadur117.Hadur 3.27ln against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 207 over 8 battles (25.9 per battle, most in one battle 33). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.9 | 88.3 | 87 / 280 | 2.05 | 18.9% | 48452 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 21.9% | 180 |
| hadur117.Hadur 3.27ln | 2.0 | 18.9% | 87 |
| apc.LeeroyJenkins2 1.0 | 3.0 | 13.0% | 10 |
| TNT.TNT 0.99.1 | 4.3 | 10.5% | 2 |
| josago.Jorgito 0.16 | 4.8 | 9.8% | 3 |
| css.Delitioner 0.11 | 6.0 | 7.3% | 0 |
| tj.zombie1n 1.0.1 | 7.4 | 6.0% | 0 |
| rampancy.Durandal 2.1d | 7.8 | 5.3% | 0 |
| spin.Bugstard 0.012b | 9.1 | 3.8% | 0 |
| sp.Nanos.Ember 1.1 | 9.8 | 3.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 69.8 | 89.8 | 9 / 35 | 5795 |
| 2 | 2 | 69.9 | 89.2 | 8 / 35 | 6127 |
| 3 | 2 | 68.2 | 83.2 | 4 / 35 | 5610 |
| 4 | 2 | 71.0 | 89.2 | 16 / 35 | 6383 |
| 5 | 2 | 68.0 | 82.9 | 7 / 35 | 5890 |
| 6 | 2 | 70.2 | 89.2 | 11 / 35 | 6161 |
| 7 | 2 | 71.3 | 92.1 | 16 / 35 | 6392 |
| 8 | 2 | 70.8 | 90.8 | 16 / 35 | 6094 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 189 | 32% |
| apc.LeeroyJenkins2 1.0 | 17 | 76% |
| TNT.TNT 0.99.1 | 12 | 83% |
| josago.Jorgito 0.16 | 2 | 100% |
| css.Delitioner 0.11 | 1 | 100% |
| rampancy.Durandal 2.1d | 1 | 100% |

Hadur died in 195 of 280 rounds, at a mean tick of 1907. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 150 | 77% | 213 |
| apc.LeeroyJenkins2 1.0 | 19 | 10% | 33 |
| josago.Jorgito 0.16 | 11 | 6% | 13 |
| TNT.TNT 0.99.1 | 9 | 5% | 16 |
| tj.zombie1n 1.0.1 | 1 | 1% | 2 |
| rampancy.Durandal 2.1d | 1 | 1% | 1 |
| css.Delitioner 0.11 | 1 | 1% | 1 |
| spin.Bugstard 0.012b | 1 | 1% | 0 |
| sp.Nanos.Ember 1.1 | 0 | 0% | 1 |
2 death(s) with no robot to name.

Posture (Hadur's M records, 266 rounds): 255218 melee ticks, 302392 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 45 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 45 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 75342 sent, 68779 reached their opponent, 9559 virtual hits (13.9% of those reached).

## Melee bench: F05

hadur117.Hadur 3.27ln against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 257 over 8 battles (32.1 per battle, most in one battle 41). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 65.7 | 80.4 | 65 / 280 | 2.77 | 16.1% | 35085 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| cb.fire.Firestarter 2.0f | 1.3 | 17.8% | 122 |
| justin.DemonicRage 3.4 | 2.0 | 16.9% | 75 |
| hadur117.Hadur 3.27ln | 2.8 | 16.1% | 65 |
| wompi.Numbat 2.1 | 4.0 | 12.2% | 13 |
| ms.Ares 0.19 | 5.5 | 9.1% | 0 |
| axeBots.HataMoto 3.09 | 5.5 | 9.1% | 6 |
| davidalves.net.DuelistMicroMelee 1.4 | 7.4 | 5.7% | 0 |
| supersample.SuperBoxBot 1.0 | 7.8 | 5.3% | 0 |
| GarmBox.Oranges 1.0 | 9.1 | 4.2% | 0 |
| Queens_teamrobot.UltraRazor 1.0 | 9.8 | 3.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 3 | 65.4 | 78.4 | 10 / 35 | 4124 |
| 2 | 3 | 65.7 | 81.0 | 7 / 35 | 4247 |
| 3 | 3 | 65.5 | 79.4 | 7 / 35 | 4418 |
| 4 | 3 | 66.1 | 84.4 | 6 / 35 | 4286 |
| 5 | 3 | 64.9 | 77.5 | 6 / 35 | 4395 |
| 6 | 3 | 65.8 | 79.0 | 10 / 35 | 4418 |
| 7 | 1 | 67.6 | 85.7 | 13 / 35 | 4730 |
| 8 | 3 | 64.9 | 77.5 | 6 / 35 | 4467 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| justin.DemonicRage 3.4 | 57 | 44% |
| cb.fire.Firestarter 2.0f | 56 | 38% |
| wompi.Numbat 2.1 | 14 | 79% |
| axeBots.HataMoto 3.09 | 5 | 80% |
| ms.Ares 0.19 | 3 | 100% |
| supersample.SuperBoxBot 1.0 | 1 | 100% |

Hadur died in 217 of 280 rounds, at a mean tick of 1052. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| justin.DemonicRage 3.4 | 84 | 39% | 108 |
| cb.fire.Firestarter 2.0f | 77 | 35% | 99 |
| wompi.Numbat 2.1 | 32 | 15% | 43 |
| axeBots.HataMoto 3.09 | 9 | 4% | 13 |
| ms.Ares 0.19 | 5 | 2% | 8 |
| davidalves.net.DuelistMicroMelee 1.4 | 5 | 2% | 5 |
| supersample.SuperBoxBot 1.0 | 3 | 1% | 3 |
| GarmBox.Oranges 1.0 | 1 | 0% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 269 rounds): 209593 melee ticks, 116532 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 50 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (269 rounds): longest scan gap while four or more were alive 50 ticks (269 rounds over 8); rounds whose longest gap at any count was over 8: 269; robots dropped as dead without a death event: 0.

Targeting waves (269 rounds): 62278 sent, 55469 reached their opponent, 8817 virtual hits (15.9% of those reached).

## Melee bench: F06

hadur117.Hadur 3.27ln against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 270 over 8 battles (33.8 per battle, most in one battle 42). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.6 | 92.8 | 213 / 280 | 1.65 | 21.0% | 46516 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27ln | 1.0 | 21.0% | 213 |
| jekl.StoneGhost 0.7 | 2.1 | 14.3% | 20 |
| origin.SleepSiphon 1.7b | 3.4 | 12.7% | 25 |
| pe.minimelee.SandboxMiniMelee 1.1 | 3.6 | 11.9% | 17 |
| mld.Wisdom 1.0 | 4.9 | 10.4% | 2 |
| gg.Wolverine 2.0 | 6.0 | 8.8% | 3 |
| ers.nano.hawk.HawkLA 3.0m | 7.6 | 6.7% | 1 |
| DBall.NUKE 0.1 | 8.0 | 6.1% | 0 |
| spinnercat.Omen 1.0 | 8.4 | 5.7% | 0 |
| sample.Fire 1.0 | 10.0 | 2.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.9 | 93.7 | 27 / 35 | 5762 |
| 2 | 1 | 72.7 | 94.9 | 27 / 35 | 6329 |
| 3 | 1 | 70.3 | 89.2 | 24 / 35 | 5685 |
| 4 | 1 | 72.9 | 97.8 | 32 / 35 | 5835 |
| 5 | 1 | 71.2 | 91.7 | 26 / 35 | 5804 |
| 6 | 1 | 71.8 | 93.3 | 27 / 35 | 5845 |
| 7 | 1 | 71.0 | 90.8 | 25 / 35 | 5719 |
| 8 | 1 | 71.0 | 91.1 | 25 / 35 | 5537 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| jekl.StoneGhost 0.7 | 96 | 93% |
| origin.SleepSiphon 1.7b | 64 | 89% |
| pe.minimelee.SandboxMiniMelee 1.1 | 48 | 92% |
| gg.Wolverine 2.0 | 10 | 100% |
| ers.nano.hawk.HawkLA 3.0m | 8 | 88% |
| mld.Wisdom 1.0 | 3 | 100% |
| spinnercat.Omen 1.0 | 2 | 100% |
| DBall.NUKE 0.1 | 1 | 100% |

Hadur died in 69 of 280 rounds, at a mean tick of 847. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| origin.SleepSiphon 1.7b | 25 | 36% | 86 |
| jekl.StoneGhost 0.7 | 16 | 23% | 82 |
| pe.minimelee.SandboxMiniMelee 1.1 | 12 | 17% | 56 |
| gg.Wolverine 2.0 | 8 | 12% | 18 |
| mld.Wisdom 1.0 | 5 | 7% | 17 |
| ers.nano.hawk.HawkLA 3.0m | 2 | 3% | 16 |
| DBall.NUKE 0.1 | 0 | 0% | 3 |
| sample.Fire 1.0 | 0 | 0% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 266 rounds): 193692 melee ticks, 70028 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 55 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 55 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 58816 sent, 52419 reached their opponent, 10709 virtual hits (20.4% of those reached).

## Melee bench: F07

hadur117.Hadur 3.27ln against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 213 over 8 battles (26.6 per battle, most in one battle 30). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.4 | 93.3 | 192 / 280 | 1.60 | 21.7% | 55860 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27ln | 1.0 | 21.7% | 192 |
| rsalesc.melee.Monk 0.3.6c | 2.3 | 16.5% | 37 |
| rtk.Tachikoma 1.0 | 2.8 | 16.3% | 34 |
| oog.melee.CapuletDroid 1.1 | 4.3 | 11.0% | 7 |
| franzor.Lizt 1.3.1 | 4.8 | 10.7% | 11 |
| exauge.GateKeeper 1.1.121g | 6.5 | 7.5% | 0 |
| lrem.micro.MoggFanatic 0.2 | 6.5 | 7.8% | 0 |
| skm.PateranBotlock2 1.0 | 8.0 | 4.5% | 0 |
| sample.Target 1.0 | 9.0 | 2.3% | 0 |
| drd.Dreadknoght 0.9 | 10.0 | 1.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.1 | 92.4 | 23 / 35 | 6977 |
| 2 | 1 | 73.4 | 92.1 | 25 / 35 | 6901 |
| 3 | 1 | 73.9 | 95.6 | 25 / 35 | 7084 |
| 4 | 1 | 74.3 | 95.9 | 25 / 35 | 7215 |
| 5 | 1 | 74.7 | 97.1 | 28 / 35 | 7470 |
| 6 | 1 | 71.2 | 88.6 | 20 / 35 | 6073 |
| 7 | 1 | 72.6 | 90.8 | 20 / 35 | 6860 |
| 8 | 1 | 73.8 | 94.0 | 26 / 35 | 7280 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rtk.Tachikoma 1.0 | 112 | 82% |
| rsalesc.melee.Monk 0.3.6c | 69 | 71% |
| franzor.Lizt 1.3.1 | 31 | 77% |
| oog.melee.CapuletDroid 1.1 | 25 | 96% |
| exauge.GateKeeper 1.1.121g | 2 | 100% |
| lrem.micro.MoggFanatic 0.2 | 1 | 100% |

Hadur died in 88 of 280 rounds, at a mean tick of 1287. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rtk.Tachikoma 1.0 | 37 | 42% | 126 |
| rsalesc.melee.Monk 0.3.6c | 33 | 38% | 90 |
| franzor.Lizt 1.3.1 | 9 | 10% | 6 |
| oog.melee.CapuletDroid 1.1 | 5 | 6% | 39 |
| lrem.micro.MoggFanatic 0.2 | 3 | 3% | 7 |
| exauge.GateKeeper 1.1.121g | 1 | 1% | 6 |
| drd.Dreadknoght 0.9 | 0 | 0% | 1 |
| skm.PateranBotlock2 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 265 rounds): 233890 melee ticks, 176184 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 49 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 49 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 1.

Targeting waves (265 rounds): 68659 sent, 62236 reached their opponent, 11771 virtual hits (18.9% of those reached).

## Melee bench: F08

hadur117.Hadur 3.27ln against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 447 over 8 battles (55.9 per battle, most in one battle 63). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.4 | 92.5 | 195 / 280 | 1.67 | 20.4% | 42975 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27ln | 1.0 | 20.4% | 195 |
| shrub.Vapour v159 | 2.8 | 12.4% | 27 |
| tm.Yuugao 1.0 | 2.8 | 12.5% | 25 |
| Krabb.sliNk.Garm 0.9u | 4.3 | 10.7% | 16 |
| com.spp.robocode.MostlyHarmless 010 | 4.8 | 10.2% | 10 |
| m3thos.Eva00 1.1 | 5.9 | 8.8% | 4 |
| jwst.DAD.DarkAndDarker 1.1 | 6.9 | 8.2% | 6 |
| qualidafial.MajorDick 1.0.1 | 7.8 | 7.0% | 0 |
| zyx.nano.BacillusComma 1.0 | 9.3 | 5.0% | 0 |
| SHAM.WOW 1.4 | 9.8 | 4.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.6 | 95.2 | 29 / 35 | 5613 |
| 2 | 1 | 70.3 | 92.7 | 26 / 35 | 5484 |
| 3 | 1 | 69.8 | 90.2 | 23 / 35 | 5078 |
| 4 | 1 | 69.2 | 90.2 | 22 / 35 | 4831 |
| 5 | 1 | 69.3 | 89.2 | 18 / 35 | 5384 |
| 6 | 1 | 70.7 | 92.4 | 25 / 35 | 5575 |
| 7 | 1 | 70.7 | 94.9 | 25 / 35 | 5394 |
| 8 | 1 | 71.6 | 95.6 | 27 / 35 | 5616 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| tm.Yuugao 1.0 | 68 | 87% |
| shrub.Vapour v159 | 63 | 71% |
| Krabb.sliNk.Garm 0.9u | 40 | 83% |
| com.spp.robocode.MostlyHarmless 010 | 28 | 96% |
| jwst.DAD.DarkAndDarker 1.1 | 13 | 92% |
| m3thos.Eva00 1.1 | 13 | 85% |
| qualidafial.MajorDick 1.0.1 | 5 | 100% |
| SHAM.WOW 1.4 | 2 | 100% |
| zyx.nano.BacillusComma 1.0 | 1 | 100% |

Hadur died in 87 of 280 rounds, at a mean tick of 895. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| shrub.Vapour v159 | 26 | 30% | 62 |
| tm.Yuugao 1.0 | 20 | 23% | 86 |
| Krabb.sliNk.Garm 0.9u | 16 | 18% | 47 |
| com.spp.robocode.MostlyHarmless 010 | 11 | 13% | 38 |
| m3thos.Eva00 1.1 | 6 | 7% | 10 |
| jwst.DAD.DarkAndDarker 1.1 | 4 | 5% | 26 |
| zyx.nano.BacillusComma 1.0 | 1 | 1% | 4 |
| qualidafial.MajorDick 1.0.1 | 1 | 1% | 3 |
| SHAM.WOW 1.4 | 0 | 0% | 4 |
2 death(s) with no robot to name.

Posture (Hadur's M records, 266 rounds): 199490 melee ticks, 68914 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 71 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 71 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 2.

Targeting waves (266 rounds): 63053 sent, 56342 reached their opponent, 9639 virtual hits (17.1% of those reached).

## Melee bench: F09

hadur117.Hadur 3.27ln against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 312 over 8 battles (39.0 per battle, most in one battle 48). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 65.5 | 80.0 | 99 / 280 | 2.80 | 16.4% | 31443 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| positive.Portia 1.26e | 1.3 | 17.2% | 126 |
| hadur117.Hadur 3.27ln | 1.9 | 16.4% | 99 |
| kc.micro.Figment 1.0 | 2.9 | 14.3% | 25 |
| yagami.Tidus 0.11 | 4.6 | 10.6% | 3 |
| pedersen.Grishnakh 1.0 | 4.9 | 10.2% | 13 |
| mc2.enemy.Original 0.9 | 5.6 | 9.4% | 11 |
| dft.Calliope 5.6 | 7.0 | 7.7% | 4 |
| step.nanoPri 1.0 | 8.3 | 5.5% | 0 |
| robar.nano.Assertive_Melee 0.2 | 9.1 | 4.4% | 0 |
| rdm.Dueler 0.4x | 9.5 | 4.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 3 | 62.8 | 73.0 | 5 / 35 | 3729 |
| 2 | 1 | 68.8 | 87.9 | 18 / 35 | 4465 |
| 3 | 2 | 64.7 | 77.8 | 12 / 35 | 3862 |
| 4 | 2 | 66.1 | 81.0 | 13 / 35 | 3966 |
| 5 | 1 | 66.3 | 83.5 | 16 / 35 | 3888 |
| 6 | 2 | 65.4 | 78.4 | 13 / 35 | 4104 |
| 7 | 2 | 64.2 | 76.5 | 11 / 35 | 3591 |
| 8 | 2 | 65.5 | 81.6 | 11 / 35 | 3838 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| positive.Portia 1.26e | 67 | 52% |
| kc.micro.Figment 1.0 | 44 | 70% |
| pedersen.Grishnakh 1.0 | 18 | 72% |
| mc2.enemy.Original 0.9 | 11 | 73% |
| dft.Calliope 5.6 | 7 | 71% |
| yagami.Tidus 0.11 | 7 | 100% |

Hadur died in 182 of 280 rounds, at a mean tick of 845. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| positive.Portia 1.26e | 76 | 42% | 118 |
| kc.micro.Figment 1.0 | 38 | 21% | 67 |
| mc2.enemy.Original 0.9 | 19 | 10% | 28 |
| yagami.Tidus 0.11 | 19 | 10% | 25 |
| pedersen.Grishnakh 1.0 | 14 | 8% | 18 |
| dft.Calliope 5.6 | 9 | 5% | 16 |
| robar.nano.Assertive_Melee 0.2 | 3 | 2% | 3 |
| step.nanoPri 1.0 | 2 | 1% | 3 |
| rdm.Dueler 0.4x | 1 | 1% | 2 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 266 rounds): 196546 melee ticks, 73026 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 93 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 93 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 63086 sent, 56744 reached their opponent, 7863 virtual hits (13.9% of those reached).

## Melee bench: F10

hadur117.Hadur 3.27ln against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 336 over 8 battles (42.0 per battle, most in one battle 51). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.3 | 96.9 | 233 / 280 | 1.28 | 21.6% | 49149 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27ln | 1.0 | 21.6% | 233 |
| DTF.Kludgy 1.2b | 2.6 | 14.1% | 23 |
| ne.Chimera 1.2 | 3.0 | 12.8% | 7 |
| ejb.Polaris 1.0.1 | 3.4 | 12.5% | 13 |
| vStar.RAFzilla 2.15 | 5.3 | 9.8% | 3 |
| tvv.micro.Antares 1.1.1 | 5.8 | 9.7% | 0 |
| kurios.DOSexe .9b | 7.8 | 5.6% | 1 |
| Grystrion.RandomTrackerNOREV 1.0 | 8.0 | 5.3% | 0 |
| sam.Samspin 1.0 | 8.5 | 4.8% | 0 |
| donjezza.Muncho 1.0 | 9.8 | 3.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.5 | 95.9 | 30 / 35 | 6277 |
| 2 | 1 | 71.7 | 96.2 | 29 / 35 | 5901 |
| 3 | 1 | 71.4 | 96.2 | 26 / 35 | 5726 |
| 4 | 1 | 72.4 | 98.1 | 30 / 35 | 6121 |
| 5 | 1 | 72.4 | 96.5 | 27 / 35 | 6093 |
| 6 | 1 | 72.5 | 97.1 | 31 / 35 | 6257 |
| 7 | 1 | 73.6 | 99.4 | 33 / 35 | 6607 |
| 8 | 1 | 71.9 | 96.2 | 27 / 35 | 6167 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| DTF.Kludgy 1.2b | 91 | 80% |
| ejb.Polaris 1.0.1 | 67 | 90% |
| ne.Chimera 1.2 | 56 | 93% |
| vStar.RAFzilla 2.15 | 23 | 91% |
| tvv.micro.Antares 1.1.1 | 19 | 100% |
| kurios.DOSexe .9b | 4 | 100% |
| donjezza.Muncho 1.0 | 3 | 100% |
| sam.Samspin 1.0 | 1 | 100% |

Hadur died in 47 of 280 rounds, at a mean tick of 982. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| DTF.Kludgy 1.2b | 22 | 47% | 88 |
| ne.Chimera 1.2 | 9 | 19% | 58 |
| ejb.Polaris 1.0.1 | 8 | 17% | 65 |
| vStar.RAFzilla 2.15 | 5 | 11% | 24 |
| kurios.DOSexe .9b | 2 | 4% | 10 |
| tvv.micro.Antares 1.1.1 | 1 | 2% | 23 |
| Grystrion.RandomTrackerNOREV 1.0 | 0 | 0% | 5 |
| donjezza.Muncho 1.0 | 0 | 0% | 3 |
| sam.Samspin 1.0 | 0 | 0% | 2 |

Posture (Hadur's M records, 265 rounds): 185129 melee ticks, 89540 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 137 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 137 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 59750 sent, 53220 reached their opponent, 9457 virtual hits (17.8% of those reached).

## Melee bench: F11

hadur117.Hadur 3.27ln against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 387 over 8 battles (48.4 per battle, most in one battle 54). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.2 | 85.8 | 138 / 280 | 2.28 | 17.9% | 34226 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27ln | 1.0 | 17.9% | 138 |
| rz.Aleph 0.34 | 2.0 | 15.6% | 60 |
| cx.mini.Nimrod 0.55 | 3.1 | 12.9% | 33 |
| djc.DynaBot 0.1.1 | 3.9 | 10.7% | 21 |
| rdt199.Warlord 0.73 | 5.5 | 9.3% | 13 |
| br2.MobyDickBot 1.6 | 6.0 | 8.3% | 6 |
| uji.YellohFellah 1.0 | 6.6 | 8.1% | 11 |
| KiraNL.Chupacabra 0.4 | 7.9 | 7.3% | 0 |
| jeremyreeder.Vincent 2011.12.09 | 9.4 | 5.0% | 0 |
| stelo.MirrorNano 1.3 | 9.6 | 4.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.8 | 89.5 | 19 / 35 | 4812 |
| 2 | 1 | 67.9 | 88.9 | 19 / 35 | 4314 |
| 3 | 1 | 67.0 | 84.8 | 17 / 35 | 4070 |
| 4 | 1 | 65.3 | 81.3 | 12 / 35 | 4099 |
| 5 | 1 | 67.4 | 87.3 | 18 / 35 | 4276 |
| 6 | 1 | 67.2 | 83.8 | 18 / 35 | 4357 |
| 7 | 1 | 68.4 | 87.6 | 20 / 35 | 4311 |
| 8 | 1 | 65.8 | 83.5 | 15 / 35 | 3987 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rz.Aleph 0.34 | 76 | 76% |
| cx.mini.Nimrod 0.55 | 33 | 55% |
| rdt199.Warlord 0.73 | 26 | 77% |
| djc.DynaBot 0.1.1 | 26 | 81% |
| uji.YellohFellah 1.0 | 18 | 61% |
| br2.MobyDickBot 1.6 | 10 | 80% |
| KiraNL.Chupacabra 0.4 | 2 | 100% |

Hadur died in 142 of 280 rounds, at a mean tick of 895. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rz.Aleph 0.34 | 42 | 30% | 106 |
| cx.mini.Nimrod 0.55 | 37 | 26% | 50 |
| uji.YellohFellah 1.0 | 19 | 13% | 27 |
| djc.DynaBot 0.1.1 | 16 | 11% | 37 |
| rdt199.Warlord 0.73 | 15 | 11% | 33 |
| br2.MobyDickBot 1.6 | 5 | 4% | 11 |
| KiraNL.Chupacabra 0.4 | 4 | 3% | 8 |
| jeremyreeder.Vincent 2011.12.09 | 2 | 1% | 5 |
| stelo.MirrorNano 1.3 | 2 | 1% | 3 |

Posture (Hadur's M records, 266 rounds): 212349 melee ticks, 65428 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 41 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 41 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 66967 sent, 60488 reached their opponent, 7754 virtual hits (12.8% of those reached).

## Melee bench: F12

hadur117.Hadur 3.27ln against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 287 over 8 battles (35.9 per battle, most in one battle 39). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.7 | 89.6 | 173 / 280 | 1.94 | 19.0% | 34562 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27ln | 1.0 | 19.0% | 173 |
| bts.wiki.RipCurl 0.9b | 2.1 | 13.9% | 35 |
| nat.PallasHawk 1.0 | 3.3 | 12.8% | 34 |
| darkcanuck.Leon 1.01 | 3.6 | 12.3% | 25 |
| brainfade.melee.Genghis 0.36 | 5.1 | 9.8% | 8 |
| jrm.Test0 1.0 | 6.0 | 8.3% | 0 |
| cs.sheldor.Talon 1.1 | 7.3 | 7.1% | 0 |
| jp.Perpy 16.0 | 8.3 | 6.1% | 2 |
| stuff.Vlad 0.1 | 9.0 | 5.5% | 0 |
| jaybot.bots.Oddball 4.0 | 9.4 | 5.2% | 3 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 66.8 | 85.1 | 18 / 35 | 4029 |
| 2 | 1 | 70.8 | 94.0 | 26 / 35 | 4818 |
| 3 | 1 | 68.3 | 89.5 | 22 / 35 | 4073 |
| 4 | 1 | 69.6 | 93.3 | 23 / 35 | 4475 |
| 5 | 1 | 67.0 | 83.8 | 17 / 35 | 4248 |
| 6 | 1 | 68.8 | 88.9 | 23 / 35 | 4258 |
| 7 | 1 | 68.3 | 89.5 | 20 / 35 | 4150 |
| 8 | 1 | 69.8 | 92.4 | 24 / 35 | 4511 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| bts.wiki.RipCurl 0.9b | 70 | 84% |
| darkcanuck.Leon 1.01 | 60 | 83% |
| nat.PallasHawk 1.0 | 52 | 71% |
| brainfade.melee.Genghis 0.36 | 20 | 90% |
| cs.sheldor.Talon 1.1 | 3 | 100% |
| jaybot.bots.Oddball 4.0 | 2 | 100% |
| stuff.Vlad 0.1 | 1 | 100% |
| jp.Perpy 16.0 | 1 | 100% |
| jrm.Test0 1.0 | 1 | 100% |

Hadur died in 108 of 280 rounds, at a mean tick of 704. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| bts.wiki.RipCurl 0.9b | 29 | 27% | 71 |
| nat.PallasHawk 1.0 | 28 | 26% | 66 |
| darkcanuck.Leon 1.01 | 19 | 18% | 72 |
| cs.sheldor.Talon 1.1 | 11 | 10% | 15 |
| brainfade.melee.Genghis 0.36 | 10 | 9% | 26 |
| jrm.Test0 1.0 | 7 | 6% | 12 |
| jaybot.bots.Oddball 4.0 | 2 | 2% | 4 |
| stuff.Vlad 0.1 | 1 | 1% | 6 |
| jp.Perpy 16.0 | 1 | 1% | 5 |

Posture (Hadur's M records, 266 rounds): 174564 melee ticks, 50534 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 73 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 73 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 58436 sent, 51753 reached their opponent, 8063 virtual hits (15.6% of those reached).

## Melee bench: F13

hadur117.Hadur 3.27ln against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 270 over 8 battles (33.8 per battle, most in one battle 39). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.3 | 83.1 | 104 / 280 | 2.52 | 16.6% | 35182 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| ags.Glacier 0.2.11 | 1.9 | 16.4% | 51 |
| hadur117.Hadur 3.27ln | 1.9 | 16.6% | 104 |
| mn.Combat 3.25.0 | 2.3 | 16.1% | 88 |
| shinh.Entangled 0.3 | 4.5 | 12.0% | 26 |
| gh.micro.Gruweltje 0.7 | 4.5 | 11.5% | 11 |
| apc.Colossus2 0.17 | 6.1 | 8.0% | 0 |
| stelo.Wang 1.0 | 6.9 | 6.8% | 0 |
| maribo.FollowFire 1 | 8.4 | 4.7% | 0 |
| ayk.WallHugger 1.0 | 8.6 | 4.6% | 0 |
| sample.Tracker 1.0 | 10.0 | 3.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 68.0 | 87.6 | 15 / 35 | 4620 |
| 2 | 2 | 65.8 | 81.0 | 13 / 35 | 4402 |
| 3 | 2 | 65.8 | 81.3 | 12 / 35 | 4409 |
| 4 | 3 | 64.1 | 77.5 | 9 / 35 | 3888 |
| 5 | 2 | 64.8 | 79.4 | 12 / 35 | 4164 |
| 6 | 2 | 66.9 | 85.4 | 11 / 35 | 4551 |
| 7 | 1 | 67.7 | 86.7 | 16 / 35 | 4624 |
| 8 | 1 | 67.3 | 86.3 | 16 / 35 | 4524 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| ags.Glacier 0.2.11 | 68 | 59% |
| mn.Combat 3.25.0 | 47 | 70% |
| shinh.Entangled 0.3 | 26 | 81% |
| gh.micro.Gruweltje 0.7 | 11 | 73% |
| ayk.WallHugger 1.0 | 1 | 100% |
| stelo.Wang 1.0 | 1 | 100% |

Hadur died in 176 of 280 rounds, at a mean tick of 820. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| ags.Glacier 0.2.11 | 69 | 39% | 104 |
| mn.Combat 3.25.0 | 50 | 28% | 90 |
| shinh.Entangled 0.3 | 32 | 18% | 48 |
| gh.micro.Gruweltje 0.7 | 14 | 8% | 24 |
| apc.Colossus2 0.17 | 6 | 3% | 7 |
| stelo.Wang 1.0 | 4 | 2% | 5 |
| maribo.FollowFire 1 | 1 | 1% | 1 |
| ayk.WallHugger 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 265 rounds): 195850 melee ticks, 65939 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 49 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 49 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 55844 sent, 48994 reached their opponent, 7456 virtual hits (15.2% of those reached).

## Melee bench: F14

hadur117.Hadur 3.27ln against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 269 over 8 battles (33.6 per battle, most in one battle 41). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.9 | 98.0 | 259 / 280 | 1.16 | 25.1% | 53108 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27ln | 1.0 | 25.1% | 259 |
| simonton.micro.Sprout 1.1.3 | 2.0 | 16.7% | 18 |
| Lo_Ian.Gandalf_V4 4.0 | 3.5 | 11.0% | 1 |
| sanyi.mikrobi.Roberto 1.0 | 4.3 | 10.7% | 1 |
| co.edu.usb.rc.LidisTron 1.0 | 5.1 | 9.8% | 1 |
| sheldor.micro.PointInLineRRAL 1.0 | 5.8 | 9.3% | 0 |
| dmh.robocode.robot.RedDwarf 0.4 | 6.6 | 8.8% | 0 |
| pa.Improved 1.0 | 7.8 | 6.9% | 0 |
| sample.TrackFire 1.0 | 9.0 | 1.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.1 | 98.9 | 32 / 35 | 6706 |
| 2 | 1 | 74.3 | 97.9 | 33 / 35 | 7032 |
| 3 | 1 | 73.6 | 96.4 | 31 / 35 | 6629 |
| 4 | 1 | 73.9 | 96.1 | 32 / 35 | 6782 |
| 5 | 1 | 73.6 | 98.2 | 33 / 35 | 6229 |
| 6 | 1 | 73.8 | 98.2 | 32 / 35 | 6465 |
| 7 | 1 | 73.8 | 99.6 | 34 / 35 | 6600 |
| 8 | 1 | 73.9 | 98.9 | 32 / 35 | 6665 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| simonton.micro.Sprout 1.1.3 | 170 | 95% |
| sheldor.micro.PointInLineRRAL 1.0 | 41 | 100% |
| sanyi.mikrobi.Roberto 1.0 | 28 | 96% |
| co.edu.usb.rc.LidisTron 1.0 | 17 | 94% |
| Lo_Ian.Gandalf_V4 4.0 | 8 | 88% |
| pa.Improved 1.0 | 4 | 100% |
| dmh.robocode.robot.RedDwarf 0.4 | 2 | 100% |

Hadur died in 21 of 280 rounds, at a mean tick of 813. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| simonton.micro.Sprout 1.1.3 | 14 | 67% | 145 |
| sanyi.mikrobi.Roberto 1.0 | 3 | 14% | 53 |
| Lo_Ian.Gandalf_V4 4.0 | 2 | 10% | 13 |
| sheldor.micro.PointInLineRRAL 1.0 | 1 | 5% | 38 |
| co.edu.usb.rc.LidisTron 1.0 | 1 | 5% | 16 |
| dmh.robocode.robot.RedDwarf 0.4 | 0 | 0% | 4 |
| pa.Improved 1.0 | 0 | 0% | 4 |
| sample.TrackFire 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 264 rounds): 163127 melee ticks, 80968 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 40 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 40 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 47487 sent, 41903 reached their opponent, 10095 virtual hits (24.1% of those reached).

## Melee bench: F15

hadur117.Hadur 3.27ln against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 324 over 8 battles (40.5 per battle, most in one battle 48). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.3 | 89.3 | 186 / 280 | 1.96 | 20.1% | 44287 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27ln | 1.0 | 20.1% | 186 |
| kawigi.micro.Shiz 1.1 | 2.5 | 13.7% | 24 |
| mld.DustBunny 3.8 | 3.3 | 12.9% | 8 |
| emp.Yngwie 1.11 | 3.3 | 12.7% | 39 |
| kawigi.robot.Girl 1.2 | 5.5 | 9.4% | 15 |
| cb.nano.Insomnia 1.0 | 5.5 | 9.8% | 8 |
| Grystrion.TrackerWO 1.0 | 7.4 | 6.6% | 0 |
| lambdaxy.TBot 0.1 | 7.6 | 6.1% | 0 |
| divineomega.TrialBot 0.003 | 9.5 | 4.3% | 0 |
| com.cgarias.rc.AdvancedTrackerII 1.0 | 9.5 | 4.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.8 | 91.7 | 28 / 35 | 5309 |
| 2 | 1 | 71.1 | 89.8 | 24 / 35 | 5741 |
| 3 | 1 | 71.1 | 89.8 | 25 / 35 | 5874 |
| 4 | 1 | 69.9 | 87.6 | 21 / 35 | 5496 |
| 5 | 1 | 71.5 | 93.0 | 28 / 35 | 5805 |
| 6 | 1 | 69.6 | 87.6 | 19 / 35 | 5396 |
| 7 | 1 | 69.7 | 87.6 | 20 / 35 | 5415 |
| 8 | 1 | 69.2 | 87.3 | 21 / 35 | 5251 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| emp.Yngwie 1.11 | 76 | 88% |
| kawigi.micro.Shiz 1.1 | 56 | 93% |
| mld.DustBunny 3.8 | 38 | 97% |
| kawigi.robot.Girl 1.2 | 23 | 83% |
| cb.nano.Insomnia 1.0 | 11 | 91% |
| divineomega.TrialBot 0.003 | 1 | 100% |

Hadur died in 95 of 280 rounds, at a mean tick of 854. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| emp.Yngwie 1.11 | 30 | 32% | 117 |
| cb.nano.Insomnia 1.0 | 18 | 19% | 21 |
| kawigi.robot.Girl 1.2 | 17 | 18% | 29 |
| mld.DustBunny 3.8 | 15 | 16% | 53 |
| kawigi.micro.Shiz 1.1 | 13 | 14% | 46 |
| divineomega.TrialBot 0.003 | 1 | 1% | 7 |
| Grystrion.TrackerWO 1.0 | 1 | 1% | 4 |
| lambdaxy.TBot 0.1 | 0 | 0% | 3 |

Posture (Hadur's M records, 266 rounds): 216156 melee ticks, 73963 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 56 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 56 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 68930 sent, 62368 reached their opponent, 9400 virtual hits (15.1% of those reached).

## Melee bench: F16

hadur117.Hadur 3.27ln against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 314 over 8 battles (39.3 per battle, most in one battle 50). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.3 | 90.7 | 182 / 280 | 1.84 | 20.7% | 48835 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27ln | 1.0 | 20.7% | 182 |
| gh.Griezel 0.5.2 | 2.0 | 16.4% | 60 |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 3.0 | 13.4% | 3 |
| techdude.forest.FlamingForest 1.1 | 4.5 | 10.4% | 24 |
| bvh.fnr.Fenrir 0.36l | 5.1 | 9.1% | 1 |
| tvv.nano.Polaris 1.2 | 5.5 | 8.7% | 7 |
| stelo.IntrinsicVolatility 1.4 | 6.9 | 7.2% | 2 |
| repositorio.NanoStep 1.0 | 8.4 | 5.1% | 0 |
| asd.Cthulhu 1.3 | 9.0 | 4.8% | 0 |
| divineomega.DivineBot 1.9.4.5 | 9.6 | 4.2% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.3 | 93.7 | 24 / 35 | 6541 |
| 2 | 1 | 71.3 | 91.4 | 22 / 35 | 6113 |
| 3 | 1 | 72.1 | 94.6 | 26 / 35 | 5972 |
| 4 | 1 | 69.3 | 86.0 | 18 / 35 | 5660 |
| 5 | 1 | 72.9 | 94.9 | 27 / 35 | 6498 |
| 6 | 1 | 70.8 | 89.2 | 23 / 35 | 5988 |
| 7 | 1 | 69.8 | 86.3 | 20 / 35 | 5830 |
| 8 | 1 | 71.5 | 89.5 | 22 / 35 | 6233 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| gh.Griezel 0.5.2 | 120 | 78% |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 37 | 100% |
| techdude.forest.FlamingForest 1.1 | 35 | 80% |
| bvh.fnr.Fenrir 0.36l | 9 | 100% |
| tvv.nano.Polaris 1.2 | 8 | 88% |
| stelo.IntrinsicVolatility 1.4 | 6 | 83% |
| divineomega.DivineBot 1.9.4.5 | 2 | 100% |

Hadur died in 99 of 280 rounds, at a mean tick of 1063. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| gh.Griezel 0.5.2 | 35 | 35% | 124 |
| bvh.fnr.Fenrir 0.36l | 19 | 19% | 29 |
| techdude.forest.FlamingForest 1.1 | 17 | 17% | 52 |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 16 | 16% | 38 |
| asd.Cthulhu 1.3 | 4 | 4% | 6 |
| stelo.IntrinsicVolatility 1.4 | 3 | 3% | 12 |
| tvv.nano.Polaris 1.2 | 3 | 3% | 7 |
| divineomega.DivineBot 1.9.4.5 | 1 | 1% | 7 |
| repositorio.NanoStep 1.0 | 1 | 1% | 5 |

Posture (Hadur's M records, 266 rounds): 235489 melee ticks, 98304 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 40 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 40 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 73739 sent, 67400 reached their opponent, 11117 virtual hits (16.5% of those reached).

## Melee bench: F17

hadur117.Hadur 3.27ln against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 320 over 8 battles (40.0 per battle, most in one battle 51). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.1 | 90.0 | 192 / 280 | 1.90 | 20.6% | 49249 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27ln | 1.0 | 20.6% | 192 |
| et.Predator 1.8 | 2.4 | 13.4% | 20 |
| oog.melee.Mercutio 1.0 | 2.9 | 13.3% | 38 |
| cx.BlestPain 1.41 | 4.0 | 11.5% | 18 |
| ahf.NanoAndrew .4 | 4.8 | 10.2% | 8 |
| maribo.melee.BMV 0.1 | 6.4 | 8.8% | 0 |
| nic.Nicator 2.4 | 6.6 | 8.6% | 3 |
| edu.otg.spr.TheTeacher 1.2 | 8.3 | 5.9% | 1 |
| tex.Longbot 0.4 | 8.8 | 5.2% | 0 |
| goblin.Bender 2.4 | 10.0 | 2.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.3 | 95.2 | 27 / 35 | 6163 |
| 2 | 1 | 71.6 | 91.1 | 23 / 35 | 6231 |
| 3 | 1 | 70.9 | 88.3 | 24 / 35 | 6299 |
| 4 | 1 | 66.6 | 74.6 | 16 / 35 | 5530 |
| 5 | 1 | 72.8 | 94.3 | 28 / 35 | 6736 |
| 6 | 1 | 70.7 | 91.7 | 21 / 35 | 5827 |
| 7 | 1 | 71.9 | 92.7 | 27 / 35 | 6238 |
| 8 | 1 | 71.7 | 91.7 | 26 / 35 | 6225 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| et.Predator 1.8 | 75 | 89% |
| oog.melee.Mercutio 1.0 | 70 | 84% |
| cx.BlestPain 1.41 | 48 | 85% |
| ahf.NanoAndrew .4 | 11 | 100% |
| maribo.melee.BMV 0.1 | 6 | 100% |
| nic.Nicator 2.4 | 5 | 100% |
| edu.otg.spr.TheTeacher 1.2 | 2 | 100% |
| tex.Longbot 0.4 | 1 | 100% |

Hadur died in 88 of 280 rounds, at a mean tick of 895. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| oog.melee.Mercutio 1.0 | 25 | 28% | 77 |
| et.Predator 1.8 | 21 | 24% | 75 |
| cx.BlestPain 1.41 | 20 | 23% | 71 |
| ahf.NanoAndrew .4 | 10 | 11% | 22 |
| nic.Nicator 2.4 | 4 | 5% | 12 |
| tex.Longbot 0.4 | 4 | 5% | 5 |
| maribo.melee.BMV 0.1 | 3 | 3% | 13 |
| edu.otg.spr.TheTeacher 1.2 | 1 | 1% | 5 |

Posture (Hadur's M records, 266 rounds): 213279 melee ticks, 129616 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 42 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 42 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 68019 sent, 61546 reached their opponent, 12389 virtual hits (20.1% of those reached).

## Melee bench: F18

hadur117.Hadur 3.27ln against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 388 over 8 battles (48.5 per battle, most in one battle 59). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.8 | 92.3 | 217 / 280 | 1.61 | 22.8% | 40908 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27ln | 1.0 | 22.8% | 217 |
| agd.Mooserwirt2 2.7 | 2.1 | 14.2% | 29 |
| uji.DBH 1.1 | 3.4 | 12.2% | 9 |
| spinnercat.Robovirus 2.718 | 5.0 | 10.3% | 6 |
| sigterm.Sigterm 1.0 | 5.0 | 10.1% | 7 |
| ratosh.Nobo 0.21 | 5.6 | 9.2% | 4 |
| kawigi.mini.Fhqwhgads 1.1 | 5.9 | 9.0% | 4 |
| stelo.WangRobot 1.0 | 8.4 | 6.4% | 3 |
| WarfaJibril.Jibril_Warfa_Andromeda 1.11 | 8.6 | 5.7% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.0 | 89.3 | 25 / 35 | 5048 |
| 2 | 1 | 70.0 | 90.4 | 26 / 35 | 5002 |
| 3 | 1 | 70.5 | 92.5 | 28 / 35 | 4871 |
| 4 | 1 | 71.8 | 95.4 | 30 / 35 | 5300 |
| 5 | 1 | 69.8 | 89.6 | 24 / 35 | 5096 |
| 6 | 1 | 70.4 | 91.1 | 25 / 35 | 5070 |
| 7 | 1 | 71.4 | 94.6 | 29 / 35 | 5104 |
| 8 | 1 | 72.3 | 95.7 | 30 / 35 | 5417 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| agd.Mooserwirt2 2.7 | 63 | 89% |
| uji.DBH 1.1 | 62 | 92% |
| sigterm.Sigterm 1.0 | 42 | 98% |
| spinnercat.Robovirus 2.718 | 19 | 89% |
| ratosh.Nobo 0.21 | 18 | 100% |
| stelo.WangRobot 1.0 | 17 | 94% |
| kawigi.mini.Fhqwhgads 1.1 | 12 | 92% |
| WarfaJibril.Jibril_Warfa_Andromeda 1.11 | 1 | 100% |

Hadur died in 63 of 280 rounds, at a mean tick of 736. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| agd.Mooserwirt2 2.7 | 16 | 25% | 66 |
| uji.DBH 1.1 | 9 | 14% | 62 |
| sigterm.Sigterm 1.0 | 8 | 13% | 47 |
| ratosh.Nobo 0.21 | 8 | 13% | 18 |
| WarfaJibril.Jibril_Warfa_Andromeda 1.11 | 7 | 11% | 11 |
| stelo.WangRobot 1.0 | 6 | 10% | 19 |
| spinnercat.Robovirus 2.718 | 5 | 8% | 28 |
| kawigi.mini.Fhqwhgads 1.1 | 4 | 6% | 25 |

Posture (Hadur's M records, 265 rounds): 170025 melee ticks, 66490 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 49 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 49 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 52129 sent, 46187 reached their opponent, 9933 virtual hits (21.5% of those reached).

## Melee bench: F19

hadur117.Hadur 3.27ln against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 323 over 8 battles (40.4 per battle, most in one battle 47). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.0 | 98.2 | 265 / 280 | 1.16 | 22.9% | 52766 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27ln | 1.0 | 22.9% | 265 |
| davidalves.net.DuelistMiniMelee 1.2 | 2.0 | 14.5% | 5 |
| krillr.mini.JointStrike 2.0.0 | 3.6 | 11.5% | 0 |
| mld.Infinity 2.2 | 3.8 | 11.5% | 6 |
| erdnis.Rover 0.3 | 4.6 | 10.9% | 2 |
| patson.PatsonTestBot 1.0 | 6.3 | 8.3% | 0 |
| mbh.Mbh 0.1 | 7.0 | 7.4% | 0 |
| pac.ABC 2.1 | 7.9 | 6.3% | 2 |
| pbg.R2D2 1.0 | 8.9 | 5.6% | 0 |
| pedersen.Moron 2.0 | 10.0 | 1.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.4 | 99.4 | 34 / 35 | 6592 |
| 2 | 1 | 74.5 | 100.0 | 35 / 35 | 6653 |
| 3 | 1 | 73.5 | 96.5 | 32 / 35 | 6426 |
| 4 | 1 | 73.5 | 98.4 | 33 / 35 | 6191 |
| 5 | 1 | 74.0 | 99.7 | 34 / 35 | 6386 |
| 6 | 1 | 75.0 | 98.7 | 34 / 35 | 7190 |
| 7 | 1 | 73.0 | 93.7 | 30 / 35 | 6573 |
| 8 | 1 | 74.1 | 99.0 | 33 / 35 | 6755 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| davidalves.net.DuelistMiniMelee 1.2 | 161 | 98% |
| krillr.mini.JointStrike 2.0.0 | 31 | 100% |
| mld.Infinity 2.2 | 30 | 100% |
| erdnis.Rover 0.3 | 21 | 95% |
| patson.PatsonTestBot 1.0 | 13 | 100% |
| pac.ABC 2.1 | 8 | 100% |
| mbh.Mbh 0.1 | 5 | 100% |

Hadur died in 16 of 280 rounds, at a mean tick of 835. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| davidalves.net.DuelistMiniMelee 1.2 | 7 | 44% | 87 |
| erdnis.Rover 0.3 | 5 | 31% | 36 |
| krillr.mini.JointStrike 2.0.0 | 1 | 6% | 43 |
| mld.Infinity 2.2 | 1 | 6% | 30 |
| mbh.Mbh 0.1 | 1 | 6% | 23 |
| pac.ABC 2.1 | 1 | 6% | 9 |
| patson.PatsonTestBot 1.0 | 0 | 0% | 29 |
| pbg.R2D2 1.0 | 0 | 0% | 16 |

Posture (Hadur's M records, 263 rounds): 164572 melee ticks, 56272 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 48 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (263 rounds): longest scan gap while four or more were alive 48 ticks (263 rounds over 8); rounds whose longest gap at any count was over 8: 263; robots dropped as dead without a death event: 2.

Targeting waves (263 rounds): 54216 sent, 47867 reached their opponent, 10519 virtual hits (22.0% of those reached).

## Melee bench: F20

hadur117.Hadur 3.27ln against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 254 over 8 battles (31.8 per battle, most in one battle 43). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.2 | 93.8 | 203 / 280 | 1.56 | 21.7% | 50921 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27ln | 1.0 | 21.7% | 203 |
| trm.Wrekt 1.1.6.f | 2.0 | 15.3% | 34 |
| fwb.Nine 1.0.1 | 3.5 | 11.7% | 17 |
| catcat20.Rabbit 0.001 | 3.8 | 11.1% | 23 |
| nz.jdc.nano.GridFu 1.0 | 5.0 | 9.6% | 1 |
| m3thos.mini.Eva01 0.5.5 | 5.8 | 8.6% | 2 |
| bayen.nut.Squirrel 1.615 | 7.6 | 6.6% | 0 |
| djdjdj.NanoSkunk10 1.0 | 8.0 | 6.0% | 0 |
| ntc.ControlledChaos 1.1.4 | 8.4 | 5.7% | 0 |
| sample.MyFirstJuniorRobot 1.0 | 10.0 | 3.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.0 | 97.8 | 31 / 35 | 7005 |
| 2 | 1 | 72.1 | 91.1 | 26 / 35 | 6478 |
| 3 | 1 | 72.4 | 94.0 | 24 / 35 | 6478 |
| 4 | 1 | 72.3 | 94.0 | 23 / 35 | 6403 |
| 5 | 1 | 71.9 | 93.7 | 26 / 35 | 6075 |
| 6 | 1 | 70.6 | 88.3 | 20 / 35 | 6035 |
| 7 | 1 | 72.4 | 96.2 | 27 / 35 | 6266 |
| 8 | 1 | 72.2 | 95.2 | 26 / 35 | 6181 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| trm.Wrekt 1.1.6.f | 110 | 81% |
| fwb.Nine 1.0.1 | 63 | 97% |
| catcat20.Rabbit 0.001 | 41 | 73% |
| nz.jdc.nano.GridFu 1.0 | 13 | 100% |
| m3thos.mini.Eva01 0.5.5 | 6 | 83% |
| djdjdj.NanoSkunk10 1.0 | 3 | 100% |
| bayen.nut.Squirrel 1.615 | 2 | 100% |

Hadur died in 77 of 280 rounds, at a mean tick of 1033. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| trm.Wrekt 1.1.6.f | 36 | 47% | 112 |
| catcat20.Rabbit 0.001 | 20 | 26% | 58 |
| fwb.Nine 1.0.1 | 12 | 16% | 46 |
| nz.jdc.nano.GridFu 1.0 | 3 | 4% | 24 |
| djdjdj.NanoSkunk10 1.0 | 3 | 4% | 9 |
| m3thos.mini.Eva01 0.5.5 | 2 | 3% | 10 |
| bayen.nut.Squirrel 1.615 | 1 | 1% | 14 |
| sample.MyFirstJuniorRobot 1.0 | 0 | 0% | 3 |
| ntc.ControlledChaos 1.1.4 | 0 | 0% | 3 |

Posture (Hadur's M records, 265 rounds): 222050 melee ticks, 82746 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 42 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 42 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 67394 sent, 60740 reached their opponent, 12266 virtual hits (20.2% of those reached).

## Melee bench: F21

hadur117.Hadur 3.27ln against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 207 over 8 battles (25.9 per battle, most in one battle 31). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.4 | 95.1 | 220 / 280 | 1.44 | 21.6% | 48579 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27ln | 1.0 | 21.6% | 220 |
| eem.EvBot v4.6.16 | 2.0 | 16.0% | 47 |
| dummy.mini.Scimitar 1.01 | 3.0 | 13.8% | 8 |
| cf.RiO.RiOx 4.2.1 | 4.0 | 11.5% | 3 |
| eld.Hmm 1.0 | 5.0 | 8.2% | 2 |
| oa.weak.BotherBot 0.1 | 6.3 | 7.1% | 0 |
| fire219.CatBot 1.0 | 7.4 | 6.3% | 0 |
| PSW.Relentless 0.1 | 7.9 | 6.0% | 0 |
| el.JumpShoot 0.2 | 8.9 | 5.4% | 0 |
| arthord.MannyPacquiao Beta | 9.6 | 4.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.1 | 94.6 | 27 / 35 | 6036 |
| 2 | 1 | 72.2 | 96.5 | 28 / 35 | 5902 |
| 3 | 1 | 72.3 | 94.3 | 28 / 35 | 6028 |
| 4 | 1 | 73.0 | 95.6 | 25 / 35 | 6419 |
| 5 | 1 | 73.3 | 98.4 | 31 / 35 | 6253 |
| 6 | 1 | 72.1 | 94.9 | 27 / 35 | 5771 |
| 7 | 1 | 73.4 | 96.5 | 30 / 35 | 6519 |
| 8 | 1 | 70.8 | 90.2 | 24 / 35 | 5651 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.EvBot v4.6.16 | 170 | 87% |
| dummy.mini.Scimitar 1.01 | 37 | 89% |
| cf.RiO.RiOx 4.2.1 | 29 | 100% |
| oa.weak.BotherBot 0.1 | 4 | 100% |
| eld.Hmm 1.0 | 3 | 100% |
| el.JumpShoot 0.2 | 2 | 100% |
| arthord.MannyPacquiao Beta | 1 | 100% |

Hadur died in 60 of 280 rounds, at a mean tick of 1110. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.EvBot v4.6.16 | 36 | 60% | 145 |
| dummy.mini.Scimitar 1.01 | 12 | 20% | 58 |
| cf.RiO.RiOx 4.2.1 | 6 | 10% | 36 |
| PSW.Relentless 0.1 | 3 | 5% | 3 |
| eld.Hmm 1.0 | 2 | 3% | 25 |
| el.JumpShoot 0.2 | 1 | 2% | 1 |
| oa.weak.BotherBot 0.1 | 0 | 0% | 6 |
| arthord.MannyPacquiao Beta | 0 | 0% | 3 |
| fire219.CatBot 1.0 | 0 | 0% | 2 |

Posture (Hadur's M records, 264 rounds): 230440 melee ticks, 112754 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 52 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 52 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 65352 sent, 59013 reached their opponent, 9296 virtual hits (15.8% of those reached).

## Melee bench: F22

hadur117.Hadur 3.27ln against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 285 over 8 battles (35.6 per battle, most in one battle 46). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.4 | 89.3 | 157 / 280 | 1.86 | 21.0% | 37713 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27ln | 1.0 | 21.0% | 157 |
| pe.SandboxDT 2.71m | 2.3 | 16.8% | 60 |
| kvk.HebusLeTroll 0.35 | 3.0 | 15.1% | 36 |
| jlm.javaDisturbance 0.59 | 3.8 | 13.4% | 21 |
| bigpete.Stewie 1.0 | 5.0 | 10.8% | 4 |
| tad.Dalek98 0.98 | 6.8 | 6.4% | 1 |
| yk.JahRoslav 1.1 | 7.1 | 6.1% | 0 |
| gg.Squaraus 0.6 | 7.5 | 5.7% | 0 |
| pbg.NinjaX 1.2 | 8.6 | 4.7% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.5 | 90.7 | 18 / 35 | 4540 |
| 2 | 1 | 69.6 | 87.5 | 22 / 35 | 5036 |
| 3 | 1 | 68.9 | 88.6 | 19 / 35 | 4454 |
| 4 | 1 | 69.7 | 90.4 | 20 / 35 | 4793 |
| 5 | 1 | 68.9 | 88.2 | 19 / 35 | 4587 |
| 6 | 1 | 69.6 | 90.7 | 20 / 35 | 4556 |
| 7 | 1 | 69.2 | 88.6 | 19 / 35 | 4939 |
| 8 | 1 | 69.7 | 89.6 | 20 / 35 | 4808 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| pe.SandboxDT 2.71m | 89 | 64% |
| kvk.HebusLeTroll 0.35 | 55 | 65% |
| jlm.javaDisturbance 0.59 | 55 | 85% |
| bigpete.Stewie 1.0 | 14 | 100% |
| pbg.NinjaX 1.2 | 2 | 100% |
| tad.Dalek98 0.98 | 1 | 100% |

Hadur died in 123 of 280 rounds, at a mean tick of 936. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pe.SandboxDT 2.71m | 50 | 41% | 108 |
| kvk.HebusLeTroll 0.35 | 34 | 28% | 60 |
| jlm.javaDisturbance 0.59 | 28 | 23% | 76 |
| bigpete.Stewie 1.0 | 7 | 6% | 19 |
| yk.JahRoslav 1.1 | 3 | 2% | 6 |
| tad.Dalek98 0.98 | 1 | 1% | 1 |
| pbg.NinjaX 1.2 | 0 | 0% | 4 |
| gg.Squaraus 0.6 | 0 | 0% | 1 |

Posture (Hadur's M records, 266 rounds): 203853 melee ticks, 72813 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 40 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 33 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 59335 sent, 53552 reached their opponent, 7056 virtual hits (13.2% of those reached).

## Melee bench: F23

hadur117.Hadur 3.27ln against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 261 over 8 battles (32.6 per battle, most in one battle 40). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.9 | 97.4 | 244 / 280 | 1.23 | 22.6% | 52312 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27ln | 1.0 | 22.6% | 244 |
| pe.SandboxLump 1.52 | 2.0 | 16.5% | 29 |
| cre.Karolos 0.32 | 3.0 | 13.5% | 4 |
| stelo.AreaTargetingBot 1.1 | 4.6 | 9.4% | 0 |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 5.5 | 8.7% | 0 |
| stelo.RamTrackSurfer 1.2 | 5.5 | 8.9% | 2 |
| cw.megas.Blade 0.8 | 6.8 | 8.2% | 1 |
| sample.Walls 1.0 | 7.6 | 7.5% | 0 |
| cli.WasteOfAmmo 1.0 | 9.4 | 2.4% | 0 |
| rrh.Iwillfindyou 2.0 | 9.6 | 2.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.8 | 95.6 | 28 / 35 | 6739 |
| 2 | 1 | 73.9 | 97.5 | 30 / 35 | 6362 |
| 3 | 1 | 74.0 | 98.4 | 32 / 35 | 6457 |
| 4 | 1 | 74.1 | 97.8 | 32 / 35 | 6474 |
| 5 | 1 | 73.9 | 98.1 | 31 / 35 | 6520 |
| 6 | 1 | 74.0 | 98.1 | 30 / 35 | 6645 |
| 7 | 1 | 73.6 | 96.8 | 29 / 35 | 6648 |
| 8 | 1 | 74.2 | 97.1 | 32 / 35 | 6467 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| pe.SandboxLump 1.52 | 152 | 91% |
| cre.Karolos 0.32 | 62 | 97% |
| stelo.RamTrackSurfer 1.2 | 16 | 94% |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 12 | 100% |
| stelo.AreaTargetingBot 1.1 | 6 | 100% |
| cw.megas.Blade 0.8 | 6 | 100% |
| sample.Walls 1.0 | 6 | 100% |
| rrh.Iwillfindyou 2.0 | 1 | 100% |

Hadur died in 36 of 280 rounds, at a mean tick of 869. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pe.SandboxLump 1.52 | 21 | 58% | 132 |
| cre.Karolos 0.32 | 9 | 25% | 72 |
| stelo.RamTrackSurfer 1.2 | 3 | 8% | 20 |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 1 | 3% | 18 |
| stelo.AreaTargetingBot 1.1 | 1 | 3% | 13 |
| cw.megas.Blade 0.8 | 1 | 3% | 10 |
| rrh.Iwillfindyou 2.0 | 0 | 0% | 3 |
| sample.Walls 1.0 | 0 | 0% | 3 |

Posture (Hadur's M records, 264 rounds): 162816 melee ticks, 70039 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 65 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 65 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 49439 sent, 42788 reached their opponent, 11902 virtual hits (27.8% of those reached).

## Melee bench: F24

hadur117.Hadur 3.27ln against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 290 over 8 battles (36.3 per battle, most in one battle 44). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.6 | 83.0 | 134 / 280 | 2.53 | 17.4% | 34442 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27ln | 1.0 | 17.4% | 134 |
| rz.GlowBlowMelee 1.4 | 2.5 | 13.7% | 35 |
| florent.XSeries.X2 0.12 | 3.5 | 12.5% | 38 |
| davidalves.Phoenix 0.54 | 3.6 | 12.7% | 42 |
| pedersen.Ugluk 1.1.1 | 4.5 | 11.8% | 27 |
| oog.melee.Corsair 1.0 | 5.9 | 9.9% | 3 |
| stelo.SoJNanoMelee 1.1 | 7.1 | 6.8% | 1 |
| lunchie.Lunchbox 0.93 | 8.1 | 5.6% | 1 |
| as.FrankTheTank 1.3 | 9.1 | 5.1% | 0 |
| evd.X1 0.01 | 9.6 | 4.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 66.0 | 82.2 | 14 / 35 | 4189 |
| 2 | 1 | 66.6 | 81.6 | 20 / 35 | 4188 |
| 3 | 1 | 64.7 | 77.8 | 14 / 35 | 3939 |
| 4 | 1 | 68.8 | 89.5 | 20 / 35 | 4636 |
| 5 | 1 | 67.6 | 86.3 | 19 / 35 | 4563 |
| 6 | 1 | 66.4 | 83.5 | 16 / 35 | 4252 |
| 7 | 1 | 66.9 | 81.6 | 16 / 35 | 4593 |
| 8 | 1 | 65.9 | 81.3 | 15 / 35 | 4082 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rz.GlowBlowMelee 1.4 | 49 | 92% |
| davidalves.Phoenix 0.54 | 39 | 74% |
| pedersen.Ugluk 1.1.1 | 31 | 68% |
| florent.XSeries.X2 0.12 | 31 | 55% |
| oog.melee.Corsair 1.0 | 16 | 88% |
| stelo.SoJNanoMelee 1.1 | 4 | 100% |
| as.FrankTheTank 1.3 | 3 | 100% |
| lunchie.Lunchbox 0.93 | 2 | 50% |

Hadur died in 147 of 280 rounds, at a mean tick of 704. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| florent.XSeries.X2 0.12 | 38 | 26% | 58 |
| pedersen.Ugluk 1.1.1 | 29 | 20% | 45 |
| davidalves.Phoenix 0.54 | 27 | 18% | 55 |
| rz.GlowBlowMelee 1.4 | 23 | 16% | 61 |
| oog.melee.Corsair 1.0 | 17 | 12% | 39 |
| evd.X1 0.01 | 4 | 3% | 5 |
| lunchie.Lunchbox 0.93 | 4 | 3% | 5 |
| stelo.SoJNanoMelee 1.1 | 3 | 2% | 8 |
| as.FrankTheTank 1.3 | 1 | 1% | 3 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 269 rounds): 179375 melee ticks, 56951 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 40 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (269 rounds): longest scan gap while four or more were alive 40 ticks (269 rounds over 8); rounds whose longest gap at any count was over 8: 269; robots dropped as dead without a death event: 0.

Targeting waves (269 rounds): 59178 sent, 52294 reached their opponent, 9152 virtual hits (17.5% of those reached).

## Melee bench: F25

hadur117.Hadur 3.27ln against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 331 over 8 battles (41.4 per battle, most in one battle 47). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.2 | 89.7 | 195 / 280 | 1.93 | 19.4% | 34740 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27ln | 1.0 | 19.4% | 195 |
| voidious.mini.BrokenSword 2.0.3 | 2.3 | 13.5% | 21 |
| voidious.micro.BlitzBat 1.05 | 3.3 | 12.5% | 7 |
| jdw.Hurricane 1.4 | 3.5 | 12.2% | 29 |
| gre.svman4.Morfeas 1.4.1 | 5.4 | 9.4% | 11 |
| ds.Oo 2.2 | 5.6 | 8.6% | 7 |
| awesomeness.Elite 1.0 | 7.6 | 7.1% | 5 |
| adt.Ar2 1.1 | 8.0 | 6.5% | 1 |
| gjr.Cephalosporin 0.1 | 8.4 | 6.4% | 4 |
| amk.ChumbaMini 0.2 | 10.0 | 4.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 67.2 | 83.5 | 21 / 35 | 4022 |
| 2 | 1 | 67.7 | 83.8 | 21 / 35 | 4344 |
| 3 | 1 | 69.7 | 91.4 | 26 / 35 | 4269 |
| 4 | 1 | 70.7 | 94.0 | 27 / 35 | 4641 |
| 5 | 1 | 68.9 | 89.8 | 26 / 35 | 4145 |
| 6 | 1 | 70.5 | 92.4 | 27 / 35 | 4742 |
| 7 | 1 | 69.0 | 90.5 | 22 / 35 | 4139 |
| 8 | 1 | 70.1 | 92.1 | 25 / 35 | 4438 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| voidious.mini.BrokenSword 2.0.3 | 68 | 90% |
| voidious.micro.BlitzBat 1.05 | 50 | 98% |
| jdw.Hurricane 1.4 | 48 | 81% |
| gre.svman4.Morfeas 1.4.1 | 16 | 81% |
| ds.Oo 2.2 | 15 | 87% |
| gjr.Cephalosporin 0.1 | 7 | 86% |
| adt.Ar2 1.1 | 6 | 100% |
| awesomeness.Elite 1.0 | 4 | 100% |
| amk.ChumbaMini 0.2 | 4 | 100% |

Hadur died in 85 of 280 rounds, at a mean tick of 638. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| jdw.Hurricane 1.4 | 23 | 27% | 56 |
| voidious.mini.BrokenSword 2.0.3 | 15 | 18% | 62 |
| voidious.micro.BlitzBat 1.05 | 13 | 15% | 50 |
| ds.Oo 2.2 | 13 | 15% | 32 |
| gre.svman4.Morfeas 1.4.1 | 9 | 11% | 36 |
| awesomeness.Elite 1.0 | 5 | 6% | 15 |
| gjr.Cephalosporin 0.1 | 4 | 5% | 13 |
| adt.Ar2 1.1 | 3 | 4% | 13 |
| amk.ChumbaMini 0.2 | 0 | 0% | 3 |

Posture (Hadur's M records, 266 rounds): 167025 melee ticks, 38353 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 38 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 38 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 57697 sent, 51315 reached their opponent, 8109 virtual hits (15.8% of those reached).

## Melee bench: F26

hadur117.Hadur 3.27ln against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 358 over 8 battles (44.8 per battle, most in one battle 53). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.9 | 93.8 | 204 / 280 | 1.56 | 21.8% | 55291 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27ln | 1.0 | 21.8% | 204 |
| ak.Fermat 2.0 | 2.3 | 14.3% | 33 |
| shu.nitro.LENIN .T34 | 3.1 | 12.7% | 21 |
| lrem.Spectre 0.4.4 | 3.6 | 12.4% | 14 |
| js.PinBall 1.6 | 5.3 | 10.4% | 2 |
| jaybot.adv.bots.JayBot 2.0 | 6.0 | 9.0% | 3 |
| gh.mini.GrubbmOne 1.0 | 6.8 | 7.8% | 2 |
| fullsail.LaxativeTeaTwo 1.0 | 8.0 | 6.5% | 2 |
| sample.SpinBot 1.0 | 9.0 | 3.9% | 0 |
| logiblocs.SittingDroid 1.0 | 10.0 | 1.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.5 | 93.7 | 23 / 35 | 6749 |
| 2 | 1 | 72.7 | 94.0 | 24 / 35 | 6965 |
| 3 | 1 | 73.2 | 94.0 | 27 / 35 | 7064 |
| 4 | 1 | 72.1 | 93.0 | 23 / 35 | 6372 |
| 5 | 1 | 73.4 | 94.9 | 28 / 35 | 7152 |
| 6 | 1 | 74.0 | 94.9 | 26 / 35 | 7420 |
| 7 | 1 | 72.6 | 89.5 | 27 / 35 | 7154 |
| 8 | 1 | 73.0 | 96.2 | 26 / 35 | 6415 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| ak.Fermat 2.0 | 84 | 74% |
| shu.nitro.LENIN .T34 | 71 | 89% |
| lrem.Spectre 0.4.4 | 56 | 91% |
| js.PinBall 1.6 | 14 | 100% |
| jaybot.adv.bots.JayBot 2.0 | 10 | 90% |
| gh.mini.GrubbmOne 1.0 | 3 | 100% |
| fullsail.LaxativeTeaTwo 1.0 | 2 | 100% |

Hadur died in 76 of 280 rounds, at a mean tick of 923. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| ak.Fermat 2.0 | 33 | 43% | 91 |
| shu.nitro.LENIN .T34 | 18 | 24% | 90 |
| lrem.Spectre 0.4.4 | 13 | 17% | 53 |
| js.PinBall 1.6 | 6 | 8% | 17 |
| jaybot.adv.bots.JayBot 2.0 | 5 | 7% | 15 |
| sample.SpinBot 1.0 | 1 | 1% | 2 |
| gh.mini.GrubbmOne 1.0 | 0 | 0% | 9 |
| fullsail.LaxativeTeaTwo 1.0 | 0 | 0% | 2 |

Posture (Hadur's M records, 265 rounds): 211404 melee ticks, 61936 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 31 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 31 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 65662 sent, 59002 reached their opponent, 13433 virtual hits (22.8% of those reached).

## Melee bench: F27

hadur117.Hadur 3.27ln against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 320 over 8 battles (40.0 per battle, most in one battle 54). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.8 | 86.1 | 210 / 280 | 2.25 | 20.1% | 46224 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27ln | 1.0 | 20.1% | 210 |
| mk.Alpha 0.2.1 | 2.3 | 13.2% | 37 |
| EH.Eagle 1.0.6 | 2.9 | 11.2% | 8 |
| techdude.kombat.FlamingKombat 1.5 | 5.0 | 9.3% | 2 |
| wee.Gem 1.8.4 | 5.1 | 9.4% | 14 |
| sheldor.melee.nano.TestMelee 0.1 | 6.5 | 8.9% | 5 |
| throxbot.ThroxBot 0.1 | 6.9 | 8.4% | 1 |
| joe.ADinosaur 1.0 | 6.9 | 8.4% | 2 |
| caimano.Furia_Ceca 0.22 | 8.6 | 6.9% | 1 |
| cs.Grudge 1.0 | 9.9 | 4.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.9 | 95.9 | 30 / 35 | 5603 |
| 2 | 1 | 70.7 | 93.7 | 29 / 35 | 5466 |
| 3 | 1 | 68.8 | 78.4 | 23 / 35 | 6063 |
| 4 | 1 | 71.8 | 91.4 | 29 / 35 | 6281 |
| 5 | 1 | 67.5 | 74.3 | 21 / 35 | 5912 |
| 6 | 1 | 72.4 | 96.8 | 33 / 35 | 5938 |
| 7 | 1 | 70.6 | 91.4 | 29 / 35 | 5494 |
| 8 | 1 | 64.6 | 66.7 | 16 / 35 | 5467 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| mk.Alpha 0.2.1 | 105 | 96% |
| EH.Eagle 1.0.6 | 41 | 98% |
| throxbot.ThroxBot 0.1 | 24 | 100% |
| techdude.kombat.FlamingKombat 1.5 | 18 | 100% |
| wee.Gem 1.8.4 | 11 | 91% |
| sheldor.melee.nano.TestMelee 0.1 | 8 | 100% |
| caimano.Furia_Ceca 0.22 | 5 | 80% |
| joe.ADinosaur 1.0 | 5 | 100% |

Hadur died in 70 of 280 rounds, at a mean tick of 483. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| mk.Alpha 0.2.1 | 13 | 19% | 90 |
| cs.Grudge 1.0 | 13 | 19% | 14 |
| EH.Eagle 1.0.6 | 11 | 16% | 62 |
| joe.ADinosaur 1.0 | 11 | 16% | 20 |
| caimano.Furia_Ceca 0.22 | 6 | 9% | 13 |
| sheldor.melee.nano.TestMelee 0.1 | 5 | 7% | 24 |
| throxbot.ThroxBot 0.1 | 5 | 7% | 21 |
| wee.Gem 1.8.4 | 5 | 7% | 19 |
| techdude.kombat.FlamingKombat 1.5 | 1 | 1% | 17 |

Posture (Hadur's M records, 266 rounds): 157931 melee ticks, 49739 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 70 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 70 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 51879 sent, 45514 reached their opponent, 11061 virtual hits (24.3% of those reached).

## Melee bench: F28

hadur117.Hadur 3.27ln against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 352 over 8 battles (44.0 per battle, most in one battle 52). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.5 | 90.1 | 190 / 280 | 1.89 | 18.9% | 32816 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27ln | 1.0 | 18.9% | 190 |
| kid.test.NightFox .2 | 2.0 | 14.8% | 34 |
| uji.Antique 1.0 | 3.0 | 12.1% | 31 |
| pfvicm.Sobieski 7.2.3b | 4.6 | 10.0% | 5 |
| qohnil.blot.BlotBot 3.61 | 4.8 | 10.4% | 12 |
| amk.ChumbaWumba 0.3 | 5.9 | 9.0% | 3 |
| ahr.ice.Ice 1.0.2 | 6.8 | 8.1% | 4 |
| matt.advanced.Katana 1.0 | 8.1 | 6.3% | 1 |
| stelo.Lifestealer 1.0 | 9.4 | 5.2% | 0 |
| stelo.PianistNano 1.2 | 9.5 | 5.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.2 | 91.7 | 23 / 35 | 4288 |
| 2 | 1 | 69.0 | 91.1 | 25 / 35 | 4234 |
| 3 | 1 | 67.9 | 87.6 | 25 / 35 | 3879 |
| 4 | 1 | 67.7 | 87.6 | 22 / 35 | 3983 |
| 5 | 1 | 68.2 | 89.8 | 22 / 35 | 3881 |
| 6 | 1 | 70.7 | 97.5 | 29 / 35 | 4397 |
| 7 | 1 | 68.5 | 90.2 | 22 / 35 | 4288 |
| 8 | 1 | 66.6 | 85.4 | 22 / 35 | 3866 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kid.test.NightFox .2 | 99 | 87% |
| uji.Antique 1.0 | 57 | 86% |
| qohnil.blot.BlotBot 3.61 | 20 | 80% |
| amk.ChumbaWumba 0.3 | 14 | 93% |
| pfvicm.Sobieski 7.2.3b | 12 | 92% |
| ahr.ice.Ice 1.0.2 | 9 | 78% |
| matt.advanced.Katana 1.0 | 5 | 100% |
| stelo.PianistNano 1.2 | 3 | 100% |

Hadur died in 90 of 280 rounds, at a mean tick of 702. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| uji.Antique 1.0 | 26 | 29% | 70 |
| kid.test.NightFox .2 | 19 | 21% | 59 |
| pfvicm.Sobieski 7.2.3b | 17 | 19% | 39 |
| qohnil.blot.BlotBot 3.61 | 13 | 14% | 40 |
| amk.ChumbaWumba 0.3 | 8 | 9% | 28 |
| ahr.ice.Ice 1.0.2 | 3 | 3% | 17 |
| stelo.Lifestealer 1.0 | 2 | 2% | 5 |
| matt.advanced.Katana 1.0 | 1 | 1% | 11 |
| stelo.PianistNano 1.2 | 1 | 1% | 7 |

Posture (Hadur's M records, 266 rounds): 171095 melee ticks, 46636 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 47 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 47 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 56835 sent, 50309 reached their opponent, 6816 virtual hits (13.5% of those reached).

## Melee bench: F29

hadur117.Hadur 3.27ln against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 283 over 8 battles (35.4 per battle, most in one battle 51). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.3 | 89.3 | 163 / 280 | 1.96 | 19.7% | 39812 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27ln | 1.0 | 19.7% | 163 |
| deewiant.Anomaly 0.2 | 2.4 | 15.0% | 45 |
| zyx.mega.YersiniaPestis 3.1 | 2.6 | 15.4% | 59 |
| myl.micro.Troodon 1.10 | 4.3 | 11.6% | 3 |
| jok.PheonixM 0.1.2 | 4.8 | 10.6% | 7 |
| ph.melee.ArcherME 0.3 | 6.0 | 8.4% | 0 |
| fullsail.TimbotNoPrediction 1.0 | 7.1 | 5.9% | 0 |
| DBall.Anarchy 0.1 | 8.5 | 5.0% | 1 |
| ap.Frederick 1.1 | 8.6 | 4.9% | 2 |
| jangs.ns51 1.0 | 9.8 | 3.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.9 | 89.5 | 24 / 35 | 4870 |
| 2 | 1 | 70.6 | 90.5 | 19 / 35 | 5127 |
| 3 | 1 | 70.8 | 90.8 | 21 / 35 | 5261 |
| 4 | 1 | 69.6 | 88.6 | 22 / 35 | 4330 |
| 5 | 1 | 69.1 | 87.6 | 18 / 35 | 4688 |
| 6 | 1 | 70.6 | 89.5 | 21 / 35 | 5296 |
| 7 | 1 | 70.1 | 88.3 | 20 / 35 | 5092 |
| 8 | 1 | 70.6 | 89.5 | 18 / 35 | 5148 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| deewiant.Anomaly 0.2 | 93 | 82% |
| zyx.mega.YersiniaPestis 3.1 | 67 | 70% |
| myl.micro.Troodon 1.10 | 25 | 92% |
| jok.PheonixM 0.1.2 | 14 | 79% |
| ph.melee.ArcherME 0.3 | 3 | 100% |
| ap.Frederick 1.1 | 2 | 100% |
| DBall.Anarchy 0.1 | 1 | 100% |

Hadur died in 118 of 280 rounds, at a mean tick of 975. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| zyx.mega.YersiniaPestis 3.1 | 47 | 40% | 107 |
| deewiant.Anomaly 0.2 | 42 | 36% | 103 |
| jok.PheonixM 0.1.2 | 17 | 14% | 30 |
| myl.micro.Troodon 1.10 | 9 | 8% | 29 |
| ph.melee.ArcherME 0.3 | 2 | 2% | 8 |
| fullsail.TimbotNoPrediction 1.0 | 1 | 1% | 2 |
| DBall.Anarchy 0.1 | 0 | 0% | 1 |

Posture (Hadur's M records, 265 rounds): 227859 melee ticks, 87113 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 38 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 38 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 70827 sent, 64346 reached their opponent, 9006 virtual hits (14.0% of those reached).

## Melee bench: F30

hadur117.Hadur 3.27ln against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 284 over 8 battles (35.5 per battle, most in one battle 45). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.3 | 80.6 | 115 / 280 | 2.55 | 18.8% | 35200 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27ln | 1.0 | 18.8% | 115 |
| oog.melee.Capulet 1.2 | 2.8 | 14.9% | 58 |
| darkcanuck.B26354 1.06 | 3.1 | 14.7% | 43 |
| stelo.PastFuture 2.3.2 | 3.1 | 14.6% | 38 |
| intruder.PrairieWolf 2.61 | 5.6 | 9.5% | 11 |
| tripphippy.Alice 1.1 | 6.3 | 8.7% | 6 |
| fowl3628800.LightningBolt 2.6.0 | 7.0 | 8.0% | 9 |
| ntc.Opposite 1.5 | 7.1 | 7.9% | 0 |
| GarmBox.Anger 1.0 | 9.0 | 3.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 67.7 | 85.0 | 18 / 35 | 4311 |
| 2 | 1 | 67.7 | 83.9 | 15 / 35 | 4948 |
| 3 | 1 | 66.5 | 80.7 | 14 / 35 | 4627 |
| 4 | 1 | 64.8 | 75.4 | 12 / 35 | 4240 |
| 5 | 1 | 65.1 | 79.6 | 11 / 35 | 4148 |
| 6 | 1 | 65.5 | 77.9 | 14 / 35 | 4344 |
| 7 | 1 | 65.6 | 79.6 | 14 / 35 | 4291 |
| 8 | 1 | 67.1 | 82.9 | 17 / 35 | 4291 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| oog.melee.Capulet 1.2 | 49 | 55% |
| darkcanuck.B26354 1.06 | 47 | 77% |
| stelo.PastFuture 2.3.2 | 39 | 74% |
| intruder.PrairieWolf 2.61 | 14 | 71% |
| fowl3628800.LightningBolt 2.6.0 | 10 | 80% |
| tripphippy.Alice 1.1 | 6 | 67% |
| ntc.Opposite 1.5 | 1 | 100% |

Hadur died in 165 of 280 rounds, at a mean tick of 876. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| oog.melee.Capulet 1.2 | 43 | 26% | 78 |
| darkcanuck.B26354 1.06 | 39 | 24% | 76 |
| stelo.PastFuture 2.3.2 | 32 | 19% | 57 |
| tripphippy.Alice 1.1 | 18 | 11% | 23 |
| fowl3628800.LightningBolt 2.6.0 | 15 | 9% | 18 |
| intruder.PrairieWolf 2.61 | 12 | 7% | 20 |
| ntc.Opposite 1.5 | 5 | 3% | 7 |
| GarmBox.Anger 1.0 | 1 | 1% | 1 |

Posture (Hadur's M records, 267 rounds): 209465 melee ticks, 62856 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 65 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 65 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 60646 sent, 54763 reached their opponent, 8941 virtual hits (16.3% of those reached).

## Melee bench: F31

hadur117.Hadur 3.27ln against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 340 over 8 battles (42.5 per battle, most in one battle 51). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.3 | 82.6 | 104 / 280 | 2.56 | 17.0% | 33072 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27ln | 1.3 | 17.0% | 104 |
| abc.Shadow 3.84i | 1.8 | 16.9% | 94 |
| gh.mini.Griezel 0.2 | 3.1 | 13.5% | 61 |
| d414.nano.Quantum 1.0.0 | 4.4 | 11.1% | 11 |
| spinnercat.micro.Tyger 0.1 | 4.6 | 11.0% | 6 |
| gh.nano.Grofvuil 0.2 | 6.1 | 8.4% | 3 |
| timmit.nano.TimDog 0.33 | 7.0 | 6.9% | 1 |
| fm.mammillarias 1.3 | 8.3 | 5.6% | 0 |
| tlp.ThreeLeggedPig 1 | 9.1 | 4.9% | 2 |
| Gecko.ultimateGeckoBot 1.0 | 9.4 | 4.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 67.9 | 84.4 | 16 / 35 | 4485 |
| 2 | 1 | 67.1 | 84.8 | 15 / 35 | 4234 |
| 3 | 1 | 67.3 | 84.1 | 15 / 35 | 4456 |
| 4 | 2 | 63.8 | 76.2 | 5 / 35 | 3999 |
| 5 | 1 | 66.8 | 87.0 | 12 / 35 | 3959 |
| 6 | 1 | 66.2 | 82.2 | 14 / 35 | 4129 |
| 7 | 1 | 67.7 | 86.3 | 18 / 35 | 4293 |
| 8 | 2 | 63.3 | 75.9 | 9 / 35 | 3517 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| abc.Shadow 3.84i | 72 | 53% |
| gh.mini.Griezel 0.2 | 56 | 61% |
| d414.nano.Quantum 1.0.0 | 14 | 86% |
| spinnercat.micro.Tyger 0.1 | 13 | 100% |
| timmit.nano.TimDog 0.33 | 2 | 100% |
| gh.nano.Grofvuil 0.2 | 2 | 100% |
| tlp.ThreeLeggedPig 1 | 1 | 100% |
| fm.mammillarias 1.3 | 1 | 100% |
| Gecko.ultimateGeckoBot 1.0 | 1 | 100% |

Hadur died in 176 of 280 rounds, at a mean tick of 890. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| abc.Shadow 3.84i | 81 | 46% | 120 |
| gh.mini.Griezel 0.2 | 44 | 25% | 78 |
| d414.nano.Quantum 1.0.0 | 22 | 13% | 30 |
| spinnercat.micro.Tyger 0.1 | 14 | 8% | 31 |
| gh.nano.Grofvuil 0.2 | 7 | 4% | 9 |
| timmit.nano.TimDog 0.33 | 3 | 2% | 7 |
| tlp.ThreeLeggedPig 1 | 2 | 1% | 2 |
| fm.mammillarias 1.3 | 2 | 1% | 2 |
| Gecko.ultimateGeckoBot 1.0 | 1 | 1% | 1 |

Posture (Hadur's M records, 267 rounds): 209856 melee ticks, 57611 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 73 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 73 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 64573 sent, 57920 reached their opponent, 8884 virtual hits (15.3% of those reached).

## Melee bench: F32

hadur117.Hadur 3.27ln against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 360 over 8 battles (45.0 per battle, most in one battle 53). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.8 | 89.7 | 193 / 280 | 1.93 | 19.2% | 38295 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27ln | 1.0 | 19.2% | 193 |
| kawigi.sbf.FloodHT 0.9.2 | 2.0 | 14.9% | 47 |
| apc.botM 3.0 | 3.1 | 11.0% | 19 |
| lxx.ConceptA 0.8 | 4.4 | 10.3% | 4 |
| vjik.UnViolation 1.1 | 4.9 | 10.0% | 5 |
| bayen.UbaMicro 1.4 | 6.4 | 8.6% | 5 |
| panzer.Panzer 0.2 | 6.6 | 8.1% | 0 |
| yk.JahMicro 1.0 | 8.3 | 6.9% | 5 |
| conscience.Electron 1.3g | 8.4 | 6.3% | 0 |
| donjezza.Jezza 1.0 | 10.0 | 4.7% | 2 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.8 | 88.3 | 23 / 35 | 5134 |
| 2 | 1 | 67.9 | 86.3 | 22 / 35 | 4779 |
| 3 | 1 | 68.1 | 88.6 | 23 / 35 | 4307 |
| 4 | 1 | 68.4 | 88.6 | 23 / 35 | 4965 |
| 5 | 1 | 70.0 | 94.0 | 27 / 35 | 4976 |
| 6 | 1 | 69.4 | 90.8 | 26 / 35 | 4793 |
| 7 | 1 | 69.4 | 92.4 | 26 / 35 | 4521 |
| 8 | 1 | 68.5 | 88.6 | 23 / 35 | 4820 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kawigi.sbf.FloodHT 0.9.2 | 123 | 83% |
| apc.botM 3.0 | 37 | 78% |
| vjik.UnViolation 1.1 | 18 | 100% |
| lxx.ConceptA 0.8 | 15 | 93% |
| bayen.UbaMicro 1.4 | 11 | 91% |
| yk.JahMicro 1.0 | 9 | 89% |
| panzer.Panzer 0.2 | 8 | 100% |
| conscience.Electron 1.3g | 2 | 100% |
| donjezza.Jezza 1.0 | 1 | 100% |

Hadur died in 89 of 280 rounds, at a mean tick of 688. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kawigi.sbf.FloodHT 0.9.2 | 29 | 33% | 120 |
| lxx.ConceptA 0.8 | 18 | 20% | 28 |
| apc.botM 3.0 | 13 | 15% | 45 |
| vjik.UnViolation 1.1 | 8 | 9% | 38 |
| bayen.UbaMicro 1.4 | 7 | 8% | 19 |
| yk.JahMicro 1.0 | 6 | 7% | 13 |
| panzer.Panzer 0.2 | 6 | 7% | 8 |
| conscience.Electron 1.3g | 1 | 1% | 4 |
| donjezza.Jezza 1.0 | 1 | 1% | 3 |

Posture (Hadur's M records, 265 rounds): 160400 melee ticks, 74839 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 54 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 54 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 53182 sent, 46728 reached their opponent, 7930 virtual hits (17.0% of those reached).

## Melee bench: F33

hadur117.Hadur 3.27ln against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 342 over 8 battles (42.8 per battle, most in one battle 49). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.2 | 88.9 | 166 / 280 | 2.00 | 19.6% | 41043 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27ln | 1.0 | 19.6% | 166 |
| maribo.Quester 0.3 | 2.0 | 16.2% | 52 |
| sheldor.melee.nano.NaturalScience 1.2.1 | 3.1 | 13.4% | 30 |
| gre.svman4.Leonidas 1.3.2 | 4.4 | 10.7% | 13 |
| labg.Cataclysm 2.05 | 5.0 | 10.2% | 14 |
| baal.nano.N 1.42 | 6.1 | 8.8% | 2 |
| kinsen.melee.Angsaichmophobia 1.8c | 6.4 | 8.3% | 4 |
| zyx.micro.Ant 1.1 | 8.4 | 5.0% | 0 |
| sanja.First 0.1 | 8.6 | 4.8% | 0 |
| com.blogspot.malinkody.DestrobotMalin 1.0 | 10.0 | 2.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.2 | 89.2 | 20 / 35 | 5052 |
| 2 | 1 | 70.8 | 89.8 | 23 / 35 | 5277 |
| 3 | 1 | 71.5 | 93.3 | 24 / 35 | 5335 |
| 4 | 1 | 71.0 | 92.4 | 22 / 35 | 5342 |
| 5 | 1 | 70.6 | 90.5 | 22 / 35 | 5282 |
| 6 | 1 | 68.1 | 83.5 | 16 / 35 | 4750 |
| 7 | 1 | 70.0 | 87.0 | 21 / 35 | 5127 |
| 8 | 1 | 69.1 | 85.7 | 18 / 35 | 4878 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| maribo.Quester 0.3 | 90 | 77% |
| sheldor.melee.nano.NaturalScience 1.2.1 | 51 | 82% |
| gre.svman4.Leonidas 1.3.2 | 27 | 96% |
| labg.Cataclysm 2.05 | 18 | 89% |
| kinsen.melee.Angsaichmophobia 1.8c | 10 | 70% |
| baal.nano.N 1.42 | 7 | 86% |

Hadur died in 114 of 280 rounds, at a mean tick of 981. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| maribo.Quester 0.3 | 43 | 38% | 116 |
| sheldor.melee.nano.NaturalScience 1.2.1 | 23 | 20% | 56 |
| gre.svman4.Leonidas 1.3.2 | 22 | 19% | 36 |
| labg.Cataclysm 2.05 | 11 | 10% | 37 |
| kinsen.melee.Angsaichmophobia 1.8c | 8 | 7% | 16 |
| zyx.micro.Ant 1.1 | 3 | 3% | 3 |
| baal.nano.N 1.42 | 2 | 2% | 13 |
| com.blogspot.malinkody.DestrobotMalin 1.0 | 2 | 2% | 2 |
| sanja.First 0.1 | 0 | 0% | 1 |

Posture (Hadur's M records, 265 rounds): 229858 melee ticks, 75979 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 49 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 49 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 71355 sent, 64758 reached their opponent, 8831 virtual hits (13.6% of those reached).

## Melee bench: F34

hadur117.Hadur 3.27ln against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 274 over 8 battles (34.3 per battle, most in one battle 39). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.8 | 90.6 | 160 / 280 | 1.85 | 19.8% | 45394 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27ln | 1.0 | 19.8% | 160 |
| stelo.Spread 0.9 | 2.5 | 15.9% | 56 |
| kid.Gladiator .7.2 | 2.5 | 15.8% | 47 |
| tcf.Reach 3 | 4.6 | 10.7% | 6 |
| jcs.Seth 1.8 | 4.6 | 10.7% | 9 |
| cli.Dancer 1.1 | 5.8 | 9.2% | 4 |
| ratosh.Wesco 1.4 | 7.0 | 7.2% | 1 |
| amk.Punbot.Punbot 0.01 | 8.1 | 4.7% | 0 |
| sample.VelociRobot 1.0 | 9.0 | 3.2% | 0 |
| sample.RamFire 1.0 | 9.9 | 2.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.7 | 91.1 | 16 / 35 | 5764 |
| 2 | 1 | 71.1 | 90.8 | 21 / 35 | 5914 |
| 3 | 1 | 70.5 | 88.6 | 20 / 35 | 5563 |
| 4 | 1 | 71.0 | 90.2 | 21 / 35 | 5745 |
| 5 | 1 | 71.7 | 94.9 | 24 / 35 | 5830 |
| 6 | 1 | 69.8 | 87.9 | 19 / 35 | 5332 |
| 7 | 1 | 70.8 | 89.8 | 21 / 35 | 5699 |
| 8 | 1 | 70.8 | 91.1 | 18 / 35 | 5547 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| stelo.Spread 0.9 | 100 | 77% |
| kid.Gladiator .7.2 | 81 | 73% |
| tcf.Reach 3 | 12 | 67% |
| jcs.Seth 1.8 | 11 | 91% |
| ratosh.Wesco 1.4 | 5 | 100% |
| cli.Dancer 1.1 | 2 | 50% |

Hadur died in 123 of 280 rounds, at a mean tick of 1083. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kid.Gladiator .7.2 | 53 | 43% | 103 |
| stelo.Spread 0.9 | 45 | 37% | 118 |
| tcf.Reach 3 | 11 | 9% | 21 |
| jcs.Seth 1.8 | 7 | 6% | 25 |
| cli.Dancer 1.1 | 4 | 3% | 9 |
| ratosh.Wesco 1.4 | 0 | 0% | 4 |
3 death(s) with no robot to name.

Posture (Hadur's M records, 264 rounds): 220920 melee ticks, 110934 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 49 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 49 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 66606 sent, 60221 reached their opponent, 9447 virtual hits (15.7% of those reached).

## Melee bench: F35

hadur117.Hadur 3.27ln against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 254 over 8 battles (31.8 per battle, most in one battle 38). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.9 | 85.5 | 108 / 280 | 2.30 | 17.2% | 32804 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| cz.libors.Ogi v1 | 1.1 | 18.4% | 145 |
| hadur117.Hadur 3.27ln | 1.9 | 17.2% | 108 |
| gh.mini.Gruwel 0.9 | 3.0 | 13.0% | 19 |
| dmh.robocode.robot.BlackDeath 9.2 | 4.3 | 11.7% | 10 |
| rz.HawkOnFire 0.1 | 4.8 | 11.2% | 2 |
| wit.Chuliath 1.0 | 6.3 | 6.7% | 0 |
| amk.ShizzleStiX.ShizzleStiX 0.6 | 7.1 | 6.3% | 0 |
| myl.nano.KomoriNinja 1.1 | 8.1 | 5.6% | 0 |
| dans.Cinnamon 1.2 | 9.1 | 5.0% | 0 |
| stelo.MyAgileRobot 0.2 | 9.4 | 4.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 67.1 | 86.7 | 17 / 35 | 3958 |
| 2 | 2 | 66.7 | 84.8 | 13 / 35 | 4006 |
| 3 | 2 | 65.9 | 84.4 | 11 / 35 | 3750 |
| 4 | 1 | 67.0 | 83.8 | 12 / 35 | 4418 |
| 5 | 2 | 67.1 | 85.4 | 14 / 35 | 4183 |
| 6 | 2 | 67.8 | 85.4 | 18 / 35 | 4389 |
| 7 | 2 | 67.1 | 86.3 | 13 / 35 | 4143 |
| 8 | 2 | 66.9 | 87.3 | 10 / 35 | 3957 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| cz.libors.Ogi v1 | 118 | 46% |
| gh.mini.Gruwel 0.9 | 36 | 72% |
| dmh.robocode.robot.BlackDeath 9.2 | 20 | 85% |
| rz.HawkOnFire 0.1 | 11 | 91% |
| amk.ShizzleStiX.ShizzleStiX 0.6 | 1 | 100% |

Hadur died in 176 of 280 rounds, at a mean tick of 1100. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| cz.libors.Ogi v1 | 99 | 56% | 160 |
| gh.mini.Gruwel 0.9 | 27 | 15% | 56 |
| dmh.robocode.robot.BlackDeath 9.2 | 19 | 11% | 28 |
| rz.HawkOnFire 0.1 | 18 | 10% | 25 |
| amk.ShizzleStiX.ShizzleStiX 0.6 | 3 | 2% | 3 |
| myl.nano.KomoriNinja 1.1 | 3 | 2% | 3 |
| stelo.MyAgileRobot 0.2 | 1 | 1% | 2 |
| dans.Cinnamon 1.2 | 1 | 1% | 2 |
| wit.Chuliath 1.0 | 1 | 1% | 1 |
4 death(s) with no robot to name.

Posture (Hadur's M records, 266 rounds): 196051 melee ticks, 135596 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 31 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 31 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 58890 sent, 52229 reached their opponent, 7801 virtual hits (14.9% of those reached).

## Melee bench: F36

hadur117.Hadur 3.27ln against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 380 over 8 battles (47.5 per battle, most in one battle 55). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.1 | 94.2 | 219 / 280 | 1.52 | 21.6% | 47634 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27ln | 1.0 | 21.6% | 219 |
| alpha.RainingFire 1.0 | 2.6 | 12.8% | 26 |
| bzdp.Pansy 2.1 | 2.8 | 12.3% | 13 |
| mz.Cork 0.1 | 4.5 | 10.9% | 7 |
| bvh.micro.Freya 0.3 | 5.0 | 10.2% | 11 |
| m3thos.Eva02 0.7.1 | 5.9 | 9.4% | 4 |
| bvh.mini.Fenrir 0.39 | 6.3 | 8.9% | 1 |
| squidM.TentalceMeleeNano 1.1 | 8.0 | 5.9% | 0 |
| dl.BetterWalls 1.0 | 9.0 | 5.0% | 0 |
| sample.MyFirstRobot 1.0 | 10.0 | 3.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.1 | 92.7 | 28 / 35 | 6162 |
| 2 | 1 | 72.3 | 95.6 | 26 / 35 | 6026 |
| 3 | 1 | 71.7 | 94.0 | 25 / 35 | 5943 |
| 4 | 1 | 72.2 | 93.7 | 27 / 35 | 5807 |
| 5 | 1 | 72.8 | 94.3 | 30 / 35 | 6304 |
| 6 | 1 | 72.1 | 95.2 | 30 / 35 | 5622 |
| 7 | 1 | 71.7 | 94.3 | 25 / 35 | 5797 |
| 8 | 1 | 72.1 | 94.0 | 28 / 35 | 5973 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| bzdp.Pansy 2.1 | 65 | 94% |
| alpha.RainingFire 1.0 | 52 | 79% |
| bvh.micro.Freya 0.3 | 43 | 93% |
| mz.Cork 0.1 | 38 | 97% |
| bvh.mini.Fenrir 0.39 | 20 | 100% |
| m3thos.Eva02 0.7.1 | 16 | 94% |
| sample.MyFirstRobot 1.0 | 3 | 100% |
| squidM.TentalceMeleeNano 1.1 | 2 | 100% |

Hadur died in 61 of 280 rounds, at a mean tick of 818. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| alpha.RainingFire 1.0 | 22 | 36% | 63 |
| bzdp.Pansy 2.1 | 16 | 26% | 75 |
| bvh.micro.Freya 0.3 | 7 | 11% | 44 |
| mz.Cork 0.1 | 6 | 10% | 41 |
| m3thos.Eva02 0.7.1 | 6 | 10% | 22 |
| bvh.mini.Fenrir 0.39 | 3 | 5% | 15 |
| dl.BetterWalls 1.0 | 1 | 2% | 10 |
| squidM.TentalceMeleeNano 1.1 | 0 | 0% | 6 |
| sample.MyFirstRobot 1.0 | 0 | 0% | 3 |

Posture (Hadur's M records, 265 rounds): 188035 melee ticks, 66511 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 49 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 49 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 62618 sent, 56262 reached their opponent, 10893 virtual hits (19.4% of those reached).

## Melee bench: F37

hadur117.Hadur 3.27ln against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 462 over 8 battles (57.8 per battle, most in one battle 64). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.6 | 88.7 | 211 / 280 | 2.02 | 19.5% | 45767 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27ln | 1.0 | 19.5% | 211 |
| com.syncleus.robocode.Dreadnaught 0.1 | 2.1 | 11.1% | 10 |
| EBBU.Sim2 1.02 | 4.1 | 9.7% | 10 |
| germ.TheMind .2 | 4.4 | 9.5% | 6 |
| stelo.UntouchableNano 1.3 | 5.4 | 9.2% | 18 |
| agrach.Dalek 1.0 | 6.4 | 8.7% | 8 |
| lmk.ACPFinal 0.1 | 7.1 | 8.7% | 7 |
| mn.nano.perceptual.Impact 1.3.0 | 7.6 | 8.2% | 3 |
| mb.Beast 0.1 | 7.8 | 8.1% | 6 |
| skm.Ryubot 1.0 | 9.1 | 7.2% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 67.8 | 87.9 | 26 / 35 | 5428 |
| 2 | 1 | 68.3 | 88.3 | 25 / 35 | 5678 |
| 3 | 1 | 70.4 | 93.3 | 29 / 35 | 6169 |
| 4 | 1 | 67.7 | 84.8 | 26 / 35 | 5558 |
| 5 | 1 | 70.6 | 95.2 | 30 / 35 | 5993 |
| 6 | 1 | 68.4 | 86.7 | 27 / 35 | 5913 |
| 7 | 1 | 68.8 | 88.6 | 26 / 35 | 5732 |
| 8 | 1 | 66.7 | 84.8 | 22 / 35 | 5296 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| com.syncleus.robocode.Dreadnaught 0.1 | 39 | 97% |
| agrach.Dalek 1.0 | 38 | 95% |
| stelo.UntouchableNano 1.3 | 34 | 82% |
| mb.Beast 0.1 | 31 | 100% |
| EBBU.Sim2 1.02 | 26 | 85% |
| lmk.ACPFinal 0.1 | 24 | 96% |
| germ.TheMind .2 | 19 | 100% |
| skm.Ryubot 1.0 | 10 | 100% |
| mn.nano.perceptual.Impact 1.3.0 | 5 | 60% |

Hadur died in 70 of 280 rounds, at a mean tick of 418. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| mn.nano.perceptual.Impact 1.3.0 | 23 | 33% | 30 |
| stelo.UntouchableNano 1.3 | 13 | 19% | 36 |
| com.syncleus.robocode.Dreadnaught 0.1 | 10 | 14% | 52 |
| EBBU.Sim2 1.02 | 10 | 14% | 33 |
| agrach.Dalek 1.0 | 6 | 9% | 52 |
| lmk.ACPFinal 0.1 | 5 | 7% | 25 |
| mb.Beast 0.1 | 2 | 3% | 27 |
| germ.TheMind .2 | 1 | 1% | 21 |
| skm.Ryubot 1.0 | 0 | 0% | 3 |

Posture (Hadur's M records, 265 rounds): 123869 melee ticks, 32109 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 63 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 63 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 1.

Targeting waves (265 rounds): 41082 sent, 34816 reached their opponent, 9686 virtual hits (27.8% of those reached).

## Melee bench: F38

hadur117.Hadur 3.27ln against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 343 over 8 battles (42.9 per battle, most in one battle 52). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.1 | 88.0 | 168 / 280 | 2.08 | 19.1% | 40833 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27ln | 1.0 | 19.1% | 168 |
| justin.Mallais 14.0 | 2.0 | 14.8% | 57 |
| bvh.mini.Freya 0.55 | 3.0 | 13.2% | 18 |
| bts.mega.Gnarly 1.4 | 4.5 | 10.8% | 19 |
| cs.Wren 1.0 | 4.9 | 10.4% | 6 |
| kdf.KoulDestroyer 1.0 | 5.9 | 9.5% | 10 |
| davidalves.net.DuelistNanoMelee 1.01 | 6.8 | 8.2% | 0 |
| kawigi.spare.SpareParts 0.7.6nosnd | 8.3 | 6.1% | 2 |
| matt.UnderDark3 2.4.34 | 9.3 | 4.2% | 0 |
| bzdp.BoxCar 2.0 | 9.5 | 3.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.3 | 86.7 | 19 / 35 | 4859 |
| 2 | 1 | 69.7 | 88.3 | 23 / 35 | 5381 |
| 3 | 1 | 68.1 | 87.6 | 18 / 35 | 4613 |
| 4 | 1 | 69.7 | 88.6 | 23 / 35 | 5154 |
| 5 | 1 | 67.8 | 82.9 | 21 / 35 | 4780 |
| 6 | 1 | 70.4 | 91.7 | 22 / 35 | 5514 |
| 7 | 1 | 68.1 | 85.4 | 17 / 35 | 5026 |
| 8 | 1 | 71.0 | 93.0 | 25 / 35 | 5506 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| justin.Mallais 14.0 | 96 | 81% |
| bvh.mini.Freya 0.55 | 32 | 81% |
| bts.mega.Gnarly 1.4 | 25 | 76% |
| cs.Wren 1.0 | 19 | 95% |
| kdf.KoulDestroyer 1.0 | 19 | 89% |
| kawigi.spare.SpareParts 0.7.6nosnd | 5 | 80% |
| davidalves.net.DuelistNanoMelee 1.01 | 4 | 100% |
| matt.UnderDark3 2.4.34 | 2 | 100% |

Hadur died in 112 of 280 rounds, at a mean tick of 695. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| justin.Mallais 14.0 | 33 | 29% | 95 |
| bvh.mini.Freya 0.55 | 27 | 24% | 55 |
| bts.mega.Gnarly 1.4 | 22 | 20% | 51 |
| kdf.KoulDestroyer 1.0 | 16 | 14% | 26 |
| cs.Wren 1.0 | 10 | 9% | 26 |
| davidalves.net.DuelistNanoMelee 1.01 | 3 | 3% | 10 |
| kawigi.spare.SpareParts 0.7.6nosnd | 1 | 1% | 12 |
| matt.UnderDark3 2.4.34 | 0 | 0% | 3 |

Posture (Hadur's M records, 267 rounds): 176500 melee ticks, 55718 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 48 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 48 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 1.

Targeting waves (267 rounds): 57563 sent, 50734 reached their opponent, 10469 virtual hits (20.6% of those reached).

## Melee bench: F39

hadur117.Hadur 3.27ln against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 282 over 8 battles (35.3 per battle, most in one battle 42). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.3 | 92.7 | 203 / 280 | 1.58 | 23.0% | 46948 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27ln | 1.0 | 23.0% | 203 |
| bvh.fry.Freya 0.82 | 2.0 | 16.2% | 15 |
| az.Ololobot 0.2.4 | 3.0 | 14.6% | 54 |
| winamp32.micro.MicroMacro 1.0 | 5.0 | 9.0% | 2 |
| gimp.GimpBot 0.1 | 5.6 | 8.6% | 3 |
| apollokidd.ApolloKidd 0.9 | 5.8 | 8.5% | 0 |
| stelo.SoRobotNanoMelee 1.2 | 5.8 | 8.3% | 2 |
| whitesquare.robots.SkynetAdvanced 1.1 | 8.4 | 6.0% | 1 |
| dcs.Eater_of_Worlds 1.1.3-A | 8.5 | 5.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.5 | 92.9 | 25 / 35 | 6011 |
| 2 | 1 | 69.3 | 90.0 | 20 / 35 | 5064 |
| 3 | 1 | 73.0 | 97.1 | 30 / 35 | 6224 |
| 4 | 1 | 70.6 | 91.4 | 23 / 35 | 5689 |
| 5 | 1 | 71.6 | 95.4 | 28 / 35 | 5463 |
| 6 | 1 | 71.2 | 90.4 | 26 / 35 | 6072 |
| 7 | 1 | 71.2 | 89.6 | 24 / 35 | 6238 |
| 8 | 1 | 72.2 | 95.0 | 27 / 35 | 6187 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| az.Ololobot 0.2.4 | 121 | 75% |
| bvh.fry.Freya 0.82 | 92 | 92% |
| gimp.GimpBot 0.1 | 11 | 82% |
| winamp32.micro.MicroMacro 1.0 | 8 | 100% |
| stelo.SoRobotNanoMelee 1.2 | 7 | 86% |
| apollokidd.ApolloKidd 0.9 | 3 | 100% |
| dcs.Eater_of_Worlds 1.1.3-A | 1 | 100% |

Hadur died in 77 of 280 rounds, at a mean tick of 1096. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| az.Ololobot 0.2.4 | 33 | 43% | 132 |
| bvh.fry.Freya 0.82 | 25 | 32% | 84 |
| gimp.GimpBot 0.1 | 6 | 8% | 22 |
| stelo.SoRobotNanoMelee 1.2 | 5 | 6% | 10 |
| apollokidd.ApolloKidd 0.9 | 5 | 6% | 7 |
| winamp32.micro.MicroMacro 1.0 | 2 | 3% | 20 |
| whitesquare.robots.SkynetAdvanced 1.1 | 1 | 1% | 3 |
| dcs.Eater_of_Worlds 1.1.3-A | 0 | 0% | 1 |

Posture (Hadur's M records, 264 rounds): 206609 melee ticks, 127864 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 92 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 92 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 59226 sent, 53440 reached their opponent, 9499 virtual hits (17.8% of those reached).

## Melee bench: F40

hadur117.Hadur 3.27ln against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 302 over 8 battles (37.8 per battle, most in one battle 47). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.8 | 90.1 | 190 / 280 | 1.89 | 20.3% | 43738 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27ln | 1.0 | 20.3% | 190 |
| kawigi.mini.Coriantumr 1.1 | 2.0 | 14.6% | 41 |
| kano.gamma.KanoGamma 1.8 | 3.1 | 12.8% | 18 |
| mz.AntiGrav 1.0 | 4.1 | 11.6% | 11 |
| Polkwane.SmashMelee 1.0 | 5.3 | 10.3% | 11 |
| stelo.Randomness 1.0 | 6.1 | 9.0% | 6 |
| alpha.BlackIce 1.0 | 6.4 | 8.5% | 2 |
| amk.superstrike.SuperStrike 0.3 | 8.1 | 6.2% | 0 |
| testantiswapgun.AntiSwap 1.0 | 9.0 | 3.8% | 1 |
| sample.Corners 1.0 | 9.9 | 3.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.9 | 92.1 | 25 / 35 | 5737 |
| 2 | 1 | 70.4 | 89.2 | 21 / 35 | 5411 |
| 3 | 1 | 69.1 | 86.0 | 20 / 35 | 4950 |
| 4 | 1 | 70.5 | 88.3 | 24 / 35 | 5583 |
| 5 | 1 | 71.2 | 91.1 | 26 / 35 | 5455 |
| 6 | 1 | 72.5 | 94.9 | 27 / 35 | 5866 |
| 7 | 1 | 71.3 | 90.8 | 25 / 35 | 5618 |
| 8 | 1 | 70.0 | 88.3 | 22 / 35 | 5118 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kawigi.mini.Coriantumr 1.1 | 82 | 83% |
| kano.gamma.KanoGamma 1.8 | 55 | 87% |
| mz.AntiGrav 1.0 | 37 | 92% |
| Polkwane.SmashMelee 1.0 | 24 | 96% |
| stelo.Randomness 1.0 | 13 | 92% |
| alpha.BlackIce 1.0 | 3 | 100% |
| amk.superstrike.SuperStrike 0.3 | 1 | 100% |
| testantiswapgun.AntiSwap 1.0 | 1 | 100% |

Hadur died in 90 of 280 rounds, at a mean tick of 761. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kawigi.mini.Coriantumr 1.1 | 28 | 31% | 89 |
| kano.gamma.KanoGamma 1.8 | 17 | 19% | 75 |
| mz.AntiGrav 1.0 | 14 | 16% | 36 |
| Polkwane.SmashMelee 1.0 | 10 | 11% | 25 |
| stelo.Randomness 1.0 | 8 | 9% | 22 |
| alpha.BlackIce 1.0 | 8 | 9% | 18 |
| amk.superstrike.SuperStrike 0.3 | 4 | 4% | 7 |
| testantiswapgun.AntiSwap 1.0 | 1 | 1% | 4 |
| sample.Corners 1.0 | 0 | 0% | 4 |

Posture (Hadur's M records, 265 rounds): 193009 melee ticks, 55421 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 90 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 90 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 62352 sent, 55693 reached their opponent, 10789 virtual hits (19.4% of those reached).

## Melee bench: F41

hadur117.Hadur 3.27ln against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 240 over 8 battles (30.0 per battle, most in one battle 33). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.0 | 90.5 | 178 / 280 | 1.85 | 19.5% | 38599 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27ln | 1.0 | 19.5% | 178 |
| eem.EvBotNG v12.8 | 2.1 | 15.4% | 60 |
| ary.Swarm 1.1 | 3.1 | 13.3% | 17 |
| lessonz.robocode.Oz 0.5.0 | 4.1 | 12.1% | 14 |
| simonton.nano.MeleeSeed 1.8 | 4.6 | 10.9% | 8 |
| shrub.Silver v048 | 6.1 | 8.9% | 3 |
| zyx.nano.Ant 1.1 | 6.9 | 7.7% | 0 |
| jsal.Jsalbot 1.0 | 8.3 | 5.3% | 0 |
| stelo.Mirror 1.1 | 8.8 | 4.8% | 0 |
| acogdev.alpha 0.2 | 10.0 | 2.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.0 | 90.2 | 23 / 35 | 4653 |
| 2 | 1 | 71.1 | 93.0 | 27 / 35 | 5013 |
| 3 | 1 | 67.3 | 81.9 | 16 / 35 | 4489 |
| 4 | 1 | 71.3 | 95.2 | 27 / 35 | 4962 |
| 5 | 1 | 69.9 | 89.8 | 23 / 35 | 5119 |
| 6 | 1 | 70.5 | 92.7 | 23 / 35 | 4937 |
| 7 | 1 | 69.2 | 89.5 | 18 / 35 | 4492 |
| 8 | 1 | 70.6 | 91.7 | 21 / 35 | 4934 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.EvBotNG v12.8 | 100 | 78% |
| ary.Swarm 1.1 | 43 | 88% |
| lessonz.robocode.Oz 0.5.0 | 40 | 88% |
| simonton.nano.MeleeSeed 1.8 | 23 | 100% |
| shrub.Silver v048 | 3 | 33% |
| jsal.Jsalbot 1.0 | 2 | 100% |
| zyx.nano.Ant 1.1 | 1 | 100% |

Hadur died in 102 of 280 rounds, at a mean tick of 940. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.EvBotNG v12.8 | 43 | 42% | 121 |
| ary.Swarm 1.1 | 22 | 22% | 48 |
| lessonz.robocode.Oz 0.5.0 | 19 | 19% | 48 |
| simonton.nano.MeleeSeed 1.8 | 9 | 9% | 41 |
| shrub.Silver v048 | 5 | 5% | 11 |
| zyx.nano.Ant 1.1 | 3 | 3% | 6 |
| jsal.Jsalbot 1.0 | 1 | 1% | 3 |
| stelo.Mirror 1.1 | 0 | 0% | 2 |

Posture (Hadur's M records, 266 rounds): 202196 melee ticks, 92462 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 56 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 56 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 64513 sent, 57713 reached their opponent, 8346 virtual hits (14.5% of those reached).

## Melee bench: F42

hadur117.Hadur 3.27ln against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 271 over 8 battles (33.9 per battle, most in one battle 43). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.5 | 92.6 | 199 / 280 | 1.67 | 20.9% | 49392 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27ln | 1.0 | 20.9% | 199 |
| wompi.Wallaby 5.1 | 2.3 | 14.9% | 37 |
| maribo.mini.MiniQuester 0.1 | 2.9 | 13.7% | 12 |
| ara.Shera 0.88 | 3.9 | 13.1% | 33 |
| amz.NanoClone 1.41 | 5.0 | 8.7% | 0 |
| maribo.IotaCT 1.1 | 6.6 | 6.5% | 0 |
| dsw.StaticD 1.0 | 7.0 | 6.5% | 0 |
| stelo.MirrorMicro 1.0 | 8.1 | 5.8% | 0 |
| mme.NikeEnhanced 2.0 | 8.4 | 5.4% | 0 |
| de.simpleworks.robocode.bots.swiBot 1.1 | 9.9 | 4.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.0 | 89.5 | 21 / 35 | 5747 |
| 2 | 1 | 72.4 | 96.2 | 30 / 35 | 6247 |
| 3 | 1 | 72.4 | 95.2 | 27 / 35 | 6535 |
| 4 | 1 | 71.3 | 92.7 | 25 / 35 | 5872 |
| 5 | 1 | 71.6 | 92.4 | 24 / 35 | 6478 |
| 6 | 1 | 71.2 | 90.2 | 25 / 35 | 6233 |
| 7 | 1 | 70.7 | 89.5 | 22 / 35 | 5912 |
| 8 | 1 | 72.0 | 94.9 | 25 / 35 | 6368 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| wompi.Wallaby 5.1 | 98 | 93% |
| maribo.mini.MiniQuester 0.1 | 73 | 92% |
| ara.Shera 0.88 | 52 | 71% |
| amz.NanoClone 1.41 | 2 | 100% |
| stelo.MirrorMicro 1.0 | 1 | 100% |
| maribo.IotaCT 1.1 | 1 | 100% |

Hadur died in 82 of 280 rounds, at a mean tick of 903. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| ara.Shera 0.88 | 33 | 40% | 76 |
| wompi.Wallaby 5.1 | 26 | 32% | 113 |
| maribo.mini.MiniQuester 0.1 | 16 | 20% | 71 |
| amz.NanoClone 1.41 | 3 | 4% | 6 |
| dsw.StaticD 1.0 | 2 | 2% | 6 |
| mme.NikeEnhanced 2.0 | 1 | 1% | 4 |
| stelo.MirrorMicro 1.0 | 0 | 0% | 2 |
| maribo.IotaCT 1.1 | 0 | 0% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 264 rounds): 209751 melee ticks, 71480 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 61 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 61 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 64665 sent, 58378 reached their opponent, 10676 virtual hits (18.3% of those reached).

## Melee bench: F43

hadur117.Hadur 3.27ln against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 269 over 8 battles (33.6 per battle, most in one battle 40). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.0 | 83.3 | 85 / 280 | 2.50 | 17.3% | 37053 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| jk.melee.Neuromancer 7.12 | 1.0 | 19.7% | 156 |
| hadur117.Hadur 3.27ln | 2.0 | 17.3% | 85 |
| brainfade.melee.Dusk 0.44 | 3.1 | 12.9% | 32 |
| dummy.micro.Sparrow 2.5 | 4.0 | 11.4% | 2 |
| wcsv.melee.EngineerMelee 0.1 | 5.0 | 10.5% | 2 |
| Krabb.akim2.Akim2 1.1b | 5.9 | 9.5% | 2 |
| jab.DiamondStealer 5 | 7.3 | 7.6% | 0 |
| mz.NanoGod 2.02 | 7.8 | 7.2% | 1 |
| cvt.Firsty 1.0 | 9.0 | 3.4% | 0 |
| sample.SittingDuck 1.0 | 10.0 | 0.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 66.6 | 80.6 | 8 / 35 | 4332 |
| 2 | 2 | 67.1 | 81.6 | 11 / 35 | 4254 |
| 3 | 2 | 67.5 | 82.5 | 11 / 35 | 4511 |
| 4 | 2 | 67.4 | 81.6 | 11 / 35 | 4378 |
| 5 | 2 | 69.8 | 87.3 | 12 / 35 | 5072 |
| 6 | 2 | 68.8 | 85.4 | 12 / 35 | 4875 |
| 7 | 2 | 68.5 | 83.5 | 10 / 35 | 4950 |
| 8 | 2 | 68.0 | 84.1 | 10 / 35 | 4681 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| jk.melee.Neuromancer 7.12 | 116 | 38% |
| brainfade.melee.Dusk 0.44 | 33 | 79% |
| dummy.micro.Sparrow 2.5 | 9 | 89% |
| wcsv.melee.EngineerMelee 0.1 | 6 | 83% |
| Krabb.akim2.Akim2 1.1b | 2 | 50% |
| mz.NanoGod 2.02 | 1 | 100% |

Hadur died in 196 of 280 rounds, at a mean tick of 1431. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| jk.melee.Neuromancer 7.12 | 117 | 60% | 164 |
| brainfade.melee.Dusk 0.44 | 33 | 17% | 54 |
| dummy.micro.Sparrow 2.5 | 20 | 10% | 26 |
| wcsv.melee.EngineerMelee 0.1 | 12 | 6% | 19 |
| mz.NanoGod 2.02 | 7 | 4% | 8 |
| jab.DiamondStealer 5 | 4 | 2% | 4 |
| Krabb.akim2.Akim2 1.1b | 3 | 2% | 5 |

Posture (Hadur's M records, 267 rounds): 208823 melee ticks, 228228 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 32 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 32 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 64064 sent, 57355 reached their opponent, 9099 virtual hits (15.9% of those reached).

## Melee bench: F44

hadur117.Hadur 3.27ln against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 324 over 8 battles (40.5 per battle, most in one battle 58). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.3 | 94.2 | 212 / 280 | 1.53 | 21.6% | 49268 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27ln | 1.0 | 21.6% | 212 |
| stelo.Liblix 0.3.1 | 2.1 | 15.7% | 46 |
| tzu.TheArtOfWar 1.2 | 2.9 | 14.2% | 16 |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 4.6 | 9.1% | 1 |
| jwirde.Gort 2.0 | 4.6 | 9.2% | 4 |
| stf.PanzerGeneral 0.1 | 6.6 | 7.2% | 0 |
| disan.Chair 2.2.0 | 6.9 | 7.1% | 0 |
| wompi.Quokka 1.6 | 7.3 | 6.7% | 1 |
| amk.jointstrike.JointStrike 0.2 | 9.1 | 5.0% | 0 |
| sample.Crazy 1.0 | 9.9 | 4.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.9 | 93.0 | 26 / 35 | 6144 |
| 2 | 1 | 72.3 | 93.0 | 25 / 35 | 6122 |
| 3 | 1 | 72.9 | 95.2 | 28 / 35 | 6679 |
| 4 | 1 | 73.1 | 97.1 | 29 / 35 | 6320 |
| 5 | 1 | 71.1 | 91.1 | 24 / 35 | 5977 |
| 6 | 1 | 72.4 | 94.3 | 26 / 35 | 5854 |
| 7 | 1 | 72.4 | 96.2 | 28 / 35 | 5891 |
| 8 | 1 | 72.2 | 93.3 | 26 / 35 | 6281 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| stelo.Liblix 0.3.1 | 119 | 84% |
| tzu.TheArtOfWar 1.2 | 91 | 87% |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 14 | 100% |
| jwirde.Gort 2.0 | 10 | 100% |
| disan.Chair 2.2.0 | 6 | 100% |
| wompi.Quokka 1.6 | 2 | 50% |
| stf.PanzerGeneral 0.1 | 1 | 100% |
| sample.Crazy 1.0 | 1 | 100% |

Hadur died in 68 of 280 rounds, at a mean tick of 897. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| stelo.Liblix 0.3.1 | 29 | 43% | 132 |
| tzu.TheArtOfWar 1.2 | 20 | 29% | 84 |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 7 | 10% | 18 |
| jwirde.Gort 2.0 | 6 | 9% | 27 |
| wompi.Quokka 1.6 | 2 | 3% | 5 |
| stf.PanzerGeneral 0.1 | 2 | 3% | 5 |
| disan.Chair 2.2.0 | 1 | 1% | 5 |
| amk.jointstrike.JointStrike 0.2 | 1 | 1% | 3 |

Posture (Hadur's M records, 266 rounds): 199816 melee ticks, 75284 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 65 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 65 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 67004 sent, 60587 reached their opponent, 11946 virtual hits (19.7% of those reached).

## Melee bench: F45

hadur117.Hadur 3.27ln against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 315 over 8 battles (39.4 per battle, most in one battle 48). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.8 | 91.0 | 160 / 280 | 1.81 | 20.8% | 47927 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27ln | 1.0 | 20.8% | 160 |
| jje.BagPuss 1.2 | 2.6 | 11.9% | 9 |
| eem.IWillFireNoBullet v2.8 | 3.1 | 11.4% | 83 |
| myl.nano.Graviton 1.10 | 4.1 | 10.8% | 4 |
| sul.Lunar 1.1 | 4.4 | 10.8% | 21 |
| pez.mini.ChironexFleckeri 0.5 | 6.4 | 8.7% | 1 |
| hvilela.HVilela 0.9 | 7.0 | 8.4% | 2 |
| fm.claire 1.7 | 7.4 | 8.1% | 0 |
| wit.Deep7 2.0 | 9.1 | 5.0% | 0 |
| abud.ThirdRobo 1.0 | 9.9 | 4.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.6 | 88.9 | 17 / 35 | 6240 |
| 2 | 1 | 69.1 | 87.3 | 15 / 35 | 5442 |
| 3 | 1 | 71.6 | 93.3 | 21 / 35 | 6154 |
| 4 | 1 | 70.4 | 90.5 | 16 / 35 | 6027 |
| 5 | 1 | 72.3 | 94.3 | 24 / 35 | 6456 |
| 6 | 1 | 69.4 | 85.7 | 19 / 35 | 5647 |
| 7 | 1 | 71.4 | 93.3 | 24 / 35 | 5911 |
| 8 | 1 | 71.8 | 94.3 | 24 / 35 | 6050 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.IWillFireNoBullet v2.8 | 99 | 55% |
| jje.BagPuss 1.2 | 36 | 83% |
| myl.nano.Graviton 1.10 | 30 | 93% |
| sul.Lunar 1.1 | 27 | 85% |
| pez.mini.ChironexFleckeri 0.5 | 16 | 94% |
| hvilela.HVilela 0.9 | 7 | 71% |
| wit.Deep7 2.0 | 2 | 100% |
| fm.claire 1.7 | 2 | 100% |
| abud.ThirdRobo 1.0 | 1 | 100% |

Hadur died in 121 of 280 rounds, at a mean tick of 1626. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.IWillFireNoBullet v2.8 | 48 | 40% | 0 |
| sul.Lunar 1.1 | 21 | 17% | 53 |
| jje.BagPuss 1.2 | 18 | 15% | 83 |
| myl.nano.Graviton 1.10 | 13 | 11% | 47 |
| pez.mini.ChironexFleckeri 0.5 | 8 | 7% | 40 |
| fm.claire 1.7 | 6 | 5% | 15 |
| hvilela.HVilela 0.9 | 4 | 3% | 23 |
| wit.Deep7 2.0 | 2 | 2% | 7 |
| abud.ThirdRobo 1.0 | 1 | 1% | 7 |

Posture (Hadur's M records, 265 rounds): 252864 melee ticks, 133370 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 49 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 49 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 76845 sent, 70518 reached their opponent, 9663 virtual hits (13.7% of those reached).

## Melee bench: F46

hadur117.Hadur 3.27ln against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 254 over 8 battles (31.8 per battle, most in one battle 42). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.5 | 86.0 | 121 / 280 | 2.26 | 17.5% | 35834 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27ln | 1.4 | 17.5% | 121 |
| rsalesc.melee.Medina 0.4.5 | 2.3 | 16.2% | 92 |
| kc.mini.Mirage 0.2 | 2.4 | 16.5% | 57 |
| cx.Princess 1.0 | 4.6 | 10.1% | 8 |
| mz.MicroSheep 1.0 | 4.9 | 10.1% | 1 |
| sadoner.killer 0.2 | 5.8 | 9.2% | 0 |
| arthord.NanoSatanMelee Beta | 6.8 | 7.2% | 1 |
| jeremyreeder.collective.Prophet 5 | 8.0 | 5.7% | 0 |
| kurios.DOSexe .9a | 9.0 | 4.7% | 0 |
| mbro.Detektor3 0.1.1 | 10.0 | 2.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.1 | 87.9 | 16 / 35 | 4592 |
| 2 | 2 | 67.3 | 85.7 | 15 / 35 | 4281 |
| 3 | 1 | 67.1 | 84.8 | 12 / 35 | 4617 |
| 4 | 1 | 67.3 | 86.3 | 15 / 35 | 4253 |
| 5 | 1 | 68.1 | 88.6 | 18 / 35 | 4728 |
| 6 | 2 | 65.4 | 80.0 | 12 / 35 | 4202 |
| 7 | 2 | 67.7 | 85.4 | 14 / 35 | 4462 |
| 8 | 1 | 69.1 | 89.2 | 19 / 35 | 4699 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kc.mini.Mirage 0.2 | 82 | 76% |
| rsalesc.melee.Medina 0.4.5 | 60 | 55% |
| mz.MicroSheep 1.0 | 11 | 91% |
| cx.Princess 1.0 | 11 | 91% |
| arthord.NanoSatanMelee Beta | 4 | 75% |
| sadoner.killer 0.2 | 3 | 100% |

Hadur died in 159 of 280 rounds, at a mean tick of 982. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kc.mini.Mirage 0.2 | 66 | 42% | 126 |
| rsalesc.melee.Medina 0.4.5 | 58 | 36% | 97 |
| sadoner.killer 0.2 | 11 | 7% | 12 |
| cx.Princess 1.0 | 10 | 6% | 17 |
| mz.MicroSheep 1.0 | 7 | 4% | 19 |
| arthord.NanoSatanMelee Beta | 6 | 4% | 8 |
| kurios.DOSexe .9a | 1 | 1% | 1 |

Posture (Hadur's M records, 269 rounds): 195160 melee ticks, 133393 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 48 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (269 rounds): longest scan gap while four or more were alive 48 ticks (269 rounds over 8); rounds whose longest gap at any count was over 8: 269; robots dropped as dead without a death event: 0.

Targeting waves (269 rounds): 56773 sent, 49971 reached their opponent, 7306 virtual hits (14.6% of those reached).

