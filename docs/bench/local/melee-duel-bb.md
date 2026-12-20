# Bench suite: melee-census-317.txt

## Melee bench: F01

hadur117.Hadur 3.26bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 286 over 8 battles (35.8 per battle, most in one battle 50). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.6 | 90.1 | 151 / 280 | 1.89 | 19.2% | 45007 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26bb | 1.3 | 19.2% | 151 |
| voidious.Diamond 1.8.28 | 1.8 | 18.1% | 108 |
| sgp.JollyNinja 3.53 | 3.6 | 11.3% | 7 |
| simonton.nano.WeekendObsession_Melee 1.0 | 3.8 | 10.8% | 4 |
| lorneswork.Predator 1.0 | 5.3 | 9.9% | 5 |
| mz.MicroGodMelee 1 | 5.5 | 9.8% | 4 |
| adt.Ar2 1.0 | 6.9 | 7.6% | 1 |
| kawigi.sbf.FloodSonnet 0.9 | 8.3 | 5.7% | 1 |
| skm.butterfly 1.0 | 8.8 | 4.7% | 1 |
| mym.EdgeStalker 1.0 | 10.0 | 2.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.1 | 93.0 | 22 / 35 | 5876 |
| 2 | 2 | 69.3 | 91.4 | 17 / 35 | 5229 |
| 3 | 2 | 67.3 | 85.7 | 11 / 35 | 5304 |
| 4 | 1 | 71.0 | 90.2 | 21 / 35 | 6389 |
| 5 | 1 | 69.6 | 88.9 | 18 / 35 | 5742 |
| 6 | 1 | 70.4 | 94.0 | 21 / 35 | 5670 |
| 7 | 1 | 70.1 | 91.7 | 24 / 35 | 5454 |
| 8 | 1 | 68.3 | 86.0 | 17 / 35 | 5343 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| voidious.Diamond 1.8.28 | 164 | 64% |
| sgp.JollyNinja 3.53 | 21 | 76% |
| mz.MicroGodMelee 1 | 13 | 85% |
| simonton.nano.WeekendObsession_Melee 1.0 | 12 | 83% |
| lorneswork.Predator 1.0 | 7 | 71% |
| adt.Ar2 1.0 | 2 | 100% |
| skm.butterfly 1.0 | 1 | 100% |
| mym.EdgeStalker 1.0 | 1 | 100% |

Hadur died in 133 of 280 rounds, at a mean tick of 1359. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| voidious.Diamond 1.8.28 | 73 | 55% | 181 |
| simonton.nano.WeekendObsession_Melee 1.0 | 16 | 12% | 25 |
| lorneswork.Predator 1.0 | 15 | 11% | 19 |
| sgp.JollyNinja 3.53 | 14 | 11% | 25 |
| mz.MicroGodMelee 1 | 5 | 4% | 16 |
| adt.Ar2 1.0 | 3 | 2% | 6 |
| kawigi.sbf.FloodSonnet 0.9 | 3 | 2% | 3 |
| skm.butterfly 1.0 | 1 | 1% | 3 |
| mym.EdgeStalker 1.0 | 1 | 1% | 1 |
2 death(s) with no robot to name.

Posture (Hadur's M records, 267 rounds): 183697 melee ticks, 328064 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 78 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 78 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 57751 sent, 51192 reached their opponent, 9545 virtual hits (18.6% of those reached).

## Melee bench: F02

hadur117.Hadur 3.26bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 309 over 8 battles (38.6 per battle, most in one battle 45). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.4 | 90.1 | 181 / 280 | 1.89 | 20.2% | 44770 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26bb | 1.0 | 20.2% | 181 |
| pulsar.PulsarMax 0.8.9 | 2.1 | 14.4% | 44 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 3.3 | 12.1% | 23 |
| lrem.micro.SpikeSoldier 0.4 | 4.3 | 10.5% | 1 |
| com.cohesiva.robocode.ManOwaR 1.0 | 4.4 | 10.2% | 11 |
| fnc.bandit.Bandit 5.2.0 | 6.5 | 8.2% | 2 |
| sch.Simone 0.3d | 7.0 | 7.6% | 10 |
| Noran.BitchingElk 0.054 | 7.5 | 7.6% | 6 |
| stelo.PatternRobot 1.0 | 9.1 | 5.3% | 1 |
| fullsail.SweetTea 1.1 | 9.9 | 3.8% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.5 | 92.1 | 25 / 35 | 5988 |
| 2 | 1 | 70.4 | 90.5 | 21 / 35 | 5829 |
| 3 | 1 | 70.8 | 92.4 | 24 / 35 | 5648 |
| 4 | 1 | 70.6 | 91.4 | 24 / 35 | 5280 |
| 5 | 1 | 70.8 | 89.8 | 22 / 35 | 6044 |
| 6 | 1 | 70.8 | 92.1 | 23 / 35 | 5417 |
| 7 | 1 | 69.6 | 89.2 | 20 / 35 | 5287 |
| 8 | 1 | 68.3 | 83.5 | 22 / 35 | 5277 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| pulsar.PulsarMax 0.8.9 | 86 | 70% |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 51 | 84% |
| com.cohesiva.robocode.ManOwaR 1.0 | 29 | 86% |
| lrem.micro.SpikeSoldier 0.4 | 21 | 95% |
| Noran.BitchingElk 0.054 | 20 | 85% |
| sch.Simone 0.3d | 14 | 71% |
| fnc.bandit.Bandit 5.2.0 | 2 | 50% |
| stelo.PatternRobot 1.0 | 2 | 100% |
| fullsail.SweetTea 1.1 | 2 | 100% |

Hadur died in 100 of 280 rounds, at a mean tick of 967. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pulsar.PulsarMax 0.8.9 | 39 | 39% | 103 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 19 | 19% | 63 |
| lrem.micro.SpikeSoldier 0.4 | 10 | 10% | 30 |
| com.cohesiva.robocode.ManOwaR 1.0 | 9 | 9% | 33 |
| sch.Simone 0.3d | 9 | 9% | 17 |
| Noran.BitchingElk 0.054 | 5 | 5% | 20 |
| fnc.bandit.Bandit 5.2.0 | 5 | 5% | 6 |
| stelo.PatternRobot 1.0 | 2 | 2% | 5 |
| fullsail.SweetTea 1.1 | 2 | 2% | 3 |

Posture (Hadur's M records, 267 rounds): 217557 melee ticks, 78337 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 55 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 55 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 75251 sent, 68738 reached their opponent, 11029 virtual hits (16.0% of those reached).

## Melee bench: F03

hadur117.Hadur 3.26bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 234 over 8 battles (29.3 per battle, most in one battle 35). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.5 | 93.2 | 227 / 280 | 1.61 | 21.1% | 52936 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26bb | 1.0 | 21.1% | 227 |
| radnor.DoctorBob 1.42 | 2.1 | 13.9% | 17 |
| vuen.Cake 2.51 | 3.4 | 12.5% | 22 |
| kawigi.nano.Lib 1.0 | 3.5 | 12.5% | 12 |
| urdos.URDOS 1.3 | 5.0 | 9.4% | 1 |
| adt.Ar1 2.1 | 6.0 | 7.8% | 0 |
| oa.weak.FlyMk1 0.1 | 7.4 | 6.6% | 0 |
| ghent.ArthurPanzergon 1.0.0 | 8.4 | 6.1% | 1 |
| de.simpleworks.robocode.bots.swiBot 1.0 | 8.9 | 5.1% | 0 |
| bwbaugh.nano.Tirunculus 0.0.0a | 9.4 | 5.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.1 | 93.7 | 29 / 35 | 6858 |
| 2 | 1 | 71.1 | 90.8 | 27 / 35 | 6731 |
| 3 | 1 | 71.7 | 93.0 | 27 / 35 | 6802 |
| 4 | 1 | 71.5 | 92.7 | 29 / 35 | 6588 |
| 5 | 1 | 72.3 | 96.2 | 29 / 35 | 6784 |
| 6 | 1 | 71.7 | 95.9 | 30 / 35 | 6341 |
| 7 | 1 | 71.6 | 93.3 | 30 / 35 | 6559 |
| 8 | 1 | 70.3 | 90.2 | 26 / 35 | 6273 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| vuen.Cake 2.51 | 104 | 88% |
| radnor.DoctorBob 1.42 | 74 | 97% |
| kawigi.nano.Lib 1.0 | 48 | 100% |
| oa.weak.FlyMk1 0.1 | 7 | 100% |
| urdos.URDOS 1.3 | 4 | 100% |
| adt.Ar1 2.1 | 2 | 100% |
| de.simpleworks.robocode.bots.swiBot 1.0 | 1 | 100% |

Hadur died in 53 of 280 rounds, at a mean tick of 665. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| radnor.DoctorBob 1.42 | 15 | 28% | 80 |
| vuen.Cake 2.51 | 14 | 26% | 106 |
| bwbaugh.nano.Tirunculus 0.0.0a | 6 | 11% | 9 |
| urdos.URDOS 1.3 | 5 | 9% | 15 |
| kawigi.nano.Lib 1.0 | 4 | 8% | 33 |
| adt.Ar1 2.1 | 4 | 8% | 8 |
| ghent.ArthurPanzergon 1.0.0 | 3 | 6% | 6 |
| oa.weak.FlyMk1 0.1 | 2 | 4% | 11 |
| de.simpleworks.robocode.bots.swiBot 1.0 | 0 | 0% | 10 |

Posture (Hadur's M records, 264 rounds): 166028 melee ticks, 55062 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 97 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 95 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 49355 sent, 42985 reached their opponent, 10305 virtual hits (24.0% of those reached).

## Melee bench: F04

hadur117.Hadur 3.26bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 208 over 8 battles (26.0 per battle, most in one battle 29). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.9 | 88.0 | 80 / 280 | 2.08 | 18.9% | 49242 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 21.3% | 174 |
| hadur117.Hadur 3.26bb | 2.0 | 18.9% | 80 |
| apc.LeeroyJenkins2 1.0 | 3.0 | 14.1% | 18 |
| TNT.TNT 0.99.1 | 4.0 | 10.5% | 7 |
| josago.Jorgito 0.16 | 5.1 | 8.8% | 1 |
| css.Delitioner 0.11 | 6.0 | 7.4% | 1 |
| tj.zombie1n 1.0.1 | 7.3 | 6.0% | 0 |
| rampancy.Durandal 2.1d | 7.6 | 5.7% | 0 |
| sp.Nanos.Ember 1.1 | 9.5 | 3.6% | 0 |
| spin.Bugstard 0.012b | 9.5 | 3.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 70.7 | 89.2 | 10 / 35 | 6358 |
| 2 | 2 | 69.9 | 86.3 | 13 / 35 | 6057 |
| 3 | 2 | 70.5 | 91.1 | 11 / 35 | 6253 |
| 4 | 2 | 69.4 | 85.7 | 7 / 35 | 6189 |
| 5 | 2 | 69.6 | 88.9 | 12 / 35 | 5923 |
| 6 | 2 | 69.7 | 87.0 | 9 / 35 | 6187 |
| 7 | 2 | 68.8 | 87.0 | 8 / 35 | 5787 |
| 8 | 2 | 70.6 | 88.9 | 10 / 35 | 6488 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 170 | 29% |
| apc.LeeroyJenkins2 1.0 | 29 | 72% |
| TNT.TNT 0.99.1 | 12 | 50% |
| josago.Jorgito 0.16 | 5 | 80% |

Hadur died in 202 of 280 rounds, at a mean tick of 2284. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 140 | 69% | 192 |
| apc.LeeroyJenkins2 1.0 | 37 | 18% | 53 |
| TNT.TNT 0.99.1 | 12 | 6% | 19 |
| josago.Jorgito 0.16 | 9 | 4% | 12 |
| css.Delitioner 0.11 | 3 | 1% | 4 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 267 rounds): 250576 melee ticks, 378425 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 74 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 74 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 74906 sent, 68424 reached their opponent, 9709 virtual hits (14.2% of those reached).

## Melee bench: F05

hadur117.Hadur 3.26bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 188 over 8 battles (23.5 per battle, most in one battle 31). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 65.6 | 79.6 | 65 / 280 | 2.83 | 16.0% | 34986 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| cb.fire.Firestarter 2.0f | 1.5 | 17.6% | 122 |
| justin.DemonicRage 3.4 | 1.8 | 17.0% | 72 |
| hadur117.Hadur 3.26bb | 2.8 | 16.0% | 65 |
| wompi.Numbat 2.1 | 4.0 | 12.5% | 13 |
| ms.Ares 0.19 | 5.4 | 9.3% | 1 |
| axeBots.HataMoto 3.09 | 5.6 | 9.1% | 8 |
| davidalves.net.DuelistMicroMelee 1.4 | 7.3 | 5.4% | 0 |
| supersample.SuperBoxBot 1.0 | 7.9 | 5.3% | 0 |
| GarmBox.Oranges 1.0 | 9.3 | 4.0% | 0 |
| Queens_teamrobot.UltraRazor 1.0 | 9.6 | 3.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 3 | 66.3 | 81.3 | 9 / 35 | 4484 |
| 2 | 3 | 65.7 | 78.7 | 8 / 35 | 4520 |
| 3 | 3 | 64.8 | 77.1 | 9 / 35 | 4204 |
| 4 | 3 | 66.4 | 81.0 | 6 / 35 | 4830 |
| 5 | 2 | 66.6 | 81.3 | 13 / 35 | 4530 |
| 6 | 3 | 65.3 | 79.7 | 6 / 35 | 4052 |
| 7 | 3 | 63.8 | 76.2 | 6 / 35 | 4086 |
| 8 | 2 | 66.1 | 81.9 | 8 / 35 | 4280 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| justin.DemonicRage 3.4 | 55 | 56% |
| cb.fire.Firestarter 2.0f | 38 | 32% |
| wompi.Numbat 2.1 | 20 | 75% |
| ms.Ares 0.19 | 5 | 100% |
| axeBots.HataMoto 3.09 | 5 | 40% |

Hadur died in 215 of 280 rounds, at a mean tick of 958. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| justin.DemonicRage 3.4 | 82 | 38% | 111 |
| cb.fire.Firestarter 2.0f | 63 | 29% | 80 |
| wompi.Numbat 2.1 | 32 | 15% | 44 |
| axeBots.HataMoto 3.09 | 17 | 8% | 19 |
| ms.Ares 0.19 | 15 | 7% | 20 |
| supersample.SuperBoxBot 1.0 | 2 | 1% | 2 |
| Queens_teamrobot.UltraRazor 1.0 | 2 | 1% | 2 |
| GarmBox.Oranges 1.0 | 1 | 0% | 1 |
| davidalves.net.DuelistMicroMelee 1.4 | 1 | 0% | 1 |

Posture (Hadur's M records, 270 rounds): 204409 melee ticks, 84635 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 64 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (270 rounds): longest scan gap while four or more were alive 64 ticks (270 rounds over 8); rounds whose longest gap at any count was over 8: 270; robots dropped as dead without a death event: 0.

Targeting waves (270 rounds): 61859 sent, 54888 reached their opponent, 8515 virtual hits (15.5% of those reached).

## Melee bench: F06

hadur117.Hadur 3.26bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 245 over 8 battles (30.6 per battle, most in one battle 38). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.4 | 91.3 | 200 / 280 | 1.78 | 20.7% | 46604 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26bb | 1.0 | 20.7% | 200 |
| jekl.StoneGhost 0.7 | 2.1 | 14.9% | 20 |
| origin.SleepSiphon 1.7b | 2.9 | 13.3% | 34 |
| pe.minimelee.SandboxMiniMelee 1.1 | 4.3 | 11.6% | 16 |
| mld.Wisdom 1.0 | 4.8 | 10.5% | 4 |
| gg.Wolverine 2.0 | 6.0 | 8.7% | 5 |
| ers.nano.hawk.HawkLA 3.0m | 7.0 | 6.8% | 1 |
| DBall.NUKE 0.1 | 8.4 | 5.5% | 0 |
| spinnercat.Omen 1.0 | 8.6 | 5.7% | 0 |
| sample.Fire 1.0 | 10.0 | 2.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.7 | 92.1 | 26 / 35 | 6013 |
| 2 | 1 | 71.7 | 92.7 | 27 / 35 | 5841 |
| 3 | 1 | 71.1 | 92.4 | 25 / 35 | 5361 |
| 4 | 1 | 70.4 | 88.3 | 19 / 35 | 5741 |
| 5 | 1 | 72.6 | 93.7 | 28 / 35 | 6235 |
| 6 | 1 | 71.6 | 92.7 | 27 / 35 | 5733 |
| 7 | 1 | 70.8 | 89.5 | 24 / 35 | 5735 |
| 8 | 1 | 71.1 | 89.2 | 24 / 35 | 5945 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| jekl.StoneGhost 0.7 | 91 | 96% |
| origin.SleepSiphon 1.7b | 59 | 93% |
| pe.minimelee.SandboxMiniMelee 1.1 | 31 | 94% |
| gg.Wolverine 2.0 | 17 | 88% |
| mld.Wisdom 1.0 | 9 | 100% |
| ers.nano.hawk.HawkLA 3.0m | 3 | 100% |
| DBall.NUKE 0.1 | 2 | 100% |

Hadur died in 80 of 280 rounds, at a mean tick of 799. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| origin.SleepSiphon 1.7b | 27 | 34% | 95 |
| jekl.StoneGhost 0.7 | 27 | 34% | 89 |
| mld.Wisdom 1.0 | 9 | 11% | 22 |
| pe.minimelee.SandboxMiniMelee 1.1 | 8 | 10% | 37 |
| gg.Wolverine 2.0 | 5 | 6% | 18 |
| ers.nano.hawk.HawkLA 3.0m | 3 | 4% | 7 |
| DBall.NUKE 0.1 | 1 | 1% | 9 |
| spinnercat.Omen 1.0 | 0 | 0% | 3 |

Posture (Hadur's M records, 268 rounds): 203285 melee ticks, 57503 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 33 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (268 rounds): longest scan gap while four or more were alive 33 ticks (268 rounds over 8); rounds whose longest gap at any count was over 8: 268; robots dropped as dead without a death event: 0.

Targeting waves (268 rounds): 60043 sent, 53576 reached their opponent, 10938 virtual hits (20.4% of those reached).

## Melee bench: F07

hadur117.Hadur 3.26bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 185 over 8 battles (23.1 per battle, most in one battle 26). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.6 | 94.4 | 196 / 280 | 1.51 | 21.9% | 56017 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26bb | 1.0 | 21.9% | 196 |
| rsalesc.melee.Monk 0.3.6c | 2.1 | 16.7% | 36 |
| rtk.Tachikoma 1.0 | 2.9 | 15.8% | 32 |
| oog.melee.CapuletDroid 1.1 | 4.1 | 11.1% | 8 |
| franzor.Lizt 1.3.1 | 4.9 | 10.6% | 10 |
| lrem.micro.MoggFanatic 0.2 | 6.4 | 8.0% | 0 |
| exauge.GateKeeper 1.1.121g | 6.6 | 7.4% | 0 |
| skm.PateranBotlock2 1.0 | 8.0 | 4.3% | 0 |
| sample.Target 1.0 | 9.5 | 2.2% | 0 |
| drd.Dreadknoght 0.9 | 9.5 | 2.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.2 | 94.3 | 25 / 35 | 7467 |
| 2 | 1 | 73.3 | 93.0 | 22 / 35 | 7261 |
| 3 | 1 | 73.5 | 95.6 | 25 / 35 | 6821 |
| 4 | 1 | 73.9 | 94.6 | 26 / 35 | 6875 |
| 5 | 1 | 73.6 | 94.3 | 24 / 35 | 7062 |
| 6 | 1 | 73.4 | 94.0 | 25 / 35 | 6859 |
| 7 | 1 | 73.6 | 95.2 | 25 / 35 | 6698 |
| 8 | 1 | 73.4 | 94.0 | 24 / 35 | 6974 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rtk.Tachikoma 1.0 | 111 | 80% |
| rsalesc.melee.Monk 0.3.6c | 66 | 73% |
| oog.melee.CapuletDroid 1.1 | 36 | 92% |
| franzor.Lizt 1.3.1 | 29 | 83% |
| exauge.GateKeeper 1.1.121g | 2 | 100% |

Hadur died in 86 of 280 rounds, at a mean tick of 1449. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rtk.Tachikoma 1.0 | 33 | 38% | 113 |
| rsalesc.melee.Monk 0.3.6c | 33 | 38% | 109 |
| oog.melee.CapuletDroid 1.1 | 8 | 9% | 46 |
| franzor.Lizt 1.3.1 | 7 | 8% | 2 |
| exauge.GateKeeper 1.1.121g | 4 | 5% | 7 |
| lrem.micro.MoggFanatic 0.2 | 0 | 0% | 2 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 265 rounds): 237421 melee ticks, 188095 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 32 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 32 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 1.

Targeting waves (265 rounds): 69926 sent, 63439 reached their opponent, 11984 virtual hits (18.9% of those reached).

## Melee bench: F08

hadur117.Hadur 3.26bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 305 over 8 battles (38.1 per battle, most in one battle 42). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.0 | 91.7 | 194 / 280 | 1.74 | 20.0% | 41196 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26bb | 1.0 | 20.0% | 194 |
| tm.Yuugao 1.0 | 2.1 | 13.7% | 36 |
| shrub.Vapour v159 | 3.0 | 12.0% | 20 |
| Krabb.sliNk.Garm 0.9u | 3.9 | 10.8% | 15 |
| com.spp.robocode.MostlyHarmless 010 | 5.5 | 10.0% | 8 |
| m3thos.Eva00 1.1 | 6.3 | 8.6% | 0 |
| jwst.DAD.DarkAndDarker 1.1 | 6.3 | 8.4% | 4 |
| qualidafial.MajorDick 1.0.1 | 8.1 | 6.4% | 1 |
| zyx.nano.BacillusComma 1.0 | 9.4 | 5.1% | 0 |
| SHAM.WOW 1.4 | 9.5 | 5.0% | 2 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.8 | 88.6 | 19 / 35 | 5177 |
| 2 | 1 | 69.4 | 90.5 | 23 / 35 | 5037 |
| 3 | 1 | 71.0 | 94.3 | 24 / 35 | 5405 |
| 4 | 1 | 70.8 | 94.0 | 30 / 35 | 5137 |
| 5 | 1 | 69.2 | 90.2 | 22 / 35 | 5009 |
| 6 | 1 | 69.5 | 90.2 | 24 / 35 | 5105 |
| 7 | 1 | 71.2 | 94.9 | 27 / 35 | 5332 |
| 8 | 1 | 70.0 | 91.4 | 25 / 35 | 4994 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| tm.Yuugao 1.0 | 93 | 82% |
| shrub.Vapour v159 | 43 | 79% |
| Krabb.sliNk.Garm 0.9u | 39 | 74% |
| com.spp.robocode.MostlyHarmless 010 | 26 | 88% |
| jwst.DAD.DarkAndDarker 1.1 | 16 | 88% |
| m3thos.Eva00 1.1 | 11 | 100% |
| qualidafial.MajorDick 1.0.1 | 3 | 100% |
| SHAM.WOW 1.4 | 3 | 100% |
| zyx.nano.BacillusComma 1.0 | 1 | 100% |

Hadur died in 87 of 280 rounds, at a mean tick of 855. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| tm.Yuugao 1.0 | 26 | 30% | 92 |
| Krabb.sliNk.Garm 0.9u | 20 | 23% | 47 |
| shrub.Vapour v159 | 18 | 21% | 56 |
| com.spp.robocode.MostlyHarmless 010 | 14 | 16% | 35 |
| jwst.DAD.DarkAndDarker 1.1 | 7 | 8% | 24 |
| m3thos.Eva00 1.1 | 1 | 1% | 10 |
| SHAM.WOW 1.4 | 1 | 1% | 5 |
| zyx.nano.BacillusComma 1.0 | 0 | 0% | 5 |
| qualidafial.MajorDick 1.0.1 | 0 | 0% | 2 |

Posture (Hadur's M records, 265 rounds): 190153 melee ticks, 60882 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 56 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 56 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 1.

Targeting waves (265 rounds): 61498 sent, 54757 reached their opponent, 9296 virtual hits (17.0% of those reached).

## Melee bench: F09

hadur117.Hadur 3.26bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 231 over 8 battles (28.9 per battle, most in one battle 36). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 65.1 | 78.4 | 101 / 280 | 2.94 | 16.3% | 31844 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| positive.Portia 1.26e | 1.3 | 17.0% | 112 |
| hadur117.Hadur 3.26bb | 1.8 | 16.3% | 101 |
| kc.micro.Figment 1.0 | 3.0 | 13.9% | 30 |
| yagami.Tidus 0.11 | 4.8 | 10.2% | 3 |
| mc2.enemy.Original 0.9 | 5.1 | 9.8% | 18 |
| pedersen.Grishnakh 1.0 | 5.3 | 10.0% | 9 |
| dft.Calliope 5.6 | 6.9 | 8.2% | 8 |
| step.nanoPri 1.0 | 8.4 | 5.3% | 0 |
| rdm.Dueler 0.4x | 9.3 | 4.7% | 0 |
| robar.nano.Assertive_Melee 0.2 | 9.4 | 4.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 63.5 | 75.2 | 11 / 35 | 3547 |
| 2 | 1 | 66.8 | 83.2 | 17 / 35 | 4081 |
| 3 | 2 | 65.0 | 76.8 | 12 / 35 | 4201 |
| 4 | 2 | 62.9 | 75.2 | 7 / 35 | 3539 |
| 5 | 2 | 66.6 | 81.3 | 14 / 35 | 4271 |
| 6 | 2 | 63.0 | 72.1 | 12 / 35 | 3548 |
| 7 | 2 | 65.7 | 78.7 | 14 / 35 | 4102 |
| 8 | 1 | 67.4 | 84.8 | 14 / 35 | 4555 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| positive.Portia 1.26e | 83 | 47% |
| kc.micro.Figment 1.0 | 38 | 92% |
| pedersen.Grishnakh 1.0 | 11 | 82% |
| yagami.Tidus 0.11 | 9 | 78% |
| mc2.enemy.Original 0.9 | 8 | 100% |
| dft.Calliope 5.6 | 6 | 50% |

Hadur died in 180 of 280 rounds, at a mean tick of 823. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| positive.Portia 1.26e | 71 | 39% | 111 |
| yagami.Tidus 0.11 | 26 | 14% | 36 |
| kc.micro.Figment 1.0 | 23 | 13% | 51 |
| mc2.enemy.Original 0.9 | 20 | 11% | 32 |
| pedersen.Grishnakh 1.0 | 15 | 8% | 23 |
| dft.Calliope 5.6 | 11 | 6% | 13 |
| robar.nano.Assertive_Melee 0.2 | 10 | 6% | 10 |
| rdm.Dueler 0.4x | 2 | 1% | 2 |
| step.nanoPri 1.0 | 1 | 1% | 2 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 265 rounds): 194411 melee ticks, 66961 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 39 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 39 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 62002 sent, 55739 reached their opponent, 7834 virtual hits (14.1% of those reached).

## Melee bench: F10

hadur117.Hadur 3.26bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 335 over 8 battles (41.9 per battle, most in one battle 51). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.8 | 95.3 | 228 / 280 | 1.43 | 21.2% | 47837 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26bb | 1.0 | 21.2% | 228 |
| DTF.Kludgy 1.2b | 2.3 | 14.4% | 28 |
| ne.Chimera 1.2 | 3.3 | 12.7% | 9 |
| ejb.Polaris 1.0.1 | 3.6 | 12.1% | 9 |
| vStar.RAFzilla 2.15 | 5.1 | 10.4% | 3 |
| tvv.micro.Antares 1.1.1 | 5.8 | 9.6% | 2 |
| kurios.DOSexe .9b | 7.9 | 5.4% | 0 |
| sam.Samspin 1.0 | 8.3 | 5.3% | 1 |
| Grystrion.RandomTrackerNOREV 1.0 | 8.5 | 5.0% | 0 |
| donjezza.Muncho 1.0 | 9.4 | 4.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.6 | 98.1 | 31 / 35 | 6224 |
| 2 | 1 | 72.3 | 97.5 | 31 / 35 | 6057 |
| 3 | 1 | 71.4 | 93.3 | 28 / 35 | 5895 |
| 4 | 1 | 71.9 | 94.6 | 28 / 35 | 5957 |
| 5 | 1 | 70.2 | 91.7 | 24 / 35 | 5730 |
| 6 | 1 | 73.0 | 98.7 | 32 / 35 | 6301 |
| 7 | 1 | 72.0 | 96.2 | 29 / 35 | 5833 |
| 8 | 1 | 71.1 | 92.1 | 25 / 35 | 5840 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| DTF.Kludgy 1.2b | 88 | 85% |
| ejb.Polaris 1.0.1 | 60 | 100% |
| ne.Chimera 1.2 | 41 | 93% |
| vStar.RAFzilla 2.15 | 28 | 96% |
| tvv.micro.Antares 1.1.1 | 16 | 100% |
| kurios.DOSexe .9b | 7 | 100% |
| sam.Samspin 1.0 | 3 | 67% |
| donjezza.Muncho 1.0 | 3 | 100% |

Hadur died in 53 of 280 rounds, at a mean tick of 875. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| DTF.Kludgy 1.2b | 26 | 49% | 101 |
| ne.Chimera 1.2 | 12 | 23% | 54 |
| vStar.RAFzilla 2.15 | 5 | 9% | 33 |
| ejb.Polaris 1.0.1 | 4 | 8% | 52 |
| tvv.micro.Antares 1.1.1 | 4 | 8% | 14 |
| kurios.DOSexe .9b | 1 | 2% | 15 |
| sam.Samspin 1.0 | 1 | 2% | 6 |
| Grystrion.RandomTrackerNOREV 1.0 | 0 | 0% | 2 |
| donjezza.Muncho 1.0 | 0 | 0% | 2 |

Posture (Hadur's M records, 266 rounds): 189143 melee ticks, 84588 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 146 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 146 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 60290 sent, 53781 reached their opponent, 9487 virtual hits (17.6% of those reached).

## Melee bench: F11

hadur117.Hadur 3.26bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 309 over 8 battles (38.6 per battle, most in one battle 47). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.1 | 85.0 | 138 / 280 | 2.35 | 17.8% | 34688 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26bb | 1.0 | 17.8% | 138 |
| rz.Aleph 0.34 | 2.0 | 15.8% | 66 |
| cx.mini.Nimrod 0.55 | 3.1 | 12.8% | 30 |
| djc.DynaBot 0.1.1 | 3.9 | 10.9% | 16 |
| rdt199.Warlord 0.73 | 5.4 | 9.0% | 15 |
| br2.MobyDickBot 1.6 | 5.8 | 8.8% | 9 |
| uji.YellohFellah 1.0 | 7.3 | 7.8% | 4 |
| KiraNL.Chupacabra 0.4 | 7.6 | 7.1% | 2 |
| jeremyreeder.Vincent 2011.12.09 | 9.3 | 5.2% | 0 |
| stelo.MirrorNano 1.3 | 9.8 | 4.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 67.8 | 87.0 | 20 / 35 | 4345 |
| 2 | 1 | 66.4 | 82.5 | 14 / 35 | 4262 |
| 3 | 1 | 68.0 | 87.3 | 20 / 35 | 4423 |
| 4 | 1 | 67.6 | 86.7 | 17 / 35 | 4193 |
| 5 | 1 | 65.9 | 82.5 | 15 / 35 | 4078 |
| 6 | 1 | 66.3 | 82.2 | 15 / 35 | 4368 |
| 7 | 1 | 67.2 | 83.8 | 19 / 35 | 4662 |
| 8 | 1 | 67.4 | 87.6 | 18 / 35 | 4357 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rz.Aleph 0.34 | 82 | 73% |
| cx.mini.Nimrod 0.55 | 23 | 70% |
| rdt199.Warlord 0.73 | 23 | 78% |
| djc.DynaBot 0.1.1 | 20 | 85% |
| uji.YellohFellah 1.0 | 16 | 81% |
| br2.MobyDickBot 1.6 | 13 | 77% |
| stelo.MirrorNano 1.3 | 2 | 100% |
| KiraNL.Chupacabra 0.4 | 2 | 50% |
| jeremyreeder.Vincent 2011.12.09 | 1 | 100% |

Hadur died in 142 of 280 rounds, at a mean tick of 858. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rz.Aleph 0.34 | 59 | 42% | 127 |
| cx.mini.Nimrod 0.55 | 29 | 20% | 43 |
| djc.DynaBot 0.1.1 | 16 | 11% | 32 |
| rdt199.Warlord 0.73 | 11 | 8% | 27 |
| br2.MobyDickBot 1.6 | 8 | 6% | 17 |
| uji.YellohFellah 1.0 | 7 | 5% | 17 |
| jeremyreeder.Vincent 2011.12.09 | 5 | 4% | 6 |
| KiraNL.Chupacabra 0.4 | 4 | 3% | 6 |
| stelo.MirrorNano 1.3 | 3 | 2% | 5 |

Posture (Hadur's M records, 269 rounds): 208352 melee ticks, 65928 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 89 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (269 rounds): longest scan gap while four or more were alive 89 ticks (269 rounds over 8); rounds whose longest gap at any count was over 8: 269; robots dropped as dead without a death event: 0.

Targeting waves (269 rounds): 65893 sent, 59109 reached their opponent, 7752 virtual hits (13.1% of those reached).

## Melee bench: F12

hadur117.Hadur 3.26bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 245 over 8 battles (30.6 per battle, most in one battle 34). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.0 | 86.6 | 171 / 280 | 2.21 | 18.5% | 34441 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26bb | 1.0 | 18.5% | 171 |
| bts.wiki.RipCurl 0.9b | 2.3 | 13.7% | 35 |
| nat.PallasHawk 1.0 | 2.9 | 13.3% | 34 |
| darkcanuck.Leon 1.01 | 4.0 | 12.1% | 20 |
| brainfade.melee.Genghis 0.36 | 4.9 | 9.8% | 11 |
| jrm.Test0 1.0 | 6.3 | 8.0% | 0 |
| cs.sheldor.Talon 1.1 | 6.9 | 7.3% | 2 |
| jp.Perpy 16.0 | 8.3 | 6.3% | 1 |
| stuff.Vlad 0.1 | 9.1 | 5.6% | 1 |
| jaybot.bots.Oddball 4.0 | 9.5 | 5.4% | 5 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.3 | 86.3 | 21 / 35 | 4505 |
| 2 | 1 | 68.7 | 87.3 | 20 / 35 | 4700 |
| 3 | 1 | 69.4 | 93.0 | 24 / 35 | 4222 |
| 4 | 1 | 69.1 | 89.8 | 23 / 35 | 4570 |
| 5 | 1 | 66.5 | 81.3 | 21 / 35 | 4289 |
| 6 | 1 | 67.8 | 83.5 | 22 / 35 | 4287 |
| 7 | 1 | 66.0 | 82.5 | 19 / 35 | 3767 |
| 8 | 1 | 68.2 | 88.9 | 21 / 35 | 4101 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| nat.PallasHawk 1.0 | 62 | 84% |
| darkcanuck.Leon 1.01 | 57 | 95% |
| bts.wiki.RipCurl 0.9b | 57 | 84% |
| brainfade.melee.Genghis 0.36 | 14 | 71% |
| jrm.Test0 1.0 | 3 | 100% |
| stuff.Vlad 0.1 | 2 | 100% |
| cs.sheldor.Talon 1.1 | 2 | 100% |

Hadur died in 109 of 280 rounds, at a mean tick of 624. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| bts.wiki.RipCurl 0.9b | 36 | 33% | 71 |
| nat.PallasHawk 1.0 | 24 | 22% | 70 |
| brainfade.melee.Genghis 0.36 | 14 | 13% | 23 |
| darkcanuck.Leon 1.01 | 13 | 12% | 81 |
| jrm.Test0 1.0 | 13 | 12% | 16 |
| jaybot.bots.Oddball 4.0 | 3 | 3% | 6 |
| cs.sheldor.Talon 1.1 | 3 | 3% | 5 |
| jp.Perpy 16.0 | 2 | 2% | 3 |
| stuff.Vlad 0.1 | 1 | 1% | 4 |

Posture (Hadur's M records, 267 rounds): 168753 melee ticks, 52920 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 56 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 56 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 57550 sent, 50669 reached their opponent, 8227 virtual hits (16.2% of those reached).

## Melee bench: F13

hadur117.Hadur 3.26bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 228 over 8 battles (28.5 per battle, most in one battle 32). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 65.9 | 80.9 | 119 / 280 | 2.72 | 16.4% | 34611 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| ags.Glacier 0.2.11 | 1.6 | 16.4% | 51 |
| hadur117.Hadur 3.26bb | 2.1 | 16.4% | 119 |
| mn.Combat 3.25.0 | 2.3 | 15.9% | 77 |
| shinh.Entangled 0.3 | 4.3 | 12.2% | 23 |
| gh.micro.Gruweltje 0.7 | 4.8 | 11.4% | 8 |
| apc.Colossus2 0.17 | 6.1 | 8.1% | 2 |
| stelo.Wang 1.0 | 6.9 | 6.9% | 0 |
| maribo.FollowFire 1 | 8.3 | 5.1% | 0 |
| ayk.WallHugger 1.0 | 8.8 | 4.5% | 0 |
| sample.Tracker 1.0 | 10.0 | 3.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 3 | 64.3 | 76.8 | 12 / 35 | 4104 |
| 2 | 2 | 66.5 | 80.6 | 18 / 35 | 4537 |
| 3 | 3 | 65.6 | 77.8 | 13 / 35 | 4559 |
| 4 | 1 | 66.5 | 82.9 | 17 / 35 | 4497 |
| 5 | 3 | 64.9 | 79.7 | 13 / 35 | 3883 |
| 6 | 2 | 64.6 | 78.1 | 13 / 35 | 4075 |
| 7 | 2 | 66.8 | 83.5 | 15 / 35 | 4394 |
| 8 | 1 | 68.1 | 87.9 | 18 / 35 | 4562 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| mn.Combat 3.25.0 | 62 | 73% |
| ags.Glacier 0.2.11 | 58 | 78% |
| shinh.Entangled 0.3 | 27 | 67% |
| gh.micro.Gruweltje 0.7 | 7 | 100% |
| stelo.Wang 1.0 | 4 | 100% |

Hadur died in 161 of 280 rounds, at a mean tick of 771. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| ags.Glacier 0.2.11 | 53 | 33% | 86 |
| mn.Combat 3.25.0 | 45 | 28% | 92 |
| shinh.Entangled 0.3 | 23 | 14% | 44 |
| gh.micro.Gruweltje 0.7 | 15 | 9% | 25 |
| apc.Colossus2 0.17 | 10 | 6% | 11 |
| maribo.FollowFire 1 | 9 | 6% | 10 |
| stelo.Wang 1.0 | 5 | 3% | 11 |
| ayk.WallHugger 1.0 | 1 | 1% | 1 |

Posture (Hadur's M records, 270 rounds): 184410 melee ticks, 80166 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 72 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (270 rounds): longest scan gap while four or more were alive 72 ticks (270 rounds over 8); rounds whose longest gap at any count was over 8: 270; robots dropped as dead without a death event: 0.

Targeting waves (270 rounds): 53860 sent, 46811 reached their opponent, 7075 virtual hits (15.1% of those reached).

## Melee bench: F14

hadur117.Hadur 3.26bb against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 258 over 8 battles (32.3 per battle, most in one battle 40). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.2 | 97.1 | 248 / 280 | 1.24 | 24.5% | 50681 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26bb | 1.0 | 24.5% | 248 |
| simonton.micro.Sprout 1.1.3 | 2.0 | 16.5% | 21 |
| sanyi.mikrobi.Roberto 1.0 | 4.1 | 10.9% | 3 |
| Lo_Ian.Gandalf_V4 4.0 | 4.3 | 10.8% | 0 |
| co.edu.usb.rc.LidisTron 1.0 | 5.4 | 9.8% | 0 |
| sheldor.micro.PointInLineRRAL 1.0 | 5.6 | 9.5% | 7 |
| dmh.robocode.robot.RedDwarf 0.4 | 5.8 | 9.3% | 1 |
| pa.Improved 1.0 | 7.9 | 6.8% | 0 |
| sample.TrackFire 1.0 | 9.0 | 2.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.0 | 97.5 | 33 / 35 | 6203 |
| 2 | 1 | 74.3 | 99.6 | 34 / 35 | 6640 |
| 3 | 1 | 72.8 | 95.7 | 30 / 35 | 6433 |
| 4 | 1 | 72.8 | 95.4 | 29 / 35 | 6303 |
| 5 | 1 | 74.0 | 98.9 | 32 / 35 | 6568 |
| 6 | 1 | 72.9 | 96.4 | 30 / 35 | 6361 |
| 7 | 1 | 72.5 | 96.1 | 29 / 35 | 5849 |
| 8 | 1 | 73.2 | 96.8 | 31 / 35 | 6324 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| simonton.micro.Sprout 1.1.3 | 158 | 94% |
| sanyi.mikrobi.Roberto 1.0 | 37 | 95% |
| sheldor.micro.PointInLineRRAL 1.0 | 31 | 87% |
| co.edu.usb.rc.LidisTron 1.0 | 13 | 100% |
| Lo_Ian.Gandalf_V4 4.0 | 12 | 100% |
| pa.Improved 1.0 | 7 | 100% |
| dmh.robocode.robot.RedDwarf 0.4 | 7 | 86% |

Hadur died in 32 of 280 rounds, at a mean tick of 861. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| simonton.micro.Sprout 1.1.3 | 16 | 50% | 143 |
| sheldor.micro.PointInLineRRAL 1.0 | 6 | 19% | 43 |
| sanyi.mikrobi.Roberto 1.0 | 5 | 16% | 48 |
| co.edu.usb.rc.LidisTron 1.0 | 2 | 6% | 11 |
| Lo_Ian.Gandalf_V4 4.0 | 1 | 3% | 13 |
| dmh.robocode.robot.RedDwarf 0.4 | 1 | 3% | 12 |
| pa.Improved 1.0 | 1 | 3% | 7 |

Posture (Hadur's M records, 266 rounds): 167412 melee ticks, 77891 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 80 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 80 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 48281 sent, 42654 reached their opponent, 10518 virtual hits (24.7% of those reached).

## Melee bench: F15

hadur117.Hadur 3.26bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 285 over 8 battles (35.6 per battle, most in one battle 41). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.1 | 89.3 | 184 / 280 | 1.96 | 19.9% | 44081 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26bb | 1.0 | 19.9% | 184 |
| kawigi.micro.Shiz 1.1 | 2.0 | 14.0% | 21 |
| emp.Yngwie 1.11 | 3.5 | 12.3% | 45 |
| mld.DustBunny 3.8 | 3.6 | 12.4% | 8 |
| cb.nano.Insomnia 1.0 | 5.1 | 10.3% | 10 |
| kawigi.robot.Girl 1.2 | 5.9 | 9.2% | 11 |
| Grystrion.TrackerWO 1.0 | 7.4 | 6.7% | 0 |
| lambdaxy.TBot 0.1 | 7.6 | 6.7% | 0 |
| divineomega.TrialBot 0.003 | 9.0 | 4.4% | 1 |
| com.cgarias.rc.AdvancedTrackerII 1.0 | 9.9 | 4.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.3 | 86.0 | 19 / 35 | 5407 |
| 2 | 1 | 69.5 | 84.4 | 23 / 35 | 5658 |
| 3 | 1 | 70.8 | 92.1 | 24 / 35 | 5753 |
| 4 | 1 | 70.8 | 91.4 | 24 / 35 | 5684 |
| 5 | 1 | 69.2 | 87.6 | 20 / 35 | 5331 |
| 6 | 1 | 70.6 | 90.2 | 25 / 35 | 5449 |
| 7 | 1 | 70.8 | 91.4 | 27 / 35 | 5503 |
| 8 | 1 | 70.3 | 91.4 | 22 / 35 | 5296 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kawigi.micro.Shiz 1.1 | 66 | 88% |
| emp.Yngwie 1.11 | 60 | 80% |
| mld.DustBunny 3.8 | 36 | 94% |
| kawigi.robot.Girl 1.2 | 23 | 96% |
| cb.nano.Insomnia 1.0 | 21 | 76% |
| divineomega.TrialBot 0.003 | 4 | 100% |
| Grystrion.TrackerWO 1.0 | 2 | 100% |

Hadur died in 96 of 280 rounds, at a mean tick of 930. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| emp.Yngwie 1.11 | 37 | 39% | 112 |
| kawigi.micro.Shiz 1.1 | 20 | 21% | 54 |
| cb.nano.Insomnia 1.0 | 13 | 14% | 17 |
| kawigi.robot.Girl 1.2 | 10 | 10% | 18 |
| mld.DustBunny 3.8 | 8 | 8% | 52 |
| Grystrion.TrackerWO 1.0 | 4 | 4% | 9 |
| lambdaxy.TBot 0.1 | 3 | 3% | 5 |
| divineomega.TrialBot 0.003 | 1 | 1% | 11 |
| com.cgarias.rc.AdvancedTrackerII 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 266 rounds): 218961 melee ticks, 64269 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 56 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 56 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 69307 sent, 62920 reached their opponent, 9965 virtual hits (15.8% of those reached).

## Melee bench: F16

hadur117.Hadur 3.26bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 246 over 8 battles (30.8 per battle, most in one battle 39). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.2 | 90.8 | 187 / 280 | 1.83 | 20.6% | 47456 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26bb | 1.0 | 20.6% | 187 |
| gh.Griezel 0.5.2 | 2.0 | 15.6% | 49 |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 3.0 | 14.3% | 11 |
| techdude.forest.FlamingForest 1.1 | 4.0 | 10.8% | 26 |
| bvh.fnr.Fenrir 0.36l | 5.3 | 9.1% | 1 |
| tvv.nano.Polaris 1.2 | 5.9 | 8.3% | 4 |
| stelo.IntrinsicVolatility 1.4 | 6.9 | 7.0% | 0 |
| asd.Cthulhu 1.3 | 8.8 | 5.0% | 0 |
| repositorio.NanoStep 1.0 | 9.1 | 4.8% | 1 |
| divineomega.DivineBot 1.9.4.5 | 9.1 | 4.6% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.2 | 94.9 | 26 / 35 | 6029 |
| 2 | 1 | 71.6 | 92.4 | 24 / 35 | 5975 |
| 3 | 1 | 70.1 | 86.7 | 21 / 35 | 5716 |
| 4 | 1 | 71.3 | 91.1 | 23 / 35 | 6129 |
| 5 | 1 | 70.9 | 89.8 | 22 / 35 | 5816 |
| 6 | 1 | 70.7 | 89.2 | 23 / 35 | 5645 |
| 7 | 1 | 71.3 | 90.8 | 26 / 35 | 6085 |
| 8 | 1 | 71.2 | 91.1 | 22 / 35 | 6061 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| gh.Griezel 0.5.2 | 104 | 77% |
| techdude.forest.FlamingForest 1.1 | 47 | 91% |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 34 | 94% |
| bvh.fnr.Fenrir 0.36l | 13 | 92% |
| tvv.nano.Polaris 1.2 | 9 | 100% |
| stelo.IntrinsicVolatility 1.4 | 8 | 100% |
| divineomega.DivineBot 1.9.4.5 | 2 | 100% |
| asd.Cthulhu 1.3 | 1 | 100% |

Hadur died in 93 of 280 rounds, at a mean tick of 923. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| gh.Griezel 0.5.2 | 37 | 40% | 122 |
| bvh.fnr.Fenrir 0.36l | 19 | 20% | 31 |
| techdude.forest.FlamingForest 1.1 | 12 | 13% | 48 |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 11 | 12% | 37 |
| stelo.IntrinsicVolatility 1.4 | 4 | 4% | 17 |
| tvv.nano.Polaris 1.2 | 3 | 3% | 10 |
| asd.Cthulhu 1.3 | 3 | 3% | 4 |
| divineomega.DivineBot 1.9.4.5 | 2 | 2% | 8 |
| repositorio.NanoStep 1.0 | 2 | 2% | 2 |

Posture (Hadur's M records, 265 rounds): 222068 melee ticks, 91056 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 48 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 48 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 70965 sent, 64613 reached their opponent, 10412 virtual hits (16.1% of those reached).

## Melee bench: F17

hadur117.Hadur 3.26bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 256 over 8 battles (32.0 per battle, most in one battle 39). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.0 | 89.8 | 184 / 280 | 1.92 | 20.5% | 48957 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26bb | 1.0 | 20.5% | 184 |
| oog.melee.Mercutio 1.0 | 2.6 | 13.3% | 29 |
| et.Predator 1.8 | 2.8 | 13.0% | 21 |
| cx.BlestPain 1.41 | 3.6 | 11.9% | 30 |
| ahf.NanoAndrew .4 | 5.5 | 10.0% | 10 |
| maribo.melee.BMV 0.1 | 5.9 | 9.4% | 4 |
| nic.Nicator 2.4 | 6.6 | 8.5% | 3 |
| edu.otg.spr.TheTeacher 1.2 | 8.1 | 5.9% | 0 |
| tex.Longbot 0.4 | 8.9 | 5.3% | 0 |
| goblin.Bender 2.4 | 10.0 | 2.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.7 | 91.4 | 26 / 35 | 6100 |
| 2 | 1 | 70.5 | 87.6 | 20 / 35 | 6097 |
| 3 | 1 | 71.1 | 90.5 | 25 / 35 | 6084 |
| 4 | 1 | 71.2 | 88.9 | 20 / 35 | 6401 |
| 5 | 1 | 71.8 | 92.7 | 24 / 35 | 6282 |
| 6 | 1 | 70.6 | 91.7 | 23 / 35 | 5651 |
| 7 | 1 | 69.1 | 83.2 | 19 / 35 | 5957 |
| 8 | 1 | 72.0 | 92.4 | 27 / 35 | 6385 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| oog.melee.Mercutio 1.0 | 81 | 85% |
| et.Predator 1.8 | 56 | 84% |
| cx.BlestPain 1.41 | 50 | 86% |
| ahf.NanoAndrew .4 | 17 | 82% |
| maribo.melee.BMV 0.1 | 5 | 80% |
| nic.Nicator 2.4 | 5 | 100% |
| edu.otg.spr.TheTeacher 1.2 | 2 | 100% |

Hadur died in 97 of 280 rounds, at a mean tick of 891. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| oog.melee.Mercutio 1.0 | 24 | 25% | 78 |
| et.Predator 1.8 | 24 | 25% | 70 |
| cx.BlestPain 1.41 | 22 | 23% | 71 |
| ahf.NanoAndrew .4 | 12 | 12% | 27 |
| maribo.melee.BMV 0.1 | 11 | 11% | 18 |
| nic.Nicator 2.4 | 2 | 2% | 8 |
| tex.Longbot 0.4 | 1 | 1% | 2 |
| goblin.Bender 2.4 | 1 | 1% | 1 |
| edu.otg.spr.TheTeacher 1.2 | 0 | 0% | 5 |

Posture (Hadur's M records, 267 rounds): 209551 melee ticks, 122375 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 74 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 74 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 68822 sent, 62373 reached their opponent, 12525 virtual hits (20.1% of those reached).

## Melee bench: F18

hadur117.Hadur 3.26bb against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 345 over 8 battles (43.1 per battle, most in one battle 53). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.1 | 93.4 | 218 / 280 | 1.53 | 23.1% | 41275 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26bb | 1.0 | 23.1% | 218 |
| agd.Mooserwirt2 2.7 | 2.1 | 14.3% | 32 |
| uji.DBH 1.1 | 3.0 | 12.5% | 11 |
| sigterm.Sigterm 1.0 | 4.5 | 10.7% | 9 |
| spinnercat.Robovirus 2.718 | 5.1 | 9.6% | 3 |
| kawigi.mini.Fhqwhgads 1.1 | 6.1 | 9.1% | 3 |
| ratosh.Nobo 0.21 | 6.3 | 8.8% | 3 |
| stelo.WangRobot 1.0 | 8.4 | 6.0% | 1 |
| WarfaJibril.Jibril_Warfa_Andromeda 1.11 | 8.5 | 6.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.8 | 96.4 | 28 / 35 | 5161 |
| 2 | 1 | 70.2 | 91.4 | 26 / 35 | 4961 |
| 3 | 1 | 70.8 | 91.8 | 27 / 35 | 5129 |
| 4 | 1 | 71.3 | 95.4 | 27 / 35 | 4969 |
| 5 | 1 | 71.5 | 93.9 | 28 / 35 | 5277 |
| 6 | 1 | 71.2 | 93.9 | 27 / 35 | 5251 |
| 7 | 1 | 71.2 | 92.5 | 28 / 35 | 5210 |
| 8 | 1 | 71.0 | 92.1 | 27 / 35 | 5317 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| agd.Mooserwirt2 2.7 | 67 | 91% |
| uji.DBH 1.1 | 56 | 86% |
| sigterm.Sigterm 1.0 | 54 | 96% |
| stelo.WangRobot 1.0 | 20 | 95% |
| kawigi.mini.Fhqwhgads 1.1 | 15 | 100% |
| ratosh.Nobo 0.21 | 13 | 85% |
| spinnercat.Robovirus 2.718 | 12 | 83% |
| WarfaJibril.Jibril_Warfa_Andromeda 1.11 | 2 | 100% |

Hadur died in 63 of 280 rounds, at a mean tick of 795. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| agd.Mooserwirt2 2.7 | 18 | 29% | 69 |
| uji.DBH 1.1 | 15 | 24% | 50 |
| ratosh.Nobo 0.21 | 8 | 13% | 24 |
| sigterm.Sigterm 1.0 | 6 | 10% | 45 |
| kawigi.mini.Fhqwhgads 1.1 | 6 | 10% | 31 |
| spinnercat.Robovirus 2.718 | 6 | 10% | 26 |
| WarfaJibril.Jibril_Warfa_Andromeda 1.11 | 3 | 5% | 15 |
| stelo.WangRobot 1.0 | 1 | 2% | 16 |

Posture (Hadur's M records, 268 rounds): 172896 melee ticks, 76396 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 63 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (268 rounds): longest scan gap while four or more were alive 63 ticks (268 rounds over 8); rounds whose longest gap at any count was over 8: 268; robots dropped as dead without a death event: 0.

Targeting waves (268 rounds): 53223 sent, 47297 reached their opponent, 10134 virtual hits (21.4% of those reached).

## Melee bench: F19

hadur117.Hadur 3.26bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 286 over 8 battles (35.8 per battle, most in one battle 42). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.1 | 98.8 | 265 / 280 | 1.10 | 23.1% | 53108 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26bb | 1.0 | 23.1% | 265 |
| davidalves.net.DuelistMiniMelee 1.2 | 2.0 | 14.2% | 6 |
| mld.Infinity 2.2 | 3.6 | 11.8% | 4 |
| krillr.mini.JointStrike 2.0.0 | 3.6 | 11.8% | 2 |
| erdnis.Rover 0.3 | 4.8 | 10.6% | 0 |
| mbh.Mbh 0.1 | 6.4 | 7.7% | 0 |
| patson.PatsonTestBot 1.0 | 6.6 | 7.8% | 1 |
| pac.ABC 2.1 | 8.3 | 6.1% | 1 |
| pbg.R2D2 1.0 | 8.8 | 5.6% | 1 |
| pedersen.Moron 2.0 | 10.0 | 1.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.3 | 99.4 | 34 / 35 | 5914 |
| 2 | 1 | 74.1 | 99.0 | 33 / 35 | 6366 |
| 3 | 1 | 74.4 | 98.4 | 33 / 35 | 6867 |
| 4 | 1 | 74.2 | 97.5 | 31 / 35 | 7062 |
| 5 | 1 | 74.2 | 98.4 | 33 / 35 | 6874 |
| 6 | 1 | 74.8 | 99.7 | 34 / 35 | 7097 |
| 7 | 1 | 73.9 | 98.7 | 33 / 35 | 6470 |
| 8 | 1 | 74.2 | 99.7 | 34 / 35 | 6458 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| davidalves.net.DuelistMiniMelee 1.2 | 157 | 99% |
| krillr.mini.JointStrike 2.0.0 | 36 | 97% |
| mld.Infinity 2.2 | 27 | 100% |
| erdnis.Rover 0.3 | 23 | 100% |
| patson.PatsonTestBot 1.0 | 14 | 93% |
| pac.ABC 2.1 | 6 | 83% |
| pbg.R2D2 1.0 | 4 | 75% |
| mbh.Mbh 0.1 | 3 | 100% |

Hadur died in 15 of 280 rounds, at a mean tick of 734. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| davidalves.net.DuelistMiniMelee 1.2 | 6 | 40% | 72 |
| krillr.mini.JointStrike 2.0.0 | 2 | 13% | 51 |
| erdnis.Rover 0.3 | 2 | 13% | 36 |
| patson.PatsonTestBot 1.0 | 2 | 13% | 25 |
| mld.Infinity 2.2 | 1 | 7% | 42 |
| pbg.R2D2 1.0 | 1 | 7% | 12 |
| pac.ABC 2.1 | 1 | 7% | 9 |
| mbh.Mbh 0.1 | 0 | 0% | 17 |

Posture (Hadur's M records, 264 rounds): 162026 melee ticks, 55230 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 56 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 56 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 54116 sent, 47716 reached their opponent, 10563 virtual hits (22.1% of those reached).

## Melee bench: F20

hadur117.Hadur 3.26bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 195 over 8 battles (24.4 per battle, most in one battle 29). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.0 | 92.3 | 207 / 280 | 1.69 | 21.4% | 51138 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26bb | 1.0 | 21.4% | 207 |
| trm.Wrekt 1.1.6.f | 2.0 | 15.6% | 35 |
| catcat20.Rabbit 0.001 | 4.0 | 10.8% | 20 |
| fwb.Nine 1.0.1 | 4.0 | 11.1% | 13 |
| nz.jdc.nano.GridFu 1.0 | 4.3 | 10.5% | 2 |
| m3thos.mini.Eva01 0.5.5 | 6.1 | 8.4% | 0 |
| bayen.nut.Squirrel 1.615 | 7.3 | 6.7% | 1 |
| djdjdj.NanoSkunk10 1.0 | 8.0 | 5.8% | 1 |
| ntc.ControlledChaos 1.1.4 | 8.5 | 5.7% | 0 |
| sample.MyFirstJuniorRobot 1.0 | 9.9 | 3.9% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.1 | 93.7 | 27 / 35 | 6321 |
| 2 | 1 | 71.0 | 90.5 | 22 / 35 | 6265 |
| 3 | 1 | 72.6 | 93.0 | 29 / 35 | 6473 |
| 4 | 1 | 72.1 | 93.0 | 28 / 35 | 6202 |
| 5 | 1 | 72.6 | 93.3 | 26 / 35 | 6518 |
| 6 | 1 | 71.0 | 88.3 | 21 / 35 | 6534 |
| 7 | 1 | 72.7 | 94.9 | 29 / 35 | 6549 |
| 8 | 1 | 71.7 | 92.1 | 25 / 35 | 6276 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| trm.Wrekt 1.1.6.f | 126 | 88% |
| catcat20.Rabbit 0.001 | 45 | 76% |
| fwb.Nine 1.0.1 | 44 | 93% |
| nz.jdc.nano.GridFu 1.0 | 12 | 100% |
| bayen.nut.Squirrel 1.615 | 4 | 100% |
| m3thos.mini.Eva01 0.5.5 | 3 | 100% |
| djdjdj.NanoSkunk10 1.0 | 2 | 100% |

Hadur died in 73 of 280 rounds, at a mean tick of 950. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| trm.Wrekt 1.1.6.f | 25 | 34% | 118 |
| fwb.Nine 1.0.1 | 18 | 25% | 35 |
| catcat20.Rabbit 0.001 | 15 | 21% | 65 |
| nz.jdc.nano.GridFu 1.0 | 7 | 10% | 27 |
| m3thos.mini.Eva01 0.5.5 | 3 | 4% | 9 |
| bayen.nut.Squirrel 1.615 | 2 | 3% | 10 |
| sample.MyFirstJuniorRobot 1.0 | 2 | 3% | 2 |
| ntc.ControlledChaos 1.1.4 | 1 | 1% | 4 |
| djdjdj.NanoSkunk10 1.0 | 0 | 0% | 8 |

Posture (Hadur's M records, 266 rounds): 209360 melee ticks, 84543 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 34 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 34 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 65195 sent, 58737 reached their opponent, 12489 virtual hits (21.3% of those reached).

## Melee bench: F21

hadur117.Hadur 3.26bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 172 over 8 battles (21.5 per battle, most in one battle 30). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.8 | 95.7 | 222 / 280 | 1.39 | 22.0% | 50028 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26bb | 1.0 | 22.0% | 222 |
| eem.EvBot v4.6.16 | 2.1 | 15.9% | 36 |
| dummy.mini.Scimitar 1.01 | 2.9 | 14.2% | 16 |
| cf.RiO.RiOx 4.2.1 | 4.0 | 11.5% | 4 |
| eld.Hmm 1.0 | 5.6 | 7.7% | 3 |
| oa.weak.BotherBot 0.1 | 5.9 | 7.5% | 0 |
| fire219.CatBot 1.0 | 7.4 | 6.0% | 0 |
| el.JumpShoot 0.2 | 8.1 | 5.6% | 0 |
| PSW.Relentless 0.1 | 8.3 | 5.5% | 0 |
| arthord.MannyPacquiao Beta | 9.8 | 4.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.8 | 95.6 | 27 / 35 | 6231 |
| 2 | 1 | 73.0 | 97.1 | 28 / 35 | 6128 |
| 3 | 1 | 73.4 | 96.8 | 29 / 35 | 6682 |
| 4 | 1 | 74.0 | 97.5 | 30 / 35 | 6752 |
| 5 | 1 | 72.5 | 95.9 | 27 / 35 | 6041 |
| 6 | 1 | 72.8 | 96.8 | 29 / 35 | 5979 |
| 7 | 1 | 72.8 | 94.9 | 27 / 35 | 6316 |
| 8 | 1 | 71.4 | 90.8 | 25 / 35 | 5899 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.EvBot v4.6.16 | 177 | 90% |
| dummy.mini.Scimitar 1.01 | 43 | 86% |
| cf.RiO.RiOx 4.2.1 | 22 | 91% |
| eld.Hmm 1.0 | 5 | 100% |

Hadur died in 58 of 280 rounds, at a mean tick of 1164. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.EvBot v4.6.16 | 22 | 38% | 152 |
| dummy.mini.Scimitar 1.01 | 21 | 36% | 64 |
| cf.RiO.RiOx 4.2.1 | 9 | 16% | 31 |
| eld.Hmm 1.0 | 3 | 5% | 18 |
| oa.weak.BotherBot 0.1 | 2 | 3% | 7 |
| fire219.CatBot 1.0 | 1 | 2% | 4 |
| el.JumpShoot 0.2 | 0 | 0% | 1 |
| arthord.MannyPacquiao Beta | 0 | 0% | 1 |

Posture (Hadur's M records, 265 rounds): 233978 melee ticks, 134064 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 42 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 42 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 1.

Targeting waves (265 rounds): 66528 sent, 60039 reached their opponent, 9616 virtual hits (16.0% of those reached).

## Melee bench: F22

hadur117.Hadur 3.26bb against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 267 over 8 battles (33.4 per battle, most in one battle 37). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.0 | 88.8 | 141 / 280 | 1.89 | 20.5% | 35899 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26bb | 1.0 | 20.5% | 141 |
| pe.SandboxDT 2.71m | 2.3 | 16.9% | 65 |
| kvk.HebusLeTroll 0.35 | 2.9 | 15.8% | 42 |
| jlm.javaDisturbance 0.59 | 3.9 | 14.0% | 19 |
| bigpete.Stewie 1.0 | 5.0 | 10.6% | 8 |
| yk.JahRoslav 1.1 | 6.5 | 6.5% | 2 |
| tad.Dalek98 0.98 | 7.1 | 6.0% | 0 |
| gg.Squaraus 0.6 | 7.4 | 5.8% | 0 |
| pbg.NinjaX 1.2 | 9.0 | 3.9% | 3 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.0 | 86.4 | 15 / 35 | 4762 |
| 2 | 1 | 68.8 | 87.9 | 17 / 35 | 4579 |
| 3 | 1 | 69.8 | 92.9 | 19 / 35 | 4438 |
| 4 | 1 | 69.3 | 88.2 | 18 / 35 | 4461 |
| 5 | 1 | 66.8 | 83.6 | 12 / 35 | 3968 |
| 6 | 1 | 68.3 | 88.2 | 15 / 35 | 4608 |
| 7 | 1 | 69.5 | 90.7 | 20 / 35 | 4570 |
| 8 | 1 | 70.8 | 92.9 | 25 / 35 | 4513 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| pe.SandboxDT 2.71m | 74 | 61% |
| jlm.javaDisturbance 0.59 | 61 | 79% |
| kvk.HebusLeTroll 0.35 | 58 | 60% |
| bigpete.Stewie 1.0 | 16 | 69% |
| yk.JahRoslav 1.1 | 2 | 50% |
| pbg.NinjaX 1.2 | 2 | 50% |

Hadur died in 140 of 280 rounds, at a mean tick of 999. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kvk.HebusLeTroll 0.35 | 46 | 33% | 76 |
| pe.SandboxDT 2.71m | 43 | 31% | 95 |
| jlm.javaDisturbance 0.59 | 35 | 25% | 77 |
| bigpete.Stewie 1.0 | 11 | 8% | 23 |
| yk.JahRoslav 1.1 | 3 | 2% | 3 |
| tad.Dalek98 0.98 | 1 | 1% | 2 |
| pbg.NinjaX 1.2 | 1 | 1% | 1 |
| gg.Squaraus 0.6 | 0 | 0% | 2 |

Posture (Hadur's M records, 266 rounds): 208773 melee ticks, 80401 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 24 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 24 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 60049 sent, 54318 reached their opponent, 7015 virtual hits (12.9% of those reached).

## Melee bench: F23

hadur117.Hadur 3.26bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 237 over 8 battles (29.6 per battle, most in one battle 34). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.1 | 97.1 | 247 / 280 | 1.26 | 22.8% | 54572 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26bb | 1.0 | 22.8% | 247 |
| pe.SandboxLump 1.52 | 2.0 | 16.3% | 25 |
| cre.Karolos 0.32 | 3.0 | 13.7% | 7 |
| stelo.AreaTargetingBot 1.1 | 4.1 | 9.7% | 0 |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 5.5 | 8.7% | 0 |
| stelo.RamTrackSurfer 1.2 | 5.9 | 8.9% | 1 |
| cw.megas.Blade 0.8 | 6.8 | 8.0% | 0 |
| sample.Walls 1.0 | 7.8 | 7.2% | 0 |
| rrh.Iwillfindyou 2.0 | 9.4 | 2.7% | 0 |
| cli.WasteOfAmmo 1.0 | 9.6 | 2.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.4 | 97.1 | 28 / 35 | 6560 |
| 2 | 1 | 73.6 | 96.5 | 30 / 35 | 6952 |
| 3 | 1 | 74.0 | 96.5 | 32 / 35 | 6779 |
| 4 | 1 | 74.4 | 96.5 | 32 / 35 | 6974 |
| 5 | 1 | 74.6 | 100.0 | 35 / 35 | 6742 |
| 6 | 1 | 74.1 | 97.1 | 30 / 35 | 6827 |
| 7 | 1 | 74.4 | 96.8 | 30 / 35 | 7069 |
| 8 | 1 | 74.0 | 96.5 | 30 / 35 | 6669 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| pe.SandboxLump 1.52 | 154 | 91% |
| cre.Karolos 0.32 | 65 | 97% |
| stelo.RamTrackSurfer 1.2 | 14 | 100% |
| stelo.AreaTargetingBot 1.1 | 11 | 100% |
| sample.Walls 1.0 | 10 | 100% |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 7 | 100% |
| cw.megas.Blade 0.8 | 1 | 100% |

Hadur died in 33 of 280 rounds, at a mean tick of 817. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pe.SandboxLump 1.52 | 22 | 67% | 139 |
| cre.Karolos 0.32 | 7 | 21% | 62 |
| stelo.AreaTargetingBot 1.1 | 2 | 6% | 19 |
| sample.Walls 1.0 | 2 | 6% | 12 |
| stelo.RamTrackSurfer 1.2 | 0 | 0% | 25 |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 0 | 0% | 12 |
| cw.megas.Blade 0.8 | 0 | 0% | 3 |
| rrh.Iwillfindyou 2.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 265 rounds): 161420 melee ticks, 70477 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 74 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 74 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 49697 sent, 43120 reached their opponent, 11951 virtual hits (27.7% of those reached).

## Melee bench: F24

hadur117.Hadur 3.26bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 233 over 8 battles (29.1 per battle, most in one battle 35). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.5 | 83.1 | 129 / 280 | 2.52 | 17.3% | 33441 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26bb | 1.1 | 17.3% | 129 |
| florent.XSeries.X2 0.12 | 3.1 | 13.2% | 37 |
| rz.GlowBlowMelee 1.4 | 3.1 | 13.7% | 43 |
| davidalves.Phoenix 0.54 | 3.4 | 12.6% | 38 |
| pedersen.Ugluk 1.1.1 | 4.3 | 12.0% | 24 |
| oog.melee.Corsair 1.0 | 6.0 | 9.5% | 3 |
| stelo.SoJNanoMelee 1.1 | 7.8 | 6.3% | 4 |
| lunchie.Lunchbox 0.93 | 7.9 | 5.9% | 2 |
| as.FrankTheTank 1.3 | 8.9 | 5.1% | 0 |
| evd.X1 0.01 | 9.5 | 4.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 66.6 | 84.1 | 15 / 35 | 4059 |
| 2 | 1 | 65.9 | 80.6 | 19 / 35 | 4053 |
| 3 | 1 | 67.1 | 85.4 | 13 / 35 | 4300 |
| 4 | 1 | 66.1 | 82.2 | 16 / 35 | 4231 |
| 5 | 1 | 66.5 | 85.1 | 15 / 35 | 4084 |
| 6 | 1 | 66.1 | 83.5 | 15 / 35 | 3867 |
| 7 | 2 | 64.1 | 74.6 | 12 / 35 | 4014 |
| 8 | 1 | 69.4 | 89.5 | 24 / 35 | 4833 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| pedersen.Ugluk 1.1.1 | 45 | 76% |
| rz.GlowBlowMelee 1.4 | 43 | 67% |
| florent.XSeries.X2 0.12 | 37 | 70% |
| davidalves.Phoenix 0.54 | 36 | 64% |
| oog.melee.Corsair 1.0 | 10 | 80% |
| lunchie.Lunchbox 0.93 | 5 | 100% |
| stelo.SoJNanoMelee 1.1 | 4 | 100% |

Hadur died in 152 of 280 rounds, at a mean tick of 768. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| florent.XSeries.X2 0.12 | 41 | 27% | 70 |
| rz.GlowBlowMelee 1.4 | 33 | 22% | 65 |
| davidalves.Phoenix 0.54 | 31 | 20% | 55 |
| pedersen.Ugluk 1.1.1 | 28 | 18% | 40 |
| oog.melee.Corsair 1.0 | 9 | 6% | 25 |
| evd.X1 0.01 | 4 | 3% | 5 |
| stelo.SoJNanoMelee 1.1 | 3 | 2% | 7 |
| lunchie.Lunchbox 0.93 | 2 | 1% | 10 |
| as.FrankTheTank 1.3 | 1 | 1% | 3 |

Posture (Hadur's M records, 266 rounds): 181331 melee ticks, 69759 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 63 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 63 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 58913 sent, 52164 reached their opponent, 8909 virtual hits (17.1% of those reached).

## Melee bench: F25

hadur117.Hadur 3.26bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 234 over 8 battles (29.3 per battle, most in one battle 31). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.8 | 88.5 | 183 / 280 | 2.03 | 19.1% | 34988 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26bb | 1.0 | 19.1% | 183 |
| voidious.mini.BrokenSword 2.0.3 | 2.4 | 13.8% | 24 |
| voidious.micro.BlitzBat 1.05 | 2.9 | 12.8% | 15 |
| jdw.Hurricane 1.4 | 3.8 | 11.5% | 26 |
| gre.svman4.Morfeas 1.4.1 | 5.4 | 9.6% | 13 |
| ds.Oo 2.2 | 5.8 | 9.0% | 11 |
| awesomeness.Elite 1.0 | 7.4 | 7.4% | 3 |
| adt.Ar2 1.1 | 7.8 | 6.7% | 6 |
| gjr.Cephalosporin 0.1 | 8.8 | 5.9% | 1 |
| amk.ChumbaMini 0.2 | 10.0 | 4.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.6 | 90.8 | 25 / 35 | 4464 |
| 2 | 1 | 68.9 | 89.2 | 23 / 35 | 4335 |
| 3 | 1 | 67.0 | 84.1 | 18 / 35 | 4193 |
| 4 | 1 | 68.1 | 86.0 | 24 / 35 | 4221 |
| 5 | 1 | 67.9 | 85.1 | 20 / 35 | 4429 |
| 6 | 1 | 68.4 | 87.9 | 22 / 35 | 4132 |
| 7 | 1 | 70.8 | 93.7 | 26 / 35 | 4840 |
| 8 | 1 | 69.7 | 91.4 | 25 / 35 | 4374 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| voidious.mini.BrokenSword 2.0.3 | 69 | 88% |
| voidious.micro.BlitzBat 1.05 | 51 | 94% |
| jdw.Hurricane 1.4 | 46 | 80% |
| gre.svman4.Morfeas 1.4.1 | 18 | 61% |
| ds.Oo 2.2 | 13 | 77% |
| awesomeness.Elite 1.0 | 9 | 89% |
| gjr.Cephalosporin 0.1 | 7 | 100% |
| adt.Ar2 1.1 | 3 | 33% |

Hadur died in 99 of 280 rounds, at a mean tick of 659. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| jdw.Hurricane 1.4 | 24 | 24% | 60 |
| voidious.mini.BrokenSword 2.0.3 | 18 | 18% | 59 |
| voidious.micro.BlitzBat 1.05 | 17 | 17% | 53 |
| gre.svman4.Morfeas 1.4.1 | 10 | 10% | 28 |
| ds.Oo 2.2 | 10 | 10% | 26 |
| adt.Ar2 1.1 | 8 | 8% | 16 |
| awesomeness.Elite 1.0 | 7 | 7% | 21 |
| gjr.Cephalosporin 0.1 | 2 | 2% | 13 |
| amk.ChumbaMini 0.2 | 1 | 1% | 3 |
2 death(s) with no robot to name.

Posture (Hadur's M records, 266 rounds): 162330 melee ticks, 47203 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 40 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 40 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 56965 sent, 50611 reached their opponent, 8053 virtual hits (15.9% of those reached).

## Melee bench: F26

hadur117.Hadur 3.26bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 325 over 8 battles (40.6 per battle, most in one battle 49). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.6 | 96.0 | 229 / 280 | 1.36 | 22.4% | 56525 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26bb | 1.0 | 22.4% | 229 |
| ak.Fermat 2.0 | 2.0 | 14.1% | 19 |
| shu.nitro.LENIN .T34 | 3.4 | 12.3% | 17 |
| lrem.Spectre 0.4.4 | 3.8 | 11.9% | 9 |
| js.PinBall 1.6 | 4.9 | 10.9% | 3 |
| jaybot.adv.bots.JayBot 2.0 | 6.0 | 9.4% | 2 |
| gh.mini.GrubbmOne 1.0 | 7.3 | 7.4% | 1 |
| fullsail.LaxativeTeaTwo 1.0 | 7.8 | 6.3% | 0 |
| sample.SpinBot 1.0 | 9.0 | 4.0% | 0 |
| logiblocs.SittingDroid 1.0 | 10.0 | 1.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.1 | 97.1 | 32 / 35 | 7065 |
| 2 | 1 | 72.6 | 93.3 | 24 / 35 | 6965 |
| 3 | 1 | 73.6 | 96.8 | 29 / 35 | 6996 |
| 4 | 1 | 73.7 | 95.9 | 29 / 35 | 7108 |
| 5 | 1 | 72.8 | 94.9 | 27 / 35 | 6614 |
| 6 | 1 | 74.1 | 95.6 | 30 / 35 | 7411 |
| 7 | 1 | 74.5 | 99.4 | 33 / 35 | 7199 |
| 8 | 1 | 73.1 | 94.6 | 25 / 35 | 7167 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| ak.Fermat 2.0 | 91 | 89% |
| shu.nitro.LENIN .T34 | 63 | 94% |
| lrem.Spectre 0.4.4 | 62 | 95% |
| js.PinBall 1.6 | 18 | 94% |
| fullsail.LaxativeTeaTwo 1.0 | 7 | 100% |
| jaybot.adv.bots.JayBot 2.0 | 5 | 100% |
| gh.mini.GrubbmOne 1.0 | 2 | 50% |

Hadur died in 52 of 280 rounds, at a mean tick of 925. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| ak.Fermat 2.0 | 21 | 40% | 88 |
| shu.nitro.LENIN .T34 | 11 | 21% | 74 |
| lrem.Spectre 0.4.4 | 11 | 21% | 61 |
| js.PinBall 1.6 | 4 | 8% | 27 |
| fullsail.LaxativeTeaTwo 1.0 | 2 | 4% | 12 |
| jaybot.adv.bots.JayBot 2.0 | 2 | 4% | 10 |
| gh.mini.GrubbmOne 1.0 | 1 | 2% | 7 |

Posture (Hadur's M records, 266 rounds): 203736 melee ticks, 77852 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 30 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 30 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 64647 sent, 58056 reached their opponent, 13326 virtual hits (23.0% of those reached).

## Melee bench: F27

hadur117.Hadur 3.26bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 258 over 8 battles (32.3 per battle, most in one battle 38). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.1 | 88.2 | 209 / 280 | 2.06 | 20.3% | 45336 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26bb | 1.0 | 20.3% | 209 |
| mk.Alpha 0.2.1 | 2.1 | 13.6% | 39 |
| EH.Eagle 1.0.6 | 2.9 | 11.5% | 8 |
| sheldor.melee.nano.TestMelee 0.1 | 5.3 | 9.2% | 8 |
| throxbot.ThroxBot 0.1 | 5.8 | 8.8% | 3 |
| wee.Gem 1.8.4 | 6.4 | 8.7% | 11 |
| techdude.kombat.FlamingKombat 1.5 | 6.5 | 8.7% | 2 |
| joe.ADinosaur 1.0 | 6.6 | 8.4% | 0 |
| caimano.Furia_Ceca 0.22 | 8.6 | 6.6% | 0 |
| cs.Grudge 1.0 | 9.9 | 4.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.7 | 94.9 | 28 / 35 | 5739 |
| 2 | 1 | 72.0 | 95.9 | 30 / 35 | 5694 |
| 3 | 1 | 65.4 | 68.6 | 17 / 35 | 5644 |
| 4 | 1 | 72.0 | 91.7 | 29 / 35 | 6302 |
| 5 | 1 | 72.4 | 98.1 | 32 / 35 | 5653 |
| 6 | 1 | 70.5 | 92.7 | 27 / 35 | 5271 |
| 7 | 1 | 70.8 | 94.6 | 28 / 35 | 5056 |
| 8 | 1 | 66.2 | 68.9 | 18 / 35 | 5977 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| mk.Alpha 0.2.1 | 126 | 91% |
| EH.Eagle 1.0.6 | 42 | 95% |
| throxbot.ThroxBot 0.1 | 20 | 90% |
| sheldor.melee.nano.TestMelee 0.1 | 13 | 92% |
| wee.Gem 1.8.4 | 8 | 75% |
| joe.ADinosaur 1.0 | 8 | 100% |
| techdude.kombat.FlamingKombat 1.5 | 5 | 100% |
| caimano.Furia_Ceca 0.22 | 5 | 100% |

Hadur died in 71 of 280 rounds, at a mean tick of 564. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| mk.Alpha 0.2.1 | 20 | 28% | 103 |
| cs.Grudge 1.0 | 14 | 20% | 15 |
| EH.Eagle 1.0.6 | 12 | 17% | 59 |
| throxbot.ThroxBot 0.1 | 6 | 8% | 26 |
| sheldor.melee.nano.TestMelee 0.1 | 5 | 7% | 20 |
| joe.ADinosaur 1.0 | 4 | 6% | 19 |
| wee.Gem 1.8.4 | 4 | 6% | 17 |
| caimano.Furia_Ceca 0.22 | 4 | 6% | 10 |
| techdude.kombat.FlamingKombat 1.5 | 2 | 3% | 10 |

Posture (Hadur's M records, 264 rounds): 162815 melee ticks, 50293 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 65 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 65 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 53011 sent, 46661 reached their opponent, 11032 virtual hits (23.6% of those reached).

## Melee bench: F28

hadur117.Hadur 3.26bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 304 over 8 battles (38.0 per battle, most in one battle 47). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.5 | 91.6 | 207 / 280 | 1.75 | 19.6% | 35363 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26bb | 1.0 | 19.6% | 207 |
| kid.test.NightFox .2 | 2.0 | 14.9% | 34 |
| uji.Antique 1.0 | 3.4 | 11.2% | 21 |
| pfvicm.Sobieski 7.2.3b | 4.1 | 10.4% | 5 |
| qohnil.blot.BlotBot 3.61 | 4.5 | 10.4% | 6 |
| amk.ChumbaWumba 0.3 | 6.5 | 8.1% | 1 |
| ahr.ice.Ice 1.0.2 | 6.5 | 8.3% | 4 |
| matt.advanced.Katana 1.0 | 8.5 | 6.2% | 2 |
| stelo.Lifestealer 1.0 | 9.0 | 5.6% | 0 |
| stelo.PianistNano 1.2 | 9.5 | 5.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.1 | 94.0 | 26 / 35 | 4593 |
| 2 | 1 | 70.0 | 94.3 | 27 / 35 | 4245 |
| 3 | 1 | 69.0 | 89.2 | 23 / 35 | 4617 |
| 4 | 1 | 69.2 | 89.5 | 26 / 35 | 4525 |
| 5 | 1 | 70.2 | 94.6 | 29 / 35 | 4516 |
| 6 | 1 | 69.4 | 90.8 | 25 / 35 | 4436 |
| 7 | 1 | 69.9 | 93.0 | 27 / 35 | 4536 |
| 8 | 1 | 67.8 | 87.6 | 24 / 35 | 3895 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kid.test.NightFox .2 | 115 | 90% |
| uji.Antique 1.0 | 52 | 90% |
| pfvicm.Sobieski 7.2.3b | 19 | 89% |
| qohnil.blot.BlotBot 3.61 | 14 | 86% |
| ahr.ice.Ice 1.0.2 | 13 | 85% |
| amk.ChumbaWumba 0.3 | 12 | 92% |
| stelo.PianistNano 1.2 | 2 | 100% |
| matt.advanced.Katana 1.0 | 2 | 100% |

Hadur died in 74 of 280 rounds, at a mean tick of 667. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| uji.Antique 1.0 | 22 | 30% | 65 |
| pfvicm.Sobieski 7.2.3b | 16 | 22% | 43 |
| kid.test.NightFox .2 | 11 | 15% | 60 |
| qohnil.blot.BlotBot 3.61 | 9 | 12% | 38 |
| ahr.ice.Ice 1.0.2 | 6 | 8% | 27 |
| amk.ChumbaWumba 0.3 | 5 | 7% | 22 |
| matt.advanced.Katana 1.0 | 2 | 3% | 13 |
| stelo.Lifestealer 1.0 | 2 | 3% | 4 |
| stelo.PianistNano 1.2 | 1 | 1% | 7 |

Posture (Hadur's M records, 268 rounds): 171674 melee ticks, 48945 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 66 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (268 rounds): longest scan gap while four or more were alive 66 ticks (268 rounds over 8); rounds whose longest gap at any count was over 8: 268; robots dropped as dead without a death event: 0.

Targeting waves (268 rounds): 56986 sent, 50456 reached their opponent, 6929 virtual hits (13.7% of those reached).

## Melee bench: F29

hadur117.Hadur 3.26bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 239 over 8 battles (29.9 per battle, most in one battle 41). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.8 | 89.4 | 178 / 280 | 1.95 | 20.1% | 40919 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26bb | 1.0 | 20.1% | 178 |
| zyx.mega.YersiniaPestis 3.1 | 2.5 | 14.9% | 47 |
| deewiant.Anomaly 0.2 | 2.5 | 14.9% | 43 |
| myl.micro.Troodon 1.10 | 4.0 | 12.0% | 6 |
| jok.PheonixM 0.1.2 | 5.0 | 10.5% | 5 |
| ph.melee.ArcherME 0.3 | 6.0 | 8.2% | 0 |
| fullsail.TimbotNoPrediction 1.0 | 7.1 | 6.4% | 0 |
| DBall.Anarchy 0.1 | 8.3 | 5.3% | 2 |
| ap.Frederick 1.1 | 8.6 | 4.5% | 0 |
| jangs.ns51 1.0 | 10.0 | 3.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.4 | 92.1 | 23 / 35 | 5290 |
| 2 | 1 | 71.0 | 90.8 | 24 / 35 | 5012 |
| 3 | 1 | 71.8 | 92.1 | 24 / 35 | 5089 |
| 4 | 1 | 70.3 | 87.0 | 22 / 35 | 5142 |
| 5 | 1 | 71.2 | 90.8 | 25 / 35 | 5232 |
| 6 | 1 | 70.4 | 87.3 | 20 / 35 | 5299 |
| 7 | 1 | 70.9 | 89.8 | 20 / 35 | 5087 |
| 8 | 1 | 69.3 | 85.4 | 20 / 35 | 4768 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| deewiant.Anomaly 0.2 | 96 | 77% |
| zyx.mega.YersiniaPestis 3.1 | 62 | 82% |
| myl.micro.Troodon 1.10 | 32 | 91% |
| jok.PheonixM 0.1.2 | 16 | 94% |
| fullsail.TimbotNoPrediction 1.0 | 3 | 100% |
| DBall.Anarchy 0.1 | 3 | 67% |
| ph.melee.ArcherME 0.3 | 2 | 100% |
| jangs.ns51 1.0 | 1 | 100% |
| ap.Frederick 1.1 | 1 | 100% |

Hadur died in 102 of 280 rounds, at a mean tick of 958. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| deewiant.Anomaly 0.2 | 47 | 46% | 119 |
| zyx.mega.YersiniaPestis 3.1 | 27 | 26% | 82 |
| myl.micro.Troodon 1.10 | 13 | 13% | 31 |
| jok.PheonixM 0.1.2 | 7 | 7% | 30 |
| ph.melee.ArcherME 0.3 | 4 | 4% | 9 |
| fullsail.TimbotNoPrediction 1.0 | 2 | 2% | 2 |
| DBall.Anarchy 0.1 | 1 | 1% | 5 |
| jangs.ns51 1.0 | 1 | 1% | 1 |

Posture (Hadur's M records, 267 rounds): 222087 melee ticks, 97462 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 30 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 30 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 69695 sent, 63361 reached their opponent, 9076 virtual hits (14.3% of those reached).

## Melee bench: F30

hadur117.Hadur 3.26bb against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 214 over 8 battles (26.8 per battle, most in one battle 33). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.2 | 83.4 | 129 / 280 | 2.33 | 19.5% | 36433 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26bb | 1.0 | 19.5% | 129 |
| darkcanuck.B26354 1.06 | 2.3 | 15.3% | 51 |
| oog.melee.Capulet 1.2 | 2.9 | 14.3% | 41 |
| stelo.PastFuture 2.3.2 | 3.9 | 13.8% | 32 |
| intruder.PrairieWolf 2.61 | 5.5 | 9.8% | 13 |
| tripphippy.Alice 1.1 | 6.3 | 9.1% | 7 |
| ntc.Opposite 1.5 | 6.8 | 8.2% | 2 |
| fowl3628800.LightningBolt 2.6.0 | 7.5 | 6.8% | 5 |
| GarmBox.Anger 1.0 | 9.0 | 3.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 67.3 | 85.4 | 15 / 35 | 4517 |
| 2 | 1 | 65.7 | 80.4 | 10 / 35 | 4454 |
| 3 | 1 | 68.0 | 83.2 | 19 / 35 | 4800 |
| 4 | 1 | 65.2 | 78.6 | 12 / 35 | 4272 |
| 5 | 1 | 67.9 | 83.9 | 18 / 35 | 4728 |
| 6 | 1 | 68.1 | 84.6 | 20 / 35 | 4657 |
| 7 | 1 | 68.0 | 86.8 | 17 / 35 | 4702 |
| 8 | 1 | 67.6 | 84.3 | 18 / 35 | 4303 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| darkcanuck.B26354 1.06 | 64 | 69% |
| oog.melee.Capulet 1.2 | 50 | 70% |
| stelo.PastFuture 2.3.2 | 29 | 66% |
| intruder.PrairieWolf 2.61 | 15 | 73% |
| tripphippy.Alice 1.1 | 13 | 85% |
| fowl3628800.LightningBolt 2.6.0 | 12 | 75% |

Hadur died in 151 of 280 rounds, at a mean tick of 918. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| darkcanuck.B26354 1.06 | 45 | 30% | 90 |
| stelo.PastFuture 2.3.2 | 34 | 23% | 56 |
| oog.melee.Capulet 1.2 | 25 | 17% | 60 |
| intruder.PrairieWolf 2.61 | 18 | 12% | 33 |
| tripphippy.Alice 1.1 | 12 | 8% | 19 |
| fowl3628800.LightningBolt 2.6.0 | 9 | 6% | 12 |
| ntc.Opposite 1.5 | 6 | 4% | 8 |
| GarmBox.Anger 1.0 | 2 | 1% | 2 |

Posture (Hadur's M records, 266 rounds): 208426 melee ticks, 71446 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 79 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 79 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 59767 sent, 53864 reached their opponent, 8877 virtual hits (16.5% of those reached).

## Melee bench: F31

hadur117.Hadur 3.26bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 237 over 8 battles (29.6 per battle, most in one battle 35). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 65.5 | 80.2 | 105 / 280 | 2.79 | 16.5% | 32054 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| abc.Shadow 3.84i | 1.3 | 16.8% | 92 |
| hadur117.Hadur 3.26bb | 1.8 | 16.5% | 105 |
| gh.mini.Griezel 0.2 | 3.3 | 13.0% | 52 |
| spinnercat.micro.Tyger 0.1 | 4.3 | 11.1% | 12 |
| d414.nano.Quantum 1.0.0 | 4.6 | 11.1% | 12 |
| gh.nano.Grofvuil 0.2 | 5.9 | 8.9% | 3 |
| timmit.nano.TimDog 0.33 | 7.1 | 7.6% | 4 |
| fm.mammillarias 1.3 | 8.3 | 5.6% | 0 |
| Gecko.ultimateGeckoBot 1.0 | 9.1 | 4.9% | 0 |
| tlp.ThreeLeggedPig 1 | 9.5 | 4.3% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 64.0 | 76.8 | 12 / 35 | 3875 |
| 2 | 2 | 65.1 | 80.0 | 14 / 35 | 3808 |
| 3 | 2 | 63.8 | 75.2 | 12 / 35 | 3796 |
| 4 | 2 | 66.2 | 81.9 | 15 / 35 | 4008 |
| 5 | 1 | 66.7 | 84.4 | 13 / 35 | 4210 |
| 6 | 2 | 65.1 | 80.6 | 10 / 35 | 4032 |
| 7 | 1 | 67.2 | 84.1 | 14 / 35 | 4346 |
| 8 | 2 | 65.6 | 78.1 | 15 / 35 | 3979 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| abc.Shadow 3.84i | 79 | 62% |
| gh.mini.Griezel 0.2 | 42 | 64% |
| spinnercat.micro.Tyger 0.1 | 16 | 75% |
| d414.nano.Quantum 1.0.0 | 15 | 73% |
| gh.nano.Grofvuil 0.2 | 4 | 75% |
| timmit.nano.TimDog 0.33 | 4 | 50% |
| tlp.ThreeLeggedPig 1 | 1 | 0% |
| fm.mammillarias 1.3 | 1 | 100% |

Hadur died in 175 of 280 rounds, at a mean tick of 815. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| abc.Shadow 3.84i | 68 | 39% | 120 |
| gh.mini.Griezel 0.2 | 36 | 21% | 70 |
| d414.nano.Quantum 1.0.0 | 22 | 13% | 27 |
| spinnercat.micro.Tyger 0.1 | 18 | 10% | 21 |
| timmit.nano.TimDog 0.33 | 13 | 7% | 14 |
| gh.nano.Grofvuil 0.2 | 9 | 5% | 16 |
| fm.mammillarias 1.3 | 5 | 3% | 6 |
| tlp.ThreeLeggedPig 1 | 2 | 1% | 4 |
| Gecko.ultimateGeckoBot 1.0 | 2 | 1% | 2 |

Posture (Hadur's M records, 266 rounds): 196580 melee ticks, 50643 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 72 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 72 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 62445 sent, 55880 reached their opponent, 8957 virtual hits (16.0% of those reached).

## Melee bench: F32

hadur117.Hadur 3.26bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 295 over 8 battles (36.9 per battle, most in one battle 43). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.7 | 92.3 | 203 / 280 | 1.70 | 19.8% | 39430 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26bb | 1.0 | 19.8% | 203 |
| kawigi.sbf.FloodHT 0.9.2 | 2.0 | 14.5% | 45 |
| apc.botM 3.0 | 3.9 | 11.1% | 12 |
| lxx.ConceptA 0.8 | 3.9 | 10.8% | 4 |
| vjik.UnViolation 1.1 | 4.3 | 10.3% | 10 |
| bayen.UbaMicro 1.4 | 6.3 | 8.4% | 1 |
| panzer.Panzer 0.2 | 7.3 | 7.5% | 0 |
| yk.JahMicro 1.0 | 8.3 | 6.7% | 3 |
| conscience.Electron 1.3g | 8.3 | 6.3% | 1 |
| donjezza.Jezza 1.0 | 10.0 | 4.5% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.9 | 92.7 | 23 / 35 | 4997 |
| 2 | 1 | 70.4 | 95.2 | 26 / 35 | 5069 |
| 3 | 1 | 70.0 | 93.0 | 30 / 35 | 4976 |
| 4 | 1 | 69.6 | 91.7 | 26 / 35 | 4828 |
| 5 | 1 | 70.6 | 95.6 | 27 / 35 | 4902 |
| 6 | 1 | 68.2 | 89.2 | 22 / 35 | 4654 |
| 7 | 1 | 69.4 | 90.2 | 25 / 35 | 4969 |
| 8 | 1 | 69.3 | 90.5 | 24 / 35 | 5035 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kawigi.sbf.FloodHT 0.9.2 | 119 | 84% |
| apc.botM 3.0 | 44 | 84% |
| vjik.UnViolation 1.1 | 21 | 90% |
| lxx.ConceptA 0.8 | 18 | 89% |
| yk.JahMicro 1.0 | 12 | 83% |
| bayen.UbaMicro 1.4 | 11 | 100% |
| panzer.Panzer 0.2 | 6 | 100% |
| donjezza.Jezza 1.0 | 4 | 100% |

Hadur died in 78 of 280 rounds, at a mean tick of 735. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kawigi.sbf.FloodHT 0.9.2 | 27 | 35% | 116 |
| lxx.ConceptA 0.8 | 16 | 21% | 28 |
| apc.botM 3.0 | 14 | 18% | 51 |
| vjik.UnViolation 1.1 | 9 | 12% | 39 |
| panzer.Panzer 0.2 | 4 | 5% | 7 |
| bayen.UbaMicro 1.4 | 3 | 4% | 15 |
| yk.JahMicro 1.0 | 3 | 4% | 13 |
| donjezza.Jezza 1.0 | 2 | 3% | 6 |
| conscience.Electron 1.3g | 0 | 0% | 1 |

Posture (Hadur's M records, 265 rounds): 160091 melee ticks, 74478 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 107 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 107 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 54037 sent, 47533 reached their opponent, 8249 virtual hits (17.4% of those reached).

## Melee bench: F33

hadur117.Hadur 3.26bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 296 over 8 battles (37.0 per battle, most in one battle 42). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.5 | 90.4 | 182 / 280 | 1.87 | 20.0% | 41541 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26bb | 1.0 | 20.0% | 182 |
| maribo.Quester 0.3 | 2.0 | 16.0% | 51 |
| sheldor.melee.nano.NaturalScience 1.2.1 | 3.1 | 12.2% | 20 |
| labg.Cataclysm 2.05 | 4.3 | 10.7% | 20 |
| gre.svman4.Leonidas 1.3.2 | 4.9 | 10.4% | 6 |
| kinsen.melee.Angsaichmophobia 1.8c | 6.3 | 8.8% | 2 |
| baal.nano.N 1.42 | 6.5 | 8.8% | 0 |
| sanja.First 0.1 | 8.4 | 4.9% | 0 |
| zyx.micro.Ant 1.1 | 8.6 | 4.9% | 0 |
| com.blogspot.malinkody.DestrobotMalin 1.0 | 10.0 | 3.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.6 | 90.5 | 22 / 35 | 5341 |
| 2 | 1 | 70.3 | 89.5 | 20 / 35 | 5304 |
| 3 | 1 | 69.1 | 85.7 | 18 / 35 | 4983 |
| 4 | 1 | 71.6 | 92.1 | 25 / 35 | 5646 |
| 5 | 1 | 71.8 | 96.8 | 28 / 35 | 5101 |
| 6 | 1 | 68.9 | 87.0 | 20 / 35 | 4627 |
| 7 | 1 | 70.6 | 90.5 | 24 / 35 | 5271 |
| 8 | 1 | 70.8 | 90.8 | 25 / 35 | 5268 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| maribo.Quester 0.3 | 97 | 84% |
| sheldor.melee.nano.NaturalScience 1.2.1 | 41 | 76% |
| gre.svman4.Leonidas 1.3.2 | 37 | 95% |
| labg.Cataclysm 2.05 | 17 | 82% |
| kinsen.melee.Angsaichmophobia 1.8c | 10 | 100% |
| baal.nano.N 1.42 | 7 | 100% |
| zyx.micro.Ant 1.1 | 2 | 100% |
| sanja.First 0.1 | 2 | 100% |

Hadur died in 100 of 280 rounds, at a mean tick of 989. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| maribo.Quester 0.3 | 43 | 43% | 121 |
| gre.svman4.Leonidas 1.3.2 | 17 | 17% | 42 |
| sheldor.melee.nano.NaturalScience 1.2.1 | 14 | 14% | 55 |
| kinsen.melee.Angsaichmophobia 1.8c | 11 | 11% | 16 |
| labg.Cataclysm 2.05 | 10 | 10% | 29 |
| baal.nano.N 1.42 | 2 | 2% | 6 |
| zyx.micro.Ant 1.1 | 1 | 1% | 4 |
| com.blogspot.malinkody.DestrobotMalin 1.0 | 1 | 1% | 1 |
| sanja.First 0.1 | 0 | 0% | 2 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 267 rounds): 227709 melee ticks, 81342 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 59 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 59 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 70890 sent, 64304 reached their opponent, 8809 virtual hits (13.7% of those reached).

## Melee bench: F34

hadur117.Hadur 3.26bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 235 over 8 battles (29.4 per battle, most in one battle 37). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.0 | 91.7 | 173 / 280 | 1.75 | 19.9% | 44015 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26bb | 1.0 | 19.9% | 173 |
| kid.Gladiator .7.2 | 2.1 | 16.6% | 45 |
| stelo.Spread 0.9 | 2.9 | 15.7% | 54 |
| jcs.Seth 1.8 | 4.3 | 10.8% | 8 |
| tcf.Reach 3 | 5.1 | 10.0% | 1 |
| cli.Dancer 1.1 | 5.6 | 9.2% | 1 |
| ratosh.Wesco 1.4 | 7.0 | 7.3% | 0 |
| amk.Punbot.Punbot 0.01 | 8.0 | 4.6% | 0 |
| sample.VelociRobot 1.0 | 9.4 | 3.0% | 0 |
| sample.RamFire 1.0 | 9.6 | 2.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.7 | 91.7 | 19 / 35 | 5404 |
| 2 | 1 | 70.9 | 92.1 | 19 / 35 | 5397 |
| 3 | 1 | 72.0 | 94.0 | 23 / 35 | 5720 |
| 4 | 1 | 72.0 | 93.7 | 29 / 35 | 5516 |
| 5 | 1 | 71.7 | 93.0 | 24 / 35 | 5951 |
| 6 | 1 | 70.4 | 90.2 | 20 / 35 | 5419 |
| 7 | 1 | 70.0 | 88.6 | 21 / 35 | 5264 |
| 8 | 1 | 70.5 | 90.5 | 18 / 35 | 5344 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kid.Gladiator .7.2 | 98 | 78% |
| stelo.Spread 0.9 | 88 | 74% |
| jcs.Seth 1.8 | 19 | 74% |
| tcf.Reach 3 | 10 | 100% |
| cli.Dancer 1.1 | 4 | 75% |
| ratosh.Wesco 1.4 | 4 | 100% |
| sample.VelociRobot 1.0 | 1 | 100% |

Hadur died in 109 of 280 rounds, at a mean tick of 1086. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kid.Gladiator .7.2 | 50 | 46% | 116 |
| stelo.Spread 0.9 | 38 | 35% | 96 |
| jcs.Seth 1.8 | 10 | 9% | 36 |
| tcf.Reach 3 | 4 | 4% | 15 |
| cli.Dancer 1.1 | 2 | 2% | 9 |
| ratosh.Wesco 1.4 | 2 | 2% | 5 |
| amk.Punbot.Punbot 0.01 | 1 | 1% | 1 |
| sample.VelociRobot 1.0 | 0 | 0% | 2 |
2 death(s) with no robot to name.

Posture (Hadur's M records, 265 rounds): 220840 melee ticks, 127334 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 40 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 40 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 66490 sent, 59991 reached their opponent, 9402 virtual hits (15.7% of those reached).

## Melee bench: F35

hadur117.Hadur 3.26bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 218 over 8 battles (27.3 per battle, most in one battle 31). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.2 | 86.1 | 109 / 280 | 2.25 | 17.4% | 32862 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| cz.libors.Ogi v1 | 1.1 | 18.4% | 137 |
| hadur117.Hadur 3.26bb | 1.9 | 17.4% | 109 |
| gh.mini.Gruwel 0.9 | 3.4 | 12.9% | 25 |
| rz.HawkOnFire 0.1 | 4.3 | 11.6% | 1 |
| dmh.robocode.robot.BlackDeath 9.2 | 4.4 | 11.6% | 7 |
| wit.Chuliath 1.0 | 6.3 | 6.8% | 1 |
| amk.ShizzleStiX.ShizzleStiX 0.6 | 7.0 | 6.0% | 0 |
| myl.nano.KomoriNinja 1.1 | 8.0 | 5.7% | 0 |
| dans.Cinnamon 1.2 | 9.1 | 4.9% | 0 |
| stelo.MyAgileRobot 0.2 | 9.6 | 4.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 67.1 | 84.4 | 13 / 35 | 4259 |
| 2 | 2 | 66.8 | 86.7 | 12 / 35 | 3815 |
| 3 | 2 | 67.8 | 87.9 | 18 / 35 | 3978 |
| 4 | 2 | 66.3 | 85.4 | 9 / 35 | 4016 |
| 5 | 2 | 67.9 | 85.7 | 17 / 35 | 4310 |
| 6 | 2 | 65.7 | 81.9 | 11 / 35 | 3866 |
| 7 | 2 | 67.6 | 86.3 | 13 / 35 | 4281 |
| 8 | 1 | 68.4 | 90.2 | 16 / 35 | 4337 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| cz.libors.Ogi v1 | 120 | 49% |
| gh.mini.Gruwel 0.9 | 39 | 54% |
| rz.HawkOnFire 0.1 | 17 | 100% |
| dmh.robocode.robot.BlackDeath 9.2 | 15 | 73% |
| amk.ShizzleStiX.ShizzleStiX 0.6 | 1 | 100% |

Hadur died in 171 of 280 rounds, at a mean tick of 1110. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| cz.libors.Ogi v1 | 96 | 56% | 157 |
| gh.mini.Gruwel 0.9 | 28 | 16% | 49 |
| dmh.robocode.robot.BlackDeath 9.2 | 20 | 12% | 32 |
| rz.HawkOnFire 0.1 | 19 | 11% | 28 |
| wit.Chuliath 1.0 | 3 | 2% | 5 |
| amk.ShizzleStiX.ShizzleStiX 0.6 | 3 | 2% | 3 |
| dans.Cinnamon 1.2 | 1 | 1% | 2 |
| stelo.MyAgileRobot 0.2 | 1 | 1% | 1 |
| myl.nano.KomoriNinja 1.1 | 0 | 0% | 2 |

Posture (Hadur's M records, 265 rounds): 191698 melee ticks, 141067 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 33 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 30 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 57710 sent, 51055 reached their opponent, 7576 virtual hits (14.8% of those reached).

## Melee bench: F36

hadur117.Hadur 3.26bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 333 over 8 battles (41.6 per battle, most in one battle 71). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.7 | 93.3 | 214 / 280 | 1.61 | 21.2% | 45420 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26bb | 1.0 | 21.2% | 214 |
| alpha.RainingFire 1.0 | 2.5 | 12.7% | 22 |
| bzdp.Pansy 2.1 | 2.9 | 12.2% | 13 |
| mz.Cork 0.1 | 3.9 | 11.1% | 9 |
| bvh.micro.Freya 0.3 | 5.1 | 10.5% | 16 |
| bvh.mini.Fenrir 0.39 | 6.0 | 9.7% | 3 |
| m3thos.Eva02 0.7.1 | 6.6 | 9.4% | 3 |
| squidM.TentalceMeleeNano 1.1 | 8.4 | 5.2% | 1 |
| dl.BetterWalls 1.0 | 8.6 | 5.0% | 1 |
| sample.MyFirstRobot 1.0 | 10.0 | 3.0% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.1 | 90.2 | 22 / 35 | 5926 |
| 2 | 1 | 71.8 | 93.3 | 25 / 35 | 6029 |
| 3 | 1 | 71.7 | 92.4 | 26 / 35 | 5517 |
| 4 | 1 | 71.9 | 93.3 | 27 / 35 | 5847 |
| 5 | 1 | 71.0 | 91.7 | 28 / 35 | 5508 |
| 6 | 1 | 70.0 | 90.2 | 23 / 35 | 5232 |
| 7 | 1 | 73.3 | 97.5 | 31 / 35 | 5870 |
| 8 | 1 | 72.7 | 97.5 | 32 / 35 | 5491 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| bzdp.Pansy 2.1 | 65 | 94% |
| alpha.RainingFire 1.0 | 44 | 86% |
| mz.Cork 0.1 | 39 | 95% |
| bvh.micro.Freya 0.3 | 35 | 83% |
| m3thos.Eva02 0.7.1 | 27 | 93% |
| bvh.mini.Fenrir 0.39 | 22 | 91% |
| sample.MyFirstRobot 1.0 | 2 | 100% |
| squidM.TentalceMeleeNano 1.1 | 2 | 50% |
| dl.BetterWalls 1.0 | 1 | 100% |

Hadur died in 67 of 280 rounds, at a mean tick of 814. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| alpha.RainingFire 1.0 | 23 | 34% | 68 |
| bzdp.Pansy 2.1 | 12 | 18% | 60 |
| bvh.micro.Freya 0.3 | 9 | 13% | 36 |
| mz.Cork 0.1 | 8 | 12% | 43 |
| bvh.mini.Fenrir 0.39 | 8 | 12% | 24 |
| m3thos.Eva02 0.7.1 | 4 | 6% | 34 |
| squidM.TentalceMeleeNano 1.1 | 2 | 3% | 1 |
| dl.BetterWalls 1.0 | 0 | 0% | 10 |
| sample.MyFirstRobot 1.0 | 0 | 0% | 2 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 264 rounds): 184592 melee ticks, 68548 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 51 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 51 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 62301 sent, 56037 reached their opponent, 10682 virtual hits (19.1% of those reached).

## Melee bench: F37

hadur117.Hadur 3.26bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 344 over 8 battles (43.0 per battle, most in one battle 47). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.7 | 87.8 | 209 / 280 | 2.10 | 19.5% | 47291 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26bb | 1.0 | 19.5% | 209 |
| com.syncleus.robocode.Dreadnaught 0.1 | 2.4 | 10.8% | 20 |
| germ.TheMind .2 | 4.9 | 9.4% | 7 |
| EBBU.Sim2 1.02 | 4.9 | 9.6% | 5 |
| agrach.Dalek 1.0 | 5.0 | 9.5% | 10 |
| lmk.ACPFinal 0.1 | 6.6 | 8.8% | 3 |
| mb.Beast 0.1 | 6.8 | 8.6% | 10 |
| stelo.UntouchableNano 1.3 | 6.8 | 8.6% | 12 |
| mn.nano.perceptual.Impact 1.3.0 | 6.9 | 8.5% | 1 |
| skm.Ryubot 1.0 | 9.9 | 6.7% | 3 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.6 | 88.3 | 26 / 35 | 5894 |
| 2 | 1 | 67.4 | 84.4 | 26 / 35 | 5443 |
| 3 | 1 | 69.5 | 89.2 | 26 / 35 | 6232 |
| 4 | 1 | 68.8 | 87.3 | 26 / 35 | 6121 |
| 5 | 1 | 68.5 | 88.3 | 25 / 35 | 5710 |
| 6 | 1 | 68.8 | 88.6 | 28 / 35 | 5812 |
| 7 | 1 | 69.2 | 86.7 | 27 / 35 | 6355 |
| 8 | 1 | 68.5 | 89.5 | 25 / 35 | 5724 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| agrach.Dalek 1.0 | 36 | 94% |
| com.syncleus.robocode.Dreadnaught 0.1 | 34 | 91% |
| germ.TheMind .2 | 34 | 97% |
| mb.Beast 0.1 | 30 | 93% |
| stelo.UntouchableNano 1.3 | 29 | 90% |
| EBBU.Sim2 1.02 | 27 | 96% |
| lmk.ACPFinal 0.1 | 19 | 89% |
| skm.Ryubot 1.0 | 12 | 92% |
| mn.nano.perceptual.Impact 1.3.0 | 3 | 100% |

Hadur died in 72 of 280 rounds, at a mean tick of 441. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| mn.nano.perceptual.Impact 1.3.0 | 23 | 32% | 28 |
| com.syncleus.robocode.Dreadnaught 0.1 | 17 | 24% | 46 |
| lmk.ACPFinal 0.1 | 8 | 11% | 33 |
| stelo.UntouchableNano 1.3 | 7 | 10% | 32 |
| agrach.Dalek 1.0 | 6 | 8% | 44 |
| mb.Beast 0.1 | 6 | 8% | 37 |
| EBBU.Sim2 1.02 | 2 | 3% | 24 |
| germ.TheMind .2 | 2 | 3% | 23 |
| skm.Ryubot 1.0 | 1 | 1% | 7 |

Posture (Hadur's M records, 265 rounds): 123132 melee ticks, 33705 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 57 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 57 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 40531 sent, 34466 reached their opponent, 9875 virtual hits (28.7% of those reached).

## Melee bench: F38

hadur117.Hadur 3.26bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 219 over 8 battles (27.4 per battle, most in one battle 36). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.4 | 89.4 | 166 / 280 | 1.95 | 19.2% | 40611 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26bb | 1.0 | 19.2% | 166 |
| justin.Mallais 14.0 | 2.0 | 15.5% | 63 |
| bvh.mini.Freya 0.55 | 3.1 | 12.7% | 17 |
| cs.Wren 1.0 | 4.6 | 10.9% | 11 |
| bts.mega.Gnarly 1.4 | 4.8 | 10.5% | 16 |
| kdf.KoulDestroyer 1.0 | 5.5 | 9.8% | 7 |
| davidalves.net.DuelistNanoMelee 1.01 | 7.0 | 8.1% | 1 |
| kawigi.spare.SpareParts 0.7.6nosnd | 8.0 | 5.6% | 0 |
| matt.UnderDark3 2.4.34 | 9.1 | 4.1% | 0 |
| bzdp.BoxCar 2.0 | 9.9 | 3.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.2 | 87.0 | 14 / 35 | 5220 |
| 2 | 1 | 70.8 | 91.1 | 25 / 35 | 5597 |
| 3 | 1 | 69.2 | 90.5 | 17 / 35 | 5033 |
| 4 | 1 | 69.1 | 90.5 | 21 / 35 | 4755 |
| 5 | 1 | 68.1 | 87.3 | 19 / 35 | 4835 |
| 6 | 1 | 69.5 | 87.9 | 23 / 35 | 4939 |
| 7 | 1 | 70.4 | 91.4 | 25 / 35 | 5155 |
| 8 | 1 | 69.8 | 89.8 | 22 / 35 | 5077 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| justin.Mallais 14.0 | 105 | 74% |
| bvh.mini.Freya 0.55 | 43 | 77% |
| bts.mega.Gnarly 1.4 | 31 | 74% |
| cs.Wren 1.0 | 21 | 86% |
| kdf.KoulDestroyer 1.0 | 11 | 73% |
| davidalves.net.DuelistNanoMelee 1.01 | 6 | 83% |
| kawigi.spare.SpareParts 0.7.6nosnd | 1 | 100% |

Hadur died in 118 of 280 rounds, at a mean tick of 789. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| justin.Mallais 14.0 | 44 | 37% | 115 |
| bvh.mini.Freya 0.55 | 28 | 24% | 52 |
| bts.mega.Gnarly 1.4 | 16 | 14% | 46 |
| kdf.KoulDestroyer 1.0 | 11 | 9% | 26 |
| cs.Wren 1.0 | 11 | 9% | 24 |
| davidalves.net.DuelistNanoMelee 1.01 | 4 | 3% | 9 |
| kawigi.spare.SpareParts 0.7.6nosnd | 2 | 2% | 5 |
| bzdp.BoxCar 2.0 | 1 | 1% | 1 |
| matt.UnderDark3 2.4.34 | 0 | 0% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 266 rounds): 182064 melee ticks, 59545 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 38 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 38 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 57968 sent, 51043 reached their opponent, 10343 virtual hits (20.3% of those reached).

## Melee bench: F39

hadur117.Hadur 3.26bb against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 219 over 8 battles (27.4 per battle, most in one battle 36). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.0 | 92.7 | 194 / 280 | 1.58 | 22.7% | 45312 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26bb | 1.0 | 22.7% | 194 |
| bvh.fry.Freya 0.82 | 2.1 | 16.6% | 20 |
| az.Ololobot 0.2.4 | 2.9 | 14.7% | 60 |
| winamp32.micro.MicroMacro 1.0 | 4.9 | 9.0% | 1 |
| gimp.GimpBot 0.1 | 5.1 | 8.6% | 0 |
| apollokidd.ApolloKidd 0.9 | 5.9 | 8.3% | 1 |
| stelo.SoRobotNanoMelee 1.2 | 6.5 | 7.8% | 4 |
| whitesquare.robots.SkynetAdvanced 1.1 | 7.9 | 6.6% | 0 |
| dcs.Eater_of_Worlds 1.1.3-A | 8.8 | 5.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.7 | 91.1 | 23 / 35 | 5752 |
| 2 | 1 | 72.0 | 94.3 | 24 / 35 | 6250 |
| 3 | 1 | 71.0 | 93.9 | 23 / 35 | 5600 |
| 4 | 1 | 71.9 | 95.0 | 27 / 35 | 5883 |
| 5 | 1 | 71.3 | 93.2 | 26 / 35 | 5669 |
| 6 | 1 | 70.1 | 89.6 | 23 / 35 | 5446 |
| 7 | 1 | 69.9 | 91.4 | 22 / 35 | 5289 |
| 8 | 1 | 71.0 | 93.2 | 26 / 35 | 5423 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| az.Ololobot 0.2.4 | 119 | 69% |
| bvh.fry.Freya 0.82 | 96 | 89% |
| stelo.SoRobotNanoMelee 1.2 | 9 | 89% |
| winamp32.micro.MicroMacro 1.0 | 7 | 100% |
| gimp.GimpBot 0.1 | 6 | 100% |
| apollokidd.ApolloKidd 0.9 | 4 | 100% |
| whitesquare.robots.SkynetAdvanced 1.1 | 1 | 100% |
| dcs.Eater_of_Worlds 1.1.3-A | 1 | 100% |

Hadur died in 86 of 280 rounds, at a mean tick of 1108. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| az.Ololobot 0.2.4 | 45 | 52% | 140 |
| bvh.fry.Freya 0.82 | 31 | 36% | 88 |
| gimp.GimpBot 0.1 | 3 | 3% | 21 |
| stelo.SoRobotNanoMelee 1.2 | 3 | 3% | 8 |
| winamp32.micro.MicroMacro 1.0 | 2 | 2% | 15 |
| apollokidd.ApolloKidd 0.9 | 2 | 2% | 6 |
| whitesquare.robots.SkynetAdvanced 1.1 | 0 | 0% | 1 |

Posture (Hadur's M records, 265 rounds): 207452 melee ticks, 106260 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 40 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 40 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 59923 sent, 54141 reached their opponent, 9366 virtual hits (17.3% of those reached).

## Melee bench: F40

hadur117.Hadur 3.26bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 278 over 8 battles (34.8 per battle, most in one battle 40). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.5 | 92.4 | 198 / 280 | 1.69 | 20.9% | 45037 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26bb | 1.0 | 20.9% | 198 |
| kawigi.mini.Coriantumr 1.1 | 2.0 | 14.4% | 30 |
| kano.gamma.KanoGamma 1.8 | 3.0 | 12.5% | 24 |
| mz.AntiGrav 1.0 | 4.3 | 11.0% | 6 |
| Polkwane.SmashMelee 1.0 | 5.1 | 10.3% | 5 |
| alpha.BlackIce 1.0 | 6.1 | 8.9% | 3 |
| stelo.Randomness 1.0 | 6.5 | 8.9% | 13 |
| amk.superstrike.SuperStrike 0.3 | 8.0 | 6.5% | 1 |
| testantiswapgun.AntiSwap 1.0 | 9.1 | 3.8% | 0 |
| sample.Corners 1.0 | 9.9 | 2.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.1 | 94.9 | 27 / 35 | 5477 |
| 2 | 1 | 72.2 | 94.6 | 27 / 35 | 5762 |
| 3 | 1 | 70.8 | 91.4 | 22 / 35 | 5364 |
| 4 | 1 | 71.5 | 91.7 | 23 / 35 | 5759 |
| 5 | 1 | 72.7 | 94.9 | 27 / 35 | 5871 |
| 6 | 1 | 69.4 | 85.4 | 20 / 35 | 5460 |
| 7 | 1 | 72.6 | 95.9 | 28 / 35 | 5921 |
| 8 | 1 | 70.8 | 90.2 | 24 / 35 | 5423 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kawigi.mini.Coriantumr 1.1 | 80 | 91% |
| kano.gamma.KanoGamma 1.8 | 56 | 77% |
| mz.AntiGrav 1.0 | 37 | 92% |
| Polkwane.SmashMelee 1.0 | 22 | 91% |
| stelo.Randomness 1.0 | 19 | 74% |
| alpha.BlackIce 1.0 | 11 | 91% |
| amk.superstrike.SuperStrike 0.3 | 5 | 80% |

Hadur died in 82 of 280 rounds, at a mean tick of 866. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kano.gamma.KanoGamma 1.8 | 25 | 30% | 74 |
| kawigi.mini.Coriantumr 1.1 | 21 | 26% | 86 |
| stelo.Randomness 1.0 | 12 | 15% | 35 |
| mz.AntiGrav 1.0 | 7 | 9% | 26 |
| Polkwane.SmashMelee 1.0 | 7 | 9% | 23 |
| alpha.BlackIce 1.0 | 6 | 7% | 21 |
| amk.superstrike.SuperStrike 0.3 | 3 | 4% | 10 |
| testantiswapgun.AntiSwap 1.0 | 1 | 1% | 3 |
| sample.Corners 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 264 rounds): 196641 melee ticks, 60258 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 95 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 95 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 1.

Targeting waves (264 rounds): 62617 sent, 56000 reached their opponent, 11152 virtual hits (19.9% of those reached).

## Melee bench: F41

hadur117.Hadur 3.26bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 186 over 8 battles (23.3 per battle, most in one battle 29). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.5 | 88.5 | 163 / 280 | 2.04 | 18.9% | 38144 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26bb | 1.0 | 18.9% | 163 |
| eem.EvBotNG v12.8 | 2.0 | 15.8% | 71 |
| ary.Swarm 1.1 | 3.4 | 13.2% | 14 |
| lessonz.robocode.Oz 0.5.0 | 3.6 | 12.7% | 18 |
| simonton.nano.MeleeSeed 1.8 | 5.0 | 11.1% | 10 |
| shrub.Silver v048 | 6.0 | 8.9% | 3 |
| zyx.nano.Ant 1.1 | 7.0 | 7.2% | 0 |
| jsal.Jsalbot 1.0 | 8.4 | 5.1% | 1 |
| stelo.Mirror 1.1 | 8.6 | 5.0% | 0 |
| acogdev.alpha 0.2 | 10.0 | 2.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.7 | 91.4 | 21 / 35 | 4396 |
| 2 | 1 | 70.0 | 89.2 | 22 / 35 | 5129 |
| 3 | 1 | 69.8 | 88.6 | 22 / 35 | 4951 |
| 4 | 1 | 70.2 | 90.2 | 21 / 35 | 4836 |
| 5 | 1 | 68.5 | 86.7 | 17 / 35 | 4534 |
| 6 | 1 | 68.4 | 86.0 | 19 / 35 | 4471 |
| 7 | 1 | 70.5 | 89.8 | 22 / 35 | 5319 |
| 8 | 1 | 68.4 | 85.7 | 19 / 35 | 4508 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.EvBotNG v12.8 | 105 | 76% |
| lessonz.robocode.Oz 0.5.0 | 43 | 86% |
| ary.Swarm 1.1 | 30 | 90% |
| simonton.nano.MeleeSeed 1.8 | 16 | 100% |
| shrub.Silver v048 | 3 | 100% |

Hadur died in 117 of 280 rounds, at a mean tick of 930. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.EvBotNG v12.8 | 45 | 38% | 125 |
| ary.Swarm 1.1 | 30 | 26% | 57 |
| lessonz.robocode.Oz 0.5.0 | 23 | 20% | 51 |
| simonton.nano.MeleeSeed 1.8 | 12 | 10% | 29 |
| shrub.Silver v048 | 4 | 3% | 11 |
| zyx.nano.Ant 1.1 | 2 | 2% | 2 |
| stelo.Mirror 1.1 | 1 | 1% | 3 |
| jsal.Jsalbot 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 266 rounds): 201353 melee ticks, 106231 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 41 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 41 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 64570 sent, 57956 reached their opponent, 8616 virtual hits (14.9% of those reached).

## Melee bench: F42

hadur117.Hadur 3.26bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 217 over 8 battles (27.1 per battle, most in one battle 33). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.5 | 91.8 | 194 / 280 | 1.74 | 20.9% | 50187 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26bb | 1.0 | 20.9% | 194 |
| wompi.Wallaby 5.1 | 2.1 | 15.1% | 35 |
| maribo.mini.MiniQuester 0.1 | 3.4 | 13.2% | 16 |
| ara.Shera 0.88 | 3.5 | 13.1% | 34 |
| amz.NanoClone 1.41 | 5.3 | 8.2% | 0 |
| dsw.StaticD 1.0 | 6.5 | 6.8% | 1 |
| maribo.IotaCT 1.1 | 6.9 | 6.5% | 0 |
| stelo.MirrorMicro 1.0 | 7.4 | 6.2% | 0 |
| mme.NikeEnhanced 2.0 | 9.0 | 5.4% | 0 |
| de.simpleworks.robocode.bots.swiBot 1.1 | 10.0 | 4.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.2 | 95.2 | 28 / 35 | 7030 |
| 2 | 1 | 71.6 | 92.4 | 25 / 35 | 6226 |
| 3 | 1 | 71.9 | 93.0 | 25 / 35 | 6553 |
| 4 | 1 | 71.3 | 90.2 | 23 / 35 | 6315 |
| 5 | 1 | 70.6 | 91.4 | 23 / 35 | 5771 |
| 6 | 1 | 70.1 | 87.3 | 21 / 35 | 6002 |
| 7 | 1 | 71.8 | 94.0 | 26 / 35 | 6142 |
| 8 | 1 | 71.1 | 91.1 | 23 / 35 | 6148 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| wompi.Wallaby 5.1 | 116 | 93% |
| maribo.mini.MiniQuester 0.1 | 50 | 98% |
| ara.Shera 0.88 | 45 | 69% |
| dsw.StaticD 1.0 | 3 | 100% |
| stelo.MirrorMicro 1.0 | 1 | 100% |
| maribo.IotaCT 1.1 | 1 | 100% |
| de.simpleworks.robocode.bots.swiBot 1.1 | 1 | 100% |

Hadur died in 86 of 280 rounds, at a mean tick of 940. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| ara.Shera 0.88 | 37 | 43% | 74 |
| wompi.Wallaby 5.1 | 29 | 34% | 112 |
| maribo.mini.MiniQuester 0.1 | 10 | 12% | 52 |
| amz.NanoClone 1.41 | 5 | 6% | 9 |
| dsw.StaticD 1.0 | 2 | 2% | 17 |
| stelo.MirrorMicro 1.0 | 1 | 1% | 4 |
| maribo.IotaCT 1.1 | 1 | 1% | 4 |
| de.simpleworks.robocode.bots.swiBot 1.1 | 1 | 1% | 3 |
| mme.NikeEnhanced 2.0 | 0 | 0% | 5 |

Posture (Hadur's M records, 267 rounds): 218395 melee ticks, 68365 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 63 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 63 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 1.

Targeting waves (267 rounds): 66896 sent, 60455 reached their opponent, 11360 virtual hits (18.8% of those reached).

## Melee bench: F43

hadur117.Hadur 3.26bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 223 over 8 battles (27.9 per battle, most in one battle 33). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.4 | 81.7 | 80 / 280 | 2.64 | 16.8% | 35706 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| jk.melee.Neuromancer 7.12 | 1.0 | 19.0% | 149 |
| hadur117.Hadur 3.26bb | 2.0 | 16.8% | 80 |
| dummy.micro.Sparrow 2.5 | 3.6 | 12.7% | 17 |
| brainfade.melee.Dusk 0.44 | 3.6 | 12.7% | 33 |
| wcsv.melee.EngineerMelee 0.1 | 5.0 | 10.6% | 1 |
| Krabb.akim2.Akim2 1.1b | 5.8 | 9.6% | 2 |
| jab.DiamondStealer 5 | 7.4 | 7.4% | 0 |
| mz.NanoGod 2.02 | 7.6 | 7.4% | 0 |
| cvt.Firsty 1.0 | 9.0 | 3.3% | 0 |
| sample.SittingDuck 1.0 | 10.0 | 0.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 66.2 | 79.4 | 8 / 35 | 4301 |
| 2 | 2 | 68.2 | 82.5 | 11 / 35 | 4752 |
| 3 | 2 | 66.4 | 79.7 | 7 / 35 | 4550 |
| 4 | 2 | 67.8 | 81.6 | 14 / 35 | 4503 |
| 5 | 2 | 67.8 | 84.1 | 12 / 35 | 4242 |
| 6 | 2 | 68.5 | 85.4 | 10 / 35 | 4714 |
| 7 | 2 | 66.7 | 81.6 | 8 / 35 | 4210 |
| 8 | 2 | 67.2 | 79.7 | 10 / 35 | 4434 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| jk.melee.Neuromancer 7.12 | 90 | 30% |
| brainfade.melee.Dusk 0.44 | 36 | 72% |
| dummy.micro.Sparrow 2.5 | 18 | 72% |
| wcsv.melee.EngineerMelee 0.1 | 10 | 100% |
| Krabb.akim2.Akim2 1.1b | 3 | 67% |
| jab.DiamondStealer 5 | 2 | 100% |

Hadur died in 201 of 280 rounds, at a mean tick of 1401. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| jk.melee.Neuromancer 7.12 | 101 | 50% | 130 |
| brainfade.melee.Dusk 0.44 | 36 | 18% | 58 |
| wcsv.melee.EngineerMelee 0.1 | 26 | 13% | 32 |
| dummy.micro.Sparrow 2.5 | 20 | 10% | 34 |
| mz.NanoGod 2.02 | 8 | 4% | 11 |
| jab.DiamondStealer 5 | 4 | 2% | 5 |
| Krabb.akim2.Akim2 1.1b | 3 | 1% | 8 |
| cvt.Firsty 1.0 | 2 | 1% | 2 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 268 rounds): 197620 melee ticks, 186645 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 34 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (268 rounds): longest scan gap while four or more were alive 34 ticks (268 rounds over 8); rounds whose longest gap at any count was over 8: 268; robots dropped as dead without a death event: 0.

Targeting waves (268 rounds): 62676 sent, 55796 reached their opponent, 8754 virtual hits (15.7% of those reached).

## Melee bench: F44

hadur117.Hadur 3.26bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 211 over 8 battles (26.4 per battle, most in one battle 34). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.6 | 95.1 | 220 / 280 | 1.44 | 22.0% | 50745 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26bb | 1.0 | 22.0% | 220 |
| stelo.Liblix 0.3.1 | 2.1 | 15.3% | 41 |
| tzu.TheArtOfWar 1.2 | 2.9 | 13.7% | 12 |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 4.3 | 9.4% | 2 |
| jwirde.Gort 2.0 | 4.8 | 9.1% | 4 |
| stf.PanzerGeneral 0.1 | 6.6 | 7.3% | 1 |
| wompi.Quokka 1.6 | 7.1 | 7.1% | 1 |
| disan.Chair 2.2.0 | 7.3 | 6.9% | 0 |
| sample.Crazy 1.0 | 9.4 | 4.8% | 0 |
| amk.jointstrike.JointStrike 0.2 | 9.6 | 4.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.1 | 96.2 | 30 / 35 | 6453 |
| 2 | 1 | 71.3 | 92.1 | 21 / 35 | 6140 |
| 3 | 1 | 72.9 | 95.6 | 27 / 35 | 6366 |
| 4 | 1 | 72.1 | 94.3 | 29 / 35 | 6016 |
| 5 | 1 | 73.2 | 96.2 | 27 / 35 | 6725 |
| 6 | 1 | 71.7 | 93.3 | 24 / 35 | 6014 |
| 7 | 1 | 72.8 | 94.3 | 29 / 35 | 6278 |
| 8 | 1 | 74.0 | 98.7 | 33 / 35 | 6753 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| stelo.Liblix 0.3.1 | 128 | 87% |
| tzu.TheArtOfWar 1.2 | 84 | 93% |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 13 | 100% |
| jwirde.Gort 2.0 | 12 | 83% |
| stf.PanzerGeneral 0.1 | 4 | 100% |
| disan.Chair 2.2.0 | 3 | 100% |
| wompi.Quokka 1.6 | 1 | 100% |

Hadur died in 60 of 280 rounds, at a mean tick of 928. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| stelo.Liblix 0.3.1 | 29 | 48% | 141 |
| tzu.TheArtOfWar 1.2 | 16 | 27% | 68 |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 7 | 12% | 20 |
| jwirde.Gort 2.0 | 6 | 10% | 31 |
| wompi.Quokka 1.6 | 1 | 2% | 6 |
| stf.PanzerGeneral 0.1 | 1 | 2% | 5 |
| disan.Chair 2.2.0 | 0 | 0% | 6 |
| amk.jointstrike.JointStrike 0.2 | 0 | 0% | 2 |
| sample.Crazy 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 264 rounds): 199921 melee ticks, 71756 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 39 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 39 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 66833 sent, 60469 reached their opponent, 11929 virtual hits (19.7% of those reached).

## Melee bench: F45

hadur117.Hadur 3.26bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 244 over 8 battles (30.5 per battle, most in one battle 37). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.9 | 88.4 | 147 / 280 | 2.04 | 19.9% | 45338 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26bb | 1.0 | 19.9% | 147 |
| jje.BagPuss 1.2 | 2.6 | 12.4% | 14 |
| eem.IWillFireNoBullet v2.8 | 3.3 | 11.6% | 89 |
| sul.Lunar 1.1 | 4.1 | 11.1% | 20 |
| myl.nano.Graviton 1.10 | 4.1 | 10.7% | 4 |
| hvilela.HVilela 0.9 | 6.6 | 9.0% | 1 |
| fm.claire 1.7 | 6.9 | 8.7% | 1 |
| pez.mini.ChironexFleckeri 0.5 | 7.4 | 8.0% | 2 |
| wit.Deep7 2.0 | 9.1 | 4.8% | 2 |
| abud.ThirdRobo 1.0 | 9.9 | 3.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.3 | 90.8 | 19 / 35 | 5846 |
| 2 | 1 | 69.7 | 86.7 | 17 / 35 | 5738 |
| 3 | 1 | 70.9 | 90.5 | 21 / 35 | 5918 |
| 4 | 1 | 70.5 | 89.2 | 19 / 35 | 5884 |
| 5 | 1 | 69.4 | 88.3 | 21 / 35 | 5091 |
| 6 | 1 | 68.7 | 84.4 | 16 / 35 | 5536 |
| 7 | 1 | 70.3 | 89.5 | 18 / 35 | 5711 |
| 8 | 1 | 69.4 | 87.9 | 16 / 35 | 5614 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.IWillFireNoBullet v2.8 | 82 | 43% |
| sul.Lunar 1.1 | 43 | 86% |
| jje.BagPuss 1.2 | 43 | 79% |
| pez.mini.ChironexFleckeri 0.5 | 15 | 93% |
| myl.nano.Graviton 1.10 | 14 | 93% |
| fm.claire 1.7 | 6 | 83% |
| hvilela.HVilela 0.9 | 6 | 83% |
| wit.Deep7 2.0 | 3 | 100% |
| abud.ThirdRobo 1.0 | 1 | 100% |

Hadur died in 135 of 280 rounds, at a mean tick of 1574. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.IWillFireNoBullet v2.8 | 53 | 39% | 0 |
| jje.BagPuss 1.2 | 24 | 18% | 93 |
| sul.Lunar 1.1 | 18 | 13% | 71 |
| myl.nano.Graviton 1.10 | 13 | 10% | 34 |
| pez.mini.ChironexFleckeri 0.5 | 10 | 7% | 25 |
| hvilela.HVilela 0.9 | 8 | 6% | 22 |
| fm.claire 1.7 | 7 | 5% | 23 |
| wit.Deep7 2.0 | 1 | 1% | 6 |
| abud.ThirdRobo 1.0 | 1 | 1% | 3 |

Posture (Hadur's M records, 267 rounds): 266112 melee ticks, 119502 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 49 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 49 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 77785 sent, 71317 reached their opponent, 9675 virtual hits (13.6% of those reached).

## Melee bench: F46

hadur117.Hadur 3.26bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 149 over 8 battles (18.6 per battle, most in one battle 27). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.8 | 85.3 | 105 / 280 | 2.33 | 17.1% | 34071 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| rsalesc.melee.Medina 0.4.5 | 1.8 | 16.8% | 91 |
| hadur117.Hadur 3.26bb | 1.8 | 17.1% | 105 |
| kc.mini.Mirage 0.2 | 2.5 | 16.8% | 69 |
| mz.MicroSheep 1.0 | 4.8 | 9.9% | 3 |
| cx.Princess 1.0 | 4.9 | 9.7% | 10 |
| sadoner.killer 0.2 | 5.4 | 9.2% | 0 |
| arthord.NanoSatanMelee Beta | 7.1 | 7.1% | 2 |
| jeremyreeder.collective.Prophet 5 | 8.0 | 5.7% | 0 |
| kurios.DOSexe .9a | 8.9 | 4.8% | 0 |
| mbro.Detektor3 0.1.1 | 10.0 | 2.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 3 | 65.9 | 83.2 | 10 / 35 | 4003 |
| 2 | 3 | 63.6 | 76.8 | 10 / 35 | 3701 |
| 3 | 1 | 67.1 | 87.6 | 12 / 35 | 4287 |
| 4 | 1 | 67.6 | 85.7 | 17 / 35 | 4552 |
| 5 | 1 | 67.5 | 87.3 | 11 / 35 | 4375 |
| 6 | 1 | 70.3 | 93.0 | 23 / 35 | 4829 |
| 7 | 2 | 66.1 | 83.5 | 11 / 35 | 4128 |
| 8 | 2 | 66.7 | 85.1 | 11 / 35 | 4196 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kc.mini.Mirage 0.2 | 90 | 71% |
| rsalesc.melee.Medina 0.4.5 | 57 | 47% |
| cx.Princess 1.0 | 12 | 67% |
| mz.MicroSheep 1.0 | 4 | 75% |
| arthord.NanoSatanMelee Beta | 3 | 33% |
| sadoner.killer 0.2 | 2 | 100% |

Hadur died in 175 of 280 rounds, at a mean tick of 982. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kc.mini.Mirage 0.2 | 71 | 41% | 128 |
| rsalesc.melee.Medina 0.4.5 | 67 | 38% | 96 |
| sadoner.killer 0.2 | 12 | 7% | 15 |
| cx.Princess 1.0 | 10 | 6% | 16 |
| mz.MicroSheep 1.0 | 8 | 5% | 15 |
| arthord.NanoSatanMelee Beta | 5 | 3% | 6 |
| jeremyreeder.collective.Prophet 5 | 1 | 1% | 2 |
| kurios.DOSexe .9a | 1 | 1% | 1 |

Posture (Hadur's M records, 268 rounds): 203336 melee ticks, 92781 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 58 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (268 rounds): longest scan gap while four or more were alive 58 ticks (268 rounds over 8); rounds whose longest gap at any count was over 8: 268; robots dropped as dead without a death event: 0.

Targeting waves (268 rounds): 57961 sent, 51233 reached their opponent, 7277 virtual hits (14.2% of those reached).

