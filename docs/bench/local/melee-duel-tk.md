# Bench suite: melee-census-317.txt

## Melee bench: F01

hadur117.Hadur 3.26tk against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 288 over 8 battles (36.0 per battle, most in one battle 40). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.9 | 89.9 | 163 / 280 | 1.91 | 19.4% | 45640 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26tk | 1.0 | 19.4% | 163 |
| voidious.Diamond 1.8.28 | 2.0 | 18.4% | 102 |
| simonton.nano.WeekendObsession_Melee 1.0 | 3.8 | 11.1% | 5 |
| sgp.JollyNinja 3.53 | 4.0 | 10.8% | 7 |
| mz.MicroGodMelee 1 | 5.0 | 10.0% | 2 |
| lorneswork.Predator 1.0 | 5.3 | 9.9% | 2 |
| adt.Ar2 1.0 | 7.0 | 7.7% | 1 |
| kawigi.sbf.FloodSonnet 0.9 | 8.1 | 5.1% | 0 |
| skm.butterfly 1.0 | 8.9 | 4.5% | 0 |
| mym.EdgeStalker 1.0 | 10.0 | 3.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.1 | 94.6 | 24 / 35 | 5615 |
| 2 | 1 | 69.8 | 89.5 | 20 / 35 | 5593 |
| 3 | 1 | 69.3 | 87.3 | 19 / 35 | 5826 |
| 4 | 1 | 70.1 | 89.2 | 18 / 35 | 6161 |
| 5 | 1 | 69.3 | 87.9 | 19 / 35 | 5556 |
| 6 | 1 | 69.9 | 91.7 | 20 / 35 | 5566 |
| 7 | 1 | 71.3 | 93.3 | 22 / 35 | 6006 |
| 8 | 1 | 68.7 | 85.4 | 21 / 35 | 5317 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| voidious.Diamond 1.8.28 | 169 | 67% |
| sgp.JollyNinja 3.53 | 18 | 94% |
| simonton.nano.WeekendObsession_Melee 1.0 | 17 | 94% |
| mz.MicroGodMelee 1 | 10 | 80% |
| lorneswork.Predator 1.0 | 5 | 100% |
| adt.Ar2 1.0 | 2 | 100% |
| skm.butterfly 1.0 | 2 | 100% |

Hadur died in 119 of 280 rounds, at a mean tick of 1180. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| voidious.Diamond 1.8.28 | 71 | 60% | 194 |
| lorneswork.Predator 1.0 | 15 | 13% | 21 |
| simonton.nano.WeekendObsession_Melee 1.0 | 10 | 8% | 21 |
| sgp.JollyNinja 3.53 | 9 | 8% | 20 |
| mz.MicroGodMelee 1 | 6 | 5% | 15 |
| adt.Ar2 1.0 | 4 | 3% | 4 |
| kawigi.sbf.FloodSonnet 0.9 | 1 | 1% | 3 |
| skm.butterfly 1.0 | 1 | 1% | 2 |
2 death(s) with no robot to name.

Posture (Hadur's M records, 266 rounds): 178815 melee ticks, 320994 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 73 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 73 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 56281 sent, 49738 reached their opponent, 9335 virtual hits (18.8% of those reached).

## Melee bench: F02

hadur117.Hadur 3.26tk against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 365 over 8 battles (45.6 per battle, most in one battle 53). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.9 | 88.8 | 168 / 280 | 2.01 | 19.8% | 43924 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26tk | 1.0 | 19.8% | 168 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 2.3 | 13.8% | 38 |
| pulsar.PulsarMax 0.8.9 | 2.8 | 13.7% | 41 |
| lrem.micro.SpikeSoldier 0.4 | 4.4 | 10.5% | 2 |
| com.cohesiva.robocode.ManOwaR 1.0 | 4.6 | 10.3% | 10 |
| fnc.bandit.Bandit 5.2.0 | 6.9 | 7.8% | 2 |
| Noran.BitchingElk 0.054 | 7.1 | 7.7% | 9 |
| sch.Simone 0.3d | 7.1 | 7.5% | 9 |
| stelo.PatternRobot 1.0 | 8.9 | 5.5% | 1 |
| fullsail.SweetTea 1.1 | 10.0 | 3.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.9 | 90.8 | 23 / 35 | 5662 |
| 2 | 1 | 69.2 | 87.9 | 20 / 35 | 5262 |
| 3 | 1 | 69.3 | 87.3 | 18 / 35 | 5377 |
| 4 | 1 | 70.8 | 92.1 | 21 / 35 | 5892 |
| 5 | 1 | 67.9 | 81.6 | 18 / 35 | 5270 |
| 6 | 1 | 69.7 | 87.0 | 22 / 35 | 5327 |
| 7 | 1 | 72.1 | 95.6 | 27 / 35 | 5594 |
| 8 | 1 | 69.7 | 88.3 | 19 / 35 | 5540 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| pulsar.PulsarMax 0.8.9 | 65 | 77% |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 58 | 72% |
| com.cohesiva.robocode.ManOwaR 1.0 | 29 | 86% |
| Noran.BitchingElk 0.054 | 23 | 83% |
| sch.Simone 0.3d | 15 | 80% |
| lrem.micro.SpikeSoldier 0.4 | 14 | 100% |
| stelo.PatternRobot 1.0 | 4 | 100% |
| fnc.bandit.Bandit 5.2.0 | 2 | 50% |
| fullsail.SweetTea 1.1 | 1 | 100% |

Hadur died in 113 of 280 rounds, at a mean tick of 961. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pulsar.PulsarMax 0.8.9 | 34 | 30% | 75 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 29 | 26% | 85 |
| sch.Simone 0.3d | 11 | 10% | 21 |
| com.cohesiva.robocode.ManOwaR 1.0 | 9 | 8% | 35 |
| lrem.micro.SpikeSoldier 0.4 | 9 | 8% | 18 |
| Noran.BitchingElk 0.054 | 8 | 7% | 28 |
| stelo.PatternRobot 1.0 | 7 | 6% | 10 |
| fnc.bandit.Bandit 5.2.0 | 5 | 4% | 6 |
| fullsail.SweetTea 1.1 | 1 | 1% | 2 |

Posture (Hadur's M records, 267 rounds): 224567 melee ticks, 75347 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 49 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 49 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 2.

Targeting waves (267 rounds): 77784 sent, 71325 reached their opponent, 11628 virtual hits (16.3% of those reached).

## Melee bench: F03

hadur117.Hadur 3.26tk against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 280 over 8 battles (35.0 per battle, most in one battle 40). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.0 | 94.4 | 237 / 280 | 1.50 | 21.6% | 54718 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26tk | 1.0 | 21.6% | 237 |
| radnor.DoctorBob 1.42 | 2.1 | 13.4% | 16 |
| vuen.Cake 2.51 | 3.3 | 12.5% | 15 |
| kawigi.nano.Lib 1.0 | 3.6 | 12.2% | 8 |
| urdos.URDOS 1.3 | 5.0 | 9.4% | 2 |
| adt.Ar1 2.1 | 6.4 | 8.0% | 0 |
| oa.weak.FlyMk1 0.1 | 7.4 | 6.5% | 2 |
| ghent.ArthurPanzergon 1.0.0 | 7.5 | 6.5% | 0 |
| de.simpleworks.robocode.bots.swiBot 1.0 | 9.1 | 5.2% | 0 |
| bwbaugh.nano.Tirunculus 0.0.0a | 9.6 | 4.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.7 | 97.1 | 32 / 35 | 6816 |
| 2 | 1 | 71.7 | 91.4 | 25 / 35 | 7200 |
| 3 | 1 | 72.1 | 96.8 | 30 / 35 | 6727 |
| 4 | 1 | 71.6 | 93.0 | 30 / 35 | 6725 |
| 5 | 1 | 72.0 | 95.6 | 28 / 35 | 6746 |
| 6 | 1 | 72.0 | 94.3 | 30 / 35 | 6633 |
| 7 | 1 | 71.5 | 91.4 | 29 / 35 | 6884 |
| 8 | 1 | 72.4 | 95.9 | 33 / 35 | 6987 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| vuen.Cake 2.51 | 95 | 94% |
| radnor.DoctorBob 1.42 | 82 | 98% |
| kawigi.nano.Lib 1.0 | 54 | 98% |
| adt.Ar1 2.1 | 7 | 100% |
| oa.weak.FlyMk1 0.1 | 4 | 100% |
| urdos.URDOS 1.3 | 4 | 75% |
| de.simpleworks.robocode.bots.swiBot 1.0 | 1 | 100% |

Hadur died in 43 of 280 rounds, at a mean tick of 681. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| vuen.Cake 2.51 | 13 | 30% | 109 |
| radnor.DoctorBob 1.42 | 13 | 30% | 80 |
| urdos.URDOS 1.3 | 8 | 19% | 15 |
| kawigi.nano.Lib 1.0 | 3 | 7% | 40 |
| bwbaugh.nano.Tirunculus 0.0.0a | 3 | 7% | 4 |
| adt.Ar1 2.1 | 2 | 5% | 8 |
| de.simpleworks.robocode.bots.swiBot 1.0 | 1 | 2% | 7 |
| oa.weak.FlyMk1 0.1 | 0 | 0% | 9 |
| ghent.ArthurPanzergon 1.0.0 | 0 | 0% | 6 |

Posture (Hadur's M records, 264 rounds): 164981 melee ticks, 55456 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 58 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 58 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 3.

Targeting waves (264 rounds): 49023 sent, 42738 reached their opponent, 10492 virtual hits (24.5% of those reached).

## Melee bench: F04

hadur117.Hadur 3.26tk against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 212 over 8 battles (26.5 per battle, most in one battle 35). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.3 | 89.0 | 91 / 280 | 1.99 | 19.2% | 49656 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 21.7% | 173 |
| hadur117.Hadur 3.26tk | 2.0 | 19.2% | 91 |
| apc.LeeroyJenkins2 1.0 | 3.0 | 13.4% | 14 |
| TNT.TNT 0.99.1 | 4.0 | 10.8% | 3 |
| josago.Jorgito 0.16 | 5.0 | 9.3% | 0 |
| css.Delitioner 0.11 | 6.0 | 7.2% | 0 |
| tj.zombie1n 1.0.1 | 7.4 | 5.8% | 0 |
| rampancy.Durandal 2.1d | 7.6 | 5.5% | 0 |
| spin.Bugstard 0.012b | 9.5 | 3.6% | 0 |
| sp.Nanos.Ember 1.1 | 9.5 | 3.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 72.0 | 91.4 | 16 / 35 | 6801 |
| 2 | 2 | 70.2 | 89.5 | 10 / 35 | 6232 |
| 3 | 2 | 70.0 | 88.6 | 9 / 35 | 6177 |
| 4 | 2 | 69.8 | 89.5 | 9 / 35 | 5924 |
| 5 | 2 | 69.7 | 87.3 | 10 / 35 | 6113 |
| 6 | 2 | 70.4 | 88.9 | 10 / 35 | 6057 |
| 7 | 2 | 69.9 | 87.9 | 9 / 35 | 6216 |
| 8 | 2 | 70.5 | 88.6 | 18 / 35 | 6136 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 187 | 33% |
| apc.LeeroyJenkins2 1.0 | 24 | 63% |
| TNT.TNT 0.99.1 | 11 | 82% |
| josago.Jorgito 0.16 | 3 | 100% |
| sp.Nanos.Ember 1.1 | 1 | 100% |
| spin.Bugstard 0.012b | 1 | 100% |
| css.Delitioner 0.11 | 1 | 100% |

Hadur died in 190 of 280 rounds, at a mean tick of 2108. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 139 | 73% | 200 |
| apc.LeeroyJenkins2 1.0 | 31 | 16% | 47 |
| TNT.TNT 0.99.1 | 9 | 5% | 18 |
| josago.Jorgito 0.16 | 8 | 4% | 11 |
| tj.zombie1n 1.0.1 | 2 | 1% | 2 |
| sp.Nanos.Ember 1.1 | 0 | 0% | 1 |
| css.Delitioner 0.11 | 0 | 0% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 264 rounds): 245447 melee ticks, 370663 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 533 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 330 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 73779 sent, 67376 reached their opponent, 9567 virtual hits (14.2% of those reached).

## Melee bench: F05

hadur117.Hadur 3.26tk against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 225 over 8 battles (28.1 per battle, most in one battle 34). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 64.9 | 78.8 | 60 / 280 | 2.91 | 15.7% | 33352 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| cb.fire.Firestarter 2.0f | 1.5 | 17.5% | 124 |
| justin.DemonicRage 3.4 | 1.9 | 16.9% | 62 |
| hadur117.Hadur 3.26tk | 2.6 | 15.7% | 60 |
| wompi.Numbat 2.1 | 4.0 | 12.7% | 22 |
| axeBots.HataMoto 3.09 | 5.4 | 9.2% | 8 |
| ms.Ares 0.19 | 5.6 | 9.0% | 4 |
| supersample.SuperBoxBot 1.0 | 7.4 | 5.9% | 0 |
| davidalves.net.DuelistMicroMelee 1.4 | 7.9 | 5.2% | 0 |
| GarmBox.Oranges 1.0 | 9.3 | 4.1% | 0 |
| Queens_teamrobot.UltraRazor 1.0 | 9.5 | 3.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 3 | 65.4 | 78.4 | 11 / 35 | 4269 |
| 2 | 3 | 63.8 | 76.5 | 5 / 35 | 4052 |
| 3 | 3 | 62.9 | 74.0 | 5 / 35 | 3737 |
| 4 | 3 | 65.9 | 81.6 | 8 / 35 | 4235 |
| 5 | 3 | 64.6 | 79.0 | 8 / 35 | 4021 |
| 6 | 2 | 66.4 | 82.5 | 8 / 35 | 4449 |
| 7 | 1 | 67.2 | 85.1 | 10 / 35 | 4677 |
| 8 | 3 | 63.2 | 73.3 | 5 / 35 | 3912 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| justin.DemonicRage 3.4 | 55 | 65% |
| cb.fire.Firestarter 2.0f | 47 | 19% |
| wompi.Numbat 2.1 | 13 | 85% |
| axeBots.HataMoto 3.09 | 5 | 80% |
| ms.Ares 0.19 | 1 | 0% |

Hadur died in 220 of 280 rounds, at a mean tick of 962. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| cb.fire.Firestarter 2.0f | 85 | 39% | 99 |
| justin.DemonicRage 3.4 | 70 | 32% | 103 |
| wompi.Numbat 2.1 | 34 | 15% | 43 |
| axeBots.HataMoto 3.09 | 17 | 8% | 20 |
| ms.Ares 0.19 | 10 | 5% | 11 |
| Queens_teamrobot.UltraRazor 1.0 | 2 | 1% | 2 |
| GarmBox.Oranges 1.0 | 1 | 0% | 1 |
| supersample.SuperBoxBot 1.0 | 1 | 0% | 1 |

Posture (Hadur's M records, 269 rounds): 203324 melee ticks, 86411 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 73 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (269 rounds): longest scan gap while four or more were alive 73 ticks (269 rounds over 8); rounds whose longest gap at any count was over 8: 269; robots dropped as dead without a death event: 0.

Targeting waves (269 rounds): 61450 sent, 54743 reached their opponent, 8732 virtual hits (16.0% of those reached).

## Melee bench: F06

hadur117.Hadur 3.26tk against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 336 over 8 battles (42.0 per battle, most in one battle 54). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.7 | 93.3 | 206 / 280 | 1.60 | 21.0% | 47082 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26tk | 1.0 | 21.0% | 206 |
| jekl.StoneGhost 0.7 | 2.1 | 14.2% | 21 |
| origin.SleepSiphon 1.7b | 3.1 | 13.0% | 27 |
| pe.minimelee.SandboxMiniMelee 1.1 | 3.9 | 12.0% | 16 |
| mld.Wisdom 1.0 | 5.0 | 10.2% | 2 |
| gg.Wolverine 2.0 | 6.1 | 8.3% | 2 |
| ers.nano.hawk.HawkLA 3.0m | 6.8 | 6.9% | 6 |
| DBall.NUKE 0.1 | 8.3 | 5.9% | 0 |
| spinnercat.Omen 1.0 | 8.8 | 5.8% | 0 |
| sample.Fire 1.0 | 10.0 | 2.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.6 | 94.9 | 26 / 35 | 5816 |
| 2 | 1 | 71.8 | 92.4 | 27 / 35 | 5977 |
| 3 | 1 | 72.0 | 94.0 | 24 / 35 | 6136 |
| 4 | 1 | 71.7 | 92.7 | 26 / 35 | 5691 |
| 5 | 1 | 71.0 | 91.7 | 24 / 35 | 5912 |
| 6 | 1 | 71.2 | 91.1 | 23 / 35 | 5892 |
| 7 | 1 | 71.7 | 93.0 | 27 / 35 | 5951 |
| 8 | 1 | 72.3 | 96.8 | 29 / 35 | 5707 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| jekl.StoneGhost 0.7 | 76 | 89% |
| origin.SleepSiphon 1.7b | 73 | 95% |
| pe.minimelee.SandboxMiniMelee 1.1 | 46 | 83% |
| mld.Wisdom 1.0 | 11 | 91% |
| gg.Wolverine 2.0 | 11 | 100% |
| ers.nano.hawk.HawkLA 3.0m | 8 | 88% |
| DBall.NUKE 0.1 | 3 | 100% |

Hadur died in 74 of 280 rounds, at a mean tick of 881. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| jekl.StoneGhost 0.7 | 21 | 28% | 81 |
| origin.SleepSiphon 1.7b | 20 | 27% | 81 |
| pe.minimelee.SandboxMiniMelee 1.1 | 17 | 23% | 54 |
| mld.Wisdom 1.0 | 6 | 8% | 26 |
| ers.nano.hawk.HawkLA 3.0m | 6 | 8% | 19 |
| gg.Wolverine 2.0 | 4 | 5% | 10 |
| DBall.NUKE 0.1 | 0 | 0% | 6 |
| spinnercat.Omen 1.0 | 0 | 0% | 2 |

Posture (Hadur's M records, 265 rounds): 191788 melee ticks, 68470 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 84 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 84 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 3.

Targeting waves (265 rounds): 58419 sent, 52062 reached their opponent, 11147 virtual hits (21.4% of those reached).

## Melee bench: F07

hadur117.Hadur 3.26tk against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 204 over 8 battles (25.5 per battle, most in one battle 29). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.9 | 95.2 | 202 / 280 | 1.43 | 22.2% | 57001 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26tk | 1.0 | 22.2% | 202 |
| rsalesc.melee.Monk 0.3.6c | 2.5 | 16.2% | 29 |
| rtk.Tachikoma 1.0 | 2.5 | 16.1% | 36 |
| oog.melee.CapuletDroid 1.1 | 4.1 | 11.1% | 7 |
| franzor.Lizt 1.3.1 | 4.9 | 10.2% | 6 |
| lrem.micro.MoggFanatic 0.2 | 6.3 | 8.0% | 0 |
| exauge.GateKeeper 1.1.121g | 6.8 | 7.4% | 0 |
| skm.PateranBotlock2 1.0 | 8.0 | 4.6% | 0 |
| sample.Target 1.0 | 9.0 | 2.3% | 0 |
| drd.Dreadknoght 0.9 | 10.0 | 1.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.4 | 94.6 | 23 / 35 | 6878 |
| 2 | 1 | 73.8 | 96.2 | 24 / 35 | 7108 |
| 3 | 1 | 74.0 | 95.9 | 27 / 35 | 7038 |
| 4 | 1 | 74.6 | 96.2 | 29 / 35 | 7249 |
| 5 | 1 | 74.3 | 95.6 | 27 / 35 | 7324 |
| 6 | 1 | 74.2 | 95.6 | 26 / 35 | 7532 |
| 7 | 1 | 73.4 | 93.3 | 23 / 35 | 7246 |
| 8 | 1 | 73.4 | 94.6 | 23 / 35 | 6626 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rtk.Tachikoma 1.0 | 121 | 79% |
| rsalesc.melee.Monk 0.3.6c | 70 | 70% |
| franzor.Lizt 1.3.1 | 34 | 85% |
| oog.melee.CapuletDroid 1.1 | 31 | 90% |
| exauge.GateKeeper 1.1.121g | 1 | 100% |

Hadur died in 78 of 280 rounds, at a mean tick of 1529. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rtk.Tachikoma 1.0 | 41 | 53% | 126 |
| rsalesc.melee.Monk 0.3.6c | 26 | 33% | 93 |
| franzor.Lizt 1.3.1 | 6 | 8% | 3 |
| oog.melee.CapuletDroid 1.1 | 5 | 6% | 49 |
| exauge.GateKeeper 1.1.121g | 0 | 0% | 5 |
| lrem.micro.MoggFanatic 0.2 | 0 | 0% | 3 |
| skm.PateranBotlock2 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 265 rounds): 240383 melee ticks, 181846 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 47 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 47 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 1.

Targeting waves (265 rounds): 69744 sent, 63263 reached their opponent, 11941 virtual hits (18.9% of those reached).

## Melee bench: F08

hadur117.Hadur 3.26tk against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 393 over 8 battles (49.1 per battle, most in one battle 63). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.7 | 93.0 | 202 / 280 | 1.63 | 20.7% | 43797 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26tk | 1.0 | 20.7% | 202 |
| tm.Yuugao 1.0 | 2.5 | 13.0% | 26 |
| shrub.Vapour v159 | 2.5 | 12.6% | 28 |
| Krabb.sliNk.Garm 0.9u | 4.3 | 10.4% | 10 |
| com.spp.robocode.MostlyHarmless 010 | 5.0 | 9.9% | 7 |
| m3thos.Eva00 1.1 | 6.1 | 8.9% | 2 |
| jwst.DAD.DarkAndDarker 1.1 | 6.6 | 7.8% | 4 |
| qualidafial.MajorDick 1.0.1 | 8.3 | 6.4% | 0 |
| SHAM.WOW 1.4 | 9.1 | 5.5% | 1 |
| zyx.nano.BacillusComma 1.0 | 9.6 | 4.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.5 | 94.0 | 26 / 35 | 5156 |
| 2 | 1 | 71.0 | 92.4 | 26 / 35 | 5546 |
| 3 | 1 | 70.5 | 92.1 | 24 / 35 | 5528 |
| 4 | 1 | 70.0 | 91.4 | 22 / 35 | 5304 |
| 5 | 1 | 71.0 | 92.7 | 24 / 35 | 5670 |
| 6 | 1 | 70.3 | 93.0 | 28 / 35 | 5274 |
| 7 | 1 | 71.6 | 94.9 | 27 / 35 | 5823 |
| 8 | 1 | 71.0 | 93.7 | 25 / 35 | 5496 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| tm.Yuugao 1.0 | 73 | 84% |
| shrub.Vapour v159 | 61 | 74% |
| Krabb.sliNk.Garm 0.9u | 38 | 89% |
| com.spp.robocode.MostlyHarmless 010 | 32 | 97% |
| jwst.DAD.DarkAndDarker 1.1 | 17 | 94% |
| m3thos.Eva00 1.1 | 10 | 90% |
| qualidafial.MajorDick 1.0.1 | 4 | 100% |
| SHAM.WOW 1.4 | 3 | 67% |

Hadur died in 80 of 280 rounds, at a mean tick of 947. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| shrub.Vapour v159 | 25 | 31% | 62 |
| tm.Yuugao 1.0 | 22 | 28% | 96 |
| Krabb.sliNk.Garm 0.9u | 8 | 10% | 33 |
| jwst.DAD.DarkAndDarker 1.1 | 7 | 9% | 24 |
| m3thos.Eva00 1.1 | 7 | 9% | 17 |
| com.spp.robocode.MostlyHarmless 010 | 6 | 8% | 35 |
| qualidafial.MajorDick 1.0.1 | 2 | 3% | 6 |
| SHAM.WOW 1.4 | 2 | 3% | 4 |
| zyx.nano.BacillusComma 1.0 | 1 | 1% | 2 |

Posture (Hadur's M records, 265 rounds): 194956 melee ticks, 65733 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 55 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 55 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 6.

Targeting waves (265 rounds): 62287 sent, 55789 reached their opponent, 9722 virtual hits (17.4% of those reached).

## Melee bench: F09

hadur117.Hadur 3.26tk against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 276 over 8 battles (34.5 per battle, most in one battle 40). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 65.3 | 79.4 | 111 / 280 | 2.86 | 16.4% | 30871 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| positive.Portia 1.26e | 1.3 | 17.0% | 106 |
| hadur117.Hadur 3.26tk | 1.9 | 16.4% | 111 |
| kc.micro.Figment 1.0 | 2.9 | 14.2% | 34 |
| yagami.Tidus 0.11 | 4.5 | 10.3% | 1 |
| pedersen.Grishnakh 1.0 | 4.8 | 10.4% | 14 |
| mc2.enemy.Original 0.9 | 5.8 | 9.3% | 13 |
| dft.Calliope 5.6 | 7.1 | 7.3% | 1 |
| step.nanoPri 1.0 | 8.0 | 6.1% | 0 |
| robar.nano.Assertive_Melee 0.2 | 9.1 | 4.8% | 0 |
| rdm.Dueler 0.4x | 9.8 | 4.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 67.6 | 83.5 | 19 / 35 | 4041 |
| 2 | 3 | 62.3 | 70.2 | 11 / 35 | 3468 |
| 3 | 2 | 64.7 | 76.8 | 13 / 35 | 3763 |
| 4 | 2 | 65.0 | 81.6 | 14 / 35 | 3391 |
| 5 | 1 | 66.2 | 83.5 | 13 / 35 | 4029 |
| 6 | 2 | 65.1 | 77.1 | 14 / 35 | 3985 |
| 7 | 2 | 64.9 | 79.4 | 11 / 35 | 3992 |
| 8 | 2 | 67.0 | 82.9 | 16 / 35 | 4202 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| positive.Portia 1.26e | 76 | 64% |
| kc.micro.Figment 1.0 | 43 | 72% |
| pedersen.Grishnakh 1.0 | 17 | 71% |
| yagami.Tidus 0.11 | 9 | 89% |
| dft.Calliope 5.6 | 6 | 100% |
| mc2.enemy.Original 0.9 | 4 | 100% |
| step.nanoPri 1.0 | 1 | 100% |

Hadur died in 169 of 280 rounds, at a mean tick of 773. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| positive.Portia 1.26e | 51 | 30% | 100 |
| kc.micro.Figment 1.0 | 43 | 25% | 77 |
| mc2.enemy.Original 0.9 | 28 | 17% | 33 |
| pedersen.Grishnakh 1.0 | 18 | 11% | 23 |
| yagami.Tidus 0.11 | 13 | 8% | 23 |
| robar.nano.Assertive_Melee 0.2 | 8 | 5% | 8 |
| rdm.Dueler 0.4x | 4 | 2% | 5 |
| dft.Calliope 5.6 | 3 | 2% | 7 |
| step.nanoPri 1.0 | 1 | 1% | 2 |

Posture (Hadur's M records, 265 rounds): 187567 melee ticks, 64397 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 40 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 40 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 1.

Targeting waves (265 rounds): 60648 sent, 54345 reached their opponent, 7503 virtual hits (13.8% of those reached).

## Melee bench: F10

hadur117.Hadur 3.26tk against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 339 over 8 battles (42.4 per battle, most in one battle 51). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.0 | 96.0 | 226 / 280 | 1.36 | 21.3% | 48376 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26tk | 1.0 | 21.3% | 226 |
| DTF.Kludgy 1.2b | 2.3 | 14.2% | 27 |
| ejb.Polaris 1.0.1 | 3.5 | 12.5% | 12 |
| ne.Chimera 1.2 | 3.5 | 12.6% | 6 |
| tvv.micro.Antares 1.1.1 | 5.3 | 10.5% | 3 |
| vStar.RAFzilla 2.15 | 5.5 | 9.7% | 3 |
| kurios.DOSexe .9b | 8.0 | 5.2% | 2 |
| Grystrion.RandomTrackerNOREV 1.0 | 8.1 | 4.9% | 0 |
| sam.Samspin 1.0 | 8.3 | 5.1% | 1 |
| donjezza.Muncho 1.0 | 9.6 | 4.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.4 | 96.8 | 28 / 35 | 6365 |
| 2 | 1 | 71.6 | 95.6 | 29 / 35 | 6021 |
| 3 | 1 | 71.0 | 94.9 | 26 / 35 | 5419 |
| 4 | 1 | 72.1 | 97.1 | 29 / 35 | 5900 |
| 5 | 1 | 72.4 | 95.6 | 29 / 35 | 6290 |
| 6 | 1 | 72.0 | 96.2 | 27 / 35 | 6150 |
| 7 | 1 | 72.1 | 95.2 | 29 / 35 | 6156 |
| 8 | 1 | 72.3 | 96.8 | 29 / 35 | 6075 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| DTF.Kludgy 1.2b | 96 | 81% |
| ejb.Polaris 1.0.1 | 63 | 95% |
| ne.Chimera 1.2 | 47 | 91% |
| vStar.RAFzilla 2.15 | 25 | 88% |
| tvv.micro.Antares 1.1.1 | 20 | 95% |
| kurios.DOSexe .9b | 3 | 100% |
| donjezza.Muncho 1.0 | 1 | 100% |
| sam.Samspin 1.0 | 1 | 0% |

Hadur died in 54 of 280 rounds, at a mean tick of 923. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| DTF.Kludgy 1.2b | 24 | 44% | 93 |
| ne.Chimera 1.2 | 10 | 19% | 44 |
| ejb.Polaris 1.0.1 | 9 | 17% | 73 |
| vStar.RAFzilla 2.15 | 4 | 7% | 23 |
| tvv.micro.Antares 1.1.1 | 4 | 7% | 21 |
| sam.Samspin 1.0 | 2 | 4% | 4 |
| kurios.DOSexe .9b | 1 | 2% | 15 |
| Grystrion.RandomTrackerNOREV 1.0 | 0 | 0% | 5 |
| donjezza.Muncho 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 265 rounds): 189154 melee ticks, 80766 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 94 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 94 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 60779 sent, 54318 reached their opponent, 9399 virtual hits (17.3% of those reached).

## Melee bench: F11

hadur117.Hadur 3.26tk against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 364 over 8 battles (45.5 per battle, most in one battle 55). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.3 | 82.7 | 125 / 280 | 2.55 | 17.3% | 33862 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26tk | 1.3 | 17.3% | 125 |
| rz.Aleph 0.34 | 1.8 | 16.1% | 77 |
| cx.mini.Nimrod 0.55 | 3.1 | 12.8% | 29 |
| djc.DynaBot 0.1.1 | 3.9 | 11.1% | 21 |
| rdt199.Warlord 0.73 | 5.9 | 9.0% | 11 |
| br2.MobyDickBot 1.6 | 6.1 | 8.3% | 10 |
| uji.YellohFellah 1.0 | 6.3 | 8.3% | 6 |
| KiraNL.Chupacabra 0.4 | 7.8 | 7.4% | 1 |
| jeremyreeder.Vincent 2011.12.09 | 9.3 | 5.2% | 0 |
| stelo.MirrorNano 1.3 | 9.8 | 4.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 63.9 | 76.8 | 11 / 35 | 3823 |
| 2 | 1 | 64.8 | 81.0 | 13 / 35 | 3906 |
| 3 | 1 | 66.6 | 83.2 | 14 / 35 | 4346 |
| 4 | 1 | 66.9 | 83.5 | 16 / 35 | 4254 |
| 5 | 1 | 67.0 | 85.1 | 14 / 35 | 4236 |
| 6 | 1 | 67.5 | 84.4 | 19 / 35 | 4545 |
| 7 | 1 | 69.6 | 91.4 | 24 / 35 | 4790 |
| 8 | 2 | 64.5 | 76.5 | 14 / 35 | 3962 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rz.Aleph 0.34 | 71 | 66% |
| cx.mini.Nimrod 0.55 | 30 | 67% |
| djc.DynaBot 0.1.1 | 22 | 73% |
| uji.YellohFellah 1.0 | 17 | 94% |
| rdt199.Warlord 0.73 | 13 | 85% |
| br2.MobyDickBot 1.6 | 13 | 92% |
| KiraNL.Chupacabra 0.4 | 3 | 100% |

Hadur died in 155 of 280 rounds, at a mean tick of 821. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rz.Aleph 0.34 | 68 | 44% | 121 |
| cx.mini.Nimrod 0.55 | 27 | 17% | 41 |
| djc.DynaBot 0.1.1 | 19 | 12% | 35 |
| rdt199.Warlord 0.73 | 13 | 8% | 25 |
| KiraNL.Chupacabra 0.4 | 9 | 6% | 13 |
| uji.YellohFellah 1.0 | 8 | 5% | 20 |
| br2.MobyDickBot 1.6 | 5 | 3% | 16 |
| jeremyreeder.Vincent 2011.12.09 | 3 | 2% | 6 |
| stelo.MirrorNano 1.3 | 3 | 2% | 3 |

Posture (Hadur's M records, 266 rounds): 202716 melee ticks, 56354 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 809 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 347 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 4.

Targeting waves (266 rounds): 65182 sent, 58653 reached their opponent, 7728 virtual hits (13.2% of those reached).

## Melee bench: F12

hadur117.Hadur 3.26tk against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 292 over 8 battles (36.5 per battle, most in one battle 45). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.9 | 86.0 | 160 / 280 | 2.26 | 18.3% | 33972 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26tk | 1.0 | 18.3% | 160 |
| bts.wiki.RipCurl 0.9b | 2.3 | 14.1% | 44 |
| darkcanuck.Leon 1.01 | 3.4 | 12.8% | 26 |
| nat.PallasHawk 1.0 | 3.5 | 12.7% | 35 |
| brainfade.melee.Genghis 0.36 | 5.0 | 10.3% | 11 |
| jrm.Test0 1.0 | 6.3 | 8.1% | 2 |
| cs.sheldor.Talon 1.1 | 7.1 | 6.9% | 0 |
| jp.Perpy 16.0 | 8.1 | 6.2% | 0 |
| jaybot.bots.Oddball 4.0 | 9.0 | 5.3% | 2 |
| stuff.Vlad 0.1 | 9.4 | 5.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.9 | 88.9 | 21 / 35 | 4406 |
| 2 | 1 | 66.7 | 79.4 | 21 / 35 | 4243 |
| 3 | 1 | 67.8 | 86.7 | 19 / 35 | 4123 |
| 4 | 1 | 68.9 | 91.1 | 20 / 35 | 4202 |
| 5 | 1 | 68.3 | 87.9 | 21 / 35 | 4382 |
| 6 | 1 | 68.1 | 87.0 | 17 / 35 | 4326 |
| 7 | 1 | 66.3 | 80.6 | 19 / 35 | 3968 |
| 8 | 1 | 68.1 | 86.0 | 22 / 35 | 4322 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| darkcanuck.Leon 1.01 | 54 | 85% |
| bts.wiki.RipCurl 0.9b | 53 | 81% |
| nat.PallasHawk 1.0 | 53 | 75% |
| brainfade.melee.Genghis 0.36 | 18 | 72% |
| jaybot.bots.Oddball 4.0 | 8 | 100% |
| cs.sheldor.Talon 1.1 | 5 | 100% |
| jp.Perpy 16.0 | 2 | 100% |
| jrm.Test0 1.0 | 1 | 100% |
| stuff.Vlad 0.1 | 1 | 100% |

Hadur died in 120 of 280 rounds, at a mean tick of 650. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| bts.wiki.RipCurl 0.9b | 34 | 28% | 64 |
| nat.PallasHawk 1.0 | 28 | 23% | 61 |
| brainfade.melee.Genghis 0.36 | 18 | 15% | 28 |
| darkcanuck.Leon 1.01 | 17 | 14% | 71 |
| jrm.Test0 1.0 | 13 | 11% | 19 |
| jaybot.bots.Oddball 4.0 | 3 | 3% | 13 |
| cs.sheldor.Talon 1.1 | 3 | 3% | 8 |
| stuff.Vlad 0.1 | 2 | 2% | 8 |
| jp.Perpy 16.0 | 2 | 2% | 7 |

Posture (Hadur's M records, 266 rounds): 168639 melee ticks, 49484 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 32 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 32 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 1.

Targeting waves (266 rounds): 57460 sent, 50739 reached their opponent, 8121 virtual hits (16.0% of those reached).

## Melee bench: F13

hadur117.Hadur 3.26tk against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 258 over 8 battles (32.3 per battle, most in one battle 38). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.2 | 82.9 | 113 / 280 | 2.54 | 16.7% | 34715 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26tk | 1.5 | 16.7% | 113 |
| ags.Glacier 0.2.11 | 2.0 | 16.1% | 52 |
| mn.Combat 3.25.0 | 2.5 | 15.8% | 78 |
| gh.micro.Gruweltje 0.7 | 4.4 | 12.0% | 14 |
| shinh.Entangled 0.3 | 4.6 | 11.8% | 20 |
| apc.Colossus2 0.17 | 6.3 | 7.8% | 2 |
| stelo.Wang 1.0 | 6.8 | 6.9% | 2 |
| maribo.FollowFire 1 | 8.5 | 5.0% | 0 |
| ayk.WallHugger 1.0 | 8.5 | 4.9% | 0 |
| sample.Tracker 1.0 | 10.0 | 3.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.3 | 89.2 | 19 / 35 | 4363 |
| 2 | 3 | 64.1 | 76.2 | 11 / 35 | 4106 |
| 3 | 1 | 65.0 | 80.6 | 12 / 35 | 4080 |
| 4 | 2 | 65.8 | 81.3 | 14 / 35 | 4299 |
| 5 | 1 | 67.5 | 86.7 | 16 / 35 | 4533 |
| 6 | 1 | 66.3 | 82.5 | 15 / 35 | 4240 |
| 7 | 1 | 66.9 | 83.8 | 16 / 35 | 4689 |
| 8 | 2 | 66.1 | 82.9 | 10 / 35 | 4405 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| mn.Combat 3.25.0 | 68 | 62% |
| ags.Glacier 0.2.11 | 63 | 67% |
| shinh.Entangled 0.3 | 21 | 81% |
| gh.micro.Gruweltje 0.7 | 11 | 91% |
| stelo.Wang 1.0 | 2 | 100% |

Hadur died in 169 of 280 rounds, at a mean tick of 818. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| mn.Combat 3.25.0 | 55 | 33% | 102 |
| ags.Glacier 0.2.11 | 55 | 33% | 86 |
| shinh.Entangled 0.3 | 34 | 20% | 52 |
| gh.micro.Gruweltje 0.7 | 8 | 5% | 20 |
| stelo.Wang 1.0 | 8 | 5% | 11 |
| maribo.FollowFire 1 | 6 | 4% | 6 |
| apc.Colossus2 0.17 | 1 | 1% | 1 |
| ayk.WallHugger 1.0 | 1 | 1% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 267 rounds): 190308 melee ticks, 76495 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 72 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 72 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 55060 sent, 48009 reached their opponent, 7158 virtual hits (14.9% of those reached).

## Melee bench: F14

hadur117.Hadur 3.26tk against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 279 over 8 battles (34.9 per battle, most in one battle 41). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.6 | 97.8 | 249 / 280 | 1.18 | 24.7% | 51602 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26tk | 1.0 | 24.7% | 249 |
| simonton.micro.Sprout 1.1.3 | 2.0 | 16.9% | 23 |
| sanyi.mikrobi.Roberto 1.0 | 3.5 | 11.2% | 3 |
| Lo_Ian.Gandalf_V4 4.0 | 4.1 | 10.9% | 2 |
| co.edu.usb.rc.LidisTron 1.0 | 4.5 | 10.5% | 0 |
| dmh.robocode.robot.RedDwarf 0.4 | 6.3 | 9.1% | 1 |
| sheldor.micro.PointInLineRRAL 1.0 | 6.6 | 8.7% | 2 |
| pa.Improved 1.0 | 8.0 | 6.4% | 0 |
| sample.TrackFire 1.0 | 9.0 | 1.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.9 | 96.4 | 28 / 35 | 6148 |
| 2 | 1 | 72.6 | 97.1 | 31 / 35 | 5957 |
| 3 | 1 | 74.1 | 98.9 | 32 / 35 | 6526 |
| 4 | 1 | 73.9 | 98.2 | 31 / 35 | 6775 |
| 5 | 1 | 74.2 | 99.6 | 34 / 35 | 6424 |
| 6 | 1 | 74.0 | 97.9 | 32 / 35 | 6881 |
| 7 | 1 | 73.5 | 97.5 | 30 / 35 | 6525 |
| 8 | 1 | 73.4 | 96.8 | 31 / 35 | 6366 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| simonton.micro.Sprout 1.1.3 | 168 | 90% |
| sanyi.mikrobi.Roberto 1.0 | 42 | 98% |
| sheldor.micro.PointInLineRRAL 1.0 | 25 | 96% |
| co.edu.usb.rc.LidisTron 1.0 | 14 | 100% |
| Lo_Ian.Gandalf_V4 4.0 | 9 | 100% |
| pa.Improved 1.0 | 5 | 100% |
| dmh.robocode.robot.RedDwarf 0.4 | 5 | 100% |

Hadur died in 31 of 280 rounds, at a mean tick of 861. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| simonton.micro.Sprout 1.1.3 | 24 | 77% | 143 |
| sheldor.micro.PointInLineRRAL 1.0 | 3 | 10% | 35 |
| dmh.robocode.robot.RedDwarf 0.4 | 2 | 6% | 13 |
| sanyi.mikrobi.Roberto 1.0 | 1 | 3% | 53 |
| co.edu.usb.rc.LidisTron 1.0 | 1 | 3% | 14 |
| Lo_Ian.Gandalf_V4 4.0 | 0 | 0% | 11 |
| pa.Improved 1.0 | 0 | 0% | 5 |
| sample.TrackFire 1.0 | 0 | 0% | 2 |

Posture (Hadur's M records, 264 rounds): 167451 melee ticks, 69878 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 24 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 24 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 48415 sent, 42869 reached their opponent, 10488 virtual hits (24.5% of those reached).

## Melee bench: F15

hadur117.Hadur 3.26tk against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 406 over 8 battles (50.8 per battle, most in one battle 56). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.2 | 87.1 | 168 / 280 | 2.16 | 19.2% | 41901 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26tk | 1.0 | 19.2% | 168 |
| kawigi.micro.Shiz 1.1 | 2.1 | 13.7% | 26 |
| emp.Yngwie 1.11 | 3.4 | 12.7% | 44 |
| mld.DustBunny 3.8 | 3.5 | 12.4% | 9 |
| cb.nano.Insomnia 1.0 | 5.1 | 10.5% | 11 |
| kawigi.robot.Girl 1.2 | 5.9 | 9.6% | 21 |
| lambdaxy.TBot 0.1 | 7.5 | 6.5% | 0 |
| Grystrion.TrackerWO 1.0 | 7.8 | 6.5% | 0 |
| divineomega.TrialBot 0.003 | 8.9 | 4.9% | 1 |
| com.cgarias.rc.AdvancedTrackerII 1.0 | 9.9 | 4.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 67.7 | 84.8 | 16 / 35 | 5020 |
| 2 | 1 | 68.6 | 84.1 | 22 / 35 | 5420 |
| 3 | 1 | 68.1 | 82.2 | 21 / 35 | 5085 |
| 4 | 1 | 68.2 | 84.8 | 20 / 35 | 4962 |
| 5 | 1 | 68.8 | 85.4 | 18 / 35 | 5210 |
| 6 | 1 | 70.5 | 92.4 | 22 / 35 | 5441 |
| 7 | 1 | 70.5 | 91.1 | 24 / 35 | 5364 |
| 8 | 1 | 71.0 | 92.1 | 25 / 35 | 5399 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| emp.Yngwie 1.11 | 62 | 84% |
| kawigi.micro.Shiz 1.1 | 52 | 88% |
| mld.DustBunny 3.8 | 32 | 94% |
| kawigi.robot.Girl 1.2 | 28 | 68% |
| cb.nano.Insomnia 1.0 | 18 | 83% |
| divineomega.TrialBot 0.003 | 4 | 75% |
| Grystrion.TrackerWO 1.0 | 2 | 100% |
| lambdaxy.TBot 0.1 | 1 | 100% |

Hadur died in 112 of 280 rounds, at a mean tick of 913. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| emp.Yngwie 1.11 | 33 | 29% | 103 |
| kawigi.micro.Shiz 1.1 | 22 | 20% | 47 |
| mld.DustBunny 3.8 | 20 | 18% | 47 |
| kawigi.robot.Girl 1.2 | 13 | 12% | 24 |
| cb.nano.Insomnia 1.0 | 11 | 10% | 18 |
| Grystrion.TrackerWO 1.0 | 8 | 7% | 12 |
| divineomega.TrialBot 0.003 | 4 | 4% | 19 |
| lambdaxy.TBot 0.1 | 1 | 1% | 8 |

Posture (Hadur's M records, 266 rounds): 210942 melee ticks, 72339 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 611 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 231 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 6.

Targeting waves (266 rounds): 67784 sent, 61266 reached their opponent, 9431 virtual hits (15.4% of those reached).

## Melee bench: F16

hadur117.Hadur 3.26tk against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 310 over 8 battles (38.8 per battle, most in one battle 48). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.5 | 91.8 | 196 / 280 | 1.74 | 20.9% | 47715 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26tk | 1.0 | 20.9% | 196 |
| gh.Griezel 0.5.2 | 2.3 | 15.5% | 42 |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 2.8 | 14.2% | 13 |
| techdude.forest.FlamingForest 1.1 | 4.4 | 9.9% | 20 |
| bvh.fnr.Fenrir 0.36l | 4.6 | 9.8% | 2 |
| tvv.nano.Polaris 1.2 | 6.3 | 8.3% | 4 |
| stelo.IntrinsicVolatility 1.4 | 6.8 | 7.5% | 1 |
| asd.Cthulhu 1.3 | 8.8 | 4.9% | 0 |
| repositorio.NanoStep 1.0 | 9.0 | 4.5% | 0 |
| divineomega.DivineBot 1.9.4.5 | 9.3 | 4.5% | 2 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.3 | 94.0 | 27 / 35 | 6179 |
| 2 | 1 | 71.5 | 91.7 | 25 / 35 | 5960 |
| 3 | 1 | 72.1 | 94.9 | 26 / 35 | 6039 |
| 4 | 1 | 72.9 | 96.5 | 30 / 35 | 6369 |
| 5 | 1 | 71.3 | 91.7 | 23 / 35 | 5679 |
| 6 | 1 | 71.5 | 91.1 | 23 / 35 | 5969 |
| 7 | 1 | 71.0 | 90.2 | 24 / 35 | 5789 |
| 8 | 1 | 69.4 | 84.4 | 18 / 35 | 5731 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| gh.Griezel 0.5.2 | 108 | 81% |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 43 | 95% |
| techdude.forest.FlamingForest 1.1 | 43 | 93% |
| bvh.fnr.Fenrir 0.36l | 12 | 92% |
| tvv.nano.Polaris 1.2 | 8 | 100% |
| divineomega.DivineBot 1.9.4.5 | 5 | 100% |
| stelo.IntrinsicVolatility 1.4 | 3 | 67% |
| repositorio.NanoStep 1.0 | 1 | 100% |

Hadur died in 84 of 280 rounds, at a mean tick of 1044. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| gh.Griezel 0.5.2 | 28 | 33% | 124 |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 16 | 19% | 45 |
| techdude.forest.FlamingForest 1.1 | 14 | 17% | 52 |
| bvh.fnr.Fenrir 0.36l | 12 | 14% | 28 |
| stelo.IntrinsicVolatility 1.4 | 5 | 6% | 15 |
| divineomega.DivineBot 1.9.4.5 | 4 | 5% | 9 |
| tvv.nano.Polaris 1.2 | 3 | 4% | 4 |
| repositorio.NanoStep 1.0 | 1 | 1% | 2 |
| asd.Cthulhu 1.3 | 1 | 1% | 1 |

Posture (Hadur's M records, 266 rounds): 234866 melee ticks, 94063 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 32 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 32 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 3.

Targeting waves (266 rounds): 73866 sent, 67505 reached their opponent, 11161 virtual hits (16.5% of those reached).

## Melee bench: F17

hadur117.Hadur 3.26tk against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 292 over 8 battles (36.5 per battle, most in one battle 46). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.1 | 89.9 | 195 / 280 | 1.91 | 20.5% | 48511 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26tk | 1.0 | 20.5% | 195 |
| et.Predator 1.8 | 2.5 | 13.4% | 20 |
| oog.melee.Mercutio 1.0 | 2.9 | 13.0% | 31 |
| cx.BlestPain 1.41 | 3.8 | 11.8% | 21 |
| ahf.NanoAndrew .4 | 5.0 | 10.4% | 8 |
| maribo.melee.BMV 0.1 | 6.3 | 8.9% | 1 |
| nic.Nicator 2.4 | 6.6 | 8.6% | 4 |
| edu.otg.spr.TheTeacher 1.2 | 8.4 | 5.7% | 0 |
| tex.Longbot 0.4 | 8.6 | 5.5% | 0 |
| goblin.Bender 2.4 | 10.0 | 2.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.2 | 89.5 | 25 / 35 | 5996 |
| 2 | 1 | 70.3 | 87.6 | 23 / 35 | 5846 |
| 3 | 1 | 71.6 | 90.8 | 25 / 35 | 6241 |
| 4 | 1 | 70.0 | 88.9 | 21 / 35 | 5689 |
| 5 | 1 | 72.2 | 92.1 | 28 / 35 | 6379 |
| 6 | 1 | 71.1 | 88.3 | 25 / 35 | 6123 |
| 7 | 1 | 71.5 | 92.4 | 23 / 35 | 6109 |
| 8 | 1 | 71.0 | 89.8 | 25 / 35 | 6128 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| et.Predator 1.8 | 83 | 89% |
| oog.melee.Mercutio 1.0 | 65 | 89% |
| cx.BlestPain 1.41 | 39 | 90% |
| maribo.melee.BMV 0.1 | 14 | 93% |
| ahf.NanoAndrew .4 | 9 | 100% |
| nic.Nicator 2.4 | 8 | 63% |
| edu.otg.spr.TheTeacher 1.2 | 1 | 100% |

Hadur died in 86 of 280 rounds, at a mean tick of 843. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| et.Predator 1.8 | 23 | 27% | 83 |
| cx.BlestPain 1.41 | 19 | 22% | 65 |
| oog.melee.Mercutio 1.0 | 17 | 20% | 59 |
| ahf.NanoAndrew .4 | 14 | 16% | 29 |
| nic.Nicator 2.4 | 7 | 8% | 16 |
| maribo.melee.BMV 0.1 | 3 | 3% | 18 |
| tex.Longbot 0.4 | 3 | 3% | 4 |
| edu.otg.spr.TheTeacher 1.2 | 0 | 0% | 5 |

Posture (Hadur's M records, 265 rounds): 206312 melee ticks, 120841 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 64 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 64 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 67659 sent, 61240 reached their opponent, 12053 virtual hits (19.7% of those reached).

## Melee bench: F18

hadur117.Hadur 3.26tk against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 360 over 8 battles (45.0 per battle, most in one battle 52). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.5 | 94.4 | 226 / 280 | 1.45 | 23.4% | 42160 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26tk | 1.0 | 23.4% | 226 |
| agd.Mooserwirt2 2.7 | 2.3 | 13.5% | 14 |
| uji.DBH 1.1 | 2.9 | 12.6% | 10 |
| sigterm.Sigterm 1.0 | 4.6 | 10.6% | 12 |
| spinnercat.Robovirus 2.718 | 5.6 | 9.4% | 6 |
| ratosh.Nobo 0.21 | 5.9 | 9.2% | 3 |
| kawigi.mini.Fhqwhgads 1.1 | 6.0 | 9.0% | 5 |
| stelo.WangRobot 1.0 | 8.3 | 6.3% | 4 |
| WarfaJibril.Jibril_Warfa_Andromeda 1.11 | 8.5 | 5.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.5 | 90.7 | 27 / 35 | 5107 |
| 2 | 1 | 71.8 | 95.7 | 30 / 35 | 5233 |
| 3 | 1 | 71.5 | 95.0 | 26 / 35 | 5391 |
| 4 | 1 | 72.1 | 95.0 | 28 / 35 | 5664 |
| 5 | 1 | 71.0 | 93.2 | 27 / 35 | 5028 |
| 6 | 1 | 72.3 | 97.5 | 31 / 35 | 5193 |
| 7 | 1 | 71.9 | 96.4 | 29 / 35 | 5360 |
| 8 | 1 | 70.9 | 91.4 | 28 / 35 | 5184 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| agd.Mooserwirt2 2.7 | 67 | 97% |
| uji.DBH 1.1 | 64 | 92% |
| sigterm.Sigterm 1.0 | 48 | 94% |
| spinnercat.Robovirus 2.718 | 20 | 80% |
| ratosh.Nobo 0.21 | 18 | 83% |
| kawigi.mini.Fhqwhgads 1.1 | 17 | 88% |
| stelo.WangRobot 1.0 | 11 | 91% |
| WarfaJibril.Jibril_Warfa_Andromeda 1.11 | 1 | 100% |

Hadur died in 54 of 280 rounds, at a mean tick of 837. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| uji.DBH 1.1 | 13 | 24% | 54 |
| agd.Mooserwirt2 2.7 | 12 | 22% | 72 |
| sigterm.Sigterm 1.0 | 10 | 19% | 50 |
| spinnercat.Robovirus 2.718 | 6 | 11% | 29 |
| kawigi.mini.Fhqwhgads 1.1 | 5 | 9% | 25 |
| stelo.WangRobot 1.0 | 5 | 9% | 17 |
| ratosh.Nobo 0.21 | 3 | 6% | 24 |
| WarfaJibril.Jibril_Warfa_Andromeda 1.11 | 0 | 0% | 6 |

Posture (Hadur's M records, 265 rounds): 172204 melee ticks, 75929 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 62 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 62 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 3.

Targeting waves (265 rounds): 52485 sent, 46723 reached their opponent, 9965 virtual hits (21.3% of those reached).

## Melee bench: F19

hadur117.Hadur 3.26tk against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 322 over 8 battles (40.3 per battle, most in one battle 47). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.7 | 97.3 | 258 / 280 | 1.25 | 22.7% | 52521 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26tk | 1.0 | 22.7% | 258 |
| davidalves.net.DuelistMiniMelee 1.2 | 2.0 | 14.7% | 5 |
| mld.Infinity 2.2 | 3.3 | 11.6% | 11 |
| krillr.mini.JointStrike 2.0.0 | 3.9 | 11.6% | 5 |
| erdnis.Rover 0.3 | 4.9 | 10.3% | 1 |
| patson.PatsonTestBot 1.0 | 6.5 | 7.9% | 0 |
| mbh.Mbh 0.1 | 7.0 | 7.6% | 0 |
| pac.ABC 2.1 | 7.8 | 6.7% | 0 |
| pbg.R2D2 1.0 | 8.8 | 5.8% | 0 |
| pedersen.Moron 2.0 | 10.0 | 1.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.5 | 99.7 | 34 / 35 | 6821 |
| 2 | 1 | 74.6 | 99.4 | 34 / 35 | 7024 |
| 3 | 1 | 72.6 | 94.9 | 30 / 35 | 6172 |
| 4 | 1 | 74.0 | 98.7 | 33 / 35 | 6225 |
| 5 | 1 | 73.2 | 95.2 | 31 / 35 | 6421 |
| 6 | 1 | 73.1 | 95.2 | 32 / 35 | 6425 |
| 7 | 1 | 73.6 | 95.9 | 30 / 35 | 6829 |
| 8 | 1 | 74.0 | 99.0 | 34 / 35 | 6604 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| davidalves.net.DuelistMiniMelee 1.2 | 155 | 100% |
| krillr.mini.JointStrike 2.0.0 | 35 | 100% |
| mld.Infinity 2.2 | 27 | 89% |
| erdnis.Rover 0.3 | 16 | 100% |
| patson.PatsonTestBot 1.0 | 11 | 100% |
| pac.ABC 2.1 | 7 | 100% |
| pbg.R2D2 1.0 | 7 | 100% |
| mbh.Mbh 0.1 | 3 | 100% |

Hadur died in 23 of 280 rounds, at a mean tick of 767. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| krillr.mini.JointStrike 2.0.0 | 8 | 35% | 55 |
| davidalves.net.DuelistMiniMelee 1.2 | 7 | 30% | 84 |
| mld.Infinity 2.2 | 3 | 13% | 30 |
| erdnis.Rover 0.3 | 1 | 4% | 34 |
| patson.PatsonTestBot 1.0 | 1 | 4% | 24 |
| pbg.R2D2 1.0 | 1 | 4% | 21 |
| mbh.Mbh 0.1 | 1 | 4% | 14 |
| pac.ABC 2.1 | 1 | 4% | 11 |

Posture (Hadur's M records, 265 rounds): 167302 melee ticks, 53667 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 65 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 65 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 2.

Targeting waves (265 rounds): 54621 sent, 48268 reached their opponent, 10730 virtual hits (22.2% of those reached).

## Melee bench: F20

hadur117.Hadur 3.26tk against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 249 over 8 battles (31.1 per battle, most in one battle 45). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.6 | 94.4 | 213 / 280 | 1.51 | 22.0% | 53177 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26tk | 1.0 | 22.0% | 213 |
| trm.Wrekt 1.1.6.f | 2.0 | 14.8% | 25 |
| fwb.Nine 1.0.1 | 3.5 | 11.2% | 13 |
| catcat20.Rabbit 0.001 | 3.8 | 11.1% | 20 |
| nz.jdc.nano.GridFu 1.0 | 4.8 | 10.3% | 3 |
| m3thos.mini.Eva01 0.5.5 | 6.4 | 8.4% | 2 |
| bayen.nut.Squirrel 1.615 | 7.0 | 7.1% | 4 |
| djdjdj.NanoSkunk10 1.0 | 8.4 | 5.6% | 0 |
| ntc.ControlledChaos 1.1.4 | 8.4 | 5.6% | 0 |
| sample.MyFirstJuniorRobot 1.0 | 9.9 | 3.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.5 | 96.8 | 27 / 35 | 6826 |
| 2 | 1 | 72.2 | 92.4 | 27 / 35 | 6536 |
| 3 | 1 | 73.8 | 97.5 | 29 / 35 | 7081 |
| 4 | 1 | 72.3 | 93.0 | 26 / 35 | 6479 |
| 5 | 1 | 73.3 | 97.5 | 29 / 35 | 6933 |
| 6 | 1 | 71.8 | 92.1 | 23 / 35 | 6689 |
| 7 | 1 | 72.2 | 94.6 | 27 / 35 | 6176 |
| 8 | 1 | 71.7 | 91.1 | 25 / 35 | 6457 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| trm.Wrekt 1.1.6.f | 97 | 90% |
| fwb.Nine 1.0.1 | 68 | 96% |
| catcat20.Rabbit 0.001 | 52 | 73% |
| nz.jdc.nano.GridFu 1.0 | 10 | 100% |
| m3thos.mini.Eva01 0.5.5 | 8 | 100% |
| bayen.nut.Squirrel 1.615 | 4 | 75% |
| djdjdj.NanoSkunk10 1.0 | 2 | 100% |

Hadur died in 67 of 280 rounds, at a mean tick of 1011. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| trm.Wrekt 1.1.6.f | 27 | 40% | 99 |
| catcat20.Rabbit 0.001 | 20 | 30% | 78 |
| fwb.Nine 1.0.1 | 11 | 16% | 37 |
| bayen.nut.Squirrel 1.615 | 4 | 6% | 13 |
| nz.jdc.nano.GridFu 1.0 | 2 | 3% | 26 |
| m3thos.mini.Eva01 0.5.5 | 2 | 3% | 15 |
| ntc.ControlledChaos 1.1.4 | 1 | 1% | 4 |
| djdjdj.NanoSkunk10 1.0 | 0 | 0% | 5 |
| sample.MyFirstJuniorRobot 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 264 rounds): 210299 melee ticks, 80010 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 594 ticks; 68 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 210 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 1.

Targeting waves (264 rounds): 64651 sent, 58407 reached their opponent, 12386 virtual hits (21.2% of those reached).

## Melee bench: F21

hadur117.Hadur 3.26tk against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 240 over 8 battles (30.0 per battle, most in one battle 42). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.4 | 94.7 | 217 / 280 | 1.48 | 21.6% | 49241 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26tk | 1.0 | 21.6% | 217 |
| eem.EvBot v4.6.16 | 2.0 | 16.0% | 42 |
| dummy.mini.Scimitar 1.01 | 3.1 | 13.8% | 7 |
| cf.RiO.RiOx 4.2.1 | 3.9 | 11.2% | 5 |
| eld.Hmm 1.0 | 5.4 | 8.4% | 10 |
| oa.weak.BotherBot 0.1 | 5.6 | 7.6% | 0 |
| el.JumpShoot 0.2 | 8.0 | 5.9% | 0 |
| fire219.CatBot 1.0 | 8.1 | 5.7% | 0 |
| PSW.Relentless 0.1 | 8.3 | 5.6% | 0 |
| arthord.MannyPacquiao Beta | 9.6 | 4.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.1 | 96.5 | 30 / 35 | 6151 |
| 2 | 1 | 72.5 | 94.0 | 22 / 35 | 6398 |
| 3 | 1 | 73.0 | 95.6 | 31 / 35 | 6367 |
| 4 | 1 | 72.3 | 95.6 | 29 / 35 | 5841 |
| 5 | 1 | 71.1 | 90.8 | 24 / 35 | 5910 |
| 6 | 1 | 72.0 | 93.0 | 25 / 35 | 6212 |
| 7 | 1 | 73.3 | 97.1 | 30 / 35 | 6527 |
| 8 | 1 | 71.9 | 95.2 | 26 / 35 | 5835 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.EvBot v4.6.16 | 163 | 90% |
| dummy.mini.Scimitar 1.01 | 39 | 85% |
| cf.RiO.RiOx 4.2.1 | 26 | 96% |
| eld.Hmm 1.0 | 11 | 82% |
| oa.weak.BotherBot 0.1 | 3 | 100% |

Hadur died in 64 of 280 rounds, at a mean tick of 1126. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.EvBot v4.6.16 | 34 | 53% | 146 |
| dummy.mini.Scimitar 1.01 | 12 | 19% | 62 |
| cf.RiO.RiOx 4.2.1 | 10 | 16% | 31 |
| eld.Hmm 1.0 | 4 | 6% | 26 |
| oa.weak.BotherBot 0.1 | 2 | 3% | 6 |
| PSW.Relentless 0.1 | 2 | 3% | 2 |
| arthord.MannyPacquiao Beta | 0 | 0% | 3 |
| el.JumpShoot 0.2 | 0 | 0% | 2 |

Posture (Hadur's M records, 266 rounds): 232408 melee ticks, 124432 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 73 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 73 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 1.

Targeting waves (266 rounds): 66573 sent, 60134 reached their opponent, 9461 virtual hits (15.7% of those reached).

## Melee bench: F22

hadur117.Hadur 3.26tk against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 245 over 8 battles (30.6 per battle, most in one battle 36). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.2 | 88.8 | 153 / 280 | 1.90 | 20.7% | 36493 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26tk | 1.0 | 20.7% | 153 |
| pe.SandboxDT 2.71m | 2.3 | 17.4% | 67 |
| kvk.HebusLeTroll 0.35 | 2.8 | 15.4% | 37 |
| jlm.javaDisturbance 0.59 | 4.0 | 13.2% | 14 |
| bigpete.Stewie 1.0 | 5.0 | 11.0% | 9 |
| tad.Dalek98 0.98 | 6.9 | 6.1% | 0 |
| yk.JahRoslav 1.1 | 7.0 | 6.2% | 0 |
| gg.Squaraus 0.6 | 7.4 | 5.7% | 0 |
| pbg.NinjaX 1.2 | 8.8 | 4.4% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.8 | 90.7 | 21 / 35 | 4647 |
| 2 | 1 | 69.5 | 90.7 | 22 / 35 | 4572 |
| 3 | 1 | 68.3 | 85.0 | 18 / 35 | 4378 |
| 4 | 1 | 70.0 | 89.3 | 19 / 35 | 4868 |
| 5 | 1 | 69.9 | 93.2 | 22 / 35 | 4495 |
| 6 | 1 | 68.8 | 86.1 | 17 / 35 | 4808 |
| 7 | 1 | 67.5 | 83.6 | 16 / 35 | 4215 |
| 8 | 1 | 69.6 | 91.4 | 18 / 35 | 4510 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| pe.SandboxDT 2.71m | 96 | 69% |
| kvk.HebusLeTroll 0.35 | 59 | 73% |
| jlm.javaDisturbance 0.59 | 42 | 81% |
| bigpete.Stewie 1.0 | 10 | 80% |
| yk.JahRoslav 1.1 | 2 | 100% |

Hadur died in 127 of 280 rounds, at a mean tick of 953. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pe.SandboxDT 2.71m | 51 | 40% | 117 |
| kvk.HebusLeTroll 0.35 | 37 | 29% | 70 |
| jlm.javaDisturbance 0.59 | 29 | 23% | 64 |
| bigpete.Stewie 1.0 | 6 | 5% | 17 |
| yk.JahRoslav 1.1 | 2 | 2% | 5 |
| tad.Dalek98 0.98 | 2 | 2% | 4 |
| pbg.NinjaX 1.2 | 0 | 0% | 1 |

Posture (Hadur's M records, 266 rounds): 205595 melee ticks, 79802 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 39 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 39 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 1.

Targeting waves (266 rounds): 59332 sent, 53793 reached their opponent, 6999 virtual hits (13.0% of those reached).

## Melee bench: F23

hadur117.Hadur 3.26tk against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 256 over 8 battles (32.0 per battle, most in one battle 46). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.9 | 97.6 | 252 / 280 | 1.22 | 22.7% | 53668 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26tk | 1.0 | 22.7% | 252 |
| pe.SandboxLump 1.52 | 2.0 | 15.9% | 17 |
| cre.Karolos 0.32 | 3.0 | 13.4% | 6 |
| stelo.AreaTargetingBot 1.1 | 4.8 | 9.7% | 3 |
| stelo.RamTrackSurfer 1.2 | 4.9 | 9.4% | 2 |
| cw.megas.Blade 0.8 | 5.8 | 8.8% | 0 |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 6.6 | 8.1% | 0 |
| sample.Walls 1.0 | 8.0 | 6.9% | 0 |
| rrh.Iwillfindyou 2.0 | 9.0 | 3.3% | 0 |
| cli.WasteOfAmmo 1.0 | 10.0 | 1.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.1 | 98.4 | 31 / 35 | 6822 |
| 2 | 1 | 73.1 | 95.9 | 31 / 35 | 6178 |
| 3 | 1 | 74.1 | 98.1 | 33 / 35 | 6704 |
| 4 | 1 | 74.4 | 99.4 | 33 / 35 | 6835 |
| 5 | 1 | 74.1 | 97.5 | 32 / 35 | 6911 |
| 6 | 1 | 73.4 | 95.6 | 29 / 35 | 6956 |
| 7 | 1 | 73.9 | 97.1 | 30 / 35 | 6805 |
| 8 | 1 | 74.0 | 98.7 | 33 / 35 | 6457 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| pe.SandboxLump 1.52 | 160 | 93% |
| cre.Karolos 0.32 | 64 | 98% |
| stelo.RamTrackSurfer 1.2 | 16 | 88% |
| stelo.AreaTargetingBot 1.1 | 13 | 100% |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 6 | 100% |
| cw.megas.Blade 0.8 | 4 | 100% |
| sample.Walls 1.0 | 2 | 100% |
| rrh.Iwillfindyou 2.0 | 1 | 100% |

Hadur died in 28 of 280 rounds, at a mean tick of 833. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pe.SandboxLump 1.52 | 16 | 57% | 141 |
| cre.Karolos 0.32 | 6 | 21% | 54 |
| stelo.RamTrackSurfer 1.2 | 4 | 14% | 34 |
| stelo.AreaTargetingBot 1.1 | 2 | 7% | 18 |
| cw.megas.Blade 0.8 | 0 | 0% | 14 |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 0 | 0% | 12 |
| sample.Walls 1.0 | 0 | 0% | 2 |
| rrh.Iwillfindyou 2.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 264 rounds): 154853 melee ticks, 71259 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 87 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 42 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 2.

Targeting waves (264 rounds): 48541 sent, 42028 reached their opponent, 11815 virtual hits (28.1% of those reached).

## Melee bench: F24

hadur117.Hadur 3.26tk against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 233 over 8 battles (29.1 per battle, most in one battle 36). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.5 | 84.9 | 144 / 280 | 2.36 | 18.0% | 36025 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26tk | 1.0 | 18.0% | 144 |
| rz.GlowBlowMelee 1.4 | 2.1 | 14.3% | 58 |
| florent.XSeries.X2 0.12 | 3.3 | 13.3% | 31 |
| davidalves.Phoenix 0.54 | 4.3 | 11.9% | 30 |
| pedersen.Ugluk 1.1.1 | 4.5 | 11.5% | 13 |
| oog.melee.Corsair 1.0 | 5.9 | 9.7% | 3 |
| stelo.SoJNanoMelee 1.1 | 7.6 | 6.1% | 2 |
| lunchie.Lunchbox 0.93 | 8.1 | 5.6% | 0 |
| as.FrankTheTank 1.3 | 8.5 | 5.3% | 0 |
| evd.X1 0.01 | 9.8 | 4.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 65.1 | 80.3 | 13 / 35 | 4018 |
| 2 | 1 | 68.7 | 88.6 | 21 / 35 | 4705 |
| 3 | 1 | 67.2 | 82.9 | 17 / 35 | 4584 |
| 4 | 1 | 67.4 | 84.1 | 18 / 35 | 4552 |
| 5 | 1 | 67.5 | 84.8 | 17 / 35 | 4380 |
| 6 | 1 | 67.7 | 84.8 | 19 / 35 | 4648 |
| 7 | 1 | 69.4 | 91.1 | 22 / 35 | 4570 |
| 8 | 1 | 67.4 | 82.5 | 17 / 35 | 4568 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rz.GlowBlowMelee 1.4 | 64 | 72% |
| davidalves.Phoenix 0.54 | 41 | 68% |
| pedersen.Ugluk 1.1.1 | 34 | 94% |
| florent.XSeries.X2 0.12 | 28 | 82% |
| oog.melee.Corsair 1.0 | 12 | 92% |
| stelo.SoJNanoMelee 1.1 | 4 | 100% |

Hadur died in 137 of 280 rounds, at a mean tick of 759. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rz.GlowBlowMelee 1.4 | 44 | 32% | 89 |
| florent.XSeries.X2 0.12 | 33 | 24% | 68 |
| davidalves.Phoenix 0.54 | 24 | 18% | 41 |
| pedersen.Ugluk 1.1.1 | 14 | 10% | 34 |
| oog.melee.Corsair 1.0 | 12 | 9% | 30 |
| lunchie.Lunchbox 0.93 | 4 | 3% | 6 |
| evd.X1 0.01 | 3 | 2% | 4 |
| as.FrankTheTank 1.3 | 2 | 1% | 7 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 266 rounds): 179286 melee ticks, 71292 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 55 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 55 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 58166 sent, 51489 reached their opponent, 8887 virtual hits (17.3% of those reached).

## Melee bench: F25

hadur117.Hadur 3.26tk against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 292 over 8 battles (36.5 per battle, most in one battle 44). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.9 | 87.7 | 198 / 280 | 2.11 | 19.2% | 35435 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26tk | 1.0 | 19.2% | 198 |
| voidious.mini.BrokenSword 2.0.3 | 2.3 | 13.4% | 16 |
| voidious.micro.BlitzBat 1.05 | 3.0 | 12.6% | 22 |
| jdw.Hurricane 1.4 | 3.8 | 11.5% | 27 |
| gre.svman4.Morfeas 1.4.1 | 5.6 | 9.0% | 6 |
| ds.Oo 2.2 | 5.6 | 8.8% | 6 |
| awesomeness.Elite 1.0 | 7.3 | 7.4% | 2 |
| gjr.Cephalosporin 0.1 | 8.3 | 6.7% | 3 |
| adt.Ar2 1.1 | 8.4 | 6.8% | 1 |
| amk.ChumbaMini 0.2 | 9.9 | 4.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.2 | 85.7 | 26 / 35 | 4121 |
| 2 | 1 | 70.3 | 91.7 | 29 / 35 | 4682 |
| 3 | 1 | 66.7 | 82.5 | 19 / 35 | 4145 |
| 4 | 1 | 70.4 | 91.7 | 27 / 35 | 4910 |
| 5 | 1 | 70.3 | 92.1 | 26 / 35 | 4721 |
| 6 | 1 | 68.9 | 87.0 | 25 / 35 | 4357 |
| 7 | 1 | 68.3 | 87.6 | 23 / 35 | 4129 |
| 8 | 1 | 67.7 | 82.9 | 23 / 35 | 4370 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| voidious.mini.BrokenSword 2.0.3 | 64 | 97% |
| voidious.micro.BlitzBat 1.05 | 58 | 98% |
| jdw.Hurricane 1.4 | 36 | 86% |
| ds.Oo 2.2 | 20 | 95% |
| awesomeness.Elite 1.0 | 10 | 90% |
| gre.svman4.Morfeas 1.4.1 | 9 | 78% |
| adt.Ar2 1.1 | 8 | 100% |
| gjr.Cephalosporin 0.1 | 4 | 75% |
| amk.ChumbaMini 0.2 | 2 | 100% |

Hadur died in 83 of 280 rounds, at a mean tick of 565. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| voidious.mini.BrokenSword 2.0.3 | 16 | 19% | 59 |
| jdw.Hurricane 1.4 | 16 | 19% | 47 |
| voidious.micro.BlitzBat 1.05 | 12 | 14% | 57 |
| adt.Ar2 1.1 | 12 | 14% | 21 |
| ds.Oo 2.2 | 10 | 12% | 29 |
| gre.svman4.Morfeas 1.4.1 | 8 | 10% | 27 |
| awesomeness.Elite 1.0 | 6 | 7% | 20 |
| gjr.Cephalosporin 0.1 | 1 | 1% | 15 |
| amk.ChumbaMini 0.2 | 1 | 1% | 3 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 268 rounds): 160443 melee ticks, 37157 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 53 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (268 rounds): longest scan gap while four or more were alive 53 ticks (268 rounds over 8); rounds whose longest gap at any count was over 8: 268; robots dropped as dead without a death event: 1.

Targeting waves (268 rounds): 57248 sent, 50752 reached their opponent, 8288 virtual hits (16.3% of those reached).

## Melee bench: F26

hadur117.Hadur 3.26tk against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 329 over 8 battles (41.1 per battle, most in one battle 47). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.2 | 94.7 | 216 / 280 | 1.48 | 22.1% | 55863 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26tk | 1.0 | 22.1% | 216 |
| ak.Fermat 2.0 | 2.0 | 14.5% | 27 |
| lrem.Spectre 0.4.4 | 3.5 | 12.2% | 15 |
| shu.nitro.LENIN .T34 | 3.6 | 12.2% | 17 |
| js.PinBall 1.6 | 4.9 | 10.8% | 1 |
| jaybot.adv.bots.JayBot 2.0 | 6.0 | 9.1% | 3 |
| gh.mini.GrubbmOne 1.0 | 7.3 | 7.8% | 0 |
| fullsail.LaxativeTeaTwo 1.0 | 7.8 | 6.5% | 2 |
| sample.SpinBot 1.0 | 9.0 | 3.7% | 0 |
| logiblocs.SittingDroid 1.0 | 10.0 | 1.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.9 | 94.0 | 27 / 35 | 6848 |
| 2 | 1 | 74.4 | 96.8 | 30 / 35 | 7342 |
| 3 | 1 | 71.9 | 92.4 | 22 / 35 | 6381 |
| 4 | 1 | 73.2 | 95.9 | 29 / 35 | 6737 |
| 5 | 1 | 73.4 | 95.2 | 26 / 35 | 7246 |
| 6 | 1 | 74.3 | 96.2 | 30 / 35 | 7555 |
| 7 | 1 | 71.8 | 91.4 | 23 / 35 | 6622 |
| 8 | 1 | 74.0 | 95.9 | 29 / 35 | 7132 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| ak.Fermat 2.0 | 98 | 85% |
| shu.nitro.LENIN .T34 | 57 | 89% |
| lrem.Spectre 0.4.4 | 55 | 87% |
| js.PinBall 1.6 | 16 | 100% |
| jaybot.adv.bots.JayBot 2.0 | 13 | 100% |
| fullsail.LaxativeTeaTwo 1.0 | 4 | 100% |
| gh.mini.GrubbmOne 1.0 | 1 | 100% |

Hadur died in 65 of 280 rounds, at a mean tick of 955. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| ak.Fermat 2.0 | 25 | 38% | 104 |
| shu.nitro.LENIN .T34 | 16 | 25% | 70 |
| lrem.Spectre 0.4.4 | 11 | 17% | 59 |
| js.PinBall 1.6 | 4 | 6% | 21 |
| jaybot.adv.bots.JayBot 2.0 | 4 | 6% | 16 |
| fullsail.LaxativeTeaTwo 1.0 | 3 | 5% | 6 |
| gh.mini.GrubbmOne 1.0 | 1 | 2% | 3 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 265 rounds): 201262 melee ticks, 74714 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 32 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 32 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 1.

Targeting waves (265 rounds): 63604 sent, 57144 reached their opponent, 13183 virtual hits (23.1% of those reached).

## Melee bench: F27

hadur117.Hadur 3.26tk against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 294 over 8 battles (36.8 per battle, most in one battle 43). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.5 | 83.1 | 192 / 280 | 2.52 | 19.3% | 44951 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26tk | 1.3 | 19.3% | 192 |
| mk.Alpha 0.2.1 | 2.3 | 13.9% | 51 |
| EH.Eagle 1.0.6 | 3.1 | 10.9% | 10 |
| sheldor.melee.nano.TestMelee 0.1 | 4.6 | 9.6% | 7 |
| techdude.kombat.FlamingKombat 1.5 | 5.5 | 9.2% | 4 |
| wee.Gem 1.8.4 | 6.3 | 9.3% | 15 |
| throxbot.ThroxBot 0.1 | 6.5 | 8.3% | 1 |
| joe.ADinosaur 1.0 | 7.6 | 8.1% | 0 |
| caimano.Furia_Ceca 0.22 | 8.3 | 6.8% | 0 |
| cs.Grudge 1.0 | 9.6 | 4.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.8 | 97.1 | 30 / 35 | 5556 |
| 2 | 1 | 72.6 | 97.1 | 32 / 35 | 5982 |
| 3 | 1 | 67.0 | 74.0 | 17 / 35 | 5811 |
| 4 | 1 | 70.7 | 88.9 | 26 / 35 | 5945 |
| 5 | 1 | 64.6 | 66.0 | 18 / 35 | 5482 |
| 6 | 1 | 72.4 | 96.5 | 32 / 35 | 5767 |
| 7 | 1 | 71.8 | 96.2 | 29 / 35 | 5676 |
| 8 | 3 | 56.9 | 48.9 | 8 / 35 | 4732 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| mk.Alpha 0.2.1 | 119 | 89% |
| EH.Eagle 1.0.6 | 35 | 97% |
| techdude.kombat.FlamingKombat 1.5 | 15 | 93% |
| sheldor.melee.nano.TestMelee 0.1 | 12 | 100% |
| throxbot.ThroxBot 0.1 | 8 | 88% |
| wee.Gem 1.8.4 | 8 | 100% |
| joe.ADinosaur 1.0 | 7 | 100% |
| caimano.Furia_Ceca 0.22 | 4 | 100% |

Hadur died in 88 of 280 rounds, at a mean tick of 489. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| mk.Alpha 0.2.1 | 28 | 32% | 105 |
| cs.Grudge 1.0 | 25 | 28% | 26 |
| EH.Eagle 1.0.6 | 8 | 9% | 48 |
| sheldor.melee.nano.TestMelee 0.1 | 8 | 9% | 27 |
| throxbot.ThroxBot 0.1 | 6 | 7% | 19 |
| techdude.kombat.FlamingKombat 1.5 | 6 | 7% | 18 |
| wee.Gem 1.8.4 | 3 | 3% | 13 |
| joe.ADinosaur 1.0 | 2 | 2% | 15 |
| caimano.Furia_Ceca 0.22 | 2 | 2% | 9 |

Posture (Hadur's M records, 266 rounds): 155368 melee ticks, 46985 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 49 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 49 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 50961 sent, 44755 reached their opponent, 11069 virtual hits (24.7% of those reached).

## Melee bench: F28

hadur117.Hadur 3.26tk against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 283 over 8 battles (35.4 per battle, most in one battle 45). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.1 | 91.3 | 198 / 280 | 1.79 | 19.3% | 34038 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26tk | 1.0 | 19.3% | 198 |
| kid.test.NightFox .2 | 2.0 | 14.8% | 35 |
| uji.Antique 1.0 | 3.8 | 11.5% | 18 |
| qohnil.blot.BlotBot 3.61 | 3.8 | 11.1% | 17 |
| pfvicm.Sobieski 7.2.3b | 4.5 | 10.5% | 4 |
| ahr.ice.Ice 1.0.2 | 6.1 | 8.3% | 4 |
| amk.ChumbaWumba 0.3 | 7.3 | 7.0% | 1 |
| matt.advanced.Katana 1.0 | 7.6 | 6.8% | 2 |
| stelo.PianistNano 1.2 | 9.4 | 5.3% | 1 |
| stelo.Lifestealer 1.0 | 9.6 | 5.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.9 | 92.7 | 28 / 35 | 4458 |
| 2 | 1 | 68.3 | 87.9 | 25 / 35 | 4017 |
| 3 | 1 | 70.3 | 94.9 | 26 / 35 | 4589 |
| 4 | 1 | 65.7 | 82.9 | 16 / 35 | 3717 |
| 5 | 1 | 71.2 | 98.1 | 31 / 35 | 4496 |
| 6 | 1 | 68.1 | 88.6 | 20 / 35 | 4253 |
| 7 | 1 | 69.3 | 91.7 | 25 / 35 | 4163 |
| 8 | 1 | 69.6 | 93.3 | 27 / 35 | 4345 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kid.test.NightFox .2 | 100 | 85% |
| uji.Antique 1.0 | 70 | 91% |
| qohnil.blot.BlotBot 3.61 | 22 | 73% |
| pfvicm.Sobieski 7.2.3b | 14 | 93% |
| ahr.ice.Ice 1.0.2 | 12 | 83% |
| amk.ChumbaWumba 0.3 | 7 | 100% |
| matt.advanced.Katana 1.0 | 3 | 67% |
| stelo.PianistNano 1.2 | 1 | 100% |

Hadur died in 85 of 280 rounds, at a mean tick of 754. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kid.test.NightFox .2 | 30 | 35% | 71 |
| uji.Antique 1.0 | 18 | 21% | 71 |
| pfvicm.Sobieski 7.2.3b | 13 | 15% | 28 |
| qohnil.blot.BlotBot 3.61 | 11 | 13% | 45 |
| ahr.ice.Ice 1.0.2 | 5 | 6% | 21 |
| amk.ChumbaWumba 0.3 | 5 | 6% | 13 |
| matt.advanced.Katana 1.0 | 2 | 2% | 14 |
| stelo.Lifestealer 1.0 | 1 | 1% | 6 |
| stelo.PianistNano 1.2 | 0 | 0% | 5 |

Posture (Hadur's M records, 265 rounds): 170232 melee ticks, 52933 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 42 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 42 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 55880 sent, 49357 reached their opponent, 6726 virtual hits (13.6% of those reached).

## Melee bench: F29

hadur117.Hadur 3.26tk against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 298 over 8 battles (37.3 per battle, most in one battle 43). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.1 | 90.6 | 192 / 280 | 1.84 | 20.5% | 41836 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26tk | 1.0 | 20.5% | 192 |
| zyx.mega.YersiniaPestis 3.1 | 2.4 | 14.4% | 34 |
| deewiant.Anomaly 0.2 | 2.8 | 14.2% | 30 |
| myl.micro.Troodon 1.10 | 3.9 | 12.5% | 10 |
| jok.PheonixM 0.1.2 | 5.0 | 10.4% | 9 |
| ph.melee.ArcherME 0.3 | 6.0 | 8.3% | 0 |
| fullsail.TimbotNoPrediction 1.0 | 7.3 | 6.0% | 0 |
| DBall.Anarchy 0.1 | 8.0 | 5.3% | 3 |
| ap.Frederick 1.1 | 9.4 | 4.3% | 1 |
| jangs.ns51 1.0 | 9.4 | 4.2% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.2 | 86.3 | 18 / 35 | 4906 |
| 2 | 1 | 71.3 | 90.5 | 24 / 35 | 5389 |
| 3 | 1 | 70.3 | 85.4 | 23 / 35 | 5371 |
| 4 | 1 | 72.5 | 95.2 | 25 / 35 | 5660 |
| 5 | 1 | 70.5 | 88.3 | 26 / 35 | 4941 |
| 6 | 1 | 73.0 | 95.9 | 27 / 35 | 5856 |
| 7 | 1 | 71.4 | 93.3 | 26 / 35 | 4919 |
| 8 | 1 | 70.6 | 90.2 | 23 / 35 | 4794 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| deewiant.Anomaly 0.2 | 95 | 88% |
| zyx.mega.YersiniaPestis 3.1 | 70 | 79% |
| myl.micro.Troodon 1.10 | 32 | 100% |
| jok.PheonixM 0.1.2 | 20 | 75% |
| DBall.Anarchy 0.1 | 3 | 67% |
| ap.Frederick 1.1 | 2 | 100% |
| ph.melee.ArcherME 0.3 | 2 | 100% |

Hadur died in 89 of 280 rounds, at a mean tick of 889. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| zyx.mega.YersiniaPestis 3.1 | 31 | 35% | 91 |
| deewiant.Anomaly 0.2 | 26 | 29% | 102 |
| jok.PheonixM 0.1.2 | 16 | 18% | 28 |
| myl.micro.Troodon 1.10 | 10 | 11% | 40 |
| DBall.Anarchy 0.1 | 2 | 2% | 7 |
| fullsail.TimbotNoPrediction 1.0 | 2 | 2% | 3 |
| jangs.ns51 1.0 | 2 | 2% | 3 |
| ph.melee.ArcherME 0.3 | 0 | 0% | 4 |

Posture (Hadur's M records, 268 rounds): 214050 melee ticks, 108152 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 49 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (268 rounds): longest scan gap while four or more were alive 49 ticks (268 rounds over 8); rounds whose longest gap at any count was over 8: 268; robots dropped as dead without a death event: 0.

Targeting waves (268 rounds): 68642 sent, 62245 reached their opponent, 9189 virtual hits (14.8% of those reached).

## Melee bench: F30

hadur117.Hadur 3.26tk against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 276 over 8 battles (34.5 per battle, most in one battle 39). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.4 | 80.5 | 121 / 280 | 2.56 | 18.8% | 35172 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26tk | 1.0 | 18.8% | 121 |
| darkcanuck.B26354 1.06 | 2.5 | 15.2% | 62 |
| stelo.PastFuture 2.3.2 | 3.3 | 14.6% | 41 |
| oog.melee.Capulet 1.2 | 3.3 | 14.4% | 39 |
| intruder.PrairieWolf 2.61 | 5.6 | 9.6% | 6 |
| tripphippy.Alice 1.1 | 5.9 | 9.6% | 6 |
| ntc.Opposite 1.5 | 7.3 | 7.7% | 0 |
| fowl3628800.LightningBolt 2.6.0 | 7.3 | 7.2% | 5 |
| GarmBox.Anger 1.0 | 9.0 | 2.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 66.9 | 84.3 | 17 / 35 | 4124 |
| 2 | 1 | 65.3 | 79.3 | 13 / 35 | 4041 |
| 3 | 1 | 68.0 | 81.8 | 17 / 35 | 4915 |
| 4 | 1 | 65.0 | 75.7 | 12 / 35 | 4253 |
| 5 | 1 | 65.7 | 78.6 | 15 / 35 | 4406 |
| 6 | 1 | 67.7 | 82.9 | 18 / 35 | 4801 |
| 7 | 1 | 65.3 | 78.9 | 13 / 35 | 4038 |
| 8 | 1 | 67.6 | 82.9 | 16 / 35 | 4594 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| darkcanuck.B26354 1.06 | 51 | 65% |
| oog.melee.Capulet 1.2 | 45 | 78% |
| stelo.PastFuture 2.3.2 | 36 | 69% |
| tripphippy.Alice 1.1 | 13 | 100% |
| intruder.PrairieWolf 2.61 | 10 | 90% |
| fowl3628800.LightningBolt 2.6.0 | 5 | 60% |
| ntc.Opposite 1.5 | 3 | 100% |

Hadur died in 160 of 280 rounds, at a mean tick of 873. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| darkcanuck.B26354 1.06 | 58 | 36% | 91 |
| oog.melee.Capulet 1.2 | 35 | 22% | 66 |
| stelo.PastFuture 2.3.2 | 34 | 21% | 63 |
| fowl3628800.LightningBolt 2.6.0 | 11 | 7% | 14 |
| tripphippy.Alice 1.1 | 10 | 6% | 18 |
| ntc.Opposite 1.5 | 7 | 4% | 12 |
| intruder.PrairieWolf 2.61 | 5 | 3% | 15 |
| GarmBox.Anger 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 268 rounds): 205121 melee ticks, 69389 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 48 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (268 rounds): longest scan gap while four or more were alive 48 ticks (268 rounds over 8); rounds whose longest gap at any count was over 8: 268; robots dropped as dead without a death event: 1.

Targeting waves (268 rounds): 60066 sent, 54175 reached their opponent, 9193 virtual hits (17.0% of those reached).

## Melee bench: F31

hadur117.Hadur 3.26tk against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 284 over 8 battles (35.5 per battle, most in one battle 42). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.5 | 83.1 | 115 / 280 | 2.52 | 17.1% | 32815 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26tk | 1.5 | 17.1% | 115 |
| abc.Shadow 3.84i | 1.5 | 17.3% | 101 |
| gh.mini.Griezel 0.2 | 3.1 | 13.2% | 42 |
| d414.nano.Quantum 1.0.0 | 4.1 | 11.2% | 3 |
| spinnercat.micro.Tyger 0.1 | 4.8 | 10.8% | 12 |
| gh.nano.Grofvuil 0.2 | 6.0 | 8.7% | 3 |
| timmit.nano.TimDog 0.33 | 7.4 | 6.3% | 0 |
| fm.mammillarias 1.3 | 8.3 | 5.5% | 1 |
| tlp.ThreeLeggedPig 1 | 9.0 | 5.0% | 2 |
| Gecko.ultimateGeckoBot 1.0 | 9.4 | 4.9% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 66.6 | 81.9 | 16 / 35 | 4154 |
| 2 | 2 | 65.8 | 80.3 | 14 / 35 | 4035 |
| 3 | 2 | 66.1 | 84.1 | 12 / 35 | 3851 |
| 4 | 1 | 68.1 | 87.3 | 18 / 35 | 4231 |
| 5 | 1 | 68.3 | 87.3 | 19 / 35 | 4299 |
| 6 | 2 | 65.6 | 79.4 | 14 / 35 | 4005 |
| 7 | 1 | 66.3 | 82.9 | 13 / 35 | 4150 |
| 8 | 2 | 65.6 | 81.9 | 9 / 35 | 4090 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| abc.Shadow 3.84i | 88 | 57% |
| gh.mini.Griezel 0.2 | 46 | 76% |
| d414.nano.Quantum 1.0.0 | 18 | 94% |
| spinnercat.micro.Tyger 0.1 | 11 | 91% |
| tlp.ThreeLeggedPig 1 | 2 | 50% |
| timmit.nano.TimDog 0.33 | 2 | 100% |

Hadur died in 165 of 280 rounds, at a mean tick of 820. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| abc.Shadow 3.84i | 61 | 37% | 114 |
| gh.mini.Griezel 0.2 | 43 | 26% | 77 |
| d414.nano.Quantum 1.0.0 | 17 | 10% | 30 |
| spinnercat.micro.Tyger 0.1 | 17 | 10% | 22 |
| gh.nano.Grofvuil 0.2 | 14 | 8% | 18 |
| timmit.nano.TimDog 0.33 | 4 | 2% | 6 |
| Gecko.ultimateGeckoBot 1.0 | 4 | 2% | 5 |
| fm.mammillarias 1.3 | 4 | 2% | 4 |
| tlp.ThreeLeggedPig 1 | 1 | 1% | 3 |

Posture (Hadur's M records, 264 rounds): 194619 melee ticks, 63859 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 74 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 74 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 2.

Targeting waves (264 rounds): 62115 sent, 55405 reached their opponent, 8599 virtual hits (15.5% of those reached).

## Melee bench: F32

hadur117.Hadur 3.26tk against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 307 over 8 battles (38.4 per battle, most in one battle 48). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.9 | 90.4 | 201 / 280 | 1.86 | 19.3% | 38376 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26tk | 1.0 | 19.3% | 201 |
| kawigi.sbf.FloodHT 0.9.2 | 2.1 | 14.1% | 31 |
| apc.botM 3.0 | 3.1 | 11.9% | 23 |
| lxx.ConceptA 0.8 | 4.1 | 10.3% | 5 |
| vjik.UnViolation 1.1 | 4.9 | 9.4% | 4 |
| bayen.UbaMicro 1.4 | 5.9 | 8.8% | 4 |
| panzer.Panzer 0.2 | 7.3 | 7.7% | 2 |
| yk.JahMicro 1.0 | 8.1 | 6.9% | 5 |
| conscience.Electron 1.3g | 8.8 | 6.5% | 0 |
| donjezza.Jezza 1.0 | 9.8 | 5.1% | 5 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 67.4 | 86.3 | 21 / 35 | 4495 |
| 2 | 1 | 66.2 | 83.8 | 18 / 35 | 4493 |
| 3 | 1 | 69.2 | 92.1 | 27 / 35 | 4756 |
| 4 | 1 | 71.0 | 95.2 | 30 / 35 | 5249 |
| 5 | 1 | 69.8 | 92.1 | 27 / 35 | 4913 |
| 6 | 1 | 66.9 | 87.0 | 19 / 35 | 4353 |
| 7 | 1 | 70.5 | 93.7 | 30 / 35 | 5076 |
| 8 | 1 | 70.0 | 93.0 | 29 / 35 | 5041 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kawigi.sbf.FloodHT 0.9.2 | 111 | 86% |
| apc.botM 3.0 | 50 | 88% |
| lxx.ConceptA 0.8 | 23 | 91% |
| vjik.UnViolation 1.1 | 17 | 88% |
| yk.JahMicro 1.0 | 11 | 73% |
| donjezza.Jezza 1.0 | 8 | 75% |
| panzer.Panzer 0.2 | 7 | 86% |
| bayen.UbaMicro 1.4 | 4 | 100% |
| conscience.Electron 1.3g | 2 | 100% |

Hadur died in 79 of 280 rounds, at a mean tick of 703. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kawigi.sbf.FloodHT 0.9.2 | 23 | 29% | 120 |
| lxx.ConceptA 0.8 | 14 | 18% | 28 |
| bayen.UbaMicro 1.4 | 12 | 15% | 18 |
| apc.botM 3.0 | 9 | 11% | 48 |
| panzer.Panzer 0.2 | 6 | 8% | 10 |
| conscience.Electron 1.3g | 5 | 6% | 12 |
| vjik.UnViolation 1.1 | 4 | 5% | 26 |
| yk.JahMicro 1.0 | 4 | 5% | 11 |
| donjezza.Jezza 1.0 | 2 | 3% | 6 |

Posture (Hadur's M records, 264 rounds): 158908 melee ticks, 79598 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 48 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 48 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 53467 sent, 46910 reached their opponent, 8118 virtual hits (17.3% of those reached).

## Melee bench: F33

hadur117.Hadur 3.26tk against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 333 over 8 battles (41.6 per battle, most in one battle 56). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.5 | 90.1 | 179 / 280 | 1.89 | 20.1% | 41997 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26tk | 1.0 | 20.1% | 179 |
| maribo.Quester 0.3 | 2.0 | 15.7% | 41 |
| sheldor.melee.nano.NaturalScience 1.2.1 | 3.1 | 12.5% | 31 |
| gre.svman4.Leonidas 1.3.2 | 4.1 | 11.3% | 8 |
| labg.Cataclysm 2.05 | 4.9 | 9.9% | 10 |
| baal.nano.N 1.42 | 6.3 | 8.9% | 4 |
| kinsen.melee.Angsaichmophobia 1.8c | 6.6 | 8.4% | 7 |
| zyx.micro.Ant 1.1 | 8.4 | 5.2% | 0 |
| sanja.First 0.1 | 8.8 | 4.7% | 0 |
| com.blogspot.malinkody.DestrobotMalin 1.0 | 9.9 | 3.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.2 | 88.9 | 23 / 35 | 4987 |
| 2 | 1 | 69.8 | 90.8 | 20 / 35 | 5012 |
| 3 | 1 | 69.6 | 88.3 | 18 / 35 | 5165 |
| 4 | 1 | 70.3 | 90.5 | 22 / 35 | 5163 |
| 5 | 1 | 69.9 | 87.6 | 20 / 35 | 4981 |
| 6 | 1 | 71.5 | 90.5 | 26 / 35 | 5662 |
| 7 | 1 | 70.5 | 89.2 | 22 / 35 | 5481 |
| 8 | 1 | 72.3 | 94.9 | 28 / 35 | 5546 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| maribo.Quester 0.3 | 85 | 85% |
| sheldor.melee.nano.NaturalScience 1.2.1 | 46 | 80% |
| gre.svman4.Leonidas 1.3.2 | 44 | 98% |
| labg.Cataclysm 2.05 | 16 | 94% |
| kinsen.melee.Angsaichmophobia 1.8c | 9 | 78% |
| baal.nano.N 1.42 | 5 | 80% |
| sanja.First 0.1 | 1 | 100% |

Hadur died in 103 of 280 rounds, at a mean tick of 948. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| maribo.Quester 0.3 | 40 | 39% | 98 |
| gre.svman4.Leonidas 1.3.2 | 19 | 18% | 45 |
| sheldor.melee.nano.NaturalScience 1.2.1 | 16 | 16% | 65 |
| kinsen.melee.Angsaichmophobia 1.8c | 12 | 12% | 20 |
| labg.Cataclysm 2.05 | 10 | 10% | 29 |
| baal.nano.N 1.42 | 4 | 4% | 15 |
| zyx.micro.Ant 1.1 | 2 | 2% | 4 |
| sanja.First 0.1 | 0 | 0% | 3 |

Posture (Hadur's M records, 264 rounds): 220133 melee ticks, 78522 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 73 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 73 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 1.

Targeting waves (264 rounds): 69443 sent, 62997 reached their opponent, 8752 virtual hits (13.9% of those reached).

## Melee bench: F34

hadur117.Hadur 3.26tk against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 245 over 8 battles (30.6 per battle, most in one battle 36). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.6 | 89.6 | 158 / 280 | 1.94 | 19.6% | 44829 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26tk | 1.0 | 19.6% | 158 |
| stelo.Spread 0.9 | 2.4 | 16.0% | 72 |
| kid.Gladiator .7.2 | 2.6 | 16.0% | 36 |
| jcs.Seth 1.8 | 4.1 | 11.3% | 13 |
| tcf.Reach 3 | 5.1 | 9.9% | 1 |
| cli.Dancer 1.1 | 5.8 | 9.1% | 0 |
| ratosh.Wesco 1.4 | 7.0 | 7.3% | 1 |
| amk.Punbot.Punbot 0.01 | 8.0 | 4.7% | 0 |
| sample.VelociRobot 1.0 | 9.3 | 3.4% | 0 |
| sample.RamFire 1.0 | 9.8 | 2.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.2 | 85.1 | 16 / 35 | 5336 |
| 2 | 1 | 71.8 | 92.7 | 21 / 35 | 6176 |
| 3 | 1 | 71.8 | 93.0 | 24 / 35 | 5950 |
| 4 | 1 | 71.2 | 91.1 | 21 / 35 | 5795 |
| 5 | 1 | 67.9 | 83.2 | 16 / 35 | 4754 |
| 6 | 1 | 71.5 | 92.7 | 21 / 35 | 5632 |
| 7 | 1 | 70.6 | 89.8 | 21 / 35 | 5548 |
| 8 | 1 | 70.5 | 88.9 | 18 / 35 | 5638 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| stelo.Spread 0.9 | 90 | 67% |
| kid.Gladiator .7.2 | 82 | 80% |
| jcs.Seth 1.8 | 21 | 71% |
| ratosh.Wesco 1.4 | 7 | 100% |
| tcf.Reach 3 | 6 | 100% |
| cli.Dancer 1.1 | 4 | 100% |

Hadur died in 123 of 280 rounds, at a mean tick of 1024. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| stelo.Spread 0.9 | 50 | 41% | 118 |
| kid.Gladiator .7.2 | 46 | 37% | 93 |
| jcs.Seth 1.8 | 15 | 12% | 33 |
| tcf.Reach 3 | 6 | 5% | 16 |
| ratosh.Wesco 1.4 | 3 | 2% | 11 |
| cli.Dancer 1.1 | 1 | 1% | 6 |
| sample.VelociRobot 1.0 | 1 | 1% | 2 |
| amk.Punbot.Punbot 0.01 | 0 | 0% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 264 rounds): 220693 melee ticks, 97282 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 56 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 56 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 66955 sent, 60508 reached their opponent, 9898 virtual hits (16.4% of those reached).

## Melee bench: F35

hadur117.Hadur 3.26tk against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 248 over 8 battles (31.0 per battle, most in one battle 34). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.9 | 84.3 | 102 / 280 | 2.41 | 17.2% | 33732 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| cz.libors.Ogi v1 | 1.0 | 18.9% | 150 |
| hadur117.Hadur 3.26tk | 2.0 | 17.2% | 102 |
| gh.mini.Gruwel 0.9 | 3.3 | 12.6% | 18 |
| dmh.robocode.robot.BlackDeath 9.2 | 4.0 | 11.9% | 6 |
| rz.HawkOnFire 0.1 | 4.8 | 11.5% | 6 |
| wit.Chuliath 1.0 | 6.8 | 6.4% | 0 |
| amk.ShizzleStiX.ShizzleStiX 0.6 | 7.0 | 6.3% | 0 |
| myl.nano.KomoriNinja 1.1 | 8.1 | 5.4% | 0 |
| dans.Cinnamon 1.2 | 9.0 | 5.0% | 0 |
| stelo.MyAgileRobot 0.2 | 9.1 | 4.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 65.8 | 80.0 | 11 / 35 | 4181 |
| 2 | 2 | 66.9 | 85.1 | 10 / 35 | 4554 |
| 3 | 2 | 67.6 | 87.6 | 14 / 35 | 4248 |
| 4 | 2 | 67.6 | 87.0 | 14 / 35 | 4168 |
| 5 | 2 | 66.8 | 84.1 | 15 / 35 | 3886 |
| 6 | 2 | 66.5 | 83.5 | 11 / 35 | 4195 |
| 7 | 2 | 68.3 | 87.9 | 16 / 35 | 4352 |
| 8 | 2 | 65.6 | 79.4 | 11 / 35 | 4148 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| cz.libors.Ogi v1 | 127 | 46% |
| gh.mini.Gruwel 0.9 | 24 | 71% |
| rz.HawkOnFire 0.1 | 18 | 83% |
| dmh.robocode.robot.BlackDeath 9.2 | 15 | 80% |

Hadur died in 180 of 280 rounds, at a mean tick of 1048. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| cz.libors.Ogi v1 | 95 | 53% | 157 |
| dmh.robocode.robot.BlackDeath 9.2 | 26 | 14% | 38 |
| gh.mini.Gruwel 0.9 | 24 | 13% | 43 |
| rz.HawkOnFire 0.1 | 21 | 12% | 29 |
| stelo.MyAgileRobot 0.2 | 3 | 2% | 3 |
| amk.ShizzleStiX.ShizzleStiX 0.6 | 3 | 2% | 3 |
| wit.Chuliath 1.0 | 2 | 1% | 2 |
| myl.nano.KomoriNinja 1.1 | 2 | 1% | 2 |
| dans.Cinnamon 1.2 | 2 | 1% | 2 |
2 death(s) with no robot to name.

Posture (Hadur's M records, 267 rounds): 188898 melee ticks, 146578 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 39 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 39 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 56781 sent, 50200 reached their opponent, 7421 virtual hits (14.8% of those reached).

## Melee bench: F36

hadur117.Hadur 3.26tk against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 316 over 8 battles (39.5 per battle, most in one battle 51). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.5 | 95.3 | 231 / 280 | 1.42 | 21.9% | 47752 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26tk | 1.0 | 21.9% | 231 |
| alpha.RainingFire 1.0 | 2.6 | 12.3% | 14 |
| bzdp.Pansy 2.1 | 2.8 | 12.2% | 16 |
| bvh.micro.Freya 0.3 | 4.4 | 10.8% | 6 |
| mz.Cork 0.1 | 4.9 | 10.5% | 5 |
| m3thos.Eva02 0.7.1 | 6.0 | 9.6% | 5 |
| bvh.mini.Fenrir 0.39 | 6.4 | 9.1% | 1 |
| squidM.TentalceMeleeNano 1.1 | 8.3 | 5.2% | 1 |
| dl.BetterWalls 1.0 | 8.8 | 4.9% | 0 |
| sample.MyFirstRobot 1.0 | 10.0 | 3.4% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.1 | 94.0 | 27 / 35 | 5691 |
| 2 | 1 | 72.6 | 94.6 | 29 / 35 | 6126 |
| 3 | 1 | 72.1 | 93.0 | 29 / 35 | 5986 |
| 4 | 1 | 73.4 | 98.1 | 33 / 35 | 6420 |
| 5 | 1 | 72.5 | 97.1 | 28 / 35 | 6026 |
| 6 | 1 | 72.4 | 95.6 | 29 / 35 | 5711 |
| 7 | 1 | 72.7 | 94.3 | 29 / 35 | 5924 |
| 8 | 1 | 72.2 | 95.9 | 27 / 35 | 5868 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| bvh.micro.Freya 0.3 | 59 | 97% |
| bzdp.Pansy 2.1 | 59 | 92% |
| alpha.RainingFire 1.0 | 52 | 90% |
| mz.Cork 0.1 | 32 | 97% |
| bvh.mini.Fenrir 0.39 | 22 | 95% |
| m3thos.Eva02 0.7.1 | 17 | 100% |
| sample.MyFirstRobot 1.0 | 4 | 100% |

Hadur died in 49 of 280 rounds, at a mean tick of 855. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| bzdp.Pansy 2.1 | 14 | 29% | 64 |
| alpha.RainingFire 1.0 | 13 | 27% | 59 |
| bvh.micro.Freya 0.3 | 7 | 14% | 51 |
| m3thos.Eva02 0.7.1 | 5 | 10% | 28 |
| dl.BetterWalls 1.0 | 4 | 8% | 13 |
| bvh.mini.Fenrir 0.39 | 3 | 6% | 19 |
| squidM.TentalceMeleeNano 1.1 | 2 | 4% | 7 |
| mz.Cork 0.1 | 1 | 2% | 34 |
| sample.MyFirstRobot 1.0 | 0 | 0% | 3 |

Posture (Hadur's M records, 264 rounds): 188783 melee ticks, 67497 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 42 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 42 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 4.

Targeting waves (264 rounds): 62842 sent, 56644 reached their opponent, 11039 virtual hits (19.5% of those reached).

## Melee bench: F37

hadur117.Hadur 3.26tk against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 376 over 8 battles (47.0 per battle, most in one battle 55). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.8 | 89.0 | 215 / 280 | 1.99 | 19.6% | 46091 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26tk | 1.0 | 19.6% | 215 |
| com.syncleus.robocode.Dreadnaught 0.1 | 2.5 | 10.9% | 17 |
| germ.TheMind .2 | 3.8 | 9.9% | 7 |
| EBBU.Sim2 1.02 | 4.8 | 9.4% | 2 |
| agrach.Dalek 1.0 | 5.0 | 9.5% | 15 |
| stelo.UntouchableNano 1.3 | 5.9 | 8.8% | 9 |
| mn.nano.perceptual.Impact 1.3.0 | 7.3 | 8.4% | 1 |
| mb.Beast 0.1 | 8.0 | 7.9% | 7 |
| skm.Ryubot 1.0 | 8.4 | 7.9% | 3 |
| lmk.ACPFinal 0.1 | 8.5 | 7.6% | 4 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.4 | 91.4 | 28 / 35 | 5898 |
| 2 | 1 | 67.1 | 83.2 | 23 / 35 | 5594 |
| 3 | 1 | 68.5 | 89.8 | 26 / 35 | 5426 |
| 4 | 1 | 69.3 | 90.5 | 28 / 35 | 5869 |
| 5 | 1 | 69.2 | 92.1 | 27 / 35 | 5743 |
| 6 | 1 | 70.0 | 91.7 | 30 / 35 | 6029 |
| 7 | 1 | 67.7 | 84.4 | 26 / 35 | 5701 |
| 8 | 1 | 68.9 | 89.2 | 27 / 35 | 5831 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| com.syncleus.robocode.Dreadnaught 0.1 | 37 | 89% |
| agrach.Dalek 1.0 | 37 | 92% |
| stelo.UntouchableNano 1.3 | 32 | 94% |
| germ.TheMind .2 | 29 | 100% |
| skm.Ryubot 1.0 | 27 | 93% |
| lmk.ACPFinal 0.1 | 24 | 96% |
| EBBU.Sim2 1.02 | 22 | 100% |
| mb.Beast 0.1 | 18 | 94% |
| mn.nano.perceptual.Impact 1.3.0 | 3 | 67% |

Hadur died in 65 of 280 rounds, at a mean tick of 420. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| mn.nano.perceptual.Impact 1.3.0 | 20 | 31% | 28 |
| com.syncleus.robocode.Dreadnaught 0.1 | 16 | 25% | 48 |
| agrach.Dalek 1.0 | 9 | 14% | 61 |
| mb.Beast 0.1 | 5 | 8% | 25 |
| stelo.UntouchableNano 1.3 | 4 | 6% | 37 |
| EBBU.Sim2 1.02 | 4 | 6% | 29 |
| skm.Ryubot 1.0 | 3 | 5% | 7 |
| germ.TheMind .2 | 2 | 3% | 22 |
| lmk.ACPFinal 0.1 | 2 | 3% | 16 |

Posture (Hadur's M records, 264 rounds): 124607 melee ticks, 33965 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 51 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 51 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 4.

Targeting waves (264 rounds): 41398 sent, 35048 reached their opponent, 9371 virtual hits (26.7% of those reached).

## Melee bench: F38

hadur117.Hadur 3.26tk against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 298 over 8 battles (37.3 per battle, most in one battle 47). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.5 | 90.1 | 174 / 280 | 1.89 | 19.3% | 39472 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26tk | 1.1 | 19.3% | 174 |
| justin.Mallais 14.0 | 1.9 | 15.7% | 56 |
| bvh.mini.Freya 0.55 | 3.0 | 12.4% | 16 |
| bts.mega.Gnarly 1.4 | 4.0 | 11.6% | 23 |
| cs.Wren 1.0 | 5.1 | 10.3% | 4 |
| kdf.KoulDestroyer 1.0 | 5.9 | 9.2% | 5 |
| davidalves.net.DuelistNanoMelee 1.01 | 7.1 | 7.8% | 1 |
| kawigi.spare.SpareParts 0.7.6nosnd | 7.9 | 6.1% | 2 |
| matt.UnderDark3 2.4.34 | 9.4 | 4.0% | 0 |
| bzdp.BoxCar 2.0 | 9.6 | 3.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.5 | 92.4 | 23 / 35 | 5247 |
| 2 | 1 | 68.5 | 87.3 | 20 / 35 | 4646 |
| 3 | 1 | 68.8 | 88.3 | 22 / 35 | 4722 |
| 4 | 1 | 70.9 | 93.3 | 25 / 35 | 5173 |
| 5 | 1 | 70.5 | 93.0 | 24 / 35 | 5018 |
| 6 | 1 | 68.2 | 87.0 | 17 / 35 | 4781 |
| 7 | 2 | 67.9 | 87.0 | 17 / 35 | 4559 |
| 8 | 1 | 70.9 | 92.4 | 26 / 35 | 5326 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| justin.Mallais 14.0 | 114 | 78% |
| bts.mega.Gnarly 1.4 | 34 | 74% |
| bvh.mini.Freya 0.55 | 30 | 77% |
| cs.Wren 1.0 | 22 | 95% |
| kdf.KoulDestroyer 1.0 | 11 | 82% |
| davidalves.net.DuelistNanoMelee 1.01 | 5 | 100% |
| kawigi.spare.SpareParts 0.7.6nosnd | 4 | 50% |

Hadur died in 108 of 280 rounds, at a mean tick of 807. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| justin.Mallais 14.0 | 39 | 36% | 111 |
| bvh.mini.Freya 0.55 | 21 | 19% | 43 |
| bts.mega.Gnarly 1.4 | 17 | 16% | 51 |
| kdf.KoulDestroyer 1.0 | 11 | 10% | 24 |
| cs.Wren 1.0 | 11 | 10% | 24 |
| davidalves.net.DuelistNanoMelee 1.01 | 5 | 5% | 12 |
| kawigi.spare.SpareParts 0.7.6nosnd | 2 | 2% | 11 |
| matt.UnderDark3 2.4.34 | 2 | 2% | 3 |

Posture (Hadur's M records, 266 rounds): 180104 melee ticks, 65446 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 32 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 32 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 1.

Targeting waves (266 rounds): 58149 sent, 51269 reached their opponent, 10251 virtual hits (20.0% of those reached).

## Melee bench: F39

hadur117.Hadur 3.26tk against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 306 over 8 battles (38.3 per battle, most in one battle 49). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.2 | 93.5 | 206 / 280 | 1.52 | 23.0% | 46303 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26tk | 1.0 | 23.0% | 206 |
| bvh.fry.Freya 0.82 | 2.0 | 16.1% | 21 |
| az.Ololobot 0.2.4 | 3.0 | 13.7% | 46 |
| apollokidd.ApolloKidd 0.9 | 5.0 | 9.2% | 0 |
| winamp32.micro.MicroMacro 1.0 | 5.3 | 9.1% | 1 |
| gimp.GimpBot 0.1 | 5.6 | 8.5% | 1 |
| stelo.SoRobotNanoMelee 1.2 | 6.4 | 8.0% | 5 |
| whitesquare.robots.SkynetAdvanced 1.1 | 8.3 | 6.3% | 0 |
| dcs.Eater_of_Worlds 1.1.3-A | 8.5 | 5.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.6 | 95.4 | 27 / 35 | 5596 |
| 2 | 1 | 72.1 | 93.9 | 27 / 35 | 6183 |
| 3 | 1 | 70.7 | 92.9 | 24 / 35 | 5643 |
| 4 | 1 | 72.3 | 96.1 | 28 / 35 | 6048 |
| 5 | 1 | 69.8 | 90.4 | 23 / 35 | 5446 |
| 6 | 1 | 72.7 | 96.8 | 30 / 35 | 6265 |
| 7 | 1 | 68.8 | 86.8 | 19 / 35 | 5274 |
| 8 | 1 | 71.7 | 95.7 | 28 / 35 | 5848 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| az.Ololobot 0.2.4 | 104 | 75% |
| bvh.fry.Freya 0.82 | 94 | 90% |
| winamp32.micro.MicroMacro 1.0 | 15 | 100% |
| gimp.GimpBot 0.1 | 11 | 91% |
| stelo.SoRobotNanoMelee 1.2 | 10 | 100% |
| apollokidd.ApolloKidd 0.9 | 6 | 100% |
| whitesquare.robots.SkynetAdvanced 1.1 | 2 | 100% |

Hadur died in 75 of 280 rounds, at a mean tick of 1128. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| az.Ololobot 0.2.4 | 38 | 51% | 120 |
| bvh.fry.Freya 0.82 | 24 | 32% | 84 |
| stelo.SoRobotNanoMelee 1.2 | 4 | 5% | 11 |
| winamp32.micro.MicroMacro 1.0 | 3 | 4% | 22 |
| apollokidd.ApolloKidd 0.9 | 3 | 4% | 13 |
| gimp.GimpBot 0.1 | 2 | 3% | 25 |
| whitesquare.robots.SkynetAdvanced 1.1 | 1 | 1% | 4 |
| dcs.Eater_of_Worlds 1.1.3-A | 0 | 0% | 1 |

Posture (Hadur's M records, 264 rounds): 201962 melee ticks, 117161 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 57 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 57 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 2.

Targeting waves (264 rounds): 58532 sent, 52838 reached their opponent, 9476 virtual hits (17.9% of those reached).

## Melee bench: F40

hadur117.Hadur 3.26tk against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 354 over 8 battles (44.3 per battle, most in one battle 56). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.2 | 91.4 | 196 / 280 | 1.78 | 20.6% | 43857 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26tk | 1.0 | 20.6% | 196 |
| kawigi.mini.Coriantumr 1.1 | 2.0 | 14.5% | 37 |
| kano.gamma.KanoGamma 1.8 | 3.4 | 12.6% | 19 |
| mz.AntiGrav 1.0 | 4.1 | 11.4% | 8 |
| Polkwane.SmashMelee 1.0 | 4.5 | 10.7% | 8 |
| alpha.BlackIce 1.0 | 6.4 | 8.7% | 5 |
| stelo.Randomness 1.0 | 6.6 | 8.8% | 6 |
| amk.superstrike.SuperStrike 0.3 | 8.0 | 6.1% | 0 |
| testantiswapgun.AntiSwap 1.0 | 9.1 | 3.9% | 1 |
| sample.Corners 1.0 | 9.9 | 2.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.1 | 94.3 | 25 / 35 | 5634 |
| 2 | 1 | 72.1 | 94.3 | 26 / 35 | 5676 |
| 3 | 1 | 71.1 | 91.7 | 24 / 35 | 5529 |
| 4 | 1 | 72.2 | 93.7 | 28 / 35 | 5558 |
| 5 | 1 | 69.0 | 86.0 | 19 / 35 | 5054 |
| 6 | 1 | 71.9 | 93.3 | 28 / 35 | 5579 |
| 7 | 1 | 69.8 | 87.0 | 21 / 35 | 5250 |
| 8 | 1 | 71.1 | 90.8 | 25 / 35 | 5577 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kawigi.mini.Coriantumr 1.1 | 90 | 89% |
| kano.gamma.KanoGamma 1.8 | 55 | 91% |
| mz.AntiGrav 1.0 | 36 | 89% |
| Polkwane.SmashMelee 1.0 | 21 | 81% |
| stelo.Randomness 1.0 | 15 | 93% |
| alpha.BlackIce 1.0 | 4 | 50% |
| amk.superstrike.SuperStrike 0.3 | 1 | 100% |

Hadur died in 85 of 280 rounds, at a mean tick of 852. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kawigi.mini.Coriantumr 1.1 | 25 | 29% | 81 |
| kano.gamma.KanoGamma 1.8 | 13 | 15% | 67 |
| mz.AntiGrav 1.0 | 13 | 15% | 42 |
| stelo.Randomness 1.0 | 11 | 13% | 27 |
| Polkwane.SmashMelee 1.0 | 10 | 12% | 31 |
| alpha.BlackIce 1.0 | 7 | 8% | 16 |
| amk.superstrike.SuperStrike 0.3 | 5 | 6% | 9 |
| testantiswapgun.AntiSwap 1.0 | 1 | 1% | 4 |
| sample.Corners 1.0 | 0 | 0% | 2 |

Posture (Hadur's M records, 265 rounds): 197985 melee ticks, 64149 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 65 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 65 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 6.

Targeting waves (265 rounds): 63607 sent, 57006 reached their opponent, 11155 virtual hits (19.6% of those reached).

## Melee bench: F41

hadur117.Hadur 3.26tk against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 208 over 8 battles (26.0 per battle, most in one battle 33). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.4 | 88.1 | 165 / 280 | 2.07 | 19.0% | 38508 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26tk | 1.0 | 19.0% | 165 |
| eem.EvBotNG v12.8 | 2.0 | 15.6% | 71 |
| ary.Swarm 1.1 | 3.3 | 13.2% | 19 |
| lessonz.robocode.Oz 0.5.0 | 3.8 | 12.4% | 14 |
| simonton.nano.MeleeSeed 1.8 | 5.0 | 10.8% | 9 |
| shrub.Silver v048 | 6.0 | 8.8% | 2 |
| zyx.nano.Ant 1.1 | 7.1 | 7.1% | 0 |
| jsal.Jsalbot 1.0 | 8.3 | 5.5% | 0 |
| stelo.Mirror 1.1 | 8.6 | 5.4% | 1 |
| acogdev.alpha 0.2 | 10.0 | 2.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.9 | 88.6 | 25 / 35 | 4761 |
| 2 | 1 | 68.3 | 82.2 | 18 / 35 | 5080 |
| 3 | 1 | 70.1 | 90.2 | 21 / 35 | 4851 |
| 4 | 1 | 70.7 | 92.7 | 24 / 35 | 4986 |
| 5 | 1 | 68.8 | 86.7 | 19 / 35 | 4712 |
| 6 | 1 | 68.3 | 86.7 | 17 / 35 | 4764 |
| 7 | 1 | 69.1 | 88.3 | 19 / 35 | 4540 |
| 8 | 1 | 69.9 | 89.5 | 22 / 35 | 4814 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.EvBotNG v12.8 | 104 | 75% |
| lessonz.robocode.Oz 0.5.0 | 40 | 88% |
| ary.Swarm 1.1 | 32 | 91% |
| simonton.nano.MeleeSeed 1.8 | 19 | 89% |
| shrub.Silver v048 | 3 | 100% |
| zyx.nano.Ant 1.1 | 2 | 100% |
| stelo.Mirror 1.1 | 1 | 100% |

Hadur died in 116 of 280 rounds, at a mean tick of 908. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.EvBotNG v12.8 | 56 | 48% | 137 |
| ary.Swarm 1.1 | 25 | 22% | 52 |
| lessonz.robocode.Oz 0.5.0 | 17 | 15% | 39 |
| simonton.nano.MeleeSeed 1.8 | 9 | 8% | 30 |
| shrub.Silver v048 | 4 | 3% | 10 |
| zyx.nano.Ant 1.1 | 2 | 2% | 5 |
| jsal.Jsalbot 1.0 | 1 | 1% | 3 |
| stelo.Mirror 1.1 | 1 | 1% | 3 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 268 rounds): 199803 melee ticks, 110117 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 48 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (268 rounds): longest scan gap while four or more were alive 48 ticks (268 rounds over 8); rounds whose longest gap at any count was over 8: 268; robots dropped as dead without a death event: 0.

Targeting waves (268 rounds): 64187 sent, 57480 reached their opponent, 8611 virtual hits (15.0% of those reached).

## Melee bench: F42

hadur117.Hadur 3.26tk against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 263 over 8 battles (32.9 per battle, most in one battle 42). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.9 | 92.3 | 205 / 280 | 1.69 | 21.2% | 51056 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26tk | 1.0 | 21.2% | 205 |
| wompi.Wallaby 5.1 | 2.1 | 15.1% | 34 |
| maribo.mini.MiniQuester 0.1 | 3.3 | 13.5% | 10 |
| ara.Shera 0.88 | 3.6 | 13.2% | 30 |
| amz.NanoClone 1.41 | 5.0 | 8.5% | 0 |
| maribo.IotaCT 1.1 | 6.9 | 6.3% | 0 |
| dsw.StaticD 1.0 | 7.0 | 6.5% | 1 |
| stelo.MirrorMicro 1.0 | 7.8 | 6.0% | 0 |
| mme.NikeEnhanced 2.0 | 8.5 | 5.5% | 0 |
| de.simpleworks.robocode.bots.swiBot 1.1 | 9.9 | 4.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.5 | 94.9 | 27 / 35 | 6317 |
| 2 | 1 | 70.1 | 89.2 | 20 / 35 | 5963 |
| 3 | 1 | 71.3 | 91.1 | 27 / 35 | 5926 |
| 4 | 1 | 71.6 | 91.7 | 25 / 35 | 6468 |
| 5 | 1 | 72.8 | 95.6 | 27 / 35 | 6576 |
| 6 | 1 | 72.8 | 94.0 | 28 / 35 | 6685 |
| 7 | 1 | 72.5 | 92.4 | 27 / 35 | 6765 |
| 8 | 1 | 71.2 | 89.8 | 24 / 35 | 6356 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| wompi.Wallaby 5.1 | 123 | 94% |
| maribo.mini.MiniQuester 0.1 | 54 | 96% |
| ara.Shera 0.88 | 43 | 74% |
| dsw.StaticD 1.0 | 3 | 100% |
| amz.NanoClone 1.41 | 2 | 100% |

Hadur died in 75 of 280 rounds, at a mean tick of 872. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| ara.Shera 0.88 | 33 | 44% | 77 |
| wompi.Wallaby 5.1 | 25 | 33% | 119 |
| maribo.mini.MiniQuester 0.1 | 8 | 11% | 59 |
| amz.NanoClone 1.41 | 3 | 4% | 6 |
| dsw.StaticD 1.0 | 2 | 3% | 7 |
| stelo.MirrorMicro 1.0 | 2 | 3% | 4 |
| mme.NikeEnhanced 2.0 | 2 | 3% | 3 |
| maribo.IotaCT 1.1 | 0 | 0% | 4 |
| de.simpleworks.robocode.bots.swiBot 1.1 | 0 | 0% | 1 |

Posture (Hadur's M records, 267 rounds): 208886 melee ticks, 72056 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 33 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 33 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 64651 sent, 58215 reached their opponent, 10684 virtual hits (18.4% of those reached).

## Melee bench: F43

hadur117.Hadur 3.26tk against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 241 over 8 battles (30.1 per battle, most in one battle 39). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.8 | 83.1 | 74 / 280 | 2.52 | 17.1% | 37056 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| jk.melee.Neuromancer 7.12 | 1.1 | 20.1% | 169 |
| hadur117.Hadur 3.26tk | 1.9 | 17.1% | 74 |
| brainfade.melee.Dusk 0.44 | 3.1 | 12.7% | 25 |
| dummy.micro.Sparrow 2.5 | 4.0 | 11.2% | 8 |
| wcsv.melee.EngineerMelee 0.1 | 4.9 | 10.6% | 3 |
| Krabb.akim2.Akim2 1.1b | 6.0 | 9.3% | 0 |
| jab.DiamondStealer 5 | 7.4 | 7.5% | 0 |
| mz.NanoGod 2.02 | 7.6 | 7.5% | 1 |
| cvt.Firsty 1.0 | 9.0 | 3.7% | 1 |
| sample.SittingDuck 1.0 | 10.0 | 0.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 68.3 | 84.4 | 10 / 35 | 4653 |
| 2 | 2 | 65.9 | 79.4 | 5 / 35 | 4412 |
| 3 | 2 | 67.6 | 81.6 | 7 / 35 | 4858 |
| 4 | 2 | 69.3 | 86.3 | 12 / 35 | 4847 |
| 5 | 2 | 66.1 | 78.1 | 10 / 35 | 4181 |
| 6 | 2 | 68.4 | 86.0 | 10 / 35 | 4620 |
| 7 | 2 | 66.7 | 80.6 | 5 / 35 | 4553 |
| 8 | 1 | 69.8 | 88.3 | 15 / 35 | 4932 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| jk.melee.Neuromancer 7.12 | 126 | 32% |
| brainfade.melee.Dusk 0.44 | 27 | 67% |
| dummy.micro.Sparrow 2.5 | 13 | 77% |
| wcsv.melee.EngineerMelee 0.1 | 3 | 67% |
| mz.NanoGod 2.02 | 2 | 100% |
| Krabb.akim2.Akim2 1.1b | 1 | 100% |
| jab.DiamondStealer 5 | 1 | 100% |

Hadur died in 207 of 280 rounds, at a mean tick of 1400. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| jk.melee.Neuromancer 7.12 | 124 | 60% | 162 |
| brainfade.melee.Dusk 0.44 | 37 | 18% | 58 |
| dummy.micro.Sparrow 2.5 | 21 | 10% | 29 |
| wcsv.melee.EngineerMelee 0.1 | 12 | 6% | 15 |
| mz.NanoGod 2.02 | 5 | 2% | 7 |
| jab.DiamondStealer 5 | 5 | 2% | 6 |
| Krabb.akim2.Akim2 1.1b | 2 | 1% | 3 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 267 rounds): 202891 melee ticks, 195245 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 32 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 32 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 4.

Targeting waves (267 rounds): 62512 sent, 55858 reached their opponent, 8857 virtual hits (15.9% of those reached).

## Melee bench: F44

hadur117.Hadur 3.26tk against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 259 over 8 battles (32.4 per battle, most in one battle 51). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.3 | 93.8 | 206 / 280 | 1.55 | 21.6% | 49637 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26tk | 1.0 | 21.6% | 206 |
| stelo.Liblix 0.3.1 | 2.1 | 15.5% | 46 |
| tzu.TheArtOfWar 1.2 | 2.9 | 14.2% | 19 |
| jwirde.Gort 2.0 | 4.5 | 9.6% | 5 |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 4.6 | 9.4% | 2 |
| disan.Chair 2.2.0 | 5.9 | 7.9% | 0 |
| wompi.Quokka 1.6 | 7.5 | 6.5% | 1 |
| stf.PanzerGeneral 0.1 | 7.5 | 6.6% | 0 |
| amk.jointstrike.JointStrike 0.2 | 9.5 | 4.5% | 0 |
| sample.Crazy 1.0 | 9.5 | 4.1% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.6 | 92.7 | 22 / 35 | 5911 |
| 2 | 1 | 72.5 | 94.3 | 27 / 35 | 6374 |
| 3 | 1 | 71.5 | 91.1 | 23 / 35 | 6023 |
| 4 | 1 | 71.6 | 93.0 | 22 / 35 | 5953 |
| 5 | 1 | 73.5 | 97.5 | 30 / 35 | 6485 |
| 6 | 1 | 73.2 | 96.8 | 30 / 35 | 6245 |
| 7 | 1 | 72.1 | 93.0 | 24 / 35 | 6131 |
| 8 | 1 | 72.4 | 92.4 | 28 / 35 | 6515 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| stelo.Liblix 0.3.1 | 123 | 84% |
| tzu.TheArtOfWar 1.2 | 82 | 87% |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 15 | 93% |
| jwirde.Gort 2.0 | 10 | 90% |
| disan.Chair 2.2.0 | 5 | 100% |
| wompi.Quokka 1.6 | 2 | 50% |
| sample.Crazy 1.0 | 2 | 100% |
| stf.PanzerGeneral 0.1 | 1 | 100% |

Hadur died in 74 of 280 rounds, at a mean tick of 936. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| stelo.Liblix 0.3.1 | 37 | 50% | 130 |
| tzu.TheArtOfWar 1.2 | 22 | 30% | 91 |
| jwirde.Gort 2.0 | 8 | 11% | 29 |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 3 | 4% | 12 |
| stf.PanzerGeneral 0.1 | 2 | 3% | 6 |
| disan.Chair 2.2.0 | 1 | 1% | 7 |
| wompi.Quokka 1.6 | 1 | 1% | 3 |
| amk.jointstrike.JointStrike 0.2 | 0 | 0% | 2 |

Posture (Hadur's M records, 265 rounds): 202342 melee ticks, 71919 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 87 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 87 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 67692 sent, 61460 reached their opponent, 12137 virtual hits (19.7% of those reached).

## Melee bench: F45

hadur117.Hadur 3.26tk against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 332 over 8 battles (41.5 per battle, most in one battle 46). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.6 | 90.4 | 167 / 280 | 1.86 | 20.6% | 46712 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26tk | 1.0 | 20.6% | 167 |
| jje.BagPuss 1.2 | 2.6 | 11.7% | 12 |
| myl.nano.Graviton 1.10 | 3.5 | 11.0% | 5 |
| eem.IWillFireNoBullet v2.8 | 4.0 | 10.9% | 71 |
| sul.Lunar 1.1 | 4.3 | 10.4% | 13 |
| pez.mini.ChironexFleckeri 0.5 | 6.5 | 8.9% | 7 |
| hvilela.HVilela 0.9 | 7.0 | 8.6% | 0 |
| fm.claire 1.7 | 7.1 | 8.4% | 1 |
| wit.Deep7 2.0 | 9.0 | 5.4% | 4 |
| abud.ThirdRobo 1.0 | 10.0 | 4.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.9 | 88.6 | 17 / 35 | 5581 |
| 2 | 1 | 71.1 | 92.1 | 24 / 35 | 5997 |
| 3 | 1 | 71.0 | 91.4 | 22 / 35 | 6127 |
| 4 | 1 | 70.6 | 89.2 | 22 / 35 | 5965 |
| 5 | 1 | 70.1 | 89.2 | 20 / 35 | 5781 |
| 6 | 1 | 70.0 | 89.5 | 22 / 35 | 5432 |
| 7 | 1 | 69.9 | 91.1 | 17 / 35 | 5315 |
| 8 | 1 | 71.8 | 92.4 | 23 / 35 | 6514 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.IWillFireNoBullet v2.8 | 101 | 54% |
| myl.nano.Graviton 1.10 | 34 | 100% |
| sul.Lunar 1.1 | 31 | 84% |
| jje.BagPuss 1.2 | 24 | 88% |
| pez.mini.ChironexFleckeri 0.5 | 18 | 72% |
| wit.Deep7 2.0 | 14 | 93% |
| fm.claire 1.7 | 5 | 80% |
| hvilela.HVilela 0.9 | 1 | 100% |

Hadur died in 113 of 280 rounds, at a mean tick of 1592. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.IWillFireNoBullet v2.8 | 52 | 46% | 0 |
| jje.BagPuss 1.2 | 18 | 16% | 81 |
| pez.mini.ChironexFleckeri 0.5 | 11 | 10% | 33 |
| sul.Lunar 1.1 | 10 | 9% | 53 |
| myl.nano.Graviton 1.10 | 9 | 8% | 51 |
| fm.claire 1.7 | 7 | 6% | 19 |
| hvilela.HVilela 0.9 | 4 | 4% | 23 |
| wit.Deep7 2.0 | 2 | 2% | 12 |
| abud.ThirdRobo 1.0 | 0 | 0% | 5 |

Posture (Hadur's M records, 266 rounds): 245311 melee ticks, 130293 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 75 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 75 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 75735 sent, 69293 reached their opponent, 9712 virtual hits (14.0% of those reached).

## Melee bench: F46

hadur117.Hadur 3.26tk against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 245 over 8 battles (30.6 per battle, most in one battle 38). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.6 | 85.6 | 116 / 280 | 2.30 | 17.6% | 36350 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26tk | 1.0 | 17.6% | 116 |
| kc.mini.Mirage 0.2 | 2.4 | 16.5% | 69 |
| rsalesc.melee.Medina 0.4.5 | 2.6 | 16.1% | 86 |
| cx.Princess 1.0 | 4.4 | 10.3% | 4 |
| mz.MicroSheep 1.0 | 4.9 | 9.9% | 2 |
| sadoner.killer 0.2 | 6.1 | 9.1% | 0 |
| arthord.NanoSatanMelee Beta | 6.6 | 7.6% | 3 |
| jeremyreeder.collective.Prophet 5 | 8.1 | 5.4% | 0 |
| kurios.DOSexe .9a | 8.9 | 4.8% | 0 |
| mbro.Detektor3 0.1.1 | 10.0 | 2.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.0 | 86.7 | 16 / 35 | 4456 |
| 2 | 1 | 67.6 | 87.0 | 17 / 35 | 4288 |
| 3 | 1 | 67.9 | 86.3 | 16 / 35 | 4377 |
| 4 | 1 | 67.7 | 85.4 | 12 / 35 | 4617 |
| 5 | 1 | 66.7 | 82.2 | 10 / 35 | 4655 |
| 6 | 1 | 68.4 | 87.0 | 14 / 35 | 5005 |
| 7 | 1 | 66.9 | 84.4 | 14 / 35 | 4361 |
| 8 | 1 | 67.8 | 85.7 | 17 / 35 | 4591 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kc.mini.Mirage 0.2 | 102 | 73% |
| rsalesc.melee.Medina 0.4.5 | 57 | 49% |
| cx.Princess 1.0 | 10 | 80% |
| mz.MicroSheep 1.0 | 4 | 75% |
| arthord.NanoSatanMelee Beta | 3 | 67% |
| sadoner.killer 0.2 | 1 | 100% |

Hadur died in 164 of 280 rounds, at a mean tick of 980. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kc.mini.Mirage 0.2 | 73 | 45% | 146 |
| rsalesc.melee.Medina 0.4.5 | 55 | 34% | 78 |
| cx.Princess 1.0 | 13 | 8% | 20 |
| mz.MicroSheep 1.0 | 8 | 5% | 14 |
| arthord.NanoSatanMelee Beta | 6 | 4% | 9 |
| sadoner.killer 0.2 | 5 | 3% | 8 |
| jeremyreeder.collective.Prophet 5 | 2 | 1% | 3 |
| kurios.DOSexe .9a | 2 | 1% | 2 |

Posture (Hadur's M records, 268 rounds): 204301 melee ticks, 91257 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 86 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (268 rounds): longest scan gap while four or more were alive 86 ticks (268 rounds over 8); rounds whose longest gap at any count was over 8: 268; robots dropped as dead without a death event: 0.

Targeting waves (268 rounds): 57935 sent, 51340 reached their opponent, 7401 virtual hits (14.4% of those reached).

