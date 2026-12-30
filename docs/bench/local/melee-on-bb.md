# Bench suite: melee-census-317.txt

## Melee bench: F01

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 306 over 8 battles (38.3 per battle, most in one battle 50). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.5 | 89.4 | 147 / 280 | 1.96 | 18.9% | 43865 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.3 | 18.9% | 147 |
| voidious.Diamond 1.8.28 | 1.8 | 18.5% | 109 |
| sgp.JollyNinja 3.53 | 3.5 | 11.5% | 20 |
| simonton.nano.WeekendObsession_Melee 1.0 | 3.6 | 11.6% | 4 |
| lorneswork.Predator 1.0 | 5.1 | 10.1% | 0 |
| mz.MicroGodMelee 1 | 5.8 | 9.4% | 3 |
| adt.Ar2 1.0 | 7.0 | 7.1% | 0 |
| kawigi.sbf.FloodSonnet 0.9 | 8.0 | 5.7% | 0 |
| skm.butterfly 1.0 | 9.0 | 4.6% | 0 |
| mym.EdgeStalker 1.0 | 10.0 | 2.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 69.2 | 89.5 | 16 / 35 | 5531 |
| 2 | 2 | 69.5 | 90.2 | 18 / 35 | 5406 |
| 3 | 1 | 69.3 | 89.2 | 19 / 35 | 5172 |
| 4 | 1 | 68.6 | 87.3 | 15 / 35 | 5671 |
| 5 | 1 | 70.0 | 91.4 | 24 / 35 | 5128 |
| 6 | 1 | 70.1 | 90.8 | 16 / 35 | 5946 |
| 7 | 1 | 69.7 | 88.9 | 23 / 35 | 5394 |
| 8 | 1 | 69.3 | 87.6 | 16 / 35 | 5617 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| voidious.Diamond 1.8.28 | 161 | 57% |
| sgp.JollyNinja 3.53 | 29 | 76% |
| simonton.nano.WeekendObsession_Melee 1.0 | 13 | 92% |
| mz.MicroGodMelee 1 | 12 | 83% |
| lorneswork.Predator 1.0 | 8 | 100% |
| adt.Ar2 1.0 | 2 | 100% |
| kawigi.sbf.FloodSonnet 0.9 | 1 | 100% |

Hadur died in 137 of 280 rounds, at a mean tick of 1340. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| voidious.Diamond 1.8.28 | 76 | 55% | 180 |
| sgp.JollyNinja 3.53 | 18 | 13% | 31 |
| simonton.nano.WeekendObsession_Melee 1.0 | 16 | 12% | 27 |
| lorneswork.Predator 1.0 | 13 | 9% | 19 |
| mz.MicroGodMelee 1 | 6 | 4% | 14 |
| adt.Ar2 1.0 | 3 | 2% | 4 |
| kawigi.sbf.FloodSonnet 0.9 | 2 | 1% | 4 |
| skm.butterfly 1.0 | 0 | 0% | 1 |
3 death(s) with no robot to name.

Posture (Hadur's M records, 265 rounds): 179246 melee ticks, 314880 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 71 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 71 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 57283 sent, 50717 reached their opponent, 9397 virtual hits (18.5% of those reached).

## Melee bench: F02

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 328 over 8 battles (41.0 per battle, most in one battle 46). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.5 | 88.1 | 155 / 280 | 2.07 | 19.4% | 42295 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 19.4% | 155 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 2.3 | 14.3% | 36 |
| pulsar.PulsarMax 0.8.9 | 2.8 | 13.7% | 53 |
| lrem.micro.SpikeSoldier 0.4 | 4.1 | 11.5% | 3 |
| com.cohesiva.robocode.ManOwaR 1.0 | 5.3 | 9.8% | 10 |
| fnc.bandit.Bandit 5.2.0 | 6.4 | 8.2% | 4 |
| Noran.BitchingElk 0.054 | 7.0 | 7.8% | 6 |
| sch.Simone 0.3d | 7.3 | 7.3% | 13 |
| stelo.PatternRobot 1.0 | 9.0 | 4.7% | 0 |
| fullsail.SweetTea 1.1 | 10.0 | 3.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.7 | 88.9 | 20 / 35 | 5215 |
| 2 | 1 | 68.4 | 86.0 | 16 / 35 | 5070 |
| 3 | 1 | 67.3 | 82.5 | 16 / 35 | 4822 |
| 4 | 1 | 70.1 | 88.6 | 22 / 35 | 5436 |
| 5 | 1 | 70.4 | 91.7 | 19 / 35 | 5307 |
| 6 | 1 | 69.1 | 87.6 | 21 / 35 | 5152 |
| 7 | 1 | 71.6 | 93.0 | 22 / 35 | 5903 |
| 8 | 1 | 69.2 | 86.7 | 19 / 35 | 5390 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rsalesc.roborio.RoborioPorradeiro 1.1b | 73 | 75% |
| pulsar.PulsarMax 0.8.9 | 61 | 52% |
| com.cohesiva.robocode.ManOwaR 1.0 | 25 | 84% |
| lrem.micro.SpikeSoldier 0.4 | 18 | 94% |
| sch.Simone 0.3d | 17 | 71% |
| Noran.BitchingElk 0.054 | 16 | 88% |
| fnc.bandit.Bandit 5.2.0 | 5 | 80% |

Hadur died in 126 of 280 rounds, at a mean tick of 973. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pulsar.PulsarMax 0.8.9 | 40 | 32% | 69 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 31 | 25% | 84 |
| lrem.micro.SpikeSoldier 0.4 | 15 | 12% | 26 |
| sch.Simone 0.3d | 14 | 11% | 25 |
| fnc.bandit.Bandit 5.2.0 | 11 | 9% | 15 |
| com.cohesiva.robocode.ManOwaR 1.0 | 7 | 6% | 32 |
| Noran.BitchingElk 0.054 | 5 | 4% | 21 |
| stelo.PatternRobot 1.0 | 3 | 2% | 5 |
| fullsail.SweetTea 1.1 | 0 | 0% | 3 |

Posture (Hadur's M records, 268 rounds): 221216 melee ticks, 78934 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 64 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (268 rounds): longest scan gap while four or more were alive 64 ticks (268 rounds over 8); rounds whose longest gap at any count was over 8: 268; robots dropped as dead without a death event: 0.

Targeting waves (268 rounds): 76025 sent, 69463 reached their opponent, 10951 virtual hits (15.8% of those reached).

## Melee bench: F03

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 300 over 8 battles (37.5 per battle, most in one battle 46). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.6 | 93.3 | 231 / 280 | 1.60 | 21.3% | 53938 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 21.3% | 231 |
| radnor.DoctorBob 1.42 | 2.0 | 13.7% | 19 |
| kawigi.nano.Lib 1.0 | 3.4 | 12.7% | 10 |
| vuen.Cake 2.51 | 3.6 | 12.2% | 19 |
| urdos.URDOS 1.3 | 5.1 | 9.2% | 0 |
| adt.Ar1 2.1 | 6.1 | 7.5% | 0 |
| oa.weak.FlyMk1 0.1 | 7.3 | 6.6% | 0 |
| ghent.ArthurPanzergon 1.0.0 | 7.8 | 6.4% | 1 |
| de.simpleworks.robocode.bots.swiBot 1.0 | 9.1 | 5.4% | 0 |
| bwbaugh.nano.Tirunculus 0.0.0a | 9.6 | 4.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.1 | 97.5 | 31 / 35 | 7352 |
| 2 | 1 | 68.9 | 86.7 | 23 / 35 | 5857 |
| 3 | 1 | 71.4 | 93.0 | 29 / 35 | 6583 |
| 4 | 1 | 72.0 | 94.0 | 30 / 35 | 6659 |
| 5 | 1 | 72.3 | 95.6 | 31 / 35 | 6783 |
| 6 | 1 | 70.7 | 90.5 | 28 / 35 | 6498 |
| 7 | 1 | 72.7 | 93.7 | 30 / 35 | 7361 |
| 8 | 1 | 72.0 | 95.6 | 29 / 35 | 6845 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| vuen.Cake 2.51 | 96 | 90% |
| radnor.DoctorBob 1.42 | 86 | 99% |
| kawigi.nano.Lib 1.0 | 47 | 91% |
| oa.weak.FlyMk1 0.1 | 6 | 100% |
| urdos.URDOS 1.3 | 6 | 100% |
| adt.Ar1 2.1 | 3 | 100% |
| ghent.ArthurPanzergon 1.0.0 | 2 | 50% |
| de.simpleworks.robocode.bots.swiBot 1.0 | 1 | 100% |

Hadur died in 49 of 280 rounds, at a mean tick of 651. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| radnor.DoctorBob 1.42 | 14 | 29% | 77 |
| vuen.Cake 2.51 | 12 | 24% | 99 |
| bwbaugh.nano.Tirunculus 0.0.0a | 7 | 14% | 9 |
| kawigi.nano.Lib 1.0 | 6 | 12% | 44 |
| urdos.URDOS 1.3 | 4 | 8% | 16 |
| ghent.ArthurPanzergon 1.0.0 | 3 | 6% | 9 |
| oa.weak.FlyMk1 0.1 | 1 | 2% | 13 |
| adt.Ar1 2.1 | 1 | 2% | 3 |
| de.simpleworks.robocode.bots.swiBot 1.0 | 1 | 2% | 3 |

Posture (Hadur's M records, 267 rounds): 166694 melee ticks, 54818 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 41 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 41 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 49425 sent, 42826 reached their opponent, 10536 virtual hits (24.6% of those reached).

## Melee bench: F04

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 197 over 8 battles (24.6 per battle, most in one battle 34). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.2 | 88.8 | 88 / 280 | 2.01 | 19.0% | 49223 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 21.9% | 177 |
| hadur117.Hadur 3.27bb | 2.0 | 19.0% | 88 |
| apc.LeeroyJenkins2 1.0 | 3.0 | 13.5% | 8 |
| TNT.TNT 0.99.1 | 4.0 | 10.8% | 6 |
| josago.Jorgito 0.16 | 5.0 | 8.9% | 1 |
| css.Delitioner 0.11 | 6.0 | 7.5% | 0 |
| tj.zombie1n 1.0.1 | 7.3 | 6.0% | 0 |
| rampancy.Durandal 2.1d | 7.9 | 5.4% | 0 |
| spin.Bugstard 0.012b | 9.4 | 3.7% | 0 |
| sp.Nanos.Ember 1.1 | 9.5 | 3.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 69.2 | 86.0 | 9 / 35 | 5881 |
| 2 | 2 | 71.6 | 90.5 | 17 / 35 | 6528 |
| 3 | 2 | 69.9 | 88.6 | 11 / 35 | 5914 |
| 4 | 2 | 70.0 | 86.7 | 12 / 35 | 6298 |
| 5 | 2 | 70.4 | 90.2 | 8 / 35 | 6357 |
| 6 | 2 | 70.4 | 88.3 | 12 / 35 | 6139 |
| 7 | 2 | 70.4 | 91.1 | 11 / 35 | 5947 |
| 8 | 2 | 69.9 | 88.9 | 8 / 35 | 6159 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 190 | 34% |
| apc.LeeroyJenkins2 1.0 | 17 | 82% |
| TNT.TNT 0.99.1 | 13 | 62% |
| spin.Bugstard 0.012b | 1 | 100% |
| josago.Jorgito 0.16 | 1 | 0% |
| css.Delitioner 0.11 | 1 | 100% |

Hadur died in 192 of 280 rounds, at a mean tick of 2215. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 147 | 77% | 213 |
| apc.LeeroyJenkins2 1.0 | 20 | 10% | 35 |
| TNT.TNT 0.99.1 | 13 | 7% | 20 |
| josago.Jorgito 0.16 | 9 | 5% | 9 |
| css.Delitioner 0.11 | 2 | 1% | 2 |
| rampancy.Durandal 2.1d | 1 | 1% | 1 |

Posture (Hadur's M records, 267 rounds): 247303 melee ticks, 376266 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 83 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 83 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 74703 sent, 68167 reached their opponent, 9690 virtual hits (14.2% of those reached).

## Melee bench: F05

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 243 over 8 battles (30.4 per battle, most in one battle 40). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 65.4 | 79.5 | 68 / 280 | 2.85 | 15.9% | 33826 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| cb.fire.Firestarter 2.0f | 1.0 | 18.2% | 132 |
| justin.DemonicRage 3.4 | 2.4 | 16.5% | 60 |
| hadur117.Hadur 3.27bb | 2.6 | 15.9% | 68 |
| wompi.Numbat 2.1 | 4.1 | 12.3% | 14 |
| axeBots.HataMoto 3.09 | 5.0 | 9.6% | 5 |
| ms.Ares 0.19 | 5.9 | 8.8% | 1 |
| davidalves.net.DuelistMicroMelee 1.4 | 7.5 | 5.3% | 0 |
| supersample.SuperBoxBot 1.0 | 7.5 | 5.7% | 0 |
| GarmBox.Oranges 1.0 | 9.3 | 4.1% | 0 |
| Queens_teamrobot.UltraRazor 1.0 | 9.8 | 3.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 3 | 63.7 | 75.9 | 6 / 35 | 3797 |
| 2 | 2 | 64.5 | 76.8 | 9 / 35 | 4078 |
| 3 | 3 | 66.3 | 80.6 | 10 / 35 | 4470 |
| 4 | 2 | 66.0 | 81.6 | 8 / 35 | 4442 |
| 5 | 2 | 66.0 | 81.3 | 10 / 35 | 4249 |
| 6 | 3 | 65.2 | 79.7 | 7 / 35 | 4157 |
| 7 | 3 | 65.7 | 80.6 | 9 / 35 | 4154 |
| 8 | 3 | 66.0 | 79.4 | 9 / 35 | 4479 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| justin.DemonicRage 3.4 | 49 | 53% |
| cb.fire.Firestarter 2.0f | 48 | 48% |
| wompi.Numbat 2.1 | 19 | 79% |
| axeBots.HataMoto 3.09 | 5 | 60% |
| ms.Ares 0.19 | 1 | 0% |
| supersample.SuperBoxBot 1.0 | 1 | 100% |

Hadur died in 213 of 280 rounds, at a mean tick of 907. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| justin.DemonicRage 3.4 | 76 | 36% | 102 |
| cb.fire.Firestarter 2.0f | 71 | 33% | 97 |
| wompi.Numbat 2.1 | 36 | 17% | 46 |
| axeBots.HataMoto 3.09 | 13 | 6% | 18 |
| ms.Ares 0.19 | 10 | 5% | 10 |
| supersample.SuperBoxBot 1.0 | 4 | 2% | 4 |
| davidalves.net.DuelistMicroMelee 1.4 | 2 | 1% | 2 |
| GarmBox.Oranges 1.0 | 1 | 0% | 1 |

Posture (Hadur's M records, 270 rounds): 205589 melee ticks, 94132 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 56 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (270 rounds): longest scan gap while four or more were alive 56 ticks (270 rounds over 8); rounds whose longest gap at any count was over 8: 270; robots dropped as dead without a death event: 0.

Targeting waves (270 rounds): 61642 sent, 54896 reached their opponent, 8529 virtual hits (15.5% of those reached).

## Melee bench: F06

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 304 over 8 battles (38.0 per battle, most in one battle 46). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.9 | 93.4 | 215 / 280 | 1.59 | 21.2% | 47890 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 21.2% | 215 |
| jekl.StoneGhost 0.7 | 2.1 | 14.4% | 19 |
| origin.SleepSiphon 1.7b | 2.9 | 13.2% | 31 |
| pe.minimelee.SandboxMiniMelee 1.1 | 4.0 | 11.7% | 11 |
| mld.Wisdom 1.0 | 5.1 | 10.0% | 1 |
| gg.Wolverine 2.0 | 5.9 | 8.2% | 1 |
| ers.nano.hawk.HawkLA 3.0m | 7.8 | 6.5% | 3 |
| DBall.NUKE 0.1 | 7.9 | 6.2% | 0 |
| spinnercat.Omen 1.0 | 8.4 | 5.8% | 0 |
| sample.Fire 1.0 | 10.0 | 2.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.6 | 94.9 | 28 / 35 | 6358 |
| 2 | 1 | 70.9 | 90.2 | 26 / 35 | 5620 |
| 3 | 1 | 71.4 | 92.7 | 25 / 35 | 5781 |
| 4 | 1 | 71.9 | 92.1 | 27 / 35 | 6051 |
| 5 | 1 | 70.8 | 91.1 | 24 / 35 | 5790 |
| 6 | 1 | 72.1 | 95.2 | 29 / 35 | 5871 |
| 7 | 1 | 72.9 | 94.6 | 27 / 35 | 6287 |
| 8 | 1 | 72.8 | 96.5 | 29 / 35 | 6132 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| jekl.StoneGhost 0.7 | 84 | 94% |
| origin.SleepSiphon 1.7b | 60 | 95% |
| pe.minimelee.SandboxMiniMelee 1.1 | 46 | 93% |
| gg.Wolverine 2.0 | 16 | 100% |
| mld.Wisdom 1.0 | 9 | 100% |
| ers.nano.hawk.HawkLA 3.0m | 8 | 88% |
| DBall.NUKE 0.1 | 3 | 100% |
| sample.Fire 1.0 | 1 | 100% |

Hadur died in 66 of 280 rounds, at a mean tick of 872. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| origin.SleepSiphon 1.7b | 22 | 33% | 95 |
| jekl.StoneGhost 0.7 | 20 | 30% | 86 |
| pe.minimelee.SandboxMiniMelee 1.1 | 9 | 14% | 40 |
| mld.Wisdom 1.0 | 9 | 14% | 20 |
| gg.Wolverine 2.0 | 3 | 5% | 15 |
| ers.nano.hawk.HawkLA 3.0m | 2 | 3% | 17 |
| DBall.NUKE 0.1 | 0 | 0% | 4 |
| spinnercat.Omen 1.0 | 0 | 0% | 2 |
| sample.Fire 1.0 | 0 | 0% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 265 rounds): 198473 melee ticks, 64883 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 33 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 33 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 59303 sent, 53045 reached their opponent, 11102 virtual hits (20.9% of those reached).

## Melee bench: F07

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 220 over 8 battles (27.5 per battle, most in one battle 36). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.9 | 95.3 | 203 / 280 | 1.42 | 22.1% | 56286 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 22.1% | 203 |
| rsalesc.melee.Monk 0.3.6c | 2.3 | 16.1% | 32 |
| rtk.Tachikoma 1.0 | 2.8 | 15.9% | 28 |
| oog.melee.CapuletDroid 1.1 | 4.1 | 11.3% | 6 |
| franzor.Lizt 1.3.1 | 4.9 | 10.5% | 14 |
| lrem.micro.MoggFanatic 0.2 | 6.3 | 8.2% | 0 |
| exauge.GateKeeper 1.1.121g | 6.8 | 7.5% | 0 |
| skm.PateranBotlock2 1.0 | 8.0 | 4.4% | 0 |
| sample.Target 1.0 | 9.3 | 2.2% | 0 |
| drd.Dreadknoght 0.9 | 9.8 | 1.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.6 | 95.6 | 24 / 35 | 7073 |
| 2 | 1 | 72.9 | 94.3 | 23 / 35 | 6463 |
| 3 | 1 | 74.3 | 94.9 | 26 / 35 | 7053 |
| 4 | 1 | 74.5 | 97.1 | 28 / 35 | 7228 |
| 5 | 1 | 74.7 | 96.2 | 29 / 35 | 7596 |
| 6 | 1 | 73.3 | 94.3 | 23 / 35 | 6900 |
| 7 | 1 | 73.7 | 95.2 | 26 / 35 | 6852 |
| 8 | 1 | 74.0 | 94.9 | 24 / 35 | 7121 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rtk.Tachikoma 1.0 | 120 | 84% |
| rsalesc.melee.Monk 0.3.6c | 67 | 67% |
| oog.melee.CapuletDroid 1.1 | 37 | 97% |
| franzor.Lizt 1.3.1 | 29 | 69% |
| lrem.micro.MoggFanatic 0.2 | 1 | 100% |

Hadur died in 79 of 280 rounds, at a mean tick of 1495. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rtk.Tachikoma 1.0 | 30 | 38% | 128 |
| rsalesc.melee.Monk 0.3.6c | 29 | 37% | 84 |
| franzor.Lizt 1.3.1 | 11 | 14% | 2 |
| oog.melee.CapuletDroid 1.1 | 5 | 6% | 53 |
| exauge.GateKeeper 1.1.121g | 2 | 3% | 8 |
| skm.PateranBotlock2 1.0 | 0 | 0% | 2 |
| lrem.micro.MoggFanatic 0.2 | 0 | 0% | 1 |
2 death(s) with no robot to name.

Posture (Hadur's M records, 264 rounds): 240557 melee ticks, 166035 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 94 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 94 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 69878 sent, 63482 reached their opponent, 12274 virtual hits (19.3% of those reached).

## Melee bench: F08

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 431 over 8 battles (53.9 per battle, most in one battle 83). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.9 | 91.0 | 196 / 280 | 1.81 | 20.0% | 41180 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 20.0% | 196 |
| tm.Yuugao 1.0 | 2.6 | 12.7% | 22 |
| shrub.Vapour v159 | 2.6 | 12.8% | 30 |
| Krabb.sliNk.Garm 0.9u | 4.3 | 10.8% | 18 |
| com.spp.robocode.MostlyHarmless 010 | 4.5 | 10.0% | 6 |
| m3thos.Eva00 1.1 | 6.4 | 8.7% | 1 |
| jwst.DAD.DarkAndDarker 1.1 | 6.6 | 8.5% | 4 |
| qualidafial.MajorDick 1.0.1 | 8.8 | 5.8% | 1 |
| zyx.nano.BacillusComma 1.0 | 9.1 | 5.3% | 1 |
| SHAM.WOW 1.4 | 9.1 | 5.5% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.9 | 90.2 | 24 / 35 | 5223 |
| 2 | 1 | 70.6 | 93.7 | 24 / 35 | 5217 |
| 3 | 1 | 70.4 | 92.7 | 26 / 35 | 5342 |
| 4 | 1 | 70.7 | 94.3 | 27 / 35 | 5136 |
| 5 | 1 | 69.2 | 90.8 | 22 / 35 | 4971 |
| 6 | 1 | 71.1 | 94.0 | 27 / 35 | 5513 |
| 7 | 1 | 68.2 | 84.8 | 23 / 35 | 4842 |
| 8 | 1 | 68.7 | 87.3 | 23 / 35 | 4936 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| shrub.Vapour v159 | 69 | 77% |
| tm.Yuugao 1.0 | 67 | 87% |
| com.spp.robocode.MostlyHarmless 010 | 33 | 94% |
| Krabb.sliNk.Garm 0.9u | 28 | 75% |
| jwst.DAD.DarkAndDarker 1.1 | 14 | 79% |
| m3thos.Eva00 1.1 | 12 | 92% |
| SHAM.WOW 1.4 | 6 | 100% |
| qualidafial.MajorDick 1.0.1 | 5 | 100% |

Hadur died in 84 of 280 rounds, at a mean tick of 811. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| shrub.Vapour v159 | 30 | 36% | 73 |
| tm.Yuugao 1.0 | 16 | 19% | 80 |
| com.spp.robocode.MostlyHarmless 010 | 12 | 14% | 37 |
| Krabb.sliNk.Garm 0.9u | 12 | 14% | 33 |
| jwst.DAD.DarkAndDarker 1.1 | 7 | 8% | 28 |
| zyx.nano.BacillusComma 1.0 | 4 | 5% | 6 |
| m3thos.Eva00 1.1 | 2 | 2% | 15 |
| SHAM.WOW 1.4 | 1 | 1% | 5 |
| qualidafial.MajorDick 1.0.1 | 0 | 0% | 2 |

Posture (Hadur's M records, 265 rounds): 190338 melee ticks, 59337 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 70 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 70 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 61300 sent, 54751 reached their opponent, 9426 virtual hits (17.2% of those reached).

## Melee bench: F09

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 311 over 8 battles (38.9 per battle, most in one battle 43). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 65.1 | 79.2 | 108 / 280 | 2.87 | 16.4% | 30899 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.4 | 16.4% | 108 |
| positive.Portia 1.26e | 1.8 | 16.7% | 103 |
| kc.micro.Figment 1.0 | 2.9 | 13.8% | 28 |
| pedersen.Grishnakh 1.0 | 4.4 | 10.3% | 18 |
| yagami.Tidus 0.11 | 4.9 | 10.5% | 3 |
| mc2.enemy.Original 0.9 | 6.0 | 9.3% | 13 |
| dft.Calliope 5.6 | 6.8 | 7.8% | 5 |
| step.nanoPri 1.0 | 8.0 | 5.9% | 1 |
| robar.nano.Assertive_Melee 0.2 | 9.1 | 4.8% | 0 |
| rdm.Dueler 0.4x | 9.9 | 4.5% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 64.3 | 76.8 | 14 / 35 | 3621 |
| 2 | 1 | 64.1 | 78.4 | 14 / 35 | 3704 |
| 3 | 1 | 67.1 | 82.5 | 16 / 35 | 4343 |
| 4 | 1 | 66.6 | 83.2 | 16 / 35 | 3847 |
| 5 | 2 | 65.3 | 78.4 | 13 / 35 | 3817 |
| 6 | 1 | 67.2 | 85.1 | 15 / 35 | 4229 |
| 7 | 3 | 59.7 | 66.3 | 3 / 35 | 3377 |
| 8 | 1 | 66.6 | 82.9 | 17 / 35 | 3961 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| positive.Portia 1.26e | 76 | 62% |
| kc.micro.Figment 1.0 | 38 | 92% |
| pedersen.Grishnakh 1.0 | 17 | 24% |
| mc2.enemy.Original 0.9 | 12 | 67% |
| yagami.Tidus 0.11 | 10 | 90% |
| dft.Calliope 5.6 | 4 | 100% |
| step.nanoPri 1.0 | 1 | 100% |
| rdm.Dueler 0.4x | 1 | 0% |

Hadur died in 172 of 280 rounds, at a mean tick of 807. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| positive.Portia 1.26e | 53 | 31% | 102 |
| kc.micro.Figment 1.0 | 36 | 21% | 70 |
| mc2.enemy.Original 0.9 | 21 | 12% | 32 |
| pedersen.Grishnakh 1.0 | 19 | 11% | 24 |
| yagami.Tidus 0.11 | 18 | 10% | 21 |
| dft.Calliope 5.6 | 7 | 4% | 13 |
| robar.nano.Assertive_Melee 0.2 | 7 | 4% | 7 |
| rdm.Dueler 0.4x | 7 | 4% | 6 |
| step.nanoPri 1.0 | 4 | 2% | 5 |

Posture (Hadur's M records, 268 rounds): 200336 melee ticks, 68858 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 48 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (268 rounds): longest scan gap while four or more were alive 48 ticks (268 rounds over 8); rounds whose longest gap at any count was over 8: 268; robots dropped as dead without a death event: 0.

Targeting waves (268 rounds): 63509 sent, 57192 reached their opponent, 7897 virtual hits (13.8% of those reached).

## Melee bench: F10

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 329 over 8 battles (41.1 per battle, most in one battle 54). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.0 | 95.6 | 231 / 280 | 1.40 | 21.3% | 49421 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 21.3% | 231 |
| DTF.Kludgy 1.2b | 2.1 | 14.3% | 29 |
| ne.Chimera 1.2 | 3.3 | 12.9% | 8 |
| ejb.Polaris 1.0.1 | 3.6 | 12.2% | 5 |
| tvv.micro.Antares 1.1.1 | 5.3 | 10.0% | 4 |
| vStar.RAFzilla 2.15 | 5.8 | 9.5% | 2 |
| kurios.DOSexe .9b | 7.9 | 5.5% | 1 |
| sam.Samspin 1.0 | 8.3 | 5.2% | 0 |
| Grystrion.RandomTrackerNOREV 1.0 | 8.3 | 5.0% | 0 |
| donjezza.Muncho 1.0 | 9.6 | 4.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.8 | 98.1 | 32 / 35 | 6391 |
| 2 | 1 | 71.6 | 92.4 | 28 / 35 | 6087 |
| 3 | 1 | 71.0 | 94.6 | 25 / 35 | 5647 |
| 4 | 1 | 72.0 | 95.9 | 27 / 35 | 6313 |
| 5 | 1 | 70.3 | 90.8 | 23 / 35 | 5839 |
| 6 | 1 | 73.2 | 97.8 | 30 / 35 | 6875 |
| 7 | 1 | 72.4 | 98.4 | 33 / 35 | 5796 |
| 8 | 1 | 73.1 | 96.8 | 33 / 35 | 6473 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| DTF.Kludgy 1.2b | 85 | 82% |
| ejb.Polaris 1.0.1 | 63 | 97% |
| ne.Chimera 1.2 | 60 | 93% |
| vStar.RAFzilla 2.15 | 24 | 96% |
| tvv.micro.Antares 1.1.1 | 16 | 100% |
| kurios.DOSexe .9b | 2 | 100% |
| donjezza.Muncho 1.0 | 1 | 100% |
| sam.Samspin 1.0 | 1 | 100% |
| Grystrion.RandomTrackerNOREV 1.0 | 1 | 100% |

Hadur died in 49 of 280 rounds, at a mean tick of 854. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| DTF.Kludgy 1.2b | 26 | 53% | 89 |
| ne.Chimera 1.2 | 11 | 22% | 61 |
| vStar.RAFzilla 2.15 | 4 | 8% | 32 |
| tvv.micro.Antares 1.1.1 | 3 | 6% | 20 |
| ejb.Polaris 1.0.1 | 2 | 4% | 61 |
| Grystrion.RandomTrackerNOREV 1.0 | 2 | 4% | 7 |
| sam.Samspin 1.0 | 1 | 2% | 2 |
| kurios.DOSexe .9b | 0 | 0% | 5 |
| donjezza.Muncho 1.0 | 0 | 0% | 2 |

Posture (Hadur's M records, 265 rounds): 186425 melee ticks, 71968 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 88 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 88 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 59431 sent, 52902 reached their opponent, 9491 virtual hits (17.9% of those reached).

## Melee bench: F11

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 334 over 8 battles (41.8 per battle, most in one battle 48). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.1 | 83.1 | 119 / 280 | 2.53 | 17.1% | 33199 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.3 | 17.1% | 119 |
| rz.Aleph 0.34 | 1.8 | 16.3% | 80 |
| cx.mini.Nimrod 0.55 | 3.0 | 12.6% | 30 |
| djc.DynaBot 0.1.1 | 4.4 | 10.6% | 12 |
| rdt199.Warlord 0.73 | 5.0 | 9.8% | 17 |
| uji.YellohFellah 1.0 | 6.4 | 8.5% | 15 |
| br2.MobyDickBot 1.6 | 6.6 | 7.8% | 7 |
| KiraNL.Chupacabra 0.4 | 7.6 | 7.2% | 1 |
| jeremyreeder.Vincent 2011.12.09 | 9.0 | 5.4% | 0 |
| stelo.MirrorNano 1.3 | 10.0 | 4.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 65.2 | 81.3 | 16 / 35 | 3777 |
| 2 | 1 | 68.0 | 87.6 | 18 / 35 | 4488 |
| 3 | 1 | 67.1 | 84.8 | 14 / 35 | 4447 |
| 4 | 1 | 66.0 | 84.1 | 14 / 35 | 4118 |
| 5 | 1 | 65.9 | 81.3 | 16 / 35 | 4294 |
| 6 | 1 | 64.8 | 79.7 | 13 / 35 | 4051 |
| 7 | 2 | 65.1 | 80.0 | 13 / 35 | 3893 |
| 8 | 2 | 66.6 | 85.7 | 15 / 35 | 4131 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rz.Aleph 0.34 | 78 | 65% |
| djc.DynaBot 0.1.1 | 24 | 79% |
| cx.mini.Nimrod 0.55 | 21 | 67% |
| rdt199.Warlord 0.73 | 20 | 70% |
| uji.YellohFellah 1.0 | 17 | 76% |
| br2.MobyDickBot 1.6 | 10 | 70% |
| KiraNL.Chupacabra 0.4 | 2 | 50% |

Hadur died in 161 of 280 rounds, at a mean tick of 820. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rz.Aleph 0.34 | 65 | 40% | 109 |
| cx.mini.Nimrod 0.55 | 26 | 16% | 40 |
| rdt199.Warlord 0.73 | 24 | 15% | 40 |
| uji.YellohFellah 1.0 | 13 | 8% | 29 |
| djc.DynaBot 0.1.1 | 11 | 7% | 26 |
| br2.MobyDickBot 1.6 | 8 | 5% | 18 |
| KiraNL.Chupacabra 0.4 | 8 | 5% | 10 |
| stelo.MirrorNano 1.3 | 4 | 2% | 5 |
| jeremyreeder.Vincent 2011.12.09 | 2 | 1% | 3 |

Posture (Hadur's M records, 266 rounds): 198647 melee ticks, 60536 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 48 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 48 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 64791 sent, 58118 reached their opponent, 7674 virtual hits (13.2% of those reached).

## Melee bench: F12

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 278 over 8 battles (34.8 per battle, most in one battle 50). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.5 | 85.2 | 165 / 280 | 2.33 | 18.1% | 33350 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 18.1% | 165 |
| nat.PallasHawk 1.0 | 2.6 | 13.3% | 45 |
| bts.wiki.RipCurl 0.9b | 3.0 | 13.2% | 25 |
| darkcanuck.Leon 1.01 | 3.5 | 12.7% | 26 |
| brainfade.melee.Genghis 0.36 | 4.9 | 10.9% | 13 |
| jrm.Test0 1.0 | 6.0 | 7.9% | 1 |
| cs.sheldor.Talon 1.1 | 7.3 | 6.9% | 2 |
| jp.Perpy 16.0 | 8.5 | 6.1% | 2 |
| stuff.Vlad 0.1 | 8.9 | 5.6% | 0 |
| jaybot.bots.Oddball 4.0 | 9.4 | 5.3% | 2 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 66.5 | 81.0 | 17 / 35 | 4223 |
| 2 | 1 | 67.8 | 87.0 | 20 / 35 | 4261 |
| 3 | 1 | 68.0 | 88.9 | 23 / 35 | 4010 |
| 4 | 1 | 67.3 | 83.5 | 22 / 35 | 4048 |
| 5 | 1 | 68.9 | 88.6 | 22 / 35 | 4435 |
| 6 | 1 | 68.2 | 88.3 | 22 / 35 | 4152 |
| 7 | 1 | 67.6 | 84.1 | 21 / 35 | 4357 |
| 8 | 1 | 65.5 | 80.3 | 18 / 35 | 3864 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| nat.PallasHawk 1.0 | 58 | 83% |
| bts.wiki.RipCurl 0.9b | 51 | 94% |
| darkcanuck.Leon 1.01 | 42 | 93% |
| brainfade.melee.Genghis 0.36 | 20 | 90% |
| jaybot.bots.Oddball 4.0 | 5 | 100% |
| cs.sheldor.Talon 1.1 | 4 | 75% |
| jp.Perpy 16.0 | 3 | 67% |
| jrm.Test0 1.0 | 2 | 100% |

Hadur died in 115 of 280 rounds, at a mean tick of 598. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| bts.wiki.RipCurl 0.9b | 26 | 23% | 61 |
| nat.PallasHawk 1.0 | 23 | 20% | 66 |
| brainfade.melee.Genghis 0.36 | 22 | 19% | 35 |
| darkcanuck.Leon 1.01 | 15 | 13% | 68 |
| jrm.Test0 1.0 | 12 | 10% | 18 |
| jp.Perpy 16.0 | 8 | 7% | 12 |
| cs.sheldor.Talon 1.1 | 6 | 5% | 14 |
| jaybot.bots.Oddball 4.0 | 2 | 2% | 4 |
| stuff.Vlad 0.1 | 1 | 1% | 1 |

Posture (Hadur's M records, 267 rounds): 165984 melee ticks, 45690 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 50 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 50 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 1.

Targeting waves (267 rounds): 56691 sent, 49974 reached their opponent, 7988 virtual hits (16.0% of those reached).

## Melee bench: F13

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 278 over 8 battles (34.8 per battle, most in one battle 39). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.3 | 82.1 | 114 / 280 | 2.61 | 16.7% | 35885 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.4 | 16.7% | 114 |
| ags.Glacier 0.2.11 | 2.3 | 16.0% | 52 |
| mn.Combat 3.25.0 | 2.4 | 15.7% | 79 |
| shinh.Entangled 0.3 | 4.3 | 12.1% | 20 |
| gh.micro.Gruweltje 0.7 | 4.8 | 11.7% | 12 |
| apc.Colossus2 0.17 | 6.1 | 8.2% | 1 |
| stelo.Wang 1.0 | 7.0 | 6.5% | 2 |
| maribo.FollowFire 1 | 8.1 | 5.1% | 0 |
| ayk.WallHugger 1.0 | 8.8 | 4.8% | 0 |
| sample.Tracker 1.0 | 10.0 | 3.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 66.1 | 82.2 | 16 / 35 | 4116 |
| 2 | 2 | 64.7 | 77.8 | 13 / 35 | 4127 |
| 3 | 1 | 66.8 | 84.8 | 13 / 35 | 4485 |
| 4 | 1 | 67.0 | 82.5 | 16 / 35 | 4894 |
| 5 | 1 | 68.0 | 86.7 | 17 / 35 | 4639 |
| 6 | 1 | 66.3 | 81.6 | 15 / 35 | 4632 |
| 7 | 2 | 66.5 | 83.5 | 12 / 35 | 4668 |
| 8 | 2 | 64.7 | 77.5 | 12 / 35 | 4324 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| ags.Glacier 0.2.11 | 62 | 76% |
| mn.Combat 3.25.0 | 56 | 73% |
| shinh.Entangled 0.3 | 21 | 62% |
| gh.micro.Gruweltje 0.7 | 16 | 63% |
| stelo.Wang 1.0 | 3 | 67% |

Hadur died in 166 of 280 rounds, at a mean tick of 812. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| ags.Glacier 0.2.11 | 55 | 33% | 91 |
| mn.Combat 3.25.0 | 41 | 25% | 90 |
| shinh.Entangled 0.3 | 26 | 16% | 43 |
| gh.micro.Gruweltje 0.7 | 22 | 13% | 31 |
| stelo.Wang 1.0 | 8 | 5% | 9 |
| apc.Colossus2 0.17 | 7 | 4% | 7 |
| maribo.FollowFire 1 | 7 | 4% | 7 |

Posture (Hadur's M records, 267 rounds): 191484 melee ticks, 76532 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 72 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 72 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 54784 sent, 47780 reached their opponent, 7323 virtual hits (15.3% of those reached).

## Melee bench: F14

hadur117.Hadur 3.27bb against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 243 over 8 battles (30.4 per battle, most in one battle 33). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.7 | 97.4 | 260 / 280 | 1.21 | 24.8% | 51787 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 24.8% | 260 |
| simonton.micro.Sprout 1.1.3 | 2.0 | 17.0% | 15 |
| sanyi.mikrobi.Roberto 1.0 | 3.5 | 11.1% | 3 |
| Lo_Ian.Gandalf_V4 4.0 | 4.0 | 11.1% | 1 |
| co.edu.usb.rc.LidisTron 1.0 | 5.0 | 10.1% | 0 |
| dmh.robocode.robot.RedDwarf 0.4 | 6.0 | 9.1% | 0 |
| sheldor.micro.PointInLineRRAL 1.0 | 6.6 | 8.7% | 1 |
| pa.Improved 1.0 | 7.9 | 6.5% | 0 |
| sample.TrackFire 1.0 | 9.0 | 1.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.9 | 98.6 | 33 / 35 | 6367 |
| 2 | 1 | 73.9 | 100.0 | 35 / 35 | 6345 |
| 3 | 1 | 75.1 | 99.6 | 34 / 35 | 7266 |
| 4 | 1 | 72.4 | 92.5 | 29 / 35 | 6243 |
| 5 | 1 | 73.4 | 96.8 | 30 / 35 | 6376 |
| 6 | 1 | 72.6 | 95.0 | 33 / 35 | 6059 |
| 7 | 1 | 74.2 | 99.3 | 34 / 35 | 6662 |
| 8 | 1 | 73.8 | 97.5 | 32 / 35 | 6469 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| simonton.micro.Sprout 1.1.3 | 172 | 97% |
| sanyi.mikrobi.Roberto 1.0 | 37 | 97% |
| sheldor.micro.PointInLineRRAL 1.0 | 26 | 100% |
| Lo_Ian.Gandalf_V4 4.0 | 17 | 100% |
| co.edu.usb.rc.LidisTron 1.0 | 7 | 100% |
| dmh.robocode.robot.RedDwarf 0.4 | 5 | 100% |
| pa.Improved 1.0 | 3 | 100% |

Hadur died in 20 of 280 rounds, at a mean tick of 634. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| simonton.micro.Sprout 1.1.3 | 12 | 60% | 146 |
| co.edu.usb.rc.LidisTron 1.0 | 3 | 15% | 12 |
| sanyi.mikrobi.Roberto 1.0 | 2 | 10% | 51 |
| Lo_Ian.Gandalf_V4 4.0 | 1 | 5% | 23 |
| dmh.robocode.robot.RedDwarf 0.4 | 1 | 5% | 9 |
| sample.TrackFire 1.0 | 1 | 5% | 1 |
| sheldor.micro.PointInLineRRAL 1.0 | 0 | 0% | 31 |
| pa.Improved 1.0 | 0 | 0% | 3 |

Posture (Hadur's M records, 265 rounds): 163871 melee ticks, 73487 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 32 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 32 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 47789 sent, 42190 reached their opponent, 10344 virtual hits (24.5% of those reached).

## Melee bench: F15

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 331 over 8 battles (41.4 per battle, most in one battle 46). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.6 | 87.3 | 175 / 280 | 2.14 | 19.5% | 43437 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 19.5% | 175 |
| kawigi.micro.Shiz 1.1 | 2.5 | 13.5% | 23 |
| mld.DustBunny 3.8 | 3.1 | 12.7% | 11 |
| emp.Yngwie 1.11 | 3.4 | 12.6% | 47 |
| cb.nano.Insomnia 1.0 | 5.1 | 10.5% | 8 |
| kawigi.robot.Girl 1.2 | 6.0 | 9.0% | 15 |
| Grystrion.TrackerWO 1.0 | 7.4 | 6.6% | 0 |
| lambdaxy.TBot 0.1 | 7.5 | 6.7% | 0 |
| divineomega.TrialBot 0.003 | 9.1 | 4.9% | 1 |
| com.cgarias.rc.AdvancedTrackerII 1.0 | 9.9 | 4.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.9 | 84.8 | 21 / 35 | 5310 |
| 2 | 1 | 68.4 | 86.7 | 19 / 35 | 4942 |
| 3 | 1 | 70.4 | 90.5 | 23 / 35 | 5694 |
| 4 | 1 | 67.9 | 83.5 | 19 / 35 | 4812 |
| 5 | 1 | 70.1 | 86.7 | 23 / 35 | 5705 |
| 6 | 1 | 70.1 | 87.9 | 23 / 35 | 5445 |
| 7 | 1 | 71.1 | 90.5 | 24 / 35 | 5896 |
| 8 | 1 | 69.9 | 88.3 | 23 / 35 | 5633 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| emp.Yngwie 1.11 | 63 | 83% |
| kawigi.micro.Shiz 1.1 | 47 | 83% |
| mld.DustBunny 3.8 | 43 | 88% |
| kawigi.robot.Girl 1.2 | 25 | 88% |
| cb.nano.Insomnia 1.0 | 20 | 95% |
| divineomega.TrialBot 0.003 | 3 | 100% |
| Grystrion.TrackerWO 1.0 | 2 | 100% |

Hadur died in 105 of 280 rounds, at a mean tick of 823. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| emp.Yngwie 1.11 | 28 | 27% | 102 |
| kawigi.micro.Shiz 1.1 | 20 | 19% | 54 |
| cb.nano.Insomnia 1.0 | 19 | 18% | 27 |
| mld.DustBunny 3.8 | 16 | 15% | 52 |
| kawigi.robot.Girl 1.2 | 12 | 11% | 18 |
| divineomega.TrialBot 0.003 | 5 | 5% | 13 |
| Grystrion.TrackerWO 1.0 | 4 | 4% | 7 |
| lambdaxy.TBot 0.1 | 1 | 1% | 7 |

Posture (Hadur's M records, 267 rounds): 207874 melee ticks, 72217 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 49 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 49 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 67177 sent, 60686 reached their opponent, 9459 virtual hits (15.6% of those reached).

## Melee bench: F16

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 319 over 8 battles (39.9 per battle, most in one battle 51). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.3 | 94.4 | 218 / 280 | 1.50 | 21.6% | 48758 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 21.6% | 218 |
| gh.Griezel 0.5.2 | 2.1 | 15.4% | 35 |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 2.9 | 14.0% | 7 |
| techdude.forest.FlamingForest 1.1 | 4.3 | 10.3% | 17 |
| bvh.fnr.Fenrir 0.36l | 4.9 | 9.0% | 0 |
| tvv.nano.Polaris 1.2 | 5.9 | 8.4% | 2 |
| stelo.IntrinsicVolatility 1.4 | 7.3 | 7.3% | 1 |
| repositorio.NanoStep 1.0 | 8.8 | 5.0% | 0 |
| divineomega.DivineBot 1.9.4.5 | 9.0 | 4.4% | 0 |
| asd.Cthulhu 1.3 | 9.0 | 4.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.9 | 95.2 | 27 / 35 | 6325 |
| 2 | 1 | 71.5 | 92.7 | 24 / 35 | 5772 |
| 3 | 1 | 71.8 | 91.7 | 26 / 35 | 5934 |
| 4 | 1 | 71.7 | 94.6 | 27 / 35 | 5772 |
| 5 | 1 | 72.4 | 95.6 | 29 / 35 | 5837 |
| 6 | 1 | 72.4 | 93.7 | 26 / 35 | 6443 |
| 7 | 1 | 73.0 | 94.9 | 28 / 35 | 6368 |
| 8 | 1 | 72.9 | 96.8 | 31 / 35 | 6307 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| gh.Griezel 0.5.2 | 126 | 87% |
| techdude.forest.FlamingForest 1.1 | 55 | 89% |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 39 | 95% |
| bvh.fnr.Fenrir 0.36l | 9 | 100% |
| tvv.nano.Polaris 1.2 | 6 | 100% |
| stelo.IntrinsicVolatility 1.4 | 4 | 75% |
| divineomega.DivineBot 1.9.4.5 | 3 | 100% |
| repositorio.NanoStep 1.0 | 1 | 100% |

Hadur died in 62 of 280 rounds, at a mean tick of 1019. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| gh.Griezel 0.5.2 | 25 | 40% | 126 |
| techdude.forest.FlamingForest 1.1 | 10 | 16% | 60 |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 9 | 15% | 38 |
| stelo.IntrinsicVolatility 1.4 | 7 | 11% | 16 |
| bvh.fnr.Fenrir 0.36l | 5 | 8% | 14 |
| asd.Cthulhu 1.3 | 3 | 5% | 4 |
| divineomega.DivineBot 1.9.4.5 | 1 | 2% | 10 |
| tvv.nano.Polaris 1.2 | 1 | 2% | 8 |
| repositorio.NanoStep 1.0 | 1 | 2% | 4 |

Posture (Hadur's M records, 264 rounds): 224480 melee ticks, 114785 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 39 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 39 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 71606 sent, 65303 reached their opponent, 10371 virtual hits (15.9% of those reached).

## Melee bench: F17

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 307 over 8 battles (38.4 per battle, most in one battle 43). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.9 | 88.8 | 186 / 280 | 2.00 | 20.4% | 49026 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 20.4% | 186 |
| et.Predator 1.8 | 2.4 | 13.4% | 24 |
| oog.melee.Mercutio 1.0 | 3.0 | 12.9% | 27 |
| cx.BlestPain 1.41 | 3.9 | 12.0% | 30 |
| ahf.NanoAndrew .4 | 5.1 | 10.4% | 5 |
| maribo.melee.BMV 0.1 | 6.0 | 9.1% | 2 |
| nic.Nicator 2.4 | 6.6 | 8.8% | 6 |
| edu.otg.spr.TheTeacher 1.2 | 8.1 | 5.6% | 0 |
| tex.Longbot 0.4 | 8.9 | 5.1% | 0 |
| goblin.Bender 2.4 | 10.0 | 2.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.8 | 89.8 | 23 / 35 | 6115 |
| 2 | 1 | 70.8 | 87.9 | 23 / 35 | 6058 |
| 3 | 1 | 70.9 | 88.3 | 21 / 35 | 6372 |
| 4 | 1 | 70.8 | 88.6 | 25 / 35 | 5927 |
| 5 | 1 | 69.6 | 85.1 | 21 / 35 | 5833 |
| 6 | 1 | 69.7 | 84.1 | 20 / 35 | 5956 |
| 7 | 1 | 72.5 | 95.2 | 26 / 35 | 6442 |
| 8 | 1 | 71.9 | 91.7 | 27 / 35 | 6323 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| oog.melee.Mercutio 1.0 | 85 | 89% |
| et.Predator 1.8 | 64 | 83% |
| cx.BlestPain 1.41 | 43 | 79% |
| ahf.NanoAndrew .4 | 15 | 100% |
| edu.otg.spr.TheTeacher 1.2 | 3 | 100% |
| maribo.melee.BMV 0.1 | 3 | 100% |
| nic.Nicator 2.4 | 2 | 50% |
| tex.Longbot 0.4 | 1 | 100% |

Hadur died in 96 of 280 rounds, at a mean tick of 903. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| cx.BlestPain 1.41 | 29 | 30% | 73 |
| et.Predator 1.8 | 23 | 24% | 72 |
| oog.melee.Mercutio 1.0 | 17 | 18% | 75 |
| ahf.NanoAndrew .4 | 13 | 14% | 26 |
| nic.Nicator 2.4 | 5 | 5% | 10 |
| maribo.melee.BMV 0.1 | 4 | 4% | 10 |
| tex.Longbot 0.4 | 4 | 4% | 6 |
| edu.otg.spr.TheTeacher 1.2 | 1 | 1% | 6 |
| goblin.Bender 2.4 | 0 | 0% | 2 |

Posture (Hadur's M records, 264 rounds): 207918 melee ticks, 114150 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 58 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 58 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 67563 sent, 60985 reached their opponent, 11974 virtual hits (19.6% of those reached).

## Melee bench: F18

hadur117.Hadur 3.27bb against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 373 over 8 battles (46.6 per battle, most in one battle 57). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.8 | 93.2 | 212 / 280 | 1.55 | 22.8% | 40575 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 22.8% | 212 |
| uji.DBH 1.1 | 2.5 | 13.2% | 10 |
| agd.Mooserwirt2 2.7 | 2.8 | 13.3% | 26 |
| sigterm.Sigterm 1.0 | 5.1 | 10.3% | 12 |
| spinnercat.Robovirus 2.718 | 5.3 | 9.9% | 7 |
| ratosh.Nobo 0.21 | 5.4 | 9.9% | 4 |
| kawigi.mini.Fhqwhgads 1.1 | 6.0 | 8.9% | 4 |
| stelo.WangRobot 1.0 | 8.5 | 6.0% | 3 |
| WarfaJibril.Jibril_Warfa_Andromeda 1.11 | 8.5 | 5.7% | 2 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.9 | 94.3 | 30 / 35 | 4838 |
| 2 | 1 | 70.7 | 93.2 | 27 / 35 | 4826 |
| 3 | 1 | 70.6 | 92.9 | 24 / 35 | 5292 |
| 4 | 1 | 70.4 | 91.4 | 24 / 35 | 5006 |
| 5 | 1 | 71.4 | 94.6 | 27 / 35 | 5332 |
| 6 | 1 | 70.1 | 90.4 | 24 / 35 | 5140 |
| 7 | 1 | 71.2 | 93.6 | 28 / 35 | 5090 |
| 8 | 1 | 71.3 | 95.0 | 28 / 35 | 5051 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| uji.DBH 1.1 | 85 | 92% |
| agd.Mooserwirt2 2.7 | 59 | 90% |
| sigterm.Sigterm 1.0 | 33 | 91% |
| spinnercat.Robovirus 2.718 | 16 | 88% |
| ratosh.Nobo 0.21 | 15 | 93% |
| stelo.WangRobot 1.0 | 13 | 85% |
| kawigi.mini.Fhqwhgads 1.1 | 9 | 89% |
| WarfaJibril.Jibril_Warfa_Andromeda 1.11 | 5 | 80% |

Hadur died in 69 of 280 rounds, at a mean tick of 825. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| agd.Mooserwirt2 2.7 | 15 | 22% | 66 |
| uji.DBH 1.1 | 14 | 20% | 58 |
| sigterm.Sigterm 1.0 | 12 | 17% | 43 |
| ratosh.Nobo 0.21 | 8 | 12% | 31 |
| spinnercat.Robovirus 2.718 | 8 | 12% | 28 |
| kawigi.mini.Fhqwhgads 1.1 | 5 | 7% | 20 |
| WarfaJibril.Jibril_Warfa_Andromeda 1.11 | 5 | 7% | 10 |
| stelo.WangRobot 1.0 | 2 | 3% | 16 |

Posture (Hadur's M records, 265 rounds): 173630 melee ticks, 72768 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 71 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 71 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 52378 sent, 46594 reached their opponent, 9954 virtual hits (21.4% of those reached).

## Melee bench: F19

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 310 over 8 battles (38.8 per battle, most in one battle 48). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.9 | 98.6 | 265 / 280 | 1.13 | 22.9% | 51817 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 22.9% | 265 |
| davidalves.net.DuelistMiniMelee 1.2 | 2.0 | 14.5% | 7 |
| krillr.mini.JointStrike 2.0.0 | 3.4 | 11.7% | 3 |
| mld.Infinity 2.2 | 3.8 | 11.6% | 3 |
| erdnis.Rover 0.3 | 5.3 | 10.1% | 1 |
| patson.PatsonTestBot 1.0 | 5.9 | 8.4% | 1 |
| mbh.Mbh 0.1 | 7.3 | 7.2% | 0 |
| pac.ABC 2.1 | 7.6 | 6.9% | 0 |
| pbg.R2D2 1.0 | 8.9 | 5.6% | 0 |
| pedersen.Moron 2.0 | 10.0 | 1.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.0 | 99.4 | 34 / 35 | 6622 |
| 2 | 1 | 73.9 | 99.4 | 33 / 35 | 6242 |
| 3 | 1 | 73.0 | 95.9 | 32 / 35 | 6132 |
| 4 | 1 | 73.6 | 97.5 | 32 / 35 | 6448 |
| 5 | 1 | 73.7 | 98.7 | 33 / 35 | 6440 |
| 6 | 1 | 74.4 | 99.4 | 34 / 35 | 6800 |
| 7 | 1 | 73.7 | 99.0 | 33 / 35 | 6308 |
| 8 | 1 | 74.5 | 99.4 | 34 / 35 | 6825 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| davidalves.net.DuelistMiniMelee 1.2 | 144 | 99% |
| krillr.mini.JointStrike 2.0.0 | 45 | 98% |
| mld.Infinity 2.2 | 33 | 100% |
| erdnis.Rover 0.3 | 22 | 95% |
| patson.PatsonTestBot 1.0 | 11 | 91% |
| pac.ABC 2.1 | 8 | 100% |
| mbh.Mbh 0.1 | 4 | 100% |
| pbg.R2D2 1.0 | 2 | 100% |

Hadur died in 17 of 280 rounds, at a mean tick of 786. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| krillr.mini.JointStrike 2.0.0 | 6 | 35% | 50 |
| davidalves.net.DuelistMiniMelee 1.2 | 5 | 29% | 76 |
| patson.PatsonTestBot 1.0 | 3 | 18% | 27 |
| erdnis.Rover 0.3 | 2 | 12% | 36 |
| pac.ABC 2.1 | 1 | 6% | 20 |
| mld.Infinity 2.2 | 0 | 0% | 33 |
| pbg.R2D2 1.0 | 0 | 0% | 16 |
| mbh.Mbh 0.1 | 0 | 0% | 12 |

Posture (Hadur's M records, 264 rounds): 164596 melee ticks, 55639 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 40 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 40 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 1.

Targeting waves (264 rounds): 54768 sent, 48340 reached their opponent, 10682 virtual hits (22.1% of those reached).

## Melee bench: F20

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 265 over 8 battles (33.1 per battle, most in one battle 42). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.9 | 94.6 | 214 / 280 | 1.48 | 22.2% | 53803 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 22.2% | 214 |
| trm.Wrekt 1.1.6.f | 2.0 | 15.2% | 29 |
| fwb.Nine 1.0.1 | 3.1 | 11.3% | 16 |
| nz.jdc.nano.GridFu 1.0 | 4.3 | 10.3% | 1 |
| catcat20.Rabbit 0.001 | 4.6 | 10.5% | 18 |
| m3thos.mini.Eva01 0.5.5 | 6.1 | 8.5% | 3 |
| bayen.nut.Squirrel 1.615 | 7.4 | 6.6% | 0 |
| ntc.ControlledChaos 1.1.4 | 8.1 | 5.8% | 0 |
| djdjdj.NanoSkunk10 1.0 | 8.4 | 5.7% | 0 |
| sample.MyFirstJuniorRobot 1.0 | 10.0 | 3.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.6 | 94.9 | 26 / 35 | 6623 |
| 2 | 1 | 72.7 | 94.9 | 28 / 35 | 6578 |
| 3 | 1 | 73.2 | 94.3 | 25 / 35 | 7078 |
| 4 | 1 | 73.4 | 93.3 | 29 / 35 | 7194 |
| 5 | 1 | 73.0 | 95.6 | 27 / 35 | 6568 |
| 6 | 1 | 72.5 | 95.2 | 27 / 35 | 6511 |
| 7 | 1 | 72.7 | 94.9 | 26 / 35 | 6507 |
| 8 | 1 | 72.7 | 94.0 | 26 / 35 | 6744 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| trm.Wrekt 1.1.6.f | 117 | 87% |
| catcat20.Rabbit 0.001 | 49 | 84% |
| fwb.Nine 1.0.1 | 49 | 92% |
| nz.jdc.nano.GridFu 1.0 | 13 | 100% |
| m3thos.mini.Eva01 0.5.5 | 9 | 78% |
| bayen.nut.Squirrel 1.615 | 3 | 100% |
| sample.MyFirstJuniorRobot 1.0 | 2 | 100% |
| djdjdj.NanoSkunk10 1.0 | 1 | 100% |

Hadur died in 67 of 280 rounds, at a mean tick of 1085. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| trm.Wrekt 1.1.6.f | 30 | 45% | 119 |
| fwb.Nine 1.0.1 | 17 | 25% | 40 |
| catcat20.Rabbit 0.001 | 13 | 19% | 65 |
| nz.jdc.nano.GridFu 1.0 | 3 | 4% | 22 |
| m3thos.mini.Eva01 0.5.5 | 3 | 4% | 16 |
| bayen.nut.Squirrel 1.615 | 0 | 0% | 12 |
| djdjdj.NanoSkunk10 1.0 | 0 | 0% | 2 |
| ntc.ControlledChaos 1.1.4 | 0 | 0% | 2 |
| sample.MyFirstJuniorRobot 1.0 | 0 | 0% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 264 rounds): 213983 melee ticks, 91461 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 119 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 119 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 65317 sent, 58961 reached their opponent, 12383 virtual hits (21.0% of those reached).

## Melee bench: F21

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 219 over 8 battles (27.4 per battle, most in one battle 30). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.9 | 95.2 | 229 / 280 | 1.43 | 22.1% | 51001 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 22.1% | 229 |
| eem.EvBot v4.6.16 | 2.0 | 15.5% | 35 |
| dummy.mini.Scimitar 1.01 | 3.0 | 13.9% | 7 |
| cf.RiO.RiOx 4.2.1 | 4.0 | 11.5% | 3 |
| eld.Hmm 1.0 | 5.3 | 8.3% | 6 |
| oa.weak.BotherBot 0.1 | 5.8 | 7.4% | 0 |
| fire219.CatBot 1.0 | 7.6 | 6.1% | 0 |
| PSW.Relentless 0.1 | 8.4 | 5.5% | 0 |
| el.JumpShoot 0.2 | 8.8 | 5.5% | 0 |
| arthord.MannyPacquiao Beta | 9.3 | 4.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.1 | 94.6 | 30 / 35 | 6423 |
| 2 | 1 | 72.1 | 94.6 | 26 / 35 | 5974 |
| 3 | 1 | 73.2 | 96.2 | 31 / 35 | 6394 |
| 4 | 1 | 72.9 | 96.2 | 28 / 35 | 6411 |
| 5 | 1 | 73.6 | 96.5 | 29 / 35 | 6640 |
| 6 | 1 | 72.9 | 94.9 | 26 / 35 | 6484 |
| 7 | 1 | 73.0 | 97.8 | 30 / 35 | 6187 |
| 8 | 1 | 72.1 | 90.8 | 29 / 35 | 6488 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.EvBot v4.6.16 | 170 | 92% |
| dummy.mini.Scimitar 1.01 | 40 | 90% |
| cf.RiO.RiOx 4.2.1 | 28 | 96% |
| eld.Hmm 1.0 | 8 | 88% |
| oa.weak.BotherBot 0.1 | 2 | 100% |

Hadur died in 51 of 280 rounds, at a mean tick of 1055. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.EvBot v4.6.16 | 23 | 45% | 127 |
| dummy.mini.Scimitar 1.01 | 13 | 25% | 69 |
| cf.RiO.RiOx 4.2.1 | 5 | 10% | 38 |
| eld.Hmm 1.0 | 4 | 8% | 30 |
| PSW.Relentless 0.1 | 4 | 8% | 5 |
| arthord.MannyPacquiao Beta | 1 | 2% | 2 |
| el.JumpShoot 0.2 | 1 | 2% | 1 |
| oa.weak.BotherBot 0.1 | 0 | 0% | 4 |
| fire219.CatBot 1.0 | 0 | 0% | 2 |

Posture (Hadur's M records, 265 rounds): 223853 melee ticks, 124222 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 56 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 56 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 64413 sent, 58191 reached their opponent, 9599 virtual hits (16.5% of those reached).

## Melee bench: F22

hadur117.Hadur 3.27bb against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 296 over 8 battles (37.0 per battle, most in one battle 48). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.7 | 90.2 | 168 / 280 | 1.78 | 21.1% | 36661 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 21.1% | 168 |
| pe.SandboxDT 2.71m | 2.1 | 17.1% | 61 |
| kvk.HebusLeTroll 0.35 | 2.9 | 15.3% | 30 |
| jlm.javaDisturbance 0.59 | 4.0 | 13.1% | 10 |
| bigpete.Stewie 1.0 | 5.0 | 11.2% | 10 |
| yk.JahRoslav 1.1 | 6.6 | 6.4% | 2 |
| tad.Dalek98 0.98 | 7.1 | 5.8% | 0 |
| gg.Squaraus 0.6 | 7.3 | 5.8% | 0 |
| pbg.NinjaX 1.2 | 9.0 | 4.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.6 | 93.6 | 25 / 35 | 5091 |
| 2 | 1 | 69.2 | 88.2 | 20 / 35 | 4392 |
| 3 | 1 | 69.4 | 90.4 | 20 / 35 | 4292 |
| 4 | 1 | 68.5 | 88.2 | 17 / 35 | 4374 |
| 5 | 1 | 69.0 | 88.9 | 19 / 35 | 4609 |
| 6 | 1 | 71.1 | 94.6 | 24 / 35 | 4744 |
| 7 | 1 | 69.1 | 88.6 | 18 / 35 | 4601 |
| 8 | 1 | 69.8 | 89.3 | 25 / 35 | 4558 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| pe.SandboxDT 2.71m | 87 | 67% |
| kvk.HebusLeTroll 0.35 | 62 | 76% |
| jlm.javaDisturbance 0.59 | 56 | 91% |
| bigpete.Stewie 1.0 | 12 | 83% |
| yk.JahRoslav 1.1 | 3 | 33% |
| tad.Dalek98 0.98 | 1 | 100% |

Hadur died in 112 of 280 rounds, at a mean tick of 972. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pe.SandboxDT 2.71m | 50 | 45% | 122 |
| kvk.HebusLeTroll 0.35 | 33 | 29% | 68 |
| jlm.javaDisturbance 0.59 | 16 | 14% | 59 |
| bigpete.Stewie 1.0 | 7 | 6% | 17 |
| yk.JahRoslav 1.1 | 2 | 2% | 7 |
| tad.Dalek98 0.98 | 2 | 2% | 3 |
| pbg.NinjaX 1.2 | 1 | 1% | 2 |
| gg.Squaraus 0.6 | 1 | 1% | 2 |

Posture (Hadur's M records, 265 rounds): 204382 melee ticks, 77643 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 32 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 32 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 59190 sent, 53631 reached their opponent, 7015 virtual hits (13.1% of those reached).

## Melee bench: F23

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 241 over 8 battles (30.1 per battle, most in one battle 39). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.4 | 96.9 | 243 / 280 | 1.28 | 22.9% | 54132 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 22.9% | 243 |
| pe.SandboxLump 1.52 | 2.0 | 16.5% | 28 |
| cre.Karolos 0.32 | 3.0 | 13.8% | 4 |
| stelo.AreaTargetingBot 1.1 | 4.6 | 9.9% | 1 |
| stelo.RamTrackSurfer 1.2 | 4.8 | 9.3% | 4 |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 5.6 | 8.7% | 0 |
| cw.megas.Blade 0.8 | 7.1 | 7.8% | 0 |
| sample.Walls 1.0 | 7.9 | 7.0% | 0 |
| cli.WasteOfAmmo 1.0 | 9.3 | 2.5% | 0 |
| rrh.Iwillfindyou 2.0 | 9.8 | 1.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.1 | 96.8 | 30 / 35 | 6697 |
| 2 | 1 | 74.1 | 97.1 | 32 / 35 | 6538 |
| 3 | 1 | 74.8 | 98.4 | 32 / 35 | 7137 |
| 4 | 1 | 73.7 | 93.3 | 28 / 35 | 6832 |
| 5 | 1 | 74.7 | 97.8 | 30 / 35 | 6749 |
| 6 | 1 | 74.2 | 95.9 | 28 / 35 | 6617 |
| 7 | 1 | 74.3 | 96.5 | 30 / 35 | 6816 |
| 8 | 1 | 74.9 | 99.4 | 33 / 35 | 6746 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| pe.SandboxLump 1.52 | 150 | 88% |
| cre.Karolos 0.32 | 74 | 100% |
| stelo.RamTrackSurfer 1.2 | 13 | 85% |
| stelo.AreaTargetingBot 1.1 | 13 | 100% |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 8 | 100% |
| sample.Walls 1.0 | 3 | 100% |
| cw.megas.Blade 0.8 | 1 | 100% |

Hadur died in 37 of 280 rounds, at a mean tick of 851. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pe.SandboxLump 1.52 | 22 | 59% | 144 |
| cre.Karolos 0.32 | 8 | 22% | 68 |
| stelo.RamTrackSurfer 1.2 | 5 | 14% | 22 |
| stelo.AreaTargetingBot 1.1 | 1 | 3% | 18 |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 1 | 3% | 8 |
| cw.megas.Blade 0.8 | 0 | 0% | 7 |
| sample.Walls 1.0 | 0 | 0% | 6 |

Posture (Hadur's M records, 264 rounds): 162788 melee ticks, 67355 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 55 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 55 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 49375 sent, 42890 reached their opponent, 11939 virtual hits (27.8% of those reached).

## Melee bench: F24

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 260 over 8 battles (32.5 per battle, most in one battle 43). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.9 | 83.7 | 129 / 280 | 2.46 | 17.5% | 34844 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 17.5% | 129 |
| rz.GlowBlowMelee 1.4 | 2.9 | 13.3% | 33 |
| davidalves.Phoenix 0.54 | 3.3 | 13.0% | 47 |
| florent.XSeries.X2 0.12 | 3.4 | 13.0% | 40 |
| pedersen.Ugluk 1.1.1 | 4.5 | 11.6% | 21 |
| oog.melee.Corsair 1.0 | 6.0 | 9.9% | 10 |
| stelo.SoJNanoMelee 1.1 | 7.1 | 6.5% | 0 |
| lunchie.Lunchbox 0.93 | 8.3 | 5.6% | 0 |
| as.FrankTheTank 1.3 | 9.3 | 4.8% | 0 |
| evd.X1 0.01 | 9.4 | 4.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 66.0 | 82.9 | 14 / 35 | 4263 |
| 2 | 1 | 66.1 | 81.6 | 15 / 35 | 4280 |
| 3 | 1 | 65.1 | 79.7 | 14 / 35 | 3963 |
| 4 | 1 | 66.1 | 80.0 | 16 / 35 | 4442 |
| 5 | 1 | 67.2 | 84.8 | 16 / 35 | 4340 |
| 6 | 1 | 67.3 | 85.1 | 16 / 35 | 4455 |
| 7 | 1 | 68.8 | 87.0 | 20 / 35 | 4697 |
| 8 | 1 | 68.5 | 88.9 | 18 / 35 | 4404 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rz.GlowBlowMelee 1.4 | 44 | 80% |
| davidalves.Phoenix 0.54 | 43 | 70% |
| florent.XSeries.X2 0.12 | 35 | 74% |
| pedersen.Ugluk 1.1.1 | 26 | 69% |
| oog.melee.Corsair 1.0 | 15 | 73% |
| stelo.SoJNanoMelee 1.1 | 7 | 100% |
| as.FrankTheTank 1.3 | 1 | 100% |
| lunchie.Lunchbox 0.93 | 1 | 100% |

Hadur died in 151 of 280 rounds, at a mean tick of 742. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| florent.XSeries.X2 0.12 | 36 | 24% | 62 |
| rz.GlowBlowMelee 1.4 | 34 | 23% | 71 |
| pedersen.Ugluk 1.1.1 | 29 | 19% | 37 |
| davidalves.Phoenix 0.54 | 28 | 19% | 60 |
| oog.melee.Corsair 1.0 | 11 | 7% | 30 |
| stelo.SoJNanoMelee 1.1 | 4 | 3% | 7 |
| evd.X1 0.01 | 4 | 3% | 5 |
| as.FrankTheTank 1.3 | 3 | 2% | 3 |
| lunchie.Lunchbox 0.93 | 2 | 1% | 5 |

Posture (Hadur's M records, 267 rounds): 179997 melee ticks, 61974 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 81 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 81 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 59284 sent, 52304 reached their opponent, 8887 virtual hits (17.0% of those reached).

## Melee bench: F25

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 319 over 8 battles (39.9 per battle, most in one battle 62). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.0 | 88.2 | 191 / 280 | 2.06 | 19.2% | 35379 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 19.2% | 191 |
| voidious.micro.BlitzBat 1.05 | 2.6 | 13.2% | 16 |
| voidious.mini.BrokenSword 2.0.3 | 2.6 | 13.3% | 22 |
| jdw.Hurricane 1.4 | 3.8 | 11.6% | 22 |
| gre.svman4.Morfeas 1.4.1 | 5.1 | 9.8% | 11 |
| ds.Oo 2.2 | 6.1 | 8.5% | 9 |
| adt.Ar2 1.1 | 7.5 | 6.8% | 1 |
| awesomeness.Elite 1.0 | 7.6 | 6.9% | 4 |
| gjr.Cephalosporin 0.1 | 8.8 | 5.8% | 4 |
| amk.ChumbaMini 0.2 | 9.9 | 4.7% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.9 | 87.3 | 24 / 35 | 4488 |
| 2 | 1 | 70.0 | 90.8 | 25 / 35 | 4513 |
| 3 | 1 | 67.6 | 85.4 | 21 / 35 | 4272 |
| 4 | 1 | 66.9 | 81.3 | 22 / 35 | 4238 |
| 5 | 1 | 69.5 | 89.5 | 25 / 35 | 4591 |
| 6 | 1 | 70.3 | 90.8 | 25 / 35 | 4632 |
| 7 | 1 | 70.5 | 94.3 | 26 / 35 | 4505 |
| 8 | 1 | 68.1 | 86.0 | 23 / 35 | 4140 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| voidious.mini.BrokenSword 2.0.3 | 76 | 93% |
| voidious.micro.BlitzBat 1.05 | 56 | 89% |
| jdw.Hurricane 1.4 | 35 | 89% |
| gre.svman4.Morfeas 1.4.1 | 15 | 80% |
| ds.Oo 2.2 | 10 | 90% |
| awesomeness.Elite 1.0 | 7 | 71% |
| gjr.Cephalosporin 0.1 | 6 | 83% |
| adt.Ar2 1.1 | 4 | 100% |
| amk.ChumbaMini 0.2 | 3 | 100% |

Hadur died in 90 of 280 rounds, at a mean tick of 618. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| jdw.Hurricane 1.4 | 22 | 24% | 50 |
| voidious.micro.BlitzBat 1.05 | 16 | 18% | 55 |
| voidious.mini.BrokenSword 2.0.3 | 14 | 16% | 79 |
| awesomeness.Elite 1.0 | 9 | 10% | 17 |
| ds.Oo 2.2 | 7 | 8% | 24 |
| adt.Ar2 1.1 | 7 | 8% | 10 |
| gre.svman4.Morfeas 1.4.1 | 6 | 7% | 22 |
| amk.ChumbaMini 0.2 | 5 | 6% | 8 |
| gjr.Cephalosporin 0.1 | 3 | 3% | 14 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 266 rounds): 163993 melee ticks, 38961 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 33 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 33 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 57738 sent, 51403 reached their opponent, 8187 virtual hits (15.9% of those reached).

## Melee bench: F26

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 373 over 8 battles (46.6 per battle, most in one battle 54). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.0 | 93.9 | 206 / 280 | 1.55 | 21.8% | 55389 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 21.8% | 206 |
| ak.Fermat 2.0 | 2.0 | 15.3% | 38 |
| lrem.Spectre 0.4.4 | 3.3 | 12.3% | 11 |
| shu.nitro.LENIN .T34 | 3.9 | 12.0% | 15 |
| js.PinBall 1.6 | 5.0 | 10.5% | 4 |
| jaybot.adv.bots.JayBot 2.0 | 6.0 | 9.5% | 4 |
| gh.mini.GrubbmOne 1.0 | 7.0 | 7.7% | 0 |
| fullsail.LaxativeTeaTwo 1.0 | 7.9 | 6.0% | 2 |
| sample.SpinBot 1.0 | 9.0 | 3.7% | 0 |
| logiblocs.SittingDroid 1.0 | 10.0 | 1.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.6 | 93.3 | 24 / 35 | 6796 |
| 2 | 1 | 72.3 | 89.8 | 26 / 35 | 6856 |
| 3 | 1 | 72.3 | 92.1 | 26 / 35 | 6718 |
| 4 | 1 | 74.3 | 98.1 | 29 / 35 | 7165 |
| 5 | 1 | 73.8 | 94.6 | 27 / 35 | 7328 |
| 6 | 1 | 73.1 | 95.9 | 26 / 35 | 6653 |
| 7 | 1 | 73.3 | 94.0 | 25 / 35 | 7216 |
| 8 | 1 | 72.2 | 93.7 | 23 / 35 | 6657 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| ak.Fermat 2.0 | 96 | 84% |
| shu.nitro.LENIN .T34 | 53 | 87% |
| lrem.Spectre 0.4.4 | 50 | 96% |
| js.PinBall 1.6 | 19 | 89% |
| jaybot.adv.bots.JayBot 2.0 | 13 | 77% |
| fullsail.LaxativeTeaTwo 1.0 | 3 | 100% |
| gh.mini.GrubbmOne 1.0 | 1 | 100% |

Hadur died in 74 of 280 rounds, at a mean tick of 980. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| ak.Fermat 2.0 | 36 | 49% | 112 |
| shu.nitro.LENIN .T34 | 12 | 16% | 67 |
| lrem.Spectre 0.4.4 | 7 | 9% | 46 |
| js.PinBall 1.6 | 7 | 9% | 24 |
| jaybot.adv.bots.JayBot 2.0 | 6 | 8% | 15 |
| gh.mini.GrubbmOne 1.0 | 5 | 7% | 9 |
| fullsail.LaxativeTeaTwo 1.0 | 1 | 1% | 7 |

Posture (Hadur's M records, 265 rounds): 206911 melee ticks, 74002 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 30 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 30 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 1.

Targeting waves (265 rounds): 64354 sent, 57790 reached their opponent, 13140 virtual hits (22.7% of those reached).

## Melee bench: F27

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 292 over 8 battles (36.5 per battle, most in one battle 44). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.5 | 92.8 | 231 / 280 | 1.65 | 21.4% | 47059 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 21.4% | 231 |
| mk.Alpha 0.2.1 | 2.4 | 13.1% | 27 |
| EH.Eagle 1.0.6 | 3.0 | 11.1% | 5 |
| sheldor.melee.nano.TestMelee 0.1 | 5.3 | 9.3% | 6 |
| techdude.kombat.FlamingKombat 1.5 | 5.9 | 8.8% | 1 |
| wee.Gem 1.8.4 | 6.1 | 8.7% | 8 |
| throxbot.ThroxBot 0.1 | 6.8 | 8.4% | 1 |
| joe.ADinosaur 1.0 | 7.3 | 7.1% | 0 |
| caimano.Furia_Ceca 0.22 | 7.9 | 7.2% | 1 |
| cs.Grudge 1.0 | 9.5 | 4.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.2 | 98.4 | 32 / 35 | 5410 |
| 2 | 1 | 72.4 | 96.8 | 30 / 35 | 6048 |
| 3 | 1 | 71.5 | 95.6 | 29 / 35 | 5535 |
| 4 | 1 | 70.5 | 88.6 | 24 / 35 | 5868 |
| 5 | 1 | 72.1 | 97.8 | 31 / 35 | 5582 |
| 6 | 1 | 73.3 | 96.5 | 30 / 35 | 6612 |
| 7 | 1 | 72.3 | 94.9 | 32 / 35 | 6110 |
| 8 | 1 | 67.7 | 74.0 | 23 / 35 | 5894 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| mk.Alpha 0.2.1 | 122 | 96% |
| EH.Eagle 1.0.6 | 51 | 98% |
| sheldor.melee.nano.TestMelee 0.1 | 16 | 88% |
| throxbot.ThroxBot 0.1 | 15 | 100% |
| wee.Gem 1.8.4 | 13 | 77% |
| techdude.kombat.FlamingKombat 1.5 | 12 | 100% |
| caimano.Furia_Ceca 0.22 | 9 | 100% |
| joe.ADinosaur 1.0 | 4 | 100% |

Hadur died in 49 of 280 rounds, at a mean tick of 629. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| mk.Alpha 0.2.1 | 12 | 24% | 106 |
| joe.ADinosaur 1.0 | 8 | 16% | 14 |
| cs.Grudge 1.0 | 8 | 16% | 9 |
| EH.Eagle 1.0.6 | 5 | 10% | 61 |
| wee.Gem 1.8.4 | 5 | 10% | 25 |
| throxbot.ThroxBot 0.1 | 5 | 10% | 19 |
| caimano.Furia_Ceca 0.22 | 3 | 6% | 14 |
| sheldor.melee.nano.TestMelee 0.1 | 2 | 4% | 19 |
| techdude.kombat.FlamingKombat 1.5 | 1 | 2% | 10 |

Posture (Hadur's M records, 264 rounds): 168468 melee ticks, 52240 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 65 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 65 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 1.

Targeting waves (264 rounds): 53705 sent, 47261 reached their opponent, 11466 virtual hits (24.3% of those reached).

## Melee bench: F28

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 290 over 8 battles (36.3 per battle, most in one battle 42). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.8 | 90.6 | 188 / 280 | 1.85 | 19.1% | 35022 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 19.1% | 188 |
| kid.test.NightFox .2 | 2.0 | 14.4% | 34 |
| uji.Antique 1.0 | 3.0 | 12.8% | 31 |
| qohnil.blot.BlotBot 3.61 | 4.5 | 10.5% | 11 |
| pfvicm.Sobieski 7.2.3b | 4.8 | 10.0% | 8 |
| amk.ChumbaWumba 0.3 | 6.0 | 8.3% | 4 |
| ahr.ice.Ice 1.0.2 | 6.8 | 7.8% | 4 |
| matt.advanced.Katana 1.0 | 8.4 | 6.0% | 1 |
| stelo.Lifestealer 1.0 | 9.1 | 5.6% | 0 |
| stelo.PianistNano 1.2 | 9.5 | 5.6% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.5 | 89.8 | 24 / 35 | 4316 |
| 2 | 1 | 68.1 | 88.3 | 23 / 35 | 4370 |
| 3 | 1 | 68.0 | 87.6 | 20 / 35 | 4239 |
| 4 | 1 | 68.2 | 88.9 | 22 / 35 | 4250 |
| 5 | 1 | 69.9 | 92.4 | 27 / 35 | 4570 |
| 6 | 1 | 69.1 | 93.3 | 23 / 35 | 4295 |
| 7 | 1 | 68.6 | 90.8 | 24 / 35 | 4263 |
| 8 | 1 | 70.3 | 93.3 | 25 / 35 | 4719 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kid.test.NightFox .2 | 91 | 87% |
| uji.Antique 1.0 | 79 | 89% |
| qohnil.blot.BlotBot 3.61 | 22 | 82% |
| pfvicm.Sobieski 7.2.3b | 12 | 67% |
| amk.ChumbaWumba 0.3 | 7 | 86% |
| ahr.ice.Ice 1.0.2 | 5 | 60% |
| matt.advanced.Katana 1.0 | 2 | 100% |
| stelo.PianistNano 1.2 | 1 | 100% |
| stelo.Lifestealer 1.0 | 1 | 100% |

Hadur died in 97 of 280 rounds, at a mean tick of 729. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kid.test.NightFox .2 | 20 | 21% | 51 |
| pfvicm.Sobieski 7.2.3b | 20 | 21% | 30 |
| uji.Antique 1.0 | 19 | 20% | 91 |
| qohnil.blot.BlotBot 3.61 | 16 | 16% | 44 |
| amk.ChumbaWumba 0.3 | 12 | 12% | 22 |
| ahr.ice.Ice 1.0.2 | 3 | 3% | 21 |
| matt.advanced.Katana 1.0 | 3 | 3% | 11 |
| stelo.Lifestealer 1.0 | 3 | 3% | 7 |
| stelo.PianistNano 1.2 | 0 | 0% | 2 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 266 rounds): 170040 melee ticks, 51867 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 33 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 33 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 56378 sent, 49881 reached their opponent, 6895 virtual hits (13.8% of those reached).

## Melee bench: F29

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 263 over 8 battles (32.9 per battle, most in one battle 39). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.3 | 91.6 | 191 / 280 | 1.75 | 20.6% | 42219 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 20.6% | 191 |
| zyx.mega.YersiniaPestis 3.1 | 2.3 | 14.7% | 43 |
| deewiant.Anomaly 0.2 | 2.9 | 14.0% | 30 |
| myl.micro.Troodon 1.10 | 3.9 | 11.9% | 6 |
| jok.PheonixM 0.1.2 | 5.0 | 10.6% | 4 |
| ph.melee.ArcherME 0.3 | 6.0 | 8.3% | 1 |
| fullsail.TimbotNoPrediction 1.0 | 7.8 | 5.7% | 0 |
| DBall.Anarchy 0.1 | 7.9 | 5.7% | 3 |
| ap.Frederick 1.1 | 8.5 | 4.9% | 2 |
| jangs.ns51 1.0 | 9.9 | 3.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.8 | 93.7 | 25 / 35 | 5372 |
| 2 | 1 | 70.6 | 88.6 | 22 / 35 | 5227 |
| 3 | 1 | 71.1 | 91.7 | 22 / 35 | 4983 |
| 4 | 1 | 71.2 | 90.2 | 25 / 35 | 5335 |
| 5 | 1 | 71.8 | 92.7 | 24 / 35 | 5568 |
| 6 | 1 | 70.9 | 90.8 | 23 / 35 | 5295 |
| 7 | 1 | 72.6 | 94.6 | 28 / 35 | 5465 |
| 8 | 1 | 70.7 | 90.8 | 22 / 35 | 4974 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| deewiant.Anomaly 0.2 | 96 | 86% |
| zyx.mega.YersiniaPestis 3.1 | 86 | 78% |
| myl.micro.Troodon 1.10 | 25 | 92% |
| jok.PheonixM 0.1.2 | 16 | 94% |
| ph.melee.ArcherME 0.3 | 3 | 100% |

Hadur died in 89 of 280 rounds, at a mean tick of 914. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| zyx.mega.YersiniaPestis 3.1 | 33 | 37% | 101 |
| deewiant.Anomaly 0.2 | 32 | 36% | 110 |
| jok.PheonixM 0.1.2 | 11 | 12% | 26 |
| myl.micro.Troodon 1.10 | 10 | 11% | 34 |
| ph.melee.ArcherME 0.3 | 2 | 2% | 6 |
| DBall.Anarchy 0.1 | 1 | 1% | 1 |
| fullsail.TimbotNoPrediction 1.0 | 0 | 0% | 2 |

Posture (Hadur's M records, 266 rounds): 211959 melee ticks, 108151 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 58 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 58 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 68528 sent, 62035 reached their opponent, 9107 virtual hits (14.7% of those reached).

## Melee bench: F30

hadur117.Hadur 3.27bb against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 217 over 8 battles (27.1 per battle, most in one battle 35). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.5 | 81.5 | 97 / 280 | 2.48 | 18.8% | 35630 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 18.8% | 97 |
| darkcanuck.B26354 1.06 | 2.5 | 15.8% | 76 |
| oog.melee.Capulet 1.2 | 3.1 | 14.7% | 47 |
| stelo.PastFuture 2.3.2 | 3.4 | 14.5% | 46 |
| intruder.PrairieWolf 2.61 | 5.3 | 10.1% | 12 |
| tripphippy.Alice 1.1 | 6.3 | 8.9% | 2 |
| ntc.Opposite 1.5 | 6.6 | 8.1% | 0 |
| fowl3628800.LightningBolt 2.6.0 | 7.9 | 6.2% | 1 |
| GarmBox.Anger 1.0 | 9.0 | 3.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.1 | 85.4 | 16 / 35 | 4641 |
| 2 | 1 | 66.5 | 81.8 | 12 / 35 | 4475 |
| 3 | 1 | 64.4 | 75.7 | 10 / 35 | 4267 |
| 4 | 1 | 65.3 | 78.6 | 8 / 35 | 4486 |
| 5 | 1 | 67.2 | 82.5 | 12 / 35 | 4675 |
| 6 | 1 | 66.5 | 83.9 | 16 / 35 | 4053 |
| 7 | 1 | 66.8 | 83.2 | 11 / 35 | 4447 |
| 8 | 1 | 66.8 | 81.1 | 12 / 35 | 4586 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| darkcanuck.B26354 1.06 | 63 | 57% |
| oog.melee.Capulet 1.2 | 39 | 59% |
| stelo.PastFuture 2.3.2 | 38 | 50% |
| intruder.PrairieWolf 2.61 | 11 | 82% |
| tripphippy.Alice 1.1 | 10 | 80% |
| fowl3628800.LightningBolt 2.6.0 | 2 | 100% |

Hadur died in 183 of 280 rounds, at a mean tick of 914. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| darkcanuck.B26354 1.06 | 64 | 35% | 96 |
| stelo.PastFuture 2.3.2 | 49 | 27% | 67 |
| oog.melee.Capulet 1.2 | 37 | 20% | 61 |
| tripphippy.Alice 1.1 | 15 | 8% | 26 |
| intruder.PrairieWolf 2.61 | 8 | 4% | 17 |
| ntc.Opposite 1.5 | 8 | 4% | 9 |
| fowl3628800.LightningBolt 2.6.0 | 2 | 1% | 4 |

Posture (Hadur's M records, 266 rounds): 209661 melee ticks, 56606 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 87 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 87 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 60312 sent, 54467 reached their opponent, 9204 virtual hits (16.9% of those reached).

## Melee bench: F31

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 277 over 8 battles (34.6 per battle, most in one battle 42). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.3 | 84.2 | 119 / 280 | 2.42 | 17.6% | 34413 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.5 | 17.6% | 119 |
| abc.Shadow 3.84i | 1.5 | 16.9% | 93 |
| gh.mini.Griezel 0.2 | 3.0 | 13.6% | 52 |
| d414.nano.Quantum 1.0.0 | 4.5 | 11.1% | 10 |
| spinnercat.micro.Tyger 0.1 | 4.5 | 11.2% | 4 |
| gh.nano.Grofvuil 0.2 | 6.0 | 8.7% | 3 |
| timmit.nano.TimDog 0.33 | 7.1 | 6.4% | 0 |
| fm.mammillarias 1.3 | 8.5 | 5.1% | 0 |
| Gecko.ultimateGeckoBot 1.0 | 8.9 | 4.8% | 0 |
| tlp.ThreeLeggedPig 1 | 9.5 | 4.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.9 | 88.9 | 17 / 35 | 4566 |
| 2 | 2 | 65.7 | 80.6 | 12 / 35 | 4032 |
| 3 | 1 | 67.7 | 84.1 | 18 / 35 | 4476 |
| 4 | 2 | 67.8 | 85.1 | 16 / 35 | 4236 |
| 5 | 2 | 66.9 | 83.2 | 13 / 35 | 4146 |
| 6 | 1 | 67.6 | 85.4 | 15 / 35 | 4267 |
| 7 | 1 | 68.3 | 87.3 | 18 / 35 | 4575 |
| 8 | 2 | 65.4 | 79.0 | 10 / 35 | 4115 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| abc.Shadow 3.84i | 75 | 56% |
| gh.mini.Griezel 0.2 | 62 | 65% |
| d414.nano.Quantum 1.0.0 | 14 | 100% |
| spinnercat.micro.Tyger 0.1 | 13 | 100% |
| gh.nano.Grofvuil 0.2 | 5 | 100% |
| timmit.nano.TimDog 0.33 | 3 | 100% |
| tlp.ThreeLeggedPig 1 | 2 | 100% |

Hadur died in 162 of 280 rounds, at a mean tick of 883. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| abc.Shadow 3.84i | 68 | 42% | 125 |
| gh.mini.Griezel 0.2 | 54 | 33% | 87 |
| d414.nano.Quantum 1.0.0 | 17 | 10% | 24 |
| spinnercat.micro.Tyger 0.1 | 9 | 6% | 20 |
| timmit.nano.TimDog 0.33 | 7 | 4% | 10 |
| gh.nano.Grofvuil 0.2 | 4 | 2% | 9 |
| fm.mammillarias 1.3 | 1 | 1% | 2 |
| Gecko.ultimateGeckoBot 1.0 | 1 | 1% | 2 |
| tlp.ThreeLeggedPig 1 | 1 | 1% | 1 |

Posture (Hadur's M records, 268 rounds): 210826 melee ticks, 60527 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 42 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (268 rounds): longest scan gap while four or more were alive 42 ticks (268 rounds over 8); rounds whose longest gap at any count was over 8: 268; robots dropped as dead without a death event: 0.

Targeting waves (268 rounds): 65556 sent, 58898 reached their opponent, 8979 virtual hits (15.2% of those reached).

## Melee bench: F32

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 336 over 8 battles (42.0 per battle, most in one battle 49). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.4 | 90.7 | 198 / 280 | 1.84 | 19.6% | 39971 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 19.6% | 198 |
| kawigi.sbf.FloodHT 0.9.2 | 2.0 | 14.3% | 35 |
| apc.botM 3.0 | 3.0 | 12.1% | 25 |
| lxx.ConceptA 0.8 | 4.1 | 10.7% | 4 |
| vjik.UnViolation 1.1 | 5.0 | 10.0% | 6 |
| bayen.UbaMicro 1.4 | 6.6 | 8.3% | 2 |
| panzer.Panzer 0.2 | 7.4 | 7.5% | 1 |
| yk.JahMicro 1.0 | 7.4 | 6.9% | 8 |
| conscience.Electron 1.3g | 8.9 | 6.0% | 1 |
| donjezza.Jezza 1.0 | 9.6 | 4.8% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.9 | 91.4 | 25 / 35 | 5185 |
| 2 | 1 | 69.5 | 89.2 | 27 / 35 | 5211 |
| 3 | 1 | 70.0 | 91.7 | 24 / 35 | 4938 |
| 4 | 1 | 68.7 | 87.6 | 23 / 35 | 5077 |
| 5 | 1 | 70.4 | 93.0 | 29 / 35 | 5075 |
| 6 | 1 | 68.9 | 89.8 | 24 / 35 | 4941 |
| 7 | 1 | 69.9 | 94.0 | 26 / 35 | 4891 |
| 8 | 1 | 68.0 | 88.6 | 20 / 35 | 4653 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kawigi.sbf.FloodHT 0.9.2 | 101 | 81% |
| apc.botM 3.0 | 49 | 86% |
| lxx.ConceptA 0.8 | 22 | 95% |
| vjik.UnViolation 1.1 | 20 | 95% |
| bayen.UbaMicro 1.4 | 14 | 86% |
| yk.JahMicro 1.0 | 11 | 82% |
| donjezza.Jezza 1.0 | 10 | 100% |
| panzer.Panzer 0.2 | 3 | 100% |

Hadur died in 86 of 280 rounds, at a mean tick of 721. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kawigi.sbf.FloodHT 0.9.2 | 27 | 31% | 101 |
| apc.botM 3.0 | 14 | 16% | 63 |
| lxx.ConceptA 0.8 | 13 | 15% | 25 |
| yk.JahMicro 1.0 | 7 | 8% | 15 |
| bayen.UbaMicro 1.4 | 7 | 8% | 13 |
| panzer.Panzer 0.2 | 7 | 8% | 10 |
| conscience.Electron 1.3g | 6 | 7% | 9 |
| vjik.UnViolation 1.1 | 3 | 3% | 36 |
| donjezza.Jezza 1.0 | 2 | 2% | 8 |

Posture (Hadur's M records, 267 rounds): 164457 melee ticks, 73017 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 88 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 88 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 54664 sent, 48112 reached their opponent, 8434 virtual hits (17.5% of those reached).

## Melee bench: F33

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 287 over 8 battles (35.9 per battle, most in one battle 44). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.7 | 88.1 | 156 / 280 | 2.07 | 19.3% | 40142 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 19.3% | 156 |
| maribo.Quester 0.3 | 2.0 | 16.2% | 54 |
| sheldor.melee.nano.NaturalScience 1.2.1 | 3.1 | 12.8% | 26 |
| gre.svman4.Leonidas 1.3.2 | 4.4 | 11.3% | 21 |
| labg.Cataclysm 2.05 | 4.9 | 10.1% | 13 |
| baal.nano.N 1.42 | 6.3 | 8.7% | 1 |
| kinsen.melee.Angsaichmophobia 1.8c | 6.4 | 8.7% | 7 |
| zyx.micro.Ant 1.1 | 8.5 | 5.1% | 0 |
| sanja.First 0.1 | 8.5 | 4.8% | 2 |
| com.blogspot.malinkody.DestrobotMalin 1.0 | 10.0 | 3.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.9 | 86.3 | 19 / 35 | 4794 |
| 2 | 1 | 68.9 | 84.1 | 18 / 35 | 4957 |
| 3 | 1 | 70.5 | 90.2 | 23 / 35 | 5064 |
| 4 | 1 | 68.9 | 85.1 | 18 / 35 | 4863 |
| 5 | 1 | 71.1 | 91.4 | 21 / 35 | 5641 |
| 6 | 1 | 69.1 | 88.3 | 12 / 35 | 4786 |
| 7 | 1 | 70.9 | 90.5 | 26 / 35 | 5286 |
| 8 | 1 | 69.4 | 88.9 | 19 / 35 | 4751 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| maribo.Quester 0.3 | 88 | 82% |
| sheldor.melee.nano.NaturalScience 1.2.1 | 40 | 78% |
| gre.svman4.Leonidas 1.3.2 | 31 | 90% |
| labg.Cataclysm 2.05 | 18 | 72% |
| kinsen.melee.Angsaichmophobia 1.8c | 8 | 88% |
| baal.nano.N 1.42 | 4 | 100% |
| sanja.First 0.1 | 1 | 100% |

Hadur died in 124 of 280 rounds, at a mean tick of 951. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| maribo.Quester 0.3 | 49 | 40% | 122 |
| gre.svman4.Leonidas 1.3.2 | 22 | 18% | 43 |
| sheldor.melee.nano.NaturalScience 1.2.1 | 21 | 17% | 55 |
| labg.Cataclysm 2.05 | 12 | 10% | 22 |
| kinsen.melee.Angsaichmophobia 1.8c | 11 | 9% | 17 |
| zyx.micro.Ant 1.1 | 5 | 4% | 8 |
| baal.nano.N 1.42 | 4 | 3% | 8 |
| sanja.First 0.1 | 0 | 0% | 3 |

Posture (Hadur's M records, 266 rounds): 226433 melee ticks, 63947 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 79 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 79 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 70090 sent, 63577 reached their opponent, 8655 virtual hits (13.6% of those reached).

## Melee bench: F34

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 247 over 8 battles (30.9 per battle, most in one battle 36). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.0 | 87.9 | 152 / 280 | 2.09 | 19.2% | 44087 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 19.2% | 152 |
| kid.Gladiator .7.2 | 2.4 | 15.9% | 46 |
| stelo.Spread 0.9 | 2.6 | 15.9% | 66 |
| jcs.Seth 1.8 | 4.1 | 11.3% | 10 |
| tcf.Reach 3 | 5.0 | 10.2% | 4 |
| cli.Dancer 1.1 | 6.0 | 9.0% | 3 |
| ratosh.Wesco 1.4 | 6.9 | 7.3% | 0 |
| amk.Punbot.Punbot 0.01 | 8.0 | 5.2% | 0 |
| sample.VelociRobot 1.0 | 9.1 | 3.4% | 0 |
| sample.RamFire 1.0 | 9.9 | 2.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 67.8 | 81.9 | 13 / 35 | 5175 |
| 2 | 1 | 69.8 | 88.3 | 17 / 35 | 5596 |
| 3 | 1 | 70.5 | 88.9 | 17 / 35 | 5870 |
| 4 | 1 | 70.0 | 89.2 | 21 / 35 | 5129 |
| 5 | 1 | 70.7 | 90.5 | 20 / 35 | 5518 |
| 6 | 1 | 71.1 | 90.8 | 22 / 35 | 5741 |
| 7 | 1 | 69.6 | 84.8 | 20 / 35 | 5616 |
| 8 | 1 | 70.4 | 88.9 | 22 / 35 | 5442 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| stelo.Spread 0.9 | 83 | 63% |
| kid.Gladiator .7.2 | 81 | 81% |
| jcs.Seth 1.8 | 24 | 88% |
| tcf.Reach 3 | 6 | 100% |
| cli.Dancer 1.1 | 5 | 60% |
| ratosh.Wesco 1.4 | 2 | 100% |
| amk.Punbot.Punbot 0.01 | 1 | 100% |
| sample.VelociRobot 1.0 | 1 | 100% |

Hadur died in 129 of 280 rounds, at a mean tick of 951. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| stelo.Spread 0.9 | 49 | 38% | 101 |
| kid.Gladiator .7.2 | 40 | 31% | 99 |
| jcs.Seth 1.8 | 15 | 12% | 40 |
| tcf.Reach 3 | 11 | 9% | 17 |
| cli.Dancer 1.1 | 8 | 6% | 16 |
| ratosh.Wesco 1.4 | 4 | 3% | 6 |
| sample.VelociRobot 1.0 | 1 | 1% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 266 rounds): 215332 melee ticks, 115821 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 39 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 39 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 65687 sent, 59134 reached their opponent, 9302 virtual hits (15.7% of those reached).

## Melee bench: F35

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 251 over 8 battles (31.4 per battle, most in one battle 37). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.5 | 86.6 | 109 / 280 | 2.21 | 17.5% | 33519 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| cz.libors.Ogi v1 | 1.1 | 18.6% | 144 |
| hadur117.Hadur 3.27bb | 1.9 | 17.5% | 109 |
| gh.mini.Gruwel 0.9 | 3.6 | 12.3% | 13 |
| dmh.robocode.robot.BlackDeath 9.2 | 4.0 | 12.3% | 12 |
| rz.HawkOnFire 0.1 | 4.4 | 11.7% | 4 |
| wit.Chuliath 1.0 | 6.3 | 6.7% | 0 |
| amk.ShizzleStiX.ShizzleStiX 0.6 | 7.0 | 6.1% | 0 |
| myl.nano.KomoriNinja 1.1 | 8.0 | 5.3% | 0 |
| dans.Cinnamon 1.2 | 9.1 | 4.9% | 0 |
| stelo.MyAgileRobot 0.2 | 9.6 | 4.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 67.8 | 87.9 | 12 / 35 | 4191 |
| 2 | 2 | 67.6 | 86.0 | 14 / 35 | 4361 |
| 3 | 1 | 67.2 | 87.6 | 14 / 35 | 4128 |
| 4 | 2 | 66.3 | 83.8 | 10 / 35 | 4129 |
| 5 | 2 | 67.7 | 87.0 | 16 / 35 | 4134 |
| 6 | 2 | 68.3 | 89.2 | 15 / 35 | 4406 |
| 7 | 2 | 67.2 | 85.4 | 16 / 35 | 3841 |
| 8 | 2 | 67.4 | 85.7 | 12 / 35 | 4329 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| cz.libors.Ogi v1 | 134 | 40% |
| gh.mini.Gruwel 0.9 | 23 | 91% |
| dmh.robocode.robot.BlackDeath 9.2 | 22 | 82% |
| rz.HawkOnFire 0.1 | 16 | 100% |
| amk.ShizzleStiX.ShizzleStiX 0.6 | 1 | 100% |

Hadur died in 173 of 280 rounds, at a mean tick of 1103. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| cz.libors.Ogi v1 | 102 | 59% | 163 |
| gh.mini.Gruwel 0.9 | 23 | 13% | 47 |
| dmh.robocode.robot.BlackDeath 9.2 | 21 | 12% | 31 |
| rz.HawkOnFire 0.1 | 15 | 9% | 25 |
| amk.ShizzleStiX.ShizzleStiX 0.6 | 5 | 3% | 6 |
| wit.Chuliath 1.0 | 2 | 1% | 2 |
| stelo.MyAgileRobot 0.2 | 1 | 1% | 2 |
| myl.nano.KomoriNinja 1.1 | 1 | 1% | 2 |
| dans.Cinnamon 1.2 | 1 | 1% | 1 |
2 death(s) with no robot to name.

Posture (Hadur's M records, 268 rounds): 193784 melee ticks, 135179 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 32 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (268 rounds): longest scan gap while four or more were alive 32 ticks (268 rounds over 8); rounds whose longest gap at any count was over 8: 268; robots dropped as dead without a death event: 0.

Targeting waves (268 rounds): 58779 sent, 52103 reached their opponent, 7668 virtual hits (14.7% of those reached).

## Melee bench: F36

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 321 over 8 battles (40.1 per battle, most in one battle 50). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.3 | 93.9 | 233 / 280 | 1.55 | 21.8% | 47850 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 21.8% | 233 |
| alpha.RainingFire 1.0 | 2.5 | 12.5% | 12 |
| bzdp.Pansy 2.1 | 2.6 | 12.0% | 12 |
| mz.Cork 0.1 | 4.9 | 10.5% | 11 |
| bvh.micro.Freya 0.3 | 5.5 | 9.9% | 6 |
| bvh.mini.Fenrir 0.39 | 5.5 | 9.9% | 0 |
| m3thos.Eva02 0.7.1 | 6.0 | 9.5% | 5 |
| squidM.TentalceMeleeNano 1.1 | 8.1 | 5.6% | 0 |
| dl.BetterWalls 1.0 | 9.0 | 4.8% | 1 |
| sample.MyFirstRobot 1.0 | 9.9 | 3.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.3 | 90.2 | 27 / 35 | 5799 |
| 2 | 1 | 72.1 | 93.0 | 30 / 35 | 5764 |
| 3 | 1 | 72.8 | 94.6 | 30 / 35 | 6136 |
| 4 | 1 | 72.1 | 94.0 | 30 / 35 | 5981 |
| 5 | 1 | 72.9 | 95.9 | 32 / 35 | 6006 |
| 6 | 1 | 72.4 | 94.9 | 28 / 35 | 6076 |
| 7 | 1 | 72.7 | 95.6 | 29 / 35 | 6164 |
| 8 | 1 | 71.9 | 93.3 | 27 / 35 | 5924 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| bzdp.Pansy 2.1 | 73 | 96% |
| bvh.micro.Freya 0.3 | 48 | 96% |
| alpha.RainingFire 1.0 | 47 | 89% |
| mz.Cork 0.1 | 38 | 95% |
| bvh.mini.Fenrir 0.39 | 21 | 100% |
| m3thos.Eva02 0.7.1 | 14 | 93% |
| sample.MyFirstRobot 1.0 | 4 | 100% |
| dl.BetterWalls 1.0 | 1 | 100% |

Hadur died in 48 of 280 rounds, at a mean tick of 758. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| alpha.RainingFire 1.0 | 18 | 38% | 70 |
| bvh.micro.Freya 0.3 | 9 | 19% | 46 |
| bvh.mini.Fenrir 0.39 | 7 | 15% | 24 |
| bzdp.Pansy 2.1 | 6 | 13% | 67 |
| mz.Cork 0.1 | 5 | 10% | 32 |
| m3thos.Eva02 0.7.1 | 2 | 4% | 21 |
| squidM.TentalceMeleeNano 1.1 | 1 | 2% | 8 |
| dl.BetterWalls 1.0 | 0 | 0% | 10 |
| sample.MyFirstRobot 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 264 rounds): 179885 melee ticks, 64349 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 47 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 47 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 1.

Targeting waves (264 rounds): 61129 sent, 54825 reached their opponent, 10915 virtual hits (19.9% of those reached).

## Melee bench: F37

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 372 over 8 battles (46.5 per battle, most in one battle 50). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.2 | 87.5 | 202 / 280 | 2.13 | 19.1% | 45033 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 19.1% | 202 |
| com.syncleus.robocode.Dreadnaught 0.1 | 3.1 | 10.6% | 13 |
| germ.TheMind .2 | 3.8 | 10.3% | 10 |
| EBBU.Sim2 1.02 | 4.5 | 9.7% | 6 |
| agrach.Dalek 1.0 | 5.4 | 9.4% | 9 |
| lmk.ACPFinal 0.1 | 6.1 | 8.9% | 10 |
| stelo.UntouchableNano 1.3 | 6.1 | 8.9% | 18 |
| mb.Beast 0.1 | 7.4 | 8.3% | 9 |
| mn.nano.perceptual.Impact 1.3.0 | 8.0 | 7.7% | 0 |
| skm.Ryubot 1.0 | 9.6 | 7.1% | 3 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 67.2 | 84.8 | 23 / 35 | 5514 |
| 2 | 1 | 68.1 | 86.3 | 25 / 35 | 5612 |
| 3 | 1 | 67.9 | 87.9 | 24 / 35 | 5513 |
| 4 | 1 | 69.1 | 89.8 | 27 / 35 | 5753 |
| 5 | 1 | 67.7 | 85.7 | 24 / 35 | 5576 |
| 6 | 1 | 67.5 | 85.7 | 24 / 35 | 5452 |
| 7 | 1 | 68.7 | 87.3 | 27 / 35 | 5875 |
| 8 | 1 | 69.6 | 92.1 | 28 / 35 | 5738 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| EBBU.Sim2 1.02 | 38 | 97% |
| germ.TheMind .2 | 34 | 100% |
| com.syncleus.robocode.Dreadnaught 0.1 | 31 | 87% |
| agrach.Dalek 1.0 | 30 | 97% |
| stelo.UntouchableNano 1.3 | 27 | 67% |
| mb.Beast 0.1 | 21 | 95% |
| lmk.ACPFinal 0.1 | 21 | 95% |
| skm.Ryubot 1.0 | 14 | 100% |
| mn.nano.perceptual.Impact 1.3.0 | 3 | 100% |

Hadur died in 78 of 280 rounds, at a mean tick of 427. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| mn.nano.perceptual.Impact 1.3.0 | 19 | 24% | 24 |
| com.syncleus.robocode.Dreadnaught 0.1 | 14 | 18% | 50 |
| stelo.UntouchableNano 1.3 | 14 | 18% | 33 |
| lmk.ACPFinal 0.1 | 11 | 14% | 27 |
| agrach.Dalek 1.0 | 6 | 8% | 48 |
| EBBU.Sim2 1.02 | 5 | 6% | 38 |
| germ.TheMind .2 | 5 | 6% | 30 |
| mb.Beast 0.1 | 4 | 5% | 20 |
| skm.Ryubot 1.0 | 0 | 0% | 6 |

Posture (Hadur's M records, 265 rounds): 122879 melee ticks, 33525 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 39 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 39 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 41066 sent, 34911 reached their opponent, 9597 virtual hits (27.5% of those reached).

## Melee bench: F38

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 287 over 8 battles (35.9 per battle, most in one battle 42). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.8 | 87.8 | 170 / 280 | 2.10 | 18.8% | 39320 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 18.8% | 170 |
| justin.Mallais 14.0 | 2.0 | 15.5% | 69 |
| bvh.mini.Freya 0.55 | 3.0 | 12.5% | 11 |
| bts.mega.Gnarly 1.4 | 4.8 | 10.7% | 11 |
| cs.Wren 1.0 | 4.8 | 10.6% | 8 |
| kdf.KoulDestroyer 1.0 | 5.5 | 10.0% | 7 |
| davidalves.net.DuelistNanoMelee 1.01 | 7.3 | 7.7% | 1 |
| kawigi.spare.SpareParts 0.7.6nosnd | 8.0 | 6.4% | 2 |
| matt.UnderDark3 2.4.34 | 9.1 | 4.1% | 1 |
| bzdp.BoxCar 2.0 | 9.6 | 3.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.3 | 94.9 | 25 / 35 | 5283 |
| 2 | 1 | 68.2 | 87.3 | 21 / 35 | 4847 |
| 3 | 1 | 68.9 | 88.9 | 21 / 35 | 4873 |
| 4 | 1 | 67.9 | 83.8 | 22 / 35 | 4724 |
| 5 | 1 | 68.8 | 86.3 | 20 / 35 | 5048 |
| 6 | 1 | 68.2 | 87.0 | 19 / 35 | 4699 |
| 7 | 1 | 67.9 | 84.8 | 19 / 35 | 4735 |
| 8 | 1 | 69.5 | 89.2 | 23 / 35 | 5111 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| justin.Mallais 14.0 | 90 | 83% |
| bts.mega.Gnarly 1.4 | 36 | 83% |
| bvh.mini.Freya 0.55 | 28 | 86% |
| cs.Wren 1.0 | 23 | 87% |
| kdf.KoulDestroyer 1.0 | 16 | 94% |
| kawigi.spare.SpareParts 0.7.6nosnd | 4 | 75% |
| davidalves.net.DuelistNanoMelee 1.01 | 3 | 100% |

Hadur died in 111 of 280 rounds, at a mean tick of 699. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| justin.Mallais 14.0 | 42 | 38% | 115 |
| bvh.mini.Freya 0.55 | 22 | 20% | 46 |
| kdf.KoulDestroyer 1.0 | 14 | 13% | 24 |
| bts.mega.Gnarly 1.4 | 12 | 11% | 45 |
| cs.Wren 1.0 | 12 | 11% | 28 |
| davidalves.net.DuelistNanoMelee 1.01 | 4 | 4% | 14 |
| kawigi.spare.SpareParts 0.7.6nosnd | 3 | 3% | 4 |
| matt.UnderDark3 2.4.34 | 2 | 2% | 4 |

Posture (Hadur's M records, 266 rounds): 175788 melee ticks, 53801 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 41 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 41 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 56707 sent, 49820 reached their opponent, 9997 virtual hits (20.1% of those reached).

## Melee bench: F39

hadur117.Hadur 3.27bb against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 264 over 8 battles (33.0 per battle, most in one battle 41). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.7 | 91.4 | 193 / 280 | 1.69 | 22.5% | 46272 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 22.5% | 193 |
| bvh.fry.Freya 0.82 | 2.1 | 16.1% | 19 |
| az.Ololobot 0.2.4 | 2.9 | 14.3% | 57 |
| winamp32.micro.MicroMacro 1.0 | 4.4 | 10.2% | 5 |
| gimp.GimpBot 0.1 | 5.3 | 9.0% | 0 |
| apollokidd.ApolloKidd 0.9 | 5.8 | 8.2% | 0 |
| stelo.SoRobotNanoMelee 1.2 | 7.4 | 7.4% | 6 |
| whitesquare.robots.SkynetAdvanced 1.1 | 7.5 | 6.7% | 0 |
| dcs.Eater_of_Worlds 1.1.3-A | 8.8 | 5.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.1 | 90.0 | 20 / 35 | 5792 |
| 2 | 1 | 72.0 | 93.6 | 26 / 35 | 6193 |
| 3 | 1 | 71.7 | 95.4 | 29 / 35 | 5800 |
| 4 | 1 | 71.4 | 93.9 | 25 / 35 | 5812 |
| 5 | 1 | 70.0 | 88.2 | 24 / 35 | 5577 |
| 6 | 1 | 69.9 | 89.3 | 22 / 35 | 5723 |
| 7 | 1 | 70.9 | 92.5 | 23 / 35 | 5706 |
| 8 | 1 | 69.9 | 88.2 | 24 / 35 | 5669 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| az.Ololobot 0.2.4 | 96 | 73% |
| bvh.fry.Freya 0.82 | 89 | 85% |
| winamp32.micro.MicroMacro 1.0 | 29 | 97% |
| stelo.SoRobotNanoMelee 1.2 | 7 | 100% |
| gimp.GimpBot 0.1 | 7 | 100% |
| apollokidd.ApolloKidd 0.9 | 3 | 100% |
| whitesquare.robots.SkynetAdvanced 1.1 | 2 | 100% |

Hadur died in 88 of 280 rounds, at a mean tick of 1001. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| bvh.fry.Freya 0.82 | 31 | 35% | 87 |
| az.Ololobot 0.2.4 | 30 | 34% | 106 |
| apollokidd.ApolloKidd 0.9 | 7 | 8% | 18 |
| winamp32.micro.MicroMacro 1.0 | 6 | 7% | 32 |
| gimp.GimpBot 0.1 | 5 | 6% | 14 |
| stelo.SoRobotNanoMelee 1.2 | 5 | 6% | 12 |
| whitesquare.robots.SkynetAdvanced 1.1 | 3 | 3% | 7 |
| dcs.Eater_of_Worlds 1.1.3-A | 1 | 1% | 3 |

Posture (Hadur's M records, 265 rounds): 201169 melee ticks, 103190 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 48 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 48 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 58383 sent, 52640 reached their opponent, 9432 virtual hits (17.9% of those reached).

## Melee bench: F40

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 305 over 8 battles (38.1 per battle, most in one battle 44). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.8 | 90.9 | 186 / 280 | 1.82 | 20.2% | 42841 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 20.2% | 186 |
| kawigi.mini.Coriantumr 1.1 | 2.0 | 14.4% | 43 |
| kano.gamma.KanoGamma 1.8 | 3.4 | 12.1% | 18 |
| mz.AntiGrav 1.0 | 4.3 | 11.3% | 8 |
| Polkwane.SmashMelee 1.0 | 4.8 | 10.8% | 9 |
| stelo.Randomness 1.0 | 5.8 | 9.7% | 13 |
| alpha.BlackIce 1.0 | 6.9 | 8.8% | 3 |
| amk.superstrike.SuperStrike 0.3 | 8.0 | 6.4% | 0 |
| testantiswapgun.AntiSwap 1.0 | 9.3 | 3.3% | 0 |
| sample.Corners 1.0 | 9.8 | 2.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.4 | 91.1 | 24 / 35 | 5719 |
| 2 | 1 | 70.4 | 90.8 | 25 / 35 | 5190 |
| 3 | 1 | 70.5 | 90.5 | 23 / 35 | 5425 |
| 4 | 1 | 72.8 | 96.8 | 30 / 35 | 5445 |
| 5 | 1 | 69.9 | 88.9 | 21 / 35 | 5053 |
| 6 | 1 | 70.8 | 91.1 | 23 / 35 | 5261 |
| 7 | 1 | 70.1 | 88.6 | 21 / 35 | 5111 |
| 8 | 1 | 70.5 | 89.2 | 19 / 35 | 5637 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kawigi.mini.Coriantumr 1.1 | 66 | 82% |
| kano.gamma.KanoGamma 1.8 | 57 | 86% |
| mz.AntiGrav 1.0 | 32 | 100% |
| Polkwane.SmashMelee 1.0 | 30 | 93% |
| stelo.Randomness 1.0 | 17 | 65% |
| alpha.BlackIce 1.0 | 10 | 90% |
| amk.superstrike.SuperStrike 0.3 | 2 | 100% |
| testantiswapgun.AntiSwap 1.0 | 1 | 100% |

Hadur died in 94 of 280 rounds, at a mean tick of 830. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kawigi.mini.Coriantumr 1.1 | 31 | 33% | 76 |
| kano.gamma.KanoGamma 1.8 | 17 | 18% | 66 |
| stelo.Randomness 1.0 | 17 | 18% | 37 |
| Polkwane.SmashMelee 1.0 | 11 | 12% | 37 |
| alpha.BlackIce 1.0 | 7 | 7% | 20 |
| amk.superstrike.SuperStrike 0.3 | 7 | 7% | 10 |
| mz.AntiGrav 1.0 | 4 | 4% | 29 |
| testantiswapgun.AntiSwap 1.0 | 0 | 0% | 4 |

Posture (Hadur's M records, 264 rounds): 195639 melee ticks, 56629 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 106 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 106 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 62687 sent, 56114 reached their opponent, 10960 virtual hits (19.5% of those reached).

## Melee bench: F41

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 235 over 8 battles (29.4 per battle, most in one battle 37). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.8 | 90.2 | 176 / 280 | 1.88 | 19.3% | 38416 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 19.3% | 176 |
| eem.EvBotNG v12.8 | 2.0 | 15.4% | 60 |
| lessonz.robocode.Oz 0.5.0 | 3.4 | 12.6% | 20 |
| ary.Swarm 1.1 | 3.8 | 12.5% | 14 |
| simonton.nano.MeleeSeed 1.8 | 4.9 | 11.0% | 9 |
| shrub.Silver v048 | 6.0 | 9.1% | 1 |
| zyx.nano.Ant 1.1 | 7.0 | 7.3% | 0 |
| stelo.Mirror 1.1 | 8.5 | 5.3% | 0 |
| jsal.Jsalbot 1.0 | 8.5 | 5.2% | 1 |
| acogdev.alpha 0.2 | 10.0 | 2.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.8 | 91.1 | 20 / 35 | 4884 |
| 2 | 1 | 68.4 | 88.3 | 18 / 35 | 4261 |
| 3 | 1 | 67.0 | 81.3 | 16 / 35 | 4521 |
| 4 | 1 | 69.8 | 89.8 | 23 / 35 | 4932 |
| 5 | 1 | 69.5 | 87.0 | 22 / 35 | 4935 |
| 6 | 1 | 71.5 | 95.2 | 27 / 35 | 5035 |
| 7 | 1 | 71.0 | 94.0 | 25 / 35 | 5005 |
| 8 | 1 | 71.1 | 94.9 | 25 / 35 | 4843 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.EvBotNG v12.8 | 115 | 77% |
| lessonz.robocode.Oz 0.5.0 | 39 | 77% |
| ary.Swarm 1.1 | 35 | 89% |
| simonton.nano.MeleeSeed 1.8 | 20 | 90% |
| shrub.Silver v048 | 4 | 100% |
| stelo.Mirror 1.1 | 3 | 100% |
| zyx.nano.Ant 1.1 | 1 | 100% |

Hadur died in 105 of 280 rounds, at a mean tick of 957. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.EvBotNG v12.8 | 41 | 39% | 131 |
| lessonz.robocode.Oz 0.5.0 | 22 | 21% | 44 |
| ary.Swarm 1.1 | 20 | 19% | 45 |
| simonton.nano.MeleeSeed 1.8 | 12 | 11% | 30 |
| shrub.Silver v048 | 5 | 5% | 11 |
| jsal.Jsalbot 1.0 | 2 | 2% | 8 |
| acogdev.alpha 0.2 | 2 | 2% | 3 |
| stelo.Mirror 1.1 | 0 | 0% | 4 |
| zyx.nano.Ant 1.1 | 0 | 0% | 3 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 265 rounds): 200737 melee ticks, 112826 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 113 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 113 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 64021 sent, 57372 reached their opponent, 8414 virtual hits (14.7% of those reached).

## Melee bench: F42

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 250 over 8 battles (31.3 per battle, most in one battle 37). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.6 | 92.5 | 202 / 280 | 1.68 | 21.0% | 49476 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 21.0% | 202 |
| wompi.Wallaby 5.1 | 2.1 | 15.0% | 33 |
| maribo.mini.MiniQuester 0.1 | 3.4 | 13.4% | 17 |
| ara.Shera 0.88 | 3.5 | 13.5% | 28 |
| amz.NanoClone 1.41 | 5.0 | 8.5% | 0 |
| dsw.StaticD 1.0 | 6.4 | 6.9% | 0 |
| maribo.IotaCT 1.1 | 7.1 | 6.3% | 0 |
| mme.NikeEnhanced 2.0 | 8.4 | 5.2% | 0 |
| stelo.MirrorMicro 1.0 | 8.4 | 5.6% | 0 |
| de.simpleworks.robocode.bots.swiBot 1.1 | 9.8 | 4.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.0 | 92.7 | 24 / 35 | 6400 |
| 2 | 1 | 72.4 | 94.0 | 27 / 35 | 6192 |
| 3 | 1 | 73.1 | 96.5 | 30 / 35 | 6494 |
| 4 | 1 | 70.7 | 92.1 | 23 / 35 | 5857 |
| 5 | 1 | 71.1 | 91.1 | 24 / 35 | 6067 |
| 6 | 1 | 71.4 | 90.8 | 23 / 35 | 6381 |
| 7 | 1 | 70.8 | 89.2 | 25 / 35 | 5999 |
| 8 | 1 | 71.7 | 93.3 | 26 / 35 | 6086 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| wompi.Wallaby 5.1 | 115 | 92% |
| maribo.mini.MiniQuester 0.1 | 61 | 97% |
| ara.Shera 0.88 | 43 | 74% |
| dsw.StaticD 1.0 | 4 | 100% |
| amz.NanoClone 1.41 | 1 | 100% |

Hadur died in 78 of 280 rounds, at a mean tick of 932. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| ara.Shera 0.88 | 30 | 38% | 76 |
| wompi.Wallaby 5.1 | 24 | 31% | 112 |
| maribo.mini.MiniQuester 0.1 | 19 | 24% | 75 |
| amz.NanoClone 1.41 | 2 | 3% | 3 |
| stelo.MirrorMicro 1.0 | 2 | 3% | 2 |
| dsw.StaticD 1.0 | 1 | 1% | 9 |
| mme.NikeEnhanced 2.0 | 0 | 0% | 2 |
| de.simpleworks.robocode.bots.swiBot 1.1 | 0 | 0% | 1 |

Posture (Hadur's M records, 265 rounds): 213639 melee ticks, 68066 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 33 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 33 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 65803 sent, 59370 reached their opponent, 11100 virtual hits (18.7% of those reached).

## Melee bench: F43

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 227 over 8 battles (28.4 per battle, most in one battle 38). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.7 | 82.6 | 87 / 280 | 2.56 | 17.1% | 35807 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| jk.melee.Neuromancer 7.12 | 1.0 | 20.1% | 156 |
| hadur117.Hadur 3.27bb | 2.0 | 17.1% | 87 |
| brainfade.melee.Dusk 0.44 | 3.4 | 12.6% | 24 |
| dummy.micro.Sparrow 2.5 | 3.9 | 11.6% | 7 |
| wcsv.melee.EngineerMelee 0.1 | 5.0 | 10.5% | 2 |
| Krabb.akim2.Akim2 1.1b | 5.8 | 9.3% | 2 |
| jab.DiamondStealer 5 | 7.5 | 7.5% | 0 |
| mz.NanoGod 2.02 | 7.5 | 7.5% | 2 |
| cvt.Firsty 1.0 | 9.0 | 3.5% | 0 |
| sample.SittingDuck 1.0 | 10.0 | 0.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 67.6 | 81.9 | 11 / 35 | 4388 |
| 2 | 2 | 67.2 | 79.0 | 12 / 35 | 4426 |
| 3 | 2 | 66.3 | 79.0 | 7 / 35 | 4499 |
| 4 | 2 | 68.8 | 86.3 | 13 / 35 | 4583 |
| 5 | 2 | 67.2 | 80.3 | 10 / 35 | 4508 |
| 6 | 2 | 68.3 | 84.4 | 12 / 35 | 4324 |
| 7 | 2 | 67.1 | 82.9 | 7 / 35 | 4373 |
| 8 | 2 | 69.3 | 87.0 | 15 / 35 | 4706 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| jk.melee.Neuromancer 7.12 | 115 | 46% |
| brainfade.melee.Dusk 0.44 | 27 | 63% |
| dummy.micro.Sparrow 2.5 | 13 | 77% |
| wcsv.melee.EngineerMelee 0.1 | 4 | 100% |
| Krabb.akim2.Akim2 1.1b | 2 | 50% |
| mz.NanoGod 2.02 | 2 | 50% |
| jab.DiamondStealer 5 | 1 | 100% |

Hadur died in 193 of 280 rounds, at a mean tick of 1354. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| jk.melee.Neuromancer 7.12 | 101 | 52% | 156 |
| brainfade.melee.Dusk 0.44 | 36 | 19% | 56 |
| dummy.micro.Sparrow 2.5 | 25 | 13% | 32 |
| wcsv.melee.EngineerMelee 0.1 | 19 | 10% | 23 |
| Krabb.akim2.Akim2 1.1b | 7 | 4% | 7 |
| mz.NanoGod 2.02 | 5 | 3% | 6 |

Posture (Hadur's M records, 268 rounds): 210442 melee ticks, 185411 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 32 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (268 rounds): longest scan gap while four or more were alive 32 ticks (268 rounds over 8); rounds whose longest gap at any count was over 8: 268; robots dropped as dead without a death event: 0.

Targeting waves (268 rounds): 64252 sent, 57523 reached their opponent, 8977 virtual hits (15.6% of those reached).

## Melee bench: F44

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 295 over 8 battles (36.9 per battle, most in one battle 42). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.2 | 93.5 | 210 / 280 | 1.58 | 21.6% | 50028 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 21.6% | 210 |
| tzu.TheArtOfWar 1.2 | 2.5 | 14.3% | 19 |
| stelo.Liblix 0.3.1 | 2.5 | 15.0% | 44 |
| jwirde.Gort 2.0 | 4.4 | 9.4% | 4 |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 4.6 | 9.3% | 1 |
| disan.Chair 2.2.0 | 6.5 | 7.6% | 1 |
| stf.PanzerGeneral 0.1 | 7.3 | 7.0% | 1 |
| wompi.Quokka 1.6 | 7.5 | 6.8% | 1 |
| amk.jointstrike.JointStrike 0.2 | 9.3 | 4.6% | 0 |
| sample.Crazy 1.0 | 9.5 | 4.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.7 | 93.3 | 26 / 35 | 5843 |
| 2 | 1 | 70.8 | 89.5 | 22 / 35 | 6162 |
| 3 | 1 | 73.2 | 95.9 | 30 / 35 | 6555 |
| 4 | 1 | 72.1 | 93.3 | 25 / 35 | 6043 |
| 5 | 1 | 70.5 | 90.2 | 21 / 35 | 5596 |
| 6 | 1 | 72.7 | 93.3 | 27 / 35 | 6634 |
| 7 | 1 | 73.4 | 96.2 | 29 / 35 | 6748 |
| 8 | 1 | 73.3 | 96.5 | 30 / 35 | 6447 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| stelo.Liblix 0.3.1 | 101 | 81% |
| tzu.TheArtOfWar 1.2 | 92 | 91% |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 20 | 95% |
| jwirde.Gort 2.0 | 12 | 100% |
| disan.Chair 2.2.0 | 6 | 100% |
| stf.PanzerGeneral 0.1 | 2 | 100% |
| amk.jointstrike.JointStrike 0.2 | 2 | 100% |
| sample.Crazy 1.0 | 2 | 100% |
| wompi.Quokka 1.6 | 1 | 100% |

Hadur died in 71 of 280 rounds, at a mean tick of 888. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| stelo.Liblix 0.3.1 | 31 | 44% | 127 |
| tzu.TheArtOfWar 1.2 | 21 | 30% | 87 |
| jwirde.Gort 2.0 | 6 | 8% | 27 |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 5 | 7% | 20 |
| wompi.Quokka 1.6 | 3 | 4% | 5 |
| disan.Chair 2.2.0 | 3 | 4% | 3 |
| stf.PanzerGeneral 0.1 | 1 | 1% | 6 |
| amk.jointstrike.JointStrike 0.2 | 0 | 0% | 3 |
| sample.Crazy 1.0 | 0 | 0% | 2 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 266 rounds): 198165 melee ticks, 70108 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 58 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 58 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 66439 sent, 60017 reached their opponent, 12137 virtual hits (20.2% of those reached).

## Melee bench: F45

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 298 over 8 battles (37.3 per battle, most in one battle 45). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.4 | 89.4 | 161 / 280 | 1.95 | 20.4% | 46551 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 20.4% | 161 |
| jje.BagPuss 1.2 | 2.6 | 12.3% | 12 |
| eem.IWillFireNoBullet v2.8 | 3.4 | 11.5% | 76 |
| myl.nano.Graviton 1.10 | 4.0 | 11.0% | 7 |
| sul.Lunar 1.1 | 4.1 | 10.9% | 13 |
| hvilela.HVilela 0.9 | 6.8 | 8.4% | 0 |
| fm.claire 1.7 | 6.9 | 8.4% | 1 |
| pez.mini.ChironexFleckeri 0.5 | 7.3 | 7.9% | 7 |
| wit.Deep7 2.0 | 9.1 | 5.2% | 3 |
| abud.ThirdRobo 1.0 | 9.9 | 4.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.8 | 87.3 | 19 / 35 | 5655 |
| 2 | 1 | 71.7 | 94.3 | 23 / 35 | 5933 |
| 3 | 1 | 69.2 | 87.0 | 17 / 35 | 5585 |
| 4 | 1 | 70.9 | 91.4 | 23 / 35 | 5782 |
| 5 | 1 | 70.6 | 88.6 | 18 / 35 | 6075 |
| 6 | 1 | 70.3 | 87.9 | 22 / 35 | 5632 |
| 7 | 1 | 70.1 | 87.9 | 19 / 35 | 5762 |
| 8 | 1 | 71.0 | 91.1 | 20 / 35 | 6127 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.IWillFireNoBullet v2.8 | 96 | 56% |
| jje.BagPuss 1.2 | 33 | 82% |
| sul.Lunar 1.1 | 32 | 88% |
| myl.nano.Graviton 1.10 | 30 | 93% |
| pez.mini.ChironexFleckeri 0.5 | 14 | 71% |
| wit.Deep7 2.0 | 9 | 89% |
| fm.claire 1.7 | 5 | 80% |
| hvilela.HVilela 0.9 | 2 | 100% |

Hadur died in 119 of 280 rounds, at a mean tick of 1590. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.IWillFireNoBullet v2.8 | 51 | 43% | 0 |
| jje.BagPuss 1.2 | 24 | 20% | 98 |
| sul.Lunar 1.1 | 9 | 8% | 61 |
| fm.claire 1.7 | 9 | 8% | 23 |
| pez.mini.ChironexFleckeri 0.5 | 9 | 8% | 21 |
| myl.nano.Graviton 1.10 | 8 | 7% | 42 |
| hvilela.HVilela 0.9 | 5 | 4% | 20 |
| wit.Deep7 2.0 | 4 | 3% | 11 |
| abud.ThirdRobo 1.0 | 0 | 0% | 3 |

Posture (Hadur's M records, 264 rounds): 257703 melee ticks, 114600 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 81 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 81 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 77607 sent, 71359 reached their opponent, 10148 virtual hits (14.2% of those reached).

## Melee bench: F46

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 236 over 8 battles (29.5 per battle, most in one battle 50). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.4 | 85.1 | 116 / 280 | 2.34 | 17.5% | 36520 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.9 | 17.5% | 116 |
| rsalesc.melee.Medina 0.4.5 | 2.0 | 16.5% | 92 |
| kc.mini.Mirage 0.2 | 2.1 | 16.3% | 59 |
| mz.MicroSheep 1.0 | 4.4 | 10.5% | 4 |
| cx.Princess 1.0 | 5.0 | 9.7% | 8 |
| sadoner.killer 0.2 | 5.6 | 9.3% | 1 |
| arthord.NanoSatanMelee Beta | 7.0 | 6.9% | 0 |
| jeremyreeder.collective.Prophet 5 | 8.0 | 5.7% | 0 |
| kurios.DOSexe .9a | 9.0 | 4.8% | 0 |
| mbro.Detektor3 0.1.1 | 10.0 | 2.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 3 | 64.8 | 76.5 | 15 / 35 | 4158 |
| 2 | 1 | 69.3 | 91.7 | 21 / 35 | 4636 |
| 3 | 2 | 67.3 | 84.4 | 12 / 35 | 4670 |
| 4 | 1 | 67.4 | 84.8 | 13 / 35 | 4558 |
| 5 | 3 | 66.4 | 81.0 | 11 / 35 | 4433 |
| 6 | 1 | 68.1 | 89.5 | 14 / 35 | 4725 |
| 7 | 3 | 66.7 | 82.2 | 12 / 35 | 4578 |
| 8 | 1 | 69.0 | 90.8 | 18 / 35 | 4762 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kc.mini.Mirage 0.2 | 89 | 67% |
| rsalesc.melee.Medina 0.4.5 | 64 | 59% |
| mz.MicroSheep 1.0 | 10 | 90% |
| cx.Princess 1.0 | 10 | 50% |
| sadoner.killer 0.2 | 3 | 100% |
| arthord.NanoSatanMelee Beta | 1 | 100% |

Hadur died in 164 of 280 rounds, at a mean tick of 896. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kc.mini.Mirage 0.2 | 66 | 40% | 124 |
| rsalesc.melee.Medina 0.4.5 | 55 | 34% | 95 |
| cx.Princess 1.0 | 13 | 8% | 17 |
| sadoner.killer 0.2 | 13 | 8% | 15 |
| mz.MicroSheep 1.0 | 7 | 4% | 18 |
| arthord.NanoSatanMelee Beta | 5 | 3% | 6 |
| kurios.DOSexe .9a | 3 | 2% | 3 |
| jeremyreeder.collective.Prophet 5 | 2 | 1% | 2 |

Posture (Hadur's M records, 267 rounds): 195101 melee ticks, 109963 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 72 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 72 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 55980 sent, 49289 reached their opponent, 7027 virtual hits (14.3% of those reached).

