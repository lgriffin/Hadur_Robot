# Bench suite: melee-census-317.txt

## Melee bench: F01

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 278 over 8 battles (34.8 per battle, most in one battle 40). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.0 | 87.1 | 140 / 280 | 2.16 | 18.6% | 44363 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| voidious.Diamond 1.8.28 | 1.5 | 18.6% | 111 |
| hadur117.Hadur 3.27aa | 1.5 | 18.6% | 140 |
| sgp.JollyNinja 3.53 | 3.8 | 11.4% | 16 |
| simonton.nano.WeekendObsession_Melee 1.0 | 4.1 | 11.3% | 6 |
| mz.MicroGodMelee 1 | 5.0 | 10.6% | 8 |
| lorneswork.Predator 1.0 | 5.1 | 10.5% | 2 |
| adt.Ar2 1.0 | 7.0 | 7.0% | 0 |
| kawigi.sbf.FloodSonnet 0.9 | 8.3 | 4.9% | 0 |
| skm.butterfly 1.0 | 8.8 | 4.3% | 0 |
| mym.EdgeStalker 1.0 | 10.0 | 2.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 67.3 | 81.6 | 14 / 35 | 5439 |
| 2 | 1 | 70.0 | 90.2 | 20 / 35 | 5578 |
| 3 | 1 | 69.6 | 87.9 | 21 / 35 | 5378 |
| 4 | 1 | 69.5 | 88.9 | 16 / 35 | 5863 |
| 5 | 2 | 69.8 | 90.8 | 15 / 35 | 5781 |
| 6 | 2 | 66.9 | 81.3 | 15 / 35 | 4965 |
| 7 | 1 | 70.5 | 90.5 | 20 / 35 | 6043 |
| 8 | 2 | 68.6 | 85.7 | 19 / 35 | 5316 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| voidious.Diamond 1.8.28 | 149 | 62% |
| sgp.JollyNinja 3.53 | 32 | 75% |
| simonton.nano.WeekendObsession_Melee 1.0 | 10 | 90% |
| mz.MicroGodMelee 1 | 7 | 71% |
| lorneswork.Predator 1.0 | 6 | 100% |
| adt.Ar2 1.0 | 3 | 100% |
| skm.butterfly 1.0 | 1 | 100% |

Hadur died in 142 of 280 rounds, at a mean tick of 1206. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| voidious.Diamond 1.8.28 | 74 | 52% | 174 |
| sgp.JollyNinja 3.53 | 20 | 14% | 34 |
| simonton.nano.WeekendObsession_Melee 1.0 | 17 | 12% | 27 |
| lorneswork.Predator 1.0 | 16 | 11% | 24 |
| mz.MicroGodMelee 1 | 7 | 5% | 13 |
| adt.Ar2 1.0 | 5 | 4% | 5 |
| kawigi.sbf.FloodSonnet 0.9 | 1 | 1% | 1 |
| skm.butterfly 1.0 | 0 | 0% | 2 |
2 death(s) with no robot to name.

Posture (Hadur's M records, 267 rounds): 179755 melee ticks, 268930 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 56 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 56 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 57008 sent, 50451 reached their opponent, 9743 virtual hits (19.3% of those reached).

## Melee bench: F02

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 421 over 8 battles (52.6 per battle, most in one battle 61). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.1 | 89.8 | 176 / 280 | 1.92 | 20.0% | 43541 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 20.0% | 176 |
| pulsar.PulsarMax 0.8.9 | 2.3 | 14.0% | 41 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 2.9 | 12.9% | 25 |
| lrem.micro.SpikeSoldier 0.4 | 3.9 | 11.3% | 4 |
| com.cohesiva.robocode.ManOwaR 1.0 | 5.5 | 9.8% | 7 |
| fnc.bandit.Bandit 5.2.0 | 6.4 | 8.4% | 3 |
| sch.Simone 0.3d | 7.0 | 8.0% | 14 |
| Noran.BitchingElk 0.054 | 7.1 | 7.2% | 8 |
| stelo.PatternRobot 1.0 | 9.3 | 4.7% | 2 |
| fullsail.SweetTea 1.1 | 9.8 | 3.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.1 | 96.8 | 29 / 35 | 6248 |
| 2 | 1 | 70.8 | 92.7 | 24 / 35 | 5262 |
| 3 | 1 | 69.6 | 89.2 | 19 / 35 | 5372 |
| 4 | 1 | 69.2 | 88.9 | 19 / 35 | 5001 |
| 5 | 1 | 69.9 | 90.2 | 22 / 35 | 5442 |
| 6 | 1 | 69.6 | 88.3 | 22 / 35 | 5325 |
| 7 | 1 | 69.3 | 85.1 | 21 / 35 | 5350 |
| 8 | 1 | 69.7 | 87.3 | 20 / 35 | 5541 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| pulsar.PulsarMax 0.8.9 | 68 | 74% |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 65 | 77% |
| com.cohesiva.robocode.ManOwaR 1.0 | 29 | 93% |
| lrem.micro.SpikeSoldier 0.4 | 21 | 90% |
| Noran.BitchingElk 0.054 | 20 | 85% |
| sch.Simone 0.3d | 12 | 83% |
| fnc.bandit.Bandit 5.2.0 | 5 | 60% |

Hadur died in 105 of 280 rounds, at a mean tick of 939. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pulsar.PulsarMax 0.8.9 | 37 | 35% | 91 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 26 | 25% | 79 |
| sch.Simone 0.3d | 10 | 10% | 21 |
| lrem.micro.SpikeSoldier 0.4 | 10 | 10% | 17 |
| com.cohesiva.robocode.ManOwaR 1.0 | 7 | 7% | 30 |
| fnc.bandit.Bandit 5.2.0 | 6 | 6% | 14 |
| Noran.BitchingElk 0.054 | 4 | 4% | 20 |
| stelo.PatternRobot 1.0 | 4 | 4% | 5 |
| fullsail.SweetTea 1.1 | 1 | 1% | 2 |

Posture (Hadur's M records, 266 rounds): 217125 melee ticks, 71319 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 87 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 87 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 75218 sent, 68887 reached their opponent, 10862 virtual hits (15.8% of those reached).

## Melee bench: F03

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 271 over 8 battles (33.9 per battle, most in one battle 42). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.0 | 93.7 | 233 / 280 | 1.57 | 21.6% | 55798 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 21.6% | 233 |
| radnor.DoctorBob 1.42 | 2.6 | 13.3% | 14 |
| kawigi.nano.Lib 1.0 | 3.1 | 12.8% | 7 |
| vuen.Cake 2.51 | 3.3 | 12.7% | 20 |
| urdos.URDOS 1.3 | 5.0 | 9.2% | 3 |
| adt.Ar1 2.1 | 6.3 | 7.7% | 2 |
| oa.weak.FlyMk1 0.1 | 7.6 | 6.1% | 1 |
| ghent.ArthurPanzergon 1.0.0 | 7.8 | 6.3% | 0 |
| de.simpleworks.robocode.bots.swiBot 1.0 | 8.9 | 5.3% | 0 |
| bwbaugh.nano.Tirunculus 0.0.0a | 9.5 | 5.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.1 | 94.6 | 30 / 35 | 6770 |
| 2 | 1 | 71.9 | 94.3 | 29 / 35 | 6762 |
| 3 | 1 | 70.8 | 90.2 | 28 / 35 | 6636 |
| 4 | 1 | 72.9 | 94.9 | 30 / 35 | 7479 |
| 5 | 1 | 72.2 | 93.3 | 29 / 35 | 7106 |
| 6 | 1 | 72.3 | 96.2 | 29 / 35 | 6895 |
| 7 | 1 | 71.6 | 90.5 | 27 / 35 | 6994 |
| 8 | 1 | 72.7 | 95.6 | 31 / 35 | 7156 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| vuen.Cake 2.51 | 102 | 92% |
| radnor.DoctorBob 1.42 | 79 | 99% |
| kawigi.nano.Lib 1.0 | 56 | 96% |
| adt.Ar1 2.1 | 3 | 67% |
| de.simpleworks.robocode.bots.swiBot 1.0 | 3 | 100% |
| oa.weak.FlyMk1 0.1 | 2 | 100% |

Hadur died in 48 of 280 rounds, at a mean tick of 725. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| radnor.DoctorBob 1.42 | 13 | 27% | 69 |
| vuen.Cake 2.51 | 11 | 23% | 100 |
| bwbaugh.nano.Tirunculus 0.0.0a | 8 | 17% | 10 |
| kawigi.nano.Lib 1.0 | 7 | 15% | 63 |
| urdos.URDOS 1.3 | 7 | 15% | 12 |
| adt.Ar1 2.1 | 2 | 4% | 7 |
| oa.weak.FlyMk1 0.1 | 0 | 0% | 10 |
| ghent.ArthurPanzergon 1.0.0 | 0 | 0% | 3 |
| de.simpleworks.robocode.bots.swiBot 1.0 | 0 | 0% | 3 |

Posture (Hadur's M records, 266 rounds): 166859 melee ticks, 53579 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 44 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 44 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 50026 sent, 43629 reached their opponent, 10628 virtual hits (24.4% of those reached).

## Melee bench: F04

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 236 over 8 battles (29.5 per battle, most in one battle 34). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.9 | 88.2 | 80 / 280 | 2.06 | 18.9% | 49481 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 21.4% | 171 |
| hadur117.Hadur 3.27aa | 2.0 | 18.9% | 80 |
| apc.LeeroyJenkins2 1.0 | 3.0 | 13.7% | 14 |
| TNT.TNT 0.99.1 | 4.3 | 10.3% | 11 |
| josago.Jorgito 0.16 | 4.8 | 9.4% | 4 |
| css.Delitioner 0.11 | 6.4 | 6.9% | 0 |
| tj.zombie1n 1.0.1 | 6.6 | 6.7% | 0 |
| rampancy.Durandal 2.1d | 8.1 | 5.3% | 0 |
| spin.Bugstard 0.012b | 9.3 | 4.0% | 0 |
| sp.Nanos.Ember 1.1 | 9.6 | 3.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 69.7 | 87.6 | 9 / 35 | 6084 |
| 2 | 2 | 69.9 | 88.9 | 10 / 35 | 6155 |
| 3 | 2 | 70.2 | 88.9 | 11 / 35 | 6122 |
| 4 | 2 | 70.2 | 88.3 | 10 / 35 | 6585 |
| 5 | 2 | 69.1 | 88.3 | 8 / 35 | 6073 |
| 6 | 2 | 69.4 | 86.7 | 10 / 35 | 5969 |
| 7 | 2 | 69.7 | 87.0 | 12 / 35 | 6029 |
| 8 | 2 | 70.7 | 90.2 | 10 / 35 | 6464 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 167 | 28% |
| apc.LeeroyJenkins2 1.0 | 28 | 79% |
| TNT.TNT 0.99.1 | 13 | 62% |
| josago.Jorgito 0.16 | 6 | 50% |
| tj.zombie1n 1.0.1 | 1 | 100% |

Hadur died in 200 of 280 rounds, at a mean tick of 2152. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 143 | 72% | 190 |
| apc.LeeroyJenkins2 1.0 | 30 | 15% | 53 |
| TNT.TNT 0.99.1 | 15 | 8% | 23 |
| josago.Jorgito 0.16 | 8 | 4% | 10 |
| css.Delitioner 0.11 | 2 | 1% | 2 |
| sp.Nanos.Ember 1.1 | 1 | 1% | 1 |
| rampancy.Durandal 2.1d | 1 | 1% | 1 |

Posture (Hadur's M records, 268 rounds): 251189 melee ticks, 345353 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 80 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (268 rounds): longest scan gap while four or more were alive 80 ticks (268 rounds over 8); rounds whose longest gap at any count was over 8: 268; robots dropped as dead without a death event: 0.

Targeting waves (268 rounds): 75561 sent, 68958 reached their opponent, 9932 virtual hits (14.4% of those reached).

## Melee bench: F05

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 275 over 8 battles (34.4 per battle, most in one battle 46). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 65.0 | 80.0 | 55 / 280 | 2.80 | 15.7% | 32923 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| cb.fire.Firestarter 2.0f | 1.1 | 18.4% | 144 |
| justin.DemonicRage 3.4 | 2.4 | 15.9% | 57 |
| hadur117.Hadur 3.27aa | 2.5 | 15.7% | 55 |
| wompi.Numbat 2.1 | 4.0 | 12.6% | 22 |
| ms.Ares 0.19 | 5.5 | 9.3% | 0 |
| axeBots.HataMoto 3.09 | 5.5 | 9.0% | 2 |
| davidalves.net.DuelistMicroMelee 1.4 | 7.5 | 5.4% | 0 |
| supersample.SuperBoxBot 1.0 | 7.8 | 5.4% | 0 |
| GarmBox.Oranges 1.0 | 9.0 | 4.2% | 0 |
| Queens_teamrobot.UltraRazor 1.0 | 9.8 | 4.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 3 | 64.1 | 78.1 | 8 / 35 | 3919 |
| 2 | 3 | 65.7 | 80.3 | 7 / 35 | 4379 |
| 3 | 2 | 65.3 | 81.3 | 6 / 35 | 4073 |
| 4 | 3 | 62.8 | 72.1 | 6 / 35 | 4145 |
| 5 | 2 | 65.7 | 81.6 | 8 / 35 | 4176 |
| 6 | 3 | 64.1 | 77.8 | 6 / 35 | 3833 |
| 7 | 1 | 67.4 | 87.9 | 10 / 35 | 4357 |
| 8 | 3 | 64.8 | 80.6 | 4 / 35 | 4041 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| cb.fire.Firestarter 2.0f | 57 | 21% |
| justin.DemonicRage 3.4 | 52 | 56% |
| wompi.Numbat 2.1 | 20 | 50% |
| axeBots.HataMoto 3.09 | 4 | 75% |
| ms.Ares 0.19 | 1 | 100% |

Hadur died in 225 of 280 rounds, at a mean tick of 1033. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| cb.fire.Firestarter 2.0f | 78 | 35% | 93 |
| justin.DemonicRage 3.4 | 77 | 34% | 104 |
| wompi.Numbat 2.1 | 44 | 20% | 52 |
| ms.Ares 0.19 | 11 | 5% | 13 |
| axeBots.HataMoto 3.09 | 7 | 3% | 10 |
| Queens_teamrobot.UltraRazor 1.0 | 3 | 1% | 3 |
| supersample.SuperBoxBot 1.0 | 3 | 1% | 3 |
| davidalves.net.DuelistMicroMelee 1.4 | 1 | 0% | 1 |
| GarmBox.Oranges 1.0 | 1 | 0% | 1 |

Posture (Hadur's M records, 267 rounds): 205307 melee ticks, 101947 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 88 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 88 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 61677 sent, 55005 reached their opponent, 8480 virtual hits (15.4% of those reached).

## Melee bench: F06

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 338 over 8 battles (42.3 per battle, most in one battle 47). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.8 | 92.7 | 203 / 280 | 1.65 | 21.0% | 47682 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 21.0% | 203 |
| jekl.StoneGhost 0.7 | 2.3 | 14.5% | 22 |
| origin.SleepSiphon 1.7b | 2.8 | 13.8% | 35 |
| pe.minimelee.SandboxMiniMelee 1.1 | 4.0 | 12.0% | 13 |
| mld.Wisdom 1.0 | 5.0 | 10.1% | 0 |
| gg.Wolverine 2.0 | 6.0 | 8.1% | 4 |
| ers.nano.hawk.HawkLA 3.0m | 7.1 | 6.8% | 5 |
| spinnercat.Omen 1.0 | 8.3 | 5.8% | 0 |
| DBall.NUKE 0.1 | 8.6 | 5.4% | 0 |
| sample.Fire 1.0 | 10.0 | 2.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.4 | 93.7 | 29 / 35 | 6005 |
| 2 | 1 | 69.6 | 86.0 | 20 / 35 | 5424 |
| 3 | 1 | 71.6 | 93.0 | 22 / 35 | 6131 |
| 4 | 1 | 71.4 | 92.1 | 24 / 35 | 5903 |
| 5 | 1 | 72.7 | 94.9 | 27 / 35 | 6082 |
| 6 | 1 | 73.0 | 95.6 | 28 / 35 | 6396 |
| 7 | 1 | 72.2 | 94.3 | 27 / 35 | 6068 |
| 8 | 1 | 71.4 | 92.4 | 26 / 35 | 5673 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| jekl.StoneGhost 0.7 | 91 | 93% |
| origin.SleepSiphon 1.7b | 73 | 90% |
| pe.minimelee.SandboxMiniMelee 1.1 | 33 | 88% |
| gg.Wolverine 2.0 | 12 | 83% |
| mld.Wisdom 1.0 | 8 | 100% |
| ers.nano.hawk.HawkLA 3.0m | 5 | 80% |
| spinnercat.Omen 1.0 | 1 | 100% |

Hadur died in 79 of 280 rounds, at a mean tick of 882. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| origin.SleepSiphon 1.7b | 29 | 37% | 96 |
| jekl.StoneGhost 0.7 | 22 | 28% | 91 |
| pe.minimelee.SandboxMiniMelee 1.1 | 13 | 16% | 41 |
| mld.Wisdom 1.0 | 5 | 6% | 16 |
| gg.Wolverine 2.0 | 3 | 4% | 15 |
| ers.nano.hawk.HawkLA 3.0m | 3 | 4% | 13 |
| DBall.NUKE 0.1 | 2 | 3% | 6 |
| spinnercat.Omen 1.0 | 0 | 0% | 2 |
2 death(s) with no robot to name.

Posture (Hadur's M records, 268 rounds): 198243 melee ticks, 67135 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 57 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (268 rounds): longest scan gap while four or more were alive 57 ticks (268 rounds over 8); rounds whose longest gap at any count was over 8: 268; robots dropped as dead without a death event: 0.

Targeting waves (268 rounds): 59536 sent, 53261 reached their opponent, 11396 virtual hits (21.4% of those reached).

## Melee bench: F07

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 217 over 8 battles (27.1 per battle, most in one battle 37). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.9 | 95.0 | 201 / 280 | 1.45 | 22.1% | 56399 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 22.1% | 201 |
| rsalesc.melee.Monk 0.3.6c | 2.4 | 16.5% | 37 |
| rtk.Tachikoma 1.0 | 2.6 | 16.0% | 36 |
| oog.melee.CapuletDroid 1.1 | 4.0 | 11.7% | 5 |
| franzor.Lizt 1.3.1 | 5.0 | 10.0% | 1 |
| lrem.micro.MoggFanatic 0.2 | 6.4 | 8.0% | 0 |
| exauge.GateKeeper 1.1.121g | 6.6 | 7.3% | 0 |
| skm.PateranBotlock2 1.0 | 8.0 | 4.5% | 0 |
| sample.Target 1.0 | 9.0 | 2.1% | 0 |
| drd.Dreadknoght 0.9 | 10.0 | 1.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.4 | 96.5 | 27 / 35 | 7213 |
| 2 | 1 | 73.4 | 93.0 | 23 / 35 | 6982 |
| 3 | 1 | 73.4 | 94.3 | 22 / 35 | 7003 |
| 4 | 1 | 73.8 | 95.6 | 26 / 35 | 6912 |
| 5 | 1 | 74.2 | 96.2 | 27 / 35 | 7181 |
| 6 | 1 | 73.2 | 93.0 | 24 / 35 | 6789 |
| 7 | 1 | 73.5 | 94.3 | 23 / 35 | 6856 |
| 8 | 1 | 75.0 | 97.5 | 29 / 35 | 7463 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rtk.Tachikoma 1.0 | 111 | 79% |
| rsalesc.melee.Monk 0.3.6c | 76 | 68% |
| oog.melee.CapuletDroid 1.1 | 47 | 96% |
| franzor.Lizt 1.3.1 | 15 | 93% |
| lrem.micro.MoggFanatic 0.2 | 2 | 100% |

Hadur died in 79 of 280 rounds, at a mean tick of 1293. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rtk.Tachikoma 1.0 | 42 | 53% | 121 |
| rsalesc.melee.Monk 0.3.6c | 27 | 34% | 88 |
| oog.melee.CapuletDroid 1.1 | 7 | 9% | 58 |
| exauge.GateKeeper 1.1.121g | 2 | 3% | 5 |
| franzor.Lizt 1.3.1 | 1 | 1% | 1 |
| lrem.micro.MoggFanatic 0.2 | 0 | 0% | 4 |

Posture (Hadur's M records, 264 rounds): 231749 melee ticks, 186774 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 25 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 25 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 68747 sent, 62338 reached their opponent, 11911 virtual hits (19.1% of those reached).

## Melee bench: F08

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 466 over 8 battles (58.3 per battle, most in one battle 64). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.3 | 92.7 | 192 / 280 | 1.66 | 20.2% | 41523 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 20.2% | 192 |
| tm.Yuugao 1.0 | 2.6 | 13.1% | 33 |
| shrub.Vapour v159 | 2.6 | 12.8% | 29 |
| Krabb.sliNk.Garm 0.9u | 3.8 | 11.4% | 18 |
| com.spp.robocode.MostlyHarmless 010 | 5.3 | 9.4% | 4 |
| m3thos.Eva00 1.1 | 6.4 | 8.5% | 0 |
| jwst.DAD.DarkAndDarker 1.1 | 6.8 | 7.7% | 3 |
| qualidafial.MajorDick 1.0.1 | 7.6 | 6.6% | 0 |
| zyx.nano.BacillusComma 1.0 | 9.4 | 5.1% | 0 |
| SHAM.WOW 1.4 | 9.6 | 5.0% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.6 | 97.1 | 28 / 35 | 5345 |
| 2 | 1 | 69.2 | 89.5 | 21 / 35 | 5007 |
| 3 | 1 | 70.6 | 92.7 | 22 / 35 | 5484 |
| 4 | 1 | 69.9 | 93.0 | 24 / 35 | 4947 |
| 5 | 1 | 68.5 | 87.6 | 16 / 35 | 5167 |
| 6 | 1 | 70.5 | 93.0 | 27 / 35 | 5298 |
| 7 | 1 | 70.0 | 92.1 | 24 / 35 | 4957 |
| 8 | 1 | 71.8 | 96.5 | 30 / 35 | 5318 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| tm.Yuugao 1.0 | 84 | 74% |
| shrub.Vapour v159 | 55 | 75% |
| Krabb.sliNk.Garm 0.9u | 44 | 75% |
| com.spp.robocode.MostlyHarmless 010 | 30 | 97% |
| jwst.DAD.DarkAndDarker 1.1 | 14 | 86% |
| m3thos.Eva00 1.1 | 7 | 100% |
| qualidafial.MajorDick 1.0.1 | 4 | 100% |
| SHAM.WOW 1.4 | 2 | 100% |
| zyx.nano.BacillusComma 1.0 | 1 | 100% |

Hadur died in 89 of 280 rounds, at a mean tick of 906. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| tm.Yuugao 1.0 | 26 | 29% | 95 |
| shrub.Vapour v159 | 26 | 29% | 60 |
| Krabb.sliNk.Garm 0.9u | 17 | 19% | 42 |
| com.spp.robocode.MostlyHarmless 010 | 7 | 8% | 33 |
| jwst.DAD.DarkAndDarker 1.1 | 5 | 6% | 26 |
| m3thos.Eva00 1.1 | 4 | 4% | 12 |
| zyx.nano.BacillusComma 1.0 | 3 | 3% | 6 |
| qualidafial.MajorDick 1.0.1 | 1 | 1% | 1 |
| SHAM.WOW 1.4 | 0 | 0% | 5 |

Posture (Hadur's M records, 265 rounds): 197009 melee ticks, 66861 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 63 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 63 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 62586 sent, 55878 reached their opponent, 9666 virtual hits (17.3% of those reached).

## Melee bench: F09

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 358 over 8 battles (44.8 per battle, most in one battle 52). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 65.1 | 78.9 | 109 / 280 | 2.90 | 16.3% | 31403 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| positive.Portia 1.26e | 1.3 | 16.7% | 99 |
| hadur117.Hadur 3.27aa | 1.9 | 16.3% | 109 |
| kc.micro.Figment 1.0 | 2.9 | 13.9% | 35 |
| yagami.Tidus 0.11 | 4.4 | 10.7% | 1 |
| pedersen.Grishnakh 1.0 | 5.3 | 9.9% | 11 |
| mc2.enemy.Original 0.9 | 5.5 | 9.6% | 23 |
| dft.Calliope 5.6 | 6.9 | 7.8% | 2 |
| step.nanoPri 1.0 | 8.1 | 6.0% | 0 |
| robar.nano.Assertive_Melee 0.2 | 9.0 | 4.8% | 0 |
| rdm.Dueler 0.4x | 9.9 | 4.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 64.8 | 79.7 | 10 / 35 | 3799 |
| 2 | 2 | 66.8 | 81.9 | 17 / 35 | 4140 |
| 3 | 2 | 65.0 | 79.7 | 12 / 35 | 3634 |
| 4 | 3 | 61.9 | 71.1 | 10 / 35 | 3331 |
| 5 | 1 | 67.4 | 83.5 | 19 / 35 | 4338 |
| 6 | 1 | 67.2 | 83.5 | 17 / 35 | 4396 |
| 7 | 2 | 64.7 | 78.4 | 12 / 35 | 3991 |
| 8 | 2 | 63.0 | 73.3 | 12 / 35 | 3774 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| positive.Portia 1.26e | 67 | 61% |
| kc.micro.Figment 1.0 | 41 | 80% |
| mc2.enemy.Original 0.9 | 16 | 63% |
| yagami.Tidus 0.11 | 14 | 93% |
| pedersen.Grishnakh 1.0 | 11 | 64% |
| dft.Calliope 5.6 | 6 | 83% |

Hadur died in 172 of 280 rounds, at a mean tick of 795. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| positive.Portia 1.26e | 47 | 27% | 91 |
| kc.micro.Figment 1.0 | 37 | 22% | 70 |
| mc2.enemy.Original 0.9 | 30 | 17% | 42 |
| yagami.Tidus 0.11 | 26 | 15% | 35 |
| pedersen.Grishnakh 1.0 | 15 | 9% | 18 |
| robar.nano.Assertive_Melee 0.2 | 7 | 4% | 8 |
| rdm.Dueler 0.4x | 4 | 2% | 4 |
| dft.Calliope 5.6 | 3 | 2% | 9 |
| step.nanoPri 1.0 | 3 | 2% | 3 |

Posture (Hadur's M records, 268 rounds): 192246 melee ticks, 74227 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 41 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (268 rounds): longest scan gap while four or more were alive 41 ticks (268 rounds over 8); rounds whose longest gap at any count was over 8: 268; robots dropped as dead without a death event: 1.

Targeting waves (268 rounds): 62245 sent, 55910 reached their opponent, 7955 virtual hits (14.2% of those reached).

## Melee bench: F10

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 394 over 8 battles (49.3 per battle, most in one battle 63). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.0 | 95.4 | 225 / 280 | 1.42 | 21.2% | 48684 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 21.2% | 225 |
| DTF.Kludgy 1.2b | 2.1 | 14.5% | 35 |
| ne.Chimera 1.2 | 3.3 | 12.8% | 7 |
| ejb.Polaris 1.0.1 | 3.6 | 12.2% | 8 |
| vStar.RAFzilla 2.15 | 5.1 | 10.2% | 4 |
| tvv.micro.Antares 1.1.1 | 5.9 | 9.4% | 0 |
| kurios.DOSexe .9b | 7.5 | 5.6% | 0 |
| Grystrion.RandomTrackerNOREV 1.0 | 8.1 | 5.1% | 0 |
| sam.Samspin 1.0 | 8.4 | 5.1% | 1 |
| donjezza.Muncho 1.0 | 10.0 | 3.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.9 | 93.3 | 25 / 35 | 5772 |
| 2 | 1 | 71.4 | 93.0 | 27 / 35 | 6184 |
| 3 | 1 | 72.4 | 95.6 | 29 / 35 | 6346 |
| 4 | 1 | 72.6 | 96.5 | 30 / 35 | 6220 |
| 5 | 1 | 72.1 | 96.5 | 29 / 35 | 5996 |
| 6 | 1 | 71.6 | 94.6 | 27 / 35 | 5858 |
| 7 | 1 | 72.6 | 97.5 | 29 / 35 | 6186 |
| 8 | 1 | 72.0 | 95.9 | 29 / 35 | 6122 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| DTF.Kludgy 1.2b | 96 | 83% |
| ejb.Polaris 1.0.1 | 68 | 96% |
| ne.Chimera 1.2 | 42 | 98% |
| vStar.RAFzilla 2.15 | 22 | 100% |
| tvv.micro.Antares 1.1.1 | 12 | 100% |
| kurios.DOSexe .9b | 3 | 100% |
| sam.Samspin 1.0 | 1 | 0% |
| Grystrion.RandomTrackerNOREV 1.0 | 1 | 100% |
| donjezza.Muncho 1.0 | 1 | 100% |

Hadur died in 55 of 280 rounds, at a mean tick of 887. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| DTF.Kludgy 1.2b | 27 | 49% | 101 |
| ne.Chimera 1.2 | 14 | 25% | 51 |
| ejb.Polaris 1.0.1 | 6 | 11% | 62 |
| kurios.DOSexe .9b | 3 | 5% | 14 |
| Grystrion.RandomTrackerNOREV 1.0 | 2 | 4% | 5 |
| vStar.RAFzilla 2.15 | 1 | 2% | 25 |
| tvv.micro.Antares 1.1.1 | 1 | 2% | 14 |
| sam.Samspin 1.0 | 1 | 2% | 6 |
| donjezza.Muncho 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 266 rounds): 191495 melee ticks, 79037 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 41 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 41 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 60783 sent, 54176 reached their opponent, 9575 virtual hits (17.7% of those reached).

## Melee bench: F11

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 366 over 8 battles (45.8 per battle, most in one battle 60). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.1 | 85.6 | 133 / 280 | 2.30 | 17.8% | 34234 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.1 | 17.8% | 133 |
| rz.Aleph 0.34 | 1.9 | 16.5% | 78 |
| cx.mini.Nimrod 0.55 | 3.3 | 12.0% | 19 |
| djc.DynaBot 0.1.1 | 4.0 | 10.5% | 16 |
| rdt199.Warlord 0.73 | 5.6 | 9.5% | 20 |
| br2.MobyDickBot 1.6 | 5.9 | 8.5% | 6 |
| uji.YellohFellah 1.0 | 6.6 | 8.0% | 8 |
| KiraNL.Chupacabra 0.4 | 7.8 | 7.2% | 0 |
| jeremyreeder.Vincent 2011.12.09 | 9.3 | 5.2% | 0 |
| stelo.MirrorNano 1.3 | 9.6 | 4.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 67.1 | 85.7 | 17 / 35 | 4167 |
| 2 | 1 | 66.5 | 85.4 | 15 / 35 | 3967 |
| 3 | 1 | 67.4 | 86.0 | 17 / 35 | 4332 |
| 4 | 1 | 67.8 | 86.7 | 18 / 35 | 4465 |
| 5 | 1 | 66.9 | 85.1 | 15 / 35 | 4449 |
| 6 | 1 | 68.2 | 87.3 | 19 / 35 | 4513 |
| 7 | 2 | 64.3 | 79.4 | 13 / 35 | 3727 |
| 8 | 1 | 68.8 | 88.9 | 19 / 35 | 4614 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rz.Aleph 0.34 | 82 | 70% |
| cx.mini.Nimrod 0.55 | 28 | 64% |
| rdt199.Warlord 0.73 | 23 | 83% |
| uji.YellohFellah 1.0 | 17 | 88% |
| djc.DynaBot 0.1.1 | 15 | 93% |
| br2.MobyDickBot 1.6 | 10 | 80% |
| jeremyreeder.Vincent 2011.12.09 | 2 | 100% |

Hadur died in 148 of 280 rounds, at a mean tick of 867. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rz.Aleph 0.34 | 61 | 41% | 119 |
| rdt199.Warlord 0.73 | 27 | 18% | 48 |
| cx.mini.Nimrod 0.55 | 23 | 16% | 42 |
| djc.DynaBot 0.1.1 | 17 | 11% | 29 |
| br2.MobyDickBot 1.6 | 9 | 6% | 19 |
| uji.YellohFellah 1.0 | 7 | 5% | 14 |
| KiraNL.Chupacabra 0.4 | 3 | 2% | 4 |
| jeremyreeder.Vincent 2011.12.09 | 1 | 1% | 2 |
| stelo.MirrorNano 1.3 | 0 | 0% | 2 |

Posture (Hadur's M records, 266 rounds): 205713 melee ticks, 61304 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 63 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 63 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 65503 sent, 58955 reached their opponent, 7655 virtual hits (13.0% of those reached).

## Melee bench: F12

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 324 over 8 battles (40.5 per battle, most in one battle 54). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.2 | 87.5 | 179 / 280 | 2.12 | 18.6% | 33355 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 18.6% | 179 |
| bts.wiki.RipCurl 0.9b | 2.5 | 13.9% | 34 |
| nat.PallasHawk 1.0 | 3.1 | 12.7% | 33 |
| darkcanuck.Leon 1.01 | 3.4 | 12.4% | 18 |
| brainfade.melee.Genghis 0.36 | 5.1 | 10.4% | 8 |
| jrm.Test0 1.0 | 5.9 | 8.2% | 2 |
| cs.sheldor.Talon 1.1 | 7.3 | 6.9% | 1 |
| jp.Perpy 16.0 | 8.1 | 6.4% | 2 |
| stuff.Vlad 0.1 | 9.3 | 5.3% | 0 |
| jaybot.bots.Oddball 4.0 | 9.4 | 5.1% | 3 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 67.4 | 84.8 | 21 / 35 | 4100 |
| 2 | 1 | 71.0 | 95.6 | 29 / 35 | 4694 |
| 3 | 1 | 69.6 | 92.4 | 21 / 35 | 4270 |
| 4 | 1 | 68.5 | 90.2 | 24 / 35 | 3908 |
| 5 | 1 | 66.7 | 83.5 | 20 / 35 | 4029 |
| 6 | 1 | 67.9 | 83.8 | 23 / 35 | 4494 |
| 7 | 1 | 67.9 | 86.3 | 21 / 35 | 4034 |
| 8 | 1 | 66.6 | 83.8 | 20 / 35 | 3826 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| bts.wiki.RipCurl 0.9b | 71 | 82% |
| nat.PallasHawk 1.0 | 63 | 73% |
| darkcanuck.Leon 1.01 | 53 | 92% |
| brainfade.melee.Genghis 0.36 | 18 | 89% |
| jaybot.bots.Oddball 4.0 | 4 | 100% |
| cs.sheldor.Talon 1.1 | 2 | 100% |
| jrm.Test0 1.0 | 2 | 100% |
| stuff.Vlad 0.1 | 1 | 100% |
| jp.Perpy 16.0 | 1 | 100% |

Hadur died in 101 of 280 rounds, at a mean tick of 673. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| nat.PallasHawk 1.0 | 27 | 27% | 75 |
| bts.wiki.RipCurl 0.9b | 17 | 17% | 49 |
| jrm.Test0 1.0 | 16 | 16% | 26 |
| brainfade.melee.Genghis 0.36 | 15 | 15% | 31 |
| darkcanuck.Leon 1.01 | 14 | 14% | 74 |
| jaybot.bots.Oddball 4.0 | 5 | 5% | 7 |
| jp.Perpy 16.0 | 3 | 3% | 5 |
| cs.sheldor.Talon 1.1 | 3 | 3% | 5 |
| stuff.Vlad 0.1 | 1 | 1% | 6 |

Posture (Hadur's M records, 265 rounds): 168168 melee ticks, 55741 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 80 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 80 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 56585 sent, 49977 reached their opponent, 7920 virtual hits (15.8% of those reached).

## Melee bench: F13

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 300 over 8 battles (37.5 per battle, most in one battle 47). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.0 | 80.8 | 116 / 280 | 2.73 | 16.5% | 35809 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| ags.Glacier 0.2.11 | 1.5 | 16.7% | 51 |
| hadur117.Hadur 3.27aa | 1.9 | 16.5% | 116 |
| mn.Combat 3.25.0 | 2.6 | 15.4% | 74 |
| shinh.Entangled 0.3 | 4.1 | 12.0% | 25 |
| gh.micro.Gruweltje 0.7 | 4.9 | 11.4% | 12 |
| stelo.Wang 1.0 | 6.4 | 7.3% | 1 |
| apc.Colossus2 0.17 | 6.6 | 7.8% | 1 |
| maribo.FollowFire 1 | 8.4 | 4.9% | 0 |
| ayk.WallHugger 1.0 | 8.9 | 4.5% | 0 |
| sample.Tracker 1.0 | 9.8 | 3.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 3 | 65.8 | 79.4 | 16 / 35 | 4300 |
| 2 | 2 | 65.1 | 80.3 | 12 / 35 | 4122 |
| 3 | 1 | 67.6 | 84.1 | 20 / 35 | 4906 |
| 4 | 3 | 64.4 | 78.1 | 8 / 35 | 4442 |
| 5 | 2 | 66.8 | 80.6 | 15 / 35 | 4676 |
| 6 | 2 | 64.5 | 76.2 | 13 / 35 | 4218 |
| 7 | 1 | 66.5 | 83.8 | 17 / 35 | 4419 |
| 8 | 1 | 67.0 | 83.5 | 15 / 35 | 4726 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| ags.Glacier 0.2.11 | 68 | 78% |
| mn.Combat 3.25.0 | 56 | 75% |
| shinh.Entangled 0.3 | 24 | 63% |
| gh.micro.Gruweltje 0.7 | 5 | 60% |
| apc.Colossus2 0.17 | 2 | 100% |
| stelo.Wang 1.0 | 1 | 100% |

Hadur died in 164 of 280 rounds, at a mean tick of 740. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| ags.Glacier 0.2.11 | 49 | 30% | 93 |
| mn.Combat 3.25.0 | 37 | 23% | 77 |
| shinh.Entangled 0.3 | 32 | 20% | 51 |
| gh.micro.Gruweltje 0.7 | 26 | 16% | 34 |
| stelo.Wang 1.0 | 7 | 4% | 8 |
| maribo.FollowFire 1 | 7 | 4% | 7 |
| apc.Colossus2 0.17 | 4 | 2% | 6 |
| ayk.WallHugger 1.0 | 2 | 1% | 2 |

Posture (Hadur's M records, 266 rounds): 182701 melee ticks, 69341 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 49 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 49 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 53149 sent, 46316 reached their opponent, 7235 virtual hits (15.6% of those reached).

## Melee bench: F14

hadur117.Hadur 3.27aa against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 280 over 8 battles (35.0 per battle, most in one battle 41). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.6 | 97.0 | 257 / 280 | 1.24 | 24.8% | 51849 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 24.8% | 257 |
| simonton.micro.Sprout 1.1.3 | 2.0 | 16.8% | 15 |
| Lo_Ian.Gandalf_V4 4.0 | 3.8 | 10.9% | 1 |
| sanyi.mikrobi.Roberto 1.0 | 3.8 | 11.2% | 3 |
| co.edu.usb.rc.LidisTron 1.0 | 4.9 | 10.1% | 1 |
| sheldor.micro.PointInLineRRAL 1.0 | 6.3 | 8.9% | 3 |
| dmh.robocode.robot.RedDwarf 0.4 | 6.4 | 9.0% | 0 |
| pa.Improved 1.0 | 8.0 | 6.7% | 0 |
| sample.TrackFire 1.0 | 9.0 | 1.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.9 | 93.6 | 32 / 35 | 6351 |
| 2 | 1 | 73.7 | 97.5 | 32 / 35 | 6547 |
| 3 | 1 | 73.9 | 98.6 | 33 / 35 | 6447 |
| 4 | 1 | 73.4 | 96.1 | 31 / 35 | 6501 |
| 5 | 1 | 74.1 | 99.3 | 34 / 35 | 6687 |
| 6 | 1 | 74.0 | 96.8 | 33 / 35 | 6610 |
| 7 | 1 | 73.2 | 96.8 | 31 / 35 | 6173 |
| 8 | 1 | 73.5 | 97.1 | 31 / 35 | 6533 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| simonton.micro.Sprout 1.1.3 | 150 | 96% |
| sanyi.mikrobi.Roberto 1.0 | 40 | 100% |
| co.edu.usb.rc.LidisTron 1.0 | 28 | 100% |
| sheldor.micro.PointInLineRRAL 1.0 | 26 | 96% |
| Lo_Ian.Gandalf_V4 4.0 | 12 | 92% |
| pa.Improved 1.0 | 7 | 100% |
| dmh.robocode.robot.RedDwarf 0.4 | 2 | 100% |

Hadur died in 23 of 280 rounds, at a mean tick of 649. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| simonton.micro.Sprout 1.1.3 | 12 | 52% | 153 |
| co.edu.usb.rc.LidisTron 1.0 | 3 | 13% | 17 |
| Lo_Ian.Gandalf_V4 4.0 | 3 | 13% | 13 |
| sample.TrackFire 1.0 | 2 | 9% | 2 |
| sanyi.mikrobi.Roberto 1.0 | 1 | 4% | 38 |
| sheldor.micro.PointInLineRRAL 1.0 | 1 | 4% | 31 |
| dmh.robocode.robot.RedDwarf 0.4 | 1 | 4% | 13 |
| pa.Improved 1.0 | 0 | 0% | 9 |

Posture (Hadur's M records, 264 rounds): 162250 melee ticks, 67284 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 40 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 40 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 47325 sent, 41676 reached their opponent, 10074 virtual hits (24.2% of those reached).

## Melee bench: F15

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 347 over 8 battles (43.4 per battle, most in one battle 53). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.0 | 85.7 | 160 / 280 | 2.29 | 19.0% | 43021 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 19.0% | 160 |
| kawigi.micro.Shiz 1.1 | 2.4 | 14.0% | 34 |
| emp.Yngwie 1.11 | 3.1 | 13.1% | 46 |
| mld.DustBunny 3.8 | 3.5 | 12.5% | 9 |
| cb.nano.Insomnia 1.0 | 5.4 | 10.5% | 6 |
| kawigi.robot.Girl 1.2 | 5.6 | 9.1% | 22 |
| Grystrion.TrackerWO 1.0 | 7.4 | 6.6% | 0 |
| lambdaxy.TBot 0.1 | 7.8 | 6.1% | 0 |
| divineomega.TrialBot 0.003 | 9.0 | 5.2% | 3 |
| com.cgarias.rc.AdvancedTrackerII 1.0 | 9.9 | 3.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 66.4 | 78.1 | 15 / 35 | 5197 |
| 2 | 1 | 69.5 | 87.0 | 21 / 35 | 5408 |
| 3 | 1 | 70.1 | 88.9 | 20 / 35 | 5724 |
| 4 | 1 | 68.7 | 84.4 | 19 / 35 | 5336 |
| 5 | 1 | 70.8 | 90.5 | 25 / 35 | 5748 |
| 6 | 1 | 69.4 | 86.0 | 22 / 35 | 5375 |
| 7 | 1 | 70.0 | 87.9 | 22 / 35 | 5380 |
| 8 | 1 | 67.1 | 82.5 | 16 / 35 | 4853 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| emp.Yngwie 1.11 | 76 | 80% |
| kawigi.micro.Shiz 1.1 | 44 | 86% |
| mld.DustBunny 3.8 | 31 | 100% |
| kawigi.robot.Girl 1.2 | 18 | 72% |
| cb.nano.Insomnia 1.0 | 15 | 93% |
| divineomega.TrialBot 0.003 | 2 | 100% |
| lambdaxy.TBot 0.1 | 1 | 100% |

Hadur died in 120 of 280 rounds, at a mean tick of 865. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| emp.Yngwie 1.11 | 36 | 30% | 107 |
| cb.nano.Insomnia 1.0 | 21 | 18% | 26 |
| kawigi.micro.Shiz 1.1 | 18 | 15% | 45 |
| mld.DustBunny 3.8 | 15 | 13% | 49 |
| kawigi.robot.Girl 1.2 | 15 | 13% | 21 |
| divineomega.TrialBot 0.003 | 6 | 5% | 17 |
| Grystrion.TrackerWO 1.0 | 6 | 5% | 9 |
| lambdaxy.TBot 0.1 | 3 | 3% | 6 |

Posture (Hadur's M records, 266 rounds): 215078 melee ticks, 68980 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 50 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 50 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 2.

Targeting waves (266 rounds): 68783 sent, 62366 reached their opponent, 9944 virtual hits (15.9% of those reached).

## Melee bench: F16

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 330 over 8 battles (41.3 per battle, most in one battle 51). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.3 | 91.2 | 198 / 280 | 1.79 | 20.7% | 47489 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 20.7% | 198 |
| gh.Griezel 0.5.2 | 2.1 | 15.4% | 42 |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 2.9 | 13.7% | 7 |
| techdude.forest.FlamingForest 1.1 | 4.8 | 10.1% | 25 |
| bvh.fnr.Fenrir 0.36l | 4.9 | 9.5% | 2 |
| tvv.nano.Polaris 1.2 | 5.6 | 8.7% | 3 |
| stelo.IntrinsicVolatility 1.4 | 6.9 | 7.4% | 1 |
| repositorio.NanoStep 1.0 | 8.8 | 4.9% | 1 |
| asd.Cthulhu 1.3 | 8.8 | 5.1% | 0 |
| divineomega.DivineBot 1.9.4.5 | 9.4 | 4.5% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.4 | 94.9 | 26 / 35 | 6265 |
| 2 | 1 | 71.8 | 92.7 | 23 / 35 | 6319 |
| 3 | 1 | 71.3 | 89.8 | 24 / 35 | 6360 |
| 4 | 1 | 71.1 | 90.8 | 25 / 35 | 5874 |
| 5 | 1 | 70.2 | 87.0 | 25 / 35 | 5666 |
| 6 | 1 | 71.0 | 90.8 | 23 / 35 | 5912 |
| 7 | 1 | 71.1 | 91.7 | 26 / 35 | 5503 |
| 8 | 1 | 71.2 | 92.1 | 26 / 35 | 5590 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| gh.Griezel 0.5.2 | 116 | 86% |
| techdude.forest.FlamingForest 1.1 | 54 | 89% |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 28 | 86% |
| bvh.fnr.Fenrir 0.36l | 17 | 88% |
| tvv.nano.Polaris 1.2 | 6 | 100% |
| divineomega.DivineBot 1.9.4.5 | 3 | 100% |
| stelo.IntrinsicVolatility 1.4 | 2 | 100% |

Hadur died in 82 of 280 rounds, at a mean tick of 986. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| gh.Griezel 0.5.2 | 29 | 35% | 124 |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 17 | 21% | 38 |
| techdude.forest.FlamingForest 1.1 | 15 | 18% | 59 |
| bvh.fnr.Fenrir 0.36l | 12 | 15% | 26 |
| stelo.IntrinsicVolatility 1.4 | 4 | 5% | 8 |
| tvv.nano.Polaris 1.2 | 2 | 2% | 11 |
| divineomega.DivineBot 1.9.4.5 | 2 | 2% | 10 |
| asd.Cthulhu 1.3 | 1 | 1% | 3 |

Posture (Hadur's M records, 265 rounds): 223728 melee ticks, 104231 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 57 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 57 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 71333 sent, 65057 reached their opponent, 10464 virtual hits (16.1% of those reached).

## Melee bench: F17

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 348 over 8 battles (43.5 per battle, most in one battle 54). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.8 | 88.9 | 175 / 280 | 2.00 | 20.3% | 48964 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 20.3% | 175 |
| oog.melee.Mercutio 1.0 | 2.6 | 13.2% | 42 |
| et.Predator 1.8 | 2.9 | 13.2% | 21 |
| cx.BlestPain 1.41 | 3.5 | 12.3% | 30 |
| ahf.NanoAndrew .4 | 5.3 | 10.2% | 6 |
| maribo.melee.BMV 0.1 | 6.3 | 8.8% | 3 |
| nic.Nicator 2.4 | 6.5 | 8.7% | 3 |
| edu.otg.spr.TheTeacher 1.2 | 8.3 | 5.7% | 0 |
| tex.Longbot 0.4 | 8.8 | 5.3% | 0 |
| goblin.Bender 2.4 | 10.0 | 2.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.4 | 90.5 | 19 / 35 | 5650 |
| 2 | 1 | 70.4 | 87.6 | 24 / 35 | 5876 |
| 3 | 1 | 71.2 | 92.1 | 22 / 35 | 6247 |
| 4 | 1 | 70.5 | 84.8 | 20 / 35 | 6537 |
| 5 | 1 | 71.1 | 89.8 | 20 / 35 | 6313 |
| 6 | 1 | 71.3 | 90.5 | 26 / 35 | 6009 |
| 7 | 1 | 71.3 | 90.2 | 23 / 35 | 6347 |
| 8 | 1 | 69.9 | 86.0 | 21 / 35 | 5985 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| oog.melee.Mercutio 1.0 | 66 | 79% |
| cx.BlestPain 1.41 | 62 | 82% |
| et.Predator 1.8 | 57 | 91% |
| ahf.NanoAndrew .4 | 12 | 100% |
| nic.Nicator 2.4 | 5 | 80% |
| edu.otg.spr.TheTeacher 1.2 | 3 | 100% |
| maribo.melee.BMV 0.1 | 2 | 50% |

Hadur died in 105 of 280 rounds, at a mean tick of 929. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| oog.melee.Mercutio 1.0 | 34 | 32% | 79 |
| et.Predator 1.8 | 26 | 25% | 69 |
| cx.BlestPain 1.41 | 21 | 20% | 78 |
| ahf.NanoAndrew .4 | 9 | 9% | 24 |
| maribo.melee.BMV 0.1 | 9 | 9% | 12 |
| nic.Nicator 2.4 | 4 | 4% | 9 |
| tex.Longbot 0.4 | 2 | 2% | 2 |
| edu.otg.spr.TheTeacher 1.2 | 0 | 0% | 6 |
| goblin.Bender 2.4 | 0 | 0% | 1 |

Posture (Hadur's M records, 264 rounds): 209974 melee ticks, 139753 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 64 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 64 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 67748 sent, 61348 reached their opponent, 12120 virtual hits (19.8% of those reached).

## Melee bench: F18

hadur117.Hadur 3.27aa against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 435 over 8 battles (54.4 per battle, most in one battle 64). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.8 | 92.9 | 217 / 280 | 1.56 | 22.9% | 40741 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 22.9% | 217 |
| agd.Mooserwirt2 2.7 | 2.1 | 13.7% | 25 |
| uji.DBH 1.1 | 3.0 | 12.4% | 10 |
| sigterm.Sigterm 1.0 | 4.4 | 10.7% | 14 |
| ratosh.Nobo 0.21 | 5.3 | 9.7% | 6 |
| spinnercat.Robovirus 2.718 | 5.6 | 9.6% | 2 |
| kawigi.mini.Fhqwhgads 1.1 | 6.6 | 8.7% | 3 |
| WarfaJibril.Jibril_Warfa_Andromeda 1.11 | 8.4 | 6.4% | 0 |
| stelo.WangRobot 1.0 | 8.6 | 5.9% | 3 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.8 | 91.1 | 29 / 35 | 5107 |
| 2 | 1 | 71.1 | 94.6 | 28 / 35 | 5065 |
| 3 | 1 | 71.1 | 93.6 | 29 / 35 | 4958 |
| 4 | 1 | 70.5 | 93.6 | 26 / 35 | 4892 |
| 5 | 1 | 70.7 | 93.2 | 24 / 35 | 5283 |
| 6 | 1 | 70.7 | 91.1 | 28 / 35 | 5347 |
| 7 | 1 | 71.0 | 93.2 | 28 / 35 | 5053 |
| 8 | 1 | 70.6 | 93.2 | 25 / 35 | 5036 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| agd.Mooserwirt2 2.7 | 68 | 85% |
| uji.DBH 1.1 | 64 | 94% |
| sigterm.Sigterm 1.0 | 43 | 86% |
| ratosh.Nobo 0.21 | 20 | 90% |
| spinnercat.Robovirus 2.718 | 18 | 94% |
| stelo.WangRobot 1.0 | 13 | 100% |
| kawigi.mini.Fhqwhgads 1.1 | 8 | 88% |
| WarfaJibril.Jibril_Warfa_Andromeda 1.11 | 5 | 100% |

Hadur died in 64 of 280 rounds, at a mean tick of 786. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| agd.Mooserwirt2 2.7 | 17 | 27% | 69 |
| sigterm.Sigterm 1.0 | 13 | 20% | 44 |
| uji.DBH 1.1 | 10 | 16% | 49 |
| kawigi.mini.Fhqwhgads 1.1 | 8 | 13% | 25 |
| ratosh.Nobo 0.21 | 7 | 11% | 33 |
| WarfaJibril.Jibril_Warfa_Andromeda 1.11 | 5 | 8% | 14 |
| spinnercat.Robovirus 2.718 | 3 | 5% | 31 |
| stelo.WangRobot 1.0 | 1 | 2% | 10 |

Posture (Hadur's M records, 264 rounds): 167794 melee ticks, 72596 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 49 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 49 ticks (263 rounds over 8); rounds whose longest gap at any count was over 8: 263; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 51387 sent, 45710 reached their opponent, 9791 virtual hits (21.4% of those reached).

## Melee bench: F19

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 408 over 8 battles (51.0 per battle, most in one battle 64). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.3 | 98.5 | 268 / 280 | 1.13 | 23.2% | 53571 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 23.2% | 268 |
| davidalves.net.DuelistMiniMelee 1.2 | 2.0 | 14.6% | 4 |
| mld.Infinity 2.2 | 3.0 | 12.7% | 7 |
| krillr.mini.JointStrike 2.0.0 | 4.5 | 11.2% | 0 |
| erdnis.Rover 0.3 | 4.5 | 11.0% | 1 |
| patson.PatsonTestBot 1.0 | 6.3 | 7.9% | 1 |
| mbh.Mbh 0.1 | 7.1 | 7.3% | 0 |
| pac.ABC 2.1 | 7.8 | 6.2% | 0 |
| pbg.R2D2 1.0 | 8.9 | 5.1% | 0 |
| pedersen.Moron 2.0 | 10.0 | 1.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.7 | 99.0 | 33 / 35 | 6211 |
| 2 | 1 | 74.4 | 98.7 | 34 / 35 | 6782 |
| 3 | 1 | 74.6 | 99.4 | 34 / 35 | 6738 |
| 4 | 1 | 74.2 | 98.4 | 33 / 35 | 6600 |
| 5 | 1 | 73.4 | 94.9 | 31 / 35 | 6388 |
| 6 | 1 | 74.2 | 97.8 | 33 / 35 | 6754 |
| 7 | 1 | 74.7 | 100.0 | 35 / 35 | 6853 |
| 8 | 1 | 75.2 | 100.0 | 35 / 35 | 7245 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| davidalves.net.DuelistMiniMelee 1.2 | 155 | 99% |
| mld.Infinity 2.2 | 41 | 100% |
| krillr.mini.JointStrike 2.0.0 | 34 | 100% |
| erdnis.Rover 0.3 | 20 | 95% |
| patson.PatsonTestBot 1.0 | 9 | 89% |
| pac.ABC 2.1 | 6 | 100% |
| pbg.R2D2 1.0 | 3 | 100% |
| mbh.Mbh 0.1 | 3 | 100% |

Hadur died in 12 of 280 rounds, at a mean tick of 643. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| erdnis.Rover 0.3 | 3 | 25% | 41 |
| krillr.mini.JointStrike 2.0.0 | 3 | 25% | 36 |
| patson.PatsonTestBot 1.0 | 3 | 25% | 22 |
| davidalves.net.DuelistMiniMelee 1.2 | 2 | 17% | 91 |
| mld.Infinity 2.2 | 1 | 8% | 41 |
| mbh.Mbh 0.1 | 0 | 0% | 16 |
| pac.ABC 2.1 | 0 | 0% | 12 |
| pbg.R2D2 1.0 | 0 | 0% | 7 |

Posture (Hadur's M records, 264 rounds): 164465 melee ticks, 56515 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 54 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 54 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 1.

Targeting waves (264 rounds): 54332 sent, 48073 reached their opponent, 10803 virtual hits (22.5% of those reached).

## Melee bench: F20

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 303 over 8 battles (37.9 per battle, most in one battle 45). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.9 | 95.0 | 225 / 280 | 1.45 | 22.3% | 52943 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 22.3% | 225 |
| trm.Wrekt 1.1.6.f | 2.0 | 14.8% | 27 |
| fwb.Nine 1.0.1 | 3.4 | 11.3% | 12 |
| catcat20.Rabbit 0.001 | 4.1 | 10.7% | 11 |
| nz.jdc.nano.GridFu 1.0 | 4.5 | 10.5% | 3 |
| m3thos.mini.Eva01 0.5.5 | 6.1 | 8.4% | 1 |
| djdjdj.NanoSkunk10 1.0 | 7.5 | 6.4% | 0 |
| bayen.nut.Squirrel 1.615 | 7.8 | 6.5% | 1 |
| ntc.ControlledChaos 1.1.4 | 8.6 | 5.5% | 0 |
| sample.MyFirstJuniorRobot 1.0 | 10.0 | 3.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.0 | 95.2 | 29 / 35 | 6518 |
| 2 | 1 | 72.7 | 92.7 | 26 / 35 | 6856 |
| 3 | 1 | 72.8 | 94.9 | 28 / 35 | 6527 |
| 4 | 1 | 72.4 | 92.4 | 28 / 35 | 6647 |
| 5 | 1 | 73.0 | 96.2 | 28 / 35 | 6646 |
| 6 | 1 | 73.7 | 98.1 | 30 / 35 | 6760 |
| 7 | 1 | 72.6 | 94.3 | 27 / 35 | 6373 |
| 8 | 1 | 73.1 | 96.5 | 29 / 35 | 6616 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| trm.Wrekt 1.1.6.f | 120 | 89% |
| fwb.Nine 1.0.1 | 60 | 93% |
| catcat20.Rabbit 0.001 | 46 | 91% |
| nz.jdc.nano.GridFu 1.0 | 8 | 100% |
| m3thos.mini.Eva01 0.5.5 | 5 | 100% |
| sample.MyFirstJuniorRobot 1.0 | 2 | 100% |
| bayen.nut.Squirrel 1.615 | 2 | 100% |
| ntc.ControlledChaos 1.1.4 | 2 | 100% |
| djdjdj.NanoSkunk10 1.0 | 1 | 100% |

Hadur died in 55 of 280 rounds, at a mean tick of 947. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| trm.Wrekt 1.1.6.f | 31 | 56% | 113 |
| catcat20.Rabbit 0.001 | 11 | 20% | 73 |
| fwb.Nine 1.0.1 | 7 | 13% | 25 |
| bayen.nut.Squirrel 1.615 | 3 | 5% | 12 |
| nz.jdc.nano.GridFu 1.0 | 2 | 4% | 19 |
| m3thos.mini.Eva01 0.5.5 | 1 | 2% | 21 |
| djdjdj.NanoSkunk10 1.0 | 0 | 0% | 6 |
| sample.MyFirstJuniorRobot 1.0 | 0 | 0% | 4 |
| ntc.ControlledChaos 1.1.4 | 0 | 0% | 2 |

Posture (Hadur's M records, 265 rounds): 211714 melee ticks, 78854 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 48 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 48 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 65473 sent, 59070 reached their opponent, 12935 virtual hits (21.9% of those reached).

## Melee bench: F21

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 252 over 8 battles (31.5 per battle, most in one battle 37). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.7 | 95.8 | 225 / 280 | 1.38 | 21.9% | 49859 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 21.9% | 225 |
| eem.EvBot v4.6.16 | 2.0 | 15.8% | 42 |
| dummy.mini.Scimitar 1.01 | 3.0 | 13.7% | 4 |
| cf.RiO.RiOx 4.2.1 | 4.0 | 11.3% | 3 |
| eld.Hmm 1.0 | 5.1 | 8.3% | 6 |
| oa.weak.BotherBot 0.1 | 5.9 | 7.7% | 0 |
| PSW.Relentless 0.1 | 7.6 | 6.0% | 0 |
| fire219.CatBot 1.0 | 7.9 | 5.7% | 0 |
| el.JumpShoot 0.2 | 8.6 | 5.4% | 0 |
| arthord.MannyPacquiao Beta | 9.9 | 4.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.2 | 94.3 | 27 / 35 | 5932 |
| 2 | 1 | 72.7 | 97.1 | 28 / 35 | 6013 |
| 3 | 1 | 72.2 | 92.7 | 29 / 35 | 6396 |
| 4 | 1 | 74.1 | 99.4 | 33 / 35 | 6788 |
| 5 | 1 | 72.4 | 95.9 | 27 / 35 | 6004 |
| 6 | 1 | 72.9 | 94.9 | 27 / 35 | 6599 |
| 7 | 1 | 72.5 | 94.9 | 26 / 35 | 6171 |
| 8 | 1 | 72.7 | 97.1 | 28 / 35 | 5956 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.EvBot v4.6.16 | 177 | 85% |
| dummy.mini.Scimitar 1.01 | 36 | 94% |
| cf.RiO.RiOx 4.2.1 | 31 | 94% |
| eld.Hmm 1.0 | 12 | 67% |
| el.JumpShoot 0.2 | 2 | 100% |
| arthord.MannyPacquiao Beta | 1 | 100% |
| oa.weak.BotherBot 0.1 | 1 | 100% |

Hadur died in 55 of 280 rounds, at a mean tick of 1158. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.EvBot v4.6.16 | 31 | 56% | 149 |
| dummy.mini.Scimitar 1.01 | 11 | 20% | 63 |
| eld.Hmm 1.0 | 5 | 9% | 31 |
| PSW.Relentless 0.1 | 4 | 7% | 4 |
| cf.RiO.RiOx 4.2.1 | 3 | 5% | 20 |
| arthord.MannyPacquiao Beta | 1 | 2% | 2 |
| oa.weak.BotherBot 0.1 | 0 | 0% | 5 |
| fire219.CatBot 1.0 | 0 | 0% | 3 |
| el.JumpShoot 0.2 | 0 | 0% | 2 |

Posture (Hadur's M records, 265 rounds): 223020 melee ticks, 130994 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 80 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 80 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 64945 sent, 58661 reached their opponent, 9484 virtual hits (16.2% of those reached).

## Melee bench: F22

hadur117.Hadur 3.27aa against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 310 over 8 battles (38.8 per battle, most in one battle 45). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.3 | 90.8 | 181 / 280 | 1.73 | 21.6% | 38460 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 21.6% | 181 |
| pe.SandboxDT 2.71m | 2.1 | 16.5% | 46 |
| kvk.HebusLeTroll 0.35 | 2.9 | 15.5% | 33 |
| jlm.javaDisturbance 0.59 | 4.0 | 13.3% | 18 |
| bigpete.Stewie 1.0 | 5.0 | 10.5% | 3 |
| tad.Dalek98 0.98 | 6.6 | 6.5% | 1 |
| yk.JahRoslav 1.1 | 7.0 | 6.3% | 1 |
| gg.Squaraus 0.6 | 7.4 | 5.9% | 0 |
| pbg.NinjaX 1.2 | 9.0 | 3.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.8 | 92.9 | 23 / 35 | 4910 |
| 2 | 1 | 70.0 | 91.1 | 20 / 35 | 4714 |
| 3 | 1 | 70.9 | 92.1 | 25 / 35 | 5025 |
| 4 | 1 | 70.5 | 90.0 | 22 / 35 | 4977 |
| 5 | 1 | 70.2 | 91.1 | 23 / 35 | 4830 |
| 6 | 1 | 69.5 | 88.6 | 22 / 35 | 4593 |
| 7 | 1 | 69.5 | 89.3 | 22 / 35 | 4667 |
| 8 | 1 | 70.5 | 91.8 | 24 / 35 | 4744 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| pe.SandboxDT 2.71m | 78 | 73% |
| kvk.HebusLeTroll 0.35 | 71 | 79% |
| jlm.javaDisturbance 0.59 | 57 | 89% |
| bigpete.Stewie 1.0 | 14 | 100% |
| yk.JahRoslav 1.1 | 2 | 50% |
| tad.Dalek98 0.98 | 1 | 100% |
| pbg.NinjaX 1.2 | 1 | 100% |

Hadur died in 101 of 280 rounds, at a mean tick of 931. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kvk.HebusLeTroll 0.35 | 42 | 42% | 85 |
| pe.SandboxDT 2.71m | 34 | 34% | 100 |
| jlm.javaDisturbance 0.59 | 16 | 16% | 58 |
| bigpete.Stewie 1.0 | 5 | 5% | 22 |
| yk.JahRoslav 1.1 | 1 | 1% | 6 |
| tad.Dalek98 0.98 | 1 | 1% | 4 |
| gg.Squaraus 0.6 | 0 | 0% | 3 |
2 death(s) with no robot to name.

Posture (Hadur's M records, 268 rounds): 202588 melee ticks, 81024 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 39 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (268 rounds): longest scan gap while four or more were alive 39 ticks (268 rounds over 8); rounds whose longest gap at any count was over 8: 268; robots dropped as dead without a death event: 0.

Targeting waves (268 rounds): 59331 sent, 53701 reached their opponent, 7003 virtual hits (13.0% of those reached).

## Melee bench: F23

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 262 over 8 battles (32.8 per battle, most in one battle 38). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.0 | 96.6 | 237 / 280 | 1.30 | 22.6% | 52645 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 22.6% | 237 |
| pe.SandboxLump 1.52 | 2.0 | 16.6% | 34 |
| cre.Karolos 0.32 | 3.1 | 13.5% | 5 |
| stelo.AreaTargetingBot 1.1 | 4.3 | 9.8% | 1 |
| stelo.RamTrackSurfer 1.2 | 5.1 | 9.2% | 2 |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 6.1 | 8.5% | 1 |
| cw.megas.Blade 0.8 | 6.5 | 8.3% | 0 |
| sample.Walls 1.0 | 7.9 | 7.5% | 0 |
| cli.WasteOfAmmo 1.0 | 9.1 | 2.4% | 0 |
| rrh.Iwillfindyou 2.0 | 9.9 | 1.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.5 | 94.9 | 28 / 35 | 6136 |
| 2 | 1 | 73.9 | 95.6 | 31 / 35 | 6505 |
| 3 | 1 | 73.8 | 97.5 | 29 / 35 | 6622 |
| 4 | 1 | 74.6 | 97.8 | 30 / 35 | 6846 |
| 5 | 1 | 73.9 | 96.5 | 28 / 35 | 6519 |
| 6 | 1 | 74.3 | 97.1 | 30 / 35 | 6790 |
| 7 | 1 | 73.6 | 96.5 | 31 / 35 | 6590 |
| 8 | 1 | 74.3 | 97.1 | 30 / 35 | 6637 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| pe.SandboxLump 1.52 | 161 | 86% |
| cre.Karolos 0.32 | 69 | 99% |
| stelo.RamTrackSurfer 1.2 | 17 | 94% |
| stelo.AreaTargetingBot 1.1 | 7 | 100% |
| sample.Walls 1.0 | 3 | 100% |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 3 | 67% |
| cw.megas.Blade 0.8 | 2 | 100% |

Hadur died in 43 of 280 rounds, at a mean tick of 842. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pe.SandboxLump 1.52 | 29 | 67% | 144 |
| cre.Karolos 0.32 | 7 | 16% | 63 |
| stelo.AreaTargetingBot 1.1 | 3 | 7% | 19 |
| stelo.RamTrackSurfer 1.2 | 2 | 5% | 25 |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 1 | 2% | 13 |
| sample.Walls 1.0 | 1 | 2% | 7 |
| cw.megas.Blade 0.8 | 0 | 0% | 4 |
| cli.WasteOfAmmo 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 265 rounds): 160359 melee ticks, 62691 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 40 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 40 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 1.

Targeting waves (265 rounds): 49071 sent, 42608 reached their opponent, 11881 virtual hits (27.9% of those reached).

## Melee bench: F24

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 294 over 8 battles (36.8 per battle, most in one battle 50). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.9 | 86.0 | 154 / 280 | 2.26 | 18.3% | 35943 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 18.3% | 154 |
| rz.GlowBlowMelee 1.4 | 2.1 | 14.1% | 40 |
| davidalves.Phoenix 0.54 | 3.6 | 12.5% | 41 |
| florent.XSeries.X2 0.12 | 4.0 | 12.2% | 19 |
| pedersen.Ugluk 1.1.1 | 4.6 | 11.3% | 16 |
| oog.melee.Corsair 1.0 | 5.6 | 10.1% | 10 |
| stelo.SoJNanoMelee 1.1 | 7.0 | 6.8% | 1 |
| lunchie.Lunchbox 0.93 | 8.1 | 5.8% | 0 |
| as.FrankTheTank 1.3 | 9.0 | 4.8% | 0 |
| evd.X1 0.01 | 9.9 | 4.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.3 | 88.3 | 24 / 35 | 4797 |
| 2 | 1 | 69.0 | 89.2 | 22 / 35 | 4508 |
| 3 | 1 | 66.7 | 83.8 | 16 / 35 | 4272 |
| 4 | 1 | 68.2 | 85.7 | 19 / 35 | 4726 |
| 5 | 1 | 66.4 | 82.5 | 15 / 35 | 4108 |
| 6 | 1 | 67.5 | 84.1 | 20 / 35 | 4432 |
| 7 | 1 | 69.6 | 90.8 | 22 / 35 | 4879 |
| 8 | 1 | 66.7 | 83.2 | 16 / 35 | 4221 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rz.GlowBlowMelee 1.4 | 63 | 86% |
| davidalves.Phoenix 0.54 | 44 | 73% |
| florent.XSeries.X2 0.12 | 38 | 76% |
| pedersen.Ugluk 1.1.1 | 25 | 92% |
| oog.melee.Corsair 1.0 | 14 | 86% |
| stelo.SoJNanoMelee 1.1 | 4 | 100% |

Hadur died in 127 of 280 rounds, at a mean tick of 722. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rz.GlowBlowMelee 1.4 | 29 | 23% | 80 |
| davidalves.Phoenix 0.54 | 28 | 22% | 64 |
| florent.XSeries.X2 0.12 | 27 | 21% | 55 |
| pedersen.Ugluk 1.1.1 | 22 | 17% | 33 |
| oog.melee.Corsair 1.0 | 12 | 9% | 28 |
| lunchie.Lunchbox 0.93 | 3 | 2% | 5 |
| evd.X1 0.01 | 2 | 2% | 3 |
| as.FrankTheTank 1.3 | 2 | 2% | 3 |
| stelo.SoJNanoMelee 1.1 | 1 | 1% | 6 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 266 rounds): 180588 melee ticks, 69958 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 60 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 60 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 58558 sent, 51757 reached their opponent, 9052 virtual hits (17.5% of those reached).

## Melee bench: F25

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 324 over 8 battles (40.5 per battle, most in one battle 44). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.6 | 88.3 | 185 / 280 | 2.06 | 19.0% | 34115 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 19.0% | 185 |
| voidious.mini.BrokenSword 2.0.3 | 2.3 | 13.6% | 29 |
| voidious.micro.BlitzBat 1.05 | 2.9 | 12.6% | 14 |
| jdw.Hurricane 1.4 | 3.9 | 11.5% | 19 |
| gre.svman4.Morfeas 1.4.1 | 5.4 | 9.2% | 10 |
| ds.Oo 2.2 | 5.6 | 9.4% | 16 |
| awesomeness.Elite 1.0 | 7.4 | 7.4% | 2 |
| adt.Ar2 1.1 | 7.9 | 6.8% | 2 |
| gjr.Cephalosporin 0.1 | 9.0 | 5.9% | 3 |
| amk.ChumbaMini 0.2 | 9.8 | 4.6% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 66.6 | 83.2 | 18 / 35 | 3965 |
| 2 | 1 | 69.5 | 89.5 | 24 / 35 | 4565 |
| 3 | 1 | 68.8 | 90.8 | 24 / 35 | 3963 |
| 4 | 1 | 67.2 | 84.8 | 19 / 35 | 4182 |
| 5 | 1 | 68.0 | 84.8 | 24 / 35 | 4137 |
| 6 | 1 | 69.6 | 90.5 | 24 / 35 | 4647 |
| 7 | 1 | 68.5 | 87.3 | 23 / 35 | 4262 |
| 8 | 1 | 70.8 | 95.2 | 29 / 35 | 4394 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| voidious.mini.BrokenSword 2.0.3 | 63 | 87% |
| voidious.micro.BlitzBat 1.05 | 58 | 93% |
| jdw.Hurricane 1.4 | 53 | 81% |
| ds.Oo 2.2 | 14 | 86% |
| gre.svman4.Morfeas 1.4.1 | 12 | 75% |
| gjr.Cephalosporin 0.1 | 5 | 60% |
| awesomeness.Elite 1.0 | 5 | 100% |
| adt.Ar2 1.1 | 3 | 100% |
| amk.ChumbaMini 0.2 | 2 | 50% |

Hadur died in 95 of 280 rounds, at a mean tick of 637. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| ds.Oo 2.2 | 18 | 19% | 38 |
| voidious.mini.BrokenSword 2.0.3 | 17 | 18% | 69 |
| jdw.Hurricane 1.4 | 17 | 18% | 42 |
| voidious.micro.BlitzBat 1.05 | 16 | 17% | 48 |
| gre.svman4.Morfeas 1.4.1 | 10 | 11% | 27 |
| awesomeness.Elite 1.0 | 8 | 8% | 24 |
| adt.Ar2 1.1 | 6 | 6% | 16 |
| gjr.Cephalosporin 0.1 | 2 | 2% | 6 |
| amk.ChumbaMini 0.2 | 1 | 1% | 8 |

Posture (Hadur's M records, 268 rounds): 164069 melee ticks, 41142 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 48 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (268 rounds): longest scan gap while four or more were alive 48 ticks (268 rounds over 8); rounds whose longest gap at any count was over 8: 268; robots dropped as dead without a death event: 0.

Targeting waves (268 rounds): 57444 sent, 50972 reached their opponent, 8084 virtual hits (15.9% of those reached).

## Melee bench: F26

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 318 over 8 battles (39.8 per battle, most in one battle 44). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.1 | 94.3 | 213 / 280 | 1.51 | 22.0% | 55779 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 22.0% | 213 |
| ak.Fermat 2.0 | 2.0 | 14.6% | 33 |
| shu.nitro.LENIN .T34 | 3.4 | 12.4% | 16 |
| lrem.Spectre 0.4.4 | 3.6 | 12.2% | 14 |
| js.PinBall 1.6 | 5.0 | 10.3% | 3 |
| jaybot.adv.bots.JayBot 2.0 | 6.1 | 9.4% | 0 |
| gh.mini.GrubbmOne 1.0 | 6.9 | 7.7% | 0 |
| fullsail.LaxativeTeaTwo 1.0 | 8.0 | 6.2% | 1 |
| sample.SpinBot 1.0 | 9.0 | 4.0% | 0 |
| logiblocs.SittingDroid 1.0 | 10.0 | 1.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.9 | 92.4 | 23 / 35 | 6465 |
| 2 | 1 | 74.4 | 97.8 | 31 / 35 | 7638 |
| 3 | 1 | 71.8 | 91.7 | 22 / 35 | 6771 |
| 4 | 1 | 72.6 | 93.7 | 28 / 35 | 6669 |
| 5 | 1 | 74.1 | 95.9 | 30 / 35 | 7321 |
| 6 | 1 | 72.5 | 93.0 | 24 / 35 | 6884 |
| 7 | 1 | 72.8 | 94.3 | 26 / 35 | 6652 |
| 8 | 1 | 74.3 | 95.6 | 29 / 35 | 7379 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| ak.Fermat 2.0 | 103 | 82% |
| shu.nitro.LENIN .T34 | 58 | 91% |
| lrem.Spectre 0.4.4 | 57 | 91% |
| js.PinBall 1.6 | 11 | 100% |
| jaybot.adv.bots.JayBot 2.0 | 8 | 100% |
| fullsail.LaxativeTeaTwo 1.0 | 3 | 100% |
| gh.mini.GrubbmOne 1.0 | 2 | 100% |

Hadur died in 68 of 280 rounds, at a mean tick of 968. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| ak.Fermat 2.0 | 31 | 46% | 101 |
| shu.nitro.LENIN .T34 | 18 | 26% | 77 |
| lrem.Spectre 0.4.4 | 11 | 16% | 55 |
| js.PinBall 1.6 | 3 | 4% | 21 |
| jaybot.adv.bots.JayBot 2.0 | 3 | 4% | 10 |
| gh.mini.GrubbmOne 1.0 | 1 | 1% | 4 |
| sample.SpinBot 1.0 | 1 | 1% | 1 |
| fullsail.LaxativeTeaTwo 1.0 | 0 | 0% | 10 |

Posture (Hadur's M records, 264 rounds): 202526 melee ticks, 74518 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 39 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 39 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 63935 sent, 57478 reached their opponent, 13317 virtual hits (23.2% of those reached).

## Melee bench: F27

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 314 over 8 battles (39.3 per battle, most in one battle 50). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.9 | 84.4 | 202 / 280 | 2.40 | 19.5% | 44171 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.1 | 19.5% | 202 |
| mk.Alpha 0.2.1 | 2.4 | 13.2% | 39 |
| EH.Eagle 1.0.6 | 2.8 | 11.5% | 7 |
| techdude.kombat.FlamingKombat 1.5 | 5.3 | 9.5% | 6 |
| sheldor.melee.nano.TestMelee 0.1 | 5.4 | 9.4% | 10 |
| wee.Gem 1.8.4 | 6.1 | 8.8% | 11 |
| joe.ADinosaur 1.0 | 6.8 | 8.7% | 2 |
| throxbot.ThroxBot 0.1 | 6.8 | 8.9% | 4 |
| caimano.Furia_Ceca 0.22 | 8.6 | 6.3% | 1 |
| cs.Grudge 1.0 | 9.9 | 4.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.2 | 92.1 | 29 / 35 | 5737 |
| 2 | 1 | 72.0 | 96.2 | 30 / 35 | 5963 |
| 3 | 1 | 63.0 | 62.5 | 16 / 35 | 5239 |
| 4 | 1 | 72.5 | 93.3 | 31 / 35 | 6415 |
| 5 | 2 | 60.5 | 56.2 | 13 / 35 | 4878 |
| 6 | 1 | 71.1 | 94.3 | 30 / 35 | 5579 |
| 7 | 1 | 70.3 | 91.1 | 27 / 35 | 5014 |
| 8 | 1 | 70.3 | 89.5 | 26 / 35 | 5346 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| mk.Alpha 0.2.1 | 94 | 96% |
| EH.Eagle 1.0.6 | 44 | 98% |
| throxbot.ThroxBot 0.1 | 20 | 95% |
| techdude.kombat.FlamingKombat 1.5 | 19 | 100% |
| joe.ADinosaur 1.0 | 9 | 100% |
| sheldor.melee.nano.TestMelee 0.1 | 9 | 100% |
| caimano.Furia_Ceca 0.22 | 7 | 100% |
| wee.Gem 1.8.4 | 6 | 100% |

Hadur died in 78 of 280 rounds, at a mean tick of 453. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| mk.Alpha 0.2.1 | 20 | 26% | 89 |
| cs.Grudge 1.0 | 13 | 17% | 14 |
| throxbot.ThroxBot 0.1 | 9 | 12% | 26 |
| joe.ADinosaur 1.0 | 9 | 12% | 20 |
| EH.Eagle 1.0.6 | 8 | 10% | 53 |
| techdude.kombat.FlamingKombat 1.5 | 6 | 8% | 27 |
| sheldor.melee.nano.TestMelee 0.1 | 5 | 6% | 21 |
| caimano.Furia_Ceca 0.22 | 5 | 6% | 13 |
| wee.Gem 1.8.4 | 3 | 4% | 17 |

Posture (Hadur's M records, 267 rounds): 155646 melee ticks, 43578 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 54 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 54 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 51757 sent, 45321 reached their opponent, 10771 virtual hits (23.8% of those reached).

## Melee bench: F28

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 293 over 8 battles (36.6 per battle, most in one battle 49). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.5 | 89.2 | 181 / 280 | 1.98 | 18.8% | 34262 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 18.8% | 181 |
| kid.test.NightFox .2 | 2.0 | 14.7% | 36 |
| uji.Antique 1.0 | 3.4 | 12.5% | 31 |
| qohnil.blot.BlotBot 3.61 | 4.1 | 10.8% | 17 |
| pfvicm.Sobieski 7.2.3b | 4.5 | 10.4% | 7 |
| ahr.ice.Ice 1.0.2 | 6.3 | 8.1% | 5 |
| amk.ChumbaWumba 0.3 | 7.0 | 7.5% | 2 |
| matt.advanced.Katana 1.0 | 8.0 | 6.4% | 1 |
| stelo.Lifestealer 1.0 | 9.1 | 5.4% | 0 |
| stelo.PianistNano 1.2 | 9.6 | 5.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.2 | 90.8 | 21 / 35 | 3898 |
| 2 | 1 | 68.7 | 88.9 | 24 / 35 | 4283 |
| 3 | 1 | 66.4 | 84.1 | 18 / 35 | 3872 |
| 4 | 1 | 69.7 | 91.4 | 25 / 35 | 4534 |
| 5 | 1 | 67.4 | 86.0 | 20 / 35 | 4423 |
| 6 | 1 | 70.1 | 94.3 | 25 / 35 | 4619 |
| 7 | 1 | 70.1 | 94.0 | 28 / 35 | 4397 |
| 8 | 1 | 67.1 | 83.8 | 20 / 35 | 4236 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kid.test.NightFox .2 | 102 | 89% |
| uji.Antique 1.0 | 62 | 87% |
| qohnil.blot.BlotBot 3.61 | 23 | 78% |
| pfvicm.Sobieski 7.2.3b | 9 | 89% |
| amk.ChumbaWumba 0.3 | 7 | 86% |
| ahr.ice.Ice 1.0.2 | 5 | 60% |
| matt.advanced.Katana 1.0 | 1 | 100% |

Hadur died in 99 of 280 rounds, at a mean tick of 711. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| uji.Antique 1.0 | 23 | 23% | 74 |
| kid.test.NightFox .2 | 23 | 23% | 63 |
| pfvicm.Sobieski 7.2.3b | 19 | 19% | 32 |
| qohnil.blot.BlotBot 3.61 | 13 | 13% | 47 |
| amk.ChumbaWumba 0.3 | 10 | 10% | 17 |
| ahr.ice.Ice 1.0.2 | 6 | 6% | 23 |
| stelo.PianistNano 1.2 | 2 | 2% | 7 |
| stelo.Lifestealer 1.0 | 2 | 2% | 6 |
| matt.advanced.Katana 1.0 | 1 | 1% | 10 |

Posture (Hadur's M records, 265 rounds): 167884 melee ticks, 50605 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 55 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 55 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 56273 sent, 49622 reached their opponent, 6730 virtual hits (13.6% of those reached).

## Melee bench: F29

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 300 over 8 battles (37.5 per battle, most in one battle 44). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.8 | 90.1 | 176 / 280 | 1.89 | 20.2% | 41734 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 20.2% | 176 |
| zyx.mega.YersiniaPestis 3.1 | 2.4 | 15.2% | 50 |
| deewiant.Anomaly 0.2 | 2.6 | 14.9% | 41 |
| myl.micro.Troodon 1.10 | 4.1 | 11.6% | 7 |
| jok.PheonixM 0.1.2 | 4.9 | 10.5% | 5 |
| ph.melee.ArcherME 0.3 | 6.0 | 7.9% | 0 |
| fullsail.TimbotNoPrediction 1.0 | 7.4 | 5.9% | 0 |
| DBall.Anarchy 0.1 | 8.1 | 5.3% | 2 |
| ap.Frederick 1.1 | 8.6 | 4.7% | 1 |
| jangs.ns51 1.0 | 9.9 | 3.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.5 | 90.8 | 19 / 35 | 5162 |
| 2 | 1 | 70.2 | 88.6 | 20 / 35 | 5053 |
| 3 | 1 | 70.4 | 88.6 | 21 / 35 | 5250 |
| 4 | 1 | 69.8 | 86.7 | 21 / 35 | 4932 |
| 5 | 1 | 70.3 | 88.6 | 18 / 35 | 5012 |
| 6 | 1 | 72.2 | 93.3 | 26 / 35 | 5433 |
| 7 | 1 | 72.4 | 94.0 | 25 / 35 | 5699 |
| 8 | 1 | 71.0 | 90.2 | 26 / 35 | 5193 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| deewiant.Anomaly 0.2 | 97 | 80% |
| zyx.mega.YersiniaPestis 3.1 | 72 | 81% |
| myl.micro.Troodon 1.10 | 21 | 100% |
| jok.PheonixM 0.1.2 | 15 | 80% |
| ph.melee.ArcherME 0.3 | 3 | 100% |
| ap.Frederick 1.1 | 2 | 100% |
| fullsail.TimbotNoPrediction 1.0 | 1 | 100% |
| jangs.ns51 1.0 | 1 | 100% |

Hadur died in 106 of 280 rounds, at a mean tick of 962. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| deewiant.Anomaly 0.2 | 50 | 47% | 125 |
| zyx.mega.YersiniaPestis 3.1 | 31 | 29% | 93 |
| jok.PheonixM 0.1.2 | 11 | 10% | 23 |
| myl.micro.Troodon 1.10 | 10 | 9% | 30 |
| fullsail.TimbotNoPrediction 1.0 | 2 | 2% | 4 |
| jangs.ns51 1.0 | 1 | 1% | 1 |
| ph.melee.ArcherME 0.3 | 0 | 0% | 2 |
| DBall.Anarchy 0.1 | 0 | 0% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 267 rounds): 221116 melee ticks, 97525 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 41 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 41 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 1.

Targeting waves (267 rounds): 69233 sent, 62877 reached their opponent, 9065 virtual hits (14.4% of those reached).

## Melee bench: F30

hadur117.Hadur 3.27aa against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 284 over 8 battles (35.5 per battle, most in one battle 41). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 64.8 | 77.7 | 92 / 280 | 2.78 | 17.7% | 33190 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.1 | 17.7% | 92 |
| darkcanuck.B26354 1.06 | 2.3 | 15.5% | 72 |
| oog.melee.Capulet 1.2 | 3.0 | 15.1% | 54 |
| stelo.PastFuture 2.3.2 | 3.6 | 14.1% | 38 |
| intruder.PrairieWolf 2.61 | 5.3 | 10.0% | 12 |
| tripphippy.Alice 1.1 | 6.6 | 9.0% | 8 |
| ntc.Opposite 1.5 | 6.6 | 8.2% | 0 |
| fowl3628800.LightningBolt 2.6.0 | 7.5 | 7.1% | 4 |
| GarmBox.Anger 1.0 | 9.0 | 3.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 66.0 | 77.1 | 16 / 35 | 4630 |
| 2 | 1 | 64.5 | 78.6 | 12 / 35 | 3665 |
| 3 | 2 | 61.4 | 71.4 | 5 / 35 | 3618 |
| 4 | 1 | 64.4 | 76.1 | 11 / 35 | 4208 |
| 5 | 1 | 64.4 | 78.9 | 12 / 35 | 4081 |
| 6 | 1 | 65.7 | 78.6 | 13 / 35 | 4361 |
| 7 | 1 | 65.6 | 79.3 | 11 / 35 | 4224 |
| 8 | 1 | 66.1 | 81.8 | 12 / 35 | 4403 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| darkcanuck.B26354 1.06 | 47 | 53% |
| oog.melee.Capulet 1.2 | 36 | 53% |
| stelo.PastFuture 2.3.2 | 31 | 58% |
| intruder.PrairieWolf 2.61 | 15 | 100% |
| tripphippy.Alice 1.1 | 11 | 82% |
| fowl3628800.LightningBolt 2.6.0 | 7 | 57% |
| ntc.Opposite 1.5 | 2 | 100% |

Hadur died in 188 of 280 rounds, at a mean tick of 917. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| darkcanuck.B26354 1.06 | 55 | 29% | 78 |
| oog.melee.Capulet 1.2 | 43 | 23% | 62 |
| stelo.PastFuture 2.3.2 | 40 | 21% | 61 |
| tripphippy.Alice 1.1 | 23 | 12% | 31 |
| fowl3628800.LightningBolt 2.6.0 | 12 | 6% | 14 |
| intruder.PrairieWolf 2.61 | 9 | 5% | 25 |
| ntc.Opposite 1.5 | 6 | 3% | 8 |

Posture (Hadur's M records, 268 rounds): 217521 melee ticks, 53383 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 46 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (268 rounds): longest scan gap while four or more were alive 46 ticks (268 rounds over 8); rounds whose longest gap at any count was over 8: 268; robots dropped as dead without a death event: 0.

Targeting waves (268 rounds): 61644 sent, 55621 reached their opponent, 9230 virtual hits (16.6% of those reached).

## Melee bench: F31

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 286 over 8 battles (35.8 per battle, most in one battle 43). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 65.1 | 79.5 | 94 / 280 | 2.85 | 16.2% | 30738 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| abc.Shadow 3.84i | 1.3 | 17.7% | 108 |
| hadur117.Hadur 3.27aa | 1.8 | 16.2% | 94 |
| gh.mini.Griezel 0.2 | 3.1 | 12.9% | 46 |
| d414.nano.Quantum 1.0.0 | 4.4 | 11.8% | 9 |
| spinnercat.micro.Tyger 0.1 | 4.6 | 11.1% | 15 |
| gh.nano.Grofvuil 0.2 | 5.9 | 9.0% | 7 |
| timmit.nano.TimDog 0.33 | 7.3 | 6.6% | 0 |
| fm.mammillarias 1.3 | 8.3 | 5.2% | 0 |
| tlp.ThreeLeggedPig 1 | 9.1 | 4.7% | 1 |
| Gecko.ultimateGeckoBot 1.0 | 9.4 | 4.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.2 | 88.9 | 19 / 35 | 4458 |
| 2 | 2 | 66.7 | 83.8 | 13 / 35 | 3940 |
| 3 | 2 | 63.8 | 77.8 | 10 / 35 | 3517 |
| 4 | 2 | 62.9 | 72.4 | 8 / 35 | 3663 |
| 5 | 2 | 64.7 | 76.8 | 12 / 35 | 3942 |
| 6 | 2 | 66.8 | 85.4 | 14 / 35 | 3907 |
| 7 | 1 | 65.1 | 78.4 | 13 / 35 | 3916 |
| 8 | 2 | 61.6 | 72.4 | 5 / 35 | 3395 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| abc.Shadow 3.84i | 80 | 56% |
| gh.mini.Griezel 0.2 | 38 | 55% |
| d414.nano.Quantum 1.0.0 | 22 | 82% |
| spinnercat.micro.Tyger 0.1 | 11 | 55% |
| gh.nano.Grofvuil 0.2 | 3 | 67% |
| timmit.nano.TimDog 0.33 | 1 | 100% |
| tlp.ThreeLeggedPig 1 | 1 | 100% |

Hadur died in 186 of 280 rounds, at a mean tick of 820. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| abc.Shadow 3.84i | 73 | 39% | 120 |
| gh.mini.Griezel 0.2 | 53 | 28% | 71 |
| d414.nano.Quantum 1.0.0 | 25 | 13% | 37 |
| spinnercat.micro.Tyger 0.1 | 15 | 8% | 21 |
| gh.nano.Grofvuil 0.2 | 10 | 5% | 19 |
| timmit.nano.TimDog 0.33 | 5 | 3% | 6 |
| fm.mammillarias 1.3 | 3 | 2% | 3 |
| Gecko.ultimateGeckoBot 1.0 | 1 | 1% | 2 |
| tlp.ThreeLeggedPig 1 | 1 | 1% | 1 |

Posture (Hadur's M records, 269 rounds): 197744 melee ticks, 49049 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 57 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (269 rounds): longest scan gap while four or more were alive 57 ticks (269 rounds over 8); rounds whose longest gap at any count was over 8: 269; robots dropped as dead without a death event: 0.

Targeting waves (269 rounds): 63221 sent, 56637 reached their opponent, 8772 virtual hits (15.5% of those reached).

## Melee bench: F32

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 337 over 8 battles (42.1 per battle, most in one battle 53). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.0 | 90.1 | 183 / 280 | 1.89 | 19.2% | 39089 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 19.2% | 183 |
| kawigi.sbf.FloodHT 0.9.2 | 2.0 | 15.1% | 55 |
| apc.botM 3.0 | 3.1 | 12.1% | 22 |
| lxx.ConceptA 0.8 | 4.4 | 10.3% | 7 |
| vjik.UnViolation 1.1 | 4.5 | 10.0% | 4 |
| bayen.UbaMicro 1.4 | 6.1 | 8.4% | 5 |
| panzer.Panzer 0.2 | 7.3 | 7.5% | 0 |
| conscience.Electron 1.3g | 8.3 | 6.5% | 1 |
| yk.JahMicro 1.0 | 8.4 | 6.6% | 2 |
| donjezza.Jezza 1.0 | 10.0 | 4.4% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 67.5 | 87.0 | 23 / 35 | 4395 |
| 2 | 1 | 70.0 | 93.0 | 24 / 35 | 5048 |
| 3 | 1 | 69.4 | 90.8 | 24 / 35 | 4982 |
| 4 | 1 | 70.0 | 94.6 | 24 / 35 | 5025 |
| 5 | 1 | 70.1 | 91.4 | 26 / 35 | 5446 |
| 6 | 1 | 67.6 | 86.0 | 18 / 35 | 4920 |
| 7 | 1 | 67.2 | 85.4 | 20 / 35 | 4268 |
| 8 | 1 | 69.9 | 92.7 | 24 / 35 | 5005 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kawigi.sbf.FloodHT 0.9.2 | 123 | 77% |
| apc.botM 3.0 | 47 | 81% |
| lxx.ConceptA 0.8 | 19 | 79% |
| vjik.UnViolation 1.1 | 14 | 100% |
| yk.JahMicro 1.0 | 7 | 86% |
| donjezza.Jezza 1.0 | 6 | 100% |
| bayen.UbaMicro 1.4 | 5 | 80% |
| panzer.Panzer 0.2 | 3 | 100% |
| conscience.Electron 1.3g | 2 | 100% |

Hadur died in 98 of 280 rounds, at a mean tick of 726. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kawigi.sbf.FloodHT 0.9.2 | 36 | 37% | 120 |
| apc.botM 3.0 | 24 | 24% | 67 |
| lxx.ConceptA 0.8 | 14 | 14% | 23 |
| bayen.UbaMicro 1.4 | 8 | 8% | 14 |
| vjik.UnViolation 1.1 | 6 | 6% | 29 |
| panzer.Panzer 0.2 | 6 | 6% | 8 |
| conscience.Electron 1.3g | 3 | 3% | 7 |
| yk.JahMicro 1.0 | 1 | 1% | 8 |
| donjezza.Jezza 1.0 | 0 | 0% | 3 |

Posture (Hadur's M records, 267 rounds): 163428 melee ticks, 77505 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 41 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 41 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 54153 sent, 47521 reached their opponent, 8291 virtual hits (17.4% of those reached).

## Melee bench: F33

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 334 over 8 battles (41.8 per battle, most in one battle 55). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.3 | 92.0 | 196 / 280 | 1.72 | 20.7% | 42841 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 20.7% | 196 |
| maribo.Quester 0.3 | 2.0 | 15.4% | 30 |
| sheldor.melee.nano.NaturalScience 1.2.1 | 3.0 | 12.9% | 24 |
| gre.svman4.Leonidas 1.3.2 | 4.4 | 10.8% | 13 |
| labg.Cataclysm 2.05 | 4.9 | 10.3% | 12 |
| baal.nano.N 1.42 | 5.9 | 9.2% | 1 |
| kinsen.melee.Angsaichmophobia 1.8c | 6.9 | 7.8% | 4 |
| zyx.micro.Ant 1.1 | 8.3 | 5.3% | 0 |
| sanja.First 0.1 | 8.8 | 4.5% | 0 |
| com.blogspot.malinkody.DestrobotMalin 1.0 | 10.0 | 3.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.4 | 95.2 | 28 / 35 | 5379 |
| 2 | 1 | 70.9 | 89.5 | 25 / 35 | 5406 |
| 3 | 1 | 72.3 | 94.9 | 27 / 35 | 5574 |
| 4 | 1 | 71.2 | 92.7 | 23 / 35 | 5127 |
| 5 | 1 | 70.9 | 90.8 | 25 / 35 | 5173 |
| 6 | 1 | 70.5 | 88.9 | 24 / 35 | 5162 |
| 7 | 1 | 72.7 | 96.2 | 26 / 35 | 5908 |
| 8 | 1 | 69.6 | 87.6 | 18 / 35 | 5112 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| maribo.Quester 0.3 | 97 | 93% |
| sheldor.melee.nano.NaturalScience 1.2.1 | 53 | 70% |
| gre.svman4.Leonidas 1.3.2 | 43 | 86% |
| labg.Cataclysm 2.05 | 25 | 84% |
| baal.nano.N 1.42 | 6 | 100% |
| kinsen.melee.Angsaichmophobia 1.8c | 5 | 100% |

Hadur died in 84 of 280 rounds, at a mean tick of 1050. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| sheldor.melee.nano.NaturalScience 1.2.1 | 25 | 30% | 61 |
| maribo.Quester 0.3 | 21 | 25% | 105 |
| gre.svman4.Leonidas 1.3.2 | 20 | 24% | 49 |
| labg.Cataclysm 2.05 | 8 | 10% | 30 |
| kinsen.melee.Angsaichmophobia 1.8c | 5 | 6% | 14 |
| zyx.micro.Ant 1.1 | 3 | 4% | 5 |
| baal.nano.N 1.42 | 2 | 2% | 13 |
| sanja.First 0.1 | 0 | 0% | 2 |

Posture (Hadur's M records, 264 rounds): 226139 melee ticks, 84499 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 56 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 56 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 70196 sent, 63634 reached their opponent, 8505 virtual hits (13.4% of those reached).

## Melee bench: F34

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 311 over 8 battles (38.9 per battle, most in one battle 49). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.9 | 91.1 | 171 / 280 | 1.80 | 19.9% | 44893 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 19.9% | 171 |
| kid.Gladiator .7.2 | 2.4 | 15.6% | 42 |
| stelo.Spread 0.9 | 2.6 | 15.7% | 52 |
| jcs.Seth 1.8 | 4.5 | 10.9% | 9 |
| tcf.Reach 3 | 4.6 | 10.5% | 6 |
| cli.Dancer 1.1 | 5.9 | 9.1% | 0 |
| ratosh.Wesco 1.4 | 7.0 | 7.4% | 0 |
| amk.Punbot.Punbot 0.01 | 8.1 | 4.5% | 0 |
| sample.VelociRobot 1.0 | 8.9 | 3.4% | 0 |
| sample.RamFire 1.0 | 10.0 | 2.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.2 | 93.0 | 20 / 35 | 5661 |
| 2 | 1 | 69.3 | 88.3 | 17 / 35 | 5109 |
| 3 | 1 | 71.6 | 93.0 | 23 / 35 | 5826 |
| 4 | 1 | 69.7 | 88.3 | 18 / 35 | 5146 |
| 5 | 1 | 71.3 | 91.1 | 23 / 35 | 5876 |
| 6 | 1 | 72.1 | 94.3 | 25 / 35 | 5838 |
| 7 | 1 | 71.0 | 89.5 | 23 / 35 | 5686 |
| 8 | 1 | 71.1 | 91.4 | 22 / 35 | 5751 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| stelo.Spread 0.9 | 83 | 77% |
| kid.Gladiator .7.2 | 73 | 75% |
| jcs.Seth 1.8 | 31 | 90% |
| tcf.Reach 3 | 19 | 89% |
| cli.Dancer 1.1 | 5 | 100% |
| ratosh.Wesco 1.4 | 2 | 100% |

Hadur died in 109 of 280 rounds, at a mean tick of 1031. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kid.Gladiator .7.2 | 48 | 44% | 89 |
| stelo.Spread 0.9 | 39 | 36% | 115 |
| jcs.Seth 1.8 | 10 | 9% | 39 |
| tcf.Reach 3 | 5 | 5% | 19 |
| ratosh.Wesco 1.4 | 4 | 4% | 7 |
| cli.Dancer 1.1 | 3 | 3% | 11 |

Posture (Hadur's M records, 266 rounds): 216647 melee ticks, 115860 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 48 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 48 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 66412 sent, 59687 reached their opponent, 9443 virtual hits (15.8% of those reached).

## Melee bench: F35

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 250 over 8 battles (31.3 per battle, most in one battle 42). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.2 | 83.8 | 84 / 280 | 2.46 | 16.8% | 32767 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| cz.libors.Ogi v1 | 1.0 | 19.1% | 160 |
| hadur117.Hadur 3.27aa | 2.0 | 16.8% | 84 |
| gh.mini.Gruwel 0.9 | 3.9 | 12.3% | 20 |
| rz.HawkOnFire 0.1 | 4.0 | 11.8% | 5 |
| dmh.robocode.robot.BlackDeath 9.2 | 4.1 | 11.6% | 11 |
| wit.Chuliath 1.0 | 6.8 | 6.8% | 0 |
| myl.nano.KomoriNinja 1.1 | 7.1 | 5.9% | 0 |
| amk.ShizzleStiX.ShizzleStiX 0.6 | 7.1 | 6.2% | 0 |
| dans.Cinnamon 1.2 | 9.3 | 5.0% | 0 |
| stelo.MyAgileRobot 0.2 | 9.8 | 4.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 64.5 | 81.6 | 6 / 35 | 3706 |
| 2 | 2 | 68.0 | 87.9 | 17 / 35 | 4065 |
| 3 | 2 | 66.5 | 85.4 | 11 / 35 | 4253 |
| 4 | 2 | 66.4 | 84.1 | 12 / 35 | 3952 |
| 5 | 2 | 66.3 | 82.9 | 11 / 35 | 4305 |
| 6 | 2 | 65.5 | 81.3 | 8 / 35 | 4257 |
| 7 | 2 | 65.1 | 80.6 | 8 / 35 | 3915 |
| 8 | 2 | 67.5 | 86.3 | 11 / 35 | 4314 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| cz.libors.Ogi v1 | 129 | 39% |
| gh.mini.Gruwel 0.9 | 18 | 67% |
| dmh.robocode.robot.BlackDeath 9.2 | 17 | 71% |
| rz.HawkOnFire 0.1 | 11 | 82% |
| wit.Chuliath 1.0 | 1 | 100% |

Hadur died in 196 of 280 rounds, at a mean tick of 1043. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| cz.libors.Ogi v1 | 114 | 58% | 166 |
| dmh.robocode.robot.BlackDeath 9.2 | 28 | 14% | 38 |
| gh.mini.Gruwel 0.9 | 27 | 14% | 39 |
| rz.HawkOnFire 0.1 | 18 | 9% | 25 |
| amk.ShizzleStiX.ShizzleStiX 0.6 | 5 | 3% | 6 |
| myl.nano.KomoriNinja 1.1 | 2 | 1% | 2 |
| wit.Chuliath 1.0 | 1 | 1% | 3 |
| dans.Cinnamon 1.2 | 1 | 1% | 1 |

Posture (Hadur's M records, 267 rounds): 185978 melee ticks, 128292 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 49 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 49 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 57772 sent, 50856 reached their opponent, 7596 virtual hits (14.9% of those reached).

## Melee bench: F36

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 387 over 8 battles (48.4 per battle, most in one battle 62). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.8 | 93.5 | 222 / 280 | 1.59 | 21.4% | 46091 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 21.4% | 222 |
| alpha.RainingFire 1.0 | 2.0 | 12.4% | 17 |
| bzdp.Pansy 2.1 | 3.4 | 11.7% | 16 |
| mz.Cork 0.1 | 4.3 | 10.9% | 6 |
| bvh.micro.Freya 0.3 | 4.6 | 10.9% | 7 |
| m3thos.Eva02 0.7.1 | 6.1 | 9.7% | 5 |
| bvh.mini.Fenrir 0.39 | 6.6 | 8.9% | 2 |
| dl.BetterWalls 1.0 | 8.3 | 5.5% | 1 |
| squidM.TentalceMeleeNano 1.1 | 8.9 | 5.2% | 1 |
| sample.MyFirstRobot 1.0 | 9.9 | 3.5% | 4 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.2 | 93.3 | 29 / 35 | 5817 |
| 2 | 1 | 72.0 | 92.4 | 28 / 35 | 6015 |
| 3 | 1 | 71.5 | 94.3 | 27 / 35 | 5525 |
| 4 | 1 | 72.2 | 93.7 | 31 / 35 | 5766 |
| 5 | 1 | 71.4 | 92.7 | 25 / 35 | 5763 |
| 6 | 1 | 72.2 | 94.9 | 30 / 35 | 5898 |
| 7 | 1 | 70.6 | 90.5 | 24 / 35 | 5401 |
| 8 | 1 | 72.4 | 95.9 | 28 / 35 | 5906 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| alpha.RainingFire 1.0 | 55 | 87% |
| bvh.micro.Freya 0.3 | 51 | 96% |
| bzdp.Pansy 2.1 | 46 | 96% |
| mz.Cork 0.1 | 44 | 95% |
| bvh.mini.Fenrir 0.39 | 18 | 94% |
| m3thos.Eva02 0.7.1 | 18 | 100% |
| dl.BetterWalls 1.0 | 2 | 100% |
| sample.MyFirstRobot 1.0 | 2 | 50% |

Hadur died in 59 of 280 rounds, at a mean tick of 799. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| alpha.RainingFire 1.0 | 19 | 32% | 66 |
| bvh.micro.Freya 0.3 | 12 | 20% | 42 |
| bzdp.Pansy 2.1 | 7 | 12% | 59 |
| m3thos.Eva02 0.7.1 | 7 | 12% | 28 |
| mz.Cork 0.1 | 6 | 10% | 52 |
| bvh.mini.Fenrir 0.39 | 4 | 7% | 13 |
| dl.BetterWalls 1.0 | 1 | 2% | 13 |
| squidM.TentalceMeleeNano 1.1 | 1 | 2% | 5 |
| sample.MyFirstRobot 1.0 | 1 | 2% | 2 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 266 rounds): 187158 melee ticks, 63928 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 120 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 120 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 63160 sent, 56825 reached their opponent, 10749 virtual hits (18.9% of those reached).

## Melee bench: F37

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 374 over 8 battles (46.8 per battle, most in one battle 56). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.1 | 89.9 | 219 / 280 | 1.91 | 19.8% | 47091 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 19.8% | 219 |
| com.syncleus.robocode.Dreadnaught 0.1 | 2.8 | 10.5% | 8 |
| germ.TheMind .2 | 4.3 | 10.0% | 9 |
| agrach.Dalek 1.0 | 4.8 | 9.3% | 11 |
| EBBU.Sim2 1.02 | 5.4 | 9.3% | 9 |
| lmk.ACPFinal 0.1 | 5.6 | 9.0% | 7 |
| mn.nano.perceptual.Impact 1.3.0 | 6.9 | 8.4% | 0 |
| mb.Beast 0.1 | 7.1 | 8.3% | 5 |
| stelo.UntouchableNano 1.3 | 7.8 | 8.2% | 8 |
| skm.Ryubot 1.0 | 9.5 | 7.1% | 4 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.9 | 93.7 | 27 / 35 | 5993 |
| 2 | 1 | 69.2 | 91.4 | 28 / 35 | 5627 |
| 3 | 1 | 71.2 | 97.5 | 31 / 35 | 5997 |
| 4 | 1 | 67.4 | 81.9 | 24 / 35 | 5840 |
| 5 | 1 | 70.6 | 94.9 | 32 / 35 | 6152 |
| 6 | 1 | 69.3 | 88.9 | 27 / 35 | 6339 |
| 7 | 1 | 65.2 | 77.5 | 22 / 35 | 5335 |
| 8 | 1 | 69.7 | 93.7 | 28 / 35 | 5808 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| com.syncleus.robocode.Dreadnaught 0.1 | 36 | 97% |
| lmk.ACPFinal 0.1 | 35 | 97% |
| mb.Beast 0.1 | 33 | 100% |
| stelo.UntouchableNano 1.3 | 31 | 87% |
| germ.TheMind .2 | 30 | 93% |
| agrach.Dalek 1.0 | 29 | 93% |
| EBBU.Sim2 1.02 | 23 | 91% |
| skm.Ryubot 1.0 | 12 | 100% |
| mn.nano.perceptual.Impact 1.3.0 | 2 | 100% |

Hadur died in 62 of 280 rounds, at a mean tick of 418. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| com.syncleus.robocode.Dreadnaught 0.1 | 13 | 21% | 49 |
| mn.nano.perceptual.Impact 1.3.0 | 12 | 19% | 20 |
| stelo.UntouchableNano 1.3 | 9 | 15% | 30 |
| agrach.Dalek 1.0 | 8 | 13% | 49 |
| lmk.ACPFinal 0.1 | 8 | 13% | 38 |
| EBBU.Sim2 1.02 | 5 | 8% | 26 |
| germ.TheMind .2 | 4 | 6% | 26 |
| mb.Beast 0.1 | 3 | 5% | 31 |
| skm.Ryubot 1.0 | 0 | 0% | 6 |

Posture (Hadur's M records, 266 rounds): 124797 melee ticks, 31289 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 88 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 88 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 41198 sent, 34999 reached their opponent, 9849 virtual hits (28.1% of those reached).

## Melee bench: F38

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 352 over 8 battles (44.0 per battle, most in one battle 48). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.7 | 90.7 | 181 / 280 | 1.84 | 19.5% | 39335 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 19.5% | 181 |
| justin.Mallais 14.0 | 2.0 | 15.7% | 49 |
| bvh.mini.Freya 0.55 | 3.4 | 12.2% | 11 |
| bts.mega.Gnarly 1.4 | 4.0 | 11.2% | 25 |
| cs.Wren 1.0 | 5.3 | 10.0% | 4 |
| kdf.KoulDestroyer 1.0 | 5.5 | 9.6% | 7 |
| davidalves.net.DuelistNanoMelee 1.01 | 7.0 | 8.0% | 1 |
| kawigi.spare.SpareParts 0.7.6nosnd | 7.9 | 6.4% | 1 |
| matt.UnderDark3 2.4.34 | 9.1 | 4.2% | 1 |
| bzdp.BoxCar 2.0 | 9.9 | 3.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.9 | 87.9 | 20 / 35 | 4844 |
| 2 | 1 | 68.3 | 87.3 | 20 / 35 | 4524 |
| 3 | 1 | 69.4 | 90.2 | 22 / 35 | 4961 |
| 4 | 1 | 72.0 | 96.5 | 27 / 35 | 5656 |
| 5 | 1 | 70.5 | 92.1 | 25 / 35 | 5040 |
| 6 | 1 | 70.1 | 91.7 | 23 / 35 | 4788 |
| 7 | 1 | 69.3 | 89.2 | 21 / 35 | 5029 |
| 8 | 1 | 69.3 | 90.8 | 23 / 35 | 4493 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| justin.Mallais 14.0 | 106 | 80% |
| bvh.mini.Freya 0.55 | 39 | 85% |
| bts.mega.Gnarly 1.4 | 38 | 71% |
| cs.Wren 1.0 | 14 | 93% |
| kdf.KoulDestroyer 1.0 | 13 | 85% |
| davidalves.net.DuelistNanoMelee 1.01 | 8 | 88% |
| kawigi.spare.SpareParts 0.7.6nosnd | 3 | 100% |
| matt.UnderDark3 2.4.34 | 2 | 100% |

Hadur died in 101 of 280 rounds, at a mean tick of 805. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| justin.Mallais 14.0 | 37 | 37% | 124 |
| bvh.mini.Freya 0.55 | 19 | 19% | 38 |
| bts.mega.Gnarly 1.4 | 16 | 16% | 50 |
| kdf.KoulDestroyer 1.0 | 13 | 13% | 19 |
| cs.Wren 1.0 | 8 | 8% | 20 |
| davidalves.net.DuelistNanoMelee 1.01 | 3 | 3% | 12 |
| matt.UnderDark3 2.4.34 | 3 | 3% | 10 |
| kawigi.spare.SpareParts 0.7.6nosnd | 2 | 2% | 7 |

Posture (Hadur's M records, 265 rounds): 183477 melee ticks, 61234 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 41 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 41 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 58381 sent, 51537 reached their opponent, 10389 virtual hits (20.2% of those reached).

## Melee bench: F39

hadur117.Hadur 3.27aa against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 286 over 8 battles (35.8 per battle, most in one battle 40). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.9 | 95.0 | 218 / 280 | 1.40 | 23.6% | 47223 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 23.6% | 218 |
| bvh.fry.Freya 0.82 | 2.0 | 16.0% | 18 |
| az.Ololobot 0.2.4 | 3.0 | 13.7% | 38 |
| winamp32.micro.MicroMacro 1.0 | 4.6 | 9.4% | 3 |
| gimp.GimpBot 0.1 | 5.4 | 8.7% | 1 |
| apollokidd.ApolloKidd 0.9 | 5.6 | 8.7% | 0 |
| stelo.SoRobotNanoMelee 1.2 | 6.8 | 7.7% | 2 |
| whitesquare.robots.SkynetAdvanced 1.1 | 7.8 | 6.9% | 0 |
| dcs.Eater_of_Worlds 1.1.3-A | 8.9 | 5.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.4 | 95.7 | 27 / 35 | 6259 |
| 2 | 1 | 71.6 | 92.5 | 25 / 35 | 6038 |
| 3 | 1 | 71.5 | 95.0 | 29 / 35 | 5528 |
| 4 | 1 | 72.9 | 98.6 | 31 / 35 | 5975 |
| 5 | 1 | 71.2 | 94.6 | 27 / 35 | 5286 |
| 6 | 1 | 70.3 | 91.4 | 22 / 35 | 5656 |
| 7 | 1 | 73.2 | 96.4 | 30 / 35 | 6458 |
| 8 | 1 | 72.2 | 95.4 | 27 / 35 | 6023 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| az.Ololobot 0.2.4 | 118 | 83% |
| bvh.fry.Freya 0.82 | 95 | 88% |
| winamp32.micro.MicroMacro 1.0 | 14 | 86% |
| gimp.GimpBot 0.1 | 12 | 100% |
| stelo.SoRobotNanoMelee 1.2 | 6 | 100% |
| apollokidd.ApolloKidd 0.9 | 4 | 100% |
| whitesquare.robots.SkynetAdvanced 1.1 | 2 | 100% |

Hadur died in 63 of 280 rounds, at a mean tick of 1035. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| az.Ololobot 0.2.4 | 28 | 44% | 134 |
| bvh.fry.Freya 0.82 | 22 | 35% | 83 |
| winamp32.micro.MicroMacro 1.0 | 5 | 8% | 19 |
| stelo.SoRobotNanoMelee 1.2 | 4 | 6% | 6 |
| gimp.GimpBot 0.1 | 2 | 3% | 18 |
| apollokidd.ApolloKidd 0.9 | 2 | 3% | 9 |
| whitesquare.robots.SkynetAdvanced 1.1 | 0 | 0% | 5 |
| dcs.Eater_of_Worlds 1.1.3-A | 0 | 0% | 4 |

Posture (Hadur's M records, 265 rounds): 202623 melee ticks, 120428 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 49 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 49 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 58811 sent, 53074 reached their opponent, 9233 virtual hits (17.4% of those reached).

## Melee bench: F40

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 332 over 8 battles (41.5 per battle, most in one battle 49). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.4 | 91.5 | 204 / 280 | 1.76 | 20.7% | 44152 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 20.7% | 204 |
| kawigi.mini.Coriantumr 1.1 | 2.0 | 14.6% | 34 |
| kano.gamma.KanoGamma 1.8 | 3.5 | 12.5% | 15 |
| mz.AntiGrav 1.0 | 4.0 | 11.4% | 6 |
| Polkwane.SmashMelee 1.0 | 4.5 | 10.6% | 9 |
| stelo.Randomness 1.0 | 6.5 | 9.0% | 9 |
| alpha.BlackIce 1.0 | 6.6 | 8.6% | 3 |
| amk.superstrike.SuperStrike 0.3 | 7.9 | 6.3% | 0 |
| testantiswapgun.AntiSwap 1.0 | 9.3 | 3.6% | 0 |
| sample.Corners 1.0 | 9.8 | 2.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.3 | 94.9 | 31 / 35 | 6055 |
| 2 | 1 | 71.9 | 93.7 | 28 / 35 | 5616 |
| 3 | 1 | 70.9 | 91.1 | 25 / 35 | 5130 |
| 4 | 1 | 71.1 | 91.4 | 24 / 35 | 5529 |
| 5 | 1 | 69.3 | 86.7 | 22 / 35 | 4839 |
| 6 | 1 | 71.1 | 89.5 | 24 / 35 | 5819 |
| 7 | 1 | 70.8 | 89.5 | 22 / 35 | 5341 |
| 8 | 1 | 72.8 | 95.2 | 28 / 35 | 5823 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kawigi.mini.Coriantumr 1.1 | 89 | 88% |
| kano.gamma.KanoGamma 1.8 | 59 | 90% |
| mz.AntiGrav 1.0 | 32 | 94% |
| Polkwane.SmashMelee 1.0 | 23 | 91% |
| stelo.Randomness 1.0 | 14 | 71% |
| alpha.BlackIce 1.0 | 9 | 89% |
| amk.superstrike.SuperStrike 0.3 | 3 | 100% |

Hadur died in 77 of 280 rounds, at a mean tick of 780. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kawigi.mini.Coriantumr 1.1 | 24 | 31% | 90 |
| kano.gamma.KanoGamma 1.8 | 20 | 26% | 75 |
| Polkwane.SmashMelee 1.0 | 10 | 13% | 23 |
| mz.AntiGrav 1.0 | 7 | 9% | 23 |
| stelo.Randomness 1.0 | 6 | 8% | 26 |
| alpha.BlackIce 1.0 | 5 | 6% | 22 |
| amk.superstrike.SuperStrike 0.3 | 4 | 5% | 15 |
| testantiswapgun.AntiSwap 1.0 | 1 | 1% | 5 |

Posture (Hadur's M records, 266 rounds): 196955 melee ticks, 61538 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 286 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 286 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 63064 sent, 56439 reached their opponent, 11096 virtual hits (19.7% of those reached).

## Melee bench: F41

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 269 over 8 battles (33.6 per battle, most in one battle 41). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.9 | 90.1 | 181 / 280 | 1.89 | 19.4% | 38141 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 19.4% | 181 |
| eem.EvBotNG v12.8 | 2.0 | 15.1% | 59 |
| ary.Swarm 1.1 | 3.4 | 12.9% | 11 |
| lessonz.robocode.Oz 0.5.0 | 3.6 | 12.4% | 13 |
| simonton.nano.MeleeSeed 1.8 | 5.0 | 11.2% | 12 |
| shrub.Silver v048 | 6.0 | 8.9% | 3 |
| zyx.nano.Ant 1.1 | 7.0 | 7.6% | 1 |
| jsal.Jsalbot 1.0 | 8.5 | 5.2% | 0 |
| stelo.Mirror 1.1 | 8.5 | 5.2% | 0 |
| acogdev.alpha 0.2 | 10.0 | 2.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.9 | 88.9 | 22 / 35 | 4792 |
| 2 | 1 | 70.7 | 92.1 | 24 / 35 | 4681 |
| 3 | 1 | 69.3 | 89.2 | 21 / 35 | 4716 |
| 4 | 1 | 70.3 | 89.8 | 26 / 35 | 4855 |
| 5 | 1 | 69.6 | 90.5 | 23 / 35 | 4553 |
| 6 | 1 | 70.0 | 90.5 | 22 / 35 | 4913 |
| 7 | 1 | 69.4 | 89.5 | 20 / 35 | 4724 |
| 8 | 1 | 70.0 | 90.2 | 23 / 35 | 4907 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.EvBotNG v12.8 | 99 | 72% |
| lessonz.robocode.Oz 0.5.0 | 45 | 91% |
| ary.Swarm 1.1 | 39 | 95% |
| simonton.nano.MeleeSeed 1.8 | 30 | 90% |
| shrub.Silver v048 | 3 | 100% |
| stelo.Mirror 1.1 | 2 | 100% |
| zyx.nano.Ant 1.1 | 1 | 0% |

Hadur died in 99 of 280 rounds, at a mean tick of 893. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.EvBotNG v12.8 | 49 | 49% | 127 |
| lessonz.robocode.Oz 0.5.0 | 21 | 21% | 53 |
| ary.Swarm 1.1 | 14 | 14% | 37 |
| simonton.nano.MeleeSeed 1.8 | 10 | 10% | 43 |
| shrub.Silver v048 | 2 | 2% | 4 |
| zyx.nano.Ant 1.1 | 1 | 1% | 5 |
| stelo.Mirror 1.1 | 1 | 1% | 4 |
| acogdev.alpha 0.2 | 1 | 1% | 2 |
| jsal.Jsalbot 1.0 | 0 | 0% | 4 |

Posture (Hadur's M records, 267 rounds): 198769 melee ticks, 95149 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 58 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 58 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 64393 sent, 57628 reached their opponent, 8418 virtual hits (14.6% of those reached).

## Melee bench: F42

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 299 over 8 battles (37.4 per battle, most in one battle 55). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.8 | 92.5 | 201 / 280 | 1.68 | 21.1% | 50567 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 21.1% | 201 |
| wompi.Wallaby 5.1 | 2.0 | 15.3% | 39 |
| maribo.mini.MiniQuester 0.1 | 3.4 | 13.2% | 13 |
| ara.Shera 0.88 | 3.6 | 12.9% | 27 |
| amz.NanoClone 1.41 | 5.1 | 8.5% | 0 |
| dsw.StaticD 1.0 | 6.4 | 6.9% | 0 |
| maribo.IotaCT 1.1 | 7.0 | 6.5% | 0 |
| mme.NikeEnhanced 2.0 | 8.0 | 6.0% | 0 |
| stelo.MirrorMicro 1.0 | 8.6 | 5.4% | 0 |
| de.simpleworks.robocode.bots.swiBot 1.1 | 9.9 | 4.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.4 | 92.4 | 26 / 35 | 5979 |
| 2 | 1 | 70.3 | 89.8 | 21 / 35 | 5830 |
| 3 | 1 | 72.3 | 93.0 | 24 / 35 | 6691 |
| 4 | 1 | 71.9 | 91.4 | 26 / 35 | 6450 |
| 5 | 1 | 71.6 | 92.1 | 24 / 35 | 6335 |
| 6 | 1 | 71.1 | 91.7 | 23 / 35 | 5991 |
| 7 | 1 | 72.3 | 92.7 | 27 / 35 | 6550 |
| 8 | 1 | 73.2 | 96.5 | 30 / 35 | 6741 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| wompi.Wallaby 5.1 | 110 | 89% |
| maribo.mini.MiniQuester 0.1 | 62 | 98% |
| ara.Shera 0.88 | 48 | 69% |
| dsw.StaticD 1.0 | 4 | 100% |
| amz.NanoClone 1.41 | 2 | 100% |
| mme.NikeEnhanced 2.0 | 2 | 100% |
| stelo.MirrorMicro 1.0 | 1 | 100% |

Hadur died in 80 of 280 rounds, at a mean tick of 888. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| wompi.Wallaby 5.1 | 29 | 36% | 106 |
| ara.Shera 0.88 | 29 | 36% | 73 |
| maribo.mini.MiniQuester 0.1 | 8 | 10% | 67 |
| stelo.MirrorMicro 1.0 | 5 | 6% | 8 |
| mme.NikeEnhanced 2.0 | 3 | 4% | 8 |
| amz.NanoClone 1.41 | 3 | 4% | 5 |
| dsw.StaticD 1.0 | 2 | 3% | 11 |
| de.simpleworks.robocode.bots.swiBot 1.1 | 1 | 1% | 1 |
| maribo.IotaCT 1.1 | 0 | 0% | 1 |

Posture (Hadur's M records, 264 rounds): 209802 melee ticks, 70329 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 41 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 41 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 1.

Targeting waves (264 rounds): 65003 sent, 58651 reached their opponent, 10775 virtual hits (18.4% of those reached).

## Melee bench: F43

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 309 over 8 battles (38.6 per battle, most in one battle 45). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.0 | 83.8 | 88 / 280 | 2.45 | 17.3% | 36437 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| jk.melee.Neuromancer 7.12 | 1.0 | 20.0% | 164 |
| hadur117.Hadur 3.27aa | 2.0 | 17.3% | 88 |
| brainfade.melee.Dusk 0.44 | 3.1 | 12.6% | 21 |
| dummy.micro.Sparrow 2.5 | 4.1 | 11.4% | 3 |
| wcsv.melee.EngineerMelee 0.1 | 4.9 | 10.4% | 2 |
| Krabb.akim2.Akim2 1.1b | 5.9 | 9.2% | 2 |
| mz.NanoGod 2.02 | 7.4 | 7.8% | 0 |
| jab.DiamondStealer 5 | 7.6 | 7.4% | 0 |
| cvt.Firsty 1.0 | 9.0 | 3.5% | 0 |
| sample.SittingDuck 1.0 | 10.0 | 0.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 69.2 | 86.0 | 13 / 35 | 4887 |
| 2 | 2 | 68.5 | 85.1 | 12 / 35 | 4661 |
| 3 | 2 | 69.6 | 88.6 | 15 / 35 | 4831 |
| 4 | 2 | 67.1 | 82.2 | 8 / 35 | 4307 |
| 5 | 2 | 68.7 | 86.0 | 10 / 35 | 4797 |
| 6 | 2 | 68.5 | 83.8 | 15 / 35 | 4568 |
| 7 | 2 | 66.6 | 79.4 | 10 / 35 | 4365 |
| 8 | 2 | 65.7 | 79.7 | 5 / 35 | 4021 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| jk.melee.Neuromancer 7.12 | 118 | 39% |
| brainfade.melee.Dusk 0.44 | 28 | 82% |
| dummy.micro.Sparrow 2.5 | 10 | 100% |
| wcsv.melee.EngineerMelee 0.1 | 9 | 89% |
| Krabb.akim2.Akim2 1.1b | 1 | 100% |

Hadur died in 192 of 280 rounds, at a mean tick of 1524. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| jk.melee.Neuromancer 7.12 | 115 | 60% | 163 |
| brainfade.melee.Dusk 0.44 | 29 | 15% | 53 |
| dummy.micro.Sparrow 2.5 | 17 | 9% | 22 |
| wcsv.melee.EngineerMelee 0.1 | 15 | 8% | 21 |
| Krabb.akim2.Akim2 1.1b | 7 | 4% | 11 |
| mz.NanoGod 2.02 | 7 | 4% | 8 |
| jab.DiamondStealer 5 | 2 | 1% | 2 |

Posture (Hadur's M records, 268 rounds): 202450 melee ticks, 234270 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 31 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (268 rounds): longest scan gap while four or more were alive 31 ticks (268 rounds over 8); rounds whose longest gap at any count was over 8: 268; robots dropped as dead without a death event: 1.

Targeting waves (268 rounds): 62814 sent, 56086 reached their opponent, 8839 virtual hits (15.8% of those reached).

## Melee bench: F44

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 355 over 8 battles (44.4 per battle, most in one battle 52). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.2 | 94.0 | 206 / 280 | 1.54 | 21.6% | 50218 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 21.6% | 206 |
| stelo.Liblix 0.3.1 | 2.0 | 15.7% | 49 |
| tzu.TheArtOfWar 1.2 | 3.0 | 13.7% | 22 |
| jwirde.Gort 2.0 | 4.5 | 9.2% | 4 |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 4.9 | 8.9% | 1 |
| disan.Chair 2.2.0 | 6.0 | 7.6% | 1 |
| stf.PanzerGeneral 0.1 | 7.1 | 7.0% | 0 |
| wompi.Quokka 1.6 | 7.9 | 6.4% | 0 |
| amk.jointstrike.JointStrike 0.2 | 9.3 | 5.0% | 0 |
| sample.Crazy 1.0 | 9.4 | 4.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.8 | 95.2 | 28 / 35 | 6624 |
| 2 | 1 | 72.2 | 94.6 | 29 / 35 | 5950 |
| 3 | 1 | 72.7 | 95.6 | 27 / 35 | 6321 |
| 4 | 1 | 72.0 | 93.0 | 25 / 35 | 6533 |
| 5 | 1 | 73.4 | 96.8 | 28 / 35 | 6597 |
| 6 | 1 | 71.6 | 93.0 | 23 / 35 | 6138 |
| 7 | 1 | 72.9 | 96.8 | 29 / 35 | 6258 |
| 8 | 1 | 69.6 | 86.7 | 17 / 35 | 5797 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| stelo.Liblix 0.3.1 | 127 | 81% |
| tzu.TheArtOfWar 1.2 | 71 | 85% |
| jwirde.Gort 2.0 | 18 | 100% |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 11 | 91% |
| disan.Chair 2.2.0 | 5 | 100% |
| sample.Crazy 1.0 | 3 | 100% |
| stf.PanzerGeneral 0.1 | 3 | 100% |
| amk.jointstrike.JointStrike 0.2 | 2 | 100% |
| wompi.Quokka 1.6 | 2 | 100% |

Hadur died in 77 of 280 rounds, at a mean tick of 992. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| stelo.Liblix 0.3.1 | 44 | 57% | 145 |
| tzu.TheArtOfWar 1.2 | 16 | 21% | 67 |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 4 | 5% | 12 |
| jwirde.Gort 2.0 | 3 | 4% | 26 |
| disan.Chair 2.2.0 | 2 | 3% | 12 |
| wompi.Quokka 1.6 | 2 | 3% | 4 |
| stf.PanzerGeneral 0.1 | 2 | 3% | 4 |
| amk.jointstrike.JointStrike 0.2 | 1 | 1% | 8 |
| sample.Crazy 1.0 | 0 | 0% | 2 |
3 death(s) with no robot to name.

Posture (Hadur's M records, 265 rounds): 198899 melee ticks, 81142 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 49 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 49 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 66846 sent, 60628 reached their opponent, 11856 virtual hits (19.6% of those reached).

## Melee bench: F45

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 327 over 8 battles (40.9 per battle, most in one battle 45). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.5 | 90.4 | 165 / 280 | 1.87 | 20.5% | 46254 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 20.5% | 165 |
| jje.BagPuss 1.2 | 2.5 | 12.3% | 7 |
| eem.IWillFireNoBullet v2.8 | 3.3 | 11.6% | 86 |
| myl.nano.Graviton 1.10 | 3.6 | 11.1% | 6 |
| sul.Lunar 1.1 | 4.9 | 10.2% | 7 |
| fm.claire 1.7 | 6.4 | 8.7% | 1 |
| hvilela.HVilela 0.9 | 7.1 | 8.5% | 1 |
| pez.mini.ChironexFleckeri 0.5 | 7.3 | 8.0% | 4 |
| wit.Deep7 2.0 | 9.0 | 5.3% | 5 |
| abud.ThirdRobo 1.0 | 10.0 | 4.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.0 | 87.9 | 17 / 35 | 5220 |
| 2 | 1 | 72.0 | 93.0 | 25 / 35 | 6245 |
| 3 | 1 | 69.8 | 90.2 | 17 / 35 | 5533 |
| 4 | 1 | 68.6 | 83.8 | 18 / 35 | 5397 |
| 5 | 1 | 70.2 | 89.8 | 20 / 35 | 5703 |
| 6 | 1 | 72.2 | 93.0 | 27 / 35 | 6173 |
| 7 | 1 | 71.4 | 91.7 | 20 / 35 | 6176 |
| 8 | 1 | 71.0 | 93.3 | 21 / 35 | 5807 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.IWillFireNoBullet v2.8 | 94 | 53% |
| jje.BagPuss 1.2 | 39 | 95% |
| myl.nano.Graviton 1.10 | 32 | 94% |
| sul.Lunar 1.1 | 28 | 89% |
| pez.mini.ChironexFleckeri 0.5 | 12 | 92% |
| hvilela.HVilela 0.9 | 5 | 100% |
| fm.claire 1.7 | 4 | 100% |
| wit.Deep7 2.0 | 3 | 100% |

Hadur died in 116 of 280 rounds, at a mean tick of 1556. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.IWillFireNoBullet v2.8 | 53 | 46% | 0 |
| jje.BagPuss 1.2 | 22 | 19% | 87 |
| myl.nano.Graviton 1.10 | 17 | 15% | 49 |
| sul.Lunar 1.1 | 10 | 9% | 68 |
| fm.claire 1.7 | 6 | 5% | 19 |
| pez.mini.ChironexFleckeri 0.5 | 5 | 4% | 27 |
| hvilela.HVilela 0.9 | 1 | 1% | 13 |
| abud.ThirdRobo 1.0 | 1 | 1% | 4 |
| wit.Deep7 2.0 | 0 | 0% | 10 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 267 rounds): 243842 melee ticks, 124218 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 77 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 77 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 74685 sent, 68250 reached their opponent, 9539 virtual hits (14.0% of those reached).

## Melee bench: F46

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (roborumble.RoboRumbleAtHome x1), parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 257 over 8 battles (32.1 per battle, most in one battle 46). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.4 | 84.9 | 109 / 280 | 2.36 | 17.5% | 37035 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.4 | 17.5% | 109 |
| rsalesc.melee.Medina 0.4.5 | 2.3 | 16.5% | 91 |
| kc.mini.Mirage 0.2 | 2.4 | 16.6% | 65 |
| mz.MicroSheep 1.0 | 4.8 | 9.9% | 2 |
| cx.Princess 1.0 | 4.9 | 9.8% | 12 |
| sadoner.killer 0.2 | 5.4 | 9.2% | 0 |
| arthord.NanoSatanMelee Beta | 7.0 | 7.1% | 1 |
| jeremyreeder.collective.Prophet 5 | 8.3 | 5.5% | 0 |
| kurios.DOSexe .9a | 8.8 | 4.9% | 0 |
| mbro.Detektor3 0.1.1 | 10.0 | 3.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 66.4 | 83.8 | 11 / 35 | 4212 |
| 2 | 1 | 67.9 | 86.7 | 14 / 35 | 4693 |
| 3 | 1 | 67.2 | 84.8 | 14 / 35 | 4516 |
| 4 | 1 | 67.5 | 85.4 | 11 / 35 | 4733 |
| 5 | 1 | 67.4 | 85.4 | 14 / 35 | 4554 |
| 6 | 1 | 69.5 | 90.2 | 18 / 35 | 5085 |
| 7 | 2 | 67.2 | 81.9 | 15 / 35 | 4719 |
| 8 | 2 | 66.2 | 81.0 | 12 / 35 | 4523 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kc.mini.Mirage 0.2 | 90 | 77% |
| rsalesc.melee.Medina 0.4.5 | 64 | 41% |
| cx.Princess 1.0 | 12 | 67% |
| arthord.NanoSatanMelee Beta | 4 | 75% |
| mz.MicroSheep 1.0 | 2 | 100% |
| sadoner.killer 0.2 | 1 | 100% |

Hadur died in 171 of 280 rounds, at a mean tick of 985. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rsalesc.melee.Medina 0.4.5 | 75 | 44% | 106 |
| kc.mini.Mirage 0.2 | 50 | 29% | 111 |
| cx.Princess 1.0 | 17 | 10% | 26 |
| sadoner.killer 0.2 | 12 | 7% | 12 |
| arthord.NanoSatanMelee Beta | 7 | 4% | 11 |
| mz.MicroSheep 1.0 | 7 | 4% | 10 |
| kurios.DOSexe .9a | 2 | 1% | 3 |
| jeremyreeder.collective.Prophet 5 | 1 | 1% | 1 |

Posture (Hadur's M records, 268 rounds): 203744 melee ticks, 96609 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 47 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (268 rounds): longest scan gap while four or more were alive 47 ticks (268 rounds over 8); rounds whose longest gap at any count was over 8: 268; robots dropped as dead without a death event: 0.

Targeting waves (268 rounds): 58406 sent, 51691 reached their opponent, 7253 virtual hits (14.0% of those reached).

