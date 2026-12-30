# Bench suite: melee-census-317.txt

## Melee bench: F01

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 303 over 8 battles (37.9 per battle, most in one battle 46). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.7 | 89.3 | 158 / 280 | 1.96 | 19.2% | 45101 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 19.2% | 158 |
| voidious.Diamond 1.8.28 | 2.0 | 18.0% | 97 |
| sgp.JollyNinja 3.53 | 3.4 | 11.5% | 17 |
| simonton.nano.WeekendObsession_Melee 1.0 | 3.9 | 10.9% | 2 |
| lorneswork.Predator 1.0 | 5.0 | 10.0% | 1 |
| mz.MicroGodMelee 1 | 5.8 | 9.8% | 4 |
| adt.Ar2 1.0 | 7.1 | 7.7% | 1 |
| kawigi.sbf.FloodSonnet 0.9 | 8.1 | 5.4% | 0 |
| skm.butterfly 1.0 | 8.8 | 4.6% | 0 |
| mym.EdgeStalker 1.0 | 10.0 | 2.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.5 | 90.8 | 18 / 35 | 6160 |
| 2 | 1 | 70.3 | 90.8 | 22 / 35 | 5929 |
| 3 | 1 | 67.8 | 83.2 | 17 / 35 | 5397 |
| 4 | 1 | 70.1 | 92.7 | 21 / 35 | 5412 |
| 5 | 1 | 69.2 | 90.8 | 18 / 35 | 5144 |
| 6 | 1 | 69.9 | 88.9 | 22 / 35 | 5523 |
| 7 | 1 | 70.2 | 90.2 | 22 / 35 | 5666 |
| 8 | 1 | 69.6 | 87.3 | 18 / 35 | 5870 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| voidious.Diamond 1.8.28 | 166 | 64% |
| sgp.JollyNinja 3.53 | 26 | 77% |
| mz.MicroGodMelee 1 | 20 | 85% |
| lorneswork.Predator 1.0 | 8 | 100% |
| simonton.nano.WeekendObsession_Melee 1.0 | 6 | 83% |
| adt.Ar2 1.0 | 1 | 100% |

Hadur died in 123 of 280 rounds, at a mean tick of 1327. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| voidious.Diamond 1.8.28 | 70 | 57% | 184 |
| sgp.JollyNinja 3.53 | 19 | 15% | 28 |
| simonton.nano.WeekendObsession_Melee 1.0 | 13 | 11% | 19 |
| lorneswork.Predator 1.0 | 11 | 9% | 20 |
| mz.MicroGodMelee 1 | 5 | 4% | 22 |
| adt.Ar2 1.0 | 3 | 2% | 3 |
| skm.butterfly 1.0 | 2 | 2% | 2 |
| mym.EdgeStalker 1.0 | 0 | 0% | 1 |
| kawigi.sbf.FloodSonnet 0.9 | 0 | 0% | 1 |

Posture (Hadur's M records, 265 rounds): 183545 melee ticks, 337348 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 64 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 64 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 1.

Targeting waves (265 rounds): 57470 sent, 50951 reached their opponent, 9646 virtual hits (18.9% of those reached).

## Melee bench: F02

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 369 over 8 battles (46.1 per battle, most in one battle 54). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.9 | 88.4 | 169 / 280 | 2.05 | 19.7% | 43600 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 19.7% | 169 |
| pulsar.PulsarMax 0.8.9 | 2.4 | 14.5% | 50 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 2.6 | 13.6% | 33 |
| lrem.micro.SpikeSoldier 0.4 | 4.4 | 10.6% | 2 |
| com.cohesiva.robocode.ManOwaR 1.0 | 4.8 | 10.1% | 10 |
| fnc.bandit.Bandit 5.2.0 | 6.8 | 7.9% | 0 |
| Noran.BitchingElk 0.054 | 7.0 | 7.7% | 8 |
| sch.Simone 0.3d | 7.1 | 7.4% | 6 |
| stelo.PatternRobot 1.0 | 9.4 | 4.6% | 2 |
| fullsail.SweetTea 1.1 | 9.6 | 3.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.3 | 90.2 | 24 / 35 | 5333 |
| 2 | 1 | 69.4 | 88.3 | 21 / 35 | 5090 |
| 3 | 1 | 70.7 | 92.7 | 20 / 35 | 5472 |
| 4 | 1 | 70.3 | 89.8 | 23 / 35 | 5515 |
| 5 | 1 | 68.7 | 85.7 | 19 / 35 | 5317 |
| 6 | 1 | 69.0 | 84.4 | 20 / 35 | 5348 |
| 7 | 1 | 70.5 | 88.6 | 22 / 35 | 5738 |
| 8 | 1 | 70.4 | 87.3 | 20 / 35 | 5787 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| pulsar.PulsarMax 0.8.9 | 80 | 78% |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 57 | 74% |
| com.cohesiva.robocode.ManOwaR 1.0 | 26 | 85% |
| Noran.BitchingElk 0.054 | 16 | 81% |
| sch.Simone 0.3d | 15 | 100% |
| lrem.micro.SpikeSoldier 0.4 | 12 | 92% |
| fnc.bandit.Bandit 5.2.0 | 3 | 100% |
| fullsail.SweetTea 1.1 | 1 | 100% |

Hadur died in 114 of 280 rounds, at a mean tick of 912. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pulsar.PulsarMax 0.8.9 | 43 | 38% | 94 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 24 | 21% | 74 |
| lrem.micro.SpikeSoldier 0.4 | 21 | 18% | 33 |
| com.cohesiva.robocode.ManOwaR 1.0 | 11 | 10% | 34 |
| sch.Simone 0.3d | 9 | 8% | 19 |
| Noran.BitchingElk 0.054 | 4 | 4% | 15 |
| fnc.bandit.Bandit 5.2.0 | 2 | 2% | 9 |
| stelo.PatternRobot 1.0 | 0 | 0% | 1 |
| fullsail.SweetTea 1.1 | 0 | 0% | 1 |

Posture (Hadur's M records, 266 rounds): 220032 melee ticks, 67698 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 47 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 47 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 75875 sent, 69469 reached their opponent, 11209 virtual hits (16.1% of those reached).

## Melee bench: F03

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 271 over 8 battles (33.9 per battle, most in one battle 46). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.2 | 95.0 | 241 / 280 | 1.45 | 21.8% | 54903 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 21.8% | 241 |
| radnor.DoctorBob 1.42 | 2.4 | 13.4% | 16 |
| kawigi.nano.Lib 1.0 | 3.1 | 12.5% | 9 |
| vuen.Cake 2.51 | 3.5 | 12.3% | 11 |
| urdos.URDOS 1.3 | 5.0 | 9.5% | 3 |
| adt.Ar1 2.1 | 6.3 | 7.4% | 0 |
| oa.weak.FlyMk1 0.1 | 7.1 | 6.7% | 1 |
| ghent.ArthurPanzergon 1.0.0 | 7.6 | 6.2% | 0 |
| bwbaugh.nano.Tirunculus 0.0.0a | 9.5 | 5.0% | 0 |
| de.simpleworks.robocode.bots.swiBot 1.0 | 9.5 | 5.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.6 | 96.5 | 29 / 35 | 7014 |
| 2 | 1 | 72.2 | 94.9 | 29 / 35 | 6898 |
| 3 | 1 | 72.3 | 95.2 | 32 / 35 | 6760 |
| 4 | 1 | 72.8 | 96.2 | 31 / 35 | 7139 |
| 5 | 1 | 72.4 | 96.8 | 30 / 35 | 6668 |
| 6 | 1 | 69.8 | 87.6 | 25 / 35 | 6278 |
| 7 | 1 | 72.7 | 95.9 | 32 / 35 | 6892 |
| 8 | 1 | 73.1 | 97.1 | 33 / 35 | 7254 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| vuen.Cake 2.51 | 107 | 94% |
| radnor.DoctorBob 1.42 | 72 | 97% |
| kawigi.nano.Lib 1.0 | 57 | 96% |
| adt.Ar1 2.1 | 5 | 100% |
| oa.weak.FlyMk1 0.1 | 4 | 100% |
| urdos.URDOS 1.3 | 4 | 100% |
| ghent.ArthurPanzergon 1.0.0 | 2 | 100% |

Hadur died in 40 of 280 rounds, at a mean tick of 690. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| radnor.DoctorBob 1.42 | 14 | 35% | 81 |
| vuen.Cake 2.51 | 8 | 20% | 113 |
| kawigi.nano.Lib 1.0 | 5 | 13% | 40 |
| urdos.URDOS 1.3 | 4 | 10% | 18 |
| bwbaugh.nano.Tirunculus 0.0.0a | 3 | 8% | 4 |
| ghent.ArthurPanzergon 1.0.0 | 2 | 5% | 4 |
| oa.weak.FlyMk1 0.1 | 1 | 3% | 11 |
| adt.Ar1 2.1 | 1 | 3% | 4 |
| de.simpleworks.robocode.bots.swiBot 1.0 | 1 | 3% | 2 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 264 rounds): 165278 melee ticks, 53834 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 55 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 55 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 49458 sent, 43006 reached their opponent, 10550 virtual hits (24.5% of those reached).

## Melee bench: F04

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 226 over 8 battles (28.3 per battle, most in one battle 38). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.8 | 87.6 | 78 / 280 | 2.11 | 18.8% | 48729 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 21.9% | 188 |
| hadur117.Hadur 3.27bb | 2.0 | 18.8% | 78 |
| apc.LeeroyJenkins2 1.0 | 3.0 | 13.2% | 11 |
| TNT.TNT 0.99.1 | 4.0 | 11.1% | 5 |
| josago.Jorgito 0.16 | 5.1 | 9.3% | 1 |
| css.Delitioner 0.11 | 6.1 | 7.1% | 0 |
| tj.zombie1n 1.0.1 | 7.0 | 6.0% | 0 |
| rampancy.Durandal 2.1d | 7.8 | 5.4% | 0 |
| spin.Bugstard 0.012b | 9.3 | 3.7% | 0 |
| sp.Nanos.Ember 1.1 | 9.8 | 3.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 68.7 | 86.7 | 6 / 35 | 5632 |
| 2 | 2 | 70.4 | 87.6 | 13 / 35 | 6281 |
| 3 | 2 | 70.4 | 88.6 | 12 / 35 | 6224 |
| 4 | 2 | 69.9 | 86.3 | 7 / 35 | 6599 |
| 5 | 2 | 69.0 | 84.8 | 9 / 35 | 5946 |
| 6 | 2 | 70.3 | 89.8 | 12 / 35 | 5916 |
| 7 | 2 | 70.0 | 88.3 | 11 / 35 | 5996 |
| 8 | 2 | 69.8 | 88.9 | 8 / 35 | 6135 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 182 | 26% |
| apc.LeeroyJenkins2 1.0 | 17 | 82% |
| TNT.TNT 0.99.1 | 14 | 86% |
| josago.Jorgito 0.16 | 4 | 75% |
| tj.zombie1n 1.0.1 | 1 | 100% |
| css.Delitioner 0.11 | 1 | 100% |

Hadur died in 205 of 280 rounds, at a mean tick of 2231. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 150 | 73% | 201 |
| apc.LeeroyJenkins2 1.0 | 27 | 13% | 38 |
| TNT.TNT 0.99.1 | 12 | 6% | 24 |
| josago.Jorgito 0.16 | 10 | 5% | 12 |
| css.Delitioner 0.11 | 1 | 0% | 2 |
| tj.zombie1n 1.0.1 | 1 | 0% | 1 |
| sp.Nanos.Ember 1.1 | 1 | 0% | 1 |
| rampancy.Durandal 2.1d | 1 | 0% | 1 |
2 death(s) with no robot to name.

Posture (Hadur's M records, 266 rounds): 250835 melee ticks, 389139 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 95 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 95 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 74695 sent, 68324 reached their opponent, 9704 virtual hits (14.2% of those reached).

## Melee bench: F05

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 257 over 8 battles (32.1 per battle, most in one battle 40). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 64.8 | 78.0 | 56 / 280 | 2.98 | 15.6% | 33959 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| cb.fire.Firestarter 2.0f | 1.1 | 17.9% | 124 |
| justin.DemonicRage 3.4 | 2.0 | 17.0% | 76 |
| hadur117.Hadur 3.27bb | 2.9 | 15.6% | 56 |
| wompi.Numbat 2.1 | 4.0 | 12.5% | 18 |
| ms.Ares 0.19 | 5.5 | 9.1% | 1 |
| axeBots.HataMoto 3.09 | 5.5 | 8.9% | 6 |
| supersample.SuperBoxBot 1.0 | 7.3 | 5.8% | 0 |
| davidalves.net.DuelistMicroMelee 1.4 | 8.0 | 5.1% | 0 |
| Queens_teamrobot.UltraRazor 1.0 | 9.4 | 4.2% | 0 |
| GarmBox.Oranges 1.0 | 9.4 | 4.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 3 | 64.0 | 75.9 | 4 / 35 | 4154 |
| 2 | 3 | 62.8 | 72.1 | 6 / 35 | 4184 |
| 3 | 3 | 66.1 | 78.7 | 9 / 35 | 4689 |
| 4 | 3 | 64.9 | 79.4 | 8 / 35 | 3930 |
| 5 | 3 | 66.1 | 80.3 | 9 / 35 | 4460 |
| 6 | 2 | 65.6 | 81.3 | 9 / 35 | 4088 |
| 7 | 3 | 64.7 | 79.4 | 5 / 35 | 4092 |
| 8 | 3 | 64.5 | 77.1 | 6 / 35 | 4362 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| justin.DemonicRage 3.4 | 57 | 39% |
| cb.fire.Firestarter 2.0f | 53 | 32% |
| wompi.Numbat 2.1 | 21 | 67% |
| axeBots.HataMoto 3.09 | 3 | 33% |
| supersample.SuperBoxBot 1.0 | 1 | 100% |
| ms.Ares 0.19 | 1 | 100% |

Hadur died in 225 of 280 rounds, at a mean tick of 1025. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| justin.DemonicRage 3.4 | 79 | 35% | 101 |
| cb.fire.Firestarter 2.0f | 73 | 32% | 93 |
| wompi.Numbat 2.1 | 35 | 16% | 45 |
| axeBots.HataMoto 3.09 | 19 | 8% | 21 |
| ms.Ares 0.19 | 9 | 4% | 10 |
| davidalves.net.DuelistMicroMelee 1.4 | 3 | 1% | 4 |
| GarmBox.Oranges 1.0 | 3 | 1% | 3 |
| supersample.SuperBoxBot 1.0 | 3 | 1% | 3 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 267 rounds): 195643 melee ticks, 109979 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 82 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 82 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 59207 sent, 52483 reached their opponent, 8204 virtual hits (15.6% of those reached).

## Melee bench: F06

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 332 over 8 battles (41.5 per battle, most in one battle 50). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.8 | 93.5 | 204 / 280 | 1.58 | 21.1% | 47127 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 21.1% | 204 |
| jekl.StoneGhost 0.7 | 2.3 | 14.1% | 18 |
| origin.SleepSiphon 1.7b | 3.3 | 13.1% | 30 |
| pe.minimelee.SandboxMiniMelee 1.1 | 3.5 | 12.3% | 17 |
| mld.Wisdom 1.0 | 5.0 | 10.2% | 4 |
| gg.Wolverine 2.0 | 6.0 | 8.7% | 3 |
| ers.nano.hawk.HawkLA 3.0m | 7.3 | 6.8% | 4 |
| spinnercat.Omen 1.0 | 8.3 | 5.9% | 0 |
| DBall.NUKE 0.1 | 8.5 | 5.3% | 1 |
| sample.Fire 1.0 | 10.0 | 2.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.7 | 94.0 | 26 / 35 | 5684 |
| 2 | 1 | 72.0 | 95.2 | 25 / 35 | 6022 |
| 3 | 1 | 73.1 | 97.8 | 30 / 35 | 6183 |
| 4 | 1 | 70.6 | 89.8 | 22 / 35 | 5962 |
| 5 | 1 | 71.1 | 91.4 | 25 / 35 | 5563 |
| 6 | 1 | 71.7 | 93.3 | 25 / 35 | 5887 |
| 7 | 1 | 71.8 | 93.0 | 25 / 35 | 5991 |
| 8 | 1 | 72.0 | 93.7 | 26 / 35 | 5835 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| jekl.StoneGhost 0.7 | 81 | 94% |
| origin.SleepSiphon 1.7b | 72 | 88% |
| pe.minimelee.SandboxMiniMelee 1.1 | 51 | 80% |
| gg.Wolverine 2.0 | 10 | 90% |
| mld.Wisdom 1.0 | 8 | 88% |
| ers.nano.hawk.HawkLA 3.0m | 8 | 88% |
| DBall.NUKE 0.1 | 1 | 100% |

Hadur died in 78 of 280 rounds, at a mean tick of 923. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pe.minimelee.SandboxMiniMelee 1.1 | 22 | 28% | 64 |
| origin.SleepSiphon 1.7b | 21 | 27% | 86 |
| jekl.StoneGhost 0.7 | 20 | 26% | 66 |
| mld.Wisdom 1.0 | 6 | 8% | 19 |
| gg.Wolverine 2.0 | 4 | 5% | 15 |
| ers.nano.hawk.HawkLA 3.0m | 2 | 3% | 16 |
| DBall.NUKE 0.1 | 1 | 1% | 8 |
| spinnercat.Omen 1.0 | 1 | 1% | 4 |
| sample.Fire 1.0 | 0 | 0% | 2 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 264 rounds): 192010 melee ticks, 67830 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 33 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 33 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 58422 sent, 51928 reached their opponent, 10784 virtual hits (20.8% of those reached).

## Melee bench: F07

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 212 over 8 battles (26.5 per battle, most in one battle 30). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.0 | 95.4 | 197 / 280 | 1.42 | 22.3% | 57807 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 22.3% | 197 |
| rsalesc.melee.Monk 0.3.6c | 2.1 | 16.4% | 36 |
| rtk.Tachikoma 1.0 | 2.9 | 15.6% | 30 |
| oog.melee.CapuletDroid 1.1 | 4.4 | 11.2% | 7 |
| franzor.Lizt 1.3.1 | 4.6 | 10.6% | 10 |
| lrem.micro.MoggFanatic 0.2 | 6.4 | 7.9% | 0 |
| exauge.GateKeeper 1.1.121g | 6.6 | 7.6% | 0 |
| skm.PateranBotlock2 1.0 | 8.0 | 4.4% | 0 |
| sample.Target 1.0 | 9.0 | 2.3% | 0 |
| drd.Dreadknoght 0.9 | 10.0 | 1.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.5 | 94.9 | 22 / 35 | 6939 |
| 2 | 1 | 73.6 | 93.7 | 20 / 35 | 7422 |
| 3 | 1 | 74.1 | 95.6 | 26 / 35 | 7105 |
| 4 | 1 | 75.0 | 97.1 | 28 / 35 | 7557 |
| 5 | 1 | 73.4 | 94.9 | 22 / 35 | 6874 |
| 6 | 1 | 74.4 | 95.2 | 27 / 35 | 7480 |
| 7 | 1 | 74.2 | 95.2 | 26 / 35 | 7335 |
| 8 | 1 | 73.7 | 96.2 | 26 / 35 | 7095 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rtk.Tachikoma 1.0 | 117 | 80% |
| rsalesc.melee.Monk 0.3.6c | 78 | 62% |
| oog.melee.CapuletDroid 1.1 | 36 | 92% |
| franzor.Lizt 1.3.1 | 29 | 72% |
| exauge.GateKeeper 1.1.121g | 1 | 100% |

Hadur died in 83 of 280 rounds, at a mean tick of 1471. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rsalesc.melee.Monk 0.3.6c | 34 | 41% | 103 |
| rtk.Tachikoma 1.0 | 30 | 36% | 122 |
| franzor.Lizt 1.3.1 | 10 | 12% | 4 |
| oog.melee.CapuletDroid 1.1 | 5 | 6% | 42 |
| exauge.GateKeeper 1.1.121g | 2 | 2% | 5 |
| lrem.micro.MoggFanatic 0.2 | 2 | 2% | 4 |

Posture (Hadur's M records, 265 rounds): 238762 melee ticks, 170914 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 40 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 40 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 69673 sent, 63324 reached their opponent, 12017 virtual hits (19.0% of those reached).

## Melee bench: F08

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 479 over 8 battles (59.9 per battle, most in one battle 65). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.5 | 92.5 | 206 / 280 | 1.68 | 20.5% | 42576 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 20.5% | 206 |
| tm.Yuugao 1.0 | 2.4 | 12.8% | 31 |
| shrub.Vapour v159 | 2.9 | 12.2% | 16 |
| Krabb.sliNk.Garm 0.9u | 4.0 | 10.8% | 15 |
| com.spp.robocode.MostlyHarmless 010 | 5.0 | 10.1% | 6 |
| jwst.DAD.DarkAndDarker 1.1 | 6.5 | 8.3% | 3 |
| m3thos.Eva00 1.1 | 6.5 | 8.5% | 0 |
| qualidafial.MajorDick 1.0.1 | 7.9 | 6.7% | 1 |
| SHAM.WOW 1.4 | 9.3 | 5.2% | 1 |
| zyx.nano.BacillusComma 1.0 | 9.6 | 4.9% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.8 | 87.9 | 21 / 35 | 4937 |
| 2 | 1 | 71.6 | 93.3 | 30 / 35 | 5585 |
| 3 | 1 | 70.2 | 92.4 | 24 / 35 | 5333 |
| 4 | 1 | 71.5 | 94.0 | 25 / 35 | 5796 |
| 5 | 1 | 69.8 | 90.8 | 28 / 35 | 5086 |
| 6 | 1 | 70.9 | 94.0 | 26 / 35 | 5324 |
| 7 | 1 | 70.2 | 92.1 | 24 / 35 | 5271 |
| 8 | 1 | 70.9 | 95.2 | 28 / 35 | 5244 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| tm.Yuugao 1.0 | 68 | 81% |
| shrub.Vapour v159 | 51 | 84% |
| Krabb.sliNk.Garm 0.9u | 41 | 90% |
| com.spp.robocode.MostlyHarmless 010 | 37 | 92% |
| jwst.DAD.DarkAndDarker 1.1 | 19 | 89% |
| m3thos.Eva00 1.1 | 14 | 100% |
| qualidafial.MajorDick 1.0.1 | 5 | 100% |

Hadur died in 74 of 280 rounds, at a mean tick of 844. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| tm.Yuugao 1.0 | 23 | 31% | 87 |
| shrub.Vapour v159 | 15 | 20% | 57 |
| Krabb.sliNk.Garm 0.9u | 15 | 20% | 48 |
| com.spp.robocode.MostlyHarmless 010 | 10 | 14% | 45 |
| jwst.DAD.DarkAndDarker 1.1 | 5 | 7% | 20 |
| m3thos.Eva00 1.1 | 4 | 5% | 14 |
| zyx.nano.BacillusComma 1.0 | 2 | 3% | 4 |
| SHAM.WOW 1.4 | 0 | 0% | 3 |
| qualidafial.MajorDick 1.0.1 | 0 | 0% | 2 |

Posture (Hadur's M records, 265 rounds): 196047 melee ticks, 62473 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 55 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 55 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 61668 sent, 55104 reached their opponent, 9525 virtual hits (17.3% of those reached).

## Melee bench: F09

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 324 over 8 battles (40.5 per battle, most in one battle 46). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 65.9 | 79.9 | 114 / 280 | 2.81 | 16.7% | 32739 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.4 | 16.7% | 114 |
| positive.Portia 1.26e | 1.8 | 16.2% | 100 |
| kc.micro.Figment 1.0 | 2.9 | 14.6% | 34 |
| pedersen.Grishnakh 1.0 | 4.9 | 10.0% | 13 |
| mc2.enemy.Original 0.9 | 5.1 | 9.7% | 14 |
| yagami.Tidus 0.11 | 5.1 | 10.1% | 2 |
| dft.Calliope 5.6 | 6.9 | 8.0% | 2 |
| step.nanoPri 1.0 | 8.4 | 5.8% | 1 |
| robar.nano.Assertive_Melee 0.2 | 8.9 | 4.9% | 0 |
| rdm.Dueler 0.4x | 9.8 | 4.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 64.7 | 77.1 | 12 / 35 | 4041 |
| 2 | 2 | 63.8 | 75.9 | 10 / 35 | 3919 |
| 3 | 2 | 65.2 | 77.8 | 12 / 35 | 4008 |
| 4 | 1 | 66.9 | 82.5 | 18 / 35 | 4036 |
| 5 | 1 | 67.5 | 83.8 | 18 / 35 | 4433 |
| 6 | 1 | 66.4 | 80.0 | 14 / 35 | 4302 |
| 7 | 1 | 65.3 | 79.0 | 14 / 35 | 3889 |
| 8 | 1 | 67.2 | 83.2 | 16 / 35 | 4111 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| positive.Portia 1.26e | 61 | 52% |
| kc.micro.Figment 1.0 | 59 | 85% |
| mc2.enemy.Original 0.9 | 13 | 77% |
| pedersen.Grishnakh 1.0 | 12 | 67% |
| yagami.Tidus 0.11 | 10 | 100% |
| dft.Calliope 5.6 | 2 | 100% |
| step.nanoPri 1.0 | 1 | 100% |

Hadur died in 166 of 280 rounds, at a mean tick of 821. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| positive.Portia 1.26e | 54 | 33% | 91 |
| kc.micro.Figment 1.0 | 36 | 22% | 83 |
| mc2.enemy.Original 0.9 | 29 | 17% | 37 |
| pedersen.Grishnakh 1.0 | 11 | 7% | 17 |
| dft.Calliope 5.6 | 11 | 7% | 15 |
| yagami.Tidus 0.11 | 9 | 5% | 19 |
| robar.nano.Assertive_Melee 0.2 | 9 | 5% | 9 |
| step.nanoPri 1.0 | 5 | 3% | 6 |
| rdm.Dueler 0.4x | 2 | 1% | 3 |

Posture (Hadur's M records, 268 rounds): 202289 melee ticks, 64014 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 61 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (268 rounds): longest scan gap while four or more were alive 61 ticks (268 rounds over 8); rounds whose longest gap at any count was over 8: 268; robots dropped as dead without a death event: 0.

Targeting waves (268 rounds): 63657 sent, 57474 reached their opponent, 8142 virtual hits (14.2% of those reached).

## Melee bench: F10

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 359 over 8 battles (44.9 per battle, most in one battle 51). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.7 | 95.4 | 235 / 280 | 1.42 | 21.1% | 47235 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 21.1% | 235 |
| DTF.Kludgy 1.2b | 2.3 | 13.9% | 22 |
| ne.Chimera 1.2 | 3.0 | 12.8% | 7 |
| ejb.Polaris 1.0.1 | 3.8 | 12.5% | 9 |
| vStar.RAFzilla 2.15 | 5.4 | 10.0% | 1 |
| tvv.micro.Antares 1.1.1 | 5.6 | 9.7% | 4 |
| kurios.DOSexe .9b | 7.6 | 5.6% | 1 |
| sam.Samspin 1.0 | 8.0 | 5.5% | 1 |
| Grystrion.RandomTrackerNOREV 1.0 | 8.6 | 4.9% | 0 |
| donjezza.Muncho 1.0 | 9.8 | 4.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.9 | 92.7 | 26 / 35 | 5792 |
| 2 | 1 | 71.6 | 95.6 | 29 / 35 | 6072 |
| 3 | 1 | 71.3 | 92.7 | 28 / 35 | 6164 |
| 4 | 1 | 73.1 | 100.0 | 35 / 35 | 6063 |
| 5 | 1 | 71.6 | 97.1 | 30 / 35 | 5573 |
| 6 | 1 | 72.8 | 97.1 | 31 / 35 | 6337 |
| 7 | 1 | 70.6 | 91.1 | 26 / 35 | 5574 |
| 8 | 1 | 71.7 | 96.5 | 30 / 35 | 5660 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| DTF.Kludgy 1.2b | 86 | 87% |
| ejb.Polaris 1.0.1 | 68 | 97% |
| ne.Chimera 1.2 | 50 | 94% |
| vStar.RAFzilla 2.15 | 28 | 100% |
| tvv.micro.Antares 1.1.1 | 13 | 92% |
| donjezza.Muncho 1.0 | 4 | 100% |
| kurios.DOSexe .9b | 2 | 100% |
| sam.Samspin 1.0 | 1 | 100% |

Hadur died in 46 of 280 rounds, at a mean tick of 738. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| DTF.Kludgy 1.2b | 22 | 48% | 92 |
| ne.Chimera 1.2 | 10 | 22% | 54 |
| ejb.Polaris 1.0.1 | 6 | 13% | 69 |
| vStar.RAFzilla 2.15 | 4 | 9% | 26 |
| kurios.DOSexe .9b | 2 | 4% | 10 |
| tvv.micro.Antares 1.1.1 | 1 | 2% | 17 |
| sam.Samspin 1.0 | 1 | 2% | 6 |
| donjezza.Muncho 1.0 | 0 | 0% | 4 |
| Grystrion.RandomTrackerNOREV 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 267 rounds): 182387 melee ticks, 75876 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 90 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 90 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 2.

Targeting waves (267 rounds): 59387 sent, 52856 reached their opponent, 9313 virtual hits (17.6% of those reached).

## Melee bench: F11

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 389 over 8 battles (48.6 per battle, most in one battle 55). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.9 | 85.6 | 126 / 280 | 2.30 | 17.7% | 34296 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.1 | 17.7% | 126 |
| rz.Aleph 0.34 | 1.9 | 16.1% | 76 |
| cx.mini.Nimrod 0.55 | 3.1 | 12.1% | 22 |
| djc.DynaBot 0.1.1 | 4.0 | 11.3% | 27 |
| rdt199.Warlord 0.73 | 5.8 | 9.2% | 14 |
| uji.YellohFellah 1.0 | 6.3 | 8.0% | 5 |
| br2.MobyDickBot 1.6 | 6.4 | 8.1% | 10 |
| KiraNL.Chupacabra 0.4 | 7.5 | 7.3% | 3 |
| jeremyreeder.Vincent 2011.12.09 | 9.1 | 5.4% | 0 |
| stelo.MirrorNano 1.3 | 9.9 | 4.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 67.5 | 85.1 | 18 / 35 | 4468 |
| 2 | 1 | 67.8 | 88.9 | 17 / 35 | 4198 |
| 3 | 1 | 65.8 | 83.2 | 15 / 35 | 3983 |
| 4 | 1 | 68.1 | 87.6 | 17 / 35 | 4752 |
| 5 | 1 | 66.8 | 84.8 | 18 / 35 | 4146 |
| 6 | 1 | 67.4 | 87.6 | 15 / 35 | 4479 |
| 7 | 2 | 65.8 | 83.5 | 11 / 35 | 4220 |
| 8 | 1 | 66.2 | 83.8 | 15 / 35 | 4050 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rz.Aleph 0.34 | 85 | 62% |
| djc.DynaBot 0.1.1 | 33 | 76% |
| cx.mini.Nimrod 0.55 | 27 | 70% |
| uji.YellohFellah 1.0 | 13 | 85% |
| br2.MobyDickBot 1.6 | 11 | 73% |
| rdt199.Warlord 0.73 | 11 | 55% |
| KiraNL.Chupacabra 0.4 | 4 | 100% |

Hadur died in 155 of 280 rounds, at a mean tick of 912. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rz.Aleph 0.34 | 62 | 40% | 113 |
| rdt199.Warlord 0.73 | 31 | 20% | 42 |
| cx.mini.Nimrod 0.55 | 25 | 16% | 46 |
| djc.DynaBot 0.1.1 | 16 | 10% | 37 |
| br2.MobyDickBot 1.6 | 7 | 5% | 12 |
| uji.YellohFellah 1.0 | 5 | 3% | 16 |
| KiraNL.Chupacabra 0.4 | 5 | 3% | 9 |
| stelo.MirrorNano 1.3 | 2 | 1% | 2 |
| jeremyreeder.Vincent 2011.12.09 | 1 | 1% | 3 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 267 rounds): 212521 melee ticks, 61842 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 40 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 40 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 66470 sent, 59711 reached their opponent, 7897 virtual hits (13.2% of those reached).

## Melee bench: F12

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 334 over 8 battles (41.8 per battle, most in one battle 48). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.3 | 87.8 | 164 / 280 | 2.10 | 18.7% | 35004 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 18.7% | 164 |
| bts.wiki.RipCurl 0.9b | 2.6 | 13.6% | 43 |
| darkcanuck.Leon 1.01 | 3.1 | 12.5% | 19 |
| nat.PallasHawk 1.0 | 3.3 | 13.3% | 40 |
| brainfade.melee.Genghis 0.36 | 5.1 | 10.1% | 10 |
| jrm.Test0 1.0 | 6.1 | 8.2% | 1 |
| cs.sheldor.Talon 1.1 | 7.3 | 7.0% | 0 |
| jp.Perpy 16.0 | 8.3 | 6.2% | 1 |
| stuff.Vlad 0.1 | 9.0 | 5.4% | 1 |
| jaybot.bots.Oddball 4.0 | 9.3 | 5.3% | 2 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.7 | 87.9 | 22 / 35 | 4416 |
| 2 | 1 | 67.6 | 87.0 | 16 / 35 | 4219 |
| 3 | 1 | 69.8 | 93.3 | 24 / 35 | 4446 |
| 4 | 1 | 67.5 | 85.7 | 18 / 35 | 4161 |
| 5 | 1 | 69.5 | 91.1 | 24 / 35 | 4487 |
| 6 | 1 | 66.5 | 81.6 | 19 / 35 | 4131 |
| 7 | 1 | 67.5 | 84.8 | 19 / 35 | 4411 |
| 8 | 1 | 69.5 | 91.1 | 22 / 35 | 4733 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| nat.PallasHawk 1.0 | 72 | 78% |
| darkcanuck.Leon 1.01 | 52 | 87% |
| bts.wiki.RipCurl 0.9b | 50 | 80% |
| brainfade.melee.Genghis 0.36 | 18 | 61% |
| jrm.Test0 1.0 | 6 | 100% |
| jaybot.bots.Oddball 4.0 | 4 | 50% |
| jp.Perpy 16.0 | 2 | 100% |
| cs.sheldor.Talon 1.1 | 2 | 100% |
| stuff.Vlad 0.1 | 1 | 0% |

Hadur died in 116 of 280 rounds, at a mean tick of 712. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| bts.wiki.RipCurl 0.9b | 33 | 28% | 69 |
| nat.PallasHawk 1.0 | 24 | 21% | 70 |
| brainfade.melee.Genghis 0.36 | 21 | 18% | 30 |
| darkcanuck.Leon 1.01 | 14 | 12% | 71 |
| jrm.Test0 1.0 | 8 | 7% | 13 |
| jp.Perpy 16.0 | 6 | 5% | 10 |
| cs.sheldor.Talon 1.1 | 4 | 3% | 8 |
| stuff.Vlad 0.1 | 4 | 3% | 5 |
| jaybot.bots.Oddball 4.0 | 2 | 2% | 4 |

Posture (Hadur's M records, 265 rounds): 170080 melee ticks, 52843 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 41 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 41 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 57064 sent, 50371 reached their opponent, 8134 virtual hits (16.1% of those reached).

## Melee bench: F13

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 291 over 8 battles (36.4 per battle, most in one battle 47). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.3 | 82.2 | 112 / 280 | 2.60 | 16.6% | 35280 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| ags.Glacier 0.2.11 | 1.5 | 17.0% | 52 |
| hadur117.Hadur 3.27bb | 2.1 | 16.6% | 112 |
| mn.Combat 3.25.0 | 2.4 | 15.9% | 87 |
| shinh.Entangled 0.3 | 4.4 | 11.8% | 18 |
| gh.micro.Gruweltje 0.7 | 4.6 | 11.5% | 12 |
| apc.Colossus2 0.17 | 6.1 | 8.1% | 0 |
| stelo.Wang 1.0 | 6.9 | 6.6% | 0 |
| maribo.FollowFire 1 | 8.5 | 4.7% | 0 |
| ayk.WallHugger 1.0 | 8.6 | 4.7% | 0 |
| sample.Tracker 1.0 | 9.9 | 3.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 65.5 | 79.7 | 16 / 35 | 4402 |
| 2 | 1 | 68.2 | 87.3 | 16 / 35 | 4829 |
| 3 | 3 | 65.4 | 79.7 | 11 / 35 | 4454 |
| 4 | 3 | 66.1 | 81.3 | 13 / 35 | 4388 |
| 5 | 1 | 67.5 | 84.1 | 18 / 35 | 4393 |
| 6 | 1 | 67.2 | 85.4 | 16 / 35 | 4372 |
| 7 | 3 | 65.6 | 79.4 | 12 / 35 | 4404 |
| 8 | 3 | 65.1 | 80.6 | 10 / 35 | 4038 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| ags.Glacier 0.2.11 | 74 | 73% |
| mn.Combat 3.25.0 | 48 | 69% |
| shinh.Entangled 0.3 | 21 | 76% |
| gh.micro.Gruweltje 0.7 | 8 | 63% |
| apc.Colossus2 0.17 | 3 | 100% |
| stelo.Wang 1.0 | 1 | 100% |

Hadur died in 169 of 280 rounds, at a mean tick of 792. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| ags.Glacier 0.2.11 | 58 | 34% | 104 |
| mn.Combat 3.25.0 | 45 | 27% | 88 |
| shinh.Entangled 0.3 | 32 | 19% | 47 |
| gh.micro.Gruweltje 0.7 | 18 | 11% | 22 |
| stelo.Wang 1.0 | 6 | 4% | 7 |
| maribo.FollowFire 1 | 5 | 3% | 5 |
| apc.Colossus2 0.17 | 3 | 2% | 6 |
| sample.Tracker 1.0 | 1 | 1% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 269 rounds): 191492 melee ticks, 73553 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 57 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (269 rounds): longest scan gap while four or more were alive 57 ticks (269 rounds over 8); rounds whose longest gap at any count was over 8: 269; robots dropped as dead without a death event: 0.

Targeting waves (269 rounds): 55596 sent, 48641 reached their opponent, 7418 virtual hits (15.3% of those reached).

## Melee bench: F14

hadur117.Hadur 3.27bb against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 264 over 8 battles (33.0 per battle, most in one battle 42). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.6 | 97.6 | 256 / 280 | 1.19 | 24.8% | 52215 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 24.8% | 256 |
| simonton.micro.Sprout 1.1.3 | 2.0 | 16.9% | 17 |
| sanyi.mikrobi.Roberto 1.0 | 3.3 | 11.2% | 2 |
| Lo_Ian.Gandalf_V4 4.0 | 3.9 | 11.0% | 2 |
| co.edu.usb.rc.LidisTron 1.0 | 5.3 | 9.8% | 0 |
| dmh.robocode.robot.RedDwarf 0.4 | 5.9 | 9.5% | 1 |
| sheldor.micro.PointInLineRRAL 1.0 | 6.8 | 8.6% | 2 |
| pa.Improved 1.0 | 8.0 | 6.5% | 0 |
| sample.TrackFire 1.0 | 9.0 | 1.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.3 | 99.6 | 34 / 35 | 6657 |
| 2 | 1 | 73.5 | 96.8 | 33 / 35 | 6412 |
| 3 | 1 | 73.6 | 98.2 | 32 / 35 | 6612 |
| 4 | 1 | 73.3 | 97.1 | 32 / 35 | 6356 |
| 5 | 1 | 74.0 | 100.0 | 35 / 35 | 6492 |
| 6 | 1 | 72.9 | 95.7 | 30 / 35 | 6289 |
| 7 | 1 | 73.6 | 95.7 | 30 / 35 | 6794 |
| 8 | 1 | 73.9 | 97.5 | 30 / 35 | 6603 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| simonton.micro.Sprout 1.1.3 | 171 | 95% |
| sanyi.mikrobi.Roberto 1.0 | 36 | 94% |
| sheldor.micro.PointInLineRRAL 1.0 | 27 | 93% |
| co.edu.usb.rc.LidisTron 1.0 | 11 | 100% |
| Lo_Ian.Gandalf_V4 4.0 | 9 | 89% |
| pa.Improved 1.0 | 9 | 100% |
| dmh.robocode.robot.RedDwarf 0.4 | 7 | 100% |

Hadur died in 24 of 280 rounds, at a mean tick of 746. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| simonton.micro.Sprout 1.1.3 | 14 | 58% | 151 |
| Lo_Ian.Gandalf_V4 4.0 | 4 | 17% | 14 |
| sanyi.mikrobi.Roberto 1.0 | 3 | 13% | 52 |
| sheldor.micro.PointInLineRRAL 1.0 | 2 | 8% | 31 |
| dmh.robocode.robot.RedDwarf 0.4 | 1 | 4% | 8 |
| co.edu.usb.rc.LidisTron 1.0 | 0 | 0% | 14 |
| pa.Improved 1.0 | 0 | 0% | 4 |

Posture (Hadur's M records, 264 rounds): 161494 melee ticks, 72618 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 41 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 41 ticks (263 rounds over 8); rounds whose longest gap at any count was over 8: 263; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 47026 sent, 41545 reached their opponent, 10463 virtual hits (25.2% of those reached).

## Melee bench: F15

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 367 over 8 battles (45.9 per battle, most in one battle 51). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.9 | 89.2 | 185 / 280 | 1.97 | 19.8% | 43292 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 19.8% | 185 |
| kawigi.micro.Shiz 1.1 | 2.6 | 13.4% | 15 |
| mld.DustBunny 3.8 | 2.8 | 13.6% | 17 |
| emp.Yngwie 1.11 | 3.8 | 12.1% | 39 |
| cb.nano.Insomnia 1.0 | 5.0 | 10.4% | 5 |
| kawigi.robot.Girl 1.2 | 5.9 | 9.1% | 20 |
| Grystrion.TrackerWO 1.0 | 7.4 | 6.4% | 0 |
| lambdaxy.TBot 0.1 | 7.6 | 6.3% | 0 |
| divineomega.TrialBot 0.003 | 9.5 | 4.4% | 0 |
| com.cgarias.rc.AdvancedTrackerII 1.0 | 9.5 | 4.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 67.2 | 82.2 | 14 / 35 | 4920 |
| 2 | 1 | 71.2 | 94.0 | 27 / 35 | 5392 |
| 3 | 1 | 70.9 | 93.3 | 23 / 35 | 5633 |
| 4 | 1 | 70.5 | 90.2 | 26 / 35 | 5639 |
| 5 | 1 | 71.6 | 92.1 | 27 / 35 | 5747 |
| 6 | 1 | 69.5 | 85.4 | 23 / 35 | 5662 |
| 7 | 1 | 69.2 | 86.7 | 22 / 35 | 5222 |
| 8 | 1 | 69.5 | 89.8 | 23 / 35 | 5077 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| emp.Yngwie 1.11 | 61 | 84% |
| kawigi.micro.Shiz 1.1 | 60 | 93% |
| mld.DustBunny 3.8 | 45 | 96% |
| kawigi.robot.Girl 1.2 | 19 | 63% |
| cb.nano.Insomnia 1.0 | 18 | 94% |
| Grystrion.TrackerWO 1.0 | 5 | 100% |
| divineomega.TrialBot 0.003 | 1 | 100% |

Hadur died in 96 of 280 rounds, at a mean tick of 883. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| emp.Yngwie 1.11 | 28 | 29% | 95 |
| kawigi.micro.Shiz 1.1 | 16 | 17% | 61 |
| cb.nano.Insomnia 1.0 | 16 | 17% | 22 |
| mld.DustBunny 3.8 | 15 | 16% | 59 |
| kawigi.robot.Girl 1.2 | 13 | 14% | 17 |
| divineomega.TrialBot 0.003 | 3 | 3% | 14 |
| lambdaxy.TBot 0.1 | 3 | 3% | 8 |
| Grystrion.TrackerWO 1.0 | 1 | 1% | 3 |
| com.cgarias.rc.AdvancedTrackerII 1.0 | 0 | 0% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 266 rounds): 213263 melee ticks, 68273 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 40 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 40 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 68482 sent, 62020 reached their opponent, 9535 virtual hits (15.4% of those reached).

## Melee bench: F16

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 326 over 8 battles (40.8 per battle, most in one battle 47). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.2 | 91.0 | 194 / 280 | 1.81 | 20.7% | 47202 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 20.7% | 194 |
| gh.Griezel 0.5.2 | 2.1 | 15.7% | 42 |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 2.9 | 13.5% | 7 |
| techdude.forest.FlamingForest 1.1 | 4.1 | 10.5% | 26 |
| bvh.fnr.Fenrir 0.36l | 5.3 | 9.4% | 3 |
| tvv.nano.Polaris 1.2 | 6.0 | 8.8% | 4 |
| stelo.IntrinsicVolatility 1.4 | 6.6 | 7.7% | 2 |
| repositorio.NanoStep 1.0 | 8.8 | 4.9% | 0 |
| divineomega.DivineBot 1.9.4.5 | 9.1 | 4.2% | 1 |
| asd.Cthulhu 1.3 | 9.1 | 4.7% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.6 | 93.7 | 27 / 35 | 6395 |
| 2 | 1 | 70.7 | 89.2 | 23 / 35 | 5831 |
| 3 | 1 | 72.3 | 94.6 | 26 / 35 | 6211 |
| 4 | 1 | 70.2 | 89.8 | 25 / 35 | 5459 |
| 5 | 1 | 68.8 | 86.3 | 17 / 35 | 5147 |
| 6 | 1 | 72.4 | 92.7 | 25 / 35 | 6524 |
| 7 | 1 | 70.5 | 88.6 | 25 / 35 | 5628 |
| 8 | 1 | 72.1 | 93.3 | 26 / 35 | 6007 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| gh.Griezel 0.5.2 | 117 | 82% |
| techdude.forest.FlamingForest 1.1 | 52 | 87% |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 28 | 96% |
| bvh.fnr.Fenrir 0.36l | 10 | 90% |
| tvv.nano.Polaris 1.2 | 9 | 100% |
| stelo.IntrinsicVolatility 1.4 | 5 | 100% |
| divineomega.DivineBot 1.9.4.5 | 2 | 100% |
| repositorio.NanoStep 1.0 | 1 | 100% |

Hadur died in 86 of 280 rounds, at a mean tick of 1021. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| gh.Griezel 0.5.2 | 28 | 33% | 115 |
| techdude.forest.FlamingForest 1.1 | 20 | 23% | 60 |
| bvh.fnr.Fenrir 0.36l | 13 | 15% | 26 |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 12 | 14% | 45 |
| divineomega.DivineBot 1.9.4.5 | 4 | 5% | 9 |
| stelo.IntrinsicVolatility 1.4 | 4 | 5% | 9 |
| asd.Cthulhu 1.3 | 4 | 5% | 5 |
| tvv.nano.Polaris 1.2 | 1 | 1% | 7 |
| repositorio.NanoStep 1.0 | 0 | 0% | 3 |

Posture (Hadur's M records, 267 rounds): 228639 melee ticks, 99982 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 25 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 25 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 72035 sent, 65666 reached their opponent, 10668 virtual hits (16.2% of those reached).

## Melee bench: F17

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 319 over 8 battles (39.9 per battle, most in one battle 44). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.5 | 91.4 | 188 / 280 | 1.78 | 20.9% | 50313 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 20.9% | 188 |
| et.Predator 1.8 | 2.4 | 13.2% | 23 |
| oog.melee.Mercutio 1.0 | 2.9 | 12.8% | 33 |
| cx.BlestPain 1.41 | 3.9 | 11.9% | 26 |
| ahf.NanoAndrew .4 | 5.0 | 10.4% | 6 |
| nic.Nicator 2.4 | 6.3 | 8.8% | 2 |
| maribo.melee.BMV 0.1 | 6.6 | 8.5% | 0 |
| edu.otg.spr.TheTeacher 1.2 | 8.5 | 5.7% | 2 |
| tex.Longbot 0.4 | 8.5 | 5.5% | 0 |
| goblin.Bender 2.4 | 10.0 | 2.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.1 | 89.2 | 24 / 35 | 6164 |
| 2 | 1 | 72.8 | 95.6 | 25 / 35 | 6614 |
| 3 | 1 | 71.8 | 92.1 | 25 / 35 | 6186 |
| 4 | 1 | 71.3 | 90.5 | 20 / 35 | 6504 |
| 5 | 1 | 70.7 | 91.1 | 25 / 35 | 5768 |
| 6 | 1 | 72.5 | 92.4 | 24 / 35 | 6694 |
| 7 | 1 | 69.8 | 86.7 | 20 / 35 | 5948 |
| 8 | 1 | 72.1 | 93.7 | 25 / 35 | 6435 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| et.Predator 1.8 | 77 | 86% |
| oog.melee.Mercutio 1.0 | 66 | 83% |
| cx.BlestPain 1.41 | 51 | 88% |
| ahf.NanoAndrew .4 | 16 | 88% |
| edu.otg.spr.TheTeacher 1.2 | 5 | 60% |
| nic.Nicator 2.4 | 3 | 100% |
| maribo.melee.BMV 0.1 | 2 | 100% |

Hadur died in 93 of 280 rounds, at a mean tick of 1029. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| oog.melee.Mercutio 1.0 | 25 | 27% | 79 |
| et.Predator 1.8 | 25 | 27% | 69 |
| cx.BlestPain 1.41 | 20 | 22% | 68 |
| ahf.NanoAndrew .4 | 12 | 13% | 25 |
| maribo.melee.BMV 0.1 | 5 | 5% | 11 |
| edu.otg.spr.TheTeacher 1.2 | 3 | 3% | 9 |
| nic.Nicator 2.4 | 2 | 2% | 17 |
| tex.Longbot 0.4 | 1 | 1% | 1 |

Posture (Hadur's M records, 265 rounds): 215981 melee ticks, 128774 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 56 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 56 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 68704 sent, 62286 reached their opponent, 12476 virtual hits (20.0% of those reached).

## Melee bench: F18

hadur117.Hadur 3.27bb against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 399 over 8 battles (49.9 per battle, most in one battle 60). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.1 | 96.1 | 236 / 280 | 1.31 | 24.0% | 43091 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 24.0% | 236 |
| agd.Mooserwirt2 2.7 | 2.1 | 14.0% | 18 |
| uji.DBH 1.1 | 2.9 | 12.8% | 12 |
| sigterm.Sigterm 1.0 | 4.3 | 10.2% | 8 |
| spinnercat.Robovirus 2.718 | 5.1 | 9.7% | 3 |
| ratosh.Nobo 0.21 | 6.1 | 8.9% | 2 |
| kawigi.mini.Fhqwhgads 1.1 | 6.8 | 8.0% | 0 |
| stelo.WangRobot 1.0 | 8.3 | 6.3% | 1 |
| WarfaJibril.Jibril_Warfa_Andromeda 1.11 | 8.5 | 6.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.4 | 97.9 | 31 / 35 | 5985 |
| 2 | 1 | 72.0 | 97.9 | 31 / 35 | 5083 |
| 3 | 1 | 72.2 | 96.4 | 30 / 35 | 5499 |
| 4 | 1 | 70.8 | 93.6 | 27 / 35 | 4925 |
| 5 | 1 | 71.9 | 94.6 | 30 / 35 | 5320 |
| 6 | 1 | 72.3 | 96.4 | 28 / 35 | 5519 |
| 7 | 1 | 72.0 | 95.4 | 28 / 35 | 5547 |
| 8 | 1 | 71.9 | 96.4 | 31 / 35 | 5213 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| agd.Mooserwirt2 2.7 | 81 | 93% |
| uji.DBH 1.1 | 74 | 92% |
| sigterm.Sigterm 1.0 | 43 | 88% |
| spinnercat.Robovirus 2.718 | 18 | 83% |
| stelo.WangRobot 1.0 | 16 | 100% |
| ratosh.Nobo 0.21 | 14 | 93% |
| kawigi.mini.Fhqwhgads 1.1 | 9 | 100% |
| WarfaJibril.Jibril_Warfa_Andromeda 1.11 | 2 | 100% |

Hadur died in 44 of 280 rounds, at a mean tick of 890. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| agd.Mooserwirt2 2.7 | 17 | 39% | 79 |
| uji.DBH 1.1 | 9 | 20% | 60 |
| sigterm.Sigterm 1.0 | 8 | 18% | 40 |
| ratosh.Nobo 0.21 | 4 | 9% | 27 |
| spinnercat.Robovirus 2.718 | 3 | 7% | 25 |
| WarfaJibril.Jibril_Warfa_Andromeda 1.11 | 2 | 5% | 16 |
| kawigi.mini.Fhqwhgads 1.1 | 1 | 2% | 17 |
| stelo.WangRobot 1.0 | 0 | 0% | 9 |

Posture (Hadur's M records, 264 rounds): 172788 melee ticks, 78717 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 525 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 171 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 52076 sent, 46306 reached their opponent, 9791 virtual hits (21.1% of those reached).

## Melee bench: F19

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 325 over 8 battles (40.6 per battle, most in one battle 47). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.0 | 98.0 | 262 / 280 | 1.18 | 22.9% | 52768 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 22.9% | 262 |
| davidalves.net.DuelistMiniMelee 1.2 | 2.0 | 14.5% | 8 |
| mld.Infinity 2.2 | 3.5 | 12.1% | 7 |
| krillr.mini.JointStrike 2.0.0 | 3.8 | 11.9% | 0 |
| erdnis.Rover 0.3 | 4.8 | 10.5% | 1 |
| patson.PatsonTestBot 1.0 | 6.3 | 8.1% | 1 |
| mbh.Mbh 0.1 | 7.3 | 7.0% | 0 |
| pac.ABC 2.1 | 7.9 | 6.2% | 1 |
| pbg.R2D2 1.0 | 8.6 | 5.5% | 0 |
| pedersen.Moron 2.0 | 10.0 | 1.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.4 | 97.1 | 32 / 35 | 6238 |
| 2 | 1 | 73.6 | 97.1 | 32 / 35 | 6412 |
| 3 | 1 | 73.5 | 96.2 | 33 / 35 | 6557 |
| 4 | 1 | 74.0 | 99.0 | 33 / 35 | 6542 |
| 5 | 1 | 74.4 | 97.5 | 32 / 35 | 7136 |
| 6 | 1 | 74.3 | 99.4 | 34 / 35 | 6653 |
| 7 | 1 | 74.8 | 100.0 | 35 / 35 | 6846 |
| 8 | 1 | 73.6 | 97.5 | 31 / 35 | 6384 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| davidalves.net.DuelistMiniMelee 1.2 | 149 | 99% |
| krillr.mini.JointStrike 2.0.0 | 46 | 100% |
| mld.Infinity 2.2 | 34 | 100% |
| erdnis.Rover 0.3 | 22 | 95% |
| patson.PatsonTestBot 1.0 | 5 | 100% |
| pbg.R2D2 1.0 | 4 | 100% |
| pac.ABC 2.1 | 3 | 100% |
| mbh.Mbh 0.1 | 2 | 100% |

Hadur died in 18 of 280 rounds, at a mean tick of 809. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| davidalves.net.DuelistMiniMelee 1.2 | 9 | 50% | 84 |
| patson.PatsonTestBot 1.0 | 3 | 17% | 18 |
| krillr.mini.JointStrike 2.0.0 | 2 | 11% | 53 |
| erdnis.Rover 0.3 | 2 | 11% | 38 |
| mld.Infinity 2.2 | 2 | 11% | 38 |
| mbh.Mbh 0.1 | 0 | 0% | 18 |
| pbg.R2D2 1.0 | 0 | 0% | 11 |
| pac.ABC 2.1 | 0 | 0% | 10 |

Posture (Hadur's M records, 264 rounds): 166378 melee ticks, 54532 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 55 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 55 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 2.

Targeting waves (264 rounds): 54249 sent, 47993 reached their opponent, 10576 virtual hits (22.0% of those reached).

## Melee bench: F20

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 279 over 8 battles (34.9 per battle, most in one battle 46). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.1 | 93.8 | 201 / 280 | 1.56 | 21.5% | 50361 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 21.5% | 201 |
| trm.Wrekt 1.1.6.f | 2.0 | 15.5% | 41 |
| fwb.Nine 1.0.1 | 3.8 | 10.9% | 11 |
| catcat20.Rabbit 0.001 | 3.9 | 10.9% | 21 |
| nz.jdc.nano.GridFu 1.0 | 4.5 | 10.1% | 3 |
| m3thos.mini.Eva01 0.5.5 | 5.9 | 8.7% | 3 |
| bayen.nut.Squirrel 1.615 | 7.0 | 7.0% | 0 |
| ntc.ControlledChaos 1.1.4 | 8.5 | 5.8% | 0 |
| djdjdj.NanoSkunk10 1.0 | 8.6 | 5.7% | 0 |
| sample.MyFirstJuniorRobot 1.0 | 9.9 | 3.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.5 | 90.2 | 23 / 35 | 6300 |
| 2 | 1 | 73.5 | 97.8 | 29 / 35 | 6537 |
| 3 | 1 | 72.4 | 95.2 | 26 / 35 | 6337 |
| 4 | 1 | 70.5 | 90.5 | 18 / 35 | 5919 |
| 5 | 1 | 71.6 | 91.1 | 24 / 35 | 6461 |
| 6 | 1 | 73.4 | 97.8 | 31 / 35 | 6517 |
| 7 | 1 | 71.9 | 93.7 | 25 / 35 | 6324 |
| 8 | 1 | 71.6 | 94.3 | 25 / 35 | 5966 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| trm.Wrekt 1.1.6.f | 114 | 81% |
| fwb.Nine 1.0.1 | 52 | 96% |
| catcat20.Rabbit 0.001 | 46 | 78% |
| nz.jdc.nano.GridFu 1.0 | 15 | 100% |
| ntc.ControlledChaos 1.1.4 | 3 | 100% |
| m3thos.mini.Eva01 0.5.5 | 3 | 67% |
| bayen.nut.Squirrel 1.615 | 2 | 100% |
| djdjdj.NanoSkunk10 1.0 | 1 | 100% |

Hadur died in 79 of 280 rounds, at a mean tick of 1043. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| trm.Wrekt 1.1.6.f | 46 | 58% | 121 |
| catcat20.Rabbit 0.001 | 18 | 23% | 65 |
| fwb.Nine 1.0.1 | 7 | 9% | 39 |
| nz.jdc.nano.GridFu 1.0 | 4 | 5% | 26 |
| m3thos.mini.Eva01 0.5.5 | 2 | 3% | 13 |
| bayen.nut.Squirrel 1.615 | 1 | 1% | 7 |
| djdjdj.NanoSkunk10 1.0 | 1 | 1% | 4 |
| ntc.ControlledChaos 1.1.4 | 0 | 0% | 3 |
| sample.MyFirstJuniorRobot 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 264 rounds): 217729 melee ticks, 79892 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 56 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 56 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 66250 sent, 59826 reached their opponent, 12248 virtual hits (20.5% of those reached).

## Melee bench: F21

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 220 over 8 battles (27.5 per battle, most in one battle 36). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.8 | 95.4 | 224 / 280 | 1.42 | 22.0% | 50477 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 22.0% | 224 |
| eem.EvBot v4.6.16 | 2.0 | 15.8% | 45 |
| dummy.mini.Scimitar 1.01 | 3.1 | 13.9% | 5 |
| cf.RiO.RiOx 4.2.1 | 3.9 | 11.1% | 2 |
| eld.Hmm 1.0 | 5.1 | 8.7% | 5 |
| oa.weak.BotherBot 0.1 | 6.0 | 7.6% | 0 |
| fire219.CatBot 1.0 | 7.6 | 5.9% | 0 |
| el.JumpShoot 0.2 | 8.0 | 5.6% | 0 |
| PSW.Relentless 0.1 | 8.3 | 5.5% | 0 |
| arthord.MannyPacquiao Beta | 10.0 | 3.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.6 | 96.5 | 28 / 35 | 6730 |
| 2 | 1 | 72.2 | 92.4 | 25 / 35 | 6373 |
| 3 | 1 | 73.5 | 96.8 | 29 / 35 | 6688 |
| 4 | 1 | 72.2 | 95.9 | 27 / 35 | 5937 |
| 5 | 1 | 73.1 | 97.1 | 29 / 35 | 6154 |
| 6 | 1 | 72.9 | 95.2 | 30 / 35 | 6051 |
| 7 | 1 | 72.9 | 94.9 | 29 / 35 | 6289 |
| 8 | 1 | 72.3 | 94.0 | 27 / 35 | 6255 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.EvBot v4.6.16 | 169 | 87% |
| dummy.mini.Scimitar 1.01 | 44 | 95% |
| eld.Hmm 1.0 | 18 | 83% |
| cf.RiO.RiOx 4.2.1 | 18 | 100% |
| el.JumpShoot 0.2 | 2 | 100% |

Hadur died in 56 of 280 rounds, at a mean tick of 1182. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.EvBot v4.6.16 | 30 | 54% | 131 |
| dummy.mini.Scimitar 1.01 | 13 | 23% | 75 |
| eld.Hmm 1.0 | 6 | 11% | 29 |
| PSW.Relentless 0.1 | 3 | 5% | 3 |
| cf.RiO.RiOx 4.2.1 | 2 | 4% | 25 |
| oa.weak.BotherBot 0.1 | 1 | 2% | 6 |
| arthord.MannyPacquiao Beta | 1 | 2% | 3 |
| el.JumpShoot 0.2 | 0 | 0% | 3 |
| fire219.CatBot 1.0 | 0 | 0% | 2 |

Posture (Hadur's M records, 265 rounds): 231016 melee ticks, 137593 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 95 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 95 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 65809 sent, 59424 reached their opponent, 9627 virtual hits (16.2% of those reached).

## Melee bench: F22

hadur117.Hadur 3.27bb against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 315 over 8 battles (39.4 per battle, most in one battle 52). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.8 | 90.5 | 172 / 280 | 1.76 | 21.2% | 36593 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 21.2% | 172 |
| pe.SandboxDT 2.71m | 2.3 | 17.1% | 56 |
| kvk.HebusLeTroll 0.35 | 2.8 | 15.0% | 27 |
| jlm.javaDisturbance 0.59 | 4.0 | 13.4% | 20 |
| bigpete.Stewie 1.0 | 5.0 | 11.0% | 5 |
| yk.JahRoslav 1.1 | 6.4 | 6.5% | 0 |
| tad.Dalek98 0.98 | 7.3 | 5.7% | 0 |
| gg.Squaraus 0.6 | 7.4 | 5.6% | 0 |
| pbg.NinjaX 1.2 | 9.0 | 4.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.7 | 92.9 | 22 / 35 | 4824 |
| 2 | 1 | 68.7 | 87.5 | 20 / 35 | 4268 |
| 3 | 1 | 69.1 | 88.9 | 20 / 35 | 4354 |
| 4 | 1 | 70.2 | 90.7 | 21 / 35 | 4679 |
| 5 | 1 | 70.7 | 92.5 | 25 / 35 | 4865 |
| 6 | 1 | 69.8 | 90.0 | 22 / 35 | 4606 |
| 7 | 1 | 69.6 | 90.4 | 19 / 35 | 4532 |
| 8 | 1 | 69.8 | 91.4 | 23 / 35 | 4465 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| pe.SandboxDT 2.71m | 88 | 67% |
| kvk.HebusLeTroll 0.35 | 69 | 78% |
| jlm.javaDisturbance 0.59 | 50 | 82% |
| bigpete.Stewie 1.0 | 14 | 93% |
| yk.JahRoslav 1.1 | 3 | 100% |
| tad.Dalek98 0.98 | 1 | 100% |
| pbg.NinjaX 1.2 | 1 | 100% |

Hadur died in 108 of 280 rounds, at a mean tick of 952. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pe.SandboxDT 2.71m | 47 | 44% | 108 |
| kvk.HebusLeTroll 0.35 | 36 | 33% | 82 |
| jlm.javaDisturbance 0.59 | 18 | 17% | 57 |
| bigpete.Stewie 1.0 | 5 | 5% | 20 |
| gg.Squaraus 0.6 | 2 | 2% | 6 |
| pbg.NinjaX 1.2 | 0 | 0% | 3 |
| tad.Dalek98 0.98 | 0 | 0% | 2 |
| yk.JahRoslav 1.1 | 0 | 0% | 1 |

Posture (Hadur's M records, 265 rounds): 202303 melee ticks, 76592 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 32 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 32 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 59123 sent, 53445 reached their opponent, 6740 virtual hits (12.6% of those reached).

## Melee bench: F23

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 264 over 8 battles (33.0 per battle, most in one battle 37). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.2 | 97.4 | 242 / 280 | 1.24 | 22.8% | 52669 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 22.8% | 242 |
| pe.SandboxLump 1.52 | 2.0 | 16.4% | 30 |
| cre.Karolos 0.32 | 3.0 | 13.7% | 8 |
| stelo.AreaTargetingBot 1.1 | 4.1 | 10.1% | 0 |
| stelo.RamTrackSurfer 1.2 | 5.0 | 9.2% | 0 |
| cw.megas.Blade 0.8 | 6.4 | 8.5% | 0 |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 6.6 | 8.3% | 0 |
| sample.Walls 1.0 | 7.9 | 7.2% | 0 |
| cli.WasteOfAmmo 1.0 | 9.1 | 2.4% | 0 |
| rrh.Iwillfindyou 2.0 | 9.9 | 1.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.2 | 97.1 | 29 / 35 | 6886 |
| 2 | 1 | 74.6 | 98.4 | 31 / 35 | 6832 |
| 3 | 1 | 73.7 | 97.8 | 31 / 35 | 5746 |
| 4 | 1 | 74.5 | 96.8 | 31 / 35 | 6551 |
| 5 | 1 | 74.0 | 98.1 | 31 / 35 | 6624 |
| 6 | 1 | 73.9 | 96.2 | 29 / 35 | 6439 |
| 7 | 1 | 74.7 | 98.1 | 31 / 35 | 7113 |
| 8 | 1 | 73.9 | 96.5 | 29 / 35 | 6478 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| pe.SandboxLump 1.52 | 157 | 90% |
| cre.Karolos 0.32 | 61 | 93% |
| stelo.AreaTargetingBot 1.1 | 13 | 100% |
| stelo.RamTrackSurfer 1.2 | 12 | 100% |
| cw.megas.Blade 0.8 | 8 | 100% |
| sample.Walls 1.0 | 7 | 100% |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 4 | 100% |

Hadur died in 38 of 280 rounds, at a mean tick of 796. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pe.SandboxLump 1.52 | 23 | 61% | 133 |
| cre.Karolos 0.32 | 12 | 32% | 76 |
| stelo.AreaTargetingBot 1.1 | 3 | 8% | 18 |
| stelo.RamTrackSurfer 1.2 | 0 | 0% | 22 |
| cw.megas.Blade 0.8 | 0 | 0% | 11 |
| sample.Walls 1.0 | 0 | 0% | 8 |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 0 | 0% | 6 |
| rrh.Iwillfindyou 2.0 | 0 | 0% | 2 |

Posture (Hadur's M records, 264 rounds): 161381 melee ticks, 64905 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 56 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 56 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 49292 sent, 42898 reached their opponent, 12103 virtual hits (28.2% of those reached).

## Melee bench: F24

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 256 over 8 battles (32.0 per battle, most in one battle 45). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.8 | 82.8 | 135 / 280 | 2.55 | 17.5% | 34647 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 17.5% | 135 |
| rz.GlowBlowMelee 1.4 | 2.5 | 14.1% | 36 |
| florent.XSeries.X2 0.12 | 3.1 | 13.5% | 38 |
| davidalves.Phoenix 0.54 | 3.9 | 12.4% | 41 |
| pedersen.Ugluk 1.1.1 | 4.6 | 11.5% | 23 |
| oog.melee.Corsair 1.0 | 5.9 | 9.4% | 4 |
| stelo.SoJNanoMelee 1.1 | 7.3 | 6.4% | 3 |
| lunchie.Lunchbox 0.93 | 8.4 | 5.5% | 0 |
| evd.X1 0.01 | 9.0 | 4.9% | 0 |
| as.FrankTheTank 1.3 | 9.4 | 4.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 66.6 | 82.5 | 15 / 35 | 4276 |
| 2 | 1 | 67.4 | 84.1 | 21 / 35 | 4121 |
| 3 | 1 | 67.3 | 86.0 | 19 / 35 | 4405 |
| 4 | 1 | 68.5 | 87.6 | 19 / 35 | 4505 |
| 5 | 1 | 67.2 | 82.9 | 18 / 35 | 4368 |
| 6 | 1 | 66.0 | 80.3 | 14 / 35 | 4290 |
| 7 | 1 | 66.1 | 81.3 | 14 / 35 | 4385 |
| 8 | 1 | 65.5 | 77.8 | 15 / 35 | 4297 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rz.GlowBlowMelee 1.4 | 65 | 75% |
| florent.XSeries.X2 0.12 | 34 | 82% |
| davidalves.Phoenix 0.54 | 29 | 69% |
| pedersen.Ugluk 1.1.1 | 21 | 86% |
| oog.melee.Corsair 1.0 | 14 | 86% |
| stelo.SoJNanoMelee 1.1 | 8 | 100% |

Hadur died in 145 of 280 rounds, at a mean tick of 694. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| davidalves.Phoenix 0.54 | 36 | 25% | 56 |
| florent.XSeries.X2 0.12 | 33 | 23% | 66 |
| rz.GlowBlowMelee 1.4 | 32 | 22% | 78 |
| pedersen.Ugluk 1.1.1 | 15 | 10% | 26 |
| oog.melee.Corsair 1.0 | 14 | 10% | 33 |
| evd.X1 0.01 | 6 | 4% | 6 |
| stelo.SoJNanoMelee 1.1 | 5 | 3% | 7 |
| lunchie.Lunchbox 0.93 | 3 | 2% | 6 |
| as.FrankTheTank 1.3 | 1 | 1% | 2 |

Posture (Hadur's M records, 268 rounds): 181295 melee ticks, 58568 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 75 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (268 rounds): longest scan gap while four or more were alive 75 ticks (268 rounds over 8); rounds whose longest gap at any count was over 8: 268; robots dropped as dead without a death event: 1.

Targeting waves (268 rounds): 58995 sent, 52281 reached their opponent, 9076 virtual hits (17.4% of those reached).

## Melee bench: F25

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 312 over 8 battles (39.0 per battle, most in one battle 46). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.3 | 86.9 | 180 / 280 | 2.18 | 18.7% | 33648 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 18.7% | 180 |
| voidious.mini.BrokenSword 2.0.3 | 2.6 | 13.6% | 28 |
| voidious.micro.BlitzBat 1.05 | 2.8 | 13.4% | 22 |
| jdw.Hurricane 1.4 | 3.6 | 11.9% | 25 |
| gre.svman4.Morfeas 1.4.1 | 5.1 | 9.3% | 6 |
| ds.Oo 2.2 | 6.0 | 8.8% | 10 |
| adt.Ar2 1.1 | 7.4 | 7.1% | 2 |
| awesomeness.Elite 1.0 | 7.8 | 7.0% | 4 |
| gjr.Cephalosporin 0.1 | 8.8 | 5.8% | 4 |
| amk.ChumbaMini 0.2 | 10.0 | 4.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 67.6 | 84.1 | 21 / 35 | 4313 |
| 2 | 1 | 68.2 | 87.6 | 21 / 35 | 4109 |
| 3 | 1 | 68.5 | 86.7 | 19 / 35 | 4262 |
| 4 | 1 | 66.8 | 84.4 | 21 / 35 | 3832 |
| 5 | 1 | 69.8 | 90.2 | 27 / 35 | 4357 |
| 6 | 1 | 66.7 | 81.9 | 20 / 35 | 4041 |
| 7 | 1 | 69.2 | 88.9 | 27 / 35 | 4348 |
| 8 | 1 | 69.5 | 91.1 | 24 / 35 | 4386 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| voidious.mini.BrokenSword 2.0.3 | 60 | 92% |
| voidious.micro.BlitzBat 1.05 | 58 | 93% |
| jdw.Hurricane 1.4 | 37 | 81% |
| gre.svman4.Morfeas 1.4.1 | 14 | 93% |
| ds.Oo 2.2 | 12 | 83% |
| adt.Ar2 1.1 | 8 | 75% |
| awesomeness.Elite 1.0 | 8 | 88% |
| gjr.Cephalosporin 0.1 | 5 | 100% |

Hadur died in 101 of 280 rounds, at a mean tick of 623. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| voidious.micro.BlitzBat 1.05 | 23 | 23% | 60 |
| voidious.mini.BrokenSword 2.0.3 | 21 | 21% | 66 |
| jdw.Hurricane 1.4 | 20 | 20% | 42 |
| ds.Oo 2.2 | 13 | 13% | 28 |
| gre.svman4.Morfeas 1.4.1 | 8 | 8% | 27 |
| adt.Ar2 1.1 | 6 | 6% | 22 |
| awesomeness.Elite 1.0 | 6 | 6% | 17 |
| gjr.Cephalosporin 0.1 | 2 | 2% | 10 |
| amk.ChumbaMini 0.2 | 1 | 1% | 6 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 269 rounds): 164698 melee ticks, 40489 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 49 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (269 rounds): longest scan gap while four or more were alive 49 ticks (269 rounds over 8); rounds whose longest gap at any count was over 8: 269; robots dropped as dead without a death event: 0.

Targeting waves (269 rounds): 57335 sent, 50759 reached their opponent, 8062 virtual hits (15.9% of those reached).

## Melee bench: F26

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 385 over 8 battles (48.1 per battle, most in one battle 63). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.3 | 95.1 | 215 / 280 | 1.44 | 22.2% | 56387 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 22.2% | 215 |
| ak.Fermat 2.0 | 2.0 | 14.3% | 30 |
| lrem.Spectre 0.4.4 | 3.4 | 11.9% | 14 |
| shu.nitro.LENIN .T34 | 3.6 | 11.9% | 12 |
| js.PinBall 1.6 | 5.3 | 10.3% | 5 |
| jaybot.adv.bots.JayBot 2.0 | 5.8 | 9.6% | 3 |
| gh.mini.GrubbmOne 1.0 | 7.1 | 7.8% | 1 |
| fullsail.LaxativeTeaTwo 1.0 | 7.9 | 6.6% | 0 |
| sample.SpinBot 1.0 | 9.0 | 3.8% | 0 |
| logiblocs.SittingDroid 1.0 | 10.0 | 1.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.1 | 94.3 | 25 / 35 | 6886 |
| 2 | 1 | 73.3 | 94.9 | 27 / 35 | 7075 |
| 3 | 1 | 72.9 | 94.0 | 26 / 35 | 6911 |
| 4 | 1 | 73.2 | 94.3 | 27 / 35 | 7052 |
| 5 | 1 | 73.8 | 96.5 | 27 / 35 | 7409 |
| 6 | 1 | 73.6 | 96.5 | 28 / 35 | 6970 |
| 7 | 1 | 72.7 | 93.3 | 26 / 35 | 6841 |
| 8 | 1 | 74.0 | 96.8 | 29 / 35 | 7243 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| ak.Fermat 2.0 | 100 | 79% |
| shu.nitro.LENIN .T34 | 68 | 94% |
| lrem.Spectre 0.4.4 | 58 | 86% |
| js.PinBall 1.6 | 12 | 83% |
| jaybot.adv.bots.JayBot 2.0 | 5 | 80% |
| fullsail.LaxativeTeaTwo 1.0 | 4 | 100% |
| gh.mini.GrubbmOne 1.0 | 3 | 100% |
| sample.SpinBot 1.0 | 1 | 100% |

Hadur died in 66 of 280 rounds, at a mean tick of 958. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| ak.Fermat 2.0 | 24 | 36% | 95 |
| lrem.Spectre 0.4.4 | 15 | 23% | 52 |
| shu.nitro.LENIN .T34 | 9 | 14% | 78 |
| js.PinBall 1.6 | 8 | 12% | 23 |
| jaybot.adv.bots.JayBot 2.0 | 7 | 11% | 13 |
| fullsail.LaxativeTeaTwo 1.0 | 2 | 3% | 11 |
| gh.mini.GrubbmOne 1.0 | 1 | 2% | 7 |

Posture (Hadur's M records, 264 rounds): 200446 melee ticks, 74624 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 35 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 35 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 63853 sent, 57351 reached their opponent, 13210 virtual hits (23.0% of those reached).

## Melee bench: F27

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 322 over 8 battles (40.3 per battle, most in one battle 55). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.5 | 90.8 | 229 / 280 | 1.83 | 20.6% | 44051 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.1 | 20.6% | 229 |
| mk.Alpha 0.2.1 | 1.9 | 14.0% | 30 |
| EH.Eagle 1.0.6 | 4.1 | 10.1% | 2 |
| sheldor.melee.nano.TestMelee 0.1 | 5.1 | 9.2% | 8 |
| joe.ADinosaur 1.0 | 5.6 | 8.9% | 1 |
| techdude.kombat.FlamingKombat 1.5 | 5.6 | 9.0% | 1 |
| wee.Gem 1.8.4 | 6.4 | 8.7% | 9 |
| throxbot.ThroxBot 0.1 | 6.8 | 8.2% | 1 |
| caimano.Furia_Ceca 0.22 | 8.6 | 6.8% | 0 |
| cs.Grudge 1.0 | 9.8 | 4.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.4 | 92.4 | 27 / 35 | 5225 |
| 2 | 1 | 72.5 | 97.8 | 33 / 35 | 5918 |
| 3 | 1 | 71.7 | 96.8 | 31 / 35 | 5434 |
| 4 | 1 | 71.3 | 95.2 | 30 / 35 | 5134 |
| 5 | 1 | 71.8 | 94.6 | 30 / 35 | 5711 |
| 6 | 1 | 71.2 | 94.9 | 31 / 35 | 5159 |
| 7 | 1 | 72.4 | 93.7 | 29 / 35 | 6495 |
| 8 | 2 | 62.5 | 60.6 | 18 / 35 | 4975 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| mk.Alpha 0.2.1 | 144 | 96% |
| EH.Eagle 1.0.6 | 40 | 100% |
| throxbot.ThroxBot 0.1 | 17 | 100% |
| sheldor.melee.nano.TestMelee 0.1 | 10 | 100% |
| wee.Gem 1.8.4 | 8 | 88% |
| joe.ADinosaur 1.0 | 7 | 86% |
| techdude.kombat.FlamingKombat 1.5 | 6 | 83% |
| caimano.Furia_Ceca 0.22 | 6 | 100% |

Hadur died in 51 of 280 rounds, at a mean tick of 540. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| mk.Alpha 0.2.1 | 16 | 31% | 115 |
| cs.Grudge 1.0 | 9 | 18% | 9 |
| techdude.kombat.FlamingKombat 1.5 | 8 | 16% | 25 |
| EH.Eagle 1.0.6 | 5 | 10% | 46 |
| caimano.Furia_Ceca 0.22 | 5 | 10% | 16 |
| joe.ADinosaur 1.0 | 4 | 8% | 13 |
| wee.Gem 1.8.4 | 3 | 6% | 18 |
| sheldor.melee.nano.TestMelee 0.1 | 1 | 2% | 22 |
| throxbot.ThroxBot 0.1 | 0 | 0% | 16 |

Posture (Hadur's M records, 265 rounds): 161773 melee ticks, 56135 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 34 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 34 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 1.

Targeting waves (265 rounds): 52748 sent, 46349 reached their opponent, 10869 virtual hits (23.5% of those reached).

## Melee bench: F28

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 292 over 8 battles (36.5 per battle, most in one battle 46). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.7 | 93.0 | 204 / 280 | 1.63 | 19.8% | 35400 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 19.8% | 204 |
| kid.test.NightFox .2 | 2.1 | 14.4% | 29 |
| uji.Antique 1.0 | 3.0 | 12.4% | 30 |
| qohnil.blot.BlotBot 3.61 | 4.1 | 10.3% | 9 |
| pfvicm.Sobieski 7.2.3b | 4.8 | 10.0% | 2 |
| ahr.ice.Ice 1.0.2 | 6.4 | 8.1% | 3 |
| amk.ChumbaWumba 0.3 | 6.8 | 7.6% | 2 |
| matt.advanced.Katana 1.0 | 8.4 | 6.2% | 0 |
| stelo.Lifestealer 1.0 | 9.1 | 5.7% | 0 |
| stelo.PianistNano 1.2 | 9.4 | 5.5% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.3 | 90.5 | 22 / 35 | 4089 |
| 2 | 1 | 70.1 | 94.9 | 26 / 35 | 4530 |
| 3 | 1 | 70.6 | 93.3 | 27 / 35 | 4812 |
| 4 | 1 | 70.2 | 94.6 | 27 / 35 | 4380 |
| 5 | 1 | 70.6 | 94.6 | 30 / 35 | 4594 |
| 6 | 1 | 68.4 | 91.1 | 22 / 35 | 3966 |
| 7 | 1 | 69.1 | 91.1 | 24 / 35 | 4441 |
| 8 | 1 | 70.1 | 94.0 | 26 / 35 | 4588 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kid.test.NightFox .2 | 107 | 90% |
| uji.Antique 1.0 | 81 | 85% |
| qohnil.blot.BlotBot 3.61 | 14 | 79% |
| amk.ChumbaWumba 0.3 | 10 | 90% |
| ahr.ice.Ice 1.0.2 | 9 | 89% |
| pfvicm.Sobieski 7.2.3b | 8 | 100% |
| stelo.PianistNano 1.2 | 2 | 50% |
| matt.advanced.Katana 1.0 | 1 | 100% |
| stelo.Lifestealer 1.0 | 1 | 100% |

Hadur died in 79 of 280 rounds, at a mean tick of 738. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| uji.Antique 1.0 | 24 | 30% | 94 |
| kid.test.NightFox .2 | 15 | 19% | 65 |
| qohnil.blot.BlotBot 3.61 | 14 | 18% | 36 |
| pfvicm.Sobieski 7.2.3b | 11 | 14% | 27 |
| amk.ChumbaWumba 0.3 | 7 | 9% | 19 |
| ahr.ice.Ice 1.0.2 | 5 | 6% | 20 |
| stelo.PianistNano 1.2 | 2 | 3% | 6 |
| stelo.Lifestealer 1.0 | 1 | 1% | 4 |
| matt.advanced.Katana 1.0 | 0 | 0% | 8 |

Posture (Hadur's M records, 265 rounds): 169280 melee ticks, 53789 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 48 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 48 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 55839 sent, 49412 reached their opponent, 6881 virtual hits (13.9% of those reached).

## Melee bench: F29

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 253 over 8 battles (31.6 per battle, most in one battle 36). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.6 | 89.7 | 177 / 280 | 1.93 | 20.0% | 40686 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 20.0% | 177 |
| zyx.mega.YersiniaPestis 3.1 | 2.5 | 14.8% | 50 |
| deewiant.Anomaly 0.2 | 2.5 | 14.9% | 38 |
| myl.micro.Troodon 1.10 | 4.0 | 12.0% | 7 |
| jok.PheonixM 0.1.2 | 5.1 | 10.1% | 3 |
| ph.melee.ArcherME 0.3 | 5.9 | 8.5% | 1 |
| fullsail.TimbotNoPrediction 1.0 | 7.4 | 6.2% | 0 |
| DBall.Anarchy 0.1 | 7.9 | 5.5% | 3 |
| ap.Frederick 1.1 | 9.1 | 4.4% | 0 |
| jangs.ns51 1.0 | 9.6 | 3.7% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.9 | 88.6 | 20 / 35 | 4765 |
| 2 | 1 | 71.0 | 89.2 | 21 / 35 | 5250 |
| 3 | 1 | 70.7 | 88.9 | 22 / 35 | 5405 |
| 4 | 1 | 71.0 | 90.8 | 24 / 35 | 5086 |
| 5 | 1 | 70.8 | 90.8 | 24 / 35 | 5057 |
| 6 | 1 | 70.7 | 89.2 | 22 / 35 | 5371 |
| 7 | 1 | 70.7 | 91.7 | 23 / 35 | 4911 |
| 8 | 1 | 69.9 | 88.3 | 21 / 35 | 4841 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| deewiant.Anomaly 0.2 | 95 | 87% |
| zyx.mega.YersiniaPestis 3.1 | 65 | 69% |
| myl.micro.Troodon 1.10 | 34 | 97% |
| jok.PheonixM 0.1.2 | 15 | 87% |
| DBall.Anarchy 0.1 | 1 | 100% |
| fullsail.TimbotNoPrediction 1.0 | 1 | 100% |
| ph.melee.ArcherME 0.3 | 1 | 100% |

Hadur died in 104 of 280 rounds, at a mean tick of 889. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| zyx.mega.YersiniaPestis 3.1 | 39 | 38% | 88 |
| deewiant.Anomaly 0.2 | 34 | 33% | 114 |
| myl.micro.Troodon 1.10 | 12 | 12% | 34 |
| jok.PheonixM 0.1.2 | 11 | 11% | 24 |
| ph.melee.ArcherME 0.3 | 3 | 3% | 7 |
| fullsail.TimbotNoPrediction 1.0 | 3 | 3% | 4 |
| DBall.Anarchy 0.1 | 1 | 1% | 6 |
| jangs.ns51 1.0 | 1 | 1% | 1 |

Posture (Hadur's M records, 266 rounds): 214280 melee ticks, 100431 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 40 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 40 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 68580 sent, 62143 reached their opponent, 9287 virtual hits (14.9% of those reached).

## Melee bench: F30

hadur117.Hadur 3.27bb against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 264 over 8 battles (33.0 per battle, most in one battle 40). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.2 | 83.3 | 132 / 280 | 2.34 | 19.5% | 36240 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 19.5% | 132 |
| darkcanuck.B26354 1.06 | 2.8 | 15.0% | 57 |
| oog.melee.Capulet 1.2 | 3.0 | 14.6% | 36 |
| stelo.PastFuture 2.3.2 | 3.3 | 14.2% | 31 |
| intruder.PrairieWolf 2.61 | 5.5 | 9.6% | 12 |
| tripphippy.Alice 1.1 | 6.3 | 8.8% | 5 |
| fowl3628800.LightningBolt 2.6.0 | 6.9 | 7.7% | 6 |
| ntc.Opposite 1.5 | 7.4 | 7.5% | 1 |
| GarmBox.Anger 1.0 | 9.0 | 3.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.4 | 83.9 | 17 / 35 | 4966 |
| 2 | 1 | 66.4 | 80.0 | 14 / 35 | 4385 |
| 3 | 1 | 68.9 | 88.6 | 19 / 35 | 4782 |
| 4 | 1 | 65.3 | 77.9 | 13 / 35 | 4248 |
| 5 | 1 | 66.6 | 84.6 | 18 / 35 | 4064 |
| 6 | 1 | 68.9 | 86.8 | 18 / 35 | 5038 |
| 7 | 1 | 67.6 | 84.6 | 17 / 35 | 4603 |
| 8 | 1 | 65.7 | 80.0 | 16 / 35 | 4154 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| darkcanuck.B26354 1.06 | 67 | 67% |
| oog.melee.Capulet 1.2 | 50 | 82% |
| stelo.PastFuture 2.3.2 | 29 | 72% |
| intruder.PrairieWolf 2.61 | 15 | 73% |
| fowl3628800.LightningBolt 2.6.0 | 11 | 82% |
| tripphippy.Alice 1.1 | 7 | 71% |
| ntc.Opposite 1.5 | 1 | 0% |

Hadur died in 148 of 280 rounds, at a mean tick of 907. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| darkcanuck.B26354 1.06 | 49 | 33% | 95 |
| stelo.PastFuture 2.3.2 | 39 | 26% | 60 |
| oog.melee.Capulet 1.2 | 19 | 13% | 60 |
| fowl3628800.LightningBolt 2.6.0 | 14 | 9% | 17 |
| tripphippy.Alice 1.1 | 12 | 8% | 19 |
| intruder.PrairieWolf 2.61 | 11 | 7% | 22 |
| ntc.Opposite 1.5 | 4 | 3% | 7 |

Posture (Hadur's M records, 266 rounds): 212251 melee ticks, 71181 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 52 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 52 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 60984 sent, 55087 reached their opponent, 9045 virtual hits (16.4% of those reached).

## Melee bench: F31

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 294 over 8 battles (36.8 per battle, most in one battle 49). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 65.9 | 81.5 | 108 / 280 | 2.66 | 16.7% | 31566 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| abc.Shadow 3.84i | 1.3 | 17.7% | 107 |
| hadur117.Hadur 3.27bb | 1.8 | 16.7% | 108 |
| gh.mini.Griezel 0.2 | 3.4 | 12.6% | 47 |
| spinnercat.micro.Tyger 0.1 | 4.4 | 11.1% | 5 |
| d414.nano.Quantum 1.0.0 | 4.5 | 10.9% | 6 |
| gh.nano.Grofvuil 0.2 | 5.9 | 9.0% | 6 |
| timmit.nano.TimDog 0.33 | 6.9 | 7.0% | 2 |
| fm.mammillarias 1.3 | 8.8 | 5.4% | 0 |
| Gecko.ultimateGeckoBot 1.0 | 9.0 | 4.9% | 0 |
| tlp.ThreeLeggedPig 1 | 9.3 | 4.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 67.1 | 86.7 | 17 / 35 | 4031 |
| 2 | 2 | 65.6 | 81.6 | 11 / 35 | 3916 |
| 3 | 2 | 64.9 | 77.1 | 12 / 35 | 3814 |
| 4 | 2 | 66.9 | 83.2 | 16 / 35 | 4036 |
| 5 | 2 | 66.1 | 81.9 | 13 / 35 | 4004 |
| 6 | 1 | 66.6 | 83.5 | 18 / 35 | 4185 |
| 7 | 2 | 65.4 | 81.0 | 12 / 35 | 3661 |
| 8 | 2 | 64.6 | 77.1 | 9 / 35 | 3919 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| abc.Shadow 3.84i | 83 | 65% |
| gh.mini.Griezel 0.2 | 42 | 67% |
| d414.nano.Quantum 1.0.0 | 13 | 77% |
| spinnercat.micro.Tyger 0.1 | 12 | 75% |
| gh.nano.Grofvuil 0.2 | 3 | 100% |
| timmit.nano.TimDog 0.33 | 2 | 100% |
| fm.mammillarias 1.3 | 1 | 100% |
| tlp.ThreeLeggedPig 1 | 1 | 100% |

Hadur died in 173 of 280 rounds, at a mean tick of 822. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| abc.Shadow 3.84i | 69 | 40% | 119 |
| gh.mini.Griezel 0.2 | 40 | 23% | 70 |
| spinnercat.micro.Tyger 0.1 | 20 | 12% | 31 |
| d414.nano.Quantum 1.0.0 | 18 | 10% | 28 |
| gh.nano.Grofvuil 0.2 | 13 | 8% | 19 |
| timmit.nano.TimDog 0.33 | 6 | 3% | 7 |
| fm.mammillarias 1.3 | 4 | 2% | 4 |
| Gecko.ultimateGeckoBot 1.0 | 2 | 1% | 2 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 266 rounds): 200714 melee ticks, 49750 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 32 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 32 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 63575 sent, 57027 reached their opponent, 8890 virtual hits (15.6% of those reached).

## Melee bench: F32

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 366 over 8 battles (45.8 per battle, most in one battle 54). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.2 | 93.5 | 220 / 280 | 1.58 | 20.2% | 39575 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 20.2% | 220 |
| kawigi.sbf.FloodHT 0.9.2 | 2.0 | 14.2% | 31 |
| apc.botM 3.0 | 3.1 | 11.7% | 10 |
| lxx.ConceptA 0.8 | 4.4 | 10.2% | 5 |
| vjik.UnViolation 1.1 | 4.9 | 9.6% | 5 |
| bayen.UbaMicro 1.4 | 6.3 | 8.6% | 4 |
| panzer.Panzer 0.2 | 7.4 | 7.3% | 2 |
| yk.JahMicro 1.0 | 7.4 | 7.3% | 2 |
| conscience.Electron 1.3g | 9.0 | 6.0% | 0 |
| donjezza.Jezza 1.0 | 9.6 | 4.8% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.0 | 96.5 | 28 / 35 | 5169 |
| 2 | 1 | 71.4 | 96.8 | 30 / 35 | 5264 |
| 3 | 1 | 69.8 | 93.3 | 26 / 35 | 4617 |
| 4 | 1 | 69.3 | 92.7 | 26 / 35 | 4538 |
| 5 | 1 | 69.1 | 91.1 | 28 / 35 | 4641 |
| 6 | 1 | 70.9 | 95.6 | 31 / 35 | 4927 |
| 7 | 1 | 71.1 | 92.7 | 29 / 35 | 5534 |
| 8 | 1 | 68.9 | 89.5 | 22 / 35 | 4885 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kawigi.sbf.FloodHT 0.9.2 | 133 | 88% |
| apc.botM 3.0 | 46 | 93% |
| vjik.UnViolation 1.1 | 20 | 90% |
| lxx.ConceptA 0.8 | 17 | 88% |
| yk.JahMicro 1.0 | 14 | 86% |
| bayen.UbaMicro 1.4 | 11 | 82% |
| panzer.Panzer 0.2 | 2 | 100% |
| conscience.Electron 1.3g | 2 | 100% |
| donjezza.Jezza 1.0 | 2 | 100% |

Hadur died in 62 of 280 rounds, at a mean tick of 722. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kawigi.sbf.FloodHT 0.9.2 | 21 | 34% | 130 |
| apc.botM 3.0 | 11 | 18% | 56 |
| lxx.ConceptA 0.8 | 11 | 18% | 18 |
| bayen.UbaMicro 1.4 | 6 | 10% | 22 |
| panzer.Panzer 0.2 | 6 | 10% | 10 |
| vjik.UnViolation 1.1 | 4 | 6% | 29 |
| yk.JahMicro 1.0 | 2 | 3% | 10 |
| conscience.Electron 1.3g | 1 | 2% | 2 |
| donjezza.Jezza 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 264 rounds): 165467 melee ticks, 80102 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 41 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 41 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 54773 sent, 48160 reached their opponent, 8246 virtual hits (17.1% of those reached).

## Melee bench: F33

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 299 over 8 battles (37.4 per battle, most in one battle 41). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.4 | 89.0 | 184 / 280 | 1.99 | 19.9% | 42233 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.1 | 19.9% | 184 |
| maribo.Quester 0.3 | 1.9 | 15.5% | 45 |
| sheldor.melee.nano.NaturalScience 1.2.1 | 3.0 | 13.2% | 24 |
| gre.svman4.Leonidas 1.3.2 | 4.0 | 11.2% | 10 |
| labg.Cataclysm 2.05 | 5.1 | 10.2% | 16 |
| baal.nano.N 1.42 | 6.0 | 8.6% | 0 |
| kinsen.melee.Angsaichmophobia 1.8c | 6.9 | 7.8% | 1 |
| zyx.micro.Ant 1.1 | 8.5 | 5.3% | 0 |
| sanja.First 0.1 | 8.5 | 5.0% | 0 |
| com.blogspot.malinkody.DestrobotMalin 1.0 | 10.0 | 3.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.2 | 89.8 | 24 / 35 | 5697 |
| 2 | 1 | 72.1 | 93.3 | 27 / 35 | 5822 |
| 3 | 1 | 72.2 | 94.0 | 27 / 35 | 5575 |
| 4 | 1 | 70.5 | 92.7 | 26 / 35 | 4621 |
| 5 | 2 | 67.4 | 79.7 | 16 / 35 | 4772 |
| 6 | 1 | 69.5 | 87.6 | 22 / 35 | 5091 |
| 7 | 1 | 70.0 | 87.9 | 21 / 35 | 5145 |
| 8 | 1 | 69.9 | 86.7 | 21 / 35 | 5510 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| maribo.Quester 0.3 | 88 | 90% |
| sheldor.melee.nano.NaturalScience 1.2.1 | 52 | 85% |
| gre.svman4.Leonidas 1.3.2 | 41 | 93% |
| labg.Cataclysm 2.05 | 19 | 79% |
| baal.nano.N 1.42 | 5 | 100% |
| kinsen.melee.Angsaichmophobia 1.8c | 2 | 100% |
| sanja.First 0.1 | 1 | 100% |

Hadur died in 96 of 280 rounds, at a mean tick of 874. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| maribo.Quester 0.3 | 36 | 38% | 113 |
| sheldor.melee.nano.NaturalScience 1.2.1 | 19 | 20% | 69 |
| gre.svman4.Leonidas 1.3.2 | 17 | 18% | 35 |
| labg.Cataclysm 2.05 | 14 | 15% | 32 |
| kinsen.melee.Angsaichmophobia 1.8c | 7 | 7% | 11 |
| baal.nano.N 1.42 | 2 | 2% | 7 |
| zyx.micro.Ant 1.1 | 1 | 1% | 5 |
| sanja.First 0.1 | 0 | 0% | 5 |

Posture (Hadur's M records, 265 rounds): 221386 melee ticks, 71633 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 46 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 46 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 69931 sent, 63441 reached their opponent, 8720 virtual hits (13.7% of those reached).

## Melee bench: F34

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 257 over 8 battles (32.1 per battle, most in one battle 38). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.8 | 90.6 | 166 / 280 | 1.84 | 19.8% | 44775 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 19.8% | 166 |
| kid.Gladiator .7.2 | 2.5 | 15.8% | 39 |
| stelo.Spread 0.9 | 2.5 | 15.6% | 53 |
| jcs.Seth 1.8 | 4.0 | 11.6% | 20 |
| tcf.Reach 3 | 5.4 | 9.9% | 3 |
| cli.Dancer 1.1 | 5.9 | 9.2% | 0 |
| ratosh.Wesco 1.4 | 6.8 | 7.6% | 0 |
| amk.Punbot.Punbot 0.01 | 8.0 | 4.6% | 1 |
| sample.VelociRobot 1.0 | 9.1 | 3.3% | 0 |
| sample.RamFire 1.0 | 9.9 | 2.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.0 | 91.4 | 23 / 35 | 5543 |
| 2 | 1 | 70.3 | 89.5 | 18 / 35 | 5499 |
| 3 | 1 | 70.9 | 92.1 | 21 / 35 | 5661 |
| 4 | 1 | 70.4 | 88.6 | 19 / 35 | 5578 |
| 5 | 1 | 71.1 | 91.7 | 22 / 35 | 5582 |
| 6 | 1 | 69.4 | 86.0 | 19 / 35 | 5092 |
| 7 | 1 | 71.2 | 91.4 | 20 / 35 | 5742 |
| 8 | 1 | 72.4 | 94.3 | 24 / 35 | 6078 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| stelo.Spread 0.9 | 105 | 76% |
| kid.Gladiator .7.2 | 78 | 71% |
| jcs.Seth 1.8 | 18 | 78% |
| ratosh.Wesco 1.4 | 7 | 100% |
| cli.Dancer 1.1 | 5 | 100% |
| tcf.Reach 3 | 4 | 100% |
| sample.VelociRobot 1.0 | 1 | 100% |

Hadur died in 116 of 280 rounds, at a mean tick of 1054. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| stelo.Spread 0.9 | 49 | 42% | 126 |
| kid.Gladiator .7.2 | 43 | 37% | 87 |
| jcs.Seth 1.8 | 12 | 10% | 31 |
| tcf.Reach 3 | 7 | 6% | 19 |
| cli.Dancer 1.1 | 2 | 2% | 11 |
| ratosh.Wesco 1.4 | 1 | 1% | 5 |
| amk.Punbot.Punbot 0.01 | 1 | 1% | 0 |
| sample.VelociRobot 1.0 | 0 | 0% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 265 rounds): 217049 melee ticks, 110128 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 33 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 33 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 65920 sent, 59465 reached their opponent, 9217 virtual hits (15.5% of those reached).

## Melee bench: F35

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 239 over 8 battles (29.9 per battle, most in one battle 35). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.0 | 85.6 | 102 / 280 | 2.30 | 17.2% | 33082 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| cz.libors.Ogi v1 | 1.1 | 18.5% | 148 |
| hadur117.Hadur 3.27bb | 1.9 | 17.2% | 102 |
| gh.mini.Gruwel 0.9 | 3.3 | 12.7% | 19 |
| dmh.robocode.robot.BlackDeath 9.2 | 4.1 | 12.2% | 10 |
| rz.HawkOnFire 0.1 | 4.6 | 11.7% | 4 |
| wit.Chuliath 1.0 | 6.0 | 7.1% | 0 |
| amk.ShizzleStiX.ShizzleStiX 0.6 | 7.6 | 5.8% | 0 |
| myl.nano.KomoriNinja 1.1 | 8.3 | 5.4% | 0 |
| stelo.MyAgileRobot 0.2 | 9.0 | 4.7% | 0 |
| dans.Cinnamon 1.2 | 9.1 | 4.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 66.2 | 81.9 | 10 / 35 | 4163 |
| 2 | 2 | 66.8 | 86.3 | 15 / 35 | 3946 |
| 3 | 2 | 67.0 | 86.0 | 13 / 35 | 3951 |
| 4 | 2 | 66.5 | 86.3 | 7 / 35 | 4169 |
| 5 | 2 | 68.1 | 87.0 | 17 / 35 | 4200 |
| 6 | 1 | 68.7 | 88.9 | 17 / 35 | 4688 |
| 7 | 2 | 67.2 | 85.4 | 14 / 35 | 3999 |
| 8 | 2 | 65.8 | 82.9 | 9 / 35 | 3966 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| cz.libors.Ogi v1 | 124 | 38% |
| gh.mini.Gruwel 0.9 | 36 | 72% |
| dmh.robocode.robot.BlackDeath 9.2 | 20 | 80% |
| rz.HawkOnFire 0.1 | 17 | 76% |

Hadur died in 180 of 280 rounds, at a mean tick of 1151. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| cz.libors.Ogi v1 | 103 | 57% | 152 |
| gh.mini.Gruwel 0.9 | 26 | 14% | 55 |
| dmh.robocode.robot.BlackDeath 9.2 | 22 | 12% | 36 |
| rz.HawkOnFire 0.1 | 11 | 6% | 17 |
| amk.ShizzleStiX.ShizzleStiX 0.6 | 6 | 3% | 7 |
| wit.Chuliath 1.0 | 5 | 3% | 8 |
| stelo.MyAgileRobot 0.2 | 2 | 1% | 2 |
| dans.Cinnamon 1.2 | 2 | 1% | 2 |
| myl.nano.KomoriNinja 1.1 | 1 | 1% | 1 |
2 death(s) with no robot to name.

Posture (Hadur's M records, 266 rounds): 189955 melee ticks, 147366 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 47 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 47 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 57633 sent, 50942 reached their opponent, 7604 virtual hits (14.9% of those reached).

## Melee bench: F36

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 349 over 8 battles (43.6 per battle, most in one battle 53). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.2 | 93.4 | 223 / 280 | 1.59 | 21.7% | 48408 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 21.7% | 223 |
| alpha.RainingFire 1.0 | 2.1 | 12.6% | 26 |
| bzdp.Pansy 2.1 | 3.3 | 11.7% | 8 |
| bvh.micro.Freya 0.3 | 4.5 | 10.7% | 6 |
| mz.Cork 0.1 | 4.8 | 10.6% | 9 |
| m3thos.Eva02 0.7.1 | 5.8 | 9.7% | 4 |
| bvh.mini.Fenrir 0.39 | 6.6 | 9.1% | 2 |
| squidM.TentalceMeleeNano 1.1 | 8.4 | 5.2% | 0 |
| dl.BetterWalls 1.0 | 8.6 | 5.1% | 2 |
| sample.MyFirstRobot 1.0 | 10.0 | 3.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.7 | 94.6 | 28 / 35 | 6158 |
| 2 | 1 | 74.3 | 98.7 | 33 / 35 | 6705 |
| 3 | 1 | 71.4 | 90.5 | 26 / 35 | 5981 |
| 4 | 1 | 71.5 | 93.3 | 27 / 35 | 5695 |
| 5 | 1 | 71.6 | 91.4 | 27 / 35 | 5907 |
| 6 | 1 | 71.6 | 93.3 | 24 / 35 | 5841 |
| 7 | 1 | 71.8 | 92.7 | 29 / 35 | 5933 |
| 8 | 1 | 72.5 | 92.7 | 29 / 35 | 6188 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| bzdp.Pansy 2.1 | 66 | 97% |
| bvh.micro.Freya 0.3 | 51 | 98% |
| alpha.RainingFire 1.0 | 46 | 83% |
| mz.Cork 0.1 | 37 | 100% |
| m3thos.Eva02 0.7.1 | 18 | 94% |
| bvh.mini.Fenrir 0.39 | 14 | 100% |
| dl.BetterWalls 1.0 | 2 | 100% |
| sample.MyFirstRobot 1.0 | 1 | 100% |

Hadur died in 57 of 280 rounds, at a mean tick of 803. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| alpha.RainingFire 1.0 | 20 | 35% | 64 |
| bzdp.Pansy 2.1 | 10 | 18% | 67 |
| mz.Cork 0.1 | 8 | 14% | 39 |
| bvh.mini.Fenrir 0.39 | 8 | 14% | 23 |
| bvh.micro.Freya 0.3 | 6 | 11% | 38 |
| m3thos.Eva02 0.7.1 | 4 | 7% | 30 |
| sample.MyFirstRobot 1.0 | 1 | 2% | 6 |
| dl.BetterWalls 1.0 | 0 | 0% | 8 |
| squidM.TentalceMeleeNano 1.1 | 0 | 0% | 4 |

Posture (Hadur's M records, 265 rounds): 187269 melee ticks, 66418 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 56 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 56 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 62817 sent, 56534 reached their opponent, 10870 virtual hits (19.2% of those reached).

## Melee bench: F37

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 355 over 8 battles (44.4 per battle, most in one battle 48). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.3 | 89.9 | 219 / 280 | 1.91 | 19.9% | 47281 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 19.9% | 219 |
| com.syncleus.robocode.Dreadnaught 0.1 | 3.0 | 10.9% | 12 |
| germ.TheMind .2 | 3.9 | 9.9% | 8 |
| EBBU.Sim2 1.02 | 4.5 | 9.6% | 5 |
| agrach.Dalek 1.0 | 5.6 | 8.9% | 7 |
| stelo.UntouchableNano 1.3 | 6.3 | 8.8% | 13 |
| lmk.ACPFinal 0.1 | 6.8 | 8.5% | 10 |
| mb.Beast 0.1 | 7.0 | 8.3% | 3 |
| mn.nano.perceptual.Impact 1.3.0 | 7.6 | 8.0% | 2 |
| skm.Ryubot 1.0 | 9.4 | 7.2% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.7 | 87.9 | 27 / 35 | 5863 |
| 2 | 1 | 68.1 | 88.9 | 27 / 35 | 5220 |
| 3 | 1 | 71.7 | 96.5 | 32 / 35 | 6585 |
| 4 | 1 | 69.5 | 88.3 | 28 / 35 | 6134 |
| 5 | 1 | 69.7 | 90.8 | 28 / 35 | 5844 |
| 6 | 1 | 68.0 | 87.6 | 27 / 35 | 5474 |
| 7 | 1 | 69.9 | 93.0 | 26 / 35 | 6060 |
| 8 | 1 | 68.4 | 86.3 | 24 / 35 | 6101 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| com.syncleus.robocode.Dreadnaught 0.1 | 38 | 92% |
| germ.TheMind .2 | 37 | 95% |
| agrach.Dalek 1.0 | 35 | 97% |
| stelo.UntouchableNano 1.3 | 33 | 88% |
| mb.Beast 0.1 | 24 | 96% |
| EBBU.Sim2 1.02 | 24 | 88% |
| lmk.ACPFinal 0.1 | 22 | 95% |
| skm.Ryubot 1.0 | 19 | 100% |
| mn.nano.perceptual.Impact 1.3.0 | 2 | 100% |

Hadur died in 62 of 280 rounds, at a mean tick of 416. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| mn.nano.perceptual.Impact 1.3.0 | 14 | 23% | 22 |
| com.syncleus.robocode.Dreadnaught 0.1 | 11 | 18% | 51 |
| stelo.UntouchableNano 1.3 | 8 | 13% | 31 |
| EBBU.Sim2 1.02 | 7 | 11% | 32 |
| lmk.ACPFinal 0.1 | 7 | 11% | 29 |
| agrach.Dalek 1.0 | 6 | 10% | 47 |
| mb.Beast 0.1 | 5 | 8% | 30 |
| germ.TheMind .2 | 2 | 3% | 29 |
| skm.Ryubot 1.0 | 2 | 3% | 7 |

Posture (Hadur's M records, 265 rounds): 125469 melee ticks, 33245 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 70 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 70 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 41427 sent, 35339 reached their opponent, 9727 virtual hits (27.5% of those reached).

## Melee bench: F38

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 324 over 8 battles (40.5 per battle, most in one battle 49). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.1 | 88.7 | 168 / 280 | 2.02 | 19.0% | 39307 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 19.0% | 168 |
| justin.Mallais 14.0 | 2.0 | 15.5% | 58 |
| bvh.mini.Freya 0.55 | 3.0 | 13.0% | 19 |
| bts.mega.Gnarly 1.4 | 4.3 | 11.0% | 19 |
| cs.Wren 1.0 | 4.8 | 10.7% | 9 |
| kdf.KoulDestroyer 1.0 | 6.1 | 9.2% | 6 |
| davidalves.net.DuelistNanoMelee 1.01 | 7.0 | 7.3% | 0 |
| kawigi.spare.SpareParts 0.7.6nosnd | 8.0 | 6.3% | 2 |
| matt.UnderDark3 2.4.34 | 9.1 | 4.2% | 0 |
| bzdp.BoxCar 2.0 | 9.8 | 3.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 67.5 | 83.8 | 21 / 35 | 4488 |
| 2 | 1 | 69.8 | 88.9 | 24 / 35 | 5296 |
| 3 | 1 | 70.8 | 93.0 | 24 / 35 | 5433 |
| 4 | 1 | 67.8 | 85.1 | 20 / 35 | 4473 |
| 5 | 1 | 69.7 | 88.9 | 23 / 35 | 5130 |
| 6 | 1 | 68.8 | 90.8 | 19 / 35 | 4688 |
| 7 | 1 | 69.0 | 88.6 | 17 / 35 | 4854 |
| 8 | 1 | 69.2 | 90.5 | 20 / 35 | 4945 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| justin.Mallais 14.0 | 97 | 77% |
| bvh.mini.Freya 0.55 | 40 | 85% |
| bts.mega.Gnarly 1.4 | 36 | 78% |
| cs.Wren 1.0 | 18 | 89% |
| kdf.KoulDestroyer 1.0 | 9 | 78% |
| davidalves.net.DuelistNanoMelee 1.01 | 4 | 100% |
| kawigi.spare.SpareParts 0.7.6nosnd | 3 | 67% |
| matt.UnderDark3 2.4.34 | 1 | 100% |

Hadur died in 113 of 280 rounds, at a mean tick of 770. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| justin.Mallais 14.0 | 49 | 43% | 128 |
| bts.mega.Gnarly 1.4 | 18 | 16% | 48 |
| bvh.mini.Freya 0.55 | 16 | 14% | 33 |
| kdf.KoulDestroyer 1.0 | 14 | 12% | 19 |
| cs.Wren 1.0 | 6 | 5% | 29 |
| davidalves.net.DuelistNanoMelee 1.01 | 3 | 3% | 8 |
| bzdp.BoxCar 2.0 | 3 | 3% | 4 |
| kawigi.spare.SpareParts 0.7.6nosnd | 2 | 2% | 7 |
| matt.UnderDark3 2.4.34 | 1 | 1% | 3 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 267 rounds): 181363 melee ticks, 57565 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 42 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 42 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 57872 sent, 51027 reached their opponent, 10082 virtual hits (19.8% of those reached).

## Melee bench: F39

hadur117.Hadur 3.27bb against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 260 over 8 battles (32.5 per battle, most in one battle 40). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.2 | 92.2 | 206 / 280 | 1.62 | 23.0% | 46825 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 23.0% | 206 |
| bvh.fry.Freya 0.82 | 2.0 | 16.0% | 17 |
| az.Ololobot 0.2.4 | 3.0 | 14.0% | 49 |
| winamp32.micro.MicroMacro 1.0 | 4.3 | 9.7% | 1 |
| gimp.GimpBot 0.1 | 5.5 | 9.0% | 2 |
| apollokidd.ApolloKidd 0.9 | 5.8 | 8.7% | 1 |
| stelo.SoRobotNanoMelee 1.2 | 6.6 | 8.0% | 4 |
| whitesquare.robots.SkynetAdvanced 1.1 | 8.3 | 6.1% | 0 |
| dcs.Eater_of_Worlds 1.1.3-A | 8.6 | 5.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.9 | 91.4 | 25 / 35 | 5681 |
| 2 | 1 | 70.5 | 89.6 | 25 / 35 | 5767 |
| 3 | 1 | 71.3 | 91.4 | 25 / 35 | 6041 |
| 4 | 1 | 70.5 | 91.8 | 27 / 35 | 5486 |
| 5 | 1 | 72.6 | 96.1 | 30 / 35 | 6111 |
| 6 | 1 | 71.6 | 92.9 | 24 / 35 | 6073 |
| 7 | 1 | 71.3 | 93.6 | 25 / 35 | 5911 |
| 8 | 1 | 70.9 | 91.1 | 25 / 35 | 5755 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| az.Ololobot 0.2.4 | 97 | 80% |
| bvh.fry.Freya 0.82 | 94 | 96% |
| gimp.GimpBot 0.1 | 17 | 94% |
| winamp32.micro.MicroMacro 1.0 | 11 | 100% |
| stelo.SoRobotNanoMelee 1.2 | 7 | 86% |
| apollokidd.ApolloKidd 0.9 | 4 | 100% |
| whitesquare.robots.SkynetAdvanced 1.1 | 1 | 100% |

Hadur died in 74 of 280 rounds, at a mean tick of 983. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| az.Ololobot 0.2.4 | 28 | 38% | 115 |
| bvh.fry.Freya 0.82 | 26 | 35% | 88 |
| gimp.GimpBot 0.1 | 8 | 11% | 32 |
| stelo.SoRobotNanoMelee 1.2 | 5 | 7% | 9 |
| apollokidd.ApolloKidd 0.9 | 3 | 4% | 9 |
| winamp32.micro.MicroMacro 1.0 | 2 | 3% | 20 |
| whitesquare.robots.SkynetAdvanced 1.1 | 2 | 3% | 6 |
| dcs.Eater_of_Worlds 1.1.3-A | 0 | 0% | 1 |

Posture (Hadur's M records, 266 rounds): 201641 melee ticks, 109743 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 48 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 48 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 58474 sent, 52568 reached their opponent, 9422 virtual hits (17.9% of those reached).

## Melee bench: F40

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 290 over 8 battles (36.3 per battle, most in one battle 48). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.2 | 91.2 | 192 / 280 | 1.80 | 20.6% | 44502 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 20.6% | 192 |
| kawigi.mini.Coriantumr 1.1 | 2.3 | 14.4% | 39 |
| kano.gamma.KanoGamma 1.8 | 2.8 | 13.0% | 23 |
| mz.AntiGrav 1.0 | 4.5 | 10.9% | 7 |
| Polkwane.SmashMelee 1.0 | 4.6 | 10.3% | 5 |
| stelo.Randomness 1.0 | 6.0 | 9.2% | 10 |
| alpha.BlackIce 1.0 | 6.9 | 8.3% | 4 |
| amk.superstrike.SuperStrike 0.3 | 8.0 | 6.6% | 0 |
| testantiswapgun.AntiSwap 1.0 | 9.1 | 3.6% | 0 |
| sample.Corners 1.0 | 9.9 | 2.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.3 | 98.4 | 32 / 35 | 6512 |
| 2 | 1 | 70.5 | 89.2 | 21 / 35 | 5397 |
| 3 | 1 | 71.1 | 90.8 | 25 / 35 | 5469 |
| 4 | 1 | 70.1 | 88.9 | 21 / 35 | 5278 |
| 5 | 1 | 72.3 | 93.3 | 24 / 35 | 5922 |
| 6 | 1 | 72.4 | 94.3 | 27 / 35 | 5800 |
| 7 | 1 | 68.8 | 85.1 | 22 / 35 | 4930 |
| 8 | 1 | 70.1 | 89.2 | 20 / 35 | 5194 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kawigi.mini.Coriantumr 1.1 | 82 | 87% |
| kano.gamma.KanoGamma 1.8 | 62 | 85% |
| mz.AntiGrav 1.0 | 33 | 97% |
| Polkwane.SmashMelee 1.0 | 20 | 95% |
| stelo.Randomness 1.0 | 17 | 76% |
| alpha.BlackIce 1.0 | 3 | 33% |
| testantiswapgun.AntiSwap 1.0 | 2 | 100% |
| amk.superstrike.SuperStrike 0.3 | 1 | 100% |

Hadur died in 88 of 280 rounds, at a mean tick of 859. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kano.gamma.KanoGamma 1.8 | 25 | 28% | 84 |
| kawigi.mini.Coriantumr 1.1 | 25 | 28% | 79 |
| stelo.Randomness 1.0 | 11 | 13% | 36 |
| Polkwane.SmashMelee 1.0 | 9 | 10% | 23 |
| mz.AntiGrav 1.0 | 8 | 9% | 31 |
| alpha.BlackIce 1.0 | 6 | 7% | 11 |
| amk.superstrike.SuperStrike 0.3 | 3 | 3% | 11 |
| testantiswapgun.AntiSwap 1.0 | 1 | 1% | 4 |
| sample.Corners 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 264 rounds): 203606 melee ticks, 56791 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 81 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 81 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 63802 sent, 57171 reached their opponent, 11061 virtual hits (19.3% of those reached).

## Melee bench: F41

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 242 over 8 battles (30.3 per battle, most in one battle 36). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.3 | 88.4 | 166 / 280 | 2.04 | 18.9% | 37796 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 18.9% | 166 |
| eem.EvBotNG v12.8 | 2.0 | 15.5% | 67 |
| ary.Swarm 1.1 | 3.3 | 13.1% | 21 |
| lessonz.robocode.Oz 0.5.0 | 3.9 | 12.5% | 16 |
| simonton.nano.MeleeSeed 1.8 | 4.9 | 11.0% | 5 |
| shrub.Silver v048 | 6.1 | 8.9% | 2 |
| zyx.nano.Ant 1.1 | 6.9 | 7.6% | 1 |
| stelo.Mirror 1.1 | 8.3 | 5.3% | 2 |
| jsal.Jsalbot 1.0 | 8.8 | 5.1% | 0 |
| acogdev.alpha 0.2 | 10.0 | 2.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.4 | 87.0 | 22 / 35 | 4786 |
| 2 | 1 | 68.8 | 86.7 | 19 / 35 | 4797 |
| 3 | 1 | 67.9 | 82.9 | 17 / 35 | 4726 |
| 4 | 1 | 69.8 | 92.1 | 20 / 35 | 4680 |
| 5 | 1 | 70.4 | 92.7 | 23 / 35 | 4751 |
| 6 | 1 | 68.2 | 85.7 | 17 / 35 | 4541 |
| 7 | 1 | 70.2 | 90.2 | 23 / 35 | 5053 |
| 8 | 1 | 69.7 | 90.2 | 25 / 35 | 4462 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.EvBotNG v12.8 | 110 | 67% |
| lessonz.robocode.Oz 0.5.0 | 41 | 90% |
| ary.Swarm 1.1 | 32 | 91% |
| simonton.nano.MeleeSeed 1.8 | 21 | 100% |
| shrub.Silver v048 | 3 | 67% |
| zyx.nano.Ant 1.1 | 2 | 100% |
| jsal.Jsalbot 1.0 | 1 | 100% |

Hadur died in 114 of 280 rounds, at a mean tick of 886. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.EvBotNG v12.8 | 46 | 40% | 116 |
| ary.Swarm 1.1 | 25 | 22% | 51 |
| lessonz.robocode.Oz 0.5.0 | 23 | 20% | 51 |
| simonton.nano.MeleeSeed 1.8 | 14 | 12% | 37 |
| shrub.Silver v048 | 2 | 2% | 9 |
| zyx.nano.Ant 1.1 | 2 | 2% | 6 |
| stelo.Mirror 1.1 | 1 | 1% | 6 |
| jsal.Jsalbot 1.0 | 1 | 1% | 4 |

Posture (Hadur's M records, 267 rounds): 197285 melee ticks, 87921 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 63 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 63 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 63501 sent, 56641 reached their opponent, 8342 virtual hits (14.7% of those reached).

## Melee bench: F42

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 260 over 8 battles (32.5 per battle, most in one battle 39). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.2 | 94.2 | 215 / 280 | 1.52 | 21.5% | 50640 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 21.5% | 215 |
| wompi.Wallaby 5.1 | 2.3 | 14.9% | 32 |
| ara.Shera 0.88 | 3.3 | 13.3% | 21 |
| maribo.mini.MiniQuester 0.1 | 3.5 | 13.2% | 11 |
| amz.NanoClone 1.41 | 5.0 | 9.0% | 1 |
| maribo.IotaCT 1.1 | 6.8 | 6.5% | 0 |
| dsw.StaticD 1.0 | 6.9 | 6.3% | 0 |
| stelo.MirrorMicro 1.0 | 7.9 | 5.6% | 0 |
| mme.NikeEnhanced 2.0 | 8.5 | 5.4% | 0 |
| de.simpleworks.robocode.bots.swiBot 1.1 | 10.0 | 4.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.2 | 94.3 | 27 / 35 | 6253 |
| 2 | 1 | 72.4 | 94.6 | 27 / 35 | 6478 |
| 3 | 1 | 71.6 | 94.9 | 26 / 35 | 6047 |
| 4 | 1 | 72.9 | 96.2 | 28 / 35 | 6646 |
| 5 | 1 | 71.6 | 91.7 | 24 / 35 | 6220 |
| 6 | 1 | 72.9 | 96.5 | 29 / 35 | 6453 |
| 7 | 1 | 72.1 | 93.3 | 26 / 35 | 6120 |
| 8 | 1 | 72.2 | 92.4 | 28 / 35 | 6423 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| wompi.Wallaby 5.1 | 114 | 94% |
| maribo.mini.MiniQuester 0.1 | 70 | 93% |
| ara.Shera 0.88 | 48 | 81% |
| dsw.StaticD 1.0 | 3 | 100% |
| amz.NanoClone 1.41 | 1 | 100% |

Hadur died in 65 of 280 rounds, at a mean tick of 942. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| wompi.Wallaby 5.1 | 27 | 42% | 122 |
| ara.Shera 0.88 | 23 | 35% | 65 |
| maribo.mini.MiniQuester 0.1 | 10 | 15% | 70 |
| amz.NanoClone 1.41 | 3 | 5% | 5 |
| stelo.MirrorMicro 1.0 | 1 | 2% | 3 |
| maribo.IotaCT 1.1 | 1 | 2% | 2 |
| dsw.StaticD 1.0 | 0 | 0% | 10 |
| mme.NikeEnhanced 2.0 | 0 | 0% | 2 |
| de.simpleworks.robocode.bots.swiBot 1.1 | 0 | 0% | 1 |

Posture (Hadur's M records, 264 rounds): 213590 melee ticks, 72488 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 32 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 32 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 1.

Targeting waves (264 rounds): 64913 sent, 58584 reached their opponent, 10920 virtual hits (18.6% of those reached).

## Melee bench: F43

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 264 over 8 battles (33.0 per battle, most in one battle 48). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.6 | 81.7 | 84 / 280 | 2.64 | 17.0% | 36391 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| jk.melee.Neuromancer 7.12 | 1.0 | 20.2% | 172 |
| hadur117.Hadur 3.27bb | 2.0 | 17.0% | 84 |
| brainfade.melee.Dusk 0.44 | 3.5 | 12.4% | 17 |
| dummy.micro.Sparrow 2.5 | 4.1 | 11.3% | 5 |
| wcsv.melee.EngineerMelee 0.1 | 4.4 | 11.1% | 3 |
| Krabb.akim2.Akim2 1.1b | 6.1 | 9.2% | 0 |
| jab.DiamondStealer 5 | 7.4 | 7.3% | 0 |
| mz.NanoGod 2.02 | 7.5 | 7.7% | 1 |
| cvt.Firsty 1.0 | 9.0 | 3.4% | 0 |
| sample.SittingDuck 1.0 | 10.0 | 0.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 67.1 | 80.6 | 9 / 35 | 4333 |
| 2 | 2 | 68.2 | 82.5 | 14 / 35 | 4518 |
| 3 | 2 | 65.0 | 76.2 | 3 / 35 | 4185 |
| 4 | 2 | 67.4 | 81.0 | 9 / 35 | 4508 |
| 5 | 2 | 67.8 | 81.9 | 9 / 35 | 4627 |
| 6 | 2 | 68.6 | 83.5 | 13 / 35 | 4668 |
| 7 | 2 | 68.2 | 82.2 | 13 / 35 | 4854 |
| 8 | 2 | 68.5 | 86.0 | 14 / 35 | 4698 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| jk.melee.Neuromancer 7.12 | 108 | 43% |
| brainfade.melee.Dusk 0.44 | 32 | 75% |
| dummy.micro.Sparrow 2.5 | 11 | 91% |
| wcsv.melee.EngineerMelee 0.1 | 4 | 75% |
| Krabb.akim2.Akim2 1.1b | 1 | 100% |

Hadur died in 198 of 280 rounds, at a mean tick of 1333. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| jk.melee.Neuromancer 7.12 | 112 | 57% | 154 |
| brainfade.melee.Dusk 0.44 | 32 | 16% | 58 |
| dummy.micro.Sparrow 2.5 | 20 | 10% | 29 |
| wcsv.melee.EngineerMelee 0.1 | 16 | 8% | 20 |
| mz.NanoGod 2.02 | 8 | 4% | 9 |
| Krabb.akim2.Akim2 1.1b | 3 | 2% | 5 |
| jab.DiamondStealer 5 | 3 | 2% | 3 |
| cvt.Firsty 1.0 | 2 | 1% | 2 |
2 death(s) with no robot to name.

Posture (Hadur's M records, 268 rounds): 202470 melee ticks, 209219 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 27 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (268 rounds): longest scan gap while four or more were alive 27 ticks (268 rounds over 8); rounds whose longest gap at any count was over 8: 268; robots dropped as dead without a death event: 0.

Targeting waves (268 rounds): 63102 sent, 56406 reached their opponent, 9252 virtual hits (16.4% of those reached).

## Melee bench: F44

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 345 over 8 battles (43.1 per battle, most in one battle 52). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.8 | 95.4 | 226 / 280 | 1.41 | 22.1% | 50360 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 22.1% | 226 |
| stelo.Liblix 0.3.1 | 2.1 | 15.4% | 34 |
| tzu.TheArtOfWar 1.2 | 2.9 | 13.5% | 16 |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 4.5 | 9.5% | 1 |
| jwirde.Gort 2.0 | 4.9 | 9.2% | 2 |
| disan.Chair 2.2.0 | 5.9 | 7.7% | 0 |
| stf.PanzerGeneral 0.1 | 6.8 | 7.0% | 1 |
| wompi.Quokka 1.6 | 8.0 | 6.4% | 1 |
| amk.jointstrike.JointStrike 0.2 | 9.5 | 4.6% | 0 |
| sample.Crazy 1.0 | 9.5 | 4.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.9 | 97.5 | 28 / 35 | 6204 |
| 2 | 1 | 72.1 | 91.1 | 29 / 35 | 6094 |
| 3 | 1 | 73.6 | 97.5 | 31 / 35 | 6383 |
| 4 | 1 | 73.2 | 96.5 | 29 / 35 | 6503 |
| 5 | 1 | 72.6 | 95.9 | 28 / 35 | 6391 |
| 6 | 1 | 71.0 | 90.8 | 24 / 35 | 5926 |
| 7 | 1 | 73.5 | 97.1 | 28 / 35 | 6426 |
| 8 | 1 | 73.1 | 96.8 | 29 / 35 | 6433 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| stelo.Liblix 0.3.1 | 138 | 86% |
| tzu.TheArtOfWar 1.2 | 74 | 92% |
| jwirde.Gort 2.0 | 13 | 85% |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 11 | 91% |
| disan.Chair 2.2.0 | 10 | 100% |
| stf.PanzerGeneral 0.1 | 4 | 100% |
| sample.Crazy 1.0 | 3 | 100% |
| wompi.Quokka 1.6 | 1 | 100% |

Hadur died in 55 of 280 rounds, at a mean tick of 913. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| stelo.Liblix 0.3.1 | 27 | 49% | 136 |
| tzu.TheArtOfWar 1.2 | 14 | 25% | 70 |
| jwirde.Gort 2.0 | 5 | 9% | 29 |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 3 | 5% | 17 |
| stf.PanzerGeneral 0.1 | 2 | 4% | 6 |
| disan.Chair 2.2.0 | 1 | 2% | 9 |
| wompi.Quokka 1.6 | 1 | 2% | 6 |
| amk.jointstrike.JointStrike 0.2 | 1 | 2% | 4 |
| sample.Crazy 1.0 | 0 | 0% | 3 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 265 rounds): 199484 melee ticks, 81299 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 43 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 43 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 66525 sent, 60058 reached their opponent, 11541 virtual hits (19.2% of those reached).

## Melee bench: F45

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 307 over 8 battles (38.4 per battle, most in one battle 45). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.8 | 91.0 | 166 / 280 | 1.81 | 20.8% | 46974 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 20.8% | 166 |
| jje.BagPuss 1.2 | 2.5 | 12.3% | 11 |
| eem.IWillFireNoBullet v2.8 | 3.1 | 11.4% | 79 |
| myl.nano.Graviton 1.10 | 4.0 | 10.8% | 5 |
| sul.Lunar 1.1 | 4.5 | 10.6% | 13 |
| fm.claire 1.7 | 6.5 | 8.6% | 0 |
| pez.mini.ChironexFleckeri 0.5 | 7.1 | 8.4% | 4 |
| hvilela.HVilela 0.9 | 7.3 | 8.4% | 0 |
| wit.Deep7 2.0 | 9.1 | 4.8% | 2 |
| abud.ThirdRobo 1.0 | 9.9 | 4.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.6 | 93.3 | 20 / 35 | 6203 |
| 2 | 1 | 69.2 | 88.6 | 16 / 35 | 5355 |
| 3 | 1 | 71.3 | 90.5 | 21 / 35 | 6301 |
| 4 | 1 | 71.4 | 90.8 | 24 / 35 | 5847 |
| 5 | 1 | 71.5 | 93.7 | 22 / 35 | 5893 |
| 6 | 1 | 68.9 | 86.3 | 18 / 35 | 5407 |
| 7 | 1 | 71.7 | 92.4 | 24 / 35 | 5992 |
| 8 | 1 | 71.3 | 92.1 | 21 / 35 | 5976 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.IWillFireNoBullet v2.8 | 97 | 55% |
| jje.BagPuss 1.2 | 47 | 91% |
| sul.Lunar 1.1 | 25 | 80% |
| myl.nano.Graviton 1.10 | 24 | 83% |
| pez.mini.ChironexFleckeri 0.5 | 15 | 80% |
| wit.Deep7 2.0 | 9 | 100% |
| fm.claire 1.7 | 7 | 100% |
| hvilela.HVilela 0.9 | 2 | 100% |

Hadur died in 114 of 280 rounds, at a mean tick of 1700. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.IWillFireNoBullet v2.8 | 52 | 46% | 0 |
| jje.BagPuss 1.2 | 18 | 16% | 88 |
| sul.Lunar 1.1 | 18 | 16% | 63 |
| myl.nano.Graviton 1.10 | 9 | 8% | 46 |
| pez.mini.ChironexFleckeri 0.5 | 6 | 5% | 29 |
| fm.claire 1.7 | 6 | 5% | 19 |
| hvilela.HVilela 0.9 | 4 | 4% | 15 |
| wit.Deep7 2.0 | 1 | 1% | 15 |
| abud.ThirdRobo 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 265 rounds): 265715 melee ticks, 119897 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 41 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 41 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 78251 sent, 71940 reached their opponent, 10162 virtual hits (14.1% of those reached).

## Melee bench: F46

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 269 over 8 battles (33.6 per battle, most in one battle 38). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.6 | 83.5 | 96 / 280 | 2.49 | 17.0% | 35904 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.6 | 17.0% | 96 |
| kc.mini.Mirage 0.2 | 2.0 | 16.5% | 74 |
| rsalesc.melee.Medina 0.4.5 | 2.4 | 16.5% | 92 |
| cx.Princess 1.0 | 4.5 | 10.3% | 14 |
| mz.MicroSheep 1.0 | 4.9 | 9.6% | 2 |
| sadoner.killer 0.2 | 5.6 | 9.3% | 2 |
| arthord.NanoSatanMelee Beta | 7.1 | 7.3% | 0 |
| jeremyreeder.collective.Prophet 5 | 8.0 | 5.9% | 0 |
| kurios.DOSexe .9a | 8.9 | 4.8% | 0 |
| mbro.Detektor3 0.1.1 | 10.0 | 2.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 3 | 64.9 | 80.3 | 7 / 35 | 4333 |
| 2 | 1 | 66.9 | 83.8 | 14 / 35 | 4458 |
| 3 | 1 | 67.1 | 85.1 | 13 / 35 | 4605 |
| 4 | 1 | 67.0 | 84.4 | 13 / 35 | 4663 |
| 5 | 2 | 66.0 | 81.3 | 12 / 35 | 4514 |
| 6 | 2 | 65.8 | 80.6 | 13 / 35 | 4212 |
| 7 | 1 | 67.7 | 87.3 | 15 / 35 | 4436 |
| 8 | 2 | 67.6 | 84.8 | 9 / 35 | 4683 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kc.mini.Mirage 0.2 | 78 | 71% |
| rsalesc.melee.Medina 0.4.5 | 61 | 44% |
| cx.Princess 1.0 | 7 | 43% |
| arthord.NanoSatanMelee Beta | 5 | 100% |
| mz.MicroSheep 1.0 | 4 | 75% |
| sadoner.killer 0.2 | 4 | 75% |

Hadur died in 184 of 280 rounds, at a mean tick of 956. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rsalesc.melee.Medina 0.4.5 | 71 | 39% | 103 |
| kc.mini.Mirage 0.2 | 66 | 36% | 117 |
| cx.Princess 1.0 | 16 | 9% | 20 |
| sadoner.killer 0.2 | 13 | 7% | 16 |
| mz.MicroSheep 1.0 | 7 | 4% | 10 |
| arthord.NanoSatanMelee Beta | 5 | 3% | 6 |
| jeremyreeder.collective.Prophet 5 | 3 | 2% | 5 |
| kurios.DOSexe .9a | 3 | 2% | 3 |

Posture (Hadur's M records, 269 rounds): 198590 melee ticks, 108121 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 58 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (269 rounds): longest scan gap while four or more were alive 58 ticks (269 rounds over 8); rounds whose longest gap at any count was over 8: 269; robots dropped as dead without a death event: 0.

Targeting waves (269 rounds): 56900 sent, 50204 reached their opponent, 7197 virtual hits (14.3% of those reached).

