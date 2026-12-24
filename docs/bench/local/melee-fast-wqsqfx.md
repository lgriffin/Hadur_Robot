# Bench suite: melee-census-317.txt

## Melee bench: F01

hadur117.Hadur 3.27.1wqsqfx against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 286 over 8 battles (35.8 per battle, most in one battle 45). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.4 | 90.2 | 158 / 280 | 1.89 | 19.8% | 50116 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1wqsqfx | 1.0 | 19.8% | 158 |
| voidious.Diamond 1.8.28 | 2.0 | 18.2% | 103 |
| sgp.JollyNinja 3.53 | 3.8 | 11.2% | 12 |
| simonton.nano.WeekendObsession_Melee 1.0 | 3.8 | 11.3% | 4 |
| lorneswork.Predator 1.0 | 4.9 | 10.0% | 2 |
| mz.MicroGodMelee 1 | 6.0 | 8.9% | 1 |
| adt.Ar2 1.0 | 6.6 | 7.8% | 1 |
| kawigi.sbf.FloodSonnet 0.9 | 8.1 | 5.5% | 0 |
| skm.butterfly 1.0 | 8.9 | 4.6% | 0 |
| mym.EdgeStalker 1.0 | 10.0 | 3.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.3 | 87.6 | 18 / 35 | 5618 |
| 2 | 1 | 70.5 | 90.8 | 21 / 35 | 6373 |
| 3 | 1 | 70.5 | 92.1 | 17 / 35 | 6207 |
| 4 | 1 | 71.1 | 88.9 | 25 / 35 | 6521 |
| 5 | 1 | 70.4 | 88.3 | 19 / 35 | 6588 |
| 6 | 1 | 69.6 | 88.3 | 18 / 35 | 5968 |
| 7 | 1 | 71.7 | 94.6 | 24 / 35 | 6438 |
| 8 | 1 | 70.4 | 90.8 | 16 / 35 | 6403 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| voidious.Diamond 1.8.28 | 169 | 63% |
| sgp.JollyNinja 3.53 | 24 | 83% |
| simonton.nano.WeekendObsession_Melee 1.0 | 14 | 93% |
| lorneswork.Predator 1.0 | 8 | 88% |
| mz.MicroGodMelee 1 | 6 | 83% |
| adt.Ar2 1.0 | 4 | 100% |
| skm.butterfly 1.0 | 2 | 100% |

Hadur died in 123 of 280 rounds, at a mean tick of 1209. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| voidious.Diamond 1.8.28 | 71 | 58% | 186 |
| sgp.JollyNinja 3.53 | 17 | 14% | 30 |
| simonton.nano.WeekendObsession_Melee 1.0 | 13 | 11% | 22 |
| lorneswork.Predator 1.0 | 8 | 7% | 14 |
| mz.MicroGodMelee 1 | 7 | 6% | 16 |
| adt.Ar2 1.0 | 4 | 3% | 7 |
| mym.EdgeStalker 1.0 | 2 | 2% | 4 |
| kawigi.sbf.FloodSonnet 0.9 | 0 | 0% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 266 rounds): 177922 melee ticks, 309606 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 71 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 71 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 54703 sent, 48409 reached their opponent, 9645 virtual hits (19.9% of those reached).

## Melee bench: F02

hadur117.Hadur 3.27.1wqsqfx against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 309 over 8 battles (38.6 per battle, most in one battle 49). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.0 | 91.5 | 194 / 280 | 1.77 | 21.4% | 52521 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1wqsqfx | 1.0 | 21.4% | 194 |
| pulsar.PulsarMax 0.8.9 | 2.3 | 13.8% | 34 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 3.0 | 12.8% | 21 |
| lrem.micro.SpikeSoldier 0.4 | 4.1 | 11.2% | 3 |
| com.cohesiva.robocode.ManOwaR 1.0 | 4.6 | 10.1% | 11 |
| Noran.BitchingElk 0.054 | 6.4 | 8.3% | 7 |
| fnc.bandit.Bandit 5.2.0 | 7.3 | 7.4% | 2 |
| sch.Simone 0.3d | 7.4 | 7.2% | 6 |
| stelo.PatternRobot 1.0 | 9.1 | 4.6% | 2 |
| fullsail.SweetTea 1.1 | 9.9 | 3.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.9 | 91.1 | 26 / 35 | 7167 |
| 2 | 1 | 71.5 | 89.2 | 23 / 35 | 6648 |
| 3 | 1 | 71.6 | 90.8 | 27 / 35 | 6327 |
| 4 | 1 | 71.3 | 88.9 | 24 / 35 | 6312 |
| 5 | 1 | 72.4 | 94.0 | 25 / 35 | 6423 |
| 6 | 1 | 72.8 | 95.6 | 25 / 35 | 6540 |
| 7 | 1 | 70.5 | 88.3 | 18 / 35 | 6254 |
| 8 | 1 | 72.8 | 94.0 | 26 / 35 | 6850 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| pulsar.PulsarMax 0.8.9 | 82 | 77% |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 57 | 81% |
| com.cohesiva.robocode.ManOwaR 1.0 | 32 | 91% |
| Noran.BitchingElk 0.054 | 24 | 88% |
| lrem.micro.SpikeSoldier 0.4 | 18 | 89% |
| sch.Simone 0.3d | 11 | 82% |
| fnc.bandit.Bandit 5.2.0 | 6 | 100% |
| stelo.PatternRobot 1.0 | 1 | 100% |
| fullsail.SweetTea 1.1 | 1 | 100% |

Hadur died in 86 of 280 rounds, at a mean tick of 943. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pulsar.PulsarMax 0.8.9 | 29 | 34% | 86 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 19 | 22% | 70 |
| com.cohesiva.robocode.ManOwaR 1.0 | 10 | 12% | 42 |
| lrem.micro.SpikeSoldier 0.4 | 9 | 10% | 22 |
| Noran.BitchingElk 0.054 | 8 | 9% | 27 |
| sch.Simone 0.3d | 6 | 7% | 20 |
| fnc.bandit.Bandit 5.2.0 | 4 | 5% | 10 |
| stelo.PatternRobot 1.0 | 1 | 1% | 1 |
| fullsail.SweetTea 1.1 | 0 | 0% | 1 |

Posture (Hadur's M records, 267 rounds): 221412 melee ticks, 74879 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 65 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 65 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 73946 sent, 67993 reached their opponent, 12046 virtual hits (17.7% of those reached).

## Melee bench: F03

hadur117.Hadur 3.27.1wqsqfx against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 233 over 8 battles (29.1 per battle, most in one battle 33). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.1 | 97.7 | 262 / 280 | 1.21 | 23.5% | 65699 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1wqsqfx | 1.0 | 23.5% | 262 |
| radnor.DoctorBob 1.42 | 2.3 | 13.4% | 6 |
| vuen.Cake 2.51 | 3.3 | 12.3% | 8 |
| kawigi.nano.Lib 1.0 | 3.5 | 12.5% | 4 |
| urdos.URDOS 1.3 | 5.9 | 7.7% | 0 |
| adt.Ar1 2.1 | 5.9 | 7.5% | 0 |
| oa.weak.FlyMk1 0.1 | 6.8 | 6.8% | 0 |
| ghent.ArthurPanzergon 1.0.0 | 7.6 | 6.4% | 0 |
| de.simpleworks.robocode.bots.swiBot 1.0 | 9.3 | 5.0% | 0 |
| bwbaugh.nano.Tirunculus 0.0.0a | 9.6 | 4.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.8 | 95.9 | 32 / 35 | 8255 |
| 2 | 1 | 74.8 | 98.4 | 33 / 35 | 8562 |
| 3 | 1 | 73.6 | 96.2 | 32 / 35 | 8057 |
| 4 | 1 | 74.3 | 97.1 | 32 / 35 | 8461 |
| 5 | 1 | 74.4 | 99.4 | 33 / 35 | 8192 |
| 6 | 1 | 73.4 | 94.9 | 31 / 35 | 8080 |
| 7 | 1 | 74.0 | 99.4 | 34 / 35 | 8015 |
| 8 | 1 | 74.7 | 100.0 | 35 / 35 | 8077 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| vuen.Cake 2.51 | 119 | 97% |
| radnor.DoctorBob 1.42 | 99 | 99% |
| kawigi.nano.Lib 1.0 | 41 | 95% |
| oa.weak.FlyMk1 0.1 | 5 | 100% |
| de.simpleworks.robocode.bots.swiBot 1.0 | 2 | 100% |
| adt.Ar1 2.1 | 2 | 100% |
| ghent.ArthurPanzergon 1.0.0 | 1 | 100% |

Hadur died in 18 of 280 rounds, at a mean tick of 674. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| vuen.Cake 2.51 | 5 | 28% | 105 |
| radnor.DoctorBob 1.42 | 4 | 22% | 91 |
| kawigi.nano.Lib 1.0 | 4 | 22% | 44 |
| ghent.ArthurPanzergon 1.0.0 | 2 | 11% | 4 |
| oa.weak.FlyMk1 0.1 | 1 | 6% | 12 |
| adt.Ar1 2.1 | 1 | 6% | 6 |
| bwbaugh.nano.Tirunculus 0.0.0a | 1 | 6% | 3 |
| de.simpleworks.robocode.bots.swiBot 1.0 | 0 | 0% | 5 |
| urdos.URDOS 1.3 | 0 | 0% | 4 |

Posture (Hadur's M records, 264 rounds): 156727 melee ticks, 52647 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 57 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 57 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 46329 sent, 40138 reached their opponent, 12368 virtual hits (30.8% of those reached).

## Melee bench: F04

hadur117.Hadur 3.27.1wqsqfx against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 198 over 8 battles (24.8 per battle, most in one battle 36). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.0 | 89.8 | 97 / 280 | 1.92 | 19.8% | 54208 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.1 | 21.4% | 170 |
| hadur117.Hadur 3.27.1wqsqfx | 1.9 | 19.8% | 97 |
| apc.LeeroyJenkins2 1.0 | 3.0 | 13.1% | 7 |
| TNT.TNT 0.99.1 | 4.0 | 11.0% | 6 |
| josago.Jorgito 0.16 | 5.1 | 9.0% | 0 |
| css.Delitioner 0.11 | 6.0 | 7.5% | 1 |
| tj.zombie1n 1.0.1 | 7.1 | 5.8% | 0 |
| rampancy.Durandal 2.1d | 7.8 | 5.2% | 0 |
| sp.Nanos.Ember 1.1 | 9.5 | 3.6% | 0 |
| spin.Bugstard 0.012b | 9.5 | 3.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 69.3 | 86.3 | 7 / 35 | 6353 |
| 2 | 2 | 71.3 | 91.4 | 13 / 35 | 6647 |
| 3 | 2 | 71.4 | 91.1 | 14 / 35 | 7029 |
| 4 | 2 | 70.5 | 89.2 | 9 / 35 | 6724 |
| 5 | 2 | 71.6 | 89.8 | 11 / 35 | 7039 |
| 6 | 2 | 70.8 | 89.2 | 12 / 35 | 6797 |
| 7 | 1 | 72.2 | 91.4 | 18 / 35 | 7148 |
| 8 | 2 | 70.9 | 89.5 | 13 / 35 | 6471 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 184 | 32% |
| TNT.TNT 0.99.1 | 21 | 81% |
| apc.LeeroyJenkins2 1.0 | 20 | 85% |
| josago.Jorgito 0.16 | 2 | 100% |
| css.Delitioner 0.11 | 2 | 100% |

Hadur died in 184 of 280 rounds, at a mean tick of 2229. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 138 | 75% | 201 |
| apc.LeeroyJenkins2 1.0 | 21 | 11% | 36 |
| TNT.TNT 0.99.1 | 16 | 9% | 31 |
| josago.Jorgito 0.16 | 4 | 2% | 6 |
| css.Delitioner 0.11 | 2 | 1% | 4 |
| rampancy.Durandal 2.1d | 2 | 1% | 2 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 264 rounds): 250528 melee ticks, 346134 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 87 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 87 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 72564 sent, 66407 reached their opponent, 9905 virtual hits (14.9% of those reached).

## Melee bench: F05

hadur117.Hadur 3.27.1wqsqfx against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 202 over 8 battles (25.3 per battle, most in one battle 30). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.0 | 83.4 | 95 / 280 | 2.49 | 17.7% | 42490 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1wqsqfx | 1.6 | 17.7% | 95 |
| cb.fire.Firestarter 2.0f | 2.1 | 16.7% | 102 |
| justin.DemonicRage 3.4 | 2.3 | 16.6% | 66 |
| wompi.Numbat 2.1 | 4.0 | 12.3% | 13 |
| ms.Ares 0.19 | 5.3 | 9.3% | 0 |
| axeBots.HataMoto 3.09 | 5.8 | 8.6% | 4 |
| supersample.SuperBoxBot 1.0 | 7.5 | 5.6% | 0 |
| davidalves.net.DuelistMicroMelee 1.4 | 8.0 | 4.8% | 0 |
| GarmBox.Oranges 1.0 | 8.8 | 4.3% | 0 |
| Queens_teamrobot.UltraRazor 1.0 | 9.8 | 4.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 67.6 | 82.2 | 11 / 35 | 5111 |
| 2 | 1 | 68.8 | 85.1 | 15 / 35 | 5478 |
| 3 | 1 | 68.1 | 85.1 | 13 / 35 | 5160 |
| 4 | 2 | 67.3 | 80.6 | 9 / 35 | 5288 |
| 5 | 1 | 69.9 | 89.2 | 17 / 35 | 5698 |
| 6 | 3 | 67.1 | 80.3 | 10 / 35 | 5194 |
| 7 | 1 | 67.9 | 83.2 | 11 / 35 | 5513 |
| 8 | 2 | 67.2 | 81.6 | 9 / 35 | 5048 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| justin.DemonicRage 3.4 | 75 | 68% |
| cb.fire.Firestarter 2.0f | 57 | 42% |
| wompi.Numbat 2.1 | 17 | 82% |
| axeBots.HataMoto 3.09 | 5 | 100% |
| supersample.SuperBoxBot 1.0 | 1 | 100% |

Hadur died in 185 of 280 rounds, at a mean tick of 1014. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| cb.fire.Firestarter 2.0f | 72 | 39% | 101 |
| justin.DemonicRage 3.4 | 66 | 36% | 114 |
| wompi.Numbat 2.1 | 35 | 19% | 39 |
| axeBots.HataMoto 3.09 | 5 | 3% | 12 |
| ms.Ares 0.19 | 4 | 2% | 8 |
| davidalves.net.DuelistMicroMelee 1.4 | 2 | 1% | 2 |
| Queens_teamrobot.UltraRazor 1.0 | 1 | 1% | 1 |
| supersample.SuperBoxBot 1.0 | 0 | 0% | 2 |

Posture (Hadur's M records, 268 rounds): 203785 melee ticks, 117011 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 64 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (268 rounds): longest scan gap while four or more were alive 64 ticks (268 rounds over 8); rounds whose longest gap at any count was over 8: 268; robots dropped as dead without a death event: 0.

Targeting waves (268 rounds): 59478 sent, 52905 reached their opponent, 9184 virtual hits (17.4% of those reached).

## Melee bench: F06

hadur117.Hadur 3.27.1wqsqfx against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 264 over 8 battles (33.0 per battle, most in one battle 37). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.1 | 94.4 | 231 / 280 | 1.51 | 22.3% | 54728 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1wqsqfx | 1.0 | 22.3% | 231 |
| origin.SleepSiphon 1.7b | 2.5 | 13.6% | 29 |
| jekl.StoneGhost 0.7 | 2.6 | 14.0% | 12 |
| pe.minimelee.SandboxMiniMelee 1.1 | 4.0 | 11.1% | 5 |
| mld.Wisdom 1.0 | 5.0 | 10.1% | 0 |
| gg.Wolverine 2.0 | 5.9 | 8.4% | 1 |
| ers.nano.hawk.HawkLA 3.0m | 7.5 | 6.7% | 1 |
| DBall.NUKE 0.1 | 7.9 | 6.1% | 1 |
| spinnercat.Omen 1.0 | 8.6 | 5.5% | 0 |
| sample.Fire 1.0 | 10.0 | 2.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.7 | 91.4 | 28 / 35 | 6966 |
| 2 | 1 | 74.0 | 97.1 | 30 / 35 | 7191 |
| 3 | 1 | 74.4 | 98.1 | 33 / 35 | 7037 |
| 4 | 1 | 72.8 | 93.7 | 29 / 35 | 6683 |
| 5 | 1 | 73.4 | 95.2 | 30 / 35 | 6764 |
| 6 | 1 | 73.6 | 95.9 | 30 / 35 | 7199 |
| 7 | 1 | 71.9 | 90.8 | 25 / 35 | 6546 |
| 8 | 1 | 72.1 | 92.7 | 26 / 35 | 6342 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| origin.SleepSiphon 1.7b | 105 | 96% |
| jekl.StoneGhost 0.7 | 90 | 96% |
| gg.Wolverine 2.0 | 14 | 93% |
| ers.nano.hawk.HawkLA 3.0m | 10 | 100% |
| mld.Wisdom 1.0 | 10 | 100% |
| pe.minimelee.SandboxMiniMelee 1.1 | 10 | 100% |
| DBall.NUKE 0.1 | 1 | 100% |

Hadur died in 49 of 280 rounds, at a mean tick of 719. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| jekl.StoneGhost 0.7 | 17 | 35% | 78 |
| origin.SleepSiphon 1.7b | 16 | 33% | 99 |
| mld.Wisdom 1.0 | 6 | 12% | 31 |
| pe.minimelee.SandboxMiniMelee 1.1 | 5 | 10% | 33 |
| gg.Wolverine 2.0 | 2 | 4% | 13 |
| spinnercat.Omen 1.0 | 2 | 4% | 3 |
| DBall.NUKE 0.1 | 1 | 2% | 6 |
| ers.nano.hawk.HawkLA 3.0m | 0 | 0% | 17 |

Posture (Hadur's M records, 264 rounds): 181889 melee ticks, 61149 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 40 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 40 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 54508 sent, 48351 reached their opponent, 11351 virtual hits (23.5% of those reached).

## Melee bench: F07

hadur117.Hadur 3.27.1wqsqfx against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 193 over 8 battles (24.1 per battle, most in one battle 27). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 75.0 | 96.6 | 223 / 280 | 1.31 | 23.3% | 63594 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1wqsqfx | 1.0 | 23.3% | 223 |
| rtk.Tachikoma 1.0 | 2.3 | 15.8% | 24 |
| rsalesc.melee.Monk 0.3.6c | 2.8 | 15.5% | 21 |
| oog.melee.CapuletDroid 1.1 | 4.1 | 11.2% | 3 |
| franzor.Lizt 1.3.1 | 4.9 | 10.3% | 10 |
| lrem.micro.MoggFanatic 0.2 | 6.4 | 7.7% | 0 |
| exauge.GateKeeper 1.1.121g | 6.6 | 7.6% | 0 |
| skm.PateranBotlock2 1.0 | 8.0 | 4.6% | 0 |
| sample.Target 1.0 | 9.3 | 2.1% | 0 |
| drd.Dreadknoght 0.9 | 9.8 | 1.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 75.6 | 99.0 | 32 / 35 | 8093 |
| 2 | 1 | 75.1 | 97.1 | 29 / 35 | 7938 |
| 3 | 1 | 75.4 | 98.4 | 30 / 35 | 7709 |
| 4 | 1 | 75.3 | 96.2 | 30 / 35 | 8162 |
| 5 | 1 | 74.7 | 94.9 | 24 / 35 | 8265 |
| 6 | 1 | 74.7 | 95.2 | 25 / 35 | 7854 |
| 7 | 1 | 73.9 | 94.0 | 24 / 35 | 7529 |
| 8 | 1 | 75.2 | 97.8 | 29 / 35 | 8044 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rtk.Tachikoma 1.0 | 133 | 86% |
| rsalesc.melee.Monk 0.3.6c | 66 | 77% |
| franzor.Lizt 1.3.1 | 36 | 75% |
| oog.melee.CapuletDroid 1.1 | 28 | 96% |
| exauge.GateKeeper 1.1.121g | 2 | 100% |

Hadur died in 57 of 280 rounds, at a mean tick of 1567. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rtk.Tachikoma 1.0 | 21 | 37% | 132 |
| rsalesc.melee.Monk 0.3.6c | 18 | 32% | 88 |
| franzor.Lizt 1.3.1 | 10 | 18% | 5 |
| oog.melee.CapuletDroid 1.1 | 4 | 7% | 41 |
| exauge.GateKeeper 1.1.121g | 3 | 5% | 8 |
| lrem.micro.MoggFanatic 0.2 | 1 | 2% | 3 |
| skm.PateranBotlock2 1.0 | 0 | 0% | 1 |
| drd.Dreadknoght 0.9 | 0 | 0% | 1 |

Posture (Hadur's M records, 264 rounds): 226216 melee ticks, 179484 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 48 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 48 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 65556 sent, 59542 reached their opponent, 12462 virtual hits (20.9% of those reached).

## Melee bench: F08

hadur117.Hadur 3.27.1wqsqfx against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 343 over 8 battles (42.9 per battle, most in one battle 53). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.5 | 93.3 | 219 / 280 | 1.61 | 21.4% | 49368 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1wqsqfx | 1.0 | 21.4% | 219 |
| shrub.Vapour v159 | 2.4 | 12.4% | 15 |
| tm.Yuugao 1.0 | 3.0 | 11.9% | 22 |
| Krabb.sliNk.Garm 0.9u | 4.3 | 10.3% | 9 |
| com.spp.robocode.MostlyHarmless 010 | 4.5 | 10.1% | 11 |
| m3thos.Eva00 1.1 | 6.5 | 8.2% | 2 |
| jwst.DAD.DarkAndDarker 1.1 | 6.5 | 8.2% | 4 |
| qualidafial.MajorDick 1.0.1 | 8.0 | 6.7% | 0 |
| zyx.nano.BacillusComma 1.0 | 9.1 | 5.6% | 1 |
| SHAM.WOW 1.4 | 9.8 | 5.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.5 | 94.6 | 27 / 35 | 6221 |
| 2 | 1 | 72.2 | 96.2 | 27 / 35 | 6384 |
| 3 | 1 | 71.3 | 93.0 | 29 / 35 | 6074 |
| 4 | 1 | 71.1 | 90.8 | 28 / 35 | 6025 |
| 5 | 1 | 71.0 | 92.4 | 24 / 35 | 5929 |
| 6 | 1 | 72.3 | 93.7 | 29 / 35 | 6628 |
| 7 | 1 | 71.3 | 91.7 | 28 / 35 | 5851 |
| 8 | 1 | 71.6 | 93.7 | 27 / 35 | 6256 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| shrub.Vapour v159 | 64 | 91% |
| tm.Yuugao 1.0 | 57 | 86% |
| com.spp.robocode.MostlyHarmless 010 | 45 | 93% |
| Krabb.sliNk.Garm 0.9u | 39 | 97% |
| jwst.DAD.DarkAndDarker 1.1 | 14 | 86% |
| m3thos.Eva00 1.1 | 12 | 100% |
| qualidafial.MajorDick 1.0.1 | 4 | 100% |
| zyx.nano.BacillusComma 1.0 | 2 | 100% |
| SHAM.WOW 1.4 | 1 | 100% |

Hadur died in 62 of 280 rounds, at a mean tick of 786. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| tm.Yuugao 1.0 | 21 | 34% | 77 |
| com.spp.robocode.MostlyHarmless 010 | 13 | 21% | 42 |
| Krabb.sliNk.Garm 0.9u | 11 | 18% | 43 |
| shrub.Vapour v159 | 9 | 15% | 73 |
| m3thos.Eva00 1.1 | 3 | 5% | 16 |
| jwst.DAD.DarkAndDarker 1.1 | 2 | 3% | 17 |
| SHAM.WOW 1.4 | 2 | 3% | 6 |
| zyx.nano.BacillusComma 1.0 | 0 | 0% | 2 |
| qualidafial.MajorDick 1.0.1 | 0 | 0% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 263 rounds): 185598 melee ticks, 57552 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 40 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (263 rounds): longest scan gap while four or more were alive 40 ticks (263 rounds over 8); rounds whose longest gap at any count was over 8: 263; robots dropped as dead without a death event: 0.

Targeting waves (263 rounds): 58449 sent, 52302 reached their opponent, 10212 virtual hits (19.5% of those reached).

## Melee bench: F09

hadur117.Hadur 3.27.1wqsqfx against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 255 over 8 battles (31.9 per battle, most in one battle 41). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.7 | 85.4 | 160 / 280 | 2.31 | 18.8% | 40039 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1wqsqfx | 1.0 | 18.8% | 160 |
| positive.Portia 1.26e | 2.0 | 15.5% | 75 |
| kc.micro.Figment 1.0 | 3.0 | 13.6% | 23 |
| pedersen.Grishnakh 1.0 | 4.5 | 10.6% | 15 |
| yagami.Tidus 0.11 | 4.6 | 10.2% | 0 |
| mc2.enemy.Original 0.9 | 5.9 | 9.0% | 6 |
| dft.Calliope 5.6 | 7.1 | 7.2% | 0 |
| step.nanoPri 1.0 | 8.1 | 5.9% | 1 |
| robar.nano.Assertive_Melee 0.2 | 8.9 | 5.0% | 0 |
| rdm.Dueler 0.4x | 9.9 | 4.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.6 | 84.8 | 18 / 35 | 4911 |
| 2 | 1 | 69.7 | 87.0 | 23 / 35 | 5223 |
| 3 | 1 | 68.2 | 85.1 | 17 / 35 | 4855 |
| 4 | 1 | 66.1 | 80.6 | 17 / 35 | 4373 |
| 5 | 1 | 69.2 | 84.8 | 21 / 35 | 5258 |
| 6 | 1 | 68.4 | 85.1 | 19 / 35 | 4805 |
| 7 | 1 | 69.2 | 85.4 | 21 / 35 | 5324 |
| 8 | 1 | 70.4 | 90.5 | 24 / 35 | 5290 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| positive.Portia 1.26e | 89 | 67% |
| kc.micro.Figment 1.0 | 53 | 92% |
| pedersen.Grishnakh 1.0 | 23 | 87% |
| mc2.enemy.Original 0.9 | 15 | 93% |
| yagami.Tidus 0.11 | 13 | 100% |
| dft.Calliope 5.6 | 3 | 100% |
| step.nanoPri 1.0 | 1 | 0% |
| rdm.Dueler 0.4x | 1 | 100% |

Hadur died in 120 of 280 rounds, at a mean tick of 763. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| positive.Portia 1.26e | 52 | 43% | 111 |
| kc.micro.Figment 1.0 | 22 | 18% | 72 |
| pedersen.Grishnakh 1.0 | 13 | 11% | 25 |
| mc2.enemy.Original 0.9 | 12 | 10% | 34 |
| robar.nano.Assertive_Melee 0.2 | 7 | 6% | 7 |
| yagami.Tidus 0.11 | 6 | 5% | 16 |
| step.nanoPri 1.0 | 4 | 3% | 6 |
| dft.Calliope 5.6 | 3 | 3% | 7 |
| rdm.Dueler 0.4x | 1 | 1% | 2 |

Posture (Hadur's M records, 267 rounds): 191821 melee ticks, 84360 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 42 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 41 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 59803 sent, 53911 reached their opponent, 8411 virtual hits (15.6% of those reached).

## Melee bench: F10

hadur117.Hadur 3.27.1wqsqfx against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 315 over 8 battles (39.4 per battle, most in one battle 55). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.1 | 96.7 | 241 / 280 | 1.30 | 22.3% | 55690 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1wqsqfx | 1.0 | 22.3% | 241 |
| DTF.Kludgy 1.2b | 2.4 | 13.6% | 22 |
| ne.Chimera 1.2 | 3.4 | 12.8% | 5 |
| ejb.Polaris 1.0.1 | 3.4 | 12.5% | 9 |
| vStar.RAFzilla 2.15 | 5.4 | 9.9% | 1 |
| tvv.micro.Antares 1.1.1 | 5.5 | 9.5% | 2 |
| kurios.DOSexe .9b | 7.5 | 5.3% | 0 |
| sam.Samspin 1.0 | 8.1 | 5.2% | 0 |
| Grystrion.RandomTrackerNOREV 1.0 | 8.9 | 4.5% | 0 |
| donjezza.Muncho 1.0 | 9.5 | 4.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.9 | 97.8 | 30 / 35 | 6583 |
| 2 | 1 | 73.5 | 98.7 | 33 / 35 | 6859 |
| 3 | 1 | 73.1 | 97.8 | 31 / 35 | 6996 |
| 4 | 1 | 73.3 | 95.6 | 30 / 35 | 7304 |
| 5 | 1 | 71.8 | 91.7 | 25 / 35 | 7038 |
| 6 | 1 | 73.2 | 96.2 | 29 / 35 | 7140 |
| 7 | 1 | 73.8 | 99.4 | 33 / 35 | 7120 |
| 8 | 1 | 72.9 | 96.2 | 30 / 35 | 6650 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| DTF.Kludgy 1.2b | 99 | 84% |
| ejb.Polaris 1.0.1 | 66 | 95% |
| ne.Chimera 1.2 | 61 | 97% |
| vStar.RAFzilla 2.15 | 18 | 100% |
| tvv.micro.Antares 1.1.1 | 8 | 100% |
| donjezza.Muncho 1.0 | 5 | 100% |
| kurios.DOSexe .9b | 5 | 100% |

Hadur died in 39 of 280 rounds, at a mean tick of 931. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| DTF.Kludgy 1.2b | 21 | 54% | 88 |
| ne.Chimera 1.2 | 9 | 23% | 59 |
| ejb.Polaris 1.0.1 | 6 | 15% | 71 |
| vStar.RAFzilla 2.15 | 2 | 5% | 25 |
| tvv.micro.Antares 1.1.1 | 1 | 3% | 13 |
| kurios.DOSexe .9b | 0 | 0% | 16 |
| Grystrion.RandomTrackerNOREV 1.0 | 0 | 0% | 1 |
| donjezza.Muncho 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 264 rounds): 182391 melee ticks, 71162 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 49 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 49 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 56886 sent, 50853 reached their opponent, 10033 virtual hits (19.7% of those reached).

## Melee bench: F11

hadur117.Hadur 3.27.1wqsqfx against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 291 over 8 battles (36.4 per battle, most in one battle 46). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.6 | 85.8 | 156 / 280 | 2.28 | 18.9% | 41793 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1wqsqfx | 1.0 | 18.9% | 156 |
| rz.Aleph 0.34 | 2.0 | 15.6% | 52 |
| cx.mini.Nimrod 0.55 | 3.1 | 12.3% | 25 |
| djc.DynaBot 0.1.1 | 3.9 | 11.3% | 17 |
| rdt199.Warlord 0.73 | 5.6 | 8.8% | 14 |
| br2.MobyDickBot 1.6 | 6.1 | 8.2% | 9 |
| KiraNL.Chupacabra 0.4 | 6.9 | 7.5% | 3 |
| uji.YellohFellah 1.0 | 7.5 | 7.3% | 5 |
| jeremyreeder.Vincent 2011.12.09 | 9.1 | 5.4% | 0 |
| stelo.MirrorNano 1.3 | 9.8 | 4.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.0 | 89.5 | 19 / 35 | 5693 |
| 2 | 1 | 66.8 | 80.6 | 16 / 35 | 4755 |
| 3 | 1 | 66.6 | 81.0 | 16 / 35 | 4766 |
| 4 | 1 | 69.9 | 89.2 | 23 / 35 | 5288 |
| 5 | 1 | 70.5 | 90.2 | 22 / 35 | 5766 |
| 6 | 1 | 67.5 | 81.0 | 17 / 35 | 5143 |
| 7 | 1 | 68.0 | 84.1 | 21 / 35 | 5051 |
| 8 | 1 | 69.8 | 90.8 | 22 / 35 | 5331 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rz.Aleph 0.34 | 96 | 82% |
| djc.DynaBot 0.1.1 | 29 | 79% |
| cx.mini.Nimrod 0.55 | 27 | 81% |
| br2.MobyDickBot 1.6 | 16 | 88% |
| rdt199.Warlord 0.73 | 13 | 62% |
| uji.YellohFellah 1.0 | 11 | 82% |
| KiraNL.Chupacabra 0.4 | 1 | 100% |

Hadur died in 124 of 280 rounds, at a mean tick of 827. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rz.Aleph 0.34 | 42 | 34% | 123 |
| rdt199.Warlord 0.73 | 20 | 16% | 31 |
| cx.mini.Nimrod 0.55 | 19 | 15% | 39 |
| djc.DynaBot 0.1.1 | 17 | 14% | 34 |
| KiraNL.Chupacabra 0.4 | 10 | 8% | 14 |
| br2.MobyDickBot 1.6 | 6 | 5% | 18 |
| uji.YellohFellah 1.0 | 5 | 4% | 13 |
| jeremyreeder.Vincent 2011.12.09 | 5 | 4% | 5 |
| stelo.MirrorNano 1.3 | 0 | 0% | 2 |

Posture (Hadur's M records, 264 rounds): 198719 melee ticks, 63984 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 31 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 31 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 61711 sent, 55592 reached their opponent, 8270 virtual hits (14.9% of those reached).

## Melee bench: F12

hadur117.Hadur 3.27.1wqsqfx against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 280 over 8 battles (35.0 per battle, most in one battle 44). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.7 | 89.6 | 191 / 280 | 1.94 | 19.7% | 39693 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1wqsqfx | 1.0 | 19.7% | 191 |
| bts.wiki.RipCurl 0.9b | 2.4 | 13.5% | 31 |
| nat.PallasHawk 1.0 | 3.0 | 12.9% | 32 |
| darkcanuck.Leon 1.01 | 3.8 | 12.2% | 16 |
| brainfade.melee.Genghis 0.36 | 4.9 | 9.7% | 7 |
| jrm.Test0 1.0 | 6.3 | 8.1% | 1 |
| cs.sheldor.Talon 1.1 | 7.1 | 7.1% | 2 |
| jp.Perpy 16.0 | 8.3 | 6.4% | 0 |
| stuff.Vlad 0.1 | 8.9 | 5.3% | 0 |
| jaybot.bots.Oddball 4.0 | 9.5 | 4.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.6 | 92.1 | 26 / 35 | 5091 |
| 2 | 1 | 69.2 | 87.3 | 23 / 35 | 5095 |
| 3 | 1 | 71.0 | 93.3 | 25 / 35 | 5209 |
| 4 | 1 | 69.7 | 88.9 | 23 / 35 | 5061 |
| 5 | 1 | 70.4 | 91.4 | 26 / 35 | 4945 |
| 6 | 1 | 68.8 | 87.0 | 22 / 35 | 4638 |
| 7 | 1 | 68.7 | 87.0 | 22 / 35 | 4819 |
| 8 | 1 | 69.3 | 89.5 | 24 / 35 | 4835 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| bts.wiki.RipCurl 0.9b | 66 | 85% |
| nat.PallasHawk 1.0 | 63 | 84% |
| darkcanuck.Leon 1.01 | 41 | 93% |
| brainfade.melee.Genghis 0.36 | 27 | 93% |
| jaybot.bots.Oddball 4.0 | 9 | 100% |
| cs.sheldor.Talon 1.1 | 5 | 80% |
| jrm.Test0 1.0 | 4 | 100% |
| stuff.Vlad 0.1 | 1 | 100% |
| jp.Perpy 16.0 | 1 | 100% |

Hadur died in 89 of 280 rounds, at a mean tick of 634. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| bts.wiki.RipCurl 0.9b | 27 | 30% | 75 |
| nat.PallasHawk 1.0 | 23 | 26% | 71 |
| brainfade.melee.Genghis 0.36 | 15 | 17% | 25 |
| darkcanuck.Leon 1.01 | 10 | 11% | 64 |
| jrm.Test0 1.0 | 7 | 8% | 15 |
| cs.sheldor.Talon 1.1 | 4 | 4% | 12 |
| jaybot.bots.Oddball 4.0 | 2 | 2% | 8 |
| jp.Perpy 16.0 | 1 | 1% | 4 |
| stuff.Vlad 0.1 | 0 | 0% | 5 |

Posture (Hadur's M records, 265 rounds): 164481 melee ticks, 47794 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 40 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 40 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 54169 sent, 47922 reached their opponent, 8569 virtual hits (17.9% of those reached).

## Melee bench: F13

hadur117.Hadur 3.27.1wqsqfx against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 243 over 8 battles (30.4 per battle, most in one battle 36). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.4 | 85.2 | 144 / 280 | 2.34 | 18.1% | 42229 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1wqsqfx | 1.1 | 18.1% | 144 |
| mn.Combat 3.25.0 | 2.4 | 15.6% | 71 |
| ags.Glacier 0.2.11 | 2.5 | 15.9% | 37 |
| shinh.Entangled 0.3 | 4.0 | 11.8% | 21 |
| gh.micro.Gruweltje 0.7 | 5.0 | 11.1% | 7 |
| apc.Colossus2 0.17 | 6.1 | 8.1% | 0 |
| stelo.Wang 1.0 | 6.9 | 7.0% | 0 |
| maribo.FollowFire 1 | 8.5 | 4.6% | 0 |
| ayk.WallHugger 1.0 | 8.5 | 4.7% | 0 |
| sample.Tracker 1.0 | 10.0 | 3.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.3 | 88.6 | 19 / 35 | 5102 |
| 2 | 1 | 69.6 | 89.8 | 20 / 35 | 5419 |
| 3 | 1 | 68.6 | 85.1 | 17 / 35 | 5443 |
| 4 | 1 | 67.5 | 84.4 | 16 / 35 | 5035 |
| 5 | 1 | 67.7 | 81.3 | 17 / 35 | 5370 |
| 6 | 1 | 68.1 | 85.1 | 18 / 35 | 5221 |
| 7 | 2 | 66.7 | 79.7 | 15 / 35 | 5111 |
| 8 | 1 | 69.7 | 87.3 | 22 / 35 | 5528 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| mn.Combat 3.25.0 | 77 | 74% |
| ags.Glacier 0.2.11 | 64 | 83% |
| shinh.Entangled 0.3 | 23 | 87% |
| gh.micro.Gruweltje 0.7 | 9 | 100% |
| apc.Colossus2 0.17 | 2 | 100% |
| stelo.Wang 1.0 | 2 | 100% |

Hadur died in 136 of 280 rounds, at a mean tick of 805. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| mn.Combat 3.25.0 | 44 | 32% | 98 |
| ags.Glacier 0.2.11 | 43 | 32% | 93 |
| shinh.Entangled 0.3 | 18 | 13% | 43 |
| stelo.Wang 1.0 | 10 | 7% | 12 |
| gh.micro.Gruweltje 0.7 | 9 | 7% | 21 |
| maribo.FollowFire 1 | 8 | 6% | 8 |
| apc.Colossus2 0.17 | 2 | 1% | 3 |
| ayk.WallHugger 1.0 | 2 | 1% | 2 |

Posture (Hadur's M records, 269 rounds): 194567 melee ticks, 80682 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 64 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (269 rounds): longest scan gap while four or more were alive 64 ticks (269 rounds over 8); rounds whose longest gap at any count was over 8: 269; robots dropped as dead without a death event: 0.

Targeting waves (269 rounds): 54147 sent, 47490 reached their opponent, 7851 virtual hits (16.5% of those reached).

## Melee bench: F14

hadur117.Hadur 3.27.1wqsqfx against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 231 over 8 battles (28.9 per battle, most in one battle 34). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.9 | 98.4 | 266 / 280 | 1.13 | 26.2% | 60624 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1wqsqfx | 1.0 | 26.2% | 266 |
| simonton.micro.Sprout 1.1.3 | 2.0 | 15.6% | 6 |
| sanyi.mikrobi.Roberto 1.0 | 3.5 | 11.2% | 2 |
| Lo_Ian.Gandalf_V4 4.0 | 4.1 | 10.5% | 0 |
| sheldor.micro.PointInLineRRAL 1.0 | 5.4 | 9.7% | 4 |
| dmh.robocode.robot.RedDwarf 0.4 | 5.9 | 9.4% | 1 |
| co.edu.usb.rc.LidisTron 1.0 | 6.1 | 9.4% | 1 |
| pa.Improved 1.0 | 8.0 | 6.5% | 0 |
| sample.TrackFire 1.0 | 9.0 | 1.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 75.9 | 100.0 | 35 / 35 | 8076 |
| 2 | 1 | 74.6 | 98.6 | 33 / 35 | 7444 |
| 3 | 1 | 75.2 | 100.0 | 35 / 35 | 7629 |
| 4 | 1 | 74.8 | 98.2 | 33 / 35 | 7720 |
| 5 | 1 | 74.5 | 95.7 | 31 / 35 | 7366 |
| 6 | 1 | 75.3 | 98.6 | 34 / 35 | 7863 |
| 7 | 1 | 74.2 | 98.6 | 33 / 35 | 6902 |
| 8 | 1 | 74.7 | 97.9 | 32 / 35 | 7624 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| simonton.micro.Sprout 1.1.3 | 137 | 99% |
| sanyi.mikrobi.Roberto 1.0 | 55 | 100% |
| sheldor.micro.PointInLineRRAL 1.0 | 52 | 98% |
| co.edu.usb.rc.LidisTron 1.0 | 11 | 100% |
| pa.Improved 1.0 | 8 | 100% |
| dmh.robocode.robot.RedDwarf 0.4 | 5 | 80% |
| Lo_Ian.Gandalf_V4 4.0 | 2 | 100% |

Hadur died in 14 of 280 rounds, at a mean tick of 664. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| simonton.micro.Sprout 1.1.3 | 6 | 43% | 119 |
| dmh.robocode.robot.RedDwarf 0.4 | 3 | 21% | 15 |
| sanyi.mikrobi.Roberto 1.0 | 2 | 14% | 59 |
| sheldor.micro.PointInLineRRAL 1.0 | 2 | 14% | 51 |
| co.edu.usb.rc.LidisTron 1.0 | 1 | 7% | 12 |
| Lo_Ian.Gandalf_V4 4.0 | 0 | 0% | 14 |
| pa.Improved 1.0 | 0 | 0% | 7 |

Posture (Hadur's M records, 264 rounds): 157345 melee ticks, 66751 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 39 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 39 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 44478 sent, 39228 reached their opponent, 11617 virtual hits (29.6% of those reached).

## Melee bench: F15

hadur117.Hadur 3.27.1wqsqfx against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 252 over 8 battles (31.5 per battle, most in one battle 36). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.5 | 93.4 | 211 / 280 | 1.60 | 21.8% | 53052 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1wqsqfx | 1.0 | 21.8% | 211 |
| kawigi.micro.Shiz 1.1 | 2.0 | 14.2% | 15 |
| emp.Yngwie 1.11 | 3.4 | 12.4% | 37 |
| mld.DustBunny 3.8 | 3.6 | 12.3% | 6 |
| kawigi.robot.Girl 1.2 | 5.4 | 9.1% | 9 |
| cb.nano.Insomnia 1.0 | 5.6 | 9.1% | 2 |
| lambdaxy.TBot 0.1 | 7.0 | 7.0% | 0 |
| Grystrion.TrackerWO 1.0 | 8.0 | 6.4% | 0 |
| divineomega.TrialBot 0.003 | 9.4 | 4.1% | 0 |
| com.cgarias.rc.AdvancedTrackerII 1.0 | 9.6 | 3.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.0 | 95.9 | 29 / 35 | 6556 |
| 2 | 1 | 73.0 | 93.0 | 25 / 35 | 7086 |
| 3 | 1 | 72.6 | 92.7 | 25 / 35 | 6894 |
| 4 | 1 | 72.9 | 96.8 | 31 / 35 | 6383 |
| 5 | 1 | 71.5 | 90.8 | 23 / 35 | 6183 |
| 6 | 1 | 71.6 | 91.1 | 24 / 35 | 6485 |
| 7 | 1 | 72.8 | 93.0 | 27 / 35 | 6906 |
| 8 | 1 | 72.4 | 93.7 | 27 / 35 | 6559 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| emp.Yngwie 1.11 | 79 | 84% |
| kawigi.micro.Shiz 1.1 | 66 | 95% |
| mld.DustBunny 3.8 | 52 | 94% |
| kawigi.robot.Girl 1.2 | 33 | 91% |
| Grystrion.TrackerWO 1.0 | 2 | 100% |
| cb.nano.Insomnia 1.0 | 1 | 0% |
| divineomega.TrialBot 0.003 | 1 | 100% |

Hadur died in 69 of 280 rounds, at a mean tick of 979. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| emp.Yngwie 1.11 | 26 | 38% | 105 |
| kawigi.micro.Shiz 1.1 | 16 | 23% | 51 |
| mld.DustBunny 3.8 | 9 | 13% | 52 |
| kawigi.robot.Girl 1.2 | 9 | 13% | 26 |
| cb.nano.Insomnia 1.0 | 6 | 9% | 13 |
| lambdaxy.TBot 0.1 | 2 | 3% | 10 |
| com.cgarias.rc.AdvancedTrackerII 1.0 | 1 | 1% | 1 |
| divineomega.TrialBot 0.003 | 0 | 0% | 16 |
| Grystrion.TrackerWO 1.0 | 0 | 0% | 2 |

Posture (Hadur's M records, 265 rounds): 209181 melee ticks, 70727 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 41 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 41 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 1.

Targeting waves (265 rounds): 64921 sent, 58625 reached their opponent, 10733 virtual hits (18.3% of those reached).

## Melee bench: F16

hadur117.Hadur 3.27.1wqsqfx against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 271 over 8 battles (33.9 per battle, most in one battle 39). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.1 | 93.4 | 210 / 280 | 1.59 | 22.2% | 56652 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1wqsqfx | 1.0 | 22.2% | 210 |
| gh.Griezel 0.5.2 | 2.0 | 16.0% | 43 |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 3.0 | 13.9% | 8 |
| techdude.forest.FlamingForest 1.1 | 4.4 | 10.0% | 14 |
| bvh.fnr.Fenrir 0.36l | 5.0 | 9.1% | 2 |
| tvv.nano.Polaris 1.2 | 5.9 | 8.2% | 1 |
| stelo.IntrinsicVolatility 1.4 | 6.9 | 7.2% | 1 |
| asd.Cthulhu 1.3 | 8.8 | 4.6% | 0 |
| divineomega.DivineBot 1.9.4.5 | 9.0 | 4.6% | 2 |
| repositorio.NanoStep 1.0 | 9.1 | 4.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.9 | 95.6 | 28 / 35 | 7369 |
| 2 | 1 | 72.1 | 89.5 | 22 / 35 | 6914 |
| 3 | 1 | 74.3 | 96.8 | 30 / 35 | 7400 |
| 4 | 1 | 72.8 | 91.4 | 27 / 35 | 6877 |
| 5 | 1 | 73.8 | 95.9 | 30 / 35 | 7287 |
| 6 | 1 | 73.2 | 95.2 | 27 / 35 | 6928 |
| 7 | 1 | 71.5 | 88.9 | 21 / 35 | 6564 |
| 8 | 1 | 73.1 | 94.0 | 25 / 35 | 7313 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| gh.Griezel 0.5.2 | 130 | 86% |
| techdude.forest.FlamingForest 1.1 | 41 | 88% |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 37 | 97% |
| bvh.fnr.Fenrir 0.36l | 18 | 94% |
| divineomega.DivineBot 1.9.4.5 | 4 | 100% |
| stelo.IntrinsicVolatility 1.4 | 3 | 100% |
| tvv.nano.Polaris 1.2 | 1 | 100% |
| asd.Cthulhu 1.3 | 1 | 100% |

Hadur died in 70 of 280 rounds, at a mean tick of 967. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| gh.Griezel 0.5.2 | 27 | 39% | 143 |
| bvh.fnr.Fenrir 0.36l | 14 | 20% | 26 |
| techdude.forest.FlamingForest 1.1 | 13 | 19% | 51 |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 10 | 14% | 37 |
| divineomega.DivineBot 1.9.4.5 | 3 | 4% | 10 |
| stelo.IntrinsicVolatility 1.4 | 1 | 1% | 5 |
| tvv.nano.Polaris 1.2 | 1 | 1% | 5 |
| asd.Cthulhu 1.3 | 1 | 1% | 1 |
| repositorio.NanoStep 1.0 | 0 | 0% | 2 |

Posture (Hadur's M records, 265 rounds): 226375 melee ticks, 88338 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 42 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 42 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 69709 sent, 63847 reached their opponent, 11820 virtual hits (18.5% of those reached).

## Melee bench: F17

hadur117.Hadur 3.27.1wqsqfx against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 279 over 8 battles (34.9 per battle, most in one battle 44). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.6 | 94.2 | 221 / 280 | 1.52 | 22.8% | 61015 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1wqsqfx | 1.0 | 22.8% | 221 |
| et.Predator 1.8 | 2.1 | 13.2% | 13 |
| oog.melee.Mercutio 1.0 | 3.5 | 12.0% | 25 |
| cx.BlestPain 1.41 | 3.6 | 11.8% | 15 |
| ahf.NanoAndrew .4 | 5.1 | 9.7% | 5 |
| maribo.melee.BMV 0.1 | 5.8 | 9.3% | 1 |
| nic.Nicator 2.4 | 6.9 | 7.9% | 1 |
| edu.otg.spr.TheTeacher 1.2 | 8.1 | 5.6% | 0 |
| tex.Longbot 0.4 | 8.9 | 5.3% | 0 |
| goblin.Bender 2.4 | 10.0 | 2.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.2 | 93.3 | 27 / 35 | 7537 |
| 2 | 1 | 74.0 | 95.9 | 29 / 35 | 7626 |
| 3 | 1 | 73.6 | 96.5 | 28 / 35 | 7517 |
| 4 | 1 | 73.6 | 94.3 | 28 / 35 | 7611 |
| 5 | 1 | 73.5 | 93.0 | 26 / 35 | 7867 |
| 6 | 1 | 73.3 | 94.3 | 26 / 35 | 7631 |
| 7 | 1 | 74.0 | 93.3 | 28 / 35 | 7927 |
| 8 | 1 | 73.1 | 93.3 | 29 / 35 | 7299 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| et.Predator 1.8 | 100 | 93% |
| oog.melee.Mercutio 1.0 | 64 | 81% |
| cx.BlestPain 1.41 | 50 | 92% |
| maribo.melee.BMV 0.1 | 15 | 100% |
| ahf.NanoAndrew .4 | 11 | 91% |
| edu.otg.spr.TheTeacher 1.2 | 3 | 100% |
| tex.Longbot 0.4 | 1 | 100% |
| nic.Nicator 2.4 | 1 | 100% |

Hadur died in 61 of 280 rounds, at a mean tick of 1023. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| oog.melee.Mercutio 1.0 | 19 | 31% | 57 |
| et.Predator 1.8 | 14 | 23% | 103 |
| cx.BlestPain 1.41 | 11 | 18% | 67 |
| ahf.NanoAndrew .4 | 8 | 13% | 18 |
| maribo.melee.BMV 0.1 | 5 | 8% | 19 |
| edu.otg.spr.TheTeacher 1.2 | 1 | 2% | 11 |
| nic.Nicator 2.4 | 1 | 2% | 3 |
| tex.Longbot 0.4 | 1 | 2% | 2 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 265 rounds): 202245 melee ticks, 114878 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 72 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 72 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 63810 sent, 57832 reached their opponent, 13001 virtual hits (22.5% of those reached).

## Melee bench: F18

hadur117.Hadur 3.27.1wqsqfx against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 336 over 8 battles (42.0 per battle, most in one battle 49). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.8 | 95.9 | 237 / 280 | 1.33 | 24.7% | 49456 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1wqsqfx | 1.0 | 24.7% | 237 |
| agd.Mooserwirt2 2.7 | 2.4 | 13.7% | 17 |
| uji.DBH 1.1 | 2.6 | 12.9% | 5 |
| sigterm.Sigterm 1.0 | 4.8 | 9.7% | 9 |
| ratosh.Nobo 0.21 | 5.4 | 9.2% | 5 |
| kawigi.mini.Fhqwhgads 1.1 | 5.8 | 9.0% | 1 |
| spinnercat.Robovirus 2.718 | 6.4 | 8.4% | 1 |
| WarfaJibril.Jibril_Warfa_Andromeda 1.11 | 8.1 | 6.1% | 0 |
| stelo.WangRobot 1.0 | 8.6 | 6.2% | 5 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.0 | 97.5 | 29 / 35 | 6248 |
| 2 | 1 | 72.2 | 93.6 | 29 / 35 | 6074 |
| 3 | 1 | 72.5 | 96.4 | 30 / 35 | 5900 |
| 4 | 1 | 73.2 | 96.1 | 31 / 35 | 6175 |
| 5 | 1 | 73.9 | 98.2 | 31 / 35 | 6545 |
| 6 | 1 | 72.4 | 95.7 | 30 / 35 | 5801 |
| 7 | 1 | 72.9 | 95.4 | 30 / 35 | 6297 |
| 8 | 1 | 72.6 | 94.6 | 27 / 35 | 6416 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| uji.DBH 1.1 | 81 | 95% |
| agd.Mooserwirt2 2.7 | 74 | 92% |
| sigterm.Sigterm 1.0 | 42 | 83% |
| kawigi.mini.Fhqwhgads 1.1 | 23 | 100% |
| ratosh.Nobo 0.21 | 15 | 87% |
| stelo.WangRobot 1.0 | 12 | 83% |
| WarfaJibril.Jibril_Warfa_Andromeda 1.11 | 5 | 100% |
| spinnercat.Robovirus 2.718 | 5 | 100% |

Hadur died in 43 of 280 rounds, at a mean tick of 864. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| agd.Mooserwirt2 2.7 | 10 | 23% | 69 |
| sigterm.Sigterm 1.0 | 10 | 23% | 49 |
| uji.DBH 1.1 | 9 | 21% | 61 |
| ratosh.Nobo 0.21 | 6 | 14% | 31 |
| spinnercat.Robovirus 2.718 | 3 | 7% | 10 |
| kawigi.mini.Fhqwhgads 1.1 | 2 | 5% | 30 |
| stelo.WangRobot 1.0 | 2 | 5% | 14 |
| WarfaJibril.Jibril_Warfa_Andromeda 1.11 | 1 | 2% | 14 |

Posture (Hadur's M records, 265 rounds): 169404 melee ticks, 68559 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 48 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 48 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 50012 sent, 44690 reached their opponent, 10687 virtual hits (23.9% of those reached).

## Melee bench: F19

hadur117.Hadur 3.27.1wqsqfx against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 288 over 8 battles (36.0 per battle, most in one battle 45). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.6 | 98.8 | 267 / 280 | 1.10 | 23.5% | 58240 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1wqsqfx | 1.0 | 23.5% | 267 |
| davidalves.net.DuelistMiniMelee 1.2 | 2.0 | 14.7% | 4 |
| mld.Infinity 2.2 | 3.4 | 11.4% | 3 |
| krillr.mini.JointStrike 2.0.0 | 4.0 | 11.2% | 2 |
| erdnis.Rover 0.3 | 4.6 | 10.7% | 3 |
| patson.PatsonTestBot 1.0 | 6.0 | 8.8% | 1 |
| mbh.Mbh 0.1 | 7.3 | 7.2% | 0 |
| pbg.R2D2 1.0 | 8.4 | 5.5% | 0 |
| pac.ABC 2.1 | 8.4 | 5.8% | 0 |
| pedersen.Moron 2.0 | 10.0 | 1.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 75.3 | 100.0 | 35 / 35 | 7630 |
| 2 | 1 | 75.4 | 100.0 | 35 / 35 | 7747 |
| 3 | 1 | 74.3 | 99.7 | 34 / 35 | 6956 |
| 4 | 1 | 74.8 | 98.7 | 33 / 35 | 7299 |
| 5 | 1 | 74.7 | 97.8 | 33 / 35 | 7313 |
| 6 | 1 | 74.8 | 98.4 | 33 / 35 | 7413 |
| 7 | 1 | 73.8 | 97.1 | 32 / 35 | 6904 |
| 8 | 1 | 74.2 | 99.0 | 32 / 35 | 6978 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| davidalves.net.DuelistMiniMelee 1.2 | 158 | 100% |
| krillr.mini.JointStrike 2.0.0 | 42 | 95% |
| erdnis.Rover 0.3 | 34 | 91% |
| mld.Infinity 2.2 | 15 | 93% |
| patson.PatsonTestBot 1.0 | 11 | 91% |
| pbg.R2D2 1.0 | 5 | 100% |
| mbh.Mbh 0.1 | 4 | 100% |
| pac.ABC 2.1 | 4 | 100% |

Hadur died in 14 of 280 rounds, at a mean tick of 715. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| erdnis.Rover 0.3 | 4 | 29% | 41 |
| krillr.mini.JointStrike 2.0.0 | 3 | 21% | 40 |
| mld.Infinity 2.2 | 3 | 21% | 38 |
| patson.PatsonTestBot 1.0 | 3 | 21% | 28 |
| davidalves.net.DuelistMiniMelee 1.2 | 1 | 7% | 88 |
| mbh.Mbh 0.1 | 0 | 0% | 18 |
| pbg.R2D2 1.0 | 0 | 0% | 11 |
| pac.ABC 2.1 | 0 | 0% | 8 |

Posture (Hadur's M records, 264 rounds): 161226 melee ticks, 49933 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 67 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 67 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 51979 sent, 46054 reached their opponent, 10629 virtual hits (23.1% of those reached).

## Melee bench: F20

hadur117.Hadur 3.27.1wqsqfx against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 242 over 8 battles (30.3 per battle, most in one battle 36). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.0 | 95.8 | 229 / 280 | 1.38 | 23.2% | 60436 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1wqsqfx | 1.0 | 23.2% | 229 |
| trm.Wrekt 1.1.6.f | 2.0 | 14.9% | 23 |
| fwb.Nine 1.0.1 | 3.3 | 11.7% | 14 |
| catcat20.Rabbit 0.001 | 4.3 | 10.9% | 10 |
| nz.jdc.nano.GridFu 1.0 | 4.5 | 10.1% | 3 |
| m3thos.mini.Eva01 0.5.5 | 6.0 | 8.2% | 0 |
| bayen.nut.Squirrel 1.615 | 7.1 | 6.4% | 1 |
| ntc.ControlledChaos 1.1.4 | 8.3 | 5.7% | 0 |
| djdjdj.NanoSkunk10 1.0 | 8.6 | 5.2% | 0 |
| sample.MyFirstJuniorRobot 1.0 | 10.0 | 3.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.4 | 93.7 | 28 / 35 | 7349 |
| 2 | 1 | 74.2 | 98.1 | 30 / 35 | 7537 |
| 3 | 1 | 74.0 | 95.2 | 27 / 35 | 7748 |
| 4 | 1 | 74.4 | 95.6 | 29 / 35 | 7827 |
| 5 | 1 | 73.8 | 96.2 | 28 / 35 | 7422 |
| 6 | 1 | 73.7 | 94.6 | 28 / 35 | 7569 |
| 7 | 1 | 74.5 | 97.1 | 29 / 35 | 7803 |
| 8 | 1 | 74.0 | 96.2 | 30 / 35 | 7181 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| trm.Wrekt 1.1.6.f | 116 | 91% |
| fwb.Nine 1.0.1 | 66 | 97% |
| catcat20.Rabbit 0.001 | 42 | 86% |
| nz.jdc.nano.GridFu 1.0 | 10 | 90% |
| m3thos.mini.Eva01 0.5.5 | 9 | 100% |
| bayen.nut.Squirrel 1.615 | 2 | 100% |
| djdjdj.NanoSkunk10 1.0 | 2 | 100% |
| sample.MyFirstJuniorRobot 1.0 | 1 | 100% |

Hadur died in 51 of 280 rounds, at a mean tick of 992. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| trm.Wrekt 1.1.6.f | 28 | 55% | 115 |
| fwb.Nine 1.0.1 | 9 | 18% | 33 |
| catcat20.Rabbit 0.001 | 8 | 16% | 60 |
| nz.jdc.nano.GridFu 1.0 | 5 | 10% | 27 |
| bayen.nut.Squirrel 1.615 | 1 | 2% | 7 |
| m3thos.mini.Eva01 0.5.5 | 0 | 0% | 21 |
| ntc.ControlledChaos 1.1.4 | 0 | 0% | 5 |
| djdjdj.NanoSkunk10 1.0 | 0 | 0% | 4 |
| sample.MyFirstJuniorRobot 1.0 | 0 | 0% | 4 |

Posture (Hadur's M records, 264 rounds): 205912 melee ticks, 80120 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 40 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 40 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 61824 sent, 55736 reached their opponent, 12503 virtual hits (22.4% of those reached).

## Melee bench: F21

hadur117.Hadur 3.27.1wqsqfx against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 199 over 8 battles (24.9 per battle, most in one battle 28). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.6 | 95.7 | 234 / 280 | 1.39 | 22.6% | 56314 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1wqsqfx | 1.0 | 22.6% | 234 |
| eem.EvBot v4.6.16 | 2.3 | 15.3% | 29 |
| dummy.mini.Scimitar 1.01 | 2.8 | 14.0% | 11 |
| cf.RiO.RiOx 4.2.1 | 4.0 | 11.5% | 4 |
| eld.Hmm 1.0 | 5.0 | 8.8% | 4 |
| oa.weak.BotherBot 0.1 | 6.3 | 7.4% | 0 |
| fire219.CatBot 1.0 | 7.8 | 5.7% | 0 |
| PSW.Relentless 0.1 | 8.1 | 5.5% | 0 |
| el.JumpShoot 0.2 | 8.3 | 5.3% | 0 |
| arthord.MannyPacquiao Beta | 9.6 | 3.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.2 | 96.5 | 30 / 35 | 7193 |
| 2 | 1 | 74.0 | 97.1 | 28 / 35 | 7328 |
| 3 | 1 | 72.3 | 91.7 | 26 / 35 | 6859 |
| 4 | 1 | 73.4 | 95.6 | 29 / 35 | 6806 |
| 5 | 1 | 74.5 | 98.4 | 32 / 35 | 7279 |
| 6 | 1 | 73.1 | 93.7 | 28 / 35 | 7039 |
| 7 | 1 | 72.3 | 93.0 | 28 / 35 | 6605 |
| 8 | 1 | 74.8 | 99.4 | 33 / 35 | 7205 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.EvBot v4.6.16 | 151 | 93% |
| dummy.mini.Scimitar 1.01 | 47 | 87% |
| cf.RiO.RiOx 4.2.1 | 33 | 94% |
| eld.Hmm 1.0 | 24 | 92% |

Hadur died in 47 of 280 rounds, at a mean tick of 1100. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.EvBot v4.6.16 | 21 | 45% | 119 |
| dummy.mini.Scimitar 1.01 | 14 | 30% | 75 |
| cf.RiO.RiOx 4.2.1 | 4 | 9% | 29 |
| eld.Hmm 1.0 | 3 | 6% | 45 |
| PSW.Relentless 0.1 | 3 | 6% | 3 |
| el.JumpShoot 0.2 | 1 | 2% | 1 |
| oa.weak.BotherBot 0.1 | 0 | 0% | 6 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 266 rounds): 227751 melee ticks, 115507 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 64 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 64 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 63884 sent, 57930 reached their opponent, 10061 virtual hits (17.4% of those reached).

## Melee bench: F22

hadur117.Hadur 3.27.1wqsqfx against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 273 over 8 battles (34.1 per battle, most in one battle 42). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.0 | 91.3 | 183 / 280 | 1.70 | 22.2% | 43150 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1wqsqfx | 1.0 | 22.2% | 183 |
| pe.SandboxDT 2.71m | 2.1 | 16.7% | 52 |
| kvk.HebusLeTroll 0.35 | 2.9 | 15.0% | 28 |
| jlm.javaDisturbance 0.59 | 4.0 | 13.2% | 11 |
| bigpete.Stewie 1.0 | 5.0 | 10.7% | 6 |
| tad.Dalek98 0.98 | 6.6 | 6.4% | 0 |
| yk.JahRoslav 1.1 | 6.9 | 6.5% | 1 |
| gg.Squaraus 0.6 | 7.8 | 5.4% | 0 |
| pbg.NinjaX 1.2 | 8.8 | 3.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.5 | 92.1 | 25 / 35 | 5488 |
| 2 | 1 | 69.8 | 87.9 | 18 / 35 | 5122 |
| 3 | 1 | 71.7 | 93.9 | 26 / 35 | 5405 |
| 4 | 1 | 71.6 | 93.6 | 25 / 35 | 5578 |
| 5 | 1 | 71.5 | 91.8 | 24 / 35 | 5588 |
| 6 | 1 | 70.7 | 90.0 | 21 / 35 | 5492 |
| 7 | 1 | 70.2 | 88.6 | 21 / 35 | 5222 |
| 8 | 1 | 71.0 | 92.5 | 23 / 35 | 5255 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| pe.SandboxDT 2.71m | 94 | 79% |
| jlm.javaDisturbance 0.59 | 55 | 96% |
| kvk.HebusLeTroll 0.35 | 50 | 78% |
| bigpete.Stewie 1.0 | 16 | 88% |
| tad.Dalek98 0.98 | 2 | 100% |
| yk.JahRoslav 1.1 | 2 | 50% |

Hadur died in 98 of 280 rounds, at a mean tick of 921. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pe.SandboxDT 2.71m | 40 | 41% | 111 |
| kvk.HebusLeTroll 0.35 | 31 | 32% | 67 |
| jlm.javaDisturbance 0.59 | 17 | 17% | 66 |
| bigpete.Stewie 1.0 | 5 | 5% | 22 |
| tad.Dalek98 0.98 | 2 | 2% | 6 |
| yk.JahRoslav 1.1 | 1 | 1% | 4 |
| gg.Squaraus 0.6 | 1 | 1% | 2 |
| pbg.NinjaX 1.2 | 0 | 0% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 266 rounds): 196043 melee ticks, 74774 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 41 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 41 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 56411 sent, 50910 reached their opponent, 7576 virtual hits (14.9% of those reached).

## Melee bench: F23

hadur117.Hadur 3.27.1wqsqfx against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 242 over 8 battles (30.3 per battle, most in one battle 40). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 75.6 | 97.6 | 263 / 280 | 1.22 | 24.3% | 63593 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1wqsqfx | 1.0 | 24.3% | 263 |
| pe.SandboxLump 1.52 | 2.1 | 15.2% | 8 |
| cre.Karolos 0.32 | 2.9 | 13.6% | 6 |
| stelo.AreaTargetingBot 1.1 | 4.4 | 9.9% | 0 |
| stelo.RamTrackSurfer 1.2 | 5.1 | 9.3% | 3 |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 6.5 | 8.4% | 0 |
| cw.megas.Blade 0.8 | 6.5 | 8.0% | 0 |
| sample.Walls 1.0 | 7.5 | 7.5% | 0 |
| cli.WasteOfAmmo 1.0 | 9.3 | 2.2% | 0 |
| rrh.Iwillfindyou 2.0 | 9.8 | 1.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 76.0 | 97.8 | 33 / 35 | 8210 |
| 2 | 1 | 74.3 | 94.0 | 31 / 35 | 7749 |
| 3 | 1 | 75.1 | 98.4 | 32 / 35 | 7578 |
| 4 | 1 | 76.2 | 100.0 | 35 / 35 | 8256 |
| 5 | 1 | 76.3 | 100.0 | 35 / 35 | 7937 |
| 6 | 1 | 75.0 | 94.3 | 31 / 35 | 7952 |
| 7 | 1 | 75.2 | 96.5 | 32 / 35 | 7734 |
| 8 | 1 | 76.3 | 99.7 | 34 / 35 | 8177 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| pe.SandboxLump 1.52 | 112 | 98% |
| cre.Karolos 0.32 | 107 | 100% |
| stelo.RamTrackSurfer 1.2 | 20 | 95% |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 9 | 100% |
| sample.Walls 1.0 | 8 | 100% |
| stelo.AreaTargetingBot 1.1 | 7 | 100% |
| cw.megas.Blade 0.8 | 1 | 100% |
| rrh.Iwillfindyou 2.0 | 1 | 100% |

Hadur died in 17 of 280 rounds, at a mean tick of 604. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| cre.Karolos 0.32 | 7 | 41% | 95 |
| pe.SandboxLump 1.52 | 5 | 29% | 94 |
| stelo.RamTrackSurfer 1.2 | 2 | 12% | 31 |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 2 | 12% | 18 |
| stelo.AreaTargetingBot 1.1 | 1 | 6% | 17 |
| cw.megas.Blade 0.8 | 0 | 0% | 10 |
| sample.Walls 1.0 | 0 | 0% | 9 |

Posture (Hadur's M records, 264 rounds): 149249 melee ticks, 55146 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 49 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 49 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 44907 sent, 38748 reached their opponent, 12386 virtual hits (32.0% of those reached).

## Melee bench: F24

hadur117.Hadur 3.27.1wqsqfx against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 215 over 8 battles (26.9 per battle, most in one battle 32). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.7 | 86.3 | 143 / 280 | 2.23 | 18.7% | 40754 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1wqsqfx | 1.0 | 18.7% | 143 |
| rz.GlowBlowMelee 1.4 | 2.6 | 14.0% | 40 |
| florent.XSeries.X2 0.12 | 3.1 | 13.2% | 28 |
| davidalves.Phoenix 0.54 | 3.6 | 12.6% | 49 |
| pedersen.Ugluk 1.1.1 | 4.6 | 11.7% | 15 |
| oog.melee.Corsair 1.0 | 6.0 | 9.8% | 5 |
| lunchie.Lunchbox 0.93 | 7.9 | 5.5% | 0 |
| stelo.SoJNanoMelee 1.1 | 8.0 | 5.5% | 1 |
| as.FrankTheTank 1.3 | 8.8 | 4.9% | 0 |
| evd.X1 0.01 | 9.4 | 4.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 67.8 | 85.4 | 14 / 35 | 4973 |
| 2 | 1 | 67.9 | 84.8 | 16 / 35 | 5114 |
| 3 | 1 | 68.9 | 88.9 | 18 / 35 | 4820 |
| 4 | 1 | 68.1 | 83.2 | 17 / 35 | 5155 |
| 5 | 1 | 68.9 | 86.3 | 19 / 35 | 5048 |
| 6 | 1 | 68.5 | 85.1 | 17 / 35 | 5024 |
| 7 | 1 | 69.4 | 88.6 | 19 / 35 | 5385 |
| 8 | 1 | 69.9 | 88.6 | 23 / 35 | 5235 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rz.GlowBlowMelee 1.4 | 67 | 70% |
| florent.XSeries.X2 0.12 | 49 | 84% |
| davidalves.Phoenix 0.54 | 31 | 55% |
| pedersen.Ugluk 1.1.1 | 28 | 68% |
| oog.melee.Corsair 1.0 | 15 | 93% |
| as.FrankTheTank 1.3 | 2 | 100% |
| stelo.SoJNanoMelee 1.1 | 2 | 100% |
| lunchie.Lunchbox 0.93 | 1 | 100% |

Hadur died in 138 of 280 rounds, at a mean tick of 767. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rz.GlowBlowMelee 1.4 | 37 | 27% | 71 |
| davidalves.Phoenix 0.54 | 35 | 25% | 55 |
| florent.XSeries.X2 0.12 | 33 | 24% | 74 |
| pedersen.Ugluk 1.1.1 | 20 | 14% | 37 |
| oog.melee.Corsair 1.0 | 9 | 7% | 29 |
| as.FrankTheTank 1.3 | 2 | 1% | 4 |
| lunchie.Lunchbox 0.93 | 1 | 1% | 4 |
| stelo.SoJNanoMelee 1.1 | 0 | 0% | 4 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 266 rounds): 179294 melee ticks, 66072 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 42 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 42 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 56724 sent, 50187 reached their opponent, 9104 virtual hits (18.1% of those reached).

## Melee bench: F25

hadur117.Hadur 3.27.1wqsqfx against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 288 over 8 battles (36.0 per battle, most in one battle 39). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.8 | 92.0 | 210 / 280 | 1.72 | 20.6% | 41691 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1wqsqfx | 1.0 | 20.6% | 210 |
| voidious.mini.BrokenSword 2.0.3 | 2.4 | 13.4% | 27 |
| voidious.micro.BlitzBat 1.05 | 2.6 | 12.8% | 9 |
| jdw.Hurricane 1.4 | 4.0 | 11.6% | 15 |
| gre.svman4.Morfeas 1.4.1 | 5.4 | 9.2% | 4 |
| ds.Oo 2.2 | 5.9 | 8.5% | 9 |
| awesomeness.Elite 1.0 | 7.0 | 7.1% | 1 |
| adt.Ar2 1.1 | 7.8 | 6.6% | 5 |
| gjr.Cephalosporin 0.1 | 9.3 | 5.5% | 2 |
| amk.ChumbaMini 0.2 | 9.8 | 4.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.9 | 91.4 | 26 / 35 | 5358 |
| 2 | 1 | 70.7 | 92.1 | 27 / 35 | 4944 |
| 3 | 1 | 69.3 | 88.3 | 23 / 35 | 4919 |
| 4 | 1 | 70.3 | 91.4 | 25 / 35 | 5010 |
| 5 | 1 | 72.1 | 94.3 | 29 / 35 | 5644 |
| 6 | 1 | 71.0 | 93.0 | 26 / 35 | 5202 |
| 7 | 1 | 71.8 | 94.6 | 27 / 35 | 5638 |
| 8 | 1 | 70.2 | 90.8 | 27 / 35 | 4976 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| voidious.mini.BrokenSword 2.0.3 | 67 | 88% |
| voidious.micro.BlitzBat 1.05 | 59 | 97% |
| jdw.Hurricane 1.4 | 47 | 94% |
| ds.Oo 2.2 | 19 | 95% |
| awesomeness.Elite 1.0 | 11 | 100% |
| gre.svman4.Morfeas 1.4.1 | 10 | 90% |
| adt.Ar2 1.1 | 6 | 67% |
| gjr.Cephalosporin 0.1 | 6 | 100% |

Hadur died in 72 of 280 rounds, at a mean tick of 675. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| voidious.mini.BrokenSword 2.0.3 | 20 | 28% | 77 |
| jdw.Hurricane 1.4 | 13 | 18% | 45 |
| voidious.micro.BlitzBat 1.05 | 11 | 15% | 52 |
| adt.Ar2 1.1 | 7 | 10% | 17 |
| awesomeness.Elite 1.0 | 6 | 8% | 16 |
| ds.Oo 2.2 | 5 | 7% | 31 |
| gre.svman4.Morfeas 1.4.1 | 5 | 7% | 23 |
| gjr.Cephalosporin 0.1 | 4 | 6% | 12 |
| amk.ChumbaMini 0.2 | 0 | 0% | 5 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 265 rounds): 165669 melee ticks, 36784 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 32 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 32 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 55765 sent, 49794 reached their opponent, 8722 virtual hits (17.5% of those reached).

## Melee bench: F26

hadur117.Hadur 3.27.1wqsqfx against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 297 over 8 battles (37.1 per battle, most in one battle 45). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.4 | 96.1 | 230 / 280 | 1.35 | 23.2% | 63183 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1wqsqfx | 1.0 | 23.2% | 230 |
| ak.Fermat 2.0 | 2.0 | 14.5% | 25 |
| lrem.Spectre 0.4.4 | 3.4 | 12.2% | 8 |
| shu.nitro.LENIN .T34 | 3.6 | 12.2% | 12 |
| jaybot.adv.bots.JayBot 2.0 | 5.5 | 9.4% | 2 |
| js.PinBall 1.6 | 5.5 | 9.5% | 1 |
| gh.mini.GrubbmOne 1.0 | 7.3 | 7.3% | 1 |
| fullsail.LaxativeTeaTwo 1.0 | 7.8 | 7.0% | 1 |
| sample.SpinBot 1.0 | 9.0 | 3.7% | 0 |
| logiblocs.SittingDroid 1.0 | 10.0 | 1.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.4 | 96.5 | 28 / 35 | 7900 |
| 2 | 1 | 73.4 | 93.3 | 25 / 35 | 7661 |
| 3 | 1 | 74.3 | 94.6 | 27 / 35 | 8131 |
| 4 | 1 | 74.9 | 98.4 | 32 / 35 | 7826 |
| 5 | 1 | 73.4 | 92.7 | 25 / 35 | 7753 |
| 6 | 1 | 74.3 | 96.8 | 28 / 35 | 7720 |
| 7 | 1 | 75.1 | 97.5 | 31 / 35 | 8244 |
| 8 | 1 | 75.3 | 99.0 | 34 / 35 | 7948 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| ak.Fermat 2.0 | 108 | 83% |
| lrem.Spectre 0.4.4 | 61 | 97% |
| shu.nitro.LENIN .T34 | 56 | 91% |
| jaybot.adv.bots.JayBot 2.0 | 16 | 94% |
| js.PinBall 1.6 | 8 | 100% |
| fullsail.LaxativeTeaTwo 1.0 | 6 | 100% |
| gh.mini.GrubbmOne 1.0 | 1 | 100% |

Hadur died in 50 of 280 rounds, at a mean tick of 944. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| ak.Fermat 2.0 | 20 | 40% | 95 |
| shu.nitro.LENIN .T34 | 17 | 34% | 85 |
| lrem.Spectre 0.4.4 | 7 | 14% | 59 |
| jaybot.adv.bots.JayBot 2.0 | 4 | 8% | 17 |
| js.PinBall 1.6 | 1 | 2% | 13 |
| fullsail.LaxativeTeaTwo 1.0 | 1 | 2% | 10 |
| gh.mini.GrubbmOne 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 265 rounds): 201478 melee ticks, 68318 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 32 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 32 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 61204 sent, 55102 reached their opponent, 13517 virtual hits (24.5% of those reached).

## Melee bench: F27

hadur117.Hadur 3.27.1wqsqfx against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 250 over 8 battles (31.3 per battle, most in one battle 43). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.7 | 86.0 | 206 / 280 | 2.26 | 20.1% | 47906 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1wqsqfx | 1.1 | 20.1% | 206 |
| mk.Alpha 0.2.1 | 1.9 | 14.7% | 48 |
| EH.Eagle 1.0.6 | 3.0 | 11.1% | 5 |
| wee.Gem 1.8.4 | 5.4 | 9.1% | 8 |
| techdude.kombat.FlamingKombat 1.5 | 5.5 | 8.8% | 1 |
| sheldor.melee.nano.TestMelee 0.1 | 6.3 | 8.2% | 6 |
| joe.ADinosaur 1.0 | 6.9 | 8.2% | 1 |
| caimano.Furia_Ceca 0.22 | 7.6 | 7.7% | 2 |
| throxbot.ThroxBot 0.1 | 7.8 | 7.4% | 3 |
| cs.Grudge 1.0 | 9.6 | 4.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 64.9 | 65.7 | 18 / 35 | 5823 |
| 2 | 1 | 61.5 | 58.1 | 13 / 35 | 5293 |
| 3 | 1 | 72.4 | 93.3 | 32 / 35 | 6551 |
| 4 | 1 | 72.1 | 95.9 | 30 / 35 | 6146 |
| 5 | 1 | 71.7 | 93.3 | 28 / 35 | 6005 |
| 6 | 1 | 72.2 | 93.0 | 29 / 35 | 6649 |
| 7 | 1 | 70.2 | 91.4 | 25 / 35 | 5299 |
| 8 | 1 | 72.5 | 96.8 | 31 / 35 | 6140 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| mk.Alpha 0.2.1 | 148 | 96% |
| EH.Eagle 1.0.6 | 34 | 100% |
| caimano.Furia_Ceca 0.22 | 8 | 88% |
| wee.Gem 1.8.4 | 6 | 100% |
| sheldor.melee.nano.TestMelee 0.1 | 5 | 100% |
| throxbot.ThroxBot 0.1 | 4 | 100% |
| joe.ADinosaur 1.0 | 4 | 100% |
| techdude.kombat.FlamingKombat 1.5 | 4 | 100% |

Hadur died in 74 of 280 rounds, at a mean tick of 494. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| mk.Alpha 0.2.1 | 18 | 24% | 120 |
| cs.Grudge 1.0 | 13 | 18% | 13 |
| EH.Eagle 1.0.6 | 8 | 11% | 54 |
| techdude.kombat.FlamingKombat 1.5 | 8 | 11% | 21 |
| joe.ADinosaur 1.0 | 8 | 11% | 14 |
| caimano.Furia_Ceca 0.22 | 6 | 8% | 14 |
| wee.Gem 1.8.4 | 5 | 7% | 16 |
| sheldor.melee.nano.TestMelee 0.1 | 5 | 7% | 13 |
| throxbot.ThroxBot 0.1 | 3 | 4% | 15 |

Posture (Hadur's M records, 267 rounds): 155119 melee ticks, 44253 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 65 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 65 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 49431 sent, 43412 reached their opponent, 10155 virtual hits (23.4% of those reached).

## Melee bench: F28

hadur117.Hadur 3.27.1wqsqfx against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 283 over 8 battles (35.4 per battle, most in one battle 41). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.6 | 93.5 | 219 / 280 | 1.59 | 20.5% | 41248 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1wqsqfx | 1.0 | 20.5% | 219 |
| kid.test.NightFox .2 | 2.0 | 14.6% | 28 |
| uji.Antique 1.0 | 3.5 | 11.0% | 14 |
| qohnil.blot.BlotBot 3.61 | 4.1 | 10.2% | 10 |
| pfvicm.Sobieski 7.2.3b | 4.5 | 10.2% | 0 |
| amk.ChumbaWumba 0.3 | 6.3 | 8.2% | 3 |
| ahr.ice.Ice 1.0.2 | 6.6 | 7.8% | 4 |
| stelo.Lifestealer 1.0 | 8.9 | 5.5% | 0 |
| matt.advanced.Katana 1.0 | 8.9 | 6.0% | 2 |
| stelo.PianistNano 1.2 | 9.3 | 5.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.7 | 92.7 | 26 / 35 | 4845 |
| 2 | 1 | 71.1 | 94.9 | 29 / 35 | 5373 |
| 3 | 1 | 71.3 | 94.9 | 27 / 35 | 5520 |
| 4 | 1 | 70.9 | 93.0 | 29 / 35 | 5282 |
| 5 | 1 | 70.0 | 93.0 | 27 / 35 | 4955 |
| 6 | 1 | 70.6 | 93.3 | 28 / 35 | 4978 |
| 7 | 1 | 70.6 | 94.0 | 29 / 35 | 4970 |
| 8 | 1 | 70.4 | 91.7 | 24 / 35 | 5325 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kid.test.NightFox .2 | 128 | 95% |
| uji.Antique 1.0 | 44 | 89% |
| qohnil.blot.BlotBot 3.61 | 24 | 83% |
| ahr.ice.Ice 1.0.2 | 14 | 93% |
| pfvicm.Sobieski 7.2.3b | 11 | 100% |
| amk.ChumbaWumba 0.3 | 8 | 88% |
| stelo.PianistNano 1.2 | 5 | 100% |
| matt.advanced.Katana 1.0 | 2 | 50% |

Hadur died in 63 of 280 rounds, at a mean tick of 714. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kid.test.NightFox .2 | 16 | 25% | 73 |
| uji.Antique 1.0 | 11 | 17% | 65 |
| qohnil.blot.BlotBot 3.61 | 11 | 17% | 47 |
| pfvicm.Sobieski 7.2.3b | 10 | 16% | 34 |
| amk.ChumbaWumba 0.3 | 7 | 11% | 15 |
| ahr.ice.Ice 1.0.2 | 3 | 5% | 18 |
| matt.advanced.Katana 1.0 | 3 | 5% | 13 |
| stelo.PianistNano 1.2 | 1 | 2% | 9 |
| stelo.Lifestealer 1.0 | 1 | 2% | 5 |

Posture (Hadur's M records, 265 rounds): 165091 melee ticks, 45779 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 40 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 40 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 53433 sent, 47348 reached their opponent, 7743 virtual hits (16.4% of those reached).

## Melee bench: F29

hadur117.Hadur 3.27.1wqsqfx against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 231 over 8 battles (28.9 per battle, most in one battle 33). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.3 | 92.3 | 203 / 280 | 1.69 | 21.3% | 47302 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1wqsqfx | 1.0 | 21.3% | 203 |
| zyx.mega.YersiniaPestis 3.1 | 2.4 | 14.9% | 40 |
| deewiant.Anomaly 0.2 | 2.6 | 14.6% | 28 |
| myl.micro.Troodon 1.10 | 4.1 | 11.8% | 6 |
| jok.PheonixM 0.1.2 | 4.9 | 10.2% | 3 |
| ph.melee.ArcherME 0.3 | 6.0 | 8.3% | 0 |
| fullsail.TimbotNoPrediction 1.0 | 7.4 | 6.1% | 0 |
| DBall.Anarchy 0.1 | 8.0 | 5.2% | 0 |
| ap.Frederick 1.1 | 9.1 | 4.1% | 0 |
| jangs.ns51 1.0 | 9.5 | 3.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.1 | 90.8 | 27 / 35 | 6141 |
| 2 | 1 | 72.4 | 91.4 | 27 / 35 | 6209 |
| 3 | 1 | 72.6 | 94.9 | 26 / 35 | 5671 |
| 4 | 1 | 73.2 | 95.2 | 28 / 35 | 6003 |
| 5 | 1 | 72.2 | 93.7 | 25 / 35 | 5780 |
| 6 | 1 | 70.7 | 88.3 | 21 / 35 | 5489 |
| 7 | 1 | 73.0 | 92.7 | 26 / 35 | 6218 |
| 8 | 1 | 71.9 | 91.4 | 23 / 35 | 5791 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| deewiant.Anomaly 0.2 | 93 | 89% |
| zyx.mega.YersiniaPestis 3.1 | 77 | 84% |
| myl.micro.Troodon 1.10 | 29 | 97% |
| jok.PheonixM 0.1.2 | 22 | 95% |
| ph.melee.ArcherME 0.3 | 3 | 100% |
| jangs.ns51 1.0 | 2 | 100% |
| fullsail.TimbotNoPrediction 1.0 | 1 | 100% |

Hadur died in 79 of 280 rounds, at a mean tick of 898. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| deewiant.Anomaly 0.2 | 32 | 41% | 116 |
| zyx.mega.YersiniaPestis 3.1 | 28 | 35% | 99 |
| myl.micro.Troodon 1.10 | 10 | 13% | 27 |
| jok.PheonixM 0.1.2 | 5 | 6% | 20 |
| ph.melee.ArcherME 0.3 | 3 | 4% | 8 |
| fullsail.TimbotNoPrediction 1.0 | 1 | 1% | 3 |
| DBall.Anarchy 0.1 | 0 | 0% | 4 |
| jangs.ns51 1.0 | 0 | 0% | 2 |

Posture (Hadur's M records, 264 rounds): 205664 melee ticks, 97485 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 32 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 32 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 64596 sent, 58591 reached their opponent, 9441 virtual hits (16.1% of those reached).

## Melee bench: F30

hadur117.Hadur 3.27.1wqsqfx against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 235 over 8 battles (29.4 per battle, most in one battle 32). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.6 | 87.1 | 146 / 280 | 2.03 | 21.3% | 44393 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1wqsqfx | 1.0 | 21.3% | 146 |
| darkcanuck.B26354 1.06 | 2.4 | 15.3% | 56 |
| oog.melee.Capulet 1.2 | 3.3 | 13.7% | 23 |
| stelo.PastFuture 2.3.2 | 3.4 | 13.9% | 33 |
| intruder.PrairieWolf 2.61 | 5.3 | 9.8% | 11 |
| tripphippy.Alice 1.1 | 5.9 | 9.1% | 8 |
| ntc.Opposite 1.5 | 7.4 | 7.2% | 0 |
| fowl3628800.LightningBolt 2.6.0 | 7.5 | 6.8% | 3 |
| GarmBox.Anger 1.0 | 9.0 | 2.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.1 | 85.4 | 16 / 35 | 5406 |
| 2 | 1 | 70.0 | 88.2 | 20 / 35 | 5669 |
| 3 | 1 | 69.5 | 89.3 | 20 / 35 | 5324 |
| 4 | 1 | 68.3 | 82.1 | 15 / 35 | 5678 |
| 5 | 1 | 68.8 | 83.9 | 15 / 35 | 5480 |
| 6 | 1 | 70.6 | 88.6 | 21 / 35 | 5810 |
| 7 | 1 | 70.8 | 91.1 | 21 / 35 | 5599 |
| 8 | 1 | 69.7 | 88.2 | 18 / 35 | 5427 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| darkcanuck.B26354 1.06 | 94 | 66% |
| oog.melee.Capulet 1.2 | 35 | 80% |
| stelo.PastFuture 2.3.2 | 34 | 71% |
| tripphippy.Alice 1.1 | 20 | 75% |
| intruder.PrairieWolf 2.61 | 14 | 71% |
| fowl3628800.LightningBolt 2.6.0 | 8 | 75% |
| ntc.Opposite 1.5 | 1 | 100% |

Hadur died in 134 of 280 rounds, at a mean tick of 967. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| darkcanuck.B26354 1.06 | 48 | 36% | 106 |
| stelo.PastFuture 2.3.2 | 28 | 21% | 62 |
| oog.melee.Capulet 1.2 | 22 | 16% | 54 |
| intruder.PrairieWolf 2.61 | 11 | 8% | 20 |
| tripphippy.Alice 1.1 | 10 | 7% | 19 |
| fowl3628800.LightningBolt 2.6.0 | 9 | 7% | 13 |
| ntc.Opposite 1.5 | 6 | 4% | 6 |

Posture (Hadur's M records, 267 rounds): 213303 melee ticks, 75237 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 42 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 42 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 58470 sent, 53026 reached their opponent, 9781 virtual hits (18.4% of those reached).

## Melee bench: F31

hadur117.Hadur 3.27.1wqsqfx against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 224 over 8 battles (28.0 per battle, most in one battle 33). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.0 | 84.7 | 117 / 280 | 2.38 | 18.1% | 39439 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1wqsqfx | 1.3 | 18.1% | 117 |
| abc.Shadow 3.84i | 1.9 | 17.1% | 100 |
| gh.mini.Griezel 0.2 | 2.9 | 13.4% | 51 |
| d414.nano.Quantum 1.0.0 | 4.3 | 11.2% | 3 |
| spinnercat.micro.Tyger 0.1 | 4.9 | 10.7% | 6 |
| gh.nano.Grofvuil 0.2 | 6.0 | 8.1% | 2 |
| timmit.nano.TimDog 0.33 | 7.0 | 6.9% | 1 |
| Gecko.ultimateGeckoBot 1.0 | 8.8 | 4.9% | 0 |
| fm.mammillarias 1.3 | 9.0 | 4.9% | 0 |
| tlp.ThreeLeggedPig 1 | 9.1 | 4.7% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 65.5 | 78.7 | 9 / 35 | 4560 |
| 2 | 1 | 68.5 | 87.6 | 14 / 35 | 4640 |
| 3 | 1 | 67.1 | 82.9 | 13 / 35 | 4737 |
| 4 | 1 | 68.9 | 87.3 | 16 / 35 | 5176 |
| 5 | 1 | 67.8 | 84.4 | 15 / 35 | 5046 |
| 6 | 2 | 67.8 | 82.2 | 13 / 35 | 5175 |
| 7 | 1 | 69.6 | 87.6 | 22 / 35 | 5176 |
| 8 | 1 | 68.6 | 86.7 | 15 / 35 | 4929 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| abc.Shadow 3.84i | 97 | 62% |
| gh.mini.Griezel 0.2 | 57 | 60% |
| d414.nano.Quantum 1.0.0 | 11 | 100% |
| spinnercat.micro.Tyger 0.1 | 10 | 80% |
| gh.nano.Grofvuil 0.2 | 3 | 100% |
| timmit.nano.TimDog 0.33 | 1 | 100% |

Hadur died in 163 of 280 rounds, at a mean tick of 855. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| abc.Shadow 3.84i | 65 | 40% | 123 |
| gh.mini.Griezel 0.2 | 48 | 29% | 81 |
| d414.nano.Quantum 1.0.0 | 20 | 12% | 32 |
| spinnercat.micro.Tyger 0.1 | 14 | 9% | 21 |
| timmit.nano.TimDog 0.33 | 8 | 5% | 10 |
| gh.nano.Grofvuil 0.2 | 3 | 2% | 6 |
| fm.mammillarias 1.3 | 3 | 2% | 4 |
| Gecko.ultimateGeckoBot 1.0 | 2 | 1% | 2 |
| tlp.ThreeLeggedPig 1 | 0 | 0% | 1 |

Posture (Hadur's M records, 267 rounds): 198956 melee ticks, 62125 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 55 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 55 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 61051 sent, 54836 reached their opponent, 9386 virtual hits (17.1% of those reached).

## Melee bench: F32

hadur117.Hadur 3.27.1wqsqfx against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 291 over 8 battles (36.4 per battle, most in one battle 46). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.4 | 91.3 | 208 / 280 | 1.78 | 20.4% | 45647 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1wqsqfx | 1.0 | 20.4% | 208 |
| kawigi.sbf.FloodHT 0.9.2 | 2.0 | 14.8% | 46 |
| apc.botM 3.0 | 3.4 | 11.4% | 8 |
| lxx.ConceptA 0.8 | 3.8 | 10.8% | 2 |
| vjik.UnViolation 1.1 | 5.1 | 9.5% | 7 |
| panzer.Panzer 0.2 | 6.3 | 8.1% | 1 |
| bayen.UbaMicro 1.4 | 6.5 | 8.3% | 1 |
| conscience.Electron 1.3g | 8.5 | 6.0% | 0 |
| yk.JahMicro 1.0 | 8.8 | 6.1% | 4 |
| donjezza.Jezza 1.0 | 9.8 | 4.7% | 3 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.0 | 97.1 | 31 / 35 | 6048 |
| 2 | 1 | 70.5 | 92.1 | 25 / 35 | 5829 |
| 3 | 1 | 70.9 | 93.0 | 25 / 35 | 5861 |
| 4 | 1 | 70.6 | 93.0 | 26 / 35 | 5709 |
| 5 | 1 | 71.1 | 93.0 | 26 / 35 | 5816 |
| 6 | 1 | 68.8 | 85.7 | 25 / 35 | 5220 |
| 7 | 1 | 69.5 | 87.6 | 25 / 35 | 5342 |
| 8 | 1 | 69.9 | 88.9 | 25 / 35 | 5822 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kawigi.sbf.FloodHT 0.9.2 | 126 | 82% |
| apc.botM 3.0 | 38 | 100% |
| lxx.ConceptA 0.8 | 23 | 96% |
| vjik.UnViolation 1.1 | 16 | 94% |
| bayen.UbaMicro 1.4 | 11 | 100% |
| yk.JahMicro 1.0 | 9 | 89% |
| donjezza.Jezza 1.0 | 6 | 83% |
| panzer.Panzer 0.2 | 6 | 100% |

Hadur died in 72 of 280 rounds, at a mean tick of 676. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kawigi.sbf.FloodHT 0.9.2 | 27 | 38% | 123 |
| lxx.ConceptA 0.8 | 17 | 24% | 29 |
| apc.botM 3.0 | 8 | 11% | 47 |
| bayen.UbaMicro 1.4 | 7 | 10% | 16 |
| panzer.Panzer 0.2 | 4 | 6% | 13 |
| vjik.UnViolation 1.1 | 3 | 4% | 39 |
| donjezza.Jezza 1.0 | 3 | 4% | 4 |
| conscience.Electron 1.3g | 2 | 3% | 3 |
| yk.JahMicro 1.0 | 1 | 1% | 4 |

Posture (Hadur's M records, 267 rounds): 161893 melee ticks, 66044 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 90 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 90 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 52292 sent, 46078 reached their opponent, 9233 virtual hits (20.0% of those reached).

## Melee bench: F33

hadur117.Hadur 3.27.1wqsqfx against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 293 over 8 battles (36.6 per battle, most in one battle 45). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.0 | 92.7 | 203 / 280 | 1.66 | 21.3% | 48330 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1wqsqfx | 1.0 | 21.3% | 203 |
| maribo.Quester 0.3 | 2.0 | 15.2% | 32 |
| sheldor.melee.nano.NaturalScience 1.2.1 | 3.3 | 12.3% | 22 |
| gre.svman4.Leonidas 1.3.2 | 4.3 | 10.9% | 9 |
| labg.Cataclysm 2.05 | 4.6 | 10.4% | 8 |
| baal.nano.N 1.42 | 6.1 | 8.8% | 1 |
| kinsen.melee.Angsaichmophobia 1.8c | 6.8 | 8.2% | 3 |
| zyx.micro.Ant 1.1 | 8.0 | 5.3% | 0 |
| sanja.First 0.1 | 9.0 | 4.8% | 2 |
| com.blogspot.malinkody.DestrobotMalin 1.0 | 10.0 | 2.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.9 | 92.7 | 23 / 35 | 6132 |
| 2 | 1 | 72.6 | 95.9 | 28 / 35 | 6059 |
| 3 | 1 | 71.1 | 88.3 | 23 / 35 | 6095 |
| 4 | 1 | 71.2 | 90.2 | 24 / 35 | 5789 |
| 5 | 1 | 71.9 | 92.7 | 25 / 35 | 6031 |
| 6 | 1 | 71.7 | 90.8 | 24 / 35 | 5978 |
| 7 | 1 | 73.2 | 95.6 | 29 / 35 | 6369 |
| 8 | 1 | 72.3 | 95.2 | 27 / 35 | 5877 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| maribo.Quester 0.3 | 87 | 91% |
| sheldor.melee.nano.NaturalScience 1.2.1 | 54 | 85% |
| gre.svman4.Leonidas 1.3.2 | 31 | 90% |
| labg.Cataclysm 2.05 | 25 | 92% |
| kinsen.melee.Angsaichmophobia 1.8c | 15 | 87% |
| baal.nano.N 1.42 | 9 | 100% |
| sanja.First 0.1 | 5 | 60% |
| zyx.micro.Ant 1.1 | 1 | 100% |
| com.blogspot.malinkody.DestrobotMalin 1.0 | 1 | 100% |

Hadur died in 78 of 280 rounds, at a mean tick of 976. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| maribo.Quester 0.3 | 28 | 36% | 108 |
| sheldor.melee.nano.NaturalScience 1.2.1 | 18 | 23% | 64 |
| gre.svman4.Leonidas 1.3.2 | 11 | 14% | 31 |
| labg.Cataclysm 2.05 | 9 | 12% | 34 |
| kinsen.melee.Angsaichmophobia 1.8c | 8 | 10% | 18 |
| baal.nano.N 1.42 | 2 | 3% | 14 |
| sanja.First 0.1 | 2 | 3% | 5 |
| zyx.micro.Ant 1.1 | 0 | 0% | 5 |

Posture (Hadur's M records, 265 rounds): 213269 melee ticks, 79510 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 47 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 47 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 66878 sent, 60710 reached their opponent, 9530 virtual hits (15.7% of those reached).

## Melee bench: F34

hadur117.Hadur 3.27.1wqsqfx against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 237 over 8 battles (29.6 per battle, most in one battle 34). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.0 | 91.8 | 186 / 280 | 1.74 | 20.8% | 51501 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1wqsqfx | 1.0 | 20.8% | 186 |
| kid.Gladiator .7.2 | 2.4 | 15.8% | 30 |
| stelo.Spread 0.9 | 2.6 | 15.4% | 50 |
| jcs.Seth 1.8 | 4.0 | 11.1% | 10 |
| tcf.Reach 3 | 5.0 | 10.0% | 3 |
| cli.Dancer 1.1 | 6.0 | 9.1% | 0 |
| ratosh.Wesco 1.4 | 7.0 | 7.2% | 0 |
| amk.Punbot.Punbot 0.01 | 8.0 | 4.7% | 1 |
| sample.VelociRobot 1.0 | 9.4 | 3.1% | 0 |
| sample.RamFire 1.0 | 9.6 | 2.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.6 | 87.9 | 17 / 35 | 6138 |
| 2 | 1 | 73.7 | 95.6 | 27 / 35 | 7185 |
| 3 | 1 | 72.3 | 90.5 | 24 / 35 | 6723 |
| 4 | 1 | 71.2 | 89.5 | 20 / 35 | 6309 |
| 5 | 1 | 72.5 | 92.7 | 25 / 35 | 6542 |
| 6 | 1 | 71.8 | 93.0 | 22 / 35 | 6152 |
| 7 | 1 | 71.3 | 89.2 | 25 / 35 | 5984 |
| 8 | 1 | 72.7 | 95.9 | 26 / 35 | 6468 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kid.Gladiator .7.2 | 81 | 90% |
| stelo.Spread 0.9 | 80 | 83% |
| jcs.Seth 1.8 | 36 | 83% |
| tcf.Reach 3 | 12 | 83% |
| ratosh.Wesco 1.4 | 3 | 100% |
| cli.Dancer 1.1 | 3 | 100% |
| sample.VelociRobot 1.0 | 1 | 100% |

Hadur died in 94 of 280 rounds, at a mean tick of 939. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| stelo.Spread 0.9 | 39 | 41% | 108 |
| kid.Gladiator .7.2 | 32 | 34% | 88 |
| jcs.Seth 1.8 | 15 | 16% | 51 |
| tcf.Reach 3 | 5 | 5% | 17 |
| ratosh.Wesco 1.4 | 3 | 3% | 7 |
| cli.Dancer 1.1 | 0 | 0% | 9 |

Posture (Hadur's M records, 264 rounds): 211377 melee ticks, 109231 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 48 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 48 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 63404 sent, 57194 reached their opponent, 9674 virtual hits (16.9% of those reached).

## Melee bench: F35

hadur117.Hadur 3.27.1wqsqfx against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 208 over 8 battles (26.0 per battle, most in one battle 31). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.9 | 86.5 | 101 / 280 | 2.21 | 17.8% | 37514 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| cz.libors.Ogi v1 | 1.1 | 18.5% | 150 |
| hadur117.Hadur 3.27.1wqsqfx | 1.9 | 17.8% | 101 |
| gh.mini.Gruwel 0.9 | 3.4 | 12.8% | 21 |
| dmh.robocode.robot.BlackDeath 9.2 | 3.8 | 12.1% | 5 |
| rz.HawkOnFire 0.1 | 4.9 | 11.2% | 3 |
| wit.Chuliath 1.0 | 6.4 | 6.7% | 0 |
| amk.ShizzleStiX.ShizzleStiX 0.6 | 7.3 | 6.1% | 0 |
| myl.nano.KomoriNinja 1.1 | 8.4 | 5.3% | 0 |
| dans.Cinnamon 1.2 | 8.6 | 4.9% | 0 |
| stelo.MyAgileRobot 0.2 | 9.4 | 4.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 67.3 | 84.4 | 11 / 35 | 4644 |
| 2 | 2 | 68.8 | 89.8 | 13 / 35 | 4879 |
| 3 | 2 | 68.3 | 88.3 | 14 / 35 | 4628 |
| 4 | 2 | 67.7 | 87.9 | 12 / 35 | 4423 |
| 5 | 1 | 68.8 | 88.6 | 18 / 35 | 4776 |
| 6 | 2 | 67.4 | 85.7 | 9 / 35 | 4658 |
| 7 | 2 | 65.9 | 78.7 | 11 / 35 | 4692 |
| 8 | 2 | 68.5 | 88.6 | 13 / 35 | 4814 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| cz.libors.Ogi v1 | 137 | 36% |
| gh.mini.Gruwel 0.9 | 40 | 75% |
| dmh.robocode.robot.BlackDeath 9.2 | 12 | 75% |
| rz.HawkOnFire 0.1 | 12 | 92% |
| amk.ShizzleStiX.ShizzleStiX 0.6 | 1 | 100% |

Hadur died in 180 of 280 rounds, at a mean tick of 1112. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| cz.libors.Ogi v1 | 112 | 62% | 167 |
| gh.mini.Gruwel 0.9 | 25 | 14% | 50 |
| dmh.robocode.robot.BlackDeath 9.2 | 16 | 9% | 26 |
| rz.HawkOnFire 0.1 | 16 | 9% | 21 |
| amk.ShizzleStiX.ShizzleStiX 0.6 | 6 | 3% | 9 |
| wit.Chuliath 1.0 | 4 | 2% | 5 |
| stelo.MyAgileRobot 0.2 | 1 | 1% | 2 |

Posture (Hadur's M records, 265 rounds): 187678 melee ticks, 136925 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 79 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 79 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 55572 sent, 49275 reached their opponent, 7741 virtual hits (15.7% of those reached).

## Melee bench: F36

hadur117.Hadur 3.27.1wqsqfx against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 279 over 8 battles (34.9 per battle, most in one battle 39). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.2 | 96.6 | 245 / 280 | 1.30 | 23.4% | 57119 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1wqsqfx | 1.0 | 23.4% | 245 |
| alpha.RainingFire 1.0 | 2.4 | 12.1% | 9 |
| bzdp.Pansy 2.1 | 3.9 | 11.5% | 4 |
| mz.Cork 0.1 | 4.1 | 11.0% | 9 |
| bvh.micro.Freya 0.3 | 4.5 | 10.8% | 8 |
| m3thos.Eva02 0.7.1 | 5.8 | 9.8% | 4 |
| bvh.mini.Fenrir 0.39 | 6.4 | 9.5% | 0 |
| dl.BetterWalls 1.0 | 8.1 | 4.8% | 0 |
| squidM.TentalceMeleeNano 1.1 | 9.3 | 3.8% | 1 |
| sample.MyFirstRobot 1.0 | 9.6 | 3.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 75.1 | 98.1 | 33 / 35 | 7743 |
| 2 | 1 | 73.2 | 93.7 | 26 / 35 | 6779 |
| 3 | 1 | 74.1 | 96.2 | 29 / 35 | 7121 |
| 4 | 1 | 74.8 | 99.7 | 34 / 35 | 6931 |
| 5 | 1 | 73.4 | 94.0 | 31 / 35 | 6834 |
| 6 | 1 | 74.6 | 98.7 | 31 / 35 | 7439 |
| 7 | 1 | 74.2 | 96.5 | 30 / 35 | 7187 |
| 8 | 1 | 74.2 | 96.2 | 31 / 35 | 7085 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| bvh.micro.Freya 0.3 | 58 | 95% |
| mz.Cork 0.1 | 51 | 96% |
| alpha.RainingFire 1.0 | 50 | 90% |
| bzdp.Pansy 2.1 | 49 | 96% |
| m3thos.Eva02 0.7.1 | 32 | 97% |
| bvh.mini.Fenrir 0.39 | 18 | 100% |

Hadur died in 35 of 280 rounds, at a mean tick of 831. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| alpha.RainingFire 1.0 | 9 | 26% | 47 |
| bvh.micro.Freya 0.3 | 8 | 23% | 51 |
| bzdp.Pansy 2.1 | 5 | 14% | 57 |
| mz.Cork 0.1 | 5 | 14% | 55 |
| m3thos.Eva02 0.7.1 | 5 | 14% | 37 |
| bvh.mini.Fenrir 0.39 | 3 | 9% | 27 |
| dl.BetterWalls 1.0 | 0 | 0% | 2 |
| squidM.TentalceMeleeNano 1.1 | 0 | 0% | 1 |
| sample.MyFirstRobot 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 264 rounds): 188551 melee ticks, 57540 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 43 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 41 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 1.

Targeting waves (264 rounds): 60423 sent, 54439 reached their opponent, 11692 virtual hits (21.5% of those reached).

## Melee bench: F37

hadur117.Hadur 3.27.1wqsqfx against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 360 over 8 battles (45.0 per battle, most in one battle 51). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.5 | 91.7 | 227 / 280 | 1.74 | 20.9% | 53317 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1wqsqfx | 1.0 | 20.9% | 227 |
| germ.TheMind .2 | 3.6 | 10.0% | 6 |
| com.syncleus.robocode.Dreadnaught 0.1 | 3.6 | 10.1% | 4 |
| EBBU.Sim2 1.02 | 4.4 | 9.3% | 7 |
| agrach.Dalek 1.0 | 5.6 | 9.2% | 8 |
| mn.nano.perceptual.Impact 1.3.0 | 5.9 | 8.7% | 2 |
| stelo.UntouchableNano 1.3 | 6.3 | 8.7% | 18 |
| lmk.ACPFinal 0.1 | 6.6 | 8.6% | 3 |
| mb.Beast 0.1 | 8.8 | 7.4% | 3 |
| skm.Ryubot 1.0 | 9.3 | 7.2% | 2 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.2 | 89.5 | 27 / 35 | 6810 |
| 2 | 1 | 70.3 | 90.5 | 28 / 35 | 6616 |
| 3 | 1 | 71.8 | 94.6 | 31 / 35 | 7012 |
| 4 | 1 | 70.8 | 94.0 | 30 / 35 | 6329 |
| 5 | 1 | 70.2 | 91.1 | 27 / 35 | 6660 |
| 6 | 1 | 70.5 | 93.3 | 27 / 35 | 6702 |
| 7 | 1 | 70.4 | 91.7 | 29 / 35 | 6622 |
| 8 | 1 | 69.8 | 89.2 | 28 / 35 | 6566 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| com.syncleus.robocode.Dreadnaught 0.1 | 38 | 95% |
| germ.TheMind .2 | 36 | 100% |
| stelo.UntouchableNano 1.3 | 36 | 78% |
| agrach.Dalek 1.0 | 35 | 97% |
| lmk.ACPFinal 0.1 | 28 | 100% |
| mb.Beast 0.1 | 28 | 100% |
| EBBU.Sim2 1.02 | 22 | 100% |
| skm.Ryubot 1.0 | 12 | 100% |
| mn.nano.perceptual.Impact 1.3.0 | 4 | 75% |

Hadur died in 54 of 280 rounds, at a mean tick of 429. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| mn.nano.perceptual.Impact 1.3.0 | 13 | 24% | 21 |
| stelo.UntouchableNano 1.3 | 9 | 17% | 39 |
| agrach.Dalek 1.0 | 7 | 13% | 46 |
| lmk.ACPFinal 0.1 | 7 | 13% | 30 |
| EBBU.Sim2 1.02 | 6 | 11% | 24 |
| com.syncleus.robocode.Dreadnaught 0.1 | 4 | 7% | 54 |
| germ.TheMind .2 | 4 | 7% | 30 |
| mb.Beast 0.1 | 2 | 4% | 24 |
| skm.Ryubot 1.0 | 2 | 4% | 5 |

Posture (Hadur's M records, 265 rounds): 123029 melee ticks, 27623 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 81 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 81 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 39938 sent, 34183 reached their opponent, 10233 virtual hits (29.9% of those reached).

## Melee bench: F38

hadur117.Hadur 3.27.1wqsqfx against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 240 over 8 battles (30.0 per battle, most in one battle 38). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.7 | 92.8 | 202 / 280 | 1.65 | 21.1% | 49892 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1wqsqfx | 1.0 | 21.1% | 202 |
| justin.Mallais 14.0 | 2.0 | 14.9% | 48 |
| bvh.mini.Freya 0.55 | 3.4 | 12.4% | 13 |
| bts.mega.Gnarly 1.4 | 4.5 | 10.9% | 12 |
| kdf.KoulDestroyer 1.0 | 4.8 | 10.5% | 3 |
| cs.Wren 1.0 | 5.4 | 9.7% | 2 |
| davidalves.net.DuelistNanoMelee 1.01 | 7.4 | 6.6% | 0 |
| kawigi.spare.SpareParts 0.7.6nosnd | 7.8 | 6.0% | 0 |
| matt.UnderDark3 2.4.34 | 9.0 | 4.4% | 0 |
| bzdp.BoxCar 2.0 | 9.9 | 3.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.4 | 93.7 | 24 / 35 | 6762 |
| 2 | 1 | 71.7 | 92.4 | 28 / 35 | 6184 |
| 3 | 1 | 72.5 | 94.6 | 29 / 35 | 6178 |
| 4 | 1 | 72.1 | 93.7 | 26 / 35 | 6562 |
| 5 | 1 | 71.2 | 92.7 | 23 / 35 | 6007 |
| 6 | 1 | 71.6 | 91.1 | 25 / 35 | 6208 |
| 7 | 1 | 70.7 | 90.8 | 23 / 35 | 5838 |
| 8 | 1 | 71.5 | 93.3 | 24 / 35 | 6153 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| justin.Mallais 14.0 | 104 | 79% |
| bts.mega.Gnarly 1.4 | 44 | 93% |
| bvh.mini.Freya 0.55 | 38 | 87% |
| kdf.KoulDestroyer 1.0 | 29 | 93% |
| cs.Wren 1.0 | 14 | 100% |
| kawigi.spare.SpareParts 0.7.6nosnd | 4 | 100% |
| davidalves.net.DuelistNanoMelee 1.01 | 1 | 100% |

Hadur died in 78 of 280 rounds, at a mean tick of 782. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| justin.Mallais 14.0 | 36 | 46% | 121 |
| kdf.KoulDestroyer 1.0 | 14 | 18% | 28 |
| bvh.mini.Freya 0.55 | 13 | 17% | 42 |
| bts.mega.Gnarly 1.4 | 9 | 12% | 54 |
| cs.Wren 1.0 | 5 | 6% | 22 |
| davidalves.net.DuelistNanoMelee 1.01 | 1 | 1% | 5 |
| kawigi.spare.SpareParts 0.7.6nosnd | 0 | 0% | 5 |
| matt.UnderDark3 2.4.34 | 0 | 0% | 2 |

Posture (Hadur's M records, 264 rounds): 174565 melee ticks, 60772 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 38 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 38 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 54991 sent, 48399 reached their opponent, 10908 virtual hits (22.5% of those reached).

## Melee bench: F39

hadur117.Hadur 3.27.1wqsqfx against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 227 over 8 battles (28.4 per battle, most in one battle 32). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.1 | 95.7 | 231 / 280 | 1.34 | 24.7% | 54739 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1wqsqfx | 1.0 | 24.7% | 231 |
| bvh.fry.Freya 0.82 | 2.0 | 16.2% | 15 |
| az.Ololobot 0.2.4 | 3.0 | 13.7% | 33 |
| winamp32.micro.MicroMacro 1.0 | 4.5 | 9.6% | 1 |
| gimp.GimpBot 0.1 | 4.9 | 8.9% | 0 |
| apollokidd.ApolloKidd 0.9 | 6.0 | 7.7% | 0 |
| stelo.SoRobotNanoMelee 1.2 | 7.1 | 7.0% | 0 |
| whitesquare.robots.SkynetAdvanced 1.1 | 7.8 | 6.6% | 0 |
| dcs.Eater_of_Worlds 1.1.3-A | 8.8 | 5.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.7 | 95.7 | 29 / 35 | 6580 |
| 2 | 1 | 74.2 | 98.6 | 31 / 35 | 7037 |
| 3 | 1 | 73.1 | 96.8 | 29 / 35 | 6616 |
| 4 | 1 | 73.3 | 96.4 | 28 / 35 | 7074 |
| 5 | 1 | 74.3 | 98.2 | 31 / 35 | 7323 |
| 6 | 1 | 71.8 | 88.9 | 23 / 35 | 6776 |
| 7 | 1 | 72.4 | 94.6 | 28 / 35 | 6501 |
| 8 | 1 | 73.3 | 96.4 | 32 / 35 | 6832 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| bvh.fry.Freya 0.82 | 125 | 95% |
| az.Ololobot 0.2.4 | 101 | 82% |
| winamp32.micro.MicroMacro 1.0 | 17 | 94% |
| gimp.GimpBot 0.1 | 9 | 100% |
| apollokidd.ApolloKidd 0.9 | 2 | 100% |
| stelo.SoRobotNanoMelee 1.2 | 1 | 100% |
| dcs.Eater_of_Worlds 1.1.3-A | 1 | 100% |

Hadur died in 49 of 280 rounds, at a mean tick of 1064. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| az.Ololobot 0.2.4 | 23 | 47% | 117 |
| bvh.fry.Freya 0.82 | 16 | 33% | 104 |
| winamp32.micro.MicroMacro 1.0 | 3 | 6% | 26 |
| gimp.GimpBot 0.1 | 3 | 6% | 21 |
| apollokidd.ApolloKidd 0.9 | 2 | 4% | 6 |
| stelo.SoRobotNanoMelee 1.2 | 2 | 4% | 4 |
| dcs.Eater_of_Worlds 1.1.3-A | 0 | 0% | 1 |
| whitesquare.robots.SkynetAdvanced 1.1 | 0 | 0% | 1 |

Posture (Hadur's M records, 265 rounds): 192891 melee ticks, 112804 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 47 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 47 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 54752 sent, 49330 reached their opponent, 9589 virtual hits (19.4% of those reached).

## Melee bench: F40

hadur117.Hadur 3.27.1wqsqfx against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 275 over 8 battles (34.4 per battle, most in one battle 42). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.1 | 94.6 | 221 / 280 | 1.49 | 22.3% | 52336 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1wqsqfx | 1.0 | 22.3% | 221 |
| kawigi.mini.Coriantumr 1.1 | 2.1 | 14.2% | 23 |
| kano.gamma.KanoGamma 1.8 | 2.9 | 12.4% | 16 |
| mz.AntiGrav 1.0 | 4.5 | 10.4% | 2 |
| Polkwane.SmashMelee 1.0 | 4.8 | 10.1% | 8 |
| stelo.Randomness 1.0 | 6.0 | 9.3% | 9 |
| alpha.BlackIce 1.0 | 6.9 | 8.3% | 1 |
| amk.superstrike.SuperStrike 0.3 | 7.9 | 6.8% | 0 |
| testantiswapgun.AntiSwap 1.0 | 9.0 | 3.5% | 0 |
| sample.Corners 1.0 | 10.0 | 2.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.0 | 92.4 | 27 / 35 | 6808 |
| 2 | 1 | 72.8 | 93.3 | 27 / 35 | 6424 |
| 3 | 1 | 72.2 | 92.7 | 23 / 35 | 6321 |
| 4 | 1 | 73.6 | 95.6 | 30 / 35 | 6775 |
| 5 | 1 | 73.8 | 96.8 | 31 / 35 | 6744 |
| 6 | 1 | 73.7 | 96.5 | 28 / 35 | 6687 |
| 7 | 1 | 72.9 | 94.6 | 28 / 35 | 6216 |
| 8 | 1 | 72.8 | 94.9 | 27 / 35 | 6361 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kawigi.mini.Coriantumr 1.1 | 103 | 90% |
| kano.gamma.KanoGamma 1.8 | 56 | 84% |
| mz.AntiGrav 1.0 | 34 | 97% |
| Polkwane.SmashMelee 1.0 | 25 | 92% |
| stelo.Randomness 1.0 | 21 | 81% |
| alpha.BlackIce 1.0 | 5 | 100% |
| amk.superstrike.SuperStrike 0.3 | 2 | 100% |

Hadur died in 59 of 280 rounds, at a mean tick of 862. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kawigi.mini.Coriantumr 1.1 | 18 | 31% | 74 |
| kano.gamma.KanoGamma 1.8 | 15 | 25% | 77 |
| stelo.Randomness 1.0 | 10 | 17% | 37 |
| mz.AntiGrav 1.0 | 7 | 12% | 31 |
| Polkwane.SmashMelee 1.0 | 7 | 12% | 23 |
| alpha.BlackIce 1.0 | 2 | 3% | 18 |
| amk.superstrike.SuperStrike 0.3 | 0 | 0% | 11 |
| testantiswapgun.AntiSwap 1.0 | 0 | 0% | 6 |
| sample.Corners 1.0 | 0 | 0% | 3 |

Posture (Hadur's M records, 264 rounds): 188616 melee ticks, 63764 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 94 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 94 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 59753 sent, 53639 reached their opponent, 11239 virtual hits (21.0% of those reached).

## Melee bench: F41

hadur117.Hadur 3.27.1wqsqfx against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 215 over 8 battles (26.9 per battle, most in one battle 32). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.8 | 90.6 | 189 / 280 | 1.84 | 20.1% | 43781 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1wqsqfx | 1.0 | 20.1% | 189 |
| eem.EvBotNG v12.8 | 2.0 | 15.5% | 60 |
| lessonz.robocode.Oz 0.5.0 | 3.5 | 12.4% | 12 |
| ary.Swarm 1.1 | 3.6 | 12.8% | 8 |
| simonton.nano.MeleeSeed 1.8 | 5.1 | 10.5% | 8 |
| shrub.Silver v048 | 5.8 | 9.2% | 3 |
| zyx.nano.Ant 1.1 | 7.0 | 7.0% | 0 |
| stelo.Mirror 1.1 | 8.4 | 5.1% | 1 |
| jsal.Jsalbot 1.0 | 8.6 | 4.9% | 0 |
| acogdev.alpha 0.2 | 10.0 | 2.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.1 | 88.3 | 25 / 35 | 5297 |
| 2 | 1 | 71.2 | 92.7 | 23 / 35 | 5435 |
| 3 | 1 | 71.5 | 93.7 | 25 / 35 | 5653 |
| 4 | 1 | 71.2 | 91.1 | 24 / 35 | 5593 |
| 5 | 1 | 70.2 | 88.6 | 20 / 35 | 5550 |
| 6 | 1 | 69.0 | 84.1 | 18 / 35 | 5455 |
| 7 | 1 | 71.6 | 92.7 | 29 / 35 | 5290 |
| 8 | 1 | 71.6 | 94.0 | 25 / 35 | 5508 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.EvBotNG v12.8 | 125 | 80% |
| lessonz.robocode.Oz 0.5.0 | 44 | 89% |
| ary.Swarm 1.1 | 37 | 92% |
| simonton.nano.MeleeSeed 1.8 | 12 | 75% |
| shrub.Silver v048 | 8 | 63% |
| stelo.Mirror 1.1 | 2 | 100% |

Hadur died in 93 of 280 rounds, at a mean tick of 978. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.EvBotNG v12.8 | 45 | 48% | 134 |
| simonton.nano.MeleeSeed 1.8 | 17 | 18% | 34 |
| ary.Swarm 1.1 | 11 | 12% | 50 |
| lessonz.robocode.Oz 0.5.0 | 11 | 12% | 31 |
| shrub.Silver v048 | 7 | 8% | 19 |
| jsal.Jsalbot 1.0 | 1 | 1% | 3 |
| stelo.Mirror 1.1 | 0 | 0% | 5 |
| zyx.nano.Ant 1.1 | 0 | 0% | 4 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 265 rounds): 194631 melee ticks, 110940 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 118 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 118 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 60479 sent, 54089 reached their opponent, 8298 virtual hits (15.3% of those reached).

## Melee bench: F42

hadur117.Hadur 3.27.1wqsqfx against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 253 over 8 battles (31.6 per battle, most in one battle 38). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.2 | 96.9 | 248 / 280 | 1.28 | 23.4% | 61968 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1wqsqfx | 1.0 | 23.4% | 248 |
| wompi.Wallaby 5.1 | 2.0 | 14.7% | 19 |
| maribo.mini.MiniQuester 0.1 | 3.0 | 13.2% | 8 |
| ara.Shera 0.88 | 4.0 | 11.2% | 4 |
| amz.NanoClone 1.41 | 5.0 | 9.2% | 0 |
| dsw.StaticD 1.0 | 6.1 | 7.1% | 1 |
| stelo.MirrorMicro 1.0 | 7.9 | 5.5% | 0 |
| maribo.IotaCT 1.1 | 7.9 | 5.9% | 0 |
| mme.NikeEnhanced 2.0 | 8.4 | 5.3% | 0 |
| de.simpleworks.robocode.bots.swiBot 1.1 | 9.8 | 4.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.6 | 97.1 | 32 / 35 | 8015 |
| 2 | 1 | 74.2 | 95.9 | 29 / 35 | 7746 |
| 3 | 1 | 74.5 | 97.5 | 31 / 35 | 8020 |
| 4 | 1 | 73.6 | 94.3 | 30 / 35 | 7653 |
| 5 | 1 | 74.1 | 98.4 | 31 / 35 | 7391 |
| 6 | 1 | 74.0 | 95.9 | 31 / 35 | 7774 |
| 7 | 1 | 74.2 | 97.8 | 31 / 35 | 7730 |
| 8 | 1 | 74.2 | 98.1 | 33 / 35 | 7639 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| wompi.Wallaby 5.1 | 156 | 97% |
| maribo.mini.MiniQuester 0.1 | 76 | 96% |
| ara.Shera 0.88 | 15 | 80% |
| amz.NanoClone 1.41 | 7 | 100% |
| dsw.StaticD 1.0 | 5 | 80% |
| stelo.MirrorMicro 1.0 | 1 | 100% |

Hadur died in 32 of 280 rounds, at a mean tick of 843. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| wompi.Wallaby 5.1 | 16 | 50% | 132 |
| ara.Shera 0.88 | 8 | 25% | 41 |
| maribo.mini.MiniQuester 0.1 | 4 | 13% | 75 |
| dsw.StaticD 1.0 | 2 | 6% | 13 |
| amz.NanoClone 1.41 | 1 | 3% | 8 |
| mme.NikeEnhanced 2.0 | 1 | 3% | 2 |
| de.simpleworks.robocode.bots.swiBot 1.1 | 0 | 0% | 4 |
| stelo.MirrorMicro 1.0 | 0 | 0% | 3 |
| maribo.IotaCT 1.1 | 0 | 0% | 2 |

Posture (Hadur's M records, 265 rounds): 198147 melee ticks, 67745 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 32 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 32 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 60365 sent, 54344 reached their opponent, 12518 virtual hits (23.0% of those reached).

## Melee bench: F43

hadur117.Hadur 3.27.1wqsqfx against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 236 over 8 battles (29.5 per battle, most in one battle 33). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.4 | 84.4 | 106 / 280 | 2.40 | 18.3% | 43190 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| jk.melee.Neuromancer 7.12 | 1.3 | 19.5% | 142 |
| hadur117.Hadur 3.27.1wqsqfx | 1.8 | 18.3% | 106 |
| brainfade.melee.Dusk 0.44 | 3.1 | 12.8% | 24 |
| wcsv.melee.EngineerMelee 0.1 | 4.1 | 10.8% | 3 |
| dummy.micro.Sparrow 2.5 | 4.9 | 10.5% | 3 |
| Krabb.akim2.Akim2 1.1b | 5.9 | 9.5% | 1 |
| jab.DiamondStealer 5 | 7.4 | 7.5% | 0 |
| mz.NanoGod 2.02 | 7.6 | 7.3% | 1 |
| cvt.Firsty 1.0 | 9.0 | 3.4% | 0 |
| sample.SittingDuck 1.0 | 10.0 | 0.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 69.8 | 84.8 | 15 / 35 | 5578 |
| 2 | 2 | 70.1 | 87.0 | 15 / 35 | 5428 |
| 3 | 2 | 68.3 | 81.6 | 11 / 35 | 5025 |
| 4 | 2 | 68.9 | 81.9 | 13 / 35 | 5388 |
| 5 | 2 | 69.5 | 85.1 | 13 / 35 | 5426 |
| 6 | 2 | 68.5 | 80.0 | 10 / 35 | 5604 |
| 7 | 1 | 70.2 | 88.3 | 15 / 35 | 5353 |
| 8 | 1 | 69.9 | 87.0 | 14 / 35 | 5388 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| jk.melee.Neuromancer 7.12 | 114 | 46% |
| brainfade.melee.Dusk 0.44 | 38 | 84% |
| dummy.micro.Sparrow 2.5 | 9 | 89% |
| Krabb.akim2.Akim2 1.1b | 8 | 88% |
| wcsv.melee.EngineerMelee 0.1 | 6 | 100% |
| mz.NanoGod 2.02 | 1 | 0% |

Hadur died in 174 of 280 rounds, at a mean tick of 1415. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| jk.melee.Neuromancer 7.12 | 95 | 55% | 152 |
| brainfade.melee.Dusk 0.44 | 25 | 14% | 54 |
| wcsv.melee.EngineerMelee 0.1 | 21 | 12% | 25 |
| dummy.micro.Sparrow 2.5 | 18 | 10% | 26 |
| mz.NanoGod 2.02 | 6 | 3% | 8 |
| jab.DiamondStealer 5 | 5 | 3% | 6 |
| Krabb.akim2.Akim2 1.1b | 4 | 2% | 9 |

Posture (Hadur's M records, 267 rounds): 202125 melee ticks, 185324 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 32 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 32 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 60572 sent, 54198 reached their opponent, 9559 virtual hits (17.6% of those reached).

## Melee bench: F44

hadur117.Hadur 3.27.1wqsqfx against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 264 over 8 battles (33.0 per battle, most in one battle 43). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.2 | 96.7 | 240 / 280 | 1.30 | 23.4% | 59911 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1wqsqfx | 1.0 | 23.4% | 240 |
| stelo.Liblix 0.3.1 | 2.3 | 15.0% | 29 |
| tzu.TheArtOfWar 1.2 | 2.8 | 14.1% | 10 |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 4.1 | 9.5% | 0 |
| stf.PanzerGeneral 0.1 | 6.0 | 7.4% | 1 |
| wompi.Quokka 1.6 | 6.5 | 7.0% | 0 |
| jwirde.Gort 2.0 | 6.5 | 7.2% | 0 |
| disan.Chair 2.2.0 | 7.0 | 7.1% | 0 |
| amk.jointstrike.JointStrike 0.2 | 9.3 | 4.7% | 0 |
| sample.Crazy 1.0 | 9.6 | 4.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.5 | 98.1 | 33 / 35 | 7474 |
| 2 | 1 | 75.0 | 99.0 | 33 / 35 | 7673 |
| 3 | 1 | 73.9 | 96.8 | 30 / 35 | 7317 |
| 4 | 1 | 74.4 | 96.8 | 30 / 35 | 7667 |
| 5 | 1 | 73.3 | 93.7 | 24 / 35 | 7337 |
| 6 | 1 | 74.2 | 96.8 | 29 / 35 | 7380 |
| 7 | 1 | 74.6 | 97.5 | 33 / 35 | 7753 |
| 8 | 1 | 73.5 | 94.9 | 28 / 35 | 7310 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| stelo.Liblix 0.3.1 | 127 | 91% |
| tzu.TheArtOfWar 1.2 | 99 | 96% |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 13 | 100% |
| stf.PanzerGeneral 0.1 | 6 | 100% |
| disan.Chair 2.2.0 | 5 | 100% |
| amk.jointstrike.JointStrike 0.2 | 2 | 100% |
| jwirde.Gort 2.0 | 1 | 100% |
| sample.Crazy 1.0 | 1 | 100% |
| wompi.Quokka 1.6 | 1 | 100% |

Hadur died in 40 of 280 rounds, at a mean tick of 916. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| stelo.Liblix 0.3.1 | 19 | 48% | 147 |
| tzu.TheArtOfWar 1.2 | 13 | 33% | 88 |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 3 | 8% | 8 |
| wompi.Quokka 1.6 | 2 | 5% | 7 |
| stf.PanzerGeneral 0.1 | 2 | 5% | 6 |
| amk.jointstrike.JointStrike 0.2 | 1 | 3% | 4 |
| jwirde.Gort 2.0 | 0 | 0% | 11 |
| disan.Chair 2.2.0 | 0 | 0% | 5 |
| sample.Crazy 1.0 | 0 | 0% | 4 |

Posture (Hadur's M records, 265 rounds): 194374 melee ticks, 72840 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 41 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 41 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 63031 sent, 57133 reached their opponent, 12584 virtual hits (22.0% of those reached).

## Melee bench: F45

hadur117.Hadur 3.27.1wqsqfx against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 250 over 8 battles (31.3 per battle, most in one battle 43). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.6 | 90.6 | 170 / 280 | 1.85 | 21.3% | 53077 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1wqsqfx | 1.0 | 21.3% | 170 |
| jje.BagPuss 1.2 | 2.5 | 12.6% | 18 |
| myl.nano.Graviton 1.10 | 3.1 | 11.1% | 3 |
| eem.IWillFireNoBullet v2.8 | 3.5 | 11.2% | 74 |
| sul.Lunar 1.1 | 4.9 | 10.0% | 7 |
| pez.mini.ChironexFleckeri 0.5 | 6.8 | 8.4% | 4 |
| fm.claire 1.7 | 6.9 | 8.5% | 0 |
| hvilela.HVilela 0.9 | 7.4 | 8.2% | 2 |
| wit.Deep7 2.0 | 9.1 | 4.9% | 2 |
| abud.ThirdRobo 1.0 | 9.9 | 3.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.9 | 90.8 | 20 / 35 | 6635 |
| 2 | 1 | 71.9 | 91.4 | 20 / 35 | 6899 |
| 3 | 1 | 71.1 | 91.1 | 19 / 35 | 6424 |
| 4 | 1 | 71.9 | 92.7 | 26 / 35 | 6539 |
| 5 | 1 | 72.1 | 92.7 | 22 / 35 | 6719 |
| 6 | 1 | 70.7 | 87.3 | 22 / 35 | 6447 |
| 7 | 1 | 72.1 | 91.1 | 20 / 35 | 6993 |
| 8 | 1 | 70.8 | 87.3 | 21 / 35 | 6421 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.IWillFireNoBullet v2.8 | 90 | 53% |
| jje.BagPuss 1.2 | 50 | 86% |
| myl.nano.Graviton 1.10 | 37 | 95% |
| sul.Lunar 1.1 | 22 | 91% |
| pez.mini.ChironexFleckeri 0.5 | 13 | 100% |
| fm.claire 1.7 | 6 | 100% |
| hvilela.HVilela 0.9 | 3 | 100% |
| wit.Deep7 2.0 | 2 | 100% |

Hadur died in 111 of 280 rounds, at a mean tick of 1387. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.IWillFireNoBullet v2.8 | 45 | 41% | 0 |
| jje.BagPuss 1.2 | 27 | 24% | 104 |
| myl.nano.Graviton 1.10 | 11 | 10% | 52 |
| sul.Lunar 1.1 | 8 | 7% | 48 |
| pez.mini.ChironexFleckeri 0.5 | 6 | 5% | 21 |
| fm.claire 1.7 | 6 | 5% | 19 |
| hvilela.HVilela 0.9 | 6 | 5% | 18 |
| wit.Deep7 2.0 | 1 | 1% | 11 |
| abud.ThirdRobo 1.0 | 1 | 1% | 3 |

Posture (Hadur's M records, 264 rounds): 232570 melee ticks, 110547 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 103 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 103 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 71292 sent, 65286 reached their opponent, 11350 virtual hits (17.4% of those reached).

## Melee bench: F46

hadur117.Hadur 3.27.1wqsqfx against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 209 over 8 battles (26.1 per battle, most in one battle 33). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.0 | 86.9 | 144 / 280 | 2.18 | 18.6% | 41931 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1wqsqfx | 1.1 | 18.6% | 144 |
| kc.mini.Mirage 0.2 | 2.3 | 16.3% | 54 |
| rsalesc.melee.Medina 0.4.5 | 2.6 | 15.6% | 69 |
| mz.MicroSheep 1.0 | 4.1 | 10.4% | 3 |
| cx.Princess 1.0 | 5.0 | 9.6% | 5 |
| sadoner.killer 0.2 | 5.9 | 9.2% | 2 |
| arthord.NanoSatanMelee Beta | 7.0 | 7.3% | 2 |
| jeremyreeder.collective.Prophet 5 | 8.0 | 5.8% | 1 |
| kurios.DOSexe .9a | 9.0 | 4.7% | 0 |
| mbro.Detektor3 0.1.1 | 10.0 | 2.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.3 | 92.1 | 24 / 35 | 6023 |
| 2 | 1 | 69.8 | 88.3 | 21 / 35 | 5135 |
| 3 | 1 | 68.9 | 87.9 | 16 / 35 | 5273 |
| 4 | 1 | 68.9 | 87.3 | 20 / 35 | 5033 |
| 5 | 1 | 68.0 | 84.1 | 16 / 35 | 5063 |
| 6 | 2 | 67.2 | 82.2 | 13 / 35 | 4898 |
| 7 | 1 | 69.0 | 86.7 | 16 / 35 | 5402 |
| 8 | 1 | 68.8 | 87.0 | 18 / 35 | 5104 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kc.mini.Mirage 0.2 | 109 | 81% |
| rsalesc.melee.Medina 0.4.5 | 57 | 60% |
| cx.Princess 1.0 | 15 | 93% |
| mz.MicroSheep 1.0 | 6 | 83% |
| arthord.NanoSatanMelee Beta | 2 | 100% |
| sadoner.killer 0.2 | 2 | 50% |

Hadur died in 136 of 280 rounds, at a mean tick of 942. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kc.mini.Mirage 0.2 | 55 | 40% | 134 |
| rsalesc.melee.Medina 0.4.5 | 45 | 33% | 86 |
| sadoner.killer 0.2 | 12 | 9% | 15 |
| mz.MicroSheep 1.0 | 9 | 7% | 14 |
| cx.Princess 1.0 | 7 | 5% | 19 |
| arthord.NanoSatanMelee Beta | 4 | 3% | 5 |
| kurios.DOSexe .9a | 3 | 2% | 3 |
| jeremyreeder.collective.Prophet 5 | 1 | 1% | 1 |
| mbro.Detektor3 0.1.1 | 0 | 0% | 1 |

Posture (Hadur's M records, 267 rounds): 192670 melee ticks, 110534 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 33 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 33 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 54901 sent, 48605 reached their opponent, 7874 virtual hits (16.2% of those reached).

