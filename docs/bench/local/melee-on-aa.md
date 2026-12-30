# Bench suite: melee-census-317.txt

## Melee bench: F01

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 322 over 8 battles (40.3 per battle, most in one battle 43). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.6 | 89.4 | 146 / 280 | 1.96 | 19.0% | 44800 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.4 | 19.0% | 146 |
| voidious.Diamond 1.8.28 | 1.6 | 18.6% | 108 |
| sgp.JollyNinja 3.53 | 3.3 | 11.7% | 19 |
| simonton.nano.WeekendObsession_Melee 1.0 | 3.9 | 11.3% | 3 |
| lorneswork.Predator 1.0 | 5.1 | 9.9% | 1 |
| mz.MicroGodMelee 1 | 5.8 | 9.6% | 3 |
| adt.Ar2 1.0 | 7.0 | 7.3% | 0 |
| kawigi.sbf.FloodSonnet 0.9 | 8.0 | 6.0% | 0 |
| skm.butterfly 1.0 | 9.0 | 4.1% | 0 |
| mym.EdgeStalker 1.0 | 10.0 | 2.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.4 | 86.3 | 16 / 35 | 5860 |
| 2 | 2 | 69.8 | 88.6 | 18 / 35 | 5607 |
| 3 | 1 | 69.4 | 86.3 | 21 / 35 | 5557 |
| 4 | 2 | 68.8 | 89.5 | 16 / 35 | 5372 |
| 5 | 1 | 70.2 | 90.8 | 17 / 35 | 5790 |
| 6 | 2 | 69.3 | 89.2 | 16 / 35 | 5632 |
| 7 | 1 | 70.2 | 92.7 | 24 / 35 | 5450 |
| 8 | 1 | 69.7 | 91.4 | 18 / 35 | 5532 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| voidious.Diamond 1.8.28 | 165 | 61% |
| sgp.JollyNinja 3.53 | 29 | 69% |
| simonton.nano.WeekendObsession_Melee 1.0 | 14 | 86% |
| lorneswork.Predator 1.0 | 7 | 100% |
| mz.MicroGodMelee 1 | 7 | 86% |
| skm.butterfly 1.0 | 1 | 100% |

Hadur died in 134 of 280 rounds, at a mean tick of 1333. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| voidious.Diamond 1.8.28 | 77 | 57% | 184 |
| lorneswork.Predator 1.0 | 22 | 16% | 29 |
| sgp.JollyNinja 3.53 | 17 | 13% | 30 |
| simonton.nano.WeekendObsession_Melee 1.0 | 11 | 8% | 21 |
| mz.MicroGodMelee 1 | 3 | 2% | 10 |
| adt.Ar2 1.0 | 2 | 1% | 4 |
| kawigi.sbf.FloodSonnet 0.9 | 1 | 1% | 1 |
| skm.butterfly 1.0 | 1 | 1% | 1 |

Posture (Hadur's M records, 267 rounds): 177735 melee ticks, 350183 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 71 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 71 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 56150 sent, 49499 reached their opponent, 9346 virtual hits (18.9% of those reached).

## Melee bench: F02

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 424 over 8 battles (53.0 per battle, most in one battle 61). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.9 | 88.4 | 173 / 280 | 2.05 | 19.7% | 43492 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 19.7% | 173 |
| pulsar.PulsarMax 0.8.9 | 2.0 | 14.6% | 47 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 3.0 | 13.4% | 28 |
| lrem.micro.SpikeSoldier 0.4 | 4.1 | 11.0% | 2 |
| com.cohesiva.robocode.ManOwaR 1.0 | 5.0 | 9.9% | 10 |
| sch.Simone 0.3d | 6.5 | 7.9% | 13 |
| fnc.bandit.Bandit 5.2.0 | 7.0 | 7.8% | 2 |
| Noran.BitchingElk 0.054 | 7.4 | 7.3% | 4 |
| stelo.PatternRobot 1.0 | 9.0 | 4.8% | 2 |
| fullsail.SweetTea 1.1 | 10.0 | 3.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.1 | 89.8 | 23 / 35 | 5564 |
| 2 | 1 | 69.7 | 88.9 | 23 / 35 | 5131 |
| 3 | 1 | 68.7 | 85.1 | 18 / 35 | 5186 |
| 4 | 1 | 69.8 | 86.0 | 21 / 35 | 5744 |
| 5 | 1 | 71.0 | 90.5 | 24 / 35 | 5623 |
| 6 | 1 | 68.4 | 84.1 | 18 / 35 | 5124 |
| 7 | 1 | 71.8 | 94.0 | 23 / 35 | 5811 |
| 8 | 1 | 69.8 | 88.6 | 23 / 35 | 5309 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| pulsar.PulsarMax 0.8.9 | 73 | 78% |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 53 | 81% |
| com.cohesiva.robocode.ManOwaR 1.0 | 24 | 83% |
| Noran.BitchingElk 0.054 | 15 | 100% |
| sch.Simone 0.3d | 14 | 93% |
| lrem.micro.SpikeSoldier 0.4 | 13 | 92% |
| fnc.bandit.Bandit 5.2.0 | 6 | 100% |
| stelo.PatternRobot 1.0 | 3 | 100% |
| fullsail.SweetTea 1.1 | 2 | 100% |

Hadur died in 107 of 280 rounds, at a mean tick of 874. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pulsar.PulsarMax 0.8.9 | 36 | 34% | 95 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 27 | 25% | 71 |
| com.cohesiva.robocode.ManOwaR 1.0 | 13 | 12% | 33 |
| lrem.micro.SpikeSoldier 0.4 | 12 | 11% | 23 |
| sch.Simone 0.3d | 8 | 7% | 23 |
| stelo.PatternRobot 1.0 | 6 | 6% | 9 |
| fnc.bandit.Bandit 5.2.0 | 5 | 5% | 10 |
| Noran.BitchingElk 0.054 | 0 | 0% | 13 |
| fullsail.SweetTea 1.1 | 0 | 0% | 3 |

Posture (Hadur's M records, 267 rounds): 216492 melee ticks, 65619 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 81 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 81 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 75015 sent, 68579 reached their opponent, 10940 virtual hits (16.0% of those reached).

## Melee bench: F03

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 266 over 8 battles (33.3 per battle, most in one battle 41). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.2 | 94.6 | 236 / 280 | 1.48 | 21.6% | 53877 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 21.6% | 236 |
| radnor.DoctorBob 1.42 | 2.3 | 13.7% | 15 |
| kawigi.nano.Lib 1.0 | 3.4 | 12.9% | 10 |
| vuen.Cake 2.51 | 3.4 | 12.8% | 16 |
| urdos.URDOS 1.3 | 5.4 | 8.6% | 1 |
| adt.Ar1 2.1 | 5.8 | 8.1% | 1 |
| oa.weak.FlyMk1 0.1 | 7.4 | 6.7% | 1 |
| ghent.ArthurPanzergon 1.0.0 | 7.6 | 6.1% | 0 |
| de.simpleworks.robocode.bots.swiBot 1.0 | 9.0 | 5.0% | 0 |
| bwbaugh.nano.Tirunculus 0.0.0a | 9.9 | 4.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.4 | 97.8 | 31 / 35 | 7425 |
| 2 | 1 | 72.8 | 95.9 | 29 / 35 | 7108 |
| 3 | 1 | 72.1 | 94.0 | 30 / 35 | 6839 |
| 4 | 1 | 71.8 | 94.3 | 31 / 35 | 6509 |
| 5 | 1 | 72.1 | 95.6 | 32 / 35 | 6447 |
| 6 | 1 | 71.0 | 91.4 | 25 / 35 | 6427 |
| 7 | 1 | 72.1 | 96.2 | 29 / 35 | 6486 |
| 8 | 1 | 71.8 | 92.1 | 29 / 35 | 6636 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| vuen.Cake 2.51 | 98 | 96% |
| radnor.DoctorBob 1.42 | 76 | 99% |
| kawigi.nano.Lib 1.0 | 58 | 95% |
| oa.weak.FlyMk1 0.1 | 7 | 100% |
| adt.Ar1 2.1 | 5 | 80% |
| urdos.URDOS 1.3 | 1 | 100% |

Hadur died in 44 of 280 rounds, at a mean tick of 749. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| radnor.DoctorBob 1.42 | 18 | 41% | 88 |
| kawigi.nano.Lib 1.0 | 10 | 23% | 47 |
| vuen.Cake 2.51 | 7 | 16% | 106 |
| adt.Ar1 2.1 | 4 | 9% | 9 |
| urdos.URDOS 1.3 | 2 | 5% | 5 |
| bwbaugh.nano.Tirunculus 0.0.0a | 2 | 5% | 4 |
| ghent.ArthurPanzergon 1.0.0 | 1 | 2% | 3 |
| oa.weak.FlyMk1 0.1 | 0 | 0% | 9 |
| de.simpleworks.robocode.bots.swiBot 1.0 | 0 | 0% | 4 |

Posture (Hadur's M records, 264 rounds): 171815 melee ticks, 54328 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 37 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 37 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 50907 sent, 44606 reached their opponent, 10924 virtual hits (24.5% of those reached).

## Melee bench: F04

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 205 over 8 battles (25.6 per battle, most in one battle 35). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.8 | 87.6 | 71 / 280 | 2.11 | 18.7% | 48803 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 22.0% | 194 |
| hadur117.Hadur 3.27aa | 2.0 | 18.7% | 71 |
| apc.LeeroyJenkins2 1.0 | 3.0 | 13.5% | 9 |
| TNT.TNT 0.99.1 | 4.0 | 11.0% | 5 |
| josago.Jorgito 0.16 | 5.0 | 9.5% | 2 |
| tj.zombie1n 1.0.1 | 6.8 | 6.3% | 0 |
| css.Delitioner 0.11 | 6.9 | 6.5% | 0 |
| rampancy.Durandal 2.1d | 7.4 | 5.6% | 0 |
| spin.Bugstard 0.012b | 9.4 | 3.6% | 0 |
| sp.Nanos.Ember 1.1 | 9.6 | 3.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 68.2 | 83.5 | 5 / 35 | 5747 |
| 2 | 2 | 69.9 | 88.6 | 10 / 35 | 5929 |
| 3 | 2 | 69.8 | 87.3 | 10 / 35 | 6068 |
| 4 | 2 | 70.9 | 89.5 | 10 / 35 | 6526 |
| 5 | 2 | 70.2 | 89.8 | 10 / 35 | 5916 |
| 6 | 2 | 69.2 | 84.8 | 7 / 35 | 6069 |
| 7 | 2 | 70.8 | 89.8 | 10 / 35 | 6685 |
| 8 | 2 | 69.3 | 87.6 | 9 / 35 | 5863 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 190 | 24% |
| TNT.TNT 0.99.1 | 17 | 71% |
| apc.LeeroyJenkins2 1.0 | 12 | 92% |
| josago.Jorgito 0.16 | 2 | 100% |
| tj.zombie1n 1.0.1 | 1 | 100% |

Hadur died in 210 of 280 rounds, at a mean tick of 2197. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 170 | 81% | 214 |
| apc.LeeroyJenkins2 1.0 | 19 | 9% | 33 |
| TNT.TNT 0.99.1 | 11 | 5% | 20 |
| josago.Jorgito 0.16 | 7 | 3% | 9 |
| rampancy.Durandal 2.1d | 1 | 0% | 1 |
| tj.zombie1n 1.0.1 | 1 | 0% | 1 |
| css.Delitioner 0.11 | 0 | 0% | 2 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 265 rounds): 249111 melee ticks, 352990 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 42 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 42 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 74944 sent, 68483 reached their opponent, 9577 virtual hits (14.0% of those reached).

## Melee bench: F05

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 237 over 8 battles (29.6 per battle, most in one battle 34). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.3 | 82.0 | 88 / 280 | 2.62 | 16.6% | 34797 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| cb.fire.Firestarter 2.0f | 1.6 | 17.5% | 122 |
| hadur117.Hadur 3.27aa | 2.0 | 16.6% | 88 |
| justin.DemonicRage 3.4 | 2.4 | 16.6% | 62 |
| wompi.Numbat 2.1 | 4.0 | 12.1% | 8 |
| ms.Ares 0.19 | 5.4 | 9.2% | 0 |
| axeBots.HataMoto 3.09 | 5.6 | 9.1% | 0 |
| supersample.SuperBoxBot 1.0 | 7.3 | 5.7% | 0 |
| davidalves.net.DuelistMicroMelee 1.4 | 7.8 | 5.3% | 0 |
| Queens_teamrobot.UltraRazor 1.0 | 9.4 | 4.0% | 0 |
| GarmBox.Oranges 1.0 | 9.6 | 4.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 66.2 | 82.2 | 15 / 35 | 4209 |
| 2 | 3 | 65.3 | 79.0 | 8 / 35 | 4196 |
| 3 | 2 | 68.0 | 86.0 | 14 / 35 | 4560 |
| 4 | 1 | 67.8 | 84.1 | 14 / 35 | 4778 |
| 5 | 3 | 63.3 | 74.3 | 5 / 35 | 3955 |
| 6 | 2 | 66.4 | 83.5 | 10 / 35 | 4215 |
| 7 | 1 | 67.1 | 83.2 | 13 / 35 | 4556 |
| 8 | 2 | 66.3 | 83.5 | 9 / 35 | 4328 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| cb.fire.Firestarter 2.0f | 58 | 28% |
| justin.DemonicRage 3.4 | 55 | 71% |
| wompi.Numbat 2.1 | 22 | 91% |
| axeBots.HataMoto 3.09 | 11 | 100% |
| ms.Ares 0.19 | 2 | 100% |

Hadur died in 193 of 280 rounds, at a mean tick of 1012. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| cb.fire.Firestarter 2.0f | 74 | 38% | 93 |
| justin.DemonicRage 3.4 | 63 | 33% | 92 |
| wompi.Numbat 2.1 | 33 | 17% | 54 |
| ms.Ares 0.19 | 12 | 6% | 15 |
| axeBots.HataMoto 3.09 | 7 | 4% | 20 |
| supersample.SuperBoxBot 1.0 | 2 | 1% | 2 |
| davidalves.net.DuelistMicroMelee 1.4 | 1 | 1% | 2 |
| GarmBox.Oranges 1.0 | 1 | 1% | 1 |
| Queens_teamrobot.UltraRazor 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 265 rounds): 202894 melee ticks, 99777 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 58 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 58 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 60553 sent, 53819 reached their opponent, 8457 virtual hits (15.7% of those reached).

## Melee bench: F06

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 272 over 8 battles (34.0 per battle, most in one battle 41). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.2 | 91.4 | 194 / 280 | 1.77 | 20.6% | 46688 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 20.6% | 194 |
| jekl.StoneGhost 0.7 | 2.0 | 14.6% | 32 |
| origin.SleepSiphon 1.7b | 3.1 | 13.6% | 40 |
| pe.minimelee.SandboxMiniMelee 1.1 | 4.4 | 11.4% | 10 |
| mld.Wisdom 1.0 | 4.6 | 10.5% | 2 |
| gg.Wolverine 2.0 | 5.9 | 8.6% | 2 |
| ers.nano.hawk.HawkLA 3.0m | 7.6 | 6.6% | 1 |
| DBall.NUKE 0.1 | 7.8 | 6.0% | 0 |
| spinnercat.Omen 1.0 | 8.6 | 5.5% | 0 |
| sample.Fire 1.0 | 10.0 | 2.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.9 | 87.9 | 21 / 35 | 5448 |
| 2 | 1 | 70.1 | 88.3 | 22 / 35 | 5647 |
| 3 | 1 | 70.8 | 90.2 | 22 / 35 | 5924 |
| 4 | 1 | 72.7 | 94.0 | 28 / 35 | 6419 |
| 5 | 1 | 71.8 | 93.0 | 25 / 35 | 6106 |
| 6 | 1 | 71.3 | 91.7 | 26 / 35 | 5550 |
| 7 | 1 | 71.7 | 94.0 | 25 / 35 | 5866 |
| 8 | 1 | 71.1 | 92.4 | 25 / 35 | 5728 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| jekl.StoneGhost 0.7 | 81 | 88% |
| origin.SleepSiphon 1.7b | 62 | 90% |
| pe.minimelee.SandboxMiniMelee 1.1 | 49 | 92% |
| gg.Wolverine 2.0 | 8 | 100% |
| ers.nano.hawk.HawkLA 3.0m | 6 | 100% |
| mld.Wisdom 1.0 | 4 | 100% |
| DBall.NUKE 0.1 | 2 | 100% |
| spinnercat.Omen 1.0 | 1 | 100% |
| sample.Fire 1.0 | 1 | 100% |

Hadur died in 88 of 280 rounds, at a mean tick of 827. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| jekl.StoneGhost 0.7 | 32 | 36% | 78 |
| origin.SleepSiphon 1.7b | 25 | 28% | 90 |
| pe.minimelee.SandboxMiniMelee 1.1 | 11 | 13% | 54 |
| mld.Wisdom 1.0 | 7 | 8% | 20 |
| gg.Wolverine 2.0 | 5 | 6% | 13 |
| ers.nano.hawk.HawkLA 3.0m | 4 | 5% | 16 |
| spinnercat.Omen 1.0 | 2 | 2% | 3 |
| DBall.NUKE 0.1 | 1 | 1% | 5 |
| sample.Fire 1.0 | 0 | 0% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 265 rounds): 192896 melee ticks, 61676 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 41 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 41 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 58658 sent, 52272 reached their opponent, 10701 virtual hits (20.5% of those reached).

## Melee bench: F07

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 185 over 8 battles (23.1 per battle, most in one battle 27). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.7 | 95.2 | 194 / 280 | 1.43 | 22.0% | 56109 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 22.0% | 194 |
| rsalesc.melee.Monk 0.3.6c | 2.3 | 16.4% | 36 |
| rtk.Tachikoma 1.0 | 2.8 | 15.3% | 28 |
| oog.melee.CapuletDroid 1.1 | 4.4 | 11.3% | 5 |
| franzor.Lizt 1.3.1 | 4.6 | 10.9% | 17 |
| lrem.micro.MoggFanatic 0.2 | 6.1 | 8.1% | 0 |
| exauge.GateKeeper 1.1.121g | 6.9 | 7.4% | 0 |
| skm.PateranBotlock2 1.0 | 8.0 | 4.5% | 0 |
| sample.Target 1.0 | 9.5 | 2.2% | 0 |
| drd.Dreadknoght 0.9 | 9.5 | 1.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.5 | 96.5 | 26 / 35 | 7606 |
| 2 | 1 | 73.4 | 94.9 | 23 / 35 | 6867 |
| 3 | 1 | 72.5 | 92.7 | 22 / 35 | 6189 |
| 4 | 1 | 74.5 | 97.5 | 27 / 35 | 7295 |
| 5 | 1 | 73.5 | 94.9 | 23 / 35 | 7413 |
| 6 | 1 | 73.3 | 95.6 | 22 / 35 | 6693 |
| 7 | 1 | 72.8 | 92.7 | 24 / 35 | 6530 |
| 8 | 1 | 74.8 | 96.8 | 27 / 35 | 7516 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rtk.Tachikoma 1.0 | 98 | 79% |
| rsalesc.melee.Monk 0.3.6c | 79 | 68% |
| oog.melee.CapuletDroid 1.1 | 43 | 91% |
| franzor.Lizt 1.3.1 | 36 | 67% |

Hadur died in 86 of 280 rounds, at a mean tick of 1501. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rsalesc.melee.Monk 0.3.6c | 34 | 40% | 104 |
| rtk.Tachikoma 1.0 | 33 | 38% | 111 |
| franzor.Lizt 1.3.1 | 14 | 16% | 3 |
| oog.melee.CapuletDroid 1.1 | 4 | 5% | 50 |
| lrem.micro.MoggFanatic 0.2 | 1 | 1% | 6 |
| exauge.GateKeeper 1.1.121g | 0 | 0% | 5 |
| skm.PateranBotlock2 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 264 rounds): 241882 melee ticks, 191040 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 40 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 40 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 70231 sent, 63814 reached their opponent, 12043 virtual hits (18.9% of those reached).

## Melee bench: F08

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 420 over 8 battles (52.5 per battle, most in one battle 61). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.9 | 93.3 | 209 / 280 | 1.60 | 20.8% | 44174 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 20.8% | 209 |
| tm.Yuugao 1.0 | 2.3 | 13.5% | 27 |
| shrub.Vapour v159 | 2.9 | 12.0% | 21 |
| Krabb.sliNk.Garm 0.9u | 3.9 | 10.8% | 10 |
| com.spp.robocode.MostlyHarmless 010 | 5.4 | 9.6% | 6 |
| m3thos.Eva00 1.1 | 6.1 | 8.1% | 2 |
| jwst.DAD.DarkAndDarker 1.1 | 6.6 | 7.8% | 5 |
| qualidafial.MajorDick 1.0.1 | 7.9 | 6.7% | 0 |
| SHAM.WOW 1.4 | 9.4 | 5.4% | 0 |
| zyx.nano.BacillusComma 1.0 | 9.6 | 5.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.8 | 90.2 | 22 / 35 | 5305 |
| 2 | 1 | 71.7 | 94.9 | 26 / 35 | 6047 |
| 3 | 1 | 69.5 | 92.4 | 23 / 35 | 4826 |
| 4 | 1 | 71.2 | 91.4 | 28 / 35 | 5747 |
| 5 | 1 | 70.2 | 89.8 | 23 / 35 | 5565 |
| 6 | 1 | 71.0 | 96.2 | 28 / 35 | 5144 |
| 7 | 1 | 71.4 | 93.3 | 29 / 35 | 5593 |
| 8 | 1 | 72.7 | 98.1 | 30 / 35 | 5947 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| tm.Yuugao 1.0 | 81 | 86% |
| shrub.Vapour v159 | 50 | 82% |
| Krabb.sliNk.Garm 0.9u | 50 | 90% |
| com.spp.robocode.MostlyHarmless 010 | 26 | 88% |
| jwst.DAD.DarkAndDarker 1.1 | 13 | 69% |
| m3thos.Eva00 1.1 | 12 | 100% |
| qualidafial.MajorDick 1.0.1 | 6 | 100% |
| SHAM.WOW 1.4 | 1 | 100% |
| zyx.nano.BacillusComma 1.0 | 1 | 100% |

Hadur died in 71 of 280 rounds, at a mean tick of 895. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| tm.Yuugao 1.0 | 24 | 34% | 95 |
| shrub.Vapour v159 | 20 | 28% | 61 |
| Krabb.sliNk.Garm 0.9u | 10 | 14% | 42 |
| com.spp.robocode.MostlyHarmless 010 | 8 | 11% | 35 |
| jwst.DAD.DarkAndDarker 1.1 | 5 | 7% | 19 |
| SHAM.WOW 1.4 | 1 | 1% | 9 |
| m3thos.Eva00 1.1 | 1 | 1% | 9 |
| zyx.nano.BacillusComma 1.0 | 1 | 1% | 6 |
| qualidafial.MajorDick 1.0.1 | 1 | 1% | 4 |

Posture (Hadur's M records, 265 rounds): 193744 melee ticks, 78440 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 55 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 55 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 61977 sent, 55405 reached their opponent, 9680 virtual hits (17.5% of those reached).

## Melee bench: F09

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 286 over 8 battles (35.8 per battle, most in one battle 42). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 65.6 | 80.5 | 118 / 280 | 2.75 | 16.6% | 30331 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| positive.Portia 1.26e | 1.4 | 17.0% | 101 |
| hadur117.Hadur 3.27aa | 1.6 | 16.6% | 118 |
| kc.micro.Figment 1.0 | 3.0 | 14.0% | 32 |
| pedersen.Grishnakh 1.0 | 4.4 | 10.5% | 16 |
| yagami.Tidus 0.11 | 4.6 | 10.5% | 1 |
| dft.Calliope 5.6 | 6.5 | 8.2% | 6 |
| mc2.enemy.Original 0.9 | 6.5 | 8.3% | 6 |
| step.nanoPri 1.0 | 8.4 | 5.6% | 0 |
| robar.nano.Assertive_Melee 0.2 | 8.6 | 5.1% | 0 |
| rdm.Dueler 0.4x | 10.0 | 4.3% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 65.0 | 79.0 | 12 / 35 | 3737 |
| 2 | 1 | 66.2 | 81.3 | 16 / 35 | 4026 |
| 3 | 1 | 67.2 | 85.1 | 19 / 35 | 4027 |
| 4 | 1 | 65.6 | 81.3 | 18 / 35 | 3626 |
| 5 | 2 | 66.0 | 80.3 | 14 / 35 | 3952 |
| 6 | 2 | 65.2 | 80.3 | 12 / 35 | 3790 |
| 7 | 2 | 64.7 | 78.4 | 14 / 35 | 3474 |
| 8 | 2 | 64.8 | 78.4 | 13 / 35 | 3699 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| positive.Portia 1.26e | 74 | 64% |
| kc.micro.Figment 1.0 | 49 | 92% |
| pedersen.Grishnakh 1.0 | 13 | 54% |
| yagami.Tidus 0.11 | 9 | 100% |
| mc2.enemy.Original 0.9 | 8 | 100% |
| dft.Calliope 5.6 | 3 | 33% |
| step.nanoPri 1.0 | 1 | 100% |

Hadur died in 163 of 280 rounds, at a mean tick of 787. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| positive.Portia 1.26e | 53 | 33% | 107 |
| kc.micro.Figment 1.0 | 33 | 20% | 73 |
| pedersen.Grishnakh 1.0 | 22 | 13% | 27 |
| mc2.enemy.Original 0.9 | 18 | 11% | 28 |
| yagami.Tidus 0.11 | 16 | 10% | 21 |
| dft.Calliope 5.6 | 8 | 5% | 10 |
| robar.nano.Assertive_Melee 0.2 | 7 | 4% | 7 |
| step.nanoPri 1.0 | 3 | 2% | 4 |
| rdm.Dueler 0.4x | 2 | 1% | 2 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 267 rounds): 196202 melee ticks, 63180 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 95 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 95 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 62885 sent, 56555 reached their opponent, 7794 virtual hits (13.8% of those reached).

## Melee bench: F10

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 365 over 8 battles (45.6 per battle, most in one battle 53). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.0 | 96.2 | 233 / 280 | 1.34 | 21.4% | 48466 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 21.4% | 233 |
| DTF.Kludgy 1.2b | 2.5 | 13.8% | 24 |
| ne.Chimera 1.2 | 3.3 | 12.6% | 6 |
| ejb.Polaris 1.0.1 | 3.3 | 12.5% | 12 |
| tvv.micro.Antares 1.1.1 | 5.5 | 9.8% | 0 |
| vStar.RAFzilla 2.15 | 5.5 | 9.9% | 3 |
| kurios.DOSexe .9b | 7.3 | 6.1% | 0 |
| sam.Samspin 1.0 | 8.1 | 5.1% | 0 |
| Grystrion.RandomTrackerNOREV 1.0 | 8.8 | 4.8% | 0 |
| donjezza.Muncho 1.0 | 9.9 | 4.1% | 2 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.2 | 94.0 | 27 / 35 | 5958 |
| 2 | 1 | 71.9 | 95.9 | 29 / 35 | 6017 |
| 3 | 1 | 71.0 | 94.0 | 27 / 35 | 5800 |
| 4 | 1 | 72.1 | 98.1 | 29 / 35 | 5837 |
| 5 | 1 | 72.7 | 95.2 | 31 / 35 | 6531 |
| 6 | 1 | 72.3 | 97.5 | 29 / 35 | 6012 |
| 7 | 1 | 72.9 | 98.4 | 31 / 35 | 6375 |
| 8 | 1 | 72.0 | 96.8 | 30 / 35 | 5936 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| DTF.Kludgy 1.2b | 96 | 81% |
| ejb.Polaris 1.0.1 | 75 | 93% |
| ne.Chimera 1.2 | 39 | 95% |
| vStar.RAFzilla 2.15 | 23 | 96% |
| tvv.micro.Antares 1.1.1 | 19 | 100% |
| kurios.DOSexe .9b | 5 | 100% |
| donjezza.Muncho 1.0 | 2 | 50% |
| sam.Samspin 1.0 | 1 | 100% |

Hadur died in 47 of 280 rounds, at a mean tick of 968. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| DTF.Kludgy 1.2b | 24 | 51% | 91 |
| ejb.Polaris 1.0.1 | 9 | 19% | 75 |
| ne.Chimera 1.2 | 5 | 11% | 41 |
| vStar.RAFzilla 2.15 | 3 | 6% | 23 |
| tvv.micro.Antares 1.1.1 | 3 | 6% | 17 |
| donjezza.Muncho 1.0 | 2 | 4% | 3 |
| Grystrion.RandomTrackerNOREV 1.0 | 1 | 2% | 2 |
| kurios.DOSexe .9b | 0 | 0% | 16 |
| sam.Samspin 1.0 | 0 | 0% | 7 |

Posture (Hadur's M records, 266 rounds): 188790 melee ticks, 93837 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 81 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 81 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 60546 sent, 54095 reached their opponent, 9855 virtual hits (18.2% of those reached).

## Melee bench: F11

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 332 over 8 battles (41.5 per battle, most in one battle 50). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.5 | 86.7 | 145 / 280 | 2.19 | 18.1% | 34532 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 18.1% | 145 |
| rz.Aleph 0.34 | 2.0 | 16.1% | 76 |
| cx.mini.Nimrod 0.55 | 3.1 | 12.1% | 20 |
| djc.DynaBot 0.1.1 | 3.9 | 10.8% | 14 |
| br2.MobyDickBot 1.6 | 5.5 | 9.1% | 6 |
| rdt199.Warlord 0.73 | 5.9 | 8.5% | 12 |
| uji.YellohFellah 1.0 | 6.6 | 8.3% | 8 |
| KiraNL.Chupacabra 0.4 | 8.0 | 7.0% | 1 |
| jeremyreeder.Vincent 2011.12.09 | 9.3 | 5.6% | 0 |
| stelo.MirrorNano 1.3 | 9.8 | 4.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 65.3 | 83.2 | 15 / 35 | 3780 |
| 2 | 1 | 67.6 | 86.3 | 19 / 35 | 4348 |
| 3 | 1 | 65.5 | 82.2 | 14 / 35 | 4058 |
| 4 | 1 | 67.9 | 88.9 | 16 / 35 | 4383 |
| 5 | 1 | 69.7 | 90.8 | 22 / 35 | 4789 |
| 6 | 1 | 66.6 | 82.5 | 20 / 35 | 4075 |
| 7 | 1 | 69.3 | 91.4 | 22 / 35 | 4729 |
| 8 | 1 | 68.2 | 88.6 | 17 / 35 | 4370 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rz.Aleph 0.34 | 80 | 78% |
| djc.DynaBot 0.1.1 | 32 | 81% |
| cx.mini.Nimrod 0.55 | 30 | 80% |
| rdt199.Warlord 0.73 | 19 | 68% |
| br2.MobyDickBot 1.6 | 15 | 67% |
| uji.YellohFellah 1.0 | 12 | 83% |

Hadur died in 135 of 280 rounds, at a mean tick of 869. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rz.Aleph 0.34 | 56 | 41% | 117 |
| cx.mini.Nimrod 0.55 | 20 | 15% | 41 |
| djc.DynaBot 0.1.1 | 20 | 15% | 38 |
| rdt199.Warlord 0.73 | 12 | 9% | 27 |
| br2.MobyDickBot 1.6 | 12 | 9% | 26 |
| stelo.MirrorNano 1.3 | 6 | 4% | 7 |
| uji.YellohFellah 1.0 | 4 | 3% | 14 |
| KiraNL.Chupacabra 0.4 | 4 | 3% | 5 |
| jeremyreeder.Vincent 2011.12.09 | 1 | 1% | 4 |

Posture (Hadur's M records, 266 rounds): 208780 melee ticks, 62827 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 40 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 40 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 66169 sent, 59550 reached their opponent, 7664 virtual hits (12.9% of those reached).

## Melee bench: F12

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 311 over 8 battles (38.9 per battle, most in one battle 45). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.1 | 86.7 | 175 / 280 | 2.20 | 18.6% | 34059 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 18.6% | 175 |
| bts.wiki.RipCurl 0.9b | 2.9 | 13.2% | 31 |
| darkcanuck.Leon 1.01 | 3.3 | 12.4% | 21 |
| nat.PallasHawk 1.0 | 3.4 | 12.6% | 28 |
| brainfade.melee.Genghis 0.36 | 4.5 | 11.0% | 15 |
| jrm.Test0 1.0 | 6.4 | 7.8% | 3 |
| cs.sheldor.Talon 1.1 | 6.9 | 7.3% | 3 |
| jp.Perpy 16.0 | 8.1 | 6.2% | 0 |
| stuff.Vlad 0.1 | 9.3 | 5.4% | 1 |
| jaybot.bots.Oddball 4.0 | 9.4 | 5.5% | 3 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.6 | 91.1 | 25 / 35 | 4544 |
| 2 | 1 | 66.8 | 83.5 | 19 / 35 | 4084 |
| 3 | 1 | 67.9 | 84.1 | 20 / 35 | 4486 |
| 4 | 1 | 69.6 | 90.8 | 24 / 35 | 4558 |
| 5 | 1 | 66.7 | 83.5 | 18 / 35 | 4048 |
| 6 | 1 | 68.5 | 88.3 | 25 / 35 | 4009 |
| 7 | 1 | 69.4 | 90.8 | 25 / 35 | 4454 |
| 8 | 1 | 66.1 | 81.6 | 19 / 35 | 3876 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| nat.PallasHawk 1.0 | 59 | 81% |
| darkcanuck.Leon 1.01 | 57 | 86% |
| bts.wiki.RipCurl 0.9b | 52 | 85% |
| brainfade.melee.Genghis 0.36 | 22 | 86% |
| jaybot.bots.Oddball 4.0 | 5 | 100% |
| cs.sheldor.Talon 1.1 | 5 | 100% |
| stuff.Vlad 0.1 | 3 | 67% |
| jp.Perpy 16.0 | 2 | 100% |
| jrm.Test0 1.0 | 2 | 50% |

Hadur died in 105 of 280 rounds, at a mean tick of 646. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| nat.PallasHawk 1.0 | 23 | 22% | 71 |
| bts.wiki.RipCurl 0.9b | 21 | 20% | 52 |
| darkcanuck.Leon 1.01 | 20 | 19% | 79 |
| brainfade.melee.Genghis 0.36 | 16 | 15% | 30 |
| cs.sheldor.Talon 1.1 | 11 | 10% | 18 |
| jrm.Test0 1.0 | 7 | 7% | 12 |
| jp.Perpy 16.0 | 4 | 4% | 6 |
| jaybot.bots.Oddball 4.0 | 2 | 2% | 9 |
| stuff.Vlad 0.1 | 1 | 1% | 3 |

Posture (Hadur's M records, 267 rounds): 169024 melee ticks, 53898 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 86 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 86 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 57112 sent, 50390 reached their opponent, 8061 virtual hits (16.0% of those reached).

## Melee bench: F13

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 276 over 8 battles (34.5 per battle, most in one battle 39). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.3 | 82.3 | 119 / 280 | 2.59 | 16.7% | 35498 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.4 | 16.7% | 119 |
| ags.Glacier 0.2.11 | 2.1 | 15.9% | 42 |
| mn.Combat 3.25.0 | 2.5 | 16.0% | 84 |
| shinh.Entangled 0.3 | 4.4 | 11.8% | 23 |
| gh.micro.Gruweltje 0.7 | 4.6 | 11.6% | 12 |
| apc.Colossus2 0.17 | 6.3 | 8.1% | 0 |
| stelo.Wang 1.0 | 6.8 | 7.0% | 1 |
| maribo.FollowFire 1 | 8.1 | 5.0% | 0 |
| ayk.WallHugger 1.0 | 8.9 | 4.7% | 0 |
| sample.Tracker 1.0 | 10.0 | 3.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 65.6 | 81.3 | 8 / 35 | 4556 |
| 2 | 1 | 67.8 | 87.9 | 19 / 35 | 4454 |
| 3 | 1 | 67.8 | 86.7 | 17 / 35 | 4706 |
| 4 | 3 | 63.2 | 73.7 | 12 / 35 | 3941 |
| 5 | 1 | 66.3 | 82.2 | 15 / 35 | 4410 |
| 6 | 1 | 66.9 | 80.3 | 17 / 35 | 4781 |
| 7 | 1 | 65.9 | 81.3 | 15 / 35 | 4374 |
| 8 | 1 | 66.8 | 85.4 | 16 / 35 | 4276 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| mn.Combat 3.25.0 | 67 | 72% |
| ags.Glacier 0.2.11 | 61 | 75% |
| shinh.Entangled 0.3 | 21 | 81% |
| gh.micro.Gruweltje 0.7 | 10 | 60% |
| stelo.Wang 1.0 | 2 | 100% |

Hadur died in 162 of 280 rounds, at a mean tick of 795. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| ags.Glacier 0.2.11 | 52 | 32% | 86 |
| mn.Combat 3.25.0 | 45 | 28% | 99 |
| gh.micro.Gruweltje 0.7 | 25 | 15% | 35 |
| shinh.Entangled 0.3 | 24 | 15% | 39 |
| stelo.Wang 1.0 | 6 | 4% | 8 |
| apc.Colossus2 0.17 | 4 | 2% | 6 |
| maribo.FollowFire 1 | 4 | 2% | 3 |
| ayk.WallHugger 1.0 | 1 | 1% | 3 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 268 rounds): 186547 melee ticks, 84310 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 88 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (268 rounds): longest scan gap while four or more were alive 88 ticks (268 rounds over 8); rounds whose longest gap at any count was over 8: 268; robots dropped as dead without a death event: 0.

Targeting waves (268 rounds): 54122 sent, 47212 reached their opponent, 7323 virtual hits (15.5% of those reached).

## Melee bench: F14

hadur117.Hadur 3.27aa against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 267 over 8 battles (33.4 per battle, most in one battle 38). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.5 | 97.6 | 253 / 280 | 1.19 | 24.8% | 51450 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 24.8% | 253 |
| simonton.micro.Sprout 1.1.3 | 2.0 | 16.3% | 17 |
| sanyi.mikrobi.Roberto 1.0 | 3.4 | 11.5% | 4 |
| Lo_Ian.Gandalf_V4 4.0 | 4.4 | 10.9% | 2 |
| co.edu.usb.rc.LidisTron 1.0 | 5.5 | 9.8% | 0 |
| dmh.robocode.robot.RedDwarf 0.4 | 5.6 | 9.6% | 1 |
| sheldor.micro.PointInLineRRAL 1.0 | 6.1 | 9.2% | 2 |
| pa.Improved 1.0 | 8.0 | 6.2% | 1 |
| sample.TrackFire 1.0 | 9.0 | 1.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.5 | 96.8 | 32 / 35 | 6481 |
| 2 | 1 | 73.0 | 94.6 | 29 / 35 | 6235 |
| 3 | 1 | 73.3 | 97.9 | 30 / 35 | 6183 |
| 4 | 1 | 73.8 | 97.1 | 32 / 35 | 6595 |
| 5 | 1 | 73.5 | 97.1 | 32 / 35 | 6498 |
| 6 | 1 | 73.7 | 99.3 | 33 / 35 | 6330 |
| 7 | 1 | 73.7 | 98.9 | 32 / 35 | 6544 |
| 8 | 1 | 73.9 | 98.9 | 33 / 35 | 6584 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| simonton.micro.Sprout 1.1.3 | 157 | 92% |
| sanyi.mikrobi.Roberto 1.0 | 50 | 96% |
| sheldor.micro.PointInLineRRAL 1.0 | 23 | 96% |
| co.edu.usb.rc.LidisTron 1.0 | 17 | 100% |
| Lo_Ian.Gandalf_V4 4.0 | 14 | 93% |
| dmh.robocode.robot.RedDwarf 0.4 | 8 | 88% |
| pa.Improved 1.0 | 2 | 100% |

Hadur died in 27 of 280 rounds, at a mean tick of 783. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| simonton.micro.Sprout 1.1.3 | 15 | 56% | 145 |
| sanyi.mikrobi.Roberto 1.0 | 4 | 15% | 55 |
| sheldor.micro.PointInLineRRAL 1.0 | 3 | 11% | 33 |
| co.edu.usb.rc.LidisTron 1.0 | 2 | 7% | 16 |
| dmh.robocode.robot.RedDwarf 0.4 | 2 | 7% | 15 |
| Lo_Ian.Gandalf_V4 4.0 | 1 | 4% | 8 |
| pa.Improved 1.0 | 0 | 0% | 4 |
| sample.TrackFire 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 264 rounds): 164106 melee ticks, 69588 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 48 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 48 ticks (263 rounds over 8); rounds whose longest gap at any count was over 8: 263; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 47356 sent, 41755 reached their opponent, 10063 virtual hits (24.1% of those reached).

## Melee bench: F15

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 320 over 8 battles (40.0 per battle, most in one battle 53). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.9 | 88.5 | 176 / 280 | 2.04 | 19.7% | 43534 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 19.7% | 176 |
| kawigi.micro.Shiz 1.1 | 2.4 | 13.3% | 23 |
| emp.Yngwie 1.11 | 2.9 | 13.0% | 48 |
| mld.DustBunny 3.8 | 4.1 | 12.1% | 4 |
| cb.nano.Insomnia 1.0 | 4.8 | 10.7% | 11 |
| kawigi.robot.Girl 1.2 | 5.9 | 9.4% | 17 |
| lambdaxy.TBot 0.1 | 7.6 | 6.7% | 0 |
| Grystrion.TrackerWO 1.0 | 7.6 | 6.3% | 1 |
| divineomega.TrialBot 0.003 | 9.1 | 4.7% | 0 |
| com.cgarias.rc.AdvancedTrackerII 1.0 | 9.6 | 4.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.6 | 91.1 | 25 / 35 | 5517 |
| 2 | 1 | 68.8 | 85.7 | 18 / 35 | 5332 |
| 3 | 1 | 71.5 | 91.7 | 25 / 35 | 5980 |
| 4 | 1 | 68.5 | 85.4 | 23 / 35 | 4864 |
| 5 | 1 | 69.6 | 87.0 | 20 / 35 | 5590 |
| 6 | 1 | 69.4 | 88.3 | 21 / 35 | 5140 |
| 7 | 1 | 71.3 | 92.1 | 25 / 35 | 5748 |
| 8 | 1 | 69.3 | 86.7 | 19 / 35 | 5363 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| emp.Yngwie 1.11 | 60 | 83% |
| kawigi.micro.Shiz 1.1 | 50 | 92% |
| kawigi.robot.Girl 1.2 | 38 | 87% |
| mld.DustBunny 3.8 | 26 | 96% |
| cb.nano.Insomnia 1.0 | 16 | 81% |
| divineomega.TrialBot 0.003 | 4 | 100% |
| Grystrion.TrackerWO 1.0 | 3 | 67% |
| lambdaxy.TBot 0.1 | 2 | 100% |
| com.cgarias.rc.AdvancedTrackerII 1.0 | 1 | 100% |

Hadur died in 104 of 280 rounds, at a mean tick of 900. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| emp.Yngwie 1.11 | 30 | 29% | 110 |
| cb.nano.Insomnia 1.0 | 18 | 17% | 27 |
| mld.DustBunny 3.8 | 16 | 15% | 51 |
| kawigi.micro.Shiz 1.1 | 16 | 15% | 41 |
| kawigi.robot.Girl 1.2 | 16 | 15% | 28 |
| Grystrion.TrackerWO 1.0 | 5 | 5% | 8 |
| divineomega.TrialBot 0.003 | 3 | 3% | 8 |
| lambdaxy.TBot 0.1 | 0 | 0% | 3 |
| com.cgarias.rc.AdvancedTrackerII 1.0 | 0 | 0% | 2 |

Posture (Hadur's M records, 264 rounds): 214985 melee ticks, 72498 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 49 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 49 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 2.

Targeting waves (264 rounds): 68593 sent, 62128 reached their opponent, 9492 virtual hits (15.3% of those reached).

## Melee bench: F16

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 323 over 8 battles (40.4 per battle, most in one battle 49). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.4 | 91.2 | 192 / 280 | 1.79 | 20.7% | 47588 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 20.7% | 192 |
| gh.Griezel 0.5.2 | 2.1 | 15.9% | 43 |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 2.9 | 14.1% | 7 |
| techdude.forest.FlamingForest 1.1 | 4.0 | 10.3% | 26 |
| bvh.fnr.Fenrir 0.36l | 5.3 | 9.0% | 4 |
| tvv.nano.Polaris 1.2 | 5.9 | 8.8% | 5 |
| stelo.IntrinsicVolatility 1.4 | 6.9 | 7.5% | 1 |
| repositorio.NanoStep 1.0 | 8.6 | 4.9% | 1 |
| asd.Cthulhu 1.3 | 8.8 | 4.7% | 0 |
| divineomega.DivineBot 1.9.4.5 | 9.6 | 4.1% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.1 | 92.7 | 24 / 35 | 6354 |
| 2 | 1 | 70.7 | 88.9 | 22 / 35 | 5896 |
| 3 | 1 | 73.3 | 95.2 | 29 / 35 | 6519 |
| 4 | 1 | 71.3 | 91.7 | 23 / 35 | 5705 |
| 5 | 1 | 72.1 | 94.3 | 25 / 35 | 6129 |
| 6 | 1 | 70.1 | 87.3 | 22 / 35 | 5668 |
| 7 | 1 | 70.8 | 89.8 | 22 / 35 | 5919 |
| 8 | 1 | 70.5 | 89.5 | 25 / 35 | 5398 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| gh.Griezel 0.5.2 | 117 | 85% |
| techdude.forest.FlamingForest 1.1 | 49 | 90% |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 24 | 96% |
| tvv.nano.Polaris 1.2 | 11 | 91% |
| stelo.IntrinsicVolatility 1.4 | 6 | 83% |
| bvh.fnr.Fenrir 0.36l | 6 | 100% |
| divineomega.DivineBot 1.9.4.5 | 4 | 100% |
| asd.Cthulhu 1.3 | 1 | 100% |
| repositorio.NanoStep 1.0 | 1 | 0% |

Hadur died in 88 of 280 rounds, at a mean tick of 1000. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| gh.Griezel 0.5.2 | 31 | 35% | 127 |
| bvh.fnr.Fenrir 0.36l | 13 | 15% | 19 |
| techdude.forest.FlamingForest 1.1 | 12 | 14% | 53 |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 12 | 14% | 32 |
| stelo.IntrinsicVolatility 1.4 | 6 | 7% | 16 |
| asd.Cthulhu 1.3 | 5 | 6% | 5 |
| divineomega.DivineBot 1.9.4.5 | 4 | 5% | 9 |
| tvv.nano.Polaris 1.2 | 3 | 3% | 13 |
| repositorio.NanoStep 1.0 | 2 | 2% | 6 |

Posture (Hadur's M records, 265 rounds): 230307 melee ticks, 97418 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 45 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 45 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 72655 sent, 66326 reached their opponent, 10713 virtual hits (16.2% of those reached).

## Melee bench: F17

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 320 over 8 battles (40.0 per battle, most in one battle 46). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.8 | 91.3 | 198 / 280 | 1.78 | 21.2% | 51507 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 21.2% | 198 |
| oog.melee.Mercutio 1.0 | 2.5 | 13.0% | 30 |
| et.Predator 1.8 | 2.6 | 13.1% | 18 |
| cx.BlestPain 1.41 | 3.9 | 11.8% | 21 |
| ahf.NanoAndrew .4 | 5.4 | 9.8% | 7 |
| maribo.melee.BMV 0.1 | 6.3 | 8.9% | 3 |
| nic.Nicator 2.4 | 6.4 | 9.0% | 3 |
| edu.otg.spr.TheTeacher 1.2 | 8.1 | 5.8% | 0 |
| tex.Longbot 0.4 | 8.9 | 5.2% | 0 |
| goblin.Bender 2.4 | 10.0 | 2.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.6 | 89.5 | 24 / 35 | 5875 |
| 2 | 1 | 72.0 | 90.2 | 25 / 35 | 6564 |
| 3 | 1 | 70.7 | 87.6 | 21 / 35 | 6415 |
| 4 | 1 | 71.3 | 90.8 | 25 / 35 | 6028 |
| 5 | 1 | 72.6 | 93.3 | 26 / 35 | 6898 |
| 6 | 1 | 72.4 | 92.4 | 23 / 35 | 6774 |
| 7 | 1 | 72.1 | 92.4 | 25 / 35 | 6674 |
| 8 | 1 | 72.6 | 94.6 | 29 / 35 | 6279 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| oog.melee.Mercutio 1.0 | 84 | 87% |
| et.Predator 1.8 | 70 | 84% |
| cx.BlestPain 1.41 | 45 | 89% |
| maribo.melee.BMV 0.1 | 9 | 89% |
| ahf.NanoAndrew .4 | 8 | 100% |
| edu.otg.spr.TheTeacher 1.2 | 5 | 100% |
| nic.Nicator 2.4 | 5 | 100% |

Hadur died in 82 of 280 rounds, at a mean tick of 907. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| et.Predator 1.8 | 29 | 35% | 77 |
| cx.BlestPain 1.41 | 17 | 21% | 68 |
| oog.melee.Mercutio 1.0 | 16 | 20% | 77 |
| ahf.NanoAndrew .4 | 9 | 11% | 24 |
| maribo.melee.BMV 0.1 | 4 | 5% | 12 |
| tex.Longbot 0.4 | 4 | 5% | 5 |
| edu.otg.spr.TheTeacher 1.2 | 2 | 2% | 6 |
| nic.Nicator 2.4 | 1 | 1% | 11 |

Posture (Hadur's M records, 264 rounds): 211141 melee ticks, 125245 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 81 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 81 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 68056 sent, 61750 reached their opponent, 12531 virtual hits (20.3% of those reached).

## Melee bench: F18

hadur117.Hadur 3.27aa against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 405 over 8 battles (50.6 per battle, most in one battle 59). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.4 | 94.2 | 229 / 280 | 1.46 | 23.4% | 41507 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 23.4% | 229 |
| agd.Mooserwirt2 2.7 | 2.3 | 13.8% | 18 |
| uji.DBH 1.1 | 2.9 | 12.6% | 9 |
| sigterm.Sigterm 1.0 | 4.9 | 10.1% | 11 |
| ratosh.Nobo 0.21 | 5.4 | 9.7% | 5 |
| spinnercat.Robovirus 2.718 | 5.4 | 9.7% | 3 |
| kawigi.mini.Fhqwhgads 1.1 | 6.3 | 8.9% | 3 |
| WarfaJibril.Jibril_Warfa_Andromeda 1.11 | 8.5 | 6.1% | 0 |
| stelo.WangRobot 1.0 | 8.5 | 5.8% | 2 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.6 | 93.2 | 28 / 35 | 4773 |
| 2 | 1 | 73.2 | 99.3 | 34 / 35 | 5436 |
| 3 | 1 | 71.1 | 92.5 | 26 / 35 | 5378 |
| 4 | 1 | 71.2 | 93.6 | 29 / 35 | 5172 |
| 5 | 1 | 69.9 | 90.7 | 26 / 35 | 4831 |
| 6 | 1 | 71.6 | 96.1 | 28 / 35 | 5080 |
| 7 | 1 | 72.0 | 94.6 | 29 / 35 | 5553 |
| 8 | 1 | 71.8 | 93.9 | 29 / 35 | 5284 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| uji.DBH 1.1 | 74 | 97% |
| agd.Mooserwirt2 2.7 | 69 | 91% |
| sigterm.Sigterm 1.0 | 45 | 87% |
| kawigi.mini.Fhqwhgads 1.1 | 17 | 88% |
| spinnercat.Robovirus 2.718 | 15 | 93% |
| ratosh.Nobo 0.21 | 14 | 93% |
| stelo.WangRobot 1.0 | 11 | 91% |
| WarfaJibril.Jibril_Warfa_Andromeda 1.11 | 3 | 100% |

Hadur died in 51 of 280 rounds, at a mean tick of 726. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| agd.Mooserwirt2 2.7 | 13 | 25% | 72 |
| ratosh.Nobo 0.21 | 10 | 20% | 31 |
| uji.DBH 1.1 | 9 | 18% | 66 |
| sigterm.Sigterm 1.0 | 7 | 14% | 32 |
| kawigi.mini.Fhqwhgads 1.1 | 4 | 8% | 26 |
| WarfaJibril.Jibril_Warfa_Andromeda 1.11 | 3 | 6% | 13 |
| stelo.WangRobot 1.0 | 3 | 6% | 7 |
| spinnercat.Robovirus 2.718 | 2 | 4% | 29 |

Posture (Hadur's M records, 265 rounds): 167678 melee ticks, 70879 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 80 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 80 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 51078 sent, 45278 reached their opponent, 9645 virtual hits (21.3% of those reached).

## Melee bench: F19

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 316 over 8 battles (39.5 per battle, most in one battle 46). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.2 | 98.8 | 269 / 280 | 1.11 | 23.1% | 53010 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 23.1% | 269 |
| davidalves.net.DuelistMiniMelee 1.2 | 2.0 | 14.8% | 3 |
| krillr.mini.JointStrike 2.0.0 | 3.9 | 11.4% | 0 |
| mld.Infinity 2.2 | 3.9 | 11.3% | 4 |
| erdnis.Rover 0.3 | 4.3 | 10.9% | 2 |
| patson.PatsonTestBot 1.0 | 6.3 | 8.2% | 1 |
| mbh.Mbh 0.1 | 7.0 | 7.3% | 0 |
| pac.ABC 2.1 | 7.8 | 6.5% | 1 |
| pbg.R2D2 1.0 | 9.0 | 5.3% | 0 |
| pedersen.Moron 2.0 | 10.0 | 1.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.7 | 100.0 | 35 / 35 | 6748 |
| 2 | 1 | 74.3 | 99.4 | 34 / 35 | 6574 |
| 3 | 1 | 74.1 | 98.4 | 33 / 35 | 6600 |
| 4 | 1 | 74.3 | 98.7 | 33 / 35 | 6772 |
| 5 | 1 | 74.3 | 100.0 | 35 / 35 | 6642 |
| 6 | 1 | 74.2 | 98.4 | 33 / 35 | 6609 |
| 7 | 1 | 73.1 | 95.2 | 31 / 35 | 6502 |
| 8 | 1 | 74.5 | 100.0 | 35 / 35 | 6563 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| davidalves.net.DuelistMiniMelee 1.2 | 162 | 99% |
| mld.Infinity 2.2 | 33 | 97% |
| krillr.mini.JointStrike 2.0.0 | 30 | 100% |
| erdnis.Rover 0.3 | 22 | 95% |
| pac.ABC 2.1 | 14 | 100% |
| patson.PatsonTestBot 1.0 | 9 | 89% |
| mbh.Mbh 0.1 | 2 | 100% |
| pbg.R2D2 1.0 | 1 | 100% |

Hadur died in 11 of 280 rounds, at a mean tick of 754. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| erdnis.Rover 0.3 | 3 | 27% | 41 |
| mld.Infinity 2.2 | 3 | 27% | 33 |
| krillr.mini.JointStrike 2.0.0 | 2 | 18% | 42 |
| davidalves.net.DuelistMiniMelee 1.2 | 1 | 9% | 94 |
| patson.PatsonTestBot 1.0 | 1 | 9% | 22 |
| pac.ABC 2.1 | 1 | 9% | 16 |
| mbh.Mbh 0.1 | 0 | 0% | 16 |
| pbg.R2D2 1.0 | 0 | 0% | 11 |

Posture (Hadur's M records, 264 rounds): 164339 melee ticks, 59528 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 55 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 55 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 54486 sent, 48137 reached their opponent, 10312 virtual hits (21.4% of those reached).

## Melee bench: F20

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 245 over 8 battles (30.6 per battle, most in one battle 34). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.7 | 94.7 | 220 / 280 | 1.48 | 22.1% | 52309 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 22.1% | 220 |
| trm.Wrekt 1.1.6.f | 2.0 | 15.1% | 31 |
| fwb.Nine 1.0.1 | 3.6 | 11.0% | 9 |
| catcat20.Rabbit 0.001 | 4.0 | 10.8% | 17 |
| nz.jdc.nano.GridFu 1.0 | 4.4 | 10.3% | 0 |
| m3thos.mini.Eva01 0.5.5 | 6.0 | 8.3% | 3 |
| bayen.nut.Squirrel 1.615 | 7.4 | 6.8% | 1 |
| ntc.ControlledChaos 1.1.4 | 8.3 | 5.7% | 0 |
| djdjdj.NanoSkunk10 1.0 | 8.4 | 6.0% | 0 |
| sample.MyFirstJuniorRobot 1.0 | 10.0 | 3.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.3 | 94.6 | 28 / 35 | 6897 |
| 2 | 1 | 73.6 | 96.8 | 31 / 35 | 6944 |
| 3 | 1 | 72.0 | 93.3 | 24 / 35 | 6255 |
| 4 | 1 | 72.8 | 95.9 | 27 / 35 | 6409 |
| 5 | 1 | 73.3 | 95.2 | 30 / 35 | 6859 |
| 6 | 1 | 72.3 | 94.9 | 26 / 35 | 6528 |
| 7 | 1 | 71.9 | 92.7 | 26 / 35 | 6156 |
| 8 | 1 | 72.4 | 94.0 | 28 / 35 | 6261 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| trm.Wrekt 1.1.6.f | 120 | 88% |
| fwb.Nine 1.0.1 | 57 | 96% |
| catcat20.Rabbit 0.001 | 42 | 88% |
| nz.jdc.nano.GridFu 1.0 | 14 | 100% |
| m3thos.mini.Eva01 0.5.5 | 7 | 100% |
| bayen.nut.Squirrel 1.615 | 1 | 100% |
| djdjdj.NanoSkunk10 1.0 | 1 | 100% |

Hadur died in 61 of 280 rounds, at a mean tick of 997. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| trm.Wrekt 1.1.6.f | 33 | 54% | 124 |
| catcat20.Rabbit 0.001 | 14 | 23% | 71 |
| fwb.Nine 1.0.1 | 7 | 11% | 28 |
| ntc.ControlledChaos 1.1.4 | 2 | 3% | 2 |
| nz.jdc.nano.GridFu 1.0 | 1 | 2% | 17 |
| m3thos.mini.Eva01 0.5.5 | 1 | 2% | 17 |
| bayen.nut.Squirrel 1.615 | 1 | 2% | 11 |
| djdjdj.NanoSkunk10 1.0 | 1 | 2% | 2 |
| sample.MyFirstJuniorRobot 1.0 | 0 | 0% | 7 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 264 rounds): 209567 melee ticks, 85045 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 32 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 32 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 1.

Targeting waves (264 rounds): 64690 sent, 58234 reached their opponent, 12323 virtual hits (21.2% of those reached).

## Melee bench: F21

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 225 over 8 battles (28.1 per battle, most in one battle 35). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.9 | 95.7 | 222 / 280 | 1.39 | 22.0% | 50663 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 22.0% | 222 |
| eem.EvBot v4.6.16 | 2.1 | 15.6% | 35 |
| dummy.mini.Scimitar 1.01 | 2.9 | 14.2% | 18 |
| cf.RiO.RiOx 4.2.1 | 4.0 | 11.1% | 2 |
| eld.Hmm 1.0 | 5.0 | 8.4% | 3 |
| oa.weak.BotherBot 0.1 | 6.3 | 7.2% | 0 |
| fire219.CatBot 1.0 | 7.3 | 6.3% | 0 |
| el.JumpShoot 0.2 | 8.1 | 5.8% | 0 |
| PSW.Relentless 0.1 | 8.6 | 5.3% | 0 |
| arthord.MannyPacquiao Beta | 9.8 | 4.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.4 | 95.2 | 28 / 35 | 6671 |
| 2 | 1 | 73.8 | 98.7 | 31 / 35 | 6648 |
| 3 | 1 | 73.0 | 97.8 | 30 / 35 | 6203 |
| 4 | 1 | 72.5 | 93.3 | 27 / 35 | 6272 |
| 5 | 1 | 73.0 | 96.8 | 27 / 35 | 6241 |
| 6 | 1 | 73.1 | 95.6 | 28 / 35 | 6511 |
| 7 | 1 | 72.5 | 95.6 | 27 / 35 | 6019 |
| 8 | 1 | 71.6 | 92.4 | 24 / 35 | 6098 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.EvBot v4.6.16 | 174 | 90% |
| dummy.mini.Scimitar 1.01 | 48 | 77% |
| cf.RiO.RiOx 4.2.1 | 21 | 95% |
| eld.Hmm 1.0 | 9 | 78% |
| el.JumpShoot 0.2 | 1 | 100% |
| arthord.MannyPacquiao Beta | 1 | 100% |

Hadur died in 58 of 280 rounds, at a mean tick of 1235. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.EvBot v4.6.16 | 26 | 45% | 144 |
| dummy.mini.Scimitar 1.01 | 18 | 31% | 69 |
| cf.RiO.RiOx 4.2.1 | 6 | 10% | 25 |
| eld.Hmm 1.0 | 4 | 7% | 30 |
| PSW.Relentless 0.1 | 2 | 3% | 2 |
| oa.weak.BotherBot 0.1 | 1 | 2% | 6 |
| arthord.MannyPacquiao Beta | 1 | 2% | 2 |
| el.JumpShoot 0.2 | 0 | 0% | 2 |

Posture (Hadur's M records, 265 rounds): 236582 melee ticks, 132081 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 90 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 90 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 66886 sent, 60565 reached their opponent, 9652 virtual hits (15.9% of those reached).

## Melee bench: F22

hadur117.Hadur 3.27aa against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 302 over 8 battles (37.8 per battle, most in one battle 44). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.2 | 89.1 | 158 / 280 | 1.88 | 20.7% | 36685 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 20.7% | 158 |
| pe.SandboxDT 2.71m | 2.1 | 16.8% | 66 |
| kvk.HebusLeTroll 0.35 | 2.9 | 15.7% | 37 |
| jlm.javaDisturbance 0.59 | 4.0 | 13.2% | 13 |
| bigpete.Stewie 1.0 | 5.0 | 10.9% | 5 |
| yk.JahRoslav 1.1 | 6.6 | 6.5% | 0 |
| tad.Dalek98 0.98 | 7.1 | 6.2% | 1 |
| gg.Squaraus 0.6 | 7.4 | 5.8% | 0 |
| pbg.NinjaX 1.2 | 8.9 | 4.1% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.5 | 87.1 | 20 / 35 | 4186 |
| 2 | 1 | 69.6 | 89.6 | 21 / 35 | 4593 |
| 3 | 1 | 68.9 | 87.1 | 19 / 35 | 4665 |
| 4 | 1 | 69.7 | 89.6 | 21 / 35 | 4587 |
| 5 | 1 | 69.3 | 90.4 | 16 / 35 | 4865 |
| 6 | 1 | 70.6 | 91.8 | 22 / 35 | 4930 |
| 7 | 1 | 68.2 | 87.9 | 18 / 35 | 4451 |
| 8 | 1 | 68.9 | 88.9 | 21 / 35 | 4408 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| pe.SandboxDT 2.71m | 85 | 67% |
| kvk.HebusLeTroll 0.35 | 61 | 77% |
| jlm.javaDisturbance 0.59 | 41 | 83% |
| bigpete.Stewie 1.0 | 20 | 85% |
| yk.JahRoslav 1.1 | 3 | 100% |
| tad.Dalek98 0.98 | 1 | 0% |

Hadur died in 123 of 280 rounds, at a mean tick of 915. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pe.SandboxDT 2.71m | 48 | 39% | 103 |
| kvk.HebusLeTroll 0.35 | 34 | 28% | 74 |
| jlm.javaDisturbance 0.59 | 23 | 19% | 59 |
| bigpete.Stewie 1.0 | 10 | 8% | 24 |
| tad.Dalek98 0.98 | 6 | 5% | 8 |
| yk.JahRoslav 1.1 | 1 | 1% | 8 |
| gg.Squaraus 0.6 | 0 | 0% | 3 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 266 rounds): 197179 melee ticks, 76088 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 26 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 26 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 57808 sent, 52019 reached their opponent, 6814 virtual hits (13.1% of those reached).

## Melee bench: F23

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 241 over 8 battles (30.1 per battle, most in one battle 35). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.9 | 95.7 | 241 / 280 | 1.39 | 22.5% | 52326 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 22.5% | 241 |
| pe.SandboxLump 1.52 | 2.0 | 16.3% | 31 |
| cre.Karolos 0.32 | 3.0 | 13.8% | 6 |
| stelo.AreaTargetingBot 1.1 | 4.3 | 10.1% | 2 |
| stelo.RamTrackSurfer 1.2 | 5.3 | 9.3% | 0 |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 6.1 | 8.6% | 0 |
| cw.megas.Blade 0.8 | 6.4 | 8.4% | 0 |
| sample.Walls 1.0 | 8.0 | 7.2% | 0 |
| cli.WasteOfAmmo 1.0 | 9.1 | 2.4% | 0 |
| rrh.Iwillfindyou 2.0 | 9.9 | 1.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.2 | 93.0 | 30 / 35 | 6246 |
| 2 | 1 | 73.3 | 92.1 | 29 / 35 | 6606 |
| 3 | 1 | 74.2 | 98.1 | 31 / 35 | 6402 |
| 4 | 1 | 74.4 | 98.1 | 31 / 35 | 6439 |
| 5 | 1 | 74.2 | 97.1 | 31 / 35 | 6822 |
| 6 | 1 | 73.5 | 94.3 | 27 / 35 | 6367 |
| 7 | 1 | 74.1 | 96.5 | 31 / 35 | 6672 |
| 8 | 1 | 74.5 | 96.5 | 31 / 35 | 6772 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| pe.SandboxLump 1.52 | 143 | 93% |
| cre.Karolos 0.32 | 70 | 97% |
| stelo.RamTrackSurfer 1.2 | 17 | 100% |
| stelo.AreaTargetingBot 1.1 | 14 | 100% |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 6 | 100% |
| sample.Walls 1.0 | 2 | 100% |
| cw.megas.Blade 0.8 | 1 | 100% |

Hadur died in 39 of 280 rounds, at a mean tick of 693. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pe.SandboxLump 1.52 | 23 | 59% | 136 |
| cre.Karolos 0.32 | 10 | 26% | 68 |
| stelo.AreaTargetingBot 1.1 | 3 | 8% | 21 |
| stelo.RamTrackSurfer 1.2 | 1 | 3% | 32 |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 1 | 3% | 9 |
| cw.megas.Blade 0.8 | 1 | 3% | 5 |
| sample.Walls 1.0 | 0 | 0% | 6 |

Posture (Hadur's M records, 265 rounds): 159781 melee ticks, 61430 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 41 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 41 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 48734 sent, 42327 reached their opponent, 11944 virtual hits (28.2% of those reached).

## Melee bench: F24

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 287 over 8 battles (35.9 per battle, most in one battle 47). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.0 | 84.2 | 136 / 280 | 2.42 | 17.6% | 34555 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 17.6% | 136 |
| rz.GlowBlowMelee 1.4 | 2.6 | 13.6% | 42 |
| davidalves.Phoenix 0.54 | 3.3 | 12.9% | 39 |
| florent.XSeries.X2 0.12 | 3.9 | 12.5% | 26 |
| pedersen.Ugluk 1.1.1 | 4.3 | 12.1% | 24 |
| oog.melee.Corsair 1.0 | 6.0 | 9.6% | 10 |
| stelo.SoJNanoMelee 1.1 | 7.1 | 6.5% | 2 |
| lunchie.Lunchbox 0.93 | 8.4 | 5.5% | 0 |
| as.FrankTheTank 1.3 | 8.8 | 5.2% | 1 |
| evd.X1 0.01 | 9.8 | 4.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.2 | 87.3 | 19 / 35 | 4590 |
| 2 | 1 | 66.4 | 84.8 | 19 / 35 | 3885 |
| 3 | 1 | 67.6 | 83.8 | 18 / 35 | 4521 |
| 4 | 1 | 67.7 | 86.0 | 18 / 35 | 4518 |
| 5 | 1 | 66.2 | 80.3 | 17 / 35 | 4168 |
| 6 | 1 | 66.2 | 84.8 | 13 / 35 | 4184 |
| 7 | 1 | 68.0 | 86.0 | 19 / 35 | 4544 |
| 8 | 1 | 65.5 | 81.0 | 13 / 35 | 4145 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rz.GlowBlowMelee 1.4 | 49 | 73% |
| davidalves.Phoenix 0.54 | 43 | 81% |
| florent.XSeries.X2 0.12 | 33 | 76% |
| pedersen.Ugluk 1.1.1 | 26 | 73% |
| oog.melee.Corsair 1.0 | 20 | 65% |
| stelo.SoJNanoMelee 1.1 | 5 | 100% |
| as.FrankTheTank 1.3 | 2 | 100% |
| lunchie.Lunchbox 0.93 | 1 | 100% |

Hadur died in 145 of 280 rounds, at a mean tick of 749. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| florent.XSeries.X2 0.12 | 29 | 20% | 55 |
| davidalves.Phoenix 0.54 | 29 | 20% | 54 |
| rz.GlowBlowMelee 1.4 | 26 | 18% | 63 |
| pedersen.Ugluk 1.1.1 | 26 | 18% | 47 |
| oog.melee.Corsair 1.0 | 17 | 12% | 33 |
| evd.X1 0.01 | 9 | 6% | 8 |
| as.FrankTheTank 1.3 | 6 | 4% | 6 |
| stelo.SoJNanoMelee 1.1 | 2 | 1% | 7 |
| lunchie.Lunchbox 0.93 | 1 | 1% | 7 |

Posture (Hadur's M records, 268 rounds): 180934 melee ticks, 66326 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 45 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (268 rounds): longest scan gap while four or more were alive 45 ticks (268 rounds over 8); rounds whose longest gap at any count was over 8: 268; robots dropped as dead without a death event: 0.

Targeting waves (268 rounds): 58460 sent, 51705 reached their opponent, 9044 virtual hits (17.5% of those reached).

## Melee bench: F25

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 324 over 8 battles (40.5 per battle, most in one battle 46). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.2 | 90.1 | 197 / 280 | 1.89 | 19.4% | 34404 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 19.4% | 197 |
| voidious.mini.BrokenSword 2.0.3 | 2.4 | 13.1% | 20 |
| voidious.micro.BlitzBat 1.05 | 3.4 | 12.3% | 14 |
| jdw.Hurricane 1.4 | 3.4 | 12.2% | 23 |
| gre.svman4.Morfeas 1.4.1 | 5.0 | 9.6% | 12 |
| ds.Oo 2.2 | 6.0 | 8.9% | 10 |
| awesomeness.Elite 1.0 | 7.4 | 7.2% | 2 |
| adt.Ar2 1.1 | 8.1 | 6.8% | 1 |
| gjr.Cephalosporin 0.1 | 8.4 | 6.2% | 2 |
| amk.ChumbaMini 0.2 | 10.0 | 4.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.8 | 94.9 | 28 / 35 | 4472 |
| 2 | 1 | 70.0 | 94.0 | 25 / 35 | 4225 |
| 3 | 1 | 69.9 | 89.8 | 25 / 35 | 4608 |
| 4 | 1 | 67.2 | 84.4 | 21 / 35 | 3998 |
| 5 | 1 | 69.0 | 89.2 | 26 / 35 | 4231 |
| 6 | 1 | 70.8 | 94.0 | 28 / 35 | 4615 |
| 7 | 1 | 68.1 | 88.6 | 22 / 35 | 4251 |
| 8 | 1 | 67.7 | 86.0 | 22 / 35 | 4004 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| jdw.Hurricane 1.4 | 62 | 82% |
| voidious.mini.BrokenSword 2.0.3 | 55 | 95% |
| voidious.micro.BlitzBat 1.05 | 43 | 93% |
| gre.svman4.Morfeas 1.4.1 | 20 | 80% |
| ds.Oo 2.2 | 20 | 85% |
| awesomeness.Elite 1.0 | 7 | 86% |
| adt.Ar2 1.1 | 7 | 100% |
| gjr.Cephalosporin 0.1 | 5 | 100% |
| amk.ChumbaMini 0.2 | 2 | 100% |

Hadur died in 84 of 280 rounds, at a mean tick of 666. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| voidious.mini.BrokenSword 2.0.3 | 24 | 29% | 68 |
| jdw.Hurricane 1.4 | 16 | 19% | 59 |
| voidious.micro.BlitzBat 1.05 | 13 | 15% | 49 |
| gre.svman4.Morfeas 1.4.1 | 8 | 10% | 26 |
| adt.Ar2 1.1 | 7 | 8% | 21 |
| ds.Oo 2.2 | 5 | 6% | 27 |
| awesomeness.Elite 1.0 | 5 | 6% | 15 |
| gjr.Cephalosporin 0.1 | 3 | 4% | 11 |
| amk.ChumbaMini 0.2 | 2 | 2% | 4 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 265 rounds): 166231 melee ticks, 44555 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 24 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 24 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 58070 sent, 51600 reached their opponent, 8174 virtual hits (15.8% of those reached).

## Melee bench: F26

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 338 over 8 battles (42.3 per battle, most in one battle 51). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.1 | 94.5 | 215 / 280 | 1.49 | 21.9% | 54793 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 21.9% | 215 |
| ak.Fermat 2.0 | 2.0 | 14.7% | 37 |
| lrem.Spectre 0.4.4 | 3.3 | 12.5% | 9 |
| shu.nitro.LENIN .T34 | 3.9 | 11.8% | 12 |
| js.PinBall 1.6 | 5.0 | 10.6% | 3 |
| jaybot.adv.bots.JayBot 2.0 | 6.1 | 9.1% | 2 |
| gh.mini.GrubbmOne 1.0 | 7.3 | 7.5% | 1 |
| fullsail.LaxativeTeaTwo 1.0 | 7.5 | 7.0% | 1 |
| sample.SpinBot 1.0 | 9.0 | 3.7% | 0 |
| logiblocs.SittingDroid 1.0 | 10.0 | 1.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.9 | 95.9 | 27 / 35 | 6609 |
| 2 | 1 | 73.4 | 94.6 | 27 / 35 | 7025 |
| 3 | 1 | 72.7 | 92.7 | 26 / 35 | 6869 |
| 4 | 1 | 71.7 | 90.2 | 23 / 35 | 6478 |
| 5 | 1 | 73.3 | 94.6 | 26 / 35 | 7047 |
| 6 | 1 | 73.3 | 95.6 | 30 / 35 | 6720 |
| 7 | 1 | 74.4 | 97.8 | 30 / 35 | 7283 |
| 8 | 1 | 73.0 | 94.9 | 26 / 35 | 6762 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| ak.Fermat 2.0 | 91 | 85% |
| lrem.Spectre 0.4.4 | 65 | 95% |
| shu.nitro.LENIN .T34 | 47 | 96% |
| js.PinBall 1.6 | 15 | 93% |
| fullsail.LaxativeTeaTwo 1.0 | 8 | 100% |
| jaybot.adv.bots.JayBot 2.0 | 8 | 75% |
| gh.mini.GrubbmOne 1.0 | 3 | 67% |

Hadur died in 65 of 280 rounds, at a mean tick of 922. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| ak.Fermat 2.0 | 31 | 48% | 101 |
| lrem.Spectre 0.4.4 | 11 | 17% | 59 |
| shu.nitro.LENIN .T34 | 9 | 14% | 70 |
| js.PinBall 1.6 | 8 | 12% | 22 |
| jaybot.adv.bots.JayBot 2.0 | 4 | 6% | 13 |
| gh.mini.GrubbmOne 1.0 | 2 | 3% | 5 |
| fullsail.LaxativeTeaTwo 1.0 | 0 | 0% | 9 |
| sample.SpinBot 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 266 rounds): 203958 melee ticks, 71121 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 32 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 32 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 64399 sent, 57807 reached their opponent, 12914 virtual hits (22.3% of those reached).

## Melee bench: F27

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 303 over 8 battles (37.9 per battle, most in one battle 45). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.5 | 91.8 | 225 / 280 | 1.74 | 21.3% | 48237 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 21.3% | 225 |
| mk.Alpha 0.2.1 | 2.1 | 13.9% | 30 |
| EH.Eagle 1.0.6 | 2.9 | 11.4% | 6 |
| wee.Gem 1.8.4 | 5.1 | 9.2% | 10 |
| techdude.kombat.FlamingKombat 1.5 | 5.5 | 9.1% | 1 |
| sheldor.melee.nano.TestMelee 0.1 | 6.0 | 8.8% | 3 |
| throxbot.ThroxBot 0.1 | 6.5 | 8.5% | 3 |
| joe.ADinosaur 1.0 | 7.4 | 7.7% | 1 |
| caimano.Furia_Ceca 0.22 | 9.1 | 5.5% | 1 |
| cs.Grudge 1.0 | 9.4 | 4.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.6 | 95.9 | 30 / 35 | 6324 |
| 2 | 1 | 71.8 | 93.7 | 27 / 35 | 6141 |
| 3 | 1 | 70.5 | 91.1 | 25 / 35 | 5479 |
| 4 | 1 | 72.0 | 96.2 | 31 / 35 | 5609 |
| 5 | 1 | 73.2 | 98.7 | 33 / 35 | 6216 |
| 6 | 1 | 72.9 | 97.1 | 34 / 35 | 6069 |
| 7 | 1 | 69.6 | 81.3 | 22 / 35 | 6182 |
| 8 | 1 | 69.4 | 80.6 | 23 / 35 | 6217 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| mk.Alpha 0.2.1 | 142 | 92% |
| EH.Eagle 1.0.6 | 55 | 100% |
| throxbot.ThroxBot 0.1 | 15 | 87% |
| sheldor.melee.nano.TestMelee 0.1 | 9 | 89% |
| techdude.kombat.FlamingKombat 1.5 | 7 | 100% |
| wee.Gem 1.8.4 | 6 | 83% |
| joe.ADinosaur 1.0 | 5 | 100% |
| caimano.Furia_Ceca 0.22 | 1 | 100% |

Hadur died in 56 of 280 rounds, at a mean tick of 637. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| mk.Alpha 0.2.1 | 19 | 34% | 122 |
| throxbot.ThroxBot 0.1 | 8 | 14% | 20 |
| cs.Grudge 1.0 | 8 | 14% | 9 |
| sheldor.melee.nano.TestMelee 0.1 | 6 | 11% | 22 |
| joe.ADinosaur 1.0 | 5 | 9% | 14 |
| EH.Eagle 1.0.6 | 4 | 7% | 57 |
| wee.Gem 1.8.4 | 3 | 5% | 15 |
| caimano.Furia_Ceca 0.22 | 2 | 4% | 5 |
| techdude.kombat.FlamingKombat 1.5 | 1 | 2% | 16 |

Posture (Hadur's M records, 266 rounds): 166399 melee ticks, 53796 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 48 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 48 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 53003 sent, 46645 reached their opponent, 11201 virtual hits (24.0% of those reached).

## Melee bench: F28

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 321 over 8 battles (40.1 per battle, most in one battle 49). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.7 | 90.1 | 196 / 280 | 1.89 | 19.1% | 34442 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 19.1% | 196 |
| kid.test.NightFox .2 | 2.0 | 14.6% | 35 |
| uji.Antique 1.0 | 3.1 | 11.9% | 22 |
| pfvicm.Sobieski 7.2.3b | 4.3 | 10.4% | 5 |
| qohnil.blot.BlotBot 3.61 | 4.8 | 10.2% | 10 |
| ahr.ice.Ice 1.0.2 | 6.4 | 8.1% | 4 |
| amk.ChumbaWumba 0.3 | 6.8 | 8.0% | 7 |
| matt.advanced.Katana 1.0 | 8.6 | 6.1% | 1 |
| stelo.Lifestealer 1.0 | 8.8 | 6.1% | 0 |
| stelo.PianistNano 1.2 | 9.4 | 5.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.6 | 92.1 | 24 / 35 | 4429 |
| 2 | 1 | 69.1 | 92.1 | 25 / 35 | 4347 |
| 3 | 1 | 69.4 | 92.1 | 28 / 35 | 4433 |
| 4 | 1 | 68.4 | 89.2 | 22 / 35 | 4269 |
| 5 | 1 | 67.0 | 84.4 | 21 / 35 | 4125 |
| 6 | 1 | 69.1 | 91.7 | 26 / 35 | 4284 |
| 7 | 1 | 68.6 | 88.9 | 26 / 35 | 4256 |
| 8 | 1 | 68.6 | 90.5 | 24 / 35 | 4299 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kid.test.NightFox .2 | 97 | 91% |
| uji.Antique 1.0 | 53 | 89% |
| qohnil.blot.BlotBot 3.61 | 26 | 85% |
| pfvicm.Sobieski 7.2.3b | 20 | 90% |
| ahr.ice.Ice 1.0.2 | 9 | 100% |
| amk.ChumbaWumba 0.3 | 7 | 71% |
| matt.advanced.Katana 1.0 | 5 | 100% |
| stelo.PianistNano 1.2 | 2 | 100% |

Hadur died in 85 of 280 rounds, at a mean tick of 679. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kid.test.NightFox .2 | 21 | 25% | 64 |
| uji.Antique 1.0 | 18 | 21% | 71 |
| pfvicm.Sobieski 7.2.3b | 14 | 16% | 34 |
| qohnil.blot.BlotBot 3.61 | 10 | 12% | 36 |
| amk.ChumbaWumba 0.3 | 9 | 11% | 23 |
| ahr.ice.Ice 1.0.2 | 7 | 8% | 23 |
| stelo.Lifestealer 1.0 | 4 | 5% | 10 |
| matt.advanced.Katana 1.0 | 2 | 2% | 15 |
| stelo.PianistNano 1.2 | 0 | 0% | 2 |

Posture (Hadur's M records, 266 rounds): 170426 melee ticks, 48695 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 24 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 24 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 55897 sent, 49275 reached their opponent, 6464 virtual hits (13.1% of those reached).

## Melee bench: F29

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 264 over 8 battles (33.0 per battle, most in one battle 39). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.3 | 91.6 | 190 / 280 | 1.75 | 20.6% | 41694 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 20.6% | 190 |
| deewiant.Anomaly 0.2 | 2.1 | 15.3% | 43 |
| zyx.mega.YersiniaPestis 3.1 | 3.0 | 13.9% | 33 |
| myl.micro.Troodon 1.10 | 4.0 | 11.5% | 3 |
| jok.PheonixM 0.1.2 | 4.9 | 11.0% | 8 |
| ph.melee.ArcherME 0.3 | 6.1 | 7.8% | 0 |
| fullsail.TimbotNoPrediction 1.0 | 7.1 | 6.4% | 0 |
| DBall.Anarchy 0.1 | 8.3 | 5.4% | 2 |
| ap.Frederick 1.1 | 8.8 | 4.6% | 1 |
| jangs.ns51 1.0 | 9.8 | 3.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.4 | 91.4 | 24 / 35 | 5207 |
| 2 | 1 | 70.3 | 89.2 | 22 / 35 | 4969 |
| 3 | 1 | 71.4 | 92.1 | 22 / 35 | 5282 |
| 4 | 1 | 72.6 | 95.2 | 28 / 35 | 5331 |
| 5 | 1 | 69.3 | 86.0 | 20 / 35 | 4678 |
| 6 | 1 | 72.9 | 96.5 | 29 / 35 | 5461 |
| 7 | 1 | 71.3 | 89.5 | 21 / 35 | 5675 |
| 8 | 1 | 71.4 | 93.0 | 24 / 35 | 5091 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| deewiant.Anomaly 0.2 | 98 | 83% |
| zyx.mega.YersiniaPestis 3.1 | 63 | 79% |
| myl.micro.Troodon 1.10 | 34 | 100% |
| jok.PheonixM 0.1.2 | 22 | 95% |
| ap.Frederick 1.1 | 3 | 67% |
| jangs.ns51 1.0 | 1 | 100% |
| DBall.Anarchy 0.1 | 1 | 100% |

Hadur died in 90 of 280 rounds, at a mean tick of 941. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| deewiant.Anomaly 0.2 | 43 | 48% | 125 |
| zyx.mega.YersiniaPestis 3.1 | 27 | 30% | 83 |
| jok.PheonixM 0.1.2 | 11 | 12% | 31 |
| myl.micro.Troodon 1.10 | 4 | 4% | 28 |
| ph.melee.ArcherME 0.3 | 3 | 3% | 7 |
| jangs.ns51 1.0 | 1 | 1% | 1 |
| ap.Frederick 1.1 | 1 | 1% | 0 |
| DBall.Anarchy 0.1 | 0 | 0% | 3 |

Posture (Hadur's M records, 264 rounds): 213245 melee ticks, 98180 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 41 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 41 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 67923 sent, 61513 reached their opponent, 8718 virtual hits (14.2% of those reached).

## Melee bench: F30

hadur117.Hadur 3.27aa against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 240 over 8 battles (30.0 per battle, most in one battle 40). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.0 | 82.0 | 126 / 280 | 2.44 | 19.2% | 35937 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 19.2% | 126 |
| darkcanuck.B26354 1.06 | 2.8 | 15.6% | 66 |
| stelo.PastFuture 2.3.2 | 2.9 | 14.9% | 34 |
| oog.melee.Capulet 1.2 | 3.4 | 14.2% | 38 |
| intruder.PrairieWolf 2.61 | 5.4 | 10.0% | 10 |
| ntc.Opposite 1.5 | 6.6 | 8.1% | 0 |
| tripphippy.Alice 1.1 | 6.8 | 8.1% | 2 |
| fowl3628800.LightningBolt 2.6.0 | 7.3 | 7.0% | 4 |
| GarmBox.Anger 1.0 | 9.0 | 3.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 67.7 | 82.5 | 14 / 35 | 4611 |
| 2 | 1 | 67.2 | 82.1 | 15 / 35 | 4631 |
| 3 | 1 | 65.5 | 78.6 | 14 / 35 | 4310 |
| 4 | 1 | 67.7 | 83.2 | 16 / 35 | 4677 |
| 5 | 1 | 66.8 | 83.2 | 17 / 35 | 4178 |
| 6 | 1 | 65.9 | 79.6 | 13 / 35 | 4419 |
| 7 | 1 | 69.4 | 89.6 | 22 / 35 | 4705 |
| 8 | 1 | 65.5 | 77.1 | 15 / 35 | 4406 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| darkcanuck.B26354 1.06 | 59 | 61% |
| oog.melee.Capulet 1.2 | 53 | 70% |
| stelo.PastFuture 2.3.2 | 38 | 76% |
| intruder.PrairieWolf 2.61 | 12 | 83% |
| tripphippy.Alice 1.1 | 10 | 80% |
| fowl3628800.LightningBolt 2.6.0 | 5 | 60% |
| ntc.Opposite 1.5 | 3 | 100% |

Hadur died in 154 of 280 rounds, at a mean tick of 893. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| darkcanuck.B26354 1.06 | 50 | 32% | 86 |
| oog.melee.Capulet 1.2 | 37 | 24% | 76 |
| stelo.PastFuture 2.3.2 | 32 | 21% | 59 |
| intruder.PrairieWolf 2.61 | 12 | 8% | 24 |
| tripphippy.Alice 1.1 | 7 | 5% | 12 |
| ntc.Opposite 1.5 | 6 | 4% | 9 |
| fowl3628800.LightningBolt 2.6.0 | 5 | 3% | 9 |
| GarmBox.Anger 1.0 | 5 | 3% | 5 |

Posture (Hadur's M records, 269 rounds): 209213 melee ticks, 67831 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 113 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (269 rounds): longest scan gap while four or more were alive 113 ticks (269 rounds over 8); rounds whose longest gap at any count was over 8: 269; robots dropped as dead without a death event: 0.

Targeting waves (269 rounds): 60925 sent, 54825 reached their opponent, 9270 virtual hits (16.9% of those reached).

## Melee bench: F31

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 261 over 8 battles (32.6 per battle, most in one battle 51). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.4 | 81.8 | 113 / 280 | 2.64 | 17.0% | 33102 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| abc.Shadow 3.84i | 1.5 | 17.7% | 106 |
| hadur117.Hadur 3.27aa | 1.5 | 17.0% | 113 |
| gh.mini.Griezel 0.2 | 3.3 | 12.6% | 45 |
| d414.nano.Quantum 1.0.0 | 4.1 | 11.7% | 8 |
| spinnercat.micro.Tyger 0.1 | 4.9 | 10.9% | 5 |
| gh.nano.Grofvuil 0.2 | 5.8 | 8.6% | 2 |
| timmit.nano.TimDog 0.33 | 7.3 | 6.6% | 0 |
| fm.mammillarias 1.3 | 8.5 | 5.3% | 0 |
| tlp.ThreeLeggedPig 1 | 8.8 | 4.9% | 2 |
| Gecko.ultimateGeckoBot 1.0 | 9.5 | 4.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 65.1 | 77.8 | 12 / 35 | 4012 |
| 2 | 1 | 66.7 | 82.9 | 14 / 35 | 4249 |
| 3 | 2 | 67.1 | 84.1 | 15 / 35 | 3961 |
| 4 | 1 | 67.3 | 84.8 | 17 / 35 | 4333 |
| 5 | 1 | 66.3 | 81.3 | 14 / 35 | 4310 |
| 6 | 2 | 65.3 | 79.4 | 13 / 35 | 3973 |
| 7 | 2 | 64.6 | 78.7 | 11 / 35 | 3590 |
| 8 | 1 | 68.5 | 85.4 | 17 / 35 | 4674 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| abc.Shadow 3.84i | 82 | 62% |
| gh.mini.Griezel 0.2 | 38 | 71% |
| d414.nano.Quantum 1.0.0 | 18 | 89% |
| spinnercat.micro.Tyger 0.1 | 11 | 100% |
| gh.nano.Grofvuil 0.2 | 3 | 100% |
| timmit.nano.TimDog 0.33 | 2 | 100% |
| tlp.ThreeLeggedPig 1 | 2 | 100% |
| Gecko.ultimateGeckoBot 1.0 | 1 | 100% |

Hadur died in 167 of 280 rounds, at a mean tick of 775. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| abc.Shadow 3.84i | 67 | 40% | 117 |
| gh.mini.Griezel 0.2 | 35 | 21% | 68 |
| d414.nano.Quantum 1.0.0 | 22 | 13% | 32 |
| spinnercat.micro.Tyger 0.1 | 19 | 11% | 29 |
| timmit.nano.TimDog 0.33 | 10 | 6% | 12 |
| gh.nano.Grofvuil 0.2 | 7 | 4% | 12 |
| fm.mammillarias 1.3 | 3 | 2% | 5 |
| Gecko.ultimateGeckoBot 1.0 | 3 | 2% | 3 |
| tlp.ThreeLeggedPig 1 | 1 | 1% | 2 |

Posture (Hadur's M records, 268 rounds): 194725 melee ticks, 50089 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 54 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (268 rounds): longest scan gap while four or more were alive 54 ticks (268 rounds over 8); rounds whose longest gap at any count was over 8: 268; robots dropped as dead without a death event: 0.

Targeting waves (268 rounds): 62741 sent, 56128 reached their opponent, 8887 virtual hits (15.8% of those reached).

## Melee bench: F32

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 321 over 8 battles (40.1 per battle, most in one battle 51). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.8 | 92.2 | 199 / 280 | 1.70 | 19.9% | 40783 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 19.9% | 199 |
| kawigi.sbf.FloodHT 0.9.2 | 2.0 | 14.5% | 43 |
| apc.botM 3.0 | 3.3 | 11.8% | 22 |
| lxx.ConceptA 0.8 | 3.9 | 10.9% | 4 |
| vjik.UnViolation 1.1 | 5.3 | 9.7% | 5 |
| bayen.UbaMicro 1.4 | 5.6 | 8.9% | 2 |
| yk.JahMicro 1.0 | 7.3 | 6.8% | 3 |
| panzer.Panzer 0.2 | 8.0 | 6.7% | 1 |
| conscience.Electron 1.3g | 8.8 | 6.1% | 0 |
| donjezza.Jezza 1.0 | 10.0 | 4.7% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.2 | 93.3 | 27 / 35 | 5134 |
| 2 | 1 | 69.1 | 91.7 | 24 / 35 | 4768 |
| 3 | 1 | 71.3 | 96.5 | 31 / 35 | 5286 |
| 4 | 1 | 69.8 | 91.4 | 22 / 35 | 5370 |
| 5 | 1 | 69.1 | 91.1 | 24 / 35 | 4931 |
| 6 | 1 | 69.4 | 92.1 | 24 / 35 | 4828 |
| 7 | 1 | 70.8 | 93.7 | 28 / 35 | 5439 |
| 8 | 1 | 68.5 | 87.6 | 19 / 35 | 5027 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kawigi.sbf.FloodHT 0.9.2 | 131 | 79% |
| apc.botM 3.0 | 36 | 81% |
| lxx.ConceptA 0.8 | 21 | 86% |
| vjik.UnViolation 1.1 | 20 | 95% |
| bayen.UbaMicro 1.4 | 10 | 90% |
| yk.JahMicro 1.0 | 9 | 78% |
| donjezza.Jezza 1.0 | 7 | 100% |
| panzer.Panzer 0.2 | 4 | 100% |
| conscience.Electron 1.3g | 1 | 100% |

Hadur died in 82 of 280 rounds, at a mean tick of 787. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kawigi.sbf.FloodHT 0.9.2 | 33 | 40% | 124 |
| lxx.ConceptA 0.8 | 15 | 18% | 31 |
| apc.botM 3.0 | 12 | 15% | 45 |
| vjik.UnViolation 1.1 | 7 | 9% | 37 |
| bayen.UbaMicro 1.4 | 5 | 6% | 17 |
| yk.JahMicro 1.0 | 4 | 5% | 10 |
| conscience.Electron 1.3g | 4 | 5% | 7 |
| panzer.Panzer 0.2 | 2 | 2% | 5 |
| donjezza.Jezza 1.0 | 0 | 0% | 2 |

Posture (Hadur's M records, 265 rounds): 162052 melee ticks, 76074 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 80 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 80 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 1.

Targeting waves (265 rounds): 53904 sent, 47291 reached their opponent, 8513 virtual hits (18.0% of those reached).

## Melee bench: F33

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 279 over 8 battles (34.9 per battle, most in one battle 44). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.0 | 88.6 | 166 / 280 | 2.03 | 19.5% | 40412 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 19.5% | 166 |
| maribo.Quester 0.3 | 2.0 | 16.3% | 56 |
| sheldor.melee.nano.NaturalScience 1.2.1 | 3.4 | 12.6% | 28 |
| gre.svman4.Leonidas 1.3.2 | 4.0 | 11.8% | 17 |
| labg.Cataclysm 2.05 | 4.8 | 10.4% | 10 |
| baal.nano.N 1.42 | 6.4 | 8.3% | 0 |
| kinsen.melee.Angsaichmophobia 1.8c | 6.5 | 8.0% | 3 |
| zyx.micro.Ant 1.1 | 8.4 | 5.3% | 0 |
| sanja.First 0.1 | 8.6 | 4.8% | 0 |
| com.blogspot.malinkody.DestrobotMalin 1.0 | 10.0 | 3.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.3 | 87.6 | 18 / 35 | 4758 |
| 2 | 1 | 70.4 | 88.6 | 23 / 35 | 5242 |
| 3 | 1 | 70.8 | 87.6 | 22 / 35 | 5539 |
| 4 | 1 | 70.8 | 89.5 | 21 / 35 | 5533 |
| 5 | 1 | 68.8 | 87.0 | 19 / 35 | 4721 |
| 6 | 1 | 68.6 | 85.4 | 16 / 35 | 4860 |
| 7 | 1 | 71.0 | 92.1 | 24 / 35 | 4987 |
| 8 | 1 | 69.9 | 90.8 | 23 / 35 | 4772 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| maribo.Quester 0.3 | 80 | 84% |
| sheldor.melee.nano.NaturalScience 1.2.1 | 48 | 85% |
| gre.svman4.Leonidas 1.3.2 | 32 | 91% |
| labg.Cataclysm 2.05 | 14 | 93% |
| kinsen.melee.Angsaichmophobia 1.8c | 11 | 91% |
| baal.nano.N 1.42 | 4 | 100% |
| com.blogspot.malinkody.DestrobotMalin 1.0 | 1 | 100% |
| sanja.First 0.1 | 1 | 100% |

Hadur died in 114 of 280 rounds, at a mean tick of 965. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| maribo.Quester 0.3 | 49 | 43% | 120 |
| gre.svman4.Leonidas 1.3.2 | 27 | 24% | 49 |
| sheldor.melee.nano.NaturalScience 1.2.1 | 19 | 17% | 55 |
| kinsen.melee.Angsaichmophobia 1.8c | 9 | 8% | 18 |
| labg.Cataclysm 2.05 | 7 | 6% | 25 |
| baal.nano.N 1.42 | 2 | 2% | 6 |
| com.blogspot.malinkody.DestrobotMalin 1.0 | 1 | 1% | 1 |
| zyx.micro.Ant 1.1 | 0 | 0% | 4 |
| sanja.First 0.1 | 0 | 0% | 2 |

Posture (Hadur's M records, 266 rounds): 230039 melee ticks, 69743 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 64 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 64 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 71588 sent, 65144 reached their opponent, 8905 virtual hits (13.7% of those reached).

## Melee bench: F34

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 258 over 8 battles (32.3 per battle, most in one battle 39). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.2 | 90.6 | 163 / 280 | 1.85 | 20.0% | 46587 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 20.0% | 163 |
| kid.Gladiator .7.2 | 2.4 | 16.4% | 41 |
| stelo.Spread 0.9 | 2.6 | 16.0% | 60 |
| jcs.Seth 1.8 | 4.5 | 10.6% | 11 |
| tcf.Reach 3 | 4.8 | 10.3% | 3 |
| cli.Dancer 1.1 | 5.8 | 9.3% | 2 |
| ratosh.Wesco 1.4 | 7.1 | 7.0% | 0 |
| amk.Punbot.Punbot 0.01 | 7.9 | 4.6% | 0 |
| sample.VelociRobot 1.0 | 9.1 | 3.1% | 0 |
| sample.RamFire 1.0 | 9.9 | 2.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.2 | 93.7 | 22 / 35 | 6013 |
| 2 | 1 | 72.3 | 92.1 | 23 / 35 | 6460 |
| 3 | 1 | 71.0 | 91.7 | 21 / 35 | 5360 |
| 4 | 1 | 71.3 | 91.4 | 22 / 35 | 5493 |
| 5 | 1 | 70.0 | 86.7 | 18 / 35 | 5578 |
| 6 | 1 | 71.6 | 91.4 | 19 / 35 | 6045 |
| 7 | 1 | 70.8 | 89.8 | 20 / 35 | 5780 |
| 8 | 1 | 70.3 | 87.9 | 18 / 35 | 5858 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| stelo.Spread 0.9 | 92 | 71% |
| kid.Gladiator .7.2 | 84 | 79% |
| jcs.Seth 1.8 | 22 | 86% |
| tcf.Reach 3 | 10 | 100% |
| cli.Dancer 1.1 | 2 | 50% |
| ratosh.Wesco 1.4 | 2 | 100% |

Hadur died in 117 of 280 rounds, at a mean tick of 990. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kid.Gladiator .7.2 | 48 | 41% | 102 |
| stelo.Spread 0.9 | 44 | 38% | 109 |
| jcs.Seth 1.8 | 13 | 11% | 37 |
| tcf.Reach 3 | 6 | 5% | 17 |
| cli.Dancer 1.1 | 6 | 5% | 11 |
| sample.VelociRobot 1.0 | 0 | 0% | 2 |
| ratosh.Wesco 1.4 | 0 | 0% | 1 |
| amk.Punbot.Punbot 0.01 | 0 | 0% | 1 |

Posture (Hadur's M records, 264 rounds): 214439 melee ticks, 107677 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 41 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 41 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 65158 sent, 58752 reached their opponent, 9464 virtual hits (16.1% of those reached).

## Melee bench: F35

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 228 over 8 battles (28.5 per battle, most in one battle 36). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.8 | 84.8 | 106 / 280 | 2.37 | 17.1% | 32428 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| cz.libors.Ogi v1 | 1.0 | 18.6% | 147 |
| hadur117.Hadur 3.27aa | 2.0 | 17.1% | 106 |
| gh.mini.Gruwel 0.9 | 3.3 | 12.7% | 15 |
| dmh.robocode.robot.BlackDeath 9.2 | 4.1 | 12.1% | 6 |
| rz.HawkOnFire 0.1 | 4.6 | 11.5% | 7 |
| wit.Chuliath 1.0 | 6.0 | 7.1% | 0 |
| amk.ShizzleStiX.ShizzleStiX 0.6 | 7.9 | 5.8% | 0 |
| myl.nano.KomoriNinja 1.1 | 8.5 | 5.3% | 0 |
| stelo.MyAgileRobot 0.2 | 8.8 | 4.9% | 0 |
| dans.Cinnamon 1.2 | 8.9 | 5.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 66.0 | 81.6 | 10 / 35 | 4030 |
| 2 | 2 | 66.5 | 86.0 | 14 / 35 | 3733 |
| 3 | 2 | 65.7 | 81.6 | 12 / 35 | 3926 |
| 4 | 2 | 68.3 | 88.3 | 13 / 35 | 4540 |
| 5 | 2 | 66.9 | 84.8 | 15 / 35 | 4097 |
| 6 | 2 | 67.7 | 87.6 | 15 / 35 | 4187 |
| 7 | 2 | 65.0 | 80.3 | 11 / 35 | 3722 |
| 8 | 2 | 68.1 | 88.3 | 16 / 35 | 4193 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| cz.libors.Ogi v1 | 116 | 48% |
| gh.mini.Gruwel 0.9 | 29 | 79% |
| dmh.robocode.robot.BlackDeath 9.2 | 20 | 85% |
| rz.HawkOnFire 0.1 | 11 | 73% |
| dans.Cinnamon 1.2 | 1 | 100% |
| wit.Chuliath 1.0 | 1 | 100% |

Hadur died in 175 of 280 rounds, at a mean tick of 995. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| cz.libors.Ogi v1 | 102 | 58% | 163 |
| gh.mini.Gruwel 0.9 | 25 | 14% | 46 |
| rz.HawkOnFire 0.1 | 19 | 11% | 27 |
| dmh.robocode.robot.BlackDeath 9.2 | 18 | 10% | 31 |
| amk.ShizzleStiX.ShizzleStiX 0.6 | 4 | 2% | 6 |
| wit.Chuliath 1.0 | 4 | 2% | 4 |
| myl.nano.KomoriNinja 1.1 | 1 | 1% | 1 |
| stelo.MyAgileRobot 0.2 | 1 | 1% | 1 |
| dans.Cinnamon 1.2 | 0 | 0% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 265 rounds): 188845 melee ticks, 129212 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 49 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 49 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 57389 sent, 50816 reached their opponent, 7425 virtual hits (14.6% of those reached).

## Melee bench: F36

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 326 over 8 battles (40.8 per battle, most in one battle 44). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.6 | 93.1 | 217 / 280 | 1.62 | 21.2% | 45484 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 21.2% | 217 |
| alpha.RainingFire 1.0 | 2.1 | 13.0% | 22 |
| bzdp.Pansy 2.1 | 3.3 | 11.4% | 9 |
| mz.Cork 0.1 | 4.3 | 11.3% | 10 |
| bvh.micro.Freya 0.3 | 4.5 | 10.4% | 8 |
| m3thos.Eva02 0.7.1 | 6.0 | 9.5% | 11 |
| bvh.mini.Fenrir 0.39 | 6.9 | 9.0% | 1 |
| dl.BetterWalls 1.0 | 8.5 | 5.4% | 2 |
| squidM.TentalceMeleeNano 1.1 | 8.6 | 5.4% | 0 |
| sample.MyFirstRobot 1.0 | 9.9 | 3.3% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.5 | 87.6 | 26 / 35 | 5571 |
| 2 | 1 | 71.6 | 93.3 | 27 / 35 | 5641 |
| 3 | 1 | 71.5 | 93.0 | 25 / 35 | 5757 |
| 4 | 1 | 72.0 | 94.6 | 28 / 35 | 5666 |
| 5 | 1 | 72.5 | 96.8 | 31 / 35 | 5700 |
| 6 | 1 | 71.6 | 92.7 | 26 / 35 | 5656 |
| 7 | 1 | 72.0 | 94.0 | 29 / 35 | 5735 |
| 8 | 1 | 71.4 | 93.0 | 25 / 35 | 5758 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| alpha.RainingFire 1.0 | 55 | 78% |
| bvh.micro.Freya 0.3 | 54 | 96% |
| bzdp.Pansy 2.1 | 49 | 98% |
| mz.Cork 0.1 | 48 | 98% |
| m3thos.Eva02 0.7.1 | 15 | 73% |
| bvh.mini.Fenrir 0.39 | 14 | 100% |
| sample.MyFirstRobot 1.0 | 1 | 100% |
| dl.BetterWalls 1.0 | 1 | 100% |

Hadur died in 63 of 280 rounds, at a mean tick of 798. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| alpha.RainingFire 1.0 | 26 | 41% | 68 |
| bzdp.Pansy 2.1 | 9 | 14% | 50 |
| m3thos.Eva02 0.7.1 | 8 | 13% | 27 |
| bvh.mini.Fenrir 0.39 | 7 | 11% | 22 |
| mz.Cork 0.1 | 6 | 10% | 53 |
| bvh.micro.Freya 0.3 | 5 | 8% | 39 |
| dl.BetterWalls 1.0 | 1 | 2% | 13 |
| sample.MyFirstRobot 1.0 | 1 | 2% | 4 |
| squidM.TentalceMeleeNano 1.1 | 0 | 0% | 3 |

Posture (Hadur's M records, 264 rounds): 184079 melee ticks, 66742 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 49 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 49 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 62971 sent, 56782 reached their opponent, 10902 virtual hits (19.2% of those reached).

## Melee bench: F37

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 359 over 8 battles (44.9 per battle, most in one battle 51). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.1 | 89.6 | 222 / 280 | 1.94 | 19.8% | 47108 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 19.8% | 222 |
| com.syncleus.robocode.Dreadnaught 0.1 | 2.8 | 11.0% | 10 |
| germ.TheMind .2 | 3.8 | 9.7% | 8 |
| EBBU.Sim2 1.02 | 5.1 | 9.4% | 3 |
| agrach.Dalek 1.0 | 5.6 | 9.1% | 10 |
| lmk.ACPFinal 0.1 | 6.0 | 8.8% | 6 |
| stelo.UntouchableNano 1.3 | 6.3 | 8.7% | 10 |
| mn.nano.perceptual.Impact 1.3.0 | 6.6 | 8.5% | 4 |
| mb.Beast 0.1 | 8.5 | 7.7% | 3 |
| skm.Ryubot 1.0 | 9.4 | 7.2% | 4 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.1 | 93.0 | 31 / 35 | 5798 |
| 2 | 1 | 70.3 | 93.7 | 30 / 35 | 6141 |
| 3 | 1 | 70.6 | 92.4 | 29 / 35 | 6370 |
| 4 | 1 | 68.0 | 87.9 | 24 / 35 | 5553 |
| 5 | 1 | 68.1 | 88.3 | 26 / 35 | 5513 |
| 6 | 1 | 68.6 | 86.3 | 28 / 35 | 5945 |
| 7 | 1 | 69.3 | 90.8 | 29 / 35 | 5696 |
| 8 | 1 | 68.1 | 84.1 | 25 / 35 | 6092 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| com.syncleus.robocode.Dreadnaught 0.1 | 38 | 92% |
| agrach.Dalek 1.0 | 34 | 100% |
| germ.TheMind .2 | 34 | 100% |
| lmk.ACPFinal 0.1 | 30 | 100% |
| EBBU.Sim2 1.02 | 28 | 100% |
| stelo.UntouchableNano 1.3 | 25 | 80% |
| mb.Beast 0.1 | 25 | 96% |
| skm.Ryubot 1.0 | 16 | 94% |
| mn.nano.perceptual.Impact 1.3.0 | 2 | 100% |

Hadur died in 58 of 280 rounds, at a mean tick of 379. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| mn.nano.perceptual.Impact 1.3.0 | 13 | 22% | 19 |
| com.syncleus.robocode.Dreadnaught 0.1 | 10 | 17% | 54 |
| EBBU.Sim2 1.02 | 7 | 12% | 39 |
| mb.Beast 0.1 | 7 | 12% | 30 |
| lmk.ACPFinal 0.1 | 6 | 10% | 38 |
| stelo.UntouchableNano 1.3 | 6 | 10% | 22 |
| germ.TheMind .2 | 5 | 9% | 29 |
| agrach.Dalek 1.0 | 2 | 3% | 38 |
| skm.Ryubot 1.0 | 2 | 3% | 8 |

Posture (Hadur's M records, 265 rounds): 124623 melee ticks, 35315 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 63 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 63 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 41195 sent, 34996 reached their opponent, 10040 virtual hits (28.7% of those reached).

## Melee bench: F38

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 253 over 8 battles (31.6 per battle, most in one battle 41). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.5 | 89.5 | 171 / 280 | 1.95 | 19.3% | 41190 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 19.3% | 171 |
| justin.Mallais 14.0 | 2.1 | 15.1% | 54 |
| bvh.mini.Freya 0.55 | 3.5 | 12.6% | 13 |
| bts.mega.Gnarly 1.4 | 4.0 | 11.2% | 22 |
| cs.Wren 1.0 | 4.9 | 10.6% | 8 |
| kdf.KoulDestroyer 1.0 | 5.6 | 9.9% | 9 |
| davidalves.net.DuelistNanoMelee 1.01 | 6.9 | 7.6% | 3 |
| kawigi.spare.SpareParts 0.7.6nosnd | 8.1 | 5.6% | 0 |
| matt.UnderDark3 2.4.34 | 8.9 | 4.6% | 0 |
| bzdp.BoxCar 2.0 | 10.0 | 3.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.6 | 90.2 | 23 / 35 | 4770 |
| 2 | 1 | 69.5 | 88.3 | 23 / 35 | 5146 |
| 3 | 1 | 70.3 | 91.1 | 23 / 35 | 5561 |
| 4 | 1 | 68.9 | 90.2 | 15 / 35 | 5102 |
| 5 | 1 | 70.3 | 91.1 | 23 / 35 | 5544 |
| 6 | 1 | 70.2 | 91.7 | 23 / 35 | 5167 |
| 7 | 1 | 67.2 | 83.5 | 18 / 35 | 4526 |
| 8 | 1 | 70.1 | 89.8 | 23 / 35 | 5374 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| justin.Mallais 14.0 | 104 | 79% |
| bts.mega.Gnarly 1.4 | 40 | 78% |
| bvh.mini.Freya 0.55 | 37 | 89% |
| cs.Wren 1.0 | 17 | 94% |
| kdf.KoulDestroyer 1.0 | 9 | 78% |
| davidalves.net.DuelistNanoMelee 1.01 | 2 | 100% |

Hadur died in 109 of 280 rounds, at a mean tick of 755. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| justin.Mallais 14.0 | 45 | 41% | 117 |
| bvh.mini.Freya 0.55 | 20 | 18% | 50 |
| bts.mega.Gnarly 1.4 | 16 | 15% | 49 |
| kdf.KoulDestroyer 1.0 | 13 | 12% | 21 |
| cs.Wren 1.0 | 6 | 6% | 17 |
| davidalves.net.DuelistNanoMelee 1.01 | 4 | 4% | 12 |
| matt.UnderDark3 2.4.34 | 3 | 3% | 5 |
| kawigi.spare.SpareParts 0.7.6nosnd | 2 | 2% | 7 |
| bzdp.BoxCar 2.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 266 rounds): 179427 melee ticks, 60690 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 55 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 55 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 58060 sent, 51145 reached their opponent, 10249 virtual hits (20.0% of those reached).

## Melee bench: F39

hadur117.Hadur 3.27aa against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 285 over 8 battles (35.6 per battle, most in one battle 45). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.4 | 92.5 | 203 / 280 | 1.60 | 23.1% | 47605 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 23.1% | 203 |
| bvh.fry.Freya 0.82 | 2.0 | 16.1% | 22 |
| az.Ololobot 0.2.4 | 3.0 | 14.5% | 50 |
| winamp32.micro.MicroMacro 1.0 | 4.8 | 9.5% | 3 |
| gimp.GimpBot 0.1 | 5.5 | 8.7% | 0 |
| apollokidd.ApolloKidd 0.9 | 5.6 | 8.6% | 0 |
| stelo.SoRobotNanoMelee 1.2 | 6.3 | 8.0% | 2 |
| whitesquare.robots.SkynetAdvanced 1.1 | 8.1 | 6.1% | 0 |
| dcs.Eater_of_Worlds 1.1.3-A | 8.8 | 5.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.5 | 91.4 | 25 / 35 | 6080 |
| 2 | 1 | 72.8 | 95.4 | 28 / 35 | 6472 |
| 3 | 1 | 72.2 | 95.7 | 29 / 35 | 6035 |
| 4 | 1 | 70.3 | 90.7 | 25 / 35 | 5559 |
| 5 | 1 | 71.4 | 92.5 | 25 / 35 | 5920 |
| 6 | 1 | 70.9 | 91.1 | 23 / 35 | 5754 |
| 7 | 1 | 70.8 | 90.0 | 23 / 35 | 5950 |
| 8 | 1 | 71.3 | 93.6 | 25 / 35 | 5835 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| az.Ololobot 0.2.4 | 118 | 75% |
| bvh.fry.Freya 0.82 | 93 | 85% |
| winamp32.micro.MicroMacro 1.0 | 15 | 100% |
| gimp.GimpBot 0.1 | 11 | 100% |
| stelo.SoRobotNanoMelee 1.2 | 8 | 100% |
| apollokidd.ApolloKidd 0.9 | 1 | 100% |

Hadur died in 77 of 280 rounds, at a mean tick of 1018. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| az.Ololobot 0.2.4 | 33 | 43% | 138 |
| bvh.fry.Freya 0.82 | 26 | 34% | 73 |
| gimp.GimpBot 0.1 | 6 | 8% | 23 |
| apollokidd.ApolloKidd 0.9 | 4 | 5% | 11 |
| stelo.SoRobotNanoMelee 1.2 | 3 | 4% | 8 |
| winamp32.micro.MicroMacro 1.0 | 2 | 3% | 20 |
| dcs.Eater_of_Worlds 1.1.3-A | 2 | 3% | 3 |
| whitesquare.robots.SkynetAdvanced 1.1 | 1 | 1% | 4 |

Posture (Hadur's M records, 264 rounds): 203922 melee ticks, 119526 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 48 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 48 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 58630 sent, 52884 reached their opponent, 9359 virtual hits (17.7% of those reached).

## Melee bench: F40

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 283 over 8 battles (35.4 per battle, most in one battle 41). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.3 | 91.2 | 199 / 280 | 1.79 | 20.7% | 44232 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 20.7% | 199 |
| kawigi.mini.Coriantumr 1.1 | 2.0 | 14.4% | 37 |
| kano.gamma.KanoGamma 1.8 | 3.1 | 12.4% | 13 |
| mz.AntiGrav 1.0 | 4.4 | 11.3% | 8 |
| Polkwane.SmashMelee 1.0 | 4.6 | 10.7% | 6 |
| stelo.Randomness 1.0 | 6.4 | 8.8% | 13 |
| alpha.BlackIce 1.0 | 6.5 | 9.0% | 4 |
| amk.superstrike.SuperStrike 0.3 | 8.0 | 6.2% | 0 |
| testantiswapgun.AntiSwap 1.0 | 9.4 | 3.5% | 0 |
| sample.Corners 1.0 | 9.6 | 3.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.1 | 93.0 | 25 / 35 | 5641 |
| 2 | 1 | 71.2 | 93.0 | 24 / 35 | 5259 |
| 3 | 1 | 71.6 | 92.7 | 24 / 35 | 5647 |
| 4 | 1 | 71.3 | 91.1 | 24 / 35 | 5552 |
| 5 | 1 | 70.6 | 88.6 | 26 / 35 | 5511 |
| 6 | 1 | 71.3 | 92.4 | 27 / 35 | 5331 |
| 7 | 1 | 71.6 | 91.7 | 25 / 35 | 5592 |
| 8 | 1 | 70.7 | 87.3 | 24 / 35 | 5699 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kawigi.mini.Coriantumr 1.1 | 87 | 86% |
| kano.gamma.KanoGamma 1.8 | 54 | 93% |
| mz.AntiGrav 1.0 | 37 | 97% |
| Polkwane.SmashMelee 1.0 | 24 | 92% |
| stelo.Randomness 1.0 | 9 | 78% |
| alpha.BlackIce 1.0 | 7 | 86% |
| amk.superstrike.SuperStrike 0.3 | 2 | 100% |
| testantiswapgun.AntiSwap 1.0 | 1 | 100% |

Hadur died in 81 of 280 rounds, at a mean tick of 792. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kawigi.mini.Coriantumr 1.1 | 28 | 35% | 95 |
| kano.gamma.KanoGamma 1.8 | 16 | 20% | 71 |
| stelo.Randomness 1.0 | 9 | 11% | 26 |
| Polkwane.SmashMelee 1.0 | 9 | 11% | 23 |
| alpha.BlackIce 1.0 | 9 | 11% | 20 |
| mz.AntiGrav 1.0 | 7 | 9% | 34 |
| sample.Corners 1.0 | 2 | 2% | 4 |
| amk.superstrike.SuperStrike 0.3 | 1 | 1% | 4 |
| testantiswapgun.AntiSwap 1.0 | 0 | 0% | 3 |

Posture (Hadur's M records, 265 rounds): 197371 melee ticks, 62949 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 127 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 127 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 1.

Targeting waves (265 rounds): 62802 sent, 56063 reached their opponent, 10540 virtual hits (18.8% of those reached).

## Melee bench: F41

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 239 over 8 battles (29.9 per battle, most in one battle 38). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.0 | 90.2 | 181 / 280 | 1.88 | 19.4% | 38446 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 19.4% | 181 |
| eem.EvBotNG v12.8 | 2.0 | 15.6% | 64 |
| ary.Swarm 1.1 | 3.3 | 13.0% | 14 |
| lessonz.robocode.Oz 0.5.0 | 3.8 | 12.7% | 12 |
| simonton.nano.MeleeSeed 1.8 | 5.0 | 10.5% | 6 |
| shrub.Silver v048 | 6.1 | 8.6% | 0 |
| zyx.nano.Ant 1.1 | 6.9 | 7.2% | 0 |
| jsal.Jsalbot 1.0 | 8.4 | 5.5% | 3 |
| stelo.Mirror 1.1 | 8.6 | 5.4% | 0 |
| acogdev.alpha 0.2 | 10.0 | 2.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.3 | 91.4 | 22 / 35 | 5018 |
| 2 | 1 | 70.8 | 94.6 | 26 / 35 | 4785 |
| 3 | 1 | 70.3 | 90.2 | 23 / 35 | 4888 |
| 4 | 1 | 70.5 | 93.0 | 27 / 35 | 4581 |
| 5 | 1 | 69.9 | 89.5 | 20 / 35 | 4980 |
| 6 | 1 | 69.2 | 87.6 | 20 / 35 | 4755 |
| 7 | 1 | 68.1 | 85.4 | 19 / 35 | 4346 |
| 8 | 1 | 70.5 | 89.8 | 24 / 35 | 5093 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.EvBotNG v12.8 | 109 | 73% |
| ary.Swarm 1.1 | 43 | 93% |
| lessonz.robocode.Oz 0.5.0 | 36 | 94% |
| simonton.nano.MeleeSeed 1.8 | 19 | 100% |
| shrub.Silver v048 | 3 | 100% |
| zyx.nano.Ant 1.1 | 3 | 100% |
| jsal.Jsalbot 1.0 | 1 | 100% |

Hadur died in 100 of 280 rounds, at a mean tick of 1004. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.EvBotNG v12.8 | 43 | 43% | 129 |
| lessonz.robocode.Oz 0.5.0 | 21 | 21% | 49 |
| ary.Swarm 1.1 | 20 | 20% | 52 |
| simonton.nano.MeleeSeed 1.8 | 6 | 6% | 25 |
| zyx.nano.Ant 1.1 | 5 | 5% | 9 |
| jsal.Jsalbot 1.0 | 3 | 3% | 5 |
| shrub.Silver v048 | 1 | 1% | 5 |
| stelo.Mirror 1.1 | 1 | 1% | 2 |
| acogdev.alpha 0.2 | 0 | 0% | 1 |

Posture (Hadur's M records, 267 rounds): 198642 melee ticks, 115399 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 94 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 94 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 64076 sent, 57361 reached their opponent, 8593 virtual hits (15.0% of those reached).

## Melee bench: F42

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 251 over 8 battles (31.4 per battle, most in one battle 37). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.1 | 93.5 | 205 / 280 | 1.59 | 21.4% | 51341 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 21.4% | 205 |
| wompi.Wallaby 5.1 | 2.1 | 15.0% | 30 |
| maribo.mini.MiniQuester 0.1 | 3.3 | 13.9% | 17 |
| ara.Shera 0.88 | 3.6 | 12.5% | 25 |
| amz.NanoClone 1.41 | 5.0 | 9.4% | 0 |
| dsw.StaticD 1.0 | 6.3 | 6.6% | 3 |
| maribo.IotaCT 1.1 | 7.1 | 6.2% | 0 |
| stelo.MirrorMicro 1.0 | 8.5 | 5.3% | 0 |
| mme.NikeEnhanced 2.0 | 8.5 | 5.2% | 0 |
| de.simpleworks.robocode.bots.swiBot 1.1 | 9.6 | 4.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.6 | 93.0 | 25 / 35 | 6266 |
| 2 | 1 | 72.9 | 94.3 | 27 / 35 | 6643 |
| 3 | 1 | 73.2 | 96.2 | 29 / 35 | 6666 |
| 4 | 1 | 71.8 | 92.7 | 24 / 35 | 6511 |
| 5 | 1 | 71.8 | 91.7 | 24 / 35 | 6605 |
| 6 | 1 | 71.7 | 93.0 | 25 / 35 | 6109 |
| 7 | 1 | 71.8 | 94.0 | 26 / 35 | 6135 |
| 8 | 1 | 72.0 | 92.7 | 25 / 35 | 6406 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| wompi.Wallaby 5.1 | 114 | 94% |
| maribo.mini.MiniQuester 0.1 | 70 | 91% |
| ara.Shera 0.88 | 38 | 79% |
| amz.NanoClone 1.41 | 2 | 100% |
| dsw.StaticD 1.0 | 2 | 50% |
| maribo.IotaCT 1.1 | 1 | 100% |

Hadur died in 77 of 280 rounds, at a mean tick of 947. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| ara.Shera 0.88 | 26 | 34% | 59 |
| wompi.Wallaby 5.1 | 23 | 30% | 112 |
| maribo.mini.MiniQuester 0.1 | 17 | 22% | 80 |
| amz.NanoClone 1.41 | 7 | 9% | 12 |
| dsw.StaticD 1.0 | 3 | 4% | 9 |
| de.simpleworks.robocode.bots.swiBot 1.1 | 1 | 1% | 1 |
| mme.NikeEnhanced 2.0 | 0 | 0% | 4 |
| maribo.IotaCT 1.1 | 0 | 0% | 2 |
| stelo.MirrorMicro 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 265 rounds): 217420 melee ticks, 68994 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 55 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 55 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 65971 sent, 59636 reached their opponent, 11184 virtual hits (18.8% of those reached).

## Melee bench: F43

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 253 over 8 battles (31.6 per battle, most in one battle 37). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.2 | 81.0 | 81 / 280 | 2.71 | 16.8% | 35780 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| jk.melee.Neuromancer 7.12 | 1.0 | 20.1% | 169 |
| hadur117.Hadur 3.27aa | 2.0 | 16.8% | 81 |
| brainfade.melee.Dusk 0.44 | 3.4 | 12.3% | 16 |
| dummy.micro.Sparrow 2.5 | 3.9 | 11.7% | 6 |
| wcsv.melee.EngineerMelee 0.1 | 4.9 | 10.8% | 4 |
| Krabb.akim2.Akim2 1.1b | 5.9 | 9.3% | 4 |
| mz.NanoGod 2.02 | 7.3 | 7.7% | 0 |
| jab.DiamondStealer 5 | 7.8 | 7.3% | 0 |
| cvt.Firsty 1.0 | 9.0 | 3.5% | 0 |
| sample.SittingDuck 1.0 | 10.0 | 0.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 64.7 | 74.3 | 9 / 35 | 3675 |
| 2 | 2 | 68.1 | 84.8 | 12 / 35 | 4351 |
| 3 | 2 | 66.8 | 79.0 | 10 / 35 | 4520 |
| 4 | 2 | 66.4 | 80.6 | 8 / 35 | 4195 |
| 5 | 2 | 67.1 | 80.0 | 10 / 35 | 4564 |
| 6 | 2 | 67.8 | 82.2 | 7 / 35 | 4709 |
| 7 | 2 | 68.7 | 82.9 | 14 / 35 | 5063 |
| 8 | 2 | 68.3 | 84.1 | 11 / 35 | 4703 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| jk.melee.Neuromancer 7.12 | 107 | 40% |
| brainfade.melee.Dusk 0.44 | 24 | 79% |
| dummy.micro.Sparrow 2.5 | 12 | 75% |
| Krabb.akim2.Akim2 1.1b | 8 | 63% |
| wcsv.melee.EngineerMelee 0.1 | 5 | 80% |
| mz.NanoGod 2.02 | 1 | 100% |

Hadur died in 199 of 280 rounds, at a mean tick of 1317. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| jk.melee.Neuromancer 7.12 | 112 | 56% | 159 |
| brainfade.melee.Dusk 0.44 | 30 | 15% | 47 |
| dummy.micro.Sparrow 2.5 | 23 | 12% | 32 |
| wcsv.melee.EngineerMelee 0.1 | 13 | 7% | 14 |
| Krabb.akim2.Akim2 1.1b | 11 | 6% | 16 |
| mz.NanoGod 2.02 | 9 | 5% | 11 |
| jab.DiamondStealer 5 | 1 | 1% | 1 |

Posture (Hadur's M records, 268 rounds): 203756 melee ticks, 193314 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 46 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (268 rounds): longest scan gap while four or more were alive 46 ticks (268 rounds over 8); rounds whose longest gap at any count was over 8: 268; robots dropped as dead without a death event: 0.

Targeting waves (268 rounds): 62994 sent, 56255 reached their opponent, 9059 virtual hits (16.1% of those reached).

## Melee bench: F44

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 299 over 8 battles (37.4 per battle, most in one battle 49). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.5 | 94.4 | 221 / 280 | 1.51 | 22.0% | 51197 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 22.0% | 221 |
| stelo.Liblix 0.3.1 | 2.1 | 15.1% | 38 |
| tzu.TheArtOfWar 1.2 | 2.9 | 13.5% | 12 |
| jwirde.Gort 2.0 | 4.8 | 9.0% | 4 |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 4.8 | 9.2% | 1 |
| stf.PanzerGeneral 0.1 | 6.6 | 7.3% | 2 |
| disan.Chair 2.2.0 | 6.8 | 7.4% | 2 |
| wompi.Quokka 1.6 | 7.3 | 7.2% | 1 |
| sample.Crazy 1.0 | 9.3 | 4.9% | 0 |
| amk.jointstrike.JointStrike 0.2 | 9.6 | 4.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.6 | 88.9 | 22 / 35 | 6043 |
| 2 | 1 | 73.3 | 96.2 | 30 / 35 | 6517 |
| 3 | 1 | 71.7 | 89.8 | 23 / 35 | 6515 |
| 4 | 1 | 72.7 | 93.7 | 28 / 35 | 6667 |
| 5 | 1 | 73.1 | 96.5 | 30 / 35 | 6362 |
| 6 | 1 | 73.3 | 97.5 | 31 / 35 | 6319 |
| 7 | 1 | 72.8 | 94.9 | 29 / 35 | 6601 |
| 8 | 1 | 72.8 | 97.5 | 28 / 35 | 6173 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| stelo.Liblix 0.3.1 | 115 | 90% |
| tzu.TheArtOfWar 1.2 | 84 | 92% |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 16 | 100% |
| jwirde.Gort 2.0 | 12 | 100% |
| disan.Chair 2.2.0 | 7 | 100% |
| stf.PanzerGeneral 0.1 | 4 | 75% |
| wompi.Quokka 1.6 | 2 | 100% |
| sample.Crazy 1.0 | 1 | 100% |

Hadur died in 59 of 280 rounds, at a mean tick of 853. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| stelo.Liblix 0.3.1 | 25 | 42% | 133 |
| tzu.TheArtOfWar 1.2 | 18 | 31% | 79 |
| jwirde.Gort 2.0 | 6 | 10% | 23 |
| stf.PanzerGeneral 0.1 | 4 | 7% | 8 |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 3 | 5% | 17 |
| disan.Chair 2.2.0 | 3 | 5% | 9 |
| wompi.Quokka 1.6 | 0 | 0% | 4 |
| sample.Crazy 1.0 | 0 | 0% | 3 |
| amk.jointstrike.JointStrike 0.2 | 0 | 0% | 1 |

Posture (Hadur's M records, 268 rounds): 198584 melee ticks, 73696 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 47 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (268 rounds): longest scan gap while four or more were alive 47 ticks (268 rounds over 8); rounds whose longest gap at any count was over 8: 268; robots dropped as dead without a death event: 0.

Targeting waves (268 rounds): 66964 sent, 60537 reached their opponent, 12223 virtual hits (20.2% of those reached).

## Melee bench: F45

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 267 over 8 battles (33.4 per battle, most in one battle 38). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.1 | 91.2 | 166 / 280 | 1.79 | 21.0% | 49142 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 21.0% | 166 |
| jje.BagPuss 1.2 | 2.4 | 11.9% | 10 |
| eem.IWillFireNoBullet v2.8 | 3.0 | 11.5% | 81 |
| sul.Lunar 1.1 | 4.4 | 10.8% | 14 |
| myl.nano.Graviton 1.10 | 4.5 | 10.5% | 4 |
| pez.mini.ChironexFleckeri 0.5 | 6.5 | 8.4% | 3 |
| fm.claire 1.7 | 6.8 | 8.4% | 0 |
| hvilela.HVilela 0.9 | 7.5 | 7.7% | 0 |
| wit.Deep7 2.0 | 9.1 | 5.6% | 2 |
| abud.ThirdRobo 1.0 | 9.9 | 4.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.7 | 91.4 | 21 / 35 | 5724 |
| 2 | 1 | 72.0 | 93.7 | 20 / 35 | 6316 |
| 3 | 1 | 71.0 | 90.8 | 23 / 35 | 5964 |
| 4 | 1 | 72.2 | 92.7 | 25 / 35 | 6583 |
| 5 | 1 | 70.5 | 91.7 | 18 / 35 | 5930 |
| 6 | 1 | 70.0 | 86.7 | 17 / 35 | 6100 |
| 7 | 1 | 72.1 | 93.0 | 21 / 35 | 6686 |
| 8 | 1 | 70.6 | 89.8 | 21 / 35 | 5839 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.IWillFireNoBullet v2.8 | 98 | 50% |
| jje.BagPuss 1.2 | 39 | 85% |
| sul.Lunar 1.1 | 39 | 95% |
| myl.nano.Graviton 1.10 | 26 | 92% |
| pez.mini.ChironexFleckeri 0.5 | 12 | 83% |
| fm.claire 1.7 | 6 | 100% |
| wit.Deep7 2.0 | 5 | 100% |
| hvilela.HVilela 0.9 | 2 | 100% |

Hadur died in 114 of 280 rounds, at a mean tick of 1854. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.IWillFireNoBullet v2.8 | 59 | 52% | 0 |
| jje.BagPuss 1.2 | 21 | 18% | 86 |
| sul.Lunar 1.1 | 14 | 12% | 74 |
| myl.nano.Graviton 1.10 | 9 | 8% | 50 |
| pez.mini.ChironexFleckeri 0.5 | 7 | 6% | 23 |
| fm.claire 1.7 | 3 | 3% | 18 |
| wit.Deep7 2.0 | 1 | 1% | 15 |
| hvilela.HVilela 0.9 | 0 | 0% | 8 |
| abud.ThirdRobo 1.0 | 0 | 0% | 2 |

Posture (Hadur's M records, 265 rounds): 278016 melee ticks, 136903 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 64 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 64 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 80618 sent, 74250 reached their opponent, 10356 virtual hits (13.9% of those reached).

## Melee bench: F46

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 266 over 8 battles (33.3 per battle, most in one battle 65). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.5 | 85.9 | 108 / 280 | 2.27 | 17.6% | 36659 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.4 | 17.6% | 108 |
| kc.mini.Mirage 0.2 | 2.0 | 16.6% | 71 |
| rsalesc.melee.Medina 0.4.5 | 2.6 | 15.8% | 82 |
| mz.MicroSheep 1.0 | 4.6 | 10.1% | 6 |
| cx.Princess 1.0 | 4.9 | 10.1% | 11 |
| sadoner.killer 0.2 | 5.6 | 9.2% | 1 |
| arthord.NanoSatanMelee Beta | 6.9 | 7.4% | 1 |
| jeremyreeder.collective.Prophet 5 | 8.0 | 5.6% | 0 |
| kurios.DOSexe .9a | 9.0 | 4.6% | 0 |
| mbro.Detektor3 0.1.1 | 10.0 | 3.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.4 | 88.9 | 13 / 35 | 4845 |
| 2 | 1 | 67.5 | 84.4 | 12 / 35 | 4717 |
| 3 | 1 | 69.4 | 91.4 | 20 / 35 | 4734 |
| 4 | 1 | 69.2 | 89.5 | 18 / 35 | 5036 |
| 5 | 1 | 66.9 | 85.4 | 10 / 35 | 4487 |
| 6 | 2 | 66.4 | 84.1 | 12 / 35 | 4255 |
| 7 | 1 | 66.0 | 81.9 | 13 / 35 | 4338 |
| 8 | 3 | 65.9 | 81.6 | 10 / 35 | 4247 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kc.mini.Mirage 0.2 | 90 | 62% |
| rsalesc.melee.Medina 0.4.5 | 68 | 49% |
| cx.Princess 1.0 | 11 | 82% |
| mz.MicroSheep 1.0 | 9 | 67% |
| arthord.NanoSatanMelee Beta | 4 | 75% |
| sadoner.killer 0.2 | 1 | 100% |

Hadur died in 172 of 280 rounds, at a mean tick of 1043. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kc.mini.Mirage 0.2 | 70 | 41% | 128 |
| rsalesc.melee.Medina 0.4.5 | 61 | 35% | 95 |
| mz.MicroSheep 1.0 | 12 | 7% | 16 |
| cx.Princess 1.0 | 11 | 6% | 19 |
| arthord.NanoSatanMelee Beta | 8 | 5% | 11 |
| sadoner.killer 0.2 | 8 | 5% | 8 |
| kurios.DOSexe .9a | 2 | 1% | 3 |

Posture (Hadur's M records, 266 rounds): 199423 melee ticks, 119746 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 33 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 33 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 57439 sent, 50860 reached their opponent, 7342 virtual hits (14.4% of those reached).

