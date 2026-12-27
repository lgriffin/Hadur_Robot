# Bench suite: melee-census-317.txt

## Melee bench: F01

hadur117.Hadur 3.27.1wk against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 632 over 8 battles (79.0 per battle, most in one battle 109). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.8 | 92.5 | 166 / 280 | 1.68 | 20.1% | 49915 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1wk | 1.0 | 20.1% | 166 |
| voidious.Diamond 1.8.28 | 2.0 | 18.0% | 96 |
| simonton.nano.WeekendObsession_Melee 1.0 | 3.5 | 11.1% | 2 |
| sgp.JollyNinja 3.53 | 3.6 | 11.0% | 9 |
| lorneswork.Predator 1.0 | 5.5 | 9.5% | 4 |
| mz.MicroGodMelee 1 | 5.6 | 9.2% | 3 |
| adt.Ar2 1.0 | 6.8 | 7.9% | 1 |
| kawigi.sbf.FloodSonnet 0.9 | 8.4 | 5.5% | 0 |
| skm.butterfly 1.0 | 8.6 | 4.8% | 0 |
| mym.EdgeStalker 1.0 | 10.0 | 2.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.4 | 93.3 | 23 / 35 | 6433 |
| 2 | 1 | 71.0 | 91.4 | 21 / 35 | 6254 |
| 3 | 1 | 70.4 | 90.5 | 15 / 35 | 6572 |
| 4 | 1 | 70.4 | 93.0 | 21 / 35 | 5918 |
| 5 | 1 | 70.9 | 93.3 | 19 / 35 | 6300 |
| 6 | 1 | 69.8 | 90.8 | 20 / 35 | 5890 |
| 7 | 1 | 71.7 | 95.2 | 25 / 35 | 6318 |
| 8 | 1 | 71.1 | 92.1 | 22 / 35 | 6230 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| voidious.Diamond 1.8.28 | 183 | 66% |
| sgp.JollyNinja 3.53 | 23 | 83% |
| simonton.nano.WeekendObsession_Melee 1.0 | 13 | 85% |
| mz.MicroGodMelee 1 | 6 | 100% |
| lorneswork.Predator 1.0 | 6 | 83% |
| adt.Ar2 1.0 | 3 | 100% |
| mym.EdgeStalker 1.0 | 1 | 100% |
| kawigi.sbf.FloodSonnet 0.9 | 1 | 100% |

Hadur died in 115 of 280 rounds, at a mean tick of 1438. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| voidious.Diamond 1.8.28 | 76 | 66% | 198 |
| sgp.JollyNinja 3.53 | 18 | 16% | 28 |
| simonton.nano.WeekendObsession_Melee 1.0 | 8 | 7% | 20 |
| lorneswork.Predator 1.0 | 7 | 6% | 11 |
| mz.MicroGodMelee 1 | 2 | 2% | 11 |
| adt.Ar2 1.0 | 2 | 2% | 9 |
| skm.butterfly 1.0 | 1 | 1% | 2 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 265 rounds): 180100 melee ticks, 357743 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 89 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 89 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 55295 sent, 49020 reached their opponent, 9727 virtual hits (19.8% of those reached).

## Melee bench: F02

hadur117.Hadur 3.27.1wk against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 316 over 8 battles (39.5 per battle, most in one battle 48). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.8 | 88.4 | 170 / 280 | 2.05 | 20.4% | 49960 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1wk | 1.0 | 20.4% | 170 |
| pulsar.PulsarMax 0.8.9 | 2.4 | 14.3% | 53 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 2.8 | 13.3% | 20 |
| lrem.micro.SpikeSoldier 0.4 | 4.1 | 11.5% | 4 |
| com.cohesiva.robocode.ManOwaR 1.0 | 4.8 | 9.9% | 13 |
| Noran.BitchingElk 0.054 | 6.6 | 8.0% | 6 |
| fnc.bandit.Bandit 5.2.0 | 6.9 | 7.6% | 2 |
| sch.Simone 0.3d | 7.5 | 7.1% | 10 |
| stelo.PatternRobot 1.0 | 9.1 | 4.6% | 2 |
| fullsail.SweetTea 1.1 | 9.9 | 3.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.0 | 95.2 | 28 / 35 | 6381 |
| 2 | 1 | 71.9 | 92.4 | 23 / 35 | 6399 |
| 3 | 1 | 70.5 | 86.7 | 21 / 35 | 6409 |
| 4 | 1 | 69.8 | 87.0 | 21 / 35 | 5479 |
| 5 | 1 | 70.8 | 87.9 | 19 / 35 | 6361 |
| 6 | 1 | 71.1 | 89.2 | 19 / 35 | 6673 |
| 7 | 1 | 69.3 | 82.9 | 18 / 35 | 6110 |
| 8 | 1 | 69.9 | 85.7 | 21 / 35 | 6148 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| pulsar.PulsarMax 0.8.9 | 85 | 67% |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 55 | 80% |
| com.cohesiva.robocode.ManOwaR 1.0 | 27 | 78% |
| lrem.micro.SpikeSoldier 0.4 | 20 | 95% |
| Noran.BitchingElk 0.054 | 17 | 88% |
| sch.Simone 0.3d | 11 | 73% |
| fnc.bandit.Bandit 5.2.0 | 3 | 100% |
| fullsail.SweetTea 1.1 | 2 | 100% |
| stelo.PatternRobot 1.0 | 1 | 100% |

Hadur died in 110 of 280 rounds, at a mean tick of 953. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pulsar.PulsarMax 0.8.9 | 41 | 37% | 86 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 19 | 17% | 60 |
| com.cohesiva.robocode.ManOwaR 1.0 | 15 | 14% | 43 |
| lrem.micro.SpikeSoldier 0.4 | 15 | 14% | 23 |
| sch.Simone 0.3d | 8 | 7% | 18 |
| Noran.BitchingElk 0.054 | 4 | 4% | 27 |
| fnc.bandit.Bandit 5.2.0 | 3 | 3% | 12 |
| fullsail.SweetTea 1.1 | 3 | 3% | 6 |
| stelo.PatternRobot 1.0 | 2 | 2% | 5 |

Posture (Hadur's M records, 265 rounds): 217604 melee ticks, 62173 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 74 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 74 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 72997 sent, 67072 reached their opponent, 11685 virtual hits (17.4% of those reached).

## Melee bench: F03

hadur117.Hadur 3.27.1wk against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 235 over 8 battles (29.4 per battle, most in one battle 35). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.6 | 95.2 | 252 / 280 | 1.43 | 23.1% | 65390 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1wk | 1.0 | 23.1% | 252 |
| radnor.DoctorBob 1.42 | 2.4 | 13.2% | 8 |
| vuen.Cake 2.51 | 2.6 | 13.0% | 12 |
| kawigi.nano.Lib 1.0 | 4.0 | 11.9% | 7 |
| adt.Ar1 2.1 | 5.6 | 8.0% | 0 |
| urdos.URDOS 1.3 | 6.0 | 8.0% | 0 |
| oa.weak.FlyMk1 0.1 | 6.8 | 6.9% | 0 |
| ghent.ArthurPanzergon 1.0.0 | 7.9 | 6.0% | 0 |
| de.simpleworks.robocode.bots.swiBot 1.0 | 9.1 | 5.2% | 0 |
| bwbaugh.nano.Tirunculus 0.0.0a | 9.6 | 4.9% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.1 | 94.3 | 31 / 35 | 7764 |
| 2 | 1 | 74.5 | 98.1 | 34 / 35 | 8442 |
| 3 | 1 | 74.0 | 95.2 | 31 / 35 | 8617 |
| 4 | 1 | 74.5 | 100.0 | 35 / 35 | 8055 |
| 5 | 1 | 74.7 | 98.4 | 32 / 35 | 8597 |
| 6 | 1 | 74.6 | 97.1 | 33 / 35 | 8618 |
| 7 | 1 | 71.9 | 88.6 | 28 / 35 | 7614 |
| 8 | 1 | 71.8 | 89.8 | 28 / 35 | 7683 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| vuen.Cake 2.51 | 131 | 96% |
| radnor.DoctorBob 1.42 | 84 | 99% |
| kawigi.nano.Lib 1.0 | 26 | 100% |
| oa.weak.FlyMk1 0.1 | 14 | 100% |
| adt.Ar1 2.1 | 2 | 100% |
| urdos.URDOS 1.3 | 1 | 100% |

Hadur died in 28 of 280 rounds, at a mean tick of 531. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| vuen.Cake 2.51 | 8 | 29% | 131 |
| bwbaugh.nano.Tirunculus 0.0.0a | 7 | 25% | 11 |
| radnor.DoctorBob 1.42 | 4 | 14% | 69 |
| urdos.URDOS 1.3 | 4 | 14% | 7 |
| kawigi.nano.Lib 1.0 | 2 | 7% | 36 |
| oa.weak.FlyMk1 0.1 | 2 | 7% | 14 |
| ghent.ArthurPanzergon 1.0.0 | 1 | 4% | 1 |
| adt.Ar1 2.1 | 0 | 0% | 6 |
| de.simpleworks.robocode.bots.swiBot 1.0 | 0 | 0% | 3 |

Posture (Hadur's M records, 266 rounds): 157218 melee ticks, 55163 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 56 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 56 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 46825 sent, 40557 reached their opponent, 12122 virtual hits (29.9% of those reached).

## Melee bench: F04

hadur117.Hadur 3.27.1wk against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 527 over 8 battles (65.9 per battle, most in one battle 80). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.6 | 88.8 | 95 / 280 | 2.01 | 19.5% | 53182 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.1 | 21.5% | 171 |
| hadur117.Hadur 3.27.1wk | 1.9 | 19.5% | 95 |
| apc.LeeroyJenkins2 1.0 | 3.0 | 13.2% | 5 |
| TNT.TNT 0.99.1 | 4.0 | 10.9% | 7 |
| josago.Jorgito 0.16 | 5.4 | 8.7% | 1 |
| css.Delitioner 0.11 | 5.8 | 7.6% | 1 |
| tj.zombie1n 1.0.1 | 7.0 | 6.3% | 0 |
| rampancy.Durandal 2.1d | 8.0 | 5.2% | 0 |
| spin.Bugstard 0.012b | 9.0 | 4.0% | 0 |
| sp.Nanos.Ember 1.1 | 9.9 | 3.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 71.1 | 90.8 | 13 / 35 | 6694 |
| 2 | 2 | 71.4 | 91.4 | 15 / 35 | 6595 |
| 3 | 2 | 68.8 | 84.1 | 9 / 35 | 6176 |
| 4 | 2 | 70.8 | 88.9 | 14 / 35 | 6750 |
| 5 | 2 | 71.3 | 90.2 | 8 / 35 | 7046 |
| 6 | 2 | 69.8 | 86.0 | 9 / 35 | 6483 |
| 7 | 1 | 71.7 | 89.5 | 18 / 35 | 6931 |
| 8 | 2 | 70.1 | 89.2 | 9 / 35 | 6507 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 180 | 36% |
| TNT.TNT 0.99.1 | 16 | 75% |
| apc.LeeroyJenkins2 1.0 | 16 | 88% |
| css.Delitioner 0.11 | 2 | 100% |
| josago.Jorgito 0.16 | 1 | 100% |
| rampancy.Durandal 2.1d | 1 | 100% |
| spin.Bugstard 0.012b | 1 | 100% |

Hadur died in 185 of 280 rounds, at a mean tick of 2097. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 137 | 74% | 202 |
| apc.LeeroyJenkins2 1.0 | 26 | 14% | 41 |
| TNT.TNT 0.99.1 | 12 | 6% | 24 |
| josago.Jorgito 0.16 | 6 | 3% | 7 |
| css.Delitioner 0.11 | 3 | 2% | 5 |
| tj.zombie1n 1.0.1 | 1 | 1% | 1 |

Posture (Hadur's M records, 266 rounds): 241436 melee ticks, 369559 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 112 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 112 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 71779 sent, 65684 reached their opponent, 10043 virtual hits (15.3% of those reached).

## Melee bench: F05

hadur117.Hadur 3.27.1wk against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 222 over 8 battles (27.8 per battle, most in one battle 34). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.5 | 82.7 | 82 / 280 | 2.56 | 17.3% | 41378 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1wk | 1.8 | 17.3% | 82 |
| cb.fire.Firestarter 2.0f | 1.9 | 17.4% | 120 |
| justin.DemonicRage 3.4 | 2.4 | 16.3% | 57 |
| wompi.Numbat 2.1 | 4.0 | 12.5% | 11 |
| ms.Ares 0.19 | 5.3 | 9.1% | 1 |
| axeBots.HataMoto 3.09 | 5.8 | 8.9% | 9 |
| supersample.SuperBoxBot 1.0 | 7.1 | 5.7% | 0 |
| davidalves.net.DuelistMicroMelee 1.4 | 7.9 | 4.9% | 0 |
| Queens_teamrobot.UltraRazor 1.0 | 9.5 | 4.0% | 0 |
| GarmBox.Oranges 1.0 | 9.5 | 3.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 66.3 | 81.6 | 5 / 35 | 4931 |
| 2 | 1 | 68.1 | 83.8 | 12 / 35 | 5279 |
| 3 | 3 | 66.6 | 79.0 | 10 / 35 | 4893 |
| 4 | 1 | 69.8 | 87.0 | 16 / 35 | 5855 |
| 5 | 1 | 68.7 | 86.3 | 14 / 35 | 5353 |
| 6 | 1 | 67.5 | 83.5 | 11 / 35 | 5155 |
| 7 | 3 | 66.1 | 81.6 | 8 / 35 | 4570 |
| 8 | 2 | 66.5 | 78.4 | 6 / 35 | 5342 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| justin.DemonicRage 3.4 | 66 | 59% |
| cb.fire.Firestarter 2.0f | 63 | 32% |
| wompi.Numbat 2.1 | 23 | 87% |
| axeBots.HataMoto 3.09 | 5 | 40% |
| ms.Ares 0.19 | 1 | 100% |

Hadur died in 198 of 280 rounds, at a mean tick of 1088. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| cb.fire.Firestarter 2.0f | 70 | 35% | 92 |
| justin.DemonicRage 3.4 | 68 | 34% | 103 |
| wompi.Numbat 2.1 | 37 | 19% | 54 |
| axeBots.HataMoto 3.09 | 14 | 7% | 18 |
| ms.Ares 0.19 | 7 | 4% | 11 |
| supersample.SuperBoxBot 1.0 | 1 | 1% | 1 |
| Queens_teamrobot.UltraRazor 1.0 | 1 | 1% | 1 |

Posture (Hadur's M records, 267 rounds): 203504 melee ticks, 115115 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 56 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 56 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 59017 sent, 52597 reached their opponent, 8952 virtual hits (17.0% of those reached).

## Melee bench: F06

hadur117.Hadur 3.27.1wk against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 248 over 8 battles (31.0 per battle, most in one battle 36). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.4 | 95.6 | 236 / 280 | 1.39 | 22.5% | 55011 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1wk | 1.0 | 22.5% | 236 |
| jekl.StoneGhost 0.7 | 2.4 | 13.7% | 8 |
| origin.SleepSiphon 1.7b | 2.6 | 13.4% | 27 |
| pe.minimelee.SandboxMiniMelee 1.1 | 4.0 | 11.1% | 4 |
| mld.Wisdom 1.0 | 5.1 | 9.7% | 1 |
| gg.Wolverine 2.0 | 5.9 | 8.6% | 2 |
| ers.nano.hawk.HawkLA 3.0m | 7.5 | 6.7% | 2 |
| DBall.NUKE 0.1 | 8.0 | 6.3% | 0 |
| spinnercat.Omen 1.0 | 8.5 | 5.7% | 0 |
| sample.Fire 1.0 | 10.0 | 2.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.5 | 96.2 | 32 / 35 | 6648 |
| 2 | 1 | 73.1 | 94.6 | 29 / 35 | 6798 |
| 3 | 1 | 73.7 | 96.8 | 32 / 35 | 6850 |
| 4 | 1 | 74.0 | 97.8 | 31 / 35 | 7127 |
| 5 | 1 | 73.9 | 97.5 | 32 / 35 | 7045 |
| 6 | 1 | 73.0 | 94.3 | 26 / 35 | 6875 |
| 7 | 1 | 72.1 | 94.0 | 25 / 35 | 6686 |
| 8 | 1 | 73.6 | 94.0 | 29 / 35 | 6982 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| origin.SleepSiphon 1.7b | 99 | 95% |
| jekl.StoneGhost 0.7 | 96 | 97% |
| pe.minimelee.SandboxMiniMelee 1.1 | 20 | 90% |
| ers.nano.hawk.HawkLA 3.0m | 11 | 100% |
| gg.Wolverine 2.0 | 11 | 82% |
| mld.Wisdom 1.0 | 8 | 100% |
| DBall.NUKE 0.1 | 2 | 100% |
| spinnercat.Omen 1.0 | 1 | 100% |

Hadur died in 44 of 280 rounds, at a mean tick of 818. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| origin.SleepSiphon 1.7b | 18 | 41% | 87 |
| jekl.StoneGhost 0.7 | 9 | 20% | 77 |
| ers.nano.hawk.HawkLA 3.0m | 5 | 11% | 24 |
| pe.minimelee.SandboxMiniMelee 1.1 | 4 | 9% | 36 |
| mld.Wisdom 1.0 | 4 | 9% | 32 |
| gg.Wolverine 2.0 | 4 | 9% | 12 |
| DBall.NUKE 0.1 | 0 | 0% | 5 |
| spinnercat.Omen 1.0 | 0 | 0% | 4 |

Posture (Hadur's M records, 264 rounds): 180342 melee ticks, 65526 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 32 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 32 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 54807 sent, 48674 reached their opponent, 11593 virtual hits (23.8% of those reached).

## Melee bench: F07

hadur117.Hadur 3.27.1wk against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 233 over 8 battles (29.1 per battle, most in one battle 40). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.6 | 95.8 | 209 / 280 | 1.38 | 22.8% | 62138 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1wk | 1.0 | 22.8% | 209 |
| rsalesc.melee.Monk 0.3.6c | 2.1 | 16.3% | 27 |
| rtk.Tachikoma 1.0 | 2.9 | 15.5% | 26 |
| oog.melee.CapuletDroid 1.1 | 4.4 | 10.9% | 5 |
| franzor.Lizt 1.3.1 | 4.6 | 10.7% | 13 |
| exauge.GateKeeper 1.1.121g | 6.3 | 8.2% | 0 |
| lrem.micro.MoggFanatic 0.2 | 6.8 | 7.3% | 0 |
| skm.PateranBotlock2 1.0 | 8.0 | 4.4% | 0 |
| sample.Target 1.0 | 9.0 | 2.2% | 0 |
| drd.Dreadknoght 0.9 | 10.0 | 1.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.6 | 95.9 | 25 / 35 | 7842 |
| 2 | 1 | 73.9 | 94.6 | 22 / 35 | 7566 |
| 3 | 1 | 75.0 | 96.2 | 28 / 35 | 7957 |
| 4 | 1 | 74.6 | 94.9 | 24 / 35 | 7908 |
| 5 | 1 | 75.1 | 96.5 | 29 / 35 | 8020 |
| 6 | 1 | 75.1 | 97.1 | 28 / 35 | 8129 |
| 7 | 1 | 73.7 | 93.0 | 23 / 35 | 7391 |
| 8 | 1 | 74.8 | 98.4 | 30 / 35 | 7325 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rtk.Tachikoma 1.0 | 115 | 84% |
| rsalesc.melee.Monk 0.3.6c | 84 | 79% |
| oog.melee.CapuletDroid 1.1 | 28 | 93% |
| franzor.Lizt 1.3.1 | 26 | 65% |
| exauge.GateKeeper 1.1.121g | 2 | 100% |
| lrem.micro.MoggFanatic 0.2 | 1 | 100% |

Hadur died in 71 of 280 rounds, at a mean tick of 1433. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rtk.Tachikoma 1.0 | 27 | 38% | 118 |
| rsalesc.melee.Monk 0.3.6c | 26 | 37% | 111 |
| oog.melee.CapuletDroid 1.1 | 9 | 13% | 41 |
| franzor.Lizt 1.3.1 | 9 | 13% | 4 |
| exauge.GateKeeper 1.1.121g | 0 | 0% | 4 |
| skm.PateranBotlock2 1.0 | 0 | 0% | 1 |
| drd.Dreadknoght 0.9 | 0 | 0% | 1 |

Posture (Hadur's M records, 264 rounds): 231359 melee ticks, 177750 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 32 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 32 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 66867 sent, 60824 reached their opponent, 12554 virtual hits (20.6% of those reached).

## Melee bench: F08

hadur117.Hadur 3.27.1wk against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 308 over 8 battles (38.5 per battle, most in one battle 45). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.7 | 94.2 | 214 / 280 | 1.53 | 21.5% | 49489 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1wk | 1.0 | 21.5% | 214 |
| shrub.Vapour v159 | 2.4 | 13.0% | 29 |
| tm.Yuugao 1.0 | 2.6 | 12.2% | 13 |
| Krabb.sliNk.Garm 0.9u | 4.4 | 10.6% | 14 |
| com.spp.robocode.MostlyHarmless 010 | 4.9 | 9.7% | 4 |
| m3thos.Eva00 1.1 | 6.0 | 8.7% | 1 |
| jwst.DAD.DarkAndDarker 1.1 | 6.8 | 7.9% | 4 |
| qualidafial.MajorDick 1.0.1 | 8.1 | 6.3% | 1 |
| SHAM.WOW 1.4 | 9.4 | 5.2% | 0 |
| zyx.nano.BacillusComma 1.0 | 9.5 | 5.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.9 | 93.7 | 28 / 35 | 6426 |
| 2 | 1 | 71.5 | 93.0 | 25 / 35 | 6083 |
| 3 | 1 | 72.7 | 97.5 | 28 / 35 | 6597 |
| 4 | 1 | 71.5 | 93.0 | 27 / 35 | 6023 |
| 5 | 1 | 72.3 | 96.5 | 27 / 35 | 6307 |
| 6 | 1 | 71.5 | 93.7 | 26 / 35 | 6038 |
| 7 | 1 | 71.5 | 92.4 | 28 / 35 | 6164 |
| 8 | 1 | 71.0 | 93.7 | 25 / 35 | 5851 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| shrub.Vapour v159 | 86 | 80% |
| tm.Yuugao 1.0 | 57 | 89% |
| Krabb.sliNk.Garm 0.9u | 43 | 84% |
| com.spp.robocode.MostlyHarmless 010 | 33 | 94% |
| jwst.DAD.DarkAndDarker 1.1 | 16 | 88% |
| m3thos.Eva00 1.1 | 11 | 91% |
| qualidafial.MajorDick 1.0.1 | 2 | 100% |
| zyx.nano.BacillusComma 1.0 | 1 | 100% |

Hadur died in 66 of 280 rounds, at a mean tick of 856. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| shrub.Vapour v159 | 23 | 35% | 74 |
| Krabb.sliNk.Garm 0.9u | 15 | 23% | 41 |
| tm.Yuugao 1.0 | 13 | 20% | 85 |
| jwst.DAD.DarkAndDarker 1.1 | 6 | 9% | 21 |
| com.spp.robocode.MostlyHarmless 010 | 4 | 6% | 30 |
| m3thos.Eva00 1.1 | 3 | 5% | 19 |
| zyx.nano.BacillusComma 1.0 | 2 | 3% | 4 |
| SHAM.WOW 1.4 | 0 | 0% | 4 |
| qualidafial.MajorDick 1.0.1 | 0 | 0% | 2 |

Posture (Hadur's M records, 264 rounds): 183395 melee ticks, 61185 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 56 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 56 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 3.

Targeting waves (264 rounds): 58489 sent, 52265 reached their opponent, 10040 virtual hits (19.2% of those reached).

## Melee bench: F09

hadur117.Hadur 3.27.1wk against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 258 over 8 battles (32.3 per battle, most in one battle 43). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.8 | 80.8 | 122 / 280 | 2.73 | 17.3% | 36950 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1wk | 1.3 | 17.3% | 122 |
| positive.Portia 1.26e | 1.9 | 16.4% | 92 |
| kc.micro.Figment 1.0 | 2.9 | 13.8% | 32 |
| yagami.Tidus 0.11 | 4.8 | 10.5% | 5 |
| pedersen.Grishnakh 1.0 | 5.0 | 10.1% | 16 |
| mc2.enemy.Original 0.9 | 5.3 | 9.6% | 10 |
| dft.Calliope 5.6 | 7.0 | 7.4% | 3 |
| step.nanoPri 1.0 | 8.0 | 6.5% | 0 |
| rdm.Dueler 0.4x | 9.4 | 4.4% | 0 |
| robar.nano.Assertive_Melee 0.2 | 9.6 | 4.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 67.4 | 83.2 | 16 / 35 | 4591 |
| 2 | 1 | 67.5 | 81.3 | 15 / 35 | 4952 |
| 3 | 1 | 68.6 | 85.4 | 22 / 35 | 4849 |
| 4 | 1 | 65.8 | 78.4 | 15 / 35 | 4579 |
| 5 | 1 | 66.7 | 80.0 | 15 / 35 | 4573 |
| 6 | 2 | 65.2 | 77.8 | 10 / 35 | 4338 |
| 7 | 1 | 66.9 | 81.9 | 15 / 35 | 4526 |
| 8 | 2 | 66.3 | 78.7 | 14 / 35 | 4542 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| positive.Portia 1.26e | 72 | 61% |
| kc.micro.Figment 1.0 | 37 | 86% |
| mc2.enemy.Original 0.9 | 23 | 96% |
| pedersen.Grishnakh 1.0 | 15 | 73% |
| yagami.Tidus 0.11 | 13 | 85% |
| rdm.Dueler 0.4x | 1 | 100% |
| dft.Calliope 5.6 | 1 | 100% |

Hadur died in 158 of 280 rounds, at a mean tick of 788. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| positive.Portia 1.26e | 58 | 37% | 98 |
| mc2.enemy.Original 0.9 | 28 | 18% | 54 |
| kc.micro.Figment 1.0 | 25 | 16% | 61 |
| yagami.Tidus 0.11 | 21 | 13% | 29 |
| pedersen.Grishnakh 1.0 | 10 | 6% | 15 |
| step.nanoPri 1.0 | 10 | 6% | 11 |
| dft.Calliope 5.6 | 4 | 3% | 6 |
| rdm.Dueler 0.4x | 1 | 1% | 4 |
| robar.nano.Assertive_Melee 0.2 | 1 | 1% | 2 |

Posture (Hadur's M records, 265 rounds): 189520 melee ticks, 68395 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 48 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 48 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 59848 sent, 54014 reached their opponent, 8457 virtual hits (15.7% of those reached).

## Melee bench: F10

hadur117.Hadur 3.27.1wk against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 330 over 8 battles (41.3 per battle, most in one battle 51). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.9 | 96.3 | 238 / 280 | 1.33 | 22.1% | 54662 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1wk | 1.0 | 22.1% | 238 |
| DTF.Kludgy 1.2b | 2.4 | 13.8% | 15 |
| ne.Chimera 1.2 | 2.9 | 13.0% | 12 |
| ejb.Polaris 1.0.1 | 3.8 | 12.3% | 8 |
| vStar.RAFzilla 2.15 | 5.4 | 9.7% | 3 |
| tvv.micro.Antares 1.1.1 | 5.6 | 9.5% | 3 |
| kurios.DOSexe .9b | 7.6 | 5.9% | 0 |
| Grystrion.RandomTrackerNOREV 1.0 | 8.4 | 4.8% | 0 |
| sam.Samspin 1.0 | 8.5 | 4.8% | 0 |
| donjezza.Muncho 1.0 | 9.5 | 4.1% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.7 | 98.4 | 32 / 35 | 7146 |
| 2 | 1 | 73.0 | 96.5 | 29 / 35 | 7114 |
| 3 | 1 | 72.8 | 96.5 | 29 / 35 | 6745 |
| 4 | 1 | 71.9 | 94.9 | 27 / 35 | 6363 |
| 5 | 1 | 73.9 | 98.4 | 33 / 35 | 7238 |
| 6 | 1 | 71.5 | 93.3 | 27 / 35 | 6146 |
| 7 | 1 | 72.9 | 97.1 | 30 / 35 | 6782 |
| 8 | 1 | 73.2 | 95.6 | 31 / 35 | 7128 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| DTF.Kludgy 1.2b | 90 | 88% |
| ne.Chimera 1.2 | 63 | 92% |
| ejb.Polaris 1.0.1 | 59 | 98% |
| tvv.micro.Antares 1.1.1 | 20 | 95% |
| vStar.RAFzilla 2.15 | 18 | 94% |
| kurios.DOSexe .9b | 3 | 100% |
| donjezza.Muncho 1.0 | 3 | 100% |
| Grystrion.RandomTrackerNOREV 1.0 | 1 | 100% |

Hadur died in 42 of 280 rounds, at a mean tick of 865. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| DTF.Kludgy 1.2b | 19 | 45% | 89 |
| ne.Chimera 1.2 | 12 | 29% | 64 |
| vStar.RAFzilla 2.15 | 4 | 10% | 22 |
| ejb.Polaris 1.0.1 | 3 | 7% | 66 |
| tvv.micro.Antares 1.1.1 | 3 | 7% | 15 |
| sam.Samspin 1.0 | 1 | 2% | 2 |
| kurios.DOSexe .9b | 0 | 0% | 13 |
| donjezza.Muncho 1.0 | 0 | 0% | 4 |
| Grystrion.RandomTrackerNOREV 1.0 | 0 | 0% | 2 |

Posture (Hadur's M records, 265 rounds): 181776 melee ticks, 69190 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 60 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 60 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 57566 sent, 51434 reached their opponent, 10094 virtual hits (19.6% of those reached).

## Melee bench: F11

hadur117.Hadur 3.27.1wk against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 267 over 8 battles (33.4 per battle, most in one battle 41). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.7 | 87.5 | 165 / 280 | 2.12 | 19.0% | 39741 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1wk | 1.0 | 19.0% | 165 |
| rz.Aleph 0.34 | 2.0 | 15.7% | 65 |
| cx.mini.Nimrod 0.55 | 3.1 | 12.3% | 18 |
| djc.DynaBot 0.1.1 | 4.1 | 10.6% | 11 |
| br2.MobyDickBot 1.6 | 5.5 | 8.8% | 6 |
| rdt199.Warlord 0.73 | 5.9 | 8.7% | 11 |
| uji.YellohFellah 1.0 | 6.6 | 7.5% | 4 |
| KiraNL.Chupacabra 0.4 | 7.8 | 7.0% | 1 |
| stelo.MirrorNano 1.3 | 9.4 | 5.1% | 0 |
| jeremyreeder.Vincent 2011.12.09 | 9.6 | 5.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 67.1 | 83.5 | 16 / 35 | 4824 |
| 2 | 1 | 68.4 | 87.9 | 18 / 35 | 4785 |
| 3 | 1 | 67.8 | 84.8 | 21 / 35 | 4654 |
| 4 | 1 | 70.4 | 91.1 | 25 / 35 | 5288 |
| 5 | 1 | 69.7 | 89.8 | 24 / 35 | 4964 |
| 6 | 1 | 70.3 | 91.1 | 25 / 35 | 5395 |
| 7 | 1 | 68.3 | 85.7 | 16 / 35 | 5120 |
| 8 | 1 | 68.0 | 86.3 | 20 / 35 | 4711 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rz.Aleph 0.34 | 99 | 75% |
| cx.mini.Nimrod 0.55 | 30 | 90% |
| djc.DynaBot 0.1.1 | 29 | 93% |
| br2.MobyDickBot 1.6 | 14 | 100% |
| uji.YellohFellah 1.0 | 12 | 100% |
| rdt199.Warlord 0.73 | 12 | 67% |
| KiraNL.Chupacabra 0.4 | 1 | 100% |
| jeremyreeder.Vincent 2011.12.09 | 1 | 100% |
| stelo.MirrorNano 1.3 | 1 | 100% |

Hadur died in 115 of 280 rounds, at a mean tick of 819. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rz.Aleph 0.34 | 49 | 43% | 121 |
| cx.mini.Nimrod 0.55 | 21 | 18% | 46 |
| rdt199.Warlord 0.73 | 14 | 12% | 35 |
| djc.DynaBot 0.1.1 | 11 | 10% | 32 |
| KiraNL.Chupacabra 0.4 | 10 | 9% | 13 |
| br2.MobyDickBot 1.6 | 4 | 3% | 15 |
| jeremyreeder.Vincent 2011.12.09 | 3 | 3% | 6 |
| uji.YellohFellah 1.0 | 2 | 2% | 9 |
| stelo.MirrorNano 1.3 | 1 | 1% | 3 |

Posture (Hadur's M records, 265 rounds): 199354 melee ticks, 64594 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 79 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 79 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 61128 sent, 54941 reached their opponent, 8041 virtual hits (14.6% of those reached).

## Melee bench: F12

hadur117.Hadur 3.27.1wk against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 222 over 8 battles (27.8 per battle, most in one battle 40). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.3 | 88.3 | 181 / 280 | 2.06 | 19.4% | 39717 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1wk | 1.0 | 19.4% | 181 |
| bts.wiki.RipCurl 0.9b | 2.3 | 13.9% | 42 |
| nat.PallasHawk 1.0 | 2.8 | 13.3% | 36 |
| darkcanuck.Leon 1.01 | 4.1 | 11.6% | 11 |
| brainfade.melee.Genghis 0.36 | 4.9 | 10.2% | 6 |
| jrm.Test0 1.0 | 6.0 | 8.1% | 0 |
| jp.Perpy 16.0 | 7.3 | 6.8% | 1 |
| cs.sheldor.Talon 1.1 | 7.9 | 6.7% | 1 |
| stuff.Vlad 0.1 | 9.0 | 5.5% | 0 |
| jaybot.bots.Oddball 4.0 | 9.9 | 4.5% | 2 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.2 | 84.1 | 20 / 35 | 4963 |
| 2 | 1 | 68.7 | 86.3 | 22 / 35 | 4809 |
| 3 | 1 | 69.8 | 90.5 | 22 / 35 | 4865 |
| 4 | 1 | 69.0 | 87.3 | 22 / 35 | 4874 |
| 5 | 1 | 71.9 | 95.2 | 29 / 35 | 5465 |
| 6 | 1 | 68.4 | 86.3 | 20 / 35 | 4820 |
| 7 | 1 | 68.8 | 87.9 | 24 / 35 | 4763 |
| 8 | 1 | 69.6 | 88.3 | 22 / 35 | 5158 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| bts.wiki.RipCurl 0.9b | 76 | 84% |
| nat.PallasHawk 1.0 | 72 | 81% |
| darkcanuck.Leon 1.01 | 41 | 95% |
| brainfade.melee.Genghis 0.36 | 14 | 71% |
| jrm.Test0 1.0 | 4 | 100% |
| cs.sheldor.Talon 1.1 | 3 | 100% |
| stuff.Vlad 0.1 | 2 | 100% |

Hadur died in 100 of 280 rounds, at a mean tick of 658. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| bts.wiki.RipCurl 0.9b | 31 | 31% | 69 |
| nat.PallasHawk 1.0 | 28 | 28% | 87 |
| brainfade.melee.Genghis 0.36 | 11 | 11% | 21 |
| darkcanuck.Leon 1.01 | 10 | 10% | 61 |
| jrm.Test0 1.0 | 8 | 8% | 15 |
| cs.sheldor.Talon 1.1 | 7 | 7% | 12 |
| jp.Perpy 16.0 | 2 | 2% | 7 |
| jaybot.bots.Oddball 4.0 | 2 | 2% | 4 |
| stuff.Vlad 0.1 | 1 | 1% | 3 |

Posture (Hadur's M records, 265 rounds): 167685 melee ticks, 44906 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 51 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 51 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 54435 sent, 48117 reached their opponent, 8476 virtual hits (17.6% of those reached).

## Melee bench: F13

hadur117.Hadur 3.27.1wk against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 255 over 8 battles (31.9 per battle, most in one battle 40). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.6 | 84.3 | 112 / 280 | 2.41 | 17.5% | 40983 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1wk | 1.4 | 17.5% | 112 |
| ags.Glacier 0.2.11 | 1.8 | 16.5% | 59 |
| mn.Combat 3.25.0 | 2.9 | 15.7% | 81 |
| shinh.Entangled 0.3 | 4.1 | 12.1% | 19 |
| gh.micro.Gruweltje 0.7 | 4.9 | 11.3% | 9 |
| apc.Colossus2 0.17 | 6.1 | 7.7% | 0 |
| stelo.Wang 1.0 | 7.0 | 6.5% | 0 |
| ayk.WallHugger 1.0 | 8.4 | 4.8% | 0 |
| maribo.FollowFire 1 | 8.5 | 4.7% | 0 |
| sample.Tracker 1.0 | 10.0 | 3.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 66.4 | 82.9 | 10 / 35 | 4758 |
| 2 | 1 | 66.7 | 81.6 | 13 / 35 | 5134 |
| 3 | 3 | 65.8 | 79.7 | 12 / 35 | 4568 |
| 4 | 1 | 69.1 | 85.4 | 18 / 35 | 5569 |
| 5 | 1 | 67.8 | 85.7 | 14 / 35 | 5124 |
| 6 | 1 | 68.3 | 85.7 | 13 / 35 | 5590 |
| 7 | 1 | 68.9 | 86.7 | 18 / 35 | 5276 |
| 8 | 1 | 67.6 | 86.7 | 14 / 35 | 4964 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| ags.Glacier 0.2.11 | 70 | 54% |
| mn.Combat 3.25.0 | 63 | 65% |
| shinh.Entangled 0.3 | 27 | 81% |
| gh.micro.Gruweltje 0.7 | 8 | 88% |
| stelo.Wang 1.0 | 2 | 100% |
| apc.Colossus2 0.17 | 2 | 100% |

Hadur died in 168 of 280 rounds, at a mean tick of 836. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| ags.Glacier 0.2.11 | 68 | 40% | 99 |
| mn.Combat 3.25.0 | 50 | 30% | 90 |
| shinh.Entangled 0.3 | 30 | 18% | 53 |
| gh.micro.Gruweltje 0.7 | 11 | 7% | 23 |
| stelo.Wang 1.0 | 5 | 3% | 8 |
| maribo.FollowFire 1 | 2 | 1% | 3 |
| apc.Colossus2 0.17 | 1 | 1% | 3 |
| ayk.WallHugger 1.0 | 1 | 1% | 1 |

Posture (Hadur's M records, 267 rounds): 195194 melee ticks, 68969 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 72 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 72 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 53842 sent, 47252 reached their opponent, 7706 virtual hits (16.3% of those reached).

## Melee bench: F14

hadur117.Hadur 3.27.1wk against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 246 over 8 battles (30.8 per battle, most in one battle 36). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.7 | 97.2 | 265 / 280 | 1.23 | 26.0% | 59770 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1wk | 1.0 | 26.0% | 265 |
| simonton.micro.Sprout 1.1.3 | 2.0 | 16.1% | 7 |
| sanyi.mikrobi.Roberto 1.0 | 3.8 | 11.2% | 1 |
| Lo_Ian.Gandalf_V4 4.0 | 4.5 | 10.1% | 2 |
| sheldor.micro.PointInLineRRAL 1.0 | 5.1 | 9.6% | 4 |
| dmh.robocode.robot.RedDwarf 0.4 | 5.8 | 9.3% | 1 |
| co.edu.usb.rc.LidisTron 1.0 | 5.9 | 9.3% | 0 |
| pa.Improved 1.0 | 8.0 | 6.6% | 0 |
| sample.TrackFire 1.0 | 9.0 | 1.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.1 | 93.2 | 31 / 35 | 7359 |
| 2 | 1 | 75.2 | 99.6 | 34 / 35 | 7543 |
| 3 | 1 | 75.4 | 100.0 | 35 / 35 | 7528 |
| 4 | 1 | 75.7 | 100.0 | 35 / 35 | 7960 |
| 5 | 1 | 75.1 | 100.0 | 35 / 35 | 7471 |
| 6 | 1 | 75.0 | 96.1 | 32 / 35 | 7946 |
| 7 | 1 | 73.5 | 95.0 | 31 / 35 | 6843 |
| 8 | 1 | 73.4 | 93.6 | 32 / 35 | 7120 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| simonton.micro.Sprout 1.1.3 | 159 | 99% |
| sanyi.mikrobi.Roberto 1.0 | 59 | 98% |
| sheldor.micro.PointInLineRRAL 1.0 | 31 | 97% |
| co.edu.usb.rc.LidisTron 1.0 | 11 | 100% |
| pa.Improved 1.0 | 3 | 100% |
| dmh.robocode.robot.RedDwarf 0.4 | 3 | 100% |
| Lo_Ian.Gandalf_V4 4.0 | 3 | 100% |

Hadur died in 15 of 280 rounds, at a mean tick of 684. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| simonton.micro.Sprout 1.1.3 | 3 | 20% | 139 |
| co.edu.usb.rc.LidisTron 1.0 | 3 | 20% | 10 |
| sanyi.mikrobi.Roberto 1.0 | 2 | 13% | 63 |
| sheldor.micro.PointInLineRRAL 1.0 | 2 | 13% | 33 |
| dmh.robocode.robot.RedDwarf 0.4 | 2 | 13% | 14 |
| Lo_Ian.Gandalf_V4 4.0 | 2 | 13% | 9 |
| sample.TrackFire 1.0 | 1 | 7% | 1 |
| pa.Improved 1.0 | 0 | 0% | 5 |

Posture (Hadur's M records, 264 rounds): 155844 melee ticks, 69807 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 49 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 49 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 44035 sent, 38681 reached their opponent, 11091 virtual hits (28.7% of those reached).

## Melee bench: F15

hadur117.Hadur 3.27.1wk against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 254 over 8 battles (31.8 per battle, most in one battle 39). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.3 | 92.5 | 207 / 280 | 1.68 | 21.6% | 53211 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1wk | 1.0 | 21.6% | 207 |
| kawigi.micro.Shiz 1.1 | 2.6 | 13.7% | 15 |
| emp.Yngwie 1.11 | 3.1 | 13.0% | 38 |
| mld.DustBunny 3.8 | 3.3 | 12.7% | 9 |
| kawigi.robot.Girl 1.2 | 5.4 | 9.3% | 10 |
| cb.nano.Insomnia 1.0 | 5.6 | 8.9% | 1 |
| lambdaxy.TBot 0.1 | 7.3 | 6.7% | 0 |
| Grystrion.TrackerWO 1.0 | 7.8 | 6.4% | 0 |
| com.cgarias.rc.AdvancedTrackerII 1.0 | 9.4 | 3.9% | 0 |
| divineomega.TrialBot 0.003 | 9.6 | 3.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.9 | 89.5 | 24 / 35 | 6840 |
| 2 | 1 | 73.8 | 96.8 | 30 / 35 | 7200 |
| 3 | 1 | 72.5 | 93.0 | 27 / 35 | 6716 |
| 4 | 1 | 72.2 | 93.7 | 29 / 35 | 6267 |
| 5 | 1 | 71.3 | 89.2 | 23 / 35 | 6460 |
| 6 | 1 | 72.2 | 94.3 | 25 / 35 | 6540 |
| 7 | 1 | 72.1 | 91.4 | 25 / 35 | 6497 |
| 8 | 1 | 72.4 | 91.7 | 24 / 35 | 6691 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| emp.Yngwie 1.11 | 97 | 84% |
| kawigi.micro.Shiz 1.1 | 57 | 96% |
| mld.DustBunny 3.8 | 49 | 92% |
| kawigi.robot.Girl 1.2 | 26 | 81% |
| cb.nano.Insomnia 1.0 | 3 | 100% |
| Grystrion.TrackerWO 1.0 | 1 | 100% |
| divineomega.TrialBot 0.003 | 1 | 100% |

Hadur died in 73 of 280 rounds, at a mean tick of 896. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| emp.Yngwie 1.11 | 33 | 45% | 114 |
| mld.DustBunny 3.8 | 12 | 16% | 54 |
| kawigi.robot.Girl 1.2 | 12 | 16% | 30 |
| kawigi.micro.Shiz 1.1 | 7 | 10% | 52 |
| cb.nano.Insomnia 1.0 | 4 | 5% | 9 |
| Grystrion.TrackerWO 1.0 | 4 | 5% | 8 |
| lambdaxy.TBot 0.1 | 1 | 1% | 7 |
| divineomega.TrialBot 0.003 | 0 | 0% | 5 |

Posture (Hadur's M records, 265 rounds): 206940 melee ticks, 76109 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 81 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 81 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 64671 sent, 58582 reached their opponent, 10695 virtual hits (18.3% of those reached).

## Melee bench: F16

hadur117.Hadur 3.27.1wk against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 252 over 8 battles (31.5 per battle, most in one battle 40). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.8 | 95.8 | 235 / 280 | 1.38 | 22.9% | 58044 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1wk | 1.0 | 22.9% | 235 |
| gh.Griezel 0.5.2 | 2.0 | 15.2% | 25 |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 3.0 | 14.0% | 3 |
| techdude.forest.FlamingForest 1.1 | 4.5 | 9.4% | 13 |
| bvh.fnr.Fenrir 0.36l | 4.5 | 9.4% | 2 |
| tvv.nano.Polaris 1.2 | 6.3 | 8.0% | 1 |
| stelo.IntrinsicVolatility 1.4 | 6.8 | 7.6% | 0 |
| asd.Cthulhu 1.3 | 8.8 | 4.7% | 0 |
| repositorio.NanoStep 1.0 | 9.0 | 4.4% | 0 |
| divineomega.DivineBot 1.9.4.5 | 9.3 | 4.4% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.3 | 96.2 | 31 / 35 | 7499 |
| 2 | 1 | 73.9 | 96.8 | 30 / 35 | 7125 |
| 3 | 1 | 73.7 | 94.3 | 31 / 35 | 7254 |
| 4 | 1 | 73.8 | 94.9 | 28 / 35 | 7634 |
| 5 | 1 | 74.5 | 97.1 | 30 / 35 | 7740 |
| 6 | 1 | 73.4 | 94.6 | 28 / 35 | 7175 |
| 7 | 1 | 73.6 | 96.5 | 28 / 35 | 7079 |
| 8 | 1 | 73.1 | 95.6 | 29 / 35 | 6538 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| gh.Griezel 0.5.2 | 129 | 88% |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 48 | 100% |
| techdude.forest.FlamingForest 1.1 | 47 | 91% |
| bvh.fnr.Fenrir 0.36l | 12 | 100% |
| stelo.IntrinsicVolatility 1.4 | 11 | 100% |
| divineomega.DivineBot 1.9.4.5 | 5 | 100% |
| tvv.nano.Polaris 1.2 | 1 | 100% |
| asd.Cthulhu 1.3 | 1 | 100% |

Hadur died in 45 of 280 rounds, at a mean tick of 1071. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| gh.Griezel 0.5.2 | 20 | 44% | 135 |
| techdude.forest.FlamingForest 1.1 | 9 | 20% | 54 |
| bvh.fnr.Fenrir 0.36l | 6 | 13% | 21 |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 5 | 11% | 38 |
| stelo.IntrinsicVolatility 1.4 | 2 | 4% | 19 |
| asd.Cthulhu 1.3 | 2 | 4% | 3 |
| divineomega.DivineBot 1.9.4.5 | 1 | 2% | 5 |
| tvv.nano.Polaris 1.2 | 0 | 0% | 4 |
| repositorio.NanoStep 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 266 rounds): 219961 melee ticks, 106545 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 40 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 40 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 68344 sent, 62379 reached their opponent, 11304 virtual hits (18.1% of those reached).

## Melee bench: F17

hadur117.Hadur 3.27.1wk against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 284 over 8 battles (35.5 per battle, most in one battle 50). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.5 | 94.6 | 225 / 280 | 1.48 | 22.7% | 59238 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1wk | 1.0 | 22.7% | 225 |
| et.Predator 1.8 | 2.4 | 13.2% | 16 |
| oog.melee.Mercutio 1.0 | 3.3 | 12.2% | 15 |
| cx.BlestPain 1.41 | 3.4 | 12.1% | 20 |
| ahf.NanoAndrew .4 | 5.0 | 9.4% | 1 |
| maribo.melee.BMV 0.1 | 6.3 | 8.8% | 1 |
| nic.Nicator 2.4 | 6.8 | 8.2% | 2 |
| edu.otg.spr.TheTeacher 1.2 | 8.3 | 5.9% | 0 |
| tex.Longbot 0.4 | 8.8 | 5.2% | 0 |
| goblin.Bender 2.4 | 10.0 | 2.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.2 | 93.3 | 27 / 35 | 7427 |
| 2 | 1 | 73.2 | 94.0 | 28 / 35 | 7438 |
| 3 | 1 | 72.9 | 93.0 | 27 / 35 | 7105 |
| 4 | 1 | 74.3 | 97.8 | 30 / 35 | 7750 |
| 5 | 1 | 74.1 | 96.2 | 30 / 35 | 7576 |
| 6 | 1 | 73.4 | 94.9 | 29 / 35 | 7303 |
| 7 | 1 | 73.6 | 95.6 | 27 / 35 | 7355 |
| 8 | 1 | 73.1 | 92.4 | 27 / 35 | 7284 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| et.Predator 1.8 | 100 | 91% |
| oog.melee.Mercutio 1.0 | 75 | 88% |
| cx.BlestPain 1.41 | 51 | 86% |
| ahf.NanoAndrew .4 | 10 | 100% |
| maribo.melee.BMV 0.1 | 8 | 100% |
| edu.otg.spr.TheTeacher 1.2 | 4 | 100% |
| tex.Longbot 0.4 | 1 | 100% |
| nic.Nicator 2.4 | 1 | 100% |

Hadur died in 55 of 280 rounds, at a mean tick of 1000. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| et.Predator 1.8 | 17 | 31% | 86 |
| cx.BlestPain 1.41 | 17 | 31% | 73 |
| oog.melee.Mercutio 1.0 | 12 | 22% | 66 |
| maribo.melee.BMV 0.1 | 4 | 7% | 17 |
| ahf.NanoAndrew .4 | 3 | 5% | 18 |
| edu.otg.spr.TheTeacher 1.2 | 1 | 2% | 11 |
| nic.Nicator 2.4 | 1 | 2% | 6 |

Posture (Hadur's M records, 266 rounds): 203272 melee ticks, 136735 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 46 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 46 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 63995 sent, 57971 reached their opponent, 12616 virtual hits (21.8% of those reached).

## Melee bench: F18

hadur117.Hadur 3.27.1wk against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 312 over 8 battles (39.0 per battle, most in one battle 49). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.9 | 96.0 | 243 / 280 | 1.32 | 24.8% | 49401 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1wk | 1.0 | 24.8% | 243 |
| uji.DBH 1.1 | 2.4 | 13.2% | 10 |
| agd.Mooserwirt2 2.7 | 2.6 | 13.4% | 16 |
| sigterm.Sigterm 1.0 | 4.4 | 10.2% | 5 |
| ratosh.Nobo 0.21 | 5.5 | 8.8% | 1 |
| kawigi.mini.Fhqwhgads 1.1 | 6.0 | 8.9% | 3 |
| spinnercat.Robovirus 2.718 | 6.1 | 8.8% | 2 |
| stelo.WangRobot 1.0 | 8.3 | 6.4% | 0 |
| WarfaJibril.Jibril_Warfa_Andromeda 1.11 | 8.8 | 5.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.6 | 97.5 | 31 / 35 | 5755 |
| 2 | 1 | 72.7 | 96.8 | 30 / 35 | 5776 |
| 3 | 1 | 72.8 | 94.3 | 30 / 35 | 6276 |
| 4 | 1 | 73.8 | 98.2 | 33 / 35 | 6315 |
| 5 | 1 | 73.3 | 96.4 | 33 / 35 | 6329 |
| 6 | 1 | 72.5 | 92.5 | 27 / 35 | 6460 |
| 7 | 1 | 72.9 | 97.1 | 30 / 35 | 6174 |
| 8 | 1 | 72.8 | 95.0 | 29 / 35 | 6316 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| uji.DBH 1.1 | 89 | 97% |
| agd.Mooserwirt2 2.7 | 64 | 89% |
| sigterm.Sigterm 1.0 | 47 | 98% |
| kawigi.mini.Fhqwhgads 1.1 | 22 | 91% |
| ratosh.Nobo 0.21 | 15 | 100% |
| stelo.WangRobot 1.0 | 9 | 100% |
| spinnercat.Robovirus 2.718 | 6 | 83% |
| WarfaJibril.Jibril_Warfa_Andromeda 1.11 | 5 | 100% |

Hadur died in 37 of 280 rounds, at a mean tick of 795. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| agd.Mooserwirt2 2.7 | 13 | 35% | 75 |
| uji.DBH 1.1 | 10 | 27% | 71 |
| sigterm.Sigterm 1.0 | 5 | 14% | 39 |
| kawigi.mini.Fhqwhgads 1.1 | 3 | 8% | 36 |
| ratosh.Nobo 0.21 | 2 | 5% | 22 |
| stelo.WangRobot 1.0 | 2 | 5% | 15 |
| spinnercat.Robovirus 2.718 | 2 | 5% | 9 |
| WarfaJibril.Jibril_Warfa_Andromeda 1.11 | 0 | 0% | 10 |

Posture (Hadur's M records, 264 rounds): 165427 melee ticks, 67386 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 33 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 33 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 49422 sent, 44077 reached their opponent, 10884 virtual hits (24.7% of those reached).

## Melee bench: F19

hadur117.Hadur 3.27.1wk against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 285 over 8 battles (35.6 per battle, most in one battle 41). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.8 | 99.5 | 273 / 280 | 1.05 | 23.8% | 58786 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1wk | 1.0 | 23.8% | 273 |
| davidalves.net.DuelistMiniMelee 1.2 | 2.0 | 14.2% | 3 |
| krillr.mini.JointStrike 2.0.0 | 3.4 | 11.8% | 1 |
| mld.Infinity 2.2 | 4.1 | 10.9% | 2 |
| erdnis.Rover 0.3 | 4.6 | 10.2% | 1 |
| patson.PatsonTestBot 1.0 | 6.3 | 8.5% | 0 |
| mbh.Mbh 0.1 | 7.1 | 7.0% | 0 |
| pac.ABC 2.1 | 7.6 | 6.6% | 0 |
| pbg.R2D2 1.0 | 8.9 | 5.8% | 0 |
| pedersen.Moron 2.0 | 10.0 | 1.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 75.0 | 100.0 | 35 / 35 | 7426 |
| 2 | 1 | 75.1 | 99.7 | 34 / 35 | 7738 |
| 3 | 1 | 74.2 | 98.4 | 33 / 35 | 6860 |
| 4 | 1 | 74.6 | 99.7 | 34 / 35 | 7076 |
| 5 | 1 | 74.8 | 98.7 | 33 / 35 | 7477 |
| 6 | 1 | 74.6 | 100.0 | 35 / 35 | 7178 |
| 7 | 1 | 74.9 | 99.4 | 34 / 35 | 7705 |
| 8 | 1 | 75.0 | 100.0 | 35 / 35 | 7326 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| davidalves.net.DuelistMiniMelee 1.2 | 160 | 99% |
| krillr.mini.JointStrike 2.0.0 | 42 | 98% |
| erdnis.Rover 0.3 | 26 | 96% |
| mld.Infinity 2.2 | 18 | 94% |
| patson.PatsonTestBot 1.0 | 17 | 100% |
| pac.ABC 2.1 | 8 | 100% |
| mbh.Mbh 0.1 | 3 | 100% |
| pbg.R2D2 1.0 | 2 | 100% |

Hadur died in 8 of 280 rounds, at a mean tick of 930. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| davidalves.net.DuelistMiniMelee 1.2 | 2 | 25% | 77 |
| krillr.mini.JointStrike 2.0.0 | 2 | 25% | 48 |
| erdnis.Rover 0.3 | 2 | 25% | 36 |
| mld.Infinity 2.2 | 1 | 13% | 38 |
| pac.ABC 2.1 | 1 | 13% | 13 |
| patson.PatsonTestBot 1.0 | 0 | 0% | 33 |
| pbg.R2D2 1.0 | 0 | 0% | 19 |
| mbh.Mbh 0.1 | 0 | 0% | 10 |

Posture (Hadur's M records, 264 rounds): 161827 melee ticks, 48319 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 48 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 48 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 52703 sent, 46821 reached their opponent, 10742 virtual hits (22.9% of those reached).

## Melee bench: F20

hadur117.Hadur 3.27.1wk against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 201 over 8 battles (25.1 per battle, most in one battle 30). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.8 | 95.2 | 227 / 280 | 1.44 | 23.1% | 60505 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1wk | 1.0 | 23.1% | 227 |
| trm.Wrekt 1.1.6.f | 2.0 | 14.9% | 23 |
| fwb.Nine 1.0.1 | 3.5 | 11.2% | 13 |
| catcat20.Rabbit 0.001 | 4.0 | 10.5% | 15 |
| nz.jdc.nano.GridFu 1.0 | 4.5 | 10.2% | 2 |
| m3thos.mini.Eva01 0.5.5 | 6.0 | 8.2% | 0 |
| ntc.ControlledChaos 1.1.4 | 7.6 | 6.2% | 0 |
| bayen.nut.Squirrel 1.615 | 7.8 | 6.2% | 0 |
| djdjdj.NanoSkunk10 1.0 | 8.8 | 5.4% | 0 |
| sample.MyFirstJuniorRobot 1.0 | 9.9 | 4.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.4 | 97.8 | 29 / 35 | 7560 |
| 2 | 1 | 74.4 | 94.3 | 29 / 35 | 7778 |
| 3 | 1 | 73.4 | 94.6 | 29 / 35 | 7216 |
| 4 | 1 | 73.6 | 95.9 | 26 / 35 | 7541 |
| 5 | 1 | 74.7 | 97.1 | 32 / 35 | 8041 |
| 6 | 1 | 72.2 | 90.2 | 24 / 35 | 7134 |
| 7 | 1 | 74.0 | 96.5 | 30 / 35 | 7694 |
| 8 | 1 | 73.6 | 94.9 | 28 / 35 | 7541 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| trm.Wrekt 1.1.6.f | 121 | 90% |
| fwb.Nine 1.0.1 | 62 | 95% |
| catcat20.Rabbit 0.001 | 47 | 89% |
| m3thos.mini.Eva01 0.5.5 | 9 | 100% |
| nz.jdc.nano.GridFu 1.0 | 7 | 100% |
| sample.MyFirstJuniorRobot 1.0 | 1 | 100% |

Hadur died in 54 of 280 rounds, at a mean tick of 992. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| trm.Wrekt 1.1.6.f | 24 | 44% | 123 |
| fwb.Nine 1.0.1 | 15 | 28% | 41 |
| catcat20.Rabbit 0.001 | 9 | 17% | 64 |
| nz.jdc.nano.GridFu 1.0 | 3 | 6% | 19 |
| ntc.ControlledChaos 1.1.4 | 2 | 4% | 2 |
| djdjdj.NanoSkunk10 1.0 | 1 | 2% | 4 |
| m3thos.mini.Eva01 0.5.5 | 0 | 0% | 17 |
| bayen.nut.Squirrel 1.615 | 0 | 0% | 5 |
| sample.MyFirstJuniorRobot 1.0 | 0 | 0% | 3 |

Posture (Hadur's M records, 264 rounds): 208807 melee ticks, 77431 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 32 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 32 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 62168 sent, 56082 reached their opponent, 12663 virtual hits (22.6% of those reached).

## Melee bench: F21

hadur117.Hadur 3.27.1wk against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 194 over 8 battles (24.3 per battle, most in one battle 29). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.4 | 95.8 | 231 / 280 | 1.38 | 22.5% | 54742 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1wk | 1.0 | 22.5% | 231 |
| eem.EvBot v4.6.16 | 2.0 | 15.8% | 38 |
| dummy.mini.Scimitar 1.01 | 3.0 | 13.4% | 4 |
| cf.RiO.RiOx 4.2.1 | 4.0 | 11.7% | 3 |
| eld.Hmm 1.0 | 5.1 | 8.3% | 4 |
| oa.weak.BotherBot 0.1 | 6.0 | 7.4% | 0 |
| fire219.CatBot 1.0 | 7.4 | 6.1% | 0 |
| el.JumpShoot 0.2 | 8.0 | 5.5% | 0 |
| PSW.Relentless 0.1 | 8.6 | 5.1% | 0 |
| arthord.MannyPacquiao Beta | 9.9 | 4.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.0 | 97.8 | 29 / 35 | 7175 |
| 2 | 1 | 73.9 | 99.0 | 33 / 35 | 6570 |
| 3 | 1 | 72.4 | 92.4 | 24 / 35 | 6722 |
| 4 | 1 | 72.9 | 95.6 | 29 / 35 | 6556 |
| 5 | 1 | 73.0 | 95.2 | 28 / 35 | 6735 |
| 6 | 1 | 72.9 | 92.1 | 26 / 35 | 6998 |
| 7 | 1 | 73.1 | 95.6 | 29 / 35 | 6670 |
| 8 | 1 | 74.8 | 99.0 | 33 / 35 | 7316 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.EvBot v4.6.16 | 183 | 91% |
| dummy.mini.Scimitar 1.01 | 29 | 93% |
| cf.RiO.RiOx 4.2.1 | 25 | 92% |
| eld.Hmm 1.0 | 15 | 87% |
| oa.weak.BotherBot 0.1 | 1 | 100% |

Hadur died in 49 of 280 rounds, at a mean tick of 1098. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.EvBot v4.6.16 | 22 | 45% | 149 |
| dummy.mini.Scimitar 1.01 | 12 | 24% | 55 |
| cf.RiO.RiOx 4.2.1 | 8 | 16% | 38 |
| eld.Hmm 1.0 | 3 | 6% | 24 |
| PSW.Relentless 0.1 | 3 | 6% | 3 |
| oa.weak.BotherBot 0.1 | 1 | 2% | 7 |
| el.JumpShoot 0.2 | 0 | 0% | 2 |
| arthord.MannyPacquiao Beta | 0 | 0% | 2 |

Posture (Hadur's M records, 264 rounds): 223870 melee ticks, 122995 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 56 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 56 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 63209 sent, 57144 reached their opponent, 9929 virtual hits (17.4% of those reached).

## Melee bench: F22

hadur117.Hadur 3.27.1wk against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 261 over 8 battles (32.6 per battle, most in one battle 41). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.5 | 92.2 | 186 / 280 | 1.62 | 22.7% | 45661 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1wk | 1.0 | 22.7% | 186 |
| kvk.HebusLeTroll 0.35 | 2.5 | 15.5% | 28 |
| pe.SandboxDT 2.71m | 2.6 | 15.6% | 46 |
| jlm.javaDisturbance 0.59 | 3.9 | 13.5% | 18 |
| bigpete.Stewie 1.0 | 5.0 | 10.4% | 3 |
| yk.JahRoslav 1.1 | 6.6 | 6.3% | 0 |
| gg.Squaraus 0.6 | 7.0 | 6.1% | 0 |
| tad.Dalek98 0.98 | 7.4 | 5.9% | 0 |
| pbg.NinjaX 1.2 | 9.0 | 4.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.6 | 92.9 | 24 / 35 | 5628 |
| 2 | 1 | 71.1 | 89.6 | 19 / 35 | 6055 |
| 3 | 1 | 71.7 | 93.9 | 25 / 35 | 5460 |
| 4 | 1 | 71.6 | 91.8 | 24 / 35 | 5728 |
| 5 | 1 | 72.6 | 95.7 | 26 / 35 | 5853 |
| 6 | 1 | 70.9 | 91.4 | 22 / 35 | 5657 |
| 7 | 1 | 70.0 | 88.2 | 19 / 35 | 5518 |
| 8 | 1 | 72.3 | 94.3 | 27 / 35 | 5762 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| pe.SandboxDT 2.71m | 72 | 69% |
| kvk.HebusLeTroll 0.35 | 71 | 76% |
| jlm.javaDisturbance 0.59 | 70 | 86% |
| bigpete.Stewie 1.0 | 17 | 88% |
| yk.JahRoslav 1.1 | 6 | 100% |
| gg.Squaraus 0.6 | 1 | 100% |

Hadur died in 95 of 280 rounds, at a mean tick of 975. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pe.SandboxDT 2.71m | 40 | 42% | 103 |
| kvk.HebusLeTroll 0.35 | 31 | 33% | 70 |
| jlm.javaDisturbance 0.59 | 18 | 19% | 79 |
| bigpete.Stewie 1.0 | 4 | 4% | 15 |
| tad.Dalek98 0.98 | 1 | 1% | 2 |
| yk.JahRoslav 1.1 | 0 | 0% | 9 |
| gg.Squaraus 0.6 | 0 | 0% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 266 rounds): 198943 melee ticks, 74863 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 32 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 32 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 57239 sent, 51970 reached their opponent, 7790 virtual hits (15.0% of those reached).

## Melee bench: F23

hadur117.Hadur 3.27.1wk against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 232 over 8 battles (29.0 per battle, most in one battle 35). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 75.9 | 98.8 | 262 / 280 | 1.11 | 24.5% | 64398 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1wk | 1.0 | 24.5% | 262 |
| pe.SandboxLump 1.52 | 2.1 | 15.4% | 14 |
| cre.Karolos 0.32 | 2.9 | 14.0% | 4 |
| stelo.RamTrackSurfer 1.2 | 4.8 | 9.3% | 0 |
| stelo.AreaTargetingBot 1.1 | 4.8 | 9.4% | 0 |
| cw.megas.Blade 0.8 | 5.9 | 8.4% | 0 |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 6.8 | 8.0% | 0 |
| sample.Walls 1.0 | 7.9 | 7.2% | 0 |
| cli.WasteOfAmmo 1.0 | 9.1 | 2.1% | 0 |
| rrh.Iwillfindyou 2.0 | 9.9 | 1.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 76.1 | 99.0 | 33 / 35 | 7979 |
| 2 | 1 | 75.5 | 99.0 | 33 / 35 | 7661 |
| 3 | 1 | 76.0 | 98.7 | 32 / 35 | 8330 |
| 4 | 1 | 75.7 | 99.0 | 32 / 35 | 7919 |
| 5 | 1 | 75.5 | 97.8 | 32 / 35 | 7800 |
| 6 | 1 | 76.2 | 99.7 | 34 / 35 | 8338 |
| 7 | 1 | 76.2 | 99.0 | 34 / 35 | 8263 |
| 8 | 1 | 75.8 | 98.1 | 32 / 35 | 8108 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| cre.Karolos 0.32 | 122 | 98% |
| pe.SandboxLump 1.52 | 98 | 93% |
| stelo.RamTrackSurfer 1.2 | 31 | 100% |
| sample.Walls 1.0 | 7 | 100% |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 5 | 100% |
| cw.megas.Blade 0.8 | 4 | 100% |
| stelo.AreaTargetingBot 1.1 | 4 | 100% |
| rrh.Iwillfindyou 2.0 | 1 | 100% |

Hadur died in 18 of 280 rounds, at a mean tick of 812. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pe.SandboxLump 1.52 | 10 | 56% | 105 |
| cre.Karolos 0.32 | 6 | 33% | 77 |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 1 | 6% | 12 |
| sample.Walls 1.0 | 1 | 6% | 10 |
| stelo.RamTrackSurfer 1.2 | 0 | 0% | 41 |
| stelo.AreaTargetingBot 1.1 | 0 | 0% | 14 |
| cw.megas.Blade 0.8 | 0 | 0% | 9 |
| rrh.Iwillfindyou 2.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 265 rounds): 154796 melee ticks, 56647 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 49 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 49 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 46136 sent, 39977 reached their opponent, 12815 virtual hits (32.1% of those reached).

## Melee bench: F24

hadur117.Hadur 3.27.1wk against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 205 over 8 battles (25.6 per battle, most in one battle 33). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.4 | 87.9 | 157 / 280 | 2.09 | 19.3% | 42804 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1wk | 1.0 | 19.3% | 157 |
| rz.GlowBlowMelee 1.4 | 2.5 | 13.9% | 37 |
| davidalves.Phoenix 0.54 | 3.4 | 12.4% | 35 |
| florent.XSeries.X2 0.12 | 3.5 | 12.5% | 27 |
| pedersen.Ugluk 1.1.1 | 4.8 | 11.8% | 20 |
| oog.melee.Corsair 1.0 | 5.9 | 9.5% | 3 |
| stelo.SoJNanoMelee 1.1 | 7.8 | 5.7% | 1 |
| lunchie.Lunchbox 0.93 | 8.1 | 5.5% | 0 |
| as.FrankTheTank 1.3 | 8.6 | 5.0% | 0 |
| evd.X1 0.01 | 9.5 | 4.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.2 | 91.4 | 26 / 35 | 5830 |
| 2 | 1 | 71.3 | 94.0 | 23 / 35 | 5733 |
| 3 | 1 | 70.6 | 91.4 | 21 / 35 | 5725 |
| 4 | 1 | 67.8 | 83.5 | 15 / 35 | 5127 |
| 5 | 1 | 68.5 | 86.3 | 16 / 35 | 5136 |
| 6 | 1 | 67.6 | 82.5 | 17 / 35 | 5013 |
| 7 | 1 | 68.9 | 87.6 | 18 / 35 | 5071 |
| 8 | 1 | 69.1 | 86.7 | 21 / 35 | 5169 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rz.GlowBlowMelee 1.4 | 74 | 73% |
| florent.XSeries.X2 0.12 | 44 | 80% |
| davidalves.Phoenix 0.54 | 35 | 80% |
| pedersen.Ugluk 1.1.1 | 31 | 81% |
| oog.melee.Corsair 1.0 | 15 | 87% |
| stelo.SoJNanoMelee 1.1 | 2 | 50% |
| evd.X1 0.01 | 1 | 100% |

Hadur died in 123 of 280 rounds, at a mean tick of 770. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| florent.XSeries.X2 0.12 | 34 | 28% | 69 |
| rz.GlowBlowMelee 1.4 | 31 | 25% | 79 |
| pedersen.Ugluk 1.1.1 | 24 | 20% | 38 |
| davidalves.Phoenix 0.54 | 21 | 17% | 47 |
| oog.melee.Corsair 1.0 | 8 | 7% | 31 |
| stelo.SoJNanoMelee 1.1 | 2 | 2% | 3 |
| lunchie.Lunchbox 0.93 | 1 | 1% | 6 |
| as.FrankTheTank 1.3 | 1 | 1% | 4 |
| evd.X1 0.01 | 1 | 1% | 3 |

Posture (Hadur's M records, 264 rounds): 182297 melee ticks, 67992 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 57 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 57 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 57051 sent, 50698 reached their opponent, 9445 virtual hits (18.6% of those reached).

## Melee bench: F25

hadur117.Hadur 3.27.1wk against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 269 over 8 battles (33.6 per battle, most in one battle 42). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.7 | 91.5 | 209 / 280 | 1.77 | 20.5% | 41706 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1wk | 1.0 | 20.5% | 209 |
| voidious.mini.BrokenSword 2.0.3 | 2.3 | 13.6% | 17 |
| voidious.micro.BlitzBat 1.05 | 2.9 | 12.9% | 14 |
| jdw.Hurricane 1.4 | 3.9 | 11.3% | 24 |
| ds.Oo 2.2 | 5.5 | 8.8% | 6 |
| gre.svman4.Morfeas 1.4.1 | 5.5 | 8.7% | 8 |
| adt.Ar2 1.1 | 7.6 | 7.1% | 0 |
| awesomeness.Elite 1.0 | 7.9 | 6.8% | 1 |
| gjr.Cephalosporin 0.1 | 8.8 | 5.5% | 1 |
| amk.ChumbaMini 0.2 | 9.8 | 4.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.8 | 88.9 | 24 / 35 | 5125 |
| 2 | 1 | 71.6 | 94.0 | 29 / 35 | 5298 |
| 3 | 1 | 70.9 | 91.4 | 28 / 35 | 5285 |
| 4 | 1 | 70.9 | 91.4 | 26 / 35 | 5195 |
| 5 | 1 | 69.5 | 88.9 | 22 / 35 | 4925 |
| 6 | 1 | 70.3 | 90.5 | 27 / 35 | 5030 |
| 7 | 1 | 70.8 | 92.1 | 24 / 35 | 5231 |
| 8 | 1 | 71.8 | 94.6 | 29 / 35 | 5617 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| voidious.mini.BrokenSword 2.0.3 | 71 | 92% |
| voidious.micro.BlitzBat 1.05 | 58 | 97% |
| jdw.Hurricane 1.4 | 35 | 89% |
| ds.Oo 2.2 | 23 | 96% |
| gre.svman4.Morfeas 1.4.1 | 13 | 69% |
| awesomeness.Elite 1.0 | 10 | 90% |
| adt.Ar2 1.1 | 9 | 100% |
| amk.ChumbaMini 0.2 | 4 | 100% |
| gjr.Cephalosporin 0.1 | 2 | 100% |

Hadur died in 71 of 280 rounds, at a mean tick of 634. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| voidious.mini.BrokenSword 2.0.3 | 16 | 23% | 68 |
| voidious.micro.BlitzBat 1.05 | 13 | 18% | 54 |
| jdw.Hurricane 1.4 | 13 | 18% | 50 |
| gre.svman4.Morfeas 1.4.1 | 10 | 14% | 23 |
| ds.Oo 2.2 | 7 | 10% | 31 |
| adt.Ar2 1.1 | 7 | 10% | 18 |
| awesomeness.Elite 1.0 | 3 | 4% | 21 |
| gjr.Cephalosporin 0.1 | 1 | 1% | 10 |
| amk.ChumbaMini 0.2 | 1 | 1% | 5 |

Posture (Hadur's M records, 267 rounds): 165696 melee ticks, 37848 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 33 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 32 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 55977 sent, 49763 reached their opponent, 8660 virtual hits (17.4% of those reached).

## Melee bench: F26

hadur117.Hadur 3.27.1wk against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 306 over 8 battles (38.3 per battle, most in one battle 45). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.3 | 95.7 | 228 / 280 | 1.39 | 23.1% | 63455 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1wk | 1.0 | 23.1% | 228 |
| ak.Fermat 2.0 | 2.1 | 14.2% | 26 |
| shu.nitro.LENIN .T34 | 3.4 | 12.0% | 13 |
| lrem.Spectre 0.4.4 | 3.6 | 11.7% | 8 |
| js.PinBall 1.6 | 5.1 | 10.5% | 0 |
| jaybot.adv.bots.JayBot 2.0 | 5.8 | 9.7% | 4 |
| gh.mini.GrubbmOne 1.0 | 7.5 | 7.1% | 0 |
| fullsail.LaxativeTeaTwo 1.0 | 7.5 | 6.8% | 1 |
| sample.SpinBot 1.0 | 9.0 | 4.0% | 0 |
| logiblocs.SittingDroid 1.0 | 10.0 | 0.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 75.0 | 97.1 | 30 / 35 | 8140 |
| 2 | 1 | 74.0 | 94.6 | 27 / 35 | 7975 |
| 3 | 1 | 73.6 | 95.6 | 28 / 35 | 7340 |
| 4 | 1 | 74.3 | 94.9 | 27 / 35 | 8048 |
| 5 | 1 | 73.9 | 94.6 | 28 / 35 | 7469 |
| 6 | 1 | 73.6 | 93.3 | 25 / 35 | 7905 |
| 7 | 1 | 75.3 | 98.1 | 32 / 35 | 8242 |
| 8 | 1 | 75.0 | 97.1 | 31 / 35 | 8336 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| ak.Fermat 2.0 | 103 | 85% |
| lrem.Spectre 0.4.4 | 59 | 93% |
| shu.nitro.LENIN .T34 | 54 | 94% |
| jaybot.adv.bots.JayBot 2.0 | 16 | 88% |
| js.PinBall 1.6 | 15 | 100% |
| fullsail.LaxativeTeaTwo 1.0 | 3 | 100% |
| sample.SpinBot 1.0 | 1 | 100% |

Hadur died in 52 of 280 rounds, at a mean tick of 957. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| ak.Fermat 2.0 | 20 | 38% | 107 |
| shu.nitro.LENIN .T34 | 12 | 23% | 77 |
| jaybot.adv.bots.JayBot 2.0 | 8 | 15% | 24 |
| lrem.Spectre 0.4.4 | 6 | 12% | 42 |
| js.PinBall 1.6 | 4 | 8% | 22 |
| sample.SpinBot 1.0 | 2 | 4% | 3 |
| fullsail.LaxativeTeaTwo 1.0 | 0 | 0% | 5 |

Posture (Hadur's M records, 265 rounds): 196803 melee ticks, 67834 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 32 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 32 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 60424 sent, 54302 reached their opponent, 13446 virtual hits (24.8% of those reached).

## Failed battles

None; every battle finished.

Retried and then finished: melee seed 8 (2 attempts).

## Melee bench: F27

hadur117.Hadur 3.27.1wk against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 259 over 8 battles (32.4 per battle, most in one battle 37). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.1 | 94.1 | 232 / 280 | 1.53 | 21.8% | 49897 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1wk | 1.0 | 21.8% | 232 |
| mk.Alpha 0.2.1 | 2.0 | 14.2% | 34 |
| EH.Eagle 1.0.6 | 4.1 | 10.4% | 4 |
| techdude.kombat.FlamingKombat 1.5 | 4.4 | 9.6% | 2 |
| throxbot.ThroxBot 0.1 | 5.3 | 9.2% | 2 |
| wee.Gem 1.8.4 | 6.3 | 8.3% | 4 |
| sheldor.melee.nano.TestMelee 0.1 | 6.5 | 8.1% | 1 |
| joe.ADinosaur 1.0 | 6.8 | 8.2% | 1 |
| caimano.Furia_Ceca 0.22 | 9.3 | 5.4% | 1 |
| cs.Grudge 1.0 | 9.5 | 4.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.9 | 95.2 | 31 / 35 | 6604 |
| 2 | 1 | 71.1 | 93.0 | 25 / 35 | 5778 |
| 3 | 1 | 72.5 | 95.2 | 30 / 35 | 6530 |
| 4 | 1 | 72.5 | 95.6 | 29 / 35 | 6168 |
| 5 | 1 | 72.3 | 95.2 | 30 / 35 | 6374 |
| 6 | 1 | 73.8 | 95.9 | 30 / 35 | 7090 |
| 7 | 1 | 70.3 | 88.9 | 27 / 35 | 5532 |
| 8 | 1 | 71.7 | 94.0 | 30 / 35 | 5821 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| mk.Alpha 0.2.1 | 139 | 94% |
| EH.Eagle 1.0.6 | 38 | 100% |
| throxbot.ThroxBot 0.1 | 31 | 100% |
| techdude.kombat.FlamingKombat 1.5 | 9 | 100% |
| joe.ADinosaur 1.0 | 8 | 100% |
| wee.Gem 1.8.4 | 6 | 100% |
| caimano.Furia_Ceca 0.22 | 6 | 83% |
| sheldor.melee.nano.TestMelee 0.1 | 3 | 100% |

Hadur died in 49 of 280 rounds, at a mean tick of 699. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| mk.Alpha 0.2.1 | 21 | 43% | 122 |
| EH.Eagle 1.0.6 | 8 | 16% | 47 |
| throxbot.ThroxBot 0.1 | 7 | 14% | 34 |
| joe.ADinosaur 1.0 | 5 | 10% | 12 |
| techdude.kombat.FlamingKombat 1.5 | 3 | 6% | 17 |
| cs.Grudge 1.0 | 3 | 6% | 2 |
| caimano.Furia_Ceca 0.22 | 2 | 4% | 8 |
| sheldor.melee.nano.TestMelee 0.1 | 0 | 0% | 18 |
| wee.Gem 1.8.4 | 0 | 0% | 16 |

Posture (Hadur's M records, 265 rounds): 168915 melee ticks, 50910 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 33 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 33 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 52563 sent, 46436 reached their opponent, 10542 virtual hits (22.7% of those reached).

## Melee bench: F28

hadur117.Hadur 3.27.1wk against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 419 over 8 battles (52.4 per battle, most in one battle 181). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.2 | 91.7 | 208 / 280 | 1.75 | 20.2% | 41204 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1wk | 1.0 | 20.2% | 208 |
| kid.test.NightFox .2 | 2.0 | 14.4% | 27 |
| uji.Antique 1.0 | 3.4 | 11.6% | 19 |
| pfvicm.Sobieski 7.2.3b | 3.9 | 10.8% | 4 |
| qohnil.blot.BlotBot 3.61 | 4.9 | 10.2% | 13 |
| ahr.ice.Ice 1.0.2 | 6.5 | 8.0% | 5 |
| amk.ChumbaWumba 0.3 | 6.5 | 8.3% | 3 |
| matt.advanced.Katana 1.0 | 8.3 | 6.2% | 1 |
| stelo.PianistNano 1.2 | 9.0 | 5.3% | 0 |
| stelo.Lifestealer 1.0 | 9.6 | 5.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.0 | 92.7 | 29 / 35 | 5376 |
| 2 | 1 | 68.8 | 87.6 | 25 / 35 | 4996 |
| 3 | 1 | 68.7 | 88.3 | 19 / 35 | 4831 |
| 4 | 1 | 69.9 | 89.8 | 25 / 35 | 5063 |
| 5 | 1 | 70.6 | 92.7 | 29 / 35 | 5255 |
| 6 | 1 | 71.0 | 93.7 | 26 / 35 | 5483 |
| 7 | 1 | 70.7 | 94.6 | 29 / 35 | 5037 |
| 8 | 1 | 71.0 | 94.0 | 26 / 35 | 5163 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kid.test.NightFox .2 | 117 | 88% |
| uji.Antique 1.0 | 56 | 89% |
| qohnil.blot.BlotBot 3.61 | 20 | 70% |
| pfvicm.Sobieski 7.2.3b | 18 | 94% |
| amk.ChumbaWumba 0.3 | 15 | 100% |
| ahr.ice.Ice 1.0.2 | 7 | 100% |
| stelo.PianistNano 1.2 | 1 | 100% |
| matt.advanced.Katana 1.0 | 1 | 100% |

Hadur died in 74 of 280 rounds, at a mean tick of 712. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kid.test.NightFox .2 | 19 | 26% | 69 |
| uji.Antique 1.0 | 16 | 22% | 66 |
| pfvicm.Sobieski 7.2.3b | 15 | 20% | 41 |
| qohnil.blot.BlotBot 3.61 | 10 | 14% | 36 |
| amk.ChumbaWumba 0.3 | 9 | 12% | 30 |
| ahr.ice.Ice 1.0.2 | 3 | 4% | 23 |
| matt.advanced.Katana 1.0 | 1 | 1% | 8 |
| stelo.Lifestealer 1.0 | 1 | 1% | 2 |
| stelo.PianistNano 1.2 | 0 | 0% | 3 |

Posture (Hadur's M records, 263 rounds): 162218 melee ticks, 50422 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 105 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (263 rounds): longest scan gap while four or more were alive 105 ticks (263 rounds over 8); rounds whose longest gap at any count was over 8: 263; robots dropped as dead without a death event: 0.

Targeting waves (263 rounds): 53220 sent, 47205 reached their opponent, 7843 virtual hits (16.6% of those reached).

## Melee bench: F29

hadur117.Hadur 3.27.1wk against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 239 over 8 battles (29.9 per battle, most in one battle 41). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.4 | 92.6 | 203 / 280 | 1.66 | 21.4% | 47591 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1wk | 1.0 | 21.4% | 203 |
| deewiant.Anomaly 0.2 | 2.5 | 14.8% | 31 |
| zyx.mega.YersiniaPestis 3.1 | 2.5 | 14.5% | 35 |
| myl.micro.Troodon 1.10 | 4.1 | 11.9% | 5 |
| jok.PheonixM 0.1.2 | 4.9 | 10.2% | 5 |
| ph.melee.ArcherME 0.3 | 6.0 | 8.2% | 0 |
| fullsail.TimbotNoPrediction 1.0 | 7.3 | 6.0% | 0 |
| DBall.Anarchy 0.1 | 8.3 | 5.0% | 0 |
| jangs.ns51 1.0 | 9.1 | 3.8% | 1 |
| ap.Frederick 1.1 | 9.4 | 4.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.9 | 90.2 | 27 / 35 | 5622 |
| 2 | 1 | 73.0 | 94.9 | 25 / 35 | 6102 |
| 3 | 1 | 72.4 | 91.1 | 21 / 35 | 6337 |
| 4 | 1 | 72.2 | 92.1 | 26 / 35 | 5961 |
| 5 | 1 | 71.3 | 90.2 | 21 / 35 | 5597 |
| 6 | 1 | 72.4 | 93.0 | 25 / 35 | 5872 |
| 7 | 1 | 73.7 | 96.2 | 30 / 35 | 6403 |
| 8 | 1 | 72.3 | 93.3 | 28 / 35 | 5697 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| deewiant.Anomaly 0.2 | 105 | 85% |
| zyx.mega.YersiniaPestis 3.1 | 83 | 86% |
| myl.micro.Troodon 1.10 | 26 | 96% |
| jok.PheonixM 0.1.2 | 16 | 88% |
| ph.melee.ArcherME 0.3 | 3 | 100% |
| jangs.ns51 1.0 | 1 | 0% |
| ap.Frederick 1.1 | 1 | 100% |

Hadur died in 78 of 280 rounds, at a mean tick of 933. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| deewiant.Anomaly 0.2 | 32 | 41% | 114 |
| zyx.mega.YersiniaPestis 3.1 | 27 | 35% | 103 |
| myl.micro.Troodon 1.10 | 8 | 10% | 25 |
| jok.PheonixM 0.1.2 | 5 | 6% | 22 |
| ph.melee.ArcherME 0.3 | 4 | 5% | 7 |
| DBall.Anarchy 0.1 | 1 | 1% | 4 |
| jangs.ns51 1.0 | 1 | 1% | 1 |
| fullsail.TimbotNoPrediction 1.0 | 0 | 0% | 2 |

Posture (Hadur's M records, 264 rounds): 204291 melee ticks, 110065 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 40 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 40 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 64280 sent, 58357 reached their opponent, 9328 virtual hits (16.0% of those reached).

## Melee bench: F30

hadur117.Hadur 3.27.1wk against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 214 over 8 battles (26.8 per battle, most in one battle 30). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.9 | 84.9 | 142 / 280 | 2.21 | 20.6% | 42345 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1wk | 1.0 | 20.6% | 142 |
| darkcanuck.B26354 1.06 | 2.0 | 16.0% | 66 |
| stelo.PastFuture 2.3.2 | 3.4 | 14.2% | 27 |
| oog.melee.Capulet 1.2 | 3.6 | 13.7% | 30 |
| intruder.PrairieWolf 2.61 | 5.4 | 9.5% | 6 |
| tripphippy.Alice 1.1 | 5.9 | 9.1% | 5 |
| ntc.Opposite 1.5 | 7.0 | 7.9% | 0 |
| fowl3628800.LightningBolt 2.6.0 | 7.8 | 6.2% | 5 |
| GarmBox.Anger 1.0 | 9.0 | 2.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.7 | 87.1 | 20 / 35 | 5343 |
| 2 | 1 | 67.4 | 78.9 | 15 / 35 | 5266 |
| 3 | 1 | 68.5 | 82.9 | 19 / 35 | 5182 |
| 4 | 1 | 68.2 | 82.1 | 19 / 35 | 5223 |
| 5 | 1 | 70.1 | 88.2 | 21 / 35 | 5501 |
| 6 | 1 | 68.1 | 84.3 | 13 / 35 | 5156 |
| 7 | 1 | 69.8 | 87.9 | 18 / 35 | 5354 |
| 8 | 1 | 69.6 | 87.9 | 17 / 35 | 5320 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| darkcanuck.B26354 1.06 | 88 | 64% |
| oog.melee.Capulet 1.2 | 39 | 72% |
| stelo.PastFuture 2.3.2 | 38 | 79% |
| tripphippy.Alice 1.1 | 19 | 79% |
| intruder.PrairieWolf 2.61 | 13 | 92% |
| fowl3628800.LightningBolt 2.6.0 | 1 | 100% |

Hadur died in 140 of 280 rounds, at a mean tick of 897. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| darkcanuck.B26354 1.06 | 56 | 40% | 109 |
| stelo.PastFuture 2.3.2 | 28 | 20% | 57 |
| oog.melee.Capulet 1.2 | 28 | 20% | 54 |
| tripphippy.Alice 1.1 | 11 | 8% | 27 |
| intruder.PrairieWolf 2.61 | 10 | 7% | 24 |
| ntc.Opposite 1.5 | 5 | 4% | 6 |
| fowl3628800.LightningBolt 2.6.0 | 2 | 1% | 3 |

Posture (Hadur's M records, 265 rounds): 203336 melee ticks, 64365 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 61 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 61 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 56944 sent, 51404 reached their opponent, 9413 virtual hits (18.3% of those reached).

## Melee bench: F31

hadur117.Hadur 3.27.1wk against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 243 over 8 battles (30.4 per battle, most in one battle 36). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.4 | 82.6 | 120 / 280 | 2.56 | 17.7% | 38337 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1wk | 1.4 | 17.7% | 120 |
| abc.Shadow 3.84i | 1.6 | 17.5% | 95 |
| gh.mini.Griezel 0.2 | 3.1 | 12.8% | 45 |
| spinnercat.micro.Tyger 0.1 | 4.4 | 10.8% | 7 |
| d414.nano.Quantum 1.0.0 | 4.5 | 11.0% | 8 |
| gh.nano.Grofvuil 0.2 | 6.0 | 8.3% | 3 |
| timmit.nano.TimDog 0.33 | 7.0 | 7.2% | 2 |
| Gecko.ultimateGeckoBot 1.0 | 8.9 | 5.0% | 0 |
| tlp.ThreeLeggedPig 1 | 9.0 | 4.8% | 0 |
| fm.mammillarias 1.3 | 9.1 | 4.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 65.7 | 77.8 | 11 / 35 | 4656 |
| 2 | 1 | 67.7 | 84.1 | 16 / 35 | 4652 |
| 3 | 1 | 68.8 | 86.7 | 16 / 35 | 5059 |
| 4 | 2 | 67.0 | 82.9 | 11 / 35 | 4821 |
| 5 | 2 | 66.4 | 79.7 | 14 / 35 | 4552 |
| 6 | 1 | 67.3 | 80.0 | 17 / 35 | 5119 |
| 7 | 1 | 67.5 | 81.9 | 16 / 35 | 4620 |
| 8 | 1 | 69.0 | 87.9 | 19 / 35 | 4858 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| abc.Shadow 3.84i | 91 | 67% |
| gh.mini.Griezel 0.2 | 46 | 70% |
| d414.nano.Quantum 1.0.0 | 17 | 82% |
| spinnercat.micro.Tyger 0.1 | 8 | 75% |
| gh.nano.Grofvuil 0.2 | 6 | 100% |
| timmit.nano.TimDog 0.33 | 2 | 50% |

Hadur died in 160 of 280 rounds, at a mean tick of 806. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| abc.Shadow 3.84i | 71 | 44% | 123 |
| gh.mini.Griezel 0.2 | 39 | 24% | 77 |
| d414.nano.Quantum 1.0.0 | 16 | 10% | 28 |
| spinnercat.micro.Tyger 0.1 | 14 | 9% | 20 |
| timmit.nano.TimDog 0.33 | 8 | 5% | 10 |
| gh.nano.Grofvuil 0.2 | 5 | 3% | 13 |
| Gecko.ultimateGeckoBot 1.0 | 3 | 2% | 5 |
| fm.mammillarias 1.3 | 3 | 2% | 3 |
| tlp.ThreeLeggedPig 1 | 1 | 1% | 1 |

Posture (Hadur's M records, 268 rounds): 193703 melee ticks, 59079 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 41 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (268 rounds): longest scan gap while four or more were alive 41 ticks (268 rounds over 8); rounds whose longest gap at any count was over 8: 268; robots dropped as dead without a death event: 0.

Targeting waves (268 rounds): 60358 sent, 54077 reached their opponent, 9135 virtual hits (16.9% of those reached).

## Melee bench: F32

hadur117.Hadur 3.27.1wk against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 274 over 8 battles (34.3 per battle, most in one battle 38). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.0 | 93.8 | 221 / 280 | 1.55 | 20.9% | 45901 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1wk | 1.0 | 20.9% | 221 |
| kawigi.sbf.FloodHT 0.9.2 | 2.0 | 14.5% | 35 |
| apc.botM 3.0 | 3.0 | 11.8% | 11 |
| lxx.ConceptA 0.8 | 4.4 | 10.4% | 1 |
| vjik.UnViolation 1.1 | 5.4 | 9.2% | 3 |
| bayen.UbaMicro 1.4 | 5.6 | 8.6% | 4 |
| panzer.Panzer 0.2 | 6.8 | 7.7% | 0 |
| yk.JahMicro 1.0 | 8.3 | 6.4% | 3 |
| conscience.Electron 1.3g | 8.6 | 6.0% | 0 |
| donjezza.Jezza 1.0 | 10.0 | 4.6% | 2 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.0 | 91.4 | 24 / 35 | 5356 |
| 2 | 1 | 71.1 | 93.7 | 28 / 35 | 5851 |
| 3 | 1 | 70.9 | 92.1 | 29 / 35 | 5708 |
| 4 | 1 | 71.1 | 94.0 | 29 / 35 | 5676 |
| 5 | 1 | 71.2 | 94.0 | 27 / 35 | 5843 |
| 6 | 1 | 71.5 | 97.5 | 29 / 35 | 5470 |
| 7 | 1 | 71.6 | 95.2 | 30 / 35 | 6078 |
| 8 | 1 | 70.8 | 93.0 | 25 / 35 | 5919 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kawigi.sbf.FloodHT 0.9.2 | 126 | 89% |
| apc.botM 3.0 | 47 | 94% |
| lxx.ConceptA 0.8 | 27 | 96% |
| vjik.UnViolation 1.1 | 11 | 100% |
| bayen.UbaMicro 1.4 | 10 | 80% |
| panzer.Panzer 0.2 | 9 | 100% |
| yk.JahMicro 1.0 | 7 | 86% |
| donjezza.Jezza 1.0 | 5 | 80% |
| conscience.Electron 1.3g | 1 | 100% |

Hadur died in 60 of 280 rounds, at a mean tick of 697. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kawigi.sbf.FloodHT 0.9.2 | 21 | 35% | 123 |
| apc.botM 3.0 | 10 | 17% | 61 |
| bayen.UbaMicro 1.4 | 10 | 17% | 20 |
| lxx.ConceptA 0.8 | 6 | 10% | 19 |
| yk.JahMicro 1.0 | 5 | 8% | 9 |
| vjik.UnViolation 1.1 | 3 | 5% | 26 |
| panzer.Panzer 0.2 | 3 | 5% | 12 |
| conscience.Electron 1.3g | 2 | 3% | 5 |
| donjezza.Jezza 1.0 | 0 | 0% | 4 |

Posture (Hadur's M records, 264 rounds): 157042 melee ticks, 75351 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 81 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 81 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 51241 sent, 45083 reached their opponent, 8872 virtual hits (19.7% of those reached).

## Melee bench: F33

hadur117.Hadur 3.27.1wk against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 261 over 8 battles (32.6 per battle, most in one battle 38). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.5 | 88.1 | 181 / 280 | 2.07 | 20.1% | 45545 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1wk | 1.0 | 20.1% | 181 |
| maribo.Quester 0.3 | 2.0 | 15.2% | 34 |
| sheldor.melee.nano.NaturalScience 1.2.1 | 3.4 | 12.4% | 24 |
| gre.svman4.Leonidas 1.3.2 | 4.3 | 10.9% | 15 |
| labg.Cataclysm 2.05 | 4.4 | 11.1% | 16 |
| kinsen.melee.Angsaichmophobia 1.8c | 6.5 | 8.4% | 7 |
| baal.nano.N 1.42 | 6.5 | 8.5% | 3 |
| zyx.micro.Ant 1.1 | 8.4 | 5.3% | 0 |
| sanja.First 0.1 | 8.6 | 5.0% | 0 |
| com.blogspot.malinkody.DestrobotMalin 1.0 | 10.0 | 3.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.4 | 88.3 | 25 / 35 | 6233 |
| 2 | 1 | 72.8 | 95.2 | 26 / 35 | 6331 |
| 3 | 1 | 69.1 | 83.5 | 21 / 35 | 5386 |
| 4 | 1 | 72.5 | 93.3 | 26 / 35 | 6207 |
| 5 | 1 | 68.6 | 82.9 | 18 / 35 | 5424 |
| 6 | 1 | 71.5 | 90.5 | 24 / 35 | 5712 |
| 7 | 1 | 70.4 | 89.2 | 23 / 35 | 5368 |
| 8 | 1 | 67.9 | 82.2 | 18 / 35 | 4884 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| maribo.Quester 0.3 | 83 | 92% |
| sheldor.melee.nano.NaturalScience 1.2.1 | 46 | 80% |
| gre.svman4.Leonidas 1.3.2 | 34 | 94% |
| labg.Cataclysm 2.05 | 28 | 86% |
| kinsen.melee.Angsaichmophobia 1.8c | 9 | 67% |
| baal.nano.N 1.42 | 3 | 100% |
| zyx.micro.Ant 1.1 | 3 | 100% |

Hadur died in 100 of 280 rounds, at a mean tick of 886. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| maribo.Quester 0.3 | 27 | 27% | 108 |
| gre.svman4.Leonidas 1.3.2 | 21 | 21% | 41 |
| sheldor.melee.nano.NaturalScience 1.2.1 | 19 | 19% | 54 |
| kinsen.melee.Angsaichmophobia 1.8c | 15 | 15% | 25 |
| labg.Cataclysm 2.05 | 12 | 12% | 36 |
| baal.nano.N 1.42 | 3 | 3% | 10 |
| zyx.micro.Ant 1.1 | 2 | 2% | 4 |
| sanja.First 0.1 | 1 | 1% | 1 |
| com.blogspot.malinkody.DestrobotMalin 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 266 rounds): 216801 melee ticks, 67792 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 72 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 72 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 66736 sent, 60468 reached their opponent, 9352 virtual hits (15.5% of those reached).

## Melee bench: F34

hadur117.Hadur 3.27.1wk against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 245 over 8 battles (30.6 per battle, most in one battle 37). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.2 | 92.8 | 184 / 280 | 1.65 | 21.0% | 51706 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1wk | 1.0 | 21.0% | 184 |
| kid.Gladiator .7.2 | 2.3 | 15.6% | 34 |
| stelo.Spread 0.9 | 2.8 | 15.0% | 46 |
| jcs.Seth 1.8 | 4.3 | 11.3% | 15 |
| tcf.Reach 3 | 4.8 | 10.7% | 1 |
| cli.Dancer 1.1 | 6.0 | 8.8% | 0 |
| ratosh.Wesco 1.4 | 7.0 | 7.0% | 0 |
| amk.Punbot.Punbot 0.01 | 8.1 | 4.7% | 0 |
| sample.VelociRobot 1.0 | 9.0 | 3.2% | 0 |
| sample.RamFire 1.0 | 9.9 | 2.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.1 | 93.3 | 22 / 35 | 6385 |
| 2 | 1 | 72.7 | 93.3 | 25 / 35 | 6574 |
| 3 | 1 | 70.8 | 87.0 | 20 / 35 | 6180 |
| 4 | 1 | 71.8 | 93.0 | 21 / 35 | 6107 |
| 5 | 1 | 72.5 | 94.3 | 24 / 35 | 6440 |
| 6 | 1 | 72.7 | 94.3 | 25 / 35 | 6497 |
| 7 | 1 | 73.1 | 94.0 | 24 / 35 | 7095 |
| 8 | 1 | 72.3 | 93.0 | 23 / 35 | 6428 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kid.Gladiator .7.2 | 97 | 77% |
| stelo.Spread 0.9 | 82 | 71% |
| jcs.Seth 1.8 | 32 | 81% |
| tcf.Reach 3 | 18 | 100% |
| ratosh.Wesco 1.4 | 5 | 100% |
| cli.Dancer 1.1 | 2 | 100% |

Hadur died in 96 of 280 rounds, at a mean tick of 1066. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kid.Gladiator .7.2 | 41 | 43% | 108 |
| stelo.Spread 0.9 | 37 | 39% | 83 |
| jcs.Seth 1.8 | 12 | 13% | 49 |
| ratosh.Wesco 1.4 | 3 | 3% | 7 |
| tcf.Reach 3 | 2 | 2% | 23 |
| cli.Dancer 1.1 | 1 | 1% | 9 |
| amk.Punbot.Punbot 0.01 | 0 | 0% | 1 |

Posture (Hadur's M records, 265 rounds): 217347 melee ticks, 123653 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 94 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 94 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 64189 sent, 58063 reached their opponent, 9815 virtual hits (16.9% of those reached).

## Melee bench: F35

hadur117.Hadur 3.27.1wk against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 298 over 8 battles (37.3 per battle, most in one battle 44). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.7 | 86.2 | 113 / 280 | 2.24 | 17.8% | 36555 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| cz.libors.Ogi v1 | 1.3 | 18.2% | 131 |
| hadur117.Hadur 3.27.1wk | 1.8 | 17.8% | 113 |
| gh.mini.Gruwel 0.9 | 3.1 | 13.0% | 18 |
| dmh.robocode.robot.BlackDeath 9.2 | 4.4 | 11.5% | 15 |
| rz.HawkOnFire 0.1 | 4.5 | 11.4% | 5 |
| wit.Chuliath 1.0 | 6.0 | 6.8% | 0 |
| myl.nano.KomoriNinja 1.1 | 7.5 | 5.8% | 0 |
| amk.ShizzleStiX.ShizzleStiX 0.6 | 7.8 | 5.9% | 0 |
| dans.Cinnamon 1.2 | 9.0 | 5.0% | 0 |
| stelo.MyAgileRobot 0.2 | 9.8 | 4.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.2 | 87.3 | 18 / 35 | 4481 |
| 2 | 1 | 68.7 | 90.2 | 18 / 35 | 4711 |
| 3 | 2 | 66.9 | 82.5 | 13 / 35 | 4364 |
| 4 | 2 | 68.5 | 88.6 | 14 / 35 | 4678 |
| 5 | 2 | 67.4 | 85.7 | 12 / 35 | 4692 |
| 6 | 2 | 67.4 | 87.3 | 11 / 35 | 4439 |
| 7 | 2 | 66.8 | 84.4 | 13 / 35 | 4596 |
| 8 | 2 | 67.3 | 83.8 | 14 / 35 | 4594 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| cz.libors.Ogi v1 | 129 | 48% |
| gh.mini.Gruwel 0.9 | 37 | 78% |
| dmh.robocode.robot.BlackDeath 9.2 | 12 | 67% |
| rz.HawkOnFire 0.1 | 12 | 92% |
| dans.Cinnamon 1.2 | 1 | 100% |
| amk.ShizzleStiX.ShizzleStiX 0.6 | 1 | 100% |
| wit.Chuliath 1.0 | 1 | 100% |

Hadur died in 169 of 280 rounds, at a mean tick of 1070. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| cz.libors.Ogi v1 | 93 | 55% | 154 |
| gh.mini.Gruwel 0.9 | 26 | 15% | 54 |
| dmh.robocode.robot.BlackDeath 9.2 | 18 | 11% | 28 |
| rz.HawkOnFire 0.1 | 18 | 11% | 26 |
| amk.ShizzleStiX.ShizzleStiX 0.6 | 5 | 3% | 6 |
| wit.Chuliath 1.0 | 4 | 2% | 7 |
| myl.nano.KomoriNinja 1.1 | 1 | 1% | 1 |
| dans.Cinnamon 1.2 | 1 | 1% | 1 |
| stelo.MyAgileRobot 0.2 | 1 | 1% | 1 |
2 death(s) with no robot to name.

Posture (Hadur's M records, 268 rounds): 193668 melee ticks, 149366 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 47 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (268 rounds): longest scan gap while four or more were alive 47 ticks (268 rounds over 8); rounds whose longest gap at any count was over 8: 268; robots dropped as dead without a death event: 0.

Targeting waves (268 rounds): 56293 sent, 49923 reached their opponent, 8097 virtual hits (16.2% of those reached).

## Melee bench: F36

hadur117.Hadur 3.27.1wk against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 274 over 8 battles (34.3 per battle, most in one battle 40). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.8 | 96.0 | 238 / 280 | 1.36 | 23.0% | 55739 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1wk | 1.0 | 23.0% | 238 |
| bzdp.Pansy 2.1 | 2.8 | 12.0% | 9 |
| alpha.RainingFire 1.0 | 2.9 | 12.2% | 15 |
| bvh.micro.Freya 0.3 | 3.9 | 11.4% | 6 |
| mz.Cork 0.1 | 4.6 | 10.7% | 8 |
| bvh.mini.Fenrir 0.39 | 6.3 | 9.7% | 1 |
| m3thos.Eva02 0.7.1 | 6.6 | 9.2% | 3 |
| dl.BetterWalls 1.0 | 8.0 | 5.0% | 0 |
| squidM.TentalceMeleeNano 1.1 | 9.4 | 3.5% | 0 |
| sample.MyFirstRobot 1.0 | 9.6 | 3.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.2 | 94.6 | 28 / 35 | 6663 |
| 2 | 1 | 74.0 | 95.6 | 30 / 35 | 7002 |
| 3 | 1 | 74.3 | 97.8 | 31 / 35 | 7107 |
| 4 | 1 | 73.6 | 95.2 | 28 / 35 | 7012 |
| 5 | 1 | 73.5 | 96.2 | 29 / 35 | 6731 |
| 6 | 1 | 74.6 | 97.8 | 32 / 35 | 7361 |
| 7 | 1 | 73.8 | 95.6 | 30 / 35 | 6747 |
| 8 | 1 | 73.5 | 95.2 | 30 / 35 | 7116 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| bvh.micro.Freya 0.3 | 59 | 97% |
| alpha.RainingFire 1.0 | 53 | 91% |
| bzdp.Pansy 2.1 | 53 | 98% |
| mz.Cork 0.1 | 43 | 98% |
| bvh.mini.Fenrir 0.39 | 19 | 95% |
| m3thos.Eva02 0.7.1 | 19 | 100% |
| dl.BetterWalls 1.0 | 2 | 100% |

Hadur died in 42 of 280 rounds, at a mean tick of 741. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| alpha.RainingFire 1.0 | 13 | 31% | 56 |
| bvh.micro.Freya 0.3 | 10 | 24% | 44 |
| bzdp.Pansy 2.1 | 9 | 21% | 62 |
| bvh.mini.Fenrir 0.39 | 6 | 14% | 23 |
| mz.Cork 0.1 | 3 | 7% | 50 |
| m3thos.Eva02 0.7.1 | 1 | 2% | 30 |
| dl.BetterWalls 1.0 | 0 | 0% | 7 |
| sample.MyFirstRobot 1.0 | 0 | 0% | 4 |
| squidM.TentalceMeleeNano 1.1 | 0 | 0% | 2 |

Posture (Hadur's M records, 266 rounds): 187303 melee ticks, 55066 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 40 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 40 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 60937 sent, 54934 reached their opponent, 11771 virtual hits (21.4% of those reached).

## Melee bench: F37

hadur117.Hadur 3.27.1wk against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 322 over 8 battles (40.3 per battle, most in one battle 45). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.6 | 92.2 | 233 / 280 | 1.70 | 20.9% | 52962 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1wk | 1.0 | 20.9% | 233 |
| com.syncleus.robocode.Dreadnaught 0.1 | 2.1 | 10.9% | 8 |
| germ.TheMind .2 | 4.1 | 9.8% | 4 |
| EBBU.Sim2 1.02 | 4.5 | 9.3% | 4 |
| agrach.Dalek 1.0 | 5.8 | 9.0% | 9 |
| mn.nano.perceptual.Impact 1.3.0 | 6.0 | 8.8% | 2 |
| stelo.UntouchableNano 1.3 | 6.6 | 8.4% | 9 |
| lmk.ACPFinal 0.1 | 7.3 | 8.2% | 3 |
| mb.Beast 0.1 | 8.3 | 7.7% | 7 |
| skm.Ryubot 1.0 | 9.4 | 6.9% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.5 | 87.9 | 25 / 35 | 5934 |
| 2 | 1 | 70.2 | 90.5 | 27 / 35 | 6643 |
| 3 | 1 | 72.7 | 98.7 | 33 / 35 | 7199 |
| 4 | 1 | 70.3 | 91.1 | 28 / 35 | 6690 |
| 5 | 1 | 71.6 | 94.9 | 30 / 35 | 7019 |
| 6 | 1 | 70.2 | 89.5 | 29 / 35 | 6544 |
| 7 | 1 | 69.3 | 89.8 | 28 / 35 | 5995 |
| 8 | 1 | 71.7 | 94.9 | 33 / 35 | 6938 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| agrach.Dalek 1.0 | 40 | 98% |
| com.syncleus.robocode.Dreadnaught 0.1 | 38 | 97% |
| stelo.UntouchableNano 1.3 | 37 | 92% |
| germ.TheMind .2 | 32 | 100% |
| EBBU.Sim2 1.02 | 32 | 97% |
| mb.Beast 0.1 | 28 | 96% |
| lmk.ACPFinal 0.1 | 21 | 100% |
| skm.Ryubot 1.0 | 12 | 100% |

Hadur died in 47 of 280 rounds, at a mean tick of 410. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| mn.nano.perceptual.Impact 1.3.0 | 13 | 28% | 22 |
| stelo.UntouchableNano 1.3 | 8 | 17% | 32 |
| mb.Beast 0.1 | 8 | 17% | 26 |
| com.syncleus.robocode.Dreadnaught 0.1 | 5 | 11% | 66 |
| agrach.Dalek 1.0 | 4 | 9% | 50 |
| lmk.ACPFinal 0.1 | 3 | 6% | 27 |
| germ.TheMind .2 | 3 | 6% | 20 |
| EBBU.Sim2 1.02 | 2 | 4% | 30 |
| skm.Ryubot 1.0 | 1 | 2% | 5 |

Posture (Hadur's M records, 265 rounds): 124905 melee ticks, 30461 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 49 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 49 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 39614 sent, 33803 reached their opponent, 10203 virtual hits (30.2% of those reached).

## Melee bench: F38

hadur117.Hadur 3.27.1wk against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 213 over 8 battles (26.6 per battle, most in one battle 35). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.4 | 91.0 | 195 / 280 | 1.81 | 20.8% | 49602 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1wk | 1.0 | 20.8% | 195 |
| justin.Mallais 14.0 | 2.1 | 14.5% | 38 |
| bvh.mini.Freya 0.55 | 2.9 | 12.9% | 19 |
| bts.mega.Gnarly 1.4 | 4.4 | 11.3% | 19 |
| cs.Wren 1.0 | 5.0 | 10.3% | 4 |
| kdf.KoulDestroyer 1.0 | 5.6 | 9.6% | 5 |
| kawigi.spare.SpareParts 0.7.6nosnd | 7.3 | 6.7% | 0 |
| davidalves.net.DuelistNanoMelee 1.01 | 7.8 | 6.3% | 0 |
| matt.UnderDark3 2.4.34 | 9.1 | 4.2% | 0 |
| bzdp.BoxCar 2.0 | 9.9 | 3.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.8 | 93.3 | 25 / 35 | 6116 |
| 2 | 1 | 71.3 | 90.2 | 24 / 35 | 6311 |
| 3 | 1 | 71.0 | 90.2 | 24 / 35 | 6203 |
| 4 | 1 | 72.0 | 92.4 | 25 / 35 | 6334 |
| 5 | 1 | 70.3 | 87.3 | 22 / 35 | 5892 |
| 6 | 1 | 72.6 | 93.3 | 26 / 35 | 6601 |
| 7 | 1 | 70.5 | 88.6 | 22 / 35 | 6009 |
| 8 | 1 | 71.7 | 92.7 | 27 / 35 | 6136 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| justin.Mallais 14.0 | 100 | 90% |
| bts.mega.Gnarly 1.4 | 48 | 85% |
| bvh.mini.Freya 0.55 | 46 | 83% |
| kdf.KoulDestroyer 1.0 | 17 | 88% |
| cs.Wren 1.0 | 8 | 100% |
| kawigi.spare.SpareParts 0.7.6nosnd | 2 | 100% |
| davidalves.net.DuelistNanoMelee 1.01 | 1 | 100% |

Hadur died in 85 of 280 rounds, at a mean tick of 701. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| justin.Mallais 14.0 | 28 | 33% | 117 |
| bvh.mini.Freya 0.55 | 21 | 25% | 43 |
| bts.mega.Gnarly 1.4 | 15 | 18% | 63 |
| kdf.KoulDestroyer 1.0 | 8 | 9% | 21 |
| cs.Wren 1.0 | 8 | 9% | 15 |
| davidalves.net.DuelistNanoMelee 1.01 | 4 | 5% | 11 |
| kawigi.spare.SpareParts 0.7.6nosnd | 1 | 1% | 5 |
| matt.UnderDark3 2.4.34 | 0 | 0% | 4 |
| bzdp.BoxCar 2.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 265 rounds): 175011 melee ticks, 54649 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 55 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 55 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 55323 sent, 48870 reached their opponent, 10609 virtual hits (21.7% of those reached).

## Melee bench: F39

hadur117.Hadur 3.27.1wk against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 266 over 8 battles (33.3 per battle, most in one battle 41). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.6 | 94.2 | 217 / 280 | 1.47 | 24.2% | 53988 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1wk | 1.0 | 24.2% | 217 |
| bvh.fry.Freya 0.82 | 2.0 | 16.4% | 19 |
| az.Ololobot 0.2.4 | 3.0 | 13.7% | 38 |
| winamp32.micro.MicroMacro 1.0 | 4.3 | 9.6% | 2 |
| gimp.GimpBot 0.1 | 5.0 | 9.1% | 1 |
| apollokidd.ApolloKidd 0.9 | 6.0 | 8.1% | 0 |
| stelo.SoRobotNanoMelee 1.2 | 7.4 | 6.9% | 3 |
| whitesquare.robots.SkynetAdvanced 1.1 | 7.9 | 6.2% | 0 |
| dcs.Eater_of_Worlds 1.1.3-A | 8.5 | 5.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.3 | 92.5 | 28 / 35 | 7386 |
| 2 | 1 | 72.2 | 94.3 | 24 / 35 | 6557 |
| 3 | 1 | 73.5 | 97.1 | 29 / 35 | 6967 |
| 4 | 1 | 72.9 | 97.1 | 27 / 35 | 6572 |
| 5 | 1 | 73.9 | 96.1 | 30 / 35 | 6971 |
| 6 | 1 | 71.2 | 90.0 | 26 / 35 | 6140 |
| 7 | 1 | 71.7 | 90.4 | 24 / 35 | 6900 |
| 8 | 1 | 72.5 | 95.7 | 29 / 35 | 6495 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| bvh.fry.Freya 0.82 | 120 | 89% |
| az.Ololobot 0.2.4 | 110 | 76% |
| winamp32.micro.MicroMacro 1.0 | 15 | 93% |
| gimp.GimpBot 0.1 | 5 | 80% |
| stelo.SoRobotNanoMelee 1.2 | 4 | 100% |
| whitesquare.robots.SkynetAdvanced 1.1 | 3 | 100% |
| apollokidd.ApolloKidd 0.9 | 1 | 100% |

Hadur died in 63 of 280 rounds, at a mean tick of 1093. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| az.Ololobot 0.2.4 | 28 | 44% | 122 |
| bvh.fry.Freya 0.82 | 20 | 32% | 94 |
| gimp.GimpBot 0.1 | 6 | 10% | 27 |
| winamp32.micro.MicroMacro 1.0 | 5 | 8% | 23 |
| apollokidd.ApolloKidd 0.9 | 2 | 3% | 3 |
| whitesquare.robots.SkynetAdvanced 1.1 | 1 | 2% | 5 |
| stelo.SoRobotNanoMelee 1.2 | 1 | 2% | 2 |
| dcs.Eater_of_Worlds 1.1.3-A | 0 | 0% | 4 |

Posture (Hadur's M records, 264 rounds): 197119 melee ticks, 112145 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 48 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 48 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 55195 sent, 49804 reached their opponent, 9768 virtual hits (19.6% of those reached).

## Melee bench: F40

hadur117.Hadur 3.27.1wk against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 275 over 8 battles (34.4 per battle, most in one battle 40). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.5 | 92.2 | 217 / 280 | 1.70 | 21.7% | 50639 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1wk | 1.0 | 21.7% | 217 |
| kawigi.mini.Coriantumr 1.1 | 2.1 | 14.2% | 24 |
| kano.gamma.KanoGamma 1.8 | 3.0 | 12.4% | 18 |
| mz.AntiGrav 1.0 | 4.1 | 11.3% | 10 |
| Polkwane.SmashMelee 1.0 | 5.1 | 10.4% | 2 |
| stelo.Randomness 1.0 | 6.3 | 9.3% | 8 |
| alpha.BlackIce 1.0 | 6.4 | 8.7% | 1 |
| amk.superstrike.SuperStrike 0.3 | 8.0 | 5.9% | 0 |
| testantiswapgun.AntiSwap 1.0 | 9.1 | 3.5% | 0 |
| sample.Corners 1.0 | 9.9 | 2.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.6 | 93.7 | 27 / 35 | 6121 |
| 2 | 1 | 72.6 | 89.8 | 26 / 35 | 6826 |
| 3 | 1 | 72.3 | 89.8 | 26 / 35 | 6670 |
| 4 | 1 | 72.8 | 94.9 | 30 / 35 | 6058 |
| 5 | 1 | 73.3 | 93.7 | 30 / 35 | 6621 |
| 6 | 1 | 72.7 | 93.7 | 26 / 35 | 6245 |
| 7 | 1 | 72.0 | 90.8 | 27 / 35 | 6028 |
| 8 | 1 | 71.9 | 91.1 | 25 / 35 | 6070 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kawigi.mini.Coriantumr 1.1 | 92 | 91% |
| kano.gamma.KanoGamma 1.8 | 65 | 92% |
| mz.AntiGrav 1.0 | 27 | 89% |
| Polkwane.SmashMelee 1.0 | 23 | 100% |
| stelo.Randomness 1.0 | 21 | 81% |
| alpha.BlackIce 1.0 | 9 | 89% |
| amk.superstrike.SuperStrike 0.3 | 1 | 100% |

Hadur died in 63 of 280 rounds, at a mean tick of 751. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kawigi.mini.Coriantumr 1.1 | 22 | 35% | 94 |
| stelo.Randomness 1.0 | 13 | 21% | 35 |
| kano.gamma.KanoGamma 1.8 | 8 | 13% | 74 |
| alpha.BlackIce 1.0 | 8 | 13% | 15 |
| mz.AntiGrav 1.0 | 7 | 11% | 25 |
| Polkwane.SmashMelee 1.0 | 5 | 8% | 21 |
| amk.superstrike.SuperStrike 0.3 | 0 | 0% | 11 |
| testantiswapgun.AntiSwap 1.0 | 0 | 0% | 3 |
| sample.Corners 1.0 | 0 | 0% | 2 |

Posture (Hadur's M records, 266 rounds): 188833 melee ticks, 60995 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 168 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 168 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 59008 sent, 52714 reached their opponent, 11001 virtual hits (20.9% of those reached).

## Melee bench: F41

hadur117.Hadur 3.27.1wk against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 218 over 8 battles (27.3 per battle, most in one battle 30). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.2 | 89.4 | 173 / 280 | 1.95 | 19.6% | 42988 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1wk | 1.0 | 19.6% | 173 |
| eem.EvBotNG v12.8 | 2.0 | 15.7% | 63 |
| ary.Swarm 1.1 | 3.1 | 13.1% | 20 |
| lessonz.robocode.Oz 0.5.0 | 3.9 | 12.2% | 16 |
| simonton.nano.MeleeSeed 1.8 | 5.3 | 10.6% | 6 |
| shrub.Silver v048 | 5.9 | 9.0% | 1 |
| zyx.nano.Ant 1.1 | 6.9 | 7.3% | 0 |
| jsal.Jsalbot 1.0 | 8.5 | 5.1% | 1 |
| stelo.Mirror 1.1 | 8.5 | 5.3% | 0 |
| acogdev.alpha 0.2 | 10.0 | 2.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.4 | 87.6 | 20 / 35 | 5276 |
| 2 | 1 | 70.6 | 91.1 | 22 / 35 | 5666 |
| 3 | 1 | 72.1 | 93.3 | 28 / 35 | 5931 |
| 4 | 1 | 69.1 | 86.3 | 18 / 35 | 4914 |
| 5 | 1 | 71.3 | 90.8 | 24 / 35 | 5748 |
| 6 | 1 | 68.1 | 83.5 | 18 / 35 | 4924 |
| 7 | 1 | 71.3 | 93.7 | 26 / 35 | 5258 |
| 8 | 1 | 69.6 | 88.9 | 17 / 35 | 5271 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.EvBotNG v12.8 | 112 | 74% |
| lessonz.robocode.Oz 0.5.0 | 42 | 95% |
| ary.Swarm 1.1 | 37 | 86% |
| simonton.nano.MeleeSeed 1.8 | 8 | 100% |
| shrub.Silver v048 | 6 | 100% |
| stelo.Mirror 1.1 | 3 | 100% |
| jsal.Jsalbot 1.0 | 1 | 100% |

Hadur died in 108 of 280 rounds, at a mean tick of 959. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.EvBotNG v12.8 | 55 | 51% | 139 |
| ary.Swarm 1.1 | 25 | 23% | 54 |
| lessonz.robocode.Oz 0.5.0 | 16 | 15% | 37 |
| simonton.nano.MeleeSeed 1.8 | 8 | 7% | 25 |
| shrub.Silver v048 | 2 | 2% | 10 |
| stelo.Mirror 1.1 | 1 | 1% | 8 |
| zyx.nano.Ant 1.1 | 1 | 1% | 1 |
| jsal.Jsalbot 1.0 | 0 | 0% | 5 |
| acogdev.alpha 0.2 | 0 | 0% | 1 |

Posture (Hadur's M records, 267 rounds): 197807 melee ticks, 109506 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 89 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 89 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 61522 sent, 55262 reached their opponent, 8880 virtual hits (16.1% of those reached).

## Melee bench: F42

hadur117.Hadur 3.27.1wk against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 243 over 8 battles (30.4 per battle, most in one battle 35). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.0 | 96.7 | 252 / 280 | 1.29 | 23.2% | 60641 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1wk | 1.0 | 23.2% | 252 |
| wompi.Wallaby 5.1 | 2.1 | 14.6% | 16 |
| maribo.mini.MiniQuester 0.1 | 3.0 | 13.0% | 7 |
| ara.Shera 0.88 | 3.9 | 11.4% | 3 |
| amz.NanoClone 1.41 | 5.0 | 8.9% | 2 |
| dsw.StaticD 1.0 | 6.5 | 6.7% | 1 |
| maribo.IotaCT 1.1 | 7.4 | 6.1% | 0 |
| stelo.MirrorMicro 1.0 | 8.1 | 6.0% | 0 |
| mme.NikeEnhanced 2.0 | 8.1 | 5.8% | 0 |
| de.simpleworks.robocode.bots.swiBot 1.1 | 9.9 | 4.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.1 | 96.8 | 30 / 35 | 7639 |
| 2 | 1 | 73.7 | 94.6 | 30 / 35 | 7792 |
| 3 | 1 | 72.9 | 94.6 | 30 / 35 | 7107 |
| 4 | 1 | 74.5 | 99.4 | 34 / 35 | 7610 |
| 5 | 1 | 73.4 | 95.2 | 28 / 35 | 7465 |
| 6 | 1 | 74.5 | 97.1 | 33 / 35 | 7781 |
| 7 | 1 | 74.7 | 99.0 | 34 / 35 | 7772 |
| 8 | 1 | 74.1 | 97.1 | 33 / 35 | 7475 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| wompi.Wallaby 5.1 | 154 | 99% |
| maribo.mini.MiniQuester 0.1 | 80 | 98% |
| ara.Shera 0.88 | 18 | 89% |
| stelo.MirrorMicro 1.0 | 4 | 100% |
| dsw.StaticD 1.0 | 1 | 100% |
| de.simpleworks.robocode.bots.swiBot 1.1 | 1 | 100% |

Hadur died in 29 of 280 rounds, at a mean tick of 828. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| ara.Shera 0.88 | 7 | 24% | 49 |
| maribo.mini.MiniQuester 0.1 | 6 | 21% | 79 |
| wompi.Wallaby 5.1 | 5 | 17% | 115 |
| dsw.StaticD 1.0 | 3 | 10% | 12 |
| amz.NanoClone 1.41 | 3 | 10% | 5 |
| maribo.IotaCT 1.1 | 2 | 7% | 4 |
| stelo.MirrorMicro 1.0 | 1 | 3% | 6 |
| mme.NikeEnhanced 2.0 | 1 | 3% | 3 |
| de.simpleworks.robocode.bots.swiBot 1.1 | 0 | 0% | 6 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 264 rounds): 191490 melee ticks, 71455 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 40 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 40 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 59666 sent, 53736 reached their opponent, 12327 virtual hits (22.9% of those reached).

## Melee bench: F43

hadur117.Hadur 3.27.1wk against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 431 over 8 battles (53.9 per battle, most in one battle 88). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.3 | 85.2 | 99 / 280 | 2.34 | 18.3% | 42806 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| jk.melee.Neuromancer 7.12 | 1.1 | 19.3% | 148 |
| hadur117.Hadur 3.27.1wk | 1.9 | 18.3% | 99 |
| brainfade.melee.Dusk 0.44 | 3.3 | 12.4% | 22 |
| dummy.micro.Sparrow 2.5 | 3.8 | 12.0% | 9 |
| wcsv.melee.EngineerMelee 0.1 | 5.3 | 10.0% | 3 |
| Krabb.akim2.Akim2 1.1b | 5.8 | 9.4% | 0 |
| mz.NanoGod 2.02 | 7.5 | 7.2% | 0 |
| jab.DiamondStealer 5 | 7.5 | 7.3% | 0 |
| cvt.Firsty 1.0 | 9.0 | 3.7% | 0 |
| sample.SittingDuck 1.0 | 10.0 | 0.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 68.9 | 84.8 | 12 / 35 | 5138 |
| 2 | 1 | 70.8 | 88.9 | 19 / 35 | 5614 |
| 3 | 2 | 69.8 | 87.6 | 11 / 35 | 5620 |
| 4 | 2 | 69.9 | 87.0 | 12 / 35 | 5558 |
| 5 | 2 | 69.8 | 85.7 | 15 / 35 | 5461 |
| 6 | 2 | 69.8 | 84.8 | 12 / 35 | 5656 |
| 7 | 2 | 68.4 | 81.3 | 11 / 35 | 5144 |
| 8 | 2 | 67.0 | 81.3 | 7 / 35 | 4615 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| jk.melee.Neuromancer 7.12 | 125 | 46% |
| brainfade.melee.Dusk 0.44 | 34 | 74% |
| dummy.micro.Sparrow 2.5 | 11 | 64% |
| wcsv.melee.EngineerMelee 0.1 | 9 | 78% |
| Krabb.akim2.Akim2 1.1b | 3 | 100% |

Hadur died in 182 of 280 rounds, at a mean tick of 1467. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| jk.melee.Neuromancer 7.12 | 107 | 59% | 166 |
| brainfade.melee.Dusk 0.44 | 29 | 16% | 53 |
| dummy.micro.Sparrow 2.5 | 21 | 12% | 29 |
| wcsv.melee.EngineerMelee 0.1 | 15 | 8% | 21 |
| Krabb.akim2.Akim2 1.1b | 5 | 3% | 7 |
| jab.DiamondStealer 5 | 3 | 2% | 3 |
| mz.NanoGod 2.02 | 1 | 1% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 268 rounds): 204128 melee ticks, 214785 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 57 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (268 rounds): longest scan gap while four or more were alive 57 ticks (268 rounds over 8); rounds whose longest gap at any count was over 8: 268; robots dropped as dead without a death event: 0.

Targeting waves (268 rounds): 61235 sent, 54805 reached their opponent, 9669 virtual hits (17.6% of those reached).

## Melee bench: F44

hadur117.Hadur 3.27.1wk against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 283 over 8 battles (35.4 per battle, most in one battle 44). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.2 | 97.2 | 241 / 280 | 1.25 | 23.4% | 59413 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1wk | 1.0 | 23.4% | 241 |
| stelo.Liblix 0.3.1 | 2.4 | 14.7% | 25 |
| tzu.TheArtOfWar 1.2 | 2.6 | 14.1% | 14 |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 4.1 | 9.4% | 0 |
| disan.Chair 2.2.0 | 5.5 | 7.7% | 1 |
| stf.PanzerGeneral 0.1 | 6.3 | 7.4% | 0 |
| jwirde.Gort 2.0 | 7.0 | 6.9% | 0 |
| wompi.Quokka 1.6 | 7.1 | 6.9% | 0 |
| amk.jointstrike.JointStrike 0.2 | 9.3 | 5.1% | 0 |
| sample.Crazy 1.0 | 9.8 | 4.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.3 | 97.1 | 30 / 35 | 7402 |
| 2 | 1 | 73.8 | 96.8 | 29 / 35 | 7488 |
| 3 | 1 | 73.7 | 95.6 | 30 / 35 | 7109 |
| 4 | 1 | 74.5 | 98.4 | 31 / 35 | 7426 |
| 5 | 1 | 74.5 | 96.2 | 29 / 35 | 7698 |
| 6 | 1 | 74.5 | 98.4 | 31 / 35 | 7611 |
| 7 | 1 | 74.0 | 97.1 | 30 / 35 | 7285 |
| 8 | 1 | 74.3 | 98.1 | 31 / 35 | 7394 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| stelo.Liblix 0.3.1 | 132 | 90% |
| tzu.TheArtOfWar 1.2 | 91 | 90% |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 15 | 100% |
| disan.Chair 2.2.0 | 12 | 100% |
| stf.PanzerGeneral 0.1 | 8 | 100% |
| sample.Crazy 1.0 | 2 | 100% |
| wompi.Quokka 1.6 | 2 | 100% |
| amk.jointstrike.JointStrike 0.2 | 1 | 100% |

Hadur died in 41 of 280 rounds, at a mean tick of 987. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| stelo.Liblix 0.3.1 | 18 | 44% | 139 |
| tzu.TheArtOfWar 1.2 | 15 | 37% | 89 |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 3 | 7% | 15 |
| jwirde.Gort 2.0 | 2 | 5% | 9 |
| stf.PanzerGeneral 0.1 | 1 | 2% | 6 |
| wompi.Quokka 1.6 | 1 | 2% | 5 |
| disan.Chair 2.2.0 | 0 | 0% | 6 |
| amk.jointstrike.JointStrike 0.2 | 0 | 0% | 6 |
| sample.Crazy 1.0 | 0 | 0% | 5 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 264 rounds): 193207 melee ticks, 71772 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 58 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 58 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 63251 sent, 57351 reached their opponent, 12400 virtual hits (21.6% of those reached).

## Melee bench: F45

hadur117.Hadur 3.27.1wk against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 239 over 8 battles (29.9 per battle, most in one battle 37). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.3 | 91.9 | 186 / 280 | 1.73 | 22.0% | 55378 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1wk | 1.0 | 22.0% | 186 |
| jje.BagPuss 1.2 | 2.3 | 12.1% | 6 |
| myl.nano.Graviton 1.10 | 3.5 | 11.3% | 4 |
| eem.IWillFireNoBullet v2.8 | 3.6 | 11.1% | 70 |
| sul.Lunar 1.1 | 5.1 | 9.8% | 7 |
| pez.mini.ChironexFleckeri 0.5 | 6.4 | 8.5% | 3 |
| hvilela.HVilela 0.9 | 6.9 | 8.3% | 0 |
| fm.claire 1.7 | 7.3 | 8.0% | 0 |
| wit.Deep7 2.0 | 9.0 | 5.3% | 4 |
| abud.ThirdRobo 1.0 | 10.0 | 3.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.9 | 93.3 | 24 / 35 | 7240 |
| 2 | 1 | 71.3 | 90.5 | 20 / 35 | 6566 |
| 3 | 1 | 72.6 | 94.9 | 22 / 35 | 6955 |
| 4 | 1 | 72.7 | 92.7 | 25 / 35 | 7010 |
| 5 | 1 | 73.4 | 95.2 | 25 / 35 | 7253 |
| 6 | 1 | 72.4 | 88.9 | 26 / 35 | 7149 |
| 7 | 1 | 71.4 | 88.6 | 20 / 35 | 6781 |
| 8 | 1 | 71.8 | 91.4 | 24 / 35 | 6424 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.IWillFireNoBullet v2.8 | 91 | 53% |
| jje.BagPuss 1.2 | 59 | 97% |
| myl.nano.Graviton 1.10 | 33 | 97% |
| pez.mini.ChironexFleckeri 0.5 | 24 | 92% |
| sul.Lunar 1.1 | 22 | 91% |
| hvilela.HVilela 0.9 | 5 | 100% |
| wit.Deep7 2.0 | 1 | 100% |
| fm.claire 1.7 | 1 | 100% |

Hadur died in 94 of 280 rounds, at a mean tick of 1468. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.IWillFireNoBullet v2.8 | 43 | 46% | 0 |
| jje.BagPuss 1.2 | 14 | 15% | 102 |
| myl.nano.Graviton 1.10 | 13 | 14% | 56 |
| sul.Lunar 1.1 | 6 | 6% | 36 |
| pez.mini.ChironexFleckeri 0.5 | 6 | 6% | 34 |
| hvilela.HVilela 0.9 | 6 | 6% | 25 |
| fm.claire 1.7 | 4 | 4% | 12 |
| wit.Deep7 2.0 | 1 | 1% | 9 |
| abud.ThirdRobo 1.0 | 1 | 1% | 4 |

Posture (Hadur's M records, 267 rounds): 231210 melee ticks, 113634 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 41 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 41 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 70825 sent, 64805 reached their opponent, 11165 virtual hits (17.2% of those reached).

## Melee bench: F46

hadur117.Hadur 3.27.1wk against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 269 over 8 battles (33.6 per battle, most in one battle 52). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.5 | 87.2 | 121 / 280 | 2.15 | 18.2% | 40169 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1wk | 1.1 | 18.2% | 121 |
| rsalesc.melee.Medina 0.4.5 | 2.4 | 16.2% | 83 |
| kc.mini.Mirage 0.2 | 2.5 | 16.3% | 65 |
| mz.MicroSheep 1.0 | 4.3 | 10.4% | 4 |
| cx.Princess 1.0 | 5.4 | 9.1% | 6 |
| sadoner.killer 0.2 | 5.6 | 9.1% | 0 |
| arthord.NanoSatanMelee Beta | 6.8 | 7.6% | 1 |
| jeremyreeder.collective.Prophet 5 | 8.1 | 5.6% | 0 |
| kurios.DOSexe .9a | 8.9 | 4.8% | 0 |
| mbro.Detektor3 0.1.1 | 10.0 | 2.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.1 | 90.2 | 18 / 35 | 5420 |
| 2 | 1 | 68.4 | 87.6 | 15 / 35 | 5071 |
| 3 | 1 | 67.6 | 85.4 | 12 / 35 | 4821 |
| 4 | 1 | 69.4 | 88.6 | 19 / 35 | 5353 |
| 5 | 2 | 66.6 | 82.2 | 11 / 35 | 4696 |
| 6 | 1 | 69.6 | 90.2 | 18 / 35 | 5223 |
| 7 | 1 | 68.2 | 87.6 | 15 / 35 | 4698 |
| 8 | 1 | 67.9 | 86.0 | 13 / 35 | 4887 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kc.mini.Mirage 0.2 | 91 | 71% |
| rsalesc.melee.Medina 0.4.5 | 73 | 55% |
| cx.Princess 1.0 | 14 | 71% |
| mz.MicroSheep 1.0 | 4 | 50% |
| arthord.NanoSatanMelee Beta | 3 | 67% |
| sadoner.killer 0.2 | 1 | 100% |

Hadur died in 159 of 280 rounds, at a mean tick of 1079. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kc.mini.Mirage 0.2 | 72 | 45% | 134 |
| rsalesc.melee.Medina 0.4.5 | 51 | 32% | 92 |
| mz.MicroSheep 1.0 | 9 | 6% | 15 |
| sadoner.killer 0.2 | 9 | 6% | 13 |
| cx.Princess 1.0 | 8 | 5% | 13 |
| arthord.NanoSatanMelee Beta | 7 | 4% | 9 |
| kurios.DOSexe .9a | 2 | 1% | 2 |
| jeremyreeder.collective.Prophet 5 | 1 | 1% | 2 |

Posture (Hadur's M records, 265 rounds): 195604 melee ticks, 123470 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 41 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 41 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 54627 sent, 48383 reached their opponent, 7733 virtual hits (16.0% of those reached).

