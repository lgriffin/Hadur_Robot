# Bench suite: melee-census-317.txt

## Melee bench: F01

hadur117.Hadur 3.27rsw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 569 over 8 battles (71.1 per battle, most in one battle 84). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.9 | 91.6 | 167 / 280 | 1.75 | 20.1% | 49400 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27rsw | 1.0 | 20.1% | 167 |
| voidious.Diamond 1.8.28 | 2.0 | 18.2% | 95 |
| sgp.JollyNinja 3.53 | 3.3 | 11.7% | 14 |
| simonton.nano.WeekendObsession_Melee 1.0 | 4.3 | 10.6% | 0 |
| mz.MicroGodMelee 1 | 5.0 | 9.9% | 2 |
| lorneswork.Predator 1.0 | 5.6 | 9.5% | 3 |
| adt.Ar2 1.0 | 6.9 | 7.7% | 0 |
| kawigi.sbf.FloodSonnet 0.9 | 8.3 | 5.3% | 0 |
| skm.butterfly 1.0 | 8.8 | 4.3% | 0 |
| mym.EdgeStalker 1.0 | 10.0 | 2.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.6 | 91.4 | 19 / 35 | 6141 |
| 2 | 1 | 70.5 | 93.0 | 20 / 35 | 5870 |
| 3 | 1 | 71.4 | 91.4 | 22 / 35 | 6504 |
| 4 | 1 | 70.8 | 90.8 | 21 / 35 | 6165 |
| 5 | 1 | 71.6 | 93.3 | 24 / 35 | 6245 |
| 6 | 1 | 70.6 | 90.2 | 20 / 35 | 6109 |
| 7 | 1 | 70.6 | 90.5 | 20 / 35 | 6123 |
| 8 | 1 | 70.8 | 92.4 | 21 / 35 | 6243 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| voidious.Diamond 1.8.28 | 183 | 65% |
| sgp.JollyNinja 3.53 | 30 | 77% |
| mz.MicroGodMelee 1 | 10 | 90% |
| simonton.nano.WeekendObsession_Melee 1.0 | 10 | 100% |
| lorneswork.Predator 1.0 | 5 | 80% |
| kawigi.sbf.FloodSonnet 0.9 | 2 | 100% |

Hadur died in 114 of 280 rounds, at a mean tick of 1365. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| voidious.Diamond 1.8.28 | 72 | 63% | 200 |
| sgp.JollyNinja 3.53 | 14 | 12% | 25 |
| lorneswork.Predator 1.0 | 11 | 10% | 16 |
| mz.MicroGodMelee 1 | 7 | 6% | 20 |
| simonton.nano.WeekendObsession_Melee 1.0 | 4 | 4% | 11 |
| adt.Ar2 1.0 | 4 | 4% | 5 |
| kawigi.sbf.FloodSonnet 0.9 | 1 | 1% | 2 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 265 rounds): 178924 melee ticks, 361843 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 451 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 224 ticks (257 rounds over 8); rounds whose longest gap at any count was over 8: 258; robots dropped as dead without a death event: 1.

Targeting waves (265 rounds): 55665 sent, 49447 reached their opponent, 9576 virtual hits (19.4% of those reached).

## Melee bench: F02

hadur117.Hadur 3.27rsw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 804 over 8 battles (100.5 per battle, most in one battle 118). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.0 | 89.0 | 172 / 280 | 1.99 | 20.6% | 50891 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27rsw | 1.0 | 20.6% | 172 |
| pulsar.PulsarMax 0.8.9 | 2.5 | 13.6% | 43 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 2.5 | 13.3% | 32 |
| lrem.micro.SpikeSoldier 0.4 | 4.1 | 11.2% | 2 |
| com.cohesiva.robocode.ManOwaR 1.0 | 5.1 | 9.7% | 8 |
| Noran.BitchingElk 0.054 | 6.6 | 8.2% | 12 |
| fnc.bandit.Bandit 5.2.0 | 6.8 | 8.1% | 4 |
| sch.Simone 0.3d | 7.4 | 7.5% | 7 |
| stelo.PatternRobot 1.0 | 9.0 | 4.8% | 0 |
| fullsail.SweetTea 1.1 | 10.0 | 3.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.0 | 88.9 | 22 / 35 | 6567 |
| 2 | 1 | 70.0 | 86.7 | 21 / 35 | 5892 |
| 3 | 1 | 70.5 | 88.6 | 17 / 35 | 6353 |
| 4 | 1 | 70.7 | 85.7 | 25 / 35 | 6131 |
| 5 | 1 | 70.4 | 87.3 | 18 / 35 | 6579 |
| 6 | 1 | 71.7 | 91.1 | 22 / 35 | 6453 |
| 7 | 1 | 72.6 | 94.3 | 25 / 35 | 6682 |
| 8 | 1 | 70.9 | 89.5 | 22 / 35 | 6234 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| pulsar.PulsarMax 0.8.9 | 69 | 71% |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 62 | 76% |
| com.cohesiva.robocode.ManOwaR 1.0 | 32 | 84% |
| lrem.micro.SpikeSoldier 0.4 | 20 | 95% |
| sch.Simone 0.3d | 17 | 88% |
| Noran.BitchingElk 0.054 | 14 | 86% |
| fnc.bandit.Bandit 5.2.0 | 3 | 67% |

Hadur died in 108 of 280 rounds, at a mean tick of 915. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pulsar.PulsarMax 0.8.9 | 36 | 33% | 71 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 25 | 23% | 82 |
| com.cohesiva.robocode.ManOwaR 1.0 | 14 | 13% | 44 |
| lrem.micro.SpikeSoldier 0.4 | 10 | 9% | 27 |
| sch.Simone 0.3d | 10 | 9% | 23 |
| Noran.BitchingElk 0.054 | 6 | 6% | 16 |
| fnc.bandit.Bandit 5.2.0 | 4 | 4% | 9 |
| stelo.PatternRobot 1.0 | 2 | 2% | 5 |
| fullsail.SweetTea 1.1 | 1 | 1% | 2 |

Posture (Hadur's M records, 267 rounds): 218676 melee ticks, 54998 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 37 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 37 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 2.

Targeting waves (267 rounds): 74364 sent, 68505 reached their opponent, 11795 virtual hits (17.2% of those reached).

## Melee bench: F03

hadur117.Hadur 3.27rsw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 553 over 8 battles (69.1 per battle, most in one battle 82). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.7 | 96.3 | 255 / 280 | 1.33 | 23.1% | 63979 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27rsw | 1.0 | 23.1% | 255 |
| radnor.DoctorBob 1.42 | 2.0 | 13.7% | 16 |
| vuen.Cake 2.51 | 3.4 | 12.3% | 5 |
| kawigi.nano.Lib 1.0 | 3.6 | 12.2% | 4 |
| urdos.URDOS 1.3 | 5.4 | 8.4% | 0 |
| adt.Ar1 2.1 | 5.9 | 7.8% | 0 |
| oa.weak.FlyMk1 0.1 | 6.9 | 6.7% | 0 |
| ghent.ArthurPanzergon 1.0.0 | 8.5 | 5.7% | 0 |
| de.simpleworks.robocode.bots.swiBot 1.0 | 8.9 | 5.3% | 0 |
| bwbaugh.nano.Tirunculus 0.0.0a | 9.5 | 4.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.6 | 95.9 | 32 / 35 | 7865 |
| 2 | 1 | 74.5 | 99.4 | 34 / 35 | 8063 |
| 3 | 1 | 75.0 | 100.0 | 35 / 35 | 8806 |
| 4 | 1 | 73.4 | 95.6 | 31 / 35 | 7887 |
| 5 | 1 | 74.1 | 94.9 | 32 / 35 | 8312 |
| 6 | 1 | 73.3 | 95.2 | 30 / 35 | 7789 |
| 7 | 1 | 72.7 | 95.6 | 30 / 35 | 7489 |
| 8 | 1 | 73.2 | 94.3 | 31 / 35 | 7768 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| vuen.Cake 2.51 | 105 | 97% |
| radnor.DoctorBob 1.42 | 96 | 99% |
| kawigi.nano.Lib 1.0 | 39 | 97% |
| oa.weak.FlyMk1 0.1 | 10 | 100% |
| adt.Ar1 2.1 | 6 | 100% |
| urdos.URDOS 1.3 | 4 | 100% |

Hadur died in 25 of 280 rounds, at a mean tick of 601. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kawigi.nano.Lib 1.0 | 7 | 28% | 44 |
| vuen.Cake 2.51 | 6 | 24% | 99 |
| radnor.DoctorBob 1.42 | 4 | 16% | 84 |
| oa.weak.FlyMk1 0.1 | 2 | 8% | 17 |
| urdos.URDOS 1.3 | 2 | 8% | 10 |
| bwbaugh.nano.Tirunculus 0.0.0a | 2 | 8% | 5 |
| de.simpleworks.robocode.bots.swiBot 1.0 | 1 | 4% | 5 |
| ghent.ArthurPanzergon 1.0.0 | 1 | 4% | 3 |
| adt.Ar1 2.1 | 0 | 0% | 9 |

Posture (Hadur's M records, 264 rounds): 159502 melee ticks, 49948 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 53 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 53 ticks (242 rounds over 8); rounds whose longest gap at any count was over 8: 254; robots dropped as dead without a death event: 7.

Targeting waves (264 rounds): 47498 sent, 41380 reached their opponent, 12126 virtual hits (29.3% of those reached).

## Melee bench: F04

hadur117.Hadur 3.27rsw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 457 over 8 battles (57.1 per battle, most in one battle 69). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.5 | 90.8 | 111 / 280 | 1.83 | 20.2% | 55695 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.3 | 20.8% | 158 |
| hadur117.Hadur 3.27rsw | 1.8 | 20.2% | 111 |
| apc.LeeroyJenkins2 1.0 | 3.0 | 13.2% | 6 |
| TNT.TNT 0.99.1 | 4.1 | 10.5% | 5 |
| josago.Jorgito 0.16 | 5.3 | 8.7% | 1 |
| css.Delitioner 0.11 | 5.6 | 7.7% | 0 |
| tj.zombie1n 1.0.1 | 7.1 | 6.5% | 0 |
| rampancy.Durandal 2.1d | 7.9 | 5.6% | 0 |
| spin.Bugstard 0.012b | 9.4 | 3.6% | 0 |
| sp.Nanos.Ember 1.1 | 9.6 | 3.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 71.5 | 90.5 | 13 / 35 | 7219 |
| 2 | 2 | 71.5 | 89.8 | 14 / 35 | 7064 |
| 3 | 2 | 72.0 | 92.4 | 16 / 35 | 7104 |
| 4 | 2 | 71.8 | 93.0 | 15 / 35 | 6819 |
| 5 | 1 | 71.7 | 91.1 | 14 / 35 | 7206 |
| 6 | 2 | 71.2 | 90.2 | 13 / 35 | 6778 |
| 7 | 2 | 70.8 | 90.2 | 10 / 35 | 6724 |
| 8 | 1 | 71.2 | 89.5 | 16 / 35 | 6781 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 197 | 37% |
| apc.LeeroyJenkins2 1.0 | 21 | 90% |
| TNT.TNT 0.99.1 | 12 | 83% |
| css.Delitioner 0.11 | 5 | 100% |
| josago.Jorgito 0.16 | 4 | 75% |
| rampancy.Durandal 2.1d | 1 | 100% |

Hadur died in 170 of 280 rounds, at a mean tick of 2370. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 128 | 75% | 204 |
| apc.LeeroyJenkins2 1.0 | 18 | 11% | 38 |
| TNT.TNT 0.99.1 | 12 | 7% | 20 |
| josago.Jorgito 0.16 | 7 | 4% | 9 |
| tj.zombie1n 1.0.1 | 2 | 1% | 2 |
| css.Delitioner 0.11 | 1 | 1% | 4 |
| sp.Nanos.Ember 1.1 | 1 | 1% | 1 |
| rampancy.Durandal 2.1d | 0 | 0% | 2 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 264 rounds): 242956 melee ticks, 400253 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 112 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 112 ticks (261 rounds over 8); rounds whose longest gap at any count was over 8: 261; robots dropped as dead without a death event: 2.

Targeting waves (264 rounds): 72265 sent, 66230 reached their opponent, 10338 virtual hits (15.6% of those reached).

## Melee bench: F05

hadur117.Hadur 3.27rsw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 376 over 8 battles (47.0 per battle, most in one battle 55). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.6 | 82.3 | 86 / 280 | 2.59 | 17.4% | 41997 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| cb.fire.Firestarter 2.0f | 1.8 | 17.5% | 123 |
| hadur117.Hadur 3.27rsw | 2.0 | 17.4% | 86 |
| justin.DemonicRage 3.4 | 2.3 | 16.5% | 52 |
| wompi.Numbat 2.1 | 4.0 | 12.3% | 13 |
| ms.Ares 0.19 | 5.5 | 9.1% | 0 |
| axeBots.HataMoto 3.09 | 5.5 | 9.1% | 6 |
| supersample.SuperBoxBot 1.0 | 7.1 | 5.6% | 0 |
| davidalves.net.DuelistMicroMelee 1.4 | 8.3 | 4.9% | 0 |
| GarmBox.Oranges 1.0 | 9.1 | 4.0% | 0 |
| Queens_teamrobot.UltraRazor 1.0 | 9.5 | 3.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 3 | 66.9 | 79.7 | 13 / 35 | 4929 |
| 2 | 1 | 67.8 | 84.1 | 10 / 35 | 5205 |
| 3 | 1 | 70.1 | 89.5 | 16 / 35 | 5641 |
| 4 | 1 | 69.4 | 87.0 | 14 / 35 | 5492 |
| 5 | 3 | 65.5 | 75.2 | 4 / 35 | 5145 |
| 6 | 3 | 67.0 | 80.6 | 10 / 35 | 5037 |
| 7 | 1 | 68.8 | 85.4 | 12 / 35 | 5717 |
| 8 | 3 | 65.3 | 77.1 | 7 / 35 | 4831 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| justin.DemonicRage 3.4 | 65 | 66% |
| cb.fire.Firestarter 2.0f | 61 | 39% |
| wompi.Numbat 2.1 | 18 | 72% |
| axeBots.HataMoto 3.09 | 4 | 100% |
| ms.Ares 0.19 | 2 | 100% |

Hadur died in 194 of 280 rounds, at a mean tick of 1042. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| cb.fire.Firestarter 2.0f | 72 | 37% | 100 |
| justin.DemonicRage 3.4 | 69 | 36% | 109 |
| wompi.Numbat 2.1 | 35 | 18% | 45 |
| axeBots.HataMoto 3.09 | 8 | 4% | 12 |
| ms.Ares 0.19 | 8 | 4% | 11 |
| davidalves.net.DuelistMicroMelee 1.4 | 1 | 1% | 2 |
| GarmBox.Oranges 1.0 | 1 | 1% | 1 |

Posture (Hadur's M records, 272 rounds): 206560 melee ticks, 122761 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 56 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (272 rounds): longest scan gap while four or more were alive 56 ticks (270 rounds over 8); rounds whose longest gap at any count was over 8: 272; robots dropped as dead without a death event: 1.

Targeting waves (272 rounds): 60278 sent, 53853 reached their opponent, 9192 virtual hits (17.1% of those reached).

## Melee bench: F06

hadur117.Hadur 3.27rsw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 467 over 8 battles (58.4 per battle, most in one battle 67). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.3 | 95.2 | 228 / 280 | 1.44 | 22.5% | 55390 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27rsw | 1.0 | 22.5% | 228 |
| jekl.StoneGhost 0.7 | 2.1 | 14.1% | 18 |
| origin.SleepSiphon 1.7b | 3.1 | 12.9% | 22 |
| pe.minimelee.SandboxMiniMelee 1.1 | 3.9 | 11.5% | 3 |
| mld.Wisdom 1.0 | 4.9 | 10.2% | 2 |
| gg.Wolverine 2.0 | 6.0 | 8.3% | 3 |
| ers.nano.hawk.HawkLA 3.0m | 7.1 | 6.7% | 4 |
| DBall.NUKE 0.1 | 8.3 | 5.8% | 0 |
| spinnercat.Omen 1.0 | 8.6 | 5.6% | 0 |
| sample.Fire 1.0 | 10.0 | 2.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.5 | 95.2 | 28 / 35 | 7008 |
| 2 | 1 | 74.1 | 97.1 | 32 / 35 | 7258 |
| 3 | 1 | 73.1 | 94.3 | 27 / 35 | 6863 |
| 4 | 1 | 73.5 | 95.2 | 29 / 35 | 6984 |
| 5 | 1 | 72.8 | 94.6 | 30 / 35 | 6579 |
| 6 | 1 | 73.8 | 97.5 | 29 / 35 | 7088 |
| 7 | 1 | 72.9 | 92.4 | 27 / 35 | 7067 |
| 8 | 1 | 72.9 | 94.9 | 26 / 35 | 6543 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| jekl.StoneGhost 0.7 | 96 | 94% |
| origin.SleepSiphon 1.7b | 96 | 96% |
| gg.Wolverine 2.0 | 18 | 89% |
| pe.minimelee.SandboxMiniMelee 1.1 | 17 | 88% |
| mld.Wisdom 1.0 | 12 | 92% |
| ers.nano.hawk.HawkLA 3.0m | 5 | 80% |

Hadur died in 52 of 280 rounds, at a mean tick of 863. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| origin.SleepSiphon 1.7b | 18 | 35% | 103 |
| jekl.StoneGhost 0.7 | 16 | 31% | 79 |
| pe.minimelee.SandboxMiniMelee 1.1 | 6 | 12% | 39 |
| gg.Wolverine 2.0 | 5 | 10% | 16 |
| ers.nano.hawk.HawkLA 3.0m | 5 | 10% | 14 |
| mld.Wisdom 1.0 | 2 | 4% | 23 |
| DBall.NUKE 0.1 | 0 | 0% | 3 |
| sample.Fire 1.0 | 0 | 0% | 1 |
| spinnercat.Omen 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 265 rounds): 185666 melee ticks, 63808 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 32 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 32 ticks (254 rounds over 8); rounds whose longest gap at any count was over 8: 260; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 56028 sent, 49888 reached their opponent, 11628 virtual hits (23.3% of those reached).

## Melee bench: F07

hadur117.Hadur 3.27rsw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 385 over 8 battles (48.1 per battle, most in one battle 67). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.7 | 95.6 | 215 / 280 | 1.40 | 23.0% | 63044 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27rsw | 1.0 | 23.0% | 215 |
| rsalesc.melee.Monk 0.3.6c | 2.4 | 15.8% | 15 |
| rtk.Tachikoma 1.0 | 2.6 | 15.7% | 35 |
| oog.melee.CapuletDroid 1.1 | 4.1 | 11.2% | 4 |
| franzor.Lizt 1.3.1 | 4.9 | 10.4% | 11 |
| exauge.GateKeeper 1.1.121g | 6.5 | 8.0% | 0 |
| lrem.micro.MoggFanatic 0.2 | 6.5 | 7.8% | 0 |
| skm.PateranBotlock2 1.0 | 8.0 | 4.1% | 0 |
| sample.Target 1.0 | 9.1 | 2.3% | 0 |
| drd.Dreadknoght 0.9 | 9.9 | 1.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.5 | 94.9 | 26 / 35 | 7843 |
| 2 | 1 | 74.9 | 97.1 | 28 / 35 | 7854 |
| 3 | 1 | 74.8 | 95.6 | 26 / 35 | 8018 |
| 4 | 1 | 74.6 | 94.9 | 29 / 35 | 7797 |
| 5 | 1 | 75.4 | 96.8 | 30 / 35 | 8054 |
| 6 | 1 | 74.1 | 94.3 | 23 / 35 | 7583 |
| 7 | 1 | 74.8 | 94.9 | 30 / 35 | 7660 |
| 8 | 1 | 74.6 | 96.2 | 23 / 35 | 8235 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rtk.Tachikoma 1.0 | 121 | 79% |
| rsalesc.melee.Monk 0.3.6c | 71 | 85% |
| oog.melee.CapuletDroid 1.1 | 37 | 92% |
| franzor.Lizt 1.3.1 | 27 | 81% |
| exauge.GateKeeper 1.1.121g | 2 | 100% |

Hadur died in 66 of 280 rounds, at a mean tick of 1423. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rtk.Tachikoma 1.0 | 38 | 58% | 132 |
| rsalesc.melee.Monk 0.3.6c | 16 | 24% | 94 |
| franzor.Lizt 1.3.1 | 5 | 8% | 3 |
| oog.melee.CapuletDroid 1.1 | 4 | 6% | 38 |
| lrem.micro.MoggFanatic 0.2 | 2 | 3% | 5 |
| exauge.GateKeeper 1.1.121g | 1 | 2% | 4 |
| drd.Dreadknoght 0.9 | 0 | 0% | 2 |

Posture (Hadur's M records, 264 rounds): 230642 melee ticks, 177724 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 54 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 54 ticks (255 rounds over 8); rounds whose longest gap at any count was over 8: 259; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 67505 sent, 61375 reached their opponent, 12330 virtual hits (20.1% of those reached).

## Melee bench: F08

hadur117.Hadur 3.27rsw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 766 over 8 battles (95.8 per battle, most in one battle 114). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.9 | 93.5 | 216 / 280 | 1.59 | 21.6% | 50654 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27rsw | 1.0 | 21.6% | 216 |
| tm.Yuugao 1.0 | 2.5 | 12.7% | 28 |
| shrub.Vapour v159 | 2.9 | 12.3% | 14 |
| Krabb.sliNk.Garm 0.9u | 3.9 | 11.1% | 10 |
| com.spp.robocode.MostlyHarmless 010 | 5.1 | 9.4% | 7 |
| m3thos.Eva00 1.1 | 6.3 | 8.4% | 0 |
| jwst.DAD.DarkAndDarker 1.1 | 6.6 | 8.2% | 4 |
| qualidafial.MajorDick 1.0.1 | 7.8 | 6.9% | 1 |
| SHAM.WOW 1.4 | 9.1 | 5.1% | 0 |
| zyx.nano.BacillusComma 1.0 | 9.9 | 4.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.3 | 94.9 | 29 / 35 | 6383 |
| 2 | 1 | 71.7 | 93.0 | 24 / 35 | 6425 |
| 3 | 1 | 73.4 | 96.2 | 31 / 35 | 7042 |
| 4 | 1 | 71.5 | 91.4 | 25 / 35 | 6394 |
| 5 | 1 | 72.8 | 97.1 | 30 / 35 | 6262 |
| 6 | 1 | 71.8 | 94.3 | 27 / 35 | 6245 |
| 7 | 1 | 69.8 | 87.9 | 23 / 35 | 5716 |
| 8 | 1 | 71.7 | 93.0 | 27 / 35 | 6187 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| tm.Yuugao 1.0 | 75 | 91% |
| Krabb.sliNk.Garm 0.9u | 53 | 89% |
| shrub.Vapour v159 | 47 | 89% |
| com.spp.robocode.MostlyHarmless 010 | 29 | 93% |
| jwst.DAD.DarkAndDarker 1.1 | 16 | 81% |
| m3thos.Eva00 1.1 | 13 | 100% |
| qualidafial.MajorDick 1.0.1 | 4 | 75% |
| SHAM.WOW 1.4 | 2 | 100% |
| zyx.nano.BacillusComma 1.0 | 1 | 100% |

Hadur died in 64 of 280 rounds, at a mean tick of 802. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| tm.Yuugao 1.0 | 15 | 23% | 92 |
| Krabb.sliNk.Garm 0.9u | 15 | 23% | 52 |
| shrub.Vapour v159 | 12 | 19% | 54 |
| com.spp.robocode.MostlyHarmless 010 | 11 | 17% | 36 |
| jwst.DAD.DarkAndDarker 1.1 | 4 | 6% | 16 |
| zyx.nano.BacillusComma 1.0 | 3 | 5% | 7 |
| qualidafial.MajorDick 1.0.1 | 2 | 3% | 5 |
| m3thos.Eva00 1.1 | 1 | 2% | 11 |
| SHAM.WOW 1.4 | 1 | 2% | 6 |

Posture (Hadur's M records, 264 rounds): 188736 melee ticks, 56589 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 663 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 241 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 1.

Targeting waves (264 rounds): 58751 sent, 52623 reached their opponent, 10492 virtual hits (19.9% of those reached).

## Melee bench: F09

hadur117.Hadur 3.27rsw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 566 over 8 battles (70.8 per battle, most in one battle 95). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.7 | 83.3 | 133 / 280 | 2.50 | 17.9% | 37885 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27rsw | 1.3 | 17.9% | 133 |
| positive.Portia 1.26e | 1.8 | 16.5% | 97 |
| kc.micro.Figment 1.0 | 3.0 | 14.0% | 25 |
| yagami.Tidus 0.11 | 4.4 | 10.8% | 3 |
| pedersen.Grishnakh 1.0 | 4.9 | 10.2% | 12 |
| mc2.enemy.Original 0.9 | 5.9 | 8.9% | 7 |
| dft.Calliope 5.6 | 7.0 | 7.5% | 3 |
| step.nanoPri 1.0 | 8.0 | 5.8% | 0 |
| robar.nano.Assertive_Melee 0.2 | 9.4 | 4.2% | 0 |
| rdm.Dueler 0.4x | 9.5 | 4.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.3 | 85.7 | 16 / 35 | 4763 |
| 2 | 1 | 65.8 | 78.1 | 17 / 35 | 4264 |
| 3 | 1 | 71.1 | 91.7 | 22 / 35 | 5606 |
| 4 | 1 | 69.1 | 87.3 | 18 / 35 | 4946 |
| 5 | 1 | 68.9 | 85.4 | 20 / 35 | 4820 |
| 6 | 1 | 66.3 | 80.6 | 14 / 35 | 4381 |
| 7 | 2 | 66.7 | 80.6 | 14 / 35 | 4517 |
| 8 | 2 | 65.4 | 77.1 | 12 / 35 | 4588 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| positive.Portia 1.26e | 76 | 58% |
| kc.micro.Figment 1.0 | 55 | 85% |
| yagami.Tidus 0.11 | 17 | 94% |
| pedersen.Grishnakh 1.0 | 16 | 75% |
| mc2.enemy.Original 0.9 | 11 | 91% |
| dft.Calliope 5.6 | 4 | 75% |
| step.nanoPri 1.0 | 1 | 100% |

Hadur died in 147 of 280 rounds, at a mean tick of 811. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| positive.Portia 1.26e | 59 | 40% | 111 |
| kc.micro.Figment 1.0 | 27 | 18% | 73 |
| pedersen.Grishnakh 1.0 | 18 | 12% | 24 |
| yagami.Tidus 0.11 | 12 | 8% | 23 |
| mc2.enemy.Original 0.9 | 12 | 8% | 21 |
| dft.Calliope 5.6 | 11 | 7% | 17 |
| step.nanoPri 1.0 | 4 | 3% | 6 |
| robar.nano.Assertive_Melee 0.2 | 4 | 3% | 4 |

Posture (Hadur's M records, 266 rounds): 191098 melee ticks, 70938 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 68 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 68 ticks (263 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 60499 sent, 54687 reached their opponent, 8437 virtual hits (15.4% of those reached).

## Melee bench: F10

hadur117.Hadur 3.27rsw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 623 over 8 battles (77.9 per battle, most in one battle 92). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.2 | 97.8 | 244 / 280 | 1.20 | 22.3% | 54370 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27rsw | 1.0 | 22.3% | 244 |
| DTF.Kludgy 1.2b | 2.3 | 14.1% | 19 |
| ne.Chimera 1.2 | 3.3 | 12.7% | 9 |
| ejb.Polaris 1.0.1 | 3.5 | 12.4% | 6 |
| vStar.RAFzilla 2.15 | 5.5 | 9.6% | 1 |
| tvv.micro.Antares 1.1.1 | 5.5 | 9.5% | 1 |
| sam.Samspin 1.0 | 7.4 | 5.4% | 0 |
| kurios.DOSexe .9b | 8.0 | 5.1% | 0 |
| Grystrion.RandomTrackerNOREV 1.0 | 9.0 | 4.6% | 0 |
| donjezza.Muncho 1.0 | 9.6 | 4.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.9 | 98.1 | 30 / 35 | 6589 |
| 2 | 1 | 72.7 | 97.5 | 28 / 35 | 6760 |
| 3 | 1 | 72.9 | 97.8 | 30 / 35 | 6760 |
| 4 | 1 | 73.0 | 97.1 | 30 / 35 | 6674 |
| 5 | 1 | 74.0 | 98.7 | 32 / 35 | 7158 |
| 6 | 1 | 73.7 | 99.7 | 34 / 35 | 6819 |
| 7 | 1 | 73.2 | 96.8 | 31 / 35 | 6694 |
| 8 | 1 | 72.9 | 96.8 | 29 / 35 | 6916 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| DTF.Kludgy 1.2b | 101 | 87% |
| ejb.Polaris 1.0.1 | 66 | 95% |
| ne.Chimera 1.2 | 63 | 92% |
| tvv.micro.Antares 1.1.1 | 16 | 94% |
| vStar.RAFzilla 2.15 | 14 | 100% |
| Grystrion.RandomTrackerNOREV 1.0 | 2 | 100% |
| sam.Samspin 1.0 | 2 | 100% |
| donjezza.Muncho 1.0 | 1 | 100% |
| kurios.DOSexe .9b | 1 | 100% |

Hadur died in 36 of 280 rounds, at a mean tick of 966. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| DTF.Kludgy 1.2b | 17 | 47% | 94 |
| ne.Chimera 1.2 | 10 | 28% | 55 |
| ejb.Polaris 1.0.1 | 6 | 17% | 65 |
| vStar.RAFzilla 2.15 | 2 | 6% | 24 |
| tvv.micro.Antares 1.1.1 | 1 | 3% | 15 |
| kurios.DOSexe .9b | 0 | 0% | 18 |
| sam.Samspin 1.0 | 0 | 0% | 5 |
| donjezza.Muncho 1.0 | 0 | 0% | 2 |
| Grystrion.RandomTrackerNOREV 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 264 rounds): 180224 melee ticks, 78339 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 52 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 52 ticks (230 rounds over 8); rounds whose longest gap at any count was over 8: 237; robots dropped as dead without a death event: 2.

Targeting waves (264 rounds): 57380 sent, 51289 reached their opponent, 9825 virtual hits (19.2% of those reached).

## Melee bench: F11

hadur117.Hadur 3.27rsw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 540 over 8 battles (67.5 per battle, most in one battle 85). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.4 | 86.1 | 138 / 280 | 2.25 | 18.7% | 41353 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27rsw | 1.0 | 18.7% | 138 |
| rz.Aleph 0.34 | 2.0 | 15.8% | 69 |
| cx.mini.Nimrod 0.55 | 3.0 | 12.7% | 20 |
| djc.DynaBot 0.1.1 | 4.3 | 10.9% | 20 |
| rdt199.Warlord 0.73 | 5.0 | 9.8% | 20 |
| br2.MobyDickBot 1.6 | 6.3 | 8.2% | 7 |
| uji.YellohFellah 1.0 | 6.9 | 7.2% | 6 |
| KiraNL.Chupacabra 0.4 | 7.6 | 6.9% | 0 |
| stelo.MirrorNano 1.3 | 9.5 | 4.9% | 0 |
| jeremyreeder.Vincent 2011.12.09 | 9.5 | 5.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.9 | 87.6 | 18 / 35 | 5225 |
| 2 | 1 | 68.5 | 87.0 | 17 / 35 | 5113 |
| 3 | 1 | 68.1 | 85.1 | 15 / 35 | 5147 |
| 4 | 1 | 70.7 | 92.1 | 24 / 35 | 5612 |
| 5 | 1 | 69.3 | 87.9 | 17 / 35 | 5595 |
| 6 | 1 | 65.8 | 79.0 | 13 / 35 | 4822 |
| 7 | 1 | 68.0 | 85.4 | 20 / 35 | 4748 |
| 8 | 1 | 67.5 | 84.8 | 14 / 35 | 5091 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rz.Aleph 0.34 | 81 | 67% |
| cx.mini.Nimrod 0.55 | 37 | 78% |
| rdt199.Warlord 0.73 | 26 | 73% |
| djc.DynaBot 0.1.1 | 21 | 81% |
| br2.MobyDickBot 1.6 | 13 | 77% |
| uji.YellohFellah 1.0 | 10 | 90% |

Hadur died in 143 of 280 rounds, at a mean tick of 899. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rz.Aleph 0.34 | 66 | 46% | 125 |
| cx.mini.Nimrod 0.55 | 24 | 17% | 47 |
| rdt199.Warlord 0.73 | 20 | 14% | 39 |
| djc.DynaBot 0.1.1 | 14 | 10% | 31 |
| br2.MobyDickBot 1.6 | 6 | 4% | 9 |
| KiraNL.Chupacabra 0.4 | 5 | 3% | 9 |
| uji.YellohFellah 1.0 | 3 | 2% | 14 |
| stelo.MirrorNano 1.3 | 3 | 2% | 3 |
| jeremyreeder.Vincent 2011.12.09 | 2 | 1% | 2 |

Posture (Hadur's M records, 266 rounds): 204954 melee ticks, 65052 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 38 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 38 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 1.

Targeting waves (266 rounds): 64045 sent, 57944 reached their opponent, 8224 virtual hits (14.2% of those reached).

## Melee bench: F12

hadur117.Hadur 3.27rsw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 522 over 8 battles (65.3 per battle, most in one battle 79). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.8 | 89.7 | 185 / 280 | 1.93 | 19.8% | 40494 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27rsw | 1.0 | 19.8% | 185 |
| bts.wiki.RipCurl 0.9b | 2.9 | 13.3% | 30 |
| nat.PallasHawk 1.0 | 2.9 | 12.8% | 37 |
| darkcanuck.Leon 1.01 | 3.3 | 12.6% | 16 |
| brainfade.melee.Genghis 0.36 | 5.0 | 10.0% | 6 |
| jrm.Test0 1.0 | 6.0 | 8.4% | 4 |
| cs.sheldor.Talon 1.1 | 7.6 | 6.6% | 0 |
| jp.Perpy 16.0 | 8.3 | 6.0% | 1 |
| stuff.Vlad 0.1 | 9.0 | 5.5% | 0 |
| jaybot.bots.Oddball 4.0 | 9.1 | 5.1% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.3 | 89.2 | 22 / 35 | 4831 |
| 2 | 1 | 70.3 | 91.1 | 26 / 35 | 5093 |
| 3 | 1 | 68.3 | 86.0 | 20 / 35 | 4755 |
| 4 | 1 | 70.3 | 89.2 | 26 / 35 | 5393 |
| 5 | 1 | 69.9 | 91.1 | 20 / 35 | 5034 |
| 6 | 1 | 69.2 | 88.9 | 23 / 35 | 4837 |
| 7 | 1 | 71.5 | 93.3 | 26 / 35 | 5540 |
| 8 | 1 | 69.5 | 88.6 | 22 / 35 | 5011 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| nat.PallasHawk 1.0 | 69 | 72% |
| bts.wiki.RipCurl 0.9b | 68 | 87% |
| darkcanuck.Leon 1.01 | 53 | 94% |
| brainfade.melee.Genghis 0.36 | 13 | 100% |
| jrm.Test0 1.0 | 8 | 88% |
| cs.sheldor.Talon 1.1 | 4 | 100% |
| jaybot.bots.Oddball 4.0 | 1 | 100% |
| jp.Perpy 16.0 | 1 | 100% |

Hadur died in 96 of 280 rounds, at a mean tick of 682. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| nat.PallasHawk 1.0 | 32 | 33% | 86 |
| bts.wiki.RipCurl 0.9b | 26 | 27% | 66 |
| brainfade.melee.Genghis 0.36 | 13 | 14% | 27 |
| darkcanuck.Leon 1.01 | 9 | 9% | 67 |
| jrm.Test0 1.0 | 9 | 9% | 15 |
| jaybot.bots.Oddball 4.0 | 3 | 3% | 5 |
| jp.Perpy 16.0 | 2 | 2% | 6 |
| cs.sheldor.Talon 1.1 | 1 | 1% | 5 |
| stuff.Vlad 0.1 | 1 | 1% | 2 |

Posture (Hadur's M records, 267 rounds): 170902 melee ticks, 48774 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 44 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 44 ticks (263 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 56226 sent, 49918 reached their opponent, 9023 virtual hits (18.1% of those reached).

## Melee bench: F13

hadur117.Hadur 3.27rsw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 430 over 8 battles (53.8 per battle, most in one battle 64). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.1 | 86.2 | 135 / 280 | 2.25 | 17.9% | 39762 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27rsw | 1.1 | 17.9% | 135 |
| mn.Combat 3.25.0 | 2.4 | 16.1% | 68 |
| ags.Glacier 0.2.11 | 2.5 | 16.1% | 54 |
| shinh.Entangled 0.3 | 4.3 | 11.7% | 16 |
| gh.micro.Gruweltje 0.7 | 4.8 | 11.0% | 5 |
| apc.Colossus2 0.17 | 6.3 | 7.5% | 1 |
| stelo.Wang 1.0 | 6.9 | 6.9% | 1 |
| ayk.WallHugger 1.0 | 8.4 | 5.0% | 0 |
| maribo.FollowFire 1 | 8.5 | 4.7% | 0 |
| sample.Tracker 1.0 | 10.0 | 3.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 66.7 | 84.1 | 14 / 35 | 4534 |
| 2 | 1 | 67.9 | 85.1 | 16 / 35 | 4967 |
| 3 | 1 | 69.6 | 89.8 | 20 / 35 | 5186 |
| 4 | 1 | 70.4 | 92.4 | 21 / 35 | 5697 |
| 5 | 1 | 66.4 | 80.3 | 14 / 35 | 4891 |
| 6 | 1 | 67.6 | 85.4 | 15 / 35 | 4780 |
| 7 | 1 | 67.9 | 87.0 | 18 / 35 | 4755 |
| 8 | 1 | 68.0 | 85.1 | 17 / 35 | 4952 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| mn.Combat 3.25.0 | 89 | 71% |
| ags.Glacier 0.2.11 | 63 | 73% |
| shinh.Entangled 0.3 | 22 | 73% |
| gh.micro.Gruweltje 0.7 | 10 | 80% |
| stelo.Wang 1.0 | 3 | 67% |

Hadur died in 145 of 280 rounds, at a mean tick of 818. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| ags.Glacier 0.2.11 | 47 | 32% | 88 |
| mn.Combat 3.25.0 | 44 | 30% | 104 |
| shinh.Entangled 0.3 | 29 | 20% | 45 |
| gh.micro.Gruweltje 0.7 | 12 | 8% | 25 |
| stelo.Wang 1.0 | 6 | 4% | 9 |
| maribo.FollowFire 1 | 4 | 3% | 5 |
| apc.Colossus2 0.17 | 2 | 1% | 2 |
| ayk.WallHugger 1.0 | 1 | 1% | 1 |

Posture (Hadur's M records, 266 rounds): 191705 melee ticks, 89902 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 86 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 86 ticks (254 rounds over 8); rounds whose longest gap at any count was over 8: 263; robots dropped as dead without a death event: 1.

Targeting waves (266 rounds): 54448 sent, 47874 reached their opponent, 7622 virtual hits (15.9% of those reached).

## Melee bench: F14

hadur117.Hadur 3.27rsw against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 311 over 8 battles (38.9 per battle, most in one battle 51). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.9 | 97.8 | 264 / 280 | 1.18 | 26.2% | 60018 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27rsw | 1.0 | 26.2% | 264 |
| simonton.micro.Sprout 1.1.3 | 2.0 | 17.1% | 13 |
| sanyi.mikrobi.Roberto 1.0 | 3.1 | 11.1% | 2 |
| co.edu.usb.rc.LidisTron 1.0 | 4.6 | 10.0% | 0 |
| Lo_Ian.Gandalf_V4 4.0 | 5.4 | 9.4% | 0 |
| sheldor.micro.PointInLineRRAL 1.0 | 5.9 | 9.2% | 1 |
| dmh.robocode.robot.RedDwarf 0.4 | 6.0 | 8.8% | 0 |
| pa.Improved 1.0 | 8.0 | 6.5% | 0 |
| sample.TrackFire 1.0 | 9.0 | 1.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 75.5 | 99.6 | 34 / 35 | 7818 |
| 2 | 1 | 75.5 | 99.6 | 34 / 35 | 7626 |
| 3 | 1 | 74.9 | 97.1 | 31 / 35 | 7532 |
| 4 | 1 | 74.8 | 97.1 | 32 / 35 | 7387 |
| 5 | 1 | 75.2 | 100.0 | 35 / 35 | 7500 |
| 6 | 1 | 73.5 | 93.6 | 32 / 35 | 6923 |
| 7 | 1 | 75.4 | 97.1 | 34 / 35 | 7951 |
| 8 | 1 | 74.5 | 98.2 | 32 / 35 | 7281 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| simonton.micro.Sprout 1.1.3 | 176 | 97% |
| sheldor.micro.PointInLineRRAL 1.0 | 37 | 97% |
| sanyi.mikrobi.Roberto 1.0 | 37 | 97% |
| co.edu.usb.rc.LidisTron 1.0 | 10 | 100% |
| pa.Improved 1.0 | 5 | 100% |
| dmh.robocode.robot.RedDwarf 0.4 | 4 | 100% |
| Lo_Ian.Gandalf_V4 4.0 | 1 | 100% |

Hadur died in 16 of 280 rounds, at a mean tick of 687. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| simonton.micro.Sprout 1.1.3 | 6 | 38% | 134 |
| dmh.robocode.robot.RedDwarf 0.4 | 3 | 19% | 9 |
| sheldor.micro.PointInLineRRAL 1.0 | 2 | 13% | 38 |
| co.edu.usb.rc.LidisTron 1.0 | 2 | 13% | 20 |
| sanyi.mikrobi.Roberto 1.0 | 1 | 6% | 49 |
| Lo_Ian.Gandalf_V4 4.0 | 1 | 6% | 12 |
| sample.TrackFire 1.0 | 1 | 6% | 2 |
| pa.Improved 1.0 | 0 | 0% | 10 |

Posture (Hadur's M records, 265 rounds): 156400 melee ticks, 67946 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 42 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 42 ticks (210 rounds over 8); rounds whose longest gap at any count was over 8: 223; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 45648 sent, 40289 reached their opponent, 11077 virtual hits (27.5% of those reached).

## Melee bench: F15

hadur117.Hadur 3.27rsw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 644 over 8 battles (80.5 per battle, most in one battle 94). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.5 | 90.9 | 206 / 280 | 1.82 | 21.1% | 51182 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27rsw | 1.0 | 21.1% | 206 |
| kawigi.micro.Shiz 1.1 | 2.3 | 13.6% | 23 |
| emp.Yngwie 1.11 | 3.1 | 12.5% | 26 |
| mld.DustBunny 3.8 | 3.6 | 12.3% | 10 |
| cb.nano.Insomnia 1.0 | 5.1 | 9.6% | 5 |
| kawigi.robot.Girl 1.2 | 6.0 | 8.9% | 10 |
| lambdaxy.TBot 0.1 | 7.3 | 7.3% | 0 |
| Grystrion.TrackerWO 1.0 | 7.6 | 6.4% | 0 |
| divineomega.TrialBot 0.003 | 9.1 | 4.5% | 1 |
| com.cgarias.rc.AdvancedTrackerII 1.0 | 9.9 | 3.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.7 | 88.9 | 23 / 35 | 6421 |
| 2 | 1 | 71.8 | 92.4 | 29 / 35 | 6087 |
| 3 | 1 | 70.8 | 87.0 | 24 / 35 | 6315 |
| 4 | 1 | 71.0 | 89.5 | 25 / 35 | 6358 |
| 5 | 1 | 72.4 | 92.7 | 27 / 35 | 6448 |
| 6 | 1 | 73.3 | 96.8 | 29 / 35 | 6842 |
| 7 | 1 | 72.1 | 91.4 | 26 / 35 | 6773 |
| 8 | 1 | 70.2 | 88.3 | 23 / 35 | 5938 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| emp.Yngwie 1.11 | 100 | 91% |
| kawigi.micro.Shiz 1.1 | 46 | 91% |
| mld.DustBunny 3.8 | 42 | 100% |
| kawigi.robot.Girl 1.2 | 20 | 95% |
| divineomega.TrialBot 0.003 | 9 | 89% |
| cb.nano.Insomnia 1.0 | 5 | 60% |
| Grystrion.TrackerWO 1.0 | 1 | 100% |

Hadur died in 75 of 280 rounds, at a mean tick of 823. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| emp.Yngwie 1.11 | 21 | 28% | 115 |
| kawigi.micro.Shiz 1.1 | 17 | 23% | 53 |
| mld.DustBunny 3.8 | 11 | 15% | 47 |
| kawigi.robot.Girl 1.2 | 9 | 12% | 26 |
| cb.nano.Insomnia 1.0 | 9 | 12% | 15 |
| lambdaxy.TBot 0.1 | 3 | 4% | 5 |
| divineomega.TrialBot 0.003 | 2 | 3% | 13 |
| Grystrion.TrackerWO 1.0 | 2 | 3% | 4 |
| com.cgarias.rc.AdvancedTrackerII 1.0 | 0 | 0% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 265 rounds): 202692 melee ticks, 66106 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 42 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 42 ticks (263 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 1.

Targeting waves (265 rounds): 64415 sent, 58307 reached their opponent, 10385 virtual hits (17.8% of those reached).

## Melee bench: F16

hadur117.Hadur 3.27rsw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 610 over 8 battles (76.3 per battle, most in one battle 100). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.6 | 95.5 | 230 / 280 | 1.41 | 22.8% | 58070 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27rsw | 1.0 | 22.8% | 230 |
| gh.Griezel 0.5.2 | 2.1 | 15.0% | 28 |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 2.9 | 13.6% | 3 |
| techdude.forest.FlamingForest 1.1 | 4.3 | 10.2% | 12 |
| bvh.fnr.Fenrir 0.36l | 5.4 | 9.0% | 3 |
| tvv.nano.Polaris 1.2 | 5.6 | 8.5% | 2 |
| stelo.IntrinsicVolatility 1.4 | 6.8 | 7.7% | 2 |
| asd.Cthulhu 1.3 | 8.9 | 4.6% | 0 |
| divineomega.DivineBot 1.9.4.5 | 8.9 | 4.4% | 1 |
| repositorio.NanoStep 1.0 | 9.3 | 4.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.1 | 95.9 | 28 / 35 | 7630 |
| 2 | 1 | 74.4 | 98.4 | 32 / 35 | 7210 |
| 3 | 1 | 71.8 | 91.4 | 24 / 35 | 6545 |
| 4 | 1 | 74.5 | 97.1 | 31 / 35 | 7660 |
| 5 | 1 | 73.4 | 94.6 | 30 / 35 | 7095 |
| 6 | 1 | 74.5 | 98.7 | 32 / 35 | 7455 |
| 7 | 1 | 73.0 | 94.6 | 26 / 35 | 7032 |
| 8 | 1 | 73.4 | 93.0 | 27 / 35 | 7443 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| gh.Griezel 0.5.2 | 125 | 92% |
| techdude.forest.FlamingForest 1.1 | 56 | 89% |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 34 | 91% |
| bvh.fnr.Fenrir 0.36l | 9 | 100% |
| tvv.nano.Polaris 1.2 | 9 | 89% |
| divineomega.DivineBot 1.9.4.5 | 7 | 100% |
| stelo.IntrinsicVolatility 1.4 | 7 | 100% |
| asd.Cthulhu 1.3 | 2 | 100% |
| repositorio.NanoStep 1.0 | 1 | 100% |

Hadur died in 51 of 280 rounds, at a mean tick of 1008. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| gh.Griezel 0.5.2 | 17 | 33% | 126 |
| bvh.fnr.Fenrir 0.36l | 10 | 20% | 23 |
| techdude.forest.FlamingForest 1.1 | 8 | 16% | 61 |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 7 | 14% | 30 |
| tvv.nano.Polaris 1.2 | 3 | 6% | 6 |
| stelo.IntrinsicVolatility 1.4 | 2 | 4% | 17 |
| divineomega.DivineBot 1.9.4.5 | 2 | 4% | 10 |
| asd.Cthulhu 1.3 | 1 | 2% | 4 |
| repositorio.NanoStep 1.0 | 0 | 0% | 3 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 264 rounds): 220201 melee ticks, 97215 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 43 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 43 ticks (263 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 1.

Targeting waves (264 rounds): 69496 sent, 63567 reached their opponent, 11278 virtual hits (17.7% of those reached).

## Melee bench: F17

hadur117.Hadur 3.27rsw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 704 over 8 battles (88.0 per battle, most in one battle 100). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.5 | 91.3 | 201 / 280 | 1.79 | 21.8% | 58083 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27rsw | 1.0 | 21.8% | 201 |
| oog.melee.Mercutio 1.0 | 2.8 | 12.8% | 28 |
| et.Predator 1.8 | 2.8 | 13.2% | 17 |
| cx.BlestPain 1.41 | 3.5 | 11.8% | 25 |
| ahf.NanoAndrew .4 | 5.6 | 10.0% | 4 |
| maribo.melee.BMV 0.1 | 6.1 | 8.8% | 2 |
| nic.Nicator 2.4 | 6.3 | 8.4% | 2 |
| edu.otg.spr.TheTeacher 1.2 | 8.4 | 5.4% | 1 |
| tex.Longbot 0.4 | 8.6 | 5.1% | 0 |
| goblin.Bender 2.4 | 10.0 | 2.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.5 | 92.7 | 26 / 35 | 7002 |
| 2 | 1 | 70.5 | 85.1 | 19 / 35 | 6902 |
| 3 | 1 | 71.7 | 88.6 | 27 / 35 | 7036 |
| 4 | 1 | 73.1 | 92.4 | 25 / 35 | 7552 |
| 5 | 1 | 72.1 | 90.2 | 23 / 35 | 7169 |
| 6 | 1 | 73.2 | 94.6 | 26 / 35 | 7241 |
| 7 | 1 | 73.7 | 94.9 | 27 / 35 | 7669 |
| 8 | 1 | 73.1 | 91.7 | 28 / 35 | 7512 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| et.Predator 1.8 | 81 | 91% |
| oog.melee.Mercutio 1.0 | 65 | 82% |
| cx.BlestPain 1.41 | 55 | 91% |
| ahf.NanoAndrew .4 | 15 | 100% |
| edu.otg.spr.TheTeacher 1.2 | 4 | 75% |
| maribo.melee.BMV 0.1 | 4 | 100% |
| goblin.Bender 2.4 | 1 | 100% |
| nic.Nicator 2.4 | 1 | 100% |

Hadur died in 79 of 280 rounds, at a mean tick of 896. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| oog.melee.Mercutio 1.0 | 20 | 25% | 72 |
| et.Predator 1.8 | 18 | 23% | 76 |
| cx.BlestPain 1.41 | 18 | 23% | 74 |
| ahf.NanoAndrew .4 | 9 | 11% | 20 |
| maribo.melee.BMV 0.1 | 6 | 8% | 10 |
| nic.Nicator 2.4 | 4 | 5% | 10 |
| tex.Longbot 0.4 | 3 | 4% | 5 |
| edu.otg.spr.TheTeacher 1.2 | 1 | 1% | 9 |
| goblin.Bender 2.4 | 0 | 0% | 1 |

Posture (Hadur's M records, 264 rounds): 196273 melee ticks, 138358 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 184 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 184 ticks (255 rounds over 8); rounds whose longest gap at any count was over 8: 259; robots dropped as dead without a death event: 2.

Targeting waves (264 rounds): 63985 sent, 58059 reached their opponent, 12339 virtual hits (21.3% of those reached).

## Melee bench: F18

hadur117.Hadur 3.27rsw against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 623 over 8 battles (77.9 per battle, most in one battle 91). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.4 | 94.7 | 229 / 280 | 1.43 | 24.1% | 47303 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27rsw | 1.0 | 24.1% | 229 |
| agd.Mooserwirt2 2.7 | 2.1 | 14.1% | 19 |
| uji.DBH 1.1 | 2.9 | 13.1% | 12 |
| sigterm.Sigterm 1.0 | 4.6 | 10.2% | 11 |
| ratosh.Nobo 0.21 | 5.8 | 9.0% | 2 |
| kawigi.mini.Fhqwhgads 1.1 | 5.8 | 9.2% | 3 |
| spinnercat.Robovirus 2.718 | 6.1 | 8.8% | 2 |
| stelo.WangRobot 1.0 | 8.4 | 5.7% | 2 |
| WarfaJibril.Jibril_Warfa_Andromeda 1.11 | 8.4 | 5.8% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.9 | 91.8 | 25 / 35 | 5457 |
| 2 | 1 | 73.2 | 96.1 | 32 / 35 | 6205 |
| 3 | 1 | 72.8 | 95.4 | 30 / 35 | 5877 |
| 4 | 1 | 72.0 | 92.9 | 25 / 35 | 6021 |
| 5 | 1 | 73.4 | 97.1 | 31 / 35 | 6352 |
| 6 | 1 | 73.3 | 97.9 | 30 / 35 | 6296 |
| 7 | 1 | 72.5 | 95.0 | 29 / 35 | 5735 |
| 8 | 1 | 70.7 | 91.4 | 27 / 35 | 5360 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| uji.DBH 1.1 | 78 | 94% |
| agd.Mooserwirt2 2.7 | 77 | 90% |
| sigterm.Sigterm 1.0 | 48 | 90% |
| kawigi.mini.Fhqwhgads 1.1 | 18 | 89% |
| ratosh.Nobo 0.21 | 16 | 100% |
| stelo.WangRobot 1.0 | 5 | 100% |
| spinnercat.Robovirus 2.718 | 4 | 100% |
| WarfaJibril.Jibril_Warfa_Andromeda 1.11 | 3 | 100% |

Hadur died in 52 of 280 rounds, at a mean tick of 877. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| agd.Mooserwirt2 2.7 | 16 | 31% | 76 |
| uji.DBH 1.1 | 14 | 27% | 62 |
| sigterm.Sigterm 1.0 | 12 | 23% | 54 |
| ratosh.Nobo 0.21 | 4 | 8% | 22 |
| kawigi.mini.Fhqwhgads 1.1 | 3 | 6% | 25 |
| spinnercat.Robovirus 2.718 | 1 | 2% | 19 |
| WarfaJibril.Jibril_Warfa_Andromeda 1.11 | 1 | 2% | 9 |
| stelo.WangRobot 1.0 | 0 | 0% | 11 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 264 rounds): 171491 melee ticks, 68960 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 81 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 81 ticks (245 rounds over 8); rounds whose longest gap at any count was over 8: 251; robots dropped as dead without a death event: 3.

Targeting waves (264 rounds): 50774 sent, 45440 reached their opponent, 10056 virtual hits (22.1% of those reached).

## Melee bench: F19

hadur117.Hadur 3.27rsw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 662 over 8 battles (82.8 per battle, most in one battle 99). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.4 | 98.0 | 263 / 280 | 1.18 | 23.3% | 57626 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27rsw | 1.0 | 23.3% | 263 |
| davidalves.net.DuelistMiniMelee 1.2 | 2.0 | 14.3% | 7 |
| krillr.mini.JointStrike 2.0.0 | 3.6 | 11.8% | 1 |
| mld.Infinity 2.2 | 3.9 | 11.3% | 1 |
| erdnis.Rover 0.3 | 4.5 | 10.7% | 5 |
| patson.PatsonTestBot 1.0 | 6.4 | 8.2% | 0 |
| mbh.Mbh 0.1 | 6.9 | 7.4% | 0 |
| pac.ABC 2.1 | 7.9 | 6.4% | 3 |
| pbg.R2D2 1.0 | 8.9 | 5.1% | 0 |
| pedersen.Moron 2.0 | 10.0 | 1.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 75.1 | 99.7 | 34 / 35 | 7582 |
| 2 | 1 | 73.9 | 95.2 | 31 / 35 | 7397 |
| 3 | 1 | 74.2 | 97.1 | 32 / 35 | 7289 |
| 4 | 1 | 75.2 | 99.4 | 34 / 35 | 7644 |
| 5 | 1 | 73.9 | 97.5 | 33 / 35 | 6601 |
| 6 | 1 | 74.3 | 99.7 | 34 / 35 | 6830 |
| 7 | 1 | 74.0 | 95.9 | 31 / 35 | 7222 |
| 8 | 1 | 74.4 | 99.4 | 34 / 35 | 7061 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| davidalves.net.DuelistMiniMelee 1.2 | 154 | 99% |
| krillr.mini.JointStrike 2.0.0 | 46 | 100% |
| erdnis.Rover 0.3 | 31 | 90% |
| mld.Infinity 2.2 | 11 | 100% |
| patson.PatsonTestBot 1.0 | 10 | 100% |
| mbh.Mbh 0.1 | 8 | 100% |
| pac.ABC 2.1 | 4 | 100% |
| pbg.R2D2 1.0 | 3 | 100% |

Hadur died in 17 of 280 rounds, at a mean tick of 656. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| krillr.mini.JointStrike 2.0.0 | 4 | 24% | 55 |
| davidalves.net.DuelistMiniMelee 1.2 | 3 | 18% | 73 |
| erdnis.Rover 0.3 | 3 | 18% | 37 |
| mld.Infinity 2.2 | 2 | 12% | 40 |
| patson.PatsonTestBot 1.0 | 2 | 12% | 25 |
| pac.ABC 2.1 | 2 | 12% | 13 |
| pbg.R2D2 1.0 | 1 | 6% | 9 |
| mbh.Mbh 0.1 | 0 | 0% | 18 |

Posture (Hadur's M records, 265 rounds): 161892 melee ticks, 49821 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 33 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 33 ticks (246 rounds over 8); rounds whose longest gap at any count was over 8: 251; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 53526 sent, 47569 reached their opponent, 10635 virtual hits (22.4% of those reached).

## Melee bench: F20

hadur117.Hadur 3.27rsw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 590 over 8 battles (73.8 per battle, most in one battle 84). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.4 | 94.1 | 223 / 280 | 1.53 | 22.6% | 58366 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27rsw | 1.0 | 22.6% | 223 |
| trm.Wrekt 1.1.6.f | 2.0 | 15.5% | 34 |
| catcat20.Rabbit 0.001 | 3.9 | 10.7% | 9 |
| nz.jdc.nano.GridFu 1.0 | 4.1 | 10.8% | 4 |
| fwb.Nine 1.0.1 | 4.1 | 10.7% | 9 |
| m3thos.mini.Eva01 0.5.5 | 6.0 | 8.6% | 2 |
| bayen.nut.Squirrel 1.615 | 7.0 | 6.9% | 0 |
| ntc.ControlledChaos 1.1.4 | 8.4 | 5.2% | 0 |
| djdjdj.NanoSkunk10 1.0 | 8.6 | 5.0% | 0 |
| sample.MyFirstJuniorRobot 1.0 | 9.9 | 3.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 75.0 | 98.7 | 32 / 35 | 8005 |
| 2 | 1 | 73.6 | 93.7 | 28 / 35 | 7472 |
| 3 | 1 | 74.4 | 98.7 | 32 / 35 | 7455 |
| 4 | 1 | 72.0 | 88.9 | 23 / 35 | 7132 |
| 5 | 1 | 73.6 | 95.2 | 30 / 35 | 7173 |
| 6 | 1 | 72.5 | 92.4 | 25 / 35 | 7025 |
| 7 | 1 | 72.6 | 91.7 | 26 / 35 | 6863 |
| 8 | 1 | 73.4 | 93.3 | 27 / 35 | 7241 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| trm.Wrekt 1.1.6.f | 128 | 87% |
| fwb.Nine 1.0.1 | 54 | 100% |
| catcat20.Rabbit 0.001 | 44 | 93% |
| nz.jdc.nano.GridFu 1.0 | 11 | 91% |
| bayen.nut.Squirrel 1.615 | 3 | 100% |
| m3thos.mini.Eva01 0.5.5 | 2 | 100% |
| ntc.ControlledChaos 1.1.4 | 1 | 100% |
| sample.MyFirstJuniorRobot 1.0 | 1 | 100% |

Hadur died in 58 of 280 rounds, at a mean tick of 930. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| trm.Wrekt 1.1.6.f | 37 | 64% | 141 |
| catcat20.Rabbit 0.001 | 5 | 9% | 62 |
| fwb.Nine 1.0.1 | 5 | 9% | 16 |
| m3thos.mini.Eva01 0.5.5 | 4 | 7% | 17 |
| nz.jdc.nano.GridFu 1.0 | 3 | 5% | 20 |
| djdjdj.NanoSkunk10 1.0 | 2 | 3% | 6 |
| bayen.nut.Squirrel 1.615 | 1 | 2% | 9 |
| ntc.ControlledChaos 1.1.4 | 0 | 0% | 3 |
| sample.MyFirstJuniorRobot 1.0 | 0 | 0% | 3 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 265 rounds): 202690 melee ticks, 87259 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 22 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 22 ticks (259 rounds over 8); rounds whose longest gap at any count was over 8: 262; robots dropped as dead without a death event: 3.

Targeting waves (265 rounds): 62294 sent, 56371 reached their opponent, 12411 virtual hits (22.0% of those reached).

## Melee bench: F21

hadur117.Hadur 3.27rsw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 355 over 8 battles (44.4 per battle, most in one battle 58). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.7 | 96.1 | 234 / 280 | 1.35 | 22.8% | 56235 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27rsw | 1.0 | 22.8% | 234 |
| eem.EvBot v4.6.16 | 2.0 | 15.8% | 34 |
| dummy.mini.Scimitar 1.01 | 3.0 | 14.0% | 4 |
| cf.RiO.RiOx 4.2.1 | 4.0 | 11.5% | 4 |
| eld.Hmm 1.0 | 5.3 | 8.1% | 4 |
| oa.weak.BotherBot 0.1 | 5.8 | 7.3% | 0 |
| PSW.Relentless 0.1 | 7.9 | 5.6% | 0 |
| fire219.CatBot 1.0 | 8.0 | 5.7% | 0 |
| el.JumpShoot 0.2 | 8.1 | 5.5% | 0 |
| arthord.MannyPacquiao Beta | 10.0 | 3.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.3 | 96.5 | 30 / 35 | 6739 |
| 2 | 1 | 73.5 | 94.9 | 28 / 35 | 7172 |
| 3 | 1 | 74.1 | 95.9 | 27 / 35 | 7372 |
| 4 | 1 | 74.0 | 97.1 | 28 / 35 | 7117 |
| 5 | 1 | 73.2 | 95.2 | 26 / 35 | 6831 |
| 6 | 1 | 73.6 | 93.7 | 30 / 35 | 7000 |
| 7 | 1 | 73.2 | 96.2 | 31 / 35 | 6583 |
| 8 | 1 | 75.1 | 99.4 | 34 / 35 | 7421 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.EvBot v4.6.16 | 185 | 90% |
| dummy.mini.Scimitar 1.01 | 33 | 94% |
| cf.RiO.RiOx 4.2.1 | 28 | 100% |
| eld.Hmm 1.0 | 9 | 67% |
| oa.weak.BotherBot 0.1 | 1 | 100% |

Hadur died in 46 of 280 rounds, at a mean tick of 1146. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.EvBot v4.6.16 | 25 | 54% | 139 |
| dummy.mini.Scimitar 1.01 | 8 | 17% | 74 |
| eld.Hmm 1.0 | 5 | 11% | 26 |
| cf.RiO.RiOx 4.2.1 | 4 | 9% | 26 |
| PSW.Relentless 0.1 | 3 | 7% | 5 |
| arthord.MannyPacquiao Beta | 1 | 2% | 2 |
| oa.weak.BotherBot 0.1 | 0 | 0% | 6 |

Posture (Hadur's M records, 264 rounds): 227474 melee ticks, 107367 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 85 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 85 ticks (259 rounds over 8); rounds whose longest gap at any count was over 8: 263; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 64129 sent, 58202 reached their opponent, 10182 virtual hits (17.5% of those reached).

## Melee bench: F22

hadur117.Hadur 3.27rsw against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 517 over 8 battles (64.6 per battle, most in one battle 84). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.8 | 91.0 | 175 / 280 | 1.72 | 22.1% | 43214 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27rsw | 1.0 | 22.1% | 175 |
| pe.SandboxDT 2.71m | 2.4 | 16.5% | 57 |
| kvk.HebusLeTroll 0.35 | 2.6 | 15.5% | 32 |
| jlm.javaDisturbance 0.59 | 4.0 | 12.8% | 10 |
| bigpete.Stewie 1.0 | 5.0 | 10.5% | 3 |
| yk.JahRoslav 1.1 | 6.3 | 6.5% | 2 |
| tad.Dalek98 0.98 | 7.1 | 6.0% | 1 |
| gg.Squaraus 0.6 | 7.8 | 5.5% | 0 |
| pbg.NinjaX 1.2 | 8.9 | 4.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.2 | 92.9 | 22 / 35 | 5613 |
| 2 | 1 | 70.7 | 91.1 | 19 / 35 | 5391 |
| 3 | 1 | 69.6 | 87.9 | 18 / 35 | 5323 |
| 4 | 1 | 71.3 | 92.1 | 23 / 35 | 5627 |
| 5 | 1 | 70.3 | 87.9 | 21 / 35 | 5137 |
| 6 | 1 | 71.3 | 93.9 | 27 / 35 | 5371 |
| 7 | 1 | 71.3 | 90.4 | 22 / 35 | 5634 |
| 8 | 1 | 70.8 | 92.1 | 23 / 35 | 5118 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| pe.SandboxDT 2.71m | 78 | 67% |
| kvk.HebusLeTroll 0.35 | 77 | 79% |
| jlm.javaDisturbance 0.59 | 46 | 91% |
| bigpete.Stewie 1.0 | 16 | 94% |
| yk.JahRoslav 1.1 | 4 | 50% |
| tad.Dalek98 0.98 | 2 | 100% |
| gg.Squaraus 0.6 | 1 | 100% |

Hadur died in 105 of 280 rounds, at a mean tick of 972. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pe.SandboxDT 2.71m | 44 | 42% | 96 |
| jlm.javaDisturbance 0.59 | 30 | 29% | 76 |
| kvk.HebusLeTroll 0.35 | 26 | 25% | 70 |
| yk.JahRoslav 1.1 | 2 | 2% | 8 |
| bigpete.Stewie 1.0 | 1 | 1% | 20 |
| tad.Dalek98 0.98 | 1 | 1% | 5 |
| gg.Squaraus 0.6 | 1 | 1% | 4 |
| pbg.NinjaX 1.2 | 0 | 0% | 1 |

Posture (Hadur's M records, 265 rounds): 198467 melee ticks, 68950 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 40 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 40 ticks (247 rounds over 8); rounds whose longest gap at any count was over 8: 256; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 57661 sent, 52367 reached their opponent, 7522 virtual hits (14.4% of those reached).

## Melee bench: F23

hadur117.Hadur 3.27rsw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 308 over 8 battles (38.5 per battle, most in one battle 45). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 75.8 | 99.0 | 264 / 280 | 1.09 | 24.4% | 63143 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27rsw | 1.0 | 24.4% | 264 |
| pe.SandboxLump 1.52 | 2.0 | 15.6% | 12 |
| cre.Karolos 0.32 | 3.0 | 13.5% | 4 |
| stelo.AreaTargetingBot 1.1 | 4.4 | 9.9% | 0 |
| stelo.RamTrackSurfer 1.2 | 5.3 | 8.9% | 0 |
| cw.megas.Blade 0.8 | 6.0 | 8.5% | 0 |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 6.4 | 8.5% | 0 |
| sample.Walls 1.0 | 8.0 | 7.1% | 0 |
| cli.WasteOfAmmo 1.0 | 9.3 | 2.1% | 0 |
| rrh.Iwillfindyou 2.0 | 9.8 | 1.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 75.8 | 99.7 | 34 / 35 | 7555 |
| 2 | 1 | 75.5 | 98.7 | 32 / 35 | 7873 |
| 3 | 1 | 75.8 | 99.7 | 34 / 35 | 7809 |
| 4 | 1 | 76.4 | 100.0 | 35 / 35 | 8160 |
| 5 | 1 | 75.3 | 97.8 | 31 / 35 | 7743 |
| 6 | 1 | 75.7 | 99.0 | 33 / 35 | 7736 |
| 7 | 1 | 75.6 | 98.1 | 31 / 35 | 8350 |
| 8 | 1 | 76.0 | 99.4 | 34 / 35 | 7917 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| pe.SandboxLump 1.52 | 132 | 94% |
| cre.Karolos 0.32 | 93 | 99% |
| stelo.AreaTargetingBot 1.1 | 15 | 100% |
| stelo.RamTrackSurfer 1.2 | 14 | 100% |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 9 | 100% |
| sample.Walls 1.0 | 6 | 100% |
| cw.megas.Blade 0.8 | 4 | 100% |

Hadur died in 16 of 280 rounds, at a mean tick of 854. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pe.SandboxLump 1.52 | 9 | 56% | 139 |
| cre.Karolos 0.32 | 7 | 44% | 63 |
| stelo.RamTrackSurfer 1.2 | 0 | 0% | 31 |
| stelo.AreaTargetingBot 1.1 | 0 | 0% | 20 |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 0 | 0% | 11 |
| cw.megas.Blade 0.8 | 0 | 0% | 6 |
| sample.Walls 1.0 | 0 | 0% | 2 |

Posture (Hadur's M records, 264 rounds): 151171 melee ticks, 56457 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 68 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 68 ticks (254 rounds over 8); rounds whose longest gap at any count was over 8: 256; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 46025 sent, 39942 reached their opponent, 12560 virtual hits (31.4% of those reached).

## Melee bench: F24

hadur117.Hadur 3.27rsw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 481 over 8 battles (60.1 per battle, most in one battle 68). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.2 | 87.7 | 151 / 280 | 2.11 | 19.1% | 41973 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27rsw | 1.0 | 19.1% | 151 |
| rz.GlowBlowMelee 1.4 | 2.3 | 14.1% | 46 |
| davidalves.Phoenix 0.54 | 3.3 | 12.9% | 38 |
| florent.XSeries.X2 0.12 | 4.3 | 11.8% | 19 |
| pedersen.Ugluk 1.1.1 | 4.3 | 12.2% | 24 |
| oog.melee.Corsair 1.0 | 6.0 | 9.4% | 3 |
| stelo.SoJNanoMelee 1.1 | 7.3 | 6.1% | 0 |
| lunchie.Lunchbox 0.93 | 8.5 | 5.4% | 1 |
| as.FrankTheTank 1.3 | 8.5 | 4.9% | 0 |
| evd.X1 0.01 | 9.8 | 4.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.3 | 90.5 | 22 / 35 | 5342 |
| 2 | 1 | 70.2 | 90.2 | 21 / 35 | 5441 |
| 3 | 1 | 69.4 | 88.6 | 20 / 35 | 5176 |
| 4 | 1 | 68.3 | 85.7 | 18 / 35 | 5114 |
| 5 | 1 | 68.5 | 85.1 | 17 / 35 | 5311 |
| 6 | 1 | 71.0 | 92.1 | 22 / 35 | 5617 |
| 7 | 1 | 67.0 | 81.9 | 14 / 35 | 4958 |
| 8 | 1 | 68.5 | 87.6 | 17 / 35 | 5014 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rz.GlowBlowMelee 1.4 | 68 | 72% |
| davidalves.Phoenix 0.54 | 43 | 72% |
| pedersen.Ugluk 1.1.1 | 42 | 67% |
| florent.XSeries.X2 0.12 | 37 | 84% |
| oog.melee.Corsair 1.0 | 14 | 79% |
| stelo.SoJNanoMelee 1.1 | 1 | 100% |

Hadur died in 131 of 280 rounds, at a mean tick of 822. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| davidalves.Phoenix 0.54 | 35 | 27% | 67 |
| rz.GlowBlowMelee 1.4 | 33 | 25% | 77 |
| florent.XSeries.X2 0.12 | 24 | 18% | 59 |
| pedersen.Ugluk 1.1.1 | 23 | 18% | 40 |
| oog.melee.Corsair 1.0 | 9 | 7% | 25 |
| stelo.SoJNanoMelee 1.1 | 2 | 2% | 5 |
| evd.X1 0.01 | 2 | 2% | 2 |
| lunchie.Lunchbox 0.93 | 1 | 1% | 5 |
2 death(s) with no robot to name.

Posture (Hadur's M records, 265 rounds): 182079 melee ticks, 70113 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 579 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 207 ticks (263 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 57241 sent, 50863 reached their opponent, 9314 virtual hits (18.3% of those reached).

## Melee bench: F25

hadur117.Hadur 3.27rsw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 484 over 8 battles (60.5 per battle, most in one battle 71). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.4 | 90.0 | 206 / 280 | 1.90 | 20.3% | 41358 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27rsw | 1.0 | 20.3% | 206 |
| voidious.mini.BrokenSword 2.0.3 | 2.3 | 13.6% | 18 |
| voidious.micro.BlitzBat 1.05 | 3.0 | 12.4% | 8 |
| jdw.Hurricane 1.4 | 3.8 | 11.5% | 22 |
| ds.Oo 2.2 | 5.6 | 9.2% | 5 |
| gre.svman4.Morfeas 1.4.1 | 5.9 | 9.0% | 10 |
| adt.Ar2 1.1 | 7.1 | 7.4% | 5 |
| awesomeness.Elite 1.0 | 7.5 | 7.2% | 4 |
| gjr.Cephalosporin 0.1 | 8.9 | 5.4% | 1 |
| amk.ChumbaMini 0.2 | 10.0 | 4.0% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.2 | 93.3 | 26 / 35 | 5421 |
| 2 | 1 | 70.3 | 88.9 | 25 / 35 | 5130 |
| 3 | 1 | 69.6 | 88.6 | 25 / 35 | 4800 |
| 4 | 1 | 69.9 | 89.2 | 26 / 35 | 4943 |
| 5 | 1 | 69.5 | 87.3 | 25 / 35 | 4936 |
| 6 | 1 | 70.6 | 91.1 | 25 / 35 | 5136 |
| 7 | 1 | 71.9 | 94.0 | 29 / 35 | 5596 |
| 8 | 1 | 70.3 | 87.9 | 25 / 35 | 5396 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| voidious.mini.BrokenSword 2.0.3 | 71 | 93% |
| voidious.micro.BlitzBat 1.05 | 59 | 98% |
| jdw.Hurricane 1.4 | 59 | 83% |
| ds.Oo 2.2 | 12 | 100% |
| gre.svman4.Morfeas 1.4.1 | 11 | 82% |
| awesomeness.Elite 1.0 | 8 | 88% |
| gjr.Cephalosporin 0.1 | 3 | 100% |
| adt.Ar2 1.1 | 2 | 100% |

Hadur died in 74 of 280 rounds, at a mean tick of 593. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| jdw.Hurricane 1.4 | 19 | 26% | 64 |
| voidious.mini.BrokenSword 2.0.3 | 18 | 24% | 68 |
| awesomeness.Elite 1.0 | 9 | 12% | 20 |
| ds.Oo 2.2 | 8 | 11% | 27 |
| voidious.micro.BlitzBat 1.05 | 7 | 9% | 45 |
| gre.svman4.Morfeas 1.4.1 | 5 | 7% | 24 |
| amk.ChumbaMini 0.2 | 5 | 7% | 6 |
| adt.Ar2 1.1 | 2 | 3% | 14 |
| gjr.Cephalosporin 0.1 | 1 | 1% | 10 |

Posture (Hadur's M records, 270 rounds): 166655 melee ticks, 36210 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 30 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (270 rounds): longest scan gap while four or more were alive 30 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 268; robots dropped as dead without a death event: 0.

Targeting waves (270 rounds): 56708 sent, 50634 reached their opponent, 8606 virtual hits (17.0% of those reached).

## Melee bench: F26

hadur117.Hadur 3.27rsw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 501 over 8 battles (62.6 per battle, most in one battle 78). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.6 | 96.0 | 235 / 280 | 1.36 | 23.4% | 64551 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27rsw | 1.0 | 23.4% | 235 |
| ak.Fermat 2.0 | 2.1 | 14.4% | 24 |
| shu.nitro.LENIN .T34 | 3.4 | 12.0% | 11 |
| lrem.Spectre 0.4.4 | 3.5 | 12.3% | 9 |
| js.PinBall 1.6 | 5.1 | 10.4% | 0 |
| jaybot.adv.bots.JayBot 2.0 | 5.9 | 8.9% | 1 |
| gh.mini.GrubbmOne 1.0 | 7.4 | 7.0% | 0 |
| fullsail.LaxativeTeaTwo 1.0 | 7.6 | 6.7% | 1 |
| sample.SpinBot 1.0 | 9.0 | 4.0% | 0 |
| logiblocs.SittingDroid 1.0 | 10.0 | 1.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 75.1 | 97.8 | 31 / 35 | 8042 |
| 2 | 1 | 74.5 | 94.6 | 30 / 35 | 8005 |
| 3 | 1 | 75.5 | 98.1 | 32 / 35 | 8588 |
| 4 | 1 | 74.8 | 96.2 | 30 / 35 | 8174 |
| 5 | 1 | 73.8 | 94.6 | 27 / 35 | 7768 |
| 6 | 1 | 75.0 | 97.1 | 30 / 35 | 8328 |
| 7 | 1 | 74.6 | 94.9 | 28 / 35 | 8114 |
| 8 | 1 | 73.7 | 94.9 | 27 / 35 | 7532 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| ak.Fermat 2.0 | 101 | 90% |
| shu.nitro.LENIN .T34 | 68 | 93% |
| lrem.Spectre 0.4.4 | 53 | 96% |
| js.PinBall 1.6 | 20 | 100% |
| jaybot.adv.bots.JayBot 2.0 | 8 | 100% |
| fullsail.LaxativeTeaTwo 1.0 | 3 | 67% |

Hadur died in 47 of 280 rounds, at a mean tick of 933. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| ak.Fermat 2.0 | 23 | 49% | 104 |
| shu.nitro.LENIN .T34 | 9 | 19% | 71 |
| lrem.Spectre 0.4.4 | 7 | 15% | 51 |
| js.PinBall 1.6 | 3 | 6% | 27 |
| jaybot.adv.bots.JayBot 2.0 | 3 | 6% | 16 |
| fullsail.LaxativeTeaTwo 1.0 | 1 | 2% | 9 |
| gh.mini.GrubbmOne 1.0 | 0 | 0% | 2 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 265 rounds): 197686 melee ticks, 63278 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 39 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 39 ticks (250 rounds over 8); rounds whose longest gap at any count was over 8: 259; robots dropped as dead without a death event: 1.

Targeting waves (265 rounds): 61656 sent, 55648 reached their opponent, 13244 virtual hits (23.8% of those reached).

## Melee bench: F27

hadur117.Hadur 3.27rsw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 448 over 8 battles (56.0 per battle, most in one battle 69). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.4 | 83.8 | 198 / 280 | 2.45 | 19.8% | 48133 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27rsw | 1.1 | 19.8% | 198 |
| mk.Alpha 0.2.1 | 1.9 | 14.7% | 57 |
| EH.Eagle 1.0.6 | 3.1 | 11.1% | 6 |
| sheldor.melee.nano.TestMelee 0.1 | 5.6 | 8.9% | 1 |
| techdude.kombat.FlamingKombat 1.5 | 5.6 | 9.2% | 1 |
| wee.Gem 1.8.4 | 5.9 | 9.1% | 8 |
| joe.ADinosaur 1.0 | 6.5 | 8.3% | 3 |
| throxbot.ThroxBot 0.1 | 7.1 | 7.7% | 6 |
| caimano.Furia_Ceca 0.22 | 8.3 | 6.9% | 0 |
| cs.Grudge 1.0 | 9.9 | 4.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 62.3 | 60.3 | 14 / 35 | 5188 |
| 2 | 1 | 72.0 | 94.0 | 29 / 35 | 5977 |
| 3 | 1 | 67.2 | 72.4 | 20 / 35 | 6029 |
| 4 | 1 | 71.0 | 92.4 | 28 / 35 | 5728 |
| 5 | 1 | 72.6 | 94.6 | 30 / 35 | 6361 |
| 6 | 1 | 72.0 | 93.3 | 30 / 35 | 6376 |
| 7 | 1 | 65.9 | 67.6 | 18 / 35 | 6120 |
| 8 | 1 | 72.4 | 96.2 | 29 / 35 | 6354 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| mk.Alpha 0.2.1 | 129 | 94% |
| EH.Eagle 1.0.6 | 30 | 97% |
| throxbot.ThroxBot 0.1 | 19 | 79% |
| techdude.kombat.FlamingKombat 1.5 | 10 | 100% |
| caimano.Furia_Ceca 0.22 | 8 | 100% |
| wee.Gem 1.8.4 | 6 | 100% |
| joe.ADinosaur 1.0 | 4 | 100% |
| sheldor.melee.nano.TestMelee 0.1 | 4 | 100% |
| cs.Grudge 1.0 | 1 | 100% |

Hadur died in 82 of 280 rounds, at a mean tick of 478. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| mk.Alpha 0.2.1 | 23 | 28% | 105 |
| cs.Grudge 1.0 | 20 | 24% | 27 |
| EH.Eagle 1.0.6 | 10 | 12% | 43 |
| sheldor.melee.nano.TestMelee 0.1 | 7 | 9% | 23 |
| throxbot.ThroxBot 0.1 | 7 | 9% | 22 |
| joe.ADinosaur 1.0 | 6 | 7% | 9 |
| wee.Gem 1.8.4 | 5 | 6% | 15 |
| techdude.kombat.FlamingKombat 1.5 | 3 | 4% | 19 |
| caimano.Furia_Ceca 0.22 | 1 | 1% | 16 |

Posture (Hadur's M records, 265 rounds): 152807 melee ticks, 42093 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 42 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 42 ticks (263 rounds over 8); rounds whose longest gap at any count was over 8: 263; robots dropped as dead without a death event: 1.

Targeting waves (265 rounds): 50056 sent, 44057 reached their opponent, 10261 virtual hits (23.3% of those reached).

## Melee bench: F28

hadur117.Hadur 3.27rsw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 610 over 8 battles (76.3 per battle, most in one battle 99). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.1 | 93.8 | 220 / 280 | 1.55 | 20.9% | 42800 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27rsw | 1.0 | 20.9% | 220 |
| kid.test.NightFox .2 | 2.0 | 14.6% | 22 |
| uji.Antique 1.0 | 3.1 | 11.7% | 21 |
| qohnil.blot.BlotBot 3.61 | 4.1 | 10.5% | 7 |
| pfvicm.Sobieski 7.2.3b | 4.8 | 10.1% | 7 |
| ahr.ice.Ice 1.0.2 | 6.4 | 8.2% | 2 |
| amk.ChumbaWumba 0.3 | 6.8 | 7.6% | 1 |
| matt.advanced.Katana 1.0 | 8.3 | 6.4% | 0 |
| stelo.Lifestealer 1.0 | 9.1 | 5.3% | 0 |
| stelo.PianistNano 1.2 | 9.5 | 4.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.1 | 93.3 | 26 / 35 | 5468 |
| 2 | 1 | 70.4 | 92.4 | 26 / 35 | 5206 |
| 3 | 1 | 69.2 | 87.6 | 25 / 35 | 5150 |
| 4 | 1 | 72.1 | 97.1 | 30 / 35 | 5547 |
| 5 | 1 | 70.6 | 92.4 | 25 / 35 | 5366 |
| 6 | 1 | 72.1 | 95.6 | 30 / 35 | 5587 |
| 7 | 1 | 72.1 | 97.1 | 31 / 35 | 5449 |
| 8 | 1 | 71.2 | 95.2 | 27 / 35 | 5027 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kid.test.NightFox .2 | 126 | 92% |
| uji.Antique 1.0 | 57 | 88% |
| qohnil.blot.BlotBot 3.61 | 23 | 87% |
| ahr.ice.Ice 1.0.2 | 13 | 100% |
| pfvicm.Sobieski 7.2.3b | 11 | 91% |
| amk.ChumbaWumba 0.3 | 7 | 100% |
| matt.advanced.Katana 1.0 | 3 | 100% |
| stelo.PianistNano 1.2 | 1 | 100% |

Hadur died in 61 of 280 rounds, at a mean tick of 679. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kid.test.NightFox .2 | 17 | 28% | 82 |
| pfvicm.Sobieski 7.2.3b | 16 | 26% | 35 |
| uji.Antique 1.0 | 14 | 23% | 71 |
| qohnil.blot.BlotBot 3.61 | 5 | 8% | 41 |
| ahr.ice.Ice 1.0.2 | 3 | 5% | 19 |
| amk.ChumbaWumba 0.3 | 3 | 5% | 16 |
| matt.advanced.Katana 1.0 | 1 | 2% | 10 |
| stelo.Lifestealer 1.0 | 1 | 2% | 3 |
| stelo.PianistNano 1.2 | 1 | 2% | 1 |

Posture (Hadur's M records, 265 rounds): 168930 melee ticks, 51804 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 114 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 114 ticks (245 rounds over 8); rounds whose longest gap at any count was over 8: 251; robots dropped as dead without a death event: 7.

Targeting waves (265 rounds): 55387 sent, 49365 reached their opponent, 7748 virtual hits (15.7% of those reached).

## Melee bench: F29

hadur117.Hadur 3.27rsw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 410 over 8 battles (51.3 per battle, most in one battle 59). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.2 | 92.2 | 192 / 280 | 1.70 | 21.2% | 47022 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27rsw | 1.0 | 21.2% | 192 |
| zyx.mega.YersiniaPestis 3.1 | 2.3 | 15.0% | 45 |
| deewiant.Anomaly 0.2 | 2.8 | 14.8% | 31 |
| myl.micro.Troodon 1.10 | 4.1 | 12.2% | 4 |
| jok.PheonixM 0.1.2 | 4.9 | 10.4% | 4 |
| ph.melee.ArcherME 0.3 | 6.0 | 8.0% | 1 |
| fullsail.TimbotNoPrediction 1.0 | 7.5 | 5.6% | 0 |
| DBall.Anarchy 0.1 | 7.6 | 5.2% | 1 |
| ap.Frederick 1.1 | 9.4 | 4.0% | 1 |
| jangs.ns51 1.0 | 9.5 | 3.6% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.8 | 87.0 | 16 / 35 | 5455 |
| 2 | 1 | 71.9 | 93.3 | 24 / 35 | 5480 |
| 3 | 1 | 71.7 | 90.2 | 21 / 35 | 5755 |
| 4 | 1 | 72.9 | 93.0 | 26 / 35 | 6071 |
| 5 | 1 | 73.2 | 95.2 | 28 / 35 | 6056 |
| 6 | 1 | 72.6 | 93.3 | 26 / 35 | 6082 |
| 7 | 1 | 72.8 | 92.7 | 26 / 35 | 6376 |
| 8 | 1 | 72.4 | 92.7 | 25 / 35 | 5747 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| deewiant.Anomaly 0.2 | 98 | 89% |
| zyx.mega.YersiniaPestis 3.1 | 78 | 83% |
| jok.PheonixM 0.1.2 | 23 | 87% |
| myl.micro.Troodon 1.10 | 17 | 94% |
| ph.melee.ArcherME 0.3 | 2 | 100% |
| fullsail.TimbotNoPrediction 1.0 | 1 | 100% |

Hadur died in 88 of 280 rounds, at a mean tick of 963. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| zyx.mega.YersiniaPestis 3.1 | 33 | 38% | 105 |
| deewiant.Anomaly 0.2 | 28 | 32% | 109 |
| myl.micro.Troodon 1.10 | 13 | 15% | 25 |
| jok.PheonixM 0.1.2 | 9 | 10% | 27 |
| ph.melee.ArcherME 0.3 | 3 | 3% | 6 |
| fullsail.TimbotNoPrediction 1.0 | 1 | 1% | 3 |
| jangs.ns51 1.0 | 1 | 1% | 2 |
| DBall.Anarchy 0.1 | 0 | 0% | 2 |

Posture (Hadur's M records, 265 rounds): 218018 melee ticks, 99996 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 40 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 40 ticks (257 rounds over 8); rounds whose longest gap at any count was over 8: 260; robots dropped as dead without a death event: 1.

Targeting waves (265 rounds): 66792 sent, 60817 reached their opponent, 9715 virtual hits (16.0% of those reached).

## Melee bench: F30

hadur117.Hadur 3.27rsw against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 326 over 8 battles (40.8 per battle, most in one battle 50). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.9 | 84.0 | 134 / 280 | 2.28 | 20.6% | 44215 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27rsw | 1.0 | 20.6% | 134 |
| darkcanuck.B26354 1.06 | 2.3 | 15.6% | 64 |
| stelo.PastFuture 2.3.2 | 3.3 | 14.4% | 31 |
| oog.melee.Capulet 1.2 | 3.5 | 13.7% | 28 |
| intruder.PrairieWolf 2.61 | 5.1 | 9.9% | 12 |
| tripphippy.Alice 1.1 | 6.5 | 8.4% | 5 |
| fowl3628800.LightningBolt 2.6.0 | 7.1 | 6.8% | 7 |
| ntc.Opposite 1.5 | 7.3 | 7.7% | 0 |
| GarmBox.Anger 1.0 | 9.0 | 2.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.8 | 88.6 | 20 / 35 | 6062 |
| 2 | 1 | 68.9 | 85.0 | 18 / 35 | 5422 |
| 3 | 1 | 68.3 | 81.8 | 15 / 35 | 5516 |
| 4 | 1 | 69.6 | 84.6 | 17 / 35 | 5940 |
| 5 | 1 | 68.7 | 83.6 | 16 / 35 | 5366 |
| 6 | 1 | 68.9 | 85.0 | 17 / 35 | 5365 |
| 7 | 1 | 68.1 | 82.1 | 16 / 35 | 5258 |
| 8 | 1 | 67.5 | 81.1 | 15 / 35 | 5286 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| darkcanuck.B26354 1.06 | 72 | 63% |
| oog.melee.Capulet 1.2 | 44 | 80% |
| stelo.PastFuture 2.3.2 | 40 | 70% |
| intruder.PrairieWolf 2.61 | 17 | 88% |
| tripphippy.Alice 1.1 | 10 | 70% |
| fowl3628800.LightningBolt 2.6.0 | 5 | 80% |

Hadur died in 146 of 280 rounds, at a mean tick of 916. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| darkcanuck.B26354 1.06 | 47 | 32% | 90 |
| stelo.PastFuture 2.3.2 | 32 | 22% | 65 |
| oog.melee.Capulet 1.2 | 27 | 18% | 62 |
| tripphippy.Alice 1.1 | 18 | 12% | 19 |
| intruder.PrairieWolf 2.61 | 9 | 6% | 24 |
| fowl3628800.LightningBolt 2.6.0 | 9 | 6% | 14 |
| ntc.Opposite 1.5 | 3 | 2% | 4 |
| GarmBox.Anger 1.0 | 1 | 1% | 1 |

Posture (Hadur's M records, 266 rounds): 207032 melee ticks, 64925 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 68 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 68 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 57692 sent, 52220 reached their opponent, 9699 virtual hits (18.6% of those reached).

## Melee bench: F31

hadur117.Hadur 3.27rsw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 635 over 8 battles (79.4 per battle, most in one battle 90). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.3 | 82.3 | 127 / 280 | 2.59 | 17.7% | 37460 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27rsw | 1.4 | 17.7% | 127 |
| abc.Shadow 3.84i | 1.6 | 17.2% | 98 |
| gh.mini.Griezel 0.2 | 3.0 | 12.7% | 34 |
| d414.nano.Quantum 1.0.0 | 4.1 | 11.6% | 8 |
| spinnercat.micro.Tyger 0.1 | 4.9 | 10.4% | 7 |
| gh.nano.Grofvuil 0.2 | 6.3 | 8.2% | 3 |
| timmit.nano.TimDog 0.33 | 7.0 | 6.8% | 2 |
| fm.mammillarias 1.3 | 8.5 | 5.2% | 0 |
| Gecko.ultimateGeckoBot 1.0 | 8.9 | 5.3% | 1 |
| tlp.ThreeLeggedPig 1 | 9.4 | 4.9% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.6 | 84.4 | 20 / 35 | 5022 |
| 2 | 2 | 68.1 | 84.1 | 16 / 35 | 4998 |
| 3 | 1 | 66.9 | 80.3 | 18 / 35 | 4730 |
| 4 | 1 | 67.7 | 81.6 | 18 / 35 | 4764 |
| 5 | 1 | 66.4 | 80.6 | 12 / 35 | 4552 |
| 6 | 2 | 67.5 | 86.3 | 14 / 35 | 4339 |
| 7 | 1 | 67.9 | 84.1 | 20 / 35 | 4517 |
| 8 | 2 | 65.0 | 76.8 | 9 / 35 | 4538 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| abc.Shadow 3.84i | 83 | 71% |
| gh.mini.Griezel 0.2 | 47 | 79% |
| d414.nano.Quantum 1.0.0 | 18 | 94% |
| spinnercat.micro.Tyger 0.1 | 9 | 78% |
| gh.nano.Grofvuil 0.2 | 5 | 60% |
| timmit.nano.TimDog 0.33 | 3 | 100% |
| tlp.ThreeLeggedPig 1 | 1 | 100% |

Hadur died in 153 of 280 rounds, at a mean tick of 772. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| abc.Shadow 3.84i | 67 | 44% | 124 |
| gh.mini.Griezel 0.2 | 34 | 22% | 75 |
| spinnercat.micro.Tyger 0.1 | 14 | 9% | 24 |
| d414.nano.Quantum 1.0.0 | 12 | 8% | 20 |
| timmit.nano.TimDog 0.33 | 11 | 7% | 12 |
| gh.nano.Grofvuil 0.2 | 9 | 6% | 16 |
| Gecko.ultimateGeckoBot 1.0 | 3 | 2% | 4 |
| fm.mammillarias 1.3 | 3 | 2% | 3 |
| tlp.ThreeLeggedPig 1 | 0 | 0% | 1 |

Posture (Hadur's M records, 267 rounds): 194092 melee ticks, 51669 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 47 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 47 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 60802 sent, 54709 reached their opponent, 9135 virtual hits (16.7% of those reached).

## Melee bench: F32

hadur117.Hadur 3.27rsw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 530 over 8 battles (66.3 per battle, most in one battle 85). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.6 | 92.5 | 212 / 280 | 1.67 | 20.6% | 45338 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27rsw | 1.0 | 20.6% | 212 |
| kawigi.sbf.FloodHT 0.9.2 | 2.1 | 13.6% | 23 |
| apc.botM 3.0 | 3.0 | 11.9% | 23 |
| lxx.ConceptA 0.8 | 4.5 | 10.1% | 4 |
| vjik.UnViolation 1.1 | 5.3 | 9.6% | 8 |
| bayen.UbaMicro 1.4 | 6.1 | 8.6% | 2 |
| panzer.Panzer 0.2 | 6.1 | 8.3% | 2 |
| yk.JahMicro 1.0 | 8.3 | 6.5% | 5 |
| conscience.Electron 1.3g | 8.6 | 6.3% | 1 |
| donjezza.Jezza 1.0 | 10.0 | 4.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.1 | 91.7 | 22 / 35 | 5635 |
| 2 | 1 | 70.5 | 94.0 | 29 / 35 | 5404 |
| 3 | 1 | 71.8 | 94.6 | 28 / 35 | 6289 |
| 4 | 1 | 69.5 | 89.5 | 26 / 35 | 5043 |
| 5 | 1 | 71.5 | 93.0 | 29 / 35 | 6089 |
| 6 | 1 | 69.8 | 90.5 | 25 / 35 | 5440 |
| 7 | 1 | 70.8 | 94.3 | 27 / 35 | 5678 |
| 8 | 1 | 70.6 | 92.7 | 26 / 35 | 5760 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kawigi.sbf.FloodHT 0.9.2 | 123 | 87% |
| apc.botM 3.0 | 48 | 85% |
| lxx.ConceptA 0.8 | 26 | 92% |
| bayen.UbaMicro 1.4 | 13 | 92% |
| vjik.UnViolation 1.1 | 12 | 75% |
| panzer.Panzer 0.2 | 9 | 89% |
| yk.JahMicro 1.0 | 8 | 88% |
| donjezza.Jezza 1.0 | 3 | 100% |
| conscience.Electron 1.3g | 1 | 100% |

Hadur died in 68 of 280 rounds, at a mean tick of 726. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kawigi.sbf.FloodHT 0.9.2 | 22 | 32% | 119 |
| apc.botM 3.0 | 15 | 22% | 56 |
| lxx.ConceptA 0.8 | 10 | 15% | 29 |
| bayen.UbaMicro 1.4 | 8 | 12% | 19 |
| vjik.UnViolation 1.1 | 5 | 7% | 30 |
| yk.JahMicro 1.0 | 4 | 6% | 9 |
| panzer.Panzer 0.2 | 2 | 3% | 9 |
| conscience.Electron 1.3g | 2 | 3% | 4 |
| donjezza.Jezza 1.0 | 0 | 0% | 4 |

Posture (Hadur's M records, 264 rounds): 159914 melee ticks, 70788 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 52 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 52 ticks (257 rounds over 8); rounds whose longest gap at any count was over 8: 257; robots dropped as dead without a death event: 1.

Targeting waves (264 rounds): 52362 sent, 46285 reached their opponent, 8867 virtual hits (19.2% of those reached).

## Melee bench: F33

hadur117.Hadur 3.27rsw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 586 over 8 battles (73.3 per battle, most in one battle 81). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.5 | 91.0 | 180 / 280 | 1.81 | 20.8% | 48026 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27rsw | 1.0 | 20.8% | 180 |
| maribo.Quester 0.3 | 2.0 | 15.3% | 42 |
| sheldor.melee.nano.NaturalScience 1.2.1 | 3.1 | 13.1% | 19 |
| labg.Cataclysm 2.05 | 4.5 | 10.8% | 19 |
| gre.svman4.Leonidas 1.3.2 | 4.8 | 10.4% | 11 |
| baal.nano.N 1.42 | 6.1 | 8.5% | 1 |
| kinsen.melee.Angsaichmophobia 1.8c | 6.5 | 8.4% | 8 |
| zyx.micro.Ant 1.1 | 8.3 | 5.2% | 0 |
| sanja.First 0.1 | 8.8 | 4.8% | 0 |
| com.blogspot.malinkody.DestrobotMalin 1.0 | 10.0 | 2.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.7 | 89.2 | 22 / 35 | 5535 |
| 2 | 1 | 72.3 | 91.7 | 25 / 35 | 6362 |
| 3 | 1 | 72.2 | 91.7 | 24 / 35 | 6293 |
| 4 | 1 | 71.9 | 92.4 | 24 / 35 | 5956 |
| 5 | 1 | 70.2 | 89.8 | 20 / 35 | 5402 |
| 6 | 1 | 71.9 | 91.7 | 23 / 35 | 6109 |
| 7 | 1 | 71.0 | 90.2 | 19 / 35 | 6065 |
| 8 | 1 | 71.7 | 91.1 | 23 / 35 | 6304 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| maribo.Quester 0.3 | 76 | 79% |
| sheldor.melee.nano.NaturalScience 1.2.1 | 66 | 86% |
| gre.svman4.Leonidas 1.3.2 | 36 | 94% |
| labg.Cataclysm 2.05 | 21 | 81% |
| kinsen.melee.Angsaichmophobia 1.8c | 6 | 100% |
| baal.nano.N 1.42 | 5 | 80% |
| zyx.micro.Ant 1.1 | 2 | 100% |

Hadur died in 101 of 280 rounds, at a mean tick of 970. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| maribo.Quester 0.3 | 35 | 35% | 95 |
| sheldor.melee.nano.NaturalScience 1.2.1 | 24 | 24% | 76 |
| gre.svman4.Leonidas 1.3.2 | 17 | 17% | 39 |
| labg.Cataclysm 2.05 | 14 | 14% | 44 |
| kinsen.melee.Angsaichmophobia 1.8c | 5 | 5% | 9 |
| baal.nano.N 1.42 | 3 | 3% | 11 |
| zyx.micro.Ant 1.1 | 3 | 3% | 6 |

Posture (Hadur's M records, 265 rounds): 223071 melee ticks, 75353 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 62 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 62 ticks (263 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 1.

Targeting waves (265 rounds): 68412 sent, 62243 reached their opponent, 9588 virtual hits (15.4% of those reached).

## Melee bench: F34

hadur117.Hadur 3.27rsw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 471 over 8 battles (58.9 per battle, most in one battle 73). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.2 | 92.1 | 181 / 280 | 1.71 | 20.9% | 51834 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27rsw | 1.0 | 20.9% | 181 |
| kid.Gladiator .7.2 | 2.1 | 16.3% | 50 |
| stelo.Spread 0.9 | 2.9 | 15.1% | 39 |
| jcs.Seth 1.8 | 4.3 | 11.1% | 10 |
| tcf.Reach 3 | 4.9 | 10.2% | 4 |
| cli.Dancer 1.1 | 5.9 | 9.1% | 0 |
| ratosh.Wesco 1.4 | 7.0 | 7.0% | 0 |
| amk.Punbot.Punbot 0.01 | 8.0 | 4.7% | 0 |
| sample.VelociRobot 1.0 | 9.0 | 3.2% | 0 |
| sample.RamFire 1.0 | 10.0 | 2.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.2 | 94.0 | 24 / 35 | 6353 |
| 2 | 1 | 72.1 | 89.8 | 25 / 35 | 6466 |
| 3 | 1 | 71.5 | 90.5 | 21 / 35 | 6428 |
| 4 | 1 | 71.9 | 91.4 | 21 / 35 | 6328 |
| 5 | 1 | 72.2 | 93.0 | 20 / 35 | 6475 |
| 6 | 1 | 72.0 | 91.7 | 22 / 35 | 6379 |
| 7 | 1 | 71.9 | 91.7 | 22 / 35 | 6538 |
| 8 | 1 | 73.7 | 94.9 | 26 / 35 | 6867 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kid.Gladiator .7.2 | 100 | 78% |
| stelo.Spread 0.9 | 75 | 73% |
| jcs.Seth 1.8 | 32 | 84% |
| tcf.Reach 3 | 11 | 91% |
| ratosh.Wesco 1.4 | 4 | 100% |
| cli.Dancer 1.1 | 4 | 100% |
| sample.VelociRobot 1.0 | 1 | 100% |
| amk.Punbot.Punbot 0.01 | 1 | 100% |

Hadur died in 103 of 280 rounds, at a mean tick of 1007. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kid.Gladiator .7.2 | 40 | 39% | 102 |
| stelo.Spread 0.9 | 34 | 33% | 84 |
| jcs.Seth 1.8 | 10 | 10% | 43 |
| tcf.Reach 3 | 9 | 9% | 28 |
| cli.Dancer 1.1 | 4 | 4% | 16 |
| ratosh.Wesco 1.4 | 1 | 1% | 4 |
| amk.Punbot.Punbot 0.01 | 1 | 1% | 3 |
4 death(s) with no robot to name.

Posture (Hadur's M records, 266 rounds): 212025 melee ticks, 114065 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 32 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 32 ticks (255 rounds over 8); rounds whose longest gap at any count was over 8: 260; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 63551 sent, 57483 reached their opponent, 10032 virtual hits (17.5% of those reached).

## Melee bench: F35

hadur117.Hadur 3.27rsw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 422 over 8 battles (52.8 per battle, most in one battle 58). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.1 | 84.5 | 101 / 280 | 2.39 | 17.4% | 36405 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| cz.libors.Ogi v1 | 1.3 | 18.4% | 147 |
| hadur117.Hadur 3.27rsw | 1.8 | 17.4% | 101 |
| gh.mini.Gruwel 0.9 | 3.3 | 12.5% | 17 |
| dmh.robocode.robot.BlackDeath 9.2 | 4.1 | 11.5% | 9 |
| rz.HawkOnFire 0.1 | 4.6 | 11.5% | 4 |
| wit.Chuliath 1.0 | 6.4 | 6.9% | 2 |
| myl.nano.KomoriNinja 1.1 | 6.9 | 6.3% | 0 |
| amk.ShizzleStiX.ShizzleStiX 0.6 | 8.4 | 5.6% | 0 |
| dans.Cinnamon 1.2 | 9.0 | 5.0% | 0 |
| stelo.MyAgileRobot 0.2 | 9.4 | 4.8% | 2 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 66.5 | 82.9 | 10 / 35 | 4365 |
| 2 | 2 | 65.2 | 79.0 | 11 / 35 | 4242 |
| 3 | 2 | 67.8 | 88.3 | 14 / 35 | 4470 |
| 4 | 2 | 66.9 | 83.8 | 12 / 35 | 4505 |
| 5 | 2 | 66.2 | 81.9 | 11 / 35 | 4496 |
| 6 | 2 | 67.6 | 86.0 | 12 / 35 | 4742 |
| 7 | 1 | 67.9 | 87.3 | 15 / 35 | 4641 |
| 8 | 1 | 68.8 | 87.0 | 16 / 35 | 4944 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| cz.libors.Ogi v1 | 117 | 44% |
| gh.mini.Gruwel 0.9 | 30 | 77% |
| dmh.robocode.robot.BlackDeath 9.2 | 15 | 87% |
| rz.HawkOnFire 0.1 | 12 | 92% |
| amk.ShizzleStiX.ShizzleStiX 0.6 | 1 | 100% |
| wit.Chuliath 1.0 | 1 | 100% |

Hadur died in 182 of 280 rounds, at a mean tick of 968. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| cz.libors.Ogi v1 | 93 | 51% | 146 |
| gh.mini.Gruwel 0.9 | 35 | 19% | 54 |
| dmh.robocode.robot.BlackDeath 9.2 | 26 | 14% | 40 |
| rz.HawkOnFire 0.1 | 13 | 7% | 20 |
| amk.ShizzleStiX.ShizzleStiX 0.6 | 8 | 4% | 10 |
| wit.Chuliath 1.0 | 5 | 3% | 7 |
| dans.Cinnamon 1.2 | 0 | 0% | 1 |
2 death(s) with no robot to name.

Posture (Hadur's M records, 268 rounds): 188548 melee ticks, 110888 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 39 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (268 rounds): longest scan gap while four or more were alive 39 ticks (258 rounds over 8); rounds whose longest gap at any count was over 8: 261; robots dropped as dead without a death event: 0.

Targeting waves (268 rounds): 56907 sent, 50625 reached their opponent, 7766 virtual hits (15.3% of those reached).

## Melee bench: F36

hadur117.Hadur 3.27rsw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 530 over 8 battles (66.3 per battle, most in one battle 85). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.0 | 96.4 | 243 / 280 | 1.33 | 23.2% | 56600 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27rsw | 1.0 | 23.2% | 243 |
| alpha.RainingFire 1.0 | 2.9 | 12.0% | 11 |
| bzdp.Pansy 2.1 | 3.1 | 12.0% | 7 |
| bvh.micro.Freya 0.3 | 4.5 | 10.8% | 4 |
| mz.Cork 0.1 | 4.5 | 10.8% | 11 |
| m3thos.Eva02 0.7.1 | 5.8 | 9.8% | 3 |
| bvh.mini.Fenrir 0.39 | 6.3 | 9.4% | 0 |
| dl.BetterWalls 1.0 | 8.0 | 4.7% | 0 |
| sample.MyFirstRobot 1.0 | 9.4 | 3.6% | 1 |
| squidM.TentalceMeleeNano 1.1 | 9.6 | 3.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.9 | 94.6 | 27 / 35 | 6645 |
| 2 | 1 | 74.3 | 98.1 | 33 / 35 | 7052 |
| 3 | 1 | 74.6 | 97.5 | 32 / 35 | 7102 |
| 4 | 1 | 73.1 | 92.7 | 28 / 35 | 6861 |
| 5 | 1 | 74.9 | 99.4 | 33 / 35 | 7374 |
| 6 | 1 | 74.2 | 96.2 | 31 / 35 | 7026 |
| 7 | 1 | 73.5 | 95.9 | 28 / 35 | 6878 |
| 8 | 1 | 74.8 | 96.8 | 31 / 35 | 7662 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| bzdp.Pansy 2.1 | 62 | 97% |
| alpha.RainingFire 1.0 | 51 | 92% |
| mz.Cork 0.1 | 50 | 92% |
| bvh.micro.Freya 0.3 | 49 | 96% |
| bvh.mini.Fenrir 0.39 | 23 | 100% |
| m3thos.Eva02 0.7.1 | 21 | 95% |

Hadur died in 37 of 280 rounds, at a mean tick of 871. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| alpha.RainingFire 1.0 | 9 | 24% | 48 |
| mz.Cork 0.1 | 8 | 22% | 50 |
| bvh.micro.Freya 0.3 | 7 | 19% | 49 |
| bzdp.Pansy 2.1 | 5 | 14% | 58 |
| m3thos.Eva02 0.7.1 | 5 | 14% | 39 |
| bvh.mini.Fenrir 0.39 | 2 | 5% | 21 |
| sample.MyFirstRobot 1.0 | 1 | 3% | 5 |
| dl.BetterWalls 1.0 | 0 | 0% | 5 |
| squidM.TentalceMeleeNano 1.1 | 0 | 0% | 2 |

Posture (Hadur's M records, 264 rounds): 186935 melee ticks, 62977 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 479 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 89 ticks (259 rounds over 8); rounds whose longest gap at any count was over 8: 262; robots dropped as dead without a death event: 1.

Targeting waves (264 rounds): 61487 sent, 55543 reached their opponent, 12043 virtual hits (21.7% of those reached).

## Melee bench: F37

hadur117.Hadur 3.27rsw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 657 over 8 battles (82.1 per battle, most in one battle 93). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.2 | 91.8 | 227 / 280 | 1.74 | 20.7% | 51418 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27rsw | 1.0 | 20.7% | 227 |
| com.syncleus.robocode.Dreadnaught 0.1 | 2.9 | 10.4% | 8 |
| germ.TheMind .2 | 3.3 | 10.5% | 9 |
| EBBU.Sim2 1.02 | 4.3 | 9.8% | 2 |
| stelo.UntouchableNano 1.3 | 5.1 | 9.1% | 17 |
| agrach.Dalek 1.0 | 5.8 | 8.9% | 6 |
| mn.nano.perceptual.Impact 1.3.0 | 7.1 | 8.2% | 2 |
| lmk.ACPFinal 0.1 | 7.4 | 8.0% | 4 |
| mb.Beast 0.1 | 8.6 | 7.4% | 2 |
| skm.Ryubot 1.0 | 9.6 | 6.9% | 3 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.7 | 92.1 | 30 / 35 | 6617 |
| 2 | 1 | 68.3 | 86.0 | 23 / 35 | 6186 |
| 3 | 1 | 71.0 | 95.2 | 28 / 35 | 6845 |
| 4 | 1 | 71.2 | 96.2 | 31 / 35 | 6317 |
| 5 | 1 | 70.6 | 92.1 | 31 / 35 | 6294 |
| 6 | 1 | 70.2 | 91.7 | 27 / 35 | 6545 |
| 7 | 1 | 70.4 | 89.8 | 29 / 35 | 6588 |
| 8 | 1 | 69.5 | 91.4 | 28 / 35 | 6026 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| stelo.UntouchableNano 1.3 | 50 | 82% |
| germ.TheMind .2 | 40 | 95% |
| com.syncleus.robocode.Dreadnaught 0.1 | 33 | 88% |
| agrach.Dalek 1.0 | 31 | 97% |
| lmk.ACPFinal 0.1 | 27 | 100% |
| EBBU.Sim2 1.02 | 26 | 96% |
| mb.Beast 0.1 | 18 | 94% |
| skm.Ryubot 1.0 | 18 | 100% |
| mn.nano.perceptual.Impact 1.3.0 | 2 | 100% |

Hadur died in 56 of 280 rounds, at a mean tick of 464. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| stelo.UntouchableNano 1.3 | 14 | 25% | 49 |
| com.syncleus.robocode.Dreadnaught 0.1 | 8 | 14% | 47 |
| mn.nano.perceptual.Impact 1.3.0 | 8 | 14% | 21 |
| agrach.Dalek 1.0 | 5 | 9% | 44 |
| lmk.ACPFinal 0.1 | 5 | 9% | 35 |
| EBBU.Sim2 1.02 | 5 | 9% | 24 |
| germ.TheMind .2 | 5 | 9% | 24 |
| mb.Beast 0.1 | 5 | 9% | 22 |
| skm.Ryubot 1.0 | 1 | 2% | 4 |

Posture (Hadur's M records, 264 rounds): 123829 melee ticks, 30146 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 33 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 33 ticks (221 rounds over 8); rounds whose longest gap at any count was over 8: 233; robots dropped as dead without a death event: 3.

Targeting waves (264 rounds): 40479 sent, 34673 reached their opponent, 10130 virtual hits (29.2% of those reached).

## Melee bench: F38

hadur117.Hadur 3.27rsw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 480 over 8 battles (60.0 per battle, most in one battle 66). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.4 | 92.2 | 203 / 280 | 1.70 | 20.8% | 48098 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27rsw | 1.0 | 20.8% | 203 |
| justin.Mallais 14.0 | 2.1 | 15.0% | 35 |
| bvh.mini.Freya 0.55 | 3.0 | 13.0% | 13 |
| bts.mega.Gnarly 1.4 | 4.4 | 10.6% | 17 |
| cs.Wren 1.0 | 5.0 | 10.0% | 3 |
| kdf.KoulDestroyer 1.0 | 5.5 | 9.4% | 6 |
| davidalves.net.DuelistNanoMelee 1.01 | 7.3 | 7.3% | 1 |
| kawigi.spare.SpareParts 0.7.6nosnd | 7.9 | 6.4% | 2 |
| matt.UnderDark3 2.4.34 | 9.0 | 4.3% | 1 |
| bzdp.BoxCar 2.0 | 9.9 | 3.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.1 | 89.8 | 25 / 35 | 5452 |
| 2 | 1 | 71.1 | 90.8 | 23 / 35 | 6241 |
| 3 | 1 | 72.1 | 93.0 | 28 / 35 | 6140 |
| 4 | 1 | 72.1 | 93.7 | 29 / 35 | 5959 |
| 5 | 1 | 72.2 | 95.2 | 26 / 35 | 6252 |
| 6 | 1 | 70.9 | 90.5 | 22 / 35 | 6024 |
| 7 | 1 | 71.1 | 90.8 | 24 / 35 | 6130 |
| 8 | 1 | 71.8 | 94.0 | 26 / 35 | 5900 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| justin.Mallais 14.0 | 121 | 86% |
| bvh.mini.Freya 0.55 | 46 | 89% |
| bts.mega.Gnarly 1.4 | 37 | 81% |
| cs.Wren 1.0 | 12 | 83% |
| kdf.KoulDestroyer 1.0 | 11 | 82% |
| kawigi.spare.SpareParts 0.7.6nosnd | 5 | 100% |
| matt.UnderDark3 2.4.34 | 3 | 100% |
| davidalves.net.DuelistNanoMelee 1.01 | 1 | 100% |

Hadur died in 80 of 280 rounds, at a mean tick of 774. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| justin.Mallais 14.0 | 34 | 43% | 129 |
| bts.mega.Gnarly 1.4 | 13 | 16% | 47 |
| bvh.mini.Freya 0.55 | 13 | 16% | 38 |
| kdf.KoulDestroyer 1.0 | 10 | 13% | 17 |
| cs.Wren 1.0 | 4 | 5% | 25 |
| kawigi.spare.SpareParts 0.7.6nosnd | 2 | 3% | 13 |
| davidalves.net.DuelistNanoMelee 1.01 | 2 | 3% | 7 |
| matt.UnderDark3 2.4.34 | 1 | 1% | 4 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 266 rounds): 180148 melee ticks, 64947 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 55 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 55 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 55713 sent, 49339 reached their opponent, 10414 virtual hits (21.1% of those reached).

## Melee bench: F39

hadur117.Hadur 3.27rsw against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 418 over 8 battles (52.3 per battle, most in one battle 75). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.0 | 95.6 | 233 / 280 | 1.35 | 24.6% | 54019 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27rsw | 1.0 | 24.6% | 233 |
| bvh.fry.Freya 0.82 | 2.0 | 15.6% | 9 |
| az.Ololobot 0.2.4 | 3.0 | 14.1% | 36 |
| winamp32.micro.MicroMacro 1.0 | 4.3 | 9.7% | 0 |
| gimp.GimpBot 0.1 | 4.9 | 8.9% | 1 |
| apollokidd.ApolloKidd 0.9 | 5.9 | 8.2% | 1 |
| stelo.SoRobotNanoMelee 1.2 | 7.3 | 7.0% | 0 |
| whitesquare.robots.SkynetAdvanced 1.1 | 8.1 | 6.2% | 0 |
| dcs.Eater_of_Worlds 1.1.3-A | 8.6 | 5.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.2 | 97.5 | 29 / 35 | 7353 |
| 2 | 1 | 71.0 | 92.5 | 24 / 35 | 5967 |
| 3 | 1 | 72.9 | 95.4 | 30 / 35 | 6659 |
| 4 | 1 | 72.4 | 93.9 | 27 / 35 | 6572 |
| 5 | 1 | 72.7 | 93.6 | 31 / 35 | 6765 |
| 6 | 1 | 74.1 | 98.6 | 32 / 35 | 7027 |
| 7 | 1 | 73.5 | 96.1 | 30 / 35 | 7033 |
| 8 | 1 | 73.2 | 97.1 | 30 / 35 | 6643 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| bvh.fry.Freya 0.82 | 128 | 96% |
| az.Ololobot 0.2.4 | 103 | 83% |
| winamp32.micro.MicroMacro 1.0 | 11 | 100% |
| gimp.GimpBot 0.1 | 9 | 89% |
| stelo.SoRobotNanoMelee 1.2 | 3 | 100% |
| apollokidd.ApolloKidd 0.9 | 3 | 67% |
| whitesquare.robots.SkynetAdvanced 1.1 | 1 | 100% |

Hadur died in 47 of 280 rounds, at a mean tick of 961. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| az.Ololobot 0.2.4 | 23 | 49% | 117 |
| bvh.fry.Freya 0.82 | 14 | 30% | 98 |
| gimp.GimpBot 0.1 | 4 | 9% | 24 |
| apollokidd.ApolloKidd 0.9 | 2 | 4% | 7 |
| whitesquare.robots.SkynetAdvanced 1.1 | 2 | 4% | 5 |
| winamp32.micro.MicroMacro 1.0 | 1 | 2% | 21 |
| stelo.SoRobotNanoMelee 1.2 | 1 | 2% | 5 |
| dcs.Eater_of_Worlds 1.1.3-A | 0 | 0% | 2 |

Posture (Hadur's M records, 264 rounds): 193542 melee ticks, 99264 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 38 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 38 ticks (254 rounds over 8); rounds whose longest gap at any count was over 8: 260; robots dropped as dead without a death event: 1.

Targeting waves (264 rounds): 55917 sent, 50569 reached their opponent, 9920 virtual hits (19.6% of those reached).

## Melee bench: F40

hadur117.Hadur 3.27rsw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 539 over 8 battles (67.4 per battle, most in one battle 78). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.3 | 91.9 | 205 / 280 | 1.73 | 21.5% | 50790 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27rsw | 1.0 | 21.5% | 205 |
| kawigi.mini.Coriantumr 1.1 | 2.0 | 14.5% | 27 |
| kano.gamma.KanoGamma 1.8 | 3.3 | 12.5% | 19 |
| mz.AntiGrav 1.0 | 4.3 | 11.1% | 7 |
| Polkwane.SmashMelee 1.0 | 4.5 | 10.8% | 16 |
| stelo.Randomness 1.0 | 6.5 | 8.9% | 4 |
| alpha.BlackIce 1.0 | 6.5 | 8.8% | 2 |
| amk.superstrike.SuperStrike 0.3 | 8.0 | 6.0% | 1 |
| testantiswapgun.AntiSwap 1.0 | 9.1 | 3.6% | 0 |
| sample.Corners 1.0 | 9.9 | 2.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.5 | 93.3 | 26 / 35 | 6205 |
| 2 | 1 | 72.8 | 93.7 | 25 / 35 | 6383 |
| 3 | 1 | 71.0 | 87.6 | 23 / 35 | 6056 |
| 4 | 1 | 72.9 | 93.7 | 26 / 35 | 6456 |
| 5 | 1 | 72.8 | 93.7 | 27 / 35 | 6360 |
| 6 | 1 | 74.2 | 96.2 | 30 / 35 | 7304 |
| 7 | 1 | 70.9 | 87.0 | 25 / 35 | 6079 |
| 8 | 1 | 71.3 | 90.5 | 23 / 35 | 5947 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kawigi.mini.Coriantumr 1.1 | 90 | 90% |
| kano.gamma.KanoGamma 1.8 | 50 | 90% |
| mz.AntiGrav 1.0 | 37 | 97% |
| Polkwane.SmashMelee 1.0 | 24 | 88% |
| stelo.Randomness 1.0 | 15 | 87% |
| alpha.BlackIce 1.0 | 7 | 100% |
| amk.superstrike.SuperStrike 0.3 | 3 | 67% |

Hadur died in 76 of 280 rounds, at a mean tick of 802. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kawigi.mini.Coriantumr 1.1 | 24 | 32% | 83 |
| kano.gamma.KanoGamma 1.8 | 17 | 22% | 78 |
| Polkwane.SmashMelee 1.0 | 13 | 17% | 35 |
| mz.AntiGrav 1.0 | 7 | 9% | 34 |
| stelo.Randomness 1.0 | 7 | 9% | 25 |
| amk.superstrike.SuperStrike 0.3 | 5 | 7% | 8 |
| alpha.BlackIce 1.0 | 1 | 1% | 12 |
| sample.Corners 1.0 | 1 | 1% | 1 |
| testantiswapgun.AntiSwap 1.0 | 0 | 0% | 3 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 266 rounds): 193175 melee ticks, 56582 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 94 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 94 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 60581 sent, 54313 reached their opponent, 11156 virtual hits (20.5% of those reached).

## Melee bench: F41

hadur117.Hadur 3.27rsw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 380 over 8 battles (47.5 per battle, most in one battle 54). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.8 | 90.4 | 177 / 280 | 1.86 | 20.1% | 44599 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27rsw | 1.0 | 20.1% | 177 |
| eem.EvBotNG v12.8 | 2.0 | 15.9% | 72 |
| ary.Swarm 1.1 | 3.4 | 12.7% | 5 |
| lessonz.robocode.Oz 0.5.0 | 3.9 | 12.2% | 18 |
| simonton.nano.MeleeSeed 1.8 | 4.8 | 11.1% | 9 |
| shrub.Silver v048 | 6.1 | 8.5% | 0 |
| zyx.nano.Ant 1.1 | 6.9 | 7.3% | 0 |
| stelo.Mirror 1.1 | 8.3 | 5.4% | 0 |
| jsal.Jsalbot 1.0 | 8.8 | 4.9% | 0 |
| acogdev.alpha 0.2 | 10.0 | 2.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.4 | 87.6 | 20 / 35 | 5745 |
| 2 | 1 | 70.4 | 90.8 | 22 / 35 | 5328 |
| 3 | 1 | 71.0 | 91.4 | 20 / 35 | 5707 |
| 4 | 1 | 70.3 | 87.9 | 24 / 35 | 5496 |
| 5 | 1 | 70.7 | 89.8 | 21 / 35 | 5553 |
| 6 | 1 | 72.3 | 93.7 | 26 / 35 | 6057 |
| 7 | 1 | 71.0 | 90.8 | 22 / 35 | 5523 |
| 8 | 1 | 70.6 | 91.1 | 22 / 35 | 5190 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.EvBotNG v12.8 | 128 | 77% |
| lessonz.robocode.Oz 0.5.0 | 33 | 85% |
| ary.Swarm 1.1 | 26 | 96% |
| simonton.nano.MeleeSeed 1.8 | 23 | 91% |
| shrub.Silver v048 | 2 | 100% |
| stelo.Mirror 1.1 | 2 | 100% |
| jsal.Jsalbot 1.0 | 1 | 100% |

Hadur died in 104 of 280 rounds, at a mean tick of 906. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.EvBotNG v12.8 | 53 | 51% | 145 |
| lessonz.robocode.Oz 0.5.0 | 20 | 19% | 44 |
| ary.Swarm 1.1 | 13 | 13% | 36 |
| simonton.nano.MeleeSeed 1.8 | 11 | 11% | 31 |
| zyx.nano.Ant 1.1 | 4 | 4% | 4 |
| shrub.Silver v048 | 2 | 2% | 8 |
| stelo.Mirror 1.1 | 0 | 0% | 7 |
| jsal.Jsalbot 1.0 | 0 | 0% | 4 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 267 rounds): 200749 melee ticks, 103627 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 80 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 80 ticks (256 rounds over 8); rounds whose longest gap at any count was over 8: 262; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 62726 sent, 56352 reached their opponent, 8834 virtual hits (15.7% of those reached).

## Melee bench: F42

hadur117.Hadur 3.27rsw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 580 over 8 battles (72.5 per battle, most in one battle 80). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.6 | 95.2 | 237 / 280 | 1.43 | 22.8% | 59652 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27rsw | 1.0 | 22.8% | 237 |
| wompi.Wallaby 5.1 | 2.0 | 14.8% | 29 |
| maribo.mini.MiniQuester 0.1 | 3.0 | 13.2% | 8 |
| ara.Shera 0.88 | 4.0 | 11.5% | 4 |
| amz.NanoClone 1.41 | 5.0 | 9.1% | 1 |
| dsw.StaticD 1.0 | 6.6 | 6.8% | 0 |
| maribo.IotaCT 1.1 | 7.3 | 6.2% | 0 |
| stelo.MirrorMicro 1.0 | 7.6 | 6.0% | 1 |
| mme.NikeEnhanced 2.0 | 8.5 | 5.4% | 0 |
| de.simpleworks.robocode.bots.swiBot 1.1 | 10.0 | 4.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.7 | 95.2 | 30 / 35 | 7398 |
| 2 | 1 | 74.2 | 96.5 | 31 / 35 | 7839 |
| 3 | 1 | 73.9 | 96.5 | 32 / 35 | 7451 |
| 4 | 1 | 73.3 | 94.0 | 28 / 35 | 7491 |
| 5 | 1 | 74.1 | 97.1 | 31 / 35 | 7555 |
| 6 | 1 | 73.1 | 94.9 | 28 / 35 | 7195 |
| 7 | 1 | 72.5 | 90.8 | 26 / 35 | 7396 |
| 8 | 1 | 73.6 | 96.5 | 31 / 35 | 7327 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| wompi.Wallaby 5.1 | 127 | 98% |
| maribo.mini.MiniQuester 0.1 | 75 | 99% |
| ara.Shera 0.88 | 25 | 100% |
| dsw.StaticD 1.0 | 7 | 100% |
| mme.NikeEnhanced 2.0 | 3 | 100% |
| stelo.MirrorMicro 1.0 | 3 | 67% |
| amz.NanoClone 1.41 | 1 | 100% |

Hadur died in 43 of 280 rounds, at a mean tick of 784. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| wompi.Wallaby 5.1 | 20 | 47% | 122 |
| maribo.mini.MiniQuester 0.1 | 11 | 26% | 85 |
| amz.NanoClone 1.41 | 6 | 14% | 9 |
| ara.Shera 0.88 | 5 | 12% | 42 |
| stelo.MirrorMicro 1.0 | 1 | 2% | 5 |
| dsw.StaticD 1.0 | 0 | 0% | 10 |
| maribo.IotaCT 1.1 | 0 | 0% | 5 |
| de.simpleworks.robocode.bots.swiBot 1.1 | 0 | 0% | 1 |
| mme.NikeEnhanced 2.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 265 rounds): 199152 melee ticks, 61920 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 35 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 35 ticks (250 rounds over 8); rounds whose longest gap at any count was over 8: 255; robots dropped as dead without a death event: 1.

Targeting waves (265 rounds): 61433 sent, 55533 reached their opponent, 12131 virtual hits (21.8% of those reached).

## Melee bench: F43

hadur117.Hadur 3.27rsw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 372 over 8 battles (46.5 per battle, most in one battle 63). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.1 | 84.0 | 96 / 280 | 2.44 | 18.0% | 42051 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| jk.melee.Neuromancer 7.12 | 1.1 | 19.2% | 141 |
| hadur117.Hadur 3.27rsw | 1.9 | 18.0% | 96 |
| brainfade.melee.Dusk 0.44 | 3.1 | 13.4% | 34 |
| dummy.micro.Sparrow 2.5 | 4.1 | 11.4% | 10 |
| wcsv.melee.EngineerMelee 0.1 | 5.1 | 10.4% | 0 |
| Krabb.akim2.Akim2 1.1b | 5.8 | 9.3% | 2 |
| jab.DiamondStealer 5 | 7.4 | 7.7% | 0 |
| mz.NanoGod 2.02 | 7.5 | 7.2% | 0 |
| cvt.Firsty 1.0 | 9.0 | 3.1% | 0 |
| sample.SittingDuck 1.0 | 10.0 | 0.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 69.1 | 83.2 | 12 / 35 | 5269 |
| 2 | 1 | 70.2 | 86.3 | 15 / 35 | 5685 |
| 3 | 2 | 70.3 | 87.6 | 13 / 35 | 5664 |
| 4 | 2 | 67.2 | 79.4 | 8 / 35 | 4908 |
| 5 | 2 | 69.3 | 86.3 | 13 / 35 | 4975 |
| 6 | 2 | 69.0 | 83.8 | 11 / 35 | 5073 |
| 7 | 2 | 68.9 | 83.2 | 13 / 35 | 5173 |
| 8 | 2 | 68.6 | 82.2 | 11 / 35 | 5304 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| jk.melee.Neuromancer 7.12 | 109 | 43% |
| brainfade.melee.Dusk 0.44 | 37 | 81% |
| dummy.micro.Sparrow 2.5 | 15 | 67% |
| wcsv.melee.EngineerMelee 0.1 | 4 | 100% |
| Krabb.akim2.Akim2 1.1b | 4 | 75% |
| mz.NanoGod 2.02 | 2 | 100% |

Hadur died in 185 of 280 rounds, at a mean tick of 1376. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| jk.melee.Neuromancer 7.12 | 106 | 57% | 148 |
| brainfade.melee.Dusk 0.44 | 32 | 17% | 62 |
| dummy.micro.Sparrow 2.5 | 21 | 11% | 30 |
| wcsv.melee.EngineerMelee 0.1 | 8 | 4% | 13 |
| mz.NanoGod 2.02 | 8 | 4% | 12 |
| Krabb.akim2.Akim2 1.1b | 6 | 3% | 11 |
| jab.DiamondStealer 5 | 2 | 1% | 2 |
| cvt.Firsty 1.0 | 1 | 1% | 2 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 266 rounds): 203040 melee ticks, 183711 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 54 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 54 ticks (254 rounds over 8); rounds whose longest gap at any count was over 8: 258; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 61697 sent, 55372 reached their opponent, 9197 virtual hits (16.6% of those reached).

## Melee bench: F44

hadur117.Hadur 3.27rsw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 695 over 8 battles (86.9 per battle, most in one battle 113). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.5 | 95.0 | 231 / 280 | 1.45 | 22.8% | 56892 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27rsw | 1.0 | 22.8% | 231 |
| tzu.TheArtOfWar 1.2 | 2.5 | 14.6% | 17 |
| stelo.Liblix 0.3.1 | 2.5 | 14.8% | 31 |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 4.3 | 9.0% | 0 |
| jwirde.Gort 2.0 | 5.9 | 7.8% | 1 |
| wompi.Quokka 1.6 | 6.4 | 7.3% | 1 |
| disan.Chair 2.2.0 | 6.4 | 7.4% | 0 |
| stf.PanzerGeneral 0.1 | 7.3 | 6.6% | 0 |
| sample.Crazy 1.0 | 9.4 | 4.8% | 0 |
| amk.jointstrike.JointStrike 0.2 | 9.5 | 5.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.7 | 98.1 | 31 / 35 | 6889 |
| 2 | 1 | 72.3 | 92.4 | 25 / 35 | 6747 |
| 3 | 1 | 73.2 | 94.3 | 27 / 35 | 6913 |
| 4 | 1 | 73.8 | 95.2 | 31 / 35 | 7184 |
| 5 | 1 | 74.6 | 97.5 | 30 / 35 | 7545 |
| 6 | 1 | 74.1 | 94.9 | 32 / 35 | 7391 |
| 7 | 1 | 72.9 | 91.4 | 26 / 35 | 7404 |
| 8 | 1 | 73.4 | 96.5 | 29 / 35 | 6819 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| stelo.Liblix 0.3.1 | 127 | 89% |
| tzu.TheArtOfWar 1.2 | 104 | 91% |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 11 | 100% |
| disan.Chair 2.2.0 | 5 | 100% |
| sample.Crazy 1.0 | 3 | 100% |
| jwirde.Gort 2.0 | 3 | 100% |
| stf.PanzerGeneral 0.1 | 1 | 100% |

Hadur died in 50 of 280 rounds, at a mean tick of 884. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| stelo.Liblix 0.3.1 | 24 | 48% | 137 |
| tzu.TheArtOfWar 1.2 | 16 | 32% | 104 |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 3 | 6% | 11 |
| jwirde.Gort 2.0 | 2 | 4% | 11 |
| disan.Chair 2.2.0 | 2 | 4% | 4 |
| amk.jointstrike.JointStrike 0.2 | 1 | 2% | 5 |
| wompi.Quokka 1.6 | 1 | 2% | 3 |
| sample.Crazy 1.0 | 0 | 0% | 3 |
| stf.PanzerGeneral 0.1 | 0 | 0% | 2 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 265 rounds): 193489 melee ticks, 75911 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 53 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 53 ticks (260 rounds over 8); rounds whose longest gap at any count was over 8: 263; robots dropped as dead without a death event: 1.

Targeting waves (265 rounds): 63890 sent, 58033 reached their opponent, 11749 virtual hits (20.2% of those reached).

## Melee bench: F45

hadur117.Hadur 3.27rsw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 548 over 8 battles (68.5 per battle, most in one battle 79). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.1 | 92.3 | 180 / 280 | 1.70 | 21.7% | 53733 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27rsw | 1.0 | 21.7% | 180 |
| jje.BagPuss 1.2 | 2.5 | 12.4% | 18 |
| myl.nano.Graviton 1.10 | 3.4 | 11.3% | 3 |
| eem.IWillFireNoBullet v2.8 | 3.9 | 11.0% | 65 |
| sul.Lunar 1.1 | 4.6 | 9.9% | 7 |
| hvilela.HVilela 0.9 | 6.6 | 8.5% | 0 |
| pez.mini.ChironexFleckeri 0.5 | 7.0 | 8.3% | 6 |
| fm.claire 1.7 | 7.0 | 8.3% | 1 |
| wit.Deep7 2.0 | 9.1 | 5.0% | 2 |
| abud.ThirdRobo 1.0 | 9.9 | 3.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.3 | 89.8 | 21 / 35 | 6572 |
| 2 | 1 | 71.8 | 92.4 | 20 / 35 | 6619 |
| 3 | 1 | 70.9 | 88.6 | 19 / 35 | 6579 |
| 4 | 1 | 71.5 | 92.1 | 21 / 35 | 6423 |
| 5 | 1 | 73.7 | 94.3 | 26 / 35 | 7687 |
| 6 | 1 | 72.9 | 94.3 | 26 / 35 | 6795 |
| 7 | 1 | 72.6 | 94.3 | 23 / 35 | 6849 |
| 8 | 1 | 71.8 | 92.4 | 24 / 35 | 6209 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.IWillFireNoBullet v2.8 | 92 | 60% |
| jje.BagPuss 1.2 | 57 | 79% |
| myl.nano.Graviton 1.10 | 45 | 100% |
| sul.Lunar 1.1 | 17 | 88% |
| pez.mini.ChironexFleckeri 0.5 | 11 | 91% |
| fm.claire 1.7 | 5 | 80% |
| hvilela.HVilela 0.9 | 4 | 100% |
| wit.Deep7 2.0 | 2 | 100% |

Hadur died in 101 of 280 rounds, at a mean tick of 1480. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.IWillFireNoBullet v2.8 | 41 | 41% | 0 |
| jje.BagPuss 1.2 | 31 | 31% | 101 |
| sul.Lunar 1.1 | 7 | 7% | 54 |
| myl.nano.Graviton 1.10 | 7 | 7% | 47 |
| fm.claire 1.7 | 5 | 5% | 16 |
| pez.mini.ChironexFleckeri 0.5 | 4 | 4% | 24 |
| hvilela.HVilela 0.9 | 4 | 4% | 17 |
| wit.Deep7 2.0 | 1 | 1% | 12 |
| abud.ThirdRobo 1.0 | 0 | 0% | 4 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 265 rounds): 233303 melee ticks, 112258 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 69 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 69 ticks (261 rounds over 8); rounds whose longest gap at any count was over 8: 262; robots dropped as dead without a death event: 1.

Targeting waves (265 rounds): 72877 sent, 66882 reached their opponent, 10877 virtual hits (16.3% of those reached).

## Melee bench: F46

hadur117.Hadur 3.27rsw against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 403 over 8 battles (50.4 per battle, most in one battle 71). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.7 | 87.5 | 123 / 280 | 2.13 | 18.4% | 41681 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27rsw | 1.0 | 18.4% | 123 |
| kc.mini.Mirage 0.2 | 2.3 | 16.3% | 59 |
| rsalesc.melee.Medina 0.4.5 | 2.8 | 15.9% | 87 |
| mz.MicroSheep 1.0 | 4.1 | 10.2% | 1 |
| cx.Princess 1.0 | 5.1 | 9.6% | 10 |
| sadoner.killer 0.2 | 5.8 | 9.1% | 0 |
| arthord.NanoSatanMelee Beta | 7.0 | 7.4% | 0 |
| jeremyreeder.collective.Prophet 5 | 8.3 | 5.6% | 0 |
| kurios.DOSexe .9a | 8.8 | 4.8% | 0 |
| mbro.Detektor3 0.1.1 | 10.0 | 2.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.7 | 87.6 | 15 / 35 | 5132 |
| 2 | 1 | 69.4 | 89.2 | 17 / 35 | 5281 |
| 3 | 1 | 67.2 | 85.1 | 10 / 35 | 4981 |
| 4 | 1 | 68.9 | 88.9 | 17 / 35 | 5140 |
| 5 | 1 | 69.8 | 87.9 | 18 / 35 | 5464 |
| 6 | 1 | 69.1 | 89.2 | 19 / 35 | 5174 |
| 7 | 1 | 69.2 | 87.9 | 16 / 35 | 5416 |
| 8 | 1 | 67.3 | 83.8 | 11 / 35 | 5093 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kc.mini.Mirage 0.2 | 101 | 73% |
| rsalesc.melee.Medina 0.4.5 | 63 | 51% |
| cx.Princess 1.0 | 12 | 67% |
| mz.MicroSheep 1.0 | 4 | 100% |
| arthord.NanoSatanMelee Beta | 3 | 100% |
| jeremyreeder.collective.Prophet 5 | 1 | 100% |
| sadoner.killer 0.2 | 1 | 100% |

Hadur died in 157 of 280 rounds, at a mean tick of 1022. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kc.mini.Mirage 0.2 | 66 | 42% | 132 |
| rsalesc.melee.Medina 0.4.5 | 62 | 39% | 96 |
| arthord.NanoSatanMelee Beta | 12 | 8% | 16 |
| cx.Princess 1.0 | 8 | 5% | 16 |
| sadoner.killer 0.2 | 6 | 4% | 8 |
| mz.MicroSheep 1.0 | 3 | 2% | 9 |
| jeremyreeder.collective.Prophet 5 | 0 | 0% | 2 |
| kurios.DOSexe .9a | 0 | 0% | 1 |

Posture (Hadur's M records, 270 rounds): 196033 melee ticks, 112889 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 45 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (270 rounds): longest scan gap while four or more were alive 45 ticks (269 rounds over 8); rounds whose longest gap at any count was over 8: 269; robots dropped as dead without a death event: 0.

Targeting waves (270 rounds): 56023 sent, 49645 reached their opponent, 7870 virtual hits (15.9% of those reached).

