# Bench suite: melee-census-317.txt

## Melee bench: F01

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 353 over 8 battles (44.1 per battle, most in one battle 52). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.7 | 90.0 | 150 / 280 | 1.90 | 19.2% | 45142 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.1 | 19.2% | 150 |
| voidious.Diamond 1.8.28 | 1.9 | 18.4% | 108 |
| sgp.JollyNinja 3.53 | 3.3 | 11.7% | 17 |
| simonton.nano.WeekendObsession_Melee 1.0 | 4.3 | 10.9% | 1 |
| mz.MicroGodMelee 1 | 5.3 | 9.9% | 4 |
| lorneswork.Predator 1.0 | 5.4 | 9.6% | 2 |
| adt.Ar2 1.0 | 6.9 | 7.6% | 0 |
| kawigi.sbf.FloodSonnet 0.9 | 8.1 | 5.4% | 0 |
| skm.butterfly 1.0 | 8.9 | 4.5% | 0 |
| mym.EdgeStalker 1.0 | 10.0 | 2.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.5 | 91.4 | 17 / 35 | 5355 |
| 2 | 1 | 71.2 | 94.0 | 25 / 35 | 5982 |
| 3 | 1 | 69.3 | 87.9 | 17 / 35 | 5670 |
| 4 | 1 | 69.7 | 89.8 | 20 / 35 | 5401 |
| 5 | 1 | 69.6 | 89.2 | 19 / 35 | 5448 |
| 6 | 1 | 70.6 | 93.3 | 19 / 35 | 6065 |
| 7 | 1 | 69.7 | 91.1 | 17 / 35 | 5781 |
| 8 | 2 | 67.8 | 83.2 | 16 / 35 | 5440 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| voidious.Diamond 1.8.28 | 156 | 59% |
| sgp.JollyNinja 3.53 | 38 | 76% |
| mz.MicroGodMelee 1 | 13 | 85% |
| simonton.nano.WeekendObsession_Melee 1.0 | 9 | 100% |
| lorneswork.Predator 1.0 | 7 | 100% |
| kawigi.sbf.FloodSonnet 0.9 | 1 | 100% |
| mym.EdgeStalker 1.0 | 1 | 100% |

Hadur died in 132 of 280 rounds, at a mean tick of 1238. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| voidious.Diamond 1.8.28 | 80 | 61% | 183 |
| sgp.JollyNinja 3.53 | 21 | 16% | 35 |
| lorneswork.Predator 1.0 | 9 | 7% | 15 |
| mz.MicroGodMelee 1 | 8 | 6% | 21 |
| simonton.nano.WeekendObsession_Melee 1.0 | 7 | 5% | 16 |
| adt.Ar2 1.0 | 4 | 3% | 4 |
| skm.butterfly 1.0 | 1 | 1% | 2 |
| kawigi.sbf.FloodSonnet 0.9 | 0 | 0% | 4 |
2 death(s) with no robot to name.

Posture (Hadur's M records, 264 rounds): 182859 melee ticks, 297036 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 72 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 72 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 57103 sent, 50607 reached their opponent, 9502 virtual hits (18.8% of those reached).

## Melee bench: F02

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 394 over 8 battles (49.3 per battle, most in one battle 56). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.3 | 89.6 | 180 / 280 | 1.94 | 19.9% | 42846 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 19.9% | 180 |
| pulsar.PulsarMax 0.8.9 | 2.3 | 14.5% | 55 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 2.9 | 13.3% | 18 |
| lrem.micro.SpikeSoldier 0.4 | 4.3 | 11.3% | 1 |
| com.cohesiva.robocode.ManOwaR 1.0 | 4.9 | 9.9% | 5 |
| fnc.bandit.Bandit 5.2.0 | 6.4 | 8.4% | 0 |
| Noran.BitchingElk 0.054 | 6.8 | 7.6% | 11 |
| sch.Simone 0.3d | 7.6 | 7.2% | 9 |
| stelo.PatternRobot 1.0 | 9.3 | 4.6% | 1 |
| fullsail.SweetTea 1.1 | 9.8 | 3.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.3 | 92.1 | 23 / 35 | 5716 |
| 2 | 1 | 69.6 | 88.9 | 21 / 35 | 5235 |
| 3 | 1 | 69.3 | 87.0 | 23 / 35 | 4899 |
| 4 | 1 | 70.6 | 90.8 | 24 / 35 | 5183 |
| 5 | 1 | 70.7 | 90.2 | 21 / 35 | 5672 |
| 6 | 1 | 70.7 | 89.5 | 24 / 35 | 5678 |
| 7 | 1 | 69.1 | 86.3 | 20 / 35 | 5179 |
| 8 | 1 | 70.8 | 91.7 | 24 / 35 | 5284 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| pulsar.PulsarMax 0.8.9 | 86 | 71% |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 56 | 86% |
| Noran.BitchingElk 0.054 | 20 | 75% |
| lrem.micro.SpikeSoldier 0.4 | 19 | 95% |
| com.cohesiva.robocode.ManOwaR 1.0 | 17 | 94% |
| sch.Simone 0.3d | 17 | 71% |
| fnc.bandit.Bandit 5.2.0 | 8 | 100% |
| stelo.PatternRobot 1.0 | 1 | 100% |

Hadur died in 101 of 280 rounds, at a mean tick of 962. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pulsar.PulsarMax 0.8.9 | 36 | 36% | 87 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 17 | 17% | 79 |
| lrem.micro.SpikeSoldier 0.4 | 16 | 16% | 25 |
| Noran.BitchingElk 0.054 | 9 | 9% | 26 |
| com.cohesiva.robocode.ManOwaR 1.0 | 6 | 6% | 29 |
| sch.Simone 0.3d | 6 | 6% | 15 |
| fnc.bandit.Bandit 5.2.0 | 6 | 6% | 12 |
| stelo.PatternRobot 1.0 | 5 | 5% | 5 |
| fullsail.SweetTea 1.1 | 0 | 0% | 2 |

Posture (Hadur's M records, 267 rounds): 221531 melee ticks, 69343 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 34 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 34 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 76555 sent, 70127 reached their opponent, 11122 virtual hits (15.9% of those reached).

## Melee bench: F03

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 277 over 8 battles (34.6 per battle, most in one battle 39). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.0 | 94.3 | 237 / 280 | 1.51 | 21.5% | 53942 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 21.5% | 237 |
| radnor.DoctorBob 1.42 | 2.3 | 13.7% | 11 |
| kawigi.nano.Lib 1.0 | 3.3 | 12.8% | 7 |
| vuen.Cake 2.51 | 3.5 | 12.6% | 20 |
| urdos.URDOS 1.3 | 5.0 | 9.7% | 4 |
| adt.Ar1 2.1 | 6.1 | 7.3% | 1 |
| ghent.ArthurPanzergon 1.0.0 | 7.5 | 6.2% | 0 |
| oa.weak.FlyMk1 0.1 | 7.6 | 6.3% | 0 |
| de.simpleworks.robocode.bots.swiBot 1.0 | 8.8 | 5.3% | 0 |
| bwbaugh.nano.Tirunculus 0.0.0a | 10.0 | 4.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.2 | 91.4 | 29 / 35 | 6672 |
| 2 | 1 | 72.5 | 95.2 | 32 / 35 | 6887 |
| 3 | 1 | 73.8 | 98.7 | 33 / 35 | 7297 |
| 4 | 1 | 71.6 | 92.7 | 31 / 35 | 6616 |
| 5 | 1 | 72.2 | 95.2 | 29 / 35 | 6598 |
| 6 | 1 | 71.6 | 95.6 | 27 / 35 | 6491 |
| 7 | 1 | 72.3 | 93.7 | 31 / 35 | 6878 |
| 8 | 1 | 71.1 | 91.7 | 25 / 35 | 6503 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| vuen.Cake 2.51 | 97 | 93% |
| radnor.DoctorBob 1.42 | 79 | 99% |
| kawigi.nano.Lib 1.0 | 59 | 98% |
| oa.weak.FlyMk1 0.1 | 7 | 100% |
| urdos.URDOS 1.3 | 4 | 50% |
| adt.Ar1 2.1 | 1 | 100% |
| de.simpleworks.robocode.bots.swiBot 1.0 | 1 | 100% |

Hadur died in 43 of 280 rounds, at a mean tick of 657. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| radnor.DoctorBob 1.42 | 12 | 28% | 93 |
| kawigi.nano.Lib 1.0 | 10 | 23% | 44 |
| vuen.Cake 2.51 | 8 | 19% | 95 |
| urdos.URDOS 1.3 | 6 | 14% | 13 |
| bwbaugh.nano.Tirunculus 0.0.0a | 4 | 9% | 10 |
| ghent.ArthurPanzergon 1.0.0 | 2 | 5% | 5 |
| oa.weak.FlyMk1 0.1 | 1 | 2% | 9 |
| de.simpleworks.robocode.bots.swiBot 1.0 | 0 | 0% | 3 |
| adt.Ar1 2.1 | 0 | 0% | 2 |

Posture (Hadur's M records, 267 rounds): 167588 melee ticks, 58654 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 35 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 35 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 49701 sent, 43259 reached their opponent, 10440 virtual hits (24.1% of those reached).

## Melee bench: F04

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 244 over 8 battles (30.5 per battle, most in one battle 38). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.3 | 86.5 | 71 / 280 | 2.21 | 18.4% | 47517 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 22.0% | 192 |
| hadur117.Hadur 3.27bb | 2.0 | 18.4% | 71 |
| apc.LeeroyJenkins2 1.0 | 3.0 | 13.1% | 12 |
| TNT.TNT 0.99.1 | 4.1 | 10.8% | 4 |
| josago.Jorgito 0.16 | 4.9 | 9.4% | 1 |
| css.Delitioner 0.11 | 6.1 | 7.7% | 0 |
| rampancy.Durandal 2.1d | 7.3 | 5.8% | 0 |
| tj.zombie1n 1.0.1 | 7.6 | 6.0% | 0 |
| sp.Nanos.Ember 1.1 | 9.5 | 3.3% | 0 |
| spin.Bugstard 0.012b | 9.5 | 3.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 69.5 | 86.3 | 12 / 35 | 5983 |
| 2 | 2 | 70.2 | 88.6 | 12 / 35 | 6250 |
| 3 | 2 | 69.7 | 87.3 | 8 / 35 | 6229 |
| 4 | 2 | 68.4 | 86.0 | 6 / 35 | 5601 |
| 5 | 2 | 68.5 | 84.4 | 7 / 35 | 5575 |
| 6 | 2 | 69.7 | 87.3 | 10 / 35 | 5932 |
| 7 | 2 | 69.6 | 87.3 | 9 / 35 | 5942 |
| 8 | 2 | 68.9 | 85.1 | 7 / 35 | 6005 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 183 | 27% |
| apc.LeeroyJenkins2 1.0 | 10 | 80% |
| TNT.TNT 0.99.1 | 8 | 75% |
| josago.Jorgito 0.16 | 6 | 100% |
| css.Delitioner 0.11 | 2 | 100% |

Hadur died in 209 of 280 rounds, at a mean tick of 2102. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 151 | 72% | 198 |
| apc.LeeroyJenkins2 1.0 | 23 | 11% | 31 |
| josago.Jorgito 0.16 | 16 | 8% | 22 |
| TNT.TNT 0.99.1 | 13 | 6% | 21 |
| css.Delitioner 0.11 | 3 | 1% | 5 |
| rampancy.Durandal 2.1d | 2 | 1% | 2 |
| spin.Bugstard 0.012b | 1 | 0% | 1 |

Posture (Hadur's M records, 266 rounds): 248082 melee ticks, 383349 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 105 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 105 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 74163 sent, 67682 reached their opponent, 9626 virtual hits (14.2% of those reached).

## Melee bench: F05

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 293 over 8 battles (36.6 per battle, most in one battle 46). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.4 | 81.9 | 75 / 280 | 2.63 | 16.6% | 36521 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| cb.fire.Firestarter 2.0f | 1.6 | 17.7% | 128 |
| justin.DemonicRage 3.4 | 2.0 | 16.5% | 62 |
| hadur117.Hadur 3.27bb | 2.4 | 16.6% | 75 |
| wompi.Numbat 2.1 | 4.0 | 12.1% | 7 |
| axeBots.HataMoto 3.09 | 5.5 | 8.7% | 7 |
| ms.Ares 0.19 | 5.5 | 9.1% | 2 |
| supersample.SuperBoxBot 1.0 | 7.4 | 5.7% | 0 |
| davidalves.net.DuelistMicroMelee 1.4 | 7.9 | 5.4% | 0 |
| GarmBox.Oranges 1.0 | 9.4 | 4.1% | 0 |
| Queens_teamrobot.UltraRazor 1.0 | 9.4 | 4.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 66.7 | 84.4 | 8 / 35 | 4546 |
| 2 | 3 | 65.1 | 77.8 | 7 / 35 | 4593 |
| 3 | 3 | 65.5 | 80.3 | 7 / 35 | 4442 |
| 4 | 1 | 67.4 | 83.8 | 12 / 35 | 4726 |
| 5 | 2 | 66.1 | 80.3 | 11 / 35 | 4578 |
| 6 | 3 | 65.2 | 80.6 | 7 / 35 | 4263 |
| 7 | 2 | 67.8 | 85.4 | 11 / 35 | 4879 |
| 8 | 3 | 67.2 | 82.9 | 12 / 35 | 4494 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| cb.fire.Firestarter 2.0f | 61 | 25% |
| justin.DemonicRage 3.4 | 54 | 63% |
| wompi.Numbat 2.1 | 20 | 85% |
| axeBots.HataMoto 3.09 | 8 | 63% |
| ms.Ares 0.19 | 4 | 50% |
| Queens_teamrobot.UltraRazor 1.0 | 2 | 100% |

Hadur died in 207 of 280 rounds, at a mean tick of 1132. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| cb.fire.Firestarter 2.0f | 83 | 40% | 102 |
| justin.DemonicRage 3.4 | 63 | 30% | 96 |
| wompi.Numbat 2.1 | 32 | 15% | 46 |
| axeBots.HataMoto 3.09 | 12 | 6% | 16 |
| ms.Ares 0.19 | 9 | 4% | 11 |
| davidalves.net.DuelistMicroMelee 1.4 | 3 | 1% | 4 |
| supersample.SuperBoxBot 1.0 | 3 | 1% | 3 |
| Queens_teamrobot.UltraRazor 1.0 | 1 | 0% | 2 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 267 rounds): 206841 melee ticks, 109744 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 74 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 74 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 61742 sent, 54921 reached their opponent, 8747 virtual hits (15.9% of those reached).

## Melee bench: F06

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 280 over 8 battles (35.0 per battle, most in one battle 49). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.4 | 91.7 | 204 / 280 | 1.75 | 20.7% | 46376 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 20.7% | 204 |
| jekl.StoneGhost 0.7 | 2.1 | 14.9% | 31 |
| origin.SleepSiphon 1.7b | 3.0 | 13.3% | 30 |
| pe.minimelee.SandboxMiniMelee 1.1 | 4.3 | 11.5% | 12 |
| mld.Wisdom 1.0 | 4.8 | 10.6% | 3 |
| gg.Wolverine 2.0 | 6.0 | 8.3% | 0 |
| ers.nano.hawk.HawkLA 3.0m | 7.8 | 6.3% | 1 |
| DBall.NUKE 0.1 | 8.0 | 6.0% | 1 |
| spinnercat.Omen 1.0 | 8.1 | 5.9% | 0 |
| sample.Fire 1.0 | 10.0 | 2.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.9 | 94.0 | 28 / 35 | 6611 |
| 2 | 1 | 72.2 | 95.2 | 29 / 35 | 5880 |
| 3 | 1 | 72.1 | 93.3 | 26 / 35 | 6150 |
| 4 | 1 | 71.5 | 91.1 | 26 / 35 | 5791 |
| 5 | 1 | 69.7 | 87.9 | 21 / 35 | 5347 |
| 6 | 1 | 70.7 | 90.5 | 25 / 35 | 5321 |
| 7 | 1 | 71.7 | 93.0 | 26 / 35 | 5842 |
| 8 | 1 | 70.2 | 88.3 | 23 / 35 | 5434 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| jekl.StoneGhost 0.7 | 88 | 91% |
| origin.SleepSiphon 1.7b | 67 | 94% |
| pe.minimelee.SandboxMiniMelee 1.1 | 37 | 97% |
| gg.Wolverine 2.0 | 13 | 100% |
| ers.nano.hawk.HawkLA 3.0m | 6 | 83% |
| mld.Wisdom 1.0 | 6 | 83% |
| DBall.NUKE 0.1 | 2 | 100% |

Hadur died in 77 of 280 rounds, at a mean tick of 819. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| jekl.StoneGhost 0.7 | 31 | 40% | 97 |
| origin.SleepSiphon 1.7b | 20 | 26% | 86 |
| pe.minimelee.SandboxMiniMelee 1.1 | 8 | 10% | 39 |
| mld.Wisdom 1.0 | 8 | 10% | 19 |
| gg.Wolverine 2.0 | 6 | 8% | 15 |
| ers.nano.hawk.HawkLA 3.0m | 2 | 3% | 12 |
| spinnercat.Omen 1.0 | 1 | 1% | 4 |
| DBall.NUKE 0.1 | 0 | 0% | 5 |
| sample.Fire 1.0 | 0 | 0% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 265 rounds): 191418 melee ticks, 60033 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 37 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 27 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 1.

Targeting waves (265 rounds): 58414 sent, 52043 reached their opponent, 10869 virtual hits (20.9% of those reached).

## Melee bench: F07

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 228 over 8 battles (28.5 per battle, most in one battle 36). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.7 | 95.1 | 198 / 280 | 1.44 | 22.0% | 55924 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 22.0% | 198 |
| rsalesc.melee.Monk 0.3.6c | 2.4 | 16.4% | 36 |
| rtk.Tachikoma 1.0 | 2.6 | 16.0% | 27 |
| oog.melee.CapuletDroid 1.1 | 4.3 | 11.0% | 9 |
| franzor.Lizt 1.3.1 | 4.8 | 10.6% | 11 |
| lrem.micro.MoggFanatic 0.2 | 6.4 | 7.9% | 0 |
| exauge.GateKeeper 1.1.121g | 6.6 | 7.6% | 0 |
| skm.PateranBotlock2 1.0 | 8.0 | 4.7% | 0 |
| sample.Target 1.0 | 9.4 | 1.9% | 0 |
| drd.Dreadknoght 0.9 | 9.6 | 1.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.5 | 96.2 | 28 / 35 | 7410 |
| 2 | 1 | 74.6 | 97.8 | 29 / 35 | 7163 |
| 3 | 1 | 74.3 | 96.5 | 25 / 35 | 7387 |
| 4 | 1 | 73.0 | 94.0 | 22 / 35 | 6540 |
| 5 | 1 | 72.7 | 93.3 | 22 / 35 | 6503 |
| 6 | 1 | 73.0 | 93.0 | 22 / 35 | 6884 |
| 7 | 1 | 73.8 | 94.3 | 23 / 35 | 7116 |
| 8 | 1 | 73.8 | 95.9 | 27 / 35 | 6921 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rtk.Tachikoma 1.0 | 122 | 84% |
| rsalesc.melee.Monk 0.3.6c | 68 | 62% |
| franzor.Lizt 1.3.1 | 34 | 76% |
| oog.melee.CapuletDroid 1.1 | 29 | 93% |
| exauge.GateKeeper 1.1.121g | 1 | 100% |

Hadur died in 82 of 280 rounds, at a mean tick of 1403. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rsalesc.melee.Monk 0.3.6c | 34 | 41% | 103 |
| rtk.Tachikoma 1.0 | 31 | 38% | 126 |
| franzor.Lizt 1.3.1 | 9 | 11% | 3 |
| oog.melee.CapuletDroid 1.1 | 6 | 7% | 33 |
| exauge.GateKeeper 1.1.121g | 1 | 1% | 7 |
| lrem.micro.MoggFanatic 0.2 | 1 | 1% | 1 |
| skm.PateranBotlock2 1.0 | 0 | 0% | 3 |
| drd.Dreadknoght 0.9 | 0 | 0% | 1 |

Posture (Hadur's M records, 266 rounds): 245066 melee ticks, 160894 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 41 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 34 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 70734 sent, 64278 reached their opponent, 12145 virtual hits (18.9% of those reached).

## Melee bench: F08

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 479 over 8 battles (59.9 per battle, most in one battle 69). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.7 | 92.9 | 203 / 280 | 1.64 | 20.6% | 43182 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 20.6% | 203 |
| shrub.Vapour v159 | 2.4 | 12.8% | 25 |
| tm.Yuugao 1.0 | 2.8 | 12.7% | 24 |
| Krabb.sliNk.Garm 0.9u | 4.0 | 11.2% | 15 |
| com.spp.robocode.MostlyHarmless 010 | 5.3 | 9.5% | 4 |
| m3thos.Eva00 1.1 | 5.9 | 8.9% | 3 |
| jwst.DAD.DarkAndDarker 1.1 | 6.8 | 7.9% | 5 |
| qualidafial.MajorDick 1.0.1 | 8.0 | 6.4% | 0 |
| zyx.nano.BacillusComma 1.0 | 9.4 | 5.0% | 1 |
| SHAM.WOW 1.4 | 9.6 | 5.1% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.3 | 88.3 | 23 / 35 | 5122 |
| 2 | 1 | 72.3 | 98.1 | 32 / 35 | 5648 |
| 3 | 1 | 70.2 | 92.1 | 21 / 35 | 5303 |
| 4 | 1 | 70.5 | 93.7 | 24 / 35 | 5175 |
| 5 | 1 | 71.3 | 94.6 | 27 / 35 | 5659 |
| 6 | 1 | 69.8 | 91.1 | 26 / 35 | 5131 |
| 7 | 1 | 71.4 | 95.6 | 29 / 35 | 5390 |
| 8 | 1 | 70.4 | 89.5 | 21 / 35 | 5754 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| tm.Yuugao 1.0 | 62 | 89% |
| shrub.Vapour v159 | 60 | 83% |
| Krabb.sliNk.Garm 0.9u | 39 | 82% |
| com.spp.robocode.MostlyHarmless 010 | 31 | 97% |
| jwst.DAD.DarkAndDarker 1.1 | 17 | 82% |
| m3thos.Eva00 1.1 | 17 | 88% |
| qualidafial.MajorDick 1.0.1 | 4 | 100% |
| SHAM.WOW 1.4 | 3 | 100% |
| zyx.nano.BacillusComma 1.0 | 1 | 0% |

Hadur died in 78 of 280 rounds, at a mean tick of 838. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| shrub.Vapour v159 | 25 | 32% | 75 |
| Krabb.sliNk.Garm 0.9u | 19 | 24% | 51 |
| tm.Yuugao 1.0 | 11 | 14% | 68 |
| com.spp.robocode.MostlyHarmless 010 | 10 | 13% | 37 |
| jwst.DAD.DarkAndDarker 1.1 | 6 | 8% | 22 |
| m3thos.Eva00 1.1 | 4 | 5% | 18 |
| zyx.nano.BacillusComma 1.0 | 2 | 3% | 2 |
| SHAM.WOW 1.4 | 1 | 1% | 5 |
| qualidafial.MajorDick 1.0.1 | 0 | 0% | 2 |

Posture (Hadur's M records, 264 rounds): 193745 melee ticks, 63194 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 48 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 48 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 62171 sent, 55526 reached their opponent, 9699 virtual hits (17.5% of those reached).

## Melee bench: F09

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 310 over 8 battles (38.8 per battle, most in one battle 45). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 64.8 | 78.2 | 96 / 280 | 2.96 | 16.0% | 30324 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| positive.Portia 1.26e | 1.3 | 17.1% | 114 |
| hadur117.Hadur 3.27bb | 1.9 | 16.0% | 96 |
| kc.micro.Figment 1.0 | 2.9 | 14.1% | 28 |
| pedersen.Grishnakh 1.0 | 4.5 | 10.5% | 20 |
| yagami.Tidus 0.11 | 4.8 | 10.6% | 5 |
| mc2.enemy.Original 0.9 | 5.8 | 9.4% | 13 |
| dft.Calliope 5.6 | 7.1 | 7.7% | 4 |
| step.nanoPri 1.0 | 8.4 | 5.6% | 0 |
| rdm.Dueler 0.4x | 9.1 | 4.4% | 0 |
| robar.nano.Assertive_Melee 0.2 | 9.4 | 4.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 3 | 63.0 | 74.0 | 8 / 35 | 3645 |
| 2 | 2 | 65.5 | 78.4 | 14 / 35 | 3965 |
| 3 | 1 | 65.2 | 79.4 | 13 / 35 | 3946 |
| 4 | 2 | 65.7 | 80.3 | 13 / 35 | 3817 |
| 5 | 2 | 63.6 | 76.2 | 9 / 35 | 3740 |
| 6 | 2 | 63.6 | 77.5 | 10 / 35 | 3345 |
| 7 | 2 | 64.3 | 76.5 | 12 / 35 | 3720 |
| 8 | 1 | 67.0 | 83.5 | 17 / 35 | 4146 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| positive.Portia 1.26e | 70 | 61% |
| kc.micro.Figment 1.0 | 36 | 78% |
| mc2.enemy.Original 0.9 | 14 | 86% |
| pedersen.Grishnakh 1.0 | 11 | 45% |
| yagami.Tidus 0.11 | 5 | 80% |
| dft.Calliope 5.6 | 3 | 100% |
| rdm.Dueler 0.4x | 1 | 100% |

Hadur died in 184 of 280 rounds, at a mean tick of 779. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| positive.Portia 1.26e | 59 | 32% | 104 |
| kc.micro.Figment 1.0 | 44 | 24% | 69 |
| mc2.enemy.Original 0.9 | 23 | 13% | 37 |
| pedersen.Grishnakh 1.0 | 20 | 11% | 24 |
| yagami.Tidus 0.11 | 14 | 8% | 17 |
| robar.nano.Assertive_Melee 0.2 | 11 | 6% | 11 |
| dft.Calliope 5.6 | 8 | 4% | 13 |
| step.nanoPri 1.0 | 3 | 2% | 3 |
| rdm.Dueler 0.4x | 2 | 1% | 2 |

Posture (Hadur's M records, 268 rounds): 194040 melee ticks, 72445 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 42 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (268 rounds): longest scan gap while four or more were alive 42 ticks (268 rounds over 8); rounds whose longest gap at any count was over 8: 268; robots dropped as dead without a death event: 1.

Targeting waves (268 rounds): 62324 sent, 56088 reached their opponent, 7823 virtual hits (13.9% of those reached).

## Melee bench: F10

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 374 over 8 battles (46.8 per battle, most in one battle 60). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.9 | 95.5 | 222 / 280 | 1.41 | 21.2% | 48770 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 21.2% | 222 |
| DTF.Kludgy 1.2b | 2.1 | 14.7% | 33 |
| ejb.Polaris 1.0.1 | 3.4 | 12.0% | 8 |
| ne.Chimera 1.2 | 3.5 | 12.8% | 9 |
| vStar.RAFzilla 2.15 | 5.4 | 10.0% | 3 |
| tvv.micro.Antares 1.1.1 | 5.6 | 9.7% | 3 |
| kurios.DOSexe .9b | 8.0 | 5.3% | 2 |
| Grystrion.RandomTrackerNOREV 1.0 | 8.3 | 5.0% | 0 |
| sam.Samspin 1.0 | 8.4 | 5.1% | 0 |
| donjezza.Muncho 1.0 | 9.4 | 4.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.4 | 99.7 | 34 / 35 | 6476 |
| 2 | 1 | 73.3 | 98.4 | 32 / 35 | 6390 |
| 3 | 1 | 70.9 | 92.4 | 28 / 35 | 5694 |
| 4 | 1 | 70.5 | 92.1 | 24 / 35 | 5850 |
| 5 | 1 | 71.6 | 95.6 | 26 / 35 | 6121 |
| 6 | 1 | 72.3 | 95.9 | 28 / 35 | 6336 |
| 7 | 1 | 71.9 | 95.2 | 24 / 35 | 6235 |
| 8 | 1 | 71.1 | 94.6 | 26 / 35 | 5668 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| DTF.Kludgy 1.2b | 105 | 84% |
| ejb.Polaris 1.0.1 | 54 | 94% |
| ne.Chimera 1.2 | 43 | 86% |
| vStar.RAFzilla 2.15 | 23 | 100% |
| tvv.micro.Antares 1.1.1 | 14 | 86% |
| kurios.DOSexe .9b | 7 | 71% |
| sam.Samspin 1.0 | 3 | 100% |
| donjezza.Muncho 1.0 | 2 | 100% |
| Grystrion.RandomTrackerNOREV 1.0 | 1 | 100% |

Hadur died in 60 of 280 rounds, at a mean tick of 923. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| DTF.Kludgy 1.2b | 26 | 43% | 110 |
| ne.Chimera 1.2 | 18 | 30% | 52 |
| ejb.Polaris 1.0.1 | 6 | 10% | 53 |
| tvv.micro.Antares 1.1.1 | 4 | 7% | 16 |
| kurios.DOSexe .9b | 3 | 5% | 14 |
| vStar.RAFzilla 2.15 | 1 | 2% | 23 |
| sam.Samspin 1.0 | 1 | 2% | 8 |
| Grystrion.RandomTrackerNOREV 1.0 | 1 | 2% | 2 |
| donjezza.Muncho 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 264 rounds): 187715 melee ticks, 80033 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 75 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 75 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 59991 sent, 53471 reached their opponent, 9438 virtual hits (17.7% of those reached).

## Melee bench: F11

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 328 over 8 battles (41.0 per battle, most in one battle 56). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.5 | 84.5 | 122 / 280 | 2.40 | 17.4% | 32908 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.3 | 17.4% | 122 |
| rz.Aleph 0.34 | 1.8 | 15.9% | 80 |
| cx.mini.Nimrod 0.55 | 3.4 | 12.5% | 30 |
| djc.DynaBot 0.1.1 | 3.8 | 11.0% | 20 |
| rdt199.Warlord 0.73 | 5.3 | 9.4% | 15 |
| br2.MobyDickBot 1.6 | 6.3 | 8.8% | 8 |
| uji.YellohFellah 1.0 | 7.0 | 8.1% | 6 |
| KiraNL.Chupacabra 0.4 | 7.5 | 7.2% | 0 |
| jeremyreeder.Vincent 2011.12.09 | 9.0 | 5.3% | 0 |
| stelo.MirrorNano 1.3 | 9.9 | 4.5% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 66.4 | 84.4 | 16 / 35 | 4079 |
| 2 | 1 | 69.4 | 90.2 | 20 / 35 | 4885 |
| 3 | 1 | 66.7 | 85.4 | 17 / 35 | 4173 |
| 4 | 2 | 65.7 | 85.1 | 11 / 35 | 3757 |
| 5 | 2 | 66.2 | 82.9 | 17 / 35 | 3956 |
| 6 | 1 | 65.0 | 79.4 | 12 / 35 | 3985 |
| 7 | 1 | 66.4 | 85.4 | 16 / 35 | 3936 |
| 8 | 1 | 66.1 | 83.2 | 13 / 35 | 4137 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rz.Aleph 0.34 | 89 | 65% |
| cx.mini.Nimrod 0.55 | 24 | 58% |
| djc.DynaBot 0.1.1 | 20 | 70% |
| rdt199.Warlord 0.73 | 19 | 79% |
| br2.MobyDickBot 1.6 | 14 | 86% |
| uji.YellohFellah 1.0 | 9 | 89% |
| jeremyreeder.Vincent 2011.12.09 | 1 | 100% |

Hadur died in 159 of 280 rounds, at a mean tick of 885. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rz.Aleph 0.34 | 60 | 38% | 117 |
| cx.mini.Nimrod 0.55 | 37 | 23% | 51 |
| rdt199.Warlord 0.73 | 19 | 12% | 33 |
| djc.DynaBot 0.1.1 | 18 | 11% | 29 |
| uji.YellohFellah 1.0 | 7 | 4% | 17 |
| br2.MobyDickBot 1.6 | 7 | 4% | 16 |
| jeremyreeder.Vincent 2011.12.09 | 4 | 3% | 6 |
| stelo.MirrorNano 1.3 | 4 | 3% | 5 |
| KiraNL.Chupacabra 0.4 | 3 | 2% | 6 |

Posture (Hadur's M records, 266 rounds): 203619 melee ticks, 65182 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 60 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 60 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 65605 sent, 58865 reached their opponent, 7733 virtual hits (13.1% of those reached).

## Melee bench: F12

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 323 over 8 battles (40.4 per battle, most in one battle 45). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.7 | 86.1 | 163 / 280 | 2.25 | 18.2% | 33044 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 18.2% | 163 |
| bts.wiki.RipCurl 0.9b | 2.4 | 13.8% | 37 |
| nat.PallasHawk 1.0 | 2.6 | 13.6% | 42 |
| darkcanuck.Leon 1.01 | 4.0 | 11.9% | 21 |
| brainfade.melee.Genghis 0.36 | 5.0 | 10.5% | 9 |
| jrm.Test0 1.0 | 6.3 | 8.1% | 2 |
| cs.sheldor.Talon 1.1 | 7.0 | 7.1% | 2 |
| jp.Perpy 16.0 | 8.0 | 6.3% | 1 |
| stuff.Vlad 0.1 | 8.8 | 5.8% | 2 |
| jaybot.bots.Oddball 4.0 | 10.0 | 4.8% | 2 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.4 | 89.5 | 26 / 35 | 4569 |
| 2 | 1 | 68.3 | 88.3 | 20 / 35 | 4149 |
| 3 | 1 | 67.9 | 88.3 | 19 / 35 | 4035 |
| 4 | 1 | 67.1 | 83.8 | 18 / 35 | 4167 |
| 5 | 1 | 66.8 | 81.0 | 19 / 35 | 4236 |
| 6 | 1 | 67.1 | 87.0 | 21 / 35 | 3692 |
| 7 | 1 | 67.6 | 86.0 | 19 / 35 | 4068 |
| 8 | 1 | 67.3 | 84.8 | 21 / 35 | 4128 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| bts.wiki.RipCurl 0.9b | 62 | 74% |
| nat.PallasHawk 1.0 | 61 | 72% |
| darkcanuck.Leon 1.01 | 53 | 87% |
| brainfade.melee.Genghis 0.36 | 18 | 94% |
| cs.sheldor.Talon 1.1 | 4 | 75% |
| stuff.Vlad 0.1 | 3 | 67% |
| jrm.Test0 1.0 | 3 | 100% |
| jaybot.bots.Oddball 4.0 | 2 | 100% |

Hadur died in 120 of 280 rounds, at a mean tick of 701. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| bts.wiki.RipCurl 0.9b | 38 | 32% | 65 |
| nat.PallasHawk 1.0 | 29 | 24% | 71 |
| brainfade.melee.Genghis 0.36 | 17 | 14% | 32 |
| darkcanuck.Leon 1.01 | 14 | 12% | 70 |
| jrm.Test0 1.0 | 9 | 8% | 14 |
| cs.sheldor.Talon 1.1 | 7 | 6% | 13 |
| jp.Perpy 16.0 | 4 | 3% | 6 |
| jaybot.bots.Oddball 4.0 | 1 | 1% | 5 |
| stuff.Vlad 0.1 | 1 | 1% | 3 |

Posture (Hadur's M records, 266 rounds): 169033 melee ticks, 53340 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 98 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 97 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 57061 sent, 50319 reached their opponent, 7946 virtual hits (15.8% of those reached).

## Melee bench: F13

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 286 over 8 battles (35.8 per battle, most in one battle 46). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.1 | 81.9 | 119 / 280 | 2.63 | 16.5% | 34567 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.5 | 16.5% | 119 |
| ags.Glacier 0.2.11 | 1.9 | 16.2% | 58 |
| mn.Combat 3.25.0 | 2.6 | 15.9% | 78 |
| gh.micro.Gruweltje 0.7 | 4.5 | 11.8% | 7 |
| shinh.Entangled 0.3 | 4.5 | 11.9% | 18 |
| apc.Colossus2 0.17 | 6.0 | 8.2% | 1 |
| stelo.Wang 1.0 | 7.1 | 7.0% | 1 |
| maribo.FollowFire 1 | 8.1 | 4.8% | 0 |
| ayk.WallHugger 1.0 | 8.8 | 4.7% | 0 |
| sample.Tracker 1.0 | 10.0 | 3.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 66.4 | 81.9 | 15 / 35 | 4335 |
| 2 | 1 | 65.7 | 81.9 | 16 / 35 | 4112 |
| 3 | 1 | 65.7 | 80.6 | 15 / 35 | 4353 |
| 4 | 1 | 66.6 | 84.1 | 17 / 35 | 4190 |
| 5 | 2 | 66.1 | 81.3 | 14 / 35 | 4560 |
| 6 | 1 | 68.1 | 86.7 | 17 / 35 | 4862 |
| 7 | 2 | 66.7 | 84.1 | 14 / 35 | 4141 |
| 8 | 3 | 63.6 | 74.9 | 11 / 35 | 4014 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| ags.Glacier 0.2.11 | 71 | 66% |
| mn.Combat 3.25.0 | 64 | 70% |
| shinh.Entangled 0.3 | 17 | 82% |
| gh.micro.Gruweltje 0.7 | 11 | 100% |
| apc.Colossus2 0.17 | 1 | 100% |
| stelo.Wang 1.0 | 1 | 100% |

Hadur died in 163 of 280 rounds, at a mean tick of 812. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| ags.Glacier 0.2.11 | 60 | 37% | 98 |
| mn.Combat 3.25.0 | 42 | 26% | 91 |
| shinh.Entangled 0.3 | 25 | 15% | 37 |
| gh.micro.Gruweltje 0.7 | 16 | 10% | 32 |
| maribo.FollowFire 1 | 7 | 4% | 7 |
| apc.Colossus2 0.17 | 5 | 3% | 7 |
| stelo.Wang 1.0 | 5 | 3% | 7 |
| ayk.WallHugger 1.0 | 1 | 1% | 1 |
2 death(s) with no robot to name.

Posture (Hadur's M records, 268 rounds): 192076 melee ticks, 79123 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 127 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (268 rounds): longest scan gap while four or more were alive 127 ticks (268 rounds over 8); rounds whose longest gap at any count was over 8: 268; robots dropped as dead without a death event: 0.

Targeting waves (268 rounds): 55280 sent, 48359 reached their opponent, 7349 virtual hits (15.2% of those reached).

## Melee bench: F14

hadur117.Hadur 3.27bb against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 318 over 8 battles (39.8 per battle, most in one battle 52). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.7 | 97.7 | 257 / 280 | 1.18 | 24.9% | 52085 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 24.9% | 257 |
| simonton.micro.Sprout 1.1.3 | 2.0 | 16.8% | 17 |
| sanyi.mikrobi.Roberto 1.0 | 3.5 | 11.2% | 1 |
| Lo_Ian.Gandalf_V4 4.0 | 4.4 | 10.5% | 0 |
| co.edu.usb.rc.LidisTron 1.0 | 5.3 | 10.0% | 1 |
| sheldor.micro.PointInLineRRAL 1.0 | 5.5 | 9.4% | 3 |
| dmh.robocode.robot.RedDwarf 0.4 | 6.4 | 9.0% | 0 |
| pa.Improved 1.0 | 8.0 | 6.6% | 1 |
| sample.TrackFire 1.0 | 9.0 | 1.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.0 | 97.5 | 34 / 35 | 6646 |
| 2 | 1 | 73.7 | 98.9 | 33 / 35 | 6332 |
| 3 | 1 | 73.5 | 95.4 | 32 / 35 | 6843 |
| 4 | 1 | 72.7 | 96.8 | 30 / 35 | 5972 |
| 5 | 1 | 74.6 | 98.9 | 33 / 35 | 6928 |
| 6 | 1 | 73.4 | 98.6 | 32 / 35 | 6074 |
| 7 | 1 | 73.3 | 96.8 | 30 / 35 | 6313 |
| 8 | 1 | 74.5 | 98.9 | 33 / 35 | 6977 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| simonton.micro.Sprout 1.1.3 | 156 | 96% |
| sanyi.mikrobi.Roberto 1.0 | 35 | 100% |
| sheldor.micro.PointInLineRRAL 1.0 | 35 | 97% |
| Lo_Ian.Gandalf_V4 4.0 | 14 | 100% |
| co.edu.usb.rc.LidisTron 1.0 | 13 | 92% |
| dmh.robocode.robot.RedDwarf 0.4 | 8 | 100% |
| pa.Improved 1.0 | 5 | 100% |

Hadur died in 23 of 280 rounds, at a mean tick of 747. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| simonton.micro.Sprout 1.1.3 | 12 | 52% | 134 |
| sanyi.mikrobi.Roberto 1.0 | 3 | 13% | 58 |
| co.edu.usb.rc.LidisTron 1.0 | 3 | 13% | 19 |
| Lo_Ian.Gandalf_V4 4.0 | 3 | 13% | 12 |
| sheldor.micro.PointInLineRRAL 1.0 | 2 | 9% | 34 |
| dmh.robocode.robot.RedDwarf 0.4 | 0 | 0% | 12 |
| pa.Improved 1.0 | 0 | 0% | 7 |

Posture (Hadur's M records, 264 rounds): 164885 melee ticks, 71372 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 39 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 39 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 47577 sent, 42045 reached their opponent, 10380 virtual hits (24.7% of those reached).

## Melee bench: F15

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 389 over 8 battles (48.6 per battle, most in one battle 56). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.9 | 88.1 | 181 / 280 | 2.07 | 19.8% | 44054 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 19.8% | 181 |
| kawigi.micro.Shiz 1.1 | 2.6 | 13.6% | 28 |
| mld.DustBunny 3.8 | 3.0 | 12.9% | 10 |
| emp.Yngwie 1.11 | 3.6 | 12.5% | 38 |
| cb.nano.Insomnia 1.0 | 4.9 | 10.5% | 6 |
| kawigi.robot.Girl 1.2 | 5.9 | 9.0% | 16 |
| lambdaxy.TBot 0.1 | 7.5 | 6.8% | 0 |
| Grystrion.TrackerWO 1.0 | 7.5 | 6.5% | 0 |
| divineomega.TrialBot 0.003 | 9.4 | 4.5% | 1 |
| com.cgarias.rc.AdvancedTrackerII 1.0 | 9.6 | 4.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.6 | 89.5 | 22 / 35 | 5804 |
| 2 | 1 | 68.9 | 85.1 | 22 / 35 | 5442 |
| 3 | 1 | 69.7 | 87.6 | 23 / 35 | 5414 |
| 4 | 1 | 71.7 | 93.3 | 26 / 35 | 5638 |
| 5 | 1 | 69.9 | 89.2 | 22 / 35 | 5282 |
| 6 | 1 | 69.6 | 87.0 | 22 / 35 | 5443 |
| 7 | 1 | 70.9 | 91.4 | 24 / 35 | 5844 |
| 8 | 1 | 68.2 | 81.6 | 20 / 35 | 5187 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| emp.Yngwie 1.11 | 65 | 78% |
| kawigi.micro.Shiz 1.1 | 63 | 90% |
| mld.DustBunny 3.8 | 36 | 97% |
| kawigi.robot.Girl 1.2 | 20 | 75% |
| cb.nano.Insomnia 1.0 | 19 | 95% |
| divineomega.TrialBot 0.003 | 2 | 50% |
| Grystrion.TrackerWO 1.0 | 2 | 100% |
| lambdaxy.TBot 0.1 | 2 | 100% |

Hadur died in 99 of 280 rounds, at a mean tick of 889. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| emp.Yngwie 1.11 | 33 | 33% | 118 |
| kawigi.micro.Shiz 1.1 | 16 | 16% | 60 |
| cb.nano.Insomnia 1.0 | 14 | 14% | 24 |
| mld.DustBunny 3.8 | 13 | 13% | 40 |
| kawigi.robot.Girl 1.2 | 11 | 11% | 14 |
| Grystrion.TrackerWO 1.0 | 7 | 7% | 9 |
| divineomega.TrialBot 0.003 | 3 | 3% | 7 |
| lambdaxy.TBot 0.1 | 1 | 1% | 6 |
| com.cgarias.rc.AdvancedTrackerII 1.0 | 1 | 1% | 2 |

Posture (Hadur's M records, 264 rounds): 209028 melee ticks, 67572 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 62 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 62 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 1.

Targeting waves (264 rounds): 67280 sent, 60683 reached their opponent, 9221 virtual hits (15.2% of those reached).

## Melee bench: F16

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 356 over 8 battles (44.5 per battle, most in one battle 55). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.2 | 90.9 | 194 / 280 | 1.82 | 20.6% | 46959 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 20.6% | 194 |
| gh.Griezel 0.5.2 | 2.1 | 15.7% | 46 |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 2.9 | 14.1% | 12 |
| techdude.forest.FlamingForest 1.1 | 4.1 | 10.1% | 21 |
| bvh.fnr.Fenrir 0.36l | 5.1 | 9.4% | 3 |
| tvv.nano.Polaris 1.2 | 6.1 | 8.5% | 3 |
| stelo.IntrinsicVolatility 1.4 | 6.6 | 7.7% | 1 |
| asd.Cthulhu 1.3 | 8.6 | 4.7% | 0 |
| divineomega.DivineBot 1.9.4.5 | 9.1 | 4.6% | 0 |
| repositorio.NanoStep 1.0 | 9.3 | 4.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.8 | 96.5 | 31 / 35 | 6047 |
| 2 | 1 | 71.5 | 92.7 | 21 / 35 | 6058 |
| 3 | 1 | 70.7 | 87.6 | 22 / 35 | 6020 |
| 4 | 1 | 71.7 | 91.4 | 26 / 35 | 6048 |
| 5 | 1 | 70.9 | 91.1 | 23 / 35 | 5809 |
| 6 | 1 | 70.6 | 87.9 | 21 / 35 | 5825 |
| 7 | 1 | 70.0 | 88.3 | 23 / 35 | 5495 |
| 8 | 1 | 71.3 | 91.4 | 27 / 35 | 5657 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| gh.Griezel 0.5.2 | 116 | 85% |
| techdude.forest.FlamingForest 1.1 | 42 | 90% |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 32 | 84% |
| stelo.IntrinsicVolatility 1.4 | 11 | 100% |
| bvh.fnr.Fenrir 0.36l | 9 | 89% |
| tvv.nano.Polaris 1.2 | 5 | 100% |
| asd.Cthulhu 1.3 | 2 | 100% |
| repositorio.NanoStep 1.0 | 2 | 100% |
| divineomega.DivineBot 1.9.4.5 | 2 | 100% |

Hadur died in 86 of 280 rounds, at a mean tick of 991. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| gh.Griezel 0.5.2 | 30 | 35% | 120 |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 16 | 19% | 38 |
| bvh.fnr.Fenrir 0.36l | 13 | 15% | 23 |
| techdude.forest.FlamingForest 1.1 | 12 | 14% | 55 |
| tvv.nano.Polaris 1.2 | 5 | 6% | 17 |
| stelo.IntrinsicVolatility 1.4 | 4 | 5% | 11 |
| divineomega.DivineBot 1.9.4.5 | 3 | 3% | 6 |
| asd.Cthulhu 1.3 | 2 | 2% | 5 |
| repositorio.NanoStep 1.0 | 1 | 1% | 5 |

Posture (Hadur's M records, 266 rounds): 224438 melee ticks, 104893 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 56 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 56 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 71534 sent, 65193 reached their opponent, 10400 virtual hits (16.0% of those reached).

## Melee bench: F17

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 329 over 8 battles (41.1 per battle, most in one battle 51). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.1 | 90.2 | 186 / 280 | 1.88 | 20.5% | 48620 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 20.5% | 186 |
| et.Predator 1.8 | 2.8 | 13.4% | 20 |
| oog.melee.Mercutio 1.0 | 2.9 | 13.3% | 32 |
| cx.BlestPain 1.41 | 3.4 | 12.5% | 34 |
| ahf.NanoAndrew .4 | 5.3 | 9.7% | 4 |
| nic.Nicator 2.4 | 5.9 | 8.9% | 4 |
| maribo.melee.BMV 0.1 | 6.9 | 8.3% | 0 |
| edu.otg.spr.TheTeacher 1.2 | 8.3 | 5.8% | 0 |
| tex.Longbot 0.4 | 8.8 | 5.2% | 0 |
| goblin.Bender 2.4 | 10.0 | 2.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.5 | 95.2 | 25 / 35 | 5738 |
| 2 | 1 | 71.2 | 89.5 | 26 / 35 | 6016 |
| 3 | 1 | 71.0 | 88.3 | 25 / 35 | 6122 |
| 4 | 1 | 70.9 | 87.9 | 22 / 35 | 6262 |
| 5 | 1 | 70.0 | 86.7 | 18 / 35 | 6041 |
| 6 | 1 | 70.4 | 89.8 | 20 / 35 | 5838 |
| 7 | 1 | 72.9 | 95.6 | 28 / 35 | 6457 |
| 8 | 1 | 70.9 | 88.6 | 22 / 35 | 6146 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| oog.melee.Mercutio 1.0 | 75 | 81% |
| et.Predator 1.8 | 70 | 83% |
| cx.BlestPain 1.41 | 58 | 76% |
| ahf.NanoAndrew .4 | 12 | 92% |
| maribo.melee.BMV 0.1 | 7 | 100% |
| nic.Nicator 2.4 | 4 | 100% |
| edu.otg.spr.TheTeacher 1.2 | 1 | 100% |

Hadur died in 94 of 280 rounds, at a mean tick of 960. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| oog.melee.Mercutio 1.0 | 30 | 32% | 89 |
| et.Predator 1.8 | 28 | 30% | 75 |
| cx.BlestPain 1.41 | 18 | 19% | 69 |
| ahf.NanoAndrew .4 | 10 | 11% | 21 |
| nic.Nicator 2.4 | 3 | 3% | 14 |
| maribo.melee.BMV 0.1 | 3 | 3% | 8 |
| tex.Longbot 0.4 | 2 | 2% | 2 |
| edu.otg.spr.TheTeacher 1.2 | 0 | 0% | 2 |

Posture (Hadur's M records, 264 rounds): 209449 melee ticks, 151032 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 34 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 34 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 68085 sent, 61747 reached their opponent, 12463 virtual hits (20.2% of those reached).

## Melee bench: F18

hadur117.Hadur 3.27bb against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 401 over 8 battles (50.1 per battle, most in one battle 56). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.6 | 92.8 | 215 / 280 | 1.58 | 22.7% | 39695 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 22.7% | 215 |
| agd.Mooserwirt2 2.7 | 2.5 | 13.1% | 19 |
| uji.DBH 1.1 | 2.6 | 13.2% | 16 |
| spinnercat.Robovirus 2.718 | 5.0 | 9.9% | 5 |
| sigterm.Sigterm 1.0 | 5.3 | 10.0% | 15 |
| ratosh.Nobo 0.21 | 5.8 | 9.5% | 4 |
| kawigi.mini.Fhqwhgads 1.1 | 6.0 | 9.5% | 4 |
| WarfaJibril.Jibril_Warfa_Andromeda 1.11 | 8.4 | 6.2% | 1 |
| stelo.WangRobot 1.0 | 8.5 | 5.9% | 2 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.5 | 91.1 | 23 / 35 | 4520 |
| 2 | 1 | 71.6 | 94.6 | 29 / 35 | 5353 |
| 3 | 1 | 71.8 | 94.6 | 29 / 35 | 5343 |
| 4 | 1 | 70.7 | 95.0 | 28 / 35 | 4692 |
| 5 | 1 | 68.7 | 88.6 | 25 / 35 | 4254 |
| 6 | 1 | 70.9 | 92.5 | 28 / 35 | 5075 |
| 7 | 1 | 70.8 | 92.9 | 27 / 35 | 5072 |
| 8 | 1 | 70.9 | 93.2 | 26 / 35 | 5386 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| uji.DBH 1.1 | 76 | 95% |
| agd.Mooserwirt2 2.7 | 58 | 91% |
| sigterm.Sigterm 1.0 | 43 | 79% |
| spinnercat.Robovirus 2.718 | 18 | 89% |
| kawigi.mini.Fhqwhgads 1.1 | 15 | 87% |
| ratosh.Nobo 0.21 | 14 | 93% |
| stelo.WangRobot 1.0 | 12 | 100% |
| WarfaJibril.Jibril_Warfa_Andromeda 1.11 | 3 | 67% |

Hadur died in 66 of 280 rounds, at a mean tick of 798. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| uji.DBH 1.1 | 14 | 21% | 58 |
| sigterm.Sigterm 1.0 | 14 | 21% | 37 |
| agd.Mooserwirt2 2.7 | 11 | 17% | 61 |
| WarfaJibril.Jibril_Warfa_Andromeda 1.11 | 7 | 11% | 16 |
| ratosh.Nobo 0.21 | 6 | 9% | 31 |
| kawigi.mini.Fhqwhgads 1.1 | 6 | 9% | 29 |
| spinnercat.Robovirus 2.718 | 5 | 8% | 25 |
| stelo.WangRobot 1.0 | 2 | 3% | 15 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 265 rounds): 168289 melee ticks, 73911 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 64 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 64 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 3.

Targeting waves (265 rounds): 51783 sent, 46038 reached their opponent, 9751 virtual hits (21.2% of those reached).

## Melee bench: F19

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 350 over 8 battles (43.8 per battle, most in one battle 56). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.8 | 97.9 | 264 / 280 | 1.19 | 22.7% | 51453 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 22.7% | 264 |
| davidalves.net.DuelistMiniMelee 1.2 | 2.0 | 14.6% | 6 |
| mld.Infinity 2.2 | 3.4 | 11.9% | 5 |
| krillr.mini.JointStrike 2.0.0 | 3.8 | 11.8% | 0 |
| erdnis.Rover 0.3 | 4.9 | 10.6% | 3 |
| patson.PatsonTestBot 1.0 | 6.1 | 8.7% | 2 |
| mbh.Mbh 0.1 | 7.1 | 6.9% | 0 |
| pac.ABC 2.1 | 8.1 | 6.1% | 0 |
| pbg.R2D2 1.0 | 8.6 | 5.4% | 0 |
| pedersen.Moron 2.0 | 10.0 | 1.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.0 | 98.4 | 34 / 35 | 6440 |
| 2 | 1 | 74.0 | 97.5 | 32 / 35 | 6691 |
| 3 | 1 | 73.3 | 98.7 | 34 / 35 | 5891 |
| 4 | 1 | 73.7 | 97.1 | 33 / 35 | 6368 |
| 5 | 1 | 74.2 | 99.7 | 34 / 35 | 6274 |
| 6 | 1 | 73.6 | 96.8 | 32 / 35 | 6599 |
| 7 | 1 | 73.7 | 96.8 | 31 / 35 | 6516 |
| 8 | 1 | 74.3 | 98.1 | 34 / 35 | 6674 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| davidalves.net.DuelistMiniMelee 1.2 | 158 | 99% |
| krillr.mini.JointStrike 2.0.0 | 46 | 100% |
| mld.Infinity 2.2 | 28 | 96% |
| erdnis.Rover 0.3 | 16 | 100% |
| patson.PatsonTestBot 1.0 | 13 | 92% |
| pbg.R2D2 1.0 | 3 | 100% |
| pac.ABC 2.1 | 2 | 100% |
| mbh.Mbh 0.1 | 1 | 100% |

Hadur died in 16 of 280 rounds, at a mean tick of 607. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| davidalves.net.DuelistMiniMelee 1.2 | 5 | 31% | 73 |
| patson.PatsonTestBot 1.0 | 3 | 19% | 27 |
| krillr.mini.JointStrike 2.0.0 | 2 | 13% | 47 |
| mld.Infinity 2.2 | 2 | 13% | 46 |
| erdnis.Rover 0.3 | 2 | 13% | 34 |
| pbg.R2D2 1.0 | 1 | 6% | 13 |
| mbh.Mbh 0.1 | 1 | 6% | 11 |
| pac.ABC 2.1 | 0 | 0% | 13 |

Posture (Hadur's M records, 265 rounds): 164516 melee ticks, 55545 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 45 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 45 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 54525 sent, 47992 reached their opponent, 10544 virtual hits (22.0% of those reached).

## Melee bench: F20

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 278 over 8 battles (34.8 per battle, most in one battle 42). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.6 | 94.8 | 213 / 280 | 1.47 | 22.0% | 52458 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 22.0% | 213 |
| trm.Wrekt 1.1.6.f | 2.0 | 15.4% | 30 |
| catcat20.Rabbit 0.001 | 3.6 | 10.5% | 18 |
| nz.jdc.nano.GridFu 1.0 | 4.1 | 10.3% | 2 |
| fwb.Nine 1.0.1 | 4.3 | 10.8% | 17 |
| m3thos.mini.Eva01 0.5.5 | 6.0 | 8.4% | 0 |
| bayen.nut.Squirrel 1.615 | 7.1 | 6.9% | 0 |
| djdjdj.NanoSkunk10 1.0 | 8.5 | 5.5% | 0 |
| ntc.ControlledChaos 1.1.4 | 8.8 | 5.4% | 0 |
| sample.MyFirstJuniorRobot 1.0 | 9.6 | 4.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.1 | 96.2 | 29 / 35 | 6752 |
| 2 | 1 | 72.7 | 96.8 | 28 / 35 | 6268 |
| 3 | 1 | 73.3 | 95.6 | 29 / 35 | 6904 |
| 4 | 1 | 71.6 | 92.1 | 20 / 35 | 6501 |
| 5 | 1 | 72.7 | 95.9 | 29 / 35 | 6279 |
| 6 | 1 | 72.5 | 94.0 | 29 / 35 | 6557 |
| 7 | 1 | 73.3 | 95.9 | 29 / 35 | 6770 |
| 8 | 1 | 71.5 | 92.1 | 20 / 35 | 6427 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| trm.Wrekt 1.1.6.f | 135 | 86% |
| fwb.Nine 1.0.1 | 44 | 91% |
| catcat20.Rabbit 0.001 | 38 | 84% |
| nz.jdc.nano.GridFu 1.0 | 11 | 82% |
| m3thos.mini.Eva01 0.5.5 | 8 | 100% |
| sample.MyFirstJuniorRobot 1.0 | 5 | 100% |
| bayen.nut.Squirrel 1.615 | 3 | 100% |

Hadur died in 67 of 280 rounds, at a mean tick of 1062. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| trm.Wrekt 1.1.6.f | 40 | 60% | 128 |
| catcat20.Rabbit 0.001 | 12 | 18% | 56 |
| fwb.Nine 1.0.1 | 9 | 13% | 22 |
| nz.jdc.nano.GridFu 1.0 | 4 | 6% | 34 |
| bayen.nut.Squirrel 1.615 | 1 | 1% | 9 |
| ntc.ControlledChaos 1.1.4 | 1 | 1% | 6 |
| m3thos.mini.Eva01 0.5.5 | 0 | 0% | 17 |
| sample.MyFirstJuniorRobot 1.0 | 0 | 0% | 6 |
| djdjdj.NanoSkunk10 1.0 | 0 | 0% | 2 |

Posture (Hadur's M records, 264 rounds): 212653 melee ticks, 82446 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 46 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 46 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 65438 sent, 59021 reached their opponent, 12326 virtual hits (20.9% of those reached).

## Melee bench: F21

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 225 over 8 battles (28.1 per battle, most in one battle 33). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.3 | 93.7 | 217 / 280 | 1.57 | 21.5% | 49639 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 21.5% | 217 |
| eem.EvBot v4.6.16 | 2.0 | 16.1% | 49 |
| dummy.mini.Scimitar 1.01 | 3.0 | 13.7% | 6 |
| cf.RiO.RiOx 4.2.1 | 4.0 | 11.9% | 3 |
| eld.Hmm 1.0 | 5.5 | 7.9% | 3 |
| oa.weak.BotherBot 0.1 | 5.9 | 7.7% | 2 |
| fire219.CatBot 1.0 | 6.9 | 6.4% | 0 |
| PSW.Relentless 0.1 | 8.5 | 5.3% | 0 |
| el.JumpShoot 0.2 | 8.5 | 5.6% | 0 |
| arthord.MannyPacquiao Beta | 9.8 | 3.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.5 | 88.9 | 25 / 35 | 6120 |
| 2 | 1 | 72.6 | 95.2 | 25 / 35 | 6249 |
| 3 | 1 | 73.5 | 94.9 | 29 / 35 | 6854 |
| 4 | 1 | 71.3 | 90.2 | 23 / 35 | 6168 |
| 5 | 1 | 71.2 | 93.0 | 26 / 35 | 5653 |
| 6 | 1 | 73.2 | 96.8 | 31 / 35 | 6250 |
| 7 | 1 | 71.9 | 93.3 | 28 / 35 | 5950 |
| 8 | 1 | 73.5 | 96.8 | 30 / 35 | 6395 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.EvBot v4.6.16 | 169 | 86% |
| dummy.mini.Scimitar 1.01 | 36 | 97% |
| cf.RiO.RiOx 4.2.1 | 24 | 100% |
| eld.Hmm 1.0 | 10 | 100% |
| el.JumpShoot 0.2 | 1 | 100% |
| oa.weak.BotherBot 0.1 | 1 | 100% |

Hadur died in 63 of 280 rounds, at a mean tick of 1012. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.EvBot v4.6.16 | 33 | 52% | 140 |
| dummy.mini.Scimitar 1.01 | 14 | 22% | 66 |
| cf.RiO.RiOx 4.2.1 | 6 | 10% | 31 |
| PSW.Relentless 0.1 | 6 | 10% | 6 |
| oa.weak.BotherBot 0.1 | 3 | 5% | 8 |
| fire219.CatBot 1.0 | 1 | 2% | 1 |
| eld.Hmm 1.0 | 0 | 0% | 24 |
| el.JumpShoot 0.2 | 0 | 0% | 1 |
| arthord.MannyPacquiao Beta | 0 | 0% | 1 |

Posture (Hadur's M records, 265 rounds): 227984 melee ticks, 123171 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 80 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 80 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 2.

Targeting waves (265 rounds): 65362 sent, 59068 reached their opponent, 9780 virtual hits (16.6% of those reached).

## Melee bench: F22

hadur117.Hadur 3.27bb against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 289 over 8 battles (36.1 per battle, most in one battle 47). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.3 | 88.5 | 157 / 280 | 1.92 | 20.7% | 36910 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 20.7% | 157 |
| pe.SandboxDT 2.71m | 2.1 | 16.9% | 59 |
| kvk.HebusLeTroll 0.35 | 2.9 | 16.2% | 42 |
| jlm.javaDisturbance 0.59 | 4.0 | 13.3% | 18 |
| bigpete.Stewie 1.0 | 5.0 | 10.4% | 3 |
| yk.JahRoslav 1.1 | 6.3 | 6.9% | 0 |
| tad.Dalek98 0.98 | 7.1 | 5.9% | 0 |
| gg.Squaraus 0.6 | 7.6 | 5.5% | 1 |
| pbg.NinjaX 1.2 | 9.0 | 4.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 67.1 | 81.4 | 15 / 35 | 4387 |
| 2 | 1 | 68.4 | 86.4 | 18 / 35 | 4405 |
| 3 | 1 | 69.1 | 88.6 | 19 / 35 | 4352 |
| 4 | 1 | 70.6 | 90.7 | 24 / 35 | 5139 |
| 5 | 1 | 70.4 | 92.5 | 26 / 35 | 4410 |
| 6 | 1 | 70.3 | 91.8 | 18 / 35 | 4993 |
| 7 | 1 | 68.8 | 86.4 | 20 / 35 | 4590 |
| 8 | 1 | 69.2 | 90.4 | 17 / 35 | 4634 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| pe.SandboxDT 2.71m | 86 | 66% |
| kvk.HebusLeTroll 0.35 | 64 | 73% |
| jlm.javaDisturbance 0.59 | 50 | 84% |
| bigpete.Stewie 1.0 | 7 | 86% |
| yk.JahRoslav 1.1 | 3 | 100% |
| tad.Dalek98 0.98 | 2 | 100% |

Hadur died in 123 of 280 rounds, at a mean tick of 928. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pe.SandboxDT 2.71m | 50 | 41% | 112 |
| kvk.HebusLeTroll 0.35 | 34 | 28% | 69 |
| jlm.javaDisturbance 0.59 | 24 | 20% | 62 |
| bigpete.Stewie 1.0 | 7 | 6% | 19 |
| tad.Dalek98 0.98 | 4 | 3% | 8 |
| yk.JahRoslav 1.1 | 3 | 2% | 5 |
| gg.Squaraus 0.6 | 1 | 1% | 2 |

Posture (Hadur's M records, 267 rounds): 203579 melee ticks, 74525 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 33 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 33 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 58967 sent, 53298 reached their opponent, 7052 virtual hits (13.2% of those reached).

## Melee bench: F23

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 249 over 8 battles (31.1 per battle, most in one battle 37). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.0 | 96.5 | 235 / 280 | 1.32 | 22.5% | 52213 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 22.5% | 235 |
| pe.SandboxLump 1.52 | 2.0 | 16.6% | 36 |
| cre.Karolos 0.32 | 3.0 | 13.6% | 6 |
| stelo.AreaTargetingBot 1.1 | 4.3 | 10.2% | 1 |
| stelo.RamTrackSurfer 1.2 | 4.8 | 9.5% | 2 |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 6.4 | 8.2% | 0 |
| cw.megas.Blade 0.8 | 6.8 | 8.2% | 0 |
| sample.Walls 1.0 | 7.9 | 7.4% | 0 |
| cli.WasteOfAmmo 1.0 | 9.0 | 2.3% | 0 |
| rrh.Iwillfindyou 2.0 | 10.0 | 1.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.3 | 93.7 | 26 / 35 | 6220 |
| 2 | 1 | 73.8 | 93.7 | 28 / 35 | 6512 |
| 3 | 1 | 74.4 | 96.5 | 29 / 35 | 6961 |
| 4 | 1 | 73.5 | 95.6 | 26 / 35 | 6522 |
| 5 | 1 | 74.9 | 99.7 | 34 / 35 | 6690 |
| 6 | 1 | 73.3 | 95.9 | 28 / 35 | 6199 |
| 7 | 1 | 74.5 | 98.4 | 32 / 35 | 6729 |
| 8 | 1 | 74.2 | 98.4 | 32 / 35 | 6380 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| pe.SandboxLump 1.52 | 157 | 89% |
| cre.Karolos 0.32 | 60 | 93% |
| stelo.RamTrackSurfer 1.2 | 17 | 94% |
| stelo.AreaTargetingBot 1.1 | 12 | 92% |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 6 | 100% |
| sample.Walls 1.0 | 4 | 100% |
| cw.megas.Blade 0.8 | 3 | 100% |

Hadur died in 45 of 280 rounds, at a mean tick of 817. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pe.SandboxLump 1.52 | 23 | 51% | 136 |
| cre.Karolos 0.32 | 16 | 36% | 66 |
| stelo.AreaTargetingBot 1.1 | 3 | 7% | 17 |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 2 | 4% | 5 |
| stelo.RamTrackSurfer 1.2 | 1 | 2% | 27 |
| sample.Walls 1.0 | 0 | 0% | 13 |
| cw.megas.Blade 0.8 | 0 | 0% | 7 |
| rrh.Iwillfindyou 2.0 | 0 | 0% | 2 |

Posture (Hadur's M records, 265 rounds): 159292 melee ticks, 68479 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 80 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 80 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 48667 sent, 42088 reached their opponent, 11800 virtual hits (28.0% of those reached).

## Melee bench: F24

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 276 over 8 battles (34.5 per battle, most in one battle 41). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.7 | 85.2 | 144 / 280 | 2.34 | 18.0% | 35658 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 18.0% | 144 |
| rz.GlowBlowMelee 1.4 | 2.5 | 14.1% | 41 |
| florent.XSeries.X2 0.12 | 2.8 | 13.6% | 30 |
| davidalves.Phoenix 0.54 | 4.3 | 12.2% | 35 |
| pedersen.Ugluk 1.1.1 | 4.6 | 11.5% | 23 |
| oog.melee.Corsair 1.0 | 5.9 | 9.5% | 6 |
| stelo.SoJNanoMelee 1.1 | 7.3 | 6.4% | 2 |
| lunchie.Lunchbox 0.93 | 8.4 | 5.2% | 0 |
| as.FrankTheTank 1.3 | 8.9 | 5.0% | 0 |
| evd.X1 0.01 | 9.5 | 4.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.1 | 87.3 | 21 / 35 | 4567 |
| 2 | 1 | 67.5 | 85.1 | 18 / 35 | 4542 |
| 3 | 1 | 67.9 | 85.4 | 16 / 35 | 4614 |
| 4 | 1 | 67.1 | 83.2 | 18 / 35 | 4357 |
| 5 | 1 | 67.9 | 85.7 | 18 / 35 | 4378 |
| 6 | 1 | 68.4 | 88.6 | 15 / 35 | 4619 |
| 7 | 1 | 65.6 | 81.3 | 16 / 35 | 3930 |
| 8 | 1 | 68.3 | 84.8 | 22 / 35 | 4651 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rz.GlowBlowMelee 1.4 | 60 | 73% |
| davidalves.Phoenix 0.54 | 40 | 65% |
| florent.XSeries.X2 0.12 | 39 | 85% |
| pedersen.Ugluk 1.1.1 | 34 | 74% |
| oog.melee.Corsair 1.0 | 13 | 92% |
| stelo.SoJNanoMelee 1.1 | 3 | 100% |
| as.FrankTheTank 1.3 | 1 | 100% |

Hadur died in 138 of 280 rounds, at a mean tick of 772. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| florent.XSeries.X2 0.12 | 35 | 25% | 67 |
| rz.GlowBlowMelee 1.4 | 29 | 21% | 77 |
| davidalves.Phoenix 0.54 | 29 | 21% | 52 |
| pedersen.Ugluk 1.1.1 | 19 | 14% | 33 |
| oog.melee.Corsair 1.0 | 14 | 10% | 32 |
| as.FrankTheTank 1.3 | 3 | 2% | 6 |
| stelo.SoJNanoMelee 1.1 | 3 | 2% | 4 |
| evd.X1 0.01 | 3 | 2% | 3 |
| lunchie.Lunchbox 0.93 | 2 | 1% | 5 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 266 rounds): 181182 melee ticks, 66819 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 61 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 61 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 58765 sent, 52050 reached their opponent, 8959 virtual hits (17.2% of those reached).

## Melee bench: F25

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 301 over 8 battles (37.6 per battle, most in one battle 41). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.8 | 87.5 | 189 / 280 | 2.13 | 19.1% | 35723 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 19.1% | 189 |
| voidious.mini.BrokenSword 2.0.3 | 2.5 | 13.6% | 27 |
| voidious.micro.BlitzBat 1.05 | 3.1 | 12.6% | 15 |
| jdw.Hurricane 1.4 | 3.5 | 11.8% | 21 |
| gre.svman4.Morfeas 1.4.1 | 5.5 | 9.3% | 8 |
| ds.Oo 2.2 | 5.6 | 9.3% | 10 |
| awesomeness.Elite 1.0 | 7.5 | 7.0% | 3 |
| adt.Ar2 1.1 | 7.8 | 6.8% | 2 |
| gjr.Cephalosporin 0.1 | 9.0 | 5.7% | 4 |
| amk.ChumbaMini 0.2 | 9.5 | 4.8% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 67.7 | 86.0 | 21 / 35 | 4085 |
| 2 | 1 | 69.3 | 86.0 | 25 / 35 | 4892 |
| 3 | 1 | 69.7 | 88.9 | 24 / 35 | 4358 |
| 4 | 1 | 69.7 | 90.8 | 24 / 35 | 4541 |
| 5 | 1 | 68.8 | 87.9 | 23 / 35 | 4646 |
| 6 | 1 | 68.2 | 83.8 | 25 / 35 | 4350 |
| 7 | 1 | 67.5 | 84.8 | 22 / 35 | 4307 |
| 8 | 1 | 69.7 | 91.4 | 25 / 35 | 4544 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| voidious.mini.BrokenSword 2.0.3 | 67 | 88% |
| jdw.Hurricane 1.4 | 56 | 82% |
| voidious.micro.BlitzBat 1.05 | 52 | 98% |
| ds.Oo 2.2 | 16 | 94% |
| gre.svman4.Morfeas 1.4.1 | 8 | 100% |
| gjr.Cephalosporin 0.1 | 5 | 100% |
| awesomeness.Elite 1.0 | 4 | 100% |
| adt.Ar2 1.1 | 2 | 50% |

Hadur died in 91 of 280 rounds, at a mean tick of 583. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| jdw.Hurricane 1.4 | 21 | 23% | 62 |
| voidious.mini.BrokenSword 2.0.3 | 16 | 18% | 68 |
| ds.Oo 2.2 | 15 | 16% | 45 |
| voidious.micro.BlitzBat 1.05 | 15 | 16% | 43 |
| awesomeness.Elite 1.0 | 10 | 11% | 19 |
| gre.svman4.Morfeas 1.4.1 | 5 | 5% | 22 |
| adt.Ar2 1.1 | 5 | 5% | 6 |
| gjr.Cephalosporin 0.1 | 2 | 2% | 11 |
| amk.ChumbaMini 0.2 | 2 | 2% | 4 |

Posture (Hadur's M records, 266 rounds): 162461 melee ticks, 42894 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 40 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 40 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 56970 sent, 50411 reached their opponent, 8008 virtual hits (15.9% of those reached).

## Melee bench: F26

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 332 over 8 battles (41.5 per battle, most in one battle 51). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.1 | 94.0 | 212 / 280 | 1.54 | 21.9% | 55362 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 21.9% | 212 |
| ak.Fermat 2.0 | 2.0 | 14.3% | 26 |
| shu.nitro.LENIN .T34 | 3.4 | 12.5% | 23 |
| lrem.Spectre 0.4.4 | 3.8 | 12.3% | 15 |
| js.PinBall 1.6 | 5.0 | 10.7% | 3 |
| jaybot.adv.bots.JayBot 2.0 | 6.0 | 9.3% | 1 |
| gh.mini.GrubbmOne 1.0 | 7.0 | 7.7% | 0 |
| fullsail.LaxativeTeaTwo 1.0 | 7.9 | 6.6% | 1 |
| sample.SpinBot 1.0 | 9.0 | 3.7% | 0 |
| logiblocs.SittingDroid 1.0 | 10.0 | 1.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.9 | 90.5 | 23 / 35 | 6543 |
| 2 | 1 | 73.2 | 94.0 | 24 / 35 | 7313 |
| 3 | 1 | 73.5 | 96.2 | 30 / 35 | 6964 |
| 4 | 1 | 74.2 | 96.2 | 29 / 35 | 7303 |
| 5 | 1 | 72.3 | 92.1 | 25 / 35 | 6673 |
| 6 | 1 | 73.6 | 95.9 | 27 / 35 | 7163 |
| 7 | 1 | 73.1 | 93.7 | 29 / 35 | 6812 |
| 8 | 1 | 72.9 | 94.0 | 25 / 35 | 6591 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| ak.Fermat 2.0 | 93 | 85% |
| shu.nitro.LENIN .T34 | 59 | 92% |
| lrem.Spectre 0.4.4 | 49 | 92% |
| js.PinBall 1.6 | 20 | 95% |
| jaybot.adv.bots.JayBot 2.0 | 12 | 100% |
| fullsail.LaxativeTeaTwo 1.0 | 2 | 100% |

Hadur died in 68 of 280 rounds, at a mean tick of 900. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| ak.Fermat 2.0 | 25 | 37% | 87 |
| shu.nitro.LENIN .T34 | 17 | 25% | 82 |
| lrem.Spectre 0.4.4 | 10 | 15% | 46 |
| js.PinBall 1.6 | 10 | 15% | 36 |
| jaybot.adv.bots.JayBot 2.0 | 5 | 7% | 20 |
| fullsail.LaxativeTeaTwo 1.0 | 1 | 1% | 4 |
| gh.mini.GrubbmOne 1.0 | 0 | 0% | 5 |

Posture (Hadur's M records, 265 rounds): 200697 melee ticks, 69722 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 25 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 25 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 63807 sent, 57221 reached their opponent, 12722 virtual hits (22.2% of those reached).

## Melee bench: F27

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 318 over 8 battles (39.8 per battle, most in one battle 50). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.8 | 85.8 | 206 / 280 | 2.28 | 20.1% | 46569 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 20.1% | 206 |
| mk.Alpha 0.2.1 | 2.9 | 13.0% | 36 |
| EH.Eagle 1.0.6 | 3.1 | 11.1% | 6 |
| sheldor.melee.nano.TestMelee 0.1 | 5.0 | 9.5% | 10 |
| techdude.kombat.FlamingKombat 1.5 | 5.1 | 9.3% | 5 |
| joe.ADinosaur 1.0 | 6.0 | 8.8% | 3 |
| wee.Gem 1.8.4 | 6.3 | 9.0% | 8 |
| throxbot.ThroxBot 0.1 | 6.8 | 8.5% | 3 |
| caimano.Furia_Ceca 0.22 | 9.0 | 6.5% | 3 |
| cs.Grudge 1.0 | 9.9 | 4.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.9 | 93.7 | 29 / 35 | 6190 |
| 2 | 1 | 71.7 | 94.3 | 32 / 35 | 5967 |
| 3 | 1 | 66.1 | 71.4 | 19 / 35 | 5427 |
| 4 | 1 | 72.0 | 94.9 | 30 / 35 | 5889 |
| 5 | 1 | 67.4 | 73.3 | 22 / 35 | 5965 |
| 6 | 1 | 72.5 | 94.9 | 30 / 35 | 6247 |
| 7 | 1 | 69.3 | 89.2 | 23 / 35 | 5007 |
| 8 | 1 | 67.5 | 74.6 | 21 / 35 | 5877 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| mk.Alpha 0.2.1 | 110 | 93% |
| EH.Eagle 1.0.6 | 43 | 100% |
| throxbot.ThroxBot 0.1 | 18 | 94% |
| techdude.kombat.FlamingKombat 1.5 | 15 | 87% |
| sheldor.melee.nano.TestMelee 0.1 | 14 | 93% |
| wee.Gem 1.8.4 | 10 | 100% |
| joe.ADinosaur 1.0 | 6 | 100% |
| caimano.Furia_Ceca 0.22 | 2 | 50% |

Hadur died in 74 of 280 rounds, at a mean tick of 505. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| mk.Alpha 0.2.1 | 15 | 20% | 99 |
| cs.Grudge 1.0 | 14 | 19% | 14 |
| EH.Eagle 1.0.6 | 12 | 16% | 52 |
| throxbot.ThroxBot 0.1 | 8 | 11% | 23 |
| joe.ADinosaur 1.0 | 7 | 9% | 16 |
| caimano.Furia_Ceca 0.22 | 7 | 9% | 13 |
| techdude.kombat.FlamingKombat 1.5 | 5 | 7% | 22 |
| sheldor.melee.nano.TestMelee 0.1 | 3 | 4% | 26 |
| wee.Gem 1.8.4 | 3 | 4% | 13 |

Posture (Hadur's M records, 267 rounds): 157943 melee ticks, 49464 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 51 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 51 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 52135 sent, 45663 reached their opponent, 11338 virtual hits (24.8% of those reached).

## Melee bench: F28

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 314 over 8 battles (39.3 per battle, most in one battle 42). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.6 | 90.0 | 177 / 280 | 1.90 | 18.9% | 34673 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 18.9% | 177 |
| kid.test.NightFox .2 | 2.0 | 14.7% | 38 |
| uji.Antique 1.0 | 3.0 | 12.0% | 33 |
| pfvicm.Sobieski 7.2.3b | 4.4 | 10.8% | 8 |
| qohnil.blot.BlotBot 3.61 | 4.8 | 10.2% | 9 |
| amk.ChumbaWumba 0.3 | 6.4 | 8.3% | 5 |
| ahr.ice.Ice 1.0.2 | 6.5 | 8.3% | 8 |
| matt.advanced.Katana 1.0 | 8.3 | 6.5% | 2 |
| stelo.Lifestealer 1.0 | 9.1 | 5.2% | 0 |
| stelo.PianistNano 1.2 | 9.6 | 5.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.7 | 91.4 | 25 / 35 | 4740 |
| 2 | 1 | 69.0 | 90.5 | 24 / 35 | 4266 |
| 3 | 1 | 67.7 | 87.9 | 18 / 35 | 4230 |
| 4 | 1 | 66.8 | 86.0 | 17 / 35 | 4019 |
| 5 | 1 | 69.4 | 94.0 | 26 / 35 | 4124 |
| 6 | 1 | 69.6 | 93.7 | 25 / 35 | 4492 |
| 7 | 1 | 69.0 | 90.2 | 23 / 35 | 4610 |
| 8 | 1 | 67.4 | 86.3 | 19 / 35 | 4192 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kid.test.NightFox .2 | 96 | 85% |
| uji.Antique 1.0 | 60 | 80% |
| qohnil.blot.BlotBot 3.61 | 16 | 81% |
| pfvicm.Sobieski 7.2.3b | 16 | 69% |
| amk.ChumbaWumba 0.3 | 11 | 82% |
| ahr.ice.Ice 1.0.2 | 9 | 100% |
| matt.advanced.Katana 1.0 | 4 | 75% |
| stelo.Lifestealer 1.0 | 1 | 100% |
| stelo.PianistNano 1.2 | 1 | 100% |

Hadur died in 104 of 280 rounds, at a mean tick of 759. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kid.test.NightFox .2 | 29 | 28% | 67 |
| uji.Antique 1.0 | 25 | 24% | 80 |
| pfvicm.Sobieski 7.2.3b | 21 | 20% | 34 |
| qohnil.blot.BlotBot 3.61 | 10 | 10% | 32 |
| amk.ChumbaWumba 0.3 | 6 | 6% | 23 |
| ahr.ice.Ice 1.0.2 | 6 | 6% | 23 |
| matt.advanced.Katana 1.0 | 3 | 3% | 9 |
| stelo.PianistNano 1.2 | 2 | 2% | 6 |
| stelo.Lifestealer 1.0 | 2 | 2% | 5 |

Posture (Hadur's M records, 265 rounds): 171268 melee ticks, 47240 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 57 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 57 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 1.

Targeting waves (265 rounds): 56273 sent, 49738 reached their opponent, 6823 virtual hits (13.7% of those reached).

## Melee bench: F29

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 313 over 8 battles (39.1 per battle, most in one battle 52). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.0 | 90.8 | 188 / 280 | 1.83 | 20.4% | 41343 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 20.4% | 188 |
| deewiant.Anomaly 0.2 | 2.4 | 14.5% | 35 |
| zyx.mega.YersiniaPestis 3.1 | 2.6 | 14.3% | 39 |
| myl.micro.Troodon 1.10 | 4.0 | 12.1% | 6 |
| jok.PheonixM 0.1.2 | 5.1 | 10.5% | 7 |
| ph.melee.ArcherME 0.3 | 5.9 | 8.4% | 1 |
| fullsail.TimbotNoPrediction 1.0 | 7.5 | 6.1% | 0 |
| DBall.Anarchy 0.1 | 8.1 | 5.5% | 3 |
| ap.Frederick 1.1 | 8.8 | 4.5% | 1 |
| jangs.ns51 1.0 | 9.6 | 3.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.6 | 93.0 | 27 / 35 | 5076 |
| 2 | 1 | 71.0 | 92.1 | 24 / 35 | 5138 |
| 3 | 1 | 70.7 | 89.5 | 23 / 35 | 5266 |
| 4 | 1 | 71.6 | 91.1 | 24 / 35 | 5317 |
| 5 | 1 | 71.5 | 93.3 | 24 / 35 | 5338 |
| 6 | 1 | 70.4 | 88.9 | 21 / 35 | 5115 |
| 7 | 1 | 70.6 | 88.3 | 24 / 35 | 5003 |
| 8 | 1 | 70.9 | 90.2 | 21 / 35 | 5090 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| deewiant.Anomaly 0.2 | 105 | 84% |
| zyx.mega.YersiniaPestis 3.1 | 63 | 79% |
| myl.micro.Troodon 1.10 | 25 | 92% |
| jok.PheonixM 0.1.2 | 17 | 88% |
| ph.melee.ArcherME 0.3 | 5 | 100% |
| jangs.ns51 1.0 | 3 | 100% |
| ap.Frederick 1.1 | 2 | 100% |
| fullsail.TimbotNoPrediction 1.0 | 1 | 100% |
| DBall.Anarchy 0.1 | 1 | 100% |

Hadur died in 93 of 280 rounds, at a mean tick of 922. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| deewiant.Anomaly 0.2 | 37 | 40% | 128 |
| zyx.mega.YersiniaPestis 3.1 | 34 | 37% | 84 |
| myl.micro.Troodon 1.10 | 9 | 10% | 29 |
| jok.PheonixM 0.1.2 | 6 | 6% | 19 |
| jangs.ns51 1.0 | 4 | 4% | 5 |
| ph.melee.ArcherME 0.3 | 2 | 2% | 7 |
| fullsail.TimbotNoPrediction 1.0 | 1 | 1% | 5 |
| DBall.Anarchy 0.1 | 0 | 0% | 2 |

Posture (Hadur's M records, 265 rounds): 214939 melee ticks, 100119 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 49 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 49 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 68060 sent, 61623 reached their opponent, 8740 virtual hits (14.2% of those reached).

## Melee bench: F30

hadur117.Hadur 3.27bb against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 259 over 8 battles (32.4 per battle, most in one battle 40). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.7 | 81.4 | 133 / 280 | 2.49 | 19.1% | 34731 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 19.1% | 133 |
| darkcanuck.B26354 1.06 | 2.6 | 15.3% | 56 |
| stelo.PastFuture 2.3.2 | 3.1 | 14.2% | 31 |
| oog.melee.Capulet 1.2 | 3.3 | 14.5% | 40 |
| tripphippy.Alice 1.1 | 5.5 | 9.5% | 8 |
| intruder.PrairieWolf 2.61 | 5.9 | 9.5% | 8 |
| ntc.Opposite 1.5 | 6.9 | 8.2% | 0 |
| fowl3628800.LightningBolt 2.6.0 | 7.8 | 6.9% | 4 |
| GarmBox.Anger 1.0 | 9.0 | 2.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 66.6 | 80.0 | 17 / 35 | 4502 |
| 2 | 1 | 69.2 | 86.8 | 20 / 35 | 4677 |
| 3 | 1 | 66.9 | 82.1 | 20 / 35 | 4227 |
| 4 | 1 | 68.1 | 87.5 | 21 / 35 | 4263 |
| 5 | 1 | 67.8 | 83.9 | 18 / 35 | 4604 |
| 6 | 1 | 65.6 | 78.2 | 13 / 35 | 4242 |
| 7 | 1 | 63.9 | 75.4 | 11 / 35 | 3983 |
| 8 | 1 | 65.6 | 77.5 | 13 / 35 | 4233 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| darkcanuck.B26354 1.06 | 60 | 70% |
| oog.melee.Capulet 1.2 | 45 | 76% |
| stelo.PastFuture 2.3.2 | 36 | 69% |
| intruder.PrairieWolf 2.61 | 15 | 93% |
| tripphippy.Alice 1.1 | 13 | 85% |
| fowl3628800.LightningBolt 2.6.0 | 5 | 100% |
| ntc.Opposite 1.5 | 2 | 100% |

Hadur died in 147 of 280 rounds, at a mean tick of 820. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| darkcanuck.B26354 1.06 | 46 | 31% | 91 |
| oog.melee.Capulet 1.2 | 36 | 24% | 72 |
| stelo.PastFuture 2.3.2 | 31 | 21% | 52 |
| tripphippy.Alice 1.1 | 12 | 8% | 23 |
| ntc.Opposite 1.5 | 9 | 6% | 10 |
| intruder.PrairieWolf 2.61 | 6 | 4% | 20 |
| fowl3628800.LightningBolt 2.6.0 | 5 | 3% | 9 |
| GarmBox.Anger 1.0 | 2 | 1% | 2 |

Posture (Hadur's M records, 266 rounds): 202376 melee ticks, 63881 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 57 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 57 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 58283 sent, 52402 reached their opponent, 8828 virtual hits (16.8% of those reached).

## Melee bench: F31

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 330 over 8 battles (41.3 per battle, most in one battle 45). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 65.7 | 81.2 | 108 / 280 | 2.69 | 16.6% | 31320 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| abc.Shadow 3.84i | 1.4 | 17.2% | 104 |
| hadur117.Hadur 3.27bb | 1.6 | 16.6% | 108 |
| gh.mini.Griezel 0.2 | 3.5 | 13.0% | 47 |
| d414.nano.Quantum 1.0.0 | 4.0 | 11.9% | 11 |
| spinnercat.micro.Tyger 0.1 | 4.6 | 10.8% | 6 |
| gh.nano.Grofvuil 0.2 | 5.9 | 8.9% | 3 |
| timmit.nano.TimDog 0.33 | 7.3 | 6.8% | 1 |
| fm.mammillarias 1.3 | 8.1 | 5.4% | 0 |
| Gecko.ultimateGeckoBot 1.0 | 9.0 | 4.9% | 0 |
| tlp.ThreeLeggedPig 1 | 9.6 | 4.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 67.7 | 84.8 | 17 / 35 | 4302 |
| 2 | 2 | 65.6 | 80.0 | 12 / 35 | 3935 |
| 3 | 1 | 65.9 | 82.2 | 13 / 35 | 4034 |
| 4 | 2 | 66.0 | 82.5 | 13 / 35 | 3748 |
| 5 | 2 | 64.5 | 77.1 | 13 / 35 | 3901 |
| 6 | 1 | 67.0 | 85.7 | 17 / 35 | 3924 |
| 7 | 2 | 65.2 | 77.5 | 13 / 35 | 3977 |
| 8 | 2 | 64.1 | 79.7 | 10 / 35 | 3499 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| abc.Shadow 3.84i | 81 | 57% |
| gh.mini.Griezel 0.2 | 46 | 72% |
| d414.nano.Quantum 1.0.0 | 16 | 88% |
| spinnercat.micro.Tyger 0.1 | 11 | 82% |
| gh.nano.Grofvuil 0.2 | 5 | 80% |
| timmit.nano.TimDog 0.33 | 2 | 100% |

Hadur died in 172 of 280 rounds, at a mean tick of 830. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| abc.Shadow 3.84i | 69 | 40% | 114 |
| gh.mini.Griezel 0.2 | 53 | 31% | 83 |
| d414.nano.Quantum 1.0.0 | 14 | 8% | 23 |
| spinnercat.micro.Tyger 0.1 | 10 | 6% | 22 |
| timmit.nano.TimDog 0.33 | 9 | 5% | 12 |
| gh.nano.Grofvuil 0.2 | 7 | 4% | 14 |
| fm.mammillarias 1.3 | 7 | 4% | 7 |
| Gecko.ultimateGeckoBot 1.0 | 2 | 1% | 2 |
| tlp.ThreeLeggedPig 1 | 1 | 1% | 2 |

Posture (Hadur's M records, 266 rounds): 200942 melee ticks, 53576 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 48 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 48 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 63095 sent, 56516 reached their opponent, 8710 virtual hits (15.4% of those reached).

## Melee bench: F32

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 341 over 8 battles (42.6 per battle, most in one battle 49). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.1 | 93.7 | 212 / 280 | 1.57 | 20.2% | 40060 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 20.2% | 212 |
| kawigi.sbf.FloodHT 0.9.2 | 2.0 | 14.3% | 39 |
| apc.botM 3.0 | 3.4 | 11.5% | 9 |
| lxx.ConceptA 0.8 | 4.3 | 10.6% | 4 |
| vjik.UnViolation 1.1 | 4.9 | 9.5% | 8 |
| bayen.UbaMicro 1.4 | 5.6 | 8.9% | 2 |
| panzer.Panzer 0.2 | 7.8 | 7.1% | 0 |
| yk.JahMicro 1.0 | 8.0 | 6.9% | 4 |
| conscience.Electron 1.3g | 8.4 | 6.2% | 1 |
| donjezza.Jezza 1.0 | 9.8 | 4.9% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.4 | 94.6 | 25 / 35 | 5176 |
| 2 | 1 | 70.9 | 94.9 | 28 / 35 | 5343 |
| 3 | 1 | 69.7 | 92.4 | 26 / 35 | 4833 |
| 4 | 1 | 70.1 | 94.9 | 28 / 35 | 4645 |
| 5 | 1 | 70.2 | 94.3 | 27 / 35 | 4776 |
| 6 | 1 | 70.5 | 95.6 | 28 / 35 | 4996 |
| 7 | 1 | 70.2 | 90.8 | 26 / 35 | 5359 |
| 8 | 1 | 69.3 | 92.1 | 24 / 35 | 4932 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kawigi.sbf.FloodHT 0.9.2 | 120 | 81% |
| apc.botM 3.0 | 51 | 94% |
| yk.JahMicro 1.0 | 19 | 89% |
| lxx.ConceptA 0.8 | 19 | 89% |
| vjik.UnViolation 1.1 | 15 | 100% |
| donjezza.Jezza 1.0 | 8 | 100% |
| bayen.UbaMicro 1.4 | 8 | 100% |
| panzer.Panzer 0.2 | 2 | 100% |

Hadur died in 69 of 280 rounds, at a mean tick of 777. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kawigi.sbf.FloodHT 0.9.2 | 32 | 46% | 131 |
| lxx.ConceptA 0.8 | 10 | 14% | 21 |
| apc.botM 3.0 | 7 | 10% | 53 |
| bayen.UbaMicro 1.4 | 7 | 10% | 15 |
| yk.JahMicro 1.0 | 4 | 6% | 15 |
| conscience.Electron 1.3g | 4 | 6% | 6 |
| vjik.UnViolation 1.1 | 3 | 4% | 27 |
| panzer.Panzer 0.2 | 2 | 3% | 4 |
| donjezza.Jezza 1.0 | 0 | 0% | 4 |

Posture (Hadur's M records, 265 rounds): 164690 melee ticks, 82859 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 66 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 66 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 54872 sent, 48374 reached their opponent, 8181 virtual hits (16.9% of those reached).

## Melee bench: F33

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 322 over 8 battles (40.3 per battle, most in one battle 48). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.0 | 88.6 | 175 / 280 | 2.03 | 19.5% | 39974 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 19.5% | 175 |
| maribo.Quester 0.3 | 2.0 | 15.9% | 50 |
| sheldor.melee.nano.NaturalScience 1.2.1 | 3.1 | 13.0% | 26 |
| labg.Cataclysm 2.05 | 4.6 | 10.5% | 14 |
| gre.svman4.Leonidas 1.3.2 | 4.6 | 10.7% | 9 |
| baal.nano.N 1.42 | 5.9 | 9.2% | 1 |
| kinsen.melee.Angsaichmophobia 1.8c | 6.8 | 7.9% | 5 |
| zyx.micro.Ant 1.1 | 8.4 | 5.4% | 0 |
| sanja.First 0.1 | 8.6 | 4.8% | 0 |
| com.blogspot.malinkody.DestrobotMalin 1.0 | 10.0 | 3.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.9 | 91.4 | 24 / 35 | 5108 |
| 2 | 1 | 69.9 | 87.0 | 23 / 35 | 4831 |
| 3 | 1 | 68.8 | 86.7 | 20 / 35 | 4704 |
| 4 | 1 | 68.4 | 85.1 | 21 / 35 | 4538 |
| 5 | 1 | 70.7 | 91.4 | 24 / 35 | 5149 |
| 6 | 1 | 71.3 | 90.5 | 25 / 35 | 5366 |
| 7 | 1 | 68.9 | 86.7 | 16 / 35 | 4897 |
| 8 | 1 | 70.7 | 90.2 | 22 / 35 | 5381 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| maribo.Quester 0.3 | 93 | 82% |
| sheldor.melee.nano.NaturalScience 1.2.1 | 63 | 86% |
| gre.svman4.Leonidas 1.3.2 | 28 | 86% |
| labg.Cataclysm 2.05 | 12 | 83% |
| baal.nano.N 1.42 | 6 | 100% |
| kinsen.melee.Angsaichmophobia 1.8c | 3 | 100% |
| sanja.First 0.1 | 1 | 100% |
| com.blogspot.malinkody.DestrobotMalin 1.0 | 1 | 100% |

Hadur died in 105 of 280 rounds, at a mean tick of 924. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| maribo.Quester 0.3 | 37 | 35% | 104 |
| gre.svman4.Leonidas 1.3.2 | 21 | 20% | 34 |
| labg.Cataclysm 2.05 | 15 | 14% | 38 |
| sheldor.melee.nano.NaturalScience 1.2.1 | 14 | 13% | 65 |
| kinsen.melee.Angsaichmophobia 1.8c | 9 | 9% | 14 |
| baal.nano.N 1.42 | 6 | 6% | 20 |
| zyx.micro.Ant 1.1 | 2 | 2% | 3 |
| sanja.First 0.1 | 1 | 1% | 2 |

Posture (Hadur's M records, 267 rounds): 226337 melee ticks, 77724 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 62 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 62 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 70838 sent, 64343 reached their opponent, 8811 virtual hits (13.7% of those reached).

## Melee bench: F34

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 313 over 8 battles (39.1 per battle, most in one battle 44). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.1 | 90.6 | 173 / 280 | 1.85 | 20.1% | 46188 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 20.1% | 173 |
| kid.Gladiator .7.2 | 2.4 | 15.7% | 42 |
| stelo.Spread 0.9 | 2.6 | 15.7% | 51 |
| jcs.Seth 1.8 | 4.1 | 11.2% | 14 |
| tcf.Reach 3 | 5.3 | 10.0% | 2 |
| cli.Dancer 1.1 | 5.6 | 9.4% | 0 |
| ratosh.Wesco 1.4 | 7.0 | 7.3% | 0 |
| amk.Punbot.Punbot 0.01 | 8.0 | 4.5% | 0 |
| sample.VelociRobot 1.0 | 9.1 | 3.3% | 0 |
| sample.RamFire 1.0 | 9.9 | 2.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.2 | 90.5 | 22 / 35 | 5628 |
| 2 | 1 | 73.1 | 96.2 | 27 / 35 | 6120 |
| 3 | 1 | 70.8 | 90.8 | 19 / 35 | 5684 |
| 4 | 1 | 70.5 | 90.8 | 17 / 35 | 5657 |
| 5 | 1 | 71.5 | 90.5 | 22 / 35 | 6030 |
| 6 | 1 | 70.0 | 86.7 | 22 / 35 | 5621 |
| 7 | 1 | 71.3 | 90.8 | 23 / 35 | 5846 |
| 8 | 1 | 70.4 | 88.6 | 21 / 35 | 5602 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| stelo.Spread 0.9 | 94 | 74% |
| kid.Gladiator .7.2 | 90 | 76% |
| jcs.Seth 1.8 | 15 | 80% |
| tcf.Reach 3 | 12 | 92% |
| cli.Dancer 1.1 | 6 | 100% |
| ratosh.Wesco 1.4 | 5 | 100% |
| sample.VelociRobot 1.0 | 1 | 100% |

Hadur died in 109 of 280 rounds, at a mean tick of 1032. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| stelo.Spread 0.9 | 45 | 41% | 120 |
| kid.Gladiator .7.2 | 42 | 39% | 96 |
| jcs.Seth 1.8 | 8 | 7% | 26 |
| tcf.Reach 3 | 5 | 5% | 17 |
| cli.Dancer 1.1 | 4 | 4% | 10 |
| ratosh.Wesco 1.4 | 3 | 3% | 6 |
| sample.VelociRobot 1.0 | 0 | 0% | 4 |
2 death(s) with no robot to name.

Posture (Hadur's M records, 266 rounds): 215097 melee ticks, 108957 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 35 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 35 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 1.

Targeting waves (266 rounds): 65248 sent, 58785 reached their opponent, 9101 virtual hits (15.5% of those reached).

## Melee bench: F35

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 236 over 8 battles (29.5 per battle, most in one battle 42). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.6 | 84.8 | 94 / 280 | 2.37 | 17.0% | 32516 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| cz.libors.Ogi v1 | 1.0 | 18.8% | 147 |
| hadur117.Hadur 3.27bb | 2.0 | 17.0% | 94 |
| gh.mini.Gruwel 0.9 | 3.4 | 12.8% | 23 |
| dmh.robocode.robot.BlackDeath 9.2 | 4.1 | 12.0% | 12 |
| rz.HawkOnFire 0.1 | 4.5 | 11.5% | 5 |
| wit.Chuliath 1.0 | 6.1 | 6.8% | 0 |
| amk.ShizzleStiX.ShizzleStiX 0.6 | 7.4 | 5.8% | 0 |
| myl.nano.KomoriNinja 1.1 | 8.1 | 5.3% | 0 |
| dans.Cinnamon 1.2 | 8.9 | 5.2% | 0 |
| stelo.MyAgileRobot 0.2 | 9.5 | 4.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 67.4 | 85.4 | 16 / 35 | 4263 |
| 2 | 2 | 66.1 | 84.1 | 12 / 35 | 3939 |
| 3 | 2 | 66.4 | 86.3 | 8 / 35 | 3937 |
| 4 | 2 | 66.6 | 84.4 | 12 / 35 | 4046 |
| 5 | 2 | 67.3 | 85.1 | 16 / 35 | 4229 |
| 6 | 2 | 65.0 | 79.7 | 8 / 35 | 4036 |
| 7 | 2 | 66.9 | 86.3 | 10 / 35 | 4032 |
| 8 | 2 | 67.1 | 86.7 | 12 / 35 | 4034 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| cz.libors.Ogi v1 | 116 | 41% |
| gh.mini.Gruwel 0.9 | 27 | 56% |
| dmh.robocode.robot.BlackDeath 9.2 | 24 | 79% |
| rz.HawkOnFire 0.1 | 14 | 79% |
| wit.Chuliath 1.0 | 1 | 100% |

Hadur died in 188 of 280 rounds, at a mean tick of 1042. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| cz.libors.Ogi v1 | 101 | 54% | 153 |
| gh.mini.Gruwel 0.9 | 30 | 16% | 47 |
| dmh.robocode.robot.BlackDeath 9.2 | 27 | 14% | 39 |
| rz.HawkOnFire 0.1 | 15 | 8% | 23 |
| amk.ShizzleStiX.ShizzleStiX 0.6 | 7 | 4% | 8 |
| wit.Chuliath 1.0 | 5 | 3% | 7 |
| myl.nano.KomoriNinja 1.1 | 1 | 1% | 2 |
| stelo.MyAgileRobot 0.2 | 1 | 1% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 267 rounds): 192721 melee ticks, 126856 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 32 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 32 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 58289 sent, 51538 reached their opponent, 7575 virtual hits (14.7% of those reached).

## Melee bench: F36

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 379 over 8 battles (47.4 per battle, most in one battle 55). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.1 | 94.0 | 227 / 280 | 1.54 | 21.6% | 46413 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 21.6% | 227 |
| alpha.RainingFire 1.0 | 2.5 | 12.6% | 19 |
| bzdp.Pansy 2.1 | 3.1 | 11.4% | 10 |
| mz.Cork 0.1 | 4.5 | 10.7% | 5 |
| bvh.micro.Freya 0.3 | 4.6 | 10.7% | 5 |
| m3thos.Eva02 0.7.1 | 6.0 | 9.6% | 10 |
| bvh.mini.Fenrir 0.39 | 6.3 | 9.3% | 3 |
| squidM.TentalceMeleeNano 1.1 | 8.1 | 5.5% | 0 |
| dl.BetterWalls 1.0 | 8.9 | 5.3% | 1 |
| sample.MyFirstRobot 1.0 | 10.0 | 3.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.1 | 94.0 | 29 / 35 | 5844 |
| 2 | 1 | 72.0 | 94.0 | 28 / 35 | 5791 |
| 3 | 1 | 72.7 | 96.5 | 30 / 35 | 5584 |
| 4 | 1 | 71.3 | 91.7 | 27 / 35 | 5592 |
| 5 | 1 | 71.9 | 93.3 | 27 / 35 | 5685 |
| 6 | 1 | 72.3 | 94.3 | 29 / 35 | 5982 |
| 7 | 1 | 72.1 | 94.9 | 30 / 35 | 5712 |
| 8 | 1 | 72.2 | 93.7 | 27 / 35 | 6223 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| bzdp.Pansy 2.1 | 56 | 95% |
| alpha.RainingFire 1.0 | 52 | 90% |
| bvh.micro.Freya 0.3 | 51 | 96% |
| mz.Cork 0.1 | 41 | 95% |
| m3thos.Eva02 0.7.1 | 20 | 90% |
| bvh.mini.Fenrir 0.39 | 15 | 93% |
| dl.BetterWalls 1.0 | 7 | 100% |

Hadur died in 53 of 280 rounds, at a mean tick of 760. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| alpha.RainingFire 1.0 | 14 | 26% | 61 |
| bzdp.Pansy 2.1 | 9 | 17% | 58 |
| bvh.micro.Freya 0.3 | 7 | 13% | 47 |
| m3thos.Eva02 0.7.1 | 7 | 13% | 31 |
| bvh.mini.Fenrir 0.39 | 7 | 13% | 23 |
| mz.Cork 0.1 | 6 | 11% | 41 |
| squidM.TentalceMeleeNano 1.1 | 3 | 6% | 6 |
| dl.BetterWalls 1.0 | 0 | 0% | 12 |
| sample.MyFirstRobot 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 264 rounds): 184235 melee ticks, 65949 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 38 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 38 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 62555 sent, 56225 reached their opponent, 10579 virtual hits (18.8% of those reached).

## Melee bench: F37

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 356 over 8 battles (44.5 per battle, most in one battle 55). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.9 | 88.8 | 221 / 280 | 2.00 | 19.7% | 46360 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 19.7% | 221 |
| com.syncleus.robocode.Dreadnaught 0.1 | 3.6 | 10.4% | 6 |
| germ.TheMind .2 | 3.6 | 10.3% | 7 |
| EBBU.Sim2 1.02 | 4.5 | 9.8% | 5 |
| stelo.UntouchableNano 1.3 | 5.5 | 9.1% | 9 |
| agrach.Dalek 1.0 | 6.1 | 8.9% | 10 |
| lmk.ACPFinal 0.1 | 6.5 | 8.3% | 7 |
| mb.Beast 0.1 | 6.9 | 8.6% | 12 |
| mn.nano.perceptual.Impact 1.3.0 | 7.5 | 8.1% | 0 |
| skm.Ryubot 1.0 | 9.8 | 6.8% | 3 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.1 | 86.3 | 25 / 35 | 5602 |
| 2 | 1 | 68.1 | 86.0 | 26 / 35 | 5683 |
| 3 | 1 | 72.2 | 99.0 | 33 / 35 | 6666 |
| 4 | 1 | 69.1 | 87.9 | 28 / 35 | 5973 |
| 5 | 1 | 67.4 | 83.8 | 25 / 35 | 5719 |
| 6 | 1 | 68.6 | 88.6 | 27 / 35 | 5504 |
| 7 | 1 | 69.6 | 91.4 | 28 / 35 | 5731 |
| 8 | 1 | 68.5 | 87.6 | 29 / 35 | 5482 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| stelo.UntouchableNano 1.3 | 41 | 98% |
| agrach.Dalek 1.0 | 33 | 94% |
| EBBU.Sim2 1.02 | 32 | 97% |
| germ.TheMind .2 | 29 | 100% |
| com.syncleus.robocode.Dreadnaught 0.1 | 28 | 96% |
| mb.Beast 0.1 | 28 | 100% |
| lmk.ACPFinal 0.1 | 21 | 100% |
| skm.Ryubot 1.0 | 12 | 100% |
| mn.nano.perceptual.Impact 1.3.0 | 2 | 100% |

Hadur died in 60 of 280 rounds, at a mean tick of 371. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| mn.nano.perceptual.Impact 1.3.0 | 14 | 23% | 24 |
| com.syncleus.robocode.Dreadnaught 0.1 | 11 | 18% | 47 |
| EBBU.Sim2 1.02 | 7 | 12% | 34 |
| lmk.ACPFinal 0.1 | 7 | 12% | 31 |
| stelo.UntouchableNano 1.3 | 6 | 10% | 38 |
| agrach.Dalek 1.0 | 5 | 8% | 44 |
| germ.TheMind .2 | 5 | 8% | 23 |
| mb.Beast 0.1 | 4 | 7% | 29 |
| skm.Ryubot 1.0 | 1 | 2% | 5 |

Posture (Hadur's M records, 265 rounds): 123994 melee ticks, 30563 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 49 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 49 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 40972 sent, 34836 reached their opponent, 9635 virtual hits (27.7% of those reached).

## Melee bench: F38

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 308 over 8 battles (38.5 per battle, most in one battle 47). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.3 | 88.3 | 163 / 280 | 2.05 | 19.1% | 40670 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.1 | 19.1% | 163 |
| justin.Mallais 14.0 | 1.9 | 15.6% | 62 |
| bvh.mini.Freya 0.55 | 3.4 | 12.8% | 14 |
| bts.mega.Gnarly 1.4 | 4.1 | 11.4% | 23 |
| kdf.KoulDestroyer 1.0 | 5.3 | 9.8% | 5 |
| cs.Wren 1.0 | 5.4 | 9.8% | 6 |
| davidalves.net.DuelistNanoMelee 1.01 | 7.3 | 8.0% | 3 |
| kawigi.spare.SpareParts 0.7.6nosnd | 7.8 | 6.1% | 4 |
| matt.UnderDark3 2.4.34 | 9.1 | 4.0% | 0 |
| bzdp.BoxCar 2.0 | 9.8 | 3.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.8 | 89.2 | 20 / 35 | 5179 |
| 2 | 1 | 70.7 | 93.0 | 24 / 35 | 5256 |
| 3 | 1 | 70.8 | 92.7 | 25 / 35 | 5135 |
| 4 | 2 | 66.3 | 83.2 | 14 / 35 | 4215 |
| 5 | 1 | 70.5 | 90.5 | 21 / 35 | 5896 |
| 6 | 1 | 68.1 | 81.9 | 18 / 35 | 5134 |
| 7 | 1 | 68.4 | 85.4 | 19 / 35 | 4962 |
| 8 | 1 | 69.5 | 90.8 | 22 / 35 | 4893 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| justin.Mallais 14.0 | 100 | 79% |
| bvh.mini.Freya 0.55 | 34 | 76% |
| bts.mega.Gnarly 1.4 | 33 | 76% |
| cs.Wren 1.0 | 14 | 93% |
| kdf.KoulDestroyer 1.0 | 12 | 83% |
| davidalves.net.DuelistNanoMelee 1.01 | 7 | 86% |
| kawigi.spare.SpareParts 0.7.6nosnd | 4 | 50% |
| matt.UnderDark3 2.4.34 | 2 | 100% |

Hadur died in 117 of 280 rounds, at a mean tick of 769. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| justin.Mallais 14.0 | 45 | 38% | 124 |
| bts.mega.Gnarly 1.4 | 22 | 19% | 53 |
| bvh.mini.Freya 0.55 | 19 | 16% | 33 |
| kdf.KoulDestroyer 1.0 | 12 | 10% | 24 |
| cs.Wren 1.0 | 12 | 10% | 21 |
| kawigi.spare.SpareParts 0.7.6nosnd | 5 | 4% | 9 |
| davidalves.net.DuelistNanoMelee 1.01 | 1 | 1% | 9 |
| matt.UnderDark3 2.4.34 | 1 | 1% | 6 |
| bzdp.BoxCar 2.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 267 rounds): 182096 melee ticks, 62609 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 82 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 82 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 58530 sent, 51551 reached their opponent, 10252 virtual hits (19.9% of those reached).

## Melee bench: F39

hadur117.Hadur 3.27bb against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 308 over 8 battles (38.5 per battle, most in one battle 45). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.0 | 92.1 | 201 / 280 | 1.64 | 22.8% | 46688 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 22.8% | 201 |
| bvh.fry.Freya 0.82 | 2.1 | 15.7% | 12 |
| az.Ololobot 0.2.4 | 2.9 | 14.7% | 58 |
| winamp32.micro.MicroMacro 1.0 | 4.9 | 9.1% | 2 |
| gimp.GimpBot 0.1 | 5.1 | 8.9% | 0 |
| apollokidd.ApolloKidd 0.9 | 5.5 | 8.8% | 3 |
| stelo.SoRobotNanoMelee 1.2 | 6.8 | 7.5% | 4 |
| whitesquare.robots.SkynetAdvanced 1.1 | 8.0 | 6.8% | 0 |
| dcs.Eater_of_Worlds 1.1.3-A | 8.8 | 5.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.2 | 93.6 | 26 / 35 | 5715 |
| 2 | 1 | 72.7 | 94.3 | 29 / 35 | 6596 |
| 3 | 1 | 71.0 | 92.1 | 27 / 35 | 5686 |
| 4 | 1 | 70.7 | 92.9 | 23 / 35 | 5687 |
| 5 | 1 | 69.3 | 87.5 | 19 / 35 | 5687 |
| 6 | 1 | 70.9 | 91.4 | 24 / 35 | 5827 |
| 7 | 1 | 71.4 | 91.1 | 27 / 35 | 5993 |
| 8 | 1 | 70.9 | 93.6 | 26 / 35 | 5497 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| az.Ololobot 0.2.4 | 112 | 71% |
| bvh.fry.Freya 0.82 | 94 | 97% |
| winamp32.micro.MicroMacro 1.0 | 10 | 100% |
| gimp.GimpBot 0.1 | 10 | 100% |
| stelo.SoRobotNanoMelee 1.2 | 8 | 100% |
| apollokidd.ApolloKidd 0.9 | 1 | 100% |
| dcs.Eater_of_Worlds 1.1.3-A | 1 | 100% |

Hadur died in 79 of 280 rounds, at a mean tick of 1129. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| az.Ololobot 0.2.4 | 44 | 56% | 136 |
| bvh.fry.Freya 0.82 | 19 | 24% | 80 |
| apollokidd.ApolloKidd 0.9 | 6 | 8% | 13 |
| gimp.GimpBot 0.1 | 4 | 5% | 21 |
| winamp32.micro.MicroMacro 1.0 | 3 | 4% | 16 |
| dcs.Eater_of_Worlds 1.1.3-A | 2 | 3% | 5 |
| whitesquare.robots.SkynetAdvanced 1.1 | 1 | 1% | 2 |
| stelo.SoRobotNanoMelee 1.2 | 0 | 0% | 5 |

Posture (Hadur's M records, 266 rounds): 206322 melee ticks, 118363 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 62 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 62 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 59423 sent, 53701 reached their opponent, 9501 virtual hits (17.7% of those reached).

## Melee bench: F40

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 378 over 8 battles (47.3 per battle, most in one battle 58). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.1 | 91.6 | 196 / 280 | 1.75 | 20.6% | 43924 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 20.6% | 196 |
| kawigi.mini.Coriantumr 1.1 | 2.1 | 14.3% | 38 |
| kano.gamma.KanoGamma 1.8 | 2.9 | 12.6% | 23 |
| mz.AntiGrav 1.0 | 4.5 | 10.9% | 9 |
| Polkwane.SmashMelee 1.0 | 4.8 | 10.5% | 7 |
| stelo.Randomness 1.0 | 6.1 | 8.9% | 5 |
| alpha.BlackIce 1.0 | 6.8 | 8.7% | 2 |
| amk.superstrike.SuperStrike 0.3 | 7.9 | 6.9% | 0 |
| testantiswapgun.AntiSwap 1.0 | 9.3 | 3.4% | 1 |
| sample.Corners 1.0 | 9.8 | 3.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.5 | 96.8 | 29 / 35 | 5605 |
| 2 | 1 | 72.5 | 94.6 | 28 / 35 | 5959 |
| 3 | 1 | 71.1 | 91.1 | 24 / 35 | 5449 |
| 4 | 1 | 71.4 | 90.5 | 25 / 35 | 5697 |
| 5 | 1 | 71.0 | 91.4 | 26 / 35 | 5272 |
| 6 | 1 | 69.2 | 87.6 | 19 / 35 | 4886 |
| 7 | 1 | 71.0 | 93.0 | 24 / 35 | 5285 |
| 8 | 1 | 70.2 | 87.9 | 21 / 35 | 5771 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kawigi.mini.Coriantumr 1.1 | 80 | 85% |
| kano.gamma.KanoGamma 1.8 | 61 | 84% |
| Polkwane.SmashMelee 1.0 | 35 | 94% |
| mz.AntiGrav 1.0 | 22 | 95% |
| stelo.Randomness 1.0 | 15 | 87% |
| alpha.BlackIce 1.0 | 10 | 90% |
| amk.superstrike.SuperStrike 0.3 | 1 | 100% |

Hadur died in 85 of 280 rounds, at a mean tick of 844. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kawigi.mini.Coriantumr 1.1 | 31 | 36% | 87 |
| kano.gamma.KanoGamma 1.8 | 19 | 22% | 63 |
| Polkwane.SmashMelee 1.0 | 12 | 14% | 38 |
| mz.AntiGrav 1.0 | 6 | 7% | 29 |
| alpha.BlackIce 1.0 | 6 | 7% | 20 |
| amk.superstrike.SuperStrike 0.3 | 4 | 5% | 10 |
| stelo.Randomness 1.0 | 3 | 4% | 21 |
| testantiswapgun.AntiSwap 1.0 | 2 | 2% | 4 |
| sample.Corners 1.0 | 1 | 1% | 6 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 268 rounds): 201612 melee ticks, 62102 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 97 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (268 rounds): longest scan gap while four or more were alive 97 ticks (268 rounds over 8); rounds whose longest gap at any count was over 8: 268; robots dropped as dead without a death event: 0.

Targeting waves (268 rounds): 64344 sent, 57615 reached their opponent, 11140 virtual hits (19.3% of those reached).

## Melee bench: F41

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 255 over 8 battles (31.9 per battle, most in one battle 38). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.3 | 88.4 | 163 / 280 | 2.04 | 18.9% | 38037 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 18.9% | 163 |
| eem.EvBotNG v12.8 | 2.0 | 16.0% | 74 |
| lessonz.robocode.Oz 0.5.0 | 3.6 | 12.5% | 15 |
| ary.Swarm 1.1 | 3.6 | 12.4% | 7 |
| simonton.nano.MeleeSeed 1.8 | 4.8 | 10.9% | 17 |
| shrub.Silver v048 | 6.0 | 9.1% | 2 |
| zyx.nano.Ant 1.1 | 7.0 | 7.4% | 0 |
| jsal.Jsalbot 1.0 | 8.4 | 5.1% | 0 |
| stelo.Mirror 1.1 | 8.6 | 5.4% | 2 |
| acogdev.alpha 0.2 | 10.0 | 2.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.7 | 86.7 | 18 / 35 | 4881 |
| 2 | 1 | 68.2 | 85.7 | 13 / 35 | 4690 |
| 3 | 1 | 69.5 | 87.0 | 22 / 35 | 5079 |
| 4 | 1 | 68.8 | 87.6 | 19 / 35 | 4470 |
| 5 | 1 | 69.9 | 91.4 | 23 / 35 | 4606 |
| 6 | 1 | 68.0 | 84.4 | 20 / 35 | 4379 |
| 7 | 1 | 71.2 | 94.9 | 25 / 35 | 5009 |
| 8 | 1 | 70.1 | 89.5 | 23 / 35 | 4923 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.EvBotNG v12.8 | 117 | 74% |
| ary.Swarm 1.1 | 37 | 95% |
| lessonz.robocode.Oz 0.5.0 | 29 | 79% |
| simonton.nano.MeleeSeed 1.8 | 17 | 88% |
| shrub.Silver v048 | 2 | 50% |
| jsal.Jsalbot 1.0 | 2 | 100% |

Hadur died in 117 of 280 rounds, at a mean tick of 891. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.EvBotNG v12.8 | 52 | 44% | 136 |
| lessonz.robocode.Oz 0.5.0 | 21 | 18% | 45 |
| ary.Swarm 1.1 | 20 | 17% | 42 |
| simonton.nano.MeleeSeed 1.8 | 14 | 12% | 27 |
| shrub.Silver v048 | 7 | 6% | 11 |
| stelo.Mirror 1.1 | 2 | 2% | 5 |
| zyx.nano.Ant 1.1 | 1 | 1% | 6 |
| jsal.Jsalbot 1.0 | 0 | 0% | 4 |
| acogdev.alpha 0.2 | 0 | 0% | 2 |

Posture (Hadur's M records, 266 rounds): 199374 melee ticks, 102598 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 72 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 72 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 63639 sent, 56978 reached their opponent, 8406 virtual hits (14.8% of those reached).

## Melee bench: F42

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 292 over 8 battles (36.5 per battle, most in one battle 44). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.6 | 92.5 | 200 / 280 | 1.67 | 20.9% | 49407 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 20.9% | 200 |
| wompi.Wallaby 5.1 | 2.0 | 15.3% | 42 |
| maribo.mini.MiniQuester 0.1 | 3.3 | 13.1% | 11 |
| ara.Shera 0.88 | 3.8 | 12.9% | 27 |
| amz.NanoClone 1.41 | 5.0 | 9.1% | 0 |
| dsw.StaticD 1.0 | 6.9 | 6.6% | 0 |
| maribo.IotaCT 1.1 | 7.3 | 6.3% | 0 |
| stelo.MirrorMicro 1.0 | 7.8 | 6.1% | 0 |
| mme.NikeEnhanced 2.0 | 8.3 | 5.5% | 0 |
| de.simpleworks.robocode.bots.swiBot 1.1 | 9.9 | 4.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.3 | 95.9 | 27 / 35 | 6123 |
| 2 | 1 | 72.5 | 95.6 | 27 / 35 | 6181 |
| 3 | 1 | 71.1 | 91.7 | 24 / 35 | 6124 |
| 4 | 1 | 71.1 | 92.1 | 22 / 35 | 5967 |
| 5 | 1 | 71.3 | 90.8 | 24 / 35 | 6292 |
| 6 | 1 | 73.0 | 95.6 | 30 / 35 | 6832 |
| 7 | 1 | 70.8 | 89.8 | 22 / 35 | 6230 |
| 8 | 1 | 70.2 | 88.9 | 24 / 35 | 5658 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| wompi.Wallaby 5.1 | 130 | 88% |
| maribo.mini.MiniQuester 0.1 | 56 | 96% |
| ara.Shera 0.88 | 33 | 67% |
| dsw.StaticD 1.0 | 7 | 100% |
| amz.NanoClone 1.41 | 1 | 100% |
| maribo.IotaCT 1.1 | 1 | 100% |

Hadur died in 80 of 280 rounds, at a mean tick of 932. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| ara.Shera 0.88 | 31 | 39% | 67 |
| wompi.Wallaby 5.1 | 30 | 38% | 118 |
| maribo.mini.MiniQuester 0.1 | 11 | 14% | 59 |
| dsw.StaticD 1.0 | 4 | 5% | 15 |
| amz.NanoClone 1.41 | 3 | 4% | 8 |
| stelo.MirrorMicro 1.0 | 1 | 1% | 5 |
| maribo.IotaCT 1.1 | 0 | 0% | 4 |
| de.simpleworks.robocode.bots.swiBot 1.1 | 0 | 0% | 3 |
| mme.NikeEnhanced 2.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 266 rounds): 212721 melee ticks, 73694 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 38 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 38 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 1.

Targeting waves (266 rounds): 65161 sent, 58683 reached their opponent, 10841 virtual hits (18.5% of those reached).

## Melee bench: F43

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 261 over 8 battles (32.6 per battle, most in one battle 40). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.4 | 82.0 | 75 / 280 | 2.62 | 16.9% | 36306 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| jk.melee.Neuromancer 7.12 | 1.0 | 20.3% | 170 |
| hadur117.Hadur 3.27bb | 2.0 | 16.9% | 75 |
| brainfade.melee.Dusk 0.44 | 3.1 | 12.7% | 24 |
| dummy.micro.Sparrow 2.5 | 4.3 | 11.3% | 5 |
| wcsv.melee.EngineerMelee 0.1 | 4.8 | 10.5% | 6 |
| Krabb.akim2.Akim2 1.1b | 5.9 | 9.2% | 1 |
| mz.NanoGod 2.02 | 7.3 | 7.7% | 0 |
| jab.DiamondStealer 5 | 7.8 | 7.3% | 0 |
| cvt.Firsty 1.0 | 9.0 | 3.7% | 0 |
| sample.SittingDuck 1.0 | 10.0 | 0.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 67.7 | 82.5 | 6 / 35 | 4721 |
| 2 | 2 | 67.8 | 82.9 | 11 / 35 | 4596 |
| 3 | 2 | 68.3 | 83.8 | 15 / 35 | 4575 |
| 4 | 2 | 68.7 | 85.1 | 13 / 35 | 4761 |
| 5 | 2 | 68.3 | 85.7 | 7 / 35 | 4648 |
| 6 | 2 | 67.2 | 81.6 | 8 / 35 | 4537 |
| 7 | 2 | 65.0 | 74.9 | 6 / 35 | 4106 |
| 8 | 2 | 66.7 | 79.7 | 9 / 35 | 4362 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| jk.melee.Neuromancer 7.12 | 114 | 39% |
| brainfade.melee.Dusk 0.44 | 24 | 58% |
| dummy.micro.Sparrow 2.5 | 11 | 82% |
| wcsv.melee.EngineerMelee 0.1 | 6 | 83% |
| Krabb.akim2.Akim2 1.1b | 2 | 100% |

Hadur died in 206 of 280 rounds, at a mean tick of 1356. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| jk.melee.Neuromancer 7.12 | 110 | 53% | 153 |
| brainfade.melee.Dusk 0.44 | 43 | 21% | 58 |
| dummy.micro.Sparrow 2.5 | 26 | 13% | 36 |
| wcsv.melee.EngineerMelee 0.1 | 18 | 9% | 22 |
| mz.NanoGod 2.02 | 4 | 2% | 4 |
| Krabb.akim2.Akim2 1.1b | 3 | 1% | 6 |
| jab.DiamondStealer 5 | 1 | 0% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 268 rounds): 203439 melee ticks, 222195 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 22 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (268 rounds): longest scan gap while four or more were alive 22 ticks (268 rounds over 8); rounds whose longest gap at any count was over 8: 268; robots dropped as dead without a death event: 0.

Targeting waves (268 rounds): 63027 sent, 56253 reached their opponent, 8980 virtual hits (16.0% of those reached).

## Melee bench: F44

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 305 over 8 battles (38.1 per battle, most in one battle 48). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.7 | 93.1 | 202 / 280 | 1.62 | 21.2% | 47865 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 21.2% | 202 |
| stelo.Liblix 0.3.1 | 2.1 | 15.4% | 46 |
| tzu.TheArtOfWar 1.2 | 2.9 | 14.1% | 22 |
| jwirde.Gort 2.0 | 4.6 | 9.5% | 8 |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 4.6 | 9.2% | 1 |
| disan.Chair 2.2.0 | 6.6 | 7.3% | 1 |
| stf.PanzerGeneral 0.1 | 7.0 | 7.5% | 0 |
| wompi.Quokka 1.6 | 7.1 | 7.0% | 0 |
| sample.Crazy 1.0 | 9.4 | 4.7% | 0 |
| amk.jointstrike.JointStrike 0.2 | 9.6 | 4.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.6 | 90.8 | 24 / 35 | 6104 |
| 2 | 1 | 72.0 | 94.6 | 26 / 35 | 5997 |
| 3 | 1 | 72.7 | 95.9 | 27 / 35 | 6173 |
| 4 | 1 | 70.3 | 87.3 | 24 / 35 | 5721 |
| 5 | 1 | 71.8 | 93.0 | 25 / 35 | 6158 |
| 6 | 1 | 73.2 | 95.9 | 29 / 35 | 6402 |
| 7 | 1 | 72.1 | 95.9 | 27 / 35 | 5778 |
| 8 | 1 | 70.3 | 91.7 | 20 / 35 | 5532 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| stelo.Liblix 0.3.1 | 118 | 84% |
| tzu.TheArtOfWar 1.2 | 81 | 83% |
| jwirde.Gort 2.0 | 14 | 79% |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 10 | 100% |
| disan.Chair 2.2.0 | 10 | 90% |
| wompi.Quokka 1.6 | 3 | 100% |
| stf.PanzerGeneral 0.1 | 2 | 100% |
| amk.jointstrike.JointStrike 0.2 | 1 | 100% |

Hadur died in 78 of 280 rounds, at a mean tick of 933. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| stelo.Liblix 0.3.1 | 36 | 46% | 135 |
| tzu.TheArtOfWar 1.2 | 25 | 32% | 83 |
| jwirde.Gort 2.0 | 6 | 8% | 20 |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 6 | 8% | 18 |
| wompi.Quokka 1.6 | 3 | 4% | 7 |
| disan.Chair 2.2.0 | 1 | 1% | 9 |
| stf.PanzerGeneral 0.1 | 1 | 1% | 4 |
| sample.Crazy 1.0 | 0 | 0% | 1 |
| amk.jointstrike.JointStrike 0.2 | 0 | 0% | 1 |

Posture (Hadur's M records, 265 rounds): 197869 melee ticks, 74541 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 39 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 39 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 67403 sent, 60900 reached their opponent, 11866 virtual hits (19.5% of those reached).

## Melee bench: F45

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 319 over 8 battles (39.9 per battle, most in one battle 45). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.7 | 90.8 | 160 / 280 | 1.83 | 20.7% | 47494 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 20.7% | 160 |
| jje.BagPuss 1.2 | 2.6 | 12.3% | 11 |
| sul.Lunar 1.1 | 3.5 | 10.9% | 15 |
| eem.IWillFireNoBullet v2.8 | 3.9 | 11.0% | 79 |
| myl.nano.Graviton 1.10 | 4.3 | 10.7% | 4 |
| fm.claire 1.7 | 6.3 | 8.6% | 1 |
| hvilela.HVilela 0.9 | 7.0 | 8.3% | 0 |
| pez.mini.ChironexFleckeri 0.5 | 7.6 | 8.2% | 8 |
| wit.Deep7 2.0 | 8.9 | 5.6% | 2 |
| abud.ThirdRobo 1.0 | 10.0 | 3.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.5 | 94.0 | 20 / 35 | 5981 |
| 2 | 1 | 70.6 | 92.1 | 20 / 35 | 5661 |
| 3 | 1 | 71.1 | 91.4 | 22 / 35 | 5819 |
| 4 | 1 | 70.4 | 88.3 | 19 / 35 | 5968 |
| 5 | 1 | 70.0 | 89.2 | 21 / 35 | 5668 |
| 6 | 1 | 71.0 | 91.1 | 20 / 35 | 6102 |
| 7 | 1 | 71.6 | 91.7 | 22 / 35 | 6390 |
| 8 | 1 | 69.7 | 88.3 | 16 / 35 | 5905 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.IWillFireNoBullet v2.8 | 83 | 48% |
| sul.Lunar 1.1 | 42 | 90% |
| jje.BagPuss 1.2 | 41 | 76% |
| myl.nano.Graviton 1.10 | 27 | 96% |
| pez.mini.ChironexFleckeri 0.5 | 16 | 63% |
| wit.Deep7 2.0 | 6 | 100% |
| hvilela.HVilela 0.9 | 5 | 100% |
| fm.claire 1.7 | 4 | 75% |
| abud.ThirdRobo 1.0 | 1 | 100% |

Hadur died in 120 of 280 rounds, at a mean tick of 1734. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.IWillFireNoBullet v2.8 | 54 | 45% | 0 |
| sul.Lunar 1.1 | 19 | 16% | 66 |
| jje.BagPuss 1.2 | 18 | 15% | 91 |
| myl.nano.Graviton 1.10 | 11 | 9% | 43 |
| pez.mini.ChironexFleckeri 0.5 | 9 | 8% | 26 |
| fm.claire 1.7 | 5 | 4% | 16 |
| hvilela.HVilela 0.9 | 4 | 3% | 19 |
| wit.Deep7 2.0 | 0 | 0% | 12 |
| abud.ThirdRobo 1.0 | 0 | 0% | 4 |

Posture (Hadur's M records, 264 rounds): 273851 melee ticks, 127834 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 66 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 66 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 1.

Targeting waves (264 rounds): 79858 sent, 73546 reached their opponent, 10377 virtual hits (14.1% of those reached).

## Melee bench: F46

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 238 over 8 battles (29.8 per battle, most in one battle 38). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.4 | 86.2 | 115 / 280 | 2.24 | 17.5% | 35525 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.3 | 17.5% | 115 |
| rsalesc.melee.Medina 0.4.5 | 2.3 | 16.5% | 92 |
| kc.mini.Mirage 0.2 | 2.5 | 16.4% | 64 |
| mz.MicroSheep 1.0 | 4.3 | 10.1% | 2 |
| cx.Princess 1.0 | 5.1 | 9.4% | 7 |
| sadoner.killer 0.2 | 5.6 | 9.1% | 1 |
| arthord.NanoSatanMelee Beta | 7.1 | 7.4% | 0 |
| jeremyreeder.collective.Prophet 5 | 8.0 | 5.7% | 0 |
| kurios.DOSexe .9a | 8.9 | 5.1% | 0 |
| mbro.Detektor3 0.1.1 | 10.0 | 2.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 67.8 | 85.4 | 18 / 35 | 4719 |
| 2 | 2 | 68.2 | 87.0 | 13 / 35 | 4647 |
| 3 | 2 | 66.5 | 83.8 | 11 / 35 | 4336 |
| 4 | 1 | 66.7 | 83.8 | 15 / 35 | 4557 |
| 5 | 1 | 67.7 | 88.3 | 13 / 35 | 4371 |
| 6 | 1 | 68.0 | 87.9 | 16 / 35 | 4560 |
| 7 | 1 | 67.2 | 84.8 | 15 / 35 | 4295 |
| 8 | 1 | 67.2 | 88.6 | 14 / 35 | 4040 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kc.mini.Mirage 0.2 | 97 | 70% |
| rsalesc.melee.Medina 0.4.5 | 58 | 47% |
| cx.Princess 1.0 | 11 | 82% |
| mz.MicroSheep 1.0 | 7 | 86% |
| sadoner.killer 0.2 | 5 | 80% |
| arthord.NanoSatanMelee Beta | 1 | 100% |

Hadur died in 165 of 280 rounds, at a mean tick of 935. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kc.mini.Mirage 0.2 | 71 | 43% | 137 |
| rsalesc.melee.Medina 0.4.5 | 56 | 34% | 91 |
| sadoner.killer 0.2 | 13 | 8% | 15 |
| cx.Princess 1.0 | 9 | 5% | 13 |
| mz.MicroSheep 1.0 | 7 | 4% | 14 |
| arthord.NanoSatanMelee Beta | 6 | 4% | 7 |
| kurios.DOSexe .9a | 1 | 1% | 1 |
| mbro.Detektor3 0.1.1 | 1 | 1% | 1 |
| jeremyreeder.collective.Prophet 5 | 1 | 1% | 1 |

Posture (Hadur's M records, 267 rounds): 199426 melee ticks, 99634 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 72 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 72 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 1.

Targeting waves (267 rounds): 57018 sent, 50397 reached their opponent, 7121 virtual hits (14.1% of those reached).

