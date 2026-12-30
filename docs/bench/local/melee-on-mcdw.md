# Bench suite: melee-census-317.txt

## Melee bench: F01

hadur117.Hadur 3.27mcdw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 358 over 8 battles (44.8 per battle, most in one battle 58). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.3 | 92.3 | 181 / 280 | 1.69 | 20.5% | 51704 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mcdw | 1.1 | 20.5% | 181 |
| voidious.Diamond 1.8.28 | 1.9 | 17.9% | 81 |
| sgp.JollyNinja 3.53 | 3.6 | 11.0% | 14 |
| simonton.nano.WeekendObsession_Melee 1.0 | 3.6 | 10.9% | 2 |
| mz.MicroGodMelee 1 | 5.1 | 9.8% | 1 |
| lorneswork.Predator 1.0 | 5.8 | 9.2% | 2 |
| adt.Ar2 1.0 | 6.9 | 7.8% | 0 |
| kawigi.sbf.FloodSonnet 0.9 | 8.0 | 5.3% | 0 |
| skm.butterfly 1.0 | 9.0 | 4.4% | 0 |
| mym.EdgeStalker 1.0 | 10.0 | 3.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.8 | 94.0 | 26 / 35 | 6589 |
| 2 | 1 | 72.3 | 94.0 | 25 / 35 | 6948 |
| 3 | 1 | 71.4 | 91.7 | 24 / 35 | 6604 |
| 4 | 1 | 71.0 | 92.4 | 23 / 35 | 6163 |
| 5 | 2 | 69.5 | 90.5 | 16 / 35 | 5723 |
| 6 | 1 | 70.5 | 89.8 | 20 / 35 | 6492 |
| 7 | 1 | 71.8 | 93.7 | 24 / 35 | 6565 |
| 8 | 1 | 71.8 | 92.7 | 23 / 35 | 6620 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| voidious.Diamond 1.8.28 | 188 | 73% |
| sgp.JollyNinja 3.53 | 25 | 80% |
| mz.MicroGodMelee 1 | 11 | 100% |
| simonton.nano.WeekendObsession_Melee 1.0 | 8 | 75% |
| lorneswork.Predator 1.0 | 5 | 80% |
| skm.butterfly 1.0 | 1 | 100% |

Hadur died in 101 of 280 rounds, at a mean tick of 1386. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| voidious.Diamond 1.8.28 | 61 | 60% | 206 |
| sgp.JollyNinja 3.53 | 14 | 14% | 24 |
| simonton.nano.WeekendObsession_Melee 1.0 | 10 | 10% | 16 |
| lorneswork.Predator 1.0 | 7 | 7% | 10 |
| mz.MicroGodMelee 1 | 5 | 5% | 19 |
| adt.Ar2 1.0 | 3 | 3% | 3 |
| kawigi.sbf.FloodSonnet 0.9 | 0 | 0% | 2 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 265 rounds): 180781 melee ticks, 371958 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 80 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 80 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 1.

Targeting waves (265 rounds): 55241 sent, 49107 reached their opponent, 9575 virtual hits (19.5% of those reached).

## Melee bench: F02

hadur117.Hadur 3.27mcdw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 460 over 8 battles (57.5 per battle, most in one battle 75). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.8 | 88.0 | 169 / 280 | 2.08 | 20.5% | 51558 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mcdw | 1.0 | 20.5% | 169 |
| pulsar.PulsarMax 0.8.9 | 2.6 | 13.4% | 45 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 2.6 | 13.1% | 26 |
| lrem.micro.SpikeSoldier 0.4 | 4.1 | 11.4% | 4 |
| com.cohesiva.robocode.ManOwaR 1.0 | 4.6 | 10.5% | 15 |
| sch.Simone 0.3d | 6.5 | 7.9% | 6 |
| fnc.bandit.Bandit 5.2.0 | 7.1 | 7.6% | 3 |
| Noran.BitchingElk 0.054 | 7.4 | 7.4% | 10 |
| stelo.PatternRobot 1.0 | 9.0 | 4.8% | 2 |
| fullsail.SweetTea 1.1 | 10.0 | 3.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.1 | 88.9 | 23 / 35 | 6451 |
| 2 | 1 | 70.9 | 88.3 | 20 / 35 | 6469 |
| 3 | 1 | 72.0 | 93.0 | 20 / 35 | 6727 |
| 4 | 1 | 70.6 | 86.3 | 19 / 35 | 6414 |
| 5 | 1 | 71.3 | 90.2 | 25 / 35 | 6365 |
| 6 | 1 | 68.6 | 80.3 | 17 / 35 | 6106 |
| 7 | 1 | 72.0 | 91.1 | 22 / 35 | 6726 |
| 8 | 1 | 70.1 | 85.7 | 23 / 35 | 6300 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| pulsar.PulsarMax 0.8.9 | 69 | 68% |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 62 | 82% |
| com.cohesiva.robocode.ManOwaR 1.0 | 26 | 85% |
| Noran.BitchingElk 0.054 | 20 | 70% |
| sch.Simone 0.3d | 19 | 89% |
| lrem.micro.SpikeSoldier 0.4 | 15 | 100% |
| fnc.bandit.Bandit 5.2.0 | 2 | 50% |
| stelo.PatternRobot 1.0 | 1 | 100% |
| fullsail.SweetTea 1.1 | 1 | 100% |

Hadur died in 112 of 280 rounds, at a mean tick of 955. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pulsar.PulsarMax 0.8.9 | 32 | 29% | 79 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 27 | 24% | 78 |
| com.cohesiva.robocode.ManOwaR 1.0 | 15 | 13% | 41 |
| lrem.micro.SpikeSoldier 0.4 | 12 | 11% | 24 |
| sch.Simone 0.3d | 8 | 7% | 24 |
| Noran.BitchingElk 0.054 | 6 | 5% | 16 |
| stelo.PatternRobot 1.0 | 5 | 4% | 9 |
| fnc.bandit.Bandit 5.2.0 | 5 | 4% | 7 |
| fullsail.SweetTea 1.1 | 2 | 2% | 2 |

Posture (Hadur's M records, 265 rounds): 219151 melee ticks, 68389 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 88 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 88 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 72033 sent, 66132 reached their opponent, 11566 virtual hits (17.5% of those reached).

## Melee bench: F03

hadur117.Hadur 3.27mcdw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 417 over 8 battles (52.1 per battle, most in one battle 60). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.3 | 95.8 | 251 / 280 | 1.38 | 22.7% | 62341 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mcdw | 1.0 | 22.7% | 251 |
| radnor.DoctorBob 1.42 | 2.3 | 13.5% | 13 |
| kawigi.nano.Lib 1.0 | 3.3 | 12.3% | 5 |
| vuen.Cake 2.51 | 3.5 | 12.3% | 8 |
| urdos.URDOS 1.3 | 5.3 | 8.7% | 0 |
| adt.Ar1 2.1 | 6.0 | 7.8% | 1 |
| oa.weak.FlyMk1 0.1 | 7.0 | 7.0% | 1 |
| ghent.ArthurPanzergon 1.0.0 | 7.9 | 6.1% | 1 |
| de.simpleworks.robocode.bots.swiBot 1.0 | 9.4 | 4.9% | 0 |
| bwbaugh.nano.Tirunculus 0.0.0a | 9.5 | 4.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.8 | 100.0 | 35 / 35 | 8373 |
| 2 | 1 | 71.8 | 91.7 | 27 / 35 | 7254 |
| 3 | 1 | 72.9 | 94.0 | 30 / 35 | 7873 |
| 4 | 1 | 73.3 | 97.5 | 32 / 35 | 7695 |
| 5 | 1 | 73.0 | 94.6 | 32 / 35 | 7539 |
| 6 | 1 | 74.2 | 95.9 | 33 / 35 | 8103 |
| 7 | 1 | 73.3 | 96.5 | 31 / 35 | 7578 |
| 8 | 1 | 73.5 | 95.9 | 31 / 35 | 7926 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| vuen.Cake 2.51 | 112 | 96% |
| radnor.DoctorBob 1.42 | 80 | 99% |
| kawigi.nano.Lib 1.0 | 43 | 98% |
| oa.weak.FlyMk1 0.1 | 14 | 93% |
| adt.Ar1 2.1 | 6 | 100% |
| urdos.URDOS 1.3 | 3 | 100% |
| ghent.ArthurPanzergon 1.0.0 | 2 | 50% |

Hadur died in 29 of 280 rounds, at a mean tick of 605. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| vuen.Cake 2.51 | 8 | 28% | 105 |
| radnor.DoctorBob 1.42 | 8 | 28% | 75 |
| bwbaugh.nano.Tirunculus 0.0.0a | 6 | 21% | 8 |
| kawigi.nano.Lib 1.0 | 3 | 10% | 36 |
| ghent.ArthurPanzergon 1.0.0 | 2 | 7% | 9 |
| oa.weak.FlyMk1 0.1 | 1 | 3% | 17 |
| urdos.URDOS 1.3 | 1 | 3% | 9 |
| adt.Ar1 2.1 | 0 | 0% | 11 |
| de.simpleworks.robocode.bots.swiBot 1.0 | 0 | 0% | 5 |

Posture (Hadur's M records, 264 rounds): 156832 melee ticks, 45398 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 477 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 146 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 1.

Targeting waves (264 rounds): 46743 sent, 40421 reached their opponent, 11431 virtual hits (28.3% of those reached).

## Melee bench: F04

hadur117.Hadur 3.27mcdw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 295 over 8 battles (36.9 per battle, most in one battle 43). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.7 | 91.3 | 115 / 280 | 1.78 | 20.4% | 56224 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.3 | 20.6% | 150 |
| hadur117.Hadur 3.27mcdw | 1.8 | 20.4% | 115 |
| apc.LeeroyJenkins2 1.0 | 3.0 | 13.3% | 8 |
| TNT.TNT 0.99.1 | 4.1 | 10.7% | 4 |
| josago.Jorgito 0.16 | 4.9 | 9.2% | 3 |
| css.Delitioner 0.11 | 6.0 | 7.2% | 0 |
| tj.zombie1n 1.0.1 | 7.1 | 6.2% | 0 |
| rampancy.Durandal 2.1d | 7.9 | 5.6% | 1 |
| spin.Bugstard 0.012b | 9.1 | 3.6% | 0 |
| sp.Nanos.Ember 1.1 | 9.9 | 3.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 71.3 | 92.1 | 11 / 35 | 6849 |
| 2 | 2 | 72.3 | 91.7 | 15 / 35 | 7329 |
| 3 | 2 | 71.3 | 89.5 | 13 / 35 | 7035 |
| 4 | 2 | 71.8 | 90.2 | 13 / 35 | 7457 |
| 5 | 1 | 71.8 | 91.4 | 16 / 35 | 6880 |
| 6 | 2 | 70.2 | 88.3 | 13 / 35 | 6480 |
| 7 | 2 | 71.4 | 92.4 | 13 / 35 | 6851 |
| 8 | 1 | 73.3 | 94.9 | 21 / 35 | 7343 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 190 | 39% |
| apc.LeeroyJenkins2 1.0 | 28 | 86% |
| TNT.TNT 0.99.1 | 15 | 87% |
| josago.Jorgito 0.16 | 6 | 50% |
| rampancy.Durandal 2.1d | 1 | 0% |

Hadur died in 166 of 280 rounds, at a mean tick of 2291. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 128 | 77% | 205 |
| apc.LeeroyJenkins2 1.0 | 20 | 12% | 41 |
| TNT.TNT 0.99.1 | 9 | 5% | 23 |
| josago.Jorgito 0.16 | 6 | 4% | 9 |
| rampancy.Durandal 2.1d | 1 | 1% | 1 |
| css.Delitioner 0.11 | 1 | 1% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 264 rounds): 241535 melee ticks, 417762 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 79 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 79 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 71287 sent, 65226 reached their opponent, 10183 virtual hits (15.6% of those reached).

## Melee bench: F05

hadur117.Hadur 3.27mcdw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 302 over 8 battles (37.8 per battle, most in one battle 44). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.1 | 83.8 | 89 / 280 | 2.46 | 17.7% | 42404 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mcdw | 1.4 | 17.7% | 89 |
| cb.fire.Firestarter 2.0f | 2.3 | 17.1% | 111 |
| justin.DemonicRage 3.4 | 2.4 | 17.0% | 68 |
| wompi.Numbat 2.1 | 4.0 | 12.1% | 9 |
| ms.Ares 0.19 | 5.4 | 9.1% | 1 |
| axeBots.HataMoto 3.09 | 5.6 | 8.8% | 2 |
| supersample.SuperBoxBot 1.0 | 7.3 | 5.4% | 0 |
| davidalves.net.DuelistMicroMelee 1.4 | 7.8 | 5.1% | 0 |
| GarmBox.Oranges 1.0 | 9.3 | 3.9% | 0 |
| Queens_teamrobot.UltraRazor 1.0 | 9.8 | 3.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.8 | 86.0 | 11 / 35 | 5383 |
| 2 | 1 | 67.9 | 84.1 | 9 / 35 | 5230 |
| 3 | 1 | 69.0 | 85.4 | 13 / 35 | 5719 |
| 4 | 1 | 69.0 | 86.3 | 10 / 35 | 5596 |
| 5 | 2 | 67.4 | 81.3 | 10 / 35 | 5446 |
| 6 | 1 | 68.9 | 85.7 | 16 / 35 | 5210 |
| 7 | 3 | 65.4 | 76.2 | 7 / 35 | 4700 |
| 8 | 1 | 68.1 | 85.4 | 13 / 35 | 5120 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| justin.DemonicRage 3.4 | 88 | 58% |
| cb.fire.Firestarter 2.0f | 60 | 30% |
| wompi.Numbat 2.1 | 18 | 67% |
| axeBots.HataMoto 3.09 | 6 | 100% |
| ms.Ares 0.19 | 2 | 100% |

Hadur died in 191 of 280 rounds, at a mean tick of 1176. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| justin.DemonicRage 3.4 | 81 | 42% | 131 |
| cb.fire.Firestarter 2.0f | 74 | 39% | 95 |
| wompi.Numbat 2.1 | 26 | 14% | 36 |
| ms.Ares 0.19 | 5 | 3% | 8 |
| axeBots.HataMoto 3.09 | 3 | 2% | 8 |
| supersample.SuperBoxBot 1.0 | 2 | 1% | 2 |

Posture (Hadur's M records, 266 rounds): 205412 melee ticks, 143655 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 64 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 64 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 59541 sent, 53064 reached their opponent, 8657 virtual hits (16.3% of those reached).

## Melee bench: F06

hadur117.Hadur 3.27mcdw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 356 over 8 battles (44.5 per battle, most in one battle 52). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.1 | 94.4 | 224 / 280 | 1.50 | 22.2% | 54330 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mcdw | 1.0 | 22.2% | 224 |
| jekl.StoneGhost 0.7 | 2.1 | 14.4% | 19 |
| origin.SleepSiphon 1.7b | 2.9 | 13.0% | 22 |
| pe.minimelee.SandboxMiniMelee 1.1 | 4.3 | 11.4% | 7 |
| mld.Wisdom 1.0 | 4.8 | 10.5% | 1 |
| gg.Wolverine 2.0 | 6.0 | 8.4% | 5 |
| ers.nano.hawk.HawkLA 3.0m | 7.1 | 6.8% | 1 |
| DBall.NUKE 0.1 | 8.0 | 5.8% | 0 |
| spinnercat.Omen 1.0 | 8.9 | 5.2% | 1 |
| sample.Fire 1.0 | 10.0 | 2.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.0 | 94.9 | 26 / 35 | 6786 |
| 2 | 1 | 73.5 | 97.1 | 30 / 35 | 6655 |
| 3 | 1 | 72.5 | 92.1 | 27 / 35 | 6739 |
| 4 | 1 | 73.7 | 95.6 | 29 / 35 | 7111 |
| 5 | 1 | 73.3 | 93.7 | 30 / 35 | 6974 |
| 6 | 1 | 72.6 | 92.4 | 27 / 35 | 6787 |
| 7 | 1 | 73.3 | 94.9 | 28 / 35 | 6724 |
| 8 | 1 | 72.7 | 94.6 | 27 / 35 | 6554 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| jekl.StoneGhost 0.7 | 104 | 94% |
| origin.SleepSiphon 1.7b | 91 | 93% |
| pe.minimelee.SandboxMiniMelee 1.1 | 17 | 94% |
| gg.Wolverine 2.0 | 13 | 85% |
| mld.Wisdom 1.0 | 7 | 100% |
| ers.nano.hawk.HawkLA 3.0m | 6 | 100% |
| DBall.NUKE 0.1 | 1 | 100% |

Hadur died in 56 of 280 rounds, at a mean tick of 794. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| jekl.StoneGhost 0.7 | 18 | 32% | 84 |
| origin.SleepSiphon 1.7b | 17 | 30% | 97 |
| mld.Wisdom 1.0 | 7 | 13% | 24 |
| pe.minimelee.SandboxMiniMelee 1.1 | 6 | 11% | 43 |
| gg.Wolverine 2.0 | 5 | 9% | 13 |
| ers.nano.hawk.HawkLA 3.0m | 2 | 4% | 13 |
| spinnercat.Omen 1.0 | 1 | 2% | 4 |
| DBall.NUKE 0.1 | 0 | 0% | 2 |

Posture (Hadur's M records, 265 rounds): 183722 melee ticks, 57279 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 51 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 51 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 55120 sent, 49002 reached their opponent, 11019 virtual hits (22.5% of those reached).

## Melee bench: F07

hadur117.Hadur 3.27mcdw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 282 over 8 battles (35.3 per battle, most in one battle 43). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.5 | 95.7 | 217 / 280 | 1.39 | 22.8% | 61091 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mcdw | 1.0 | 22.8% | 217 |
| rtk.Tachikoma 1.0 | 2.5 | 15.7% | 25 |
| rsalesc.melee.Monk 0.3.6c | 2.5 | 15.9% | 26 |
| oog.melee.CapuletDroid 1.1 | 4.3 | 11.1% | 6 |
| franzor.Lizt 1.3.1 | 4.8 | 10.4% | 6 |
| lrem.micro.MoggFanatic 0.2 | 6.1 | 8.2% | 0 |
| exauge.GateKeeper 1.1.121g | 6.9 | 7.8% | 0 |
| skm.PateranBotlock2 1.0 | 8.0 | 4.3% | 0 |
| sample.Target 1.0 | 9.3 | 2.2% | 0 |
| drd.Dreadknoght 0.9 | 9.8 | 1.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 75.1 | 97.1 | 29 / 35 | 7643 |
| 2 | 1 | 75.3 | 98.1 | 30 / 35 | 8013 |
| 3 | 1 | 74.5 | 96.5 | 28 / 35 | 7361 |
| 4 | 1 | 73.6 | 91.4 | 25 / 35 | 7744 |
| 5 | 1 | 73.6 | 94.3 | 23 / 35 | 7317 |
| 6 | 1 | 75.1 | 97.8 | 30 / 35 | 7884 |
| 7 | 1 | 74.3 | 94.9 | 26 / 35 | 7600 |
| 8 | 1 | 74.3 | 95.2 | 26 / 35 | 7529 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rtk.Tachikoma 1.0 | 118 | 91% |
| rsalesc.melee.Monk 0.3.6c | 74 | 74% |
| oog.melee.CapuletDroid 1.1 | 35 | 89% |
| franzor.Lizt 1.3.1 | 23 | 83% |
| exauge.GateKeeper 1.1.121g | 5 | 100% |

Hadur died in 63 of 280 rounds, at a mean tick of 1398. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rtk.Tachikoma 1.0 | 23 | 37% | 130 |
| rsalesc.melee.Monk 0.3.6c | 23 | 37% | 90 |
| oog.melee.CapuletDroid 1.1 | 9 | 14% | 39 |
| franzor.Lizt 1.3.1 | 7 | 11% | 7 |
| exauge.GateKeeper 1.1.121g | 1 | 2% | 9 |
| lrem.micro.MoggFanatic 0.2 | 0 | 0% | 3 |
| skm.PateranBotlock2 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 265 rounds): 232741 melee ticks, 169704 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 41 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 41 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 66795 sent, 60807 reached their opponent, 12003 virtual hits (19.7% of those reached).

## Melee bench: F08

hadur117.Hadur 3.27mcdw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 540 over 8 battles (67.5 per battle, most in one battle 76). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.3 | 94.8 | 217 / 280 | 1.47 | 21.9% | 51789 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mcdw | 1.0 | 21.9% | 217 |
| tm.Yuugao 1.0 | 2.5 | 12.6% | 22 |
| shrub.Vapour v159 | 2.6 | 12.7% | 16 |
| Krabb.sliNk.Garm 0.9u | 4.0 | 10.9% | 15 |
| com.spp.robocode.MostlyHarmless 010 | 5.4 | 9.3% | 4 |
| jwst.DAD.DarkAndDarker 1.1 | 6.1 | 8.7% | 5 |
| m3thos.Eva00 1.1 | 6.4 | 8.3% | 1 |
| qualidafial.MajorDick 1.0.1 | 8.0 | 6.5% | 0 |
| SHAM.WOW 1.4 | 9.4 | 4.8% | 0 |
| zyx.nano.BacillusComma 1.0 | 9.6 | 4.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.7 | 97.5 | 31 / 35 | 6958 |
| 2 | 1 | 70.8 | 90.2 | 26 / 35 | 5938 |
| 3 | 1 | 73.4 | 98.1 | 29 / 35 | 6781 |
| 4 | 1 | 71.6 | 92.7 | 25 / 35 | 6380 |
| 5 | 1 | 71.8 | 94.0 | 26 / 35 | 6452 |
| 6 | 1 | 72.5 | 96.2 | 25 / 35 | 6571 |
| 7 | 1 | 71.5 | 93.7 | 25 / 35 | 6253 |
| 8 | 1 | 72.9 | 96.2 | 30 / 35 | 6456 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| tm.Yuugao 1.0 | 80 | 85% |
| shrub.Vapour v159 | 67 | 88% |
| Krabb.sliNk.Garm 0.9u | 45 | 78% |
| com.spp.robocode.MostlyHarmless 010 | 30 | 90% |
| jwst.DAD.DarkAndDarker 1.1 | 14 | 71% |
| m3thos.Eva00 1.1 | 10 | 100% |
| qualidafial.MajorDick 1.0.1 | 6 | 100% |
| SHAM.WOW 1.4 | 1 | 100% |
| zyx.nano.BacillusComma 1.0 | 1 | 100% |

Hadur died in 63 of 280 rounds, at a mean tick of 919. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| tm.Yuugao 1.0 | 18 | 29% | 93 |
| shrub.Vapour v159 | 18 | 29% | 69 |
| Krabb.sliNk.Garm 0.9u | 15 | 24% | 42 |
| com.spp.robocode.MostlyHarmless 010 | 6 | 10% | 31 |
| jwst.DAD.DarkAndDarker 1.1 | 4 | 6% | 21 |
| SHAM.WOW 1.4 | 1 | 2% | 4 |
| zyx.nano.BacillusComma 1.0 | 1 | 2% | 3 |
| m3thos.Eva00 1.1 | 0 | 0% | 12 |
| qualidafial.MajorDick 1.0.1 | 0 | 0% | 3 |

Posture (Hadur's M records, 264 rounds): 189200 melee ticks, 67222 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 71 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 71 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 2.

Targeting waves (264 rounds): 59049 sent, 53001 reached their opponent, 10255 virtual hits (19.3% of those reached).

## Melee bench: F09

hadur117.Hadur 3.27mcdw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 387 over 8 battles (48.4 per battle, most in one battle 56). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.5 | 81.5 | 141 / 280 | 2.67 | 17.9% | 38691 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mcdw | 1.1 | 17.9% | 141 |
| positive.Portia 1.26e | 1.9 | 16.4% | 93 |
| kc.micro.Figment 1.0 | 3.0 | 13.8% | 15 |
| yagami.Tidus 0.11 | 4.5 | 10.2% | 2 |
| pedersen.Grishnakh 1.0 | 4.6 | 10.3% | 19 |
| mc2.enemy.Original 0.9 | 5.9 | 9.0% | 8 |
| dft.Calliope 5.6 | 7.0 | 7.7% | 2 |
| step.nanoPri 1.0 | 8.0 | 6.1% | 0 |
| robar.nano.Assertive_Melee 0.2 | 9.3 | 4.7% | 0 |
| rdm.Dueler 0.4x | 9.8 | 4.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.5 | 84.8 | 19 / 35 | 4670 |
| 2 | 1 | 68.0 | 81.9 | 21 / 35 | 4875 |
| 3 | 2 | 65.3 | 74.3 | 14 / 35 | 4680 |
| 4 | 1 | 66.5 | 79.7 | 15 / 35 | 4632 |
| 5 | 1 | 68.9 | 86.3 | 18 / 35 | 5074 |
| 6 | 1 | 68.5 | 83.8 | 20 / 35 | 4997 |
| 7 | 1 | 67.9 | 82.2 | 17 / 35 | 4824 |
| 8 | 1 | 66.7 | 78.7 | 17 / 35 | 4939 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| positive.Portia 1.26e | 73 | 70% |
| kc.micro.Figment 1.0 | 59 | 92% |
| pedersen.Grishnakh 1.0 | 20 | 55% |
| yagami.Tidus 0.11 | 14 | 93% |
| mc2.enemy.Original 0.9 | 8 | 88% |
| dft.Calliope 5.6 | 5 | 100% |

Hadur died in 139 of 280 rounds, at a mean tick of 726. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| positive.Portia 1.26e | 39 | 28% | 95 |
| kc.micro.Figment 1.0 | 28 | 20% | 78 |
| pedersen.Grishnakh 1.0 | 19 | 14% | 30 |
| mc2.enemy.Original 0.9 | 16 | 12% | 24 |
| yagami.Tidus 0.11 | 16 | 12% | 24 |
| robar.nano.Assertive_Melee 0.2 | 13 | 9% | 14 |
| dft.Calliope 5.6 | 3 | 2% | 9 |
| step.nanoPri 1.0 | 3 | 2% | 3 |
| rdm.Dueler 0.4x | 2 | 1% | 3 |

Posture (Hadur's M records, 266 rounds): 181938 melee ticks, 66763 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 79 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 79 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 57776 sent, 51843 reached their opponent, 8139 virtual hits (15.7% of those reached).

## Melee bench: F10

hadur117.Hadur 3.27mcdw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 426 over 8 battles (53.3 per battle, most in one battle 62). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.2 | 97.0 | 244 / 280 | 1.27 | 22.4% | 56289 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mcdw | 1.0 | 22.4% | 244 |
| DTF.Kludgy 1.2b | 2.6 | 13.6% | 16 |
| ne.Chimera 1.2 | 3.0 | 12.8% | 8 |
| ejb.Polaris 1.0.1 | 3.4 | 12.0% | 8 |
| vStar.RAFzilla 2.15 | 5.5 | 9.7% | 1 |
| tvv.micro.Antares 1.1.1 | 5.5 | 9.7% | 1 |
| kurios.DOSexe .9b | 7.4 | 5.8% | 2 |
| Grystrion.RandomTrackerNOREV 1.0 | 8.4 | 4.8% | 0 |
| sam.Samspin 1.0 | 8.5 | 5.1% | 0 |
| donjezza.Muncho 1.0 | 9.8 | 4.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.6 | 97.8 | 30 / 35 | 7253 |
| 2 | 1 | 73.0 | 95.2 | 29 / 35 | 7273 |
| 3 | 1 | 72.1 | 93.7 | 29 / 35 | 6530 |
| 4 | 1 | 73.1 | 97.5 | 30 / 35 | 6846 |
| 5 | 1 | 73.6 | 97.5 | 30 / 35 | 7406 |
| 6 | 1 | 73.4 | 99.0 | 33 / 35 | 6705 |
| 7 | 1 | 73.4 | 97.1 | 31 / 35 | 7405 |
| 8 | 1 | 73.1 | 98.1 | 32 / 35 | 6871 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| DTF.Kludgy 1.2b | 101 | 89% |
| ne.Chimera 1.2 | 63 | 92% |
| ejb.Polaris 1.0.1 | 55 | 98% |
| vStar.RAFzilla 2.15 | 21 | 95% |
| tvv.micro.Antares 1.1.1 | 10 | 100% |
| kurios.DOSexe .9b | 7 | 100% |
| donjezza.Muncho 1.0 | 2 | 100% |
| Grystrion.RandomTrackerNOREV 1.0 | 2 | 100% |

Hadur died in 36 of 280 rounds, at a mean tick of 964. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| DTF.Kludgy 1.2b | 19 | 53% | 105 |
| ne.Chimera 1.2 | 9 | 25% | 54 |
| ejb.Polaris 1.0.1 | 2 | 6% | 54 |
| kurios.DOSexe .9b | 2 | 6% | 16 |
| tvv.micro.Antares 1.1.1 | 2 | 6% | 14 |
| vStar.RAFzilla 2.15 | 1 | 3% | 24 |
| sam.Samspin 1.0 | 1 | 3% | 6 |
| Grystrion.RandomTrackerNOREV 1.0 | 0 | 0% | 2 |
| donjezza.Muncho 1.0 | 0 | 0% | 2 |

Posture (Hadur's M records, 264 rounds): 184162 melee ticks, 72144 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 42 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 42 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 57302 sent, 51114 reached their opponent, 9635 virtual hits (18.9% of those reached).

## Melee bench: F11

hadur117.Hadur 3.27mcdw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 387 over 8 battles (48.4 per battle, most in one battle 58). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.3 | 86.8 | 142 / 280 | 2.19 | 18.7% | 39945 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mcdw | 1.0 | 18.7% | 142 |
| rz.Aleph 0.34 | 2.0 | 15.4% | 64 |
| cx.mini.Nimrod 0.55 | 3.0 | 12.6% | 25 |
| djc.DynaBot 0.1.1 | 4.3 | 10.4% | 9 |
| rdt199.Warlord 0.73 | 5.3 | 9.3% | 17 |
| br2.MobyDickBot 1.6 | 5.9 | 8.7% | 14 |
| uji.YellohFellah 1.0 | 7.1 | 7.8% | 8 |
| KiraNL.Chupacabra 0.4 | 7.8 | 7.3% | 3 |
| jeremyreeder.Vincent 2011.12.09 | 9.3 | 5.4% | 0 |
| stelo.MirrorNano 1.3 | 9.5 | 4.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.6 | 86.0 | 19 / 35 | 5158 |
| 2 | 1 | 69.5 | 88.9 | 21 / 35 | 5209 |
| 3 | 1 | 68.6 | 87.3 | 22 / 35 | 4930 |
| 4 | 1 | 69.1 | 89.2 | 16 / 35 | 5273 |
| 5 | 1 | 67.1 | 86.7 | 14 / 35 | 4551 |
| 6 | 1 | 67.3 | 83.2 | 13 / 35 | 4965 |
| 7 | 1 | 69.7 | 92.7 | 20 / 35 | 4962 |
| 8 | 1 | 66.5 | 80.3 | 17 / 35 | 4897 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rz.Aleph 0.34 | 80 | 66% |
| cx.mini.Nimrod 0.55 | 34 | 76% |
| djc.DynaBot 0.1.1 | 30 | 87% |
| rdt199.Warlord 0.73 | 23 | 70% |
| br2.MobyDickBot 1.6 | 12 | 50% |
| uji.YellohFellah 1.0 | 11 | 73% |
| KiraNL.Chupacabra 0.4 | 5 | 100% |
| jeremyreeder.Vincent 2011.12.09 | 1 | 100% |

Hadur died in 139 of 280 rounds, at a mean tick of 881. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rz.Aleph 0.34 | 52 | 37% | 113 |
| cx.mini.Nimrod 0.55 | 27 | 19% | 46 |
| rdt199.Warlord 0.73 | 20 | 14% | 42 |
| uji.YellohFellah 1.0 | 12 | 9% | 18 |
| djc.DynaBot 0.1.1 | 11 | 8% | 31 |
| br2.MobyDickBot 1.6 | 11 | 8% | 16 |
| KiraNL.Chupacabra 0.4 | 4 | 3% | 10 |
| stelo.MirrorNano 1.3 | 1 | 1% | 2 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 266 rounds): 206294 melee ticks, 55072 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 50 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 50 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 63347 sent, 57257 reached their opponent, 8199 virtual hits (14.3% of those reached).

## Melee bench: F12

hadur117.Hadur 3.27mcdw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 356 over 8 battles (44.5 per battle, most in one battle 56). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.9 | 87.7 | 169 / 280 | 2.10 | 19.1% | 38991 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mcdw | 1.0 | 19.1% | 169 |
| bts.wiki.RipCurl 0.9b | 2.1 | 13.9% | 37 |
| nat.PallasHawk 1.0 | 3.3 | 12.7% | 43 |
| darkcanuck.Leon 1.01 | 3.8 | 12.3% | 17 |
| brainfade.melee.Genghis 0.36 | 4.9 | 10.3% | 7 |
| jrm.Test0 1.0 | 6.0 | 8.4% | 2 |
| cs.sheldor.Talon 1.1 | 7.6 | 6.5% | 0 |
| jp.Perpy 16.0 | 7.8 | 6.4% | 1 |
| stuff.Vlad 0.1 | 9.1 | 5.4% | 0 |
| jaybot.bots.Oddball 4.0 | 9.5 | 4.9% | 4 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.0 | 88.9 | 22 / 35 | 5327 |
| 2 | 1 | 68.9 | 88.6 | 20 / 35 | 4783 |
| 3 | 1 | 68.9 | 87.3 | 25 / 35 | 4632 |
| 4 | 1 | 68.1 | 86.3 | 19 / 35 | 4465 |
| 5 | 1 | 69.4 | 89.5 | 20 / 35 | 4997 |
| 6 | 1 | 68.0 | 84.4 | 19 / 35 | 4980 |
| 7 | 1 | 70.0 | 90.8 | 24 / 35 | 5058 |
| 8 | 1 | 68.2 | 86.0 | 20 / 35 | 4749 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| bts.wiki.RipCurl 0.9b | 72 | 78% |
| nat.PallasHawk 1.0 | 52 | 67% |
| darkcanuck.Leon 1.01 | 42 | 90% |
| brainfade.melee.Genghis 0.36 | 30 | 90% |
| jrm.Test0 1.0 | 6 | 100% |
| jaybot.bots.Oddball 4.0 | 3 | 100% |
| jp.Perpy 16.0 | 1 | 100% |
| cs.sheldor.Talon 1.1 | 1 | 100% |

Hadur died in 111 of 280 rounds, at a mean tick of 675. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| bts.wiki.RipCurl 0.9b | 32 | 29% | 80 |
| nat.PallasHawk 1.0 | 24 | 22% | 60 |
| darkcanuck.Leon 1.01 | 16 | 14% | 66 |
| jrm.Test0 1.0 | 15 | 14% | 23 |
| brainfade.melee.Genghis 0.36 | 12 | 11% | 30 |
| cs.sheldor.Talon 1.1 | 4 | 4% | 6 |
| jaybot.bots.Oddball 4.0 | 4 | 4% | 6 |
| jp.Perpy 16.0 | 3 | 3% | 5 |
| stuff.Vlad 0.1 | 1 | 1% | 1 |

Posture (Hadur's M records, 268 rounds): 168480 melee ticks, 45110 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 87 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (268 rounds): longest scan gap while four or more were alive 41 ticks (268 rounds over 8); rounds whose longest gap at any count was over 8: 268; robots dropped as dead without a death event: 1.

Targeting waves (268 rounds): 54860 sent, 48498 reached their opponent, 8599 virtual hits (17.7% of those reached).

## Melee bench: F13

hadur117.Hadur 3.27mcdw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 303 over 8 battles (37.9 per battle, most in one battle 43). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.8 | 85.5 | 123 / 280 | 2.30 | 17.7% | 39719 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mcdw | 1.4 | 17.7% | 123 |
| ags.Glacier 0.2.11 | 1.9 | 16.5% | 59 |
| mn.Combat 3.25.0 | 2.8 | 15.7% | 71 |
| shinh.Entangled 0.3 | 4.4 | 12.1% | 17 |
| gh.micro.Gruweltje 0.7 | 4.6 | 11.5% | 10 |
| apc.Colossus2 0.17 | 6.1 | 7.6% | 1 |
| stelo.Wang 1.0 | 7.1 | 6.2% | 0 |
| ayk.WallHugger 1.0 | 8.4 | 4.7% | 0 |
| maribo.FollowFire 1 | 8.4 | 4.7% | 0 |
| sample.Tracker 1.0 | 10.0 | 3.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.6 | 89.5 | 19 / 35 | 5355 |
| 2 | 2 | 66.5 | 81.9 | 14 / 35 | 4490 |
| 3 | 1 | 67.8 | 86.7 | 16 / 35 | 4913 |
| 4 | 3 | 66.0 | 80.0 | 10 / 35 | 4700 |
| 5 | 1 | 68.1 | 87.3 | 15 / 35 | 4980 |
| 6 | 1 | 70.3 | 91.1 | 18 / 35 | 5561 |
| 7 | 1 | 66.3 | 81.6 | 13 / 35 | 4740 |
| 8 | 1 | 68.1 | 86.0 | 18 / 35 | 4980 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| ags.Glacier 0.2.11 | 76 | 63% |
| mn.Combat 3.25.0 | 69 | 77% |
| shinh.Entangled 0.3 | 22 | 77% |
| gh.micro.Gruweltje 0.7 | 8 | 50% |
| stelo.Wang 1.0 | 1 | 100% |

Hadur died in 158 of 280 rounds, at a mean tick of 840. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| ags.Glacier 0.2.11 | 67 | 42% | 107 |
| mn.Combat 3.25.0 | 45 | 28% | 107 |
| shinh.Entangled 0.3 | 24 | 15% | 37 |
| gh.micro.Gruweltje 0.7 | 15 | 9% | 22 |
| maribo.FollowFire 1 | 3 | 2% | 3 |
| apc.Colossus2 0.17 | 2 | 1% | 3 |
| stelo.Wang 1.0 | 1 | 1% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 265 rounds): 192925 melee ticks, 79608 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 64 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 64 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 53815 sent, 47180 reached their opponent, 7563 virtual hits (16.0% of those reached).

## Melee bench: F14

hadur117.Hadur 3.27mcdw against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 260 over 8 battles (32.5 per battle, most in one battle 38). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.7 | 98.4 | 265 / 280 | 1.13 | 25.9% | 58548 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mcdw | 1.0 | 25.9% | 265 |
| simonton.micro.Sprout 1.1.3 | 2.0 | 16.6% | 9 |
| sanyi.mikrobi.Roberto 1.0 | 3.8 | 10.8% | 2 |
| Lo_Ian.Gandalf_V4 4.0 | 4.3 | 10.3% | 1 |
| dmh.robocode.robot.RedDwarf 0.4 | 5.5 | 9.4% | 0 |
| co.edu.usb.rc.LidisTron 1.0 | 5.8 | 9.4% | 0 |
| sheldor.micro.PointInLineRRAL 1.0 | 5.8 | 9.4% | 3 |
| pa.Improved 1.0 | 8.0 | 6.6% | 0 |
| sample.TrackFire 1.0 | 9.0 | 1.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.9 | 99.6 | 34 / 35 | 7399 |
| 2 | 1 | 74.5 | 97.9 | 33 / 35 | 7245 |
| 3 | 1 | 75.4 | 100.0 | 35 / 35 | 7438 |
| 4 | 1 | 75.0 | 100.0 | 35 / 35 | 7249 |
| 5 | 1 | 74.6 | 96.8 | 31 / 35 | 7514 |
| 6 | 1 | 74.5 | 96.8 | 31 / 35 | 7615 |
| 7 | 1 | 74.6 | 99.6 | 34 / 35 | 7202 |
| 8 | 1 | 73.9 | 96.8 | 32 / 35 | 6886 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| simonton.micro.Sprout 1.1.3 | 169 | 97% |
| sanyi.mikrobi.Roberto 1.0 | 44 | 98% |
| sheldor.micro.PointInLineRRAL 1.0 | 38 | 100% |
| co.edu.usb.rc.LidisTron 1.0 | 8 | 100% |
| pa.Improved 1.0 | 5 | 100% |
| dmh.robocode.robot.RedDwarf 0.4 | 3 | 100% |
| Lo_Ian.Gandalf_V4 4.0 | 2 | 100% |

Hadur died in 15 of 280 rounds, at a mean tick of 741. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| simonton.micro.Sprout 1.1.3 | 7 | 47% | 149 |
| sheldor.micro.PointInLineRRAL 1.0 | 3 | 20% | 39 |
| sanyi.mikrobi.Roberto 1.0 | 2 | 13% | 49 |
| co.edu.usb.rc.LidisTron 1.0 | 2 | 13% | 10 |
| Lo_Ian.Gandalf_V4 4.0 | 1 | 7% | 9 |
| dmh.robocode.robot.RedDwarf 0.4 | 0 | 0% | 10 |
| pa.Improved 1.0 | 0 | 0% | 6 |
| sample.TrackFire 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 264 rounds): 158552 melee ticks, 70601 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 64 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 64 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 45099 sent, 39856 reached their opponent, 10842 virtual hits (27.2% of those reached).

## Melee bench: F15

hadur117.Hadur 3.27mcdw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 422 over 8 battles (52.8 per battle, most in one battle 67). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.9 | 91.5 | 202 / 280 | 1.77 | 21.3% | 52381 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mcdw | 1.0 | 21.3% | 202 |
| emp.Yngwie 1.11 | 2.4 | 13.6% | 43 |
| kawigi.micro.Shiz 1.1 | 3.0 | 13.2% | 20 |
| mld.DustBunny 3.8 | 3.6 | 12.1% | 5 |
| cb.nano.Insomnia 1.0 | 5.3 | 9.3% | 4 |
| kawigi.robot.Girl 1.2 | 5.8 | 9.2% | 6 |
| lambdaxy.TBot 0.1 | 7.5 | 6.6% | 0 |
| Grystrion.TrackerWO 1.0 | 7.8 | 6.4% | 0 |
| divineomega.TrialBot 0.003 | 9.3 | 4.4% | 0 |
| com.cgarias.rc.AdvancedTrackerII 1.0 | 9.5 | 3.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.3 | 94.0 | 26 / 35 | 7273 |
| 2 | 1 | 71.0 | 88.6 | 21 / 35 | 6548 |
| 3 | 1 | 70.6 | 87.0 | 21 / 35 | 6502 |
| 4 | 1 | 72.8 | 94.6 | 28 / 35 | 6686 |
| 5 | 1 | 73.1 | 95.9 | 31 / 35 | 6509 |
| 6 | 1 | 71.7 | 92.1 | 26 / 35 | 6251 |
| 7 | 1 | 72.1 | 92.4 | 26 / 35 | 6307 |
| 8 | 1 | 70.6 | 87.3 | 23 / 35 | 6305 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| emp.Yngwie 1.11 | 100 | 89% |
| kawigi.micro.Shiz 1.1 | 55 | 89% |
| mld.DustBunny 3.8 | 35 | 94% |
| kawigi.robot.Girl 1.2 | 23 | 96% |
| divineomega.TrialBot 0.003 | 4 | 100% |
| Grystrion.TrackerWO 1.0 | 3 | 100% |
| cb.nano.Insomnia 1.0 | 2 | 100% |

Hadur died in 78 of 280 rounds, at a mean tick of 890. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| emp.Yngwie 1.11 | 30 | 38% | 136 |
| kawigi.micro.Shiz 1.1 | 17 | 22% | 47 |
| cb.nano.Insomnia 1.0 | 12 | 15% | 16 |
| kawigi.robot.Girl 1.2 | 7 | 9% | 18 |
| mld.DustBunny 3.8 | 6 | 8% | 37 |
| divineomega.TrialBot 0.003 | 3 | 4% | 14 |
| Grystrion.TrackerWO 1.0 | 1 | 1% | 6 |
| lambdaxy.TBot 0.1 | 1 | 1% | 3 |
| com.cgarias.rc.AdvancedTrackerII 1.0 | 1 | 1% | 2 |

Posture (Hadur's M records, 266 rounds): 204158 melee ticks, 74317 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 47 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 47 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 64775 sent, 58545 reached their opponent, 10370 virtual hits (17.7% of those reached).

## Melee bench: F16

hadur117.Hadur 3.27mcdw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 370 over 8 battles (46.3 per battle, most in one battle 52). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.5 | 95.3 | 230 / 280 | 1.43 | 22.6% | 56360 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mcdw | 1.0 | 22.6% | 230 |
| gh.Griezel 0.5.2 | 2.3 | 15.1% | 28 |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 2.8 | 13.7% | 0 |
| techdude.forest.FlamingForest 1.1 | 4.4 | 10.1% | 19 |
| bvh.fnr.Fenrir 0.36l | 4.6 | 9.5% | 1 |
| tvv.nano.Polaris 1.2 | 6.1 | 8.2% | 2 |
| stelo.IntrinsicVolatility 1.4 | 6.9 | 7.3% | 0 |
| asd.Cthulhu 1.3 | 8.3 | 5.0% | 0 |
| repositorio.NanoStep 1.0 | 9.0 | 4.5% | 0 |
| divineomega.DivineBot 1.9.4.5 | 9.8 | 4.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.8 | 97.5 | 31 / 35 | 6854 |
| 2 | 1 | 73.5 | 94.3 | 28 / 35 | 7049 |
| 3 | 1 | 73.5 | 95.9 | 29 / 35 | 7084 |
| 4 | 1 | 74.1 | 96.2 | 30 / 35 | 7403 |
| 5 | 1 | 73.1 | 94.3 | 27 / 35 | 7173 |
| 6 | 1 | 73.8 | 97.1 | 30 / 35 | 7008 |
| 7 | 1 | 72.9 | 93.7 | 26 / 35 | 6933 |
| 8 | 1 | 73.0 | 93.3 | 29 / 35 | 6856 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| gh.Griezel 0.5.2 | 140 | 92% |
| techdude.forest.FlamingForest 1.1 | 52 | 87% |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 34 | 100% |
| bvh.fnr.Fenrir 0.36l | 13 | 100% |
| stelo.IntrinsicVolatility 1.4 | 6 | 100% |
| tvv.nano.Polaris 1.2 | 3 | 100% |

Hadur died in 50 of 280 rounds, at a mean tick of 1034. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| gh.Griezel 0.5.2 | 19 | 38% | 129 |
| techdude.forest.FlamingForest 1.1 | 15 | 30% | 54 |
| bvh.fnr.Fenrir 0.36l | 7 | 14% | 22 |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 4 | 8% | 50 |
| stelo.IntrinsicVolatility 1.4 | 2 | 4% | 12 |
| tvv.nano.Polaris 1.2 | 2 | 4% | 8 |
| divineomega.DivineBot 1.9.4.5 | 1 | 2% | 3 |
| repositorio.NanoStep 1.0 | 0 | 0% | 1 |
| asd.Cthulhu 1.3 | 0 | 0% | 1 |

Posture (Hadur's M records, 265 rounds): 218203 melee ticks, 100967 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 34 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 34 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 68008 sent, 62029 reached their opponent, 10785 virtual hits (17.4% of those reached).

## Melee bench: F17

hadur117.Hadur 3.27mcdw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 481 over 8 battles (60.1 per battle, most in one battle 80). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.5 | 91.7 | 197 / 280 | 1.74 | 21.7% | 56657 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mcdw | 1.0 | 21.7% | 197 |
| et.Predator 1.8 | 2.5 | 13.4% | 17 |
| oog.melee.Mercutio 1.0 | 2.6 | 13.0% | 34 |
| cx.BlestPain 1.41 | 4.0 | 11.9% | 26 |
| ahf.NanoAndrew .4 | 4.9 | 10.6% | 5 |
| maribo.melee.BMV 0.1 | 6.4 | 8.3% | 0 |
| nic.Nicator 2.4 | 6.6 | 8.4% | 0 |
| edu.otg.spr.TheTeacher 1.2 | 8.4 | 5.3% | 1 |
| tex.Longbot 0.4 | 8.6 | 5.3% | 0 |
| goblin.Bender 2.4 | 10.0 | 2.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.1 | 89.8 | 20 / 35 | 7259 |
| 2 | 1 | 72.8 | 93.3 | 26 / 35 | 7041 |
| 3 | 1 | 72.7 | 92.7 | 25 / 35 | 7115 |
| 4 | 1 | 73.0 | 94.3 | 27 / 35 | 6938 |
| 5 | 1 | 72.2 | 91.1 | 25 / 35 | 6937 |
| 6 | 1 | 72.6 | 92.4 | 24 / 35 | 7159 |
| 7 | 1 | 73.2 | 94.3 | 27 / 35 | 7306 |
| 8 | 1 | 71.3 | 86.0 | 23 / 35 | 6902 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| et.Predator 1.8 | 83 | 88% |
| oog.melee.Mercutio 1.0 | 74 | 78% |
| cx.BlestPain 1.41 | 50 | 84% |
| ahf.NanoAndrew .4 | 12 | 92% |
| maribo.melee.BMV 0.1 | 7 | 100% |
| edu.otg.spr.TheTeacher 1.2 | 4 | 75% |
| nic.Nicator 2.4 | 2 | 100% |
| tex.Longbot 0.4 | 1 | 100% |

Hadur died in 84 of 280 rounds, at a mean tick of 983. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| oog.melee.Mercutio 1.0 | 27 | 32% | 82 |
| et.Predator 1.8 | 21 | 25% | 84 |
| cx.BlestPain 1.41 | 18 | 21% | 66 |
| ahf.NanoAndrew .4 | 10 | 12% | 27 |
| maribo.melee.BMV 0.1 | 4 | 5% | 7 |
| edu.otg.spr.TheTeacher 1.2 | 2 | 2% | 8 |
| nic.Nicator 2.4 | 2 | 2% | 2 |
| goblin.Bender 2.4 | 0 | 0% | 1 |
| tex.Longbot 0.4 | 0 | 0% | 1 |

Posture (Hadur's M records, 264 rounds): 205543 melee ticks, 123307 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 56 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 56 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 65043 sent, 59125 reached their opponent, 12232 virtual hits (20.7% of those reached).

## Melee bench: F18

hadur117.Hadur 3.27mcdw against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 462 over 8 battles (57.8 per battle, most in one battle 69). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.9 | 93.9 | 217 / 280 | 1.49 | 23.8% | 46964 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mcdw | 1.0 | 23.8% | 217 |
| agd.Mooserwirt2 2.7 | 2.4 | 14.0% | 28 |
| uji.DBH 1.1 | 2.6 | 13.0% | 18 |
| sigterm.Sigterm 1.0 | 4.5 | 10.2% | 7 |
| ratosh.Nobo 0.21 | 5.4 | 9.5% | 2 |
| kawigi.mini.Fhqwhgads 1.1 | 5.9 | 9.1% | 4 |
| spinnercat.Robovirus 2.718 | 6.4 | 8.6% | 2 |
| stelo.WangRobot 1.0 | 8.1 | 6.2% | 2 |
| WarfaJibril.Jibril_Warfa_Andromeda 1.11 | 8.8 | 5.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.9 | 95.7 | 28 / 35 | 6174 |
| 2 | 1 | 72.2 | 95.7 | 28 / 35 | 5934 |
| 3 | 1 | 73.0 | 97.1 | 29 / 35 | 6228 |
| 4 | 1 | 69.5 | 87.9 | 21 / 35 | 5504 |
| 5 | 1 | 70.8 | 91.4 | 26 / 35 | 5443 |
| 6 | 1 | 72.0 | 93.6 | 28 / 35 | 5920 |
| 7 | 1 | 72.4 | 94.3 | 28 / 35 | 6027 |
| 8 | 1 | 72.6 | 95.7 | 29 / 35 | 5734 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| uji.DBH 1.1 | 70 | 90% |
| agd.Mooserwirt2 2.7 | 70 | 87% |
| sigterm.Sigterm 1.0 | 40 | 93% |
| kawigi.mini.Fhqwhgads 1.1 | 26 | 88% |
| ratosh.Nobo 0.21 | 18 | 100% |
| spinnercat.Robovirus 2.718 | 7 | 71% |
| stelo.WangRobot 1.0 | 5 | 100% |
| WarfaJibril.Jibril_Warfa_Andromeda 1.11 | 4 | 100% |

Hadur died in 63 of 280 rounds, at a mean tick of 875. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| agd.Mooserwirt2 2.7 | 24 | 38% | 70 |
| uji.DBH 1.1 | 18 | 29% | 64 |
| sigterm.Sigterm 1.0 | 8 | 13% | 41 |
| kawigi.mini.Fhqwhgads 1.1 | 6 | 10% | 43 |
| spinnercat.Robovirus 2.718 | 4 | 6% | 16 |
| ratosh.Nobo 0.21 | 2 | 3% | 26 |
| stelo.WangRobot 1.0 | 1 | 2% | 8 |
| WarfaJibril.Jibril_Warfa_Andromeda 1.11 | 0 | 0% | 9 |

Posture (Hadur's M records, 264 rounds): 169676 melee ticks, 64335 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 49 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 49 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 2.

Targeting waves (264 rounds): 50349 sent, 44751 reached their opponent, 9867 virtual hits (22.0% of those reached).

## Melee bench: F19

hadur117.Hadur 3.27mcdw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 368 over 8 battles (46.0 per battle, most in one battle 55). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.4 | 97.7 | 261 / 280 | 1.20 | 23.3% | 57473 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mcdw | 1.0 | 23.3% | 261 |
| davidalves.net.DuelistMiniMelee 1.2 | 2.0 | 14.9% | 5 |
| krillr.mini.JointStrike 2.0.0 | 3.5 | 11.6% | 4 |
| mld.Infinity 2.2 | 3.9 | 11.7% | 4 |
| erdnis.Rover 0.3 | 4.6 | 10.7% | 3 |
| patson.PatsonTestBot 1.0 | 6.3 | 7.9% | 1 |
| mbh.Mbh 0.1 | 7.0 | 7.2% | 1 |
| pac.ABC 2.1 | 8.0 | 6.0% | 1 |
| pbg.R2D2 1.0 | 8.8 | 5.5% | 0 |
| pedersen.Moron 2.0 | 10.0 | 1.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.1 | 98.4 | 32 / 35 | 6969 |
| 2 | 1 | 74.4 | 97.5 | 32 / 35 | 7200 |
| 3 | 1 | 74.8 | 98.1 | 33 / 35 | 7690 |
| 4 | 1 | 74.4 | 97.8 | 33 / 35 | 7058 |
| 5 | 1 | 75.2 | 100.0 | 35 / 35 | 7360 |
| 6 | 1 | 74.1 | 97.1 | 32 / 35 | 6997 |
| 7 | 1 | 74.0 | 97.8 | 32 / 35 | 6840 |
| 8 | 1 | 74.3 | 95.2 | 32 / 35 | 7359 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| davidalves.net.DuelistMiniMelee 1.2 | 169 | 100% |
| krillr.mini.JointStrike 2.0.0 | 44 | 93% |
| erdnis.Rover 0.3 | 21 | 100% |
| mld.Infinity 2.2 | 18 | 100% |
| patson.PatsonTestBot 1.0 | 10 | 90% |
| mbh.Mbh 0.1 | 2 | 100% |
| pac.ABC 2.1 | 1 | 0% |
| pbg.R2D2 1.0 | 1 | 100% |

Hadur died in 19 of 280 rounds, at a mean tick of 638. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| krillr.mini.JointStrike 2.0.0 | 5 | 26% | 46 |
| erdnis.Rover 0.3 | 4 | 21% | 35 |
| davidalves.net.DuelistMiniMelee 1.2 | 3 | 16% | 82 |
| patson.PatsonTestBot 1.0 | 3 | 16% | 28 |
| mbh.Mbh 0.1 | 2 | 11% | 20 |
| pac.ABC 2.1 | 2 | 11% | 9 |
| mld.Infinity 2.2 | 0 | 0% | 38 |
| pbg.R2D2 1.0 | 0 | 0% | 15 |

Posture (Hadur's M records, 264 rounds): 161397 melee ticks, 50116 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 40 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 40 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 2.

Targeting waves (264 rounds): 52642 sent, 46590 reached their opponent, 10438 virtual hits (22.4% of those reached).

## Melee bench: F20

hadur117.Hadur 3.27mcdw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 307 over 8 battles (38.4 per battle, most in one battle 52). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.3 | 94.3 | 210 / 280 | 1.51 | 22.6% | 59627 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mcdw | 1.0 | 22.6% | 210 |
| trm.Wrekt 1.1.6.f | 2.0 | 14.9% | 30 |
| fwb.Nine 1.0.1 | 3.4 | 11.2% | 17 |
| catcat20.Rabbit 0.001 | 3.9 | 11.0% | 20 |
| nz.jdc.nano.GridFu 1.0 | 4.8 | 10.2% | 4 |
| m3thos.mini.Eva01 0.5.5 | 6.0 | 8.5% | 0 |
| bayen.nut.Squirrel 1.615 | 7.1 | 6.7% | 0 |
| ntc.ControlledChaos 1.1.4 | 8.3 | 5.7% | 0 |
| djdjdj.NanoSkunk10 1.0 | 8.9 | 4.9% | 0 |
| sample.MyFirstJuniorRobot 1.0 | 9.8 | 4.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.6 | 94.6 | 27 / 35 | 7650 |
| 2 | 1 | 73.5 | 95.2 | 27 / 35 | 7445 |
| 3 | 1 | 72.3 | 91.7 | 22 / 35 | 7184 |
| 4 | 1 | 73.5 | 94.9 | 25 / 35 | 7648 |
| 5 | 1 | 74.2 | 95.9 | 28 / 35 | 7736 |
| 6 | 1 | 72.3 | 91.7 | 27 / 35 | 7005 |
| 7 | 1 | 73.5 | 95.2 | 26 / 35 | 7405 |
| 8 | 1 | 73.7 | 95.2 | 28 / 35 | 7554 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| trm.Wrekt 1.1.6.f | 111 | 86% |
| catcat20.Rabbit 0.001 | 60 | 83% |
| fwb.Nine 1.0.1 | 52 | 88% |
| m3thos.mini.Eva01 0.5.5 | 9 | 100% |
| nz.jdc.nano.GridFu 1.0 | 9 | 78% |
| ntc.ControlledChaos 1.1.4 | 1 | 100% |
| sample.MyFirstJuniorRobot 1.0 | 1 | 100% |

Hadur died in 71 of 280 rounds, at a mean tick of 1077. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| trm.Wrekt 1.1.6.f | 32 | 45% | 120 |
| catcat20.Rabbit 0.001 | 15 | 21% | 78 |
| fwb.Nine 1.0.1 | 13 | 18% | 27 |
| nz.jdc.nano.GridFu 1.0 | 4 | 6% | 20 |
| bayen.nut.Squirrel 1.615 | 3 | 4% | 6 |
| m3thos.mini.Eva01 0.5.5 | 1 | 1% | 16 |
| ntc.ControlledChaos 1.1.4 | 1 | 1% | 6 |
| djdjdj.NanoSkunk10 1.0 | 1 | 1% | 4 |
| sample.MyFirstJuniorRobot 1.0 | 0 | 0% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 265 rounds): 214967 melee ticks, 81270 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 71 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 71 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 63455 sent, 57472 reached their opponent, 12358 virtual hits (21.5% of those reached).

## Melee bench: F21

hadur117.Hadur 3.27mcdw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 261 over 8 battles (32.6 per battle, most in one battle 43). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.2 | 94.6 | 225 / 280 | 1.48 | 22.3% | 55559 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mcdw | 1.0 | 22.3% | 225 |
| eem.EvBot v4.6.16 | 2.0 | 15.6% | 38 |
| dummy.mini.Scimitar 1.01 | 3.0 | 13.9% | 9 |
| cf.RiO.RiOx 4.2.1 | 4.0 | 11.9% | 4 |
| eld.Hmm 1.0 | 5.0 | 8.1% | 5 |
| oa.weak.BotherBot 0.1 | 6.5 | 6.6% | 0 |
| fire219.CatBot 1.0 | 7.4 | 6.0% | 0 |
| PSW.Relentless 0.1 | 8.1 | 5.7% | 0 |
| el.JumpShoot 0.2 | 8.3 | 5.5% | 0 |
| arthord.MannyPacquiao Beta | 9.8 | 4.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.2 | 87.3 | 24 / 35 | 6364 |
| 2 | 1 | 73.0 | 96.8 | 29 / 35 | 6772 |
| 3 | 1 | 73.3 | 94.0 | 28 / 35 | 7018 |
| 4 | 1 | 73.6 | 94.0 | 30 / 35 | 7206 |
| 5 | 1 | 73.0 | 94.0 | 26 / 35 | 6961 |
| 6 | 1 | 74.5 | 97.5 | 31 / 35 | 7547 |
| 7 | 1 | 73.4 | 97.5 | 28 / 35 | 6835 |
| 8 | 1 | 73.6 | 96.2 | 29 / 35 | 6856 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.EvBot v4.6.16 | 178 | 90% |
| dummy.mini.Scimitar 1.01 | 32 | 88% |
| cf.RiO.RiOx 4.2.1 | 31 | 97% |
| eld.Hmm 1.0 | 6 | 100% |
| el.JumpShoot 0.2 | 1 | 100% |

Hadur died in 56 of 280 rounds, at a mean tick of 1032. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.EvBot v4.6.16 | 27 | 48% | 131 |
| dummy.mini.Scimitar 1.01 | 13 | 23% | 79 |
| cf.RiO.RiOx 4.2.1 | 10 | 18% | 40 |
| eld.Hmm 1.0 | 2 | 4% | 22 |
| PSW.Relentless 0.1 | 2 | 4% | 2 |
| el.JumpShoot 0.2 | 1 | 2% | 2 |
| fire219.CatBot 1.0 | 1 | 2% | 2 |
| oa.weak.BotherBot 0.1 | 0 | 0% | 2 |

Posture (Hadur's M records, 265 rounds): 221120 melee ticks, 99783 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 48 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 48 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 61633 sent, 55649 reached their opponent, 9736 virtual hits (17.5% of those reached).

## Melee bench: F22

hadur117.Hadur 3.27mcdw against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 371 over 8 battles (46.4 per battle, most in one battle 58). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.0 | 88.9 | 162 / 280 | 1.89 | 21.3% | 40755 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mcdw | 1.0 | 21.3% | 162 |
| pe.SandboxDT 2.71m | 2.1 | 16.8% | 54 |
| kvk.HebusLeTroll 0.35 | 2.9 | 15.9% | 32 |
| jlm.javaDisturbance 0.59 | 4.0 | 13.2% | 22 |
| bigpete.Stewie 1.0 | 5.0 | 10.6% | 8 |
| yk.JahRoslav 1.1 | 6.3 | 6.6% | 0 |
| tad.Dalek98 0.98 | 7.3 | 5.7% | 1 |
| gg.Squaraus 0.6 | 8.1 | 5.3% | 0 |
| pbg.NinjaX 1.2 | 8.4 | 4.6% | 2 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.2 | 90.7 | 20 / 35 | 4904 |
| 2 | 1 | 71.4 | 92.1 | 23 / 35 | 5407 |
| 3 | 1 | 69.7 | 88.9 | 21 / 35 | 4958 |
| 4 | 1 | 68.7 | 85.7 | 17 / 35 | 4976 |
| 5 | 1 | 71.0 | 92.1 | 22 / 35 | 5264 |
| 6 | 1 | 68.0 | 83.2 | 17 / 35 | 4734 |
| 7 | 1 | 71.1 | 91.8 | 25 / 35 | 5123 |
| 8 | 1 | 69.7 | 86.4 | 17 / 35 | 5389 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| pe.SandboxDT 2.71m | 73 | 70% |
| kvk.HebusLeTroll 0.35 | 69 | 78% |
| jlm.javaDisturbance 0.59 | 54 | 78% |
| bigpete.Stewie 1.0 | 16 | 69% |
| tad.Dalek98 0.98 | 2 | 100% |
| pbg.NinjaX 1.2 | 2 | 0% |
| gg.Squaraus 0.6 | 1 | 100% |
| yk.JahRoslav 1.1 | 1 | 100% |

Hadur died in 118 of 280 rounds, at a mean tick of 929. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pe.SandboxDT 2.71m | 41 | 35% | 101 |
| jlm.javaDisturbance 0.59 | 33 | 28% | 68 |
| kvk.HebusLeTroll 0.35 | 28 | 24% | 72 |
| bigpete.Stewie 1.0 | 7 | 6% | 21 |
| yk.JahRoslav 1.1 | 4 | 3% | 6 |
| pbg.NinjaX 1.2 | 3 | 3% | 5 |
| tad.Dalek98 0.98 | 2 | 2% | 5 |
| gg.Squaraus 0.6 | 0 | 0% | 1 |

Posture (Hadur's M records, 266 rounds): 201284 melee ticks, 73387 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 26 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 26 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 57306 sent, 51896 reached their opponent, 7235 virtual hits (13.9% of those reached).

## Melee bench: F23

hadur117.Hadur 3.27mcdw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 230 over 8 battles (28.8 per battle, most in one battle 35). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 75.6 | 98.2 | 261 / 280 | 1.16 | 24.1% | 61114 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mcdw | 1.0 | 24.1% | 261 |
| pe.SandboxLump 1.52 | 2.0 | 15.9% | 15 |
| cre.Karolos 0.32 | 3.0 | 13.6% | 2 |
| stelo.AreaTargetingBot 1.1 | 4.1 | 10.0% | 0 |
| stelo.RamTrackSurfer 1.2 | 5.1 | 9.3% | 1 |
| cw.megas.Blade 0.8 | 6.4 | 8.5% | 0 |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 6.4 | 8.5% | 1 |
| sample.Walls 1.0 | 8.0 | 7.0% | 0 |
| cli.WasteOfAmmo 1.0 | 9.1 | 2.2% | 0 |
| rrh.Iwillfindyou 2.0 | 9.9 | 1.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 75.2 | 97.8 | 33 / 35 | 7430 |
| 2 | 1 | 75.7 | 98.1 | 32 / 35 | 7942 |
| 3 | 1 | 75.5 | 96.5 | 32 / 35 | 7818 |
| 4 | 1 | 75.4 | 96.8 | 33 / 35 | 7731 |
| 5 | 1 | 75.6 | 99.0 | 32 / 35 | 7384 |
| 6 | 1 | 76.1 | 99.0 | 33 / 35 | 7809 |
| 7 | 1 | 75.5 | 99.0 | 33 / 35 | 7272 |
| 8 | 1 | 76.1 | 99.0 | 33 / 35 | 7728 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| pe.SandboxLump 1.52 | 134 | 93% |
| cre.Karolos 0.32 | 93 | 100% |
| stelo.RamTrackSurfer 1.2 | 25 | 100% |
| stelo.AreaTargetingBot 1.1 | 9 | 100% |
| sample.Walls 1.0 | 4 | 100% |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 4 | 75% |
| rrh.Iwillfindyou 2.0 | 1 | 100% |

Hadur died in 19 of 280 rounds, at a mean tick of 796. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pe.SandboxLump 1.52 | 13 | 68% | 126 |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 3 | 16% | 8 |
| cre.Karolos 0.32 | 2 | 11% | 77 |
| stelo.RamTrackSurfer 1.2 | 1 | 5% | 34 |
| stelo.AreaTargetingBot 1.1 | 0 | 0% | 13 |
| cw.megas.Blade 0.8 | 0 | 0% | 8 |
| sample.Walls 1.0 | 0 | 0% | 5 |
| rrh.Iwillfindyou 2.0 | 0 | 0% | 2 |

Posture (Hadur's M records, 264 rounds): 152197 melee ticks, 60939 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 42 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 42 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 44683 sent, 38555 reached their opponent, 11693 virtual hits (30.3% of those reached).

## Melee bench: F24

hadur117.Hadur 3.27mcdw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 344 over 8 battles (43.0 per battle, most in one battle 57). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.3 | 87.3 | 157 / 280 | 2.14 | 19.1% | 41801 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mcdw | 1.0 | 19.1% | 157 |
| florent.XSeries.X2 0.12 | 2.8 | 13.4% | 32 |
| rz.GlowBlowMelee 1.4 | 2.9 | 13.6% | 40 |
| davidalves.Phoenix 0.54 | 4.0 | 12.2% | 34 |
| pedersen.Ugluk 1.1.1 | 4.4 | 11.6% | 12 |
| oog.melee.Corsair 1.0 | 6.0 | 10.1% | 4 |
| stelo.SoJNanoMelee 1.1 | 7.6 | 5.3% | 2 |
| lunchie.Lunchbox 0.93 | 7.6 | 5.6% | 1 |
| as.FrankTheTank 1.3 | 9.4 | 4.6% | 0 |
| evd.X1 0.01 | 9.4 | 4.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.3 | 83.8 | 20 / 35 | 5152 |
| 2 | 1 | 68.3 | 84.8 | 15 / 35 | 5194 |
| 3 | 1 | 69.8 | 88.9 | 21 / 35 | 5436 |
| 4 | 1 | 69.3 | 87.9 | 20 / 35 | 4986 |
| 5 | 1 | 69.2 | 88.3 | 20 / 35 | 5232 |
| 6 | 1 | 70.9 | 91.1 | 25 / 35 | 5496 |
| 7 | 1 | 68.6 | 85.4 | 17 / 35 | 5094 |
| 8 | 1 | 69.7 | 88.6 | 19 / 35 | 5211 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rz.GlowBlowMelee 1.4 | 65 | 74% |
| florent.XSeries.X2 0.12 | 45 | 82% |
| davidalves.Phoenix 0.54 | 42 | 64% |
| pedersen.Ugluk 1.1.1 | 39 | 87% |
| oog.melee.Corsair 1.0 | 11 | 91% |
| lunchie.Lunchbox 0.93 | 1 | 0% |
| stelo.SoJNanoMelee 1.1 | 1 | 100% |

Hadur died in 124 of 280 rounds, at a mean tick of 779. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| florent.XSeries.X2 0.12 | 33 | 27% | 69 |
| davidalves.Phoenix 0.54 | 33 | 27% | 60 |
| rz.GlowBlowMelee 1.4 | 27 | 22% | 74 |
| pedersen.Ugluk 1.1.1 | 17 | 14% | 31 |
| oog.melee.Corsair 1.0 | 8 | 6% | 29 |
| stelo.SoJNanoMelee 1.1 | 2 | 2% | 6 |
| lunchie.Lunchbox 0.93 | 2 | 2% | 6 |
| evd.X1 0.01 | 1 | 1% | 2 |
| as.FrankTheTank 1.3 | 0 | 0% | 2 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 265 rounds): 180758 melee ticks, 66916 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 71 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 71 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 56753 sent, 50337 reached their opponent, 8980 virtual hits (17.8% of those reached).

## Melee bench: F25

hadur117.Hadur 3.27mcdw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 378 over 8 battles (47.3 per battle, most in one battle 62). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.3 | 89.8 | 200 / 280 | 1.92 | 20.3% | 41780 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mcdw | 1.0 | 20.3% | 200 |
| voidious.mini.BrokenSword 2.0.3 | 2.5 | 13.2% | 24 |
| voidious.micro.BlitzBat 1.05 | 3.0 | 12.9% | 15 |
| jdw.Hurricane 1.4 | 3.8 | 11.6% | 21 |
| gre.svman4.Morfeas 1.4.1 | 5.5 | 8.8% | 3 |
| ds.Oo 2.2 | 5.6 | 9.0% | 8 |
| awesomeness.Elite 1.0 | 7.4 | 6.9% | 3 |
| adt.Ar2 1.1 | 7.6 | 6.7% | 2 |
| gjr.Cephalosporin 0.1 | 8.6 | 5.9% | 4 |
| amk.ChumbaMini 0.2 | 10.0 | 4.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.3 | 90.8 | 25 / 35 | 5105 |
| 2 | 1 | 67.5 | 81.3 | 17 / 35 | 5107 |
| 3 | 1 | 70.5 | 91.4 | 27 / 35 | 5133 |
| 4 | 1 | 70.9 | 90.8 | 26 / 35 | 5334 |
| 5 | 1 | 71.7 | 93.3 | 30 / 35 | 5483 |
| 6 | 1 | 70.1 | 88.9 | 24 / 35 | 5248 |
| 7 | 1 | 70.1 | 87.3 | 24 / 35 | 5302 |
| 8 | 1 | 71.3 | 94.3 | 27 / 35 | 5068 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| voidious.mini.BrokenSword 2.0.3 | 65 | 88% |
| voidious.micro.BlitzBat 1.05 | 63 | 92% |
| jdw.Hurricane 1.4 | 46 | 89% |
| ds.Oo 2.2 | 12 | 92% |
| gre.svman4.Morfeas 1.4.1 | 12 | 83% |
| awesomeness.Elite 1.0 | 7 | 100% |
| gjr.Cephalosporin 0.1 | 6 | 83% |
| adt.Ar2 1.1 | 6 | 100% |
| amk.ChumbaMini 0.2 | 5 | 100% |

Hadur died in 80 of 280 rounds, at a mean tick of 607. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| voidious.mini.BrokenSword 2.0.3 | 19 | 24% | 67 |
| voidious.micro.BlitzBat 1.05 | 16 | 20% | 60 |
| jdw.Hurricane 1.4 | 16 | 20% | 51 |
| ds.Oo 2.2 | 7 | 9% | 28 |
| adt.Ar2 1.1 | 6 | 8% | 15 |
| gjr.Cephalosporin 0.1 | 6 | 8% | 13 |
| gre.svman4.Morfeas 1.4.1 | 5 | 6% | 22 |
| awesomeness.Elite 1.0 | 4 | 5% | 15 |
| amk.ChumbaMini 0.2 | 1 | 1% | 7 |

Posture (Hadur's M records, 265 rounds): 160186 melee ticks, 37307 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 32 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 32 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 54629 sent, 48639 reached their opponent, 8397 virtual hits (17.3% of those reached).

## Melee bench: F26

hadur117.Hadur 3.27mcdw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 408 over 8 battles (51.0 per battle, most in one battle 57). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.2 | 95.4 | 227 / 280 | 1.42 | 22.9% | 62200 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mcdw | 1.0 | 22.9% | 227 |
| ak.Fermat 2.0 | 2.3 | 14.3% | 25 |
| shu.nitro.LENIN .T34 | 3.4 | 12.2% | 13 |
| lrem.Spectre 0.4.4 | 3.4 | 12.3% | 10 |
| js.PinBall 1.6 | 5.3 | 10.0% | 2 |
| jaybot.adv.bots.JayBot 2.0 | 6.0 | 9.4% | 2 |
| gh.mini.GrubbmOne 1.0 | 7.1 | 7.5% | 0 |
| fullsail.LaxativeTeaTwo 1.0 | 7.6 | 6.9% | 1 |
| sample.SpinBot 1.0 | 9.0 | 3.4% | 0 |
| logiblocs.SittingDroid 1.0 | 10.0 | 1.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.2 | 95.2 | 29 / 35 | 7554 |
| 2 | 1 | 74.0 | 94.3 | 27 / 35 | 7921 |
| 3 | 1 | 74.5 | 96.8 | 29 / 35 | 7869 |
| 4 | 1 | 75.5 | 98.7 | 33 / 35 | 8259 |
| 5 | 1 | 73.8 | 94.9 | 26 / 35 | 7780 |
| 6 | 1 | 73.2 | 95.2 | 28 / 35 | 7042 |
| 7 | 1 | 75.0 | 95.9 | 31 / 35 | 8303 |
| 8 | 1 | 73.2 | 91.7 | 24 / 35 | 7472 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| ak.Fermat 2.0 | 92 | 83% |
| shu.nitro.LENIN .T34 | 66 | 94% |
| lrem.Spectre 0.4.4 | 59 | 90% |
| jaybot.adv.bots.JayBot 2.0 | 16 | 100% |
| js.PinBall 1.6 | 13 | 92% |
| fullsail.LaxativeTeaTwo 1.0 | 5 | 100% |
| gh.mini.GrubbmOne 1.0 | 1 | 100% |

Hadur died in 53 of 280 rounds, at a mean tick of 907. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| ak.Fermat 2.0 | 23 | 43% | 95 |
| lrem.Spectre 0.4.4 | 13 | 25% | 57 |
| shu.nitro.LENIN .T34 | 10 | 19% | 75 |
| js.PinBall 1.6 | 5 | 9% | 21 |
| jaybot.adv.bots.JayBot 2.0 | 1 | 2% | 17 |
| gh.mini.GrubbmOne 1.0 | 1 | 2% | 6 |
| fullsail.LaxativeTeaTwo 1.0 | 0 | 0% | 8 |
| sample.SpinBot 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 265 rounds): 199722 melee ticks, 65238 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 29 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 29 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 61402 sent, 55343 reached their opponent, 12958 virtual hits (23.4% of those reached).

## Melee bench: F27

hadur117.Hadur 3.27mcdw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 342 over 8 battles (42.8 per battle, most in one battle 56). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.1 | 90.2 | 225 / 280 | 1.89 | 21.1% | 50371 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mcdw | 1.1 | 21.1% | 225 |
| mk.Alpha 0.2.1 | 2.3 | 12.8% | 30 |
| EH.Eagle 1.0.6 | 2.9 | 11.5% | 4 |
| sheldor.melee.nano.TestMelee 0.1 | 4.8 | 9.7% | 6 |
| wee.Gem 1.8.4 | 5.3 | 9.4% | 9 |
| techdude.kombat.FlamingKombat 1.5 | 6.0 | 8.8% | 4 |
| joe.ADinosaur 1.0 | 7.1 | 7.7% | 1 |
| throxbot.ThroxBot 0.1 | 7.3 | 8.2% | 1 |
| caimano.Furia_Ceca 0.22 | 8.6 | 6.3% | 1 |
| cs.Grudge 1.0 | 9.8 | 4.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.3 | 97.1 | 33 / 35 | 6823 |
| 2 | 1 | 72.2 | 94.6 | 31 / 35 | 6481 |
| 3 | 1 | 72.3 | 95.6 | 29 / 35 | 6270 |
| 4 | 1 | 72.5 | 97.1 | 30 / 35 | 6160 |
| 5 | 1 | 72.7 | 95.2 | 32 / 35 | 6641 |
| 6 | 1 | 72.0 | 90.8 | 28 / 35 | 6538 |
| 7 | 1 | 70.6 | 91.1 | 28 / 35 | 5848 |
| 8 | 2 | 62.9 | 59.7 | 14 / 35 | 5610 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| mk.Alpha 0.2.1 | 120 | 92% |
| EH.Eagle 1.0.6 | 55 | 100% |
| throxbot.ThroxBot 0.1 | 19 | 100% |
| techdude.kombat.FlamingKombat 1.5 | 9 | 100% |
| wee.Gem 1.8.4 | 9 | 89% |
| joe.ADinosaur 1.0 | 8 | 88% |
| sheldor.melee.nano.TestMelee 0.1 | 8 | 100% |
| caimano.Furia_Ceca 0.22 | 8 | 100% |

Hadur died in 55 of 280 rounds, at a mean tick of 518. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| mk.Alpha 0.2.1 | 16 | 29% | 106 |
| cs.Grudge 1.0 | 9 | 16% | 10 |
| joe.ADinosaur 1.0 | 7 | 13% | 15 |
| sheldor.melee.nano.TestMelee 0.1 | 6 | 11% | 21 |
| EH.Eagle 1.0.6 | 5 | 9% | 68 |
| throxbot.ThroxBot 0.1 | 4 | 7% | 18 |
| wee.Gem 1.8.4 | 4 | 7% | 17 |
| caimano.Furia_Ceca 0.22 | 3 | 5% | 10 |
| techdude.kombat.FlamingKombat 1.5 | 1 | 2% | 15 |

Posture (Hadur's M records, 265 rounds): 159641 melee ticks, 40272 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 48 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 48 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 1.

Targeting waves (265 rounds): 51029 sent, 44962 reached their opponent, 10799 virtual hits (24.0% of those reached).

## Melee bench: F28

hadur117.Hadur 3.27mcdw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 410 over 8 battles (51.3 per battle, most in one battle 56). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.1 | 91.3 | 205 / 280 | 1.78 | 20.1% | 40923 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mcdw | 1.0 | 20.1% | 205 |
| kid.test.NightFox .2 | 2.0 | 14.7% | 34 |
| uji.Antique 1.0 | 3.1 | 11.7% | 20 |
| qohnil.blot.BlotBot 3.61 | 4.3 | 10.6% | 9 |
| pfvicm.Sobieski 7.2.3b | 4.8 | 10.0% | 3 |
| ahr.ice.Ice 1.0.2 | 6.4 | 8.3% | 6 |
| amk.ChumbaWumba 0.3 | 6.5 | 8.2% | 3 |
| matt.advanced.Katana 1.0 | 8.5 | 5.8% | 0 |
| stelo.Lifestealer 1.0 | 9.0 | 5.4% | 0 |
| stelo.PianistNano 1.2 | 9.5 | 5.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.3 | 91.4 | 27 / 35 | 5107 |
| 2 | 1 | 70.4 | 92.7 | 26 / 35 | 5190 |
| 3 | 1 | 70.2 | 92.4 | 26 / 35 | 4976 |
| 4 | 1 | 69.4 | 90.2 | 25 / 35 | 4883 |
| 5 | 1 | 70.7 | 93.7 | 28 / 35 | 5016 |
| 6 | 1 | 71.1 | 93.7 | 28 / 35 | 5443 |
| 7 | 1 | 69.1 | 86.3 | 23 / 35 | 5089 |
| 8 | 1 | 69.7 | 90.5 | 22 / 35 | 5219 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kid.test.NightFox .2 | 115 | 94% |
| uji.Antique 1.0 | 56 | 89% |
| qohnil.blot.BlotBot 3.61 | 16 | 81% |
| pfvicm.Sobieski 7.2.3b | 14 | 100% |
| ahr.ice.Ice 1.0.2 | 9 | 89% |
| amk.ChumbaWumba 0.3 | 7 | 100% |
| stelo.PianistNano 1.2 | 3 | 100% |
| matt.advanced.Katana 1.0 | 2 | 100% |

Hadur died in 76 of 280 rounds, at a mean tick of 644. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kid.test.NightFox .2 | 19 | 25% | 63 |
| uji.Antique 1.0 | 15 | 20% | 79 |
| pfvicm.Sobieski 7.2.3b | 15 | 20% | 32 |
| amk.ChumbaWumba 0.3 | 10 | 13% | 23 |
| qohnil.blot.BlotBot 3.61 | 8 | 11% | 42 |
| ahr.ice.Ice 1.0.2 | 6 | 8% | 27 |
| stelo.Lifestealer 1.0 | 2 | 3% | 4 |
| matt.advanced.Katana 1.0 | 1 | 1% | 6 |
| stelo.PianistNano 1.2 | 0 | 0% | 2 |

Posture (Hadur's M records, 267 rounds): 168312 melee ticks, 50071 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 43 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 43 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 1.

Targeting waves (267 rounds): 54611 sent, 48525 reached their opponent, 7658 virtual hits (15.8% of those reached).

## Melee bench: F29

hadur117.Hadur 3.27mcdw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 319 over 8 battles (39.9 per battle, most in one battle 47). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.7 | 90.5 | 193 / 280 | 1.85 | 21.0% | 46575 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mcdw | 1.0 | 21.0% | 193 |
| deewiant.Anomaly 0.2 | 2.5 | 14.5% | 36 |
| zyx.mega.YersiniaPestis 3.1 | 2.5 | 14.6% | 41 |
| myl.micro.Troodon 1.10 | 4.1 | 12.0% | 5 |
| jok.PheonixM 0.1.2 | 4.9 | 10.2% | 5 |
| ph.melee.ArcherME 0.3 | 6.0 | 8.1% | 1 |
| fullsail.TimbotNoPrediction 1.0 | 7.0 | 6.5% | 0 |
| DBall.Anarchy 0.1 | 8.3 | 4.9% | 0 |
| ap.Frederick 1.1 | 9.0 | 4.5% | 0 |
| jangs.ns51 1.0 | 9.8 | 3.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.3 | 96.2 | 27 / 35 | 6146 |
| 2 | 1 | 70.0 | 84.8 | 21 / 35 | 5376 |
| 3 | 1 | 69.5 | 83.5 | 19 / 35 | 5400 |
| 4 | 1 | 73.0 | 94.6 | 29 / 35 | 6003 |
| 5 | 1 | 72.0 | 89.8 | 21 / 35 | 6224 |
| 6 | 1 | 73.2 | 96.2 | 28 / 35 | 5947 |
| 7 | 1 | 71.6 | 90.2 | 25 / 35 | 5909 |
| 8 | 1 | 71.0 | 88.9 | 23 / 35 | 5570 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| deewiant.Anomaly 0.2 | 94 | 87% |
| zyx.mega.YersiniaPestis 3.1 | 72 | 86% |
| myl.micro.Troodon 1.10 | 26 | 100% |
| jok.PheonixM 0.1.2 | 15 | 100% |
| ph.melee.ArcherME 0.3 | 3 | 100% |
| jangs.ns51 1.0 | 2 | 100% |
| ap.Frederick 1.1 | 2 | 100% |
| fullsail.TimbotNoPrediction 1.0 | 1 | 100% |

Hadur died in 87 of 280 rounds, at a mean tick of 896. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| deewiant.Anomaly 0.2 | 38 | 44% | 116 |
| zyx.mega.YersiniaPestis 3.1 | 32 | 37% | 97 |
| myl.micro.Troodon 1.10 | 10 | 11% | 28 |
| jok.PheonixM 0.1.2 | 3 | 3% | 24 |
| ph.melee.ArcherME 0.3 | 2 | 2% | 8 |
| fullsail.TimbotNoPrediction 1.0 | 1 | 1% | 3 |
| jangs.ns51 1.0 | 1 | 1% | 1 |
| DBall.Anarchy 0.1 | 0 | 0% | 2 |

Posture (Hadur's M records, 264 rounds): 207915 melee ticks, 85949 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 56 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 56 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 64680 sent, 58716 reached their opponent, 9209 virtual hits (15.7% of those reached).

## Melee bench: F30

hadur117.Hadur 3.27mcdw against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 285 over 8 battles (35.6 per battle, most in one battle 43). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.2 | 83.7 | 135 / 280 | 2.30 | 20.2% | 41252 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mcdw | 1.0 | 20.2% | 135 |
| darkcanuck.B26354 1.06 | 2.5 | 15.4% | 53 |
| oog.melee.Capulet 1.2 | 2.9 | 14.6% | 45 |
| stelo.PastFuture 2.3.2 | 3.6 | 13.8% | 26 |
| intruder.PrairieWolf 2.61 | 5.8 | 9.1% | 9 |
| tripphippy.Alice 1.1 | 6.4 | 8.7% | 7 |
| fowl3628800.LightningBolt 2.6.0 | 6.8 | 7.5% | 4 |
| ntc.Opposite 1.5 | 7.1 | 7.7% | 1 |
| GarmBox.Anger 1.0 | 9.0 | 3.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 66.5 | 81.8 | 12 / 35 | 4674 |
| 2 | 1 | 68.3 | 83.2 | 14 / 35 | 5347 |
| 3 | 1 | 68.8 | 87.9 | 20 / 35 | 4786 |
| 4 | 1 | 67.4 | 80.7 | 16 / 35 | 5163 |
| 5 | 1 | 70.6 | 89.6 | 21 / 35 | 5733 |
| 6 | 1 | 67.7 | 80.7 | 18 / 35 | 5128 |
| 7 | 1 | 67.6 | 81.4 | 15 / 35 | 4935 |
| 8 | 1 | 68.9 | 84.6 | 19 / 35 | 5486 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| darkcanuck.B26354 1.06 | 69 | 68% |
| oog.melee.Capulet 1.2 | 58 | 74% |
| stelo.PastFuture 2.3.2 | 26 | 77% |
| intruder.PrairieWolf 2.61 | 15 | 73% |
| fowl3628800.LightningBolt 2.6.0 | 10 | 70% |
| tripphippy.Alice 1.1 | 9 | 67% |
| ntc.Opposite 1.5 | 1 | 100% |

Hadur died in 145 of 280 rounds, at a mean tick of 935. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| darkcanuck.B26354 1.06 | 47 | 32% | 100 |
| oog.melee.Capulet 1.2 | 34 | 23% | 76 |
| stelo.PastFuture 2.3.2 | 29 | 20% | 49 |
| tripphippy.Alice 1.1 | 11 | 8% | 17 |
| intruder.PrairieWolf 2.61 | 10 | 7% | 19 |
| fowl3628800.LightningBolt 2.6.0 | 10 | 7% | 13 |
| ntc.Opposite 1.5 | 4 | 3% | 6 |

Posture (Hadur's M records, 267 rounds): 204445 melee ticks, 70848 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 74 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 74 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 57957 sent, 52229 reached their opponent, 9285 virtual hits (17.8% of those reached).

## Melee bench: F31

hadur117.Hadur 3.27mcdw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 382 over 8 battles (47.8 per battle, most in one battle 59). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.7 | 83.6 | 118 / 280 | 2.48 | 17.8% | 38323 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mcdw | 1.4 | 17.8% | 118 |
| abc.Shadow 3.84i | 1.6 | 17.2% | 83 |
| gh.mini.Griezel 0.2 | 3.0 | 13.4% | 59 |
| d414.nano.Quantum 1.0.0 | 4.3 | 11.2% | 6 |
| spinnercat.micro.Tyger 0.1 | 4.8 | 10.8% | 9 |
| gh.nano.Grofvuil 0.2 | 6.1 | 8.7% | 3 |
| timmit.nano.TimDog 0.33 | 7.0 | 6.3% | 2 |
| fm.mammillarias 1.3 | 8.6 | 5.1% | 0 |
| Gecko.ultimateGeckoBot 1.0 | 9.0 | 4.9% | 0 |
| tlp.ThreeLeggedPig 1 | 9.3 | 4.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.1 | 87.0 | 13 / 35 | 4850 |
| 2 | 1 | 66.5 | 80.6 | 14 / 35 | 4704 |
| 3 | 2 | 67.5 | 82.9 | 14 / 35 | 4858 |
| 4 | 1 | 67.4 | 83.8 | 15 / 35 | 4605 |
| 5 | 2 | 67.5 | 82.5 | 14 / 35 | 4651 |
| 6 | 1 | 68.6 | 87.0 | 17 / 35 | 4862 |
| 7 | 2 | 67.1 | 80.6 | 13 / 35 | 4708 |
| 8 | 1 | 68.7 | 84.1 | 18 / 35 | 5085 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| abc.Shadow 3.84i | 101 | 66% |
| gh.mini.Griezel 0.2 | 45 | 49% |
| d414.nano.Quantum 1.0.0 | 15 | 100% |
| spinnercat.micro.Tyger 0.1 | 12 | 67% |
| gh.nano.Grofvuil 0.2 | 5 | 80% |
| timmit.nano.TimDog 0.33 | 2 | 50% |
| tlp.ThreeLeggedPig 1 | 1 | 100% |

Hadur died in 162 of 280 rounds, at a mean tick of 839. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| abc.Shadow 3.84i | 65 | 40% | 125 |
| gh.mini.Griezel 0.2 | 43 | 27% | 70 |
| spinnercat.micro.Tyger 0.1 | 17 | 10% | 26 |
| d414.nano.Quantum 1.0.0 | 12 | 7% | 26 |
| timmit.nano.TimDog 0.33 | 8 | 5% | 12 |
| fm.mammillarias 1.3 | 7 | 4% | 7 |
| gh.nano.Grofvuil 0.2 | 6 | 4% | 8 |
| Gecko.ultimateGeckoBot 1.0 | 4 | 2% | 4 |
| tlp.ThreeLeggedPig 1 | 0 | 0% | 1 |

Posture (Hadur's M records, 264 rounds): 195732 melee ticks, 58209 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 65 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 65 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 1.

Targeting waves (264 rounds): 60273 sent, 53921 reached their opponent, 8788 virtual hits (16.3% of those reached).

## Melee bench: F32

hadur117.Hadur 3.27mcdw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 400 over 8 battles (50.0 per battle, most in one battle 60). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.6 | 92.3 | 214 / 280 | 1.69 | 20.5% | 45455 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mcdw | 1.0 | 20.5% | 214 |
| kawigi.sbf.FloodHT 0.9.2 | 2.0 | 14.5% | 35 |
| apc.botM 3.0 | 3.1 | 11.2% | 18 |
| lxx.ConceptA 0.8 | 4.8 | 9.9% | 2 |
| vjik.UnViolation 1.1 | 5.0 | 9.6% | 6 |
| bayen.UbaMicro 1.4 | 5.5 | 9.1% | 2 |
| panzer.Panzer 0.2 | 6.9 | 8.0% | 1 |
| yk.JahMicro 1.0 | 8.4 | 6.7% | 1 |
| conscience.Electron 1.3g | 8.6 | 6.2% | 0 |
| donjezza.Jezza 1.0 | 9.8 | 4.4% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.6 | 92.1 | 27 / 35 | 5731 |
| 2 | 1 | 69.3 | 87.6 | 25 / 35 | 5540 |
| 3 | 1 | 70.8 | 92.1 | 28 / 35 | 5683 |
| 4 | 1 | 68.9 | 87.9 | 24 / 35 | 5211 |
| 5 | 1 | 69.9 | 91.1 | 24 / 35 | 5663 |
| 6 | 1 | 71.4 | 94.3 | 27 / 35 | 5841 |
| 7 | 1 | 72.2 | 97.8 | 30 / 35 | 6107 |
| 8 | 1 | 71.7 | 95.6 | 29 / 35 | 5679 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kawigi.sbf.FloodHT 0.9.2 | 128 | 90% |
| apc.botM 3.0 | 39 | 90% |
| lxx.ConceptA 0.8 | 16 | 94% |
| bayen.UbaMicro 1.4 | 15 | 100% |
| yk.JahMicro 1.0 | 13 | 92% |
| vjik.UnViolation 1.1 | 12 | 83% |
| panzer.Panzer 0.2 | 7 | 100% |
| donjezza.Jezza 1.0 | 3 | 100% |
| conscience.Electron 1.3g | 2 | 100% |

Hadur died in 66 of 280 rounds, at a mean tick of 696. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kawigi.sbf.FloodHT 0.9.2 | 19 | 29% | 114 |
| lxx.ConceptA 0.8 | 14 | 21% | 23 |
| apc.botM 3.0 | 11 | 17% | 50 |
| panzer.Panzer 0.2 | 9 | 14% | 10 |
| vjik.UnViolation 1.1 | 5 | 8% | 39 |
| bayen.UbaMicro 1.4 | 5 | 8% | 25 |
| conscience.Electron 1.3g | 2 | 3% | 3 |
| yk.JahMicro 1.0 | 1 | 2% | 11 |
| donjezza.Jezza 1.0 | 0 | 0% | 3 |

Posture (Hadur's M records, 265 rounds): 159408 melee ticks, 70451 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 79 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 79 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 52077 sent, 45825 reached their opponent, 8619 virtual hits (18.8% of those reached).

## Melee bench: F33

hadur117.Hadur 3.27mcdw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 428 over 8 battles (53.5 per battle, most in one battle 63). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.6 | 91.3 | 195 / 280 | 1.78 | 20.9% | 47250 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mcdw | 1.0 | 20.9% | 195 |
| maribo.Quester 0.3 | 2.0 | 15.6% | 43 |
| sheldor.melee.nano.NaturalScience 1.2.1 | 3.1 | 12.4% | 12 |
| gre.svman4.Leonidas 1.3.2 | 3.9 | 11.2% | 19 |
| labg.Cataclysm 2.05 | 5.3 | 9.6% | 8 |
| kinsen.melee.Angsaichmophobia 1.8c | 6.0 | 8.6% | 3 |
| baal.nano.N 1.42 | 6.8 | 8.2% | 0 |
| zyx.micro.Ant 1.1 | 8.3 | 5.6% | 0 |
| sanja.First 0.1 | 8.8 | 5.0% | 0 |
| com.blogspot.malinkody.DestrobotMalin 1.0 | 10.0 | 2.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.8 | 89.5 | 22 / 35 | 5660 |
| 2 | 1 | 70.5 | 87.6 | 22 / 35 | 5577 |
| 3 | 1 | 70.4 | 88.3 | 21 / 35 | 5475 |
| 4 | 1 | 72.5 | 94.9 | 27 / 35 | 5964 |
| 5 | 1 | 72.5 | 94.6 | 27 / 35 | 6196 |
| 6 | 1 | 73.0 | 94.9 | 28 / 35 | 6225 |
| 7 | 1 | 71.0 | 89.5 | 23 / 35 | 5819 |
| 8 | 1 | 72.1 | 91.4 | 25 / 35 | 6334 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| maribo.Quester 0.3 | 101 | 86% |
| sheldor.melee.nano.NaturalScience 1.2.1 | 54 | 94% |
| gre.svman4.Leonidas 1.3.2 | 26 | 88% |
| labg.Cataclysm 2.05 | 17 | 82% |
| kinsen.melee.Angsaichmophobia 1.8c | 10 | 90% |
| baal.nano.N 1.42 | 6 | 100% |
| sanja.First 0.1 | 4 | 100% |
| zyx.micro.Ant 1.1 | 1 | 100% |

Hadur died in 86 of 280 rounds, at a mean tick of 963. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| maribo.Quester 0.3 | 29 | 34% | 114 |
| gre.svman4.Leonidas 1.3.2 | 21 | 24% | 45 |
| sheldor.melee.nano.NaturalScience 1.2.1 | 13 | 15% | 58 |
| labg.Cataclysm 2.05 | 13 | 15% | 31 |
| kinsen.melee.Angsaichmophobia 1.8c | 7 | 8% | 18 |
| baal.nano.N 1.42 | 2 | 2% | 8 |
| zyx.micro.Ant 1.1 | 1 | 1% | 3 |
| sanja.First 0.1 | 0 | 0% | 3 |

Posture (Hadur's M records, 265 rounds): 216427 melee ticks, 73264 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 64 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 64 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 3.

Targeting waves (265 rounds): 66579 sent, 60383 reached their opponent, 9327 virtual hits (15.4% of those reached).

## Melee bench: F34

hadur117.Hadur 3.27mcdw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 331 over 8 battles (41.4 per battle, most in one battle 50). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.0 | 91.2 | 186 / 280 | 1.79 | 20.8% | 52068 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mcdw | 1.0 | 20.8% | 186 |
| kid.Gladiator .7.2 | 2.4 | 15.4% | 30 |
| stelo.Spread 0.9 | 2.6 | 15.1% | 41 |
| jcs.Seth 1.8 | 4.4 | 11.1% | 16 |
| tcf.Reach 3 | 4.6 | 10.8% | 7 |
| cli.Dancer 1.1 | 6.0 | 8.8% | 2 |
| ratosh.Wesco 1.4 | 7.0 | 7.1% | 0 |
| amk.Punbot.Punbot 0.01 | 8.0 | 4.8% | 0 |
| sample.VelociRobot 1.0 | 9.3 | 3.3% | 0 |
| sample.RamFire 1.0 | 9.8 | 2.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.9 | 90.5 | 20 / 35 | 6513 |
| 2 | 1 | 71.2 | 87.6 | 19 / 35 | 6506 |
| 3 | 1 | 72.2 | 91.4 | 22 / 35 | 6802 |
| 4 | 1 | 74.1 | 95.9 | 28 / 35 | 7208 |
| 5 | 1 | 71.9 | 91.4 | 25 / 35 | 6432 |
| 6 | 1 | 72.0 | 93.0 | 24 / 35 | 6257 |
| 7 | 1 | 71.7 | 91.4 | 26 / 35 | 6105 |
| 8 | 1 | 71.0 | 88.3 | 22 / 35 | 6245 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kid.Gladiator .7.2 | 93 | 87% |
| stelo.Spread 0.9 | 76 | 86% |
| jcs.Seth 1.8 | 30 | 73% |
| tcf.Reach 3 | 8 | 100% |
| ratosh.Wesco 1.4 | 6 | 100% |
| cli.Dancer 1.1 | 2 | 100% |
| amk.Punbot.Punbot 0.01 | 1 | 100% |

Hadur died in 95 of 280 rounds, at a mean tick of 974. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| stelo.Spread 0.9 | 37 | 39% | 115 |
| kid.Gladiator .7.2 | 28 | 29% | 86 |
| jcs.Seth 1.8 | 18 | 19% | 44 |
| tcf.Reach 3 | 5 | 5% | 18 |
| cli.Dancer 1.1 | 4 | 4% | 11 |
| ratosh.Wesco 1.4 | 1 | 1% | 5 |
| amk.Punbot.Punbot 0.01 | 1 | 1% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 266 rounds): 207380 melee ticks, 116341 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 39 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 39 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 62437 sent, 56333 reached their opponent, 9913 virtual hits (17.6% of those reached).

## Melee bench: F35

hadur117.Hadur 3.27mcdw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 263 over 8 battles (32.9 per battle, most in one battle 48). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.4 | 82.5 | 87 / 280 | 2.58 | 16.9% | 35474 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| cz.libors.Ogi v1 | 1.1 | 18.8% | 155 |
| hadur117.Hadur 3.27mcdw | 2.0 | 16.9% | 87 |
| gh.mini.Gruwel 0.9 | 3.3 | 13.2% | 25 |
| dmh.robocode.robot.BlackDeath 9.2 | 4.3 | 11.8% | 12 |
| rz.HawkOnFire 0.1 | 4.4 | 11.6% | 3 |
| wit.Chuliath 1.0 | 7.0 | 6.3% | 1 |
| amk.ShizzleStiX.ShizzleStiX 0.6 | 7.4 | 6.0% | 0 |
| myl.nano.KomoriNinja 1.1 | 7.9 | 5.5% | 0 |
| dans.Cinnamon 1.2 | 8.9 | 5.1% | 0 |
| stelo.MyAgileRobot 0.2 | 8.9 | 4.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 67.6 | 86.3 | 11 / 35 | 4468 |
| 2 | 2 | 67.0 | 81.9 | 13 / 35 | 4549 |
| 3 | 2 | 66.3 | 82.2 | 10 / 35 | 4384 |
| 4 | 3 | 62.2 | 70.8 | 7 / 35 | 3959 |
| 5 | 2 | 66.0 | 82.2 | 9 / 35 | 4086 |
| 6 | 2 | 66.8 | 84.8 | 10 / 35 | 4565 |
| 7 | 1 | 68.1 | 87.3 | 11 / 35 | 4924 |
| 8 | 2 | 67.4 | 84.1 | 16 / 35 | 4539 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| cz.libors.Ogi v1 | 126 | 38% |
| gh.mini.Gruwel 0.9 | 27 | 70% |
| dmh.robocode.robot.BlackDeath 9.2 | 15 | 87% |
| rz.HawkOnFire 0.1 | 10 | 70% |

Hadur died in 196 of 280 rounds, at a mean tick of 969. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| cz.libors.Ogi v1 | 112 | 57% | 157 |
| dmh.robocode.robot.BlackDeath 9.2 | 27 | 14% | 40 |
| gh.mini.Gruwel 0.9 | 24 | 12% | 45 |
| rz.HawkOnFire 0.1 | 21 | 11% | 25 |
| amk.ShizzleStiX.ShizzleStiX 0.6 | 5 | 3% | 6 |
| wit.Chuliath 1.0 | 2 | 1% | 2 |
| stelo.MyAgileRobot 0.2 | 1 | 1% | 2 |
| dans.Cinnamon 1.2 | 1 | 1% | 1 |
| myl.nano.KomoriNinja 1.1 | 0 | 0% | 1 |
3 death(s) with no robot to name.

Posture (Hadur's M records, 267 rounds): 187452 melee ticks, 111149 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 52 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 52 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 55388 sent, 49136 reached their opponent, 7353 virtual hits (15.0% of those reached).

## Melee bench: F36

hadur117.Hadur 3.27mcdw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 416 over 8 battles (52.0 per battle, most in one battle 58). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.5 | 94.7 | 229 / 280 | 1.48 | 22.7% | 55357 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mcdw | 1.0 | 22.7% | 229 |
| bzdp.Pansy 2.1 | 2.4 | 12.5% | 14 |
| alpha.RainingFire 1.0 | 2.9 | 12.4% | 16 |
| mz.Cork 0.1 | 4.4 | 10.9% | 3 |
| bvh.micro.Freya 0.3 | 4.9 | 10.6% | 9 |
| m3thos.Eva02 0.7.1 | 5.9 | 9.8% | 6 |
| bvh.mini.Fenrir 0.39 | 6.6 | 9.2% | 1 |
| dl.BetterWalls 1.0 | 8.3 | 4.4% | 0 |
| squidM.TentalceMeleeNano 1.1 | 9.1 | 3.9% | 0 |
| sample.MyFirstRobot 1.0 | 9.6 | 3.7% | 2 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.3 | 93.0 | 27 / 35 | 6970 |
| 2 | 1 | 73.8 | 96.2 | 29 / 35 | 7090 |
| 3 | 1 | 73.2 | 95.2 | 28 / 35 | 6875 |
| 4 | 1 | 74.4 | 98.7 | 32 / 35 | 7034 |
| 5 | 1 | 73.7 | 94.9 | 28 / 35 | 6910 |
| 6 | 1 | 71.8 | 88.6 | 25 / 35 | 6514 |
| 7 | 1 | 73.8 | 96.5 | 30 / 35 | 6918 |
| 8 | 1 | 73.6 | 94.6 | 30 / 35 | 7046 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| bzdp.Pansy 2.1 | 72 | 96% |
| alpha.RainingFire 1.0 | 50 | 88% |
| bvh.micro.Freya 0.3 | 43 | 93% |
| mz.Cork 0.1 | 41 | 100% |
| m3thos.Eva02 0.7.1 | 20 | 95% |
| bvh.mini.Fenrir 0.39 | 16 | 100% |

Hadur died in 51 of 280 rounds, at a mean tick of 792. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| alpha.RainingFire 1.0 | 15 | 29% | 49 |
| mz.Cork 0.1 | 8 | 16% | 51 |
| bzdp.Pansy 2.1 | 7 | 14% | 62 |
| m3thos.Eva02 0.7.1 | 7 | 14% | 36 |
| bvh.mini.Fenrir 0.39 | 7 | 14% | 28 |
| bvh.micro.Freya 0.3 | 6 | 12% | 42 |
| dl.BetterWalls 1.0 | 1 | 2% | 5 |
| sample.MyFirstRobot 1.0 | 0 | 0% | 4 |
| squidM.TentalceMeleeNano 1.1 | 0 | 0% | 3 |

Posture (Hadur's M records, 264 rounds): 187172 melee ticks, 63623 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 38 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 38 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 1.

Targeting waves (264 rounds): 60567 sent, 54587 reached their opponent, 11698 virtual hits (21.4% of those reached).

## Melee bench: F37

hadur117.Hadur 3.27mcdw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 447 over 8 battles (55.9 per battle, most in one battle 67). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.5 | 92.2 | 237 / 280 | 1.70 | 20.9% | 51924 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mcdw | 1.0 | 20.9% | 237 |
| com.syncleus.robocode.Dreadnaught 0.1 | 2.3 | 11.0% | 7 |
| germ.TheMind .2 | 3.5 | 9.9% | 5 |
| EBBU.Sim2 1.02 | 4.9 | 9.2% | 0 |
| agrach.Dalek 1.0 | 5.4 | 9.0% | 9 |
| lmk.ACPFinal 0.1 | 5.9 | 8.9% | 4 |
| stelo.UntouchableNano 1.3 | 6.4 | 8.9% | 8 |
| mb.Beast 0.1 | 7.8 | 8.1% | 9 |
| mn.nano.perceptual.Impact 1.3.0 | 8.0 | 7.5% | 1 |
| skm.Ryubot 1.0 | 10.0 | 6.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.9 | 94.9 | 31 / 35 | 7131 |
| 2 | 1 | 69.8 | 91.4 | 29 / 35 | 6276 |
| 3 | 1 | 69.9 | 90.2 | 28 / 35 | 6190 |
| 4 | 1 | 69.8 | 91.4 | 28 / 35 | 6305 |
| 5 | 1 | 71.4 | 95.6 | 32 / 35 | 6570 |
| 6 | 1 | 70.2 | 88.9 | 29 / 35 | 6695 |
| 7 | 1 | 70.8 | 93.3 | 31 / 35 | 6490 |
| 8 | 1 | 70.0 | 91.7 | 29 / 35 | 6267 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| com.syncleus.robocode.Dreadnaught 0.1 | 42 | 90% |
| stelo.UntouchableNano 1.3 | 41 | 98% |
| germ.TheMind .2 | 38 | 100% |
| agrach.Dalek 1.0 | 33 | 97% |
| lmk.ACPFinal 0.1 | 32 | 100% |
| mb.Beast 0.1 | 21 | 100% |
| EBBU.Sim2 1.02 | 21 | 100% |
| skm.Ryubot 1.0 | 14 | 100% |
| mn.nano.perceptual.Impact 1.3.0 | 1 | 100% |

Hadur died in 43 of 280 rounds, at a mean tick of 369. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| mn.nano.perceptual.Impact 1.3.0 | 10 | 23% | 15 |
| com.syncleus.robocode.Dreadnaught 0.1 | 7 | 16% | 44 |
| stelo.UntouchableNano 1.3 | 6 | 14% | 40 |
| agrach.Dalek 1.0 | 5 | 12% | 47 |
| lmk.ACPFinal 0.1 | 5 | 12% | 37 |
| mb.Beast 0.1 | 5 | 12% | 30 |
| germ.TheMind .2 | 2 | 5% | 32 |
| EBBU.Sim2 1.02 | 2 | 5% | 26 |
| skm.Ryubot 1.0 | 1 | 2% | 3 |

Posture (Hadur's M records, 264 rounds): 125570 melee ticks, 29900 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 349 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 320 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 39827 sent, 33927 reached their opponent, 9714 virtual hits (28.6% of those reached).

## Melee bench: F38

hadur117.Hadur 3.27mcdw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 359 over 8 battles (44.9 per battle, most in one battle 58). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.0 | 90.9 | 195 / 280 | 1.82 | 20.5% | 47290 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mcdw | 1.0 | 20.5% | 195 |
| justin.Mallais 14.0 | 2.0 | 15.0% | 40 |
| bvh.mini.Freya 0.55 | 3.3 | 12.6% | 15 |
| bts.mega.Gnarly 1.4 | 3.9 | 11.6% | 18 |
| cs.Wren 1.0 | 5.1 | 10.2% | 3 |
| kdf.KoulDestroyer 1.0 | 5.8 | 9.0% | 5 |
| davidalves.net.DuelistNanoMelee 1.01 | 7.4 | 7.1% | 2 |
| kawigi.spare.SpareParts 0.7.6nosnd | 7.6 | 6.4% | 2 |
| matt.UnderDark3 2.4.34 | 9.3 | 4.2% | 0 |
| bzdp.BoxCar 2.0 | 9.8 | 3.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.2 | 93.7 | 27 / 35 | 6198 |
| 2 | 1 | 70.8 | 88.9 | 23 / 35 | 6075 |
| 3 | 1 | 68.8 | 85.7 | 19 / 35 | 5483 |
| 4 | 1 | 71.8 | 92.7 | 26 / 35 | 5900 |
| 5 | 1 | 72.0 | 94.6 | 28 / 35 | 5963 |
| 6 | 1 | 71.0 | 90.8 | 24 / 35 | 6098 |
| 7 | 1 | 70.3 | 88.9 | 23 / 35 | 5742 |
| 8 | 1 | 71.2 | 92.1 | 25 / 35 | 5831 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| justin.Mallais 14.0 | 112 | 92% |
| bts.mega.Gnarly 1.4 | 42 | 74% |
| bvh.mini.Freya 0.55 | 35 | 86% |
| kdf.KoulDestroyer 1.0 | 16 | 88% |
| cs.Wren 1.0 | 11 | 100% |
| kawigi.spare.SpareParts 0.7.6nosnd | 5 | 80% |
| matt.UnderDark3 2.4.34 | 1 | 100% |
| bzdp.BoxCar 2.0 | 1 | 100% |

Hadur died in 85 of 280 rounds, at a mean tick of 734. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| justin.Mallais 14.0 | 22 | 26% | 111 |
| bts.mega.Gnarly 1.4 | 20 | 24% | 59 |
| bvh.mini.Freya 0.55 | 17 | 20% | 40 |
| cs.Wren 1.0 | 13 | 15% | 32 |
| kdf.KoulDestroyer 1.0 | 11 | 13% | 17 |
| kawigi.spare.SpareParts 0.7.6nosnd | 1 | 1% | 13 |
| davidalves.net.DuelistNanoMelee 1.01 | 1 | 1% | 5 |
| matt.UnderDark3 2.4.34 | 0 | 0% | 2 |
| bzdp.BoxCar 2.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 267 rounds): 177595 melee ticks, 58282 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 48 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 48 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 55819 sent, 49186 reached their opponent, 9947 virtual hits (20.2% of those reached).

## Melee bench: F39

hadur117.Hadur 3.27mcdw against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 302 over 8 battles (37.8 per battle, most in one battle 52). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.9 | 95.3 | 223 / 280 | 1.38 | 24.5% | 53903 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mcdw | 1.0 | 24.5% | 223 |
| bvh.fry.Freya 0.82 | 2.1 | 16.0% | 16 |
| az.Ololobot 0.2.4 | 2.9 | 14.1% | 38 |
| winamp32.micro.MicroMacro 1.0 | 4.3 | 9.6% | 0 |
| gimp.GimpBot 0.1 | 5.5 | 8.8% | 1 |
| apollokidd.ApolloKidd 0.9 | 5.6 | 8.3% | 0 |
| stelo.SoRobotNanoMelee 1.2 | 6.9 | 6.9% | 1 |
| whitesquare.robots.SkynetAdvanced 1.1 | 8.1 | 6.1% | 0 |
| dcs.Eater_of_Worlds 1.1.3-A | 8.6 | 5.7% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.4 | 96.1 | 26 / 35 | 6408 |
| 2 | 1 | 73.5 | 95.4 | 28 / 35 | 7129 |
| 3 | 1 | 73.6 | 97.9 | 31 / 35 | 6864 |
| 4 | 1 | 72.7 | 93.6 | 26 / 35 | 6912 |
| 5 | 1 | 72.5 | 94.3 | 28 / 35 | 6436 |
| 6 | 1 | 72.2 | 93.9 | 27 / 35 | 6452 |
| 7 | 1 | 73.9 | 96.4 | 29 / 35 | 7044 |
| 8 | 1 | 72.8 | 94.6 | 28 / 35 | 6658 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| az.Ololobot 0.2.4 | 120 | 83% |
| bvh.fry.Freya 0.82 | 108 | 92% |
| winamp32.micro.MicroMacro 1.0 | 14 | 100% |
| gimp.GimpBot 0.1 | 11 | 91% |
| stelo.SoRobotNanoMelee 1.2 | 1 | 100% |

Hadur died in 57 of 280 rounds, at a mean tick of 1183. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| az.Ololobot 0.2.4 | 29 | 51% | 133 |
| bvh.fry.Freya 0.82 | 24 | 42% | 90 |
| gimp.GimpBot 0.1 | 1 | 2% | 19 |
| apollokidd.ApolloKidd 0.9 | 1 | 2% | 5 |
| stelo.SoRobotNanoMelee 1.2 | 1 | 2% | 5 |
| whitesquare.robots.SkynetAdvanced 1.1 | 1 | 2% | 3 |
| winamp32.micro.MicroMacro 1.0 | 0 | 0% | 23 |
| dcs.Eater_of_Worlds 1.1.3-A | 0 | 0% | 2 |

Posture (Hadur's M records, 265 rounds): 198180 melee ticks, 118234 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 38 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 38 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 56060 sent, 50533 reached their opponent, 9898 virtual hits (19.6% of those reached).

## Melee bench: F40

hadur117.Hadur 3.27mcdw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 413 over 8 battles (51.6 per battle, most in one battle 68). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.6 | 92.6 | 211 / 280 | 1.67 | 21.7% | 50902 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mcdw | 1.0 | 21.7% | 211 |
| kawigi.mini.Coriantumr 1.1 | 2.0 | 14.7% | 26 |
| kano.gamma.KanoGamma 1.8 | 3.4 | 12.0% | 12 |
| mz.AntiGrav 1.0 | 4.4 | 10.8% | 8 |
| Polkwane.SmashMelee 1.0 | 5.0 | 10.4% | 10 |
| stelo.Randomness 1.0 | 5.8 | 9.5% | 9 |
| alpha.BlackIce 1.0 | 6.5 | 9.0% | 4 |
| amk.superstrike.SuperStrike 0.3 | 8.0 | 6.3% | 0 |
| testantiswapgun.AntiSwap 1.0 | 9.0 | 3.3% | 0 |
| sample.Corners 1.0 | 10.0 | 2.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.6 | 94.3 | 28 / 35 | 6881 |
| 2 | 1 | 72.7 | 94.9 | 28 / 35 | 6154 |
| 3 | 1 | 73.6 | 94.0 | 30 / 35 | 6572 |
| 4 | 1 | 73.6 | 95.2 | 26 / 35 | 6869 |
| 5 | 1 | 73.5 | 94.9 | 29 / 35 | 6776 |
| 6 | 1 | 70.1 | 85.4 | 21 / 35 | 5836 |
| 7 | 1 | 71.1 | 89.5 | 23 / 35 | 5713 |
| 8 | 1 | 72.4 | 92.4 | 26 / 35 | 6101 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kawigi.mini.Coriantumr 1.1 | 104 | 90% |
| kano.gamma.KanoGamma 1.8 | 50 | 90% |
| mz.AntiGrav 1.0 | 30 | 93% |
| Polkwane.SmashMelee 1.0 | 25 | 92% |
| stelo.Randomness 1.0 | 17 | 82% |
| alpha.BlackIce 1.0 | 5 | 80% |
| amk.superstrike.SuperStrike 0.3 | 2 | 100% |

Hadur died in 69 of 280 rounds, at a mean tick of 785. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kawigi.mini.Coriantumr 1.1 | 27 | 39% | 104 |
| kano.gamma.KanoGamma 1.8 | 11 | 16% | 57 |
| Polkwane.SmashMelee 1.0 | 10 | 14% | 32 |
| stelo.Randomness 1.0 | 7 | 10% | 26 |
| mz.AntiGrav 1.0 | 6 | 9% | 30 |
| alpha.BlackIce 1.0 | 5 | 7% | 20 |
| amk.superstrike.SuperStrike 0.3 | 3 | 4% | 8 |
| testantiswapgun.AntiSwap 1.0 | 0 | 0% | 2 |
| sample.Corners 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 264 rounds): 190982 melee ticks, 57449 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 73 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 73 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 59553 sent, 53268 reached their opponent, 10873 virtual hits (20.4% of those reached).

## Melee bench: F41

hadur117.Hadur 3.27mcdw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 243 over 8 battles (30.4 per battle, most in one battle 37). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.5 | 90.0 | 180 / 280 | 1.90 | 19.9% | 42770 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mcdw | 1.0 | 19.9% | 180 |
| eem.EvBotNG v12.8 | 2.0 | 15.8% | 70 |
| ary.Swarm 1.1 | 3.5 | 12.3% | 8 |
| lessonz.robocode.Oz 0.5.0 | 3.6 | 12.3% | 16 |
| simonton.nano.MeleeSeed 1.8 | 4.9 | 10.8% | 6 |
| shrub.Silver v048 | 6.1 | 8.9% | 2 |
| zyx.nano.Ant 1.1 | 6.9 | 7.4% | 0 |
| stelo.Mirror 1.1 | 8.4 | 5.5% | 0 |
| jsal.Jsalbot 1.0 | 8.6 | 5.1% | 0 |
| acogdev.alpha 0.2 | 10.0 | 2.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.9 | 90.8 | 22 / 35 | 5539 |
| 2 | 1 | 70.4 | 90.2 | 21 / 35 | 5374 |
| 3 | 1 | 70.9 | 91.7 | 26 / 35 | 5144 |
| 4 | 1 | 69.6 | 86.7 | 23 / 35 | 5044 |
| 5 | 1 | 70.9 | 89.8 | 23 / 35 | 5640 |
| 6 | 1 | 71.5 | 93.7 | 24 / 35 | 5595 |
| 7 | 1 | 69.4 | 87.0 | 18 / 35 | 4925 |
| 8 | 1 | 70.7 | 90.5 | 23 / 35 | 5509 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.EvBotNG v12.8 | 122 | 81% |
| lessonz.robocode.Oz 0.5.0 | 31 | 90% |
| ary.Swarm 1.1 | 29 | 97% |
| simonton.nano.MeleeSeed 1.8 | 18 | 94% |
| shrub.Silver v048 | 6 | 100% |
| stelo.Mirror 1.1 | 1 | 100% |
| jsal.Jsalbot 1.0 | 1 | 100% |

Hadur died in 101 of 280 rounds, at a mean tick of 884. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.EvBotNG v12.8 | 43 | 43% | 138 |
| ary.Swarm 1.1 | 23 | 23% | 48 |
| lessonz.robocode.Oz 0.5.0 | 19 | 19% | 35 |
| simonton.nano.MeleeSeed 1.8 | 7 | 7% | 29 |
| shrub.Silver v048 | 3 | 3% | 13 |
| zyx.nano.Ant 1.1 | 3 | 3% | 4 |
| stelo.Mirror 1.1 | 2 | 2% | 7 |
| jsal.Jsalbot 1.0 | 0 | 0% | 4 |
| acogdev.alpha 0.2 | 0 | 0% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 265 rounds): 199806 melee ticks, 101406 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 57 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 57 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 1.

Targeting waves (265 rounds): 62326 sent, 55937 reached their opponent, 8640 virtual hits (15.4% of those reached).

## Melee bench: F42

hadur117.Hadur 3.27mcdw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 381 over 8 battles (47.6 per battle, most in one battle 57). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.8 | 93.5 | 223 / 280 | 1.58 | 22.1% | 56875 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mcdw | 1.0 | 22.1% | 223 |
| wompi.Wallaby 5.1 | 2.0 | 14.8% | 31 |
| maribo.mini.MiniQuester 0.1 | 3.3 | 13.5% | 10 |
| ara.Shera 0.88 | 3.8 | 12.2% | 14 |
| amz.NanoClone 1.41 | 5.1 | 8.8% | 0 |
| dsw.StaticD 1.0 | 6.8 | 6.5% | 1 |
| maribo.IotaCT 1.1 | 6.9 | 6.5% | 0 |
| mme.NikeEnhanced 2.0 | 8.3 | 5.6% | 0 |
| stelo.MirrorMicro 1.0 | 8.3 | 5.6% | 1 |
| de.simpleworks.robocode.bots.swiBot 1.1 | 9.8 | 4.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.9 | 92.7 | 28 / 35 | 7191 |
| 2 | 1 | 73.6 | 96.5 | 30 / 35 | 7224 |
| 3 | 1 | 73.8 | 98.4 | 32 / 35 | 7114 |
| 4 | 1 | 73.9 | 94.3 | 28 / 35 | 7903 |
| 5 | 1 | 71.9 | 92.7 | 24 / 35 | 6883 |
| 6 | 1 | 71.3 | 88.3 | 27 / 35 | 6597 |
| 7 | 1 | 73.4 | 95.6 | 29 / 35 | 7266 |
| 8 | 1 | 71.7 | 89.8 | 25 / 35 | 6697 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| wompi.Wallaby 5.1 | 115 | 95% |
| maribo.mini.MiniQuester 0.1 | 83 | 94% |
| ara.Shera 0.88 | 30 | 87% |
| amz.NanoClone 1.41 | 5 | 100% |
| dsw.StaticD 1.0 | 4 | 100% |
| mme.NikeEnhanced 2.0 | 1 | 100% |
| stelo.MirrorMicro 1.0 | 1 | 0% |

Hadur died in 57 of 280 rounds, at a mean tick of 838. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| wompi.Wallaby 5.1 | 20 | 35% | 114 |
| ara.Shera 0.88 | 17 | 30% | 52 |
| maribo.mini.MiniQuester 0.1 | 10 | 18% | 82 |
| dsw.StaticD 1.0 | 3 | 5% | 13 |
| amz.NanoClone 1.41 | 3 | 5% | 9 |
| maribo.IotaCT 1.1 | 1 | 2% | 5 |
| stelo.MirrorMicro 1.0 | 1 | 2% | 3 |
| de.simpleworks.robocode.bots.swiBot 1.1 | 1 | 2% | 1 |
| mme.NikeEnhanced 2.0 | 1 | 2% | 1 |

Posture (Hadur's M records, 265 rounds): 200969 melee ticks, 64975 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 31 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 31 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 61098 sent, 55075 reached their opponent, 11656 virtual hits (21.2% of those reached).

## Melee bench: F43

hadur117.Hadur 3.27mcdw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 296 over 8 battles (37.0 per battle, most in one battle 47). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.9 | 83.8 | 90 / 280 | 2.45 | 17.9% | 41284 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| jk.melee.Neuromancer 7.12 | 1.0 | 19.8% | 159 |
| hadur117.Hadur 3.27mcdw | 2.0 | 17.9% | 90 |
| brainfade.melee.Dusk 0.44 | 3.4 | 12.3% | 22 |
| dummy.micro.Sparrow 2.5 | 3.8 | 11.8% | 5 |
| wcsv.melee.EngineerMelee 0.1 | 5.1 | 10.3% | 2 |
| Krabb.akim2.Akim2 1.1b | 5.8 | 9.6% | 1 |
| mz.NanoGod 2.02 | 7.4 | 7.2% | 0 |
| jab.DiamondStealer 5 | 7.6 | 7.2% | 1 |
| cvt.Firsty 1.0 | 9.0 | 3.5% | 0 |
| sample.SittingDuck 1.0 | 10.0 | 0.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 70.1 | 88.3 | 13 / 35 | 5337 |
| 2 | 2 | 68.9 | 84.8 | 10 / 35 | 5223 |
| 3 | 2 | 69.0 | 85.1 | 12 / 35 | 5056 |
| 4 | 2 | 67.4 | 78.4 | 7 / 35 | 5274 |
| 5 | 2 | 68.5 | 81.3 | 9 / 35 | 5146 |
| 6 | 2 | 68.8 | 81.9 | 14 / 35 | 5023 |
| 7 | 2 | 69.8 | 87.6 | 11 / 35 | 5319 |
| 8 | 2 | 68.7 | 83.5 | 14 / 35 | 4906 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| jk.melee.Neuromancer 7.12 | 126 | 43% |
| brainfade.melee.Dusk 0.44 | 30 | 73% |
| dummy.micro.Sparrow 2.5 | 11 | 82% |
| Krabb.akim2.Akim2 1.1b | 3 | 67% |
| wcsv.melee.EngineerMelee 0.1 | 2 | 50% |
| mz.NanoGod 2.02 | 2 | 100% |

Hadur died in 190 of 280 rounds, at a mean tick of 1491. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| jk.melee.Neuromancer 7.12 | 116 | 61% | 166 |
| brainfade.melee.Dusk 0.44 | 27 | 14% | 51 |
| dummy.micro.Sparrow 2.5 | 20 | 11% | 28 |
| wcsv.melee.EngineerMelee 0.1 | 13 | 7% | 16 |
| mz.NanoGod 2.02 | 6 | 3% | 8 |
| Krabb.akim2.Akim2 1.1b | 4 | 2% | 7 |
| jab.DiamondStealer 5 | 3 | 2% | 3 |
| cvt.Firsty 1.0 | 1 | 1% | 1 |

Posture (Hadur's M records, 269 rounds): 205198 melee ticks, 204216 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 39 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (269 rounds): longest scan gap while four or more were alive 39 ticks (269 rounds over 8); rounds whose longest gap at any count was over 8: 269; robots dropped as dead without a death event: 0.

Targeting waves (269 rounds): 61671 sent, 55192 reached their opponent, 9408 virtual hits (17.0% of those reached).

## Melee bench: F44

hadur117.Hadur 3.27mcdw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 398 over 8 battles (49.8 per battle, most in one battle 74). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.4 | 94.8 | 229 / 280 | 1.46 | 22.7% | 57345 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mcdw | 1.0 | 22.7% | 229 |
| stelo.Liblix 0.3.1 | 2.1 | 15.0% | 31 |
| tzu.TheArtOfWar 1.2 | 2.9 | 14.1% | 16 |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 4.3 | 9.4% | 1 |
| wompi.Quokka 1.6 | 6.0 | 7.6% | 0 |
| jwirde.Gort 2.0 | 6.4 | 7.4% | 1 |
| stf.PanzerGeneral 0.1 | 6.6 | 7.3% | 2 |
| disan.Chair 2.2.0 | 6.8 | 7.2% | 0 |
| amk.jointstrike.JointStrike 0.2 | 9.3 | 4.7% | 0 |
| sample.Crazy 1.0 | 9.8 | 4.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.6 | 93.7 | 27 / 35 | 6809 |
| 2 | 1 | 73.8 | 96.2 | 30 / 35 | 7403 |
| 3 | 1 | 74.2 | 97.5 | 32 / 35 | 7336 |
| 4 | 1 | 73.9 | 95.2 | 31 / 35 | 7231 |
| 5 | 1 | 71.7 | 88.6 | 25 / 35 | 6979 |
| 6 | 1 | 73.0 | 94.6 | 28 / 35 | 6983 |
| 7 | 1 | 74.0 | 97.1 | 28 / 35 | 7447 |
| 8 | 1 | 73.8 | 95.9 | 28 / 35 | 7157 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| stelo.Liblix 0.3.1 | 133 | 90% |
| tzu.TheArtOfWar 1.2 | 92 | 95% |
| disan.Chair 2.2.0 | 8 | 100% |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 6 | 100% |
| stf.PanzerGeneral 0.1 | 6 | 67% |
| jwirde.Gort 2.0 | 1 | 100% |
| sample.Crazy 1.0 | 1 | 100% |
| amk.jointstrike.JointStrike 0.2 | 1 | 100% |
| wompi.Quokka 1.6 | 1 | 100% |

Hadur died in 51 of 280 rounds, at a mean tick of 806. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| stelo.Liblix 0.3.1 | 22 | 43% | 146 |
| tzu.TheArtOfWar 1.2 | 13 | 25% | 79 |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 9 | 18% | 16 |
| wompi.Quokka 1.6 | 3 | 6% | 10 |
| stf.PanzerGeneral 0.1 | 2 | 4% | 10 |
| jwirde.Gort 2.0 | 2 | 4% | 4 |
| disan.Chair 2.2.0 | 0 | 0% | 7 |
| amk.jointstrike.JointStrike 0.2 | 0 | 0% | 6 |
| sample.Crazy 1.0 | 0 | 0% | 2 |

Posture (Hadur's M records, 265 rounds): 191358 melee ticks, 67773 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 42 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 42 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 62930 sent, 57105 reached their opponent, 11792 virtual hits (20.6% of those reached).

## Melee bench: F45

hadur117.Hadur 3.27mcdw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 394 over 8 battles (49.3 per battle, most in one battle 56). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.8 | 88.5 | 156 / 280 | 2.04 | 20.6% | 51261 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mcdw | 1.0 | 20.6% | 156 |
| jje.BagPuss 1.2 | 2.5 | 12.4% | 13 |
| eem.IWillFireNoBullet v2.8 | 3.6 | 11.3% | 84 |
| myl.nano.Graviton 1.10 | 3.9 | 10.9% | 3 |
| sul.Lunar 1.1 | 4.0 | 10.9% | 16 |
| hvilela.HVilela 0.9 | 6.5 | 8.5% | 2 |
| fm.claire 1.7 | 7.1 | 8.5% | 0 |
| pez.mini.ChironexFleckeri 0.5 | 7.4 | 8.1% | 4 |
| wit.Deep7 2.0 | 9.0 | 5.2% | 2 |
| abud.ThirdRobo 1.0 | 10.0 | 3.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.6 | 89.5 | 22 / 35 | 6986 |
| 2 | 1 | 70.2 | 84.1 | 17 / 35 | 6469 |
| 3 | 1 | 71.9 | 91.7 | 23 / 35 | 6625 |
| 4 | 1 | 70.8 | 88.6 | 22 / 35 | 6282 |
| 5 | 1 | 70.6 | 88.9 | 17 / 35 | 6290 |
| 6 | 1 | 71.1 | 91.1 | 17 / 35 | 6352 |
| 7 | 1 | 70.7 | 89.2 | 20 / 35 | 6136 |
| 8 | 1 | 69.3 | 84.4 | 18 / 35 | 6121 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.IWillFireNoBullet v2.8 | 74 | 46% |
| myl.nano.Graviton 1.10 | 42 | 100% |
| jje.BagPuss 1.2 | 39 | 87% |
| sul.Lunar 1.1 | 31 | 81% |
| pez.mini.ChironexFleckeri 0.5 | 11 | 91% |
| fm.claire 1.7 | 7 | 100% |
| hvilela.HVilela 0.9 | 4 | 100% |

Hadur died in 124 of 280 rounds, at a mean tick of 1445. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.IWillFireNoBullet v2.8 | 43 | 35% | 0 |
| jje.BagPuss 1.2 | 31 | 25% | 89 |
| sul.Lunar 1.1 | 15 | 12% | 66 |
| myl.nano.Graviton 1.10 | 12 | 10% | 47 |
| hvilela.HVilela 0.9 | 7 | 6% | 20 |
| pez.mini.ChironexFleckeri 0.5 | 7 | 6% | 20 |
| fm.claire 1.7 | 5 | 4% | 22 |
| wit.Deep7 2.0 | 3 | 2% | 8 |
| abud.ThirdRobo 1.0 | 1 | 1% | 3 |

Posture (Hadur's M records, 264 rounds): 243087 melee ticks, 103372 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 41 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 41 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 72029 sent, 66105 reached their opponent, 10529 virtual hits (15.9% of those reached).

## Melee bench: F46

hadur117.Hadur 3.27mcdw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 306 over 8 battles (38.3 per battle, most in one battle 46). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.4 | 86.2 | 125 / 280 | 2.25 | 18.2% | 41246 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mcdw | 1.0 | 18.2% | 125 |
| kc.mini.Mirage 0.2 | 2.5 | 16.2% | 52 |
| rsalesc.melee.Medina 0.4.5 | 2.5 | 16.0% | 88 |
| mz.MicroSheep 1.0 | 4.6 | 9.9% | 2 |
| cx.Princess 1.0 | 5.0 | 9.7% | 13 |
| sadoner.killer 0.2 | 5.4 | 9.5% | 0 |
| arthord.NanoSatanMelee Beta | 7.0 | 6.9% | 0 |
| jeremyreeder.collective.Prophet 5 | 8.4 | 5.6% | 0 |
| kurios.DOSexe .9a | 8.6 | 5.2% | 0 |
| mbro.Detektor3 0.1.1 | 10.0 | 2.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.5 | 91.7 | 22 / 35 | 5645 |
| 2 | 1 | 66.9 | 82.9 | 13 / 35 | 4635 |
| 3 | 1 | 67.6 | 83.5 | 13 / 35 | 5281 |
| 4 | 1 | 69.2 | 88.6 | 14 / 35 | 5561 |
| 5 | 1 | 70.1 | 91.1 | 21 / 35 | 5117 |
| 6 | 1 | 66.5 | 81.0 | 13 / 35 | 4813 |
| 7 | 1 | 67.6 | 84.8 | 11 / 35 | 5063 |
| 8 | 1 | 68.4 | 85.7 | 18 / 35 | 5131 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kc.mini.Mirage 0.2 | 95 | 74% |
| rsalesc.melee.Medina 0.4.5 | 66 | 62% |
| cx.Princess 1.0 | 8 | 38% |
| mz.MicroSheep 1.0 | 6 | 100% |
| sadoner.killer 0.2 | 3 | 100% |
| arthord.NanoSatanMelee Beta | 2 | 100% |

Hadur died in 155 of 280 rounds, at a mean tick of 933. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kc.mini.Mirage 0.2 | 60 | 39% | 120 |
| rsalesc.melee.Medina 0.4.5 | 56 | 36% | 97 |
| sadoner.killer 0.2 | 14 | 9% | 21 |
| cx.Princess 1.0 | 13 | 8% | 17 |
| mz.MicroSheep 1.0 | 5 | 3% | 13 |
| arthord.NanoSatanMelee Beta | 3 | 2% | 7 |
| jeremyreeder.collective.Prophet 5 | 3 | 2% | 3 |
| kurios.DOSexe .9a | 1 | 1% | 1 |
| mbro.Detektor3 0.1.1 | 0 | 0% | 1 |

Posture (Hadur's M records, 266 rounds): 198634 melee ticks, 106626 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 31 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 31 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 55400 sent, 49101 reached their opponent, 7621 virtual hits (15.5% of those reached).

